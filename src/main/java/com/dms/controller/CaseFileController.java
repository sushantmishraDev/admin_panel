
package com.dms.controller;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringReader;
import java.nio.file.FileVisitResult;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.SimpleFileVisitor;
import java.nio.file.attribute.BasicFileAttributes;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.util.JSONWrappedObject;


import javax.servlet.ServletContext;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;

import org.apache.commons.codec.binary.Base64;
import org.apache.commons.io.FileUtils;
//import org.codehaus.jackson.map.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.util.FileCopyUtils;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.multipart.MultipartHttpServletRequest;
import org.w3c.dom.CharacterData;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;

import com.dms.model.ActDetails;
import com.dms.model.ActMaster;
import com.dms.model.ActionResponse;
import com.dms.model.ActsectionMaster;
import com.dms.model.Application;
import com.dms.model.ApplicationCourtFee;
import com.dms.model.CSVUpload;
import com.dms.model.CSVUploadStage;
import com.dms.model.CSVUtils;
import com.dms.model.CaseCheckListMapping;
import com.dms.model.CaseFileDetail;
import com.dms.model.CaseFileStage;
import com.dms.model.CaseType;
import com.dms.model.CaseTypeChangeLog;
import com.dms.model.Caveat;
import com.dms.model.CaveatCourtFee;
import com.dms.model.CaveatOld;
import com.dms.model.Ccmscase;
import com.dms.model.CivilT;
import com.dms.model.CourtFee;
import com.dms.model.CrimeDetails;
import com.dms.model.DefectRemovalByOrder;
import com.dms.model.District;
import com.dms.model.ImpugnedOrder;
import com.dms.model.IndexField;
import com.dms.model.Lookup;
import com.dms.model.LowerCourtCaseType;
import com.dms.model.Notice;
import com.dms.model.PetitionUploaded;
import com.dms.model.PetitionerDetails;
import com.dms.model.RegistarVerify;
import com.dms.model.RegisteredCaseDetails;
import com.dms.model.RegistrationFileStage;
import com.dms.model.RespondentDetails;
import com.dms.model.Search;
import com.dms.model.StNoDetails;
import com.dms.model.StampReporterData;
import com.dms.model.State;
import com.dms.model.SubmitBsCheckListMapping;
import com.dms.model.TrialCourt;
import com.dms.model.User;
import com.dms.service.ApplicationService;
import com.dms.service.CSVUploadService;
import com.dms.service.CaseFileService;
import com.dms.service.CaseFileStageService;
import com.dms.service.LookupService;
import com.dms.service.ScrutinyService;
import com.dms.service.UserService;
import com.dms.utility.GlobalFunction;
import com.lowagie.text.DocumentException;

import ecfws.EcfSWS;
import ecfws.EcfSWS_Service;

@Controller
@RequestMapping("/casefile")
public class CaseFileController {

	@Autowired
	ServletContext context;
	
	@Autowired
	private ScrutinyService scrutinyService;

	@Autowired
	private LookupService lookupService;

	@Autowired
	private CSVUploadService CSVUploadService;

	@Autowired
	private CaseFileService caseFileService;
	
	@Autowired
	private UserService userService;

	@Autowired
	private CaseFileStageService caseFileStageService;
	
	@Autowired
	private ApplicationService applicationService;

	private GlobalFunction globalfunction;
	private Integer uploadCount = 0;

	public CaseFileController() {
		// registrationPartyValidation = new RegistrationpartyValidation();
		globalfunction = new GlobalFunction();
	}

	@RequestMapping(value = "/manage", method = RequestMethod.GET)
	public String Manage() {

		return "/casefile/manage";
	}
	
	@RequestMapping(value = "/CaseReallocate", method = RequestMethod.GET)
	public String CaseReallocate() {

		return "/casefile/CaseReallocate";
	}
	
	@RequestMapping(value = "/enquiryCase", method = RequestMethod.GET)
	public String enquiryCase() {

		return "/casefile/enquiryCase";
	}
	
	@RequestMapping(value = "/reportedByStaff", method = RequestMethod.GET)
	public String reportedFile() {

		return "/casefile/reportedByStaff";
	}
	
	
	
	@RequestMapping(value = "/getReportedList", method = RequestMethod.POST)
	public @ResponseBody String getReportedList( HttpSession session) {
		String jsonData = null;
		
		Long stageId = 1000066L;
		
		//Integer caseno = Integer.parseInt(case_no);
		

		User user = (User) session.getAttribute("USER");

		List<RegisteredCaseDetails> newDraftList = new ArrayList<RegisteredCaseDetails>();
		// Lookup lkreporting=lookupService.getLookup("ECOURT_STAGE", "REPORTING_DONE");
		List<RegisteredCaseDetails> draftDetails = new ArrayList<RegisteredCaseDetails>();
		
		

				draftDetails = caseFileService.reportedCaseFiles(stageId, user.getUm_id());
		

		ActionResponse<RegisteredCaseDetails> response = new ActionResponse<RegisteredCaseDetails>();

		PetitionerDetails pDetails = null;

		RespondentDetails rDetails = null;

		for (RegisteredCaseDetails rcd : draftDetails) {
			pDetails = new PetitionerDetails();
			rDetails = new RespondentDetails();
			pDetails = caseFileService.getFirstPetitioner(rcd.getRcd_id());
			rDetails = caseFileService.getFirstRespondent(rcd.getRcd_id());
			if (pDetails.getPt_id() != null) {
				rcd.setPetitionerDetails(pDetails);
			}
			if (rDetails.getRt_id() != null) {
				rcd.setRespondentDetails(rDetails);
			}
			newDraftList.add(rcd);
		}

		if (newDraftList != null && newDraftList.size() != 0) {
			response.setResponse("TRUE");
			response.setModelList(newDraftList);
		} else {
			response.setResponse("FALSE");
		}

		jsonData = globalfunction.convert_to_json(response);

		return jsonData;
	}
	
	
	

	// previous code before application is not added
	@RequestMapping(value = "/getCaseFileList1", method = RequestMethod.POST)
	public @ResponseBody String getCaseList1(@RequestBody Search search, HttpSession session) {
		String jsonData = null;
		System.out.println("StageId=" + search.getStageId());
		Long stageId = search.getStageId();
		String diary_no = "";
		diary_no = search.getDiary_no();
		String stageDate = null;
		String stageDate1 = null;

		Long case_type_id = search.getCase_type_id();
		String case_no = search.getCase_no();
		Integer case_year = search.getCase_year();
		//Integer caseno = Integer.parseInt(case_no);
		
		if (search.getStageDate() != null) {
			SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
			stageDate = formatter.format(search.getStageDate());
		}

		if (search.getStageDate1() != null) {
			SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
			stageDate1 = formatter.format(search.getStageDate1());
		}

		User user = (User) session.getAttribute("USER");

		List<RegisteredCaseDetails> newDraftList = new ArrayList<RegisteredCaseDetails>();
		// Lookup lkreporting=lookupService.getLookup("ECOURT_STAGE", "REPORTING_DONE");
		List<RegisteredCaseDetails> draftDetails = new ArrayList<RegisteredCaseDetails>();
		
		

		if (stageId == null && stageDate == null && stageDate1 == null && diary_no == null)
		{
			draftDetails = caseFileService.getByCaseTypeNoYear(case_type_id, case_no, case_year);
			
		}

		else {
			if (diary_no != null ||! diary_no.isEmpty()) {
				RegisteredCaseDetails r = caseFileService.getByDiaryNo(diary_no);
				draftDetails.add(r);
			}

			else {
				draftDetails = caseFileService.searchCaseFiles(stageId, stageDate, stageDate1);
			}
		}

		ActionResponse<RegisteredCaseDetails> response = new ActionResponse<RegisteredCaseDetails>();

		PetitionerDetails pDetails = null;

		RespondentDetails rDetails = null;

		for (RegisteredCaseDetails rcd : draftDetails) {
			pDetails = new PetitionerDetails();
			rDetails = new RespondentDetails();
			pDetails = caseFileService.getFirstPetitioner(rcd.getRcd_id());
			rDetails = caseFileService.getFirstRespondent(rcd.getRcd_id());
			if (pDetails.getPt_id() != null) {
				rcd.setPetitionerDetails(pDetails);
			}
			if (rDetails.getRt_id() != null) {
				rcd.setRespondentDetails(rDetails);
			}
			newDraftList.add(rcd);
		}

		if (newDraftList != null && newDraftList.size() != 0) {
			response.setResponse("TRUE");
			response.setModelList(newDraftList);
		} else {
			response.setResponse("FALSE");
		}

		jsonData = globalfunction.convert_to_json(response);

		return jsonData;
	}
	
	@RequestMapping(value = "/getAdvanceNotice", method = RequestMethod.GET)
	@ResponseBody
	public String getAdvanceNotice(HttpServletRequest request) {

		String id = request.getParameter("docId");
		List<Notice> response = null;

		Long doc = new Long(id);
		ActionResponse<Notice> pd = new ActionResponse<Notice>();
		String jsonData = null;

		response = caseFileService.getNotice(doc);

		if (response != null) {
			pd.setResponse("TRUE");
			pd.setModelList(response);
			jsonData = globalfunction.convert_to_json(pd);

		}
		return jsonData;

	}
	
	@RequestMapping(value = "/getCaseFileList", method = RequestMethod.POST)
	public @ResponseBody String getCaseList(@RequestBody Search search, HttpSession session) {
		String jsonData = null;
		System.out.println("StageId=" + search.getStageId());
		Long stageId = search.getStageId();
		String diary_no = "";
		diary_no = search.getDiary_no();
		String stageDate = null;
		String stageDate1 = null;

		Long case_type_id = search.getCase_type_id();
		String case_no = search.getCase_no();
		Integer case_year = search.getCase_year();
		//Integer caseno = Integer.parseInt(case_no);
		
		if (search.getStageDate() != null) {
			SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
			stageDate = formatter.format(search.getStageDate());
		}

		if (search.getStageDate1() != null) {
			SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
			stageDate1 = formatter.format(search.getStageDate1());
		}

		User user = (User) session.getAttribute("USER");

		List<RegisteredCaseDetails> newDraftList = new ArrayList<RegisteredCaseDetails>();
		// Lookup lkreporting=lookupService.getLookup("ECOURT_STAGE", "REPORTING_DONE");
		List<RegisteredCaseDetails> draftDetails = new ArrayList<RegisteredCaseDetails>();
		
		

		if (stageId == null && stageDate == null && stageDate1 == null && diary_no == null && search.getUsername() ==null)
		{
			draftDetails = caseFileService.getByCaseTypeNoYear(case_type_id, case_no, case_year);
			
		}

		else {
			if (diary_no != null) {
				RegisteredCaseDetails r = caseFileService.getByDiaryNo(diary_no);
				draftDetails.add(r);
			}
			else if(search.getUsername() !=null) {
				draftDetails= caseFileService.getByUsername(search.getUsername(),stageDate, stageDate1);
				
			}

			else {
				draftDetails = caseFileService.searchCaseFiles(stageId, stageDate, stageDate1);
			}
		}

		ActionResponse<RegisteredCaseDetails> response = new ActionResponse<RegisteredCaseDetails>();

		PetitionerDetails pDetails = null;

		RespondentDetails rDetails = null;

		for (RegisteredCaseDetails rcd : draftDetails) {
			
			if(rcd.getRcd_stage_lid().equals(1000042l)) {
			StampReporterData spd =null;
			spd =scrutinyService.getStampReporterData(rcd.getRcd_id());
			CaseFileStage cfs=scrutinyService.getReportingTime(rcd.getRcd_id());
			rcd.setCaseFileStage(cfs);
			if(spd != null) {
				/*if(spd.getSrd_app_type1() !=null || spd.getSrd_app_type2() !=null || spd.getSrd_app_type3() !=null || spd.getSrd_app_type4() !=null || spd.getSrd_app_type5() !=null) {
				rcd.setStampReporterData(spd);
				}*/
				rcd.setStampReporterData(spd);
			}
			}
			pDetails = new PetitionerDetails();
			rDetails = new RespondentDetails();
			pDetails = caseFileService.getFirstPetitioner(rcd.getRcd_id());
			rDetails = caseFileService.getFirstRespondent(rcd.getRcd_id());
			if (pDetails.getPt_id() != null) {
				rcd.setPetitionerDetails(pDetails);
			}
			if (rDetails.getRt_id() != null) {
				rcd.setRespondentDetails(rDetails);
			}
			newDraftList.add(rcd);
		}

		if (newDraftList != null && newDraftList.size() != 0) {
			response.setResponse("TRUE");
			response.setModelList(newDraftList);
		} else {
			response.setResponse("FALSE");
		}

		jsonData = globalfunction.convert_to_json(response);

		return jsonData;
	}

	@RequestMapping(value = "/downloadCSV", method = RequestMethod.GET)
	public void downloadCaseFile(HttpServletRequest request, HttpServletResponse response, HttpSession session) {
		String date = request.getParameter("date");
		String case_no_generated = request.getParameter("case_no_generated");
		Lookup lkreporting = lookupService.getLookup("ECOURT_STAGE", "REPORTING_DONE");
		List<RegisteredCaseDetails> caseLists = caseFileService.searchCaseFilesForCSV(lkreporting.getLk_id());

		Lookup lookUp = lookupService.getLookUpObject("CSV_DOWNLOAD_PATH");
		String zip_download_path = lookUp.getLk_longname();
		Date date1 = new Date();
		SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
		String folder = "cases_" + formatter.format(date1);
		String dest_folder = zip_download_path + File.separator + folder;

		File destFolder = new File(dest_folder);

		if (!destFolder.exists()) {
			destFolder.mkdir();
		}

		generateCasefiles(dest_folder, caseLists, lkreporting);
		generatePetitioners(dest_folder, caseLists);
		generateRespondents(dest_folder, caseLists);
		generateActDetails(dest_folder, caseLists);
		generateImpungedDetails(dest_folder, caseLists);
		generateCourtFees(dest_folder, caseLists);
		try {
			zipFolder(destFolder.getAbsolutePath(), destFolder.getAbsolutePath() + ".zip");
		} catch (Exception e) {
			e.printStackTrace();
		}

		// to download file
		try {
			response.setContentType("application/zip");
			PrintWriter out = response.getWriter();
			String filename = destFolder.getName() + ".zip";
			String filepath = destFolder.getAbsolutePath() + ".zip";
			response.setContentType("APPLICATION/OCTET-STREAM");
			response.setHeader("Content-Disposition", "attachment; filename=\"" + filename + "\"");

			FileInputStream fileInputStream = new FileInputStream(filepath);

			int i;
			while ((i = fileInputStream.read()) != -1) {
				out.write(i);
			}
			fileInputStream.close();
			out.close();
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	private void generateCourtFees(String dest_folder, List<RegisteredCaseDetails> caseLists) {
		// TODO Auto-generated method stub
		String csvFile = dest_folder + File.separator + "courtfees.csv";
		try {
			FileWriter writer = new FileWriter(csvFile);

			// for header
			CSVUtils.writeLine(writer, Arrays.asList("DraftNo", "DiaryNo", "ReceiptNo", "Amount", "Date"));

			for (RegisteredCaseDetails r : caseLists) {

				List<CourtFee> fees = caseFileService.getCourtFee(r.getRcd_id());
				for (CourtFee cf : fees) {

					SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");
					String courtFeeDate = formatter.format(cf.getCf_date());
					List<String> list = new ArrayList<>();
					list.add(r.getRcd_draft_no());
					list.add(r.getRcd_diary_no());
					list.add(cf.getCf_receipt_no());
					list.add(cf.getCf_amount().toString());
					list.add(courtFeeDate);
					CSVUtils.writeLine(writer, list);
				}
				// try custom separator and quote.
				// CSVUtils.writeLine(writer, list, '|', '\"');
			}

			writer.flush();
			writer.close();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

	private void generateImpungedDetails(String dest_folder, List<RegisteredCaseDetails> caseLists) {
		// TODO Auto-generated method stub
		String csvFile = dest_folder + File.separator + "lowercourts.csv";
		try {
			FileWriter writer = new FileWriter(csvFile);

			// for header
			CSVUtils.writeLine(writer, Arrays.asList("DraftNo", "DiaryNo", "CourtType", "CaseType", "CaseNo",
					"CaseYear", "State", "District", "LowerCourtType", "JudgeName", "DecisionDate"));

			for (RegisteredCaseDetails r : caseLists) {

				List<ImpugnedOrder> lowercourts = caseFileService.getImpugnedOrder(r.getRcd_id());
				for (ImpugnedOrder io : lowercourts) {

					SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");
					String decisonDate = formatter.format(io.getIo_decision_date());
					List<String> list = new ArrayList<>();
					list.add(r.getRcd_draft_no());
					list.add(r.getRcd_diary_no());
					if (io.getIo_court_type() == 1)
						list.add("LC");
					else
						list.add("HC");
					if (io.getIo_court_type() == 1) {
						LowerCourtCaseType lct = caseFileService.getLCCaseTypeById(io.getIo_lc_case_type());
						list.add(lct.getCt_name());
					} else {
						CaseType ct = caseFileService.getCaseTypeById(io.getIo_hc_case_type());
						list.add(ct.getCt_label());
					}
					list.add(io.getIo_case_no());
					list.add(String.valueOf(io.getIo_case_year()));
					if (io.getIo_s_id() != null) {
						State state = caseFileService.getStateById(io.getIo_s_id());
						list.add(state.getS_name());
					} else {
						list.add("");
					}
					list.add(String.valueOf(io.getIo_district()));
					list.add(io.getCourtType().getLct_name());
					list.add(io.getIo_judge_name());
					list.add(decisonDate);
					CSVUtils.writeLine(writer, list);
				}
				// try custom separator and quote.
				// CSVUtils.writeLine(writer, list, '|', '\"');
			}

			writer.flush();
			writer.close();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

	private void generateActDetails(String dest_folder, List<RegisteredCaseDetails> caseLists) {
		// TODO Auto-generated method stub
		/*
		 * String csvFile = dest_folder+File.separator+"acts.csv"; try { FileWriter
		 * writer = new FileWriter(csvFile);
		 * 
		 * 
		 * //for header CSVUtils.writeLine(writer, Arrays.asList("DiaryNo", "Act Title",
		 * "Act Rule","Section","Rule No"));
		 * 
		 * for (RegisteredCaseDetails r : caseLists) {
		 * 
		 * List<ActDetails> acts=caseFileService.getActDetails(r.getRcd_id()); for
		 * (ActDetails a : acts) {
		 * 
		 * SimpleDateFormat formatter = new SimpleDateFormat("dd-MM-yyyy"); String
		 * courtFeeDate = formatter.format(cf.getCf_date()); List<String> list = new
		 * ArrayList<>(); list.add(r.getRcd_diary_no());
		 * list.add(cf.getCf_receipt_no()); list.add(cf.getCf_amount().toString());
		 * list.add(courtFeeDate); CSVUtils.writeLine(writer, list); } //try custom
		 * separator and quote. //CSVUtils.writeLine(writer, list, '|', '\"'); }
		 * 
		 * writer.flush(); writer.close(); } catch (IOException e) { // TODO
		 * Auto-generated catch block e.printStackTrace(); }
		 */

	}

	private void generateRespondents(String dest_folder, List<RegisteredCaseDetails> caseLists) {
		// TODO Auto-generated method stub
		String csvFile = dest_folder + File.separator + "respondents.csv";

		try {
			FileWriter writer = new FileWriter(csvFile);

			// for header
			CSVUtils.writeLine(writer, Arrays.asList("DraftNo", "DiaryNo", "Name", "Email", "Address", "Mobile",
					"Pincode", "City", "Other Contacts"));

			for (RegisteredCaseDetails r : caseLists) {
				List<RespondentDetails> respondents = caseFileService.getRespondent(r.getRcd_id());
				int i = 0;
				for (RespondentDetails rd : respondents) {
					if (i > 0) {
						List<String> list = new ArrayList<>();
						list.add(r.getRcd_draft_no());
						list.add(r.getRcd_diary_no());
						list.add(rd.getRt_name());
						if (rd.getRt_email() != null)
							list.add(rd.getRt_email().toString());
						else
							list.add("");
						if (rd.getRt_address() != null)
							list.add(rd.getRt_address().toString());
						else
							list.add("");
						if (rd.getRt_mobile() != null)
							list.add(rd.getRt_mobile().toString());
						else
							list.add("");

						if (rd.getRt_pincode() != null)
							list.add(rd.getRt_pincode().toString());
						else
							list.add("");
						if (rd.getRt_city() != null)
							list.add(rd.getRt_city().toString());
						else
							list.add("");
						if (rd.getRt_other_contact() != null)
							list.add(rd.getRt_other_contact().toString());
						else
							list.add("");
						CSVUtils.writeLine(writer, list);

					}
					i++;
				}
				// try custom separator and quote.
				// CSVUtils.writeLine(writer, list, '|', '\"');
			}

			writer.flush();
			writer.close();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	private void generatePetitioners(String dest_folder, List<RegisteredCaseDetails> caseLists) {
		// TODO Auto-generated method stub
		String csvFile = dest_folder + File.separator + "petitioners.csv";

		try {
			FileWriter writer = new FileWriter(csvFile);

			// for header
			CSVUtils.writeLine(writer, Arrays.asList("DraftNo", "DiaryNo", "Name", "Email", "Address", "Mobile",
					"Pincode", "City", "Other Contacts"));

			for (RegisteredCaseDetails r : caseLists) {
				int i = 0;
				List<PetitionerDetails> petitioners = caseFileService.getPetitioner(r.getRcd_id());
				for (PetitionerDetails p : petitioners) {
					if (i > 0) {
						List<String> list = new ArrayList<>();
						list.add(r.getRcd_draft_no());
						list.add(r.getRcd_diary_no());
						list.add(p.getPt_name());
						if (p.getPt_email() != null)
							list.add(p.getPt_email().toString());
						else
							list.add("");
						if (p.getPt_address() != null)
							list.add(p.getPt_address().toString());
						else
							list.add("");
						if (p.getPt_mobile() != null)
							list.add(p.getPt_mobile().toString());
						else
							list.add("");

						if (p.getPt_pincode() != null)
							list.add(p.getPt_pincode().toString());
						else
							list.add("");
						if (p.getPt_city() != null)
							list.add(p.getPt_city().toString());
						else
							list.add("");
						if (p.getPt_other_contact() != null)
							list.add(p.getPt_other_contact().toString());
						else
							list.add("");
						CSVUtils.writeLine(writer, list);
					}
					i++;
				}
				// try custom separator and quote.
				// CSVUtils.writeLine(writer, list, '|', '\"');
			}

			writer.flush();
			writer.close();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

	private void generateCasefiles(String dest_folder, List<RegisteredCaseDetails> caseLists, Lookup lkreporting) {
		// TODO Auto-generated method stub
		String csvFile = dest_folder + File.separator + "casefiles.csv";
		Lookup lkdraftSubmit = lookupService.getLookup("ECOURT_STAGE", "REPORTING_DONE");
		try {
			FileWriter writer = new FileWriter(csvFile);

			// for header
			CSVUtils.writeLine(writer,
					Arrays.asList("DraftNo", "DiaryNo", "CaseType", "District", "Fullname", "Username", "DOF",
							"Senior citizen", "SC/ST", "Woman/Child", "Divyang", "Legal Ald Case", "In Custody",
							"Application", "Application1", "Application2", "Application3", "Application4",
							"Application5", "Cognizable", "Category", "Defective", "PetitionerName", "RespondentName"));

			for (RegisteredCaseDetails r : caseLists) {
				StampReporterData srd = caseFileService.getStampReporterData(r.getRcd_id());
				PetitionerDetails pd = caseFileService.getFirstPetitioner(r.getRcd_id());
				RespondentDetails rd = caseFileService.getFirstRespondent(r.getRcd_id());

				List<CaseFileStage> stage = caseFileStageService.getByStage(r.getRcd_id(), lkdraftSubmit.getLk_id());
				SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");
				String createdDate = formatter.format(stage.get(0).getRcs_cr_date());
				List<String> list = new ArrayList<>();
				list.add(r.getRcd_draft_no());
				list.add(r.getRcd_diary_no());
				list.add(r.getCaseType().getCt_label().toString());
				list.add(r.getRcd_dt_id().toString());
				list.add(r.getUserMaster().getUm_fullname());
				if (r.getUserMaster().getUserroles().get(0).getLk().getLk_longname().equals("Advocate"))
					list.add(r.getUserMaster().getUsername());
				else
					list.add("");
				list.add(createdDate.toString());
				list.add(String.valueOf(r.isRcd_sen_ctz()));
				list.add(String.valueOf(r.isRcd_sc_st()));
				list.add(String.valueOf(r.isRcd_wm_ch()));
				list.add(String.valueOf(r.isRcd_dvg()));
				list.add(String.valueOf(r.isRcd_lg_ad()));
				list.add(String.valueOf(r.isRcd_cust()));
				list.add(srd.getSrd_application());
				list.add(String.valueOf(srd.getSrd_app_type1()));
				list.add(String.valueOf(srd.getSrd_app_type2()));
				list.add(String.valueOf(srd.getSrd_app_type3()));
				list.add(String.valueOf(srd.getSrd_app_type4()));
				list.add(String.valueOf(srd.getSrd_app_type5()));
				list.add(srd.getSrd_cognizable());
				list.add(srd.getSrd_category());
				list.add(String.valueOf(srd.getSrd_defective()));
				list.add(pd.getPt_name());
				list.add(rd.getRt_name());
				CSVUtils.writeLine(writer, list);

				// try custom separator and quote.
				// CSVUtils.writeLine(writer, list, '|', '\"');
			}

			writer.flush();
			writer.close();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

	public void zipFolder(String srcFolderPath, String zipPath) throws Exception {
		File zipFile = new File(zipPath);
		final Path sourceFolderPath = Paths.get(srcFolderPath);
		final ZipOutputStream zos = new ZipOutputStream(new FileOutputStream(zipFile));
		Files.walkFileTree(sourceFolderPath, new SimpleFileVisitor<Path>() {
			public FileVisitResult visitFile(Path file, BasicFileAttributes attrs) throws IOException {
				zos.putNextEntry(new ZipEntry(sourceFolderPath.relativize(file).toString()));
				Files.copy(file, zos);
				zos.closeEntry();
				return FileVisitResult.CONTINUE;
			}
		});
		zos.close();
	}

	@RequestMapping(value = "/upload", method = RequestMethod.POST)
	public @ResponseBody String create(MultipartHttpServletRequest request, HttpSession session)
			throws DocumentException {
		ActionResponse<RegisteredCaseDetails> response = new ActionResponse();
		User u = (User) session.getAttribute("USER");
		String jsonData = "";
		this.uploadCount = 0;
		Lookup lookup = lookupService.getLookUpObject("CSV_UPLOAD_PATH");
		MultipartFile mpf = null;
		Iterator<String> itr = request.getFileNames();
		String csvPath = "";
		Date date = new Date();
		SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");
		String currentDate = formatter.format(date);
		while (itr.hasNext()) {
			mpf = request.getFile(itr.next());
			CSVUpload csvupload = new CSVUpload();
			csvupload.setCu_cr_by(u.getUm_id());
			csvupload.setCu_cr_date(date);
			csvupload.setCu_name(mpf.getName());
			csvupload.setCu_type("F");
			csvupload = CSVUploadService.save(csvupload);

			String filename = "case" + "_" + csvupload.getCu_id() + ".csv";
			csvupload.setCu_name(filename);
			csvupload = CSVUploadService.save(csvupload);

			csvPath = lookup.getLk_longname() + File.separator + filename;
			try {
				FileCopyUtils.copy(mpf.getBytes(), new FileOutputStream(csvPath));
				updateCaseNo(csvPath, csvupload, u);
			} catch (IOException e) {
				e.printStackTrace();
			}

		}

		String message = uploadCount + " no of files has been updated";

		response.setResponse("TRUE");
		response.setData(message);
		jsonData = globalfunction.convert_to_json(response);
		return jsonData;
	}

	
	
	
	private void updateCaseNo(String csvPath, CSVUpload csvupload, User u) {
		String csvFile = csvPath;
		BufferedReader br = null;
		String line = "";
		String cvsSplitBy = ",";
		Lookup lkcaseGenerated = lookupService.getLookup("ECOURT_STAGE", "CASE_NO_GENERATED");
		try {

			br = new BufferedReader(new FileReader(csvFile));
			while ((line = br.readLine()) != null) {

				// use comma as separator
				String[] casefiles = line.split(cvsSplitBy);
				// DraftNo,DiaryNo,CaseType,CaseNo,CaseYear
				System.out.println("DiaryNo = " + casefiles[1] + " , caseno=" + casefiles[3] + "]");
				CaseType caseType = caseFileService.getCaseTypeByLabel(casefiles[2]);

				CaseFileDetail existCaseFileDetail = caseFileService.getCaseFile(caseType.getCt_id(), casefiles[3],Integer.parseInt(casefiles[4]));
				if (existCaseFileDetail == null) {
					RegisteredCaseDetails r = caseFileService.getByDiaryNo(casefiles[1]);
					PetitionerDetails pd = caseFileService.getFirstPetitioner(r.getRcd_id());
					RespondentDetails rd = caseFileService.getFirstRespondent(r.getRcd_id());

					r.setRcd_ct_id(caseType.getCt_id());
					r.setRcd_case_no(Integer.parseInt(casefiles[3]));
					r.setRcd_case_year(Integer.parseInt(casefiles[4]));
					r.setRcd_stage_lid(lkcaseGenerated.getLk_id());
					caseFileService.saveCaseDetails(r);

					CaseFileDetail cfd = new CaseFileDetail();
					cfd.setFd_case_no(casefiles[3]);
					cfd.setFd_case_year(Integer.parseInt(casefiles[4]));
					cfd.setFd_case_type(caseType.getCt_id());
					cfd.setFd_first_petitioner(pd.getPt_name());
					cfd.setFd_first_respondent(rd.getRt_name());
					cfd.setFd_cr_date(new Date());
					cfd.setFd_rec_status(1);
					caseFileService.saveCaseFileDetails(cfd);

					CaseFileStage cfs = new CaseFileStage();
					cfs.setRcs_cr_by(u.getUm_id());
					cfs.setRcs_cr_date(new Date());
					cfs.setRcs_rcd_mid(r.getRcd_id());
					cfs.setRcs_stage_lid(lkcaseGenerated.getLk_id());
					caseFileStageService.save(cfs);

					CSVUploadStage csvstage = new CSVUploadStage();
					csvstage.setCus_cu_mid(csvupload.getCu_id());
					csvstage.setCus_file_id(r.getRcd_id());
					CSVUploadService.save(csvstage);
					uploadCount++;
				}
			}

		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		} finally {
			if (br != null) {
				try {
					br.close();
				} catch (IOException e) {
					e.printStackTrace();
				}
			}
		}
	}
	
	//previous code when application is not added
	
	@RequestMapping(value = "/addCaseNoYear1", method = RequestMethod.POST)
	public @ResponseBody String getAddCaseNoYear1(@RequestBody RegisteredCaseDetails registerCaseDetails, HttpSession session) {
		String jsonData = null;
		ActionResponse<RegisteredCaseDetails> response = new ActionResponse<RegisteredCaseDetails>();
		RegisteredCaseDetails rcdResult = null;
		CaseFileDetail cfdResult = null;
		
		RegisteredCaseDetails rcd = caseFileService.getByDiaryNo(registerCaseDetails.getRcd_diary_no());
		rcd.setRcd_case_no(registerCaseDetails.getRcd_case_no());
		rcd.setRcd_case_year(registerCaseDetails.getRcd_case_year());
		Lookup lkcaseGenerated = lookupService.getLookup("ECOURT_STAGE", "CASE_NO_GENERATED");
		rcd.setRcd_stage_lid(lkcaseGenerated.getLk_id());
		
		RegisteredCaseDetails rcdcasedetail =caseFileService.getCaseDetailsByTypeNoYear(registerCaseDetails.getRcd_ct_id(),
											registerCaseDetails.getRcd_case_no(), registerCaseDetails.getRcd_case_year());
		
		RegisteredCaseDetails rcd1=caseFileService.getByDiaryNo(registerCaseDetails.getRcd_diary_no());
		
		CaseFileDetail caseFileDetail= caseFileService.getCaseFile(registerCaseDetails.getRcd_ct_id(), 
										registerCaseDetails.getRcd_case_no().toString(), registerCaseDetails.getRcd_case_year());
		CaseFileDetail caseFileDetail1= caseFileService.getCaseFile(rcd1.getRcd_ct_id(), 
				rcd1.getRcd_case_no().toString(), rcd1.getRcd_case_year());
		
		if(rcdcasedetail ==null && caseFileDetail==null && rcd1.getRcd_stage_lid() !=1000049L)
		{
			rcdResult = caseFileService.saveCaseDetails(rcd);
			
			User u = (User) session.getAttribute("USER");
			CaseFileStage cfsRCDstage = new CaseFileStage();
			cfsRCDstage.setRcs_cr_by(u.getUm_id());
			cfsRCDstage.setRcs_cr_date(new Date());
			cfsRCDstage.setRcs_rcd_mid(rcd.getRcd_id());
			cfsRCDstage.setRcs_stage_lid(lkcaseGenerated.getLk_id());
			caseFileStageService.save(cfsRCDstage);
			
			if(caseFileDetail1!=null) {
				caseFileDetail1.setFd_case_type(registerCaseDetails.getRcd_ct_id());
				caseFileDetail1.setFd_case_no(registerCaseDetails.getRcd_case_no().toString());
				caseFileDetail1.setFd_case_year(registerCaseDetails.getRcd_case_year());
				caseFileDetail1.setFd_first_petitioner(registerCaseDetails.getPetitionerDetails().getPt_name());
				caseFileDetail1.setFd_first_respondent(registerCaseDetails.getRespondentDetails().getRt_name());
				caseFileDetail1.setFd_cr_date(new Date());
				caseFileDetail1.setFd_rec_status(1);
				
				cfdResult = caseFileService.saveCaseFileDetails(caseFileDetail1);
			}
			else {
			CaseFileDetail cfd = new CaseFileDetail();
			cfd.setFd_case_type(registerCaseDetails.getRcd_ct_id());
			cfd.setFd_case_no(registerCaseDetails.getRcd_case_no().toString());
			cfd.setFd_case_year(registerCaseDetails.getRcd_case_year());
			cfd.setFd_first_petitioner(registerCaseDetails.getPetitionerDetails().getPt_name());
			cfd.setFd_first_respondent(registerCaseDetails.getRespondentDetails().getRt_name());
			cfd.setFd_cr_date(new Date());
			cfd.setFd_rec_status(1);
			
			cfdResult = caseFileService.saveCaseFileDetails(cfd);
			}
		
		}
		
		List<RegisteredCaseDetails> rcdDetails = new ArrayList<RegisteredCaseDetails>();
		ActionResponse<RegisteredCaseDetails> rcdResponse = new ActionResponse<RegisteredCaseDetails>();
		rcdResponse.setData(rcd);
		rcdDetails.add(rcd);
		if(rcdResult!=null && cfdResult!=null)
		{
			response.setResponse("TRUE");
			response.setModelList(rcdDetails);
			response.setData(rcdResponse);
		}
		else
		{
			response.setResponse("FALSE");
		}
		jsonData = globalfunction.convert_to_json(response);
		return jsonData;
		
	}
	
	@RequestMapping(value = "/addCaseNoYear", method = RequestMethod.POST)
	public @ResponseBody String getAddCaseNoYear(@RequestBody RegisteredCaseDetails registerCaseDetails, HttpSession session) {
		String jsonData = null;
		ActionResponse<RegisteredCaseDetails> response = new ActionResponse<RegisteredCaseDetails>();
		RegisteredCaseDetails rcdResult = null;
		CaseFileDetail cfdResult = null;
		CaseTypeChangeLog caseTypeChangeLog=new CaseTypeChangeLog();
		User u = (User) session.getAttribute("USER");
		
		RegisteredCaseDetails rcd = caseFileService.getByDiaryNo(registerCaseDetails.getRcd_diary_no());
		
		if(registerCaseDetails.getRcd_ct_id() != null) {
			if(!rcd.getRcd_ct_id().equals(registerCaseDetails.getRcd_ct_id())) {
				caseTypeChangeLog.setCcl_old_type(rcd.getRcd_ct_id());
				caseTypeChangeLog.setCcl_new_type(registerCaseDetails.getRcd_ct_id());
				caseTypeChangeLog.setCcl_change_by(u.getUm_id());
				caseTypeChangeLog.setCcl_rcd_mid(rcd.getRcd_id());
				scrutinyService.saveCaseTypeChangeLog(caseTypeChangeLog);
				rcd.setRcd_ct_id(registerCaseDetails.getRcd_ct_id());	
			}
			
		}
		
		rcd.setRcd_case_no(registerCaseDetails.getRcd_case_no());
		rcd.setRcd_case_year(registerCaseDetails.getRcd_case_year());
		Lookup lkcaseGenerated = lookupService.getLookup("ECOURT_STAGE", "CASE_NO_GENERATED");
		rcd.setRcd_stage_lid(lkcaseGenerated.getLk_id());
		
		RegisteredCaseDetails rcdcasedetail =caseFileService.getCaseDetailsByTypeNoYear(registerCaseDetails.getRcd_ct_id(),
											registerCaseDetails.getRcd_case_no(), registerCaseDetails.getRcd_case_year());
		
RegisteredCaseDetails rcd1=caseFileService.getByDiaryNo(registerCaseDetails.getRcd_diary_no());
		
		CaseFileDetail caseFileDetail= caseFileService.getCaseFile(registerCaseDetails.getRcd_ct_id(), 
										registerCaseDetails.getRcd_case_no().toString(), registerCaseDetails.getRcd_case_year());
		CaseFileDetail caseFileDetail1=null;
		if(rcd1.getRcd_case_no()!=null) {
	   caseFileDetail1= caseFileService.getCaseFile(rcd1.getRcd_ct_id(), 
				rcd1.getRcd_case_no().toString(), rcd1.getRcd_case_year());
		}
		
		if(rcdcasedetail ==null && caseFileDetail==null && rcd1.getRcd_stage_lid() !=1000049L)
		{
			rcdResult = caseFileService.saveCaseDetails(rcd);
			
			//User u = (User) session.getAttribute("USER");
			CaseFileStage cfsRCDstage = new CaseFileStage();
			cfsRCDstage.setRcs_cr_by(u.getUm_id());
			cfsRCDstage.setRcs_cr_date(new Date());
			cfsRCDstage.setRcs_rcd_mid(rcd.getRcd_id());
			cfsRCDstage.setRcs_stage_lid(lkcaseGenerated.getLk_id());
			caseFileStageService.save(cfsRCDstage);
			
			if(registerCaseDetails.getStampReporterData() != null) {
				scrutinyService.saveStampReporterData(registerCaseDetails.getStampReporterData());
			}
			
			if(caseFileDetail1!=null) {
				caseFileDetail1.setFd_case_type(registerCaseDetails.getRcd_ct_id());
				caseFileDetail1.setFd_case_no(registerCaseDetails.getRcd_case_no().toString());
				caseFileDetail1.setFd_case_year(registerCaseDetails.getRcd_case_year());
				caseFileDetail1.setFd_first_petitioner(registerCaseDetails.getPetitionerDetails().getPt_name());
				caseFileDetail1.setFd_first_respondent(registerCaseDetails.getRespondentDetails().getRt_name());
				caseFileDetail1.setFd_cr_date(new Date());
				caseFileDetail1.setFd_rec_status(1);
				
				cfdResult = caseFileService.saveCaseFileDetails(caseFileDetail1);
				
				
			}
			else {
			CaseFileDetail cfd = new CaseFileDetail();
			cfd.setFd_case_type(registerCaseDetails.getRcd_ct_id());
			cfd.setFd_case_no(registerCaseDetails.getRcd_case_no().toString());
			cfd.setFd_case_year(registerCaseDetails.getRcd_case_year());
			cfd.setFd_first_petitioner(registerCaseDetails.getPetitionerDetails().getPt_name());
			cfd.setFd_first_respondent(registerCaseDetails.getRespondentDetails().getRt_name());
			cfd.setFd_cr_date(new Date());
			cfd.setFd_rec_status(1);
			
			cfdResult = caseFileService.saveCaseFileDetails(cfd);
			}
		
		}
		
		List<RegisteredCaseDetails> rcdDetails = new ArrayList<RegisteredCaseDetails>();
		ActionResponse<RegisteredCaseDetails> rcdResponse = new ActionResponse<RegisteredCaseDetails>();
		rcdResponse.setData(rcd);
		rcdDetails.add(rcd);
		if(rcdResult!=null && cfdResult!=null)
		{
			response.setResponse("TRUE");
			response.setModelList(rcdDetails);
			response.setData(rcdResponse);
		}
		else
		{
			response.setResponse("FALSE");
		}
		jsonData = globalfunction.convert_to_json(response);
		return jsonData;
		
	}
	
	@RequestMapping(value = "/getDefectRemocal", method = RequestMethod.GET)
	@ResponseBody
	public String getCaseDetail(HttpServletRequest request,@RequestBody RegisteredCaseDetails registerCaseDetails) {

		DefectRemovalByOrder response = null;
		ActionResponse<DefectRemovalByOrder> pd = new ActionResponse<DefectRemovalByOrder>();
		String jsonData = null;
		CaseFileDetail cfd = caseFileService.getCaseFile(registerCaseDetails.getRcd_ct_id(), registerCaseDetails.getRcd_case_no().toString(),registerCaseDetails.getRcd_case_year());
		response=caseFileService.getDefectRemoval(cfd.getFd_id());
		
		String doc_name="a";
        doc_name =response.getDrp_id() +".pdf";
		
		Lookup lookUp = lookupService.getLookUpObject("DEFECT_REMOVAL_PATH");
		String draft_path = lookUp.getLk_longname();

		File source = new File(draft_path + File.separator + doc_name);
		String uploadPath = context.getRealPath("");

		doc_name = "case_" + doc_name;
		File dest = new File(uploadPath + "/uploads/" + doc_name);

		try {
			FileUtils.copyFile(source, dest);
		} catch (IOException e) {
			e.printStackTrace();
		}
		if (response != null) {
			pd.setResponse("TRUE");
			pd.setModelData(response);
			jsonData = globalfunction.convert_to_json(pd);
		}
		return jsonData;
	}
	
	@RequestMapping(value = "/getCaseDetail", method = RequestMethod.GET)
	@ResponseBody
	public String getCaseDetail(HttpServletRequest request) {

		String id = request.getParameter("docId");
		RegisteredCaseDetails response = null;

		Long doc = new Long(id);
		ActionResponse<RegisteredCaseDetails> pd = new ActionResponse<RegisteredCaseDetails>();
		String jsonData = null;
		PetitionerDetails pDetails = null;
		RespondentDetails rDetails = null;
		CaseFileStage cfs=scrutinyService.getSumbitTime(doc);
		response = caseFileService.getRegisterCase(doc);
		pDetails = caseFileService.getFirstPetitioner(doc);
		rDetails = caseFileService.getFirstRespondent(doc);
		response.setCaseFileStage(cfs);
		if (pDetails.getPt_id() != null) {
			response.setPetitionerDetails(pDetails);
		}
		if (rDetails.getRt_id() != null) {
			response.setRespondentDetails(rDetails);
		}
		if (response != null) {
			pd.setResponse("TRUE");
			pd.setModelData(response);
			jsonData = globalfunction.convert_to_json(pd);
		}
		return jsonData;
	}

	@RequestMapping(value = "/getPetitioner", method = RequestMethod.GET)
	@ResponseBody
	public String getRegisterCase(HttpServletRequest request) {

		String id = request.getParameter("docId");
		List<PetitionerDetails> response = null;

		Long doc = new Long(id);
		ActionResponse<PetitionerDetails> pd = new ActionResponse<PetitionerDetails>();
		String jsonData = null;

		response = caseFileService.getPetitioner(doc);

		if (response != null) {
			pd.setResponse("TRUE");
			pd.setModelList(response);
			jsonData = globalfunction.convert_to_json(pd);

		}
		return jsonData;

	}

	@RequestMapping(value = "/getRespondent", method = RequestMethod.GET)
	@ResponseBody
	public String getRespondent(HttpServletRequest request) {

		String id = request.getParameter("docId");
		List<RespondentDetails> response = null;

		Long doc = new Long(id);
		ActionResponse<RespondentDetails> pd = new ActionResponse<RespondentDetails>();
		String jsonData = null;

		response = caseFileService.getRespondent(doc);

		if (response != null) {
			pd.setResponse("TRUE");
			pd.setModelList(response);
			jsonData = globalfunction.convert_to_json(pd);

		}
		return jsonData;

	}

	@RequestMapping(value = "/getActDetails", method = RequestMethod.GET)
	@ResponseBody
	public String getActDetails(HttpServletRequest request) {

		String id = request.getParameter("docId");
		List<ActDetails> response = null;

		Long doc = new Long(id);
		ActionResponse<ActDetails> pd = new ActionResponse<ActDetails>();
		String jsonData = null;

		response = caseFileService.getActDetails(doc);
		
		for(ActDetails a : response) {
			List<ActsectionMaster> actMaster2=caseFileService.getActSecMaster(a.getAct_code().intValue());
			if(actMaster2.size()!=0) {
				a.setActMaster2(actMaster2.get(0));
			}
			else {
				List<ActMaster> actMaster3=caseFileService.getActMaster(a.getAct_code().intValue());
				if(actMaster3.size()!=0) {
					a.setActMaster(actMaster3.get(0));
				}
			}
			
		}

		if (response != null) {
			pd.setResponse("TRUE");
			pd.setModelList(response);
			jsonData = globalfunction.convert_to_json(pd);

		}
		return jsonData;

	}

	@RequestMapping(value = "/getImpugnedOrder", method = RequestMethod.GET)
	@ResponseBody
	public String getImpugnedOrder(HttpServletRequest request) {
		String jsonData = "";
		String id = request.getParameter("docId");
		Long doc = new Long(id);
		List<ImpugnedOrder> impugnedOrderList = caseFileService.getImpugnedOrder(doc);
		ActionResponse<ImpugnedOrder> response = new ActionResponse<ImpugnedOrder>();
		List<ImpugnedOrder> newImpugnedOrderList = new ArrayList<ImpugnedOrder>();
		for (ImpugnedOrder io : impugnedOrderList) {
			ImpugnedOrder temp = new ImpugnedOrder();
			temp = io;
			if (io.getIo_hc_case_type() != null) {
				CaseType ct = caseFileService.getCaseTypeById(temp.getIo_hc_case_type());
				temp.setHcCaseType(ct);
			}
			if (io.getIo_lc_case_type() != null) {
				LowerCourtCaseType lc = caseFileService.getLCCaseTypeById(temp.getIo_lc_case_type());
				temp.setLcCaseType(lc);
			}
			if (io.getIo_district() != null) {
				District dt = caseFileService.getDistrictById(temp.getIo_district());
				temp.setDistrict(dt);
			}
			newImpugnedOrderList.add(temp);
		}
		if (impugnedOrderList != null) {
			response.setResponse("TRUE");
			response.setModelList(newImpugnedOrderList);
			jsonData = globalfunction.convert_to_json(response);

		}
		return jsonData;
	}
	
	@RequestMapping(value = "/getAlreadyExistsImpugnedOrder", method = RequestMethod.POST)
	@ResponseBody
	public String getAlreadyExistsImpugnedOrder(HttpServletRequest request,@RequestBody ImpugnedOrder imp) {
		String jsonData = "";
		/*String id = request.getParameter("docId");
		Long doc = new Long(id);*/
		List<ImpugnedOrder> impugnedOrderList = caseFileService.getAlreadyImpugnedOrder(imp);
		ActionResponse<ImpugnedOrder> response = new ActionResponse<ImpugnedOrder>();
		List<ImpugnedOrder> newImpugnedOrderList = new ArrayList<ImpugnedOrder>();
		for (ImpugnedOrder io : impugnedOrderList) {
			ImpugnedOrder temp = new ImpugnedOrder();
			temp = io;
			
			if (io.getIo_lc_case_type() != null) {
				LowerCourtCaseType lc = caseFileService.getLCCaseTypeById(temp.getIo_lc_case_type());
				temp.setLcCaseType(lc);
			}
			
			RegisteredCaseDetails caseDetail = caseFileService.getRegisterCase(io.getIo_rcd_mid());
			
			temp.setDiaryNo(caseDetail.getRcd_diary_no());
			
			newImpugnedOrderList.add(temp);
		}
		if (impugnedOrderList != null) {
			response.setResponse("TRUE");
			response.setModelList(newImpugnedOrderList);
			jsonData = globalfunction.convert_to_json(response);

		}
		return jsonData;
	}
	
	
	@RequestMapping(value = "/getStNoDetails", method = RequestMethod.GET)
	@ResponseBody
	public String getStNoDetails(HttpServletRequest request) {
		String jsonData = "";
		String id = request.getParameter("docId");
		Long doc = new Long(id);
		List<StNoDetails> impugnedOrderList = caseFileService.getSessionTrack(doc);
		ActionResponse<StNoDetails> response = new ActionResponse<StNoDetails>();
		List<StNoDetails> newImpugnedOrderList = new ArrayList<StNoDetails>();
		for (StNoDetails io : impugnedOrderList) {
			StNoDetails temp = new StNoDetails();
			temp = io;
			if (io.getsnd_hc_case_type() != null) {
				CaseType ct = caseFileService.getCaseTypeById(temp.getsnd_hc_case_type());
				temp.setHcCaseType(ct);
			}
			if (io.getsnd_lc_case_type() != null) {
				LowerCourtCaseType lc = caseFileService.getLCCaseTypeById(temp.getsnd_lc_case_type());
				temp.setLcCaseType(lc);
			}
			if (io.getsnd_district() != null) {
				District dt = caseFileService.getDistrictById(temp.getsnd_district());
				temp.setDistrict(dt);
			}
			newImpugnedOrderList.add(temp);
		}
		if (impugnedOrderList != null) {
			response.setResponse("TRUE");
			response.setModelList(newImpugnedOrderList);
			jsonData = globalfunction.convert_to_json(response);

		}
		return jsonData;
	}
	
	@RequestMapping(value = "/getCrimeDetail", method = RequestMethod.GET)
	@ResponseBody
	public String getCrimeDetail(HttpServletRequest request) {
		String jsonData = "";
		String id = request.getParameter("docId");
		Long doc = new Long(id);
		List<CrimeDetails> impugnedOrderList = caseFileService.getCrimeDetails(doc);
		ActionResponse<CrimeDetails> response = new ActionResponse<CrimeDetails>();
		List<CrimeDetails> newImpugnedOrderList = new ArrayList<CrimeDetails>();
		if (impugnedOrderList != null) {
			response.setResponse("TRUE");
			response.setModelList(impugnedOrderList);
			jsonData = globalfunction.convert_to_json(response);

		}
		return jsonData;
	}
	

	@RequestMapping(value = "/getTrialCourt", method = RequestMethod.GET)
	@ResponseBody
	public String getTrialCourt(HttpServletRequest request) {

		String id = request.getParameter("docId");
		List<TrialCourt> response = null;

		Long doc = new Long(id);
		ActionResponse<TrialCourt> pd = new ActionResponse<TrialCourt>();
		String jsonData = null;

		response = caseFileService.getTrialCourt(doc);

		if (response != null) {
			pd.setResponse("TRUE");
			pd.setModelList(response);
			jsonData = globalfunction.convert_to_json(pd);

		}
		return jsonData;

	}
	
	public static String getCharacterDataFromElement(Element e) {
	    Node child = e.getFirstChild();
	    if (child instanceof CharacterData) {
	      CharacterData cd = (CharacterData) child;
	      return cd.getData();
	    }
	    return "";
	  }

	@RequestMapping(value = "/getCourtFee", method = RequestMethod.GET)
	@ResponseBody
	public String getCourtFee(HttpServletRequest request) {

		String id = request.getParameter("docId");
		List<CourtFee> response = null;
		
		
        final EcfSWS_Service service=new EcfSWS_Service();
		
		final EcfSWS port =service.getEcfSWSPort();

		Long doc = new Long(id);
		ActionResponse<CourtFee> pd = new ActionResponse<CourtFee>();
		String jsonData = null;

		response = caseFileService.getCourtFee(doc);
		
		for(CourtFee cf : response) {
		  try
	         {
				 
		    
		    String reqDtls = port.ecfreq("ecfnicsws","96563666E69637377739",""
		    		+ "<ECFWTXN><TXNHDR><MSGVER>ECFSHCIL001</MSGVER><MSGTP>CERTRQ</MSGTP><SENDTM></SENDTM>"
		    		+ "</TXNHDR><CERTRQDTL><RCPTNO>"+cf.getCf_receipt_no().toUpperCase()+"</RCPTNO></CERTRQDTL></ECFWTXN>");
		    
		    reqDtls= reqDtls.replace("&", "and");
		    
		    DocumentBuilder db = DocumentBuilderFactory.newInstance().newDocumentBuilder();
       InputSource is = new InputSource();
       is.setCharacterStream(new StringReader(reqDtls));

       Document doc1 = db.parse(is);
       NodeList nodes = doc1.getElementsByTagName("ECFWTXN");
       
       String status=null;

       for (int i = 0; i < nodes.getLength(); i++) {
         Element element = (Element) nodes.item(i);

         NodeList name = element.getElementsByTagName("STATUS");
         Element line = (Element) name.item(0);
         
         NodeList dir = element.getElementsByTagName("DIRNO");
         Element dirNo = (Element) dir.item(0);
         if(dirNo!=null) {
        	 status=getCharacterDataFromElement(line)+"("+getCharacterDataFromElement(dirNo)+")";
         }
         else {
         status=getCharacterDataFromElement(line);
         }
         cf.setStatus(status);
         System.out.println("STATUS: " + getCharacterDataFromElement(line));
       }
       if(status!=null)
       {
      	 pd.setData(status);
       }
       else {
     	  pd.setData("Unable To Check");
       }
	         }
	         catch(Exception ExWs)
	         {
	        	 System.out.println("WS Error : "+ExWs.toString());
	         }
		  
	}

		if (response != null) {
			pd.setResponse("TRUE");
			pd.setModelList(response);
			jsonData = globalfunction.convert_to_json(pd);

		}
		return jsonData;
	}
	
	@RequestMapping(value = "/lockCourtFee", method = RequestMethod.POST)
	public @ResponseBody String lockCourtFee(@RequestBody CourtFee courtFee, HttpSession session) {
		
		User u = (User) session.getAttribute("USER");
		String jsonData=null;
		
		final EcfSWS_Service service=new EcfSWS_Service();
		
		ActionResponse<String> pd=new ActionResponse<>();
		
		final EcfSWS port =service.getEcfSWSPort();
		SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
		String stageDate = formatter.format(new Date());
		
		RegisteredCaseDetails rcd=caseFileService.getRegisterCase(courtFee.getCf_rcd_mid());
		
		String [] arr=rcd.getRcd_diary_no().split("_");
		
		String byUser=u.getUsername()+"-"+u.getUm_fullname();
		
		 try
         {
			 
			 String lock=port.ecflock("ecfnicsws", "96563666E69637377739", 
            		 "<ECFWTXN> <TXNHDR> <MSGVER>ECFSHCIL001</MSGVER> <MSGTP>LOCKRQ</MSGTP> <SENDTM>"+stageDate+"</SENDTM>"
            		 + " <LCKUSR>upcourtus</LCKUSR> <LCKBYNAME>"+byUser+"</LCKBYNAME> <DIRNO>"+rcd.getRcd_diary_no()+"</DIRNO> <CERTTOT>1</CERTTOT> </TXNHDR> <LOCKTXN> <LOCKRQDTL> "
            		 + "<SRNO>1</SRNO> <RCPTNO>"+courtFee.getCf_receipt_no().toUpperCase()+"</RCPTNO> <DIRYEAR>"+arr[1]+"</DIRYEAR> </LOCKRQDTL> </LOCKTXN> </ECFWTXN>");
             System.out.println("<b>lock : </b>"+lock);
             
             lock=lock.replace("&", "and");
			 
	    
	    
	    DocumentBuilder db = DocumentBuilderFactory.newInstance().newDocumentBuilder();
      InputSource is = new InputSource();
      is.setCharacterStream(new StringReader(lock));

      Document doc1 = db.parse(is);
      NodeList nodes = doc1.getElementsByTagName("ECFWTXN");
      
      String status=null;

      for (int i = 0; i < nodes.getLength(); i++) {
        Element element = (Element) nodes.item(i);

        NodeList name = element.getElementsByTagName("RPSTATUS");
        Element line = (Element) name.item(0);
        status=getCharacterDataFromElement(line);
        System.out.println("STATUS: " + getCharacterDataFromElement(line));
      }
      if(status!=null)
      {
     	 pd.setData(status);
     	 courtFee.setCf_locked_by(byUser);
     	 courtFee.setCf_locking_date(new Date());
     	 CourtFee cf=caseFileService.saveCourtFee(courtFee);
      }
      else {
    	  pd.setData("Unable To Check");
      }
         }
         catch(Exception ExWs)
         {
        	 System.out.println("WS Error : "+ExWs.toString());
         }
		
		 jsonData = globalfunction.convert_to_json(pd);
		return jsonData;
		
	}

	@RequestMapping(value = "/getUploadedDocuments", method = RequestMethod.GET)
	@ResponseBody
	public String getUploadedDocuments(HttpServletRequest request) {
		String jsonData = null;
		String file_id = request.getParameter("rcd_id");
		Long rcd_id = Long.valueOf(file_id);

		List<PetitionUploaded> documentList = caseFileService.getUploadedPetition(rcd_id);
		ActionResponse<PetitionUploaded> response = new ActionResponse<PetitionUploaded>();

		response.setModelList(documentList);
		response.setResponse("TRUE");

		jsonData = globalfunction.convert_to_json(response);
		return jsonData;
	}

	@RequestMapping(value = "/searchCaveat", method = RequestMethod.GET)
	@ResponseBody
	public String searchCaveat(HttpServletRequest request) {

		String id = request.getParameter("docId");
		RegisteredCaseDetails caseDetail = new RegisteredCaseDetails();

		Long doc = new Long(id);
		ActionResponse<Caveat> response = new ActionResponse<Caveat>();
		String jsonData = null;

		caseDetail = caseFileService.getRegisterCase(doc);
		List<ImpugnedOrder> impungedOrders = caseFileService.getImpugnedOrder(doc);

		Long ct_type = caseDetail.getRcd_ct_id();
		Long dist_id = caseDetail.getRcd_dt_id();
		String dates = "";
		List<Caveat> caveatList = new ArrayList<Caveat>();

		for (ImpugnedOrder im : impungedOrders) {
			if (im.getIo_decision_date() != null) {
				SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
				String date = formatter.format(im.getIo_decision_date());
				date = "'" + date + "'";
				dates += date + ",";
			}
		}

		if (dates != "") {
			dates = dates.substring(0, dates.length() - 1);
		}
		caveatList = caseFileService.searchCaveat(ct_type, dist_id, dates);

		List<Caveat> newCaveatList = new ArrayList<Caveat>();
		for (Caveat c : caveatList) {
			Caveat temp = new Caveat();
			temp = c;
			if (c.getCav_hc_case_type() != null) 
			{
				CaseType ct = caseFileService.getCaseTypeById(c.getCav_hc_case_type());
				temp.setHcCaseType(ct);
			}
			if (c.getCav_lc_case_type() != null) 
			{
				LowerCourtCaseType ct = caseFileService.getLCCaseTypeById(c.getCav_lc_case_type());
				District cavDistrict = caseFileService.getDistrictById(c.getCav_dist_mid());
				
				temp.setCavDistrictName(cavDistrict.getDt_name());
				temp.setLcCaseType(ct);
			}
			newCaveatList.add(temp);		

		}
		response.setModelList(newCaveatList);
		jsonData = globalfunction.convert_to_json(response);
		return jsonData;

	}

	@RequestMapping(value = "/searchCaveatold", method = RequestMethod.GET)
	@ResponseBody
	public String searchCaveatold(HttpServletRequest request) {

		String id = request.getParameter("docId");
		RegisteredCaseDetails caseDetail = new RegisteredCaseDetails();

		Long doc = new Long(id);
		ActionResponse<CaveatOld> response = new ActionResponse<CaveatOld>();
		String jsonData = null;

		caseDetail = caseFileService.getRegisterCase(doc);
		List<ImpugnedOrder> impungedOrders = caseFileService.getImpugnedOrder(doc);
		Long ct_type = caseDetail.getRcd_ct_id();
		Long dist_id = caseDetail.getRcd_dt_id();
		String dates = "";
		List<CaveatOld> caveatList = new ArrayList<CaveatOld>();

		for (ImpugnedOrder im : impungedOrders) {
			if (im.getIo_decision_date() != null) {
				SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
				String date = formatter.format(im.getIo_decision_date());
				date = "'" + date + "'";
				dates += date + ",";
			}
		}

		if (dates != "") {
			dates = dates.substring(0, dates.length() - 1);
		}
		caveatList = caseFileService.searchCaveatOld(ct_type, dist_id, dates);

		response.setModelList(caveatList);

		List<CaveatOld> newCaveatList = new ArrayList<CaveatOld>();
		/*
		 * for(CaveatOld c :caveatList){ CaveatOld temp=new CaveatOld(); temp=c;
		 * if(c.getCav_hc_case_type()!=null){ CaseType
		 * ct=ecourtAddCaseService.getCaseTypeById(c.getCav_hc_case_type());
		 * temp.setHcCaseType(ct); } if(c.getCav_lc_case_type()!=null){
		 * LowerCourtCaseType
		 * ct=ecourtAddCaseService.getLCCaseTypeById(c.getCav_lc_case_type());
		 * temp.setLcCaseType(ct); } newCaveatList.add(temp);
		 * 
		 * }
		 */
		jsonData = globalfunction.convert_to_json(response);
		return jsonData;

	}

	@RequestMapping(value = "/getCaseStages", method = RequestMethod.GET)
	public @ResponseBody String getCaseStages(HttpServletRequest request) {
		String jsonData = "";
		String id = request.getParameter("docId");
		Long docId = new Long(id);
		ActionResponse<CaseFileStage> response = new ActionResponse<CaseFileStage>();
		List<CaseFileStage> stages = caseFileStageService.getStages(docId);
		response.setData("TRUE");
		response.setModelList(stages);
		jsonData = globalfunction.convert_to_json(response);
		return jsonData;
	}

	@RequestMapping(value = "/copyFile", method = RequestMethod.GET)
	@ResponseBody
	public String copyFiles(HttpServletRequest request) {
		String jsonData = null;
		ActionResponse<IndexField> response = new ActionResponse<IndexField>();

		String file_id = request.getParameter("rcd_id");
		File source=null;
		Long rcd_id = Long.valueOf(file_id);

		List<PetitionUploaded> documentList = caseFileService.getUploadedPetition(rcd_id);

		if (documentList.size() == 1) {
			String doc_name = documentList.get(0).getPu_document_name();

			Lookup lookUp = lookupService.getLookUpObject("DRAFT_PATH");
			Lookup lookUpBck=lookupService.getLookUpObject("DRAFT_PATH_BCKUP");	
			String draft_path = lookUp.getLk_longname();
			String draft_path_bck=lookUpBck.getLk_longname();

			source = new File(draft_path + File.separator + doc_name);
			if(!source.exists()) {
				source = new File(draft_path_bck + File.separator + doc_name);
			}
			String uploadPath = context.getRealPath("");

			doc_name = "case_" + doc_name;
			File dest = new File(uploadPath + "/uploads/" + doc_name);

			try {
				FileUtils.copyFile(source, dest);
				response.setResponse("TRUE");
				response.setData(doc_name);
			} catch (IOException e) {
				e.printStackTrace();
				response.setResponse("FALSE");
				response.setData("Error in displaying file");
			}
		} else {
			response.setResponse("FALSE");
			response.setData("File not found");
		}
		jsonData = globalfunction.convert_to_json(response);
		return jsonData;
	}

	@RequestMapping(value = "/getReport", method = RequestMethod.GET)
	@ResponseBody
	public String getCaseReport(HttpServletRequest request) {

		String id = request.getParameter("docId");
		Long doc = new Long(id);
		String jsonData = null, srdData = null, caveatData = null, caveatOldData = null, courtFeesData = null ,casefilestage=null;

		StampReporterData srd = caseFileService.getStampReporterData(doc);
		
		
		
		User sup=userService.getByuserid(srd!=null ?srd.getUserMaster().getUm_supervisor_id():null);
		
		if(sup !=null) {
		srd.getUserMaster().setSupervisorDetails(sup);
		
		}
		//by Afnan
		/*StampReporterData srd = caseFileService.getStampReporterDataByApplication(doc);
		List<CaseCheckListMapping> caseCheckList=	caseFileService.getCaseCheckListByAppStemp(srd.getSrd_fd_mid()); 
		srd.setCasecheckList(caseCheckList);
		
		List<SubmitBsCheckListMapping> submBSmapping = applicationService.getSubmitHistory(doc);
		srd.setSubmiteBSmapping(submBSmapping);*/
		
			
		Caveat caveat = null;
		CaseFileStage cfs=null;
		CaveatOld caveatOld = null;
		Long courtFees = null;

		cfs=scrutinyService.getSumbitTime(doc);
		if (srd != null) {
			courtFees = caseFileService.getEcourtFeesSum(doc);
			
			if (srd.getSrd_cav_no() != null) {
					caveat = caseFileService.getCaveat(srd.getSrd_cav_no(), srd.getSrd_cav_year());
			}

		}
		if (srd != null) {
			srdData = globalfunction.convert_to_json(srd);
		}
		if (caveat != null) {
			caveatData = globalfunction.convert_to_json(caveat);
		}
		if(cfs!=null) {
			casefilestage= globalfunction.convert_to_json(cfs);
		}
		if (courtFees != null) {
			courtFeesData = globalfunction.convert_to_json(courtFees);
		}

		if (caveatOld == null && caveat == null) {
			jsonData = "{\"srd\":" + srdData + ",\"courtFee\":" + courtFeesData +  ",\"caseStage\":" + casefilestage +"}";
		} else if (caveat == null) {
			jsonData = "{\"srd\":" + srdData + ",\"courtFee\":" + courtFeesData + ",\"caveat\":" + caveatOldData +  ",\"caseStage\":" + casefilestage +"}";
		} else {
			jsonData = "{\"srd\":" + srdData + ",\"courtFee\":" + courtFeesData + ",\"caveat\":" + caveatData +  ",\"caseStage\":" + casefilestage +"}";
		}

		return jsonData;

	}

	// Method use for get case stamp report by Review Application pass from BS to RG
	//Created by Afnan
	@RequestMapping(value = "/getCaseReportByApplication", method = RequestMethod.GET)
	@ResponseBody
	public String getCaseReportByApplication(HttpServletRequest request) {
		
		String id = request.getParameter("docId");
		Long apid = new Long(id);
		String jsonData = null, srdData = null;
		StampReporterData srd = caseFileService.getStampReporterDataByApplication(apid);
		List<CaseCheckListMapping> caseCheckList=	caseFileService.getCaseCheckListByAppStemp(apid); 
		srd.setCasecheckList(caseCheckList);
		
		List<SubmitBsCheckListMapping> submBSmapping = applicationService.getSubmitHistory(apid);
		srd.setSubmiteBSmapping(submBSmapping);
		
		Application application =applicationService.getByPk(srd.getSrd_ap_mid());
		srd.setApplication(application);
		
		List<ApplicationCourtFee> appCourtFee=applicationService.getCourtFee(application.getAp_id());
		srd.setApplicationCourtFee(appCourtFee);
		
		RegistarVerify registarVerify = applicationService.getRegistarVerfify(application.getAp_id());
		srd.setRegistarVerify(registarVerify);
		
		
		if (srd != null) {
			srdData = globalfunction.convert_to_json(srd);
		}

			jsonData = "{\"srd\":" + srdData + "}";
		

		return jsonData;
		
		
	}
	
	@RequestMapping(value = "/getCaseTypes", method = RequestMethod.GET)
	@ResponseBody
	public String getCasetypes() {
		String jsonData = null;
		ActionResponse<CaseType> response = new ActionResponse<CaseType>();
		List<CaseType> state = caseFileService.getCasetypes();
		response.setModelList(state);
		if (response != null) {
			jsonData = globalfunction.convert_to_json(response);
		}
		return jsonData;
	}
	@RequestMapping(value = "/getprintCaseFileList", method = RequestMethod.POST)
	public @ResponseBody String getprintCaseFileList(@RequestBody Search search, HttpSession session) {
		String jsonData = null;
		System.out.println("StageId=" + search.getStageId());
		Long stageId = search.getStageId();
		String diary_no = "";
		diary_no = search.getDiary_no();
		String stageDate = null;
		String stageDate1 = null;

		Long case_type_id = search.getCase_type_id();
		String case_no = search.getCase_no();
		Integer case_year = search.getCase_year();
		//Integer caseno = Integer.parseInt(case_no);
		
		if (search.getStageDate() != null) {
			SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
			stageDate = formatter.format(search.getStageDate());
		}

		if (search.getStageDate1() != null) {
			SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
			stageDate1 = formatter.format(search.getStageDate1());
		}

		User user = (User) session.getAttribute("USER");

		List<RegisteredCaseDetails> newDraftList = new ArrayList<RegisteredCaseDetails>();
		// Lookup lkreporting=lookupService.getLookup("ECOURT_STAGE", "REPORTING_DONE");
		List<RegisteredCaseDetails> draftDetails = new ArrayList<RegisteredCaseDetails>();
		
		

		if (stageId == null && stageDate == null && stageDate1 == null && diary_no == null && search.getUsername() ==null)
		{
			draftDetails = caseFileService.getByCaseTypeNoYear(case_type_id, case_no, case_year);
			
		}

		else {
			if (diary_no != null) {
				RegisteredCaseDetails r = caseFileService.getByDiaryNo(diary_no);
				draftDetails.add(r);
			}
			else if(search.getUsername() !=null) {
				draftDetails= caseFileService.getByUsername(search.getUsername(),stageDate, stageDate1);
				
			}

			else {
				draftDetails = caseFileService.printCaseFiles(stageId, stageDate, stageDate1);
			}
		}

		ActionResponse<RegisteredCaseDetails> response = new ActionResponse<RegisteredCaseDetails>();

		PetitionerDetails pDetails = null;

		RespondentDetails rDetails = null;

		for (RegisteredCaseDetails rcd : draftDetails) {
			
			if(rcd.getRcd_stage_lid().equals(1000042l)) {
			StampReporterData spd =null;
			spd =scrutinyService.getStampReporterData(rcd.getRcd_id());
			if(spd != null) {
				if(spd.getSrd_app_type1() !=null || spd.getSrd_app_type2() !=null || spd.getSrd_app_type3() !=null || spd.getSrd_app_type4() !=null || spd.getSrd_app_type5() !=null) {
				rcd.setStampReporterData(spd);
				}
			}
			}
			pDetails = new PetitionerDetails();
			rDetails = new RespondentDetails();
			pDetails = caseFileService.getFirstPetitioner(rcd.getRcd_id());
			rDetails = caseFileService.getFirstRespondent(rcd.getRcd_id());
			if (pDetails.getPt_id() != null) {
				rcd.setPetitionerDetails(pDetails);
			}
			if (rDetails.getRt_id() != null) {
				rcd.setRespondentDetails(rDetails);
			}
			newDraftList.add(rcd);
		}

		if (newDraftList != null && newDraftList.size() != 0) {
			response.setResponse("TRUE");
			response.setModelList(newDraftList);
		} else {
			response.setResponse("FALSE");
		}

		jsonData = globalfunction.convert_to_json(response);

		return jsonData;
	}
	
	
	@RequestMapping(value = "/getCaseFilesForPrintCaseFiles", method = RequestMethod.POST)
	public @ResponseBody String getCaseFilesForPrintCaseFiles(HttpSession session) {
		String jsonData = null;
		
		String diary_no = "";
	
		User user = (User) session.getAttribute("USER");

		List<RegisteredCaseDetails> newDraftList = new ArrayList<RegisteredCaseDetails>();
		// Lookup lkreporting=lookupService.getLookup("ECOURT_STAGE", "REPORTING_DONE");
		List<RegisteredCaseDetails> draftDetails = new ArrayList<RegisteredCaseDetails>();
				draftDetails = caseFileService.printCaseFiles1();
		
		

		ActionResponse<RegisteredCaseDetails> response = new ActionResponse<RegisteredCaseDetails>();

		PetitionerDetails pDetails = null;

		RespondentDetails rDetails = null;

		for (RegisteredCaseDetails rcd : draftDetails) {
			
			if(rcd.getRcd_stage_lid().equals(1000042l)) {
			StampReporterData spd =null;
			spd =scrutinyService.getStampReporterData(rcd.getRcd_id());
			if(spd != null) {
				if(spd.getSrd_app_type1() !=null || spd.getSrd_app_type2() !=null || spd.getSrd_app_type3() !=null || spd.getSrd_app_type4() !=null || spd.getSrd_app_type5() !=null) {
				rcd.setStampReporterData(spd);
				}
			}
			}
			pDetails = new PetitionerDetails();
			rDetails = new RespondentDetails();
			pDetails = caseFileService.getFirstPetitioner(rcd.getRcd_id());
			rDetails = caseFileService.getFirstRespondent(rcd.getRcd_id());
			if (pDetails.getPt_id() != null) {
				rcd.setPetitionerDetails(pDetails);
			}
			if (rDetails.getRt_id() != null) {
				rcd.setRespondentDetails(rDetails);
			}
			newDraftList.add(rcd);
		}

		if (newDraftList != null && newDraftList.size() != 0) {
			response.setResponse("TRUE");
			response.setModelList(newDraftList);
		} else {
			response.setResponse("FALSE");
		}

		jsonData = globalfunction.convert_to_json(response);
		
		return jsonData;
	}
	
	@RequestMapping(value = "/sendCaseToCis", method = RequestMethod.POST)
	public @ResponseBody String sendCaseToCis(@RequestBody RegisteredCaseDetails registerCaseDetails, HttpSession session) {
		String jsonData = null;
		ActionResponse<RegisteredCaseDetails> response = new ActionResponse<RegisteredCaseDetails>();
		
		
		RegisteredCaseDetails rcd = caseFileService.getByDiaryNo(registerCaseDetails.getRcd_diary_no());	
		
		
		if(rcd.getUserMaster().getUserroles().get(0).getUr_role_id()==1000008L)
		{
			rcd.getUserMaster().setUsername("IP/2012");
		}
		
		
		
       RegisteredCaseDetails rcd1=caseFileService.getByDiaryNo(registerCaseDetails.getRcd_diary_no());
		
		
		
		StampReporterData srd =caseFileService.getStampReporterData(rcd1.getRcd_id());
		
		
		SimpleDateFormat tmp = new SimpleDateFormat("yyyy-MM-dd");
		if(srd.getSrd_intime() !=null) {
				System.out.println(tmp.format(srd.getSrd_intime()));
	
		srd.setIntimeDate(tmp.format(srd.getSrd_intime()));
		}
		
		rcd.setStampReporterData(srd);
		
		
			
			PetitionerDetails pt =caseFileService.getFirstPetitioner(rcd.getRcd_id());
			if(pt.getPt_age()==null || pt.getPt_age()==0) {
				pt.setPt_age(18);
			}
			pt.setPt_s_id(34L);
			pt.setPt_other_contact(null);
			
			rcd.setPetitionerDetails(pt);
			
			RespondentDetails rd =caseFileService.getFirstRespondent(rcd.getRcd_id());
			rd.setRt_s_id(34L);
			rd.setRt_other_contact(null);
			rcd.setRespondentDetails(rd);
			
			//StampReporterData srd =caseFileService.getStampReporterData(rcd.getRcd_id());
			
			List<CrimeDetails> cd =caseFileService.getCrimeDetails(rcd.getRcd_id());
			CourtFee cf =caseFileService.getEcourtFee(rcd.getRcd_id());
			if(cf != null) {
			cf.setCfDate(tmp.format(cf.getCf_date()));
			rcd.setCourtFee(cf);
			}
			
			List<PetitionerDetails> ptList =caseFileService.getPetitionerForCis(rcd.getRcd_id());
			
			if(ptList.size()>0) {
				for(PetitionerDetails pt1 :ptList) {
					if(pt1.getPt_age()==null || pt1.getPt_age()==0)
					{
					   pt1.setPt_age(18);
					}
					pt1.setPt_other_contact(null);
					pt1.setPt_s_id(34L);
				}
				rcd.setPtList(ptList);
			}
			
			
			List<RespondentDetails> rdList =caseFileService.getRespondentForCis(rcd.getRcd_id());
			
			if(rdList.size()>0) {
				for(RespondentDetails rt :rdList) {
					rt.setRt_s_id(34L);
					rt.setRt_other_contact(null);
					
				}
				
				rcd.setRtList(rdList);
			}
			
			
			
		     
		     List<ActDetails> adList =new ArrayList<ActDetails>();
		     adList= caseFileService.getActDetails(rcd.getRcd_id());
		     
		     for  (ActDetails act :adList)
		     {
		    	 if(act.getAct_section()!=null) {
		    	 if(act.getAct_section().length()>100)
		    	 {
		    		 act.setAct_section(act.getAct_section().substring(0, Math.min(act.getAct_section().length(), 99)));
		    	 }}
		     }
		     
		     rcd.setAdList(adList);
		     
		    
		
		     
		   
		
		 
			
		 
			CrimeDetails crimeDetails =null;
			crimeDetails= cd.size() > 0 ? cd.get(0) :null;
			rcd.setCd(crimeDetails);
			
			
		List<ImpugnedOrder>	 ioList =   caseFileService.getImpugnedOrder(rcd.getRcd_id());
		rcd.setIoList(ioList);
		
			
			
		
		
	///////send to api
		
		String encodedText;
		 String notEncoded = "efiling:efiling";

	      // Base64
	      encodedText = new String(Base64.encodeBase64(notEncoded.getBytes()));
	      System.out.println("Encoded: " + encodedText);
	      System.out.println("Decoded:"
	          + new String(Base64.decodeBase64(encodedText.getBytes())));
		 
		
		 
		    String encodedAuth = "Basic " + encodedText;
		    
		    
		RestTemplate restTemp=new RestTemplate();
		 
		// create headers
		
		
		 HttpHeaders headers = new HttpHeaders();
		 headers.add("Authorization",encodedAuth);
		 headers.setContentType(MediaType.APPLICATION_JSON);
		 headers.setAccept(Collections.singletonList(MediaType.APPLICATION_JSON));
		 
		 
         Date d=caseFileService.getCaseDetailsByStage(rcd.getRcd_id());
		rcd.setSubmittedDate(tmp.format(d));
		 
		 String jsonData1 = globalfunction.convert_to_json(rcd);
		 
		 System.out.println("jsonData1");
		 System.out.println(jsonData1);
		 
		 HttpHeaders headers2 = new HttpHeaders();
		 headers.setContentType(MediaType.APPLICATION_JSON);
		 
		 String test="{\r\n" + 
		 		"  \"response\": \"FALSE\",\r\n" + 
		 		"  \"dataMapList\": null,\r\n" + 
		 		"  \"dataMapLists\": null,\r\n" + 
		 		"  \"dataObjectLists\": null,\r\n" + 
		 		"  \"dataList\": null,\r\n" + 
		 		"  \"data\":\r\n" + 
		 		"";
		 test=test+jsonData1;
		 
		 System.out.println(test);
		 
		 HttpEntity<String> request1 = new HttpEntity<>(test, headers);
		 
		 HttpEntity<String> entity = new HttpEntity<String>(test, headers2);
		 
		 
		/* HttpEntity<String> response4 =
				 restTemp.exchange("http://192.168.0.114/efile/API/DisplayBoard/GetOnlineCaseDetail",
			                           HttpMethod.POST,
			                           entity,
			                           String.class);*/

		 
		 MultiValueMap<String, String> map = new LinkedMultiValueMap<>();
		 map.add("rcd_id",rcd.getRcd_id().toString());
		 /*HttpEntity<MultiValueMap<String, String>> entity2 = new HttpEntity<>(map, headers);*/
		 
		 HttpEntity<MultiValueMap<String, String>> entity2 = new HttpEntity<>(map, headers2);
		 String result=null;
		 String url="http://192.168.0.114/efile/API/DisplayBoard/GetOnlineCaseDetail";
		 String url2="http://192.168.0.114/efile/API/DisplayBoard/SendEfileToCCMS";
		/* String url="http://localhost:8082/EfilingCisIntegration/Register";*/
		/* ResponseEntity<CaveatApi> cavRes=null;*/
		/* ResponseEntity<String> Res=null;*/
		 ResponseEntity<String> Res=null;
		 ResponseEntity<String> Res2=null;
		 String josnreq= globalfunction.convert_to_json(request1);
		 System.out.println(josnreq);
		 try {
		Res=restTemp.postForEntity(url, request1, String.class);
		String mv=Res.getBody();
		
		 HttpEntity<Object> Res3=restTemp.exchange(url2,HttpMethod.POST, entity2, Object.class);
	/*	String mv2=Res2.getBody();*/
		//String res=Res.getBody();
		ObjectMapper ob=new ObjectMapper();
		//caveatApi=ob.readValue(res, CaveatApi.class);
		 }
		 catch (Exception e) {
			result="api fail";
		}
			//send to api
			if(result!="An error has occurred.") {
				rcd.setRcd_send_to_cis(true);
				response.setResponse("SUBMIT");
				response.setData("Case Details Send to CCMS");
				caseFileService.saveCaseDetails(rcd);
			}
			else {
				response.setResponse("Fails");
				response.setData("Fails to send proper deatls to CCCMS");
			}
			
		
			//cfs =updateCaseRegisteredStage(rcd.getRcd_id(), 1000042L, u.getUm_id());
			
			
		
	
		
		List<RegisteredCaseDetails> rcdDetails = new ArrayList<RegisteredCaseDetails>();
		ActionResponse<RegisteredCaseDetails> rcdResponse = new ActionResponse<RegisteredCaseDetails>();
		rcdResponse.setData(rcd);
		rcdDetails.add(rcd);
		
		
			/*response.setResponse("TRUE");
			response.setModelList(rcdDetails);
			response.setData(rcdResponse);*/
		
		jsonData = globalfunction.convert_to_json(response);
		return jsonData;
		
	}

	
	// end of code
	
	
	// get case from cis
	

	@RequestMapping(value = "/getCaseNoYearCis", method = RequestMethod.POST)
	public @ResponseBody String getCaseNoYearCis(@RequestBody RegisteredCaseDetails registerCaseDetails, HttpSession session) {
	

		String jsonData = null;
		ActionResponse<RegisteredCaseDetails> response = new ActionResponse<RegisteredCaseDetails>();
		RegisteredCaseDetails rcdResult = null;
		CaseFileDetail cfdResult = null;
		CaseTypeChangeLog caseTypeChangeLog=new CaseTypeChangeLog();
		User u = (User) session.getAttribute("USER");
		
		RegisteredCaseDetails rcd = caseFileService.getByDiaryNo(registerCaseDetails.getRcd_diary_no());
		
		StampReporterData srd =caseFileService.getStampReporterData(rcd.getRcd_id());
		
		
		
		rcd.setRcd_case_no(registerCaseDetails.getRcd_case_no());
		rcd.setRcd_case_year(registerCaseDetails.getRcd_case_year());
		Lookup lkcaseGenerated = lookupService.getLookup("ECOURT_STAGE", "CASE_NO_GENERATED");
		rcd.setRcd_stage_lid(lkcaseGenerated.getLk_id());
		
		RegisteredCaseDetails rcdcasedetail =caseFileService.getCaseDetailsByTypeNoYear(registerCaseDetails.getRcd_ct_id(),
											registerCaseDetails.getRcd_case_no(), registerCaseDetails.getRcd_case_year());
		
RegisteredCaseDetails rcd1=caseFileService.getByDiaryNo(registerCaseDetails.getRcd_diary_no());
		
		/*CaseFileDetail caseFileDetail= caseFileService.getCaseFile(registerCaseDetails.getRcd_ct_id(), 
										registerCaseDetails.getRcd_case_no().toString(), registerCaseDetails.getRcd_case_year());*/
		CaseFileDetail caseFileDetail1=null;
		if(rcd1.getRcd_case_no()!=null) {
	   caseFileDetail1= caseFileService.getCaseFile(rcd1.getRcd_ct_id(), 
				rcd1.getRcd_case_no().toString(), rcd1.getRcd_case_year());
		}
		
		if(rcdcasedetail ==null &&  rcd1.getRcd_stage_lid() !=1000049L)
		{
			//Object cisCase=cis.getCaseNoFfromCis("E"+rcd.getRcd_diary_no());
			///get case from cis
			String encodedText;
			 String notEncoded = "efiling:efiling";

		      // Base64
		      encodedText = new String(Base64.encodeBase64(notEncoded.getBytes()));
		      System.out.println("Encoded: " + encodedText);
		      System.out.println("Decoded:"
		          + new String(Base64.decodeBase64(encodedText.getBytes())));
			 
			
			 
			    String encodedAuth = "Basic " + encodedText;
			    
			    
			RestTemplate restTemp=new RestTemplate();
			 
			// create headers
			
			
			 HttpHeaders headers = new HttpHeaders();
			// headers.add("Authorization",encodedAuth);
			 headers.setContentType(MediaType.APPLICATION_JSON);
			 headers.setAccept(Collections.singletonList(MediaType.APPLICATION_JSON));
			 
			 
			


			 HttpEntity<RegisteredCaseDetails> request1 = new HttpEntity<>(rcd, headers);
			 
			 String jsonData1 = globalfunction.convert_to_json(rcd);
			  
			 System.out.println("jsonData1");
			 System.out.println(jsonData1);
			
			/*CivilT civilT=null;*/

			 Ccmscase civilT=null;
			 
			String result=null;
			 String efilino="E"+rcd.getRcd_diary_no();
			 
			 String url="http://192.168.0.114/efile/API/DisplayBoard/GetReturnCase_app?Diary_no="+rcd.getRcd_diary_no();
			 
			/* String url="http://localhost:8080/EfilingCisIntegration/getCaseByEfilno/"+efilino;*/
			
			 try {
				 
				/* HttpHeaders headers = createHttpHeaders("fred","1234");*/
			        HttpEntity<String> entity = new HttpEntity<String>(headers);
			      /*  ResponseEntity<Ccmscase> res = restTemp.exchange(url, HttpMethod.GET, entity, Ccmscase.class);*/
			        ResponseEntity<Object> res = restTemp.exchange(url, HttpMethod.GET, entity, Object.class);
			        Object mv=(Object)res.getBody();
			        
			        
			        
			        	  ObjectMapper m = new ObjectMapper();
							 m.disable(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES);
							 Ccmscase props = m.convertValue(mv, Ccmscase.class);
			       
			      
			        
			        System.out.println(res.getBody());
			
			 //end of get case
			 
			 if(srd.getSrd_app_type1() != null ) {
				 if(srd.getApplicationType1().getAt_description().equalsIgnoreCase(props.getApps().get(0).getAplication_type_name())) {
					 srd.setSrd_app_type1_no(Integer.parseInt(props.getApps().get(0).getIa_filno()));
					 srd.setSrd_app_type1_year(Integer.parseInt(props.getApps().get(0).getIa_filyear()));
				 }
			 }
			
			 if(srd.getSrd_app_type2() != null ) {
				 if(srd.getApplicationType2().getAt_description().equalsIgnoreCase(props.getApps().get(1).getAplication_type_name())) {
					 srd.setSrd_app_type2_no(Integer.parseInt(props.getApps().get(1).getIa_filno()));
					/* srd.setSrd_app_type2_year(2024);*/
					 srd.setSrd_app_type2_year(Integer.parseInt(props.getApps().get(1).getIa_filyear()));
				 }
			 }
			 
			 if(srd.getSrd_app_type3() != null ) {
				 if(srd.getApplicationType3().getAt_description().equalsIgnoreCase(props.getApps().get(2).getAplication_type_name())) {
					 srd.setSrd_app_type3_no(Integer.parseInt(props.getApps().get(2).getIa_filno()));
					 srd.setSrd_app_type3_year(Integer.parseInt(props.getApps().get(2).getIa_filyear()));
				 }
			 }
			 
			 if(srd.getSrd_app_type4() != null ) {
				 if(srd.getApplicationType4().getAt_description().equalsIgnoreCase(props.getApps().get(3).getAplication_type_name())) {
					 srd.setSrd_app_type4_no(Integer.parseInt(props.getApps().get(3).getIa_filno()));
					 srd.setSrd_app_type4_year(Integer.parseInt(props.getApps().get(3).getIa_filyear()));
				 }
				 
			 }
			 
			 if(srd.getSrd_app_type5() != null ) {
				 if(srd.getApplicationType5().getAt_description().equalsIgnoreCase(props.getApps().get(4).getAplication_type_name())) {
					 srd.setSrd_app_type5_no(Integer.parseInt(props.getApps().get(4).getIa_filno()));
					 srd.setSrd_app_type5_year(Integer.parseInt(props.getApps().get(4).getIa_filyear()));
				 }
			 }
			 
			 
			 if(registerCaseDetails.getStampReporterData() != null) {
					scrutinyService.saveStampReporterData(srd);
				}			 
			 
			if(!props.getReg_Case_typeName().equals("")) {
			CaseType ct=caseFileService.getCaseTypeByLabel(props.getReg_Case_typeName());
			
			rcd.setRcd_cis_ct_id(ct.getCt_id());
			rcd.setRcd_case_no(Integer.parseInt(props.getRegcaseno()));
			rcd.setRcd_case_year(Integer.parseInt(props.getReg_Case_year()));
			rcdResult = caseFileService.saveCaseDetails(rcd);
			
			//User u = (User) session.getAttribute("USER");
			CaseFileStage cfsRCDstage = new CaseFileStage();
			cfsRCDstage.setRcs_cr_by(u.getUm_id());
			cfsRCDstage.setRcs_cr_date(new Date());
			cfsRCDstage.setRcs_rcd_mid(rcd.getRcd_id());
			cfsRCDstage.setRcs_stage_lid(lkcaseGenerated.getLk_id());
			caseFileStageService.save(cfsRCDstage);
			
			
			
			if(caseFileDetail1!=null) {
				caseFileDetail1.setFd_case_type(rcdResult.getRcd_ct_id());
				caseFileDetail1.setFd_case_no(rcdResult.getRcd_case_no().toString());
				caseFileDetail1.setFd_case_year(rcdResult.getRcd_case_year());
				caseFileDetail1.setFd_first_petitioner(rcdResult.getPetitionerDetails().getPt_name());
				caseFileDetail1.setFd_first_respondent(rcdResult.getRespondentDetails().getRt_name());
				//caseFileDetail1.setFd_cis_petitioner(civilT.getPet_name());
				//caseFileDetail1.setFd_cino(civilT.getCino());
				//caseFileDetail1.setFd_cis_respondent(civilT.getRes_name());
				caseFileDetail1.setFd_cr_date(new Date());
				caseFileDetail1.setFd_rec_status(1);
				
				cfdResult = caseFileService.saveCaseFileDetails(caseFileDetail1);
				
				
			}
			else {
			CaseFileDetail cfd = new CaseFileDetail();
			cfd.setFd_case_type(rcdResult.getRcd_ct_id());
			cfd.setFd_case_no(rcdResult.getRcd_case_no().toString());
			cfd.setFd_case_year(rcdResult.getRcd_case_year());
			//cfd.setFd_cino(civilT.getCino());
			cfd.setFd_first_petitioner(registerCaseDetails.getPetitionerDetails().getPt_name());
			cfd.setFd_first_respondent(registerCaseDetails.getRespondentDetails().getRt_name());
			//cfd.setFd_cis_petitioner(civilT.getPet_name());
			//cfd.setFd_cis_respondent(civilT.getRes_name());
			cfd.setFd_cr_date(new Date());
			cfd.setFd_rec_status(1);
			
			cfdResult = caseFileService.saveCaseFileDetails(cfd);
			}
			//Object[] app=cis.getStampApp(civilT.getCino());
			/*if(srd.getSrd_app_type1() != null ) {
				Short appYear=(Short) app[1];
			srd.setSrd_app_type1_no((Integer) app[0]);
			srd.setSrd_app_type1_year(appYear.intValue());
			if(registerCaseDetails.getStampReporterData() != null) {
				scrutinyService.saveStampReporterData(srd);
			}
			}*/
			
			}
			
			 }
			 catch (Exception e) {
				result="api fail";
			}
		
		
			}
		
		List<RegisteredCaseDetails> rcdDetails = new ArrayList<RegisteredCaseDetails>();
		ActionResponse<RegisteredCaseDetails> rcdResponse = new ActionResponse<RegisteredCaseDetails>();
		rcdResponse.setData(rcd);
		rcdDetails.add(rcd);
		if(rcdResult!=null && cfdResult!=null)
		{
			response.setResponse("TRUE");
			response.setModelList(rcdDetails);
			response.setData(rcdResponse);
		}
		else
		{
			response.setResponse("FALSE");
		}
		jsonData = globalfunction.convert_to_json(response);
		return jsonData;
		
	
	
	}
	
	@RequestMapping(value = "/getCaseNoYearCis1", method = RequestMethod.POST)
	public @ResponseBody String getCaseNoYearCis1
	(@RequestBody RegisteredCaseDetails registerCaseDetails, HttpSession session) {
		String jsonData = null;
		ActionResponse<RegisteredCaseDetails> response = new ActionResponse<RegisteredCaseDetails>();
		RegisteredCaseDetails rcdResult = null;
		CaseFileDetail cfdResult = null;
		CaseTypeChangeLog caseTypeChangeLog=new CaseTypeChangeLog();
		User u = (User) session.getAttribute("USER");
		
		RegisteredCaseDetails rcd = caseFileService.getByDiaryNo(registerCaseDetails.getRcd_diary_no());
		
		StampReporterData srd =caseFileService.getStampReporterData(rcd.getRcd_id());
		
		
		
		rcd.setRcd_case_no(registerCaseDetails.getRcd_case_no());
		rcd.setRcd_case_year(registerCaseDetails.getRcd_case_year());
		Lookup lkcaseGenerated = lookupService.getLookup("ECOURT_STAGE", "CASE_NO_GENERATED");
		rcd.setRcd_stage_lid(lkcaseGenerated.getLk_id());
		
		RegisteredCaseDetails rcdcasedetail =caseFileService.getCaseDetailsByTypeNoYear(registerCaseDetails.getRcd_ct_id(),
											registerCaseDetails.getRcd_case_no(), registerCaseDetails.getRcd_case_year());
		
RegisteredCaseDetails rcd1=caseFileService.getByDiaryNo(registerCaseDetails.getRcd_diary_no());
		
		/*CaseFileDetail caseFileDetail= caseFileService.getCaseFile(registerCaseDetails.getRcd_ct_id(), 
										registerCaseDetails.getRcd_case_no().toString(), registerCaseDetails.getRcd_case_year());*/
		CaseFileDetail caseFileDetail1=null;
		if(rcd1.getRcd_case_no()!=null) {
	   caseFileDetail1= caseFileService.getCaseFile(rcd1.getRcd_ct_id(), 
				rcd1.getRcd_case_no().toString(), rcd1.getRcd_case_year());
		}
		
		if(rcdcasedetail ==null &&  rcd1.getRcd_stage_lid() !=1000049L)
		{
			//Object cisCase=cis.getCaseNoFfromCis("E"+rcd.getRcd_diary_no());
			///get case from cis
			String encodedText;
			 String notEncoded = "efiling:efiling";

		      // Base64
		      encodedText = new String(Base64.encodeBase64(notEncoded.getBytes()));
		      System.out.println("Encoded: " + encodedText);
		      System.out.println("Decoded:"
		          + new String(Base64.decodeBase64(encodedText.getBytes())));
			 
			
			 
			    String encodedAuth = "Basic " + encodedText;
			    
			    
			RestTemplate restTemp=new RestTemplate();
			 
			// create headers
			
			
			 HttpHeaders headers = new HttpHeaders();
			 headers.add("Authorization",encodedAuth);
			 headers.setContentType(MediaType.APPLICATION_JSON);
			 headers.setAccept(Collections.singletonList(MediaType.APPLICATION_JSON));
			 
			 
			


			 HttpEntity<RegisteredCaseDetails> request1 = new HttpEntity<>(rcd, headers);
			 
			 String jsonData1 = globalfunction.convert_to_json(rcd);
			  
			 System.out.println("jsonData1");
			 System.out.println(jsonData1);
			
			CivilT civilT=null;
			 
			String result=null;
			 String efilino="E"+rcd.getRcd_diary_no();
			 
			 String url="http://192.168.0.36:8080/EfilingCisIntegration/getCaseByEfilno/"+efilino;
			 
			/* String url="http://localhost:8080/EfilingCisIntegration/getCaseByEfilno/"+efilino;*/
			
			 try {
				 
				/* HttpHeaders headers = createHttpHeaders("fred","1234");*/
			        HttpEntity<String> entity = new HttpEntity<String>(headers);
			        ResponseEntity<CivilT> res = restTemp.exchange(url, HttpMethod.GET, entity, CivilT.class);
			        civilT=res.getBody();
			 }
			 catch (Exception e) {
				result="api fail";
			}
			 //end of get case
			 
			 if(srd.getSrd_app_type1() != null ) {
				 Object[] app=null;
				 int count =1;
				 String urlApp="http://192.168.0.36:8080/EfilingCisIntegration/getAppNo/"+efilino+count;
				/* String urlApp="http://localhost:8080/EfilingCisIntegration/getAppNo/"+efilino+count;*/
				 try {
					        HttpEntity<String> entity = new HttpEntity<String>(headers);
					        ResponseEntity<Object[]> res = restTemp.exchange(urlApp, HttpMethod.GET, entity, Object[].class);
					        app=res.getBody();
					 }
					 catch (Exception e) {
						result="api fail";
					}
				 
				//Short appYear=(Short) app[1];
			srd.setSrd_app_type1_no((Integer) app[0]);
			srd.setSrd_app_type1_year((Integer)app[1]);
			if(registerCaseDetails.getStampReporterData() != null) {
				scrutinyService.saveStampReporterData(srd);
			}
			}
			
			 if(srd.getSrd_app_type2() != null ) {
				 Object[] app=null;
				 int count =2;
				 String urlApp="http://192.168.0.36:8080/EfilingCisIntegration/getAppNo/"+efilino+count;
				/* String urlApp="http://localhost:8080/EfilingCisIntegration/getAppNo/"+efilino+count;*/
				 try {
					        HttpEntity<String> entity = new HttpEntity<String>(headers);
					        ResponseEntity<Object[]> res = restTemp.exchange(urlApp, HttpMethod.GET, entity, Object[].class);
					        app=res.getBody();
					 }
					 catch (Exception e) {
						result="api fail";
					}
				 
				//Short appYear=(Short) app[1];
			srd.setSrd_app_type2_no((Integer) app[0]);
			srd.setSrd_app_type2_year((Integer)app[1]);
			if(registerCaseDetails.getStampReporterData() != null) {
				scrutinyService.saveStampReporterData(srd);
			}
			}
			 
			 if(srd.getSrd_app_type3() != null ) {
				 Object[] app=null;
				 int count =3;
				 String urlApp="http://192.168.0.36:8080/EfilingCisIntegration/getAppNo/"+efilino+count;
				// String urlApp="http://localhost:8080/EfilingCisIntegration/getAppNo/"+efilino+count;
				 try {
					        HttpEntity<String> entity = new HttpEntity<String>(headers);
					        ResponseEntity<Object[]> res = restTemp.exchange(urlApp, HttpMethod.GET, entity, Object[].class);
					        app=res.getBody();
					 }
					 catch (Exception e) {
						result="api fail";
					}
				 
				//Short appYear=(Short) app[1];
					srd.setSrd_app_type3_no((Integer) app[0]);
					srd.setSrd_app_type3_year((Integer)app[1]);
			if(registerCaseDetails.getStampReporterData() != null) {
				scrutinyService.saveStampReporterData(srd);
			}
			}
			 
			 if(srd.getSrd_app_type4() != null ) {
				 Object[] app=null;
				 int count =4;
				 String urlApp="http://192.168.0.36:8080/EfilingCisIntegration/getAppNo/"+efilino+count;
				// String urlApp="http://localhost:8080/EfilingCisIntegration/getAppNo/"+efilino+count;
				 try {
					        HttpEntity<String> entity = new HttpEntity<String>(headers);
					        ResponseEntity<Object[]> res = restTemp.exchange(urlApp, HttpMethod.GET, entity, Object[].class);
					        app=res.getBody();
					 }
					 catch (Exception e) {
						result="api fail";
					}
				 
				//Short appYear=(Short) app[1];
					srd.setSrd_app_type4_no((Integer) app[0]);
					srd.setSrd_app_type4_year((Integer)app[1]);
			if(registerCaseDetails.getStampReporterData() != null) {
				scrutinyService.saveStampReporterData(srd);
			}
			}
			 
			 if(srd.getSrd_app_type5() != null ) {
				 Object[] app=null;
				 int count =5;
				 String urlApp="http://192.168.0.36:8080/EfilingCisIntegration/getAppNo/"+efilino+count;
				 //String urlApp="http://localhost:8080/EfilingCisIntegration/getAppNo/"+efilino+count;
				 try {
					        HttpEntity<String> entity = new HttpEntity<String>(headers);
					        ResponseEntity<Object[]> res = restTemp.exchange(urlApp, HttpMethod.GET, entity, Object[].class);
					        app=res.getBody();
					 }
					 catch (Exception e) {
						result="api fail";
					}
				 
				//Short appYear=(Short) app[1];
					srd.setSrd_app_type5_no((Integer) app[0]);
					srd.setSrd_app_type5_year((Integer)app[1]);
			if(registerCaseDetails.getStampReporterData() != null) {
				scrutinyService.saveStampReporterData(srd);
			}
			}
			 
			 
			if(civilT !=null && civilT.getRegcase_type()!=null) {
			CaseType ct=caseFileService.getCaseTypeByLabel(civilT.getCaseLabel());
			
			rcd.setRcd_cis_ct_id(ct.getCt_id());
			rcd.setRcd_case_no(civilT.getReg_no());
			rcd.setRcd_case_year(civilT.getReg_year().intValue());
			rcdResult = caseFileService.saveCaseDetails(rcd);
			
			//User u = (User) session.getAttribute("USER");
			CaseFileStage cfsRCDstage = new CaseFileStage();
			cfsRCDstage.setRcs_cr_by(u.getUm_id());
			cfsRCDstage.setRcs_cr_date(new Date());
			cfsRCDstage.setRcs_rcd_mid(rcd.getRcd_id());
			cfsRCDstage.setRcs_stage_lid(lkcaseGenerated.getLk_id());
			caseFileStageService.save(cfsRCDstage);
			
			
			
			if(caseFileDetail1!=null) {
				caseFileDetail1.setFd_case_type(rcdResult.getRcd_ct_id());
				caseFileDetail1.setFd_case_no(rcdResult.getRcd_case_no().toString());
				caseFileDetail1.setFd_case_year(rcdResult.getRcd_case_year());
				caseFileDetail1.setFd_first_petitioner(rcdResult.getPetitionerDetails().getPt_name());
				caseFileDetail1.setFd_first_respondent(rcdResult.getRespondentDetails().getRt_name());
				caseFileDetail1.setFd_cis_petitioner(civilT.getPet_name());
				caseFileDetail1.setFd_cino(civilT.getCino());
				caseFileDetail1.setFd_cis_respondent(civilT.getRes_name());
				caseFileDetail1.setFd_cr_date(new Date());
				caseFileDetail1.setFd_rec_status(1);
				
				cfdResult = caseFileService.saveCaseFileDetails(caseFileDetail1);
				
				
			}
			else {
			CaseFileDetail cfd = new CaseFileDetail();
			cfd.setFd_case_type(rcdResult.getRcd_ct_id());
			cfd.setFd_case_no(rcdResult.getRcd_case_no().toString());
			cfd.setFd_case_year(rcdResult.getRcd_case_year());
			cfd.setFd_cino(civilT.getCino());
			cfd.setFd_first_petitioner(registerCaseDetails.getPetitionerDetails().getPt_name());
			cfd.setFd_first_respondent(registerCaseDetails.getRespondentDetails().getRt_name());
			cfd.setFd_cis_petitioner(civilT.getPet_name());
			cfd.setFd_cis_respondent(civilT.getRes_name());
			cfd.setFd_cr_date(new Date());
			cfd.setFd_rec_status(1);
			
			cfdResult = caseFileService.saveCaseFileDetails(cfd);
			}
			//Object[] app=cis.getStampApp(civilT.getCino());
			/*if(srd.getSrd_app_type1() != null ) {
				Short appYear=(Short) app[1];
			srd.setSrd_app_type1_no((Integer) app[0]);
			srd.setSrd_app_type1_year(appYear.intValue());
			if(registerCaseDetails.getStampReporterData() != null) {
				scrutinyService.saveStampReporterData(srd);
			}
			}*/
			
			}
		
		
			}
		
		List<RegisteredCaseDetails> rcdDetails = new ArrayList<RegisteredCaseDetails>();
		ActionResponse<RegisteredCaseDetails> rcdResponse = new ActionResponse<RegisteredCaseDetails>();
		rcdResponse.setData(rcd);
		rcdDetails.add(rcd);
		if(rcdResult!=null && cfdResult!=null)
		{
			response.setResponse("TRUE");
			response.setModelList(rcdDetails);
			response.setData(rcdResponse);
		}
		else
		{
			response.setResponse("FALSE");
		}
		jsonData = globalfunction.convert_to_json(response);
		return jsonData;
		
	}
	
	
	////// Caveat_System Api
	
	
	@RequestMapping(value = "/getCaveatListFromApi", method = RequestMethod.POST)
	public @ResponseBody String getCaveatListFromApi(@RequestBody Object cavApi, HttpSession session) {
		String jsonData=null;
		String jsonData1=null;
		
		
		jsonData1 = globalfunction.convert_to_json(cavApi);
		
		
		String encodedText;
		String notEncoded = "admin" + ":" + "1234";

		// Base64
		encodedText = new String(Base64.encodeBase64(notEncoded.getBytes()));
		System.out.println("Encoded: " + encodedText);
		System.out.println("Decoded:" + new String(Base64.decodeBase64(encodedText.getBytes())));

		String encodedAuth = "Basic " + encodedText;

		RestTemplate restTemp = new RestTemplate();

		// create headers
		HttpHeaders headers = new HttpHeaders();
		headers.setContentType(MediaType.APPLICATION_JSON);
		headers.setAccept(Collections.singletonList(MediaType.APPLICATION_JSON));
		headers.add("Authorization", encodedAuth);

		/*
		 * MultiValueMap<String, String> map= new LinkedMultiValueMap<String, String>();
		 * map.add("email", "first.last@example.com");
		 * 
		 * HttpEntity<MultiValueMap<String, String>> request1 = new
		 * HttpEntity<MultiValueMap<String, String>>(map, headers);
		 */

		HttpEntity<Object> request1 = new HttpEntity<>(cavApi, headers);
		System.out.println(jsonData1);

		Object caveatApi = null;
		/* ResponseEntity<CaveatApi> cavRes=null; */
		ResponseEntity<String> cavRes = null;
		try {
			cavRes = restTemp.postForEntity("http://192.168.0.35/caveat_system/api/search", request1, String.class);
			jsonData = cavRes.getBody();
		/*	ObjectMapper ob = new ObjectMapper();
			caveatApi = ob.readValue(res, CaveatApi.class);*/
		} catch (Exception e) {
			//result = "api fail";
		}
		
		
		return jsonData;
	}
	
	
	@RequestMapping(value = "/matchCaveatFromApi", method = RequestMethod.POST)
	public @ResponseBody String matchCaveatFromApi(@RequestBody Object cavApi, HttpSession session) {
		String jsonData=null;
		String jsonData1=null;
		
		
		jsonData1 = globalfunction.convert_to_json(cavApi);
		
		
		String encodedText;
		String notEncoded = "admin" + ":" + "1234";

		// Base64
		encodedText = new String(Base64.encodeBase64(notEncoded.getBytes()));
		System.out.println("Encoded: " + encodedText);
		System.out.println("Decoded:" + new String(Base64.decodeBase64(encodedText.getBytes())));

		String encodedAuth = "Basic " + encodedText;

		RestTemplate restTemp = new RestTemplate();

		// create headers
		HttpHeaders headers = new HttpHeaders();
		headers.setContentType(MediaType.APPLICATION_JSON);
		headers.setAccept(Collections.singletonList(MediaType.APPLICATION_JSON));
		headers.add("Authorization", encodedAuth);

		/*
		 * MultiValueMap<String, String> map= new LinkedMultiValueMap<String, String>();
		 * map.add("email", "first.last@example.com");
		 * 
		 * HttpEntity<MultiValueMap<String, String>> request1 = new
		 * HttpEntity<MultiValueMap<String, String>>(map, headers);
		 */

		HttpEntity<Object> request1 = new HttpEntity<>(cavApi, headers);
		System.out.println(jsonData1);

		Object caveatApi = null;
		/* ResponseEntity<CaveatApi> cavRes=null; */
		ResponseEntity<String> cavRes = null;
		try {
			cavRes = restTemp.postForEntity("http://192.168.0.35/caveat_system/api/match", request1, String.class);
			jsonData = cavRes.getBody();
		/*	ObjectMapper ob = new ObjectMapper();
			caveatApi = ob.readValue(res, CaveatApi.class);*/
		} catch (Exception e) {
			//result = "api fail";
		}
		
		
		return jsonData;
	}
	
}

	


