<%@page import="com.vision.vb.ScheduleControlsVb"%>
<%@page import="com.vision.util.ValidationUtil"%>
<%@page import="com.vision.util.CommonUtils"%>
<%@include file="taglib_includes.jsp" %>
<%@include file="MagnifierFunction.jsp"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@page import="com.vision.wb.AccountOfficersWb"%>
<%@page import="com.vision.wb.VisionVariablesWb"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.vb.AccountOfficersVb"%>
<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@include file="StringUtils.jsp"%>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<%	/* JSP Variables Initialisation */
  	String actionType = "Clear";
  	String strMakerName       = "";
  	String strResult = "";
  	String strSeverity = "S";
  	int Ctr =0;
	String strVerifierName    = "";
	ExceptionCode exceptionCode = null;
	NumSubTabVb vObjNumTab   = null;
	AlphaSubTabVb vObjAlphaTab = null;
	ArrayList statusArrayC = null;
	HttpSession httpses = request.getSession();
	int queryPopupLength = -1;
	int recordCnt = 0;
	ArrayList<ScheduleControlsVb> arrListMain = new ArrayList<ScheduleControlsVb>();
	ScheduleControlsVb scheduleControlsVb = new ScheduleControlsVb();
	ArrayList<AlphaSubTabVb> reportControl1AC = new ArrayList<AlphaSubTabVb>();
	ArrayList<AlphaSubTabVb> reportControl2AC = new ArrayList<AlphaSubTabVb>();
	ArrayList<AlphaSubTabVb> rssFrequencyAC = new ArrayList<AlphaSubTabVb>();
	ArrayList<NumSubTabVb> arrListRsStatus = new ArrayList<NumSubTabVb>();
	
	if (httpses.getAttribute("pageLoadValues") != null) {
		List list = (ArrayList) httpses.getAttribute("pageLoadValues");
		if (list != null && list.size() > 0) {
			reportControl1AC = (ArrayList) list.get(0);
			reportControl2AC = (ArrayList) list.get(1);
			rssFrequencyAC = (ArrayList) list.get(6);
			arrListRsStatus= (ArrayList) list.get(14);
		}
	}
	
	if(request.getAttribute("ExceptionCode")!=null){
		exceptionCode = (ExceptionCode)request.getAttribute("ExceptionCode");
		arrListMain = (ArrayList<ScheduleControlsVb>)exceptionCode.getResponse(); 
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
	if(request.getAttribute("QueryResultsView") != null){
		exceptionCode = (ExceptionCode)request.getAttribute("QueryResultsView");
		arrListMain = (ArrayList<ScheduleControlsVb>)exceptionCode.getResponse();
	}
	if(arrListMain != null){
		recordCnt = arrListMain.size();
	}
	String popup  ="";
	%>
<script type="text/javascript" src="js/jquery.dataTables.js"></script>
<script>
$( "#lightcontentselect" ).draggable({
	    containment: "body",
	    cursor: "move",
	    handle:".wowwindow-controlbar"
});
actionType = '<%=actionType%>';
actionSeverity = 'S';
actionSeverity = '<%=strSeverity%>';
var table;
function  fnAdjustSizeView(){
	var height = $('.slidingDivselect').height()-30;
	$('#gridtableID2').dataTable( {
		"scrollY":+height+"px",
		"scrollCollapse": true,
		"paging": false,
		"searching": false,
		"info": false,
		"ordering": false,
		"destroy": false,
		"bAutoWidth": false,
       "columns": [
			{ width: "1%" },
            { width: "10%" },
            { width: "10%" },
           	{ width: "10%" },
           	{ width: "10%" },
           	{ width: "10%" },
           	{ width: "10%" },
           	{ width: "10%" },
           	{ width: "10%" },
           	{ width: "10%" },
           	{ width: "10%" }
        ]
	 });
}
$(document).ready(function(){
	setTimeout(function () { fnAdjustSizeView();}, 100);
	$(window).resize( function () {
		table.fnAdjustColumnSizing(false);
		var t = setTimeout(function () { table.fnAdjustColumnSizing(false);}, 100);
    });
});
function fnModifyRsScheduleControl(status){
	if(ajx_req1){
	  	ajx_req1.abort();
   	}
	var mydata = $("form#frm_magpopup").serialize();
	 fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ 
          type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
          url: "modifyRsScheduleControl.html?",
          data: mydata,
          beforeSend: function (){
        		showProgressBar();
     	  	},complete: function (){
         		hideProgressBar();
    	  	},success: function(response, textStatus, xhr) {
             $('#lightcontentselect').html(response);
          },
          error: function(xhr, textStatus, errorThrown) {
  	 		$('#lightcontentselect').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound" javaScriptEscape="true" /></p>');
          }
	});
}
</script>
<FORM NAME="frm_magpopup" METHOD="POST" id="frm_magpopup" >
	
	<input type="hidden" id="txtRecodCountView" name="txtRecodCountView" value="<%=recordCnt%>" autocomplete="off">
	<input type="hidden" id="txtEmailType" name="emailType" value="" autocomplete="off">
	<input type="hidden" id="txtStatusChange" name="txtStatusChange" value=""/>
	<input type="hidden" name="csrfPreventionSalt" id="txtCsrfPreventionSalt" value="<c:out value='${csrfPreventionSalt}'/>"/>
	<div class="wowwindow-controlbar">
		<div class="close" title="<message:message code="clickToClose"/>"  onClick="closethisPop();" style="cursor: pointer; margin-top: 5px;"></div>
		<div class="wowwindow-title">RS Schedule Controls</div>
	</div>
	<div class="slidingDivselect" style="display: block;padding-top:0px !important;border:none !important;padding-bottom:0px !important;">
		<div>
			<table class="display" id="gridtableID2" >
				<thead>
					<tr>
						<th class="ui-state-default" nowrap><input class=checkbox type="checkbox" name="chkAll" id="chkAll" onClick="javascript:fnSelectallLocal('chkView')"/></th>
						<th class="ui-state-default" nowrap><message:message code="scheduleGroup" /></th>
				        <th class="ui-state-default" nowrap><message:message code="schedulesubGroup" /></th>
				        <th class="ui-state-default" nowrap><message:message code="scheduleFrequency" /></th>
				        <th class="ui-state-default" nowrap><message:message code="node"/></th>
				        <th class="ui-state-default" nowrap><message:message code="reportId" /></th>
				        <th class="ui-state-default" nowrap><message:message code="seq"/></th>
				        <th class="ui-state-default" nowrap><message:message code="visionId" /></th>
				        <th class="ui-state-default" nowrap><message:message code="startDate"/></th>
				        <th class="ui-state-default" nowrap><message:message code="endDate" /></th>
				        <th class="ui-state-default" nowrap><message:message code="status" /></th>
		          	</tr>
				</thead>
				<tbody>
					<% if (recordCnt > 0){
						Ctr =0;
						for(ScheduleControlsVb vObject : arrListMain){%>
						<tr id='<%=Ctr %>n' <%if(Ctr%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>>
							<td align="center" id="ch">
								<input onClick="fnEachselectall('<%=Ctr %>n')" class="checkbox" type="checkbox" name="chkView<%=Ctr%>" id="chkView<%=Ctr%>">
								<input type="hidden" name="txtScheduleGroupView<%=Ctr%>" value="<%=ValidationUtil.isValid(vObject.getScheduleGroup())?vObject.getScheduleGroup():""%>"/>
								<input type="hidden" name="txtScheduleSubGroupView<%=Ctr%>" value="<%=ValidationUtil.isValid(vObject.getSchedulesubGroup())?vObject.getSchedulesubGroup():""%>"/>
								<input type="hidden" name="txtScheduleFrequencyView<%=Ctr%>" value="<%=ValidationUtil.isValid(vObject.getScheduleFrequency())?vObject.getScheduleFrequency():""%>"/>
								<input type="hidden" name="txtNodeView<%=Ctr%>" value="<%=ValidationUtil.isValid(vObject.getNode())?vObject.getNode():""%>"/>
								<input type="hidden" name="txtReportId<%=Ctr%>" value="<%=ValidationUtil.isValid(vObject.getReportId())?vObject.getReportId():""%>"/>
								<input type="hidden" name="txtReportSeqView<%=Ctr%>" value="<%=ValidationUtil.isValid(vObject.getReportDescription())?vObject.getReportDescription():""%>"/>
								<input type="hidden" name="txtVisionIdView<%=Ctr%>" value="<%=ValidationUtil.isValid(vObject.getVisionId())?vObject.getVisionId():""%>"/>
								<input type="hidden" name="txtSkipFromView<%=Ctr%>" value="<%=ValidationUtil.isValid(vObject.getSkipFrom())?vObject.getSkipFrom():""%>"/>
								<input type="hidden" name="txtSkipToView<%=Ctr%>" value="<%=ValidationUtil.isValid(vObject.getSkipTo())?vObject.getSkipTo():""%>"/>
							</td>	
							<td id="t">
								<a style="padding-left:4px" id="txtScheduleGroupView<%=Ctr%>"><%=ValidationUtil.isValid(vObject.getScheduleGroup())?vObject.getScheduleGroup():""%></a>
							</td>
							<td id="t">
								<a style="padding-left:4px" id="txtScheduleSubGroupView<%=Ctr%>"><%=ValidationUtil.isValid(vObject.getSchedulesubGroup())?vObject.getSchedulesubGroup():""%></a>
							</td>
							<td id="t">
								<a style="padding-left:4px" id="txtScheduleFrequencyView<%=Ctr%>"><%=ValidationUtil.isValid(vObject.getScheduleFrequency())?vObject.getScheduleFrequency():""%></a>
							</td>
							<td id="t">
								<a style="padding-left:4px" id="txtNodeView<%=Ctr%>"><%=ValidationUtil.isValid(vObject.getNode())?vObject.getNode():""%></a>
							</td>
							<td id="t">
								<a style="padding-left:4px" id="txtReportId<%=Ctr%>"><%=ValidationUtil.isValid(vObject.getReportDescription())?vObject.getReportDescription():""%></a>
							</td>
							<td id="t">
								<a style="padding-left:4px" id="txtReportSeqView<%=Ctr%>"><%=ValidationUtil.isValid(vObject.getMakerName())?vObject.getMakerName():""%></a>
							</td>
							<td id="t">
								<a style="padding-left:4px" id="txtVisionIdView<%=Ctr%>"><%=ValidationUtil.isValid(vObject.getVisionId())?vObject.getVisionId():""%></a>
							</td>
							<td id="t">
								<a style="padding-left:4px" id="txtSkipFrom<%=Ctr%>"><%=ValidationUtil.isValid(vObject.getSkipFrom())?vObject.getSkipFrom():""%></a>
							</td>
							<td id="t">
								<a style="padding-left:4px" id="txtSkipTo<%=Ctr%>"><%=ValidationUtil.isValid(vObject.getSkipTo())?vObject.getSkipTo():""%></a>
							</td>
							<td id="t">
								<select  name="statusView<%=Ctr%>" id="txtStatusView<%=Ctr%>" style="width:70px;" class='chosen-select'>
									<option value="-1"><message:message code="select" /></option>
										<% for (int Ctr1 = 0; Ctr1 < arrListRsStatus.size(); Ctr1++){
										vObjNumTab = (NumSubTabVb) arrListRsStatus.get(Ctr1);
										if (vObject.getRsStatus() == vObjNumTab.getNumSubTab()){%>
									<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
										<%}else{%>
									<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
										<%}}%>
								</select>
								<%-- <a style="padding-left:4px" id="txtStatus<%=Ctr%>"><%=ValidationUtil.isValid(vObject.getRsStatus())?vObject.getRsStatus():""%></a> --%>
							</td>
						</tr>	
					<%Ctr++;}}%>
				<!-- For Grid -->
					<%if(recordCnt <21){
						for(; Ctr<20; Ctr++){%>
					  	<tr <%if(Ctr%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>>
						  	<td id="t">&nbsp;</td>
						  	<td id="t">&nbsp;</td>
						  	<td id="t">&nbsp;</td>
						    <td id="t">&nbsp;</td>
						    <td id="t">&nbsp;</td>
						    <td id="t">&nbsp;</td>
						    <td id="t">&nbsp;</td>
						    <td id="t">&nbsp;</td>
						    <td id="t">&nbsp;</td>
						    <td id="t">&nbsp;</td>
						    <td id="t">&nbsp;</td>
					   </tr>
					 <%}
					  } %>
				</tbody>
			</table>
			</div>
	</div>
	<div style="background-color:#DFE8F6 !important;">
		<table border="0" align="center" style="width:40%;">
			  <tr>
			    <td id="tdApproverec" width="70">
			      <div align="center" id="imgApproverec1" >
			      	<a href="#" style="width: 40px !important;" class="button modify" title="Modify" onclick="fnModifyRsScheduleControl()">Modify</a>
			      </div>
			    </td>
			  </tr>
		</table>
	</div>
	<%if("Modify".equalsIgnoreCase(actionType)){
		 if(strResult.trim().length() > 0){
			if("F".equalsIgnoreCase(strSeverity)){%>
				<script>
					$.msgBox({
						title:"<message:message code='error' javaScriptEscape='true' />",
					    content:"<%=strResult%>",
					    type:"error"
					});
				</script>	
		<%}else if("S".equalsIgnoreCase(strSeverity)){%>
				<script>
					$.msgBox({
					    title:"<message:message code='success' javaScriptEscape='true' />",
					    content:"<%=strResult%>"
					});
				</script>
	<%}}}%>
</FORM>
