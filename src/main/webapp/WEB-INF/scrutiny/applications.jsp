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
                       <!--  <div class="row"> -->
                     
		
                        <div class="panel-body">
                        
                         <div class="row">
                       <div class="col-md-3">
                        <select class="form-control" ng-model="modeCase">
                        <option value=null>Select Case Mode</option>
                         <option value=0>EFilied</option>
                          <option value=90009>Physical</option>
                    </select>
                    </div>
                    
                     <div class="col-md-3">
                        <select class="form-control" ng-model="typeApp">
                        <option value=null>Select Application Type</option>
                        <!--  <option value=app>APPLICATION</option>
                         <option value=VAKALATNAMA>VAKALATNAMA</option>
                          <option value=AFFIDAVIT>AFFIDAVIT</option> -->
                          <option value="CORRECTION APPLICATION">CORRECTION APPLICATION</option>
                    </select>
                    </div>
                    
                     <div class="col-md-3">
                        <select class="form-control" ng-model="appYear">
                        <option value=null>Select Year</option>
                          <option value=2023>2023</option>
                    </select>
                    </div> <span style="color:red">Please select current year for new filing</span>
                    </div>
                            <div class="table-responsive">
                            
                            
                                <table id="data-table" class="table table-striped table-bordered" ng-init="getApplicationList()">
                                    <thead>
                                        <tr>
                                        	<th>Sr.<br>No</th>
                                        	<!-- <th>Draft No</th> -->
                                            <th>Diary No</th>
                                            <th>Case Type</th>
                                            <!-- <th>Case No</th>
                                            <th>Case Year</th> -->
                                             <th>Party Name</th>
                                            <th>Applicant Name/Application Type</th>
                                            <th>Submit Timing</th>
                                            <th>Action</th> 
                                           <!--  <th>Move To BS</th>    -->                                        
                                        </tr>
                                    </thead>
                                    <tbody>
                                        <tr  ng-repeat="row in draftList  | filter: filterList | filter:filterList1 | filter:filterList2"  class="odd gradeX">
                                        	<td style="width:10px;">{{$index+1}}</td>
                                             <!-- <td>{{row[0]}}</td> -->
                                             <td>{{row[0].ap_diary_no}}</td>
                                             <td>{{row[0].caseFileDetail.caseType.ct_label}} / {{row[0].caseFileDetail.fd_case_no}} / {{row[0].caseFileDetail.fd_case_year}}</td>
                                            <!--  <td>{{row[3]}}</td>  
                                             <td>{{row[4]}}</td> -->                                        
                                             <td style="width:10px;">{{row[0].caseFileDetail.fd_first_petitioner}} <br>v/s<br>{{row[0].caseFileDetail.fd_first_respondent}}</td>
                                             <td>{{row[0].ap_applicant_name}} / <br>{{row[0].applicationType.at_name}}</td>
                                             <td>{{row[1] | date:"dd/MM/yyyy HH:mm:ss"}}</td>
                                              <td ng-show=" appYear==2023">                               
                                             	<button class="btn btn-success" ng-show ="$index<3 || row[0].ap_remark != null" ng-click="previewApplicationDetails(row[0].ap_id)">Preview</button>
                                        	</td>
                                        	
                                        	<td ng-show=" appYear!=2023">                               
                                             	<button class="btn btn-success"  ng-click="previewApplicationDetails(row[0].ap_id)">Preview</button>
                                        	</td>
                                        	<!-- <td>                               
                                             <button class="btn btn-primary" ng-click="assignToBs(row[8])">AssignToBs</button>
                                        	</td> -->
                                        	
                                          </tr>
                                    </tbody>
                                </table>
                            </div>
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
			src="${pageContext.request.contextPath}/js/scripts/controllers/ScrutinyController.js?v=4"></script>
	<script src="${pageContext.request.contextPath}/assets/js/apps.min.js"></script>
	
	
	<script>
		$(document).ready(function() {
			App.init();
			
		});
	</script>
</html>