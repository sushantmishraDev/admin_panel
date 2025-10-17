<jsp:include page="../content/header2.jsp"></jsp:include>
 <style> 
      blink {
      color: #1c87c9;
      font-size: 20px;
      font-weight: bold;
      font-family: sans-serif;
      }
    </style>
<div id="content" class="content" ng-controller="scrutinyViewController" style="height: 950px;">
    <div class="row" style="height: 950px;">
        <div class="col-md-4">
         <blink ng-show="allowEfiling.ae_ex_affidavit_status=='Y'">Affidavit Exempted</blink>
            <div class="panel-group" id="accordion">

                <div class="panel panel-inverse overflow-hidden">
                    <div class="panel-heading">
                        <h3 class="panel-title">
                           <!--  <a class="accordion-toggle accordion-toggle-styled collapsed" data-toggle="collapse" data-parent="#accordion" href="#collapseThree"> -->
                               <a class="accordion-toggle accordion-toggle-styled collapsed" data-toggle="collapse" data-parent="#accordion">
									    <i class="fa fa-plus-circle pull-right"></i> 
										Case Details
									</a>
                        </h3>
                    </div>
                    <div id="collapseThree" class="panel-collapse collapse in">
                        <div class="panel-body">
                            <div class="table-responsive">
                                <table id="data-table" class="table table-striped table-bordered">
                                    <!--  <table id="data-table" class="table table-striped table-bordered"> -->
                                    <thead>
                                        <tr>
                                            <th>Draft No</th>
                                            <th>Diary No</th>
                                            <th>Case Type</th>
                                        </tr>
                                    </thead>
                                    <tbody>
                                        <tr class="odd gradeX">
                                            <td>{{registerCase.rcd_draft_no}}</td>
                                            <td>{{registerCase.rcd_diary_no}}</td>
                                            <td>{{registerCase.caseType.ct_name}}</td>
                                        </tr>
                                    </tbody>
                                </table>
                            </div>
                        </div>
                    </div>
                </div>

                <div class="panel panel-inverse overflow-hidden">
                    <div class="panel-heading">
                        <h3 class="panel-title">
                            <a class="accordion-toggle accordion-toggle-styled" data-toggle="collapse" data-parent="#accordion">
                           <!--   <a class="accordion-toggle accordion-toggle-styled" data-toggle="collapse" data-parent="#accordion" href="#collapseOne"> -->
									    <i class="fa fa-plus-circle pull-right"></i> 
										Petitioner Details
									</a>
                        </h3>
                    </div>

                    <div id="collapseOne" class="panel-collapse collapse in">
                        <div class="panel-body">
                            <div class="table-responsive">
                                <table id="data-table" class="table table-striped table-bordered" st-table="petitionerDataList">
                                    <thead>
                                        <tr>
                                            <th>Petitioner Name</th>
                                            <th>Email Id</th>
                                            <th>Address</th>
                                            <th>Mobile No.</th>
                                        </tr>
                                    </thead>
                                    <tbody>
                                        <tr ng-repeat="row in petitionerDataList" class="odd gradeX">
                                            <td>{{row.pt_name}}</td>
                                            <td>{{row.pt_email}}</td>
                                            <td>{{row.pt_address}}</td>
                                            <td>{{row.pt_mobile}}</td>
                                        </tr>
                                    </tbody>
                                </table>
                            </div>
                        </div>
                    </div>
                    <input type="hidden" class="form-control" value=${caseId } id="caseId" name="caseId">
                    <input type="hidden" class="form-control" value=${document_name} id="document_name" name="document_name">
                </div>

                <div class="panel panel-inverse overflow-hidden">
                    <div class="panel-heading">
                        <h3 class="panel-title">
                            <a class="accordion-toggle accordion-toggle-styled collapsed" data-toggle="collapse" data-parent="#accordion">
                           <!--   <a class="accordion-toggle accordion-toggle-styled collapsed" data-toggle="collapse" data-parent="#accordion" href="#collapseTwo"> -->
									    <i class="fa fa-plus-circle pull-right"></i> 
										Respondent Details
									</a>
                        </h3>
                    </div>
                    <div id="collapseTwo" class="panel-collapse collapse in">
                        <div class="panel-body">
                            <div class="table-responsive">
                                <table id="data-table" class="table table-striped table-bordered" st-table="respondentDataList">
                                    <thead>
                                        <tr>
                                            <th>Respondent Name</th>
                                            <th>Email Id</th>
                                            <th>Address</th>
                                            <th>Mobile No.</th>
                                        </tr>
                                    </thead>
                                    <tbody>
                                        <tr ng-repeat="row in respondentDataList" class="odd gradeX">
                                            <td>{{row.rt_name}}</td>
                                            <td>{{row.rt_email}}</td>
                                            <td>{{row.rt_address}}</td>
                                            <td>{{row.rt_mobile}}</td>
                                        </tr>
                                    </tbody>
                                </table>
                            </div>
                        </div>
                    </div>
                </div>

                <div class="panel panel-inverse overflow-hidden">
                    <div class="panel-heading">
                        <h3 class="panel-title">
                           <!--  <a class="accordion-toggle accordion-toggle-styled collapsed" data-toggle="collapse" data-parent="#accordion" href="#collapseFour"> -->
                             <a class="accordion-toggle accordion-toggle-styled collapsed" data-toggle="collapse" data-parent="#accordion">
									    <i class="fa fa-plus-circle pull-right"></i> 
										Act Details
									</a>
                        </h3>
                    </div>
                    <div id="collapseFour" class="panel-collapse collapse in">
                        <div class="panel-body">
                            <div class="table-responsive">
                                <table id="data-table" class="table table-striped table-bordered">
                                    <thead>

                                        <tr>
                                            <th>Act Belongs To</th>
                                            <th>Act (Title)</th>
                                            <th>Section</th>
                                            <th>Rule (Title)</th>
                                            <th>Rule Number</th>
                                        </tr>
                                    </thead>
                                    <tbody>
                                        <tr ng-repeat="row in actDataList" class="odd gradeX">
                                            <td>{{row.act_type}}</td>
                                            <td>{{row.actMaster.act_name}}</td>
                                            <td>{{row.act_section}}</td>
                                            <td>{{row.act_rule}}</td>
                                            <td>{{row.act_rule_no}}</td>
                                        </tr>
                                    </tbody>
                                </table>
                            </div>
                        </div>
                    </div>
                </div>

                <div class="panel panel-inverse overflow-hidden">
                    <div class="panel-heading">
                        <h3 class="panel-title">
                            <a class="accordion-toggle accordion-toggle-styled collapsed" data-toggle="collapse" data-parent="#accordion">
                           <!--  <a class="accordion-toggle accordion-toggle-styled collapsed" data-toggle="collapse" data-parent="#accordion" href="#collapseFive"> -->
									    <i class="fa fa-plus-circle pull-right"></i> 
                                      Impugned Order Details
									</a>
                        </h3>
                    </div>
                    <div id="collapseFive" class="panel-collapse collapse in">
                        <div class="panel-body">
                            <div class="table-responsive">
                                <table id="data-table" class="table table-striped table-bordered">
                                    <thead>
                                        <tr>
                                            <th>Court Details
                                                <br/> Court Type
                                                <br/> District
                                                <br/> Sub Court Name</th>
                                            <th>CNR No.</th>
                                            <th>Case Type</th>
                                            <th>Judge Name</th>
                                            <th>Case No</th>
                                            <th>Case Year</th>
                                            <th>Date of Decision</th>
                                        </tr>
                                    </thead>
                                    <tbody>
                                        <tr ng-repeat="row in impugnedDataList" class="odd gradeX">
                                            <td><span ng-if="row.io_court_type==1">Lower Court</span><span ng-if="row.io_court_type==2">High Court</span>
                                                <br/>{{row.district.dt_name}}
                                                <br/>{{row.courtType.lct_name}}
                                            </td>
                                            <td>{{row.io_cnr_no}}</td>
                                            <td><span ng-if="row.io_hc_case_type!=null">{{row.hcCaseType.ct_name}}</span><span ng-if="row.io_lc_case_type!=null">{{row.lcCaseType.ct_name}}</span></td>
                                            <td>{{row.io_judge_name}}</td>
                                            <td>{{row.io_case_no}}</td>
                                            <td>{{row.io_case_year}}</td>
                                            <td>{{row.io_decision_date | date:"dd/MM/yyyy"}}</td>
                                        </tr>
                                    </tbody>
                                </table>
                            </div>
                        </div>
                    </div>
                </div>
                
                    <div class="panel panel-inverse overflow-hidden">
                    <div class="panel-heading">
                        <h3 class="panel-title">
                            <a class="accordion-toggle accordion-toggle-styled collapsed" data-toggle="collapse" data-parent="#accordion">
                           <!--  <a class="accordion-toggle accordion-toggle-styled collapsed" data-toggle="collapse" data-parent="#accordion" href="#collapseFive"> -->
									    <i class="fa fa-plus-circle pull-right"></i> 
                                      Session Track Details
									</a>
                        </h3>
                    </div>
                    <div  class="panel-collapse collapse in">
                        <div class="panel-body">
                            <div class="table-responsive">
                              <table id="data-table" class="table table-striped table-bordered">
                                    <thead>
                                        <tr>
                                            <th>Court Details
                                                <br/> Court Type
                                                <br/> District
                                                <br/> Sub Court Name</th>
                                            <th>CNR No.</th>
                                            <th>Case Type</th>
                                            <th>Judge Name</th>
                                            <th>Case No</th>
                                            <th>Case Year</th>
                                            <th>Date of Decision</th>
                                        </tr>
                                    </thead>
                                    <tbody>
                                        <tr ng-repeat="row in stNoDetailsList" class="odd gradeX">
                                            <td><span ng-if="row.snd_court_type==1">Lower Court</span><span ng-if="row.snd_court_type==2">High Court</span>
                                                <br/>{{row.district.dt_name}}
                                                <br/>{{row.courtType.lct_name}}
                                            </td>
                                            <td>{{row.snd_cnr_no}}</td>
                                            <td><span ng-if="row.snd_hc_case_type!=null">{{row.hcCaseType.ct_name}}</span><span ng-if="row.snd_lc_case_type!=null">{{row.lcCaseType.ct_name}}</span></td>
                                            <td>{{row.snd_judge_name}}</td>
                                            <td>{{row.snd_case_no}}</td>
                                            <td>{{row.snd_case_year}}</td>
                                            <td>{{row.snd_decision_date | date:"dd/MM/yyyy"}}</td>
                                        </tr>
                                    </tbody>
                                </table>
                               
                            </div>
                        </div>
                    </div>
                </div>
                              <div class="panel panel-inverse overflow-hidden">
                    <div class="panel-heading">
                        <h3 class="panel-title">
                            <a class="accordion-toggle accordion-toggle-styled collapsed" data-toggle="collapse" data-parent="#accordion">
                           <!--  <a class="accordion-toggle accordion-toggle-styled collapsed" data-toggle="collapse" data-parent="#accordion" href="#collapseFive"> -->
									    <i class="fa fa-plus-circle pull-right"></i> 
                                      Crime Details
									</a>
                        </h3>
                    </div>
                    <div  class="panel-collapse collapse in">
                        <div class="panel-body">
                            <div class="table-responsive">
                            
                             <table id="data-table" class="table table-striped table-bordered">
                                    <thead>
                                        <tr>
                                            <th>District</th>                                            
                                            <th>Police Station</th>
                                            <th>Crime No</th>
                                            <th>Crime Year</th>
                                        </tr>
                                    </thead>
                                    <tbody>
                                             <tr ng-repeat="row in crimeDetailList" class="odd gradeX">
                                            
                                            <td>{{row.district.dt_name}}</td>
                                            <td>{{row.policeStation.pt_name}}</td>
                                            <td>{{row.cd_crime_no}}</td>
                                            <td>{{row.cd_crime_year}}</td>
                                        </tr>
                                    </tbody>
                                </table>
                              
                            </div>
                        </div>
                    </div>
                </div>
                <div class="panel panel-inverse overflow-hidden">
                    <div class="panel-heading">
                        <h3 class="panel-title">
                            <a class="accordion-toggle accordion-toggle-styled collapsed" data-toggle="collapse" data-parent="#accordion">
                            <!--   <a class="accordion-toggle accordion-toggle-styled collapsed" data-toggle="collapse" data-parent="#accordion" href="#collapseSeven"> -->
									    <i class="fa fa-plus-circle pull-right"></i> 
										E-Court Fee Details
									</a>
                        </h3>
                    </div>
                    <div id="collapseSeven" class="panel-collapse collapse in">
                        <div class="panel-body">
                            <div class="table-responsive">
                                <table id="data-table" class="table table-striped table-bordered">
                                    <thead>
                                        <tr>
                                            <th>Receipt No</th>
                                            <th>Amount</th>
                                            <th>Date</th>

                                        </tr>
                                    </thead>
                                    <tbody>
                                        <tr ng-repeat="row in courtFeeList" class="odd gradeX">
                                            <td>{{row.cf_receipt_no}}</td>
                                            <td>{{row.cf_amount}}</td>
                                            <td>{{row.cf_date|date:"dd/MM/yyyy"}}</td>

                                        </tr>
                                    </tbody>
                                </table>
                            </div>
                        </div>
                    </div>
                </div>

                <div class="panel panel-inverse overflow-hidden">
                    <div class="panel-heading">
                        <h3 class="panel-title">
                            <a class="accordion-toggle accordion-toggle-styled collapsed" data-toggle="collapse" data-parent="#accordion">
                           <!--   <a class="accordion-toggle accordion-toggle-styled collapsed" data-toggle="collapse" data-parent="#accordion" href="#collapseEight"> -->
									    <i class="fa fa-plus-circle pull-right"></i> 
										Uploaded Documents
									</a>
                        </h3>
                    </div>
                    <div id="collapseEight" class="panel-collapse collapse in">
                        <div class="panel-body">
                            <div class="table-responsive">
                                <table id="data-table" class="table table-striped table-bordered">
                                    <thead>
                                        <tr>
                                            <th>Name</th>
                                            <th>Pages</th>
                                            <th>view</th>

                                        </tr>
                                    </thead>
                                    <tbody>
                                        <tr ng-repeat="row in uploadedDocumentsList" class="odd gradeX">
                                            <!-- <td>{{row.indexField.if_lable}}</td> -->
                                            <td>{{row.pu_document_name}}</td>
                                            <td>{{row.pu_no_of_pages}}</td>
                                            <td>
                                                <button class="btn btn-success" ng-click="showDocument(row)">View</button>
                                            </td>

                                        </tr>
                                    </tbody>
                                </table>
                            </div>
                        </div>
                    </div>
                </div>

                 <div class="panel panel-inverse overflow-hidden">
                    <div class="panel-heading">
                        <h3 class="panel-title">
                            <a class="accordion-toggle accordion-toggle-styled collapsed" data-toggle="collapse" data-parent="#accordion">
                           <!--   <a class="accordion-toggle accordion-toggle-styled collapsed" data-toggle="collapse" data-parent="#accordion" href="#collapseEight"> -->
									    <i class="fa fa-plus-circle pull-right"></i> 
										Uploaded Defect Removal Petition Documents
									</a>
                        </h3>
                    </div>
                    <div id="collapseEight" class="panel-collapse collapse in">
                        <div class="panel-body">
                            <div class="table-responsive">
                                <table id="data-table" class="table table-striped table-bordered">
                                    <thead>
                                        <tr>
                                            <th>Name</th>
                                            <th>view</th>

                                        </tr>
                                    </thead>
                                    <tbody>
                                        <tr ng-repeat="row in uploadedDocumentsList" class="odd gradeX">
                                            <!-- <td>{{row.indexField.if_lable}}</td> -->
                                            <td>{{row.pu_document_name}}</td>
                                            <td>
                                                <button class="btn btn-success" ng-click="showDefectRemovalDocument()">View</button>
                                            </td>

                                        </tr>
                                    </tbody>
                                </table>
                            </div>
                        </div>
                    </div>
                </div>
                 
            </div>
        </div>
        <div class="col-md-8" id="myDiv" style="height: 950px;">
            <jsp:include page="viewer.jsp"></jsp:include>
        </div>
    </div>

    <div class="row">
        <div class="col-md-12">
            <div class="panel-group" id="accordion1">

                <div class="panel panel-inverse">
                    <!-- <div class="panel panel-inverse overflow-hidden"> -->
                    <div class="panel-heading">
                        <h3 class="panel-title">
                            <a class="accordion-toggle accordion-toggle-styled collapsed" data-toggle="collapse" data-parent="#accordion1" href="#collapseTength">
									    <i class="fa fa-plus-circle pull-right"></i> 
										Caveat Search
							</a>
                        </h3>
                    </div>
                    <div id="collapseTength" class="panel-collapse collapse">
                        <div class="panel-body">
                            <div class="row pull-right">
                                <div class="col-sm-12">
                                    <button class="btn btn-success" ng-click="searchCaveat()">Search</button>
                                </div>
                            </div>
                            <div class="table-responsive">
                                <table id="data-table" class="table table-striped table-bordered">
                                    <thead>
                                        <tr>
                                         	<th>Caveat Type</th>
                                            <th>Caveat No.</th>
                                            <th>Caveat Year</th>
                                            <th>Caveat District</th>
                                            <th>Caveator Name
                                                <br/> Email
                                                <br/> Mobile
                                            </th>
                                            <th>Lowercase Type</th>
                                            <th>Lowercase No.</th>
                                            <th>Lowercase Year</th>
                                            <th>Lowercase District</th>
                                            <th>Order Passed By</th>
                                            <!-- <th>District</th> -->
                                            <th>Judgement Date</th>

                                        </tr>
                                    </thead>
                                    <tbody>
                                        <tr ng-repeat="row in caveatDataList" class="odd gradeX">
                                        	<td>{{row.caseType.ct_label}}</td>
                                            <td>{{row.cav_no}}</td>
                                            <td>{{row.cav_year}}</td>
                                            <td>{{row.cavDistrictName}}</td>
                                            <td>{{row.cav_caveator_name}}
                                                <br/> {{row.cav_email}}
                                                <br/> {{row.cav_mobile}}
                                            </td>
                                            <td><span ng-if="row.cav_hc_case_type!=null">{{row.hcCaseType.ct_name}}</span><span ng-if="row.cav_lc_case_type">{{row.lcCaseType.ct_name}}</span></td>
                                            <td>{{row.cav_lc_case_no}}</td>
                                            <td>{{row.cav_lc_case_year}}</td>
                                            <td>{{row.district.dt_name}}</td>
                                            <td>{{row.cav_ord_psd_by}}</td>
                                            <td>{{row.cav_judgmnt_date | date:"dd/MM/yyyy"}}</td>
                                        </tr>
                                        <tr ng-repeat="row in oldcaveatDataList" class="odd gradeX">
                                            <td>{{row.cav_no}}</td>
                                            <td>{{row.cav_caveator_name}}
                                                <br/> {{row.cav_email}}
                                                <br/> {{row.cav_mobile}}
                                            </td>
                                            <td>{{row.cav_lc_case_type}}</td>
                                            <td>{{row.cav_lc_case_no}}</td>
                                            <td>{{row.cav_lc_case_year}}</td>
                                            <td>{{row.cav_ord_psd_by}}</td>
                                            <!--  <td>{{row.district.dt_name}}</td> -->
                                            <td>{{row.cav_judgmnt_date | date:"dd/MM/yyyy"}}</td>

                                        </tr>
                                    </tbody>
                                </table>
                            </div>
                        </div>
                    </div>
                </div>
                <div class="panel panel-inverse overflow-hidden">
                    <div class="panel-heading">
                        <h3 class="panel-title">
									<a class="accordion-toggle accordion-toggle-styled collapsed" data-toggle="collapse" data-parent="#accordion1" href="#collapseEleven">
									    <i class="fa fa-plus-circle pull-right"></i> 
										Defects History
									</a>
								</h3>
                    </div>
                    <div id="collapseEleven" class="panel-collapse collapse in">
                        <div class="panel-body">
                            <div class="table-responsive">
                                <table id="data-table" class="table table-striped table-bordered">
                                    <thead>
                                        <tr>
                                            <th>Defect</th>
                                            <th>Remark</th>
                                            <th>Date</th>
                                        </tr>
                                    </thead>
                                    <tbody>
                                        <tr ng-repeat="row in checkListHistory | filter: { cm_rec_status: 2 }" class="odd gradeX">
                                            <td>{{row.checklist.name}}</td>
                                            <td>{{row.cm_remark}}</td>
                                            <td>{{row.cm_cr_date | date:"dd/MM/yyyy"}}</td>
                                        </tr>
                                    </tbody>
                                </table>
                            </div>
                        </div>
                    </div>
                </div>
                    <div class="panel panel-inverse overflow-hidden">
                    <div class="panel-heading">
                        <h3 class="panel-title">
									<a class="accordion-toggle accordion-toggle-styled collapsed" data-toggle="collapse" data-parent="#accordion1" href="#collapsethirty">
									    <i class="fa fa-plus-circle pull-right"></i> 
										Active Defects
									</a>
								</h3>
                    </div>
                    <div id="collapsethirty" class="panel-collapse collapse in">
                        <div class="panel-body">
                            <div class="table-responsive">
                                <table id="data-table" class="table table-striped table-bordered">
                                    <thead>
                                        <tr>
                                            <th>Defect</th>
                                            <th>Remark</th>
                                            <th>Date</th>
                                            <th>Action</th>
                                        </tr>
                                    </thead>
                                    <tbody>
                                        <tr ng-repeat="row in checkListHistory | filter: { cm_rec_status: 1 }" class="odd gradeX">
                                            <td>{{row.checklist.name}}</td>
                                            <td>{{row.cm_remark}}</td>
                                            <td>{{row.cm_cr_date | date:"dd/MM/yyyy"}}</td>
                                            <td><button type="button" style="left: 20%; position: relative;" class="btn btn-success"  id="Submit"  ng-click="deleteChecklist(row)" >Delete</button>>
                                               </td>
                                        </tr>
                                    </tbody>
                                </table>
                            </div>
                        </div>
                    </div>
                </div>                

                <div class="panel panel-inverse overflow-hidden">
                    <div class="panel-heading">
                        <h3 class="panel-title">
                            <a class="accordion-toggle accordion-toggle-styled collapsed" data-toggle="collapse" data-parent="#accordion1" href="#collapseNine">
									    <i class="fa fa-plus-circle pull-right"></i> 
										Reject Remark
									</a>
                        </h3>
                    </div>
                    <div id="collapseNine" class="panel-collapse collapse">
                        <div class="panel-body">
                           <form>
                     <!--    Code commented for not showing reject remark list -->
    <label class="radio-inline">
      <input type="radio" name="optradio" ng-model="searchText.case_type" value="civil">Civil
    </label>
    <label class="radio-inline">
      <input type="radio" name="optradio" ng-model="searchText.case_type" value="criminal">Criminal
    </label>
  </form>
                            <div class="table-responsive" class="scroll" style="float:right; width:100%; height:300px;">
                          

                              
                                <table id="data-table" class="table table-striped table-bordered">
                                    <thead>
                                        <tr>
                                            <th>No.</th>
                                            <th>Rejection Reason</th>
                                            <th>Select All Remarks
                                                <input id="{{row.c_id}}" type="checkbox" value="{{row.c_id}}" name="c_id" ng-click="checkAll()" ng-model="selectedAll" />
                                            </th>
                                            <th>Remark</th>
                                        </tr>
                                    </thead>
                                    <tbody> 
                                        <tr ng-repeat="row in checkList  | filter:searchText:strict" class="odd gradeX">
                                            <td>{{$index+1}}</td>
                                            <td>{{row.name}}</td>
	                                            <td>
	                                                <input type="checkbox" name="remark_id" id="remark_id" value={{row.c_id}} ng-click="checkedIndex(row)" ng-model="row.checkbox" />
	                                            </td>
                                            <td>
                                                                                              <!--   <input type="text" class="form-control" placeholder="remark" id="remark" name="remark" ng-model="row.c_remark" required> -->
                                                <textarea class="form-control" ng-model="row.c_remark" rows="2"></textarea>
                                            </td>

                                        </tr>
                                    </tbody>
                                </table>
							</div>
							
                                <div class="col-md-12">
                                    <div class="panel panel-default">

                                        <div class="panel-body">

                                            <div>
                                                <label>Application <span class="text-danger"> * </span>:&emsp;
                                                    <input type="radio" ng-model="stampReporterData.srd_application" name="actType" value="Y">Yes&emsp;
                                                    <input type="radio" ng-model="stampReporterData.srd_application" value="N">No
                                                </label>
                                                &nbsp;  &nbsp;   &nbsp;
                                                 <label>Ecourt Jurisdiction<span class="text-danger"> * </span>:&emsp;
                                                    <input type="radio" ng-model="registerCase.rcd_efile_jurisdiction" name="rcd_efile_jurisdiction" value ="Y">Yes&emsp;
                                                    <input type="radio" ng-model="registerCase.rcd_efile_jurisdiction" name="rcd_efile_jurisdiction"  value="N">No
                                                </label>
                                                &nbsp;  &nbsp;
                                                 <!-- <button class="btn btn-success" data-toggle="modal" data-target="#returntocouncil" >Return Remark</button> -->   
                                                 </br>	
                                                 </br>	
                                             
                                                    
                                                    
                                                    <form class="form-inline">
  <div class="form-group">
   <label >Case Type <span class="text-danger"> * </span></label>
    <select class="form-control" id="case_type" name="case_type" ng-model="registerCase.caseType.ct_id" ng-options="caseType.ct_id as caseType.ct_name for caseType in caseTypeList">
                                                        <option value="">Select Case Type</option>
                                                    </select>
  </div>
</form>
                                            </div>
                                            </br>
                                            
                                           

                                            <div class="form-group pull-in clearfix">
                                                <div class="col-sm-4">
                                                    <label class="control-label">Application Type 1</label>
                                                    <select class="form-control" ng-model="stampReporterData.srd_app_type1" ng-options="applicationType.at_id as applicationType.at_name for applicationType in applicationTypeList | orderBy:'at_name'">
                                                        <option value="">Select Application Type</option>
                                                    </select>
                                                </div>
                                                <div class="col-sm-4">
                                                    <label class="control-label">Application Type 2</label>
                                                    <select class="form-control" ng-model="stampReporterData.srd_app_type2" ng-options="applicationType.at_id as applicationType.at_name for applicationType in applicationTypeList | orderBy:'at_name'">
                                                        <option value="">Select Application Type</option>
                                                    </select>
                                                </div>
                                                <div class="col-sm-4">
                                                    <label class="control-label">Application Type 3</label>
                                                    <select class="form-control" ng-model="stampReporterData.srd_app_type3" ng-options="applicationType.at_id as applicationType.at_name for applicationType in applicationTypeList  | orderBy:'at_name'">
                                                        <option value="">Select Application Type</option>
                                                    </select>
                                                </div>
                                            </div>

                                            <div class="form-group pull-in clearfix">
                                                <div class="col-sm-4">
                                                    <label class="control-label">Application Type 4</label>
                                                    <select class="form-control" ng-model="stampReporterData.srd_app_type4" ng-options="applicationType.at_id as applicationType.at_name for applicationType in applicationTypeList  | orderBy:'at_name'">
                                                        <option value="">Select Application Type</option>
                                                    </select>
                                                </div>
                                                <div class="col-sm-4">
                                                    <label class="control-label">Application Type 5</label>
                                                    <select class="form-control" ng-model="stampReporterData.srd_app_type5" ng-options="applicationType.at_id as applicationType.at_name for applicationType in applicationTypeList  | orderBy:'at_name'">
                                                        <option value="">Select Application Type</option>
                                                    </select>
                                                </div>
                                                <div class="col-sm-4">
                                                    <label class="control-label">Category</label>
                                                    <input type="text" class="form-control" ng-model="stampReporterData.srd_category">
                                                </div>

                                            </div>
                                            <div class="form-group pull-in clearfix">
                                                <div class="col-sm-4">
                                                    <label class="control-label">In Time Upto</label>
                                                    <input type="text" class="form-control" datepicker-popup="{{format1}}" name="fromDate1" ng-model="stampReporterData.srd_intime" required is-open="fromDate1" datepicker-options="dateOptions" ng-disabled="true" date-disabled="disabled(date, mode)" ng-required="true" close-text="Close" show-button-bar="false" />
                                                    <span class="input-group-addon" ng-click="open1($event,'fromDate1')"><i class="glyphicon glyphicon-calendar"></i></span>
                                                </div>
                                                <div class="col-sm-4">
                                                    <label class="control-label">In Time Remark</label>
                                                    <textarea class="form-control" ng-model="stampReporterData.srd_intime_remark"></textarea>                                                   
                                                </div>
                                                <div class="col-sm-4">
                                                    <label>Cognizable<span class="text-danger"> * </span> :&emsp;&emsp;&emsp;&emsp;
                                                        <input type="radio" ng-model="stampReporterData.srd_cognizable" value="SB">SB&emsp;
                                                        <input type="radio" ng-model="stampReporterData.srd_cognizable" value="DB">DB
                                                    </label>
                                                </div><br>
                                                  <div class="col-sm-4"><br>
                                                    <label>Stamp Sufficient<span class="text-danger"> * </span>:&emsp;&emsp;
                                                        <input type="radio" ng-model="stampReporterData.srd_stamp_suff" value="Yes">Yes&emsp;
                                                        <input type="radio" ng-model="stampReporterData.srd_stamp_suff" value="No">No
                                                    </label>
                                                </div> 
                                                <div class="col-sm-4"><br>
                                                    <label>Ecourt Fee Cancelled<span class="text-danger"> * </span>:&emsp;&emsp;
                                                        <input type="radio" ng-model="registerCase.rcd_fee" value="Yes">Yes&emsp;
                                                        <input type="radio" ng-model="registerCase.rcd_fee" value="No">No
                                                    </label>
                                                </div> 
                                                
                                            </div>
                                            <div class="form-group pull-in clearfix">
                                                <div class="col-sm-4">
                                                    <label class="control-label">Caveat No.</label>
                                                    <input type="text" class="form-control" ng-model="stampReporterData.srd_cav_no">
                                                </div>
                                                <div class="col-sm-4">
                                                    <label class="control-label">Caveat Year</label>
                                                    <input type="text" class="form-control" ng-model="stampReporterData.srd_cav_year">
                                                </div>
                                                <div class="col-sm-4">
                                                    <label>Cause of Action <span class="text-danger"> * </span>:&emsp;
                                                        <input type="radio" ng-model="stampReporterData.srd_bench_code" value=8>Allahabad
                                                        <input type="radio" ng-model="stampReporterData.srd_bench_code" value=9>Lucknow
                                                    </label>
                                                </div>
                                            </div>
                                            <div class="form-group pull-in clearfix">
                                                <!--  <div class="col-sm-4">
                                                    <label class="control-label">Stamp Sufficient</label>
                                                    <input type="text" class="form-control" ng-model="stampReporterData.srd_stamp_suff">
                                                </div>  -->
                                                <div class="col-sm-4">
                                                    <label class="control-label">Paper Filled</label>
                                                    <input type="text" class="form-control" ng-model="stampReporterData.srd_paper_filed">
                                                </div>
                                                <div class="col-sm-4">
                                                    <label class="control-label">Remarks If Any</label>
                                                    <textarea class="form-control" ng-model="stampReporterData.srd_remark"></textarea>
                                                </div>
                                                <!-- <div class="col-sm-4">
                                                    <label class="control-label">Defective</label>
                                                    <input type="checkbox" value="Y" ng-model="stampReporterData.srd_defective" />
                                                </div> -->
                                                <div class="col-sm-4" ng-if="stampReporterData.srd_defective">

                                                    <label class="control-label">Case Type (Defective)<span class="text-danger"> * </span></label>
                                                    <select class="form-control" id="defective_case_type" name="defective_case_type" ng-model="stampReporterData.defective_case_type" ng-options="caseType.ct_id as caseType.ct_name for caseType in caseTypeList">
                                                        <option value="">Select Defective Case Type</option>
                                                    </select>
                                                </div>
                                            </div>
<!-- 
                                            <div class="form-group pull-in clearfix" ng-if="stampReporterData.srd_defective">
                                                <div class="col-sm-4">

                                                    <label class="control-label">Case Type (Defective)<span class="text-danger"> * </span></label>
                                                    <select class="form-control" id="defective_case_type" name="defective_case_type" ng-model="stampReporterData.defective_case_type" ng-options="caseType.ct_id as caseType.ct_name for caseType in caseTypeList">
                                                        <option value="">Select Defective Case Type</option>
                                                    </select>
                                                </div>
                                            </div> -->

                                            <!-- <div class="form-group pull-in clearfix">
                                                <div class="col-sm-4">
                                                    <input type="submit" value="Submit" id="Submit" ng-click="submit_file(checkList,stampReporterData.srd_intime,stampReporterData.srd_bench_code,stampReporterData.srd_cognizable,stampReporterData.srd_application)" ng-disabled="buttonDisabled" data-loading-text="Loading..." class="btn btn-success" data-toggle="modal" />
                                                    <input type="submit" style="left: 20%; position: relative;" class="btn btn-success" value="PreViewReport" id="Submit" class="btn btn-success" data-toggle="modal" data-target="#report" ng-click="getReport(stampReporterData)" >
                                                </div>
                                            </div> -->

                                        </div>
 
                                        
<!--                                            <form ng-show="showCdDetailForm" name="petitioner" class="form-validation">
      <fieldset class="scheduler-border">
         <div class="col-sm-12" style="float:centre">
         
            <div class="panel panel-default" style="margin-left: 10px;  margin-bottom:10px">
               <div class="panel-heading font-bold">CRIME No REPORT</div>
               <div class="panel-body" style="padding: 2px; height:85px;">
`                  <div class="form-group pull-in clearfix">
                     <div class="col-sm-6"></div>
                  </div>
                  <div class="form-group pull-in clearfix">
                  <div class="col-sm-3">
                    <div>
					 <label class=" control-label" for="file">Upload File<span class="star">*</span></label>
                     <input type="file"  ngf-select ng-model="picFile1" name="file"  >
                     <ul>
                        <li ng-repeat="file in files">{{file.name}}</li>
                     </ul>
					</div>
				  </div>
				  
				
                  
               
                  <div class="col-md-5">
                   <div class="row pull-right">
                     <input type="submit" value="Upload" ng-disabled="buttonDisabled1" ng-click="uploadCriminalDetail()"   class="btn btn-success"/>
                  </div>
                  <div class="form-group pull-in clearfix">
                  </div>
               </div>
            </div>
         </div>
      </fieldset>
   </form> -->
   <!-- table for criminal detatai  -->  
<!--    <div ng-show ="!showCdDetailForm" style="margin-left: 26px;  margin-bottom:10px ;margin-right:15px" class=" panel panel-default">
   <div style="margin-left: 36px;  margin-bottom:10px;margin-right:30px" class="panel-body">
   <h5>Criminal Detail </h5>
      <div class="col-md-12 no-padder">
         <div class="box-div no-padder">
            <div class=" col-md-12 pull-right">
               <div class="table-container">
                  <div class="row">
                     <table st-table="petitionerDataList" class="table">
                        <thead
                           style="font-size: 14px; font-weight: normal; text-transform: capitalize;">
                           <tr>
                              <th>Document Name</th>
                              <th>Pages</th>
                              <th class="text-center">Action</th>
                           </tr>
                        </thead>
                        <tbody>
                           <tr ng-repeat="row in uploadedCriminalDetailList" class="trScroll">
                              <td>{{row.cdu_doc_name}}</td>
                              <td>{{row.cdu_no_of_pages}}</td>
                              <td class="text-center">
                                 <a  ng-click="deleteCriminalDetail(row.cdu_id)"> <i  style="cursor:pointer; font-size: 16px;" class="fa fa-trash-o"></i></a> 
                                                                                 <button class="btn btn-success" ng-click="showCd(row)">View</button>
                                                                                                            
                              </td>
                           </tr>
                        </tbody>
                     </table>
                  </div>
               </div>
            </div>
         </div>
      </div>
   </div>
</div> -->
   
<!--      <form  ng-show ="showStForm" name="petitioner" class="form-validation">
      <fieldset class="scheduler-border">
         <div class="col-sm-12" style="float:centre">
         
            <div class="panel panel-default" style="margin-left: 10px; margin-bottom:10px">
               <div class="panel-heading font-bold">ST No Report</div>
               <div class="panel-body" style="padding: 2px; height:85px ; ">
`                  <div class="form-group pull-in clearfix">
                     <div class="col-sm-6"></div>
                  </div>
                  <div class="form-group pull-in clearfix">
                  <div class="col-sm-3">
                    <div>
					 <label class=" control-label" for="file">Upload File<span class="star">*</span></label>
                     <input type="file"  ngf-select ng-model="picFile2" name="file"  >
                     <ul>
                        <li ng-repeat="file in files">{{file.name}}</li>
                     </ul>
					</div>
				  </div>
				  
				
                  
               
                  <div class="col-md-5">
                   <div class="row pull-right">
                     <input type="submit" value="Upload" ng-disabled="buttonDisabled2" ng-click="uploadSessionTracker()"   class="btn btn-success"/>
                  </div>
                  <div class="form-group pull-in clearfix">
                  </div>
               </div>
            </div>
         </div>
      </fieldset>
   </form> -->
<!--    <div ng-show ="!showStForm" style="margin-left: 26px;  margin-bottom:10px ;margin-right:15px" class=" panel panel-default">
   <div style="margin-left: 36px;  margin-bottom:10px;margin-right:30px" class="panel-body">
   <h5>Session Tracker </h5>
      <div class="col-md-12 no-padder">
         <div class="box-div no-padder">
            <div class=" col-md-12 pull-right">
               <div class="table-container">
                  <div class="row">
                     <table st-table="petitionerDataList" class="table">
                        <thead
                           style="font-size: 14px; font-weight: normal; text-transform: capitalize;">
                           <tr>
                              <th>Document Name</th>
                              <th>Pages</th>
                              <th class="text-center">Action</th>
                           </tr>
                        </thead>
                        <tbody>
                           <tr ng-repeat="row in uploadSessionTrackerData" class="trScroll">
                              <td>{{row.stu_doc_name}}</td>
                              <td>{{row.stu_no_of_pages}}</td>
                              <td class="text-center">
                                 <a  ng-click="deleteSt(row.stu_id)"> <i  style="cursor:pointer; font-size: 16px;" class="fa fa-trash-o"></i></a>  
                                 <button class="btn btn-success" ng-click="showSt(row)">View</button>                                                                          
                              </td>
                           </tr>
                        </tbody>
                     </table>
                  </div>
               </div>
            </div>
         </div>
      </div>
   </div>
</div> -->

<div class="form-group pull-in clearfix">
                                                <div class="col-sm-4">
                                                    <!-- <input type="submit" value="Submit" id="Submit" ng-click="submit_file(checkList,stampReporterData.srd_intime,stampReporterData.srd_bench_code,stampReporterData.srd_cognizable,stampReporterData.srd_application)" ng-disabled="buttonDisabled" data-loading-text="Loading..." class="btn btn-success" data-toggle="modal" /> -->
                                                    <input type="submit" style="left: 20%; position: relative;" class="btn btn-success" value="PreViewReport" id="Submit" class="btn btn-success" data-toggle="modal" data-target="#report" ng-click="getReport(stampReporterData)" >
                                                </div>
                                            </div>
   
                              <!-- **********************  -->          
                              <div class="modal fade" id="report" tabindex="-1" role="dialog" aria-labelledby="myModalLabel" aria-hidden="true">
						  		<div class="modal-dialog modal-lg" style="height:200px;">
							    	<div class="modal-content">
							      	<div class="modal-header">
							        	<button type="button" class="close" data-dismiss="modal" aria-label="Close"><span aria-hidden="true">&times;</span></button>
							        	<h4 class="modal-title" id="myModalLabel"><strong>Report </strong></h4>
							      	</div>	     
						  			<%@ include file="../scrutiny/defectRemovalReport.jsp"%>
							    	</div>
						  		</div>
							</div>
						
							<!-- **********************  -->
							
                                    </div>
                                </div>

                            </div>
                        </div>
                    </div>
                </div>

            </div>

        </div>

    </div>
</div>

</body>
<link rel='stylesheet' href='${pageContext.request.contextPath}/assets/plugins/bootstrap/css/bootstrap.min.css'>

<script type="text/javascript" src="${pageContext.request.contextPath}/js/scripts/controllers/scrutinyViewController.js?v=1"></script>
<script type="text/javascript" src="${pageContext.request.contextPath}/js/bootstrap/ui-bootstrap-tpls.0.11.2.js"></script>
<script type="text/javascript" src="${pageContext.request.contextPath}/js/angularJs/angular-tree-control.js"></script>
<script type="text/javascript" src="${pageContext.request.contextPath}/js/bootstrap/bootbox.min.js"></script>

<script type="text/javascript" src="${pageContext.request.contextPath}/assets/js/apps.min.js"></script>
<script type="text/javascript" src="${pageContext.request.contextPath}/js/angularJs/ng-file-upload.js"></script>

<script type="text/javascript" src="${pageContext.request.contextPath}/js/Smart-Table-master/dist/smart-table.js"></script>

<script>
    $(document).ready(function() {
        App.init();

    });
</script>

</html>