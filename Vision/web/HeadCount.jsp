<%@page import="com.vision.util.ValidationUtil"%>
<%@include file="taglib_includes.jsp" %>
<%@include file="MagnifierFunction.jsp"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@page import="com.vision.wb.HeadCountWb"%>
<%@page import="com.vision.wb.VisionVariablesWb"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.vb.HeadCountVb"%>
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
	HeadCountVb headCountVb = null;
	NumSubTabVb vObjNumTab   = null;
	AlphaSubTabVb vObjAlphaTab = null;
	ArrayList statusArrayC = null;
	ArrayList recordIArrayC = null;
	ArrayList headCountTypeAC = null;
	ArrayList dataSourceAC = null;
	ArrayList positionGradeAC = null;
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
			headCountTypeAC = (ArrayList) list.get(2);
			dataSourceAC = (ArrayList) list.get(3);
			positionGradeAC = (ArrayList) list.get(4);
		}		
	}
	if("Clear".equalsIgnoreCase(actionType)){
		headCountVb = new HeadCountVb();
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
		headCountVb = (HeadCountVb)exceptionCode.getOtherInfo();
		actionType = exceptionCode.getActionType();
	}
	if(request.getAttribute("QueryResults") != null){
		List queryList = (ArrayList)request.getAttribute("QueryResults");
		actionType = (String)queryList.get(0);
		exceptionCode = (ExceptionCode)queryList.get(1);
		headCountVb = (HeadCountVb)exceptionCode.getOtherInfo();
		if(exceptionCode.getErrorCode()==16){
			strSeverity = "F";
			strResult = exceptionCode.getErrorMsg();
		}
	}
	String popup  ="";
	%>
<script type="text/javascript" src="js/jquery.dataTables.js"></script>
<script>
var dbStatus = '<%=headCountVb.getDbStatus()%>';
screenVerificationReqd = '<%=headCountVb.isVerificationRequired()%>';
actionType = '<%=actionType%>';
actionSeverity = 'S';
recordMaker = '<%=headCountVb.getMaker()%>';
recordIndicator = '<%=headCountVb.getRecordIndicator()%>';
actionSeverity = '<%=strSeverity%>';
function fnUpdateRestrication(){
	if(updateRestriction == "Y"){
		if(stringHasValue(updateRestCountry)){
			document.frmAccountsOfficers.txtCountry.value = updateRestCountry;
			document.frmAccountsOfficers.txtCountry.disabled = true;
			$("#imgCountry").removeAttr('onclick');
			$("#imgCountry").css('cursor','default');
		}
		if(stringHasValue(updateRestLeBook)){
			document.frmAccountsOfficers.txtLeBook.value = updateRestLeBook;
			document.frmAccountsOfficers.txtLeBook.disabled = true;
			$("#imgLeBook").removeAttr('onclick');
			$("#imgLeBook").css('cursor','default');
		}
		if(stringHasValue(updateRestOucAttribute)){
			document.frmAccountsOfficers.txtVisionOuc.value = updateRestOucAttribute;
			document.frmAccountsOfficers.txtVisionOuc.disabled = true;
			$("#imgtxtVisionOuc").removeAttr('onclick');
			$("#imgtxtVisionOuc").css('cursor','default');
		}
		
	}
}
function disableKeyFields(disableValue){
	document.frmHeadCount.txtCountry.disabled = disableValue;
	document.frmHeadCount.txtLeBook.disabled = disableValue;
	document.frmHeadCount.lstDataSource.disabled = disableValue;
	$('#lstDataSource').trigger("liszt:updated");
	document.frmHeadCount.txtYear.disabled = disableValue;
	document.frmHeadCount.txtSequenceHc.disabled = disableValue;	
	document.frmHeadCount.lstRecordIndicator.disabled = disableValue;
	$('#lstRecordIndicator').trigger("liszt:updated");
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
}
function fnClear(){
$("#txtCsrfPreventionSalt").prop("disabled",false);
	fnSubmitForm("clearHeadCount.html","frmHeadCount");
}
function fnCopy(){
	document.getElementById('idPreviousActionType').value = 'Copy';
	if(document.getElementById("divMakerVerifier1")){
		document.getElementById("divMakerVerifier1").style.display='none';
	}
	fnSetProfile('<%=headCountVb.getRecordIndicator() == -1 ? 0 : headCountVb.getRecordIndicator()%>','Copy','<%=headCountVb.isVerificationRequired()%>','<%=headCountVb.getMaker()%>',currentMaker, pAdd, pModify, pDelete, pInquiry, pVerification, actionSeverity);	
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
		fnSubmitForm("queryHeadCount.html","frmHeadCount");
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
		queryString = $("#frmHeadCount").serialize();
	    if(ajx_req1){
		  	ajx_req1.abort();
	   	}
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'queryPopupHeadCount.html?'+queryString,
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
	var sequenceHc = '';
	var country = '';
	var leBook = '';
	var dataSource = '';
	var year = '';
	if(document.getElementById('txtSequenceHc')){
		sequenceHc=document.getElementById('txtSequenceHc').value;
	}
	if(document.getElementById('txtCountry')){
		country=document.getElementById('txtCountry').value;
	}
	if(document.getElementById('txtLeBook')){
		leBook=document.getElementById('txtLeBook').value;
	}
	if(document.getElementById('lstDataSource')){
		dataSource=document.getElementById('lstDataSource').value;
	}
	if(document.getElementById('txtYear')){
		year=document.getElementById('txtYear').value;
	}
	var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
	var queryString='';
	queryString=queryString+'sequenceHc='+sequenceHc;
	queryString=queryString+'&country='+country;
	queryString=queryString+'&leBook='+leBook;
	queryString=queryString+'&dataSource='+dataSource;
	queryString=queryString+'&year='+year;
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
 	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'reviewHeadCount.html?'+queryString,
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
	if(!stringHasValue(document.getElementById('txtSequenceHc').value)){
		showAlert("<message:message code='sequence' javaScriptEscape='true' />", "<message:message code='alertPleaseEnterValueForSequence' javaScriptEscape='true' />", "error", 'txtSequenceHc');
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
	if (document.getElementById('lstDataSource').value =='-1'){
		showAlert("<message:message code='dataSource' javaScriptEscape='true' />", "<message:message code='alertPleaseEelectValueForDataSource' javaScriptEscape='true' />", "error", 'lstDataSource');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtYear').value)){
		showAlert("<message:message code='year' javaScriptEscape='true' />", "<message:message code='alertPleaseEnterValueForYear' javaScriptEscape='true' />", "error", 'txtYear');
		return false;
	}
	if((document.getElementById('txtYear').value<1900)||(document.getElementById('txtYear').value>2100)){
		showAlert("<message:message code='year' javaScriptEscape='true' />", "<message:message code='alertPleaseEnterValidYea,YearMustBeWithin' javaScriptEscape='true' />", "error", 'txtYear');
		return false;
	}
	if (document.getElementById('lstHeadcountType').value =='-1'){
		showAlert("<message:message code='headCountType' javaScriptEscape='true' />", "<message:message code='alertHeadCountType' javaScriptEscape='true' />", "error", 'lstHeadcountType');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtJobCode').value)){
		showAlert("<message:message code='jobCode' javaScriptEscape='true' />", "<message:message code='alertJobCode' javaScriptEscape='true' />", "error", 'txtJobCode');
		return false;
	}
	if (document.getElementById('lstPositionGrade').value =='-1'){
		showAlert("<message:message code='positionGrade' javaScriptEscape='true' />", "<message:message code='alertPositionGrade' javaScriptEscape='true' />", "error", 'lstPositionGrade');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtNationality').value)){
		showAlert("<message:message code='nationality' javaScriptEscape='true' />", "<message:message code='alertNationality' javaScriptEscape='true' />", "error", 'txtNationality');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtVisionOuc').value)){
		showAlert("<message:message code='visionOUC' javaScriptEscape='true' />", "<message:message code='alertvisionOuc' javaScriptEscape='true' />", "error", 'txtVisionOuc');
		return false;
	}
	if(document.getElementById('lstHeadcountStatus').value =='-1'){
		document.getElementById('lstHeadcountStatus').value = '0';
		$('#lstHeadcountStatus').trigger("liszt:updated");
	}
	return true;
}
function fnAdd(){
	if(fnValidate()){
		if(document.getElementById('lstHeadcountStatus').value != 0){
			$.msgBox({
			    title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertAdditionofonlyactiverecordisallowed' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstHeadcountStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstHeadcountStatus').focus(); }
			});
			return;
		}
		fnSubmitForm("addHeadCount.html","frmHeadCount");
	}
}
function fnModify(){
	if(fnValidate()){
		if(dbStatus == 9 && document.getElementById('lstHeadcountStatus').value == 9){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertCannotmodifyadeletedrecord' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstHeadcountStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstHeadcountStatus').focus(); }
			});			
			return false;
		}
		if(document.getElementById('lstRecordIndicator').value == 3){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertDeletePendingrecordscannotbemodified' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstHeadcountStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstHeadcountStatus').focus(); }
			});
			return false;
		}
		if(document.getElementById('lstHeadcountStatus').value == 9){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertDeleteStatuscannotbesetthroughModifyoption' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstHeadcountStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstHeadcountStatus').focus(); }
			});
			return false;
		}
		if ((!(dbStatus == 0)) && (!(document.getElementById('lstHeadcountStatus').value == 0))){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertModifyallowedonlyforActiveRecord' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstHeadcountStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstHeadcountStatus').focus(); }
			});
			return false;
		}
		if(document.getElementById('lstRecordIndicator').selectedItem && document.getElementById('lstRecordIndicator').value == 2 
				&& document.getElementById('lstHeadcountStatus').selectedItem && (document.getElementById('lstHeadcountStatus').value == 1 
						|| document.getElementById('lstHeadcountStatus').value == 9 || document.getElementById('lstHeadcountStatus').value == 2)){
			document.getElementById('lstHeadcountStatus').focus();
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertOnlyactiverecordisallowedforAddPending' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstHeadcountStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstHeadcountStatus').focus(); }
			});
			return false;
		}
		if(document.getElementById('lstRecordIndicator').value == 2 && document.getElementById('lstHeadcountStatus').value !=0){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertOnlyactiverecordisallowedforAddPending' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstHeadcountStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstHeadcountStatus').focus(); }
			});
			return false;
		}
		if(document.getElementById('lstRecordIndicator').selectedItem && document.getElementById('lstRecordIndicator').value == -1 
				&& document.getElementById('lstHeadcountStatus').value != 0){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertAdditionofonlyactiverecordisallowed' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstHeadcountStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstHeadcountStatus').focus(); }
			});
			return false;
		}
		fnSubmitForm("modifyHeadCount.html","frmHeadCount");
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
		fnSubmitForm("deleteHeadCount.html","frmHeadCount");
	}
}
function fnApprove(){
	if(fnValidate()){
		fnSubmitForm("approveHeadCount.html","frmHeadCount");
	}
}
function fnReject(){
	if(fnValidate()){
		fnSubmitForm("rejectHeadCount.html","frmHeadCount");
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
	fnSubmitForm("queryHeadCount.html","frmHeadCount");
}
function fnClearVisionOuc(){
	if(!stringHasValue(document.getElementById('txtVisionOuc').value)){
		document.getElementById('txtVisionOucDesc').value = "";	
	}
}
function fnCountryLocal(txtCurrentCountry, txtCurrentCountryDesc,title){
	var query = "SELECT COUNTRY, COUNTRY_DESCRIPTION FROM COUNTRIES WHERE COUNTRY_STATUS = 0";
	var currentCountry = document.getElementById(txtCurrentCountry).value;
	if(stringHasValue(currentCountry)){
		query =  query+" AND COUNTRY LIKE ___"+currentCountry+"---! ";
	}
	query = query + " ORDER BY COUNTRY";
	fnQueryString(txtCurrentCountry, '' , txtCurrentCountryDesc, "<message:message code='country'/>", "<message:message code='description'/>", '', title, query, 0,"COUNTRY_DESCRIPTION");	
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
<form  action="post" name="frmHeadCount" id="frmHeadCount">
<input type="hidden" id="popup" name="popup"/>
<input type="hidden" id="idPreviousActionType" name="previousActionType"/>
<input type="hidden" name="dateCreation" value="<%=headCountVb.getDateCreation()%>"/>
<input type="hidden" name="dateLastModified" value="<%=headCountVb.getDateLastModified()%>"/>
<input type="hidden" name="maker" value="<%=headCountVb.getMaker()%>"/>
<input type="hidden" name="verifier" value="<%=headCountVb.getVerifier()%>"/>
	<input type="hidden" name="csrfPreventionSalt" id="txtCsrfPreventionSalt" value="<c:out value='${csrfPreventionSalt}'/>"/>

<table border="0"  id="tableID"  width="100%" cellpadding="0" cellspacing="1">
<tbody>
	<tr>
		<td nowrap><message:message code="recordIndicator" /></td>
		<td>
	       <select  name="recordIndicator" id="lstRecordIndicator" style="width:188px;" class='chosen-select'>
	       <option value="-1"><message:message code="select" /></option>
	       <% for (Ctr = 0; Ctr < recordIArrayC.size(); Ctr++){
				vObjNumTab = (NumSubTabVb) recordIArrayC.get(Ctr);
				if (headCountVb.getRecordIndicator()== vObjNumTab.getNumSubTab()){%>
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
				<select  name="headcountStatus" id="lstHeadcountStatus" style="width:188px;" class='chosen-select'>
				<option name="headcountStatus" value="-1"><message:message code="select" /></option>
				<% for (Ctr = 0; Ctr < statusArrayC.size(); Ctr++){
					vObjNumTab = (NumSubTabVb) statusArrayC.get(Ctr);
					if (headCountVb.getHeadcountStatus()== vObjNumTab.getNumSubTab()){%>
						<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
					<%}else{%>
						<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
					<%}}%>
				</select>
		</td>
		<td nowrap id="tdID"><message:message code="sequence" />&nbsp;<span style="color:red;">*</span></td>
		 <td id="tdID">
		 	<input type="text" style="width: 375px;text-align: right;" autocomplete="off" size="25" 
			onkeypress="return blockNonNumbers(this, event, false, false);" onblur="blockNonNumbers(this, event, false, false);" 
			maxlength="4" value="<%=headCountVb.getSequenceHc()%>" id="txtSequenceHc" name="sequenceHc" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>
		<td nowrap id="tdID"><message:message code="country" />&nbsp;<span style="color:red;">*</span></td>
		 <td id="tdID">
			<input type="text" style="width: 180px;text-transform: uppercase" autocomplete="off" size="25" 
			onblur="fnEnterOnlyAlpha(event, this);" onkeyup="return fnEnterOnlyAlpha(event,this);" onkeypress="return fnEnterOnlyAlpha(event,this);" 
			maxlength="2" value="<%=headCountVb.getCountry()%>" id="txtCountry" name="country" class=" x-form-text x-form-field">
			<img src="resources/themes/images/nav_screen_23.png" id="imgCountry" class="magimg" onclick="fnCountryLeBook('txtCountry', 'txtLeBook', '', '<message:message code='countryLEBook' />')" />

		</td>
		<td nowrap id="tdID"><message:message code="leBook" />&nbsp;<span style="color:red;">*</span></td>
		 <td id="tdID">
			<input type="text" style="width: 375px;text-transform: uppercase" autocomplete="off" size="25" 
			onkeypress="return blockNonNumbers(this, event, false, false);" onblur="blockNonNumbers(this, event, false, false);" 
			maxlength="2" value="<%=headCountVb.getLeBook()%>" id="txtLeBook" name="leBook" class=" x-form-text x-form-field">
			<img src="resources/themes/images/nav_screen_23.png" id="imgLeBook" class="magimg" onclick="fnCountryLeBook('txtCountry', 'txtLeBook', '', '<message:message code='countryLEBook' />')" />
		</td>
	</tr>
	<tr>
	<td nowrap id="tdID"><message:message code="dataSource"/>&nbsp;<span style="color:red;">*</span></td>
		<td id="tdID">
		  <div id='tes'>
			<select  name="dataSource" id="lstDataSource" style="width:188px;" class='chosen-select'>
			<option value="-1"><message:message code="select" /></option>
			<% for (Ctr = 0; Ctr < dataSourceAC.size(); Ctr++){
				vObjAlphaTab = (AlphaSubTabVb) dataSourceAC.get(Ctr);
				if (headCountVb.getDataSource().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
					<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}else{%>
					<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}}%>
			</select>
		   </div>
		</td>
		<td nowrap id="tdID"><message:message code="year" />&nbsp;<span style="color:red;">*</span></td>
		 <td id="tdID">
			<input type="text" style="width: 375px;text-align: right;" autocomplete="off" size="25" 
			onkeypress="return blockNonNumbers(this, event, false, false);" onblur="blockNonNumbers(this, event, false, false);" 
			maxlength="4" value="<%=headCountVb.getYear()%>" id="txtYear" name="year" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>
		<td id="tdID" nowrap><message:message code="headCountType" /></td>
		<td id="tdID">
				<select  name="headcountType" id="lstHeadcountType" style="width:188px;" class='chosen-select'>
				<option value="-1"><message:message code="select" /></option>
				<% for (Ctr = 0; Ctr < headCountTypeAC.size(); Ctr++){
					vObjNumTab = (NumSubTabVb) headCountTypeAC.get(Ctr);
					if (headCountVb.getHeadcountType()== vObjNumTab.getNumSubTab()){%>
						<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
					<%}else{%>
						<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
					<%}}%>
				</select>
		</td>
		<td nowrap id="tdID"><message:message code="jobCode" /></td>
		 <td id="tdID">
			<input type="text" style="width: 375px;text-transform: uppercase" autocomplete="off" size="25" 
			onblur="fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
			maxlength="10" value="<%=headCountVb.getJobCode()%>" id="txtJobCode" name="jobCode" class=" x-form-text x-form-field">
			<img src="resources/themes/images/nav_screen_23.png" id="imgJobCode" class="magimg" onclick="fnJobCodes('txtJobCode', '', '<message:message code='jobCode' />')" />

		</td>
	</tr>
	<tr>
		<td nowrap id="tdID"><message:message code="positionGrade"/></td>
		<td id="tdID">
			<select  name="positionGrade" id="lstPositionGrade" style="width:188px;" class='chosen-select'>
			<option value="-1"><message:message code="select" /></option>
			<% for (Ctr = 0; Ctr < positionGradeAC.size(); Ctr++){
				vObjAlphaTab = (AlphaSubTabVb) positionGradeAC.get(Ctr);
				if (headCountVb.getPositionGrade().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
					<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}else{%>
					<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}}%>
			</select>
		</td>
		<td nowrap id="tdID"><message:message code="nationality" /></td>
		 <td id="tdID">
			<input type="text" style="width: 375px;text-transform: uppercase" autocomplete="off" size="25" 
			onblur="fnEnterOnlyAlpha(event, this);" onkeyup="return fnEnterOnlyAlpha(event,this);" onkeypress="return fnEnterOnlyAlpha(event,this);" 
			maxlength="2" value="<%=headCountVb.getNationality()%>" id="txtNationality" name="nationality" class=" x-form-text x-form-field">
			<img src="resources/themes/images/nav_screen_23.png" id="imgNationality" class="magimg" onclick="fnCountryLocal('txtNationality','','<message:message code='nationality' />')" />

		</td>
	</tr>
	<tr>	
		<td nowrap id="tdID"><message:message code="visionOUC" /></td>
		<td id="tdID">
			<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="visionOuc" style="width: 180px;text-transform: uppercase;" 
			maxlength="20" id="txtVisionOuc" value="<%=headCountVb.getVisionOuc()%>" 
			onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);"  onBlur="fnEnterAlphaNumber(event, this);fnClearVisionOuc();">
			<img src="images/nav_screen_23.png" id="imgtxtVisionOuc" class="magimg" onclick="fnVisionOuc('txtVisionOuc','txtVisionOucDesc','txtCountry','txtLeBook', '<message:message code='visionOUC'/>')"/>
		</td>
		<td nowrap id="tdID"><message:message code="description" /></td>
		 <td id="tdID">
			<input type="text" style="width: 375px;" autocomplete="off" size="25"  
			maxlength="45" value="<%=headCountVb.getVisionOucDesc()%>" readonly="readonly" id="txtVisionOucDesc" name="visionOucDesc" class=" x-form-text x-form-field">
		</td>
	</tr>
</table>
	<tr>
		<td colspan="12" id="tdID"><hr id="hrcol"></td>
	</tr>
    <tr>
		<td colspan="4" id="tdID"><h1 style="font-size:12px;padding-left: 5px;padding-bottom: 8px;color: #29ABE1 !important"><message:message code="balances"/></h1></td>
	</tr>
	<table border="0"  id="tableID"  width="100%" cellpadding="0" cellspacing="1">
	<tr>
            <td nowrap id="tdID1" style="padding-left: 10px;"><message:message code="jan"/></td>
               	<td id="" style=" padding-left:10px;">
				<input type="text" style="width: 100px;text-align:right;text-transform: uppercase" autocomplete="off" 
				size="25" onfocus="replaceingComma(event);" onblur="extractNumber(this,6,2,false);fnAddComma(this, 2);" 
				onkeypress="return blockNonNumbers(this, event, true, false);" onKeyUp="extractNumber(this,6,2,false);blockNonNumbers(this, event, true, false);addZeroDecimal(this)"
				maxlength="9" value="<%=headCountVb.getCount01()%>" id="txtCount01" name="count01" class=" x-form-text x-form-field">
			</td>
			<td nowrap id="tdID1" style="padding-left: 10px;"><message:message code="feb"/></td>
               	<td id="" style=" padding-left:10px;">
				<input type="text" style="width: 100px;text-align:right;text-transform: uppercase" autocomplete="off" 
				size="25" onfocus="replaceingComma(event);" onblur="extractNumber(this,6,2,false);fnAddComma(this, 2);" 
				onkeypress="return blockNonNumbers(this, event, true, false);" onKeyUp="extractNumber(this,6,2,false);blockNonNumbers(this, event, true, false);addZeroDecimal(this)"
				maxlength="9" value="<%=headCountVb.getCount02()%>" id="txtCount02" name="count02" class=" x-form-text x-form-field">
			</td>
			<td nowrap id="tdID1" style="padding-left: 10px;"><message:message code="mar" /></td>
            <td id="" style=" padding-left:10px;">
				<input type="text" style="width: 100px;text-align:right;text-transform: uppercase" autocomplete="off" 
				size="25" onfocus="replaceingComma(event);" onblur="extractNumber(this,6,2,false);fnAddComma(this, 2);" 
				onkeypress="return blockNonNumbers(this, event, true, false);" onKeyUp="extractNumber(this,6,2,false);blockNonNumbers(this, event, true, false);addZeroDecimal(this)"
				maxlength="9" value="<%=headCountVb.getCount03()%>" id="txtCount03" name="count03" class=" x-form-text x-form-field">
			</td>
			<td nowrap id="tdID1"><message:message code="apr" /></td>
                <td id="" style=" padding-left:10px;">
				<input type="text" style="width: 100px;text-align:right;text-transform: uppercase" autocomplete="off" 
				size="25" onfocus="replaceingComma(event);" onblur="extractNumber(this,6,2,false);fnAddComma(this, 2);" 
				onkeypress="return blockNonNumbers(this, event, true, false);" onKeyUp="extractNumber(this,6,2,false);blockNonNumbers(this, event, true, false);addZeroDecimal(this)"
				maxlength="9" value="<%=headCountVb.getCount04()%>" id="txtCount04" name="count04" class=" x-form-text x-form-field">
			</td>
            <td nowrap id="tdID1"><message:message code="may" /></td>
               	<td id="" style=" padding-left:10px;">
				<input type="text" style="width: 100px;text-align:right;text-transform: uppercase" autocomplete="off" 
				size="25" onfocus="replaceingComma(event);" onblur="extractNumber(this,6,2,false);fnAddComma(this, 2);" 
				onkeypress="return blockNonNumbers(this, event, true, false);" onKeyUp="extractNumber(this,6,2,false);blockNonNumbers(this, event, true, false);addZeroDecimal(this)"
				maxlength="9" value="<%=headCountVb.getCount05()%>" id="txtCount05" name="count05" class=" x-form-text x-form-field">
			</td>
            <td nowrap id="tdID1"><message:message code="jun" /></td>
             	<td id="" style=" padding-left:10px;">
				<input type="text" style="width: 100px;text-align:right;text-transform: uppercase" autocomplete="off" 
				size="25" onfocus="replaceingComma(event);" onblur="extractNumber(this,6,2,false);fnAddComma(this, 2);" 
				onkeypress="return blockNonNumbers(this, event, true, false);" onKeyUp="extractNumber(this,6,2,false);blockNonNumbers(this, event, true, false);addZeroDecimal(this)"
				maxlength="9" value="<%=headCountVb.getCount06()%>" id="txtCount06" name="count06" class=" x-form-text x-form-field">
			</td>
            </tr>
              <tr>
              <td nowrap id="tdID1" style="padding-left: 10px;"><message:message code="jul" /></td>
              <td id="" style=" padding-left:10px;padding-top: 10px;">
				<input type="text" style="width: 100px;text-align:right;text-transform: uppercase" autocomplete="off" 
				size="25" onfocus="replaceingComma(event);" onblur="extractNumber(this,6,2,false);fnAddComma(this, 2);" 
				onkeypress="return blockNonNumbers(this, event, true, false);" onKeyUp="extractNumber(this,6,2,false);blockNonNumbers(this, event, true, false);addZeroDecimal(this)"
				maxlength="9" value="<%=headCountVb.getCount07()%>" id="txtCount07" name="count07" class=" x-form-text x-form-field">
			</td>
            <td nowrap id="tdID1" style="padding-left: 10px;"><message:message code="aug" /></td>
             <td id="" style=" padding-left:10px;padding-top: 10px;">
				<input type="text" style="width: 100px;text-align:right;text-transform: uppercase" autocomplete="off" 
				size="25" onfocus="replaceingComma(event);" onblur="extractNumber(this,6,2,false);fnAddComma(this, 2);" 
				onkeypress="return blockNonNumbers(this, event, true, false);" onKeyUp="extractNumber(this,6,2,false);blockNonNumbers(this, event, true, false);addZeroDecimal(this)"
				maxlength="9" value="<%=headCountVb.getCount08()%>" id="txtCount08" name="count08" class=" x-form-text x-form-field">
			</td>
            <td nowrap id="tdID1" style="padding-left: 10px"><message:message code="sep" /></td>
            <td id="" style=" padding-left:10px;padding-top: 10px;">
				<input type="text" style="width: 100px;text-align:right;text-transform: uppercase" autocomplete="off" 
				size="25" onfocus="replaceingComma(event);" onblur="extractNumber(this,6,2,false);fnAddComma(this, 2);" 
				onkeypress="return blockNonNumbers(this, event, true, false);" onKeyUp="extractNumber(this,6,2,false);blockNonNumbers(this, event, true, false);addZeroDecimal(this)"
				maxlength="9" value="<%=headCountVb.getCount09()%>" id="txtCount09" name="count09" class=" x-form-text x-form-field">
			</td>
            <td nowrap id="tdID1"><message:message code="oct" /></td>
            <td id="" style=" padding-left:10px;padding-top: 10px;">
				<input type="text" style="width: 100px;text-align:right;text-transform: uppercase" autocomplete="off" 
				size="25" onfocus="replaceingComma(event);" onblur="extractNumber(this,6,2,false);fnAddComma(this, 2);" 
				onkeypress="return blockNonNumbers(this, event, true, false);" onKeyUp="extractNumber(this,6,2,false);blockNonNumbers(this, event, true, false);addZeroDecimal(this)"
				maxlength="9" value="<%=headCountVb.getCount10()%>" id="txtCount10" name="count10" class=" x-form-text x-form-field">
			</td>
           <td nowrap id="tdID1"><message:message code="nov" /></td>
           <td id="" style=" padding-left:10px;padding-top: 10px;">
				<input type="text" style="width: 100px;text-align:right;text-transform: uppercase" autocomplete="off" 
				size="25" onfocus="replaceingComma(event);" onblur="extractNumber(this,6,2,false);fnAddComma(this, 2);" 
				onkeypress="return blockNonNumbers(this, event, true, false);" onKeyUp="extractNumber(this,6,2,false);blockNonNumbers(this, event, true, false);addZeroDecimal(this)"
				maxlength="9" value="<%=headCountVb.getCount11()%>" id="txtCount11" name="count11" class=" x-form-text x-form-field">
			</td>
            <td nowrap id="tdID1"><message:message code="dec" /></td>
            <td id="" style=" padding-left:10px;padding-top: 10px;">
				<input type="text" style="width: 100px;text-align:right;text-transform: uppercase" autocomplete="off" 
				size="25" onfocus="replaceingComma(event);" onblur="extractNumber(this,6,2,false);fnAddComma(this, 2);" 
				onkeypress="return blockNonNumbers(this, event, true, false);" onKeyUp="extractNumber(this,6,2,false);blockNonNumbers(this, event, true, false);addZeroDecimal(this)"
				maxlength="9" value="<%=headCountVb.getCount12()%>" id="txtCount12" name="count12" class=" x-form-text x-form-field">
			</td>
    </tr>
    </table>
	<tr>
		<td colspan="12" id="tdID"><hr id="hrcol"></td>
	</tr>
	<tr>
		<td colspan="4" id="tdID"><h1 style="font-size:12px;padding-left: 5px;color: #29ABE1 !important"><message:message code="mappings"/></h1></td>
	</tr>
	
	<tr>
	<table width="100%" cellspacing="1" cellpadding="0" border="0" id="tableID">
		<td nowrap id="tdID" style="width: 13%"><message:message code="mrlLine" /></td>
		 <td id="tdID" style="width:26%">
			<input type="text" style="width: 180px;" autocomplete="off" 
			size="25" onblur="fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
			maxlength="15" value="<%=headCountVb.getMrlLine()%>" readonly="readonly" id="txtMrlLine" name="mrlLine" class=" x-form-text x-form-field">
		</td>
		<td nowrap id="tdID"><message:message code="description" /></td>
		 <td id="tdID">
			<input type="text" style="width: 375px;" autocomplete="off" size="25" 
			maxlength="45" value="<%=headCountVb.getMrlLineDesc()%>" readonly="readonly" id="txtMrlLineDesc" name="mrlLineDesc" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>
		<td nowrap id="tdID" style="width: 13%"><message:message code="frlLine" /></td>
		 <td id="tdID" style="width:26%">
			<input type="text" style="width: 180px;" autocomplete="off" 
			size="25" onblur="fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
			maxlength="15" value="<%=headCountVb.getFrlLine()%>"  id="txtFrlLine" readonly="readonly" name="frlLine" class=" x-form-text x-form-field">
		</td>
		<td nowrap id="tdID"><message:message code="description" /></td>
		 <td id="tdID">
			<input type="text" style="width: 375px;;" autocomplete="off" size="25" 
			maxlength="45" value="<%=headCountVb.getFrlLineDesc()%>" readonly="readonly" id="txtFrlLineDesc" name="frlLineDesc" class=" x-form-text x-form-field">
		</td>
	</tr>
	</table>

	
	<% if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length() > 0){
		if("F".equalsIgnoreCase(strSeverity)){%>
			<script>
			actionType = '<%=ValidationUtil.isValid(headCountVb.getPreviousActionType())? headCountVb.getPreviousActionType() : actionType%>';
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
				var limit = document.frmHeadCount.elements.length;
				for (i=0;i<limit;i++) {
					document.frmHeadCount.elements[i].disabled = true;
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
		$('#txtDateLastBackup').datepick();
	});
	fnUpdateRestrication();
	document.getElementById('idPreviousActionType').value = actionType;
</script>
 </div>
</form>
<%if (actionType.equals("Clear") != true && (strSeverity == "S" || strSeverity == "")) {%>
 		<div width="100%" id="divMakerVerifier1">
		<div id="divMakerVerifierInner">
				<table border="0"  cellpadding="0" cellspacing="0"  id="makerTable1" width="98%">
					<tr style="background-color: #C9D8EB;">
						<td nowrap width="43.3%" style="padding-left:10px;padding-top:3px;padding-bottom:3px;">
							<b><message:message code="maker"/>&nbsp;&nbsp;&nbsp;:&nbsp;&nbsp;</b>
							<% if (headCountVb.getMaker() != 0){%> <%=headCountVb.getMaker()%> 
							<input type="hidden" name="htxtmainverifier" value="<%=headCountVb.getMaker()%>"/><%}%>					
						</td>
						<td nowrap width="33.3%" style="padding-top:3px;padding-bottom:3px;">
							<b><message:message code="name"/>&nbsp;:&nbsp;&nbsp;</b>
							<% if (headCountVb.getMaker() != 0){%> <%=headCountVb.getMakerName()%> <%}%>
							<input type="hidden" name="makerName" value="<%=headCountVb.getMakerName()%>"/>
						</td>
						<td nowrap style="float: right;padding-top:3px;padding-bottom:3px; padding-right: 10px;">
							<div style="width:190px;text-align: left;">
								<b><message:message code="dateCreated"/>&nbsp;&nbsp;:&nbsp;&nbsp;</b>
								<%=headCountVb.getDateCreation()%>
								<input type="hidden" name="dateCreation" value="<%=headCountVb.getDateCreation()%>"/>
							</div>
						</td>
					</tr>
			</table>
			<table border="0"  cellpadding="0" cellspacing="0"  id="makerTable1" width="98%">
					<tr style="background-color: #C9D8EB;">
					<td nowrap width="43.3%" style="padding-left:10px;padding-top:3px;padding-bottom:3px;">
						<b><message:message code="verifier" />&nbsp;:&nbsp;&nbsp;</b>
						<%if (headCountVb.getVerifier() != 0){%> <%=headCountVb.getVerifier()%> 
						<input type="hidden" name="htxtmainverifier" value="<%=headCountVb.getVerifier()%>"/><%}%>					
					</td>
					<td nowrap width="33.3%" style="padding-top:3px;padding-bottom:3px;">
						<b><message:message code="name" />&nbsp;:&nbsp;&nbsp;</b>
						<% if (headCountVb.getVerifier() != 0){%> <%=headCountVb.getVerifierName()%> <%}%>
						<input type="hidden" name="verifierName" value="<%=headCountVb.getVerifierName()%>"/>
					</td>
					<td nowrap style="float: right;padding-top:3px;padding-bottom:3px; padding-right: 10px;">
						<div style="width:190px;text-align: left;">
							<b><message:message code="dateModified" />&nbsp;:&nbsp;&nbsp;</b>
							<%=headCountVb.getDateLastModified()%>
							<input type="hidden" name="dateLastModified" value="<%=headCountVb.getDateLastModified()%>"/>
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
		<div onclick="lightclose();" title="<message:message code="clickToClose"/>"  style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
		<div id="show_hide" title="<message:message code="clickToMinimize"/>" style="margin-top:5px;cursor:pointer;" class="x-tool x-tool-toggle "></div>
		<span class="wowwindow-title"><message:message code="headcountQuery" /></span>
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