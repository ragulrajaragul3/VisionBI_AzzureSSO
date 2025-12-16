<%@page import="com.vision.vb.ReportStgVb"%>
<%@include file="taglib_includes.jsp" %>
<%@include file="MagnifierFunction.jsp"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
 <%@page import="com.vision.util.Constants"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<script src="js/jquery-ui.js"></script>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<%	/* JSP Variables Initialisation */
	int type = 1;
	ArrayList<ReportStgVb> dipDetailsAC = null;
	ReportStgVb	resultStgVb = new ReportStgVb();
	ReportStgVb	resultStgVb2 = new ReportStgVb();
	ReportStgVb	resultStgVb3 = new ReportStgVb();
	ReportStgVb	resultStgVb4 = new ReportStgVb();
	if(request.getAttribute("ScreenType") != null){
		String screenType = (String)request.getAttribute("ScreenType");
		type = Integer.parseInt(screenType);
	}
	if(request.getAttribute("CallMemoDetailsException")!=null){
		List list = (ArrayList)request.getAttribute("CallMemoDetailsException");
		resultStgVb = (ReportStgVb)list.get(0);
		resultStgVb2 = (ReportStgVb)list.get(1);
		resultStgVb3 = (ReportStgVb)list.get(2);
	}
	if(request.getAttribute("PersonalDetailsException")!=null){
		resultStgVb = (ReportStgVb)request.getAttribute("PersonalDetailsException");
	}
	if(request.getAttribute("CreditAdminDetailsException")!=null){
		List list = (ArrayList)request.getAttribute("CreditAdminDetailsException");
		if(list.size()>=4){
			resultStgVb = (ReportStgVb)list.get(3);
			resultStgVb2 = (ReportStgVb)list.get(2);
			resultStgVb3 = (ReportStgVb)list.get(1);
			resultStgVb4 = (ReportStgVb)list.get(0);
		}
	}
	if(request.getAttribute("DIPDetailsException")!=null){
		dipDetailsAC = (ArrayList)request.getAttribute("DIPDetailsException");
	}
%>
<script>
$( "#lightcontentSelection" ).draggable({ handle: ".wowwindow-controlbar" });
function fnClose(){
	document.getElementById('lightcontentSelection').style.display='none';
	document.getElementById('fadecontentSelection').style.display='none';
}
function addControlsTransactionActivity(intIndex){
    var strInnerHtml = "";
	var tableObj = document.getElementById("gridtableDipDetails");
	var e1 = document.createElement('tr');
    var td1 = document.createElement('td');
    var td2 = document.createElement('td');
    var td3 = document.createElement('td');
    var td4 = document.createElement('td');
    var td4 = document.createElement('td');
    var td5 = document.createElement('td');
    if(intIndex % 2==0)
		e1.className  = 'row1';
    else
    	e1.className  = 'row2';
	
    td1.align='left';
    td2.align='left';
    td3.align='left';
    td4.align='right';
    td5.align='right';

    td1.innerHTML= "<label type=text style='width: 200px;color:#000;' name='txtRelationshipManager" + intIndex + "' id='txtRelationshipManager" + intIndex + "'/>";
    td2.innerHTML= "<label type=text style='width: 200p;color:#000;' name='txtCustomer" + intIndex + "' id='txtCustomer" + intIndex + "'/>";
    td3.innerHTML= "<label type=text style='width: 200p;color:#000;' name='txtProduct" + intIndex + "' id='txtProduct" + intIndex + "'/>";
    td4.innerHTML= "<label type=text style='width: 100px;color:#000;' name='txtVolume" + intIndex + "' id='txtVolume" + intIndex + "'/>";
    td5.innerHTML= "<label type=text style='width: 100px;color:#000;' name='txtRevenue" + intIndex + "' id='txtRevenue" + intIndex + "'/>";
    e1.appendChild(td1);
	e1.appendChild(td2);
	e1.appendChild(td3);
	e1.appendChild(td4);
	e1.appendChild(td5);
	tableObj.getElementsByTagName('tbody')[0].appendChild(e1);
 }
</script>
<style>
.header{
	font-size: 14px; font-weight: bold; font-family: Arial; color: #6E6E6E; text-align: center;
}
</style>
<% if(type != 4){ %>
	<div class="wowwindow-controlbar" style="width: 595px">
		<div class="close" style="cursor:pointer;margin-top:5px;" onClick="fnClose();"></div>
		<%if(type == 1){%>
		<div class="wowwindow-title"><th class="ui-state-default" nowrap><message:message code="callMemo"/></div>
		<%}else if(type == 2){%>
			<div class="wowwindow-title"><th class="ui-state-default" nowrap><message:message code="personal"/></div>
		<%}else if(type == 3){%>
			<div class="wowwindow-title"><th class="ui-state-default" nowrap><message:message code="creditAdminRiskItems"/></div>
		<%}%>	
	 </div>
	<div class="slidingDivSelection" style="display: block;width: 599px;height: 100%;position: 5px;overflow: auto;border-color: #34549A;border-width: 3px;border-bottom-width: 3px";>
<% }else{ %>
	<div class="wowwindow-controlbar" style="width: 845px">
		<div class="close" style="cursor:pointer;margin-top:5px;" onClick="fnClose();"></div>
		<div class="wowwindow-title"><th class="ui-state-default" nowrap><message:message code="dealsInPipeline"/></div>	
	 </div>
	<div class="slidingDivSelection" style="display: block;width: 850px;height: 100%;position: 5px;overflow: auto;border-color: #34549A;border-width: 3px;border-bottom-width: 3px";>
<% } %>
<form width="100%">
	<div id="callMemoCanves" style="width: 95%; height: 100%; padding: 10px; display: none;">
	<TABLE width="98%" BORDER=0 RULES=COLS RULES=rows style="padding-left: 10px; height: 150px; margin: 10px;">
		<tr style="border-top: 2px double #8DAACB;">
			<td width="119" style="border-right: 2px double #8DAACB;"></td>
			<td width="119" class="header" style="border-right: 2px double #8DAACB;"><%=resultStgVb.getCaptionColumn1()%></td>
			<td width="119" class="header" style="border-right: 2px double #8DAACB;"><%=resultStgVb2.getCaptionColumn1()%></td>
			<td width="119" class="header"><%=resultStgVb3.getCaptionColumn1()%></td>
		</tr>
		<tr style="border-top: 2px double #8DAACB;">
			<td width="119" style="font-size: 12px; font-weight: normal; font-family: Arial; color:#030303; border-right: 2px double #8DAACB;"><message:message code="overdue"/></td>
			<td width="119" style="font-size: 12px; font-weight: normal; font-family: Arial; color:#030303; text-align: right; border-right: 2px double #8DAACB;"><%=resultStgVb.getDataColumn1()%>&nbsp;&nbsp;</td>
			<td width="119" style="font-size: 12px; font-weight: normal; font-family: Arial; color:#030303; text-align: right; border-right: 2px double #8DAACB;"><%=resultStgVb2.getDataColumn1()%>&nbsp;&nbsp;</td>
			<td width="119" style="font-size: 12px; font-weight: normal; font-family: Arial; color:#030303; text-align: right"><%=resultStgVb3.getDataColumn1()%>&nbsp;&nbsp;</td>
		</tr>
		<tr>
			<td width="119" style="font-size: 12px; font-weight: normal; font-family: Arial; color:#030303; border-right: 2px double #8DAACB;"><message:message code="dueThisMonth"/></td>
			<td width="119" style="font-size: 12px; font-weight: normal; font-family: Arial; color:#030303; text-align: right; border-right: 2px double #8DAACB;"><%=resultStgVb.getDataColumn2()%>&nbsp;&nbsp;</td>
			<td width="119" style="font-size: 12px; font-weight: normal; font-family: Arial; color:#030303; text-align: right; border-right: 2px double #8DAACB;"><%=resultStgVb2.getDataColumn2()%>&nbsp;&nbsp;</td>
			<td width="119" style="font-size: 12px; font-weight: normal; font-family: Arial; color:#030303; text-align: right"><%=resultStgVb3.getDataColumn2()%>&nbsp;&nbsp;</td>
		</tr>
		<tr>
			<td width="119" style="font-size: 12px; font-weight: normal; font-family: Arial; color:#030303; border-right: 2px double #8DAACB;"><message:message code="callsAttended"/></td>
			<td width="119" style="font-size: 12px; font-weight: normal; font-family: Arial; color:#030303; text-align: right; border-right: 2px double #8DAACB;"><%=resultStgVb.getDataColumn3()%>&nbsp;&nbsp;</td>
			<td width="119" style="font-size: 12px; font-weight: normal; font-family: Arial; color:#030303; text-align: right; border-right: 2px double #8DAACB;"><%=resultStgVb2.getDataColumn3()%>&nbsp;&nbsp;</td>
			<td width="119" style="font-size: 12px; font-weight: normal; font-family: Arial; color:#030303; text-align: right"><%=resultStgVb3.getDataColumn3()%>&nbsp;&nbsp;</td>
		</tr>
	</table>
	</div>
	<div id="personelCanves" style="width: 95%; height: 100%; padding: 10px; display: none;">
		<TABLE width="98%" BORDER=0 RULES=COLS RULES=rows style="padding-left: 10px; height: 100px; margin: 10px;">
			<tr style="border-top: 2px double #8DAACB;">
				<td width="100" style="font-size: 12px; font-weight: normal; font-family: Arial; color:#030303; border-right: 2px double #8DAACB;">&nbsp;&nbsp;<message:message code="leaveBalance"/></td>
				<td width="50" style="font-size: 12px; font-weight: normal; font-family: Arial; color:#030303; text-align: right"><%=resultStgVb.getDataColumn1() %>&nbsp;&nbsp;</td>
			</tr>
			<tr>
				<td style="font-size: 12px; font-weight: normal; font-family: Arial; color:#030303; border-right: 2px double #8DAACB;">&nbsp;&nbsp;<message:message code="evaluationsForDirectReports"/></td>
				<td style="font-size: 12px; font-weight: normal; font-family: Arial; color:#030303; text-align: right"><%=resultStgVb.getDataColumn2() %>&nbsp;&nbsp;</td>
			</tr>
			<tr>
				<td style="font-size: 12px; font-weight: normal; font-family: Arial; color:#030303; border-right: 2px double #8DAACB;">&nbsp;&nbsp;<message:message code="trainingSchedules"/></td>
				<td style="font-size: 12px; font-weight: normal; font-family: Arial; color:#030303; text-align: right"><%=resultStgVb.getDataColumn3() %>&nbsp;&nbsp;</td>
			</tr>
		</TABLE>
	</div>
	<div id="creditAdminCanves" style="width: 100%; height: 100%; display: none; text-align: center;">
		<TABLE width="96%" BORDER=0 RULES=COLS RULES=rows style="height: 200px; margin: 10px;">
			<tr height="30px;" style="border-top: 2px double #8DAACB;">
				<td width="150" style="font-size: 12px; font-weight: bold; font-family: Arial; color:#6E6E6E; border-right: 2px double #8DAACB;"></td>
				<td width="100" style="font-size: 12px; font-weight: bold; font-family: Arial; color:#6E6E6E; text-align: center; border-right: 2px double #8DAACB;"><message:message code="ca"/></td>
				<td width="100" style="font-size: 12px; font-weight: bold; font-family: Arial; color:#6E6E6E; text-align: center; border-right: 2px double #8DAACB;"><message:message code="doc"/></td>
				<td width="100" style="font-size: 12px; font-weight: bold; font-family: Arial; color:#6E6E6E; text-align: center; border-right: 2px double #8DAACB;"><message:message code="dcd"/></td>
				<td width="100" style="font-size: 12px; font-weight: bold; font-family: Arial; color:#6E6E6E; text-align: center; border-right: 2px double #8DAACB;"><message:message code="insurence"/></td>
				<td width="100" style="font-size: 12px; font-weight: bold; font-family: Arial; color:#6E6E6E; text-align: center"><message:message code="valuations"/></td>
			</tr>
			<tr height="30px;" style="border-top: 2px double #8DAACB;">
				<td width="100" style="font-size: 12px; font-weight: normal; font-family: Arial; color:#030303; text-align: left; border-right: 2px double #8DAACB;">&nbsp;&nbsp;<message:message code="overdue"/></td>
				<td width="50" style="font-size: 12px; font-weight: normal; font-family: Arial; color:#030303; text-align: right; border-right: 2px double #8DAACB;"><%=resultStgVb4.getDataColumn1() %>&nbsp;&nbsp;</td>
				<td width="50" style="font-size: 12px; font-weight: normal; font-family: Arial; color:#030303; text-align: right; border-right: 2px double #8DAACB;"><%=resultStgVb4.getDataColumn2() %>&nbsp;&nbsp;</td>
				<td width="50" style="font-size: 12px; font-weight: normal; font-family: Arial; color:#030303; text-align: right; border-right: 2px double #8DAACB;"><%=resultStgVb4.getDataColumn3() %>&nbsp;&nbsp;</td>
				<td width="50" style="font-size: 12px; font-weight: normal; font-family: Arial; color:#030303; text-align: right; border-right: 2px double #8DAACB;"><%=resultStgVb4.getDataColumn4() %>&nbsp;&nbsp;</td>
				<td width="50" style="font-size: 12px; font-weight: normal; font-family: Arial; color:#030303; text-align: right;"><%=resultStgVb4.getDataColumn5() %>&nbsp;&nbsp;</td>
			</tr>
			<tr height="30px;">
				<td width="100" style="font-size: 12px; font-weight: normal; font-family: Arial; color:#030303; text-align: left; border-right: 2px double #8DAACB;">&nbsp;&nbsp;<message:message code="dueThisMonth"/></td>
				<td width="50" style="font-size: 12px; font-weight: normal; font-family: Arial; color:#030303; text-align: right; border-right: 2px double #8DAACB;"><%=resultStgVb.getDataColumn1() %>&nbsp;&nbsp;</td>
				<td width="50" style="font-size: 12px; font-weight: normal; font-family: Arial; color:#030303; text-align: right; border-right: 2px double #8DAACB;"><%=resultStgVb.getDataColumn2() %>&nbsp;&nbsp;</td>
				<td width="50" style="font-size: 12px; font-weight: normal; font-family: Arial; color:#030303; text-align: right; border-right: 2px double #8DAACB;"><%=resultStgVb.getDataColumn3() %>&nbsp;&nbsp;</td>
				<td width="50" style="font-size: 12px; font-weight: normal; font-family: Arial; color:#030303; text-align: right; border-right: 2px double #8DAACB;"><%=resultStgVb.getDataColumn4() %>&nbsp;&nbsp;</td>
				<td width="50" style="font-size: 12px; font-weight: normal; font-family: Arial; color:#030303; text-align: right;"><%=resultStgVb.getDataColumn5() %>&nbsp;&nbsp;</td>
			</tr>
			<tr height="30px;">
				<td width="100" style="font-size: 12px; font-weight: normal; font-family: Arial; color:#030303; text-align: left; border-right: 2px double #8DAACB;">&nbsp;&nbsp;<message:message code="dueLastMonth"/></td>
				<td width="50" style="font-size: 12px; font-weight: normal; font-family: Arial; color:#030303; text-align: right; border-right: 2px double #8DAACB;"><%=resultStgVb2.getDataColumn1() %>&nbsp;&nbsp;</td>
				<td width="50" style="font-size: 12px; font-weight: normal; font-family: Arial; color:#030303; text-align: right; border-right: 2px double #8DAACB;"><%=resultStgVb2.getDataColumn2() %>&nbsp;&nbsp;</td>
				<td width="50" style="font-size: 12px; font-weight: normal; font-family: Arial; color:#030303; text-align: right; border-right: 2px double #8DAACB;"><%=resultStgVb2.getDataColumn3() %>&nbsp;&nbsp;</td>
				<td width="50" style="font-size: 12px; font-weight: normal; font-family: Arial; color:#030303; text-align: right; border-right: 2px double #8DAACB;"><%=resultStgVb2.getDataColumn4() %>&nbsp;&nbsp;</td>
				<td width="50" style="font-size: 12px; font-weight: normal; font-family: Arial; color:#030303; text-align: right;"><%=resultStgVb2.getDataColumn5() %>&nbsp;&nbsp;</td>
			</tr>
			<tr height="30px;">
				<td width="100" style="font-size: 12px; font-weight: normal; font-family: Arial; color:#030303; text-align: left; border-right: 2px double #8DAACB;">&nbsp;&nbsp;<message:message code="dueIn2Months"/></td>
				<td width="50" style="font-size: 12px; font-weight: normal; font-family: Arial; color:#030303; text-align: right; border-right: 2px double #8DAACB;"><%=resultStgVb3.getDataColumn1() %>&nbsp;&nbsp;</td>
				<td width="50" style="font-size: 12px; font-weight: normal; font-family: Arial; color:#030303; text-align: right; border-right: 2px double #8DAACB;"><%=resultStgVb3.getDataColumn2() %>&nbsp;&nbsp;</td>
				<td width="50" style="font-size: 12px; font-weight: normal; font-family: Arial; color:#030303; text-align: right; border-right: 2px double #8DAACB;"><%=resultStgVb3.getDataColumn3() %>&nbsp;&nbsp;</td>
				<td width="50" style="font-size: 12px; font-weight: normal; font-family: Arial; color:#030303; text-align: right; border-right: 2px double #8DAACB;"><%=resultStgVb3.getDataColumn4() %>&nbsp;&nbsp;</td>
				<td width="50" style="font-size: 12px; font-weight: normal; font-family: Arial; color:#030303; text-align: right;"><%=resultStgVb3.getDataColumn5() %>&nbsp;&nbsp;</td>
			</tr>

		</TABLE>
	</div>
	<div id="dipDetails" style="width: 100%; height: 400px; display: none; text-align: center;">
		<table class="display" id="gridtableDipDetails" style="width: 98%; margin: 10px;">
            <thead>
                <tr>
				<th style="width: 200px" class="ui-state-default" nowrap><message:message code="relationshipManager"/></th>
		        <th style="width: 200px" class="ui-state-default" nowrap><message:message code="customer"/></th>
		        <th style="width: 200px" class="ui-state-default" nowrap><message:message code="product"/></th>
		        <th style="width: 100px" class="ui-state-default" nowrap><message:message code="volume"/></th>
		        <th style="width: 100px" class="ui-state-default" nowrap><message:message code="revenue"/></th>  
                </tr>
            </thead>
			<tbody></tbody>
		</table>
		<script type="text/javascript">
			<%int indx =0 ;
				if(dipDetailsAC!=null && dipDetailsAC.size()>0){
				for(ReportStgVb reportStgVb: dipDetailsAC){%>
					addControlsTransactionActivity('<%=indx%>');
					document.getElementById("txtRelationshipManager" + <%=indx%>).innerHTML = "<%=reportStgVb.getCaptionColumn1() !=null ? reportStgVb.getCaptionColumn1() : ""%>";
					document.getElementById("txtCustomer" + <%=indx%>).innerHTML = "<%=reportStgVb.getCaptionColumn2() !=null ? reportStgVb.getCaptionColumn2() : ""%>";
					document.getElementById("txtProduct" + <%=indx%>).innerHTML = "<%=reportStgVb.getCaptionColumn3() !=null ? reportStgVb.getCaptionColumn3() : ""%>";
					document.getElementById("txtVolume" + <%=indx%>).innerHTML = "<%=reportStgVb.getDataColumn1() !=null ? reportStgVb.getDataColumn1() : ""%>";
					document.getElementById("txtRevenue" + <%=indx%>).innerHTML = "<%=reportStgVb.getDataColumn2() !=null ? reportStgVb.getDataColumn2() : ""%>";
					
			<%indx++;}}%>
		</script>
	</div>
</form>
</div>
<script type="text/javascript">
var screenType = "<%=type%>";
if(screenType==1){
	document.getElementById('callMemoCanves').style.display='block';
}else if(screenType==2){
	document.getElementById('personelCanves').style.display='block';
}else if(screenType==3){
	document.getElementById('creditAdminCanves').style.display='block';
}else if(screenType==4){
	document.getElementById('dipDetails').style.display='block';
}
hideProgressBar();
</script>
