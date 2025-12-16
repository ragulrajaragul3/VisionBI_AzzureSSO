<%@page import="com.vision.util.ValidationUtil"%>
<%@page import="com.vision.vb.BuildSchedulesVb"%>
<%@page import="com.vision.vb.AccountsVb"%>
<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@include file="taglib_includes.jsp" %>
<%@include file="MagnifierFunction.jsp"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@page import="com.vision.util.Constants"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.wb.MenuWb"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.vb.BuildSchedulesDetailsVb"%>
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
	ExceptionCode exceptionCode = null;
	ArrayList<AlphaSubTabVb> statusAC = null;
	String strMainDuration = "";
	ArrayList<BuildSchedulesDetailsVb> buildScheduleDetailsAC = null;
	BuildSchedulesVb buildSchedulesVb = null;
	ArrayList recurringFrequencyArrayC = null;
	ArrayList recurringFrequencyAC = new ArrayList();
	
	ArrayList buildModuleAC = null;
	int queryPopupLength = -1;
	if(httpses.getAttribute("pageLoadValues") != null){
		List list = (ArrayList)httpses.getAttribute("pageLoadValues");	
		if (list != null && list.size()>0){
			statusAC  = (ArrayList) list.get(0);
			recurringFrequencyArrayC = (ArrayList) list.get(1);
			for(int x=0; x < recurringFrequencyArrayC.size(); x++){
				if(x == 0){
					recurringFrequencyAC.add(x, recurringFrequencyArrayC.get(1));
				}else if(x == 1){
					recurringFrequencyAC.add(x, recurringFrequencyArrayC.get(0));
				}else{
					recurringFrequencyAC.add(x, recurringFrequencyArrayC.get(x));
				}
			}
			buildModuleAC = (ArrayList) list.get(3);
		}
	}
	if(request.getAttribute("childPageLoadValues") != null){
		exceptionCode = (ExceptionCode)request.getAttribute("childPageLoadValues");
		if(exceptionCode.getErrorCode()!=1){
			if(exceptionCode.getErrorCode() == 36)
				strResult = exceptionCode.getErrorMsg();
			else
				strResult = exceptionCode.getErrorMsg();
		}
		buildSchedulesVb = (BuildSchedulesVb)exceptionCode.getOtherInfo();
		buildScheduleDetailsAC = (ArrayList)buildSchedulesVb.getBuildSchedulesDetails();
	}
	if(buildSchedulesVb.getDuration() != null && !"".equalsIgnoreCase(buildSchedulesVb.getDuration())){
		if(Integer.parseInt(buildSchedulesVb.getDuration().trim()) < 0){
			strMainDuration = "0";				
		}
		else{
			strMainDuration = buildSchedulesVb.getDuration().trim(); 
		}
	}else{
		strMainDuration = "0";				
	}
	String strMins = strMainDuration;
	int calc1 = (24*60);
	int iDays = Integer.parseInt(strMins)/calc1;
	int iHours = (Integer.parseInt(strMins)%(calc1))/60; 
	int iMins = ((Integer.parseInt(strMins)%(calc1))%60)%60;
	if(iMins >0){
		if(iHours >0){
			if(iDays >0){
				strMainDuration = iDays+" Days, "+iHours+" Hours and "+iMins;
			}else{
				strMainDuration = iHours+" Hours and "+iMins;
			}
			
		}else{
			strMainDuration = iMins+"";
		}
	}else{
		strMainDuration = "0";
	}
	
%>
<script>
<%! 
private String getSubTabDescription(ArrayList<AlphaSubTabVb> statusAC, String value){
	for (AlphaSubTabVb alphaSubTabVb : statusAC){
		if(value.equalsIgnoreCase(alphaSubTabVb.getAlphaSubTab())) return alphaSubTabVb.getDescription().trim();
	}
	return "Invalid";
}
%>
actionType = '<%=actionType%>';
var refreshSeconds =  <%=Integer.parseInt("5")%>;
window.history.forward(-1);
var ajx_req1;
function fnClose(){
	document.getElementById('lightcontentSelection').style.display='none';
	document.getElementById('fadecontentSelection').style.display='none';
	buildScheduleDetailsDataT=null;
	$('.slidingDivSelection').html('');
	$('#commonOverlay').remove();
	fnClear();
}
function doRefreshPage(){
	if($("#frmBuildScheduleDetails").length>0 && $('#txtAutoRefresh').val() == 'Y'){
	var mydata = $("#frmBuildScheduleDetails").serialize();
	showProgressBar();
	fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({
		type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		url: "BuildScheduleDetails.html?",
		data: mydata,
		complete: function (){
          	hideProgressBar();
			$('#lightcontentSelection').css('width','95%');
        	$('#lightcontentSelection').css('left','2%');	
			var cenH=$('#center').parent().height();
			var tabH=220;
			var dataH=cenH - (tabH);
			buildScheduleDetailsDataT= $('#frmBuildScheduleDetails > #detailsGridtableID').dataTable( {
				    "scrollY":"280px",
			 		"scrollCollapse": true,
			 		"paging": false,
			 		"searching": false,
			 		"info": false,
			 		"ordering": false,
			 		"destroy": false,
					"bAutoWidth": false,
			        "columns": [
			                  { width: "5%" },
			                  { width: "5%" },
			                  { width: "12%" },
			                  { width: "12%" },
			                  { width: "30%" },
			                  { width: "8%" },
			                  { width: "35%" }
			              ]
				     });
  		 },
		success: function(response, textStatus, xhr) {
			$('#lightcontentSelection').html(response);
			
         },
         error: function(xhr, textStatus, errorThrown) {
 	 		$('#lightcontentSelection').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound" javaScriptEscape="true" /></p>');
         }
     });	
 }
}
$( "#lightcontentSelection" ).draggable({ handle: ".wowwindow-controlbar" });
function addDeatilsControls(intIndex){
    var strInnerHtml = "";
	var tableObj1 = document.getElementById("detailsGridtableID");
	var e1 = document.createElement('tr');
    var td1 = document.createElement('td');
    var td2 = document.createElement('td');
    var td3 = document.createElement('td');
    var td4 = document.createElement('td');
    var td5 = document.createElement('td');
    var td6 = document.createElement('td');
    var td7 = document.createElement('td');
    if(intIndex % 2==0)
		e1.className  = 'row1';
    else
    	e1.className  = 'row2';
    td1.align='left';
    td2.align='left';
    td3.align='left';
    td4.align='left';
    td5.align='left';
    td6.align='center';
    td7.align='left';

    td1.innerHTML= "<label nowrap type=text style='color:#000;padding-left:4px' name='txtDetailsCountry" + intIndex + "' id='txtDetailsCountry" + intIndex + "'></label>";
    td2.innerHTML= "<label nowrap type=text style='color:#000;padding-left:4px' name='txtDetailsLeBook" + intIndex + "' id='txtDetailsLeBook" + intIndex + "'></label>";
    td3.innerHTML= "<label nowrap type=text style='color:#000;padding-left:4px' name='txtAssociateBuild" + intIndex + "' id='txtAssociateBuild" + intIndex + "'></label>";
    td4.innerHTML= "<label nowrap type=text style='color:#000;padding-left:4px' name='txtBuildModule" + intIndex + "' id='txtBuildModule" + intIndex + "'></label>";
    td5.innerHTML= "<label nowrap type=text style='color:#000;padding-left:4px' name='txtProgramDescription" + intIndex + "' id='txtProgramDescription" + intIndex + "'></label>";
    td6.innerHTML= "<label nowrap type=text style='color:#000;' name='txtDuration" + intIndex + "' id='txtDuration" + intIndex + "'></label>";
    td7.innerHTML= "<label nowrap type=text style='color:#000;padding-left:4px' name='lstBuildDetailsStatus" + intIndex + "' id='lstBuildDetailsStatus" + intIndex + "'></label>";

    e1.appendChild(td1);
	e1.appendChild(td2);
	e1.appendChild(td3);
	e1.appendChild(td4);
	e1.appendChild(td5);
	e1.appendChild(td6);
	e1.appendChild(td7);
	tableObj1.getElementsByTagName('tbody')[0].appendChild(e1);
 }
</script>
<div class="wowwindow-controlbar">
	<div class="close" title="<message:message code="clickToClose"/>" style="cursor:pointer;margin-top:5px;" onClick="fnClose();"></div>
	<div class="wowwindow-title"><th class="ui-state-default" nowrap><message:message code="buildSchedulesDetails"/></th></div>
 </div>
<div class="slidingDivSelection" style="display: block;width: 100% !important;border:none !important;height: 100%;position: 5px;overflow: auto;border-color: #34549A;border-width: 3px;border-bottom-width: 3px;padding-top:0px !important;">
<form method="POST" name="frmBuildScheduleDetails" id="frmBuildScheduleDetails" width="100%">
	<input type="hidden" name="buildNumber" id="buildNumber" value="<%=buildSchedulesVb.getBuildNumber()%>"/>
	<input type="hidden" name="build" id="build" value="<%=buildSchedulesVb.getBuild()%>"/>
	<input type="hidden" name="autoRefresh" id="txtAutoRefresh" value="Y"/>
	
	<table width="100%" id="tableID">
		<tr>
			<td nowrap><message:message code="buildNo" /></td>
			<td><label style="color: #29abe1;"><%=buildSchedulesVb.getBuildNumber() != null ? buildSchedulesVb.getBuildNumber() : ""%></label></td>
			<td nowrap><message:message code="scheduledDateandTime" /></td>
			<td><label style="color: #29abe1;"><%=buildSchedulesVb.getScheduledDate() != null ? buildSchedulesVb.getScheduledDate() : ""%></label></td>
			<td nowrap style="width: 6%;">Auto Refresh</td>
			<td nowrap>
			<img src="images/subforApproval.png" title="click to Stop Auto-Refresh" style="display: block;" id="imgRefStart" class="magimg" onclick="fnStartStopRefresh();" />
			<img src="images/inComplete.gif" title="click to Start Auto-Refresh" style="display: none;" id="imgRefStop" class="magimg" onclick="fnStartStopRefresh();" />
			</td>
		</tr>
		<tr>
			<td nowrap id="tdID"><message:message code="buildName" /></td>
			<td id="tdID"><label style="color: #29abe1;"><%=buildSchedulesVb.getBuild() != null ? buildSchedulesVb.getBuild() : ""%></label></td>
			<td id="tdID"><message:message code="startDateandTime" /></td>
			<td id="tdID"><label style="color: #29abe1;"><%=buildSchedulesVb.getStartTime() != null ? buildSchedulesVb.getStartTime() : ""%></label></td>			
		</tr>
		<tr>
			<td nowrap id="tdID"><message:message code="country" /></td>
			<td id="tdID"><label style="color: #29abe1;"><%=buildSchedulesVb.getCountry() != null ? buildSchedulesVb.getCountry() : ""%></label></td>
			<td id="tdID"><message:message code="endDateandTime" /></td>
			<td id="tdID"><label style="color: #29abe1;"><%=buildSchedulesVb.getEndTime() != null ? buildSchedulesVb.getEndTime() : ""%></label></td>			
		</tr>
		<tr>
			<td nowrap id="tdID"><message:message code="leBook" /></td>
			<td id="tdID"><label style="color: #29abe1;"><%=buildSchedulesVb.getLeBook() != null ? buildSchedulesVb.getLeBook() : ""%></label></td>
			<td id="tdID"><message:message code="supportMail" /></td>
			<td id="tdID"><label style="color: #29abe1;"><%=buildSchedulesVb.getSupportContact() != null ? buildSchedulesVb.getSupportContact() : ""%></label></td>			
		</tr>
		<tr>
			<td nowrap id="tdID"><message:message code="submitterId" /></td>
			<td id="tdID"><label style="color: #29abe1;"><%=buildSchedulesVb.getSubmitterId() != 0 ? buildSchedulesVb.getSubmitterId() : ""%></label></td>
			<td id="tdID"><message:message code="supportMobile" /></td>
			<td id="tdID"><label style="color: #29abe1;"><%=buildSchedulesVb.getSupportContactNumber() != null ? buildSchedulesVb.getSupportContactNumber() : ""%></label></td>			
		</tr>
		<tr>
			<td nowrap id="tdID"><message:message code="status" /></td>
			<td id="tdID"><label style="color: #29abe1;"><%=getSubTabDescription(statusAC, buildSchedulesVb.getBuildScheduleStatus())%></label></td>
			<td id="tdID"><message:message code="buildDuration" /></td>
			<td id="tdID"><label style="color: #29abe1;"><%=buildSchedulesVb.getBuildScheduleStatus().equalsIgnoreCase("P") ? "":strMainDuration+"&nbsp;Minutes"%></label></td>			
		</tr>
		<tr>
			<td nowrap id="tdID"><message:message code="recurringFrequency" /></td>
			<td id="tdID"><label style="color: #29abe1;"><%=getSubTabDescription(recurringFrequencyAC, buildSchedulesVb.getRecurringFrequency())%></label></td>
		</tr>
	</table>
	   <table class="display" id="detailsGridtableID">
            <thead>
                <tr>
		        <th class="ui-state-default" nowrap><message:message code="country" /></th>
		        <th class="ui-state-default" nowrap><message:message code="leBook" /></th> 
		        <th class="ui-state-default" nowrap><message:message code="associatedBuild" /></th>
		        <th class="ui-state-default" nowrap><message:message code="buildModule" /></th>  
		        <th class="ui-state-default" nowrap><message:message code="description" /></th>
		        <th class="ui-state-default" nowrap><message:message code="duration" /></th>
		        <th class="ui-state-default" nowrap><message:message code="status" /></th>
                </tr>
            </thead>
            <tbody></tbody>
		</table>
		<script>
		<%int intidx=0; 
		if(buildScheduleDetailsAC != null && buildScheduleDetailsAC.size() > 0){
			for(BuildSchedulesDetailsVb buildSchedulesDetailsVb: buildScheduleDetailsAC){%>
				addDeatilsControls(<%=intidx%>);
				document.getElementById("txtDetailsCountry" + <%=intidx%>).innerHTML = "<%=buildSchedulesDetailsVb.getCountry() != null ? buildSchedulesDetailsVb.getCountry() : ""%>";
				document.getElementById("txtDetailsLeBook"+<%=intidx%>).innerHTML = "<%=buildSchedulesDetailsVb.getLeBook() != null ? buildSchedulesDetailsVb.getLeBook() : ""%>";
				document.getElementById("txtAssociateBuild"+<%=intidx%>).innerHTML = "<%=buildSchedulesDetailsVb.getAssociatedBuild() != null ? buildSchedulesDetailsVb.getAssociatedBuild() : ""%>";
				document.getElementById("txtBuildModule"+<%=intidx%>).innerHTML = "<%=buildSchedulesDetailsVb.getBuildModule() != null ? buildSchedulesDetailsVb.getBuildModule() : ""%>";
	         	document.getElementById("txtProgramDescription" + <%=intidx%>).innerHTML = "<%=buildSchedulesDetailsVb.getProgramDescription() != null ? buildSchedulesDetailsVb.getProgramDescription() : ""%>";
	         	document.getElementById("txtDuration" + <%=intidx%>).innerHTML = "<%=buildSchedulesDetailsVb.getDuration() != null ? buildSchedulesDetailsVb.getDuration()+"&nbsp;Minutes" : ""%>";
	         	document.getElementById("lstBuildDetailsStatus" + <%=intidx%>).innerHTML = "<%=getSubTabDescription(buildModuleAC, buildSchedulesDetailsVb.getModuleStatus())%>";
	            <% intidx++;
			}
		}
		for(intidx=buildScheduleDetailsAC.size()+1;intidx<21;intidx++){
			%>
			$('#detailsGridtableID > tbody').append('<tr id="<%=intidx-1%>" <%if(intidx%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>><td align="center">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td></tr>');
		<%}%>
		</script>
</form>
<% if(ValidationUtil.isValid(strResult) && "S".equalsIgnoreCase(strSeverity)){%>
	<script type="text/javascript">
		showAlert("<message:message code='success' javaScriptEscape='true' />", "<%=strResult%>", '', '');
	</script>
<%}else if(ValidationUtil.isValid(strResult) && "F".equalsIgnoreCase(strSeverity)){%>
	<script type="text/javascript">
		showAlert("<message:message code='failed' javaScriptEscape='true' />", "<%=strResult%>", 'error', '');
	</script>
<%}%>
</div>
<script>
function fnStartStopRefresh(){
	 if($('#txtAutoRefresh').val() == 'Y'){
		 $('#txtAutoRefresh').val('N');
		 $('#imgRefStart').css('display','none');
		 $('#imgRefStop').css('display','block');
	 }else{
		 $('#txtAutoRefresh').val('Y');
		 $('#imgRefStart').css('display','block');
		 $('#imgRefStop').css('display','none');
		 setTimeout("doRefreshPage()",parseInt(1000*refreshSeconds));
	 }
}
if(document.getElementById('lightcontentSelection').style.display == 'block'){
	if(document.getElementById('frmBuildScheduleDetails')){
		setTimeout(function(){
				doRefreshPage();
			},parseInt(10*500));
	}
	<%-- alert("<%=buildSchedulesVb.getBuildScheduleStatus()%>"); --%>
	<%-- if(<%=buildSchedulesVb.getBuildScheduleStatus().equalsIgnoreCase("C")%>) --%>
	<%-- String status=<%=buildSchedulesVb.getBuildScheduleStatus()%>; --%>
	if(<%=buildSchedulesVb.getBuildScheduleStatus().equalsIgnoreCase("")%>){
		fnClose();
		} 
}
hideProgressBar();
</script>
