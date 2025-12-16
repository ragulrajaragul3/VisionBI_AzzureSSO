<%@page import="com.vision.util.ValidationUtil"%>
<%@page import="com.vision.vb.AccountsVb"%>
<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@include file="taglib_includes.jsp" %>
<%@include file="MagnifierFunction.jsp"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
 <%@page import="com.vision.util.Constants"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.wb.MenuWb"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.vb.AllocationKeyIdsVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<script src="js/jquery-ui.js"></script>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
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
	ArrayList<AllocationKeyIdsVb> allocaitonKeyIdsAC = null;
	AllocationKeyIdsVb allocationKeyIdsVb = null;
	int queryPopupLength = -1;
	if(httpses.getAttribute("pageLoadValues")!=null){
		List list = (ArrayList)httpses.getAttribute("pageLoadValues");
		if (list != null && list.size()>0){
			statusAC = (ArrayList) list.get(0);
			recordIndicatorAC = (ArrayList) list.get(1);
		}		
	}
	if(request.getAttribute("childPageLoadValues")!=null){
		List list1 = (ArrayList)request.getAttribute("childPageLoadValues");
		if (list1 != null && list1.size()>0){
			allocaitonKeyIdsAC = (ArrayList)list1.get(0);
			if(allocaitonKeyIdsAC!=null && allocaitonKeyIdsAC.size()>0){
				allocationKeyIdsVb = allocaitonKeyIdsAC.get(0);
			}
			else{
				allocationKeyIdsVb = new AllocationKeyIdsVb();
				allocationKeyIdsVb = (AllocationKeyIdsVb)list1.get(2);
			}
			allocationKeyIdsVb.setPreviousActionType((String)list1.get(1));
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
		allocationKeyIdsVb  = (AllocationKeyIdsVb)exceptionCode.getOtherInfo();
		actionType = exceptionCode.getActionType();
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
var targetField1 = "<%=allocationKeyIdsVb.getPreviousActionType()%>";
function fnClose(){
	if(targetField1 != ""){
		document.getElementById(targetField1).value = document.getElementById('txtAddModKeyId').value;
	}
	document.getElementById('lightcontentSelection').style.display='none';
	document.getElementById('fadecontentSelection').style.display='none';
	$('#commonOverlay').remove();
}
function fnSave(){
	if(fnValidateLevels()){
		if($('#lstRecordIndicatorAk').val() == '-1'){
			document.getElementById('txtNewRecord').value = true;
			fnSubmitModifyRecord();
		}else{	
			fnSubmitModifyRecord();
		}
	}
}
function fnValidateLevels(){
	if(!stringHasValue(document.getElementById('txtAddModKeyId').value)){
		showAlert("<message:message code='keyId' javaScriptEscape='true' />", "<message:message code='alertKeyId' javaScriptEscape='true' />", "error", 'txtAddModKeyId');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtKeyDescription').value)){
		showAlert("<message:message code='description' javaScriptEscape='true' />", "<message:message code='alertDescription' javaScriptEscape='true' />", "error", 'txtKeyDescription');
		return false;
	}
	if(document.getElementById('lstKeyIdStatus').value == "-1"){
		document.getElementById('lstKeyIdStatus').value = "0";
	}	
	return true;
}
function fnSubmitModifyRecord(){
	 document.frmAllocationKeyIdsAddMod.lstRecordIndicatorAk.disabled = false;
	 document.frmAllocationKeyIdsAddMod.txtAddModKeyId.disabled = false;
	  var mydata = $("#frmAllocationKeyIdsAddMod").serialize();
	  var act = "addModifyAllocationKeyIds.html";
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
$(document).ready(function() {
if(stringHasValue( $('#txtAddModKeyId').val())){
	$('#txtAddModKeyId').attr('disabled','true');
}

}); 
</script>
<div class="wowwindow-controlbar">
	<div class="close" title="<message:message code="clickToClose"/>" style="cursor:pointer;margin-top:5px;" onClick="fnClose();"></div>
	<div class="wowwindow-title"><th class="ui-state-default" nowrap><message:message code="allocationKeyIds" /></div>	
 </div>
<div class="slidingDivSelection" style="display: block;height: 100%;width: 100% !important;position: 5px;overflow: auto;border:0px !important;padding-top:0px;">
  <form method="POST" name="frmAllocationKeyIdsAddMod" id="frmAllocationKeyIdsAddMod" width="100%">
	<input type="hidden" name="newRecord" id="txtNewRecord" value="<%= allocationKeyIdsVb.isNewRecord()%>"/>
	<input type="hidden" name="previousActionType" id="txtTragetField1" value="<%= allocationKeyIdsVb.getPreviousActionType()%>"/>
	<input type="hidden" name="verifierName" id="txtTragetField2" value="<%= allocationKeyIdsVb.getVerifierName()%>"/>
	  <table width="100%" id="tableID">
		<tr>
		<td nowrap><message:message code="recordIndicator" /></td>
		<td>
	       <select class="chosen-select" name="recordIndicator" id="lstRecordIndicatorAk" style="width:383px;" disabled="true">
	       <option selected value="-1"><message:message code="select" /></option>
				<% for (Ctr = 0; Ctr < recordIndicatorAC.size(); Ctr++){
				vObjNumTab = (NumSubTabVb) recordIndicatorAC.get(Ctr);
				if (allocationKeyIdsVb.getRecordIndicator()== vObjNumTab.getNumSubTab()){%>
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
				<select class="chosen-select" name="keyIdStatus" id="lstKeyIdStatus" style="width:383px;">
				<option value="-1"><message:message code="select" /></option>
				<% for (NumSubTabVb numSubTabVb : statusAC){
				if (allocationKeyIdsVb.getKeyIdStatus()== numSubTabVb.getNumSubTab()){%>
				<option Selected value = "<%=numSubTabVb.getNumSubTab()%>" >  <%=numSubTabVb.getDescription().trim()%></option>
				<%}else{%>
				<option value = "<%=numSubTabVb.getNumSubTab()%>" >  <%=numSubTabVb.getDescription().trim()%></option>
				<%}}%>
				</select>
		</td>
		</tr>
		<tr>
			<td nowrap id="tdID"><message:message code="keyId" />&nbsp;<font color="#FF0000">*</font>&nbsp;</td>
			<td id="tdID">
				<input class=" x-form-text x-form-field" type="text" autocomplete="off" name="keyId" 
				style="width: 375px; text-transform: uppercase;text-align: right" maxlength="12" id="txtAddModKeyId" value="<%=allocationKeyIdsVb.getKeyId()%>"
				onkeypress="return blockNonNumbers(this, event, false, false);" onBlur="fnEnterAlphaNumber(event, this);">
			</td>
		</tr>
		<tr>
			<td id="tdID"><message:message code="description" /></td>
			<td id="tdID">
				<input class=" x-form-text x-form-field" type="text" maxlength="45" autocomplete="off" name="keyDescription" style="width: 375px;"
				id="txtKeyDescription" value="<%=allocationKeyIdsVb.getKeyDescription()%>">
			</td>			
		</tr>
	</table>
	
<%if (actionType.equals("Clear") == true && ValidationUtil.isValid(allocationKeyIdsVb.getKeyId()) && allocationKeyIdsVb.getRecordIndicator()!=-1) {%>
	<div width="100%" id="divMakerVerifier1" style="height:100px !important;position:relative !important;">
		<div id="divMakerVerifierInner">
				<table border="0"  cellpadding="0" cellspacing="0"  id="makerTable1" width="98%">
					<tr style="background-color: #C9D8EB;">
						<td nowrap width="38.3%" style="padding-left:10px;padding-top:3px;padding-bottom:3px;">
							<b><message:message code="maker"/>&nbsp;&nbsp;&nbsp;:&nbsp;&nbsp;</b>
							<% if (allocationKeyIdsVb.getMaker() != 0){%> <%=allocationKeyIdsVb.getMaker()%> 
							<input type="hidden" name="htxtmainverifier" value="<%=allocationKeyIdsVb.getMaker()%>"/><%}%>					
						</td>
						<td nowrap width="38.3%" style="padding-top:3px;padding-bottom:3px;">
							<b><message:message code="name"/>&nbsp;:&nbsp;&nbsp;</b>
							<% if (allocationKeyIdsVb.getMaker() != 0){%> <%=allocationKeyIdsVb.getMakerName()%> <%}%>
							<input type="hidden" name="makerName" value="<%=allocationKeyIdsVb.getMakerName()%>"/>
						</td>
						<td nowrap style="float: right;padding-top:3px;padding-bottom:3px; padding-right: 10px;">
							<div style="width:190px;text-align: left;">
								<b><message:message code="dateCreated"/>&nbsp;&nbsp;:&nbsp;&nbsp;</b>
								<%=allocationKeyIdsVb.getDateCreation()%>
								<input type="hidden" name="dateCreation" value="<%=allocationKeyIdsVb.getDateCreation()%>"/>
							</div>
						</td>
					</tr>
			</table>
			<table border="0"  cellpadding="0" cellspacing="0"  id="makerTable1" width="98%">
					<tr style="background-color: #C9D8EB;">
					<td nowrap width="38.3%" style="padding-left:10px;padding-top:3px;padding-bottom:3px;">
						<b><message:message code="verifier" />&nbsp;:&nbsp;&nbsp;</b>
						<%if (allocationKeyIdsVb.getVerifier() != 0){%> <%=allocationKeyIdsVb.getVerifier()%> 
						<input type="hidden" name="htxtmainverifier" value="<%=allocationKeyIdsVb.getVerifier()%>"/><%}%>					
					</td>
					<td nowrap width="38.3%" style="padding-top:3px;padding-bottom:3px;">
						<b><message:message code="name" />&nbsp;:&nbsp;&nbsp;</b>
						<% if (allocationKeyIdsVb.getVerifier() != 0){%> <%=allocationKeyIdsVb.getVerifierName()%> <%}%>
						<input type="hidden" name="verifierName" value="<%=allocationKeyIdsVb.getVerifierName()%>"/>
					</td>
					<td nowrap style="float: right;padding-top:3px;padding-bottom:3px; padding-right: 10px;">
						<div style="width:190px;text-align: left;">
							<b><message:message code="dateModified" />&nbsp;:&nbsp;&nbsp;</b>
							<%=allocationKeyIdsVb.getDateLastModified()%>
							<input type="hidden" name="dateLastModified" value="<%=allocationKeyIdsVb.getDateLastModified()%>"/>
						</div>
					</td>
					</tr>
			</table>
		</div>
  </div>
<%}%>
<% if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length() > 0){
	if("F".equalsIgnoreCase(strSeverity)){%>
		<script>
			actionType = '<%=allocationKeyIdsVb.getPreviousActionType()%>';
			showAlert("<message:message code='error' javaScriptEscape='true' />", "<%=strResult%>", "error", '');
		</script>	
<%}else if("S".equalsIgnoreCase(strSeverity)){%>
	<script>
		showAlert("<message:message code='success' javaScriptEscape='true' />", "<%=strResult%>", '', '');
		var limit = document.frmAllocationKeyIdsAddMod.elements.length;
		for (i=0;i<limit;i++) {
			document.frmAllocationKeyIdsAddMod.elements[i].disabled = true;
		}			
	</script>
<%}}%>
<script>
	if(document.getElementById('txtAddModKeyId').value != "" && <%=strSeverity == "S"%>)
		document.frmAllocationKeyIdsAddMod.txtAddModKeyId.disabled = true;
		
</script>
</form>
</div>
<div style="background-color:#e3f1f8;">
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
       <a href="#" style="width:35px" class="button reject" title="<message:message code="close" />" onclick="fnClose()"><message:message code="close" /></a>
      </div>
    </td>
</tr>
</table>
<%}%>
</div>