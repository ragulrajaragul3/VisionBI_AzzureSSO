<%@page import="com.crystaldecisions.reports.common.StringUtil"%>
<%@page import="com.vision.vb.OucAttributeLevelsVb"%>
<%@page import="com.vision.vb.OucAttributeLevelsVb"%>
<%@page import="com.vision.vb.AccountsVb"%>
<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@include file="taglib_includes.jsp" %>
<%@include file="MagnifierFunction.jsp"%> 
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
 <%@page import="com.vision.util.Constants"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.wb.MenuWb"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.vb.OucAttributesVb"%>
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
	ArrayList<NumSubTabVb> oucTypeAc = null;
	ArrayList<AlphaSubTabVb> attributeLevelAC = null;
	ArrayList recordIndicatorAC = null;
	ArrayList<OucAttributeLevelsVb> oucAttributeLevelsAC = null;
	ArrayList<OucAttributesVb> oucAttributesAC = null;
	ArrayList<NumSubTabVb> attributeTypeAC = null;
	AlphaSubTabVb vObjAlphaTab = null;
	OucAttributeLevelsVb oucAttributeLevelsVb = null;
	OucAttributesVb oucAttributesVb = null;
	int queryPopupLength = -1;
	if(httpses.getAttribute("pageLoadValues")!=null){
		List list = (ArrayList)httpses.getAttribute("pageLoadValues");
		if (list != null && list.size()>0){
			statusAC = (ArrayList) list.get(0);
			recordIndicatorAC = (ArrayList) list.get(1);
			oucTypeAc = (ArrayList) list.get(2);
			attributeLevelAC = (ArrayList) list.get(3);
		}		
	}
	if(httpses.getAttribute("childPageLoadValues")!=null){
		List list1 = (ArrayList)httpses.getAttribute("childPageLoadValues");
		if (list1 != null && list1.size()>0){
			attributeTypeAC = (ArrayList)list1.get(0);
			oucAttributesAC = (ArrayList) list1.get(1);
			oucAttributeLevelsAC = (ArrayList) list1.get(2);
			oucAttributesVb = oucAttributesAC.get(0);
			oucAttributeLevelsVb= oucAttributeLevelsAC.get(0);
		}		
	}
	if(request.getAttribute("ExceptionCode")!=null){
		exceptionCode = (ExceptionCode)request.getAttribute("ExceptionCode");
		oucAttributesVb = (OucAttributesVb)exceptionCode.getRequest();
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
		actionType = "Modify";
	}	
%>
<script>
actionType = '<%=actionType%>';
window.history.forward(-1);

var w=$('#center').parent().width();
var aw=(w-520)/2;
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

var ajx_req1;
function fnClose(){
	if(document.frmOucAttributesAddMod.lstOucAttributeLevel.value == 1){	
		document.frmOucCodes.txtOucLevel1.value = document.frmOucAttributesAddMod.txtOucAttribute.value;
		document.frmOucCodes.txtOucLevel1Desc.value = document.frmOucAttributesAddMod.txtOucAttrDescription.value;
	}else if(document.frmOucAttributesAddMod.lstOucAttributeLevel.value == 2){	
		document.frmOucCodes.txtOucLevel2.value = document.frmOucAttributesAddMod.txtOucAttribute.value;
		document.frmOucCodes.txtOucLevel2Desc.value = document.frmOucAttributesAddMod.txtOucAttrDescription.value;
	}else if(document.frmOucAttributesAddMod.lstOucAttributeLevel.value == 3){	
		document.frmOucCodes.txtOucLevel3.value = document.frmOucAttributesAddMod.txtOucAttribute.value;
		document.frmOucCodes.txtOucLevel3Desc.value = document.frmOucAttributesAddMod.txtOucAttrDescription.value;
	}else if(document.frmOucAttributesAddMod.lstOucAttributeLevel.value == 4){	
		document.frmOucCodes.txtOucLevel4.value = document.frmOucAttributesAddMod.txtOucAttribute.value;
		document.frmOucCodes.txtOucLevel4Desc.value = document.frmOucAttributesAddMod.txtOucAttrDescription.value;
	}else if(document.frmOucAttributesAddMod.lstOucAttributeLevel.value == 5){	
		document.frmOucCodes.txtOucLevel5.value = document.frmOucAttributesAddMod.txtOucAttribute.value;
		document.frmOucCodes.txtOucLevel5Desc.value = document.frmOucAttributesAddMod.txtOucAttrDescription.value;
	}else if(document.frmOucAttributesAddMod.lstOucAttributeLevel.value == 6){	
		document.frmOucCodes.txtOucAttribute1.value = document.frmOucAttributesAddMod.txtOucAttribute.value;
		document.frmOucCodes.txtOucAttribute1Desc.value = document.frmOucAttributesAddMod.txtOucAttrDescription.value;
	}else if(document.frmOucAttributesAddMod.lstOucAttributeLevel.value == 7){	
		document.frmOucCodes.txtOucAttribute2.value = document.frmOucAttributesAddMod.txtOucAttribute.value;
		document.frmOucCodes.txtOucAttribute2Desc.value = document.frmOucAttributesAddMod.txtOucAttrDescription.value;
	}else if(document.frmOucAttributesAddMod.lstOucAttributeLevel.value == 8){	
		document.frmOucCodes.txtOucAttribute3.value = document.frmOucAttributesAddMod.txtOucAttribute.value;
		document.frmOucCodes.txtOucAttribute3Desc.value = document.frmOucAttributesAddMod.txtOucAttrDescription.value;
	}else if(document.frmOucAttributesAddMod.lstOucAttributeLevel.value == 9){	
		document.frmOucCodes.txtOucAttribute4.value = document.frmOucAttributesAddMod.txtOucAttribute.value;
		document.frmOucCodes.txtOucAttribute4Desc.value = document.frmOucAttributesAddMod.txtOucAttrDescription.value;
	}else if(document.frmOucAttributesAddMod.lstOucAttributeLevel.value == 10){	
		document.frmOucCodes.txtOucAttribute5.value = document.frmOucAttributesAddMod.txtOucAttribute.value;
		document.frmOucCodes.txtOucAttribute5Desc.value = document.frmOucAttributesAddMod.txtOucAttrDescription.value;
	}else if(document.frmOucAttributesAddMod.lstOucAttributeLevel.value == 11){	
		document.frmOucCodes.txtRegionProvince.value = document.frmOucAttributesAddMod.txtOucAttribute.value;
		document.frmOucCodes.txtRegionProvinceDesc.value = document.frmOucAttributesAddMod.txtOucAttrDescription.value;
	}else if(document.frmOucAttributesAddMod.lstOucAttributeLevel.value == 12){	
		document.frmOucCodes.txtCustomerSegment.value = document.frmOucAttributesAddMod.txtOucAttribute.value;
		document.frmOucCodes.txtCustomerSegmentDesc.value = document.frmOucAttributesAddMod.txtOucAttrDescription.value;
	}else if(document.frmOucAttributesAddMod.lstOucAttributeLevel.value == 13){	
		document.frmOucCodes.txtBusinessGroup.value = document.frmOucAttributesAddMod.txtOucAttribute.value;
		document.frmOucCodes.txtBusinessGroupDesc.value = document.frmOucAttributesAddMod.txtOucAttrDescription.value;
	}
	document.getElementById('lightcontentSelection').style.display='none';
	document.getElementById('fadecontentSelection').style.display='none';
	$('#commonOverlay').remove();
}

function fnSave(){
	if(fnValidateLevels()){
		if(document.frmOucAttributesAddMod.txtOucAttribute.disabled == false){
			document.getElementById('txtNewRecord').value = true;
		}else{
			document.getElementById('txtNewRecord').value = false;
		}
	fnSubmitModifyRecord();
	}
}
function fnValidateLevels(){
	if(!stringHasValue(document.getElementById('txtOucAttribute').value)){
		showAlert("<message:message code='oucAttribute' javaScriptEscape='true' />", "<message:message code='alertOUCAttribute' javaScriptEscape='true' />", "error", 'txtOucAttribute');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtOucAttrShortDesc').value)){
		showAlert("<message:message code='oucShortDescription' javaScriptEscape='true' />", "<message:message code='alertPleaseentervalueforOUCShortDesc' javaScriptEscape='true' />", "error", 'txtOucAttrShortDesc');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtOucAttrDescription').value)){
		showAlert("<message:message code='oucShortDescription' javaScriptEscape='true' />", "<message:message code='alertPleaseentervalueforOUCDescription' javaScriptEscape='true' />", "error", 'txtOucAttrDescription');
		return false;
	}
	if(document.getElementById('lstOucAttrType').value == "-1"){
		showAlert("<message:message code='oucAttrType' javaScriptEscape='true' />", "<message:message code='alertOUCAttributeType' javaScriptEscape='true' />", "error", 'lstOucAttrType');
		return false;
	}
	return true;
}
function fnSubmitModifyRecord(){
	 document.frmOucAttributesAddMod.lstRecordIndicatorAdd.disabled = false;
	 document.frmOucAttributesAddMod.lstOucAttributeLevel.disabled = false;
	 document.frmOucAttributesAddMod.txtOucAttribute.disabled = false;
	  var mydata = $("#frmOucAttributesAddMod").serialize();
	  var act = "modifyOucAttributes.html";
	  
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
	<div class="close" title="<message:message code="clickToClose"/>" style="cursor:pointer;margin-top:5px;" onClick="fnClose();"></div>
	<div class="wowwindow-title"><th class="ui-state-default" nowrap><message:message code="oucAttrributesAddModify" /></div>	
 </div>
<div class="slidingDivSelection" style="display: block;width: 100%;height: 100%;overflow: none;border:none !important;padding:0px !important;">
<form method="POST" name="frmOucAttributesAddMod" id="frmOucAttributesAddMod" width="100%">
   <input type="hidden" id="txtNewRecord" name="newRecord" value="<%=oucAttributesVb.isNewRecord()%>"/>
     <table width="100%" id="tableID" style="padding-bottom :10px; padding-left :10px; padding-top :10px; padding-right :10px;">
		<tr>
		<td nowrap><message:message code="recordIndicator" /></td>
		<td >
	       <select class='chosen-select' class='chosen-select' name="recordIndicator" id="lstRecordIndicatorAdd" style="width:383px;" disabled="true">
	       <option value="-1"><message:message code="select" /></option>
				<% for (Ctr = 0; Ctr < recordIndicatorAC.size(); Ctr++){
				vObjNumTab = (NumSubTabVb) recordIndicatorAC.get(Ctr);
				if (oucAttributeLevelsVb.getRecordIndicator()== vObjNumTab.getNumSubTab()){%>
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
				<select class='chosen-select'  name="oucAttrStatus" id="lstOucAttrStatus" style="width:383px; " disabled="true">
				<% for (NumSubTabVb numSubTabVb : statusAC){
				if (oucAttributesVb.getOucAttrStatus()== numSubTabVb.getNumSubTab()){%>
				<option Selected value = "<%=numSubTabVb.getNumSubTab()%>" >  <%=numSubTabVb.getDescription().trim()%></option>
				<%}else{%>
				<option value = "<%=numSubTabVb.getNumSubTab()%>" >  <%=numSubTabVb.getDescription().trim()%></option>
				<%}}%>
				</select>
		</td>
		</tr>
		<tr>
			<td id="tdID" nowrap><message:message code="attributeLevel" />&nbsp;<font color="#FF0000">*</font>&nbsp;</td>
			<td id="tdID" nowrap>
				<select class='chosen-select'  name="oucAttributeLevel" id="lstOucAttributeLevel" style="width:383px;" disabled="true">
				<option value=""><message:message code="select" /></option>
				<% for (AlphaSubTabVb alphaSubTabVb : attributeLevelAC){
					if (oucAttributeLevelsVb.getOucAttributeLevel().equalsIgnoreCase(alphaSubTabVb.getAlphaSubTab())){%>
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
				<input class=" x-form-text x-form-field" type="text" readonly="readonly" autocomplete="off" name="oucAttributeLevelDesc" style="width: 375px;"
				id="txtProductAttributeLevelDesc" value="<%=oucAttributeLevelsVb.getOucAttributeLevelDesc()%>">
			</td>			
		</tr>
		<tr>
			<td colspan="2" id="tdID"><div id="hrcol"></div></td>
		</tr>
		<tr>
			<td nowrap id="tdID" nowrap><message:message code="attribute" />&nbsp;<font color="#FF0000">*</font>&nbsp;</td>
			<%if(oucAttributesVb.getOucAttribute() == null || oucAttributesVb.getOucAttribute() == "" || strSeverity == "F"){%>
				<td id="tdID" nowrap>
					<input class=" x-form-text x-form-field" type="text" autocomplete="off" name="oucAttribute" 
					style="width: 375px; text-transform: uppercase;" maxlength="10" id="txtOucAttribute" value="<%=oucAttributesVb.getOucAttribute()%>"
					onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" onBlur="fnEnterAlphaNumber(event, this);">
				</td>
			<%}else{%>
				<td id="tdID" nowrap>
					<input class=" x-form-text x-form-field" type="text" autocomplete="off" name="oucAttribute" disabled="true"
					style="width: 375px; text-transform: uppercase;" maxlength="7" id="txtOucAttribute" value="<%=oucAttributesVb.getOucAttribute()%>"
					onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" onBlur="fnEnterAlphaNumber(event, this);">
				</td>
			<%}%>
		</tr>
		<tr>
			<td id="tdID" nowrap><message:message code="shortDescription" /></td>
			<td id="tdID" nowrap>
				<input class=" x-form-text x-form-field" type="text" maxlength="20" autocomplete="off" name="oucAttrShortDesc" style="width: 375px;"
				id="txtOucAttrShortDesc" value="<%=oucAttributesVb.getOucAttrShortDesc()%>">
			</td>			
		</tr>
		<tr>
			<td id="tdID" nowrap><message:message code="description" /></td>
			<td id="tdID" nowrap>
				<input class=" x-form-text x-form-field" type="text" maxlength="45" autocomplete="off" name="oucAttrDescription" style="width: 375px;"
				id="txtOucAttrDescription" value="<%=oucAttributesVb.getOucAttrDescription()%>">
			</td>			
		</tr>
		<tr>
			<td id="tdID" nowrap><message:message code="attributeType" /></td>
			<td id="tdID" nowrap>
				<select class='chosen-select'  name="oucAttrType" id="lstOucAttrType" style="width:383px;">
				<option value="-1"><message:message code="select" /></option>
					<% for (NumSubTabVb numSubTabVb : attributeTypeAC){
					if (oucAttributesVb.getOucAttrType()== numSubTabVb.getNumSubTab()){%>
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
			actionType = '<%=oucAttributesVb.getPreviousActionType()%>';
			showAlert("<message:message code='error' javaScriptEscape='true' />", "<%=strResult%>", "error", '');
		</script>	
<%}else if("S".equalsIgnoreCase(strSeverity)){%>
	<script>
		showAlert("<message:message code='success' javaScriptEscape='true' />", "<%=strResult%>", '', '');
		var limit = document.frmOucAttributesAddMod.elements.length;
		for (i=0;i<limit;i++) {
			document.frmOucAttributesAddMod.elements[i].disabled = true;
		}			
	</script>
<%}}%>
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
       <a style="width:30px" href="#" class="button reject" title="<message:message code="close" />" onclick="fnClose()"><message:message code="close" /></a>
      </div>
    </td>
</tr>
</table>
<%}%>
</div>