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
                            <h4 class="panel-title">LoginCount Reports</h4>
                        </div>
                        <div class="panel-body">
                            <div class="table-responsive">
                            <table id="data-table" st-table="displayedCollection"
							st-safe-src="masterdata"
							class="table table-striped table-bordered nowrap table-hover" width="100%">
								<thead>
									<tr>
										
										
										<td>
										 Date
										  <input type="text" class="form-control" datepicker-popup="{{format}}" name="stageDate" ng-model="search.stageDate" required is-open="stageDate" ng-disabled="true" max-date="maxDate"  datepicker-options="dateOptions" date-disabled="disabled(date, mode)" ng-required="true" close-text="Close" show-button-bar="false" />
				            			  <span class="input-group-addon" ng-click="open($event,'stageDate')"><i class="glyphicon glyphicon-calendar"></i></span>
										</td>
										<!-- <td>
										    To Date
										  <input type="text" class="form-control" datepicker-popup="{{format1}}" name="stageDate1" ng-model="search.stageDate1" required is-open="stageDate1" ng-disabled="true" max-date="maxDate"  datepicker-options="dateOptions" date-disabled="disabled(date, mode)" ng-required="true" close-text="Close" show-button-bar="false" />
				            			  <span class="input-group-addon" ng-click="open1($event,'stageDate1')"><i class="glyphicon glyphicon-calendar"></i></span>
										</td> -->
										<td>
											<button id="search" type="submit" class="btn btn-primary btn-sm" ng-click="searchReportCountLogin()">Search</button>
											</td>
											
											
									</tr>
				 
								</thead>
							</table>
							
							<div id="report_table" class="table-responsive">
							<button id="btnPrint" class="btn btn-success">Print</button>
                                <table id="data-table" class="table table-striped table-bordered">
                                    <thead>
                                        <!-- <tr>
                                            <th>Sr No.</th>
                                           	<th >Count</th>
                                        	<th>Date</th>
                                        	<th>Ipaddress</th>
                                                                                   
                                        </tr> -->
                                        
                                        <tr>
                                        	<th>Sr.No.</th>
                                            <th>Login Log Id</th>
                                           	<th >Login Log User name</th>
                                        	<th>Login Log Date</th>
                                        	<th>Login Log Ipaddress</th>
                                                                                   
                                        </tr>
                                        
                                    </thead>
                                    <tbody>
                                        <tr ng-repeat="row in reportCount"  style="color: blue;" class="odd gradeX" >
                                        	 <td >{{$index+1}}</td>
                                        	
                                             <td style="color: red;">{{row[0]}}</td>
                                             <td style="color: blue;">{{row[1]}}</td>
                                             <td style="color: red;">{{row[2] | date:"dd/MM/yyyy HH:mm:ss.sss"}}</td>
                                              <td style="color: red;">{{row[3]}}</td>
                                          
                                         </tr>
                                         
                                    </tbody>
                                </table>
                                <div id="report_table" class="table-responsive">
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
	src="${pageContext.request.contextPath}/js/scripts/controllers/DatewiseReport.js"></script>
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