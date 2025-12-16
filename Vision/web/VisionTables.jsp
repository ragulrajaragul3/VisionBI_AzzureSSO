<%@page import="com.vision.util.ValidationUtil"%>
<%@include file="taglib_includes.jsp" %>
<%@include file="MagnifierFunction.jsp"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@page import="com.vision.wb.VisionTablesWb"%>
<%@page import="com.vision.wb.VisionVariablesWb"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.vb.VisionTablesVb"%>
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
	VisionTablesVb vObjMain = null;
	NumSubTabVb vObjNumTab   = null;
	AlphaSubTabVb vObjAlphaTab = null;
	ArrayList arrListMenuGroup = null;
	ArrayList arrListUploadGroup = null;
	ArrayList arrListTableStatus = null;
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
		List list = (ArrayList)httpses.getAttribute("pageLoadValues");
		if (list != null && list.size()>0){
			arrListTableStatus = (ArrayList) list.get(0);
			arrListRecordIndicator = (ArrayList) list.get(1);
			arrListMenuGroup = (ArrayList) list.get(2);
			arrListUploadGroup = (ArrayList) list.get(3);
			arrListBackUpFreq = (ArrayList) list.get(4);
			arrListDeletType = (ArrayList) list.get(5);
		}		
	}
	if("Clear".equalsIgnoreCase(actionType)){
		vObjMain = new VisionTablesVb();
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
		vObjMain = (VisionTablesVb)exceptionCode.getOtherInfo();
		actionType = exceptionCode.getActionType();
	}
	if(request.getAttribute("QueryResults") != null){
		List queryList = (ArrayList)request.getAttribute("QueryResults");
		actionType = (String)queryList.get(0);
		exceptionCode = (ExceptionCode)queryList.get(1);
		vObjMain = (VisionTablesVb)exceptionCode.getOtherInfo();
		if(exceptionCode.getErrorCode()==16){
			strSeverity = "F";
			strResult = exceptionCode.getErrorMsg();
		}
	}
	String popup  ="";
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
	
	document.frmVisionTables.txtTableName.disabled = disableValue;
	document.frmVisionTables.lstRecordIndicator.disabled = disableValue;
	$('#lstRecordIndicator').trigger("liszt:updated");
}
function fnClear(){
	$("#txtCsrfPreventionSalt").prop("disabled",false);
	fnSubmitForm("clearVisionTables.html","frmVisionTables");
}
function fnCopy(){
	disableKeyFields(false);
	document.getElementById('idPreviousActionType').value = 'Copy';
	if(document.getElementById("divMakerVerifier1")){
		document.getElementById("divMakerVerifier1").style.display='none';
	}
	fnSetProfile('<%=vObjMain.getRecordIndicator() == -1 ? 0 : vObjMain.getRecordIndicator()%>','Copy','<%=vObjMain.isVerificationRequired()%>','<%=vObjMain.getMaker()%>',currentMaker, pAdd, pModify, pDelete, pInquiry, pVerification, actionSeverity);	
}
var ajx_req1;
function fnQuery(){
	$("#txtCsrfPreventionSalt").prop("disabled",false);

	$('#txtTableName').val($('#txtTableName').val().toUpperCase());
	document.getElementById('lightcontentreview').style.display='none';
	document.getElementById('fadecontentreview').style.display='none';
	<%if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length()>0){%>
		sessionStorage.removeItem("popup");
		disableKeyFields(false);
		fnSubmitForm("queryVisionTables.html","frmVisionTables");	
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
		queryString = $("#frmVisionTables").serialize();
	    if(ajx_req1){
		  	ajx_req1.abort();
	   	}
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'queryPopupVisionTables.html?'+queryString,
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
	var tableName = '';
	var saltToken = "<c:out value='${csrfPreventionSalt}'/>"
	if(document.getElementById('txtTableName')){
		tableName=document.getElementById('txtTableName').value;
	}
	var queryString='';
	queryString=queryString+'tableName='+tableName;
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
 	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'reviewVisionTables.html?'+queryString,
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
	if(!stringHasValue(document.getElementById('txtTableName').value)){
		//document.getElementById('txtTableName').focus();
		$.msgBox({
		    title:"<message:message code='tableName' javaScriptEscape='true' />",
		    content:"<message:message code='alertTableName' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() {document.getElementById('txtTableName').focus();}
		});
		return false;
	}
	document.getElementById('txtTableName').value = (document.getElementById('txtTableName').value).toUpperCase();
	//Validation for the field [txtTableDescription]
	if(!stringHasValue(document.getElementById('txtTableDescription').value)){
		$.msgBox({
		    title:"<message:message code='tableDescription' javaScriptEscape='true' />",
		    content:"<message:message code='alertTableDescription' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('txtTableDescription').focus(); }
		});
		return false;
	}
	//Validation for the field [txtDbName]
	if(!stringHasValue(document.getElementById('txtDbName').value)){
		$.msgBox({
		    title:"<message:message code='dbName' javaScriptEscape='true' />",
		    content:"<message:message code='alertDBName' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('txtDbName').focus(); }
		});
		return false;
	}
	$('#txtDbName').val($('#txtDbName').val().toUpperCase());
	//Validation for the field [txtDbOwner]
	if(!stringHasValue(document.getElementById('txtDbOwner').value)){
		$.msgBox({
		    title:"<message:message code='dbOwner' javaScriptEscape='true' />",
		    content:"<message:message code='alertDBOwner' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('txtDbOwner').focus(); }
		});
		return false;
	}
	$('#txtDbOwner').val($('#txtDbOwner').val().toUpperCase());
	//Validation for the field [lstMenuGroup]
	if (document.getElementById('lstMenuGroup').value =='-1'){
		$.msgBox({
		    title:"<message:message code='menuGroup' javaScriptEscape='true' />",
		    content:"<message:message code='alertMenuGroup' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { 
		    $('#lstMenuGroup').chosen().trigger("liszt:activate");
		    document.getElementById('lstMenuGroup').focus(); }
		});
		return false;
	}
	//Validation for the field [txtDeleteType]
	if(document.getElementById('lstDeleteType').value =='-1'){
		$.msgBox({
		    title:"<message:message code='deleteType' javaScriptEscape='true' />",
		    content:"<message:message code='alertDeleteType' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { 
		    $('#lstDeleteType').chosen().trigger("liszt:activate");
		    document.getElementById('lstDeleteType').focus(); }
		});
		return false;
	}
	if(document.getElementById('lstTableStatus').value =='-1'){
		document.getElementById('lstTableStatus').value = '0';
		$('#lstTableStatus').trigger("liszt:updated");
	}
	return true;
}
function fnAdd(){
	if(fnValidate()){
		if(document.getElementById('lstTableStatus').value != 0){
			$.msgBox({
			    title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertAdditionofonlyactiverecordisallowed' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstTableStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstTableStatus').focus(); }
			});
			return;
		}
		document.frmVisionTables.action="addVisionTables.html";
		fnSubmitForm("addVisionTables.html","frmVisionTables");
	}
}
function fnModify(){
	if(fnValidate()){
		if(dbStatus == 9 && document.getElementById('lstTableStatus').value == 9){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertCannotmodifyadeletedrecord' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstTableStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstTableStatus').focus(); }
			});			
			return false;
		}
		if(document.getElementById('lstRecordIndicator').value == 3){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertDeletePendingrecordscannotbemodified' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstTableStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstTableStatus').focus(); }
			});
			return false;
		}
		if(document.getElementById('lstTableStatus').value == 9){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertDeleteStatuscannotbesetthroughModifyoption' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstTableStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstTableStatus').focus(); }
			});
			return false;
		}
		if ((!(dbStatus == 0)) && (!(document.getElementById('lstTableStatus').value == 0))){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertModifyallowedonlyforActiveRecord' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstTableStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstTableStatus').focus(); }
			});
			return false;
		}
		if(document.getElementById('lstRecordIndicator').selectedItem && document.getElementById('lstRecordIndicator').value == 2 
				&& document.getElementById('lstTableStatus').selectedItem && (document.getElementById('lstTableStatus').value == 1 
						|| document.getElementById('lstTableStatus').value == 9 || document.getElementById('lstTableStatus').value == 2)){
			document.getElementById('lstTableStatus').focus();
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertOnlyactiverecordisallowedforAddPending' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstTableStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstTableStatus').focus(); }
			});
			return false;
		}
		if(document.getElementById('lstRecordIndicator').selectedItem && document.getElementById('lstRecordIndicator').value == -1 
				&& document.getElementById('lstTableStatus').value != 0){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertAdditionofonlyactiverecordisallowed' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstTableStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstTableStatus').focus(); }
			});
			return false;
		}
		fnSubmitForm("modifyVisionTables.html","frmVisionTables");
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
		fnSubmitForm("deleteVisionTables.html","frmVisionTables");
	}
}
function fnApprove(){
	if(fnValidate()){
		fnSubmitForm("approveVisionTables.html","frmVisionTables");
	}
}
function fnReject(){
	if(fnValidate()){
		fnSubmitForm("rejectVisionTables.html","frmVisionTables");
	}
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
	else if ((("ABCDEFGHIJKLMNOPQRSTUVWXYZ_").indexOf(keychar) > -1))
		return true;
	else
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
	fnSubmitForm("queryVisionTables.html","frmVisionTables");
	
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
<form  action="post" name="frmVisionTables" id="frmVisionTables">
<input type="hidden" id="popup" name="popup"/>
<input type="hidden" id="idPreviousActionType" name="previousActionType"/>
<input type="hidden" id="idActionType" value="<%=actionType%>"/>
<input type="hidden" name="dateCreation" value="<%=vObjMain.getDateCreation()%>"/>
<input type="hidden" name="dateLastModified" value="<%=vObjMain.getDateLastModified()%>"/>
<input type="hidden" name="maker" value="<%=vObjMain.getMaker()%>"/>
<input type="hidden" name="verifier" value="<%=vObjMain.getVerifier()%>"/>
<input type="hidden" name="csrfPreventionSalt" id="txtCsrfPreventionSalt" value="<c:out value='${csrfPreventionSalt}'/>"/>


<table border="0"  id="tableID"  width="100%" cellpadding="0" cellspacing="1">
	<tr>
		<td nowrap><message:message code="recordIndicator" /></td>
		<td >
	       <select  name="recordIndicator" id="lstRecordIndicator" style="width:358px;" class='chosen-select'>
	       <option value="-1"><message:message code="select" /></option>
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
		<td id="tdID" nowrap><message:message code="status" /></td>
		<td id="tdID">
				<select  name="tableStatus" id="lstTableStatus" style="width:358px;" class='chosen-select'>
				<option value="-1"><message:message code="select" /></option>
				<% for (Ctr = 0; Ctr < arrListTableStatus.size(); Ctr++){
				vObjNumTab = (NumSubTabVb) arrListTableStatus.get(Ctr);
				if (vObjMain.getTableStatus()== vObjNumTab.getNumSubTab()){%>
				<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
				<%}else{%>
				<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
				<%}}%>
				</select>
		</td>
	</tr>
	<tr>
		<td id="tdID" nowrap><message:message code="tableName" />&nbsp;<span style="color:red;">*</span></td>
		<td id="tdID">
			<input class=" x-form-text x-form-field" 
			name="tableName" id="txtTableName" value="<%=vObjMain.getTableName()%>" 
			maxlength=45 onkeypress="return isValidTableName(event,this)" onkeyup="return isValidTableName(event,this)" onblur="isValidTableName(event,this)"
			type="text" size="25" autocomplete="off" style="width: 350px;text-transform: uppercase" >
			</td>
		</tr>
	<tr>
		<td id="tdID" nowrap><message:message code="tableDescription" /></td>
		<td id="tdID">
			<input class=" x-form-text x-form-field" type="text" autocomplete="off" style="width: 350px;" name="tableDescription" id="txtTableDescription" value="<%=vObjMain.getTableDescription()%>" size=80 maxlength=45>
		</td>
	</tr>
	<tr>
		<td id="tdID" nowrap><message:message code="dbName" /></td>
		<td id="tdID">
			<input name="dbName" id="txtDbName" value="<%=vObjMain.getDbName()%>" class=" x-form-text x-form-field" type="text" size="20" maxlength=10 autocomplete="off" style="width: 350px;text-transform: uppercase;" onKeyPress="return fnEnterAlphaNumber(event, this);">
		</td>
		<td id="tdID" nowrap style="padding-left:20px;"><message:message code="dbOwner" /></td>
		<td id="tdID">
			<input id="txtDbOwner" name="dbOwner" value="<%=vObjMain.getDbOwner()%>" class=" x-form-text x-form-field" type="text" size="20" autocomplete="off" style="width: 250px;text-transform: uppercase;" maxlength=10 onKeyPress="return fnEnterAlphaNumber(event, this);">
		</td>
	</tr>
	<tr>
	<td id="tdID" nowrap><message:message code="menuGroup" /></td>
		<td id="tdID"> 
				<select name="menuGroup" id="lstMenuGroup" style="width:358px;" class='chosen-select'>
				<option value="-1"><message:message code="select" /></option>
				<% for (Ctr = 0; Ctr < arrListMenuGroup.size(); Ctr++){
				vObjNumTab = (NumSubTabVb) arrListMenuGroup.get(Ctr);
				if (vObjMain.getMenuGroup()== vObjNumTab.getNumSubTab()){%>
				<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
				<%}else{%>
				<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription()%></option>
				<%}}%>
				</select>
		</td>
	
		<td id="tdID" nowrap style="padding-left:20px;"><message:message code="verificationRequired" /></td>
		<td id="tdID">
		<input type="radio"	onClick="checkBoxDisableNo(this)" onChange="checkBoxDisableNo(this)" name="verificationReqd" id="txtVerificationReqd_yes" <%if("y".equalsIgnoreCase(vObjMain.getVerificationReqd())){%>checked="checked"  value="Y"<%}%>>
	    		<label for="txtVerificationReqd_yes"><span></span><message:message code="yes" /></label>
	    	<input type="radio"	onClick="checkBoxDisableYes(this)" onChange="checkBoxDisableYes(this)" name="verificationReqd" id="txtVerificationReqd_no" <%if(!"y".equalsIgnoreCase(vObjMain.getVerificationReqd())){%>checked="checked" value="N"<%}%> >
	    		<label for="txtVerificationReqd_no"><span></span><message:message code="no" /></label>
			</td>
	</tr>
	<tr>
		<td colspan="12" id="tdID"><hr id="hrcol"></td>
	</tr>
	<tr>
		<td width="130px;" id="tdID" nowrap ><message:message code="backupFrequency" /></td>
		<td id="tdID"> 
			<div id='tes'>
				<select name="backupFrequency" id="lstBackupFrequency" style="width:358px;" class='chosen-select'>
				<option value="-1"><message:message code="select" /></option>
				<% for (Ctr = 0; Ctr < arrListBackUpFreq.size(); Ctr++){
				vObjAlphaTab = (AlphaSubTabVb) arrListBackUpFreq.get(Ctr);
				if (vObjAlphaTab.getAlphaSubTab().equalsIgnoreCase(vObjMain.getBackupFrequency())){%>
				<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription()%></option>
				<%}else{%>
				<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription()%></option>
				<%}}%>
				</select>
			</div>
		</td>
		<td width="130px;" id="tdID" nowrap style="padding-left:20px;"><message:message code="backupLocation" /></td>
		<td id="tdID"> 
			<div id='tes'>
					<input id="txtBackupLocation" name="backupLocation" value="<%=vObjMain.getBackupLocation()%>" class=" x-form-text x-form-field" type="text" size="20" maxlength=10 autocomplete="off" style="width: 250px;">
				</div>
			</td>
		</tr>
	<tr>
			<td id="tdID" nowrap><message:message code="monthEndBackUp" /></td>
		<td id="tdID"> 
	       <input type="radio" onClick="checkBoxDisableNo(this)" onChange="checkBoxDisableNo(this)" name="monthEndBackup" id="txtMonthEndBackup_yes" <%if("y".equalsIgnoreCase(vObjMain.getMonthEndBackup())){%>checked="checked" value="Y"<%}%>>
	        <label for="txtMonthEndBackup_yes"><span></span><message:message code="yes" /></label>
	       <input type="radio" onClick="checkBoxDisableYes(this)" onChange="checkBoxDisableYes(this)" name="monthEndBackup" id="txtMonthEndBackup_no" <%if(!"y".equalsIgnoreCase(vObjMain.getMonthEndBackup())){%>checked="checked" value="N"<%}%>>
	        <label for="txtMonthEndBackup_no"><span></span><message:message code="no" /></label>
		</td>
		<td id="tdID" nowrap style="padding-left:20px;"><message:message code="yearEndBackup" /></td>
		<td id="tdID"> 
			<input type="radio"	name="yearEndBackup" onClick="checkBoxDisableNo(this)" onChange="checkBoxDisableNo(this)" id="txtYearEndBackup_yes" <%if("y".equalsIgnoreCase(vObjMain.getYearEndBackup())){%>checked="checked" value="Y" <%}%>>
				<label for="txtYearEndBackup_yes"><span></span><message:message code="yes" /></label>
			<input type="radio"	name="yearEndBackup" onClick="checkBoxDisableYes(this)" onChange="checkBoxDisableYes(this)" id="txtYearEndBackup_no" <%if(!"y".equalsIgnoreCase(vObjMain.getYearEndBackup())){%>checked="checked" value="N" <%}%>>
				<label for="txtYearEndBackup_no"><span></span><message:message code="no" /></label>
		</td>
		<td id="tdID" nowrap><message:message code="dateLastBackup" /></td>
		<td id="tdID"> 
			<input class=" x-form-text x-form-field" type="text" readonly="readonly" autocomplete="off" style="width: 80px;" value="<%=vObjMain.getDateLastBackup()%>"
			 name="dateLastBackup" id="txtDateLastBackup" maxlength=10>
		</td>
	</tr>
	<tr>
		<td colspan="12" id="tdID"><hr id="hrcol"></td>
	</tr>
	<tr>
		<td id="tdID" nowrap ><message:message code="uploadAllowed" /></td>
		<td id="tdID"> 
	       <input type="radio" onClick="checkBoxDisableNo(this)" onChange="checkBoxDisableNo(this)"  name="uploadAllowed" id="txtUploadAllowed_yes" <%if("y".equalsIgnoreCase(vObjMain.getUploadAllowed())){%>checked="checked" value="Y"<%}%>>
	        <label for="txtUploadAllowed_yes"><span></span><message:message code="yes" /></label>
	       <input type="radio" onClick="checkBoxDisableYes(this)" onChange="checkBoxDisableYes(this)"  name="uploadAllowed" id="txtUploadAllowed_no" <%if(!"y".equalsIgnoreCase(vObjMain.getUploadAllowed())){%>checked="checked" value="N"<%}%>>
	        <label for="txtUploadAllowed_no"><span></span><message:message code="no" /></label>						
		</td>
		<td id="tdID" nowrap style="padding-left:20px;"><message:message code="uploadGroup" /></td>
		<td id="tdID"> 
			<div id='tes'>
				<select  name="uploadGroup" id="lstUploadGroup" style="width:258px;" class='chosen-select'>
				<option value="-1"><message:message code="select" /></option>
				<% for (Ctr = 0; Ctr < arrListUploadGroup.size(); Ctr++){
				vObjNumTab = (NumSubTabVb) arrListUploadGroup.get(Ctr);
				if (vObjMain.getUploadGroup()== vObjNumTab.getNumSubTab()){%>
				<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
				<%}else{%>
				<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
				<%}}%>
				</select>
			</div>
		</td>
	</tr>
	<tr>
		<td colspan="12" id="tdID"><hr id="hrcol"></td>
	</tr>
	<tr>
		<td id="tdID" nowrap><message:message code="deleteType" /></td>
		<td id="tdID"> 
			<div id='tes'>
				<select name="deleteType" id="lstDeleteType" style="width:358px;" class='chosen-select'>
				<option value="-1"><message:message code="select" /></option>
				<% for (Ctr = 0; Ctr < arrListDeletType.size(); Ctr++){
				vObjAlphaTab = (AlphaSubTabVb) arrListDeletType.get(Ctr);
				if (vObjAlphaTab.getAlphaSubTab().equalsIgnoreCase(vObjMain.getDeleteType())){%>
				<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription()%></option>
				<%}else{%>
				<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription()%></option>
				<%}}%>
				</select>
			</div>
		</td>
	</tr>
	<tr>
		<td id="tdID" nowrap><message:message code="dailyTruncate" /></td>
		<td id="tdID"> 
	      <input type="radio"	name="dailyTruncate" onClick="checkBoxDisableNo(this)" onChange="checkBoxDisableNo(this)"  id="txtDailyTruncate_yes" <%if("y".equalsIgnoreCase(vObjMain.getDailyTruncate())){%>checked="checked"<%}%> value="Y">
	      <label for="txtDailyTruncate_yes"><span></span><message:message code="yes" /></label>
	      <input type="radio"	name="dailyTruncate"  onClick="checkBoxDisableYes(this)" onChange="checkBoxDisableYes(this)"  id="txtDailyTruncate_no" <%if(!"y".equalsIgnoreCase(vObjMain.getDailyTruncate())){%>checked="checked"<%}%> value="N">
	      <label for="txtDailyTruncate_no"><span></span><message:message code="no" /></label>						
		</td>
		<td id="tdID" nowrap style="padding-left:20px;"><message:message code="monthlyTruncate" /></td>
		<td id="tdID"> 
	       <input type="radio" onClick="checkBoxDisableNo(this)" onChange="checkBoxDisableNo(this)"	name="monthEndTruncate" id="txtMonthEndTruncate_yes" <%if("y".equalsIgnoreCase(vObjMain.getMonthEndTruncate())){%>checked="checked" value="Y"<%}%>>
	        <label for="txtMonthEndTruncate_yes"><span></span><message:message code="yes" /></label>
	       <input type="radio" onClick="checkBoxDisableYes(this)" onChange="checkBoxDisableYes(this)"	name="monthEndTruncate" id="txtMonthEndTruncate_no" <%if(!"y".equalsIgnoreCase(vObjMain.getMonthEndTruncate())){%>checked="checked" value="N"<%}%>>
	        <label for="txtMonthEndTruncate_no"><span></span><message:message code="no" /></label>						
		</td>
		<td id="tdID" nowrap><message:message code="yearlyTruncate" /></td>
		<td id="tdID"> 
	      <input type="radio" onClick="checkBoxDisableNo(this)" onChange="checkBoxDisableNo(this)"	name="yearlyTruncate" id="txtYearlyTruncate_yes" <%if("y".equalsIgnoreCase(vObjMain.getYearlyTruncate())){%>checked="checked" value="Y"<%}%>>
	      <label for="txtYearlyTruncate_yes"><span></span><message:message code="yes" /></label>
	      <input type="radio" onClick="checkBoxDisableYes(this)" onChange="checkBoxDisableYes(this)"	name="yearlyTruncate" id="txtYearlyTruncate_no" <%if(!"y".equalsIgnoreCase(vObjMain.getYearlyTruncate())){%>checked="checked" value="N"<%}%>>
	      <label for="txtYearlyTruncate_no"><span></span><message:message code="no" /></label>						
		</td>
	</tr>
	<tr>
		<td colspan="12" id="tdID"><hr id="hrcol"></td>
	</tr>
	<tr>
		<td id="tdID" nowrap><message:message code="tableAttribute1" /></td>
		<td id="tdID">
			<input name="tableAttribute1" id="txtTableAttribute1" value="<%=vObjMain.getTableAttribute1()%>" class=" x-form-text x-form-field" type="text" size="20" autocomplete="off" style="width: 350px;" maxlength=10>
		</td>
		<td id="tdID" nowrap style="padding-left:20px;"><message:message code="tableAttribute2" /></td>
		<td id="tdID">
			<input name="tableAttribute2" id="txtTableAttribute2" value="<%=vObjMain.getTableAttribute2()%>" class=" x-form-text x-form-field" type="text" size="20" autocomplete="off" style="width: 250px;" maxlength=10>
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
			actionType = '<%=ValidationUtil.isValid(vObjMain.getPreviousActionType())? vObjMain.getPreviousActionType() : actionType%>';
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
				var limit = document.frmVisionTables.elements.length;
				for (i=0;i<limit;i++) {
					document.frmVisionTables.elements[i].disabled = true;
				}
			</script>
	<%}}%>
	<% if(!"Clear".equalsIgnoreCase(actionType) || "Add".equalsIgnoreCase(actionType)){%>
<script type="text/javascript">
		disableKeyFields(true);
	</script>
	<% }%>

<script type="text/javascript">
	if($('#idActionType').val() == "Clear"){
		$(function() {
			$('#txtDateLastBackup').datepick();
	    });
	}
    document.getElementById('idPreviousActionType').value = actionType;
</script>


	<div id="lightcontentreview" class="white_overlaycontentreview">
		<div class="wowwindow-controlbar">
			<div onclick="lightclosereview();" title="<message:message code="clickToClose"/>" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
			<span class="wowwindow-title"><message:message code='review'/></span>
		</div>
		<div class="slidingDivreview" style="display: block;background-color:#000;height:500px;width:560px;">
		</div>
	</div>
	<div id="fadecontentreview" class="black_overlaycontentreview"></div>
	
	
<div id="lightcontent" class="white_overlaycontent">
	<div class="wowwindow-controlbar">
		<div onclick="lightclose();" title="<message:message code="clickToClose"/>"  style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
		<div id="show_hide" title="<message:message code="clickToMinimize"/>" style="margin-top:5px;cursor:pointer;" class="x-tool x-tool-toggle "></div>
		<span class="wowwindow-title"><message:message code='TableMaintenance' />&nbsp;<message:message code='query' /></span>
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