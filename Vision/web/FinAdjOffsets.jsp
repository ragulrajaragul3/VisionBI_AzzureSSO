<%@page import="com.vision.util.ValidationUtil"%>
<%@include file="taglib_includes.jsp"%>
<%@include file="MagnifierFunction.jsp"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@page import="com.vision.wb.FinAdjOffsetsWb"%>
<%@page import="com.vision.wb.VisionVariablesWb"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.vb.FinAdjOffsetsVb"%>
<%@page import="com.vision.vb.MrlAttributeLevelsVb"%>
<%@page import="com.vision.vb.FrlAttributeLevelsVb"%>
<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@page import="com.vision.vb.VisionUsersVb"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@include file="StringUtils.jsp"%>
<%@ page errorPage="error.jsp" session="true"
	import="com.*, java.util.*, java.text.*"%>
<%
	/* JSP Variables Initialisation */
	String actionType = "Clear";
	Boolean errorLable = false; 
	String strMakerName = "";
	String strResult = "";
	String strSeverity = "S";
	VisionUsersVb visionUsersVb = new VisionUsersVb();
	int Ctr = 0;
	String strVerifierName = "";
	ExceptionCode exceptionCode = null;
	FinAdjOffsetsVb finAdjOffsetsVb = null;
	NumSubTabVb vObjNumTab = null;
	AlphaSubTabVb vObjAlphaTab = null;
	FrlAttributeLevelsVb frlAttributeLevelsVb = null;
	ArrayList statusArrayC = null;
	ArrayList recordIArrayC = null;
	ArrayList postedStatusArrayC = null;
	ArrayList offsetTypeArrayC = null;
	ArrayList faReasonCodeArrayC = null;
	ArrayList currencyOffsetAC = null;
	ArrayList offsetFactorAC = null;
	ArrayList balTypeArrayC = null;
	ArrayList attributesFrlArrayC = null;
	ArrayList attributesMrlArrayC = null;
	HttpSession httpses = request.getSession();
	int queryPopupLength = -1;
	if(session.getAttribute("userDetails")!=null)
		visionUsersVb = (VisionUsersVb)session.getAttribute("userDetails");
	if (session.getAttribute("QueryPopupResult") != null) {
		String listResult = (String) session
				.getAttribute("QueryPopupResult");
		queryPopupLength = Integer.parseInt(listResult);
	}
	if (httpses.getAttribute("pageLoadValues") != null) {
		List list = (ArrayList) httpses.getAttribute("pageLoadValues");
		if (list != null && list.size() > 0) {
			statusArrayC = (ArrayList) list.get(0);
			recordIArrayC = (ArrayList) list.get(1);
			offsetTypeArrayC = (ArrayList) list.get(2);
			faReasonCodeArrayC = (ArrayList) list.get(3);
			balTypeArrayC = (ArrayList) list.get(4);
			postedStatusArrayC = (ArrayList) list.get(5);
			attributesMrlArrayC = (ArrayList) list.get(6);
			attributesFrlArrayC = (ArrayList) list.get(7);
		}
	}
	if ("Clear".equalsIgnoreCase(actionType)) {
		finAdjOffsetsVb = new FinAdjOffsetsVb();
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
		finAdjOffsetsVb = (FinAdjOffsetsVb) exceptionCode
				.getOtherInfo();
		actionType = exceptionCode.getActionType();
	}
	if (request.getAttribute("QueryResults") != null) {
		List queryList = (ArrayList) request
				.getAttribute("QueryResults");
		actionType = (String) queryList.get(0);
		exceptionCode = (ExceptionCode) queryList.get(1);
		finAdjOffsetsVb = (FinAdjOffsetsVb) exceptionCode
				.getOtherInfo();
	}
	String popup = "";
%>
<script type="text/javascript" src="js/jquery.dataTables.js"></script>
<script>
var dbStatus = '<%=finAdjOffsetsVb.getDbStatus()%>';
status = <%=finAdjOffsetsVb.getFinAdjOffsetStatus()%>;
oldStatus = dbStatus;
revEnable = <%=finAdjOffsetsVb.isReviewEnable()%>;
screenVerificationReqd = '<%=finAdjOffsetsVb.isVerificationRequired()%>';
actionType = '<%=actionType%>';
actionSeverity = 'S';
isSpecialTabScreen=true;
recordMaker = '<%=finAdjOffsetsVb.getMaker()%>';
recordIndicator = '<%=finAdjOffsetsVb.getRecordIndicator()%>';
actionSeverity = '<%=strSeverity%>';
function fnUpdateRestrication(){
	if(updateRestriction == "Y"){
		if(stringHasValue(updateRestCountry)){
			document.frmFinAdjOffsets.txtCountry.value = updateRestCountry;
			document.frmFinAdjOffsets.txtCountry.disabled = true;
			$("#imgCountry").removeAttr('onclick');
			$("#imgCountry").css('cursor','default');
		}
		if(stringHasValue(updateRestLeBook)){
			document.frmFinAdjOffsets.txtLeBook.value = updateRestLeBook;
			document.frmFinAdjOffsets.txtLeBook.disabled = true;
			$("#imgLeBook").removeAttr('onclick');
			$("#imgLeBook").css('cursor','default');
		}
	}
}
function disableKeyFields(disableValue){
	document.frmFinAdjOffsets.txtCountry.disabled = disableValue;
	document.frmFinAdjOffsets.txtLeBook.disabled = disableValue;	
	document.frmFinAdjOffsets.txtAdjReference.disabled = disableValue;
	document.frmFinAdjOffsets.lstOffsetType.disabled = disableValue;
	document.frmFinAdjOffsets.lstPostedStatus.disabled = disableValue;
	$('#lstPostedStatus').trigger("liszt:updated");
	$('#lstOffsetType').trigger("liszt:updated");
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
	document.frmFinAdjOffsets.lstRecordIndicator.disabled = disableValue;
	$('#lstRecordIndicator').trigger("liszt:updated");
}
function fnClear(){
	$("#txtCsrfPreventionSalt").prop("disabled",false);
	fnSubmitForm("clearFinAdjOffsets.html","frmFinAdjOffsets");
}
function fnCopy(){
	document.getElementById('idPreviousActionType').value = 'Copy';
	if(document.getElementById("divMakerVerifier1")){
		document.getElementById("divMakerVerifier1").style.display='none';
	}
	fnSetProfile('<%=finAdjOffsetsVb.getRecordIndicator() == -1 ? 0
					: finAdjOffsetsVb.getRecordIndicator()%>','Copy','<%=finAdjOffsetsVb.isVerificationRequired()%>','<%=finAdjOffsetsVb.getMaker()%>',currentMaker, pAdd, pModify, pDelete, pInquiry, pVerification, actionSeverity);	
	disableKeyFields(false);
	fnUpdateRestrication();
}
var ajx_req1;
function fnQuery(){
	$("#txtCsrfPreventionSalt").prop("disabled",false);
	$('#txtCountry').val($('#txtCountry').val().toUpperCase());
	$('#txtAdjReference').val($('#txtAdjReference').val().toUpperCase());
	document.getElementById('lightcontentreview').style.display='none';
	document.getElementById('fadecontentreview').style.display='none';
	document.getElementById('lightcontentSelection').style.display='none';
	document.getElementById('fadecontentSelection').style.display='none';
	<%if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length()>0){%>
		sessionStorage.removeItem("popup");
		disableKeyFields(false);
		fnSubmitForm("queryFinAdjOffsets.html","frmFinAdjOffsets");	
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
		queryString = $("#frmFinAdjOffsets").serialize();
	    if(ajx_req1){
		  	ajx_req1.abort();
	   	}
		    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'queryPopupFinAdjOffsets.html?'+queryString,
		 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		 	  beforeSend: function (){
		 	  		document.getElementById('lightcontent').style.display='none';
					document.getElementById('fadecontent').style.display='none';	
         			showProgressBar();
      	  	  },complete: function (){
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
function fnErrorRecord(){
	var country = '';
	var leBook = '';
	var adjReference = '';
	var offsetType = '';
	if(document.getElementById('txtAdjReference')){
		adjReference=document.getElementById('txtAdjReference').value;
	}
	if(document.getElementById('txtCountry')){
		country=document.getElementById('txtCountry').value;
	}
	if(document.getElementById('txtLeBook')){
		leBook=document.getElementById('txtLeBook').value;
	}
	if(document.getElementById('lstOffsetType')){
		offsetType=document.getElementById('lstOffsetType').value;
	}
	var queryString='';
	queryString=queryString+'adjReference='+adjReference;
	queryString=queryString+'&country='+country;
	queryString=queryString+'&leBook='+leBook;
	queryString=queryString+'&offsetType='+offsetType;	
	if(document.getElementById('lightcontent')){
        var c=$('#lightcontent').attr('class');
        
        if(c!='white_overlaycontent expand'){
        	$(".slidingDiv").slideToggle();
            $(this).toggleClass("expanded");
            if(screen.height<=768){
            	$('.white_overlaycontent').toggleClass("expand1");
            }else{
            	$('.white_overlaycontent').toggleClass("expand");
            }
    	}
    }	
 	document.getElementById('lightcontent').style.display='none';
	document.getElementById('fadecontent').style.display='none';
     if(ajx_req1){
 	  	ajx_req1.abort();
    	}
 	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'finAdjOffsetsValidationErrors.html?'+queryString,
 		 	 type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
 		 	 beforeSend: function (){
	 	  		document.getElementById('lightcontentSelection').style.display='none';
				document.getElementById('fadecontentSelection').style.display='none';	
     			showProgressBar();
  	  	     },complete: function (){
	          	hideProgressBar();
	        	document.getElementById('lightcontentSelection').style.display='block';
				document.getElementById('fadecontentSelection').style.display='block';		
 		     },
 		 	  success: function(output) {
 			 	 if(output!="" && output!="0"){
 				 	 $('#lightcontentSelection').html(output);
 			      }else{
 			 		 $('#lightcontentSelection').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/></p>');
 			      }
 	 			}
 		  });
}
function fnReview(){
	isReviewWindowOpen=true;
	var country = '';
	var leBook = '';	
	var adjReference = '';
	var offsetType = '';
	var saltToken = "<c:out value='${csrfPreventionSalt}'/>"
	if(document.getElementById('txtAdjReference')){
		adjReference=document.getElementById('txtAdjReference').value;
	}
	if(document.getElementById('txtCountry')){
		country=document.getElementById('txtCountry').value;
	}
	if(document.getElementById('txtLeBook')){
		leBook=document.getElementById('txtLeBook').value;
	}
	if(document.getElementById('lstOffsetType')){
		offsetType=document.getElementById('lstOffsetType').value;
	}	
	var queryString='';
	queryString=queryString+'adjReference='+adjReference;
	queryString=queryString+'&country='+country;
	queryString=queryString+'&leBook='+leBook;
	queryString=queryString+'&offsetType='+offsetType;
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
 	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'reviewFinAdjOffsets.html?'+queryString,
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
	if(!stringHasValue(document.getElementById('txtCountry').value)){
		showAlert("<message:message code='country' javaScriptEscape='true' />", "<message:message code='alertCountry' javaScriptEscape='true' />", "error", 'txtCountry');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtLeBook').value)){
		showAlert("<message:message code='leBook' javaScriptEscape='true' />", "<message:message code='alertlebook' javaScriptEscape='true' />", "error", 'txtLeBook');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtAdjReference').value)){
		showAlert("<message:message code='adjReference' javaScriptEscape='true' />", "<message:message code='alertAdjReference' javaScriptEscape='true' />", "error", 'txtAdjReference');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtSupplement').value)){
		showAlert("<message:message code='supplement' javaScriptEscape='true' />", "<message:message code='alertSupplement' javaScriptEscape='true' />", "error", 'txtSupplement');
		return false;
	}
	$('#txtCountry').val($('#txtCountry').val().toUpperCase());
	$('#txtAdjReference').val($('#txtAdjReference').val().toUpperCase());
	if(document.getElementById('lstOffsetType').value=='-1'){
		showAlert("<message:message code='offsetType' javaScriptEscape='true' />", "<message:message code='alertOffsetType' javaScriptEscape='true' />", "error", 'lstOffsetType');
		return false;
	}
	if(document.getElementById('lstFaReasonCode').value=='-1'){
		showAlert("<message:message code='reason' javaScriptEscape='true' />", "<message:message code='alertReason' javaScriptEscape='true' />", "error", 'lstFaReasonCode');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtOriginatingOuc').value)){
		showAlert("<message:message code='originatingOUC' javaScriptEscape='true' />", "<message:message code='alertOriginatingOUC' javaScriptEscape='true' />", "error", 'txtOriginatingOuc');
		return false;
	}
	if(document.getElementById('lstCurrencyOffset').value =='-1'){
		showAlert("<message:message code='currencyOffset' javaScriptEscape='true' />", "<message:message code='alertCurrencyOffset' javaScriptEscape='true' />", "error", 'lstCurrencyOffset');
		return false;
	}
	if(document.getElementById('lstFdFactor').value =='0'){
		showAlert("<message:message code='offsetsFactor' javaScriptEscape='true' />", "<message:message code='alertFdFactor' javaScriptEscape='true' />", "error", 'lstFdFactor');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtGLEnrichId').value) &&
		!stringHasValue(document.getElementById('txtBsGlStart').value) &&
		!stringHasValue(document.getElementById('txtBsGlEnd').value) &&
		!stringHasValue(document.getElementById('txtPlGlStart').value) &&
		!stringHasValue(document.getElementById('txtPlGlEnd').value) &&
		!stringHasValue(document.getElementById('txtMrlAttributeStart').value) &&
		!stringHasValue(document.getElementById('txtMrlAttributeEnd').value) &&
		!stringHasValue(document.getElementById('txtFrlAttributeStart').value) &&
		!stringHasValue(document.getElementById('txtFrlAttributeEnd').value) &&
		!stringHasValue(document.getElementById('txtMisCcy').value) &&
		(document.getElementById('lstMrlAttributeLevel').value =='-1') &&
		(document.getElementById('lstFrlAttributeLevel').value =='-1') &&
		(document.getElementById('lstFrlBalType').value =='-1') &&
		(document.getElementById('lstMrlBalType').value =='-1')){
	showAlert("<message:message code='selections' javaScriptEscape='true' />", "<message:message code='alertSeletionSection' javaScriptEscape='true' />", "error", '');
	return false;
	}
	$('#txtGLEnrichId').val($('#txtGLEnrichId').val().toUpperCase());
	$('#txtMisCcy').val($('#txtMisCcy').val().toUpperCase());
	
// Selection Criteria Validation
	if((stringHasValue(document.getElementById('txtMrlAttributeStart').value)) && (stringHasValue(document.getElementById('txtMrlAttributeEnd').value))){
		if(document.getElementById('txtMrlAttributeStart') > document.getElementById('txtMrlAttributeEnd')){
			showAlert("<message:message code='mrlAttrStart' javaScriptEscape='true' />", "<message:message code='alertMrlAttrStartEndValidate' javaScriptEscape='true' />", "error", 'txtMrlAttributeStart');	
	return false;
	}}
	if((stringHasValue(document.getElementById('txtFrlAttributeStart').value)) && (stringHasValue(document.getElementById('txtFrlAttributeEnd').value)) ){
		if(document.getElementById('txtFrlAttributeStart') > document.getElementById('txtFrlAttributeEnd')){
		showAlert("<message:message code='frlAttrStart' javaScriptEscape='true' />", "<message:message code='alertFrlAttrStartEndValidate' javaScriptEscape='true' />", "error", 'txtFrlAttributeStart');	
	return false;
	}}
	
// 	BSGL Validation
	if(!stringHasValue(document.getElementById('txtBsGlStart').value) && stringHasValue(document.getElementById('txtBsGlEnd').value)){
		showAlert("<message:message code='startBSGL' javaScriptEscape='true' />", "<message:message code='alertBSGLStart' javaScriptEscape='true' />", "error", 'txtBsGlStart');
		return false;	
	}
	if(!stringHasValue(document.getElementById('txtBsGlEnd').value) && stringHasValue(document.getElementById('txtBsGlStart').value)){
		showAlert("<message:message code='endBSGL' javaScriptEscape='true' />", "<message:message code='alertBSGLEnd' javaScriptEscape='true' />", "error", 'txtBsGlEnd');
		return false;	
	}
	if(stringHasValue(document.getElementById('txtBsGlEnd').value) && stringHasValue(document.getElementById('txtBsGlStart').value)){
		if(document.getElementById('txtBsGlStart').value > document.getElementById('txtBsGlEnd').value){ 
		showAlert("<message:message code='startBSGL' javaScriptEscape='true' />", "<message:message code='alertBSGLStartEnd' javaScriptEscape='true' />", "error", 'txtBsGlStart');
		return false;	
	}}
// 	PLGL Validation
	if(!stringHasValue(document.getElementById('txtPlGlStart').value) && stringHasValue(document.getElementById('txtPlGlEnd').value)){
			showAlert("<message:message code='startPLGL' javaScriptEscape='true' />", "<message:message code='alertPLGLStart' javaScriptEscape='true' />", "error", 'txtPlGlStart');
			return false;	
	}
	if(!stringHasValue(document.getElementById('txtPlGlEnd').value) && stringHasValue(document.getElementById('txtPlGlStart').value)){
		showAlert("<message:message code='endPLGL' javaScriptEscape='true' />", "<message:message code='alertPLGLEnd' javaScriptEscape='true' />", "error", 'txtPlGlEnd');
			return false;	
	}
	if(stringHasValue(document.getElementById('txtPlGlEnd').value) && stringHasValue(document.getElementById('txtPlGlStart').value)){
		if(document.getElementById('txtPlGlStart').value > document.getElementById('txtPlGlEnd').value){ 
			showAlert("<message:message code='startPLGL' javaScriptEscape='true' />", "<message:message code='alertPLGLStartEnd' javaScriptEscape='true' />", "error", 'txtPlGlStart');
			return false;	
	}}
// 	Mrl Attribute Validation
	if(document.getElementById('lstMrlAttributeLevel').value !='-1'){
		if((!stringHasValue(document.getElementById('txtMrlAttributeStart').value)) &&
			(!stringHasValue(document.getElementById('txtMrlAttributeEnd').value))){
		showAlert("<message:message code='mrlAttrStart' javaScriptEscape='true' />", "<message:message code='alertMrlAttrStartEnd' javaScriptEscape='true' />", "error", 'txtMrlAttributeStart');
		return false;
		}
		if(!stringHasValue(document.getElementById('txtMrlAttributeStart').value) && stringHasValue(document.getElementById('txtMrlAttributeEnd').value)){
			showAlert("<message:message code='mrlAttrStart' javaScriptEscape='true' />", "<message:message code='alertMrlStart' javaScriptEscape='true' />", "error", 'txtMrlAttributeStart');
			return false;	
		}
		if(!stringHasValue(document.getElementById('txtMrlAttributeEnd').value) && stringHasValue(document.getElementById('txtMrlAttributeStart').value)){
			showAlert("<message:message code='mrlAttrEnd' javaScriptEscape='true' />", "<message:message code='alertMrlEnd' javaScriptEscape='true' />", "error", 'txtMrlAttributeEnd');
			return false;	
		}
		if(document.getElementById('lstMrlBalType').value =='-1'){
			showAlert("<message:message code='mrlBalType' javaScriptEscape='true' />", "<message:message code='alertMrlBalType' javaScriptEscape='true' />", "error", 'lstMrlBalType');
			return false;	
		}
	}
	if(document.getElementById('lstMrlAttributeLevel').value == '-1'){
		if((stringHasValue(document.getElementById('txtMrlAttributeStart').value)) ||
			(stringHasValue(document.getElementById('txtMrlAttributeEnd').value))|| 
			(document.getElementById('lstMrlBalType').value !='-1')){
		showAlert("<message:message code='mrlAttrLevel' javaScriptEscape='true' />", "<message:message code='alertMrlAttrLevel' javaScriptEscape='true' />", "error", 'lstMrlAttributeLevel');
		return false;
	}}
// 	Frl Attr VAlidation
	if(document.getElementById('lstFrlAttributeLevel').value!='-1'){
		if((!stringHasValue(document.getElementById('txtFrlAttributeStart').value)) &&
			(!stringHasValue(document.getElementById('txtFrlAttributeEnd').value))){
		showAlert("<message:message code='frlAttrStart' javaScriptEscape='true' />", "<message:message code='alertFrlAttrStartEnd' javaScriptEscape='true' />", "error", 'txtFrlAttributeStart');
		return false;
		}
		if(!stringHasValue(document.getElementById('txtFrlAttributeStart').value) && stringHasValue(document.getElementById('txtFrlAttributeEnd').value)){
			showAlert("<message:message code='frlAttrStart' javaScriptEscape='true' />", "<message:message code='alertFrlStart' javaScriptEscape='true' />", "error", 'txtFrlAttributeStart');
			return false;	
		}
		if(!stringHasValue(document.getElementById('txtFrlAttributeEnd').value) && stringHasValue(document.getElementById('txtFrlAttributeStart').value)){
			showAlert("<message:message code='frlAttrEnd' javaScriptEscape='true' />", "<message:message code='alertFrlEnd' javaScriptEscape='true' />", "error", 'txtFrlAttributeEnd');
			return false;	
		}
		if(document.getElementById('lstFrlBalType').value =='-1'){
			showAlert("<message:message code='frlBalType' javaScriptEscape='true' />", "<message:message code='alertFrlBalType' javaScriptEscape='true' />", "error", 'lstFrlBalType');
			return false;	
		}
	}
	if(document.getElementById('lstMrlAttributeLevel').value == ' -1'){
		if((stringHasValue(document.getElementById('txtMrlAttributeStart').value)) ||
			(stringHasValue(document.getElementById('txtMrlAttributeEnd').value))|| 
			(document.getElementById('lstMrlBalType').value !='-1')){
		showAlert("<message:message code='mrlAttrLevel' javaScriptEscape='true' />", "<message:message code='alertMrlAttrLevel' javaScriptEscape='true' />", "error", 'lstMrlAttributeLevel');
		return false;
	}}
// 	check  Box Validation
	if(document.getElementById('txtFinancialDly').checked==false){
		document.getElementById('txtFinancialDly').value='N';
	}
	return true;
}
function fnAdd(){
	if(fnValidate()){
		fnSubmitForm("addFinAdjOffsets.html","frmFinAdjOffsets");
	}
}
function fnModify(){
	if(fnValidate()){
		if(document.getElementById('lstRecordIndicator').value != 2){
			document.getElementById('lstRecordIndicator').value = 1;
			$('#lstRecordIndicator').trigger("liszt:updated");
		}
		if(document.getElementById('lstFinAdjOffsetStatus').value == 60){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertDeleteStatuscannotbesetthroughModifyoption' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    	$('#lstFinAdjOffsetStatus').chosen().trigger("liszt:activate");
				    document.getElementById('lstFinAdjOffsetStatus').focus(); }
			});
			return false;
		}
		<%int recordIndicator = finAdjOffsetsVb.getRecordIndicator();%>
		if ((document.getElementById('lstRecordIndicator').value == 2 && recordIndicator==1)){
			showAlert("<message:message code='recordIndicator' javaScriptEscape='true' />", "<message:message code='alertInactivePending' javaScriptEscape='true' />", "error", 'lstRecordIndicator');
			return false;
		}
		if(document.getElementById('lstPostedStatus').value == "Y"){
		$.msgBox({
	    title:"<message:message code='confirm' javaScriptEscape='true' />",
	    content:"<message:message code='alertModifyPostedRecord' javaScriptEscape='true' />",
	    type: "confirm",
	    buttons: [{ value: "<message:message code='yes' javaScriptEscape='true' />" }, { value: "<message:message code='no' javaScriptEscape='true' />" }],
	    success: function (result) {
	        if (result == "<message:message code='yes' javaScriptEscape='true' />") {
	        	document.getElementById('lstPostedStatus').value='R';
	        	fnSubmitForm("modifyFinAdjOffsets.html","frmFinAdjOffsets");
	        }
	    }
	});
		return false;
	}
		fnSubmitForm("modifyFinAdjOffsets.html","frmFinAdjOffsets");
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
		if(document.getElementById('lstPostedStatus').value == "Y")
		{
		$.msgBox({
	    title:"<message:message code='confirm' javaScriptEscape='true' />",
	    content:"<message:message code='alertModifyPostedRecord' javaScriptEscape='true' />",
	    type: "confirm",
	    buttons: [{ value: "<message:message code='yes' javaScriptEscape='true' />" }, { value: "<message:message code='no' javaScriptEscape='true' />" }],
	    success: function (result) {
	        if (result == "<message:message code='yes' javaScriptEscape='true' />") {
	        	document.getElementById('lstPostedStatus').value='N';
	        	fnSubmitForm("deleteFinAdjOffsets.html","frmFinAdjOffsets");
	        }
	    }
	});
		return false;	
	}
		fnSubmitForm("deleteFinAdjOffsets.html","frmFinAdjOffsets");
}
}
function fnApproveAuth(){
	if(fnValidate()){
		fnSubmitForm("approveFinAdjOffsets.html","frmFinAdjOffsets");
	}
}
function validate(){
	if(fnValidate()){
		fnSubmitForm("validateFinAdjOffsets.html","frmFinAdjOffsets");
	}
}
function fnReject(){
	if(fnValidate()){
		fnSubmitForm("rejectFinAdjOffsets.html","frmFinAdjOffsets");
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
	fnSubmitForm("queryFinAdjOffsets.html","frmFinAdjOffsets");
}
function fnClearCountry(){
	if(!stringHasValue(document.getElementById('txtCountry').value)){
		document.getElementById('txtLeBook').value = "";	
	}
}
function fnClearStartBSGL(){
	if(!stringHasValue(document.getElementById('txtBsGlStart').value)){
		document.getElementById('txtBsGlStartDesc').value = "";	
	}
}
function fnClearEndBSGL(){
	if(!stringHasValue(document.getElementById('txtBsGlEnd').value)){
		document.getElementById('txtBsGlEndDesc').value = "";	
	}
}
function fnClearStartPLGL(){
	if(!stringHasValue(document.getElementById('txtPlGlStart').value)){
		document.getElementById('txtPlGlStartDesc').value = "";	
	}
}
function fnClearEndPLGL(){
	if(!stringHasValue(document.getElementById('txtPlGlEnd').value)){
		document.getElementById('txtPlGlEndDesc').value = "";	
	}
}
function fnMrlAttr(txtMrlAttribute,Title){
	if (document.getElementById('lstMrlAttributeLevel').value =='-1'){
	showAlert("<message:message code='mrlAttrLevel' javaScriptEscape='true' />", "<message:message code='alertMrlAttrLevel' javaScriptEscape='true' />", "error", 'lstMrlAttributeLevel');
	return false;
}
	mrlAttrLevel = document.getElementById('lstMrlAttributeLevel').value;
	fnMrlAttribute(txtMrlAttribute,'',[mrlAttrLevel],Title);
}
function fnFrlAttr(txtFrlAttr,Title){
	if (document.getElementById('lstFrlAttributeLevel').value =='-1'){
	showAlert("<message:message code='frlAttrLevel' javaScriptEscape='true' />", "<message:message code='alertFrlAttrLevel' javaScriptEscape='true' />", "error", 'lstFrlAttributeLevel');
	return false;
}
	frlAttrLevel = document.getElementById('lstFrlAttributeLevel').value;
	fnFrlAttribute(txtFrlAttr,'',[frlAttrLevel],Title);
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
<form action="post" name="frmFinAdjOffsets" id="frmFinAdjOffsets">
	<input type="hidden" id="popup" name="popup" />
	<input type="hidden" id="idPreviousActionType" name="previousActionType" />
	<input type="hidden" name="reviewEnableVal" value="<%=finAdjOffsetsVb.isReviewEnable()%>"/>
	<input type="hidden" name="maker" value="<%=finAdjOffsetsVb.getMaker()%>"/>
	<input type="hidden" name="dateCreation" value="<%=finAdjOffsetsVb.getDateCreation()%>"/>
	<input type="hidden" name="dateLastModified" value="<%=finAdjOffsetsVb.getDateLastModified()%>"/>
	<input type="hidden" name="maker" value="<%=finAdjOffsetsVb.getMaker()%>"/>
	<input type="hidden" name="verifier" value="<%=finAdjOffsetsVb.getVerifier()%>"/>
	<input type="hidden" name="csrfPreventionSalt" id="txtCsrfPreventionSalt" value="<c:out value='${csrfPreventionSalt}'/>"/>

	<table border="0" id="tableID" width="100%" cellpadding="0" cellspacing="1">
		<tbody>
			<tr>
				<td nowrap><message:message code="recordIndicator" /></td>
				<td>
						<select class='chosen-select' name="recordIndicator" id="lstRecordIndicator"
							style="width: 255px;">
							<option value="-1"><message:message code="select" /></option>
							<%
								for (Ctr = 0; Ctr < recordIArrayC.size(); Ctr++) {
									vObjNumTab = (NumSubTabVb) recordIArrayC.get(Ctr);
									if (finAdjOffsetsVb.getRecordIndicator() == vObjNumTab
											.getNumSubTab()) {
							%>
							<option Selected value="<%=vObjNumTab.getNumSubTab()%>">
								<%=vObjNumTab.getDescription().trim()%></option>
							<%
								} else {
							%>
							<option value="<%=vObjNumTab.getNumSubTab()%>">
								<%=vObjNumTab.getDescription().trim()%></option>
							<%
								}
								}
							%>
						</select>
						<%if(finAdjOffsetsVb.getFinAdjOffsetStatus()==20){%>
						<%if(actionType=="QueryResults" || actionType=="Validate"){ %>
						<%errorLable = true;%>
						<%}}%>
						<%if(errorLable == true){%>
						<a onclick="fnErrorRecord()" style="padding-left:5px;color: red;text-decoration: underline;cursor: pointer;">Errors</a>
						<%}%>
					</td>
			</tr>
			<tr>
				<td id="tdID" nowrap><message:message code="status" /></td>
				<td id="tdID">
					
						<select class='chosen-select' name="finAdjOffsetStatus" id="lstFinAdjOffsetStatus"
							style="width: 255px;">
							<option value="-1"><message:message code="select" /></option>
							<%
								for (Ctr = 0; Ctr < statusArrayC.size(); Ctr++) {
									vObjNumTab = (NumSubTabVb) statusArrayC.get(Ctr);
									if (finAdjOffsetsVb.getFinAdjOffsetStatus() == vObjNumTab
											.getNumSubTab()) {
							%>
							<option Selected value="<%=vObjNumTab.getNumSubTab()%>">
								<%=vObjNumTab.getDescription().trim()%></option>
							<%
								} else {
							%>
							<option value="<%=vObjNumTab.getNumSubTab()%>">
								<%=vObjNumTab.getDescription().trim()%></option>
							<%
								}
								}
							%>
						</select>
				</td>
				<td id="tdID" nowrap><message:message code="postedStatus" /></td>
				<td id="tdID">
					
						<select class='chosen-select' name="postedStatus" id="lstPostedStatus"
							style="width: 353px;">
							<option value="-1"><message:message code="select" /></option>
							<%
								for (Ctr = 0; Ctr < postedStatusArrayC.size(); Ctr++) {
									vObjAlphaTab = (AlphaSubTabVb) postedStatusArrayC.get(Ctr);
									if (finAdjOffsetsVb.getPostedStatus().equalsIgnoreCase(
											vObjAlphaTab.getAlphaSubTab())) {
							%>
							<option Selected value="<%=vObjAlphaTab.getAlphaSubTab()%>">
								<%=vObjAlphaTab.getDescription().trim()%></option>
							<%
								} else {
							%>
							<option value="<%=vObjAlphaTab.getAlphaSubTab()%>">
								<%=vObjAlphaTab.getDescription().trim()%></option>
							<%
								}
								}
							%>
						</select>
				</td>
			</tr>
			<tr>
				<td nowrap id="tdID"><message:message code="country" />&nbsp;<span
					style="color: red;">*</span></td>
				<td id="tdID"><input type="text"
					style="width: 247px; text-transform: uppercase" autocomplete="off"
					size="25" onblur="fnEnterOnlyAlpha(event, this);"
					onkeyup="return fnEnterOnlyAlpha(event,this);" onkeypress="return fnEnterOnlyAlpha(event,this);" maxlength="2"
					value="<%=finAdjOffsetsVb.getCountry()%>" id="txtCountry"
					name="country" class=" x-form-text x-form-field"> <img
					src="resources/themes/images/nav_screen_23.png" id="imgCountry"
					class="magimg"
					onclick="fnCountryLeBook('txtCountry', 'txtLeBook', '', '<message:message code='countryLEBook' />')" />

				</td>
				<td nowrap id="tdID"><message:message code="leBook" />&nbsp;<span
					style="color: red;">*</span></td>
				<td id="tdID"><input type="text"
					style="width: 345px; text-transform: uppercase" autocomplete="off"
					size="25" onblur="fnOnlyInt(event, this);"
					onkeypress="return blockNonNumbers(this, event, false, false);" maxlength="2"
					value="<%=finAdjOffsetsVb.getLeBook()%>" id="txtLeBook"
					name="leBook" class=" x-form-text x-form-field"> <img
					src="resources/themes/images/nav_screen_23.png" id="imgLeBook"
					class="magimg"
					onclick="fnCountryLeBook('txtCountry', 'txtLeBook', '', '<message:message code='countryLEBook' />')" />
				</td>
			</tr>
			<tr>
			<td nowrap id="tdID"><message:message code="adjReference" />&nbsp;<span
					style="color: red;">*</span></td>
				<td id="tdID"><input type="text"
					style="width: 247px; text-transform: uppercase" autocomplete="off"
					size="25" onblur="fnEnterAlphaNumber(event, this);"
					onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" maxlength="10"
					value="<%=finAdjOffsetsVb.getAdjReference()%>" id="txtAdjReference"
					name="adjReference" class=" x-form-text x-form-field">
				</td>
			<td nowrap id="tdID"><message:message code="supplement" /></td>
				<td id="tdID"><input type="text" style="width: 345px;"
					autocomplete="off" size="25" maxlength="60"
					value="<%=finAdjOffsetsVb.getSupplement()%>" id="txtSupplement"
					name="supplement" class=" x-form-text x-form-field"></td>
			</tr>
			<tr>
				<td id="tdID" nowrap><message:message code="offsetType" />&nbsp;<span
					style="color: red;">*</span></td>
				<td id="tdID">
					
						<select class='chosen-select' name="offsetType" id="lstOffsetType" style="width: 255px;">
							<option value="-1"><message:message code="select" /></option>
							<%
								for (Ctr = 0; Ctr < offsetTypeArrayC.size(); Ctr++) {
									vObjNumTab = (NumSubTabVb) offsetTypeArrayC.get(Ctr);
									if (finAdjOffsetsVb.getOffsetType() == vObjNumTab
											.getNumSubTab()) {
							%>
							<option Selected value="<%=vObjNumTab.getNumSubTab()%>">
								<%=vObjNumTab.getDescription().trim()%></option>
							<%
								} else {
							%>
							<option value="<%=vObjNumTab.getNumSubTab()%>">
								<%=vObjNumTab.getDescription().trim()%></option>
							<%
								}
								}
							%>
						</select>
				</td>
				<td id="tdID" nowrap><message:message code="reason" /></td>
				<td id="tdID">
					
						<select class='chosen-select' name="faReasonCode" id="lstFaReasonCode"
							style="width: 353px;">
							<option value="-1"><message:message code="select" /></option>
							<%
								for (Ctr = 0; Ctr < faReasonCodeArrayC.size(); Ctr++) {
									vObjNumTab = (NumSubTabVb) faReasonCodeArrayC.get(Ctr);
									if (finAdjOffsetsVb.getFaReasonCode() == vObjNumTab
											.getNumSubTab()) {
							%>
							<option Selected value="<%=vObjNumTab.getNumSubTab()%>">
								<%=vObjNumTab.getDescription().trim()%></option>
							<%
								} else {
							%>
							<option value="<%=vObjNumTab.getNumSubTab()%>">
								<%=vObjNumTab.getDescription().trim()%></option>
							<%
								}
								}
							%>
						</select>
				</td>
			</tr>
			<tr>
				<td nowrap id="tdID"><message:message code="originatingOUC" /></td>
				<td id="tdID"><input class=" x-form-text x-form-field"
					type="text" autocomplete="off" name="originatingOuc"
					style="width: 247px;text-transform:uppercase" maxlength="10" id="txtOriginatingOuc"
					value="<%=finAdjOffsetsVb.getOriginatingOuc()%>"
					onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);"
					onBlur="fnEnterAlphaNumber(event, this);"> <img
					src="images/nav_screen_23.png" id="imgtxtVisionOuc" class="magimg"
					onclick="fnVisionOuc('txtOriginatingOuc','','txtCountry','txtLeBook', '<message:message code='visionOUC'/>')" />
				</td>
				<td nowrap id="tdID"><message:message code="currencyOffset" /></td>
				<td id="tdID"><select class='chosen-select' style="width: 353px;"
					id="lstCurrencyOffset" name="currencyOffset">
						<option value="-1" ><message:message code="select" /></option>
						<option
							<%if ("Y".equalsIgnoreCase(finAdjOffsetsVb.getCurrencyOffset())) {%>
							selected <%}%> value="Y">Yes</option>
						<option
							<%if ("N".equalsIgnoreCase(finAdjOffsetsVb.getCurrencyOffset())) {%>
							selected <%}%> value="N">No</option>
				</select></td>
			</tr>
			<tr>
				<td nowrap id="tdID"><message:message code="offsetsFactor" /></td>
				<td id="tdID"><select class='chosen-select' style="width: 255px;" id="lstFdFactor"
					name="fdFactor">
						<option value="0"><message:message code="select" /></option>
						<option
							<%if ("1.00".equalsIgnoreCase(finAdjOffsetsVb.getFdFactor()) || "1".equalsIgnoreCase(finAdjOffsetsVb.getFdFactor())) {%>
							selected <%}%> value="1">1</option>
						<option
							<%if ("-1.00".equalsIgnoreCase(finAdjOffsetsVb.getFdFactor()) || "-1".equalsIgnoreCase(finAdjOffsetsVb.getFdFactor())) {%>
							selected <%}%> value="-1">-1</option>
				</select></td>
			</tr>
			<tr>
				<td id="tdID" nowrap style="padding-top: 16px"><message:message code="financialDly" /></td>
				<td id="tdID"><input type="checkbox"
					name="financialDly"
					id="txtFinancialDly"
					<%if ("y".equalsIgnoreCase(finAdjOffsetsVb.getFinancialDly())) {%>
					onClick="checkBoxDisableNo(this);" onChange="checkBoxDisableNo(this)"
					checked="checked" value="Y" <%}%>></td>
				<td id="tdID" nowrap style="padding-top: 16px"><message:message code="eliminationAdj" /></td>
				<td id="tdID"><input type="checkbox"
					onClick="checkBoxDisableNo(this);" onChange="checkBoxDisableNo(this)"
					name="elemintationAdj"
					id="txtElemintationAdj"
					<%if ("y".equalsIgnoreCase(finAdjOffsetsVb.getElemintationAdj())) {%>
					checked="checked" value="Y" <%}%>></td>
			</tr>
			<tr>
				<td id="tdID" nowrap style="padding-top: 16px"><message:message code="minorityInterest" /></td>
				<td id="tdID" style="padding-top: 11px"><input type="checkbox"
					onClick="checkBoxDisableNo(this);" onChange="checkBoxDisableNo(this)"
					name="minorityInterestFlag"
					id="txtMinorityInterestFlag"
					<%if ("y".equalsIgnoreCase(finAdjOffsetsVb.getMinorityInterestFlag())) {%>
					checked="checked" value="Y" <%}%>></td>
			</tr>
			<tr>
				<td colspan="6" id="tdID"><hr id="hrcol"></td>
			</tr>
			<tr>
				<td colspan="4" ><label style="font-size:13px;padding-bottom: 8px;color: #29ABE1 !important"><message:message code="selections"/></label></td>
			</tr>
			<tr>
				<td nowrap id="tdID"><message:message code="glEnrichId" /></td>
				<td id="tdID"><input type="text"
					onblur="fnEnterAlphaNumber(event, this);"
					onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" maxlength="4"
					style="width: 247px;text-transform: uppercase;" class=" x-form-text x-form-field"
					value="<%=finAdjOffsetsVb.getGlEnrichId()%>" name="glEnrichId"
					id="txtGLEnrichId"> <img
					src="resources/themes/images/nav_screen_23.png" id="imgGlEnrichId"
					class="magimg"
					onclick="fnGlEnrichId('txtGLEnrichId','','<message:message code='glEnrichId' />')" />
				</td>
				<td nowrap id="tdID"><message:message code="misCCY" /></td>
				<td id="tdID"><input type="text"
					onblur="fnEnterAlphaNumber(event, this);"
					onkeyup="return fnEnterOnlyAlpha(event, this);" onkeypress="return fnEnterOnlyAlpha(event, this);" maxlength="3"
					style="width: 345px;text-transform: uppercase;" autocomplete="off" size="20"
					class=" x-form-text x-form-field"
					value="<%=finAdjOffsetsVb.getMisCcy()%>" name="misCcy"
					id="txtMisCcy"> <img
					src="resources/themes/images/nav_screen_23.png" id="imgMisCCY"
					class="magimg"
					onclick="fnCurrency('txtMisCcy','','<message:message code='misCCY' />')" />
				</td>
			</tr>
			<tr>
				<td nowrap id="tdID"><message:message code="startBSGL" /></td>
				<td id="tdID"><input type="text"
					onblur="fnEnterAlphaNumber(event, this);fnClearStartBSGL()"
					onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" maxlength="12"
					style="width: 247px;text-transform: uppercase;" autocomplete="off" size="20"
					class=" x-form-text x-form-field"
					value="<%=finAdjOffsetsVb.getBsGlStart()%>" name="bsGlStart"
					id="txtBsGlStart"> <img
					src="resources/themes/images/nav_screen_23.png" id="imgBsGlStart"
					class="magimg"
					onclick="fnGlCodes('txtBsGlStart','txtBsGlStartDesc','txtCountry','txtLeBook','<message:message code='startBSGL' />')" />
				</td>
				<td nowrap id="tdID"><message:message code="description" /></td>
				<td id="tdID"><input type="text" style="width: 345px;"
					autocomplete="off" size="25" maxlength="45" readonly="readonly"
					value="<%=finAdjOffsetsVb.getBsGlStartDesc()%>"
					id="txtBsGlStartDesc" name="bsGlStartDesc"
					class=" x-form-text x-form-field"></td>
			</tr>
			<tr>
				<td nowrap id="tdID"><message:message code="endBSGL" /></td>
				<td id="tdID"><input type="text"
					onblur="fnEnterAlphaNumber(event, this);fnClearEndBSGL()"
					onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" maxlength="12"
					style="width: 247px;text-transform: uppercase;" autocomplete="off" size="20"
					class=" x-form-text x-form-field"
					value="<%=finAdjOffsetsVb.getBsGlEnd()%>" name="bsGlEnd"
					id="txtBsGlEnd"> <img
					src="resources/themes/images/nav_screen_23.png" id="imgBsGlEnd"
					class="magimg"
					onclick="fnGlCodes('txtBsGlEnd','txtBsGlEndDesc','txtCountry','txtLeBook','<message:message code='endBSGL' />')" />
				</td>
				<td nowrap id="tdID"><message:message code="description" /></td>
				<td id="tdID"><input type="text" style="width: 345px;"
					autocomplete="off" size="25" maxlength="45" readonly="readonly"
					value="<%=finAdjOffsetsVb.getBsGlEndDesc()%>" id="txtBsGlEndDesc"
					name="bsGlEndDesc" class=" x-form-text x-form-field"></td>
			</tr>
			<tr>
				<td nowrap id="tdID"><message:message code="startPLGL" /></td>
				<td id="tdID"><input type="text"
					onblur="fnEnterAlphaNumber(event, this);fnClearStartPLGL()"
					onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" maxlength="12"
					style="width: 247px;text-transform: uppercase;" autocomplete="off" size="20"
					class=" x-form-text x-form-field"
					value="<%=finAdjOffsetsVb.getPlGlStart()%>" name="plGlStart"
					id="txtPlGlStart"> <img
					src="resources/themes/images/nav_screen_23.png" id="imgBsGlEnd"
					class="magimg"
					onclick="fnGlCodes('txtPlGlStart','txtPlGlStartDesc','txtCountry','txtLeBook','<message:message code='startPLGL' />')" />
				</td>
				<td nowrap id="tdID"><message:message code="description" /></td>
				<td id="tdID"><input type="text" style="width: 345px;"
					autocomplete="off" size="25" maxlength="45" readonly="readonly"
					value="<%=finAdjOffsetsVb.getPlGlStartDesc()%>"
					id="txtPlGlStartDesc" name="plGlStartDesc"
					class=" x-form-text x-form-field"></td>
			</tr>
			<tr>
				<td nowrap id="tdID"><message:message code="endPLGL" /></td>
				<td id="tdID"><input type="text"
					onblur="fnEnterAlphaNumber(event, this);fnClearEndPLGL()"
					onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" maxlength="12"
					style="width: 247px;text-transform: uppercase;" autocomplete="off" size="20"
					class=" x-form-text x-form-field"
					value="<%=finAdjOffsetsVb.getPlGlEnd()%>" name="plGlEnd"
					id="txtPlGlEnd"> <img
					src="resources/themes/images/nav_screen_23.png" id="imgBsGlEnd"
					class="magimg"
					onclick="fnGlCodes('txtPlGlEnd','txtPlGlEndDesc','txtCountry','txtLeBook','<message:message code='endPLGL' />')" />
				</td>
				<td nowrap id="tdID"><message:message code="description" /></td>
				<td id="tdID"><input type="text" style="width: 345px;"
					autocomplete="off" size="25" maxlength="45" readonly="readonly"
					value="<%=finAdjOffsetsVb.getPlGlEndDesc()%>" id="txtPlGlEndDesc"
					name="plGlEndDesc" class=" x-form-text x-form-field"></td>
			</tr>
			<tr>
				<td id="tdID" nowrap><message:message code="mrlAttrLevel" /></td>
				<td id="tdID">
					
						<select class='chosen-select' name="mrlAttributeLevel" id="lstMrlAttributeLevel"
							style="width: 255px;">
							<option value="-1"><message:message code="select" /></option>
							<%
								for (Ctr = 0; Ctr < attributesMrlArrayC.size(); Ctr++) {
									vObjAlphaTab = (AlphaSubTabVb) attributesMrlArrayC.get(Ctr);
									if (finAdjOffsetsVb.getMrlAttributeLevel().equalsIgnoreCase(
											vObjAlphaTab.getAlphaSubTab())) {
							%>
							<option Selected value="<%=vObjAlphaTab.getAlphaSubTab()%>">
								<%=vObjAlphaTab.getDescription().trim()%></option>
							<%
								} else {
							%>
							<option value="<%=vObjAlphaTab.getAlphaSubTab()%>">
								<%=vObjAlphaTab.getDescription().trim()%></option>
							<%
								}
								}
							%>
						</select>
				</td>
				<td id="tdID" nowrap><message:message code="mrlBalType" /></td>
				<td id="tdID">
					
						<select class='chosen-select' name="mrlBalType" id="lstMrlBalType" style="width: 353px;">
							<option value="-1"><message:message code="select" /></option>
							<%
								for (Ctr = 0; Ctr < balTypeArrayC.size(); Ctr++) {
									vObjNumTab = (NumSubTabVb) balTypeArrayC.get(Ctr);
									if(finAdjOffsetsVb.getMrlBalType() == ""  || finAdjOffsetsVb.getMrlBalType() == null){
										finAdjOffsetsVb.setMrlBalType("-1");
									}
									if (Integer.parseInt(finAdjOffsetsVb.getMrlBalType())==(vObjNumTab
												.getNumSubTab())) {
							%>
							<option Selected value="<%=vObjNumTab.getNumSubTab()%>">
								<%=vObjNumTab.getDescription().trim()%></option>
							<%
								}else {
							%>
							<option value="<%=vObjNumTab.getNumSubTab()%>">
								<%=vObjNumTab.getDescription().trim()%></option>
							<%
								}
								}
							%>
						</select>
				</td>
			</tr>
			<tr>
				<td id="tdID" nowrap><message:message code="frlAttrLevel" /></td>
				<td id="tdID">
					
						<select class='chosen-select' name="frlAttributeLevel" id="lstFrlAttributeLevel" style="width: 255px;">
							<option value="-1"><message:message code="select" /></option>
							<%
								for (Ctr = 0; Ctr < attributesFrlArrayC.size(); Ctr++) {
									vObjAlphaTab = (AlphaSubTabVb) attributesFrlArrayC.get(Ctr);
									if (finAdjOffsetsVb.getFrlAttributeLevel().equalsIgnoreCase(
											vObjAlphaTab.getAlphaSubTab())) {
							%>
							<option Selected value="<%=vObjAlphaTab.getAlphaSubTab()%>">
								<%=vObjAlphaTab.getDescription().trim()%></option>
							<%
								}else {
							%>
							<option value="<%=vObjAlphaTab.getAlphaSubTab()%>">
								<%=vObjAlphaTab.getDescription().trim()%></option>
							<%
								}
								}
							%>
						</select>
				</td>
				<td id="tdID" nowrap><message:message code="frlBalType" /></td>
				<td id="tdID">
						<select class='chosen-select' name="frlBalType" id="lstFrlBalType" style="width: 353px;">
							<option value="-1"><message:message code="select" /></option>
							<%
								for (Ctr = 0; Ctr < balTypeArrayC.size(); Ctr++) {
									vObjNumTab = (NumSubTabVb) balTypeArrayC.get(Ctr);
									/* if(finAdjOffsetsVb.getFrlBalType()!="" && finAdjOffsetsVb.getFrlBalType()!="-1"){ */
										if(finAdjOffsetsVb.getFrlBalType() == ""  || finAdjOffsetsVb.getFrlBalType() == null){
											finAdjOffsetsVb.setFrlBalType("-1");
										}
									if (Integer.parseInt(finAdjOffsetsVb.getFrlBalType()) == vObjNumTab
												.getNumSubTab()) {
							%>
							<option Selected value="<%=vObjNumTab.getNumSubTab()%>">
								<%=vObjNumTab.getDescription().trim()%></option>
							<%
								}else {
							%>
							<option value="<%=vObjNumTab.getNumSubTab()%>">
								<%=vObjNumTab.getDescription().trim()%></option>
							<%
								}
								}
							%>
						</select>
				</td>
			</tr>
			<tr>
				<td nowrap id="tdID"><message:message code="mrlAttrStart" /></td>
				<td id="tdID"><input class=" x-form-text x-form-field"
					type="text" autocomplete="off" name="mrlAttributeStart"
					style="width: 247px;text-transform: uppercase;" maxlength="10" id="txtMrlAttributeStart"
					value="<%=finAdjOffsetsVb.getMrlAttributeStart()%>"
					onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);"
					onBlur="fnEnterAlphaNumber(event, this);"> <img
					src="images/nav_screen_23.png" id="imgMrlAttributeStart"
					class="magimg"
					onclick="fnMrlAttr('txtMrlAttributeStart','<message:message code='mrlAttrStart'/>')" />
				</td>
				<td nowrap id="tdID"><message:message code="mrlAttrEnd" /></td>
				<td id="tdID"><input class=" x-form-text x-form-field"
					type="text" autocomplete="off" name="mrlAttributeEnd"
					style="width: 345px;text-transform: uppercase;" maxlength="10" id="txtMrlAttributeEnd"
					value="<%=finAdjOffsetsVb.getMrlAttributeEnd()%>"
					onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);"
					onBlur="fnEnterAlphaNumber(event, this);"> <img
					src="images/nav_screen_23.png" id="imgMrlAttributeEnd"
					class="magimg"
					onclick="fnMrlAttr('txtMrlAttributeEnd','<message:message code='mrlAttrEnd'/>')" />
				</td>
			</tr>
			<tr>
				<td nowrap id="tdID"><message:message code="frlAttrStart" /></td>
				<td id="tdID"><input class=" x-form-text x-form-field"
					type="text" autocomplete="off" name="frlAttributeStart"
					style="width: 247px;text-transform: uppercase;" maxlength="10" id="txtFrlAttributeStart"
					value="<%=finAdjOffsetsVb.getFrlAttributeStart()%>"
					onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);"
					onBlur="fnEnterAlphaNumber(event, this);"> <img
					src="images/nav_screen_23.png" id="imgMrlAttributeStart"
					class="magimg"
					onclick="fnFrlAttr('txtFrlAttributeStart','<message:message code='frlAttrStart'/>')" />
				</td>
				<td nowrap id="tdID"><message:message code="frlAttrEnd" /></td>
				<td id="tdID"><input class=" x-form-text x-form-field"
					type="text" autocomplete="off" name="frlAttributeEnd"
					style="width: 345px;text-transform: uppercase;" maxlength="10" id="txtFrlAttributeEnd"
					value="<%=finAdjOffsetsVb.getFrlAttributeEnd()%>"
					onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);"
					onBlur="fnEnterAlphaNumber(event, this);"> <img
					src="images/nav_screen_23.png" id="imgFrlAttributeEnd"
					class="magimg"
					onclick="fnFrlAttr('txtFrlAttributeEnd','<message:message code='frlAttrEnd'/>')" />
				</td>
			</tr>
			<tr></tr>
	</table>
	<%
		if (!"Clear".equalsIgnoreCase(actionType)
				&& strResult.trim().length() > 0) {
			if ("F".equalsIgnoreCase(strSeverity)) {
	%>
	<script>
			actionType = '<%=finAdjOffsetsVb.getPreviousActionType()%>';
			showAlert("<message:message code='error' javaScriptEscape='true' />", "<%=strResult%>", "error", '');			
			</script>
	<%
		} else if ("S".equalsIgnoreCase(strSeverity)) {
	%>
	<script>
				$.msgBox({
				    title:"<message:message code='success' javaScriptEscape='true'/>",
				    content:"<%=strResult%>"
				});
				var limit = document.frmFinAdjOffsets.elements.length;
				for (i=0;i<limit;i++) {
					if(actionType=="Validate"){
						document.frmFinAdjOffsets.elements[i].disabled = false;
					}
					else if(actionType!="Validate"){
						document.frmFinAdjOffsets.elements[i].disabled = true;
					}
				}
			</script>
	<%
		}
		}
	%>
	<%
		if (!"Clear".equalsIgnoreCase(actionType)
				&& ("S".equalsIgnoreCase(strSeverity))) {
	%>
	<script type="text/javascript">
		disableKeyFields(true);
	</script>
	<%
		}
	%>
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
							<% if (finAdjOffsetsVb.getMaker() != 0){%> <%=finAdjOffsetsVb.getMaker()%> 
							<input type="hidden" name="htxtmainverifier" value="<%=finAdjOffsetsVb.getMaker()%>"/><%}%>					
						</td>
						<td nowrap width="33.3%" style="padding-top:3px;padding-bottom:3px;">
							<b><message:message code="name"/>&nbsp;:&nbsp;&nbsp;</b>
							<% if (finAdjOffsetsVb.getMaker() != 0){%> <%=finAdjOffsetsVb.getMakerName()%> <%}%>
							<input type="hidden" name="makerName" value="<%=finAdjOffsetsVb.getMakerName()%>"/>
						</td>
						<td nowrap style="float: right;padding-top:3px;padding-bottom:3px; padding-right: 10px;">
							<div style="width:190px;text-align: left;">
								<b><message:message code="dateCreated"/>&nbsp;&nbsp;:&nbsp;&nbsp;</b>
								<%=finAdjOffsetsVb.getDateCreation()%>
								<input type="hidden" name="dateCreation" value="<%=finAdjOffsetsVb.getDateCreation()%>"/>
							</div>
						</td>
					</tr>
			</table>
			<table border="0"  cellpadding="0" cellspacing="0"  id="makerTable1" width="98%">
					<tr style="background-color: #C9D8EB;">
					<td nowrap width="43.3%" style="padding-left:10px;padding-top:3px;padding-bottom:3px;">
						<b><message:message code="verifier" />&nbsp;:&nbsp;&nbsp;</b>
						<%if (finAdjOffsetsVb.getVerifier() != 0){%> <%=finAdjOffsetsVb.getVerifier()%> 
						<input type="hidden" name="htxtmainverifier" value="<%=finAdjOffsetsVb.getVerifier()%>"/><%}%>					
					</td>
					<td nowrap width="33.3%" style="padding-top:3px;padding-bottom:3px;">
						<b><message:message code="name" />&nbsp;:&nbsp;&nbsp;</b>
						<% if (finAdjOffsetsVb.getVerifier() != 0){%> <%=finAdjOffsetsVb.getVerifierName()%> <%}%>
						<input type="hidden" name="verifierName" value="<%=finAdjOffsetsVb.getVerifierName()%>"/>
					</td>
					<td nowrap style="float: right;padding-top:3px;padding-bottom:3px; padding-right: 10px;">
						<div style="width:190px;text-align: left;">
							<b><message:message code="dateModified" />&nbsp;:&nbsp;&nbsp;</b>
							<%=finAdjOffsetsVb.getDateLastModified()%>
							<input type="hidden" name="dateLastModified" value="<%=finAdjOffsetsVb.getDateLastModified()%>"/>
						</div>
					</td>
					</tr>
			</table>
		</div>
  </div>
<%}%>

<div id="lightcontentreview" class="white_overlaycontentreview">
	<div class="wowwindow-controlbar">
		<div onclick="lightclosereview();" title="<message:message code="clickToClose"/>"
			style="cursor: pointer; background-position: 0px 0px !important; margin-top: 5px;"
			class="x-tool x-tool-toggle x-tool-collapse-west"></div>
		<span class="wowwindow-title"><message:message code="review" /></span>
	</div>
	<div class="slidingDivreview"
		style="display: block; background-color: #000; height: 500px; width: 560px;">
	</div>
</div>
<div id="fadecontentreview" class="black_overlaycontentreview"></div>

<div id="lightcontentreview" class="white_overlaycontentreview">
	<div class="wowwindow-controlbar">
		<div onclick="lightclosereview();" title="<message:message code="clickToClose"/>"
			style="cursor: pointer; background-position: 0px 0px !important; margin-top: 5px;"
			class="x-tool x-tool-toggle x-tool-collapse-west"></div>
		<span class="wowwindow-title"><message:message code="finAdjOffsetsErrors" /></span>
	</div>
	<div class="slidingDivreview"
		style="display: block; background-color: #000; height: 500px; width: 560px;">
	</div>
</div>
<div id="fadecontentreview" class="black_overlaycontentreview"></div>

<div id="lightcontentSelection" class="white_overlaycontentreviewselection" style="margin: auto;
    width: 50% !important;border:3px solid #34549A !important;">
	<div class="wowwindow-controlbar">
		<div onclick="lightclosereview();" title="<message:message code="clickToClose"/>"
			style="cursor: pointer; background-position: 0px 0px !important; margin-top: 5px;"
			class="x-tool x-tool-toggle x-tool-collapse-west"></div>
		<span class="wowwindow-title"></span>
	</div>
	<div class="slidingDivSelection"
		style="display: block; background-color: #000; height: 500px; width: 750px;">
	</div>
</div>
<div id="fadecontentSelection" class="black_overlaycontentselection"></div>
<div id="lightcontent" class="white_overlaycontent">
	<div class="wowwindow-controlbar">
		<div onclick="lightclose();" title="<message:message code="clickToClose"/>"
			style="cursor: pointer; background-position: 0px 0px !important; margin-top: 5px;"
			class="x-tool x-tool-toggle x-tool-collapse-west"></div>
		<div id="show_hide" title="<message:message code="clickToMinimize"/>" style="margin-top: 5px; cursor: pointer;"
			class="x-tool x-tool-toggle "></div>
		<span class="wowwindow-title"><message:message
				code="finAdjOffsetQuery" /></span>
	</div>
	<div class="slidingDiv"
		style="display: block; background-color: #000; height: 500px; width: 560px;">
	</div>
</div>
<div id="fadecontent" class="black_overlaycontent"></div>
<%
	if (queryPopupLength > 2) {
%>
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
<%
	}
%>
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