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


EDMSApp.controller('CaseReallocateController',['$scope','$http','Upload',function ($scope, $http,Upload) {
	  var urlBase="/adminpanel/";
	  $scope.stages=[];
	  $scope.search={};
	  $scope.reportTypes = [{ id: 1, name: 'Supervisor' },{ id: 2, name: 'Stamp Reporter' },{ id: 3, name: 'Diary' }];
	
	
		$scope.open1 = function($event,type) {
		    $event.preventDefault();
		    $event.stopPropagation();
		    
		    if(type=="stageDate1")
		    	$scope.stageDate1= true;
		};
		
		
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
	  
		getReporter();
	  function getReporter(){
		  $http.get(urlBase+'/user/getReporterBySectionAdmin').success(function (data) {
		    		$scope.reporter=data;		    	
		    	
		      }).
		      error(function(data, status, headers, config) {
		      	console.log("Error in getting tree data");
		      });
	  }
	  
	  getSupervisor();
	  function getSupervisor(){
		  $http.get(urlBase+'/user/getSupervisorBySectionAdmin').success(function (data) {
		    		$scope.supervisor=data;		    	
		    	
		      }).
		      error(function(data, status, headers, config) {
		      	console.log("Error in getting tree data");
		      });
	  }
	  
	  $scope.searchReportCount=function() 
	  {
		  
		  $http.post(urlBase+'reports/getRegCases',$scope.search).success(function (data) {
		    	if(data.response=="TRUE")
		    		{
		    		$scope.reportCount=data.modelList;
		    		console.log("eportCoun---"+$scope.reportCount);
		    		}
		    	
		      }).
		      error(function(data, status, headers, config) {
		      	console.log("Error in getting tree data");
		      });
	  }	 
	  
	  $scope.searchApp=function() 
	  {
		  
		  $http.post(urlBase+'reports/getApp',$scope.search).success(function (data) {
		    	if(data.response=="TRUE")
		    		{
		    		$scope.appData=data.modelData;
		    		console.log("eportCoun---"+$scope.reportCount);
		    		}
		    	
		      }).
		      error(function(data, status, headers, config) {
		      	console.log("Error in getting tree data");
		      });
	  }	
	  
	  $scope.assignTo=function(row) 
	  {
		  if(row.rcd_remark.length < 21){
			  alert("Please Enter Remark More Than 20 Char");
		  }
		  else{
		  $http.post(urlBase+'reports/setAssignTo',row).success(function (data) {
		    	if(data.response=="TRUE")
		    		{
		    		alert("Diary Assigned");
		    		$scope.record=data.data;
		    		//$scope.reportCount=data.modelList;
		    		//$scope.reportCount.splice($scope.reportCount.indexOf($scope.record),1);
		    		
		    		for(var i=0; i < $scope.reportCount.length; i++) {
		    			   if($scope.reportCount[i].rcd_diary_no == $scope.record.rcd_diary_no)
		    			   {
		    				   $scope.reportCount.splice(i,1);
		    			   }
		    			}
		    		
		    		
		    		console.log("eportCoun---"+$scope.reportCount);
		    		}
		    	
		      }).
		      error(function(data, status, headers, config) {
		      	console.log("Error in getting tree data");
		      });
		  }
	  }	
	  
	  
	  $scope.assignAppTo=function(row) 
	  {
		  if(row.ap_remark.length < 21){
			  alert("Please Enter Remark More Than 20 Char");
		  }
		  else{
		  $http.post(urlBase+'reports/setAssignAppTo',row).success(function (data) {
		    	if(data.response=="TRUE")
		    		{
		    		alert("Diary Assigned");
		    		$scope.record=data.data;
		    		//$scope.reportCount=data.modelList;
		    		//$scope.reportCount.splice($scope.reportCount.indexOf($scope.record),1);
		    		
		    		/*for(var i=0; i < $scope.reportCount.length; i++) {
		    			   if($scope.reportCount[i].rcd_diary_no == $scope.record.rcd_diary_no)
		    			   {
		    				   $scope.reportCount.splice(i,1);
		    			   }
		    			}*/
		    		
		    		
		    		console.log("eportCoun---"+$scope.reportCount);
		    		}
		    	
		      }).
		      error(function(data, status, headers, config) {
		      	console.log("Error in getting tree data");
		      });
		  }
	  }	
	
	  
}]);