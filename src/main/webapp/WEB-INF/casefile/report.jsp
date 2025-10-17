<div class="modal-body">
		<div class="panel-body">			
			<div id="report_table" class="table-responsive">
			<center><h3>High Court of Judicature at Allahabad</h3></center>
<center><h4>Stamp Report</h4></center>	
                <table width="100%" id="data-table" class="table table-striped table-bordered">
                   <tbody>
                   		<!-- <th>MetaData Types</th>
                   		<th colspan="2">Details</th> -->
                   		
                         <tr class="odd gradeX">
                                <td style="width:25%; font-weight: bold;">Draft Number</td>
                                <td style="width:40%;" colspan="2">{{registerFile.rcd_draft_no}}</td>                                                                        
                         </tr>
                         <tr class="odd gradeX">
                                <td style="font-weight: bold;">Diary Number & Date</td> 
                                <td colspan="2">{{registerFile.rcd_diary_no}} & {{caseStage.rcs_cr_date | date:"dd-MM-yyyy"}}</td>                                                                       
                         </tr>
                   		<!-- <tr class="odd gradeX">
                                <td style="font-weight: bold;">Case Details</td> 
                                <td colspan="2">{{srd.registerCase.caseType.ct_label}}/{{srd.registerCase.rcd_case_no}}/{{srd.registerCase.rcd_case_year}}</td>                                                                       
                         </tr> -->
                   
                         <tr class="odd gradeX">
                                <td style="font-weight: bold;">Stamp (Rs.)</td>
                                <td colspan="2">{{courtFee}}</td>  
                         </tr>
                        <!--  <tr class="odd gradeX">
                                <td style="font-weight: bold;">Stamp Sufficient</td>
                                <td colspan="2">{{srd.srd_stamp_suff}}</td>  
                         </tr> -->
                         <tr class="odd gradeX">
                                <td style="font-weight: bold;">Papers Filed</td>
                                <td colspan="2">{{srd.srd_paper_filed}}</td>  
                         </tr>
                         <tr class="odd gradeX">
                                <td style="font-weight: bold;">Intime Upto</td>
                                <td colspan="2">{{srd.srd_intime | date:"dd/MM/yyyy"}}</td>  
                         </tr>
                          <tr class="odd gradeX">
                                <td style="font-weight: bold;">Intime Remark</td>
                                <td colspan="2">{{srd.srd_intime_remark}}</td>  
                         </tr>
                         <tr class="odd gradeX">
                                <td style="font-weight: bold;">Cognizable By</td>
                                <td colspan="2">{{srd.srd_cognizable}}</td>  
                         </tr>
                         <tr class="odd gradeX">
                                <td style="vertical-align: top;font-weight: bold;">Caveat Filed</td>
                                <td colspan="2">
                                	<table ng-if="caveat.cav_no">
                                		<tbody>
                                			<tr>
                                				 <td style="font-weight: bold;">No./Year: </td>
                               					 <td>{{caveat.cav_no}}/{{caveat.cav_year}}</td>
                                			</tr>
                                			<tr>
                                				 <td style="font-weight: bold;">Name: </td>
                               					 <td>{{caveat.cav_caveator_name}}</td>
                                			</tr>
                                			<!-- <tr>
                                				 <td>Email: </td>
                               					 <td>{{caveat.cav_email}}</td>
                                			</tr>
                                			<tr>
                                				 <td>Mob. No: </td>
                               					 <td>{{caveat.cav_mobile}}</td>
                                			</tr> -->
                                			<tr>
                                				 <td style="font-weight: bold;">District: </td>
                               					 <td >{{caveat.district.dt_name}}</td>
                                			</tr>
                                			<!-- <tr>
                                				 <td>Filed by: </td>
                               					 <td>{{caveat.userMaster.um_fullname}} ({{caveat.userMaster.username}})</td>
                                			</tr> -->
                                			
                                		</tbody>
                                	</table>
                                	<table ng-if="!caveat.cav_no">
                                		<tbody>
                                			<tr>
                                				 <td style="font-weight: bold;">No./Year: </td>
                               					 <td>{{srd.srd_cav_no}}/{{srd.srd_cav_year}}</td>
                                			</tr>
                                			<!-- <tr>
                                				 <td>Filed by: </td>
                               					 <td>{{caveat.userMaster.um_fullname}} ({{caveat.userMaster.username}})</td>
                                			</tr> -->
                                			
                                		</tbody>
                                	</table>
                                </td>  
                         </tr>
                         
                          <tr class="odd gradeX">
                                <td style="font-weight: bold;">District</td>
                                <td colspan="2">{{srd.registerCase.district.dt_name}}</td>  
                         </tr>
                         <tr class="odd gradeX">
                                <td style="font-weight: bold;">Cause of Action Arises At</td>
                                <td colspan="2" ng-if="srd.srd_bench_code==8">Allahabad</td>
                                <td colspan="2"  ng-if="srd.srd_bench_code==9">Lucknow</td>  
                         </tr>
                        
                      
                         
                         <tr class="odd gradeX">
                                <td style="font-weight: bold;">Category </td>
                                <td colspan="2">{{srd.srd_category}}</td>  
                         </tr>
                          <tr class="odd gradeX">
                                <td style="font-weight: bold;">Remarks, if any</td>
                                <td colspan="2" >{{srd.srd_remark}}</td>  
                         </tr>
                         <tr class="odd gradeX">
                                <td style="font-weight: bold;">Date</td>
                                <td colspan="2">{{srd.srd_cr_date | date:"dd-MM-yyyy"}}</td>  
                         </tr>
                         
                          <!--   <tr class="odd gradeX" ng-show ="showCheckList">
                         
                          <td colspan="3"></td>  
                                
                         </tr> -->
                         <tr class="odd gradeX" ng-show ="showCheckList">
                               
                                 <td colspan="3" style="font-weight: bold;">Defects</td>  
                         </tr>
                         <tr class="odd gradeX" ng-show ="showCheckList">
                               
                                 <td style="font-weight: bold;">Sr No</td>  
                                 <td style="font-weight: bold;" >Defect</td>  
                                 <td style="font-weight: bold;">Remarks</td>  
                         </tr>
                         <tr class="odd gradeX" ng-show ="showCheckList" ng-repeat ="data in checkListHistoryForStamp">
                               
                                 <td>{{$index+1}}</td>  
                                 <td >{{data.checklist.name}}</td>  
                                 <td >{{data.cm_remark}}</td>  
                         </tr>
                         
                         <!--  <tr class="odd gradeX" ng-show ="showCheckList">
                         
                          <td colspan="3"></td>  
                                
                         </tr> -->

           <!--           // {{srd.registerCase.caseStage.lk_longname}} PANKAJ-->
                        <!--  <tr class="odd gradeX" ng-show ="registerFile.rcd_efile_jurisdiction == 'N'">
                                <td style="vertical-align: top;font-weight: bold;">Status</td>
                                <td colspan="2">Case not related to Ecourt</td>  
                         </tr> -->
                         
                        <!--  <tr class="odd gradeX">
                                <td style="vertical-align: top;font-weight: bold;">Stamp Reporting By</td>
                                <td colspan="2">{{registerFile.stampSupervisor.um_fullname}} 
                                <br>{{srd.userMaster.um_fullname}} (R.O.)</td>  
                         </tr> -->
                    </tbody>
            	</table>
            	<span><h4>Case Detail :{{srd.registerCase.caseType.ct_label}} <span ng-show="srd.registerCase.rcd_case_no!=null"> /{{srd.registerCase.rcd_case_no}}/{{srd.registerCase.rcd_case_year}}</span></h4></span>
            	<span><h4>Party : {{registerFile.petitionerDetails.pt_name}} VS {{registerFile.respondentDetails.rt_name}} </h4></span>
            	
            	<span style ="float:right;"> <h5><u>Stamp Reporting By</u></h5> <h6>{{registerFile.stampSupervisor.um_fullname}} <br>{{srd.userMaster.um_fullname}}</h6></span>
            	
        	</div>
        	<button id="btnPrint" class="btn btn-success">Print</button>
        	<!-- <button  class="btn btn-success">Previous</button>
        	<butto class="btn btn-success">Next</button> -->
		</div>
</div>
