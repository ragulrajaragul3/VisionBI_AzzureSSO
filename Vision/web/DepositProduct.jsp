<%@page import="com.vision.util.ValidationUtil"%>
<%@include file="taglib_includes.jsp" %>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@include file="MagnifierFunction.jsp"%>
<%@page import="com.vision.wb.DepositProductWb"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.vb.DepositProductVb"%>
<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<%	/* JSP Variables Initialisation */
  	String actionType = "Clear";
  	String strMakerName       = "";
  	String strResult = "";
  	String strSeverity = "S";
  	int Ctr =0;
	String strVerifierName    = "";
	DepositProductVb vObjMain = null;
	NumSubTabVb vObjNumTab   = null;
	AlphaSubTabVb vObjAlphaTab = null;
	ArrayList arrListInterestBasis = null;
	ArrayList arrListForwardBackwardKey = null;
	ArrayList arrListBaseDate = null;
	ArrayList arrListInterestPaymentFrequency = null;
	ArrayList arrListDepositProductStatus = null;
	ArrayList arrListRecordIndicator = null;
	ArrayList arrListBackUpFreq = null;
	ArrayList arrListDeletType = null;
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
			arrListDepositProductStatus = (ArrayList) list.get(0);
			arrListRecordIndicator = (ArrayList) list.get(5);
			arrListInterestBasis = (ArrayList) list.get(1);
			arrListForwardBackwardKey = (ArrayList) list.get(2);
			arrListBaseDate = (ArrayList) list.get(3);
			arrListInterestPaymentFrequency = (ArrayList) list.get(4);
		}		
	}
	if("Clear".equalsIgnoreCase(actionType)){
		vObjMain = new DepositProductVb();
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
		vObjMain = (DepositProductVb)exceptionCode.getOtherInfo();
		actionType = exceptionCode.getActionType();
	}
	if(request.getAttribute("QueryResults") != null){
		List queryList = (ArrayList)request.getAttribute("QueryResults");
		actionType = (String)queryList.get(0);
		exceptionCode = (ExceptionCode)queryList.get(1);
		vObjMain = (DepositProductVb)exceptionCode.getOtherInfo();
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
function checkBoxDisableUnit(chkObj){
    var name = chkObj.id;
    document.getElementById(name).value="";
    document.getElementById(name).value="FX";
    document.getElementById("txtInterestType").value="FX";
}
function checkBoxDisablePercent(chkObj){
    var name = chkObj.id;
    document.getElementById(name).value="";
    document.getElementById(name).value="FL";
    document.getElementById("txtInterestType").value="FL";
}
function disableKeyFields(disableValue){
	document.frmDepositProduct.txtCountry.disabled = disableValue;
	document.frmDepositProduct.txtLeBook.disabled = disableValue;
	document.frmDepositProduct.txtProductCode.disabled = disableValue;
	document.frmDepositProduct.txtCurrency.disabled = disableValue;
	document.frmDepositProduct.lstRecordIndicator.disabled = disableValue;
	$('#lstRecordIndicator').trigger("liszt:updated");
}
function fnClear(){
	document.frmDepositProduct.action="clearDepositProduct.html";
	document.frmDepositProduct.method="POST";
	document.frmDepositProduct.submit();
	showProgressBar();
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
	document.getElementById('lightcontentreview').style.display='none';
	document.getElementById('fadecontentreview').style.display='none';
	<%if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length()>0){%>
		sessionStorage.removeItem("popup");
		disableKeyFields(false);
		document.frmDepositProduct.action="queryDepositProduct.html";
		document.frmDepositProduct.method="POST";
		document.frmDepositProduct.submit();	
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
		queryString = $("#frmDepositProduct").serialize();
	    if(ajx_req1){
		  	ajx_req1.abort();
	   	}
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'queryPopupDepositProduct.html?'+queryString,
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
	var country = '';
	var leBook = '';
	var productCode = '';
	var currency = '';
	
	if(document.getElementById('txtCountry')){
		country=document.getElementById('txtCountry').value;
	}
	if(document.getElementById('txtLeBook')){
		leBook=document.getElementById('txtLeBook').value;
	}
	if(document.getElementById('txtProductCode')){
		productCode=document.getElementById('txtProductCode').value;
	}
	if(document.getElementById('txtCurrency')){
		currency=document.getElementById('txtCurrency').value;
	}
	var queryString='';
	queryString=queryString+'country='+country+'&leBook='+leBook+'&productCode='+productCode+'&currency='+currency;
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
 	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'reviewDepositProduct.html?'+queryString,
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
	if(!stringHasValue(document.getElementById('txtCountry').value)){
		showAlert("<message:message code='country' javaScriptEscape='true' />", "<message:message code='alertCountry' javaScriptEscape='true' />", 'error', 'txtCountry');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtLeBook').value)){
		showAlert("<message:message code='leBook' javaScriptEscape='true' />", "<message:message code='alertlebook' javaScriptEscape='true' />", 'error', 'txtLeBook');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtProductCode').value)){
		showAlert("<message:message code='productCode' javaScriptEscape='true' />", "<message:message code='alertProductCode' javaScriptEscape='true' />", 'error', 'txtProductCode');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtCurrency').value)){
		showAlert("<message:message code='currency' javaScriptEscape='true' />", "<message:message code='alertCurrency' javaScriptEscape='true' />", 'error', 'txtCurrency');
		return false;
	}
	if(document.getElementById('lstInterestBasis').value =='-1'){
		showAlert("<message:message code='interestBasis' javaScriptEscape='true' />", "<message:message code='alertInterestBasis' javaScriptEscape='true' />", 'error', 'lstInterestBasis');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtInterestRateChargeId').value)){
		showAlert("<message:message code='interestRateChargeId' javaScriptEscape='true' />", "<message:message code='alertInterestRateChargeId' javaScriptEscape='true' />", 'error', 'txtInterestRateChargeId');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtInterestSpread').value)){
		showAlert("<message:message code='interestSpread' javaScriptEscape='true' />", "<message:message code='alertInterestSpread' javaScriptEscape='true' />", 'error', 'txtInterestSpread');
		return false;
	}
	if(document.getElementById('lstMinDepositTerm').value !='-1'){
		if(!stringHasValue(document.getElementById('txtMinDepositTermValue').value)){
			showAlert("<message:message code='minDepositAmount' javaScriptEscape='true' />", "<message:message code='alertMinDepositTermValue' javaScriptEscape='true' />", 'error', 'txtMinDepositTermValue');
			return false;
		}		
	}
	if(stringHasValue(document.getElementById('txtMinDepositTermValue').value)){
		if(document.getElementById('lstMinDepositTerm').value =='-1'){
			showAlert("<message:message code='minDepositTerm' javaScriptEscape='true' />", "<message:message code='alertMinDepositTerm' javaScriptEscape='true' />", 'error', 'lstMinDepositTerm');
			return false;
		}		
	}
	if(document.getElementById('lstMaxDepositTerm').value !='-1'){
		if(!stringHasValue(document.getElementById('txtMaxDepositTermValue').value)){
			showAlert("<message:message code='maxDepositAmount' javaScriptEscape='true' />", "<message:message code='alertMaxDepositTermValue' javaScriptEscape='true' />", 'error', 'txtMaxDepositTermValue');
			return false;
		}		
	}
	if(stringHasValue(document.getElementById('txtMaxDepositTermValue').value)){
		if(document.getElementById('lstMaxDepositTerm').value =='-1'){
			showAlert("<message:message code='maxDepositTerm' javaScriptEscape='true' />", "<message:message code='alertMaxDepositTerm' javaScriptEscape='true' />", 'error', 'lstMaxDepositTerm');
			return false;
		}		
	}	
	if(document.getElementById('lstForwardBackwardKey').value =='-1'){
		showAlert("<message:message code='forwardBackwardKey' javaScriptEscape='true' />", "<message:message code='alertforwardBackwardKey' javaScriptEscape='true' />", 'error', 'lstForwardBackwardKey');
		return false;
	}
	if(document.getElementById('lstBaseDate').value =='-1'){
		showAlert("<message:message code='baseDate' javaScriptEscape='true' />", "<message:message code='alertbaseDate' javaScriptEscape='true' />", 'error', 'lstBaseDate');
		return false;
	}
	if(document.getElementById('lstInterestPaymentFrequency').value =='-1'){
		showAlert("<message:message code='interestPaymentFrequency' javaScriptEscape='true' />", "<message:message code='alertinterestPaymentFrequency' javaScriptEscape='true' />", 'error', 'lstInterestPaymentFrequency');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtPenaltyChargeId').value)){
		showAlert("<message:message code='penaltyChargeId' javaScriptEscape='true' />", "<message:message code='alertpenaltyChargeId' javaScriptEscape='true' />", 'error', 'txtPenaltyChargeId');
		return false;
	}
	if(document.getElementById('lstDepositProductStatus').value =='-1'){
		document.getElementById('lstDepositProductStatus').value = '0';
		$('#lstDepositProductStatus').trigger("liszt:updated");
	}
	return true;
}
function fnAdd(){
	if(fnValidate()){
		if(document.getElementById('lstDepositProductStatus').value != 0){
			$.msgBox({
			    title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertAdditionofonlyactiverecordisallowed' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstDepositProductStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstDepositProductStatus').focus(); }
			});
			return;
		}
		document.frmDepositProduct.action="addDepositProduct.html";
		fnSubmitForm();
	}
}
function fnModify(){
	if(fnValidate()){
		if(dbStatus == 9 && document.getElementById('lstDepositProductStatus').value == 9){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertCannotmodifyadeletedrecord' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstDepositProductStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstDepositProductStatus').focus(); }
			});			
			return false;
		}
		if(document.getElementById('lstRecordIndicator').value == 3){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertDeletePendingrecordscannotbemodified' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstDepositProductStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstDepositProductStatus').focus(); }
			});
			return false;
		}
		if(document.getElementById('lstDepositProductStatus').value == 9){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertDeleteStatuscannotbesetthroughModifyoption' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstDepositProductStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstDepositProductStatus').focus(); }
			});
			return false;
		}
		if ((!(dbStatus == 0)) && (!(document.getElementById('lstDepositProductStatus').value == 0))){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertModifyallowedonlyforActiveRecord' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstDepositProductStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstDepositProductStatus').focus(); }
			});
			return false;
		}
		if(document.getElementById('lstRecordIndicator').selectedItem && document.getElementById('lstRecordIndicator').value == 2 
				&& document.getElementById('lstDepositProductStatus').selectedItem && (document.getElementById('lstDepositProductStatus').value == 1 
						|| document.getElementById('lstDepositProductStatus').value == 9 || document.getElementById('lstDepositProductStatus').value == 2)){
			document.getElementById('lstDepositProductStatus').focus();
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertOnlyactiverecordisallowedforAddPending' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstDepositProductStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstDepositProductStatus').focus(); }
			});
			return false;
		}
		if(document.getElementById('lstRecordIndicator').selectedItem && document.getElementById('lstRecordIndicator').value == -1 
				&& document.getElementById('lstDepositProductStatus').value != 0){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertAdditionofonlyactiverecordisallowed' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstDepositProductStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstDepositProductStatus').focus(); }
			});
			return false;
		}
		document.frmDepositProduct.action="modifyDepositProduct.html";
		fnSubmitForm();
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
		document.frmDepositProduct.action="deleteDepositProduct.html";
		fnSubmitForm();
	}
}
function fnApprove(){
	if(fnValidate()){
		document.frmDepositProduct.action="approveDepositProduct.html";
		fnSubmitForm();
	}
}
function fnReject(){
	if(fnValidate()){
		document.frmDepositProduct.action="rejectDepositProduct.html";
		fnSubmitForm();
	}
}
function fnSubmitForm(){
	disableKeyFields(false);
	document.frmDepositProduct.method="POST";
	document.frmDepositProduct.submit();
	showProgressBar();
}
function fnSubmitVT(){
	sessionStorage.removeItem("popup");
	var output=document.getElementById('lightcontent').innerHTML;
	sessionStorage.setItem("popup",output);
	document.frmDepositProduct.action="queryDepositProduct.html";
	document.frmDepositProduct.method="POST";
	document.frmDepositProduct.submit();
	showProgressBar();
	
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
function fnProductsLocal(txtProduct, txtProductDesc, title){
	var query = "SELECT PRODUCT, PRODUCT_DESCRIPTION FROM PRODUCT_CODES WHERE PRODUCT_STATUS = 0";
	var productAttribute = document.getElementById(txtProduct).value;
	if(stringHasValue(productAttribute)){
		query =  query+" AND PRODUCT LIKE ___"+productAttribute+"---!";
	}
	query = query + " ORDER BY PRODUCT";
	fnQueryString(txtProduct,'',txtProductDesc, "<message:message code='product'/>", "<message:message code='description'/>", '', title, query, 0);		
}
function fnChargeId(txtChargeId, txtChargeIdDesc, title){
	var query = "SELECT CHARGE_ID, CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE FEES_CONFIG_STATUS = 0";
	var varChargeId = document.getElementById(txtChargeId).value;
	if(stringHasValue(varChargeId)){
		query =  query+" AND CHARGE_ID LIKE ___"+varChargeId+"---!";
	}
	query = query + " ORDER BY CHARGE_ID";
	fnQueryString(txtChargeId,'',txtChargeIdDesc, "<message:message code='interestRateChargeId'/>", "<message:message code='description'/>", '', title, query, 0);		
}
function fnTaxChargeId(txtTaxChargeId, txtTaxChargeIdDesc, title){
	var query = "SELECT CHARGE_ID, CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE FEES_CONFIG_STATUS = 0";
	var varTaxChargeId = document.getElementById(txtTaxChargeId).value;
	if(stringHasValue(varTaxChargeId)){
		query =  query+" AND CHARGE_ID LIKE ___"+varTaxChargeId+"---!";
	}
	query = query + " ORDER BY CHARGE_ID";
	fnQueryString(txtTaxChargeId,'',txtTaxChargeIdDesc, "<message:message code='taxInterestChargeId'/>", "<message:message code='description'/>", '', title, query, 0);		
}
function fnPenaltyChargeId(txtPenaltyChargeId, txtPenaltyChargeIdDesc, title){
	var query = "SELECT CHARGE_ID, CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE FEES_CONFIG_STATUS = 0";
	var varPenaltyChargeId = document.getElementById(txtPenaltyChargeId).value;
	if(stringHasValue(varPenaltyChargeId)){
		query =  query+" AND CHARGE_ID LIKE ___"+varPenaltyChargeId+"---!";
	}
	query = query + " ORDER BY CHARGE_ID";
	fnQueryString(txtPenaltyChargeId,'',txtPenaltyChargeIdDesc, "<message:message code='penaltyChargeId'/>", "<message:message code='description'/>", '', title, query, 0);		
}
</script>
<div id="mainDiv">
<form  action="post" name="frmDepositProduct" id="frmDepositProduct">
<input type="hidden" id="popup" name="popup"/>
<input type="hidden" id="idPreviousActionType" name="previousActionType"/>
<input type="hidden" id="idActionType" value="<%=actionType%>"/>
<input type="hidden" id="txtInterestType" value="<%=vObjMain.getInterestType()%>"/>


<table border="0"  id="tableID" height="100%" width="100%" cellpadding="0" cellspacing="1">
	<tr>
		<td nowrap><message:message code="recordIndicator" /></td>
		<td>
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
		<td id="tdID" nowrap><message:message code="status" /></td>
		<td id="tdID">
				<select  name="depositProductStatus" id="lstDepositProductStatus" style="width:358px;" class='chosen-select'>
				<option value="-1"><message:message code="select" /></option>
				<% for (Ctr = 0; Ctr < arrListDepositProductStatus.size(); Ctr++){
				vObjNumTab = (NumSubTabVb) arrListDepositProductStatus.get(Ctr);
				if (vObjMain.getDepositProductStatus()== vObjNumTab.getNumSubTab()){%>
				<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
				<%}else{%>
				<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
				<%}}%>
				</select>
		</td>	
	</tr>
	<tr>
		<td id="tdID" nowrap><message:message code="country" />&nbsp;<span style="color:red;">*</span></td>
		<td id="tdID">
			<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="country" style="width: 350px; text-transform: uppercase" 
			maxlength="2" id="txtCountry" value="<%=vObjMain.getCountry()%>" onkeyup="return fnEnterOnlyAlpha(event,this);" onkeypress="return fnEnterOnlyAlpha(event,this);" 
			onBlur="fnEnterOnlyAlpha(event, this);">
			<img src="images/nav_screen_23.png" style="cursor: pointer;" class="magimg" onclick="fnCountryLeBook('txtCountry', 'txtLeBook', '', '<message:message code='countryLEBook' />')"/>
			</td>
		
		<td id="tdID" nowrap><message:message code="leBook" />&nbsp;<span style="color:red;">*</span></td>
		<td id="tdID">
			<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="leBook" style="width: 350px;"
			maxlength="2" id="txtLeBook" value="<%=vObjMain.getLeBook()%>" onkeypress="return blockNonNumbers(this, event, false, false);" onblur="blockNonNumbers(this, event, false);">
			<img src="images/nav_screen_23.png" class="magimg" style="cursor: pointer;"  onclick="fnCountryLeBook('txtCountry', 'txtLeBook', '', '<message:message code='countryLEBook' />')"/>
			</td>
		</tr>
	<tr>
		<td id="tdID" nowrap><message:message code="productCode" />&nbsp;<span style="color:red;">*</span></td>
		<td id="tdID">
			<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="productCode" style="width: 350px;text-transform: uppercase;" 
			maxlength="8" id="txtProductCode" value="<%=vObjMain.getProductCode()%>" 
			onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);"  onBlur="fnEnterAlphaNumber(event, this);">
			<img src="images/nav_screen_23.png" class="magimg" style="cursor: pointer;" onclick="fnProductsLocal('txtProductCode','txtProductCodeDesc','<message:message code="productCode" />')"/>
		</td>
		<td id="tdID" nowrap><message:message code="description" /></td>
		<td id="tdID">
			<input class=" x-form-text x-form-field" type="text"  autocomplete="off" readonly="readonly" name="productCodeDesc" style="width: 350px;" 
			maxlength="45" id="txtProductCodeDesc" value="<%=vObjMain.getProductCodeDesc()%>">
		</td>
	</tr>
	<tr>
		<td id="tdID" nowrap><message:message code="currency" />&nbsp;<span style="color:red;">*</span></td>
		<td id="tdID">
			<input class=" x-form-text x-form-field" 
			name="currency" id="txtCurrency" value="<%=vObjMain.getCurrency()%>" 
			maxlength=3 onkeyup="return fnEnterOnlyAlpha(event,this);" onkeypress="return fnEnterOnlyAlpha(event,this);" onBlur="fnEnterOnlyAlpha(event, this);"
			type="text" size="25" autocomplete="off" style="width: 350px;text-transform: uppercase" >
			<img src="images/nav_screen_23.png" class="magimg" style="cursor: pointer;" onclick="fnCurrency('txtCurrency','','<message:message code="currency" />')"/>
		</td>
	</tr>
	<tr>
		<td id="tdID" nowrap><message:message code="interestbasis" /></td>
		<td id="tdID">
				<select  name="interestBasis" id="lstInterestBasis" style="width:358px;" class='chosen-select'>
				<option value="-1"><message:message code="select" /></option>
				<% for (Ctr = 0; Ctr < arrListInterestBasis.size(); Ctr++){
				vObjNumTab = (NumSubTabVb) arrListInterestBasis.get(Ctr);
				if (vObjMain.getInterestBasis()== vObjNumTab.getNumSubTab()){%>
				<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
				<%}else{%>
				<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
				<%}}%>
				</select>
		</td>
		<td id="tdID" nowrap><message:message code="interestType" /></td>
		<td id="tdID">
			<input type="radio" onClick="checkBoxDisableUnit(this);" onChange="checkBoxDisableUnit(this)" name="interestType" id="txtInterestType_yes" <%if("FX".equalsIgnoreCase(vObjMain.getInterestType())){ %>checked="checked" value="FX"<%}%>>
         		<label for="txtInterestType_yes"><span></span><message:message code="fixed" /></label>
         	<input type="radio" onClick="checkBoxDisablePercent(this);" onChange="checkBoxDisablePercent(this)" name="interestType" id="txtInterestType_no" <%if("FL".equalsIgnoreCase(vObjMain.getInterestType())){ %>checked="checked" value="FL"<%}%>>
         		<label for="txtInterestType_no"><span></span><message:message code="float" /></label>
		</td>
	</tr>
	<tr>
		<td id="tdID" nowrap><message:message code="interestRateChargeId" />&nbsp;</td>
		<td id="tdID">
			<input class=" x-form-text x-form-field" 
			name="interestRateChargeId" id="txtInterestRateChargeId" value="<%=vObjMain.getInterestRateChargeId()%>" 
			maxlength=8 onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);"  onBlur="fnEnterAlphaNumber(event, this);"
			type="text" size="25" autocomplete="off" style="width: 350px;text-transform: uppercase" >
			<img src="images/nav_screen_23.png" class="magimg" style="cursor: pointer;" onclick="fnChargeId('txtInterestRateChargeId','txtInterestRateChargeIdDesc','<message:message code="interestRateChargeId" />')"/>
		</td>
		<td id="tdID" nowrap><message:message code="description" /></td>
		<td id="tdID">
			<input class=" x-form-text x-form-field" type="text"  autocomplete="off" readonly="readonly" name="interestRateChargeIdDesc" style="width: 350px;" 
			maxlength="45" id="txtInterestRateChargeIdDesc" value="<%=vObjMain.getInterestRateChargeIdDesc()%>">
		</td>
	</tr>
	<tr>
		<td id="tdID" nowrap><message:message code="taxInterestChargeId" />&nbsp;</td>
		<td id="tdID">
			<input class=" x-form-text x-form-field" 
			name="taxInterestChargeId" id="txtTaxInterestChargeId" value="<%=vObjMain.getTaxInterestChargeId()%>" 
			maxlength=8 onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);"  onBlur="fnEnterAlphaNumber(event, this);"
			type="text" size="25" autocomplete="off" style="width: 350px;text-transform: uppercase" >
			<img src="images/nav_screen_23.png" class="magimg" style="cursor: pointer;" onclick="fnTaxChargeId('txtTaxInterestChargeId','txtTaxInterestChargeIdDesc','<message:message code="taxInterestChargeId" />')"/>
		</td>
		<td id="tdID" nowrap><message:message code="description" /></td>
		<td id="tdID">
			<input class=" x-form-text x-form-field" type="text"  autocomplete="off" readonly="readonly" name="taxInterestChargeIdDesc" style="width: 350px;" 
			maxlength="45" id="txtTaxInterestChargeIdDesc" value="<%=vObjMain.getTaxInterestChargeIdDesc()%>">
		</td>
	</tr>	
	<tr>
		<td id="tdID" nowrap><message:message code="interestSpread" />&nbsp;</td>
		<td id="tdID">
			   <input type="text" style="width: 350px;text-align: right; text-transform: uppercase" autocomplete="off" 
   				size="25"  onfocus="replaceingComma(event);" onKeyPress="return blockNonNumbers(this, event, true, false);replaceingComma(event);" onBlur="extractNumber(this,2,5,false);fnAddComma(this, 5); " onKeyUp="extractNumber(this,2,5,false);addZeroDecimal(this)"
   				maxlength="8" value="<%= vObjMain.getInterestSpread()%>" id="txtInterestSpread" name="interestSpread" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>
		<td id="tdID" nowrap><message:message code="minInterestRate" />&nbsp;</td>
		<td id="tdID">
			<input type="text" style="width:350px;text-align: right; text-transform: uppercase" autocomplete="off" 
   				size="25"  onfocus="replaceingComma(event);" onKeyPress="return blockNonNumbers(this, event, true, false);replaceingComma(event);" onBlur="extractNumber(this,2,5,false);fnAddComma(this, 5); " onKeyUp="extractNumber(this,2,5,false);addZeroDecimal(this)"
   				maxlength="8" value="<%= vObjMain.getMinInterestRate()%>" id="txtMinInterestRate" name="minInterestRate" class=" x-form-text x-form-field">
			</td>
		<td id="tdID" nowrap><message:message code="maxInterestRate" />&nbsp;</td>
		<td id="tdID">
			<input type="text" style="width:350px;text-align: right; text-transform: uppercase" autocomplete="off" 
   				size="25"  onfocus="replaceingComma(event);" onKeyPress="return blockNonNumbers(this, event, true, false);replaceingComma(event);" onBlur="extractNumber(this,2,5,false);fnAddComma(this, 5); " onKeyUp="extractNumber(this,2,5,false);addZeroDecimal(this)"
   				maxlength="8" value="<%= vObjMain.getMaxInterestRate()%>" id="txtMaxInterestRate" name="maxInterestRate" class=" x-form-text x-form-field">
			</td>
	</tr>
	<tr>
		<td id="tdID" nowrap><message:message code="minDepositAmount" />&nbsp;</td>
		<td id="tdID">
			<input type="text" style="width: 350px;text-align: right; text-transform: uppercase" autocomplete="off" 
   				size="25"  onfocus="replaceingComma(event);" onKeyPress="return blockNonNumbers(this, event, true, false);replaceingComma(event);" onBlur="extractNumber(this,18,5,false);fnAddComma(this, 5); " onKeyUp="extractNumber(this,18,5,false);addZeroDecimal(this)"
   				maxlength="24" value="<%= vObjMain.getMinDepositAmount()%>" id="txtMinDepositAmount" name="minDepositAmount" class=" x-form-text x-form-field">
		</td>
		<td id="tdID" nowrap><message:message code="maxDepositAmount" />&nbsp;</td>
		<td id="tdID">
			<input type="text" style="width: 350px;text-align: right; text-transform: uppercase" autocomplete="off" 
   				size="25"  onfocus="replaceingComma(event);" onKeyPress="return blockNonNumbers(this, event, true, false);replaceingComma(event);" onBlur="extractNumber(this,18,5,false);fnAddComma(this, 5); " onKeyUp="extractNumber(this,18,5,false);addZeroDecimal(this)"
   				maxlength="24" value="<%= vObjMain.getMaxDepositAmount()%>" id="txtMaxDepositAmount" name="maxDepositAmount" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>
		<td id="tdID" nowrap><message:message code="minDepositTerm" />&nbsp;</td>
		<td id="tdID">
			 <select  id="lstMinDepositTerm" name="minDepositTerm" style="width:358px;" class='chosen-select'>
               <option selected value="-1" ><message:message code="select" /></option>
 	           <option  value = "D" <%if("D".equalsIgnoreCase(vObjMain.getMinDepositTerm()) && "Clear".equalsIgnoreCase(actionType) != true){ %> selected <%} %> ><message:message code="days" /></option>
		       <option value = "M" <%if("M".equalsIgnoreCase(vObjMain.getMinDepositTerm()) && "Clear".equalsIgnoreCase(actionType) != true){ %> selected <%} %> ><message:message code="months" /></option>
		       <option value = "Y" <%if("Y".equalsIgnoreCase(vObjMain.getMinDepositTerm()) && "Clear".equalsIgnoreCase(actionType) != true){ %> selected <%} %> ><message:message code="years" /></option>				
			 </select>		
		</td>
		<td id="tdID" nowrap><message:message code="minDepositTermValue" />&nbsp;</td>
		<td id="tdID">
			<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="minDepositTermValue" style="width: 350px;text-align: right; text-transform: uppercase" 
			maxlength="3" id="txtMinDepositTermValue" value="<%=vObjMain.getMinDepositTermValue()%>" 
			onkeypress="return blockNonNumbers(this, event, false, false);" onblur="blockNonNumbers(this, event, false);">
		</td>
	</tr>
	<tr>
		<td id="tdID" nowrap><message:message code="maxDepositTerm" />&nbsp;</td>
		<td id="tdID">
			 <select  id="lstMaxDepositTerm" name="maxDepositTerm" style="width:358px;" class='chosen-select'>
               <option selected value="-1" ><message:message code="select" /></option>
 	           <option  value = "D" <%if("D".equalsIgnoreCase(vObjMain.getMaxDepositTerm()) && "Clear".equalsIgnoreCase(actionType) != true){ %> selected <%} %> ><message:message code="days" /></option>
		       <option value = "M" <%if("M".equalsIgnoreCase(vObjMain.getMaxDepositTerm()) && "Clear".equalsIgnoreCase(actionType) != true){ %> selected <%} %> ><message:message code="months" /></option>
		       <option value = "Y" <%if("Y".equalsIgnoreCase(vObjMain.getMaxDepositTerm()) && "Clear".equalsIgnoreCase(actionType) != true){ %> selected <%} %> ><message:message code="years" /></option>				
			 </select>
		</td>
		<td id="tdID" nowrap><message:message code="maxDepositTermValue" />&nbsp;</td>
		<td id="tdID">
			<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="maxDepositTermValue" style="width: 350px;text-align: right; text-transform: uppercase" 
			maxlength="3" id="txtMaxDepositTermValue" value="<%=vObjMain.getMaxDepositTermValue()%>" onkeypress="return blockNonNumbers(this, event, false, false);" onblur="blockNonNumbers(this, event, false);" 
			onBlur="fnEnterOnlyNum(event, this);">
		</td>		
	</tr>
	<tr>	
		<td id="tdID" nowrap><message:message code="forwardBackwardKey" /></td>
		<td id="tdID">
				<select  name="forwardBackwardKey" id="lstForwardBackwardKey" style="width:358px;" class='chosen-select'>
				<option value="-1"><message:message code="select" /></option>
				<% for (Ctr = 0; Ctr < arrListForwardBackwardKey.size(); Ctr++){
				vObjAlphaTab = (AlphaSubTabVb) arrListForwardBackwardKey.get(Ctr);
				if (vObjMain.getForwardBackwardKey().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
				<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}else{%>
				<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}}%>
				</select>
		</td>
		<td id="tdID" nowrap><message:message code="baseDate" /></td>
		<td id="tdID">
				<select  name="baseDate" id="lstBaseDate" style="width:358px;" class='chosen-select'>
				<option value="-1"><message:message code="select" /></option>
				<% for (Ctr = 0; Ctr < arrListBaseDate.size(); Ctr++){
				vObjAlphaTab = (AlphaSubTabVb) arrListBaseDate.get(Ctr);
				if (vObjMain.getBaseDate().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
				<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}else{%>
				<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}}%>
				</select>
		</td>
	</tr>
	<tr>
		<td id="tdID" nowrap><message:message code="interestPaymentFrequency" /></td>
		<td id="tdID">
				<select  name="interestPaymentFrequency" id="lstInterestPaymentFrequency" style="width:358px;" class='chosen-select'>
				<option value="-1"><message:message code="select" /></option>
				<% for (Ctr = 0; Ctr < arrListInterestPaymentFrequency.size(); Ctr++){
				vObjAlphaTab = (AlphaSubTabVb) arrListInterestPaymentFrequency.get(Ctr);
				if (vObjMain.getInterestPaymentFrequency().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
				<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}else{%>
				<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}}%>
				</select>
		</td>
	
		<td id="tdID" nowrap><message:message code="rollOver" /></td>
		<td id="tdID">
			<input class="checkbox" type="checkbox" name="rollOverChk" id="rollOverChk" <%if("Y".equalsIgnoreCase(vObjMain.getRollOver())) {%> checked="true" <%}%>>
		</td>
	</tr>
	<tr>
		<td id="tdID" nowrap><message:message code="partialWithdrawal" />&nbsp;</td>
		<td id="tdID">
			<input class="checkbox" type="checkbox" name="partialWithdrawalChk" id="partialWithdrawalChk" <%if("Y".equalsIgnoreCase(vObjMain.getPartialWithdrawal())) {%> checked="true" <%}%>>
		</td>
		<td id="tdID" nowrap><message:message code="penaltyEarlyClosure" />&nbsp;</td>
		<td id="tdID">
			<input class="checkbox" type="checkbox" name="penaltyEarlyClosureChk" id="penaltyEarlyClosureChk" <%if("Y".equalsIgnoreCase(vObjMain.getPenaltyEarlyClosure())) {%> checked="true" <%}%>>
		</td>	
	</tr>
	<tr>
		<td id="tdID" nowrap><message:message code="penaltyChargeId" />&nbsp;</td>
		<td id="tdID">
			<input class=" x-form-text x-form-field" 
			name="penaltyChargeId" id="txtPenaltyChargeId" value="<%=vObjMain.getPenaltyChargeId()%>" 
			maxlength=8 onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);"  onBlur="fnEnterAlphaNumber(event, this);"
			type="text" size="25" autocomplete="off" style="width: 350px;text-transform: uppercase" >
			<img src="images/nav_screen_23.png" class="magimg" style="cursor: pointer;" onclick="fnPenaltyChargeId('txtPenaltyChargeId','txtPenaltyChargeIdDesc','<message:message code="penaltyChargeId" />')"/>
		</td>
		<td id="tdID" nowrap><message:message code="description" /></td>
		<td id="tdID">
			<input class=" x-form-text x-form-field" type="text"  autocomplete="off" readonly="readonly" name="penaltyChargeIdDesc" style="width: 350px;" 
			maxlength="45" id="txtPenaltyChargeIdDesc" value="<%=vObjMain.getPenaltyChargeIdDesc()%>">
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
				var limit = document.frmDepositProduct.elements.length;
				for (i=0;i<limit;i++) {
					document.frmDepositProduct.elements[i].disabled = true;
				}
			</script>
	<%}}%>
<% if(!"Clear".equalsIgnoreCase(actionType) && ("S".equalsIgnoreCase(strSeverity))){%>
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
    $(function() {
    	  $('#txtMinStartDate').datepick();
    	  $('#txtMaxEndDate').datepick();
   	});
  </script>
		
		
		