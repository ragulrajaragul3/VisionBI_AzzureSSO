<%@page import="com.vision.util.ValidationUtil"%>
<%@include file="taglib_includes.jsp" %>
<%@include file="MagnifierFunction.jsp"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@page import="com.vision.wb.HeadCountMappingsWb"%>
<%@page import="com.vision.wb.VisionVariablesWb"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.vb.StaffIdVb"%>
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
	StaffIdVb staffIdVb = null;
	NumSubTabVb vObjNumTab   = null;
	AlphaSubTabVb vObjAlphaTab = null;
	ArrayList statusArrayC = null;
	ArrayList recordIArrayC = null;
	ArrayList roleCodeAC = null;
	ArrayList vendorCodeAC = null;
	ArrayList stfAttribute1AC = null;
	ArrayList stfAttribute2AC = null;
	ArrayList stfAttribute3AC = null;
	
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
			 roleCodeAC = (ArrayList) list.get(2);
			 vendorCodeAC = (ArrayList) list.get(3);
			 stfAttribute1AC = (ArrayList) list.get(4);
			 stfAttribute2AC = (ArrayList) list.get(5);
			 stfAttribute3AC = (ArrayList) list.get(6);
		}		
	}
	if("Clear".equalsIgnoreCase(actionType)){
		staffIdVb = new StaffIdVb();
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
		staffIdVb = (StaffIdVb)exceptionCode.getOtherInfo();
		actionType = exceptionCode.getActionType();
	}
	if(request.getAttribute("QueryResults") != null){
		List queryList = (ArrayList)request.getAttribute("QueryResults");
		actionType = (String)queryList.get(0);
		exceptionCode = (ExceptionCode)queryList.get(1);
		staffIdVb = (StaffIdVb)exceptionCode.getOtherInfo();
		if(exceptionCode.getErrorCode()==16){
			strSeverity = "F";
			strResult = exceptionCode.getErrorMsg();
		}
	}
	String popup  ="";
	%>
<script type="text/javascript" src="js/jquery.dataTables.js"></script>
<script>
var dbStatus = '<%=staffIdVb.getDbStatus()%>';
screenVerificationReqd = '<%=staffIdVb.isVerificationRequired()%>';
actionType = '<%=actionType%>';
actionSeverity = 'S';
recordMaker = '<%=staffIdVb.getMaker()%>';
recordIndicator = '<%=staffIdVb.getRecordIndicator()%>';
actionSeverity = '<%=strSeverity%>';

function disableKeyFields(disableValue){
	document.frmStaffId.txtCountry.disabled = disableValue;
	document.frmStaffId.txtLeBook.disabled = disableValue;	
	document.frmStaffId.txtStaffId.disabled = disableValue;
	document.frmStaffId.lstRecordIndicator.disabled = disableValue;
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
	fnSubmitForm("clearStaffId.html","frmStaffId");
}
function fnCopy(){
	document.getElementById('idPreviousActionType').value = 'Copy';
	if(document.getElementById("divMakerVerifier1")){
		document.getElementById("divMakerVerifier1").style.display='none';
	}
	fnSetProfile('<%=staffIdVb.getRecordIndicator() == -1 ? 0 : staffIdVb.getRecordIndicator()%>','Copy','<%=staffIdVb.isVerificationRequired()%>','<%=staffIdVb.getMaker()%>',currentMaker, pAdd, pModify, pDelete, pInquiry, pVerification, actionSeverity);	
	disableKeyFields(false);
}
var ajx_req1;

function fnQuery(){
	document.getElementById('lightcontentreview').style.display='none';
	document.getElementById('fadecontentreview').style.display='none';
	<%if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length()>0){%>
		sessionStorage.removeItem("popup");
		disableKeyFields(false);
		$("#txtCsrfPreventionSalt").prop("disabled",false);
		fnSubmitForm("queryStaffId.html","frmStaffId");;	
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
		queryString = $("#frmStaffId").serialize();
	    if(ajx_req1){
		  	ajx_req1.abort();
	   	}
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'queryPopupStaffId.html?'+queryString,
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
	var country= '';
	var leBook= '';
	var staffId= '';
	if(document.getElementById('txtCountry')){
		country=document.getElementById('txtCountry').value;
	}
	if(document.getElementById('txtLeBook')){
		leBook=document.getElementById('txtLeBook').value;
	}
	if(document.getElementById('txtStaffId')){
		staffId=document.getElementById('txtStaffId').value;
	}
	var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
	var queryString='';
	queryString=queryString+'&country='+country;
	queryString=queryString+'&leBook='+leBook;
	queryString=queryString+'&staffId='+staffId;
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
 	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'reviewStaffId.html?'+queryString,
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
$('#txtStaffId').val($('#txtStaffId').val().toUpperCase());
	if(!stringHasValue(document.getElementById('txtCountry').value)){
		showAlert("<message:message code='country' javaScriptEscape='true' />", "<message:message code='alertCountry' javaScriptEscape='true' />", "error", 'txtCountry');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtLeBook').value)){
		showAlert("<message:message code='leBook' javaScriptEscape='true' />", "<message:message code='alertlebook' javaScriptEscape='true' />", "error", 'txtLeBook');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtStaffId').value)){
		showAlert("<message:message code='staffId' javaScriptEscape='true' />", "<message:message code='alertStaffId' javaScriptEscape='true' />", "error", 'txtStaffId');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtStaffName').value)){
		showAlert("<message:message code='staffName' javaScriptEscape='true' />", "<message:message code='alertStaffName' javaScriptEscape='true' />", "error", 'txtStaffName');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtDateOfEmployment').value)){
		showAlert("<message:message code='dateOfEmployment' javaScriptEscape='true' />", "<message:message code='alertDateOfEmployment' javaScriptEscape='true' />", "error", 'txtDateOfEmployment');
		return false;
	}
	if (document.getElementById('lstRoleCode').value =='-1'){
		showAlert("<message:message code='roleCode' javaScriptEscape='true' />", "<message:message code='alertRoleCode' javaScriptEscape='true' />", "error", 'lstRoleCode');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtReportingLine').value)){
		showAlert("<message:message code='reportingLine' javaScriptEscape='true' />", "<message:message code='alertReportingLine' javaScriptEscape='true' />", "error", 'txtReportingLine');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtVisionOuc').value)){
		showAlert("<message:message code='visionOuc' javaScriptEscape='true' />", "<message:message code='alertVisionOUC' javaScriptEscape='true' />", "error", 'txtVisionOuc');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtGradeCode').value)){
		showAlert("<message:message code='gradeCode' javaScriptEscape='true' />", "<message:message code='alertGradeCode' javaScriptEscape='true' />", "error", 'txtGradeCode');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtCostCenter').value)){
		showAlert("<message:message code='costCenter' javaScriptEscape='true' />", "<message:message code='alertCostCenter' javaScriptEscape='true' />", "error", 'txtCostCenter');
		return false;
	}
	
	if (document.getElementById('lstVendorCode').value =='-1'){
		showAlert("<message:message code='vendorCode' javaScriptEscape='true' />", "<message:message code='alertVendorCode' javaScriptEscape='true' />", "error", 'lstVendorCode');
		return false;
	}
	if (document.getElementById('lstStaffAttribute1').value =='-1'){
		showAlert("<message:message code='staffAttribute1' javaScriptEscape='true' />", "<message:message code='alertStaffAttribute1' javaScriptEscape='true' />", "error", 'lstStaffAttribute1');
		return false;
	}
	if (document.getElementById('lstStaffAttribute2').value =='-1'){
		showAlert("<message:message code='staffAttribute2' javaScriptEscape='true' />", "<message:message code='alertStaffAttribute2' javaScriptEscape='true' />", "error", 'lstStaffAttribute2');
		return false;
	}
	if (document.getElementById('lstStaffAttribute3').value =='-1'){
		showAlert("<message:message code='staffAttribute3' javaScriptEscape='true' />", "<message:message code='alertStaffAttribute3' javaScriptEscape='true' />", "error", 'lstStaffAttribute3');
		return false;
	}
	
	if(document.getElementById('lstStfStatus').value =='-1'){
		document.getElementById('lstStfStatus').value = '0';
		$('#lstStfStatus').trigger("liszt:updated");
	}
	return true;
}
function fnAdd(){
	if(fnValidate()){
		if(document.getElementById('lstStfStatus').value!= 0){
			$.msgBox({
			    title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertAdditionofonlyactiverecordisallowed' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstStfStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstStfStatus').focus(); }
			});
			return;
		}
		fnSubmitForm("addStaffId.html","frmStaffId");
	}
}
function fnModify(){
	if(fnValidate()){
		if(dbStatus == 9 && document.getElementById('lstStfStatus').value == 9){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertCannotmodifyadeletedrecord' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstStfStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstStfStatus').focus(); }
			});			
			return false;
		}
		if(document.getElementById('lstRecordIndicator').value == 3){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertDeletePendingrecordscannotbemodified' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstStfStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstStfStatus').focus(); }
			});
			return false;
		}
		if(document.getElementById('lstStfStatus').value == 9){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertDeleteStatuscannotbesetthroughModifyoption' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstStfStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstStfStatus').focus(); }
			});
			return false;
		}
		if ((!(dbStatus == 0)) && (!(document.getElementById('lstStfStatus').value == 0))){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertModifyallowedonlyforActiveRecord' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstStfStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstStfStatus').focus(); }
			});
			return false;
		}
		if(document.getElementById('lstRecordIndicator').selectedItem && document.getElementById('lstRecordIndicator').value == 2 
				&& document.getElementById('lstStfStatus').selectedItem && (document.getElementById('lstStfStatus').value == 1 
						|| document.getElementById('lstStfStatus').value == 9 || document.getElementById('lstStfStatus').value == 2)){
			document.getElementById('lstStfStatus').focus();
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertOnlyactiverecordisallowedforAddPending' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstStfStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstStfStatus').focus(); }
			});
			return false;
		}
		if(document.getElementById('lstRecordIndicator').value == 2 && document.getElementById('lstStfStatus').value !=0){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertOnlyactiverecordisallowedforAddPending' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstStfStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstStfStatus').focus(); }
			});
			return false;
		}
		if(document.getElementById('lstRecordIndicator').selectedItem && document.getElementById('lstRecordIndicator').value == -1 
				&& document.getElementById('lstStfStatus').value != 0){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertAdditionofonlyactiverecordisallowed' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstStfStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstStfStatus').focus(); }
			});
			return false;
		}
		fnSubmitForm("modifyStaffId.html","frmStaffId");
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
		fnSubmitForm("deleteStaffId.html","frmStaffId");
	}
}
function fnApprove(){
	if(fnValidate()){
		fnSubmitForm("approveStaffId.html","frmStaffId");
	}
}
function fnReject(){
	if(fnValidate()){
		fnSubmitForm("rejectStaffId.html","frmStaffId");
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
	fnSubmitForm("queryStaffId.html","frmStaffId");
}
function fnClearVisionOUC(){
	if(!stringHasValue(document.getElementById('txtVisionOuc').value)){
		document.getElementById('txtVisionOucDesc').value = "";	
	}
}
function fnClearGradeCode(){
	if(!stringHasValue(document.getElementById('txtGradeCode').value)){
		document.getElementById('txtGradeCodeDesc').value = "";	
	}
}
function fnClearReportingLine(){
	if(!stringHasValue(document.getElementById('txtReportingLine').value)){
		document.getElementById('txtReportingLineName').value = "";	
	}
}

$(document).ready(function() {
	if(actionType=='Clear'){
		sessionStorage.setItem("popup",'');
	}
});
$(document).ready(function() {

	var cenH=$('#center').parent().height();
	var mvH=65;

	<% if("Clear".equalsIgnoreCase(actionType)){%>
		var dataH=cenH - mvH+"px";
	<%}else{%>
		var dataH=cenH - mvH+"px";
		
	<%}%>
	$('#mainDiv').css('height',dataH);
});
</script>
<div id="mainDiv">
<form  action="post" name="frmStaffId" id="frmStaffId">
<input type="hidden" id="popup" name="popup"/>
<input type="hidden" id="idPreviousActionType" name="previousActionType"/>
<input type="hidden" name="dateCreation" value="<%=staffIdVb.getDateCreation()%>"/>
<input type="hidden" name="dateLastModified" value="<%=staffIdVb.getDateLastModified()%>"/>
<input type="hidden" name="maker" value="<%=staffIdVb.getMaker()%>"/>
<input type="hidden" name="verifier" value="<%=staffIdVb.getVerifier()%>"/>
	<input type="hidden" name="csrfPreventionSalt" id="txtCsrfPreventionSalt" value="<c:out value='${csrfPreventionSalt}'/>"/>
<table border="0"  id="tableID"  width="100%" cellpadding="0" cellspacing="1">
<tbody>
	<tr>
		<td nowrap><message:message code="recordIndicator" /></td>
		<td >
	       <select  name="recordIndicator" id="lstRecordIndicator" style="width:188px;" class='chosen-select'>
	       <option value="-1"><message:message code="select"/></option>
	       <% for (Ctr = 0; Ctr < recordIArrayC.size(); Ctr++){
				vObjNumTab = (NumSubTabVb) recordIArrayC.get(Ctr);
				if (staffIdVb.getRecordIndicator()== vObjNumTab.getNumSubTab()){%>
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
				<select  name="stfStatus" id="lstStfStatus" style="width:188px;" class='chosen-select'>
				<option value="-1"><message:message code="select"/></option>
				<% for (Ctr = 0; Ctr < statusArrayC.size(); Ctr++){
					vObjNumTab = (NumSubTabVb) statusArrayC.get(Ctr);
					if (staffIdVb.getStfStatus()== vObjNumTab.getNumSubTab()){%>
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
			maxlength="2" value="<%=staffIdVb.getCountry()%>" id="txtCountry" name="country" class=" x-form-text x-form-field"/>
			<img src="resources/themes/images/nav_screen_23.png" id="imgCountry" class="magimg" onclick="fnCountryLeBook('txtCountry', 'txtLeBook', '', '<message:message code='countryLEBook' />')" />

		</td>
		<td nowrap id="tdID"><message:message code="leBook" />&nbsp;<span style="color:red;">*</span></td>
		 <td id="tdID">
			<input type="text" style="width: 370px;text-transform: uppercase" autocomplete="off" size="25" 
		onkeypress="return blockNonNumbers(this, event, false, false);" onKeyUp="blockNonNumbers(this, event, false, false);"
			maxlength="2" value="<%=staffIdVb.getLeBook()%>" id="txtLeBook" name="leBook" class=" x-form-text x-form-field"/>
			<img src="resources/themes/images/nav_screen_23.png" id="imgLeBook" class="magimg" onclick="fnCountryLeBook('txtCountry', 'txtLeBook', '', '<message:message code='countryLEBook' />')" />
		</td>
	</tr>
	<tr>
	   <td nowrap id="tdID"><message:message code="staffId" />&nbsp;<span style="color:red;">*</span></td>
			<td id="tdID">
			<input type="text" style="width: 180px;text-transform: uppercase" autocomplete="off" maxlength="10"
			 size="25" id="txtStaffId" name="staffId" value="<%=staffIdVb.getStaffId()%>" 
			 onblur="fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);"
			 class=" x-form-text x-form-field">
		</td>
			<td nowrap id="tdID"><message:message code="name" /></td>
				 <td id="tdID">
					<input type="text" style="width: 370px;" autocomplete="off" size="25" maxlength="45" 
					value="<%=staffIdVb.getStaffName()%>" id="txtStaffName" name="staffName" class=" x-form-text x-form-field"/>
			</td>
	 </tr> 
  <tr>
	    <td nowrap id="tdID"><message:message code="dateOfEmployment" /></td>
			<td id="tdID">
			<input type="text" style="width: 180px;text-transform: uppercase" autocomplete="off" maxlength="10"
			 size="25"  id="txtDateOfEmployment" name="dateOfEmployment" value="<%=staffIdVb.getDateOfEmployment()%>" 
			class=" x-form-text x-form-field">
		 </td>
	
     <td nowrap id="tdID"><message:message code="roleCode" /></td>
		<td id="tdID">
			<select  name="roleCode" id="lstRoleCode" style="width:378px;" class='chosen-select'>
			<option value="-1"><message:message code="select"/></option>
			<% for (Ctr = 0; Ctr < roleCodeAC.size(); Ctr++){
				vObjAlphaTab = (AlphaSubTabVb) roleCodeAC.get(Ctr);
				if (staffIdVb.getRoleCode().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
					<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}else{%>
					<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}}%>
			</select>
	  </td>
    </tr>     
      <tr>
	   <td nowrap id="tdID"><message:message code="reportingLine" /></td>
			<td id="tdID">
			<input type="text" style="width: 180px;text-transform: uppercase" autocomplete="off" maxlength="10"
			 size="25" id="txtReportingLine" name="reportingLine" value="<%=staffIdVb.getReportingLine()%>" 
			 onblur="fnEnterAlphaNumber(event, this);fnClearReportingLine()" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);"class=" x-form-text x-form-field"/>
			<img src="resources/themes/images/nav_screen_23.png"class="magimg" onclick="fnStaffIds('txtReportingLine', 'txtReportingLineName', 'txtCountry', 'txtLeBook','<message:message code='reportingLine' />')" /> 
		 </td>
		 <td nowrap id="tdID"><message:message code="name" /></td>
				 <td id="tdID">
					<input type="text" style="width: 370px;" autocomplete="off" size="25" maxlength="45" readonly="readonly"
					value="<%=staffIdVb.getReportingLineName()!=null?staffIdVb.getReportingLineName():""%>" id="txtReportingLineName" name="reportingLineName" class=" x-form-text x-form-field"/>
		 </td>
	 </tr>
                      
      <tr>
	   <td nowrap id="tdID"><message:message code="visionOuc" /></span></td>
			<td id="tdID">
			<input type="text" style="width: 180px;text-transform: uppercase" autocomplete="off" maxlength="10"
			 size="25"  id="txtVisionOuc" name="visionOuc" value="<%=staffIdVb.getVisionOuc()%>" 
			 onblur="fnEnterAlphaNumber(event, this);fnClearVisionOUC()" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);"class=" x-form-text x-form-field"/>
			<img src="resources/themes/images/nav_screen_23.png"class="magimg" onclick="fnVisionOuc('txtVisionOuc', 'txtVisionOucDesc', 'txtCountry', 'txtLeBook','<message:message code='visionOuc' />')" /> 
		 </td>
			<td nowrap id="tdID"><message:message code="description" /></td>
				 <td id="tdID">
					<input type="text" style="width: 370px;" autocomplete="off" size="25" maxlength="45" readonly="readonly"
					value="<%=staffIdVb.getVisionOucDesc()!=null?staffIdVb.getVisionOucDesc():""%>" id="txtVisionOucDesc" name="visionOucDesc" class=" x-form-text x-form-field"/>
			</td>
	   </tr>       
       <tr>
	   <td nowrap id="tdID"><message:message code="gradeCode" /></span></td>
		 <td id="tdID">
			<input type="text" style="width: 180px;text-transform: uppercase" autocomplete="off" maxlength="10"
			 size="25"  id="txtGradeCode" name="gradeCode" value="<%=staffIdVb.getGradeCode()%>" 
			 onblur="fnEnterAlphaNumber(event, this);fnClearGradeCode()" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);"class=" x-form-text x-form-field"/>
			<img src="resources/themes/images/nav_screen_23.png"class="magimg" onclick="fnGradeCode('txtGradeCode', 'txtGradeCodeDesc','<message:message code='gradeCode' />')" /> 
		 </td>
			<td nowrap id="tdID"><message:message code="description" /></td>
				 <td id="tdID">
					<input type="text" style="width: 370px;" autocomplete="off" size="25" maxlength="45" readonly="readonly" 
					value="<%=staffIdVb.getGradeCodeDesc()!=null?staffIdVb.getGradeCodeDesc():""%>" id="txtGradeCodeDesc" name="gradeCodeDesc" class=" x-form-text x-form-field"/>
			</td>
	  </tr>  
	<tr>
	  <td nowrap id="tdID"><message:message code="costCenter" /></td>
			<td id="tdID">
			<input type="text" style="width: 180px;text-transform: uppercase" autocomplete="off" maxlength="10"
			 size="25" id="txtCostCenter" name="costCenter" value="<%=staffIdVb.getCostCenter()%>"
			 onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
			class=" x-form-text x-form-field">
			<img src="resources/themes/images/nav_screen_23.png"class="magimg" onclick="fnCostCenter('txtCostCenter','','<message:message code='costCenter' />')" /> 
		 </td>
	
      <td nowrap id="tdID"><message:message code="vendorCode" /></td>
		<td id="tdID">
			<select  name="vendorCode" id="lstVendorCode" style="width:378px;" class='chosen-select'>
			<option value="-1"><message:message code="select"/></option>
			<% for (Ctr = 0; Ctr < vendorCodeAC.size(); Ctr++){
				vObjAlphaTab = (AlphaSubTabVb) vendorCodeAC.get(Ctr);
				if (staffIdVb.getVendorCode().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
					<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}else{%>
					<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}}%>
			</select>
		  </td>
    </tr>   
         
     <tr>
        <td nowrap id="tdID"><message:message code="cbaUserId" /></td>
		  <td id="tdID">
		   <input type="text" style="width: 180px;" autocomplete="off" maxlength="20"
			 size="25" id="txtCbaUserId" name="cbaUserId" value="<%=staffIdVb.getCbaUserId()%>" 
			 class=" x-form-text x-form-field">
		  </td> 
      </tr>    
		    <tr> 
		         <td nowrap id="tdID"><message:message code="staffAttribute1" /></td>
				<td id="tdID">
					<select  name="stfAttribute1" id="lstStaffAttribute1" style="width:188px;" class='chosen-select'>
					<option value="-1"><message:message code="select"/></option>
					<% for (Ctr = 0; Ctr < stfAttribute1AC .size(); Ctr++){
						vObjAlphaTab = (AlphaSubTabVb) stfAttribute1AC .get(Ctr);
						if (staffIdVb.getStfAttribute1().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
							<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
						<%}else{%>
							<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
						<%}}%>
					</select>
			 </td>
		        <td nowrap id="tdID"><message:message code="staffAttribute2" /></td>
				<td id="tdID">
					<select  name="stfAttribute2" id="lstStaffAttribute2" style="width:378px;" class='chosen-select'>
					<option value="-1"><message:message code="select"/></option>
					<% for (Ctr = 0; Ctr < stfAttribute2AC.size(); Ctr++){
						vObjAlphaTab = (AlphaSubTabVb) stfAttribute2AC.get(Ctr);
						if (staffIdVb.getStfAttribute2().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
							<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
						<%}else{%>
							<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
						<%}}%>
					</select>
				</td>
           </tr>                          
        <tr>
            <td nowrap id="tdID"><message:message code="staffAttribute3" /></td>
				<td id="tdID">
					<select  name="stfAttribute3" id="lstStaffAttribute3" style="width:188px;" class='chosen-select'>
					<option value="-1"><message:message code="select"/></option>
					<% for (Ctr = 0; Ctr < stfAttribute3AC.size(); Ctr++){
						vObjAlphaTab = (AlphaSubTabVb) stfAttribute3AC.get(Ctr);
						if (staffIdVb.getStfAttribute3().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
							<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
						<%}else{%>
							<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
						<%}}%>
					</select>
			</td>
          </tr>
    </tbody>
</table>

	
	<% if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length() > 0){
		if("F".equalsIgnoreCase(strSeverity)){%>
			<script>
			actionType = '<%=staffIdVb.getPreviousActionType()%>';
			showAlert("<message:message code='error' javaScriptEscape='true' />", "<%=strResult%>", "error", '');			
			</script>	
	<%}else if("S".equalsIgnoreCase(strSeverity)){%>
			<script>
				$.msgBox({
				    title:"<message:message code='success' javaScriptEscape='true'/>",
				    content:"<%=strResult%>"
				});
				var limit = document.frmStaffId.elements.length;
				for (i=0;i<limit;i++) {
					document.frmStaffId.elements[i].disabled = true;
				}
			</script>
	<%}}%>
	<% if(!"Clear".equalsIgnoreCase(actionType) && ("S".equalsIgnoreCase(strSeverity))){%>
	<script type="text/javascript">
		disableKeyFields(true);
	</script>
	<% }%>
	<script type="text/javascript">
	$(function() {
		$('#txtDateLastBackup').datepick();
		$('#txtDateOfEmployment').datepick();
	});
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
							<% if (staffIdVb.getMaker() != 0){%> <%=staffIdVb.getMaker()%> 
							<input type="hidden" name="htxtmainverifier" value="<%=staffIdVb.getMaker()%>"/><%}%>					
						</td>
						<td nowrap width="33.3%" style="padding-top:3px;padding-bottom:3px;">
							<b><message:message code="name"/>&nbsp;:&nbsp;&nbsp;</b>
							<% if (staffIdVb.getMaker() != 0){%> <%=staffIdVb.getMakerName()%> <%}%>
							<input type="hidden" name="makerName" value="<%=staffIdVb.getMakerName()%>"/>
						</td>
						<td nowrap style="float: right;padding-top:3px;padding-bottom:3px; padding-right: 10px;">
							<div style="width:190px;text-align: left;">
								<b><message:message code="dateCreated"/>&nbsp;&nbsp;:&nbsp;&nbsp;</b>
								<%=staffIdVb.getDateCreation()%>
								<input type="hidden" name="dateCreation" value="<%=staffIdVb.getDateCreation()%>"/>
							</div>
						</td>
					</tr>
			</table>
			<table border="0"  cellpadding="0" cellspacing="0"  id="makerTable1" width="98%">
					<tr style="background-color: #C9D8EB;">
					<td nowrap width="43.3%" style="padding-left:10px;padding-top:3px;padding-bottom:3px;">
						<b><message:message code="verifier" />&nbsp;:&nbsp;&nbsp;</b>
						<%if (staffIdVb.getVerifier() != 0){%> <%=staffIdVb.getVerifier()%> 
						<input type="hidden" name="htxtmainverifier" value="<%=staffIdVb.getVerifier()%>"/><%}%>					
					</td>
					<td nowrap width="33.3%" style="padding-top:3px;padding-bottom:3px;">
						<b><message:message code="name" />&nbsp;:&nbsp;&nbsp;</b>
						<% if (staffIdVb.getVerifier() != 0){%> <%=staffIdVb.getVerifierName()%> <%}%>
						<input type="hidden" name="verifierName" value="<%=staffIdVb.getVerifierName()%>"/>
					</td>
					<td nowrap style="float: right;padding-top:3px;padding-bottom:3px; padding-right: 10px;">
						<div style="width:190px;text-align: left;">
							<b><message:message code="dateModified" />&nbsp;:&nbsp;&nbsp;</b>
							<%=staffIdVb.getDateLastModified()%>
							<input type="hidden" name="dateLastModified" value="<%=staffIdVb.getDateLastModified()%>"/>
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
		<span class="wowwindow-title"><message:message code="StaffIdQuery" /></span>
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