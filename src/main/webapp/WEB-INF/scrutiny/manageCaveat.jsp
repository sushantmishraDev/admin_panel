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
                            <h4 class="panel-title">Caveats List</h4>
                        </div>
                        <div class="panel-body">
                            <div class="table-responsive">
                                <table id="data-table" class="table table-striped table-bordered" ng-init="getCaveatList()">
                                    <thead>
                                        <tr>
                                        	<th>Sr.<br>No</th>
                                        	<th>Draft No</th>
                                            <th>Diary No</th>
                                             <th>Case Type</th> 
                                            <th>First Petitioner</th>
                                            <th>First Respondent</th>
                                            <th>Submit Timing</th>                                           
                                            <th>Action</th>                                            
                                        </tr>
                                    </thead>
                                    <tbody>
                                        <tr  ng-repeat="row in CaveatListReportingDone"  class="odd gradeX">
                                        	<td>{{$index+1}}</td>
                                            <td>{{row[0]}}</td>
                                             <td>{{row[1]}}</td>
                                             <td>{{row[4]}}</td>
                                             <td>{{row[2]}}</td>
                                             <td>{{row[3]}}</td>                                          
                                             <td>{{row[8] | date:"dd/MM/yyyy HH:mm:ss"}}</td>
                                            <td>                               
                                             	<!-- <button class="btn btn-success" ng-click="previewCaveatDetails(row[6])">Add Caveat No</button> -->
                                             	<button type="button" class="btn btn-success" data-toggle="modal"data-target="#addCaveatNo" ng-click="getCaveatDetails(row)"  >
													Add CaveatNo.
												</button>
                                        	</td>
                                          </tr>
                                    </tbody>
                                </table>
                            </div>
                            <div class="modal fade" id="addCaveatNo" tabindex="-1" role="dialog" aria-labelledby="myModalLabel" aria-hidden="true">
						  		<div class="modal-dialog modal-lg">
							    	<div class="modal-content">
							      	<div class="modal-header">
							        	<button type="button" class="close" data-dismiss="modal" aria-label="Close"><span aria-hidden="true">&times;</span></button>
							        	<h4 class="modal-title" id="myModalLabel"><strong>Add Caveat No. and Year</strong></h4>
							      	</div>	     
						  			<%@ include file="../caveat/addCaveatNo.jsp"%>
							    	</div>
						  		</div>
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