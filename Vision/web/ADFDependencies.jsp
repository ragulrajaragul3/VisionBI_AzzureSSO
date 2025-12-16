<%@page import="com.vision.util.ValidationUtil"%>
<%@include file="taglib_includes.jsp"%> 
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@page import="com.vision.wb.ErrorCodesWb"%>
<%@page import="com.vision.vb.ADFDependenciesVb"%>
<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.vb.ADFDependenciesVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<script type="text/javascript" src="js/StringUtils.js"></script>
<%@ page errorPage="error.jsp" session="true"
	import="com.*, java.util.*, java.text.*"%>
<%
	/* JSP Variables Initialisation */
	String actionType = "Clear";
	String strMakerName = "";
	String strResult = "";
	String strSeverity = "S"; 
	int Ctr = 0;
	String strVerifierName = "";
	ADFDependenciesVb vObjMain = null;
	NumSubTabVb vObjNumTab = null;
	AlphaSubTabVb vObjAlphaTab = null;
	ArrayList arrListAdfDepStatus = null;
	ArrayList arrListErrorType= null;
	ArrayList arrListDependencyType = null;
	ArrayList arrListRecordIndicator = null;
	ExceptionCode exceptionCode = null;
	//	VisionTablesWb visionTablesWb = (VisionTablesWb)SpringBeanFinder.lookUp("visionTablesWb");
	HttpSession httpses = request.getSession();
	int queryPopupLength = -1;
	if (session.getAttribute("QueryPopupResult") != null) {
		String listResult = (String) session
				.getAttribute("QueryPopupResult");
		queryPopupLength = Integer.parseInt(listResult);
	}
	if (httpses.getAttribute("pageLoadValues") != null) {
		List list = (ArrayList) httpses.getAttribute("pageLoadValues");
		if (list != null && list.size() > 0) {
			arrListAdfDepStatus = (ArrayList) list.get(0);
			arrListRecordIndicator = (ArrayList) list.get(1);
			arrListErrorType = (ArrayList) list.get(2);
			arrListDependencyType = (ArrayList) list.get(3);
		}
	}
	if ("Clear".equalsIgnoreCase(actionType)) {
		vObjMain = new ADFDependenciesVb();
	}
	if (request.getAttribute("ExceptionCode") != null) {
		exceptionCode = (ExceptionCode) request
				.getAttribute("ExceptionCode");
		strResult = exceptionCode.getErrorMsg();
		strResult = strResult.replace("'", "");
		strResult = strResult.replace('"', ' ');
		strResult = strResult.replaceAll("  ", "");
		strResult = strResult.trim();
		if (exceptionCode.getErrorCode() == 1) {
			strSeverity = "S";
		} else {
			strSeverity = "F";
			if (strResult.indexOf("]; ORA-") > 0)
				strResult = strResult.substring(0,
						strResult.indexOf("]; ORA-"));
		}
		vObjMain = (ADFDependenciesVb) exceptionCode.getOtherInfo();
		actionType = exceptionCode.getActionType();
	}
	if (request.getAttribute("QueryResults") != null) {
		List queryList = (ArrayList) request.getAttribute("QueryResults");
		actionType = (String) queryList.get(0);
		exceptionCode = (ExceptionCode) queryList.get(1);
		vObjMain = (ADFDependenciesVb) exceptionCode.getOtherInfo();
		if(exceptionCode.getErrorCode()==16){
			strSeverity = "F";
			strResult = exceptionCode.getErrorMsg();
		}
	}
	String popup = "";
%>
<script type="text/javascript" src="js/jquery.dataTables.js"></script>
<script>

var dbStatus = '<%=vObjMain.getDbStatus()%>';
screenVerificationReqd = '<%=vObjMain.isVerificationRequired()%>';
actionType = '<%=actionType%>';
actionSeverity = 'S';
recordMaker = '<%=vObjMain.getMaker()%>';
recordIndicator = '<%=vObjMain.getRecordIndicator()%>';
actionSeverity = '<%=strSeverity%>';

function disableKeyFields(disableValue){
	document.frmAdfDependencies.txtTemplateName.disabled = disableValue;
	$('#txtTemplateName').trigger("liszt:updated");
	document.frmAdfDependencies.txtDependentTemplate.disabled = disableValue;
	$('#txtDependentTemplate').trigger("liszt:updated");
	document.frmAdfDependencies.lstRecordIndicator.disabled = disableValue;
	$('#lstRecordIndicator').trigger("liszt:updated");
}
function fnClear(){
	fnSubmitForm("clearAdfDependencies.html","frmAdfDependencies");
}
function fnCopy(){
	document.getElementById('idPreviousActionType').value = 'Copy';
	if(document.getElementById("divMakerVerifier1")){
		document.getElementById("divMakerVerifier1").style.display='none';
	}
	fnSetProfile('<%=vObjMain.getRecordIndicator() == -1 ? 0 : vObjMain
					.getRecordIndicator()%>','Copy','<%=vObjMain.isVerificationRequired()%>','<%=vObjMain.getMaker()%>',currentMaker, pAdd, pModify, pDelete, pInquiry, pVerification);	
	disableKeyFields(false);
}
var ajx_req1;
function fnQuery(){
	document.getElementById('lightcontentreview').style.display='none';
	document.getElementById('fadecontentreview').style.display='none';
	<%if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length()>0){%>
		sessionStorage.removeItem("popup");
		disableKeyFields(false);
		fnSubmitForm("queryAdfDependencies.html","frmAdfDependencies");	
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
		/* document.frmAdfDependencies.txtTemplateName.value = document.getElementById('txtTemplateName').value;
		document.frmAdfDependencies.txtDependentTemplate.value = document.getElementById('txtDependentTemplate').value;
		document.frmAdfDependencies.txtWaitTime.value = document.getElementById('txtWaitTime').value;
		document.frmAdfDependencies.lstAdfDependencyStatus.value = document.getElementById('lstAdfDependencyStatus').value;
		document.frmAdfDependencies.lstDependencyType.value = document.getElementById('lstDependencyType').value;
		document.frmAdfDependencies.lstErrorCodeStatus.value = document.getElementById('lstAdfDependencyStatus').value;
		document.frmAdfDependencies.lstRecordIndicator.value = document.getElementById('lstRecordIndicator').value; */
		
		queryString = $("#frmAdfDependencies").serialize();
	    if(ajx_req1){
		  	ajx_req1.abort();
	   	}
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'queryPopupAdfDependencies.html?'+queryString,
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
	var templateName = '';
	var dependentTemplate = '';
	if(document.getElementById('txtTemplateName')){
		templateName=document.getElementById('txtTemplateName').value;
	}
	if(document.getElementById('txtDependentTemplate')){
		dependentTemplate=document.getElementById('txtDependentTemplate').value;
	}
	var queryString='';
	queryString=queryString+'templateName='+templateName;
	queryString=queryString+'&dependentTemplate='+dependentTemplate;
	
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
 	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'reviewAdfDependencies.html?'+queryString,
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
function fnValidate(){


	if(document.getElementById('lstDependencyType').value =='-1'){
		$.msgBox({
			title:"<message:message code='dependencyType' javaScriptEscape='true' />",
		    content:"<message:message code='alertDependencyType' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { 
		    $('#lstDependencyType').chosen().trigger("liszt:activate");
		    document.getElementById('lstDependencyType').focus(); }
		});
		return false;			
	}
	if(!stringHasValue(document.getElementById('txtTemplateName').value)){
		$.msgBox({
		    title:"<message:message code='templateName' javaScriptEscape='true' />",
		    content:"<message:message code='alertTemplateName' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() {document.getElementById('txtTemplateName').focus();}
		});
		return false;
	}
	/* document.getElementById('txtTemplateName').value = (document.getElementById('txtTemplateName').value).toUpperCase();  */
	//Validation for the field [txtErrorCodesDescription]
	if(!stringHasValue(document.getElementById('txtDependentTemplate').value)){
		$.msgBox({
		    title:"<message:message code='dependentTemplate' javaScriptEscape='true' />",
		    content:"<message:message code='alertDependentTemplate' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('txtDependentTemplate').focus(); }
		});
		return false;
	}
	/* document.getElementById('txtDependentTemplate').value = (document.getElementById('txtDependentTemplate').value).toUpperCase();	 */
	if(!stringHasValue(document.getElementById('txtWaitTime').value)){
		$.msgBox({
		    title:"<message:message code='waitTime' javaScriptEscape='true' />",
		    content:"<message:message code='alertWaitTime' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('txtWaitTime').focus(); }
		});
		return false;
	}
	if(document.getElementById('lstErrorType').value =='-1'){
		$.msgBox({
			title:"<message:message code='errorType' javaScriptEscape='true' />",
		    content:"<message:message code='alertPleaseSelectValueforErrorType' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { 
		    $('#lstErrorCodesType').chosen().trigger("liszt:activate");
		    document.getElementById('lstErrorType').focus(); }
		});
		return false;			
	}                           
	if(document.getElementById('lstAdfDependencyStatus').value =='-1'){
		document.getElementById('lstAdfDependencyStatus').value = '0';
		$('#lstAdfDependencyStatus').trigger("liszt:updated");
	} 
	return true; 
}
function fnAdd(){
	if(fnValidate()){
		if(document.getElementById('lstAdfDependencyStatus').value != 0){
			$.msgBox({
			    title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertAdditionofonlyactiverecordisallowed' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstAdfDependencyStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstAdfDependencyStatus').focus(); }
			});
			return;
		}
		fnSubmitForm("addAdfDependencies.html","frmAdfDependencies");
	}
}
function fnModify(){
	if(fnValidate()){
		if(dbStatus == 9 && document.getElementById('lstAdfDependencyStatus').value == 9){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertCannotmodifyadeletedrecord' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstAdfDependencyStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstAdfDependencyStatus').focus(); }
			});			
			return false;
		}
		if(document.getElementById('lstRecordIndicator').value == 3){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertDeletePendingrecordscannotbemodified' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstAdfDependencyStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstAdfDependencyStatus').focus(); }
			});
			return false;
		}
		if(document.getElementById('lstAdfDependencyStatus').value == 9){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertDeleteStatuscannotbesetthroughModifyoption' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstAdfDependencyStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstAdfDependencyStatus').focus(); }
			});
			return false;
		}
		if ((!(dbStatus == 0)) && (!(document.getElementById('lstAdfDependencyStatus').value == 0))){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertModifyallowedonlyforActiveRecord' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstAdfDependencyStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstAdfDependencyStatus').focus(); }
			});
			return false;
		}
		if(document.getElementById('lstRecordIndicator').selectedItem && document.getElementById('lstRecordIndicator').value == 2 
				&& document.getElementById('lstAdfDependencyStatus').selectedItem && (document.getElementById('lstAdfDependencyStatus').value == 1 
						|| document.getElementById('lstAdfDependencyStatus').value == 9 || document.getElementById('lstAdfDependencyStatus').value == 2)){
			document.getElementById('lstAdfDependencyStatus').focus();
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertOnlyactiverecordisallowedforAddPending' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstAdfDependencyStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstAdfDependencyStatus').focus(); }
			});
			return false;
		}
		if(document.getElementById('lstRecordIndicator').selectedItem && document.getElementById('lstRecordIndicator').value == -1 
				&& document.getElementById('lstAdfDependencyStatus').value != 0){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertAdditionofonlyactiverecordisallowed' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstAdfDependencyStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstAdfDependencyStatus').focus(); }
			});
			return false;
		}
		fnSubmitForm("modifyAdfDependencies.html","frmAdfDependencies");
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
		fnSubmitForm("deleteAdfDependencies.html","frmAdfDependencies");
	}
}
function fnApprove(){
	if(fnValidate()){
		fnSubmitForm("approveAdfDependencies.html","frmAdfDependencies");
	}
}
function fnReject(){
	if(fnValidate()){
		fnSubmitForm("rejectAdfDependencies.html","frmAdfDependencies");
	}
}
function isValidErroCode(e,vfield){
	var key;
	var keychar;
	if (window.event)
		key = window.event.keyCode;
	else if (e)
		key = e.which;
	else
		return true;
	keychar = String.fromCharCode(key);
	keychar = keychar.toUpperCase();
	if ((key==null) || (key==0) || (key==8) || 
		(key==9) || (key==27) )
		return true;
	else if ((("ABCDEFGHIJKLMNOPQRSTUVWXYZ1234567890_-").indexOf(keychar) > -1))
		return true;
	else
		return false;
}
function isValidNum(e,vfield){
	var key;
	var keychar;
	if (window.event)
		key = window.event.keyCode;
	else if (e)
		key = e.which;
	else
		return true;
	keychar = String.fromCharCode(key);
	keychar = keychar.toUpperCase();
	if ((key==null) || (key==0) || (key==8) || 
		(key==9) || (key==27) )
		return true;
	else if ((("1234567890").indexOf(keychar) > -1))
		return true;
	else
		return false;
}
function fnSubmitVT(){
	sessionStorage.removeItem("popup");
	var output=document.getElementById('lightcontent').innerHTML;
	sessionStorage.setItem("popup",output);
	fnSubmitForm("queryAdfDependencies.html","frmAdfDependencies");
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
<form action="post" name="frmAdfDependencies" id="frmAdfDependencies">
	<input type="hidden" id="idPreviousActionType" name="previousActionType"/>
	<input type="hidden" name="dateCreation" value="<%=vObjMain.getDateCreation()%>"/>
	<input type="hidden" name="dateLastModified" value="<%=vObjMain.getDateLastModified()%>"/>
	<input type="hidden" name="maker" value="<%=vObjMain.getMaker()%>"/>
	<input type="hidden" name="recordIndicator" id="lstRecordIndicator" />
	<input type="hidden" name="verifier" value="<%=vObjMain.getVerifier()%>"/>
	<table border="0" id="tableID" width="50%" cellpadding="0"
		cellspacing="1">
			<tr>
			<td nowrap><message:message code="recordIndicator" /></td>
			<td>
					<select name="recordIndicator" id="lstRecordIndicator" style="width: 378px;" class='chosen-select'>
						<option selected value="-1"><message:message code="select" /></option>
						<%
							for (Ctr = 0; Ctr < arrListRecordIndicator.size(); Ctr++) {
								vObjNumTab = (NumSubTabVb) arrListRecordIndicator.get(Ctr);
								if (vObjMain.getRecordIndicator() == vObjNumTab.getNumSubTab()) {
						%>
						<option Selected value="<%=vObjNumTab.getNumSubTab()%>">
							<%=vObjNumTab.getDescription().trim()%></option>
						<%
							} else {
						%>
						<option value="<%=vObjNumTab.getNumSubTab()%>">
							<%=vObjNumTab.getDescription().trim()%></option>
						<%
							}
							}
						%>
					</select>
				</td>
		</tr>
		<tr>
			<td id="tdID" nowrap><message:message code="adfDependencyStatus" /></td>
			<td id="tdID">
					<select name="adfDepStatus" id="lstAdfDependencyStatus" style="width: 378px;" class='chosen-select'>
						<option value="-1"><message:message code="select" /></option>
						<%
							for (Ctr = 0; Ctr < arrListAdfDepStatus.size(); Ctr++) {
								vObjNumTab = (NumSubTabVb) arrListAdfDepStatus.get(Ctr);
								if (vObjMain.getAdfDepStatus() ==vObjNumTab.getNumSubTab()) {
						%>
						<option Selected value="<%=vObjNumTab.getNumSubTab()%>">
							<%=vObjNumTab.getDescription().trim()%></option>
						<%
							} else {
						%>
						<option value="<%=vObjNumTab.getNumSubTab()%>">
							<%=vObjNumTab.getDescription().trim()%></option>
						<%
							}
							}
						%>
					</select>
				</td>
		</tr>
		<tr>
			<td id="tdID" nowrap><message:message code="dependencyType" /></td>
			<td id="tdID">
					<select name="dependencyType" id="lstDependencyType" style="width: 378px;" class='chosen-select'>
						<option value="-1"><message:message code="select" /></option>
						<%
							for (Ctr = 0; Ctr < arrListDependencyType.size(); Ctr++) {
								vObjAlphaTab = (AlphaSubTabVb) arrListDependencyType.get(Ctr);
								if (vObjMain.getDependencyType().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())) {
						%>
						<option Selected value="<%=vObjAlphaTab.getAlphaSubTab()%>">
							<%=vObjAlphaTab.getDescription().trim()%></option>
						
						<%
							} else {
						%>
						<option value="<%=vObjAlphaTab.getAlphaSubTab()%>">
							<%=vObjAlphaTab.getDescription().trim()%></option>
						<%
							}
							}
						%>
					</select>
				</td>
		</tr>
		<tr>
			<td id="tdID" nowrap><message:message code="templateName" />&nbsp;<span
				style="color: red;">*</span></td>
			<td id="tdID"><input class=" x-form-text x-form-field"
				name="templateName" id="txtTemplateName"
				value="<%=vObjMain.getTemplateName()%>" maxlength=20
				onKeyPress="return isValidErroCode(event, this);"
				onKeyup="return isValidErroCode(event, this);"
				type="text" size="20" autocomplete="off"
				style="width: 370px;text-transform: uppercase"></td>
		</tr>
		<tr>
			<td id="tdID" nowrap><message:message code="dependentTemplate" />&nbsp;<span
				style="color: red;">*</span></td>
			<td id="tdID"><input class=" x-form-text x-form-field"
				type="text" autocomplete="off" style="width: 370px;text-transform: uppercase";
				name="dependentTemplate" id="txtDependentTemplate"
				value="<%=vObjMain.getDependentTemplate()%>" size=20 maxlength=20>
			</td>
		</tr>
			<tr>
			<td id="tdID" nowrap><message:message code="waitTime" /></td>
			<td id="tdID"><input class=" x-form-text x-form-field"
				type="text" autocomplete="off" style="width: 370px;"
				name="waitTime" id="txtWaitTime"
				onKeyPress="return isValidNum(event, this);"
				onKeyup="return isValidNum(event, this);"
				value="<%=vObjMain.getWaitTime()%>" size=4 maxlength=4>
			</td>
		</tr>
		<tr>
			<td id="tdID" nowrap><message:message code="errorType" /></td>
			<td id="tdID"><div id='tes'>
					<select name="errorType" id="lstErrorType"
						style="width: 378px;" class='chosen-select'>
						<option value="-1"><message:message code="select" /></option>
						<%
							for (Ctr = 0; Ctr < arrListErrorType.size(); Ctr++) {
								vObjAlphaTab = (AlphaSubTabVb) arrListErrorType.get(Ctr);
								if (vObjMain.getErrorType().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())) {
						%>
						<option Selected value="<%=vObjAlphaTab.getAlphaSubTab()%>">
							<%=vObjAlphaTab.getDescription().trim()%></option>
						<%
							} else {
						%>
						<option value="<%=vObjAlphaTab.getAlphaSubTab()%>">
							<%=vObjAlphaTab.getDescription().trim()%></option>
						<%
							}
							}
						%>
					</select>
				</div></td>
		</tr>
	</table>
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
	<%if (!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length() > 0) {
		if ("F".equalsIgnoreCase(strSeverity)) {%>
		<script>
			actionType = '<%=ValidationUtil.isValid(vObjMain.getPreviousActionType())? vObjMain.getPreviousActionType() : actionType%>';
			<%if(exceptionCode.getErrorCode()==16){%>
				actionType = 'Delete';
			<%}%>
			showAlert("<message:message code='error' javaScriptEscape='true' />", "<%=strResult%>", "error", '');
		</script>
	<%} else if ("S".equalsIgnoreCase(strSeverity)) {%>
		<script>
				$.msgBox({
				    title:"<message:message code='success' javaScriptEscape='true'/>",
				    content:"<%=strResult%>"
				});
				var limit = document.frmAdfDependencies.elements.length;
				for (i = 0; i < limit; i++) {
					document.frmAdfDependencies.elements[i].disabled = true;
				}
		</script>
	<%}}%>
	<% if(!"Clear".equalsIgnoreCase(actionType) && ("S".equalsIgnoreCase(strSeverity))){%>
	<script language="JavaScript">
		disableKeyFields(true);
	</script>
	<%}%>
    <script type="text/javascript">
		$(function() {
			$('#txtDateLastBackup').datepick();
			document.getElementById('idPreviousActionType').value = actionType;
		});
	</script>
<div id="lightcontentreview" class="white_overlaycontentreview">
	<div class="wowwindow-controlbar">
		<div onclick="lightclosereview();" title="<message:message code="clickToClose"/>" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
		<span class="wowwindow-title"><message:message code="review" /></span>
	</div>
	<div class="slidingDivreview"
		style="display: block; background-color: #000; height: 500px; width: 560px;">
	</div>
</div>
<div id="fadecontentreview" class="black_overlaycontentreview"></div>


<div id="lightcontent" class="white_overlaycontent">
	<div class="wowwindow-controlbar">
				<div onclick="lightclose();" title="<message:message code="clickToClose"/>"  style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
		<div id="show_hide" title="<message:message code="clickToMinimize"/>" style="margin-top:5px;cursor:pointer;" class="x-tool x-tool-toggle "></div>
		<span class="wowwindow-title"><message:message code="errorCodesQuery" /></span>
	</div>
	<div class="slidingDiv"
		style="display: block; background-color: #000; height: 500px; width: 560px;">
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