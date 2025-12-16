<%@page import="com.vision.util.ValidationUtil"%>
<%@include file="taglib_includes.jsp" %>
<%@include file="MagnifierFunction.jsp"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@page import="com.vision.wb.AccountOfficersWb"%>
<%@page import="com.vision.wb.VisionVariablesWb"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.vb.AccountOfficersVb"%>
<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@include file="StringUtils.jsp"%>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<%	/* JSP Variables Initialisation */
  	String actionType = "Clear";
  	String strMakerName       = "";
  	String strResult = "";
  	String strSeverity = "S";
  	int Ctr =0;
	String strVerifierName    = "";
	ExceptionCode exceptionCode = null;
	AccountOfficersVb accountOfficersVb = null;
	NumSubTabVb vObjNumTab   = null;
	AlphaSubTabVb vObjAlphaTab = null;
	ArrayList statusArrayC = null;
	ArrayList recordIArrayC = null;
	ArrayList aoAttribute1AC = null;
	ArrayList aoAttribute2AC = null;	
	HttpSession httpses = request.getSession();
	int queryPopupLength = -1;
	if(session.getAttribute("QueryPopupResult")!=null){
		String listResult =(String) session.getAttribute("QueryPopupResult");
		queryPopupLength = Integer.parseInt(listResult);
	}
	if(httpses.getAttribute("pageLoadValues") != null){
		List list = (ArrayList)httpses.getAttribute("pageLoadValues");
		System.out.println("list size:"+list.size());
		if (list != null && list.size()>0){
			statusArrayC = (ArrayList) list.get(0);
			System.out.println("statusArrayC size:"+statusArrayC.size());
			recordIArrayC = (ArrayList) list.get(1);
			System.out.println("recordIArrayC size:"+recordIArrayC.size());
			aoAttribute1AC = (ArrayList) list.get(2);
			System.out.println("aoAttribute1AC size:"+aoAttribute1AC.size());
			aoAttribute2AC = (ArrayList) list.get(3);
			System.out.println("aoAttribute2AC size:"+aoAttribute2AC.size());
		}		
	}
	if("Clear".equalsIgnoreCase(actionType)){
		accountOfficersVb = new AccountOfficersVb();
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
		accountOfficersVb = (AccountOfficersVb)exceptionCode.getOtherInfo();
		actionType = exceptionCode.getActionType();
	}
	if(request.getAttribute("QueryResults") != null){
		List queryList = (ArrayList)request.getAttribute("QueryResults");
		actionType = (String)queryList.get(0);
		exceptionCode = (ExceptionCode)queryList.get(1);
		accountOfficersVb = (AccountOfficersVb)exceptionCode.getOtherInfo();
		if(exceptionCode.getErrorCode()==16){
			strSeverity = "F";
			strResult = exceptionCode.getErrorMsg();
		}
	}
	String popup  ="";
	%>
<script type="text/javascript" src="js/jquery.dataTables.js"></script>
<script>
var dbStatus = '<%=accountOfficersVb.getDbStatus()%>';
screenVerificationReqd = '<%=accountOfficersVb.isVerificationRequired()%>';
actionType = '<%=actionType%>';
actionSeverity = 'S';
recordMaker = '<%=accountOfficersVb.getMaker()%>';
recordIndicator = '<%=accountOfficersVb.getRecordIndicator()%>';
actionSeverity = '<%=strSeverity%>';
function fnUpdateRestrication(){
	if(updateRestriction == "Y"){
		if(stringHasValue(updateRestCountry)){
			document.frmAccountsOfficers.txtCountry.value = updateRestCountry;
			document.frmAccountsOfficers.txtCountry.disabled = true;
			$("#imgCountry").removeAttr('onclick');
			$("#imgCountry").css('cursor','default');
		}
		if(stringHasValue(updateRestLeBook)){
			document.frmAccountsOfficers.txtLeBook.value = updateRestLeBook;
			document.frmAccountsOfficers.txtLeBook.disabled = true;
			$("#imgLeBook").removeAttr('onclick');
			$("#imgLeBook").css('cursor','default');
		}
		if(stringHasValue(updateRestAccountOfficer)){
			document.frmAccountsOfficers.txtAccountOfficer.value = updateRestAccountOfficer;
			document.frmAccountsOfficers.txtAccountOfficer.disabled = true;
		}
		if(stringHasValue(updateRestOucAttribute)){
			document.frmAccountsOfficers.txtVisionOuc.value = updateRestOucAttribute;
			document.frmAccountsOfficers.txtVisionOuc.disabled = true;
			$("#imgtxtVisionOuc").removeAttr('onclick');
			$("#imgtxtVisionOuc").css('cursor','default');
		}
		
	}
}
function disableKeyFields(disableValue){
	document.frmAccountsOfficers.txtCountry.disabled = disableValue;
	document.frmAccountsOfficers.txtLeBook.disabled = disableValue;	
	document.frmAccountsOfficers.txtAccountOfficer.disabled = disableValue;
	if(disableValue == true){
		$("#imgCountry").removeAttr('onclick');
		$("#imgCountry").css('cursor','default');
		$("#imgLeBook").removeAttr('onclick');
		$("#imgLeBook").css('cursor','default');
	}
	if(disableValue == false){
		$("#imgCountry").css('cursor','pointer');
		$("#imgCountry").attr( "onclick", "fnCountryLeBook('txtCountry', 'txtLeBook', '', '<message:message code='countryLEBook' />')");
		$("#imgLeBook").css('cursor','pointer');
		$("#imgLeBook").attr( "onclick", "fnCountryLeBook('txtCountry', 'txtLeBook', '', '<message:message code='countryLEBook' />')");
	}
	document.frmAccountsOfficers.lstRecordIndicator.disabled = disableValue;
	$('#lstRecordIndicator').trigger("liszt:updated");
}
function fnClear(){
	/* document.frmAccountsOfficers.action="clearAccountsOfficers.html";
	document.frmAccountsOfficers.method="POST";
	document.frmAccountsOfficers.submit();
	showProgressBar();
 */
    $("#txtCsrfPreventionSalt").prop("disabled",false);
 fnSubmitForm("clearAccountsOfficers.html","frmAccountsOfficers");
	
}
function fnCopy(){
	document.getElementById('idPreviousActionType').value = 'Copy';
	if(document.getElementById("divMakerVerifier1")){
		document.getElementById("divMakerVerifier1").style.display='none';
	}
	fnSetProfile('<%=accountOfficersVb.getRecordIndicator() == -1 ? 0 : accountOfficersVb.getRecordIndicator()%>','Copy','<%=accountOfficersVb.isVerificationRequired()%>','<%=accountOfficersVb.getMaker()%>',currentMaker, pAdd, pModify, pDelete, pInquiry, pVerification, actionSeverity);	
	disableKeyFields(false);
	fnUpdateRestrication();
}
var ajx_req1;
function fnQuery(){
	document.getElementById('txtCountry').value = (document.getElementById('txtCountry').value).toUpperCase();
	document.getElementById('txtAccountOfficer').value = (document.getElementById('txtAccountOfficer').value).toUpperCase();
	document.getElementById('lightcontentreview').style.display='none';
	document.getElementById('fadecontentreview').style.display='none';
	<%if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length()>0){%>
		sessionStorage.removeItem("popup");
		disableKeyFields(false);
		/* document.frmAccountsOfficers.action="queryAccountsOfficers.html";
		document.frmAccountsOfficers.method="POST";
		document.frmAccountsOfficers.submit(); */
			$("#txtCsrfPreventionSalt").prop("disabled",false);
		fnSubmitForm("queryAccountsOfficers.html","frmAccountsOfficers");	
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
		queryString = $("#frmAccountsOfficers").serialize();
	    if(ajx_req1){
		  	ajx_req1.abort();
	   	}
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'queryPopupAccountsOfficers.html?'+queryString,
		 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		 	  beforeSend: function (){
		 	  		document.getElementById('lightcontent').style.display='none';
					document.getElementById('fadecontent').style.display='none';	
         		    showProgressBar();
     	      },complete: function (){
		          	hideProgressBar();
		        	document.getElementById('lightcontent').style.display='block';
					document.getElementById('fadecontent').style.display='block';		
    	      },success: function(output) {
			 	 if(output!="" && output!="0"){
				 	 sessionStorage.setItem("popup",output);
				 	 $('#lightcontent').html(output);
			      }else{
			 		  $('#lightcontent').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/></p>');
			      }
	 			}
		  });
}

function fnReview(){
	isReviewWindowOpen=true;
	var country = '';
	var leBook = '';	
	var accountOfficer = '';
	if(document.getElementById('txtAccountOfficer')){
		accountOfficer=document.getElementById('txtAccountOfficer').value;
	}
	if(document.getElementById('txtCountry')){
		country=document.getElementById('txtCountry').value;
	}
	if(document.getElementById('txtLeBook')){
		leBook=document.getElementById('txtLeBook').value;
	}
	var saltToken = "<c:out value='${csrfPreventionSalt}'/>";	
	var queryString='';
	queryString=queryString+'accountOfficer='+accountOfficer;
	queryString=queryString+'&country='+country;
	queryString=queryString+'&leBook='+leBook;
	queryString=queryString+'&csrfPreventionSalt='+saltToken;
	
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
 	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'reviewAccountsOfficers.html?'+queryString,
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
 			 		 $('#lightcontentreview').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/></p>');
 			      }
 	 			}
 		  });
}
function fnValidate(){
	if(!stringHasValue(document.getElementById('txtCountry').value)){
		showAlert("<message:message code='country' javaScriptEscape='true' />", "<message:message code='alertCountry' javaScriptEscape='true' />", "error", 'txtCountry');
		return false;
	}
	document.getElementById('txtCountry').value = (document.getElementById('txtCountry').value).toUpperCase();
	if(!stringHasValue(document.getElementById('txtLeBook').value)){
		$.msgBox({
			title:"<message:message code='leBook' javaScriptEscape='true' />",
		    content:"<message:message code='alertlebook' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() {document.getElementById('txtLeBook').focus(); }
		});
		return false;
	}
	if(!stringHasValue(document.getElementById('txtAccountOfficer').value)){
		$.msgBox({
			title:"<message:message code='accountOfficer' javaScriptEscape='true' />",
		    content:"<message:message code='alertAccountOfficer' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('txtAccountOfficer').focus(); }
		});
		return false;
	}
	if(!stringHasValue(document.getElementById('txtAoName').value)){
		$.msgBox({
			title:"<message:message code='accountOfficerName' javaScriptEscape='true' />",
		    content:"<message:message code='alertAccountOfficerName' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('txtAoName').focus(); }
		});
		return false;
	}
	if(!stringHasValue(document.getElementById('txtVisionOUC').value)){
		$.msgBox({
			title:"<message:message code='visionOUC' javaScriptEscape='true' />",
		    content:"<message:message code='alertVisionOUC' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('txtVisionOUC').focus(); }
		});
		return false;
	}
	//Validation for the field [lstAccountType]
	if (document.getElementById('lstAoAttribute1').value =='-1'){
		$.msgBox({
		    title:"<message:message code='aoAttribute1' javaScriptEscape='true' />",
		    content:"<message:message code='alertAoAttribute1' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { 
		    $('#lstAoAttribute1').chosen().trigger("liszt:activate");
		    document.getElementById('lstAoAttribute1').focus(); }
		});
		return false;
	}
	if (document.getElementById('lstAoAttribute2').value =='-1'){
		$.msgBox({
		    title:"<message:message code='aoAttribute2' javaScriptEscape='true' />",
		    content:"<message:message code='alertAoAttribute2' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { 
		    $('#lstAoAttribute2').chosen().trigger("liszt:activate");
		    document.getElementById('lstAoAttribute2').focus(); }
		});
		return false;
	}
	if(document.getElementById('lstAoStatus').value =='-1'){
		document.getElementById('lstAoStatus').value = '0';
		$('#lstAoStatus').trigger("liszt:updated");
	}
	return true;
}
function fnAdd(){
	if(fnValidate()){
		if(document.getElementById('lstAoStatus').value != 0){
			$.msgBox({
			    title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertAdditionofonlyactiverecordisallowed' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstAoStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstAoStatus').focus(); }
			});
			return;
		}
		/* document.frmAccountsOfficers.action="addAccountsOfficers.html"; */
		fnSubmitForm("addAccountsOfficers.html","frmAccountsOfficers");
	}
}
function fnModify(){
	if(fnValidate()){
		if(dbStatus == 9 && document.getElementById('lstAoStatus').value == 9){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertCannotmodifyadeletedrecord' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstAoStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstAoStatus').focus(); }
			});			
			return false;
		}
		if(document.getElementById('lstRecordIndicator').value == 3){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertDeletePendingrecordscannotbemodified' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstAoStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstAoStatus').focus(); }
			});
			return false;
		}
		if(document.getElementById('lstAoStatus').value == 9){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertDeleteStatuscannotbesetthroughModifyoption' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstAoStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstAoStatus').focus(); }
			});
			return false;
		}
		if ((!(dbStatus == 0)) && (!(document.getElementById('lstAoStatus').value == 0))){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertModifyallowedonlyforActiveRecord' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstAoStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstAoStatus').focus(); }
			});
			return false;
		}
		if(document.getElementById('lstRecordIndicator').selectedItem && document.getElementById('lstRecordIndicator').value == 2 
				&& document.getElementById('lstAoStatus').selectedItem && (document.getElementById('lstAoStatus').value == 1 
						|| document.getElementById('lstAoStatus').value == 9 || document.getElementById('lstAoStatus').value == 2)){
			document.getElementById('lstAoStatus').focus();
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertOnlyactiverecordisallowedforAddPending' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstAoStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstAoStatus').focus(); }
			});
			return false;
		}
		if(document.getElementById('lstRecordIndicator').value == 2 && document.getElementById('lstAoStatus').value !=0){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertOnlyactiverecordisallowedforAddPending' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstAoStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstAoStatus').focus(); }
			});
			return false;
		}
		if(document.getElementById('lstRecordIndicator').selectedItem && document.getElementById('lstRecordIndicator').value == -1 
				&& document.getElementById('lstAoStatus').value != 0){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertAdditionofonlyactiverecordisallowed' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstAoStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstAoStatus').focus(); }
			});
			return false;
		}
		fnSubmitForm("modifyAccountsOfficers.html","frmAccountsOfficers");
		/* document.frmAccountsOfficers.action="modifyAccountsOfficers.html"; */
		
	}
}
function fnDelete(){
	if(fnValidate()){
		if (dbStatus == 9){
			$.msgBox({
			    title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertRecordhasalreadybeendeleted' javaScriptEscape='true' />",
			    type:"error"
			});			
			return false;
		}
		/* document.frmAccountsOfficers.action="deleteAccountsOfficers.html"; */
		fnSubmitForm("deleteAccountsOfficers.html","frmAccountsOfficers");
	}
}
function fnApprove(){
	if(fnValidate()){
		/* document.frmAccountsOfficers.action="approveAccountsOfficers.html"; */
		fnSubmitForm("approveAccountsOfficers.html","frmAccountsOfficers");
	}
}
function fnReject(){
	if(fnValidate()){
		/* document.frmAccountsOfficers.action="rejectAccountsOfficers.html"; */
		fnSubmitForm("rejectAccountsOfficers.html","frmAccountsOfficers");
	}
}
function fnPaste(obj){
		var totalCharacterCount = window.clipboardData.getData('Text');
        var strValidChars = "0123456789";
        var strChar;
        var FilteredChars = "";
        for (i = 0; i < totalCharacterCount.length; i++) {
            strChar = totalCharacterCount.charAt(i);
            if (strValidChars.indexOf(strChar) != -1) {
                FilteredChars = FilteredChars + strChar;
            }
        }
        obj.value = FilteredChars.substring(0,2);
        return false;
} 
function checkBoxDisableYes(chkObj){
	var name = chkObj.id;
	document.getElementById(name).value="";
	document.getElementById(name).value="N";
}
function fnClearCheckBox(chkObj){
   document.getElementById(chkObj).value="";
   document.getElementById(chkObj).value="Y";
}
function checkBoxDisableNo(chkObj){
	   var name = chkObj.id;
	   document.getElementById(name).value="";
	   document.getElementById(name).value="Y";
}
function fnSubmitVT(){
	sessionStorage.removeItem("popup");
	var output=document.getElementById('lightcontent').innerHTML;
	sessionStorage.setItem("popup",output);
	/* document.frmAccountsOfficers.action="queryAccountsOfficers.html";
	document.frmAccountsOfficers.method="POST";
	document.frmAccountsOfficers.submit();
	showProgressBar(); */
	fnSubmitForm("queryAccountsOfficers.html","frmAccountsOfficers");
	
}
function fnClearVisionOUC(){
	if(!stringHasValue(document.getElementById('txtVisionOUC').value)){
		document.getElementById('txtVisionOUCDesc').value = "";	
	}
}
function fnClearAoBackup(){
	if(!stringHasValue(document.getElementById('txtAoBackUp').value)){
		document.getElementById('txtAoBackUpName').value = "";	
	}
}
function fnClearVisionOUC(){
	if(!stringHasValue(document.getElementById('txtVisionOUC').value)){
		document.getElementById('txtVisionOUCDesc').value = "";	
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
});
</script>
<div id="mainDiv">
<form  action="post" name="frmAccountsOfficers" id="frmAccountsOfficers">
<input type="hidden" id="popup" name="popup"/>
<input type="hidden" id="idPreviousActionType" name="previousActionType"/>
<input type="hidden" name="dateCreation" value="<%=accountOfficersVb.getDateCreation()%>"/>
<input type="hidden" name="dateLastModified" value="<%=accountOfficersVb.getDateLastModified()%>"/>
<input type="hidden" name="maker" value="<%=accountOfficersVb.getMaker()%>"/>
<input type="hidden" name="verifier" value="<%=accountOfficersVb.getVerifier()%>"/>
<input type="hidden" name="csrfPreventionSalt" id="txtCsrfPreventionSalt" value="<c:out value='${csrfPreventionSalt}'/>"/>
<table border="0"  id="tableID"  width="100%" cellpadding="0" cellspacing="1">
<tbody>
	<tr>
		<td nowrap><message:message code="recordIndicator" /></td>
		<td>
	       <select  name="recordIndicator" id="lstRecordIndicator" style="width:262px;" class='chosen-select'>
	       <option value="-1"><message:message code="select" /></option>
	       <% for (Ctr = 0; Ctr < recordIArrayC.size(); Ctr++){
				vObjNumTab = (NumSubTabVb) recordIArrayC.get(Ctr);
				if (accountOfficersVb.getRecordIndicator()== vObjNumTab.getNumSubTab()){%>
				<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
				<%}else{%>
				<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
				<%}}%>
				</select>
			
		</td>
	</tr>
	<tr>
		<td id="tdID" nowrap><message:message code="status" /></td>
		<td id="tdID">
				<select  name="aoStatus" id="lstAoStatus" style="width:262px;" class='chosen-select'>
				<option value="-1"><message:message code="select" /></option>
				<% for (Ctr = 0; Ctr < statusArrayC.size(); Ctr++){
					vObjNumTab = (NumSubTabVb) statusArrayC.get(Ctr);
					if (accountOfficersVb.getAoStatus()== vObjNumTab.getNumSubTab()){%>
						<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
					<%}else{%>
						<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
					<%}}%>
				</select>
		</td>
	</tr>
	<tr>
		<td nowrap id="tdID"><message:message code="country" />&nbsp;<span style="color:red;">*</span></td>
		 <td id="tdID">
			<input type="text" style="width: 254px;text-transform: uppercase" autocomplete="off" size="25" 
			onblur="fnEnterOnlyAlpha(event, this);" onkeyup="return fnEnterOnlyAlpha(event,this);" onkeypress="return fnEnterOnlyAlpha(event,this);"
			maxlength="2" value="<%=accountOfficersVb.getCountry()%>" id="txtCountry" name="country" class=" x-form-text x-form-field">
			<img src="resources/themes/images/nav_screen_23.png" id="imgCountry" class="magimg" onclick="fnCountryLeBook('txtCountry', 'txtLeBook', '', '<message:message code='countryLEBook' />')" />

		</td>
		<td nowrap id="tdID"><message:message code="leBook" />&nbsp;<span style="color:red;">*</span></td>
		 <td id="tdID">
			<input type="text" onpaste="return fnPaste(this);" style="width: 370px;text-transform: uppercase" autocomplete="off" size="25" 
			onkeypress="return blockNonNumbers(this, event, false, false);" onKeyUp="blockNonNumbers(this, event, false, false);" 
			maxlength="2" value="<%=accountOfficersVb.getLeBook()%>" id="txtLeBook" name="leBook" class=" x-form-text x-form-field">
			<img src="resources/themes/images/nav_screen_23.png" id="imgLeBook" class="magimg" onclick="fnCountryLeBook('txtCountry', 'txtLeBook', '', '<message:message code='countryLEBook' />')" />
		</td>
	</tr>
	<tr>
		<td nowrap id="tdID"><message:message code="accountOfficer" />&nbsp;<span style="color:red;">*</span></td>
		 <td id="tdID">
			<input type="text" style="width: 254px;text-transform: uppercase" autocomplete="off" 
			size="25" onblur="return fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
			maxlength="15" value="<%=accountOfficersVb.getAccountOfficer()%>" id="txtAccountOfficer" name="accountOfficer" class=" x-form-text x-form-field">
		</td>
		<td nowrap id="tdID"><message:message code="name" /></td>
		 <td id="tdID">
			<input type="text" style="width:370px;" autocomplete="off" size="25" 
			maxlength="45" value="<%=accountOfficersVb.getAoName()%>" id="txtAoName" name="aoName" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>
		<td nowrap id="tdID"><message:message code="backUpAccountOfficer" /></td>
		 <td id="tdID">
			<input type="text" onblur="fnEnterAlphaNumber(event, this);fnClearAoBackup()" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" style="width: 254px;text-transform: uppercase"" 
			autocomplete="off" maxlength="15" size="20" class=" x-form-text x-form-field" value="<%=accountOfficersVb.getAoBackUp()%>" id="txtAoBackUp" name="aoBackUp">
			<img src="resources/themes/images/nav_screen_23.png" class="magimg" onclick="fnAccountOfficer('txtAoBackUp', 'txtAoBackUpName', 'txtCountry', 'txtLeBook', '<message:message code='backUpAccountOfficer' />')"/>
		</td>
		<td nowrap id="tdID"><message:message code="name" /></td>
		 <td id="tdID">
			<input type="text" style="width: 370px;" autocomplete="off" size="25" 
			maxlength="45"  readonly="readonly" value="<%=accountOfficersVb.getAoBackUpName()%>" id="txtAoBackUpName" name="aoBackUpName" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>	
		<td nowrap id="tdID"><message:message code="visionOUC" /></td>
		<td id="tdID">
			<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="visionOUC" style="width: 254px;text-transform: uppercase"" 
			maxlength="10" id="txtVisionOUC" value="<%=accountOfficersVb.getVisionOUC()%>" 
			onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);"  onBlur="fnEnterAlphaNumber(event, this);fnClearVisionOUC()">
			<img src="images/nav_screen_23.png" id="imgtxtVisionOuc" class="magimg" onclick="fnVisionOuc('txtVisionOUC','txtVisionOUCDesc','txtCountry','txtLeBook', '<message:message code='visionOUC'/>')"/>
		</td>
		<td nowrap id="tdID"><message:message code="description" /></td>
		 <td id="tdID">
			<input type="text" style="width: 370px;" autocomplete="off" size="25"  
			maxlength="45"  value="<%=accountOfficersVb.getVisionOUCDesc()%>" readonly="readonly" id="txtVisionOUCDesc" name="visionOUCDesc" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>	
		<td nowrap id="tdID"><message:message code="aoAttribute1"/></td>
		<td id="tdID">
			<select  name="aoAttribute1" id="lstAoAttribute1" style="width:262px;" class='chosen-select'>
			<option value="-1"><message:message code="select" /></option>
			<% for (Ctr = 0; Ctr < aoAttribute1AC.size(); Ctr++){
				vObjAlphaTab = (AlphaSubTabVb) aoAttribute1AC.get(Ctr);
				if (accountOfficersVb.getAoAttribute1().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
					<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}else{%>
					<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}}%>
			</select>
		</td>
		<td nowrap id="tdID"><message:message code="aoAttribute2"/></td>
		<td id="tdID">
			<select  name="aoAttribute2" id="lstAoAttribute2" style="width:378px;" class='chosen-select'>
			<option value="-1"><message:message code="select" /></option>
			<% for (Ctr = 0; Ctr < aoAttribute2AC.size(); Ctr++){
				vObjAlphaTab = (AlphaSubTabVb) aoAttribute2AC.get(Ctr);
				if (accountOfficersVb.getAoAttribute2().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
					<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}else{%>
					<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}}%>
			</select>
		</td>
	</tr>	
</table>

	
	<% if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length() > 0){
		if("F".equalsIgnoreCase(strSeverity)){%>
			<script>
			actionType = '<%=ValidationUtil.isValid(accountOfficersVb.getPreviousActionType())? accountOfficersVb.getPreviousActionType() : actionType%>';
			<%if(exceptionCode.getErrorCode()==16){%>
				actionType = 'Delete';
			<%}%>
			showAlert("<message:message code='error' javaScriptEscape='true' />", "<%=strResult%>", "error", '');			
			</script>	
	<%}else if("S".equalsIgnoreCase(strSeverity)){%>
			<script>
				$.msgBox({
				    title:"<message:message code='success' javaScriptEscape='true'/>",
				    content:"<%=strResult%>"
				});
				var limit = document.frmAccountsOfficers.elements.length;
				for (i=0;i<limit;i++) {
					document.frmAccountsOfficers.elements[i].disabled = true;
				}
			</script>
	<%}}%>
	
	<%if(("S".equalsIgnoreCase(strSeverity) && actionType!="Clear") || ("F".equalsIgnoreCase(strSeverity) && actionType!="Clear" && actionType!="Add")){ %>
	<script type="text/javascript">
		disableKeyFields(true);
	</script>
	<% }%>
	<script type="text/javascript">
	$(function() {
		$('#txtDateLastBackup').datepick();
	});
	fnUpdateRestrication();
	document.getElementById('idPreviousActionType').value = actionType;
</script>
</form>
</div>
<%if (actionType.equals("Clear") != true && (strSeverity == "S" || strSeverity == "")) {%>
		<div width="100%" id="divMakerVerifier1">
		<div id="divMakerVerifierInner">
				<table border="0"  cellpadding="0" cellspacing="0"  id="makerTable1" width="98%">
					<tr style="background-color: #C9D8EB;">
						<td nowrap width="43.3%" style="padding-left:10px;padding-top:3px;padding-bottom:3px;">
							<b><message:message code="maker"/>&nbsp;&nbsp;&nbsp;:&nbsp;&nbsp;</b>
							<% if (accountOfficersVb.getMaker() != 0){%> <%=accountOfficersVb.getMaker()%> 
							<input type="hidden" name="htxtmainverifier" value="<%=accountOfficersVb.getMaker()%>"/><%}%>					
						</td>
						<td nowrap width="33.3%" style="padding-top:3px;padding-bottom:3px;">
							<b><message:message code="name"/>&nbsp;:&nbsp;&nbsp;</b>
							<% if (accountOfficersVb.getMaker() != 0){%> <%=accountOfficersVb.getMakerName()%> <%}%>
							<input type="hidden" name="makerName" value="<%=accountOfficersVb.getMakerName()%>"/>
						</td>
						<td nowrap style="float: right;padding-top:3px;padding-bottom:3px; padding-right: 10px;">
							<div style="width:190px;text-align: left;">
								<b><message:message code="dateCreated"/>&nbsp;&nbsp;:&nbsp;&nbsp;</b>
								<%=accountOfficersVb.getDateCreation()%>
								<input type="hidden" name="dateCreation" value="<%=accountOfficersVb.getDateCreation()%>"/>
							</div>
						</td>
					</tr>
			</table>
			<table border="0"  cellpadding="0" cellspacing="0"  id="makerTable1" width="98%">
					<tr style="background-color: #C9D8EB;">
					<td nowrap width="43.3%" style="padding-left:10px;padding-top:3px;padding-bottom:3px;">
						<b><message:message code="verifier" />&nbsp;:&nbsp;&nbsp;</b>
						<%if (accountOfficersVb.getVerifier() != 0){%> <%=accountOfficersVb.getVerifier()%> 
						<input type="hidden" name="htxtmainverifier" value="<%=accountOfficersVb.getVerifier()%>"/><%}%>					
					</td>
					<td nowrap width="33.3%" style="padding-top:3px;padding-bottom:3px;">
						<b><message:message code="name" />&nbsp;:&nbsp;&nbsp;</b>
						<% if (accountOfficersVb.getVerifier() != 0){%> <%=accountOfficersVb.getVerifierName()%> <%}%>
						<input type="hidden" name="verifierName" value="<%=accountOfficersVb.getVerifierName()%>"/>
					</td>
					<td nowrap style="float: right;padding-top:3px;padding-bottom:3px; padding-right: 10px;">
						<div style="width:190px;text-align: left;">
							<b><message:message code="dateModified" />&nbsp;:&nbsp;&nbsp;</b>
							<%=accountOfficersVb.getDateLastModified()%>
							<input type="hidden" name="dateLastModified" value="<%=accountOfficersVb.getDateLastModified()%>"/>
						</div>
					</td>
					</tr>
			</table>
		</div>
  </div>
<%}%>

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
		<div onclick="lightclose();" title="<message:message code="clickToClose"/>" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
		<div id="show_hide"  title="<message:message code="clickToMinimize"/>"  style="margin-top:5px;cursor:pointer;" class="x-tool x-tool-toggle "></div>
		<span class="wowwindow-title"><message:message code="accountOfficersQuery" /></span>
	</div>
	<div class="slidingDiv" style="display: block;background-color:#000;height:500px;width:560px;">
	</div>
</div>
<div id="fadecontent" class="black_overlaycontent"></div>
<%if(queryPopupLength >2){%>
	<script>
	if(sessionStorage.getItem("popup")!=''){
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