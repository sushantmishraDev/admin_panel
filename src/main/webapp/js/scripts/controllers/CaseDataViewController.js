var EDMSApp = angular.module('EDMSApp', ['ui.bootstrap']);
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


EDMSApp.controller('CaseDataViewController',['$scope','$http',function ($scope, $http) {
 
	var urlBase="/adminpanel/"
    $scope.show=false; 
  	$scope.count='';
  	$scope.registerCase={};
  
  
  $scope.petitionerDataList=[];
  $scope.crimeDetailList=[];
  $scope.stNoDetailsList=[];
  $scope.respondentDataList=[];
  $scope.courtFeeList=[];
  $scope.trialDataList=[];
  $scope.impugnedDataList=[];
  $scope.draftList=[];
  $scope.uploadSessionTrackerData=[];
  $scope.uploadedCriminalDetailList=[];
 
 
  $scope.caseId= $('#caseId').val();
 
              getDraftDetails();
  
  function getDraftDetails(){
	  	$http.get(urlBase+'dataview/getDraftDetails').
      success(function (data) {
    	  
      	$scope.count=data.data;
      	$scope.draftList=data.modelList;
    	  
      }).
      error(function(data, status, headers, config) {
      	console.log("Error in getting tree data");
      });
	}
  
  
  $scope.Refresherrorlist=function(data)
	{
		$scope.errorlist = null;
		$scope.passWordData =angular.copy(data);
	};
	
	
	  $scope.reReporting=function(selectedfile){
		  if(selectedfile.rcd_remark==""){
			  selectedfile.rcd_remark=null;
		  }
		  var response = $http.post(urlBase+ 'scrutiny/submit_case_file_report',selectedfile);
			response.success(function(data, status, headers, config) {
				//;
				$scope.buttonDisabled = false;
			
				if (data.response == "Correction") {
					$scope.errorlist = data.dataMapList;
					alert("File Sent for correction to staff");
					window.location.href=urlBase+"casefile/reportedByStaff";
				}
			});
			response.error(function(data, status, headers, config) {
				$scope.buttonDisabled = false;
				alert("Error");
			});
		};
  
  $scope.superSubmit=function(selectedfile){	 
	  var confirmbox = confirm("Do you want to approve this case");
	   	 if (confirmbox) 
	   	 {
	  var response = $http.post(urlBase+ 'scrutiny/submit_case_file_super',selectedfile);
		response.success(function(data, status, headers, config) {
			//;
			$scope.buttonDisabled = false;
		
			if (data.response == "REJECT") {
				$scope.errorlist = data.dataMapList;
				alert("File Sent for correction to councel");
				window.location.href=urlBase+"casefile/reportedByStaff";
			}
			else 
			{
				$scope.buttonDisabled = false;
				alert(data.data);
				window.location.href=urlBase+"casefile/reportedByStaff";	
			}
		});
		response.error(function(data, status, headers, config) {
			$scope.buttonDisabled = false;
			alert("Error");
		});
	   	 }
	};
  
  
	$scope.showSt=function(selectedfile){
		var response = $http.get(urlBase+'scrutiny/copySessionTracker',{params: {'pu_document_name': selectedfile.stu_doc_name}});
		response.success(function(data, status, headers, config) {		
			console.log(data);
			if(data.data != null)
			{
				window.open(urlBase+"/uploads/"+data.data,'_blank');
			}
		});
		response.error(function(data, status, headers, config) {
			bootbox.alert("Error");
		});
	};
	
	$scope.showCd=function(selectedfile){
		var response = $http.get(urlBase+'scrutiny/copyCriminalDetail',{params: {'pu_document_name': selectedfile.cdu_doc_name}});
		response.success(function(data, status, headers, config) {		
			console.log(data);
			if(data.data != null)
			{
				window.open(urlBase+"/uploads/"+data.data,'_blank');
			}
		});
		response.error(function(data, status, headers, config) {
			bootbox.alert("Error");
		});
	};
  
  $scope.checkList=[];
	function getCheckList(id){
	    $http.get(urlBase+ 'dataview/getCheckList', {
			params : {
				'docId' : id
			}
		}).success(function(data, status, headers, config) {
	                
	              $scope.checkList = data.modelList;
	               
	}).error(function(data, status, headers, config) {
		});

	}


$scope.previewDetails=function(id){
window.open(urlBase+"dataview/previewList/"+id,'_self');
}


	
	
if($scope.caseId!=null && $scope.caseId!=undefined){
	getRegisterCase($scope.caseId);
	getPetitioner($scope.caseId);
    getRespondent($scope.caseId);
    getActDetails($scope.caseId);
    getImpugnedOrder($scope.caseId);
    getCourtFee($scope.caseId);
    getUploadedDocuments($scope.caseId);
    getCheckList($scope.caseId);
    getStNoDetails($scope.caseId);
    getCrimeDetail($scope.caseId);
}


function getRegisterCase(id){
$http.get(urlBase+ 'casefile/getCaseDetail', {
	params : {
		'docId' : id
	}
}).success(function(data, status, headers, config) {
            
          $scope.registerCase = data.modelData;
           /* var date=new Date(parseInt($scope.registerCase.rcd_date_of_section4));
			$scope.registerCase.rcd_date_of_section4=("0" + date.getDate()).slice(-2) + '/' + ("0" + (date.getMonth() + 1)).slice(-2) + '/' +  date.getFullYear();*/
			
          $scope.srd={};
			$scope.caveat ={};
	        $scope.courtFee=null;
		  	$http.get(urlBase+ 'casefile/getReport', {
					params : {
						'docId' :  $scope.registerCase.rcd_id
					}
				}).success(function(data) {	            
				          $scope.srd = data.srd;
				          $scope.caveat = data.caveat;
				          $scope.courtFee=data.courtFee;
				}).error(function(data) {
				});	

}).error(function(data, status, headers, config) {
});

}


function getUploadedCriminalDetail(id){
  	 console.log("get method calledddddd",id);
	$http.get(urlBase+'scrutiny/getUploadedCriminalDetail', {params : {'rcd_id' : id}}).
   success(function (data) {
   	if(data.response =="TRUE"){
   	if(data.modelList){
   		$scope.showCdDetailForm =false;
   	$scope.uploadedCriminalDetailList=data.modelList;
   	
   	}
   	}
   	else{
   		$scope.showCdDetailForm =true; 
   	}
   	console.log("crd dataaaaaaaaaaaaaaaaaaaa",$scope.uploadedCriminalDetailList);
   }).
   error(function(data, status, headers, config) {
   	console.log("Error in getting tree data");
   });
};


getUploadedCriminalDetail($scope.caseId);

function getSessionTrackerDetail(id){
  	 console.log("get method calledddddd",id);
	$http.get(urlBase+'scrutiny/getSessionTracker', {params : {'rcd_id' : id}}).
  success(function (data) {
  	if(data.response =="TRUE"){
  	if(data.modelList){
  		$scope.showStForm =false;
  	$scope.uploadSessionTrackerData=data.modelList;
  	
  	}
  	}
  	else{
  		$scope.showStForm =true; 
  	}
  }).
  error(function(data, status, headers, config) {
  	console.log("Error in getting tree data");
  });
};

getSessionTrackerDetail($scope.caseId);

function getCrimeDetail(id){
    $http.get(urlBase+ 'casefile/getCrimeDetail', {
		params : {
			'docId' : id
		}
	}).success(function(data, status, headers, config) {
              $scope.crimeDetailList = data.modelList;
               
}).error(function(data, status, headers, config) {
	});

}

function getStNoDetails(id){
    $http.get(urlBase+ 'casefile/getStNoDetails', {
		params : {
			'docId' : id
		}
	}).success(function(data, status, headers, config) {
              $scope.stNoDetailsList = data.modelList;
               
}).error(function(data, status, headers, config) {
	});

}


	function getPetitioner(id){
    $http.get(urlBase+ 'dataview/getPetitioner', {
		params : {
			'docId' : id
		}
	}).success(function(data, status, headers, config) {
                
              $scope.petitionerDataList = data.modelList;
               
}).error(function(data, status, headers, config) {
	});

}
	
	
	function getRespondent(id){
	    $http.get(urlBase+ 'dataview/getRespondent', {
			params : {
				'docId' : id
			}
		}).success(function(data, status, headers, config) {
	                
	              $scope.respondentDataList = data.modelList;
	               
	}).error(function(data, status, headers, config) {
		});

	}




	function getActDetails(id){
	    $http.get(urlBase+ 'dataview/getActDetails', {
			params : {
				'docId' : id
			}
		}).success(function(data, status, headers, config) {
	                
	              $scope.actDataList = data.modelList;
	               
	}).error(function(data, status, headers, config) {
		});

	}


	
	function getImpugnedOrder(id){
	    $http.get(urlBase+ 'dataview/getImpugnedOrder', {
			params : {
				'docId' : id
			}
		}).success(function(data, status, headers, config) {
	              $scope.impugnedDataList = data.modelList;
	               
	}).error(function(data, status, headers, config) {
		});

	}

     
	
	function getTrialCourt(id){
	    $http.get(urlBase+ 'dataview/getTrialCourt', {
			params : {
				'docId' : id
			}
		}).success(function(data, status, headers, config) {
	              $scope.trialDataList = data.modelList;
	               
	}).error(function(data, status, headers, config) {
		});

	}
	
	
	
	function getCourtFee(id){
	    $http.get(urlBase+ 'dataview/getCourtFee', {
			params : {
				'docId' : id
			}
		}).success(function(data, status, headers, config) {
	              $scope.courtFeeList = data.modelList;
	               
	}).error(function(data, status, headers, config) {
		});

	}
	
	function getUploadedDocuments(id){
	   	 
		$http.get(urlBase+'dataview/getUploadedDocuments', {params : {'rcd_id' : id}}).
        success(function (data) {
        	$scope.uploadedDocumentsList=data.modelList;
        	console.log($scope.uploadedDocumentsList);
        }).
        error(function(data, status, headers, config) {
        	console.log("Error in getting tree data");
        });
	};
	
	
	$scope.showDocument=function(selectedfile){
		var response = $http.get(urlBase+'scrutiny/copyFile',{params: {'pu_document_name': selectedfile.pu_document_name}});
		response.success(function(data, status, headers, config) {		
			console.log(data);
			if(data.data != null)
			{
				window.open(urlBase+"/uploads/"+data.data,'_blank');
			}
		});
		response.error(function(data, status, headers, config) {
			bootbox.alert("Error");
		});
	};
	


}]);