<jsp:include page="../content/header2.jsp"></jsp:include>  
<%@ page import="java.util.List" %>
<%@ page import="com.dms.model.ObjectMaster"%>
<%@ page import="com.dms.model.User"%> 
<% 
User user = null;
if(session.getAttribute("USER")!=null)
	 user = (User)session.getAttribute("USER");

String role=user.getUserroles().get(0).getLk().getLk_longname();
System.out.println("Role name="+role);

%>
<div id="content" class="content">
  <div class="container-fluid" ng-controller="CaseFileController" >
  
			<div class="row">
			    <!-- begin col-12 -->
			        <!-- begin panel -->
                    <div class="panel panel-inverse">
                        <div class="panel-heading">
                            <div class="panel-heading-btn">
                                <a href="javascript:;" class="btn btn-xs btn-icon btn-circle btn-default" data-click="panel-expand"><i class="fa fa-expand"></i></a>                                
                            </div>
                            <h4 class="panel-title">View Case File Details</h4>
                        </div>
                        <div class="panel-body">
                            <div class="table-responsive">
                            <table id="data-table" st-table="displayedCollection"
							st-safe-src="masterdata"
							class="table table-striped table-bordered nowrap table-hover" width="100%">
								<thead>
									<tr>
									<% if(user.getUserroles().get(0).getLk().getLk_longname().equals("CaseFiling")){ %>
										<td ng-show ="caseHide">
										<select class="form-control" ng-model="search.stageId"
									 		ng-options="stage.lk_id as stage.lk_longname for stage in stages | filter : '!1000058' | filter : '!1000059' | filter : '!1000035' | filter : '!1000036'| filter : '!1000041'" ng-change="caseStageChange()">
											<option value="">Select Stage</option>
										</select>
										</td>
										<%} else { %>
										<td ng-show ="caseHide">
										<select class="form-control" ng-model="search.stageId"
									 		ng-options="stage.lk_id as stage.lk_longname for stage in stages | filter : '!1000058' | filter : '!1000059'" ng-change="caseStageChange()">
											<option value="">Select Stage</option>
										</select>
										</td>
										<%} %>
										<td ng-show ="searchbyCC">
										<select class="form-control"  id="hide" ng-model="search.other_hide" ng-change="hideOther()">
											<option value="">Select Case</option>
											<option value="hide">Search By Case Details</option>
										</select>
										</td>
										<td ng-show ="caseHide">
											<input type="text" class="form-control" placeholder="Diary No" ng-model="search.diary_no">
										</td>
										<td ng-show ="caseshow">
										 <select class="form-control" id="ct_id" name="ct_id" ng-model="search.case_type_id"
									 		ng-options="caseType.ct_id as caseType.ct_name for caseType in caseTypeList | orderBy:'ct_name'">
											<option value="">Select Case Type</option>
											</select>
										</td>
										
										<td ng-show ="caseshow">
											<input type="text" class="form-control" placeholder="Case No" ng-model="search.case_no">
										</td>
										<td ng-show ="caseshow">
											<input type="text" class="form-control" placeholder="Case Year" ng-model="search.case_year">
										</td>
										
										<td ng-show ="caseHide">
										From Date
										  <input type="text" class="form-control" datepicker-popup="{{format}}" name="stageDate" ng-model="search.stageDate" required is-open="stageDate" ng-disabled="true" max-date="maxDate"  datepicker-options="dateOptions" date-disabled="disabled(date, mode)" ng-required="true" close-text="Close" show-button-bar="false" />
				            			  <span class="input-group-addon" ng-click="open($event,'stageDate')"><i class="glyphicon glyphicon-calendar"></i></span>
										</td>
										<td ng-show ="caseHide">
										    To Date
										  <input type="text" class="form-control" datepicker-popup="{{format}}" name="stageDate1" ng-model="search.stageDate1" required is-open="stageDate1" ng-disabled="true" max-date="maxDate"  datepicker-options="dateOptions" date-disabled="disabled(date, mode)" ng-required="true" close-text="Close" show-button-bar="false" />
				            			  <span class="input-group-addon" ng-click="open1($event,'stageDate1')"><i class="glyphicon glyphicon-calendar"></i></span>
										</td>
										<% if(user.getUserroles().get(0).getLk().getLk_longname().equals("CaseFiling")){ %>
										
										   <td>
											<button id="search" type="submit" class="btn btn-primary btn-sm" ng-click="searchCaseFiles()">Search</button>
											</td>
										<%}else{ %>
										<td>
											<button id="search" type="submit" class="btn btn-primary btn-sm" ng-click="searchCaseFiles()">Search</button>
											</td>
											<td>
											<button id="search" type="submit" class="btn btn-primary btn-sm" ng-click="downloadCaseFiles()">Download CSV</button>
											</td>
											<td>
											<button type="button" class="btn btn-primary btn-sm" data-toggle="modal" data-target="#uploadCSV">
												Upload CaseFile CSV
											</button>
										</td>
										<%} %>
									</tr>
				 
								</thead>
							</table>
                                <table id="data-table" class="table table-striped table-bordered">
                                    <thead>
                                        <tr>
                                        	<th>Sr.<br>No</th>
                                        	<th>Adv.Roll</th>
                                            <!-- <th>Draft<br> No</th> -->
                                            <th>Diary<br> No</th>
                                            <th>Case Type</th>
                                            <th>Case No</th>
                                            <th>Case Year</th>
                                            <th>First Petitioner</th>
                                            <th>First Respondent</th>
                                              <th ng-show="stgid == 1000042">Caveat</th>
                                            <th ng-show="stgid == 1000042">Bench Type</th>
                                            <th ng-show="stgid == 1000042">Category Code</th>
                                            <th ng-show="stgid == 1000042">Reporting Date</th>
                                            <th>Case Status</th>
                                            <th>Action</th>
                                            
                                        </tr>
                                    </thead>
                                    <tbody>
                                        <tr ng-repeat="row in caseFileList" class="odd gradeX" >
                                        	 <td>{{$index+1}}</td>
                                             <td>{{row.userMaster.username}}</td>
                                             <!-- <td>{{row.rcd_draft_no}}</td> -->
                                             <td>{{row.rcd_diary_no}}
                                              <div class ="text-danger" ng-show ="'{{row.rcd_efile_jurisdiction}}' == 'N'">Case not related to Ecourt</div></td> 
                                             <td>{{row.caseType.ct_label}} <span ng-show="row.stampReporterData.applicationType1.at_name !=null">with</span>
                                              {{row.stampReporterData.applicationType1.at_name}}<br> {{row.stampReporterData.applicationType2.at_name}}<br> {{row.stampReporterData.applicationType3.at_name}}</td>
                                             <td>{{row.rcd_case_no}}</td>
                                             <td>{{row.rcd_case_year}}</td>
                                             <td>{{row.petitionerDetails.pt_name}}</td>
                                             <td>{{row.respondentDetails.rt_name}}</td>     
                                             <td ng-show="stgid == 1000042" style="color: blue;">{{row.stampReporterData.srd_cav_no}} / {{row.stampReporterData.srd_cav_year}}</td>
                                             <td ng-show="stgid == 1000042" style="color: blue;">{{row.stampReporterData.srd_cognizable}}</td>
                                             <td ng-show="stgid == 1000042" style="color: blue;">{{row.stampReporterData.srd_category}}</td>
                                             <td ng-show="stgid == 1000042" style="color: blue;">{{row.caseFileStage.rcs_cr_date | date:"dd/MM/yyyy HH:mm:ss"}}</td>                                     
                                             <td ng-hide="stgid == 1000065">{{row.caseStage.lk_longname}}</td>
                                             <td ng-show="stgid == 1000065">{{row.caseStage.lk_longname}} <br>{{row.currentUser.um_fullname}}</td>
                                             <% if(user.getUserroles().get(0).getLk().getLk_longname().equals("CaseFiling")){ %>
                                             
                                             <!-- <button ng-show ="editcase && stgid == 1000042 " type="button" class="btn btn-primary btn-sm" data-toggle="modal" ng-click="getCaseDetails(row)" data-target="#addCaseNo" >
													Add Case No.
												</button> -->
                                                 <td>
                                                 <!-- <button ng-show =" stgid == 1000042 && !(row.caseType.ct_label=='BAIL' || row.caseType.ct_label=='WRIC' || row.caseType.ct_label=='ABAIL' || row.caseType.ct_label=='CRLP') " type="button" class="btn btn-primary btn-sm" data-toggle="modal" ng-click="getCaseDetails(row)" data-target="#addCaseNo" >
													Add Case No.
												</button> -->
												<!-- <button ng-show =" stgid == 1000042  " type="button" class="btn btn-primary btn-sm" data-toggle="modal" ng-click="getCaseDetails(row)" data-target="#addCaseNo" >
													Add Case No.
												</button> -->
												<span ng-show="row.rcd_send_to_cis!=true">
                                             	<button ng-show ="stgid == 1000042" 
                                             	type="button" class="btn btn-success btn-sm"  ng-click="sendCaseToCis(row)"  >
													Send Case To CIS
												</button></span>
												<span ng-show="row.rcd_send_to_cis==true">
												<button ng-show ="stgid == 1000042" 
												type="button" class="btn btn-warning btn-sm"  ng-click="getCaseNoYearCis(row)"  >
													Get Case From CIS
												</button></span>
												<button ng-show ="editcase && stgid == 1000043" type="button" class="btn btn-primary btn-sm" data-toggle="modal" ng-click="getCaseDetails(row)" data-target="#addCaseNo" >
													Edit Case No.
												</button>
												<button type="button" class="btn btn-primary btn-sm" data-toggle="modal" ng-click="getReport(row)" data-target="#report">
													Report
												</button>
												<button type="button" class="btn btn-primary btn-sm" ng-click="caseDataView(row)">
													DataView
												</button>
												<button ng-show ="editcase" type="button" class="btn btn-primary btn-sm" data-toggle="modal" ng-click="getRegisterData(row)" data-target="#returntocouncil">
													Return For Reporting
												</button>
												
											</td>  
                                             <%}else { %>
                                             <td>
                                             	<button ng-show ="editcase" type="button" class="btn btn-primary btn-sm" data-toggle="modal" ng-click="getCaseDetails(row)" data-target="#addCaseNo" >
													Add Case No.
												</button>
	                                             <button type="button" class="btn btn-primary btn-sm" data-toggle="modal" ng-click="getStages(row)" data-target="#stageHistory">
													History
												</button>
												<button type="button" class="btn btn-primary btn-sm" data-toggle="modal" ng-click="getReporting(row)" data-target="#reporting">
													Reporting
												</button>
												
												<button type="button" class="btn btn-primary btn-sm" data-toggle="modal" ng-click="getSmsLog(row)" data-target="#smslog">
													Sms Log
												</button>
												<button type="button" class="btn btn-primary btn-sm" data-toggle="modal" ng-click="getReport(row)" data-target="#report">
													Report
												</button>
												<!-- <button type="button" class="btn btn-primary btn-sm" data-toggle="modal" ng-click="getRegisterData(row)" data-target="#returntocouncil">
													Return For Reporting
												</button> -->
												<button type="button" class="btn btn-primary btn-sm"  ng-click="showDocument(row)">
													View
												</button>
												<button type="button" class="btn btn-primary btn-sm" ng-click="caseDataView(row)">
													DataView
												</button>
												
											</td>  
											<%} %>
                                         </tr>
                                        
                                         <tr ng-show="caseFileList.length==0">
                                         <td colspan="12"><div class="alert alert-danger">No Records Found</div></td>
                                         </tr>
                                    </tbody>
                                </table>
                            </div>
                            <%-- <div class="modal fade" id="dataView" tabindex="-1" role="dialog" aria-labelledby="myModalLabel" aria-hidden="true">
						  		<div class="modal-dialog modal-lg">
							    	<div class="modal-content">
							      	<div class="modal-header">
							        	<button type="button" class="close" data-dismiss="modal" aria-label="Close"><span aria-hidden="true">&times;</span></button>
							        	<h4 class="modal-title" id="myModalLabel"><strong>Data View </strong></h4>
							      	</div>	     
						  			<%@ include file="../casefile/dataView.jsp"%>
							    	</div>
						  		</div>
							</div> --%>
                            <div class="modal fade" id="uploadCSV" tabindex="-1" role="dialog" aria-labelledby="myModalLabel" aria-hidden="true">
						  		<div class="modal-dialog modal-lg">
							    	<div class="modal-content">
							      	<div class="modal-header">
							        	<button type="button" class="close" data-dismiss="modal" aria-label="Close"><span aria-hidden="true">&times;</span></button>
							        	<h4 class="modal-title" id="myModalLabel"><strong>Upload CSV</strong></h4>
							      	</div>	     
						  			<%@ include file="../casefile/_master_form.jsp"%>
							    	</div>
						  		</div>
							</div>
							<div class="modal fade" id="stageHistory" tabindex="-1" role="dialog" aria-labelledby="myModalLabel" aria-hidden="true">
						  		<div class="modal-dialog modal-lg">
							    	<div class="modal-content">
							      	<div class="modal-header">
							        	<button type="button" class="close" data-dismiss="modal" aria-label="Close"><span aria-hidden="true">&times;</span></button>
							        	<h4 class="modal-title" id="myModalLabel"><strong>Stage History </strong></h4>
							      	</div>	     
						  			<%@ include file="../casefile/stage_history.jsp"%>
							    	</div>
						  		</div>
							</div>
							<div class="modal fade" id="smslog" tabindex="-1" role="dialog" aria-labelledby="myModalLabel" aria-hidden="true">
						  		<div class="modal-dialog modal-lg">
							    	<div class="modal-content">
							      	<div class="modal-header">
							        	<button type="button" class="close" data-dismiss="modal" aria-label="Close"><span aria-hidden="true">&times;</span></button>
							        	<h4 class="modal-title" id="myModalLabel"><strong>SMS Log</strong></h4>
							      	</div>	     
						  			<%@ include file="../casefile/smslog.jsp"%>
							    	</div>
						  		</div>
							</div>
							<div class="modal fade" id="reporting" tabindex="-1" role="dialog" aria-labelledby="myModalLabel" aria-hidden="true">
						  		<div class="modal-dialog modal-lg">
							    	<div class="modal-content">
							      	<div class="modal-header">
							        	<button type="button" class="close" data-dismiss="modal" aria-label="Close"><span aria-hidden="true">&times;</span></button>
							        	<h4 class="modal-title" id="myModalLabel"><strong>Reporting History</strong></h4>
							      	</div>	     
						  			<%@ include file="../casefile/reporting.jsp"%>
							    	</div>
						  		</div>
							</div>
							<div class="modal fade" id="report" tabindex="-1" role="dialog" aria-labelledby="myModalLabel" aria-hidden="true">
						  		<div class="modal-dialog modal-lg">
							    	<div class="modal-content">
							      	<div class="modal-header">
							        	<button type="button" class="close" data-dismiss="modal" aria-label="Close"><span aria-hidden="true">&times;</span></button>
							        	<h4 class="modal-title" id="myModalLabel"><strong> </strong></h4>
							      	</div>	     
						  			<%@ include file="../casefile/report.jsp"%>
							    	</div>
						  		</div>
							</div>
							<div class="modal fade" id="addCaseNo" tabindex="-1" role="dialog" aria-labelledby="myModalLabel" aria-hidden="true">
						  		<div class="modal-dialog modal-lg">
							    	<div class="modal-content">
							      	<div class="modal-header">
							        	<button type="button" class="close" data-dismiss="modal" aria-label="Close"><span aria-hidden="true">&times;</span></button>
							        	<h4 class="modal-title" id="myModalLabel"><strong>Add Case To CIS</strong></h4>
							      	</div>	     
						  			<%@ include file="../casefile/addCase_No.jsp"%>
							    	</div>
						  		</div>
							</div>
							
							<div class="modal fade" id="returntocouncil" tabindex="-1" role="dialog" aria-labelledby="myModalLabel" aria-hidden="true">
						  		<div class="modal-dialog modal-lg" style="height:200px;">
							    	<div class="modal-content">
							      	<div class="modal-header">
							        	<button type="button" class="close" data-dismiss="modal" aria-label="Close"><span aria-hidden="true">&times;</span></button>
							        	<h4 class="modal-title" id="myModalLabel"><strong>Return to Stamp Reporter Remarks</strong></h4>
							      	</div>	     
						  			<div class="modal-body">

		<div class="panel-body">
		<div class="form-group pull-in clearfix">
                  <div class="col-sm-3">
                    <div>
					 <label class=" control-label" for="file">Remarks<span class="star">*</span></label>
                     <textarea type="text"  class="form-control"  ng-model="registerCase.remark" name="file" style= "width: 200%;height:100px"></textarea> 
                    <!--  <textarea class="form-control" ng-model="registerCase.remark" style="left: 50%;" ></textarea> -->
        
					</div>
				  </div>

            </div>

        	<!-- <button id="btnPrint" class="btn btn-success">Print</button> -->
        	<input type="submit" value="Submit" id="Submit" ng-click="returnToStamp(registerCase)" ng-disabled="buttonDisabled" data-loading-text="Loading..." class="btn btn-success" data-toggle="modal" />
		</div>
</div>
							    	</div>
						  		</div>
							</div>
                        </div>
                    </div>
                    
                    <!-- end panel -->
            
                <!-- end col-12 -->
            </div>
           </div>
           </div>
           
        </div>
            <!-- end row -->
    	</body>
   

	
	
	<!-- ================== END PAGE LEVEL JS ================== -->
<script type="text/javascript" src="${pageContext.request.contextPath}/js/angularJs/ng-file-upload.js"></script>
<script type="text/javascript" src="${pageContext.request.contextPath}/js/angularJs/ngMask.js"></script>
<script type="text/javascript"
	src="${pageContext.request.contextPath}/js/bootstrap/angular-datepicker.js"></script>
<script type="text/javascript"
	src="${pageContext.request.contextPath}/js/scripts/controllers/CaseFileController.js?v=5"></script>
	<script type="text/javascript"
	src="${pageContext.request.contextPath}/js/bootstrap/ui-bootstrap-tpls.0.11.2.js"></script>
	
	<script type="text/javascript"
	 src="${pageContext.request.contextPath}/assets/js/apps.min.js"></script>
	<script>
		$(document).ready(function() {
			App.init();
			
		});
	</script>



</html>