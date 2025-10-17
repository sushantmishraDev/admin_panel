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





EDMSApp.controller('scrutinyViewController',['$scope','$http',function ($scope, $http) {
 
 
  var urlBase="/adminpanel/"
  

	
    $scope.show=false;
  
  $scope.count='';
  $scope.registerCase={};
  $scope.stampReporterData={};
  $scope.courtFeeList=[];
  $scope.draftList=[];
  $scope.uploadedDocumentsList=[];
  $scope.checkList=[];
  $scope.checkListObj=[];
  $scope.chckedIndexs = [];
  $scope.actDataList=[];
  $scope.checkListHistory=[];
 

	
	  $scope.caseId = $('#caseId').val();
	    $scope.document_name= $('#document_name').val();
	    var url = urlBase+'uploads/' +'appl_'+ $scope.document_name+".pdf";
	  	DEFAULT_URL = url;
	  	console.log("default urlllllllllllllllllllllllllllllll",DEFAULT_URL);
	
	 function topFunction() {
	    	console.log("top function invokedddddddddddddd");
	    	console.log("document element",document.documentElement);
	    	console.log("value of scroll",document.documentElement.scrollTop);
	    	  document.documentElement.scrollTop = 0; // For Chrome, Firefox, IE and Opera
	    	  console.log("value of scroll",document.documentElement.scrollTop);
	    	}
	    
	    topFunction();
	    var x=document.documentElement;
	    
	  //  x.addEventListener("click",topFunction); 
	    
	    function myFunction() {
	    	  myVar = setTimeout(topFunction,1000);
	    	}
	    
	  // myFunction();
	    
	   /* document.addEventListener("DOMContentLoaded", function() {
	    	function topFunction() {
		    	console.log("top function invokedddddddddddddd");
		    	console.log("document element",document.documentElement);
		    	console.log("value of scroll",document.documentElement.scrollTop);
		    	  document.documentElement.scrollTop = 0; // For Chrome, Firefox, IE and Opera
		    	  console.log("value of scroll",document.documentElement.scrollTop);
		    	}
	    	});*/
  
  
	$scope.open1 = function($event,type) {
	    $event.preventDefault();
	    $event.stopPropagation();
	    
	    if(type=="fromDate1")
	    	$scope.fromDate1= true;
	    if(type=="toDate1")
	    	$scope.toDate= true;
	};
	

	/*$scope.toggleMax = function() {
		$scope.maxDate = new Date();
	};*/
	//$scope.toggleMax();				
	$scope.open = function($event,type) {
	    $event.preventDefault();
	    $event.stopPropagation();
	    
	    if(type=="fromDate")
	    	$scope.fromDate= true;
	    if(type=="toDate")
	    	$scope.toDate= true;
	};
	
	$scope.dateOptions = {
	    formatYear: 'yy',
	    startingDay: 1
	    
	};
  $scope.caseId= $('#caseId').val();
 
  
  getApplicationTypes();
  getCaseTypes();
  
  $scope.viewDetails=function(id){
		window.open(urlBase+"ecourt_add_case/draftView/"+id,'_blank');
	  
}


$scope.previewDetails=function(id){
window.open(urlBase+"ecourt/previewList/"+id,'_blank');
}


	function getCaseTypes()
	{
		$http.get(urlBase+'scrutiny/getCaseTypes').
       success(function (data) {
       	$scope.caseTypeList=data.modelList;
       	
       }).
       error(function(data, status, headers, config) {
       	console.log("Error in getting tree data");
       });
	};

	
	
if($scope.caseId!=null && $scope.caseId!=undefined){
	getRegisterApplication($scope.caseId);
}

function getRegisterApplication(id) {

    $http.get(urlBase + 'application/getRegisterApplication', {
        params: {
            'docId': id
        }
    }).success(function(data, status, headers, config) {

        $scope.application = data.modelData;
        getEditData();
    }).error(function(data, status, headers, config) {});

}
function getEditData() {
    getCourtFee($scope.caseId);
    getUploadedDocuments($scope.caseId);
    getCheckList();
    getReportingSubmitByBS($scope.caseId);
    
   // getBsRemarkHistory($scope.caseId);
}



function getRegisterCase(id){
$http.get(urlBase+ 'casefile/getCaseDetail', {
	params : {
		'docId' : id
	}
}).success(function(data, status, headers, config) {
            
          $scope.registerCase = data.modelData;
            var date=new Date(parseInt($scope.registerCase.rcd_date_of_section4));
			$scope.registerCase.rcd_date_of_section4=("0" + date.getDate()).slice(-2) + '/' + ("0" + (date.getMonth() + 1)).slice(-2) + '/' +  date.getFullYear();
			

}).error(function(data, status, headers, config) {
});

}
	

function getApplicationTypes(){
	$http.get(urlBase+'application/getApplicationTypes').
    success(function (data) {
    	$scope.applicationTypeList=data.modelList;
    }).
    error(function(data, status, headers, config) {
    	console.log("Error in getting ApplicationTypes data");
    });
}


	
    function getCourtFee(id) {
        $http.get(urlBase + 'application/getCourtFee', {
            params: {
                'docId': id
            }
        }).success(function(data, status, headers, config) {
            $scope.courtFeeList = data.modelList;



        }).error(function(data, status, headers, config) {});

    }
	
	
    function getUploadedDocuments(id) {

        $http.get(urlBase + 'application/getUploadedDocuments', {
            params: {
                'ap_id': id
            }
        }).
        success(function(data) {
            $scope.uploadedDocumentsList = data.modelList;
            console.log($scope.uploadedDocumentsList);
        }).
        error(function(data, status, headers, config) {
            console.log("Error in getting tree data");
        });
    };
    
	function getCheckList(){
	    $http.get(urlBase+ 'scrutiny/getCheckList', {
	    	params : {
	    		'type' : 'F'
	    	}
	    }).success(function(data, status, headers, config) {
	              $scope.checkList = data.modelList;
	               
	}).error(function(data, status, headers, config) {
		});

	}
    
    function getReportingSubmitByBS(id) {

		$http.get(urlBase + 'scrutiny/getApplicationHistory', {
			params : {
				'docId' : id
			}
		}).success(function(data, status, headers, config) {
			$scope.reportingByBS = data.modelList;
		}).error(function(data, status, headers, config) {
		});
	}
    
    $scope.checkAllBs = function() {
        if ($scope.selectedAllBs) {
            $scope.selectedAllBs = true;
        } else {
            $scope.selectedAllBs = false;
        }
        angular.forEach($scope.BsCheckList, function(value, index) {

            value.checkbox = $scope.selectedAllBs;
            // $scope.bundlelist.splice($scope.bundlelist.indexOf(value), 1);
            $scope.checkBsListObj.push(value);
            console.log("Value in checkListObj");
            console.log(JSON.stringify($scope.checkBsListObj));

        });

    };
    
	
	   $scope.showApplication=function(selectedfile){
			var response = $http.get(urlBase+'scrutiny/copyApplicationFile',{params: {'au_document_name': selectedfile.au_document_name}});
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
	

	
	$scope.checkAll = function () 
	 { 
   	  if ($scope.selectedAll) {
             $scope.selectedAll = true;
         } else {
             $scope.selectedAll = false;
         }
   	  angular.forEach($scope.checkList,function(value,index){
   	
   		  value.checkbox=$scope.selectedAll;
   		 // $scope.bundlelist.splice($scope.bundlelist.indexOf(value), 1);
   		  $scope.checkListObj.push(value);
   		  console.log("Value in checkListObj");
   		  console.log(JSON.stringify($scope.checkListObj));
   		    
         });

     };
     
     $scope.checkedIndex = function (data)
     {
	         if ($scope.chckedIndexs.indexOf(data) === -1)
	         {
	             $scope.chckedIndexs.push(data);
	         }
	         else {
	             $scope.chckedIndexs.splice($scope.chckedIndexs.indexOf(data), 1);
	         }
	         console.log("checked value"+JSON.stringify($scope.chckedIndexs));
	     }

     $scope.submitReStempCaseByAppl = function(checkList,stampReporterData) 
	 {    
    	
    	 
    	 angular.forEach($scope.checkList,function(value,index)
  		   	   {							 
  					if(value.checkbox == true)
  					{
  						 $scope.checkListObj.push(value);
  					}
  			});
    			 if($scope.checkListObj.length==0 && ($scope.stampReporterData.srd_application==undefined || $scope.stampReporterData.srd_cognizable==undefined || $scope.stampReporterData.srd_bench_code==undefined )){
    		     alert("please fill required fields");
    		 }
    		 else{
    	 var confirmbox = confirm("Do you really want to submit this file");
    	 if (confirmbox) 
    	 {
		   $scope.buttonDisabled = true;
			/* angular.forEach($scope.checkList,function(value,index)
		   	   {							 
					if(value.checkbox == true)
					{
						 $scope.checkListObj.push(value);
					}
			});*/
			 /*if($scope.checkListObj.length!=0 && ($scope.stampReporterData.srd_defective==undefined || $scope.stampReporterData.defective_case_type==undefined))
				 {
				 	alert("Please select defective case type");
				 	$scope.buttonDisabled = false;
				 }
			 else
			 {*/
				 $scope.entity={'checkList':$scope.checkListObj,'rcd_fd_mid':$scope.application.ap_fd_mid,'rcd_ap_mid':$scope.application.ap_id};
					//	$scope.registerCase.checkList=$scope.checkListObj;
				 $scope.entity.stampReporterData=$scope.stampReporterData;
				 var response = $http.post(urlBase+ 'scrutiny/submitReStempCaseByAppl',$scope.entity);
					response.success(function(data, status, headers, config) {
						//;
						$scope.buttonDisabled = false;
					
						if (data.response == "REJECT") {
							$scope.errorlist = data.dataMapList;
							alert("File Sent for correction");
							window.location.href=urlBase+"scrutiny/cases";
						}
						else 
						{
							$scope.buttonDisabled = false;
							alert("File Submited for Case no generation");
							window.location.href=urlBase+"scrutiny/cases";	
						}
					});
					response.error(function(data, status, headers, config) {
						$scope.buttonDisabled = false;
						alert("Error");
					});
			// }
    	 } 
    		 }
			};


  
}]);