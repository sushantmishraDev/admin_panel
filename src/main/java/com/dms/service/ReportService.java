package com.dms.service;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.dms.model.Application;
import com.dms.model.CaseFileReallocate;
import com.dms.model.Caveat;
import com.dms.model.PetitionerDetails;
import com.dms.model.RegisteredCaseDetails;
import com.dms.model.User;

@Service
public class ReportService 
{
	@PersistenceContext
	private EntityManager em;
	
	@Transactional
	public Long getRcdCountBytSageIdDate(Long stageId, String fromDate,String toDate) 
	 {
		Long count=0l;
		if(fromDate!=null && toDate!=null)
		{
			try {
				count=(Long) em.createQuery("SELECT count(rcd) FROM RegisteredCaseDetails rcd where rcd.rcd_stage_lid="+stageId+" and to_date(to_char(rcd.rcd_cr_date,'yyyy-mm-dd'),'yyyy-mm-dd') between to_date('"+fromDate+"','yyyy-mm-dd')"
			  				+ " and  to_date('"+toDate+"','yyyy-mm-dd')").getSingleResult();
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		else
		{
			try {
				count= (Long) em.createQuery("SELECT count(rcd) FROM RegisteredCaseDetails rcd where rcd.rcd_stage_lid=:stageId").setParameter("stageId",stageId).getSingleResult();
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		return count;
	}
	
	@Transactional
	public List<Object> getReportByDateLogin1(String fromDate, String toDate){
		
		List<Object> result=null;
		if(fromDate!=null && toDate!=null) {
			try {
				result=em.createNativeQuery("SELECT * FROM login_count  where lc_login_date >'"+fromDate+" ' and lc_login_date <'"+toDate+"' ").getResultList();
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		return result;
	}
	
	
	@Transactional
	public List<Object> getReportByDateLog(String fromDate){
		
		List<Object> result=null;
		if(fromDate!=null ) {
			try {
		//		result=em.createNativeQuery("SELECT * FROM login_log  where ll_login_time >= '"+fromDate+"' ").getResultList();
				
				result=em.createNativeQuery("select a.ll_id, b.um_fullname,a.ll_login_time, a.ll_ip_address\r\n" + 
						"from login_log a \r\n" + 
						"inner join user_master  b on a.ll_user_mid = b.um_id\r\n" + 
						"where a.ll_login_time between '"+fromDate+" 00:00:00' and '"+fromDate+" 23:59:59' ").getResultList();
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		return result;
	}
	
	
	@Transactional
	public List<Object> getRcdCountBytDate(String fromDate,String toDate) 
	 {
		List<Object> count=new ArrayList<Object>();
		if(fromDate!=null && toDate!=null)
		{
			try {
				/*count=(Long) em.createQuery("SELECT count(rcd) FROM RegisteredCaseDetails rcd where to_date(to_char(rcd.rcd_cr_date,'yyyy-mm-dd'),'yyyy-mm-dd') between to_date('"+fromDate+"','yyyy-mm-dd')"
			  				+ " and  to_date('"+toDate+"','yyyy-mm-dd')").getSingleResult();*/
				count=em.createNativeQuery("select date(rc.rcs_cr_date) as diary," + 
						" count((select  distinct rcs_rcd_mid from registered_case_stages rcs where rcs.rcs_stage_lid=1000036 and rcs.rcs_rcd_mid=rc.rcs_rcd_mid " + 
						" and rc.rcs_rcd_mid  not in(select rcs_rcd_mid from registered_case_stages  where rcs_stage_lid =1000036 and rcs.rcs_rcd_mid=rc.rcs_rcd_mid"
						+ " and rcs_cr_date < rc.rcs_cr_date))) as diary_gen," + 
						" count((select  distinct rcs_rcd_mid from registered_case_stages rcs where rcs.rcs_stage_lid=1000065 and rcs.rcs_rcd_mid=rc.rcs_rcd_mid)) as move_for_reporting," + 
						" count((select  distinct rcs_rcd_mid from registered_case_stages rcs where rcs.rcs_stage_lid=1000066 and rcs.rcs_rcd_mid=rc.rcs_rcd_mid" + 
						" and rc.rcs_rcd_mid  not in(select rcs_rcd_mid from registered_case_stages  where rcs_stage_lid =1000073 and rcs_cr_date > rc.rcs_cr_date))) as under_reporting," + 
						" count((select  distinct rcs_rcd_mid from registered_case_stages rcs where rcs.rcs_stage_lid=1000042 and rcs.rcs_rcd_mid=rc.rcs_rcd_mid)) as reporting_done," + 
						" count((select  distinct rcs_rcd_mid from registered_case_stages rcs where rcs.rcs_stage_lid=1000041 and rcs.rcs_rcd_mid=rc.rcs_rcd_mid" + 
						" and rc.rcs_rcd_mid  not in(select rcs_rcd_mid from registered_case_stages  where rcs_stage_lid =1000036 and rcs_cr_date > rc.rcs_cr_date))) as defect," + 
						" count((select  distinct rcs_rcd_mid from registered_case_stages rcs where rcs.rcs_stage_lid in(1000073,1000069) and rcs.rcs_rcd_mid=rc.rcs_rcd_mid)) as return," + 
						" count((select  distinct rcs_rcd_mid from registered_case_stages rcs where rcs.rcs_stage_lid=1000043 and rcs.rcs_rcd_mid=rc.rcs_rcd_mid)) as case_no," + 
						" count((select  distinct rcs_rcd_mid from registered_case_stages rcs where rcs.rcs_stage_lid=1000049 and rcs.rcs_rcd_mid=rc.rcs_rcd_mid))as move_to_dms" + 
						" from registered_case_stages rc where " + 
						" rc.rcs_rcd_mid not in(select rcs_rcd_mid from registered_case_stages  where rcs_stage_lid =1000036 and rcs_cr_date < rc.rcs_cr_date) " + 
						" and rcs_cr_date  >'"+fromDate+" 00:00:00' and rcs_cr_date <'"+toDate+" 23:59:59' and rcs_stage_lid=1000036 group by date(rc.rcs_cr_date) "
								+ "order by date(rc.rcs_cr_date)").getResultList();
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		return count;
	}
	
	@Transactional
	public List<Object> getRcdCountByMonth(Double month,Double year) 
	 {
		List<Object> count=new ArrayList<Object>();
			try {
				/*count=(Long) em.createQuery("SELECT count(rcd) FROM RegisteredCaseDetails rcd where to_date(to_char(rcd.rcd_cr_date,'yyyy-mm-dd'),'yyyy-mm-dd') between to_date('"+fromDate+"','yyyy-mm-dd')"
			  				+ " and  to_date('"+toDate+"','yyyy-mm-dd')").getSingleResult();*/
				count=em.createNativeQuery("select date_part('month',rcs_cr_date) as diary,date_part('year',rcs_cr_date) as year," + 
						"count((select  distinct rcs_rcd_mid from registered_case_stages rcs where rcs.rcs_stage_lid=1000036 and rcs.rcs_rcd_mid=rc.rcs_rcd_mid " + 
						"and rc.rcs_rcd_mid  not in(select rcs_rcd_mid from registered_case_stages  where rcs_stage_lid =1000036 and rcs.rcs_rcd_mid=rc.rcs_rcd_mid " + 
						"and rcs_cr_date < rc.rcs_cr_date))) as diary_gen, " + 
						"count((select  distinct rcs_rcd_mid from registered_case_stages rcs where rcs.rcs_stage_lid=1000065 and rcs.rcs_rcd_mid=rc.rcs_rcd_mid)) as move_for_reporting, " + 
						"count((select  distinct rcs_rcd_mid from registered_case_stages rcs where rcs.rcs_stage_lid=1000066 and rcs.rcs_rcd_mid=rc.rcs_rcd_mid " + 
						"and rc.rcs_rcd_mid  not in(select rcs_rcd_mid from registered_case_stages  where rcs_stage_lid =1000073 and rcs_cr_date > rc.rcs_cr_date))) as under_reporting, " + 
						"count((select  distinct rcs_rcd_mid from registered_case_stages rcs where rcs.rcs_stage_lid=1000042 and rcs.rcs_rcd_mid=rc.rcs_rcd_mid)) as reporting_done," + 
						"count((select  distinct rcs_rcd_mid from registered_case_stages rcs where rcs.rcs_stage_lid=1000041 and rcs.rcs_rcd_mid=rc.rcs_rcd_mid " + 
						"and rc.rcs_rcd_mid  not in(select rcs_rcd_mid from registered_case_stages  where rcs_stage_lid =1000036 and rcs_cr_date > rc.rcs_cr_date))) as defect, " + 
						"count((select  distinct rcs_rcd_mid from registered_case_stages rcs where rcs.rcs_stage_lid in(1000073,1000069) and rcs.rcs_rcd_mid=rc.rcs_rcd_mid)) as return, " + 
						"count((select  distinct rcs_rcd_mid from registered_case_stages rcs where rcs.rcs_stage_lid=1000043 and rcs.rcs_rcd_mid=rc.rcs_rcd_mid)) as case_no," + 
						"count((select  distinct rcs_rcd_mid from registered_case_stages rcs where rcs.rcs_stage_lid=1000049 and rcs.rcs_rcd_mid=rc.rcs_rcd_mid))as move_to_dms  " + 
						"from registered_case_stages rc where " + 
						"rc.rcs_rcd_mid not in(select rcs_rcd_mid from registered_case_stages  where rcs_stage_lid =1000036 and rcs_cr_date < rc.rcs_cr_date)  " + 
						"and date_part('month',rcs_cr_date) ="+month+" and date_part('year',rcs_cr_date) ="+year+" and rcs_stage_lid=1000036 group by diary,year ").getResultList();
			} catch (Exception e) {
				e.printStackTrace();
			}
		return count;
	}
	
	
	@Transactional
	public List<Object> getRecportCountBytDate(String fromDate,String toDate) 
	 {
		List<Object> count=new ArrayList<Object>();
		if(fromDate!=null && toDate!=null)
		{
			try {
				count=em.createNativeQuery("select " + 
						"(select count(distinct rcs_rcd_mid) from registered_case_stages  where rcs_stage_lid =1000036 and rcs_cr_date  >'"+fromDate+" 00:00:00' and rcs_cr_date <'"+toDate+" 23:59:59'"
								+ "and rcs_rcd_mid not in(select rc.rcs_rcd_mid from registered_case_stages rc where rc.rcs_stage_lid=1000036 and rc.rcs_cr_date  <'"+fromDate+" 00:00:00' )) as case," + 
						"(select count(distinct as_ap_mid) from application_stage    where as_stage_lid =1000036 and as_cr_date  >'"+fromDate+" 00:00:00' and as_cr_date <'"+toDate+" 23:59:59') as application," + 
						"(select count(distinct cs_cav_mid) from caveat_stage where cs_stage_lid =1000036 and cs_cr_date >'"+fromDate+" 00:00:00' and cs_cr_date <'"+toDate+" 23:59:59') as caveat," + 
						"(select count(ur_um_mid) from user_role  where ur_role_id =1000010 and ur_cr_date  >'"+fromDate+" 00:00:00' and ur_cr_date <'"+toDate+" 23:59:59') as adv," + 
						"(select count(ur_um_mid) from user_role  where ur_role_id =1000008 and ur_cr_date  >'"+fromDate+" 00:00:00' and ur_cr_date <'"+toDate+" 23:59:59') as inPerson,"+
						"(select count(distinct rcs_rcd_mid) from registered_case_stages  where rcs_stage_lid =1000042 and rcs_cr_date  >'"+fromDate+" 00:00:00' and rcs_cr_date <'"+toDate+" 23:59:59') as reporting," + 
						"(select count(distinct rcs_rcd_mid) from registered_case_stages  where rcs_stage_lid =1000043 and rcs_cr_date  >'"+fromDate+" 00:00:00' and rcs_cr_date <'"+toDate+" 23:59:59') as mds").getResultList();
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		return count;
	}
	
	@Transactional
	public List<Object> getRecportCountByPeriod(String fromDate,String toDate) 
	 {
		List<Object> count=new ArrayList<Object>();
		if(fromDate!=null && toDate!=null)
		{
			try {
				count=em.createNativeQuery("select date(r.rcs_cr_date)," + 
						"count(DISTINCT  case when r.rcs_stage_lid = 1000036  then rcs_rcd_mid else null end) as diaryGen," + 
						"count(DISTINCT  case when r.rcs_stage_lid = 1000065  then rcs_rcd_mid else null end) as assignRep," + 
						"count(DISTINCT  case when r.rcs_stage_lid = 1000066  then rcs_rcd_mid else null end) as reportByStaff," + 
						"count(DISTINCT  case when r.rcs_stage_lid = 1000041  then rcs_rcd_mid else null end) as defective," + 
						"count(DISTINCT  case when r.rcs_stage_lid = 1000042  then rcs_rcd_mid else null end) as reportDone," + 
						"count(DISTINCT  case when r.rcs_stage_lid = 1000043  then rcs_rcd_mid else null end) as caseGen " + 
						"from registered_case_stages r  where  r.rcs_cr_date  >'"+fromDate+" 00:00:00' and r.rcs_cr_date  <'"+toDate+" 23:59:59'  group by date(r.rcs_cr_date)").getResultList();
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		return count;
	}
	
	@Transactional
	public List<Object> getSectionAdmitWorkCountBytDate(String fromDate,String toDate) 
	 {
		List<Object> count=new ArrayList<Object>();
		if(fromDate!=null && toDate!=null)
		{
			try {
				

				count=em.createNativeQuery("select (select um_username from user_master  where um_id=cfr_cr_by)," + 
						"(select um_fullname from user_master  where um_id=cfr_cr_by),count(distinct cfr_rcd_mid)" + 
						"from case_file_reallocate  where cfr_cr_date  >'"+fromDate+" 00:00:00' and cfr_cr_date <'"+toDate+" 23:59:59' group by cfr_cr_by").getResultList();
			
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		return count;
	}
	
	@Transactional
	public List<Object> getSupervisortWorkCountBytDate(String fromDate,String toDate) 
	 {
		List<Object> count=new ArrayList<Object>();
		if(fromDate!=null && toDate!=null)
		{
			try {
				

				count=em.createNativeQuery("SELECT um_username,um_fullname," + 
						"count(DISTINCT  case when t.rcs_stage_lid = 1000042  then rcs_rcd_mid else null end) as reportDone," + 
						"sum(case when t.rcs_stage_lid = 1000065 then 1 else 0 end) as assign," + 
						"sum(case when t.rcs_stage_lid = 1000041 then 1 else 0 end) as defect " + 
						"FROM registered_case_stages t,user_master where um_id=t.rcs_cr_by and  t.rcs_cr_date  >'"+fromDate+" 00:00:00' and t.rcs_cr_date <'"+toDate+" 23:59:59' "
						+ "and t.rcs_stage_lid in(1000065,1000042,1000041)" + 
						"GROUP BY um_id").getResultList();
			
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		return count;
	}
	
	
	@Transactional
	public List<Object> getStampReportertWorkCountBytDate(String fromDate,String toDate) 
	 {
		List<Object> count=new ArrayList<Object>();
		if(fromDate!=null && toDate!=null)
		{
			try {
				

				count=em.createNativeQuery("SELECT um_username,um_fullname," + 
						"sum(case when t.rcs_stage_lid = 1000066 then 1 else 0 end) as reportDone," + 
						"sum(case when t.rcs_stage_lid = 1000073 then 1 else 0 end) as assign " + 
						"FROM registered_case_stages t,user_master where um_id=t.rcs_cr_by and  t.rcs_cr_date  >'"+fromDate+" 00:00:00' and t.rcs_cr_date <'"+toDate+" 23:59:59' "
						+ "and t.rcs_stage_lid in(1000066,1000073)" + 
						"GROUP BY um_id").getResultList();
			
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		return count;
	}
	
	
	
	/*@Transactional
	public List<PetitionerDetails> getRecportCountBytDate(String fromDate,String toDate) 
	 {
		List<PetitionerDetails> count=new ArrayList<PetitionerDetails>();
		String query=""; 
		if(fromDate!=null && toDate!=null)
		{
			char c; String pat;
			for(c = 'A'; c <= 'Z'; ++c) {
			       pat=c+"ee";
			       if(c=='A') {
			       query=query+" select p from PetitionerDetails p where p.pt_name like '%"+pat + "%' ";
			       }
			       else {
			    	   query=query+" OR p.pt_name like '%"+pat + "%' ";
			       }
			    }
			
			try {
				count=em.createNativeQuery("select p from petitioner_details p where p.pt_name SIMILAR TO '(V|N)ee'").getResultList();
				count=em.createNativeQuery("select p from petitioner_details p where p.pt_name REGEXP Dr.* ").getResultList();
				count=em.createNativeQuery("select p from petitioner_details p where p.pt_name ~* '(V|N)ee'").getResultList();
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		return count;
	}*/
	
	@Transactional
	public List<Object> getReportAppBytDate(String fromDate,String toDate) 
	 {
		List<Object> result=null;
		if(fromDate!=null && toDate!=null)
		{
			try {
				result= em.createNativeQuery("select (select ap_diary_no from application    where ap_id=rc.as_ap_mid) as diary, \r\n" + 
						"(select  min(as_cr_date) from application_stage acs where acs.as_stage_lid=1000036 and acs.as_ap_mid=rc.as_ap_mid) as diary_gen,\r\n" + 
						"(select  max(as_cr_date) from application_stage acs where acs.as_stage_lid=1000042 and acs.as_ap_mid=rc.as_ap_mid) as reporting_done,\r\n" + 
						"(select  max(as_cr_date) from application_stage acs where acs.as_stage_lid=1000041 and acs.as_ap_mid=rc.as_ap_mid\r\n" + 
						") as defect,\r\n" + 
						"(select  max(as_cr_date) from application_stage acs where acs.as_stage_lid=1000043 and acs.as_ap_mid=rc.as_ap_mid) as case_no,\r\n" + 
						"(select  max(as_cr_date) from application_stage acs where acs.as_stage_lid=1000049 and acs.as_ap_mid=rc.as_ap_mid)as move_to_dms \r\n" + 
						"from application_stage rc where rc.as_ap_mid not in(select as_ap_mid from application_stage  where as_stage_lid =1000036 and as_cr_date < rc.as_cr_date) and \r\n" + 
						"rc.as_ap_mid not in(select as_ap_mid from application_stage  where as_stage_lid =1000036 and as_cr_date < rc.as_cr_date) and  \r\n" + 
						"as_cr_date  >'"+fromDate+" 00:00:00' and as_cr_date <'"+toDate+ " 23:59:59' and as_stage_lid=1000036 order by as_cr_date \r\n" + 
						"").getResultList();
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		return result;
	}
	
	
	@Transactional
	public List<Object> getReporttBytDate(String fromDate,String toDate) 
	 {
		List<Object> result=null;
		if(fromDate!=null && toDate!=null)
		{
			try {
				result= em.createNativeQuery("select (select rcd_diary_no from registered_case_details  where rcd_id=rc.rcs_rcd_mid) as diary," + 
						"(select  min(date(rcs_cr_date)) from registered_case_stages rcs where rcs.rcs_stage_lid=1000036 and rcs.rcs_rcd_mid=rc.rcs_rcd_mid) as diary_gen," + 
						"(select min(date(rcs_cr_date)) from registered_case_stages rcs where rcs.rcs_stage_lid=1000065 and rcs.rcs_rcd_mid=rc.rcs_rcd_mid) as move_for_reporting," + 
						"(select  min(date(rcs_cr_date)) from registered_case_stages rcs where rcs.rcs_stage_lid=1000066 and rcs.rcs_rcd_mid=rc.rcs_rcd_mid) as under_reporting," + 
						"(select  min(date(rcs_cr_date)) from registered_case_stages rcs where rcs.rcs_stage_lid=1000042 and rcs.rcs_rcd_mid=rc.rcs_rcd_mid) as reporting_done," + 
						"(select  min(date(rcs_cr_date)) from registered_case_stages rcs where rcs.rcs_stage_lid=1000041 and rcs.rcs_rcd_mid=rc.rcs_rcd_mid"
						+ " and rc.rcs_rcd_mid  not in(select rcs_rcd_mid from registered_case_stages  where rcs_stage_lid =1000036 and rcs_cr_date > rc.rcs_cr_date)) as defect," + 
						"(select  min(date(rcs_cr_date)) from registered_case_stages rcs where rcs.rcs_stage_lid=1000073 and rcs.rcs_rcd_mid=rc.rcs_rcd_mid) as return," + 
						"(select  min(date(rcs_cr_date)) from registered_case_stages rcs where rcs.rcs_stage_lid=1000043 and rcs.rcs_rcd_mid=rc.rcs_rcd_mid) as case_no," + 
						"(select  min(date(rcs_cr_date)) from registered_case_stages rcs where rcs.rcs_stage_lid=1000049 and rcs.rcs_rcd_mid=rc.rcs_rcd_mid)as move_to_dms " + 
						"from registered_case_stages rc where rc.rcs_rcd_mid not in(select rcs_rcd_mid from registered_case_stages  where rcs_stage_lid =1000036 and rcs_cr_date < rc.rcs_cr_date) and "
						+ " rc.rcs_rcd_mid not in(select rcs_rcd_mid from registered_case_stages  where rcs_stage_lid =1000036 and rcs_cr_date < rc.rcs_cr_date) and  "
						+ "rcs_cr_date  >'"+fromDate+" 00:00:00' and rcs_cr_date <'"+toDate+ " 23:59:59' and rcs_stage_lid=1000036 order by rcs_cr_date").getResultList();
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		return result;
	}
	
	@Transactional
	public List<RegisteredCaseDetails> getcasNoReporttBytDate(String fromDate) 
	 {
		
		List<RegisteredCaseDetails> result=null;
		if(fromDate!=null)
		{
			try {
				result= em.createQuery("SELECT rcd FROM RegisteredCaseDetails rcd where rcd.rcd_id in("
						+ "select distinct cfs.rcs_rcd_mid from CaseFileStage cfs where "
						+ "cfs.rcs_cr_date  >'"+fromDate+" 00:00:00' and cfs.rcs_cr_date <'"+fromDate+ " 23:59:59' and cfs.rcs_stage_lid=1000043)").getResultList();
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		return result;
	}
	
	@Transactional
	public Long getTotalRcdCount() 
	 {
		Long count=0l;
		
		try {
			count= (Long) em.createQuery("SELECT count(rcd) FROM RegisteredCaseDetails rcd ").getSingleResult();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return count;
		
	 }
	
	@Transactional
	public List<RegisteredCaseDetails > getAssignCases(Long stage,Long assignTo) 
	 {
		List<RegisteredCaseDetails > count =new ArrayList<RegisteredCaseDetails>();	
		try {
			count= em.createQuery("SELECT rcd FROM RegisteredCaseDetails rcd where rcd.rcd_stage_lid ="+stage+" and rcd.rcd_assign_to ="+assignTo+" ").getResultList();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return count;
		
	 }
	
	@Transactional
	public long getApplicationCount(Long stageId, String fromDate,String toDate) {
		long count=0;
		if(fromDate!=null && toDate!=null)
		{
			try {
				count=(long) em.createQuery("SELECT count(ap) FROM Application ap where ap.ap_stage_lid="+stageId+" and to_date(to_char(ap.ap_cr_date,'yyyy-mm-dd'),'yyyy-mm-dd') between to_date('"+fromDate+"','yyyy-mm-dd')"
		  				+ " and  to_date('"+toDate+"','yyyy-mm-dd')").getSingleResult();
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		else
		{
				try {
					count= (long) em.createQuery("SELECT count(a) FROM Application a where a.ap_stage_lid=:stageId").setParameter("stageId",stageId).getSingleResult();
				} catch (Exception e) {
					e.printStackTrace();
				}
		}
		
		return count;
	}
	@Transactional
	public Long getApplicationCountBydate(String fromDate,String toDate) {
		Long count=0l;
		if(fromDate!=null && toDate!=null)
		{
			try {
				count=(Long) em.createQuery("SELECT count(ap) FROM Application ap where to_date(to_char(ap.ap_cr_date,'yyyy-mm-dd'),'yyyy-mm-dd') between to_date('"+fromDate+"','yyyy-mm-dd')"
		  				+ " and  to_date('"+toDate+"','yyyy-mm-dd')").getSingleResult();
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		return count;
	}
	
		
	@Transactional
	public long getTotalAppCount() 
	 {
		long count=0;
		try {
			count= (long) em.createQuery("SELECT count(ap) FROM Application ap").getSingleResult();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return count;
		
	 }
	
	
	@Transactional
	public Long getCaveatCountByStageDate(Long stageId, String fromDate,String toDate) {
		Long count=0l;
		if (fromDate!=null && toDate!=null) 
		{
			try {
				count=(Long) em.createQuery("SELECT count(cav) FROM Caveat cav where cav.cav_stage_lid="+stageId+" and to_date(to_char(cav.cav_cr_date,'yyyy-mm-dd'),'yyyy-mm-dd') between to_date('"+fromDate+"','yyyy-mm-dd')"
		  				+ " and  to_date('"+toDate+"','yyyy-mm-dd')").getSingleResult();
			} catch (Exception e) {
				e.printStackTrace();
			}
		} 
		else 
		{
			try 
			{
				count = (Long) em.createQuery("SELECT count(c) FROM Caveat c where c.cav_stage_lid=:stageId").setParameter("stageId", stageId).getSingleResult();
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		return count;
	}
	
	@Transactional
	public Long getCaveatCountByDate(String fromDate,String toDate) {
		Long count=0l;
		if (fromDate!=null && toDate!=null) 
		{
			try {
				count=(Long) em.createQuery("SELECT count(cav) FROM Caveat cav where to_date(to_char(cav.cav_cr_date,'yyyy-mm-dd'),'yyyy-mm-dd') between to_date('"+fromDate+"','yyyy-mm-dd')"
		  				+ " and  to_date('"+toDate+"','yyyy-mm-dd')").getSingleResult();
			} catch (Exception e) {
				e.printStackTrace();
			}
		} 
		return count;
	}
	
	@Transactional
	public Long getTotaCaveatCount() 
	 {
		Long count=0l;
		try {
			count= (Long) em.createQuery("SELECT count(cav) FROM Caveat cav").getSingleResult();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return count;
		
	 }
}
