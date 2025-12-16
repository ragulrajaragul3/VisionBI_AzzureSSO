<%@page import="com.crystaldecisions.reports.common.StringUtil"%>
<%@page import="com.vision.vb.ProductAttributeLevelsVb"%>
<%@page import="com.vision.vb.ProductAttributeLevelsVb"%>
<%@page import="com.vision.vb.AccountsVb"%>
<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@include file="taglib_includes.jsp" %>
<%@include file="MagnifierFunction.jsp"%> 
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
 <%@page import="com.vision.util.Constants"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.wb.MenuWb"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.vb.ProductAttributesVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<%@include file="StringUtils.jsp"%>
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
	ArrayList<NumSubTabVb> productTypeAc = null;
	ArrayList<AlphaSubTabVb> attributeLevelAC = null;
	ArrayList recordIndicatorAC = null;
	ArrayList<ProductAttributeLevelsVb> productAttributeLevelsAC = null;
	ArrayList<ProductAttributesVb> productAttributesAC = null;
	ArrayList<NumSubTabVb> attributeTypeAC = null;
	AlphaSubTabVb vObjAlphaTab = null;
	ProductAttributeLevelsVb productAttributeLevelsVb = null;
	ProductAttributesVb productAttributesVb = null;
	int queryPopupLength = -1;
	if(httpses.getAttribute("pageLoadValues")!=null){
		List list = (ArrayList)httpses.getAttribute("pageLoadValues");
		if (list != null && list.size()>0){
			statusAC = (ArrayList) list.get(0);
			recordIndicatorAC = (ArrayList) list.get(1);
			attributeLevelAC = (ArrayList) list.get(2);
			attributeTypeAC = (ArrayList) list.get(3);
		}		
	}
	 if(httpses.getAttribute("childPageLoadValues")!=null){
		List list1 = (ArrayList)httpses.getAttribute("childPageLoadValues");
		if (list1 != null && list1.size()>0){
			productAttributesAC = (ArrayList) list1.get(0);
			productAttributeLevelsAC = (ArrayList) list1.get(1);
			productAttributesVb = productAttributesAC.get(0);
			productAttributeLevelsVb = productAttributeLevelsAC.get(0);
		}		
	} 
	if(request.getAttribute("ExceptionCode")!=null){
		exceptionCode = (ExceptionCode)request.getAttribute("ExceptionCode");
		productAttributesVb = (ProductAttributesVb)exceptionCode.getRequest();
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
var w=$('#center').parent().width();
var aw=(w-510)/2;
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

actionType = '<%=actionType%>';
window.history.forward(-1);
var ajx_req1;
function fnClose(){
	$("#txtCsrfPreventionSalt").prop("disabled",false);
	if(document.frmProductAttributesAddMod.lstProductAttributeLevel.value == 1){	
		document.frmProductCodes.txtProductLevel1.value = document.frmProductAttributesAddMod.txtProductAttribute.value;
		document.frmProductCodes.txtProductLevel1Desc.value = document.frmProductAttributesAddMod.txtProductAttrDescription.value;
	}else if(document.frmProductAttributesAddMod.lstProductAttributeLevel.value == 2){	
		document.frmProductCodes.txtProductLevel2.value = document.frmProductAttributesAddMod.txtProductAttribute.value;
		document.frmProductCodes.txtProductLevel2Desc.value = document.frmProductAttributesAddMod.txtProductAttrDescription.value;
	}else if(document.frmProductAttributesAddMod.lstProductAttributeLevel.value == 3){	
		document.frmProductCodes.txtProductLevel3.value = document.frmProductAttributesAddMod.txtProductAttribute.value;
		document.frmProductCodes.txtProductLevel3Desc.value = document.frmProductAttributesAddMod.txtProductAttrDescription.value;
	}else if(document.frmProductAttributesAddMod.lstProductAttributeLevel.value == 4){	
		document.frmProductCodes.txtProductLevel4.value = document.frmProductAttributesAddMod.txtProductAttribute.value;
		document.frmProductCodes.txtProductLevel4Desc.value = document.frmProductAttributesAddMod.txtProductAttrDescription.value;
	}else if(document.frmProductAttributesAddMod.lstProductAttributeLevel.value == 5){	
		document.frmProductCodes.txtProductLevel5.value = document.frmProductAttributesAddMod.txtProductAttribute.value;
		document.frmProductCodes.txtProductLevel5Desc.value = document.frmProductAttributesAddMod.txtProductAttrDescription.value;
	}else if(document.frmProductAttributesAddMod.lstProductAttributeLevel.value == 6){	
		document.frmProductCodes.txtProductAttribute1.value = document.frmProductAttributesAddMod.txtProductAttribute.value;
		document.frmProductCodes.txtProductAttribute1Desc.value = document.frmProductAttributesAddMod.txtProductAttrDescription.value;
	}else if(document.frmProductAttributesAddMod.lstProductAttributeLevel.value == 7){	
		document.frmProductCodes.txtProductAttribute2.value = document.frmProductAttributesAddMod.txtProductAttribute.value;
		document.frmProductCodes.txtProductAttribute2Desc.value = document.frmProductAttributesAddMod.txtProductAttrDescription.value;
	}else if(document.frmProductAttributesAddMod.lstProductAttributeLevel.value == 8){	
		document.frmProductCodes.txtProductAttribute3.value = document.frmProductAttributesAddMod.txtProductAttribute.value;
		document.frmProductCodes.txtProductAttribute3Desc.value = document.frmProductAttributesAddMod.txtProductAttrDescription.value;
	}else if(document.frmProductAttributesAddMod.lstProductAttributeLevel.value == 9){	
		document.frmProductCodes.txtProductAttribute4.value = document.frmProductAttributesAddMod.txtProductAttribute.value;
		document.frmProductCodes.txtProductAttribute4Desc.value = document.frmProductAttributesAddMod.txtProductAttrDescription.value;
	}else if(document.frmProductAttributesAddMod.lstProductAttributeLevel.value == 10){	
		document.frmProductCodes.txtProductAttribute5.value = document.frmProductAttributesAddMod.txtProductAttribute.value;
		document.frmProductCodes.txtProductAttribute5Desc.value = document.frmProductAttributesAddMod.txtProductAttrDescription.value;
	}else if(document.frmProductAttributesAddMod.lstProductAttributeLevel.value == 11){	
		document.frmProductCodes.txtProductAttribute6.value = document.frmProductAttributesAddMod.txtProductAttribute.value;
		document.frmProductCodes.txtProductAttribute6Desc.value = document.frmProductAttributesAddMod.txtProductAttrDescription.value;
	}else if(document.frmProductAttributesAddMod.lstProductAttributeLevel.value == 12){	
		document.frmProductCodes.txtProductAttribute7.value = document.frmProductAttributesAddMod.txtProductAttribute.value;
		document.frmProductCodes.txtProductAttribute7Desc.value = document.frmProductAttributesAddMod.txtProductAttrDescription.value;
	}else if(document.frmProductAttributesAddMod.lstProductAttributeLevel.value == 13){	
		document.frmProductCodes.txtProductAttribute8.value = document.frmProductAttributesAddMod.txtProductAttribute.value;
		document.frmProductCodes.txtProductAttribute8Desc.value = document.frmProductAttributesAddMod.txtProductAttrDescription.value;
	}else if(document.frmProductAttributesAddMod.lstProductAttributeLevel.value == 14){	
		document.frmProductCodes.txtProductAttribute9.value = document.frmProductAttributesAddMod.txtProductAttribute.value;
		document.frmProductCodes.txtProductAttribute9Desc.value = document.frmProductAttributesAddMod.txtProductAttrDescription.value;
	}else if(document.frmProductAttributesAddMod.lstProductAttributeLevel.value == 15){	
		document.frmProductCodes.txtProductAttribute10.value = document.frmProductAttributesAddMod.txtProductAttribute.value;
		document.frmProductCodes.txtProductAttribute10Desc.value = document.frmProductAttributesAddMod.txtProductAttrDescription.value;
	}else if(document.frmProductAttributesAddMod.lstProductAttributeLevel.value == 16){	
		document.frmProductCodes.txtProductSuperGroup.value = document.frmProductAttributesAddMod.txtProductAttribute.value;
		document.frmProductCodes.txtProductSuperGroupDesc.value = document.frmProductAttributesAddMod.txtProductAttrDescription.value;
	}
	
	document.getElementById('lightcontentSelection').style.display='none';
	document.getElementById('fadecontentSelection').style.display='none';
	$('#commonOverlay').remove();
	
}

function fnSave(){
	$("#txtCsrfPreventionSalt").prop("disabled",false);
	if(fnValidateLevels()){
		if(document.frmProductAttributesAddMod.txtProductAttribute.disabled == false){
			document.getElementById('txtNewRecord').value = true;
		}else{
			document.getElementById('txtNewRecord').value = false;
		}
	fnSubmitModifyRecord();
	}
}
function fnValidateLevels(){
	if(!stringHasValue(document.getElementById('txtProductAttribute').value)){
		showAlert("<message:message code='productAttribute' javaScriptEscape='true' />", "<message:message code='alertProductAttribute' javaScriptEscape='true' />", "error", 'txtProductAttribute');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtProductAttrShortDesc').value)){
		showAlert("<message:message code='shortDescription' javaScriptEscape='true' />", "<message:message code='alertShortDescription' javaScriptEscape='true' />", "error", 'txtProductAttrShortDesc');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtProductAttrDescription').value)){
		showAlert("<message:message code='description' javaScriptEscape='true' />", "<message:message code='alertProductAttributeLevelDescription' javaScriptEscape='true' />", "error", 'txtProductAttrDescription');
		return false;
	}
	if(document.getElementById('lstProductAttrType').value == "-1"){
		showAlert("<message:message code='attributeType' javaScriptEscape='true' />", "<message:message code='alertProductAttributeType' javaScriptEscape='true' />", "error", 'lstProductAttrType');
		return false;
	}
	return true;
}
function fnSubmitModifyRecord(){
	 document.frmProductAttributesAddMod.lstRecordIndicatorAdd.disabled = false;
	 document.frmProductAttributesAddMod.lstProductAttributeLevel.disabled = false;
	 document.frmProductAttributesAddMod.txtProductAttribute.disabled = false;
	  var mydata = $("#frmProductAttributesAddMod").serialize();
	  var act = "productAttributesModify.html";
	  
		 fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({
	            type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	            url: act,
	            data: mydata,
	   beforeSend: function (){
      	     showProgressBar();
   	 	},complete: function (){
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
	<div class="wowwindow-title"><th class="ui-state-default" nowrap><message:message code="productAttrributesAddModify" /></div>	
 </div>
 <div class="slidingDivSelection" style="display: block;width: 100%;height: 100%;overflow: none;border:none !important;padding-bottom:0px !important;">
<form method="POST" name="frmProductAttributesAddMod" id="frmProductAttributesAddMod" width="100%">
<input type="hidden" id="txtNewRecord" name="newRecord" value="<%=productAttributesVb.isNewRecord()%>"/>
<input type="hidden" name="csrfPreventionSalt" id="txtCsrfPreventionSalt" value="<c:out value='${csrfPreventionSalt}'/>"/>

<table width="100%" id="tableID" style="padding: 0 10px 10px;">
		<tr>
		<td nowrap><message:message code="recordIndicator" /></td>
		<td>
	       <select class='chosen-select'  name="recordIndicator" id="lstRecordIndicatorAdd" style="width:383px;" disabled="true">
	       <option value="-1"><message:message code="select" /></option>
				<% for (Ctr = 0; Ctr < recordIndicatorAC.size(); Ctr++){
				vObjNumTab = (NumSubTabVb) recordIndicatorAC.get(Ctr);
				if (productAttributesVb.getRecordIndicator()== vObjNumTab.getNumSubTab()){%>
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
				<select class='chosen-select'  name="productAttrStatus" id="lstProductAttrStatus" style="width:383px; " disabled="true">
				<% for (NumSubTabVb numSubTabVb : statusAC){
				if (productAttributesVb.getProductAttrStatus()== numSubTabVb.getNumSubTab()){%>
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
				<select class='chosen-select'  name="productAttributeLevel" id="lstProductAttributeLevel" style="width:383px;" disabled="true">
				<option value=""><message:message code="select" /></option>
				<% for (AlphaSubTabVb alphaSubTabVb : attributeLevelAC){
					if(productAttributeLevelsVb.getProductAttributeLevel().equalsIgnoreCase("16") || productAttributeLevelsVb.getProductAttributeLevel().equalsIgnoreCase("-1")){
						productAttributeLevelsVb.setProductAttributeLevel("15");
					}
					if (productAttributeLevelsVb.getProductAttributeLevel().equalsIgnoreCase(alphaSubTabVb.getAlphaSubTab())){%>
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
				<input class=" x-form-text x-form-field" type="text" readonly="readonly" autocomplete="off" name="productAttributeLevelDesc" style="width: 375px;"
				id="txtProductAttributeLevelDesc" value="<%=productAttributeLevelsVb.getProductAttributeLevelDesc()%>">
			</td>			
		</tr>
		<tr>
			<td colspan="2" id="tdID"><div id="hrcol"></div></td>
		</tr>
		<tr>
			<td nowrap id="tdID"><message:message code="attribute" />&nbsp;<font color="#FF0000">*</font>&nbsp;</td>
			<%if(productAttributesVb.getProductAttribute() == null || productAttributesVb.getProductAttribute() == ""  || strSeverity == "F"){%>
				<td id="tdID" nowrap>
					<input class=" x-form-text x-form-field" type="text" autocomplete="off" name="productAttribute" 
					style="width: 375px; text-transform: uppercase;" maxlength="7" id="txtProductAttribute" value="<%=productAttributesVb.getProductAttribute()%>"
					onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" onBlur="fnEnterAlphaNumber(event, this);">
				</td>
			<%}else{%>
				<td id="tdID" nowrap>
					<input class=" x-form-text x-form-field" type="text" autocomplete="off" name="productAttribute" disabled="true"
					style="width: 375px; text-transform: uppercase;" maxlength="7" id="txtProductAttribute" value="<%=productAttributesVb.getProductAttribute()%>"
					onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" onBlur="fnEnterAlphaNumber(event, this);">
				</td>
			<%}%>
		</tr>
		<tr>
			<td id="tdID" nowrap><message:message code="shortDescription" /></td>
			<td id="tdID" nowrap>
				<input class=" x-form-text x-form-field" type="text" maxlength="20" autocomplete="off" name="productAttrShortDesc" style="width: 375px;"
				id="txtProductAttrShortDesc" value="<%=productAttributesVb.getProductAttrShortDesc()%>">
			</td>			
		</tr>
		<tr>
			<td id="tdID" nowrap><message:message code="description" /></td>
			<td id="tdID" nowrap>
				<input class=" x-form-text x-form-field" type="text" maxlength="45" autocomplete="off" name="productAttrDescription" style="width: 375px;"
				id="txtProductAttrDescription" value="<%=productAttributesVb.getProductAttrDescription()%>">
			</td>			
		</tr>
		<tr>
			<td id="tdID" nowrap><message:message code="attributeType" /></td>
			<td id="tdID" nowrap>
				<select class='chosen-select'  name="productAttrType" id="lstProductAttrType" style="width:383px;">
				<option value="-1"><message:message code="select" /></option>
					<% for (NumSubTabVb numSubTabVb : attributeTypeAC){
					if (productAttributesVb.getProductAttrType()== numSubTabVb.getNumSubTab()){%>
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
			actionType = '<%=productAttributesVb.getPreviousActionType()%>';
			showAlert("<message:message code='error' javaScriptEscape='true' />", "<%=strResult%>", "error", '');
		</script>	
<%}else if("S".equalsIgnoreCase(strSeverity)){%>
	<script>
		showAlert("<message:message code='success' javaScriptEscape='true' />", "<%=strResult%>", '', '');
		var limit = document.frmProductAttributesAddMod.elements.length;
		for (i=0;i<limit;i++) {
			document.frmProductAttributesAddMod.elements[i].disabled = true;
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
</div>
<%}%>
</div>