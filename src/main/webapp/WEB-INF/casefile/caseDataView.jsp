<jsp:include page="../content/header2.jsp"></jsp:include>
<%@ page import="com.dms.model.User"%>	

<% 
User user = null;
if(session.getAttribute("USER")!=null)
	 user = (User)session.getAttribute("USER");
String role=user.getUserroles().get(0).getLk().getLk_longname();
%>

<div id="content" class="content" ng-controller="CaseDataViewController">
	<div class="row">
		<div class="col-md-12">
			<div class="panel-group" id="accordion">
				<div class="panel panel-inverse overflow-hidden">
					<div class="panel-heading">
						<h3 class="panel-title">
							<a class="accordion-toggle accordion-toggle-styled collapsed"
								data-toggle="collapse" data-parent="#accordion"
								href="#collapseThree"> <i
								class="fa fa-plus-circle pull-right"></i> Case Details
							</a>
						</h3>
					</div>
					<div id="collapseThree" class="panel-collapse collapse in">
						<div class="panel-body">
							<div class="table-responsive">
								<table id="data-table"
									class="table table-striped table-bordered">
									<thead>
										<tr>
											<th>Draft No</th>
											<th>Diary No</th>
											<th>Case Type</th>
											<th>Case No.</th>
											<th>Case Year</th>
											<th>District</th>
											<th>First Petitioner</th>
											<th>First Respondent</th>
											


										</tr>
									</thead>
									<tbody>
										<tr class="odd gradeX">
											<td>{{registerCase.rcd_draft_no}}</td>
											<td>{{registerCase.rcd_diary_no}}</td>
											<td>{{registerCase.caseType.ct_name}}</td>
											<td>{{registerCase.rcd_case_no}}</td>
											<td>{{registerCase.rcd_case_year}}</td>
											<td>{{registerCase.district.dt_name}}</td>
											<td>{{registerCase.petitionerDetails.pt_name}}</td>
											<td>{{registerCase.respondentDetails.rt_name}}</td>


										</tr>
									</tbody>
								</table>
							</div>
						</div>
					</div>
				</div>














				<div class="panel panel-inverse overflow-hidden">
					<div class="panel-heading">
						<h3 class="panel-title">
							<a class="accordion-toggle accordion-toggle-styled"
								data-toggle="collapse" data-parent="#accordion"
								href="#collapseOne"> <i class="fa fa-plus-circle pull-right"></i>
								Petitioner Details
							</a>
						</h3>
					</div>

					<div id="collapseOne" class="panel-collapse collapse in">
						<div class="panel-body">
							<div class="table-responsive">
								<table id="data-table"
									class="table table-striped table-bordered"
									st-table="petitionerDataList">
									<thead>
										<tr>
											<th>Petitioner Name</th>
											<th>Address</th>
											<th>City</th>
											<th>Email Id</th>
											<th>Mobile No.</th>
										</tr>
									</thead>
									<tbody>
										<tr ng-repeat="row in petitionerDataList" class="odd gradeX">
											<td>{{row.pt_name}}</td>
											<td>{{row.pt_address}}</td>
											<td>{{row.pt_city}}</td>
											<td>{{row.pt_email}}</td>
											<td>{{row.pt_mobile}}</td>
										</tr>
									</tbody>
								</table>
							</div>
						</div>
					</div>
					<input type="hidden" class="form-control" value=${caseId }
						id="caseId" name="caseId">
				</div>
				<div class="panel panel-inverse overflow-hidden">
					<div class="panel-heading">
						<h3 class="panel-title">
							<a class="accordion-toggle accordion-toggle-styled collapsed"
								data-toggle="collapse" data-parent="#accordion"
								href="#collapseTwo"> <i class="fa fa-plus-circle pull-right"></i>
								Respondent Details
							</a>
						</h3>
					</div>
					<div id="collapseTwo" class="panel-collapse collapse in">
						<div class="panel-body">
							<div class="table-responsive">
								<table id="data-table"
									class="table table-striped table-bordered"
									st-table="respondentDataList">
									<thead>
										<tr>
											<th>Respondent Name</th>
											<th>Address</th>
											<th>City</th>
											<th>Email Id</th>
											<th>Mobile No.</th>
										</tr>
									</thead>
									<tbody>
										<tr ng-repeat="row in respondentDataList" class="odd gradeX">
											<td>{{row.rt_name}}</td>
											<td>{{row.rt_address}}</td>
											<td>{{row.rt_city}}</td>
											<td>{{row.rt_email}}</td>
											<td>{{row.rt_mobile}}</td>
										</tr>
									</tbody>
								</table>
							</div>
						</div>
					</div>
				</div>

				<div class="panel panel-inverse overflow-hidden">
					<div class="panel-heading">
						<h3 class="panel-title">
							<a class="accordion-toggle accordion-toggle-styled collapsed"
								data-toggle="collapse" data-parent="#accordion"
								href="#collapseFour"> <i
								class="fa fa-plus-circle pull-right"></i> Act Details
							</a>
						</h3>
					</div>
					<div id="collapseFour" class="panel-collapse collapse in">
						<div class="panel-body">
							<div class="table-responsive">
								<table id="data-table"
									class="table table-striped table-bordered">
									<thead>

										<tr>
											<th>Act Belongs To</th>
											<th>Act (Title)</th>
											<th>Section</th>
											<th>Rule (Title)</th>
											<th>Rule Number</th>
										</tr>
									</thead>
									<tbody>
										<tr ng-repeat="row in actDataList" class="odd gradeX">
											<td>{{row.act_type}}</td>
											<td>{{registerCase.caseType.ct_type==="civil" ? row.actMaster.act_name : row.actMaster2.act_name_eng}}</td>
											<td>{{row.act_section}}</td>
											<td>{{row.act_rule}}</td>
											<td>{{row.act_rule_no}}</td>
										</tr>
									</tbody>
								</table>
							</div>
						</div>
					</div>
				</div>
				<div class="panel panel-inverse overflow-hidden">
					<div class="panel-heading">
						<h3 class="panel-title">
							<a class="accordion-toggle accordion-toggle-styled collapsed"
								data-toggle="collapse" data-parent="#accordion"
								href="#collapseFive"> <i
								class="fa fa-plus-circle pull-right"></i> Impugned Order Details
							</a>
						</h3>
					</div>
					<div id="collapseFive" class="panel-collapse collapse in">
						<div class="panel-body">
							<div class="table-responsive">

								<table id="data-table"
									class="table table-striped table-bordered">
									<thead>
										<tr>
											<th>Court Type</th>
											<th>District</th>
											<th>State</th>
											<th>Sub Court Name</th>
											<th>Case Type</th>
											<th>Case No</th>
											<th>Case Year</th>
											<th>CNR No.</th>
											<th>Judge Name</th>
											<th>Date of Decision</th>
										</tr>
									</thead>
									<tbody>
										<tr ng-repeat="row in impugnedDataList" class="odd gradeX">

											<td><span ng-if="row.io_court_type==1">Lower
													Court</span><span ng-if="row.io_court_type==2">High Court</span></td>
											<td>{{row.district.dt_name}}</td>
											<td>{{row.state.s_name}}</td>
											<td>{{row.courtType.lct_name}}</td>
											<td><span ng-if="row.io_hc_case_type!=null">{{row.hcCaseType.ct_name}}</span><span
												ng-if="row.io_lc_case_type!=null">{{row.lcCaseType.ct_name}}</span></td>
											<td>{{row.io_case_no}}</td>
											<td>{{row.io_case_year}}</td>
											<td>{{row.io_cnr_no}}</td>
											<td>{{row.io_judge_name}}</td>
											<td>{{row.io_decision_date | date:"MM/dd/yyyy"}}</td>
										</tr>
									</tbody>
								</table>

							</div>
						</div>
					</div>
				</div>

				<div class="panel panel-inverse overflow-hidden">
					<div class="panel-heading">
						<h3 class="panel-title">
							<a class="accordion-toggle accordion-toggle-styled collapsed"
								data-toggle="collapse" data-parent="#accordion"
								href="#collapseNine"> <i
								class="fa fa-plus-circle pull-right"></i> St No Details
							</a>
						</h3>
					</div>
					<div id="collapseNine" class="panel-collapse collapse in">
						<div class="panel-body">
							<div class="table-responsive">

								<table id="data-table"
									class="table table-striped table-bordered">
									<thead>
										<tr>
											<th>Court Type</th>
											<th>District</th>
											<th>State</th>
											<th>Sub Court Name</th>
											<th>Case Type</th>
											<th>Case No</th>
											<th>Case Year</th>
											<th>CNR No.</th>
											<th>Judge Name</th>
											<th>Date of Decision</th>
										</tr>
									</thead>
									<tbody>
										<tr ng-repeat="row in stNoDetailsList" class="odd gradeX">

											<td><span ng-if="row.snd_court_type==1">Lower
													Court</span><span ng-if="row.snd_court_type==2">High Court</span></td>
											<td>{{row.district.dt_name}}</td>
											<td>{{row.state.s_name}}</td>
											<td>{{row.courtType.lct_name}}</td>
											<td><span ng-if="row.io_hc_case_type!=null">{{row.hcCaseType.ct_name}}</span><span
												ng-if="row.io_lc_case_type!=null">{{row.lcCaseType.ct_name}}</span></td>
											<td>{{row.snd_case_no}}</td>
											<td>{{row.snd_case_year}}</td>
											<td>{{row.snd_cnr_no}}</td>
											<td>{{row.snd_judge_name}}</td>
											<td>{{row.snd_decision_date | date:"MM/dd/yyyy"}}</td>
										</tr>
									</tbody>
								</table>

							</div>
						</div>
					</div>
				</div>
				<div class="panel panel-inverse overflow-hidden">
					<div class="panel-heading">
						<h3 class="panel-title">
							<a class="accordion-toggle accordion-toggle-styled collapsed"
								data-toggle="collapse" data-parent="#accordion"
								href="#collapseTen"> <i class="fa fa-plus-circle pull-right"></i>
								Crime Details
							</a>
						</h3>
					</div>
					<div id="collapseTen" class="panel-collapse collapse in">
						<div class="panel-body">
							<div class="table-responsive">

								<table id="data-table"
									class="table table-striped table-bordered">
									<thead>
										<tr>
											<th>District</th>
											<th>Police Station</th>
											<th>Crime No</th>
											<th>Crime Year</th>
										</tr>
									</thead>
									<tbody>
										<tr ng-repeat="row in crimeDetailList" class="odd gradeX">

											<td>{{row.district.dt_name}}</td>
											<td>{{row.policeStation.police_st_name}},{{row.policeStation.district.dt_name}}</td>
											<td>{{row.cd_crime_no}}</td>
											<td>{{row.cd_crime_year}}</td>
										</tr>
									</tbody>
								</table>

							</div>
						</div>
					</div>
				</div>
				<div class="panel panel-inverse overflow-hidden">
					<div class="panel-heading">
						<h3 class="panel-title">
							<a class="accordion-toggle accordion-toggle-styled collapsed"
								data-toggle="collapse" data-parent="#accordion"
								href="#collapseSeven"> <i
								class="fa fa-plus-circle pull-right"></i> E-Court Fee Details
							</a>
						</h3>
					</div>
					<div id="collapseSeven" class="panel-collapse collapse in">
						<div class="panel-body">
							<div class="table-responsive">
								<table id="data-table"
									class="table table-striped table-bordered">
									<thead>
										<tr>
											<th>Receipt No</th>
											<th>Amount</th>
											<th>Date</th>
											<th>Cancelled</th>

										</tr>
									</thead>
									<tbody>
										<tr ng-repeat="row in courtFeeList" class="odd gradeX">
											<td>{{row.cf_receipt_no}}</td>
											<td>{{row.cf_amount}}</td>
											<td>{{row.cf_date|date:"dd/MM/yyyy"}}</td>
											<td>{{registerCase.rcd_fee}}</td>

										</tr>
										
									</tbody>
								</table>
							</div>
						</div>
					</div>
				</div>
				<div class="panel panel-inverse overflow-hidden">
					<div class="panel-heading">
						<h3 class="panel-title">
							<a class="accordion-toggle accordion-toggle-styled collapsed"
								data-toggle="collapse" data-parent="#accordion"
								href="#collapseEight"> <i
								class="fa fa-plus-circle pull-right"></i> Uploaded Documents
							</a>
						</h3>
					</div>
					<div id="collapseEight" class="panel-collapse collapse in">
						<div class="panel-body">
							<div class="table-responsive">
								<table id="data-table"
									class="table table-striped table-bordered">
									<thead>
										<tr>
											<th>Document Name</th>
											<th>Pages</th>
											<th>view</th>

										</tr>
									</thead>
									<tbody>
										<tr ng-repeat="row in uploadedDocumentsList"
											class="odd gradeX">
											<td>{{row.pu_document_name}}</td>
											<td>{{row.pu_no_of_pages}}</td>
											<td>
												<button class="btn btn-success" ng-click="showDocument(row)">View</button>
											</td>

										</tr>
										 <tr ng-repeat="row in uploadSessionTrackerData" class="trScroll">
                              <td>{{row.stu_doc_name}} (St File)</td>
                              <td>{{row.stu_no_of_pages}}</td>
                              <td >
                                 <!-- <a  ng-click="deleteSt(row.stu_id)"> <i  style="cursor:pointer; font-size: 16px;" class="fa fa-trash-o"></i></a> -->  
                                 <button class="btn btn-success" ng-click="showSt(row)">View</button>                                                                          
                              </td>
                           </tr>
                           
                            <tr ng-repeat="row in uploadedCriminalDetailList" class="trScroll">
                              <td>{{row.cdu_doc_name}} (Crime Detail)</td>
                              <td>{{row.cdu_no_of_pages}}</td>
                              <td>
                                <!--  <a  ng-click="deleteCriminalDetail(row.cdu_id)"> <i  style="cursor:pointer; font-size: 16px;" class="fa fa-trash-o"></i></a>  -->
                                                                                 <button class="btn btn-success" ng-click="showCd(row)">View</button>
                                                                                                            
                              </td>
                           </tr>
									</tbody>
								</table>
							</div>
						</div>
					</div>
				</div>
				<div class="panel panel-inverse overflow-hidden" ng-show="registerCase.caseStage.lk_id==1000066">
					<div class="panel-heading">
						<h3 class="panel-title">
							<a class="accordion-toggle accordion-toggle-styled collapsed"
								data-toggle="collapse" data-parent="#accordion"
								href="#collapseNine"> <i
								class="fa fa-plus-circle pull-right"></i> Stamp Reporting
							</a>
						</h3>
					</div>
					<div id="collapseNine" class="panel-collapse collapse in">
						<div class="panel-body">
							<div class="table-responsive">
								<table id="data-table"
									class="table table-striped table-bordered">
									<thead>
										<tr>
											<th>Applications</th>
											<th>Category</th>
											<th>In Time Upto</th>
											<th>In Time Remark</th>
											<th>Cognizable</th>
											<th>Caveat No./Year</th>
											<th>Remarks If Any</th>

										</tr>
									</thead>
									<tbody>
										<tr class="odd gradeX">
											<td>{{srd.applicationType1.at_name}}<br>{{srd.applicationType2.at_name}}<br>{{srd.applicationType3.at_name}}
											<br>{{srd.applicationType4.at_name}}<br>{{srd.applicationType5.at_name}}</td>
											<td>{{srd.srd_category}}</td>
											<td>{{srd.srd_intime |date:"dd/MM/yyyy"}}</td>
											<td>{{srd.srd_intime_remark}}</td>
											<td>{{srd.srd_cognizable}}</td>
											<td>{{srd.srd_cav_no}}/{{srd.srd_cav_year}}</td>
											<td>{{srd.srd_remark}}</td>
											

										</tr>
									</tbody>
								</table>
							</div>
						</div>
					</div>
				</div>
				<div class="panel panel-inverse overflow-hidden">
					<div class="panel-heading">
						<h3 class="panel-title">
							<a class="accordion-toggle accordion-toggle-styled collapsed"
								data-toggle="collapse" data-parent="#accordion"
								href="#collapseNine"> <i
								class="fa fa-plus-circle pull-right"></i> Defects Reported
							</a>
						</h3>
					</div>
					<div id="collapseNine" class="panel-collapse collapse in">
						<div class="panel-body">
							<div class="table-responsive">
								<table id="data-table"
									class="table table-striped table-bordered">
									<thead>
										<tr>
											<th>ID</th>
											<th>Defect</th>
											<th>Remark</th>

										</tr>
									</thead>
									<tbody>
										<tr ng-repeat="row in checkList" class="odd gradeX">
											<td>{{row.checklist.c_id}}</td>
											<td>{{row.checklist.name}}</td>
											<td style="white-space: pre-line;">{{row.cm_remark}}</td>

										</tr>
									</tbody>
								</table>
							</div>
						</div>
					</div>
				</div>
				<% if(role.equals("CriminalCaseSupervisor") || role.equals("CivilCaseSupervisor")){ %>
					<div class="panel panel-inverse overflow-hidden"
					ng-show="registerCase.caseStage.lk_id=1000066">
					<div class="panel-heading">
						<h3 class="panel-title">
							<a class="accordion-toggle accordion-toggle-styled collapsed"
								data-toggle="collapse" data-parent="#accordion"
								href="#collapseTwenty"> <i
								class="fa fa-plus-circle pull-right"></i> Supervisor Control
							</a>
						</h3>
					</div>
					<div id="collapseTwenty" class="panel-collapse collapse in">
						<div class="panel-body">
							<div class="table-responsive">
								<table id="data-table"
									class="table table-striped table-bordered">
									<thead>
										<tr>
											<th>Action</th>

										</tr>
									</thead>
									<tbody>
									<tr>
									<td>
												<button class="btn btn-success" ng-click="superSubmit(registerCase)">Reporting Approved</button>
												<button class="btn btn-success" ng-click="Refresherrorlist(registerCase)" data-toggle="modal" data-target="#pass_Modal">Re-Reporting</button>
											</td>
														</tr>
									</tbody>
								</table>
							</div>
						</div>
					</div>
				</div>
				<%} %>
				<div class="modal fade" id="pass_Modal" tabindex="-1"
								role="dialog" aria-labelledby="myModalLabel" aria-hidden="true">
								<div class="modal-dialog">
									<div class="modal-content">
										<div class="modal-header" style="background-color: black;">
											<button type="button" class="close" data-dismiss="modal"
												aria-label="Close">
												<span aria-hidden="true">&times;</span>
											</button>
											<h4 class="modal-title" id="myModalLabel">
												<strong style="color: #FBFCFD;">Supervisor Remark </strong>
											</h4>
										</div>
										<%@ include file="../casefile/reReporting.jsp"%>
									</div>
								</div>
							</div>
			</div>
		</div>
	</div>
</div>






















</body>
<%-- <link rel='stylesheet'
	href='${pageContext.request.contextPath}/assets/plugins/bootstrap/css/bootstrap.min.css'> --%>

<script type="text/javascript"
	src="${pageContext.request.contextPath}/js/scripts/controllers/CaseDataViewController.js?v=1"></script>
<%-- <script type="text/javascript"
	src="${pageContext.request.contextPath}/js/bootstrap/bootstrap.min.js"></script> --%>
<script type="text/javascript"
	src="${pageContext.request.contextPath}/js/bootstrap/ui-bootstrap-tpls.0.11.2.js"></script>
<script type="text/javascript"
	src="${pageContext.request.contextPath}/js/angularJs/angular-tree-control.js"></script>


<script type="text/javascript"
	src="${pageContext.request.contextPath}/assets/js/apps.min.js"></script>
<script>
	$(document).ready(function() {
		App.init();

	});
</script>


</html>