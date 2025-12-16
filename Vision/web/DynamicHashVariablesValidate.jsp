<%@page import="com.crystaldecisions.reports.common.StringUtil"%>
<%@include file="taglib_includes.jsp" %>
<%@include file="MagnifierFunction.jsp"%> 
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
 <%@page import="com.vision.util.Constants"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.vb.VisionDynamicHashVariablesVb"%>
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
	ExceptionCode exceptionCode = null;
	VisionDynamicHashVariablesVb visionDynamicHashVariablesVb = null;
	int queryPopupLength = -1;
  	ArrayList arrListMain  = null;
  	int intRecCount        = 0;
	VisionDynamicHashVariablesVb vObjMain = null;
	
	if(request.getAttribute("childqueryPop") != null){
		arrListMain = (ArrayList)request.getAttribute("childqueryPop");
		intRecCount = arrListMain.size();
		vObjMain = (VisionDynamicHashVariablesVb)arrListMain.get(0);
 	}
 	
	 if(request.getAttribute("ExceptionCode")!=null){
		exceptionCode = (ExceptionCode)request.getAttribute("ExceptionCode");
		visionDynamicHashVariablesVb = (VisionDynamicHashVariablesVb)exceptionCode.getRequest();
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
	document.getElementById('lightcontentSelection').style.display='none';
	document.getElementById('fadecontentSelection').style.display='none';
	$('#commonOverlay').remove();
}

function fnSave(){
	if(fnValidateLevels()){
		fnSubmitModifyRecord();
	}
}
function fnValidateLevels(){
	 if(!stringHasValue(document.getElementById('txtDatabaseType').value)){
		showAlert("<message:message code='databaseType' javaScriptEscape='true' />", "<message:message code='alertDatabaseType' javaScriptEscape='true' />", "error", 'txtDatabaseType');
		return false;
	}
	return true;
}
function isValidDatabaseIP(e,vfield){
	var key;
	var keychar;
	if (window.event)
		key = window.event.keyCode;
	else if (e)
		key = e.which;
	else
		return true;
	keychar = String.fromCharCode(key);
	keychar = keychar.toUpperCase();
	if ((key==null) || (key==0) || (key==8) || 
		(key==9) || (key==27) )
		return true;
	else if ((("0123456789.").indexOf(keychar) > -1))
		return true;
	else
		return false;
}
function isValidFreeTest(e,vfield){
	 try{
  if (window.event) {
   var charCode = e.keyCode;
  }else if (e) {
   var charCode = e.which;
  }else { return true; }
  if ((charCode > 32 && charCode < 58) || (charCode == 95) || (charCode > 64 && charCode < 91) || (charCode > 96 && charCode < 123)){
   var start = vfield.selectionStart,
   end = vfield.selectionEnd;
   / vfield.value = vfield.value.toUpperCase() /
   vfield.setSelectionRange(start, end);
   return true;
  }else{
   return false;
  }
 }catch(err){
  alert(err.Description);
 }
}
function fnSubmitModifyRecord(){
	var DatabaseType="";
	var DatabaseIp="";
	var DBPort="";
	var VariableName=""; 
	var Sid="";
	var User="";
	var Password="";
	var Schema="";
	var DBLink="";
	var suffix=  "";
	var prefix=  "";
	var dbInstance=  "";
	var dbName=  "";
	var serverIP=  "";
	var serverHostName=  "";
	var serverUser=  "";
	var serverPwd=  "";
	var serverPort=  "";
	
	if(stringHasValue(document.getElementById('txtDatabaseType').value)){
		 DatabaseType=document.getElementById('txtDatabaseType').value;
	}
	/* if(stringHasValue(document.getElementById('txtDatabaseIp').value)){
		 DatabaseIp=document.getElementById('txtDatabaseIp').value;
	} */
	if(stringHasValue(document.getElementById('txtServiceName').value)){
		VariableName=document.getElementById('txtServiceName').value;
	}
	if(stringHasValue(document.getElementById('txtSid').value)){
		Sid=document.getElementById('txtSid').value;
	}
	if(stringHasValue(document.getElementById('txtUser').value)){
		User=document.getElementById('txtUser').value;
	}
	if(stringHasValue(document.getElementById('txtPassword').value)){
		Password=document.getElementById('txtPassword').value;
	}
	if(stringHasValue(document.getElementById('txtSchema').value)){
		Schema=document.getElementById('txtSchema').value;
	}
	if(stringHasValue(document.getElementById('txtDBLink').value)){
		DBLink=document.getElementById('txtDBLink').value;
	}
	if(stringHasValue(document.getElementById('txtDBPort').value)){
		 DBPort=document.getElementById('txtDBPort').value;
	}
	if(stringHasValue(document.getElementById('txtSuffix').value)){
		 suffix=document.getElementById('txtSuffix').value;
	}
	if(stringHasValue(document.getElementById('txtPrefix').value)){
		 prefix=document.getElementById('txtPrefix').value;
	}
	if(stringHasValue(document.getElementById('txtDbInstance').value)){
		 dbInstance=document.getElementById('txtDbInstance').value;
	}
	if(stringHasValue(document.getElementById('txtDbName').value)){
		 dbName=document.getElementById('txtDbName').value;
	}
	if(stringHasValue(document.getElementById('txtServerIP').value)){
		 serverIP=document.getElementById('txtServerIP').value;
	}
	if(stringHasValue(document.getElementById('txtServerHostName').value)){
		 serverHostName=document.getElementById('txtServerHostName').value;
	}
	if(stringHasValue(document.getElementById('txtServerUser').value)){
		 serverUser=document.getElementById('txtServerUser').value;
	}
	if(stringHasValue(document.getElementById('txtServerPwd').value)){
		 serverPwd=document.getElementById('txtServerPwd').value;
	}
	if(stringHasValue(document.getElementById('txtServerPort').value)){
		 serverPort=document.getElementById('txtServerPort').value;
	}
	var variableScript="{DATABASE_TYPE:#CONSTANT$@!"+DatabaseType+"#} {SERVICE_NAME:#CONSTANT$@!"+VariableName+"#} {SID:#CONSTANT$@!"+Sid+"#} {USER:#CONSTANT$@!"+User+"#} {PWD:#CONSTANT$@!"+Password+"#} {DB_SCHEMA:#CONSTANT$@!"+Schema+"#} "+
	"{DB_LINK:#CONSTANT$@!"+DBLink+"#} {DB_PORT:#CONSTANT$@!"+DBPort+"#} {SUFFIX:#CONSTANT$@!"+suffix+"#} {PREFIX:#CONSTANT$@!"+prefix+"#} {DB_INSTANCE:#CONSTANT$@!"+dbInstance+"#} {DB_NAME:#CONSTANT$@!"+dbName+"#} {SERVER_IP:#CONSTANT$@!"+serverIP+"#} {SERVER_HOSTNAME:#CONSTANT$@!"+serverHostName+"#}"+
	" {SERVER_USER:#CONSTANT$@!"+serverUser+"#} {SERVER_PWD:#CONSTANT$@!"+serverPwd+"#} {SERVER_PORT:#CONSTANT$@!"+serverPort+"#}"
	document.getElementById('txtVariableScript').value=variableScript;
	fnClose();
}
$(document).ready(function() {
   if(stringHasValue('<%=vObjMain.getDatabaseType()%>')){
    document.getElementById('txtDatabaseType').value='<%=vObjMain.getDatabaseType()%>';
   }
});
</script>
<div class="wowwindow-controlbar">
	<div class="close" title="<message:message code="clickToClose"/>" style="cursor:pointer;margin-top:5px;" onClick="fnClose();"></div>
	<div class="wowwindow-title"><th class="ui-state-default" nowrap><message:message code="dynamichashvariablevaliade" /></div>	
 </div>
<div class="slidingDivSelection" style="display: block;width: 100%;height: 400px!important;overflow: auto!important;border:none !important;padding:0px !important;">
<form method="POST" name="frmDynamicHashVariablesValidate" id="frmDynamicHashVariablesValidate" width="100%">
     <input type="hidden" name="variableScript" id="txtVariableScript" value="<%=vObjMain.getVariableScript()%>"/>
     <table width="100%" id="tableID" style="overflow: auto!important; padding-bottom :10px; padding-left :10px; padding-top :10px; padding-right :10px;">
	 <tr>
		  <td colspan="4"><label style="font-size:12px;padding-bottom: 8px;color: #29ABE1 !important">Database Details</label></td>
	 </tr>
	  <tr>
			<td id="tdID" nowrap><message:message code="databaseType"/></td>
			<td id="tdID">
					<select class='chosen-select'  data-value="<%=vObjMain.getDatabaseType()!=null?vObjMain.getDatabaseType():""%>"  name="databaseType" id="txtDatabaseType" style="width:225px;" >
						<option value="-1"><message:message code="select" /> </option>
						<option value="ORACLE">ORACLE</option>
						<option value="MYSQL">MYSQL</option>
						<option value="MSSQL">MSSQL</option>
					</select>
				</td>
		</tr>
      <tr>
			<td id="tdID" nowrap><message:message code="databaseIp"/></td>
			<td id="tdID">
				<input class=" x-form-text x-form-field" type="text"  name="databaseIp" style="width: 219px;"
				maxlength="100" id="txtDatabaseIp" value="<%=vObjMain.getDatabaseIp()!=null?vObjMain.getDatabaseIp():""%>"  
				onkeyup="return isValidDatabaseIP(event,this);" onkeypress="return isValidDatabaseIP(event,this)"/>
			</td>
		</tr> 
       <tr>
			<td id="tdID" nowrap><message:message code="serviceName"/></td>
			<td id="tdID">
				<input class=" x-form-text x-form-field" type="text"  name="serviceName" style="width: 219px;"
				maxlength="100" id="txtServiceName" value="<%=vObjMain.getServiceName()!=null?vObjMain.getServiceName():""%>"
				onkeyup="return isValidFreeTest(event,this);" onkeypress="return isValidFreeTest(event,this)"/>
			</td>
		</tr>
      <tr>
			<td id="tdID" nowrap><message:message code="sid"/></td>
			<td id="tdID">
				<input class=" x-form-text x-form-field" type="text"  name="sid" style="width: 219px;"
				maxlength="100" id="txtSid" value="<%=vObjMain.getSid()!=null?vObjMain.getSid():""%>"
				onkeyup="return isValidFreeTest(event,this);" onkeypress="return isValidFreeTest(event,this)"/>

			</td>
		</tr>
		<tr>
			<td id="tdID" nowrap><message:message code="user"/></td>
			<td id="tdID">
				<input class=" x-form-text x-form-field" type="text"  name="user" style="width: 219px;"
				maxlength="100" id="txtUser" value="<%=vObjMain.getUser()!=null?vObjMain.getUser():""%>" 
				onkeyup="return isValidFreeTest(event,this);" onkeypress="return isValidFreeTest(event,this)"/>
				
			</td>
		</tr>
		<tr>
			<td id="tdID" nowrap><message:message code="pwd"/></td>
			<td id="tdID">
				<input class=" x-form-text x-form-field" type="text"  name="pwd" style="width: 219px;"
				maxlength="100" id="txtPassword" value="<%=vObjMain.getPwd()!=null?vObjMain.getPwd():""%>" 
                onkeyup="return isValidFreeTest(event,this);" onkeypress="return isValidFreeTest(event,this)"/>
			</td>
		</tr>
		<tr>
			<td id="tdID" nowrap><message:message code="schema"/></td>
			<td id="tdID">
				<input class=" x-form-text x-form-field" type="text"  name="schema" style="width: 219px;"
				maxlength="100" id="txtSchema" value="<%=vObjMain.getSchema()!=null?vObjMain.getSchema():""%>" 
				onkeyup="return isValidFreeTest(event,this);" onkeypress="return isValidFreeTest(event,this)"/>
			</td>
		</tr>
		<tr>
			<td id="tdID" nowrap><message:message code="dbLink"/></td>
			<td id="tdID">          
				<input class=" x-form-text x-form-field" type="text"  name="dbLink" style="width: 219px;"
				maxlength="100" id="txtDBLink" value="<%=vObjMain.getDbLink()!=null?vObjMain.getDbLink():""%>" 
				onkeyup="return isValidFreeTest(event,this);" onkeypress="return isValidFreeTest(event,this)"/>
			</td>
		</tr>
		<tr>
			<td id="tdID" nowrap><message:message code="dbPort"/></td>
			<td id="tdID">
				<input class=" x-form-text x-form-field" type="text"  name="dbPort" style="width: 219px;"
				maxlength="100" id="txtDBPort" value="<%=vObjMain.getDbPort()!=null?vObjMain.getDbPort():""%>"onkeypress="return blockNonNumbers(this, event, false, false);"
				 onKeyUp="blockNonNumbers(this, event, false, false);"/>
			</td>
		</tr>
			<tr>
			<td id="tdID" nowrap><message:message code="dbInstance"/></td>
			<td id="tdID">          
				<input class=" x-form-text x-form-field" type="text"  name="dbInstance" style="width: 219px;"
				maxlength="100" id="txtDbInstance" value="<%=vObjMain.getDbInstance()!=null?vObjMain.getDbInstance():""%>" 
              onkeyup="return isValidFreeTest(event,this);" onkeypress="return isValidFreeTest(event,this)"/>
			</td>
		</tr>
		<tr>
			<td id="tdID" nowrap><message:message code="dbName"/></td>
			<td id="tdID">          
				<input class=" x-form-text x-form-field" type="text"  name="dbName" style="width: 219px;"
				maxlength="100" id="txtDbName" value="<%=vObjMain.getDbName()!=null?vObjMain.getDbName():""%>"
                onkeyup="return isValidFreeTest(event,this);" onkeypress="return isValidFreeTest(event,this)"/>
			</td>
		</tr>
		<tr>
			<td id="tdID" nowrap><message:message code="suffix"/></td>
			<td id="tdID">            
				<input class=" x-form-text x-form-field" type="text"  name="suffix" style="width: 219px;"
				maxlength="100" id="txtSuffix" value="<%=vObjMain.getSuffix()!=null?vObjMain.getSuffix():""%>" 
                onkeyup="return isValidFreeTest(event,this);" onkeypress="return isValidFreeTest(event,this)"/>
			</td>
		</tr>
			
		<tr>
			<td id="tdID" nowrap><message:message code="prefix"/></td>
			<td id="tdID">          
				<input class=" x-form-text x-form-field" type="text"  name="prefix" style="width: 219px;"
				maxlength="100" id="txtPrefix" value="<%=vObjMain.getPrefix()!=null?vObjMain.getPrefix():""%>" 
				onkeyup="return isValidFreeTest(event,this);" onkeypress="return isValidFreeTest(event,this)"/>
			</td>
		</tr>
	
		<tr>
		   <td colspan="6" id="tdID"><div id="hrcol"></div></td>
	    </tr>
	  <tr>
	  <td colspan="4" id="tdID"><label style="font-size:12px;padding-bottom: 8px;color: #29ABE1 !important">Connectivity Details</label></td>
	  </tr>
		
		<tr>
			<td id="tdID" nowrap><message:message code="serverIP"/></td>
			<td id="tdID">           
				<input class=" x-form-text x-form-field" type="text"  name="serverIP" style="width: 219px;"
				maxlength="100" id="txtServerIP" value="<%=vObjMain.getServerIP()!=null?vObjMain.getServerIP():""%>" 
				onkeyup="return isValidDatabaseIP(event,this);" onkeypress="return isValidDatabaseIP(event,this)"/>
			</td>
		</tr>
		<tr>
			<td id="tdID" nowrap><message:message code="serverHostName"/></td>
			<td id="tdID">            
				<input class=" x-form-text x-form-field" type="text"  name="serverHostName" style="width: 219px;"
				maxlength="100" id="txtServerHostName" value="<%=vObjMain.getServerHostName()!=null?vObjMain.getServerHostName():""%>"
				onkeyup="return isValidFreeTest(event,this);" onkeypress="return isValidFreeTest(event,this)"/>
				
			</td>
		</tr>
		<tr>
			<td id="tdID" nowrap><message:message code="serverUser"/></td>
			<td id="tdID">         
				<input class=" x-form-text x-form-field" type="text"  name="serverUser" style="width: 219px;"
				maxlength="100" id="txtServerUser" value="<%=vObjMain.getServerUser()!=null?vObjMain.getServerUser():""%>" 
				onkeyup="return isValidFreeTest(event,this);" onkeypress="return isValidFreeTest(event,this)"/>

			</td>
		</tr>
		<tr>
			<td id="tdID" nowrap><message:message code="serverPwd"/></td>
			<td id="tdID">          
				<input class=" x-form-text x-form-field" type="text"  name="serverPwd" style="width: 219px;"
				maxlength="100" id="txtServerPwd" value="<%=vObjMain.getServerPwd()!=null?vObjMain.getServerPwd():""%>" 
				onkeyup="return isValidFreeTest(event,this);" onkeypress="return isValidFreeTest(event,this)"/>
				
			</td>
		</tr>
		<tr>
			<td id="tdID" nowrap><message:message code="serverPort"/></td>
			<td id="tdID">            
				<input class=" x-form-text x-form-field" type="text"  name="serverPort" style="width: 219px;"
				maxlength="100" id="txtServerPort" value="<%=vObjMain.getServerPort()!=null?vObjMain.getServerPort():""%>" 
				onkeyup="return isValidFreeTest(event,this);" onkeypress="return isValidFreeTest(event,this)"/>

			</td>
		</tr>
	</table>
	
<% if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length() > 0){
	if("F".equalsIgnoreCase(strSeverity)){%>
		<script>
			actionType = '<%=visionDynamicHashVariablesVb.getPreviousActionType()%>';
			showAlert("<message:message code='error' javaScriptEscape='true' />", "<%=strResult%>", "error", '');
		</script>	
<%}else if("S".equalsIgnoreCase(strSeverity)){%>
	<script>
		showAlert("<message:message code='success' javaScriptEscape='true' />", "<%=strResult%>", '', '');
		var limit = document.frmDynamicHashVariablesValidate.elements.length;
		for (i=0;i<limit;i++) {
			document.frmDynamicHashVariablesValidate.elements[i].disabled = true;
		}			
	</script>
<%}}%>
</form>
</div>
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