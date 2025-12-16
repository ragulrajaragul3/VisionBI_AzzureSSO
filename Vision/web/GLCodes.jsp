<%@page import="com.vision.util.ValidationUtil"%>
<%@include file="taglib_includes.jsp" %>
<%@include file="MagnifierFunction.jsp"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@page import="com.vision.util.Constants"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.vb.GLCodesVb"%>
<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<%@include file="StringUtils.jsp"%>
<%	/* JSP Variables Initialisation */

  	String actionType         = "Clear";
  	String strResult          = "";
  	String strSeverity = "S";
  	int Ctr                   = 0;
  	HttpSession httpses       = request.getSession();
  	String strMakerName       = "";
	String strVerifierName    = "";
	GLCodesVb vObjMain = null;
	NumSubTabVb vObjNumTab   = null;
	AlphaSubTabVb vObjAlphaTab = null;
	ExceptionCode exceptionCode = null;
	ArrayList arrListRecordIndicator = null;
	ArrayList arrListStatus = null;
	ArrayList arrListGLType = null;
	ArrayList arrListinterestBasis = null;
	ArrayList arrListAccountDetails = null;
	ArrayList arrListGLAttribute1 = null;
	ArrayList arrListGLAttribute2 = null;
	ArrayList arrListGLAttribute3 = null;
	int queryPopupLength = -1;
	if(session.getAttribute("QueryPopupResult")!=null){
		String listResult =(String) session.getAttribute("QueryPopupResult");
		queryPopupLength = Integer.parseInt(listResult);
	}	
	if(httpses.getAttribute("pageLoadValues") != null){
		List list = (ArrayList)httpses.getAttribute("pageLoadValues");	
		if (list != null && list.size()>0){
			arrListRecordIndicator = (ArrayList) list.get(1);
			arrListStatus = (ArrayList) list.get(0);
			arrListGLType = (ArrayList) list.get(2);
			arrListinterestBasis = (ArrayList) list.get(3);
			arrListAccountDetails = (ArrayList) list.get(4);
			arrListGLAttribute1 = (ArrayList) list.get(5);
			arrListGLAttribute2 = (ArrayList) list.get(6);
			arrListGLAttribute3 = (ArrayList) list.get(7);
		}
	}
	if("Clear".equalsIgnoreCase(actionType)){
		vObjMain = new GLCodesVb();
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
		vObjMain = (GLCodesVb)exceptionCode.getOtherInfo();
		actionType = exceptionCode.getActionType();
	}
		if(request.getAttribute("QueryResults") != null){
		List queryList = (ArrayList)request.getAttribute("QueryResults");
		actionType = (String)queryList.get(0);
		exceptionCode = (ExceptionCode)queryList.get(1);
		vObjMain = (GLCodesVb)exceptionCode.getOtherInfo();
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

function fnUpdateRestriction(){
	if(updateRestriction == "Y"){
		if(stringHasValue(updateRestCountry)){
			document.frmGLCodes.txtCountry.value = updateRestCountry;
			document.frmGLCodes.txtCountry.disabled = true;
			$("#imgCountry").removeAttr('onclick');
			$("#imgCountry").css('cursor','default');
		}
		if(stringHasValue(updateRestLeBook)){
			document.frmGLCodes.txtLeBook.value = updateRestLeBook;
			document.frmGLCodes.txtLeBook.disabled = true;
			$("#imgLeBook").removeAttr('onclick');
			$("#imgLeBook").css('cursor','default');
		}
	}
}

function disableKeyFields(booleanValue){	
	document.frmGLCodes.txtCountry.disabled = booleanValue;
	document.frmGLCodes.txtLeBook.disabled = booleanValue;
	document.frmGLCodes.txtVisionGl.disabled = booleanValue;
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
	document.frmGLCodes.lstRecordIndicator.disabled = booleanValue;
	$('#lstRecordIndicator').trigger("liszt:updated");
	
}
function fnClear(){
  $("#txtCsrfPreventionSalt").prop("disabled",false);
	fnSubmitForm("clearGLCodes.html","frmGLCodes");
}
function fnCopy(){
	document.getElementById('idPreviousActionType').value = 'Copy';
	if(document.getElementById("divMakerVerifier1")){
		document.getElementById("divMakerVerifier1").style.display='none';
	}
	fnSetProfile('<%=vObjMain.getRecordIndicator() == -1 ? 0 : vObjMain.getRecordIndicator()%>','Copy','<%=vObjMain.isVerificationRequired()%>','<%=vObjMain.getMaker()%>',currentMaker, pAdd, pModify, pDelete, pInquiry, pVerification, actionSeverity);	
	disableKeyFields(false);
	fnUpdateRestriction();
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
		fnSubmitForm("queryGLCodes.html","frmGLCodes");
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
		queryString = $("#frmGLCodes").serialize();
		document.getElementById('lightcontent').style.display='block';
		document.getElementById('fadecontent').style.display='block';		
	    if(ajx_req1){
		  	ajx_req1.abort();
	   	}
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'queryPopupGLCodes.html?'+queryString,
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
	var visionGl = '';
	var recordInd = '';
	if(document.getElementById('txtCountry')){
		country=document.getElementById('txtCountry').value;
	}
	if(document.getElementById('txtLeBook')){
		leBook=document.getElementById('txtLeBook').value;
	}		
	if(document.getElementById('txtVisionGl')){
		visionGl=document.getElementById('txtVisionGl').value;
	}
	if(document.getElementById('lstRecordIndicator')){
		recordInd=document.getElementById('lstRecordIndicator').value;
	}
	var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
	var queryString='';
	queryString=queryString+'country='+country;
	queryString=queryString+'&leBook='+leBook;
	queryString=queryString+'&visionGl='+visionGl;
	queryString=queryString+'&recordIndicator='+recordInd;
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
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'reviewGLCodes.html?'+queryString,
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
		$.msgBox({
		    title:"<message:message code='country' javaScriptEscape='true'/>",
		    content:"<message:message code='alertPleaseEnterValueForCountry' javaScriptEscape='true'/>",
		    type:"error",
		    afterClose: function() {document.getElementById('txtCountry').focus();}
		});
		return false;
	}
	if(!stringHasValue(document.getElementById('txtLeBook').value)){
		$.msgBox({
		    title:"<message:message code='leBook' javaScriptEscape='true'/>",
		    content:"<message:message code='alertPleaseEnterValueForLEBook' javaScriptEscape='true'/>",
		    type:"error",
		    afterClose: function() {document.getElementById('txtLeBook').focus();}
		});
		return false;
	}
	if(!stringHasValue(document.getElementById('txtGLStatusDate').value)){
		$.msgBox({
		    title:"<message:message code='statusDate' javaScriptEscape='true'/>",
		    content:"<message:message code='alertPleaseEnterValueForStatusDate' javaScriptEscape='true'/>",
		    type:"error",
		    afterClose: function() {document.getElementById('txtGLStatusDate').focus();}
		});
		return false;
	}
	if(!stringHasValue(document.getElementById('txtVisionGl').value)){
		$.msgBox({
		    title:"<message:message code='visionGL' javaScriptEscape='true'/>",
		    content:"<message:message code='alertPleaseSelectValueForVisionGL' javaScriptEscape='true'/>",
		    type:"error",
		    afterClose: function() {document.getElementById('txtVisionGl').focus();}
		});
		return false;
	}
	if(!stringHasValue(document.getElementById('txtGLDescription').value)){
		$.msgBox({
		    title:"<message:message code='description' javaScriptEscape='true'/>",
		    content:"<message:message code='alertDescription' javaScriptEscape='true'/>",
		    type:"error",
		    afterClose: function() {document.getElementById('txtGLDescription').focus();}
		});
		return false;
	}
	if (document.getElementById('lstGLtype').value =='-1'){
		$.msgBox({
		    title:"<message:message code='glType' javaScriptEscape='true' />",
		    content:"<message:message code='alertPleaseEnterValueForGLType' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() {
		    $('#lstGLtype').chosen().trigger("liszt:activate"); 
		    document.getElementById('lstGLtype').focus(); }
		});
		return false;
	}
	if (document.getElementById('lstInterestBasis').value =='-1'){
		$.msgBox({
		    title:"<message:message code='interestbasis' javaScriptEscape='true' />",
		    content:"<message:message code='alertPleaseEnterValueForInterestBasis' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { 
		    $('#lstInterestBasis').chosen().trigger("liszt:activate");
		    document.getElementById('lstInterestBasis').focus(); }
		});
		return false;
	}
	if (document.getElementById('lstDropAccountDetails').value =='-1'){
		$.msgBox({
		    title:"<message:message code='dropAccountDetails' javaScriptEscape='true' />",
		    content:"<message:message code='alertPleaseEnterValueForDropAccountDetails' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { 
		    $('#lstDropAccountDetails').chosen().trigger("liszt:activate");
		    document.getElementById('lstDropAccountDetails').focus(); }
		});
		return false;
	}
	if (document.getElementById('lstGlAttribute1').value =='-1'){
		$.msgBox({
		    title:"<message:message code='gLAttribute1' javaScriptEscape='true' />",
		    content:"<message:message code='alertPleaseEnterValueForGLAttribute1' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { 
		    $('#lstGlAttribute1').chosen().trigger("liszt:activate");
		    document.getElementById('lstGlAttribute1').focus(); }
		});
		return false;
	}
	if (document.getElementById('lstGlAttribute2').value =='-1'){
		$.msgBox({
		    title:"<message:message code='gLAttribute2' javaScriptEscape='true' />",
		    content:"<message:message code='alertPleaseEnterValueForGLAttribute2' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { 
		    $('#lstGlAttribute2').chosen().trigger("liszt:activate");
		    document.getElementById('lstGlAttribute2').focus(); }
		});
		return false;
	}
	if (document.getElementById('lstGlAttribute3').value =='-1'){
		$.msgBox({
		    title:"<message:message code='gLAttribute3' javaScriptEscape='true' />",
		    content:"<message:message code='alertPleaseEnterValueForGLAttribute3' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { 
		    $('#lstGlAttribute3').chosen().trigger("liszt:activate");
		    document.getElementById('lstGlAttribute3').focus(); }
		});
		return false;
	}
	if(!stringHasValue(document.getElementById('txtDefaultPoolCode').value)){
		$.msgBox({
		    title:"<message:message code='defaultPoolCode' javaScriptEscape='true'/>",
		    content:"<message:message code='alertPleaseEnterValueForDefaultPoolCode' javaScriptEscape='true'/>",
		    type:"error",
		    afterClose: function() {document.getElementById('txtDefaultPoolCode').focus();}
		});
		return false;
	}
	if(!stringHasValue(document.getElementById('txtReserveCode').value)){
		$.msgBox({
		    title:"<message:message code='reserveCode' javaScriptEscape='true'/>",
		    content:"<message:message code='alertPleaseEnterValueForReserveCode' javaScriptEscape='true'/>",
		    type:"error",
		    afterClose: function() {document.getElementById('txtReserveCode').focus();}
		});
		return false;
	}
	if(document.getElementById('lstGlStatus').value =='-1'){
		document.getElementById('lstGlStatus').value = '0';
		$('#lstGlStatus').trigger("liszt:updated");
	}
	//alert("Yes : "+document.getElementById('txtDrCrMapInd_yes').checked+"  No : "+document.getElementById('txtDrCrMapInd_no').checked);
	if(document.getElementById('txtDrCrMapInd_yes').checked){
		document.getElementById('txtDrCrMapInd_yes').value = 'Y';
	}
	if(document.getElementById('txtDrCrMapInd_no').checked){
		document.getElementById('txtDrCrMapInd_no').value = 'N';
	}
	if(document.getElementById('txtGlSignReversal_yes').checked){
		document.getElementById('txtGlSignReversal_yes').value = '1';
	}
	if(document.getElementById('txtGlSignReversal_no').checked){
		document.getElementById('txtGlSignReversal_no').value = '-1';
	}
	return true;
}

function fnAdd(){
	if(fnValidate()){
		if(document.getElementById('lstGlStatus').value != 0){
			$.msgBox({
			    title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertAdditionofonlyactiverecordisallowed' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstGlStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstGlStatus').focus(); }
			});
			return;
		}
		fnSubmitForm("addGLCodes.html","frmGLCodes");
	}
}
function fnModify(){
	if(fnValidate()){
		if(dbStatus == 9 && document.getElementById('lstGlStatus').value == 9){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertCannotmodifyadeletedrecord' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstGlStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstGlStatus').focus(); }
			});			
			return false;
		}
		if(document.getElementById('lstRecordIndicator').value == 3){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertDeletePendingrecordscannotbemodified' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstGlStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstGlStatus').focus(); }
			});
			return false;
		}
		if(document.getElementById('lstGlStatus').value == 9){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertDeleteStatuscannotbesetthroughModifyoption' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstGlStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstGlStatus').focus(); }
			});
			return false;
		}
		if ((!(dbStatus == 0)) && (!(document.getElementById('lstGlStatus').value == 0))){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertModifyallowedonlyforActiveRecord' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstGlStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstGlStatus').focus(); }
			});
			return false;
		}
		if(document.getElementById('lstRecordIndicator').selectedItem && document.getElementById('lstRecordIndicator').value == 2 
				&& document.getElementById('lstGlStatus').selectedItem && (document.getElementById('lstGlStatus').value == 1 
						|| document.getElementById('lstGlStatus').value == 9 || document.getElementById('lstGlStatus').value == 2)){
			document.getElementById('lstGlStatus').focus();
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertOnlyactiverecordisallowedforAddPending' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstGlStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstGlStatus').focus(); }
			});
			return false;
		}
		if(document.getElementById('lstRecordIndicator').value == 2 && document.getElementById('lstGlStatus').value !=0){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertOnlyactiverecordisallowedforAddPending' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstGlStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstGlStatus').focus(); }
			});
			return false;
		}
		if(document.getElementById('lstRecordIndicator').selectedItem && document.getElementById('lstRecordIndicator').value == -1 
				&& document.getElementById('lstGlStatus').value != 0){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertAdditionofonlyactiverecordisallowed' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstGlStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstGlStatus').focus(); }
			});
			return false;
		}
		fnSubmitForm("modifyGLCodes.html","frmGLCodes");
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
		fnSubmitForm("deleteGLCodes.html","frmGLCodes");
	}
}
function fnApprove(){
	if(fnValidate()){
		fnSubmitForm("approveGLCodes.html","frmGLCodes");
	}
}
function fnReject(){
	if(fnValidate()){
		fnSubmitForm("rejectGLCodes.html","frmGLCodes");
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
function checkBoxDisableNo1(chkObj){
	   var name = chkObj.id;
	   document.getElementById(name).value="";
	   document.getElementById(name).value="1";
}
function checkBoxDisableYes1(chkObj){
	var name = chkObj.id;
	document.getElementById(name).value="";
	document.getElementById(name).value="-1";
}
function fnSubmitVT(){
	sessionStorage.removeItem("popup");
	var output=document.getElementById('lightcontent').innerHTML;
	sessionStorage.setItem("popup",output);
	fnSubmitForm("queryGLCodes.html","frmGLCodes");
}
function fnClearPoolCode(){
	if(!stringHasValue(document.getElementById('txtDefaultPoolCode').value)){
		document.getElementById('txtDefaultPoolCodeDesc').value = "";	
	}
}
function fnClearReverseCode(){
	if(!stringHasValue(document.getElementById('txtReserveCode').value)){
		document.getElementById('txtReserveCodeDesc').value = "";	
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
	<form method="POST" name="frmGLCodes" id="frmGLCodes">
		<input type="hidden" id="popup" name="popup"/>
		<input type="hidden" id="idPreviousActionType" name="previousActionType"/>
		<input type="hidden" name="dateCreation" value="<%=vObjMain.getDateCreation()%>"/>
		<input type="hidden" name="dateLastModified" value="<%=vObjMain.getDateLastModified()%>"/>
		<input type="hidden" name="maker" value="<%=vObjMain.getMaker()%>"/>
		<input type="hidden" name="verifier" value="<%=vObjMain.getVerifier()%>"/>	
		<input type="hidden" name="csrfPreventionSalt" id="txtCsrfPreventionSalt" value="<c:out value='${csrfPreventionSalt}'/>"/>
	<table border="0"  id="tableID"  width="100%" cellpadding="0" cellspacing="1">
	<tr>
		<td nowrap><message:message code="recordIndicator"/></td>
		<td>
	       <select name="recordIndicator" id="lstRecordIndicator" style="width:385px;" class='chosen-select'>
	       <option selected value="-1"><message:message code="select" /></option>
				<% for (Ctr = 0; Ctr < arrListRecordIndicator.size(); Ctr++){
				vObjNumTab = (NumSubTabVb) arrListRecordIndicator.get(Ctr);
				if (vObjMain.getRecordIndicator()== vObjNumTab.getNumSubTab()){%>
				<option Selected value = "<%=vObjNumTab.getNumSubTab()%>"><%=vObjNumTab.getDescription().trim()%></option>
				<%}else{%>
				<option value = "<%=vObjNumTab.getNumSubTab()%>"><%=vObjNumTab.getDescription().trim()%></option>
				<%}}%>
				</select>
		</td>
	</tr>
	<tr>
		<td nowrap><message:message code="country"/>&nbsp;<span style="color:red;">*</span></td>
			<td id="tdID"> 
				<input class=" x-form-text x-form-field" type="text"  name="country" style="width:375px; text-transform: uppercase" 
				maxlength="2" id="txtCountry" value="<%=vObjMain.getCountry()%>" onblur="fnEnterOnlyAlpha(event, this);" 
				onkeyup="return fnEnterOnlyAlpha(event,this);" onkeypress="return fnEnterOnlyAlpha(event,this);">
				<img src="images/nav_screen_23.png" id="imgCountry" class="magimg"  onclick="fnCountryLeBook('txtCountry', 'txtLeBook', '','<message:message code='countryLEBook'/>')"/>
		</td>
		<td id="tdID" nowrap><message:message code="status"/></td>
			<td id="tdID">
				 <select  name="glStatus" id="lstGlStatus" style="width:384px;" class='chosen-select'>
				 	<option value="-1"><message:message code="select" /></option>
					<% for (Ctr = 0; Ctr < arrListStatus.size(); Ctr++){
					vObjNumTab = (NumSubTabVb) arrListStatus.get(Ctr);
					if (vObjMain.getGlStatus()== vObjNumTab.getNumSubTab()){%>
					<option Selected value = "<%=vObjNumTab.getNumSubTab()%>"><%=vObjNumTab.getDescription().trim()%></option>
					<%}else{%>
					<option value = "<%=vObjNumTab.getNumSubTab()%>"><%=vObjNumTab.getDescription().trim()%></option>
					<%}}%>
				</select>
			</td>
		</tr>
		<tr>
			<td id="tdID" nowrap><message:message code="leBook"/>&nbsp;<span style="color:red;">*</span></td>
			<td id="tdID">
				<input class=" x-form-text x-form-field" type="text"  name="leBook" style="width:375px;"
				maxlength="2" id="txtLeBook" value="<%=vObjMain.getLeBook()%>" onkeypress="return blockNonNumbers(this, event, false, false);" 
				onKeyUp="blockNonNumbers(this, event, false, false);" >
				<img src="images/nav_screen_23.png" id="imgLeBook" class="magimg" onclick="fnCountryLeBook('txtCountry', 'txtLeBook', '','<message:message code='countryLEBook'/>')"/>
			</td>
			<td id="tdID" nowrap><message:message code="statusDate"/></td>
			<td id="tdID"> 
			<input class=" x-form-text x-form-field" type="text"  style="width:375px;" value="<%=vObjMain.getGlStatusDate()%>"
			 name="glStatusDate" id="txtGLStatusDate" maxlength=10>
		</td>
		</tr>
		<tr>
			<td id="tdID" nowrap><message:message code="visionGL"/>&nbsp;<span style="color:red;">*</span></td>
			<td id="tdID">
				<input class=" x-form-text x-form-field" type="text"  name="visionGl" style="width:375px;"
				maxlength="12" id="txtVisionGl" value="<%=vObjMain.getVisionGl()%>" onkeypress="return blockNonNumbers(this, event, false, false);" 
				onKeyUp="blockNonNumbers(this, event, false, false);" >
			</td>
			<td id="tdID" nowrap><message:message code="description"/></td>
			<td id="tdID"> 
			<input class=" x-form-text x-form-field" type="text" style="width:375px;" value="<%=vObjMain.getGlDescription()%>"
			 name="glDescription" id="txtGLDescription" maxlength=45>
		</td>
		</tr>
		<tr>
			<td colspan="6" id="tdID"><hr id="hrcol"></td>
		</tr>
	<tr>
		<td id="tdID" nowrap><message:message code="glType"/></td>
				  <td id="tdID">
				  <select  name="glType" id="lstGLtype" style="width:385px;" class='chosen-select'>
					<option value="-1"><message:message code="select" /></option>
					<% for (Ctr = 0; Ctr < arrListGLType.size(); Ctr++){
					vObjNumTab = (NumSubTabVb) arrListGLType.get(Ctr);
					if (vObjMain.getGlType()== vObjNumTab.getNumSubTab()){%>
					<option Selected value = "<%=vObjNumTab.getNumSubTab()%>"><%=vObjNumTab.getDescription().trim()%></option>
					<%}else{%>
					<option value = "<%=vObjNumTab.getNumSubTab()%>"><%=vObjNumTab.getDescription().trim()%></option>
					<%}}%>
				</select>
				</td>
				<td id="tdID" nowrap><message:message code="interestbasis"/></td>
				  <td id="tdID">
				    <select style="width:384px;" id="lstInterestBasis" name="interestBasis" class='chosen-select'>
				    <option value="-1"><message:message code="select" /></option>
						<% for (Ctr = 0; Ctr < arrListinterestBasis.size(); Ctr++){
							vObjNumTab = (NumSubTabVb) arrListinterestBasis.get(Ctr);
							if (vObjMain.getInterestBasis()== vObjNumTab.getNumSubTab()){%>
							<option Selected value = "<%=vObjNumTab.getNumSubTab()%>"><%=vObjNumTab.getDescription().trim()%></option>
							<%}else{%>
							<option value = "<%=vObjNumTab.getNumSubTab()%>"><%=vObjNumTab.getDescription().trim()%></option>
						<%}}%>
					</select>
				</td>
			</tr>
			<tr>
				<td id="tdID" nowrap><message:message code="dropAccountDetails"/></td>
				  <td id="tdID">
				    <select style="width:385px;" id="lstDropAccountDetails" name="dropAccountDetails" class='chosen-select'>
				    <option value="-1" ><message:message code="select" /></option>
						<% for (Ctr = 0; Ctr < arrListAccountDetails.size(); Ctr++){
							vObjNumTab = (NumSubTabVb) arrListAccountDetails.get(Ctr);
							if (vObjMain.getDropAccountDetails()== vObjNumTab.getNumSubTab()){%>
							<option Selected value = "<%=vObjNumTab.getNumSubTab()%>"><%=vObjNumTab.getDescription().trim()%></option>
							<%}else{%>
							<option value = "<%=vObjNumTab.getNumSubTab()%>"><%=vObjNumTab.getDescription().trim()%></option>
						<%}}%>
					</select>
				</td>
			</tr>
		<tr>
			<td id="tdID" nowrap><message:message code="dRCRmapIndicator"/></td>
			<td id="tdID"> 
		       	<input type="radio"  name="drCrMapInd" id="txtDrCrMapInd_yes" <%if("y".equalsIgnoreCase(vObjMain.getDrCrMapInd())){ %>checked="checked" value="Y"<%}%>>
		        <label for="txtDrCrMapInd_yes"><span></span><message:message code="yes"/></label>
		       	<input type="radio"  name="drCrMapInd" id="txtDrCrMapInd_no" <%if(!"y".equalsIgnoreCase(vObjMain.getDrCrMapInd())){ %>checked="checked" value="N"<%}%>>
		        <label for="txtDrCrMapInd_no"><span></span><message:message code="no"/></label>
			</td>
			<td id="tdID" nowrap><message:message code="gLSignReversal"/></td>
			<td id="tdID">
			  	<input type="radio" name="glSignReversal" id="txtGlSignReversal_yes" <%if(vObjMain.getGlSignReversal()==1){ %>checked="checked" value="1"<%}%>>
		        <label for="txtGlSignReversal_yes"><span></span><message:message code="yes"/></label>
		       	<input type="radio"   name="glSignReversal" id="txtGlSignReversal_no" <%if(vObjMain.getGlSignReversal()!=1){ %>checked="checked" value="-1"<%}%>>
		        <label for="txtGlSignReversal_no"><span></span><message:message code="no"/></label> 
		    	</td>
		</tr>
		<tr>
			<td colspan="6" id="tdID"><hr id="hrcol"></td>
		</tr>
		<tr>
			<td id="tdID" nowrap><message:message code="gLAttribute1"/></td>
				  <td id="tdID">
				    <select style="width:385px;" id="lstGlAttribute1" name="glAttribute1" class='chosen-select'>
				    <option value="-1"><message:message code="select" /></option>
						<% for (Ctr = 0; Ctr < arrListGLAttribute1.size(); Ctr++){
							vObjAlphaTab = (AlphaSubTabVb) arrListGLAttribute1.get(Ctr);
							if (vObjMain.getGlAttribute1().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
							<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>"><%=vObjAlphaTab.getDescription().trim()%></option>
							<%}else{%>
							<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>"><%=vObjAlphaTab.getDescription().trim()%></option>
						<%}}%>
					</select>
				</td>
				<td id="tdID" nowrap><message:message code="gLAttribute2"/></td>
					<td id="tdID">
				  	 <select style="width:384px;" id="lstGlAttribute2" name="glAttribute2" class='chosen-select'>
				    <option value="-1"><message:message code="select" /></option>
						<% for (Ctr = 0; Ctr < arrListGLAttribute2.size(); Ctr++){
							vObjAlphaTab = (AlphaSubTabVb) arrListGLAttribute2.get(Ctr);
							if (vObjMain.getGlAttribute2().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
							<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>"><%=vObjAlphaTab.getDescription().trim()%></option>
							<%}else{%>
							<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>"><%=vObjAlphaTab.getDescription().trim()%></option>
						<%}}%>
					</select>
				</td>
				
			</tr>
			<tr>
				<td id="tdID" nowrap><message:message code="gLAttribute3"/></td>
				  <td id="tdID">
				      <select style="width:385px;" id="lstGlAttribute3" name="glAttribute3" class='chosen-select'>
				    <option value="-1"><message:message code="select" /></option>
						<% for (Ctr = 0; Ctr < arrListGLAttribute3.size(); Ctr++){
							vObjAlphaTab = (AlphaSubTabVb) arrListGLAttribute3.get(Ctr);
							if (vObjMain.getGlAttribute3().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
							<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>"><%=vObjAlphaTab.getDescription().trim()%></option>
							<%}else{%>
							<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>"><%=vObjAlphaTab.getDescription().trim()%></option>
						<%}}%>
					</select>
				</td>
			</tr>
			<tr>
			<td colspan="6" id="tdID"><hr id="hrcol"></td>
		</tr>
			<tr>
				<td id="tdID" nowrap><message:message code="defaultPoolCode"/></td>
				  <td id="tdID">
				   <input class=" x-form-text x-form-field" type="text"  name="defaultPoolCode" style="width:375px; text-transform: uppercase" 
				maxlength="6" id="txtDefaultPoolCode" value="<%=vObjMain.getDefaultPoolCode()%>" onblur="fnEnterAlphaNumber(event, this);fnClearPoolCode();"
					 onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" >
				<img src="images/nav_screen_23.png" class="magimg"  onclick="fnPoolCodes('txtDefaultPoolCode', 'txtDefaultPoolCodeDesc','txtCountry', 'txtLeBook', '<message:message code='defaultPoolCode'/>')"/>
				</td>
				<td id="tdID" nowrap><message:message code="description"/></td>
				 <td id="tdID">
				    <input class=" x-form-text x-form-field" readonly="readonly" type="text"  name="defaultPoolCodeDesc" style="width:375px; maxlength="45" id="txtDefaultPoolCodeDesc" value="<%=vObjMain.getDefaultPoolCodeDesc()%>">
				</td>
			</tr>
			<tr>
				<td id="tdID" nowrap><message:message code="reserveCode"/></td>
				  <td id="tdID">
				   <input class=" x-form-text x-form-field" type="text"  name="reserveCode" style="width:375px; text-transform: uppercase" 
				maxlength="6" id="txtReserveCode" value="<%=vObjMain.getReserveCode()%>" onblur="fnEnterAlphaNumber(event, this);fnClearReverseCode();" 
				onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);">
					<img src="images/nav_screen_23.png" class="magimg"  onclick="fnPoolCodes('txtReserveCode', 'txtReserveCodeDesc','txtCountry', 'txtLeBook','<message:message code='reserveCode'/>')"/>
				</td>
				<td id="tdID" nowrap><message:message code="description"/></td>
				  <td id="tdID">
				    <input class=" x-form-text x-form-field" type="text" name="reserveCodeDesc" style="width:375px;
				 maxlength="45" id="txtReserveCodeDesc" readonly="readonly" value="<%=vObjMain.getReserveCodeDesc()%>">
				</td>
			</tr>
	  </table>

<% if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length() > 0){
	if("F".equalsIgnoreCase(strSeverity)){%>
		<script>
			actionType = '<%=vObjMain.getPreviousActionType()%>';
			<%if(exceptionCode.getErrorCode()==16){%>
			actionType = 'Delete';
		    <%}%>
			$.msgBox({
				title:"<message:message code='error' javaScriptEscape='true'/>",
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
				var limit = document.frmGLCodes.elements.length;
				for (i=0;i<limit;i++) {
					document.frmGLCodes.elements[i].disabled = true;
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
		$('#txtGLStatusDate').datepick();
	});
	fnUpdateRestriction();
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

	<div id="lightcontentreview" class="white_overlaycontentreview">
		<div class="wowwindow-controlbar">
			<div onclick="lightclosereview();" title="<message:message code="clickToClose"/>" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
			<span class="wowwindow-title"><message:message code='glCodes'/> <message:message code='review'/></span>
		</div>
		<div class="slidingDivreview" style="display: block;background-color:#000;height:500px;width:560px;">
		</div>
	</div>
	<div id="fadecontentreview" class="black_overlaycontentreview"></div>
	<div id="lightcontent" class="white_overlaycontent">
		<div class="wowwindow-controlbar">
			<div onclick="lightclose();" title="<message:message code="clickToClose"/>" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
			<div id="show_hide" title="<message:message code="clickToMinimize"/>" style="margin-top:5px;cursor:pointer;" class="x-tool x-tool-toggle "></div>
			<span class="wowwindow-title"><message:message code='glCodesQuery'/></span>
		</div>
		<div class="slidingDiv" style="display: block;background-color:#000;height:500px;width:560px;">
		</div>
	</div>
	<div id="fadecontent" class="black_overlaycontent"></div>
	
	
<%if(queryPopupLength>2){ %>
<script>
 if( sessionStorage.getItem("popup")!=''){
	$("#lightcontent").html(sessionStorage.getItem("popup"));
	
	$(".slidingDiv").slideToggle();
    $(this).toggleClass("expanded");
    if(screen.height<=768){
    	$('.white_overlaycontent').toggleClass("expand1");
    }else{
    	$('.white_overlaycontent').toggleClass("expand");
    }
    document.getElementById('lightcontent').style.display='block';
	document.getElementById('fadecontent').style.display='block';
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