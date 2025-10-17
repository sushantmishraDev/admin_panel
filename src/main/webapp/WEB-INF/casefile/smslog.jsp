<div class="modal-body">
		<div class="panel-body">
			<div class="table-responsive">
                <table id="data-table" class="table table-striped table-bordered">
                   <thead>
                         <tr>
                               <th>SMS</th>
                                <th>Mobile</th>
                                <th>Date</th>                                                                        
                         </tr>
                   </thead>
                   <tbody>
                         <tr ng-repeat="row in smsLog" class="odd gradeX">
                                               <td>{{row.sl_text}}</td>
                                               <td>{{row.sl_mobile_no}}</td>  
                                               <td>{{row.sl_cr_date | date:"dd/MM/yyyy HH:mm:ss"}}</td>
                         </tr>
                   </tbody>
            	</table>
        	</div>
		</div>
</div>