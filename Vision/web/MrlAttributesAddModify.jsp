<%@page import="com.vision.vb.AccountsVb"%>
<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@include file="taglib_includes.jsp" %>
<%@include file="MagnifierFunction.jsp"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
 <%@page import="com.vision.util.Constants"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.wb.MenuWb"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.vb.MrlAttributeLevelsVb"%>
<%@page import="com.vision.vb.MrlAttributesVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<script src="js/jquery-ui.js"></script>
<%	/* JSP Variables Initialisation */
	String strCategory        = "";
  	String actionType         = "Clear";
  	String strResult          = "";
  	String strSeverity        = "";
  	int Ctr                   = 0;
  	int Ctr2                  = 0;
  	int pageSize = 20;
  	HttpSession httpses       = request.getSession();
  	String strMakerName       = "";
	String strVerifierName    = "";
	NumSubTabVb vObjNumTab   = null;
	ExceptionCode exceptionCode = null;
	ArrayList<NumSubTabVb> statusAC = null;
	ArrayList<AlphaSubTabVb> mrlAttrLevelAc = null;
	ArrayList<NumSubTabVb> attributeTypeAc = null;
	ArrayList recordIndicatorAC = null;
	ArrayList<MrlAttributeLevelsVb> attributeLevelsAC = null;
	ArrayList<MrlAttributesVb> attributesAC = null;
	AlphaSubTabVb vObjAlphaTab = null;
	MrlAttributeLevelsVb mrlAttributeLevelsVb = null;
	MrlAttributesVb mrlAttributesVb = null;
	int queryPopupLength = -1;
	if(httpses.getAttribute("pageLoadValues")!=null){
		List list = (ArrayList)httpses.getAttribute("pageLoadValues");
		if (list != null && list.size()>0){
			statusAC = (ArrayList) list.get(0);
			recordIndicatorAC = (ArrayList) list.get(1);
			mrlAttrLevelAc = (ArrayList) list.get(6);
			attributeTypeAc = (ArrayList) list.get(7);
		}		
	}
	if(request.getAttribute("childPageLoadValues")!=null){
		List list1 = (ArrayList)request.getAttribute("childPageLoadValues");
		if (list1 != null && list1.size()>0){
			attributesAC = (ArrayList) list1.get(0);
			attributeLevelsAC = (ArrayList) list1.get(1);
			mrlAttributeLevelsVb = attributeLevelsAC.get(0);
			mrlAttributesVb = attributesAC.get(0);
		}		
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
		mrlAttributeLevelsVb = (MrlAttributeLevelsVb)exceptionCode.getOtherInfo();
		mrlAttributesVb = mrlAttributeLevelsVb.getMrlAttributesList().get(0);
		actionType = exceptionCode.getActionType();
	}
%>
<script>
actionType = '<%=actionType%>';
window.history.forward(-1);
var ajx_req1;
var targetField1 = "<%=mrlAttributesVb.getMakerName()%>";
var targetField2 = "<%=mrlAttributesVb.getVerifierName()%>";
function fnClose(){
	if(targetField1 != ""){
		document.getElementById(targetField1).value = document.getElementById('txtMrlAttribute').value;
	}
	if(targetField2 != "")
		document.getElementById(targetField2).value = document.getElementById('txtMrlAttrDescription').value; 
	document.getElementById('lightcontentSelection').style.display='none';
	document.getElementById('fadecontentSelection').style.display='none';
	$('#commonOverlay').remove();
}
function fnSave(){
	if(fnValidateLevels()){
		if(document.frmMrlAttributesAddMod.txtMrlAttribute.disabled == true){
			fnSubmitModifyRecord();
		}else{	
			fnSubmitModifyRecord();
		}
	}
}
$( "#lightcontentSelection" ).draggable({
   	    containment: "body",
   	    cursor: "move",
   	    handle:".wowwindow-controlbar"
});
function fnValidateLevels(){
	if(!stringHasValue(document.getElementById('txtMrlAttribute').value)){
		showAlert("<message:message code='mrlAttribute' javaScriptEscape='true' />", "<message:message code='alertMrlAttribute' javaScriptEscape='true' />", "error", 'txtMrlAttribute');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtMrlAttrShortDesc').value)){
		showAlert("<message:message code='shortDescription' javaScriptEscape='true' />", "<message:message code='alertShortDescription' javaScriptEscape='true' />", "error", 'txtMrlAttrShortDesc');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtMrlAttrDescription').value)){
		showAlert("<message:message code='description' javaScriptEscape='true' />", "<message:message code='alertDescription' javaScriptEscape='true' />", "error", 'txtMrlAttrDescription');
		return false;
	}
	if(document.getElementById('lstMrlAttrType').value == "-1"){
		showAlert("<message:message code='attributeType' javaScriptEscape='true' />", "<message:message code='alertMrlAttributeType' javaScriptEscape='true' />", "error", 'lstMrlAttrType');
		return false;
	}
	return true;
}
function fnSubmitModifyRecord(){
	 document.frmMrlAttributesAddMod.lstRecordIndicator_Ad.disabled = false;
	 document.frmMrlAttributesAddMod.lstMrlAttributeLevel.disabled = false;
	 document.frmMrlAttributesAddMod.txtMrlAttribute.disabled = false;
	  var mydata = $("#frmMrlAttributesAddMod").serialize();
	  var act = "modifyMrlAttributes.html";
	  
		 fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({
	            type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	            url: act,
	            data: mydata,
		        beforeSend: function (){
	         		 showProgressBar();
	      	  	}, complete: function (){
		          	hideProgressBar();
		        	document.getElementById('lightcontentSelection').style.display='block';
					document.getElementById('fadecontentSelection').style.display='block';	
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
     	  	},
	            success: function(response, textStatus, xhr) {
	               $('#lightcontentSelection').html(response);
	            },
	            error: function(xhr, textStatus, errorThrown) {
	    	 		$('#lightcontentSelection').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound" javaScriptEscape="true" /></p>');
	            }
	        });
}
</script>
<div class="wowwindow-controlbar">
	<div class="close" title="<message:message code="clickToClose"/>"style="cursor:pointer;margin-top:5px;" onClick="fnClose();"></div>
	<div class="wowwindow-title"><th class="ui-state-default" nowrap><message:message code="mrlAttributes" />&nbsp;<message:message code="add" />/<message:message code="modify" /></div>	
 </div>
 <div class="slidingDivSelection" style="display: block;width: 100% !important;height: 100%;position: 5px;overflow: auto;border:none !important;padding-bottom:0px !important;">
	<form method="POST" name="frmMrlAttributesAddMod" id="frmMrlAttributesAddMod" width="100%">
	<input type="hidden" name="newRecord" id="txtNewRecord" value="<%= mrlAttributesVb.isNewRecord()%>"/>
	<input type="hidden" name="makerName" id="txtTragetField1" value="<%= mrlAttributesVb.getMakerName()%>"/>
	<input type="hidden" name="verifierName" id="txtTragetField2" value="<%= mrlAttributesVb.getVerifierName()%>"/>
	 <table width="100%" id="tableID" style="padding: 0 10px 10px;">
		<tr>
		<td nowrap><message:message code="recordIndicator" /></td>
		<td>
	       <select class='chosen-select'  name="recordIndicator" id="lstRecordIndicator_Ad" style="width:383px;" disabled="true">
	       <option selected value="-1"><message:message code="select" /></option>
				<% for (Ctr = 0; Ctr < recordIndicatorAC.size(); Ctr++){
				vObjNumTab = (NumSubTabVb) recordIndicatorAC.get(Ctr);
				if (mrlAttributesVb.getRecordIndicator()== vObjNumTab.getNumSubTab()){%>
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
				<select class='chosen-select'  name="mrlAttLevelStatus" id="lstMrlAttLevelStatus" style="width:383px;">
				<option value="-1"><message:message code="select" /></option>
				<% for (NumSubTabVb numSubTabVb : statusAC){
				if (mrlAttributesVb.getMrlAttrStatus()== numSubTabVb.getNumSubTab()){%>
				<option Selected value = "<%=numSubTabVb.getNumSubTab()%>" >  <%=numSubTabVb.getDescription().trim()%></option>
				<%}else{%>
				<option value = "<%=numSubTabVb.getNumSubTab()%>" >  <%=numSubTabVb.getDescription().trim()%></option>
				<%}}%>
				</select>
		</td>
		</tr>
		<tr>
			<td id="tdID" nowrap><message:message code="mrlAttributeLevel" />&nbsp;<font color="#FF0000">*</font>&nbsp;</td>
			<td id="tdID">
				<select class='chosen-select'  name="mrlAttributeLevel" id="lstMrlAttributeLevel" style="width:383px;" disabled="true">
				<option value="-1"><message:message code="select" /></option>
				<% for (AlphaSubTabVb alphaSubTabVb : mrlAttrLevelAc){
					if (mrlAttributeLevelsVb.getMrlAttributeLevel().equalsIgnoreCase(alphaSubTabVb.getAlphaSubTab())){%>
						<option Selected value = "<%=alphaSubTabVb.getAlphaSubTab()%>" >  <%=alphaSubTabVb.getDescription().trim()%></option>
					<%}else{%>
						<option value = "<%=alphaSubTabVb.getAlphaSubTab()%>" >  <%=alphaSubTabVb.getDescription().trim()%></option>
					<%}}%>
				</select>
			</td>
		</tr>
		<tr>
			<td id="tdID" nowrap><message:message code="description" /></td>
			<td id="tdID">
				<input class=" x-form-text x-form-field" type="text" readonly="readonly" autocomplete="off" name="mrlAttributeLevelDesc" style="width: 375px;"
				id="txtMrlAttributeLevelDesc" value="<%=mrlAttributeLevelsVb.getMrlAttributeLevelDesc()%>">
			</td>			
		</tr>
		<tr>
			<td colspan="2" id="tdID"><div id="hrcol"></div></td>
		</tr>
		<tr>
			<td nowrap id="tdID" nowrap><message:message code="attribute" />&nbsp;<font color="#FF0000">*</font>&nbsp;</td>
			<td id="tdID">
				<input class=" x-form-text x-form-field" type="text" autocomplete="off" name="mrlAttribute" 
				style="width: 375px; text-transform: uppercase;" maxlength="7" id="txtMrlAttribute" value="<%=mrlAttributesVb.getMrlAttribute()%>"
				onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" onBlur="fnEnterAlphaNumber(event, this);">
			</td>
		</tr>
		<tr>
			<td id="tdID" nowrap><message:message code="shortDescription" /></td>
			<td id="tdID">
				<input class=" x-form-text x-form-field" type="text" maxlength="20" autocomplete="off" name="mrlAttrShortDesc" style="width: 375px;"
				id="txtMrlAttrShortDesc" value="<%=mrlAttributesVb.getMrlAttrShortDesc()%>">
			</td>			
		</tr>
		<tr>
			<td id="tdID" nowrap><message:message code="description" /></td>
			<td id="tdID">
				<input class=" x-form-text x-form-field" type="text" maxlength="45" autocomplete="off" name="mrlAttrDescription" style="width: 375px;"
				id="txtMrlAttrDescription" value="<%=mrlAttributesVb.getMrlAttrDescription()%>">
			</td>			
		</tr>
		<tr>
			<td id="tdID" nowrap><message:message code="attributeType" /></td>
			<td id="tdID">
				<select class='chosen-select'  name="mrlAttrType" id="lstMrlAttrType" style="width:383px;">
				<option value="-1"><message:message code="select" /></option>
					<% for (NumSubTabVb numSubTabVb : attributeTypeAc){
					if (mrlAttributesVb.getMrlAttrType()== numSubTabVb.getNumSubTab()){%>
					<option Selected value = "<%=numSubTabVb.getNumSubTab()%>" >  <%=numSubTabVb.getDescription().trim()%></option>
					<%}else{%>
					<option value = "<%=numSubTabVb.getNumSubTab()%>" >  <%=numSubTabVb.getDescription().trim()%></option>
					<%}}%>
				</select>
			</td>
		</tr>
	</table>
<% if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length() > 0){
	if("F".equalsIgnoreCase(strSeverity)){%>
		<script>
			actionType = '<%=mrlAttributesVb.getPreviousActionType()%>';
			showAlert("<message:message code='error' javaScriptEscape='true' />", "<%=strResult%>", "error", '');
		</script>	
<%}else if("S".equalsIgnoreCase(strSeverity)){%>
	<script>
		showAlert("<message:message code='success' javaScriptEscape='true' />", "<%=strResult%>", '', '');
		var limit = document.frmMrlAttributesAddMod.elements.length;
		for (i=0;i<limit;i++) {
			document.frmMrlAttributesAddMod.elements[i].disabled = true;
		}			
	</script>
<%}}%>
<% if(!mrlAttributesVb.isNewRecord()){%> 
<script>
	document.getElementById('txtMrlAttribute').disabled = true;
</script>
<%}%>
<%-- <div>
	<%@include file="buttonSaveClose.jsp" %>
</div> --%>
<%if("Clear".equalsIgnoreCase(actionType) || "F".equalsIgnoreCase(strSeverity)){%>
<table id="btnSaveClose" border="0" width="200" align="center">
  <tr>
    <td id="tdApproverec" width="70">
      <div align="center" id="imgSave" >
      	<a href="#" class="button save" id="buttonSave" title="<message:message code="save" />" onclick="fnSave()"><message:message code="save" /></a>
      </div>
    </td>
    <td style="width:10%"></td>
    <td width="70" id="tdRejectrec" > 
      <div align="center" id="imgClose" >
       <a href="#" class="button reject" title="<message:message code="close" />" onclick="fnClose()"><message:message code="close" /></a>
      </div>
    </td>
</tr>
</table>
<%}else{%>
<table id="btnOnlyClose" border="0" width="200" align="center">
  <tr>
    <td style="width:10%"></td>
    <td width="70" id="tdRejectrec" > 
      <div align="center" id="imgClose" >
       <a href="#" style="width: 35px" class="button reject" title="<message:message code="close" />" onclick="fnClose()"><message:message code="close" /></a>
      </div>
    </td>
</tr>
</table>
<%}%>
</form>
</div>
</script>