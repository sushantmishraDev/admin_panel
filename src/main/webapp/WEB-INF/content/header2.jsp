<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ page import="java.util.List" %>
<%@ page import="com.dms.model.ObjectMaster"%>
<%@ page import="com.dms.model.User"%>	
 
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html ng-app="EDMSApp">
<head>
<link rel="icon" href="${pageContext.request.contextPath}/images/favicon.ico"/>
<link rel='stylesheet' href='${pageContext.request.contextPath}/css/bootstrap/angular-datepicker.css'>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>Allahabad High Court Admin Panel</title>

 <%@ include file="style.jsp"%>
<%@ include file="script.jsp"%>
</head>
<body>
<% 
User user = null;
if(session.getAttribute("USER")!=null)
	 user = (User)session.getAttribute("USER");
String unsername =user.getUsername();
String role=user.getUserroles().get(0).getLk().getLk_longname();
System.out.println("Role name="+role);
String url=request.getRequestURL()+"";


String home="";
String casefile="";
String caveat="";
String applications="";
String upload="";
String scrutinycase="";
String scrutinycasesupervisor="";
String scrutinycaveat="";
String scrutinyapplication="";
String bsscrutinyapplication="";
String olreport="";
String registar="";
String manageApplication="";
String report="";
String userReport="";
String caseFileReport=" ";
String manageCaveat="";
String reportedCase="";
String datewiseReported="";
String supervisorDefect="";
String manageUser="";
String defectBack="";
String enquiryCase="";
String caseReallocate="";
String printApplications="";
String defectRemoval="";
String returnByCasefiling="";
String sectionReport="";
String datewiseAppReported="";
String logincountReported="";

String appReallocate="";

String uri=(String) request.getAttribute("javax.servlet.forward.request_uri");

if(uri.equals("/adminpanel/user/manageUser"))
manageUser="active";
if(uri.equals("/adminpanel/admin/reports/userReport"))
	userReport="active";
if(uri.equals("/adminpanel/admin/reports/casereports/casefilereports")) // vijay 
	caseFileReport="active";
if(uri.equals("/adminpanel/admin/reports/sectionReport"))
	sectionReport="active";
if(uri.equals("/adminpanel/admin/reports/manage"))
	report="active";
if(uri.equals("/adminpanel/admin/reports/datewiseReport"))
	datewiseReported="active";
if(uri.equals("/adminpanel/admin/reports/datewiseAppReport"))
	datewiseAppReported="active";

if(uri.equals("/adminpanel/admin/reports/logincountReport"))
	logincountReported="active";

if(uri.equals("/adminpanel/admin/home"))
	home="active";
if(uri.equals("/adminpanel/casefile/enquiryCase"))
	enquiryCase="active";
if(uri.equals("/adminpanel/casefile/manage"))
	casefile="active";
if(uri.equals("/adminpanel/casefile/reportedByStaff"))
	reportedCase="active";
if(uri.equals("/adminpanel/caveat/manage"))
	caveat="active";
if(uri.equals("/adminpanel/application/manage"))
	applications="active";
if(uri.equals("/adminpanel/application/printApplication"))
	printApplications="active";
if(uri.equals("/adminpanel/upload/manage"))
	applications="active";
if(uri.equals("/adminpanel/scrutiny/cases"))
	scrutinycase="active";
if(uri.equals("/adminpanel/scrutiny/defectRemovalScrutiny"))
	defectRemoval="active";
if(uri.equals("/adminpanel/scrutiny/supervisorDefect"))
	supervisorDefect="active";
if(uri.equals("/adminpanel/scrutiny/casesAssignment"))
	scrutinycasesupervisor="active";
if(uri.equals("/adminpanel/scrutiny/caveats"))
	scrutinycaveat="active";
if(uri.equals("/adminpanel/scrutiny/applications"))
	scrutinyapplication="active";
if(uri.equals("/adminpanel/scrutiny/manageApplication"))
	manageApplication="active";
if(uri.equals("/adminpanel/olreport/manage"))
	olreport="active";
if(uri.equals("/adminpanel/scrutiny/bsapplications"))
	bsscrutinyapplication="active";
if(uri.equals("/adminpanel/scrutiny/registar"))
	registar="active";
if(uri.equals("/adminpanel/scrutiny/manageCaveat"))
	registar="active";
if(uri.equals("/adminpanel/scrutiny/defectBack"))
	caseReallocate="active";
if(uri.equals("/adminpanel/scrutiny/applicationPriority"))
	appReallocate="active";





%>
<div id="page-container" class="fade page-sidebar-fixed page-header-fixed">
		<!-- begin #header -->
		<div id="header" class="header navbar navbar-default navbar-fixed-top">
			<!-- begin container-fluid -->
			<div class="container-fluid">
				<!-- begin mobile sidebar expand / collapse button -->
				<div class="navbar-header">
					<a href="index.html" class="navbar-brand"><span class="navbar-logo"></span>Allahabad High Court e-Filing</a>
				</div>
				<!-- end mobile sidebar expand / collapse button -->
				
				<!-- begin header navigation right -->
				<ul class="nav navbar-nav navbar-right">
					<li class="dropdown navbar-user">
						<a href="javascript:;" class="dropdown-toggle" data-toggle="dropdown">
							<img src="${pageContext.request.contextPath}/assets/img/user-13.jpg" alt="" /> 
							<span class="hidden-xs"><%=user.getUm_fullname() %>(<%=role%>)</span> <b class="caret"></b>
						</a>
						<ul class="dropdown-menu animated fadeInLeft">
							<li><a href="${pageContext.request.contextPath}/dms/logout">Log Out</a></li>
							<li><a href="${pageContext.request.contextPath}/user/edit">Edit Profile</a></li>
						</ul>
					</li>
				</ul>
				<!-- end header navigation right -->
			</div>
			<!-- end container-fluid -->
		</div>
		<!-- end #header -->
		
		<!-- begin #sidebar -->
		<div id="sidebar" class="sidebar">
			<!-- begin sidebar scrollbar -->
			<div data-scrollbar="true" data-height="100%">
				
				<ul class="nav">
				
				<% if(role.equals("Case Enquiry")){ %>
						 <li class="has-sub <%=enquiryCase %>">
						<a href="${pageContext.request.contextPath}/casefile/enquiryCase">
						<i class="fa fa-file-o"></i>
							<span>Cases Enquiry</span>
					    </a>
					</li>
					
					<% } %>
					
					<% if(role.equals("ComputerTeam")){ %>
						 <li class="has-sub <%=manageUser %>">
                   <a href="${pageContext.request.contextPath}/user/manage">
                 <i class="fa fa-home"></i>
                  <span>Manage User</span>
                    </a>
                      </li>
					
					<% } %>
					<% if(role.equals("ApplicationSuperVisor")){ %>
					<li class="has-sub <%=appReallocate %>">
						<a href="${pageContext.request.contextPath}/scrutiny/applicationPriority">
						<!-- <i class="fa fa-home"></i> -->
							<span>Applications</span>
					    </a>
					</li>
			
			<% } %>
				<% if(role.equals("Admin")){ %>
					
					<li class="has-sub <%=home %>">
						<a href="${pageContext.request.contextPath}/admin/home">
						<i class="fa fa-home"></i>
							<span>Home</span>
					    </a>
					</li>
					
					<li class="has-sub <%=appReallocate %>">
						<a href="${pageContext.request.contextPath}/scrutiny/applicationPriority">
						<i class="fa fa-home"></i>
							<span>App prrioe</span>
					    </a>
					</li>
					<li class="has-sub <%=manageUser %>">
                   <a href="${pageContext.request.contextPath}/user/manage">
                 <i class="fa fa-home"></i>
                  <span>Manage User</span>
                    </a>
                      </li>
                      <li class="has-sub <%=enquiryCase %>">
						<a href="${pageContext.request.contextPath}/casefile/enquiryCase">
						<i class="fa fa-file-o"></i>
							<span>Cases Enquiry</span>
					    </a>
					</li>
					<li class="has-sub <%=casefile %>">
						<a href="${pageContext.request.contextPath}/casefile/manage">
						<i class="fa fa-file-o"></i>
							<span>Cases</span>
					    </a>
					</li>
					<li class="has-sub <%=report %>">
						<a href="${pageContext.request.contextPath}/reports/caseGeneratedReport">
						<i class="fa fa-file-o"></i>
							<span>Case No Allocation Report </span>
					    </a>
					</li>
					<li class="has-sub <%=caveat %>">
						<a href="${pageContext.request.contextPath}/caveat/manage">
						<i class="fa fa-file-o"></i>
							<span>Caveats</span>
							</a>
					</li>
					<li class="has-sub <%=applications %>">
						<a href="${pageContext.request.contextPath}/application/manage">
						<i class="fa fa-file-o"></i>
							<span>Applications</span>
							</a>
					</li>
					<li class="has-sub <%=olreport %>">
						<a href="${pageContext.request.contextPath}/olreport/manage">
						<i class="fa fa-file-o"></i>
							<span>Office Liquidator Report</span>
					    </a>
					</li>
					 <li class="has-sub <%=report %>">
						<a href="${pageContext.request.contextPath}/reports/manage">
						<i class="fa fa-file-o"></i>
							<span>Report </span>
					    </a>
					</li>
					<li class="has-sub <%=report %>">
						<a href="${pageContext.request.contextPath}/reports/datewiseReport">
						<i class="fa fa-file-o"></i>
							<span>Datewise Report </span>
					    </a>
					</li>
					
					<li class="has-sub <%=report %>">
						<a href="${pageContext.request.contextPath}/reports/logincountReport">
						<i class="fa fa-file-o"></i>
							<span>Login Log Report </span>
					    </a>
					</li>
					
					
					
					<li class="has-sub <%=datewiseAppReported %>">
						<a href="${pageContext.request.contextPath}/reports/datewiseAppReport">
						<i class="fa fa-file-o"></i>
							<span>Application Datewise Report </span>
					    </a>
					</li>
					
					
					<li class="has-sub <%=userReport %>">
						<a href="${pageContext.request.contextPath}/reports/userReport">
						<i class="fa fa-file-o"></i>
							<span>User Report </span>
					    </a>
					</li>
					<li class="has-sub <%=caseFileReport %>">           <!-- Vijay  -->
						<a href="${pageContext.request.contextPath}/reports/caseFileReport">
						<i class="fa fa-file-o"></i>
							<span>Case File Report </span>
					    </a>
					</li>
					<% } %>
					
								<% if(role.equals("EcourtTeam")){ %>
					
                      <li class="has-sub <%=enquiryCase %>">
						<a href="${pageContext.request.contextPath}/casefile/enquiryCase">
						<i class="fa fa-file-o"></i>
							<span>Cases Enquiry</span>
					    </a>
					</li>
					<li class="has-sub <%=casefile %>">
						<a href="${pageContext.request.contextPath}/casefile/manage">
						<i class="fa fa-file-o"></i>
							<span>Cases</span>
					    </a>
					</li>
					<li class="has-sub <%=caveat %>">
						<a href="${pageContext.request.contextPath}/caveat/manage">
						<i class="fa fa-file-o"></i>
							<span>Caveats</span>
							</a>
					</li>
					<li class="has-sub <%=applications %>">
						<a href="${pageContext.request.contextPath}/application/manage">
						<i class="fa fa-file-o"></i>
							<span>Applications</span>
							</a>
					</li>
					<li class="has-sub <%=olreport %>">
						<a href="${pageContext.request.contextPath}/olreport/manage">
						<i class="fa fa-file-o"></i>
							<span>Office Liquidator Report</span>
					    </a>
					</li>
					 <li class="has-sub <%=report %>">
						<a href="${pageContext.request.contextPath}/reports/manage">
						<i class="fa fa-file-o"></i>
							<span>Report </span>
					    </a>
					</li>
					<% } %>
					<% if(role.equals("Civil_Admin") || role.equals("Criminal_Admin")){ %>
					 <li class="has-sub <%=enquiryCase %>">
						<a href="${pageContext.request.contextPath}/casefile/enquiryCase">
						<i class="fa fa-file-o"></i>
							<span>Cases Enquiry</span>
					    </a>
					</li>
					<li class="has-sub <%=caseReallocate %>">
						<a href="${pageContext.request.contextPath}/casefile/CaseReallocate">
						<i class="fa fa-file-o"></i>
							<span>Case Reallocate</span>
					    </a>
					</li>
					
					<li class="has-sub <%=manageUser %>">
                   <a href="${pageContext.request.contextPath}/user/manage">
                 <i class="fa fa-home"></i>
                  <span>Manage User</span>
                    </a>
                      </li>
					<%-- <li class="has-sub <%=enquiryCase %>">
						<a href="${pageContext.request.contextPath}/casefile/enquiryCase">
						<i class="fa fa-file-o"></i>
							<span>Print Petition/File</span>
					    </a>
					</li> --%>
					<% } %>
					<% if(role.equals("CriminalCaseSupervisor") || role.equals("CivilCaseSupervisor")){ %>
					<li class="has-sub <%=scrutinycasesupervisor %>">
						<a href="${pageContext.request.contextPath}/scrutiny/casesAssignment">
						<i class="fa fa-file-o"></i>
							<span>Fresh Assignment</span>
					    </a>
					</li>
					
					<li class="has-sub <%=defectBack %>">
						<a href="${pageContext.request.contextPath}/scrutiny/defectBack">
						<i class="fa fa-file-o"></i>
							<span>Re-Submit Assignment</span>
					    </a>
					</li>
					<li class="has-sub <%=reportedCase %>">
						<a href="${pageContext.request.contextPath}/casefile/reportedByStaff">
						<i class="fa fa-file-o"></i>
							<span>Reported By Staff</span>
					    </a>
					</li>
					<li class="has-sub <%=enquiryCase %>">
						<a href="${pageContext.request.contextPath}/casefile/enquiryCase">
						<i class="fa fa-file-o"></i>
							<span>Print Petition/File</span>
					    </a>
					</li>
					
					<li class="has-sub <%=sectionReport %>">
						<a href="${pageContext.request.contextPath}/reports/sectionReport">
						<i class="fa fa-file-o"></i>
							<span>Report </span>
					    </a>
					</li>
					<%-- <li class="has-sub <%=enquiryCase %>">
						<a href="${pageContext.request.contextPath}/casefile/enquiryCase">
						<i class="fa fa-file-o"></i>
							<span>Print Petition/File</span>
					    </a>
					</li> --%>
					<% } %>
					<% if(role.equals("CaseScrutiny")){ %>
					<li class="has-sub <%=scrutinycase %>">
						<a href="${pageContext.request.contextPath}/scrutiny/cases">
						<i class="fa fa-file-o"></i>
							<span>Case</span>
					    </a>
					</li>
					<li class="has-sub <%=defectRemoval %>">
						<a href="${pageContext.request.contextPath}/scrutiny/defectRemovalScrutiny">
						<i class="fa fa-file-o"></i>
						<%
						System.out.println(user.getDrpStatus());
						if(user.getDrpStatus()){
							
							%>
							<span style="color:Red">Defect Removal by Court Order</span>
							<% 
						}
						else{
						%>
							<span>Defect Removal by Court Order</span>
							
							<% 
						}
						%>
					    </a>
					</li>
					<li class="has-sub <%=supervisorDefect %>">
						<a href="${pageContext.request.contextPath}/scrutiny/supervisorDefect">
						<i class="fa fa-file-o"></i>
							<span>Defected Case</span>
					    </a>
					</li>
					
					<li class="has-sub <%=returnByCasefiling %>">
						<a href="${pageContext.request.contextPath}/scrutiny/returnByFreshFiling">
						<i class="fa fa-file-o"></i>
							<span>Return By Fresh Filing</span>
					    </a>
					</li>
					<li class="has-sub <%=scrutinycaveat %>">
						<a href="${pageContext.request.contextPath}/scrutiny/caveats">
						<i class="fa fa-file-o"></i>
							<span>Caveat</span>
							</a>
					</li>
					
					<li class="has-sub <%=caveat %>">
						<a href="${pageContext.request.contextPath}/caveat/manage">
						<i class="fa fa-file-o"></i>
							<span>Caveat Search</span>
							</a>
					</li>
					<li class="has-sub <%=manageCaveat %>">
						<a href="${pageContext.request.contextPath}/scrutiny/manageCaveat">
						<i class="fa fa-file-o"></i>
							<span>Add Caveat No.</span>
							</a>
					</li>
					
					<% if(unsername.equals("7280")){ %>
					<li class="has-sub <%=bsscrutinyapplication %>">
						<a href="${pageContext.request.contextPath}/scrutiny/bsapplications">
						<i class="fa fa-file-o"></i>
							<span>Application</span>
							</a>
					</li>
					 
					<% } %>			
					<% } %>
					
					
					<% if(role.equals("CaseFiling")){ %>
						<li class="has-sub <%=casefile %>">
						<a href="${pageContext.request.contextPath}/casefile/manage">
						<i class="fa fa-file-o"></i>
							<span>Cases</span>
					    </a>
					</li>
					
					<li class="has-sub <%=report %>">
						<a href="${pageContext.request.contextPath}/reports/caseGeneratedReport">
						<i class="fa fa-file-o"></i>
							<span>Case No Allocation Report </span>
					    </a>
					</li>
					<%-- <li class="has-sub <%=enquiryCase %>">
						<a href="${pageContext.request.contextPath}/casefile/enquiryCase">
						<i class="fa fa-file-o"></i>
							<span>Print Petition/File</span>
					    </a>
					</li> --%>
					
					<% } %>
					
					
					
					<% if(role.equals("ApplicationScrutiny")){ %>
					<li class="has-sub <%=scrutinyapplication %>">
						<a href="${pageContext.request.contextPath}/scrutiny/applications">
						<i class="fa fa-file-o"></i>
							<span>Application</span>
						</a>
					</li>
					<li class="has-sub <%=manageApplication %>">
						<a href="${pageContext.request.contextPath}/scrutiny/manageApplication">
						<i class="fa fa-file-o"></i>
							<span>Add Application No.</span>
							</a>
					</li>
					
						<li class="has-sub <%=printApplications %>">
						<a href="${pageContext.request.contextPath}/application/printApplication">
						<i class="fa fa-file-o"></i>
							<span>Application Print</span>
							</a>
					</li>
					
					<% } %>
					<% if(role.equals("BSApplicationScrutiny")){ %>
					<li class="has-sub <%=bsscrutinyapplication %>">
						<a href="${pageContext.request.contextPath}/scrutiny/bsapplications">
						<i class="fa fa-file-o"></i>
							<span>Application</span>
							</a>
					</li>
					<li class="has-sub <%=manageApplication %>">
						<a href="${pageContext.request.contextPath}/scrutiny/manageApplication">
						<i class="fa fa-file-o"></i>
							<span>Add Application No.</span>
							</a>
					</li>
					<% } %>
					
					<% if(role.equals("REGISTAR")){ %>
					<li class="has-sub <%=registar %>">
						<a href="${pageContext.request.contextPath}/scrutiny/registar">
						<i class="fa fa-file-o"></i>
							<span>Application</span>
							</a>
					</li>
					<% } %>
					
					<!-- end sidebar minify button -->
				</ul>
				<!-- end sidebar nav -->
			</div>
			<!-- end sidebar scrollbar -->
		</div>
		
		<!-- end #sidebar -->
		
		<!-- begin #content -->
			
	<!-- ================== END PAGE LEVEL JS ================== -->

