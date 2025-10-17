var EDMSApp = angular.module('EDMSApp', ['ui.bootstrap']);
EDMSApp.directive('loading', ['$http', function($http) {
    return {
        restrict: 'A',
        link: function(scope, elm, attrs) {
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
}]);

EDMSApp.controller('scrutinyViewController', ['$scope', '$http', function($scope, $http) {


    var urlBase = "/adminpanel/"



    $scope.show = false;


    $scope.count = '';
    $scope.registerCase = {};


    $scope.petitionerDataList = [];
    $scope.respondentDataList = [];
    $scope.courtFeeList = [];
    $scope.trialDataList = [];
    $scope.impugnedDataList = [];
    $scope.draftList = [];
    $scope.uploadedDocumentsList = [];
    $scope.checkList = [];
    $scope.checkListObj = [];
    $scope.chckedIndexs = [];


    $scope.caseId = $('#caseId').val();
    
    
    $scope.document_name= $('#document_name').val();
    var url = urlBase+'uploads/' +'cav_'+ $scope.document_name+".pdf";
  	DEFAULT_URL = url;
  	console.log("default urlllllllllllllllllllllllllllllll",DEFAULT_URL);
  	
  	
  	
 	 PDFViewerApplication.open(DEFAULT_URL);
  	
  	
  	
  	
  	$scope.open1 = function($event,type) {
	    $event.preventDefault();
	    $event.stopPropagation();
	    
	    if(type=="fromDate1")
	    	$scope.fromDate1= true;
	    if(type=="toDate1")
	    	$scope.toDate= true;
	};
  	
  	
  	$scope.showSubDocument=function(sd_id,$index,doc_type){
  		console.log("subDocument"+$scope.subDocuments);
  		if(doc_type.valueOf()[$index].checked==false){
  		    $scope.personColour = { 'color': 'blue' };
  		    doc_type.valueOf()[$index].checked=true;
  		}
  		if(doc_type.valueOf()[$index].checkBoxValue ==false){
  			doc_type.valueOf()[$index].checkBoxValue= true;
  		}
  		
  		
  		/*console.log(sd_id);
  		console.log($scope.subDocuments);
  		
  		if(doc_type.valueOf()[$index].checked==false){
  		    $scope.personColour = { 'color': 'blue' };
  		    doc_type.valueOf()[$index].checked=true;
  		}*/
  		
  		
  /*		if(doc_type=='St. Rep.' || doc_type=='ORD' || doc_type=='Off. Rep.')
  		if($scope.orderData[$index].isColor==false){
  		    $scope.personColour = { 'color': 'blue' };
  		    $scope.orderData[$index].isColor=true;
  		}
  		
  		if(doc_type=='petition'){
  			if($scope.petitionsData[$index].checked==false){
  			    $scope.personColour = { 'color': 'blue' };
  			    $scope.petitionsData[$index].checked=true;
  			}
  			}
  		
  		if(doc_type=='coun_affidavit'){
  			if($scope.coun_affidavits[$index].checked==false){
  			    $scope.personColour = { 'color': 'blue' };
  			    $scope.petitionsData[$index].checked=true;
  			}
  			}*/
  		
  		$http.get(urlBase+'casefile/subdocument/'+sd_id).success(function (data) {
  	    	$scope.sample=data.modelData;
  	    	DEFAULT_URL=urlBase+'uploads/' +data.modelData.document_name+".pdf";
  			console.log($scope.document_name);
  			PDFViewerApplication.open(DEFAULT_URL);
  			console.log(DEFAULT_URL);
  	      }).
  	      error(function(data, status, headers, config) {
  	      	console.log("Error in getting sub documents");
  	      });

  	};
  	
  	
  	 function topFunction() {
  	    	/*console.log("top function invokedddddddddddddd");
  	    	console.log("document element",document.documentElement);
  	    	console.log("value of scroll",document.documentElement.scrollTop);*/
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
    
    
    
    if ($scope.caseId != null && $scope.caseId != undefined)
        getRegisterCaveat($scope.caseId);

    function getRegisterCaveat(id) {

        $http.get(urlBase + 'caveat/getRegisterCaveat', {
            params: {
                'docId': id
            }
        }).success(function(data, status, headers, config) {

            $scope.caveat = data.modelData;
            $scope.caveatCrimeDetails=$scope.caveat.caveatCrimeDetails;
            $scope.caveatStDetails=$scope.caveat.caveatStDetails;
            console.log($scope.caveatCrimeDetails.length);
            if($scope.caveatCrimeDetails.length==0 && $scope.caveat.cav_case_type!="civil"){
            	$scope.add_more();
            }
            if($scope.caveatStDetails.length==0 && $scope.caveat.cav_case_type!="civil"){
            	$scope.add_more_stDetails(); 
            }	
            console.log( $scope.caveat);
            getEditData();
        }).error(function(data, status, headers, config) {});

    }

    function getEditData() {
        getCaveatPetitioner($scope.caseId);
        getCaveatRespondent($scope.caseId);
        getCourtFee($scope.caseId);
        getUploadedDocuments($scope.caseId);
        getRemarkHistory($scope.caseId);
        getRemarkList();
    }


    function getCaveatPetitioner(id) {

        $http.get(urlBase + 'caveat/getCaveatPetitioner', {
            params: {
                'docId': id
            }
        }).success(function(data, status, headers, config) {

            $scope.petitionerDataList = data.modelList;

        }).error(function(data, status, headers, config) {});

    }
    function getRemarkHistory(id){
		$http.get(urlBase+ 'scrutiny/getCaveatHistory', {
			params : {
				'docId' : id
			}
		}).success(function(data, status, headers, config) {	            
		          $scope.checkListHistory = data.modelList;	            
		}).error(function(data, status, headers, config) {
		});
	}

    function getCaveatRespondent(id) {
        $http.get(urlBase + 'caveat/getCaveatRespondent', {
            params: {
                'docId': id
            }
        }).success(function(data, status, headers, config) {

            $scope.respondentDataList = data.modelList;

        }).error(function(data, status, headers, config) {});

    }
    function getCourtFee(id) {
        $http.get(urlBase + 'caveat/getCourtFee', {
            params: {
                'docId': id
            }
        }).success(function(data, status, headers, config) {
            $scope.courtFeeList = data.modelList;
            $scope.status=data.data;



        }).error(function(data, status, headers, config) {});

    }
    
	$scope.lockReciept = function(courtFee) {
		var response = $http.post(urlBase
				+ 'caveat/lockCourtFee',
				courtFee);
		response
				.success(function(data, status,
						headers, config) {
					alert(data.data);

				});
	}

    function getUploadedDocuments(id) {
        $http.get(urlBase + 'caveat/getUploadedDocuments', {
            params: {
                'rcd_id': id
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

    $scope.onFileSelect = function($files) {
        $scope.uploadProgress = 0;
        $scope.selectedFile = $files;
    };

    function getRemarkList() {
        $http.get(urlBase + 'scrutiny/getCheckList', {
	    	params : {
	    		'type' : 'C'
	    	}
	    }).success(function(data, status, headers, config) {
            $scope.checkList = data.modelList;

        }).error(function(data, status, headers, config) {});

    }
    
    getLowerCourtList();
	
	 function getLowerCourtList()
	 {
			$http.get(urlBase+'scrutiny/getLowerCourtList').
	        success(function (data) {
	        	$scope.lowerCourtList=data.modelList;
	        	
	        }).
	        error(function(data, status, headers, config) {
	        	console.log("Error in getting tree data");
	        });
		};

    $scope.checkAll = function() {
        if ($scope.selectedAll) {
            $scope.selectedAll = true;
        } else {
            $scope.selectedAll = false;
        }
        angular.forEach($scope.checkList, function(value, index) {

            value.checkbox = $scope.selectedAll;
            // $scope.bundlelist.splice($scope.bundlelist.indexOf(value), 1);
            $scope.checkListObj.push(value);
            console.log("Value in checkListObj");
            console.log(JSON.stringify($scope.checkListObj));

        });

    };

    $scope.checkedIndex = function(data) {
        if ($scope.chckedIndexs.indexOf(data) === -1) {
            $scope.chckedIndexs.push(data);
        } else {
            $scope.chckedIndexs.splice($scope.chckedIndexs.indexOf(data), 1);
        }
        console.log("checked value" + JSON.stringify($scope.chckedIndexs));
    }
    
    getDistrictList();
	 function getDistrictList()
	 {
			$http.get(urlBase+'scrutiny/getDistrictList').
	        success(function (data) {
	        	$scope.districtList=data.modelList;
	        	
	        }).
	        error(function(data, status, headers, config) {
	        	console.log("Error in getting tree data");
	        });
		};
		
		getPoliceStsn();
		 function getPoliceStsn()
		 {
				$http.get(urlBase+'scrutiny/getPoliceStsn').
		        success(function (data) {
		        	$scope.policeStn=data.modelList;
		        	
		        }).
		        error(function(data, status, headers, config) {
		        	console.log("Error in getting tree data");
		        });
			};
		/*	$scope.caveatCrimeDetails= [{
				'ccd_rec_status': 1
			}];*/
			
			$scope.add_more_stDetails = function(){
				$scope.caveatStDetails.push({
					'csd_cav_mid': $scope.caveat.cav_id,
				     'csd_rec_status': 1
				});
			} 
			
			$scope.add_more = function(){
				$scope.caveatCrimeDetails.push({
					'ccd_cav_mid': $scope.caveat.cav_id,
				     'ccd_rec_status': 1
				});
			} 
			
			$scope.removeColumn = function(index) {
				$scope.counter--;

				if (index != 0 || index==0) {
					
					/*$scope.sb_ap_id = $scope.subapplications[index].sb_ap_id;
					 $http({method : 'DELETE',url : urlBase + 'scrutiny/deleteSubApplication/' + $scope.sb_ap_id + '/'
						}).success(function(data) {
							   if(data.response=="TRUE")
							   {
								   console.log($scope.data);
							   }
						});	*/					
					$scope.caveatStDetails.splice(index, 1);
				//	$scope.addFieldFlag = false;
				}
				else{
					$scope.csd_id = $scope.caveatStDetails[index].csd_id;
					$scope.caveatStDetails.splice(index, 1);
				}
				console.log(index);
			};
			
			getLowerCourtCaseTypes();
			
			 function getLowerCourtCaseTypes()
			 {
				
					$http.get(urlBase+'scrutiny/getLowerCourtCaseTypes').
			        success(function (data) {
			        	$scope.lowerCourtCaseTypes=data.modelList;
			        	
			        }).
			        error(function(data, status, headers, config) {
			        	console.log("Error in getting tree data");
			        });
				};
				
				
				

    $scope.submit_file = function(remarks) 
    {
    	var confirmbox = confirm("Do you really want to submit this caveat");
   	 if (confirmbox) 
   	 {
        $scope.buttonDisabled = true;
        angular.forEach($scope.checkList, function(value, index) {
            if (value.checkbox == true) {
                $scope.checkListObj.push(value);
            }
        });
        
      //  $scope.caveat.checkListObj =[];
        $scope.caveat.caveatCrimeDetails=$scope.caveatCrimeDetails;
        $scope.caveat.caveatStDetails=$scope.caveatStDetails;
        $scope.caveat.checkList=$scope.checkListObj;
        
        
        /*$scope.cav = {
            'checkList': $scope.checkListObj,
            'cav_id': $scope.caveat.cav_id
        };*/
        var response = $http.post(urlBase + 'scrutiny/submit_caveat_file', $scope.caveat);
        response.success(function(data, status, headers, config) {
            //debugger;
            $scope.buttonDisabled = false;

            if (data.response == "REJECT") {
                $scope.errorlist = data.dataMapList;
                alert("File Sent for correction");
                window.location.href=urlBase+"scrutiny/caveats";
            } else if(data.response == "Api fail") {
                $scope.buttonDisabled = false;
                alert("File Submited But Case no Not Generated");
                window.location.href=urlBase+"scrutiny/caveats";

            }
            else {
                $scope.buttonDisabled = false;
                alert("File Submited and Case no Generated");
                window.location.href=urlBase+"scrutiny/caveats";

            }

        });
        response.error(function(data, status, headers, config) {
            $scope.buttonDisabled = false;
            alert("Error");
        });
   	 }
    };
    
    $scope.showDocument=function(selectedfile){
		var response = $http.get(urlBase+'scrutiny/copyCaveatFile',{params: {'cd_document_name': selectedfile.cd_document_name}});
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