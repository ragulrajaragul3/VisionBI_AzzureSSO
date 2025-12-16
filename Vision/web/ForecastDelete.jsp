<%@page import="com.vision.util.ValidationUtil"%>
<%@include file="taglib_includes.jsp" %>
<%@include file="MagnifierFunction.jsp"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@page import="com.vision.wb.ForecastDeleteWb"%>
<%@page import="com.vision.wb.VisionVariablesWb"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.vb.ForecastDeleteVb"%>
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
	ForecastDeleteVb forecastDeleteVb = null;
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
			dataSourceAC = (ArrayList) list.get(0);
		}		
	}
	if("Clear".equalsIgnoreCase(actionType)){
		forecastDeleteVb = new ForecastDeleteVb();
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
		forecastDeleteVb = (ForecastDeleteVb)exceptionCode.getOtherInfo();
		actionType = "QueryResults";
	}
	if(request.getAttribute("QueryResults") != null){
		List queryList = (ArrayList)request.getAttribute("QueryResults");
		actionType = (String)queryList.get(0);
		exceptionCode = (ExceptionCode)queryList.get(1);
		forecastDeleteVb = (ForecastDeleteVb)exceptionCode.getOtherInfo();
		actionType = "QueryResults";
	}
	String popup  ="";
	%>

<script>
var dbStatus = '<%=forecastDeleteVb.getDbStatus()%>';
screenVerificationReqd = '<%=forecastDeleteVb.isVerificationRequired()%>';
<%-- <%if(actionType=="Clear" || (actionType=="Delete" && strSeverity=="F")){%> --%>
/* actionType = 'QueryResults'; */
recordIndicator = 0;
actionSeverity = 'S';
pAdd = 'N';
pModify = 'N';
pDelete = 'Y';
pInquiry = 'N';
recordMaker = '<%=forecastDeleteVb.getMaker()%>';
actionSeverity = '<%=strSeverity%>';
function disableKeyFieldsLoc(disableValue){
	document.frmForecastDelete.txtYear.disabled = disableValue;
	document.frmForecastDelete.lstDataSource.disabled = disableValue;	
}
function disableKeyFields(disableValue){
		
}
function fnClear(){
$("#txtCsrfPreventionSalt").prop("disabled",false);
	fnSubmitForm("clearForecastDelete.html","frmForecastDelete");
}
var ajx_req1;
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
	if (document.getElementById('lstDataSource').value =='A'){
		showAlert("<message:message code='dataSource' javaScriptEscape='true' />", "<message:message code='alertNotallowedtodeleteActualdata' javaScriptEscape='true' />", "error", 'lstDataSource');
		return false;
	}
	return true;
}
function fnDelete(){
	if(fnValidate()){
		var limit = document.frmForecastDelete.elements.length;
		for (i=0;i<limit;i++) {
			document.frmForecastDelete.elements[i].disabled = false;
		}
		fnSubmitForm("deleteForecastDelete.html","frmForecastDelete");
	}
}
function fnSubmitVT(){
	sessionStorage.removeItem("popup");
	var output=document.getElementById('lightcontent').innerHTML;
	sessionStorage.setItem("popup",output);
	fnSubmitForm("queryForecastDelete.html","frmForecastDelete");
}
function checkBoxDisableYes(chkObj){
	var name = chkObj.id;
	document.getElementById(name).value="";
	document.getElementById(name).value="Cognos";
	document.getElementById("txtUpdateRestriction_all").value="";
	document.getElementById("txtUpdateRestriction_uploadData").value="";
	document.getElementById("txtUpdateRestriction_planning").value="";
}
// For Vision Planning
function checkBoxDisableYes1(chkObj){
	var name = chkObj.id;
	document.getElementById(name).value="";
	document.getElementById(name).value="SYSGEN";
	document.getElementById("txtUpdateRestriction_all").value="";
	document.getElementById("txtUpdateRestriction_cognos").value="";
	document.getElementById("txtUpdateRestriction_uploadData").value="";
}
function checkBoxDisableYes2(chkObj){
	var name = chkObj.id;
	document.getElementById(name).value="";
	document.getElementById(name).value="SPREAD";
	document.getElementById("txtUpdateRestriction_all").value="";
	document.getElementById("txtUpdateRestriction_cognos").value="";
	document.getElementById("txtUpdateRestriction_planning").value="";
}
function fnClearCheckBox(chkObj){
   document.getElementById(chkObj).value="";
   document.getElementById(chkObj).value="Y";
}
function checkBoxDisableNo(chkObj){
	   var name = chkObj.id;
	   document.getElementById(name).value="";
	   document.getElementById(name).value="All";
	   document.getElementById("txtUpdateRestriction_uploadData").value="";
		document.getElementById("txtUpdateRestriction_cognos").value="";
		document.getElementById("txtUpdateRestriction_planning").value="";
}
function unHideGrid(){
	document.getElementById("divUpDateRestrict").style.display='block';
}
function hideGrid(){
	document.getElementById("divUpDateRestrict").style.display='none';
}
$(document).ready(function() {
	if(actionType=='Clear'){
		sessionStorage.setItem("popup",'');
	}
});
</script>

<form  action="post" name="frmForecastDelete" id="frmForecastDelete">
<input type="hidden" id="popup" name="popup"/>
<input type="hidden" id="idPreviousActionType" name="previousActionType"/>
<input type="hidden" name="dateCreation" value="<%=forecastDeleteVb.getDateCreation()%>"/>
	<input type="hidden" name="dateLastModified" value="<%=forecastDeleteVb.getDateLastModified()%>"/>
	<input type="hidden" name="maker" value="<%=forecastDeleteVb.getMaker()%>"/>
	<input type="hidden" name="verifier" value="<%=forecastDeleteVb.getVerifier()%>"/>
<input type="hidden" name="csrfPreventionSalt" id="txtCsrfPreventionSalt" value="<c:out value='${csrfPreventionSalt}'/>"/>
<table border="0"  id="tableID"  width="55%" cellpadding="0" cellspacing="1">
<tbody>
	<tr>
		<td nowrap><message:message code="year" />&nbsp;<span style="color:red;">*</span></td>
		 <td>
			<input type="text" style="width: 243px;text-align: right;" autocomplete="off" size="25" 
			onblur="fnOnlyInt(event, this);" onkeypress="return blockNonNumbers(this, event, false, false);" 
			maxlength="4" value="<%=forecastDeleteVb.getYear()%>" id="txtYear" name="year" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>
		<td nowrap id="tdID"><message:message code="dataSource"/>&nbsp;<span style="color:red;">*</span></td>
		<td id="tdID">
			<select class='chosen-select' name="dataSource" id="lstDataSource" style="width:250px;">
			<option value="-1">- Select -</option>
			<% for (Ctr = 0; Ctr < dataSourceAC.size(); Ctr++){
				vObjAlphaTab = (AlphaSubTabVb) dataSourceAC.get(Ctr);
				if (forecastDeleteVb.getDataSource().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
					<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}else{%>
					<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}}%>
			</select>
		</td>
	</tr>
	<tr>
		<td id="tdID"><message:message code="inputType" /><span style="color:red;">&nbsp;*</span></td>
		<td id="tdID"> 
	       	<input type="radio" onClick="checkBoxDisableNo(this);" onChange="checkBoxDisableNo(this)" name="deleteSource" id="txtUpdateRestriction_all" value="All">
	        <label for="txtUpdateRestriction_all"><span></span><message:message code="all" /></label>
		</td>	
	</tr>
	<tr><td id="tdID"></td> 
	<td id="tdID">    	
	    	<input type="radio" onClick="checkBoxDisableYes(this);" onChange="checkBoxDisableYes(this)" name="deleteSource" id="txtUpdateRestriction_cognos" value="Cognos">
	        <label for="txtUpdateRestriction_cognos"><span></span><message:message code="cognos" /></label>
	</td>
	</tr>
	<tr><td id="tdID"></td> 
	<td id="tdID">        
	        <input type="radio" onClick="checkBoxDisableYes2(this);" onChange="checkBoxDisableYes2(this)" name="deleteSource" id="txtUpdateRestriction_uploadData" value="SPREAD">
	        <label for="txtUpdateRestriction_uploadData"><span></span><message:message code="uploadData" /></label>
	</td>
	</tr>
	<tr><td id="tdID"></td> 
	<td id="tdID">        
	        <input type="radio" onClick="checkBoxDisableYes1(this);" onChange="checkBoxDisableYes1(this)" name="deleteSource" id="txtUpdateRestriction_planning" value="SYSGEN">
	        <label for="txtUpdateRestriction_planning"><span></span><message:message code="visionPlanning" /></label>
		</td>
	</tr>
</table>

	
	<% if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length() > 0){
		if("F".equalsIgnoreCase(strSeverity)){%>
			<script>
			actionType = '<%=forecastDeleteVb.getPreviousActionType()%>';
			showAlert("<message:message code='error' javaScriptEscape='true' />", "<%=strResult%>", "error", '');
			</script>	
	<%}else if("S".equalsIgnoreCase(strSeverity)){%>
			<script>
				$.msgBox({
				    title:"<message:message code='success' javaScriptEscape='true'/>",
				    content:"<%=strResult%>"
				});
				var limit = document.frmForecastDelete.elements.length;
				for (i=0;i<limit;i++) {
					document.frmForecastDelete.elements[i].disabled = true;
				}
			</script>
	<%}}%>
	<% if(!"Clear".equalsIgnoreCase(actionType) && ("S".equalsIgnoreCase(strSeverity))){%>
	<script language="JavaScript">
		disableKeyFieldsLoc(true);
	</script>
	<% }%>
	<script type="text/javascript">
	$(function() {
		$('#txtCutOfDate').datepick();
	});
	if(<%=forecastDeleteVb.getDeleteSource().equalsIgnoreCase("All")%>){
		$('#txtUpdateRestriction_all').attr('checked','checked');
	}else if(<%=forecastDeleteVb.getDeleteSource().equalsIgnoreCase("Cognos")%>){
		$('#txtUpdateRestriction_cognos').attr('checked','checked');
	}else if(<%=forecastDeleteVb.getDeleteSource().equalsIgnoreCase("SPREAD")%>){
		$('#txtUpdateRestriction_uploadData').attr('checked','checked');
	}else if(<%=forecastDeleteVb.getDeleteSource().equalsIgnoreCase("SYSGEN")%>){
		$('#txtUpdateRestriction_planning').attr('checked','checked');
	}
	actionType = 'QueryResults';
</script>
</form>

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
		<span class="wowwindow-title"></span>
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