var edmsApp = angular.module("EDMSApp",['smart-table']);

edmsApp.controller("UserMasterCtrl",['$scope','$http', function($scope,$http) {
	var urlBase="/adminpanel/";
	$scope.masterentity = {};	
	$scope.masterdata=  [];
	$scope.roleData=[];
	$scope.departmentData=[];
	$scope.designationData=[];
	$scope.userrole={};
	$scope.userroles=[];
	$scope.errorlist=null;
	$scope.userpemissions=[];
	$scope.repositories=[];
	$scope.folders=[];
	$scope.matchflag=false;
	$scope.passWordData ={};
	$scope.supervisorData={};
	$scope.showsuperVisor =false;
	$scope.showsuperVisorEdit =false;
	
	
	$scope.getSuperVisors =function(rl,role_id){
		console.log("roleeeeeeeeeeeeeeee",rl);
		console.log("roleeeeeeeeeeeeeeee",role_id);
		for(var i =0; i<rl.length; i++){
			if(role_id == rl[i].lk_id){
				if(rl[i].lk_longname == 'CaseScrutiny'){
					$scope.showsuperVisor =true;
					console.log("dataMatched");
					
					
				}
				else {
					$scope.showsuperVisor =false;
				}
			}
			
		}
	}
	$scope.getSuperVisorsEdit =function(rl,role_id){
		console.log("roleeeeeeeeeeeeeeee",rl);
		console.log("roleeeeeeeeeeeeeeee",role_id);
		for(var i =0; i<rl.length; i++){
			if(role_id == rl[i].lk_id){
				if(rl[i].lk_longname == 'CaseScrutiny'){
					$scope.showsuperVisorEdit =true;
					console.log("dataMatched");
					
					
				}
				else {
					$scope.showsuperVisorEdit =false;
				}
			}
			
		}
	}
	function getSuperVisorsData(){
		$http.get(urlBase+'user/getsupervisors').success(function (data) {
        	$scope.supervisorData = data; 
        	
        	console.log("Dataaaaaaaaaa",$scope.supervisorData);
        }).
        error(function(data, status, headers, config) {
        	console.log("Error in getting User data");
        });
	}
	getSuperVisorsData();
	
	$scope.matchUserName = function(username){
		console.log("Passworddddddd"+username);
		
		if(username){
		
		$scope.entity = {
				'username' : username
			}
		var response = $http.post(urlBase+ 'user/matchUserName',
				$scope.entity);
		response.success(function(data, status, headers, config) {
			if (data.response == "False") {
				$scope.matchflag =true;
				
				
				

			} else {
				$scope.matchflag =true;
				bootbox.alert({
		    	    message: "User Name Already Exists",
		    	    className: 'rubberBand animated'
		    	});
				

			}

		});
		response.error(function(data, status, headers, config) {
			console.log("Error in getting Master");
		});
		}
		
	}
	
	getMasterdata();
	getRoleDD();
	getBenchdata();
	function getMasterdata() 
	{
		$http.get(urlBase+'user/getallusers').success(function (data) {
            	$scope.masterdata = data; 
            	$scope.displayedCollection = [].concat($scope.masterdata);
            }).
            error(function(data, status, headers, config) {
            	console.log("Error in getting User data");
            });
    };
    function getBenchdata() {			
		var response = $http.get(urlBase+'user/getbenchcode');
		response.success(function(data, status, headers, config) {
			$scope.branchDataList=data;
		});
		response.error(function(data, status, headers, config) {
			alert("Error");
		});
		
	};
	
	
    function getRoleDD() {
		$http.get(urlBase+'user/getmasters').
            success(function (data) {
            	$scope.roleData=data.roleData;
            	$scope.departmentData=data.departmentData;
            	$scope.designationData=data.designationData;
            	$scope.masterdata.um_pass_validity_date = new Date();
            }).
            error(function(data, status, headers, config) {
            	console.log("Error in getting property details");
            });
		
		}
    
  $scope.checkboxSelection = '1';
    $scope.isCheckboxSelected = function(index) {
        return index === $scope.checkboxSelection;
    };
    
    $scope.updateAllChildrens=function(permission){
    	$scope.entity=angular.copy(permission);
    	
    	if($scope.entity.status==0)
    		$scope.entity.status=1;
    	else
    		$scope.entity.status=0;
    	
    	$http.post(urlBase+'user/assignallfolders',$scope.entity).
        success(function (data) {
        	if(data.response=="TRUE"){
        		$scope.repositories=data.repositories;
            	$scope.folders=data.folders;
        	}else{
        		$scope.errorlist=data.dataMapList;
        	}
        }).
        error(function(data, status, headers, config) {
        	console.log("Error in getting property details");
        });
    };
    $scope.changeStatus=function(permission){
    	$scope.errorlist=[];
    	$scope.entity=angular.copy(permission);
    	
    	if($scope.entity.status==0)
    		$scope.entity.status=1;
    	else
    		$scope.entity.status=0;
    	
    	$http.post(urlBase+'user/updateuserpermission',$scope.entity).
        success(function (data) {
        	if(data.response=="TRUE"){
        		$scope.repositories=data.repositories;
            	$scope.folders=data.folders;
        	}else{
        		$scope.errorlist=data.dataMapList;
        	}
        }).
        error(function(data, status, headers, config) {
        	console.log("Error in getting property details");
        });
    };
    $scope.getUserPermissions=function(user){
    	$scope.user=user;
    	$scope.repositories=[];
    	$scope.folders=[];
    	$http.post(urlBase+'user/getuserpermission',$scope.user).
        success(function (data) {
        	if(data.response=="TRUE"){
        		$scope.repositories=data.repositories;
            	$scope.folders=data.folders;
        	}else{
        		$scope.errorlist=data.dataMapList;
        	}
        }).
        error(function(data, status, headers, config) {
        	console.log("Error in getting property details");
        });
	};
    $scope.user_create = function(masterentity) {
    	console.log("user dataaaaaaaaaaaaaaaaa",masterentity);
    	
    	if(masterentity.confirmpassword != masterentity.password){
    		bootbox.alert({
	    	    message: "Password and Confirm Password not matched",
	    	    className: 'rubberBand animated'
	    	});
    		return false;
    		
    	}
    	
    	$scope.masterentity=masterentity;
    	
//    	if($scope.masterentity){
//    		angular.forEach($scope.masterdata,function(value,index){	    			
//    			if(value.username==$scope.masterentity.username){
//    				if($scope.masterentity.um_id){
//    					if($scope.masterentity.um_id!=value.um_id){
//    						$scope.error=true;
//    					}
//    				}else{
//    					$scope.error=true;
//    				}
//    			}
//            });
//    	}
    	
    		var response = $http.post(urlBase+'user/create',$scope.masterentity);		 
				response.success(function(data, status, headers, config) {					
					if(data.response=="FALSE"){					
						/*$scope.errorlist=data.dataMapList;					
						$.each($scope.errorlist, function(k, v) {
		                    $("#"+k).parent().parent().addClass('has-error');
						});	*/					
					}else{		
						$('#user_Modal').modal('hide');		
						/*$scope.errorlist=[];
						
						$('.form-group').removeClass('has-error');*/
						
								bootbox.alert("User created Successfully!");
								$scope.masterdata.push(data.modelData);
								getMasterdata();						
					}
					
			});
			response.error(function(data, status, headers, config) {
				alert( "Error");
			});
    	
	};
	
	
	$scope.user_update=function(masterentity)
	{
		console.log(masterentity);
		masterentity.userroles[0].ur_role_id =masterentity.um_role_id ;
		$scope.masterentity=masterentity;
		
		
		
		/*var myDate=$scope.masterentity.um_pass_validity_date;
		myDate=myDate.split("/");
		var newDate=myDate[1]+"/"+myDate[0]+"/"+myDate[2];
		$scope.masterentity.um_pass_validity_date=new Date(newDate).getTime();*/
		if(!$scope.showsuperVisorEdit){
			$scope.masterentity.um_supervisor_id =null;
		}
		var response=$http.post(urlBase+'user/update',$scope.masterentity);
		response.success(function(data,status,headers,config){
			if(data.response=="FALSE")
				{
				$scope.errorlist=data.dataMapList;					
				$.each($scope.errorlist, function(k, v) {
                    $("#"+k).parent().parent().addClass('has-error');
				 });	
				}
			else
				{
				$('#user_Modal').modal('hide');		
				$scope.errorlist=null;
				$('.form-group').removeClass('has-error');
				bootbox.alert("User updated Successfully!");
				$scope.masterdata.push(data.modelData);
				getMasterdata();					
			    }
			
			
		});
			response.error(function(data, status, headers, config) {
				alert( "Error");
			}); 
	};
	
	
	
	$scope.Date_Reset= function()
	{
		
		var response=$http.post(urlBase+'user/validityDays');
		response.success(function(data,status,headers,config){
			console.log(data)
			var date=new Date($scope.masterentity.um_pass_validity_date);
			var newdate=new Date(date);
			newdate.setDate(newdate.getDate()+data);
			
			var dd=newdate.getDate();
			var mm=newdate.getMonth()+1;
			var y=newdate.getFullYear();
			$scope.masterentity.um_pass_validity_date = dd+'/'+mm+'/'+y;
			
			
		});
			response.error(function(data, status, headers, config) {
				alert( "Error");
			}); 
		
		
	//	$scope.masterentity.um_pass_validity_date=data;
		
	};
	
	
	$scope.setMasterdata = function(masterentity) {
		$scope.matchflag =true;
		Number(masterentity.um_mobile);
		$scope.masterentity = angular.copy(masterentity);
		
		
		if($scope.masterentity.userroles.length>0){
			$scope.masterentity.um_role_id= $scope.masterentity.userroles[0].ur_role_id;
		}
		if($scope.masterentity.um_supervisor_id){
			console.log("condition trueeeee",$scope.masterentity.um_supervisor_id);
			$scope.showsuperVisorEdit =true;
		}
	};
    

	$scope.resetModel=function()
	{
		$scope.masterentity.rec_status=1;
		$scope.matchflag =false;
		$scope.masterentity={};		
		$('.form-group').removeClass('has-error');	
		$scope.index=-1;
		
	};
    

	$scope.Refresherrorlist=function(data)
	{
		$scope.errorlist = null;
		$scope.passWordData =angular.copy(data);
	};

	$scope.changePassword = function(data) {
		//alert(1);
		console.log(data);
		console.log("********",$scope.passWordData);
				
			$scope.password;
			$scope.confirmpassword;
			if($scope.password != $scope.confirmpassword){
	    		bootbox.alert({
		    	    message: "Password and Confirm Password not matched",
		    	    className: 'rubberBand animated'
		    	});
	    		return false;
	    		
	    	}
			$scope.entity={'um_id':$scope.passWordData.um_id ,'password':$scope.password,'confirmpassword':$scope.confirmpassword}
		

		var response = $http.post(urlBase+'user/changepasswordfromadmin',
				$scope.entity);
		response.success(function(data, status, headers, config) {
			if (data.response == "TRUE") {
				$scope.passWordData={};
				$('#pass_Modal').modal('hide');
				/*$('#pass_Modal').modal('hide');		
				$scope.errorlist=null;
				$('.form-group').removeClass('has-error');*/
				bootbox.alert("Password changed Successfully!");
				$scope.masterdata.push(data.modelData);
				getMasterdata();
				
				//$scope.errorlist = [];
				//$scope.ansDetails = {};

			} else {

				/*$scope.errorlist = data.dataMapList;*/
				/*$.each($scope.errorlist, function(k, v) {
					$("#" + k).parent().parent().addClass('has-error');
				});*/
				//bootbox.alert("Password and Confirm Password not matched");
				$scope.ansDetails = [];
			
			}

		});
		response.error(function(data, status, headers, config) {
			console.log("Error in getting Master");
		});

  
}
}]);