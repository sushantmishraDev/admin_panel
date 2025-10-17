var EDMSApp = angular.module('EDMSApp', [ 'ngFileUpload', 'ngMask',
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

EDMSApp.controller('ApplicationController', [
		'$scope',
		'$http',
		'Upload',
		function($scope, $http, Upload) {
			var urlBase = "/adminpanel/";
			$scope.search = {};
			$scope.application = {};
			$scope.entity={};
			
			getApplications();

			$scope.open1 = function($event, type) {
				$event.preventDefault();
				$event.stopPropagation();

				if (type == "stageDate1")
					$scope.stageDate1 = true;
			};

			$scope.toggleMax = function() {
				// $scope.minDate = $scope.minDate ? null : new Date();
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

			$scope.formats = [ 'dd-MMMM-yyyy', 'dd-mm-yyyy', 'yyyy/MM/dd',
					'dd-MM-yyyy', 'shortDate' ];
			$scope.format = $scope.formats[3];

			getStages();
			function getStages() {
				$http.get(urlBase + 'master/getstages').success(function(data) {

					
					$scope.stages = data.modelList;

				}).error(function(data, status, headers, config) {
					console.log("Error in getting tree data");
				});
			}
			$scope.downloadCaseFiles = function() {
				window.open(urlBase + "application/downloadCSV", "_blank");
			}
			
			
			
			$scope.sendCaseToCis = function(registerFile) {
				var response = $http.post(urlBase
						+ 'application/sendAppToCis',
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
														+ 'application/getApplicationList',
												$scope.search)
										.success(
												function(data) {
													if (data.response == "TRUE") {
														$scope.applicationList = data.modelList;
													} else {
														$scope.applicationList = []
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
			
			
			$scope.getCaseDetails = function(casefile) {

				$scope.registerFile = angular.copy(casefile);
				$scope.registerFile.rcd_case_year=$scope.currentDate

			}
			
			$scope.getCaseNoYearCis = function(registerFile) {
				var response = $http.post(urlBase
						+ 'application/getAppNoYearCis',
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
														+ 'application/getApplicationList',
												$scope.search)
										.success(
												function(data) {
													if (data.response == "TRUE") {
														$scope.applicationList = data.modelList;
													} else {
														$scope.applicationList = []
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
							} else if(data.response == "False")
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

			
			

			$scope.searchApplications = function() {
				$http.post(urlBase + 'application/getApplicationList',
						$scope.search).success(function(data) {
					if (data.response == "TRUE"){
						$scope.applicationList = data.modelList;
					console.log($scope.applicationList);
						}
					else
						$scope.applicationList = [];

					$scope.stgid = $scope.search.stageId
					if($scope.stgid==undefined)
						{
						$scope.stgid =$scope.applicationList[0].ap_stage_lid;
						}
					
					$scope.editapp = true;
					$scope.backapp = true;
					// $scope.appcsv= false;
					if ($scope.stgid == 1000043 || $scope.stgid == 1000036 || $scope.stgid == 1000059) {
						$scope.editapp = false;
						$scope.backapp = false;
					}
					if ($scope.stgid == 1000041) {
						$scope.editapp = false;

					}
					if ($scope.stgid == 1000059) {
						$scope.backapp = true;

					}
					
					
					

				}).error(function(data, status, headers, config) {
					console.log("Error in getting tree data");
				});
			}
			$scope.save = function() {
				var file = $scope.picFile;

				file.upload = Upload.upload({
					url : urlBase + 'application/upload',
					headers : {
						'optional-header' : 'header-value'
					},
					file : file,
				});

				file.upload.then(function(response) {
					if (response.data.response == "TRUE") {
						$scope.errorlist = null;
						alert(response.data.data);
						$("#uploadCSV").modal("hide");
						// window.location.reload();
					} else {
						$scope.errorlist = response.data.dataMapList;
					}
				}, function(response) {

				}, function(evt) {
					// Math.min is to fix IE which reports 200% sometimes
					// file.progress = Math.min(100, parseInt(100.0 * evt.loaded
					// / evt.total));
				});

				file.upload.xhr(function(xhr) {
					// xhr.upload.addEventListener('abort',
					// function(){console.log('abort complete')}, false);
				});
			}
			
			 $scope.getAppFilesForPrintCaseFiles= function () 
			  {
				  
				  $http.post(urlBase+'application/getApplicationPrintListLoad').success(function (data) {
				    	if(data.response=="TRUE")
				    		{
				    		$scope.applicationList=data.modelList;
				    		
				    		}
				    	else
				    		{
				    		$scope.applicationList=[]
				    		}
				    	/*$scope.stgid = $scope.caseFileListprint[0].caseStage.lk_id
				    	if($scope.stgid == 1000042)
				    		{
				    		$scope.editcase = true;
				    		}*/
				    	
				    	
				    	
				      }).
				      error(function(data, status, headers, config) {
				      	console.log("Error in getting tree data");
				      });
			  }
			
			$scope.getApplDetails = function(application) {

				$scope.application = angular.copy(application);
				$scope.application.ap_year=new Date().getFullYear();
				$scope.subapplications=$scope.application.subApplication;
				
				for(var i =0 ; i< $scope.subapplications.length ; i++ ){
					$scope.subapplications[i].sb_ap_year=new Date().getFullYear();
				}
				console.log($scope.subapplications);

			};
			
			
			
			$scope.BackApplication = function(application) {

				$scope.application = angular.copy(application);
				var response = $http.post(urlBase + 'scrutiny/BackApplication',
						$scope.application);
				response.success(function(data, status, headers, config) {
					if (data.response == "TRUE") {
						alert("Appication Back Successfully!");
						window.location.href = urlBase
								+ "scrutiny/manageApplication";
					}
				});

			};

			/*
			 * $scope.addApplicationNo=function(application) {
			 * $scope.application = angular.copy(application);
			 * $scope.application=application;
			 * 
			 * 
			 * var
			 * response=$http.post(urlBase+'scrutiny/addApplicationNo',$scope.application);
			 * response.success(function(data,status,headers,config){
			 * if(data.response=="TRUE") { $scope.errorlist =null;
			 * 
			 * $('#addApplNo').modal('hide'); alert("Appication No added
			 * Successfully!");
			 * window.location.href=urlBase+"scrutiny/manageApplication"; } else {
			 * $scope.errorlist = response.data.dataMapList;
			 * $('.form-group').removeClass('has-error');
			 * 
			 * //getMasterdata(); }
			 * 
			 * 
			 * }); response.error(function(data, status, headers, config) {
			 * alert( "Error"); }); };
			 */

			$scope.btDisabled=false;
			
			$scope.addApplicationNo = function(application, otherApp) {
				$scope.entity = {
					'application' : application,
					'otherAppNos' : otherApp
				};
				
				$scope.btDisabled=true;
				console.log($scope.entity);
				$scope.validSubApp=true;
				for(var i=0;i<$scope.entity.otherAppNos.length;i++) 
				{
					if($scope.entity.otherAppNos[i].sb_ap_no!=null && $scope.entity.otherAppNos[i].sb_ap_year!=null && $scope.entity.otherAppNos[i].sb_ap_at_mid!=null ){
						console.log("appp no--"+$scope.entity.otherAppNos[i].sb_ap_no);
						console.log("app year---"+$scope.entity.otherAppNos[i].sb_ap_year);
					}
					else {
							$scope.validSubApp=false;
							break;
					}
				}
				if($scope.validSubApp==true)
				{
					var response = $http.post(urlBase + 'scrutiny/addApplicationNo', application);
					response.success(function(data, status, headers, config) {
						if (data.response == "TRUE") {
							$scope.errorlist = null;
							$('#addApplNo').modal('hide');
							alert("Appication No added Successfully!");
							window.location.href = urlBase+ "scrutiny/manageApplication";
						} else {
							$scope.errorlist = response.data.dataMapList;
							$('.form-group').removeClass('has-error');

							// getMasterdata();
						}

					});
					response.error(function(data, status, headers, config) {
						alert("Error");
					});
				}
				else
					{
					alert("Please Enter Applicaton Type/No./year");
					}
				
				
				
			};

			$scope.getReporting = function(application) {

				$http.get(urlBase + 'scrutiny/getApplicationHistory', {
					params : {
						'docId' : application.ap_id
					}
				}).success(function(data, status, headers, config) {
					$scope.checkListHistory = data.modelList;
				}).error(function(data, status, headers, config) {
				});
			}
			
			$scope.getCaseReportByApp=function(application){
				//$scope.registerFile=angular.copy(casefile);
				$scope.srd={};
			  	$http.get(urlBase+ 'casefile/getCaseReportByApplication', {
						params : {
							'docId' : application.ap_id
							
						}
					}).success(function(data) {	            
					          $scope.srd = data.srd;
					         
					}).error(function(data) {
					});			
		  }
			
			
			$scope.getStampReportPrint=function()
			/*document.getElementById("btnPrintReport").onclick = function()*/ 
			{
				var printContents = document.getElementById("report_table").innerHTML;
			    var popupWin = window.open('', '_blank', 'width=300,height=300');
			    popupWin.document.open();
			   /* popupWin.document.write('<html><head><link rel="stylesheet" type="text/css" href="style.css" /></head><body onload="window.print()">' + printContents + '</body></html>');*/
			    
			    var style = "<style>";
		        style = style + "table, th, td {border: solid 1px #DDD; border-collapse: collapse;";
		        style = style + "padding: 2px 3px;text-align: left;}";
		        style = style + "</style>";
			    
		        popupWin.document.write('<html><head>');
		       // popupWin.document.write('<title>ReStamp Report</title>');
		        popupWin.document.write(style);        
		        popupWin.document.write('</head>');
		        popupWin.document.write('<body onload="window.print()">');
		        popupWin.document.write(printContents);
		        popupWin.document.write('</body></html>');
			    
			    
			    popupWin.document.close();
			}

			
			$scope.getStages = function(application) {
				$scope.application = application;
				$http.get(urlBase + 'application/getApplicationStages', {
					params : {
						'docId' : application.ap_id
					}
				}).success(function(data, status, headers, config) {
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
					$scope.applicationHistory = data.modelList;
				}).error(function(data, status, headers, config) {
				});
			}

			$scope.showDocument = function(selectedfile) {
				var response = $http.get(urlBase
						+ 'application/copyApplicationFile', {
					params : {
						'ap_id' : selectedfile.ap_id
					}
				});
				response.success(function(data, status, headers, config) {
					console.log(data);
					if (data.response == "TRUE") {
						window
								.open(urlBase + "/uploads/" + data.data,
										'_blank');
					} else if (data.response == "FALSE") {
						alert(data.data);
					}
				});
				response.error(function(data, status, headers, config) {
					bootbox.alert("Error");
				});
			};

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
				$http.get(urlBase + 'casefile/getCaseTypes').success(
						function(data) {
							$scope.caseTypeList = data.modelList;

						}).error(function(data, status, headers, config) {
					console.log("Error in getting tree data");
				});
			}
			;
			
			
			$scope.subapplications = [ {
				'sb_ap_rec_status':1
			} ];

			$scope.addNewColumn = function() {
				$scope.counter++;

				var newItemNo = $scope.subapplications.length + 1;
				$scope.subapplications.push({
					'sb_ap_mid' : $scope.application.ap_id,
					'sb_ap_year' : new Date().getFullYear(),
					'sb_ap_rec_status':1
				});

			};

			$scope.removeFlag = false;
			$scope.removeColumn = function(index) {
				$scope.counter--;

				console.log($scope.subapplications);
				if (index != 0 || index==0) {
					
					$scope.sb_ap_id = $scope.subapplications[index].sb_ap_id;
					 $http({method : 'DELETE',url : urlBase + 'scrutiny/deleteSubApplication/' + $scope.sb_ap_id + '/'
						}).success(function(data) {
							   if(data.response=="TRUE")
							   {
								   console.log($scope.data);
							   }
						});						
					$scope.subapplications.splice(index, 1);
					$scope.addFieldFlag = false;
				}
				else{
					$scope.sb_ap_id = $scope.subapplications[index].sb_ap_id;
					$scope.subapplications.splice(index, 1);
					$scope.addFieldFlag = false;
				}
				console.log(index);
				$scope.removeFlag = true;
			};

			$scope.addMoreField = function(index) {
				console.log($scope.subapplications);
				$scope.counter++;
				$scope.addFieldFlag = true;

			}

			function getApplications() {
				$http.get(urlBase + 'master/getapplications').success(
						function(data) {
							$scope.applications = data.modelList;

						}).error(function(data, status, headers, config) {
					console.log("Error in getting indexfields");
				});
			}

		} ]);