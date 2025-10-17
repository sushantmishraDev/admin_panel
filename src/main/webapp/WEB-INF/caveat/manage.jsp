<jsp:include page="../content/header2.jsp"></jsp:include>  
<%@ page import="com.dms.model.User"%>	
<% 
User user = null;
if(session.getAttribute("USER")!=null)
	 user = (User)session.getAttribute("USER");
String unsername =user.getUsername();
String role=user.getUserroles().get(0).getLk().getLk_longname();
%>
<div id="content" class="content">
  <div class="container-fluid" ng-controller="CaveatController" >
  
			<div class="row">
			    <!-- begin col-12 -->
			        <!-- begin panel -->
                    <div class="panel panel-inverse">
                        <div class="panel-heading">
                            <div class="panel-heading-btn">
                                <a href="javascript:;" class="btn btn-xs btn-icon btn-circle btn-default" data-click="panel-expand"><i class="fa fa-expand"></i></a>                                
                            </div>
                            <h4 class="panel-title">View Caveat Details</h4>
                        </div>
                        <div class="panel-body">
                            <div class="table-responsive">
                            			   <table id="data-table" st-table="displayedCollection"
							st-safe-src="masterdata"
							class="table table-striped table-bordered nowrap table-hover" width="100%">
								<thead>
									<tr>									
					<% if(role.equals("CaseScrutiny")){ %>
									<td>
											<input type="text" class="form-control" placeholder="Case No" ng-model="search.case_no">
										</td>
										<td>
											<input type="text" class="form-control" placeholder="Case Year" ng-model="search.case_year">
										</td>
										<% } 
										else{%>
										<td ng-show ="caseHide">
											<select class="form-control" ng-model="search.stageId"
									 			ng-options="stage.lk_id as stage.lk_longname for stage in stages | filter : '!1000058' | filter : '!1000059'">
												<option value="">Select Stage</option>
											</select>
										</td>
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
										  <input type="text" class="form-control" datepicker-popup="{{format}}" name="stageDate" ng-model="search.stageDate" required is-open="stageDate" ng-disabled="true" max-date="maxDate"  datepicker-options="dateOptions" date-disabled="disabled(date, mode)" ng-required="true" close-text="Close" show-button-bar="false" />
				            			  <span class="input-group-addon" ng-click="open($event,'stageDate')"><i class="glyphicon glyphicon-calendar"></i></span>
										</td>
										<% } %>
										<td>
											<button id="search" type="submit" class="btn btn-primary btn-sm" ng-click="searchCaveatFiles()">Search</button>
											<!-- <button id="search" type="submit" class="btn btn-primary btn-sm" ng-click="downloadCaseFiles()">Download CSV</button>
											<button type="button" class="btn btn-primary btn-sm" data-toggle="modal" data-target="#uploadCSV">
												Upload Caveat CSV
											</button> -->
										</td>
									</tr>
				 
								</thead>
							</table>
                                <table id="data-table" class="table table-striped table-bordered">
                                    <thead>
                                        <tr>
                                        	<th>Sr.<br>No</th>
                                        	<th>Adv.Roll</th>
                                            <th>Draft No</th>
                                            <th>Diary No</th>
                                            <th>Case Type</th>
                                            <th>Caveat No.</th>
                                            <th>Caveat Year</th>
                                            <th>First Petitioner</th>
                                            <th>First Respondent</th>
                                            <th>Status</th>
                                            <th>Action</th>
                                        </tr>
                                    </thead>
                                    <tbody>
                                        <tr ng-repeat="row in caveatFileList"  class="odd gradeX">
                                        	 <td>{{$index+1}}</td>
                                             <td>{{row.userMaster.username}}</td>
                                             <td>{{row.cav_draft_no}}</td>
                                             <td>{{row.cav_diary_no}}</td>
                                             <td>{{row.caseType.ct_name}}</td>
                                             <td>{{row.cav_no}}</td>
                                             <td>{{row.cav_year}}</td>
                                             <td>{{row.petitionerDetails.cpt_name}}</td>
                                             <td>{{row.respondentDetails.crt_name}}</td>
                                             <td>{{row.caseStage.lk_longname}}</td>
                                              <% if(role.equals("CaseScrutiny")){ %>
                                              
                                               <td>       
												<button type="button" class="btn btn-primary btn-sm"  ng-click="printCaveatFile(row)">
													Print Caveat
												</button>
											</td>
                                             <%}
                                             else {%>
                                             
                                             <td>                                           
	                                             <button type="button" class="btn btn-primary btn-sm" data-toggle="modal" ng-click="getStages(row)" data-target="#stageHistory">
													History
												</button>
												<button type="button" class="btn btn-primary btn-sm" data-toggle="modal" ng-click="getReporting(row)" data-target="#reporting">
													Reporting
												</button>
												<button type="button" class="btn btn-primary btn-sm"  ng-click="showDocument(row)">
													View
												</button>
												<button type="button" class="btn btn-primary btn-sm"  ng-click="caveatDataView(row)">
													DataView
												</button>
											</td>
											<%} %>                                            
                                         </tr>
                                         <tr ng-show="caveatFileList.length==0">
                                         <td colspan="12"><div class="alert alert-danger">No Records Found</div></td>
                                         </tr>
                                    </tbody>
                                </table>
                            </div>
                            <div class="modal fade" id="uploadCSV" tabindex="-1" role="dialog" aria-labelledby="myModalLabel" aria-hidden="true">
						  		<div class="modal-dialog modal-lg">
							    	<div class="modal-content">
							      	<div class="modal-header">
							        	<button type="button" class="close" data-dismiss="modal" aria-label="Close"><span aria-hidden="true">&times;</span></button>
							        	<h4 class="modal-title" id="myModalLabel"><strong>Upload CSV</strong></h4>
							      	</div>	     
						  			<%@ include file="../caveat/_master_form.jsp"%>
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
						  			<%@ include file="../caveat/stage_history.jsp"%>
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
						  			<%@ include file="../caveat/reporting.jsp"%>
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
	src="${pageContext.request.contextPath}/js/bootstrap/ui-bootstrap-tpls.0.11.2.js"></script>
	
<script type="text/javascript"
	src="${pageContext.request.contextPath}/js/scripts/controllers/CaveatFileController.js"></script>

	
	<script type="text/javascript"
	 src="${pageContext.request.contextPath}/assets/js/apps.min.js"></script>
	<script>
		$(document).ready(function() {
			App.init();
			
		});
	</script>



</html>