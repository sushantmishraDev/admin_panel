<jsp:include page="../content/header2.jsp"></jsp:include>

<div id="content" class="content" ng-controller="scrutinyViewController">
	<div class="row">
		<div class="col-md-4">
			<div class="panel-group" id="accordion">
				<div class="panel panel-inverse overflow-hidden">
					<div class="panel-heading">
						<h3 class="panel-title">
							<!-- <a class="accordion-toggle accordion-toggle-styled collapsed" data-toggle="collapse" data-parent="#accordion" href="#collapseThree"> -->
							<i class="fa fa-plus-circle pull-right"></i> Caveat Details </a>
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
											<th>Caveator Name</th>

										</tr>
									</thead>
									<tbody>
										<tr class="odd gradeX">
											<td>{{caveat.cav_draft_no}}<br/>{{caveat.district.dt_name}}</td>
											<td>{{caveat.cav_diary_no}}</td>
											<td>{{caveat.caseType.ct_name}}</td>
											<td>{{caveat.cav_caveator_name}}</td>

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
							<!-- <a class="accordion-toggle accordion-toggle-styled" data-toggle="collapse" data-parent="#accordion" href="#collapseOne"> -->
							<i class="fa fa-plus-circle pull-right"></i> Petitioner Details </a>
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
											<th>Email Id</th>
											<th>Address</th>
											<th>Mobile No.</th>
										</tr>
									</thead>
									<tbody>
										<tr ng-repeat="row in petitionerDataList" class="odd gradeX">
											<td>{{row.cpt_name}}</td>
											<td>{{row.cpt_email}}</td>
											<td>{{row.cpt_address}}</td>
											<td>{{row.cpt_mobile}}</td>
										</tr>
									</tbody>
								</table>
							</div>
						</div>
					</div>
					<input type="hidden" class="form-control" value=${caseId }
						id="caseId" name="caseId"> <input type="hidden"
						class="form-control" value=${document_name } id="document_name"
						name="document_name">
				</div>
				<div class="panel panel-inverse overflow-hidden">
					<div class="panel-heading">
						<h3 class="panel-title">
							<!-- <a class="accordion-toggle accordion-toggle-styled collapsed" data-toggle="collapse" data-parent="#accordion" href="#collapseTwo"> -->
							<i class="fa fa-plus-circle pull-right"></i> Respondent Details </a>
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
											<th>Email Id</th>
											<th>Address</th>
											<th>Mobile No.</th>
										</tr>
									</thead>
									<tbody>
										<tr ng-repeat="row in respondentDataList" class="odd gradeX">
											<td>{{row.crt_name}}</td>
											<td>{{row.crt_email}}</td>
											<td>{{row.crt_address}}</td>
											<td>{{row.crt_mobile}}</td>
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
							<!-- <a class="accordion-toggle accordion-toggle-styled collapsed" data-toggle="collapse" data-parent="#accordion" href="#collapseTwo"> -->
							<i class="fa fa-plus-circle pull-right"></i> Extra Caveator </a>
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
											<th>Extra Caveator Name</th>
											<th>Email Id</th>
											<th>Address</th>
											<th>Mobile No.</th>
										</tr>
									</thead>
									<tbody>
										<tr ng-repeat="row in caveat.extraCaveatorDetails"
											class="odd gradeX">
											<td>{{row.ect_name}}</td>
											<td>{{row.ect_email}}</td>
											<td>{{row.ect_address}}</td>
											<td>{{row.ect_mobile}}</td>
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
							<!-- <a class="accordion-toggle accordion-toggle-styled collapsed" data-toggle="collapse" data-parent="#accordion" href="#collapseTwo"> -->
							<i class="fa fa-plus-circle pull-right"></i> Impunged Order </a>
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
											<th>Court Details <br /> Court Type <br /> District <br />
												Sub Court Name
											</th>
											<th>Lower Court Case Type</th>
											<th>Case No</th>
											<th>Case Year</th>
											<th>Decision Date</th>
										</tr>
									</thead>
									<tbody>
										<tr class="odd gradeX">
											<td><span ng-if="caveat.cav_court==1">Lower Court</span><span
												ng-if="caveat.cav_court==2">High Court</span> <br />{{caveat.district.dt_name}}
												<br />{{caveat.courtType.lct_name}}</td>
											<td>{{caveat.lcCaseType.ct_name}}</td>
											<td>{{caveat.cav_lc_case_no}}</td>
											<td>{{caveat.cav_lc_case_year}}</td>
											<td>{{caveat.cav_judgmnt_date | date:"dd/MM/yyyy"}}</td>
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
							<!-- <a class="accordion-toggle accordion-toggle-styled collapsed" data-toggle="collapse" data-parent="#accordion" href="#collapseTwo"> -->
							<i class="fa fa-plus-circle pull-right"></i> Extra Impunged Order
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
											<th>Court Details <br /> Court Type <br /> District <br />
												Sub Court Name
											</th>
											<th>Extra Lower Court Case Type</th>
											<th>Case No</th>
											<th>Case Year</th>
											<th>Decision Date</th>
										</tr>
									</thead>
									<tbody>
										<tr ng-repeat="row in caveat.extarCaveatImpugnedOrder"
											class="odd gradeX">
											<td><span ng-if="row.ec_io_court_type==1">Lower
													Court</span><span ng-if="row.ec_io_court_type==2">High
													Court</span> <br />{{row.district.dt_name}} <br />{{row.courtType.lct_name}}
											</td>
											<td>{{row.lcCaseType.ct_name}}</td>
											<td>{{row.ec_io_case_no}}</td>
											<td>{{row.ec_io_case_year}}</td>
											<td>{{row.ec_io_decision_date | date:"dd/MM/yyyy"}}</td>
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
							<!-- 	<a class="accordion-toggle accordion-toggle-styled collapsed" data-toggle="collapse" data-parent="#accordion" href="#collapseSeven"> -->
							<i class="fa fa-plus-circle pull-right"></i> E-Court Fee Details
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

										</tr>
									</thead>
									<tbody>
										<tr ng-repeat="row in courtFeeList" class="odd gradeX">
											<td>{{row.ccf_receipt_no}}<br/>{{status}}<br/>
											<button ng-show="status.includes('Receipt not locked')" class="btn btn-success" ng-click="lockReciept(row)">Lock</button></td>
											<td>{{row.ccf_amount}}</td>
											<td>{{row.ccf_date|date:"dd/MM/yyyy"}}</td>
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
							<i class="fa fa-plus-circle pull-right"></i> Uploaded Documents </a>
						</h3>
					</div>
					<div id="collapseEight" class="panel-collapse collapse in">
						<div class="panel-body">
							<div class="table-responsive">
								<table id="data-table"
									class="table table-striped table-bordered">
									<thead>
										<tr>
											<!-- <th>Document</th> -->
											<th>Name</th>
											<th>Pages</th>
											<th>view</th>

										</tr>
									</thead>
									<tbody>
										<tr ng-repeat="row in uploadedDocumentsList"
											class="odd gradeX">
											<!-- <td>{{row.indexField.if_lable}}</td> -->
											<td>{{row.cd_document_name}}</td>
											<td>{{row.cd_no_of_pages}}</td>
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
							<a class="accordion-toggle accordion-toggle-styled collapsed"
								data-toggle="collapse" data-parent="#accordion1"
								href="#collapseEleven"> <i
								class="fa fa-plus-circle pull-right"></i> Defects History
							</a>
						</h3>
					</div>
					<div id="collapseEleven" class="panel-collapse collapse in">
						<div class="panel-body">
							<div class="table-responsive">
								<table id="data-table"
									class="table table-striped table-bordered">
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
				<div class="panel panel-inverse overflow-hidden">
					<div class="panel-heading">
						<h3 class="panel-title">
							<a class="accordion-toggle accordion-toggle-styled collapsed"
								data-toggle="collapse" data-parent="#accordion1"
								href="#collapseNine"> <i
								class="fa fa-plus-circle pull-right"></i> Reject Remark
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
											<th>No.</th>
											<th>Rejection Reason</th>
											<th>Select All Remarks <input id="{{row.c_id}}"
												type="checkbox" value="{{row.c_id}}" name="c_id"
												ng-click="checkAll()" ng-model="selectedAll" /></th>
											<th>Remark</th>
										</tr>
									</thead>
									<tbody>
										<tr ng-repeat="row in checkList | orderBy : 'name'"
											class="odd gradeX">
											<td>{{$index+1}}</td>
											<td>{{row.name}}</td>
											<td><input type="checkbox" name="remark_id"
												id="remark_id" value={{row.c_id}}
												ng-click="checkedIndex(row)" ng-model="row.checkbox" /></td>
											<td>
												<!--                                                 <input type="text" class="form-control" placeholder="remark" id="remark" name="remark" ng-model="row.c_remark" required> -->
												<textarea class="form-control" ng-model="row.c_remark" maxlength=100
													rows="2"></textarea>
											</td>

										</tr>
									</tbody>
								</table>
							<!-- 	<input type="submit" class="btn btn-success center-block"
									value="Submit" id="Submit" ng-click="submit_file(checkList)"
									ng-disabled="buttonDisabled" data-loading-text="Loading..."
									class="btn btn-success" data-toggle="modal" /> -->
							</div>
						</div>
					</div>
				</div>

				<div class="panel panel-inverse overflow-hidden">
					<div class="panel-heading">
						<h3 class="panel-title">
							<a class="accordion-toggle accordion-toggle-styled collapsed"
								data-toggle="collapse" data-parent="#accordion1"
								href="#collapseTwelve"> <i
								class="fa fa-plus-circle pull-right"></i> Reporting
							</a>
						</h3>
					</div>
					<div id="collapseTwelve" class="panel-collapse collapse in">
						<div class="panel-body">
							<div class="table-responsive">
								<table id="data-table"
									class="table table-striped table-bordered">
									<thead>
										<tr>
											<th>Lower Court Case Type</th>
											<th>Case No</th>
											<th>Case Year</th>
											<th>Decision Date</th>
											<th>Mandamus Order</th>
											<th>Quashing Order</th>
										</tr>
									</thead>
									<tbody>
									<tr>
											<td>{{caveat.lcCaseType.ct_name}}</td>
											<td>{{caveat.cav_lc_case_no}}</td>
											<td>{{caveat.cav_lc_case_year}}</td>
											<td>{{caveat.cav_judgmnt_date | date:"dd/MM/yyyy"}}</td>									
										    <td><input type="radio" name="Mandamus" id="mandamus" ng-model="caveat.cav_mandamus_order" value="M"></td>
										    <td><input type="radio" name="Mandamus" id="mandamus" ng-model="caveat.cav_mandamus_order" value="Q"></td></tr>
										    
										    <tr ng-repeat="row in caveat.extarCaveatImpugnedOrder"	class="odd gradeX">
											<td>{{row.lcCaseType.ct_name}}</td>
											<td>{{row.ec_io_case_no}}</td>
											<td>{{row.ec_io_case_year}}</td>
											<td>{{row.ec_io_decision_date | date:"dd/MM/yyyy"}}</td>
											<td><input type="radio" id="mandamus" ng-model="row.ec_io_mandamus_order" value="M"></td>
										    <td><input type="radio"  id="mandamus" ng-model="row.ec_io_mandamus_order" value="Q"></td>
										</tr>
									</tbody>
								</table>
							</div> 
							<div class="col-sm-12"  ng-repeat="row in caveatCrimeDetails" ng-show="caveat.cav_case_type=='criminal'">
							<h4 >Crime Details  <input type="submit" class="btn btn-success" 
									value="Add More" id="Submit" ng-click="add_more()"
									  /></h4>
							
							 <div class="col-sm-3">
                                                    <label class="control-label">Crime Number</label>
                                                    <input type="text" class="form-control" ng-model="row.ccd_crime_number">
                                                    <input type="hidden" ng-model="caveat.caveatCrimeDetails.ccd_cav_mid" value="caveat.cav_id">
                                                </div>
							
							 <div class="col-sm-3">
                                                    <label class="control-label">Crime Year</label>
                                                    <input type="text" class="form-control" ng-model="row.ccd_crime_year">
                                                </div>
                              <div class="col-sm-3">
                                                    <label class="control-label">District</label>
                                                    <select class="form-control" ng-model="row.ccd_district"
                                                    ng-value="caveat.cav_dist_mid" ng-options="district.dt_id as district.dt_name for district in districtList | filter: dt_id : caveat.cav_dist_mid">
                                                        <option value="">Select District</option>
                                                    </select>
                                                </div>     
                               <div class="col-sm-3">
                                                    <label class="control-label">Police Station</label>
                                                    <select class="form-control" ng-model="row.ccd_police_stn" ng-options="policeStaion.pt_id as policeStaion.pt_name for policeStaion in policeStn | filter: {pt_dist_mid : row.ccd_district}">
                                                        <option value="">Select Police Station</option>
                                                    </select>
                                                </div>
                                <div class="col-sm-3">
                                                    <label class="control-label">Accused Name</label>
                                                    <input type="text" ng-model="row.ccd_accused_name" class="form-control" >
                                                </div>  
                                                
                                                             
                                                </div> 
                                               
                                                             
                          <div class="col-sm-12" ng-repeat="row in caveatStDetails" ng-show="caveat.cav_case_type =='criminal'">                      
                        <h4  style="margin-top: 25px;">ST. Details <input type="submit" class="btn btn-success" 
									value="Add More" id="Submit" ng-show="$index==caveatStDetails.length-1" ng-click="add_more_stDetails()"
									  /><input type="submit" class="btn btn-success" 
									value="Remove" id="Submit" ng-show="$index < caveatStDetails.length-1" ng-click="removeColumn($index)"
									  /></h4>
                         
							
							 <div class="col-sm-3">
                                                    <label class="control-label">ST Number</label>
                                                    <input type="text" class="form-control" ng-model="row.csd_st_number">
                                                </div>
							
							 <div class="col-sm-3">
                                                    <label class="control-label">ST Year</label>
                                                    <input type="text" class="form-control" ng-model="row.csd_st_year">
                                                </div>
                              <div class="col-sm-3">
                                                    <label class="control-label">Case Type</label>
                                                    <select class="form-control" ng-model="row.csd_case_type" ng-options="caseType.ct_id as caseType.ct_name for caseType in lowerCourtCaseTypes">
                                                        <option value="">Select Case Type</option>
                                                    </select>
                                                </div>    
                                
                                 <div class="col-sm-3">
                                                    <label class="control-label">Judge Name</label>
                                                    <input type="text" class="form-control" ng-model="row.csd_judge_name">
                                                </div>                 
                               <div class="col-sm-3">
                                                    <label class="control-label">Judge Designation</label>
                                                    <select class="form-control" ng-model="row.csd_judge_designation" ng-options="court.lct_id as court.lct_name for court in lowerCourtList">
                                                        <option value="">Select Application Type</option>
                                                    </select>
                                                </div>
                                <div class="col-sm-4">
                                                    <label class="control-label">Order Date</label>
                                                    <input type="text" class="form-control" datepicker-popup="{{format1}}" name="fromDate1" ng-model="row.csd_order_date" required is-open="fromDate1" datepicker-options="dateOptions" ng-disabled="true" date-disabled="disabled(date, mode)" ng-required="true" close-text="Close" show-button-bar="false" />
                                                    <span class="input-group-addon" ng-click="open1($event,'fromDate1')"><i class="glyphicon glyphicon-calendar"></i></span>
                                                </div>       
                                                
                                                          
                                                </div>                                                      
						</div>
							<input type="submit" class="btn btn-success center-block"
									value="Submit" id="Submit" ng-click="submit_file(checkList)"
									ng-disabled="!caveat.cav_mandamus_order" data-loading-text="Loading..."
									class="btn btn-success" data-toggle="modal" />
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
	src="${pageContext.request.contextPath}/js/scripts/controllers/CaveatScrutinyController.js?v=1"></script>
<script type="text/javascript"
	src="${pageContext.request.contextPath}/js/bootstrap/bootstrap.min.js"></script>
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