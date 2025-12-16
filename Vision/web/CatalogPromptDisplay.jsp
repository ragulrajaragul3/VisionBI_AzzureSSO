<%@page import="org.springframework.util.StringUtils"%>
<%@page import="com.vision.util.ValidationUtil"%>
<%@include file="taglib_includes.jsp" %>
<%@page import="com.vision.util.Constants"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.vb.VisionUsersVb"%>
<%@page import="com.vision.vb.ReportsWriterVb"%>
<%@page import="com.vision.vb.RCTreeVb"%>
<%@page import="com.vision.vb.RCReleationsVb"%>
<%@page import="com.vision.vb.RCReportVb"%>
<%@page import="com.vision.vb.ColumnHeadersVb"%>
<%@page import="com.vision.vb.RCReportFieldsVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@taglib prefix="x" uri="http://java.sun.com/jsp/jstl/xml" %>
<%	
/* JSP Variables Initialisation */
	int intRecCount        = 0;
	int intRelationsCount =0;
	int intPromptRecCount = 0;
  	String actionType = "Clear";
  	String strResult = "";
  	String strSeverity = "S";
  	int Ctr =0;
  	HttpSession httpses       = request.getSession();
	ExceptionCode exceptionCode = null;
	List<RCReleationsVb> relations =null;
	List<RCTreeVb> promptsTree =null;
	int queryPopupLength = -1;
	VisionUsersVb visionUsersVb = null;
	String data="";
	int errorCode =0;
	String reportId ="";
	String reportName="";
	RCReportVb rcReportVb=null;
	ReportsWriterVb reportsWriterVb = null;
	String promptsReportPageLoadValues = "";
	int promptsReportPageLoadValuesCnt=0;
	
	if(session.getAttribute("userDetails")!=null)
		visionUsersVb = (VisionUsersVb)session.getAttribute("userDetails");
	if(session.getAttribute("QueryPopupResult")!=null){
		String listResult =(String) session.getAttribute("QueryPopupResult");
		queryPopupLength = Integer.parseInt(listResult);
	}
	if("Clear".equalsIgnoreCase(actionType)){
		rcReportVb = new RCReportVb();
	}
	if(request.getAttribute("promptsReportPageLoadValues") != null){
		promptsReportPageLoadValues = (String)request.getAttribute("promptsReportPageLoadValues");
		if("Error".equalsIgnoreCase(promptsReportPageLoadValues)){
			promptsReportPageLoadValuesCnt=1;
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
		actionType=exceptionCode.getActionType();
		if("SaveReport".equalsIgnoreCase(actionType)){
			errorCode=exceptionCode.getErrorCode();
			rcReportVb = (RCReportVb)exceptionCode.getOtherInfo();
			reportName=rcReportVb.getReportName();
			reportId=rcReportVb.getReportId();
			actionType = exceptionCode.getActionType();
		}
	}
%>
<% if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length() > 0){
		if("F".equalsIgnoreCase(strSeverity)){%>
			<script>
			$.msgBox({
					title:"<message:message code='error' javaScriptEscape='true' />",
				    content:"<%=strResult%>",
				    type:"error",
				    afterClose: function() {
				  		$('#dialog1 > #commonOverlay').remove();
						document.getElementById('dialog1Pop').style.display='block';
					}
				});
			</script>	
	<%}else if("S".equalsIgnoreCase(strSeverity)){%>
			<script>
				<%-- $.msgBox({
				    title:"<message:message code='success' javaScriptEscape='true'/>",
				    content:"<%=strResult%>"
				}); --%>
			</script>
<%}}%>
<% if(promptsReportPageLoadValuesCnt == 0){ 
	 if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length() > 0){
	  if("S".equalsIgnoreCase(strSeverity)){
	 %>
		<div class="wowwindow-controlbar">
				<div onclick="catalogPromptDisplayClose();" title="<message:message code="close"/>" style="cursor:pointer;margin-top:5px;" class="close"></div>
				<div class="wowwindow-title"><message:message code="visionCatalog"/></div>
	 	</div>
	 	
 		<table border="0" width="100%" cellspacing=0 id="tableID" style="font-family:Arial !important;font-size:12px; !important;font-weight:normal !important;">
	 		<tr>
			  <td><message:message code="reportName"/></td>
			  <td style="text-align: left;">
			  	<input type="text" class=" x-form-text x-form-field" autocomplete="off" style="width: 350px;" name="reportName" id="reportName" value="<%=reportName%>" size="80" maxlength="10" disabled>
			  	<input type="hidden" name="errorCode" id="promptErrorCode" value=""/>
			  	<input type="hidden" name="errorCodeDesc" id="promptErrorCodeDesc" value=""/>
			  	</td>
		 	</tr>
	 		<tr><td>&nbsp;</td></tr>
	 		<tr>
			  <td><message:message code="reportDescription"/>&nbsp;</td>
			  <td>
				 <input type="text" maxlength="45" size="80" value="" id="reportDescription" name="reportDescription" style="width: 350px;" autocomplete="off" class=" x-form-text x-form-field">		 	
			  </td>	
	 		</tr>
		</table>
		<div id="btnSaveClose">
			<table border="0" width="200" align="center">
			  <tr>
			    <td id="tdApproverec" width="70">
			      <div align="center" id="imgSave1">
			      	<a href="#" class="button save" id="buttonSave" title="<message:message code="save"/>" onClick="fnPopSaveReport()"><message:message code="save" /></a>
			      </div>
			    </td>
			    <td style="width:15%"></td>
			    <td width="70" id="tdRejectrec" > 
			      <div align="center" id="imgClose" >
			       <a href="#" class="button reject" title="<message:message code="reject"/>" onclick="catalogPromptDisplayClose()"><message:message code="reject" /></a>
			      </div>
			    </td>
		 	  </tr>
		    </table>
		</div>	
  <%}}}%> 	