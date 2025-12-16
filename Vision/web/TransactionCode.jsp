<%@page import="com.vision.util.ValidationUtil"%>
<%@include file="taglib_includes.jsp" %>
<%@include file="MagnifierFunction.jsp"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.vb.TransactionCodesVb"%>
<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@include file="StringUtils.jsp"%>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<%	/* JSP Variables Initialisation */
  	String actionType         = "Clear";
  	String strResult          = "";
  	String strSeverity = "S";
  	int Ctr                   = 0;
  	HttpSession httpses       = request.getSession();
  	String strMakerName       = "";
	String strVerifierName    = "";
	TransactionCodesVb vObjMain = null;
	NumSubTabVb vObjNumTab   = null;
	AlphaSubTabVb vObjAlphaTab = null;
	ExceptionCode exceptionCode = null;
	ArrayList arrListRecordIndicator = null;
	ArrayList arrListStatus = null;
	ArrayList arrListSource = null;
	ArrayList arrListChannel = null;
	ArrayList arrListAttribute1 = null;
	ArrayList arrListAttribute2 = null;
	ArrayList arrListAttribute3 = null;
	int queryPopupLength = -1;
	if(session.getAttribute("QueryPopupResult")!=null){
		String listResult =(String) session.getAttribute("QueryPopupResult");
		queryPopupLength = Integer.parseInt(listResult);
	}	
	if(httpses.getAttribute("pageLoadValues") != null){
		List list = (ArrayList)httpses.getAttribute("pageLoadValues");	
		if (list != null && list.size()>0){
			
			arrListStatus = (ArrayList) list.get(0);
			arrListRecordIndicator = (ArrayList) list.get(1);
			arrListSource = (ArrayList) list.get(2);
			arrListChannel = (ArrayList) list.get(3);
			arrListAttribute1 = (ArrayList) list.get(4);
			arrListAttribute2 = (ArrayList) list.get(5);
			arrListAttribute3 = (ArrayList) list.get(6);
		}
	}
	
	if("Clear".equalsIgnoreCase(actionType)){
		vObjMain = new TransactionCodesVb();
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
		vObjMain = (TransactionCodesVb)exceptionCode.getOtherInfo();
		actionType = exceptionCode.getActionType();
	}
		if(request.getAttribute("QueryResults") != null){
		List queryList = (ArrayList)request.getAttribute("QueryResults");
		actionType = (String)queryList.get(0);
		exceptionCode = (ExceptionCode)queryList.get(1);
		vObjMain = (TransactionCodesVb)exceptionCode.getOtherInfo();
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

function fnUpdateRestrication(){
	if(updateRestriction == "Y"){
		if(stringHasValue(updateRestCountry)){
			document.frmTransactionCode.txtCountry.value = updateRestCountry;
			document.frmTransactionCode.txtCountry.disabled = true;
			document.getElementById("imgCountry").style.cursor="";
		}
		if(stringHasValue(updateRestLeBook)){
			document.frmTransactionCode.txtLeBook.value = updateRestLeBook;
			document.frmTransactionCode.txtLeBook.disabled = true;
			document.getElementById("imgLeBook").style.cursor="";
		}
		
	}
}
function disableKeyFields(booleanValue){	
	document.frmTransactionCode.txtCountry.disabled = booleanValue;
	document.frmTransactionCode.txtLeBook.disabled = booleanValue;
	if(booleanValue == true){
			document.getElementById("imgCountry").style.cursor="";
		    document.getElementById("imgLeBook").style.cursor="";
		}
	if(booleanValue == false){
		$("#imgCountry").css('cursor','pointer');
		$("#imgCountry").attr( "onclick", "fnCountryLeBook('txtCountry', 'txtLeBook', '', '<message:message code='countryLEBook' />')");
		$("#imgLeBook").css('cursor','pointer');
		$("#imgLeBook").attr( "onclick", "fnCountryLeBook('txtCountry', 'txtLeBook', '', '<message:message code='countryLEBook' />')");
	}
	document.frmTransactionCode.txtTransactionCode.disabled = booleanValue;
	document.frmTransactionCode.lstSourceId.disabled = booleanValue;
	$('#lstSourceId').trigger("liszt:updated");
	document.frmTransactionCode.lstTransactionChannel.disabled = booleanValue;
	$('#lstTransactionChannel').trigger("liszt:updated");
	document.frmTransactionCode.lstRecordIndicator.disabled = booleanValue;
	$('#lstRecordIndicator').trigger("liszt:updated");
}
function fnClear(){
	$("#txtCsrfPreventionSalt").prop("disabled",false);
	fnSubmitForm("clearTransactionCodes.html","frmTransactionCode");
}
function fnCopy(){
	document.getElementById('idPreviousActionType').value = 'Copy';
	if(document.getElementById("divMakerVerifier1")){
		document.getElementById("divMakerVerifier1").style.display='none';
	}
	fnSetProfile('<%=vObjMain.getRecordIndicator() == -1 ? 0 : vObjMain.getRecordIndicator()%>','Copy','<%=vObjMain.isVerificationRequired()%>','<%=vObjMain.getMaker()%>',currentMaker, pAdd, pModify, pDelete, pInquiry, pVerification, actionSeverity);	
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
		fnSubmitForm("queryTransactionCodes.html","frmTransactionCode");	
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
		        	var w=$('#center').parent().width();
		    	 	var aw=(w-859)/2;
		    	 	$('.white_overlaycontent').css('left',aw);
		    	 	$('.white_overlaycontent').css('right',aw);
		    		 $('#lightcontent').css('width','856px');		        	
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

    	 var w=$('#center').parent().width();
		 $('.white_overlaycontent').removeAttr('style');
		 var aw=(w-859)/2;
		 $('.white_overlaycontent').css('left',aw);
		 $('.white_overlaycontent').css('right',aw);
 		 $('#lightcontent').css('width','856px');
     
		var queryString='';
		queryString = $("#frmTransactionCode").serialize();
	    if(ajx_req1){
		  	ajx_req1.abort();
	   	}
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'queryPopupTransactionCodes.html?'+queryString,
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
	var sourceId = '';
	var transactionCode = '';
	var transactionChannel = '';
	if(document.getElementById('txtCountry')){
		country=document.getElementById('txtCountry').value;
	}
	if(document.getElementById('txtLeBook')){
		leBook=document.getElementById('txtLeBook').value;
	}		
	if(document.getElementById('txtTransactionCode')){
		transactionCode=document.getElementById('txtTransactionCode').value;
	}
	if(document.getElementById('lstSourceId')){
		sourceId=document.getElementById('lstSourceId').value;
	}
	if(document.getElementById('lstTransactionChannel')){
		transactionChannel=document.getElementById('lstTransactionChannel').value;
	}
	 var saltToken = "<c:out value='${csrfPreventionSalt}'/>";		
	var queryString='';
	queryString=queryString+'&country='+country;
	queryString=queryString+'&leBook='+leBook;
	queryString=queryString+'&transactionCode='+transactionCode;
	queryString=queryString+'&sourceId='+sourceId;
	queryString=queryString+'&transactionChannel='+transactionChannel;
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
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'reviewTransactionCodes.html?'+queryString,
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
	if(!stringHasValue(document.getElementById('txtTransactionCode').value)){
		$.msgBox({
		    title:"<message:message code='TransactionCode' javaScriptEscape='true'/>",
		    content:"<message:message code='alertTransactionCode' javaScriptEscape='true'/>",
		    type:"error",
		    afterClose: function() {document.getElementById('txtTransactionCode').focus();}
		});
		return false;
	}
	if(!stringHasValue(document.getElementById('txtTransactionCodeDesc').value)){
		$.msgBox({
		    title:"<message:message code='transCodeDescription' javaScriptEscape='true'/>",
		    content:"<message:message code='alertTransactionCodeDesc' javaScriptEscape='true'/>",
		    type:"error",
		    afterClose: function() {document.getElementById('txtTransactionCodeDesc').focus();}
		});
		return false;
	}
	
	if (document.getElementById('lstSourceId').value =='-1'){
		$.msgBox({
		    title:"<message:message code='sourceId' javaScriptEscape='true' />",
		    content:"<message:message code='alertSourceId' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { 
		    $('#lstSourceId').chosen().trigger("liszt:activate");
		    document.getElementById('lstSourceId').focus(); }
		});
		return false;
	}
	if (document.getElementById('lstTransactionChannel').value =='-1'){
		$.msgBox({
		    title:"<message:message code='TransactionChannel' javaScriptEscape='true' />",
		    content:"<message:message code='alertTransactionChannel' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { 
		    $('#lstTransactionChannel').chosen().trigger("liszt:activate");
		    document.getElementById('lstTransactionChannel').focus(); }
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
	
	if(!stringHasValue(document.getElementById('txtCurrency').value)){
		$.msgBox({
		    title:"<message:message code='currency' javaScriptEscape='true'/>",
		    content:"<message:message code='alertCurrency' javaScriptEscape='true'/>",
		    type:"error",
		    afterClose: function() {document.getElementById('txtCurrency').focus();}
		});
		return false;
	}
	
	if (document.getElementById('lstIncludeCount').value =='-1'){
		$.msgBox({
		    title:"<message:message code='includeCount' javaScriptEscape='true' />",
		    content:"<message:message code='alertIncludeCount' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { 
		    $('#lstIncludeCount').chosen().trigger("liszt:activate");
		    document.getElementById('lstIncludeCount').focus(); }
		});
		return false;
	}
	if (document.getElementById('lstTcAttribute1').value =='-1'){
		$.msgBox({
		    title:"<message:message code='tcAttribute1' javaScriptEscape='true' />",
		    content:"<message:message code='alertTcAttribute1' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { 
		    $('#lstTcAttribute1').chosen().trigger("liszt:activate");
		    document.getElementById('lstTcAttribute1').focus(); }
		});
		return false;
	}
	if (document.getElementById('lstTcAttribute2').value =='-1'){
		$.msgBox({
		    title:"<message:message code='tcAttribute2' javaScriptEscape='true' />",
		    content:"<message:message code='alertTcAttribute2' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() {
		    $('#lstTcAttribute2').chosen().trigger("liszt:activate"); 
		    document.getElementById('lstTcAttribute2').focus(); }
		});
		return false;
	}
	if (document.getElementById('lstTcAttribute3').value =='-1'){
		$.msgBox({
		    title:"<message:message code='tcAttribute3' javaScriptEscape='true' />",
		    content:"<message:message code='alertTcAttribute3' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { 
		    $('#lstTcAttribute3').chosen().trigger("liszt:activate");
		    document.getElementById('lstTcAttribute3').focus(); }
		});
		return false;
	}
	if(!stringHasValue(document.getElementById('txtFixedUnitCost').value)){
		$.msgBox({
		    title:"<message:message code='FixedUnitCost' javaScriptEscape='true'/>",
		    content:"<message:message code='alertFixedUnitCost' javaScriptEscape='true'/>",
		    type:"error",
		    afterClose: function() {document.getElementById('txtFixedUnitCost').focus();}
		});
		return false;
	}
	if(!stringHasValue(document.getElementById('txtDynamicUnitCost').value)){
		$.msgBox({
		    title:"<message:message code='DynamicUnitCost' javaScriptEscape='true'/>",
		    content:"<message:message code='alertDynamicUnitCost' javaScriptEscape='true'/>",
		    type:"error",
		    afterClose: function() {document.getElementById('txtDynamicUnitCost').focus();}
		});
		return false;
	}
	if(!stringHasValue(document.getElementById('txtCost1').value)){
		$.msgBox({
		    title:"<message:message code='Cost1' javaScriptEscape='true'/>",
		    content:"<message:message code='alertCost1' javaScriptEscape='true'/>",
		    type:"error",
		    afterClose: function() {document.getElementById('txtCost1').focus();}
		});
		return false;
	}
	if(!stringHasValue(document.getElementById('txtCost2').value)){
		$.msgBox({
		    title:"<message:message code='Cost2' javaScriptEscape='true'/>",
		    content:"<message:message code='alertCost2' javaScriptEscape='true'/>",
		    type:"error",
		    afterClose: function() {document.getElementById('txtCost2').focus();}
		});
		return false;
	}
	if(document.getElementById('lstTransCodeStatus').value =='-1'){
		document.getElementById('lstTransCodeStatus').value = '0';
		$('#lstTransCodeStatus').trigger("liszt:updated");
	}
	return true;
}

function fnAdd(){
	if(fnValidate()){
		if(document.getElementById('lstTransCodeStatus').value != 0){
			$.msgBox({
			    title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertAdditionofonlyactiverecordisallowed' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstTransCodeStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstTransCodeStatus').focus(); }
			});
			return;
		}
		fnSubmitForm("addTransactionCodes.html","frmTransactionCode");
	}
}
function fnModify(){
	if(fnValidate()){
		if(dbStatus == 9 && document.getElementById('lstTransCodeStatus').value == 9){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertCannotmodifyadeletedrecord' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstTransCodeStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstTransCodeStatus').focus(); }
			});			
			return false;
		}
		if(document.getElementById('lstRecordIndicator').value == 3){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertDeletePendingrecordscannotbemodified' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstTransCodeStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstTransCodeStatus').focus(); }
			});
			return false;
		}
		if(document.getElementById('lstTransCodeStatus').value == 9){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertDeleteStatuscannotbesetthroughModifyoption' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstTransCodeStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstTransCodeStatus').focus(); }
			});
			return false;
		}
		if ((!(dbStatus == 0)) && (!(document.getElementById('lstTransCodeStatus').value == 0))){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertModifyallowedonlyforActiveRecord' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstTransCodeStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstTransCodeStatus').focus(); }
			});
			return false;
		}
		if(document.getElementById('lstRecordIndicator').selectedItem && document.getElementById('lstRecordIndicator').value == 2 
				&& document.getElementById('lstTransCodeStatus').selectedItem && (document.getElementById('lstTransCodeStatus').value == 1 
						|| document.getElementById('lstTransCodeStatus').value == 9 || document.getElementById('lstTransCodeStatus').value == 2)){
			document.getElementById('lstTransCodeStatus').focus();
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertOnlyactiverecordisallowedforAddPending' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstTransCodeStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstTransCodeStatus').focus(); }
			});
			return false;
		}
		if(document.getElementById('lstRecordIndicator').value == 2 && document.getElementById('lstTransCodeStatus').value !=0){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertOnlyactiverecordisallowedforAddPending' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstTransCodeStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstTransCodeStatus').focus(); }
			});
			return false;
		}
		if(document.getElementById('lstRecordIndicator').selectedItem && document.getElementById('lstRecordIndicator').value == -1 
				&& document.getElementById('lstTransCodeStatus').value != 0){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertAdditionofonlyactiverecordisallowed' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstTransCodeStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstTransCodeStatus').focus(); }
			});
			return false;
		}
		fnSubmitForm("modifyTransactionCodes.html","frmTransactionCode");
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
		fnSubmitForm("deleteTransactionCodes.html","frmTransactionCode");
	}
}
function fnApprove(){
	if(fnValidate()){
		fnSubmitForm("approveTransactionCodes.html","frmTransactionCode");
	}
}
function fnReject(){
	if(fnValidate()){
		fnSubmitForm("rejectTransactionCodes.html","frmTransactionCode");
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
	fnSubmitForm("queryTransactionCodes.html","frmTransactionCode");
}
function fnClearTransactionCodeGroup(){
	if(!stringHasValue(document.getElementById('txtTransactionCodeGroup').value)){
		document.getElementById('txtTransCodeGroupDesc').value = "";	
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

	<form  action="post" name="frmTransactionCode" id="frmTransactionCode">
		<input type="hidden" id="popup" name="popup"/>
		<input type="hidden" id="idPreviousActionType" name="previousActionType"/>
		<input type="hidden" name="csrfPreventionSalt" id="txtCsrfPreventionSalt" value="<c:out value='${csrfPreventionSalt}'/>"/>
		
		<input type="hidden" name="dateCreation" value="<%=vObjMain.getDateCreation()%>"/>
<input type="hidden" name="dateLastModified" value="<%=vObjMain.getDateLastModified()%>"/>
<input type="hidden" name="maker" value="<%=vObjMain.getMaker()%>"/>
<input type="hidden" name="verifier" value="<%=vObjMain.getVerifier()%>"/>	
	<table border="0"  id="tableID"  width="100%" cellpadding="0" cellspacing="1">
	<tbody>
	  <tr>
		<td nowrap><message:message code="recordIndicator"/></td>
		<td>
	       <select name="recordIndicator" id="lstRecordIndicator" style="width:189px;" class='chosen-select'>
	       <option selected value="-1"><message:message code="select"/></option>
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
		<td id="tdID" nowrap><message:message code="status"/></td>
			<td id="tdID">
				 <select name="transCodeStatus" id="lstTransCodeStatus" style="width:189px;" class='chosen-select'>
				 	<option value="-1"><message:message code="select"/></option>
					<% for (Ctr = 0; Ctr < arrListStatus.size(); Ctr++){
					vObjNumTab = (NumSubTabVb) arrListStatus.get(Ctr);
					if (vObjMain.getTransCodeStatus()== vObjNumTab.getNumSubTab()){%>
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
				<input class=" x-form-text x-form-field" type="text"  name="country" style="width:180px; text-transform: uppercase" 
				maxlength="2" id="txtCountry" value="<%=vObjMain.getCountry()%>" onblur="fnEnterOnlyAlpha(event, this);" onkeyup="return fnEnterOnlyAlpha(event,this);" onkeypress="return fnEnterOnlyAlpha(event,this);">
				<img src="images/nav_screen_23.png" id="imgCountry" class="magimg"  onclick="fnCountryLeBook('txtCountry', 'txtLeBook', '','<message:message code='countryLEBook'/>')"/>
		</td>
		<td id="tdID" nowrap><message:message code="leBook"/>&nbsp;<span style="color:red;">*</span></td>
			<td id="tdID">
				<input class=" x-form-text x-form-field" type="text"  name="leBook" style="width:375px;"
				maxlength="2" id="txtLeBook" value="<%=vObjMain.getLeBook()%>" onkeypress="return blockNonNumbers(this, event, false, false);" onKeyUp="blockNonNumbers(this, event, false, false);" >
				<img src="images/nav_screen_23.png" id="imgLeBook" class="magimg"   onclick="fnCountryLeBook('txtCountry', 'txtLeBook', '','<message:message code='countryLEBook'/>')"/>
			</td>
		</tr>
		<tr>
			<td id="tdID" nowrap><message:message code="TransactionCode"/>&nbsp;<span style="color:red;">*</span></td>
			<td id="tdID">
				<input class=" x-form-text x-form-field" type="text"  name="transactionCode" style="width:180px; text-transform: uppercase;"
				maxlength="10" id="txtTransactionCode" value="<%=vObjMain.getTransactionCode()%>" 
				onblur="fnEnterAlphaNumber(event, this)" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" />
			</td>
			<td id="tdID" nowrap><message:message code="description"/></td>
			<td id="tdID"> 
			<input class=" x-form-text x-form-field" type="text" style="width:375px;" value="<%=vObjMain.getTransCodeDescription()%>"
			   focusOut="fnTrimDesc(event);" name="transCodeDescription" id="txtTransactionCodeDesc" maxlength="40">
		</td>
		</tr>
		<tr>
		<td nowrap id="tdID"><message:message code="sourceId" />&nbsp;<span style="color:red;">*</span></td>
		<td id="tdID">
				<select name="sourceId" id="lstSourceId" style="width:189px;" class='chosen-select'>
				<option value="-1"><message:message code="select"/></option>
				<% for (Ctr = 0; Ctr < arrListSource.size(); Ctr++){
					vObjNumTab = (NumSubTabVb) arrListSource.get(Ctr);
					if (Integer.parseInt(vObjMain.getSourceId())== vObjNumTab.getNumSubTab()){%>
						<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" > <%=vObjNumTab.getDescription().trim()%></option>
					<%}else{%>
						<option value = "<%=vObjNumTab.getNumSubTab()%>" ><%=vObjNumTab.getDescription().trim()%></option>
					<%}}%>
				</select>
		</td>
				<td id="tdID" nowrap><message:message code="transChannel"/>&nbsp;<span style="color:red;">*</span></td>
				  <td id="tdID">
				    <select style="width:384px;" id="lstTransactionChannel" name="transactionChannel" class='chosen-select'>
				    <option value="-1"><message:message code="select"/></option>
						<% for (Ctr = 0; Ctr < arrListChannel.size(); Ctr++){
						vObjAlphaTab = (AlphaSubTabVb) arrListChannel.get(Ctr);
						if (vObjMain.getTransactionChannel().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
						<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>"><%=vObjAlphaTab.getDescription().trim()%></option>
						<%}else{%>
						<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>"><%=vObjAlphaTab.getDescription().trim()%></option>
					<%}}%>
					</select>
				</td>
			</tr>
			<tr>
			<td id="tdID" nowrap><message:message code="TransactionGroup"/></td>
				<td id="tdID">
					<input class=" x-form-text x-form-field" type="text"  name="transactionCodeGroup" style="width:180px;text-transform: uppercase;"
				maxlength="10" id="txtTransactionCodeGroup" value="<%=vObjMain.getTransactionCodeGroup()%>"
				onblur="fnEnterAlphaNumber(event, this);fnClearTransactionCodeGroup();" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" />
				<img src="resources/themes/images/nav_screen_23.png"  class="magimg" onclick="fnTransCodeGrp('txtTransactionCodeGroup', 'txtTransCodeGroupDesc', 'txtCountry', 'txtLeBook','', '<message:message code='TransactionGroup' />')" />
				
				</td>
				<td id="tdID" nowrap><message:message code="description"/></td>
				<td id="tdID"> 
				<input class=" x-form-text x-form-field" type="text" style="width:375px;" 
				value="<%=vObjMain.getTransactionCodeGroupDesc()%>"  readonly="readonly"
				 name="transactionCodeGroupDesc" id="txtTransCodeGroupDesc" maxlength=45> 
				</td>
			</tr>
			<tr>
				<td id="tdID" nowrap><message:message code="currency"/></td>
				<td id="tdID"> 
				<input class=" x-form-text x-form-field" type="text" style="width:180px;text-transform: uppercase;" value="<%=vObjMain.getCurrency()%>"
					 name="currency" id="txtCurrency" maxlength="3" onblur="fnEnterOnlyAlpha(event, this);" onkeyup="return fnEnterOnlyAlpha(event,this);" onkeypress="return fnEnterOnlyAlpha(event,this);">
				<img src="images/nav_screen_23.png"  class="magimg"   onclick="fnCurrency('txtCurrency', '','<message:message code='currency'/>')"/>
				</td>
			<td id="tdID" nowrap><message:message code="includeCount"/></td>
				<td id="tdID">
				<select  name="includeCount" id="lstIncludeCount" style="width:384px;" class='chosen-select'>
					<option name="includeCount" value="-1"><message:message code="select"/></option>
					<option <% if("Y".equalsIgnoreCase(vObjMain.getIncludeCount())){%> selected<% }%> value="Y">Yes</option>
	       	  	<option <% if("N".equalsIgnoreCase(vObjMain.getIncludeCount())){ %> selected <% }%> value="N">No</option>
				</select>
		</td>
			</tr>
			<tr>
			<td id="tdID" nowrap><message:message code="tcAttribute1"/></td>
				  <td id="tdID">
				    <select style="width:189px;" id="lstTcAttribute1" name="tcAttribute1" class='chosen-select'>
				    <option value="-1"><message:message code="select"/></option>
						<% for (Ctr = 0; Ctr < arrListAttribute1.size(); Ctr++){
						vObjAlphaTab = (AlphaSubTabVb) arrListAttribute1.get(Ctr);
						if (vObjMain.getTcAttribute1().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
						<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>"><%=vObjAlphaTab.getDescription().trim()%></option>
						<%}else{%>
						<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>"><%=vObjAlphaTab.getDescription().trim()%></option>
					<%}}%>
					</select>
				</td>
				<td id="tdID" nowrap><message:message code="tcAttribute2"/></td>
				  <td id="tdID">
				    <select style="width:384px;" id="lstTcAttribute2" name="tcAttribute2" class='chosen-select'>
				    <option value="-1"><message:message code="select"/></option>
						<% for (Ctr = 0; Ctr < arrListAttribute2.size(); Ctr++){
						vObjAlphaTab = (AlphaSubTabVb) arrListAttribute2.get(Ctr);
						if (vObjMain.getTcAttribute2().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
						<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>"><%=vObjAlphaTab.getDescription().trim()%></option>
						<%}else{%>
						<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>"><%=vObjAlphaTab.getDescription().trim()%></option>
					<%}}%>
					</select>
				</td>
			</tr>
			<tr>
			<td id="tdID" nowrap><message:message code="tcAttribute3"/></td>
			  <td id="tdID">
			    <select style="width:189px;" id="lstTcAttribute3" name="tcAttribute3" class='chosen-select'>
			    <option value="-1"><message:message code="select"/></option>
					<% for (Ctr = 0; Ctr < arrListAttribute3.size(); Ctr++){
					vObjAlphaTab = (AlphaSubTabVb) arrListAttribute3.get(Ctr);
					if (vObjMain.getTcAttribute3().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
					<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>"><%=vObjAlphaTab.getDescription().trim()%></option>
					<%}else{%>
					<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>"><%=vObjAlphaTab.getDescription().trim()%></option>
				<%}}%>
				</select>
			</td>
			</tr>
			 </tbody>
	  </table>
	  <table width="80%" cellspacing="1" cellpadding="0" border="0" id="tableID">
		<tbody>
		  <tr> 
             <th class="centerheading" style="font-weight: bold;color: black" nowrap><message:message code="FixedUnitCost" /></th>
             <th class="centerheading" style="font-weight: bold;color: black" nowrap><message:message code="DynamicUnitCost" /></th>
             <th class="centerheading" style="font-weight: bold;color: black" nowrap><message:message code="Cost1" /></th>
             <th class="centerheading" style="font-weight: bold;color: black" nowrap><message:message code="Cost2" /></th>
           </tr>
			<tr> 
               <td id="tdID">
				    <input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="fixedUnitCost" style="width: 250px; text-align: right;" 
			maxlength="14" id="txtFixedUnitCost" value="<%=vObjMain.getFixedUnitCost()%>" onfocus="replaceingComma(event);"
			onKeyPress="return blockNonNumbers(this, event, true, false);" onBlur="extractNumber(this,11,2,false);fnAddComma(this, 2);" onKeyUp="extractNumber(this,11,2,false);addZeroDecimal(this)" />
				 </td>
				  <td  id="tdID" >
				    <input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="dynamicUnitCost" style="width: 250px; text-align: right;" 
			maxlength="14" id="txtDynamicUnitCost" value="<%=vObjMain.getDynamicUnitCost()%>" onfocus="replaceingComma(event);"
		    onKeyPress="return blockNonNumbers(this, event, true, false);" onBlur="extractNumber(this,11,2,false);fnAddComma(this, 2);" onKeyUp="extractNumber(this,11,2,false);addZeroDecimal(this)" />
				 </td>
				  <td  id="tdID" >
				     <input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="cost1" style="width: 250px; text-align: right;" 
			maxlength="14" id="txtCost1" value="<%=vObjMain.getCost1()%>" onfocus="replaceingComma(event);"
			onKeyPress="return blockNonNumbers(this, event, true, false);" onBlur="extractNumber(this,11,2,false);fnAddComma(this, 2);" onKeyUp="extractNumber(this,11,2,false);addZeroDecimal(this)" />
				 </td>
				  <td  id="tdID" >
				     <input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="cost2" style="width: 250px; text-align: right;" 
			maxlength="14" id="txtCost2" value="<%=vObjMain.getCost2()%>" onfocus="replaceingComma(event);"
			onKeyPress="return blockNonNumbers(this, event, true, false);" onBlur="extractNumber(this,11,2,false);fnAddComma(this, 2);" onKeyUp="extractNumber(this,11,2,false);addZeroDecimal(this)" />
				 </td>
             </tr>
        <tr>
          <td colspan="4" id="tdID" style="padding-bottom: 5px"><label style="font-size:12px;padding-bottom: 8px;color: #29ABE1 !important"><message:message code="groupUnitCost" /></label></td>
		</tr>
             
            <tr> 
                 <th class="centerheading" style="font-weight: bold;color: black" nowrap><message:message code="FixedUnitCost" /></th>
	             <th class="centerheading" style="font-weight: bold;color: black" nowrap><message:message code="DynamicUnitCost" /></th>
                 <th class="centerheading" style="font-weight: bold;color: black" nowrap><message:message code="Cost1" /></th>
	             <th class="centerheading" style="font-weight: bold;color: black" nowrap><message:message code="Cost2" /></th>
               </tr>
			  <tr> 
                  <td id="tdID"  >
				    <input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="groupFixedUnitCost" style="width: 250px; text-align: right;" 
			maxlength="14" id="txtGuFixedUnitCost" value="<%=vObjMain.getGroupFixedUnitCost()%>" onfocus="replaceingComma(event);"
			onKeyPress="return blockNonNumbers(this, event, true, false);" readonly="readonly" onBlur="extractNumber(this,11,2,false);fnAddComma(this, 2);" onKeyUp="extractNumber(this,11,2,false);" />
				 </td>
				  <td  id="tdID" >
				    <input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="groupDynamicUnitCost" style="width: 250px; text-align: right;" 
			maxlength="14" id="txtGuDynamicUnitCost" value="<%=vObjMain.getGroupDynamicUnitCost()%>" onfocus="replaceingComma(event);"
		    onKeyPress="return blockNonNumbers(this, event, true, false);" readonly="readonly" onBlur="extractNumber(this,11,2,false);fnAddComma(this, 2);" onKeyUp="extractNumber(this,11,2,false);" />
				 </td>
				  <td  id="tdID" >
				     <input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="groupCost1" style="width: 250px; text-align: right;" 
			maxlength="14" id="txtGuCost1" value="<%=vObjMain.getGroupCost1()%>" onfocus="replaceingComma(event);"
			onKeyPress="return blockNonNumbers(this, event, true, false);"  readonly="readonly" onBlur="extractNumber(this,11,2,false);fnAddComma(this, 2);" onKeyUp="extractNumber(this,11,2,false);" />
				 </td>
				  <td  id="tdID" >
				     <input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="groupCost2" style="width: 250px; text-align: right;" 
			maxlength="14" id="txtGuCost2" value="<%=vObjMain.getGroupCost2()%>" onfocus="replaceingComma(event);"
			onKeyPress="return blockNonNumbers(this, event, true, false);" readonly="readonly" onBlur="extractNumber(this,11,2,false);fnAddComma(this, 2);" onKeyUp="extractNumber(this,11,2,false);" />
				 </td>
             </tr>
	  </tbody>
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
				var limit = document.frmTransactionCode.elements.length;
				for (i=0;i<limit;i++) {
					document.frmTransactionCode.elements[i].disabled = true;
				}
			</script>
	<%}}%>

<% if(!"Clear".equalsIgnoreCase(actionType) && !"Add".equalsIgnoreCase(actionType)){%>
	<script type="text/javascript">
		disableKeyFields(true);
	</script>
	<%}%>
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
			<span class="wowwindow-title"><message:message code='review'/> <message:message code='review'/></span>
		</div>
		<div class="slidingDivreview" style="display: block;background-color:#000;height:500px;width:560px;">
		</div>
	</div>
	<div id="fadecontentreview" class="black_overlaycontentreview"></div>
	<div id="lightcontent" class="white_overlaycontent" >
		<div class="wowwindow-controlbar">
			<div onclick="lightclose();" title="<message:message code="clickToClose"/>" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
			<div id="show_hide" title="<message:message code="clickToMinimize"/>" style="margin-top:5px;cursor:pointer;" class="x-tool x-tool-toggle "></div>
			<span class="wowwindow-title"><message:message code='query'/></span>
		</div>
		<div class="slidingDiv" style="display: block;background-color:#000;height:500px;width:800px !important;">
		</div>
	</div>
	<div id="fadecontent" class="black_overlaycontent"></div>

<%if (queryPopupLength>2) { %>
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
<style>
.centerheading {
	   background-color:#CCC; 
	   text-align: center;
	   height: 20px;
}
.expand{
	border:none !important;
}
</style>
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