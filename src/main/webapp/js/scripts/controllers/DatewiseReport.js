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


EDMSApp.controller('ReportController',['$scope','$http','Upload',function ($scope, $http,Upload) {
	  var urlBase="/adminpanel/";
	  $scope.stages=[];
	  $scope.search={};
	  $scope.reportTypes = [{ id: 1, name: 'Case' },{ id: 2, name: 'Application' },{ id: 3, name: 'Caveat' }];
	
	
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
	  
	  getStages();
	  function getStages(){
		  $http.get(urlBase+'master/getstages').success(function (data) {
		    		$scope.stages=data.modelList;		    	
		    	
		      }).
		      error(function(data, status, headers, config) {
		      	console.log("Error in getting tree data");
		      });
	  }
	  
		document.getElementById("btnPrint").onclick = function() 
		{
			
			var printContents = document.getElementById("report_table").innerHTML;
		    var popupWin = window.open('', '_blank', 'width=300,height=300');
		    popupWin.document.open();
		   // popupWin.document.write('<html><head><link rel="stylesheet" type="text/css" href="style.css" /></head><body onload="window.print()">' + printContents + '</body></html>');
		    
		    var style = "<style>";
	        style = style + "table, th, td {border: solid 1px #DDD; border-collapse: collapse;";
	        style = style + "padding: 2px 3px;text-align: left;}";
	        style = style + "</style>";
		    
	        popupWin.document.write('<html><head>');
	        //popupWin.document.write('<title></title>');
	        popupWin.document.write(style);        
	        popupWin.document.write('</head>');
	        popupWin.document.write('<body onload="window.print()">');
	        //popupWin.document.write('<h6 style="text-align: center;">Stamp Report </h6>');
	        popupWin.document.write(printContents);
	        popupWin.document.write('</body></html>');
	        
		    popupWin.document.close();
		}
	  
	  $scope.searchReportCount=function() 
	  {
		  
		  $http.post(urlBase+'reports/datewiseReport',$scope.search).success(function (data) {
		    	if(data.response=="TRUE")
		    		{
		    		$scope.report=data.dataList;
		    		
		    		}
		    	
		      }).
		      error(function(data, status, headers, config) {
		      	console.log("Error in getting tree data");
		      });
	  }	
	  
	  
	  $scope.searchAppReportCount=function() 
	  {
		  
		  $http.post(urlBase+'reports/datewiseAppsReport',$scope.search).success(function (data) {
		    	if(data.response=="TRUE")
		    		{
		    		$scope.report=data.dataList;
		    		
		    		}
		    	
		      }).
		      error(function(data, status, headers, config) {
		      	console.log("Error in getting tree data");
		      });
	  }	
	  
	  
	  $scope.caseNoGeneratedReport=function() 
	  {
		  
		  $http.post(urlBase+'reports/getCaseNoGeneationReport',$scope.search).success(function (data) {
		    	if(data.response=="TRUE")
		    		{
		    		$scope.caseReport=data.modelList;
		    		
		    		}
		    	
		      }).
		      error(function(data, status, headers, config) {
		      	console.log("Error in getting tree data");
		      });
	  }	
	  
	  
	  $scope.getSectionReport=function() 
	  {
		  
		  $http.post(urlBase+'reports/getSectionReport',$scope.search).success(function (data) {
		    	if(data.response=="TRUE")
		    		{
		    		$scope.caseDiaryReport=data.modelList;
		    		
		    		}
		    	
		      }).
		      error(function(data, status, headers, config) {
		      	console.log("Error in getting tree data");
		      });
	  }	
	  
	  $scope.searchReportCountLogin=function(data) 
	  {
		  
		  $http.post(urlBase+'reports/searchReportCountLogin',$scope.search).success(function (data) {
		    	if(data.response=="TRUE")
		    		{
		    		$scope.reportCount=data.dataList;
		    		console.log("eportCoun---"+$scope.reportCount);
		    		}
		    	
		      }).
		      error(function(data, status, headers, config) {
		      	console.log("Error in getting tree data");
		      });
	  }	  
	  
	  
	
	  
}]);