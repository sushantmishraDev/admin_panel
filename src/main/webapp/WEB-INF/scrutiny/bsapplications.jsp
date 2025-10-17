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
                                <table id="data-table" class="table table-striped table-bordered" ng-init="getBsApplicationList()">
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
                                        <tr  ng-repeat="row in appList"  class="odd gradeX">
                                        	<td style="width:10px;">{{$index+1}}</td>
                                             <!-- <td>{{row[0]}}</td> -->
                                             <td>{{row[1]}}</td>
                                             <td>{{row[2]}} / {{row[3]}} / {{row[4]}}</td>
                                            <!--  <td>{{row[3]}}</td>  
                                             <td>{{row[4]}}</td> -->                                        
                                             <td style="width:10px;">{{row[5]}} <br>v/s<br>{{row[6]}}</td>
                                             <td>{{row[7]}} / <br>{{row[8]}}</td>
                                             <td>{{row[9] | date:"dd/MM/yyyy HH:mm:ss"}}</td>
                                              <td>                               
												 <% if(user.getUm_id()==9)
												{ %>
												<button  class="btn btn-success" ng-click="ReStempCaseView(row[7])">Preview</button>
												<% }
												else{ %>
												<button  class="btn btn-success" ng-click="previewBsApplicationDetails(row[10])">Preview</button>
												<%} %>
                                        	</td>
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