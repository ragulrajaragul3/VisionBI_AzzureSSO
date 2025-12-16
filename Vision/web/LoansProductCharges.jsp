<%@page import="com.vision.util.ValidationUtil"%>
<%@include file="taglib_includes.jsp" %>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@include file="MagnifierFunction.jsp"%>
<%@page import="com.vision.wb.LoansProductChargesWb"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.vb.LoansProductChargesVb"%>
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
	LoansProductChargesVb vObjMain = null;
	NumSubTabVb vObjNumTab   = null;
	AlphaSubTabVb vObjAlphaTab = null;
	ArrayList arrListInterestBasis = null;
	ArrayList arrListLoansProductChargesStatus = null;
	ArrayList arrListRecordIndicator = null;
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
			arrListLoansProductChargesStatus = (ArrayList) list.get(0);
			arrListRecordIndicator = (ArrayList) list.get(1);
			arrListInterestBasis = (ArrayList) list.get(2);
		}		
	}
	if("Clear".equalsIgnoreCase(actionType)){
		vObjMain = new LoansProductChargesVb();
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
		vObjMain = (LoansProductChargesVb)exceptionCode.getOtherInfo();
		actionType = exceptionCode.getActionType();
	}
	if(request.getAttribute("QueryResults") != null){
		List queryList = (ArrayList)request.getAttribute("QueryResults");
		actionType = (String)queryList.get(0);
		exceptionCode = (ExceptionCode)queryList.get(1);
		vObjMain = (LoansProductChargesVb)exceptionCode.getOtherInfo();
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
	document.frmLoansProductCharges.txtCountry.disabled = disableValue;
	document.frmLoansProductCharges.txtLeBook.disabled = disableValue;
	document.frmLoansProductCharges.txtProductCode.disabled = disableValue;
	document.frmLoansProductCharges.txtCurrency.disabled = disableValue;
	document.frmLoansProductCharges.lstRecordIndicator.disabled = disableValue;
	$('#lstRecordIndicator').trigger("liszt:updated");
}
function fnClear(){
	document.frmLoansProductCharges.action="clearLoansProductCharges.html";
	document.frmLoansProductCharges.method="POST";
	document.frmLoansProductCharges.submit();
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
		document.frmLoansProductCharges.action="queryLoansProductCharges.html";
		document.frmLoansProductCharges.method="POST";
		document.frmLoansProductCharges.submit();	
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
		queryString = $("#frmLoansProductCharges").serialize();
	    if(ajx_req1){
		  	ajx_req1.abort();
	   	}
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'queryPopupLoansProductCharges.html?'+queryString,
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
 	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'reviewLoansProductCharges.html?'+queryString,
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
	if(document.getElementById('lstOutstandingBalanceType').value =='-1'){
		showAlert("<message:message code='outstandingBalanceType' javaScriptEscape='true' />", "<message:message code='alertOutstandingBalanceType' javaScriptEscape='true' />", 'error', 'lstOutstandingBalanceType');
		return false;
	}
	if(document.getElementById('lstInterestBasis').value =='-1'){
		showAlert("<message:message code='interestBasis' javaScriptEscape='true' />", "<message:message code='alertInterestBasis' javaScriptEscape='true' />", 'error', 'lstInterestBasis');
		return false;
	}
	if(document.getElementById('lstInterestType').value =='-1'){
		showAlert("<message:message code='interestType' javaScriptEscape='true' />", "<message:message code='interestType' javaScriptEscape='true' />", 'error', 'lstInterestType');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtTaxOnInterest').value)){
		showAlert("<message:message code='taxInterestRate' javaScriptEscape='true' />", "<message:message code='alertTaxInterestRate' javaScriptEscape='true' />", 'error', 'txtTaxOnInterest');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtFlRateOfInterest').value)){
		showAlert("<message:message code='rateOfInterestFloat' javaScriptEscape='true' />", "<message:message code='alertRateOfInterestFloat' javaScriptEscape='true' />", 'error', 'txtFlRateOfInterest');
		return false;
	}	
	if(!stringHasValue(document.getElementById('txtFxRateOfInterest').value)){
		showAlert("<message:message code='rateOfInterestFixed' javaScriptEscape='true' />", "<message:message code='alertRateOfInterestFixed' javaScriptEscape='true' />", 'error', 'txtFxRateOfInterest');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtLoanProcessingFee').value)){
		showAlert("<message:message code='loanProcessingFees' javaScriptEscape='true' />", "<message:message code='alertLoanProcessingFees' javaScriptEscape='true' />", 'error', 'txtLoanProcessingFee');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtChequeReturnCharges').value)){
		showAlert("<message:message code='chequeReturnCharges' javaScriptEscape='true' />", "<message:message code='alertChequeReturnCharges' javaScriptEscape='true' />", 'error', 'txtChequeReturnCharges');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtChequeReturnCharges').value)){
		showAlert("<message:message code='chequeReturnCharges' javaScriptEscape='true' />", "<message:message code='alertChequeReturnCharges' javaScriptEscape='true' />", 'error', 'txtChequeReturnCharges');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtLateRePaymentPenaltyFees').value)){
		showAlert("<message:message code='lateRepaymentPenalityFees' javaScriptEscape='true' />", "<message:message code='alertLateRepaymentPenalityFees' javaScriptEscape='true' />", 'error', 'txtLateRePaymentPenaltyFees');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtPermChargeFloatRateLoan').value)){
		showAlert("<message:message code='prepaymentChargesforFloatingRateLoan' javaScriptEscape='true' />", "<message:message code='alertPrepaymentChargesforFloatingRateLoan' javaScriptEscape='true' />", 'error', 'txtPermChargeFloatRateLoan');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtPermChargeFixedRateLoan').value)){
		showAlert("<message:message code='prepaymentChargesforFixedRateLoan' javaScriptEscape='true' />", "<message:message code='alertOrepaymentChargesforFixedRateLoan' javaScriptEscape='true' />", 'error', 'txtPermChargeFixedRateLoan');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtLoanCancellationCharge').value)){
		showAlert("<message:message code='loanCancellationReBooking' javaScriptEscape='true' />", "<message:message code='alertLoanCancellationReBooking' javaScriptEscape='true' />", 'error', 'txtLoanCancellationCharge');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtForceClosureCharge').value)){
		showAlert("<message:message code='foreclosureCharges' javaScriptEscape='true' />", "<message:message code='alertForeclosureCharges' javaScriptEscape='true' />", 'error', 'txtForceClosureCharge');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtChequeSwapFee').value)){
		showAlert("<message:message code='chequeInstrumentSwapFees' javaScriptEscape='true' />", "<message:message code='alertChequeInstrumentSwapFees' javaScriptEscape='true' />", 'error', 'txtChequeSwapFee');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtDupStatementFees').value)){
		showAlert("<message:message code='duplicateStatementFees' javaScriptEscape='true' />", "<message:message code='alertDuplicateStatementFees' javaScriptEscape='true' />", 'error', 'txtDupStatementFees');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtDupInterestCertificateFees').value)){
		showAlert("<message:message code='duplicateInterstestCertificateFees' javaScriptEscape='true' />", "<message:message code='alertDuplicateInterstestCertificateFees' javaScriptEscape='true' />", 'error', 'txtDupInterestCertificateFees');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtDupAmortizeScheduleFees').value)){
		showAlert("<message:message code='duplicateAmortizationScheduleFees' javaScriptEscape='true' />", "<message:message code='alertDuplicateAmortizationScheduleFees' javaScriptEscape='true' />", 'error', 'txtDupAmortizeScheduleFees');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtDocumentissuanceFees').value)){
		showAlert("<message:message code='photocopyofTitledocumentsIssuanceFees' javaScriptEscape='true' />", "<message:message code='alertPhotocopyofTitledocumentsIssuanceFees' javaScriptEscape='true' />", 'error', 'txtDocumentissuanceFees');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtCustReqDocumentFees').value)){
		showAlert("<message:message code='customerRequestforCopiesofdocumentsFees' javaScriptEscape='true' />", "<message:message code='alertCustomerRequestforCopiesofdocumentsFees' javaScriptEscape='true' />", 'error', 'txtCustReqDocumentFees');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtNoDueCerificate').value)){
		showAlert("<message:message code='noDueCertificate' javaScriptEscape='true' />", "<message:message code='alertNoDueCertificate' javaScriptEscape='true' />", 'error', 'txtNoDueCerificate');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtIssuanceOfCreditRep').value)){
		showAlert("<message:message code='issuanceofCreditReport' javaScriptEscape='true' />", "<message:message code='alertIssuanceofCreditReport' javaScriptEscape='true' />", 'error', 'txtIssuanceOfCreditRep');
		return false;
	}
	if(document.getElementById('lstLoansProductChargesStatus').value =='-1'){
		document.getElementById('lstLoansProductChargesStatus').value = '0';
		$('#lstLoansProductChargesStatus').trigger("liszt:updated");
	}
	return true;
}
function fnAdd(){
	if(fnValidate()){
		if(document.getElementById('lstLoansProductChargesStatus').value != 0){
			$.msgBox({
			    title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertAdditionofonlyactiverecordisallowed' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstLoansProductChargesStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstLoansProductChargesStatus').focus(); }
			});
			return;
		}
		document.frmLoansProductCharges.action="addLoansProductCharges.html";
		fnSubmitForm();
	}
}
function fnModify(){
	if(fnValidate()){
		if(dbStatus == 9 && document.getElementById('lstLoansProductChargesStatus').value == 9){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertCannotmodifyadeletedrecord' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstLoansProductChargesStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstLoansProductChargesStatus').focus(); }
			});			
			return false;
		}
		if(document.getElementById('lstRecordIndicator').value == 3){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertDeletePendingrecordscannotbemodified' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstLoansProductChargesStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstLoansProductChargesStatus').focus(); }
			});
			return false;
		}
		if(document.getElementById('lstLoansProductChargesStatus').value == 9){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertDeleteStatuscannotbesetthroughModifyoption' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstLoansProductChargesStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstLoansProductChargesStatus').focus(); }
			});
			return false;
		}
		if ((!(dbStatus == 0)) && (!(document.getElementById('lstLoansProductChargesStatus').value == 0))){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertModifyallowedonlyforActiveRecord' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstLoansProductChargesStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstLoansProductChargesStatus').focus(); }
			});
			return false;
		}
		if(document.getElementById('lstRecordIndicator').selectedItem && document.getElementById('lstRecordIndicator').value == 2 
				&& document.getElementById('lstLoansProductChargesStatus').selectedItem && (document.getElementById('lstLoansProductChargesStatus').value == 1 
						|| document.getElementById('lstLoansProductChargesStatus').value == 9 || document.getElementById('lstLoansProductChargesStatus').value == 2)){
			document.getElementById('lstLoansProductChargesStatus').focus();
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertOnlyactiverecordisallowedforAddPending' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstLoansProductChargesStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstLoansProductChargesStatus').focus(); }
			});
			return false;
		}
		if(document.getElementById('lstRecordIndicator').selectedItem && document.getElementById('lstRecordIndicator').value == -1 
				&& document.getElementById('lstLoansProductChargesStatus').value != 0){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertAdditionofonlyactiverecordisallowed' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstLoansProductChargesStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstLoansProductChargesStatus').focus(); }
			});
			return false;
		}
		document.frmLoansProductCharges.action="modifyLoansProductCharges.html";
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
		document.frmLoansProductCharges.action="deleteLoansProductCharges.html";
		fnSubmitForm();
	}
}
function fnApprove(){
	if(fnValidate()){
		document.frmLoansProductCharges.action="approveLoansProductCharges.html";
		fnSubmitForm();
	}
}
function fnReject(){
	if(fnValidate()){
		document.frmLoansProductCharges.action="rejectLoansProductCharges.html";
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
	document.frmLoansProductCharges.method="POST";
	document.frmLoansProductCharges.submit();
	showProgressBar();
}
function fnSubmitVT(){
	sessionStorage.removeItem("popup");
	var output=document.getElementById('lightcontent').innerHTML;
	sessionStorage.setItem("popup",output);
	document.frmLoansProductCharges.action="queryLoansProductCharges.html";
	document.frmLoansProductCharges.method="POST";
	document.frmLoansProductCharges.submit();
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
</script>
<div id="mainDiv">
<form  action="post" name="frmLoansProductCharges" id="frmLoansProductCharges">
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
				<select  name="loanProdChagesStatus" id="lstLoansProductChargesStatus" style="width:358px;" class='chosen-select'>
				<option value="-1"><message:message code="select" /></option>
				<% for (Ctr = 0; Ctr < arrListLoansProductChargesStatus.size(); Ctr++){
				vObjNumTab = (NumSubTabVb) arrListLoansProductChargesStatus.get(Ctr);
				if (vObjMain.getLoanProdChagesStatus()== vObjNumTab.getNumSubTab()){%>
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
		<td id="tdID" nowrap><message:message code="outstandingBalanceType" /></td>
		<td id="tdID">
			 <select  id="lstOutstandingBalanceType" name="outstandingBalanceType" style="width:358px;" class='chosen-select'>
               <option selected value="-1" ><message:message code="select" /></option>
 	           <option  value = "1" <%if(Integer.parseInt(vObjMain.getOutstandingBalanceType()) == 1 && "Clear".equalsIgnoreCase(actionType) != true){ %> selected <%} %> ><message:message code="daily" /></option>
		       <option value = "2" <%if(Integer.parseInt(vObjMain.getOutstandingBalanceType()) == 2 && "Clear".equalsIgnoreCase(actionType) != true){ %> selected <%} %> ><message:message code="monthly" /></option>
			 </select>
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
			 <select  id="lstInterestType" name="interestType" style="width:358px;" class='chosen-select'>
               <option selected value="-1" ><message:message code="select" /></option>
 	           <option  value = "FX" <%if("FX".equalsIgnoreCase(vObjMain.getInterestType()) && "Clear".equalsIgnoreCase(actionType) != true){ %> selected <%} %> ><message:message code="fixed" /></option>
		       <option value = "FL" <%if("FL".equalsIgnoreCase(vObjMain.getInterestType()) && "Clear".equalsIgnoreCase(actionType) != true){ %> selected <%} %> ><message:message code="float" /></option>
		       <option value = "BT" <%if("BT".equalsIgnoreCase(vObjMain.getInterestType()) && "Clear".equalsIgnoreCase(actionType) != true){ %> selected <%} %> ><message:message code="both" /></option>				
			 </select>
		</td>
	</tr>
	<tr>
		<td id="tdID" nowrap><message:message code="taxInterestRate" />&nbsp;</td>
		<td id="tdID">
			<input class=" x-form-text x-form-field" 
			name="taxOnInterest" id="txtTaxOnInterest" value="<%=vObjMain.getTaxOnInterest()%>" 
			maxlength=8 onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);"  onBlur="fnEnterAlphaNumber(event, this);"
			type="text" size="25" autocomplete="off" style="width: 350px;text-transform: uppercase" >
			<img src="images/nav_screen_23.png" class="magimg" style="cursor: pointer;" onclick="fnChargeId('txtTaxOnInterest','txtTaxOnInterestDesc','<message:message code="rateOfInterestFloat" />')"/>
		</td>
		<td id="tdID" nowrap><message:message code="description" /></td>
		<td id="tdID">
			<input class=" x-form-text x-form-field" type="text"  autocomplete="off" readonly="readonly" name="taxOnInterestDesc" style="width: 350px;" 
			maxlength="45" id="txtTaxOnInterestDesc" value="<%=vObjMain.getTaxOnInterestDesc()%>">
		</td>
	</tr>
	<tr>
		<td id="tdID" nowrap><message:message code="rateOfInterestFloat" />&nbsp;</td>
		<td id="tdID">
			<input class=" x-form-text x-form-field" 
			name="flRateOfInterest" id="txtFlRateOfInterest" value="<%=vObjMain.getFlRateOfInterest()%>" 
			maxlength=8 onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);"  onBlur="fnEnterAlphaNumber(event, this);"
			type="text" size="25" autocomplete="off" style="width: 350px;text-transform: uppercase" >
			<img src="images/nav_screen_23.png" class="magimg" style="cursor: pointer;" onclick="fnChargeId('txtFlRateOfInterest','txtFlRateOfInterestDesc','<message:message code="rateOfInterestFloat" />')"/>
		</td>
		<td id="tdID" nowrap><message:message code="description" /></td>
		<td id="tdID">
			<input class=" x-form-text x-form-field" type="text"  autocomplete="off" readonly="readonly" name="flRateOfInterestDesc" style="width: 350px;" 
			maxlength="45" id="txtFlRateOfInterestDesc" value="<%=vObjMain.getFlRateOfInterestDesc()%>">
		</td>
	</tr>	
	<tr>
		<td id="tdID" nowrap><message:message code="rateOfInterestFixed" />&nbsp;</td>
		<td id="tdID">
			<input class=" x-form-text x-form-field" 
			name="fxRateOfInterest" id="txtFxRateOfInterest" value="<%=vObjMain.getFxRateOfInterest()%>" 
			maxlength=8 onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);"  onBlur="fnEnterAlphaNumber(event, this);"
			type="text" size="25" autocomplete="off" style="width: 350px;text-transform: uppercase" >
			<img src="images/nav_screen_23.png" class="magimg" style="cursor: pointer;" onclick="fnChargeId('txtFxRateOfInterest','txtFxRateOfInterestDesc','<message:message code="rateOfInterestFixed" />')"/>
		</td>
		<td id="tdID" nowrap><message:message code="description" /></td>
		<td id="tdID">
			<input class=" x-form-text x-form-field" type="text"  autocomplete="off" readonly="readonly" name="fxRateOfInterestDesc" style="width: 350px;" 
			maxlength="45" id="txtFxRateOfInterestDesc" value="<%=vObjMain.getFxRateOfInterestDesc()%>">
		</td>
	</tr>
	<tr>
		<td id="tdID" nowrap><message:message code="loanProcessingFees" />&nbsp;</td>
		<td id="tdID">
			<input class=" x-form-text x-form-field" 
			name="loanProcessingFee" id="txtLoanProcessingFee" value="<%=vObjMain.getLoanProcessingFee()%>" 
			maxlength=8 onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);"  onBlur="fnEnterAlphaNumber(event, this);"
			type="text" size="25" autocomplete="off" style="width: 350px;text-transform: uppercase" >
			<img src="images/nav_screen_23.png" class="magimg" style="cursor: pointer;" onclick="fnChargeId('txtLoanProcessingFee','txtLoanProcessingFeeDesc','<message:message code="loanProcessingFees" />')"/>
		</td>
		<td id="tdID" nowrap><message:message code="description" /></td>
		<td id="tdID">
			<input class=" x-form-text x-form-field" type="text"  autocomplete="off" readonly="readonly" name="standardAddCardJoiningFeeDesc" style="width: 350px;" 
			maxlength="45" id="txtLoanProcessingFeeDesc" value="<%=vObjMain.getLoanProcessingFeeDesc()%>">
		</td>
	</tr>
	<tr>
		<td id="tdID" nowrap><message:message code="chequeReturnCharges" />&nbsp;</td>
		<td id="tdID">
			<input class=" x-form-text x-form-field" 
			name="chequeReturnCharges" id="txtChequeReturnCharges" value="<%=vObjMain.getChequeReturnCharges()%>" 
			maxlength=8 onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);"  onBlur="fnEnterAlphaNumber(event, this);"
			type="text" size="25" autocomplete="off" style="width: 350px;text-transform: uppercase" >
			<img src="images/nav_screen_23.png" class="magimg" style="cursor: pointer;" onclick="fnChargeId('txtChequeReturnCharges','txtChequeReturnChargesDesc','<message:message code="chequeReturnCharges" />')"/>
		</td>
		<td id="tdID" nowrap><message:message code="description" /></td>
		<td id="tdID">
			<input class=" x-form-text x-form-field" type="text"  autocomplete="off" readonly="readonly" name="chequeReturnChargesDesc" style="width: 350px;" 
			maxlength="45" id="txtChequeReturnChargesDesc" value="<%=vObjMain.getChequeReturnChargesDesc()%>">
		</td>
	</tr>
	<tr>
		<td id="tdID" nowrap><message:message code="lateRepaymentPenalityFees" />&nbsp;</td>
		<td id="tdID">
			<input class=" x-form-text x-form-field" 
			name="lateRePaymentPenaltyFees" id="txtLateRePaymentPenaltyFees" value="<%=vObjMain.getLateRePaymentPenaltyFees()%>" 
			maxlength=8 onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);"  onBlur="fnEnterAlphaNumber(event, this);"
			type="text" size="25" autocomplete="off" style="width: 350px;text-transform: uppercase" >
			<img src="images/nav_screen_23.png" class="magimg" style="cursor: pointer;" onclick="fnChargeId('txtLateRePaymentPenaltyFees','txtLateRePaymentPenaltyFeesDesc','<message:message code="lateRepaymentPenalityFees" />')"/>
		</td>
		<td id="tdID" nowrap><message:message code="description" /></td>
		<td id="tdID">
			<input class=" x-form-text x-form-field" type="text"  autocomplete="off" readonly="readonly" name="lateRePaymentPenaltyFeesDesc" style="width: 350px;" 
			maxlength="45" id="txtLateRePaymentPenaltyFeesDesc" value="<%=vObjMain.getLateRePaymentPenaltyFeesDesc()%>">
		</td>
	</tr>
	<tr>
		<td id="tdID" nowrap><message:message code="prepaymentChargesforFloatingRateLoan" />&nbsp;</td>
		<td id="tdID">
			<input class=" x-form-text x-form-field" 
			name="permChargeFloatRateLoan" id="txtPermChargeFloatRateLoan" value="<%=vObjMain.getPermChargeFloatRateLoan()%>" 
			maxlength=8 onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);"  onBlur="fnEnterAlphaNumber(event, this);"
			type="text" size="25" autocomplete="off" style="width: 350px;text-transform: uppercase" >
			<img src="images/nav_screen_23.png" class="magimg" style="cursor: pointer;" onclick="fnChargeId('txtPermChargeFloatRateLoan','txtPermChargeFloatRateLoanDesc','<message:message code="prepaymentChargesforFloatingRateLoan" />')"/>
		</td>
		<td id="tdID" nowrap><message:message code="description" /></td>
		<td id="tdID">
			<input class=" x-form-text x-form-field" type="text"  autocomplete="off" readonly="readonly" name="permChargeFloatRateLoanDesc" style="width: 350px;" 
			maxlength="45" id="txtPermChargeFloatRateLoanDesc" value="<%=vObjMain.getPermChargeFloatRateLoanDesc()%>">
		</td>
	</tr>
	<tr>
		<td id="tdID" nowrap><message:message code="prepaymentChargesforFixedRateLoan" />&nbsp;</td>
		<td id="tdID">
			<input class=" x-form-text x-form-field" 
			name="permChargeFixedRateLoan" id="txtPermChargeFixedRateLoan" value="<%=vObjMain.getPermChargeFixedRateLoan()%>" 
			maxlength=8 onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);"  onBlur="fnEnterAlphaNumber(event, this);"
			type="text" size="25" autocomplete="off" style="width: 350px;text-transform: uppercase" >
			<img src="images/nav_screen_23.png" class="magimg" style="cursor: pointer;" onclick="fnChargeId('txtPermChargeFixedRateLoan','txtPermChargeFixedRateLoanDesc','<message:message code="prepaymentChargesforFixedRateLoan" />')"/>
		</td>
		<td id="tdID" nowrap><message:message code="description" /></td>
		<td id="tdID">
			<input class=" x-form-text x-form-field" type="text"  autocomplete="off" readonly="readonly" name="permChargeFixedRateLoanDesc" style="width: 350px;" 
			maxlength="45" id="txtPermChargeFixedRateLoanDesc" value="<%=vObjMain.getPermChargeFixedRateLoanDesc()%>">
		</td>
	</tr>
	<tr>
		<td id="tdID" nowrap><message:message code="loanCancellationReBooking" />&nbsp;</td>
		<td id="tdID">
			<input class=" x-form-text x-form-field" 
			name="loanCancellationCharge" id="txtLoanCancellationCharge" value="<%=vObjMain.getLoanCancellationCharge()%>" 
			maxlength=8 onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);"  onBlur="fnEnterAlphaNumber(event, this);"
			type="text" size="25" autocomplete="off" style="width: 350px;text-transform: uppercase" >
			<img src="images/nav_screen_23.png" class="magimg" style="cursor: pointer;" onclick="fnChargeId('txtLoanCancellationCharge','txtLoanCancellationChargeDesc','<message:message code="loanCancellationReBooking" />')"/>
		</td>
		<td id="tdID" nowrap><message:message code="description" /></td>
		<td id="tdID">
			<input class=" x-form-text x-form-field" type="text"  autocomplete="off" readonly="readonly" name="loanCancellationChargeDesc" style="width: 350px;" 
			maxlength="45" id="txtLoanCancellationChargeDesc" value="<%=vObjMain.getLoanCancellationChargeDesc()%>">
		</td>
	</tr>
	<tr>
		<td id="tdID" nowrap><message:message code="foreclosureCharges" />&nbsp;</td>
		<td id="tdID">
			<input class=" x-form-text x-form-field" 
			name="forceClosureCharge" id="txtForceClosureCharge" value="<%=vObjMain.getForceClosureCharge()%>" 
			maxlength=8 onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);"  onBlur="fnEnterAlphaNumber(event, this);"
			type="text" size="25" autocomplete="off" style="width: 350px;text-transform: uppercase" >
			<img src="images/nav_screen_23.png" class="magimg" style="cursor: pointer;" onclick="fnChargeId('txtForceClosureCharge','txtForceClosureChargeDesc','<message:message code="foreclosureCharges" />')"/>
		</td>
		<td id="tdID" nowrap><message:message code="description" /></td>
		<td id="tdID">
			<input class=" x-form-text x-form-field" type="text"  autocomplete="off" readonly="readonly" name="duplicateStatementFeeDesc" style="width: 350px;" 
			maxlength="45" id="txtForceClosureChargeDesc" value="<%=vObjMain.getForceClosureChargeDesc()%>">
		</td>
	</tr>
	<tr>
		<td id="tdID" nowrap><message:message code="chequeInstrumentSwapFees" />&nbsp;</td>
		<td id="tdID">
			<input class=" x-form-text x-form-field" 
			name="chequeSwapFee" id="txtChequeSwapFee" value="<%=vObjMain.getChequeSwapFee()%>" 
			maxlength=8 onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);"  onBlur="fnEnterAlphaNumber(event, this);"
			type="text" size="25" autocomplete="off" style="width: 350px;text-transform: uppercase" >
			<img src="images/nav_screen_23.png" class="magimg" style="cursor: pointer;" onclick="fnChargeId('txtChequeSwapFee','txtChequeSwapFeeDesc','<message:message code="chequeInstrumentSwapFees" />')"/>
		</td>
		<td id="tdID" nowrap><message:message code="description" /></td>
		<td id="tdID">
			<input class=" x-form-text x-form-field" type="text"  autocomplete="off" readonly="readonly" name="chequeSwapFeeDesc" style="width: 350px;" 
			maxlength="45" id="txtChequeSwapFeeDesc" value="<%=vObjMain.getChequeSwapFeeDesc()%>">
		</td>
	</tr>
	<tr>
		<td id="tdID" nowrap><message:message code="duplicateStatementFees" />&nbsp;</td>
		<td id="tdID">
			<input class=" x-form-text x-form-field" 
			name="dupStatementFees" id="txtDupStatementFees" value="<%=vObjMain.getDupStatementFees()%>" 
			maxlength=8 onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);"  onBlur="fnEnterAlphaNumber(event, this);"
			type="text" size="25" autocomplete="off" style="width: 350px;text-transform: uppercase" >
			<img src="images/nav_screen_23.png" class="magimg" style="cursor: pointer;" onclick="fnChargeId('txtDupStatementFees','txtDupStatementFeesDesc','<message:message code="duplicateStatementFees" />')"/>
		</td>
		<td id="tdID" nowrap><message:message code="description" /></td>
		<td id="tdID">
			<input class=" x-form-text x-form-field" type="text"  autocomplete="off" readonly="readonly" name="dupStatementFeesDesc" style="width: 350px;" 
			maxlength="45" id="txtDupStatementFeesDesc" value="<%=vObjMain.getDupStatementFeesDesc()%>">
		</td>
	</tr>
	<tr>
		<td id="tdID" nowrap><message:message code="duplicateInterstestCertificateFees" />&nbsp;</td>
		<td id="tdID">
			<input class=" x-form-text x-form-field" 
			name="dupInterestCertificateFees" id="txtDupInterestCertificateFees" value="<%=vObjMain.getDupInterestCertificateFees()%>" 
			maxlength=8 onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);"  onBlur="fnEnterAlphaNumber(event, this);"
			type="text" size="25" autocomplete="off" style="width: 350px;text-transform: uppercase" >
			<img src="images/nav_screen_23.png" class="magimg" style="cursor: pointer;" onclick="fnChargeId('txtDupInterestCertificateFees','txtDupInterestCertificateFeesDesc','<message:message code="duplicateInterstestCertificateFees" />')"/>
		</td>
		<td id="tdID" nowrap><message:message code="description" /></td>
		<td id="tdID">
			<input class=" x-form-text x-form-field" type="text"  autocomplete="off" readonly="readonly" name="overLimitPenalityFeeDesc" style="width: 350px;" 
			maxlength="45" id="txtDupInterestCertificateFeesDesc" value="<%=vObjMain.getDupInterestCertificateFeesDesc()%>">
		</td>
	</tr>
	<tr>
		<td id="tdID" nowrap><message:message code="duplicateAmortizationScheduleFees" />&nbsp;</td>
		<td id="tdID">
			<input class=" x-form-text x-form-field" 
			name="dupAmortizeScheduleFees" id="txtDupAmortizeScheduleFees" value="<%=vObjMain.getDupAmortizeScheduleFees()%>" 
			maxlength=8 onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);"  onBlur="fnEnterAlphaNumber(event, this);"
			type="text" size="25" autocomplete="off" style="width: 350px;text-transform: uppercase" >
			<img src="images/nav_screen_23.png" class="magimg" style="cursor: pointer;" onclick="fnChargeId('txtDupAmortizeScheduleFees','txtDupAmortizeScheduleFeesDesc','<message:message code="duplicateAmortizationScheduleFees" />')"/>
		</td>
		<td id="tdID" nowrap><message:message code="description" /></td>
		<td id="tdID">
			<input class=" x-form-text x-form-field" type="text"  autocomplete="off" readonly="readonly" name="dupAmortizeScheduleFeesDesc" style="width: 350px;" 
			maxlength="45" id="txtDupAmortizeScheduleFeesDesc" value="<%=vObjMain.getDupAmortizeScheduleFeesDesc()%>">
		</td>
	</tr>
	<tr>
		<td id="tdID" nowrap><message:message code="photocopyofTitledocumentsIssuanceFees" />&nbsp;</td>
		<td id="tdID"> 
			<input class=" x-form-text x-form-field" 
			name="documentissuanceFees" id="txtDocumentissuanceFees" value="<%=vObjMain.getDocumentissuanceFees()%>" 
			maxlength=8 onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);"  onBlur="fnEnterAlphaNumber(event, this);"
			type="text" size="25" autocomplete="off" style="width: 350px;text-transform: uppercase" >
			<img src="images/nav_screen_23.png" class="magimg" style="cursor: pointer;" onclick="fnChargeId('txtDocumentissuanceFees','txtDocumentissuanceFeesDesc','<message:message code="photocopyofTitledocumentsIssuanceFees" />')"/>
		</td>
		<td id="tdID" nowrap><message:message code="description" /></td>
		<td id="tdID">
			<input class=" x-form-text x-form-field" type="text"  autocomplete="off" readonly="readonly" name="chequeReturnFeeDesc" style="width: 350px;" 
			maxlength="45" id="txtDocumentissuanceFeesDesc" value="<%=vObjMain.getDocumentissuanceFeesDesc()%>">
		</td>
	</tr>
	<tr>
		<td id="tdID" nowrap><message:message code="customerRequestforCopiesofdocumentsFees" />&nbsp;</td>
		<td id="tdID">
			<input class=" x-form-text x-form-field" 
			name="custReqDocumentFees" id="txtCustReqDocumentFees" value="<%=vObjMain.getCustReqDocumentFees()%>" 
			maxlength=8 onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);"  onBlur="fnEnterAlphaNumber(event, this);"
			type="text" size="25" autocomplete="off" style="width: 350px;text-transform: uppercase" >
			<img src="images/nav_screen_23.png" class="magimg" style="cursor: pointer;" onclick="fnChargeId('txtCustReqDocumentFees','txtCustReqDocumentFeesDesc','<message:message code="customerRequestforCopiesofdocumentsFees" />')"/>
		</td>
		<td id="tdID" nowrap><message:message code="description" /></td>
		<td id="tdID">
			<input class=" x-form-text x-form-field" type="text"  autocomplete="off" readonly="readonly" name="foreignCurrencyTransFeeDesc" style="width: 350px;" 
			maxlength="45" id="txtCustReqDocumentFeesDesc" value="<%=vObjMain.getCustReqDocumentFeesDesc()%>">
		</td>
	</tr>
	<tr>
		<td id="tdID" nowrap><message:message code="noDueCertificate" />&nbsp;</td>
		<td id="tdID">
			<input class=" x-form-text x-form-field" 
			name="noDueCerificate" id="txtNoDueCerificate" value="<%=vObjMain.getNoDueCerificate()%>" 
			maxlength=8 onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);"  onBlur="fnEnterAlphaNumber(event, this);"
			type="text" size="25" autocomplete="off" style="width: 350px;text-transform: uppercase" >
			<img src="images/nav_screen_23.png" class="magimg" style="cursor: pointer;" onclick="fnChargeId('txtNoDueCerificate','txtNoDueCerificateDesc','<message:message code="noDueCertificate" />')"/>
		</td>
		<td id="tdID" nowrap><message:message code="description" /></td>
		<td id="tdID">
			<input class=" x-form-text x-form-field" type="text"  autocomplete="off" readonly="readonly" name="mobileAlertTransFeeDesc" style="width: 350px;" 
			maxlength="45" id="txtNoDueCerificateDesc" value="<%=vObjMain.getNoDueCerificateDesc()%>">
		</td>
	</tr>
	<tr>
		<td id="tdID" nowrap><message:message code="issuanceofCreditReport" />&nbsp;</td>
		<td id="tdID">
			<input class=" x-form-text x-form-field" 
			name="issuanceOfCreditRep" id="txtIssuanceOfCreditRep" value="<%=vObjMain.getIssuanceOfCreditRep()%>" 
			maxlength=8 onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);"  onBlur="fnEnterAlphaNumber(event, this);"
			type="text" size="25" autocomplete="off" style="width: 350px;text-transform: uppercase" >
			<img src="images/nav_screen_23.png" class="magimg" style="cursor: pointer;" onclick="fnChargeId('txtIssuanceOfCreditRep','txtIssuanceOfCreditRepDesc','<message:message code="issuanceofCreditReport" />')"/>
		</td>
		<td id="tdID" nowrap><message:message code="description" /></td>
		<td id="tdID">
			<input class=" x-form-text x-form-field" type="text"  autocomplete="off" readonly="readonly" name="hotlistingChargesFeeDesc" style="width: 350px;" 
			maxlength="45" id="txtIssuanceOfCreditRepDesc" value="<%=vObjMain.getIssuanceOfCreditRepDesc()%>">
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
				var limit = document.frmLoansProductCharges.elements.length;
				for (i=0;i<limit;i++) {
					document.frmLoansProductCharges.elements[i].disabled = true;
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
		<span class="wowwindow-title"><message:message code='loanProductCharges' />&nbsp;<message:message code='query' /></span>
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