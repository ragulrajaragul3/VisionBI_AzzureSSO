<%@page import="com.vision.util.ValidationUtil"%>
<%@page import="com.vision.vb.OucLevelVb"%>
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
<%@page import="com.vision.vb.OucAttributesVb"%>
<%@page import="com.vision.vb.OucCodesVb"%>
<%@page import="com.vision.vb.OucLevelsVb"%>
<%@page import="com.vision.vb.OucLevelVb"%>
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
	OucLevelsVb oucLevelsVb = null;
	ExceptionCode exceptionCode = null;
	ArrayList<NumSubTabVb> statusAC = null;
	ArrayList<AlphaSubTabVb> productAttrLevelAc = null;
	ArrayList<NumSubTabVb> attributeTypeAc = null;
	ArrayList recordIndicatorAC = null;
	ArrayList<ProductAttributeLevelsVb> attributeLevelsAC = null;
	ArrayList<OucAttributesVb> attributesAC = null;
	AlphaSubTabVb vObjAlphaTab = null;
	OucAttributesVb oucAttributesVb = null;
	OucLevelVb oucLevelVb = null;
	OucCodesVb oucCodesVb = null; 
	int queryPopupLength = -1;
	
	if(httpses.getAttribute("OucCodeLinkLevel")!=null){
		exceptionCode = (ExceptionCode)httpses.getAttribute("OucCodeLinkLevel");
		oucLevelsVb = (OucLevelsVb)exceptionCode.getOtherInfo();
		oucCodesVb = (OucCodesVb)exceptionCode.getRequest();
	}
	if(request.getAttribute("ExceptionCodeModLevel")!=null){
		exceptionCode = (ExceptionCode)request.getAttribute("ExceptionCodeModLevel");
		oucLevelsVb = (OucLevelsVb)exceptionCode.getRequest();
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
	if(oucCodesVb.getLevel() == 1){
		String currentLevel = oucLevelsVb.getOucLevel01Vb().getOucCurrentLevel();
		String nextLevel = oucLevelsVb.getOucLevel01Vb().getOucCurrentLevel();
	}else if(oucCodesVb.getLevel() == 2){
		String currentLevel = oucLevelsVb.getOucLevel02Vb().getOucCurrentLevel();
		String nextLevel = oucLevelsVb.getOucLevel02Vb().getOucCurrentLevel();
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
    
$( "#lightcontentReviewLabel" ).draggable({
	    containment: "body",
	    cursor: "move",
	    handle:".wowwindow-controlbar"
});

var ajx_req1;
function fnClose(){
	document.getElementById('lightcontentReviewLabel').style.display='none';
	document.getElementById('fadecontentReviewLabel').style.display='none';
	$('#commonOverlay').remove();
	$('#uniqueOverlay').remove();
}
function fnSave(level,level2){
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
function fnOucAttribute(txtOucAttribute, txtOucAttributeDesc, level ,title){
	var query = "SELECT OUC_ATTRIBUTE, OUC_ATT_DESCRIPTION FROM OUC_ATTRIBUTES WHERE OUC_ATT_STATUS = 0 AND OUC_ATTRIBUTE_LEVEL = "+level;
	var oucAttribute = document.getElementById(txtOucAttribute).value;	
	if(stringHasValue(oucAttribute)){
		query =  query+" AND OUC_ATTRIBUTE LIKE ___"+oucAttribute+"---! ";
	}
	query = query + " ORDER BY OUC_ATTRIBUTE";
	fnQueryString(txtOucAttribute, '', txtOucAttributeDesc, "<message:message code='oucAttribute'/>", "<message:message code='description'/>", '', title, query, 0);
	$('#lightcontentreview').css('z-index','9999');
	$('#lightcontentreview').css('left','40%');
	$('#lightcontentreview').css('top','10%');	
}
function fnSubmitModifyRecord(){
	  document.frmOucLevelsAddMod.txtCurrentLevel.disabled = false;
	  var mydata = $("#frmOucLevelsAddMod").serialize();
	  var act = "oucLevelModify.html";
	  
		 fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({
	            type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	            url: act,
	            data: mydata,
	    beforeSend: function (){
           		 showProgressBar();
        }, complete: function (){
	          	hideProgressBar();
	        	document.getElementById('lightcontentReviewLabel').style.display='block';
				document.getElementById('fadecontentReviewLabel').style.display='block';		
        },
	            success: function(response, textStatus, xhr) {
	               $('#lightcontentReviewLabel').html(response);
	            },
	            error: function(xhr, textStatus, errorThrown) {
	    	 		$('#lightcontentReviewLabel').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound" javaScriptEscape="true" /></p>');
	            }
	    });
}
function fnBlock1(){
    /* $('#lightcontentReviewLabel').append('<div id="uniqueOverlay"></div>'); */ 
}
</script>
<%if(!"Clear".equalsIgnoreCase(actionType)){ %>
<div class="wowwindow-controlbar">
	<div onclick="fnClose();" title="<message:message code="clickToClose"/>" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
	<span class="wowwindow-title"><message:message code="oucCodeLinkLevels" /></span>
</div>
<div class="slidingDivReviewLabel" style="display: block;background-color:#FFF;width:100%;border:none !important;padding:0px !important;">
<%}%>
<form method="POST" name="frmOucLevelsAddMod" id="frmOucLevelsAddMod" width="100%">
	<input type="hidden" name="level" value="<%=oucCodesVb.getLevel()%>" />
	<input type="hidden" id="txtNewRecord" name="newRecord" value="<%=oucLevelsVb.isNewRecord()%>"/>
	<table id="tableID" width="100%" cellspacing="0" cellpadding="0" border="0" padding-bottom="10px !important">
		<tr>
				<td nowrap><message:message code="level"/> <%=oucCodesVb.getLevel()%>&nbsp;<span style="color:red;">*</span>&nbsp;</td>
				<%if(!oucLevelsVb.isNewRecord()){%>
				<td style="width: 25%">
					<input id="txtCurrentLevel" disabled="true" class=" x-form-text x-form-field" type="text" name="oucCurrentLevel" maxlength="10" 
					onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" onblur="fnEnterAlphaNumber(event, this);fnClearLevel1()" 
					<%if(oucCodesVb.getLevel()==1){%>
					value="<%=oucLevelsVb.getOucLevel01Vb().getOucCurrentLevel()%>"
					<%}
					else if(oucCodesVb.getLevel()==2){%>
					value="<%=oucLevelsVb.getOucLevel02Vb().getOucCurrentLevel()%>"
					<%}
					else if(oucCodesVb.getLevel()==3){%>
					value="<%=oucLevelsVb.getOucLevel03Vb().getOucCurrentLevel()%>"
					<%}
					else if(oucCodesVb.getLevel()==4){%>
					value="<%=oucLevelsVb.getOucLevel04Vb().getOucCurrentLevel()%>"<%}%>
					autocomplete="off" style="width: 100px;text-transform: uppercase">
					<img id="imgPromptId1" class="magimg" src="resources/themes/images/nav_screen_23.png" onclick="fnBlock1();fnOucAttribute('txtCurrentLevel','txtCurrentLevelDesc','<%=oucCodesVb.getLevel()%>','<message:message code='oucLevels' /> <%=oucCodesVb.getLevel()%>')"/>
				</td>
			<%}else{ %>
				<td style="width: 25%">
					<input id="txtCurrentLevel" class=" x-form-text x-form-field" type="text" name="oucCurrentLevel"  maxlength="10" 
					onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" onblur="fnEnterAlphaNumber(event, this);fnClearLevel1()" 
					<%if(oucCodesVb.getLevel()==1){%>
					value="<%=oucLevelsVb.getOucLevel01Vb().getOucCurrentLevel()%>"
					<%}else if(oucCodesVb.getLevel()==2){%>
					value="<%=oucLevelsVb.getOucLevel02Vb().getOucCurrentLevel()%>"
					<%}
					else if(oucCodesVb.getLevel()==3){%>
					value="<%=oucLevelsVb.getOucLevel03Vb().getOucCurrentLevel()%>"
					<%}
					else if(oucCodesVb.getLevel()==4){%>
					value="<%=oucLevelsVb.getOucLevel04Vb().getOucCurrentLevel()%>"<%}%>
					autocomplete="off" style="width: 100px;text-transform: uppercase">
					<img id="imgPromptId1" class="magimg" src="resources/themes/images/nav_screen_23.png" onclick="fnBlock1();fnOucAttribute('txtCurrentLevel','txtCurrentLevelDesc','<%=oucCodesVb.getLevel()%>','<message:message code='oucLevels' /> <%=oucCodesVb.getLevel()%>')"/>
				</td>
				<%}%>
				<td>
					<input id="txtCurrentLevelDesc" class=" x-form-text x-form-field" type="text" readonly="readonly" 
					style="width: 350px" autocomplete="off" size="25" maxlength="45" name="oucCurrentLevelDesc"
					<%if(oucCodesVb.getLevel()==1){%>value="<%=oucLevelsVb.getOucLevel01Vb().getOucCurrentLevelDesc()%>"
					<%}else if(oucCodesVb.getLevel()==2){%>value="<%=oucLevelsVb.getOucLevel02Vb().getOucCurrentLevelDesc()%>"
					<%}else if(oucCodesVb.getLevel()==3){%>value="<%=oucLevelsVb.getOucLevel03Vb().getOucCurrentLevelDesc()%>"
					<%}else if(oucCodesVb.getLevel()==4){%>value="<%=oucLevelsVb.getOucLevel04Vb().getOucCurrentLevelDesc()%>"<%}%>>
				</td>
			</tr>
			<%int level2 = oucCodesVb.getLevel()+1; %>
			<tr>
				<td id="tdID" nowrap><message:message code="level"/> <%=level2%> </td>
				<td id="tdID" style="width: 25%">
					<input id="txtNextLevel" class=" x-form-text x-form-field" type="text" name="oucNextLevel" maxlength="10" 
					onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" onblur="fnEnterAlphaNumber(event, this);fnClearLevel2();"
					<%if(oucCodesVb.getLevel()==1){%>value="<%=oucLevelsVb.getOucLevel01Vb().getOucNextLevel()%>"
					<%}else if(oucCodesVb.getLevel()==2){%>value="<%=oucLevelsVb.getOucLevel02Vb().getOucNextLevel()%>"
					<%}else if(oucCodesVb.getLevel()==3){%>value="<%=oucLevelsVb.getOucLevel03Vb().getOucNextLevel()%>"
					<%}else if(oucCodesVb.getLevel()==4){%>value="<%=oucLevelsVb.getOucLevel04Vb().getOucNextLevel()%>"<%}%> 
					autocomplete="off" style="width: 100px;text-transform: uppercase">
					<img id="imgPromptId1" class="magimg" src="resources/themes/images/nav_screen_23.png" onclick="fnBlock1();fnOucAttribute('txtNextLevel','txtNextLevelDesc','<%=oucCodesVb.getLevel()+1%>','<message:message code='oucLevels' /> <%=level2%>')"/>
			    </td>
				<td id="tdID" nowrap>
					<input id="txtNextLevelDesc" class=" x-form-text x-form-field" type="text" readonly="readonly" 
					style="width: 350px" autocomplete="off" size="25" maxlength="45" name="oucNextLevelDesc"
					<%if(oucCodesVb.getLevel()==1){%>value="<%=oucLevelsVb.getOucLevel01Vb().getOucNextLevelDesc()%>"
					<%}else if(oucCodesVb.getLevel()==2){%>value="<%=oucLevelsVb.getOucLevel02Vb().getOucNextLevelDesc()%>"
					<%}else if(oucCodesVb.getLevel()==3){%>value="<%=oucLevelsVb.getOucLevel03Vb().getOucNextLevelDesc()%>"
					<%}else if(oucCodesVb.getLevel()==4){%>value="<%=oucLevelsVb.getOucLevel04Vb().getOucNextLevelDesc()%>"<%}%>>
				</td>
			</tr>
		<tr style="height: 10%"/>
	</table>
<% if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length() > 0){
	if("F".equalsIgnoreCase(strSeverity)){%>
		<script>
			actionType = '<%=oucLevelsVb.getPreviousActionType()%>';
			showAlert("<message:message code='error' javaScriptEscape='true' />", "<%=strResult%>", "error", '');
		</script>	
<%}else if("S".equalsIgnoreCase(strSeverity)){%>
	<script>
		showAlert("<message:message code='success' javaScriptEscape='true' />", "<%=strResult%>", '', '');
		var limit = document.frmOucLevelsAddMod.elements.length;
		for (i=0;i<limit;i++) {
			document.frmOucLevelsAddMod.elements[i].disabled = true;
		}			
	</script>
<%}}%>
<%if("Clear".equalsIgnoreCase(actionType) || "F".equalsIgnoreCase(strSeverity)){%>

<table id="btnSaveClose" border="0" width="35%" align="center">
  <tr>
    <td id="tdApproverec" width="70">
      <div align="center" id="imgSave" >
      	<a href="#" style="width: 35px" class="button save" id="buttonSave" title="<message:message code="save" />" onclick="fnSave('<%=oucCodesVb.getLevel()%>','<%=level2%>')"><message:message code="save" /></a>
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
<%}else{%>
<table id="btnOnlyClose" border="0" width="200" align="center">
  <tr>
    <td style="width:10%"></td>
    <td width="70" id="tdRejectrec" > 
      <div align="center" id="imgClose" >
       <a style="width: 30px" href="#" class="button reject" title="<message:message code="close" />"
       <%if(!oucLevelsVb.isNewRecord()){%> 
       	onclick="fnOuctLevels('txtOucLevel1','1','<message:message code='oucLevels'/>')"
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