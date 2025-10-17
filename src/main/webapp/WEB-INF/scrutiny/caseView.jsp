<jsp:include page="../content/header2.jsp"></jsp:include>
 <style> 
      blink {
      color: #1c87c9;
      font-size: 20px;
      font-weight: bold;
      font-family: sans-serif;
      }
    </style>
<div id="content" class="content" ng-controller="scrutinyViewController" style="height: 950px;padding: 2px;">
<div class="row" >
<div class="col-md-12">
<div class="panel panel-inverse" >
                        <div class="panel-heading">
                            <div class="panel-heading-btn">
                                <a href="javascript:;" class="btn btn-xs btn-icon btn-circle btn-default" data-click="panel-expand"><i class="fa fa-expand"></i></a>                                
                            </div>
                            <h4 class="panel-title">View Case  Details</h4>
                        </div>
                        



<div class="panel-body">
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
                                            <th>Notice Number</th>
                                        </tr>
                                    </thead>
                                    <tbody>
                                        <tr class="odd gradeX">
                                            <td>{{registerCase.rcd_draft_no}}<br/>{{registerCase.district.dt_name}}</td>
                                            <td>{{registerCase.rcd_diary_no}}</td>
                                            <td>{{registerCase.caseType.ct_name}}</td>
                                             <td>{{registerCase.rcd_notice_no}}<br/>
											<button ng-show="!registerCase.rcd_notice_verify"  class="btn btn-success" ng-click="verifyNotice()">Validate</button></td>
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
                           <!--  <a class="accordion-toggle accordion-toggle-styled collapsed" data-toggle="collapse" data-parent="#accordion" href="#collapseThree"> -->
                               <a class="accordion-toggle accordion-toggle-styled collapsed" data-toggle="collapse" data-parent="#accordion">
									    <i class="fa fa-plus-circle pull-right"></i> 
										Advocate Details
									</a>
                        </h3>
                    </div>
                    <div id="collapseThirty" class="panel-collapse collapse in">
                        <div class="panel-body">
                            <div class="table-responsive">
                                <table id="data-table" class="table table-striped table-bordered">
                                    <!--  <table id="data-table" class="table table-striped table-bordered"> -->
                                    <thead>
                                        <tr>
                                            <th>AOR/Username</th>
                                            <th>Name</th>
                                        </tr>
                                    </thead>
                                    <tbody>
                                        <tr class="odd gradeX">
                                            <td>{{registerCase.userMaster.username}}</td>
                                            <td>{{registerCase.userMaster.um_fullname}}</td>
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
                            <a class="accordion-toggle accordion-toggle-styled collapsed" data-toggle="collapse" data-parent="#accordion">
                           <!--   <a class="accordion-toggle accordion-toggle-styled collapsed" data-toggle="collapse" data-parent="#accordion" href="#collapseTwo"> -->
									    <i class="fa fa-plus-circle pull-right"></i> 
										Advance Notice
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
                                            <th>Council Name</th>
                                            <th>Email Id /Mobile</th>
                                           <!--  <th>Address</th> -->
                                            <!-- <th>Mobile No.</th> -->
                                        </tr>
                                    </thead>
                                    <tbody>
                                        <tr ng-repeat="row in noticeDataList" class="odd gradeX">
                                        <td>{{row.nt_res_name}}</td>
                                            <td>{{row.nt_adv_name}}</td>
                                            <td>{{row.nt_res_adv_email}}<br>{{row.nt_res_adv_mobile}}</td>
                                            <!-- <td></td> -->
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
                                            <td>{{registerCase.caseType.ct_type==="civil" ? row.actMaster.act_name : row.actMaster2.act_name_eng}}</td>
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
                                            <td>{{row.policeStation.police_st_name}},{{row.policeStation.district.dt_name}}</td>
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
                                            <td>{{row.cf_receipt_no}} <br/>{{row.status}}<br/>
											<button ng-show="row.status.includes('Receipt not locked')" class="btn btn-success" ng-click="lockReciept(row)">Lock</button></td>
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
            </div>
        </div>
        <div class="col-md-8" id="myDiv" style="height: 950px;">
            <jsp:include page="viewer.jsp"></jsp:include>
        </div>
    </div>

    <div class="row">
        <div class="col-md-12">
            <div class="panel-group" id="accordion1">

                <div class="panel panel-inverse" hidden>
                    <!-- <div class="panel panel-inverse overflow-hidden"> -->
                    <div class="panel-heading">
                        <h3 class="panel-title">
                            <a class="accordion-toggle accordion-toggle-styled collapsed" data-toggle="collapse" data-parent="#accordion1" href="#collapseTength">
									    <i class="fa fa-plus-circle pull-right"></i> 
										Caveat Search <span>(As Test run, this module may be used in parallel with existing caveat searching module.)</span>
							</a>
                        </h3>
                    </div>
                    <div id="collapseTength" class="panel-collapse collapse">
                        <div class="panel-body">
                            
                            <div class="table-responsive">
                            <table id="data-table" class="table table-striped table-bordered">
                                    <thead>
                                        <tr>
                                         	<th>District</th>
                                            <th>Case Type</th>

                                        </tr>
                                    </thead>
                                    <tbody>
                                       <tr>
                                       <td> <select  class="js-example-basic-single" select2=""  ng-model="cavApi.caseDist" ng-options="district.dt_id as district.dt_name for district in districtList">
                                                        <option value="">Select District</option>
                                                    </select>
                                                    
                                                    <!-- input class="input form-control"  placeholder="Search Case Type"
                                                       list="case_ids" ng-model="cavApi.caseDist" />
                                                      <datalist id="case_ids">
                                                            <option ng-repeat=" district in districtList | orderBy : 'dt_name'" value="{{district.dt_id}}">{{district.dt_name}}</option>
                                                          
                                                      </datalist> -->
                                       </td>
                                       <td><select class="js-example-basic-single"  select2="" ng-model="cavApi.caseType" ng-options="caseType.ct_label as (caseType.ct_label+'-'+caseType.ct_name+'') for caseType in caseTypeList">
                                                        <option value="">Select Case Type</option>
                                                    </select></td>
                                                    <!-- <td>
                                                    <input class="input form-control"  placeholder="Search Case Type"
                                                       list="case_ids" ng-model="cavApi.caseType" />
                                                      <datalist id="case_ids">
                                                           <select>
                                                            <option ng-repeat="caseType in caseTypeList | orderBy : 'ct_label'" value="{{caseType.ct_label}}">{{caseType.ct_label}}-{{caseType.ct_name}}</option>
                                                           </select>
                                                      </datalist>
                                                    </td> -->
                                      
                                       </tr>
                                    </tbody>
                                </table>
                                
                                <table id="data-table" class="table table-striped table-bordered">
                                    <thead>
                                        <tr>                                         	
                                            <th>Date Of Order</th>
                                            <th>Caveator Advocate Name/AoR</th>                                          

                                        </tr>
                                    </thead>
                                    <tbody>
                                       <tr>
                                      
                                       <td>
                                        <input type="text" class="form-control" datepicker-popup="dd-MM-yyyy" name="fromDate1" 
                                        placeholder="enter date in dd-MM-yyyy format" ng-model="cavApi.orderDate" required is-open="fromDate1" datepicker-options="dd-MM-yyyy"  date-disabled="disabled(date, mode)" ng-required="true" close-text="Close" show-button-bar="false" />
                                                    <span class="input-group-addon" ng-click="open1($event,'fromDate1')"><i class="glyphicon glyphicon-calendar"></i></span>
                                                
                                       </td>
                                       <td> <input type="text" class="form-control" ng-model="cavApi.advName"></td>
                                       
                                       </tr>
                                    </tbody>
                                </table>
                                <table id="data-table" class="table table-striped table-bordered">
                                    <thead>
                                        <tr>                                        
                                            <th>Case No.</th>
                                            <th>Case Year</th>

                                        </tr>
                                    </thead>
                                    <tbody>
                                       <tr>
                                       <td> <input type="text" class="form-control" ng-model="cavApi.ioCaseNo"></td>
                                       <td> <input type="text" class="form-control" ng-model="cavApi.ioCaseYear"></td>
                                       </tr>
                                    </tbody>
                                </table>
                                 <table id="data-table" class="table table-striped table-bordered">
                                    <thead>
                                        <tr>                                        
                                            <th>Crime No.</th>
                                            <th>Crime Year</th>

                                        </tr>
                                    </thead>
                                    <tbody>
                                       <tr>
                                       <td> <input type="text" class="form-control" ng-model="cavApi.crimeNo"></td>
                                       <td> <input type="text" class="form-control" ng-model="cavApi.crimeYear"></td>
                                       </tr>
                                    </tbody>
                                </table>
                                 <table id="data-table" class="table table-striped table-bordered">
                                    <thead>
                                        <tr>                                        
                                            <th>St. No.</th>
                                            <th>St Year</th>

                                        </tr>
                                    </thead>
                                    <tbody>
                                       <tr>
                                       <td> <input type="text" class="form-control" ng-model="cavApi.stCaseNo"></td>
                                       <td> <input type="text" class="form-control" ng-model="cavApi.stCaseYear"></td>
                                       </tr>
                                    </tbody>
                                </table>
                                 <table id="data-table" class="table table-striped table-bordered">
                                    <thead>
                                        <tr>
                                            <th>Petitioner(s)</th>
                                            <th>Respndent(s)</th>

                                        </tr>
                                    </thead>
                                    <tbody>
                                       <tr>
                                       <td> <input type="text" class="form-control" ng-model="cavApi.petDetails"></td>
                                       <td> <input type="text" class="form-control" ng-model="cavApi.resDetails"></td>
                                       </tr>
                                    </tbody>
                                </table>
                              
                                
                                <!-- <table id="data-table" class="table table-striped table-bordered">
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
                                            <th>District</th>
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
                                             <td>{{row.district.dt_name}}</td>
                                            <td>{{row.cav_judgmnt_date | date:"dd/MM/yyyy"}}</td>

                                        </tr>
                                    </tbody>
                                </table> -->
                            </div>
                            <div class="row pull-right">
                                <div class="col-sm-12">
									<input type="radio" id="fill" data-ng-click="toggleSearchData($event)" name="toggleData"  value="fill"> Autofill&emsp;
									 <input type="radio"  id="clear" data-ng-click="toggleSearchData($event)" name="toggleData"  value="clear">Clear&emsp;  
							
                                    <button class="btn btn-success" ng-click="searchCaveatApi()">Search</button>
                                    <!-- <input type="submit" style="left: 20%; position: relative;" class="btn btn-success" value="Search" id="Submit" class="btn btn-success" data-toggle="modal" data-target="#cavApiReport" ng-click="searchCaveatApi()" >
                                     -->            
                                </div>
                                 </div>
                                 
                                 <!-- <div ng-repeat="row in cavApiRes">
                                 <label>Caveat No/Year</label> : {{row.cav_type}} /{{row.cav_no}} / {{row.cav_year}}
                                 </div> -->
                                
                                 <table id="data-table" class="table table-striped table-bordered" ng-show="caveSearched">
                                    <thead>
                                        <tr >                                        
                                            <th>Caveat No/Year</th>
                                            <th>Filing Dated</th>
                                             <!-- <th>Type</th> -->
                                              <th>Order Date</th>
                                               <th>Caveator Name</th>
                                                <th>Advocate(Caveator)</th>
                                                 <th>Chamber No./Address</th>
                                                  <th>Petitioner Name</th>
                                                   <th>Respondent Name</th>
                                                    <th>Matched Rermarks</th>
                                               

                                        </tr>
                                    </thead>
                                    <tbody>
                                       <tr ng-repeat="row in cavApiRes">
                                       <td>{{row.cav_type}} /{{row.cav_no}} / {{row.cav_year}}</td>
                                       <td width="9%">{{row.date_of_filing}} </td>
                                      <!--  <td>{{row.cav_type}} </td> -->
                                       <td width="9%">{{row.date_of_order}}<br>
                                        <li ng-repeat="n in row.extra_order">
                                          <span  >{{n.date_of_order}}</span>
                                        </li>
                                       </td>
                                       <td width="9%">{{row.cav_name}} </td>
                                       <td>{{row.adv_name}} -{{row.adv_mobile}} ({{row.adv_code}})</td>
                                       <td> {{row.adv_address}}</td>
                                       <td width="19%">{{row.pet_name}}<br>
                                       <li ng-repeat="n in row.extra_pet">
                                          <span  >{{n.party_name}}</span>
                                        </li>
                                        </td>
                                       <td> {{row.res_name}}
                                        <li ng-repeat="n in row.extra_res">
                                          <span  >{{n.party_name}}</span>
                                        </li>
                                       </td>
                                       <td ng-show="row.matchdata.length==0"><input type="submit"   class="btn btn-success" value="Match" id="Submit" class="btn btn-success" data-toggle="modal" data-target="#cavApiReport" ng-click="matchedData(row,$index)" ></td>
                                       <td ng-show="row.matchdata.length!=0">
                                       <li ng-repeat="n in row.matchdata">
                                          <span  >{{n.remarks}}</span>
                                        </li>
                                       </td>
                                       </tr>
                                    </tbody>
                                </table>
                                  <div ng-if="showLoader" style="height: 60px">
							<div id="loader" class="center"></div>
						</div>
                           
                        </div>
                    </div>
                    <div class="modal fade" id="cavApiReport" tabindex="-1" role="dialog" aria-labelledby="myModalLabel" aria-hidden="true">
						  		<div class="modal-dialog modal-lg" style="height:200px;">
							    	<div class="modal-content">
							      	<div class="modal-header">
							        	<button type="button" class="close" data-dismiss="modal" aria-label="Close"><span aria-hidden="true">&times;</span></button>
							        	<h4 class="modal-title" id="myModalLabel"><strong>Add Diary Details For Caveat {{cavMatch.cav_no}} / {{cavMatch.cav_year}}</strong></h4>
							      	</div>	     
						  			<div class="modal-body">

		<div class="panel-body">
		<div class="form-group pull-in clearfix">
                                                <div class="col-sm-4">
                                                    <label class="control-label">Diary no <span class="text-danger"> * </span> </label>
                                                    <input type="text" class="form-control" ng-model="cavMatch.diaryNo">
                                                </div>
                                                <div class="col-sm-4">
                                                    <label class="control-label">Diary Year <span class="text-danger"> * </span> </label>
                                                   <input type="text" class="form-control" ng-model="cavMatch.diaryYear">
                                                </div>
                                                
                                            </div>
                                            
                                            <div class="form-group pull-in clearfix">
                                                <div class="col-sm-4">
                                                    <label class="control-label">Filing Type</label>
                                                    <select class="form-control" id="case_type" name="case_type" ng-model="cavMatch.filingType" ng-options="caseType.ct_label as caseType.ct_name for caseType in caseTypeList">
                                                        <option value="">Select Case Type</option>
                                                    </select>
                                                </div>
                                                <div class="col-sm-4">
                                                    <label class="control-label">Filing No</label>
                                                   <input type="text" class="form-control" ng-model="cavMatch.filingNo">
                                                </div>
                                                <div class="col-sm-4">
                                                    <label class="control-label">Filing Year</label>
                                                   <input type="text" class="form-control" ng-model="cavMatch.filingYear">
                                                </div>
                                                
                                            </div>
		
		<div class="form-group pull-in clearfix">
                  <div class="col-sm-3">
                    <div>
					 <label class=" control-label" for="file">Remarks <span class="text-danger"> * </span></label>
                     <textarea type="text"  class="form-control"  ng-model="cavMatch.remark" name="file" style= "width: 450%;height:200px"></textarea> 
                    <!--  <textarea class="form-control" ng-model="registerCase.remark" style="left: 50%;" ></textarea> -->
        
					</div>
				  </div>

            </div>
             <div class="form-group pull-in clearfix"  ng-repeat="row in cavMatch.advDeatils">
                                                <div class="col-sm-4">
                                                    <label class="control-label">Cav Adv Role</label>
                                                    <input type="text" class="form-control" ng-model="row.advRole">
                                                </div>
                                                <div class="col-sm-4">
                                                    <label class="control-label">Adv Name</label>
                                                   <input type="text" class="form-control" ng-model="row.advName">
                                                </div>
                                                <div class="col-sm-4">
                                                    <label class="control-label">Adv Mobile</label>
                                                   <input type="text" class="form-control" ng-model="row.advMobile">
                                                </div>
                                                
                                                <div class="col-sm-4">
                                                    <label class="control-label">Chamber/Address</label>
                                                   <input type="text" class="form-control" ng-model="row.advChamber">
                                                </div>
                                                
                                                 <div class="col-sm-12">
                                                  <button style=" margin-top: 10px;" class="btn btn-success" ng-click="addAdvocate()">Add More Advocate</button>
                                                </div>
                                            </div>
            
            

        	<!-- <button id="btnPrint" class="btn btn-success">Print</button> -->
        	<input type="submit" value="Submit" id="Submit" ng-click="sendMatchedToApi()" ng-disabled="!cavMatch.diaryNo || !cavMatch.diaryYear || !cavMatch.remark" data-loading-text="Loading..." class="btn btn-success" data-toggle="modal" />
		</div>
</div>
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
									<a class="accordion-toggle accordion-toggle-styled collapsed" data-toggle="collapse" data-parent="#accordion1" href="#collapsethirtyOne">
									    <i class="fa fa-plus-circle pull-right"></i> 
										Return To Council
									</a>
								</h3>
                    </div>
                    <div id="collapsethirtyOne" class="panel-collapse collapse in">
                        <div class="panel-body">
                            <div class="table-responsive">
                                <table id="data-table" class="table table-striped table-bordered">
                                    <thead>
                                        <tr>
                                            <th>Action</th>
                                        </tr>
                                    </thead>
                                    <tbody>
                                        <tr>
                                            <td> <button class="btn btn-success" data-toggle="modal" data-target="#returntocouncil" >Return Remark</button> </td>
                                        </tr>
                                    </tbody>
                                </table>
                            </div>
                        </div>
                        
                        	<div class="modal fade" id="returntocouncil" tabindex="-1" role="dialog" aria-labelledby="myModalLabel" aria-hidden="true">
						  		<div class="modal-dialog modal-lg" style="height:200px;">
							    	<div class="modal-content">
							      	<div class="modal-header">
							        	<button type="button" class="close" data-dismiss="modal" aria-label="Close"><span aria-hidden="true">&times;</span></button>
							        	<h4 class="modal-title" id="myModalLabel"><strong>Return to Council Remarks</strong></h4>
							      	</div>	     
						  			<div class="modal-body">

		<div class="panel-body">
		<div class="form-group pull-in clearfix">
                  <div class="col-sm-3">
                    <div>
					 <label class=" control-label" for="file">Remarks<span class="star">*</span></label>
                     <textarea type="text"  class="form-control"  ng-model="registerCase.remark" name="file" style= "width: 200%;height:100px"></textarea> 
                    <!--  <textarea class="form-control" ng-model="registerCase.remark" style="left: 50%;" ></textarea> -->
        
					</div>
				  </div>

            </div>

        	<!-- <button id="btnPrint" class="btn btn-success">Print</button> -->
        	<input type="submit" value="Submit" id="Submit" ng-click="returnToCouncil(registerCase)" ng-disabled="buttonDisabled" data-loading-text="Loading..." class="btn btn-success" data-toggle="modal" />
		</div>
</div>
							    	</div>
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
                        <div ng-show="impugnedAlreadyDataList.length!=0">
                        <h4 style="color:red;"> Impunged Order :- {{impugnedAlreadyDataList[0].lcCaseType.ct_name}} /{{impugnedAlreadyDataList[0].io_case_no}} / {{impugnedAlreadyDataList[0].io_case_year}} 
                        is already exists in case with diary no <span ng-repeat="row in impugnedAlreadyDataList"> {{row.diaryNo}} <span ng-if="$index <impugnedAlreadyDataList.length-1">and</span></span></h3></div>
                        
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
                          

                              
                                <table st-table="checkList" st-safe-src="masterdata"  id="data-table" class="table table-striped table-bordered">
                                    <thead>
                                        <tr>
                                            <th>No.</th>
                                            <th>Rejection Reason</th>
                                            <th>Select All Remarks
                                                <input id="{{row.c_id}}" type="checkbox" value="{{row.c_id}}" name="c_id" ng-click="checkAll()" ng-model="selectedAll" />
                                            </th>
                                            <th>Remark</th>
                                        </tr>
                                     
									<th colspan="4"><input st-search="name" placeholder="search for Rejection Reason " class="input-sm form-control" type="search"/></th>
								</tr>
                                    </thead>
                                    <tbody> 
                                        <tr ng-repeat="row in checkList" class="odd gradeX">
                                            <td>{{$index+1}}</td>
                                            <td>{{row.name}}</td>
	                                            <td>
	                                                <input type="checkbox" name="remark_id" id="remark_id" value={{row.c_id}} ng-click="checkedIndex(row)" ng-model="row.checkbox" />
	                                            </td>
                                            <td>
                                                                                              <!--   <input type="text" class="form-control" placeholder="remark" id="remark" name="remark" ng-model="row.c_remark" required> -->
                                                <textarea class="form-control" maxlength=100  ng-model="row.c_remark" rows="2"></textarea>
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
                                                <b>Case Diary Presented On  {{registerCase.caseFileStage.rcs_cr_date  | date:"dd/MM/yyyy"}} </b>
                                                 <!-- <button class="btn btn-success" data-toggle="modal" data-target="#returntocouncil" >Return Remark</button> -->   
                                                 </br>	
                                                 </br>	
                                             
                                                    
                                                    
                                                    <form class="form-inline">
  <div class="form-group">
   <label >Case Type <span class="text-danger"> * </span></label>
    <select class="form-control" id="case_type" name="case_type" ng-model="registerCase.caseType.ct_id" ng-options="caseType.ct_id as (caseType.ct_label+'-'+caseType.ct_name+'') for caseType in caseTypeList  | orderBy:'ct_label'">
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
                                           <!--  <div class="form-group pull-in clearfix">
                                                <div class="col-sm-4">
                                                    <label class="control-label">Caveator Counsel 1st</label>
                                                    <input type="text" class="form-control" ng-model="stampReporterData.srd_cav_adv1">
                                                </div>
                                                <div class="col-sm-4">
                                                    <label class="control-label">Caveator Counsel 2nd</label>
                                                    <input type="text" class="form-control" ng-model="stampReporterData.srd_cav_adv2">
                                                </div>
                                                <div class="col-sm-4">
                                                   <label class="control-label">Caveator Counsel 3rd</label>
                                                    <input type="text" class="form-control" ng-model="stampReporterData.srd_cav_adv3" ng-change="getAdvDetails(stampReporterData.srd_cav_adv3)">>
                                                </div>
                                            </div> -->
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
 
                                        
                                           <form ng-show="showCdDetailForm" name="petitioner" class="form-validation">
      <fieldset class="scheduler-border">
         <div class="col-sm-12" style="float:centre">
         
            <div class="panel panel-default" style="margin-left: 10px;  margin-bottom:10px">
               <div class="panel-heading font-bold">CRIME No REPORT</div>
               <div class="panel-body" style="padding: 2px; height:85px;">
`                 <!--  <div class="form-group pull-in clearfix">
                     <div class="col-sm-6"></div>
                  </div> -->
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
   </form>
   <!-- table for criminal detatai  -->  
   <div ng-show ="!showCdDetailForm" style="margin-left: 26px;  margin-bottom:10px ;margin-right:15px" class=" panel panel-default">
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
</div>
   
     <form  ng-show ="showStForm" name="petitioner" class="form-validation">
      <fieldset class="scheduler-border">
         <div class="col-sm-12" style="float:centre">
         
            <div class="panel panel-default" style="margin-left: 10px; margin-bottom:10px">
               <div class="panel-heading font-bold">ST No Report</div>
               <div class="panel-body" style="padding: 2px; height:85px ; ">
`                 <!--  <div class="form-group pull-in clearfix">
                     <div class="col-sm-6"></div>
                  </div> -->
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
   </form>
   <div ng-show ="!showStForm" style="margin-left: 26px;  margin-bottom:10px ;margin-right:15px" class=" panel panel-default">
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
</div>
</div>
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
						  			<%@ include file="../scrutiny/report.jsp"%>
							    	</div>
						  		</div>
							</div>
							
							 <%-- <div class="modal fade" id="cavApiReport" tabindex="-1" role="dialog" aria-labelledby="myModalLabel" aria-hidden="true">
						  		<div class="modal-dialog modal-lg" style="height:200px;">
							    	<div class="modal-content">
							      	<div class="modal-header">
							        	<button type="button" class="close" data-dismiss="modal" aria-label="Close"><span aria-hidden="true">&times;</span></button>
							        	<h4 class="modal-title" id="myModalLabel"><strong>Report </strong></h4>
							      	</div>	     
						  			<%@ include file=""%>
							    	</div>
						  		</div>
							</div> --%>
						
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
</div>
</div>


</body>
<link rel='stylesheet' href='${pageContext.request.contextPath}/assets/plugins/bootstrap/css/bootstrap.min.css'>
<link rel='stylesheet' href='${pageContext.request.contextPath}/css/select2.min.css'>

<script type="text/javascript" src="${pageContext.request.contextPath}/js/scripts/controllers/scrutinyViewController.js?v=2"></script>
<script type="text/javascript" src="${pageContext.request.contextPath}/js/select2.full.min.js"></script>
<script type="text/javascript" src="${pageContext.request.contextPath}/js/bootstrap/ui-bootstrap-tpls.0.11.2.js"></script>
<script type="text/javascript" src="${pageContext.request.contextPath}/js/angularJs/angular-tree-control.js"></script>
<script type="text/javascript" src="${pageContext.request.contextPath}/js/bootstrap/bootbox.min.js"></script>

<script type="text/javascript" src="${pageContext.request.contextPath}/assets/js/apps.min.js"></script>
<script type="text/javascript" src="${pageContext.request.contextPath}/js/angularJs/ng-file-upload.js"></script>
<script type="text/javascript" src="${pageContext.request.contextPath}/js/Smart-Table-master/dist/smart-table.js"></script>

<script>
    $(document).ready(function() {
        App.init();
        /* $('.js-example-basic-single').select2(); */
    });
</script>

</html>