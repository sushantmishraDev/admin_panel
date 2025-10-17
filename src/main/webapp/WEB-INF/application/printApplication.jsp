<jsp:include page="../content/header2.jsp"></jsp:include>
<div id="content" class="content">
    <div class="container-fluid" ng-controller="ApplicationController">

        <div class="row">
            <!-- begin col-12 -->
            <!-- begin panel -->
            <div class="panel panel-inverse">
                <div class="panel-heading">
                    <div class="panel-heading-btn">
                        <a href="javascript:;" class="btn btn-xs btn-icon btn-circle btn-default" data-click="panel-expand"><i class="fa fa-expand"></i></a>
                    </div>
                    <h4 class="panel-title">View Application Details</h4>
                </div>
                <div class="panel-body">
                    <div class="table-responsive">
                        <table id="data-table" st-table="displayedCollection" st-safe-src="masterdata" class="table table-striped table-bordered nowrap table-hover" width="100%">
                            <thead>
                                <tr>
                                    <td ng-show="searchbyCC">
                                        <select class="form-control" id="hide" ng-model="search.other_hide" ng-change="hideOther()">
                                            <option value="">Select Case</option>
                                            <option value="hide">Search By Case Details</option>
                                        </select>
                                    </td>
                                    <td ng-show="caseHide">
                                        <input type="text" class="form-control" placeholder="Diary No" ng-model="search.diary_no">
                                    </td>
                                    <td ng-show="caseshow">
                                        <select class="form-control" id="ct_id" name="ct_id" ng-model="search.case_type_id" ng-options="caseType.ct_id as caseType.ct_name for caseType in caseTypeList | orderBy:'ct_name'">
                                            <option value="">Select Case Type</option>
                                        </select>
                                    </td>

                                    <td ng-show="caseshow">
                                        <input type="text" class="form-control" placeholder="Case No" ng-model="search.case_no">
                                    </td>
                                    <td ng-show="caseshow">
                                        <input type="text" class="form-control" placeholder="Case Year" ng-model="search.case_year">
                                    </td>                                
                                    <td>
                                        <button id="search" type="submit" class="btn btn-primary btn-sm" ng-click="searchApplications()">Search</button>
                                    </td>
                                </tr>

                            </thead>
                        </table>
                        <table id="data-table" class="table table-striped table-bordered" ng-init="getAppFilesForPrintCaseFiles()" >
                            <thead>
                                <tr>
                                    <th>Sr.<br>No</th>
                                    <th>Adv.Roll</th>
                                    <th>Draft No</th>
                                    <th>Diary No</th>
                                    <th>CaseType/No/Year</th>
                                    <th style="width: 20%">Application Type</th>
                                    <th>Apl. No</th>
                                    <th>Apl. Year</th>
                                    <th>Status</th>
                                    <th>Action</th>
                                </tr>
                            </thead>
                            <tbody>
                                <tr ng-repeat="row in applicationList" class="odd gradeX"  ng-show ="(applicationList[$index].caseStage.lk_id==1000042 || applicationList[$index].caseStage.lk_id==1000043 || applicationList[$index].caseStage.lk_id==1000049) ">
                                    <td>{{$index+1}}</td>
                                    <td>{{row.userMaster.username}}</td>
                                    <td>{{row.ap_draft_no}}</td>
                                    <td>{{row.ap_diary_no}}</td>
                                    <td>{{row.caseFileDetail.caseType.ct_label}}/{{row.caseFileDetail.fd_case_no}}/{{row.caseFileDetail.fd_case_year}}</td>
                                    <td>1.&nbsp{{row.applicationType.at_name}}
                                    	<br><span ng-repeat="subapp in row.subApplication">{{$index+2}}.&nbsp {{subapp.applicationType.at_name}}<br>
                                    </td>
                                    <td>{{row.ap_no}}<br><span ng-repeat="subapp in row.subApplication">{{subapp.sb_ap_no}}<br></td>
                                    <td>{{row.ap_year}}<br><span ng-repeat="subapp in row.subApplication">{{subapp.sb_ap_year}}<br></td>

                                             <td>{{row.caseStage.lk_longname}}</td>
                                             <td>
												<button type="button" class="btn btn-primary btn-sm"  ng-click="showDocument(row)">
													Print Application
												</button>
											</td>                                             
                                         </tr>                                        
                                         <tr ng-show="applicationList.length==0">
                                         <td colspan="12"><div class="alert alert-danger">No Records Found</div></td>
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
<script type="text/javascript" src="${pageContext.request.contextPath}/js/bootstrap/angular-datepicker.js"></script>
<script type="text/javascript" src="${pageContext.request.contextPath}/js/bootstrap/ui-bootstrap-tpls.0.11.2.js"></script>
<script type="text/javascript" src="${pageContext.request.contextPath}/js/scripts/controllers/ApplicationController.js"></script>

<script type="text/javascript" src="${pageContext.request.contextPath}/assets/js/apps.min.js"></script>
<script>
    $(document).ready(function() {
        App.init();

    });
</script>

</html>