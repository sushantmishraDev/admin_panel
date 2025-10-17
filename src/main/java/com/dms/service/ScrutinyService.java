package com.dms.service;

import java.util.Date;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.dms.model.AllowEfiling;
import com.dms.model.AppScrutionRemark;
import com.dms.model.Application;
import com.dms.model.ApplicationCheckListMapping;
import com.dms.model.ApplicationStage;
import com.dms.model.BSApplicationCheckListMapping;
import com.dms.model.CaseCheckListMapping;
import com.dms.model.CaseFileDetail;
import com.dms.model.CaseFileStage;
import com.dms.model.CaseType;
import com.dms.model.CaseTypeChangeLog;
import com.dms.model.Caveat;
import com.dms.model.CaveatCheckListMapping;
import com.dms.model.CheckList;
import com.dms.model.CriminalDetailUpload;
import com.dms.model.DefectRemovalByOrder;
import com.dms.model.District;
import com.dms.model.IndexField;
import com.dms.model.LowerCourtCaseType;
import com.dms.model.LowerCourtTypes;
import com.dms.model.PetitionUploaded;
import com.dms.model.PetitionerDetails;
import com.dms.model.RegisteredCaseDetails;
import com.dms.model.ScrutionRemark;
import com.dms.model.SessionTrackerUpload;
import com.dms.model.StampReporterData;
import com.dms.model.SubApplication;
import com.dms.model.SubmitBsCheckListMapping;
import com.dms.model.User;
import com.dms.model.UserRole;

@Service
public class ScrutinyService 
{
	@PersistenceContext
	private EntityManager em;
	
	
	
	@Transactional
	 public boolean deleteCriminalDetail(Long id) 
	 {
		 boolean flag=false;
		 	CriminalDetailUpload oldDocument=null;
		 	oldDocument=em.find(CriminalDetailUpload.class, id);
		 	try {
		    em.remove(oldDocument);
		 	}
		 	catch(Exception e) {
		 		
		 	}
		    flag= true;
		    return flag;
	 }
	
	@Transactional
	 public boolean deleteSt(Long id) 
	 {
		 boolean flag=false;
		 	SessionTrackerUpload oldDocument=null;
		 	oldDocument=em.find(SessionTrackerUpload.class, id);
		 	try {
		    em.remove(oldDocument);
		 	}
		 	catch(Exception e) {
		 		
		 	}
		    flag= true;
		    return flag;
	 }
	
	 public List<LowerCourtCaseType> getLowerCourtCaseTypes() {
			// TODO Auto-generated method stub
			List<LowerCourtCaseType> result=null;
			Query query=null;
			query = em.createQuery("SELECT l from LowerCourtCaseType l");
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
	
	 public List<LowerCourtTypes> getLowerCourtList() {
			// TODO Auto-generated method stub
			List<LowerCourtTypes> result=null;
			Query query=null;
			query = em.createQuery("SELECT l from LowerCourtTypes l");
			result=query.getResultList();
			return result;
		}
	
	@Transactional
	public Integer getCount(Long rcd_id) {
		// TODO Auto-generated method stub
		Integer count=0;
		try {
			Query query=em.createQuery("SELECT Count(d) FROM CriminalDetailUpload d where d.cdu_rcd_mid=:cdu_rcd_mid").setParameter("cdu_rcd_mid",rcd_id);
			count= Integer.parseInt(query.getSingleResult().toString());
		} catch (NumberFormatException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}		
		return count;
	}
	
	@Transactional
	public IndexField getIndexField(Long if_id) 
	{
		IndexField result =new IndexField();
		try {
			result=(IndexField) em.createQuery("select ifd from IndexField ifd where ifd.if_id=:if_id ").setParameter("if_id", if_id).getSingleResult();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return result;
	}
	
	@Transactional
	public List<CheckList> getCheckList(String type)
	{
		List<CheckList> result=null;
		Query query = em.createQuery(" SELECT cl from CheckList cl where cl.type=:type");
		query.setParameter("type", type);
		result=query.getResultList();
		return result;
	}
	
	@Transactional
	public CaseCheckListMapping saveCheckList(CaseCheckListMapping cclm) {

		CaseCheckListMapping master = null;
		try {
			master = em.merge(cclm);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return master;
	}
	
	@Transactional
	public SessionTrackerUpload sessionTracker(SessionTrackerUpload stu) {

		SessionTrackerUpload master = null;
		try {
			master = em.merge(stu);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return master;
	}
	
	@Transactional
	public CriminalDetailUpload saveCriminalDetail(CriminalDetailUpload cdu) {

		CriminalDetailUpload master = null;
		try {
			master = em.merge(cdu);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return master;
	}
	
	@Transactional
	public CaveatCheckListMapping saveCaveatCheckList(CaveatCheckListMapping mapping) {
		// TODO Auto-generated method stub
		CaveatCheckListMapping master = null;
		try {
			master = em.merge(mapping);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return master;
	}
	/*@Transactional
	public List<Object> getUserList(String rolename, Long stage) {
		// TODO Auto-generated method stub
		List<Object> result1=new ArrayList<Object>();
		
		
			Query query=em.createNativeQuery("select count(*),d.rcd_assign_to from (select count(*),c.ib_mid,c.fd_assign_to from Case_File_Details c where c.fd_stage_lid="+stage+" and  c.fd_assign_to in("
					+ "select u.um_id from User_master u where u.um_vendor_id ="+teamId+" and u.um_avilable_status='Y' and u.um_shift_lid="+shiftId+" and u.um_rec_status=1 and u.um_id In(select ur.ur_um_mid from User_Role ur where ur.ur_role_id =(select l.lk_id from Lookup l"
					+ " where l.lk_longname='"+rolename+"'))) group by  c.ib_mid,c.fd_assign_to) d group by d.fd_assign_to");
			
			System.out.println("query2="+query);
			try{
			result1=query.getResultList();
	} catch (Exception e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
		
		return result1;
	}*/
	@Transactional
	public ApplicationCheckListMapping saveApplicationCheckList(ApplicationCheckListMapping mapping) {
		// TODO Auto-generated method stub
		ApplicationCheckListMapping master = null;
		try {
			master = em.merge(mapping);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return master;
	}
	
	@Transactional
	public BSApplicationCheckListMapping saveBSApplicationCheckList(BSApplicationCheckListMapping mapping) {
		// TODO Auto-generated method stub
		BSApplicationCheckListMapping master = null;
		try {
			master = em.merge(mapping);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return master;
	}
	
	
	
	
	
	
	/*@Transactional
	public List<RegisteredCaseDetails> getCaseDetails(Long um_id) {
	List<RegisteredCaseDetails> rcdDetails=null;
		rcdDetails= em.createQuery("SELECT rcd FROM RegisteredCaseDetails rcd where rcd.rcd_assign_to ="+um_id+" order by rcd.rcd_id ").getResultList();
		return rcdDetails;
	}*/
	
/*	@Transactional
	public List<RegisteredCaseDetails> getCaseDetails(Long um_id) {
	List<RegisteredCaseDetails> rcdDetails=null;
		rcdDetails= em.createNativeQuery("SELECT rcd.rcd_draft_no,rcd.rcd_diary_no, "
				+ "(SELECT pt_name from petitioner_details  where pt_sequence =1 and pt_rec_status=1 and pt_rcd_mid  =rcd.rcd_id ) as petioner_name, "
				+ "(SELECT rt_name from respondent_details  where rt_sequence =1 and rt_rec_status=1 and rt_rcd_mid  =rcd.rcd_id ) as respondent_name, "
				+ "(select ct_label from case_types  where ct_id=rcd.rcd_ct_id), "
				+ "(SELECT rcs_cr_date from registered_case_stages  where rcs_stage_lid =1000036 and rcs_rcd_mid  =rcd.rcd_id order by rcs_id desc limit 1) as submit_time, "
				+ "rcd.rcd_id FROM registered_case_details rcd where rcd.rcd_assign_to ="+um_id+" order by submit_time").getResultList();
		return rcdDetails;
	}*/
	
	@Transactional
	public List<Long> getSupervisor(Long um_id) {
	List<Long> rcdDetails=null;
		rcdDetails= em.createNativeQuery("SELECT u.um_id from User u where u.um_id In (select ur.ur_um_mid from UserRole ur where ur.ur_role_id = :um_id) ").setParameter("um_id", um_id).getResultList();
		return rcdDetails;
	}
	
	@Transactional
	public List<RegisteredCaseDetails> getDefectiveCaseDetails(Long um_id) {
	List<RegisteredCaseDetails> rcdDetails=null;
		rcdDetails= em.createNativeQuery("SELECT rcd.rcd_draft_no,rcd.rcd_diary_no, "
				+ "(SELECT pt_name from petitioner_details  where pt_sequence =1 and pt_rec_status=1 and pt_rcd_mid  =rcd.rcd_id limit 1) as petioner_name, "
				+ "(SELECT rt_name from respondent_details  where rt_sequence =1 and rt_rec_status=1 and rt_rcd_mid  =rcd.rcd_id limit 1 ) as respondent_name, "
				+ "(select ct_label from case_types  where ct_id=rcd.rcd_ct_id), "
				+ "(SELECT rcs_cr_date from registered_case_stages  where rcs_stage_lid =1000067 and rcs_rcd_mid  =rcd.rcd_id order by rcs_id desc limit 1) as submit_time, "
				+ "rcd.rcd_id,rcd_remark FROM registered_case_details rcd where rcd.rcd_stage_lid=1000067 and rcd.rcd_assign_to ="+um_id+" order by submit_time").getResultList();
		return rcdDetails;
	}
	
	
	@Transactional
	public List<RegisteredCaseDetails> getRetrunCaseDetails(Long um_id) {
	List<RegisteredCaseDetails> rcdDetails=null;
		rcdDetails= em.createNativeQuery("SELECT rcd.rcd_draft_no,rcd.rcd_diary_no, "
				+ "(SELECT pt_name from petitioner_details  where pt_sequence =1 and pt_rec_status=1 and pt_rcd_mid  =rcd.rcd_id limit 1) as petioner_name, "
				+ "(SELECT rt_name from respondent_details  where rt_sequence =1 and rt_rec_status=1 and rt_rcd_mid  =rcd.rcd_id limit 1 ) as respondent_name, "
				+ "(select ct_label from case_types  where ct_id=rcd.rcd_ct_id), "
				+ "(SELECT rcs_cr_date from registered_case_stages  where rcs_stage_lid =1000082 and rcs_rcd_mid  =rcd.rcd_id order by rcs_id desc limit 1) as submit_time, "
				+ "rcd.rcd_id,rcd_remark,(select sr_remrk from scrution_remarks  where sr_rcd_mid =rcd.rcd_id and sr_stage=1000082 order by id desc limit 1) "
				+ "FROM registered_case_details rcd where rcd.rcd_stage_lid=1000082 and rcd.rcd_assign_to ="+um_id+" order by submit_time").getResultList();
		return rcdDetails;
	}
	
	
	@Transactional
	public List<RegisteredCaseDetails> getCaseDetails(Long um_id) {
	List<RegisteredCaseDetails> rcdDetails=null;
		rcdDetails= em.createNativeQuery("SELECT rcd.rcd_draft_no,rcd.rcd_diary_no, "
				+ "(SELECT pt_name from petitioner_details  where pt_sequence =1 and pt_rec_status=1 and pt_rcd_mid  =rcd.rcd_id limit 1 ) as petioner_name, "
				+ "(SELECT rt_name from respondent_details  where rt_sequence =1 and rt_rec_status=1 and rt_rcd_mid  =rcd.rcd_id limit 1 ) as respondent_name, "
				+ "(select ct_label from case_types  where ct_id=rcd.rcd_ct_id), "
				+ "(SELECT rcs_cr_date from registered_case_stages  where rcs_stage_lid =1000065 and rcs_rcd_mid  =rcd.rcd_id order by rcs_id desc limit 1) as submit_time, "
				+ "rcd.rcd_id,rcd_efile_jurisdiction,(select cfr_remark from case_file_reallocate  where cfr_rcd_mid  =rcd.rcd_id limit 1 )"
				+ " FROM registered_case_details rcd where  rcd.rcd_stage_lid=1000065 and rcd.rcd_assign_to ="+um_id+" order by submit_time").getResultList();
		return rcdDetails;
	}
	
	
	@Transactional
	public List<DefectRemovalByOrder> getDrp(Long am_id) {
		// TODO Auto-generated method stub
		List<DefectRemovalByOrder> master = null;
	    try {
			String query="SELECT a from DefectRemovalByOrder a where a.drp_assign_to=:am_id and a.drp_stage_lid in(1000077)";
			master= em.createQuery(query).setParameter("am_id", am_id).getResultList();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return master;
	}
	
	
	@Transactional
	public RegisteredCaseDetails getByCaseTypeNoYear(Long caseType, String caseNO, Integer caseyear) {

		RegisteredCaseDetails result=null;
	    Query query=null;
	    if(caseNO !=null && caseType!=null && caseyear!=null )
	    {
		    int case_no =Integer.parseInt(caseNO);
			query = em.createQuery(" SELECT rcd from RegisteredCaseDetails rcd where rcd.rcd_ct_id=:rcd_ct_id and rcd.rcd_case_no=:rcd_case_no and rcd.rcd_case_year=:rcd_case_year").setParameter("rcd_ct_id", caseType)
					.setParameter("rcd_case_no", case_no).setParameter("rcd_case_year", caseyear);
			result= (RegisteredCaseDetails) query.getSingleResult();
	    }
	    return result;
	}
	
	@Transactional
	public List<RegisteredCaseDetails> getSuperCaseDetails(Long um_id) {
	List<RegisteredCaseDetails> rcdDetails=null;
		rcdDetails= em.createNativeQuery("SELECT rcd.rcd_draft_no,rcd.rcd_diary_no, "
				+ "(SELECT pt_name from petitioner_details  where pt_sequence =1 and pt_rec_status=1 and pt_rcd_mid  =rcd.rcd_id limit 1 ) as petioner_name, "
				+ "(SELECT rt_name from respondent_details  where rt_sequence =1 and rt_rec_status=1 and rt_rcd_mid  =rcd.rcd_id limit 1) as respondent_name, "
				+ "(select ct_label from case_types  where ct_id=rcd.rcd_ct_id), "
				+ "(SELECT rcs_cr_date from registered_case_stages  where rcs_stage_lid =1000036 and rcs_rcd_mid  =rcd.rcd_id order by rcs_id desc limit 1) as submit_time, "
				+ "rcd.rcd_id,"
				+ "(SELECT (SELECT um_fullname from user_master where um_id=rcs_cr_by) from registered_case_stages  where rcs_stage_lid =1000066 "
				+ "and rcs_rcd_mid  =rcd.rcd_id order by rcs_id desc limit 1) as reporter,(select um_fullname from user_master where um_id=rcd_supervisor_stamp) as so "
				+ " FROM registered_case_details rcd where rcd.rcd_stage_lid=1000036 and rcd.rcd_assign_to in (select ur.ur_um_mid from user_role ur where ur.ur_role_id = :um_id) order by submit_time").setParameter("um_id", um_id).getResultList();
		return rcdDetails;
	}
	
	@Transactional
	public CaseFileStage getSumbitTime(Long id) {
		CaseFileStage cfs =null;
		List<CaseFileStage> cfs1=em.createQuery("SELECT r from CaseFileStage r  where r.rcs_stage_lid =1000036 and r.rcs_rcd_mid  ="+id+" order by r.rcs_id ASC")
				.setMaxResults(1).getResultList();
		cfs=cfs1.get(0);
	    return cfs;			
	
	}
	
	
	@Transactional
	public CaseFileStage getReportingTime(Long id) {
		CaseFileStage cfs =null;
		List<CaseFileStage> cfs1=em.createQuery("SELECT r from CaseFileStage r  where r.rcs_stage_lid =1000042 and r.rcs_rcd_mid  ="+id+" order by r.rcs_id DESC")
				.setMaxResults(1).getResultList();
		cfs=cfs1.get(0);
	    return cfs;			
	
	}
	
	/*@Transactional
	public List<Application> getApplicationDetails(Long um_id) {
		// TODO Auto-generated method stub
		List<Application> rcdDetails=null;
		rcdDetails= em.createQuery("SELECT ap FROM Application ap where ap.ap_assign_to ="+um_id+" order by ap.ap_id ").getResultList();
		return rcdDetails;
	}*/
	
	@Transactional
	public List<Application> getApplicationDetails(Long um_id) {
		// TODO Auto-generated method stub
		List<Application> rcdDetails=null;
		if(um_id==9)
		{
			rcdDetails= em.createNativeQuery("SELECT ap.ap_draft_no,ap.ap_diary_no,(select ct_label from case_types  where ct_id=cfd.fd_case_type),"
					+ " cfd.fd_case_no , cfd.fd_case_year ,ap.ap_applicant_name,(select at_name from application_types  where at_id=ap.ap_at_mid), "
					+ "ap.ap_id,ap.ap_source FROM Application ap,case_file_details cfd  where ap.ap_fd_mid=cfd.fd_id and ap.ap_stage_lid =1000058 "
					+ " and ap.ap_assign_to ="+um_id+" order by ap.ap_cr_date")
					.getResultList();
		}
		else
		{
			
			
		/*rcdDetails= em.createNativeQuery("SELECT ap.ap_draft_no,ap.ap_diary_no,(select ct_label from case_types  where ct_id=cfd.fd_case_type),"
				+ " cfd.fd_case_no , cfd.fd_case_year , cfd.fd_first_petitioner,cfd.fd_first_respondent,ap.ap_applicant_name,(select at_name from application_types  where at_id=ap.ap_at_mid), "
				+ "(SELECT as_cr_date from application_stage  where as_stage_lid =1000036 and as_ap_mid  =ap.ap_id order by as_id desc limit 1) as submit_time, "
				+ "ap.ap_id,ap.ap_source,cfd.fd_cr_by FROM Application ap,case_file_details cfd  where ap.ap_fd_mid=cfd.fd_id and ap.ap_stage_lid =1000036 and "
				+ "ap.ap_assign_to not in(select ur_um_mid from user_role where ur_role_id =1000056) order by submit_time limit 10")
				.getResultList();*/
			rcdDetails= em.createQuery("SELECT ap,"
					+ "(SELECT min(as_cr_date) from ApplicationStage  where as_stage_lid =1000036 and as_ap_mid  =ap.ap_id) as submit  "
					+ " FROM Application ap  where  ap.ap_stage_lid =1000036 and "
					+ "ap.ap_assign_to not in(select ur_um_mid from UserRole where ur_role_id =1000056) order by submit")
					.getResultList();
		}
		return rcdDetails;
	}

	/*@Transactional
	public List<Caveat> getCaveatDetails(Long um_id) {
		List<Caveat> rcdDetails=null;
		rcdDetails= em.createQuery("SELECT cav FROM Caveat cav where cav.cav_assign_to ="+um_id+" order by cav.cav_id ").getResultList();
		return rcdDetails;
	}*/
	
	@Transactional
	public List<Caveat> getCaveatDetails(Long um_id) {
		List<Caveat> rcdDetails=null;
		rcdDetails= em.createNativeQuery("SELECT cav.cav_draft_no,cav.cav_diary_no, "
				+ "(SELECT cpt_name from caveat_petitioner_details where cpt_sequence =1 and cpt_cav_mid  =cav.cav_id limit 1 ) as petioner_name, "
				+ "(SELECT crt_name from caveat_respondent_details where crt_sequence =1 and crt_cav_mid  =cav.cav_id limit 1 ) as respondent_name, "
				+ "(select ct_label from case_types  where ct_id=cav.cav_type), "
				+ "(SELECT cs_cr_date from caveat_stage where cs_stage_lid =1000036 and cs_cav_mid  =cav.cav_id order by cs_id desc limit 1) as submit_time, "
				+ "cav.cav_id FROM Caveat cav where cav.cav_assign_to in (select ur_um_mid from user_role where ur_role_id  =1000007) order by submit_time").getResultList();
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

	 public List<CaseCheckListMapping> getCaseCheckList(Long doc) {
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
   public List<ApplicationCheckListMapping> getApplicationCheckList(Long doc) {
		// TODO Auto-generated method stub
		List<ApplicationCheckListMapping> result=null;
		Query query=null;
		query = em.createQuery("SELECT c from ApplicationCheckListMapping c where c.cm_rec_status=1 and c.cm_ap_mid=:id").setParameter("id", doc);
		result=query.getResultList();
		return result;
	}
   	
   	@Transactional
	public StampReporterData saveStampReporterData(StampReporterData srd) {
		// TODO Auto-generated method stub
		StampReporterData result=null;
	    result=em.merge(srd);
		
	    return result;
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
	public AllowEfiling getAllowEfilingData(Long id) {

		AllowEfiling result=null;
	    Query query=null;
		query = em.createQuery("SELECT srd from AllowEfiling srd where srd.ae_reference_mid=:id ").setParameter("id", id);
		try {
			result=(AllowEfiling) query.getSingleResult();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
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
	public Application updateApplication(Long id,Long userid) {
   		Application old=null;
   		Application app =null;
   	       old=em.find(Application.class, id);
   		  old.setAp_assign_to(userid);
   	      app=em.merge(old);
		return app; 
	}
   	
	@Transactional
	public CaseFileStage updateRegisterCaseStage(CaseFileStage cfs) {
	
		CaseFileStage app =null;
   	      
   	      app=em.merge(cfs);
		return app; 
	}
    @Transactional
	public void saveBSSubmitApplicationCheckList(SubmitBsCheckListMapping cclp) {

      em.merge(cclp);
		
	}
     @Transactional
	public CaseFileDetail getCaseByApId(Long ap_fd_mid) {
    	 CaseFileDetail result=null;
 		Query query=null;
 		query = em.createQuery("SELECT cfd from CaseFileDetail cfd where cfd.fd_rec_status=1 and cfd.fd_id=:id").setParameter("id", ap_fd_mid);
 		result=(CaseFileDetail) query.getSingleResult();
 		return result;
 	}

     
	public List<Application> getBsApplicationList(Long um_id) {
		List<Application> rcdDetails=null;
		
		rcdDetails= em.createNativeQuery("SELECT ap.ap_draft_no,ap.ap_diary_no,(select ct_label from case_types  where ct_id=cfd.fd_case_type)," + 
				" cfd.fd_case_no , cfd.fd_case_year , cfd.fd_first_petitioner,cfd.fd_first_respondent,ap.ap_applicant_name,(select at_name from application_types  where at_id=ap.ap_at_mid)," + 
				"(SELECT as_cr_date from application_stage  where as_stage_lid =1000036 and as_ap_mid  =ap.ap_id order by as_id desc limit 1) as submit_time, " + 
				"ap.ap_id,ap.ap_source,cfd.fd_cr_by FROM Application ap,case_file_details cfd  where ap.ap_fd_mid=cfd.fd_id and ap.ap_stage_lid in(1000036,1000059) and ap.ap_assign_to ="+um_id+"  order by submit_time").getResultList();
		
					
			/*rcdDetails= em.createNativeQuery("SELECT ap.ap_draft_no,ap.ap_diary_no,(select ct_label from case_types  where ct_id=cfd.fd_case_type)," + 
					" cfd.fd_case_no , cfd.fd_case_year , cfd.fd_first_petitioner,cfd.fd_first_respondent,ap.ap_applicant_name,(select at_name from application_types  where at_id=ap.ap_at_mid)," + 
					"(SELECT as_cr_date from application_stage  where as_stage_lid =1000036 and as_ap_mid  =ap.ap_id order by as_id desc limit 1) as submit_time, " + 
					"ap.ap_id,ap.ap_source,cfd.fd_cr_by FROM Application ap,case_file_details cfd  where ap.ap_fd_mid=cfd.fd_id and ap.ap_stage_lid in(1000036,1000059) and ap.ap_assign_to ="+um_id+"  order by submit_time").getResultList();
			*/
		return rcdDetails;
		
	}
	
	public List<Application> getRegistarApplicationList(Long um_id) {
		List<Application> applications=null;
					
		try {
			applications= em.createQuery("SELECT a FROM Application a where a.ap_assign_to="+um_id+" and a.ap_stage_lid=1000059 order by a.ap_id ").getResultList();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return applications;
		
	}
	

	  @Transactional
	  public List<SubmitBsCheckListMapping> getSubmitBsCheckListMappingByApId(Long cm_ap_mid) {
	      	 List<SubmitBsCheckListMapping> result=null;
	    		Query query=null;
	    		query = em.createQuery("SELECT scm from SubmitBsCheckListMapping scm where scm.cm_rec_status=1 and scm.cm_ap_mid=:id").setParameter("id", cm_ap_mid);
	    		result=(List<SubmitBsCheckListMapping>) query.getResultList();
	    		return result;
	    	}
	  
	  @Transactional
	  public SubApplication deleteSubApplication(User user, Long sb_ap_id) {
		  
		  	SubApplication subApplication = null;
			subApplication = em.find(SubApplication.class, sb_ap_id);
			
			subApplication.setSb_ap_rec_status(0);
			subApplication.setSb_ap_mod_by(user.getUm_id());
			subApplication.setSb_ap_mod_date(new Date());
			
			subApplication = em.merge(subApplication);

			return subApplication;
		}

	public Integer getStampReporterDataMaxSequence(Long id) {
		Integer result=null;
		 Query query=null;
		try{
			query = em.createQuery("SELECT count(st.srd_rcd_mid) FROM StampReporterData st where st.srd_rcd_mid=:id").setParameter("id", id);
		   result= (Integer) query.getSingleResult();
		}catch(Exception e)	{
			e.printStackTrace();
		}
		return result;
	}

	public List<CriminalDetailUpload> getCriminalDetailUpload(Long rcd_id) {
		
		List<CriminalDetailUpload> cdu =null;
 	      
		try {
			cdu=  em.createQuery("SELECT a FROM CriminalDetailUpload a where a.cdu_rcd_mid=:rcd_id and a.cdu_rec_status=1").setParameter("rcd_id",rcd_id).getResultList();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return cdu;
	
	}
public List<SessionTrackerUpload> getSessionTrackerByRcd(Long rcd_id) {
		
		List<SessionTrackerUpload> cdu =null;
 	      
		try {
			cdu=  em.createQuery("SELECT a FROM SessionTrackerUpload a where a.stu_rcd_mid=:rcd_id and a.stu_rec_status=1").setParameter("rcd_id",rcd_id).getResultList();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return cdu;
	
	}


	public CriminalDetailUpload getCriminalDetailUploadById(Long id) {
		CriminalDetailUpload cdu =null;
		try {
		cdu =	em.find(CriminalDetailUpload.class,id);
		}
		catch(Exception e) {
			
		}
		return cdu;
	}
	public SessionTrackerUpload getSessionTrackerById(Long id) {
		SessionTrackerUpload stu =null;
		try {
		stu =	em.find(SessionTrackerUpload.class,id);
		}
		catch(Exception e) {
			
		}
		return stu;
	}
	public SessionTrackerUpload getSessionTrackerUploadById(Long id) {
		SessionTrackerUpload stu =null;
		try {
		stu =	em.find(SessionTrackerUpload.class,id);
		}
		catch(Exception e) {
			
		}
		return stu;
	}
	@Transactional
	public ScrutionRemark savescrutionremark(ScrutionRemark scrutionremark) {

		ScrutionRemark master = null;
		try {
			master = em.merge(scrutionremark);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return master;
	}
	
	@Transactional
	public AppScrutionRemark saveAppscrutionremark(AppScrutionRemark scrutionremark) {

		AppScrutionRemark master = null;
		try {
			master = em.merge(scrutionremark);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return master;
	}
	
	@Transactional
	public CaseTypeChangeLog saveCaseTypeChangeLog(CaseTypeChangeLog caseTypeChangeLog) {

		CaseTypeChangeLog master = null;
		try {
			master = em.merge(caseTypeChangeLog);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return master;
	}
}  	 
