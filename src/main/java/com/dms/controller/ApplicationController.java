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
import java.net.InetAddress;
import java.net.UnknownHostException;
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

import javax.servlet.ServletContext;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;

import org.apache.commons.codec.binary.Base64;
import org.apache.commons.io.FileUtils;
import org.codehaus.jackson.map.ObjectMapper;
import org.postgresql.jdbc2.ArrayAssistantRegistry;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.util.FileCopyUtils;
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
import com.dms.model.ActionResponse;
import com.dms.model.Application;
import com.dms.model.ApplicationCourtFee;
import com.dms.model.ApplicationStage;
import com.dms.model.ApplicationTypes;
import com.dms.model.ApplicationUploaded;
import com.dms.model.CSVUpload;
import com.dms.model.CSVUploadStage;
import com.dms.model.CSVUtils;
import com.dms.model.CaseFileDetail;
import com.dms.model.CaseFileStage;
import com.dms.model.CaseType;
import com.dms.model.CaseTypeChangeLog;
import com.dms.model.CivilT;
import com.dms.model.CourtFee;
import com.dms.model.CrimeDetails;
import com.dms.model.ImpugnedOrder;
import com.dms.model.IndexField;
import com.dms.model.Lookup;
import com.dms.model.PetitionUploaded;
import com.dms.model.PetitionerDetails;
import com.dms.model.RegisteredCaseDetails;
import com.dms.model.RespondentDetails;
import com.dms.model.Search;
import com.dms.model.SmsLog;
import com.dms.model.StampReporterData;
import com.dms.model.SubApplication;
import com.dms.model.User;
import com.dms.model.UserRole;
import com.dms.service.ApplicationService;
import com.dms.service.CSVUploadService;
import com.dms.service.CaseFileStageService;
import com.dms.service.LookupService;
import com.dms.service.UserRoleService;
import com.dms.service.UserService;
import com.dms.utility.GlobalFunction;
import com.lowagie.text.DocumentException;

import ecfws.EcfSWS;
import ecfws.EcfSWS_Service;

@Controller
@RequestMapping("/application")
public class ApplicationController 
{
	private GlobalFunction globalfunction;
	@Autowired
	ServletContext context;
	@Autowired
	private ApplicationService applicationService;
	
	
	@Autowired
	private CSVUploadService CSVUploadService;
	
	@Autowired
	private UserService userService;
	
	@Autowired
	private LookupService lookupService;
	
	@Autowired
	private UserRoleService userRoleService;
	
	@Autowired
	private CaseFileStageService caseFileStageService;
	
	private Integer uploadCount=0;
	public ApplicationController()
	{
		globalfunction = new GlobalFunction();
	}
	
	@RequestMapping(value = "/manage", method = RequestMethod.GET)
	public String Manage() {
		return "/application/manage";
	}
	
	@RequestMapping(value = "/printApplication", method = RequestMethod.GET)
	public String PrintApp() {
		return "/application/printApplication";
	}
	
	
	
	@RequestMapping(value = "/sendAppToCis", method = RequestMethod.POST)
	public @ResponseBody String sendAppToCis(@RequestBody Application app, HttpSession session) {
		String jsonData = null;
		ActionResponse<RegisteredCaseDetails> response = new ActionResponse<RegisteredCaseDetails>();
		
		
		Application application = applicationService.getByDiaryNo(app.getAp_diary_no());	
		
		
		
		Application application1 = applicationService.getByDiaryNo(app.getAp_diary_no());	
		
		
		List<ApplicationCourtFee> cf=applicationService.getCourtFee(application.getAp_id());
		
		application.setAcf_amount(cf.get(0).getAcf_amount());
		
		

		     
		    
		
		     
		   
		
		 
		
			
			
		
		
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


		 HttpEntity<Application> request1 = new HttpEntity<>(application, headers);
		 
		 String jsonData1 = globalfunction.convert_to_json(application);
		 
		 System.out.println("jsonData1");
		 System.out.println(jsonData1);
		 
		 String result=null;
		 /*String url="http://192.168.0.36:8080/EfilingCisIntegration/saveApp";*/
		 String url="http://localhost:8082/EfilingCisIntegration/saveApp";
		/* ResponseEntity<CaveatApi> cavRes=null;*/
		/* ResponseEntity<String> Res=null;*/
		 ResponseEntity<String> Res=null;
		 try {
		Res=restTemp.postForEntity(url, request1, String.class);
		String mv=Res.getBody();
		//String res=Res.getBody();
		ObjectMapper ob=new ObjectMapper();
		//caveatApi=ob.readValue(res, CaveatApi.class);
		 }
		 catch (Exception e) {
			result="api fail";
		}
			//send to api
			if(result!="api fail") {
				application.setAp_send_to_cis(true);
				response.setResponse("SUBMIT");
				response.setData("App Send to Cis");
				applicationService.save(application);
			}
			else {
				response.setResponse("Fails");
				response.setData("Fails to send proper deatls to CIS");
			}
			
		
			//cfs =updateCaseRegisteredStage(rcd.getRcd_id(), 1000042L, u.getUm_id());
			

		
	
		
		List<Application> rcdDetails = new ArrayList<Application>();
		ActionResponse<Application> rcdResponse = new ActionResponse<Application>();
		rcdResponse.setData(application);
		rcdDetails.add(application);
		
		
			/*response.setResponse("TRUE");
			response.setModelList(rcdDetails);
			response.setData(rcdResponse);*/
		
		jsonData = globalfunction.convert_to_json(response);
		return jsonData;
		
	}

	
	// end of code
	
	
	// get case from cis
	
	@RequestMapping(value = "/getAppNoYearCis", method = RequestMethod.POST)
	public @ResponseBody String getCaseNoYearCis(@RequestBody Application app, HttpSession session,HttpServletRequest request) {
		

		User u = (User) session.getAttribute("USER");
		ActionResponse<Application> response = new ActionResponse<Application>();
		Application applications=applicationService.getByDiaryNo(app.getAp_diary_no());
		String jsonData = null;
		UserRole urole = userRoleService.getByUserId(u.getUm_id());
		Long ur_roleId = urole.getUr_role_id();
		
		InetAddress ip;
		 String hostname;
		 String extraLko ="";
		 String url=null;
		 String defectTmpId=null;
		 String smsresponse="";
		 
		 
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
		
		String result=null;
		 HttpHeaders headers = new HttpHeaders();
		 headers.add("Authorization",encodedAuth);
		 headers.setContentType(MediaType.APPLICATION_JSON);
		 headers.setAccept(Collections.singletonList(MediaType.APPLICATION_JSON));
		 
		 int count =1;
			 Object[] app1=null;
			
			/* String urlApp="http://192.168.0.36:8080/EfilingCisIntegration/getAppNo/E"+applications.getAp_diary_no()+count;*/
			 String urlApp="http://localhost:8082/EfilingCisIntegration/getAppNo/E"+applications.getAp_diary_no()+count;
			 try {
				        HttpEntity<String> entity = new HttpEntity<String>(headers);
				        ResponseEntity<Object[]> res = restTemp.exchange(urlApp, HttpMethod.GET, entity, Object[].class);
				        app1=res.getBody();
				 }
				 catch (Exception e) {
					result="api fail";
				}
			 
			//Short appYear=(Short) app[1];
			 if(app1!=null) {
		applications.setAp_no((Integer) app1[0]);
		applications.setAp_year((Integer)app1[1]);
		if(applications.getSubApplication() != null) {
			for(SubApplication sub : applications.getSubApplication()) {
				count++;
				 /*urlApp="http://192.168.0.36:8080/EfilingCisIntegration/getAppNo/E"+applications.getAp_diary_no()+count;*/
				 urlApp="http://localhost:8080/EfilingCisIntegration/getAppNo/E"+applications.getAp_diary_no()+count;
					 try {
						        HttpEntity<String> entity = new HttpEntity<String>(headers);
						        ResponseEntity<Object[]> res = restTemp.exchange(urlApp, HttpMethod.GET, entity, Object[].class);
						        app1=res.getBody();
						 }
						 catch (Exception e) {
							result="api fail";
						}
			}
		}
	
		 
		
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
			jsonData = globalfunction.convert_to_json(response);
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
			jsonData = globalfunction.convert_to_json(response);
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
			 smsresponse =globalfunction.sendSMS(sms_url, advMob1, smstext,defectTmpId);
			 if(smsresponse.equals("1"))
			 {
				 smsLogHistory(advMob1, user1.getUm_id(), applications.getAp_id(),"A" ,smstext, request.getRemoteAddr());
			 }
			 
		}
		else {
			System.out.println("conditionnnnnnnnnnnn flaseeeee"+remote);
			 smsresponse =globalfunction.sendSMS(sms_url, advMob1, smstext,defectTmpId);
			 if(smsresponse.equals("1"))
			 {
				 smsLogHistory(advMob1, user1.getUm_id(), applications.getAp_id(),"A" ,smstext, request.getRemoteAddr());
			 }
			 
		}
		 }catch (Exception e) {
			e.printStackTrace();
		}
	 }
			 }
			 else {
				 response.setResponse("False");
					jsonData = globalfunction.convert_to_json(response);
			 }
		return jsonData;
	
	}

	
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
	
	public  void updateApplicationStage(Long ap_id, Long appStage,Long um_id)
	{
			ApplicationStage applicationStage = new ApplicationStage();
			applicationStage.setAs_ap_mid(ap_id);
			applicationStage.setAs_stage_lid(appStage);
			applicationStage.setAs_cr_by(um_id);
			applicationStage.setAs_cr_date(new Date());
			applicationService.saveApplicationStage(applicationStage);
	}
	
	
	
	
	
	
	@RequestMapping(value = "/getApplicationPrintListLoad", method = RequestMethod.POST)
	public @ResponseBody String getApplicationPrintListLoad(HttpSession session) {
		String jsonData = null;		
		List<Application> applications=new ArrayList<Application>();
				applications=applicationService.printAppFiles();
		ActionResponse<Application> response = new ActionResponse<Application>();

		
		if (applications != null && applications.size() != 0){
			response.setResponse("TRUE");
			response.setModelList(applications);
		}else{
			response.setResponse("FALSE");
			}
		
		jsonData = globalfunction.convert_to_json(response);

		return jsonData;
	}
	
	
	@RequestMapping(value = "/getApplicationPrintList", method = RequestMethod.POST)
	public @ResponseBody String getApplicationPrintList(@RequestBody Search search,HttpSession session) {
		String jsonData = null;
		
		User user=(User) session.getAttribute("USER");
		Long stageId=search.getStageId();
		String diary_no="";
		diary_no=search.getDiary_no();
		String stageDate=null;

		
		
		Long case_type = search.getCase_type_id();
		String case_no = search.getCase_no();
		Integer case_year = search.getCase_year();
		
		if(search.getStageDate()!=null)
		{
			SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
			stageDate = formatter.format(search.getStageDate());
		}
		
		String stageDate1=null;
		if(search.getStageDate1()!=null)
		{
			SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
			stageDate1 = formatter.format(search.getStageDate1());
		}
		List<Application> newDraftList = new ArrayList<Application>();
		Lookup lkreporting=lookupService.getLookup("ECOURT_STAGE", "REPORTING_DONE");
		
		List<Application> applications=new ArrayList<Application>();
		

		if (stageId == null && stageDate == null && stageDate1 == null && diary_no == null)
		{
			applications= applicationService.getByTypeNoYearNo(case_type, case_no, case_year);
			
		}
		else
		{
		if(diary_no!=null){
			Application a=applicationService.getByDiaryNo(diary_no);
			applications.add(a);
		}
		else{
				
				applications=applicationService.searchApplicationFiles(stageId,stageDate,stageDate1,user);
		
		}
		}
		ActionResponse<Application> response = new ActionResponse<Application>();

		
		if (applications != null && applications.size() != 0){
			response.setResponse("TRUE");
			response.setModelList(applications);
		}else{
			response.setResponse("FALSE");
			}
		
		jsonData = globalfunction.convert_to_json(response);

		return jsonData;
	}
	
	
	@RequestMapping(value = "/getApplicationList", method = RequestMethod.POST)
	public @ResponseBody String getCaseList(@RequestBody Search search,HttpSession session) {
		String jsonData = null;
		
		User user=(User) session.getAttribute("USER");
		Long stageId=search.getStageId();
		String diary_no="";
		diary_no=search.getDiary_no();
		String stageDate=null;

		
		
		Long case_type = search.getCase_type_id();
		String case_no = search.getCase_no();
		Integer case_year = search.getCase_year();
		
		if(search.getStageDate()!=null)
		{
			SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
			stageDate = formatter.format(search.getStageDate());
		}
		
		String stageDate1=null;
		if(search.getStageDate1()!=null)
		{
			SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
			stageDate1 = formatter.format(search.getStageDate1());
		}
		List<Application> newDraftList = new ArrayList<Application>();
		Lookup lkreporting=lookupService.getLookup("ECOURT_STAGE", "REPORTING_DONE");
		
		List<Application> applications=new ArrayList<Application>();
		

		if (stageId == null && stageDate == null && stageDate1 == null && diary_no == null)
		{
			applications= applicationService.getByTypeNoYearNo(case_type, case_no, case_year);
			
		}
		else
		{
		if(diary_no!=null){
			Application a=applicationService.getByDiaryNo(diary_no);
			applications.add(a);
		}
		else{
				
				applications=applicationService.searchApplicationFiles(stageId,stageDate,stageDate1,user);
		
		}
		}
		ActionResponse<Application> response = new ActionResponse<Application>();

		
		if (applications != null && applications.size() != 0){
			response.setResponse("TRUE");
			response.setModelList(applications);
		}else{
			response.setResponse("FALSE");
			}
		
		jsonData = globalfunction.convert_to_json(response);

		return jsonData;
	}
	@RequestMapping(value="/downloadCSV",method=RequestMethod.GET)
	public void downloadCaseFile(HttpServletRequest request,HttpServletResponse response,HttpSession session)
	{
		String date=request.getParameter("date");
		String case_no_generated=request.getParameter("case_no_generated");
		Lookup lkreporting=lookupService.getLookup("ECOURT_STAGE","REPORTING_DONE");
			List<Application> caseLists=applicationService.searchApplicationFilesForCSV(lkreporting.getLk_id());
		
			Lookup lookUp=lookupService.getLookUpObject("CSV_DOWNLOAD_PATH");
			String zip_download_path=lookUp.getLk_longname();
			Date date1 = new Date();
			SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
			String folder = "applications_"+formatter.format(date1);
			String dest_folder=zip_download_path+File.separator+folder;
			
			File destFolder = new File(dest_folder);
			
			if(!destFolder.exists())
			{
				destFolder.mkdir();
			}
			
			generateApplications(dest_folder,caseLists,lkreporting);
			generateCourtFees(dest_folder,caseLists);
			 try 
				{
		        	zipFolder(destFolder.getAbsolutePath(),destFolder.getAbsolutePath()+".zip");
				} 
				catch (Exception e) {
				    e.printStackTrace();
				}
		        
		        // to download file
		        try
		        {
		        response.setContentType("application/zip");  
		        PrintWriter out = response.getWriter();  
		        String filename = destFolder.getName()+".zip";   
		        String filepath = destFolder.getAbsolutePath()+".zip";  
		        response.setContentType("APPLICATION/OCTET-STREAM");   
		        response.setHeader("Content-Disposition","attachment; filename=\"" + filename + "\"");   
		          
		        FileInputStream fileInputStream = new FileInputStream(filepath);  
		                    
		        int i;   
		        while ((i=fileInputStream.read()) != -1) {  
		        out.write(i);   
		        }   
		        fileInputStream.close();   
		        out.close(); 
		        }catch(Exception e)
		        {
		        	e.printStackTrace();
		        }
			
	    }
	private void generateCourtFees(String dest_folder, List<Application> applications) {
		// TODO Auto-generated method stub
		String csvFile = dest_folder+File.separator+"courtfees.csv";
		try {
			FileWriter writer = new FileWriter(csvFile);


			//for header
			CSVUtils.writeLine(writer, Arrays.asList("DraftNo","DiaryNo", "ReceiptNo", "Amount","Date"));

			for (Application a : applications) {
				
				List<ApplicationCourtFee> fees=applicationService.getCourtFee(a.getAp_id());
				for (ApplicationCourtFee cf : fees) {
					
					SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");
					String courtFeeDate = formatter.format(cf.getAcf_date());
					List<String> list = new ArrayList<>();
					list.add(a.getAp_draft_no());
				    list.add(a.getAp_diary_no());
				    list.add(cf.getAcf_receipt_no());
				    list.add(cf.getAcf_amount().toString());
				    list.add(courtFeeDate);
				    CSVUtils.writeLine(writer, list);
				}
				//try custom separator and quote.
				//CSVUtils.writeLine(writer, list, '|', '\"');
			}

			writer.flush();
			writer.close();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}
	
	private void generateApplications(String dest_folder, List<Application> applications,Lookup lkreporting) {
		// TODO Auto-generated method stub
		String csvFile = dest_folder+File.separator+"applications.csv";
		
		Lookup lkdraftSubmit=lookupService.getLookup("ECOURT_STAGE","REPORTING_DONE");
		
        try {
			FileWriter writer = new FileWriter(csvFile);


			//for header
			CSVUtils.writeLine(writer, Arrays.asList("DraftNo","DiaryNo", "CaseType","CaseNo","CaseYear","ApplicationType","ApplicantName","ApplicantEmail","ApplicantMobile","Fullname","Username","DOF"));

			for (Application a : applications) {
				ApplicationStage apStage=applicationService.getApplicationStage(a.getAp_id(),lkdraftSubmit.getLk_id());
				ApplicationTypes applicationType=applicationService.getApplicationType(a.getAp_at_mid());
				SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");
				String createdDate = formatter.format(apStage.getAs_cr_date());
			    List<String> list = new ArrayList<>();
			    list.add(a.getAp_draft_no());
			    list.add(a.getAp_diary_no());			    
			    list.add(a.getCaseFileDetail().getCaseType().getCt_label());
			    list.add(String.valueOf(a.getCaseFileDetail().getFd_case_no()));
			    list.add(String.valueOf(a.getCaseFileDetail().getFd_case_year()));
			    list.add(String.valueOf(applicationType.getAt_code()));
			    list.add(a.getAp_applicant_name());
			    list.add(a.getAp_appl_email());
			    list.add(a.getAp_appl_mobile());
			    list.add(a.getUserMaster().getUm_fullname());
			    if(a.getUserMaster().getUserroles().get(0).getLk().getLk_longname().equals("Advocate"))
			    	list.add(a.getUserMaster().getUsername());
			    else
			    	list.add("");
			    list.add(createdDate);
			    CSVUtils.writeLine(writer, list);

				//try custom separator and quote.
				//CSVUtils.writeLine(writer, list, '|', '\"');
			}

			writer.flush();
			writer.close();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}
	public void zipFolder(String srcFolderPath, String zipPath) throws Exception 
    {
    	 File zipFile=new File(zipPath);
    	 final Path sourceFolderPath=Paths.get(srcFolderPath);
        final ZipOutputStream zos = new ZipOutputStream(new FileOutputStream(zipFile));
        Files.walkFileTree(sourceFolderPath, new SimpleFileVisitor<Path>()
        		{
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
	public @ResponseBody String create(MultipartHttpServletRequest request,HttpSession session) throws DocumentException 
	{
		this.uploadCount=0;
		ActionResponse<RegisteredCaseDetails> response = new ActionResponse();
		User u=(User) session.getAttribute("USER");
		String jsonData="";
		Lookup lookup=lookupService.getLookUpObject("CSV_UPLOAD_PATH");
		MultipartFile mpf = null;
    	Iterator<String> itr = request.getFileNames();
    	String csvPath="";
    	Date date = new Date();
		SimpleDateFormat formatter = new SimpleDateFormat("dd-MM-yyyy");
		String currentDate = formatter.format(date);
    	while (itr.hasNext()) 
		{
			mpf = request.getFile(itr.next());
			CSVUpload csvupload=new CSVUpload();
			csvupload.setCu_cr_by(u.getUm_id());
			csvupload.setCu_cr_date(date);
			csvupload.setCu_name(mpf.getName());
			csvupload.setCu_type("A");
			csvupload=CSVUploadService.save(csvupload);
			
			String filename="appl"+"_"+csvupload.getCu_id()+".csv";
			csvupload.setCu_name(filename);
			csvupload=CSVUploadService.save(csvupload);
			
			csvPath=lookup.getLk_longname() + File.separator +filename;
			try {
				FileCopyUtils.copy(mpf.getBytes(), new FileOutputStream(csvPath));
				updateCaseNo(csvPath,csvupload,u);
			}catch (IOException e) {
				e.printStackTrace();
			}
			
		}
    	String message=uploadCount+" no of files has been updated";
    	
    	response.setResponse("TRUE");
    	response.setData(message);
    	jsonData = globalfunction.convert_to_json(response);
		return jsonData;
	}
	private void updateCaseNo(String csvPath,CSVUpload csvupload,User u) {
		// TODO Auto-generated method stub
		 String csvFile = csvPath;
	        BufferedReader br = null;
	        String line = "";
	        String cvsSplitBy = ",";
	        Lookup lkcaseGenerated=lookupService.getLookup("ECOURT_STAGE", "CASE_NO_GENERATED");
	        try {

	            br = new BufferedReader(new FileReader(csvFile));
	            while ((line = br.readLine()) != null) {

	                // use comma as separator
	                String[] casefiles = line.split(cvsSplitBy);
	                //DraftNo,DiaryNo,ApplicationNo,ApplicationYear
	                System.out.println("DraftNo = " + casefiles[0] + " , applicationno=" + casefiles[2] + "]");
	                Application a=applicationService.getByDiaryNo(casefiles[1]);
	                ApplicationStage astemp=applicationService.getApplicationByStage(a.getAp_id(), 1000043L);
	                if(astemp==null){
	                a.setAp_no(Integer.parseInt(casefiles[2]));
	                a.setAp_year(Integer.parseInt(casefiles[3]));
	                a.setAp_stage_lid(lkcaseGenerated.getLk_id());
	                if(a.getAp_at_mid()!=3L || a.getAp_at_mid()!=25L || a.getAp_at_mid()!=42L || a.getAp_at_mid()!=46L){
	                a.setAp_source("V");
	                }
	                applicationService.save(a);
	                ApplicationStage as=new ApplicationStage();
	    			as.setAs_ap_mid(a.getAp_id());
	    			as.setAs_stage_lid(lkcaseGenerated.getLk_id());
	    			as.setAs_cr_by(u.getUm_id());
	    			as.setAs_cr_date(new Date());
	    			applicationService.saveApplicationStage(as);
	    			
	                CSVUploadStage csvstage=new CSVUploadStage();
	                csvstage.setCus_cu_mid(csvupload.getCu_id());
	                csvstage.setCus_file_id(a.getAp_id());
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
	@RequestMapping(value = "/getRegisterApplication", method = RequestMethod.GET)
	@ResponseBody
	public String getRegisterApplication(HttpServletRequest request) {

		String id = request.getParameter("docId");
		Application cav = null;

		Long doc = new Long(id);
		ActionResponse<Application> response = new ActionResponse<Application>();
		String jsonData = null;

		cav = applicationService.getRegisterApplication(doc);

		if (cav != null) {
			response.setResponse("TRUE");
			response.setModelData(cav);
			jsonData = globalfunction.convert_to_json(response);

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
		List<ApplicationCourtFee> response = null;
		
        final EcfSWS_Service service=new EcfSWS_Service();
		
		final EcfSWS port =service.getEcfSWSPort();

		Long doc = new Long(id);
		ActionResponse<ApplicationCourtFee> pd = new ActionResponse<ApplicationCourtFee>();
		String jsonData = null;

		response = applicationService.getApplicationCourtFee(doc);
		
		for(ApplicationCourtFee cf :response) {
		 try
         {
			 
	    
	    String reqDtls = port.ecfreq("ecfnicsws","96563666E69637377739",""
	    		+ "<ECFWTXN><TXNHDR><MSGVER>ECFSHCIL001</MSGVER><MSGTP>CERTRQ</MSGTP><SENDTM></SENDTM>"
	    		+ "</TXNHDR><CERTRQDTL><RCPTNO>"+cf.getAcf_receipt_no().toUpperCase()+"</RCPTNO></CERTRQDTL></ECFWTXN>");
	    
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
     System.out.println("STATUS: " + getCharacterDataFromElement(line));
   }
   if(status!=null)
   {
  	 pd.setData(status);
  	 cf.setStatus(status);
  	 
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
	public @ResponseBody String lockCourtFee(@RequestBody ApplicationCourtFee courtFee, HttpSession session) {
		
		User u = (User) session.getAttribute("USER");
		String jsonData=null;
		
		final EcfSWS_Service service=new EcfSWS_Service();
		
		ActionResponse<String> pd=new ActionResponse<>();
		
		final EcfSWS port =service.getEcfSWSPort();
		SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
		String stageDate = formatter.format(new Date());
		
		Application rcd=applicationService.getByPk(courtFee.getAcf_ap_mid());
		
		String [] arr=rcd.getAp_diary_no().split("_");
		
		String byUser=u.getUsername()+"-"+u.getUm_fullname();
		
		 try
         {
			 
			 String lock=port.ecflock("ecfnicsws", "96563666E69637377739", 
            		 "<ECFWTXN> <TXNHDR> <MSGVER>ECFSHCIL001</MSGVER> <MSGTP>LOCKRQ</MSGTP> <SENDTM>"+stageDate+"</SENDTM>"
            		 + " <LCKUSR>upcourtus</LCKUSR> <LCKBYNAME>"+byUser+"</LCKBYNAME> <DIRNO>"+rcd.getAp_diary_no()+"</DIRNO> <CERTTOT>1</CERTTOT> </TXNHDR> <LOCKTXN> <LOCKRQDTL> "
            		 + "<SRNO>1</SRNO> <RCPTNO>"+courtFee.getAcf_receipt_no().toUpperCase()+"</RCPTNO> <DIRYEAR>"+arr[1]+"</DIRYEAR> </LOCKRQDTL> </LOCKTXN> </ECFWTXN>");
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
     	 courtFee.setAcf_locked_by(byUser);
     	 courtFee.setAcf_locking_date(new Date());
     	 ApplicationCourtFee cf=applicationService.addCourtFee(courtFee);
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
	
	@RequestMapping(value="/getUploadedDocuments", method=RequestMethod.GET)
	@ResponseBody
	public String getUploadedDocuments(HttpServletRequest request)
	{
		String jsonData=null;
		String file_id=request.getParameter("ap_id");
		Long rcd_id=Long.valueOf(file_id);
		
		List<ApplicationUploaded> documentList=applicationService.getUploadedApplications(rcd_id);
		ActionResponse<ApplicationUploaded> response=new ActionResponse<ApplicationUploaded>();
		
		response.setModelList(documentList);
		response.setResponse("TRUE");
		
	     jsonData=globalfunction.convert_to_json(response);
	     return jsonData;
	}
	@RequestMapping(value = "/getApplicationTypes", method = RequestMethod.GET)
	@ResponseBody
	public String getApplicationTypes(HttpServletRequest request) {

		List<ApplicationTypes> app = null;

		ActionResponse<ApplicationTypes> response = new ActionResponse<ApplicationTypes>();
		String jsonData = null;

		app = applicationService.getApplicationTypes();

		if (app != null) {
			response.setResponse("TRUE");
			response.setModelList(app);
			jsonData = globalfunction.convert_to_json(response);

		}
		return jsonData;

	}
	@RequestMapping(value = "/getApplicationStages", method = RequestMethod.GET)
	public @ResponseBody String getCaseStages(HttpServletRequest request) {
		String jsonData="";
		String id = request.getParameter("docId");
		Long docId = new Long(id);
		ActionResponse<ApplicationStage> response=new ActionResponse<ApplicationStage>();
		List<ApplicationStage> stages=applicationService.getStages(docId);
		response.setData("TRUE");
		response.setModelList(stages);
		jsonData=globalfunction.convert_to_json(response);
		return jsonData;	
	}
	
	@RequestMapping(value="/copyApplicationFile",method=RequestMethod.GET)
	@ResponseBody
	public String copyApplicationFile(HttpServletRequest request)
	{
		String jsonData = null;
		ActionResponse<IndexField> response= new ActionResponse<IndexField>();
		
		String file_id=request.getParameter("ap_id");
		Long ap_id=Long.valueOf(file_id);
		
		List<ApplicationUploaded> documentList=applicationService.getUploadedApplications(ap_id);
		File source=null;
		if(documentList.size()==1)
		{
			String doc_name=documentList.get(0).getAu_document_name();
			
			/*Lookup lookUp=lookupService.getLookUpObject("APPLICATION_PATH");	
			String draft_path=lookUp.getLk_longname();
	
			File source = new File(draft_path+File.separator+doc_name);	
			String uploadPath = context.getRealPath("");
			
			doc_name="appl_"+doc_name;
			File dest = new File(uploadPath+"/uploads/"+doc_name);
	
			try {
				    FileUtils.copyFile(source, dest);
				    response.setResponse("TRUE");
				    response.setData(doc_name);
				} 
				catch (IOException e) {
				    e.printStackTrace();
				    response.setResponse("FALSE");
				    response.setData("Error in displaying file");
				}*/
			
			
			Lookup lookUp = lookupService.getLookUpObject("APPLICATION_PATH");
			Lookup lookUpBck=lookupService.getLookUpObject("APPLICATION_BCKUP_PATH");	
			String draft_path = lookUp.getLk_longname();
			String draft_path_bck=lookUpBck.getLk_longname();

			 source = new File(draft_path + File.separator + doc_name);
			if(!source.exists()) {
				source = new File(draft_path_bck + File.separator + doc_name);
			}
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
				response.setData("Error in displaying file");
			}
		}else
		{
			response.setResponse("FALSE");
			response.setData("File not found");
		}
		jsonData = globalfunction.convert_to_json(response);
		return jsonData;
	}

}
