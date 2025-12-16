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
	int Ctr =0;
	int RecCount=0;
	ArrayList arrListMain  = null;
	HttpSession httpses       = request.getSession();
	ReportStgVb widgetVb = null;
	ReportStgVb arrListwidgetReport = null;
	if(request.getAttribute("pageLoadValues") != null){
		arrListMain = (ArrayList)request.getAttribute("pageLoadValues");
		if (arrListMain != null && arrListMain.size()>0){
			RecCount=arrListMain.size();
		}	
	}
%>
<%if(RecCount>0){%>
	
<div id="dddd">
 <table class="gridView" id="demoMostExpensive" style="cursor:hand !important;width:100% !important;margin: auto; text-align: center;" width="60%" >
 	<thead>
 		<tr>
 			<th class="ui-state-default" style="text-align:center !important;"></th>
 			<th class="ui-state-default" style="text-align:center !important;"><message:message code="branch" /></th>
	 		<th class="ui-state-default" style="text-align:center !important;"><message:message code="expenses" /></th>
 		</tr>
 	</thead>
 	<tbody>
 	 <% for (Ctr = 0; Ctr < arrListMain.size(); Ctr++){
        widgetVb = (ReportStgVb) arrListMain.get(Ctr);
    %>
     <tr <%if((Ctr==4) || (Ctr==9)){%>  id="MostExp<%=Ctr%>" <%}else{%> id="<%=Ctr%>"<%}%> class="<%=arrListMain.size()-1%>" >
     	  <td style="text-align:left !important;text-align:center !important;border-right:1px solid #CCC!important;">
	     	 <img class="" src="images/red<%=Ctr%>.png" width="12px" height="12px"/></td>
	     <td style="text-align:left !important;cursor:pointer;border-right:1px solid #CCC!important;color:#000  !important;" onClick="fnDrillDownMostExpensiveBranches(this,'<%=widgetVb.getDataColumn3()%>','<%=widgetVb.getDataColumn1()%>');"><%=widgetVb.getDataColumn1()%></td>
	     <td style="text-align:right !important;cursor:pointer;color:#000  !important;" onClick="fnDrillDownMostExpensiveBranches(this,'<%=widgetVb.getDataColumn3()%>','<%=widgetVb.getDataColumn1()%>');"><%=widgetVb.getDataColumn2()%></td>
	 </tr>
	  <%}%>
 	</tbody>
 	</table>
<style type="text/css">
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
#MostExp9{
	border-bottom:4px solid #FFCC00 !important;
	color:#A85126 !important;
}
#demoMostExpensive_wrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner > table > thead > tr > th.ui-state-default, .ui-widget-content .ui-state-default, .ui-widget-header .ui-state-default{
	background-color:#FFCC00 !important;
	background-image: none !important;
	color:#000;
}
table.gridView tbody td img{
	margin:0px !important;
}
#demoMostExpensive_wrapper{
	border-right: 1px solid #FFCC00 !important;
}
#demoMostExpensive_wrapper > .dataTables_scroll > .dataTables_scrollBody{
	border-left:1px solid #FFCC00 !important;
	border-bottom:1px solid #FFCC00 !important;
}
#demoMostExpensive_wrapper > .dataTables_scroll > .dataTables_scrollHead{
 	background-color:#FFCC00 !important;
}
#demoMostExpensive_wrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner{
 	background-color:#FFCC00 !important;
 	width:100% !important;
}
#demoMostExpensive_wrapper{
 	width:60% !important;
}
table#demoMostExpensive tbody th, table#demoMostExpensive tbody td{
  padding: 2px 10px;
}
/********* For Export Trick *********/
#dddd > table#demoMostExpensive{
border:1px solid #FFCC00;
}
#dddd > table#demoMostExpensive thead th{
    background:#FFCC00 !important;
    color:#000;
}
</style>
</div>	
<%}%>