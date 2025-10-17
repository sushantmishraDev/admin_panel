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
											<input type="text" class="form-control" placeholder="Diary No" ng-model="search.diary_no">
										</td>
										<td>
											<button id="search" type="submit" class="btn btn-primary btn-sm" ng-click="searchApp()">Search</button>
											</td>
											
											
									</tr>
				 
								</thead>
							</table>
                                <table id="data-table" class="table table-striped table-bordered">
                                    <thead>
                                        <tr>
                                        	<th style="color: blue;">Diary No</th> 
                                        	<th >Reallocation Remark</th> 
                                        	<th>Action</th>                                        
                                            
                                        </tr>
                                    </thead>
                                    <tbody ng-show="appData">
                                        <tr style="color: blue;" class="odd gradeX" >
                                        	 <td>{{appData.ap_diary_no}}</td>
                                             
										
										
										
										<td >
											<input type="text" class="form-control" placeholder="Remark" ng-model="appData.ap_remark">
										</td>
										
                                             <td><button id="search" type="submit" class="btn btn-primary btn-sm" ng-click="assignAppTo(appData)">Assign</button></td>                                          
                                            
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