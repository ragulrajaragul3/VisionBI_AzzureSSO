<%@page import="com.vision.util.ValidationUtil"%>
<%@include file="taglib_includes.jsp" %>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@include file="MagnifierFunction.jsp"%>
<%@page import="com.vision.wb.CreditCardChargesConfigWb"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.vb.CreditCardChargesConfigVb"%>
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
	CreditCardChargesConfigVb vObjMain = null;
	NumSubTabVb vObjNumTab   = null;
	AlphaSubTabVb vObjAlphaTab = null;
	ArrayList arrListCreditCardChagesStatus = null;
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
			arrListCreditCardChagesStatus = (ArrayList) list.get(0);
			arrListRecordIndicator = (ArrayList) list.get(1);
		}		
	}
	if("Clear".equalsIgnoreCase(actionType)){
		vObjMain = new CreditCardChargesConfigVb();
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
		vObjMain = (CreditCardChargesConfigVb)exceptionCode.getOtherInfo();
		actionType = exceptionCode.getActionType();
	}
	
	if(request.getAttribute("QueryResults") != null){
		List queryList = (ArrayList)request.getAttribute("QueryResults");
		actionType = (String)queryList.get(0);
		exceptionCode = (ExceptionCode)queryList.get(1);
		vObjMain = (CreditCardChargesConfigVb)exceptionCode.getOtherInfo();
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
	document.frmCreditCardChargesConfig.txtCountry.disabled = disableValue;
	document.frmCreditCardChargesConfig.txtLeBook.disabled = disableValue;
	document.frmCreditCardChargesConfig.txtProductCode.disabled = disableValue;
	document.frmCreditCardChargesConfig.txtCurrency.disabled = disableValue;
	document.frmCreditCardChargesConfig.lstRecordIndicator.disabled = disableValue;
	$('#lstRecordIndicator').trigger("liszt:updated");
}
function fnClear(){
	document.frmCreditCardChargesConfig.action="clearCreditCardChargesConfig.html";
	document.frmCreditCardChargesConfig.method="POST";
	document.frmCreditCardChargesConfig.submit();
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
		document.frmCreditCardChargesConfig.action="queryCreditCardChargesConfig.html";
		document.frmCreditCardChargesConfig.method="POST";
		document.frmCreditCardChargesConfig.submit();	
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
		queryString = $("#frmCreditCardChargesConfig").serialize();
	    if(ajx_req1){
		  	ajx_req1.abort();
	   	}
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'queryPopupCreditCardChargesConfig.html?'+queryString,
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
 	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'reviewCreditCardChargesConfig.html?'+queryString,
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
	if(!stringHasValue(document.getElementById('txtStandardJoiningFee').value)){
		showAlert("<message:message code='currency' javaScriptEscape='true' />", "<message:message code='alertstandardJoiningFee' javaScriptEscape='true' />", 'error', 'txtStandardJoiningFee');
		return false;
	}if(!stringHasValue(document.getElementById('txtStandardAnnualFee').value)){
		showAlert("<message:message code='currency' javaScriptEscape='true' />", "<message:message code='alertstandardAnnualFee' javaScriptEscape='true' />", 'error', 'txtStandardAnnualFee');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtStandardAddCardJoiningFee').value)){
		showAlert("<message:message code='currency' javaScriptEscape='true' />", "<message:message code='alertstandardAddCardJoiningFee' javaScriptEscape='true' />", 'error', 'txtStandardAddCardJoiningFee');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtStandardAddCardAnnualFee').value)){
		showAlert("<message:message code='currency' javaScriptEscape='true' />", "<message:message code='alertstandardAddCardAnnualFee' javaScriptEscape='true' />", 'error', 'txtStandardAddCardAnnualFee');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtFinanceCharges').value)){
		showAlert("<message:message code='currency' javaScriptEscape='true' />", "<message:message code='alertfinanceCharges' javaScriptEscape='true' />", 'error', 'txtFinanceCharges');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtCashWithdrawalFee').value)){
		showAlert("<message:message code='currency' javaScriptEscape='true' />", "<message:message code='alertcashWithdrawalFee' javaScriptEscape='true' />", 'error', 'txtCashWithdrawalFee');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtCashPaymentFee').value)){
		showAlert("<message:message code='currency' javaScriptEscape='true' />", "<message:message code='alertcashPaymentFee' javaScriptEscape='true' />", 'error', 'txtCashPaymentFee');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtCardReplacementFee').value)){
		showAlert("<message:message code='currency' javaScriptEscape='true' />", "<message:message code='alertcardReplacementFee' javaScriptEscape='true' />", 'error', 'txtCardReplacementFee');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtDuplicateStatementFee').value)){
		showAlert("<message:message code='currency' javaScriptEscape='true' />", "<message:message code='alertduplicateStatementFee' javaScriptEscape='true' />", 'error', 'txtDuplicateStatementFee');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtEmergencyCardReplacementFee').value)){
		showAlert("<message:message code='currency' javaScriptEscape='true' />", "<message:message code='alertemergencyCardReplacementFee' javaScriptEscape='true' />", 'error', 'txtEmergencyCardReplacementFee');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtLatePaymentFee').value)){
		showAlert("<message:message code='currency' javaScriptEscape='true' />", "<message:message code='alertlatePaymentFee' javaScriptEscape='true' />", 'error', 'txtLatePaymentFee');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtOverLimitPenalityFee').value)){
		showAlert("<message:message code='currency' javaScriptEscape='true' />", "<message:message code='alertoverLimitPenalityFee' javaScriptEscape='true' />", 'error', 'txtOverLimitPenalityFee');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtChargeSlipRetrievalFee').value)){
		showAlert("<message:message code='currency' javaScriptEscape='true' />", "<message:message code='alertchargeSlipRetrievalFee' javaScriptEscape='true' />", 'error', 'txtChargeSlipRetrievalFee');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtChequeReturnFee').value)){
		showAlert("<message:message code='currency' javaScriptEscape='true' />", "<message:message code='alertchequeReturnFee' javaScriptEscape='true' />", 'error', 'txtChequeReturnFee');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtForeignCurrencyTransFee').value)){
		showAlert("<message:message code='currency' javaScriptEscape='true' />", "<message:message code='alertforeignCurrencyTransFee' javaScriptEscape='true' />", 'error', 'txtForeignCurrencyTransFee');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtMobileAlertTransFee').value)){
		showAlert("<message:message code='currency' javaScriptEscape='true' />", "<message:message code='alertmobileAlertTransFee' javaScriptEscape='true' />", 'error', 'txtMobileAlertTransFee');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtHotlistingChargesFee').value)){
		showAlert("<message:message code='currency' javaScriptEscape='true' />", "<message:message code='alerthotlistingChargesFee' javaScriptEscape='true' />", 'error', 'txtHotlistingChargesFee');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtBalanceEquireChargesFee').value)){
		showAlert("<message:message code='currency' javaScriptEscape='true' />", "<message:message code='alertbalanceEquireChargesFee' javaScriptEscape='true' />", 'error', 'txtBalanceEquireChargesFee');
		return false;
	}
	if(document.getElementById('lstCreditCardChagesStatus').value =='-1'){
		document.getElementById('lstCreditCardChagesStatus').value = '0';
		$('#lstCreditCardChagesStatus').trigger("liszt:updated");
	}
	return true;
}
function fnAdd(){
	if(fnValidate()){
		if(document.getElementById('lstCreditCardChagesStatus').value != 0){
			$.msgBox({
			    title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertAdditionofonlyactiverecordisallowed' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstCreditCardChagesStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstCreditCardChagesStatus').focus(); }
			});
			return;
		}
		document.frmCreditCardChargesConfig.action="addCreditCardChargesConfig.html";
		fnSubmitForm();
	}
}
function fnModify(){
	if(fnValidate()){
		if(dbStatus == 9 && document.getElementById('lstCreditCardChagesStatus').value == 9){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertCannotmodifyadeletedrecord' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstCreditCardChagesStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstCreditCardChagesStatus').focus(); }
			});			
			return false;
		}
		if(document.getElementById('lstRecordIndicator').value == 3){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertDeletePendingrecordscannotbemodified' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstCreditCardChagesStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstCreditCardChagesStatus').focus(); }
			});
			return false;
		}
		if(document.getElementById('lstCreditCardChagesStatus').value == 9){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertDeleteStatuscannotbesetthroughModifyoption' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstCreditCardChagesStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstCreditCardChagesStatus').focus(); }
			});
			return false;
		}
		if ((!(dbStatus == 0)) && (!(document.getElementById('lstCreditCardChagesStatus').value == 0))){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertModifyallowedonlyforActiveRecord' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstCreditCardChagesStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstCreditCardChagesStatus').focus(); }
			});
			return false;
		}
		if(document.getElementById('lstRecordIndicator').selectedItem && document.getElementById('lstRecordIndicator').value == 2 
				&& document.getElementById('lstCreditCardChagesStatus').selectedItem && (document.getElementById('lstCreditCardChagesStatus').value == 1 
						|| document.getElementById('lstCreditCardChagesStatus').value == 9 || document.getElementById('lstCreditCardChagesStatus').value == 2)){
			document.getElementById('lstCreditCardChagesStatus').focus();
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertOnlyactiverecordisallowedforAddPending' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstCreditCardChagesStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstCreditCardChagesStatus').focus(); }
			});
			return false;
		}
		if(document.getElementById('lstRecordIndicator').selectedItem && document.getElementById('lstRecordIndicator').value == -1 
				&& document.getElementById('lstCreditCardChagesStatus').value != 0){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertAdditionofonlyactiverecordisallowed' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstCreditCardChagesStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstCreditCardChagesStatus').focus(); }
			});
			return false;
		}
		document.frmCreditCardChargesConfig.action="modifyCreditCardChargesConfig.html";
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
		document.frmCreditCardChargesConfig.action="deleteCreditCardChargesConfig.html";
		fnSubmitForm();
	}
}
function fnApprove(){
	if(fnValidate()){
		document.frmCreditCardChargesConfig.action="approveCreditCardChargesConfig.html";
		fnSubmitForm();
	}
}
function fnReject(){
	if(fnValidate()){
		document.frmCreditCardChargesConfig.action="rejectCreditCardChargesConfig.html";
		fnSubmitForm();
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
function fnSubmitForm(){
	disableKeyFields(false);
	document.frmCreditCardChargesConfig.method="POST";
	document.frmCreditCardChargesConfig.submit();
	showProgressBar();
}
function fnSubmitVT(){
	sessionStorage.removeItem("popup");
	var output=document.getElementById('lightcontent').innerHTML;
	sessionStorage.setItem("popup",output);
	document.frmCreditCardChargesConfig.action="queryCreditCardChargesConfig.html";
	document.frmCreditCardChargesConfig.method="POST";
	document.frmCreditCardChargesConfig.submit();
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
	query = query + " UNION SELECT PRODUCT_ATTRIBUTE, PRODUCT_ATTR_DESCRIPTION FROM PRODUCT_ATTRIBUTES WHERE PRODUCT_ATTR_STATUS = 0 "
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
</script>
<div id="mainDiv">
<form  action="post" name="frmCreditCardChargesConfig" id="frmCreditCardChargesConfig">
<input type="hidden" id="popup" name="popup"/>
<input type="hidden" id="idPreviousActionType" name="previousActionType"/>
<input type="hidden" id="idActionType" value="<%=actionType%>"/>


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
				<select  name="creditCardChagesStatus" id="lstCreditCardChagesStatus" style="width:358px;" class='chosen-select'>
				<option value="-1"><message:message code="select" /></option>
				<% for (Ctr = 0; Ctr < arrListCreditCardChagesStatus.size(); Ctr++){
				vObjNumTab = (NumSubTabVb) arrListCreditCardChagesStatus.get(Ctr);
				if (vObjMain.getCreditCardChagesStatus()== vObjNumTab.getNumSubTab()){%>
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
		<td colspan="12" id="tdID">
			<hr id="hrcol">
		</td>
	</tr>
	<tr>
		<td id="tdID" nowrap><message:message code="standardJoiningFee" />&nbsp;</td>
		<td id="tdID">
			<input class=" x-form-text x-form-field" 
			name="standardJoiningFee" id="txtStandardJoiningFee" value="<%=vObjMain.getStandardJoiningFee()%>" 
			maxlength=8 onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);"  onBlur="fnEnterAlphaNumber(event, this);"
			type="text" size="25" autocomplete="off" style="width: 350px;text-transform: uppercase" >
			<img src="images/nav_screen_23.png" class="magimg" style="cursor: pointer;" onclick="fnChargeId('txtStandardJoiningFee','txtStandardJoiningFeeDesc','<message:message code="standardJoiningFee" />')"/>
		</td>
		<td id="tdID" nowrap><message:message code="description" /></td>
		<td id="tdID">
			<input class=" x-form-text x-form-field" type="text"  autocomplete="off" readonly="readonly" name="standardJoiningFeeDesc" style="width: 350px;" 
			maxlength="45" id="txtStandardJoiningFeeDesc" value="<%=vObjMain.getStandardJoiningFeeDesc()%>">
		</td>
	</tr>
	<tr>
		<td id="tdID" nowrap><message:message code="standardAnnualFee" />&nbsp;</td>
		<td id="tdID">
			<input class=" x-form-text x-form-field" 
			name="standardAnnualFee" id="txtStandardAnnualFee" value="<%=vObjMain.getStandardAnnualFee()%>" 
			maxlength=8 onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);"  onBlur="fnEnterAlphaNumber(event, this);"
			type="text" size="25" autocomplete="off" style="width: 350px;text-transform: uppercase" >
			<img src="images/nav_screen_23.png" class="magimg" style="cursor: pointer;" onclick="fnChargeId('txtStandardAnnualFee','txtStandardAnnualFeeDesc','<message:message code="standardAnnualFee" />')"/>
		</td>
		<td id="tdID" nowrap><message:message code="description" /></td>
		<td id="tdID">
			<input class=" x-form-text x-form-field" type="text"  autocomplete="off" readonly="readonly" name="standardAnnualFeeDesc" style="width: 350px;" 
			maxlength="45" id="txtStandardAnnualFeeDesc" value="<%=vObjMain.getStandardAnnualFeeDesc()%>">
		</td>
	</tr>
	<tr>
		<td id="tdID" nowrap><message:message code="standardAddCardJoiningFee" />&nbsp;</td>
		<td id="tdID">
			<input class=" x-form-text x-form-field" 
			name="standardAddCardJoiningFee" id="txtStandardAddCardJoiningFee" value="<%=vObjMain.getStandardAddCardJoiningFee()%>" 
			maxlength=8 onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);"  onBlur="fnEnterAlphaNumber(event, this);"
			type="text" size="25" autocomplete="off" style="width: 350px;text-transform: uppercase" >
			<img src="images/nav_screen_23.png" class="magimg" style="cursor: pointer;" onclick="fnChargeId('txtStandardAddCardJoiningFee','txtStandardAddCardJoiningFeeDesc','<message:message code="standardAddCardJoiningFee" />')"/>
		</td>
		<td id="tdID" nowrap><message:message code="description" /></td>
		<td id="tdID">
			<input class=" x-form-text x-form-field" type="text"  autocomplete="off" readonly="readonly" name="standardAddCardJoiningFeeDesc" style="width: 350px;" 
			maxlength="45" id="txtStandardAddCardJoiningFeeDesc" value="<%=vObjMain.getStandardAddCardJoiningFeeDesc()%>">
		</td>
	</tr>
	<tr>
		<td id="tdID" nowrap><message:message code="standardAddCardAnnualFee" />&nbsp;</td>
		<td id="tdID">
			<input class=" x-form-text x-form-field" 
			name="standardAddCardAnnualFee" id="txtStandardAddCardAnnualFee" value="<%=vObjMain.getStandardAddCardAnnualFee()%>" 
			maxlength=8 onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);"  onBlur="fnEnterAlphaNumber(event, this);"
			type="text" size="25" autocomplete="off" style="width: 350px;text-transform: uppercase" >
			<img src="images/nav_screen_23.png" class="magimg" style="cursor: pointer;" onclick="fnChargeId('txtStandardAddCardAnnualFee','txtStandardAddCardAnnualFeeDesc','<message:message code="standardAddCardAnnualFee" />')"/>
		</td>
		<td id="tdID" nowrap><message:message code="description" /></td>
		<td id="tdID">
			<input class=" x-form-text x-form-field" type="text"  autocomplete="off" readonly="readonly" name="standardAddCardAnnualFeeDesc" style="width: 350px;" 
			maxlength="45" id="txtStandardAddCardAnnualFeeDesc" value="<%=vObjMain.getStandardAddCardAnnualFeeDesc()%>">
		</td>
	</tr>
	<tr>
		<td id="tdID" nowrap><message:message code="financeCharges" />&nbsp;</td>
		<td id="tdID">
			<input class=" x-form-text x-form-field" 
			name="financeCharges" id="txtFinanceCharges" value="<%=vObjMain.getFinanceCharges()%>" 
			maxlength=8 onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);"  onBlur="fnEnterAlphaNumber(event, this);"
			type="text" size="25" autocomplete="off" style="width: 350px;text-transform: uppercase" >
			<img src="images/nav_screen_23.png" class="magimg" style="cursor: pointer;" onclick="fnChargeId('txtFinanceCharges','txtFinanceChargesDesc','<message:message code="financeCharges" />')"/>
		</td>
		<td id="tdID" nowrap><message:message code="description" /></td>
		<td id="tdID">
			<input class=" x-form-text x-form-field" type="text"  autocomplete="off" readonly="readonly" name="financeChargesDesc" style="width: 350px;" 
			maxlength="45" id="txtFinanceChargesDesc" value="<%=vObjMain.getFinanceChargesDesc()%>">
		</td>
	</tr>
	<tr>
		<td id="tdID" nowrap><message:message code="cashWithdrawalFee" />&nbsp;</td>
		<td id="tdID">
			<input class=" x-form-text x-form-field" 
			name="cashWithdrawalFee" id="txtCashWithdrawalFee" value="<%=vObjMain.getCashWithdrawalFee()%>" 
			maxlength=8 onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);"  onBlur="fnEnterAlphaNumber(event, this);"
			type="text" size="25" autocomplete="off" style="width: 350px;text-transform: uppercase" >
			<img src="images/nav_screen_23.png" class="magimg" style="cursor: pointer;" onclick="fnChargeId('txtCashWithdrawalFee','txtCashWithdrawalFeeDesc','<message:message code="cashWithdrawalFee" />')"/>
		</td>
		<td id="tdID" nowrap><message:message code="description" /></td>
		<td id="tdID">
			<input class=" x-form-text x-form-field" type="text"  autocomplete="off" readonly="readonly" name="cashWithdrawalFeeDesc" style="width: 350px;" 
			maxlength="45" id="txtCashWithdrawalFeeDesc" value="<%=vObjMain.getCashWithdrawalFeeDesc()%>">
		</td>
	</tr>
	<tr>
		<td id="tdID" nowrap><message:message code="cashPaymentFee" />&nbsp;</td>
		<td id="tdID">
			<input class=" x-form-text x-form-field" 
			name="cashPaymentFee" id="txtCashPaymentFee" value="<%=vObjMain.getCashPaymentFee()%>" 
			maxlength=8 onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);"  onBlur="fnEnterAlphaNumber(event, this);"
			type="text" size="25" autocomplete="off" style="width: 350px;text-transform: uppercase" >
			<img src="images/nav_screen_23.png" class="magimg" style="cursor: pointer;" onclick="fnChargeId('txtCashPaymentFee','txtCashPaymentFeeDesc','<message:message code="cashPaymentFee" />')"/>
		</td>
		<td id="tdID" nowrap><message:message code="description" /></td>
		<td id="tdID">
			<input class=" x-form-text x-form-field" type="text"  autocomplete="off" readonly="readonly" name="cashPaymentFeeDesc" style="width: 350px;" 
			maxlength="45" id="txtCashPaymentFeeDesc" value="<%=vObjMain.getCashPaymentFeeDesc()%>">
		</td>
	</tr>
	<tr>
		<td id="tdID" nowrap><message:message code="cardReplacementFee" />&nbsp;</td>
		<td id="tdID">
			<input class=" x-form-text x-form-field" 
			name="cardReplacementFee" id="txtCardReplacementFee" value="<%=vObjMain.getCardReplacementFee()%>" 
			maxlength=8 onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);"  onBlur="fnEnterAlphaNumber(event, this);"
			type="text" size="25" autocomplete="off" style="width: 350px;text-transform: uppercase" >
			<img src="images/nav_screen_23.png" class="magimg" style="cursor: pointer;" onclick="fnChargeId('txtCardReplacementFee','txtCardReplacementFeeDesc','<message:message code="cardReplacementFee" />')"/>
		</td>
		<td id="tdID" nowrap><message:message code="description" /></td>
		<td id="tdID">
			<input class=" x-form-text x-form-field" type="text"  autocomplete="off" readonly="readonly" name="cardReplacementFeeDesc" style="width: 350px;" 
			maxlength="45" id="txtCardReplacementFeeDesc" value="<%=vObjMain.getCardReplacementFeeDesc()%>">
		</td>
	</tr>
	<tr>
		<td id="tdID" nowrap><message:message code="duplicateStatementFee" />&nbsp;</td>
		<td id="tdID">
			<input class=" x-form-text x-form-field" 
			name="duplicateStatementFee" id="txtDuplicateStatementFee" value="<%=vObjMain.getDuplicateStatementFee()%>" 
			maxlength=8 onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);"  onBlur="fnEnterAlphaNumber(event, this);"
			type="text" size="25" autocomplete="off" style="width: 350px;text-transform: uppercase" >
			<img src="images/nav_screen_23.png" class="magimg" style="cursor: pointer;" onclick="fnChargeId('txtDuplicateStatementFee','txtDuplicateStatementFeeDesc','<message:message code="duplicateStatementFee" />')"/>
		</td>
		<td id="tdID" nowrap><message:message code="description" /></td>
		<td id="tdID">
			<input class=" x-form-text x-form-field" type="text"  autocomplete="off" readonly="readonly" name="duplicateStatementFeeDesc" style="width: 350px;" 
			maxlength="45" id="txtDuplicateStatementFeeDesc" value="<%=vObjMain.getDuplicateStatementFeeDesc()%>">
		</td>
	</tr>
	<tr>
		<td id="tdID" nowrap><message:message code="emergencyCardReplacementFee" />&nbsp;</td>
		<td id="tdID">
			<input class=" x-form-text x-form-field" 
			name="emergencyCardReplacementFee" id="txtEmergencyCardReplacementFee" value="<%=vObjMain.getEmergencyCardReplacementFee()%>" 
			maxlength=8 onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);"  onBlur="fnEnterAlphaNumber(event, this);"
			type="text" size="25" autocomplete="off" style="width: 350px;text-transform: uppercase" >
			<img src="images/nav_screen_23.png" class="magimg" style="cursor: pointer;" onclick="fnChargeId('txtEmergencyCardReplacementFee','txtEmergencyCardReplacementFeeDesc','<message:message code="emergencyCardReplacementFee" />')"/>
		</td>
		<td id="tdID" nowrap><message:message code="description" /></td>
		<td id="tdID">
			<input class=" x-form-text x-form-field" type="text"  autocomplete="off" readonly="readonly" name="emergencyCardReplacementFeeDesc" style="width: 350px;" 
			maxlength="45" id="txtEmergencyCardReplacementFeeDesc" value="<%=vObjMain.getEmergencyCardReplacementFeeDesc()%>">
		</td>
	</tr>
	<tr>
		<td id="tdID" nowrap><message:message code="latePaymentFee" />&nbsp;</td>
		<td id="tdID">
			<input class=" x-form-text x-form-field" 
			name="latePaymentFee" id="txtLatePaymentFee" value="<%=vObjMain.getLatePaymentFee()%>" 
			maxlength=8 onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);"  onBlur="fnEnterAlphaNumber(event, this);"
			type="text" size="25" autocomplete="off" style="width: 350px;text-transform: uppercase" >
			<img src="images/nav_screen_23.png" class="magimg" style="cursor: pointer;" onclick="fnChargeId('txtLatePaymentFee','txtLatePaymentFeeDesc','<message:message code="latePaymentFee" />')"/>
		</td>
		<td id="tdID" nowrap><message:message code="description" /></td>
		<td id="tdID">
			<input class=" x-form-text x-form-field" type="text"  autocomplete="off" readonly="readonly" name="latePaymentFeeDesc" style="width: 350px;" 
			maxlength="45" id="txtLatePaymentFeeDesc" value="<%=vObjMain.getLatePaymentFeeDesc()%>">
		</td>
	</tr>
	<tr>
		<td id="tdID" nowrap><message:message code="overLimitPenalityFee" />&nbsp;</td>
		<td id="tdID">
			<input class=" x-form-text x-form-field" 
			name="overLimitPenalityFee" id="txtOverLimitPenalityFee" value="<%=vObjMain.getOverLimitPenalityFee()%>" 
			maxlength=8 onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);"  onBlur="fnEnterAlphaNumber(event, this);"
			type="text" size="25" autocomplete="off" style="width: 350px;text-transform: uppercase" >
			<img src="images/nav_screen_23.png" class="magimg" style="cursor: pointer;" onclick="fnChargeId('txtOverLimitPenalityFee','txtOverLimitPenalityFeeDesc','<message:message code="overLimitPenalityFee" />')"/>
		</td>
		<td id="tdID" nowrap><message:message code="description" /></td>
		<td id="tdID">
			<input class=" x-form-text x-form-field" type="text"  autocomplete="off" readonly="readonly" name="overLimitPenalityFeeDesc" style="width: 350px;" 
			maxlength="45" id="txtOverLimitPenalityFeeDesc" value="<%=vObjMain.getOverLimitPenalityFeeDesc()%>">
		</td>
	</tr>
	<tr>
		<td id="tdID" nowrap><message:message code="chargeSlipRetrievalFee" />&nbsp;</td>
		<td id="tdID">
			<input class=" x-form-text x-form-field" 
			name="chargeSlipRetrievalFee" id="txtChargeSlipRetrievalFee" value="<%=vObjMain.getChargeSlipRetrievalFee()%>" 
			maxlength=8 onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);"  onBlur="fnEnterAlphaNumber(event, this);"
			type="text" size="25" autocomplete="off" style="width: 350px;text-transform: uppercase" >
			<img src="images/nav_screen_23.png" class="magimg" style="cursor: pointer;" onclick="fnChargeId('txtChargeSlipRetrievalFee','txtChargeSlipRetrievalFeeDesc','<message:message code="chargeSlipRetrievalFee" />')"/>
		</td>
		<td id="tdID" nowrap><message:message code="description" /></td>
		<td id="tdID">
			<input class=" x-form-text x-form-field" type="text"  autocomplete="off" readonly="readonly" name="chargeSlipRetrievalFeeDesc" style="width: 350px;" 
			maxlength="45" id="txtChargeSlipRetrievalFeeDesc" value="<%=vObjMain.getChargeSlipRetrievalFeeDesc()%>">
		</td>
	</tr>
	<tr>
		<td id="tdID" nowrap><message:message code="chequeReturnFee" />&nbsp;</td>
		<td id="tdID">
			<input class=" x-form-text x-form-field" 
			name="chequeReturnFee" id="txtChequeReturnFee" value="<%=vObjMain.getChequeReturnFee()%>" 
			maxlength=8 onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);"  onBlur="fnEnterAlphaNumber(event, this);"
			type="text" size="25" autocomplete="off" style="width: 350px;text-transform: uppercase" >
			<img src="images/nav_screen_23.png" class="magimg" style="cursor: pointer;" onclick="fnChargeId('txtChequeReturnFee','txtChequeReturnFeeDesc','<message:message code="chequeReturnFee" />')"/>
		</td>
		<td id="tdID" nowrap><message:message code="description" /></td>
		<td id="tdID">
			<input class=" x-form-text x-form-field" type="text"  autocomplete="off" readonly="readonly" name="chequeReturnFeeDesc" style="width: 350px;" 
			maxlength="45" id="txtChequeReturnFeeDesc" value="<%=vObjMain.getChequeReturnFeeDesc()%>">
		</td>
	</tr>
	<tr>
		<td id="tdID" nowrap><message:message code="foreignCurrencyTransFee" />&nbsp;</td>
		<td id="tdID">
			<input class=" x-form-text x-form-field" 
			name="foreignCurrencyTransFee" id="txtForeignCurrencyTransFee" value="<%=vObjMain.getForeignCurrencyTransFee()%>" 
			maxlength=8 onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);"  onBlur="fnEnterAlphaNumber(event, this);"
			type="text" size="25" autocomplete="off" style="width: 350px;text-transform: uppercase" >
			<img src="images/nav_screen_23.png" class="magimg" style="cursor: pointer;" onclick="fnChargeId('txtForeignCurrencyTransFee','txtForeignCurrencyTransFeeDesc','<message:message code="foreignCurrencyTransFee" />')"/>
		</td>
		<td id="tdID" nowrap><message:message code="description" /></td>
		<td id="tdID">
			<input class=" x-form-text x-form-field" type="text"  autocomplete="off" readonly="readonly" name="foreignCurrencyTransFeeDesc" style="width: 350px;" 
			maxlength="45" id="txtForeignCurrencyTransFeeDesc" value="<%=vObjMain.getForeignCurrencyTransFeeDesc()%>">
		</td>
	</tr>
	<tr>
		<td id="tdID" nowrap><message:message code="mobileAlertTransFee" />&nbsp;</td>
		<td id="tdID">
			<input class=" x-form-text x-form-field" 
			name="mobileAlertTransFee" id="txtMobileAlertTransFee" value="<%=vObjMain.getMobileAlertTransFee()%>" 
			maxlength=8 onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);"  onBlur="fnEnterAlphaNumber(event, this);"
			type="text" size="25" autocomplete="off" style="width: 350px;text-transform: uppercase" >
			<img src="images/nav_screen_23.png" class="magimg" style="cursor: pointer;" onclick="fnChargeId('txtMobileAlertTransFee','txtMobileAlertTransFeeDesc','<message:message code="mobileAlertTransFee" />')"/>
		</td>
		<td id="tdID" nowrap><message:message code="description" /></td>
		<td id="tdID">
			<input class=" x-form-text x-form-field" type="text"  autocomplete="off" readonly="readonly" name="mobileAlertTransFeeDesc" style="width: 350px;" 
			maxlength="45" id="txtMobileAlertTransFeeDesc" value="<%=vObjMain.getMobileAlertTransFeeDesc()%>">
		</td>
	</tr>
	<tr>
		<td id="tdID" nowrap><message:message code="hotlistingChargesFee" />&nbsp;</td>
		<td id="tdID">
			<input class=" x-form-text x-form-field" 
			name="hotlistingChargesFee" id="txtHotlistingChargesFee" value="<%=vObjMain.getHotlistingChargesFee()%>" 
			maxlength=8 onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);"  onBlur="fnEnterAlphaNumber(event, this);"
			type="text" size="25" autocomplete="off" style="width: 350px;text-transform: uppercase" >
			<img src="images/nav_screen_23.png" class="magimg" style="cursor: pointer;" onclick="fnChargeId('txtHotlistingChargesFee','txtHotlistingChargesFeeDesc','<message:message code="hotlistingChargesFee" />')"/>
		</td>
		<td id="tdID" nowrap><message:message code="description" /></td>
		<td id="tdID">
			<input class=" x-form-text x-form-field" type="text"  autocomplete="off" readonly="readonly" name="hotlistingChargesFeeDesc" style="width: 350px;" 
			maxlength="45" id="txtHotlistingChargesFeeDesc" value="<%=vObjMain.getHotlistingChargesFeeDesc()%>">
		</td>
	</tr>
	<tr>
		<td id="tdID" nowrap><message:message code="balanceEquireChargesFee" />&nbsp;</td>
		<td id="tdID">
			<input class=" x-form-text x-form-field" 
			name="balanceEquireChargesFee" id="txtBalanceEquireChargesFee" value="<%=vObjMain.getBalanceEquireChargesFee()%>" 
			maxlength=8 onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);"  onBlur="fnEnterAlphaNumber(event, this);"
			type="text" size="25" autocomplete="off" style="width: 350px;text-transform: uppercase" >
			<img src="images/nav_screen_23.png" class="magimg" style="cursor: pointer;" onclick="fnChargeId('txtBalanceEquireChargesFee','txtBalanceEquireChargesFeeDesc','<message:message code="balanceEquireChargesFee" />')"/>
		</td>
		<td id="tdID" nowrap><message:message code="description" /></td>
		<td id="tdID">
			<input class=" x-form-text x-form-field" type="text"  autocomplete="off" readonly="readonly" name="balanceEquireChargesFeeDesc" style="width: 350px;" 
			maxlength="45" id="txtBalanceEquireChargesFeeDesc" value="<%=vObjMain.getBalanceEquireChargesFeeDesc()%>">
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
				var limit = document.frmCreditCardChargesConfig.elements.length;
				for (i=0;i<limit;i++) {
					document.frmCreditCardChargesConfig.elements[i].disabled = true;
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
			
		
		