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

 <table class="gridView" id="demo1" style="cursor:hand !important;width:100% !important;margin: auto; text-align: center;" width="60%" >
 	<thead>
 		<tr>
	 		<th class="ui-state-default" style="text-align:center !important;"></th>
	 		<th class="ui-state-default" style="text-align:center !important;"><message:message code="branch" /></th>
	 		<th class="ui-state-default" style="text-align:center !important;"><message:message code="efficiency" /></th>
 		</tr>
 	</thead>
 	<tbody>
 	 <%
 	 	for (Ctr = 0; Ctr < arrListMain.size(); Ctr++){
        	widgetVb = (ReportStgVb) arrListMain.get(Ctr);
    %>
     <tr  id="<%=Ctr%>" class="<%=arrListMain.size()-1%>" >
	     <td style="text-align:left !important;"><%=RecCount%></td>
	     <td style="text-align:left !important;cursor:pointer;" onClick="fnDrillDownBranchEfficiency(this,'<%=widgetVb.getDataColumn1()%>','<%=widgetVb.getDataColumn2()%>');"><%=widgetVb.getDataColumn2()%></td>
	     <td style="text-align:right !important;cursor:pointer;" onClick="fnDrillDownBranchEfficiency(this,'<%=widgetVb.getDataColumn1()%>','<%=widgetVb.getDataColumn2()%>');"><%=widgetVb.getDataColumn3()%>%</td>
	     
	 </tr>
	  <% RecCount++;
	  }%>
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
#demo1_wrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner > table > thead > tr > th.ui-state-default, .ui-widget-content .ui-state-default, .ui-widget-header .ui-state-default{
	background-color:indigo !important;
	background-image: none !important;
}
#Branch9{
	border-bottom:4px solid indigo !important;
	color:#A85126 !important;
	font-weight:bold !important;
}
#demo1_wrapper > .dataTables_scroll > .dataTables_scrollBody{
	border-left:1px solid indigo !important;
	border-bottom:1px solid indigo !important;
}
#demo1_wrapper > .dataTables_scroll > .dataTables_scrollHead{
 	background-color:indigo !important;
}
#demo1_wrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner{
 	background-color:indigo !important;
 	width:100% !important;
}
#demo1_wrapper{
 	width:60% !important;
 	border-bottom: 2px solid indigo !important;
    border-right: 1px solid indigo !important;
}
table#demo1 tbody th,
table#demo1 tbody td {
  padding: 2px 10px;
  border: 1px solid #CCC;
}
/********* For Export Trick *********/
#dddd > table#demo1{
	border:1px solid indigo;
}
#dddd > table#demo1 thead th{
    background:indigo !important;
}
</style>
</div>	
<%}%>