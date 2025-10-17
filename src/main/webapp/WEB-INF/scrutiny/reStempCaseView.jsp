<jsp:include page="../content/header2.jsp"></jsp:include>

<div id="content" class="content" ng-controller="scrutinyViewController" style="height: 950px;">
    <div class="row" style="height: 950px;">
        <div class="col-md-4">
            <div class="panel-group" id="accordion">

                <div class="panel panel-inverse overflow-hidden">
                    <div class="panel-heading">
                        <h3 class="panel-title">
                           <!--  <a class="accordion-toggle accordion-toggle-styled collapsed" data-toggle="collapse" data-parent="#accordion" href="#collapseThree"> -->
                               <a class="accordion-toggle accordion-toggle-styled collapsed" data-toggle="collapse" data-parent="#accordion">
									    <i class="fa fa-plus-circle pull-right"></i> 
										Application Details
									</a>
                        </h3>
                    </div>
                    <div id="collapseThree" class="panel-collapse collapse in">
                        <div class="panel-body">
                            <div class="table-responsive">
                                <table id="data-table" class="table table-striped table-bordered" style="font-size: 12px">
                                    <!--  <table id="data-table" class="table table-striped table-bordered"> -->
                                    <thead>
                                        <tr>
                                            <th>Diary <br>No</th>
                                            <th>CaseType/ No/Year</th>
                                            <th>Applicant Name</th>
                                            <th>Application Type</th>
                                            <th>AppNo/ Year</th>

                                        </tr>
                                    </thead>
                                    <tbody>
                                        <tr class="odd gradeX">
                                            <td>{{application.ap_diary_no}}</td>
                                            <td>{{application.caseFileDetail.caseType.ct_label}}/{{application.caseFileDetail.fd_case_no}}/{{application.caseFileDetail.fd_case_year}}</td>
                                            <td>{{application.ap_applicant_name}}</td>
                                            <td>1)&nbsp{{application.applicationType.at_name}}
                                                <br><span ng-repeat="subapp in application.subApplication">{{$index+2}})&nbsp {{subapp.applicationType.at_name}}.&nbsp <br>
                                           </td>
                                           <td>{{application.ap_no}}/{{application.ap_year}}
                                                <br><span ng-repeat="subapp in application.subApplication">{{subapp.sb_ap_no}}/{{subapp.sb_ap_year}} <br>
                                           </td>
                                          </tr>
                                          
                                    </tbody>
                                </table>
                            </div>
                        </div>
                    </div>
                </div>
				<input type="hidden" class="form-control" value=${caseId } id="caseId" name="caseId">
                <input type="hidden" class="form-control" value=${document_name} id="document_name" name="document_name">

               		<div class="panel panel-inverse overflow-hidden">
					<input type="hidden" class="form-control" value=${caseId } id="caseId" name="caseId">
					 <input type="hidden" class="form-control" value=${document_name} id="document_name" name="document_name">
						<div class="panel-heading">
							<h3 class="panel-title">
								<!-- <a class="accordion-toggle accordion-toggle-styled collapsed" data-toggle="collapse" data-parent="#accordion" href="#collapseSeven"> -->
								    <i class="fa fa-plus-circle pull-right"></i> 
									E-Court Fee Details
								</a>
							</h3>
						</div>
					<div id="collapseSeven" class="panel-collapse collapse in">
						<div class="panel-body">
							<div class="table-responsive">
	                             <table id="data-table" class="table table-striped table-bordered">
	                                 <thead>
	                                       <tr>
	                                             <th>Receipt No</th>
	                                             <th>Amount</th>
	                                             <th>Date</th>
	                                       </tr>
	                                 	</thead>
	                                 	<tbody>
	                                       <tr ng-repeat="row in courtFeeList" class="odd gradeX">
	                                            <td>{{row.acf_receipt_no}}</td>
	                                            <td>{{row.acf_amount}}</td>
	                                            <td>{{row.acf_date|date:"dd/MM/yyyy"}}</td>                   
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
								<!-- <a class="accordion-toggle accordion-toggle-styled collapsed" data-toggle="collapse" data-parent="#accordion" href="#collapseEight"> -->
								    <i class="fa fa-plus-circle pull-right"></i> 
									Uploaded Documents
								</a>
							</h3>
						</div>
						<div id="collapseEight" class="panel-collapse collapse in">
							<div class="panel-body">
							    <div class="table-responsive">
	                                <table id="data-table" class="table table-striped table-bordered">
	                                    <thead>
	                                          <tr>
	                                                <!-- <th>ID</th> -->
	                                                 <th>Name</th>
	                                                 <th>Pages</th>
	                                                 <th>view</th>

	                                          </tr>
	                                    </thead>
	                                    <tbody>
	                                          <tr ng-repeat="row in uploadedDocumentsList" class="odd gradeX">
	                                                         <!--  <td>{{row.indexField.if_lable}}</td> -->
	                                                          <td>{{row.au_document_name}}</td>
	                                                          <td>{{row.au_no_of_pages}}</td>  
	                                                          <td>
	                                                          <button class="btn btn-success" ng-click="showApplication(row)">View</button>
	                                                          </td> 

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
									<!-- <a class="accordion-toggle accordion-toggle-styled collapsed" data-toggle="collapse" data-parent="#accordion" href="#collapseEleven"> -->
									    <i class="fa fa-plus-circle pull-right"></i> 
										Report Submited By BS
									</a>
								</h3>
							</div>
							<div id="collapseEleven" class="panel-collapse collapse in">
								<div class="panel-body">
									    <div class="table-responsive">
                                                        <table id="data-table" class="table table-striped table-bordered">
                                                            <thead>
                                                                  <tr>
                                                                        <th>Report</th>
                                                                         <th>Remark</th>
                                                                        <th>Date</th>
                                                                        <th>Submit by</th>
                                                                  </tr>
                                                            </thead>
                                                            <tbody>
                                                                  <tr ng-repeat="row in reportingByBS" class="odd gradeX">
                                                                                        <td>{{row.checklist.name}}</td>
                                                                                        <td>{{row.cm_remark}}</td>
                                                                                		<td>{{row.cm_cr_date | date:"dd/MM/yyyy"}}</td>
                                                                                		<td>{{row.userMaster.um_fullname}}</td>          
                                                                  </tr>
                                                            </tbody>
                                                      </table>
                                                </div>
								</div>
							</div>
						</div>
						
						
                </div>
                </div>
                <div class="col-md-8" id="myDiv" style="height: 950px;">
						<jsp:include page="viewer.jsp"></jsp:include> 
					</div> 
                </div>

                <div class="row">
        <div class="col-md-12">
        <div class="panel-group" id="accordion1">
				 <div class="panel panel-inverse overflow-hidden">
					   <div class="panel-heading">
					      <h3 class="panel-title">
					          <a class="accordion-toggle accordion-toggle-styled collapsed" data-toggle="collapse" data-parent="#accordion1" href="#collapseTen" aria-expanded="false">
					         <i class="fa fa-plus-circle pull-right"></i> 
					         Case Details
					         </a>
					      </h3>
					   </div>
					   <div id="collapseTen" class="panel-collapse collapse in">
					      <div class="panel-body">
					         <div class="table-responsive">
					            <table id="data-table" class="table table-striped table-bordered">
					               <thead>
					                  <tr>
					                     <th>CaseType</th>
					                     <th>Case No</th>
					                     <th>Case Year</th>
					                     <th>First Petitioner</th>
                                         <th>First Respondent</th>
					                  </tr>
					               </thead>
					               <tbody>
					                  <tr>
					                      <td>{{application.caseFileDetail.caseType.ct_label}}</td>
					                      <td>{{application.caseFileDetail.fd_case_no}}</td>
					                      <td>{{application.caseFileDetail.fd_case_year}}</td>
					                      <td>{{application.caseFileDetail.fd_first_petitioner}}</td>
					                      <td>{{application.caseFileDetail.fd_first_respondent}}</td>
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
                            <a class="accordion-toggle accordion-toggle-styled collapsed" data-parent="#accordion1" data-toggle="collapse" href="#collapseNine">
									    <i class="fa fa-plus-circle pull-right"></i> 
										Reject Remark
									</a>
                        </h3>
                    </div>
                    <div id="collapseNine" class="panel-collapse collapse in">
                        <div class="panel-body">
                            <div class="table-responsive">

                                <table id="data-table" class="table table-striped table-bordered">
                                    <thead>
                                        <tr>
                                            <th>No.</th>
                                            <th>Rejection Reason</th>
                                            <th>Select All Remarks
                                                <input id="{{row.c_id}}" type="checkbox" value="{{row.c_id}}" name="c_id" ng-click="checkAll()" ng-model="selectedAll" />
                                            </th>
                                            <th>Remark</th>
                                        </tr>
                                    </thead>
                                    <tbody>
                                        <tr ng-repeat="row in checkList  | orderBy : 'name'" class="odd gradeX">
                                            <td>{{$index+1}}</td>
                                            <td>{{row.name}}</td>
                                            <td>
                                                <input type="checkbox" name="remark_id" id="remark_id" value={{row.c_id}} ng-click="checkedIndex(row)" ng-model="row.checkbox" />
                                            </td>
                                            <td>
<!--                                                 <input type="text" class="form-control" placeholder="remark" id="remark" name="remark" ng-model="row.c_remark" required> -->
													<textarea class="form-control" ng-model="row.c_remark" rows="2"></textarea>
                                            </td>

                                        </tr>
                                    </tbody>
                                </table>

                                    <div class="col-md-12">
                                        <div class="panel panel-default">

                                            <div class="panel-body">

                                                <div>
                                                    <label>Application <span class="text-danger"> * </span>:&emsp;
                                                <input type="radio" ng-model="stampReporterData.srd_application" name="actType" value="Y">Yes&emsp;
                                                <input type="radio" ng-model="stampReporterData.srd_application" value="N">No
                                                </label>
                            </div>

                            <div class="form-group pull-in clearfix">
                                <div class="col-sm-4">
                                    <label class="control-label">Application Type 1</label>
                                    <select class="form-control" ng-model="stampReporterData.srd_app_type1" ng-options="applicationType.at_id as applicationType.at_name for applicationType in applicationTypeList | orderBy:'at_name'">
                                        <option value="">Select Application Type</option>
                                    </select>
                                </div>
                                <div class="col-sm-4">
                                    <label class="control-label">Application Type 2</label>
                                    <select class="form-control" ng-model="stampReporterData.srd_app_type2" ng-options="applicationType.at_id as applicationType.at_name for applicationType in applicationTypeList | orderBy:'at_name'">
                                        <option value="">Select Application Type</option>
                                    </select>
                                </div>
                                <div class="col-sm-4">
                                    <label class="control-label">Application Type 3</label>
                                    <select class="form-control" ng-model="stampReporterData.srd_app_type3" ng-options="applicationType.at_id as applicationType.at_name for applicationType in applicationTypeList  | orderBy:'at_name'">
                                        <option value="">Select Application Type</option>
                                    </select>
                                </div>
                            </div>

                            <div class="form-group pull-in clearfix">
                                <div class="col-sm-4">
                                    <label class="control-label">Application Type 4</label>
                                    <select class="form-control" ng-model="stampReporterData.srd_app_type4" ng-options="applicationType.at_id as applicationType.at_name for applicationType in applicationTypeList  | orderBy:'at_name'">
                                        <option value="">Select Application Type</option>
                                    </select>
                                </div>
                                <div class="col-sm-4">
                                    <label class="control-label">Application Type 5</label>
                                    <select class="form-control" ng-model="stampReporterData.srd_app_type5" ng-options="applicationType.at_id as applicationType.at_name for applicationType in applicationTypeList  | orderBy:'at_name'">
                                        <option value="">Select Application Type</option>
                                    </select>
                                </div>
                                <div class="col-sm-4">
                                    <label class="control-label">Category</label>
                                    <input type="text" class="form-control" ng-model="stampReporterData.srd_category">
                                </div>

                            </div>
                            <div class="form-group pull-in clearfix">
                                <div class="col-sm-4">
                                    <label class="control-label">In Time Upto</label>
                                    <input type="text" class="form-control" datepicker-popup="{{format1}}" name="fromDate1" ng-model="stampReporterData.srd_intime" required is-open="fromDate1" datepicker-options="dateOptions" ng-disabled="true" date-disabled="disabled(date, mode)" ng-required="true" close-text="Close" show-button-bar="false" />
                                    <span class="input-group-addon" ng-click="open1($event,'fromDate1')"><i class="glyphicon glyphicon-calendar"></i></span>
                                </div>
                                <div class="col-sm-4">
                                    <label class="control-label">In Time Remark</label>
                                    <input type="text" class="form-control" ng-model="stampReporterData.srd_intime_remark">
                                </div>
                                <div class="col-sm-4">
                                    <label>Cognizable<span class="text-danger"> * </span> :&emsp;&emsp;&emsp;
                                        <input type="radio" ng-model="stampReporterData.srd_cognizable" value="SB">SB&emsp;
                                        <input type="radio" ng-model="stampReporterData.srd_cognizable" value="DB">DB
                                    </label>
                                </div>
                                  <div class="col-sm-4"><br>
                                	<label>Stamp Sufficient<span class="text-danger"> * </span>:&emsp;
                                    	<input type="radio" ng-model="stampReporterData.srd_stamp_suff" value="Yes">Yes&emsp;
                                   		<input type="radio" ng-model="stampReporterData.srd_stamp_suff" value="No">No
                                    </label>
                                </div> 

                            </div>
                            <div class="form-group pull-in clearfix">
                                <div class="col-sm-4">
                                    <label class="control-label">Caveat No.</label>
                                    <input type="text" class="form-control" ng-model="stampReporterData.srd_cav_no">
                                </div>
                                <div class="col-sm-4">
                                    <label class="control-label">Caveat Year</label>
                                    <input type="text" class="form-control" ng-model="stampReporterData.srd_cav_year">
                                </div>
                                <div class="col-sm-4">
                                    <label>Cause of Action  <span class="text-danger"> * </span>:&emsp;
                                        <input type="radio" ng-model="stampReporterData.srd_bench_code" value=8>Allahabad&emsp;
                                        <input type="radio" ng-model="stampReporterData.srd_bench_code" value=9>Lucknow
                                    </label>
                                </div>
                            </div>
                            <div class="form-group pull-in clearfix">
                                <div class="col-sm-4">
                                    <label class="control-label">Paper Filled</label>
                                    <input type="text" class="form-control" ng-model="stampReporterData.srd_paper_filed">
                                </div>
                                <div class="col-sm-4">
                                    <label class="control-label">Remarks</label>
                                    <textarea class="form-control" ng-model="stampReporterData.srd_remark"></textarea>
                                </div>
                                <!-- <div class="col-sm-4">
                                    <label class="control-label">Defective</label>
                                    <input type="checkbox" value="Y" ng-model="stampReporterData.srd_defective" />
                                </div> -->
                                
                            </div>

                            <!-- <div class="form-group pull-in clearfix" ng-if="stampReporterData.srd_defective">
                                <div class="col-sm-4">

                                    <label class="control-label">Case Type (Defective)<span class="text-danger"> * </span></label>
                                    <select class="form-control" id="defective_case_type" name="defective_case_type" ng-model="stampReporterData.defective_case_type" ng-options="caseType.ct_id as caseType.ct_name for caseType in caseTypeList">
                                        <option value="">Select Defective Case Type</option>
                                    </select>
                                </div>
                            </div> -->

                            <div class="form-group pull-in clearfix">
                                <div class="col-sm-4">
                                    <input type="submit" value="Submit" id="Submit" ng-click="submitReStempCaseByAppl(checkList,stampReporterData)" ng-disabled="buttonDisabled" data-loading-text="Loading..." class="btn btn-success" data-toggle="modal" />
                                </div>
                            </div>

                        </div>
                    </div>
                </div>

            </div>
        </div>
    </div>
</div>

</div>

</div>

</div>
</div>

</body>
<link rel='stylesheet' href='${pageContext.request.contextPath}/assets/plugins/bootstrap/css/bootstrap.min.css'>

<script type="text/javascript" src="${pageContext.request.contextPath}/js/scripts/controllers/scrutinyReStempCaseViewController.js"></script>
<script type="text/javascript" src="${pageContext.request.contextPath}/js/bootstrap/bootstrap.min.js"></script>
<script type="text/javascript" src="${pageContext.request.contextPath}/js/bootstrap/ui-bootstrap-tpls.0.11.2.js"></script>
<script type="text/javascript" src="${pageContext.request.contextPath}/js/angularJs/angular-tree-control.js"></script>

<script type="text/javascript" src="${pageContext.request.contextPath}/assets/js/apps.min.js"></script>
<script>
    $(document).ready(function() {
        App.init();

    });
</script>

</html>