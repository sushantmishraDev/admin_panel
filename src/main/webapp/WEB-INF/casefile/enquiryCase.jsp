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
								
								 <% if(user.getUserroles().get(0).getLk().getLk_longname().equals("CriminalCaseSupervisor") || user.getUserroles().get(0).getLk().getLk_longname().equals("CivilCaseSupervisor")){ %>
                                    <tr>
									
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
										
										<!-- <td ng-show ="caseHide">
											<input type="text" class="form-control" placeholder="Diary No" ng-model="search.diary_no">
										</td> -->							
										
										
										<td>
											<button id="search" type="submit" class="btn btn-primary btn-sm" ng-click="searchCaseFiles()">Search</button>
											</td>
										
									</tr>
                                    <%} else{ %>
									<tr>
									
										
										
										<td ng-show ="caseHide">
											<input type="text" class="form-control" placeholder="Username or AOR" ng-model="search.username">
										</td>
										
										<td ng-show ="caseHide">
											<input type="text" class="form-control" placeholder="Diary No" ng-model="search.diary_no">
										</td>
										
										<td >
										From Date
										  <input type="text" class="form-control" datepicker-popup="{{format}}" name="stageDate" ng-model="search.stageDate" required is-open="stageDate" ng-disabled="true" max-date="maxDate"  datepicker-options="dateOptions" date-disabled="disabled(date, mode)" ng-required="true" close-text="Close" show-button-bar="false" />
				            			  <span class="input-group-addon" ng-click="open($event,'stageDate')"><i class="glyphicon glyphicon-calendar"></i></span>
										</td>
										<td ng-show ="caseHide">
										    To Date
										  <input type="text" class="form-control" datepicker-popup="{{format1}}" name="stageDate1" ng-model="search.stageDate1" required is-open="stageDate1" ng-disabled="true" max-date="maxDate"  datepicker-options="dateOptions" date-disabled="disabled(date, mode)" ng-required="true" close-text="Close" show-button-bar="false" />
				            			  <span class="input-group-addon" ng-click="open1($event,'stageDate1')"><i class="glyphicon glyphicon-calendar"></i></span>
										</td>
										
										<td>
											<button id="search" type="submit" class="btn btn-primary btn-sm" ng-click="searchCaseFiles()">Search</button>
											</td>
										
									</tr>
									<% } %>
				 
								</thead>
							</table>
                                <table id="data-table" class="table table-striped table-bordered">
                                    <thead>
                                        <tr>
                                        	<th>Sr.<br>No</th>
                                        	<th>Adv.Roll</th>
                                            <th>Draft<br> No</th>
                                            <th>Diary<br> No</th>
                                            <th>Case Type</th>
                                            <th>Case No</th>
                                            <th>Case Year</th>
                                            <th>First Petitioner</th>
                                            <th>First Respondent</th>
                                            <th>Case Status</th>
                                            <th>Action</th>
                                            
                                        </tr>
                                    </thead>
                                    <tbody>
                                     <% if(user.getUserroles().get(0).getLk().getLk_longname().equals("CriminalCaseSupervisor") || user.getUserroles().get(0).getLk().getLk_longname().equals("CivilCaseSupervisor")){ %>
                                    
                                    <tr ng-repeat="row in caseFileListprint" class="odd gradeX"  ng-hide="caseFileListprint==null">
                                        	 <td>{{$index+1}}</td>
                                             <td>{{row.userMaster.username}}</td>
                                             <td>{{row.rcd_draft_no}}</td>
                                             <td>{{row.rcd_diary_no}}</td>
                                             <td>{{row.caseType.ct_label}}</td>
                                             <td>{{row.rcd_case_no}}</td>
                                             <td>{{row.rcd_case_year}}</td>
                                             <td>{{row.petitionerDetails.pt_name}}</td>
                                             <td>{{row.respondentDetails.rt_name}}</td>                                          
                                             <td>{{row.caseStage.lk_longname}}</td>
                                             
                                              <td>
												<button type="button" class="btn btn-primary btn-sm" data-toggle="modal" ng-click="getReport(row)" data-target="#report">
													Print Report
												</button>
												<button type="button" class="btn btn-primary btn-sm"  ng-click="showDocument(row)">
													Print Petition
												</button>
												
												<div ng-repeat="row in uploadSessionTrackerData">
												<button type="button" class="btn btn-primary btn-sm"  ng-click="showSt(row)">Print ST Details</button>
												</div>
												
												<div ng-repeat="row in uploadedCriminalDetailList">
												 <button type="button" class="btn btn-primary btn-sm" ng-click="showCd(row)">Print Crime Details</button>
												</div>						
							
												
							
												
											</td>  
											</tr>
                                    
                                        <tr ng-repeat="row in caseFileList" class="odd gradeX"  ng-show ="(caseFileList[$index].caseStage.lk_id==1000042 || caseFileList[$index].caseStage.lk_id==1000043 || caseFileList[$index].caseStage.lk_id==1000049) ">
                                        	 <td>{{$index+1}}</td>
                                             <td>{{row.userMaster.username}}</td>
                                             <td>{{row.rcd_draft_no}}</td>
                                             <td>{{row.rcd_diary_no}}</td>
                                             <td>{{row.caseType.ct_label}}</td>
                                             <td>{{row.rcd_case_no}}</td>
                                             <td>{{row.rcd_case_year}}</td>
                                             <td>{{row.petitionerDetails.pt_name}}</td>
                                             <td>{{row.respondentDetails.rt_name}}</td>                                          
                                             <td>{{row.caseStage.lk_longname}}</td>
                                             
                                             <td>
												<button type="button" class="btn btn-primary btn-sm" data-toggle="modal" ng-click="getReport(row)" data-target="#report">
													Print Report
												</button>
												<button type="button" class="btn btn-primary btn-sm"  ng-click="showDocument(row)" ng-hide ="row.caseStage.lk_id==1000049">
													Print Petition
												</button>
												
												<div ng-repeat="row in uploadSessionTrackerData">
												<button type="button" class="btn btn-primary btn-sm"  ng-click="showSt(row)">Print ST Details</button>
												</div>
												
												<div ng-repeat="row in uploadedCriminalDetailList">
												 <button type="button" class="btn btn-primary btn-sm" ng-click="showCd(row)">Print Crime Details</button>
												</div>						
							
												
							
												
											</td>  
										                                         </tr>
                                         
                                          <%}else { %>
                                          
                                           <tr ng-repeat="row in caseFileList" class="odd gradeX" >
                                        	 <td>{{$index+1}}</td>
                                             <td>{{row.userMaster.username}}</td>
                                             <td>{{row.rcd_draft_no}}</td>
                                             <td>{{row.rcd_diary_no}}</td>
                                             <td>{{row.caseType.ct_label}}</td>
                                             <td>{{row.rcd_case_no}}</td>
                                             <td>{{row.rcd_case_year}}</td>
                                             <td>{{row.petitionerDetails.pt_name}}</td>
                                             <td>{{row.respondentDetails.rt_name}}</td>                                          
                                             <td>{{row.caseStage.lk_longname}} <br><span ng-show="row.rcd_stage_lid!=1000036">{{row.currentUser.um_fullname}}</span></td>
                                             <% if(user.getUserroles().get(0).getLk().getLk_longname().equals("CaseFiling")){ %>
                                             
                                                 <td>
												<button type="button" class="btn btn-primary btn-sm" data-toggle="modal" ng-click="getReport(row)" data-target="#report">
													Report
												</button>
												<button type="button" class="btn btn-primary btn-sm" ng-click="caseDataView(row)">
													DataView
												</button>
												
											</td>  									
											
                                             <%}else { %>
                                             <td>
	                                             <button type="button" class="btn btn-primary btn-sm" data-toggle="modal" ng-click="getStages(row)" data-target="#stageHistory">
													History
												</button>
												<button type="button" class="btn btn-primary btn-sm" data-toggle="modal" ng-click="getReporting(row)" data-target="#reporting">
													Reporting
												</button>
												<button type="button" class="btn btn-primary btn-sm" data-toggle="modal" ng-click="getReport(row)" data-target="#report">
													Report
												</button>
												<button type="button" class="btn btn-primary btn-sm"  ng-click="showDocument(row)">
													View
												</button>
												<button type="button" class="btn btn-primary btn-sm" ng-click="caseDataView(row)">
													DataView
												</button>
												
											</td>  
											<%} %>
                                         </tr>
                                          <%} %>
                                        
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
							        	<h4 class="modal-title" id="myModalLabel"><strong>Stage History</strong></h4>
							      	</div>	     
						  			<%@ include file="../casefile/stage_history.jsp"%>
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
							        	<h4 class="modal-title" id="myModalLabel"><strong>Report </strong></h4>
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
							        	<h4 class="modal-title" id="myModalLabel"><strong>Add Case No and Year.</strong></h4>
							      	</div>	     
						  			<%@ include file="../casefile/addCase_No.jsp"%>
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
	src="${pageContext.request.contextPath}/js/scripts/controllers/CaseFileController.js"></script>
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