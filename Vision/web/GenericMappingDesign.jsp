<%@page import="com.itextpdf.text.log.SysoLogger"%>
<%@page import="com.itextpdf.text.Document"%>
<%@page import="com.vision.util.ValidationUtil"%>
<%@include file="taglib_includes.jsp"%> 
<%@include file="MagnifierFunction.jsp"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.vb.TemplateNameGBMVb"%>
<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@include file="StringUtils.jsp"%>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<%
	/* JSP Variables Initialisation */
	String actionType = "Clear";
	String strMakerName = "";
	String strResult = "";
	String strSeverity = "S"; 
	int Ctr = 0;
	String defCountry="";
  	String countryPop = "";
  	String strDEFAULTCTRYLEBOOK   = "";
	String strVerifierName = "";
	TemplateNameGBMVb vObjMain =  null;
	TemplateNameGBMVb vObjMain1 = null;
	ArrayList<NumSubTabVb> dmlStatusArr = null;
	ArrayList<AlphaSubTabVb> executionTypeArray = new ArrayList<AlphaSubTabVb>();
	ArrayList<AlphaSubTabVb> fatalFlagArray = new ArrayList<AlphaSubTabVb>();
	ArrayList<AlphaSubTabVb> logTextFlagArray = new ArrayList<AlphaSubTabVb>();
	ArrayList<TemplateNameGBMVb> executionSequenceArray = new ArrayList<TemplateNameGBMVb>();
	NumSubTabVb vObjNumTab = null;
	AlphaSubTabVb vObjAlphaTab = null;
	ExceptionCode exceptionCode = null;
	ArrayList<NumSubTabVb> programStatusAL = null;
	ArrayList<NumSubTabVb> programRecordIndicatorAL = null;
	ArrayList<TemplateNameGBMVb> stakeHolderDataArray = null;
	HttpSession httpses = request.getSession();
	int queryPopupLength = -1;
	if(httpses.getAttribute("DEFAULT_CTRY_LEBOOK") != null){
		  strDEFAULTCTRYLEBOOK =(String)session.getAttribute("DEFAULT_CTRY_LEBOOK");
		  defCountry=strDEFAULTCTRYLEBOOK.split("\\-")[0];
		  System.out.println("defCountry  ----"+defCountry);
	}
	if (session.getAttribute("QueryPopupResult") != null) {
		String listResult = (String) session
				.getAttribute("QueryPopupResult");
		queryPopupLength = Integer.parseInt(listResult);
	}
	if (httpses.getAttribute("pageLoadValues") != null) {
		List list = (ArrayList) httpses.getAttribute("pageLoadValues");
		if (list != null && list.size() > 0) {
			dmlStatusArr = (ArrayList) list.get(0);
			executionTypeArray = (ArrayList) list.get(3);
			fatalFlagArray = (ArrayList) list.get(4);
			logTextFlagArray = (ArrayList) list.get(5);
			executionSequenceArray = (ArrayList) list.get(7);
			programStatusAL = (ArrayList) list.get(6);
			programRecordIndicatorAL = (ArrayList) list.get(1);
		}
	}
/* 	if(httpses.getAttribute("pageLoadValuesForProgram") != null){
		List list = (ArrayList)httpses.getAttribute("pageLoadValuesForProgram");
		if (list != null && list.size()>0){
			dmlStatusArr = (ArrayList) list.get(0);
			executionTypeArray = (ArrayList) list.get(1);
			fatalFlagArray = (ArrayList) list.get(2);
			logTextFlagArray = (ArrayList) list.get(3);
			executionSequenceArray = (ArrayList) list.get(4);
			programStatusAL = (ArrayList) list.get(5);
			programRecordIndicatorAL = (ArrayList) list.get(6);
			stakeHolderDataArray = (ArrayList) list.get(7);
		}		
	} */
	if ("Clear".equalsIgnoreCase(actionType)) {
		vObjMain = new TemplateNameGBMVb();
	}
	if (request.getAttribute("ExceptionCode") != null) {
		exceptionCode = (ExceptionCode) request.getAttribute("ExceptionCode");
		strResult = exceptionCode.getErrorMsg();
		strResult = strResult.replace("'", "");
		strResult = strResult.replace('"', ' ');
		strResult = strResult.replaceAll("  ", "");
		strResult = strResult.trim();
		if (exceptionCode.getErrorCode() == 1) {
			strSeverity = "S";
		} else {
			System.out.println("strResult:"+strResult);
			strSeverity = "F";
			System.out.println("strSeverity:"+strSeverity);
			if (strResult.indexOf("]; ORA-") > 0)
				strResult = strResult.substring(0,
						strResult.indexOf("]; ORA-"));
		}
		vObjMain = (TemplateNameGBMVb) exceptionCode.getOtherInfo();
		actionType = exceptionCode.getActionType();
	}
 	if (request.getAttribute("QueryResults") != null) {
		List queryList = (ArrayList) request
				.getAttribute("QueryResults");
		actionType = (String) queryList.get(0);
		
		exceptionCode = (ExceptionCode) queryList.get(1);
		vObjMain = (TemplateNameGBMVb) exceptionCode.getOtherInfo();
		if(exceptionCode.getErrorCode()==16){
			strSeverity = "F";
			strResult = exceptionCode.getErrorMsg();
		}
	} 
	String popup = "";
%>
<script type="text/javascript" src="js/jquery.dataTables.js"></script>
<script>
isGenericBuildProfile = true;
var dbstatus = '<%=vObjMain.getTemplateStatus()%>';
screenVerificationReqd = '<%=vObjMain.isVerificationRequired()%>';
actionType = '<%=actionType%>';
actionSeverity = 'S';
recordMaker = '<%=vObjMain.getMaker()%>';
recordIndicator = '<%=vObjMain.getRecordIndicator()%>';
actionSeverity = '<%=strSeverity%>';
 var lstExecutionSequence=[];
<%if (executionSequenceArray.size() > 0 ){%>
	<%for(int i=0;i<executionSequenceArray.size();i++){%>
		lstExecutionSequence.push("<%=executionSequenceArray.get(i).getExecutionSequence()%>");
	<%}%>
<%}%> 
function fnESChangeForCopy(){
	disableKeyFields(false);
	if(document.getElementById('copyExecutionSequence').value!=null && document.getElementById('copyExecutionSequence').value!="-1"){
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
	        $('#lightcontent').css('cursor','default');
	        $('#lightcontent').css('z-index','1002');
	        var w=$('#center').parent().width();
		 	 var aw=(w-586)/2;
		 	 $('.white_overlaycontent').css('left',aw);
		 	 $('.white_overlaycontent').css('right',aw);
	    }
		var queryString='';
		var actionType = 'CopyClear';
		document.getElementById('idPreviousActionType').value = actionType;
		queryString = $("#frmGenericMappingDesign").serialize();
		queryString=queryString+'&txtExecutionSequence='+document.getElementById('copyExecutionSequence').value;
		queryString=queryString+'&txtProgram='+document.getElementById('copyProgram').value;
		queryString=queryString+'&idPreviousActionType='+actionType;
		queryString=queryString+'&txtLeBook='+sessionStorage.getItem("copyClear");
		
	    if(ajx_req1){
		  	ajx_req1.abort();
	   	}
	   	
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'gmdProgramScreenPopESChange.html?'+queryString,
		 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		 	  beforeSend: function (){
			 	  		document.getElementById('lightcontentreview').style.display='none';
						document.getElementById('fadecontentreview').style.display='none';	
	      			showProgressBar();
	   	 	  },complete: function (){
		          	hideProgressBar();
			        	document.getElementById('lightcontentreview').style.display='block';
						document.getElementById('fadecontentreview').style.display='block';
					sessionStorage.setItem("copyClear","");		
	  	  	  },success: function(output) {
			 	 if(output!="" && output!="0"){
					 	 $('#lightcontentreview').html(output);
			      }else{
				 		  $('#lightcontentreview').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/></p>');
			      }
	 			}
		  });
	}else{
		$.msgBox({
		    title:"<message:message code='program' javaScriptEscape='true' />",
		    content:"<message:message code='pleaseEnterExistingProgramvalue' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { }
		});
		return false;
	}
} 
 function lightcloseProPopup(){
	$('body > #commonOverlay').remove();
	document.getElementById('lightcontentPop').style.display='none';
	document.getElementById('fadecontentPop').style.display='none';
}
function lightcloseProPopup1(){
	$('#lightcontentPop > #commonOverlay').remove();
	document.getElementById('lightcontentreview').style.display='none';
	document.getElementById('fadecontentreview').style.display='none';
}
 function lightcloseProPopup5(){
	$('#lightcontentPop > #commonOverlay').remove();
	document.getElementById('lightcontentreview').style.display='none';
	document.getElementById('fadecontentreview').style.display='none';
} 

$( "#lightcontentPop" ).draggable({
    containment: "body",
    cursor: "move",
    handle:".wowwindow-controlbarCommentPop"
}); 
function fnESChange(){

	 if(document.getElementById('txtLeBook').value!="-1"){
			disableKeyFields(false);
				if(document.getElementById('copyExecutionSequence').value!=null && document.getElementById('copyExecutionSequence').value!="-1"){
				var element =  document.getElementById('lstExecutionSequence');
				if (typeof(element) != 'undefined' && element != null){
					document.getElementById('txtExecutionSequence').value = document.getElementById('txtExecutionSequence').value;
				}
			 fnSubmitForm("gmdProgramScreenPopESChange.html","frmGenericMappingDesign");
		}
	 else{
		  $.msgBox({
			    title:"<message:message code='program' javaScriptEscape='true' />",
			    content:"<message:message code='pleaseEnterExistingProgramvalue' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { }
			});
			return false; 
		}
	 }
	 else{
	       showAlert("<message:message code='leBook' javaScriptEscape='true' />", "<message:message code='alertPleaseSelectValueFor' javaScriptEscape='true' /><message:message code='leBook' javaScriptEscape='true' />", "error", 'txtLeBook');
		   return false;
	  }
} 
function disableKeyFields (disableValue){ 
	//$('#txtProgram').attr('disabled', disableValue);
	$('#lstRecordIndicatorPop').attr('disabled', disableValue);
	$('#lstRecordIndicatorPop').trigger("liszt:updated");
} 
function fnClear(){
	$("#txtCsrfPreventionSalt").prop("disabled",false);
	fnSubmitForm("clearGenricMappingDesign.html","frmGenericMappingDesign");
} 
function fnCopy(){
	document.getElementById('idPreviousActionType').value = 'Copy';
	if(document.getElementById("divMakerVerifier1")){
		document.getElementById("divMakerVerifier1").style.display='none';
	}
	fnSetGenericProfile('<%=vObjMain.getRecordIndicator() == -1 ? 0 : vObjMain
					.getRecordIndicator()%>','Copy','<%=vObjMain.isVerificationRequired()%>','<%=vObjMain.getMaker()%>',currentMaker, pAdd, pModify, pDelete, pInquiry, pVerification);	
	disableKeyFields(false);
}
$(function(){
	disableKeyFields (true);
	if(stringHasValue(document.getElementById('txtDml1').value) && document.getElementById('txtDml1').value!=null){
		document.getElementById('txtDml').value=document.getElementById('txtDml1').value;
	}else{
		document.getElementById('txtDml').value="";
		document.getElementById('txtDml').value=document.getElementById('txtDml1').value;
	}
	document.getElementById('lstFatalFlag').value=document.getElementById('lstFatalFlag1').value;
	$('#lstFatalFlag').trigger("liszt:updated");
	document.getElementById('lstLogTextFlag').value=document.getElementById('lstLogTextFlag1').value;
	$('#lstLogTextFlag').trigger("liszt:updated");
	document.getElementById('lstDmlStatus').value=document.getElementById('lstDmlStatus1').value;
	$('#lstDmlStatus').trigger("liszt:updated");
}); 
var ajx_req1;
function fnQuery(){
	$("#txtCsrfPreventionSalt").prop("disabled",false);
	document.getElementById('lightcontentreview').style.display='none';
	document.getElementById('fadecontentreview').style.display='none';
	<%if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length()>0){%>
		sessionStorage.removeItem("popup");
		disableKeyFields(false);
		fnSubmitForm("genericMappingDesignScreen.html","frmGenericMappingDesign");		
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
		queryString = $("#frmGenericMappingDesign").serialize();
	    if(ajx_req1){
		  	ajx_req1.abort();
	   	}
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'queryPopupGenricMappingDesign.html?'+queryString,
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
		var program = '';
		var saltToken = "<c:out value='${csrfPreventionSalt}'/>"
		/* if(document.getElementById('txtProgram')){
			program=document.getElementById('txtProgram').value;
		} */
		var queryString='';
		queryString =$("#frmGenericMappingDesign").serialize();
		//	queryString=queryString+'&program='+program;
			queryString=queryString+'&csrfPreventionSalt='+saltToken
		
	    if(ajx_req1){
		  	ajx_req1.abort();
	   	}
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'gmdProgramScreenReviewPop.html',
		 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		 	  data:queryString,
		 	  beforeSend: function (){ 
		 	  		document.getElementById('lightcontentreview').style.display='none';
					document.getElementById('fadecontentreview').style.display='none';	
	      			showProgressBar();
	   	 	  },complete: function (){ 
		          	hideProgressBar();
		        	 document.getElementById('lightcontentreview').style.display='block';
					document.getElementById('fadecontentreview').style.display='block';		
					var w=$('#center').parent().width();
					var aw=(w-746)/2;
					$('.white_overlaycontentPop').css('left',aw);
					$('.white_overlaycontentPop').css('right',aw); 
	  	  	  },success: function(output) {
			 	 if(output!="" && output!="0"){
				 	  $('#lightcontentreview').html(output);
				 	 $('#lightcontentPop').append('<div id="commonOverlay" style="z-index:20 !important;"></div>'); 
			      }else{
			 		   $('#lightcontentreview').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/></p>');
			 		 $('#lightcontentPop').append('<div id="commonOverlay" style="z-index:20 !important;"></div>'); 
			      }
	 			}
		  });
}

function fnValidate(){
	if(!stringHasValue(document.getElementById('txtErrorCodes').value)){
		$.msgBox({
		    title:"<message:message code='errorCodes' javaScriptEscape='true' />",
		    content:"<message:message code='alterErrorCode' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() {document.getElementById('txtErrorCodes').focus();}
		});
		return false;
	}
	document.getElementById('txtErrorCodes').value = (document.getElementById('txtErrorCodes').value).toUpperCase();
	//Validation for the field [txtErrorCodesDescription]
	if(!stringHasValue(document.getElementById('txtErrorCodesDescription').value)){
		$.msgBox({
		    title:"<message:message code='description' javaScriptEscape='true' />",
		    content:"<message:message code='alertDescription' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('txtErrorCodesDescription').focus(); }
		});
		return false;
	}
	if(document.getElementById('lstErrorCodesType').value =='-1'){
		$.msgBox({
			title:"<message:message code='errorType' javaScriptEscape='true' />",
		    content:"<message:message code='alertPleaseSelectValueforErrorType' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { 
		    $('#lstErrorCodesType').chosen().trigger("liszt:activate");
		    document.getElementById('lstErrorCodesType').focus(); }
		});
		return false;			
	}
	if(document.getElementById('lstErrorCodesStatus').value =='-1'){
		document.getElementById('lstErrorCodesStatus').value = '0';
		$('#lstErrorCodesStatus').trigger("liszt:updated");
	}
	return true;
}
function fnAdd(){
	if(document.getElementById('lstMappingStatus').value != 0){
		$.msgBox({
		    title:"<message:message code='status' javaScriptEscape='true' />",
		    content:"<message:message code='alertAdditionofonlyactiverecordisallowed' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() {
		    $('#lstMappingStatus').chosen().trigger("liszt:activate"); 
		    document.getElementById('lstMappingStatus').focus(); }
		});
		return;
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
	if(!stringHasValue(document.getElementById('txtExecutionSequence').value)){
		$.msgBox({
			title:"<message:message code='executionSequence' javaScriptEscape='true' />",
		    content:"Please enter value for Execution Sequence",
		    type:"error",
		    afterClose: function() { document.getElementById('txtExecutionSequence').focus(); }
		});
		return false;
	}
	if(!stringHasValue(document.getElementById('txtProgram').value)){
		$.msgBox({
			title:"<message:message code='program' javaScriptEscape='true' />",
		    content:"<message:message code='alertProgram' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('txtProgram').focus(); }
		});
		return false;
	}
	//fnCommentBox("Add");
	fnSubmitForm("gmdAddProgramScreenPop.html","frmGenericMappingDesign");
}

(function(){
var previous;
$('#lstDml').on('focus', function () {
    previous = this.value;	//Store earlier value
    document.getElementById('txtDml'+previous).value=document.getElementById('txtDml').value;
    document.getElementById('lstFatalFlag'+previous).value=document.getElementById('lstFatalFlag').value;
	document.getElementById('lstLogTextFlag'+previous).value=document.getElementById('lstLogTextFlag').value;
	document.getElementById('lstDmlStatus'+previous).value=document.getElementById('lstDmlStatus').value;
}).change(function() {
	var id=this.id;
	
	var currentDml=document.getElementById(id).value;
	if(stringHasValue(document.getElementById('txtDml'+currentDml).value) && document.getElementById('txtDml'+currentDml).value!=null){
		document.getElementById('txtDml').value=document.getElementById('txtDml'+currentDml).value;
	}else{
		document.getElementById('txtDml').value="";
	}
	document.getElementById('lstFatalFlag').value=document.getElementById('lstFatalFlag'+currentDml).value;
	$('#lstFatalFlag').trigger("liszt:updated");
	document.getElementById('lstLogTextFlag').value=document.getElementById('lstLogTextFlag'+currentDml).value;
	$('#lstLogTextFlag').trigger("liszt:updated");
	document.getElementById('lstDmlStatus').value=document.getElementById('lstDmlStatus'+currentDml).value;
	$('#lstDmlStatus').trigger("liszt:updated");
});
})();
function fnValidateProgram(){
    if(document.getElementById('lstExecutionType').value == "-1"){
		showAlert("<message:message code='executionType' javaScriptEscape='true' />", "<message:message code='alertPleaseSelectValueFor' javaScriptEscape='true' /><message:message code='executionType' javaScriptEscape='true' />", "error", 'lstExecutionType');
		return false;
	}
    if(document.getElementById('lstFatalFlag').value == "-1"){
		showAlert("<message:message code='fatalFlag' javaScriptEscape='true' />", "<message:message code='alertPleaseSelectValueFor' javaScriptEscape='true' /><message:message code='fatalFlag' javaScriptEscape='true' />", "error", 'lstFatalFlag');
		return false;
	}
return true;
}
function fnModify(){
	fnCurrentDmlIntoEffect();
	if(fnValidateProgram()){
		    if(dbstatus == 9 && document.getElementById('lstMappingStatus').value == 9){
				$.msgBox({
					title:"<message:message code='status' javaScriptEscape='true' />",
				    content:"<message:message code='alertCannotmodifyadeletedrecord' javaScriptEscape='true' />",
				    type:"error",
				    afterClose: function() { 
				    $('#lstMappingStatus').chosen().trigger("liszt:activate");
				    document.getElementById('lstMappingStatus').focus(); }
				});			
				return false;
			}
			if(document.getElementById('lstRecordIndicatorPop').value == 3){
				$.msgBox({
					title:"<message:message code='status' javaScriptEscape='true' />",
				    content:"<message:message code='alertDeletePendingrecordscannotbemodified' javaScriptEscape='true' />",
				    type:"error",
				    afterClose: function() { 
				    $('#lstMappingStatus').chosen().trigger("liszt:activate");
				    document.getElementById('lstMappingStatus').focus(); }
				});
				return false;
			}
			if(document.getElementById('lstMappingStatus').value == 9){
				$.msgBox({
					title:"<message:message code='status' javaScriptEscape='true' />",
				    content:"<message:message code='alertDeleteStatuscannotbesetthroughModifyoption' javaScriptEscape='true' />",
				    type:"error",
				    afterClose: function() { 
				    $('#lstMappingStatus').chosen().trigger("liszt:activate");
				    document.getElementById('lstMappingStatus').focus(); }
				});
				return false;
			}
			if ((!(dbstatus == 0)) && (!(document.getElementById('lstMappingStatus').value == 0))){
				$.msgBox({
					title:"<message:message code='status' javaScriptEscape='true' />",
				    content:"<message:message code='alertModifyallowedonlyforActiveRecord' javaScriptEscape='true' />",
				    type:"error",
				    afterClose: function() { 
				    $('#lstMappingStatus').chosen().trigger("liszt:activate");
				    document.getElementById('lstMappingStatus').focus(); }
				});
				return false;
			}
			if(document.getElementById('lstRecordIndicatorPop').selectedItem && document.getElementById('lstRecordIndicatorPop').value == 2 
					&& document.getElementById('lstMappingStatus').selectedItem && (document.getElementById('lstMappingStatus').value == 1 
					|| document.getElementById('lstMappingStatus').value == 9 || document.getElementById('lstMappingStatus').value == 2)){
				document.getElementById('lstMappingStatus').focus();
				$.msgBox({
					title:"<message:message code='status' javaScriptEscape='true' />",
				    content:"<message:message code='alertOnlyactiverecordisallowedforAddPending' javaScriptEscape='true' />",
				    type:"error",
				    afterClose: function() { 
				    $('#lstMappingStatus').chosen().trigger("liszt:activate");
				    document.getElementById('lstMappingStatus').focus(); }
				});
				return false;
			}
			if(document.getElementById('lstRecordIndicatorPop').selectedItem && document.getElementById('lstRecordIndicatorPop').value == -1 
					&& document.getElementById('lstMappingStatus').value != 0){
				$.msgBox({
					title:"<message:message code='status' javaScriptEscape='true' />",
				    content:"<message:message code='alertAdditionofonlyactiverecordisallowed' javaScriptEscape='true' />",
				    type:"error",
				    afterClose: function() { 
				    $('#lstMappingStatus').chosen().trigger("liszt:activate");
				    document.getElementById('lstMappingStatus').focus(); }
				});
				return false;
		 }	
		disableKeyFields(false);
		if($('#txtExecutionSequence').val().includes(",")){
			$('#txtExecutionSequence').val($('#lstExecutionSequence').val());
		}
		fnCommentBox("Modify");
		  //fnSubmitForm("gmdModifyProgramScreenPop.html","frmGenericMappingDesign");
	  }
	}

	function fnCommentBox(clickAction){
		$('.savePopUp').attr('onClick',  "fnSavePopUp('"+clickAction+"')");
		$('.closePopUp').attr('onClick', "fnClosePopUp()");
		
		document.getElementById('lightcontentComment').style.display='block';
		$("#lightcontentComment" ).draggable({
	        containment: "body",
	        cursor: "move",
	        handle:".wowwindow-controlbarComm"
	    }); 
		$('body').append('<div id="commonOverlayComm" style="z-index:22 !important;"></div>');
		return false;
	}
	function fnSavePopUp(clickAction){
	var commentValue = document.getElementById('txtComment').value;	
	var symbol1 = "{@#, $@!, :!#, #@}";
	if(!stringHasValue(commentValue)){
		$.msgBox({
		    title:"Error",
		    content:"Please enter value for comment",
		    type:"error",
		    afterClose: function() {document.getElementById('txtComment').focus();}
		});
		return false;
	}else if(commentValue.includes("{@#") || commentValue.includes("$@!") 
				|| commentValue.includes(":!#") || commentValue.includes("#@}")){
			$.msgBox({
			    title:"Error",
			    content:symbol1+" - "+"These combinations are not allowed in comment",
			    type:"error",
			    afterClose: function() {document.getElementById('txtComment').focus();}
			});
			return false;
	}
		  $('body > #commonOverlayComm').remove();
		  document.getElementById('lightcontentComment').style.display='none';
		  $('#lightcontentComment > #commonOverlayComm').remove();
		  if(clickAction == "Modify"){
			  fnSubmitForm("gmdModifyProgramScreenPop.html","frmGenericMappingDesign");
		  }else if(clickAction == "Delete"){
			  fnSubmitForm("gmdDeleteProgramScreenPop.html","frmGenericMappingDesign");
		  }else if(clickAction == "AddVersion"){
			  fnSubmitForm("gmdAddVersionScreenPop.html","frmGenericMappingDesign");
		  }else{
			  fnSubmitForm("gmdAddProgramScreenPop.html","frmGenericMappingDesign");
		  }
		  return false;
		}
	function fnClosePopUp(){
		disableKeyFields(true);
		document.getElementById('txtComment').value="";
		$('#lightcontentComment > #commonOverlayComm').remove();
		$('body > #commonOverlayComm').remove();
		document.getElementById('lightcontentComment').style.display='none';
		return false;
	}
function fnDelete(){
	if(document.getElementById('txtExecutionSequence').value!=null && document.getElementById('txtExecutionSequence').value!="-1" && document.getElementById('txtExecutionSequence').value!=""){
		disableKeyFields(false);
		//document.getElementById('txtExecutionSequence').value = document.getElementById('lstExecutionSequence').value;
		fnCommentBox("Delete");
		// fnSubmitForm("gmdDeleteProgramScreenPop.html","frmGenericMappingDesign");
	}else if(document.getElementById('txtExecutionSequence').value==""){
	    disableKeyFields(false);
		fnCommentBox("Delete");
	    //fnSubmitForm("gmdDeleteProgramScreenPop.html","frmGenericMappingDesign");
	}else{
		$.msgBox({
		    title:"<message:message code='program' javaScriptEscape='true' />",
		    content:"<message:message code='pleaseEnterExistingExecutionSequence' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() {
		    	$('#lstExecutionSequence').chosen().trigger("liszt:activate");
			    document.getElementById('lstExecutionSequence').focus();
			    }
		});
		return false;
	}
}
function fnAddVersion(){
	disableKeyFields(false);
	fnCommentBox("AddVersion");
	// fnSubmitForm("gmdAddVersionScreenPop.html","frmGenericMappingDesign");
}
function fnApprove(){
	if(fnValidate()){
		fnSubmitForm("approveErrorCodes.html","frmGenericMappingDesign");
	}
}
function fnReject(){
	if(fnValidate()){
		fnSubmitForm("rejectErrorCodes.html","frmGenericMappingDesign");
	}
}
function fnSubmit(strcategoryvalue){
	var mydata='';
	document.getElementById('lightcontentreview').style.display='block';
	document.getElementById('fadecontentreview').style.display='block';	
	 if(ajx_req1){
		  	ajx_req1.abort();
	   	}
	    mydata = $("form#frmGenericMappingDesign").serialize();
	    mydata=mydata+'&clickStatus='+strcategoryvalue;
	  var act;
	  if(strcategoryvalue == "Modify"){
  		act="gmdModifyProgramScreenPop.html";
  	  }else if(strcategoryvalue == "Delete"){
  		act="gmdDeleteProgramScreenPop.html";
  	  }else if(strcategoryvalue == "AddVersion"){
  		act="gmdAddVersionScreenPop.html";
  	  }else{
  	   	act="gmdAddProgramScreenPop.html";
  	  }
  	     $('.slidingDiv1').html('<img class="ajax-loader" src="images/loading.png"/>');
		 fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({
	            type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	            url: act+queryString,
	            data: mydata,
	            beforeSend: function (){
            		 showProgressBar();
         	  }, complete: function (){
		          	hideProgressBar();
		        	document.getElementById('lightcontentreview').style.display='block';
					document.getElementById('fadecontentreview').style.display='block';
					$('#lstMappingStatus').chosen().trigger("liszt:activate"); 
					$('#lstExecutionSequence').chosen().trigger("liszt:activate"); 
        	  },
	            success: function(response, textStatus, xhr) {
	               $('#lightcontentreview').html(response);
	            },
	            error: function(xhr, textStatus, errorThrown) {
	    	 		$('#lightcontentreview').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound" javaScriptEscape="true" /></p>');
	            }
	        });
}

function fnSubmitPP(){
	var output=document.getElementById('lightcontent').innerHTML;
	sessionStorage.setItem("popup",output);
	disableKeyFields(false);
	fnSubmitForm("genericMappingDesignScreen.html","frmGenericMappingDesign");
}
function fnCommentReview(){
	var program = '';
	var saltToken = "<c:out value='${csrfPreventionSalt}'/>"
	if(document.getElementById('txtProgram')){
		program=document.getElementById('txtProgram').value;
	}
	var queryString='';
		queryString =$("#frmGenericMappingDesign").serialize();
		queryString=queryString+'&program='+program;
		queryString=queryString+'&csrfPreventionSalt='+saltToken
	   // document.getElementById('lightcontentreview').style.display='block';	
	
    if(ajx_req1){
	  	ajx_req1.abort();
   	}
    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'gmdCommentsReviewPop.html',
	 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	 	  data:queryString,
	 	  beforeSend: function (){ 
	 	  		document.getElementById('lightcontentreview').style.display='none';
				document.getElementById('fadecontentreview').style.display='none';	
      			showProgressBar();
   	 	  },complete: function (){ 
	          	hideProgressBar();
	        	 document.getElementById('lightcontentreview').style.display='block';
				document.getElementById('fadecontentreview').style.display='block';		
				var w=$('#center').parent().width();
				var aw=(w-746)/2;
				$('.white_overlaycontentPop').css('left',aw);
				$('.white_overlaycontentPop').css('right',aw); 
				if(table){
 	 				if(table.length>0){
 	 					table.fnAdjustColumnSizing(false);
 	 					var t = setTimeout(function () { table.fnAdjustColumnSizing(false);}, 100);
 	 				}
 	 			}
  	  	  },success: function(output) {
		 	 if(output!="" && output!="0"){
			 	  $('#lightcontentreview').html(output);
			 	 $('#lightcontentPop').append('<div id="commonOverlay" style="z-index:20 !important;"></div>'); 
		      }else{
		 		   $('#lightcontentreview').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/></p>');
		 		 $('#lightcontentPop').append('<div id="commonOverlay" style="z-index:20 !important;"></div>'); 
		      }
 			}
	  });
} 
(function(){
    var previous;
    $('#lstDml').on('focus', function () {
        previous = this.value;	//Store earlier value
        document.getElementById('txtDml'+previous).value=document.getElementById('txtDml').value;
        document.getElementById('lstFatalFlag'+previous).value=document.getElementById('lstFatalFlag').value;
		document.getElementById('lstLogTextFlag'+previous).value=document.getElementById('lstLogTextFlag').value;
		document.getElementById('lstDmlStatus'+previous).value=document.getElementById('lstDmlStatus').value;
    }).change(function() {
		var id=this.id;
		
		var currentDml=document.getElementById(id).value;
		//alert(currentDml);
		if(stringHasValue(document.getElementById('txtDml'+currentDml).value) && document.getElementById('txtDml'+currentDml).value!=null){
			//alert(document.getElementById('txtDml'+currentDml).value);
			document.getElementById('txtDml').value=document.getElementById('txtDml'+currentDml).value;
		}else{
			document.getElementById('txtDml').value="";
		}
		document.getElementById('lstFatalFlag').value=document.getElementById('lstFatalFlag'+currentDml).value;
		$('#lstFatalFlag').trigger("liszt:updated");
		document.getElementById('lstLogTextFlag').value=document.getElementById('lstLogTextFlag'+currentDml).value;
		$('#lstLogTextFlag').trigger("liszt:updated");
		document.getElementById('lstDmlStatus').value=document.getElementById('lstDmlStatus'+currentDml).value;
		$('#lstDmlStatus').trigger("liszt:updated");
    });
})();
function fnDMLRefresh(){
	var refVal = $('#lstDml').val();
	document.getElementById('txtDml').value=document.getElementById('aTxtDml'+refVal).value;
	document.getElementById('lstFatalFlag').value=document.getElementById('aLstFatalFlag'+refVal).value;
	$('#lstFatalFlag').trigger("liszt:updated");
	document.getElementById('lstLogTextFlag').value=document.getElementById('aLstLogTextFlag'+refVal).value;
	$('#lstLogTextFlag').trigger("liszt:updated");
	document.getElementById('lstDmlStatus').value=document.getElementById('aLstDmlStatus'+refVal).value;
	$('#lstDmlStatus').trigger("liszt:updated");
}
function fnProgram(txtProgram,txtProgramDesc,title){
	var program = $('#txtProgram').val();
	var query = " Select PROGRAM, PROGRAM_DESCRIPTION from ( "+
				" SELECT Distinct PROGRAM, PROGRAM_DESCRIPTION FROM PROGRAMS WHERE PROGRAM_STATUS = 0 AND PROGRAM_TYPE='MODULE' and PROGRAM_ATTRIBUTE_1='Y' "+
				" Union "+
				" Select Distinct Program,concat((Program),(case when EXECUTION_TYPE = 'PRCMAIN' then ' - Generic Procedure'  else  ' - Generic Build' end)) program_desc 	From Generic_Build_Mappings t1 where EXECUTION_TYPE = 'PRCMAIN' "+
				" and not exists (select 'x' from programs t2 where t2.program = t1.program)) t1";
		if(program!= null && stringHasValue(program)){
			query =  query+" Where PROGRAM LIKE ___"+program+"---!";
		}
		query =  query+" ORDER BY PROGRAM ";
	fnQueryString(txtProgram,'',txtProgramDesc, "<message:message code='program'/>", "<message:message code='description'/>", '', title, query, 2,'PROGRAM_DESCRIPTION');
}
function fnSequenace(txtExecutionSequence,txtCountry,title){
	var executionSequence = $('#txtExecutionSequence').val();
	var country = $('#txtCountry').val();
	var leBook = $('#txtLeBook').val();
	var program = $('#txtProgram').val();
	var query = " select distinct EXECUTION_SEQUENCE,Program FROM GENERIC_BUILD_MAPPINGS WHERE MAPPING_STATUS = 0 ";
	if(executionSequence!= null && stringHasValue(executionSequence))
	{
		query =  query+" AND EXECUTION_SEQUENCE LIKE ___"+executionSequence+"---! ";
	}
	if(stringHasValue(leBook))
	{
		query =  query+" AND LE_BOOK LIKE ___"+leBook+"---! ";
	}
	if(stringHasValue(country))
	{
		query =  query+" AND COUNTRY LIKE ___"+country+"---! ";
	}
	if(stringHasValue(program))
	{
		query =  query+" AND PROGRAM LIKE ___"+program+"---! ";
	}
	query =  query+" ORDER BY EXECUTION_SEQUENCE ";
	fnQueryString(txtExecutionSequence,'Y','txtCountry', "Execution Sequence", "<message:message code='program'/>", '', title, query, 1);
}
function fnValidatePromptDetails(){
	fnESChange();
}
function fnCurrentDmlIntoEffect(){
	var id="lstDml";
	var currentDml=document.getElementById(id).value;
	document.getElementById('txtDml'+currentDml).value=document.getElementById('txtDml').value;
	document.getElementById('lstFatalFlag'+currentDml).value=document.getElementById('lstFatalFlag').value;
	$('#lstFatalFlag').trigger("liszt:updated");
	document.getElementById('lstLogTextFlag'+currentDml).value=document.getElementById('lstLogTextFlag').value;
	$('#lstLogTextFlag').trigger("liszt:updated");
	document.getElementById('lstDmlStatus'+currentDml).value=document.getElementById('lstDmlStatus').value;
	$('#lstDmlStatus').trigger("liszt:updated");
}
function isNumberKey(evt){
	   var charCode = (evt.which) ? evt.which : evt.keyCode; 
	   return charCode >= 48 && charCode <= 57;
	}
	function checkBoxDisableNo(chkObj){
		   var name = chkObj.id;
		   document.getElementById(name).value="";
		   document.getElementById(name).value="Y";
	}
	function checkBoxDisableYes(chkObj){
		var name = chkObj.id;
		document.getElementById(name).value="";
		document.getElementById(name).value="N";
	}
	function fnClearCountry(){
		if(!stringHasValue(document.getElementById('txtLeBook').value)){
			document.getElementById('txtCountry').value = "";	
		}
		if(!stringHasValue(document.getElementById('txtCountry').value)){
			document.getElementById('txtLeBook').value = "";	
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
  <form  action="post" name="frmGenericMappingDesign" id="frmGenericMappingDesign">
<input type="hidden" id="popup" name="popup"/> 
	<input type="hidden" id="idPreviousActionType" name="previousActionType"/>
	<input type="hidden" name="txtExecutionSequence" value="<%=vObjMain.getExecutionSequence()%>"/> 
	<input type="hidden" name="dateCreation" value="<%=vObjMain.getDateCreation()%>"/> 
	<input type="hidden" name="templateName" value="<%=vObjMain.getTemplateName()%>"/> 
 	<input type="hidden" name="dateLastModified" value="<%=vObjMain.getDateLastModified()%>"/> 
	<input type="hidden" name="maker" value="<%=vObjMain.getMaker()%>"/>
	<input type="hidden" name="verifier" value="<%=vObjMain.getVerifier()%>"/>
	<input type="hidden" name="currentPage" id="txtCurrentPage" value="<%=vObjMain.getCurrentPage() %>"/>
	<input type="hidden" name="totalRows" id="txtTotalRows" value="<%=vObjMain.getTotalRows() %>"/>
	<input type="hidden" name="internalStatus" id="txtInternalStatus" value="<%=vObjMain.getInternalStatus() %>"/>
	<input type="hidden" name="dml1" id="txtDml1" value="<%=ValidationUtil.isValid(vObjMain.getDml1())?vObjMain.getDml1().replaceAll("\n", "").replaceAll("\r", "").replaceAll("\"", ""):""%>"/>
	<input type="hidden" name="dml2" id="txtDml2" value="<%=ValidationUtil.isValid(vObjMain.getDml2())?vObjMain.getDml2().replaceAll("\n", "").replaceAll("\r", "").replaceAll("\"", ""):""%>"/>
	<input type="hidden" name="dml3" id="txtDml3" value="<%=ValidationUtil.isValid(vObjMain.getDml3())?vObjMain.getDml3().replaceAll("\n", "").replaceAll("\r", "").replaceAll("\"", ""):""%>"/>
	<input type="hidden" name="dml4" id="txtDml4" value="<%=ValidationUtil.isValid(vObjMain.getDml4())?vObjMain.getDml4().replaceAll("\n", "").replaceAll("\r", "").replaceAll("\"", ""):""%>"/>
	<input type="hidden" name="dml5" id="txtDml5" value="<%=ValidationUtil.isValid(vObjMain.getDml5())?vObjMain.getDml5().replaceAll("\n", "").replaceAll("\r", "").replaceAll("\"", ""):""%>"/>
	<input type="hidden" name="dml6" id="txtDml6" value="<%=ValidationUtil.isValid(vObjMain.getDml6())?vObjMain.getDml6().replaceAll("\n", "").replaceAll("\r", "").replaceAll("\"", ""):""%>"/>
	<input type="hidden" name="dml7" id="txtDml7" value="<%=ValidationUtil.isValid(vObjMain.getDml7())?vObjMain.getDml7().replaceAll("\n", "").replaceAll("\r", "").replaceAll("\"", ""):""%>"/>
	<input type="hidden" name="dml8" id="txtDml8" value="<%=ValidationUtil.isValid(vObjMain.getDml8())?vObjMain.getDml8().replaceAll("\n", "").replaceAll("\r", "").replaceAll("\"", ""):""%>"/>
	<input type="hidden" name="dml9" id="txtDml9" value="<%=ValidationUtil.isValid(vObjMain.getDml9())?vObjMain.getDml9().replaceAll("\n", "").replaceAll("\r", "").replaceAll("\"", ""):""%>"/>
	<input type="hidden" name="dml10" id="txtDml10" value="<%=ValidationUtil.isValid(vObjMain.getDml10())?vObjMain.getDml10().replaceAll("\n", "").replaceAll("\r", "").replaceAll("\"", ""):""%>"/>
	<input type="hidden" id="aTxtDml1" value="<%=ValidationUtil.isValid(vObjMain.getDml1())?vObjMain.getDml1().replaceAll("\n", "").replaceAll("\r", "").replaceAll("\"", ""):""%>"/>
	<input type="hidden" id="aTxtDml2" value="<%=ValidationUtil.isValid(vObjMain.getDml2())?vObjMain.getDml2().replaceAll("\n", "").replaceAll("\r", "").replaceAll("\"", ""):""%>"/>
	<input type="hidden" id="aTxtDml3" value="<%=ValidationUtil.isValid(vObjMain.getDml3())?vObjMain.getDml3().replaceAll("\n", "").replaceAll("\r", "").replaceAll("\"", ""):""%>"/>
	<input type="hidden" id="aTxtDml4" value="<%=ValidationUtil.isValid(vObjMain.getDml4())?vObjMain.getDml4().replaceAll("\n", "").replaceAll("\r", "").replaceAll("\"", ""):""%>"/>
	<input type="hidden" id="aTxtDml5" value="<%=ValidationUtil.isValid(vObjMain.getDml5())?vObjMain.getDml5().replaceAll("\n", "").replaceAll("\r", "").replaceAll("\"", ""):""%>"/>
	<input type="hidden" id="aTxtDml6" value="<%=ValidationUtil.isValid(vObjMain.getDml6())?vObjMain.getDml6().replaceAll("\n", "").replaceAll("\r", "").replaceAll("\"", ""):""%>"/>
	<input type="hidden" id="aTxtDml7" value="<%=ValidationUtil.isValid(vObjMain.getDml7())?vObjMain.getDml7().replaceAll("\n", "").replaceAll("\r", "").replaceAll("\"", ""):""%>"/>
	<input type="hidden" id="aTxtDml8" value="<%=ValidationUtil.isValid(vObjMain.getDml8())?vObjMain.getDml8().replaceAll("\n", "").replaceAll("\r", "").replaceAll("\"", ""):""%>"/>
	<input type="hidden" id="aTxtDml9" value="<%=ValidationUtil.isValid(vObjMain.getDml9())?vObjMain.getDml9().replaceAll("\n", "").replaceAll("\r", "").replaceAll("\"", ""):""%>"/>
	<input type="hidden" id="aTxtDml10" value="<%=ValidationUtil.isValid(vObjMain.getDml10())?vObjMain.getDml10().replaceAll("\n", "").replaceAll("\r", "").replaceAll("\"", ""):""%>"/>
	
	
	<input type="hidden" name="fatalFlag1" id="lstFatalFlag1" value="<%=vObjMain.getFatalFlag1()%>"/>
	<input type="hidden" name="fatalFlag2" id="lstFatalFlag2" value="<%=vObjMain.getFatalFlag2()%>"/>
	<input type="hidden" name="fatalFlag3" id="lstFatalFlag3" value="<%=vObjMain.getFatalFlag3()%>"/>
	<input type="hidden" name="fatalFlag4" id="lstFatalFlag4" value="<%=vObjMain.getFatalFlag4()%>"/>
	<input type="hidden" name="fatalFlag5" id="lstFatalFlag5" value="<%=vObjMain.getFatalFlag5()%>"/>
	<input type="hidden" name="fatalFlag6" id="lstFatalFlag6" value="<%=vObjMain.getFatalFlag6()%>"/>
	<input type="hidden" name="fatalFlag7" id="lstFatalFlag7" value="<%=vObjMain.getFatalFlag7()%>"/>
	<input type="hidden" name="fatalFlag8" id="lstFatalFlag8" value="<%=vObjMain.getFatalFlag8()%>"/>
	<input type="hidden" name="fatalFlag9" id="lstFatalFlag9" value="<%=vObjMain.getFatalFlag9()%>"/>
	<input type="hidden" name="fatalFlag10" id="lstFatalFlag10" value="<%=vObjMain.getFatalFlag10()%>"/>
	<input type="hidden" id="aLstFatalFlag1" value="<%=vObjMain.getFatalFlag1()%>"/>
	<input type="hidden" id="aLstFatalFlag2" value="<%=vObjMain.getFatalFlag2()%>"/>
	<input type="hidden" id="aLstFatalFlag3" value="<%=vObjMain.getFatalFlag3()%>"/>
	<input type="hidden" id="aLstFatalFlag4" value="<%=vObjMain.getFatalFlag4()%>"/>
	<input type="hidden" id="aLstFatalFlag5" value="<%=vObjMain.getFatalFlag5()%>"/>
	<input type="hidden" id="aLstFatalFlag6" value="<%=vObjMain.getFatalFlag6()%>"/>
	<input type="hidden" id="aLstFatalFlag7" value="<%=vObjMain.getFatalFlag7()%>"/>
	<input type="hidden" id="aLstFatalFlag8" value="<%=vObjMain.getFatalFlag8()%>"/>
	<input type="hidden" id="aLstFatalFlag9" value="<%=vObjMain.getFatalFlag9()%>"/>
	<input type="hidden" id="aLstFatalFlag10" value="<%=vObjMain.getFatalFlag10()%>"/>
	
	<input type="hidden" name="logTextFlag1" id="lstLogTextFlag1" value="<%=vObjMain.getLogTextFlag1()%>"/>
	<input type="hidden" name="logTextFlag2" id="lstLogTextFlag2" value="<%=vObjMain.getLogTextFlag2()%>"/>
	<input type="hidden" name="logTextFlag3" id="lstLogTextFlag3" value="<%=vObjMain.getLogTextFlag3()%>"/>
	<input type="hidden" name="logTextFlag4" id="lstLogTextFlag4" value="<%=vObjMain.getLogTextFlag4()%>"/>
	<input type="hidden" name="logTextFlag5" id="lstLogTextFlag5" value="<%=vObjMain.getLogTextFlag5()%>"/>
	<input type="hidden" name="logTextFlag6" id="lstLogTextFlag6" value="<%=vObjMain.getLogTextFlag6()%>"/>
	<input type="hidden" name="logTextFlag7" id="lstLogTextFlag7" value="<%=vObjMain.getLogTextFlag7()%>"/>
	<input type="hidden" name="logTextFlag8" id="lstLogTextFlag8" value="<%=vObjMain.getLogTextFlag8()%>"/>
	<input type="hidden" name="logTextFlag9" id="lstLogTextFlag9" value="<%=vObjMain.getLogTextFlag9()%>"/>
	<input type="hidden" name="logTextFlag10" id="lstLogTextFlag10" value="<%=vObjMain.getLogTextFlag10()%>"/>
	<input type="hidden" id="aLstLogTextFlag1" value="<%=vObjMain.getLogTextFlag1()%>"/>
	<input type="hidden" id="aLstLogTextFlag2" value="<%=vObjMain.getLogTextFlag2()%>"/>
	<input type="hidden" id="aLstLogTextFlag3" value="<%=vObjMain.getLogTextFlag3()%>"/>
	<input type="hidden" id="aLstLogTextFlag4" value="<%=vObjMain.getLogTextFlag4()%>"/>
	<input type="hidden" id="aLstLogTextFlag5" value="<%=vObjMain.getLogTextFlag5()%>"/>
	<input type="hidden" id="aLstLogTextFlag6" value="<%=vObjMain.getLogTextFlag6()%>"/>
	<input type="hidden" id="aLstLogTextFlag7" value="<%=vObjMain.getLogTextFlag7()%>"/>
	<input type="hidden" id="aLstLogTextFlag8" value="<%=vObjMain.getLogTextFlag8()%>"/>
	<input type="hidden" id="aLstLogTextFlag9" value="<%=vObjMain.getLogTextFlag9()%>"/>
	<input type="hidden" id="aLstLogTextFlag10" value="<%=vObjMain.getLogTextFlag10()%>"/>
	
	<input type="hidden" name="dmlStatus1" id="lstDmlStatus1" value="<%=vObjMain.getDmlStatus1()%>"/>
	<input type="hidden" name="dmlStatus2" id="lstDmlStatus2" value="<%=vObjMain.getDmlStatus2()%>"/>
	<input type="hidden" name="dmlStatus3" id="lstDmlStatus3" value="<%=vObjMain.getDmlStatus3()%>"/>
	<input type="hidden" name="dmlStatus4" id="lstDmlStatus4" value="<%=vObjMain.getDmlStatus4()%>"/>
	<input type="hidden" name="dmlStatus5" id="lstDmlStatus5" value="<%=vObjMain.getDmlStatus5()%>"/>
	<input type="hidden" name="dmlStatus6" id="lstDmlStatus6" value="<%=vObjMain.getDmlStatus6()%>"/>
	<input type="hidden" name="dmlStatus7" id="lstDmlStatus7" value="<%=vObjMain.getDmlStatus7()%>"/>
	<input type="hidden" name="dmlStatus8" id="lstDmlStatus8" value="<%=vObjMain.getDmlStatus8()%>"/>
	<input type="hidden" name="dmlStatus9" id="lstDmlStatus9" value="<%=vObjMain.getDmlStatus9()%>"/>
	<input type="hidden" name="dmlStatus10" id="lstDmlStatus10" value="<%=vObjMain.getDmlStatus10()%>"/>
	<input type="hidden" id="aLstDmlStatus1" value="<%=vObjMain.getDmlStatus1()%>"/>
	<input type="hidden" id="aLstDmlStatus2" value="<%=vObjMain.getDmlStatus2()%>"/>
	<input type="hidden" id="aLstDmlStatus3" value="<%=vObjMain.getDmlStatus3()%>"/>
	<input type="hidden" id="aLstDmlStatus4" value="<%=vObjMain.getDmlStatus4()%>"/>
	<input type="hidden" id="aLstDmlStatus5" value="<%=vObjMain.getDmlStatus5()%>"/>
	<input type="hidden" id="aLstDmlStatus6" value="<%=vObjMain.getDmlStatus6()%>"/>
	<input type="hidden" id="aLstDmlStatus7" value="<%=vObjMain.getDmlStatus7()%>"/>
	<input type="hidden" id="aLstDmlStatus8" value="<%=vObjMain.getDmlStatus8()%>"/>
	<input type="hidden" id="aLstDmlStatus9" value="<%=vObjMain.getDmlStatus9()%>"/>
	<input type="hidden" id="aLstDmlStatus10" value="<%=vObjMain.getDmlStatus10()%>"/>
	<input type="hidden" id="copyProgram" value=""/>
	<input type="hidden" id="copyExecutionSequence" value=""/>
	<input type="hidden" name="commentVersion" id="txtCommentVersion" value="<%=vObjMain.getCommentVersion()%>"/>
	
	<input type="hidden" name="oldMainQuery" value="<%=ValidationUtil.isValid(vObjMain.getMainQuery())?vObjMain.getMainQuery():""%>"/>
	<input type="hidden" name="oldExecutionType" value="<%=ValidationUtil.isValid(vObjMain.getExecutionType())?vObjMain.getExecutionType():""%>"/>
	<input type="hidden" name="oldExecutionSequence" value="<%=ValidationUtil.isValid(vObjMain.getExecutionSequence())?vObjMain.getExecutionSequence():""%>"/>
	<input type="hidden" name="oldCommitFlag" value="<%=ValidationUtil.isValid(vObjMain.getCommitFlag())?vObjMain.getCommitFlag():""%>"/>
	
	<input type="hidden" name="oldDml1" value="<%=ValidationUtil.isValid(vObjMain.getDml1())?vObjMain.getDml1().replaceAll("\n", "").replaceAll("\r", "").replaceAll("\"", ""):""%>"/>
	<input type="hidden" name="oldDml2" value="<%=ValidationUtil.isValid(vObjMain.getDml2())?vObjMain.getDml2().replaceAll("\n", "").replaceAll("\r", "").replaceAll("\"", ""):""%>"/>
	<input type="hidden" name="oldDml3" value="<%=ValidationUtil.isValid(vObjMain.getDml3())?vObjMain.getDml3().replaceAll("\n", "").replaceAll("\r", "").replaceAll("\"", ""):""%>"/>
	<input type="hidden" name="oldDml4" value="<%=ValidationUtil.isValid(vObjMain.getDml4())?vObjMain.getDml4().replaceAll("\n", "").replaceAll("\r", "").replaceAll("\"", ""):""%>"/>
	<input type="hidden" name="oldDml5" value="<%=ValidationUtil.isValid(vObjMain.getDml5())?vObjMain.getDml5().replaceAll("\n", "").replaceAll("\r", "").replaceAll("\"", ""):""%>"/>
	<input type="hidden" name="oldDml6" value="<%=ValidationUtil.isValid(vObjMain.getDml6())?vObjMain.getDml6().replaceAll("\n", "").replaceAll("\r", "").replaceAll("\"", ""):""%>"/>
	<input type="hidden" name="oldDml7" value="<%=ValidationUtil.isValid(vObjMain.getDml7())?vObjMain.getDml7().replaceAll("\n", "").replaceAll("\r", "").replaceAll("\"", ""):""%>"/>
	<input type="hidden" name="oldDml8" value="<%=ValidationUtil.isValid(vObjMain.getDml8())?vObjMain.getDml8().replaceAll("\n", "").replaceAll("\r", "").replaceAll("\"", ""):""%>"/>
	<input type="hidden" name="oldDml9" value="<%=ValidationUtil.isValid(vObjMain.getDml9())?vObjMain.getDml9().replaceAll("\n", "").replaceAll("\r", "").replaceAll("\"", ""):""%>"/>
	<input type="hidden" name="oldDml10" value="<%=ValidationUtil.isValid(vObjMain.getDml10())?vObjMain.getDml10().replaceAll("\n", "").replaceAll("\r", "").replaceAll("\"", ""):""%>"/>
	
	<input type="hidden" name="oldFatalFlag1" value="<%=ValidationUtil.isValid(vObjMain.getFatalFlag1())?vObjMain.getFatalFlag1():""%>"/>
	<input type="hidden" name="oldFatalFlag2" value="<%=ValidationUtil.isValid(vObjMain.getFatalFlag2())?vObjMain.getFatalFlag2():""%>"/>
	<input type="hidden" name="oldFatalFlag3" value="<%=ValidationUtil.isValid(vObjMain.getFatalFlag3())?vObjMain.getFatalFlag3():""%>"/>
	<input type="hidden" name="oldFatalFlag4" value="<%=ValidationUtil.isValid(vObjMain.getFatalFlag4())?vObjMain.getFatalFlag4():""%>"/>
	<input type="hidden" name="oldFatalFlag5" value="<%=ValidationUtil.isValid(vObjMain.getFatalFlag5())?vObjMain.getFatalFlag5():""%>"/>
	<input type="hidden" name="oldFatalFlag6" value="<%=ValidationUtil.isValid(vObjMain.getFatalFlag6())?vObjMain.getFatalFlag6():""%>"/>
	<input type="hidden" name="oldFatalFlag7" value="<%=ValidationUtil.isValid(vObjMain.getFatalFlag7())?vObjMain.getFatalFlag7():""%>"/>
	<input type="hidden" name="oldFatalFlag8" value="<%=ValidationUtil.isValid(vObjMain.getFatalFlag8())?vObjMain.getFatalFlag8():""%>"/>
	<input type="hidden" name="oldFatalFlag9" value="<%=ValidationUtil.isValid(vObjMain.getFatalFlag9())?vObjMain.getFatalFlag9():""%>"/>
	<input type="hidden" name="oldFatalFlag10" value="<%=ValidationUtil.isValid(vObjMain.getFatalFlag10())?vObjMain.getFatalFlag10():""%>"/>
	
	<input type="hidden" name="oldLogTextFlag1" value="<%=ValidationUtil.isValid(vObjMain.getLogTextFlag1())?vObjMain.getLogTextFlag1():""%>"/>
	<input type="hidden" name="oldLogTextFlag2" value="<%=ValidationUtil.isValid(vObjMain.getLogTextFlag2())?vObjMain.getLogTextFlag2():""%>"/>
	<input type="hidden" name="oldLogTextFlag3" value="<%=ValidationUtil.isValid(vObjMain.getLogTextFlag3())?vObjMain.getLogTextFlag3():""%>"/>
	<input type="hidden" name="oldLogTextFlag4" value="<%=ValidationUtil.isValid(vObjMain.getLogTextFlag4())?vObjMain.getLogTextFlag4():""%>"/>
	<input type="hidden" name="oldLogTextFlag5" value="<%=ValidationUtil.isValid(vObjMain.getLogTextFlag5())?vObjMain.getLogTextFlag5():""%>"/>
	<input type="hidden" name="oldLogTextFlag6" value="<%=ValidationUtil.isValid(vObjMain.getLogTextFlag6())?vObjMain.getLogTextFlag6():""%>"/>
	<input type="hidden" name="oldLogTextFlag7" value="<%=ValidationUtil.isValid(vObjMain.getLogTextFlag7())?vObjMain.getLogTextFlag7():""%>"/>
	<input type="hidden" name="oldLogTextFlag8" value="<%=ValidationUtil.isValid(vObjMain.getLogTextFlag8())?vObjMain.getLogTextFlag8():""%>"/>
	<input type="hidden" name="oldLogTextFlag9" value="<%=ValidationUtil.isValid(vObjMain.getLogTextFlag9())?vObjMain.getLogTextFlag9():""%>"/>
	<input type="hidden" name="oldLogTextFlag10" value="<%=ValidationUtil.isValid(vObjMain.getLogTextFlag10())?vObjMain.getLogTextFlag10():""%>"/>
	
	<input type="hidden" name="oldDmlStatus1" value="<%=ValidationUtil.isValid(vObjMain.getDmlStatus1())?vObjMain.getDmlStatus1():""%>"/>
	<input type="hidden" name="oldDmlStatus2" value="<%=ValidationUtil.isValid(vObjMain.getDmlStatus2())?vObjMain.getDmlStatus2():""%>"/>
	<input type="hidden" name="oldDmlStatus3" value="<%=ValidationUtil.isValid(vObjMain.getDmlStatus3())?vObjMain.getDmlStatus3():""%>"/>
	<input type="hidden" name="oldDmlStatus4" value="<%=ValidationUtil.isValid(vObjMain.getDmlStatus4())?vObjMain.getDmlStatus4():""%>"/>
	<input type="hidden" name="oldDmlStatus5" value="<%=ValidationUtil.isValid(vObjMain.getDmlStatus5())?vObjMain.getDmlStatus5():""%>"/>
	<input type="hidden" name="oldDmlStatus6" value="<%=ValidationUtil.isValid(vObjMain.getDmlStatus6())?vObjMain.getDmlStatus6():""%>"/>
	<input type="hidden" name="oldDmlStatus7" value="<%=ValidationUtil.isValid(vObjMain.getDmlStatus7())?vObjMain.getDmlStatus7():""%>"/>
	<input type="hidden" name="oldDmlStatus8" value="<%=ValidationUtil.isValid(vObjMain.getDmlStatus8())?vObjMain.getDmlStatus8():""%>"/>
	<input type="hidden" name="oldDmlStatus9" value="<%=ValidationUtil.isValid(vObjMain.getDmlStatus9())?vObjMain.getDmlStatus9():""%>"/>
	<input type="hidden" name="oldDmlStatus10" value="<%=ValidationUtil.isValid(vObjMain.getDmlStatus10())?vObjMain.getDmlStatus10():""%>"/>
	
	<input type="hidden" name="lebDescription" id="txtLebDescriptionProgram" value="<%=ValidationUtil.isValid(vObjMain.getLebDescription())?vObjMain.getLebDescription():""%>"/>
	<input type="hidden" id="txtProgramCheck" name="programCheck" value="<%=vObjMain.isProgramCheck()%>"/>
	<input type="hidden" name="csrfPreventionSalt" id="txtCsrfPreventionSalt" value="<c:out value='${csrfPreventionSalt}'/>"/>
	<div class="slidingDivPop" style="display: block;padding-top:0px !important;padding-bottom:0px !important;width:auto;">
	 <table border="0"  id="tableID"  width="100%" cellpadding="0" cellspacing="10" style="padding:0px 0px 0px 0px !important;">
	<tr>
		<td nowrap><message:message code="recordIndicator" /></td>
		<td>
			<select class='chosen-select' name="recordIndicator" id="lstRecordIndicatorPop" style="width:160px;">
				<option value="-1"><message:message code="select"/></option>
				<% for (Ctr = 0; Ctr < programRecordIndicatorAL.size(); Ctr++){
					vObjNumTab = (NumSubTabVb) programRecordIndicatorAL.get(Ctr);
					if (vObjMain.getRecordIndicator()== vObjNumTab.getNumSubTab()){%>
						<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
					<%}else{%>
				<option value = "<%=vObjNumTab.getNumSubTab()%>" > <%=vObjNumTab.getDescription().trim()%></option>
				<%}}%>
			</select>
		</td>
		<td nowrap><message:message code="status" /></td>
		<td>
			<select class='chosen-select'  name="mappingStatus" id="lstMappingStatus" style="width:160px;">
				<option value="-1"><message:message code="select"/></option>
				<% for (Ctr = 0; Ctr < programStatusAL.size(); Ctr++){
					vObjNumTab = (NumSubTabVb) programStatusAL.get(Ctr);
					if (vObjMain.getMappingStatus()== vObjNumTab.getNumSubTab()){%>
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
			<input type="text" style="width: 151px;text-transform: uppercase"  autocomplete="off" size="25" 
			onblur="return fnEnterAlphaNumber(event, this);" onKeypress="return fnEnterAlphaNumber(event, this);"
			maxlength="2" value="<%=vObjMain.getCountry()%>" id="txtCountry" name="country" class=" x-form-text x-form-field">
			<img src="images/nav_screen_23.png" id="imgCountry" class="magimg" onblur='fnClearCountry()' onclick="fnCountryLeBook('txtCountry', 'txtLeBook', '', '<message:message code='countryLEBook' />')" />
		 </td>
		 <td nowrap id="tdID"><message:message code="leBook" />&nbsp;<span style="color:red;">*</span></td>
		 <td id="tdID" nowrap class="clsLeBook">
		 	<input type="text" onpaste="return fnPaste(this);" style="text-transform: uppercase" autocomplete="off" size="25" 
			onkeypress="return blockNonNumbers(this, event, false, false);" onKeyUp="blockNonNumbers(this, event, false, false);" 
			maxlength="2" value="<%=vObjMain.getLeBook()%>" id="txtLeBook" name="leBook" class=" x-form-text x-form-field">
			<img src="images/nav_screen_23.png" id="imgLeBook" class="magimg" onblur='fnClearCountry()' onclick="fnCountryLeBook('txtCountry', 'txtLeBook', '', '<message:message code='countryLEBook' />')" />
			<%-- <a class="msgButton" style="text-align: center;cursor: pointer;text-decoration: none;" onclick="fnESChange();" href="#"><message:message code="ok"/></a> --%>
		</td>
		<td nowrap="nowrap" style="padding-right: 5px;padding-left: 5px;"><message:message code="program" />&nbsp;<span style="color:red;">*</span>												
						</td>
		<td>
			<input type="text" style="width:100px; text-transform: uppercase" autocomplete="off" size="25" 
			onBlur="fnEnterAlphaNumberSpecialChars(event, this,'_');fnTrimText()" onkeyup="return fnEnterAlphaNumber(event, this);" 
			onkeypress="return fnEnterAlphaNumberSpecialChars(event, this,'_');" maxlength="20" value="<%=vObjMain.getProgram()%>" id="txtProgram" name="program" class=" x-form-text x-form-field">
			<img src="images/nav_screen_23.png" id="imgProgram" class="magimg" onclick="fnProgram('txtProgram','', '<message:message code='program' />')"/>
		</td> 
	</tr>
	<tr>
		<td colspan="6"><hr id="hrcol"></td>
	</tr>
	<tr>
		<td colspan="6">
			<table style="width:100%;">
				<tbody>
					<tr>
						 <td nowrap style="padding-right: 20px;"><message:message code="executionSequence" />&nbsp;<span style="color:red;">*</span></td>
						<td nowrap class="clsExecutionSequence">
							<input type="text" style="width:100px; text-transform: uppercase" autocomplete="off" size="25" 
							onBlur="fnEnterAlphaNumberSpecialChars(event, this,'_.');fnTrimText()" onkeyup="return fnEnterAlphaNumber(event, this);" 
							onkeypress="return fnEnterAlphaNumberSpecialChars(event, this,'_');" maxlength="20" value="<%=vObjMain.getExecutionSequence()%>" id="txtExecutionSequence" name="executionSequence" class=" x-form-text x-form-field">
							<img src="images/nav_screen_23.png" id="imgSequence" class="magimg" onclick="fnSequenace('txtExecutionSequence','', 'Execution Sequence')"/>
						</td> 
						<td nowrap style="padding-right: 20px;padding-left: 60px;" id="tdID"><message:message code="executionType" /></td>
						<td>
							<select  name="executionType" id="lstExecutionType" style="width:280px;" class='chosen-select'>
								<option  value="-1"><message:message code="select" /></option>
								<% for (Ctr = 0; Ctr < executionTypeArray.size(); Ctr++){
									   vObjAlphaTab = (AlphaSubTabVb) executionTypeArray.get(Ctr);
									if (vObjMain.getExecutionType().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
										<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
								<%}else{%>
										<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
								<%}}%>
							</select>
						</td>
						<td nowrap style="padding-right: 20px;padding-left: 60px;"><message:message code="commitFlag" /></td>
						<td> 
	       					<input type="radio" onClick="checkBoxDisableNo(this);" onChange="checkBoxDisableNo(this)" name="commitFlag" id="txtCommitFlag_yes" <%if("Y".equalsIgnoreCase(vObjMain.getCommitFlag())){ %>checked="checked" value="Y"<%}%>>
	       					<label for="txtCommitFlag_yes"><span></span><message:message code="yes"/></label>
       					 	<input type="radio" onClick="checkBoxDisableYes(this);" onChange="checkBoxDisableYes(this)" name="commitFlag" id="txtCommitFlag_no" <%if(!"Y".equalsIgnoreCase(vObjMain.getCommitFlag())){ %>checked="checked" value="N"<%}%>>
	        				<label for="txtCommitFlag_no"><span></span><message:message code="no"/></label>
						</td>
				    </tr>
			    </tbody>
		    </table>
	    </td>
	</tr>
	<tr>
		<td colspan="6"><hr id="hrcol"></td>
	</tr>
	<tr>
 		<td colspan="6">
		 <table style="width:100%;">
			<tbody>
				<tr>
					<td>
						<table style="width:100%;border-right: 1px solid rgba(179, 108, 115, 0.6) !important;">
		 				 <tbody>
		 					<tr>
			 					<td nowrap id="tdID"><message:message code="mainQuery"/></td>
									<td nowrap id="tdID" colspan="3" style="padding-right: 10px;padding-left: 20px;">
									<textarea name="mainQuery" onblur="fnTrimText()" class="txt" style="width :100%;height:290px;border: 1px solid #29abe1;font-color:#000;overflow: auto;border-width: 1px;" id="txtFilePattern" cols="85" rows="12"><%=vObjMain.getMainQuery()!=null?vObjMain.getMainQuery():""%></textarea>
								</td>
		 					</tr>
		 				</tbody>
		 			  </table>
					</td>
					<td>
 					  <table>
		 				<tbody>
		 					<tr>
								<td style="white-space:nowrap;width:75px;">
								</td>
								<td style="white-space:nowrap;">
								<select name="dml" id="lstDml" style="width:75px;" >
										<% for (Ctr = 1; Ctr < 11; Ctr++){%>
											<option value = "<%=Ctr%>" >DML<%=Ctr%></option>
										<%}%>
									</select>
								<img id="refImg" src="images/refresh_icon.png" title="<message:message code='refresh' />" onClick="fnDMLRefresh();" style="Cursor:pointer;"/></td>
								<td id="tdID" style="padding-left: 80px;"><message:message code="fatalFlag"/></td>
								<td id="tdID">
						 		<select  name="fatalFlag" id="lstFatalFlag" style="width:100%;" class='chosen-select'>
									<option  value="-1"><message:message code="select" /></option>
									<% for (Ctr = 0; Ctr < fatalFlagArray.size(); Ctr++){
										vObjAlphaTab = (AlphaSubTabVb) fatalFlagArray.get(Ctr);
										if (vObjMain.getExecutionType().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
											<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
										<%}else{%>
											<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
										<%}}%>
								</select>
								</td>
								</tr>
							    <tr>
								<td id="tdID"><message:message code="logTextFlag"/></td>
								<td id="tdID">
							 		<select  name="logTextFlag" id="lstLogTextFlag" style="width:100%;" class='chosen-select'>
										<option  value="-1"><message:message code="select" /></option>
										<% for (Ctr = 0; Ctr < logTextFlagArray.size(); Ctr++){
											vObjAlphaTab = (AlphaSubTabVb) logTextFlagArray.get(Ctr);
											if (vObjMain.getExecutionType().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
												<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
											<%}else{%>
												<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
										<%}}%>
									</select>
								</td>
								<td id="tdID" style="padding-left: 80px;"><message:message code="dmlStatus"/></td>
								<td id="tdID">
									<select class='chosen-select'  name="dmlStatus" id="lstDmlStatus" style="width:100%;">
										<option value="-1"><message:message code="select"/></option>
										<% for (Ctr = 0; Ctr < dmlStatusArr.size(); Ctr++){
											vObjNumTab = (NumSubTabVb) dmlStatusArr.get(Ctr);
											if (vObjMain.getTemplateStatus()== vObjNumTab.getNumSubTab()){%>
												<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
											<%}else{%>
												<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
										<%}}%>
									</select>
								</td>
								</tr>
							<tr>
							    <td nowrap id="tdID"><message:message code="dmlQuery"/></td>
						 		<td nowrap id="tdID" colspan="3" style="padding-right: 10px;">
						 			<textarea name="dmlNew" onblur="fnTrimText()" class="txt"  
										style="width :100%;height:226px;border: 1px solid #29abe1;font-color:#000;overflow: auto;border-width: 1px;" 
										id="txtDml" cols="85" rows="12"><%=vObjMain.getMainQuery()!=null?vObjMain.getDml1():""%></textarea>
						 		</td>
						  </tr>
		 			 	</tbody>
		 			  </table>
					</td>
				</tr>
			</tbody>
		 </table>
 		</td>
	</tr> 
	</table>
   <%  
if(!"Clear".equalsIgnoreCase(actionType) && !"QueryResults".equalsIgnoreCase(actionType) && strResult.trim().length() > 0){
	if("F".equalsIgnoreCase(strSeverity)){%>

		<script>
		
			$.msgBox({
				title:"<message:message code='error' javaScriptEscape='true' />",
			    content:"<%=strResult%>",
			    type:"error"
			});
		</script>	
<%}else if("S".equalsIgnoreCase(strSeverity)){%>
		<script>
		var strResult = "<%=strResult%>";
		if(strResult.indexOf('Delete') > -1){
			$.msgBox({
			    title:"<message:message code='success' javaScriptEscape='true' />",
			    content:"<%=strResult%>", 
			    afterClose: function() {fnESChange();}
			});
		} else{
			$.msgBox({
			    title:"<message:message code='success' javaScriptEscape='true' />",
			    content:"<%=strResult%>"
			});
		} 
		</script>
<%}}%> 
<% 
if(!"Clear".equalsIgnoreCase(actionType) && !"Query".equalsIgnoreCase(actionType) && strResult.trim().length() > 0){
	if("F".equalsIgnoreCase(strSeverity)){%>
		<script>
			$.msgBox({
				title:"<message:message code='error' javaScriptEscape='true' />",
			    content:"<%=strResult%>",
			    type:"error"
			});
		</script>	
<%}else if("S".equalsIgnoreCase(strSeverity)){%>
		<script>
		var strResult = "<%=strResult%>";
		if(strResult.indexOf('Delete') > -1){
			$.msgBox({
			    title:"<message:message code='success' javaScriptEscape='true' />",
			    content:"<%=strResult%>", 
			    afterClose: function() {fnESChange();}
			});
		}else{
			<%-- $.msgBox({
			    title:"<message:message code='success' javaScriptEscape='true' />",
			    content:"<%=strResult%>"
			}); --%>
		}
		</script>
<%}}%>
	</div>  
<div id="lightcontentComment" class="wowwindow-title"
			style="display: none; top: 5%; border: 3px solid #005a89; border-top: none; z-index: 25">
			<div class="wowwindow-controlbarComm">
				<div onclick="fnClosePopUp();" style="cursor: pointer; background-position: 0px 0px !important; margin-top: 5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
				<div class="wowwindow-titleComm"><message:message code="comments" /></div>
			</div>
			<table border="0" width="100%" cellspacing=0 id="tableIDComm">
				<tr>
					<td><textarea name="comment" id="txtComment" class="txt" maxlength="250" style="border-radius: 4px !important; margin-top: 5px; margin-left: 5px; border: 1px solid #29abe1; overflow: auto; width: 96%;" rows="10"></textarea></td>			
				</tr>
			</table>
			<div id="btnSaveClose" style="background-color: #D4EEF9 !important;">
				<table border="0" width="200" align="center" style="background-color: #D4EEF9 !important">
					<tr>
						<td id="tdApproverec" width="70">
							<div align="center" id="imgSaveComm"> 
							 <a href="#" style="" class="button save savePopUp" onclick="fnSavePopUp();" id="buttonProceed" title="<message:message code="proceed"/>"><message:message code="proceed" /></a>
							</div>
						</td>
					</tr>
				</table>
			</div>
		</div>
		<script language="JavaScript">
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
	<% if(!"Clear".equalsIgnoreCase(actionType) && ("S".equalsIgnoreCase(strSeverity))){%>
	<script language="JavaScript">
		disableKeyFields(true);
	</script>
	<%}%>
    <script type="text/javascript">
		$(function() {
			$('#txtDateLastBackup').datepick();
			document.getElementById('idPreviousActionType').value = actionType;
		});
	</script>
<div id="lightcontentreview" class="white_overlaycontentreview">
	<div class="wowwindow-controlbar">
		<div onclick="lightclosereview();" title="<message:message code="clickToClose"/>" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
		<span class="wowwindow-title"><message:message code="review" /></span>
	</div>
	<div class="slidingDivreview"
		style="display: block; background-color: #000; height: 500px; width: 560px;">
	</div>
</div>
<div id="fadecontentreview" class="black_overlaycontentreview"></div>

<div id="lightcontentreview1" class="white_overlaycontentreview">
	<div class="wowwindow-controlbar">
		<div onclick="lightclosereview();" title="<message:message code="clickToClose"/>" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
		<span class="wowwindow-title"><message:message code="review" /></span>
	</div>
	<div class="slidingDivreview1"
		style="display: block; background-color: #000; height: 500px; width: 560px;">
	</div>
</div>
<div id="fadecontentreview1" class="black_overlaycontentreview"></div>

<div id="lightcontent" class="white_overlaycontent">
	<div class="wowwindow-controlbar">
				<div onclick="lightclose();" title="<message:message code="clickToClose"/>"  style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
		<div id="show_hide" title="<message:message code="clickToMinimize"/>" style="margin-top:5px;cursor:pointer;" class="x-tool x-tool-toggle "></div>
		<span class="wowwindow-title">Generic Mapping Design</span>
	</div>
	<div class="slidingDiv"
		style="display: block; background-color: #000; height: 500px; width: 560px;">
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
 <style>
.white_overlaycontentPop{
width:789px !important;
}
#lightcontentComment {
	z-index: 25 !important;
	background-color: #FFFFFF;
	border-top: none;
	display: none;
	left: 0;
	position: absolute;
	right: 0;
	top: 0;
	width: 40%;
	margin: auto;
}
#lightcontentPop{
	width:90% !important;
    /* top: -15% !important; */
    left: 5% !important;
}
#commonOverlayComm {
	opacity: 0.6 !important;
}
.wowwindow-controlbarComm {
    background: linear-gradient(#006599, #004E78) repeat scroll 0% 0% transparent;
    filter: progid:DXImageTransform.Microsoft.Gradient(startColorstr='#006599', endColorstr='#004e78');
    line-height: 25px;
    overflow: hidden;
    padding: 0 5px 0 5px;
    }
#lstDml{
display:inline-block;
}   
#refImg{
    Cursor: pointer;
    display: inline-block;
    position: relative;
    top: 6px;
    margin-left: 50px;
} 
#lightcontentPop{
	width:90% !important;
    top: -15% !important; 
    left: 5% !important;
}
@media screen and (max-width: 1210px) {
  /* body {
    background-color: blue;
  } */
}
</style> 