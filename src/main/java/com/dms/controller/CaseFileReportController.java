package com.dms.controller;


import java.util.Map;

import javax.servlet.ServletContext;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.dms.service.CaseFileReportService;
import com.dms.utility.GlobalFunction;


@Controller
@RequestMapping("/casereports")
public class CaseFileReportController {
	
	@Autowired
	private CaseFileReportService caseFileReportService;
	@Autowired
	ServletContext context;
	
	
	private GlobalFunction globalfunction;
	
	public CaseFileReportController() {
		globalfunction = new GlobalFunction();
	}
	
	@RequestMapping(value = "/download", method = RequestMethod.GET)
	public String Download() {
		return "/reports/download";
	}

	
	@RequestMapping(value = "/casefilereports", method = RequestMethod.GET)
	public String caseFileReports() {
		return "/reports/casefilereports";
	}
	@RequestMapping(value = "/officeReport", method = RequestMethod.GET)
	public String searchByParty() {
		return "/reports/officeReport";
	}
	
	                           /* Vijay Chaurasiya */
	
	@RequestMapping(value = "/getfilecavapp", method = RequestMethod.GET)
	public @ResponseBody String getFilecavApp(
	        @RequestParam(required = false) String fromDate,
	        @RequestParam(required = false) String toDate) {

	    Map<String, Object> m = caseFileReportService.getFilecavApp(fromDate, toDate);
	    System.out.println("reprttttttttttt" + m);

	    String jsonData = globalfunction.convert_to_json(m);
	    return jsonData;
	}

	

	
	@RequestMapping(value = "/getcasetypereport", method = RequestMethod.GET)
	public @ResponseBody String getcaseTypeReport(
	        @RequestParam(required = false) String fromDate,
	        @RequestParam(required = false) String toDate) {

	    Object caseTypeReport = caseFileReportService.getcaseTypeReport(fromDate, toDate);
	    System.out.println("reprttttttttttt" + caseTypeReport);

	    String jsonData = globalfunction.convert_to_json(caseTypeReport);
	    return jsonData;
	}

	                         /* Vijay Chaurasiya */
	@RequestMapping(value ="/getcasestagereport",method =RequestMethod.GET)
	public @ResponseBody String getcaseStageReport() {
		Object caseTypeReport=caseFileReportService.getcaseStageReport();
		System.out.println("reprttttttttttt"+caseTypeReport);
		String jsonData = null;
		jsonData = globalfunction.convert_to_json(caseTypeReport);
		return jsonData;
	}
	
	@RequestMapping(value ="/getcavstagereport",method =RequestMethod.GET)
	public @ResponseBody String getcavStageReport() {
		Object caseTypeReport=caseFileReportService.getcavStageReport();
		System.out.println("reprttttttttttt"+caseTypeReport);
		String jsonData = null;
		jsonData = globalfunction.convert_to_json(caseTypeReport);
		return jsonData;
	}
	
	@RequestMapping(value ="/getappstagereport",method =RequestMethod.GET)
	public @ResponseBody String getappStageReport() {
		Object caseTypeReport=caseFileReportService.getappStageReport();
		System.out.println("reprttttttttttt"+caseTypeReport);
		String jsonData = null;
		jsonData = globalfunction.convert_to_json(caseTypeReport);
		return jsonData;
	}
	
	                /* Vijay Chaurasiya */
	
	@RequestMapping(value = "/getcaseyearlyreport", method = RequestMethod.GET)
	public @ResponseBody String getcaseYearlyReport(
	        @RequestParam(required = false) String fromDate,
	        @RequestParam(required = false) String toDate) {

	    Map<String, Object> caseYearlyReport = caseFileReportService.getcaseYearlyReport(fromDate, toDate);

	    System.out.println("Yearly Report Data => " + caseYearlyReport);

	    return globalfunction.convert_to_json(caseYearlyReport);
	}

}

