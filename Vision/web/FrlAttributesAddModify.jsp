<%@page import="com.vision.vb.AccountsVb"%>
<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@include file="taglib_includes.jsp" %>
<%@include file="MagnifierFunction.jsp"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
 <%@page import="com.vision.util.Constants"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.wb.MenuWb"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.vb.FrlAttributeLevelsVb"%>
<%@page import="com.vision.vb.FrlAttributesVb"%>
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
	ArrayList<AlphaSubTabVb> frlAttrLevelAc = null;
	ArrayList<NumSubTabVb> attributeTypeAc = null;
	ArrayList recordIndicatorAC = null;
	ArrayList<FrlAttributeLevelsVb> attributeLevelsAC = null;
	ArrayList<FrlAttributesVb> attributesAC = null;
	AlphaSubTabVb vObjAlphaTab = null;
	FrlAttributeLevelsVb frlAttributeLevelsVb = null;
	FrlAttributesVb frlAttributesVb = null;
	int queryPopupLength = -1;
	if(httpses.getAttribute("pageLoadValues")!=null){
		List list = (ArrayList)httpses.getAttribute("pageLoadValues");
		if (list != null && list.size()>0){
			statusAC = (ArrayList) list.get(0);
			recordIndicatorAC = (ArrayList) list.get(1);
			frlAttrLevelAc = (ArrayList) list.get(6);
			attributeTypeAc = (ArrayList) list.get(7);
		}		
	}
	if(request.getAttribute("childPageLoadValues")!=null){
		List list1 = (ArrayList)request.getAttribute("childPageLoadValues");
		if (list1 != null && list1.size()>0){
			attributesAC = (ArrayList) list1.get(0);
			attributeLevelsAC = (ArrayList) list1.get(1);
			frlAttributeLevelsVb = attributeLevelsAC.get(0);
			frlAttributesVb = attributesAC.get(0);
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
		frlAttributeLevelsVb = (FrlAttributeLevelsVb)exceptionCode.getOtherInfo();
		frlAttributesVb = frlAttributeLevelsVb.getFrlAttributesList().get(0);
		actionType = exceptionCode.getActionType();
	}
%>
<script>
actionType = '<%=actionType%>';
window.history.forward(-1);
var ajx_req1;
var targetField1 = "<%=frlAttributesVb.getMakerName()%>";
var targetField2 = "<%=frlAttributesVb.getVerifierName()%>";
function fnClose(){
	if(targetField1 != ""){
		document.getElementById(targetField1).value = document.getElementById('txtFrlAttribute').value;
	}
	if(targetField2 != "")
		document.getElementById(targetField2).value = document.getElementById('txtFrlAttrDescription').value; 
	document.getElementById('lightcontentSelection').style.display='none';
	document.getElementById('fadecontentSelection').style.display='none';
	$('#commonOverlay').remove();
}
function fnSave(){
	if(fnValidateLevels()){
		if(document.frmFrlAttributesAddMod.txtFrlAttribute.disabled == true){
			fnSubmitModifyRecord();
		}else{	
			fnSubmitModifyRecord();
		}
	}
}
var w=$('#center').parent().width();
var aw=(w-540)/2;
$('.white_overlaycontentreviewselection').css('left',aw);
$('.white_overlaycontentreviewselection').css('right',aw);
$('.white_overlaycontentreviewselection').css('top','');
$('.white_overlaycontentreviewselection').removeClass("top");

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
$( "#lightcontentSelection" ).draggable({
	    containment: "body",
	    cursor: "move",
	    handle:".wowwindow-controlbar"
});

function fnValidateLevels(){
	if(!stringHasValue(document.getElementById('txtFrlAttribute').value)){
		showAlert("<message:message code='frlAttribute' javaScriptEscape='true' />", "<message:message code='alertFrlAttribute' javaScriptEscape='true' />", "error", 'txtFrlAttribute');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtFrlAttrShortDesc').value)){
		showAlert("<message:message code='shortDescription' javaScriptEscape='true' />", "<message:message code='alertShortDescription' javaScriptEscape='true' />", "error", 'txtFrlAttrShortDesc');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtFrlAttrDescription').value)){
		showAlert("<message:message code='description' javaScriptEscape='true' />", "<message:message code='alertDescription' javaScriptEscape='true' />", "error", 'txtFrlAttrDescription');
		return false;
	}
	if(document.getElementById('lstFrlAttrType').value == "-1"){
		showAlert("<message:message code='attributeType' javaScriptEscape='true' />", "<message:message code='alertFrlAttributeType' javaScriptEscape='true' />", "error", 'lstFrlAttrType');
		return false;
	}
	return true;
}
function fnSubmitModifyRecord(){
	 document.frmFrlAttributesAddMod.lstRecordIndicator_Ad.disabled = false;
	 document.frmFrlAttributesAddMod.lstFrlAttributeLevel.disabled = false;
	 document.frmFrlAttributesAddMod.txtFrlAttribute.disabled = false;
	  var mydata = $("#frmFrlAttributesAddMod").serialize();
	  var act = "modifyFrlAttributes.html";
	  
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
	<div class="wowwindow-title"><th class="ui-state-default" nowrap><message:message code="frlAttributes" />&nbsp;<message:message code="add" />/<message:message code="modify" /></div>	
 </div>
 <div class="slidingDivSelection" style="display: block;width: 100% !important;height: 100%;position: 5px;overflow: auto;border:none !important;padding-bottom:0px !important;">
	<form method="POST" name="frmFrlAttributesAddMod" id="frmFrlAttributesAddMod" width="100%">
		<input type="hidden" name="newRecord" id="txtNewRecord" value="<%= frlAttributesVb.isNewRecord()%>"/>
		<input type="hidden" name="makerName" id="txtTragetField1" value="<%= frlAttributesVb.getMakerName()%>"/>
		<input type="hidden" name="verifierName" id="txtTragetField2" value="<%= frlAttributesVb.getVerifierName()%>"/>
		<table width="100%" id="tableID" style="padding:10px;">
		 <tr>
			<td nowrap><message:message code="recordIndicator" /></td>
			<td>
		       <select class="chosen-select" name="recordIndicator" id="lstRecordIndicator_Ad" style="width:383px;" disabled="true">
		       <option selected value="-1"><message:message code="select" /></option>
					<% for (Ctr = 0; Ctr < recordIndicatorAC.size(); Ctr++){
					vObjNumTab = (NumSubTabVb) recordIndicatorAC.get(Ctr);
					if (frlAttributesVb.getRecordIndicator()== vObjNumTab.getNumSubTab()){%>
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
				<select class="chosen-select" name="frlAttLevelStatus" id="lstFrlAttLevelStatus" style="width:383px;">
				<option value="-1"><message:message code="select" /></option>
				<% for (NumSubTabVb numSubTabVb : statusAC){
				if (frlAttributesVb.getFrlAttrStatus()== numSubTabVb.getNumSubTab()){%>
				<option Selected value = "<%=numSubTabVb.getNumSubTab()%>" >  <%=numSubTabVb.getDescription().trim()%></option>
				<%}else{%>
				<option value = "<%=numSubTabVb.getNumSubTab()%>" >  <%=numSubTabVb.getDescription().trim()%></option>
				<%}}%>
				</select>
		</td>
		</tr>
		<tr>
			<td id="tdID" nowrap><message:message code="frlAttributeLevel" />&nbsp;<font color="#FF0000">*</font>&nbsp;</td>
			<td id="tdID" nowrap>
				<select class="chosen-select" name="frlAttributeLevel" id="lstFrlAttributeLevel" style="width:383px;" disabled="true">
				<option value="-1"><message:message code="select" /></option>
				<% for (AlphaSubTabVb alphaSubTabVb : frlAttrLevelAc){
					if (frlAttributeLevelsVb.getFrlAttributeLevel().equalsIgnoreCase(alphaSubTabVb.getAlphaSubTab())){%>
						<option Selected value = "<%=alphaSubTabVb.getAlphaSubTab()%>" >  <%=alphaSubTabVb.getDescription().trim()%></option>
					<%}else{%>
						<option value = "<%=alphaSubTabVb.getAlphaSubTab()%>" >  <%=alphaSubTabVb.getDescription().trim()%></option>
					<%}}%>
				</select>
			</td>
		</tr>
		<tr>
			<td id="tdID" nowrap><message:message code="description" /></td>
			<td id="tdID" nowrap>
				<input class=" x-form-text x-form-field" type="text" readonly="readonly" autocomplete="off" name="frlAttributeLevelDesc" style="width: 375px;"
				id="txtFrlAttributeLevelDesc" value="<%=frlAttributeLevelsVb.getFrlAttributeLevelDesc()%>">
			</td>			
		</tr>
		<tr>
			<td colspan="2" id="tdID"><div id="hrcol"></div></td>
		</tr>
		<tr>
			<td nowrap id="tdID"><message:message code="attribute" />&nbsp;<font color="#FF0000">*</font>&nbsp;</td>
			<td id="tdID" nowrap>
				<input class=" x-form-text x-form-field" type="text" autocomplete="off" name="frlAttribute" 
				style="width: 375px; text-transform: uppercase;" maxlength="7" id="txtFrlAttribute" value="<%=frlAttributesVb.getFrlAttribute()%>"
				onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" onBlur="fnEnterAlphaNumber(event, this);">
			</td>
		</tr>
		<tr>
			<td id="tdID" nowrap><message:message code="shortDescription" /></td>
			<td id="tdID" nowrap>
				<input class=" x-form-text x-form-field" type="text" maxlength="20" autocomplete="off" name="frlAttrShortDesc" style="width: 375px;"
				id="txtFrlAttrShortDesc" value="<%=frlAttributesVb.getFrlAttrShortDesc()%>">
			</td>			
		</tr>
		<tr>
			<td id="tdID" nowrap><message:message code="description" /></td>
			<td id="tdID" nowrap>
				<input class=" x-form-text x-form-field" type="text" maxlength="45" autocomplete="off" name="frlAttrDescription" style="width: 375px;"
				id="txtFrlAttrDescription" value="<%=frlAttributesVb.getFrlAttrDescription()%>">
			</td>			
		</tr>
		<tr>
			<td id="tdID" nowrap><message:message code="attributeType" /></td>
			<td id="tdID" nowrap>
				<select class="chosen-select" name="frlAttrType" id="lstFrlAttrType" style="width:383px;">
				<option value="-1"><message:message code="select" /></option>
					<% for (NumSubTabVb numSubTabVb : attributeTypeAc){
					if (frlAttributesVb.getFrlAttrType()== numSubTabVb.getNumSubTab()){%>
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
			actionType = '<%=frlAttributesVb.getPreviousActionType()%>';
			showAlert("<message:message code='error' javaScriptEscape='true' />", "<%=strResult%>", "error", '');
		</script>	
<%}else if("S".equalsIgnoreCase(strSeverity)){%>
	<script>
		showAlert("<message:message code='success' javaScriptEscape='true' />", "<%=strResult%>", '', '');
		var limit = document.frmFrlAttributesAddMod.elements.length;
		for (i=0;i<limit;i++) {
			document.frmFrlAttributesAddMod.elements[i].disabled = true;
		}			
	</script>
<%}}%>
<% if(!frlAttributesVb.isNewRecord()){%> 
<script>
	document.getElementById('txtFrlAttribute').disabled = true;
</script>
<%}%>
</form>
<div style="background-color: #D4EEF9 !important">	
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
       <a href="#" style="width: 30px" class="button reject" title="<message:message code="close" />" onclick="fnClose()"><message:message code="close" /></a>
      </div>
    </td>
</tr>
</table>
<%}%>
</div>
</div>
