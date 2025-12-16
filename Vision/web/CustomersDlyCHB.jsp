<%@page import="org.apache.derby.iapi.db.OnlineCompress"%>
<%@page import="com.vision.util.ValidationUtil"%>
<%@include file="taglib_includes.jsp" %>
<%@include file="MagnifierFunction.jsp"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@page import="com.vision.wb.CustomersDlyWb"%>
<%@page import="com.vision.wb.VisionVariablesWb"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.vb.CustomersDlyVb"%>
<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<script type="text/javascript" src="js/StringUtils.js"></script>
<%	/* JSP Variables Initialisation */
  	String actionType = "Clear";
  	String strMakerName       = "";
  	String strResult = "";
  	String strSeverity = "S";
  	int Ctr =0;
	String strVerifierName    = "";
	ExceptionCode exceptionCode = null;
	CustomersDlyVb customersDlyVb = null;
	NumSubTabVb vObjNumTab   = null;
	AlphaSubTabVb vObjAlphaTab = null;
	ArrayList statusArrayC = null;
	ArrayList recordIArrayC = null;
	ArrayList visionSbuAC = null;
	ArrayList cbOrgCodeAC = null;
	ArrayList cbEcoActCodeAC = null;
	ArrayList customerIdTypeAC = null;
	ArrayList customerSexAC = null;
	ArrayList creditClassificationAC = null;
	ArrayList externalRiskRatingAC = null;
	ArrayList obligorRiskRatingAC = null;
	ArrayList relatedPartyAC = null;
	ArrayList salesAcquisitionChannelAC = null;
	ArrayList customerTiringAC = null;
	ArrayList customerIndicatorAC = null;
	ArrayList commCityAC = null;
	ArrayList commStateAC = null;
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
			visionSbuAC = (ArrayList) list.get(2);
			cbOrgCodeAC = (ArrayList) list.get(3);
			cbEcoActCodeAC = (ArrayList) list.get(4);
			customerIdTypeAC = (ArrayList) list.get(5);
			customerSexAC = (ArrayList) list.get(6);
			creditClassificationAC = (ArrayList) list.get(7);
			externalRiskRatingAC = (ArrayList) list.get(8);
			obligorRiskRatingAC = (ArrayList) list.get(9);
			relatedPartyAC = (ArrayList) list.get(10);
			salesAcquisitionChannelAC = (ArrayList) list.get(12);
			customerTiringAC = (ArrayList) list.get(11);
			customerIndicatorAC = (ArrayList) list.get(13);
			commCityAC = (ArrayList) list.get(14);
			commStateAC = (ArrayList) list.get(15);
		}		
	}
	if("Clear".equalsIgnoreCase(actionType)){
		customersDlyVb = new CustomersDlyVb();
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
		customersDlyVb = (CustomersDlyVb)exceptionCode.getOtherInfo();
		actionType = exceptionCode.getActionType();
	}
	if(request.getAttribute("QueryResults") != null){
		List queryList = (ArrayList)request.getAttribute("QueryResults");
		actionType = (String)queryList.get(0);
		exceptionCode = (ExceptionCode)queryList.get(1);
		customersDlyVb = (CustomersDlyVb)exceptionCode.getOtherInfo();
		if(exceptionCode.getErrorCode()==16){
			strSeverity = "F";
			strResult = exceptionCode.getErrorMsg();
		}
	}
	String popup  ="";
	%>
<script type="text/javascript" src="js/jquery.dataTables.js"></script>
<script>
var dbStatus = '<%=customersDlyVb.getDbStatus()%>';
screenVerificationReqd = '<%=customersDlyVb.isVerificationRequired()%>';
actionType = '<%=actionType%>';
actionSeverity = 'S';
recordMaker = '<%=customersDlyVb.getMaker()%>';
recordIndicator = '<%=customersDlyVb.getRecordIndicator()%>';
actionSeverity = '<%=strSeverity%>';
function fnUpdateRestrication(){
	if(updateRestriction == "Y"){
		if(stringHasValue(updateRestCountry)){
			document.frmCustomersDly.txtCountry.value = updateRestCountry;
			document.frmCustomersDly.txtCountry.disabled = true;
			$("#imgCountry").removeAttr('onclick');
			$("#imgCountry").css('cursor','default');
		}
		if(stringHasValue(updateRestLeBook)){
			document.frmCustomersDly.txtLeBook.value = updateRestLeBook;
			document.frmCustomersDly.txtLeBook.disabled = true;
			$("#imgLeBook").removeAttr('onclick');
			$("#imgLeBook").css('cursor','default');
		}
		if(stringHasValue(updateRestAccountOfficer)){
			document.frmCustomersDly.txtAccountOfficer.value = updateRestAccountOfficer;
			document.frmCustomersDly.txtAccountOfficer.disabled = true;
		}
		if(stringHasValue(updateRestOucAttribute)){
			document.frmCustomersDly.txtVisionOuc.value = updateRestOucAttribute;
			document.frmCustomersDly.txtVisionOuc.disabled = true;
			$("#imgtxtVisionOuc").removeAttr('onclick');
			$("#imgtxtVisionOuc").css('cursor','default');
		}
		if(stringHasValue(updateRestVisionSbu)){
			document.frmCustomersDly.lstVisionSbu.value  = updateRestVisionSbu;
			document.frmCustomersDly.lstVisionSbu.disabled = true;
		}
		
	}
}
function disableKeyFields(disableValue){
	document.frmCustomersDly.txtCountry.disabled = disableValue;
	document.frmCustomersDly.txtLeBook.disabled = disableValue;	
	document.frmCustomersDly.txtCustomerId.disabled = disableValue;
	if(disableValue == true){
		$("#imgCountry").removeAttr('onclick');
		$("#imgCountry").css('cursor','default');
		$("#imgLeBook").removeAttr('onclick');
		$("#imgLeBook").css('cursor','default');
	}
	if(disableValue == false){
		$("#imgCountry").css('cursor','pointer');
		$("#imgCountry").attr( "onclick", "fnCountryLeBook('txtCountry', 'txtLeBook', '', '<message:message code='countryLEBook' />')");
		$("#imgLeBook").css('cursor','pointer');
		$("#imgLeBook").attr( "onclick", "fnCountryLeBook('txtCountry', 'txtLeBook', '', '<message:message code='countryLEBook' />')");
	}
	document.frmCustomersDly.lstRecordIndicator.disabled = disableValue;
	$('#lstRecordIndicator').trigger("liszt:updated");
}
function fnClear(){
	fnSubmitForm("clearCustomersDly.html","frmCustomersDly");
}
function fnCopy(){
	document.getElementById('idPreviousActionType').value = 'Copy';
	if(document.getElementById("divMakerVerifier1")){
		document.getElementById("divMakerVerifier1").style.display='none';
	}
	fnSetProfile('<%=customersDlyVb.getRecordIndicator() == -1 ? 0 : customersDlyVb.getRecordIndicator()%>','Copy','<%=customersDlyVb.isVerificationRequired()%>','<%=customersDlyVb.getMaker()%>',currentMaker, pAdd, pModify, pDelete, pInquiry, pVerification, actionSeverity);	
	disableKeyFields(false);
	fnUpdateRestrication();
}
var ajx_req1;
function fnQuery(){
	document.getElementById('lightcontentreview').style.display='none';
	document.getElementById('fadecontentreview').style.display='none';
	<%if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length()>0){%>
		sessionStorage.removeItem("popup");
		disableKeyFields(false);
		fnSubmitForm("queryCustomersDly.html","frmCustomersDly");	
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
		queryString = $("#frmCustomersDly").serialize();
	    if(ajx_req1){
		  	ajx_req1.abort();
	   	}
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'queryPopupCustomersDly.html?'+queryString,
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
	var country = '';
	var leBook = '';	
	var customerId = '';
	if(document.getElementById('txtCustomerId')){
		customerId=document.getElementById('txtCustomerId').value;
	}
	if(document.getElementById('txtCountry')){
		country=document.getElementById('txtCountry').value;
	}
	if(document.getElementById('txtLeBook')){
		leBook=document.getElementById('txtLeBook').value;
	}	
	var queryString='';
	queryString=queryString+'customerId='+customerId;
	queryString=queryString+'&country='+country;
	queryString=queryString+'&leBook='+leBook;
	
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
 	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'reviewCustomersDly.html?'+queryString,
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
	if(!stringHasValue(document.getElementById('txtCustomerOpenDate').value)){
		showAlert("<message:message code='openDate' javaScriptEscape='true' />", "<message:message code='alertOpenDate' javaScriptEscape='true' />", "error", 'txtCustomerOpenDate');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtCountry').value)){
		showAlert("<message:message code='country' javaScriptEscape='true' />", "<message:message code='alertCountry' javaScriptEscape='true' />", "error", 'txtCountry');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtLeBook').value)){
		showAlert("<message:message code='leBook' javaScriptEscape='true' />", "<message:message code='alertlebook' javaScriptEscape='true' />", "error", 'txtLeBook');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtCustomerId').value)){
		showAlert("<message:message code='customerId' javaScriptEscape='true' />", "<message:message code='alertCustomerId' javaScriptEscape='true' />", "error", 'txtCustomerId');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtCustomerName').value)){
		showAlert("<message:message code='customerName' javaScriptEscape='true' />", "<message:message code='alertCustomerName' javaScriptEscape='true' />", "error", 'txtCustomerName');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtCustomerAcronym').value)){
		showAlert("<message:message code='customerAccronym' javaScriptEscape='true' />", "<message:message code='alertCustomerAccronym' javaScriptEscape='true' />", "error", 'txtCustomerAcronym');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtVisionOuc').value)){
		showAlert("<message:message code='visionOUC' javaScriptEscape='true' />", "<message:message code='alertVisionOUC' javaScriptEscape='true' />", "error", 'txtVisionOuc');
		return false;
	}
	if(document.getElementById('lstVisionSbu').value =='-1'){
		showAlert("<message:message code='visionSBU' javaScriptEscape='true' />", "<message:message code='alertVisionSBU' javaScriptEscape='true' />", "error", 'lstVisionSbu');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtAccountOfficer').value)){
		showAlert("<message:message code='accountOfficer' javaScriptEscape='true' />", "<message:message code='alertAccountOfficer' javaScriptEscape='true' />", "error", 'txtAccountOfficer');
		return false;
	}
	if(document.getElementById('lstCustomerIdType').value =='-1'){
		showAlert("<message:message code='customerIdType' javaScriptEscape='true' />", "<message:message code='alertCustomerIdType' javaScriptEscape='true' />", "error", 'lstCustomerIdType');
		return false;
	}
	if(document.getElementById('lstCustomerSex').value =='-1'){
		showAlert("<message:message code='customerSex' javaScriptEscape='true' />", "<message:message code='alertCustomerSex' javaScriptEscape='true' />", "error", 'lstCustomerSex');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtNaicsCode').value)){
		showAlert("<message:message code='naicsCode' javaScriptEscape='true' />", "<message:message code='alertNaicsCode' javaScriptEscape='true' />", "error", 'txtNaicsCode');
		return false;
	}
	if(document.getElementById('lstCbOrgCode').value =='-1'){
		showAlert("<message:message code='cbOrgCode' javaScriptEscape='true' />", "<message:message code='alertCbOrgCode' javaScriptEscape='true' />", "error", 'lstCbOrgCode');
		return false;
	}
	if(document.getElementById('lstCbEconomicActCode').value =='-1'){
		showAlert("<message:message code='cbEconomicActCode' javaScriptEscape='true' />", "<message:message code='alertCbEconomicActCode' javaScriptEscape='true' />", "error", 'lstCbEconomicActCode');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtCbDomicile').value)){
		showAlert("<message:message code='cbDomicile' javaScriptEscape='true' />", "<message:message code='alertCbDomicile' javaScriptEscape='true' />", "error", 'txtCbDomicile');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtCbNationality').value)){
		showAlert("<message:message code='cbNationality' javaScriptEscape='true' />", "<message:message code='alertCbNationality' javaScriptEscape='true' />", "error", 'txtCbNationality');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtCbResidence').value)){
		showAlert("<message:message code='cbResidence' javaScriptEscape='true' />", "<message:message code='alertCbResidence' javaScriptEscape='true' />", "error", 'txtCbResidence');
		return false;
	}
	if(document.getElementById('lstRelatedParty').value =='-1'){
		showAlert("<message:message code='relatedParty' javaScriptEscape='true' />", "<message:message code='alertRelatedParty' javaScriptEscape='true' />", "error", 'lstRelatedParty');
		return false;
	}
	if(document.getElementById('lstCustomerIndicator').value =='-1'){
		showAlert("<message:message code='customerIndicator' javaScriptEscape='true' />", "<message:message code='alertCustomerIndicator' javaScriptEscape='true' />", "error", 'lstCustomerIndicator');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtNumOfAccounts').value)){
		showAlert("<message:message code='noOfAccounts' javaScriptEscape='true' />", "<message:message code='alertNoOfAccounts' javaScriptEscape='true' />", "error", 'txtNumOfAccounts');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtPrimaryCid').value)){
		showAlert("<message:message code='primaryCid' javaScriptEscape='true' />", "<message:message code='alertPrimaryCid' javaScriptEscape='true' />", "error", 'txtPrimaryCid');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtParentCid').value)){
		showAlert("<message:message code='parentCid' javaScriptEscape='true' />", "<message:message code='alertParentCid' javaScriptEscape='true' />", "error", 'txtParentCid');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtUltimateParent').value)){
		showAlert("<message:message code='ultimateParent' javaScriptEscape='true' />", "<message:message code='alertUltimateParent' javaScriptEscape='true' />", "error", 'txtUltimateParent');
		return false;
	}
	if(document.getElementById('lstCreditClassification').value =='-1'){
		showAlert("<message:message code='creditClassification' javaScriptEscape='true' />", "<message:message code='alertCreditClassification' javaScriptEscape='true' />", "error", 'lstCreditClassification');
		return false;
	}
	if(document.getElementById('lstExternalRiskRating').value =='-1'){
		showAlert("<message:message code='externalRiskRating' javaScriptEscape='true' />", "<message:message code='alertExternalRiskRating' javaScriptEscape='true' />", "error", 'lstExternalRiskRating');
		return false;
	}
	if(document.getElementById('lstObligorRiskRating').value =='-1'){
		showAlert("<message:message code='obligorRiskRating' javaScriptEscape='true' />", "<message:message code='alertObligorRiskRating' javaScriptEscape='true' />", "error", 'lstObligorRiskRating');
		return false;
	}
	if(document.getElementById('lstCustomerTiering').value =='-1'){
		showAlert("<message:message code='customerTiering' javaScriptEscape='true' />", "<message:message code='alertCustomerTiering' javaScriptEscape='true' />", "error", 'lstCustomerTiering');
		return false;
	}
	if(document.getElementById('lstSalesAcquisitionChannel').value =='-1'){
		showAlert("<message:message code='salesAcquisitionChannel' javaScriptEscape='true' />", "<message:message code='alertSalesAcquisitionChannel' javaScriptEscape='true' />", "error", 'lstSalesAcquisitionChannel');
		return false;
	}
	if(document.getElementById('lstCustomerMask').value =='-1'){
		document.getElementById('lstCustomerMask').value = 'N';
	}
	if(stringHasValue(document.getElementById('txtUltimateParent').value)==""){
		document.getElementById('txtUltimateParent').value="N";
	}
	if(document.getElementById('lstCustomerStatus').value =='-1'){
		document.getElementById('lstCustomerStatus').value = '0';
	}
	return true;
}
function fnAdd(){
	if(fnValidate()){
		if(document.getElementById('lstCustomerStatus').value != 0){
			$.msgBox({
			    title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertAdditionofonlyactiverecordisallowed' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstCustomerStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstCustomerStatus').focus(); }
			});
			return;
		}
		fnSubmitForm("addCustomersDly.html","frmCustomersDly");
	}
}
function fnModify(){
	if(fnValidate()){
		if(dbStatus == 9 && document.getElementById('lstCustomerStatus').value == 9){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertCannotmodifyadeletedrecord' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstCustomerStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstCustomerStatus').focus(); }
			});			
			return false;
		}
		if(document.getElementById('lstRecordIndicator').value == 3){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertDeletePendingrecordscannotbemodified' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstCustomerStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstCustomerStatus').focus(); }
			});
			return false;
		}
		if(document.getElementById('lstCustomerStatus').value == 9){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertDeleteStatuscannotbesetthroughModifyoption' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstCustomerStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstCustomerStatus').focus(); }
			});
			return false;
		}
		if ((!(dbStatus == 0)) && (!(document.getElementById('lstCustomerStatus').value == 0))){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertModifyallowedonlyforActiveRecord' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstCustomerStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstCustomerStatus').focus(); }
			});
			return false;
		}
		if(document.getElementById('lstRecordIndicator').selectedItem && document.getElementById('lstRecordIndicator').value == 2 
				&& document.getElementById('lstCustomerStatus').selectedItem && (document.getElementById('lstCustomerStatus').value == 1 
						|| document.getElementById('lstCustomerStatus').value == 9 || document.getElementById('lstCustomerStatus').value == 2)){
			document.getElementById('lstCustomerStatus').focus();
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertOnlyactiverecordisallowedforAddPending' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstCustomerStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstCustomerStatus').focus(); }
			});
			return false;
		}
		if(document.getElementById('lstRecordIndicator').value == 2 && document.getElementById('lstCustomerStatus').value !=0){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertOnlyactiverecordisallowedforAddPending' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstCustomerStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstCustomerStatus').focus(); }
			});
			return false;
		}
		if(document.getElementById('lstRecordIndicator').selectedItem && document.getElementById('lstRecordIndicator').value == -1 
				&& document.getElementById('lstCustomerStatus').value != 0){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertAdditionofonlyactiverecordisallowed' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstCustomerStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstCustomerStatus').focus(); }
			});
			return false;
		}
		fnSubmitForm("modifyCustomersDly.html","frmCustomersDly");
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
		fnSubmitForm("deleteCustomersDly.html","frmCustomersDly");
	}
}
function fnApprove(){
	if(fnValidate()){
		fnSubmitForm("approveCustomersDly.html","frmCustomersDly");
	}
}
function fnReject(){
	if(fnValidate()){
		fnSubmitForm("rejectCustomersDly.html","frmCustomersDly");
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
function fnCountryLocal(txtCurrentCountry, txtCurrentCountryDesc,title){
	var query = "SELECT COUNTRY, COUNTRY_DESCRIPTION FROM COUNTRIES WHERE COUNTRY_STATUS = 0";
	var currentCountry = document.getElementById(txtCurrentCountry).value;
	if(stringHasValue(currentCountry)){
		query =  query+" AND COUNTRY LIKE ___"+currentCountry+"---! ";
	}
	query = query + " ORDER BY COUNTRY";
	fnQueryString(txtCurrentCountry, '' , txtCurrentCountryDesc, "<message:message code='country'/>", "<message:message code='description'/>", '', title, query, 0);	
}
function fnSubmitVT(){
	sessionStorage.removeItem("popup");
	var output=document.getElementById('lightcontent').innerHTML;
	sessionStorage.setItem("popup",output);
	fnSubmitForm("queryCustomersDly.html","frmCustomersDly");
}
function fnClearVisionOUC(){
	if(!stringHasValue(document.getElementById('txtVisionOuc').value)){
		document.getElementById('txtVisionOucDesc').value = "";	
	}
}
function fnClearAoBackup(){
	if(!stringHasValue(document.getElementById('txtAoBackUp').value)){
		document.getElementById('txtAoBackUpName').value = "";	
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
<form  action="post" name="frmCustomersDly" id="frmCustomersDly">
<input type="hidden" id="popup" name="popup"/>
<input type="hidden" id="idPreviousActionType" name="previousActionType"/>
<input type="hidden" name="dateCreation" value="<%=customersDlyVb.getDateCreation()%>"/>
<input type="hidden" name="dateLastModified" value="<%=customersDlyVb.getDateLastModified()%>"/>
<input type="hidden" name="maker" value="<%=customersDlyVb.getMaker()%>"/>
<input type="hidden" name="verifier" value="<%=customersDlyVb.getVerifier()%>"/>

<table border="0"  id="tableID"  width="100%" cellpadding="0" cellspacing="1">
<tbody>
	<tr>
		<td nowrap><message:message code="recordIndicator" /></td>
		<td>
	       <select name="recordIndicator" id="lstRecordIndicator" style="width:308px;" class='chosen-select'>
	       <option value="-1"><message:message code="select" /></option>
	       <% for (Ctr = 0; Ctr < recordIArrayC.size(); Ctr++){
				vObjNumTab = (NumSubTabVb) recordIArrayC.get(Ctr);
				if (customersDlyVb.getRecordIndicator()== vObjNumTab.getNumSubTab()){%>
				<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
				<%}else{%>
				<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
				<%}}%>
				</select>
		</td>
	<td nowrap ><message:message code="status" /></td>
		<td>
				<select  name="customerStatus" id="lstCustomerStatus" style="width:308px;" class='chosen-select'>
				<option  value="-1"><message:message code="select" /></option>
				<% for (Ctr = 0; Ctr < statusArrayC.size(); Ctr++){
					vObjNumTab = (NumSubTabVb) statusArrayC.get(Ctr);
					if (customersDlyVb.getCustomerStatus()== vObjNumTab.getNumSubTab()){%>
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
			<input type="text" style="width: 300px;text-transform: uppercase" autocomplete="off" size="25" 
			onblur="fnEnterOnlyAlpha(event, this);" onkeyup="return fnEnterOnlyAlpha(event,this);" onkeypress="return fnEnterOnlyAlpha(event,this);" 
			maxlength="2" value="<%=customersDlyVb.getCountry()%>" id="txtCountry" name="country" class=" x-form-text x-form-field">
			<img src="resources/themes/images/nav_screen_23.png" id="imgCountry" class="magimg" onclick="fnCountryLeBook('txtCountry', 'txtLeBook', '', '<message:message code='countryLEBook' />')" />

		</td>
		<td nowrap id="tdID"><message:message code="leBook" />&nbsp;<span style="color:red;">*</span></td>
		 <td id="tdID">
			<input type="text" style="width: 300px;text-transform: uppercase" autocomplete="off" size="25" 
			onblur="blockNonNumbers(this, event, false, false);" onKeypress="return blockNonNumbers(this, event, false, false);" 
			maxlength="2" value="<%=customersDlyVb.getLeBook()%>" id="txtLeBook" name="leBook" class=" x-form-text x-form-field">
			<img src="resources/themes/images/nav_screen_23.png" id="imgLeBook" class="magimg" onclick="fnCountryLeBook('txtCountry', 'txtLeBook', '', '<message:message code='countryLEBook' />')" />
		</td>
	</tr>
	<tr>
		<td nowrap id="tdID"><message:message code="customerId" />&nbsp;<span style="color:red;">*</span></td>
		 <td id="tdID">
			<input type="text" style="width: 300px;text-transform: uppercase" autocomplete="off" 
			size="25" onblur="fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
			maxlength="14" value="<%=customersDlyVb.getCustomerId()%>" id="txtCustomerId" name="customerId" class=" x-form-text x-form-field">
		</td>
		<td nowrap id="tdID"><message:message code="customerName" /></td>
		 <td id="tdID">
			<input type="text" style="width: 300px" autocomplete="off" 
			size="25" maxlength="80" value="<%=customersDlyVb.getCustomerName()%>" id="txtCustomerName" name="customerName" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>
		<td nowrap id="tdID"><message:message code="customerAccronym" /></td>
		 <td id="tdID">
			<input type="text" style="width: 300px" autocomplete="off" 
			size="25" maxlength="25" value="<%=customersDlyVb.getCustomerAcronym()%>" id="txtCustomerAcronym" name="customerAcronym" class=" x-form-text x-form-field">
		</td>
		<td nowrap id="tdID"><message:message code="openDate" /></td>
		  <td id="tdID">
			<input class=" x-form-text x-form-field" type="text"  autocomplete="off" style="width: 300px;" value="<%=customersDlyVb.getCustomerOpenDate()%>"
			 name="customerOpenDate" id="txtCustomerOpenDate" maxlength=10>
		</td>
	</tr>
	<tr>	
		<td nowrap id="tdID"><message:message code="visionOUC" /></td>
		 <td id="tdID">
			<input type="text" style="width: 300px;text-transform: uppercase" autocomplete="off" size="25" 
			onblur="fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
			maxlength="10" value="<%=customersDlyVb.getVisionOuc()%>" id="txtVisionOuc" name="visionOuc" class=" x-form-text x-form-field">
			<img src="resources/themes/images/nav_screen_23.png" id='imgtxtVisionOuc' class="magimg" onclick="fnVisionOuc('txtVisionOuc','','txtCountry','txtLeBook','<message:message code='visionOUC' />')"/>
		</td>
		<td nowrap id="tdID"><message:message code="visionSBU" /></td>
		<td id="tdID">
			<select  name="visionSbu" id="lstVisionSbu" style="width:308px;" class='chosen-select'>
			<option  value="-1"><message:message code="select" /></option>
			<% for (Ctr = 0; Ctr < visionSbuAC.size(); Ctr++){
				vObjAlphaTab = (AlphaSubTabVb) visionSbuAC.get(Ctr);
				if (customersDlyVb.getVisionSbu().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
					<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}else{%>
					<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}}%>
			</select>
		</td>
	</tr>
	<tr>
		<td nowrap id="tdID"><message:message code="accountOfficer" /></td>
		<td id="tdID">
			<input type="text" style="width: 300px;text-transform: uppercase" autocomplete="off" 
			size="25" onblur="fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
			maxlength="15" value="<%=customersDlyVb.getAccountOfficer()%>" id="txtAccountOfficer" name="accountOfficer" class=" x-form-text x-form-field">
			<img src="resources/themes/images/nav_screen_23.png" class="magimg" onclick="fnAccountOfficer('txtAccountOfficer', '', 'txtCountry', 'txtLeBook', '<message:message code='accountOfficer' />')"/>
		</td>
		<td nowrap id="tdID"><message:message code="customerMask" /></td>
		 <td id="tdID">
			 <select class='chosen-select' id="lstCustomerMask" name="customerMask" style="width:308px;" >
              <option selected value="-1" ><message:message code="select" /></option>
 	           <option  value = "Y" <%if("Y".equalsIgnoreCase(customersDlyVb.getCustomerMask()) && "Clear".equalsIgnoreCase(actionType) != true){ %> selected <%} %> ><message:message code="yes" /></option>
		       <option value = "N" <%if("N".equalsIgnoreCase(customersDlyVb.getCustomerMask()) && "Clear".equalsIgnoreCase(actionType) != true){ %> selected <%} %> ><message:message code="no" /></option>				
			 </select>
		</td>
	</tr>
	<tr>
		<td colspan="6" id="tdID"><hr id="hrcol"></td>
	</tr>
	<tr>
	<td nowrap id="tdID"><message:message code="customerIdType"/></td>
		<td id="tdID">
			<select  name="customerIdType" id="lstCustomerIdType" style="width:308px;" class='chosen-select'>
			<option  value="-1"><message:message code="select" /></option>
			<% for (Ctr = 0; Ctr < customerIdTypeAC.size(); Ctr++){
				vObjAlphaTab = (AlphaSubTabVb) customerIdTypeAC.get(Ctr);
				if (customersDlyVb.getCustomerIdType().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
					<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}else{%>
					<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}}%>
			</select>
		</td>
		<td nowrap id="tdID"><message:message code="idDetails" /></td>
		 <td id="tdID">
			<input type="text" style="width: 300px" autocomplete="off" 
			size="25" maxlength="20" value="<%=customersDlyVb.getIdDetails()%>" id="txtIdDetails" name="idDetails" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>
	<td nowrap id="tdID"><message:message code="customerSex"/></td>
		<td id="tdID">
			<select  name="customerSex" id="lstCustomerSex" style="width:308px;" class='chosen-select'>
			<option  value="-1"><message:message code="select" /></option>
			<% for (Ctr = 0; Ctr < customerSexAC.size(); Ctr++){
				vObjAlphaTab = (AlphaSubTabVb) customerSexAC.get(Ctr);
				if (customersDlyVb.getCustomerSex().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
					<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}else{%>
					<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}}%>
			</select>
	</td>
	<td nowrap id="tdID"><message:message code="naicsCode" /></td>
		 <td id="tdID">
			<input type="text" style="width: 300px" autocomplete="off" size="25" 
			onblur="blockNonNumbers(this, event, false, false);" onKeypress="return blockNonNumbers(this, event, false, false);" 
			maxlength="6" value="<%=customersDlyVb.getNaicsCode()%>" id="txtNaicsCode" name="naicsCode" class=" x-form-text x-form-field">
			<img src="resources/themes/images/nav_screen_23.png" class="magimg" onclick="fnNaicsCodes('txtNaicsCode', '', '<message:message code='naicsCode' />')"/>
	</td>
	</tr>
	<tr>
	<td nowrap id="tdID"><message:message code="cbOrgCode"/></td>
		<td id="tdID">
			<select  name="cbOrgCode" id="lstCbOrgCode" style="width:308px;" class='chosen-select'>
			<option  value="-1"><message:message code="select" /></option>
			<% for (Ctr = 0; Ctr < cbOrgCodeAC.size(); Ctr++){
				vObjAlphaTab = (AlphaSubTabVb) cbOrgCodeAC.get(Ctr);
				if (customersDlyVb.getCbOrgCode().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
					<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}else{%>
					<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}}%>
			</select>
	</td>
	<td nowrap id="tdID"><message:message code="cbEconomicActCode"/></td>
		<td id="tdID">
			<select  name="cbEconomicActCode" id="lstCbEconomicActCode" style="width:308px;" class='chosen-select'>
			<option  value="-1"><message:message code="select" /></option>
			<% for (Ctr = 0; Ctr < cbEcoActCodeAC.size(); Ctr++){
				vObjAlphaTab = (AlphaSubTabVb) cbEcoActCodeAC.get(Ctr);
				if (customersDlyVb.getCbEconomicActCode().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
					<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}else{%>
					<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}}%>
			</select>
	</td>
	</tr>
	<tr>
		<td nowrap id="tdID"><message:message code="cbDomicile" /></td>
		 <td id="tdID">
			<input type="text" style="width: 300px;text-transform: uppercase" autocomplete="off" 
			size="25" onblur="fnEnterOnlyAlpha(event, this);" onkeyup="return fnEnterOnlyAlpha(event,this);" onkeypress="return fnEnterOnlyAlpha(event,this);" 
			maxlength="2" value="<%=customersDlyVb.getCbDomicile()%>" id="txtCbDomicile" name="cbDomicile" class=" x-form-text x-form-field">
			<img src="resources/themes/images/nav_screen_23.png" class="magimg" onclick="fnCountryLocal('txtCbDomicile', '','<message:message code='cbDomicile' />')"/>
		</td>
		<td nowrap id="tdID"><message:message code="cbNationality" /></td>
		 <td id="tdID">
			<input type="text" style="width: 300px;text-transform: uppercase" autocomplete="off" 
			size="25" onblur="fnEnterOnlyAlpha(event, this);" onkeyup="return fnEnterOnlyAlpha(event,this);" onkeypress="return fnEnterOnlyAlpha(event,this);" 
			maxlength="2" value="<%=customersDlyVb.getCbNationality()%>" id="txtCbNationality" name="cbNationality" class=" x-form-text x-form-field">
			<img src="resources/themes/images/nav_screen_23.png" class="magimg" onclick="fnCountryLocal('txtCbNationality', '','<message:message code='cbNationality' />')"/>
		</td>
	</tr>
	<tr>
		<td nowrap id="tdID"><message:message code="cbResidence" /></td>
		 <td id="tdID">
			<input type="text" style="width: 300px;text-transform: uppercase" autocomplete="off" 
			size="25" onblur="fnEnterOnlyAlpha(event, this);" onkeyup="return fnEnterOnlyAlpha(event,this);" onkeypress="return fnEnterOnlyAlpha(event,this);" 
			maxlength="2" value="<%=customersDlyVb.getCbResidence()%>" id="txtCbResidence" name="cbResidence" class=" x-form-text x-form-field">
			<img src="resources/themes/images/nav_screen_23.png" class="magimg" onclick="fnCountryLocal('txtCbResidence', '','<message:message code='cbResidence' />')"/>
		</td>
	</tr>
	<tr>
		<td colspan="6" id="tdID"><hr id="hrcol"></td>
	</tr>
	<tr>
		<td id="tdID" nowrap><message:message code="majorPartyIndicator"/></td>
			<td id="tdID"> 
		       	<input type="radio" onClick="checkBoxDisableNo(this);" onChange="checkBoxDisableNo(this)" name="cbMajorPartyIndicator" id="txtCbMajorPartyIndicator_yes" <%if("y".equalsIgnoreCase(customersDlyVb.getCbMajorPartyIndicator())){ %>checked="checked" value="Y"<%}%>>
		        <label for="txtCbMajorPartyIndicator_yes"><span></span><message:message code="yes"/></label>
		       	<input type="radio" onClick="checkBoxDisableYes(this);" onChange="checkBoxDisableYes(this)" name="cbMajorPartyIndicator" id="txtCbMajorPartyIndicator_no" <%if(!"y".equalsIgnoreCase(customersDlyVb.getCbMajorPartyIndicator())){ %>checked="checked" value="N"<%}%>>
		        <label for="txtCbMajorPartyIndicator_no"><span></span><message:message code="no"/></label>
		</td>
		<td nowrap id="tdID"><message:message code="relatedParty"/></td>
		<td id="tdID">
			<select  name="relatedParty" id="lstRelatedParty" style="width:308px;" class='chosen-select'>
			<option value="-1"><message:message code="select" /></option>
			<% for (Ctr = 0; Ctr < relatedPartyAC.size(); Ctr++){
				vObjAlphaTab = (AlphaSubTabVb) relatedPartyAC.get(Ctr);
				if (customersDlyVb.getRelatedParty().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
					<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}else{%>
					<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}}%>
			</select>
	</td>
	</tr>
	<tr>
	<td nowrap id="tdID"><message:message code="customerIndicator"/></td>
		<td id="tdID">
			<select  name="customerIndicator" id="lstCustomerIndicator" style="width:308px;" class='chosen-select'>
			<option value="-1"><message:message code="select" /></option>
			<% for (Ctr = 0; Ctr < customerIndicatorAC.size(); Ctr++){
				vObjAlphaTab = (AlphaSubTabVb) customerIndicatorAC.get(Ctr);
				if (customersDlyVb.getCustomerIndicator().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
					<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}else{%>
					<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}}%>
			</select>
	</td>
	<td nowrap id="tdID"><message:message code="noOfAccounts" /></td>
		 <td id="tdID">
			<input type="text" style="width: 300px;text-align: right;" autocomplete="off" 
			onblur="blockNonNumbers(this, event, false, false);" onKeypress="return blockNonNumbers(this, event, false, false);"
			size="25" maxlength="4" value="<%=customersDlyVb.getNumOfAccounts()%>" id="txtNumOfAccounts" name="numOfAccounts" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>
	<td nowrap id="tdID"><message:message code="globalCustomerId" /></td>
		 <td id="tdID">
			<input type="text" style="width: 300px;text-transform: uppercase" autocomplete="off" 
			onblur="fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);"
			size="25" maxlength="18" value="<%=customersDlyVb.getGlobalCustomerId()%>" id="txtGlobalCustomerId" name="globalCustomerId" class=" x-form-text x-form-field">
		</td>
		<td nowrap id="tdID"><message:message code="primaryCid" /></td>
		 <td id="tdID">
			<input type="text" style="width: 300px;text-transform: uppercase" autocomplete="off" 
			size="25" onblur="fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
			maxlength="14" value="<%=customersDlyVb.getPrimaryCid()%>" id="txtPrimaryCid" name="primaryCid" class=" x-form-text x-form-field">
			<img src="resources/themes/images/nav_screen_23.png" class="magimg" onclick="fnCustomers('txtPrimaryCid', '','txtCountry','txtLeBook', '<message:message code='primaryCid' />')"/>
		</td>
	</tr>
	<tr>
		<td nowrap id="tdID"><message:message code="parentCid" /></td>
		 <td id="tdID">
			<input type="text" style="width: 300px;text-transform: uppercase" autocomplete="off" 
			size="25" onblur="fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
			maxlength="14" value="<%=customersDlyVb.getParentCid()%>" id="txtParentCid" name="parentCid" class=" x-form-text x-form-field">
			<img src="resources/themes/images/nav_screen_23.png" class="magimg" onclick="fnCustomers('txtParentCid', '','txtCountry','txtLeBook', '<message:message code='parentCid' />')"/>
		</td>
		<td nowrap id="tdID"><message:message code="ultimateParent" /></td>
		 <td id="tdID">
			<input type="text" style="width: 300px;text-transform: uppercase" autocomplete="off" 
			size="25" onblur="fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
			maxlength="14" value="<%=customersDlyVb.getUltimateParent()%>" id="txtUltimateParent" name="ultimateParent" class=" x-form-text x-form-field">
			<img src="resources/themes/images/nav_screen_23.png" class="magimg" onclick="fnCustomers('txtUltimateParent', '','txtCountry','txtLeBook', '<message:message code='ultimateParent' />')"/>
		</td>
	</tr>
	<tr>
		<td nowrap id="tdID"><message:message code="customerHierarchy1" /></td>
		 <td id="tdID">
			<input type="text" style="width: 300px;text-transform: uppercase" autocomplete="off" 
			size="25" onblur="fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
			maxlength="11" value="<%=customersDlyVb.getCustomerHierarchy1()%>" id="txtCustomerHierarchy1" name="customerHierarchy1" class=" x-form-text x-form-field">
			<img src="resources/themes/images/nav_screen_23.png" class="magimg" onclick="fnCustomerAttributes('txtCustomerHierarchy1', '', '<message:message code='customerHierarchy1' />')"/>
		</td>
		<td nowrap id="tdID"><message:message code="customerHierarchy2" /></td>
		 <td id="tdID">
			<input type="text" style="width: 300px;text-transform: uppercase" autocomplete="off" 
			size="25" onblur="fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
			maxlength="11" value="<%=customersDlyVb.getCustomerHierarchy2()%>" id="txtCustomerHierarchy2" name="customerHierarchy2" class=" x-form-text x-form-field">
			<img src="resources/themes/images/nav_screen_23.png" class="magimg" onclick="fnCustomerAttributes('txtCustomerHierarchy2', '', '<message:message code='customerHierarchy2' />')"/>
		</td>
	</tr>
	<tr>
		<td nowrap id="tdID"><message:message code="customerHierarchy3" /></td>
		 <td id="tdID">
			<input type="text" style="width: 300px;text-transform: uppercase" autocomplete="off" 
			size="25" onblur="fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
			maxlength="11" value="<%=customersDlyVb.getCustomerHierarchy3()%>" id="txtCustomerHierarchy3" name="customerHierarchy3" class=" x-form-text x-form-field">
			<img src="resources/themes/images/nav_screen_23.png" class="magimg" onclick="fnCustomerAttributes('txtCustomerHierarchy3', '', '<message:message code='customerHierarchy3' />')"/>
		</td>
		<td nowrap id="tdID"><message:message code="customerAttribute1" /></td>
		 <td id="tdID">
			<input type="text" style="width: 300px;text-transform: uppercase" autocomplete="off" 
			size="25" onblur="fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
			maxlength="11" value="<%=customersDlyVb.getCustomerAttribute1()%>" id="txtCustomerAttribute1" name="customerAttribute1" class=" x-form-text x-form-field">
			<img src="resources/themes/images/nav_screen_23.png" class="magimg" onclick="fnCustomerAttributes('txtCustomerAttribute1', '', '<message:message code='customerAttribute1' />')"/>
		</td>
	</tr>
	<tr>
		<td nowrap id="tdID"><message:message code="customerAttribute2" /></td>
		 <td id="tdID">
			<input type="text" style="width: 300px;text-transform: uppercase" autocomplete="off" 
			size="25" onblur="fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
			maxlength="11" value="<%=customersDlyVb.getCustomerAttribute2()%>" id="txtCustomerAttribute2" name="customerAttribute2" class=" x-form-text x-form-field">
			<img src="resources/themes/images/nav_screen_23.png" class="magimg" onclick="fnCustomerAttributes('txtCustomerAttribute2', '', '<message:message code='customerAttribute2' />')"/>
		</td>
		<td nowrap id="tdID"><message:message code="customerAttribute3" /></td>
		 <td id="tdID">
			<input type="text" style="width: 300px;text-transform: uppercase" autocomplete="off" 
			size="25" onblur="fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
			maxlength="11" value="<%=customersDlyVb.getCustomerAttribute3()%>" id="txtCustomerAttribute3" name="customerAttribute3" class=" x-form-text x-form-field">
			<img src="resources/themes/images/nav_screen_23.png" class="magimg" onclick="fnCustomerAttributes('txtCustomerAttribute3', '', '<message:message code='customerAttribute3' />')"/>
		</td>
	</tr>
	<tr>
	<tr>
		<td nowrap id="tdID"><message:message code="creditClassification"/></td>
		<td id="tdID">
			<select  name="creditClassification" id="lstCreditClassification" style="width:308px;" class='chosen-select'>
			<option value="-1"><message:message code="select" /></option>
			<% for (Ctr = 0; Ctr < creditClassificationAC.size(); Ctr++){
				vObjAlphaTab = (AlphaSubTabVb) creditClassificationAC.get(Ctr);
				if (customersDlyVb.getCreditClassification().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
					<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}else{%>
					<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}}%>
			</select>
		</td>
		<td nowrap id="tdID"><message:message code="externalRiskRating"/></td>
		<td id="tdID">
			<select  name="externalRiskRating" id="lstExternalRiskRating" style="width:308px;" class='chosen-select'>
			<option  value="-1"><message:message code="select" /></option>
			<% for (Ctr = 0; Ctr < externalRiskRatingAC.size(); Ctr++){
				vObjAlphaTab = (AlphaSubTabVb) externalRiskRatingAC.get(Ctr);
				if (customersDlyVb.getExternalRiskRating().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
					<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}else{%>
					<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}}%>
			</select>
		</td>
	</tr>
	<tr>
		<td nowrap id="tdID"><message:message code="obligorRiskRating"/></td>
		<td id="tdID">
			<select  name="obligorRiskRating" id="lstObligorRiskRating" style="width:308px;" class='chosen-select'>
			<option  value="-1"><message:message code="select" /></option>
			<% for (Ctr = 0; Ctr < obligorRiskRatingAC.size(); Ctr++){
				vObjAlphaTab = (AlphaSubTabVb) obligorRiskRatingAC.get(Ctr);
				if (customersDlyVb.getObligorRiskRating().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
					<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}else{%>
					<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}}%>
			</select>
		</td>
		<td nowrap id="tdID"><message:message code="customerTiering"/></td>
		<td id="tdID">
			<select  name="customerTiering" id="lstCustomerTiering" style="width:308px;"  class='chosen-select'>
			<option value="-1"><message:message code="select" /></option>
			<% for (Ctr = 0; Ctr < customerTiringAC.size(); Ctr++){
				vObjAlphaTab = (AlphaSubTabVb) customerTiringAC.get(Ctr);
				if (customersDlyVb.getCustomerTiering().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
					<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}else{%>
					<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}}%>
			</select>
		</td>
	</tr>
	<tr>
		<td colspan="6" id="tdID"><hr id="hrcol"></td>
	</tr>
	<tr>
		<td nowrap id="tdID"><message:message code="crossSaleReferralId" /></td>
		 <td id="tdID">
			<input type="text" style="width: 300px" autocomplete="off" 
			size="25" maxlength="20" value="<%=customersDlyVb.getCrosssaleReferId()%>" id="txtCrossSaleReferralId" name="crosssaleReferId" class=" x-form-text x-form-field">
		</td>
		<td nowrap id="tdID"><message:message code="salesAcquisitionChannel"/></td>
		<td id="tdID">
			<select  name="salesAcquisitionChannel" id="lstSalesAcquisitionChannel" style="width:308px;"  class='chosen-select'>
			<option  value="-1"><message:message code="select" /></option>
			<% for (Ctr = 0; Ctr < salesAcquisitionChannelAC.size(); Ctr++){
				vObjAlphaTab = (AlphaSubTabVb) salesAcquisitionChannelAC.get(Ctr);
				if (customersDlyVb.getSalesAcquisitionChannel().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
					<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}else{%>
					<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}}%>
			</select>
		</td>
	</tr>
	<tr>
		<td nowrap id="tdID"><message:message code="marketingCampaign" /></td>
		 <td id="tdID">
			<input type="text" style="width: 300px" autocomplete="off" 
			size="25" maxlength="20" value="<%=customersDlyVb.getMarketingCampaign()%>" id="txtMarketingCampaign" name="marketingCampaign" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>
		<td colspan="6" id="tdID"><hr id="hrcol"></td>
	</tr>
	<tr>
		<td nowrap id="tdID"><message:message code="commAddress1" /></td>
		 <td id="tdID">
			<input type="text" style="width: 300px" autocomplete="off" 
			size="25" maxlength="45" value="<%=customersDlyVb.getCommAddress1()%>" id="txtCommAddress1" name="commAddress1" class=" x-form-text x-form-field">
		</td>
		<td nowrap id="tdID"><message:message code="commAddress2" /></td>
		 <td id="tdID">
			<input type="text" style="width: 300px" autocomplete="off" 
			size="25" maxlength="45" value="<%=customersDlyVb.getCommAddress2()%>" id="txtCommAddress2" name="commAddress2" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>
		<td nowrap id="tdID"><message:message code="commCity"/></td>
		<td id="tdID">
			<select  name="commCity" id="lstCommCity" style="width:308px;" class='chosen-select'>
			<option  value="-1"><message:message code="select" /></option>
			<% for (Ctr = 0; Ctr < commCityAC.size(); Ctr++){
				vObjAlphaTab = (AlphaSubTabVb) commCityAC.get(Ctr);
				if (customersDlyVb.getCommCity().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
					<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}else{%>
					<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}}%>
			</select>
		</td>
		<td nowrap id="tdID"><message:message code="commState"/></td>
		<td id="tdID">
			<select  name="commState" id="lstCommState" style="width:308px;"  class='chosen-select'>
			<option value="-1"><message:message code="select" /></option>
			<% for (Ctr = 0; Ctr < commStateAC.size(); Ctr++){
				vObjAlphaTab = (AlphaSubTabVb) commStateAC.get(Ctr);
				if (customersDlyVb.getCommState().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
					<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}else{%>
					<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}}%>
			</select>
		</td>
	</tr>
	<tr>
		<td nowrap id="tdID"><message:message code="commPinCode" /></td>
		 <td id="tdID">
			<input type="text" style="width: 300px" autocomplete="off"
			onblur="blockNonNumbers(this, event, false, false);" onKeypress="return blockNonNumbers(this, event, false, false);" 
			size="25" maxlength="6" value="<%=customersDlyVb.getCommPinCode()%>" id="txtCommPinCode" name="commPinCode" class=" x-form-text x-form-field">
		</td>
		<td nowrap id="tdID"><message:message code="phoneNumber" /></td>
		 <td id="tdID">
			<input type="text" style="width: 300px;text-transform: uppercase;" autocomplete="off" 
			onblur="blockNonNumbers(this, event, false, false);" onKeypress="return blockNonNumbers(this, event, false, false);"
			size="25" maxlength="15" value="<%=customersDlyVb.getPhoneNumber()%>" id="txtPhoneNumber" name="phoneNumber" class=" x-form-text x-form-field">
		</td>
	</tr>
</table>
	<% if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length() > 0){
		if("F".equalsIgnoreCase(strSeverity)){%>
			<script>
			actionType = '<%=ValidationUtil.isValid(customersDlyVb.getPreviousActionType())? customersDlyVb.getPreviousActionType() : actionType%>';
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
				var limit = document.frmCustomersDly.elements.length;
				for (i=0;i<limit;i++) {
					document.frmCustomersDly.elements[i].disabled = true;
				}
			</script>
	<%}}%>
	<% if(!"Clear".equalsIgnoreCase(actionType) && !"Add".equalsIgnoreCase(actionType)){%>
	<script type="text/javascript">
		disableKeyFields(true);
	</script>
	<% }%>
	<script type="text/javascript">
	$(function() {
		$('#txtCustomerOpenDate').datepick();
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
							<% if (customersDlyVb.getMaker() != 0){%> <%=customersDlyVb.getMaker()%> 
							<input type="hidden" name="htxtmainverifier" value="<%=customersDlyVb.getMaker()%>"/><%}%>					
						</td>
						<td nowrap width="33.3%" style="padding-top:3px;padding-bottom:3px;">
							<b><message:message code="name"/>&nbsp;:&nbsp;&nbsp;</b>
							<% if (customersDlyVb.getMaker() != 0){%> <%=customersDlyVb.getMakerName()%> <%}%>
							<input type="hidden" name="makerName" value="<%=customersDlyVb.getMakerName()%>"/>
						</td>
						<td nowrap style="float: right;padding-top:3px;padding-bottom:3px; padding-right: 10px;">
							<div style="width:190px;text-align: left;">
								<b><message:message code="dateCreated"/>&nbsp;&nbsp;:&nbsp;&nbsp;</b>
								<%=customersDlyVb.getDateCreation()%>
								<input type="hidden" name="dateCreation" value="<%=customersDlyVb.getDateCreation()%>"/>
							</div>
						</td>
					</tr>
			</table>
			<table border="0"  cellpadding="0" cellspacing="0"  id="makerTable1" width="98%">
					<tr style="background-color: #C9D8EB;">
					<td nowrap width="43.3%" style="padding-left:10px;padding-top:3px;padding-bottom:3px;">
						<b><message:message code="verifier" />&nbsp;:&nbsp;&nbsp;</b>
						<%if (customersDlyVb.getVerifier() != 0){%> <%=customersDlyVb.getVerifier()%> 
						<input type="hidden" name="htxtmainverifier" value="<%=customersDlyVb.getVerifier()%>"/><%}%>					
					</td>
					<td nowrap width="33.3%" style="padding-top:3px;padding-bottom:3px;">
						<b><message:message code="name" />&nbsp;:&nbsp;&nbsp;</b>
						<% if (customersDlyVb.getVerifier() != 0){%> <%=customersDlyVb.getVerifierName()%> <%}%>
						<input type="hidden" name="verifierName" value="<%=customersDlyVb.getVerifierName()%>"/>
					</td>
					<td nowrap style="float: right;padding-top:3px;padding-bottom:3px; padding-right: 10px;">
						<div style="width:190px;text-align: left;">
							<b><message:message code="dateModified" />&nbsp;:&nbsp;&nbsp;</b>
							<%=customersDlyVb.getDateLastModified()%>
							<input type="hidden" name="dateLastModified" value="<%=customersDlyVb.getDateLastModified()%>"/>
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
		<div id="show_hide" title="<message:message code="clickToMinimize"/>"  style="margin-top:5px;cursor:pointer;" class="x-tool x-tool-toggle "></div>
		<span class="wowwindow-title"><message:message code="customersDlyQuery" /></span>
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