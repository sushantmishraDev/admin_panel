<jsp:include page="../content/header2.jsp"></jsp:include>

<div id="content" class="content" ng-controller="scrutinyViewController">
   <div class="row">
<div class="col-md-4">
			        <div class="panel-group" id="accordion">
			        <div class="panel panel-inverse overflow-hidden">
							<div class="panel-heading">
								<h3 class="panel-title">
									<!-- <a class="accordion-toggle accordion-toggle-styled collapsed" data-toggle="collapse" data-parent="#accordion" href="#collapseThree"> -->
									    <i class="fa fa-plus-circle pull-right"></i> 
										Application Details
									</a>
								</h3>
							</div>
							<div id="collapseThree" class="panel-collapse collapse in">
								<div class="panel-body">
									<div class="table-responsive">
                                <table id="data-table" class="table table-striped table-bordered">
                                    <thead>
                                        <tr>
                                            <th>Diary No</th>
                                            <th>CaseType/ No/Year</th>
                                            <th>Applicant Name</th>
                                            <th>Application Type</th>
                                        </tr>
                                    </thead>
                                    <tbody>
                                        <tr class="odd gradeX">
                                             <td>{{application.ap_diary_no}}</td>
                                             <td>{{application.caseFileDetail.caseType.ct_label}}/{{application.caseFileDetail.fd_case_no}}/{{application.caseFileDetail.fd_case_year}}</td>
                                             <td>{{application.ap_applicant_name}}</td> 
                                             <td>1.&nbsp{{application.applicationType.at_name}}<br><span ng-repeat="subapp in application.subApplication">{{$index+2}}.&nbsp {{subapp.applicationType.at_name}}.&nbsp <br></td>
                                          </tr>
                                    </tbody>
                                </table>
                            </div>
								</div>
							</div>
						</div>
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
	                                                          <button class="btn btn-success" ng-click="showDocument(row)">View</button>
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
										Defects History
									</a>
								</h3>
							</div>
							<div id="collapseEleven" class="panel-collapse collapse in">
								<div class="panel-body">
									    <div class="table-responsive">
                                                        <table id="data-table" class="table table-striped table-bordered">
                                                            <thead>
                                                                  <tr>
                                                                        <th>Defect</th>
                                                                         <th>Remark</th>
                                                                        <th>Date</th>
                                                                  </tr>
                                                            </thead>
                                                            <tbody>
                                                                  <tr ng-repeat="row in checkListHistory" class="odd gradeX">
                                                                                        <td>{{row.checklist.name}}</td>
                                                                                        <td>{{row.cm_remark}}</td>   
                                                                                <td>{{row.cm_cr_date | date:"dd/MM/yyyy"}}</td>          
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
									<!-- <a  id ="link1" class="accordion-toggle accordion-toggle-styled collapsed" data-toggle="collapse" data-parent="#accordion1" href="#collapseTen" aria-controls="collapseThree" aria-expanded="false"
									 ng-click="toggle('collapseTen', 'link1')" > -->
									 <a  id ="link1" class="accordion-toggle accordion-toggle-styled collapsed" data-toggle="collapse" data-parent="#accordion1" href="#collapseTen" aria-controls="collapseThree" aria-expanded="false">
										<!-- <button class="accordion-toggle accordion-toggle-styled collapsed" data-toggle="collapse"  href="#collapseTen" aria-controls="collapseThree" aria-expanded="false"> -->
										<!--   <button class="btn btn-link collapsed" data-toggle="collapse" data-target="#collapseTen" aria-expanded="false" aria-controls="collapseTen"> -->
									    <i class="fa fa-plus-circle pull-right"></i> 
										Reject Remark
									</a>
								</h3>
							</div>
							<div id="collapseTen" class="panel-collapse collapse in">
								<div class="panel-body">
									    <div class="table-responsive">
									    
                                                        <table id="data-table" class="table table-striped table-bordered">
                                                            <thead>
                                                                  <tr>
                                                                        <th>No.</th>
                                                                           <th>Rejection Reason</th>
                                                                           <th>Select All Remarks <input id="{{row.c_id}}" type="checkbox" value="{{row.c_id}}" name="c_id"  ng-click="checkAll()"  ng-model="selectedAll"/></th>
        																	<th>Remark</th> 				                                                                
                                                                  </tr>
                                                            </thead>
                                                            <tbody>
                                                                  <tr ng-repeat="row in checkList | orderBy : 'name'" class="odd gradeX">
                                                                     <td>{{$index+1}}</td>
                                                                     <td>{{row.name}}</td>
                                                                     <td>
                                                                        <input type="checkbox" name="remark_id" id="remark_id" value={{row.c_id}} ng-click="checkedIndex(row)"	ng-model="row.checkbox" />
                                                                        </td> 
                                                                        <td>
<!-- 							                                            <input type="text" class="form-control" placeholder="remark" id="remark" name="remark" ng-model="row.c_remark" required> -->
																			<textarea class="form-control" ng-model="row.c_remark" rows="2"></textarea>
							                                            </td>  
                                                                                          
                                                                  </tr>
                                                            </tbody>
                                                      </table>
                                                      <input type="submit" value="Submit" id="Submit" ng-click="submit_rejectfile(checkList)" ng-disabled="buttonDisabled"
									data-loading-text="Loading..." class="btn btn-success"
									data-toggle="modal" />
                                                </div>
								</div>
							</div>
						</div>
						
					<div class="panel panel-inverse overflow-hidden">
							<div class="panel-heading">
								<h3 class="panel-title">
									<!-- <a class="accordion-toggle accordion-toggle-styled collapsed" data-toggle="collapse" data-parent="#accordion1" href="#collapseNine" aria-expanded="false" aria-controls="collapseThree"> -->
									<a class="accordion-toggle accordion-toggle-styled collapsed" data-toggle="collapse" href="#collapseNine" aria-expanded="false" aria-controls="collapseThree">
									    <i class="fa fa-plus-circle pull-right"></i> 
										Submit Remark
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
                                                                           <th>Submission Reason</th>
                                                                           <th>Select All Remarks <input id="{{row.c_id}}" type="checkbox" value="{{row.c_id}}" name="c_id"  ng-click="checkAllBs()"  ng-model="selectedAllBs"/></th>
        																	<th>Remark</th> 				                                                                
                                                                  </tr>
                                                            </thead>
                                                            <tbody>
                                                                  <tr ng-repeat="row in BsCheckList | orderBy : 'name'" class="odd gradeX">
                                                                     <td>{{$index+1}}</td>
                                                                     <td>{{row.name}}</td>
                                                                     <td>
                                                                        <input type="checkbox" name="remark_id" id="remark_id" value={{row.c_id}} ng-click="checkedBsIndex(row)"	ng-model="row.checkbox" />
                                                                        </td> 
                                                                        <td>
<!-- 							                                            <input type="text" class="form-control" placeholder="remark" id="remark" name="remark" ng-model="row.c_remark" required> -->
																			<textarea class="form-control" ng-model="row.c_remark" rows="2"></textarea>
							                                            </td>  
                                                                                          
                                                                  </tr>
                                                            </tbody>
                                                      </table>
                                                      <input type="submit" value="Submit" id="Submit" ng-click="submit_Bsfile(BsCheckList)" ng-disabled="row.checkbox"
									data-loading-text="Loading..." class="btn btn-success"
									data-toggle="modal" />
                                                </div>
								</div>
							</div>
						</div>		
						
						
						
						
						
						
						
						
						
						
					</div>
					
					
					
			    </div>
			    </div>
			    </div>
 </body>
  <link rel='stylesheet'
	href='${pageContext.request.contextPath}/assets/plugins/bootstrap/css/bootstrap.min.css'>

<script type="text/javascript"
	src="${pageContext.request.contextPath}/js/scripts/controllers/ApplicationScrutinyController.js"></script>
<script type="text/javascript"
	src="${pageContext.request.contextPath}/js/bootstrap/bootstrap.min.js"></script>
<script type="text/javascript"
	src="${pageContext.request.contextPath}/js/bootstrap/ui-bootstrap-tpls.0.11.2.js"></script>
<script type="text/javascript"
	src="${pageContext.request.contextPath}/js/angularJs/angular-tree-control.js"></script>
            
<script type="text/javascript" src="${pageContext.request.contextPath}/assets/js/apps.min.js"></script>
	<script>
		$(document).ready(function() {
			App.init();
			
		});
	</script>


</html>