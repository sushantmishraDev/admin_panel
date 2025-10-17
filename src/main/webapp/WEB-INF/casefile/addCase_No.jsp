
<form class="form-horizontal reduce-gap" name="addAppno" novalidate
	enctype="multipart/form-data" role="form">
	<div class="modal-body">
		<div ng-if="errorlist" class="alert alert-block alert-danger">
			<ul>
				<span ng-repeat="errors in errorlist "> <span
					ng-repeat="n in errors track by $index">
						<li>{{(n)}}</li>
				</span>
				</span>
			</ul>
		</div>
			<div class="row">
			<div class="form-group">
				<label class="control-label col-md-4">Draft No<span
					class="text-danger"> * </span></label>
				<div class="col-md-4">
				{{row.caseType.ct_name}}
					<input type="text" name="draft_no" id="draft_no" style="color: black;"
						ng-model="registerFile.rcd_draft_no"class="form-control col-md-4" ng-readonly="true"  />
				</div>
			</div>
		</div>
			<div class="row">
			<div class="form-group">
				<label class="control-label col-md-4">Dairy No<span
					class="text-danger"> * </span></label>
				<div class="col-md-4">
				{{row.caseType.ct_name}}
					<input type="text" name="diary_no" id="diary_no" style="color: black;"
						ng-model="registerFile.rcd_diary_no"class="form-control col-md-4" ng-readonly="true"  />
				</div>
			</div>
		</div>
		<div class="row">
			<div class="form-group">
				<label class="control-label col-md-4">Petitioner Name<span
					class="text-danger"> * </span></label>
				<div class="col-md-4">
				{{row.caseType.ct_name}}
					<input type="text" name="case_type" id="case_type" style="color: black;"
						ng-model="registerFile.petitionerDetails.pt_name"class="form-control col-md-4" ng-readonly="true"  />
				</div>
			</div>
		</div>
		
		<div class="row">
			<div class="form-group">
				<label class="control-label col-md-4">Respondent Name<span
					class="text-danger"> * </span></label>
				<div class="col-md-4">
				{{row.caseType.ct_name}}
					<input type="text" name="case_type" id="case_type" style="color: black;"
						ng-model="registerFile.respondentDetails.rt_name"class="form-control col-md-4" ng-readonly="true"  />
				</div>
			</div>
		</div>
		
		<div class="row">
			<div class="form-group">
				<label class="control-label col-md-4">Case Type<span
					class="text-danger"> * </span></label>
				<div class="col-md-4">
				{{row.caseType.ct_name}}
					<!-- <input type="text" name="case_type" id="case_type" style="color: black;"
						ng-model="registerFile.caseType.ct_name"class="form-control col-md-4" ng-readonly="true"  /> -->
						
						 <select class="form-control" id="case_type" name="case_type" ng-model="registerFile.rcd_ct_id" ng-options="caseType.ct_id as caseType.ct_name for caseType in caseTypeList">
                                                        <option value="">Select Case Type</option>
                                                    </select>
				</div>
			</div>
		</div>

		<div class="row">
			<div class="form-group">
				<label class="control-label col-md-4">Case No.<span
					class="text-danger"> * </span></label>
				<div class="col-md-4">
					<input type="number" name="case_no" id="case_id"
						ng-model="registerFile.rcd_case_no" placeholder="Enter case No."
						class="form-control col-md-4" />
				</div>
			</div>
		</div>
		<div class="row">
			<div class="form-group">
				<label class="control-label col-md-4">Case Year<span
					class="text-danger"> * </span></label>
				<div class="col-md-4">
					<input type="number" ng-minlength=4 ng-maxlength=4
						name="case_year" id="case_year" ng-readonly="true" 
						ng-model="registerFile.rcd_case_year" placeholder="Enter Case Year" 
						class="form-control col-md-4" />
				</div>
			</div>
		</div>
	
		<div ng_show ="registerFile.stampReporterData.srd_app_type1" class="row">
			<div class="form-group">
				<label class="control-label col-md-4">Application Type 1<span
					class="text-danger"> * </span></label>
				<div class="col-md-4">
				
				<select class="form-control" ng-model="registerFile.stampReporterData.srd_app_type1" ng-options="applicationType.at_id as applicationType.at_name for applicationType in applicationTypeList | orderBy:'at_name'">
                                                        <option value="">Select Application Type</option>
                                                    </select>
				
					<!-- <input type="text" name="at1" id="at1" style="color: black;"
						ng-model="registerFile.stampReporterData.applicationType1.at_name"class="form-control col-md-4" ng-readonly="true"  /> -->
				</div>
			</div>
		</div>
		<div ng_show ="registerFile.stampReporterData.srd_app_type1" class="row">
			<div class="form-group">
				<label class="control-label col-md-4">App No<span
					class="text-danger"> * </span></label>
				<div class="col-md-4">
					<input type="number"
						name="an1" id="an1"
						ng-model="registerFile.stampReporterData.srd_app_type1_no" placeholder="Enter App  No"
						class="form-control col-md-4" />
				</div>
			</div>
		</div>
		<div ng_show ="registerFile.stampReporterData.srd_app_type1" class="row">
			<div class="form-group">
				<label class="control-label col-md-4">App Year<span
					class="text-danger"> * </span></label>
				<div class="col-md-4">
					<input type="number" ng-minlength=4 ng-maxlength=4
						name="ay1" id="ay1"
						ng-model="registerFile.stampReporterData.srd_app_type1_year" placeholder="Enter App Year"
						class="form-control col-md-4" />
				</div>
			</div>
		</div>
		
		
		<div ng_show ="registerFile.stampReporterData.srd_app_type2" class="row">
			<div class="form-group">
				<label class="control-label col-md-4">Application Type 2<span
					class="text-danger"> * </span></label>
				<div class="col-md-4">
				
					<!-- <input type="text" name="at2" id="at2" style="color: black;"
						ng-model="registerFile.stampReporterData.applicationType2.at_name"class="form-control col-md-4" ng-readonly="true"  /> -->
						
						<select class="form-control" ng-model="registerFile.stampReporterData.srd_app_type2" ng-options="applicationType.at_id as applicationType.at_name for applicationType in applicationTypeList | orderBy:'at_name'">
                                                        <option value="">Select Application Type</option>
                                                    </select>
				</div>
			</div>
		</div>
		<div ng_show ="registerFile.stampReporterData.srd_app_type2" class="row">
			<div class="form-group">
				<label class="control-label col-md-4">App No<span
					class="text-danger"> * </span></label>
				<div class="col-md-4">
					<input type="number"
						name="an2" id="an2"
						ng-model="registerFile.stampReporterData.srd_app_type2_no" placeholder="Enter App  No"
						class="form-control col-md-4" />
				</div>
			</div>
		</div>
		<div ng_show ="registerFile.stampReporterData.srd_app_type2" class="row">
			<div class="form-group">
				<label class="control-label col-md-4">App Year<span
					class="text-danger"> * </span></label>
				<div class="col-md-4">
					<input type="number" ng-minlength=4 ng-maxlength=4
						name="ay2" id="ay2"
						ng-model="registerFile.stampReporterData.srd_app_type2_year" placeholder="Enter App Year"
						class="form-control col-md-4" />
				</div>
			</div>
		</div>
		
		
		
		<div ng_show ="registerFile.stampReporterData.srd_app_type3" class="row">
			<div class="form-group">
				<label class="control-label col-md-4">Application Type 3<span
					class="text-danger"> * </span></label>
				<div class="col-md-4">
				
					<!-- <input type="text" name="at3" id="at3" style="color: black;"
						ng-model="registerFile.stampReporterData.applicationType3.at_name"class="form-control col-md-4" ng-readonly="true"  /> -->
						
						<select class="form-control" ng-model="registerFile.stampReporterData.srd_app_type3" ng-options="applicationType.at_id as applicationType.at_name for applicationType in applicationTypeList | orderBy:'at_name'">
                                                        <option value="">Select Application Type</option>
                                                    </select>
				</div>
			</div>
		</div>
		
		<div ng_show ="registerFile.stampReporterData.srd_app_type3" class="row">
			<div class="form-group">
				<label class="control-label col-md-4">App No<span
					class="text-danger"> * </span></label>
				<div class="col-md-4">
					<input type="number"
						name="an3" id="an3"
						ng-model="registerFile.stampReporterData.srd_app_type3_no" placeholder="Enter App  No"
						class="form-control col-md-4" />
				</div>
			</div>
		</div>
		<div ng_show ="registerFile.stampReporterData.srd_app_type3" class="row">
			<div class="form-group">
				<label class="control-label col-md-4">App Year<span
					class="text-danger"> * </span></label>
				<div class="col-md-4">
					<input type="number" ng-minlength=4 ng-maxlength=4
						name="ay3" id="ay3"
						ng-model="registerFile.stampReporterData.srd_app_type3_year" placeholder="Enter App Year"
						class="form-control col-md-4" />
				</div>
			</div>
		</div>
		
		
		<div ng_show ="registerFile.stampReporterData.srd_app_type4" class="row">
			<div class="form-group">
				<label class="control-label col-md-4">Application Type 4<span
					class="text-danger"> * </span></label>
				<div class="col-md-4">
				<!-- 
					<input type="text" name="at4" id="at4" style="color: black;"
						ng-model="registerFile.stampReporterData.applicationType4.at_name"class="form-control col-md-4" ng-readonly="true"  /> -->
						
						
						<select class="form-control" ng-model="registerFile.stampReporterData.srd_app_type4" ng-options="applicationType.at_id as applicationType.at_name for applicationType in applicationTypeList | orderBy:'at_name'">
                                                        <option value="">Select Application Type</option>
                                                    </select>
				</div>
			</div>
		</div>
		
		<div ng_show ="registerFile.stampReporterData.srd_app_type4" class="row">
			<div class="form-group">
				<label class="control-label col-md-4">App No<span
					class="text-danger"> * </span></label>
				<div class="col-md-4">
					<input type="number"
						name="an4" id="an4"
						ng-model="registerFile.stampReporterData.srd_app_type4_no" placeholder="Enter App  No"
						class="form-control col-md-4" />
				</div>
			</div>
		</div>
		<div ng_show ="registerFile.stampReporterData.srd_app_type4" class="row">
			<div class="form-group">
				<label class="control-label col-md-4">App Year<span
					class="text-danger"> * </span></label>
				<div class="col-md-4">
					<input type="number" ng-minlength=4 ng-maxlength=4
						name="ay4" id="ay4"
						ng-model="registerFile.stampReporterData.srd_app_type4_year" placeholder="Enter App Year"
						class="form-control col-md-4" />
				</div>
			</div>
		</div>
		
		
		
		<div ng_show ="registerFile.stampReporterData.srd_app_type5" class="row">
			<div class="form-group">
				<label class="control-label col-md-4">Application Type 5<span
					class="text-danger"> * </span></label>
				<div class="col-md-4">
				
					<!-- <input type="text" name="at5" id="at5" style="color: black;"
						ng-model="registerFile.stampReporterData.applicationType5.at_name"class="form-control col-md-4" ng-readonly="true"  />
						 -->
						
						<select class="form-control" ng-model="registerFile.stampReporterData.srd_app_type5" ng-options="applicationType.at_id as applicationType.at_name for applicationType in applicationTypeList | orderBy:'at_name'">
                                                        <option value="">Select Application Type</option>
                                                    </select>
				</div>
			</div>
		</div>
		
		<div ng_show ="registerFile.stampReporterData.srd_app_type5" class="row">
			<div class="form-group">
				<label class="control-label col-md-4">App No<span
					class="text-danger"> * </span></label>
				<div class="col-md-4">
					<input type="number"
						name="an5" id="an5"
						ng-model="registerFile.stampReporterData.srd_app_type5_no" placeholder="Enter App  No"
						class="form-control col-md-4" />
				</div>
			</div>
		</div>
		<div ng_show ="registerFile.stampReporterData.srd_app_type5" class="row">
			<div class="form-group">
				<label class="control-label col-md-4">App Year<span
					class="text-danger"> * </span></label>
				<div class="col-md-4">
					<input type="number" ng-minlength=4 ng-maxlength=4
						name="ay5" id="ay5"
						ng-model="registerFile.stampReporterData.srd_app_type5_year" placeholder="Enter App Year"
						class="form-control col-md-4" />
				</div>
			</div>
		</div>
		
		
		

			<div class="row">
			<div class="form-group">
				<label class="control-label col-md-4"><span class="text-danger"></span></label>
				<div class="col-md-4">
					<button  ng-show="" class="remove" ng-click="removeColumn($index)">x</button>
					<button ng-show="application.subApplication.length==0"  class="addfields" ng-click="addNewColumn()" class="form-control col-md-4" />
					Add Application
				</div>
			</div>
		</div>

	</div>
	<div class="modal-footer">
		<div>
			<input type="submit" value="Submit"
				ng-disabled="!registerFile.rcd_case_no || !registerFile.rcd_case_year || (registerFile.stampReporterData.srd_app_type1 && (!registerFile.stampReporterData.srd_app_type1_no
				|| !registerFile.stampReporterData.srd_app_type1_year))
				|| (registerFile.stampReporterData.srd_app_type2 && (!registerFile.stampReporterData.srd_app_type2_no
				|| !registerFile.stampReporterData.srd_app_type2_year
				  ))
				  || (registerFile.stampReporterData.srd_app_type3 && (!registerFile.stampReporterData.srd_app_type3_no
				|| !registerFile.stampReporterData.srd_app_type3_year
				  ))
				  || (registerFile.stampReporterData.srd_app_type4 && (!registerFile.stampReporterData.srd_app_type4_no
				|| !registerFile.stampReporterData.srd_app_type4_year
				  ))
				  || (registerFile.stampReporterData.srd_app_type5 && (!registerFile.stampReporterData.srd_app_type5_no
				|| !registerFile.stampReporterData.srd_app_type5_year
				  ))"
				ng-click="addCaseNoYear(registerFile)" class="btn btn-success" />
			<button type="button" class="btn btn-danger" data-dismiss="modal">Cancel</button>
		</div>
	</div>
</form>
