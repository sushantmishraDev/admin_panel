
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

		<!-- <div class="row">
			<div class="form-group">
				<label class="control-label col-md-4">Application Type<span
					class="text-danger"> * </span></label>
				<div class="col-md-4">
					<select class="form-control col-md-4"ng-model="application.ap_at_mid"
							ng-options="at.at_id as at.at_name for at in applications  | orderBy:'at_name'">
						<option value="">Select Document Type</option>
					</select>
				</div>
			</div>
		</div> -->
			<div class="row">
			<div class="form-group">
				<label class="control-label col-md-4">Application Draft No<span
					class="text-danger"> * </span></label>
				<div class="col-md-4">
					<input type="text" name="app_name" id="ap_name" ng-model="application.ap_draft_no" ng-readonly="true" 
						class="form-control col-md-4" />
				</div>
			</div>
		</div>
			<div class="row">
			<div class="form-group">
				<label class="control-label col-md-4">Application Diary No<span
					class="text-danger"> * </span></label>
				<div class="col-md-4">
					<input type="text" name="app_name" id="ap_name"ng-model="application.ap_diary_no" ng-readonly="true" 
						class="form-control col-md-4" />
				</div>
			</div>
		</div>
		<div class="row">
			<div class="form-group">
				<label class="control-label col-md-4">Application Type<span
					class="text-danger"> * </span></label>
				<div class="col-md-4">
					<input type="text" name="app_name" id="ap_name"ng-model="application.applicationType.at_name" ng-readonly="true" 
						class="form-control col-md-4" />
				</div>
			</div>
		</div>

		<div class="row">
			<div class="form-group">
				<label class="control-label col-md-4">Application No.<span
					class="text-danger"> * </span></label>
				<div class="col-md-4">
					<input type="number" name="app_no" id="ap_id"
						ng-model="application.ap_no" placeholder="Enter App No."
						class="form-control col-md-4" />
				</div>
			</div>
		</div>
		<div class="row">
			<div class="form-group">
				<label class="control-label col-md-4">Application Year<span
					class="text-danger"> * </span></label>
				<div class="col-md-4">
					<input type="number" ng-minlength=4 ng-maxlength=4 name="application.ap_year" id="ap_year" 
						ng-model="application.ap_year"  placeholder="Enter Year No." 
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
					 Application With
						
				</div>
			</div>
		</div>
		
		<!-- 
		<div class="row">
			
				<button  ng-show="" class="remove" ng-click="removeColumn($index)">x</button>
				<button ng-show="application.subApplication.length==0"  class="addfields" ng-click="addNewColumn()">AddColumn</button>
		
		</div> -->

		 <div class="row">

			<fieldset ng-repeat="subapplication in subapplications">
				<div class="form-group">
					<label class="control-label col-md-4">Application With:<span class="text-danger"> * </span></label>
					<div class="col-md-4">
						<div>
							<select ng-show="!subapplication.applicationType.at_name" class="form-control col-md-4" ng-model="subapplication.sb_ap_at_mid" 
								ng-options="at.at_id as at.at_name for at in applications  | orderBy:'at_name'" >
							   <option value="">Select Application Type</option>
							</select>
							
							<input type="text" ng-show="subapplication.applicationType.at_name" name="subapp_name" id="ap_name"  ng-model="subapplication.applicationType.at_name" ng-readonly="true" 
						class="form-control col-md-4" />
						
							<input type="number" class="form-control col-md-4" ng-model="subapplication.sb_ap_no" name=""placeholder="Application No" required> 
                            <input type="number" class="form-control col-md-4" ng-model="subapplication.sb_ap_year" name=""placeholder="Application Year" required> 
								
								<!-- <input
								type="number" ng-model="subapplication.sb_ap_from_page" class="form-control col-md-2" name=""
								placeholder="From Page" required>
								
								 <input type="number" ng-model="subapplication.sb_ap_to_page"
								class="form-control col-md-2" name="" placeholder="To Page"
								required>  -->
								

							<button  ng-show="$index >subapplications.length-2" class="remove" ng-click="removeColumn($index)">x</button>

							<button ng-show="$index >subapplications.length-2" class="addfields" ng-click="addNewColumn()">
							Add Other Application</button>

						</div>





					</div>


				</div>
			</fieldset>





		</div> 



	</div>
	<div class="modal-footer">
		<div>
			<input type="submit" value="Submit"
				ng-disabled="!application.ap_no || !application.ap_year || !application.ap_at_mid || btDisabled==true"
				ng-click="addApplicationNo(application,subapplications)" class="btn btn-success" />
			<button type="button" class="btn btn-danger" data-dismiss="modal">Cancel</button>
		</div>
	</div>
</form>
