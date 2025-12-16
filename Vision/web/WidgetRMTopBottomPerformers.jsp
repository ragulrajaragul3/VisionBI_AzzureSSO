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
 <table class="gridView" id="demoRM" style="cursor:hand !important;width:100% !important;margin: auto; text-align: center;" width="60%" >
 	<thead>
 		<tr>
 			<th class="ui-state-default" style="text-align:center !important;"></th>
 			<th class="ui-state-default" style="text-align:center !important;"><message:message code="relationshipManagers" /></th>
	 		<th class="ui-state-default" style="text-align:center !important;"><message:message code="netIncome" /></th>
 		</tr>
 	</thead>
 	<tbody>
 	 <% for (Ctr = 0; Ctr < arrListMain.size(); Ctr++){
        widgetVb = (ReportStgVb) arrListMain.get(Ctr);
    %>
     <tr <%if((Ctr==4) || (Ctr==9)){%>  id="TopRM<%=Ctr%>" <%}else{%> id="<%=Ctr%>"<%}%> class="<%=arrListMain.size()-1%>" >
     	  <td style="text-align:left !important;text-align:center !important;border-right:1px solid #CCC!important;">
	     	 <img src="images/arrow_<%=Ctr%>.png"/></td>
	     <td style="text-align:left !important;border-right:1px solid #CCC!important;cursor:pointer;color:#238C79 !important;" onClick="fnDrillDownRMTopBottomPerformers('<%=widgetVb.getDataColumn1()%>','<%=widgetVb.getDataColumn2()%>');"><%=widgetVb.getDataColumn2()%></td>
	     <td style="text-align:right !important;color:#238C79 !important;"><%=widgetVb.getDataColumn3()%></td>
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
#TopRM4{
    border-bottom:4px solid #80007E !important;
    color:#A85126 !important;
}
#TopRM9{
	border-bottom:4px solid #80007E !important;
	color:#A85126 !important;
}
#demoRM_wrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner > table > thead > tr > th.ui-state-default, .ui-widget-content .ui-state-default, .ui-widget-header .ui-state-default{
	background-color:#80007E !important;
	background-image: none !important;
}
table.gridView tbody td img{
	margin:0px !important;
}
#demoRM_wrapper{
	border-right: 1px solid #80007E!important;
}
#demoRM_wrapper > .dataTables_scroll > .dataTables_scrollBody{
	border-left:1px solid #80007E!important;
	border-bottom:1px solid #80007E !important;
}
#demoRM_wrapper > .dataTables_scroll > .dataTables_scrollHead{
 	background-color:#80007E !important;
}
#demoRM_wrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner{
 	background-color:#80007E !important;
 	width:100% !important;
}
#demoRM_wrapper{
 	width:60% !important;
}
/********* For Export Trick *********/
#dddd > table#demoRM{
border:1px solid #80007E;
}
#dddd > table#demoRM thead th{
    background: #80007E !important;
} 
</style>
</div>	
<%}%>