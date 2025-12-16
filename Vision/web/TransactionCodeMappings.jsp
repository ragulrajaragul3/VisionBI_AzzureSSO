<%@page import="com.vision.util.ValidationUtil"%>
<%@include file="taglib_includes.jsp" %>
<%@include file="MagnifierFunction.jsp"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@page import="com.vision.wb.AccountOfficersWb"%>
<%@page import="com.vision.wb.VisionVariablesWb"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.vb.TransactionCodeMappingsVb "%>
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
	TransactionCodeMappingsVb  transactionCodeMappingsVb  = null;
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
		transactionCodeMappingsVb  = new TransactionCodeMappingsVb ();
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
		transactionCodeMappingsVb  = (TransactionCodeMappingsVb )exceptionCode.getOtherInfo();
		actionType = exceptionCode.getActionType();
	}
	if(request.getAttribute("QueryResults") != null){
		List queryList = (ArrayList)request.getAttribute("QueryResults");
		actionType = (String)queryList.get(0);
		exceptionCode = (ExceptionCode)queryList.get(1);
		transactionCodeMappingsVb  = (TransactionCodeMappingsVb )exceptionCode.getOtherInfo();
		if(exceptionCode.getErrorCode()==16){
			strSeverity = "F";
			strResult = exceptionCode.getErrorMsg();
		}
	}
	String popup  ="";
	%>
<script type="text/javascript" src="js/jquery.dataTables.js"></script>
<script>
var dbStatus = '<%=transactionCodeMappingsVb.getDbStatus()%>';
screenVerificationReqd = '<%=transactionCodeMappingsVb .isVerificationRequired()%>';
actionType = '<%=actionType%>';
actionSeverity = 'S';
recordMaker = '<%=transactionCodeMappingsVb .getMaker()%>';
recordIndicator = '<%=transactionCodeMappingsVb.getRecordIndicator()%>';
actionSeverity = '<%=strSeverity%>';
function fnUpdateRestrication(){
	if(updateRestriction == "Y"){
		if(stringHasValue(updateRestCountry)){
			document.frmTransactionCodeMap.txtCountry.value = updateRestCountry;
			document.frmTransactionCodeMap.txtCountry.disabled = true;
			$("#imgCountry").removeAttr('onclick');
			$("#imgCountry").css('cursor','default');
		}
		if(stringHasValue(updateRestLeBook)){
			document.frmTransactionCodeMap.txtLeBook.value = updateRestLeBook;
			document.frmTransactionCodeMap.txtLeBook.disabled = true;
			$("#imgLeBook").removeAttr('onclick');
			$("#imgLeBook").css('cursor','default');
		}
		if(stringHasValue( updateRestProductAttribute)){
			document.frmTransactionCodeMap.txtProduct.value =  updateRestProductAttribute;
			document.frmTransactionCodeMap.txtProduct.disabled = true;
			$("#imgProduct").removeAttr('onclick');
			$("#imgProduct").css('cursor','default');
		}
		
	}
}
function disableKeyFields(disableValue){
	document.frmTransactionCodeMap.txtCountry.disabled = disableValue;
	document.frmTransactionCodeMap.txtLeBook.disabled = disableValue;	
	document.frmTransactionCodeMap.txtTransactionCodeGroup.disabled = disableValue;
	document.frmTransactionCodeMap.txtGlEnrichId.disabled = disableValue;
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
	document.frmTransactionCodeMap.lstRecordIndicator.disabled = disableValue;
	$('#lstRecordIndicator').trigger("liszt:updated");
}
function fnClear(){
	$("#txtCsrfPreventionSalt").prop("disabled",false);
	fnSubmitForm("clearTransactionCodeMap.html","frmTransactionCodeMap");
}
function fnCopy(){
	document.getElementById('idPreviousActionType').value = 'Copy';
	if(document.getElementById("divMakerVerifier1")){
		document.getElementById("divMakerVerifier1").style.display='none';
	}
	fnSetProfile('<%=transactionCodeMappingsVb.getRecordIndicator() == -1 ? 0 : transactionCodeMappingsVb.getRecordIndicator()%>','Copy','<%=transactionCodeMappingsVb .isVerificationRequired()%>','<%=transactionCodeMappingsVb .getMaker()%>',currentMaker, pAdd, pModify, pDelete, pInquiry, pVerification, actionSeverity);	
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
		fnSubmitForm("queryTransactionCodeMap.html","frmTransactionCodeMap");	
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
     	 $('#lightcontent').css('border','none');
         $('#lightcontent').css('display','block');
         $('#lightcontent').css('cursor','move');
         $('#lightcontent').css('z-index','1002');
         var w=$('#center').parent().width();
		 $('.white_overlaycontent').removeAttr('style');
	 	 var aw=(w-600)/2;
	 	 $('.white_overlaycontent').css('left',aw);
	 	 $('.white_overlaycontent').css('right',aw);
	 	 var c=$('#lightcontent').attr('class');
	     if(c=='white_overlaycontent ui-draggable expand' || c=='white_overlaycontent ui-draggable expand1' || c=='white_overlaycontent expand' || c=='white_overlaycontent expand1'){
	 		$('#lightcontent').css('border','none');
	     }else{
		    $('#lightcontent').css('border','3px solid #34549A');
	     }
     }
	     var w=$('#center').parent().width();
		 $('.white_overlaycontent').removeAttr('style');
		 var aw=(w-600)/2;
		 $('.white_overlaycontent').css('left',aw);
		 $('.white_overlaycontent').css('right',aw);
		 $('#lightcontent').css('width','600px');
 
		var queryString='';
		queryString = $("#frmTransactionCodeMap").serialize();
	    if(ajx_req1){
		  	ajx_req1.abort();
	   	}
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'queryPopupTransactionCodeMap.html?'+queryString,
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
	var transactionCodeGroup = '';
	var glEnrichId = '';
	if(document.getElementById('txtTransactionCodeGroup')){
		transactionCodeGroup =document.getElementById('txtTransactionCodeGroup').value;
	}
	if(document.getElementById('txtGlEnrichId')){
		glEnrichId=document.getElementById('txtGlEnrichId').value;
	}
	if(document.getElementById('txtCountry')){
		country=document.getElementById('txtCountry').value;
	}
	if(document.getElementById('txtLeBook')){
		leBook=document.getElementById('txtLeBook').value;
	}	
	var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
	var queryString='';
	queryString=queryString+'country='+country;
	queryString=queryString+'&leBook='+leBook;
	queryString=queryString+'&transactionCodeGroup='+transactionCodeGroup;
	queryString=queryString+'&glEnrichId='+glEnrichId;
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
 	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'reviewTransactionCodeMap.html?'+queryString,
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
	if(!stringHasValue(document.getElementById('txtTransactionCodeGroup').value)){
		$.msgBox({
			title:"<message:message code='transactionCodeGroup' javaScriptEscape='true' />",
		    content:"<message:message code='alertTransactionCodeGroup' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('txtTransactionCodeGroup').focus(); }
		});
		return false;
	}
	if(!stringHasValue(document.getElementById('txtGlEnrichId').value)){
		$.msgBox({
			title:"<message:message code='GlEnrichId' javaScriptEscape='true' />",
		    content:"<message:message code='alertGlEnrichId' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('txtGlEnrichId').focus(); }
		});
		return false;
	}
	if(!stringHasValue(document.getElementById('txtMrlLineDr').value)){
		$.msgBox({
			title:"<message:message code='MrlLineDr' javaScriptEscape='true' />",
		    content:"<message:message code='alertMrlLineDr' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('txtMrlLineDr').focus(); }
		});
		return false;
	}

	if (!stringHasValue(document.getElementById('txtMrlLineCr').value )){
		$.msgBox({
		    title:"<message:message code='MrlLineCr' javaScriptEscape='true' />",
		    content:"<message:message code='alertMrlLineCr' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('txtMrlLineCr').focus(); }
		});
		return false;
	}
	if (!stringHasValue(document.getElementById('txtProduct').value)){
		$.msgBox({
		    title:"<message:message code='product' javaScriptEscape='true' />",
		    content:"<message:message code='alertproduct' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('txtProduct').focus(); }
		});
		return false;
	}
	if(!stringHasValue(document.getElementById('txtProcessOuc').value)){
		$.msgBox({
			title:"<message:message code='ProcessOuc' javaScriptEscape='true' />",
		    content:"<message:message code='alertProcessOuc' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('txtProcessOuc').focus(); }
		});
		return false;
	}
	
	if(document.getElementById('lstTransactionCodeMappingStatus').value =='-1'){
		document.getElementById('lstTransactionCodeMappingStatus').value = '0';
		$('#lstTransactionCodeMappingStatus').trigger("liszt:updated");
	}
	return true;
	
}
function fnAdd(){
	if(fnValidate()){
		if(document.getElementById('lstTransactionCodeMappingStatus').value != 0){
			$.msgBox({
			    title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertAdditionofonlyactiverecordisallowed' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstTransactionCodeMappingStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstTransactionCodeMappingStatus').focus(); }
			});
			return;
		}
		fnSubmitForm("addTransactionCodeMap.html","frmTransactionCodeMap");
	}
}
function fnModify(){
	if(fnValidate()){
		if(dbStatus == 9 && document.getElementById('lstTransactionCodeMappingStatus').value == 9){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertCannotmodifyadeletedrecord' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstTransactionCodeMappingStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstTransactionCodeMappingStatus').focus(); }
			});			
			return false;
		}
		if(document.getElementById('lstRecordIndicator').value == 3){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertDeletePendingrecordscannotbemodified' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstTransactionCodeMappingStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstTransactionCodeMappingStatus').focus(); }
			});
			return false;
		}
		if(document.getElementById('lstTransactionCodeMappingStatus').value == 9){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertDeleteStatuscannotbesetthroughModifyoption' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstTransactionCodeMappingStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstTransactionCodeMappingStatus').focus(); }
			});
			return false;
		}
		if ((!(dbStatus == 0)) && (!(document.getElementById('lstTransactionCodeMappingStatus').value == 0))){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertModifyallowedonlyforActiveRecord' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstTransactionCodeMappingStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstTransactionCodeMappingStatus').focus(); }
			});
			return false;
		}
		if(document.getElementById('lstRecordIndicator').selectedItem && document.getElementById('lstRecordIndicator').value == 2 
				&& document.getElementById('lstTransactionCodeMappingStatus').selectedItem && (document.getElementById('lstTransactionCodeMappingStatus').value == 1 
						|| document.getElementById('lstTransactionCodeMappingStatus').value == 9 || document.getElementById('lstTransactionCodeMappingStatus').value == 2)){
			document.getElementById('lstTransactionCodeMappingStatus').focus();
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertOnlyactiverecordisallowedforAddPending' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstTransactionCodeMappingStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstTransactionCodeMappingStatus').focus(); }
			});
			return false;
		}
		if(document.getElementById('lstRecordIndicator').value == 2 && document.getElementById('lstTransactionCodeMappingStatus').value !=0){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertOnlyactiverecordisallowedforAddPending' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstTransactionCodeMappingStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstTransactionCodeMappingStatus').focus(); }
			});
			return false;
		}
		if(document.getElementById('lstRecordIndicator').selectedItem && document.getElementById('lstRecordIndicator').value == -1 
				&& document.getElementById('lstTransactionCodeMappingStatus').value != 0){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertAdditionofonlyactiverecordisallowed' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstTransactionCodeMappingStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstTransactionCodeMappingStatus').focus(); }
			});
			return false;
		}
		fnSubmitForm("modifyTransactionCodeMap.html","frmTransactionCodeMap");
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
		fnSubmitForm("deleteTransactionCodeMap.html","frmTransactionCodeMap");
	}
}
function fnApprove(){
	if(fnValidate()){
		fnSubmitForm("approveTransactionCodeMap.html","frmTransactionCodeMap");
	}
}
function fnReject(){
	if(fnValidate()){
		fnSubmitForm("rejectTransactionCodeMap.html","frmTransactionCodeMap");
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
	fnSubmitForm("queryTransactionCodeMap.html","frmTransactionCodeMap");
}
function fnClearCountry(){
	if(!stringHasValue(document.getElementById('txtCountry').value)){
		document.getElementById('txtLeBook').value = "";	
	}
}
function fnTransactionCodeGroup(){
	if(!stringHasValue(document.getElementById('txtTransactionCodeGroup').value)){
		document.getElementById('txtTransactionCodeGroupDesc').value = "";	
	}
}
function fnClearGlEnrichId(){
	if(!stringHasValue(document.getElementById('txtGlEnrichId').value)){
		document.getElementById('txtGLEnrichIdDesc').value = "";	
	}
}
function fnClearMrlLineDr(){
	if(!stringHasValue(document.getElementById('txtMrlLineDr').value)){
		document.getElementById('txtMrlLineDrDesc').value = "";	
	}
}
function fnClearMrlLineCr(){
	if(!stringHasValue(document.getElementById('txtMrlLineCr').value)){
		document.getElementById('txtMrlLineCrDesc').value = "";	
	}
}
function fnClearProduct(){
	if(!stringHasValue(document.getElementById('txtProduct').value)){
		document.getElementById('txtProductDesc').value = "";	
	}
}
function fnClearProcessOuc(){
	if(!stringHasValue(document.getElementById('txtProcessOuc').value)){
		document.getElementById('txtProcessOucDesc').value = "";	
	}
}

function fnClearOucOverride(){
	if(!stringHasValue(document.getElementById('txtOucOverride').value)){
		document.getElementById('txtOucOverrideDesc').value = "";	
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

<form  action="post" name="frmTransactionCodeMap" id="frmTransactionCodeMap">
	<input type="hidden" id="popup" name="popup"/>
	<input type="hidden" id="idPreviousActionType" name="previousActionType"/>
	<input type="hidden" name="dateCreation" value="<%=transactionCodeMappingsVb.getDateCreation()%>"/>
	<input type="hidden" name="dateLastModified" value="<%=transactionCodeMappingsVb.getDateLastModified()%>"/>
	<input type="hidden" name="maker" value="<%=transactionCodeMappingsVb.getMaker()%>"/>
	<input type="hidden" name="verifier" value="<%=transactionCodeMappingsVb.getVerifier()%>"/>
	<input type="hidden" name="csrfPreventionSalt" id="txtCsrfPreventionSalt" value="<c:out value='${csrfPreventionSalt}'/>"/>
	
  <table border="0"  id="tableID"  width="100%" cellpadding="0" cellspacing="1">
	<tbody>
      <tr>
		<td nowrap><message:message code="recordIndicator" /></td>
		<td>
	       <select  name="recordIndicator" id="lstRecordIndicator" style="width:189px;" class='chosen-select'>
	      	 <option value="-1"><message:message code="select" /></option>
	      		<% for (Ctr = 0; Ctr < recordIArrayC.size(); Ctr++){
				vObjNumTab = (NumSubTabVb) recordIArrayC.get(Ctr);
				if (transactionCodeMappingsVb.getRecordIndicator()== vObjNumTab.getNumSubTab()){%>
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
				<select name="transCodeMappingsStatus" id="lstTransactionCodeMappingStatus" style="width:189px;" class='chosen-select'>
				<option value ="-1" ><message:message code="select"/></option>
				<% for (Ctr = 0; Ctr < statusArrayC.size(); Ctr++){
					vObjNumTab = (NumSubTabVb) statusArrayC.get(Ctr);
					if (transactionCodeMappingsVb .getTransCodeMappingsStatus()== vObjNumTab.getNumSubTab()){%>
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
			onblur="fnEnterOnlyAlpha(event, this);" onkeyup="return fnEnterOnlyAlpha(event,this);" onkeypress="return fnEnterOnlyAlpha(event,this);"
			maxlength="2" value="<%=transactionCodeMappingsVb .getCountry()%>" id="txtCountry" name="country" class=" x-form-text x-form-field"/>
			<img src="resources/themes/images/nav_screen_23.png" id="imgCountry" class="magimg" onclick="fnCountryLeBook('txtCountry', 'txtLeBook', '', '<message:message code='countryLEBook' />')" />

		</td>
		<td nowrap id="tdID"><message:message code="leBook" />&nbsp;<span style="color:red;">*</span></td>
		 <td id="tdID">
			<input type="text" style="width:375px;" autocomplete="off" size="25" 
			onkeypress="return blockNonNumbers(this, event, false, false);" onKeyUp="blockNonNumbers(this, event, false, false);" 
			maxlength="2" value="<%=transactionCodeMappingsVb.getLeBook()%>" id="txtLeBook" name="leBook" class=" x-form-text x-form-field"/>
			<img src="resources/themes/images/nav_screen_23.png" id="imgLeBook" class="magimg" onclick="fnCountryLeBook('txtCountry', 'txtLeBook', '', '<message:message code='countryLEBook' />')" />
		</td>
	</tr>
	<tr>
		<td nowrap id="tdID"><message:message code="transactionCodeGroup" />&nbsp;<span style="color:red;">*</span></td>
		 <td id="tdID">
			<input type="text" style="width: 180px;text-transform: uppercase" autocomplete="off" 
			size="25"  onblur="fnEnterAlphaNumber(event, this);fnTransactionCodeGroup()" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
			maxlength="10" value="<%=transactionCodeMappingsVb .getTransactionCodeGroup()%>" id="txtTransactionCodeGroup" name="transactionCodeGroup" class=" x-form-text x-form-field"/>
		  <img src="resources/themes/images/nav_screen_23.png" id="imgLeBook" class="magimg" onclick="fnTransCodeGrp('txtTransactionCodeGroup', 'txtTransactionCodeGroupDesc', 'txtCountry', 'txtLeBook','', '<message:message code='transactionCodeGroup' />')" />
		</td>
		<td nowrap id="tdID"><message:message code="transactionCodeGroupDesc" /></td>
		 <td id="tdID">
			<input type="text" style="width: 375px;" autocomplete="off" size="25"  readonly="readonly"
			maxlength="45" value="<%=transactionCodeMappingsVb.getTransactionCodeGroupDesc()%>" id="txtTransactionCodeGroupDesc" name="transactionCodeGroupDesc" class=" x-form-text x-form-field"/>
		</td>
	</tr>
	<tr>
		<td nowrap id="tdID"><message:message code="glEnrichId" />&nbsp;<span style="color:red;">*</span></td>
		 <td id="tdID">
			<input type="text" style="width: 180px;text-transform: uppercase" autocomplete="off" size="25" 
			 onblur="fnEnterAlphaNumber(event, this);fnClearGlEnrichId()" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);"
			maxlength="4" value="<%=transactionCodeMappingsVb .getGlEnrichId()%>" id="txtGlEnrichId" name="glEnrichId" class=" x-form-text x-form-field"/>
			<img src="resources/themes/images/nav_screen_23.png"  class="magimg" onclick="fnGlEnrichId('txtGlEnrichId', 'txtGLEnrichIdDesc','<message:message code='glEnrichId' />')" />

		</td>
		<td nowrap id="tdID"><message:message code="glEnrichIdDesc" /></td>
		 <td id="tdID">
			<input type="text" style="width: 375px;" autocomplete="off" size="25" readonly="readonly"
			maxlength="45" value="<%=transactionCodeMappingsVb.getGlEnrichIdDesc()%>" id="txtGLEnrichIdDesc" name="glEnrichIdDesc" class=" x-form-text x-form-field"/>
		</td>
	</tr>
	<tr>
		<td nowrap id="tdID"><message:message code="TaxAllowable" /></td>
		 <td id="tdID">
			<input type="text" style="width: 180px; text-align: right; text-transform: uppercase" autocomplete="off" size="25" 
			onKeyPress="return blockNonNumbers(this, event, true, false);" onBlur="extractNumber(this,3,2,false); fnAddComma(this, 2);" onKeyUp="extractNumber(this,3,2,false);addZeroDecimal(this)" 
			maxlength="6" value="<%=transactionCodeMappingsVb .getTaxAllowable()%>" id="txtTaxAllowable" name="taxAllowable" class=" x-form-text x-form-field"/>
		</td>
	 </tr>
	 <tr>
		<td nowrap id="tdID"><message:message code="MrlLineDr" /></td>
		 <td id="tdID">
			<input type="text" style="width: 180px;text-transform: uppercase" autocomplete="off" size="25" 
			onblur="fnEnterAlphaNumber(event, this);fnClearMrlLineDr()" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);"
			maxlength="7" value="<%=transactionCodeMappingsVb .getMrlLineDr()%>" id="txtMrlLineDr" name="mrlLineDr" class=" x-form-text x-form-field"/>
			<img src="resources/themes/images/nav_screen_23.png" class="magimg" onclick="fnMrlWithSourceType('txtMrlLineDr', 'txtMrlLineDrDesc','<message:message code='MrlLineDr' />')" />

		</td>
		<td nowrap id="tdID"><message:message code="MrlLineDrDesc" /></td>
		 <td id="tdID">
			<input type="text" style="width: 375px;" autocomplete="off" size="25" readonly="readonly"
			maxlength="45" value="<%=transactionCodeMappingsVb.getMrlLineDrDesc()%>" id="txtMrlLineDrDesc" name="mrlLineDrDesc" class=" x-form-text x-form-field"/>
		</td>
	</tr>
	<tr>
		<td nowrap id="tdID"><message:message code="MrlLineCr" /></td>
		 <td id="tdID">
			<input type="text" style="width: 180px;text-transform: uppercase" autocomplete="off" size="25" 
			onblur="fnEnterAlphaNumber(event, this);fnClearMrlLineCr()" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);"
			maxlength="7" value="<%=transactionCodeMappingsVb.getMrlLineCr()%>" id="txtMrlLineCr" name="mrlLineCr" class=" x-form-text x-form-field"/>
			<img src="resources/themes/images/nav_screen_23.png"  class="magimg" onclick="fnMrlWithSourceType('txtMrlLineCr', 'txtMrlLineCrDesc','<message:message code='MrlLineCr' />')" />

		</td>
		<td nowrap id="tdID"><message:message code="MrlLineCrDesc" /></td>
		 <td id="tdID">
			<input type="text" style="width: 375px;" autocomplete="off" size="25" readonly="readonly"
			maxlength="45" value="<%=transactionCodeMappingsVb.getMrlLineCrDesc()%>" id="txtMrlLineCrDesc" name="mrlLineCrDesc" class=" x-form-text x-form-field"/>
		</td>
	</tr>
	<tr>
		<td nowrap id="tdID"><message:message code="product" /></td>
		 <td id="tdID">
			<input type="text" style="width: 180px;text-transform: uppercase" autocomplete="off" size="25" 
			onblur="fnEnterAlphaNumber(event, this);fnClearProduct()" onkeypress=" return fnEnterAlphaNumber(event, this);" 
			maxlength="8" value="<%=transactionCodeMappingsVb .getProduct()%>" id="txtProduct" name="product" class=" x-form-text x-form-field"/>
			<img src="resources/themes/images/nav_screen_23.png"  class="magimg" onclick="fnProducts('txtProduct','txtProductDesc','<message:message code='product'/>','0')" />

		</td>
		<td nowrap id="tdID"><message:message code="ProductDesc" /></td>
		 <td id="tdID">
			<input type="text" style="width: 375px;" autocomplete="off" size="25" readonly="readonly"
			maxlength="45" value="<%=transactionCodeMappingsVb.getProductDesc()%>" id="txtProductDesc" name="productDesc" class=" x-form-text x-form-field"/>
		</td>
	</tr>
	<tr>
		<td nowrap id="tdID"><message:message code="ProcessOuc" /></td>
		 <td id="tdID">
			<input type="text" style="width: 180px;text-transform: uppercase" autocomplete="off" size="25" 
			onblur="fnEnterAlphaNumber(event, this);fnClearProcessOuc()" onkeypress=" return fnEnterAlphaNumber(event, this);" 
			maxlength="20" value="<%=transactionCodeMappingsVb .getProcessOuc()%>" id="txtProcessOuc" name="processOuc" class=" x-form-text x-form-field"/>
			<img src="resources/themes/images/nav_screen_23.png"  class="magimg" onclick="fnVisionOuc('txtProcessOuc', 'txtProcessOucDesc', 'txtCountry', 'txtLeBook','<message:message code='ProcessOuc' />')" />

		</td>
		<td nowrap id="tdID"><message:message code="ProcessOucDesc" /></td>
		 <td id="tdID">
			<input type="text" style="width: 375px;" autocomplete="off" size="25" readonly="readonly"
			maxlength="40" value="<%=transactionCodeMappingsVb.getProcessOucDesc()%>" id="txtProcessOucDesc" name="processOucDesc" class=" x-form-text x-form-field"/>
		</td>
	</tr>
	  
		  <tr>
		<td nowrap id="tdID"><message:message code="OucOverride" /></td>
		 <td id="tdID">
			<input type="text" style="width: 180px;text-transform: uppercase" autocomplete="off" size="25" 
		    onblur="fnEnterAlphaNumber(event, this);fnClearOucOverride()" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
			maxlength="20" value="<%=transactionCodeMappingsVb .getOucOverride()%>" id="txtOucOverride" name="oucOverride" class=" x-form-text x-form-field"/>
			<img src="resources/themes/images/nav_screen_23.png"  class="magimg" onclick="fnVisionOuc('txtOucOverride', 'txtOucOverrideDesc', 'txtCountry', 'txtLeBook','<message:message code='OucOverride' />')" />

		</td>
		<td nowrap id="tdID"><message:message code="OucOverrideDesc" /></td>
		 <td id="tdID">
			<input type="text" style="width: 375px;" autocomplete="off" size="25" readonly="readonly"
			maxlength="40" value="<%=transactionCodeMappingsVb.getOucOverrideDesc()%>" id="txtOucOverrideDesc" name="oucOverrideDesc" class=" x-form-text x-form-field"/>
		</td>
	</tr>
</table>
	<% if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length() > 0){
		if("F".equalsIgnoreCase(strSeverity)){%>
			<script>
			actionType = '<%=transactionCodeMappingsVb .getPreviousActionType()%>';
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
				var limit = document.frmTransactionCodeMap.elements.length;
				for (i=0;i<limit;i++) {
					document.frmTransactionCodeMap.elements[i].disabled = true;
				}
			</script>
	<%}}%>
	<% if(!"Clear".equalsIgnoreCase(actionType) && !"Add".equalsIgnoreCase(actionType)){%>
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
							<% if (transactionCodeMappingsVb.getMaker() != 0){%> <%=transactionCodeMappingsVb.getMaker()%> 
							<input type="hidden" name="htxtmainverifier" value="<%=transactionCodeMappingsVb.getMaker()%>"/><%}%>					
						</td>
						<td nowrap width="33.3%" style="padding-top:3px;padding-bottom:3px;">
							<b><message:message code="name"/>&nbsp;:&nbsp;&nbsp;</b>
							<% if (transactionCodeMappingsVb.getMaker() != 0){%> <%=transactionCodeMappingsVb.getMakerName()%> <%}%>
							<input type="hidden" name="makerName" value="<%=transactionCodeMappingsVb.getMakerName()%>"/>
						</td>
						<td nowrap style="float: right;padding-top:3px;padding-bottom:3px; padding-right: 10px;">
							<div style="width:190px;text-align: left;">
								<b><message:message code="dateCreated"/>&nbsp;&nbsp;:&nbsp;&nbsp;</b>
								<%=transactionCodeMappingsVb.getDateCreation()%>
								<input type="hidden" name="dateCreation" value="<%=transactionCodeMappingsVb.getDateCreation()%>"/>
							</div>
						</td>
					</tr>
			</table>
			<table border="0"  cellpadding="0" cellspacing="0"  id="makerTable1" width="98%">
					<tr style="background-color: #C9D8EB;">
					<td nowrap width="43.3%" style="padding-left:10px;padding-top:3px;padding-bottom:3px;">
						<b><message:message code="verifier" />&nbsp;:&nbsp;&nbsp;</b>
						<%if (transactionCodeMappingsVb.getVerifier() != 0){%> <%=transactionCodeMappingsVb.getVerifier()%> 
						<input type="hidden" name="htxtmainverifier" value="<%=transactionCodeMappingsVb.getVerifier()%>"/><%}%>					
					</td>
					<td nowrap width="33.3%" style="padding-top:3px;padding-bottom:3px;">
						<b><message:message code="name" />&nbsp;:&nbsp;&nbsp;</b>
						<% if (transactionCodeMappingsVb.getVerifier() != 0){%> <%=transactionCodeMappingsVb.getVerifierName()%> <%}%>
						<input type="hidden" name="verifierName" value="<%=transactionCodeMappingsVb.getVerifierName()%>"/>
					</td>
					<td nowrap style="float: right;padding-top:3px;padding-bottom:3px; padding-right: 10px;">
						<div style="width:190px;text-align: left;">
							<b><message:message code="dateModified" />&nbsp;:&nbsp;&nbsp;</b>
							<%=transactionCodeMappingsVb.getDateLastModified()%>
							<input type="hidden" name="dateLastModified" value="<%=transactionCodeMappingsVb.getDateLastModified()%>"/>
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
		<span class="wowwindow-title"><message:message code="query" /></span>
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