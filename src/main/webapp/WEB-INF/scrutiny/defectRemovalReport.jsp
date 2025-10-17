<%@ page import="com.dms.model.User"%>
<div class="modal-body">
<%User user = (User)session.getAttribute("USER"); %>
		<div class="panel-body">
			<div id="report_table" class="table-responsive">
			
                <table width="100%" id="data-table" class="table table-striped table-bordered" style="font-size: 90%">
                   <tbody>
                   		<th>MetaData Types</th>
                   		<th>Details</th>
                         <tr class="odd gradeX">
                                <td style="width:25%; font-weight: bold;">Draft Number</td>
                                <td style="width:40%;">{{registerCase.rcd_draft_no}}</td>                                                                        
                         </tr>
                         <tr class="odd gradeX">
                                <td style="font-weight: bold;">Diary Number</td> 
                                <td>{{registerCase.rcd_diary_no}}</td>                                                                       
                         </tr>
                   		<tr class="odd gradeX">
                                <td style="font-weight: bold;">Case Type/No./Year</td> 
                                <td>{{registerCase.caseType.ct_label}}/{{registerCase.rcd_case_no}}/{{registerCase.rcd_case_year}}</td>                                                                       
                         </tr>
                   
                         <tr class="odd gradeX">
                                <td style="font-weight: bold;">Stamp (Rs.)</td>
                                <td>{{courtFeetotal}}</td>  
                         </tr>
                         <tr class="odd gradeX">
                                <td style="font-weight: bold;">Stamp Sufficient</td>
                                <td>{{registerFile.srd_stamp_suff}}</td>  
                         </tr>
                         <tr class="odd gradeX">
                                <td style="font-weight: bold;">Papers Filed</td>
                                <td>{{registerFile.srd_paper_filed}}</td>  
                         </tr>
                         <tr class="odd gradeX">
                                <td style="font-weight: bold;">Intime Upto</td>
                                <td>{{registerFile.srd_intime | date:"dd/MM/yyyy"}}</td>  
                         </tr>
                          <tr class="odd gradeX">
                                <td style="font-weight: bold;">Intime Remark</td>
                                <td>{{registerFile.srd_intime_remark}}</td>  
                         </tr>
                         <tr class="odd gradeX">
                                <td style="font-weight: bold;">Cognizable By</td>
                                <td>{{registerFile.srd_cognizable}}</td>  
                         </tr>
                         <tr class="odd gradeX">
                                <td style="vertical-align: top;font-weight: bold;">Caveat Filed</td>
                                <td>
                                	<table ng-if="registerFile.srd_cav_no">
                                		<tbody>
                                			<tr>
                                				 <td style="font-weight: bold;">Number: </td>
                               					 <td>{{registerFile.srd_cav_no}}/{{registerFile.srd_cav_year}}</td>
                                			</tr>
                                			<tr>
                                				 <td style="font-weight: bold;">Caveator Name:&nbsp&nbsp </td>
                                				 
                               					 <td>
                               						 <span ng-if="caveatData==null" style="color: red">not found</span>
                               					 	{{caveatData.cav_caveator_name}}
                               					 </td>
                               					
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
                               					 <td>
                               					 	<span ng-if="caveatData==null" style="color: red">not found</span>
                               					 	{{caveatData.district.dt_name}}
                               					 </td>
                               					 
                                			</tr>
                                			<!-- <tr>
                                				 <td>Filed by: </td>
                               					 <td>{{caveat.userMaster.um_fullname}} ({{caveat.userMaster.username}})</td>
                                			</tr> -->
                                			
                                		</tbody>
                                	</table>
                                	<table ng-if="!registerFile.srd_cav_no">
                                		<tbody>
                                			<tr>
                                				 
                               					 <td>No Caveat</td>
                                			</tr>
                                			
                                			
                                		</tbody>
                                	</table>
                                </td>  
                         </tr>
                         <tr class="odd gradeX">
                                <td style="font-weight: bold;">Cause of Action Arises At</td>
                                <td ng-if="registerFile.srd_bench_code==8">Allahabad</td>
                                <td ng-if="registerFile.srd_bench_code==9">Lucknow</td>  
                         </tr>
                         <tr class="odd gradeX">
                                <td style="font-weight: bold;">Remarks, if any</td>
                                <td>{{registerFile.srd_remark}}</td>  
                         </tr>
                         <tr class="odd gradeX">
                                <td style="font-weight: bold;">Category </td>
                                <td>{{registerFile.srd_category}}</td>  
                         </tr>
                         <tr class="odd gradeX">
                                <td style="font-weight: bold;">Date</td>
                                <td>{{registerFile.srd_cr_date | date:"dd/MM/yyyy"}}</td>  
                         </tr>
                         <tr class="odd gradeX">
                                <td style="vertical-align: top;font-weight: bold;">Stamp Reporting By</td>
                                <td>{{registerFile.registerCase.stampSupervisor.um_fullname}} <br><%= user.getUm_fullname() %> (R.O.)</td>  
                         </tr>
                    </tbody>
            	</table>
            	
        	</div>
        	<!-- <button id="btnPrint" class="btn btn-success">Print</button> -->
        	<input type="submit" value="Submit" id="Submit" ng-click="submit_defectRemovalfile(checkList,stampReporterData.srd_intime,stampReporterData.srd_bench_code,stampReporterData.srd_cognizable,stampReporterData.srd_application)" ng-disabled="buttonDisabled" data-loading-text="Loading..." class="btn btn-success" data-toggle="modal" />
		</div>
</div>
