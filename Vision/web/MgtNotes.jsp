<%@page import="com.vision.util.ValidationUtil"%>
<%@page import="com.vision.util.CommonUtils"%>
<%@page import="java.io.FileOutputStream"%>
<%@page import="java.io.OutputStream"%>
<%@page import="java.io.ByteArrayOutputStream"%>
<%@page import="java.io.InputStream"%>
<%@page import="java.sql.Blob"%>
<%@page import="com.vision.vb.MgtHeadersVb"%>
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
<script src="js/jquery-ui.js"></script>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<%	/* JSP Variables Initialisation */
  	String actionType         = "Clear";
  	HttpSession httpses       = request.getSession();
  	MgtHeadersVb mgtHeadersVb = null; 
  	if(request.getAttribute("MgtNotesAndAttachments") != null){
		mgtHeadersVb = (MgtHeadersVb)request.getAttribute("MgtNotesAndAttachments");
		if(mgtHeadersVb.getPreviousActionType()!="")
			actionType = mgtHeadersVb.getPreviousActionType();
	}
%>
<script>
actionType = '<%=actionType%>';
window.history.forward(-1);
var fileName = "<%=mgtHeadersVb.getFileName()%>";
var dbFileName = "<%=mgtHeadersVb.getFileName()%>";
var year = "<%=mgtHeadersVb.getYear()%>";
var mgtReference = "<%=mgtHeadersVb.getMgtReference()%>";
var ajx_req1;
function fnClose(){
	if(document.getElementById('txtMaNotesLocal').value != null)
		document.frmMgtHeaders.txtMaNotes.value = document.getElementById('txtMaNotesLocal').value;
	if(document.getElementById('txtFileNanmeLocal').value !=null)
		document.frmMgtHeaders.txtFileName.value =  document.getElementById('txtFileNanmeLocal').value;
	document.getElementById('lightcontentSelection').style.display='none';
	document.getElementById('fadecontentSelection').style.display='none';
	$('#commonOverlay').remove();
}
function fnSave(){
	var mgtNotes = document.getElementById('txtMaNotesLocal').value;
	var fileName = document.getElementById('file').value;
	if(!stringHasValue(mgtNotes) && !stringHasValue(fileName)){
		showAlert("<message:message code='notes' javaScriptEscape='true' />", "<message:message code='alertPleaseEnterSelectValidNotesFileToSave' javaScriptEscape='true' />", 'error', 'txtMaNotesLocal');		
		return;
	}
	if(document.getElementById('file').value!="" && (document.getElementById('file').value != dbFileName))
		document.getElementById('isProilePictureChange').value = true;	
	document.getElementById('txtFileNanmeLocal').value = document.getElementById('file').value;
	
	var queryString='';
	queryString = $("#frmUpload").serialize();
	if(ajx_req1){
	  	ajx_req1.abort();
   	}
    var fd = new FormData();    
	fd.append('file', $('#file')[0].files[0]);
	 if(ajx_req1){
		  	ajx_req1.abort();
	   	}
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'uploadFile.html?'+queryString,
    	data: fd,
    	dataType: 'text',
        processData: false,
        contentType: false,
        type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	 	  success: function(output) {
	 		 $('#lightcontentSelection').html(output);
 		  }
	  });
}
function fnCountNotesLength(){
	var notes = document.getElementById('txtMaNotesLocal').value;
	if(stringHasValue(notes)){
		document.getElementById('notesCount').innerHTML = 255-notes.length;
	}
}
function fnDownload(){
	var mydata = 'fileName='+fileName;
  	document.frmUpload.action='ExportXlsServlet?'+mydata;
	document.frmUpload.submit();
}
function load_image(id,ext)
{
   var filename = $('#file').val();
   document.getElementById("txtFile").value =filename;    
}
$( "#lightcontentSelection" ).draggable({
    containment: "body",
    cursor: "move",
    handle:".wowwindow-controlbar"
});
</script>
<div class="wowwindow-controlbar">
	<div class="close" title="<message:message code="clickToClose"/>" style="cursor:pointer;margin-top:5px;" onClick="fnClose();"></div>
	<div class="wowwindow-title"><th class="ui-state-default" nowrap><message:message code="mgtNotesAndAttachment" /></div>	
 </div>
 <div class="slidingDivSelection" style="display: block;height: 100%;position: 5px;overflow: auto;border:0px !important;left: 5% !important;">
<form method="POST" name="frmUpload" id="frmUpload" width="100%"  encoding ="multipart/form-data" enctype="multipart/form-data">
<input type="hidden" name="year" id="htxtYear" value="<%=mgtHeadersVb.getYear()%>">
<input type="hidden" name="mgtReference" id="htxtMgtReference" value="<%=mgtHeadersVb.getMgtReference()%>">

<table width="100%" id="tableID">
		<tr>
			<td nowrap><message:message code="notes" /></td>
			<td><textarea name="maNotesLocal" style="border:1px solid #29abe1;overflow: auto; width: 375px !important;" maxlength="255" class="txt" id="txtMaNotesLocal" rows="6" onkeypress="fnCountNotesLength()" onblur="fnCountNotesLength()"><%=mgtHeadersVb.getMaNotes() == null ? "" : mgtHeadersVb.getMaNotes()%></textarea></td>
		</tr>
		<tr style="height: 30px;">
			<td></td>
			<td style="color:gray !important;"><message:message code="allowed" />&nbsp;<label id="notesCount"><%=255-mgtHeadersVb.getMaNotes().length()%></label>&nbsp;<message:message code="chars" /></td>
		</tr>
		<tr>
			<td nowrap><message:message code="attachments" /></td>
			<td>
				<label for="file" class="msgButton" style="margin-top:10px !important;margin-bottom:10px !important; text-align: center !important; cursor: pointer  !important;">Browse</label>
		 		<input type="file" style="display: none" name="file" id="file" onChange="load_image(this,this.value)"  value="<%=mgtHeadersVb.getFileName() %>"/>
		 		<input class=" x-form-text x-form-field" disabled="disabled" style="width:295px;height:18px;" type="text" id="txtFile">
		 		<input type="hidden" name="fileName" id="txtFileNanmeLocal" value="<%=mgtHeadersVb.getFileName() %>"/>
		 		
		 		<input type="hidden" name="proilePictureChange" id="isProilePictureChange"/>
			</td>
		</tr>
		<%if(mgtHeadersVb.getFileName()!=null){%>
			<tr style="height: 40px;">
				<td nowrap><message:message code="download" /></td>
				<td>
			 		<label style="color: blue; text-decoration: underline; cursor: pointer;" onclick="fnDownload()" id="txtFileNameLocal" ><%=mgtHeadersVb.getFileName()%></label>
			 		<input type="hidden" name="fileNanmeLocal" id="txtFileNanmeLocal" value="<%=mgtHeadersVb.getFileName() %>"/>
				</td>
			</tr>
		<%}%>
		<tr>
			<td nowrap style="color: red;" colspan="2"><message:message code="noteOnlyOneAttachmentIsAllowedForAnMGTReference" /></td>
		</tr>
</table>
<%if("Clear".equalsIgnoreCase(actionType)){%>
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
<%} if("Save".equalsIgnoreCase(actionType)){%>
	<script type="text/javascript">
		fnClose();
	</script>
<%}%>
</form>
</div>