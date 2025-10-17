package com.dms.controller;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

import javax.servlet.ServletContext;
import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.util.FileCopyUtils;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.multipart.MultipartHttpServletRequest;

import com.dms.model.ActionResponse;
import com.dms.model.Lookup;
import com.dms.model.OLReport;
import com.dms.model.User;
import com.dms.service.LookupService;
import com.dms.service.OLReportService;
import com.dms.utility.GlobalFunction;
import com.itextpdf.text.DocumentException;

@Controller
@RequestMapping("/olreport")
public class OLReportController {
	@Autowired
	ServletContext context;
	
	@Autowired
	private LookupService lookupService;
	
	@Autowired
	private OLReportService olReportService;
		
	private GlobalFunction globalfunction;
	
	public OLReportController() {
		// registrationPartyValidation = new RegistrationpartyValidation();
		globalfunction = new GlobalFunction();
	}
	@RequestMapping(value = "/manage", method = RequestMethod.GET)
	public String manage()
	{
		return "/olreport/manage";
	}
	@RequestMapping(value = "/getall", method = RequestMethod.GET)
	public @ResponseBody String getall()
	{
		ActionResponse<OLReport> response = new ActionResponse();
		String jsonData="";
		List<OLReport> olReports=olReportService.getAll();
		response.setModelList(olReports);
		response.setResponse("TRUE");
		jsonData=globalfunction.convert_to_json(response);
		return jsonData;
	}
	
	@RequestMapping(value = "/searchOLR", method = RequestMethod.POST)
	public @ResponseBody String searchOLR(@RequestBody OLReport olrreport, HttpSession session ) 
	{
		ActionResponse<OLReport> response = new ActionResponse();
		String jsonData="";
		
		List<OLReport> olReports=olReportService.getByAppNoYearDate(olrreport);
		response.setModelList(olReports);
		response.setResponse("TRUE");
		jsonData=globalfunction.convert_to_json(response);
		return jsonData;
	}
	
	@RequestMapping(value = "/viewdocument/{id}", method = RequestMethod.GET)
	public void copysubdocument(@PathVariable("id") Long ol_id,HttpServletRequest request,
		       HttpServletResponse response) throws IOException {
		
		OLReport olReport = olReportService.getByPK(ol_id);
		Lookup lookup=lookupService.getLookUpObject("OLREPORTPATH");
		String filename=lookup.getLk_longname()+File.separator+olReport.getOl_id()+"_"+olReport.getOl_year()+".pdf";
		System.out.println("filename="+filename);	
		File file = new File(filename);	
		response.setHeader("content-disposition", "inline" );
		response.setContentType("application/pdf");       
		response.setContentLength((int)file.length());
		  
		ServletOutputStream out = response.getOutputStream();
		FileInputStream stream = new FileInputStream(file);
		BufferedInputStream bis = new BufferedInputStream(stream);
		BufferedOutputStream bos = new BufferedOutputStream(out);
		  
		byte[] buff = new byte[2048];
		int bytesRead;
		  
		while(-1 != (bytesRead = bis.read(buff, 0, buff.length))) 
		{
		bos.write(buff, 0, bytesRead);
		}
		
		olReport.setRead_status(1);
		olReportService.save(olReport);
		bis.close();
		stream.close();
		bos.close();
		out.close();
	}
	
	@RequestMapping(value = "/resetStatus/{id}", method = RequestMethod.GET)
	public void resetStatus(@PathVariable("id") Long ol_id,HttpServletRequest request,HttpServletResponse response) throws IOException 
	{
		OLReport olReport = olReportService.getByPK(ol_id);
		olReport.setRead_status(1);
		olReportService.save(olReport);
		
	}
	
	
	@RequestMapping(value = "/remove/{id}", method = RequestMethod.GET)
	public void remove(@PathVariable("id") Long ol_id,HttpServletRequest request,HttpServletResponse response) throws IOException 
	{
		OLReport olReport = olReportService.getByPK(ol_id);
		olReport.setRead_status(0);
		olReportService.save(olReport);
		
	}
}
