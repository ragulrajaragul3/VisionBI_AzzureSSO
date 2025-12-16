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
	HttpSession httpses       = request.getSession();
	ReportStgVb widgetVb = null;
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
<table width="120%"  class="intAssetCls"  style=" margin: 0px auto; text-align: right; width: 60%;margin-top: -4px">
	<thead>
 	<tr>
		<td align="right" style="color: #319A65 ; background-color: white; border: medium none ! important; font-weight: normal ! important;  width: 80%;" colspan="2"><message:message code="inThousands" />
		</td>
		</tr>
		</thead>
	</table>
 <table class="gridView" id="demoTop10Deposit" style="cursor:hand !important;width:100% !important;margin: auto; text-align: center;" width="60%" >
 	<thead>
 		<tr>
	 		<th class="ui-state-default" style="text-align:center !important;color:#fff !important;font-weight:normal !important;border-right:1px solid #FFF !important;font-size: 13px !important;"><message:message code="customerName"/></th>
	 		<th class="ui-state-default" style="text-align:center !important;color:#fff !important;font-weight:normal !important;border-right:1px solid #FFF !important;font-size: 13px !important;"><message:message code="amount" /></th>
 		</tr>
 	</thead>
 	<tbody>
 	 <%
 	 	for (Ctr = 0; Ctr < arrListMain.size(); Ctr++){
        	widgetVb = (ReportStgVb) arrListMain.get(Ctr);
    %>
     <tr  id="<%=Ctr%>" class="<%=arrListMain.size()-1%>" >
	     <td <%if("Top-10 Deposits".equalsIgnoreCase(widgetVb.getDataColumn1()) || "Total Deposits".equalsIgnoreCase(widgetVb.getDataColumn1()) || "% of Total Deposits".equalsIgnoreCase(widgetVb.getDataColumn1())){%> style="font-weight:bold;color:#319A65;text-align:left !important;padding-top: 3px;padding-bottom: 3px;" <%}else{%> style="text-align:left !important;padding-top: 3px;padding-bottom: 3px;" <%}%> ><%=widgetVb.getDataColumn1()%></td>
	     <td <%if("Top-10 Deposits".equalsIgnoreCase(widgetVb.getDataColumn1()) || "Total Deposits".equalsIgnoreCase(widgetVb.getDataColumn1()) || "% of Total Deposits".equalsIgnoreCase(widgetVb.getDataColumn1())){%> style="font-weight:bold;color:#319A65;text-align:right !important;padding-top: 3px;padding-bottom: 3px;" <%}else{%> style="text-align:right !important;padding-top: 3px;padding-bottom: 3px;" <%}%>><%=ValidationUtil.isValid(widgetVb.getDataColumn2())?widgetVb.getDataColumn2():""%></td>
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
	font-size : 10px !important;
}
#tbbalcon{
    color: #a85126;
    margin-right: -420px;
    margin-top: -15px;
    position: fixed;
    right: 510px;
    top: 150px;
 }
#demoTop10Deposit_wrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner > table > thead > tr > th.ui-state-default, .ui-widget-content .ui-state-default, .ui-widget-header .ui-state-default{
	background-color:#319A65 !important;
	background-image: none !important;
}
#Branch9{
	border-bottom:4px solid #319A65 !important;
	color:#A85126 !important;
	font-weight:bold !important;
}
#demoTop10Deposit_wrapper > .dataTables_scroll > .dataTables_scrollBody{
	border-left:1px solid #319A65 !important;
	border-bottom:0px solid #319A65 !important;
}
#demoTop10Deposit_wrapper > .dataTables_scroll > .dataTables_scrollHead{
 	background-color:#319A65 !important;
}
#demoTop10Deposit_wrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner{
 	background-color:#319A65 !important;
 	width:100% !important;
}
#demoTop10Deposit_wrapper{
 	width:60% !important;
 	border-bottom: 1px solid #319a65 !important;
    border-right: 1px solid #319a65 !important;
}
table#demoTop10Deposit tbody th,
table#demoTop10Deposit tbody td {
  padding: 2px 10px;
}
/********* For Export Trick *********/
#dddd > table#demoTop10Deposit{
border:1px solid #319A65;
}
#dddd > table#demoTop10Deposit thead th{
    background:#319A65 !important;
}
</style>
</div>	
<%}%>