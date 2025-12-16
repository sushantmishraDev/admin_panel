package com.dms.controller;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

import com.dms.model.ActionResponse;
import com.dms.model.Advocate;
import com.dms.model.DefectRemovalByOrder;
import com.dms.model.LoginLog;
import com.dms.model.Lookup;
import com.dms.model.ObjectMaster;
import com.dms.model.Register;
import com.dms.model.User;
import com.dms.model.UserRole;
import com.dms.service.AdvocateService;
import com.dms.service.LookupService;
import com.dms.service.ScrutinyService;
import com.dms.service.UserRoleService;
import com.dms.service.UserService;
import com.dms.utility.GlobalFunction;
import com.dms.validation.RegisterValidation;
import com.dms.validation.Validator;


@Controller
public class LoginController extends HttpServlet {

	@Autowired 
	private UserService userService;
	
	@Autowired 
	private ScrutinyService scrutinyService;
	
	@Autowired 
	private AdvocateService advocateService;
	
	@Autowired 
	private UserRoleService urService;
	
	@Autowired 
	private LookupService lookupService;
	
	@Autowired  
	private MessageSource messageSource;
	
	@Autowired
	private RegisterValidation registerValidation;
	@Autowired
	private UserRoleService userRoleService;
	GlobalFunction cm;
	private static final int DEFAULT_BUFFER_SIZE = 10240; // 10KB.
    private String filePath;
    public void init() throws ServletException {
        this.filePath = "/pics/latest";
    }
	public LoginController()
	{
		userService = new UserService();
		cm = new GlobalFunction();
	}
	
	
/*	@RequestMapping(value = "login")
	public String ecourt() {	    	
		
		return "/ecourt/login";
	}*/
	
	
	
	
	@RequestMapping(value = "/dms/login")
	public String login() {	    	
		
		return "/dms/login";
	}

	@RequestMapping(value = "/user/validateAdvocate", method = {RequestMethod.POST})
	public @ResponseBody String validateAdvocate(@RequestBody Register register) {
		String jsonData="";
		ActionResponse<Advocate> response=new ActionResponse<Advocate>();
			//check if aor already exist in advocates
				// if false return advocate does not exist
				// if true return details of advocate
			Advocate adv=advocateService.getByRollNo(register);
			User u=userService.getUserByUsername(register.getRollNo());
			if(u.getUm_id()!=null){
				Map<String, List> error = new HashMap<String, List>();
				List<String> errorList = new ArrayList<String>();
				Validator validation=new Validator();
				error=validation.getError();
				errorList.add("Record already exist");
				error.put("advocate", errorList);
				response.setDataMapLists(error);
				response.setResponse("FALSE");
				response.setData("Record already exist");
			}else
			{
				if(adv.getAdv_id()==null)
				{
					Map<String, List> error = new HashMap<String, List>();
					List<String> errorList = new ArrayList<String>();
					Validator validation=new Validator();
					error=validation.getError();
					errorList.add("Record does not exist");
					error.put("advocate", errorList);
	
					response.setDataMapLists(error);
					response.setResponse("FALSE");
					response.setData("Record does not exist");
				}else{
					response.setResponse("TRUE");
					response.setModelData(adv);
				}
			}
			jsonData=cm.convert_to_json(response);
		return jsonData;
	}
	
	@RequestMapping(value = "/user/register", method = {RequestMethod.POST})
	public @ResponseBody String register(@RequestBody Register register,HttpServletRequest request) {	 
		String jsonData="";
		ActionResponse<Register> response=new ActionResponse<Register>();
		response = registerValidation.doValidation(register);
		 if(response.getResponse()=="TRUE"){
			 User user=new User();
			 user.setPassword(cm.md5encryption(register.getPassword()));
			 user.setUm_fullname(register.getName());
			 user.setUsername(register.getUsername());
			 user.setCr_by(1L);
			 user.setCr_date(new Date());
			 String ipaddress = request.getRemoteAddr();
			 user.setUm_ipaddress(ipaddress);
			 user = userService.save(user);
			 if(user.getUm_id()!=null){
				 String role="";
				 if(register.getType().equals("aor"))
					 role="Advocate";
				 if(register.getType().equals("inperson"))
					 role="InPerson";
				 
				 Lookup lkRole=lookupService.getAllByLongname(role);
					 
				UserRole ur = new UserRole();			
				
				ur.setUr_um_mid(user.getUm_id());
				ur.setUr_role_id(lkRole.getLk_id());
				ur.setUr_cr_date(new Date());
				ur.setUr_rec_status(1);
				
				urService.save(ur);
			 }
			 response.setData("Your account has been created, please click on below link to Sign In.");
		 }
		// check type of user
			// if true check in users table
					//if true then return user already exist
					//if false then return details of advocate
		// if inperson check if same username exist in db
		
		jsonData=cm.convert_to_json(response);	
		return jsonData;
	}
	
	@RequestMapping(value = "/dms/logout", method = {RequestMethod.GET,RequestMethod.POST})
	public String logout(HttpSession session) {	 
		session.removeAttribute("USER");
		return "redirect:/";
	}
	
	
                  /*   Vijay Chaurasiya          */
	@RequestMapping(value = "/dms/userlogin", method = RequestMethod.POST, 
		    consumes = {"application/json;charset=UTF-8"}, 
		    produces = {"application/json;charset=UTF-8"})
		public @ResponseBody String userLogin(@RequestBody User user, HttpSession session, HttpServletRequest request) throws ParseException {

		    ActionResponse<User> response = new ActionResponse<>();	    
		    ActionResponse<ObjectMaster> response2 = new ActionResponse<>();
		    String result = "";
		    String otpTmpId ="";
		    // Validate user credentials
		    user = userService.validateLogin(user.getUsername(), user.getPassword());
		    if (user == null || user.getUm_id() == null) {
		        response.setResponse("FALSE");
		        response.setData("Username or Password is invalid");
		        return cm.convert_to_json(response);
		    }

		    Date currentDate = new Date();
		    Date lastPassUpdateDate = (user.getUm_pass_update_date() != null)
		            ? user.getUm_pass_update_date()
		            : user.getCr_date();

		    long diffInMillis = currentDate.getTime() - lastPassUpdateDate.getTime();
		    long diffInDays = diffInMillis / (1000 * 60 * 60 * 24);
		    System.out.println("Password age (days): " + diffInDays);
		   
		    // ========================= Password Policy =========================
		    if (diffInDays >= 80 && diffInDays < 90) {
		        // Send reminder to update password
		    	 long remainingDays = 90 - diffInDays;	     
		        response.setResponse("TRUE");	
		        response.setMsg(" Your password will expire in " + remainingDays + " days. Please update your password otherwise your account will be deactivated.");
	 	             	       
		    } 	  
		     if (diffInDays > 90) {
		        // Block user
		        user.setUm_rec_status(2);
		        userService.update(user);
		        System.out.println("🚫 Account blocked. Password expired over 90 days ago.");
		        response.setResponse("FALSE");
		        response.setData("Your account is blocked due to inactivity. Please contact admin.");
		        return cm.convert_to_json(response);
		    }
		 
		    // Log login
		    LoginLog loginLog = new LoginLog();
		    loginLog.setLl_login_time(currentDate);
		    loginLog.setLl_user_mid(user.getUm_id());
		    loginLog.setLl_ip_address(request.getRemoteAddr());
		    userService.saveLog(loginLog);

		    // Fetch user objects and DRP status
		    List<DefectRemovalByOrder> defectRemovalByOrder = scrutinyService.getDrp(user.getUm_id());
		    user = userService.getByuserid(user.getUm_id());
		    user.setDrpStatus(!defectRemovalByOrder.isEmpty());

		    List<ObjectMaster> obList = userService.getUserObjects(user.getUm_id());
		    session.setAttribute("USER", user);
		    session.setAttribute("ob_list", obList);

		    response.setResponse("TRUE");
		    response.setModelData(user);
		    response2.setModelList(obList);

		    // Redirect based on role
		    String role = user.getUserroles().get(0).getLk().getLk_longname();
		    response.setData(role.equalsIgnoreCase("Admin") ? "admin/home" : "scrutiny/home");
		  
		    result = cm.convert_to_json(response);
		    return result;
		}
	
	@RequestMapping(value = "/views/landingPage")
	public String index(Model model, HttpSession session) {
		User user = new User();
		return "/views/dashboard";
	}
	
	@RequestMapping(value = "/views/securityQuestion")
	public String index2(Model model, HttpSession session) {
	//	User user = new User();

		return "/views/securityQuestion";
	}
	@RequestMapping(value = "/dms/userFagPass", method = RequestMethod.POST, consumes = { "application/json;charset=UTF-8" }, produces = { "application/json;charset=UTF-8" })	
	public @ResponseBody String userFagPass(@RequestBody User user,HttpSession session) {
		//System.out.println("call user login");
		String result = " ";

		user = userService.validateUser(user.getUsername());	
		ActionResponse <User> response = new ActionResponse();		
		ActionResponse <ObjectMaster> response2 = new ActionResponse();
		if(user.getUm_id() != null){	
			user = userService.getByuserid(user.getUm_id());
			
		 List<ObjectMaster>	ob_list = userService.getUserObjects(user.getUm_id());
			
			session.setAttribute("USER", user);	
			response.setResponse("TRUE");
			response.setModelData(user);
			response2.setModelList(ob_list);
			session.setAttribute("ob_list", ob_list);
			response.setData("User logged in successfully");
		}else{
			response.setResponse("FALSE");
			response.setData("Please Enter correct Username");
		}		
		result = cm.convert_to_json(response);
		//System.out.println(result);
		return result;
	}
	
	@RequestMapping(value = "/views/forgetPassword")
	public String index3(Model model, HttpSession session) {
	//	User user = new User();

		return "/views/forgetPassword";
	}
	
	
	//ecourt
	@RequestMapping(value="/ecourt/login")
	public String ecourtlogin() {	    	
		
		return "/ecourt/login";
	}

	
	@RequestMapping(value="/ecourt/createaccountinperson")
	public String ecourtcreateinpersonaccount() {	    	
		
		return "/ecourt/createaccountinperson";
	}
}

 