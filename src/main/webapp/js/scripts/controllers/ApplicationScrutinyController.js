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
    $scope.BsCheckList=[];
    $scope.checkListObj = [];
    $scope.checkBsListObj=[];
    $scope.chckedIndexs = [];
    
    
   /* $scope.toggle =function(id, id2) {
    	
    	console.log("toggle invokedddddddddddddddd");
        var n = document.getElementById(id);
    	if (n.style.display != 'none') 
    	  {
    	  n.style.display = 'none';
          document.getElementById(id2).setAttribute('aria-expanded', 'false');
      }
      else
      {
      n.style.display = '';
      document.getElementById(id2).setAttribute('aria-expanded', 'true');
    	  }
      }*/


    $scope.caseId = $('#caseId').val();
    
    
    
    
    $scope.returnToCouncil =function(application){
    	console.log("case detailssssssssssss",application);
    	rcd_id=application.ap_id;
    	remark=application.remark
    	if(!remark){
    		alert("Field should not be empty");
    		return false;
    		
    	}
    	$http.get(urlBase+ 'scrutiny/getAppRemark', {
    		params : {
    			'rcd_id' : rcd_id,'remark' : remark
    		}
    	}).success(function(data, status, headers, config) {
    		
    		
    		//alert("FILE RETURN TO COUNCIL ...");
    		alert(data.data);
    		window.location.href=urlBase+"scrutiny/applications";
    	         
    	}).error(function(data, status, headers, config) {
    	});
    	
    }
    
    
    
    $scope.document_name= $('#document_name').val();
    var url = urlBase+'uploads/' +'appl_'+ $scope.document_name+".pdf";
  	DEFAULT_URL = url;
  	
  	console.log("default urlllllllllllllllllllllllllllllll",DEFAULT_URL);
  	
  	 PDFViewerApplication.open(DEFAULT_URL);
  	
  	
  	
  	
  	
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
    
    
    
    if ($scope.caseId != null && $scope.caseId != undefined)
    	getRegisterApplication($scope.caseId);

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
    getCourtFee($scope.caseId);
    getSubmitHistory($scope.caseId);
    function getEditData() {
        getCourtFee($scope.caseId);
        getUploadedDocuments($scope.caseId);
        getCheckList($scope.caseId);
        getBSCheckList($scope.caseId);
        getRemarkHistory($scope.caseId);
        
       // getBsRemarkHistory($scope.caseId);
    }
    function getRemarkHistory(id){
		$http.get(urlBase+ 'scrutiny/getApplicationHistory', {
			params : {
				'docId' : id
			}
		}).success(function(data, status, headers, config) {	            
		          $scope.checkListHistory = data.modelList;	            
		}).error(function(data, status, headers, config) {
		});
	}
    
    $scope.checkListSubmit=[];
    function getSubmitHistory(id){
		$http.get(urlBase+ 'scrutiny/getSubmitHistory', {
			params : {
				'docId' : id
			}
		}).success(function(data, status, headers, config) {	            
		          $scope.checkListSubmit = data.modelList;	            
		}).error(function(data, status, headers, config) {
		});
	}
    
    
    
    
    
   /* function getBsRemarkHistory(id){
		$http.get(urlBase+ 'scrutiny/getBSApplicationHistory', {
			params : {
				'docId' : id
			}
		}).success(function(data, status, headers, config) {	            
		          $scope.checkListBSHistory = data.modelList;	            
		}).error(function(data, status, headers, config) {
		});
	}
    */
    
    
    
    
    

        function getCourtFee(id) {
        $http.get(urlBase + 'application/getCourtFee', {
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
    				+ 'application/lockCourtFee',
    				courtFee);
    		response
    				.success(function(data, status,
    						headers, config) {
    					alert(data.data);

    				});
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

    $scope.onFileSelect = function($files) {
        $scope.uploadProgress = 0;
        $scope.selectedFile = $files;
    };

    function getCheckList() {
        $http.get(urlBase + 'scrutiny/getCheckList', {
	    	params : {
	    		'type' : 'A'
	    	}
	    }).success(function(data, status, headers, config) {
            $scope.checkList = data.modelList;

        }).error(function(data, status, headers, config) {});

    }
    
    function getBSCheckList() {
        $http.get(urlBase + 'scrutiny/getBSCheckList', {
	    	params : {
	    		'type' : 'B'
	    	}
	    }).success(function(data, status, headers, config) {
            $scope.BsCheckList = data.modelList;

        }).error(function(data, status, headers, config) {});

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

    $scope.checkedBsIndex = function(data) {
        if ($scope.chckedIndexs.indexOf(data) === -1) {
            $scope.chckedIndexs.push(data);
        } else {
            $scope.chckedIndexs.splice($scope.chckedIndexs.indexOf(data), 1);
        }
        console.log("checked value" + JSON.stringify($scope.chckedIndexs));
    }
    
    $scope.submit_Bsfile = function(remarks) 
    {
    	
    	angular.forEach($scope.BsCheckList, function(value, index) {
            if (value.checkbox == true) {
                $scope.checkBsListObj.push(value);
            }
    	});
            
            if($scope.checkBsListObj.length==0){
            	
            	alert("please check any one")
            }
    	
            else{
    var confirmbox = confirm("Do you want to submit this application");
   	 if (confirmbox) 
   	 {
        $scope.buttonDisabled = true;
        
        
        $scope.entity = {
            'checkList': $scope.checkBsListObj,
            'ap_id': $scope.application.ap_id
        };
        var response = $http.post(urlBase + 'scrutiny/submit_bsapplication_file', $scope.entity);
        response.success(function(data, status, headers, config) {
            //debugger;
            $scope.buttonDisabled = false;
             if(data.response=="SUBMIT")
             {
                $scope.buttonDisabled = false;
                window.location.href=urlBase+"scrutiny/bsapplications";
            }

        });
        response.error(function(data, status, headers, config) {
            $scope.buttonDisabled = false;
            alert("Error");
        });
   	 }
      }
    };    
    
    
    $scope.checkedIndex = function(data) {
        if ($scope.chckedIndexs.indexOf(data) === -1) {
            $scope.chckedIndexs.push(data);
        } else {
            $scope.chckedIndexs.splice($scope.chckedIndexs.indexOf(data), 1);
        }
        console.log("checked value" + JSON.stringify($scope.chckedIndexs));
    }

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

    
    $scope.submit_rejectfile = function(remarks) 
    {
    	 angular.forEach($scope.checkList, function(value, index) {
             if (value.checkbox == true) {
                 $scope.checkListObj.push(value);
             }
         });
    	 
    	 if($scope.checkListObj.length==0){
    		   alert("please select any one")
    	 }
    	 else { 
    var confirmbox = confirm("Do you really want to reject this application");
   	 if (confirmbox) 
   	 {
        $scope.buttonDisabled = true;
       
        $scope.entity = {
            'checkList': $scope.checkListObj,
            'ap_id': $scope.application.ap_id
        };
        var response = $http.post(urlBase + 'scrutiny/reject_application_file', $scope.entity);
        response.success(function(data, status, headers, config) {
            //debugger;
            $scope.buttonDisabled = false;

            if (data.response == "REJECT") {
                $scope.errorlist = data.dataMapList;
                alert("File Sent for correction");
                window.location.href=urlBase+"scrutiny/bsapplications";
            } /*else {
                $scope.buttonDisabled = false;
                alert("File Submited for Case no generation");
                window.location.href=urlBase+"scrutiny/applications";
            }*/

        });
        response.error(function(data, status, headers, config) {
            $scope.buttonDisabled = false;
            alert("Error");
        });
   	 }
    	 }
    };
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    $scope.submit_file = function(remarks) 
    {
    var confirmbox = confirm("Do you really want to submit this application");
   	 if (confirmbox) 
   	 {
        $scope.buttonDisabled = true;
        angular.forEach($scope.checkList, function(value, index) {
            if (value.checkbox == true) {
                $scope.checkListObj.push(value);
            }
        });
        $scope.entity = {
            'checkList': $scope.checkListObj,
            'ap_id': $scope.application.ap_id
        };
        var response = $http.post(urlBase + 'scrutiny/submit_application_file', $scope.entity);
        response.success(function(data, status, headers, config) {
            //debugger;
            $scope.buttonDisabled = false;

            if (data.response == "REJECT") {
                $scope.errorlist = data.dataMapList;
                alert("File Sent for correction");
                window.location.href=urlBase+"scrutiny/applications";
            } 
            else if(data.response == "false"){
            	 alert("File already reported");
                 window.location.href=urlBase+"scrutiny/applications";
            }
            else {
                $scope.buttonDisabled = false;
                alert("File Submited for Case no generation");
                window.location.href=urlBase+"scrutiny/applications";
            }

        });
        response.error(function(data, status, headers, config) {
            $scope.buttonDisabled = false;
            alert("Error");
        });
   	 }
    };
    
    $scope.showDocument=function(selectedfile){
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

}]);