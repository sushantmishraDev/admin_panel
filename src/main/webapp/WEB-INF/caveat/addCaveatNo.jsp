
<form class="form-horizontal reduce-gap" name="addCaveatno" novalidate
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
				<label class="control-label col-md-4">Draft No.<span
					class="text-danger"> * </span></label>
				<div class="col-md-4">
					<input type="text" name="draft_no" id="draft_no" style="color: black;"
						ng-model="caveat[0]"class="form-control col-md-4" ng-readonly="true"  />
				</div>
			</div>
		</div>
			<div class="row">
			<div class="form-group">
				<label class="control-label col-md-4">Dairy No.<span
					class="text-danger"> * </span></label>
				<div class="col-md-4">
					<input type="text" name="diary_no" id="diary_no" style="color: black;"
						ng-model="caveat[1]"class="form-control col-md-4" ng-readonly="true"  />
				</div>
			</div>
		</div>
		<div class="row">
			<div class="form-group">
				<label class="control-label col-md-4">Case Type<span
					class="text-danger"> * </span></label>
				<div class="col-md-4">
					<input type="text" name="caveat_type" id="caveat_type" style="color: black;"
						ng-model="caveat[4]"class="form-control col-md-4" ng-readonly="true"  />
				</div>
			</div>
		</div>

		<div class="row">
			<div class="form-group">
				<label class="control-label col-md-4">Caveat No.<span
					class="text-danger"> * </span></label>
				<div class="col-md-4">
					<input type="number" name="caveat_no" id="caveat_id"
						ng-model="caveat[6]" placeholder="Enter Caveat No."
						class="form-control col-md-4" />
				</div>
			</div>
		</div>
		<div class="row">
			<div class="form-group">
				<label class="control-label col-md-4">Caveat Year<span
					class="text-danger"> * </span></label>
				<div class="col-md-4">
					<input type="number" ng-minlength=4 ng-maxlength=4
						name="caveat_year" id="caveat_year"
						ng-model="caveat[7]" placeholder="Enter Caveat Year"
						class="form-control col-md-4" />
				</div>
			</div>
		</div>
	</div>
	<div class="modal-footer">
		<div>
			<input type="submit" value="Submit"
				ng-disabled="!caveat[6] || !caveat[7]"
				ng-click="addCaveatNoYear(caveat)" class="btn btn-success" />
			<button type="button" class="btn btn-danger" data-dismiss="modal">Cancel</button>
		</div>
	</div>
</form>
