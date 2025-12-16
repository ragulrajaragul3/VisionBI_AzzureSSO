<%@page import="com.vision.util.ValidationUtil"%>
<%@page import="com.vision.util.CommonUtils"%>
<%@page import="com.vision.vb.LineBusinessConfigDetVb"%>
<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@include file="taglib_includes.jsp" %>
<%@include file="MagnifierFunction.jsp"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
 <%@page import="com.vision.util.Constants"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.wb.MenuWb"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.vb.LineBusinessConfigVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<script type="text/javascript" src="js/StringUtils.js"></script>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<%	/* JSP Variables Initialisation */
	int intRecCount        = 0;
	String strCategory        = "";
  	String actionType         = "Clear";
  	String strResult          = "";
  	String strSeverity        = "";
  	int Ctr                   = 0;
  	int Ctr2                  = 0;
  	HttpSession httpses       = request.getSession();
  	String strMakerName       = "";
	String strVerifierName    = "";
	NumSubTabVb vObjNumTab   = null;
	LineBusinessConfigVb lineBusinessConfigVb = null;
	ExceptionCode exceptionCode = null;
	AlphaSubTabVb vObjAlphaTab = null;
	ArrayList<AlphaSubTabVb> arrListProductAttributeLevel = null;
	ArrayList<NumSubTabVb> statusAC = null;
	ArrayList<NumSubTabVb> recordIAC = null;
	ArrayList<NumSubTabVb> sourceAC = null;
	ArrayList<AlphaSubTabVb> channelsAC = null;
	ArrayList<AlphaSubTabVb> recurringFrequenceyAC = null;
	int queryPopupLength = -1;
	if(session.getAttribute("QueryPopupResult")!=null){
		String listResult =(String) session.getAttribute("QueryPopupResult");
		queryPopupLength = Integer.parseInt(listResult);
	}	
	if(httpses.getAttribute("pageLoadValues") != null){
		List list = (ArrayList)httpses.getAttribute("pageLoadValues");	
		if (list != null && list.size()>0){ 
			statusAC = (ArrayList) list.get(0);
			recordIAC = (ArrayList) list.get(1);
			arrListProductAttributeLevel = (ArrayList) list.get(2);
			sourceAC = (ArrayList) list.get(3);
			channelsAC = (ArrayList) list.get(4);
			recurringFrequenceyAC = (ArrayList) list.get(5);
		}
	}
	if("Clear".equalsIgnoreCase(actionType)){
		lineBusinessConfigVb = new LineBusinessConfigVb();
	}
	if(request.getAttribute("QueryResults") != null){
		List queryList = (ArrayList)request.getAttribute("QueryResults");
		actionType = (String)queryList.get(0);
		exceptionCode = (ExceptionCode)queryList.get(1);
		lineBusinessConfigVb = (LineBusinessConfigVb)exceptionCode.getOtherInfo();
		if(exceptionCode.getErrorCode() == 1){
			strSeverity = "S";
		}else{
			strSeverity = "F";
			strResult = exceptionCode.getErrorMsg(); 
		}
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
		lineBusinessConfigVb = (LineBusinessConfigVb)exceptionCode.getOtherInfo();
		actionType = exceptionCode.getActionType();
	}
	String strLastMove     = "";
%>
<script type="text/javascript" src="js/jquery.dataTables.js"></script>
<script>
var dbStatus = '<%=lineBusinessConfigVb.getDbStatus()%>';
screenVerificationReqd = '<%=lineBusinessConfigVb.isVerificationRequired()%>';
actionType = '<%=actionType%>';
actionSeverity = 'S';
recordMaker = '<%=lineBusinessConfigVb.getMaker()%>';
recordIndicator = '<%=lineBusinessConfigVb.getRecordIndicator()%>';
actionSeverity = '<%=strSeverity%>';
window.history.forward(-1);
function fnUpdateRestrication(){
	if(updateRestriction == "Y"){
		if(stringHasValue(updateRestCountry)){
			document.frmKpiDefinitions.txtCountry.value = updateRestCountry;
			document.frmKpiDefinitions.txtCountry.disabled = true;
			$("#imgCountry").removeAttr('onclick');
			$("#imgCountry").css('cursor','default');
		}
		if(stringHasValue(updateRestLeBook)){
			document.frmKpiDefinitions.txtLeBook.value = updateRestLeBook;
			document.frmKpiDefinitions.txtLeBook.disabled = true;
			$("#imgLeBook").removeAttr('onclick');
			$("#imgLeBook").css('cursor','default');
		}
	}
}
function disableKeyFields(booleanValue){
	document.frmLineBusinessConfig.txtCountry.disabled = booleanValue;
	document.frmLineBusinessConfig.txtLeBook.disabled = booleanValue;
	document.frmLineBusinessConfig.txtIncomeLineId.disabled = booleanValue;
	document.frmLineBusinessConfig.lstRecordIndicator.disabled = booleanValue;

	if(booleanValue == true){
		$("#imgCountry").removeAttr('onclick');
		$("#imgCountry").css('cursor','default');
		$("#imgLeBook").removeAttr('onclick');
		$("#imgLeBook").css('cursor','default');
	}
	
	if(booleanValue == false){
		$("#imgCountry").css('cursor','pointer');
		$("#imgCountry").attr( "onclick", "fnCountryLeBook('txtCountry', 'txtLeBook', '', '<message:message code='countryLEBook' />')");
		$("#imgLeBook").css('cursor','pointer');
		$("#imgLeBook").attr( "onclick", "fnCountryLeBook('txtCountry', 'txtLeBook', '', '<message:message code='countryLEBook' />')");
	}
	$('#lstRecordIndicator').trigger("liszt:updated");
}
function fnSubmitPP(){
	var output=document.getElementById('lightcontent').innerHTML;
	sessionStorage.setItem("popup",output);
	disableKeyFields(false);
	enableFormItems(false);
	fnSubmitForm("queryLineBusinessConfig.html","frmLineBusinessConfig");
}
function fnCopy(){
	document.getElementById('idPreviousActionType').value = 'Copy';
	if(document.getElementById("divMakerVerifier1")){
		document.getElementById("divMakerVerifier1").style.display='none';
	}
	fnSetProfile('<%=lineBusinessConfigVb.getRecordIndicator() == -1 ? 0 : lineBusinessConfigVb.getRecordIndicator()%>','Copy','<%=lineBusinessConfigVb.isVerificationRequired()%>','<%=lineBusinessConfigVb.getMaker()%>',currentMaker, pAdd, pModify, pDelete, pInquiry, pVerification, actionSeverity);	
	disableKeyFields(false);
	fnUpdateRestrication();
}
var ajx_req1;
function fnQuery(){
	$('#txtIncomeLineId').val($('#txtIncomeLineId').val().toUpperCase());
	document.getElementById('lightcontentreview').style.display='none';
	document.getElementById('fadecontentreview').style.display='none';
	<%if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length()>0){%>
		sessionStorage.removeItem("popup");
		disableKeyFields(false);
		enableFormItems(false);
		fnSubmitForm("queryLineBusinessConfig.html","frmLineBusinessConfig");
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
		queryString = $("#frmLineBusinessConfig").serialize();
	    if(ajx_req1){
		  	ajx_req1.abort();
	   	}
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'queryPopupLineBusinessConfig.html?'+queryString,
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
	var queryString='';
	queryString=queryString+'country='+document.getElementById('txtCountry').value;
	queryString=queryString+'&leBook='+document.getElementById('txtLeBook').value;
	queryString=queryString+'&incomeLineId='+document.getElementById('txtIncomeLineId').value;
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
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'reviewLineBusinessConfig.html?'+queryString,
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
function fnClear(){
	fnSubmitForm("clearLineBusinessConfig.html","frmLineBusinessConfig");
}
var array;
function fnValidate(operation){
	if(!stringHasValue(document.getElementById('txtCountry').value)){
		showAlert("<message:message code='country' javaScriptEscape='true' />", "<message:message code='alertCountry' javaScriptEscape='true' />", "error", 'txtCountry');
		return false;
	}
	document.getElementById('txtCountry').value = (document.getElementById('txtCountry').value).toUpperCase();
	if(!stringHasValue(document.getElementById('txtLeBook').value)){
		showAlert("<message:message code='leBook' javaScriptEscape='true' />", "<message:message code='alertlebook' javaScriptEscape='true' />", "error", 'txtLeBook');		
		return false;
	}
	if(!stringHasValue(document.getElementById('txtIncomeLineId').value)){
		showAlert("<message:message code='incomeLineId' javaScriptEscape='true' />", "<message:message code='alertIncomeLineId' javaScriptEscape='true' />", "error", 'txtIncomeLineId');		
		return false;
	}
	if(!stringHasValue(document.getElementById('txtIncomeLineIdDesc').value)){
		showAlert("<message:message code='description' javaScriptEscape='true' />", "<message:message code='alertDescription' javaScriptEscape='true' />", "error", 'txtIncomeLineIdDesc');
		return false;
	}
		
	if(document.getElementById('lstProductGroup').value == ""){
		showAlert("<message:message code='productGroup' javaScriptEscape='true' />", "<message:message code='alertProductGroup' javaScriptEscape='true' />", "error", 'lstProductGroup');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtProductCode').value)){
		showAlert("<message:message code='productCode' javaScriptEscape='true' />", "<message:message code='alertProductCode' javaScriptEscape='true' />", "error", 'txtProductCode');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtCurrency').value)){
		showAlert("<message:message code='currency' javaScriptEscape='true' />", "<message:message code='alertCurrency' javaScriptEscape='true' />", 'error', 'txtCurrency');
		return false;
	}
	if (document.getElementById('lstSourceId').value =='-1'){
		showAlert("<message:message code='sourceId' javaScriptEscape='true' />", "<message:message code='alertSourceId' javaScriptEscape='true' />", "error", 'lstSourceId');		
		return false;
	}
	if (document.getElementById('lstTransactionChannel').value =='-1'){
		showAlert("<message:message code='TransactionChannel' javaScriptEscape='true' />", "<message:message code='alertTransactionChannel' javaScriptEscape='true' />", "error", 'lstTransactionChannel');
		return false;
		
	}
	if (document.getElementById('lstProcessingType').value =='-1'){
		showAlert("<message:message code='processingType' javaScriptEscape='true' />", "<message:message code='alertProcessingType' javaScriptEscape='true' />", "error", 'lstProcessingType');
		return false;
		
	}
	if (document.getElementById('lstProcessingType').value =='2'){
		if (document.getElementById('lstRecurringFrequency').value =='-1'){
			showAlert("<message:message code='recurringFrequency' javaScriptEscape='true' />", "<message:message code='alertRecurringFrequency' javaScriptEscape='true' />", "error", 'lstRecurringFrequency');
			return false;
			
		}
	}
	if(document.getElementById('lstLineBusConfigStatus').value == '-1'){
		document.getElementById('lstLineBusConfigStatus').value = 0;
		$('#lstLineBusConfigStatus').trigger("liszt:updated");
	}
	if(document.getElementById('lstLineBusConfigStatus').value == '9'){
		document.getElementById('lstLineBusConfigStatus').value = 0;
		$('#lstLineBusConfigStatus').trigger("liszt:updated");
	}	
	return true;
}
function fnAdd(){
	if(fnValidate()){
		if(document.getElementById('lstLineBusConfigStatus').value != 0){
			$.msgBox({
			    title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertAdditionofonlyactiverecordisallowed' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstLineBusConfigStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstLineBusConfigStatus').focus(); }
			});
			return;
		}
		fnSubmitForm("addLineBusinessConfig.html","frmLineBusinessConfig");
	}
}
function fnModify(){
	if(fnValidate('Modify')){
		if(dbStatus == 9 && document.getElementById('lstLineBusConfigStatus').value == 9){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertCannotmodifyadeletedrecord' javaScriptEscape='true' />", 'error', 'lstLineBusConfigStatus');			
			return false;
		}
		if(document.getElementById('lstRecordIndicator').value == 3){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertDeletePendingrecordscannotbemodified' javaScriptEscape='true' />", 'error', 'lstLineBusConfigStatus');			
			return false;
		}
		if(document.getElementById('lstLineBusConfigStatus').value == 9){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertDeleteStatuscannotbesetthroughModifyoption' javaScriptEscape='true' />", 'error', 'lstLineBusConfigStatus');
			return false;
		}
		if ((!(dbStatus == 0)) && (!(document.getElementById('lstLineBusConfigStatus').value == 0))){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertModifyallowedonlyforActiveRecord' javaScriptEscape='true' />", 'error', 'lstLineBusConfigStatus');			
			return false;
		}
		if(document.getElementById('lstRecordIndicator').value == 2 && (document.getElementById('lstLineBusConfigStatus').value == 1 
						|| document.getElementById('lstLineBusConfigStatus').value == 9 || document.getElementById('lstLineBusConfigStatus').value == 2)){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertOnlyactiverecordisallowedforAddPending' javaScriptEscape='true' />", 'error', 'lstLineBusConfigStatus');			
			return false;
		}
		if(document.getElementById('lstRecordIndicator').value == 2 && document.getElementById('lstLineBusConfigStatus').value !=0){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertOnlyactiverecordisallowedforAddPending' javaScriptEscape='true' />", 'error', 'lstLineBusConfigStatus');			
			return false;
		}
		if(document.getElementById('lstRecordIndicator').value == -1 && document.getElementById('lstLineBusConfigStatus').value != 0){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertAdditionofonlyactiverecordisallowed' javaScriptEscape='true' />", 'error', 'lstLineBusConfigStatus');			
			return false;
		}
		fnSubmitForm("modifyLineBusinessConfig.html","frmLineBusinessConfig");
	}
}
function fnDelete(){
	if(fnValidate('Delete')){
		if (dbStatus == 9){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertRecordhasalreadybeendeleted' javaScriptEscape='true' />", 'error', '');
			return false;
		}		
		fnSubmitForm("deleteLineBusinessConfig.html","frmLineBusinessConfig");
	}
}
function fnReject(){
	if(fnValidate('Reject')){
		fnSubmitForm("rejectLineBusinessConfig.html","frmLineBusinessConfig");
	}
}
function fnApprove(){
	if(fnValidate('Approve')){
		fnSubmitForm("approveLineBusinessConfig.html","frmLineBusinessConfig");
	}
}
function enableFormItems(booleanValue){
	var limit = document.frmLineBusinessConfig.elements.length;
	for (i=0;i<limit;i++) {
		document.frmLineBusinessConfig.elements[i].disabled = booleanValue;
	}
}
function fnProductAttr(txtProductAttribute, txtProductCodeDesc,title){
	var productAttribute = document.getElementById(txtProductAttribute).value;
	var productAttrLevel = document.getElementById('lstProductGroup').value;
	if (document.getElementById('lstProductGroup').value ==''){
		showAlert("<message:message code='productAttributeLevel' javaScriptEscape='true' />", "<message:message code='alertProductAttributeLevel' javaScriptEscape='true' />", "error", 'lstProductGroup');
		return false;
	}
	var query = "";
	query = "SELECT PRODUCT, PRODUCT_DESCRIPTION FROM PRODUCT_CODES WHERE PRODUCT_STATUS = 0 ";
	if(stringHasValue(productAttrLevel)){
		query =  query+" AND PRODUCT_LEVEL_01 LIKE ___"+productAttrLevel+"---!";
	}	
	if(stringHasValue(productAttribute)){
		query =  query+" AND PRODUCT LIKE ___"+productAttribute+"---!";
	}
	query = query + " ORDER BY PRODUCT";
	fnQueryString(txtProductAttribute,'',txtProductCodeDesc, "<message:message code='productCode'/>", "<message:message code='description'/>", '', title, query, 0);	
}
function checkBoxDisableIncome(chkObj){
    var name = chkObj.id;
    document.getElementById(name).value="";
    document.getElementById(name).value="I";
    document.getElementById("txtLineType").value="I";
}
function checkBoxDisableExpenses(chkObj){
    var name = chkObj.id;
    document.getElementById(name).value="";
    document.getElementById(name).value="E";
    document.getElementById("txtLineType").value="E";
}
function fnTrimText(){
	if(stringHasValue(document.getElementById('txtTransactionQuery').value)){
		var budgetQuery = document.getElementById('txtTransactionQuery').value;
		budgetQuery = budgetQuery.trim();
		document.getElementById('txtTransactionQuery').value = budgetQuery;
	}
}
</script>
<form method="POST" name="frmLineBusinessConfig" id="frmLineBusinessConfig">
	<input type="hidden" name="lineType" id="txtLineType" value="<%= lineBusinessConfigVb.getLineType()%>"/>
	<input type="hidden" id="txtActionType" value="<%= actionType%>"/>
	<input type="hidden" id="idPreviousActionType" name="previousActionType"/>

	<input type="hidden" name="maker" value="<%= lineBusinessConfigVb.getMaker()%>"/>
	<input type="hidden" name="verifier" value="<%= lineBusinessConfigVb.getVerifier()%>"/>
	<input type="hidden" name="dateCreation" value="<%= lineBusinessConfigVb.getDateCreation()%>"/>
	<input type="hidden" name="dateLastModified" value="<%= lineBusinessConfigVb.getDateLastModified()%>"/>
	
	<table width="100%" cellspacing="0" cellpadding="0" border="0" id="tableID">
	<tr>
		<td nowrap><message:message code="recordIndicator" /></td>
		<td>
	       <select class='chosen-select'  name="recordIndicator" id="lstRecordIndicator" style="width:383px;">
	       <option value="-1"><message:message code="select" /></option>
	       <% for (Ctr = 0; Ctr < recordIAC.size(); Ctr++){
				vObjNumTab = (NumSubTabVb) recordIAC.get(Ctr);
				if (lineBusinessConfigVb.getRecordIndicator()== vObjNumTab.getNumSubTab()){%>
				<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
				<%}else{%>
				<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
				<%}}%>
				</select>
		</td>
		<td id="tdID" nowrap><message:message code="status" /></td>
		<td id="tdID">
				<select class='chosen-select'  name="lineBusConfigStatus" id="lstLineBusConfigStatus" style="width:383px;">
				<option value="-1"><message:message code="select" /></option>
				<% for (Ctr = 0; Ctr < statusAC.size(); Ctr++){
					vObjNumTab = (NumSubTabVb) statusAC.get(Ctr);
					if (lineBusinessConfigVb.getLineBusConfigStatus()== vObjNumTab.getNumSubTab()){%>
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
			<input type="text" style="width: 375px;text-transform: uppercase" autocomplete="off" size="25" 
			onblur="fnEnterOnlyAlpha(event, this);" onkeyup="return fnEnterOnlyAlpha(event,this);" onkeypress="return fnEnterOnlyAlpha(event,this);" 
			maxlength="2" value="<%=lineBusinessConfigVb.getCountry()%>" id="txtCountry" name="country" class=" x-form-text x-form-field">
			<img src="resources/themes/images/nav_screen_23.png" id='imgCountry' class="magimg" onclick="fnCountryLeBook('txtCountry', 'txtLeBook', '', '<message:message code='countryLEBook' />')"/>
		</td>
		<td nowrap id="tdID"><message:message code="leBook" />&nbsp;<span style="color:red;">*</span></td>
		 <td id="tdID">
			<input type="text" style="width: 375px;text-transform: uppercase" autocomplete="off" size="25" 
			onkeypress="return blockNonNumbers(this, event, false, false);" onKeyUp="blockNonNumbers(this, event, false, false);" 
			maxlength="2" value="<%=lineBusinessConfigVb.getLeBook()%>" id="txtLeBook" name="leBook" class=" x-form-text x-form-field">
			<img src="resources/themes/images/nav_screen_23.png" id='imgLeBook' class="magimg" onclick="fnCountryLeBook('txtCountry', 'txtLeBook', '', '<message:message code='countryLEBook' />')"/>
		</td>
	</tr>
	<tr>
		<td nowrap id="tdID"><message:message code="incomeLineId" />&nbsp;<span style="color:red;">*</span></td>
		 <td id="tdID">
			<input type="text" style="width: 375px;text-transform: uppercase" autocomplete="off" 
			size="25" onblur="return fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
			maxlength="8" value="<%=lineBusinessConfigVb.getIncomeLineId()%>" id="txtIncomeLineId" name="incomeLineId" class=" x-form-text x-form-field">
		</td>
		<td nowrap id="tdID"><message:message code="description" /></td>
		 <td id="tdID">
			<input type="text" style="width: 375px;" autocomplete="off" size="25" 
			maxlength="45" value="<%=lineBusinessConfigVb.getIncomeLineIdDescription()%>" id="txtIncomeLineIdDesc" name="incomeLineIdDescription" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>
		<td id="tdID" nowrap><message:message code="lineType" /></td>
		<td id="tdID">
			<input type="radio" onClick="checkBoxDisableIncome(this);" onChange="checkBoxDisableIncome(this)" name="interestType" id="txtLineType_yes" <%if("I".equalsIgnoreCase(lineBusinessConfigVb.getLineType())){ %>checked="checked" value="I"<%}%>>
         		<label for="txtLineType_yes"><span></span><message:message code="income" /></label>
         	<input type="radio" onClick="checkBoxDisableExpenses(this);" onChange="checkBoxDisableExpenses(this)" name="interestType" id="txtLineType_no" <%if("E".equalsIgnoreCase(lineBusinessConfigVb.getLineType())){ %>checked="checked" value="E"<%}%>>
         		<label for="txtLineType_no"><span></span><message:message code="expenses" /></label>
		</td>	
	</tr>
	<tr>
		<td id="tdSourceId" style="padding-top: 10Px;" nowrap><message:message code="productGroup" /></td>
		<td id="tdID">
			<select class='chosen-select'  name="productGroup" id="lstProductGroup" style="width:378px;">
			<option value=""><message:message code="select" /></option>
			<% for (AlphaSubTabVb alphaSubTabVb : arrListProductAttributeLevel){
				if(ValidationUtil.isValid(lineBusinessConfigVb.getProductGroup())){%>
					<option <%if (lineBusinessConfigVb.getProductGroup().equalsIgnoreCase(alphaSubTabVb.getAlphaSubTab())){%>Selected <%}%> value = "<%=alphaSubTabVb.getAlphaSubTab()%>" >  <%=alphaSubTabVb.getDescription().trim()%></option>
				<%}else{%>
					<option value = "<%=alphaSubTabVb.getAlphaSubTab()%>" >  <%=alphaSubTabVb.getDescription().trim()%></option>
				<%}}%>
			</select>
		</td>
	</tr>
	<tr>			
		<td nowrap id="tdID"><message:message code="productCode" /></td>
			<td id="tdID"><input class=" x-form-text x-form-field"
				type="text" autocomplete="off" name="productCode"
				style="width: 370px;text-transform: uppercase;" maxlength="8" id="txtProductCode"
				value="<%=lineBusinessConfigVb.getProductCode()%>"
				onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);"
				onBlur="fnEnterAlphaNumber(event, this);"> 
				<img src="images/nav_screen_23.png" id="imgMrlAttributeStart" class="magimg"
				onclick="fnProductAttr('txtProductCode', 'txtProductCodeDesc','<message:message code='productAttribute'/>')" />
		</td>
		<td nowrap id="tdID"><message:message code="description" /></td>
			<td id="tdID"><input class=" x-form-text x-form-field" readonly="readonly"
				type="text" autocomplete="off" name="productCodeDesc"
				style="width: 370px;" maxlength="45" id="txtProductCodeDesc"
				value="<%=lineBusinessConfigVb.getProductCodeDesc()%>">
		</td>
	</tr>
	<tr>
		<td id="tdID" nowrap><message:message code="currency" /></td>
		<td id="tdID">
			<input class=" x-form-text x-form-field" 
			name="currecny" id="txtCurrency" value="<%=lineBusinessConfigVb.getCurrecny()%>" 
			maxlength=3 onkeyup="return fnEnterOnlyAlpha(event,this);" onkeypress="return fnEnterOnlyAlpha(event,this);" onBlur="fnEnterOnlyAlpha(event, this);"
			type="text" size="25" autocomplete="off" style="width: 370px;text-transform: uppercase" >
			<img src="images/nav_screen_23.png" class="magimg" style="cursor: pointer;" onclick="fnCurrency('txtCurrency','','<message:message code="currency" />')"/>
		</td>
	</tr>
	<tr>
		<td id="tdID" nowrap><message:message code="sourceId" /></td>
		<td id="tdID">
				<select class='chosen-select'  name="sourceId" id="lstSourceId" style="width:383px;">
				<option value="-1"><message:message code="select" /></option>
				<% for (Ctr = 0; Ctr < sourceAC.size(); Ctr++){
					vObjNumTab = (NumSubTabVb) sourceAC.get(Ctr);
					if (Integer.parseInt(lineBusinessConfigVb.getSourceId())== vObjNumTab.getNumSubTab()){%>
						<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
					<%}else{%>
						<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
					<%}}%>
				</select>
		</td>
		<td style="padding-top: 10Px;" nowrap><message:message code="TransactionChannel" /></td>
		<td >
			<select class='chosen-select'  name="transactionChannel" id="lstTransactionChannel" style="width:378px;">
			<option value="-1"><message:message code="select" /></option>
			<% for (AlphaSubTabVb alphaSubTabVb : channelsAC){
				if(ValidationUtil.isValid(lineBusinessConfigVb.getTransactionChannel())){%>
					<option <%if (lineBusinessConfigVb.getTransactionChannel().equalsIgnoreCase(alphaSubTabVb.getAlphaSubTab())){%>Selected <%}%> value = "<%=alphaSubTabVb.getAlphaSubTab()%>" >  <%=alphaSubTabVb.getDescription().trim()%></option>
				<%}else{%>
					<option value = "<%=alphaSubTabVb.getAlphaSubTab()%>" >  <%=alphaSubTabVb.getDescription().trim()%></option>
				<%}}%>
			</select>
		</td>
	</tr>
	<tr>
		<td nowrap id="tdID"><message:message code="processingType" /></td>
		<td id="tdID">
			 <select  id="lstProcessingType" name="processingType" style="width:383px;" class='chosen-select'>
               <option selected value="-1" ><message:message code="select" /></option>
 	           <option  value = "1" <%if("1".equalsIgnoreCase(lineBusinessConfigVb.getProcessingType()) && "Clear".equalsIgnoreCase(actionType) != true){ %> selected <%} %> ><message:message code="oneTime" /></option>
		       <option value = "2" <%if("2".equalsIgnoreCase(lineBusinessConfigVb.getProcessingType()) && "Clear".equalsIgnoreCase(actionType) != true){ %> selected <%} %> ><message:message code="recurring" /></option>
			 </select>
		</td>
		<td style="padding-top: 10Px;" nowrap><message:message code="recurringFrequency" /></td>
		<td >
			<select class='chosen-select'  name="recurringFrequency" id="lstRecurringFrequency" style="width:378px;">
			<option value="-1"><message:message code="select" /></option>
			<% for (AlphaSubTabVb alphaSubTabVb : recurringFrequenceyAC){
				if(ValidationUtil.isValid(lineBusinessConfigVb.getRecurringFrequency())){%>
					<option <%if (lineBusinessConfigVb.getRecurringFrequency().equalsIgnoreCase(alphaSubTabVb.getAlphaSubTab())){%>Selected <%}%> value = "<%=alphaSubTabVb.getAlphaSubTab()%>" >  <%=alphaSubTabVb.getDescription().trim()%></option>
				<%}else{%>
					<option value = "<%=alphaSubTabVb.getAlphaSubTab()%>" >  <%=alphaSubTabVb.getDescription().trim()%></option>
				<%}}%>
			</select>
		</td>
	</tr>
	<tr>
		<td nowrap id="tdID"><message:message code="postingDate"/></td>
		<td id="tdID">
			<input class=" x-form-text x-form-field" type="text"  autocomplete="off" style="width: 370px;" value="<%=lineBusinessConfigVb.getNextProcessDate()%>"
			 name="nextProcessDate" id="txtNextProcessDate" maxlength=10 readonly="readonly">
		</td>		
	</tr>
	<tr>
		<td nowrap="" id="tdID"><message:message code="transactionQuery" /></td>
		<td id="tdID" colspan="3">
			<textarea name="transactionQuery" onblur="fnTrimText()" class="txt" style="width : 91%;background-color: white;border: 1px solid #29abe1;font-color= black;overflow: auto;border-width: 1px;" id="txtTransactionQuery" cols="85" rows="12"><%=lineBusinessConfigVb.getTransactionQuery()%></textarea>
		</td>
	</tr>
</table>
</form>
<%if (actionType.equals("Clear") != true && (strSeverity == "S" || strSeverity == "")) {%>
		<div id="divMakerVerifier1">
 		<div id="divMakerVerifierInner">
	  		<table border="0"  cellpadding="0" cellspacing="0"  id="makerTable1" width="98%">
					<tr style="background-color: #C9D8EB;">
						<td nowrap width="43.3%" style="padding-left:10px;padding-top:3px;padding-bottom:3px;">
							<b><message:message code="maker"/>&nbsp;&nbsp;&nbsp;:&nbsp;&nbsp;</b>
							<% if (lineBusinessConfigVb.getMaker() != 0){%> <%=lineBusinessConfigVb.getMaker()%> 
							<input type="hidden" name="htxtmainverifier" value="<%=lineBusinessConfigVb.getMaker()%>"/><%}%>					
						</td>
						<td nowrap width="33.3%" style="padding-top:3px;padding-bottom:3px;">
							<b><message:message code="name"/>&nbsp;:&nbsp;&nbsp;</b>
							<% if (lineBusinessConfigVb.getMaker() != 0){%> <%=lineBusinessConfigVb.getMakerName()%> <%}%>
							<input type="hidden" name="makerName" value="<%=lineBusinessConfigVb.getMakerName()%>"/>
						</td>
						<td nowrap style="float: right;padding-top:3px;padding-bottom:3px; padding-right: 10px;">
							<div style="width:190px;text-align: left;">
								<b><message:message code="dateCreated"/>&nbsp;&nbsp;:&nbsp;&nbsp;</b>
								<%=lineBusinessConfigVb.getDateCreation()%>
								<input type="hidden" name="dateCreation" value="<%=lineBusinessConfigVb.getDateCreation()%>"/>
							</div>
						</td>
					</tr>
			</table>
			<table border="0"  cellpadding="0" cellspacing="0"  id="makerTable1" width="98%">
					<tr style="background-color: #C9D8EB;">
					<td nowrap width="43.3%" style="padding-left:10px;padding-top:3px;padding-bottom:3px;">
						<b><message:message code="verifier" />&nbsp;:&nbsp;&nbsp;</b>
						<%if (lineBusinessConfigVb.getVerifier() != 0){%> <%=lineBusinessConfigVb.getVerifier()%> 
						<input type="hidden" name="htxtmainverifier" value="<%=lineBusinessConfigVb.getVerifier()%>"/><%}%>					
					</td>
					<td nowrap width="33.3%" style="padding-top:3px;padding-bottom:3px;">
						<b><message:message code="name" />&nbsp;:&nbsp;&nbsp;</b>
						<% if (lineBusinessConfigVb.getVerifier() != 0){%> <%=lineBusinessConfigVb.getVerifierName()%> <%}%>
						<input type="hidden" name="verifierName" value="<%=lineBusinessConfigVb.getVerifierName()%>"/>
					</td>
					<td nowrap style="float: right;padding-top:3px;padding-bottom:3px; padding-right: 10px;">
						<div style="width:190px;text-align: left;">
							<b><message:message code="dateModified" />&nbsp;:&nbsp;&nbsp;</b>
							<%=lineBusinessConfigVb.getDateLastModified()%>
							<input type="hidden" name="dateLastModified" value="<%=lineBusinessConfigVb.getDateLastModified()%>"/>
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
			actionType = '<%=lineBusinessConfigVb.getPreviousActionType()%>';
			showAlert("<message:message code='error' javaScriptEscape='true' />", "<%=strResult%>", 'error', '');
		</script>
<%}else if("S".equalsIgnoreCase(strSeverity)){%>
		<script>
			showAlert("<message:message code='success' javaScriptEscape='true' />", "<%=strResult%>", '', '');
			enableFormItems(true);
		</script>
<%}}
if(lineBusinessConfigVb.getTotalRows() > 0 && "S".equalsIgnoreCase(strSeverity)){ %>
<script type="text/javaScript">
	disableKeyFields(true);
</script>
<%}
if(!"Clear".equalsIgnoreCase(actionType) && "S".equalsIgnoreCase(strSeverity)){ %>
<script type="text/javaScript">
	disableKeyFields(true);
</script>
<%}%>
<script type="text/javaScript">
	document.getElementById('idPreviousActionType').value = actionType;
</script>	

<div id="lightcontentreview" class="white_overlaycontentreview">
		<div class="wowwindow-controlbar">
			<div onclick="lightclosereview();" title="<message:message code="clickToClose"/>" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
			<span class="wowwindow-title"><message:message code='review' /></span>
		</div>
		<div class="slidingDivreview" style="display: block;background-color:#000;height:500px;width:560px;">
		</div>
	</div>
	<div id="fadecontentreview" class="black_overlaycontentreview"></div>
<div id="lightcontent" class="white_overlaycontent">
	<div class="wowwindow-controlbar">
		<div onclick="lightclose();" title="<message:message code="clickToClose"/>" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
		<div id="show_hide" title="<message:message code="clickToMinimize"/>" style="margin-top:5px;cursor:pointer;" class="x-tool x-tool-toggle "></div>
		<span class="wowwindow-title"><message:message code="lineBusinessConfig" /></span>
	</div>
	<div class="slidingDiv" style="display: block;background-color:#000;height:500px;width:560px;">
	</div>
</div>
<div id="fadecontent" class="black_overlaycontent"></div>
<script>
<%if (queryPopupLength>2) { %>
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
<%}%>
</script>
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
    //$('#txtNextProcessDate').datepick();
  </script>
<style type="text/css">
.even {
   	background-color: #fff !important;
}
.odd {
    background-color: #e3f1f8 !important;
}
</style>