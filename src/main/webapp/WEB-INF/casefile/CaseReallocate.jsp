<jsp:include page="../content/header2.jsp"></jsp:include>  
<div id="content" class="content">
  <div class="container-fluid" ng-controller="CaseReallocateController" >
  
			<div class="row">
			    <!-- begin col-12 -->
			        <!-- begin panel -->
                    <div class="panel panel-inverse">
                        <div class="panel-heading">
                            <div class="panel-heading-btn">
                                <a href="javascript:;" class="btn btn-xs btn-icon btn-circle btn-default" data-click="panel-expand"><i class="fa fa-expand"></i></a>                                
                            </div>
                            <h4 class="panel-title">View Reports</h4>
                        </div>
                        <div class="panel-body">
                            <div class="table-responsive">
                            <table id="data-table" st-table="displayedCollection"
							st-safe-src="masterdata"
							class="table table-striped table-bordered nowrap table-hover" width="100%">
								<thead>
									<tr>
										<td>
											<select class="form-control" ng-model="search.typeId"
									 		ng-options="type.id as type.name for type in reportTypes">
											<option value="">Select Types</option>
										</select>
										</td>
										<td ng-show="search.typeId==1" >
										<select class="form-control" ng-model="search.stageId" 
									 		ng-options="user.um_id as user.um_fullname for user in supervisor" ng-change="caseStageChange()">
											<option value="">Select Supervisor</option>
										</select>
										</td>
										
										<td ng-show="search.typeId==2">
										<select class="form-control" ng-model="search.stageId" 
									 		ng-options="user.um_id as user.um_fullname for user in reporter" ng-change="caseStageChange()">
											<option value="">Select Stamp Reporter</option>
										</select>
										</td>
										
										<td ng-show ="search.typeId==3">
											<input type="text" class="form-control" placeholder="Diary No" ng-model="search.diary_no">
										</td>
										
										
										<!-- <td>
										From Date
										  <input type="text" class="form-control" datepicker-popup="{{format}}" name="stageDate" ng-model="search.stageDate" required is-open="stageDate" ng-disabled="true" max-date="maxDate"  datepicker-options="dateOptions" date-disabled="disabled(date, mode)" ng-required="true" close-text="Close" show-button-bar="false" />
				            			  <span class="input-group-addon" ng-click="open($event,'stageDate')"><i class="glyphicon glyphicon-calendar"></i></span>
										</td>
										<td>
										    To Date
										  <input type="text" class="form-control" datepicker-popup="{{format1}}" name="stageDate1" ng-model="search.stageDate1" required is-open="stageDate1" ng-disabled="true" max-date="maxDate"  datepicker-options="dateOptions" date-disabled="disabled(date, mode)" ng-required="true" close-text="Close" show-button-bar="false" />
				            			  <span class="input-group-addon" ng-click="open1($event,'stageDate1')"><i class="glyphicon glyphicon-calendar"></i></span>
										</td> -->
										<td>
											<button id="search" type="submit" class="btn btn-primary btn-sm" ng-click="searchReportCount()">Search</button>
											</td>
											
											
									</tr>
				 
								</thead>
							</table>
                                <table id="data-table" class="table table-striped table-bordered">
                                    <thead>
                                        <tr>
                                        	<th style="color: blue;">Diary No</th>
                                        	<th ng-show="search.typeId==1 || search.typeId==2">Assign To</th>  
                                        	<th ng-show="search.typeId==3">Assign To Supervisor</th>  
                                        	<th ng-show="search.typeId==3">Assign To Reporter</th> 
                                        	<th >Reallocation Remark</th> 
                                        	<th>Action</th>                                        
                                            
                                        </tr>
                                    </thead>
                                    <tbody>
                                        <tr ng-repeat="row in reportCount" style="color: blue;" class="odd gradeX" >
                                        	 <td>{{row.rcd_diary_no}}</td>
                                             <td  ng-show="search.typeId==1 || search.typeId==2">
                                             <select class="form-control" ng-model="row.rcd_assign_to" ng-show="search.typeId==1"
									 		ng-options="user.um_id as user.um_fullname for user in supervisor" ng-change="caseStageChange()">
											<option value="">Select Supervisor</option>
										</select>
										<select class="form-control" ng-model="row.rcd_assign_to" ng-show="search.typeId==2"
									 		ng-options="user.um_id as user.um_fullname for user in reporter" ng-change="caseStageChange()">
											<option value="">Select Stamp Reporter</option>
										</select>
										</td>
										<td  ng-show="search.typeId==3">
										 <select class="form-control" ng-model="row.rcd_supervisor_stamp" ng-show="search.typeId==3"
									 		ng-options="user.um_id as user.um_fullname for user in supervisor" ng-change="caseStageChange()">
											<option value="">Select Supervisor</option>
										</select>
										</td>
										<td ng-show="search.typeId==3">
										<select class="form-control" ng-model="row.rcd_assign_to" ng-show="search.typeId==3"
									 		ng-options="user.um_id as user.um_fullname for user in reporter" ng-change="caseStageChange()">
											<option value="">Select Stamp Reporter</option>
										</select>
										</td>
										
										<td >
											<input type="text" class="form-control" placeholder="Remark" ng-model="row.rcd_remark">
										</td>
										
                                             <td><button id="search" type="submit" class="btn btn-primary btn-sm" ng-click="assignTo(row)">Assign</button></td>                                          
                                            
                                         </tr>
                                         
                                    </tbody>
                                </table>
                            </div>
                        </div>
                    </div>
                    
                    <!-- end panel -->
            
                <!-- end col-12 -->
            </div>
           </div>
           </div>
           
        </div>
            <!-- end row -->
    	</body>
   

	
	
	<!-- ================== END PAGE LEVEL JS ================== -->
<script type="text/javascript" src="${pageContext.request.contextPath}/js/angularJs/ng-file-upload.js"></script>
<script type="text/javascript" src="${pageContext.request.contextPath}/js/angularJs/ngMask.js"></script>
<script type="text/javascript"
	src="${pageContext.request.contextPath}/js/bootstrap/angular-datepicker.js"></script>
<script type="text/javascript"
	src="${pageContext.request.contextPath}/js/scripts/controllers/CaseRellocateController.js"></script>
	<script type="text/javascript"
	src="${pageContext.request.contextPath}/js/bootstrap/ui-bootstrap-tpls.0.11.2.js"></script>
	
	<script type="text/javascript"
	 src="${pageContext.request.contextPath}/assets/js/apps.min.js"></script>
	<script>
		$(document).ready(function() {
			App.init();
			
		});
	</script>



</html>