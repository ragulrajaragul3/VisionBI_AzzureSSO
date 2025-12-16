<%@page import="org.dom4j.Document"%>
<%@page import="com.vision.util.ValidationUtil"%>
<%@include file="taglib_includes.jsp" %>
<%@include file="MagnifierFunction.jsp"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@page import="com.vision.wb.VisionVariablesWb"%>
<%@page import="com.vision.wb.SurveyDefinitionsWb"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.vb.SurveyDefinitionsVb"%>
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
	SurveyDefinitionsVb surveyDefinitionsVb = null;
	NumSubTabVb vObjNumTab   = null;
	AlphaSubTabVb vObjAlphaTab = null;
	ArrayList statusArrayC = null;
	ArrayList recordIArrayC = null;
	ArrayList categoryAC = null;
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
			categoryAC = (ArrayList) list.get(3);
		}		
	}
	if("Clear".equalsIgnoreCase(actionType)){
		surveyDefinitionsVb = new SurveyDefinitionsVb();
	}
// 	if(surveyDefinitionsVb.getType()!="2"){
// 		document.frmSurveyDefintions.imgTemplateId.disabled = true;
// 	}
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
		surveyDefinitionsVb = (SurveyDefinitionsVb)exceptionCode.getOtherInfo();
		actionType = exceptionCode.getActionType();
	}
	if(request.getAttribute("QueryResults") != null){
		List queryList = (ArrayList)request.getAttribute("QueryResults");
		actionType = (String)queryList.get(0);
		exceptionCode = (ExceptionCode)queryList.get(1);
		surveyDefinitionsVb = (SurveyDefinitionsVb)exceptionCode.getOtherInfo();
		if(exceptionCode.getErrorCode()==16){
			strSeverity = "F";
			strResult = exceptionCode.getErrorMsg();
		}
	}
	String popup  ="";
	%>
<script type="text/javascript" src="js/jquery.dataTables.js"></script>
<script>
var dbStatus = '<%=surveyDefinitionsVb.getDbStatus()%>';
screenVerificationReqd = '<%=surveyDefinitionsVb.isVerificationRequired()%>';
actionType = '<%=actionType%>';
actionSeverity = 'S';
recordMaker = '<%=surveyDefinitionsVb.getMaker()%>';
recordIndicator = '<%=surveyDefinitionsVb.getRecordIndicator()%>';
actionSeverity = '<%=strSeverity%>';
function fnUpdateRestrication(){
	if(updateRestriction == "Y"){
		if(stringHasValue(updateRestCountry)){
			document.frmSurveyDefintions.txtCountry.value = updateRestCountry;
			document.frmSurveyDefintions.txtCountry.disabled = true;
			$("#imgCountry").removeAttr('onclick');
			$("#imgCountry").css('cursor','default');
		}
		if(stringHasValue(updateRestLeBook)){
			document.frmSurveyDefintions.txtLeBook.value = updateRestLeBook;
			document.frmSurveyDefintions.txtLeBook.disabled = true;
			$("#imgLeBook").removeAttr('onclick');
			$("#imgLeBook").css('cursor','default');
		}
	}
}
function disableKeyFields(disableValue){
	document.frmSurveyDefintions.txtCountry.disabled = disableValue;
	document.frmSurveyDefintions.txtLeBook.disabled = disableValue;	
	document.frmSurveyDefintions.txtQuestionId.disabled = disableValue;
	document.frmSurveyDefintions.lstType.disabled = disableValue;
	$('#lstType').trigger("liszt:updated");
	document.frmSurveyDefintions.txtRatingTemplateId.disabled = disableValue;
	if(disableValue == true){
		$("#imgCountry").removeAttr('onclick');
		$("#imgCountry").css('cursor','default');
		$("#imgLeBook").removeAttr('onclick');
		$("#imgLeBook").css('cursor','default');
		$("#imgTemplateId").removeAttr('onclick');
		$("#imgTemplateId").css('cursor','default');
	}
	if(disableValue == false){
		$("#imgCountry").css('cursor','pointer');
		$("#imgCountry").attr( "onclick", "fnCountryLeBook('txtCountry', 'txtLeBook', '', '<message:message code='countryLEBook' />')");
		$("#imgLeBook").css('cursor','pointer');
		$("#imgLeBook").attr( "onclick", "fnCountryLeBook('txtCountry', 'txtLeBook', '', '<message:message code='countryLEBook' />')");
		if(document.getElementById('lstType').value == "2"){
			document.frmSurveyDefintions.txtRatingTemplateId.readOnly = false;
			$("#imgTemplateId").css('cursor','pointer');
			$( "#imgTemplateId" ).attr( "onclick", "fnTemplateId('txtRatingTemplateId','txtTemplateDesc','<message:message code='ratingTemplateId' />')");
		}
		else{
			document.frmSurveyDefintions.txtRatingTemplateId.readOnly = true;
			document.getElementById('txtRatingTemplateId').value = "";
			document.getElementById('txtTemplateDesc').value = "";
			$("#imgTemplateId").removeAttr('onclick');
			$("#imgTemplateId").css('cursor','default');
		}
	}
	document.frmSurveyDefintions.lstRecordIndicator.disabled = disableValue;
	$('#lstRecordIndicator').trigger("liszt:updated");
}
function fnClear(){
$("#txtCsrfPreventionSalt").prop("disabled",false);
	fnSubmitForm("clearSurveyDefinitions.html","frmSurveyDefintions");
}
function fnCopy(){
	document.getElementById('idPreviousActionType').value = 'Copy';
	if(document.getElementById("divMakerVerifier1")){
		document.getElementById("divMakerVerifier1").style.display='none';
	}
	fnSetProfile('<%=surveyDefinitionsVb.getRecordIndicator() == -1 ? 0 : surveyDefinitionsVb.getRecordIndicator()%>','Copy','<%=surveyDefinitionsVb.isVerificationRequired()%>','<%=surveyDefinitionsVb.getMaker()%>',currentMaker, pAdd, pModify, pDelete, pInquiry, pVerification, actionSeverity);	
	disableKeyFields(false);
	fnUpdateRestrication();
}
var ajx_req1;
function fnQuery(){
$('#txtCountry').val($('#txtCountry').val().toUpperCase());
$('#txtQuestionId').val($('#txtQuestionId').val().toUpperCase());
	document.getElementById('lightcontentreview').style.display='none';
	document.getElementById('fadecontentreview').style.display='none';
	<%if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length()>0){%>
		sessionStorage.removeItem("popup");
		disableKeyFields(false);
			$("#txtCsrfPreventionSalt").prop("disabled",false);
		fnSubmitForm("querySurveyDefinitions.html","frmSurveyDefintions");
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
		queryString = $("#frmSurveyDefintions").serialize();
	    if(ajx_req1){
		  	ajx_req1.abort();
	   	}
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'queryPopupSurveyDefinitions.html?'+queryString,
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
			 		  $('#lightcontent').html('<p style="padding:5px;color:red;">No Records Found.</p>');
			      }
	 			}
		  });
}
function fnReview(){
	isReviewWindowOpen=true;
	var country = '';
	var leBook = '';	
	var questionId = '';
	if(document.getElementById('txtQuestionId')){
		questionId=document.getElementById('txtQuestionId').value;
	}
	if(document.getElementById('txtCountry')){
		country=document.getElementById('txtCountry').value;
	}
	if(document.getElementById('txtLeBook')){
		leBook=document.getElementById('txtLeBook').value;
	}	
	var saltToken = "<c:out value='${csrfPreventionSalt}'/>";	
	var queryString='';
	queryString=queryString+'questionId='+questionId;
	queryString=queryString+'&country='+country;
	queryString=queryString+'&leBook='+leBook;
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
 	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'reviewSurveyDefinitions.html?'+queryString,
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
 			 		 $('#lightcontentreview').html('<p style="padding:5px;color:red;">No Records Found.</p>');
 			      }
 	 			}
 		  });
}
function fnValidate(){
$('#txtCountry').val($('#txtCountry').val().toUpperCase());
$('#txtQuestionId').val($('#txtQuestionId').val().toUpperCase());
	if(!stringHasValue(document.getElementById('txtCountry').value)){
		showAlert("<message:message code='country' javaScriptEscape='true' />", "<message:message code='alertCountry' javaScriptEscape='true' />", "error", 'txtCountry');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtLeBook').value)){
		showAlert("<message:message code='leBook' javaScriptEscape='true' />", "<message:message code='alertlebook' javaScriptEscape='true' />", "error", 'txtLeBook');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtQuestionId').value)){
		showAlert("<message:message code='questionId' javaScriptEscape='true' />", "<message:message code='alertQuestionId' javaScriptEscape='true' />", "error", 'txtQuestionId');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtQuestionIdDesc').value)){
		showAlert("<message:message code='question' javaScriptEscape='true' />", "<message:message code='alertQuestion' javaScriptEscape='true' />", "error", 'txtQuestionIdDesc');
		return false;
	}
	if(document.getElementById('lstType').value =='-1'){
			showAlert("<message:message code='type' javaScriptEscape='true' />", "<message:message code='alertType' javaScriptEscape='true' />", "error", 'lstType');
			return false;
	}
	if((document.getElementById('lstType').value == '2') && (!stringHasValue(document.getElementById('txtRatingTemplateId').value))){
		showAlert("<message:message code='ratingTemplateId' javaScriptEscape='true' />", "<message:message code='alertRatingTemplateId' javaScriptEscape='true' />", "error", 'txtRatingTemplateId');
		return false;
	}
	if(document.getElementById('lstCategory').value =='-1'){
		document.getElementById('lstCategory').value = '0';
	}
	if(document.getElementById('lstSqdStatus').value =='-1'){
		document.getElementById('lstSqdStatus').value = '0';
	}
	return true;
}
function fnAdd(){
	if(fnValidate()){
		if(document.getElementById('lstSqdStatus').value != 0){
			$.msgBox({
			    title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertAdditionofonlyactiverecordisallowed' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { document.getElementById('lstSqdStatus').focus(); }
			});
			return;
		}
		fnSubmitForm("addSurveyDefinitions.html","frmSurveyDefintions");
	}
}
function fnModify(){
	if(fnValidate()){
		if(dbStatus == 9 && document.getElementById('lstSqdStatus').value == 9){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertCannotmodifyadeletedrecord' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { document.getElementById('lstSqdStatus').focus(); }
			});			
			return false;
		}
		if(document.getElementById('lstRecordIndicator').value == 3){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertDeletePendingrecordscannotbemodified' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { document.getElementById('lstSqdStatus').focus(); }
			});
			return false;
		}
		if(document.getElementById('lstSqdStatus').value == 9){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertDeleteStatuscannotbesetthroughModifyoption' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { document.getElementById('lstSqdStatus').focus(); }
			});
			return false;
		}
		if ((!(dbStatus == 0)) && (!(document.getElementById('lstSqdStatus').value == 0))){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertModifyallowedonlyforActiveRecord' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { document.getElementById('lstSqdStatus').focus(); }
			});
			return false;
		}
		if(document.getElementById('lstRecordIndicator').selectedItem && document.getElementById('lstRecordIndicator').value == 2 
				&& document.getElementById('lstSqdStatus').selectedItem && (document.getElementById('lstSqdStatus').value == 1 
						|| document.getElementById('lstSqdStatus').value == 9 || document.getElementById('lstSqdStatus').value == 2)){
			document.getElementById('lstSqdStatus').focus();
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertOnlyactiverecordisallowedforAddPending' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { document.getElementById('lstSqdStatus').focus(); }
			});
			return false;
		}
		if(document.getElementById('lstRecordIndicator').value == 2 && document.getElementById('lstSqdStatus').value !=0){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertOnlyactiverecordisallowedforAddPending' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { document.getElementById('lstSqdStatus').focus(); }
			});
			return false;
		}
		if(document.getElementById('lstRecordIndicator').selectedItem && document.getElementById('lstRecordIndicator').value == -1 
				&& document.getElementById('lstSqdStatus').value != 0){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertAdditionofonlyactiverecordisallowed' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { document.getElementById('lstSqdStatus').focus(); }
			});
			return false;
		}
		fnSubmitForm("modifySurveyDefinitions.html","frmSurveyDefintions");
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
		fnSubmitForm("deleteSurveyDefinitions.html","frmSurveyDefintions");
	}
}
function fnApprove(){
	if(fnValidate()){
		fnSubmitForm("approveSurveyDefinitions.html","frmSurveyDefintions");
	}
}
function fnReject(){
	if(fnValidate()){
		fnSubmitForm("rejectSurveyDefinitions.html","frmSurveyDefintions");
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
	fnSubmitForm("querySurveyDefinitions.html","frmSurveyDefintions");
}
function fnClearCountry(){
	if(!stringHasValue(document.getElementById('txtCountry').value)){
		document.getElementById('txtLeBook').value = "";	
	}
}
function fnClearTemplateId(){
	if(!stringHasValue(document.getElementById('txtRatingTemplateId').value)){
		document.getElementById('txtTemplateDesc').value = "";	
	}
}
function fnChangeType(){
	if(document.getElementById('lstType').value == "2"){
		document.frmSurveyDefintions.txtRatingTemplateId.readOnly = false;
		$("#imgTemplateId").css('cursor','pointer');
		$( "#imgTemplateId" ).attr( "onclick", "fnTemplateId('txtRatingTemplateId','txtTemplateDesc','<message:message code='ratingTemplateId' />')");
	}
	else{
		document.frmSurveyDefintions.txtRatingTemplateId.readOnly = true;
		document.getElementById('txtRatingTemplateId').value = "";
		document.getElementById('txtTemplateDesc').value = "";
		$("#imgTemplateId").removeAttr('onclick');
		$("#imgTemplateId").css('cursor','default');
	}
}
function fnTemplateId(txtRatingTemplateId,txtTemplateDesc,title){
	var query = "SELECT RATING_TEMPLATE_ID, DESCRIPTION FROM KPI_RATING_TEMPLATE WHERE RT_STATUS=0";
	var templateId = document.getElementById(txtRatingTemplateId).value;
	if(stringHasValue(templateId)){
		query =  query+" AND RATING_TEMPLATE_ID LIKE ___"+templateId+"--- ";
	}
	query = query + " ORDER BY RATING_TEMPLATE_ID";
	fnQueryString(txtRatingTemplateId,'', txtTemplateDesc, "<message:message code='ratingTemplateId'/>", "<message:message code='description'/>", '', title, query, 0, "DESCRIPTION");
}
$(document).ready(function() {
	var cenH=$('#center').parent().height();
	var mvH=65;

	<% if("Clear".equalsIgnoreCase(actionType)){%>
		var dataH=cenH - 10+"px";
	<%}else{%>
		var dataH=cenH - mvH+"px";
		
	<%}%>
	$('#mainDiv').css('height',dataH);
});
</script>
<div id="mainDiv">
<form  action="post" name="frmSurveyDefintions" id="frmSurveyDefintions">
<input type="hidden" id="popup" name="popup"/>
<input type="hidden" id="idPreviousActionType" name="previousActionType"/>
<input type="hidden" name="dateCreation" value="<%=surveyDefinitionsVb.getDateCreation()%>"/>
<input type="hidden" name="dateLastModified" value="<%=surveyDefinitionsVb.getDateLastModified()%>"/>
<input type="hidden" name="maker" value="<%=surveyDefinitionsVb.getMaker()%>"/>
<input type="hidden" name="verifier" value="<%=surveyDefinitionsVb.getVerifier()%>"/>
<input type="hidden" name="csrfPreventionSalt" id="txtCsrfPreventionSalt" value="<c:out value='${csrfPreventionSalt}'/>"/>
<table border="0"  id="tableID"  width="100%" cellpadding="0" cellspacing="1">
<tbody>
	<tr>
		<td style="white-space:nowrap;"><message:message code="recordIndicator" /></td>
		<td style="white-space:nowrap;">
	       <select class='chosen-select'  name="recordIndicator" id="lstRecordIndicator" style="width:188px;">
	       <option name="recordIndicator" value="-1"><message:message code="select" /></option>
	       <% for (Ctr = 0; Ctr < recordIArrayC.size(); Ctr++){
				vObjNumTab = (NumSubTabVb) recordIArrayC.get(Ctr);
				if (surveyDefinitionsVb.getRecordIndicator()== vObjNumTab.getNumSubTab()){%>
				<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
				<%}else{%>
				<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
				<%}}%>
				</select>
		</td>
		<td style="white-space:nowrap;"><message:message code="status" /></td>
		<td style="white-space:nowrap;">
				<select class='chosen-select'  name="sqdStatus" id="lstSqdStatus" style="width:378px;">
				<option name="sqdStatus" value="-1"><message:message code="select" /></option>
				<% for (Ctr = 0; Ctr < statusArrayC.size(); Ctr++){
					vObjNumTab = (NumSubTabVb) statusArrayC.get(Ctr);
					if (surveyDefinitionsVb.getSqdStatus()== vObjNumTab.getNumSubTab()){%>
						<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
					<%}else{%>
						<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
					<%}}%>
				</select>
		</td>
	</tr>
	<tr>
		<td id="tdID" style="white-space:nowrap;"><message:message code="country" />&nbsp;<span style="color:red;">*</span></td>
		 <td id="tdID" style="white-space:nowrap;">
			<input type="text" style="width: 180px;text-transform: uppercase" autocomplete="off" size="25" 
			onblur="fnEnterOnlyAlpha(event, this);" onkeyup="return fnEnterOnlyAlpha(event,this);" onkeypress="return fnEnterOnlyAlpha(event,this);" 
			maxlength="2" value="<%=surveyDefinitionsVb.getCountry()%>" id="txtCountry" name="country" class=" x-form-text x-form-field">
			<img src="resources/themes/images/nav_screen_23.png" id="imgCountry" class="magimg" onclick="fnCountryLeBook('txtCountry', 'txtLeBook', '', '<message:message code='countryLEBook' />')" />

		</td>
		<td id="tdID" style="white-space:nowrap;"><message:message code="leBook" />&nbsp;<span style="color:red;">*</span></td>
		 <td id="tdID" style="white-space:nowrap;">
			<input type="text" style="width: 370px;text-transform: uppercase" autocomplete="off" size="25" 
			onkeypress="return blockNonNumbers(this, event, false, false);" onKeyUp="blockNonNumbers(this, event, false, false);" 
			maxlength="2" value="<%=surveyDefinitionsVb.getLeBook()%>" id="txtLeBook" name="leBook" class=" x-form-text x-form-field">
			<img src="resources/themes/images/nav_screen_23.png" id="imgLeBook" class="magimg" onclick="fnCountryLeBook('txtCountry', 'txtLeBook', '', '<message:message code='countryLEBook' />')" />
		</td>
	</tr>
	<tr>
		<td id="tdID" style="white-space:nowrap;"><message:message code="questionId" />&nbsp;<span style="color:red;">*</span></td>
		 <td id="tdID" style="white-space:nowrap;">
			<input type="text" style="width: 180px;text-transform: uppercase" autocomplete="off" 
			size="25" onblur="fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
			maxlength="10" value="<%=surveyDefinitionsVb.getQuestionId()%>" id="txtQuestionId" name="questionId" class=" x-form-text x-form-field">
		</td>
		<td id="tdID" style="white-space:nowrap;"><message:message code="category" /></td>
		<td id="tdID" style="white-space:nowrap;">
	       <select class='chosen-select'  name="category" id="lstCategory" style="width:378px;">
	       <option name="category" value="-1"><message:message code="select" /></option>
	       <% for (Ctr = 0; Ctr < categoryAC.size(); Ctr++){
				vObjNumTab = (NumSubTabVb) categoryAC.get(Ctr);
				if (surveyDefinitionsVb.getCategory()== vObjNumTab.getNumSubTab()){%>
				<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
				<%}else{%>
				<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
				<%}}%>
				</select>
		</td>
	</tr>
	<tr>
		<td id="tdID" style="white-space:nowrap;"><message:message code="question" /></td>
		<td id="tdID" colspan="3">
			<textarea name="questionIdDesc" style="background-color: white;border: 1px solid #29abe1;font-color= black;overflow: auto;border-width: 1px;" maxlength="200" class="txt" id="txtQuestionIdDesc" cols="75" rows="6"><%=surveyDefinitionsVb.getQuestionIdDesc()%></textarea>
		</td>
	</tr>
	<tr>
		<td id="tdID" style="white-space:nowrap;"><message:message code="type" /></td>
		 <td id="tdID" style="white-space:nowrap;">
			<select class='chosen-select' class='chosen-select' onchange="fnChangeType()" name="type" id="lstType" style="width:188px;">
			<option  name="type" value="-1"><message:message code="select" /></option>
				<option <% if("1".equalsIgnoreCase(surveyDefinitionsVb.getType())){%> selected<% }%> value="1">Text</option>
	         	<option <% if("2".equalsIgnoreCase(surveyDefinitionsVb.getType())){ %> selected <% }%> value="2">Template</option>
	         </select>
		</td>
	</tr>	
	<tr>	
		<td id="tdID" style="white-space:nowrap;"><message:message code="ratingTemplateId" /></td>
		<td id="tdID" style="white-space:nowrap;">
		<%if(Integer.parseInt(surveyDefinitionsVb.getType()) == 2){%>		
			<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="templateId" style="width: 180px;" 
			maxlength="10" id="txtRatingTemplateId" value="<%=surveyDefinitionsVb.getTemplateId()%>"
			onkeypress="return blockNonNumbers(this, event, false, false);" onBlur="blockNonNumbers(this, event, false, false);fnClearTemplateId()"> 
			<img src="images/nav_screen_23.png" style="cursor: default;position: relative;top: 6px" id="imgTemplateId"/>
		<%}else{%>
			<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="templateId" style="width: 180px;" 
			maxlength="10" id="txtRatingTemplateId" value="<%=surveyDefinitionsVb.getTemplateId()%>"
			onkeypress="return blockNonNumbers(this, event, false, false);" readonly="readonly" onBlur="blockNonNumbers(this, event, false, false);fnClearTemplateId()"> 
			<img src="images/nav_screen_23.png" style="cursor: default;position: relative;top: 6px" id="imgTemplateId"/>
		<%}%>	
			</td>
		<td id="tdID" style="white-space:nowrap;"><message:message code="description" /></td>
		 <td id="tdID" style="white-space:nowrap;">
			<input type="text" style="width: 370px;" autocomplete="off" size="25"  
			maxlength="45" value="<%=surveyDefinitionsVb.getTemplateDesc()%>" readonly="readonly" id="txtTemplateDesc" name="templateDesc" class=" x-form-text x-form-field">
		</td>
	</tr>
</table>
	<% if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length() > 0){
		if("F".equalsIgnoreCase(strSeverity)){%>
			<script>
			actionType = '<%=ValidationUtil.isValid(surveyDefinitionsVb.getPreviousActionType())? surveyDefinitionsVb.getPreviousActionType() : actionType%>';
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
				var limit = document.frmSurveyDefintions.elements.length;
				for (i=0;i<limit;i++) {
					document.frmSurveyDefintions.elements[i].disabled = true;
				}
			</script>
	<%}}%>
	<% if(!"Clear".equalsIgnoreCase(actionType) && ("S".equalsIgnoreCase(strSeverity))){%>
	<script language="JavaScript">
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
							<% if (surveyDefinitionsVb.getMaker() != 0){%> <%=surveyDefinitionsVb.getMaker()%> 
							<input type="hidden" name="htxtmainverifier" value="<%=surveyDefinitionsVb.getMaker()%>"/><%}%>					
						</td>
						<td nowrap width="33.3%" style="padding-top:3px;padding-bottom:3px;">
							<b><message:message code="name"/>&nbsp;:&nbsp;&nbsp;</b>
							<% if (surveyDefinitionsVb.getMaker() != 0){%> <%=surveyDefinitionsVb.getMakerName()%> <%}%>
							<input type="hidden" name="makerName" value="<%=surveyDefinitionsVb.getMakerName()%>"/>
						</td>
						<td nowrap style="float: right;padding-top:3px;padding-bottom:3px; padding-right: 10px;">
							<div style="width:190px;text-align: left;">
								<b><message:message code="dateCreated"/>&nbsp;&nbsp;:&nbsp;&nbsp;</b>
								<%=surveyDefinitionsVb.getDateCreation()%>
								<input type="hidden" name="dateCreation" value="<%=surveyDefinitionsVb.getDateCreation()%>"/>
							</div>
						</td>
					</tr>
			</table>
			<table border="0"  cellpadding="0" cellspacing="0"  id="makerTable1" width="98%">
					<tr style="background-color: #C9D8EB;">
					<td nowrap width="43.3%" style="padding-left:10px;padding-top:3px;padding-bottom:3px;">
						<b><message:message code="verifier" />&nbsp;:&nbsp;&nbsp;</b>
						<%if (surveyDefinitionsVb.getVerifier() != 0){%> <%=surveyDefinitionsVb.getVerifier()%> 
						<input type="hidden" name="htxtmainverifier" value="<%=surveyDefinitionsVb.getVerifier()%>"/><%}%>					
					</td>
					<td nowrap width="33.3%" style="padding-top:3px;padding-bottom:3px;">
						<b><message:message code="name" />&nbsp;:&nbsp;&nbsp;</b>
						<% if (surveyDefinitionsVb.getVerifier() != 0){%> <%=surveyDefinitionsVb.getVerifierName()%> <%}%>
						<input type="hidden" name="verifierName" value="<%=surveyDefinitionsVb.getVerifierName()%>"/>
					</td>
					<td nowrap style="float: right;padding-top:3px;padding-bottom:3px; padding-right: 10px;">
						<div style="width:190px;text-align: left;">
							<b><message:message code="dateModified" />&nbsp;:&nbsp;&nbsp;</b>
							<%=surveyDefinitionsVb.getDateLastModified()%>
							<input type="hidden" name="dateLastModified" value="<%=surveyDefinitionsVb.getDateLastModified()%>"/>
						</div>
					</td>
					</tr>
			</table>
		</div>
  </div>
	<%}%>
<div id="lightcontentreview" class="white_overlaycontentreview">
		<div class="wowwindow-controlbar">
			<div onclick="lightclosereview();" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
			<span class="wowwindow-title"><message:message code="review" /></span>
		</div>
		<div class="slidingDivreview" style="display: block;background-color:#000;height:500px;width:560px;">
		</div>
	</div>
	<div id="fadecontentreview" class="black_overlaycontentreview"></div>
	
	
<div id="lightcontent" class="white_overlaycontent">
	<div class="wowwindow-controlbar">
		<div onclick="lightclose();" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
		<div id="show_hide" style="margin-top:5px;cursor:pointer;" class="x-tool x-tool-toggle "></div>
		<span class="wowwindow-title"><message:message code="surveyDefinitionsQuery" /></span>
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