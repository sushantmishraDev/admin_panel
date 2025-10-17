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
	  $scope.reportTypes = [{ id: 1, name: 'Case' },{ id: 2, name: 'Application' },{ id: 3, name: 'Caveat' },{ id: 4, name: 'Case Monthwise' },{ id: 5, name: 'Daily Work Report' },{id: 6, name :'Work Report Period'}];
	  
	  $scope.userReportTypes = [{ id: 1, name: 'Section Admin' },{ id: 2, name: 'Supervisor' },{ id: 3, name: 'Stamp Reporter' }];
	
	  $scope.monthList = [
		    { Value: 1, Text: 'Jan' },
		    { Value: 2, Text: 'Feb' },
		    { Value: 3, Text: 'Mar' },
		    { Value: 4, Text: 'Apr' },
		    { Value: 5, Text: 'May' },
		    { Value: 6, Text: 'June' },
		    { Value: 7, Text: 'July' },
		    { Value: 8, Text: 'Aug' },
		    { Value: 9, Text: 'Sep' },
		    { Value: 10, Text: 'Oct' },
		    { Value: 11, Text: 'Nov' },
		    { Value: 12, Text: 'Dec' }
		];
	
		$scope.open1 = function($event,type) {
		    $event.preventDefault();
		    $event.stopPropagation();
		    
		    if(type=="stageDate1")
		    	$scope.stageDate1= true;
		};
		
		
		var year = new Date().getFullYear();
		var range = [];

		for (var i = -7; i < 7; i++) {
		    range.push({
		      label: year + i,
		      value: year + i,
		    });
		}

		$scope.years = range;
		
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
		$scope.format1 = $scope.formats[3];
	  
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
		  
		  $http.post(urlBase+'reports/searchReportCount',$scope.search).success(function (data) {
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
	  
	  $scope.total2=0;
	  $scope.total3=0;
	  $scope.total4=0;
	  $scope.userReportCount=function() 
	  {
		  
		  $http.post(urlBase+'reports/userReportCount',$scope.search).success(function (data) {
		    	if(data.response=="TRUE")
		    		{
		    		
		    		$scope.reportCount=data.modelList;
		    		angular.forEach($scope.reportCount, function(report){
		    			$scope.total2=$scope.total2+report[2];
			    		if($scope.search.typeId==2){
			    			$scope.total3=$scope.total3+report[3];
			    			$scope.total4=$scope.total4+report[4];
			    		}
			    		if($scope.search.typeId==3){
			    			$scope.total3=$scope.total3+report[3];
			    		}
		    		   });
		    		
		    		console.log("eportCoun---"+$scope.reportCount);
		    		}
		    	
		      }).
		      error(function(data, status, headers, config) {
		      	console.log("Error in getting tree data");
		      });
	  }	 
	  
	 
	  
}]);