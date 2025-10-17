var EDMSApp = angular.module('EDMSApp', ['ngFileUpload','ui.bootstrap','smart-table']);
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

EDMSApp.directive("select2", function($timeout, $parse) {
	  return {
	    restrict: 'AC',
	    require: 'ngModel',
	    link: function(scope, element, attrs) {
	      console.log(attrs);
	      $timeout(function() {
	        element.select2();
	        element.select2Initialized = true;
	      });

	      var refreshSelect = function() {
	        if (!element.select2Initialized) return;
	        $timeout(function() {
	          element.trigger('change');
	        });
	      };
	      
	      var recreateSelect = function () {
	        if (!element.select2Initialized) return;
	        $timeout(function() {
	          element.select2('destroy');
	          element.select2();
	        });
	      };

	      scope.$watch(attrs.ngModel, refreshSelect);

	      if (attrs.ngOptions) {
	        var list = attrs.ngOptions.match(/ in ([^ ]*)/)[1];
	        // watch for option list change
	        scope.$watch(list, recreateSelect);
	      }

	      if (attrs.ngDisabled) {
	        scope.$watch(attrs.ngDisabled, refreshSelect);
	      }
	    }
	  };
	});





EDMSApp.controller('scrutinyViewController',['$scope','$http','Upload',function ($scope, $http,Upload) {
 
 
  var urlBase="/adminpanel/"
  

	
  $scope.show=false;
  $scope.buttonDisabled1=false;
  $scope.buttonDisabled2=false;
  
  	$scope.stampReporterData={
  			srd_defective:false,
  	};
  	
  	$scope.showCdDetailForm =true;
  	$scope.showStForm =true;
  	
  	
  $scope.count='';
 $scope.registerCase={};
 $scope.defectRemovalData=
 $scope.registerFile={};
 
$scope.searchText=null;
 
 
  
$scope.noticeDataList=[];
  $scope.petitionerDataList=[];
  $scope.respondentDataList=[];
  $scope.courtFeeList=[];
  $scope.crimeDetailList=[];
  $scope.trialDataList=[];
  $scope.impugnedDataList=[];
  $scope.impugnedAlreadyDataList=[];
  $scope.stNoDetailsList=[];
  $scope.draftList=[];
  $scope.uploadedDocumentsList=[];
  $scope.uploadedCriminalDetailList=[];
  $scope.allowEfiling={};
  $scope.uploadSessionTrackerData=[];
  $scope.checkList=[];
  $scope.checkListObj=[];
  $scope.chckedIndexs = [];
  $scope.actDataList=[];
  $scope.picFile1 ='';
  $scope.picFile2 ='';
  $scope.caseType="";
  $scope.dist="";
  $scope.cavMatch={};
  $scope.showLoader=false;
  
  $scope.cavApi = {
		  "advName": null,
		  "caseDist": null,
		  "caseType": null,
		  "crimeNo": null,
		  "crimeYear": null,
		  "ioCaseNo": null,
		  "ioCaseYear": null,
		  "orderDate": null,
		  "petDetails": null,
		  "resDetails": null,
		  "stCaseNo": null,
		  "stCaseYear": null,
		  "type":null,
		  "userId" : null
  };
  $scope.caveSearched=false;
 
  
  $scope.document_name= $('#document_name').val();
  var url = urlBase+'uploads/' +'case_'+ $scope.document_name+".pdf";
	DEFAULT_URL = url;
	 PDFViewerApplication.open(DEFAULT_URL);
	console.log("default urlllllllllllllllllllllllllllllll",DEFAULT_URL);
	console.log("data is correcttttttttttttttttt");
	
	
	
	 $scope.caseId= $('#caseId').val();

	 
		$scope.verifyNotice =	function(){
		    $http.get('https://e-manu.up.gov.in/api/get-details-by-notice-number?api_key=4MAiH53dpHXQ2RFNMKanaXuOITVRakKKh7BA0aBQ2g1gDh64Itl1hzgje3PG&noticeno='+$scope.registerCase.rcd_notice_no+'&est_code=UPHC01', {			
			}).success(function(data, status, headers, config) {
				console.log(data);
				if(data.flag==true){
				$scope.registerCase.rcd_notice_verify=true;
				
				alert("Validated successfully !");
				}
				else{
					alert("Given notice number not validated");
				}
		               
		}).error(function(data, status, headers, config) {
			});

		}
	 
	
		$scope.verifyNotice1 =	function(){
		    $http.get(urlBase+ 'scrutiny/validateNotice', {
				params : {
					'docId' : $scope.registerCase.rcd_id
				}
			}).success(function(data, status, headers, config) {
				console.log(data.data);
				
				if(data.data.flag==true){				
					alert("Validated successfully !");
					}
					else{
						alert("Given notice number not validated");
					}
			}).error(function(data, status, headers, config) {
			});

		}
	
	$scope.uploadSessionTracker=function() 
	{
	
		console.log("In Upload judgement controller");
		
	console.log("fileeeeeeeeeeeeeeeeee",$scope.picFile2)
		var str=$scope.picFile2.name;
		 var extn = str.split(".").pop();
		 extn=extn.toLowerCase();
	 	 if(extn!="pdf"){
			 alert("Only pdf format are allowed");
			 return false;
		 }
		$scope.buttonDisabled2=true;
		  var file=$scope.picFile2;
		  
		    file.upload = Upload.upload({
		      url: urlBase + '/scrutiny/upload_session_tracker',
		      params:{rcd_id: $scope.caseId},
		      headers: {
		    	  'optional-header': 'header-value'
		        },
		       fields:$scope.document,
    		   file:file,
		    });
if(file.upload){
		    file.upload.then(function (response) {
		    	$scope.buttonDisabled2=false;
		        if(response.data.response=="TRUE"){
		        //	$scope.errorlist =null;
		        	$scope.uploadSessionTrackerData.push(response.data.modelData);
		        	if(response.data.modelData){
		        		$scope.showStForm =false;
		        		PDFViewerApplication.open(DEFAULT_URL);
		        		
		        	}
		        	
		        	//bootbox.alert("Uploading Done");
		        //	$("#documentCreate").modal("hide");
		        	$scope.document={};
		        	//window.location.reload();
		        	
		        			alert("Files Uploaded successfully...");
		        			
		        			$scope.picFile2='';	
		        	
		        }else{
		        	alert("Some Problem");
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
	}else{$scope.buttonDisabled=false;}

		      
		}
	
	
	
	$scope.uploadCriminalDetail=function() 
	{
	
		console.log("In Upload judgement controller");
		
	console.log("fileeeeeeeeeeeeeeeeee",$scope.picFile1)
		var str=$scope.picFile1.name;
		 var extn = str.split(".").pop();
		 extn=extn.toLowerCase();
	 	 if(extn!="pdf"){
			 alert("Only pdf format are allowed");
			 return false;
		 }
		$scope.buttonDisabled1=true;
		  var file=$scope.picFile1;
		  
		    file.upload = Upload.upload({
		      url: urlBase + '/scrutiny/upload_case_detail',
		      params:{rcd_id: $scope.caseId},
		      headers: {
		    	  'optional-header': 'header-value'
		        },
		       fields:$scope.document,
    		   file:file,
		    });
if(file.upload){
		    file.upload.then(function (response) {
		    	$scope.buttonDisabled1=false;
		        if(response.data.response=="TRUE"){
		        //	$scope.errorlist =null;
		        	$scope.uploadedCriminalDetailList.push(response.data.modelData);
		        	if(response.data.modelData){
		        	$scope.showCdDetailForm =false;
		        	PDFViewerApplication.open(DEFAULT_URL);
		        	}
		        	
		        	console.log("responseeeeeeee of cr",response);
		        	//bootbox.alert("Uploading Done");
		        //	$("#documentCreate").modal("hide");
		        	$scope.document={};
		        	//window.location.reload();
		        	
		        			alert("Files Uploaded successfully...");
		        			
		        			$scope.picFile1='';	
		        	
		        }else{
		        	alert("Some Problem");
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
	}else{$scope.buttonDisabled=false;}

		      
		}
	
	
	
	$scope.getAdvDetails=function(roll) 
	{
		$http.get(urlBase+'scrutiny/getCavAdv/'+roll+ '/').
       success(function (data) {
       	$scope.caseTypeList=data.modelList;
       	
       }).
       error(function(data, status, headers, config) {
       	console.log("Error in getting tree data");
       });
	};
	
	$scope.deleteCriminalDetail=function(id){
		  var result=confirm("Are you really want to Remove");
			if (result) {
		   $http({
			method : 'DELETE',
			url : urlBase + '/scrutiny/deleteCaseCriminal/' + id + '/'
		}).success(function(res) {
			   if(res.response=="TRUE"){
				   $scope.uploadedCriminalDetailList=[];
				alert(" Document Deleted Successfully!");
			  	$scope.showCdDetailForm =true;
				
				
				
			   }
			
		});	
	}
	
	}
	$scope.deleteSt=function(id){
		  var result=confirm("Are you really want to Remove");
			if (result) {
		   $http({
			method : 'DELETE',
			url : urlBase + '/scrutiny/deleteSt/' + id + '/'
		}).success(function(res) {
			   if(res.response=="TRUE"){
				   $scope.uploadSessionTrackerData=[];
				alert(" Document Deleted Successfully!");
				
			  	$scope.showStForm =true;
				
				
				
			   }
			
		});	
	}
	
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
 
 
  
  getApplicationTypes();
  getCaseTypes();
  getDistrict();
  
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
	
	function getDistrict()
	{
		
		/*var config = {headers:  {
	        'Authorization': 'Basic YWRtaW46MTIzNA==',
	        'Accept': 'application/json'
	    }
	};
		$http.get('http://localhost:8080/EfilingCisIntegration/getCaseByEfilno/E3634_2021',config).*/
		$http.get(urlBase+'scrutiny/getDistrictList').		
       success(function (data) {
       	$scope.districtList=data.modelList;
       	
       }).
       error(function(data, status, headers, config) {
       	console.log("Error in getting tree data");
       });
	};


	
	
if($scope.caseId!=null && $scope.caseId!=undefined){
	getRegisterCase($scope.caseId);
	getStampReporterData($scope.caseId);
	getAllowEfilingData($scope.caseId);
	getPetitioner($scope.caseId);
	getAdvanceNotice($scope.caseId);
    getRespondent($scope.caseId);
    getActDetails($scope.caseId);
    getImpugnedOrder($scope.caseId);
    getStNoDetails($scope.caseId);
    getCourtFee($scope.caseId);
    getCrimeDetail($scope.caseId);
    getUploadedDocuments($scope.caseId);
    getRemarkHistory($scope.caseId);
    getRemarkList();
   
    
    getsearchCaveat($scope.caseId);
}


$scope.returnToCouncil =function(registerCase){
	console.log("case detailssssssssssss",registerCase);
	rcd_id=registerCase.rcd_id;
	remark=registerCase.remark
	if(!remark){
		alert("Field should not be empty");
		return false;
		
	}
	else {
		 var confirmbox = confirm("Be Careful:\n ONCE FILE WILL BE RETURNED TO COUNCIL,THEN SAME CANNOT BE EDITIED BY COUNCIL");
    	 if (confirmbox) 
    	 {
    		 $http.get(urlBase+ 'scrutiny/getStampRemark', {
    				params : {
    					'rcd_id' : rcd_id,'remark' : remark
    				}
    			}).success(function(data, status, headers, config) {
    				
    				
    				//alert("FILE RETURN TO COUNCIL ...");
    				alert(data.data);
    				window.location.href=urlBase+"scrutiny/cases";
    			         
    			}).error(function(data, status, headers, config) {
    			});
    	 }
	}
	
	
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
			 
			 $scope.caseType=$scope.registerCase.rcd_ct_id;
			  $scope.dist=$scope.registerCase.rcd_dt_id;
			var item = $scope.caseTypeList.find(item => item.ct_id === $scope.caseType);
			 $scope.cavApi.caseType=item.ct_label;
			 $scope.cavApi.type=item.ct_type;
			 $scope.cavApi.caseDist=$scope.dist;
			 $scope.cavApi.userId=$scope.registerCase.currentUser.username;
			if(!$scope.registerCase.rcd_efile_jurisdiction){
				$scope.registerCase.rcd_efile_jurisdiction ="Y";
			}
			

}).error(function(data, status, headers, config) {
});

}

function getDefectRemoval(){
	$http.get(urlBase+ 'casefile/getDefectRemocal', $scope.registerCase).success(function(data, status, headers, config) {
	            
	          $scope.defectRemovalData = data.modelData;
				

	}).error(function(data, status, headers, config) {
	});

	}


	function getStampReporterData(id){
		$http.get(urlBase+ 'scrutiny/getStampReporterData', {
			params : {
				'docId' : id
			}
		}).success(function(data, status, headers, config) {	            
		          $scope.stampReporterData = data.modelData;
		         
		}).error(function(data, status, headers, config) {
		});
	}
	function getAllowEfilingData(id){
		$http.get(urlBase+ 'scrutiny/getAllowEfiling', {
			params : {
				'docId' : id
			}
		}).success(function(data, status, headers, config) {	            
		          $scope.allowEfiling = data.modelData;	            
		}).error(function(data, status, headers, config) {
		});
	}
	function getRemarkHistory(id){
		$http.get(urlBase+ 'scrutiny/getCaseHistory', {
			params : {
				'docId' : id
			}
		}).success(function(data, status, headers, config) {	            
		          $scope.checkListHistory = data.modelList;	            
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

	function getPetitioner(id){
    $http.get(urlBase+ 'casefile/getPetitioner', {
		params : {
			'docId' : id
		}
	}).success(function(data, status, headers, config) {
                
              $scope.petitionerDataList = data.modelList;
              $scope.petList= $scope.petitionerDataList[0].pt_name;
              
              for(var i =1 ; i< $scope.petitionerDataList.length ; i++ ){
            	  $scope.petList=  $scope.petList+","+$scope.petitionerDataList[i].pt_name;
  			}
              $scope.cavApi.petDetails=$scope.petList;
               
}).error(function(data, status, headers, config) {
	});

}
	
	
	function getAdvanceNotice(id){
	    $http.get(urlBase+ 'casefile/getAdvanceNotice', {
			params : {
				'docId' : id
			}
		}).success(function(data, status, headers, config) {
	                
	              $scope.noticeDataList = data.modelList;
	               
	}).error(function(data, status, headers, config) {
		});

	}
	
	
	function getRespondent(id){
	    $http.get(urlBase+ 'casefile/getRespondent', {
			params : {
				'docId' : id
			}
		}).success(function(data, status, headers, config) {
	                
	              $scope.respondentDataList = data.modelList;
	              $scope.rtList= $scope.respondentDataList[0].rt_name;
	              for(var i =1 ; i< $scope.respondentDataList.length ; i++ ){
	            	  $scope.rtList=  $scope.rtList+","+$scope.respondentDataList[i].rt_name;
	  			}
	              $scope.cavApi.resDetails=$scope.rtList;
	               
	}).error(function(data, status, headers, config) {
		});

	}




	function getActDetails(id){
	    $http.get(urlBase+ 'casefile/getActDetails', {
			params : {
				'docId' : id
			}
		}).success(function(data, status, headers, config) {
	              $scope.actDataList = data.modelList;
	               
	}).error(function(data, status, headers, config) {
		});

	}


	
	function getImpugnedOrder(id){
	    $http.get(urlBase+ 'casefile/getImpugnedOrder', {
			params : {
				'docId' : id
			}
		}).success(function(data, status, headers, config) {
	              $scope.impugnedDataList = data.modelList;
	              if($scope.impugnedDataList.length!=0){
	              var date =GetFormattedDate($scope.impugnedDataList[0].io_decision_date);
					 $scope.cavApi.orderDate=date;
				 $scope.cavApi.ioCaseNo=$scope.impugnedDataList[0].io_case_no;
				 $scope.cavApi.ioCaseYear=$scope.impugnedDataList[0].io_case_year;
	              }
	              getAlreadyExistsImpugnedOrder($scope.impugnedDataList);
	               
	}).error(function(data, status, headers, config) {
		});

	}
	
	
	function getAlreadyExistsImpugnedOrder(impugnedDataList){
	    $http.post(urlBase+ 'casefile/getAlreadyExistsImpugnedOrder', impugnedDataList[0])
	    .success(function(data, status, headers, config) {
	              $scope.impugnedAlreadyDataList = data.modelList;
	               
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
	              if($scope.stNoDetailsList!=0){
		              $scope.cavApi.stCaseNo=$scope.stNoDetailsList[0].snd_case_no;
						 $scope.cavApi.stCaseYear=$scope.stNoDetailsList[0].snd_case_year;
	              }
	               
	}).error(function(data, status, headers, config) {
		});

	}

     
	
	function getTrialCourt(id){
	    $http.get(urlBase+ 'casefile/getTrialCourt', {
			params : {
				'docId' : id
			}
		}).success(function(data, status, headers, config) {
	              $scope.trialDataList = data.modelList;
	               
	}).error(function(data, status, headers, config) {
		});

	}
	
	
	$scope.courtFeetotal = 0;
	function getCourtFee(id){
	    $http.get(urlBase+ 'casefile/getCourtFee', {
			params : {
				'docId' : id
			}
		}).success(function(data, status, headers, config) {
	              $scope.courtFeeList = data.modelList;
	              $scope.status=data.data;
	              
	              for(var i = 0; i < $scope.courtFeeList.length; i++)
	              {
	                  var amount = $scope.courtFeeList[i].cf_amount;
	                  $scope.courtFeetotal += amount;
	              }
	}).error(function(data, status, headers, config) {
		});

	}
	
	
	$scope.lockReciept = function(courtFee) {
		var response = $http.post(urlBase
				+ 'casefile/lockCourtFee',
				courtFee);
		response
				.success(function(data, status,
						headers, config) {
					alert(data.data);

				});
	}
	
	function getCrimeDetail(id){
	    $http.get(urlBase+ 'casefile/getCrimeDetail', {
			params : {
				'docId' : id
			}
		}).success(function(data, status, headers, config) {
	              $scope.crimeDetailList = data.modelList;
	              if($scope.crimeDetailList.length!=0){
	              $scope.cavApi.crimeNo=$scope.crimeDetailList[0].cd_crime_no;
					 $scope.cavApi.crimeYear=$scope.crimeDetailList[0].cd_crime_year;
	              }
	               
	}).error(function(data, status, headers, config) {
		});

	}
	
	
	
	function getUploadedDocuments(id){
   	 
		$http.get(urlBase+'casefile/getUploadedDocuments', {params : {'rcd_id' : id}}).
        success(function (data) {
        	$scope.uploadedDocumentsList=data.modelList;
        	console.log($scope.uploadedDocumentsList);
        }).
        error(function(data, status, headers, config) {
        	console.log("Error in getting tree data");
        });
	};
	
	

	$scope.showDefectRemovalDocument=function(){
		
				window.open(urlBase+"/uploads/case_"+$scope.document_name+".pdf",'_blank');
		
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
	
	
	function getRemarkList(){
	    $http.get(urlBase+ 'scrutiny/getCheckList', {
	    	params : {
	    		'type' : 'F'
	    	}
	    }).success(function(data, status, headers, config) {
	    	$scope.masterdata = data.modelList;
	              $scope.checkList = data.modelList;
	               
	}).error(function(data, status, headers, config) {
		});

	}
	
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

     $scope.time="";
     $scope.code="";
     $scope.cong="";
     $scope.app="";
     $scope.nonmaintainable="";
     
     /*$scope.deleteChecklist=function(defect){
    	 var response = $http.post(urlBase+ 'scrutiny/delete_checklist',defect);
			response.success(function(data, status, headers, config) {				
				bootbox.alert("Defect Deleted");
				
			});
			response.error(function(data, status, headers, config) {
				
				alert("Error");
			});
			 window.location.reload();
     }*/
     
     $scope.deleteChecklist=function(defect){
    	 
     	/* confirm("Are you sure to delete this customer?", function (result) {
              if (result) {
             	 var response = $http.post(urlBase+ 'scrutiny/delete_checklist',defect);
 					response.success(function(data, status, headers, config) {	
 						  getRemarkHistory($scope.caseId); 
 						bootbox.alert("Defect Deleted");
 						return true;
 						
 					});
 					response.error(function(data, status, headers, config) {
 						
 						alert("Error");
 					});
              }
     	 });*/
     	 
     	 bootbox.confirm({
     		    message: "Are you really want to deltete",
     		    buttons: {
     		        confirm: {
     		            label: 'Yes',
     		            className: 'btn-primary'
     		        },
     		        cancel: {
     		            label: 'No',
     		            className: 'btn-danger'
     		        }
     		    },
     		    callback: function (result) {
     		       if(result){
     		    	   var response = $http.post(urlBase+ 'scrutiny/delete_checklist',defect);
     					response.success(function(data, status, headers, config) {	
     						  getRemarkHistory($scope.caseId); 
     						bootbox.alert("Defect Deleted");
     						return true;
     						
     					});
     					response.error(function(data, status, headers, config) {
     						
     						alert("Error");
     					});
     		    	 
     		       }
     		       else {
     		    	   return true;
     		       }
     		    }
     		});
     	return true;
 			
      }
    
     
     $scope.submit_defectRemovalfile = function(remarks,intime,code,cong,app,nonmaintainable) 
	 {    
    	 $scope.time=intime;
    	 $scope.code=code;
         $scope.cong=cong;
         $scope.app=app
         $scope.nonmaintainable=nonmaintainable;
    	 
    	 angular.forEach($scope.checkList,function(value,index)
  		   	   {							 
  					if(value.checkbox == true)
  					{
  						 $scope.checkListObj.push(value);
  					}
  			});
    		
    		 
    			 if( $scope.code==undefined || $scope.cong==undefined || $scope.app==undefined ){
    		     alert("please fill required fields");
    		 }
    		 
    		 else{
    	 var confirmbox = confirm("Do you really want to submit this file");
    	 if (confirmbox) 
    	 {
		   $scope.buttonDisabled = true;
	   
		/*
			 angular.forEach($scope.checkList,function(value,index)
		   	   {							 
					if(value.checkbox == true)
					{
						 $scope.checkListObj.push(value);
					}
			});*/
		   
			 if($scope.checkListObj.length==0 && $scope.stampReporterData.srd_defective==true && !$scope.stampReporterData.defective_case_type)
				 {
				 	alert("Please select defective case type");
				 	$scope.buttonDisabled = false;
				 }
			 else
			 {
			
				 $scope.entity={'checkList':$scope.checkListObj,'rcd_id':$scope.registerCase.rcd_id,'rcd_fee':$scope.registerCase.rcd_fee
						 ,'rcd_ct_id':$scope.registerCase.caseType.ct_id,'rcd_efile_jurisdiction':$scope.registerCase.rcd_efile_jurisdiction};
					//	$scope.registerCase.checkList=$scope.checkListObj;
				 $scope.entity.stampReporterData=$scope.stampReporterData;
				 var response = $http.post(urlBase+ 'scrutiny/submit_defectRemoval_file',$scope.entity);
					response.success(function(data, status, headers, config) {
						//;
						$scope.buttonDisabled = false;
					
						if (data.response == "REJECT") {
							$scope.errorlist = data.dataMapList;
							alert("File Sent for correction");
							window.location.href=urlBase+"scrutiny/defectRemovalScrutiny";
						}
						else 
						{
							$scope.buttonDisabled = false;
							alert(data.data);
							window.location.href=urlBase+"scrutiny/defectRemovalScrutiny";	
						}
					});
					response.error(function(data, status, headers, config) {
						$scope.buttonDisabled = false;
						alert("Error");
					});
			 }
    	 } 
    		 }
			};
     
     
     
     $scope.submit_file = function(remarks,intime,code,cong,app,nonmaintainable) 
	 {    
    	 $scope.time=intime;
    	 $scope.code=code;
         $scope.cong=cong;
         $scope.app=app
         $scope.nonmaintainable=nonmaintainable;
    	 
    	 angular.forEach($scope.checkList,function(value,index)
  		   	   {							 
  					if(value.checkbox == true)
  					{
  						 $scope.checkListObj.push(value);
  					}
  			});
    		
    		 
    			 if( $scope.code==undefined || $scope.cong==undefined || $scope.app==undefined ){
    		     alert("please fill required fields");
    		 }
    		 
    		 else{
    	 var confirmbox = confirm("Do you really want to submit this file");
    	 if (confirmbox) 
    	 {
		   $scope.buttonDisabled = true;
	   
		/*
			 angular.forEach($scope.checkList,function(value,index)
		   	   {							 
					if(value.checkbox == true)
					{
						 $scope.checkListObj.push(value);
					}
			});*/
		   
			 if($scope.checkListObj.length==0 && $scope.stampReporterData.srd_defective==true && !$scope.stampReporterData.defective_case_type)
				 {
				 	alert("Please select defective case type");
				 	$scope.buttonDisabled = false;
				 }
			 else
			 {
			
				 $scope.entity={'checkList':$scope.checkListObj,'rcd_id':$scope.registerCase.rcd_id,'rcd_fee':$scope.registerCase.rcd_fee
						 ,'rcd_ct_id':$scope.registerCase.caseType.ct_id,'rcd_efile_jurisdiction':$scope.registerCase.rcd_efile_jurisdiction};
					//	$scope.registerCase.checkList=$scope.checkListObj;
				 $scope.entity.stampReporterData=$scope.stampReporterData;
				 var response = $http.post(urlBase+ 'scrutiny/submit_case_file',$scope.entity);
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
							alert(data.data);
							window.location.href=urlBase+"scrutiny/cases";	
						}
					});
					response.error(function(data, status, headers, config) {
						$scope.buttonDisabled = false;
						alert("Error");
					});
			 }
    	 } 
    		 }
			};

			$scope.getReport=function(stamp){
				$scope.registerFile=angular.copy(stamp);
				
				if($scope.registerFile.srd_cav_no!=null && $scope.registerFile.srd_cav_year!=null)
				{
					getCaveatByNoYear($scope.registerFile.srd_cav_no,$scope.registerFile.srd_cav_year);
					
				}
		  }
			function getCaveatByNoYear(cavno,cavyear){
				 $http.get(urlBase+ 'caveat/getCaveatByNoYear', {
						params : {
							'cavno' : cavno,
							'cavyear' : cavyear
						}
					}).success(function(data, status, headers, config) {
				                
				              $scope.caveatData = data.modelData;
				}).error(function(data, status, headers, config) {
					});
			}
			
			
			
			function getsearchCaveat(id){
				
				$scope.showLoader=true;
				 $http.get(urlBase+ 'casefile/searchCaveat', {
						params : {
							'docId' : id
						}
					}).success(function(data, status, headers, config) {
				                
				              $scope.caveatDataList = data.modelList;
				              $scope.showLoader=false;
				}).error(function(data, status, headers, config) {
					});
			}
			
			/*$scope.searchCaveat=function(){
				 $http.get(urlBase+ 'casefile/searchCaveat', {
						params : {
							'docId' : $scope.registerCase.rcd_id
						}
					}).success(function(data, status, headers, config) {
				                
				              $scope.caveatDataList = data.modelList;
				              searchCaveatold();
				}).error(function(data, status, headers, config) {
					});

			}*/
			
			function GetFormattedDate(todayTime1) {
			    console.log("today time ",todayTime);
			    
			    var todayTime = new Date(todayTime1);
			   /* var month = format(todayTime.getMonth() + 1);
			    var day = format(todayTime.getDate());
			    var year = format(todayTime.getFullYear());
			    return month + "/" + day + "/" + year;*/
			    
			    var month = String(todayTime.getMonth() + 1).padStart(2, '0');
			    var day = String(todayTime.getDate()).padStart(2, '0');
			    var year = todayTime.getFullYear();
			    /*return month + "/" + day + "/" + year;*/
			    return day  + "-" + month + "-" + year;
			}
			
			function setCavApi(){
				/* $scope.caseType=$scope.registerCase.rcd_ct_id;
				  $scope.dist=$scope.registerCase.rcd_dt_id;
				var item = $scope.caseTypeList.find(item => item.ct_id === $scope.caseType);
				 $scope.cavApi.caseType=item.ct_label;*/
				//console.log("date",date);
				

				/*var date =GetFormattedDate($scope.impugnedDataList[0].io_decision_date);
					 $scope.cavApi.orderDate=date;
				 $scope.cavApi.ioCaseNo=$scope.impugnedDataList[0].io_case_no;
				 $scope.cavApi.ioCaseYear=$scope.impugnedDataList[0].io_case_year;*/
				/* $scope.cavApi.crimeNo=$scope.crimeDetailList[0].cd_crime_no;
				 $scope.cavApi.crimeYear=$scope.crimeDetailList[0].cd_crime_year;*/
				 /*$scope.cavApi.stCaseNo=$scope.stNoDetailsList[0].snd_case_no;
				 $scope.cavApi.stCaseYera=$scope.stNoDetailsList[0].snd_case_year;*/
				 /*$scope.cavApi.petDetails=$scope.petList;*/
				/* $scope.cavApi.resDetails=$scope.rtList;*/
				
				getRegisterCase($scope.caseId);
				getStampReporterData($scope.caseId);
				getAllowEfilingData($scope.caseId);
				getPetitioner($scope.caseId);
				getAdvanceNotice($scope.caseId);
			    getRespondent($scope.caseId);
			    getActDetails($scope.caseId);
			    getImpugnedOrder($scope.caseId);
			    getStNoDetails($scope.caseId);
			    getCourtFee($scope.caseId);
			    getCrimeDetail($scope.caseId);
			    getUploadedDocuments($scope.caseId);
			    getRemarkHistory($scope.caseId);
			    getRemarkList();
			}
			
			$scope.searchCaveatApi=function(){
				/* $scope.cavApi = {
						  "advName": null,
						  "caseDist": null,
						  "caseType": null,
						  "crimeNo": null,
						  "crimeYear": null,
						  "ioCaseNo": null,
						  "ioCaseYear": null,
						  "orderDate": null,
						  "petDetails":$scope.cavApi.petDetails,
						  "resDetails": null,
						  "stCaseNo": null,
						  "stCaseYear": null,
						  "type":null
				  };
				$scope.cavApi.orderDate=null;
				$scope.cavApi.advName=null;*/
				
				
				
				var item = $scope.caseTypeList.find(item => item.ct_label === $scope.cavApi.caseType);
				
				if(!item){
					alert("Please select proper Case Type");
				}
				else{
				$scope.showLoader=true;
				if($scope.cavApi.caseType==null){
					$scope.cavApi.type=null;
				}
				if($scope.cavApi.orderDate==undefined){
					$scope.cavApi.orderDate=null;
				}
				var config = {headers:  {
		        'Authorization': 'Basic YWRtaW46MTIzNA==',
		        'Accept': 'application/json'
		    }
		};
			/*$http.get('http://localhost:8080/EfilingCisIntegration/getCaseByEfilno/E3634_2021',config).*/
			
			 //$http.post('http://192.168.0.135/caveat_system/api/search',$scope.cavApi,config)
			 $http.post(urlBase+ 'casefile/getCaveatListFromApi', $scope.cavApi)
			    .success(function(data, status, headers, config) {
			    	$scope.caveSearched=true;
			             /* $scope.impugnedAlreadyDataList = data.modelList;*/
			    	$scope.cavApiRes=data.cavdata;
			    	$scope.showLoader=false;
			    	console.log(data);
			               
			}).error(function(data, status, headers, config) {
				});
				}
			
				
				
				 console.log("cavApi",$scope.cavApi);
				 setCavApi();

			}
			
			$scope.toggleSearchData=function(event)
			{
				if(event.target.id=="fill"){
					
					setCavApi();
					
				}
              if(event.target.id=="clear"){
					
            	  $scope.cavApi = {
						  "advName": null,
						  "caseDist": null,
						  "caseType": null,
						  "crimeNo": null,
						  "crimeYear": null,
						  "ioCaseNo": null,
						  "ioCaseYear": null,
						  "orderDate": null,
						  "petDetails":null,
						  "resDetails": null,
						  "stCaseNo": null,
						  "stCaseYear": null,
						  "type":null,
						  "userId" : $scope.registerCase.currentUser.username
				  };
					
				}
				
		};
			
			$scope.matchedData=function(row,index){
				 $scope.cavMatch = {
						  "diaryNo": null,
						  "diaryYear": null,
						  "filingType": null,
						  "filingNo": null,
						  "filingYear": null,
						  "remark":null,
						  "advDeatils": [{"advRole": null,"advName": null,"advMobile": null,"advChamber": null}]
				  };
				 $scope.curIndex=index;

					$scope.cavMatch.cav_no=row.cav_no;
					$scope.cavMatch.cav_year=row.cav_year;
					$scope.cavMatch.userId=$scope.registerCase.currentUser.username;
					$scope.cavMatch.userName=$scope.registerCase.currentUser.um_fullname;
				 console.log( $scope.cavMatch);
			}
			
			$scope.sendMatchedToApi=function(){
				console.log("matchedData");
				console.log( $scope.cavMatch);
				console.log( $scope.curIndex);
				alert("Are you sure,you want to match Caveat "+$scope.cavMatch.cav_no+" /"+$scope.cavMatch.cav_year);
				
				//$scope.cavApi.advName=null;
				var config = {headers:  {
		        'Authorization': 'Basic YWRtaW46MTIzNA==',
		        'Accept': 'application/json'
		    }};
				
				
				/*$http.post('http://192.168.0.135/caveat_system/api/match',$scope.cavMatch,config)*/
				 $http.post(urlBase+ 'casefile/matchCaveatFromApi', $scope.cavMatch)
			    .success(function(data, status, headers, config) {
			              $scope.impugnedAlreadyDataList = data.modelList;
			    	$scope.cavMatched=data.cavdata;
			    	
			    	$scope.cavApiRes[$scope.curIndex].matchdata.length=1;

			    	$('#cavApiReport').modal('hide');

					alert("Your Record is successfully saved in Caveat System");
			    	console.log(data);
			               
			}).error(function(data, status, headers, config) {
				});
				//$('#cavApiReport').modal('hide');
			}
			
			$scope.addAdvocate=function(){
				$scope.addAdv={"advRole": null,"advName": null,"advMobile": null,"advChamber": null};
				$scope.cavMatch.advDeatils.push($scope.addAdv);
			
			}
			
			function searchCaveatold(){
				 $http.get(urlBase+ 'casefile/searchCaveatold', {
						params : {
							'docId' : $scope.registerCase.rcd_id
						}
					}).success(function(data, status, headers, config) {
				                
				              $scope.oldcaveatDataList = data.modelList;
				              
				               
				}).error(function(data, status, headers, config) {
					});

			}
  
}]);