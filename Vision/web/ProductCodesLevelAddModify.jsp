<%@page import="com.vision.util.ValidationUtil"%>
<%@page import="com.vision.vb.ProductLevelVb"%>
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
<%@page import="com.vision.vb.ProductCodesVb"%>
<%@page import="com.vision.vb.ProductLevelsVb"%>
<%@page import="com.vision.vb.ProductLevelVb"%>
<%@include file="StringUtils.jsp"%>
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
	ProductLevelsVb productLevelsVb = null;
	ExceptionCode exceptionCode = null;
	ArrayList<NumSubTabVb> statusAC = null;
	ArrayList<AlphaSubTabVb> productAttrLevelAc = null;
	ArrayList<NumSubTabVb> attributeTypeAc = null;
	ArrayList recordIndicatorAC = null;
	ArrayList<ProductAttributeLevelsVb> attributeLevelsAC = null;
	ArrayList<ProductAttributesVb> attributesAC = null;
	AlphaSubTabVb vObjAlphaTab = null;
	ProductAttributesVb productAttributesVb = null;
	ProductLevelVb productLevelVb = null;
	ProductCodesVb productCodesVb = null; 
	int queryPopupLength = -1;
	
	if(httpses.getAttribute("ProductCodeLinkLevel")!=null){
		exceptionCode = (ExceptionCode)httpses.getAttribute("ProductCodeLinkLevel");
		productLevelsVb = (ProductLevelsVb)exceptionCode.getOtherInfo();
		productCodesVb = (ProductCodesVb)exceptionCode.getRequest();
	}
	if(request.getAttribute("ExceptionCodeModLevel")!=null){
		exceptionCode = (ExceptionCode)request.getAttribute("ExceptionCodeModLevel");
		productLevelsVb = (ProductLevelsVb)exceptionCode.getRequest();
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
		actionType = exceptionCode.getActionType();
	}
	if(productCodesVb.getLevel() == 1){
		String currentLevel = productLevelsVb.getProductLevel01Vb().getProductCurrentLevel();
		String nextLevel = productLevelsVb.getProductLevel01Vb().getProductCurrentLevel();
	}else if(productCodesVb.getLevel() == 2){
		String currentLevel = productLevelsVb.getProductLevel02Vb().getProductCurrentLevel();
		String nextLevel = productLevelsVb.getProductLevel02Vb().getProductCurrentLevel();
	}
%>
<script>
actionType = '<%=actionType%>';
isDbpScreen = false;
window.history.forward(-1);
var w=$('#center').parent().width();
var aw=(w-570)/2;
$('.white_overlaycontentreviewLevel').css('left',aw);
$('.white_overlaycontentreviewLevel').css('right',aw);
$('.white_overlaycontentreviewLevel').css('top','');
$('.white_overlaycontentreviewLevel').removeClass("top");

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
$( "#lightcontentreviewLevel" ).draggable({
	    containment: "body",
	    cursor: "move",
	    handle:".wowwindow-controlbar"
});


var ajx_req1;

function fnClose(){
	$("#txtCsrfPreventionSalt").prop("disabled",false);
	document.getElementById('lightcontentreviewLevel').style.display='none';
	document.getElementById('fadecontentreviewLevel').style.display='none';
	$('#commonOverlay').remove();
	$('#uniqueOverlay').remove();
}
function fnSave(level,level2){
	$("#txtCsrfPreventionSalt").prop("disabled",false);
	if(fnValidateLevels(level,level2)){
		fnSubmitModifyRecord();
	}
}
function fnValidateLevels(level,level2){
	if(!stringHasValue(document.getElementById('txtCurrentLevel').value)){
		showAlert("<message:message code='level' javaScriptEscape='true' /> "+level+"", "<message:message code='alertPleaseEnterValueForLevel' javaScriptEscape='true' /> "+level+"", "error", 'txtCurrentLevel');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtNextLevel').value)){
		showAlert("<message:message code='level' javaScriptEscape='true' /> "+level2+"", "<message:message code='alertPleaseEnterValueForLevel' javaScriptEscape='true' /> "+level2+"", "error", 'txtNextLevel');
		return false;
	}
	return true;
}
function fnClearLevel2(){
	if(!stringHasValue(document.getElementById('txtNextLevel').value)){
		document.getElementById('txtNextLevelDesc').value = ""
	}	
}

function fnClearLevel1(){
	if(!stringHasValue(document.getElementById('txtCurrentLevel').value) && document.getElementById('txtNextLevel').disabled == false){
		document.getElementById('txtCurrentLevelDesc').value = ""
	}	
}
function fnProductAttribute(txtProductAttribute, txtProductAttributeDesc, level ,title){
	var query = "SELECT Product_ATTRIBUTE, PRODUCT_ATTR_DESCRIPTION FROM PRODUCT_ATTRIBUTES WHERE PRODUCT_ATTR_STATUS = 0 AND PRODUCT_ATTRIBUTE_LEVEL = "+level;
	var productAttribute = document.getElementById(txtProductAttribute).value;
	if(stringHasValue(productAttribute)){
		query =  query+" AND Product_ATTRIBUTE LIKE ___"+productAttribute+"---! ";
	}
	query = query + " ORDER BY Product_ATTRIBUTE";
	fnQueryString(txtProductAttribute, '', txtProductAttributeDesc, "<message:message code='productAttribute'/>", "<message:message code='description'/>", '', title, query, 0);
	$('#lightcontentreview').css('z-index','9999');
	$('#lightcontentreview').css('left','40%');
	$('#lightcontentreview').css('top','10%');	
}
function fnSubmitModifyRecord(){
	  document.frmProductLevelsAddMod.txtCurrentLevel.disabled = false;
	  var mydata = $("#frmProductLevelsAddMod").serialize();
	  var act = "productLevelModify.html";
	  
		 fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({
	            type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	            url: act,
	            data: mydata,
	            beforeSend: function (){
      	     	showProgressBar();
   	 		},complete: function (){
	          	hideProgressBar();
	          	document.getElementById('lightcontentreviewLevel').style.display='block';
	 	        document.getElementById('fadecontentreviewLevel').style.display='block';
   	   		 },
	            success: function(response, textStatus, xhr) {
	               $('#lightcontentreviewLevel').html(response);
	            },
	            error: function(xhr, textStatus, errorThrown) {
	    	 		$('#lightcontentreviewLevel').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound" javaScriptEscape="true" /></p>');
	            }
	    });
}
function fnBlock1(){
    /* $('#lightcontentreviewLevel').append('<div id="uniqueOverlay"></div>'); */ 
}
</script>
<%if(!"Clear".equalsIgnoreCase(actionType)){ %>
<div class="wowwindow-controlbar">
	<div onclick="fnClose();" title="<message:message code="clickToClose"/>" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
	<span class="wowwindow-title"><message:message code="productCodesLinkLevel" /></span>
</div>
<div class="slidingDivreviewLevel" style="display: block;width: 100%;overflow: none;border:none !important;padding:0px !important;">
<%}%>
<form method="POST" name="frmProductLevelsAddMod" id="frmProductLevelsAddMod" width="100%">
	<input type="hidden" name="level" value="<%=productCodesVb.getLevel()%>" />
	<input type="hidden" name="csrfPreventionSalt" id="txtCsrfPreventionSalt" value="<c:out value='${csrfPreventionSalt}'/>"/>
	<input type="hidden" id="txtNewRecord" name="newRecord" value="<%=productLevelsVb.isNewRecord()%>"/>
	<table id="tableID" width="100%" cellspacing="0" cellpadding="0" border="0" padding-bottom="10px !important">
		<tr>
				<td nowrap><message:message code="level"/> <%=productCodesVb.getLevel()%>&nbsp;<span style="color:red;">*</span>&nbsp;</td>
				<%if(!productLevelsVb.isNewRecord()){%>
				<td>
					&nbsp;<input id="txtCurrentLevel" disabled="true" class=" x-form-text x-form-field" type="text" name="productCurrentLevel" maxlength="8" 
					onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" onblur="fnEnterAlphaNumber(event, this);fnClearLevel1()" 
					<%if(productCodesVb.getLevel()==1){%>value="<%=productLevelsVb.getProductLevel01Vb().getProductCurrentLevel()%>"
					<%}else if(productCodesVb.getLevel()==2){%>value="<%=productLevelsVb.getProductLevel02Vb().getProductCurrentLevel()%>"
					<%}else if(productCodesVb.getLevel()==3){%>value="<%=productLevelsVb.getProductLevel03Vb().getProductCurrentLevel()%>"
					<%}else if(productCodesVb.getLevel()==4){%>value="<%=productLevelsVb.getProductLevel04Vb().getProductCurrentLevel()%>"<%}%>
					autocomplete="off" style="width: 100px;text-transform: uppercase">&nbsp;
					<img id="imgPromptId1" class="magimg" src="resources/themes/images/nav_screen_23.png" onclick="fnBlock1();fnProductAttribute('txtCurrentLevel','txtCurrentLevelDesc','<%=productCodesVb.getLevel()%>','<message:message code='productLevel' /> <%=productCodesVb.getLevel()%>')"/>
				</td>
			<%}else{ %>
				<td nowrap>
					&nbsp;<input id="txtCurrentLevel" class=" x-form-text x-form-field" type="text" name="productCurrentLevel"  maxlength="8" 
					onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" onblur="fnEnterAlphaNumber(event, this);fnClearLevel1()" 
					<%if(productCodesVb.getLevel()==1){%>value="<%=productLevelsVb.getProductLevel01Vb().getProductCurrentLevel()%>"
					<%}else if(productCodesVb.getLevel()==2){%>value="<%=productLevelsVb.getProductLevel02Vb().getProductCurrentLevel()%>"
					<%}else if(productCodesVb.getLevel()==3){%>value="<%=productLevelsVb.getProductLevel03Vb().getProductCurrentLevel()%>"
					<%}else if(productCodesVb.getLevel()==4){%>value="<%=productLevelsVb.getProductLevel04Vb().getProductCurrentLevel()%>"<%}%>
					autocomplete="off" style="width: 100px;text-transform: uppercase">&nbsp;
					<img id="imgPromptId1" class="magimg" src="resources/themes/images/nav_screen_23.png" onclick="fnBlock1();fnProductAttribute('txtCurrentLevel','txtCurrentLevelDesc','<%=productCodesVb.getLevel()%>','<message:message code='productLevel' /> <%=productCodesVb.getLevel()%>')"/>
				</td>
				<%}%>
				<td nowrap>
					&nbsp;<input id="txtCurrentLevelDesc" class=" x-form-text x-form-field" type="text" readonly="readonly" 
					style="width: 350px" autocomplete="off" size="25" maxlength="45" name="productCurrentLevelDesc"
					<%if(productCodesVb.getLevel()==1){%>value="<%=productLevelsVb.getProductLevel01Vb().getProductCurrentLevelDesc()%>"
					<%}else if(productCodesVb.getLevel()==2){%>value="<%=productLevelsVb.getProductLevel02Vb().getProductCurrentLevelDesc()%>"
					<%}else if(productCodesVb.getLevel()==3){%>value="<%=productLevelsVb.getProductLevel03Vb().getProductCurrentLevelDesc()%>"
					<%}else if(productCodesVb.getLevel()==4){%>value="<%=productLevelsVb.getProductLevel04Vb().getProductCurrentLevelDesc()%>"<%}%>>
				</td>
			</tr>
			<%int level2 = productCodesVb.getLevel()+1; %>
			<tr>
				<td id="tdID" nowrap><message:message code="level"/> <%=level2%> </td>
				<td id="tdID" nowrap>
					&nbsp;<input id="txtNextLevel" class=" x-form-text x-form-field" type="text" name="productNextLevel" maxlength="8" 
					onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" onblur="fnEnterAlphaNumber(event, this);fnClearLevel2();"
					<%if(productCodesVb.getLevel()==1){%>value="<%=productLevelsVb.getProductLevel01Vb().getProductNextLevel()%>"
					<%}else if(productCodesVb.getLevel()==2){%>value="<%=productLevelsVb.getProductLevel02Vb().getProductNextLevel()%>"
					<%}else if(productCodesVb.getLevel()==3){%>value="<%=productLevelsVb.getProductLevel03Vb().getProductNextLevel()%>"
					<%}else if(productCodesVb.getLevel()==4){%>value="<%=productLevelsVb.getProductLevel04Vb().getProductNextLevel()%>"<%}%> 
					autocomplete="off" style="width: 100px;text-transform: uppercase">&nbsp;
					<img id="imgPromptId1" class="magimg" src="resources/themes/images/nav_screen_23.png" onclick="fnBlock1();fnProductAttribute('txtNextLevel','txtNextLevelDesc','<%=productCodesVb.getLevel()+1%>','<message:message code='productLevel' /> <%=productCodesVb.getLevel()+1%>')"/>
			    </td>
				<td id="tdID" nowrap>
					&nbsp;<input id="txtNextLevelDesc" class=" x-form-text x-form-field" type="text" readonly="readonly" 
					style="width: 350px" autocomplete="off" size="25" maxlength="45" name="productNextLevelDesc"
					<%if(productCodesVb.getLevel()==1){%>value="<%=productLevelsVb.getProductLevel01Vb().getProductNextLevelDesc()%>"
					<%}else if(productCodesVb.getLevel()==2){%>value="<%=productLevelsVb.getProductLevel02Vb().getProductNextLevelDesc()%>"
					<%}else if(productCodesVb.getLevel()==3){%>value="<%=productLevelsVb.getProductLevel03Vb().getProductNextLevelDesc()%>"
					<%}else if(productCodesVb.getLevel()==4){%>value="<%=productLevelsVb.getProductLevel04Vb().getProductNextLevelDesc()%>"<%}%>>
				</td>
			</tr>
		<tr style="height: 10%"/>
	</table>
<% if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length() > 0){
	if("F".equalsIgnoreCase(strSeverity)){%>
		<script>
			actionType = '<%=productLevelsVb.getPreviousActionType()%>';
			showAlert("<message:message code='error' javaScriptEscape='true' />", "<%=strResult%>", "error", '');
		</script>	
<%}else if("S".equalsIgnoreCase(strSeverity)){%>
	<script>
		showAlert("<message:message code='success' javaScriptEscape='true' />", "<%=strResult%>", '', '');
		var limit = document.frmProductLevelsAddMod.elements.length;
		for (i=0;i<limit;i++) {
			document.frmProductLevelsAddMod.elements[i].disabled = true;
		}			
	</script>
<%}}%>

<%if("Clear".equalsIgnoreCase(actionType) || "F".equalsIgnoreCase(strSeverity)){%>
<table id="btnSaveClose" border="0" width="35%" align="center">
  <tr>
    <td id="tdApproverec" width="70">
      <div align="center" id="imgSave" >
      	<a href="#" style="width: 35px" class="button save" id="buttonSave" title="<message:message code="save" />" onclick="fnSave('<%=productCodesVb.getLevel()%>','<%=level2%>')"><message:message code="save" /></a>
      </div>
    </td>
    <td style="width:10%"></td>
    <td width="70" id="tdRejectrec" > 
      <div align="center" id="imgClose" >
      <a href="#" style="width: 35px" class="button reject" title="<message:message code="close" />" onclick="fnClose()"><message:message code="close" /></a>
      </div>
    </td>
</tr>
</table>
<%}else {%>
<table id="btnOnlyClose" border="0" width="200" align="center">
  <tr>
    <td style="width:10%"></td>
    <td width="70" id="tdRejectrec" > 
      <div align="center" id="imgClose" >
       <a style="width: 30px" href="#" class="button reject" title="<message:message code="close" />"
       <%if(!productLevelsVb.isNewRecord()){%> 
       	onclick="fnProductLevels('txtProductLevel1','1','<message:message code='productLevels'/>')"
       	<%}else{%>
       		onclick="fnClose()"
       	<%} %>	
       	><message:message code="close" /></a>
      </div>
    </td>
</tr>
</table>
<%}%>
</form>
</div>