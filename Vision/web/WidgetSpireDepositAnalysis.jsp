<%@page import="com.crystaldecisions.reports.reportdefinition.ct"%>
<%@page import="com.vision.util.ValidationUtil"%>
<%@include file="taglib_includes.jsp"%> 
<%@page import="com.vision.util.Constants"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@page import="com.vision.wb.WidgetWb"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.vb.ReportStgVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<%	/* JSP Variables Initialisation */
  	int RecCount=0;
	int Ctr =0;
  	ArrayList arrListMain  = null;
  	ReportStgVb arrListwidgetReport = null;
  	HttpSession httpses  = request.getSession();
	ReportStgVb widgetVb = null;
	String widgetId="";
	if(request.getAttribute("pageLoadValues")!=null){
		arrListMain = (ArrayList)request.getAttribute("pageLoadValues");
		if (arrListMain != null && arrListMain.size()>0){
			RecCount=arrListMain.size();
		}
		/*widgetId = (String)request.getAttribute("widgetId");*/
	}
%>
<%if(RecCount>0){%>
<div id="dddd">
<%-- <table width="100%"  class="intAssetCls"  style=" margin: 0px auto; text-align: right; width: 82%;">
	<thead>
 	<tr>
		<td align="right" style="color: #A85126 ; background-color: white; border: medium none ! important; font-weight: normal ! important;  width: 100%;" colspan="4"><message:message code="inMillions" />
		</td>
		</tr>
		</thead>
	</table> --%>
  <table class="gridView" id="SpireDepositAnalysis" style="cursor:hand !important;width:100% !important;margin: auto; text-align: center;font-size: 12px" width="82%" >
 	<thead>
 		<tr>
	 		<th class="ui-state-default" style="text-align:center !important;">Attributes</th>
	 		<%int size = arrListMain.size();
	 		for(int ctr = 0;ctr < size;ctr++){
	 			ReportStgVb reportStgVb = (ReportStgVb)arrListMain.get(ctr);
	 		%>
	 			<th class="ui-state-default" style="text-align:center !important;"><%=reportStgVb.getCaptionColumn2()%></th>
	 		<%}%>
	 	</tr>
 	</thead>
 	<tbody>
 	<tr>
 		<td style="text-align: left;border-right: 1px solid;">Total Deposit(Count)</td>
	 	<%for(int ctr = 0;ctr < size;ctr++){
	 		ReportStgVb reportStgVb = (ReportStgVb)arrListMain.get(ctr);
	 	%>
	 		<td style="text-align: right;border-right: 1px solid"><%=reportStgVb.getDataColumn1()%></td>
	 	<%}%>
 	</tr>
 	<tr>
	 	<td style="text-align: left;border-right: 1px solid;">Total Deposit(Amount)</td>
 		<%for(int ctr = 0;ctr < size;ctr++){
 			ReportStgVb reportStgVb = (ReportStgVb)arrListMain.get(ctr);
 		%>
 		<td style="text-align: right;border-right: 1px solid"><%=reportStgVb.getDataColumn2()%></td>
 		<%}%>
 	</tr>
 	<tr>
 		<td style="text-align: left;border-right: 1px solid;">Term Deposits(Count)</td>
 		<%for(int ctr = 0;ctr < size;ctr++){
 			ReportStgVb reportStgVb = (ReportStgVb)arrListMain.get(ctr);
 		%>
 		<td style="text-align: right;border-right: 1px solid"><%=reportStgVb.getDataColumn3()%></td>
 		<%}%>
 	</tr>
 	<tr>
 	<td style="text-align: left;border-right: 1px solid;">Term Deposits(Amount)</td>
 		<%for(int ctr = 0;ctr < size;ctr++){
 			ReportStgVb reportStgVb = (ReportStgVb)arrListMain.get(ctr);
 		%>
 		<td style="text-align: right;border-right: 1px solid"><%=reportStgVb.getDataColumn4()%></td>
 		<%}%>
 	</tr>
 	<tr>
 	<td style="text-align: left;border-right: 1px solid;">Savings Deposits(Count)</td>
 		<%for(int ctr = 0;ctr < size;ctr++){
 			ReportStgVb reportStgVb = (ReportStgVb)arrListMain.get(ctr);
 		%>
 		<td style="text-align: right;border-right: 1px solid"><%=reportStgVb.getDataColumn5()%></td>
 		<%}%>
 	</tr>
 	<tr>
 		<td style="text-align: left;border-right: 1px solid;">Savings Deposits(Amount)</td>
 		<%for(int ctr = 0;ctr < size;ctr++){
 			ReportStgVb reportStgVb = (ReportStgVb)arrListMain.get(ctr);
 		%>
 		<td style="text-align: right;border-right: 1px solid"><%=reportStgVb.getDataColumn6()%></td>
 		<%}%>
 	</tr>
 	<tr>
 	<td style="text-align: left;border-right: 1px solid;">Current Deposits(Count)</td>
 		<%for(int ctr = 0;ctr < size;ctr++){
 			ReportStgVb reportStgVb = (ReportStgVb)arrListMain.get(ctr);
 		%>
 		<td style="text-align: right;border-right: 1px solid"><%=reportStgVb.getDataColumn7()%></td>
 		<%}%>
 	</tr>
 	<tr>
 	<td style="text-align: left;border-right: 1px solid;">Current Deposits(Amount)</td>
 		<%for(int ctr = 0;ctr < size;ctr++){
 			ReportStgVb reportStgVb = (ReportStgVb)arrListMain.get(ctr);
 		%>
 		<td style="text-align: right;border-right: 1px solid"><%=reportStgVb.getDataColumn8()%></td>
 		<%}%>
 	</tr>
 	<tr>
 	<td style="text-align: left;border-right: 1px solid;">Dormant Deposits(Count)</td>
 	<%for(int ctr = 0;ctr < size;ctr++){
 			ReportStgVb reportStgVb = (ReportStgVb)arrListMain.get(ctr);
 		%>
 		<td style="text-align: right;border-right: 1px solid"><%=reportStgVb.getDataColumn9()%></td>
 		<%}%>
 	</tr>
 	<tr>
 	<td style="text-align: left;border-right: 1px solid;">Dormant Deposits(Amount)</td>
 	<%for(int ctr = 0;ctr < size;ctr++){
 			ReportStgVb reportStgVb = (ReportStgVb)arrListMain.get(ctr);
 		%>
 		<td style="text-align: right;border-right: 1px solid"><%=reportStgVb.getDataColumn10()%></td>
 		<%}%>
 	</tr>
 	<tr>
 	<td style="text-align: left;border-right: 1px solid;">Current Accounts Nil(Count)</td>
 	<%for(int ctr = 0;ctr < size;ctr++){
 			ReportStgVb reportStgVb = (ReportStgVb)arrListMain.get(ctr);
 		%>
 		<td style="text-align: right;border-right: 1px solid"><%=reportStgVb.getDataColumn11()%></td>
 		<%}%>
 	</tr>
 	<tr>
 	<td style="text-align: left;border-right: 1px solid;">Savings Accounts Nil(Count)</td>
 	<%for(int ctr = 0;ctr < size;ctr++){
 			ReportStgVb reportStgVb = (ReportStgVb)arrListMain.get(ctr);
 		%>
 		<td style="text-align: right;border-right: 1px solid"><%=reportStgVb.getDataColumn12()%></td>
 		<%}%>
 	</tr>
 	</tbody>
 	</table>
<style type="text/css">
.white_overlaycontent{
	margin:0 auto !important;
}
.wowwindow-controlbar{
	width:100% !important;
	padding:0px !important;
}
.wowwindow-title{
	margin-left:5px;
}
#dddd {
	display:table-cell;
	vertical-align:middle;
	text-align:center;
	margin:auto;
}
#tbcon{
   color: #e3853a;
   float: right;
}
#Exp4 > td,#Exp9 > td{
	cursor:none !important;
}
#Exp4{
	border-bottom:4px solid #DCE6F2 !important;
	color:#01B0F0 !important;
	font-weight:bold !important;
	cursor:none !important;
}
#Exp9{
	border-bottom:4px solid #DCE6F2 !important;
	color:#FF2A2A !important;
	font-weight:bold !important;
	cursor:none !important;
}
#dddd {
	display:table-cell;
	vertical-align:middle;
	text-align:center;
	margin:auto;
}
#tbbalcon{
    color: #a85126;
    margin-right: -420px;
    margin-top: -15px;
    position: fixed;
    right: 510px;
    top: 150px;
 }
 #SpireDepositAnalysis_wrapper > .dataTables_scroll {
  border-bottom:1px solid #000066 !important;
 }
#SpireDepositAnalysis_wrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner > table > thead > tr > th.ui-state-default, .ui-widget-content .ui-state-default, .ui-widget-header .ui-state-default{
	background-color:#000066 !important;
	background-image: none !important;
}
#DailyAsset{
    border-bottom:4px solid #000066 !important;
    color:#A85126 !important;
    font-weight:bold !important;
}
#SpireDepositAnalysis_wrapper > .dataTables_scroll > .dataTables_scrollBody{
	border-left:1px solid #000066 !important;
}
#SpireDepositAnalysis_wrapper > .dataTables_scroll > .dataTables_scrollHead{
 	background-color:#000066 !important;
}
#SpireDepositAnalysis_wrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner{
 	background-color:#000066 !important;
 	width:100% !important;
}
#SpireDepositAnalysis_wrapper{
 	width:100% !important;
}
#SpireDepositAnalysisDrillDown tbody tr td{
 	border: 1px solid #CCC !important;
}
#SpireDepositAnalysisDrillDown tbody tr.even {
    background-color: #f0f0f2 !important;
}
#commonOverlay{
	opacity:0.6 !important;
}
.slidingDiv{
	border:none !important;
	box-shadow: 5px 7px 0 0 #cccccc;
}
.grower {width:0; height:0; background:red; position:absolute; top:150px; left:150px;opacity: 0}
#dddd > table#SpireDepositAnalysis{ 
border:1px solid #000066;
}
#dddd > table#SpireDepositAnalysis thead th{
    background: #000066 !important;
} 
#SpireDepositAnalysisDrillDown_wrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner{
	    padding-left: 0px !important;
}
</style>
</div>
<%}%>
