<%@page import="java.math.RoundingMode"%>
<%@include file="taglib_includes.jsp"%>
<%@page import="java.math.BigDecimal"%>
<%@page import="com.vision.util.ValidationUtil"%>
<%@page import="com.vision.util.Constants"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@page import="com.vision.wb.WidgetWb"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.vb.ReportStgVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@ page errorPage="error.jsp" session="true"
	import="com.*, java.util.*, java.text.*"%>
<%
	/* JSP Variables Initialisation */
	int Ctr = 0;
	int RecCount = 0;
	ArrayList arrListMain = null;
	HttpSession httpses = request.getSession();
	ReportStgVb widgetVb = null;
	ReportStgVb arrListwidgetReport = null;
	String yearMonth = (String) session
			.getAttribute("dateFmtD_MONYYYY");
	if (request.getAttribute("pageLoadValues") != null) {
		arrListMain = (ArrayList) request
				.getAttribute("pageLoadValues");
		if (arrListMain != null && arrListMain.size() > 0) {
			RecCount = arrListMain.size();
		}
	}
%>
<%if (RecCount > 0) {%>
<div id="dddd">
	<table width="100%" class="SnapShotLoansCls" style="margin: 0px auto; text-align: right; width: 100%;">
		<thead>
			<tr>
				<td align="right"
					style="color: rgb(38, 188, 242); background-color: white; border: medium none ! important; font-weight: normal ! important; width: 100%; margin: 0px auto;"
					colspan="5">Volume in Millions/P&L in Thousands</td>
			</tr>
		</thead>
	</table>
	<table class="gridView" id="demoSnapShotLoans" width="100%">
		<thead>
			<tr>
				<th class="ui-state-default" style="text-align: center !important; color: #FFF !important; background-color: =#00F !important;"><message:message code="mgtLine1" /></th>
				<th class="ui-state-default" style="text-align: center !important; color: #FFF !important; background-color: =#00F !important;"><message:message code="volume" /></th>
				<th class="ui-state-default" style="text-align: center !important; color: #FFF !important; background-color: =#00F !important;"><message:message code="budget" /></th>
				<th class="ui-state-default" style="text-align: center !important; color: #FFF !important; background-color: =#00F !important;"><message:message code="achieved" /></th>
				<th class="ui-state-default" style="text-align: center !important; color: #FFF !important; background-color: =#00F !important;"><message:message code="pnl" /></th>
				<th class="ui-state-default" style="text-align: center !important; color: #FFF !important; background-color: =#00F !important;"><message:message code="budget" /></th>
				<th class="ui-state-default" style="text-align: center !important; color: #FFF !important; background-color: =#00F !important;"><message:message code="achieved" /></th>
				<th class="ui-state-default" style="text-align: center !important; color: #FFF !important; background-color: =#00F !important;"><message:message code="yield" /></th>
			</tr>
		</thead>
		<tbody>
			<%for (Ctr = 0; Ctr < arrListMain.size(); Ctr++) {
				 widgetVb = (ReportStgVb) arrListMain.get(Ctr);
			%>
			<tr data-name="<%=widgetVb.getDataColumn9()%>" id="<%=Ctr%>">
			
				<td style="border-right:1px solid #99BAE3;text-align:left !important;cursor:pointer;" onClick="fnDrillDownSnapShotLoans(this);"><%=widgetVb.getDataColumn1()%></td>	
				<td style="border-right:1px solid #99BAE3;text-align:right !important;"><%=widgetVb.getDataColumn2()%></td>
				<td style="border-right:1px solid #99BAE3;text-align:right !important;"><%=widgetVb.getDataColumn3()%></td>
				<td style="border-right:1px solid #99BAE3;text-align:right !important;"><%=widgetVb.getDataColumn4()%>%
					<%if(Double.valueOf(widgetVb.getDataColumn4()) < 60.00) {%>
					 	<img src="images/LoanAdv_red.png" height="10" /> 
					<%} else if (Double.valueOf(widgetVb.getDataColumn4())  >= 60.00 && Double.valueOf(widgetVb.getDataColumn4()) <= 84.99) {%>
						 <img src="images/LoanAdv_yel.png" height="10" /> 
					<%} else if (Double.valueOf(widgetVb.getDataColumn4()) > 85.00){%>
						  <img src="images/LoanAdv_grn.png" height="10" /> 
					<%}%>
				</td>
				<td style="border-right:1px solid #99BAE3;text-align:right !important;"><%=widgetVb.getDataColumn5()%></td>
				<td style="border-right:1px solid #99BAE3;text-align:right !important;"><%=widgetVb.getDataColumn6()%></td>
				<td style="border-right:1px solid #99BAE3;text-align:right !important;"><%=widgetVb.getDataColumn7()%>%
					<%if(Double.valueOf(widgetVb.getDataColumn7()) < 60.00) {%>
					 	<img src="images/LoanAdv_red.png" height="10" /> 
					<%} else if (Double.valueOf(widgetVb.getDataColumn7())  >= 60.00 && Double.valueOf(widgetVb.getDataColumn7()) <= 84.99) {%>
						 <img src="images/LoanAdv_yel.png" height="10" /> 
					<%} else if (Double.valueOf(widgetVb.getDataColumn7()) > 85.00){%>
						  <img src="images/LoanAdv_grn.png" height="10" /> 
					<%}%>
				</td>
				<td style="border-right:1px solid #99BAE3;text-align:right !important;"><%=widgetVb.getDataColumn8()%>%</td>
			</tr>
			<%}%>
		</tbody>
	</table>

<style type="text/css">
.white_overlaycontent {
	margin: 0 auto !important;
}
.wowwindow-controlbar {
	width: 100% !important;
	padding: 0px !important;
}
.wowwindow-title {
	margin-left: 5px;
}
#dddd {
	display: table-cell;
	vertical-align: middle;
	text-align: center;
	margin: auto;
}
#tbcon {
	color: #e3853a;
	float: right;
}
#demoSnapShotLoans_wrapper>.dataTables_scroll>.dataTables_scrollHead {
	background-color: #376091 !important;
	border-bottom: 1px solid #99BAE3 !important;
}
#demoSnapShotLoans_wrapper>.dataTables_scroll>.dataTables_scrollHead>.dataTables_scrollHeadInner>table>thead>tr>th.ui-state-default,.ui-widget-content .ui-state-default,.ui-widget-header .ui-state-default
	{
	background-color: #376091 !important;
	background-image: none !important;
	color: #376091 !important;
}
#demoSnapShotLoans_wrapper>.dataTables_scroll>.dataTables_scrollHead>.dataTables_scrollHeadInner
	{
	background-color: #376091 !important;
	width: 100% !important;
	color: #376091 !important;
}
#demoSnapShotLoans_wrapper {
	border: 1px solid #99BAE3 !important;
	border-right: 1px solid #99BAE3 !important;
	color: #376091 !important;
}
#demoSnapShotLoans table.gridView tbody th,table#demoSnapShotLoans tbody td {
	padding: 4px 2px !important;
	background-color: #EAF1DD !important;
	color: #376091 !important;
}
#demoSnapShotLoansDrillDown tbody tr td {
	border: 1px solid #CCC !important;
}
#commonOverlay {
	opacity: 0.6 !important;
}
.slidingDiv {
	border: none !important;
	box-shadow: 5px 7px 0 0 #cccccc;
}
.grower {
	width: 0;
	height: 0;
	background: red;
	position: absolute;
	top: 150px;
	left: 150px;
	opacity: 0
}
/********* For Export Trick *********/
#dddd>table#demoSnapShotLoans {
	border: 1px solid #99BAE3;
}
#dddd>table#demoSnapShotLoans thead th {
	background: #376091 !important;
}
.panel .widget-content img {
	margin: 0px !important;
	border: none;
}
</style>
</div>
<%}%>