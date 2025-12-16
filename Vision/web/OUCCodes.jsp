<%@page import="com.vision.util.ValidationUtil"%>
<%@include file="taglib_includes.jsp" %>
<%@include file="MagnifierFunction.jsp"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@page import="com.vision.wb.OucCodesWb"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.vb.OucCodesVb"%>
<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<script type="text/javascript" src="js/StringUtils.js"></script>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<%	/* JSP Variables Initialisation */
  	String actionType = "Clear";
  	String strMakerName       = "";
  	String strResult = "";
  	String strSeverity = "S";
  	int Ctr =0;
	String strVerifierName    = "";
	ExceptionCode exceptionCode = null;
	OucCodesVb oucCodesVb = null;
	NumSubTabVb vObjNumTab   = null;
	AlphaSubTabVb vObjAlphaTab = null;
	ArrayList statusArrayC = null;
	ArrayList recordIArrayC = null;
	ArrayList oucTypeAc = null;
	ArrayList<AlphaSubTabVb> dropContractIdAc = new ArrayList();
	ArrayList attributeLevelAC = null;	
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
			oucTypeAc = (ArrayList) list.get(2);
			attributeLevelAC = (ArrayList) list.get(3);
		}		
	}
	AlphaSubTabVb alphaSubTabVb = new AlphaSubTabVb();
	alphaSubTabVb.setDescription("Yes");
	alphaSubTabVb.setAlphaSubTab("Y");
	dropContractIdAc.add(alphaSubTabVb);
	alphaSubTabVb = new AlphaSubTabVb();
	alphaSubTabVb.setDescription("No");
	alphaSubTabVb.setAlphaSubTab("N");
	dropContractIdAc.add(alphaSubTabVb);
	if("Clear".equalsIgnoreCase(actionType)){
		oucCodesVb = new OucCodesVb();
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
		oucCodesVb = (OucCodesVb)exceptionCode.getOtherInfo();
		actionType = exceptionCode.getActionType();
	}
	if(request.getAttribute("QueryResults") != null){
		List queryList = (ArrayList)request.getAttribute("QueryResults");
		actionType = (String)queryList.get(0);
		exceptionCode = (ExceptionCode)queryList.get(1);
		oucCodesVb = (OucCodesVb)exceptionCode.getOtherInfo();
		if(exceptionCode.getErrorCode()==16){
			strSeverity = "F";
			strResult = exceptionCode.getErrorMsg();
		}
	}
	String popup  ="";
	%>
<script type="text/javascript" src="js/jquery.dataTables.js"></script>
<script>
var dbStatus = '<%=oucCodesVb.getDbStatus()%>';
screenVerificationReqd = '<%=oucCodesVb.isVerificationRequired()%>';
actionType = '<%=actionType%>';
actionSeverity = 'S';
recordMaker = '<%=oucCodesVb.getMaker()%>';
recordIndicator = '<%=oucCodesVb.getRecordIndicator()%>';
actionSeverity = '<%=strSeverity%>';
function fnUpdateRestrication(){
	if(updateRestriction == "Y"){
		if(stringHasValue(updateRestCountry)){
			document.frmOucCodes.txtCountry.value = updateRestCountry;
			document.frmOucCodes.txtCountry.disabled = true;
			$("#imgCountry").removeAttr('onclick');
			$("#imgCountry").css('cursor','default');
		}
		if(stringHasValue(updateRestLeBook)){
			document.frmOucCodes.txtLeBook.value = updateRestLeBook;
			document.frmOucCodes.txtLeBook.disabled = true;
			$("#imgLeBook").removeAttr('onclick');
			$("#imgLeBook").css('cursor','default');
		}
		if(stringHasValue(updateRestOucAttribute)){
			document.frmOucCodes.txtVisionOUC.value = updateRestOucAttribute;
			document.frmOucCodes.txtVisionOUC.disabled = true;
			$("#imgtxtVisionOuc").removeAttr('onclick');
			$("#imgtxtVisionOuc").css('cursor','default');
		}
		
	}
}
function disableKeyFields(disableValue){
	document.frmOucCodes.txtVisionOUC.disabled = disableValue;
	document.frmOucCodes.lstRecordIndicator.disabled = disableValue;
	$('#lstRecordIndicator').trigger("liszt:updated");
}
function fnClear(){
	fnSubmitForm("clearOucCodes.html","frmOucCodes");
}
function fnCopy(){
	document.getElementById('idPreviousActionType').value = 'Copy';
	if(document.getElementById("divMakerVerifier1")){
		document.getElementById("divMakerVerifier1").style.display='none';
	}
	fnSetProfile('<%=oucCodesVb.getRecordIndicator() == -1 ? 0 : oucCodesVb.getRecordIndicator()%>','Copy','<%=oucCodesVb.isVerificationRequired()%>','<%=oucCodesVb.getMaker()%>',currentMaker, pAdd, pModify, pDelete, pInquiry, pVerification, actionSeverity);	
	disableKeyFields(false);
	fnUpdateRestrication();
}
var ajx_req1;
function fnQuery(){
	document.getElementById('lightcontentreview').style.display='none';
	document.getElementById('fadecontentreview').style.display='none';
	document.getElementById('lightcontentReviewLabel').style.display='none';
	document.getElementById('fadecontentReviewLabel').style.display='none';
	document.getElementById('lightcontentSelection').style.display='none';
	document.getElementById('fadecontentSelection').style.display='none';
	<%if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length()>0){%>
		sessionStorage.removeItem("popup");
		disableKeyFields(false);
		fnSubmitForm("queryOucCodes.html","frmOucCodes");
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
		queryString = $("#frmOucCodes").serialize();
	    if(ajx_req1){
		  	ajx_req1.abort();
	   	}
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'queryPopupOucCodes.html?'+queryString,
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
	var visionOuc = '';
	if(document.getElementById('txtVisionOUC')){
		visionOuc=document.getElementById('txtVisionOUC').value;
	}
	var queryString='';
	queryString=queryString+'&visionOuc='+visionOuc;
	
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
 	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'reviewOucCodes.html?'+queryString,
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
$('#txtVisionOUC').val($('#txtVisionOUC').val().toUpperCase());
	if(!stringHasValue(document.getElementById('txtCountry').value)){
		showAlert("<message:message code='country' javaScriptEscape='true' />", "<message:message code='alertCountry' javaScriptEscape='true' />", "error", 'txtCountry');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtLeBook').value)){
		$.msgBox({
			title:"<message:message code='leBook' javaScriptEscape='true' />",
		    content:"<message:message code='alertlebook' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('txtLeBook').focus(); }
		});
		return false;
	}
	if(!stringHasValue(document.getElementById('txtVisionOUC').value)){
		showAlert("<message:message code='visionOUC' javaScriptEscape='true' />", "<message:message code='alertVisionOUC' javaScriptEscape='true' />", "error", 'txtVisionOUC');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtOucShortDesc').value)){
		showAlert("<message:message code='oucShortDescription' javaScriptEscape='true' />", "<message:message code='alertPleaseentervalueforOUCShortDesc' javaScriptEscape='true' />", "error", 'txtOucShortDesc');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtOucDescription').value)){
		showAlert("<message:message code='oucDescription' javaScriptEscape='true' />", "<message:message code='alertPleaseentervalueforOUCDescription' javaScriptEscape='true' />", "error", 'txtOucDescription');
		return false;
	}
	if (document.getElementById('lstOucType').value =='-1'){
		showAlert("<message:message code='oucType' javaScriptEscape='true' />", "<message:message code='alertPleaseSelectValueforOUCType' javaScriptEscape='true' />", "error", 'lstOucType');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtLegalVehicle').value)){
		showAlert("<message:message code='legalVehicle' javaScriptEscape='true' />", "<message:message code='alertPleaseEnterValueForLegalVehicle' javaScriptEscape='true' />", "error", 'txtLegalVehicle');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtRegulatoryVehicle').value)){
		showAlert("<message:message code='regulatoryVehicle' javaScriptEscape='true' />", "<message:message code='alertRegulatoryVehicle' javaScriptEscape='true' />", "error", 'txtRegulatoryVehicle');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtMisCountry').value)){
		showAlert("<message:message code='misCountry' javaScriptEscape='true' />", "<message:message code='alertPleaseEnterValueforMISCountry' javaScriptEscape='true' />", "error", 'txtMisCountry');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtMisLebook').value)){
		showAlert("<message:message code='misLEBook' javaScriptEscape='true' />", "<message:message code='alertPleaseEnterValueforMISLEBook' javaScriptEscape='true' />", "error", 'txtMisLebook');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtBusinessGroup').value)){
		showAlert("<message:message code='businessGroup' javaScriptEscape='true' />", "<message:message code='alertBusinessGroup' javaScriptEscape='true' />", "error", 'txtBusinessGroup');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtRegionProvince').value)){
		showAlert("<message:message code='regionProvince' javaScriptEscape='true' />", "<message:message code='alertPleaseEnterValueforRegionProvince' javaScriptEscape='true' />", "error", 'txtRegionProvince');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtCustomerSegment').value)){
		showAlert("<message:message code='customerSegment' javaScriptEscape='true' />", "<message:message code='alertPleaseEnterValueforCustomerSegment' javaScriptEscape='true' />", "error", 'txtCustomerSegment');
		return false;
	}
	if(document.getElementById('lstConfidentiality').value =='-1'){
		showAlert("<message:message code='confidentiality' javaScriptEscape='true' />", "<message:message code='alertPleaseSelectValueforConfidentiality' javaScriptEscape='true' />", "error", 'lstConfidentiality');
		return false;
	}
	if(document.getElementById('lstDropContractId').value =='-1'){
		showAlert("<message:message code='dropContractId' javaScriptEscape='true' />", "<message:message code='alertPleaseSelectValueforDropContractId' javaScriptEscape='true' />", "error", 'lstDropContractId');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtOucLevel1').value)){
		showAlert("<message:message code='level' javaScriptEscape='true' /> 1", "<message:message code='alertOucLevel1' javaScriptEscape='true' />", "error", 'txtOucLevel1');
		return false;
	}
	if(document.getElementById('lstOucStatus').value =='-1'){
		document.getElementById('lstOucStatus').value = '0';
		$('#lstOucStatus').trigger("liszt:updated");
	}
	return true;
}
function fnAdd(){
	if(fnValidate()){
		if(document.getElementById('lstOucStatus').value != 0){
			$.msgBox({
			    title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertAdditionofonlyactiverecordisallowed' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstOucStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstOucStatus').focus(); }
			});
			return;
		}
		fnSubmitForm("addOucCodes.html","frmOucCodes");
	}
}
function fnModify(){
	if(fnValidate()){
		if(dbStatus == 9 && document.getElementById('lstOucStatus').value == 9){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertCannotmodifyadeletedrecord' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstOucStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstOucStatus').focus(); }
			});			
			return false;
		}
		if(document.getElementById('lstRecordIndicator').value == 3){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertDeletePendingrecordscannotbemodified' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstOucStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstOucStatus').focus(); }
			});
			return false;
		}
		if(document.getElementById('lstOucStatus').value == 9){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertDeleteStatuscannotbesetthroughModifyoption' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstOucStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstOucStatus').focus(); }
			});
			return false;
		}
		if ((!(dbStatus == 0)) && (!(document.getElementById('lstOucStatus').value == 0))){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertModifyallowedonlyforActiveRecord' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstOucStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstOucStatus').focus(); }
			});
			return false;
		}
		if(document.getElementById('lstRecordIndicator').selectedItem && document.getElementById('lstRecordIndicator').value == 2 
				&& document.getElementById('lstOucStatus').selectedItem && (document.getElementById('lstOucStatus').value == 1 
						|| document.getElementById('lstOucStatus').value == 9 || document.getElementById('lstOucStatus').value == 2)){
			document.getElementById('lstOucStatus').focus();
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertOnlyactiverecordisallowedforAddPending' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstOucStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstOucStatus').focus(); }
			});
			return false;
		}
		if(document.getElementById('lstRecordIndicator').value == 2 && document.getElementById('lstOucStatus').value !=0){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertOnlyactiverecordisallowedforAddPending' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstOucStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstOucStatus').focus(); }
			});
			return false;
		}
		if(document.getElementById('lstRecordIndicator').selectedItem && document.getElementById('lstRecordIndicator').value == -1 
				&& document.getElementById('lstOucStatus').value != 0){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertAdditionofonlyactiverecordisallowed' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstOucStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstOucStatus').focus(); }
			});
			return false;
		}
		fnSubmitForm("modifyOucCodes.html","frmOucCodes");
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
		fnSubmitForm("deleteOucCodes.html","frmOucCodes");
	}
}
function fnApprove(){
	if(fnValidate()){
		fnSubmitForm("approveOucCodes.html","frmOucCodes");
	}
}
function fnReject(){
	if(fnValidate()){
		fnSubmitForm("rejectOucCodes.html","frmOucCodes");
	}
}

function fnSubmitVT(){
	sessionStorage.removeItem("popup");
	var output=document.getElementById('lightcontent').innerHTML;
	sessionStorage.setItem("popup",output);
	fnSubmitForm("queryOucCodes.html","frmOucCodes");
}
function fnClearOucLevels(){
	if(!stringHasValue(document.getElementById('txtOucLevel1').value)){
		document.getElementById('txtOucLevel2').value = ""; 
		document.getElementById('txtOucLevel3').value = "";
		document.getElementById('txtOucLevel4').value = "";
		document.getElementById('txtOucLevel5').value = "";
		document.getElementById('txtOucLevel1Desc').value = "";
		document.getElementById('txtOucLevel2Desc').value = "";
		document.getElementById('txtOucLevel3Desc').value = "";
		document.getElementById('txtOucLevel4Desc').value = "";
		document.getElementById('txtOucLevel5Desc').value = "";
	}
}
function fnClearOucAttribute(){
	if(!stringHasValue(document.frmOucCodes.txtOucAttribute1.value) && stringHasValue(document.frmOucCodes.txtOucAttribute1Desc.value)){
		document.frmOucCodes.txtOucAttribute1Desc.value = "";
	}else if(!stringHasValue(document.frmOucCodes.txtOucAttribute2.value) && stringHasValue(document.frmOucCodes.txtOucAttribute2Desc.value)){
		document.frmOucCodes.txtOucAttribute2Desc.value = "";
	}else if(!stringHasValue(document.frmOucCodes.txtOucAttribute3.value) && stringHasValue(document.frmOucCodes.txtOucAttribute3Desc.value)){
		document.frmOucCodes.txtOucAttribute3Desc.value = "";
	}else if(!stringHasValue(document.frmOucCodes.txtOucAttribute4.value) && stringHasValue(document.frmOucCodes.txtOucAttribute4Desc.value)){
		document.frmOucCodes.txtOucAttribute4Desc.value = "";
	}else if(!stringHasValue(document.frmOucCodes.txtOucAttribute5.value) && stringHasValue(document.frmOucCodes.txtOucAttribute5Desc.value)){
		document.frmOucCodes.txtOucAttribute5Desc.value = "";
	}
}
function fnOucCodeLinkLevel(level){
	var queryString='';
	var attributeVal = '';
	var nextlevel=parseInt(level)+1;
	var oucCurrentLevel = document.getElementById('txtOucLevel'+level+'').value;
	var oucCurrentLevelDesc = document.getElementById('txtOucLevel'+level+'Desc').value;
	var oucNextLevel = document.getElementById('txtOucLevel'+nextlevel+'').value;
	var oucNextLevelDesc = document.getElementById('txtOucLevel'+nextlevel+'Desc').value;
	queryString=queryString+'level='+level;
	queryString=queryString+'&oucCurrentLevel='+oucCurrentLevel;
	queryString=queryString+'&oucCurrentLevelDesc='+oucCurrentLevelDesc;
	queryString=queryString+'&oucNextLevel='+oucNextLevel;
	queryString=queryString+'&oucNextLevelDesc='+oucNextLevelDesc;
	document.getElementById('lightcontentSelection').style.display='none';
	document.getElementById('fadecontentreview').style.display='none';
	document.getElementById('lightcontentreview').style.display='none';
	document.getElementById('lightcontent').style.display='none';
	document.getElementById('fadecontent').style.display='none';
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'oucLevelAddMod.html?'+queryString,
	    type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	    beforeSend: function (){
           		showProgressBar();
           		document.getElementById('lightcontentReviewLabel').style.display='none';
				document.getElementById('fadecontentReviewLabel').style.display='none';
        }, complete: function (){
	          	hideProgressBar();
	        	document.getElementById('lightcontentReviewLabel').style.display='block';
				document.getElementById('fadecontentReviewLabel').style.display='block';
				var w=$('#center').parent().width();
				var aw=(w-540)/2;
				$('#lightcontentSelection').css('width','540px');
				$('.white_overlaycontentreviewselection').css('left',aw);
				$('.white_overlaycontentreviewselection').css('right',aw);
				$('.white_overlaycontentreviewselection').css('top','');
				$('.white_overlaycontentreviewselection').removeClass("top");
				$('body').append('<div id="commonOverlay"></div>');		
        },
	     success: function(output) {
	     if(output!="" && output!="0"){
	    	  $('.slidingDivReviewLabel').html(output);
	        }
	    }
	 });
}
function fnClearLegalVehicle(){
	if(!stringHasValue(document.getElementById('txtLegalVehicle').value)){
		document.getElementById('txtLegalVehicleDesc').value = ''; 
	} 	
}
function fnClearRegVehicle(){
	if(!stringHasValue(document.getElementById('txtRegulatoryVehicle').value)){
		document.getElementById('txtRegulatoryVehicleDesc').value = ''; 
	} 	
}
function fnClearMisCountry(){
	if(!stringHasValue(document.getElementById('txtMisCountry').value) || !stringHasValue(document.getElementById('txtMisLebook').value)){
		document.getElementById('txtMisCountry').value = '';
		document.getElementById('txtMisLebook').value = '';
		document.getElementById('txtMisLebookDesc').value = ''; 
	} 	
}
function fnClearOUCProduct(){
	if(!stringHasValue(document.getElementById('txtProductOuc').value)){
		document.getElementById('txtProductOucDesc').value = ''; 
	}
}
function fnBusinessGroup(){
	if(!stringHasValue(document.getElementById('txtBusinessGroup').value)){
		document.getElementById('txtBusinessGroupDesc').value = ''; 
	}
}
function fnClearRegProvince(){
	if(!stringHasValue(document.getElementById('txtRegionProvince').value)){
		document.getElementById('txtRegionProvinceDesc').value = ''; 
	}
}
function fnClearCusSegment(){
	if(!stringHasValue(document.getElementById('txtCustomerSegment').value)){
		document.getElementById('txtCustomerSegmentDesc').value = ''; 
	}
}
function fnClearGroupCustomerId(){
	if(!stringHasValue(document.getElementById('txtGroupCustomerId').value)){
		document.getElementById('txtGroupCustomerIdDesc').value = ''; 
	}
}
function fnClearMISLeBookDesc(){
	if(!stringHasValue(document.getElementById('txtMisLebook').value)){
		document.getElementById('txtMisLebookDesc').value = ''; 
	}
}

function fnOucAttribtueAddMod(level){

	var queryString='';
	var attributeVal = '';
	 if(level == 01 || level == 02 || level == 03 || level == 04 || level == 05){
		 attributeVal = document.getElementById('txtOucLevel'+level).value;
	 }else if(level == 06){
		 attributeVal = document.getElementById('txtOucAttribute1').value;
	 }else if(level == 07){
		 attributeVal = document.getElementById('txtOucAttribute2').value;
	 }else if(level == 08){
		 attributeVal = document.getElementById('txtOucAttribute3').value;
	 }else if(level == 09){
		 attributeVal = document.getElementById('txtOucAttribute4').value;
	 }else if(level == 10){
		 attributeVal = document.getElementById('txtOucAttribute5').value;
	 }else if(level == 11){
		 attributeVal = document.getElementById('txtRegionProvince').value;
	 }else if(level == 12){
	 	attributeVal = document.getElementById('txtCustomerSegment').value;
	 }
	 else if(level == 13){
	 	attributeVal = document.getElementById('txtBusinessGroup').value;
	 }
	 queryString=queryString+'oucAttribute='+attributeVal;
	 queryString=queryString+'&oucAttributeLevel='+level;
	 document.getElementById('lightcontentreview').style.display='none';
	 document.getElementById('lightcontentReviewLabel').style.display='none';
	 document.getElementById('fadecontentReviewLabel').style.display='none';
	
	   if(ajx_req1){
	    ajx_req1.abort();
	   }
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'oucCodesAddMod.html?'+queryString,
		    type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		    beforeSend: function (){
		 	  		document.getElementById('lightcontentSelection').style.display='none';
					document.getElementById('fadecontentSelection').style.display='none';	
	           		showProgressBar();
	        }, complete: function (){
		          	hideProgressBar();
	        		document.getElementById('lightcontentSelection').style.display='block';
					document.getElementById('fadecontentSelection').style.display='block';
					var w=$('#center').parent().width();
					var aw=(w-520)/2;
					$('#lightcontentSelection').css('width','520px');
					$('.white_overlaycontentreviewselection').css('left',aw);
					$('.white_overlaycontentreviewselection').css('right',aw);
					$('.white_overlaycontentreviewselection').css('top','');
					$('.white_overlaycontentreviewselection').removeClass("top");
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
		 			$('body').append('<div id="commonOverlay"></div>');
        	},success: function(output) {
	     			if(output!="" && output!="0"){
	     				 $('#lightcontentSelection').html(output);
	       			 }
	   		 }
	 });
}
function fnOuctLevels(txtOucLevel1, level,title){
	if($('#commonOverlay')){
		$('#commonOverlay').remove();
	}
	if($('#uniqueOverlay')){
		$('#uniqueOverlay').remove();
	}
	var strProdLevel1 = document.getElementById('txtOucLevel1').value;
	var query="";
	var queryString ="";
	if(level == 1){
		query = "SELECT L1.ouc_level_01, pa.Ouc_Att_Description as level1Desc, L1.ouc_level_02,(SELECT OUC_ATT_DESCRIPTION FROM OUC_ATTRIBUTES_PEND TPend WHERE  TPend.OUC_ATTRIBUTE=L1.OUC_LEVEL_02 UNION SELECT OUC_ATT_DESCRIPTION FROM OUC_ATTRIBUTES TAppr WHERE  OUC_ATTRIBUTE=L1.OUC_LEVEL_02 AND NOT EXISTS (SELECT * FROM OUC_ATTRIBUTES_PEND TPend WHERE  TPend.OUC_ATTRIBUTE=TAppr.OUC_ATTRIBUTE)) as level2Desc, l2.ouc_level_03,(SELECT OUC_ATT_DESCRIPTION FROM OUC_ATTRIBUTES_PEND TPend WHERE  TPend.OUC_ATTRIBUTE=L2.OUC_LEVEL_03 UNION SELECT OUC_ATT_DESCRIPTION FROM OUC_ATTRIBUTES TAppr WHERE  OUC_ATTRIBUTE=L2.OUC_LEVEL_03 AND NOT EXISTS (SELECT * FROM OUC_ATTRIBUTES_PEND TPend WHERE  TPend.OUC_ATTRIBUTE=TAppr.OUC_ATTRIBUTE)) as level3Desc, l3.ouc_level_04,(SELECT OUC_ATT_DESCRIPTION FROM OUC_ATTRIBUTES_PEND TPend WHERE  TPend.OUC_ATTRIBUTE=L3.OUC_LEVEL_04 UNION SELECT OUC_ATT_DESCRIPTION FROM OUC_ATTRIBUTES TAppr WHERE  OUC_ATTRIBUTE=L3.OUC_LEVEL_04 AND NOT EXISTS (SELECT * FROM OUC_ATTRIBUTES_PEND TPend WHERE  TPend.OUC_ATTRIBUTE=TAppr.OUC_ATTRIBUTE)) as level4Desc, l4.ouc_level_05,(SELECT OUC_ATT_DESCRIPTION FROM OUC_ATTRIBUTES_PEND TPend WHERE  TPend.OUC_ATTRIBUTE=L4.OUC_LEVEL_05 UNION SELECT OUC_ATT_DESCRIPTION FROM OUC_ATTRIBUTES TAppr WHERE  OUC_ATTRIBUTE=L4.OUC_LEVEL_05 AND NOT EXISTS (SELECT * FROM OUC_ATTRIBUTES_PEND TPend WHERE TPend.OUC_ATTRIBUTE=TAppr.OUC_ATTRIBUTE)) as level5Desc ,Ouc_att_Description FROM (SELECT * FROM OUC_LEVEL_01_PEND UNION SELECT * FROM OUC_LEVEL_01 T1 WHERE NOT EXISTS (SELECT 'x' FROM OUC_LEVEL_01_PEND WHERE OUC_LEVEL_01 = T1.OUC_LEVEL_01)) L1 JOIN (SELECT * FROM OUC_LEVEL_02_PEND UNION SELECT * FROM OUC_LEVEL_02 T1 WHERE NOT EXISTS (SELECT 'x' FROM OUC_LEVEL_02_PEND WHERE OUC_LEVEL_02 = T1.OUC_LEVEL_02)) L2 ON L1.OUC_LEVEL_02 =  L2.OUC_LEVEL_02 JOIN (SELECT * FROM OUC_LEVEL_03_PEND UNION SELECT * FROM OUC_LEVEL_03 T1 WHERE NOT EXISTS (SELECT 'x' FROM OUC_LEVEL_03_PEND WHERE OUC_LEVEL_03 = T1.OUC_LEVEL_03)) L3 ON L2.OUC_LEVEL_03 =  L3.OUC_LEVEL_03 JOIN (SELECT * FROM OUC_LEVEL_04_PEND UNION SELECT * FROM OUC_LEVEL_04 T1 WHERE NOT EXISTS (SELECT 'x' FROM OUC_LEVEL_04_PEND WHERE OUC_LEVEL_04 = T1.OUC_LEVEL_04)) L4 ON L3.OUC_LEVEL_04 =  L4.OUC_LEVEL_04 JOIN (SELECT * FROM OUC_ATTRIBUTES_PEND UNION SELECT * FROM OUC_ATTRIBUTES TAppr WHERE  NOT EXISTS (SELECT 'X' FROM OUC_ATTRIBUTES_PEND TPend WHERE  TPend.OUC_ATTRIBUTE=TAppr.OUC_ATTRIBUTE)) PA on OUC_ATTRIBUTE=L1.OUC_LEVEL_01";
	}
	if(stringHasValue(strProdLevel1) && level==1){
		query =  query+" And OUC_ATTRIBUTE LIKE ___"+strProdLevel1+"---!"  ;
	}
	if(level == 1){
		query = query + " ORDER BY OUC_LEVEL_01";
		queryString=queryString+'&header1=Level 1';
		queryString=queryString+'&header3=Description';
		queryString=queryString+'&numberOfCols=10';
	}
	document.getElementById('txtOucLevel2').value = "";
	document.getElementById('txtOucLevel3').value = "";
	document.getElementById('txtOucLevel4').value = "";
	document.getElementById('txtOucLevel5').value = "";
	document.getElementById('txtOucLevel2Desc').value = "";
	document.getElementById('txtOucLevel3Desc').value = "";
	document.getElementById('txtOucLevel4Desc').value = "";
	document.getElementById('txtOucLevel5Desc').value = "";				
	queryString=queryString+'&targetField1=txtOucLevel1';
	queryString=queryString+'&targetField2=txtOucLevel1Desc';
	queryString=queryString+'&targetField3=txtOucLevel2';
	queryString=queryString+'&targetField4=txtOucLevel2Desc';
	queryString=queryString+'&targetField5=txtOucLevel3';
	queryString=queryString+'&targetField6=txtOucLevel3Desc';
	queryString=queryString+'&targetField7=txtOucLevel4';
	queryString=queryString+'&targetField8=txtOucLevel4Desc';
	queryString=queryString+'&targetField9=txtOucLevel5';
	queryString=queryString+'&targetField10=txtOucLevel5Desc';
	queryString=queryString+'&makerName=OUC Levels';
	queryString=queryString+'&query='+query;
	     if(ajx_req1){
	 	  	ajx_req1.abort();
	    	}
	 	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'MagnifierWindowLevels.htm?'+queryString,
	 		type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	 	    beforeSend: function (){
		 	   document.getElementById('lightcontentReviewLabel').style.display='none';
		 	   document.getElementById('fadecontentReviewLabel').style.display='none';
		 	   document.getElementById('lightcontentreview').style.display='none';
			   document.getElementById('fadecontentreview').style.display='none';
           	   showProgressBar();
	        	$('body').append('<div id="commonOverlay"></div>');
           }, complete: function (){
	          	hideProgressBar();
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
$(document).ready(function() {
	var cenH=$('#center').parent().height();
	var mvH=65;

	<% if("Clear".equalsIgnoreCase(actionType)){%>
		var dataH=cenH +"px";
	<%}else{%>
		var dataH=cenH - mvH+"px";
		
	<%}%>
	$('#mainDiv').css('height',dataH);
	
	var tabs = new Ext.TabPanel({
        renderTo: 'tabs1',
        width:'100%',
        activeTab: 0,
        margin:'10 0 0 10',
        frame:true,
        defaults:{autoHeight: true},
        items:[
            {contentEl:'oucLevel', title: '<message:message code="oucLevels" />',id:'tab1'},
            {contentEl:'oucAttribute', title: '<message:message code="oucAttributes" />',id:'tab2'},
        ]
    });
});
function fnBlock(){
    $('body').append('<div id="uniqueOverlay"></div>'); 
}
</script>
<div id="mainDiv">
<form  action="post" name="frmOucCodes" id="frmOucCodes">
<input type="hidden" id="popup" name="popup"/>
<input type="hidden" id="idPreviousActionType" name="previousActionType"/>
<input type="hidden" name="dateCreation" value="<%=oucCodesVb.getDateCreation()%>"/>
<input type="hidden" name="dateLastModified" value="<%=oucCodesVb.getDateLastModified()%>"/>
<input type="hidden" name="maker" value="<%=oucCodesVb.getMaker()%>"/>
<input type="hidden" name="verifier" value="<%=oucCodesVb.getVerifier()%>"/>
<table border="0"  id="tableID"  width="100%" cellpadding="0" cellspacing="1">
<tbody>
	<tr>
		<td nowrap><message:message code="recordIndicator" /></td>
		<td >
	       <select class='chosen-select'  name="recordIndicator" id="lstRecordIndicator" style="width:383px;">
	       <option name="recordIndicator" value="-1"><message:message code="select" /></option>
	       <% for (Ctr = 0; Ctr < recordIArrayC.size(); Ctr++){
				vObjNumTab = (NumSubTabVb) recordIArrayC.get(Ctr);
				if (oucCodesVb.getRecordIndicator()== vObjNumTab.getNumSubTab()){%>
				<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
				<%}else{%>
				<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
				<%}}%>
				</select>
		</td>
	</tr>
	<tr>
		<td id="tdID" nowrap><message:message code="status" /></td>
		<td id="tdID" nowrap>
				<select class='chosen-select'  name="oucStatus" id="lstOucStatus" style="width:383px;">
				<option name="oucStatus" value="-1"><message:message code="select" /></option>
				<% for (Ctr = 0; Ctr < statusArrayC.size(); Ctr++){
					vObjNumTab = (NumSubTabVb) statusArrayC.get(Ctr);
					if (oucCodesVb.getOucStatus() == vObjNumTab.getNumSubTab()){%>
						<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
					<%}else{%>
						<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
					<%}}%>
				</select>
		</td>
	</tr>
	<tr>
		<td nowrap id="tdID"><message:message code="country" /></td>
		 <td id="tdID" nowrap>
			<input type="text" style="width: 375px;text-transform: uppercase" autocomplete="off" size="25" 
			onblur="fnEnterOnlyAlpha(event, this);" onkeyup="return fnEnterOnlyAlpha(event,this);" onkeypress="return fnEnterOnlyAlpha(event,this);"
			maxlength="2" value="<%=oucCodesVb.getCountry()%>" id="txtCountry" name="country" class=" x-form-text x-form-field">
			<img src="resources/themes/images/nav_screen_23.png" id="imgCountry" class="magimg" onclick="fnCountryLeBook('txtCountry', 'txtLeBook', '', '<message:message code='countryLEBook' />')" />

		</td>
		<td nowrap id="tdID"><message:message code="leBook" /></td>
		 <td id="tdID" nowrap>
			<input type="text" style="width: 375px;text-transform: uppercase" autocomplete="off" size="25" 
			onkeypress="return blockNonNumbers(this, event, false, false);" onKeyUp="blockNonNumbers(this, event, false, false);" 
			maxlength="2" value="<%=oucCodesVb.getLeBook()%>" id="txtLeBook" name="leBook" class=" x-form-text x-form-field">
			<img src="resources/themes/images/nav_screen_23.png" id="imgLeBook" class="magimg" onclick="fnCountryLeBook('txtCountry', 'txtLeBook', '', '<message:message code='countryLEBook' />')" />
		</td>
	</tr>
	<tr>	
		<td nowrap id="tdID"><message:message code="visionOUC" />&nbsp;<span style="color:red;">*</span></td>
		<td id="tdID" nowrap>
			<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="visionOuc" style="width: 375px;text-transform: uppercase"" 
			maxlength="10" id="txtVisionOUC" value="<%=oucCodesVb.getVisionOuc()%>" 
			onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);"  onBlur="fnEnterAlphaNumber(event, this);">
		</td>
		<td nowrap id="tdID"><message:message code="oucShortDescription" /></td>
		 <td id="tdID" nowrap>
			<input type="text" style="width: 375px;" autocomplete="off" size="25"  
			maxlength="20"  value="<%=oucCodesVb.getOucShortDesc()%>" id="txtOucShortDesc" name="oucShortDesc" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>
		<td nowrap id="tdID"><message:message code="description" /></td>
		 <td id="tdID" nowrap>
			<input type="text" style="width: 375px;" autocomplete="off" size="25"  
			maxlength="45"  value="<%=oucCodesVb.getOucDescription()%>" id="txtOucDescription" name="oucDescription" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>		
		<td nowrap id="tdID"><message:message code="oucType"/></td>
		<td id="tdID" nowrap>
			<select class='chosen-select'  name="oucType" id="lstOucType" style="width:383px;">
			<option value="-1"><message:message code="select" /></option>
			<% for (Ctr = 0; Ctr < oucTypeAc.size(); Ctr++){
				vObjNumTab = (NumSubTabVb) oucTypeAc.get(Ctr);
				if (oucCodesVb.getOucType() == vObjNumTab.getNumSubTab()){%>
					<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
				<%}else{%>
					<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
				<%}}%>
			</select>
		</td>
	</tr>
	<tr>
		<td id="tdID" nowrap><message:message code="legalVehicle" /></td>
		<td id="tdID" nowrap>
			<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="legalVehicle" style="width: 375px;text-transform: uppercase;"
			maxlength="7" id="txtLegalVehicle" value="<%=oucCodesVb.getLegalVehicle()%>" onkeyup="return fnEnterAlphaNumber(event,this);" onkeypress="return fnEnterAlphaNumber(event,this);" 
			onBlur="fnEnterOnlyAlpha(event,this);fnClearLegalVehicle();">
			<img src="images/nav_screen_23.png" class='magimg' id='imgLegalVehicle' onclick="fnLegalVehicle('txtLegalVehicle', 'txtLegalVehicleDesc', '<message:message code='legalVehicle' />')"/>
		</td>
		<td id="tdID" nowrap><message:message code="description" /></td>
		<td id="tdID" nowrap>
			<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="legalVehicleDesc" style="width: 375px;" readonly="readonly"
			id="txtLegalVehicleDesc" value="<%=oucCodesVb.getLegalVehicleDesc()%>">
		</td>			
	</tr>
	<tr>
		<td id="tdID" nowrap><message:message code="regulatoryVehicle" /></td>
		<td id="tdID" nowrap>
			<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="regulatoryVehicle" style="width: 375px;text-transform: uppercase;"
			maxlength="5" id="txtRegulatoryVehicle" value="<%=oucCodesVb.getRegulatoryVehicle()%>" onkeyup="return fnEnterAlphaNumber(event,this);" onkeypress="return fnEnterAlphaNumber(event,this);" 
			onBlur="fnEnterOnlyAlpha(event,this);fnClearRegVehicle()">
			<img src="images/nav_screen_23.png" class='magimg' id='imgLegalVehicle' onclick="fnLegalVehicle('txtRegulatoryVehicle', 'txtRegulatoryVehicleDesc', '<message:message code='legalVehicle' />')"/>
		</td>
		<td id="tdID" nowrap><message:message code="description" /></td>
		<td id="tdID" nowrap>
			<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="regulatoryVehicleDesc" style="width: 375px;" readonly="readonly"
			id="txtRegulatoryVehicleDesc" value="<%=oucCodesVb.getRegulatoryVehicleDesc()%>">
		</td>			
	</tr>
	<tr>
		<td nowrap id="tdID"><message:message code="misCountry" /></td>
		 <td id="tdID" nowrap>
			<input type="text" style="width: 375px;text-transform: uppercase" autocomplete="off" size="25" 
			onblur="fnEnterOnlyAlpha(event, this);" onkeyup="return fnEnterOnlyAlpha(event,this);" onkeypress="return fnEnterOnlyAlpha(event,this);"
			maxlength="2" value="<%=oucCodesVb.getMisCountry()%>" id="txtMisCountry" name="misCountry" class=" x-form-text x-form-field">
			<img src="resources/themes/images/nav_screen_23.png" id="imgMisCountry" class="magimg" onclick="fnCountryLeBook('txtMisCountry', 'txtMisLebook', 'txtMisLebookDesc', '<message:message code='countryLEBook' />')" />

		</td>
	</tr>
	<tr>	
		<td nowrap id="tdID"><message:message code="misLEBook" /></td>
		 <td id="tdID" nowrap>
			<input type="text" style="width: 375px;text-transform: uppercase" autocomplete="off" size="25" 
			onkeypress="return blockNonNumbers(this, event, false, false);" onblur="blockNonNumbers(this, event, false, false);fnClearMISLeBookDesc()" 
			maxlength="2" value="<%=oucCodesVb.getMisLebook()%>" id="txtMisLebook" name="misLebook" class=" x-form-text x-form-field">
			<img src="resources/themes/images/nav_screen_23.png" id="imgMisLeBook" class="magimg" onclick="fnCountryLeBook('txtMisCountry', 'txtMisLebook', 'txtMisLebookDesc', '<message:message code='countryLEBook' />')" />
		</td>
		<td id="tdID" nowrap><message:message code="description" /></td>
		<td id="tdID" nowrap>
			<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="misLebookDesc" style="width: 375px;" readonly="readonly"
			id="txtMisLebookDesc" value="<%=oucCodesVb.getMisLebookDesc()%>">
		</td>
	</tr>
	<tr>
		<td nowrap id="tdID"><message:message code="oucproduct"/></td>
		<td id="tdID" nowrap>
			  <input type="text" style="width: 375px;text-transform: uppercase" autocomplete="off" size="25" 
			  onblur="fnEnterAlphaNumber(event, this);fnClearOUCProduct()" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
			  maxlength="8" value="<%=oucCodesVb.getOucProduct()%>" id="txtProductOuc" name="oucProduct" class=" x-form-text x-form-field">
			  <img src="resources/themes/images/nav_screen_23.png" class="magimg" onclick="fnProducts('txtProductOuc','txtProductOucDesc','<message:message code='oucproduct' />',0)"/>
		</td>
		
		<td nowrap id="tdID"><message:message code="description" /></td>
		 <td id="tdID" nowrap>
			<input type="text" style="width: 375px;" autocomplete="off" size="25" readonly="readonly" 
			maxlength="45"  value="<%=oucCodesVb.getOucProductDesc()!=null?oucCodesVb.getOucProductDesc():""%>" id="txtProductOucDesc" name="oucProductDesc" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>
		<td nowrap id="tdID"><message:message code="BusinessGroup" /></td>
		 <td id="tdID" nowrap>
			<input type="text" style="width: 375px;text-transform: uppercase" autocomplete="off" size="25" 
			onblur="fnEnterAlphaNumber(event, this);fnBusinessGroup()" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
			maxlength="10" value="<%=oucCodesVb.getBusinessGroup()%>" id="txtBusinessGroup" name="businessGroup" class=" x-form-text x-form-field"/>
			<img src="resources/themes/images/nav_screen_23.png" id="imgBusinessGroup" class="magimg" onclick="fnOucAttributePending('txtBusinessGroup','txtBusinessGroupDesc','13','<message:message code='BusinessGroup' />')" />
		</td>
		<td nowrap id="tdID"><message:message code="description" /></td>
		 <td id="tdID" nowrap>
			<input type="text" style="width: 375px;" autocomplete="off" size="25" readonly="readonly"
			maxlength="45" value="<%=oucCodesVb.getBusinessGroupDesc()%>" id="txtBusinessGroupDesc" name="businessGroupDesc" class=" x-form-text x-form-field"/>
		<img src="images/plusminus2.gif" class="magimg" style="cursor: pointer;" onclick="fnOucAttribtueAddMod(13)"/>
		</td>
	</tr>
	<tr>		
	<td id="tdID" nowrap><message:message code="regionProvince" /> </td>
		<td id="tdID" nowrap> 
			<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="regionProvince" style="width: 375px;text-transform: uppercase;" 
			maxlength="10" id="txtRegionProvince" value="<%=oucCodesVb.getRegionProvince()%>" 
			onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);"  onBlur="fnEnterAlphaNumber(event, this);fnClearRegProvince()">
			<img src="images/nav_screen_23.png" class='magimg' style="cursor: pointer;" onclick="fnOucAttributePending('txtRegionProvince','txtRegionProvinceDesc','11','<message:message code='regionProvince' />')"/> 
		</td>
		<td id="tdID" nowrap><message:message code="description" /></td>
		<td id="tdID" nowrap> 
			<input class=" x-form-text x-form-field" type="text"  autocomplete="off" readonly="readonly" name="regionProvinceDesc" style="width: 375px;" 
			maxlength="10" id="txtRegionProvinceDesc" value="<%=oucCodesVb.getRegionProvinceDesc()%>">
			<img src="images/plusminus2.gif" class="magimg" style="cursor: pointer;" onclick="fnOucAttribtueAddMod(11)"/>
		</td>
	</tr>
	<tr>		
		<td id="tdID" nowrap><message:message code="customerSegment" /> </td>
		<td id="tdID" nowrap> 
			<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="customerSegment" style="width: 375px;text-transform: uppercase;" 
			maxlength="10" id="txtCustomerSegment" value="<%=oucCodesVb.getCustomerSegment()%>" 
			onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);"  onBlur="fnEnterAlphaNumber(event, this);fnClearCusSegment()">
			<img src="images/nav_screen_23.png" class="magimg" style="cursor: pointer;" onclick="fnOucAttributePending('txtCustomerSegment','txtCustomerSegmentDesc','12','<message:message code='customerSegment' />')"/> 
		</td>
		<td id="tdID" nowrap><message:message code="description" /></td>
		<td id="tdID" nowrap> 
			<input class=" x-form-text x-form-field" type="text" readonly="readonly" autocomplete="off" name="customerSegmentDesc" style="width: 375px;" 
			maxlength="10" id="txtCustomerSegmentDesc" value="<%=oucCodesVb.getCustomerSegmentDesc()%>"> 
			<img src="images/plusminus2.gif" class="magimg" style="cursor: pointer;" onclick="fnOucAttribtueAddMod(12)"/>
		</td>
	</tr>
	<tr>
		<td id="tdID" nowrap><message:message code="groupCustomerId" /></td>
		 <td id="tdID" nowrap>
			<input type="text" onblur="fnEnterAlphaNumber(event, this);fnClearGroupCustomerId()" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" style="width: 375px;text-transform: uppercase;" 
			autocomplete="off" maxlength="14" size="20" class=" x-form-text x-form-field" value="<%=oucCodesVb.getGroupCustomerId()%>" id="txtGroupCustomerId" name="groupCustomerId">
			<img src="resources/themes/images/nav_screen_23.png" class="magimg" id="imgBsGl" onclick="fnCustomers('txtGroupCustomerId','txtGroupCustomerIdDesc','txtCountry','txtLeBook','<message:message code='customerId' />')"/>
		</td>
		<td id="tdID" nowrap><message:message code="description" /></td>
		 <td id="tdID" nowrap>
			<input type="text" style="width: 375px;" readonly="readonly" 
			autocomplete="off" maxlength="45" size="20" class=" x-form-text x-form-field" value="<%=oucCodesVb.getGroupCustomerIdDesc()%>" id="txtGroupCustomerIdDesc" name="groupCustomerIdDesc">
		</td>
	</tr>
	<tr>		
		<td nowrap id="tdID"><message:message code="confidentiality"/></td>
		<td id="tdID" nowrap>
			<select class='chosen-select'  name="confidentiality" id="lstConfidentiality" style="width:383px;">
			<option value="-1"><message:message code="select" /></option>
			<% for (Ctr = 0; Ctr < dropContractIdAc.size(); Ctr++){
				vObjAlphaTab = (AlphaSubTabVb) dropContractIdAc.get(Ctr);
				if (oucCodesVb.getConfidentiality().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
					<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}else{%>
					<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}}%>
			</select>
		</td>
		<td nowrap id="tdID"><message:message code="dropContractId"/></td>
		<td id="tdID" nowrap>
			<select class='chosen-select'  name="dropContractId" id="lstDropContractId" style="width:383px;">
			<option  value="-1"><message:message code="select" /></option>
			<% for (Ctr = 0; Ctr < dropContractIdAc.size(); Ctr++){
				vObjAlphaTab = (AlphaSubTabVb) dropContractIdAc.get(Ctr);
				if (oucCodesVb.getDropContractId().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
					<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}else{%>
					<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}}%>
			</select>
		</td>
	</tr>
	<tr>
		<td id="tdID" nowrap><message:message code="primaryId" /></td>
		 <td id="tdID" nowrap>
			<input type="text" onblur="fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" style="width: 375px;text-transform: uppercase;" 
			autocomplete="off" maxlength="8" size="20" class=" x-form-text x-form-field" value="<%=oucCodesVb.getPrimaryId()%>" id="txtPrimaryId" name="primaryId">
		</td>
	</tr>	
</table>

<div id="tabs1" style="margin:10px;">

	<div id="oucLevel" class="x-hide-display">
		<table width="80%" border="0" cellspacing="0" cellpadding="0" id="tableID" padding-bottom="10px !important">	
		<tbody>
		<tr>
			<td id="tdID" nowrap><message:message code="productLevel01" /></td>
			<td id="tdID" nowrap>
			<input type="text" style="width: 120px;text-transform: uppercase" autocomplete="off" 
			onblur="fnEnterAlphaNumber(event, this);fnClearOucLevels()" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
			maxlength="10" value="<%=oucCodesVb.getOucLevel01()%>" id="txtOucLevel1" name="oucLevel01" class=" x-form-text x-form-field">
			<img src="resources/themes/images/nav_screen_23.png" id='imgOucLevel01' class="magimg" onclick="fnOuctLevels('txtOucLevel1','1','<message:message code='oucLevels'/>')"/>
			</td>
			<td id="tdID" nowrap>
			<input class=" x-form-text x-form-field" 
			name="oucLevel1Desc" id="txtOucLevel1Desc" value="<%=oucCodesVb.getOucLevel1Desc()!=null?oucCodesVb.getOucLevel1Desc():""%>" 
			maxlength=45 type="text" size="25" autocomplete="off" style="width: 375px"  readonly="readonly" >
			<img src="images/plusminus2.gif" id='imgPromptId1' class="magimg" onclick="fnOucAttribtueAddMod(1)"/>
			<img src="images/linklevels2.gif" id='imgPromptId1' class="magimg" onclick="fnBlock();fnOucCodeLinkLevel(1)"/>
			</td>
		</tr>
		<tr>
			<td id="tdID" nowrap><message:message code="productLevel02" /></td>
			<td id="tdID" nowrap>
			<input class=" x-form-text x-form-field" 
			name="oucLevel02" id="txtOucLevel2" value="<%=oucCodesVb.getOucLevel02()%>" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
			maxlength=10 type="text" size="25" autocomplete="off" style="width: 120px"  readonly="readonly" >
			</td>
			
			<td id="tdID" nowrap>
			<input class=" x-form-text x-form-field" 
			name="oucLevel2Desc" id="txtOucLevel2Desc" value="<%=oucCodesVb.getOucLevel2Desc()!=null?oucCodesVb.getOucLevel2Desc():""%>" 
			maxlength=45 type="text" size="25" autocomplete="off" style="width: 375px"  readonly="readonly" >
			<img src="images/plusminus2.gif" id='imgPromptId1' class="magimg" onclick="fnOucAttribtueAddMod(2)"/>
			<img src="images/linklevels2.gif" id='imgPromptId1' class="magimg" onclick="fnBlock();fnOucCodeLinkLevel(2)"/>
			</td>
		</tr>
		
		<tr>
			<td id="tdID" nowrap><message:message code="productLevel03" /></td>
			<td id="tdID" nowrap>
			<input class=" x-form-text x-form-field" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);"
			name="oucLevel03" id="txtOucLevel3" value="<%=oucCodesVb.getOucLevel03()%>" 
			maxlength=10 type="text" size="25" autocomplete="off" style="width: 120px"  readonly="readonly" >
			</td>
			<td id="tdID" nowrap>
			<input class=" x-form-text x-form-field" 
			name="oucLevel3Desc" id="txtOucLevel3Desc" value="<%=oucCodesVb.getOucLevel3Desc()!=null?oucCodesVb.getOucLevel3Desc():""%>" 
			maxlength=45 type="text" size="25" autocomplete="off" style="width: 375px"  readonly="readonly" >
			<img src="images/plusminus2.gif" id='imgPromptId1' class="magimg" onclick="fnOucAttribtueAddMod(3)"/>
			<img src="images/linklevels2.gif" id='imgPromptId1' class="magimg" onclick="fnBlock();fnOucCodeLinkLevel(3)"/>
			</td>
		</tr>
		
		<tr>
			<td id="tdID" nowrap><message:message code="productLevel04" /></td>
			<td id="tdID" nowrap>
			<input class=" x-form-text x-form-field" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);"
			name="oucLevel04" id="txtOucLevel4" value="<%=oucCodesVb.getOucLevel04()%>" 
			maxlength=10 type="text" size="25" autocomplete="off" style="width: 120px"  readonly="readonly" >
			</td>
			<td id="tdID" nowrap>
			<input class=" x-form-text x-form-field" 
			name="oucLevel4Desc" id="txtOucLevel4Desc" value="<%=oucCodesVb.getOucLevel4Desc()!=null?oucCodesVb.getOucLevel4Desc():""%>" 
			maxlength=45 type="text" size="25" autocomplete="off" style="width: 375px"  readonly="readonly" >
			<img src="images/plusminus2.gif" id='imgPromptId1' class="magimg" onclick="fnOucAttribtueAddMod(4)"/>
			<img src="images/linklevels2.gif" id='imgPromptId1' class="magimg" onclick="fnBlock();fnOucCodeLinkLevel(4)"/>
			</td>
		</tr>
		<tr>
			<td id="tdID" nowrap><message:message code="productLevel05" /></td>
			<td id="tdID" nowrap>
			<input class=" x-form-text x-form-field" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);"
			name="oucLevel05" id="txtOucLevel5" value="<%=oucCodesVb.getOucLevel05()%>" 
			maxlength=10 type="text" size="25" autocomplete="off" style="width: 120px"  readonly="readonly" >
			</td>
			
			<td id="tdID" nowrap>
			<input class=" x-form-text x-form-field" 
			name="oucLevel5Desc" id="txtOucLevel5Desc" value="<%=oucCodesVb.getOucLevel5Desc()!=null?oucCodesVb.getOucLevel5Desc():""%>" 
			maxlength=45 type="text" size="25" autocomplete="off" style="width: 375px"  readonly="readonly" >
			<img src="images/plusminus2.gif" id='imgPromptId1' class="magimg" onclick="fnOucAttribtueAddMod(5)"/>
			</td>
		</tr>
		<tr style="height: 10px">
		</tr>		
		</tbody>	
		</table>
	</div>
	<div id="oucAttribute" class="x-hide-display">
		<table width="80%" border="0" cellspacing="0" cellpadding="0" id="tableID" padding-bottom="10px !important">	
		<tbody>
		<tr>
			<td id="tdID" nowrap><message:message code="attribute1" /></td>
			<td id="tdID" nowrap>
			<input type="text" style="width: 120px;text-transform: uppercase" autocomplete="off" 
			onblur="fnEnterAlphaNumber(event, this);fnClearOucAttribute();" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
			maxlength="10" value="<%=oucCodesVb.getOucAttribute01()%>" id="txtOucAttribute1" name="oucAttribute01" class=" x-form-text x-form-field">
			<img src="resources/themes/images/nav_screen_23.png" id='imgPromptId1' class="magimg" onclick="fnOucAttributePending('txtOucAttribute1','txtOucAttribute1Desc','6','<message:message code='ouc' /><message:message code='attribute1' />')"/>
			</td>
			<td id="tdID" nowrap>
			<input class=" x-form-text x-form-field" 
			name="oucAttribute01Desc" id="txtOucAttribute1Desc" value="<%=oucCodesVb.getOucAttribute01Desc()%>" 
			maxlength=45 type="text" size="25" autocomplete="off" style="width: 375px"  readonly="readonly" >
			<img src="images/plusminus2.gif" id='imgPromptId1' class="magimg" onclick="fnOucAttribtueAddMod(06)"/>
			</td>
		</tr>
		<tr>
			<td id="tdID" nowrap><message:message code="attribute2" /></td>
			<td id="tdID" nowrap>
			<input type="text" style="width: 120px;text-transform: uppercase" autocomplete="off" 
			onblur="fnEnterAlphaNumber(event, this);fnClearOucAttribute()" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
			maxlength="10" value="<%=oucCodesVb.getOucAttribute02()%>" id="txtOucAttribute2" name="oucAttribute02" class=" x-form-text x-form-field">
			<img src="resources/themes/images/nav_screen_23.png" id='imgPromptId1' class="magimg" onclick="fnOucAttributePending('txtOucAttribute2','txtOucAttribute2Desc','7','<message:message code='ouc' /><message:message code='attribute2' />')"/>
			</td>
			<td id="tdID" nowrap>
			<input class=" x-form-text x-form-field" 
			name="oucAttribute02Desc" id="txtOucAttribute2Desc" value="<%=oucCodesVb.getOucAttribute02Desc()%>" 
			maxlength=45 type="text" size="25" autocomplete="off" style="width: 375px"  readonly="readonly" >
			<img src="images/plusminus2.gif" id='imgPromptId1' class="magimg" onclick="fnOucAttribtueAddMod(07)"/>
			</td>
		</tr>
		<tr>
			<td id="tdID" nowrap><message:message code="attribute3" /></td>
			<td id="tdID" nowrap>
			<input type="text" style="width: 120px;text-transform: uppercase" autocomplete="off" 
			onblur="fnEnterAlphaNumber(event, this);fnClearOucAttribute()" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
			maxlength="10" value="<%=oucCodesVb.getOucAttribute03()%>" id="txtOucAttribute3" name="oucAttribute03" class=" x-form-text x-form-field">
			<img src="resources/themes/images/nav_screen_23.png" id='imgPromptId1' class="magimg" onclick="fnOucAttributePending('txtOucAttribute3','txtOucAttribute3Desc','8','<message:message code='ouc' /><message:message code='attribute3' />')"/>
			</td>
			<td id="tdID" nowrap>
			<input class=" x-form-text x-form-field" 
			name="oucAttribute03Desc" id="txtOucAttribute3Desc" value="<%=oucCodesVb.getOucAttribute03Desc()%>" 
			maxlength=45 type="text" size="25" autocomplete="off" style="width: 375px"  readonly="readonly" >
			<img src="images/plusminus2.gif" id='imgPromptId1' class="magimg" onclick="fnOucAttribtueAddMod(08)"/>
			</td>
		</tr>
		<tr>
			<td id="tdID" nowrap><message:message code="attribute4" /></td>
			<td id="tdID" nowrap>
			<input type="text" style="width: 120px;text-transform: uppercase" autocomplete="off" 
			onblur="fnEnterAlphaNumber(event, this);fnClearOucAttribute()" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
			maxlength="10" value="<%=oucCodesVb.getOucAttribute04()%>" id="txtOucAttribute4" name="oucAttribute04" class=" x-form-text x-form-field">
			<img src="resources/themes/images/nav_screen_23.png" id='imgPromptId1' class="magimg" onclick="fnOucAttributePending('txtOucAttribute4','txtOucAttribute4Desc','9','<message:message code='ouc' /><message:message code='attribute4' />')"/>
			</td>
			<td id="tdID" nowrap>
			<input class=" x-form-text x-form-field" 
			name="oucAttribute04Desc" id="txtOucAttribute4Desc" value="<%=oucCodesVb.getOucAttribute04Desc()%>" 
			maxlength=45 type="text" size="25" autocomplete="off" style="width: 375px"  readonly="readonly" >
			<img src="images/plusminus2.gif" id='imgPromptId1' class="magimg" onclick="fnOucAttribtueAddMod(09)"/>
			</td>
		</tr>
		<tr>
			<td id="tdID" nowrap><message:message code="attribute5" /></td>
			<td id="tdID" nowrap>
			<input type="text" style="width: 120px;text-transform: uppercase" autocomplete="off" 
			onblur="fnEnterAlphaNumber(event, this);fnClearOucAttribute()" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
			maxlength="10" value="<%=oucCodesVb.getOucAttribute05()%>" id="txtOucAttribute5" name="oucAttribute05" class=" x-form-text x-form-field">
			<img src="resources/themes/images/nav_screen_23.png" id='imgPromptId1' class="magimg" onclick="fnOucAttributePending('txtOucAttribute5','txtOucAttribute5Desc','10','<message:message code='ouc' /><message:message code='attribute5' />')"/>
			</td>
			<td id="tdID" nowrap>
			<input class=" x-form-text x-form-field" 
			name="oucAttribute05Desc" id="txtOucAttribute5Desc" value="<%=oucCodesVb.getOucAttribute05Desc()%>" 
			maxlength=45 type="text" size="25" autocomplete="off" style="width: 375px"  readonly="readonly" >
			<img src="images/plusminus2.gif" id='imgPromptId1' class="magimg" onclick="fnOucAttribtueAddMod(10)"/>
			</td>
		</tr>
		<tr style="height: 10px">
		</tr>
		</tbody>	
		</table>
	</div>
	
</div>
	
	<% if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length() > 0){
		if("F".equalsIgnoreCase(strSeverity)){%>
			<script>
			actionType = '<%=ValidationUtil.isValid(oucCodesVb.getPreviousActionType())? oucCodesVb.getPreviousActionType() : actionType%>';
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
				var limit = document.frmOucCodes.elements.length;
				for (i=0;i<limit;i++) {
					document.frmOucCodes.elements[i].disabled = true;
				}
			</script>
	<%}}%>
	<% if(!"Clear".equalsIgnoreCase(actionType) && ("S".equalsIgnoreCase(strSeverity))){%>
	<script type="text/javaScript">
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
							<% if (oucCodesVb.getMaker() != 0){%> <%=oucCodesVb.getMaker()%> 
							<input type="hidden" name="htxtmainverifier" value="<%=oucCodesVb.getMaker()%>"/><%}%>					
						</td>
						<td nowrap width="33.3%" style="padding-top:3px;padding-bottom:3px;">
							<b><message:message code="name"/>&nbsp;:&nbsp;&nbsp;</b>
							<% if (oucCodesVb.getMaker() != 0){%> <%=oucCodesVb.getMakerName()%> <%}%>
							<input type="hidden" name="makerName" value="<%=oucCodesVb.getMakerName()%>"/>
						</td>
						<td nowrap style="float: right;padding-top:3px;padding-bottom:3px; padding-right: 10px;">
							<div style="width:190px;text-align: left;">
								<b><message:message code="dateCreated"/>&nbsp;&nbsp;:&nbsp;&nbsp;</b>
								<%=oucCodesVb.getDateCreation()%>
								<input type="hidden" name="dateCreation" value="<%=oucCodesVb.getDateCreation()%>"/>
							</div>
						</td>
					</tr>
			</table>
			<table border="0"  cellpadding="0" cellspacing="0"  id="makerTable1" width="98%">
					<tr style="background-color: #C9D8EB;">
					<td nowrap width="43.3%" style="padding-left:10px;padding-top:3px;padding-bottom:3px;">
						<b><message:message code="verifier" />&nbsp;:&nbsp;&nbsp;</b>
						<%if (oucCodesVb.getVerifier() != 0){%> <%=oucCodesVb.getVerifier()%> 
						<input type="hidden" name="htxtmainverifier" value="<%=oucCodesVb.getVerifier()%>"/><%}%>					
					</td>
					<td nowrap width="33.3%" style="padding-top:3px;padding-bottom:3px;">
						<b><message:message code="name" />&nbsp;:&nbsp;&nbsp;</b>
						<% if (oucCodesVb.getVerifier() != 0){%> <%=oucCodesVb.getVerifierName()%> <%}%>
						<input type="hidden" name="verifierName" value="<%=oucCodesVb.getVerifierName()%>"/>
					</td>
					<td nowrap style="float: right;padding-top:3px;padding-bottom:3px; padding-right: 10px;">
						<div style="width:190px;text-align: left;">
							<b><message:message code="dateModified" />&nbsp;:&nbsp;&nbsp;</b>
							<%=oucCodesVb.getDateLastModified()%>
							<input type="hidden" name="dateLastModified" value="<%=oucCodesVb.getDateLastModified()%>"/>
						</div>
					</td>
					</tr>
			</table>
		</div>
  </div>
	<%}%>

<!-- Review PopUp -->
<div id="lightcontentreview" class="white_overlaycontentreview">
		<div class="wowwindow-controlbar">
			<div onclick="lightclosereview();" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
			<span class="wowwindow-title"><message:message code="review" /></span>
		</div>
		<div class="slidingDivreview" style="display: block;background-color:#000;height:500px;width:560px;">
		</div>
	</div>
	<div id="fadecontentreview" class="black_overlaycontentreview"></div>

<!-- Ouc Attributes Add/Modify PopUP -->
<div id="lightcontentSelection" class="white_overlaycontentreviewselection" style="left: 20%;border:3px solid #34549A !important; ">
 <div class="wowwindow-controlbar">
  <div onclick="lightclosereview();"
   style="cursor: pointer; background-position: 0px 0px !important; margin-top: 5px;"
   class="x-tool x-tool-toggle x-tool-collapse-west"></div>
  <span class="wowwindow-title"><message:message code="oucAttrributesAddModify" /></span>
 </div>
 <div class="slidingDivSelection"
  style="display: block; background-color: #000; height: 500px; width: 560px;">
 </div>
</div>
<div id="fadecontentSelection" class="black_overlaycontentselection"></div>	

<!-- Query Pop Up	 -->
<div id="lightcontent" class="white_overlaycontent">
	<div class="wowwindow-controlbar">
		<div onclick="lightclose();" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
		<div id="show_hide" style="margin-top:5px;cursor:pointer;" class="x-tool x-tool-toggle "></div>
		<span class="wowwindow-title"><message:message code="oucCodesQuery" /></span>
	</div>
	<div class="slidingDiv" style="display: block;background-color:#000;height:500px;width:560px;"></div>
</div>
<!-- OUC Link Levels PopUp-->
<div id="lightcontentReviewLabel" class="white_overlaycontentreviewLevel" style="border:3px solid #34549A !important;">
<div class="wowwindow-controlbar">
	<div onclick="fnClose();" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
	<span class="wowwindow-title"><message:message code="oucCodeLinkLevels" /></span>
</div>
<div class="slidingDivReviewLabel" style="display: block;background-color:#FFF;width:100%;border:none !important;">
</div>
</div>
<div id="fadecontentReviewLabel" class="black_overlaycontentreviewLevel"></div>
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
<style type="text/css">

ul.x-tab-strip-top{
background-image:none !important;
background-color:#FFFFFF !important;
}


.x-tab-panel-header{
border:none !important;
}

.white_overlaycontentreviewLevel {
    background-color: #FFFFFF;
    border-top: medium none;
    display: none;
    left: 35%;
    position: absolute;
    top: 20%;
}
#lightcontentReviewLabel{
   background-color: #FFFFFF;
    display: none;
    height: auto;
    position: absolute;
    top: 15%;
    z-index: 25;
    left:20%;
}
.black_overlaycontentreviewLevel {
    background-color: #000000;
    display: none;
    height: 100%;
    left: 0;
    opacity: 0.2;
    position: absolute;
    top: 0;
    width: 100%;
}
.x-tab-panel{
	width:100% !important;
}
ul.x-tab-strip-top{
	background-image:none !important;
	background-color:#FFFFFF !important;
	border-bottom:0px solid #8db2e3;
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