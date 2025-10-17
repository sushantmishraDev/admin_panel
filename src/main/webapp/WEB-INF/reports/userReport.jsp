<jsp:include page="../content/header2.jsp"></jsp:include>  
<div id="content" class="content">
  <div class="container-fluid" ng-controller="ReportController" >
  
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
									 		ng-options="type.id as type.name for type in userReportTypes">
											<option value="">Select Types Count</option>
										</select>
										</td>
										<!-- <td>
										<select class="form-control" ng-model="search.stageId"
									 		ng-options="stage.lk_id as stage.lk_longname for stage in stages | filter : '!1000058' | filter : '!1000059'" ng-change="caseStageChange()">
											<option value="">Select Stage</option>
										</select>
										</td> -->
										
										
										<td >
										From Date
										  <input type="text" class="form-control" datepicker-popup="{{format}}" name="stageDate" ng-model="search.stageDate" required is-open="stageDate" ng-disabled="true" max-date="maxDate"  datepicker-options="dateOptions" date-disabled="disabled(date, mode)" ng-required="true" close-text="Close" show-button-bar="false" />
				            			  <span class="input-group-addon" ng-click="open($event,'stageDate')"><i class="glyphicon glyphicon-calendar"></i></span>
										</td>
										<td >
										    To Date
										  <input type="text" class="form-control" datepicker-popup="{{format1}}" name="stageDate1" ng-model="search.stageDate1" required is-open="stageDate1" ng-disabled="true" max-date="maxDate"  datepicker-options="dateOptions" date-disabled="disabled(date, mode)" ng-required="true" close-text="Close" show-button-bar="false" />
				            			  <span class="input-group-addon" ng-click="open1($event,'stageDate1')"><i class="glyphicon glyphicon-calendar"></i></span>
										</td>
										
										<td>
											<button id="search" type="submit" class="btn btn-primary btn-sm" ng-click="userReportCount()">Search</button>
											</td>
											
											
									</tr>
				 
								</thead>
							</table>
							<div id="report_table">
							<button id="btnPrint" class="btn btn-success" >Print</button>
                                <table id="data-table" class="table table-striped table-bordered" >
                                    <thead>
                                        <tr>
                                        	<th >Sr No</th>
                                        	<th>Username</th>
                                            <th>Name</th>
                                              <th ng-show="search.typeId==1 || search.typeId==2">Assigned</th>
                                            <th ng-show="search.typeId==2">Reporting Approved</th>
                                             <th ng-show="search.typeId==2">Defective</th>
                                               <th ng-show="search.typeId==3">Reporting Done By Staff</th>
                                              <th ng-show="search.typeId==3">Return To Council</th>
                                            
                                        </tr>
                                    </thead>
                                    <tbody>
                                        <tr ng-repeat="row in reportCount"  class="odd gradeX" >
                                             <td style="color: blue;">{{$index+1}}</td>
                                             <td style="color: blue;">{{row[0]}}</td>
                                             <td style="color: blue;">{{row[1]}}</td>
                                             <td style="color: blue;" ng-show="search.typeId==2">{{row[3]}}</td>
                                             <td style="color: blue;" >{{row[2]}}</td>
                                             <td style="color: blue;" ng-show="search.typeId==2">{{row[4]}}</td>
                                             
                                              <td style="color: blue;" ng-show="search.typeId==3">{{row[3]}}</td>
                                            
                                         </tr>
                                         <tr ng-hide ="reportCount==undefined">
                                         <td></td>
                                         <td></td>
                                         <td><b>Total</td>
                                         <td style="color: blue;" ng-show="search.typeId==2">{{total3}}</td>
                                             <td style="color: blue;" >{{total2}}</td>
                                             <td style="color: blue;" ng-show="search.typeId==2">{{total4}}</td>
                                             
                                              <td style="color: blue;" ng-show="search.typeId==3">{{total3}}</td>
                                         </tr>
                                         
                                    </tbody>
                                </table>
                                </div>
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
	src="${pageContext.request.contextPath}/js/scripts/controllers/ReportController.js?v=2"></script>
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