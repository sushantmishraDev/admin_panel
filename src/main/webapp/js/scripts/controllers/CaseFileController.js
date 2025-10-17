var EDMSApp = angular.module("EDMSApp", [ 'ngFileUpload', 'ngMask',
		'ui.bootstrap' ]);
EDMSApp.directive('loading', [ '$http', function($http) {
	return {
		restrict : 'A',
		link : function(scope, elm, attrs) {
			scope.isLoading = function() {
				return $http.pendingRequests.length > 0;
			};
			scope.$watch(scope.isLoading, function(v) {
				if (v) {
					elm.show();
				} else {
					elm.hide();
				}
			});
		}
	};
} ]);

EDMSApp
		.controller(
				'CaseFileController',
				[
						'$scope',
						'$http',
						'Upload',
						function($scope, $http, Upload) {
							var urlBase = "/adminpanel/";
							$scope.picFile = '';
							$scope.stages = [];
							$scope.search = {};
							$scope.registerFile = {};
							$scope.casefileDetails = {};
							$scope.caseDataView = {};
							$scope.currentDate=new Date().getFullYear();

							$scope.open1 = function($event, type) {
								$event.preventDefault();
								$event.stopPropagation();

								if (type == "stageDate1")
									$scope.stageDate1 = true;
							};

							$scope.toggleMax = function() {
								// $scope.minDate = $scope.minDate ? null : new
								// Date();
								$scope.maxDate = new Date();
							};

							$scope.toggleMax();

							$scope.open = function($event, type) {
								$event.preventDefault();
								$event.stopPropagation();

								if (type == "stageDate")
									$scope.stageDate = true;

							};

							$scope.dateOptions = {
								formatYear : 'yy',
								startingDay : 1
							};

							$scope.formats = [ 'dd-MMMM-yyyy', 'dd-mm-yyyy',
									'yyyy/MM/dd', 'dd-MM-yyyy', 'shortDate' ];
							$scope.format = $scope.formats[3];

							getStages();
							function getStages() {
								$http
										.get(urlBase + 'master/getstages')
										.success(function(data) {
											$scope.stages = data.modelList;

										})
										.error(
												function(data, status, headers,
														config) {
													console
															.log("Error in getting tree data");
												});
							}
							$scope.downloadCaseFiles = function() {
								window.open(urlBase + "casefile/downloadCSV",
										"_blank");
							}

							getApplicationTypes();

							function getApplicationTypes() {
								$http
										.get(
												urlBase
														+ 'application/getApplicationTypes')
										.success(
												function(data) {
													$scope.applicationTypeList = data.modelList;
												})
										.error(
												function(data, status, headers,
														config) {
													console
															.log("Error in getting ApplicationTypes data");
												});
							}

							$scope.reportedByStaff = function() {

								$http
										.post(
												urlBase
														+ 'casefile/getReportedList')
										.success(
												function(data) {
													if (data.response == "TRUE") {
														$scope.caseFileList = data.modelList;

													} else {
														$scope.caseFileList = []
													}
													$scope.stgid = $scope.caseFileList[0].caseStage.lk_id
													if ($scope.stgid == 1000042 || $scope.stgid == 1000043) {
														$scope.editcase = true;
													}

												})
										.error(
												function(data, status, headers,
														config) {
													console
															.log("Error in getting tree data");
												});
							}

							$scope.searchCaseFiles = function() {
								$scope.caseFileListprint = [];

								$scope.editcase = false;

								$http
										.post(
												urlBase
														+ 'casefile/getCaseFileList',
												$scope.search)
										.success(
												function(data) {
													if (data.response == "TRUE") {
														$scope.caseFileList = data.modelList;

													} else {
														$scope.caseFileList = []
													}
													$scope.stgid = $scope.caseFileList[0].caseStage.lk_id
													if ($scope.stgid == 1000042 || $scope.stgid == 1000043) {
														$scope.editcase = true;
													}

													if ($scope.search.diary_no != null) {
														getSessionTrackerDetail($scope.caseFileList[0].rcd_id);
														getUploadedCriminalDetail($scope.caseFileList[0].rcd_id);
													}

												})
										.error(
												function(data, status, headers,
														config) {
													console
															.log("Error in getting tree data");
												});
							}

							function getCaseFilesForPrintCaseFiles() {

								$http
										.post(
												urlBase
														+ 'casefile/getCaseFilesForPrintCaseFiles')
										.success(
												function(data) {
													if (data.response == "TRUE") {
														$scope.caseFileListprint = data.modelList;

													} else {
														$scope.caseFileListprint = []
													}
													/*
													 * $scope.stgid =
													 * $scope.caseFileListprint[0].caseStage.lk_id
													 * if($scope.stgid ==
													 * 1000042) {
													 * $scope.editcase = true; }
													 */

													if ($scope.search.diary_no != null) {
														getSessionTrackerDetail($scope.caseFileListprint[0].rcd_id);
														getUploadedCriminalDetail($scope.caseFileListprint[0].rcd_id);
													}

												})
										.error(
												function(data, status, headers,
														config) {
													console
															.log("Error in getting tree data");
												});
							}

							getCaseFilesForPrintCaseFiles();

							function getUploadedCriminalDetail(id) {
								console.log("get method calledddddd", id);
								$http
										.get(
												urlBase
														+ 'scrutiny/getUploadedCriminalDetail',
												{
													params : {
														'rcd_id' : id
													}
												})
										.success(
												function(data) {
													if (data.response == "TRUE") {
														if (data.modelList) {
															$scope.showCdDetailForm = false;
															$scope.uploadedCriminalDetailList = data.modelList;

														}
													} else {
														$scope.showCdDetailForm = true;
													}
													console
															.log(
																	"crd dataaaaaaaaaaaaaaaaaaaa",
																	$scope.uploadedCriminalDetailList);
												})
										.error(
												function(data, status, headers,
														config) {
													console
															.log("Error in getting tree data");
												});
							}
							;

							function getSessionTrackerDetail(id) {
								console.log("get method calledddddd", id);
								$http
										.get(
												urlBase
														+ 'scrutiny/getSessionTracker',
												{
													params : {
														'rcd_id' : id
													}
												})
										.success(
												function(data) {
													if (data.response == "TRUE") {
														if (data.modelList) {
															$scope.showStForm = false;
															$scope.uploadSessionTrackerData = data.modelList;

														}
													} else {
														$scope.showStForm = true;
													}
												})
										.error(
												function(data, status, headers,
														config) {
													console
															.log("Error in getting tree data");
												});
							}
							;

							$scope.showSt = function(selectedfile) {
								var response = $http
										.get(
												urlBase
														+ 'scrutiny/copySessionTracker',
												{
													params : {
														'pu_document_name' : selectedfile.stu_doc_name
													}
												});
								response.success(function(data, status,
										headers, config) {
									console.log(data);
									if (data.data != null) {
										window.open(urlBase + "/uploads/"
												+ data.data, '_blank');
									}
								});
								response.error(function(data, status, headers,
										config) {
									bootbox.alert("Error");
								});
							};

							$scope.showCd = function(selectedfile) {
								var response = $http
										.get(
												urlBase
														+ 'scrutiny/copyCriminalDetail',
												{
													params : {
														'pu_document_name' : selectedfile.cdu_doc_name
													}
												});
								response.success(function(data, status,
										headers, config) {
									console.log(data);
									if (data.data != null) {
										window.open(urlBase + "/uploads/"
												+ data.data, '_blank');
									}
								});
								response.error(function(data, status, headers,
										config) {
									bootbox.alert("Error");
								});
							};

							$scope.caseStageChange = function() {
								if ($scope.search.stageId == 1000042) {
									$scope.editcase = true;
								} else {
									$scope.editcase = false;
								}
							}

							$scope.getCaseDetails = function(casefile) {

								$scope.registerFile = angular.copy(casefile);
								$scope.registerFile.rcd_case_year=$scope.currentDate

							}
							
							$scope.getCaseNoYearCis = function(registerFile) {
								var response = $http.post(urlBase
										+ 'casefile/getCaseNoYearCis',
										registerFile);
								response
										.success(function(data, status,
												headers, config) {
											if (data.response == "TRUE") {
												$('#addCaseNo').modal('hide');
												alert("Case No Added Successfully!");
												$scope.search.stageId = 1000042;
												$http
														.post(
																urlBase
																		+ 'casefile/getCaseFileList',
																$scope.search)
														.success(
																function(data) {
																	if (data.response == "TRUE") {
																		$scope.caseFileList = data.modelList;
																	} else {
																		$scope.caseFileList = []
																	}
																})
														.error(
																function(
																		data,
																		status,
																		headers,
																		config) {
																	console
																			.log("Error in getting tree data");
																});
											} else if(data.response == "FALSE")
											{
												$('#addCaseNo').modal('hide');
												alert("Please Process In CIS");
											}
											else											{
												$('#addCaseNo').modal('hide');
												alert(" Case already Exist");
											}

										});
							}
							
							
							$scope.sendCaseToCis = function(registerFile) {
								var response = $http.post(urlBase
										+ 'casefile/sendCaseToCis',
										registerFile);
								response
										.success(function(data, status,
												headers, config) {
											if (data.response == "SUBMIT") {
												$('#addCaseNo').modal('hide');
												if(data.response == "SUBMIT"){
													alert("Case Detaiils send to CiS");
												}
												else{
												alert("Case Detaiils send to CiS");
												}
												$scope.search.stageId = 1000042;
												$http
														.post(
																urlBase
																		+ 'casefile/getCaseFileList',
																$scope.search)
														.success(
																function(data) {
																	if (data.response == "TRUE") {
																		$scope.caseFileList = data.modelList;
																	} else {
																		$scope.caseFileList = []
																	}
																})
														.error(
																function(
																		data,
																		status,
																		headers,
																		config) {
																	console
																			.log("Error in getting tree data");
																});
											} else {
												$('#addCaseNo').modal('hide');
												alert("Error in sending data");
											}

										});
							}

							$scope.addCaseNoYear = function(registerFile) {
								var response = $http.post(urlBase
										+ 'casefile/addCaseNoYear',
										registerFile);
								response
										.success(function(data, status,
												headers, config) {
											if (data.response == "TRUE") {
												$('#addCaseNo').modal('hide');
												alert("Case No Added Successfully!");
												$scope.search.stageId = 1000042;
												$http
														.post(
																urlBase
																		+ 'casefile/getCaseFileList',
																$scope.search)
														.success(
																function(data) {
																	if (data.response == "TRUE") {
																		$scope.caseFileList = data.modelList;
																	} else {
																		$scope.caseFileList = []
																	}
																})
														.error(
																function(
																		data,
																		status,
																		headers,
																		config) {
																	console
																			.log("Error in getting tree data");
																});
											} else {
												$('#addCaseNo').modal('hide');
												alert(" Case already Exist");
											}

										});
							}

							$scope.save = function() {
								var file = $scope.picFile;

								file.upload = Upload.upload({
									url : urlBase + 'casefile/upload',
									headers : {
										'optional-header' : 'header-value'
									},
									file : file,
								});

								file.upload
										.then(
												function(response) {
													if (response.data.response == "TRUE") {
														$scope.errorlist = null;
														alert(response.data.data);
														$("#uploadCSV").modal(
																"hide");
														// window.location.reload();
													} else {
														$scope.errorlist = response.data.dataMapList;
													}
												}, function(response) {

												}, function(evt) {
													// Math.min is to fix IE
													// which reports 200%
													// sometimes
													// file.progress =
													// Math.min(100,
													// parseInt(100.0 *
													// evt.loaded / evt.total));
												});

								file.upload.xhr(function(xhr) {
									// xhr.upload.addEventListener('abort',
									// function(){console.log('abort
									// complete')}, false);
								});
							}

							$scope.getReporting = function(casefile) {
								$http
										.get(
												urlBase
														+ 'scrutiny/getCaseHistory',
												{
													params : {
														'docId' : casefile.rcd_id
													}
												})
										.success(
												function(data, status, headers,
														config) {
													$scope.checkListHistory = data.modelList;
												}).error(
												function(data, status, headers,
														config) {
												});
							}
							
							$scope.getSmsLog = function(casefile) {
								$http
										.get(
												urlBase
														+ 'scrutiny/getSmsLog',
												{
													params : {
														'docId' : casefile.rcd_id
													}
												})
										.success(
												function(data, status, headers,
														config) {
													$scope.smsLog = data.modelList;
												}).error(
												function(data, status, headers,
														config) {
												});
							}
							$scope.getStages = function(casefile) {
								$scope.casefile = casefile;
								$http
										.get(
												urlBase
														+ 'casefile/getCaseStages',
												{
													params : {
														'docId' : casefile.rcd_id
													}
												})
										.success(
												function(data, status, headers,
														config) {
													var count = 0;
													for (var i = 0; i < data.modelList.length; i++) {

														if (data.modelList[i].lkStage.lk_id == 1000036
																&& count > 1) {
															data.modelList[i].lkStage.lk_longname = "RE-SUBMITTED";
															count++;
														} else {
															count++;
														}
													}
													$scope.caseHistory = data.modelList;

													/*
													 * angular.forEach(myArray,
													 * function(value, key) {
													 * var exists = false;
													 * angular.forEach(newArray,
													 * function(val2, key) {
													 * if(angular.equals(value.id,
													 * val2.id)){ exists = true };
													 * }); if(exists == false &&
													 * value.id != "") {
													 * newArray.push(value); }
													 * });
													 */
												}).error(
												function(data, status, headers,
														config) {
												});
							}

							$scope.showDocument = function(selectedfile) {
								var response = $http.get(urlBase
										+ 'casefile/copyFile', {
									params : {
										'rcd_id' : selectedfile.rcd_id
									}
								});
								response.success(function(data, status,
										headers, config) {
									console.log(data);
									if (data.response == "TRUE") {
										window.open(urlBase + "/uploads/"
												+ data.data, '_blank');
									} else if (data.response == "FALSE") {
										alert(data.data);
									}
								});
								response.error(function(data, status, headers,
										config) {
									bootbox.alert("Error");
								});
							};

							$scope.getReport = function(casefile) {
								

								  $scope.showCheckList =false; 
								$scope.registerFile=angular.copy(casefile);
								$http.get(urlBase+ 'scrutiny/getCaseCheckList', {
									params : {
										'docId' : casefile.rcd_id
									}
								}).success(function(data, status, headers, config) {	
									if(data.response == "TRUE"){
								          $scope.checkListHistoryForStamp = data.modelList;	  
								          console.log("getttttttttttttttttttt",$scope.checkListHistoryForStamp);
								          $scope.showCheckList =true;
									}
									else {
										 $scope.showCheckList =false;
									}
								}).error(function(data, status, headers, config) {
								});			
					  
								$scope.srd={};
								$scope.caveat ={};
						        $scope.courtFee=null;
							  	$http.get(urlBase+ 'casefile/getReport', {
										params : {
											'docId' : casefile.rcd_id
										}
									}).success(function(data) {	            
									          $scope.srd = data.srd;
									          $scope.caseStage=data.caseStage;
									          $scope.caveat = data.caveat;
									          $scope.courtFee=data.courtFee;
									}).error(function(data) {
									});	
							}

							$scope.getRegisterData = function(casefile) {
								$scope.registerCase = angular.copy(casefile);

							}

							$scope.returnToStamp = function(registerCase) {
								console.log("case detailssssssssssss",
										registerCase);
								rcd_id = registerCase.rcd_id;
								remark = registerCase.remark
								$('#returntocouncil').modal('hide');
								if (!remark) {
									alert("Field should not be empty");
									return false;

								} else {
										$http
												.get(
														urlBase
																+ 'scrutiny/getReturnToStamp',
														{
															params : {
																'rcd_id' : rcd_id,
																'remark' : remark
															}
														})
												.success(
														function(data, status,
																headers, config) {

															// alert("FILE
															// RETURN TO COUNCIL
															// ...");
															alert(data.data);
															if (data.response == "SUBMIT") {
																$scope.caseFileList = data.modelList;
															} else {
																$scope.caseFileList = []
															}
														})
												.error(
														function(data, status,
																headers, config) {
														});
									
								}

							}

							document.getElementById("btnPrint").onclick = function() {
								var printContents = document
										.getElementById("report_table").innerHTML;
								var popupWin = window.open('', '_blank',
										'width=300,height=300');
								popupWin.document.open();

								var style = "<style>";
								style = style
										+ "table, th, td {border: solid 1px #DDD; border-collapse: collapse;";
								style = style
										+ "padding: 2px 3px;text-align: left;}";
								style = style + "</style>";

								popupWin.document.write('<html><head>');
								// popupWin.document.write('<title></title>');
								popupWin.document.write(style);
								popupWin.document.write('</head>');
								popupWin.document
										.write('<body onload="window.print()">');
								// popupWin.document.write('<h6
								// style="text-align: center;">Stamp Report
								// </h6>');
								popupWin.document.write(printContents);
								popupWin.document.write('</body></html>');

								popupWin.document.close();
							}

							/*
							 * function printElement(elem, append, delimiter) {
							 * var domClone = elem.cloneNode(true); var
							 * $printSection =
							 * document.getElementById("printSection");
							 * 
							 * if (!$printSection) { var $printSection =
							 * document.createElement("div"); $printSection.id =
							 * "printSection";
							 * document.body.appendChild($printSection); }
							 * 
							 * if (append !== true) { $printSection.innerHTML =
							 * ""; }
							 * 
							 * else if (append === true) { if (typeof(delimiter)
							 * === "string") { $printSection.innerHTML +=
							 * delimiter; } else if (typeof(delimiter) ===
							 * "object") { $printSection.appendChlid(delimiter); } }
							 * 
							 * $printSection.appendChild(domClone); }
							 */

							$scope.caseHide = true;
							$scope.caseshow = false;
							$scope.searchbyCC = true;
							$scope.hideOther = function() {

								$scope.caseHide = false;
								$scope.caseshow = true;
								$scope.searchbyCC = false;

							}

							getCaseTypes();

							function getCaseTypes() {
								$http
										.get(urlBase + 'casefile/getCaseTypes')
										.success(
												function(data) {
													$scope.caseTypeList = data.modelList;

												})
										.error(
												function(data, status, headers,
														config) {
													console
															.log("Error in getting tree data");
												});
							}
							;

							$scope.registerCase = {}
							$scope.caseDataView = function(casefile) {
								$scope.registerCase = angular.copy(casefile);
								window.open(urlBase + "dataview/previewList/"
										+ $scope.registerCase.rcd_id, '_blank');
							}

						} ]);