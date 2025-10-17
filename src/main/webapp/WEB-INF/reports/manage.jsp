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
									 		ng-options="type.id as type.name for type in reportTypes">
											<option value="">Select Types Count</option>
										</select>
										</td>
										<!-- <td>
										<select class="form-control" ng-model="search.stageId"
									 		ng-options="stage.lk_id as stage.lk_longname for stage in stages | filter : '!1000058' | filter : '!1000059'" ng-change="caseStageChange()">
											<option value="">Select Stage</option>
										</select>
										</td> -->
										
										
										<td ng-hide ="search.typeId==4">
										From Date
										  <input type="text" class="form-control" datepicker-popup="{{format}}" name="stageDate" ng-model="search.stageDate" required is-open="stageDate" ng-disabled="true" max-date="maxDate"  datepicker-options="dateOptions" date-disabled="disabled(date, mode)" ng-required="true" close-text="Close" show-button-bar="false" />
				            			  <span class="input-group-addon" ng-click="open($event,'stageDate')"><i class="glyphicon glyphicon-calendar"></i></span>
										</td>
										<td ng-hide ="search.typeId==4">
										    To Date
										  <input type="text" class="form-control" datepicker-popup="{{format1}}" name="stageDate1" ng-model="search.stageDate1" required is-open="stageDate1" ng-disabled="true" max-date="maxDate"  datepicker-options="dateOptions" date-disabled="disabled(date, mode)" ng-required="true" close-text="Close" show-button-bar="false" />
				            			  <span class="input-group-addon" ng-click="open1($event,'stageDate1')"><i class="glyphicon glyphicon-calendar"></i></span>
										</td>
										
										<td ng-show ="search.typeId==4">
										Month
										  <select class="form-control" ng-model="search.month"
									 		ng-options="month.Value as month.Text for month in monthList">
											<option value="">Select Month</option>
										</select>
										</td>
										<td ng-show ="search.typeId==4">
										    Year
										 <select class="form-control" ng-model="search.year"
									 		ng-options="year.value as year.label for year in years | orderBy :'year.value'">
											<option value="">Select Month</option>
										</select>
										 </td>
										<td>
											<button id="search" type="submit" class="btn btn-primary btn-sm" ng-click="searchReportCount()">Search</button>
											</td>
											
											
									</tr>
				 
								</thead>
								
							</table>
							<div id="report_table">
							<button id="btnPrint" class="btn btn-success" ng-show="search.typeId==1">Print</button>
                                <table id="data-table" class="table table-striped table-bordered"  ng-show="search.typeId==1">
                                    <thead>
                                        <tr>
                                        	<th>Date</th>
                                        	<th >Diary Generated</th>
                                        	<th>Assign For Reporting</th>
                                            <th>Defected</th>
                                            <th>Return To Council</th>
                                            <th>Under Reporting</th>                                            
                                            <th>Reporting Done</th>
                                            <th>Case No Generated</th>
                                            <th>Move To DMS</th>
                                            
                                        </tr>
                                    </thead>
                                    <tbody>
                                        <tr ng-repeat="row in reportCount"  class="odd gradeX" >
                                        	 <td style="color: red;">{{row[0] | date:"dd-MM-yyyy"}}</td>
                                             <td style="color: blue;">{{row[1]}}</td>
                                             <td style="color: blue;">{{row[2]}}</td>
                                             <td style="color: blue;">{{row[5]}}</td>
                                             <td style="color: blue;">{{row[6]}}</td>
                                             <td style="color: blue;">{{row[3]}}</td>
                                             <td style="color: blue;">{{row[4]}}</td>
                                             <td style="color: blue;">{{row[7]}}</td>
                                             <td style="color: blue;">{{row[8]}}</td>
                                              <td  ng-show ="search.typeId==4" style="color: blue;">{{row[9]}}</td>
                                            
                                         </tr>
                                         
                                    </tbody>
                                </table>
                                 </div>
                                 
                                 <div id="report_table">
                                <table id="data-table" class="table table-striped table-bordered"  ng-show="search.typeId==6">
                                    <thead>
                                        <tr>
                                        	<th>Date</th>
                                        	<th >Diary Generated</th>
                                        	<th>Assign For Reporting</th>
                                            <th>Under Reporting</th>                                             
                                            <th>Defected</th>                                           
                                            <th>Reporting Done</th>
                                            <th>Case No Generated</th>
                                            
                                        </tr>
                                    </thead>
                                    <tbody>
                                        <tr ng-repeat="row in reportCount"  class="odd gradeX" >
                                        	 <td style="color: red;">{{row[0] | date:"dd-MM-yyyy"}}</td>
                                             <td style="color: blue;">{{row[1]}}</td>
                                             <td style="color: blue;">{{row[2]}}</td>
                                             <td style="color: blue;">{{row[3]}}</td>
                                             <td style="color: blue;">{{row[4]}}</td>
                                             <td style="color: blue;">{{row[5]}}</td>
                                             <td style="color: blue;">{{row[6]}}</td>
                                            
                                         </tr>
                                         
                                    </tbody>
                                </table>
                                 </div>
                                 
                                  <table id="data-table" class="table table-striped table-bordered" ng-show ="search.typeId==4">
                                    <thead>
                                        <tr>
                                        	<th>Month</th>
                                        	<th >Year</th>
                                        	<th >Diary Generated</th>
                                        	<th>Move For Reporting</th>
                                            <th>Defected</th>
                                            <th>Return To Council</th>
                                            <th>Under Reporting</th>                                            
                                            <th>Reporting Done</th>
                                            <th>Case No Generated</th>
                                            <th>Move To DMS</th>
                                            
                                        </tr>
                                    </thead>
                                    <tbody>
                                        <tr ng-repeat="row in reportCount"  class="odd gradeX" >
                                        	 <td style="color: red;">{{row[0] | date:"dd-MM-yyyy"}}</td>
                                             <td style="color: blue;">{{row[1]}}</td>
                                             <td style="color: blue;">{{row[2]}}</td>
                                             <td style="color: blue;">{{row[5]}}</td>
                                             <td style="color: blue;">{{row[6]}}</td>
                                             <td style="color: blue;">{{row[3]}}</td>
                                             <td style="color: blue;">{{row[4]}}</td>
                                             <td style="color: blue;">{{row[7]}}</td>
                                             <td style="color: blue;">{{row[8]}}</td>
                                              <td   style="color: blue;">{{row[9]}}</td>
                                            
                                         </tr>
                                         
                                    </tbody>
                                </table>
                                 
                                <table id="data-table" class="table table-striped table-bordered" ng-show ="search.typeId==5">
                                    <thead>
                                        <tr>
                                        	<th >Case Diary Generated Count</th>
                                        	<th >Case Reporting Done Count</th>
                                        	<th >Case No Generated Count</th>
                                        	<th>Application Diary Generated Count</th>
                                            <th>Caveat Generated Count</th>
                                            <th>Councel Registration Count</th>
                                            <th>In-Person Registration Count</th>    
                                            
                                        </tr>
                                    </thead>
                                    <tbody>
                                        <tr ng-repeat="row in reportCount"  class="odd gradeX" >
                                             <td style="color: blue;">{{row[0]}}</td>
                                              <td style="color: blue;">{{row[5]}}</td>
                                               <td style="color: blue;">{{row[6]}}</td>
                                             <td style="color: blue;">{{row[1]}}</td>
                                             <td style="color: blue;">{{row[2]}}</td>
                                             <td style="color: blue;">{{row[3]}}</td>
                                             <td style="color: blue;">{{row[4]}}</td>
                                            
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
	src="${pageContext.request.contextPath}/js/scripts/controllers/ReportController.js?v=3"></script>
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