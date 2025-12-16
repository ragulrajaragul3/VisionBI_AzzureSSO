<%@page import="com.vision.util.ValidationUtil"%>
<%@include file="taglib_includes.jsp" %>
<%@include file="MagnifierFunction.jsp"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@page import="com.vision.wb.VisionVariablesWb"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.vb.TransactionIdMappingsVb"%>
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
	TransactionIdMappingsVb  transactionIdMappingsVb  = null;
	NumSubTabVb vObjNumTab   = null;
	AlphaSubTabVb vObjAlphaTab = null;
	ArrayList statusArrayC = null;
	ArrayList recordIArrayC = null;	
	ArrayList sourceSystemArrayC=null;
	ArrayList transactionChannelArrayC=null;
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
			sourceSystemArrayC = (ArrayList) list.get(2);
			transactionChannelArrayC = (ArrayList) list.get(3);
		}		
	}
	if("Clear".equalsIgnoreCase(actionType)){
		transactionIdMappingsVb  = new TransactionIdMappingsVb ();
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
		transactionIdMappingsVb  = (TransactionIdMappingsVb )exceptionCode.getOtherInfo();
		actionType = exceptionCode.getActionType();
	}
	if(request.getAttribute("QueryResults") != null){
		List queryList = (ArrayList)request.getAttribute("QueryResults");
		actionType = (String)queryList.get(0);
		exceptionCode = (ExceptionCode)queryList.get(1);
		transactionIdMappingsVb  = (TransactionIdMappingsVb )exceptionCode.getOtherInfo();
		if(exceptionCode.getErrorCode()==16){
			strSeverity = "F";
			strResult = exceptionCode.getErrorMsg();
		}
	}
	String popup  ="";
	%>
<script type="text/javascript" src="js/jquery.dataTables.js"></script>
<script>
var dbStatus = '<%=transactionIdMappingsVb.getDbStatus()%>';
screenVerificationReqd = '<%=transactionIdMappingsVb.isVerificationRequired()%>';
actionType = '<%=actionType%>';
actionSeverity = 'S';
recordMaker = '<%=transactionIdMappingsVb.getMaker()%>';
recordIndicator = '<%=transactionIdMappingsVb.getRecordIndicator()%>';
actionSeverity = '<%=strSeverity%>';
function fnUpdateRestrication(){
	if(updateRestriction == "Y"){
		if(stringHasValue(updateRestCountry)){
			document.frmTransactionIdMappings.txtCountry.value = updateRestCountry;
			document.frmTransactionIdMappings.txtCountry.disabled = true;
			document.getElementById("imgCountry").style.cursor="";
		}
		if(stringHasValue(updateRestLeBook)){
			document.frmTransactionIdMappings.txtLeBook.value = updateRestLeBook;
			document.frmTransactionIdMappings.txtLeBook.disabled = true;
			document.getElementById("imgLeBook").style.cursor="";
		}
	}
}
function disableKeyFields(disableValue){
	document.frmTransactionIdMappings.txtCountry.disabled = disableValue;
	document.frmTransactionIdMappings.txtLeBook.disabled = disableValue;	
	document.frmTransactionIdMappings.txtProcessSequence.disabled = disableValue;
	document.frmTransactionIdMappings.lstSourceSystem.disabled = disableValue;
	$('#lstSourceSystem').trigger("liszt:updated");
	if(disableValue == true){
		$("#imgCountry").css('cursor','default');
		$("#imgLeBook").css('cursor','default');
		$("#imgCountry").removeAttr('onclick');
		$("#imgLeBook").removeAttr('onclick');
	}
	if(disableValue == false){
		$("#imgCountry").css('cursor','pointer');
		$("#imgCountry").attr( "onclick", "fnCountryLeBook('txtCountry', 'txtLeBook', '', '<message:message code='countryLEBook' />')");
		$("#imgLeBook").css('cursor','pointer');
		$("#imgLeBook").attr( "onclick", "fnCountryLeBook('txtCountry', 'txtLeBook', '', '<message:message code='countryLEBook' />')");
	}
	document.frmTransactionIdMappings.lstRecordIndicator.disabled = disableValue;
	$('#lstRecordIndicator').trigger("liszt:updated");
}
function fnClear(){
	$("#txtCsrfPreventionSalt").prop("disabled",false);
	fnSubmitForm("clearTransactionIdMappings.html","frmTransactionIdMappings");
}
function fnCopy(){
	document.getElementById('idPreviousActionType').value = 'Copy';
	if(document.getElementById("divMakerVerifier1")){
		document.getElementById("divMakerVerifier1").style.display='none';
	}
	fnSetProfile('<%=transactionIdMappingsVb.getRecordIndicator() == -1 ? 0 : transactionIdMappingsVb.getRecordIndicator()%>','Copy','<%=transactionIdMappingsVb.isVerificationRequired()%>','<%=transactionIdMappingsVb.getMaker()%>',currentMaker, pAdd, pModify, pDelete, pInquiry, pVerification, actionSeverity);	
	disableKeyFields(false);
	fnUpdateRestrication();
}
var ajx_req1;
function fnQuery(){
	$('#txtCountry').val($('#txtCountry').val().toUpperCase());
	document.getElementById('lightcontentreview').style.display='none';
	document.getElementById('fadecontentreview').style.display='none';
	<%if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length()>0){%>
		sessionStorage.removeItem("popup");
		disableKeyFields(false);
		$("#txtCsrfPreventionSalt").prop("disabled",false);
		fnSubmitForm("queryTransactionIdMappings.html","frmTransactionIdMappings");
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
		queryString = $("#frmTransactionIdMappings").serialize();
	    if(ajx_req1){
		  	ajx_req1.abort();
	   	}
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'queryPopupTransactionIdMappings.html?'+queryString,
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
	var processSequence = '';
	var sourceSystem = '';
	if(document.getElementById('txtProcessSequence')){
		processSequence =document.getElementById('txtProcessSequence').value;
	}
	if(document.getElementById('lstSourceSystem')){
		sourceSystem=document.getElementById('lstSourceSystem').value;
	}
	if(document.getElementById('txtCountry')){
		country=document.getElementById('txtCountry').value;
	}
	if(document.getElementById('txtLeBook')){
		leBook=document.getElementById('txtLeBook').value;
	}	
	var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
	var queryString='';
	queryString=queryString+'&processSequence='+processSequence;
	queryString=queryString+'&country='+country;
	queryString=queryString+'&leBook='+leBook;
	queryString=queryString+'&sourceSystem='+sourceSystem;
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
 	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'reviewTransactionIdMappings.html?'+queryString,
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
$('#txtCountry').val($('#txtCountry').val().toUpperCase());
	if(!stringHasValue(document.getElementById('txtCountry').value)){
		showAlert("<message:message code='country' javaScriptEscape='true' />", "<message:message code='alertCountry' javaScriptEscape='true' />", "error", 'txtCountry');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtLeBook').value)){
		$.msgBox({
			title:"<message:message code='leBook' javaScriptEscape='true' />",
		    content:"<message:message code='alertPleaseEnterValueForLEBook' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('txtLeBook').focus(); }
		});
		return false;
	}
	if(!stringHasValue(document.getElementById('txtProcessSequence').value)){
		$.msgBox({
			title:"<message:message code='ProcessSequence' javaScriptEscape='true' />",
		    content:"<message:message code='alertProcessSequence' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('txtProcessSequence').focus(); }
		});
		return false;
	}
	if(document.getElementById('lstSourceSystem').value =='-1'){
		$.msgBox({
			title:"<message:message code='SourceSystem' javaScriptEscape='true' />",
		    content:"<message:message code='alertSourceSystem' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { 
		    $('#lstSourceSystem').chosen().trigger("liszt:activate");
		    document.getElementById('lstSourceSystem').focus(); }
		});
		return false;
	}

	if (document.getElementById('lstTransactionChannel').value =='-1' ){
		$.msgBox({
		    title:"<message:message code='TransactionChannel' javaScriptEscape='true' />",
		    content:"<message:message code='alertTransactionChannel' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { 
		    $('#lstTransactionChannel').chosen().trigger("liszt:activate");
		    document.getElementById('lstTransactionChannel').focus(); }
		});
		return false;
	}
	if (!stringHasValue(document.getElementById('txtTransactionCode').value)){
		$.msgBox({
		    title:"<message:message code='TransactionCode' javaScriptEscape='true' />",
		    content:"<message:message code='alertTransactionCode' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('txtTransactionCode').focus(); }
		});
		return false;
	}

	
	if(!stringHasValue(document.getElementById('txtFetchCriteria1').value)){
		$.msgBox({
			title:"<message:message code='FetchCriteria1' javaScriptEscape='true' />",
		    content:"<message:message code='alertFetchCriteria1' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('txtFetchCriteria1').focus();}
		});
		return false;
	}
	
	if(document.getElementById('lstTransIdMapStatus').value =='-1'){
		document.getElementById('lstTransIdMapStatus').value = '0';
		$('#lstTransIdMapStatus').trigger("liszt:updated");
	}
	return true;
	
}
function fnAdd(){
	if(fnValidate()){
		if(document.getElementById('lstTransIdMapStatus').value != 0){
			$.msgBox({
			    title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertAdditionofonlyactiverecordisallowed' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstTransIdMapStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstTransIdMapStatus').focus(); }
			});
			return;
		}
		
		fnSubmitForm("addTransactionIdMappings.html","frmTransactionIdMappings");
	}
}
function fnModify(){
	if(fnValidate()){
		if(dbStatus == 9 && document.getElementById('lstTransIdMapStatus').value == 9){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertCannotmodifyadeletedrecord' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstTransIdMapStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstTransIdMapStatus').focus(); }
			});			
			return false;
		}
		if(document.getElementById('lstRecordIndicator').value == 3){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertDeletePendingrecordscannotbemodified' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstTransIdMapStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstTransIdMapStatus').focus(); }
			});
			return false;
		}
		if(document.getElementById('lstTransIdMapStatus').value == 9){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertDeleteStatuscannotbesetthroughModifyoption' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstTransIdMapStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstTransIdMapStatus').focus(); }
			});
			return false;
		}
		if ((!(dbStatus == 0)) && (!(document.getElementById('lstTransIdMapStatus').value == 0))){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertModifyallowedonlyforActiveRecord' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstTransIdMapStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstTransIdMapStatus').focus(); }
			});
			return false;
		}
		if(document.getElementById('lstRecordIndicator').selectedItem && document.getElementById('lstRecordIndicator').value == 2 
				&& document.getElementById('lstTransIdMapStatus').selectedItem && (document.getElementById('lstTransIdMapStatus').value == 1 
						|| document.getElementById('lstTransIdMapStatus').value == 9 || document.getElementById('lstTransIdMapStatus').value == 2)){
			document.getElementById('lstTransIdMapStatus').focus();
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertOnlyactiverecordisallowedforAddPending' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstTransIdMapStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstTransIdMapStatus').focus(); }
			});
			return false;
		}
		if(document.getElementById('lstRecordIndicator').value == 2 && document.getElementById('lstTransIdMapStatus').value !=0){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertOnlyactiverecordisallowedforAddPending' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstTransIdMapStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstTransIdMapStatus').focus(); }
			});
			return false;
		}
		if(document.getElementById('lstRecordIndicator').selectedItem && document.getElementById('lstRecordIndicator').value == -1 
				&& document.getElementById('lstTransIdMapStatus').value != 0){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertAdditionofonlyactiverecordisallowed' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstTransIdMapStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstTransIdMapStatus').focus(); }
			});
			return false;
		}
		fnSubmitForm("modifyTransactionIdMappings.html","frmTransactionIdMappings");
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
		fnSubmitForm("deleteTransactionIdMappings.html","frmTransactionIdMappings");
	}
}
function fnApprove(){
	if(fnValidate()){
		fnSubmitForm("approveTransactionIdMappings.html","frmTransactionIdMappings");
	}
}
function fnReject(){
	if(fnValidate()){
		fnSubmitForm("rejectTransactionIdMappings.html","frmTransactionIdMappings");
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
	fnSubmitForm("queryTransactionIdMappings.html","frmTransactionIdMappings");
}
function fnClearCountry(){
	if(!stringHasValue(document.getElementById('txtCountry').value)){
		document.getElementById('txtLeBook').value = "";	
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
<form  action="post" name="frmTransactionIdMappings" id="frmTransactionIdMappings">
	<input type="hidden" id="popup" name="popup"/>
	<input type="hidden" id="idPreviousActionType" name="previousActionType"/>
	<input type="hidden" name="dateCreation" value="<%=transactionIdMappingsVb.getDateCreation()%>"/>
	<input type="hidden" name="dateLastModified" value="<%=transactionIdMappingsVb.getDateLastModified()%>"/>
	<input type="hidden" name="maker" value="<%=transactionIdMappingsVb.getMaker()%>"/>
	<input type="hidden" name="verifier" value="<%=transactionIdMappingsVb.getVerifier()%>"/>
   <input type="hidden" name="csrfPreventionSalt" id="txtCsrfPreventionSalt" value="<c:out value='${csrfPreventionSalt}'/>"/>
	
  <table border="0"  id="tableID"  width="100%" cellpadding="0" cellspacing="1">
	<tbody>
	<tr>
		<td nowrap><message:message code="recordIndicator" /></td>
		<td>
	       <select name="recordIndicator" id="lstRecordIndicator" style="width:258px;" class='chosen-select'>
	       <option value="-1"><message:message code="select"/></option>
	       <% for (Ctr = 0; Ctr < recordIArrayC.size(); Ctr++){
				vObjNumTab = (NumSubTabVb) recordIArrayC.get(Ctr);
				if (transactionIdMappingsVb.getRecordIndicator()== vObjNumTab.getNumSubTab()){%>
				<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%> </option>
				<%}else{%>
				<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
				<%}}%>
				</select>
		</td>
	</tr>
	<tr>
		<td id="tdID" nowrap><message:message code="status" /></td>
		<td id="tdID">
				<select name="transIdMapStatus" id="lstTransIdMapStatus" style="width:258px;" class='chosen-select'>
				<option value="-1"><message:message code="select"/></option>
				<% for (Ctr = 0; Ctr < statusArrayC.size(); Ctr++){
					vObjNumTab = (NumSubTabVb) statusArrayC.get(Ctr);
					if (transactionIdMappingsVb.getTransIdMapStatus()== vObjNumTab.getNumSubTab()){%>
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
			<input type="text" style="width: 250px;text-transform: uppercase" autocomplete="off" size="25" 
			onblur="fnEnterOnlyAlpha(event, this);" onkeyup="return fnEnterOnlyAlpha(event,this);" onkeypress="return fnEnterOnlyAlpha(event,this);"
			maxlength="2" value="<%=transactionIdMappingsVb.getCountry()%>" id="txtCountry" name="country" class=" x-form-text x-form-field"/>
			<img src="resources/themes/images/nav_screen_23.png" id="imgCountry" class="magimg" onclick="fnCountryLeBook('txtCountry', 'txtLeBook', '', '<message:message code='countryLEBook' />')" />

		</td>
		<td nowrap id="tdID"><message:message code="leBook" />&nbsp;<span style="color:red;">*</span></td>
		 <td id="tdID">
			<input type="text" style="width: 250px;" autocomplete="off" size="25" 
			onkeypress="return blockNonNumbers(this, event, false, false);" onKeyUp="blockNonNumbers(this, event, false, false);" 
			maxlength="2" value="<%=transactionIdMappingsVb.getLeBook()%>" id="txtLeBook" name="leBook" class=" x-form-text x-form-field"/>
			<img src="resources/themes/images/nav_screen_23.png" id="imgLeBook" class="magimg" onclick="fnCountryLeBook('txtCountry', 'txtLeBook', '', '<message:message code='countryLEBook' />')" />
		</td>
	</tr>
	<tr>
		<td nowrap id="tdID"><message:message code="SourceSystem"/>&nbsp;<span style="color:red;">*</span></td>
		<td id="tdID">
			<select  name="sourceSystem" id="lstSourceSystem" style="width:258px;" class='chosen-select'>
			<option value="-1"><message:message code="select"/></option>
			<% for (Ctr = 0; Ctr < sourceSystemArrayC.size(); Ctr++){
				vObjAlphaTab = (AlphaSubTabVb) sourceSystemArrayC.get(Ctr);
				if (transactionIdMappingsVb.getSourceSystem().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
					<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}else{%>
					<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}}%>
			</select>
		</td>
	  <td nowrap id="tdID"><message:message code="ProcessSequence" />&nbsp;<span style="color:red;">*</span></td>
		 <td id="tdID">
			<input type="text" style="width: 250px; text-align: right; text-transform: uppercase" autocomplete="off" 
			size="25" onkeypress="return blockNonNumbers(this, event, false, false);" onKeyUp="blockNonNumbers(this, event, false, false);"
			maxlength="12" value="<%=transactionIdMappingsVb.getProcessSequence()%>" id="txtProcessSequence" name="processSequence" class=" x-form-text x-form-field"/>
		</td>
	</tr>
	<tr>
	<td nowrap id="tdID"><message:message code="TransactionChannel" /></td>
	      <td id="tdID">
				<select name="transactionChannel" id="lstTransactionChannel" style="width:258px;" class='chosen-select'>
				<option value="-1"><message:message code="select"/></option>
				<% for (Ctr = 0; Ctr <transactionChannelArrayC.size(); Ctr++){
					vObjAlphaTab = (AlphaSubTabVb) transactionChannelArrayC .get(Ctr);
					if (transactionIdMappingsVb.getTransactionChannel().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
						<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
					<%}else{%>
						<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
					<%}}%>
				</select>
		</td>
	  <td nowrap id="tdID"><message:message code="TransactionCode" /></td>
		 <td id="tdID">
			<input type="text" style="width: 250px;text-transform:uppercase" autocomplete="off" 
			size="25"  onblur=" return fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
			maxlength="10" value="<%=transactionIdMappingsVb.getTransactionCode()%>" id="txtTransactionCode" name="transactionCode" class=" x-form-text x-form-field"/>
		  <img src="resources/themes/images/nav_screen_23.png" class="magimg" onclick="fnTransCode('txtTransactionCode','','txtCountry','txtLeBook','','<message:message code='TransactionCode' />')" />
		</td>
	</tr>
	     <tr>
			<td nowrap id="tdID"><message:message code="FetchCriteria1" />
		    <td id="tdID" >
		  		<textarea name="fetchCriteria1" style="overflow: auto;border: 1px solid #29abe1;" maxlength="2000" class="txt" id="txtFetchCriteria1" cols="45" rows="6"><%=transactionIdMappingsVb.getFetchCriteria1()%></textarea>
		 	</td>
				<td nowrap id="tdID"><message:message code="FetchCriteria2" /></td>
		     <td id="tdID">
		     <textarea name="fetchCriteria2" style="overflow: auto;border: 1px solid #29abe1;" maxlength="2000" class="txt" id="txtFetchCriteria2" cols="45" rows="6"><%=transactionIdMappingsVb.getFetchCriteria2()%></textarea>
		 </td>
			</tr>
			<tr>
			<td nowrap id="tdID"><message:message code="FetchCriteria3" />
		     <td id="tdID" >
		  		<textarea name="fetchCriteria3" style="overflow: auto;border: 1px solid #29abe1;" maxlength="2000" class="txt" id="txtFetchCriteria3" cols="45" rows="6"><%=transactionIdMappingsVb.getFetchCriteria3()%></textarea>
		 </td>
			<td nowrap id="tdID"><message:message code="FetchCriteria4" /></td>
		     <td id="tdID" >
		 <textarea name="fetchCriteria4" style="overflow: auto;border: 1px solid #29abe1;" maxlength="2000" class="txt" id="txtFetchCriteria4" cols="45" rows="6"><%=transactionIdMappingsVb.getFetchCriteria4()%></textarea>
		</td>
			</tr>
	</tbody>
</table>
	<% if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length() > 0){
		if("F".equalsIgnoreCase(strSeverity)){%>
			<script>
			actionType = '<%=transactionIdMappingsVb.getPreviousActionType()%>';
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
				var limit = document.frmTransactionIdMappings.elements.length;
				for (i=0;i<limit;i++) {
					document.frmTransactionIdMappings.elements[i].disabled = true;
				}
			</script>
	<%}}%>
	<% if(!"Clear".equalsIgnoreCase(actionType) && ("S".equalsIgnoreCase(strSeverity))){%>
	<script type="text/javascript">
		disableKeyFields(true);
	</script>
	<% }%>
	<script type="text/javascript">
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
							<% if (transactionIdMappingsVb.getMaker() != 0){%> <%=transactionIdMappingsVb.getMaker()%> 
							<input type="hidden" name="htxtmainverifier" value="<%=transactionIdMappingsVb.getMaker()%>"/><%}%>					
						</td>
						<td nowrap width="33.3%" style="padding-top:3px;padding-bottom:3px;">
							<b><message:message code="name"/>&nbsp;:&nbsp;&nbsp;</b>
							<% if (transactionIdMappingsVb.getMaker() != 0){%> <%=transactionIdMappingsVb.getMakerName()%> <%}%>
							<input type="hidden" name="makerName" value="<%=transactionIdMappingsVb.getMakerName()%>"/>
						</td>
						<td nowrap style="float: right;padding-top:3px;padding-bottom:3px; padding-right: 10px;">
							<div style="width:190px;text-align: left;">
								<b><message:message code="dateCreated"/>&nbsp;&nbsp;:&nbsp;&nbsp;</b>
								<%=transactionIdMappingsVb.getDateCreation()%>
								<input type="hidden" name="dateCreation" value="<%=transactionIdMappingsVb.getDateCreation()%>"/>
							</div>
						</td>
					</tr>
			</table>
			<table border="0"  cellpadding="0" cellspacing="0"  id="makerTable1" width="98%">
					<tr style="background-color: #C9D8EB;">
					<td nowrap width="43.3%" style="padding-left:10px;padding-top:3px;padding-bottom:3px;">
						<b><message:message code="verifier" />&nbsp;:&nbsp;&nbsp;</b>
						<%if (transactionIdMappingsVb.getVerifier() != 0){%> <%=transactionIdMappingsVb.getVerifier()%> 
						<input type="hidden" name="htxtmainverifier" value="<%=transactionIdMappingsVb.getVerifier()%>"/><%}%>					
					</td>
					<td nowrap width="33.3%" style="padding-top:3px;padding-bottom:3px;">
						<b><message:message code="name" />&nbsp;:&nbsp;&nbsp;</b>
						<% if (transactionIdMappingsVb.getVerifier() != 0){%> <%=transactionIdMappingsVb.getVerifierName()%> <%}%>
						<input type="hidden" name="verifierName" value="<%=transactionIdMappingsVb.getVerifierName()%>"/>
					</td>
					<td nowrap style="float: right;padding-top:3px;padding-bottom:3px; padding-right: 10px;">
						<div style="width:190px;text-align: left;">
							<b><message:message code="dateModified" />&nbsp;:&nbsp;&nbsp;</b>
							<%=transactionIdMappingsVb.getDateLastModified()%>
							<input type="hidden" name="dateLastModified" value="<%=transactionIdMappingsVb.getDateLastModified()%>"/>
						</div>
					</td>
					</tr>
			</table>
		</div>
  	</div>
<%}%>

<div id="lightcontentreview" class="white_overlaycontentreview">
		<div class="wowwindow-controlbar">
			<div onclick="lightclosereview();" title="<message:message code="clickToClose"/>"style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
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
		<span class="wowwindow-title"><message:message code="TransactionCodeGroupsQuery"/></span>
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