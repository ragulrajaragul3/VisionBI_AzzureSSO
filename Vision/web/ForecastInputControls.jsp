<%@page import="com.vision.util.ValidationUtil"%>
<%@include file="taglib_includes.jsp" %>
<%@include file="MagnifierFunction.jsp"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@page import="com.vision.wb.ForecastInputControlsWb"%>
<%@page import="com.vision.wb.VisionVariablesWb"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.vb.ForecastInputControlsVb"%>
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
	ForecastInputControlsVb forecastInputControlsVb = null;
	NumSubTabVb vObjNumTab   = null;
	AlphaSubTabVb vObjAlphaTab = null;
	ArrayList statusArrayC = null;
	ArrayList recordIArrayC = null;
	ArrayList dataSourceAC = null;
	ArrayList earlistMonthAC = null;	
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
			dataSourceAC = (ArrayList) list.get(2);
		}		
	}
	if("Clear".equalsIgnoreCase(actionType)){
		forecastInputControlsVb = new ForecastInputControlsVb();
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
		forecastInputControlsVb = (ForecastInputControlsVb)exceptionCode.getOtherInfo();
		actionType = exceptionCode.getActionType();
	}
	if(request.getAttribute("QueryResults") != null){
		List queryList = (ArrayList)request.getAttribute("QueryResults");
		actionType = (String)queryList.get(0);
		exceptionCode = (ExceptionCode)queryList.get(1);
		forecastInputControlsVb = (ForecastInputControlsVb)exceptionCode.getOtherInfo();
		if(exceptionCode.getErrorCode()==16){
			strSeverity = "F";
			strResult = exceptionCode.getErrorMsg();
		}
	}
	String popup  ="";
	%>
<script type="text/javascript" src="js/jquery.dataTables.js"></script>
<script>
var dbStatus = '<%=forecastInputControlsVb.getDbStatus()%>';
screenVerificationReqd = '<%=forecastInputControlsVb.isVerificationRequired()%>';
actionType = '<%=actionType%>';
actionSeverity = 'S';
recordMaker = '<%=forecastInputControlsVb.getMaker()%>';
recordIndicator = '<%=forecastInputControlsVb.getRecordIndicator()%>';
actionSeverity = '<%=strSeverity%>';
function disableKeyFields(disableValue){
	document.frmForecastInputControl.txtYear.disabled = disableValue;
	document.frmForecastInputControl.lstDataSource.disabled = disableValue;
	$('#lstDataSource').trigger("liszt:updated");	
	document.frmForecastInputControl.lstEarliestMonth.disabled = disableValue;
	$('#lstEarliestMonth').trigger("liszt:updated");
	document.frmForecastInputControl.lstRecordIndicator.disabled = disableValue;
	$('#lstRecordIndicator').trigger("liszt:updated");
}
function fnClear(){
$("#txtCsrfPreventionSalt").prop("disabled",false);
	fnSubmitForm("clearForecastInputControls.html","frmForecastInputControl");
}
function fnCopy(){
	document.getElementById('idPreviousActionType').value = 'Copy';
	if(document.getElementById("divMakerVerifier1")){
		document.getElementById("divMakerVerifier1").style.display='none';
	}
	fnSetProfile('<%=forecastInputControlsVb.getRecordIndicator() == -1 ? 0 : forecastInputControlsVb.getRecordIndicator()%>','Copy','<%=forecastInputControlsVb.isVerificationRequired()%>','<%=forecastInputControlsVb.getMaker()%>',currentMaker, pAdd, pModify, pDelete, pInquiry, pVerification, actionSeverity);	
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
		fnSubmitForm("queryForecastInputControls.html","frmForecastInputControl");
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
		queryString = $("#frmForecastInputControl").serialize();
	    if(ajx_req1){
		  	ajx_req1.abort();
	   	}
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'queryPopupForecastInputControls.html?'+queryString,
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
	var dataSource = '';
	var year = '';	
	var earliestMonth = '';
	if(document.getElementById('lstDataSource')){
		dataSource=document.getElementById('lstDataSource').value;
	}
	if(document.getElementById('txtYear')){
		year=document.getElementById('txtYear').value;
	}
	if(document.getElementById('lstEarliestMonth')){
		earliestMonth=document.getElementById('lstEarliestMonth').value;
	}	
	var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
	var queryString='';
	queryString=queryString+'dataSource='+dataSource;
	queryString=queryString+'&year='+year;
	queryString=queryString+'&earliestMonth='+earliestMonth;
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
 	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'reviewForecastInputControls.html?'+queryString,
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
	if(!stringHasValue(document.getElementById('txtYear').value)){
		showAlert("<message:message code='year' javaScriptEscape='true' />", "<message:message code='alertPleaseEnterValueForYear' javaScriptEscape='true' />", "error", 'txtYear');
		return false;
	}
	if((document.getElementById('txtYear').value<1900)||(document.getElementById('txtYear').value>2100)){
		showAlert("<message:message code='year' javaScriptEscape='true' />", "<message:message code='alertPleaseEnterValidYea,YearMustBeWithin' javaScriptEscape='true' />", "error", 'txtYear');
		return false;
	}
	if (document.getElementById('lstDataSource').value =='-1'){
		showAlert("<message:message code='dataSource' javaScriptEscape='true' />", "<message:message code='alertPleaseEelectValueForDataSource' javaScriptEscape='true' />", "error", 'lstDataSource');
		return false;
	}
	if (document.getElementById('lstEarliestMonth').value =='-1'){
		showAlert("<message:message code='earliestMonth' javaScriptEscape='true' />", "<message:message code='alertEarliestMonth' javaScriptEscape='true' />", "error", 'lstEarliestMonth');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtCutOfDate').value)){
		showAlert("<message:message code='cutOfDate' javaScriptEscape='true' />", "<message:message code='alertCutOfDate' javaScriptEscape='true' />", "error", 'txtCutOfDate');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtSourceYear').value)){
		showAlert("<message:message code='sourceYear' javaScriptEscape='true' />", "<message:message code='alertSourceYear' javaScriptEscape='true' />", "error", 'txtSourceYear');
		return false;
	}
	if((document.getElementById('txtSourceYear').value<1900)||(document.getElementById('txtYear').value>2100)){
		showAlert("<message:message code='sourceYear' javaScriptEscape='true' />", "<message:message code='alertPleaseEnterValidYea,YearMustBeWithin' javaScriptEscape='true' />", "error", 'txtSourceYear');
		return false;
	}
	if (document.getElementById('lstSourceDataSource').value =='-1'){
		showAlert("<message:message code='sourceDataSource' javaScriptEscape='true' />", "<message:message code='alertSouceDataSource' javaScriptEscape='true' />", "error", 'lstSourceDataSource');
		return false;
	}
	if(document.getElementById('lstForecastInputStatus').value =='-1'){
		document.getElementById('lstForecastInputStatus').value = '0';
		$('#lstForecastInputStatus').trigger("liszt:updated");
	}
	return true;
}
function fnAdd(){
	if(fnValidate()){
		if(document.getElementById('lstForecastInputStatus').value != 0){
			$.msgBox({
			    title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertAdditionofonlyactiverecordisallowed' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstForecastInputStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstForecastInputStatus').focus(); }
			});
			return;
		}
		fnSubmitForm("addForecastInputControls.html","frmForecastInputControl");
	}
}
function fnModify(){
	if(fnValidate()){
		if(dbStatus == 9 && document.getElementById('lstForecastInputStatus').value == 9){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertCannotmodifyadeletedrecord' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstForecastInputStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstForecastInputStatus').focus(); }
			});			
			return false;
		}
		if(document.getElementById('lstRecordIndicator').value == 3){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertDeletePendingrecordscannotbemodified' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstForecastInputStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstForecastInputStatus').focus(); }
			});
			return false;
		}
		if(document.getElementById('lstForecastInputStatus').value == 9){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertDeleteStatuscannotbesetthroughModifyoption' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstForecastInputStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstForecastInputStatus').focus(); }
			});
			return false;
		}
		if ((!(dbStatus == 0)) && (!(document.getElementById('lstForecastInputStatus').value == 0))){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertModifyallowedonlyforActiveRecord' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstForecastInputStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstForecastInputStatus').focus(); }
			});
			return false;
		}
		if(document.getElementById('lstRecordIndicator').selectedItem && document.getElementById('lstRecordIndicator').value == 2 
				&& document.getElementById('lstForecastInputStatus').selectedItem && (document.getElementById('lstForecastInputStatus').value == 1 
						|| document.getElementById('lstForecastInputStatus').value == 9 || document.getElementById('lstForecastInputStatus').value == 2)){
			document.getElementById('lstForecastInputStatus').focus();
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertOnlyactiverecordisallowedforAddPending' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstForecastInputStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstForecastInputStatus').focus(); }
			});
			return false;
		}
		if(document.getElementById('lstRecordIndicator').value == 2 && document.getElementById('lstForecastInputStatus').value !=0){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertOnlyactiverecordisallowedforAddPending' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstForecastInputStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstForecastInputStatus').focus(); }
			});
			return false;
		}
		if(document.getElementById('lstRecordIndicator').selectedItem && document.getElementById('lstRecordIndicator').value == -1 
				&& document.getElementById('lstForecastInputStatus').value != 0){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertAdditionofonlyactiverecordisallowed' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstForecastInputStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstForecastInputStatus').focus(); }
			});
			return false;
		}
		fnSubmitForm("modifyForecastInputControls.html","frmForecastInputControl");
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
		fnSubmitForm("deleteForecastInputControls.html","frmForecastInputControl");
	}
}
function fnApprove(){
	if(fnValidate()){
		fnSubmitForm("approveForecastInputControls.html","frmForecastInputControl");
	}
}
function fnReject(){
	if(fnValidate()){
		fnSubmitForm("rejectForecastInputControls.html","frmForecastInputControl");
	}
}

function fnSubmitVT(){
	sessionStorage.removeItem("popup");
	var output=document.getElementById('lightcontent').innerHTML;
	sessionStorage.setItem("popup",output);
	fnSubmitForm("queryForecastInputControls.html","frmForecastInputControl");
	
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
<form  action="post" name="frmForecastInputControl" id="frmForecastInputControl">
<input type="hidden" id="popup" name="popup"/>
<input type="hidden" id="idPreviousActionType" name="previousActionType"/>
<input type="hidden" name="dateCreation" value="<%=forecastInputControlsVb.getDateCreation()%>"/>
<input type="hidden" name="dateLastModified" value="<%=forecastInputControlsVb.getDateLastModified()%>"/>
<input type="hidden" name="maker" value="<%=forecastInputControlsVb.getMaker()%>"/>
<input type="hidden" name="verifier" value="<%=forecastInputControlsVb.getVerifier()%>"/>
<input type="hidden" name="csrfPreventionSalt" id="txtCsrfPreventionSalt" value="<c:out value='${csrfPreventionSalt}'/>"/>
<table border="0"  id="tableID"  width="55%" cellpadding="0" cellspacing="1">
<tbody>
	<tr>
		<td nowrap><message:message code="recordIndicator" /></td>
		<td >
	       <select class='chosen-select'   name="recordIndicator" id="lstRecordIndicator" style="width:251px;">
	       <option name="recordIndicator" value="-1"><message:message code="select" /></option>
	       <% for (Ctr = 0; Ctr < recordIArrayC.size(); Ctr++){
				vObjNumTab = (NumSubTabVb) recordIArrayC.get(Ctr);
				if (forecastInputControlsVb.getRecordIndicator()== vObjNumTab.getNumSubTab()){%>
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
				<select class='chosen-select'  class='chosen-select' name="forecastInputStatus" id="lstForecastInputStatus" style="width:251px;">
				<option name="forecastInputStatus" value="-1"><message:message code="select" /></option>
				<% for (Ctr = 0; Ctr < statusArrayC.size(); Ctr++){
					vObjNumTab = (NumSubTabVb) statusArrayC.get(Ctr);
					if (forecastInputControlsVb.getForecastInputStatus()== vObjNumTab.getNumSubTab()){%>
						<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
					<%}else{%>
						<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
					<%}}%>
				</select>
		</td>
	</tr>
	<tr>
		<td nowrap="" id="tdID"><message:message code="year" />&nbsp;<span style="color:red;">*</span></td>
		 <td id="tdID">
			<input type="text" style="width: 242px;text-align: right;" autocomplete="off" size="25" 
			onblur="fnOnlyInt(event, this);" onkeypress="return blockNonNumbers(this, event, false, false);" 
			maxlength="4" value="<%=forecastInputControlsVb.getYear()%>" id="txtYear" name="year" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>
		<td nowrap="" id="tdID"><message:message code="dataSource"/>&nbsp;<span style="color:red;">*</span></td>
		<td id="tdID">
			<select class='chosen-select'   name="dataSource" id="lstDataSource" style="width:251px;">
			<option name="dataSource" value="-1"><message:message code="select" /></option>
			<% for (Ctr = 0; Ctr < dataSourceAC.size(); Ctr++){
				vObjAlphaTab = (AlphaSubTabVb) dataSourceAC.get(Ctr);
				if (forecastInputControlsVb.getDataSource().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
					<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}else{%>
					<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}}%>
			</select>
		</td>
	</tr>
	<tr>
	<td nowrap="" id="tdID"><message:message code="earliestMonth"/>&nbsp;<span style="color:red;">*</span></td>
		<td id="tdID">
				<select class='chosen-select'  name="earliestMonth" id="lstEarliestMonth" style="width:250px;">
					<option name="earliestMonth" value="-1"><message:message code="select" /></option>
					<option <% if("1".equalsIgnoreCase(forecastInputControlsVb.getEarliestMonth())){%> selected<% }%> value="1">1 - Jan</option>
		         	<option <% if("2".equalsIgnoreCase(forecastInputControlsVb.getEarliestMonth())){ %> selected <% }%> value="2">2 - Feb</option>
		         	<option <% if("3".equalsIgnoreCase(forecastInputControlsVb.getEarliestMonth())){ %> selected <% }%> value="3">3 - Mar</option>
		         	<option <% if("4".equalsIgnoreCase(forecastInputControlsVb.getEarliestMonth())){ %> selected <% }%> value="4">4 - Apr</option>
		         	<option <% if("5".equalsIgnoreCase(forecastInputControlsVb.getEarliestMonth())){ %> selected <% }%> value="5">5 - May</option>
		         	<option <% if("6".equalsIgnoreCase(forecastInputControlsVb.getEarliestMonth())){ %> selected <% }%> value="6">6 - Jun</option>
		         	<option <% if("7".equalsIgnoreCase(forecastInputControlsVb.getEarliestMonth())){ %> selected <% }%> value="7">7 - Jul</option>
		         	<option <% if("8".equalsIgnoreCase(forecastInputControlsVb.getEarliestMonth())){ %> selected <% }%> value="8">8 - Aug</option>
		         	<option <% if("9".equalsIgnoreCase(forecastInputControlsVb.getEarliestMonth())){ %> selected <% }%> value="9">9 - Sep</option>
		         	<option <% if("10".equalsIgnoreCase(forecastInputControlsVb.getEarliestMonth())){ %> selected <% }%> value="10">10 - Oct</option>
		         	<option <% if("11".equalsIgnoreCase(forecastInputControlsVb.getEarliestMonth())){ %> selected <% }%> value="11">11 - Nov</option>
		         	<option <% if("12".equalsIgnoreCase(forecastInputControlsVb.getEarliestMonth())){ %> selected <% }%> value="12">12 - Dec</option>
				</select>
		</td>
	</tr>
	<tr>	
		<td nowrap="" id="tdID"><message:message code="cutOfDate"/></td>
		<td id="tdID">
			<input class=" x-form-text x-form-field" type="text" readonly="readonly" autocomplete="off" style="width: 242px;background-color:white" value="<%=forecastInputControlsVb.getCutOfDate()%>"
			 name="cutOfDate" id="txtCutOfDate" maxlength=10>
		</td>
	</tr>
	<tr>
		<td nowrap="" id="tdID"><message:message code="sourceYear" /></td>
		 <td id="tdID">
			<input type="text" style="width: 242px;text-align: right;" autocomplete="off" size="25" 
			onblur="fnOnlyInt(event, this);" onkeypress="return blockNonNumbers(this, event, false, false);" 
			maxlength="4" value="<%=forecastInputControlsVb.getSourceYear()%>" id="txtSourceYear" name="sourceYear" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>
		<td nowrap="" id="tdID"><message:message code="sourceDataSource"/></td>
		<td id="tdID">
		  <div id='tes'>
			<select class='chosen-select'   name="sourceDataSource" id="lstSourceDataSource" style="width:251px;">
			<option name="sourceDataSource" value="-1"><message:message code="select" /></option>
			<% for (Ctr = 0; Ctr < dataSourceAC.size(); Ctr++){
				vObjAlphaTab = (AlphaSubTabVb) dataSourceAC.get(Ctr);
				if (forecastInputControlsVb.getSourceDataSource().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
					<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}else{%>
					<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}}%>
			</select>
		   </div>
		</td>
	</tr>
</table>

	
	<% if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length() > 0){
		if("F".equalsIgnoreCase(strSeverity)){%>
			<script>
			actionType = '<%=forecastInputControlsVb.getPreviousActionType()%>';
			showAlert("<message:message code='error' javaScriptEscape='true' />", "<%=strResult%>", "error", '');			
			</script>	
	<%}else if("S".equalsIgnoreCase(strSeverity)){%>
			<script>
				$.msgBox({
				    title:"<message:message code='success' javaScriptEscape='true'/>",
				    content:"<%=strResult%>"
				});
				var limit = document.frmForecastInputControl.elements.length;
				for (i=0;i<limit;i++) {
					document.frmForecastInputControl.elements[i].disabled = true;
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
		$('#txtCutOfDate').datepick();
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
							<% if (forecastInputControlsVb.getMaker() != 0){%> <%=forecastInputControlsVb.getMaker()%> 
							<input type="hidden" name="htxtmainverifier" value="<%=forecastInputControlsVb.getMaker()%>"/><%}%>					
						</td>
						<td nowrap width="33.3%" style="padding-top:3px;padding-bottom:3px;">
							<b><message:message code="name"/>&nbsp;:&nbsp;&nbsp;</b>
							<% if (forecastInputControlsVb.getMaker() != 0){%> <%=forecastInputControlsVb.getMakerName()%> <%}%>
							<input type="hidden" name="makerName" value="<%=forecastInputControlsVb.getMakerName()%>"/>
						</td>
						<td nowrap style="float: right;padding-top:3px;padding-bottom:3px; padding-right: 10px;">
							<div style="width:190px;text-align: left;">
								<b><message:message code="dateCreated"/>&nbsp;&nbsp;:&nbsp;&nbsp;</b>
								<%=forecastInputControlsVb.getDateCreation()%>
								<input type="hidden" name="dateCreation" value="<%=forecastInputControlsVb.getDateCreation()%>"/>
							</div>
						</td>
					</tr>
			</table>
			<table border="0"  cellpadding="0" cellspacing="0"  id="makerTable1" width="98%">
					<tr style="background-color: #C9D8EB;">
					<td nowrap width="43.3%" style="padding-left:10px;padding-top:3px;padding-bottom:3px;">
						<b><message:message code="verifier" />&nbsp;:&nbsp;&nbsp;</b>
						<%if (forecastInputControlsVb.getVerifier() != 0){%> <%=forecastInputControlsVb.getVerifier()%> 
						<input type="hidden" name="htxtmainverifier" value="<%=forecastInputControlsVb.getVerifier()%>"/><%}%>					
					</td>
					<td nowrap width="33.3%" style="padding-top:3px;padding-bottom:3px;">
						<b><message:message code="name" />&nbsp;:&nbsp;&nbsp;</b>
						<% if (forecastInputControlsVb.getVerifier() != 0){%> <%=forecastInputControlsVb.getVerifierName()%> <%}%>
						<input type="hidden" name="verifierName" value="<%=forecastInputControlsVb.getVerifierName()%>"/>
					</td>
					<td nowrap style="float: right;padding-top:3px;padding-bottom:3px; padding-right: 10px;">
						<div style="width:190px;text-align: left;">
							<b><message:message code="dateModified" />&nbsp;:&nbsp;&nbsp;</b>
							<%=forecastInputControlsVb.getDateLastModified()%>
							<input type="hidden" name="dateLastModified" value="<%=forecastInputControlsVb.getDateLastModified()%>"/>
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
		<span class="wowwindow-title"><message:message code="foreCastInputControlsQuery" /></span>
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