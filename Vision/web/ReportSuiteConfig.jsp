<%@page import="javassist.compiler.ast.Variable"%>
<%@page import="org.springframework.beans.factory.annotation.Value"%>
<%@page import="com.vision.util.ValidationUtil"%>
<%@include file="taglib_includes.jsp" %>
<%@include file="MagnifierFunction.jsp"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@page import="com.vision.wb.ReportSuiteWb"%>
<%@page import="com.vision.wb.VisionVariablesWb"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.vb.ReportsWriterVb"%>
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
	ReportsWriterVb reportsWriterVb = null;
	NumSubTabVb vObjNumTab   = null;
	AlphaSubTabVb vObjAlphaTab = null;
	ArrayList statusArrayC = null;
	ArrayList recordIArrayC = null;
	ArrayList categoryArrayC = null;
	ArrayList subCategoryArrayC = null;
	ArrayList reportTypeArrayC = null;
	ArrayList displayTypeArrayC = null;
	ArrayList orientationArrayC = null;
	ArrayList labelRowCountAC = null;
	ArrayList labelColumnCountAC = null;
	
	HttpSession httpses = request.getSession();
	int queryPopupLength = -1;
	if(session.getAttribute("QueryPopupResult")!=null){
		String listResult =(String) session.getAttribute("QueryPopupResult");
		queryPopupLength = Integer.parseInt(listResult);
	}
	if(httpses.getAttribute("pageLoadValues") != null){
		List list = (ArrayList)httpses.getAttribute("pageLoadValues");
		if (list != null && list.size()>0){
			statusArrayC = (ArrayList) list.get(0);
			recordIArrayC = (ArrayList) list.get(1);
			categoryArrayC =  (ArrayList) list.get(2);
			subCategoryArrayC = (ArrayList) list.get(3);
			reportTypeArrayC = (ArrayList) list.get(4);
			displayTypeArrayC = (ArrayList) list.get(5);
			orientationArrayC = (ArrayList) list.get(6);
			
		}		
	}
	if("Clear".equalsIgnoreCase(actionType)){
		reportsWriterVb = new ReportsWriterVb();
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
		reportsWriterVb = (ReportsWriterVb)exceptionCode.getOtherInfo();
		actionType = exceptionCode.getActionType();
	}
	if(request.getAttribute("QueryResults") != null){
		List queryList = (ArrayList)request.getAttribute("QueryResults");
		actionType = (String)queryList.get(0);
		exceptionCode = (ExceptionCode)queryList.get(1);
		reportsWriterVb = (ReportsWriterVb)exceptionCode.getOtherInfo();
		if(exceptionCode.getErrorCode()==16){
			strSeverity = "F";
			strResult = exceptionCode.getErrorMsg();
	}
	}
	String popup  ="";
	%>
<script type="text/javascript" src="js/jquery.dataTables.js"></script>
<script>
var dbStatus = '<%=reportsWriterVb.getDbStatus()%>';
screenVerificationReqd = '<%=reportsWriterVb.isVerificationRequired()%>';
actionType = '<%=actionType%>';
actionSeverity = 'S';
recordMaker = '<%=reportsWriterVb.getMaker()%>';
recordIndicator = '<%=reportsWriterVb.getRecordIndicator()%>';
actionSeverity = '<%=strSeverity%>';
function disableKeyFields(disableValue){
	document.frmReportSuite.txtReportId.disabled = disableValue;
	if(disableValue == true){
		$("#imgCountry").removeAttr('onclick');
		$("#imgCountry").css('cursor','default');
		$("#imgLeBook").removeAttr('onclick');
		$("#imgLeBook").css('cursor','default');
	}
	document.frmReportSuite.lstRecordIndicator.disabled = disableValue;
	$('#lstRecordIndicator').trigger("liszt:updated");
}
function fnClear(){
	$("#txtCsrfPreventionSalt").prop("disabled",false);
	fnSubmitForm("clearReportSuite.html","frmReportSuite");
}
function fnCopy(){
	document.getElementById('idPreviousActionType').value = 'Copy';
	if(document.getElementById("divMakerVerifier1")){
		document.getElementById("divMakerVerifier1").style.display='none';
	}
	fnSetProfile('<%=reportsWriterVb.getRecordIndicator() == -1 ? 0 : reportsWriterVb.getRecordIndicator()%>','Copy','<%=reportsWriterVb.isVerificationRequired()%>','<%=reportsWriterVb.getMaker()%>',currentMaker, pAdd, pModify, pDelete, pInquiry, pVerification, actionSeverity);	
	disableKeyFields(false);
}
var ajx_req1;
function fnQuery(){
	$("#txtCsrfPreventionSalt").prop("disabled",false);
	document.getElementById('lightcontentreview').style.display='none';
	document.getElementById('fadecontentreview').style.display='none';
	<%if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length()>0){%>
		sessionStorage.removeItem("popup");
		disableKeyFields(false);
		fnSubmitForm("queryReportSuite.html","frmReportSuite");	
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
		queryString = $("#frmReportSuite").serialize();
	    if(ajx_req1){
		  	ajx_req1.abort();
	   	}
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'queryPopupReportSuite.html?'+queryString,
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
			 		  $('#lightcontent').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/></p>');
			      }
	 			}
		  });
}

function fnReview(){
	isReviewWindowOpen=true;
	var reportId = '';
	var saltToken = "<c:out value='${csrfPreventionSalt}'/>"
	if(document.getElementById('txtReportId')){
		reportId=document.getElementById('txtReportId').value;
	}
	var queryString='';
	queryString=queryString+'reportId='+reportId;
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
 	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'reviewReportSuite.html?'+queryString,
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
	if(!stringHasValue(document.getElementById('txtReportId').value)){
		showAlert("<message:message code='reportId' javaScriptEscape='true' />", "<message:message code='alertReportId' javaScriptEscape='true' />", "error", 'txtReportId');
		return false;
	}
	$('#txtReportId').val($('#txtReportId').val().toUpperCase());
	if(!stringHasValue(document.getElementById('txtReportDescription').value)){
		showAlert("<message:message code='reportDescription' javaScriptEscape='true' />", "<message:message code='alertDescription' javaScriptEscape='true' />", "error", 'txtReportDescription');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtReportTitle').value)){
		showAlert("<message:message code='reportTitle' javaScriptEscape='true' />", "<message:message code='alertReportTitle' javaScriptEscape='true' />", "error", 'txtReportTitle');
		return false;
	}
	if(document.getElementById('lstReportCategory').value =='-1'){
		showAlert("<message:message code='reportCategory' javaScriptEscape='true' />", "<message:message code='alertReportCategory' javaScriptEscape='true' />", "error", 'lstReportCategory');
		return false;
	}
	if(document.getElementById('lstSubCategory').value =='-1'){
		showAlert("<message:message code='reportSubCategory' javaScriptEscape='true' />", "<message:message code='alertReportSubCategory' javaScriptEscape='true' />", "error", 'lstSubCategory');
		return false;
	}
	if(document.getElementById('lstLabelRowCount').value =='-1'){
		showAlert("<message:message code='labelRowCount' javaScriptEscape='true' />", "<message:message code='alertLabelRowCount' javaScriptEscape='true' />", "error", 'lstLabelRowCount');
		return false;
	}
	if(document.getElementById('lstLabelColCount').value =='-1'){
		showAlert("<message:message code='labelColumnCount' javaScriptEscape='true' />", "<message:message code='alertLabelColCount' javaScriptEscape='true' />", "error", 'lstLabelColCount');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtProcedure1').value)){
		showAlert("<message:message code='reportProcedure' javaScriptEscape='true' />", "<message:message code='alertReportProcedure' javaScriptEscape='true' />", "error", 'txtProcedure1');
		return false;
	}
	$('#txtProcedure1').val($('#txtProcedure1').val().toUpperCase());
	if(document.getElementById('lstOrientation').value =='-1'){
		showAlert("<message:message code='orientation' javaScriptEscape='true' />", "<message:message code='alertOrientation' javaScriptEscape='true' />", "error", 'lstOrientation');
		return false;
	}
	if(document.getElementById('lstReportType').value =='-1'){
		showAlert("<message:message code='reportType' javaScriptEscape='true' />", "<message:message code='alertReportType' javaScriptEscape='true' />", "error", 'lstReportType');
		return false;
	}
	if(document.getElementById('lstReportType').value =='R' || document.getElementById('lstReportType').value =='L'){
		document.getElementById('lstDisplayType').value = 'G';
		$('#lstDisplayType').trigger("liszt:updated");
	}else if(document.getElementById('lstReportType').value =='D'){
		document.getElementById('lstDisplayType').value = 'C';
		$('#lstDisplayType').trigger("liszt:updated");
	}
	if(document.getElementById('lstRwStatus').value =='-1'){
		document.getElementById('lstRwStatus').value = '0';
		$('#lstRwStatus').trigger("liszt:updated");
	}
	chkFlag();
	return true;
}
function fnAdd(){
	if(fnValidate()){
		if(document.getElementById('lstRwStatus').value != 0){
			$.msgBox({
			    title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertAdditionofonlyactiverecordisallowed' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstRwStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstRwStatus').focus(); }
			});
			return;
		}
		
		fnSubmitForm("addReportSuite.html","frmReportSuite");
	}
}
function fnModify(){
	if(fnValidate()){
		if(dbStatus == 9 && document.getElementById('lstRwStatus').value == 9){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertCannotmodifyadeletedrecord' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstRwStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstRwStatus').focus(); }
			});			
			return false;
		}
		if(document.getElementById('lstRecordIndicator').value == 3){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertDeletePendingrecordscannotbemodified' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstRwStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstRwStatus').focus(); }
			});
			return false;
		}
		if(document.getElementById('lstRwStatus').value == 9){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertDeleteStatuscannotbesetthroughModifyoption' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstRwStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstRwStatus').focus(); }
			});
			return false;
		}
		if ((!(dbStatus == 0)) && (!(document.getElementById('lstRwStatus').value == 0))){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertModifyallowedonlyforActiveRecord' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstRwStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstRwStatus').focus(); }
			});
			return false;
		}
		if(document.getElementById('lstRecordIndicator').selectedItem && document.getElementById('lstRecordIndicator').value == 2 
				&& document.getElementById('lstRwStatus').selectedItem && (document.getElementById('lstRwStatus').value == 1 
						|| document.getElementById('lstRwStatus').value == 9 || document.getElementById('lstRwStatus').value == 2)){
			document.getElementById('lstRwStatus').focus();
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertOnlyactiverecordisallowedforAddPending' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstRwStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstRwStatus').focus(); }
			});
			return false;
		}
		if(document.getElementById('lstRecordIndicator').value == 2 && document.getElementById('lstRwStatus').value !=0){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertOnlyactiverecordisallowedforAddPending' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstRwStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstRwStatus').focus(); }
			});
			return false;
		}
		if(document.getElementById('lstRecordIndicator').selectedItem && document.getElementById('lstRecordIndicator').value == -1 
				&& document.getElementById('lstRwStatus').value != 0){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertAdditionofonlyactiverecordisallowed' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstRwStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstRwStatus').focus(); }
			});
			return false;
		}
		fnSubmitForm("modifyReportSuite.html","frmReportSuite");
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
		fnSubmitForm("deleteReportSuite.html","frmReportSuite");
	}
}
function fnApprove(){
	if(fnValidate()){
		fnSubmitForm("approveReportSuite.html","frmReportSuite");
	}
}
function fnReject(){
	if(fnValidate()){
		fnSubmitForm("rejectReportSuite.html","frmReportSuite");
	}
}
function chkFlag(){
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
	fnSubmitForm("queryReportSuite.html","frmReportSuite");
}
function isValidTableName(e,vfield){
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
	else if ((("ABCDEFGHIJKLMNOPQRSTUVWXYZ123456789_").indexOf(keychar) > -1))
		return true;
	else
		return false;
}
function fnClearPromptIds(){
	if(!stringHasValue(document.getElementById('txtPromptId1').value)&& (stringHasValue(document.getElementById('txtPromptId1Desc').value))){
		document.getElementById('txtPromptId1Desc').value = "";
	}else if(!stringHasValue(document.getElementById('txtPromptId2').value)&& (stringHasValue(document.getElementById('txtPromptId2Desc').value))){
		document.getElementById('txtPromptId2Desc').value = "";
	}else if(!stringHasValue(document.getElementById('txtPromptId3').value)&& (stringHasValue(document.getElementById('txtPromptId3Desc').value))){
		document.getElementById('txtPromptId3Desc').value = "";
	}else if(!stringHasValue(document.getElementById('txtPromptId4').value)&& (stringHasValue(document.getElementById('txtPromptId4Desc').value))){
		document.getElementById('txtPromptId4Desc').value = "";
	}else if(!stringHasValue(document.getElementById('txtPromptId5').value)&& (stringHasValue(document.getElementById('txtPromptId5Desc').value))){
		document.getElementById('txtPromptId5Desc').value = "";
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
<form  action="post" name="frmReportSuite" id="frmReportSuite">
<input type="hidden" id="popup" name="popup"/>
<input type="hidden" id="idPreviousActionType" name="previousActionType"/>
<input type="hidden" name="dateCreation" value="<%=reportsWriterVb.getDateCreation()%>"/>
	<input type="hidden" name="dateLastModified" value="<%=reportsWriterVb.getDateLastModified()%>"/>
	<input type="hidden" name="maker" value="<%=reportsWriterVb.getMaker()%>"/>
	<input type="hidden" name="verifier" value="<%=reportsWriterVb.getVerifier()%>"/>
	<input type="hidden" name="csrfPreventionSalt" id="txtCsrfPreventionSalt" value="<c:out value='${csrfPreventionSalt}'/>"/>
		
		<table border="0"  id="tableID"  width="100%" cellpadding="0" cellspacing="1">
		<tbody>
			<tr>
				<td nowrap><message:message code="recordIndicator" /></td>
				<td >
			       <select class='chosen-select'  name="recordIndicator" id="lstRecordIndicator" style="width:358px;">
			       <option value="-1"><message:message code="select" /></option>
			       <% for (Ctr = 0; Ctr < recordIArrayC.size(); Ctr++){
						vObjNumTab = (NumSubTabVb) recordIArrayC.get(Ctr);
						if (reportsWriterVb.getRecordIndicator()== vObjNumTab.getNumSubTab()){%>
						<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
						<%}else{%>
						<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
						<%}}%>
						</select>
				</td>
				<td nowrap><message:message code="status" /></td>
				<td>
						<select class='chosen-select'  name="rwStatus" id="lstRwStatus" style="width:358px;">
						<option value="-1"><message:message code="select" /></option>
						<% for (Ctr = 0; Ctr < statusArrayC.size(); Ctr++){
							vObjNumTab = (NumSubTabVb) statusArrayC.get(Ctr);
							if (reportsWriterVb.getRwStatus()== vObjNumTab.getNumSubTab()){%>
								<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
							<%}else{%>
								<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
							<%}}%>
						</select>
				</td>
			</tr>
			<tr>
				<td nowrap id="tdID"><message:message code="reportId" />&nbsp;<span style="color:red;">*</span></td>
				 <td id="tdID">
					<input type="text" style="width: 350px;text-transform: uppercase" autocomplete="off" size="25" 
					onblur="fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
					maxlength="10" value="<%=reportsWriterVb.getReportId()!=null?reportsWriterVb.getReportId():""%>" id="txtReportId" name="reportId" class=" x-form-text x-form-field">
				</td>
			</tr>
			<tr>
				<td nowrap id="tdID"><message:message code="description" /></td>
				 <td id="tdID">
					<input type="text" style="width: 350px" autocomplete="off" 
					size="25" maxlength="100" value="<%=reportsWriterVb.getReportDescription()!=null?reportsWriterVb.getReportDescription():""%>" id="txtReportDescription" name="reportDescription" class=" x-form-text x-form-field">
				</td>
				<td nowrap id="tdID"><message:message code="reportTitle" /></td>
				 <td id="tdID">
					<input type="text" style="width: 350px;" autocomplete="off" size="25" 
					maxlength="100" value="<%=reportsWriterVb.getReportTitle()!=null?reportsWriterVb.getReportTitle():""%>" id="txtReportTitle" name="reportTitle" class=" x-form-text x-form-field">
				</td>
			</tr>
			<tr>
				<td nowrap id="tdID">Report Category Link</td>
				<td id="tdID">
					<img src="images/folder.png" id="imgFolder" style="cursor:pointer;" class="folder" onclick="fnReportCategoryLink();fnRevDrag();"/>
				</td>
			</tr>
			<tr style="display: none;">	
				<td nowrap id="tdID"><message:message code="reportCategory"/></td>
				<td id="tdID">
					<select class='chosen-select' name="reportCategory" id="lstReportCategory" style="width:358px;">
					<option value="-1"><message:message code="select" /></option>
					<% for (Ctr = 0; Ctr < categoryArrayC.size(); Ctr++){
						vObjAlphaTab = (AlphaSubTabVb) categoryArrayC.get(Ctr);
						if(ValidationUtil.isValid(reportsWriterVb.getReportCategory())){%>
								<option <%if (reportsWriterVb.getReportCategory().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>Selected <%}%> value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
						<%}else{%>
							<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
						<%}}%>
					</select>
				</td>
				<td nowrap id="tdID"><message:message code="reportSubCategory"/></td>
				<td id="tdID">
					<select class='chosen-select'  name="subCategory" id="lstSubCategory" style="width:358px;">
					<option value="-1"><message:message code="select" /></option>
					<% for (Ctr = 0; Ctr < subCategoryArrayC.size(); Ctr++){
						vObjAlphaTab = (AlphaSubTabVb) subCategoryArrayC.get(Ctr);
						if(ValidationUtil.isValid(reportsWriterVb.getSubCategory())){%>
								<option <%if (reportsWriterVb.getSubCategory().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>Selected <%}%> value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
						<%}else{%>
							<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
						<%}}%>
					</select>
				</td>
			</tr>
			<tr>
			<td nowrap id="tdID"><message:message code="labelRowCount"/></td>
				<td id="tdID">
					<select class='chosen-select'  name="labelRowCount" id="lstLabelRowCount" style="width:358px;">
					<%-- <option selected value="-1"><message:message code="select" /></option> --%>
			         	<option <% if(reportsWriterVb.getLabelRowCount()== 1){%> selected<% }%> value="1">1</option>
			         	<option <% if(reportsWriterVb.getLabelRowCount()== 2){ %> selected <% }%> value="2">2</option>
					</select>
				</td>
				<td nowrap id="tdID"><message:message code="labelColumnCount"/></td>
				<td id="tdID">
					<select class='chosen-select'  name="labelColCount" id="lstLabelColCount" style="width:358px;">
					<%-- <option value="-1"><message:message code="select" /></option> --%>
						<option <% if(reportsWriterVb.getLabelColCount()== 1){%> selected<% }%> value="1">1</option>
			         	<option <% if(reportsWriterVb.getLabelColCount()== 2){ %> selected <% }%> value="2">2</option>
			         	<option <% if(reportsWriterVb.getLabelColCount()== 3){ %> selected <% }%> value="3">3</option>
					</select>
				</td>
			</tr>
			<tr>
			<td nowrap id="tdID"><message:message code="reportProcedure" /></td>
				 <td id="tdID">
					<input type="text" style="width: 350px;text-transform: uppercase" autocomplete="off" size="25" 
					onblur="fnEnterAlphaNumber(event, this);" onkeyup="return isValidTableName(event, this);" onkeypress="return isValidTableName(event, this);" 
					maxlength="30" value="<%=reportsWriterVb.getProcedure1()!=null?reportsWriterVb.getProcedure1():""%>" id="txtProcedure1" name="procedure1" class=" x-form-text x-form-field">
			</td>
			<td nowrap id="tdID"><message:message code="orientation" /></td>
				 <td id="tdID">
					<select class='chosen-select'  name="orientation" id="lstOrientation" style="width:358px;">
					<%-- <option value="-1"><message:message code="select" /></option> --%>
					<% for (Ctr = 0; Ctr < orientationArrayC.size(); Ctr++){
						vObjAlphaTab = (AlphaSubTabVb) orientationArrayC.get(Ctr);
						if(ValidationUtil.isValid(reportsWriterVb.getOrientation())){%>
								<option <%if (reportsWriterVb.getOrientation().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>Selected <%}%> value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
						<%}else{%>
							<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
						<%}}%>
					</select>
				</td>
			</tr>
			<tr>
				<td nowrap id="tdID"><message:message code="reportType" /></td>
					<td id="tdID">
					<select class='chosen-select'  name="reportType" id="lstReportType" onChange="fnTemplateEnable('lstReportType');" style="width:358px;">
					<option value="-1"><message:message code="select" /></option>
						<% for (Ctr = 0; Ctr < reportTypeArrayC.size(); Ctr++){
						vObjAlphaTab = (AlphaSubTabVb) reportTypeArrayC.get(Ctr);
						if(ValidationUtil.isValid(reportsWriterVb.getReportType())){%>
								<option <%if (reportsWriterVb.getReportType().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>Selected <%}%> value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
						<%}else{%>
							<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
						<%}}%>
					</select>
				</td>
				<td nowrap id="tdID"><message:message code="displayType" /></td>
					<td id="tdID">
					<select class='chosen-select' class='chosen-select'  name="displayType" id="lstDisplayType" style="width:358px;">
					<option value="-1"><message:message code="select" /></option>
						<% for (Ctr = 0; Ctr < displayTypeArrayC.size(); Ctr++){
						vObjAlphaTab = (AlphaSubTabVb) displayTypeArrayC.get(Ctr);
						String displayTypeValues = reportsWriterVb.getDisplayType();
						if(displayTypeValues==null){
							 displayTypeValues = "-1";
						}
						if (displayTypeValues.equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
							<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
						<%}else{%>
							<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
						<%}}%>	
					</select>
				</td>
			</tr>
			<tr>
				<td nowrap id="tdID"><message:message code="pdfWidth" /></td>
					<td id="tdID">
					<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="pdfWidth" style="width: 350px;text-align: right;"
					maxlength="4" id="txtPdfWidth" value="<%=reportsWriterVb.getPdfWidth() == 0 ? "" : reportsWriterVb.getPdfWidth()  %>" onkeypress="return blockNonNumbers(this, event, false, false);" 
					onBlur="fnOnlyInt(event, this);">
				</td>
				<td nowrap id="tdID"><message:message code="pdfHeight" /></td>
					<td id="tdID">
					<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="pdfHeight" style="width: 350px;text-align: right; "
					maxlength="4" id="txtPdfHeight" value="<%=reportsWriterVb.getPdfHeight() == 0 ? "" : reportsWriterVb.getPdfHeight() %>" onkeypress="return blockNonNumbers(this, event, false, false);" 
					onBlur="fnOnlyInt(event, this);">
				</td>
			</tr>
			<tr>
					<td id="tdID" nowrap><message:message code="burstOption"/></td>
					<td id="tdID">
					<input type="checkbox" onClick="checkBoxDisableNo(this);" onChange="checkBoxDisableNo(this)" name="BurstFlag" id="txtBurstFlag" 
					<%if("y".equalsIgnoreCase(reportsWriterVb.getBurstFlag())){ %>checked="checked" value="Y"<%}else{%> value="N" <%}%>>
					
				</td>
			</tr>	
			<tr>
				<td nowrap id="tdID"><message:message code="displayOrder" /></td>
				 <td id="tdID">
					<input type="text" style="width: 350px;text-align: right; text-transform: uppercase" autocomplete="off" 
					size="25" onkeypress="return blockNonNumbers(this, event, false, false);" onKeyUp="blockNonNumbers(this, event, false, false);"
					maxlength="4" value="<%=reportsWriterVb.getDisplayOrder() == -1 ? "" : reportsWriterVb.getDisplayOrder()%>" id="txtDisplayOrder" name="displayOrder" class=" x-form-text x-form-field">
				</td>
				<td nowrap id="tdID"><message:message code="scallingFactor" /></td>
				<td>
				<select class='chosen-select' class='chosen-select'  name="scallingFactor" id="lstScallingFactor" style="width:358px;">
					<option value="1">1</option>
					<option value="1000">1,000</option>
					<option value="1000000">1,000,000</option>
				     <%-- <% String displayTypeValues = reportsWriterVb.getScallingFactor();%>
						 <% if(displayTypeValues.equalsIgnoreCase("1000000")){%>
							<option Selected value = "1000000" >  1,000,000</option>
						 <%}%>
						 <% if(displayTypeValues.equalsIgnoreCase("1000")){%>
						   <option Selected value = "1000" >  1,000</option>
						 <%}%>
						 <%if(displayTypeValues.equalsIgnoreCase("1")){%>
						 	<option Selected  value = "1" >  1</option>	
						 <%}%> --%>
				</select>
				</td>
			</tr>
			<tr>
			    <td id="tdID" nowrap><message:message code="ddFlag"/></td>
					<td id="tdID">
					<input type="checkbox"  onClick="checkBoxDisableNo(this);" onChange="checkBoxDisableNo(this);" name="ddFlag" id="txtDdFlag" <%if("y".equalsIgnoreCase(reportsWriterVb.getDdFlag())){ %>checked="checked" value="Y"<%}else{%> value="N" <%}%>>
				</td>
				<td nowrap id="tdID"><message:message code="ddReportId" /></td>
				 <td id="tdID">
					<input type="text" style="width: 350px;text-transform: uppercase" autocomplete="off" readonly="readonly"
					size="25" onblur="fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
					maxlength="10" value="<%=reportsWriterVb.getDdReportId()!=null?reportsWriterVb.getDdReportId():""%>" id="txtDDReportId" name="ddReportId" class=" x-form-text x-form-field">
					<img src="images/nav_screen_23.png" id='imgDDReportId' class="magimg"  style="cursor:default;"/>
				
				</td>
			</tr>
			<tr>
				<td nowrap id="tdID"><message:message code="templateName" /></td>
				 <td id="tdID">
					<input type="file" id="file" name="file" style="display: none" onChange="load_image(this,this.value)" />
			        <input type="text" class="x-form-text x-form-field" name="templateName" id="txtTemplateName" value="<%=reportsWriterVb.getTemplateName() %>" readonly="readonly";
			        onkeyup="return isValidFileName(event,this);" onkeypress="return isValidFileName(event,this)" style="width:350px;text-transform:uppercase" maxlength="30" />
				    <img src="images/article.gif" id="imgtemplateName1"  style="cursor:default;vertical-align: middle;"/>
				</td>
			</tr>
			<tr>
				<td colspan="6" id="tdID"><hr id="hrcol"></td>
			</tr>
			<tr>
				<td colspan="4" id="tdID" style="font-weight: bold !important;color: #29ABE1 !important"><message:message code="prompts"/></td>
			</tr>
			<tr>
				<td nowrap id="tdID"><message:message code="promptId1" /></td>
				 <td id="tdID">
					<input type="text" style="width: 350px;text-transform: uppercase" autocomplete="off" 
					size="25" onblur="fnEnterAlphaNumber(event, this);fnClearPromptIds()" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
					maxlength="10" value="<%=reportsWriterVb.getPromptId1()!=null?reportsWriterVb.getPromptId1():""%>" id="txtPromptId1" name="promptId1" class=" x-form-text x-form-field">
					<img src="images/nav_screen_23.png" id='imgPromptId1' class="magimg" onclick="fnPromptIds('txtPromptId1', 'txtPromptId1Desc', '<message:message code='promptId1' />')"/>
				</td>
				<td nowrap id="tdID"><message:message code="description" /></td>
				 <td id="tdID">
					<input type="text" style="width: 350px;" autocomplete="off" size="25" 
					maxlength="45" value="<%=reportsWriterVb.getPromptId1Desc()!=null?reportsWriterVb.getPromptId1Desc():""%>" readonly="readonly" id="txtPromptId1Desc" name="promptId1Desc" class=" x-form-text x-form-field">
				</td>
			</tr>
			<tr>
				<td nowrap id="tdID"><message:message code="promptId1" /> <message:message code="label" /></td>
				 <td id="tdID">
					<input type="text" style="width: 350px;" autocomplete="off" 
					size="25" maxlength="50" value="<%=reportsWriterVb.getPromptLabel1()!=null?reportsWriterVb.getPromptLabel1():""%>" id="txtPromptLabel1" name="promptLabel1" class=" x-form-text x-form-field">
				</td>
				<td nowrap id="tdID"><message:message code="promptPosition" /> 1</td>
				 <td id="tdID">
					<input  type="text" style="width: 350px; text-align: right;" autocomplete="off" maxlength="1"
					value="<%=reportsWriterVb.getPromptPosition1()!=null?reportsWriterVb.getPromptPosition1():""%>" onkeypress="return blockNonNumbers(this, event, false, false);" id="txtPromptPosition1" 
					name="promptPosition1" onBlur="fnOnlyInt(event, this);" class=" x-form-text x-form-field">
				</td>
			</tr>
			<tr>
				<td nowrap id="tdID"><message:message code="promptMacroMappings" /> 1</td>
				<td id="tdID" colspan="2">
				<textarea name="promptMacroMappings1" maxlength="1000" class="txt" style="width: 350px;background-color: white;border: 1px solid #29abe1;font-color= black;overflow: auto;border-width: 1px;" id="txtPromptMacroMappings1"  
				cols="64" rows="3"><%=reportsWriterVb.getPromptMacroMappings1()!=null?reportsWriterVb.getPromptMacroMappings1():""%></textarea>
				</td>
			</tr>
			<tr>
				<td nowrap id="tdID"><message:message code="promptId2" /></td>
				 <td id="tdID">
					<input type="text" style="width: 350px;text-transform: uppercase" autocomplete="off" 
					size="25" onblur="fnEnterAlphaNumber(event, this);fnClearPromptIds()" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
					maxlength="10" value="<%=reportsWriterVb.getPromptId2()!=null?reportsWriterVb.getPromptId2():""%>" id="txtPromptId2" name="promptId2" class=" x-form-text x-form-field">
					<img src="images/nav_screen_23.png" id='imgPromptId2' class="magimg" onclick="fnPromptIds('txtPromptId2', 'txtPromptId2Desc', '<message:message code='promptId2' />')"/>
				</td>
				<td nowrap id="tdID"><message:message code="description" /></td>
				 <td id="tdID">
					<input type="text" style="width: 350px;" autocomplete="off" size="25" 
					maxlength="45" value="<%=reportsWriterVb.getPromptId2Desc()!=null?reportsWriterVb.getPromptId2Desc():""%>" readonly="readonly" id="txtPromptId2Desc" name="promptId2Desc" class=" x-form-text x-form-field">
				</td>
			</tr>
			<tr>
				<td nowrap id="tdID"><message:message code="promptId2" /> <message:message code="label" /></td>
				 <td id="tdID">
					<input type="text" style="width: 350px;" autocomplete="off" 
					size="25" maxlength="50" value="<%=reportsWriterVb.getPromptLabel2()!=null?reportsWriterVb.getPromptLabel2():""%>" id="txtPromptLabel2" name="promptLabel2" class=" x-form-text x-form-field">
				</td>
				<td nowrap id="tdID"><message:message code="promptPosition" /> 2</td>
				 <td id="tdID">
					<input type="text" style="width: 350px; text-align: right;" autocomplete="off" onkeypress="return blockNonNumbers(this, event, false, false);" onBlur="fnOnlyInt(event, this);"
					 maxlength="1" value="<%=reportsWriterVb.getPromptPosition2()!=null?reportsWriterVb.getPromptPosition2():""%>" id="txtPromptPosition2" name="promptPosition2" class=" x-form-text x-form-field">
				</td>
			</tr>
			<tr>
				<td nowrap id="tdID"><message:message code="promptMacroMappings" /> 2</td>
				<td id="tdID" colspan="2">
				<textarea name="promptMacroMappings2" maxlength="1000" class="txt" style="width: 350px;background-color: white;border: 1px solid #29abe1;font-color= black;overflow: auto;border-width: 1px;" id="txtPromptMacroMappings2"  
				cols="64" rows="3"><%=reportsWriterVb.getPromptMacroMappings2()!=null?reportsWriterVb.getPromptMacroMappings2():""%></textarea>
				</td>
			</tr>
			<tr>
				<td nowrap id="tdID"><message:message code="promptId3" /></td>
				 <td id="tdID">
					<input type="text" style="width: 350px;text-transform: uppercase" autocomplete="off" 
					size="25" onblur="fnEnterAlphaNumber(event, this);fnClearPromptIds()" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
					maxlength="10" value="<%=reportsWriterVb.getPromptId3()!=null?reportsWriterVb.getPromptId3():""%>" id="txtPromptId3" name="promptId3" class=" x-form-text x-form-field">
					<img src="images/nav_screen_23.png" id='imgPromptId3' class="magimg" onclick="fnPromptIds('txtPromptId3', 'txtPromptId3Desc', '<message:message code='promptId3' />')"/>
				</td>
				<td nowrap id="tdID"><message:message code="description" /></td>
				 <td id="tdID">
					<input type="text" style="width: 350px;" autocomplete="off" size="25" 
					maxlength="45" value="<%=reportsWriterVb.getPromptId3Desc()!=null?reportsWriterVb.getPromptId3Desc():""%>" readonly="readonly" id="txtPromptId3Desc" name="promptId3Desc" class=" x-form-text x-form-field">
				</td>
			</tr>
			<tr>
				<td nowrap id="tdID"><message:message code="promptId3" /> <message:message code="label" /></td>
				 <td id="tdID">
					<input type="text" style="width: 350px;" autocomplete="off" 
					size="25" maxlength="50" value="<%=reportsWriterVb.getPromptLabel3()!=null?reportsWriterVb.getPromptLabel3():""%>" id="txtPromptLabel3" name="promptLabel3" class=" x-form-text x-form-field">
				</td>
				<td nowrap id="tdID"><message:message code="promptPosition" /> 3</td>
				 <td id="tdID">
					<input type="text" style="width: 350px;text-align: right;" autocomplete="off" onkeypress="return blockNonNumbers(this, event, false, false);" onBlur="fnOnlyInt(event, this);"
					 maxlength="1" value="<%=reportsWriterVb.getPromptPosition3()!=null?reportsWriterVb.getPromptPosition3():""%>" id="txtPromptPosition3" name="promptPosition3" class=" x-form-text x-form-field">
				</td>
			</tr>	
			<tr>
				<td nowrap id="tdID"><message:message code="promptMacroMappings" /> 3</td>
				<td id="tdID" colspan="2">
				<textarea name="promptMacroMappings3" maxlength="1000" class="txt" style="width: 350px;background-color: white;border: 1px solid #29abe1;font-color= black;overflow: auto;border-width: 1px;" id="txtPromptMacroMappings3"  
				cols="64" rows="3"><%=reportsWriterVb.getPromptMacroMappings3()!=null?reportsWriterVb.getPromptMacroMappings3():""%></textarea>
				</td>
			</tr>	
			<tr>
				<td nowrap id="tdID"><message:message code="promptId4" /></td>
				 <td id="tdID">
					<input type="text" style="width: 350px;text-transform: uppercase" autocomplete="off" 
					size="25" onblur="fnEnterAlphaNumber(event, this);fnClearPromptIds()" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
					maxlength="10" value="<%=reportsWriterVb.getPromptId4()!=null?reportsWriterVb.getPromptId4():""%>" id="txtPromptId4" name="promptId4" class=" x-form-text x-form-field">
					<img src="images/nav_screen_23.png" id='imgPromptId4' class="magimg" onclick="fnPromptIds('txtPromptId4', 'txtPromptId4Desc', '<message:message code='promptId4' />')"/>
				</td>
				<td nowrap id="tdID"><message:message code="description" /></td>
				 <td id="tdID">
					<input type="text" style="width: 350px;" autocomplete="off" size="25" 
					maxlength="45" value="<%=reportsWriterVb.getPromptId4Desc()!=null?reportsWriterVb.getPromptId4Desc():""%>" readonly="readonly" id="txtPromptId4Desc" name="promptId4Desc" class=" x-form-text x-form-field">
				</td>
			</tr>
			<tr>
				<td nowrap id="tdID"><message:message code="promptId4" /> <message:message code="label" /></td>
				 <td id="tdID">
					<input type="text" style="width: 350px;" autocomplete="off" 
					size="25" maxlength="50" value="<%=reportsWriterVb.getPromptLabel4()!=null?reportsWriterVb.getPromptLabel4():""%>" id="txtPromptLabel4" name="promptLabel4" class=" x-form-text x-form-field">
				</td>
				<td nowrap id="tdID"><message:message code="promptPosition" /> 4</td>
				 <td id="tdID">
					<input type="text" style="width: 350px;text-align: right;" autocomplete="off" onkeypress="return blockNonNumbers(this, event, false, false);" onBlur="fnOnlyInt(event, this);"
					 maxlength="1" value="<%=reportsWriterVb.getPromptPosition4()!=null?reportsWriterVb.getPromptPosition4():""%>" id="txtPromptPosition4" name="promptPosition4" class=" x-form-text x-form-field">
				</td>
			</tr>	
			<tr>
				<td nowrap id="tdID"><message:message code="promptMacroMappings" /> 4</td>
				<td id="tdID" colspan="2">
				<textarea name="promptMacroMappings4" maxlength="1000" class="txt" style="width: 350px;background-color: white;border: 1px solid #29abe1;font-color= black;overflow: auto;border-width: 1px;" id="txtPromptMacroMappings4"  
				cols="64" rows="3"><%=reportsWriterVb.getPromptMacroMappings4()!=null?reportsWriterVb.getPromptMacroMappings4():""%></textarea>
				</td>
			</tr>	
			<tr>
				<td nowrap id="tdID"><message:message code="promptId5" /></td>
				 <td id="tdID">
					<input type="text" style="width: 350px;text-transform: uppercase" autocomplete="off" 
					size="25" onblur="fnEnterAlphaNumber(event, this);fnClearPromptIds()" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
					maxlength="10" value="<%=reportsWriterVb.getPromptId5()!=null?reportsWriterVb.getPromptId5():""%>" id="txtPromptId5" name="promptId5" class=" x-form-text x-form-field">
					<img src="images/nav_screen_23.png" id='imgPromptId5' class="magimg" onclick="fnPromptIds('txtPromptId5', 'txtPromptId5Desc', '<message:message code='promptId5' />')"/>
				</td>
				<td nowrap id="tdID"><message:message code="description" /></td>
				 <td id="tdID">
					<input type="text" style="width: 350px;" autocomplete="off" size="25" 
					maxlength="45" value="<%=reportsWriterVb.getPromptId5Desc()!=null?reportsWriterVb.getPromptId5Desc():""%>" readonly="readonly" id="txtPromptId5Desc" name="promptId5Desc" class=" x-form-text x-form-field">
				</td>
			</tr>
			<tr>
				<td nowrap id="tdID"><message:message code="promptId5" /> <message:message code="label" /></td>
				 <td id="tdID">
					<input type="text" style="width: 350px;" autocomplete="off" 
					size="25" maxlength="50" value="<%=reportsWriterVb.getPromptLabel5()!=null?reportsWriterVb.getPromptLabel5():""%>" id="txtPromptLabel5" name="promptLabel5" class=" x-form-text x-form-field">
				</td>
				<td nowrap id="tdID"><message:message code="promptPosition" /> 5</td>
				 <td id="tdID">
					<input type="text" style="width: 350px;text-align: right;" autocomplete="off" onkeypress="return blockNonNumbers(this, event, false, false);" onBlur="fnOnlyInt(event, this);"
					maxlength="1" value="<%=reportsWriterVb.getPromptPosition5()!=null?reportsWriterVb.getPromptPosition5():""%>" id="txtPromptPosition5" name="promptPosition5" class=" x-form-text x-form-field">
				</td>
			</tr>
			<tr>
				<td nowrap id="tdID"><message:message code="promptMacroMappings" /> 5</td>
				<td id="tdID" colspan="2">
				<textarea name="promptMacroMappings5" maxlength="1000" class="txt" style="width: 350px;background-color: white;border: 1px solid #29abe1;font-color= black;overflow: auto;border-width: 1px;" id="txtPromptMacroMappings5"  
				cols="64" rows="3"><%=reportsWriterVb.getPromptMacroMappings5()!=null?reportsWriterVb.getPromptMacroMappings5():""%></textarea>
				</td>
			</tr>
			<tr>
				<td nowrap id="tdID"><message:message code="promptId6" /></td>
				 <td id="tdID">
					<input type="text" style="width: 350px;text-transform: uppercase" autocomplete="off" 
					size="25" onblur="fnEnterAlphaNumber(event, this);fnClearPromptIds()" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
					maxlength="10" value="<%=reportsWriterVb.getPromptId6()!=null?reportsWriterVb.getPromptId6():""%>" id="txtPromptId6" name="promptId6" class=" x-form-text x-form-field">
					<img src="images/nav_screen_23.png" id='imgPromptId6' class="magimg" onclick="fnPromptIds('txtPromptId6', 'txtPromptId6Desc', '<message:message code='promptId6' />')"/>
				</td>
				<td nowrap id="tdID"><message:message code="description" /></td>
				 <td id="tdID">
					<input type="text" style="width: 350px;" autocomplete="off" size="25" 
					maxlength="45" value="<%=reportsWriterVb.getPromptId6Desc()!=null?reportsWriterVb.getPromptId6Desc():""%>" readonly="readonly" id="txtPromptId6Desc" name="promptId6Desc" class=" x-form-text x-form-field">
				</td>
			</tr>
			<tr>
				<td nowrap id="tdID"><message:message code="promptId6" /> <message:message code="label" /></td>
				 <td id="tdID">
					<input type="text" style="width: 350px;" autocomplete="off" 
					size="25" maxlength="50" value="<%=reportsWriterVb.getPromptLabel6()!=null?reportsWriterVb.getPromptLabel6():""%>" id="txtPromptLabel6" name="promptLabel6" class=" x-form-text x-form-field">
				</td>
				<td nowrap id="tdID"><message:message code="promptPosition" /> 6</td>
				 <td id="tdID">
					<input type="text" style="width: 350px;text-align: right;" autocomplete="off" onkeypress="return blockNonNumbers(this, event, false, false);" onBlur="fnOnlyInt(event, this);"
					 maxlength="1" value="<%=reportsWriterVb.getPromptPosition6()!=null?reportsWriterVb.getPromptPosition6():""%>" id="txtPromptPosition6" name="promptPosition6" class=" x-form-text x-form-field">
				</td>
			</tr>	
			<tr>
				<td nowrap id="tdID"><message:message code="promptMacroMappings" /> 6</td>
				<td id="tdID" colspan="2">
				<textarea name="promptMacroMappings6" maxlength="1000" class="txt" style="width: 350px;background-color: white;border: 1px solid #29abe1;font-color= black;overflow: auto;border-width: 1px;" id="txtPromptMacroMappings6"  
				cols="64" rows="3"><%=reportsWriterVb.getPromptMacroMappings6()!=null?reportsWriterVb.getPromptMacroMappings6():""%></textarea>
				</td>
			</tr>	
			<tr>
				<td colspan="6" id="tdID"><hr id="hrcol"></td>
			</tr>
			<tr>
				<td colspan="4" id="tdID" style="color: #29ABE1 !important"><message:message code="captions"/></td>
			</tr>
			<tr>
				<td nowrap id="tdID"><message:message code="captionLabel1" /></td>
				 <td id="tdID">
					<input type="text" style="width: 350px" autocomplete="off" size="25" 
					maxlength="50" value="<%=reportsWriterVb.getCaption1()!=null?reportsWriterVb.getCaption1():""%>" id="txtCaption1" name="caption1" class=" x-form-text x-form-field">
				</td>
				<td nowrap id="tdID"><message:message code="captionLabel2" /></td>
				 <td id="tdID">
					<input type="text" style="width: 350px" autocomplete="off" size="25" 
					maxlength="50" value="<%=reportsWriterVb.getCaption2()!=null?reportsWriterVb.getCaption2():""%>" id="txtCaption2" name="caption2" class=" x-form-text x-form-field">
				</td>
			</tr>
			<tr>
				<td nowrap id="tdID"><message:message code="captionLabel3" /></td>
				 <td id="tdID">
					<input type="text" style="width: 350px" autocomplete="off" size="25" 
					maxlength="50" value="<%=reportsWriterVb.getCaption3()!=null?reportsWriterVb.getCaption3():""%>" id="txtCaption3" name="caption3" class=" x-form-text x-form-field">
				</td>
			</tr>
			<tr>
				<td colspan="6" id="tdID"><hr id="hrcol"></td>
			</tr>
			<tr>
				<td colspan="4" id="tdID" style="color: #29ABE1 !important"><message:message code="applicabilityFlags"/></td>
			</tr>
			<tr>
				<td id="tdID" nowrap><message:message code="country"/></td>
					<td id="tdID">
					<input type="checkbox" onClick="checkBoxDisableNo(this);" onChange="checkBoxDisableNo(this)" name="countryFlag" id="txtCountryFlag" 
					<%if("y".equalsIgnoreCase(reportsWriterVb.getCountryFlag())){ %>checked="checked" value="Y"<%}else{%> value="N" <%}%>>
					
				</td>
				<td id="tdID" nowrap><message:message code="leBook"/></td>
					<td id="tdID">
					<input type="checkbox" onClick="checkBoxDisableNo(this);" onChange="checkBoxDisableNo(this)" name="leBookFlag" id="txtLeBookFlag" <%if("y".equalsIgnoreCase(reportsWriterVb.getLeBookFlag())){ %>checked="checked" value="Y"<%}else{%> value="N" <%}%>>
				</td>
			</tr>
			<tr>
				<td id="tdID" nowrap><message:message code="legalVehicles"/></td>
					<td id="tdID">
					<input type="checkbox" onClick="checkBoxDisableNo(this);" onChange="checkBoxDisableNo(this)" name="legalVehiclesFlag" id="txtLegalVehiclesFlag" <%if("y".equalsIgnoreCase(reportsWriterVb.getLegalVehiclesFlag())){ %>checked="checked" value="Y"<%}else{%> value="N" <%}%>>
				</td>
				<%-- <td id="tdID" nowrap> <message:message code="regionProvince"/></td> --%>
				<td id="tdID" nowrap><message:message code="suppressZero"/></td>
					<td id="tdID">
					<input type="checkbox" onClick="checkBoxDisableNo(this);" onChange="checkBoxDisableNo(this)" name="supressZeroFlag" id="txtSupressZeroFlag" <%if("y".equalsIgnoreCase(reportsWriterVb.getSupressZeroFlag())){ %>checked="checked" value="Y"<%}else{%> value="N" <%}%>>
				</td>
					<td>
					<input type="hidden" onClick="checkBoxDisableNo(this);" onChange="checkBoxDisableNo(this)" name="regionProvinceFlag" id="txtRegionProvinceFlag" <%if("y".equalsIgnoreCase(reportsWriterVb.getRegionProvinceFlag())){ %>checked="checked" value="Y"<%}else{%> value="N" <%}%>>
				</td> 
			</tr>
			<tr>
				<%-- <td id="tdID" nowrap><message:message code="productSuperGroup"/></td> --%>
					<td>
					<input type="hidden" onClick="checkBoxDisableNo(this);" onChange="checkBoxDisableNo(this)" name="productSuperGroupFlag" id="txtProductSuperGroupFlag" <%if("y".equalsIgnoreCase(reportsWriterVb.getProductSuperGroupFlag())){ %>checked="checked" value="Y"<%}else{%> value="N" <%}%>>
				</td>
				<%-- <td id="tdID" nowrap><message:message code="oucAttribute"/></td> --%>
					<td>
					<input type="hidden" onClick="checkBoxDisableNo(this);" onChange="checkBoxDisableNo(this)" name="oucAttributeFlag" id="txtOucAttributeFlag" <%if("y".equalsIgnoreCase(reportsWriterVb.getOucAttributeFlag())){ %>checked="checked" value="Y"<%}else{%> value="N" <%}%>>
				</td>
			</tr>
			<tr>
				<%--<td id="tdID" nowrap> <message:message code="sbuCode"/></td> --%>
					<td>
					<input type="hidden" onClick="checkBoxDisableNo(this);" onChange="checkBoxDisableNo(this)" name="sbuCodeFlag" id="txtSbuCodeFlag" <%if("y".equalsIgnoreCase(reportsWriterVb.getSbuCodeFlag())){ %>checked="checked" value="Y"<%}else{%> value="N" <%}%>>
				</td>
				<%-- <td id="tdID" nowrap><message:message code="productAttribute"/></td> --%>
					<td>
					<input type="hidden" onClick="checkBoxDisableNo(this);" onChange="checkBoxDisableNo(this)" name="productAttributeFlag" id="txtProductAttributeFlag" <%if("y".equalsIgnoreCase(reportsWriterVb.getProductAttributeFlag())){ %>checked="checked" value="Y"<%}else{%> value="N" <%}%>>
				</td>
			</tr>
 			<tr>
			   <%--  <td id="tdID" nowrap><message:message code="accountOfficer"/> </td> --%>
					<td>
					<input type="hidden" onClick="checkBoxDisableNo(this);" onChange="checkBoxDisableNo(this)" name="accountOfficerFlag" id="txtAccountOfficerFlag" <%if("y".equalsIgnoreCase(reportsWriterVb.getAccountOfficerFlag())){ %>checked="checked" value="Y"<%}else{%> value="N" <%}%>>
				</td>
 				
			</tr>
			<tr>
				 <%-- <td nowrap id="tdID"> <message:message code="business"/></td> --%>
					<td>
					<input type="hidden" onClick="checkBoxDisableNo(this);" onChange="checkBoxDisableNo(this)" name="businessGroupFlag" id="txtBusinessGroupFlag" <%if("y".equalsIgnoreCase(reportsWriterVb.getBusinessGroupFlag())){ %>checked="checked" value="Y"<%}else{%> value="N" <%}%>>
				</td>				
			</tr>
			<tr>
				<td colspan="6" id="tdID"><hr id="hrcol"></td>
			</tr>
			<tr>
				<td colspan="4" id="tdID" style="color: #29ABE1 !important"><message:message code="parameters"/></td>
			</tr>
			<tr>
				<td nowrap id="tdID"><message:message code="parameter1" /></td>
				 <td id="tdID">
					<input type="text" style="width: 350px;" autocomplete="off" size="25" 
					maxlength="2000" value="<%=reportsWriterVb.getParameter1()!=null?reportsWriterVb.getParameter1():""%>" id="txtParameter1" name="parameter1" class=" x-form-text x-form-field">
				</td>
				<td nowrap id="tdID"><message:message code="parameter2" /></td>
				<td id="tdID">
					<input type="text" style="width: 350px;" autocomplete="off" size="25" 
					maxlength="2000" value="<%=reportsWriterVb.getParameter2()!=null?reportsWriterVb.getParameter2():""%>" id="txtParameter2" name="parameter2" class=" x-form-text x-form-field">
				</td>
			</tr>
			<tr>
				<td nowrap id="tdID"><message:message code="parameter3" /></td>
				 <td id="tdID">
					<input type="text" style="width: 350px;" autocomplete="off" size="25" 
					maxlength="2000" value="<%=reportsWriterVb.getParameter3()!=null?reportsWriterVb.getParameter3():""%>" id="txtParameter3" name="parameter3" class=" x-form-text x-form-field">
				</td>
				<td nowrap id="tdID"><message:message code="parameter4" /></td>
				<td id="tdID">
					<input type="text" style="width: 350px;" autocomplete="off" size="25" 
					maxlength="2000" value="<%=reportsWriterVb.getParameter4()!=null?reportsWriterVb.getParameter4():""%>" id="txtParameter4" name="parameter4" class=" x-form-text x-form-field">
				</td>
			</tr>
			<tr>
				<td nowrap id="tdID"><message:message code="parameter5" /></td>
				<td id="tdID">
					<input type="text" style="width: 350px;" autocomplete="off" size="25" 
					maxlength="2000" value="<%=reportsWriterVb.getParameter5()!=null?reportsWriterVb.getParameter5():""%>" id="txtParameter5" name="parameter5" class=" x-form-text x-form-field">
				</td>
			</tr>
			<tr>
				<td colspan="6" id="tdID"><hr id="hrcol"></td>
			</tr>
			<tr>
				<td nowrap id="tdID"><message:message code="filterString" /></td>
				<td id="tdID" colspan="2">
				<textarea name="filterString" maxlength="2000" class="txt" style="width: 350px;background-color: white;border: 1px solid #29abe1;font-color= black;overflow: auto;border-width: 1px;" id="txtFilterString"  cols="64" rows="5"><%=reportsWriterVb.getFilterString()!=null?reportsWriterVb.getFilterString():""%></textarea>
				</td>
			</tr>
			<tr><td id="tdID"></td></tr>	
</table>

	
	<% if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length() > 0){
		if("F".equalsIgnoreCase(strSeverity)){%>
			<script>
			actionType = '<%=reportsWriterVb.getPreviousActionType()%>';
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
				var limit = document.frmReportSuite.elements.length;
				for (i=0;i<limit;i++) {
					document.frmReportSuite.elements[i].disabled = true;
				}
			</script>
	<%}}%>
	<% if(!"Clear".equalsIgnoreCase(actionType) && ("S".equalsIgnoreCase(strSeverity))){%>
	<script type="text/javaScript">
		disableKeyFields(true);
	</script>
	<% }%>
	<script type="text/javascript">
	$(function() {
		$('#txtDateLastBackup').datepick();
	});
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
							<% if (reportsWriterVb.getMaker() != 0){%> <%=reportsWriterVb.getMaker()%> 
							<input type="hidden" name="htxtmainverifier" value="<%=reportsWriterVb.getMaker()%>"/><%}%>					
						</td>
						<td nowrap width="33.3%" style="padding-top:3px;padding-bottom:3px;">
							<b><message:message code="name"/>&nbsp;:&nbsp;&nbsp;</b>
							<% if (reportsWriterVb.getMaker() != 0){%> <%=reportsWriterVb.getMakerName()%> <%}%>
							<input type="hidden" name="makerName" value="<%=reportsWriterVb.getMakerName()%>"/>
						</td>
						<td nowrap style="float: right;padding-top:3px;padding-bottom:3px; padding-right: 10px;">
							<div style="width:190px;text-align: left;">
								<b><message:message code="dateCreated"/>&nbsp;&nbsp;:&nbsp;&nbsp;</b>
								<%=reportsWriterVb.getDateCreation()%>
								<input type="hidden" name="dateCreation" value="<%=reportsWriterVb.getDateCreation()%>"/>
							</div>
						</td>
					</tr>
			</table>
			<table border="0"  cellpadding="0" cellspacing="0"  id="makerTable1" width="98%">
					<tr style="background-color: #C9D8EB;">
					<td nowrap width="43.3%" style="padding-left:10px;padding-top:3px;padding-bottom:3px;">
						<b><message:message code="verifier" />&nbsp;:&nbsp;&nbsp;</b>
						<%if (reportsWriterVb.getVerifier() != 0){%> <%=reportsWriterVb.getVerifier()%> 
						<input type="hidden" name="htxtmainverifier" value="<%=reportsWriterVb.getVerifier()%>"/><%}%>					
					</td>
					<td nowrap width="33.3%" style="padding-top:3px;padding-bottom:3px;">
						<b><message:message code="name" />&nbsp;:&nbsp;&nbsp;</b>
						<% if (reportsWriterVb.getVerifier() != 0){%> <%=reportsWriterVb.getVerifierName()%> <%}%>
						<input type="hidden" name="verifierName" value="<%=reportsWriterVb.getVerifierName()%>"/>
					</td>
					<td nowrap style="float: right;padding-top:3px;padding-bottom:3px; padding-right: 10px;">
						<div style="width:190px;text-align: left;">
							<b><message:message code="dateModified" />&nbsp;:&nbsp;&nbsp;</b>
							<%=reportsWriterVb.getDateLastModified()%>
							<input type="hidden" name="dateLastModified" value="<%=reportsWriterVb.getDateLastModified()%>"/>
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
		<div id="show_hide" title="<message:message code="clickToMinimize"/>" style="margin-top:5px;cursor:pointer;" class="x-tool x-tool-toggle "></div>
		<span class="wowwindow-title"><message:message code="reportSuiteConfigQuery" /></span>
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