package com.dms.controller;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpSession;

import org.apache.poi.hssf.record.PageBreakRecord.Break;
import org.apache.poi.ss.formula.functions.T;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

import com.dms.model.ActionResponse;
import com.dms.model.Application;
import com.dms.model.CaseFileReallocate;
import com.dms.model.CaseFileStage;
import com.dms.model.Caveat;
import com.dms.model.PetitionerDetails;
import com.dms.model.RegisteredCaseDetails;
import com.dms.model.ReportCount;
import com.dms.model.RespondentDetails;
import com.dms.model.Search;
import com.dms.model.StampReporterData;
import com.dms.model.User;
import com.dms.service.ApplicationService;
import com.dms.service.CaseFileService;
import com.dms.service.CaseFileStageService;
import com.dms.service.LookupService;
import com.dms.service.ReportService;
import com.dms.service.ScrutinyService;
import com.dms.utility.GlobalFunction;

@Controller
@RequestMapping("/reports")
public class ReportController {
	
	@Autowired
	private CaseFileService caseFileService;
	
	@Autowired
	private ReportService reportService;
	
	@Autowired
	private ScrutinyService scrutinyService;
	
	@Autowired
	private ApplicationService applicationService;
	
	@Autowired
	private CaseFileStageService caseFileStageService;
	
	
	private GlobalFunction globalfunction;
	
	public ReportController() {
		globalfunction = new GlobalFunction();
	}
	
	@RequestMapping(value = "/manage", method = RequestMethod.GET)
	public String caseAndAppreport(Model model) 
	{
		return "/reports/manage";
	}
	
	@RequestMapping(value = "/userReport", method = RequestMethod.GET)
	public String userReport(Model model) 
	{
		return "/reports/userReport";
	}
	
                      /*  Vijay */
	@RequestMapping(value = "/caseFileReport", method = RequestMethod.GET)
	public String caseFileReport(Model model) 
	{
		return "/reports/caseFileReports";
	}
	
	@RequestMapping(value = "/sectionReport", method = RequestMethod.GET)
	public String sectionReport(Model model) 
	{
		return "/casefile/sectionReport";
	}
	
	@RequestMapping(value = "/datewiseReport", method = RequestMethod.GET)
	public String datewiseReport(Model model) 
	{
		return "/reports/datewiseReport";
	}
	
	@RequestMapping(value = "/logincountReport", method = RequestMethod.GET)
	public String logincountReport(Model model)
	{
		return "reports/logincountReport";
	}
	
	
	@RequestMapping(value = "/datewiseAppReport", method = RequestMethod.GET)
	public String datewiseAppReport(Model model) 
	{
		return "/reports/datewiseAppReport";
	}
	
	@RequestMapping(value = "/caseGeneratedReport", method = RequestMethod.GET)
	public String caseGeneratedReport(Model model) 
	{
		return "/reports/caseGeneratedReport";
	}
	
	
	@RequestMapping(value = "/setAssignAppTo", method = RequestMethod.POST)
	public @ResponseBody String setAssignAppTo(@RequestBody Application r, HttpSession session) 
	{
		CaseFileStage cfs =null;
		String jsonData = null;
		User user = (User) session.getAttribute("USER");
		ActionResponse<List<Object>> response = new ActionResponse<List<Object>>();		
		r.setAp_remark(r.getAp_remark()+" "+user.getUm_fullname()+ " "+ new Date());
		applicationService.save(r);	
		
		response.setData(r);
	
		if (response!= null) 
		{
			response.setResponse("TRUE");
			jsonData = globalfunction.convert_to_json(response);
		}
		return jsonData;
	}
	
	
	@RequestMapping(value = "/setAssignTo", method = RequestMethod.POST)
	public @ResponseBody String setAssignTo(@RequestBody RegisteredCaseDetails r, HttpSession session) 
	{
		CaseFileStage cfs =null;
		String jsonData = null;
		User user = (User) session.getAttribute("USER");
		ActionResponse<List<Object>> response = new ActionResponse<List<Object>>();
		
		CaseFileReallocate cfr=new CaseFileReallocate();
		
		cfr.setCfr_cr_by(user.getUm_id());
		cfr.setCfr_rcd_mid(r.getRcd_id());
		cfr.setCfr_remark(r.getRcd_remark());
		cfr.setCfr_cr_date(new Date());
		cfr=caseFileService.saveCaseFileReallocate(cfr);
		
		r.setRcd_remark(null);
		
		if(r.getRcd_stage_lid()==1000065L) {
			r.setRcd_mod_by(user.getUm_id());
			r.setRcd_mod_date(new Date());
			caseFileService.saveCaseDetails(r);
		}		
		
		if(r.getRcd_stage_lid()==1000066L) {
			r.setRcd_mod_by(user.getUm_id());
			r.setRcd_mod_date(new Date());
			caseFileService.saveCaseDetails(r);
		}
		
		if(r.getRcd_stage_lid()==1000036L) {
			
			CaseFileStage registerCase= new CaseFileStage();
			registerCase.setRcs_rcd_mid(r.getRcd_id());
			registerCase.setRcs_stage_lid(1000065L);
			registerCase.setRcs_cr_by(r.getRcd_supervisor_stamp());
			registerCase.setRcs_cr_date(new Date());
			registerCase =caseFileStageService.save(registerCase);
			
			r.setRcd_mod_by(user.getUm_id());
			r.setRcd_mod_date(new Date());
			r.setRcd_stage_lid(1000065L);
			caseFileService.saveCaseDetails(r);
		}
		
		
		
		
		response.setData(r);
	
		if (response!= null) 
		{
			response.setResponse("TRUE");
			jsonData = globalfunction.convert_to_json(response);
		}
		return jsonData;
	}
	
	
	@RequestMapping(value = "/datewiseAppsReport", method = RequestMethod.POST)
	public @ResponseBody String getdatewiseApplicationReport(@RequestBody Search search, HttpSession session) 
	{
		String jsonData = null;
		String fromDate = null;
		String toDate = null;
		User user = (User) session.getAttribute("USER");
		ActionResponse<List<Object>> response = new ActionResponse<List<Object>>();
		
		System.out.println("StageId=" + search.getStageId());
		
		
		
		if (search.getStageDate() != null) 
		{
			SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
			fromDate = formatter.format(search.getStageDate());
		}
		if (search.getStageDate1() != null) 
		{
			SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
			toDate = formatter.format(search.getStageDate1());
		}
		
		
		
		List<Object> result=reportService.getReportAppBytDate(fromDate, toDate);
		response.setDataList(result);
	
		if (response!= null) 
		{
			response.setResponse("TRUE");
			jsonData = globalfunction.convert_to_json(response);
		}
		return jsonData;
	}
	
	
	
	@RequestMapping(value = "/datewiseReport", method = RequestMethod.POST)
	public @ResponseBody String getdatewiseReport(@RequestBody Search search, HttpSession session) 
	{
		String jsonData = null;
		String fromDate = null;
		String toDate = null;
		User user = (User) session.getAttribute("USER");
		ActionResponse<List<Object>> response = new ActionResponse<List<Object>>();
		
		System.out.println("StageId=" + search.getStageId());
		
		
		
		if (search.getStageDate() != null) 
		{
			SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
			fromDate = formatter.format(search.getStageDate());
		}
		if (search.getStageDate1() != null) 
		{
			SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
			toDate = formatter.format(search.getStageDate1());
		}
		
		
		
		List<Object> result=reportService.getReporttBytDate(fromDate, toDate);
		response.setDataList(result);
	
		if (response!= null) 
		{
			response.setResponse("TRUE");
			jsonData = globalfunction.convert_to_json(response);
		}
		return jsonData;
	}
	
/*===========================dev==LoginCount start==================================*/
	
	@RequestMapping(value = "/logincountReport", method = RequestMethod.POST)
	public @ResponseBody String getlogincountReport(@RequestBody Search search, HttpSession session) 
	{
		String jsonData = null;
		String fromDate = null;
		String toDate = null;
		User user = (User) session.getAttribute("USER");
		ActionResponse<List<Object>> response = new ActionResponse<List<Object>>();
		
	//	System.out.println("StageId=" + search.getStageId());
		
		
		
		if (search.getStageDate() != null) 
		{
			SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
			fromDate = formatter.format(search.getStageDate());
		}
		if (search.getStageDate1() != null) 
		{
			SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
			toDate = formatter.format(search.getStageDate1());
		}
		
		
		
		List<Object> result=reportService.getReportByDateLogin1(fromDate, toDate);
		response.setDataList(result);
	
		if (response!= null) 
		{
			response.setResponse("TRUE");
			jsonData = globalfunction.convert_to_json(response);
		}
		return jsonData;
	}
	
	
	@RequestMapping(value = "/searchReportCountLogin", method = RequestMethod.POST)
	public @ResponseBody String getReportCountLogin(@RequestBody Search search, HttpSession session) 
	{
		String jsonData = null;
		String fromDate = null;
		String toDate = null;
		User user = (User) session.getAttribute("USER");
		ActionResponse<Object> response = new ActionResponse<Object>();
	
		if (search.getStageDate() != null) 
		{
			SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
			
			fromDate = formatter.format(search.getStageDate());
		}
		/*if (search.getStageDate1() != null) 
		{
			SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
			toDate = formatter.format(search.getStageDate1());
		}*/
		
		List<Object> result=reportService.getReportByDateLog(fromDate);
		response.setDataList(result);
		
		if (response!= null) 
		{
			response.setResponse("TRUE");
			jsonData = globalfunction.convert_to_json(response);
		}
		return jsonData;
	}
	
		
	/*===========================dev==LoginCount End==================================*/	
	
	@RequestMapping(value = "/getSectionReport", method = RequestMethod.POST)
	public @ResponseBody String getSectionReport(@RequestBody Search search, HttpSession session) 
	{
		String jsonData = null;
		String fromDate = null;
		
		User user = (User) session.getAttribute("USER");
		ActionResponse<RegisteredCaseDetails> response = new ActionResponse<RegisteredCaseDetails>();
		
		
		
		
		
		if (search.getStageDate() != null) 
		{
			SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
			fromDate = formatter.format(search.getStageDate());
		}
		
		List<RegisteredCaseDetails> newDraftList= new ArrayList<RegisteredCaseDetails>();
		
		PetitionerDetails pDetails = null;

		RespondentDetails rDetails = null;
		
		List<RegisteredCaseDetails> result=reportService.getcasNoReporttBytDate(fromDate);
		
		for (RegisteredCaseDetails rcd : result) {
			pDetails = new PetitionerDetails();
			rDetails = new RespondentDetails();
			pDetails = caseFileService.getFirstPetitioner(rcd.getRcd_id());
			rDetails = caseFileService.getFirstRespondent(rcd.getRcd_id());
			StampReporterData spd =null;
			spd =scrutinyService.getStampReporterData(rcd.getRcd_id());
			if (pDetails.getPt_id() != null) {
				rcd.setPetitionerDetails(pDetails);
			}
			if (rDetails.getRt_id() != null) {
				rcd.setRespondentDetails(rDetails);
			}
			rcd.setStampReporterData(spd);
			newDraftList.add(rcd);
		}
		response.setModelList(newDraftList);
	
		if (response!= null) 
		{
			response.setResponse("TRUE");
			jsonData = globalfunction.convert_to_json(response);
		}
		return jsonData;
	}
	
	
	@RequestMapping(value = "/getCaseNoGeneationReport", method = RequestMethod.POST)
	public @ResponseBody String getCaseNoGeneationReport(@RequestBody Search search, HttpSession session) 
	{
		String jsonData = null;
		String fromDate = null;
		
		User user = (User) session.getAttribute("USER");
		ActionResponse<RegisteredCaseDetails> response = new ActionResponse<RegisteredCaseDetails>();
		
		
		
		
		
		if (search.getStageDate() != null) 
		{
			SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
			fromDate = formatter.format(search.getStageDate());
		}
		
		List<RegisteredCaseDetails> newDraftList= new ArrayList<RegisteredCaseDetails>();
		
		PetitionerDetails pDetails = null;

		RespondentDetails rDetails = null;
		
		List<RegisteredCaseDetails> result=reportService.getcasNoReporttBytDate(fromDate);
		
		for (RegisteredCaseDetails rcd : result) {
			pDetails = new PetitionerDetails();
			rDetails = new RespondentDetails();
			pDetails = caseFileService.getFirstPetitioner(rcd.getRcd_id());
			rDetails = caseFileService.getFirstRespondent(rcd.getRcd_id());
			StampReporterData spd =null;
			spd =scrutinyService.getStampReporterData(rcd.getRcd_id());
			if (pDetails.getPt_id() != null) {
				rcd.setPetitionerDetails(pDetails);
			}
			if (rDetails.getRt_id() != null) {
				rcd.setRespondentDetails(rDetails);
			}
			rcd.setStampReporterData(spd);
			newDraftList.add(rcd);
		}
		response.setModelList(newDraftList);
	
		if (response!= null) 
		{
			response.setResponse("TRUE");
			jsonData = globalfunction.convert_to_json(response);
		}
		return jsonData;
	}
	
	
	@RequestMapping(value = "/getApp", method = RequestMethod.POST)
	public @ResponseBody String getApp(@RequestBody Search search, HttpSession session) 
	{
		String  jsonData=null;
		
		ActionResponse<Application> response = new ActionResponse<Application>();
		
		System.out.println("StageId=" + search.getStageId());
		
		Long stageId = search.getStageId();
		int typeId = search.getTypeId();
		
		Application ap= new Application();
		Long applicationCount;
		Long caveatCount;
		//ReportCount rc = new ReportCount();
		
		
	    	   ap=applicationService.getByDiaryNo(search.getDiary_no());
	    	
	    	/*  if(rcd.getRcd_stage_lid()==1000036L) {
	    		  rcdCount.add(rcd);
	    	  }*/
	    	  
	    	
		  		
		  		
		  		response.setModelData(ap);;
		 
		if (response!= null) 
		{
			response.setResponse("TRUE");
			jsonData = globalfunction.convert_to_json(response);
		}
		return jsonData;
	
	}
	
	@RequestMapping(value = "/getRegCases", method = RequestMethod.POST)
	public @ResponseBody String getRegCases(@RequestBody Search search, HttpSession session) 
	{

		String jsonData = null;
		String fromDate = null;
		String toDate = null;
		User user = (User) session.getAttribute("USER");
		ActionResponse<RegisteredCaseDetails> response = new ActionResponse<RegisteredCaseDetails>();
		
		System.out.println("StageId=" + search.getStageId());
		
		Long stageId = search.getStageId();
		int typeId = search.getTypeId();
		
		
		List<RegisteredCaseDetails> rcdCount=new ArrayList<RegisteredCaseDetails>();
		Long applicationCount;
		Long caveatCount;
		//ReportCount rc = new ReportCount();
		
		switch(typeId)
		{  
	    case 1: // for Supervisor 
	      {
		  	if (stageId != null)
		  	  {
		  		rcdCount = reportService.getAssignCases(1000066L, stageId);
		  		
		  		//rc.setTotalCount(rcdCount);
		  		//rc.setType("Case Count");
		  		response.setModelList(rcdCount);;
		  		System.out.println("rcdCount----- "+rcdCount);
		  	  }		  
	      } 
	      break;
	    case 2: // for Stamp Reporter 
	      {
	    		if (stageId != null)
			  	  {
			  		rcdCount = reportService.getAssignCases(1000065L, stageId);
			  		
			  		
			  		response.setModelList(rcdCount);;
			  		System.out.println("rcdCount----- "+rcdCount);
			  	  }	
	      } 
	      break;  
	    case 3: // for Diary
	      {
	    	  RegisteredCaseDetails rcd=caseFileService.getByDiaryNo(search.getDiary_no());
	    	  
	    	  if(rcd.getRcd_stage_lid()==1000036L) {
	    		  rcdCount.add(rcd);
	    	  }
	    	  
	    	
		  		
		  		
		  		response.setModelList(rcdCount);;
		  		System.out.println("rcdCount----- "+rcdCount);
	   	  } 
	     break;
		}	
		if (response!= null) 
		{
			response.setResponse("TRUE");
			jsonData = globalfunction.convert_to_json(response);
		}
		return jsonData;
	
	}
	
	@RequestMapping(value = "/userReportCount", method = RequestMethod.POST)
	public @ResponseBody String getUserReportCount(@RequestBody Search search, HttpSession session) 
	{
		String jsonData = null;
		String fromDate = null;
		String toDate = null;
		User user = (User) session.getAttribute("USER");
		ActionResponse<Object> response = new ActionResponse<Object>();
		
		System.out.println("StageId=" + search.getStageId());
		
		Long stageId = search.getStageId();
		int typeId = search.getTypeId();
		
		if (search.getStageDate() != null) 
		{
			SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
			fromDate = formatter.format(search.getStageDate());
		}
		if (search.getStageDate1() != null) 
		{
			SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
			toDate = formatter.format(search.getStageDate1());
		}
		
		
		
		List<Object> rcdCount;
		Long applicationCount;
		Long caveatCount;
		//ReportCount rc = new ReportCount();
		
		switch(typeId)
		{  
	    case 1: // for section admin count 
	      {if ( fromDate!= null && toDate!=null)
	  	  {
	  		rcdCount = reportService.getSectionAdmitWorkCountBytDate(fromDate, toDate);
	  		
	  		//rc.setTotalCount(rcdCount);
	  		//rc.setType("Case Count");
	  		response.setModelList(rcdCount);;
	  		System.out.println("rcdCount----- "+rcdCount);
	  	  }} 
	      break;
	    case 2: // for supervisor count 
	    {if ( fromDate!= null && toDate!=null)
	  	  {
	  		rcdCount = reportService.getSupervisortWorkCountBytDate(fromDate, toDate);
	  		
	  		//rc.setTotalCount(rcdCount);
	  		//rc.setType("Case Count");
	  		response.setModelList(rcdCount);;
	  		System.out.println("rcdCount----- "+rcdCount);
	  	  }} 
	      break;  
	    case 3: // for stamp reporter count 
	    {if ( fromDate!= null && toDate!=null)
	  	  {
	  		rcdCount = reportService.getStampReportertWorkCountBytDate(fromDate, toDate);
	  		
	  		//rc.setTotalCount(rcdCount);
	  		//rc.setType("Case Count");
	  		response.setModelList(rcdCount);;
	  		System.out.println("rcdCount----- "+rcdCount);
	  	  }} 
	     break;
	     
	  
	   
		}
		
		if (response!= null) 
		{
			response.setResponse("TRUE");
			jsonData = globalfunction.convert_to_json(response);
		}
		return jsonData;
	}
	

	@RequestMapping(value = "/searchReportCount", method = RequestMethod.POST)
	public @ResponseBody String getReportCount(@RequestBody Search search, HttpSession session) 
	{
		String jsonData = null;
		String fromDate = null;
		String toDate = null;
		User user = (User) session.getAttribute("USER");
		ActionResponse<Object> response = new ActionResponse<Object>();
		
		System.out.println("StageId=" + search.getStageId());
		
		Long stageId = search.getStageId();
		int typeId = search.getTypeId();
		
		if (search.getStageDate() != null) 
		{
			SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
			fromDate = formatter.format(search.getStageDate());
		}
		if (search.getStageDate1() != null) 
		{
			SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
			toDate = formatter.format(search.getStageDate1());
		}
		
		
		
		List<Object> rcdCount;
		Long applicationCount;
		Long caveatCount;
		//ReportCount rc = new ReportCount();
		
		switch(typeId)
		{  
	    case 1: // for register case count 
	      {
		  	/*if (stageId!= null)
		  	  {
		  		rcdCount = reportService.getRcdCountBytSageIdDate(stageId, fromDate, toDate);
		  		
		  		rc.setTotalCount(rcdCount);
		  		rc.setType("Case Count");
		  		response.setData(rc);
		  		System.out.println("rcdCount----- "+rcdCount);
		  	  }*/
		  	if (stageId == null && fromDate!= null && toDate!=null)
		  	  {
		  		rcdCount = reportService.getRcdCountBytDate(fromDate, toDate);
		  		
		  		//rc.setTotalCount(rcdCount);
		  		//rc.setType("Case Count");
		  		response.setModelList(rcdCount);;
		  		System.out.println("rcdCount----- "+rcdCount);
		  	  }
		  /*	else
		  	{
		  		rcdCount= reportService.getTotalRcdCount();
		  		rc.setTotalCount(rcdCount);
		  		rc.setType("Case Count");
		  		response.setData(rc);
		  		System.out.println("rcdCount--total--- "+rc.getTotalCount());
		  	}*/
	      } 
	      break;
	    case 2: // for Aplication count 
	      {
	    	  /*if (stageId!= null)
		  	  {
	    		  applicationCount = reportService.getApplicationCount(stageId, fromDate, toDate);
	    		  rc.setTotalCount(applicationCount);
			  	  rc.setType("Aplication Count");
			  	  response.setData(rc);
	    		  System.out.println("applicationCount----- "+applicationCount);
		  	  }
	    	  else if (stageId == null && fromDate!= null && toDate!=null)
		  	  {
	    		  applicationCount = reportService.getApplicationCountBydate(fromDate, toDate);
	    		  rc.setTotalCount(applicationCount);
			  	  rc.setType("Aplication Count");
			  	  response.setData(rc);
	    		  System.out.println("applicationCount----- "+applicationCount);
		  	  }
		  	else
		  	{
		  		applicationCount= reportService.getTotalAppCount();
		  		rc.setTotalCount(applicationCount);
		  		rc.setType("Aplication Count");
		  		response.setData(rc);
	    		System.out.println("applicationCount--total--- "+applicationCount);
		  	}*/
	      } 
	      break;  
	    case 3: // for caveat count 
	      {
	    	 /* if (stageId!= null)
		  	  {
	    		  caveatCount = reportService.getCaveatCountByStageDate(stageId, fromDate, toDate);
	    		  rc.setTotalCount(caveatCount);
			  	  rc.setType("Caveat Count");
			      response.setData(rc);
	    		  System.out.println("caveatCount----- "+caveatCount);
		  	  }
		  	  
	    	  else if (stageId == null && fromDate!= null && toDate!=null)
		  	  {
	    		  caveatCount = reportService.getCaveatCountByDate(fromDate, toDate);
	    		  rc.setTotalCount(caveatCount);
			  	  rc.setType("Caveat Count");
			      response.setData(rc);
	    		  System.out.println("caveatCount----- "+caveatCount);
		  	  }
		  	else
		  	{
		  		caveatCount= reportService.getTotaCaveatCount();
		  		rc.setTotalCount(caveatCount);
		  		rc.setType("Caveat Count");
		  		response.setData(rc);
	    		System.out.println("caveatCount-- total--- "+caveatCount);
		  	}*/
	   	  } 
	     break;
	     
	    case 4: // for register case count 
	      {
		  	/*if (stageId!= null)
		  	  {
		  		rcdCount = reportService.getRcdCountBytSageIdDate(stageId, fromDate, toDate);
		  		
		  		rc.setTotalCount(rcdCount);
		  		rc.setType("Case Count");
		  		response.setData(rc);
		  		System.out.println("rcdCount----- "+rcdCount);
		  	  }*/
		  	if (search.getMonth() != null && search.getYear() != null)
		  	  {
		  		rcdCount = reportService.getRcdCountByMonth(search.getMonth(), search.getYear());
		  		
		  		//rc.setTotalCount(rcdCount);
		  		//rc.setType("Case Count");
		  		response.setModelList(rcdCount);;
		  		System.out.println("rcdCount----- "+rcdCount);
		  	  }
		  /*	else
		  	{
		  		rcdCount= reportService.getTotalRcdCount();
		  		rc.setTotalCount(rcdCount);
		  		rc.setType("Case Count");
		  		response.setData(rc);
		  		System.out.println("rcdCount--total--- "+rc.getTotalCount());
		  	}*/
	      } 
	      break;
	     
	    case 5:{
	    	if (stageId == null && fromDate!= null && toDate!=null)
		  	  {
		  		rcdCount = reportService.getRecportCountBytDate(fromDate, toDate);
		  		
		  		//rc.setTotalCount(rcdCount);
		  		//rc.setType("Case Count");
		  		response.setModelList(rcdCount);;
		  		System.out.println("rcdCount----- "+rcdCount);
		  	  }
	    }
	    break;
	    case 6:{
	    	if (stageId == null && fromDate!= null && toDate!=null)
		  	  {
		  		rcdCount = reportService.getRecportCountByPeriod(fromDate, toDate);
		  		
		  		//rc.setTotalCount(rcdCount);
		  		//rc.setType("Case Count");
		  		response.setModelList(rcdCount);;
		  		System.out.println("rcdCount----- "+rcdCount);
		  	  }
	    }
	    break;
		}
		
		if (response!= null) 
		{
			response.setResponse("TRUE");
			jsonData = globalfunction.convert_to_json(response);
		}
		return jsonData;
	}
}
