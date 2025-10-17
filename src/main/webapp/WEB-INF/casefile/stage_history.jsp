<div class="modal-body">
		<div class="panel-body">
		<span ng-show="casefile.rcd_stage_lid==1000043 || casefile.rcd_stage_lid==1000049" style="color:blue"><b>{{casefile.caseType.ct_name}} /{{casefile.rcd_case_no}} /{{casefile.rcd_case_year}}</b></span><br/>
			<div class="table-responsive">			
                <table id="data-table" class="table table-striped table-bordered">
	                <thead>
	                      <tr>
	                            <th>Diary No</th>
	                             <th>Stage</th>
	                             <th>Date</th>      
	                             <th>Reporting By</th>                                                                   
	                      </tr>
	                </thead>
	                <tbody>
	                      <tr ng-repeat="row in caseHistory | orderBy : 'rcs_cr_date'" class="odd gradeX">
                             <td>{{casefile.rcd_diary_no}}</td>
                             <td>{{row.lkStage.lk_longname}}</td>  
                             <td>{{row.rcs_cr_date | date:"dd/MM/yyyy HH:mm:ss"}}</td>
                             <td ng-if ="row.userMaster.um_id!=110">{{row.userMaster.um_fullname}}</td>
                             <td ng-if ="row.userMaster.um_id==110"></td>
	                      </tr>
	                </tbody>
            	</table>
        	</div>
		</div>
		
			<span style="color:red"><b>Disclaimer : Report is based on data available on e-Filing portal.</b></span><br/>
</div>
