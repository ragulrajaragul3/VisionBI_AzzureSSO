<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@page import="com.vision.util.ValidationUtil"%>
<%@include file="taglib_includes.jsp" %>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@include file="MagnifierFunction.jsp"%>
<%@page import="com.vision.wb.AccountsProductWb"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.vb.AccountsProductVb"%>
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
	AccountsProductVb vObjMain = null;
	NumSubTabVb vObjNumTab   = null;
	ArrayList arrListInterestBasis = null;
	ArrayList arrListBalType = null;
	ArrayList<NumSubTabVb> arrListChequeBookLeaves = null;
	ArrayList<AlphaSubTabVb> arrListBookIssue = null;
	ArrayList arrListAccountsProductStatus = null;
	ArrayList arrListRecordIndicator = null;
	ArrayList arrListBackUpFreq = null;
	ArrayList arrListDeletType = null;
	ExceptionCode exceptionCode = null;
//	AccountsProductWb accountsProductWb = (AccountsProductWb)SpringBeanFinder.lookUp("accountsProductWb");
	HttpSession httpses = request.getSession();
	int queryPopupLength = -1;
	if(session.getAttribute("QueryPopupResult")!=null){
		String listResult =(String) session.getAttribute("QueryPopupResult");
		queryPopupLength = Integer.parseInt(listResult);
	}
	if(httpses.getAttribute("pageLoadValues") != null){
		List list = (ArrayList)httpses.getAttribute("pageLoadValues");
		if (list != null && list.size()>0){
			arrListAccountsProductStatus = (ArrayList) list.get(0);
			arrListRecordIndicator = (ArrayList) list.get(1);
			arrListInterestBasis = (ArrayList) list.get(2);
			arrListBalType = (ArrayList) list.get(3);
			arrListChequeBookLeaves = (ArrayList) list.get(4);
			arrListBookIssue = (ArrayList) list.get(5);
		}		
	}
	if("Clear".equalsIgnoreCase(actionType)){
		vObjMain = new AccountsProductVb();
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
		vObjMain = (AccountsProductVb)exceptionCode.getOtherInfo();
		actionType = exceptionCode.getActionType();
	}
	if(request.getAttribute("QueryResults") != null){
		List queryList = (ArrayList)request.getAttribute("QueryResults");
		actionType = (String)queryList.get(0);
		exceptionCode = (ExceptionCode)queryList.get(1);
		vObjMain = (AccountsProductVb)exceptionCode.getOtherInfo();
		if(exceptionCode.getErrorCode()==16){
			strSeverity = "F";
			strResult = exceptionCode.getErrorMsg();
		}
	}
	String popup  ="";
	%>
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
	document.frmAccountsProduct.txtCountry.disabled = disableValue;
	document.frmAccountsProduct.txtLeBook.disabled = disableValue;
	document.frmAccountsProduct.txtProductCode.disabled = disableValue;
	document.frmAccountsProduct.txtCurrency.disabled = disableValue;
	document.frmAccountsProduct.lstRecordIndicator.disabled = disableValue;
	$('#lstRecordIndicator').trigger("liszt:updated");
}
function fnClear(){
	document.frmAccountsProduct.action="clearAccountsProduct.html";
	document.frmAccountsProduct.method="POST";
	document.frmAccountsProduct.submit();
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
		document.frmAccountsProduct.action="queryAccountsProduct.html";
		document.frmAccountsProduct.method="POST";
		document.frmAccountsProduct.submit();	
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
		queryString = $("#frmAccountsProduct").serialize();
	    if(ajx_req1){
		  	ajx_req1.abort();
	   	}
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'queryPopupAccountsProduct.html?'+queryString,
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
 	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'reviewAccountsProduct.html?'+queryString,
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
	if(document.getElementById('lstBalType').value =='-1'){
		showAlert("<message:message code='balType' javaScriptEscape='true' />", "<message:message code='alertBalType' javaScriptEscape='true' />", 'error', 'lstBalType');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtMinStartDate').value)){
		showAlert("<message:message code='minStartDate' javaScriptEscape='true' />", "<message:message code='alertMinStartDate' javaScriptEscape='true' />", 'error', 'txtMinStartDate');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtMaxEndDate').value)){
		showAlert("<message:message code='maxEndDate' javaScriptEscape='true' />", "<message:message code='alertMaxEndDate' javaScriptEscape='true' />", 'error', 'txtMaxEndDate');
		return false;
	}
	if(document.getElementById('lstAverageBalances').value != "-1"){
		if(!stringHasValue(document.getElementById('txtAverageBalancesFee').value)){
			showAlert("<message:message code='averageBalance' javaScriptEscape='true' />", "<message:message code='alertAverageBalancesFee' javaScriptEscape='true' />", 'error', 'txtAverageBalancesFee');
			return false;
		}
	}
	if(stringHasValue(document.getElementById('txtAverageBalancesFee').value)){
		if(document.getElementById('lstAverageBalances').value == "-1"){
			showAlert("<message:message code='averageBalance' javaScriptEscape='true' />", "<message:message code='alertAverageBalances' javaScriptEscape='true' />", 'error', 'lstAverageBalances');
			return false;
		}
	}
	if(document.getElementById('lstAccountsService').value != "-1"){
		if(!stringHasValue(document.getElementById('txtAccountsServiceFee').value)){
			showAlert("<message:message code='averageBalance' javaScriptEscape='true' />", "<message:message code='alertAverageServiceFee' javaScriptEscape='true' />", 'error', 'txtAccountsServiceFee');
			return false;
		}
	}
	if(stringHasValue(document.getElementById('txtAccountsServiceFee').value)){
		if(document.getElementById('lstAccountsService').value == "-1"){
			showAlert("<message:message code='averageBalance' javaScriptEscape='true' />", "<message:message code='alertAverageService' javaScriptEscape='true' />", 'error', 'lstAccountsService');
			return false;
		}
	}
	if(document.getElementById('lstFreeCheckBookPeriod').value != "-1"){
		if(document.getElementById('lstFreeCheckBookLeaves').value == "-1" || document.getElementById('lstFreeCheckBookLeaves').value == "0"){
			showAlert("<message:message code='freeChequeBook' javaScriptEscape='true' />", "<message:message code='alertChequeBookLeaves' javaScriptEscape='true' />", 'error', 'lstFreeCheckBookLeaves');
			return false;
		}
	}
	if(document.getElementById('lstFreeCheckBookLeaves').value != "-1"){
		if(document.getElementById('lstFreeCheckBookLeaves').value != "0"){
			if(document.getElementById('lstFreeCheckBookPeriod').value == "-1"){
				showAlert("<message:message code='freeChequeBook' javaScriptEscape='true' />", "<message:message code='alertChequeBookFrequence' javaScriptEscape='true' />", 'error', 'lstFreeCheckBookPeriod');
				return false;
			}
		}
	}
	if(document.getElementById('lstAdditonalChqBookLeaves').value != "-1" || document.getElementById('lstAdditonalChqBookLeaves').value != "0"){
		if(!stringHasValue(document.getElementById('txtAdditonalChequeBook').value)){
			tabs.setActiveTab(3);
			showAlert("<message:message code='additationalChequeBookFee' javaScriptEscape='true' />", "<message:message code='alertAdditionalChequeBookFee' javaScriptEscape='true' />", 'error', 'txtAdditonalChequeBook');
			return false;
		}
	}
	if(stringHasValue(document.getElementById('txtAdditonalChequeBook').value)){
		if(document.getElementById('lstAdditonalChqBookLeaves').value == "-1" || document.getElementById('lstAdditonalChqBookLeaves').value == "0"){
			tabs.setActiveTab(3);
			showAlert("<message:message code='additationalChequeBookFee' javaScriptEscape='true' />", "<message:message code='alertAdditionalChequeBookLeaves' javaScriptEscape='true' />", 'error', 'lstAdditonalChqBookLeaves');			
			return false;			
		}
	}
	if(document.getElementById('lstValueAddedSMSAlert').value != "-1" || document.getElementById('lstValueAddedSMSAlert').value != "0"){
		if(!stringHasValue(document.getElementById('txtValueAddedSMSAlertFee').value)){
			tabs.setActiveTab(3);
			showAlert("<message:message code='valueAddedSMSAlert' javaScriptEscape='true' />", "<message:message code='alertValueAddedSMSAlertFee' javaScriptEscape='true' />", 'error', 'txtValueAddedSMSAlertFee');
			return false;
		}
	}
	if(stringHasValue(document.getElementById('txtValueAddedSMSAlertFee').value)){
		if(document.getElementById('lstValueAddedSMSAlert').value == "-1" || document.getElementById('lstValueAddedSMSAlert').value == "0"){
			tabs.setActiveTab(3);
			showAlert("<message:message code='valueAddedSMSAlert' javaScriptEscape='true' />", "<message:message code='alertValueAddedSMSAlertFrequence' javaScriptEscape='true' />", 'error', 'lstValueAddedSMSAlert');			
			return false;			
		}
	}	
	if(document.getElementById('lstAccountsProductStatus').value =='-1'){
		document.getElementById('lstAccountsProductStatus').value = '0';
		$('#lstAccountsProductStatus').trigger("liszt:updated");
	}
	return true;
}
function fnAdd(){
	if(fnValidate()){
		if(document.getElementById('lstAccountsProductStatus').value != 0){
			$.msgBox({
			    title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertAdditionofonlyactiverecordisallowed' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstAccountsProductStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstAccountsProductStatus').focus(); }
			});
			return;
		}
		document.frmAccountsProduct.action="addAccountsProduct.html";
		fnSubmitForm();
	}
}
function fnModify(){
	if(fnValidate()){
		if(dbStatus == 9 && document.getElementById('lstAccountsProductStatus').value == 9){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertCannotmodifyadeletedrecord' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstAccountsProductStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstAccountsProductStatus').focus(); }
			});			
			return false;
		}
		if(document.getElementById('lstRecordIndicator').value == 3){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertDeletePendingrecordscannotbemodified' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstAccountsProductStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstAccountsProductStatus').focus(); }
			});
			return false;
		}
		if(document.getElementById('lstAccountsProductStatus').value == 9){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertDeleteStatuscannotbesetthroughModifyoption' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstAccountsProductStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstAccountsProductStatus').focus(); }
			});
			return false;
		}
		if ((!(dbStatus == 0)) && (!(document.getElementById('lstAccountsProductStatus').value == 0))){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertModifyallowedonlyforActiveRecord' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstAccountsProductStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstAccountsProductStatus').focus(); }
			});
			return false;
		}
		if(document.getElementById('lstRecordIndicator').selectedItem && document.getElementById('lstRecordIndicator').value == 2 
				&& document.getElementById('lstAccountsProductStatus').selectedItem && (document.getElementById('lstAccountsProductStatus').value == 1 
						|| document.getElementById('lstAccountsProductStatus').value == 9 || document.getElementById('lstAccountsProductStatus').value == 2)){
			document.getElementById('lstAccountsProductStatus').focus();
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertOnlyactiverecordisallowedforAddPending' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstAccountsProductStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstAccountsProductStatus').focus(); }
			});
			return false;
		}
		if(document.getElementById('lstRecordIndicator').selectedItem && document.getElementById('lstRecordIndicator').value == -1 
				&& document.getElementById('lstAccountsProductStatus').value != 0){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertAdditionofonlyactiverecordisallowed' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstAccountsProductStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstAccountsProductStatus').focus(); }
			});
			return false;
		}
		document.frmAccountsProduct.action="modifyAccountsProduct.html";
		//fnSubmitForm();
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
		document.frmAccountsProduct.action="deleteAccountsProduct.html";
		fnSubmitForm();
	}
}
function fnApprove(){
	if(fnValidate()){
		document.frmAccountsProduct.action="approveAccountsProduct.html";
		fnSubmitForm();
	}
}
function fnReject(){
	if(fnValidate()){
		document.frmAccountsProduct.action="rejectAccountsProduct.html";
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
	document.frmAccountsProduct.method="POST";
	document.frmAccountsProduct.submit();
	showProgressBar();
}
function fnSubmitVT(){
	sessionStorage.removeItem("popup");
	var output=document.getElementById('lightcontent').innerHTML;
	sessionStorage.setItem("popup",output);
	document.frmAccountsProduct.action="queryAccountsProduct.html";
	document.frmAccountsProduct.method="POST";
	document.frmAccountsProduct.submit();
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
		query =  query+" AND CHARGE_ID LIKE ___"+productAttrvarChargeIdibute+"---!";
	}
	query = query + " ORDER BY CHARGE_ID";
	fnQueryString(txtChargeId,'',txtChargeIdDesc, "<message:message code='interestRateChargeId'/>", "<message:message code='description'/>", '', title, query, 0);		
}
var tabs;
$(document).ready(function() {
	var cenH=$('#center').parent().height();
	var mvH=65;
	<% if("Clear".equalsIgnoreCase(actionType)){%>
		var dataH=cenH +"px";
	<%}else{%>
		var dataH=cenH - mvH+"px";
	<%}%>
	$('#mainDiv').css('height',dataH);
	tabs = new Ext.TabPanel({
        renderTo: 'tabs1',
        width:'100%',
        activeTab: 0,
        margin:'10 0 0 10',
        frame:true,
        defaults:{autoHeight: true},
        items:[
            {contentEl:'tab11', title: '<message:message code="basicServiceFees" />',id:'tab1'},
            {contentEl:'tab22', title: '<message:message code="transactionFees" />',id:'tab2'},
            {contentEl:'tab33', title: '<message:message code="convenienceFees" />',id:'tab3'}
        ]
    });
});
</script>
<div id="mainDiv">
<form  action="post" name="frmAccountsProduct" id="frmAccountsProduct">
<input type="hidden" id="popup" name="popup"/>
<input type="hidden" id="idPreviousActionType" name="previousActionType"/>
<input type="hidden" id="idActionType" value="<%=actionType%>"/>
<input type="hidden" id="txtInterestType" value="<%=vObjMain.getInterestType()%>"/>


<table border="0"  id="tableID"  width="100%" cellpadding="0" cellspacing="1">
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
				<select  name="accountsProductStatus" id="lstAccountsProductStatus" style="width:358px;" class='chosen-select'>
				<option value="-1"><message:message code="select" /></option>
				<% for (Ctr = 0; Ctr < arrListAccountsProductStatus.size(); Ctr++){
				vObjNumTab = (NumSubTabVb) arrListAccountsProductStatus.get(Ctr);
				if (vObjMain.getAccountsProductStatus()== vObjNumTab.getNumSubTab()){%>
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
		<td id="tdID" nowrap><message:message code="taxInterestRate" />&nbsp;</td>
		<td id="tdID">
			<input type="text" style="width: 350px;text-align: right; text-transform: uppercase" autocomplete="off" 
   				size="25"  onfocus="replaceingComma(event);" onKeyPress="return blockNonNumbers(this, event, true, false);replaceingComma(event);" onBlur="extractNumber(this,2,5,false);fnAddComma(this, 5); " onKeyUp="extractNumber(this,2,5,false);addZeroDecimal(this)"
   				maxlength="8" value="<%= vObjMain.getTaxInterestRate()%>" id="txtTaxInterestRate" name="taxInterestRate" class=" x-form-text x-form-field">
		</td>
		<td id="tdID" nowrap><message:message code="balType" /></td>
		<td id="tdID">
				<select  name="balType" id="lstBalType" style="width:358px;" class='chosen-select'>
				<option value="-1"><message:message code="select" /></option>
				<% for (Ctr = 0; Ctr < arrListBalType.size(); Ctr++){
				vObjNumTab = (NumSubTabVb) arrListBalType.get(Ctr);
				if (vObjMain.getBalType()== vObjNumTab.getNumSubTab()){%>
				<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
				<%}else{%>
				<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
				<%}}%>
				</select>
		</td>
	</tr>
	<tr>
		<td id="tdID" nowrap><message:message code="minStartDate" />&nbsp;</td>
		<td id="tdID">
			<input maxlength="19" class="x-form-text x-form-hasDatepick" type="text" value="<%=vObjMain.getMinStartDate() %>"  autocomplete="off" 
			 id="txtMinStartDate" readonly="readonly" value="" name="minStartDate" style="width: 350px;background-color:white">
			 </td>
		<td id="tdID" nowrap><message:message code="maxEndDate" />&nbsp;</td>
		<td id="tdID">
			<input maxlength="19" class="x-form-text x-form-hasDatepick" value="<%=vObjMain.getMaxEndDate()	 %>" type="text"  autocomplete="off" 
			 id="txtMaxEndDate" readonly="readonly" value="" name="maxEndDate" style="width: 350px;background-color:white">
			 </td>
	</tr>
	<tr>
		<td id="tdID" nowrap><message:message code="openMonth" /></td>
		<td id="tdID">
			<input class="checkbox" type="checkbox" name="openMonthChk" id="openMonthChk" <%if("Y".equalsIgnoreCase(vObjMain.getOpenMonth())) {%> checked="true" <%}%>>
		</td>
		<td id="tdID" nowrap><message:message code="closeMonth" />&nbsp;</td>
		<td id="tdID">
			<input class="checkbox" type="checkbox" name="closeMonthChk" id="closeMonthChk" <%if("Y".equalsIgnoreCase(vObjMain.getCloseMonth())) {%> checked="true" <%}%>>
		</td>	
	</tr>
</table>
<div id="tabs1" style="margin:10px;">
	<div id="tab11" class="x-hide-display" style="padding-bottom: 15px;">
		<table width="50%" border="0" cellspacing="0" cellpadding="0" id="tableID" padding-bottom="10px !important">	
		<tbody>
			<tr>
				<td id="tdID" nowrap><message:message code="averageBalance" />&nbsp;</td>
				<td id="tdID">
					<select  name="averageBalances" id="lstAverageBalances" style="width:180px;" class='chosen-select'>
						<option value="-1"><message:message code="select" /></option>
					<% for (AlphaSubTabVb alphaSubTabVb : arrListBookIssue){
						if (vObjMain.getAverageBalances().equalsIgnoreCase(alphaSubTabVb.getAlphaSubTab())){%>
							<option Selected value = "<%=alphaSubTabVb.getAlphaSubTab()%>" >  <%=alphaSubTabVb.getDescription().trim()%></option>
						<%}else{%>
							<option value = "<%=alphaSubTabVb.getAlphaSubTab()%>" >  <%=alphaSubTabVb.getDescription().trim()%></option>
						<%}}%>
					</select>
				</td>
				<td id="tdID">
					<input type="text" style="width: 150px;text-align: right; text-transform: uppercase" autocomplete="off" 
   						size="25"  onfocus="replaceingComma(event);" onKeyPress="return blockNonNumbers(this, event, true, false);replaceingComma(event);" 
   						onBlur="extractNumber(this,18,5,false);fnAddComma(this, 5); " onKeyUp="extractNumber(this,18,5,false);addZeroDecimal(this)"
   						maxlength="24" value="<%= vObjMain.getAverageBalancesFee()%>" id="txtAverageBalancesFee" name="averageBalancesFee" class=" x-form-text x-form-field">
				</td>
			</tr>
			<tr>
				<td id="tdID" nowrap><message:message code="accountServiceFee" />&nbsp;</td>
				<td id="tdID">
					<select  name="accountsService" id="lstAccountsService" style="width:180px;" class='chosen-select'>
						<option value="-1"><message:message code="select" /></option>
					<% for (AlphaSubTabVb alphaSubTabVb : arrListBookIssue){
						if (vObjMain.getAccountsService().equalsIgnoreCase(alphaSubTabVb.getAlphaSubTab())){%>
							<option Selected value = "<%=alphaSubTabVb.getAlphaSubTab()%>" >  <%=alphaSubTabVb.getDescription().trim()%></option>
						<%}else{%>
							<option value = "<%=alphaSubTabVb.getAlphaSubTab()%>" >  <%=alphaSubTabVb.getDescription().trim()%></option>
						<%}}%>
					</select>
				</td>
				<td id="tdID">
					<input type="text" style="width: 150px;text-align: right; text-transform: uppercase" autocomplete="off" 
   						size="25"  onfocus="replaceingComma(event);" onKeyPress="return blockNonNumbers(this, event, true, false);replaceingComma(event);" 
   						onBlur="extractNumber(this,18,5,false);fnAddComma(this, 5); " onKeyUp="extractNumber(this,18,5,false);addZeroDecimal(this)"
   						maxlength="24" value="<%= vObjMain.getAccountsServiceFee()%>" id="txtAccountsServiceFee" name="accountsServiceFee" class=" x-form-text x-form-field">
				</td>
			</tr>
		</tbody>
		</table>
		<table width="100%" border="0" cellspacing="0" cellpadding="0" style="padding-top: 10px;">
		<tr>
			<td style="text-align: center; vertical-align: middle; padding-left: 5px;">
			<fieldset style="height: 70px; text-align: center !important; vertical-align: middle !important; width: 99%">
				<table width="100%" border="0" cellspacing="0" cellpadding="0" style="padding: 10px;">
				  <tr><legend><b><message:message code="cardIssuanceFees" /></b></legend>
				  	<td id="tdID"><message:message code="pimaryCard" /><td>
				  	<td id="tdID">
						<input type="text" style="width: 150px;text-align: right; text-transform: uppercase" autocomplete="off" 
						size="25"  onfocus="replaceingComma(event);" onKeyPress="return blockNonNumbers(this, event, true, false);replaceingComma(event);" 
						onBlur="extractNumber(this,18,5,false);fnAddComma(this, 5); " onKeyUp="extractNumber(this,18,5,false);addZeroDecimal(this)"
						maxlength="24" value="<%= vObjMain.getIssuePrimaryCard()%>" id="txtIssuePrimaryCard" name="issuePrimaryCard" class=" x-form-text x-form-field">
				  	</td>
				  	<td id="tdID"><message:message code="jointCard" /><td>
		  		  	<td id="tdID">
						<input type="text" style="width: 150px;text-align: right; text-transform: uppercase" autocomplete="off" 
						size="25"  onfocus="replaceingComma(event);" onKeyPress="return blockNonNumbers(this, event, true, false);replaceingComma(event);" 
						onBlur="extractNumber(this,18,5,false);fnAddComma(this, 5); " onKeyUp="extractNumber(this,18,5,false);addZeroDecimal(this)"
						maxlength="24" value="<%= vObjMain.getIssueJoinCard()%>" id="txtIssueJoinCard" name="issueJoinCard" class=" x-form-text x-form-field">
				  	</td>
				  	<td id="tdID"><message:message code="myDesignCard" /><td>
		  		  	<td id="tdID">
						<input type="text" style="width: 150px;text-align: right; text-transform: uppercase" autocomplete="off" 
						size="25"  onfocus="replaceingComma(event);" onKeyPress="return blockNonNumbers(this, event, true, false);replaceingComma(event);" 
						onBlur="extractNumber(this,18,5,false);fnAddComma(this, 5); " onKeyUp="extractNumber(this,18,5,false);addZeroDecimal(this)"
						maxlength="24" value="<%= vObjMain.getIssueMyDesignCard()%>" id="txtIssueMyDesignCard" name="issueMyDesignCard" class=" x-form-text x-form-field">
				  	</td>
				  	<td id="tdID"><message:message code="chipAndPINEnableCard" /><td>
				  	<td id="tdID">
						<input type="text" style="width: 150px;text-align: right; text-transform: uppercase" autocomplete="off" 
						size="25"  onfocus="replaceingComma(event);" onKeyPress="return blockNonNumbers(this, event, true, false);replaceingComma(event);" 
						onBlur="extractNumber(this,18,5,false);fnAddComma(this, 5); " onKeyUp="extractNumber(this,18,5,false);addZeroDecimal(this)"
						maxlength="24" value="<%= vObjMain.getIssueChipPinEnableCard()%>" id="txtIssueChipPinEnableCard" name="issueChipPinEnableCard" class=" x-form-text x-form-field">
				  	</td>	  
				 </tr>
				</table>			
		 	</fieldset>
			</td>
		</tr>
		</table>
		<table width="100%" border="0" cellspacing="0" cellpadding="0" style="padding-top: 10px;">
		<tr>
			<td style="text-align: center; vertical-align: middle; padding-left: 5px;">
			<fieldset style="height: 70px; text-align: center !important; vertical-align: middle !important; width: 99%">
				<table width="46.5%" border="0" cellspacing="0" cellpadding="0" style="padding: 10px;">
				  <tr><legend><b><message:message code="cardAnnualFees" /></b></legend>
					<td id="tdID"><message:message code="pimaryCard" /><td>
				  	<td>
						<input type="text" style="width: 150px;text-align: right; text-transform: uppercase" autocomplete="off" 
						size="25"  onfocus="replaceingComma(event);" onKeyPress="return blockNonNumbers(this, event, true, false);replaceingComma(event);" 
						onBlur="extractNumber(this,18,5,false);fnAddComma(this, 5); " onKeyUp="extractNumber(this,18,5,false);addZeroDecimal(this)"
						maxlength="24" value="<%= vObjMain.getCardAnuualPrimaryCard()%>" id="txtCardAnuualPrimaryCard" name="cardAnuualPrimaryCard" class=" x-form-text x-form-field">
				  	</td>
				  	<td id="tdID"><message:message code="jointCard" /><td>
		  		  	<td>
						<input type="text" style="width: 150px;text-align: right; text-transform: uppercase" autocomplete="off" 
						size="25"  onfocus="replaceingComma(event);" onKeyPress="return blockNonNumbers(this, event, true, false);replaceingComma(event);" 
						onBlur="extractNumber(this,18,5,false);fnAddComma(this, 5); " onKeyUp="extractNumber(this,18,5,false);addZeroDecimal(this)"
						maxlength="24" value="<%= vObjMain.getCardAnnualJoinCard()%>" id="txtCardAnnualJoinCard" name="cardAnnualJoinCard" class=" x-form-text x-form-field">
				  	</td>
		  		  	<td>
				 </tr>
				</table>			
		 	</fieldset>
			</td>
		</tr>
		</table>
		<table width="100%" border="0" cellspacing="0" cellpadding="0" id="tableID" padding-bottom="15px !important">	
		<tbody>
			<tr>
				<td id="tdID" nowrap><message:message code="freeChequeBook" />&nbsp;</td>
				<td id="tdID" style="text-align: right; padding-left: 10px;">
					<select name="freeCheckBookPeriod" id="lstFreeCheckBookPeriod" style="width:150px;" class='chosen-select'>
						<option value="-1"><message:message code="select" /></option>
					<% for (AlphaSubTabVb alphaSubTabVb : arrListBookIssue){
						if (vObjMain.getFreeCheckBookPeriod().equalsIgnoreCase(alphaSubTabVb.getAlphaSubTab())){%>
							<option Selected value = "<%=alphaSubTabVb.getAlphaSubTab()%>" >  <%=alphaSubTabVb.getDescription().trim()%></option>
						<%}else{%>
							<option value = "<%=alphaSubTabVb.getAlphaSubTab()%>" >  <%=alphaSubTabVb.getDescription().trim()%></option>
						<%}}%>
					</select>
				</td>
				<td id="tdID" style="text-align: left; padding-left: 10px;">					
					<select  name="freeCheckBookLeaves" id="lstFreeCheckBookLeaves" style="width:150px;" class='chosen-select'>
					<option value="-1"><message:message code="select" /></option>
					<% for (NumSubTabVb numSubTabVb1 : arrListChequeBookLeaves){
						if (vObjMain.getFreeCheckBookLeaves()== numSubTabVb1.getNumSubTab()){%>
							<option Selected value = "<%=numSubTabVb1.getNumSubTab()%>" >  <%=numSubTabVb1.getDescription().trim()%></option>
						<%}else{%>
							<option value = "<%=numSubTabVb1.getNumSubTab()%>" >  <%=numSubTabVb1.getDescription().trim()%></option>
						<%}}%>
					</select>				
				</td>
				<td id="tdID" nowrap><message:message code="accountCloserCharges" />&nbsp;</td>
				<td id="tdID">
					<input type="text" style="width: 150px;text-align: right; text-transform: uppercase" autocomplete="off" 
   						size="25"  onfocus="replaceingComma(event);" onKeyPress="return blockNonNumbers(this, event, true, false);replaceingComma(event);" 
   						onBlur="extractNumber(this,18,5,false);fnAddComma(this, 5); " onKeyUp="extractNumber(this,18,5,false);addZeroDecimal(this)"
   						maxlength="24" value="<%= vObjMain.getAccountCloserCharge()%>" id="txtAccountCloserCharge" name="accountCloserCharge" class=" x-form-text x-form-field">
				</td>
				<td id="tdID" nowrap><message:message code="otpIssuance" />&nbsp;</td>
				<td id="tdID">
					<input type="text" style="width: 150px;text-align: right; text-transform: uppercase" autocomplete="off" 
   						size="25"  onfocus="replaceingComma(event);" onKeyPress="return blockNonNumbers(this, event, true, false);replaceingComma(event);" 
   						onBlur="extractNumber(this,18,5,false);fnAddComma(this, 5); " onKeyUp="extractNumber(this,18,5,false);addZeroDecimal(this)"
   						maxlength="24" value="<%= vObjMain.getOtpIssue()%>" id="txtOtpIssue" name="otpIssue" class=" x-form-text x-form-field">
				</td>				
			</tr>
		</tbody>
		</table>		
		
	</div>
	<div id="tab22" class="x-hide-display">
		<table width="100%" border="0" cellspacing="0" cellpadding="0" style="padding-top: 10px;">
		<tr>
			<td style="padding-left: 5px;">
			<fieldset style="height: 100%;width: 99%">
				<table width="100%" border="0" cellspacing="0" cellpadding="0" style="padding: 10px;">
				  <tr><legend><b><message:message code="atmTransactions" /></b></legend>
				  	<td>
						<table width="60%">
							<tr>
								<td id="tdID" colspan="4" style="text-align: left;"><b><message:message code="noOfFreeTansaction" /></b></td>
							</tr>
							<tr>
								<td id="tdID" nowrap><message:message code="ourBankATM" />&nbsp;</td>
								<td id="tdID">
									<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="ourBankAtm" style="width: 150px;"
									maxlength="3" id="txtOurBankAtm" value="<%=vObjMain.getOurBankAtm()%>" onkeypress="return blockNonNumbers(this, event, false, false);" onblur="blockNonNumbers(this, event, false);">
								</td>
								<td id="tdID" nowrap><message:message code="otherBankATM" />&nbsp;</td>
								<td id="tdID">
									<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="otherBankAtm" style="width: 150px;"
									maxlength="3" id="txtOtherBankAtm" value="<%=vObjMain.getOtherBankAtm()%>" onkeypress="return blockNonNumbers(this, event, false, false);" onblur="blockNonNumbers(this, event, false);">
								</td>
							</tr>
							<tr>
								<td id="tdID" colspan="4" style="text-align: left;"><b><message:message code="cashWithdrawalFees" /></b></td>
							</tr>
							<tr>
								<td id="tdID" nowrap><message:message code="withInCountry" />&nbsp;</td>
								<td id="tdID">
									<input type="text" style="width: 150px;text-align: right; text-transform: uppercase" autocomplete="off" 
   									size="25"  onfocus="replaceingComma(event);" onKeyPress="return blockNonNumbers(this, event, true, false);replaceingComma(event);" 
   									onBlur="extractNumber(this,18,5,false);fnAddComma(this, 5); " onKeyUp="extractNumber(this,18,5,false);addZeroDecimal(this)"
   									maxlength="24" value="<%= vObjMain.getCashWithdrawalCountry()%>" id="txtCashWithdrawalCountry" name="cashWithdrawalCountry" class=" x-form-text x-form-field">
								</td>
								<td id="tdID" nowrap><message:message code="internaltional" />&nbsp;</td>
								<td id="tdID">
									<input type="text" style="width: 150px;text-align: right; text-transform: uppercase" autocomplete="off" 
   									size="25"  onfocus="replaceingComma(event);" onKeyPress="return blockNonNumbers(this, event, true, false);replaceingComma(event);" 
   									onBlur="extractNumber(this,18,5,false);fnAddComma(this, 5); " onKeyUp="extractNumber(this,18,5,false);addZeroDecimal(this)"
   									maxlength="24" value="<%= vObjMain.getCashWithdrawalIntnl()%>" id="txtCashWithdrawalIntnl" name="cashWithdrawalIntnl" class=" x-form-text x-form-field">
								</td>
							</tr>
							<tr>
								<td id="tdID" colspan="4" style="text-align: left;"><b><message:message code="balanceEnquiryFees" /></b></td>
							</tr>
							<tr>
								<td id="tdID" nowrap><message:message code="withInCountry" />&nbsp;</td>
								<td id="tdID">
									<input type="text" style="width: 150px;text-align: right; text-transform: uppercase" autocomplete="off" 
   									size="25"  onfocus="replaceingComma(event);" onKeyPress="return blockNonNumbers(this, event, true, false);replaceingComma(event);" 
   									onBlur="extractNumber(this,18,5,false);fnAddComma(this, 5); " onKeyUp="extractNumber(this,18,5,false);addZeroDecimal(this)"
   									maxlength="24" value="<%= vObjMain.getBalanceEnquiryCountry()%>" id="txtBalanceEnquiryCountry" name="balanceEnquiryCountry" class=" x-form-text x-form-field">
								</td>
								<td id="tdID" nowrap><message:message code="internaltional" />&nbsp;</td>
								<td id="tdID">
									<input type="text" style="width: 150px;text-align: right; text-transform: uppercase" autocomplete="off" 
   									size="25"  onfocus="replaceingComma(event);" onKeyPress="return blockNonNumbers(this, event, true, false);replaceingComma(event);" 
   									onBlur="extractNumber(this,18,5,false);fnAddComma(this, 5); " onKeyUp="extractNumber(this,18,5,false);addZeroDecimal(this)"
   									maxlength="24" value="<%= vObjMain.getBalanceEnquiryIntnl()%>" id="txtBalanceEnquiryIntnl" name="balanceEnquiryIntnl" class=" x-form-text x-form-field">
								</td>
							</tr>
							<tr>
								<td id="tdID" nowrap><message:message code="crossCurrencyMarkupOnInternationalDebitCardTransaction" />&nbsp;</td>
								<td id="tdID">
									<input type="text" style="width: 150px;text-align: right; text-transform: uppercase" autocomplete="off" 
   									size="25"  onfocus="replaceingComma(event);" onKeyPress="return blockNonNumbers(this, event, true, false);replaceingComma(event);" 
   									onBlur="extractNumber(this,18,5,false);fnAddComma(this, 5); " onKeyUp="extractNumber(this,18,5,false);addZeroDecimal(this)"
   									maxlength="24" value="<%= vObjMain.getCcmIntnlDebitCardTrans()%>" id="txtCcmIntnlDebitCardTrans" name="ccmIntnlDebitCardTrans" class=" x-form-text x-form-field">
								</td>
							</tr>
						</table>
				  	</td>
				 </tr>
				</table>			
		 	</fieldset>
			</td>
		</tr>
		<tr>
			<td style="text-align: center; vertical-align: middle; padding-left: 5px;">
			<fieldset style="height: 70px; text-align: center !important; vertical-align: middle !important; width: 99%">
				<table width="100%" border="0" cellspacing="0" cellpadding="0" style="padding: 10px;">
				  <tr><legend><b><message:message code="transacationFailureFeees" /></b></legend>
				  	<td id="tdID">
				  		<message:message code="outWardCheque" />
						<input type="text" style="width: 150px;text-align: right; text-transform: uppercase" autocomplete="off" 
						size="25"  onfocus="replaceingComma(event);" onKeyPress="return blockNonNumbers(this, event, true, false);replaceingComma(event);" 
						onBlur="extractNumber(this,18,5,false);fnAddComma(this, 5); " onKeyUp="extractNumber(this,18,5,false);addZeroDecimal(this)"
						maxlength="24" value="<%= vObjMain.getOutwardCheque()%>" id="txtOutwardCheque" name="outwardCheque" class=" x-form-text x-form-field">
				  	</td>
		  		  	<td id="tdID">
				  		<message:message code="inWardCheque" />
						<input type="text" style="width: 150px;text-align: right; text-transform: uppercase" autocomplete="off" 
						size="25"  onfocus="replaceingComma(event);" onKeyPress="return blockNonNumbers(this, event, true, false);replaceingComma(event);" 
						onBlur="extractNumber(this,18,5,false);fnAddComma(this, 5); " onKeyUp="extractNumber(this,18,5,false);addZeroDecimal(this)"
						maxlength="24" value="<%= vObjMain.getInwardCheque()%>" id="txtInwardCheque" name="inwardCheque" class=" x-form-text x-form-field">
				  	</td>
		  		  	<td id="tdID">
				  		<message:message code="ecsDebit" />
						<input type="text" style="width: 150px;text-align: right; text-transform: uppercase" autocomplete="off" 
						size="25"  onfocus="replaceingComma(event);" onKeyPress="return blockNonNumbers(this, event, true, false);replaceingComma(event);" 
						onBlur="extractNumber(this,18,5,false);fnAddComma(this, 5); " onKeyUp="extractNumber(this,18,5,false);addZeroDecimal(this)"
						maxlength="24" value="<%= vObjMain.getEcsDebit()%>" id="txtEcsDebit" name="ecsDebit" class=" x-form-text x-form-field">
				  	</td>
				 </tr>
				</table>			
		 	</fieldset>
			</td>
		</tr>
		<tr>
			<td style="text-align: center; vertical-align: middle; padding-left: 5px;">
			<fieldset style="height: 100%; text-align: center !important; vertical-align: middle !important; width: 99%">
				<table width="100%" border="0" cellspacing="0" cellpadding="0" style="padding: 10px;">
				  <tr><legend><b><message:message code="cashTransactions" /></b></legend>
				  	<td>
						<table width="100%">
							<tr>
								<td id="tdID" colspan="3" style="text-align: left;"><b><message:message code="monthlyFreeLimits" /></b></td>
							</tr>
							<tr>
								<td id="tdID" nowrap><message:message code="noofTransactions" />&nbsp;</td>
								<td id="tdID">
								<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="noOfTransaction" style="width: 150px;"
								maxlength="3" id="txtNoOfTransaction" value="<%=vObjMain.getNoOfTransaction()%>" onkeypress="return blockNonNumbers(this, event, false, false);" onblur="blockNonNumbers(this, event, false);">
								</td>
								<td id="tdID" nowrap><message:message code="transactionAmount" />&nbsp;</td>
								<td id="tdID">
									<input type="text" style="width: 150px;text-align: right; text-transform: uppercase" autocomplete="off" 
   									size="25"  onfocus="replaceingComma(event);" onKeyPress="return blockNonNumbers(this, event, true, false);replaceingComma(event);" 
   									onBlur="extractNumber(this,18,5,false);fnAddComma(this, 5); " onKeyUp="extractNumber(this,18,5,false);addZeroDecimal(this)"
   									maxlength="24" value="<%= vObjMain.getTransactionAmount()%>" id="txtTransactionAmount" name="transactionAmount" class=" x-form-text x-form-field">
								</td>
								<td id="tdID" nowrap><message:message code="feesOnCashTransaction" />&nbsp;</td>
								<td id="tdID">
									<input type="text" style="width: 150px;text-align: right; text-transform: uppercase" autocomplete="off" 
   									size="25"  onfocus="replaceingComma(event);" onKeyPress="return blockNonNumbers(this, event, true, false);replaceingComma(event);" 
   									onBlur="extractNumber(this,18,5,false);fnAddComma(this, 5); " onKeyUp="extractNumber(this,18,5,false);addZeroDecimal(this)"
   									maxlength="24" value="<%= vObjMain.getFeesOnCashTransaction()%>" id="txtFeesOnCashTransaction" name="feesOnCashTransaction" class=" x-form-text x-form-field">
								</td>
								<td id="tdID" nowrap><message:message code="maxAmount" />&nbsp;</td>
								<td id="tdID">
									<input type="text" style="width: 150px;text-align: right; text-transform: uppercase" autocomplete="off" 
   									size="25"  onfocus="replaceingComma(event);" onKeyPress="return blockNonNumbers(this, event, true, false);replaceingComma(event);" 
   									onBlur="extractNumber(this,18,5,false);fnAddComma(this, 5); " onKeyUp="extractNumber(this,18,5,false);addZeroDecimal(this)"
   									maxlength="24" value="<%= vObjMain.getMaxAMount()%>" id="txtMaxAMount" name="maxAMount" class=" x-form-text x-form-field">
								</td>
							</tr>
						</table>
				  	</td>
				 </tr>
				</table>			
		 	</fieldset>
			</td>
		</tr>
		</table>
		<table width="100%" border="0" cellspacing="0" cellpadding="0" style="padding: 10px;">
			<tr>
			<td id="tdID" nowrap><message:message code="chequeCollectionFees" />&nbsp;</td>
			<td id="tdID">
				<input type="text" style="width: 150px;text-align: right; text-transform: uppercase" autocomplete="off" 
				size="25"  onfocus="replaceingComma(event);" onKeyPress="return blockNonNumbers(this, event, true, false);replaceingComma(event);" 
				onBlur="extractNumber(this,18,5,false);fnAddComma(this, 5); " onKeyUp="extractNumber(this,18,5,false);addZeroDecimal(this)"
				maxlength="24" value="<%= vObjMain.getChequeCollections()%>" id="txtChequeCollections" name="chequeCollections" class=" x-form-text x-form-field">
			</td>
			<td id="tdID" nowrap><message:message code="fundTransferFeesRTGS" />&nbsp;</td>
			<td id="tdID">
				<input type="text" style="width: 150px;text-align: right; text-transform: uppercase" autocomplete="off" 
				size="25"  onfocus="replaceingComma(event);" onKeyPress="return blockNonNumbers(this, event, true, false);replaceingComma(event);" 
				onBlur="extractNumber(this,18,5,false);fnAddComma(this, 5); " onKeyUp="extractNumber(this,18,5,false);addZeroDecimal(this)"
				maxlength="24" value="<%= vObjMain.getRtgsFundTransfers()%>" id="txtRtgsFundTransfers" name="rtgsFundTransfers" class=" x-form-text x-form-field">
			</td>
			<td id="tdID" nowrap><message:message code="fundTransferFeesNEFT" />&nbsp;</td>
			<td id="tdID">
				<input type="text" style="width: 150px;text-align: right; text-transform: uppercase" autocomplete="off" 
				size="25"  onfocus="replaceingComma(event);" onKeyPress="return blockNonNumbers(this, event, true, false);replaceingComma(event);" 
				onBlur="extractNumber(this,18,5,false);fnAddComma(this, 5); " onKeyUp="extractNumber(this,18,5,false);addZeroDecimal(this)"
				maxlength="24" value="<%= vObjMain.getNeftFundTransfers()%>" id="txtNeftFundTransfers" name="neftFundTransfers" class=" x-form-text x-form-field">
			</td>
		</tr>
		</table>
	</div>
	<div id="tab33" class="x-hide-display">
		<table width="100%" border="0" cellspacing="0" cellpadding="0" style="padding-top: 10px;">
		<tr>
			<td style="text-align: center; vertical-align: middle; padding-left: 5px;">
			<fieldset style="height: 100%; text-align: center !important; vertical-align: middle !important; width: 99%">
				<table width="100%" border="0" cellspacing="0" cellpadding="0" style="padding: 10px;">
				  <tr><legend><b><message:message code="replacementFees" /></b></legend>
				  <td id="tdID" nowrap><message:message code="pimaryCard" />&nbsp;</td>
				  	<td id="tdID">
						<input type="text" style="width: 150px;text-align: right; text-transform: uppercase" autocomplete="off" 
						size="25"  onfocus="replaceingComma(event);" onKeyPress="return blockNonNumbers(this, event, true, false);replaceingComma(event);" 
						onBlur="extractNumber(this,18,5,false);fnAddComma(this, 5); " onKeyUp="extractNumber(this,18,5,false);addZeroDecimal(this)"
						maxlength="24" value="<%= vObjMain.getReplacePrimaryCard()%>" id="txtReplacePrimaryCard" name="ReplacePrimaryCard" class=" x-form-text x-form-field">
				  	</td>
				  	<td id="tdID" nowrap><message:message code="jointCard" />&nbsp;</td>
		  		  	<td id="tdID">
						<input type="text" style="width: 150px;text-align: right; text-transform: uppercase" autocomplete="off" 
						size="25"  onfocus="replaceingComma(event);" onKeyPress="return blockNonNumbers(this, event, true, false);replaceingComma(event);" 
						onBlur="extractNumber(this,18,5,false);fnAddComma(this, 5); " onKeyUp="extractNumber(this,18,5,false);addZeroDecimal(this)"
						maxlength="24" value="<%= vObjMain.getReplaceJoinCard()%>" id="txtReplaceJoinCard" name="replaceJoinCard" class=" x-form-text x-form-field">
				  	</td>
				  	<td id="tdID" nowrap><message:message code="myDesignCard" />&nbsp;</td>
		  		  	<td id="tdID">
						<input type="text" style="width: 150px;text-align: right; text-transform: uppercase" autocomplete="off" 
						size="25"  onfocus="replaceingComma(event);" onKeyPress="return blockNonNumbers(this, event, true, false);replaceingComma(event);" 
						onBlur="extractNumber(this,18,5,false);fnAddComma(this, 5); " onKeyUp="extractNumber(this,18,5,false);addZeroDecimal(this)"
						maxlength="24" value="<%= vObjMain.getReplaceMyDesignCard()%>" id="txtReplaceMyDesignCard" name="replaceMyDesignCard" class=" x-form-text x-form-field">
				  	</td>
				 </tr>
				 <tr>
				  	<td id="tdID" nowrap><message:message code="chipAndPINEnableCard" />&nbsp;</td>
				  	<td id="tdID">
						<input type="text" style="width: 150px;text-align: right; text-transform: uppercase" autocomplete="off" 
						size="25"  onfocus="replaceingComma(event);" onKeyPress="return blockNonNumbers(this, event, true, false);replaceingComma(event);" 
						onBlur="extractNumber(this,18,5,false);fnAddComma(this, 5); " onKeyUp="extractNumber(this,18,5,false);addZeroDecimal(this)"
						maxlength="24" value="<%= vObjMain.getReplaceChipPinEnableCard()%>" id="txtReplaceChipPinEnableCard" name="replaceChipPinEnableCard" class=" x-form-text x-form-field">
				  	</td>
				  	<td id="tdID" nowrap><message:message code="otpDevice" />&nbsp;</td>
				  	<td id="tdID">
						<input type="text" style="width: 150px;text-align: right; text-transform: uppercase" autocomplete="off" 
						size="25"  onfocus="replaceingComma(event);" onKeyPress="return blockNonNumbers(this, event, true, false);replaceingComma(event);" 
						onBlur="extractNumber(this,18,5,false);fnAddComma(this, 5); " onKeyUp="extractNumber(this,18,5,false);addZeroDecimal(this)"
						maxlength="24" value="<%= vObjMain.getReplaceOTPDevice()%>" id="txtReplaceOTPDevice" name="replaceOTPDevice" class=" x-form-text x-form-field">
				  	</td>
				 </tr>
				</table>			
		 	</fieldset>
			</td>
		</tr>
		</table>
		<table width="100%" border="0" cellspacing="0" cellpadding="0" style="padding-top: 10px;">
		<tr>
			<td style="text-align: center; vertical-align: middle; padding-left: 5px;">
			<fieldset style="height: 70px; text-align: center !important; vertical-align: middle !important; width: 99%">
				<table width="75%" border="0" cellspacing="0" cellpadding="0" style="padding: 10px;">
				  <tr><legend><b><message:message code="duplicate" /></b></legend>
				  	<td id="tdID">
				  		<message:message code="pin" />
						<input type="text" style="width: 150px;text-align: right; text-transform: uppercase" autocomplete="off" 
						size="25"  onfocus="replaceingComma(event);" onKeyPress="return blockNonNumbers(this, event, true, false);replaceingComma(event);" 
						onBlur="extractNumber(this,18,5,false);fnAddComma(this, 5); " onKeyUp="extractNumber(this,18,5,false);addZeroDecimal(this)"
						maxlength="24" value="<%= vObjMain.getDuplicatePin()%>" id="txtDuplicatePin" name="duplicatePin" class=" x-form-text x-form-field">
				  	</td>
		  		  	<td id="tdID">
				  		<message:message code="passBook" />
						<input type="text" style="width: 150px;text-align: right; text-transform: uppercase" autocomplete="off" 
						size="25"  onfocus="replaceingComma(event);" onKeyPress="return blockNonNumbers(this, event, true, false);replaceingComma(event);" 
						onBlur="extractNumber(this,18,5,false);fnAddComma(this, 5); " onKeyUp="extractNumber(this,18,5,false);addZeroDecimal(this)"
						maxlength="24" value="<%= vObjMain.getDuplicatePassbook()%>" id="txtDuplicatePassbook" name="duplicatePassbook" class=" x-form-text x-form-field">
				  	</td>
		  		  	<td id="tdID">
		  		  	<td id="tdID">
				  		<message:message code="statement" />
						<input type="text" style="width: 150px;text-align: right; text-transform: uppercase" autocomplete="off" 
						size="25"  onfocus="replaceingComma(event);" onKeyPress="return blockNonNumbers(this, event, true, false);replaceingComma(event);" 
						onBlur="extractNumber(this,18,5,false);fnAddComma(this, 5); " onKeyUp="extractNumber(this,18,5,false);addZeroDecimal(this)"
						maxlength="24" value="<%= vObjMain.getDuplicateStatement()%>" id="txtDuplicateStatement" name="duplicateStatement" class=" x-form-text x-form-field">
				  	</td>
				 </tr>
				</table>			
		 	</fieldset>
			</td>
		</tr>
		</table>
		<table width="100%" border="0" cellspacing="0" cellpadding="0" style="padding-top: 10px;">
		<tr>
			<td style="text-align: center; vertical-align: middle; padding-left: 5px;">
			<fieldset style="height: 70px; text-align: center !important; vertical-align: middle !important; width: 99%">
				<table width="46.5%" border="0" cellspacing="0" cellpadding="0" style="padding: 10px;">
				  <tr><legend><b><message:message code="stopPaymentInstructions" /></b></legend>
				  	<td id="tdID">
				  		<message:message code="cheque" />
						<input type="text" style="width: 150px;text-align: right; text-transform: uppercase" autocomplete="off" 
						size="25"  onfocus="replaceingComma(event);" onKeyPress="return blockNonNumbers(this, event, true, false);replaceingComma(event);" 
						onBlur="extractNumber(this,18,5,false);fnAddComma(this, 5); " onKeyUp="extractNumber(this,18,5,false);addZeroDecimal(this)"
						maxlength="24" value="<%= vObjMain.getStopPaymentCheque()%>" id="txtStopPaymentCheque" name="stopPaymentCheque" class=" x-form-text x-form-field">
				  	</td>
		  		  	<td id="tdID">
				  		<message:message code="ecs" />
						<input type="text" style="width: 150px;text-align: right; text-transform: uppercase" autocomplete="off" 
						size="25"  onfocus="replaceingComma(event);" onKeyPress="return blockNonNumbers(this, event, true, false);replaceingComma(event);" 
						onBlur="extractNumber(this,18,5,false);fnAddComma(this, 5); " onKeyUp="extractNumber(this,18,5,false);addZeroDecimal(this)"
						maxlength="24" value="<%= vObjMain.getStopPaymentEcs()%>" id="txtStopPaymentEcs" name="stopPaymentEcs" class=" x-form-text x-form-field">
				  	</td>
				 </tr>
				</table>			
		 	</fieldset>
			</td>
		</tr>
		</table>
		<table width="100%" border="0" cellspacing="0" cellpadding="0" style="padding-top: 10px;">
		<tr>
			<td style="text-align: center; vertical-align: middle; padding-left: 5px;">
			<fieldset style="height: 70px; text-align: center !important; vertical-align: middle !important; width: 99%">
				<table width="100%" border="0" cellspacing="0" cellpadding="0" style="padding: 10px;">
				  <tr><legend><b><message:message code="demandDraftPayOrderFees" /></b></legend>
				  	<td id="tdID">
				  		<message:message code="issuance" />
						<input type="text" style="width: 150px;text-align: right; text-transform: uppercase" autocomplete="off" 
						size="25"  onfocus="replaceingComma(event);" onKeyPress="return blockNonNumbers(this, event, true, false);replaceingComma(event);" 
						onBlur="extractNumber(this,18,5,false);fnAddComma(this, 5); " onKeyUp="extractNumber(this,18,5,false);addZeroDecimal(this)"
						maxlength="24" value="<%= vObjMain.getDdIssuance()%>" id="txtDdIssuance" name="ddIssuance" class=" x-form-text x-form-field">
				  	</td>
				  	<td id="tdID">
				  		<message:message code="cancellation" />
						<input type="text" style="width: 150px;text-align: right; text-transform: uppercase" autocomplete="off" 
						size="25"  onfocus="replaceingComma(event);" onKeyPress="return blockNonNumbers(this, event, true, false);replaceingComma(event);" 
						onBlur="extractNumber(this,18,5,false);fnAddComma(this, 5); " onKeyUp="extractNumber(this,18,5,false);addZeroDecimal(this)"
						maxlength="24" value="<%= vObjMain.getDdCancelation()%>" id="txtDdCancelation" name="ddCancelation" class=" x-form-text x-form-field">
				  	</td>				  	
		  		  	<td id="tdID">
				  		<message:message code="revalidation" />
						<input type="text" style="width: 150px;text-align: right; text-transform: uppercase" autocomplete="off" 
						size="25"  onfocus="replaceingComma(event);" onKeyPress="return blockNonNumbers(this, event, true, false);replaceingComma(event);" 
						onBlur="extractNumber(this,18,5,false);fnAddComma(this, 5); " onKeyUp="extractNumber(this,18,5,false);addZeroDecimal(this)"
						maxlength="24" value="<%= vObjMain.getDdRevalidatin()%>" id="txtDdRevalidatin" name="ddRevalidatin" class=" x-form-text x-form-field">
				  	</td>
		  		  	<td id="tdID">
				  		<message:message code="duplicate" />
						<input type="text" style="width: 150px;text-align: right; text-transform: uppercase" autocomplete="off" 
						size="25"  onfocus="replaceingComma(event);" onKeyPress="return blockNonNumbers(this, event, true, false);replaceingComma(event);" 
						onBlur="extractNumber(this,18,5,false);fnAddComma(this, 5); " onKeyUp="extractNumber(this,18,5,false);addZeroDecimal(this)"
						maxlength="24" value="<%= vObjMain.getDdDuplicate()%>" id="txtDdDuplicate" name="ddDuplicate" class=" x-form-text x-form-field">
				  	</td>
				 </tr>
				</table>			
		 	</fieldset>
			</td>
		</tr>
		</table>
		<table width="60%" border="0" cellspacing="0" cellpadding="0" style="padding: 10px;">
		<tr width="100%" >
			<td id="tdID" width="40%"><message:message code="additationalChequeBookFee" /></td>
			<td id="tdID" width="30%" style="text-align: right;">
				<select  name="additonalChqBookLeaves" id="lstAdditonalChqBookLeaves" style="width:180px;" class='chosen-select'>
				<option value="-1"><message:message code="select" /></option>
				<% for (NumSubTabVb numSubTabVb1 : arrListChequeBookLeaves){
					if (vObjMain.getAdditonalChqBookLeaves()== numSubTabVb1.getNumSubTab()){%>
						<option Selected value = "<%=numSubTabVb1.getNumSubTab()%>" >  <%=numSubTabVb1.getDescription().trim()%></option>
					<%}else{%>
						<option value = "<%=numSubTabVb1.getNumSubTab()%>" >  <%=numSubTabVb1.getDescription().trim()%></option>
					<%}}%>
				</select>
		  	</td>
		  	<td id="tdID" width="30%" style="text-align: left; padding-left: 10px;">
				<input type="text" style="width: 150px;text-align: right; text-transform: uppercase" autocomplete="off" 
				size="25"  onfocus="replaceingComma(event);" onKeyPress="return blockNonNumbers(this, event, true, false);replaceingComma(event);" 
				onBlur="extractNumber(this,18,5,false);fnAddComma(this, 5); " onKeyUp="extractNumber(this,18,5,false);addZeroDecimal(this)"
				maxlength="24" value="<%= vObjMain.getAdditonalChequeBook()%>" id="txtAdditonalChequeBook" name="additonalChequeBook" class=" x-form-text x-form-field">		  	
		  	</td>
		</tr>
		<tr>
			<td id="tdID" width="40%"><message:message code="valueAddedSMSAlert" /></td>
			<td id="tdID" width="30%" style="text-align: right;">
				<select name="valueAddedSMSAlert" id="lstValueAddedSMSAlert" style="width:180px;" class='chosen-select'>
				<option value="-1"><message:message code="select" /></option>
				<% for (AlphaSubTabVb alphaSubTabVb : arrListBookIssue){
					if (vObjMain.getValueAddedSMSAlert().equalsIgnoreCase(alphaSubTabVb.getAlphaSubTab())){%>
						<option Selected value = "<%=alphaSubTabVb.getAlphaSubTab()%>" >  <%=alphaSubTabVb.getDescription().trim()%></option>
					<%}else{%>
						<option value = "<%=alphaSubTabVb.getAlphaSubTab()%>" >  <%=alphaSubTabVb.getDescription().trim()%></option>
					<%}}%>
				</select>
		  	</td>
		  	<td id="tdID" width="30%" style="text-align: left; padding-left: 10px;">
				<input type="text" style="width: 150px;text-align: right; text-transform: uppercase" autocomplete="off" 
				size="25"  onfocus="replaceingComma(event);" onKeyPress="return blockNonNumbers(this, event, true, false);replaceingComma(event);" 
				onBlur="extractNumber(this,18,5,false);fnAddComma(this, 5); " onKeyUp="extractNumber(this,18,5,false);addZeroDecimal(this)"
				maxlength="24" value="<%= vObjMain.getValueAddedSMSAlertFee()%>" id="txtValueAddedSMSAlertFee" name="valueAddedSMSAlertFee" class=" x-form-text x-form-field">		  	
		  	</td>
		</tr>		
		</table>
		<table width="100%" border="0" cellspacing="0" cellpadding="0" style="padding: 10px;">
		<tr>
			<td id="tdID"><message:message code="balanceCertificate" /></td>
			<td id="tdID">
				<input type="text" style="width: 150px;text-align: right; text-transform: uppercase" autocomplete="off" 
				size="25"  onfocus="replaceingComma(event);" onKeyPress="return blockNonNumbers(this, event, true, false);replaceingComma(event);" 
				onBlur="extractNumber(this,18,5,false);fnAddComma(this, 5); " onKeyUp="extractNumber(this,18,5,false);addZeroDecimal(this)"
				maxlength="24" value="<%= vObjMain.getBalanceCerificate()%>" id="txtBalanceCerificate" name="balanceCerificate" class=" x-form-text x-form-field">
		  	</td>
			<td id="tdID"><message:message code="addressConfirmation" /></td>
			<td id="tdID">
				<input type="text" style="width: 150px;text-align: right; text-transform: uppercase" autocomplete="off" 
				size="25"  onfocus="replaceingComma(event);" onKeyPress="return blockNonNumbers(this, event, true, false);replaceingComma(event);" 
				onBlur="extractNumber(this,18,5,false);fnAddComma(this, 5); " onKeyUp="extractNumber(this,18,5,false);addZeroDecimal(this)"
				maxlength="24" value="<%= vObjMain.getAddressConfirmation()%>" id="txtAddressConfirmation" name="addressConfirmation" class=" x-form-text x-form-field">
		  	</td>		  	
<!-- 		</tr>
		<tr> -->
			<td id="tdID"><message:message code="signatureVerification" /></td>
			<td id="tdID">
				<input type="text" style="width: 150px;text-align: right; text-transform: uppercase" autocomplete="off" 
				size="25"  onfocus="replaceingComma(event);" onKeyPress="return blockNonNumbers(this, event, true, false);replaceingComma(event);" 
				onBlur="extractNumber(this,18,5,false);fnAddComma(this, 5); " onKeyUp="extractNumber(this,18,5,false);addZeroDecimal(this)"
				maxlength="24" value="<%= vObjMain.getSingatureVerifications()%>" id="txtSingatureVerifications" name="singatureVerifications" class=" x-form-text x-form-field">
		  	</td>
			<td id="tdID"><message:message code="photoAttestation" /></td>
			<td id="tdID">
				<input type="text" style="width: 150px;text-align: right; text-transform: uppercase" autocomplete="off" 
				size="25"  onfocus="replaceingComma(event);" onKeyPress="return blockNonNumbers(this, event, true, false);replaceingComma(event);" 
				onBlur="extractNumber(this,18,5,false);fnAddComma(this, 5); " onKeyUp="extractNumber(this,18,5,false);addZeroDecimal(this)"
				maxlength="24" value="<%= vObjMain.getPhotoAttestation()%>" id="txtPhotoAttestation" name="photoAttestation" class=" x-form-text x-form-field">
		  	</td>		  	
		</tr>		
		</table>
	</div>
</div>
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
				var limit = document.frmAccountsProduct.elements.length;
				for (i=0;i<limit;i++) {
					document.frmAccountsProduct.elements[i].disabled = true;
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