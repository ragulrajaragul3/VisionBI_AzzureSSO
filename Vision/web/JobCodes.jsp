<%@include file="taglib_includes.jsp" %>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@page import="com.vision.wb.VisionTablesWb"%>
<%@page import="com.vision.wb.VisionVariablesWb"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.vb.JobCodesVb"%>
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
	String strVerifierName = "";
	JobCodesVb vObjMain = null;
	NumSubTabVb vObjNumTab = null;
	AlphaSubTabVb vObjAlphaTab = null;
	ArrayList arrListMenuGroup = null;
	ArrayList arrListUploadGroup = null;
	ArrayList arrListgetJobCodeStatus = null;
	ArrayList arrListjobGroup = null;
	ArrayList arrListRecordIndicator = null;
	ArrayList arrListBackUpFreq = null;
	ArrayList arrListDeletType = null;
	ExceptionCode exceptionCode = null;
//	VisionTablesWb visionTablesWb = (VisionTablesWb)SpringBeanFinder.lookUp("visionTablesWb");
	HttpSession httpses = request.getSession();
	int queryPopupLength = -1;
	if(session.getAttribute("QueryPopupResult")!=null){
		String listResult =(String) session.getAttribute("QueryPopupResult");
		queryPopupLength = Integer.parseInt(listResult);
	}
	if(httpses.getAttribute("pageLoadValues") != null){
		List list = (ArrayList) httpses.getAttribute("pageLoadValues");
		if (list != null && list.size() > 0) {
			arrListgetJobCodeStatus = (ArrayList) list.get(0);
			arrListRecordIndicator = (ArrayList) list.get(1);
			arrListjobGroup = (ArrayList) list.get(2);
		}		
	}
	if ("Clear".equalsIgnoreCase(actionType)) {
		vObjMain = new JobCodesVb();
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
		vObjMain = (JobCodesVb) exceptionCode.getOtherInfo();
		actionType = exceptionCode.getActionType();
	}
	if (request.getAttribute("QueryResults") != null) {
		List queryList = (ArrayList) request
				.getAttribute("QueryResults");
		actionType = (String) queryList.get(0);
		exceptionCode = (ExceptionCode) queryList.get(1);
		vObjMain = (JobCodesVb) exceptionCode.getOtherInfo();
		if(exceptionCode.getErrorCode()==16){
			strSeverity = "F";
			strResult = exceptionCode.getErrorMsg();
		}
	}
	String popup = "";
%>
<script type="text/javascript" src="js/jquery.dataTables.js"></script>
<script>
actionSeverity = '<%=strSeverity%>';
var jobStatus = '<%=vObjMain.getJobCodeStatus()%>';
var jobGroup = '<%=vObjMain.getJobGroup()%>';
screenVerificationReqd = '<%=vObjMain.isVerificationRequired()%>';
actionType = '<%=actionType%>';
recordMaker = '<%=vObjMain.getMaker()%>';
recordIndicator = '<%=vObjMain.getRecordIndicator()%>';
function disableKeyFields(disableValue){
	document.frmJobcodes.txtJobCodes.disabled = disableValue;
	document.frmJobcodes.lstRecordIndicator.disabled = disableValue;
	$('#lstRecordIndicator').trigger("liszt:updated");
	}
function fnClear(){
	$("#txtCsrfPreventionSalt").prop("disabled",false);
	fnSubmitForm("clearJobCodes.html","frmJobcodes");
	}
function fnCopy(){
	document.getElementById('idPreviousActionType').value = 'Copy';
	if(document.getElementById("divMakerVerifier1")){
		document.getElementById("divMakerVerifier1").style.display='none';
	}
	fnSetProfile('<%=vObjMain.getRecordIndicator() == -1 ? 0 : vObjMain.getRecordIndicator()%>','Copy','<%=vObjMain.isVerificationRequired()%>','<%=vObjMain.getMaker()%>',currentMaker, pAdd, pModify, pDelete, pInquiry, pVerification);	
	disableKeyFields(false);
}
var ajx_req1;
function fnQuery(){
	
	$('#txtJobCodes').val($('#txtJobCodes').val().toUpperCase());
	document.getElementById('lightcontentreview').style.display='none';
	document.getElementById('fadecontentreview').style.display='none';
	
	<%if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length()>0){%>
		sessionStorage.removeItem("popup");
		disableKeyFields(false);
		$("#txtCsrfPreventionSalt").prop("disabled",false);
		fnSubmitForm("queryJobCodes.html","frmJobcodes");	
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
		queryString = $("#frmJobcodes").serialize();
	    if(ajx_req1){
		  	ajx_req1.abort();
	   	}
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'queryPopupJobCodes.html?'+queryString,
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
	var jobcodes = '';
	if(document.getElementById('txtJobCodes')){
		jobCodes=document.getElementById('txtJobCodes').value;
	}
	var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
	var queryString='';
	queryString=queryString+'jobCode='+jobCodes;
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
 	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'reviewJobCodes.html?'+queryString,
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
$('#txtJobCodes').val($('#txtJobCodes').val().toUpperCase());
	if(!stringHasValue(document.getElementById('txtJobCodes').value)){
		$.msgBox({
		    title:"<message:message code='jobCodes' javaScriptEscape='true' />",
		    content:"<message:message code='alterJobCode' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() {document.getElementById('txtJobCodes').focus();}
		});
		return false;
	}
	//Validation for the field [txtJobCodesDescription]
	if(!stringHasValue(document.getElementById('txtJobCodesDescription').value)){
		$.msgBox({
		    title:"<message:message code='description' javaScriptEscape='true' />",
		    content:"<message:message code='alertDescription' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('txtJobCodesDescription').focus(); }
		});
		return false;
	}
	if(document.getElementById('lstJobCodesGroup').value =='-1'){
		$.msgBox({
			title:"<message:message code='jobGroup' javaScriptEscape='true' />",
		    content:"<message:message code='alertPleaseSelectValueforJobGroup' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { 
		    $('#lstJobCodesGroup').chosen().trigger("liszt:activate");
		    document.getElementById('lstJobCodesGroup').focus(); }
		});
		return false;			
	}
	if(document.getElementById('lstJobCodesStatus').value =='-1'){
		document.getElementById('lstJobCodesStatus').value = '0';
		$('#lstJobCodesStatus').trigger("liszt:updated");
	}
	return true;
}
function fnAdd(){
	if(fnValidate()){
		if(document.getElementById('lstJobCodesStatus').value != 0){
			$.msgBox({
			    title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertAdditionofonlyactiverecordisallowed' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstJobCodesStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstJobCodesStatus').focus(); }
			});
			return;
		}
		fnSubmitForm("addJobCodes.html","frmJobcodes");
	}
}
function fnModify(){
	if(fnValidate()){
		if(jobStatus == 9 && document.getElementById('lstJobCodesStatus').value == 9){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertCannotmodifyadeletedrecord' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstJobCodesStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstJobCodesStatus').focus(); }
			});			
			return false;
		}
		if(document.getElementById('lstRecordIndicator').value == 3){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertDeletePendingrecordscannotbemodified' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstJobCodesStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstJobCodesStatus').focus(); }
			});
			return false;
		}
		if(document.getElementById('lstJobCodesStatus').value == 9){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertDeleteStatuscannotbesetthroughModifyoption' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() {
			    $('#lstJobCodesStatus').chosen().trigger("liszt:activate"); 
			    document.getElementById('lstJobCodesStatus').focus(); }
			});
			return false;
		}
		if ((!(jobStatus == 0)) && (!(document.getElementById('lstJobCodesStatus').value == 0))){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertModifyallowedonlyforActiveRecord' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstJobCodesStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstJobCodesStatus').focus(); }
			});
			return false;
		}
		if(document.getElementById('lstRecordIndicator').selectedItem && document.getElementById('lstRecordIndicator').value == 2 
				&& document.getElementById('lstJobCodesStatus').selectedItem && (document.getElementById('lstJobCodesStatus').value == 1 
						|| document.getElementById('lstJobCodesStatus').value == 9 || document.getElementById('lstJobCodesStatus').value == 2)){
			document.getElementById('lstJobCodesStatus').focus();
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertOnlyactiverecordisallowedforAddPending' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstJobCodesStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstJobCodesStatus').focus(); }
			});
			return false;
		}
		if(document.getElementById('lstRecordIndicator').value==2 && document.getElementById('lstJobCodesStatus').value !=0)
			{
				$.msgBox({
					title:"<message:message code='status' javaScriptEscape='true' />",
				    content:"<message:message code='alertOnlyactiverecordisallowedforAddPending' javaScriptEscape='true' />",
				    type:"error",
				    afterClose: function() { 
				    $('#lstJobCodesStatus').chosen().trigger("liszt:activate");
				    document.getElementById('lstJobCodesStatus').focus(); }
				});
				return false;
			} 
			
		if(document.getElementById('lstRecordIndicator').selectedItem && document.getElementById('lstRecordIndicator').value == -1 
				&& document.getElementById('lstJobCodesStatus').value != 0){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertAdditionofonlyactiverecordisallowed' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstJobCodesStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstJobCodesStatus').focus(); }
			});
			return false;
		}
		fnSubmitForm("modifyJobCodes.html","frmJobcodes");
	}
}
function fnDelete(){
	if(fnValidate()){
		if (jobStatus == 9){
			$.msgBox({
			    title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertRecordhasalreadybeendeleted' javaScriptEscape='true' />",
			    type:"error"
			});			
			return false;
		}
		fnSubmitForm("deleteJobCodes.html","frmJobcodes");
	}
}
function fnApprove(){
	if(fnValidate()){
		fnSubmitForm("approveJobCodes.html","frmJobcodes");
	}
}
function fnReject(){
	if(fnValidate()){
		fnSubmitForm("rejectJobCodes.html","frmJobcodes");
	}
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
	fnSubmitForm("queryJobCodes.html","frmJobcodes");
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
    <form action="post" name="frmJobcodes" id="frmJobcodes">
	<input type="hidden" id="popup" name="popup" />
    <input type="hidden" id="idPreviousActionType" name="previousActionType"/>
	<input type="hidden" name="dateCreation" value="<%=vObjMain.getDateCreation()%>"/>
	<input type="hidden" name="dateLastModified" value="<%=vObjMain.getDateLastModified()%>"/>
	<input type="hidden" name="maker" value="<%=vObjMain.getMaker()%>"/>
	<input type="hidden" name="verifier" value="<%=vObjMain.getVerifier()%>"/>
	<input type="hidden" name="csrfPreventionSalt" id="txtCsrfPreventionSalt" value="<c:out value='${csrfPreventionSalt}'/>"/>

	<table border="0" id="tableID" width="50%" cellpadding="0"
		cellspacing="1">
		<tr>
			<td nowrap><message:message code="recordIndicator" /></td>
			<td>
					<select  class='chosen-select' name="recordIndicator" id="lstRecordIndicator"
						style="width:  384px;">
						<option selected value="-1"><message:message code="select"/></option>
						<%for (Ctr = 0; Ctr < arrListRecordIndicator.size(); Ctr++) {
							vObjNumTab = (NumSubTabVb) arrListRecordIndicator.get(Ctr);
							if (vObjMain.getRecordIndicator() == vObjNumTab.getNumSubTab()) {%>
						<option Selected value="<%=vObjNumTab.getNumSubTab()%>">
							<%=vObjNumTab.getDescription().trim()%></option>
						<%} else {%>
							<option value="<%=vObjNumTab.getNumSubTab()%>">
							<%=vObjNumTab.getDescription().trim()%></option>
						<%}}%>
					</select>
				</td>
		</tr>
		<tr>
			<td id="tdID" nowrap><message:message code="status" /></td>
			<td id="tdID">
					<select class='chosen-select' name="jobCodeStatus" id="lstJobCodesStatus"
						style="width:  384px;">
						<option value="-1"><message:message code="select"/></option>
						<%for (Ctr = 0; Ctr < arrListgetJobCodeStatus.size(); Ctr++) {
							vObjNumTab = (NumSubTabVb) arrListgetJobCodeStatus.get(Ctr);
							if (vObjMain.getJobCodeStatus() == vObjNumTab.getNumSubTab()) {%>
						<option Selected value="<%=vObjNumTab.getNumSubTab()%>">
							<%=vObjNumTab.getDescription().trim()%></option>
						<%} else {%>
						<option value="<%=vObjNumTab.getNumSubTab()%>">
							<%=vObjNumTab.getDescription().trim()%></option>
						<%}}%>
					</select>
				</td>
		</tr>
		<tr>
			<td id="tdID" nowrap><message:message code="jobCode" />&nbsp;<span
				style="color: red;">*</span></td>
			<td id="tdID"><input class=" x-form-text x-form-field"
				name="jobCode" id="txtJobCodes"
				value="<%=vObjMain.getJobCode()%>" maxlength="10"
				onblur=" fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
				style="width: 375px;text-transform: uppercase;" 
				type="text" size="25" autocomplete="off"
				style="width: 250px; text-transform: uppercase"></td>
		</tr>
		<tr>
			<td id="tdID" nowrap><message:message code="description" /></td>
			<td id="tdID"><input class=" x-form-text x-form-field"
				type="text" autocomplete="off" style="width: 375px;"
				name="jobCodeDescription" id="txtJobCodesDescription"
				value="<%=vObjMain.getJobCodeDescription()%>" size=80 maxlength="45">
			</td>
		</tr>
		<tr>
			<td id="tdID" nowrap><message:message code="jobGroup" /></td>
			<td id="tdID">
					<select  class='chosen-select' name="jobGroup" id="lstJobCodesGroup"
						style="width:  384px;">
						<option value="-1"><message:message code="select"/></option>
						<%for (Ctr = 0; Ctr < arrListjobGroup.size(); Ctr++) {
							vObjNumTab = (NumSubTabVb) arrListjobGroup.get(Ctr);
							if (vObjMain.getJobGroup() == vObjNumTab.getNumSubTab()) {%>
						<option Selected value="<%=vObjNumTab.getNumSubTab()%>">
							<%=vObjNumTab.getDescription().trim()%></option>
						<%} else {%>
						<option value="<%=vObjNumTab.getNumSubTab()%>">
							<%=vObjNumTab.getDescription().trim()%></option>
						<%}}%>
					</select>
				</td>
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
	
	<% if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length() > 0){
		if("F".equalsIgnoreCase(strSeverity)){%>
			<script>
			actionType = '<%=vObjMain.getPreviousActionType()%>';
			       <%if(exceptionCode.getErrorCode()==16){%>
			         actionType = 'Delete';
		           <%}%> 
				$.msgBox({
					title:"<message:message code='error' javaScriptEscape='true' />",
				    content:"<%=strResult%>",
				    type:"error"
				});
			</script>	
	<%}else if("S".equalsIgnoreCase(strSeverity)){%>
			<script>
				$.msgBox({
				    title:"<message:message code='success' javaScriptEscape='true'/>",
				    content:"<%=strResult%>"
				});
				var limit = document.frmJobcodes.elements.length;
				for (i=0;i<limit;i++) {
					document.frmJobcodes.elements[i].disabled = true;
				}
			</script>
	<%}}%>
	<% if(!"Clear".equalsIgnoreCase(actionType) && !"Add".equalsIgnoreCase(actionType)){%>
    <script type="text/javascript">
		disableKeyFields(true);
	</script>
	<% }%>

<script type="text/javascript">
	document.getElementById('idPreviousActionType').value = actionType;
</script>

	<div id="lightcontentreview" class="white_overlaycontentreview">
		<div class="wowwindow-controlbar">
			<div onclick="lightclosereview();" title="<message:message code="clickToClose"/>" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
			<span class="wowwindow-title"><message:message code="jobCodes"/><message:message code='review'/></span>
		</div>
		<div class="slidingDivreview" style="display: block;background-color:#000;height:500px;width:560px;">
		</div>
	</div>
	<div id="fadecontentreview" class="black_overlaycontentreview"></div>
<div id="lightcontent" class="white_overlaycontent">
	<div class="wowwindow-controlbar">
		<div onclick="lightclose();" title="<message:message code="clickToClose"/>" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
		<div id="show_hide" style="margin-top:5px;cursor:pointer;" class="x-tool x-tool-toggle "></div>
		<span class="wowwindow-title"><message:message code="jobCodes"/>&nbsp;<message:message code="query"/></span>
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
<style type="text/css">
#navtext {
	position:inherit;
}
</style>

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