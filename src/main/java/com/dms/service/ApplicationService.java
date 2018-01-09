package com.dms.service;

import java.math.BigInteger;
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

import com.dms.model.Application;
import com.dms.model.ApplicationCheckListMapping;
import com.dms.model.ApplicationCourtFee;
import com.dms.model.ApplicationStage;
import com.dms.model.ApplicationTypes;
import com.dms.model.ApplicationUploaded;
import com.dms.model.BSApplicationCheckListMapping;
import com.dms.model.CaseCheckListMapping;
import com.dms.model.CaseFileStage;
import com.dms.model.CaveatStage;
import com.dms.model.RegistarVerify;
import com.dms.model.RegisteredCaseDetails;





@Service
public class ApplicationService 
{
	@PersistenceContext
	private EntityManager em;
	
	@Transactional
	public List<Application> getApplicationDetails(Long um_id) {
	List<Application> rcdDetails=null;
		rcdDetails= em.createQuery("SELECT ap FROM Application ap where ap.ap_cr_by ="+um_id+" order by ap.ap_id ").getResultList();
		return rcdDetails;
	}
	
	@Transactional
	public Application getRegisterApplication(Long id) {
		Application result=null;
	    Query query=null;
		query = em.createQuery(" SELECT ap from Application ap where ap.ap_id=:id").setParameter("id", id);
		result=(Application) query.getSingleResult();
		
		return result;
	}
	

	
	
	@Transactional
    public Application save(Application c) {
    
		Application application = null;
    	try 
    	{	
    		application= em.merge(c);	    	
	    }catch (Exception e) {		
	    	e.printStackTrace();
		}
    	return application;
    }
	
	@Transactional
	public Application addApplication(Application application) {
		Application ap=null;
		 try {
			
			int year = Calendar.getInstance().get(Calendar.YEAR);
			ap=em.merge(application);
			ap.setAp_draft_no(ap.getAp_id()+"_"+year);
			ap= em.merge(ap);
			
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return ap;
	}
	
	@Transactional
    public ApplicationStage saveApplicationStage(ApplicationStage cs) {
    
		ApplicationStage appstage = null;
    	try 
    	{	
    		appstage= em.merge(cs);	    	
	    }catch (Exception e) {		
	    	e.printStackTrace();
		}
    	return appstage;
    }
	
	@Transactional
    public ApplicationUploaded saveApplicationDocument(ApplicationUploaded cs) {
    
		ApplicationUploaded appdocument = null;
    	try 
    	{	
    		appdocument= em.merge(cs);	    	
	    }catch (Exception e) {		
	    	e.printStackTrace();
		}
    	return appdocument;
    }
	

	 
	 @Transactional
	 public ApplicationCourtFee addCourtFee(ApplicationCourtFee courtFee) {
	 	ApplicationCourtFee result=null;
	     
	 	  result=em.merge(courtFee);
	 	
	 	return result;
	 }
	 
	 @Transactional
		public List<ApplicationCourtFee> getApplicationCourtFee(Long id) {
			
			List<ApplicationCourtFee> result=null;
			Query query=null;
			query = em.createQuery(" SELECT cf from ApplicationCourtFee cf where cf.acf_rec_status=1 and cf.acf_ap_mid=:id").setParameter("id", id);
			result=query.getResultList();
			return result;
		}
	 
	 @Transactional
	 public List<ApplicationUploaded> getUploadedApplications(Long ap_id) 
	 {
			List<ApplicationUploaded> result=new ArrayList<ApplicationUploaded>();
			
			try{
				result = em.createQuery("SELECT cd FROM ApplicationUploaded cd  where cd.au_ap_mid="+ap_id+" and cd.au_rec_status=1 ").getResultList();
			}catch(Exception e)	{
				e.printStackTrace();
			}
			return result;
	}
	 
	 @Transactional
		public Application getByPk(Long id) {
		 Application result=null;
		 try {
			result = (Application) em.createQuery("select c from Application c where c.ap_id = :ap_id").setParameter("ap_id", id).getSingleResult();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
			return result;
		}
	 
	 
	 @Transactional
	 public ApplicationTypes getApplicationType(Long id) {
		 ApplicationTypes result=null;
		 try {
			result = (ApplicationTypes)em.createQuery("select a from ApplicationTypes a where a.at_id = :at_id").setParameter("at_id", id).getSingleResult();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
			return result;
	}
	 

	    
	    @Transactional
		public List<ApplicationCourtFee> getCourtFee(Long id) {
			
			List<ApplicationCourtFee> result=null;
			Query query=null;
			query = em.createQuery(" SELECT cf from ApplicationCourtFee cf where cf.acf_rec_status=1 and cf.acf_ap_mid=:id").setParameter("id", id);
			result=query.getResultList();
			return result;
		}
	    
	    @Transactional
		public Long  getDiarySequence() {
			
			Long  sequence = 0L;
			
			String query = "select nextval('diary_sequence')";
			
			try {
				sequence= ((BigInteger) em.createNativeQuery(query).getResultList().get(0)).longValue();
			} catch (NumberFormatException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
				
			return sequence;
		}

		public List<Application> getDraftDetails(Long um_id) {
			// TODO Auto-generated method stub
			List<Application> apDetails=null;
			apDetails= em.createQuery("SELECT ap FROM Application ap where ap.ap_assign_to ="+um_id+" order by ap.ap_id ").getResultList();
			return apDetails;
		}
		
		@Transactional
		public List<ApplicationTypes> getApplicationTypes() 
		{
			List<ApplicationTypes> result=null;
			Query query=null;
			query = em.createQuery(" SELECT app from ApplicationTypes app where app.at_rec_status=1 ");
			result=query.getResultList();
			return result;
		}
		
		@Transactional
		public ApplicationUploaded getApplicationUploaded(Long au_id) 
		{
			ApplicationUploaded result=new ApplicationUploaded();
			
			try{
				result = (ApplicationUploaded) em.createQuery("SELECT au FROM ApplicationUploaded au  where au.au_id="+au_id).getSingleResult();
			}catch(Exception e)	{
				e.printStackTrace();
			}
			return result;
		}
		
		@Transactional
		 public boolean deleteApplication(Long id) 
		 {
			 boolean flag=false;
			 	ApplicationUploaded oldDocument=null;
			 	oldDocument=em.find(ApplicationUploaded.class, id);
			    em.remove(oldDocument);
			    flag= true;
			    return flag;
		 }
		
		@Transactional
		public List<ApplicationCheckListMapping> getApplicationCheckList(Long ap_id) {
			// TODO Auto-generated method stub
			List<ApplicationCheckListMapping> result=null;
			Query query=null;
			query = em.createQuery("SELECT a from ApplicationCheckListMapping a where a.cm_rec_status=1 and a.cm_ap_mid=:id").setParameter("id", ap_id);
			result=query.getResultList();
			return result;
		}
		
		@Transactional
		public List<BSApplicationCheckListMapping> getBSApplicationCheckList(Long ap_id) {
			// TODO Auto-generated method stub
			List<BSApplicationCheckListMapping> result=null;
			Query query=null;
			query = em.createQuery("SELECT a from BSApplicationCheckListMapping a where a.cm_rec_status=1 and a.cm_ap_mid=:id").setParameter("id", ap_id);
			result=query.getResultList();
			return result;
		}
		
		
		
		
		
		@Transactional
		public List<Application> searchApplicationFiles(Long stageId, String stageDate) {
			// TODO Auto-generated method stub
			List<Application> applications=new ArrayList<Application>();
			if(stageDate!=null)
			{
				try {
					applications=em.createQuery("SELECT a FROM Application a, ApplicationStage aps where a.ap_id=aps.as_ap_mid and a.ap_stage_lid="+stageId+" and to_date(to_char(aps.as_cr_date,'yyyy-mm-dd'),'yyyy-mm-dd') = to_date('"+stageDate+"','yyyy-mm-dd') and aps.as_stage_lid="+stageId+" order by aps.as_id").getResultList();
				} catch (Exception e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}else
			{
				try {
					applications= em.createQuery("SELECT a FROM Application a where a.ap_stage_lid=:stageId order by a.ap_id ").setParameter("stageId",stageId).getResultList();
				} catch (Exception e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
			return applications;
		}
		
		@Transactional
		public List<Application> searchApplicationFilesForCSV(Long stageId) {
			// TODO Auto-generated method stub
			List<Application> applications=new ArrayList<Application>();
				try {
					applications= em.createQuery("SELECT a FROM Application a,ApplicationStage aps where a.ap_id=aps.as_ap_mid and a.ap_stage_lid=:stageId and aps.as_stage_lid=:stageId order by aps.as_cr_date ").setParameter("stageId",stageId).getResultList();
				} catch (Exception e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			return applications;
		}
		
		@Transactional
		public Application getByDiaryNo(String diaryNo) {

			Application result=null;
		    Query query=null;
			query = em.createQuery("SELECT a from Application a where a.ap_diary_no=:diaryNo").setParameter("diaryNo", diaryNo);
			result=(Application) query.getSingleResult();
			
			return result;
		}
		
		@Transactional
		public ApplicationStage getApplicationStage(Long ap_id, Long lk_id) {
			// TODO Auto-generated method stub
			ApplicationStage result=new ApplicationStage();
			try{
			Query query=null;
			query = em.createQuery("SELECT c from ApplicationStage c where c.as_ap_mid=:as_ap_mid and c.as_stage_lid=:as_stage_lid order by c.as_id").setParameter("as_ap_mid", ap_id).setParameter("as_stage_lid", lk_id);
			result=(ApplicationStage)query.setMaxResults(1).getSingleResult();
			}catch(Exception e){
				e.printStackTrace();
			}
			return result;
		}
		
		@Transactional
		public List<ApplicationCheckListMapping> getApplicationReportingHistory(Long ap_id) {
			// TODO Auto-generated method stub
			List<ApplicationCheckListMapping> result=null;
			Query query=null;
			query = em.createQuery("SELECT a from ApplicationCheckListMapping a where a.cm_ap_mid=:id").setParameter("id", ap_id);
			result=query.getResultList();
			return result;
		}

		@Transactional
		public List<BSApplicationCheckListMapping> getBSApplicationReportingHistory(Long ap_id) {
			// TODO Auto-generated method stub
			List<BSApplicationCheckListMapping> result=null;
			Query query=null;
			query = em.createQuery("SELECT a from BSApplicationCheckListMapping a where a.cm_ap_mid=:id").setParameter("id", ap_id);
			result=query.getResultList();
			return result;
		}

		
		
		
		
		public List<ApplicationStage> getStages(Long docId) {
			// TODO Auto-generated method stub
			List<ApplicationStage> result=null;
			Query query=null;
			query = em.createQuery("SELECT a from ApplicationStage a where a.as_ap_mid=:id").setParameter("id", docId);
			result=query.getResultList();
			return result;
		}
		
		
		public ApplicationStage getApplicationByStage(Long id,Long stageLid) {
			ApplicationStage result=null;
		    Query query=null;
			try {
				query = em.createQuery("SELECT a from ApplicationStage a where a.as_ap_mid=:id and a.as_stage_lid=:as_stage_lid").setParameter("id", id).setParameter("as_stage_lid", stageLid);
				result=(ApplicationStage) query.getSingleResult();
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
			return result;
		}
		@Transactional
		public void saveRegistar(RegistarVerify rv) {
           try{
			em.merge(rv);
           }catch(Exception e){
        	   e.printStackTrace();
        	   
           }
           
			
		}
}
