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
	int Ctr1 = 9;
%>
<%if(RecCount>0){%>
	
<div id="dddd">
 <table class="gridView" id="demo2" style="cursor:hand !important;width:100% !important;margin: auto; text-align: center;" width="60%" >
 	<thead>
 		<tr>
 			<th class="ui-state-default" style="text-align:center !important;"></th>
 			<th class="ui-state-default" style="text-align:center !important;"><message:message code="branch" /></th>
	 		<th class="ui-state-default" style="text-align:center !important;"><message:message code="netIncome" /></th>
 		</tr>
 	</thead>
 	<tbody>
 	 <% for (Ctr = 0; Ctr < arrListMain.size(); Ctr++){
        widgetVb = (ReportStgVb) arrListMain.get(Ctr);
    %>
     <tr data-name="<%=widgetVb.getDataColumn1()%>" data-title="<%=widgetVb.getDataColumn2()%>" <%if((Ctr==4) || (Ctr==9)){%>  id="Top<%=Ctr%>" <%}else{%> id="<%=Ctr%>"<%}%> class="<%=arrListMain.size()-1%>" >
     	<td style="text-align:left !important;text-align:center !important;border-right:1px solid #CCC!important;">
     	<%if(Ctr<=4){%> 
     	 	 <img class="imgRed"  src="images/green<%=Ctr%>.png"/></td>
     	 <%}else{ 
     	 %>
     	 	<img class="imgRed" src="images/red<%=Ctr1%>.png"/></td>
     	 <%} %>	 	 
	     <td style="cursor:pointer !important;text-align:left !important;border-right:1px solid #CCC!important;color:#238C79 !important;" onClick="fnBranchTopBottomPop(this);"><%=widgetVb.getDataColumn2()%></td>
	     <td style="cursor:pointer !important;text-align:right !important;color:#238C79 !important;" onClick="fnBranchTopBottomPop(this);"><%=widgetVb.getDataColumn3()%></td>
	 </tr>
	  <%if(Ctr>=5)Ctr1--;}%>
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
#Top4{
    border-bottom:4px solid #FE7E83 !important;
    color:#A85126 !important;
}
#Top9{
	border-bottom:4px solid #FE7E83 !important;
	color:#A85126 !important;
}
#demo2_wrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner > table > thead > tr > th.ui-state-default, .ui-widget-content .ui-state-default, .ui-widget-header .ui-state-default{
	background-color:#FE7E83 !important;
	background-image: none !important;
}
table.gridView tbody td img{
	margin:0px !important;
}
#demo2_wrapper{
	border-right: 1px solid #CE7764 !important;
}
#demo2_wrapper > .dataTables_scroll > .dataTables_scrollBody{
	border-left:1px solid #CE7764 !important;
	border-bottom:1px solid #FE7E83 !important;
}
#demo2_wrapper > .dataTables_scroll > .dataTables_scrollHead{
 	background-color:#FE7E83 !important;
}
#demo2_wrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner{
 	background-color:#FE7E83 !important;
 	width:100% !important;
}
#demo2_wrapper{
 	width:60% !important;
}
table#demo2 tbody th,
table#demo2 tbody td {
  padding: 2px 10px;
}
#demo2DrillDown tbody tr td{
 	border: 1px solid #CCC !important;
}
#demo2DrillDown tbody tr.even {
    background-color: #f0f0f2 !important;
}
/********* For Export Trick *********/
#dddd > table#demo2{
border:1px solid #FE7E83;
}
#dddd > table#demo2 thead th{
    background:#FE7E83 !important;
}
</style>
</div>	
<%}%>