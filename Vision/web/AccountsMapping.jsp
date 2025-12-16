<%@page import="javax.swing.text.Document"%>
<%@page import="com.vision.util.ValidationUtil"%>
<%@include file="taglib_includes.jsp" %>
<%@include file="MagnifierFunction.jsp"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@page import="com.vision.wb.AccountsMappingWb"%>
<%@page import="com.vision.wb.VisionVariablesWb"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.vb.AccountsMappingVb"%>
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
	AccountsMappingVb accountsMappingVb = null;
	NumSubTabVb vObjNumTab   = null;
	AlphaSubTabVb vObjAlphaTab = null;
	ArrayList statusArrayC = null;
	ArrayList recordIArrayC = null;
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
		}		
	}
	if("Clear".equalsIgnoreCase(actionType)){
		accountsMappingVb = new AccountsMappingVb();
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
		accountsMappingVb = (AccountsMappingVb)exceptionCode.getOtherInfo();
		actionType = exceptionCode.getActionType();
	}
	if(request.getAttribute("QueryResults") != null){
		List queryList = (ArrayList)request.getAttribute("QueryResults");
		actionType = (String)queryList.get(0);
		exceptionCode = (ExceptionCode)queryList.get(1);
		accountsMappingVb = (AccountsMappingVb)exceptionCode.getOtherInfo();
		if(exceptionCode.getErrorCode()==16){
			strSeverity = "F";
			strResult = exceptionCode.getErrorMsg();
		}
	}
	String popup  ="";
	%>
<script type="text/javascript" src="js/jquery.dataTables.js"></script>
<script>
var dbStatus = '<%=accountsMappingVb.getDbStatus()%>';
screenVerificationReqd = '<%=accountsMappingVb.isVerificationRequired()%>';
actionType = '<%=actionType%>';
actionSeverity = 'S';
recordMaker = '<%=accountsMappingVb.getMaker()%>';
recordIndicator = '<%=accountsMappingVb.getRecordIndicator()%>';
actionSeverity = '<%=strSeverity%>';
function fnUpdateRestrication(){
	if(updateRestriction == "Y"){
		if(stringHasValue(updateRestCountry)){
			document.frmAccountMappings.txtCountry.value = updateRestCountry;
			document.frmAccountMappings.txtCountry.disabled = true;
			$("#imgCountry").removeAttr('onclick');
			$("#imgCountry").css('cursor','default');
		}
		if(stringHasValue(updateRestLeBook)){
			document.frmAccountMappings.txtLeBook.value = updateRestLeBook;
			document.frmAccountMappings.txtLeBook.disabled = true;
			$("#imgLeBook").removeAttr('onclick');
			$("#imgLeBook").css('cursor','default');
		}
	}
}
function disableKeyFields(disableValue){
	document.frmAccountMappings.txtCountry.disabled = disableValue;
	document.frmAccountMappings.txtLeBook.disabled = disableValue;	
	document.frmAccountMappings.txtAccountNo.disabled = disableValue;
	if(disableValue == true){
		$("#imgCountry").removeAttr('onclick');
		$("#imgCountry").css('cursor','default');
		$("#imgLeBook").removeAttr('onclick');
		$("#imgLeBook").css('cursor','default');
		$("#imgAccountNo").removeAttr('onclick');
		$("#imgAccountNo").css('cursor','default');
		
	}
	if(disableValue == false){
		$("#imgCountry").css('cursor','pointer');
		$("#imgCountry").attr( "onclick", "fnCountryLeBook('txtCountry', 'txtLeBook', '', '<message:message code='countryLEBook' />')");
		$("#imgLeBook").css('cursor','pointer');
		$("#imgLeBook").attr( "onclick", "fnCountryLeBook('txtCountry', 'txtLeBook', '', '<message:message code='countryLEBook' />')");
		$("#imgAccountNo").css('cursor','pointer');
		$("#imgAccountNo").attr( "onclick", "fnAccountsMappingExpanded('txtAccountNo','txtAccountNoDesc','txtCountry','txtLeBook','<message:message code='accountNo' />')");
	}
	document.frmAccountMappings.lstRecordIndicator.disabled = disableValue;
	$('#lstRecordIndicator').trigger("liszt:updated");
}
function fnClear(){
	$("#txtCsrfPreventionSalt").prop("disabled",false);
	fnSubmitForm("clearAccountsMapping.html","frmAccountMappings");
}
function fnCopy(){
	document.getElementById('idPreviousActionType').value = 'Copy';
	if(document.getElementById("divMakerVerifier1")){
		document.getElementById("divMakerVerifier1").style.display='none';
	}
	fnSetProfile('<%=accountsMappingVb.getRecordIndicator() == -1 ? 0 : accountsMappingVb.getRecordIndicator()%>','Copy','<%=accountsMappingVb.isVerificationRequired()%>','<%=accountsMappingVb.getMaker()%>',currentMaker, pAdd, pModify, pDelete, pInquiry, pVerification, actionSeverity);	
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
		fnSubmitForm("queryAccountsMapping.html","frmAccountMappings");	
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
		queryString = $("#frmAccountMappings").serialize();
	    if(ajx_req1){
		  	ajx_req1.abort();
	   	}
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'queryPopupAccountsMapping.html?'+queryString,
		 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		 	  beforeSend: function (){
		 	  		document.getElementById('lightcontent').style.display='none';
					document.getElementById('fadecontent').style.display='none';	
          			showProgressBar();
       	  	  }, complete: function (){
		          	hideProgressBar();
		        	document.getElementById('lightcontent').style.display='block';
					document.getElementById('fadecontent').style.display='block';		
      	  	  }, success: function(output) {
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
	var accountNo = '';

	if(document.getElementById('txtCountry')){
		country=document.getElementById('txtCountry').value;
	}
	if(document.getElementById('txtLeBook')){
		leBook=document.getElementById('txtLeBook').value;
	}
	if(document.getElementById('txtAccountNo')){
		accountNo=document.getElementById('txtAccountNo').value;
	}
	var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
	var queryString='';
	queryString=queryString+'country='+country;
	queryString=queryString+'&leBook='+leBook;
	queryString=queryString+'&accountNo='+accountNo;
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
 	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'reviewAccountsMapping.html?'+queryString,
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
		showAlert("<message:message code='leBook' javaScriptEscape='true' />", "<message:message code='alertlebook' javaScriptEscape='true' />", "error", 'txtLeBook');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtAccountNo').value)){
		showAlert("<message:message code='accountNo' javaScriptEscape='true' />", "<message:message code='alertAccountNo' javaScriptEscape='true' />", "error", 'txtAccountNo');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtFrlLineBsDr').value)){
		showAlert("<message:message code='lineBSDebit' javaScriptEscape='true' />", "<message:message code='alertFrlBsDebit' javaScriptEscape='true' />", "error", 'txtFrlLineBsDr');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtFrlLineBsCr').value)){
		showAlert("<message:message code='lineBSCredit' javaScriptEscape='true' />", "<message:message code='alertFrlBsCredit' javaScriptEscape='true' />", "error", 'txtFrlLineBsCr');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtFrlLinePlDr').value)){
		showAlert("<message:message code='linePLDebit' javaScriptEscape='true' />", "<message:message code='alertFrlPlDebit' javaScriptEscape='true' />", "error", 'txtFrlLinePlDr');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtFrlLinePlCr').value)){
		showAlert("<message:message code='linePLCredit' javaScriptEscape='true' />", "<message:message code='alertFrlPlCredit' javaScriptEscape='true' />", "error", 'txtFrlLinePlCr');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtMrlLineDr').value)){
		showAlert("<message:message code='lineDebit' javaScriptEscape='true' />", "<message:message code='alertMrlDebit' javaScriptEscape='true' />", "error", 'txtMrlLineDr');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtMrlLineCr').value)){
		showAlert("<message:message code='lineCredit' javaScriptEscape='true' />", "<message:message code='alertMrlCredit' javaScriptEscape='true' />", "error", 'txtMrlLineCr');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtProductDr').value)){
		showAlert("<message:message code='debit' javaScriptEscape='true' />", "<message:message code='alertProductDebit' javaScriptEscape='true' />", "error", 'txtProductDr');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtProductCr').value)){
		showAlert("<message:message code='credit' javaScriptEscape='true' />", "<message:message code='alertProductCredit' javaScriptEscape='true' />", "error", 'txtProductCr');
		return false;
	}
	if(document.getElementById('lstAcMappingStatus').value =='-1'){
		document.getElementById('lstAcMappingStatus').value = '0';
		$('#lstAcMappingStatus').trigger("liszt:updated");
	}
	return true;
}
function fnAdd(){
	if(fnValidate()){
		if(document.getElementById('lstAcMappingStatus').value != 0){
			$.msgBox({
			    title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertAdditionofonlyactiverecordisallowed' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstAcMappingStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstAcMappingStatus').focus(); }
			});
			return;
		}
		fnSubmitForm("addAccountsMapping.html","frmAccountMappings");
	}
}
function fnModify(){
	if(fnValidate()){
		if(dbStatus == 9 && document.getElementById('lstAcMappingStatus').value == 9){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertCannotmodifyadeletedrecord' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstAcMappingStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstAcMappingStatus').focus(); }
			});			
			return false;
		}
		if(document.getElementById('lstRecordIndicator').value == 3){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertDeletePendingrecordscannotbemodified' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstAcMappingStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstAcMappingStatus').focus(); }
			});
			return false;
		}
		if(document.getElementById('lstAcMappingStatus').value == 9){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertDeleteStatuscannotbesetthroughModifyoption' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstAcMappingStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstAcMappingStatus').focus(); }
			});
			return false;
		}
		if ((!(dbStatus == 0)) && (!(document.getElementById('lstAcMappingStatus').value == 0))){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertModifyallowedonlyforActiveRecord' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstAcMappingStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstAcMappingStatus').focus(); }
			});
			return false;
		}
		if(document.getElementById('lstRecordIndicator').selectedItem && document.getElementById('lstRecordIndicator').value == 2 
				&& document.getElementById('lstAcMappingStatus').selectedItem && (document.getElementById('lstAcMappingStatus').value == 1 
						|| document.getElementById('lstAcMappingStatus').value == 9 || document.getElementById('lstAcMappingStatus').value == 2)){
			document.getElementById('lstAcMappingStatus').focus();
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertOnlyactiverecordisallowedforAddPending' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstAcMappingStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstAcMappingStatus').focus(); }
			});
			return false;
		}
		if(document.getElementById('lstRecordIndicator').value == 2 && document.getElementById('lstAcMappingStatus').value !=0){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertOnlyactiverecordisallowedforAddPending' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstAcMappingStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstAcMappingStatus').focus(); }
			});
			return false;
		}
		if(document.getElementById('lstRecordIndicator').selectedItem && document.getElementById('lstRecordIndicator').value == -1 
				&& document.getElementById('lstAcMappingStatus').value != 0){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertAdditionofonlyactiverecordisallowed' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstAcMappingStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstAcMappingStatus').focus(); }
			});
			return false;
		}
		fnSubmitForm("modifyAccountsMapping.html","frmAccountMappings");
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
		fnSubmitForm("deleteAccountsMapping.html","frmAccountMappings");
	}
}
function fnApprove(){
	if(fnValidate()){
		fnSubmitForm("approveAccountsMapping.html","frmAccountMappings");
	}
}
function fnReject(){
	if(fnValidate()){
		fnSubmitForm("rejectAccountsMapping.html","frmAccountMappings");
	}
}
 

function fnSubmitVT(){
	sessionStorage.removeItem("popup");
	var output=document.getElementById('lightcontent').innerHTML;
	sessionStorage.setItem("popup",output);
	fnSubmitForm("queryAccountsMapping.html","frmAccountMappings");
}
function fnClearaccountNo(){
	if(!stringHasValue(document.getElementById('txtAccountNo').value)){
		document.getElementById('txtAccountNoDesc').value = "";	
	}
}
function fnClearFrlLineBsDr(){
	if(!stringHasValue(document.getElementById('txtFrlLineBsDr').value)){
		document.getElementById('txtFrlLineBsDrDesc').value = "";	
	}
}
function fnClearFrlLineBsCr(){
	if(!stringHasValue(document.getElementById('txtFrlLineBsCr').value)){
		document.getElementById('txtFrlLineBsCrDesc').value = "";	
	}
}
function fnClearFrlLinePlDr(){
	if(!stringHasValue(document.getElementById('txtFrlLinePlDr').value)){
		document.getElementById('txtFrlLinePlDrDesc').value = "";	
	}
}
function fnClearFrlLinePlCr(){
	if(!stringHasValue(document.getElementById('txtFrlLinePlCr').value)){
		document.getElementById('txtFrlLinePlCrDesc').value = "";	
	}
}
function fnClearMrlDr(){
	if(!stringHasValue(document.getElementById('txtMrlLineDr').value)){
		document.getElementById('txtMrlLineDrDesc').value = "";	
	}
}
function fnClearMrlCr(){
	if(!stringHasValue(document.getElementById('txtMrlLineCr').value)){
		document.getElementById('txtMrlLineCrDesc').value = "";	
	}
}
function fnClearProductDr(){
	if(!stringHasValue(document.getElementById('txtProductDr').value)){
		document.getElementById('txtProductDrDesc').value = "";	
	}
}
function fnClearProductCr(){
	if(!stringHasValue(document.getElementById('txtProductCr').value)){
		document.getElementById('txtProductCrDesc').value = "";	
	}
}
// Magnifier PopUp for Frl Line Debit/Credit
function fnFrlLineBsWithSourceTypeAndFrlType(txtFrlLine, txtFrlLineDesc,title){
	var query = "SELECT FRL_LINE, FRL_DESCRIPTION FROM FRL_LINES WHERE FRL_STATUS = 0";
	var frlLine = document.getElementById(txtFrlLine).value;
	if(stringHasValue(frlLine)){
		query =  query+" AND FRL_LINE LIKE ___"+frlLine+"---! ";
	}
query = query + " ORDER BY FRL_LINE";
fnQueryString(txtFrlLine,'', txtFrlLineDesc, "<message:message code='frlLine'/>", "<message:message code='description'/>", '', title, query, 0);
}
//Magnifier PopUp for Mrl Line Debit/Credit
function  fnFrlLinePlWithSourceTypeAndFrlType(txtFrlLine, txtFrlLineDesc,title){
		var query = "SELECT FRL_LINE, FRL_DESCRIPTION FROM FRL_LINES WHERE FRL_STATUS = 0";
		var frlLine = document.getElementById(txtFrlLine).value;
		if(stringHasValue(frlLine)){
		query =  query+" AND FRL_LINE LIKE ___"+frlLine+"---! ";
	}
query = query + " ORDER BY FRL_LINE";
fnQueryString(txtFrlLine,'', txtFrlLineDesc, "<message:message code='frlLine'/>", "<message:message code='description'/>", '', title, query, 0);
}
// Magnifier Popup for Account No
function fnAccountsMappingExpanded(txtAccountNo, txtAccountDesc, txtCountry, txtLeBook,title){
	var query = "SELECT ACCOUNT_NO_MAP, ACCOUNT_NAME FROM ACCOUNTS_MAPPING_EXPANDED WHERE ACCOUNTS_MAPPING_STATUS = 0";
	var country = document.getElementById(txtCountry).value;
	var leBook = document.getElementById(txtLeBook).value;
	var accountNo = document.getElementById(txtAccountNo).value;
	if(stringHasValue(leBook)){
		query =  query+" AND LE_BOOK LIKE ___"+leBook+"---! ";
	}
	if(stringHasValue(country)){
		query =  query+" AND COUNTRY LIKE ___"+country+"---! ";
	}		
	if(stringHasValue(accountNo)){
		query =  query+" AND ACCOUNT_NO_MAP LIKE ___"+accountNo+"---! ";
	}
	query = query + " ORDER BY ACCOUNT_NO_MAP";
	fnQueryString(txtAccountNo,'', txtAccountDesc, "<message:message code='accountNo'/>", "<message:message code='description'/>", '', title, query, 0);	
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

<form  action="post" name="frmAccountMappings" id="frmAccountMappings">
	<input type="hidden" id="popup" name="popup"/>
	<input type="hidden" id="idPreviousActionType" name="previousActionType"/>
	<input type="hidden" name="dateCreation" value="<%=accountsMappingVb.getDateCreation()%>"/>
<input type="hidden" name="dateLastModified" value="<%=accountsMappingVb.getDateLastModified()%>"/>
<input type="hidden" name="maker" value="<%=accountsMappingVb.getMaker()%>"/>
<input type="hidden" name="verifier" value="<%=accountsMappingVb.getVerifier()%>"/>
<input type="hidden" name="csrfPreventionSalt" id="txtCsrfPreventionSalt" value="<c:out value='${csrfPreventionSalt}'/>"/>
	
	<table border="0"  id="tableID"  width="100%" cellpadding="0" cellspacing="1">
	<tbody>
		<tr>
		<td nowrap><message:message code="recordIndicator" /></td>
		<td>
	       <select name="recordIndicator" id="lstRecordIndicator" style="width:189px;" class='chosen-select'>
	       <option value="-1"><message:message code="select" /></option>
	       <% for (Ctr = 0; Ctr < recordIArrayC.size(); Ctr++){
				vObjNumTab = (NumSubTabVb) recordIArrayC.get(Ctr);
				if (accountsMappingVb.getRecordIndicator()== vObjNumTab.getNumSubTab()){%>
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
				<select name="accountsMappingStatus" id="lstAcMappingStatus" style="width:189px;" class='chosen-select'>
				<option value="-1"><message:message code="select" /></option>
				<% for (Ctr = 0; Ctr < statusArrayC.size(); Ctr++){
					vObjNumTab = (NumSubTabVb) statusArrayC.get(Ctr);
					if (accountsMappingVb.getAccountsMappingStatus()== vObjNumTab.getNumSubTab()){%>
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
			<input type="text" style="width: 180px;text-transform: uppercase" autocomplete="off" size="25" 
			onblur=" fnEnterOnlyAlpha(event, this);" onkeyup="return fnEnterOnlyAlpha(event,this);" onkeypress="return fnEnterOnlyAlpha(event,this);" 
			maxlength="2" value="<%=accountsMappingVb.getCountry()%>" id="txtCountry" name="country" class=" x-form-text x-form-field">
			<img src="resources/themes/images/nav_screen_23.png" id="imgCountry" class="magimg" onclick="fnCountryLeBook('txtCountry', 'txtLeBook', '', '<message:message code='countryLEBook' />')" />

		</td>
		<td nowrap id="tdID"><message:message code="leBook" />&nbsp;<span style="color:red;">*</span></td>
		 <td id="tdID">
			<input type="text" style="width: 375px;text-transform: uppercase" autocomplete="off" size="25" 
			onkeypress="return blockNonNumbers(this, event, false, false);" onKeyUp="blockNonNumbers(this, event, false, false);" 
			maxlength="2" value="<%=accountsMappingVb.getLeBook()%>" id="txtLeBook" name="leBook" class=" x-form-text x-form-field">
			<img src="resources/themes/images/nav_screen_23.png" id="imgLeBook" class="magimg" onclick="fnCountryLeBook('txtCountry', 'txtLeBook', '', '<message:message code='countryLEBook' />')" />
		</td>
	</tr>
	<tr>
		<td nowrap id="tdID"><message:message code="accountNo" />&nbsp;<span style="color:red;">*</span></td>
		 <td id="tdID">
			<input type="text" onblur=" fnEnterAlphaNumber(event, this);fnClearaccountNo()" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" style="width: 180px;text-transform: uppercase;" 
			autocomplete="off" maxlength="20" size="20" class=" x-form-text x-form-field" value="<%=accountsMappingVb.getAccountNo()%>" id="txtAccountNo" name="accountNo">
			<img src="resources/themes/images/nav_screen_23.png" class="magimg" id="imgAccountNo" onclick="fnAccountsMappingExpanded('txtAccountNo','txtAccountNoDesc','txtCountry','txtLeBook','<message:message code='accountNo' />')"/>
		</td>
		<td nowrap id="tdID"><message:message code="description" /></td>
		 <td id="tdID">
			<input type="text" style="width: 375px;" autocomplete="off" size="25" 
			maxlength="45" readonly="readonly" value="<%=accountsMappingVb.getAccountNoDesc()%>" id="txtAccountNoDesc" name="accountNoDesc" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>
		<td colspan="6" id="tdID"><div id="hrcol"></div></td>
	</tr>
  <tr>
  <td colspan="4" id="tdID"><label style="font-size:12px;padding-bottom: 8px;color: #29ABE1 !important"><message:message code="frl"/></label></td>
  </tr>
	<tr>
		<td nowrap id="tdID"><message:message code="lineBSDebit" /></td>
		 <td id="tdID">
			<input type="text" onblur=" fnEnterAlphaNumber(event, this);fnClearFrlLineBsDr()" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" style="width: 180px;text-transform: uppercase" 
			autocomplete="off" maxlength="8" size="20" class=" x-form-text x-form-field" value="<%=accountsMappingVb.getFrlLineBsDr()%>" id="txtFrlLineBsDr" name="frlLineBsDr">
			<img src="resources/themes/images/nav_screen_23.png" class="magimg" onclick="fnFrlLineBsWithSourceTypeAndFrlType('txtFrlLineBsDr','txtFrlLineBsDrDesc','<message:message code='frlLineBSDebit' />')"/>
		</td>
		<td nowrap id="tdID"><message:message code="description" /></td>
		 <td id="tdID">
			<input type="text" style="width: 375px;" autocomplete="off" size="25" 
			maxlength="45"  readonly="readonly" value="<%=accountsMappingVb.getFrlLineBsDrDesc()%>" id="txtFrlLineBsDrDesc" name="frlLineBsDrDesc" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>
		<td nowrap id="tdID"><message:message code="lineBSCredit" /></td>
		 <td id="tdID">
			<input type="text" onblur=" fnEnterAlphaNumber(event, this);fnClearFrlLineBsCr()" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" style="width: 180px;text-transform: uppercase" 
			autocomplete="off" maxlength="8" size="20" class=" x-form-text x-form-field" value="<%=accountsMappingVb.getFrlLineBsCr()%>" id="txtFrlLineBsCr" name="frlLineBsCr">
			<img src="resources/themes/images/nav_screen_23.png" class="magimg" onclick="fnFrlLineBsWithSourceTypeAndFrlType('txtFrlLineBsCr','txtFrlLineBsCrDesc','<message:message code='frlLineBSCredit' />')"/>
		</td>
		<td nowrap id="tdID"><message:message code="description" /></td>
		 <td id="tdID">
			<input type="text" style="width: 375px;" autocomplete="off" size="25" 
			maxlength="45"  readonly="readonly" value="<%=accountsMappingVb.getFrlLineBsCrDesc()%>" id="txtFrlLineBsCrDesc" name="frlLineBsCrDesc" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>
		<td nowrap id="tdID"><message:message code="linePLDebit" /></td>
		 <td id="tdID">
			<input type="text" onblur=" fnEnterAlphaNumber(event, this);fnClearFrlLinePlDr()" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" style="width: 180px;text-transform: uppercase" 
			autocomplete="off" maxlength="8" size="20" class=" x-form-text x-form-field" value="<%=accountsMappingVb.getFrlLinePlDr()%>" id="txtFrlLinePlDr" name="frlLinePlDr">
			<img src="resources/themes/images/nav_screen_23.png" class="magimg" onclick="fnFrlLinePlWithSourceTypeAndFrlType('txtFrlLinePlDr','txtFrlLinePlDrDesc','<message:message code='frlLinePLDebit' />')"/>
		</td>
		<td nowrap id="tdID"><message:message code="description" /></td>
		 <td id="tdID">
			<input type="text" style="width: 375px;" autocomplete="off" size="25" 
			maxlength="45"  readonly="readonly" value="<%=accountsMappingVb.getFrlLinePlDrDesc()%>" id="txtFrlLinePlDrDesc" name="frlLinePlDrDesc" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>
		<td nowrap id="tdID"><message:message code="linePLCredit" /></td>
		 <td id="tdID">
			<input type="text" onblur=" fnEnterAlphaNumber(event, this);fnClearFrlLinePlCr()" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" style="width: 180px;text-transform: uppercase" 
			autocomplete="off" maxlength="8" size="20" class=" x-form-text x-form-field" value="<%=accountsMappingVb.getFrlLinePlCr()%>" id="txtFrlLinePlCr" name="frlLinePlCr">
			<img src="resources/themes/images/nav_screen_23.png" class="magimg" onclick="fnFrlLinePlWithSourceTypeAndFrlType('txtFrlLinePlCr','txtFrlLinePlCrDesc','<message:message code='frlLinePLCredit' />')"/>
		</td>
		<td nowrap id="tdID"><message:message code="description" /></td>
		 <td id="tdID">
			<input type="text" style="width: 375px;" autocomplete="off" size="25" 
			maxlength="45"  readonly="readonly" value="<%=accountsMappingVb.getFrlLinePlCrDesc()%>" id="txtFrlLinePlCrDesc" name="frlLinePlCrDesc" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>
		<td colspan="6" id="tdID"><div id="hrcol"></div></td>
	</tr>
	<tr>
  <td colspan="4" id="tdID"><label style="font-size:12px;padding-bottom: 8px;color: #29ABE1 !important"><message:message code="mrl"/></label></td>
 </tr>
 
	<tr>
		<td nowrap id="tdID"><message:message code="lineDebit" /></td>
		 <td id="tdID">
			<input type="text" onblur=" fnEnterAlphaNumber(event, this);fnClearMrlDr()" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" style="width: 180px;text-transform: uppercase" 
			autocomplete="off" maxlength="7" size="20" class=" x-form-text x-form-field" value="<%=accountsMappingVb.getMrlLineDr()%>" id="txtMrlLineDr" name="mrlLineDr">
			<img src="resources/themes/images/nav_screen_23.png" class="magimg" onclick="fnMrlWithSourceType('txtMrlLineDr','txtMrlLineDrDesc','<message:message code='mrlLineDebit' />')"/>
		</td>
		<td nowrap id="tdID"><message:message code="description" /></td>
		 <td id="tdID">
			<input type="text" style="width: 375px;" autocomplete="off" size="25" 
			maxlength="45"  readonly="readonly" value="<%=accountsMappingVb.getMrlLineDrDesc()%>" id="txtMrlLineDrDesc" name="mrlLineDrDesc" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>
		<td nowrap id="tdID"><message:message code="lineCredit" /></td>
		 <td id="tdID">
			<input type="text" onblur=" fnEnterAlphaNumber(event, this);fnClearMrlCr()" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" style="width: 180px;text-transform: uppercase" 
			autocomplete="off" maxlength="7" size="20" class=" x-form-text x-form-field" value="<%=accountsMappingVb.getMrlLineCr()%>" id="txtMrlLineCr" name="mrlLineCr">
			<img src="resources/themes/images/nav_screen_23.png" class="magimg" onclick="fnMrlWithSourceType('txtMrlLineCr','txtMrlLineCrDesc','<message:message code='mrlLineCredit' />')"/>
		</td>
		<td nowrap id="tdID"><message:message code="description" /></td>
		 <td id="tdID">
			<input type="text" style="width: 375px;" autocomplete="off" size="25" 
			maxlength="45"  readonly="readonly" value="<%=accountsMappingVb.getMrlLineCrDesc()%>" id="txtMrlLineCrDesc" name="mrlLineCrDesc" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>
		<td colspan="6" id="tdID"><div id="hrcol"></div></td>
	</tr>
	<tr>
  <td colspan="4" id="tdID"><label style="font-size:12px;padding-bottom: 8px;color: #29ABE1 !important"><message:message code="product"/></label></td>
 </tr>
 	
	<tr>	
		<td nowrap id="tdID"><message:message code="debit"/></td>
		<td id="tdID">
			  <input type="text" style="width: 180px;text-transform: uppercase" autocomplete="off" size="25" 
			  onblur=" fnEnterAlphaNumber(event, this);fnClearProductDr()" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
			  maxlength="8" value="<%=accountsMappingVb.getProductDr()%>" id="txtProductDr" name="productDr" class=" x-form-text x-form-field">
			  <img src="resources/themes/images/nav_screen_23.png" class="magimg" onclick="fnProducts('txtProductDr','txtProductDrDesc','<message:message code='productDebit' />',0)"/>
		</td>
		<td nowrap id="tdID"><message:message code="description" /></td>
		 <td id="tdID">
			<input type="text" style="width: 375px;" autocomplete="off" size="25" 
			maxlength="45"  readonly="readonly" value="<%=accountsMappingVb.getProductDrDesc()%>" id="txtProductDrDesc" name="productDrDesc" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>
		<td nowrap id="tdID"><message:message code="credit"/></td>
		<td id="tdID">
			  <input type="text" style="width: 180px;text-transform: uppercase" autocomplete="off" size="25" 
			  onblur=" fnEnterAlphaNumber(event, this);fnClearProductCr()" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
			  maxlength="8" value="<%=accountsMappingVb.getProductCr()%>" id="txtProductCr" name="productCr" class=" x-form-text x-form-field">
			  <img src="resources/themes/images/nav_screen_23.png" class="magimg" onclick="fnProducts('txtProductCr','txtProductCrDesc','<message:message code='productCredit' />',0)"/>
		</td>
		<td nowrap id="tdID"><message:message code="description" /></td>
		 <td id="tdID">
			<input type="text" style="width: 375px;" autocomplete="off" size="25" 
			maxlength="45"  readonly="readonly" value="<%=accountsMappingVb.getProductCrDesc()%>" id="txtProductCrDesc" name="productCrDesc" class=" x-form-text x-form-field">
		</td>
	</tr>
</table>
	<% if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length() > 0){
		if("F".equalsIgnoreCase(strSeverity)){%>
			<script>
			actionType = '<%=ValidationUtil.isValid(accountsMappingVb.getPreviousActionType())? accountsMappingVb.getPreviousActionType() : actionType%>';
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
				var limit = document.frmAccountMappings.elements.length;
				for (i=0;i<limit;i++) {
					document.frmAccountMappings.elements[i].disabled = true;
				}
			</script>
	<%}}%>
	<%if(("S".equalsIgnoreCase(strSeverity) && actionType!="Clear") || ("F".equalsIgnoreCase(strSeverity) && actionType!="Clear" && actionType!="Add")){ %>
	<script type="text/javascript">
		disableKeyFields(true);
	</script>
	<% }%>
	<script type="text/javascript">
	$(function() {
		$('#txtDateLastBackup').datepick();
	});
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
							<% if (accountsMappingVb.getMaker() != 0){%> <%=accountsMappingVb.getMaker()%> 
							<input type="hidden" name="htxtmainverifier" value="<%=accountsMappingVb.getMaker()%>"/><%}%>					
						</td>
						<td nowrap width="33.3%" style="padding-top:3px;padding-bottom:3px;">
							<b><message:message code="name"/>&nbsp;:&nbsp;&nbsp;</b>
							<% if (accountsMappingVb.getMaker() != 0){%> <%=accountsMappingVb.getMakerName()%> <%}%>
							<input type="hidden" name="makerName" value="<%=accountsMappingVb.getMakerName()%>"/>
						</td>
						<td nowrap style="float: right;padding-top:3px;padding-bottom:3px; padding-right: 10px;">
							<div style="width:190px;text-align: left;">
								<b><message:message code="dateCreated"/>&nbsp;&nbsp;:&nbsp;&nbsp;</b>
								<%=accountsMappingVb.getDateCreation()%>
								<input type="hidden" name="dateCreation" value="<%=accountsMappingVb.getDateCreation()%>"/>
							</div>
						</td>
					</tr>
			</table>
			<table border="0"  cellpadding="0" cellspacing="0"  id="makerTable1" width="98%">
					<tr style="background-color: #C9D8EB;">
					<td nowrap width="43.3%" style="padding-left:10px;padding-top:3px;padding-bottom:3px;">
						<b><message:message code="verifier" />&nbsp;:&nbsp;&nbsp;</b>
						<%if (accountsMappingVb.getVerifier() != 0){%> <%=accountsMappingVb.getVerifier()%> 
						<input type="hidden" name="htxtmainverifier" value="<%=accountsMappingVb.getVerifier()%>"/><%}%>					
					</td>
					<td nowrap width="33.3%" style="padding-top:3px;padding-bottom:3px;">
						<b><message:message code="name" />&nbsp;:&nbsp;&nbsp;</b>
						<% if (accountsMappingVb.getVerifier() != 0){%> <%=accountsMappingVb.getVerifierName()%> <%}%>
						<input type="hidden" name="verifierName" value="<%=accountsMappingVb.getVerifierName()%>"/>
					</td>
					<td nowrap style="float: right;padding-top:3px;padding-bottom:3px; padding-right: 10px;">
						<div style="width:190px;text-align: left;">
							<b><message:message code="dateModified" />&nbsp;:&nbsp;&nbsp;</b>
							<%=accountsMappingVb.getDateLastModified()%>
							<input type="hidden" name="dateLastModified" value="<%=accountsMappingVb.getDateLastModified()%>"/>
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
		<span class="wowwindow-title"><message:message code="acMappingsQuery" /></span>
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