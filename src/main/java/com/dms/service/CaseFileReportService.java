package com.dms.service;

import java.util.HashMap;
import java.util.Map;

import javax.management.Query;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.transaction.Transactional;

import org.springframework.stereotype.Service;

@Service
public class CaseFileReportService {

	@PersistenceContext
	private EntityManager em;
	
	
	                              /* Vijay Chaurasiya */
	@Transactional
	public Map<String, Object> getFilecavApp(String fromDate, String toDate) {

	    Map<String, Object> m = new HashMap<String, Object>();

	    String dateFilter = "";
	    if (fromDate != null && toDate != null) {
	        dateFilter = " AND rcd_cr_date BETWEEN TO_DATE(:fromDate, 'YYYY-MM-DD') AND TO_DATE(:toDate, 'YYYY-MM-DD') ";
	    }

	    try {

	        String query1 = "select count(*) from registered_case_details where rcd_stage_lid in(1000043,1000049)" + dateFilter;

	        javax.persistence.Query nativeQuery1 = em.createNativeQuery(query1);

	        if (!dateFilter.isEmpty()) {
	            nativeQuery1.setParameter("fromDate", fromDate);
	            nativeQuery1.setParameter("toDate", toDate);
	        }

	        Object filecount = nativeQuery1.getSingleResult();
	        m.put("fileCount", filecount);

	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    try {

	        String query2 = "select count(*) from application where ap_stage_lid in(1000043,1000049)";
	        if (!dateFilter.isEmpty()) {
	            query2 = query2 + " AND ap_cr_date BETWEEN TO_DATE(:fromDate, 'YYYY-MM-DD') AND TO_DATE(:toDate, 'YYYY-MM-DD')";
	        }

	        javax.persistence.Query nativeQuery2 = em.createNativeQuery(query2);

	        if (!dateFilter.isEmpty()) {
	            nativeQuery2.setParameter("fromDate", fromDate);
	            nativeQuery2.setParameter("toDate", toDate);
	        }

	        Object applicationCount = nativeQuery2.getSingleResult();
	        m.put("applicationCount", applicationCount);

	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    try {
	        String query3 = "select count(*) from caveat where cav_stage_lid in(1000043)";
	        if (!dateFilter.isEmpty()) {
	            query3 = query3 + " AND cav_cr_date BETWEEN TO_DATE(:fromDate, 'YYYY-MM-DD') AND TO_DATE(:toDate, 'YYYY-MM-DD')";
	        }

	        javax.persistence.Query nativeQuery3 = em.createNativeQuery(query3);

	        if (!dateFilter.isEmpty()) {
	            nativeQuery3.setParameter("fromDate", fromDate);
	            nativeQuery3.setParameter("toDate", toDate);
	        }

	        Object caveatCount = nativeQuery3.getSingleResult();
	        m.put("caveatCount", caveatCount);

	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    return m;
	}

	
	                           /* Vijay Chaurasiya */
	public Object getcaseTypeReport(String fromDate, String toDate) {

	    Object caseTypeReport = null;

	    try {
	        String baseQuery = 
	            "SELECT COUNT(*) AS casesCount, " +
	            " (SELECT ct_label FROM case_types WHERE ct_id = rcd_ct_id ORDER BY ct_label) AS caseType " +
	            " FROM registered_case_details ";

	        String whereClause = "";

	        if (fromDate != null && toDate != null) {
	            whereClause = " WHERE rcd_cr_date BETWEEN TO_DATE(:fromDate, 'YYYY-MM-DD') AND TO_DATE(:toDate, 'YYYY-MM-DD') ";
	        }

	        String groupClause = " GROUP BY rcd_ct_id HAVING COUNT(*) > 0";

	        javax.persistence.Query query = em.createNativeQuery(baseQuery + whereClause + groupClause);

	        if (fromDate != null && toDate != null) {
	            query.setParameter("fromDate", fromDate);
	            query.setParameter("toDate", toDate);
	        }

	        caseTypeReport = query.getResultList();

	    } catch (Exception e) {
	        e.printStackTrace();
	        return null;
	    }

	    return caseTypeReport;
	}

	
	
	
	public Object getcaseStageReport() {

		Object caseTypeReport = new Object();
		try {

			caseTypeReport = (Object) em.createNativeQuery(
					"select (select lk_longname from lookup where lk_id =rcd_stage_lid),count(*) from registered_case_details group by rcd_stage_lid")
					.getResultList();

		} catch (Exception e) {

			return null;

		}
		return caseTypeReport;
	}

	public Object getcavStageReport() {

		Object caseTypeReport = new Object();
		try {

			caseTypeReport = (Object) em.createNativeQuery(
					"select (select lk_longname from lookup where lk_id =cav_stage_lid),count(*) from caveat group by cav_stage_lid")
					.getResultList();

		} catch (Exception e) {

			return null;

		}
		return caseTypeReport;
	}

	public Object getappStageReport() {

		Object caseTypeReport = new Object();
		try {

			caseTypeReport = (Object) em.createNativeQuery(
					"select (select lk_longname from lookup where lk_id =ap_stage_lid),count(*) from application group by ap_stage_lid")
					.getResultList();

		} catch (Exception e) {

			return null;

		}
		return caseTypeReport;
	}

	                                       /* Vijay Chaurasiya */
	
	@Transactional
	public Map<String, Object> getcaseYearlyReport(String fromDate, String toDate) {

	    Map<String, Object> totalData = new HashMap<>();
	    String dateFilterCases = "";
	    String dateFilterApp = "";
	    String dateFilterCaveat = "";

	    if (fromDate != null && toDate != null && !fromDate.isEmpty() && !toDate.isEmpty()) {
	        dateFilterCases = " WHERE rcd_cr_date BETWEEN TO_DATE(:fromDate,'YYYY-MM-DD') AND TO_DATE(:toDate,'YYYY-MM-DD') ";
	        dateFilterApp = " WHERE ap_cr_date BETWEEN TO_DATE(:fromDate,'YYYY-MM-DD') AND TO_DATE(:toDate,'YYYY-MM-DD') ";
	        dateFilterCaveat = " WHERE cav_cr_date BETWEEN TO_DATE(:fromDate,'YYYY-MM-DD') AND TO_DATE(:toDate,'YYYY-MM-DD') ";
	    }

	    try {
	        String caseQuery =
	                "SELECT extract(year from rcd_cr_date) AS yyyy, count(*) AS yearly_count "
	                + "FROM registered_case_details "
	                + dateFilterCases +
	                "GROUP BY 1 ORDER BY 1";

	        javax.persistence.Query q1 = em.createNativeQuery(caseQuery);

	        if (!dateFilterCases.isEmpty()) {
	            q1.setParameter("fromDate", fromDate);
	            q1.setParameter("toDate", toDate);
	        }

	        totalData.put("cases", q1.getResultList());
	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    try {
	        String appQuery =
	                "SELECT extract(year from ap_cr_date) AS yyyy, count(*) AS yearly_count "
	                + "FROM application "
	                + dateFilterApp +
	                "GROUP BY 1 ORDER BY 1";

	        javax.persistence.Query q2 = em.createNativeQuery(appQuery);

	        if (!dateFilterApp.isEmpty()) {
	            q2.setParameter("fromDate", fromDate);
	            q2.setParameter("toDate", toDate);
	        }

	        totalData.put("applications", q2.getResultList());
	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    try {
	        String cavQuery =
	                "SELECT extract(year from cav_cr_date) AS yyyy, count(*) AS yearly_count "
	                + "FROM caveat "
	                + dateFilterCaveat +
	                "GROUP BY 1 ORDER BY 1";

	        javax.persistence.Query q3 = em.createNativeQuery(cavQuery);

	        if (!dateFilterCaveat.isEmpty()) {
	            q3.setParameter("fromDate", fromDate);
	            q3.setParameter("toDate", toDate);
	        }

	        totalData.put("caveats", q3.getResultList());
	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    return totalData;
	}
	                                   
	

}
