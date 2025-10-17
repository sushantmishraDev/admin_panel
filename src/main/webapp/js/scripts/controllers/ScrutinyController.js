var EDMSApp = angular.module('EDMSApp', []);
EDMSApp.directive('loading', ['$http', function ($http) {
    return {
        restrict: 'A',
        link: function (scope, elm, attrs) {
            scope.isLoading = function () {
                return $http.pendingRequests.length > 0;;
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





EDMSApp.controller('ScrutinyCtrl',['$scope','$http','$filter',function ($scope, $http,$filter) {
 
 
	var urlBase="/adminpanel/";
	$scope.id="";
	$scope.caveatdetails ={};
	
 $scope.reportingUser=null;
 
 function getDimensionsByFind(id){
	  return $scope.newAssign.find(x => x[6] === id);
	}
 
 function getDimensionsByFind2(id){
	  return $scope.newDraftList.find(x => x[6] === id);
	}
     
     $scope.assign_file=function(id,reportingUser) {
    	 if(reportingUser!=null){
    	 $scope.entity={'rcd_assign_to':reportingUser,'rcd_id':id};
    	 console.log(getDimensionsByFind(id))
    	 
    	 
    	 
    	 var response = $http.post(urlBase+ 'scrutiny/assign_case_file',$scope.entity);
    	 response.success(function(data, status, headers, config) {
				//;
				//$scope.buttonDisabled = false;
			
					//$scope.buttonDisabled = false;
    		 var item=getDimensionsByFind(id);
        	 
        	 var index = $scope.newAssign.indexOf(item);
        	  $scope.newAssign.splice(index, 1); 
        	  
        	  var item2=getDimensionsByFind2(id);
        	  var index2 = $scope.newDraftList.indexOf(item2);
        	  $scope.newDraftList.splice(index2, 1); 
					alert(data.data);
					//window.location.href=urlBase+"scrutiny/casesAssignment";	
			});
			response.error(function(data, status, headers, config) {
				$scope.buttonDisabled = false;
				alert("Error");
			});
    	 }
    	 else {
    		 alert("please select user");
    	 }
     };
	
     $scope.getDefectObjectionList=function(){
   		$http.get(urlBase+'scrutiny/getDefectObjectionList').success(function (data) {
     	$scope.count=data.data;
       	$scope.draftList=data.modelList;
       	
     	  
       }).
       error(function(data, status, headers, config) {
         	console.log("Error in getting tree data");
         });
   	};
   	
   	

	
  	$scope.getCaseList=function(){
  		$http.get(urlBase+'scrutiny/getCaseList').success(function (data) {
    	$scope.count=data.data;
      	$scope.draftList=data.modelList;
      	
    	  
      }).
      error(function(data, status, headers, config) {
      	console.log("Error in getting tree data");
      });
	};
	$scope.getDefectiveCaseList=function(){
  		$http.get(urlBase+'scrutiny/getDefectiveCaseList').success(function (data) {
    	$scope.count=data.data;
      	$scope.draftList=data.modelList;
      	
    	  
      }).
      error(function(data, status, headers, config) {
      	console.log("Error in getting tree data");
      });
	};
	
	$scope.getReturnCaseList=function(){
  		$http.get(urlBase+'scrutiny/getReturnCaseList').success(function (data) {
    	$scope.count=data.data;
      	$scope.draftList=data.modelList;
      	
    	  
      }).
      error(function(data, status, headers, config) {
      	console.log("Error in getting tree data");
      });
	};
	$scope.getSupervisorCaseList=function(){
  		$http.get(urlBase+'scrutiny/getSupervisorCaseList').success(function (data) {
    	$scope.count=data.data;
      	$scope.draftList=data.modelList;
      	//$scope.failedSubjects = $filter('filter')($scope.draftList, {'7':'!null'});
      	
    	$scope.newAssign = $scope.draftList.filter(e => e[7] ==null);
      	
      	$scope.newDraftList = $scope.draftList.filter(e => e[7] !=null);
      	getUserList();
    	  
      }).
      error(function(data, status, headers, config) {
      	console.log("Error in getting tree data");
      });
	};
    function getUserList(){
	  	$http.get(urlBase+'user/getUserBySupervisor').success(function (data) {
   	//$scope.count=data.data;
     	$scope.userList=data;
     }).
     error(function(data, status, headers, config) {
     	console.log("Error in getting tree data");
     });
	};
  	$scope.previewCaseDetails=function(id){
		window.open(urlBase+"scrutiny/case/"+id,"_self");
	}
  	$scope.previewCaseDetails=function(id){
		window.open(urlBase+"scrutiny/case/"+id,"_self");
	}
  	
	$scope.previewDefectRemoval=function(id){
		window.open(urlBase+"scrutiny/defectRemoval/"+id,"_self");
	}
  	$scope.getCaveatList=function(){
	  	$http.get(urlBase+'scrutiny/getCaveatList').success(function (data) {
    	$scope.count=data.data;
      	$scope.draftList=data.modelList;    	  
      }).
      error(function(data, status, headers, config) {
      	console.log("Error in getting tree data");
      });
	}
  	$scope.CaveatListReportingDone=[];
  	getCaveatListReportingDone();
 	function getCaveatListReportingDone() {
	  	$http.get(urlBase+'scrutiny/getCaveatListReportingDone').success(function (data) {
    	$scope.count=data.data;
      	$scope.CaveatListReportingDone=data.modelList;   	  
      }).
      error(function(data, status, headers, config) {
      	console.log("Error in getting tree data");
      });
	}
 	 $scope.getCaveatDetails=function(caveat){
		  
		  $scope.caveat=angular.copy(caveat);
		  		
	  }
 	
	  $scope.addCaveatNoYear=function(caveat) 
	  {
		  $scope.caveatdetails.cav_id = caveat[5];
		  $scope.caveatdetails.cav_no = caveat[6];
		  $scope.caveatdetails.cav_year = caveat[7];
		  
		  var response =$http.post(urlBase+'caveat/addCaveatNoYear',$scope.caveatdetails);
			response.success(function(data, status, headers, config){
				   if(data.response=="TRUE"){
					   $('#addCaveatNo').modal('hide');
					   alert("Caveat No./Year Added Successfully!");
					   getCaveatListReportingDone();
				   }
				   else
				   {
					  $('#addCaveatNo').modal('hide');
					  alert("Not Added");
				   }
			});	
	  }	 
	  $scope.modeCase=null;
	  $scope.typeApp=null;
	  $scope.appYear=null;
	  $scope.filterList = function(row) {
      	if($scope.modeCase!=null && $scope.modeCase!="null"){
      		return($scope.modeCase=="0" ?row[0].caseFileDetail.fd_cr_by==null :row[0].caseFileDetail.fd_cr_by=="90009")	
      	}
      	else{
      		return row;
      	}    	
      	
          
      };
      
      $scope.filterList1 = function(row) {
        	
        	if( $scope.typeApp!="null" && $scope.typeApp!=null){
        		if( $scope.typeApp=="app"){
        			return (!row[0].applicationType.at_name.match("VAKALATNAMA") && !row[0].applicationType.at_name.match("AFFIDAVIT") 
        					&& !row[0].applicationType.at_name.match("CORRECTION APPLICATION"));
        		}
        		else{
        			return row[0].applicationType.at_name.match($scope.typeApp);
        		}
        		
        		
           	      }
        	else{
          		return row;
          	}    	
        	}
      
      $scope.filterList2 = function(row) {
      	
      	if( $scope.appYear!="null" && $scope.appYear!=null){
      		return row[0].ap_diary_no.match("_"+$scope.appYear);
      		
      		
         	      }
      	else{
      		return !row[0].ap_diary_no.match("_2023");
        	}    	
      	}
        
  	$scope.previewCaveatDetails=function(id){
		window.open(urlBase+"scrutiny/caveat/"+id,"_self");
	}
  	
  	$scope.getApplicationList=function(){
	  	$http.get(urlBase+'scrutiny/getApplicationList').success(function (data) {
    	$scope.count=data.data;
      	$scope.draftList=data.modelList;
      }).
      error(function(data, status, headers, config) {
      	console.log("Error in getting tree data");
      });
	}
  	$scope.appList=[];
  	getBsApplicationList();
     function getBsApplicationList(){
	  	$http.get(urlBase+'scrutiny/getBsApplicationList').success(function (data) {
    	$scope.count=data.data;
      	$scope.appList=data.modelList;
      }).
      error(function(data, status, headers, config) {
      	console.log("Error in getting tree data");
      });
	};
  	
	$scope.RGapplicationList=[];
	/*getRegistarApplicationList();*/
     function getRegistarApplicationList(){
	  	$http.get(urlBase+'scrutiny/getRegistarApplicationList').success(function (data) {
    	$scope.count=data.data;
      	$scope.RGapplicationList=data.modelList;
      }).
      error(function(data, status, headers, config) {
      	console.log("Error in getting tree data");
      });
	};
  	
  	
  	
  	
  	
  	$scope.previewApplicationDetails=function(id){
		window.open(urlBase+"scrutiny/application/"+id,"_blank");
	}	
  
  	$scope.previewBsApplicationDetails=function(id){
		window.open(urlBase+"scrutiny/bsapplication/"+id,"_blank");//created by Afnan
	}
  	
	$scope.previewRegistarApplicationDetails=function(id){
		debugger
		window.open(urlBase+"scrutiny/registar/"+id,"_blank");//created by Afnan
	}
  	
	$scope.ReStempCaseView=function(id){
		window.open(urlBase+"scrutiny/reStempCaseView/"+id,"_blank"); // created by Afnan 
	}
  	
	
	
  	
  	$scope.assignToBs=function(data){
  		$scope.id=data;
  		var response = $http.get(urlBase+"scrutiny/assignToBs/"+$scope.id);
	        response.success(function(data, status, headers, config) {
	             if(data.response=="TRUE")
	             {
	            	 alert("Assigned successfully")
	            	 $scope.getApplicationList();
	            }
	        });
	        
	   	 }
  	
  	$scope.viewApprove=function(id){
		
	}
  	
  	$scope.registar_submit=function(appdata){  // created by Afnan
  		$scope.id=appdata;
  		debugger
  	    var confirmbox = confirm("Do you want to approve this application");
  	   	 if (confirmbox) 
  	   	 {
  	        var response = $http.post(urlBase + 'scrutiny/submit_Registar', $scope.id);
  	        response.success(function(data, status, headers, config) {
  	            //debugger;
  	             if(data.response=="SUBMIT")
  	             {
  	                $scope.buttonDisabled = true;
  	               /* alert("File Submited for Ecourt");*/
  	                
  	              location.reload(true);
  	              //getBsApplicationList();
  	              //window.location.href=urlBase+"scrutiny/registar";
  	            }

  	        });
  	        response.error(function(data, status, headers, config) {
  	            $scope.buttonDisabled = false;
  	            alert("Error");
  	        });
  	   	 }
  	      }
  	
  	$scope.registar_reject=function(appdata){  // created by Afnan 
  		$scope.id=appdata;
  		debugger
  	    var confirmbox = confirm("Do you want to reject this application");
  	   	 if (confirmbox) 
  	   	 {
  	        var response = $http.post(urlBase + 'scrutiny/reject_Registar', $scope.id);
  	        response.success(function(data, status, headers, config) {
  	            //debugger;
  	             if(data.response=="REJECT")
  	             {
  	                $scope.buttonDisabled = true;
  	              getRegistarApplicationList();
  	                window.location.href=urlBase+"scrutiny/registar";
  	            }

  	        });
  	        response.error(function(data, status, headers, config) {
  	            $scope.buttonDisabled = false;
  	            alert("Error");
  	        });
  	   	 }
  	      }
  	
}]);