package com.dms.controller;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import org.apache.commons.codec.binary.Base64;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

import javax.servlet.ServletContext;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import org.apache.commons.io.FileUtils;
import org.apache.commons.io.FilenameUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.util.FileCopyUtils;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.multipart.MultipartHttpServletRequest;

import com.dms.model.ActDetails;
import com.dms.model.ActionResponse;
import com.dms.model.Advocate;
import com.dms.model.AllowEfiling;
import com.dms.model.AppScrutionRemark;
import com.dms.model.Application;
import com.dms.model.ApplicationCheckListMapping;
import com.dms.model.ApplicationStage;
import com.dms.model.BSApplicationCheckListMapping;
import com.dms.model.CaseCheckListMapping;
import com.dms.model.CaseFile;
import com.dms.model.CaseFileDetail;
import com.dms.model.CaseFileStage;
import com.dms.model.CaseType;
import com.dms.model.CaseTypeChangeLog;
import com.dms.model.Caveat;
import com.dms.model.CaveatApi;
import com.dms.model.CaveatAuthority;
import com.dms.model.CaveatCcmsApi;
import com.dms.model.CaveatCheckListMapping;
import com.dms.model.CaveatStage;
import com.dms.model.CheckList;
import com.dms.model.CourtFee;
import com.dms.model.CrimeDetails;
import com.dms.model.CriminalDetailUpload;
import com.dms.model.DefectRemovalByOrder;
import com.dms.model.District;
import com.dms.model.ImpugnedOrder;
import com.dms.model.IndexField;
import com.dms.model.Lookup;
import com.dms.model.LowerCourtCaseType;
import com.dms.model.LowerCourtTypes;
import com.dms.model.PetitionUploaded;
import com.dms.model.PetitionerDetails;
import com.dms.model.PoliceStation;
import com.dms.model.PoliceStationNew;
import com.dms.model.RegistarVerify;
import com.dms.model.RegisteredCaseDetails;
import com.dms.model.RegistrationFileStage;
import com.dms.model.RespondentDetails;
import com.dms.model.ScrutionRemark;
import com.dms.model.SessionTrackerUpload;
import com.dms.model.SmsLog;
import com.dms.model.StampReporterData;
import com.dms.model.SubApplication;
import com.dms.model.SubmitBsCheckListMapping;
import com.dms.model.User;
import com.dms.model.UserRole;
import com.dms.service.AdvocateService;
import com.dms.service.ApplicationService;
import com.dms.service.CaseFileService;
import com.dms.service.CaseFileStageService;
import com.dms.service.CaveatService;
import com.dms.service.LookupService;
import com.dms.service.PoliceStationService;
import com.dms.service.ScrutinyService;
import com.dms.service.UserRoleService;
import com.dms.service.UserService;
import com.dms.utility.GlobalFunction;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.pdf.PdfReader;



@Controller
@RequestMapping("/scrutiny")
public class ScrutinyController {
	private GlobalFunction cm;

	@Autowired
	ServletContext context;

	@Autowired
	private UserRoleService userRoleService;
	
	@Autowired
	private PoliceStationService policeStationService;

	@Autowired
	private LookupService lookupService;

	@Autowired
	private ScrutinyService scrutinyService;

	@Autowired
	private CaveatService caveatService;
	@Autowired
	private CaseFileService caseFileService;
	
	@Autowired
	private CaveatController caveatController;

	@Autowired
	private ApplicationService applicationService;
	
	private GlobalFunction globalfunction;

	@Autowired
	private CaseFileStageService caseFileStageService;
	

	@Autowired
	private AdvocateService advocateService;

	@Autowired
	private UserService userService;

	public ScrutinyController() {
		cm = new GlobalFunction();
	}

	@RequestMapping(value = "/manageApplication", method = RequestMethod.GET)
	public String manageApplication() {

		return "/scrutiny/manageApplication";

	}

	@RequestMapping(value = "/home", method = RequestMethod.GET)
	public String adminHome() {

		return "/scrutiny/home";

	}
	
	@RequestMapping(value = "/returnByFreshFiling", method = RequestMethod.GET)
	public String returnByFreshFiling() {

		return "/scrutiny/returnByFreshFiling";

	}
	
	
	@RequestMapping(value = "/applicationPriority", method = RequestMethod.GET)
	public String applicationPriority() {

		return "/application/applicationRellocate";

	}

	@RequestMapping(value = "/caveats", method = RequestMethod.GET)
	public String caveats() {
		return "/scrutiny/caveats";
	}

	@RequestMapping(value = "/applications", method = RequestMethod.GET)
	public String appliations() {
		return "/scrutiny/applications";
	}

	@RequestMapping(value = "/bsapplications", method = RequestMethod.GET)
	public String bsapplications() {
		return "/scrutiny/bsapplications";
	}

	@RequestMapping(value = "/registar", method = RequestMethod.GET)
	public String registar() {
		return "/scrutiny/registar";
	}

	@RequestMapping(value = "/supervisorDefect", method = RequestMethod.GET)
	public String supervisorDefect() {
		return "/scrutiny/supervisorDefect";
	}
	
	@RequestMapping(value = "/cases", method = RequestMethod.GET)
	public String cases() {
		return "/scrutiny/cases";
	} 
	
	@RequestMapping(value = "/defectRemovalScrutiny", method = RequestMethod.GET)
	public String defectRemovalScrutiny() {
		return "/scrutiny/defectRemovalScrutiny";
	}
	
	@RequestMapping(value = "/defectBack", method = RequestMethod.GET)
	public String defectBack() {
		return "/scrutiny/defectBack";
	}
	
	@RequestMapping(value = "/casesAssignment", method = RequestMethod.GET)
	public String casesAssignment() {
		return "/scrutiny/casesAssignment";
	}
	
	@RequestMapping(value = "/manageCaveat", method = RequestMethod.GET)
	public String manageCaveat() {
		return "/scrutiny/manageCaveat";
	}
	
	@RequestMapping(value ="/getCavAdv/{roll}/", method = RequestMethod.DELETE)
	@ResponseBody
	public  String getCavAdv(@PathVariable String roll,HttpSession session)
	{	
			User user = (User) session.getAttribute("USER");
			ActionResponse<Advocate> adv =new ActionResponse<Advocate>();
			
			Advocate advocate=advocateService.getAdvocate(roll);
			
			if(advocate.getAdv_id()!=null) {
				adv.setModelData(advocate);
			}
			String jsonData=null;
			
			
			jsonData= cm.convert_to_json(adv);
			return jsonData;
	}
	
	@RequestMapping(value ="/deleteCaseCriminal/{id}/", method = RequestMethod.DELETE)
	@ResponseBody
	public  String deleteDocument(@PathVariable Long id,HttpSession session)
	{	
			User user = (User) session.getAttribute("USER");
			ActionResponse<CriminalDetailUpload> pd =new ActionResponse<CriminalDetailUpload>();
			String jsonData=null;
			SimpleDateFormat sdf=new SimpleDateFormat("dd_MM_YYYY_HH_mm_ss");
			String currentDate=sdf.format(new Date());
				CriminalDetailUpload cdu=scrutinyService.getCriminalDetailUploadById(id);
				List<Lookup> lookupForRaw = lookupService.getAll("REPOPATH");
				String draftBasepath =lookupForRaw.get(0).getLk_longname()+File.separator+"criminaldetail";
				String oldpath=draftBasepath + File.separator+cdu.getCdu_doc_name();
				File oldfile=new File(oldpath);
				String newname=FilenameUtils.getBaseName(oldpath);
				String extension=FilenameUtils.getExtension(oldpath);
				String newpath=draftBasepath + File.separator+newname+"_"+currentDate+"."+extension;
				File newfile=new File(newpath);
				boolean response=false; 
				if(oldfile.renameTo(newfile))
				{
					response=scrutinyService.deleteCriminalDetail(id);
				}
			if(response)
			{
				pd.setResponse("TRUE");
			}
			else
			{
				pd.setResponse("FALSE");
			}
			jsonData= cm.convert_to_json(pd);
			return jsonData;
	}
	
	@RequestMapping(value ="/deleteSt/{id}/", method = RequestMethod.DELETE)
	@ResponseBody
	public  String deleteSt(@PathVariable Long id,HttpSession session)
	{	
			User user = (User) session.getAttribute("USER");
			ActionResponse<CriminalDetailUpload> pd =new ActionResponse<CriminalDetailUpload>();
			String jsonData=null;
			SimpleDateFormat sdf=new SimpleDateFormat("dd_MM_YYYY_HH_mm_ss");
			String currentDate=sdf.format(new Date());
				SessionTrackerUpload stu=scrutinyService.getSessionTrackerById(id);
				List<Lookup> lookupForRaw = lookupService.getAll("REPOPATH");
				String draftBasepath =lookupForRaw.get(0).getLk_longname()+File.separator+"sessiontracker";
				String oldpath=draftBasepath + File.separator+stu.getStu_doc_name();
				File oldfile=new File(oldpath);
				String newname=FilenameUtils.getBaseName(oldpath);
				String extension=FilenameUtils.getExtension(oldpath);
				String newpath=draftBasepath + File.separator+newname+"_"+currentDate+"."+extension;
				File newfile=new File(newpath);
				boolean response=false; 
				if(oldfile.renameTo(newfile))
				{
					response=scrutinyService.deleteSt(id);
				}
			if(response)
			{
				pd.setResponse("TRUE");
			}
			else
			{
				pd.setResponse("FALSE");
			}
			jsonData= cm.convert_to_json(pd);
			return jsonData;
	}
	
	@RequestMapping(value = "/getUploadedCriminalDetail", method = RequestMethod.GET)
	@ResponseBody
	public String getUploadedCriminalDetail(HttpServletRequest request) {
		String jsonData = null;
		String rcd_id1 = request.getParameter("rcd_id");
		Long rcd_id = Long.valueOf(rcd_id1);

		List<CriminalDetailUpload> documentList = scrutinyService.getCriminalDetailUpload(rcd_id);
		ActionResponse<CriminalDetailUpload> response = new ActionResponse<CriminalDetailUpload>();
if(!documentList.isEmpty()) {
		response.setModelList(documentList);
		response.setResponse("TRUE");
}
else {
	
	response.setResponse("FALSE");
}

		jsonData = cm.convert_to_json(response);
		return jsonData;
	}
	
	@RequestMapping(value = "/getSessionTracker", method = RequestMethod.GET)
	@ResponseBody
	public String getSessionTracker(HttpServletRequest request) {
		String jsonData = null;
		String rcd_id1 = request.getParameter("rcd_id");
		Long rcd_id = Long.valueOf(rcd_id1);

		List<SessionTrackerUpload> documentList = scrutinyService.getSessionTrackerByRcd(rcd_id);
		ActionResponse<SessionTrackerUpload> response = new ActionResponse<SessionTrackerUpload>();
if(!documentList.isEmpty()) {
		response.setModelList(documentList);
		response.setResponse("TRUE");
}
else {
	
	response.setResponse("FALSE");
}

		jsonData = cm.convert_to_json(response);
		return jsonData;
	}
	
	@RequestMapping(value = "/validateNotice", method = RequestMethod.GET)
	@ResponseBody
	public String validateNotice(HttpServletRequest request,HttpSession session) {
		

		User user = (User) session.getAttribute("USER");
		String jsonData = "";
		String id = request.getParameter("docId");
		Object test=null;
		
		RestTemplate restTemp=new RestTemplate();
		 
		// create headers
		
		RegisteredCaseDetails rcd=scrutinyService.getRegisterCase(Long.parseLong(id));
		 HttpHeaders headers = new HttpHeaders();
		 headers.setContentType(MediaType.APPLICATION_JSON);
		 headers.setAccept(Collections.singletonList(MediaType.APPLICATION_JSON));
		 
		 String result=null;
		 ActionResponse<Object> response = new ActionResponse<Object>();
		
		String url=
				"https://e-manu.up.gov.in/api/get-details-by-notice-number?api_key=4MAiH53dpHXQ2RFNMKanaXuOITVRakKKh7BA0aBQ2g1gDh64Itl1hzgje3PG&noticeno="+rcd.getRcd_notice_no()+"&est_code=UPHC01";
		
		 try {
			 
			 
		        HttpEntity<String> entity = new HttpEntity<String>(headers);
		        /*ResponseEntity< com.pdms.model.CaseFileDetail> res = restTemp.exchange(url, HttpMethod.GET, entity,  com.pdms.model.CaseFileDetail.class);*/
		        ResponseEntity< Object> res = restTemp.exchange(url, HttpMethod.GET, entity,  Object.class);
		       /* cfdPdms=res.getBody();*/
		         test=res.getBody();
		        
		         
		         ObjectMapper m1 = new ObjectMapper();
		 }
		 catch (Exception e) {
			result="api fail";
			response.setData(e);
			jsonData = cm.convert_to_json(response);
		}
		
		
		if (test != null) {
			response.setResponse("TRUE");
			response.setData(test);
			jsonData = cm.convert_to_json(response);
			/* nv.setNv_res(test.toString());
			 nv=caseFileService.save(nv);*/
			rcd.setRcd_notice_verify(true);
			rcd=caseFileService.saveCaseDetails(rcd);
			 

		}
		return jsonData;
	
	}
	
	
	@RequestMapping(value = "/upload_case_detail",method = RequestMethod.POST)
	public @ResponseBody String create(MultipartHttpServletRequest request,HttpSession session,HttpServletRequest req) throws DocumentException 
	{
		
		String jsonData="";

		ActionResponse<CriminalDetailUpload>response=new ActionResponse<CriminalDetailUpload>();
		response.setResponse("TRUE");
		String ipaddress = request.getRemoteAddr();
		RegisteredCaseDetails rcd= new RegisteredCaseDetails();
			
		User user=new User();
		user=(User) session.getAttribute("USER");
		
		String file_id=req.getParameter("rcd_id");
		Long rcd_id=Long.valueOf(file_id);
		CriminalDetailUpload cdu1 =scrutinyService.getCriminalDetailUploadById(rcd_id);
		
		if(cdu1 != null) {
			response.setResponse("FALSE");
		}

		String documentname = rcd.getRcd_draft_no();
 
		 MultipartFile mpf = null;
		 Iterator<String> itr = request.getFileNames();
		     
		     
		 String basePath="";
		 List<Lookup> lookupForRaw = lookupService.getAll("REPOPATH");
		 String draftBasepath =lookupForRaw.get(0).getLk_longname()+File.separator+"criminaldetail";	
			CriminalDetailUpload cdu =new CriminalDetailUpload();
			
			List <Object> errorList=new ArrayList();

				while (itr.hasNext()) 
				{
					try
					{
					mpf = request.getFile(itr.next());
			        
					
					
				
					String filename = mpf.getOriginalFilename();  
					
					Integer count =scrutinyService.getCount(rcd_id);
				String filename1 =rcd_id+"_"+"CRD"+"_"+count+".pdf";
			        String temppath=draftBasepath + File.separator+filename1;
	                
					String ext = FilenameUtils.getExtension(filename);
					

					  if(ext.equalsIgnoreCase("pdf"))
						{	
						  	FileCopyUtils.copy(mpf.getBytes(), new FileOutputStream(temppath));
						    
						    PdfReader readernewFile = new PdfReader(temppath);
							Integer newPageCount =readernewFile.getNumberOfPages();
							readernewFile.close();
					    cdu.setCdu_no_of_pages(newPageCount);
					       cdu.setCdu_cr_date(new Date());
						     cdu.setCdu_rec_status(1);
						     cdu.setCdu_rcd_mid(rcd_id);
						     cdu.setCdu_doc_name(filename1);
						     cdu.setCdu_cr_by(user.getUm_id());
						     
						     cdu =scrutinyService.saveCriminalDetail(cdu);
						     
					       	response.setResponse("TRUE");
					       	response.setModelData(cdu);

						}
						 else 
						 {
							errorList.add(" Please Upload PDF file...!");
							response.setResponse("FALSE");
						 }	
				}
					catch (IOException e) {
					e.printStackTrace();
				}
			 			
		 }
		  
				//response.setDataMapList(error);
				response.setDataList(errorList);
				if(response != null)
				{
					jsonData = cm.convert_to_json(response);
				}

		
		return jsonData;

	}
	
	@RequestMapping(value = "/upload_session_tracker",method = RequestMethod.POST)
	public @ResponseBody String uploadSessionTracker(MultipartHttpServletRequest request,HttpSession session,HttpServletRequest req) throws DocumentException 
	{
		
		String jsonData="";

		ActionResponse<SessionTrackerUpload>response=new ActionResponse<SessionTrackerUpload>();
		response.setResponse("TRUE");
		String ipaddress = request.getRemoteAddr();
		RegisteredCaseDetails rcd= new RegisteredCaseDetails();
			
		User user=new User();
		user=(User) session.getAttribute("USER");
		
		String file_id=req.getParameter("rcd_id");
		Long rcd_id=Long.valueOf(file_id);
		SessionTrackerUpload stu1 =scrutinyService.getSessionTrackerUploadById(rcd_id);
		
		if(stu1 != null) {
			response.setResponse("FALSE");
		}

		String documentname = rcd.getRcd_draft_no();
 
		 MultipartFile mpf = null;
		 Iterator<String> itr = request.getFileNames();
		     
		     
		 String basePath="";
		 List<Lookup> lookupForRaw = lookupService.getAll("REPOPATH");
		 String draftBasepath =lookupForRaw.get(0).getLk_longname()+File.separator+"sessiontracker";	
		 SessionTrackerUpload stu =new SessionTrackerUpload();
			
			List <Object> errorList=new ArrayList();

				while (itr.hasNext()) 
				{
					try
					{
					mpf = request.getFile(itr.next());
			        
					
					
				
					String filename = mpf.getOriginalFilename();  
					
					Integer count =scrutinyService.getCount(rcd_id);
				String filename1 =rcd_id+"_"+"ST"+"_"+count+".pdf";
			        String temppath=draftBasepath + File.separator+filename1;
	                
					String ext = FilenameUtils.getExtension(filename);
					

					  if(ext.equalsIgnoreCase("pdf"))
						{	
						  	FileCopyUtils.copy(mpf.getBytes(), new FileOutputStream(temppath));
						    
						    PdfReader readernewFile = new PdfReader(temppath);
							Integer newPageCount =readernewFile.getNumberOfPages();
							readernewFile.close();
							stu.setStu_no_of_pages(newPageCount);
							stu.setStu_cr_date(new Date());
							stu.setStu_rec_status(1);
							stu.setStu_rcd_mid(rcd_id);
							stu.setStu_doc_name(filename1);
							stu.setStu_cr_by(user.getUm_id());
							
					  
						     
						     
						     stu =scrutinyService.sessionTracker(stu);
						     
					       	response.setResponse("TRUE");
					       	response.setModelData(stu);

						}
						 else 
						 {
							errorList.add(" Please Upload PDF file...!");
							response.setResponse("FALSE");
						 }	
				}
					catch (IOException e) {
					e.printStackTrace();
				}
			 			
		 }
		  
				//response.setDataMapList(error);
				response.setDataList(errorList);
				if(response != null)
				{
					jsonData = cm.convert_to_json(response);
				}

		
		return jsonData;

	}
	
	// save sms log history  
	//create by Afnan
	public  void smsLogHistory(String advmob, Long umid, Long rcdAppCav_mid, String type, String text, String ipaddress )
	{
		 SmsLog smslog = new SmsLog();
		 smslog.setSl_mobile_no(advmob);
		 smslog.setSl_um_mid(umid);
		 smslog.setSl_rcd_app_cav_mid(rcdAppCav_mid);
		 smslog.setSl_type(type);
		 smslog.setSl_text(text);
		 smslog.setSl_cr_date(new Date());
		 smslog.setSl_ip_address(ipaddress);
		 smslog.setSl_status(1);
		 userService.saveSMSlog(smslog);
	}	
	
	// update Caveat stage  
	//create by Afnan
	public  void updateCaveatStage(Long cav_id, Long cavStage,Long um_id)
	{
		CaveatStage cs = new CaveatStage();
		cs.setCs_cav_mid(cav_id);
		cs.setCs_stage_lid(cavStage);
		cs.setCs_cr_by(um_id);
		cs.setCs_cr_date(new Date());
		caveatService.saveCaveatStage(cs);	
	}	
	
	// update Application stage  
	//create by Afnan
	public  CaseFileStage updateCaseRegisteredStage(Long rcd_id, Long caseStage,Long um_id)
	{
		CaseFileStage registerCase= new CaseFileStage();
		registerCase.setRcs_rcd_mid(rcd_id);
		registerCase.setRcs_stage_lid(caseStage);
		registerCase.setRcs_cr_by(um_id);
		registerCase.setRcs_cr_date(new Date());
		registerCase =caseFileStageService.save(registerCase);
		return registerCase;
		
	}	
	// update Application stage  
	// create by Afnan
	public  void updateApplicationStage(Long ap_id, Long appStage,Long um_id)
	{
			ApplicationStage applicationStage = new ApplicationStage();
			applicationStage.setAs_ap_mid(ap_id);
			applicationStage.setAs_stage_lid(appStage);
			applicationStage.setAs_cr_by(um_id);
			applicationStage.setAs_cr_date(new Date());
			applicationService.saveApplicationStage(applicationStage);
	}
	
	@RequestMapping(value = "/caveat/{id}", method = RequestMethod.GET)
	public String caveatView(Model model, @PathVariable Integer id) {
		
		Caveat caveat =null;
		Long caveatid =Long.valueOf(id);
		caveat= caveatService.getByPk(caveatid);
		String doc_name = "a";
		
		ActionResponse<IndexField> response = new ActionResponse<IndexField>();

		Lookup lookUp = lookupService.getLookUpObject("CAVEAT_PATH");
		String draft_path = lookUp.getLk_longname();
		
		model.addAttribute("document_name",caveat.getCav_draft_no());
		doc_name =caveat.getCav_draft_no() +".pdf";

		File source = new File(draft_path + File.separator + doc_name);
		String uploadPath = context.getRealPath("");

		doc_name = "cav_" + doc_name;
		File dest = new File(uploadPath + "/uploads/" + doc_name);

		try {
			FileUtils.copyFile(source, dest);
			response.setResponse("TRUE");
			response.setData(doc_name);
		} catch (IOException e) {
			e.printStackTrace();
			response.setResponse("FALSE");
		}
		
	
		model.addAttribute("caseId", id);
		return "/scrutiny/caveatView";
	}

	//previous code
	/*@RequestMapping(value = "/case/{id}", method = RequestMethod.GET)
	public String caseView(Model model, @PathVariable Integer id) {

		model.addAttribute("caseId", id);
		return "/scrutiny/caseView";
	}*/
	
	
	// new code for for viewing case 
	@RequestMapping(value = "/defectRemoval/{id}", method = RequestMethod.GET)
	public String defectRemoval(Model model, @PathVariable Integer id, HttpSession session) {
		
		String doc_name = "a";//request.getParameter("pu_document_name");
		
		User u = (User) session.getAttribute("USER");
		User sper=userService.getByuserid(u.getUm_supervisor_id());
		u.setSupervisorDetails(sper);
		
		
		RegisteredCaseDetails rcd =null;
		Long caseid =Long.valueOf(id);
		rcd = caseFileService.getRegisterCase(caseid);
		
		CaseFileDetail cfd=caseFileService.getCaseFile(rcd.getRcd_ct_id(), rcd.getRcd_case_no().toString(), rcd.getRcd_case_year());
		
		DefectRemovalByOrder dpr=caseFileService.getDefectRemoval(cfd.getFd_id());
		
		
		
		model.addAttribute("document_name",dpr.getDrp_id());
		doc_name =dpr.getDrp_id() +".pdf";
		
		Lookup lookUp = lookupService.getLookUpObject("REPOPATH");
		String draft_path = lookUp.getLk_longname()+"/defectRemovalByOrder";

		File source = new File(draft_path + File.separator + doc_name);
		String uploadPath = context.getRealPath("");

		doc_name = "case_" + doc_name;
		File dest = new File(uploadPath + "/uploads/" + doc_name);

		try {
			FileUtils.copyFile(source, dest);
		} catch (IOException e) {
			e.printStackTrace();
		}
		
		model.addAttribute("caseId", id);
		return "/scrutiny/defectRemovalOrderView";
	}
	
	// new code for for viewing case 
	@RequestMapping(value = "/case/{id}", method = RequestMethod.GET)
	public String caseView(Model model, @PathVariable Integer id, HttpSession session) {
		
		String doc_name = "a";//request.getParameter("pu_document_name");
		
		User u = (User) session.getAttribute("USER");
		User sper=userService.getByuserid(u.getUm_supervisor_id());
		u.setSupervisorDetails(sper);
		
		
		RegisteredCaseDetails rcd =null;
		Long caseid =Long.valueOf(id);
		rcd = caseFileService.getRegisterCase(caseid);
		
		
		
		model.addAttribute("document_name",rcd.getRcd_draft_no());
		doc_name =rcd.getRcd_draft_no() +".pdf";
		
		Lookup lookUp = lookupService.getLookUpObject("DRAFT_PATH");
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
		
		model.addAttribute("caseId", id);
		return "/scrutiny/caseView";
	}
	
	// created by Afnan  
		@RequestMapping(value = "/reStempCaseView/{id}", method = RequestMethod.GET)
		public String reStempCaseView(Model model, @PathVariable Integer id)
		{
			String doc_name = null;
			ActionResponse<IndexField> response = new ActionResponse<IndexField>();
			Application application =null;
			Long l =Long.valueOf(id);
			application =applicationService.getByPk(l);
			doc_name =application.getAp_draft_no() +".pdf";
			Lookup lookUp = lookupService.getLookUpObject("APPLICATION_PATH");
			String draft_path = lookUp.getLk_longname();
			
			File source = new File(draft_path + File.separator + doc_name);
			String uploadPath = context.getRealPath("");
			doc_name = "appl_" + doc_name;
			File dest = new File(uploadPath + "/uploads/" + doc_name);
			try {
				FileUtils.copyFile(source, dest);
				response.setResponse("TRUE");
				response.setData(doc_name);
			} catch (IOException e) {
				e.printStackTrace();
				response.setResponse("FALSE");
			}
			model.addAttribute("document_name",application.getAp_draft_no());
			model.addAttribute("caseId", id);
			
			return "/scrutiny/reStempCaseView";
		}

	@RequestMapping(value = "/application/{id}", method = RequestMethod.GET)
	public String applicationView(Model model, @PathVariable Integer id) 
	{
		String doc_name = null;
		ActionResponse<IndexField> response = new ActionResponse<IndexField>();
		Application a =null;
		Long l =Long.valueOf(id);
		a =applicationService.getByPk(l);
		doc_name =a.getAp_draft_no() +".pdf";
		Lookup lookUp = lookupService.getLookUpObject("APPLICATION_PATH");
		String draft_path = lookUp.getLk_longname();
		
		File source = new File(draft_path + File.separator + doc_name);
		String uploadPath = context.getRealPath("");
		doc_name = "appl_" + doc_name;
		File dest = new File(uploadPath + "/uploads/" + doc_name);
		try {
			FileUtils.copyFile(source, dest);
			response.setResponse("TRUE");
			response.setData(doc_name);
		} catch (IOException e) {
			e.printStackTrace();
			response.setResponse("FALSE");
		}
		model.addAttribute("document_name",a.getAp_draft_no());
		model.addAttribute("caseId", id);
		
		return "/scrutiny/applicationView";
	}

	@RequestMapping(value = "/bsapplication/{id}", method = RequestMethod.GET)
	public String bsapplicationView(Model model, @PathVariable Integer id) {
		
		String doc_name = null;
		ActionResponse<IndexField> response = new ActionResponse<IndexField>();
		Application application =null;
		Long l =Long.valueOf(id);
		application =applicationService.getByPk(l);
		doc_name =application.getAp_draft_no() +".pdf";
		Lookup lookUp = lookupService.getLookUpObject("APPLICATION_PATH");
		String draft_path = lookUp.getLk_longname();

		File source = new File(draft_path + File.separator + doc_name);
		String uploadPath = context.getRealPath("");
		doc_name = "appl_" + doc_name;
		File dest = new File(uploadPath + "/uploads/" + doc_name);
		try {
			FileUtils.copyFile(source, dest);
			response.setResponse("TRUE");
			response.setData(doc_name);
		} catch (IOException e) {
			e.printStackTrace();
			response.setResponse("FALSE");
		}
		model.addAttribute("document_name",application.getAp_draft_no());
		model.addAttribute("caseId", id);
		
		return "/scrutiny/bsapplicationView";
	}

	@RequestMapping(value = "/registar/{id}", method = RequestMethod.GET)
	public String registarApplicationView(Model model, @PathVariable Integer id) {

		model.addAttribute("caseId", id);
		return "/scrutiny/registarApplicationView";
	}

	@RequestMapping(value = "/copyFile", method = RequestMethod.GET)
	@ResponseBody
	public String copyFiles(HttpServletRequest request) {
		
		String jsonData = null;
		String doc_name = request.getParameter("pu_document_name");
		ActionResponse<IndexField> response = new ActionResponse<IndexField>();
		Lookup lookUp = lookupService.getLookUpObject("DRAFT_PATH");
		String draft_path = lookUp.getLk_longname();
		File source = new File(draft_path + File.separator + doc_name);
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
		}
		jsonData = cm.convert_to_json(response);
		return jsonData;
	}
	
	@RequestMapping(value = "/copySessionTracker", method = RequestMethod.GET)
	@ResponseBody
	public String copySessionTracker(HttpServletRequest request) {
		
		String jsonData = null;
		String doc_name = request.getParameter("pu_document_name");
		ActionResponse<IndexField> response = new ActionResponse<IndexField>();
		List<Lookup> lookupForRaw = lookupService.getAll("REPOPATH");
		 String draft_path =lookupForRaw.get(0).getLk_longname()+File.separator+"sessiontracker";	
		File source = new File(draft_path + File.separator + doc_name);
		String uploadPath = context.getRealPath("");
		doc_name = "st_" + doc_name;
		File dest = new File(uploadPath + "/uploads/" + doc_name);
		
		try {
			FileUtils.copyFile(source, dest);
			response.setResponse("TRUE");
			response.setData(doc_name);
		} catch (IOException e) {
			e.printStackTrace();
			response.setResponse("FALSE");
		}
		jsonData = cm.convert_to_json(response);
		return jsonData;
	}
	
	@RequestMapping(value = "/copyCriminalDetail", method = RequestMethod.GET)
	@ResponseBody
	public String copyCriminalDetail(HttpServletRequest request) {
		
		String jsonData = null;
		String doc_name = request.getParameter("pu_document_name");
		ActionResponse<IndexField> response = new ActionResponse<IndexField>();
		List<Lookup> lookupForRaw = lookupService.getAll("REPOPATH");
		 String draft_path =lookupForRaw.get(0).getLk_longname()+File.separator+"criminaldetail";	
		File source = new File(draft_path + File.separator + doc_name);
		String uploadPath = context.getRealPath("");
		doc_name = "cr_" + doc_name;
		File dest = new File(uploadPath + "/uploads/" + doc_name);
		
		try {
			FileUtils.copyFile(source, dest);
			response.setResponse("TRUE");
			response.setData(doc_name);
		} catch (IOException e) {
			e.printStackTrace();
			response.setResponse("FALSE");
		}
		jsonData = cm.convert_to_json(response);
		return jsonData;
	}

	@RequestMapping(value = "/copyCaveatFile", method = RequestMethod.GET)
	@ResponseBody
	public String copyCaveatFile(HttpServletRequest request) {
		
		String jsonData = null;
		String doc_name = request.getParameter("cd_document_name");
		ActionResponse<IndexField> response = new ActionResponse<IndexField>();
		Lookup lookUp = lookupService.getLookUpObject("CAVEAT_PATH");
		String draft_path = lookUp.getLk_longname();
		
		File source = new File(draft_path + File.separator + doc_name);
		String uploadPath = context.getRealPath("");

		doc_name = "cav_" + doc_name;
		File dest = new File(uploadPath + "/uploads/" + doc_name);
		
		try {
			FileUtils.copyFile(source, dest);
			response.setResponse("TRUE");
			response.setData(doc_name);
		} catch (IOException e) {
			e.printStackTrace();
			response.setResponse("FALSE");
		}
		jsonData = cm.convert_to_json(response);
		return jsonData;
	}

	@RequestMapping(value = "/copyApplicationFile", method = RequestMethod.GET)
	@ResponseBody
	public String copyApplicationFile(HttpServletRequest request) {
		
		String jsonData = null;
		String doc_name = request.getParameter("au_document_name");
		ActionResponse<IndexField> response = new ActionResponse<IndexField>();
		Lookup lookUp = lookupService.getLookUpObject("APPLICATION_PATH");
		String draft_path = lookUp.getLk_longname();

		File source = new File(draft_path + File.separator + doc_name);
		String uploadPath = context.getRealPath("");
		doc_name = "appl_" + doc_name;
		File dest = new File(uploadPath + "/uploads/" + doc_name);

		try {
			FileUtils.copyFile(source, dest);
			response.setResponse("TRUE");
			response.setData(doc_name);
		} catch (IOException e) {
			e.printStackTrace();
			response.setResponse("FALSE");
		}
		jsonData = cm.convert_to_json(response);
		return jsonData;
	}

	@RequestMapping(value = "/getCheckList", method = RequestMethod.GET)
	@ResponseBody
	public String getCheckList(HttpServletRequest request) {
		String jsonData = null;
		String type = request.getParameter("type");
		ActionResponse<CheckList> response = new ActionResponse<CheckList>();
		List<CheckList> cl = scrutinyService.getCheckList(type);
		response.setResponse("TRUE");
		if (response != null) 
		{
			response.setModelList(cl);
			jsonData = cm.convert_to_json(response);

		}
		return jsonData;
	}

	@RequestMapping(value = "/getBSCheckList", method = RequestMethod.GET)
	@ResponseBody
	public String getBSCheckList(HttpServletRequest request) {
		String jsonData = null;
		String type = request.getParameter("type");
		ActionResponse<CheckList> response = new ActionResponse<CheckList>();
		List<CheckList> cl = scrutinyService.getCheckList(type);
		response.setResponse("TRUE");
		if (response != null) 
		{
			response.setModelList(cl);
			jsonData = cm.convert_to_json(response);
		}
		return jsonData;
	}
	
	@RequestMapping(value = "/assign_case_file", method = RequestMethod.POST, consumes = { "application/xml","application/json" })
	public @ResponseBody String assignCaseFile(@RequestBody RegisteredCaseDetails rcdetails, HttpServletRequest request, HttpSession session) 
	{
		String jsonData = null;
		User u = (User) session.getAttribute("USER");
		ActionResponse<RegisteredCaseDetails> response = new ActionResponse<RegisteredCaseDetails>();
		RegisteredCaseDetails rcd = caseFileService.getRegisterCase(rcdetails.getRcd_id());
		CaseFileStage cfs =null;
		if(rcd.getRcd_stage_lid()==1000036L) {
		rcd.setRcd_assign_to(rcdetails.getRcd_assign_to());
		rcd.setRcd_supervisor_stamp(u.getUm_id());
		rcd.setRcd_stage_lid(1000065L);
		caseFileService.saveCaseDetails(rcd);
		cfs =updateCaseRegisteredStage(rcd.getRcd_id(), 1000065L, u.getUm_id());
		response.setResponse("SUBMIT");
		response.setData("File Moved to reporting");
		}
		else {
			response.setResponse("ALREADY");
			response.setData("Already Assigned");
		}
		jsonData = cm.convert_to_json(response);
		return jsonData;
		
	}
	
	@RequestMapping(value = "/delete_checklist", method = RequestMethod.POST, consumes = { "application/xml","application/json" })
	public @ResponseBody String deleteChecklist(@RequestBody CaseCheckListMapping caseCheckListMapping, HttpServletRequest request, HttpSession session) {
		User u = (User) session.getAttribute("USER");
		String jsonData = null;
		caseCheckListMapping.setCm_rec_status(2);
		caseCheckListMapping.setCm_cr_by(u.getUm_id());
		scrutinyService.saveCheckList(caseCheckListMapping);
		ActionResponse<CaseCheckListMapping> response = new ActionResponse<CaseCheckListMapping>();
		response.setResponse("Delete");
		response.setData("Remark deleted");
		jsonData = cm.convert_to_json(response);
		return jsonData;
		
	}
	
	@RequestMapping(value = "/submit_case_file_report", method = RequestMethod.POST, consumes = { "application/xml","application/json" })
	public @ResponseBody String submitCaseFileReRport(@RequestBody RegisteredCaseDetails rcdetails, HttpServletRequest request, HttpSession session) 
	{
		User u = (User) session.getAttribute("USER");
		String jsonData = null;
		
		CaseFileStage cfs =null;
		ActionResponse<RegisteredCaseDetails> response = new ActionResponse<RegisteredCaseDetails>();
		RegisteredCaseDetails rcd = caseFileService.getRegisterCase(rcdetails.getRcd_id());		
		
		// save stamp reporter data
		
		List<CaseFileStage> cfsPrev =caseFileStageService.getByStage(rcd.getRcd_id(), 1000066L);
		
	
		
			rcd.setRcd_remark(rcdetails.getRcd_remark());			
			rcd.setRcd_assign_to(cfsPrev.get(0).getRcs_cr_by());
			rcd.setRcd_stage_lid(1000067L);
			caseFileService.saveCaseDetails(rcd);
			cfs =updateCaseRegisteredStage(rcd.getRcd_id(), 1000067L, u.getUm_id());
			response.setResponse("Correction");
			response.setData("File Sent to user for correction");
		
			
		
		jsonData = cm.convert_to_json(response);
		return jsonData;
	}
	
	@RequestMapping(value = "/submit_case_file_super", method = RequestMethod.POST, consumes = { "application/xml","application/json" })
	public @ResponseBody String submitCaseFileSuper(@RequestBody RegisteredCaseDetails rcdetails, HttpServletRequest request, HttpSession session) 
	{
		
		String defectTmpId =" ";
		User u = (User) session.getAttribute("USER");
		String jsonData = null;
		String smsresponse="";
		CaseFileStage cfs =null;
		InetAddress ip;
		 String hostname;
		 String extraLko ="";
		 String url=null;
		ActionResponse<RegisteredCaseDetails> response = new ActionResponse<RegisteredCaseDetails>();
		RegisteredCaseDetails rcd = caseFileService.getRegisterCase(rcdetails.getRcd_id());		
		boolean checkStatus =false;
		// save stamp reporter data
		StampReporterData srd = caseFileService.getStampReporterData(rcdetails.getRcd_id());
		srd.setSrd_cr_date(new Date());
		srd = scrutinyService.saveStampReporterData(srd);
		List<CaseFileStage> cfsPrev =caseFileStageService.getByStage(rcd.getRcd_id(), 1000066L);
		Caveat caveat =null;
		List<CaseCheckListMapping> caseDefectCheckList =scrutinyService.getCaseCheckList(rcd.getRcd_id());
		
		 SimpleDateFormat sdf=new SimpleDateFormat("dd-MM-yyyy HH:mm:ss");
		
		
		
	/*	if (rcdetails.getCheckList().isEmpty()) 
		{
			rcd.setRcd_assign_to(rcd.getRcd_cr_by());
			rcd.setRcd_stage_lid(1000042L);
			caseFileService.saveCaseDetails(rcd);
			updateCaseRegisteredStage(rcd.getRcd_id(), 1000042L, u.getUm_id());
			response.setResponse("SUBMIT");
		} */
		
		
		// this else codition for case defect
		//condition chnage for direct send file to reporting done
		/*if(caseDefectCheckList.size()>0 )*/
		boolean status=false;
		for(CaseCheckListMapping defect :caseDefectCheckList)
		{
			/*if(defect.getCm_checklist_id()==139L || defect.getCm_checklist_id()==140L) {*/
			if(caseDefectCheckList.size()!=0 ) {
				status=true;
			}
			defect.setCm_cr_date(new Date());
			scrutinyService.saveCheckList(defect);
		}
		
		/*if(!status && caseDefectCheckList!=null) {*/
		
		if(false) {
			
		        try {
		            ip = InetAddress.getLocalHost();
		            hostname = ip.getHostAddress();
		            System.out.println("Your current IP address : " + ip);
		            System.out.println("Your current Hostname : " + hostname);
		            
		            if(hostname.equals("172.16.0.6")) {
		            defectTmpId ="1107160762863085549";
		            }
		            else if(hostname.equals("127.0.0.1")) {
			            defectTmpId ="1107160794023664104";
			            extraLko="-Lko. Bench ";
			            }
		            else {
		            	System.out.println("In Local");
		            	defectTmpId ="1107160762863085549";
		            }
		 
		        } catch (UnknownHostException e) {
		 
		            e.printStackTrace();
		        }
		        
		        User user= userService.getUserDetail(rcd.getRcd_cr_by());
				String advMob =user.getUm_mobile();
				if(advMob!=null)
				 {
					 String otherDefect=" ";
					 
					 if(caseDefectCheckList!=null)
					 {
						 otherDefect="To view the defect(s) please visit to eFiling portal ";
					 }
					 Lookup urlLookup=lookupService.getLookUpObject("SMS_URL");
					 String sms_url=urlLookup.getLk_longname();
					 String caseDraft_No =rcd.getRcd_draft_no();
					/* String smstext="Your Case Draft_No "+caseDraft_No+" has defect(s): "+caseDefectCheckList.get(0).getChecklist().getName()+"  "+otherDefect+extraLko;*/
					 
					 String smstext="Your case having Draft No. "+caseDraft_No+" has some defect(s). To view the defect(s) please login to eFiling portal. " +extraLko;
							 
					 
					
					 
					/* String smstext="Your Case/Appl./Caveat Draft_No "+caseDraft_No+" has defect(s): "+caseDefectCheckList.get(0).getChecklist().getName()+"  "+otherDefect
					 +" Please visit to eFiling portal.";*/
					 
					 try {
						 
						 // mgs not sent hard coded for testing  
						 	//smsresponse ="1";
						 
						 // defect mgs sent to advocate no
						 
					String remote =	 request.getRemoteAddr();
					if(remote.equals("0:0:0:0:0:0:0:1")) 
					{
						System.out.println("conditionnnnnnnnnnnn trueeeeeeeeeeeeeeee"+remote);
						// smsresponse =cm.sendSMS(sms_url, advMob, smstext);
						smsresponse =cm.sendSMS(sms_url, advMob, smstext,"1107161277775673288");
						 if(smsresponse.equals("1"))
						 {
							 smsLogHistory(advMob, user.getUm_id(), rcd.getRcd_id(),"C" ,smstext, request.getRemoteAddr());
						 }
						 
					}
					else {
						System.out.println("conditionnnnnnnnnnnn flaseeeee"+remote);
						smsresponse =cm.sendSMS(sms_url, advMob, smstext,"1107161277775673288");
						 if(smsresponse.equals("1"))
						 {
							 smsLogHistory(advMob, user.getUm_id(), rcd.getRcd_id(),"C" ,smstext, request.getRemoteAddr());
						 }
						 
					}
					 }catch (Exception e) {
						e.printStackTrace();
					}
		}
		}
		
			if(status)
		{
			rcd.setRcd_remark(null);
			rcd.setRcd_assign_to(rcd.getRcd_cr_by());
			rcd.setRcd_stage_lid(1000041L);
			caseFileService.saveCaseDetails(rcd);
			
			
		        try {
		            ip = InetAddress.getLocalHost();
		            hostname = ip.getHostAddress();
		            System.out.println("Your current IP address : " + ip);
		            System.out.println("Your current Hostname : " + hostname);
		            
		            if(hostname.equals("172.16.0.6")) {
		            /*defectTmpId ="1107160762863085549";*/
		            	
		            	/*Previous template id*/
		            	/*defectTmpId ="1107162859716955188";*/
		            	defectTmpId ="1107166523235966630";
		            }
		            else if(hostname.equals("127.0.0.1")) {
		            	/*Previous template id*/
		            	/*defectTmpId ="1107162859716955188";*/
		            	defectTmpId ="1107166523235966630";
		            	/*defectTmpId ="1107160762863085549";*/
			            //extraLko="-Lko. Bench ";
			            }
		            else {
		            	System.out.println("In Local");
		            	/*defectTmpId ="1107162859716955188";*/
		            	defectTmpId ="1107166523235966630";
		            }
		 
		        } catch (UnknownHostException e) {
		 
		            e.printStackTrace();
		        }
			
			User user1= userService.getUserDetail(rcd.getRcd_cr_by());
			String advMob1 =user1.getUm_mobile();
			if(advMob1!=null)
			 {
				 String otherDefect=" ";
				 
				 if(caseDefectCheckList !=null)
				 {
					 otherDefect=" and others (if any). Please visit to eFiling portal ";
				 }
				 
				// s.substring(0, Math.min(s.length(), n))
				 Lookup urlLookup=lookupService.getLookUpObject("SMS_URL");
				 String sms_url=urlLookup.getLk_longname();
				 /*String text=caseDefectCheckList.get(0).getChecklist().getName();
				 if(text.length()>=30) {
					 text=text.substring(0, 27);
				 }
				 text=text+"...  "+otherDefect+extraLko;*/
				 
				 String text=caseDefectCheckList.get(0).getChecklist().getC_id().toString();
				 if(caseDefectCheckList.size()>1) {
				 for(CaseCheckListMapping cm :caseDefectCheckList) {
					 
					 text+=","+cm.getChecklist().getC_id().toString();
					 }
				 }
				 
				 String caseDraft_No =rcd.getRcd_diary_no();
				 CaseFileStage cfs1=scrutinyService.getSumbitTime(rcd.getRcd_id());
				/* String smstext="Your Case Diary_No "+rcd.getRcd_diary_no()+" has defect(s): "+text+"  ";*/
				 
				 String smstext="Your e-Filed Case Diary No. "+rcd.getRcd_diary_no()+"  submitted on "+sdf.format(cfs1.getRcs_cr_date())
				 		+ "has defect(s) No. "+(text.length()>27 ?text.substring(0,27) :text)+".  Details of defect(s) are available on AHC website. -AHC";
				 
				
				
				 
				 try {
					 
				String remote =	 request.getRemoteAddr();
				if(remote.equals("0:0:0:0:0:0:0:1")) 
				{
					System.out.println("conditionnnnnnnnnnnn trueeeeeeeeeeeeeeee"+remote);
					 smsresponse =cm.sendSMS(sms_url, advMob1, smstext,defectTmpId);
					 if(smsresponse.equals("1"))
					 {
						 smsLogHistory(advMob1, user1.getUm_id(), rcd.getRcd_id(),"C" ,smstext, request.getRemoteAddr());
					 }
					 
				}
				else {
					System.out.println("conditionnnnnnnnnnnn flaseeeee"+remote);
					 smsresponse =cm.sendSMS(sms_url, advMob1, smstext,defectTmpId);
					 if(smsresponse.equals("1"))
					 {
						 smsLogHistory(advMob1, user1.getUm_id(), rcd.getRcd_id(),"C" ,smstext, request.getRemoteAddr());
					 }
					 
				}
				 }catch (Exception e) {
					e.printStackTrace();
				}
				
			 }
			if(checkStatus) {
				cfs.setRcs_stage_lid(1000041l);
				
				scrutinyService.updateRegisterCaseStage(cfs);
			
			}
			else {
			updateCaseRegisteredStage(rcd.getRcd_id(), 1000041L, u.getUm_id());
			}
			response.setResponse("REJECT");
		}
		else {
			
			PetitionerDetails pt=caseFileService.getFirstPetitioner(rcd.getRcd_id());
			rcd.setRcd_remark(null); 
			rcd.setRcd_assign_to(rcd.getRcd_cr_by());
			rcd.setRcd_stage_lid(1000042L);
			caseFileService.saveCaseDetails(rcd);
			cfs =updateCaseRegisteredStage(rcd.getRcd_id(), 1000042L, u.getUm_id());
			response.setResponse("SUBMIT");
			response.setData("File Submited for Case no generation and Data Send To CIS");
			
			 try {
		            ip = InetAddress.getLocalHost();
		            hostname = ip.getHostAddress();
		            System.out.println("Your current IP address : " + ip);
		            System.out.println("Your current Hostname : " + hostname);
		            
		            if(hostname.equals("172.16.0.6")) {
		            /*defectTmpId ="1107160762863085549";*/
		            	defectTmpId ="1107163479519459714";
		            }
		            else if(hostname.equals("127.0.0.1")) {
		            	defectTmpId ="1107163479519459714";
		            	/*defectTmpId ="1107160762863085549";*/
			            //extraLko="-Lko. Bench ";
			            }
		            else {
		            	System.out.println("In Local");
		            	defectTmpId ="1107163479519459714";
		            }
		 
		        } catch (UnknownHostException e) {
		 
		            e.printStackTrace();
		        }
			
			User user1= userService.getUserDetail(rcd.getRcd_cr_by());
			String advMob1 =user1.getUm_mobile();
			if(advMob1!=null)
			 {
				 String otherDefect=" ";
				 
				 if(caseDefectCheckList !=null)
				 {
					 otherDefect=" and others (if any). Please visit to eFiling portal ";
				 }
				 
				// s.substring(0, Math.min(s.length(), n))
				 Lookup urlLookup=lookupService.getLookUpObject("SMS_URL");
				 String sms_url=urlLookup.getLk_longname();
				/* String text=caseDefectCheckList.get(0).getChecklist().getName();
				 if(text.length()>=30) {
					 text=text.substring(0, 27);
				 }
				 text=text+"...  "+otherDefect+extraLko;*/
				// String caseDraft_No =rcd.getRcd_diary_no();
				 
				 CaseFileStage cfs1=scrutinyService.getSumbitTime(rcd.getRcd_id());
				
					String currentDate=sdf.format(cfs1.getRcs_cr_date());
				 
				 String smstext=rcd.getCaseType().getCt_label()+" Diary no. "+rcd.getRcd_diary_no()+", filed on "+sdf.format(cfs1.getRcs_cr_date())+", First Party Name - "+(pt.getPt_name().length() >=30 ? pt.getPt_name().substring(0,27) :pt.getPt_name())+", "
				 		+ "reported clear and file is being forwarded to Fresh Filing Section";
				 
				 smstext=smstext.replace("&", "and");
				 
				 
			
				 
				 try {
					 
				String remote =	 request.getRemoteAddr();
				if(remote.equals("0:0:0:0:0:0:0:1")) 
				{
					System.out.println("conditionnnnnnnnnnnn trueeeeeeeeeeeeeeee"+remote);
					 smsresponse =cm.sendSMS(sms_url, advMob1, smstext,defectTmpId);
					 if(smsresponse.equals("1"))
					 {
						 smsLogHistory(advMob1, user1.getUm_id(), rcd.getRcd_id(),"C" ,smstext, request.getRemoteAddr());
					 }
					 
				}
				else {
					System.out.println("conditionnnnnnnnnnnn flaseeeee"+remote);
					 smsresponse =cm.sendSMS(sms_url, advMob1, smstext,defectTmpId);
					 if(smsresponse.equals("1"))
					 {
						 smsLogHistory(advMob1, user1.getUm_id(), rcd.getRcd_id(),"C" ,smstext, request.getRemoteAddr());
					 }
					 
				}
				 }catch (Exception e) {
					e.printStackTrace();
				}
				  // RegisteredCaseDetails cisRcd=sendCaseToCis(rcd);
			 }
			
			    
	    // RegisteredCaseDetails cisRcd=sendCaseToCis(rcd);
			
		}
		jsonData = cm.convert_to_json(response);
		return jsonData;
	}
	
	public RegisteredCaseDetails sendCaseToCis(RegisteredCaseDetails registerCaseDetails) {
		String jsonData = null;
		ActionResponse<RegisteredCaseDetails> response = new ActionResponse<RegisteredCaseDetails>();
		
		
		RegisteredCaseDetails rcd = caseFileService.getByDiaryNo(registerCaseDetails.getRcd_diary_no());
		
		
		SimpleDateFormat tmp = new SimpleDateFormat("yyyy-MM-dd");
		
RegisteredCaseDetails rcd1=caseFileService.getByDiaryNo(registerCaseDetails.getRcd_diary_no());
		
		
		
		StampReporterData srd =caseFileService.getStampReporterData(rcd1.getRcd_id());
		
		rcd.setStampReporterData(srd);
		
		
			
			PetitionerDetails pt =caseFileService.getFirstPetitioner(rcd.getRcd_id());
			if(pt.getPt_age()==null || pt.getPt_age()==0) {
				pt.setPt_age(18);
			}
			pt.setPt_s_id(34L);
			
			rcd.setPetitionerDetails(pt);
			
			RespondentDetails rd =caseFileService.getFirstRespondent(rcd.getRcd_id());
			rd.setRt_s_id(34L);
			rcd.setRespondentDetails(rd);
			
			//StampReporterData srd =caseFileService.getStampReporterData(rcd.getRcd_id());
			
			List<CrimeDetails> cd =caseFileService.getCrimeDetails(rcd.getRcd_id());
			CourtFee cf =caseFileService.getEcourtFee(rcd.getRcd_id());
			cf.setCfDate(tmp.format(cf.getCf_date()));
			rcd.setCourtFee(cf);
			
			List<PetitionerDetails> ptList =caseFileService.getPetitionerForCis(rcd.getRcd_id());
			
			if(ptList.size()>0) {
				for(PetitionerDetails pt1 :ptList) {
					if(pt1.getPt_age()==null || pt1.getPt_age()==0)
					{
					   pt1.setPt_age(18);
					}
					
					if(pt1.getPt_address()==null )
					{
					   pt1.setPt_address("NA");
					}
					pt1.setPt_s_id(34L);
				}
				rcd.setPtList(ptList);
			}
			
			
			List<RespondentDetails> rdList =caseFileService.getRespondentForCis(rcd.getRcd_id());
			
			if(rdList.size()>0) {
				for(RespondentDetails rt :rdList) {
					rt.setRt_s_id(34L);
				}
				rcd.setRtList(rdList);
			}
			
			
			
		     
		     List<ActDetails> adList =caseFileService.getActDetails(rcd.getRcd_id());
		     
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
		 
		 
		 /*MultiValueMap<String, String> map= new LinkedMultiValueMap<String, String>();
		 map.add("email", "first.last@example.com");

		 HttpEntity<MultiValueMap<String, String>> request1 = new HttpEntity<MultiValueMap<String, String>>(map, headers);*/


		 HttpEntity<RegisteredCaseDetails> request1 = new HttpEntity<>(rcd, headers);
		 
		// String jsonData1 = globalfunction.convert_to_json(rcd);
		 
		 System.out.println("jsonData1");
		 //System.out.println(jsonData1);
		 
		 String result=null;
		 String url="http://192.168.0.36:8080/EfilingCisIntegration/Register";
		/* String url="http://localhost:8080/EfilingCisIntegration/Register";*/
		/* ResponseEntity<CaveatApi> cavRes=null;*/
		/* ResponseEntity<String> Res=null;*/
		 ResponseEntity<String> Res=null;
	/*	 try {
		Res=restTemp.postForEntity(url, request1, String.class);
		String mv=Res.getBody();
		//String res=Res.getBody();
		ObjectMapper ob=new ObjectMapper();
		//caveatApi=ob.readValue(res, CaveatApi.class);
		 }
		 catch (Exception e) {
			result="api fail";
		}*/
		 
		 result="api fail";
			//send to api
			if(result!="api fail") {
				rcd.setRcd_send_to_cis(true);
				response.setResponse("SUBMIT");
				response.setData("Case Details Send to Cis");
				caseFileService.saveCaseDetails(rcd);
			}
			else {
				response.setResponse("Fails");
				response.setData("Fails to send proper deatls to CIS");
			}
			
		
			//cfs =updateCaseRegisteredStage(rcd.getRcd_id(), 1000042L, u.getUm_id());
			

		
	
		
		List<RegisteredCaseDetails> rcdDetails = new ArrayList<RegisteredCaseDetails>();
		ActionResponse<RegisteredCaseDetails> rcdResponse = new ActionResponse<RegisteredCaseDetails>();
		rcdResponse.setData(rcd);
		rcdDetails.add(rcd);
		
		
			/*response.setResponse("TRUE");
			response.setModelList(rcdDetails);
			response.setData(rcdResponse);*/
		
		//jsonData = globalfunction.convert_to_json(response);
		return rcd;
		
	}
	
	
	
	@RequestMapping(value = "/submit_defectRemoval_file", method = RequestMethod.POST, consumes = { "application/xml","application/json" })
	public @ResponseBody String submitDefectRemovalFile(@RequestBody RegisteredCaseDetails rcdetails, HttpServletRequest request, HttpSession session) 
	{
		User u = (User) session.getAttribute("USER");
		String jsonData = null;
		String smsresponse="";
		CaseFileStage cfs =null;
		ActionResponse<RegisteredCaseDetails> response = new ActionResponse<RegisteredCaseDetails>();
		RegisteredCaseDetails rcd = caseFileService.getRegisterCase(rcdetails.getRcd_id());
		List<CaseCheckListMapping> mappingold = scrutinyService.getCaseCheckList(rcdetails.getRcd_id());
		
		CaseFileDetail cfd=caseFileService.getCaseFile(rcd.getRcd_ct_id(), rcd.getRcd_case_no().toString(), rcd.getRcd_case_year());
		DefectRemovalByOrder drp=caseFileService.getDefectRemoval(cfd.getFd_id());
		//List<CaseFileStage> cfsPrev =caseFileStageService.getByStage(rcd.getRcd_id(), 1000065L);
		boolean checkStatus =false;
		// save stamp reporter data
		StampReporterData srd = rcdetails.getStampReporterData();
		Caveat caveat =null;
		if (srd != null) 
		{
		srd.setSrd_id(null);
		
		
			
			srd.setSrd_rcd_mid(rcd.getRcd_id());
			srd.setSrd_cr_by(u.getUm_id());
			srd.setSrd_cr_date(new Date());
			if (rcdetails.getCheckList().isEmpty() && srd.getSrd_defective() && srd.getDefective_case_type() != null) 
			{
				rcd.setRcd_ct_id(srd.getDefective_case_type());
			}
			
			if(srd.getSrd_cav_no()!=null && srd.getSrd_cav_year()!=null)
			{
				caveat = caveatService.getRegisterCaveatByNoYear(srd.getSrd_cav_no(), srd.getSrd_cav_year());
				if(caveat!=null)
				{
					checkStatus =true;
					Integer srdCount =scrutinyService.getStampReporterDataMaxSequence(rcd.getRcd_id());
					if(srdCount != null) {
						srdCount++;
						}
						else {
							srdCount =1;
						}
					srd.setSrd_sequence(srdCount);
					srd = scrutinyService.saveStampReporterData(srd);
				//	srd =scrutinyService.getStampReporterDataMaxSequence();
					
					
					
					
					//rcd.setRcd_assign_to(rcd.getRcd_cr_by());
					//rcd.setRcd_assign_to(cfsPrev.get(0).getRcs_cr_by());
					//rcd.setRcd_stage_lid(1000066L);
					
					drp.setDrp_stage_lid(1000078L);					
				
					
					caseFileService.saveDefectRemoval(drp);
					response.setResponse("SUBMIT");
					response.setData("File Submited for Case no generation");
				}
				else
				{
					checkStatus =true;
					Integer srdCount =scrutinyService.getStampReporterDataMaxSequence(rcd.getRcd_id());
					if(srdCount != null) {
						srdCount++;
						}
						else {
							srdCount =1;
						}
					srd.setSrd_sequence(srdCount);
					srd = scrutinyService.saveStampReporterData(srd);
				//	srd =scrutinyService.getStampReporterDataMaxSequence();
					
					
					
					
					//rcd.setRcd_assign_to(rcd.getRcd_cr_by());
					drp.setDrp_stage_lid(1000078L);					
				
					
					caseFileService.saveDefectRemoval(drp);
				
					response.setResponse("SUBMIT");
					response.setData("File Submited for Case no generation");
					//response.setData("Caveat No/Year Not Found...");
				}
				/*else
				{
					response.setData("Caveat No/Year Not Found...");
				}*/
			}
			else
			{
				checkStatus =true;
				Integer srdCount1 =scrutinyService.getStampReporterDataMaxSequence(rcd.getRcd_id());
				if(srdCount1 != null) {
				srdCount1++;
				}
				else {
					srdCount1 =1;
				}
				srd.setSrd_sequence(srdCount1);
				srd = scrutinyService.saveStampReporterData(srd);
				//rcd.setRcd_assign_to(rcd.getRcd_cr_by());
				drp.setDrp_stage_lid(1000078L);					
			
				
				caseFileService.saveDefectRemoval(drp);				
				response.setResponse("SUBMIT");
				response.setData("File Submited");
			}
		}
		

		
		
		// this else codition for case defect
		if(!rcdetails.getCheckList().isEmpty())
		{
			for (CheckList obj : rcdetails.getCheckList()) 
			{
				if (obj.getCheckbox() == true) 
				{
					CaseCheckListMapping cclp = new CaseCheckListMapping();
					cclp.setCm_rcd_mid(rcd.getRcd_id());
					cclp.setCm_checklist_id(obj.getC_id());
					cclp.setCm_cr_by(u.getUm_id());
					cclp.setCm_cr_date(new Date());
					cclp.setCm_rec_status(1);
					cclp.setCm_remark(obj.getC_remark());
					scrutinyService.saveCheckList(cclp);
				}
			}
			
			drp.setDrp_stage_lid(1000078L);					
		
			
			caseFileService.saveDefectRemoval(drp);		
			response.setResponse("SUBMIT");
			response.setData("File Submited");
		}
		jsonData = cm.convert_to_json(response);
		return jsonData;
	}
	
	


	@RequestMapping(value = "/submit_case_file", method = RequestMethod.POST, consumes = { "application/xml","application/json" })
	public @ResponseBody String submitCaseFile(@RequestBody RegisteredCaseDetails rcdetails, HttpServletRequest request, HttpSession session) 
	{
		User u = (User) session.getAttribute("USER");
		String jsonData = null;
		String smsresponse="";
		CaseFileStage cfs =null;
		ActionResponse<RegisteredCaseDetails> response = new ActionResponse<RegisteredCaseDetails>();
		RegisteredCaseDetails rcd = caseFileService.getRegisterCase(rcdetails.getRcd_id());
		List<CaseCheckListMapping> mappingold = scrutinyService.getCaseCheckList(rcdetails.getRcd_id());
		List<CaseFileStage> cfsPrev =caseFileStageService.getByStage(rcd.getRcd_id(), 1000065L);
		boolean checkStatus =false;
		// save stamp reporter data
		StampReporterData srd = rcdetails.getStampReporterData();
		CaseTypeChangeLog caseTypeChangeLog=new CaseTypeChangeLog();
		Caveat caveat =null;
		if (srd != null) 
		{
		srd.setSrd_id(null);
		
		
			
			srd.setSrd_rcd_mid(rcd.getRcd_id());
			srd.setSrd_cr_by(u.getUm_id());
			srd.setSrd_cr_date(new Date());
			if (rcdetails.getCheckList().isEmpty() && srd.getSrd_defective() && srd.getDefective_case_type() != null) 
			{
				rcd.setRcd_ct_id(srd.getDefective_case_type());
			}
			
			if(srd.getSrd_cav_no()!=null && srd.getSrd_cav_year()!=null)
			{
				caveat = caveatService.getRegisterCaveatByNoYear(srd.getSrd_cav_no(), srd.getSrd_cav_year());
				if(caveat!=null)
				{
					checkStatus =true;
					Integer srdCount =scrutinyService.getStampReporterDataMaxSequence(rcd.getRcd_id());
					if(srdCount != null) {
						srdCount++;
						}
						else {
							srdCount =1;
						}
					srd.setSrd_sequence(srdCount);
					srd = scrutinyService.saveStampReporterData(srd);
				//	srd =scrutinyService.getStampReporterDataMaxSequence();
					
					
					
					
					//rcd.setRcd_assign_to(rcd.getRcd_cr_by());
					rcd.setRcd_assign_to(cfsPrev.get(0).getRcs_cr_by());
					rcd.setRcd_stage_lid(1000066L);
					
					if(rcdetails.getRcd_ct_id() != null) {
						if(!rcd.getRcd_ct_id().equals(rcdetails.getRcd_ct_id())) {
							caseTypeChangeLog.setCcl_old_type(rcd.getRcd_ct_id());
							caseTypeChangeLog.setCcl_new_type(rcdetails.getRcd_ct_id());
							caseTypeChangeLog.setCcl_change_by(u.getUm_id());
							caseTypeChangeLog.setCcl_rcd_mid(rcd.getRcd_id());
							scrutinyService.saveCaseTypeChangeLog(caseTypeChangeLog);
							rcd.setRcd_ct_id(rcdetails.getRcd_ct_id());	
						}
						
					}
					
					caseFileService.saveCaseDetails(rcd);
					cfs =updateCaseRegisteredStage(rcd.getRcd_id(), 1000066L, u.getUm_id());
					response.setResponse("SUBMIT");
					response.setData("File Submited for Case no generation");
				}
				else
				{
					checkStatus =true;
					Integer srdCount =scrutinyService.getStampReporterDataMaxSequence(rcd.getRcd_id());
					if(srdCount != null) {
						srdCount++;
						}
						else {
							srdCount =1;
						}
					srd.setSrd_sequence(srdCount);
					srd = scrutinyService.saveStampReporterData(srd);
				//	srd =scrutinyService.getStampReporterDataMaxSequence();
					
					
					
					
					//rcd.setRcd_assign_to(rcd.getRcd_cr_by());
					rcd.setRcd_assign_to(cfsPrev.get(0).getRcs_cr_by());
					rcd.setRcd_stage_lid(1000066L);
					
					if(rcdetails.getRcd_ct_id() != null) {
						if(!rcd.getRcd_ct_id().equals(rcdetails.getRcd_ct_id())) {
							caseTypeChangeLog.setCcl_old_type(rcd.getRcd_ct_id());
							caseTypeChangeLog.setCcl_new_type(rcdetails.getRcd_ct_id());
							caseTypeChangeLog.setCcl_change_by(u.getUm_id());
							caseTypeChangeLog.setCcl_rcd_mid(rcd.getRcd_id());
							scrutinyService.saveCaseTypeChangeLog(caseTypeChangeLog);
							rcd.setRcd_ct_id(rcdetails.getRcd_ct_id());	
						}
						
					}
					
					caseFileService.saveCaseDetails(rcd);
					cfs =updateCaseRegisteredStage(rcd.getRcd_id(), 1000066L, u.getUm_id());
					response.setResponse("SUBMIT");
					response.setData("File Submited for Case no generation");
					//response.setData("Caveat No/Year Not Found...");
				}
				/*else
				{
					response.setData("Caveat No/Year Not Found...");
				}*/
			}
			else
			{
				checkStatus =true;
				Integer srdCount1 =scrutinyService.getStampReporterDataMaxSequence(rcd.getRcd_id());
				if(srdCount1 != null) {
				srdCount1++;
				}
				else {
					srdCount1 =1;
				}
				srd.setSrd_sequence(srdCount1);
				srd = scrutinyService.saveStampReporterData(srd);
				//rcd.setRcd_assign_to(rcd.getRcd_cr_by());
				rcd.setRcd_assign_to(cfsPrev.get(0).getRcs_cr_by());
				rcd.setRcd_fee(rcdetails.getRcd_fee());
				rcd.setRcd_stage_lid(1000066L);
				if(rcdetails.getRcd_efile_jurisdiction() != null) {
					rcd.setRcd_efile_jurisdiction(rcdetails.getRcd_efile_jurisdiction());
					
				}
				if(rcdetails.getRcd_ct_id() != null) {
					if(!rcd.getRcd_ct_id().equals(rcdetails.getRcd_ct_id())) {
						caseTypeChangeLog.setCcl_old_type(rcd.getRcd_ct_id());
						caseTypeChangeLog.setCcl_new_type(rcdetails.getRcd_ct_id());
						caseTypeChangeLog.setCcl_change_by(u.getUm_id());
						caseTypeChangeLog.setCcl_rcd_mid(rcd.getRcd_id());
						scrutinyService.saveCaseTypeChangeLog(caseTypeChangeLog);
						rcd.setRcd_ct_id(rcdetails.getRcd_ct_id());	
					}
					
				}
				caseFileService.saveCaseDetails(rcd);
				cfs =updateCaseRegisteredStage(rcd.getRcd_id(), 1000066L, u.getUm_id());
				response.setResponse("SUBMIT");
				response.setData("File Submited and Sent To Supervisor");
			}
		}
		

		
		
		// this else codition for case defect
		if(!rcdetails.getCheckList().isEmpty())
		{
			for (CheckList obj : rcdetails.getCheckList()) 
			{
				if (obj.getCheckbox() == true) 
				{
					CaseCheckListMapping cclp = new CaseCheckListMapping();
					cclp.setCm_rcd_mid(rcd.getRcd_id());
					cclp.setCm_checklist_id(obj.getC_id());
					cclp.setCm_cr_by(u.getUm_id());
					cclp.setCm_cr_date(new Date());
					cclp.setCm_rec_status(1);
					cclp.setCm_remark(obj.getC_remark());
					scrutinyService.saveCheckList(cclp);
				}
			}
			rcd.setRcd_assign_to(cfsPrev.get(0).getRcs_cr_by());
			rcd.setRcd_stage_lid(1000066L);
			
			if(rcdetails.getRcd_ct_id() != null) {
				if(!rcd.getRcd_ct_id().equals(rcdetails.getRcd_ct_id())) {
					caseTypeChangeLog.setCcl_old_type(rcd.getRcd_ct_id());
					caseTypeChangeLog.setCcl_new_type(rcdetails.getRcd_ct_id());
					caseTypeChangeLog.setCcl_change_by(u.getUm_id());
					caseTypeChangeLog.setCcl_rcd_mid(rcd.getRcd_id());
					scrutinyService.saveCaseTypeChangeLog(caseTypeChangeLog);
					rcd.setRcd_ct_id(rcdetails.getRcd_ct_id());	
				}
				
			}
			
			caseFileService.saveCaseDetails(rcd);
			
			User user= userService.getUserDetail(rcd.getRcd_cr_by());
			String advMob =user.getUm_mobile();

			if(checkStatus) {
				cfs.setRcs_stage_lid(1000066l);
				
				scrutinyService.updateRegisterCaseStage(cfs);
			
			}
			else {
			updateCaseRegisteredStage(rcd.getRcd_id(), 1000066L, u.getUm_id());
			}
			response.setResponse("SUBMIT");
			response.setData("File Submited and Sent To Supervisor");
		}
		jsonData = cm.convert_to_json(response);
		return jsonData;
	}

	@RequestMapping(value = "/submitReStempCaseByAppl", method = RequestMethod.POST, consumes = { "application/xml","application/json" })
	public @ResponseBody String submitReStempCase(@RequestBody RegisteredCaseDetails rcdetails, HttpSession session) 
	{
		User u = (User) session.getAttribute("USER");
		String jsonData = null;
		ActionResponse<RegisteredCaseDetails> response = new ActionResponse();
		//CaseFileDetail cfd = scrutinyService.getCaseByApId(rcdetails.getRcd_fd_mid());
		Application application = applicationService.getByPk(rcdetails.getRcd_ap_mid());
		Lookup lkStage = lookupService.getLookup("ECOURT_STAGE", "CASE_NO_GENERATED");

		application.setAp_assign_to(application.getAp_cr_by());
		application.setAp_stage_lid(lkStage.getLk_id());
		applicationService.save(application);
		
		updateApplicationStage(application.getAp_id(), lkStage.getLk_id(), u.getUm_id());
	
		StampReporterData srd = rcdetails.getStampReporterData();
		if (srd != null) 
		{
			srd.setSrd_fd_mid(rcdetails.getRcd_fd_mid());
			srd.setSrd_ap_mid(rcdetails.getRcd_ap_mid());
			srd.setSrd_rec_status(1);
			srd.setSrd_cr_by(u.getUm_id());
			srd.setSrd_cr_date(new Date());
			srd = scrutinyService.saveStampReporterData(srd);
		}
		if(!rcdetails.getCheckList().isEmpty())
		{
			for (CheckList obj : rcdetails.getCheckList()) 
			{
				if (obj.getCheckbox() == true) 
				{
					CaseCheckListMapping cclp = new CaseCheckListMapping();
					//cclp.setCm_fd_mid(rcdetails.getRcd_fd_mid());
					cclp.setCm_ap_mid(application.getAp_id());
					cclp.setCm_checklist_id(obj.getC_id());
					cclp.setCm_cr_by(u.getUm_id());
					cclp.setCm_cr_date(new Date());
					cclp.setCm_rec_status(1);
					cclp.setCm_remark(obj.getC_remark());
					scrutinyService.saveCheckList(cclp);
				}
			}
		}
		response.setResponse("SUBMIT");
		jsonData = cm.convert_to_json(response);
		return jsonData;
	}
	
	@RequestMapping(value = "/getPoliceStsn", method = RequestMethod.GET)
	@ResponseBody
	public String getPoliceStsn() {

		List<PoliceStationNew> response = null;

		ActionResponse<PoliceStationNew> pd = new ActionResponse<PoliceStationNew>();
		String jsonData = null;
System.out.println("");
		response = policeStationService.getAll();

		if (response != null) {
			pd.setResponse("TRUE");
			pd.setModelList(response);
			jsonData = cm.convert_to_json(pd);

		}
		return jsonData;

	}
	
	@RequestMapping(value = "/getLowerCourtCaseTypes", method = RequestMethod.GET)
	@ResponseBody
	public String getLowerCourtCaseTypes() {
		String jsonData = null;

		ActionResponse<LowerCourtCaseType> response = new ActionResponse<LowerCourtCaseType>();

		List<LowerCourtCaseType> caseTypes = scrutinyService.getLowerCourtCaseTypes();

		response.setModelList(caseTypes);
		if (response != null) {
			jsonData = cm.convert_to_json(response);
		}

		return jsonData;
	}
	
	
	@RequestMapping(value = "/getDistrictList", method = RequestMethod.GET)
	@ResponseBody
	public String getDistrictList() {

		List<District> response = null;

		ActionResponse<District> pd = new ActionResponse<District>();
		String jsonData = null;
System.out.println("");
		response = scrutinyService.getDistrictList();

		if (response != null) {
			pd.setResponse("TRUE");
			pd.setModelList(response);
			jsonData = cm.convert_to_json(pd);

		}
		return jsonData;

	}
	
	@RequestMapping(value = "/getLowerCourtList", method = RequestMethod.GET)
	@ResponseBody
	public String getLowerCourtList() {
		String jsonData = null;

		ActionResponse<LowerCourtTypes> response = new ActionResponse<LowerCourtTypes>();

		List<LowerCourtTypes> courtList = scrutinyService.getLowerCourtList();

		response.setModelList(courtList);
		if (response != null) {
			jsonData = cm.convert_to_json(response);
		}

		return jsonData;
	}
	
	@RequestMapping(value = "/submit_caveat_file", method = RequestMethod.POST, consumes = { "application/xml","application/json" })
	public @ResponseBody String submitCaveatFile(@RequestBody Caveat cavDetails, HttpServletRequest request, HttpSession session) {
		User u = (User) session.getAttribute("USER");
		String defectTmpId ="1107160762878568774";		
		String jsonData = null;
		String jsonData1 = null;
		String result=null;
		String smsresponse="";
		String extraLko ="";
		 String hostname;
		 String url=null;
		ActionResponse<Caveat> response = new ActionResponse<Caveat>();
		ActionResponse<Caveat> response1 = new ActionResponse<Caveat>();
		InetAddress ip;
		/*Caveat cav = caveatService.getByPk(cavDetails.getCav_id());*/
		Caveat cav = cavDetails;
		String pattern = "yyyy-MM-dd";
		SimpleDateFormat simpleDateFormat = new SimpleDateFormat(pattern);
		
		CaveatStage cs=caveatService.getByStage(cav.getCav_id(), 1000036L); 
		
		cav.setCav_court(1L);
		cav.setFilingDate(simpleDateFormat.format(cs.getCs_cr_date()));
		
		List<CaveatCheckListMapping> mappingold = scrutinyService.getCaveatCheckList(cavDetails.getCav_id());
		for (CaveatCheckListMapping mapping : mappingold) 
		{
			mapping.setCm_rec_status(2);
			scrutinyService.saveCaveatCheckList(mapping);
		}
		if (cavDetails.getCheckList().isEmpty()) 
		{
			Lookup lkStage = lookupService.getLookup("ECOURT_STAGE", "REPORTING_DONE");
			cav.setCav_assign_to(cav.getCav_cr_by());
			cav.setCav_stage_lid(lkStage.getLk_id());// scrutiny done
			cav.setPetitionerDetails(null);
			cav.setRespondentDetails(null);
			caveatService.save(cav);
			
			updateCaveatStage(cav.getCav_id(), lkStage.getLk_id(), u.getUm_id());
			
			cav.setHCUser(u);
			
		
			System.out.println("Judgement...");
			//System.out.println(cav.getCav_judgmnt_date()==null ?simpleDateFormat.format(cav.getCaveatAuthority().get(0).getCa_order_date()) :simpleDateFormat.format(cav.getCav_judgmnt_date()));
			
			CaveatAuthority cavAuth=new CaveatAuthority();
			
			if(cav.getCav_judgmnt_date()!=null ) {
				cav.setOrderDate(simpleDateFormat.format(cav.getCav_judgmnt_date()));
			}
			else if(cav.getCaveatAuthority().size()!=0) {
				cav.setOrderDate(simpleDateFormat.format(cav.getCaveatAuthority().get(0).getCa_order_date()));
			}
			else {
				cavAuth.setCa_cav_mid(cav.getCav_id());
				cavAuth.setCa_order_no(null);
				cavAuth.setCa_order_date(null);
				cavAuth.setCa_order_year(null);
				cav.getCaveatAuthority().add(cavAuth);
			}
			
			//cav.setOrderDate(cav.getCav_judgmnt_date()==null ?simpleDateFormat.format(cav.getCaveatAuthority().get(0).getCa_order_date()) :simpleDateFormat.format(cav.getCav_judgmnt_date()));
			cav.setAdvocate(advocateService.getAdvocate(cav.getUserMaster().getUsername()));
			for(int i=0;i<cav.getExtarCaveatImpugnedOrder().size();i++) {
			if(cav.getExtarCaveatImpugnedOrder().get(i).getEc_io_decision_date()!=null) {
				cav.getExtarCaveatImpugnedOrder().get(i).setExtraOrderDate(simpleDateFormat.format(cav.getExtarCaveatImpugnedOrder().get(i).getEc_io_decision_date()));
			}
			}
		
			for(int i=0;i<cav.getCaveatStDetails().size();i++) {
				if(cav.getCaveatStDetails().get(i).getCsd_order_date()!=null) {
					cav.getCaveatStDetails().get(i).setStOrderDate(simpleDateFormat.format(cav.getCaveatStDetails().get(i).getCsd_order_date()));
				}
				}
			
			for(int i=0;i<cav.getCaveatAuthority().size();i++) {
				if(cav.getCaveatAuthority().get(i).getCa_order_date()!=null) {
					cav.getCaveatAuthority().get(i).setAuthOrderDate(simpleDateFormat.format(cav.getCaveatAuthority().get(i).getCa_order_date()));
				}
				}
			
			response1.setModelData(cav);
			 jsonData1=cm.convert_to_json(response1);
			
		        try {
		            ip = InetAddress.getLocalHost();
		            hostname = ip.getHostAddress();
		            System.out.println("Your current IP address : " + ip);
		            System.out.println("Your current Hostname : " + hostname);
		            
		            if(hostname.equals("172.16.0.6")) {
		          /*  url="http://192.168.0.35/caveat_system/api/caveat/data";*/
		            	 url="http://192.168.0.114/EFile/api/DisplayBoard/OnlineCaveatDetail";
		            defectTmpId ="1107160762878568774";
		            }
		            else if(hostname.equals("127.0.0.1")) {
			          /*  url="http://192.168.0.35/caveat_system/api/caveat/data";*/
		            	 url="http://192.168.0.114/EFile/api/DisplayBoard/OnlineCaveatDetail";
			            /*defectTmpId ="1107160794034612658";*/
			            defectTmpId ="1107160762878568774";
			            }
		            else {
		            	System.out.println("In Local");
		            	/*url="http://192.168.0.35/caveat_system/api/caveat/data";*/
		            	 url="http://192.168.0.114/EFile/api/DisplayBoard/OnlineCaveatDetail";
		            	defectTmpId ="1107160762878568774";
		            }
		 
		        } catch (UnknownHostException e) {
		 
		            e.printStackTrace();
		        }
			
			 
			/* String notEncoded = "admin" + ":" + "1234";
			    String encodedAuth = "Basic " + Base64.getEncoder().encodeToString(notEncoded.getBytes());*/
			 
			 String encodedText;
			 String notEncoded = "admin" + ":" + "1234";

		      // Base64
		      encodedText = new String(Base64.encodeBase64(notEncoded.getBytes()));
		      System.out.println("Encoded: " + encodedText);
		      System.out.println("Decoded:"
		          + new String(Base64.decodeBase64(encodedText.getBytes())));
			 
			
			 
			    String encodedAuth = "Basic " + encodedText;
			 
			 
			 
			 RestTemplate restTemp=new RestTemplate();
			 
			// create headers
			 HttpHeaders headers = new HttpHeaders();
			 headers.setContentType(MediaType.APPLICATION_JSON);
			 headers.setAccept(Collections.singletonList(MediaType.APPLICATION_JSON));
			 headers.add("Diary_no", cav.getCav_diary_no());
			/* headers.add("Authorization", encodedAuth);*/
			 
			 /*MultiValueMap<String, String> map= new LinkedMultiValueMap<String, String>();
			 map.add("email", "first.last@example.com");

			 HttpEntity<MultiValueMap<String, String>> request1 = new HttpEntity<MultiValueMap<String, String>>(map, headers);*/

			 HttpEntity<String> request1 = new HttpEntity<>(jsonData1, headers);
			
			 //CaveatApi caveatApi=null;
			 CaveatCcmsApi caveatApi=null;
			/* ResponseEntity<CaveatApi> cavRes=null;*/
			 ResponseEntity<String> cavRes=null;
			 
			CaveatApi cp=new CaveatApi();
			 
			 
			 
			 String res=null;
			 try {
				 HttpEntity<Object> resp=restTemp.exchange(url,HttpMethod.POST, request1, Object.class);
		
				 Object obje=resp.getBody();
			/*		cavRes=restTemp.postForEntity(url, request1, String.class);
			 res=cavRes.getBody();*/
			ObjectMapper ob= new ObjectMapper();
			ob.disable(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES);
			caveatApi=ob.convertValue(obje, CaveatCcmsApi.class);			 
			
			 }
			 catch (Exception e) {
				 e.printStackTrace();
				result="api fail";
			}
			 
			 if (result!="api fail" && caveatApi.getMsg()==null) {
				    System.out.println("Request Successful");
				    //System.out.println(cavRes.getBody());
				    cav.setCav_no(Integer.parseInt(caveatApi.getCaveat_No()));
				    cav.setCav_year(Integer.parseInt(caveatApi.getCaveat_Year()));
				   result= caveatController.getAddCaveatNoYear(cav, session);
				   
				   try {
			            ip = InetAddress.getLocalHost();
			            hostname = ip.getHostAddress();
			            System.out.println("Your current IP address : " + ip);
			            System.out.println("Your current Hostname : " + hostname);
			            
			            if(hostname.equals("172.16.0.6")) {
			            /*defectTmpId ="1107160762863085549";*/
			            	defectTmpId ="1107163706983615503";
			            }
			            else if(hostname.equals("127.0.0.1")) {
			            	defectTmpId ="1107163706983615503";
			            	/*defectTmpId ="1107160762863085549";*/
				            //extraLko="-Lko. Bench ";
				            }
			            else {
			            	System.out.println("In Local");
			            	defectTmpId ="1107163706983615503";
			            }
			 
			        } catch (UnknownHostException e) {
			 
			            e.printStackTrace();
			        }
				
				User user1= userService.getUserDetail(cav.getCav_cr_by());
				String advMob1 =user1.getUm_mobile();
				if(advMob1!=null)
				/*if(false)*/
				 {
					 String otherDefect=" ";
					 
					
					 
					// s.substring(0, Math.min(s.length(), n))
					 Lookup urlLookup=lookupService.getLookUpObject("SMS_URL");
					 String sms_url=urlLookup.getLk_longname();
					/* String text=caseDefectCheckList.get(0).getChecklist().getName();
					 if(text.length()>=30) {
						 text=text.substring(0, 27);
					 }
					 text=text+"...  "+otherDefect+extraLko;*/
					// String caseDraft_No =rcd.getRcd_diary_no();
					 
					// CaseFileStage cfs1=scrutinyService.getSumbitTime(rcd.getRcd_id());
					 SimpleDateFormat sdf=new SimpleDateFormat("dd-MM-YYYY HH_mm_ss");
						String currentDate=sdf.format(new Date());
					 
					 String smstext=cav.getCav_no()+" /"+cav.getCav_year()+"has been allotted against your e-Filed Caveat having Diary_No "+cav.getCav_diary_no()+""
					 		+ " dated "+currentDate+", Caveator name - "
							/* +cav.getCav_caveator_name();*/
					 +(cav.getCav_caveator_name().length() >=30 ? cav.getCav_caveator_name().substring(0,26)+"..." :cav.getCav_caveator_name());
						
					 
					 
				smstext=smstext.replace("&", "and");
					 
					 try {
						 
					String remote =	 request.getRemoteAddr();
					if(remote.equals("0:0:0:0:0:0:0:1")) 
					{
						System.out.println("conditionnnnnnnnnnnn trueeeeeeeeeeeeeeee"+remote);
						 smsresponse =cm.sendSMS(sms_url, advMob1, smstext,defectTmpId);
						 if(smsresponse.equals("1"))
						 {
							 smsLogHistory(advMob1, user1.getUm_id(),cav.getCav_id(),"C" ,smstext, request.getRemoteAddr());
						 }
						 
					}
					else {
						System.out.println("conditionnnnnnnnnnnn flaseeeee"+remote);
						 smsresponse =cm.sendSMS(sms_url, advMob1, smstext,defectTmpId);
						 if(smsresponse.equals("1"))
						 {
							 smsLogHistory(advMob1, user1.getUm_id(), cav.getCav_id(),"C" ,smstext, request.getRemoteAddr());
						 }
						 
					}
					 }catch (Exception e) {
						e.printStackTrace();
					}
					 
					 response1.setModelData(cav);
					 jsonData1=cm.convert_to_json(response1);
				     response.setResponse("SUBMIT");
				    
				    
				} else {
				    System.out.println("Request Failed");
				    response.setResponse(res);
				   // System.out.println(cavRes.getStatusCode());
				}
			 

			 }
			
		} 
		// this esle condition for caveat defects
		else 
		{
			
			
		        try {
		            ip = InetAddress.getLocalHost();
		            hostname = ip.getHostAddress();
		            System.out.println("Your current IP address : " + ip);
		            System.out.println("Your current Hostname : " + hostname);
		            
		            if(hostname.equals("172.16.0.6")) {
		            defectTmpId ="1107163472841852004";
		            }
		            else if(hostname.equals("127.0.0.1")) {
			           /* defectTmpId ="11071607940346122658";
			            extraLko =" -Lko. Bench ";*/
		            	defectTmpId ="1107163472841852004";
			            }
		            else {
		            	System.out.println("In Local");
		            	defectTmpId ="1107163472841852004";
		            }
		 
		        } catch (UnknownHostException e) {
		 
		            e.printStackTrace();
		        }
			for (CheckList obj : cavDetails.getCheckList()) 
			{
				if (obj.getCheckbox() == true) 
				{
					CaveatCheckListMapping cclp = new CaveatCheckListMapping();
					cclp.setCm_cav_mid(cav.getCav_id());
					cclp.setCm_checklist_id(obj.getC_id());
					cclp.setCm_cr_by(u.getUm_id());
					cclp.setCm_cr_date(new Date());
					cclp.setCm_rec_status(1);
					cclp.setCm_remark(obj.getC_remark());
					scrutinyService.saveCaveatCheckList(cclp);
				}
			}
			//Lookup lkStage = lookupService.getLookup("ECOURT_STAGE", "REPORTING_AS_DEFECTIVE");
			cav.setCav_assign_to(cav.getCav_cr_by());
			cav.setCav_stage_lid(1000041L);
			caveatService.save(cav);
			User user= userService.getUserDetail(cav.getCav_cr_by());
			String advMob =user.getUm_mobile();
			if(advMob!=null)
			 {
				 String otherDefect=" ";
				 List<CaveatCheckListMapping> caveatDefectCheckList =scrutinyService.getCaveatCheckList(cavDetails.getCav_id());
				 if(caveatDefectCheckList.size()>0)
				 {
					 otherDefect=" and others (if any). Please visit to eFiling portal ";
				 }
			   	 System.out.println(caveatDefectCheckList.get(0).getChecklist().getName());
				 Lookup urlLookup=lookupService.getLookUpObject("SMS_URL");
				 String sms_url=urlLookup.getLk_longname();
				 String caveatDraft_No =cav.getCav_diary_no();
				 String text=caveatDefectCheckList.get(0).getChecklist().getName();
				 
				 String caveatName=(cav.getCav_caveator_name().length() >=30 ? cav.getCav_caveator_name().substring(0,27)+".." : cav.getCav_caveator_name());
				 if(text.length()>=30) {
					 text=text.substring(0, 27)+"..";
				 }
				 String smstext="Your Caveat Diary_No. "+caveatDraft_No+", First Party Name - "+caveatName+", has defect(s): "+text+otherDefect+extraLko;
						/* +" Please visit to eFiling portal.";*/
				
				 
				/* String smstext="Your Case/Appl./Caveat Draft_no "+caveatDraft_No+" has defect(s): "+caveatDefectCheckList.get(0).getChecklist().getName()+"."+otherDefect
						 +" Please visit to eFiling portal.";*/
				 
				 
				 try {
					 smsresponse =cm.sendSMS(sms_url, advMob, smstext,defectTmpId);
					 
				} catch (Exception e) {
					e.printStackTrace();
				}
				 if(smsresponse.equals("1"))
				 {
					 smsLogHistory(advMob, user.getUm_id(), cav.getCav_id(),"Cav" ,smstext, request.getRemoteAddr());
				 }
			 }
			updateCaveatStage(cav.getCav_id(),1000041L, u.getUm_id());
			response.setResponse("REJECT");
		}
		jsonData = cm.convert_to_json(response);
		return jsonData;
	}
	
/*	@RequestMapping(value = "/submit_caveat_file", method = RequestMethod.POST, consumes = { "application/xml","application/json" })
	public @ResponseBody String submitCaveatFile(@RequestBody Caveat cavDetails, HttpServletRequest request, HttpSession session) {
		User u = (User) session.getAttribute("USER");

		String jsonData = null;
		String smsresponse="";
		ActionResponse<Caveat> response = new ActionResponse<Caveat>();
		Caveat cav = caveatService.getByPk(cavDetails.getCav_id());
		List<CaveatCheckListMapping> mappingold = scrutinyService.getCaveatCheckList(cavDetails.getCav_id());
		for (CaveatCheckListMapping mapping : mappingold) 
		{
			mapping.setCm_rec_status(2);
			scrutinyService.saveCaveatCheckList(mapping);
		}
		if (cavDetails.getCheckList().isEmpty()) 
		{
			Lookup lkStage = lookupService.getLookup("ECOURT_STAGE", "REPORTING_DONE");
			cav.setCav_assign_to(cav.getCav_cr_by());
			cav.setCav_stage_lid(lkStage.getLk_id());// scrutiny done
			caveatService.save(cav);
			
			updateCaveatStage(cav.getCav_id(), lkStage.getLk_id(), u.getUm_id());
			response.setResponse("SUBMIT");
		} 
		// this esle condition for caveat defects
		else 
		{
			for (CheckList obj : cavDetails.getCheckList()) 
			{
				if (obj.getCheckbox() == true) 
				{
					CaveatCheckListMapping cclp = new CaveatCheckListMapping();
					cclp.setCm_cav_mid(cav.getCav_id());
					cclp.setCm_checklist_id(obj.getC_id());
					cclp.setCm_cr_by(u.getUm_id());
					cclp.setCm_cr_date(new Date());
					cclp.setCm_rec_status(1);
					cclp.setCm_remark(obj.getC_remark());
					scrutinyService.saveCaveatCheckList(cclp);
				}
			}
			Lookup lkStage = lookupService.getLookup("ECOURT_STAGE", "SUPERVISIOR_DEFECTS");
			cav.setCav_assign_to(cav.getCav_cr_by());
			cav.setCav_stage_lid(lkStage.getLk_id());
			caveatService.save(cav);
			User user= userService.getUserDetail(cav.getCav_cr_by());
			String advMob =user.getUm_mobile();
			if(advMob!=null)
			 {
				 String otherDefect=" ";
				 List<CaveatCheckListMapping> caveatDefectCheckList =scrutinyService.getCaveatCheckList(cavDetails.getCav_id());
				 if(caveatDefectCheckList.size()>0)
				 {
					 otherDefect=" and Others Defects...";
				 }
			   	 System.out.println(caveatDefectCheckList.get(0).getChecklist().getName());
				 Lookup urlLookup=lookupService.getLookUpObject("SMS_URL");
				 String sms_url=urlLookup.getLk_longname();
				 String caveatDraft_No =cav.getCav_draft_no();
				 String smstext="Your Caveat Draft_no "+caveatDraft_No+" is Defects Because "+caveatDefectCheckList.get(0).getChecklist().getName()+"."+otherDefect
						 +"visit to eFiling Section";
				 try {
					 smsresponse =cm.sendSMS(sms_url, advMob, smstext);
					 
				} catch (Exception e) {
					e.printStackTrace();
				}
				 if(smsresponse.equals("1"))
				 {
					 smsLogHistory(advMob, user.getUm_id(), cav.getCav_id(),"Cav" ,smstext, request.getRemoteAddr());
				 }
			 }
			updateCaveatStage(cav.getCav_id(), lkStage.getLk_id(), u.getUm_id());
			response.setResponse("REJECT");
		}
		jsonData = cm.convert_to_json(response);
		return jsonData;
	}*/

		@RequestMapping(value = "/submit_application_file", method = RequestMethod.POST, consumes = { "application/xml","application/json" })
		public @ResponseBody String submitApplicationFile(@RequestBody Application application, HttpServletRequest request, HttpSession session) 
		{
		String defectTmpId ="1107160762871932739";	
		User u = (User) session.getAttribute("USER");
		String jsonData = null;
		String smsresponse="";
		ActionResponse<Application> response = new ActionResponse<Application>();
		Application app = applicationService.getByPk(application.getAp_id());
		
		InetAddress ip;
		String extraLko="";
		 String hostname;
		 String url=null;
		List<ApplicationCheckListMapping> mappingold = applicationService.getApplicationCheckList(application.getAp_id());
		if(app.getAp_stage_lid()==1000036) {
		for(ApplicationCheckListMapping mapping : mappingold) 
			{
				mapping.setCm_rec_status(2);
				scrutinyService.saveApplicationCheckList(mapping);
			}
		if (application.getCheckList().isEmpty()) 
		{
			Lookup lkStage = lookupService.getLookup("ECOURT_STAGE", "REPORTING_DONE");
			app.setAp_assign_to(app.getAp_cr_by());
			app.setAp_stage_lid(lkStage.getLk_id());// scrutiny done
			applicationService.save(app);
			updateApplicationStage(app.getAp_id(), lkStage.getLk_id(), u.getUm_id());			
			response.setResponse("SUBMIT");
		} 
		// this else condition for application defects
		else 
		{
			for (CheckList obj : application.getCheckList()) 
			{
				if (obj.getCheckbox() == true) 
				{
					ApplicationCheckListMapping cclp = new ApplicationCheckListMapping();
					cclp.setCm_ap_mid(app.getAp_id());
					cclp.setCm_checklist_id(obj.getC_id());
					cclp.setCm_cr_by(u.getUm_id());
					cclp.setCm_cr_date(new Date());
					cclp.setCm_rec_status(1);
					cclp.setCm_remark(obj.getC_remark());
					scrutinyService.saveApplicationCheckList(cclp);
				}
			}/*
			Lookup lkStage = lookupService.getLookup("ECOURT_STAGE", "SUPERVISIOR_DEFECTS");*/
			
			
		        try {
		            ip = InetAddress.getLocalHost();
		            hostname = ip.getHostAddress();
		            System.out.println("Your current IP address : " + ip);
		            System.out.println("Your current Hostname : " + hostname);
		            
		            if(hostname.equals("172.16.0.6")) {
		            defectTmpId ="1107163472774083093";
		            }
		            else if(hostname.equals("127.0.0.1")) {
			           /* defectTmpId ="1107160794029252001";
			            extraLko ="-Lko. Bench ";*/
		            	defectTmpId ="1107163472774083093";
			            }
		            else {
		            	System.out.println("In Local");
		            	defectTmpId ="1107163472774083093";
		            }
		 
		        } catch (UnknownHostException e) {
		 
		            e.printStackTrace();
		        }

			Lookup lkStage = lookupService.getLookUpById(1000041L);
			app.setAp_assign_to(app.getAp_cr_by());
			app.setAp_stage_lid(lkStage.getLk_id());
			applicationService.save(app);
			
			 User user= userService.getUserDetail(app.getAp_cr_by());
			 String advMob =user.getUm_mobile();
			 if(advMob!=null)
			 {
				 String otherDefect=" ";
				 List<ApplicationCheckListMapping> appDefectchecklist =scrutinyService.getApplicationCheckList(app.getAp_id());
				 if(appDefectchecklist !=null)
				 {
					 otherDefect=" and others (if any).  Please visit to eFiling portal ";
				 }
				 Lookup urlLookup=lookupService.getLookUpObject("SMS_URL");
				 String sms_url=urlLookup.getLk_longname();
				 String appDraft_No =app.getAp_diary_no();
				 String applicanName=(app.getAp_applicant_name().length()>=30 ?app.getAp_applicant_name().substring(0,27)+".." : app.getAp_applicant_name());
				 
				 String text=appDefectchecklist.get(0).getChecklist().getName();
				 if(text.length()>=30) {
					 text=text.substring(0, 27);
				 }
				 
				 
				/* String text=caseDefectCheckList.get(0).getChecklist().getName().substring(0, 27);
				 text=text+"...  "+otherDefect+extraLko;*/
				 String smstext="Your Application Diary_No. "+appDraft_No+", First Party Name - "+applicanName+", has defect(s): "+text+"... " +otherDefect+extraLko;
				 smstext=smstext.replace("&", "and");
				 try {
					 smsresponse=cm.sendSMS(sms_url, advMob, smstext,defectTmpId);
					 
				} catch (Exception e) {
					e.printStackTrace();
				}
				 if(smsresponse.equals("1"))
				 {
					 smsLogHistory(advMob, user.getUm_id(), app.getAp_id(),"A" ,smstext, request.getRemoteAddr());
				 }
			 }
			updateApplicationStage(app.getAp_id(), lkStage.getLk_id(), u.getUm_id());
			response.setResponse("REJECT");
		}
		}
		else {
			response.setResponse("false");
		}
		jsonData = cm.convert_to_json(response);
		return jsonData;
	}
	
	 // Application Reject by BS. Sent sms and  application back to advocate  
	// create by Afnan
	@RequestMapping(value = "/reject_application_file", method = RequestMethod.POST, consumes = { "application/xml","application/json" })
	public @ResponseBody String reject_application_file(@RequestBody Application application, HttpServletRequest request, HttpSession session) {
		
		String defectTmpId ="1107160762871932739";		
		User u = (User) session.getAttribute("USER");
		String jsonData = null;
		String smsresponse="";
		ActionResponse<Application> response = new ActionResponse<Application>();
		Application app = applicationService.getByPk(application.getAp_id());
		List<BSApplicationCheckListMapping> mappingold = applicationService.getBSApplicationCheckList(application.getAp_id());

		for (BSApplicationCheckListMapping mapping : mappingold) 
		{
			mapping.setCm_rec_status(2);
			scrutinyService.saveBSApplicationCheckList(mapping);
		}
		if (!application.getCheckList().isEmpty()) 
		{
			for (CheckList obj : application.getCheckList()) 
			{
				if (obj.getCheckbox() == true) 
				{
					BSApplicationCheckListMapping cclp = new BSApplicationCheckListMapping();
					cclp.setCm_ap_mid(app.getAp_id());
					cclp.setCm_checklist_id(obj.getC_id());
					cclp.setCm_cr_by(u.getUm_id());
					cclp.setCm_cr_date(new Date());
					cclp.setCm_rec_status(1);
					cclp.setCm_remark(obj.getC_remark());
					scrutinyService.saveBSApplicationCheckList(cclp);
				}
			}
			/*Lookup lkStage = lookupService.getLookup("ECOURT_STAGE", "SUPERVISIOR_DEFECTS");*/
			Lookup lkStage = lookupService.getLookUpById(1000041L);
			app.setAp_assign_to(app.getAp_cr_by());
			app.setAp_stage_lid(lkStage.getLk_id());
			applicationService.save(app);		
			
			InetAddress ip;
			String  extraLko ="";
			 String hostname;
			 String url=null;
		        try {
		            ip = InetAddress.getLocalHost();
		            hostname = ip.getHostAddress();
		            System.out.println("Your current IP address : " + ip);
		            System.out.println("Your current Hostname : " + hostname);
		            
		            if(hostname.equals("172.16.0.6")) {
		            defectTmpId ="1107160762871932739";
		            }
		            else if(hostname.equals("127.0.0.1")) {
			            defectTmpId ="1107160762871932739";
			            extraLko ="-Lko. Bench ";
			            }
		            else {
		            	System.out.println("In Local");
		            	defectTmpId ="1107160762871932739";
		            }
		 
		        } catch (UnknownHostException e) {
		 
		            e.printStackTrace();
		        }
			
			 User user= userService.getUserDetail(app.getAp_cr_by());
			 String advMob =user.getUm_mobile();
			 if(advMob!=null)
			 {
				 String otherDefect=" ";
				 List<BSApplicationCheckListMapping> bsDefectchecklist =applicationService.getBSApplicationCheckList(app.getAp_id());
				 if(bsDefectchecklist.size()>0)
				 {
					 otherDefect="and others (if any). Please visit to eFiling portal ";
				 }
				 Lookup urlLookup=lookupService.getLookUpObject("SMS_URL");
				 String sms_url=urlLookup.getLk_longname();
				 String appDraft_No =app.getAp_draft_no();
				 String smstext="Your Application Draft_No"+appDraft_No+" has defect(s): "+bsDefectchecklist.get(0).getChecklist().getName()+" " +otherDefect+extraLko;
				                
				 
				
				 
				 /*String smstext="Your Case/Appl./Caveat Draft_No"+appDraft_No+" has defect(s): "+bsDefectchecklist.get(0).getChecklist().getName()+" " +otherDefect
                 +" Please visit to eFiling portal.";*/
				 
				 
				 
				 
				 System.out.println("smstext---"+smstext);
				 try {
					 smsresponse=cm.sendSMS(sms_url, advMob, smstext,defectTmpId);
					 
				} catch (Exception e) {
					e.printStackTrace();
				}
				 if(smsresponse.equals("1"))
				 { 
					 smsLogHistory(advMob, user.getUm_id(), app.getAp_id(),"A" ,smstext, request.getRemoteAddr());
				 }
				  
			 }
			
			updateApplicationStage(app.getAp_id(), lkStage.getLk_id(), u.getUm_id());
			response.setResponse("REJECT");
		}
		jsonData = cm.convert_to_json(response);
		return jsonData;
	}

	@RequestMapping(value = "/submit_bsapplication_file", method = RequestMethod.POST, consumes = { "application/xml","application/json" })
	public @ResponseBody String submit_bsapplication_file(@RequestBody Application application, HttpSession session)
	{
		User u = (User) session.getAttribute("USER");
		String jsonData = null;
		ActionResponse<Application> response = new ActionResponse<Application>();
		Application app = applicationService.getByPk(application.getAp_id());
		List<BSApplicationCheckListMapping> mappingold = applicationService.getBSApplicationCheckList(application.getAp_id());
		for (BSApplicationCheckListMapping mapping : mappingold)
		{
			mapping.setCm_rec_status(2);
			scrutinyService.saveBSApplicationCheckList(mapping);
		}
		if (!application.getCheckList().isEmpty())
		{
			for (CheckList obj : application.getCheckList()) 
			{
				if (obj.getCheckbox() == true) 
				{
					SubmitBsCheckListMapping cclp = new SubmitBsCheckListMapping();
					cclp.setCm_ap_mid(app.getAp_id());
					cclp.setCm_checklist_id(obj.getC_id());
					cclp.setCm_cr_by(u.getUm_id());
					cclp.setCm_cr_date(new Date());
					cclp.setCm_rec_status(1);
					cclp.setCm_remark(obj.getC_remark());
					scrutinyService.saveBSSubmitApplicationCheckList(cclp);
				}
			}
			UserRole ur=null;
			Lookup lkStage=lookupService.getLookup("ECOURT_STAGE", "REPORTING_DONE");
			app.setAp_assign_to(u.getUm_id());
			app.setAp_stage_lid(lkStage.getLk_id());//scrutiny done
			applicationService.save(app);
			
			updateApplicationStage(app.getAp_id(), lkStage.getLk_id(), u.getUm_id());
			response.setResponse("SUBMIT");
		}
		jsonData = cm.convert_to_json(response);
		return jsonData;
	}

	@RequestMapping(value = "/submit_Registar", method = RequestMethod.POST, consumes = { "application/xml","application/json" })
	public @ResponseBody String submit_Registar(@RequestBody Long ap_id, HttpSession session) 
	{
		User u = (User) session.getAttribute("USER");
		String jsonData = null;
		UserRole ur = null;
		ActionResponse<Application> response = new ActionResponse<Application>();
		ur = userRoleService.getByUserRole("REGISTAR");
		Application app = applicationService.getByPk(ap_id);
		Lookup lk = lookupService.getLookup("ECOURT_STAGE", "CASE_NO_GENERATED");
		Lookup lkrg = lookupService.getLookup("ECOURT_STAGE", "APPROVED_BY_REGISTAR");
		
		app.setAp_source("V");
		if(app.getApplicationType().getAt_id()==25)
		{
			app.setAp_stage_lid(lkrg.getLk_id());
			app.setAp_assign_to(9l);
			applicationService.save(app);
			
	        updateApplicationStage(app.getAp_id(), lkrg.getLk_id(), u.getUm_id());
		}
		else
		{
			app.setAp_stage_lid(lk.getLk_id());
			app.setAp_assign_to(app.getAp_cr_by());
			applicationService.save(app);
			
	        updateApplicationStage(app.getAp_id(), lk.getLk_id(), u.getUm_id());
		}
		RegistarVerify rv = new RegistarVerify();
		rv.setRv_rec_status(1);
		rv.setRv_ap_mid(app.getAp_id());
		rv.setRv_cr_by(ur.getUr_um_mid());
		rv.setRv_cr_date(new Date());
		applicationService.saveRegistar(rv);
		response.setResponse("SUBMIT");
		jsonData = cm.convert_to_json(response);
		
		/*
		List<SubmitBsCheckListMapping> mapping = null;
		ActionResponse<SubmitBsCheckListMapping> bsCheckingMapping = new ActionResponse<SubmitBsCheckListMapping>();
		mapping = applicationService.getSubmitHistory(app.getAp_id());
		if (mapping != null) 
		{
			bsCheckingMapping.setModelList(mapping);
			bsCheckingMapping.setResponse("TRUE");
			jsonData = cm.convert_to_json(response);
		}*/

		return jsonData;
	}

	@RequestMapping(value = "/reject_Registar", method = RequestMethod.POST,consumes = {"application/xml", "application/json"})
	public @ResponseBody String reject_Registar(@RequestBody Long ap_id,HttpSession session)
	 {
		User u = (User) session.getAttribute("USER");
		String jsonData = null;
		UserRole ur=null;
		ActionResponse<Application> response = new ActionResponse<Application>();
		ur=userRoleService.getByUserRole("REGISTAR");
		Application app=applicationService.getByPk(ap_id);
		
			Lookup lk= lookupService.getLookup("ECOURT_STAGE", "DIARY_NO_GENERATED");
			Lookup lkstage= lookupService.getLookup("ECOURT_STAGE", "MOVED_TO_RG");
			ApplicationStage apstage=applicationService.getApplicationByStageID(lkstage.getLk_id(),ap_id);
			
			app.setAp_source("R");//registar reject 
			app.setAp_stage_lid(lk.getLk_id());
			app.setAp_assign_to(apstage.getAs_cr_by());
			applicationService.save(app); // save Application
			
			  RegistarVerify rv= new RegistarVerify();
			  rv.setRv_rec_status(0);
			  rv.setRv_ap_mid(app.getAp_id());
			  rv.setRv_cr_by(ur.getUr_um_mid());
			  rv.setRv_cr_date(new Date());
			  applicationService.saveRegistar(rv);
			  
              updateApplicationStage(app.getAp_id(), lk.getLk_id(), u.getUm_id());
              
              List<SubmitBsCheckListMapping> cclp=scrutinyService.getSubmitBsCheckListMappingByApId(app.getAp_id());
              for (SubmitBsCheckListMapping scm : cclp) 
              {
            	  	scm.setCm_mod_by(u.getUm_id());
            	  	scm.setCm_mod_date(new Date());
            	  	scm.setCm_rec_status(0);
    				scrutinyService.saveBSSubmitApplicationCheckList(scm);
              }
              
			response.setResponse("REJECT");
			jsonData=cm.convert_to_json(response);

		return jsonData;
	 }
	
	@RequestMapping(value = "/getReturnCaseList", method = RequestMethod.GET)
	public @ResponseBody String getReturnCaseList(HttpSession session) {
		String jsonData = null;

		User user = (User) session.getAttribute("USER");

		// List<RegisteredCaseDetails> newDraftList = new
		// ArrayList<RegisteredCaseDetails>();

		List<RegisteredCaseDetails> draftDetails = scrutinyService.getRetrunCaseDetails(user.getUm_id());
		ActionResponse<RegisteredCaseDetails> response = new ActionResponse<RegisteredCaseDetails>();

		/*
		 * PetitionerDetails pDetails =null; RespondentDetails rDetails = null;
		 * 
		 * for (RegisteredCaseDetails rcd : draftDetails) { pDetails= new
		 * PetitionerDetails(); rDetails= new RespondentDetails(); pDetails
		 * =caseFileService.getFirstPetitioner(rcd.getRcd_id());
		 * rDetails=caseFileService.getFirstRespondent(rcd.getRcd_id());
		 * if(pDetails.getPt_id()!=null){ rcd.setPetitionerDetails(pDetails); }
		 * if(rDetails.getRt_id()!=null) { rcd.setRespondentDetails(rDetails); }
		 * newDraftList.add(rcd); }
		 */

		int draftcount = 0;
		draftcount = draftDetails.size();

		System.out.println(draftcount);

		if (draftDetails != null && draftDetails.size() != 0)
			response.setResponse("TRUE");
		response.setData(draftcount);
		response.setModelList(draftDetails);

		jsonData = cm.convert_to_json(response);

		return jsonData;
	}
	
	
	@RequestMapping(value = "/getDefectiveCaseList", method = RequestMethod.GET)
	public @ResponseBody String getDefectiveCaseList(HttpSession session) {
		String jsonData = null;

		User user = (User) session.getAttribute("USER");

		// List<RegisteredCaseDetails> newDraftList = new
		// ArrayList<RegisteredCaseDetails>();

		List<RegisteredCaseDetails> draftDetails = scrutinyService.getDefectiveCaseDetails(user.getUm_id());
		ActionResponse<RegisteredCaseDetails> response = new ActionResponse<RegisteredCaseDetails>();

		/*
		 * PetitionerDetails pDetails =null; RespondentDetails rDetails = null;
		 * 
		 * for (RegisteredCaseDetails rcd : draftDetails) { pDetails= new
		 * PetitionerDetails(); rDetails= new RespondentDetails(); pDetails
		 * =caseFileService.getFirstPetitioner(rcd.getRcd_id());
		 * rDetails=caseFileService.getFirstRespondent(rcd.getRcd_id());
		 * if(pDetails.getPt_id()!=null){ rcd.setPetitionerDetails(pDetails); }
		 * if(rDetails.getRt_id()!=null) { rcd.setRespondentDetails(rDetails); }
		 * newDraftList.add(rcd); }
		 */

		int draftcount = 0;
		draftcount = draftDetails.size();

		System.out.println(draftcount);

		if (draftDetails != null && draftDetails.size() != 0)
			response.setResponse("TRUE");
		response.setData(draftcount);
		response.setModelList(draftDetails);

		jsonData = cm.convert_to_json(response);

		return jsonData;
	}
	
	@RequestMapping(value = "/getDefectObjectionList", method = RequestMethod.GET)
	public @ResponseBody String getDefectObjectionList(HttpSession session) {
		String jsonData = null;

		User user = (User) session.getAttribute("USER");

		// List<RegisteredCaseDetails> newDraftList = new
		// ArrayList<RegisteredCaseDetails>();
		
		List<DefectRemovalByOrder> defectRemovalByOrder = scrutinyService.getDrp(user.getUm_id());

		//List<RegisteredCaseDetails> draftDetails = scrutinyService.getByCaseTypeNoYear(drp.get, caseNO, caseyear)
		
		List<RegisteredCaseDetails> draftDetails = new ArrayList<RegisteredCaseDetails>();
		ActionResponse<RegisteredCaseDetails> response = new ActionResponse<RegisteredCaseDetails>();
		
		 for (DefectRemovalByOrder drp : defectRemovalByOrder) {
			 draftDetails.add(scrutinyService.getByCaseTypeNoYear(drp.getCaseFileDetail().getFd_case_type(), 
					 drp.getCaseFileDetail().getFd_case_no(),drp.getCaseFileDetail().getFd_case_year()));
		 }

		/*
		 * PetitionerDetails pDetails =null; RespondentDetails rDetails = null;
		 * 
		 * for (RegisteredCaseDetails rcd : draftDetails) { pDetails= new
		 * PetitionerDetails(); rDetails= new RespondentDetails(); pDetails
		 * =caseFileService.getFirstPetitioner(rcd.getRcd_id());
		 * rDetails=caseFileService.getFirstRespondent(rcd.getRcd_id());
		 * if(pDetails.getPt_id()!=null){ rcd.setPetitionerDetails(pDetails); }
		 * if(rDetails.getRt_id()!=null) { rcd.setRespondentDetails(rDetails); }
		 * newDraftList.add(rcd); }
		 */

		int draftcount = 0;
		draftcount = draftDetails.size();

		System.out.println(draftcount);

		if (draftDetails != null && draftDetails.size() != 0)
			response.setResponse("TRUE");
		response.setData(draftcount);
		response.setModelList(draftDetails);

		jsonData = cm.convert_to_json(response);

		return jsonData;
	}
	
	
	@RequestMapping(value = "/getCaseList", method = RequestMethod.GET)
	public @ResponseBody String getCaseList(HttpSession session) {
		String jsonData = null;

		User user = (User) session.getAttribute("USER");

		// List<RegisteredCaseDetails> newDraftList = new
		// ArrayList<RegisteredCaseDetails>();

		List<RegisteredCaseDetails> draftDetails = scrutinyService.getCaseDetails(user.getUm_id());
		ActionResponse<RegisteredCaseDetails> response = new ActionResponse<RegisteredCaseDetails>();

		/*
		 * PetitionerDetails pDetails =null; RespondentDetails rDetails = null;
		 * 
		 * for (RegisteredCaseDetails rcd : draftDetails) { pDetails= new
		 * PetitionerDetails(); rDetails= new RespondentDetails(); pDetails
		 * =caseFileService.getFirstPetitioner(rcd.getRcd_id());
		 * rDetails=caseFileService.getFirstRespondent(rcd.getRcd_id());
		 * if(pDetails.getPt_id()!=null){ rcd.setPetitionerDetails(pDetails); }
		 * if(rDetails.getRt_id()!=null) { rcd.setRespondentDetails(rDetails); }
		 * newDraftList.add(rcd); }
		 */

		int draftcount = 0;
		draftcount = draftDetails.size();

		System.out.println(draftcount);

		if (draftDetails != null && draftDetails.size() != 0)
			response.setResponse("TRUE");
		response.setData(draftcount);
		response.setModelList(draftDetails);

		jsonData = cm.convert_to_json(response);

		return jsonData;
	}
	
	@RequestMapping(value = "/getSupervisorCaseList", method = RequestMethod.GET)
	public @ResponseBody String getSupervisorCaseList(HttpSession session) {
		String jsonData = null;

		User user = (User) session.getAttribute("USER");

		// List<RegisteredCaseDetails> newDraftList = new
		// ArrayList<RegisteredCaseDetails>();
		
		//List<Long> ids=scrutinyService.getSupervisor(user.getUm_role_id());

		List<RegisteredCaseDetails> draftDetails = scrutinyService.getSuperCaseDetails(user.getUserroles().get(0).getLk().getLk_id());
		ActionResponse<RegisteredCaseDetails> response = new ActionResponse<RegisteredCaseDetails>();

		/*
		 * PetitionerDetails pDetails =null; RespondentDetails rDetails = null;
		 * 
		 * for (RegisteredCaseDetails rcd : draftDetails) { pDetails= new
		 * PetitionerDetails(); rDetails= new RespondentDetails(); pDetails
		 * =caseFileService.getFirstPetitioner(rcd.getRcd_id());
		 * rDetails=caseFileService.getFirstRespondent(rcd.getRcd_id());
		 * if(pDetails.getPt_id()!=null){ rcd.setPetitionerDetails(pDetails); }
		 * if(rDetails.getRt_id()!=null) { rcd.setRespondentDetails(rDetails); }
		 * newDraftList.add(rcd); }
		 */

		int draftcount = 0;
		draftcount = draftDetails.size();

		System.out.println(draftcount);

		if (draftDetails != null && draftDetails.size() != 0)
			response.setResponse("TRUE");
		response.setData(draftcount);
		response.setModelList(draftDetails);

		jsonData = cm.convert_to_json(response);

		return jsonData;
	}

	@RequestMapping(value = "/getCaveatList", method = RequestMethod.GET)
	public @ResponseBody String getCaveatList(HttpSession session) {
		String jsonData = null;

		User user = (User) session.getAttribute("USER");

		// List<Caveat> newDraftList = new ArrayList<Caveat>();

		List<Caveat> draftDetails = scrutinyService.getCaveatDetails(user.getUm_id());
		ActionResponse<Caveat> response = new ActionResponse<Caveat>();

		/*
		 * CaveatPetitionerDetails pDetails =null; CaveatRespondentDetails rDetails =
		 * null;
		 * 
		 * for (Caveat cav : draftDetails) { pDetails= new CaveatPetitionerDetails();
		 * rDetails= new CaveatRespondentDetails(); pDetails
		 * =caveatService.getFirstPetitioner(cav.getCav_id());
		 * rDetails=caveatService.getFirstRespondent(cav.getCav_id());
		 * if(pDetails.getCpt_id()!=null){ cav.setPetitionerDetails(pDetails); }
		 * if(rDetails.getCrt_id()!=null) { cav.setRespondentDetails(rDetails); }
		 * 
		 * newDraftList.add(cav); }
		 */

		int draftcount = 0;
		draftcount = draftDetails.size();

		System.out.println(draftcount);

		if (draftDetails != null && draftDetails.size() != 0)
			response.setResponse("TRUE");
		response.setData(draftcount);
		response.setModelList(draftDetails);

		jsonData = cm.convert_to_json(response);

		return jsonData;
	}

	@RequestMapping(value = "/getCaveatListReportingDone", method = RequestMethod.GET)
	public @ResponseBody String getCaveatListReportingDone(HttpSession session) {
		
		String jsonData = null;
		User user = (User) session.getAttribute("USER");
		Long caveatStage =1000042l;
		List<Caveat> caveatList = caveatService.getCaveatListStageWise(caveatStage);
		ActionResponse<Caveat> response = new ActionResponse<Caveat>();
		
		response.setModelList(caveatList);
		response.setResponse("TRUE");
		jsonData = cm.convert_to_json(response);

		return jsonData;
	}
	
	
	@RequestMapping(value = "/getApplicationList", method = RequestMethod.GET)
	public @ResponseBody String getApplicationList(HttpSession session) {
		String jsonData = null;

		User user = (User) session.getAttribute("USER");

		List<Application> newApplicationList = scrutinyService.getApplicationDetails(user.getUm_id());
		ActionResponse<Application> response = new ActionResponse<Application>();

		if (newApplicationList != null && newApplicationList.size() != 0)
			response.setResponse("TRUE");

		response.setModelList(newApplicationList);

		jsonData = cm.convert_to_json(response);

		return jsonData;
	}

	@RequestMapping(value = "/getStampReporterData", method = RequestMethod.GET)
	@ResponseBody
	public String getStampReporterData(HttpServletRequest request) {

		String id = request.getParameter("docId");
		StampReporterData response = null;

		Long doc = new Long(id);
		ActionResponse<StampReporterData> pd = new ActionResponse<StampReporterData>();
		String jsonData = null;

		response = scrutinyService.getStampReporterData(doc);

		if (response != null) {
			pd.setResponse("TRUE");
			pd.setModelData(response);
			jsonData = cm.convert_to_json(pd);
		}
		return jsonData;
	}
	
	@RequestMapping(value = "/getAllowEfiling", method = RequestMethod.GET)
	@ResponseBody
	public String getAllowEfiling(HttpServletRequest request) {

		String id = request.getParameter("docId");
		AllowEfiling response = null;

		Long doc = new Long(id);
		ActionResponse<AllowEfiling> pd = new ActionResponse<AllowEfiling>();
		String jsonData = null;

		response = scrutinyService.getAllowEfilingData(doc);

		if (response != null) {
			pd.setResponse("TRUE");
			pd.setModelData(response);
			jsonData = cm.convert_to_json(pd);
		}
		return jsonData;
	}

	@RequestMapping(value = "/getCaseHistory", method = RequestMethod.GET)
	@ResponseBody
	public String getCaseHistory(HttpServletRequest request) 
	{
		String id = request.getParameter("docId");
		List<CaseCheckListMapping> mapping = null;
		Long doc = new Long(id);
		ActionResponse<CaseCheckListMapping> response = new ActionResponse<CaseCheckListMapping>();
		String jsonData = null;
		mapping = caseFileService.getCaseReportingHistory(doc);
		if (mapping != null) 
		{
			response.setModelList(mapping);
			response.setResponse("TRUE");
			jsonData = cm.convert_to_json(response);
		}
		return jsonData;
	}
	
	@RequestMapping(value = "/getSmsLog", method = RequestMethod.GET)
	@ResponseBody
	public String getSmsLog(HttpServletRequest request) 
	{
		String id = request.getParameter("docId");
		List<SmsLog> mapping = null;
		Long doc = new Long(id);
		ActionResponse<SmsLog> response = new ActionResponse<SmsLog>();
		String jsonData = null;
		mapping = caseFileService.getSmsLog(doc);
		if (mapping != null) 
		{
			response.setModelList(mapping);
			response.setResponse("TRUE");
			jsonData = cm.convert_to_json(response);
		}
		return jsonData;
	}
	
	@RequestMapping(value = "/getCaseCheckList", method = RequestMethod.GET)
	@ResponseBody
	public String getCaseCheckList(HttpServletRequest request) 
	{
		String id = request.getParameter("docId");
		List<CaseCheckListMapping> mapping = null;
		Long doc = new Long(id);
		ActionResponse<CaseCheckListMapping> response = new ActionResponse<CaseCheckListMapping>();
		String jsonData = null;
		mapping = caseFileService.getCheckList(doc);
		if (!mapping.isEmpty()) 
		{
			response.setModelList(mapping);
			response.setResponse("TRUE");
					}
		else {
			response.setResponse("FALSE");
			
		}
		jsonData = cm.convert_to_json(response);
		return jsonData;
	}

	@RequestMapping(value = "/getCaveatHistory", method = RequestMethod.GET)
	@ResponseBody
	public String getCaveatHistory(HttpServletRequest request) 
	{
		String id = request.getParameter("docId");
		List<CaveatCheckListMapping> mapping = null;
		Long doc = new Long(id);
		ActionResponse<CaveatCheckListMapping> response = new ActionResponse<CaveatCheckListMapping>();
		String jsonData = null;
		mapping = caveatService.getCaveatReportingHistory(doc);
		if (mapping != null) 
		{
			response.setModelList(mapping);
			response.setResponse("TRUE");
			jsonData = cm.convert_to_json(response);
		}
		return jsonData;
	}

	@RequestMapping(value = "/getApplicationHistory", method = RequestMethod.GET)
	@ResponseBody
	public String getApplicationHistory(HttpServletRequest request) 
	{
		String id = request.getParameter("docId");
		List<ApplicationCheckListMapping> mapping = null;
		Long doc = new Long(id);
		ActionResponse<ApplicationCheckListMapping> response = new ActionResponse<ApplicationCheckListMapping>();
		String jsonData = null;
		mapping = applicationService.getApplicationReportingHistory(doc);
		
		// ----Code for BS Application scrutiny defect and reporting done 
		//created by AFNAN -------
		List<BSApplicationCheckListMapping> bsdefectchecklistmapping = null;
		List<SubmitBsCheckListMapping> bssubmitechecklistmapping = null;
		ActionResponse<BSApplicationCheckListMapping> bsdefectlistresponse = new ActionResponse<BSApplicationCheckListMapping>();
		ActionResponse<SubmitBsCheckListMapping> bssubmitechecklistresponse = new ActionResponse<SubmitBsCheckListMapping>();
		if(mapping.isEmpty())
		{
			bsdefectchecklistmapping = applicationService.getBSApplicationCheckList(Long.valueOf(id));
			bsdefectlistresponse.setModelList(bsdefectchecklistmapping);
			bsdefectlistresponse.setResponse("TRUE");
			jsonData = cm.convert_to_json(bsdefectlistresponse);
			if(bsdefectchecklistmapping.isEmpty())
			{
				bssubmitechecklistmapping =applicationService.getSubmitHistory(Long.valueOf(id));
				bssubmitechecklistresponse.setModelList(bssubmitechecklistmapping);
				bssubmitechecklistresponse.setResponse("TRUE");
				jsonData = cm.convert_to_json(bssubmitechecklistresponse);
			}
		}
		// ----------------End--------------- 	
		else
		{
			response.setModelList(mapping);
			response.setResponse("TRUE");
			jsonData = cm.convert_to_json(response);
		}
		
		/*
		if (mapping != null) {
			response.setModelList(mapping);
			response.setResponse("TRUE");
			jsonData = cm.convert_to_json(response);
			
		}*/
		return jsonData;

	}

	@RequestMapping(value = "/BackApplication", method = RequestMethod.POST)
	@ResponseBody
	public String BackApplication(@RequestBody Application appl, HttpSession session) 
	{
		User u = (User) session.getAttribute("USER");
		ActionResponse<Application> response = new ActionResponse<Application>();
		String jsonData = null;
		Lookup lkcaseGenerated = lookupService.getLookup("ECOURT_STAGE", "DIARY_NO_GENERATED");
		appl.setAp_stage_lid(lkcaseGenerated.getLk_id());
		appl.setAp_assign_to(u.getUm_id());
		applicationService.save(appl);
		
		updateApplicationStage(appl.getAp_id(), lkcaseGenerated.getLk_id(), u.getUm_id());
		
		List<SubmitBsCheckListMapping> bssubmitechecklistmapping =applicationService.getSubmitHistory(Long.valueOf(appl.getAp_id()));
		if(bssubmitechecklistmapping!=null)
		{
			for (SubmitBsCheckListMapping bscm : bssubmitechecklistmapping) 
			{
				bscm.setCm_rec_status(0);
				scrutinyService.saveBSSubmitApplicationCheckList(bscm);
			}
		}
		response.setResponse("TRUE");
		jsonData = cm.convert_to_json(response);
		return jsonData;
	}
	
	@RequestMapping(value = "/addApplicationNo", method = RequestMethod.POST)
	@ResponseBody
	public String addApplicationNo(@RequestBody Application applications, HttpSession session,HttpServletRequest request) 
	{
		User u = (User) session.getAttribute("USER");
		ActionResponse<Application> response = new ActionResponse<Application>();
		String jsonData = null;
		UserRole urole = userRoleService.getByUserId(u.getUm_id());
		Long ur_roleId = urole.getUr_role_id();
		
		InetAddress ip;
		 String hostname;
		 String extraLko ="";
		 String url=null;
		 String defectTmpId=null;
		 String smsresponse="";;
		
		// this condition for move application from BS to RG waiting for approve from alok sir
		//if (ur_roleId==1000056 && applications.getAp_at_mid()==25 || applications.getAp_at_mid()==3|| applications.getAp_at_mid()==42 || applications.getAp_at_mid()==46)
		if (ur_roleId==0)  
		{
			UserRole ur = null;
			Lookup lkStageMoveToRG = lookupService.getLookup("ECOURT_STAGE", "MOVED_TO_RG");
			Lookup lkcaseGenerated = lookupService.getLookup("ECOURT_STAGE", "CASE_NO_GENERATED");
			ur = userRoleService.getByUserRole("REGISTAR");
			
			applications.setAp_assign_to(ur.getUr_um_mid());
			applications.setAp_stage_lid(lkStageMoveToRG.getLk_id());
		    applicationService.save(applications);
		    
			updateApplicationStage(applications.getAp_id(), lkStageMoveToRG.getLk_id(), u.getUm_id());
			response.setResponse("TRUE");
			jsonData = cm.convert_to_json(response);
		}
		else 
		{
			Lookup lkcaseGenerated = lookupService.getLookup("ECOURT_STAGE", "CASE_NO_GENERATED");
			applications.setAp_stage_lid(lkcaseGenerated.getLk_id());
			applications.setAp_assign_to(applications.getAp_cr_by());
			applications.setAp_at_mid(applications.getAp_at_mid());
			Application application= applicationService.save(applications);	
			
			updateApplicationStage(application.getAp_id(), lkcaseGenerated.getLk_id(), u.getUm_id());
			
			response.setResponse("TRUE");
			jsonData = cm.convert_to_json(response);
		}
		
		
		try {
            ip = InetAddress.getLocalHost();
            hostname = ip.getHostAddress();
            System.out.println("Your current IP address : " + ip);
            System.out.println("Your current Hostname : " + hostname);
            
            if(hostname.equals("172.16.0.6")) {
            /*defectTmpId ="1107160762863085549";*/
            	defectTmpId ="1107163706965405533";
            }
            else if(hostname.equals("127.0.0.1")) {
            	defectTmpId ="1107163706965405533";
            	/*defectTmpId ="1107160762863085549";*/
	            //extraLko="-Lko. Bench ";
	            }
            else {
            	System.out.println("In Local");
            	defectTmpId ="1107163706965405533";
            }
 
        } catch (UnknownHostException e) {
 
            e.printStackTrace();
        }
	
	User user1= userService.getUserDetail(applications.getAp_cr_by());
	String advMob1 =user1.getUm_mobile();
	if(advMob1!=null)
	 {
		 String otherDefect=" ";
		 
		
		 
		// s.substring(0, Math.min(s.length(), n))
		 Lookup urlLookup=lookupService.getLookUpObject("SMS_URL");
		 String sms_url=urlLookup.getLk_longname();
		 SimpleDateFormat sdf=new SimpleDateFormat("dd_MM_YYYY_HH_mm_ss");
			String currentDate=sdf.format(new Date());
			 String applicanName=(applications.getAp_applicant_name().length()>=30 ?applications.getAp_applicant_name().substring(0,27)+".." : applications.getAp_applicant_name());
				
		 String smstext=applications.getAp_no()+"/"+applications.getAp_year()
		 		+ " has been allotted against your e-Filed Application having Diary_No "+applications.getAp_diary_no()+""
		 				+ " dated "+new Date()+", Applicant name - "+applicanName;
		 
		 
	
		 
		 try {
			 
		String remote =	 request.getRemoteAddr();
		if(remote.equals("0:0:0:0:0:0:0:1")) 
		{
			System.out.println("conditionnnnnnnnnnnn trueeeeeeeeeeeeeeee"+remote);
			 smsresponse =cm.sendBSNLSMS(sms_url, advMob1, smstext,defectTmpId);
			 if(smsresponse.equals("1"))
			 {
				 smsLogHistory(advMob1, user1.getUm_id(), applications.getAp_id(),"A" ,smstext, request.getRemoteAddr());
			 }
			 
		}
		else {
			System.out.println("conditionnnnnnnnnnnn flaseeeee"+remote);
			 smsresponse =cm.sendSMS(sms_url, advMob1, smstext,defectTmpId);
			 if(smsresponse.equals("1"))
			 {
				 smsLogHistory(advMob1, user1.getUm_id(), applications.getAp_id(),"A" ,smstext, request.getRemoteAddr());
			 }
			 
		}
		 }catch (Exception e) {
			e.printStackTrace();
		}
	 }
		return jsonData;
	}

	@RequestMapping(value = "/getBsApplicationHistory", method = RequestMethod.GET)
	@ResponseBody
	public String getBsApplicationHistory(HttpServletRequest request) 
	{
		String id = request.getParameter("docId");
		List<BSApplicationCheckListMapping> mapping = null;
		Long doc = new Long(id);
		ActionResponse<BSApplicationCheckListMapping> response = new ActionResponse<BSApplicationCheckListMapping>();
		String jsonData = null;
		mapping = applicationService.getBSApplicationReportingHistory(doc);
		if (mapping != null) 
		{
			response.setModelList(mapping);
			response.setResponse("TRUE");
			jsonData = cm.convert_to_json(response);
		}
		return jsonData;
	}

	@RequestMapping(value = "/assignToBs/{id}", method = RequestMethod.GET)
	@ResponseBody
	public String assignToBs(@PathVariable Long id) {
		String jsonData = null;
        UserRole ur=null;
        Long userid=null;
		ActionResponse<Application> response = new ActionResponse<Application>();
        Application app=null;
        ur=userRoleService.getByUserRole("BSApplicationScrutiny");
        userid=ur.getUr_um_mid();
	    Application ap =applicationService.getRegisterApplication(id);
        app= scrutinyService.updateApplication(id,userid);
        
	    updateApplicationStage(id, ap.getAp_stage_lid(), ap.getAp_assign_to());

		if(app!=null)
			response.setResponse("TRUE");
		if(response != null) 
		{
			jsonData = cm.convert_to_json(response);
		}
		return jsonData;
	}

	@RequestMapping(value = "/getCaseTypes", method = RequestMethod.GET)
	@ResponseBody
	public String getCasetypes() 
	{
		String jsonData = null;
		ActionResponse<CaseType> response = new ActionResponse<CaseType>();
		List<CaseType> caseTypes = scrutinyService.getCasetypes();
		response.setModelList(caseTypes);
		if (response != null) 
		{
			jsonData = cm.convert_to_json(response);
		}
		return jsonData;
	}

	@RequestMapping(value = "/getSubmitHistory", method = RequestMethod.GET)
	@ResponseBody
	public String getSubmitHistory(HttpServletRequest request) 
	{
		String id = request.getParameter("docId");
		List<SubmitBsCheckListMapping> mapping = null;
		Long doc = new Long(id);
		ActionResponse<SubmitBsCheckListMapping> response = new ActionResponse<SubmitBsCheckListMapping>();
		String jsonData = null;
		mapping = applicationService.getSubmitHistory(doc);
		if (mapping != null) 
		{
			response.setModelList(mapping);
			response.setResponse("TRUE");
			jsonData = cm.convert_to_json(response);
		}
		return jsonData;
	}

	@RequestMapping(value = "/getBsApplicationList", method = RequestMethod.GET)
	public @ResponseBody String getBsApplicationList(HttpSession session) 
	{
		String jsonData = null;
		User user = (User) session.getAttribute("USER");
		// CourtUserMapping court_no =
		// courtMasterService.getCourtMapping(user.getUm_id());
		// court_no.getCum_court_mid();

		List<Application> newApplicationList = scrutinyService.getBsApplicationList(user.getUm_id());
		ActionResponse<Application> response = new ActionResponse<Application>();

		if (newApplicationList != null && newApplicationList.size() != 0)
			response.setResponse("TRUE");
		
		response.setModelList(newApplicationList);
		jsonData = cm.convert_to_json(response);
		return jsonData;
	}
	
	@RequestMapping(value = "/getRegistarApplicationList	", method = RequestMethod.GET)
	public @ResponseBody String getRegistarApplicationList(HttpSession session) {
		String jsonData = null;
		User user = (User) session.getAttribute("USER");
		// CourtUserMapping court_no =
		// courtMasterService.getCourtMapping(user.getUm_id());
		// court_no.getCum_court_mid();

		List<Application> RGApplicationList = scrutinyService.getRegistarApplicationList(user.getUm_id());
		ActionResponse<Application> response = new ActionResponse<Application>();
		if (RGApplicationList != null && RGApplicationList.size() != 0)
			
			response.setResponse("TRUE");
			response.setModelList(RGApplicationList);
			jsonData = cm.convert_to_json(response);
		return jsonData;
	}
	
	@RequestMapping(value = "/deleteSubApplication/{sb_ap_id}", method = RequestMethod.DELETE)
	@ResponseBody
	public String deleteSubApplication(@PathVariable("sb_ap_id") Long sb_ap_id,HttpSession session) {
		ActionResponse<SubApplication> response = new ActionResponse<SubApplication>();
		String jsonData = null;
		User u = (User) session.getAttribute("USER");
		//SubApplication sb = applicationService.getSubApplication(sb_ap_id);
		SubApplication subapp = scrutinyService.deleteSubApplication(u,sb_ap_id);
		if(subapp!=null)
		{
			response.setResponse("TRUE");
			jsonData = cm.convert_to_json(response);
		}
		return jsonData;
	}
	
	
	@RequestMapping(value = "/getAppRemark", method = RequestMethod.GET)
	@ResponseBody
	public String getAppRemark(HttpServletRequest request,HttpSession session) {
		String jsonData = null;
		Lookup lkStage = lookupService.getLookup("ECOURT_STAGE", "RETURN_TO_COUNCIL");
		ActionResponse<AppScrutionRemark> response = new ActionResponse<AppScrutionRemark>();
		String rcd_id1 = request.getParameter("rcd_id");
		Long rcd_id = Long.valueOf(rcd_id1);
		String remark = request.getParameter("remark");
		
		Application app=applicationService.getByPk(rcd_id);
		
		//RegisteredCaseDetails rcd = caseFileService.getRegisterCase(rcd_id);
		//RegisteredCaseDetails rcd= new RegisteredCaseDetails();
		ApplicationStage as=new ApplicationStage();
		//CaseFileStage rfs = new CaseFileStage();
		
		AppScrutionRemark appScrutionRemark = new AppScrutionRemark();
		//ScrutionRemark scrutionremark = new ScrutionRemark();
		User user = (User) session.getAttribute("USER");
		try {
			appScrutionRemark.setAsr_ap_mid(rcd_id);
			appScrutionRemark.setAsr_remrk(remark);
			appScrutionRemark.setAsr_cr_date(new Date());
			appScrutionRemark.setAsr_stage(lkStage.getLk_id());;
			appScrutionRemark =scrutinyService.saveAppscrutionremark(appScrutionRemark);
			
			as.setAs_ap_mid(rcd_id);
			as.setAs_cr_date(new Date());
			as.setAs_cr_by(user.getUm_id());
			as.setAs_stage_lid(lkStage.getLk_id());
			
			app.setAp_assign_to(app.getAp_cr_by());
			app.setAp_stage_lid(lkStage.getLk_id());
			//as =caseFileStageService.save(as);
			  as=applicationService.saveApplicationStage(as);
			
			  applicationService.save(app);
			//caseFileService.saveCaseDetails(rcd);
			
			response.setResponse("SUBMIT");
			response.setData("FILE RETURN TO COUNCIL");
			System.out.println(as+"Parin _______________-+"+appScrutionRemark);
		} catch (Exception e) {
			response.setResponse("");
			// TODO: handle exception
		}
		
		jsonData = cm.convert_to_json(response);
		
		return jsonData;
	}
	
	

	@RequestMapping(value = "/getStampRemark", method = RequestMethod.GET)
	@ResponseBody
	public String getStampRemark(HttpServletRequest request,HttpSession session) {
		String jsonData = null;
		Lookup lkStage = lookupService.getLookup("ECOURT_STAGE", "RETURN_TO_COUNCIL");
		ActionResponse<ScrutionRemark> response = new ActionResponse<ScrutionRemark>();
		String rcd_id1 = request.getParameter("rcd_id");
		Long rcd_id = Long.valueOf(rcd_id1);
		String remark = request.getParameter("remark");
		RegisteredCaseDetails rcd = caseFileService.getRegisterCase(rcd_id);
		//RegisteredCaseDetails rcd= new RegisteredCaseDetails();
		CaseFileStage rfs = new CaseFileStage();
		ScrutionRemark scrutionremark = new ScrutionRemark();
		User user = (User) session.getAttribute("USER");
		try {
			scrutionremark.setSr_rcd_mid(rcd_id);
			scrutionremark.setSr_remrk(remark);
			scrutionremark.setSr_cr_date(new Date());
			scrutionremark.setSr_stage(lkStage.getLk_id());;
			scrutionremark =scrutinyService.savescrutionremark(scrutionremark);
			
			rfs.setRcs_rcd_mid(rcd_id);
			rfs.setRcs_cr_date(new Date());
			rfs.setRcs_cr_by(user.getUm_id());
			rfs.setRcs_stage_lid(lkStage.getLk_id());
			
			rcd.setRcd_assign_to(rcd.getRcd_cr_by());
			rcd.setRcd_stage_lid(lkStage.getLk_id());
			rfs =caseFileStageService.save(rfs);
			caseFileService.saveCaseDetails(rcd);
			
			response.setResponse("SUBMIT");
			response.setData("FILE RETURN TO COUNCIL");
			System.out.println(rfs+"Parin _______________-+"+scrutionremark);
		} catch (Exception e) {
			response.setResponse("");
			// TODO: handle exception
		}
		
		jsonData = cm.convert_to_json(response);
		
		return jsonData;
	}
	
	@RequestMapping(value = "/getReturnToStamp", method = RequestMethod.GET)
	@ResponseBody
	public String getReturnToStamp(HttpServletRequest request,HttpSession session) {
		String jsonData = null;
		Lookup lkStage = lookupService.getLookup("ECOURT_STAGE", "RETURN_TO_COUNCIL");
		ActionResponse<ScrutionRemark> response = new ActionResponse<ScrutionRemark>();
		String rcd_id1 = request.getParameter("rcd_id");
		Long rcd_id = Long.valueOf(rcd_id1);
		String remark = request.getParameter("remark");
		RegisteredCaseDetails rcd = caseFileService.getRegisterCase(rcd_id);
		List<CaseFileStage> cfsPrev =caseFileStageService.getByStage(rcd.getRcd_id(), 1000066L);
		//RegisteredCaseDetails rcd= new RegisteredCaseDetails();
		CaseFileStage rfs = new CaseFileStage();
		ScrutionRemark scrutionremark = new ScrutionRemark();
		User user = (User) session.getAttribute("USER");
		try {
			scrutionremark.setSr_rcd_mid(rcd_id);
			scrutionremark.setSr_remrk(remark);
			scrutionremark.setSr_cr_date(new Date());
			scrutionremark.setSr_stage(1000082L);;
			scrutionremark =scrutinyService.savescrutionremark(scrutionremark);
			
			rfs.setRcs_rcd_mid(rcd_id);
			rfs.setRcs_cr_date(new Date());
			rfs.setRcs_cr_by(user.getUm_id());
			rfs.setRcs_stage_lid(1000082L);
			
			rcd.setRcd_assign_to(cfsPrev.get(0).getRcs_cr_by());
			rcd.setRcd_stage_lid(1000082L);
			rfs =caseFileStageService.save(rfs);
			caseFileService.saveCaseDetails(rcd);
			
			response.setResponse("SUBMIT");
			response.setData("FILE RETURN TO Stamp Reporter");
			System.out.println(rfs+"Parin _______________-+"+scrutionremark);
		} catch (Exception e) {
			response.setResponse("");
			// TODO: handle exception
		}
		
		jsonData = cm.convert_to_json(response);
		
		return jsonData;
	}
}
