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
<table width="100%"  class="intInvestmentComp"  style=" margin: 0px auto; text-align: right; width: 80%;">
	<thead>
 	<tr>
		<td align="right" style="color: #B2A2C6 ; background-color: white; border: medium none ! important; font-weight: normal ! important;  width: 100%;" colspan="4"><message:message code="inMillions" />
		</td>
		</tr>
		</thead>
</table>
  <table class="gridView" id="demo9" style="cursor:hand !important;width:100% !important;margin: auto; text-align: center;" width="80%" >
 	<thead>
 		<tr>
	 		<th class="ui-state-default" style="text-align:center !important;height:25px;border-right: 1px solid #ccc !important;color:#FFF !important;"><message:message code="category" /></th>
	 		<% for (Ctr = 0; Ctr < 1; Ctr++){
      			  widgetVb = (ReportStgVb) arrListMain.get(Ctr);
   			 %>
	 		<th class="ui-state-default" style="text-align:center !important;height:25px;border-right: 1px solid #ccc !important;color:#FFF !important;"><%=widgetVb.getCaptionColumn1()%></th>
	 		<th class="ui-state-default" style="text-align:center !important;height:25px;border-right: 1px solid #ccc !important;color:#FFF !important;"><%=widgetVb.getCaptionColumn2()%></th>
	 		<%}%>
	 		<th class="ui-state-default" style="text-align:center !important;height:25px;color:#FFF !important;">% <message:message code="var" /></th>
 		</tr>
 	</thead>
 	<tbody>
 	 <% for (Ctr = 0; Ctr < arrListMain.size(); Ctr++){
        widgetVb = (ReportStgVb) arrListMain.get(Ctr);
    %>
     <tr class="<%=arrListMain.size()-1%>"  <%if(Ctr%2 ==0){%> id="Inv2" <%}else{%> id="Inv1"<%}%>>
	     <td style="text-align:left !important;cursor:pointer;" onClick="fnDrillDownInvestmentComposition(this,'<%=widgetVb.getDataColumn1()%>','<%=widgetVb.getDataColumn2()%>');"><%=widgetVb.getDataColumn2()%></td>
	     <td style="text-align:right !important;cursor:pointer;" onClick="fnDrillDownInvestmentComposition(this,'<%=widgetVb.getDataColumn1()%>','<%=widgetVb.getDataColumn2()%>');"><%=widgetVb.getDataColumn3()%></td>
	     <td style="text-align:right !important;cursor:pointer;" onClick="fnDrillDownInvestmentComposition(this,'<%=widgetVb.getDataColumn1()%>','<%=widgetVb.getDataColumn2()%>');"><%=widgetVb.getDataColumn4()%></td>
	     <td  <%if(widgetVb.getDataColumn5().contains("-")){ %> style="text-align:right !important;color:#fb1c1c !important;" <%}else{%>  style="text-align:right !important;color:#76943c !important;" <%}%> ><%=widgetVb.getDataColumn5()%></td>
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
#Inv2{
	background-color:#FFF !important;
}
#Inv1{
	background-color:#efecf3 !important;
}
#tbbalcon{
    color: #a85126;
    margin-right: -420px;
    margin-top: -15px;
    position: fixed;
    right: 510px;
    top: 150px;
 }
table#demo9 tbody th, table#demo9 tbody td{
 	white-space: nowrap;
 	font-size:12px !important;
}
#demo9_wrapper{
	border:1px solid #B2A2C6 !important;
}
#demo9_wrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner > table > thead > tr > th.ui-state-default, .ui-widget-content .ui-state-default, .ui-widget-header .ui-state-default{
	background-color:#B2A2C6 !important;
	background-image: none !important;
	font-size:14px !important;
 	font-weight:normal;
}
#demo9_wrapper > .dataTables_scroll > .dataTables_scrollHead{
 	background-color:#B2A2C6 !important;
}
#demo9_wrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner{
 	background-color:#B2A2C6 !important;
 	width:100% !important;
}
#demo9_wrapper{
 	width:80% !important;
}
/********* For Export Trick *********/
#dddd > table#demo9 thead th{
    background:#B2A2C6 !important;
    font-size:14px !important;
} 
</style>
</div>	
<%}%>