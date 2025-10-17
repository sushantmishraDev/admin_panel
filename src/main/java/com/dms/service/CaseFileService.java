package com.dms.service;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.dms.model.ActDetails;
import com.dms.model.ActMaster;
import com.dms.model.ActsectionMaster;
import com.dms.model.CaseCheckListMapping;
import com.dms.model.CaseFileDetail;
import com.dms.model.CaseFileReallocate;
import com.dms.model.CaseFileStage;
import com.dms.model.CaseType;
import com.dms.model.Caveat;
import com.dms.model.CaveatCheckListMapping;
import com.dms.model.CaveatOld;
import com.dms.model.CourtFee;
import com.dms.model.CrimeDetails;
import com.dms.model.DefectRemovalByOrder;
import com.dms.model.District;
import com.dms.model.ImpugnedOrder;
import com.dms.model.LowerCourtCaseType;
import com.dms.model.LowerCourtTypes;
import com.dms.model.Notice;
import com.dms.model.PetitionUploaded;
import com.dms.model.PetitionerDetails;
import com.dms.model.RegisteredCaseDetails;
import com.dms.model.RegistrationFileStage;
import com.dms.model.RespondentDetails;
import com.dms.model.SmsLog;
import com.dms.model.StNoDetails;
import com.dms.model.StampReporterData;
import com.dms.model.State;
import com.dms.model.TrialCourt;
import com.dms.model.User;

@Service
public class CaseFileService {

	@PersistenceContext
	private EntityManager em;

	// Session session=em.unwrap(Session.class);
	@Transactional
	public List<RegisteredCaseDetails> getCaseFileList(Long um_id) {
	List<RegisteredCaseDetails> rcdDetails=null;
		rcdDetails= em.createQuery("SELECT rcd FROM RegisteredCaseDetails rcd where rcd.rcd_assign_to ="+um_id+" order by rcd.rcd_id ").getResultList();
		return rcdDetails;
	}
	@Transactional
	public RegisteredCaseDetails getRegisterCase(Long id) {

		RegisteredCaseDetails result=null;
	    Query query=null;
		query = em.createQuery(" SELECT rcd from RegisteredCaseDetails rcd where rcd.rcd_id=:id").setParameter("id", id);
		result=(RegisteredCaseDetails) query.getSingleResult();
		
		return result;
	}
	
	@Transactional
	public DefectRemovalByOrder getDefectRemoval(Long id) {

		DefectRemovalByOrder result=null;
	    Query query=null;
		query = em.createQuery(" SELECT drp from DefectRemovalByOrder drp where drp.drp_fd_mid=:id and drp.drp_stage_lid=1000077").setParameter("id", id);
		result=(DefectRemovalByOrder) query.getSingleResult();
		
		return result;
	}
	
	@Transactional
	public List<Notice> getNotice(Long id) {
		
		List<Notice> result=null;
		Query query=null;
		query = em.createQuery(" SELECT pt from Notice pt where  pt.nt_rcd_mid=:id ").setParameter("id", id);
		result=query.getResultList();
		return result;
	}
	
	@Transactional
	public RegisteredCaseDetails getByDiaryNo(String diaryNo) {

		RegisteredCaseDetails result=null;
	    Query query=null;
		query = em.createQuery(" SELECT rcd from RegisteredCaseDetails rcd where rcd.rcd_diary_no=:rcd_diary_no").setParameter("rcd_diary_no", diaryNo);
		result=(RegisteredCaseDetails) query.getSingleResult();
		
		return result;
	}
	

	@Transactional
	public List<RegisteredCaseDetails> getByUsername(String username,  String stageDate,String stageDate1) {

		List<RegisteredCaseDetails> result=null;
	    Query query=null;
	    
	    if(stageDate!=null && stageDate1!=null)
		{
			try {
				result=em.createQuery("SELECT rcd FROM RegisteredCaseDetails rcd where  "
						+ "rcd.rcd_cr_by=(select u.um_id from User u where u.username=:rcd_diary_no)  and to_date(to_char(rcd.rcd_cr_date,'yyyy-mm-dd'),'yyyy-mm-dd') between to_date('"+stageDate+"','yyyy-mm-dd')"
			  				+ " and  to_date('"+stageDate1+"','yyyy-mm-dd')  order by rcd.rcd_cr_date").setParameter("rcd_diary_no", username).getResultList();
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	    else {
		query = em.createQuery(" SELECT rcd from RegisteredCaseDetails rcd where rcd.rcd_cr_by=(select u.um_id from User u where u.username=:rcd_diary_no)").setParameter("rcd_diary_no", username);
		result= query.getResultList();
	    }
		
		
		return result;
	}
	
	@Transactional
	public List<RegisteredCaseDetails> getByCaseTypeNoYear(Long caseType, String caseNO, Integer caseyear) {

		List<RegisteredCaseDetails> result=null;
	    Query query=null;
	    if(caseNO !=null && caseType!=null && caseyear!=null )
	    {
		    int case_no =Integer.parseInt(caseNO);
			query = em.createQuery(" SELECT rcd from RegisteredCaseDetails rcd where rcd.rcd_ct_id=:rcd_ct_id and rcd.rcd_case_no=:rcd_case_no and rcd.rcd_case_year=:rcd_case_year").setParameter("rcd_ct_id", caseType)
					.setParameter("rcd_case_no", case_no).setParameter("rcd_case_year", caseyear);
	    }
	    else if(caseNO !=null && caseyear!=null)
	    {
	    	int case_no =Integer.parseInt(caseNO);
			query = em.createQuery(" SELECT rcd from RegisteredCaseDetails rcd where  rcd.rcd_case_no=:rcd_case_no and rcd.rcd_case_year=:rcd_case_year").setParameter("rcd_case_no", case_no).setParameter("rcd_case_year", caseyear);
	    }
	    
	    else if(caseNO !=null && caseType!=null)
	    {
	    	int case_no =Integer.parseInt(caseNO);
			query = em.createQuery(" SELECT rcd from RegisteredCaseDetails rcd where  rcd.rcd_case_no=:rcd_case_no and rcd.rcd_ct_id=:rcd_ct_id").setParameter("rcd_ct_id", caseType)
					.setParameter("rcd_case_no", case_no);
	    }
	    else if(caseyear !=null && caseType!=null)
	    {
			query = em.createQuery(" SELECT rcd from RegisteredCaseDetails rcd where  rcd.rcd_case_year=:rcd_case_year and rcd.rcd_ct_id=:rcd_ct_id").setParameter("rcd_ct_id", caseType)
					.setParameter("rcd_case_year", caseyear);
	    }
	    
	    else if (caseType!=null)
	    {
	    		query = em.createQuery(" SELECT rcd from RegisteredCaseDetails rcd where rcd.rcd_ct_id=:rcd_ct_id").setParameter("rcd_ct_id", caseType);
		 }
	    
	    else {
	    	     query = em.createQuery(" SELECT rcd from RegisteredCaseDetails rcd where rcd.rcd_case_year=:rcd_case_year").setParameter("rcd_case_year", caseyear);
			    }
			    
		result= query.getResultList();
		
		return result;
	}

	@Transactional
	public RegisteredCaseDetails getCaseDetailsByTypeNoYear(Long caseType, Integer caseNO, Integer caseyear) 
	{
		RegisteredCaseDetails result=null;
	    Query query=null;
	    if(caseNO !=null && caseType!=null && caseyear!=null)
	    {
			query = em.createQuery(" SELECT rcd from RegisteredCaseDetails rcd where rcd.rcd_ct_id=:rcd_ct_id and rcd.rcd_case_no=:rcd_case_no and rcd.rcd_case_year=:rcd_case_year").setParameter("rcd_ct_id", caseType)
					.setParameter("rcd_case_no", caseNO).setParameter("rcd_case_year", caseyear);
			try {
				result =(RegisteredCaseDetails) query.getSingleResult();
			} catch (Exception e) {
				e.printStackTrace();
			}	
	    }
		return result;
	}
	
	
	
	@Transactional
	public PetitionerDetails addPetitioner(PetitionerDetails pDetails) {

		PetitionerDetails pd = null;
		try {

			pd = em.merge(pDetails);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		return pd;
	}

	@Transactional
	public PetitionerDetails deletePetitioner(User user, Long id) {
		PetitionerDetails oldPetitioner = null;
		PetitionerDetails pDetails = null;
		user.setMod_by(id);
		user.setMod_date(new Date());
		oldPetitioner = em.find(PetitionerDetails.class, id);
		oldPetitioner.setPt_rec_status(2);
		pDetails = em.merge(oldPetitioner);

		return pDetails;
	}

	@Transactional
	public List<RespondentDetails> getRespondentDetails() {
		List<RespondentDetails> result = new ArrayList<RespondentDetails>();

		try {
			result = em
					.createQuery(
							"SELECT rt FROM RespondentDetails rt where rt.rt_rec_status =1")
					.getResultList();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return result;
	}

	@Transactional
	public RespondentDetails addRespondent(RespondentDetails rDetails) {
		RespondentDetails rd = null;
		try {

			rd = em.merge(rDetails);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		return rd;
	}

	@Transactional
	public RespondentDetails deleteRespondent(User user, Long id) {
		RespondentDetails oldRespondent = null;
		RespondentDetails rDetails = null;
		user.setMod_by(id);
		user.setMod_date(new Date());
		oldRespondent = em.find(RespondentDetails.class, id);
		oldRespondent.setRt_rec_status(2);
		rDetails = em.merge(oldRespondent);

		return rDetails;
	}

	@Transactional
	public List<RegisteredCaseDetails> getDraftDetails(Long um_id) {
	List<RegisteredCaseDetails> rcdDetails=null;
		rcdDetails= em.createQuery("SELECT rcd FROM RegisteredCaseDetails rcd where rcd.rcd_cr_by ="+um_id+" order by rcd.rcd_id ").getResultList();
		return rcdDetails;
	}

	
	@Transactional
	public List<PetitionerDetails> getPetitioner(Long id) {
		
		List<PetitionerDetails> result=null;
		Query query=null;
		query = em.createQuery(" SELECT pt from PetitionerDetails pt where pt.pt_rec_status=1 and pt.pt_rcd_mid=:id order by pt.pt_sequence asc").setParameter("id", id);
		result=query.getResultList();
		return result;
	}


	@Transactional
	public List<RespondentDetails> getRespondent(Long id) {
		List<RespondentDetails> result=null;
		Query query=null;
		query = em.createQuery(" SELECT rt from RespondentDetails rt where rt.rt_rec_status=1 and rt.rt_rcd_mid=:id order by rt.rt_sequence asc").setParameter("id", id);
		result=query.getResultList();
		return result;
	}
       @Transactional
	public List<District> getDistrictList() {
		List<District> result=null;
		Query query=null;
		query = em.createQuery(" SELECT dt from District dt");
		result=query.getResultList();
		return result;
	}

      @Transactional
	public List<State> getStateList() {
		List<State> result=null;
		Query query=null;
		query = em.createQuery(" SELECT st from State st");
		result=query.getResultList();
		return result;
	}

	public List<CaseType> getCasetypes() {
		List<CaseType> result=null;
		Query query=null;
		query = em.createQuery(" SELECT ct from CaseType ct where ct.ct_status=1");
		result=query.getResultList();
		return result;
	}
	 	@Transactional
		public PetitionerDetails getFirstPetitioner(Long id) {
			PetitionerDetails result=new PetitionerDetails();
			try{
			Query query=null;
			query = em.createQuery("SELECT pt from PetitionerDetails pt where pt.pt_rec_status=1 and pt.pt_rcd_mid=:id order by pt_id asc").setParameter("id", id);
			result=(PetitionerDetails)query.setMaxResults(1).getSingleResult();
			}catch(Exception e){
				e.printStackTrace();
			}
			return result;

		}
	    @Transactional
		public RespondentDetails getFirstRespondent(Long id) {
			RespondentDetails result=new RespondentDetails();
	   		try{
	   		Query query=null;
	   		query = em.createQuery(" SELECT rt from RespondentDetails rt where rt.rt_rec_status=1 and rt.rt_rcd_mid=:id order by rt_id asc").setParameter("id", id);
	   		result=(RespondentDetails) query.setMaxResults(1).getSingleResult();
	   		}catch(Exception e){
	   			e.printStackTrace();
	   		}
	              return result;
	       }
	@Transactional
	public List<ActDetails> getActDetails(Long id) {
		
		List<ActDetails> result=null;
		Query query=null;
		try{
		query = em.createQuery(" SELECT act from ActDetails act where act.act_rec_status=1 and act.act_rcd_mid=:id").setParameter("id", id);
		result=query.getResultList();
		}catch(Exception e){
   			e.printStackTrace();
   		}
		return result;
	}
	
	
	@Transactional
	public List<ActsectionMaster> getActSecMaster(Integer code) {
		
		List<ActsectionMaster> result=null;
		
		try{
			Query query=null;
			query = em.createQuery(" SELECT act from ActsectionMaster act where act.act_code=:code order by act.asm_id").setParameter("code", code);
			/*result=(ActsectionMaster) query.getSingleResult();*/
			result= query.setMaxResults(1).getResultList();
	   		}catch(Exception e){
	   			e.printStackTrace();
	   		}
		
		
		
		return result;
	}
	
	@Transactional
	public List<ActMaster> getActMaster(Integer code) {
		
		List<ActMaster> result=null;
		
		try{
			Query query=null;
			query = em.createQuery(" SELECT act from ActMaster act where act.act_id=:code  ").setParameter("code", code.longValue());
			/*result=(ActsectionMaster) query.getSingleResult();*/
			result= query.setMaxResults(1).getResultList();
	   		}catch(Exception e){
	   			e.printStackTrace();
	   		}
		
		
		
		return result;
	}
	
	
@Transactional
	public List<ImpugnedOrder> getImpugnedOrder(Long id) {
		List<ImpugnedOrder> result=null;
		Query query=null;
		query = em.createQuery(" SELECT io from ImpugnedOrder io where io.io_rec_status=1 and io.io_rcd_mid=:id").setParameter("id", id);
		result=query.getResultList();
		return result;
}

@Transactional
public List<ImpugnedOrder> getAlreadyImpugnedOrder(ImpugnedOrder imp) {
	List<ImpugnedOrder> result=null;
	Query query=null;
	query = em.createQuery(" SELECT io from ImpugnedOrder io where io.io_case_no=:io_case_no and io.io_case_year=:io_case_year  and io.io_lc_case_type=:io_lc_case_type "
			+ "and io.io_district=:io_district and io.io_rec_status=1 and io.io_rcd_mid !=:io_rcd_mid")
			.setParameter("io_case_no", imp.getIo_case_no()).setParameter("io_case_year", imp.getIo_case_year()).setParameter("io_lc_case_type", imp.getIo_lc_case_type())
			.setParameter("io_district", imp.getIo_district()).setParameter("io_rcd_mid", imp.getIo_rcd_mid());
	result=query.getResultList();
	return result;
}

@Transactional
public List<StNoDetails> getSessionTrack(Long id) {
	List<StNoDetails> result=null;
	Query query=null;
	query = em.createQuery(" SELECT io from StNoDetails io where io.snd_rec_status=1 and io.snd_rcd_mid=:id").setParameter("id", id);
	result=query.getResultList();
	return result;
}

@Transactional
public List<CrimeDetails> getCrimeDetails(Long id) {
	List<CrimeDetails> result=null;
	Query query=null;
	query = em.createQuery(" SELECT io from CrimeDetails io where io.cd_rec_status=1 and io.cd_rcd_mid=:id").setParameter("id", id);
	result=query.getResultList();
	return result;
}


@Transactional
public List<PetitionerDetails> getPetitionerForCis(Long id) {
	
	List<PetitionerDetails> result=null;
	Query query=null;
	query = em.createQuery(" SELECT pt from PetitionerDetails pt where pt.pt_rec_status=1 and pt.pt_sequence != 1 and pt.pt_rcd_mid=:id order by pt.pt_sequence asc").setParameter("id", id);
	result=query.getResultList();
	return result;
}


@Transactional
public List<RespondentDetails> getRespondentForCis(Long id) {
	List<RespondentDetails> result=null;
	Query query=null;
	query = em.createQuery(" SELECT rt from RespondentDetails rt where rt.rt_rec_status=1 and rt.rt_sequence != 1 and  rt.rt_rcd_mid=:id order by rt.rt_sequence asc").setParameter("id", id);
	result=query.getResultList();
	return result;
}

@Transactional
public CourtFee getEcourtFee(Long id) {

	CourtFee result=null;
    Query query=null;
	query = em.createQuery("SELECT cf from CourtFee cf where cf.cf_rcd_mid=:id").setParameter("id", id).setMaxResults(1);
	try {
		result=(CourtFee) query.getSingleResult();
	} catch (Exception e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	return result;
}
@Transactional
	public List<TrialCourt> getTrialCourt(Long id) {
		List<TrialCourt> result=null;
		Query query=null;
		query = em.createQuery(" SELECT tr from TrialCourt tr where tr.tr_rec_status=1 and tr.tr_rcd_mid=:id").setParameter("id", id);
		result=query.getResultList();
		return result;
}
   @Transactional
	public List<CourtFee> getCourtFee(Long id) {
		
		List<CourtFee> result=null;
		Query query=null;
		query = em.createQuery(" SELECT cf from CourtFee cf where cf.cf_rec_status=1 and cf.cf_rcd_mid=:id").setParameter("id", id);
		result=query.getResultList();
		return result;
	}
   

   public List<ActMaster> getActMaster() {
	// TODO Auto-generated method stub
		List<ActMaster> result=null;
		Query query=null;
		query = em.createQuery("SELECT a from ActMaster a");
		result=query.getResultList();
		return result;
   }
   public Integer getDraftsByUserId(Long um_id) {
		// TODO Auto-generated method stub
		Integer result=0;
		Query query=em.createQuery("SELECT Count(d) FROM RegisteredCaseDetails d where  d.rcd_cr_by=:cr_by").setParameter("cr_by",um_id );
		result= Integer.parseInt(query.getSingleResult().toString());
	
		return result;
	
	}
   
   
   public List<CaseCheckListMapping> getCheckList(Long doc) {
		// TODO Auto-generated method stub
		List<CaseCheckListMapping> result=null;
		Query query=null;
		query = em.createQuery("SELECT c from CaseCheckListMapping c where c.cm_rec_status=1 and c.cm_rcd_mid=:id").setParameter("id", doc);
		result=query.getResultList();
		return result;
	}
   public List<CaveatCheckListMapping> getCaveatCheckList(Long doc) {
		// TODO Auto-generated method stub
		List<CaveatCheckListMapping> result=null;
		Query query=null;
		query = em.createQuery("SELECT c from CaveatCheckListMapping c where c.cm_rec_status=1 and c.cm_cav_mid=:id").setParameter("id", doc);
		result=query.getResultList();
		return result;
	}
   public List<LowerCourtCaseType> getLowerCourtCaseTypes() {
		// TODO Auto-generated method stub
		List<LowerCourtCaseType> result=null;
		Query query=null;
		query = em.createQuery("SELECT l from LowerCourtCaseType l");
		result=query.getResultList();
		return result;
	}

	public List<LowerCourtTypes> getLowerCourtList() {
		// TODO Auto-generated method stub
		List<LowerCourtTypes> result=null;
		Query query=null;
		query = em.createQuery("SELECT l from LowerCourtTypes l");
		result=query.getResultList();
		return result;
	}
	
	
	public Integer getCountByStage(Long lk_id, Long um_id) {
		// TODO Auto-generated method stub
		Integer result=0;
		Query query=em.createQuery("SELECT Count(d) FROM RegisteredCaseDetails d where d.rcd_stage_lid=:rcd_stage_lid and d.rcd_cr_by = :cr_by").setParameter("rcd_stage_lid", lk_id).setParameter("cr_by", um_id);
		result= Integer.parseInt(query.getSingleResult().toString());
	
		return result;
	}
	public Integer getDraftCount(Long um_id){
		Integer count=0;
		Query query=em.createQuery("SELECT Count(d) FROM RegisteredCaseDetails d where d.rcd_cr_by = :cr_by").setParameter("cr_by", um_id);
		count= Integer.parseInt(query.getSingleResult().toString());
		return count;
	}
	public Integer getCaveatCount(Long um_id){
		Integer result=0;
		Query query=em.createQuery("SELECT Count(d) FROM Caveat d where d.cav_cr_by = :cr_by").setParameter("cr_by", um_id);
		result= Integer.parseInt(query.getSingleResult().toString());
	
		return result;
	}
	public Integer getApplicationCount(Long um_id){
		Integer count=0;
		Query query=em.createQuery("SELECT Count(d) FROM Application d where d.ap_cr_by = :cr_by").setParameter("cr_by", um_id);
		count= Integer.parseInt(query.getSingleResult().toString());
		return count;
	}
	
	public Integer getCountByStageCaveat(Long lk_id, Long um_id) {
		// TODO Auto-generated method stub
		Integer result=0;
		Query query=em.createQuery("SELECT Count(d) FROM Caveat d where d.cav_stage_lid=:rcd_stage_lid and d.cav_cr_by = :cr_by").setParameter("rcd_stage_lid", lk_id).setParameter("cr_by", um_id);
		result= Integer.parseInt(query.getSingleResult().toString());
	
		return result;
	}
	
	public Integer getCountByStageApplication(Long lk_id, Long um_id) {
		// TODO Auto-generated method stub
		Integer result=0;
		Query query=em.createQuery("SELECT Count(d) FROM Application d where d.ap_stage_lid=:rcd_stage_lid and d.ap_cr_by = :cr_by").setParameter("rcd_stage_lid", lk_id).setParameter("cr_by", um_id);
		result= Integer.parseInt(query.getSingleResult().toString());
	
		return result;
	}
	@Transactional
	public List<Caveat> searchCaveat(Long ct_type, Long dist_id, String dates) {
		// TODO Auto-generated method stub
			List<Caveat> result = new ArrayList<Caveat>() ;
			
			Date d = new Date();//intialize your date to any date 
			Calendar cal = Calendar.getInstance();
			cal.setTime(d);
			cal.add(Calendar.DATE, -90);
			Date dateBefore30Days = cal.getTime();
			SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
			String format = formatter.format(dateBefore30Days);			
			try
			{
				String dateQuery="";
				if(dates!="")
					dateQuery=" and c.cav_judgmnt_date In ("+dates+")";
				
				String sql="select c from Caveat c where c.cav_dist_mid="+dist_id
						+" and c.cav_cr_date > '"+format+"' "+dateQuery;
				
				System.out.println("new caveat sql="+sql);
				result = em.createQuery(sql).getResultList();
			
			}
			catch(Exception e)
			{
			 	e.printStackTrace();
			}
			return result;
		
	}

	public List<CaveatOld> searchCaveatOld(Long ct_type, Long dist_id, String dates) {
		// TODO Auto-generated method stub
		List<CaveatOld> result = new ArrayList<CaveatOld>() ;
		Date d = new Date();//intialize your date to any date 
		Calendar cal = Calendar.getInstance();
		cal.setTime(d);
		cal.add(Calendar.DATE, -90);
		Date dateBefore30Days = cal.getTime();
		SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
		String format = formatter.format(dateBefore30Days);
		try
		{
			String dateQuery="";
			if(dates!="")
				dateQuery=" and c.cav_judgmnt_date In ("+dates+")";
			
			
			String sql="select c from CaveatOld c where c.cav_dist_mid="+dist_id
					+" and c.cav_cr_date > '"+format+"' "+dateQuery;
			System.out.println("old caveat sql="+sql);
			result = em.createQuery(sql).getResultList();
		
		}
		catch(Exception e)
		{
		 	e.printStackTrace();
		}
		return result;
	}

	@Transactional
	public List<RegisteredCaseDetails> getCaseDetailsByStage(Long um_id,Long stageId) {
		// TODO Auto-generated method stub
		List<RegisteredCaseDetails> rcdDetails=new ArrayList<RegisteredCaseDetails>();
		rcdDetails= em.createQuery("SELECT rcd FROM RegisteredCaseDetails rcd where rcd.rcd_assign_to =:um_id and rcd.rcd_stage_lid=:stageId order by rcd.rcd_id ").setParameter("um_id", um_id).setParameter("stageId", "stageId").getResultList();
		return rcdDetails;
	}
	
	@Transactional
	public Date getCaseDetailsByStage(Long rcdId) {
		// TODO Auto-generated method stub
		Date d= new Date();
		
		d= (Date) em.createQuery("SELECT rcd.rcs_cr_date FROM CaseFileStage rcd where rcd.rcs_rcd_mid =:um_id and rcd.rcs_stage_lid=:stageId order by rcd.rcs_id ASC").
				setMaxResults(1).setParameter("um_id", rcdId).setParameter("stageId", 1000036L).getSingleResult();
		return d;
	}
	
	
	@Transactional
	public CaseType getCaseTypeById(Long id) {
		
		CaseType r= new CaseType();
		try {
			Query query  =  em.createQuery("SELECT r from CaseType r WHERE r.ct_id =:id");
			query.setParameter("id", id);
			r= (CaseType) query.getSingleResult();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return r;
	}
	@Transactional
	public LowerCourtCaseType getLCCaseTypeById(Long id) {
		
		LowerCourtCaseType r= new LowerCourtCaseType();
		try {
			Query query  =  em.createQuery("SELECT r from LowerCourtCaseType r WHERE r.ct_id =:id");
			query.setParameter("id", id);
			r= (LowerCourtCaseType) query.getSingleResult();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return r;
	}
	@Transactional
	public List<PetitionUploaded> getUploadedPetition(Long rcd_id) {
		List<PetitionUploaded> result=new ArrayList<PetitionUploaded>();
		
		try{
			result = em.createQuery("SELECT pu FROM PetitionUploaded pu  where pu.pu_rcd_mid="+rcd_id+" and pu.pu_rec_status=1 ").getResultList();
		}catch(Exception e)	{
			e.printStackTrace();
		}
		return result;
	}

	@Transactional
	public RegisteredCaseDetails saveCaseDetails(RegisteredCaseDetails r) {
		RegisteredCaseDetails result=null;
	    
		  result=em.merge(r);
		
		return result;
	}
	
	
	@Transactional
	public CourtFee saveCourtFee(CourtFee r) {
		CourtFee result=null;
	    
		  result=em.merge(r);
		
		return result;
	}
	
	
	@Transactional
	public DefectRemovalByOrder saveDefectRemoval(DefectRemovalByOrder r) {
		DefectRemovalByOrder result=null;
	    
		  result=em.merge(r);
		
		return result;
	}
	
	@Transactional
	public CaseFileReallocate saveCaseFileReallocate(CaseFileReallocate r) {
		CaseFileReallocate result=null;
	    
		  result=em.merge(r);
		
		return result;
	}
	
	@Transactional
	public List<RegisteredCaseDetails> searchCaseFiles(Long stageId, String stageDate,String stageDate1) {
		// TODO Auto-generated method stub
		List<RegisteredCaseDetails> rcdDetails=new ArrayList<RegisteredCaseDetails>();
		if(stageDate!=null && stageDate1!=null)
		{
			try {
				rcdDetails=em.createQuery("SELECT rcd FROM RegisteredCaseDetails rcd, CaseFileStage cfs where rcd.rcd_id=cfs.rcs_rcd_mid and rcd.rcd_stage_lid="+stageId+" and to_date(to_char(cfs.rcs_cr_date,'yyyy-mm-dd'),'yyyy-mm-dd') between to_date('"+stageDate+"','yyyy-mm-dd')"
			  				+ " and  to_date('"+stageDate1+"','yyyy-mm-dd') and cfs.rcs_stage_lid="+stageId+" order by cfs.rcs_id").getResultList();
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}else
		{
			try {
				rcdDetails= em.createQuery("SELECT rcd FROM RegisteredCaseDetails rcd where rcd.rcd_stage_lid=:stageId order by rcd.rcd_id ").setParameter("stageId",stageId).getResultList();
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		return rcdDetails;
	}
	
	
	@Transactional
	public List<RegisteredCaseDetails> reportedCaseFiles(Long stageId, Long um_id) {
		// TODO Auto-generated method stub
		List<RegisteredCaseDetails> rcdDetails=new ArrayList<RegisteredCaseDetails>();
		
			try {
				rcdDetails= em.createQuery("SELECT rcd FROM RegisteredCaseDetails rcd where rcd.rcd_stage_lid=:stageId and rcd.rcd_assign_to=:um_id order by rcd.rcd_id ")
						.setParameter("stageId",stageId).setParameter("um_id",um_id).getResultList();
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		
		return rcdDetails;
	}
	
	@Transactional
	public List<RegisteredCaseDetails> searchCaseFilesForCSV(Long stageId) {
		// TODO Auto-generated method stub
		List<RegisteredCaseDetails> rcdDetails=new ArrayList<RegisteredCaseDetails>();
			try {
				rcdDetails= em.createQuery("SELECT rcd FROM RegisteredCaseDetails rcd,CaseFileStage cfs where rcd.rcd_id=cfs.rcs_rcd_mid and rcd.rcd_stage_lid=:stageId and cfs.rcs_stage_lid=:stageId order by cfs.rcs_cr_date ").setParameter("stageId",stageId).getResultList();
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		return rcdDetails;
	}
	
	@Transactional
	public StampReporterData getStampReporterData(Long id) {

		StampReporterData result=null;
	    Query query=null;
		query = em.createQuery("SELECT srd from StampReporterData srd where srd.srd_rcd_mid=:id  ORDER BY srd.srd_id DESC").setParameter("id", id).setMaxResults(1);
		try {
			result=(StampReporterData) query.getSingleResult();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return result;
	}
	
	@Transactional
	public StampReporterData getStampReporterDataByApplication(Long id) {

		StampReporterData result=null;
	    Query query=null;
		query = em.createQuery("SELECT srd from StampReporterData srd where srd.srd_ap_mid=:id").setParameter("id", id);
		try {
			result=(StampReporterData) query.getSingleResult();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return result;
	}
	@Transactional
	public List<CaseCheckListMapping> getCaseCheckListByAppStemp(Long id) {
		List<CaseCheckListMapping> result=null;
	    Query query=null;
		query = em.createQuery("SELECT ccl from CaseCheckListMapping ccl where ccl.cm_ap_mid=:id and ccl.cm_rec_status=1").setParameter("id", id);
		try {
			result=query.getResultList();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (List<CaseCheckListMapping>) result;
	}
	
	
	
	@Transactional
	public State getStateById(Long cav_state_mid) {
		// TODO Auto-generated method stub
		State result=new State();
		try{
		Query query=null;
		query = em.createQuery("SELECT s from State s where s.s_id=:cav_state_mid").setParameter("cav_state_mid", cav_state_mid);
		result=(State) query.getSingleResult();
		}catch(Exception e){
			e.printStackTrace();
		}
		return result;
	}
	@Transactional
	public CaseFileDetail saveCaseFileDetails(CaseFileDetail c) {
		CaseFileDetail result=null;
	    
		  result=em.merge(c);
		
		return result;
	}
	@Transactional
	public CaseType getCaseTypeByLabel(String label) {
		
		CaseType r= new CaseType();
		try {
			Query query  =  em.createQuery("SELECT r from CaseType r WHERE r.ct_label =:label");
			query.setParameter("label", label);
			r= (CaseType) query.getSingleResult();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return r;
	}
	public List<CaseCheckListMapping> getCaseReportingHistory(Long doc) {
		// TODO Auto-generated method stub
		List<CaseCheckListMapping> result=null;
		Query query=null;
		query = em.createQuery("SELECT c from CaseCheckListMapping c where c.cm_rcd_mid=:id").setParameter("id", doc);
		result=query.getResultList();
		return result;
	}
	
	public List<SmsLog> getSmsLog(Long doc) {
		// TODO Auto-generated method stub
		List<SmsLog> result=null;
		Query query=null;
		query = em.createQuery("SELECT c from SmsLog c where c.sl_rcd_app_cav_mid=:id").setParameter("id", doc);
		result=query.getResultList();
		return result;
	}
	@Transactional
	public District getDistrictById(Long id) {
		District result=null;
		result = (District) em.createQuery(" SELECT dt from District dt where dt.dt_id=:id").setParameter("id", id).getSingleResult();
	   return result;
	}
	@Transactional
	public Caveat getCaveat(int no,int year) {

		Caveat result=null;
	    Query query=null;
		query = em.createQuery("SELECT c from Caveat c where c.cav_no=:no and c.cav_year=:year").setParameter("no", no).setParameter("year", year);
		try {
			result=(Caveat) query.getSingleResult();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return result;
	}
	@Transactional
	public Long getEcourtFeesSum(Long id) {

		Long result=null;
	    Query query=null;
		query = em.createQuery("SELECT sum(cf.cf_amount) from CourtFee cf where cf.cf_rcd_mid=:id and cf.cf_rec_status=1").setParameter("id", id);
		try {
			result=(Long) query.getSingleResult();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return result;
	}
	public CaseFileDetail getCaseFile(Long caseType,String caseNo,Integer caseYear) {
		// TODO Auto-generated method stub
		CaseFileDetail result =null;
		
		try {
			result = (CaseFileDetail) em.createQuery("SELECT c FROM CaseFileDetail c where c.fd_case_type=:fd_case_type and c.fd_case_no=:fd_case_no and c.fd_case_year=:fd_case_year")
					.setParameter("fd_case_type", caseType).setParameter("fd_case_no", caseNo).setParameter("fd_case_year", caseYear)
					.getSingleResult();
		} catch (Exception e) {
			e.printStackTrace();
		}

		return result;
	}
	
	@Transactional
	public List<RegisteredCaseDetails> printCaseFiles(Long stageId, String stageDate,String stageDate1) {
		// TODO Auto-generated method stub
		List<RegisteredCaseDetails> rcdDetails=new ArrayList<RegisteredCaseDetails>();
		if(stageDate!=null && stageDate1!=null)
		{
			try {
				rcdDetails=em.createQuery("SELECT rcd FROM RegisteredCaseDetails rcd, CaseFileStage cfs where cfs.rcs_stage_lid=rcd.rcd_stage_lid and rcd.rcd_id=cfs.rcs_rcd_mid and rcd.rcd_stage_lid IN(1000042,1000043) and to_date(to_char(cfs.rcs_cr_date,'yyyy-mm-dd'),'yyyy-mm-dd') between to_date('"+stageDate+"','yyyy-mm-dd')"
			  				+ " and  to_date('"+stageDate1+"','yyyy-mm-dd') and cfs.rcs_stage_lid IN(1000042,1000043) order by cfs.rcs_id").getResultList();
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}else
		{
			try {
				rcdDetails= em.createQuery("SELECT rcd FROM RegisteredCaseDetails rcd where rcd.rcd_stage_lid=:stageId order by rcd.rcd_id ").setParameter("stageId",stageId).getResultList();
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		return rcdDetails;
	}
	
	@Transactional
	public List<RegisteredCaseDetails> printCaseFiles1() {
		// TODO Auto-generated method stub
		List<RegisteredCaseDetails> rcdDetails=new ArrayList<RegisteredCaseDetails>();
		
			try {
				rcdDetails=em.createQuery("SELECT rcd FROM RegisteredCaseDetails rcd where  rcd.rcd_stage_lid IN(1000042,1000043) order by rcd.rcd_id").getResultList();
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		
		return rcdDetails;
	}
	
	
	}
