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
                            <h4 class="panel-title">View Cases</h4>
                        </div>
                        <div class="panel-body">
                            <div class="table-responsive">
                                <table id="data-table" class="table table-striped table-bordered" ng-init="getSupervisorCaseList()" >
                                    <thead>
                                        <tr>
                                        	<th>Sr.<br>No</th>
 	                                        <th>Draft No</th>
                                            <th>Diary No</th>
                                            <th>Case Type</th>
                                            <th>First Petitioner</th>
                                            <th>First Respondent</th>
                                            <th>Submit Timing</th>
                                            <th>Assign To</th>
                                            <th>Action</th>
                                            
                                        </tr>
                                    </thead>
                                    <tbody>
                                        <tr  ng-repeat="row in newDraftList" class="odd gradeX">
                                        	<td>{{$index+1}}</td>
                                        	 <td>{{row[0]}}</td>
                                             <td>{{row[1]}}<br/><p style="color :Green">{{row[8]}}</p> <br><p style="color :Red">{{row[7]}}</p></td>
                                             <td>{{row[4]}}</td>
                                             <td>{{row[2]}}</td>
                                             <td>{{row[3]}}</td>                                          
                                             <td>{{row[5] | date:"dd/MM/yyyy HH:mm:ss"}}</td>
                                             <td>
                                             <select class="form-control" ng-show ="$index==0" ng-model="reportingUser" ng-options="user.um_id as user.um_fullname for user in userList | orderBy:'um_fullname'">
                                                        <option value="">Select User</option>
                                                    </select></td>
                                             <td><button class="btn btn-success" ng-show ="$index==0" ng-click="assign_file(row[6],reportingUser)">Assign</button></td>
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
			src="${pageContext.request.contextPath}/js/scripts/controllers/ScrutinyController.js"></script>
	<script src="${pageContext.request.contextPath}/assets/js/apps.min.js"></script>
	<script>
		$(document).ready(function() {
			App.init();
			
		});
	</script>
</html>