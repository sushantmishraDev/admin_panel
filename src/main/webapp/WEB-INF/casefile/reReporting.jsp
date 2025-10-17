<%-- <%@ include file="../../content/header2.jsp"%> --%>

<div class="modal-body">
<form class="form-horizontal reduce-gap" name="adduserForm"
role="form">


<!-- begin #content -->
<!-- {{passDetails}} -->
                <!--    <label style="align: left;"><h4><font color="#080808">Your Password Is:</font><font color="red">{{passDetails}}</font></h4> </label>  -->

	<div class="row">				
					<div class="form-group" >
       									 <label class="control-label col-md-5 col-sm-5" for="password"><h5>Defect Remark:</h5></label>
       									 	<div class="col-md-6 col-sm-6">
							       				<input class="form-control" type="text" id="password" name="password" placeholder="New Password" ng-model="registerCase.rcd_remark" required  />
							   			
									</div>
									</div>      

</div>

<!-- <input type="submit" id="submitbtn"
data-loading-text="Loading..." value="Login" ng-click="login()"
class="btn btn-success" /> -->
<div class="modal-footer"> 
<input type="submit" id="submitbtn"
data-loading-text="Loading..." value="Submit" ng-click="reReporting(registerCase)"
class="btn btn-success" />

            </div>

   