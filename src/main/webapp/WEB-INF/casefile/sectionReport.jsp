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
                            <h4 class="panel-title">Case No. Generation Report</h4>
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
										<td>
											<button id="search" type="submit" class="btn btn-primary btn-sm" ng-click="caseNoGeneratedReport()">Search</button>
											</td>
											
											
									</tr>
				 
								</thead>
							</table>
							
							<div id="report_table" class="table-responsive">
							<button id="btnPrint" class="btn btn-success">Print</button>
                                <table id="data-table" class="table table-striped table-bordered">
                                    <thead>
                                        <tr>
                                            <th>Sr No.</th>
                                        	<th>Diary No</th>
                                        	<th >Case Type</th>
                                        	<th>Case No</th>
                                            <th>Case year</th>
                                            <th>Petitioner</th>
                                            <th>Respondent</th>
                                            <th>Caveat</th>
                                            <th>Bench Type</th>
                                            <th>Category Code</th>
                                            <th>Reporting Date</th>
                                            <th>Councel</th>
                                            
                                        </tr>
                                    </thead>
                                    <tbody>
                                        <tr ng-repeat="row in caseReport | orderBy: 'rcd_diary_no'"  style="color: blue;" class="odd gradeX" >
                                        	 <td >{{$index+1}}</td>
                                        	 <td style="color: red;">{{row.rcd_diary_no}}</td>
                                             <td style="color: blue;">{{row.caseType.ct_label}}</td>
                                             <td style="color: blue;">{{row.rcd_case_no}}</td>
                                             <td style="color: blue;">{{row.rcd_case_year}}</td>
                                             <td style="color: blue;">{{row.petitionerDetails.pt_name}}</td>
                                             <td style="color: blue;">{{row.respondentDetails.rt_name}}</td>
                                             <td style="color: blue;">{{row.stampReporterData.srd_cav_no}}</td>
                                             <td style="color: blue;">{{row.stampReporterData.srd_cognizable}}</td>
                                             <td style="color: blue;">{{row.stampReporterData.srd_category}}</td>
                                             <td style="color: blue;">{{row.stampReporterData.srd_cr_date | date:"dd/MM/yyyy HH:mm:ss"}}</td>
                                             <td style="color: blue;"> {{row.userMaster.um_fullname}} ({{row.userMaster.username}})</td>
                                            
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
	src="${pageContext.request.contextPath}/js/scripts/controllers/DatewiseReport.js?v=1"></script>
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