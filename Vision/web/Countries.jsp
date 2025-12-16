<%@page import="com.vision.util.ValidationUtil"%>
<%@include file="taglib_includes.jsp" %>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@page import="com.vision.wb.CountriesWb"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.vb.CountriesVb"%>
<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@include file="StringUtils.jsp"%>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<%	/* JSP Variables Initialisation */
  	String actionType = "Clear";
	String prvActionType = "Clear";
  	String strMakerName       = "";
  	String strResult = "";
  	String strSeverity = "S";
  	int Ctr =0;
	String strVerifierName    = "";
	CountriesVb countriesVb = null;
	NumSubTabVb vObjNumTab   = null;
	AlphaSubTabVb vObjAlphaTab = null;
	ArrayList<NumSubTabVb> arrListgeoConCodes = null;
	ArrayList<NumSubTabVb> arrListgeoSubConCodes = null;
	ArrayList<NumSubTabVb> statusAC = null;
	ArrayList<NumSubTabVb> arrListRecordIndicator = null;
	ArrayList<NumSubTabVb> arrListmanagementRegions = null;
	ArrayList<AlphaSubTabVb> arrListisoCountries = null;
	ArrayList<AlphaSubTabVb> arrListmarketingGroups = null;
	ArrayList<AlphaSubTabVb> arrListreportingGroups = null;
	ArrayList<AlphaSubTabVb> arrListattributes1 = null;
	ArrayList<AlphaSubTabVb> arrListattributes2 = null;
	ArrayList<AlphaSubTabVb> arrListcontinents = null;
	ExceptionCode exceptionCode = null;
	HttpSession httpses = request.getSession();
	int queryPopupLength = -1;
	if(session.getAttribute("QueryPopupResult")!=null){
		String listResult =(String) session.getAttribute("QueryPopupResult");
		queryPopupLength = Integer.parseInt(listResult);
	}
	if(httpses.getAttribute("pageLoadValues") != null){
		List list = (ArrayList)httpses.getAttribute("pageLoadValues");
		if (list != null && list.size()>0){
			statusAC = (ArrayList) list.get(0);
			arrListRecordIndicator = (ArrayList) list.get(1);
			arrListgeoConCodes = (ArrayList) list.get(2);
			arrListgeoSubConCodes = (ArrayList) list.get(3);
			arrListmanagementRegions = (ArrayList) list.get(4);
			arrListisoCountries = (ArrayList) list.get(5);
			arrListmarketingGroups = (ArrayList) list.get(6);
			arrListreportingGroups = (ArrayList) list.get(7);
			arrListattributes1 = (ArrayList) list.get(8);
			arrListattributes2 = (ArrayList) list.get(9);
			arrListcontinents = (ArrayList) list.get(10);
		}		
	}
	if("Clear".equalsIgnoreCase(actionType)){
		countriesVb = new CountriesVb();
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
		countriesVb = (CountriesVb)exceptionCode.getOtherInfo();
		actionType = exceptionCode.getActionType();
	}
	if(request.getAttribute("QueryResults") != null){
		List queryList = (ArrayList)request.getAttribute("QueryResults");
		actionType = (String)queryList.get(0);
		exceptionCode = (ExceptionCode)queryList.get(1);
		countriesVb = (CountriesVb)exceptionCode.getOtherInfo();
		if(exceptionCode.getErrorCode()==16){
			strSeverity = "F";
			strResult = exceptionCode.getErrorMsg();
		}
	}
	String popup  ="";
	String locale = (String)session.getAttribute("locale");

	%>
<script type="text/javascript" src="js/jquery.dataTables.js"></script>
<script>
var dbStatus = '<%=countriesVb.getDbStatus()%>';
screenVerificationReqd = '<%=countriesVb.isVerificationRequired()%>';
actionType = '<%=actionType%>';
recordMaker = '<%=countriesVb.getMaker()%>';
recordIndicator = '<%=countriesVb.getRecordIndicator()%>';
actionSeverity = '<%=strSeverity%>';
function fnUpdateRestrication(){
	if(updateRestriction == "Y"){
		if(stringHasValue(updateRestCountry)){
			document.frmSchemeCode.txtCountry.value = updateRestCountry;
			document.frmSchemeCode.txtCountry.disabled = true;
		}
	}
}
function disableKeyFields(disableValue){
	document.frmCountries.txtCountry.disabled = disableValue;
	document.frmCountries.lstRecordIndicator.disabled = disableValue;
	$('#lstRecordIndicator').trigger("liszt:updated");
}
function fnClear(){
	$("#txtCsrfPreventionSalt").prop("disabled",false);
	fnSubmitForm("clearCountries.html","frmCountries");
}
function fnCopy(){
	document.getElementById('idPreviousActionType').value = 'Copy';
	if(document.getElementById("divMakerVerifier1")){
		document.getElementById("divMakerVerifier1").style.display='none';
	}
	fnSetProfile('<%=countriesVb.getRecordIndicator() == -1 ? 0 : countriesVb.getRecordIndicator()%>','Copy','<%=countriesVb.isVerificationRequired()%>','<%=countriesVb.getMaker()%>',currentMaker, pAdd, pModify, pDelete, pInquiry, pVerification, actionSeverity);	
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
		fnSubmitForm("queryCountries.html","frmCountries");	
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
		queryString = $("#frmCountries").serialize();
	    if(ajx_req1){
		  	ajx_req1.abort();
	   	}
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'queryPopupCountries.html?'+queryString,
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
	if(document.getElementById('txtCountry')){
		country=document.getElementById('txtCountry').value;
	}
	var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
	var queryString='';
	queryString=queryString+'country='+country;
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
 	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'reviewCountries.html?'+queryString,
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
	//Validation for the field [Country]
	if(!stringHasValue(document.getElementById('txtCountry').value)){
		$.msgBox({
			title:"<message:message code='country' javaScriptEscape='true' />",
		    content:"<message:message code='alertCountry' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('txtCountry').focus(); }
		});
		return false;
	}
	//Validation for the field [Country]
	if(!stringHasValue(document.getElementById('txtCountryDescription').value)){
		$.msgBox({
			title:"<message:message code='description' javaScriptEscape='true' />",
		    content:"<message:message code='alertDescription' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('txtCountryDescription').focus(); }
		});
		return false;
	}
	//Validation for the field [lstMenuGroup]
	if (document.getElementById('lstContinent').value =='-1'){
		$.msgBox({
			title:"<message:message code='continent' javaScriptEscape='true' />",
		    content:"<message:message code='alertContinent' javaScriptEscape='true' />",	
		    type:"error",
		    afterClose: function() { 
		    $('#lstContinent').chosen().trigger("liszt:activate");
		    document.getElementById('lstContinent').focus(); }
		});
		return false;
	}
	//Validation for the field [lstGeogConcentrationCode]
	if (document.getElementById('lstGeographicConcentrationCode').value =='-1'){
		$.msgBox({
			title:"<message:message code='geogConcentrationCode' javaScriptEscape='true' />",
		    content:"<message:message code='alertGeogConcentrationCode' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { 
		    $('#lstGeographicConcentrationCode').chosen().trigger("liszt:activate");
		    document.getElementById('lstGeographicConcentrationCode').focus(); }
		});
		return false;
	}
	if (document.getElementById('lstGeographicSubConcentrationCode').value =='-1'){
		$.msgBox({
			title:"<message:message code='geogSubConcentrationCode' javaScriptEscape='true' />",
		    content:"<message:message code='alertGeogSubConcentrationCode' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { 
		    $('#lstGeographicSubConcentrationCode').chosen().trigger("liszt:activate");
		    document.getElementById('lstGeographicSubConcentrationCode').focus(); }
		});
		return false;
	}
	if (document.getElementById('lstOecdCode').value =='-1'){
		$.msgBox({
			title:"<message:message code='oecdCode' javaScriptEscape='true' />",
		    content:"<message:message code='alertOECDCode' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { 
		    $('#lstOecdCode').chosen().trigger("liszt:activate");
		    document.getElementById('lstOecdCode').focus(); }
		});
		return false;
	}
	if (document.getElementById('lstG7Country').value =='-1'){
		$.msgBox({
			title:"<message:message code='g7Country' javaScriptEscape='true' />",
		    content:"<message:message code='alertG7Country' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { 
		    $('#lstG7Country').chosen().trigger("liszt:activate");
		    document.getElementById('lstG7Country').focus(); }
		});
		return false;
	}
	if (document.getElementById('lstG10Country').value =='-1'){
		$.msgBox({
			title:"<message:message code='g10Country' javaScriptEscape='true' />",
		    content:"<message:message code='alertG10Country' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { 
		    $('#lstG10Country').chosen().trigger("liszt:activate");
		    document.getElementById('lstG10Country').focus(); }
		});
		return false;
	}
	if (document.getElementById('lstIsoCountry').value =='-1'){
		$.msgBox({
			title:"<message:message code='isoCountryCode' javaScriptEscape='true' />",
		    content:"<message:message code='alertISOCountryCode' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { 
		    $('#lstIsoCountry').chosen().trigger("liszt:activate");
		    document.getElementById('lstIsoCountry').focus(); }
		});
		return false;
	}
	if (document.getElementById('lstMarketingGroup').value =='-1'){
		$.msgBox({
			title:"<message:message code='marketingGroup' javaScriptEscape='true' />",
		    content:"<message:message code='alertMarketingGroup' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { 
		    $('#lstMarketingGroup').chosen().trigger("liszt:activate");
		    document.getElementById('lstMarketingGroup').focus(); }
		});
		return false;
	}
	if (document.getElementById('lstReportingGroup').value =='-1'){
		$.msgBox({
			title:"<message:message code='reportingGroup' javaScriptEscape='true' />",
		    content:"<message:message code='alertReportingGroup' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { 
		    $('#lstReportingGroup').chosen().trigger("liszt:activate");
		    document.getElementById('lstReportingGroup').focus(); }
		});
		return false;
	}
	if (document.getElementById('lstManagementRegion').value =='-1'){
		$.msgBox({
			title:"<message:message code='managementRegion' javaScriptEscape='true' />",
		    content:"<message:message code='alertManagementRegion' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { 
		    $('#lstManagementRegion').chosen().trigger("liszt:activate");
		    document.getElementById('lstManagementRegion').focus(); }
		});
		return false;
	}
	if (document.getElementById('lstAttribute1').value =='-1'){
		$.msgBox({
			title:"<message:message code='attribute1' javaScriptEscape='true' />",
		    content:"<message:message code='alertAttribute1' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { 
		    $('#lstAttribute1').chosen().trigger("liszt:activate");
		    document.getElementById('lstAttribute1').focus(); }
		});
		return false;
	}
	if (document.getElementById('lstAttribute2').value =='-1'){
		$.msgBox({
			title:"<message:message code='attribute2' javaScriptEscape='true' />",
		    content:"<message:message code='alertAttribute2' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { 
		    $('#lstAttribute2').chosen().trigger("liszt:activate");
		    document.getElementById('lstAttribute2').focus(); }
		});
		return false;
	}
	if(document.getElementById('lstCountryStatus').value =='-1'){
		document.getElementById('lstCountryStatus').value = '0';
		$('#lstRecordIndicator').trigger("liszt:updated");
	}
	return true;
}
function fnAdd(){
	if(fnValidate()){
		if(document.getElementById('lstCountryStatus').value != 0){
			$.msgBox({
			    title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertAdditionofonlyactiverecordisallowed' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstCountryStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstCountryStatus').focus(); }
			});
			return;
		}
		fnSubmitForm("addCountries.html","frmCountries");
	}
}
function fnModify(){
	if(fnValidate()){
		if(dbStatus == 9 && document.getElementById('lstCountryStatus').value == 9){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertCannotmodifyadeletedrecord' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstCountryStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstCountryStatus').focus(); }
			});			
			return false;
		}
		if(document.getElementById('lstRecordIndicator').value == 3){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertDeletePendingrecordscannotbemodified' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstCountryStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstCountryStatus').focus(); }
			});
			return false;
		}
		if(document.getElementById('lstCountryStatus').value == 9){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertDeleteStatuscannotbesetthroughModifyoption' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstCountryStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstCountryStatus').focus(); }
			});
			return false;
		}
		if ((!(dbStatus == 0)) && (!(document.getElementById('lstCountryStatus').value == 0))){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertModifyallowedonlyforActiveRecord' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstCountryStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstCountryStatus').focus(); }
			});
			return false;
		}
		if(document.getElementById('lstRecordIndicator').selectedItem && document.getElementById('lstRecordIndicator').value == 2 
				&& document.getElementById('lstCountryStatus').selectedItem && (document.getElementById('lstCountryStatus').value == 1 
						|| document.getElementById('lstCountryStatus').value == 9 || document.getElementById('lstCountryStatus').value == 2)){
			document.getElementById('lstCountryStatus').focus();
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertOnlyactiverecordisallowedforAddPending' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstCountryStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstCountryStatus').focus(); }
			});
			return false;
		}
		if(document.getElementById('lstRecordIndicator').selectedItem && document.getElementById('lstRecordIndicator').value == -1 
				&& document.getElementById('lstCountryStatus').value != 0){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertAdditionofonlyactiverecordisallowed' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstCountryStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstCountryStatus').focus(); }
			});
			return false;
		}
		fnSubmitForm("modifyCountries.html","frmCountries");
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
		fnSubmitForm("deleteCountries.html","frmCountries");
	}
}
function fnApprove(){
	if(fnValidate()){
		fnSubmitForm("approveCountries.html","frmCountries");
	}
}
function fnReject(){
	if(fnValidate()){
		fnSubmitForm("rejectCountries.html","frmCountries");
	}
}
 

function fnSubmitVT(){
	sessionStorage.removeItem("popup");
	var output=document.getElementById('lightcontent').innerHTML;
	sessionStorage.setItem("popup",output);
	fnSubmitForm("queryCountries.html","frmCountries");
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
<form  action="post" name="frmCountries" id="frmCountries">
<input type="hidden" id="popup" name="popup"/>
<input type="hidden" id="idPreviousActionType" name="previousActionType"/>
<input type="hidden" name="dateCreation" value="<%=countriesVb.getDateCreation()%>"/>
<input type="hidden" name="dateLastModified" value="<%=countriesVb.getDateLastModified()%>"/>
<input type="hidden" name="maker" value="<%=countriesVb.getMaker()%>"/>
<input type="hidden" name="verifier" value="<%=countriesVb.getVerifier()%>"/>
<input type="hidden" name="csrfPreventionSalt" id="txtCsrfPreventionSalt" value="<c:out value='${csrfPreventionSalt}'/>"/>

<table border="0"  id="tableID"  width="100%" cellpadding="0" cellspacing="1">
	<tr>
		<td nowrap><message:message code="recordIndicator" /></td>
		<td>
	       <select class='chosen-select' name="recordIndicator" id="lstRecordIndicator" style="width:287px;">
	       <option selected value="-1"><message:message code="select" /></option>
			<% for (NumSubTabVb numSubTabVb : arrListRecordIndicator){
				if (countriesVb.getRecordIndicator()== numSubTabVb.getNumSubTab()){%>
					<option Selected value = "<%=numSubTabVb.getNumSubTab()%>" >  <%=numSubTabVb.getDescription().trim()%></option>
				<%}else{%>
					<option value = "<%=numSubTabVb.getNumSubTab()%>" >  <%=numSubTabVb.getDescription().trim()%></option>
				<%}
			}%>
				</select>
		</td>
	</tr>
	<tr>
		<td id="tdID" nowrap><message:message code="status" /></td>
			<td id="tdID">
				<select class='chosen-select' class='chosen-select'  name="countryStatus" id="lstCountryStatus" style="width:287px;">
				<option value="-1"><message:message code="select" /></option>
				<%for (NumSubTabVb numSubTabVb: statusAC){
					if (countriesVb.getCountryStatus()== numSubTabVb.getNumSubTab()){%>
						<option Selected value = "<%=numSubTabVb.getNumSubTab()%>" >  <%=numSubTabVb.getDescription().trim()%></option>
					<%}else{%>
						<option value = "<%=numSubTabVb.getNumSubTab()%>" >  <%=numSubTabVb.getDescription().trim()%></option>
					<%}
				}%>
				</select>
			</td>
		</tr>
		<tr>
		<td nowrap id="tdID"><message:message code="country" />&nbsp;<span style="color:red;">*</span></td>
		<td id="tdID">
			<input class=" x-form-text x-form-field" 
			name="country" id="txtCountry" value="<%=countriesVb.getCountry()%>"
			maxlength=2 onblur=" fnEnterOnlyAlpha(event, this);" onkeyup="return fnEnterOnlyAlpha(event,this);" onkeypress="return fnEnterOnlyAlpha(event,this);"
			type="text" size="25" autocomplete="off" style="width: 279px;text-transform: uppercase" >
		</td>
		<td nowrap id="tdID"><message:message code="description" /></td>
		<td id="tdID">
			<input class=" x-form-text x-form-field" type="text" 
			autocomplete="off" style="width: 300px;" name="countryDescription" 
			id="txtCountryDescription" value="<%=countriesVb.getCountryDescription()%>" size=80 maxlength=45>
		</td>
		</tr>
		<tr>
		<td nowrap id="tdID"><message:message code="continent" /></td>
			<td id="tdID">
			<select class='chosen-select' style="width:287px;" id="lstContinent" name="continent">
				<option value="-1"><message:message code="select" /></option>
					<% for (AlphaSubTabVb alphaSubTabVb:arrListcontinents){
						if (countriesVb.getContinent().equalsIgnoreCase(alphaSubTabVb.getAlphaSubTab())){%>
					<option Selected value = "<%=alphaSubTabVb.getAlphaSubTab()%>" >  <%=alphaSubTabVb.getDescription().trim()%></option>
					<%}else{%>
				<option value = "<%=alphaSubTabVb.getAlphaSubTab()%>" >  <%=alphaSubTabVb.getDescription().trim()%></option>
				<%}}%>
			</select>
				</td>
			</tr>
			<tr>
				<td colspan="6" id="tdID"><hr id="hrcol"></td>
			</tr>
			<tr>
				<td nowrap id="tdID"><message:message code="geogConcentrationCode" /></td>
				  <td id="tdID">
				    <select class='chosen-select' style="width:287px;" id="lstGeographicConcentrationCode" name="geogConcentrationCode">
						<option value="-1"><message:message code="select" /></option>
					<%for (NumSubTabVb numSubTabVb: arrListgeoConCodes){
						if (countriesVb.getGeogConcentrationCode()== numSubTabVb.getNumSubTab()){%>
						<option Selected value = "<%=numSubTabVb.getNumSubTab()%>" >  <%=numSubTabVb.getDescription().trim()%></option>
						<%}else{%>
						<option value = "<%=numSubTabVb.getNumSubTab()%>" >  <%=numSubTabVb.getDescription().trim()%></option>
					<%}}%>
					</select>
				</td>
				<td nowrap id="tdID"><message:message code="geogSubConcentrationCode" /></td>
				  <td id="tdID">
				<select class='chosen-select' style="width:308px;" id="lstGeographicSubConcentrationCode" name="geogSubConcentrationCode">
					<option value="-1"><message:message code="select" /></option>
					<%for (NumSubTabVb numSubTabVb: arrListgeoSubConCodes){
							vObjNumTab = (NumSubTabVb) arrListgeoSubConCodes.get(Ctr);
						if (countriesVb.getGeogSubConcentrationCode()== numSubTabVb.getNumSubTab()){%>
						<option Selected value = "<%=numSubTabVb.getNumSubTab()%>" >  <%=numSubTabVb.getDescription().trim()%></option>
						<%}else{%>
						<option value = "<%=numSubTabVb.getNumSubTab()%>" >  <%=numSubTabVb.getDescription().trim()%></option>
					<%}
				}%>
				</select>
				</td>
			</tr>
			<tr>
				<td nowrap id="tdID"><message:message code="oecdCode" /></td>
				  <td id="tdID">
				    <select class='chosen-select' style="width:287px;" id="lstOecdCode" name="oecdCode">
						<option selected value="-1"><message:message code="select" /></option>
	         			<option <% if("Y".equalsIgnoreCase(countriesVb.getOecdCode())){%> selected<% }%> value="Y">Yes</option>
	         			<option <% if("N".equalsIgnoreCase(countriesVb.getOecdCode())){ %> selected <% }%> value="N">No</option>
					</select>
				</td>
				<td nowrap id="tdID"><message:message code="g7Country" /></td>
				  <td id="tdID">
				    <select class='chosen-select' style="width:308px;" id="lstG7Country" name="g7Country">
						<option value="-1"><message:message code="select" /></option>
	         			<option <% if("Y".equalsIgnoreCase(countriesVb.getG7Country())){%> selected<% }%> value="Y">Yes</option>
	         			<option <% if("N".equalsIgnoreCase(countriesVb.getG7Country())){ %> selected <% }%> value="N">No</option>
					</select>
				</td>
			</tr>
			<tr>
				<td nowrap id="tdID"><message:message code="g10Country"/></td>
				  <td id="tdID">
				    <select class='chosen-select' style="width:287px;" id="lstG10Country" name="g10Country">
						<option value="-1"><message:message code="select" /></option>
	         			<option <% if("Y".equalsIgnoreCase(countriesVb.getG10Country())){%> selected<% }%> value="Y">Yes</option>
	         			<option <% if("N".equalsIgnoreCase(countriesVb.getG10Country())){ %> selected <% }%> value="N">No</option>
					</select>
				</td>
			</tr>
			<tr>
				<td colspan="6" id="tdID"><hr id="hrcol"></td>
			</tr>
			<tr>
				<td nowrap id="tdID"><message:message code="isoCountryCode"/></td>
				 <td id="tdID">
				 <select class='chosen-select' style="width:287px;" id="lstIsoCountry" name="isoCountryCode">
					<option value="-1"><message:message code="select" /></option>
					<% for (AlphaSubTabVb alphaSubTabVb: arrListisoCountries){
						if (countriesVb.getIsoCountryCode().equalsIgnoreCase(alphaSubTabVb.getAlphaSubTab())){%>
							<option Selected value = "<%=alphaSubTabVb.getAlphaSubTab()%>" >  <%=alphaSubTabVb.getDescription().trim()%></option>
							<%}else{%>
							<option value = "<%=alphaSubTabVb.getAlphaSubTab()%>" >  <%=alphaSubTabVb.getDescription().trim()%></option>
					<%}}%>
				</select>
				</td>
				<td nowrap id="tdID"><message:message code="marketingGroup"/></td>
				  <td id="tdID">
				    <select class='chosen-select' style="width:308px;" id="lstMarketingGroup" name="marketingGroup">
					<option value="-1"><message:message code="select" /></option>
					<% for (AlphaSubTabVb alphaSubTabVb: arrListmarketingGroups){
						if (countriesVb.getMarketingGroup().equalsIgnoreCase(alphaSubTabVb.getAlphaSubTab())){%>
						<option Selected value = "<%=alphaSubTabVb.getAlphaSubTab()%>" >  <%=alphaSubTabVb.getDescription().trim()%></option>
						<%}else{%>
						<option value = "<%=alphaSubTabVb.getAlphaSubTab()%>" >  <%=alphaSubTabVb.getDescription().trim()%></option>
					<%}}%>
					</select>
				</td>
			</tr>
			<tr>
			<td nowrap id="tdID"><message:message code="reportingGroup"/></td>
			<td id="tdID">
				<select class='chosen-select' style="width:287px;" id="lstReportingGroup" name="reportingGroup">
				<option value="-1"><message:message code="select" /></option>
						<% for (AlphaSubTabVb alphaSubTabVb: arrListreportingGroups){
						if (countriesVb.getReportingGroup().equalsIgnoreCase(alphaSubTabVb.getAlphaSubTab())){%>
						<option Selected value = "<%=alphaSubTabVb.getAlphaSubTab()%>" >  <%=alphaSubTabVb.getDescription().trim()%></option>
						<%}else{%>
						<option value = "<%=alphaSubTabVb.getAlphaSubTab()%>" >  <%=alphaSubTabVb.getDescription().trim()%></option>
					<%}}%>
				</select>
				</td>
				<td nowrap id="tdID"><message:message code="managementRegion"/></td>
				  <td id="tdID">
				<select class='chosen-select' style="width:308px;" id="lstManagementRegion" name="managementRegion">
					<option value="-1"><message:message code="select" /></option>
					<%for (NumSubTabVb numSubTabVb: arrListmanagementRegions){
							if (countriesVb.getManagementRegion()== numSubTabVb.getNumSubTab()){%>
							<option Selected value = "<%=numSubTabVb.getNumSubTab()%>" >  <%=numSubTabVb.getDescription().trim()%></option>
							<%}else{%>
							<option value = "<%=numSubTabVb.getNumSubTab()%>" >  <%=numSubTabVb.getDescription().trim()%></option>
					<%}}%>
				</select>
				</td>
			</tr>
			<tr>
				<td colspan="6" id="tdID"><hr id="hrcol"></td>
			</tr>
			<tr>
			<td nowrap id="tdID"><message:message code="attribute1"/></td>
				  <td id="tdID">
				<select class='chosen-select' style="width:287px;" id="lstAttribute1" name="countryAttribute1">
					<option value="-1"><message:message code="select" /></option>
					<% for (AlphaSubTabVb alphaSubTabVb: arrListattributes1){
						if (countriesVb.getCountryAttribute1().equalsIgnoreCase(alphaSubTabVb.getAlphaSubTab())){%>
						<option Selected value = "<%=alphaSubTabVb.getAlphaSubTab()%>" >  <%=alphaSubTabVb.getDescription().trim()%></option>
						<%}else{%>
						<option value = "<%=alphaSubTabVb.getAlphaSubTab()%>" >  <%=alphaSubTabVb.getDescription().trim()%></option>
					<%}}%>
				</select>
				</td>
				<td nowrap id="tdID"><message:message code="attribute2"/></td>
				  <td id="tdID">
				    <select class='chosen-select' style="width:308px;" id="lstAttribute2" name="countryAttribute2">
						<option value="-1"><message:message code="select" /></option>
					<% for (AlphaSubTabVb alphaSubTabVb: arrListattributes2){
						vObjAlphaTab = (AlphaSubTabVb) arrListattributes2.get(Ctr);
						if (countriesVb.getCountryAttribute2().equalsIgnoreCase(alphaSubTabVb.getAlphaSubTab())){%>
						<option Selected value = "<%=alphaSubTabVb.getAlphaSubTab()%>" >  <%=alphaSubTabVb.getDescription().trim()%></option>
						<%}else{%>
						<option value = "<%=alphaSubTabVb.getAlphaSubTab()%>" >  <%=alphaSubTabVb.getDescription().trim()%></option>
					<%}}%>
					</select>
				</td>
			</tr>

</table>
	<% if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length() > 0){
		if("F".equalsIgnoreCase(strSeverity)){%>
			<script>
			actionType = '<%=ValidationUtil.isValid(countriesVb.getPreviousActionType())? countriesVb.getPreviousActionType() : actionType%>';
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
				var limit = document.frmCountries.elements.length;
				for (i=0;i<limit;i++) {
					document.frmCountries.elements[i].disabled = true;
				}
			</script>
	<%}}%>
	<% if(!"Clear".equalsIgnoreCase(actionType) && "S".equalsIgnoreCase(strSeverity)){%>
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
</form>
</div>
<%if (actionType.equals("Clear") != true && (strSeverity == "S" || strSeverity == "")) {%>
	<div width="100%" id="divMakerVerifier1">
		<div id="divMakerVerifierInner">
				<table border="0"  cellpadding="0" cellspacing="0"  id="makerTable1" width="98%">
					<tr style="background-color: #C9D8EB;">
						<td nowrap width="43.3%" style="padding-left:10px;padding-top:3px;padding-bottom:3px;">
							<b><message:message code="maker"/>&nbsp;&nbsp;&nbsp;:&nbsp;&nbsp;</b>
							<% if (countriesVb.getMaker() != 0){%> <%=countriesVb.getMaker()%> 
							<input type="hidden" name="htxtmainverifier" value="<%=countriesVb.getMaker()%>"/><%}%>					
						</td>
						<td nowrap width="33.3%" style="padding-top:3px;padding-bottom:3px;">
							<b><message:message code="name"/>&nbsp;:&nbsp;&nbsp;</b>
							<% if (countriesVb.getMaker() != 0){%> <%=countriesVb.getMakerName()%> <%}%>
							<input type="hidden" name="makerName" value="<%=countriesVb.getMakerName()%>"/>
						</td>
						<td nowrap style="float: right;padding-top:3px;padding-bottom:3px; padding-right: 10px;">
							<div style="width:190px;text-align: left;">
								<b><message:message code="dateCreated"/>&nbsp;&nbsp;:&nbsp;&nbsp;</b>
								<%=countriesVb.getDateCreation()%>
								<input type="hidden" name="dateCreation" value="<%=countriesVb.getDateCreation()%>"/>
							</div>
						</td>
					</tr>
			</table>
			<table border="0"  cellpadding="0" cellspacing="0"  id="makerTable1" width="98%">
					<tr style="background-color: #C9D8EB;">
					<td nowrap width="43.3%" style="padding-left:10px;padding-top:3px;padding-bottom:3px;">
						<b><message:message code="verifier" />&nbsp;:&nbsp;&nbsp;</b>
						<%if (countriesVb.getVerifier() != 0){%> <%=countriesVb.getVerifier()%> 
						<input type="hidden" name="htxtmainverifier" value="<%=countriesVb.getVerifier()%>"/><%}%>					
					</td>
					<td nowrap width="33.3%" style="padding-top:3px;padding-bottom:3px;">
						<b><message:message code="name" />&nbsp;:&nbsp;&nbsp;</b>
						<% if (countriesVb.getVerifier() != 0){%> <%=countriesVb.getVerifierName()%> <%}%>
						<input type="hidden" name="verifierName" value="<%=countriesVb.getVerifierName()%>"/>
					</td>
					<td nowrap style="float: right;padding-top:3px;padding-bottom:3px; padding-right: 10px;">
						<div style="width:190px;text-align: left;">
							<b><message:message code="dateModified" />&nbsp;:&nbsp;&nbsp;</b>
							<%=countriesVb.getDateLastModified()%>
							<input type="hidden" name="dateLastModified" value="<%=countriesVb.getDateLastModified()%>"/>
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
			<span class="wowwindow-title"><message:message code="review"/></span>
		</div>
		<div class="slidingDivreview" style="display: block;background-color:#000;height:500px;width:560px;">
		</div>
	</div>
	<div id="fadecontentreview" class="black_overlaycontentreview"></div>
	
	
<div id="lightcontent" class="white_overlaycontent">
	<div class="wowwindow-controlbar">
		<div onclick="lightclose();" title="<message:message code="clickToClose"/>" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
			<div id="show_hide" title="<message:message code="clickToMinimize"/>" style="margin-top:5px;cursor:pointer;" class="x-tool x-tool-toggle "></div>
		<span class="wowwindow-title"><message:message code="countryQuery"/></span>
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