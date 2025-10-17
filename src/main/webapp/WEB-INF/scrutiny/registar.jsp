<jsp:include page="../content/header2.jsp"></jsp:include>
<%@ page import="com.dms.model.User"%>	

<% 
User user = null;
if(session.getAttribute("USER")!=null)
	 user = (User)session.getAttribute("USER");

String role=user.getUserroles().get(0).getLk().getLk_longname();

%>
	<div id="content" class="content">
			<div class="container-fluid" ng-controller="ScrutinyCtrl" >
			
			
			<div class="row">
			    <!-- begin col-12 -->
			    <div class="col-md-12">
			        <!-- begin panel -->
                    <div class="panel panel-inverse">
                        <div class="panel-heading">
                            <div class="panel-heading-btn">
                                <a href="javascript:;" class="btn btn-xs btn-icon btn-circle btn-default" data-click="panel-expand"><i class="fa fa-expand"></i></a>                                
                            </div>
                            <h4 class="panel-title">View Applications</h4>
                        </div>
                        <div class="panel-body">
                            <div class="table-responsive">
                                <table id="data-table" class="table table-striped table-bordered" ng-init="getApplicationList()">
                                    <thead>
                                        <tr>
                                        	<th>Sr.<br>No</th>
                                            <th>Diary No</th>
                                            <th>Case Details</th>
                                            <th>First Petitioner</th>
                                            <th>First Respondent</th>
                                            <th>Applicant Name</th>
                                            <th>Application Type</th>
                                             <th>App No/<br>Year</th>
                                            <th>Submit Timing</th>
                                            <th>Action</th>
                                                                                      
                                        </tr>
                                    </thead>
                                    <tbody>
                                        <tr  ng-repeat="row in RGapplicationList"  class="odd gradeX">
                                        		<td>{{$index+1}}</td>
                                             <td>{{row.ap_diary_no}}</td>
                                             <td>{{row.caseFileDetail.caseType.ct_label}}/{{row.caseFileDetail.fd_case_no}}/{{row.caseFileDetail.fd_case_year}}</td>
                                             <td style="width:10%">{{row.caseFileDetail.fd_first_petitioner}}</td>
                                             <td style="width:10%">{{row.caseFileDetail.fd_first_respondent}}</td>                                        
                                             <td>{{row.ap_applicant_name}}</td>
                                           
                                             <td>1.&nbsp {{row.applicationType.at_name}},
                                             	<span  ng-repeat="subapp in row.subApplication" ><br>{{$index+2}}.&nbsp {{subapp.applicationType.at_name}}</span>
                                             </td>
                                             <td > {{row.ap_no}}/{{row.ap_year}}
                                             	<span ng-repeat="subapp in row.subApplication" ><br>{{subapp.sb_ap_no}}/{{subapp.sb_ap_year}}</span>
                                             </td>
                                             <td>{{row.ap_cr_date | date:"dd/MM/yyyy HH:mm:ss"}}</td>
                                              <td>
                                              	<button  class="btn btn-success" ng-click="previewRegistarApplicationDetails(row.ap_id)">Preview</button>                               
                                             	<!-- <button class="btn btn-success" ng-click="registar_submit(row.ap_id)">Approve</button> -->
                                             	<button class="btn btn-success" data-toggle="modal" data-target="#preapprove" ng-click="viewApprove(row.ap_id)">ViewApprove</button>
                                             	
                                             	<button class="btn btn-danger" ng-click="registar_reject(row.ap_id)">Reject</button>
                                             	<!-- <button  ng-show="row[12]=='V'" ng-disabled="true" class="btn btn-primary" >Approved</button> -->
                                        	</td> 
                                        	
                                          </tr>
                                    </tbody>
                                </table>
                            </div>
                            
                             <!-- **********************  -->          
                              <div class="modal fade" id="preapprove" tabindex="-1" role="dialog" aria-labelledby="myModalLabel" aria-hidden="true">
						  		<div class="modal-dialog modal-lg" style="height:200px;">
							    	<div class="modal-content">
							      	<div class="modal-header">
							        	<button type="button" class="close" data-dismiss="modal" aria-label="Close"><span aria-hidden="true">&times;</span></button>
							        	<h4 class="modal-title" id="myModalLabel"><strong>Application Details </strong></h4>
							      	</div>	     
						  			<%@ include file="../scrutiny/preRegistrarApprove.jsp"%>
							    	</div>
						  		</div>
							</div>
							<!-- **********************  -->
                        </div>
                    </div>
                    <!-- end panel -->
                </div>
                <!-- end col-12 -->
            </div>
			
			</div>
	</div>
	
	</div>
	
	</body>
	<% //if(role.equals("Advocate") || role.equals("InPerson")){ %>
		<script type="text/javascript"
			src="${pageContext.request.contextPath}/js/scripts/controllers/ScrutinyController.js"></script>
	<script src="${pageContext.request.contextPath}/assets/js/apps.min.js"></script>
	<script>
		$(document).ready(function() {
			App.init();
			
		});
	</script>
</html>