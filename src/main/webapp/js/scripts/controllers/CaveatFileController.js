var EDMSApp = angular.module("EDMSApp", ['ngFileUpload','ngMask','ui.bootstrap']);
EDMSApp.directive('loading', ['$http', function ($http) {
    return {
        restrict: 'A',
        link: function (scope, elm, attrs) {
            scope.isLoading = function () {
                return $http.pendingRequests.length > 0;
            };
            scope.$watch(scope.isLoading, function (v) {
                if (v) {
                    elm.show();
                } else {
                    elm.hide();
                }
            });
        }
    };
}]);



EDMSApp.controller('CaveatController',['$scope','$http','Upload',function ($scope, $http,Upload ) {
	  var urlBase="/adminpanel/";
	  $scope.search={};
	  $scope.toggleMax = function() {
		    //$scope.minDate = $scope.minDate ? null : new Date();
			$scope.maxDate = new Date();
		};
		$scope.toggleMax();
		
		$scope.open = function($event,type) {
		    $event.preventDefault();
		    $event.stopPropagation();
		    
		    if(type=="stageDate")
		    	$scope.stageDate= true;
		    
		};
		
		$scope.dateOptions = {
		    formatYear: 'yy',
		    startingDay: 1		    
		};
		
		$scope.formats = ['dd-MMMM-yyyy','dd-mm-yyyy', 'yyyy/MM/dd', 'dd-MM-yyyy', 'shortDate'];
		$scope.format = $scope.formats[3];
	  
	  getStages();
	  function getStages(){
		  $http.get(urlBase+'master/getstages').success(function (data) {
		    		$scope.stages=data.modelList;		    	
		    	
		      }).
		      error(function(data, status, headers, config) {
		      	console.log("Error in getting tree data");
		      });
	  }	  
	  $scope.downloadCaseFiles=function(){
		  window.open(urlBase+"caveat/downloadCSV","_blank");
	  }
	  
	  $scope.searchCaveatFiles=function() 
	  {
		  $http.post(urlBase+'caveat/getCaveatList',$scope.search).success(function (data) {
		    	if(data.response=="TRUE")
		    		$scope.caveatFileList=data.modelList;
		    	else
		    		$scope.caveatFileList=[];
		    		
		      }).
		      error(function(data, status, headers, config) {
		      	console.log("Error in getting tree data");
		      });
	  }	  
	  $scope.save=function() 
		{
			  var file=$scope.picFile;
			  
			    file.upload = Upload.upload({
			      url: urlBase + 'caveat/upload',
			      headers: {
			    	  'optional-header': 'header-value'
			        },
	    		   file:file,
			    });

			    file.upload.then(function (response) {
			        if(response.data.response=="TRUE"){
			        	$scope.errorlist =null;
			        	alert(response.data.data);
			        	$("#uploadCSV").modal("hide");
			        	//window.location.reload();
			        }else{
			        	$scope.errorlist = response.data.dataMapList;
			        }
			      }, function (response) {
			        
			      }, function (evt) {
			        // Math.min is to fix IE which reports 200% sometimes
			        //file.progress = Math.min(100, parseInt(100.0 * evt.loaded / evt.total));
			      });

			      file.upload.xhr(function (xhr) {
			        // xhr.upload.addEventListener('abort', function(){console.log('abort complete')}, false);
			      });
			}
	  $scope.getReporting=function(caveat){
		  	$http.get(urlBase+ 'scrutiny/getCaveatHistory', {
					params : {
						'docId' : caveat.cav_id
					}
				}).success(function(data, status, headers, config) {	            
				          $scope.checkListHistory = data.modelList;	            
				}).error(function(data, status, headers, config) {
				});			
	  }
	  $scope.getStages=function(caveat){
		  $scope.caveat=caveat;
		  	$http.get(urlBase+ 'caveat/getCaveatStages', {
					params : {
						'docId' : caveat.cav_id
					}
				}).success(function(data, status, headers, config) {	            
				          $scope.caveatHistory = data.modelList;	            
				}).error(function(data, status, headers, config) {
				});			
	  }
	  $scope.showDocument=function(selectedfile){
			var response = $http.get(urlBase+'caveat/copyCaveatFile',{params: {'cav_id': selectedfile.cav_id}});
			response.success(function(data, status, headers, config) {		
				console.log(data);
				if(data.response == "TRUE")
				{
					window.open(urlBase+"/uploads/"+data.data,'_blank');
				}
				else if(data.response == "FALSE")
				{
					alert(data.data);
				}
			});
			response.error(function(data, status, headers, config) {
				bootbox.alert("Error");
			});
		};
		
		
		 $scope.printCaveatFile=function(selectedfile){
				var response = $http.get(urlBase+'caveat/printCaveatFile',{params: {'cav_id': selectedfile.cav_id}});
				response.success(function(data, status, headers, config) {		
					console.log(data);
					if(data.response == "TRUE")
					{
						window.open(urlBase+"/uploads/"+data.data,'_blank');
					}
					else if(data.response == "FALSE")
					{
						alert(data.data);
					}
				});
				response.error(function(data, status, headers, config) {
					bootbox.alert("Error");
				});
			};
		
		$scope.caseHide=true;
		$scope.caseshow=false;
		$scope.searchbyCC=true;
				$scope.hideOther=function(){
					
						$scope.caseHide=false;
						$scope.caseshow=true;
						$scope.searchbyCC=false;
					
				}
				getCaseTypes();
				
				 function getCaseTypes()
				 {
						$http.get(urlBase+'casefile/getCaseTypes').
				        success(function (data) {
				        	$scope.caseTypeList=data.modelList;
				        	
				        }).
				        error(function(data, status, headers, config) {
				        	console.log("Error in getting tree data");
				        });
					};
					
					$scope.registerCaveat ={}
					$scope.caveatDataView=function(caveat){
						$scope.registerCaveat=angular.copy(caveat);
						window.open(urlBase+"caveatDataView/previewList/"+$scope.registerCaveat.cav_id,'_blank');
						}
}]);