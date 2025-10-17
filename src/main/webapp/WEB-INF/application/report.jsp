<div class="modal-body">
		<div class="panel-body">
			<div id="report_table" class="table-responsive">
			
                <table width="100%" id="data-table" class="table table-striped table-bordered">
                   <tbody>
                   		<th>MetaData Types</th>
                   		<th>Details</th>
                   		<th>Remark</th>
                         <tr class="odd gradeX">
                                <td style="width:25%;font-weight: bold;">Case Type/No/Year</td>
                                <td style="width:40%;">{{srd.application.caseFileDetail.caseType.ct_label}}/
                                {{srd.application.caseFileDetail.fd_case_no}}/{{srd.application.caseFileDetail.fd_case_year}}</td>   
                                <td style="width:20%;"></td>                                                                     
                         </tr>
                         <tr class="odd gradeX">
                                <td style="font-weight: bold;">Application Diary No</td> 
                                <td>{{srd.application.ap_diary_no}}</td> 
                                <td style="width:20%;"></td>                                                                      
                         </tr>
                   		<tr class="odd gradeX">
                                <td style="font-weight: bold;">Application Type</td> 
                                <td>{{srd.application.applicationType.at_name}}</td>  
                                <td style="width:20%;"></td>                                                                     
                         </tr>
                         <tr class="odd gradeX">
                                <td style="font-weight: bold;">Application No/Year</td> 
                                <td>{{srd.application.ap_no}}/{{srd.application.ap_year}}</td>   
                                <td style="width:20%;"></td>                                                                    
                         </tr>
                          <tr class="odd gradeX">
                                <td style="font-weight: bold;">Reporting Done By BS <!-- <br><br><span style="float: right; font-weight: bold;">{{srd.submiteBSmapping[0].userMaster.um_fullname}} (B.S.)</span> --></td>
                                <td>
                                   <span ng-repeat ="submitBSM in srd.submiteBSmapping">
                                   		<span ng-if ="srd.submiteBSmapping.length > 1">{{$index+1}})&nbsp</span>
                                   		{{submitBSM.checklist.name}}<br>
                                   </span>
                                </td>
                                <td style="width:20%;">
                                	<span ng-repeat ="subBSM in srd.submiteBSmapping">
                                		<span ng-if ="srd.submiteBSmapping.length > 1">{{$index+1}})&nbsp</span>
                                		{{subBSM.cm_remark}}<br>
                                	</span>
                                </td>
                                	
                         </tr>
                          <tr class="odd gradeX">
                                <td style="font-weight: bold;">Cause of Defects</td> 
                                <td>
                                	<span ng-repeat ="caseDefList in srd.casecheckList">
                                	<span ng-if ="srd.casecheckList.length > 1">{{$index+1}})&nbsp</span>
                                	{{caseDefList.checklist.name}}<br>
                                	</span>
                               </td>
                                <td style="width:20%;">
                                	<span ng-repeat ="caseDefRmk in srd.casecheckList">
                                       <span ng-if ="srd.casecheckList.length > 1">{{$index+1}})&nbsp</span>
                                      {{caseDefRmk.cm_remark}}<br>
                                    </span>
                               </td>                                                                       
                         </tr>
                         
                         <tr class="odd gradeX">
                                <td style="font-weight: bold;">Stamp (Rs.)</td>
                                <td>
                                	<span ng-repeat ="appCourtFee in srd.applicationCourtFee">
                                	   <span ng-if ="srd.applicationCourtFee.length > 1">{{$index+1}})&nbsp</span>
                                	   {{appCourtFee.acf_amount}}<br>
                                	</span>
                                </td>  
                                <td style="width:20%;"></td>
                         </tr>
                         <tr class="odd gradeX">
                                <td style="font-weight: bold;">Stamp Sufficient</td>
                                <td>{{srd.srd_stamp_suff}}</td>
                                <td style="width:20%;"></td>  
                         </tr>
                         <tr class="odd gradeX">
                                <td style="font-weight: bold;">Papers Filed</td>
                                <td>{{srd.srd_paper_filed}}</td> 
                                <td style="width:20%;"></td> 
                         </tr>
                         <tr class="odd gradeX">
                                <td style="font-weight: bold;">Intime Upto</td>
                                <td>{{srd.srd_intime | date:"dd/MM/yyyy"}}</td>  
                                <td style="width:20%;">{{srd.srd_intime_remark}}</td>
                         </tr>
                         <!-- <tr class="odd gradeX">
                                <td>Intime Remark</td>
                                <td>{{srd.srd_intime_remark}}</td>  
                                <td style="width:20%;"></td>
                         </tr> -->
                         <tr class="odd gradeX">
                                <td style="font-weight: bold;">Cognizable By</td>
                                <td>{{srd.srd_cognizable}}</td> 
                                <td style="width:20%;"></td> 
                         </tr>
                         <tr class="odd gradeX">
                                <td style="font-weight: bold;">Cause of Action Arises At</td>
                                <td ng-if="srd.srd_bench_code==8">Allahabad</td>
                                <td ng-if="srd.srd_bench_code==9">Lucknow</td>
                                <td style="width:20%;"></td>  
                         </tr>
                         <tr class="odd gradeX">
                                <td style="font-weight: bold;">Remarks, if any</td>
                                <td>{{srd.srd_remark}}</td>  
                                <td style="width:20%;"></td>
                         </tr>
                         <tr class="odd gradeX">
                                <td style="font-weight: bold;">Category </td>
                                <td>{{srd.srd_category}}</td> 
                                <td style="width:20%;"></td> 
                         </tr>
                         <tr class="odd gradeX">
                                <td style="font-weight: bold;">Date</td>
                                <td>{{srd.srd_cr_date | date:"dd/MM/yyyy"}}</td>  
                                <td style="width:20%;"></td>
                         </tr>
                         <tr class="odd gradeX">
                                <td style="vertical-align: top;font-weight: bold;">Stamp Reporting By</td>
                                <td>
                                	<span style="text-transform: capitalize;" >{{srd.registarVerify.userMaster.um_fullname | lowercase}} (R.G.)</span><br>
                                	{{srd.submiteBSmapping[0].userMaster.um_fullname}} (B.S.)<br>
                                	 Suresh Srivastava, (S.O.)<br>
                                	<span style="text-transform: capitalize;" >{{srd.userMaster.um_fullname | lowercase}} (R.O.)</span>
                                </td>  
                                <td style="width:20%;"></td>
                         </tr>
                    </tbody>
            	</table>
            	
        	</div>
        	<button id="btnPrintReport" class="btn btn-success" ng-click="getStampReportPrint()">Print</button>
        	<!-- <button  class="btn btn-success">Previous</button>
        	<butto class="btn btn-success">Next</button> -->
		</div>
</div>
