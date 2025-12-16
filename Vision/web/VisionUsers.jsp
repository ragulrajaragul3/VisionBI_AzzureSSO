<%@page import="com.vision.util.ValidationUtil"%>
<%@include file="taglib_includes.jsp" %>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@page import="com.vision.wb.VisionUsersWb"%>
<%@include file="MagnifierFunction.jsp"%>
<%@page import="com.vision.wb.VisionVariablesWb"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.vb.VisionUsersVb"%>
<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%	/* JSP Variables Initialisation */
  	String actionType = "Clear";
  	String strMakerName       = "";
  	String strResult = "";
  	String strSeverity = "";
  	int Ctr =0;
	String strVerifierName    = "";
	VisionUsersVb vObjMain = null;
	NumSubTabVb vObjNumTab   = null;
	AlphaSubTabVb vObjAlphaTab = null;
	ArrayList arrListUserGroup = null;
	ArrayList arrListUserProfile = null;
	ArrayList arrListTableStatus = null;
	ArrayList arrListRecordIndicator = null;
	ArrayList arrListVisionSbu = null;
	ArrayList arrListPrdAppAccess = null;
	ExceptionCode exceptionCode = null;
	HttpSession httpses = request.getSession();
	int queryPopupLength = -1;
	if(session.getAttribute("QueryPopupResult")!=null){
		String listResult =(String) session.getAttribute("QueryPopupResult");
		queryPopupLength = Integer.parseInt(listResult);
	}	
	if(httpses.getAttribute("pageLoadValues") != null){
		List list = (ArrayList)httpses.getAttribute("pageLoadValues");
		if (list != null && list.size()>0){
			arrListTableStatus = (ArrayList) list.get(0);
			arrListRecordIndicator = (ArrayList) list.get(1);
			arrListUserGroup = (ArrayList) list.get(2);
			arrListUserProfile = (ArrayList) list.get(3);
			arrListVisionSbu = (ArrayList) list.get(4);
			arrListPrdAppAccess = (ArrayList) list.get(7);
		}		
	}
	if("Clear".equalsIgnoreCase(actionType)){
		vObjMain = new VisionUsersVb();
	}
	if(request.getAttribute("ExceptionCode")!=null){
		exceptionCode = (ExceptionCode)request.getAttribute("ExceptionCode");
		strResult = exceptionCode.getErrorMsg();
		strResult = strResult.replace("'", "");
		strResult = strResult.replace('"', ' ');
		strResult = strResult.replaceAll("  ", "");
		strResult = strResult.trim();		
		if(exceptionCode.getErrorCode() == 1){
			strSeverity = "S";
		}else{
			strSeverity = "F";
			if(strResult.indexOf("]; ORA-")>0)
				strResult = strResult.substring(0, strResult.indexOf("]; ORA-"));			
		}
		vObjMain = (VisionUsersVb)exceptionCode.getOtherInfo();
		actionType = exceptionCode.getActionType();
		System.out.println("exceptionCode.getErrorMsg() : "+exceptionCode.getErrorMsg());
	}
	if(request.getAttribute("QueryResults") != null){
		List queryList = (ArrayList)request.getAttribute("QueryResults");
		actionType = (String)queryList.get(0);
		exceptionCode = (ExceptionCode)queryList.get(1);
		vObjMain = (VisionUsersVb)exceptionCode.getOtherInfo();
		if(exceptionCode.getErrorCode()==16){
			strSeverity = "F";
			strResult = exceptionCode.getErrorMsg();
		}
	}
	if(request.getAttribute("unlockUser") != null){
		exceptionCode = (ExceptionCode)request.getAttribute("unlockUser");
		vObjMain = (VisionUsersVb)exceptionCode.getOtherInfo();
		actionType = (String)exceptionCode.getActionType();
		strSeverity = "S";
		strResult = exceptionCode.getErrorMsg();
		if(exceptionCode.getErrorCode()==16 || exceptionCode.getErrorCode()==20){
			strSeverity = "F";
			strResult = exceptionCode.getErrorMsg();
		}
	}
	int unSuccessCnt = Integer.parseInt(ValidationUtil.isValid(vObjMain.getLastUnsuccessfulLoginAttempts())?vObjMain.getLastUnsuccessfulLoginAttempts():"0");
	
	%>
<script type="text/javascript" src="js/jquery.dataTables.js"></script>
<script language=javascript src="js/MD5.js"></script>

<script>
actionSeverity = '<%=strSeverity%>';
var actionType = '<%=actionType%>';
var dbStatus = '<%=vObjMain.getDbStatus()%>';
var accessControl = '<%=vObjMain.getUpdateRestriction()%>';
var dbFileName = '<%=vObjMain.getFileNmae()%>';
screenVerificationReqd = '<%=vObjMain.isVerificationRequired()%>';
recordMaker = '<%=vObjMain.getMaker()%>';
recordIndicator = '<%=vObjMain.getRecordIndicator()%>';

function disableKeyFields(disableValue){
	document.frmVisionUsers.txtVisionId.disabled = disableValue;
	document.frmVisionUsers.txtLastActivityDate.disabled = disableValue;
	document.frmVisionUsers.txtUserStatusDate.disabled = disableValue;
	document.frmVisionUsers.lstRecordIndicator.disabled = disableValue;
	$('#lstRecordIndicator').trigger("liszt:updated");
	if(actionType != 'QueryResults'){
		document.frmVisionUsers.lstUserGroup.disabled = disableValue;
		$('#lstUserGroup').trigger("liszt:updated");
		document.frmVisionUsers.lstUserProfile.disabled = disableValue;
		$('#lstUserProfile').trigger("liszt:updated");
		document.frmVisionUsers.lstVisinUsersStatus.disabled = disableValue;
		$('#lstVisinUsersStatus').trigger("liszt:updated");
	}
}
function fnClear(){
	fnSubmitFormLocal("clearVisionUsers.html");
}
function fnCopy(){
	document.getElementById('idPreviousActionType').value = 'Copy';
	if(document.getElementById("divMakerVerifier1")){
		document.getElementById("divMakerVerifier1").style.display='none';
	}
	fnSetProfile('<%=vObjMain.getRecordIndicator() == -1 ? 0 : vObjMain.getRecordIndicator()%>','Copy','<%=vObjMain.isVerificationRequired()%>','<%=vObjMain.getMaker()%>',currentMaker, pAdd, pModify, pDelete, pInquiry, pVerification, actionSeverity);
	disableKeyFields(false);
}

var ajx_req1;
function fnQuery(){
	document.getElementById('lightcontentreview').style.display='none';
	document.getElementById('fadecontentreview').style.display='none';
	<%if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length()>0){%>
		sessionStorage.removeItem("popup");
		disableKeyFields(false);
		fnSubmitFormLocal("queryVisionUsers.html");	
	<%}else{%>
	if(stringHasValue(sessionStorage.getItem("popup"))){
		$.msgBox({
		    title:"<message:message code='confirm' javaScriptEscape='true' />",
		    content:"<message:message code='alertDoyouwanttorefreshthepopup' javaScriptEscape='true' />",
		    type: "confirm",
		    buttons: [{ value: "<message:message code='yes' javaScriptEscape='true' />" }, { value: "<message:message code='no' javaScriptEscape='true' />" }],
		    success: function (result) {
		        if (result == "<message:message code='yes' javaScriptEscape='true' />") {
		        	fnClickYes();
		        }else{
		        	fnClickNo();
		        }
		    }
		});
		return;
	}else{
		fnClickYes();
	}
<%}%>
}
function fnClickYes(){
	var c=$('#lightcontent').attr('class');
    if(c=='white_overlaycontent ui-draggable expand' || c=='white_overlaycontent ui-draggable expand1' || c=='white_overlaycontent expand' || c=='white_overlaycontent expand1'){
    	$(".slidingDiv").slideToggle();
        $(this).toggleClass("expanded");
       
        if(screen.height<=768){
        	$('.white_overlaycontent').toggleClass("expand1");
        }else{
        	$('.white_overlaycontent').toggleClass("expand");
        }
        $('#lightcontent').removeAttr('style');
        $('#lightcontent').css('display','block');
        $('#lightcontent').css('cursor','move');
        $('#lightcontent').css('z-index','1002');
        var w=$('#center').parent().width();
	 	 var aw=(w-586)/2;
	 	 $('.white_overlaycontent').css('left',aw);
	 	 $('.white_overlaycontent').css('right',aw);
    }
		var queryString='';
		queryString = $("#frmVisionUsers").serialize();
	    if(ajx_req1){
		  	ajx_req1.abort();
	   	}
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'queryPopupVisionUsers.html?'+queryString,
		 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		 	 beforeSend: function (){
		 	  		document.getElementById('lightcontent').style.display='none';
					document.getElementById('fadecontent').style.display='none';	
         		 showProgressBar();
      	  }, complete: function (){
		          	hideProgressBar();
		        	document.getElementById('lightcontent').style.display='block';
					document.getElementById('fadecontent').style.display='block';		
     	  },
		 	  success: function(output) {
			 	 if(output!="" && output!="0"){
				 	 sessionStorage.setItem("popup",output);
				 	 $('#lightcontent').html(output);
			      }else{
			 		  $('#lightcontent').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/>"/></p>');
			      }
	 			}
		  });
}
function fnReview(){
	isReviewWindowOpen=true;
	var visionId = '';
	if(document.getElementById('txtVisionId')){
		visionId=document.getElementById('txtVisionId').value;
	}
	var queryString='';
	queryString=queryString+'visionId='+visionId;
	if(document.getElementById('lightcontent')){
        var c=$('#lightcontent').attr('class');
    if(c!='white_overlaycontent ui-draggable expand' && c!='white_overlaycontent ui-draggable expand1' && c!='white_overlaycontent expand' && c!='white_overlaycontent expand1'){
        	$(".slidingDiv").slideToggle();
            $(this).toggleClass("expanded");
            if(screen.height<=768){
            	$('.white_overlaycontent').toggleClass("expand1");
            }else{
            	$('.white_overlaycontent').toggleClass("expand");
            }
    	}
    }	
	

      if(ajx_req1){
 	  	ajx_req1.abort();
    	}
	 $('.slidingDivreview').html('<img class="ajax-loader" src="images/loading.png"/>');
 	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'reviewVisionUsers.html?'+queryString,
 		 	 type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
 		 	beforeSend: function (){
	 	  		document.getElementById('lightcontentreview').style.display='none';
				document.getElementById('fadecontentreview').style.display='none';	
     		    showProgressBar();
  	 	  },complete: function (){
	          	hideProgressBar();
	        	document.getElementById('lightcontentreview').style.display='block';
				document.getElementById('fadecontentreview').style.display='block';
				$('.slidingDiv1 > .display1').dataTable( {
				 		"scrollY":"450px",
				 		"scrollCollapse": true,
				 		"paging": false,
				 		"searching": false,
				 		"info": false,
				 		"ordering": false,
				 		"destroy": false
				 });		
 	      },
 		 	  success: function(output) {
 			 	 if(output!="" && output!="0"){
 				 	 $('#lightcontentreview').html(output);
 			      }else{
 			 		 $('#lightcontentreview').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/>"/></p>');
 			      }
 	 			}
 		  });
}
function fnValidateAdd(){
	/* if(!stringHasValue(document.getElementById('txtVisionId').value)){
		showAlert("<message:message code='visionId' javaScriptEscape='true' />", "<message:message code='alertVisionId' javaScriptEscape='true' />", "error", 'txtVisionId');
		return false;
	} */
	if(!stringHasValue(document.getElementById('txtUserLoginId').value)){
		showAlert("<message:message code='userLoginId' javaScriptEscape='true' />", "<message:message code='alertUserLoginId' javaScriptEscape='true' />", "error", 'txtUserLoginId');		
		return false;
	}
/* 	if(!stringHasValue(document.getElementById('txtLoginPassword').value)){
		$.msgBox({
		    title:"<message:message code='password' javaScriptEscape='true' />",
		    content:"<message:message code='alertPassword' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() {document.getElementById('txtLoginPassword').focus();}
		});
		return false;
	} */
	if(!stringHasValue(document.getElementById('txtUserName').value)){
		showAlert("<message:message code='userName' javaScriptEscape='true' />", "<message:message code='alertUserName' javaScriptEscape='true' />", "error", 'txtUserName');
		return false;
	}
	if (document.getElementById('lstUserGroup').value =='-1'){
		showAlert("<message:message code='userGroup' javaScriptEscape='true' />", "<message:message code='alertUserGroup' javaScriptEscape='true' />", "error", 'lstUserGroup');
		return false;
	}	
	if (document.getElementById('lstUserProfile').value =='-1'){
		showAlert("<message:message code='userProfile' javaScriptEscape='true' />", "<message:message code='alertUserProfile' javaScriptEscape='true' />", "error", 'lstUserProfile');
		return false;
	}
	
	if (document.getElementById('lstPrdAppAccess').value =='-1'){
		showAlert("Product Application Access", "Please Select Product Application Access", "error", 'lstPrdAppAccess');
		return false;
	}
	var updateRestrict = document.getElementById('txtUpdateRestriction_yes').value;
	var legalVehicle = document.getElementById('txtLegalVehicle');
	var country = document.getElementById('txtCountry');
	var leBook = document.getElementById('txtLeBook');
	var businessGroup = document.getElementById('txtBusinessGroup');
	var oucAttribute = document.getElementById('txtOucAttribute');
	var prodSuperGroup = document.getElementById('txtProductSuperGroup');
	var produAttr = document.getElementById('txtProductAttribute');
	var accountOfficer = document.getElementById('txtAccountOfficer');
	var sbuCode = document.getElementById('lstSbuCode');
	var regionProvience = document.getElementById('txtRegionProvince');
	if(updateRestrict == 'Y' && (!stringHasValue(legalVehicle.value))
	 && (!stringHasValue(country.value))
	 && (!stringHasValue(leBook.value)) && (!stringHasValue(regionProvience.value)) 
	 && (!stringHasValue(businessGroup.value))
	  && (!stringHasValue(oucAttribute.value)) 
			&& (!stringHasValue(prodSuperGroup.value)) 
			&& (!stringHasValue(produAttr.value))
			&& (!stringHasValue(accountOfficer.value)) && sbuCode.value == '-1'){
			showAlert("<message:message code='accessControl' javaScriptEscape='true' />", "<message:message code='alertEnterAnyFieldsFromAccessControlOtherwise' javaScriptEscape='true' />", "error", 'legalVehicle');		
			return false;
	}
	if(updateRestrict == 'Y' && (stringHasValue(accountOfficer.value)) && (!stringHasValue(country.value)) && (!stringHasValue(leBook.value))){
		showAlert("<message:message code='country' javaScriptEscape='true' />", "<message:message code='alertCountryfromAccessControl' javaScriptEscape='true' />", "error", 'country');
		return false;
	}
	if(updateRestrict == 'Y' && (stringHasValue(accountOfficer.value)) && (stringHasValue(country.value)) && (!stringHasValue(leBook.value))){
		showAlert("<message:message code='leBook' javaScriptEscape='true' />", "<message:message code='alertLEBookfromAccessControl' javaScriptEscape='true' />", "error", 'leBook');
		return false;
	}
	if(updateRestrict == 'Y' && (stringHasValue(accountOfficer.value)) && (!stringHasValue(country.value)) && (stringHasValue(leBook.value))){
		showAlert("<message:message code='country' javaScriptEscape='true' />", "<message:message code='alertCountryfromAccessControl' javaScriptEscape='true' />", "error", 'country');		
		return false;
	}
	<%-- document.getElementById('txtVisionId').value = <%=maxVisionId + 1%>; --%>
	if(document.getElementById('lstVisinUsersStatus').value =='-1'){
		document.getElementById('lstVisinUsersStatus').value = '0';
		$('#lstVisinUsersStatus').trigger("liszt:updated");
	}
	return true;
}
function fnValidate(){
	/* if(!stringHasValue(document.getElementById('txtVisionId').value)){
		showAlert("<message:message code='visionId' javaScriptEscape='true' />", "<message:message code='alertVisionId' javaScriptEscape='true' />", "error", 'txtVisionId');
		return false;
	} */
	if(!stringHasValue(document.getElementById('txtUserLoginId').value)){
		showAlert("<message:message code='userLoginId' javaScriptEscape='true' />", "<message:message code='alertUserLoginId' javaScriptEscape='true' />", "error", 'txtUserLoginId');		
		return false;
	}
/* 	if(!stringHasValue(document.getElementById('txtLoginPassword').value)){
		$.msgBox({
		    title:"<message:message code='password' javaScriptEscape='true' />",
		    content:"<message:message code='alertPassword' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() {document.getElementById('txtLoginPassword').focus();}
		});
		return false;
	} */
	if(!stringHasValue(document.getElementById('txtUserName').value)){
		showAlert("<message:message code='userName' javaScriptEscape='true' />", "<message:message code='alertUserName' javaScriptEscape='true' />", "error", 'txtUserName');
		return false;
	}
	if (document.getElementById('lstUserGroup').value =='-1'){
		showAlert("<message:message code='userGroup' javaScriptEscape='true' />", "<message:message code='alertUserGroup' javaScriptEscape='true' />", "error", 'lstUserGroup');
		return false;
	}	
	if (document.getElementById('lstUserProfile').value =='-1'){
		showAlert("<message:message code='userProfile' javaScriptEscape='true' />", "<message:message code='alertUserProfile' javaScriptEscape='true' />", "error", 'lstUserProfile');
		return false;
	}
	if (document.getElementById('lstPrdAppAccess').value =='-1'){
		showAlert("Product Application Access", "Please Select Application Access", "error", 'lstPrdAppAccess');
		return false;
	}
	var updateRestrict = document.getElementById('txtUpdateRestriction_yes').value;
	var legalVehicle = document.getElementById('txtLegalVehicle');
	var country = document.getElementById('txtCountry');
	var leBook = document.getElementById('txtLeBook');
	var businessGroup = document.getElementById('txtBusinessGroup');
	var oucAttribute = document.getElementById('txtOucAttribute');
	var prodSuperGroup = document.getElementById('txtProductSuperGroup');
	var produAttr = document.getElementById('txtProductAttribute');
	var accountOfficer = document.getElementById('txtAccountOfficer');
	var sbuCode = document.getElementById('lstSbuCode');
	var regionProvience = document.getElementById('txtRegionProvince');
	if(updateRestrict == 'Y' && (!stringHasValue(legalVehicle.value))
	 && (!stringHasValue(country.value))
	 && (!stringHasValue(leBook.value)) && (!stringHasValue(regionProvience.value)) 
	 && (!stringHasValue(businessGroup.value))
	  && (!stringHasValue(oucAttribute.value)) 
			&& (!stringHasValue(prodSuperGroup.value)) 
			&& (!stringHasValue(produAttr.value))
			&& (!stringHasValue(accountOfficer.value)) && sbuCode.value == '-1'){
			showAlert("<message:message code='accessControl' javaScriptEscape='true' />", "<message:message code='alertEnterAnyFieldsFromAccessControlOtherwise' javaScriptEscape='true' />", "error", 'legalVehicle');		
			return false;
	}
	if(updateRestrict == 'Y' && (stringHasValue(accountOfficer.value)) && (!stringHasValue(country.value)) && (!stringHasValue(leBook.value))){
		showAlert("<message:message code='country' javaScriptEscape='true' />", "<message:message code='alertCountryfromAccessControl' javaScriptEscape='true' />", "error", 'country');
		return false;
	}
	if(updateRestrict == 'Y' && (stringHasValue(accountOfficer.value)) && (stringHasValue(country.value)) && (!stringHasValue(leBook.value))){
		showAlert("<message:message code='leBook' javaScriptEscape='true' />", "<message:message code='alertLEBookfromAccessControl' javaScriptEscape='true' />", "error", 'leBook');
		return false;
	}
	if(updateRestrict == 'Y' && (stringHasValue(accountOfficer.value)) && (!stringHasValue(country.value)) && (stringHasValue(leBook.value))){
		showAlert("<message:message code='country' javaScriptEscape='true' />", "<message:message code='alertCountryfromAccessControl' javaScriptEscape='true' />", "error", 'country');		
		return false;
	}
	if(document.getElementById('lstVisinUsersStatus').value =='-1'){
		document.getElementById('lstVisinUsersStatus').value = '0';
		$('#lstVisinUsersStatus').trigger("liszt:updated");
	}
	return true;
}
function fnAdd(){
	if(fnValidateAdd()){
		if(document.getElementById('lstVisinUsersStatus').value != 0){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertAdditionofonlyactiverecordisallowed' javaScriptEscape='true' />", "error", 'lstVisinUsersStatus');			
			return;
		}
		var selPhoto = document.getElementById('file').value;
		if(stringHasValue(selPhoto)){
		 if(selPhoto != dbFileName){
			document.getElementById('isProilePictureChange').value = true;
		 }
		}		
		fnSubmitFormLocal("addVisionUsers.html");
		
	}
}
function fnModify(){
	if(fnValidate()){
		if(dbStatus == 9 && document.getElementById('lstVisinUsersStatus').value == 9){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertCannotmodifyadeletedrecord' javaScriptEscape='true' />", "error", 'lstVisinUsersStatus');			
			return false;
		}
		if(document.getElementById('lstRecordIndicator').value == 3){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertDeletePendingrecordscannotbemodified' javaScriptEscape='true' />", "error", 'lstVisinUsersStatus');
			return false;
		}
		if(document.getElementById('lstVisinUsersStatus').value == 9){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertDeleteStatuscannotbesetthroughModifyoption' javaScriptEscape='true' />", "error", 'lstVisinUsersStatus');
			return false;
		}
		if ((!(dbStatus == 0)) && (!(document.getElementById('lstVisinUsersStatus').value == 0))){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertModifyallowedonlyforActiveRecord' javaScriptEscape='true' />", "error", 'lstVisinUsersStatus');
			return false;
		}
		if(document.getElementById('lstRecordIndicator').selectedItem && document.getElementById('lstRecordIndicator').value == 2 
				&& document.getElementById('lstVisinUsersStatus').selectedItem && (document.getElementById('lstVisinUsersStatus').value == 1 
						|| document.getElementById('lstVisinUsersStatus').value == 9 || document.getElementById('lstVisinUsersStatus').value == 2)){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertOnlyactiverecordisallowedforAddPending' javaScriptEscape='true' />", "error", 'lstVisinUsersStatus');
			return false;
		}
		if(document.getElementById('lstRecordIndicator').selectedItem && document.getElementById('lstRecordIndicator').value == -1 
				&& document.getElementById('lstVisinUsersStatus').value != 0){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertAdditionofonlyactiverecordisallowed' javaScriptEscape='true' />", "error", 'lstVisinUsersStatus');
			return false;
		}
		var selPhoto = document.getElementById('file').value;
		if(stringHasValue(selPhoto)){
		 if(selPhoto != dbFileName){
			document.getElementById('isProilePictureChange').value = true;
		 }
		}
		fnSubmitFormLocal("modifyVisionUsers.html");
	}
}
function fnDelete(){
	if(fnValidate()){
		if (dbStatus == 9){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertRecordhasalreadybeendeleted' javaScriptEscape='true' />", "error", '');
			return false;
		}
		fnSubmitFormLocal("deleteVisionUsers.html");
	}
}
function fnApprove(){
	if(fnValidate()){
		fnSubmitFormLocal("approveVisionUsers.html");
	}
}
function fnReject(){
	if(fnValidate()){
		fnSubmitFormLocal("rejectVisionUsers.html");
	}
}
function fnSubmitFormLocal(action){
	disableKeyFields(false);
	if (isIE () == 8 || isIE () == 9 || isIE () == 10) {
		  if (frmVisionUsers.encoding) frmVisionUsers.setAttribute('encoding', 'multipart/form-data');
	    }else{
		  if (frmVisionUsers.enctype) frmVisionUsers.setAttribute('enctype', 'multipart/form-data');
		}
	var queryString='';
	queryString = $("#frmVisionUsers").serialize();
    var fd = new FormData();    
	fd.append('file', $('#file')[0].files[0]);
	if(ajx_req1){
	  	ajx_req1.abort();
   	}
    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1=$.ajax({
      url:  ""+action+"?"+queryString,
      data: fd,
      processData: false,
      contentType: false,
      type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
      beforeSend: function (){
		     showProgressBar();
	 	 },complete: function (){
	 		if($('#gridtableID_wrapper').length>0){
	 			if(table){
	 				if(table.length>0){
	 					table.fnAdjustColumnSizing(false);
	 					var t = setTimeout(function () { table.fnAdjustColumnSizing(false);}, 100);
	 				}
	 			}
	 			if(buildScheduleDetailsDataT){
	 				if(buildScheduleDetailsDataT.length>0){
	 					buildScheduleDetailsDataT.fnAdjustColumnSizing(false);
	 					var t = setTimeout(function () { buildScheduleDetailsDataT.fnAdjustColumnSizing(false);}, 100);
	 				}
	 			}
	 		}
	 		if(!Ext.getCmp('west-panel').collapsed){
	 			Ext.getCmp('west-panel').toggleCollapse();
	 		}
   		hideProgressBar();
		 },success: function(output) {
		 	 if(output!="" && output!="0"){
			 	 var el = document.createElement( 'div' );
	             el.innerHTML = output;
	             var out1 = $(el).find('#center').html();
	             var out2 = $(el).find('#footer').html();
	             var out3 = $(el).find('#getScript').html();
	   	      	 $('#getScript').html(out3);
	             document.getElementById('partfooter').style.display='block';
	   	      	 $('#center').html(out1);
	   	    	 testScript(); 
	   	      	 document.getElementById('north').style.display='block';
	   	      	 document.getElementById('partitle').style.display='block';
		      }
			}
	  });
	/* disableKeyFields(false);
	document.frmVisionUsers.method="POST";
 	if (isIE () == 8 || isIE () == 9 || isIE () == 10) {
	  if (frmVisionUsers.encoding) frmVisionUsers.setAttribute('encoding', 'multipart/form-data');
    }else{
	  if (frmVisionUsers.enctype) frmVisionUsers.setAttribute('enctype', 'multipart/form-data');
	}
 	document.getElementById("frmVisionUsers").submit();
 	showProgressBar(); */
}
function checkBoxDisableYes(chkObj,updateField){
	var name = chkObj.id;
	document.getElementById(name).value="";
	document.getElementById(name).value="N";
	document.getElementById(updateField).value="N";
}
function fnClearCheckBox(chkObj){
   document.getElementById(chkObj).value="";
   document.getElementById(chkObj).value="Y";
}
function checkBoxDisableNo(chkObj,updateField){
	   var name = chkObj.id;
	   document.getElementById(name).value="";
	   document.getElementById(name).value="Y";
	   document.getElementById(updateField).value="Y";
}
function unHideGrid(){
	document.getElementById("divUpDateRestrict").style.display='block';
	$('#lstGcidaccess').addClass('chosen-select');
	$('#lstSbuCode').addClass('chosen-select');
	
	  var config = {
		      '.chosen-select'           : {},
		      '.chosen-select-deselect'  : {allow_single_deselect:true},
		      '.chosen-select-no-single' : {disable_search_threshold:10},
		      '.chosen-select-no-results': {no_results_text:'Oops, nothing found!'},
		      '.chosen-select-width'     : {width:"95%"}
		    }
		    for (var selector in config) {
		      $(selector).chosen(config[selector]);
		    }
}
function hideGrid(){
	document.getElementById("divUpDateRestrict").style.display='none';
}
function fnSubmitVU(){
	var output=document.getElementById('lightcontent').innerHTML;
	sessionStorage.setItem("popup",output);
	fnSubmitFormLocal("queryVisionUsers.html");
}
function createMailId(){
	var mailid=  document.frmVisionUsers.txtUserLoginId.value;
	if(stringHasValue(mailid))
		document.frmVisionUsers.txtUserEmailId.value = mailid+"@sunoida.com";
}
/* function fnValidatePassword(){
	var logPassword = document.getElementById("txtLoginPassword").value
	if(logPassword != ""){
		if(logPassword.length < 8){
			$.msgBox({
			    title:"<message:message code='password' javaScriptEscape='true' />",
			    content:"<message:message code='alertPasswordRequiresMinimum8Characters' javaScriptEscape='true' />",
			    type:"error"
			});			
			return false;
		}
	}
	return true;
} */
function passwordChangeEvent(){
	document.getElementById("isPasswordChanged").value = "true";
}
/* function changePassword(){
	if(document.getElementById("txtLoginPassword").value != ""){
		document.getElementById("txtLoginPassword").value = "";
		document.getElementById("isPasswordChanged").value = "true";
	}
} */
function fnVisionOucLocal1(txtVisionOuc, txtVisionOucDesc, txtCountry, txtLeBook,title){
	
	var query = " SELECT VISION_OUC, OUC_DESCRIPTION FROM "+
	" (SELECT DISTINCT OUC_LEVEL_05 VISION_OUC, OUC_LEVEL_05_DESCRIPTION OUC_DESCRIPTION FROM OUC_EXPANDED WHERE OUC_LEVEL_05_STATUS = 0 "+
 " UNION "+
 " SELECT DISTINCT OUC_LEVEL_04 VISION_OUC, OUC_LEVEL_04_DESCRIPTION OUC_DESCRIPTION FROM OUC_EXPANDED WHERE OUC_LEVEL_04_STATUS = 0 "+
 " UNION "+
 " SELECT DISTINCT OUC_LEVEL_03 VISION_OUC, OUC_LEVEL_03_DESCRIPTION OUC_DESCRIPTION FROM OUC_EXPANDED WHERE OUC_LEVEL_03_STATUS = 0 "+
 " UNION "+
 " SELECT DISTINCT OUC_LEVEL_02 VISION_OUC, OUC_LEVEL_02_DESCRIPTION OUC_DESCRIPTION FROM OUC_EXPANDED WHERE OUC_LEVEL_02_STATUS = 0 "+
 " UNION "+
 " SELECT DISTINCT OUC_LEVEL_01 VISION_OUC, OUC_LEVEL_01_DESCRIPTION OUC_DESCRIPTION FROM OUC_EXPANDED WHERE OUC_LEVEL_05_STATUS = 0 "+
 " UNION "+
 " SELECT DISTINCT VISION_OUC VISION_OUC, OUC_DESCRIPTION OUC_DESCRIPTION FROM OUC_EXPANDED WHERE OUC_STATUS = 0)x "+
 " WHERE VISION_OUC != 'ZZ99000000' ";
	//var query = "SELECT VISION_OUC, OUC_DESCRIPTION FROM OUC_CODES WHERE OUC_STATUS = 0";
	
	var country = document.getElementById(txtCountry).value;
	var leBook = document.getElementById(txtLeBook).value;
	var oucAttribute = document.getElementById(txtVisionOuc).value;
		
	if(stringHasValue(leBook)){
		query =  query+" AND LE_BOOK = ___"+leBook+"--- ";
	} 
	if(stringHasValue(country)){
		query =  query+" AND COUNTRY = ___"+country+"--- "; 
	}
	if(stringHasValue(oucAttribute)){
		query =  query+" AND VISION_OUC LIKE ___"+oucAttribute+"---! ";
	}
	query = query + " ORDER BY VISION_OUC";
	fnQueryString(txtVisionOuc,'',txtVisionOucDesc, "<message:message code='visionOUC'/>", "<message:message code='description'/>", '', title, query, 0);		
}
function fnProductsLocal(txtProduct, txtProductDesc, title){
	
	var query = "SELECT PRODUCT, PRODUCT_DESCRIPTION FROM PRODUCT_CODES WHERE PRODUCT_STATUS = 0";
	
	var productAttribute = document.getElementById(txtProduct).value;
		
	if(stringHasValue(productAttribute)){
		query =  query+" AND PRODUCT LIKE ___"+productAttribute+"---!";
	}
	query = query + " UNION SELECT PRODUCT_ATTRIBUTE, PRODUCT_ATTR_DESCRIPTION FROM PRODUCT_ATTRIBUTES WHERE PRODUCT_ATTR_STATUS = 0 "
	query = query + " ORDER BY PRODUCT";
	fnQueryString(txtProduct,'',txtProductDesc, "<message:message code='product'/>", "<message:message code='description'/>", '', title, query, 0);		
}
function fnAccountOffiers(){
	var c=$('#lightcontent').attr('class');
    if(c=='white_overlaycontent'){
    	$(".slidingDiv").slideToggle();
        $(this).toggleClass("expanded");
       
        if(screen.height<=768){
        	$('.white_overlaycontent').toggleClass("expand1");
        }else{
        	$('.white_overlaycontent').toggleClass("expand");
        }
    }
	var query = "SELECT COUNTRY, LE_BOOK, ACCOUNT_OFFICER FROM ACCOUNT_OFFICERS WHERE AO_STATUS = 0 ";
	var country = document.getElementById("txtCountry").value;
	var leBook = document.getElementById("txtLeBook").value;
	var accountOfficer = document.getElementById("txtAccountOfficer").value;
	if(leBook != null && stringHasValue(leBook)){
		query =  query+" AND LE_BOOK LIKE ___"+leBook+"--- ";
	}
	if(country != null && stringHasValue(country)){
		query =  query+" AND COUNTRY LIKE ___"+country+"--- ";
	}
	if(accountOfficer != null && stringHasValue(accountOfficer)){
		query =  query+" AND ACCOUNT_OFFICER LIKE ___"+accountOfficer+"---!"; 
	}
	query = query + " ORDER BY COUNTRY, LE_BOOK, ACCOUNT_OFFICER";
	var queryString='';
	var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
	queryString=queryString+'header1=Country';
	queryString=queryString+'&header3=Account Officer';
	queryString=queryString+'&header2=LE Book';
	queryString=queryString+'&numberOfCols=3';
	queryString=queryString+'&targetField1=txtCountry';
	queryString=queryString+'&targetField2=txtLeBook';
	queryString=queryString+'&targetFieldDesc=txtAccountOfficer';
	queryString=queryString+'&makerName=Account Officer';
	queryString=queryString+'&query='+query;
	queryString=queryString+'&csrfPreventionSalt='+saltToken;
	//window.open('MagnifierWindow.html?'+queryString,"winpopup","directories=no,location=no,menubar=no,resizable=no,status=no,toolbar=no,scrollbars=yes,width=500, height=620,top=100,left=75");

	 document.getElementById('lightcontentreview').style.display='block';
	 document.getElementById('fadecontentreview').style.display='block';
	 	
	     if(ajx_req1){
	 	  	ajx_req1.abort();
	    	}
		 $('.slidingDivreview').html('<img class="ajax-loader" src="images/loading.png"/>');
	 	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'MagnifierWindow.html?'+queryString,
	 		 	 type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	 		 	 async:false,
	 		 	  success: function(output) {
	 			 	 if(output!="" && output!="0"){
	 				 	 $('#lightcontentreview').html(output);
	 				 	 $('.slidingDiv1 > .display1').dataTable( {
	 		 		 		"scrollY":"450px",
	 		 		 		"scrollCollapse": false,
	 		 		 		"paging": false,
	 		 		 		"searching": false,
	 		 		 		"info": false,
	 		 		 		"ordering": false,
	 		 		 		"destroy": false
	 		 		 	     });	
	 			      }else{
	 			 		 $('#lightcontentreview').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/></p>');
	 			      }
	 	 			}
	 		  });
}
function fnStaffIdsLocal(txtStaffId, txtName, txtStfCountry, txtStfLeBook,title){
	var staffId = document.getElementById(txtStaffId).value;
	var query = "SELECT STAFF_ID, STAFF_NAME,COUNTRY,LE_BOOK,COUNTRY as Staff_Country,LE_BOOK as  Staff_LeBook FROM STAFF_ID WHERE STF_STATUS = 0";
	var country = document.getElementById("txtCountry").value;
	var leBook = document.getElementById("txtLeBook").value;
	if(leBook != null && stringHasValue(leBook)){
		query =  query+" AND LE_BOOK LIKE ___"+leBook+"--- ";
	}
	if(country != null && stringHasValue(country)){
		query =  query+" AND COUNTRY LIKE ___"+country+"--- ";
	}
	if(stringHasValue(staffId)){
		query =  query+" AND STAFF_ID LIKE ___"+staffId+"---! ";
	}
	query = query + " ORDER BY STAFF_ID";
	fnQueryString1('txtStfCountry','txtStfLeBook','txtStaffId','txtStaffName', "<message:message code='country'/>", "<message:message code='leBook'/>","<message:message code='staffId'/>", "<message:message code='name'/>", title, query, 6);
}
function fnQueryString1(targetField1, targetField2, targetField3, targetFieldDesc, header1, header2, header3, header4, title, query, numberOfCol){
	
	var queryString = '';
	var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
	queryString=queryString+'header1='+header1;
	queryString=queryString+'&header2='+header2;
	queryString=queryString+'&header3='+header3;
	queryString=queryString+'&header4='+header4;
	
	if(parseInt(numberOfCol)>0){
		queryString=queryString+'&numberOfCols='+numberOfCol;
	}

	queryString=queryString+'&targetField1='+targetField1;
	queryString=queryString+'&targetField2='+targetField2;
	queryString=queryString+'&targetField3='+targetField3;
	queryString=queryString+'&targetFieldDesc='+targetFieldDesc;

	
	queryString=queryString+'&makerName='+title;
	if(width1 != '')
		queryString=queryString+'&coumnOneWidth='+width1;

	if(width2 != '')
		queryString=queryString+'&coumnTowWidth='+width2;

	if(width3 != '')
		queryString=queryString+'&coumnThreeWidth='+width3;	

	var width4 = '';
	if(width4 != '')
		queryString=queryString+'&coumnFourWidth='+width4;	
	
		queryString=queryString+'&query='+query;
		queryString=queryString+'&csrfPreventionSalt='+saltToken;
	
//	fnMagnifierContent();

	var c=$('#lightcontent').attr('class');
    if(c=='white_overlaycontent'){
    	$(".slidingDiv").slideToggle();
        $(this).toggleClass("expanded");
       
        if(screen.height<=768){
        	$('.white_overlaycontent').toggleClass("expand1");
        }else{
        	$('.white_overlaycontent').toggleClass("expand");
        }
    }
	if(ajx_req1){
		ajx_req1.abort();
	}
	$('.slidingDivreview').html('<img class="ajax-loader" src="images/loading.png"/>');
    	fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'MagnifierWindow1.html?'+queryString,
		type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		async:false,
		success: function(output) {
			if(output!="" && output!="0"){
		 		$('#lightcontentreview').html(output);
		 		 $('.slidingDiv1 > .display1').dataTable( {
		 		 		"scrollY":"450px",
		 		 		"scrollCollapse": false,
		 		 		"paging": false,
		 		 		"searching": false,
		 		 		"info": false,
		 		 		"ordering": false,
		 		 		"destroy": false
		 		 	     });	
	    	}else{
		 		$('#lightcontentreview').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/></p>');
	    	}
		}
	  });
}
function fnUPloaFile(){
	var visionId = document.getElementById('txtVisionId').value;
	if(visionId !="")
		$('#file').trigger('click');
}
function fnClearLegalVehicle(){
	if(!stringHasValue(document.getElementById('txtLegalVehicle').value)){
		document.getElementById('txtLvDescription').value = "";	
	}
}
function load_image(id,ext)
{
   if(validateExtension(ext) == false)
   {
      showAlert("<message:message code='profilePicture' javaScriptEscape='true' />", "<message:message code='alertUploadOnlyJPEGOrJPGOrPNGformat' javaScriptEscape='true' />", "error", '');      
      document.getElementById("file").focus();
      return;
   }
   readURL(id);
   var filename = $('#file').val();
   document.getElementById("fileNmae").value =filename;    
}

function validateExtension(v)
{
      var allowedExtensions = new Array("jpg","JPG","jpeg","JPEG","png","PNG");
      for(var ct=0;ct<allowedExtensions.length;ct++)
      {
          sample = v.lastIndexOf(allowedExtensions[ct]);
          if(sample != -1){return true;}
      }
      return false;
}
function readURL(input) {
    if (input.files && input.files[0]) {
        var reader = new FileReader();
        reader.onload = function (e) {
            $('#imagePreview').attr('src', e.target.result);
        }
        reader.readAsDataURL(input.files[0]);
    }
}
$(document).ready(function() {

	var cenH=$('#center').parent().height();
	var mvH=0;
	if($('#divMakerVerifierInner').length>0){
		mvH=$('#divMakerVerifierInner').height();
	}
	var dataH=cenH - mvH+"px";
	$('#mainDiv').css('height',dataH);
	
	$('#lstGcidaccess').addClass('chosen-select');
	$('#lstSbuCode').addClass('chosen-select');
	  var config = {
		      '.chosen-select'           : {},
		      '.chosen-select-deselect'  : {allow_single_deselect:true},
		      '.chosen-select-no-single' : {disable_search_threshold:10},
		      '.chosen-select-no-results': {no_results_text:'Oops, nothing found!'},
		      '.chosen-select-width'     : {width:"95%"}
		    }
		    for (var selector in config) {
		      $(selector).chosen(config[selector]);
		    }
	  var getAccess="<%=vObjMain.getPrdAppAccess()%>";
	if(stringHasValue(getAccess)){
		var accessArr= getAccess.split(',');
		$('#lstPrdAppAccess').val(accessArr).trigger('liszt:updated');
	}
});
function fnUnlockUser(){
	if(fnValidate()){ 
		if(dbStatus == 9 && document.getElementById('lstVisinUsersStatus').value == 9){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertCannotmodifyadeletedrecord' javaScriptEscape='true' />", "error", 'lstVisinUsersStatus');			
			return false;
		}
		if(document.getElementById('lstRecordIndicator').value == 3){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertDeletePendingrecordscannotbemodified' javaScriptEscape='true' />", "error", 'lstVisinUsersStatus');
			return false;
		}
		if(document.getElementById('lstVisinUsersStatus').value == 9){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertDeleteStatuscannotbesetthroughModifyoption' javaScriptEscape='true' />", "error", 'lstVisinUsersStatus');
			return false;
		}
		if ((!(dbStatus == 0)) && (!(document.getElementById('lstVisinUsersStatus').value == 0))){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertModifyallowedonlyforActiveRecord' javaScriptEscape='true' />", "error", 'lstVisinUsersStatus');
			return false;
		}
		if(document.getElementById('lstRecordIndicator').selectedItem && document.getElementById('lstRecordIndicator').value == 2 
				&& document.getElementById('lstVisinUsersStatus').selectedItem && (document.getElementById('lstVisinUsersStatus').value == 1 
						|| document.getElementById('lstVisinUsersStatus').value == 9 || document.getElementById('lstVisinUsersStatus').value == 2)){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertOnlyactiverecordisallowedforAddPending' javaScriptEscape='true' />", "error", 'lstVisinUsersStatus');
			return false;
		}
		if(document.getElementById('lstRecordIndicator').selectedItem && document.getElementById('lstRecordIndicator').value == -1 
				&& document.getElementById('lstVisinUsersStatus').value != 0){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertAdditionofonlyactiverecordisallowed' javaScriptEscape='true' />", "error", 'lstVisinUsersStatus');
			return false;
		}
		var selPhoto = document.getElementById('file').value;
		if(stringHasValue(selPhoto)){
			if(selPhoto != dbFileName){
				document.getElementById('isProilePictureChange').value = true;
			}
		}
		fnSubmitFormLocal("unlockVisionUsers.html");
	 } 
}
</script>
<div id="mainDiv">
<form  name="frmVisionUsers" id="frmVisionUsers" encoding ="multipart/form-data" enctype="multipart/form-data">
<input  type="hidden" id="isPasswordChanged" name="passwordChanged" value="false"/>
<input type="hidden" id="idPreviousActionType" name="previousActionType"/>
<input type="hidden" name="dateCreation" value="<%=vObjMain.getDateCreation()%>"/>
<input type="hidden" name="dateLastModified" value="<%=vObjMain.getDateLastModified()%>"/>
<input type="hidden" name="maker" value="<%=vObjMain.getMaker()%>"/>
<input type="hidden" name="csrfPreventionSalt" id="txtCsrfPreventionSalt" value="<c:out value='${csrfPreventionSalt}'/>"/>
<input type="hidden" name="verifier" value="<%=vObjMain.getVerifier()%>"/>

 <table  class="tid" border="0" id="tableID"  width="100%" cellpadding="0" cellspacing="1">
	<tr>
		<td><message:message code="recordIndicator" /></td>
		<td>
		<select  name="recordIndicator" id="lstRecordIndicator" style="width:308px;" class='chosen-select'>
			<option selected value="-1"><message:message code="select" /></option>
			<% for (Ctr = 0; Ctr < arrListRecordIndicator.size(); Ctr++){
			vObjNumTab = (NumSubTabVb) arrListRecordIndicator.get(Ctr);
			if (vObjMain.getRecordIndicator()== vObjNumTab.getNumSubTab()){%>
			<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
			<%}else{%>
			<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
			<%}}%>
		</select>
		</td>
	</tr>
	<tr>
		<td id="tdID"><message:message code="status" /></td>
		<td id="tdID">
			<select  name="userStatus" id="lstVisinUsersStatus" style="width:308px;" class='chosen-select'>
			<option value="-1"><message:message code="select" /></option>
			<% for (Ctr = 0; Ctr < arrListTableStatus.size(); Ctr++){
			vObjNumTab = (NumSubTabVb) arrListTableStatus.get(Ctr);
			if (vObjMain.getUserStatus()== vObjNumTab.getNumSubTab()){%>
			<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
			<%}else{%>
			<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
			<%}}%>
			</select>
		</td>
	</tr>
	<tr>
		<td id="tdID"><message:message code="visionId" />&nbsp;<span style="color:red;">*</span></td>
		<td id="tdID">
			<% String lVisionId = ""; if(vObjMain.getUserStatus() != -1 ){  lVisionId = String.valueOf(vObjMain.getVisionId());}%>
			<input class=" x-form-text x-form-field" value="<%=lVisionId %>" maxlength="6" 
			onkeypress="return blockNonNumbers(this, event, false, false);" onKeyUp="blockNonNumbers(this, event, false, false);" 
			id="txtVisionId" type="text" autocomplete="off" name="visionId" style="width: 300px;text-align: right;" >
			
			<%if(unSuccessCnt >= 4){%>
				<!-- <input title="Get AD" class="msgButtonNew" name="Unlock" value="Unlock User" style="font-weight: bold;background: darkred;" onclick="fnUnlockUser()"/> -->
				<a class="msgButton" style="text-align: center;cursor: pointer;text-decoration: none; padding-left: 10px" onclick="fnUnlockUser();" href="#">Unlock User</a>
			<%}%>
			
		</td>
	</tr>
	<tr>
		<td id="tdID"><message:message code="userLoginId" /></td>
		<td id="tdID">
			<input maxlength="30" class=" x-form-text x-form-field" id="txtUserLoginId" value="<%=vObjMain.getUserLoginId()%>" 
			onkeypress="return isValidLoginId(event,this)" onblur="isValidLoginId(event,this)"  onchange="createMailId();" 
			type="text" size="20" autocomplete="off" 
			name="userLoginId" style="width: 300px;" >
		</td>
	</tr>
	<%-- <tr>
		<td id="tdID"><message:message code="password" /></td>
		<td id="tdID">
			<input maxlength="10" class=" x-form-text x-form-field" id="txtLoginPassword" value="<%=vObjMain.getLogInPassWord()%>" 
			type="password" size="20" autocomplete="off" name="logInPassWord" style="width: 300px;" onBlur="fnValidatePassword()" 
			onchange="passwordChangeEvent()" >
		</td>
	</tr> --%>
	<tr>
		<td id="tdID"><message:message code="userName" /></td>
		<td id="tdID">
			<input class=" x-form-text x-form-field" type="text" size="20" autocomplete="off" name="userName" style="width: 300px;"
			maxlength="45" id="txtUserName"  value="<%=vObjMain.getUserName()%>" 
			onkeypress="return isValidLoginName(event,this)" onblur="isValidLoginName(event,this)">
		</td>
	</tr>
	<tr>
		<td id="tdID"><message:message code="userMailId" /></td>
		<td id="tdID">
			<input maxlength="60" id="txtUserEmailId" value="<%=vObjMain.getUserEmailId()%>"  class=" x-form-text x-form-field" 
			onkeypress="return isValidLoginId(event,this)" onblur="isValidLoginId(event,this)"
			type="text" size="20" autocomplete="off" name="userEmailId" style="width: 300px;">
		</td>
	</tr>
	<tr>
		<td id="tdID"><message:message code="lastActivityDate" /></td>
		<td id="tdID">
			<input maxlength="19" class="x-form-text x-form-field" type="text"  autocomplete="off" 
			 id="txtLastActivityDate" readonly="readonly" value="<%=vObjMain.getLastActivityDate()%>" name="lastActivityDate" style="width: 300px;background-color:white">
		</td>
		</tr>
		<tr>
		<td id="tdID"><message:message code="userStatusDate" /></td>
		<td id="tdID">
			<input maxlength="19" class="x-form-text x-form-field" value="<%=vObjMain.getUserStatusDate()%>" id="txtUserStatusDate" 
			type="text" readonly="readonly"  autocomplete="off" name="userStatusDate" style="width: 300px;background-color:white">
		</td>
		</tr>
	<tr>
		<td id="tdID"><message:message code="userGroup" /></td>
		<td id="tdID"> 
			<select  name="userGroup" id="lstUserGroup" style="width:308px;" class='chosen-select'>
			<option value="-1"><message:message code="select" /></option>
			<% for (Ctr = 0; Ctr < arrListUserGroup.size(); Ctr++){
			vObjAlphaTab = (AlphaSubTabVb) arrListUserGroup.get(Ctr);
			if (vObjMain.getUserGroup().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
			<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
			<%}else{%>
			<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
			<%}}%>
			</select>
		</td>
		<td style="padding-top:5px;width: 195px !important;"><message:message code="userProfile" /></td>
		<td id="tdID"> 
			<select  name="userProfile" id="lstUserProfile" style="width:308px;" class='chosen-select'>
			<option value="-1"><message:message code="select" /></option>
			<% for (Ctr = 0; Ctr < arrListUserProfile.size(); Ctr++){
			vObjAlphaTab = (AlphaSubTabVb) arrListUserProfile.get(Ctr);
			if (vObjMain.getUserProfile().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
			<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
			<%}else{%>
			<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
			<%}}%>
			</select>
		</td>
	</tr>
	<tr>
		<td id="tdID"><message:message code="enableWidgets" /></td>
		<td id="tdID"> 
	       	<input type="radio" onClick="checkBoxDisableNo(this,'txtEnableWidgets_yes');" onChange="checkBoxDisableNo(this,'txtEnableWidgets_yes')" name="enableWidgets" id="txtEnableWidgets_yes" <%if("Y".equalsIgnoreCase(vObjMain.getEnableWidgets())){ %>checked="checked" value="Y"<%}%>>
	        <label for="txtEnableWidgets_yes"><span></span><message:message code="yes" /></label>
	       	<input type="radio" onClick="checkBoxDisableYes(this,'txtEnableWidgets_yes');" onChange="checkBoxDisableYes(this,'txtEnableWidgets_yes')" name="enableWidgets" id="txtEnableWidgets_no" <%if("N".equalsIgnoreCase(vObjMain.getEnableWidgets())){ %>checked="checked" value="N"<%}%>>
	       	<label for="txtEnableWidgets_no"><span></span><message:message code="no" /></label>
		</td>
	</tr>
	<tr>
		<td>Application Access</td>
		<td>
		<select  name="prdAppAccess" id="lstPrdAppAccess" style="width:308px;" class='chosen-select' multiple>
			<%-- <option selected value="-1"><message:message code="select" /></option> --%>
			<% for (Ctr = 0; Ctr < arrListPrdAppAccess.size(); Ctr++){
			vObjAlphaTab = (AlphaSubTabVb) arrListPrdAppAccess.get(Ctr);
			if (vObjMain.getUserProfile().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
			<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
			<%}else{%>
			<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
			<%}}%>
		</select>
		</td>
	</tr>
	<tr >
	<td colspan="6" id="tdID"><hr id="hrcol">
</td>
	</tr>
	<tr>
		<td id="tdID"><message:message code="accessControl" /></td>
		<td id="tdID"> 
	       	<input type="radio" onClick="checkBoxDisableNo(this,'txtUpdateRestriction_yes'); unHideGrid()" onChange="checkBoxDisableNo(this,'txtUpdateRestriction_yes'))" name="updateRestriction" id="txtUpdateRestriction_yes" <%if("y".equalsIgnoreCase(vObjMain.getUpdateRestriction())){ %>checked="checked" value="Y"<%}%>>
	        <label for="txtUpdateRestriction_yes"><span></span><message:message code="yes" /></label>
	       	<input type="radio" onClick="checkBoxDisableYes(this,'txtUpdateRestriction_yes'); hideGrid();" onChange="checkBoxDisableYes(this,'txtUpdateRestriction_yes')" name="updateRestriction" id="txtUpdateRestriction_no" <%if(!"y".equalsIgnoreCase(vObjMain.getUpdateRestriction())){ %>checked="checked" value="N"<%}%>>
	        <label for="txtUpdateRestriction_no"><span></span><message:message code="no" /></label>
		</td>
	</tr>
	 
	 <div  id="te" class="x-plain-body x-plain-body-noheader">
		<div class="x-panel" >
			<div class="x-panel-header x-unselectable" id="Prof_text">
				<span class="x-panel-header-text"><message:message code="profilePicture" /></span>
			</div>
				<div class="x-panel-bwrap" >
				<div class="x-panel-body">
					<div id="pic" style="text-align: center;padding-top: 10px;padding-bottom: 10px;">
						<span style="text-align:center;color:#273270;"><message:message code="uploadProfilePicture" /></span><br/>

							<% if(vObjMain.getFileNmae()!=""){%>
								<img style="margin-top:5px;margin-bottom:10px;" id="imagePreview" src="images/<%=vObjMain.getFileNmae() %>" width=110 height=113 >
							<%}else{%>
								<img style="margin-top:5px;margin-bottom:10px;" id="imagePreview" src="images/profile_image.png" width=110 height=113 >
							<%}%>
						<br/>
						<label for="file" class="msgButton" style="margin-top:10px !important;margin-bottom:10px !important; text-align: center !important; cursor: pointer  !important;"><message:message code="changePicture" /></label>
						<input type="file" id="file" name="file" style="display:none" accept="image/x-png, image/gif, image/jpeg" onChange="load_image(this,this.value)"/>
				 		<input type="hidden" name="fileNmae" id="fileNmae" value="<%=vObjMain.getFileNmae() %>"/>
				 		<input type="hidden" name="proilePictureChange" id="isProilePictureChange"/>
				 	</div>
				</div>
			</div>
		</div>
	</div>
  	</table>
  	
  	<div id="divUpDateRestrict" style="display: none;">
	<table border="0"  class="tid" id="tableID2"  width="100%" cellpadding="0" cellspacing="1">
	<tr>		
		<td  style="padding-top:5px;width: 195px !important;"><message:message code="legalVehicle" /></td>
		<td id="tdID">
			<input class=" x-form-text x-form-field" value="<%=vObjMain.getLegalVehicle()%>" type="text" id="txtLegalVehicle"  
			onkeypress="return blockNonNumbers(this, event, false, false);" onblur="blockNonNumbers(this, event, false, false);fnClearLegalVehicle();"
			autocomplete="off" maxlength="5" name="legalVehicle" style="width: 300px;">
			<img src="images/nav_screen_23.png" class="magimg" style="cursor: pointer;" onclick="fnLegalVehicle('txtLegalVehicle','txtLvDescription','<message:message code="legalVehicle" />')"/>
		</td>
		<td id="tdID"><message:message code="description" /></td>
		<td id="tdID"> 
			<input class=" x-form-text x-form-field" type="text" value="<%=vObjMain.getLegalVehicleDesc()%>" 
			autocomplete="off" name="legalVehicleDesc" id="txtLvDescription" style="width: 300px;" readonly="readonly">
		</td>
	</tr>
	<tr>		
		<td id="tdID"><message:message code="country" /></td>
		<td id="tdID"> 
			<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="country" style="width: 300px; text-transform: uppercase" 
			maxlength="2" id="txtCountry" value="<%=vObjMain.getCountry()%>" onkeyup="return fnEnterOnlyAlpha(event,this);" onkeypress="return fnEnterOnlyAlpha(event,this);" 
			onBlur="fnEnterOnlyAlpha(event, this);">
			<img src="images/nav_screen_23.png" style="cursor: pointer;" class="magimg" onclick="fnCountryLeBook('txtCountry', 'txtLeBook', '', '<message:message code='countryLEBook' />')"/>
		</td>
		<td id="tdID"><message:message code="leBook" /></td>
		<td id="tdID">
			<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="leBook" style="width: 300px;"
			maxlength="2" id="txtLeBook" value="<%=vObjMain.getLeBook()%>" onkeypress="return blockNonNumbers(this, event, false, false);" onblur="blockNonNumbers(this, event, false);">
			<img src="images/nav_screen_23.png" class="magimg" style="cursor: pointer;"  onclick="fnCountryLeBook('txtCountry', 'txtLeBook', '', '<message:message code='countryLEBook' />')"/>
		</td>
	</tr>
	<tr>
	<td id="tdID"><message:message code="regionProvince" /> </td>
		<td id="tdID"> 
			<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="regionProvince" style="width: 300px;text-transform: uppercase;" 
			maxlength="10" id="txtRegionProvince" value="<%=vObjMain.getRegionProvince()%>" 
			onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);"  onBlur="fnEnterAlphaNumber(event, this);">
			<img src="images/nav_screen_23.png" class="magimg" style="cursor: pointer;" onclick="fnRegionProvince('txtRegionProvince','','11','<message:message code="regionProvince" />')"/> 
		</td>
		<td id="tdID"><message:message code="businessGroup" /></td>
		<td id="tdID"> 
			<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="businessGroup" style="width: 300px;text-transform: uppercase;" 
			maxlength="10" id="txtBusinessGroup" value="<%=vObjMain.getBusinessGroup()%>" 
			onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);"  onBlur="fnEnterAlphaNumber(event, this);">
			<img src="images/nav_screen_23.png" class="magimg" style="cursor: pointer;" onclick="fnOucAttribute('txtBusinessGroup','','13','<message:message code="businessGroup" />')"/>
		</td>
	</tr>
	<tr>		
		<td id="tdID"><message:message code="subuCode" /></td>
		<td id="tdID"> 
			<select name="sbuCode" id="lstSbuCode" style="width:308px;">
			<option value="-1"><message:message code="select" /></option>
			<% for (Ctr = 0; Ctr < arrListVisionSbu.size(); Ctr++){
			vObjAlphaTab = (AlphaSubTabVb) arrListVisionSbu.get(Ctr);
			if (vObjMain.getSbuCode().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
			<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
			<%}else{%>
			<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
			<%}}%>
			</select>
		</td>
		<td id="tdID"><message:message code="oucAttribute" /></td>
		<td id="tdID">
			<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="oucAttribute" style="width: 300px;text-transform: uppercase;" 
			maxlength="10" id="txtOucAttribute" value="<%=vObjMain.getOucAttribute()%>" 
			onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);"  onBlur="fnEnterAlphaNumber(event, this);">
			<img src="images/nav_screen_23.png" class="magimg" style="cursor: pointer;" onclick="fnVisionOucLocal1('txtOucAttribute','','txtCountry','txtLeBook','<message:message code="oucAttribute" />')"/>
		</td>
	</tr>
	<tr>		
		<td id="tdID"><message:message code="productSuperGroup" /></td>
		<td id="tdID"> 
		<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="productSuperGroup" style="width: 300px;text-transform: uppercase;" 
			maxlength="8" id="txtProductSuperGroup" value="<%=vObjMain.getProductSuperGroup()%>" 
			onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);"  onBlur="fnEnterAlphaNumber(event, this);">
		<img src="images/nav_screen_23.png" class="magimg" style="cursor: pointer;" onclick="fnProductAttribute('txtProductSuperGroup','','16','<message:message code="productSuperGroup" />')"/>
		</td>
		<td id="tdID"><message:message code="productAttribute" /></td>
		<td id="tdID"> 
			<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="productAttribute" style="width: 300px;text-transform: uppercase;" 
			maxlength="8" id="txtProductAttribute" value="<%=vObjMain.getProductAttribute()%>" 
			onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);"  onBlur="fnEnterAlphaNumber(event, this);">
			<img src="images/nav_screen_23.png" class="magimg" style="cursor: pointer;" onclick="fnProductsLocal('txtProductAttribute','','<message:message code="productAttribute" />')"/>
		</td>
	</tr>
	<tr>		
		<td id="tdID"><message:message code="accountOfficer" /></td>
		<td id="tdID"> 
			<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="accountOfficer" style="width: 300px;text-transform: uppercase;" 
			maxlength="15" id="txtAccountOfficer" value="<%=vObjMain.getAccountOfficer()%>" 
			onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);"  onBlur="fnEnterAlphaNumber(event, this);">
			<img src="images/nav_screen_23.png" class="magimg" style="cursor: pointer;" onclick="fnAccountOffiers()"/>
		</td>
		<td id="tdID"><message:message code="gcidAccess"/></td>
		<td id="tdID"> 
			 <select  id="lstGcidaccess" style="width:308px;" >
              <option selected value="-1" ><message:message code="select" /></option>
 	           <option  value = "Y" <%if("Y".equalsIgnoreCase(vObjMain.getGcidAccess()) && "Clear".equalsIgnoreCase(actionType) != true){ %> selected <%} %> ><message:message code="yes" /></option>
		       <option value = "N" <%if("N".equalsIgnoreCase(vObjMain.getGcidAccess()) && "Clear".equalsIgnoreCase(actionType) != true){ %> selected <%} %> ><message:message code="no" /></option>				
			 </select>
		</td>
	</tr>	
	</table>
	</div>
</form>
</div> 

<%if (actionType.equals("Clear") != true && (strSeverity == "S" || strSeverity == "")) {%>
 		<div width="100%" id="divMakerVerifier1">
		<div id="divMakerVerifierInner">
				<table border="0"  cellpadding="0" cellspacing="0"  id="makerTable1" width="98%">
					<tr style="background-color: #C9D8EB;">
						<td nowrap width="43.3%" style="padding-left:10px;padding-top:3px;padding-bottom:3px;">
							<b><message:message code="maker"/>&nbsp;&nbsp;&nbsp;:&nbsp;&nbsp;</b>
							<% if (vObjMain.getMaker() != 0){%> <%=vObjMain.getMaker()%> 
							<input type="hidden" name="htxtmainverifier" value="<%=vObjMain.getMaker()%>"/><%}%>					
						</td>
						<td nowrap width="33.3%" style="padding-top:3px;padding-bottom:3px;">
							<b><message:message code="name"/>&nbsp;:&nbsp;&nbsp;</b>
							<% if (vObjMain.getMaker() != 0){%> <%=vObjMain.getMakerName()%> <%}%>
							<input type="hidden" name="makerName" value="<%=vObjMain.getMakerName()%>"/>
						</td>
						<td nowrap style="float: right;padding-top:3px;padding-bottom:3px; padding-right: 10px;">
							<div style="width:190px;text-align: left;">
								<b><message:message code="dateCreated"/>&nbsp;&nbsp;:&nbsp;&nbsp;</b>
								<%=vObjMain.getDateCreation()%>
								<input type="hidden" name="dateCreation" value="<%=vObjMain.getDateCreation()%>"/>
							</div>
						</td>
					</tr>
			</table>
			<table border="0"  cellpadding="0" cellspacing="0"  id="makerTable1" width="98%">
					<tr style="background-color: #C9D8EB;">
					<td nowrap width="43.3%" style="padding-left:10px;padding-top:3px;padding-bottom:3px;">
						<b><message:message code="verifier" />&nbsp;:&nbsp;&nbsp;</b>
						<%if (vObjMain.getVerifier() != 0){%> <%=vObjMain.getVerifier()%> 
						<input type="hidden" name="htxtmainverifier" value="<%=vObjMain.getVerifier()%>"/><%}%>					
					</td>
					<td nowrap width="33.3%" style="padding-top:3px;padding-bottom:3px;">
						<b><message:message code="name" />&nbsp;:&nbsp;&nbsp;</b>
						<% if (vObjMain.getVerifier() != 0){%> <%=vObjMain.getVerifierName()%> <%}%>
						<input type="hidden" name="verifierName" value="<%=vObjMain.getVerifierName()%>"/>
					</td>
					<td nowrap style="float: right;padding-top:3px;padding-bottom:3px; padding-right: 10px;">
						<div style="width:190px;text-align: left;">
							<b><message:message code="dateModified" />&nbsp;:&nbsp;&nbsp;</b>
							<%=vObjMain.getDateLastModified()%>
							<input type="hidden" name="dateLastModified" value="<%=vObjMain.getDateLastModified()%>"/>
						</div>
					</td>
					</tr>
			</table>
		</div>
  </div>
<%}%>
<% if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length() > 0){
	if("F".equalsIgnoreCase(strSeverity)){%>
		<script>
		actionType = '<%=ValidationUtil.isValid(vObjMain.getPreviousActionType())? vObjMain.getPreviousActionType() : actionType%>';
		<%if(exceptionCode.getErrorCode()==16){%>
			actionType = 'Delete';
		<%}%>
			$.msgBox({
			    title:"Error",
			    content:"<%=strResult%>",
			    type:"error"
			});
		</script>	
<%}else if("S".equalsIgnoreCase(strSeverity)){%>
		<script>
			$.msgBox({
			    title:"Success",
			    content:"<%=strResult%>"
			});
			var limit = document.frmVisionUsers.elements.length;
			for (i=0;i<limit;i++) {
				document.frmVisionUsers.elements[i].disabled = true;
			}
		</script>
<%}}%>
<% if(!"Clear".equalsIgnoreCase(actionType) && (("S".equalsIgnoreCase(strSeverity)) || ("".equalsIgnoreCase(strSeverity)))){%>
<script type="text/javascript">
	disableKeyFields(true);
</script>
<% }%>

<script type="text/javascript">
	<%if("Clear".equalsIgnoreCase(actionType) || "Copy".equalsIgnoreCase(actionType)){%>
	$(function() {
		$('#txtLastActivityDate').datepick();
		$('#txtUserStatusDate').datepick();
    });
	<%}%>    
	if(accessControl != '' && accessControl == 'Y'){
		document.getElementById("divUpDateRestrict").style.display='block';
	}
	document.getElementById('idPreviousActionType').value = actionType;	
</script>

<div id="lightcontentreview" class="white_overlaycontentreview">
	<div class="wowwindow-controlbar">
<div onclick="lightclosereview();" title="<message:message code="clickToClose"/>" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>	
<span class="wowwindow-title"><message:message code="review" /></span>
	</div>
	<div class="slidingDivreview" style="display: block;background-color:#000;height:500px;width:560px;">
	</div>
</div>
<div id="fadecontentreview" class="black_overlaycontentreview"></div>
<div id="lightcontent" class="white_overlaycontent">
	<div class="wowwindow-controlbar">
		<div onclick="lightclose();" title="<message:message code="clickToClose"/>"  style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
		<div id="show_hide" title="<message:message code="clickToMinimize"/>" style="margin-top:5px;cursor:pointer;" class="x-tool x-tool-toggle "></div>
		<span class="wowwindow-title"><message:message code="userSetUpQuery" /></span>
	</div>
	<div class="slidingDiv" style="display: block;background-color:#000;height:500px;width:560px;">
	</div>
</div>
<div id="fadecontent" class="black_overlaycontent"></div>
<%if(queryPopupLength >2){%>
<script>
if( sessionStorage.getItem("popup")!=''){
	document.getElementById('lightcontent').style.display='block';
	document.getElementById('fadecontent').style.display='block';
	$("#lightcontent").html(sessionStorage.getItem("popup"));
	
	$(".slidingDiv").slideToggle();
    $(this).toggleClass("expanded");
    if(screen.height<=768){
    	$('.white_overlaycontent').toggleClass("expand1");
    }else{
    	$('.white_overlaycontent').toggleClass("expand");
    }
}
</script>
<%}%>
<script type="text/javascript">
    var config = {
      '.chosen-select'           : {},
      '.chosen-select-deselect'  : {allow_single_deselect:true},
      '.chosen-select-no-single' : {disable_search_threshold:10},
      '.chosen-select-no-results': {no_results_text:'Oops, nothing found!'},
      '.chosen-select-width'     : {width:"95%"}
    }
    for (var selector in config) {
      $(selector).chosen(config[selector]);
    }
  </script>