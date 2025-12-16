<%@page import="com.vision.util.ValidationUtil"%>
<%@include file="taglib_includes.jsp"%> 
<%@page import="com.vision.util.Constants"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@page import="com.vision.wb.WidgetWb"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.vb.ReportStgVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<%	/* JSP Variables Initialisation */
	int Ctr =0;
	int RecCount=1;
	ArrayList arrListMain  = null;
	ArrayList assetslst = new ArrayList();
 	ArrayList coflst = new ArrayList();
	HttpSession httpses       = request.getSession();
	ReportStgVb widgetVb = null;
	ReportStgVb widgetYieldVb = null;
	ReportStgVb widgetCofVb = null;
	ReportStgVb arrListwidgetReport = null;
	if(request.getAttribute("pageLoadValues") != null){
		arrListMain = (ArrayList)request.getAttribute("pageLoadValues");
		if (arrListMain != null && arrListMain.size()>0){
			//RecCount=arrListMain.size();
		}	
	}
%>
<%if(arrListMain.size()>0){%>

<div id="dddd">
 <table class="gridView" id="demoYtdCostOfFunds" style="cursor:hand !important;width:100% !important;margin: auto; text-align: center;">
 	<thead>
 		<tr>
	 		<th class="ui-state-default" style="text-align:center !important;color:#fff !important;font-weight:normal !important;font-size: 12px !important;width: 30%;"><message:message code="mgtLines"/></th>
	 		<th class="ui-state-default" style="text-align:center !important;color:#fff !important;font-weight:normal !important;border-right:1px solid #FFF !important;font-size: 12px !important;width: 20%;"><message:message code="yield%" /></th>
	 		<th class="ui-state-default" style="text-align:center !important;color:#fff !important;font-weight:normal !important;font-size: 12px !important;width: 30%;"><message:message code="mgtLines"/></th>
	 		<th class="ui-state-default" style="text-align:center !important;color:#fff !important;font-weight:normal !important;font-size: 12px !important;width: 20%;">COF % </th>
 		</tr>
 	</thead>
 	<tbody>
 	 <%
 	 for (Ctr = 0; Ctr < arrListMain.size(); Ctr++){
 	 	widgetVb = (ReportStgVb) arrListMain.get(Ctr);
 	 	if("YIELD".equalsIgnoreCase(widgetVb.getDataColumn1())){
 	 		assetslst.add(widgetVb);
 	 	}else{
 	 		coflst.add(widgetVb);
 	 	}
 	 }
 	 	for (Ctr = 0; Ctr < assetslst.size(); Ctr++){
        	widgetYieldVb = (ReportStgVb) assetslst.get(Ctr);
        	widgetCofVb = (ReportStgVb) coflst.get(Ctr);
        	
    %>
     <tr id="<%=Ctr%>" class="<%=arrListMain.size()-1%>" >
	     <td <%if("Total Funded Asset".equalsIgnoreCase(widgetYieldVb.getDataColumn2().trim())){%> style="font-weight:bold;color:#29ABE1;text-align:left !important;padding-top: 3px;padding-bottom: 3px;width: 30%;" <%}else{%> style="text-align:left !important;padding-top: 3px;padding-bottom: 3px;width: 30%;" <%}%> ><%=widgetYieldVb.getDataColumn2().trim()%></td>
	     <td <%if("Total Funded Asset".equalsIgnoreCase(widgetYieldVb.getDataColumn2().trim())){%> style="font-weight:bold;color:#29ABE1;text-align:right !important;padding-top: 3px;padding-bottom: 3px;border-right:1px solid #29ABE1" <%}else{%> style="text-align:right !important;padding-top: 3px;padding-bottom: 3px;border-right:1px solid #29ABE1;width: 20%;" <%}%>><%=ValidationUtil.isValid(widgetYieldVb.getDataColumn3())?widgetYieldVb.getDataColumn3().trim():""%></td>
	     <td <%if("Total Funded Liabilities".equalsIgnoreCase(widgetCofVb.getDataColumn2().trim())){%> style="font-weight:bold;color:#29ABE1;text-align:left !important;padding-top: 3px;padding-bottom: 3px;width: 30%;" <%}else{%> style="text-align:left !important;padding-top: 3px;padding-bottom: 3px;width: 30%;" <%}%> ><%=widgetCofVb.getDataColumn2().trim()%></td>
	     <td <%if("Total Funded Liabilities".equalsIgnoreCase(widgetCofVb.getDataColumn2().trim())){%> style="font-weight:bold;color:#29ABE1;text-align:right !important;padding-top: 3px;padding-bottom: 3px;width: 20%;" <%}else{%> style="text-align:right !important;padding-top: 3px;padding-bottom: 3px;width: 20%;" <%}%>><%=ValidationUtil.isValid(widgetCofVb.getDataColumn3())?widgetCofVb.getDataColumn3().trim():""%></td>
	 </tr>
	  <%
	  }%>
 	</tbody>
 	</table>

<style type="text/css">
#dddd {
	display:table-cell;
	vertical-align:middle;
	text-align:center;
	margin:auto;
	font-size : 11px !important;
}
#tbbalcon{
    color: #a85126;
    margin-right: -420px;
    margin-top: -15px;
    position: fixed;
    right: 510px;
    top: 150px;
 }
#demoYtdCostOfFunds_wrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner > table > thead > tr > th.ui-state-default, .ui-widget-content .ui-state-default, .ui-widget-header .ui-state-default{
	background-color:#29ABE1 !important;
	background-image: none !important;
}
#Branch9{
	border-bottom:4px solid #29ABE1 !important;
	color:#A85126 !important;
	font-weight:bold !important;
}
#demoYtdCostOfFunds_wrapper > .dataTables_scroll > .dataTables_scrollBody{
	border-left:1px solid #29ABE1 !important;
	border-bottom:0px solid #29ABE1 !important;
}
#demoYtdCostOfFunds_wrapper > .dataTables_scroll > .dataTables_scrollHead{
 	background-color:#29ABE1 !important;
}
#demoYtdCostOfFunds_wrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner{
 	background-color:#29ABE1 !important;
 	width:100% !important;
}
#demoYtdCostOfFunds_wrapper{
 	width:90% !important;
 	border-bottom: 1px solid #29ABE1 !important;
    border-right: 1px solid #29ABE1 !important;
}
table#demoYtdCostOfFunds tbody th,
table#demoYtdCostOfFunds tbody td {
  padding: 2px 10px;
}
/********* For Export Trick *********/
#dddd > table#demoYtdCostOfFunds{
border:1px solid #29ABE1;
}
#dddd > table#demoYtdCostOfFunds thead th{
    background:#29ABE1 !important;
}
</style>
</div>	
<%}%>