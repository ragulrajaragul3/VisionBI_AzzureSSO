<%@page import="com.vision.util.ValidationUtil"%>
<%@include file="taglib_includes.jsp"%> 
<%@page import="com.vision.util.Constants"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@include file="taglib_includes.jsp" %>
<%@page import="com.vision.wb.WidgetWb"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.vb.ReportStgVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<%	/* JSP Variables Initialisation */
	int Ctr =0;
	int RecCount=0;
	String date1 = null;
  	String date2 = null;
	ArrayList<ReportStgVb> dataTable2AC  = null;
	HttpSession httpses       = request.getSession();
	ReportStgVb widgetVb = null;
	ReportStgVb arrListwidgetReport = null;
	if(request.getAttribute("pageLoadValues") != null){
		dataTable2AC = (ArrayList)request.getAttribute("pageLoadValues");
		if (dataTable2AC != null && dataTable2AC.size()>0){
			RecCount=dataTable2AC.size();
		}	
	}
%>
<%if(RecCount>0){%>
<div id="dddd">
<table width="120%"  class="intAssetCls"  style=" margin: 0px auto; text-align: right; width: 100%;">
	<thead>
 	<tr>
		<td align="right" style="color: brown ; background-color: white; border: medium none ! important; font-weight: normal ! important;  width: 80%;" colspan="4"><message:message code="inThousands" />
		</td>
	</tr>
	</thead>
</table>
<table class="gridView" id="demoBranchPerfomance" style="cursor:hand !important;width:80% !important;margin: auto; text-align: center;" >
 	 <thead>
   		<tr>
	 		<th class="ui-state-default" style="text-align:center !important;color:#fff !important;"><message:message code="mgtLines"/></th>
	 		<th class="ui-state-default" style="text-align:center !important;color:#fff !important;">CD - PD</th>
	 		<th class="ui-state-default" style="text-align:center !important;color:#fff !important;"><message:message code="YTD" /> <message:message code="actual" /></th>
	 		<th class="ui-state-default" style="text-align:center !important;color:#fff !important;"><message:message code="budget"/></th>
	 		<th class="ui-state-default" style="text-align:center !important;color:#fff !important;"><message:message code="var" /></th>
	 		<th class="ui-state-default" style="text-align:center !important;color:#fff !important;"><message:message code="FY"/> <message:message code="budget"/></th>
 		</tr>
 	</thead>
 	<tbody>
 	 <% for (ReportStgVb reportsStgVb : dataTable2AC){
    %>
     <tr class="<%=dataTable2AC.size()-1%>"  <%if(Ctr%2 ==0){%> id="branch2" <%}else{%> id="branch1"<%}%>>
	     <td <%if("Total Financing".equalsIgnoreCase(reportsStgVb.getDataColumn1().trim()) || "Total Deposits".equalsIgnoreCase(reportsStgVb.getDataColumn1().trim())){%> style="font-weight:bold;color:brown;text-align:left !important;border;border-bottom:1px solid brown;border-top:1px solid brown;background-color: #e2f3fb;" <%}else{%> style="text-align:left !important;" <%}%> ><%=reportsStgVb.getDataColumn1()%></td>
	     <td <%if("Total Financing".equalsIgnoreCase(reportsStgVb.getDataColumn1().trim()) || "Total Deposits".equalsIgnoreCase(reportsStgVb.getDataColumn1().trim())){%> style="font-weight:bold;color:brown;text-align:right !important;border-bottom:1px solid brown;border-top:1px solid brown;background-color: #e2f3fb;" <%}else{%> style="text-align:right !important;" <%}%>><%=ValidationUtil.isValid(reportsStgVb.getDataColumn2())?reportsStgVb.getDataColumn2():""%></td>
	     <td <%if("Total Financing".equalsIgnoreCase(reportsStgVb.getDataColumn1().trim()) || "Total Deposits".equalsIgnoreCase(reportsStgVb.getDataColumn1().trim())){%> style="font-weight:bold;color:brown;text-align:right !important;border-bottom:1px solid brown;border-top:1px solid brown;background-color: #e2f3fb;" <%}else{%> style="text-align:right !important;" <%}%>><%=ValidationUtil.isValid(reportsStgVb.getDataColumn3())?reportsStgVb.getDataColumn3():""%></td>
	     <td <%if("Total Financing".equalsIgnoreCase(reportsStgVb.getDataColumn1().trim()) || "Total Deposits".equalsIgnoreCase(reportsStgVb.getDataColumn1().trim())){%> style="font-weight:bold;color:brown;text-align:right !important;border-bottom:1px solid brown;border-top:1px solid brown;background-color: #e2f3fb;" <%}else{%>  style="text-align:right !important;" <%}%> ><%=ValidationUtil.isValid(reportsStgVb.getDataColumn4())?reportsStgVb.getDataColumn4()+"":""%></td>
		 <td <%if("Total Financing".equalsIgnoreCase(reportsStgVb.getDataColumn1().trim()) || "Total Deposits".equalsIgnoreCase(reportsStgVb.getDataColumn1().trim())){%> style="font-weight:bold;color:brown;text-align:right !important;border-bottom:1px solid brown;border-top:1px solid brown;background-color: #e2f3fb;" <%}else{%>  style="text-align:right !important;" <%}%> ><%=ValidationUtil.isValid(reportsStgVb.getDataColumn5())?reportsStgVb.getDataColumn5()+"":""%></td>
		 <td <%if("Total Financing".equalsIgnoreCase(reportsStgVb.getDataColumn1().trim()) || "Total Deposits".equalsIgnoreCase(reportsStgVb.getDataColumn1().trim())){%> style="font-weight:bold;color:brown;text-align:right !important;border-bottom:1px solid brown;border-top:1px solid brown;background-color: #e2f3fb;" <%}else{%>  style="text-align:right !important;" <%}%> ><%=ValidationUtil.isValid(reportsStgVb.getDataColumn6())?reportsStgVb.getDataColumn6()+"":""%></td>	 
	 </tr>
	  <%Ctr++;}%>
 	</tbody>
 	</table>
<style type="text/css">
#dddd {
	display:table-cell;
	vertical-align:middle;
	text-align:center;
	margin:auto;
}
div#demoBranchPerfomance_wrapper{
	border-right:0px !important;
}
#branch2{
	background-color:#f3fafd !important;
}
#branch1{
	/* background-color:#e2f3fb !important; */
	background-color:#f3fafd !important;
}
#tbbalcon{
    color: #a85126;
    margin-right: -420px;
    margin-top: -15px;
    position: fixed;
    right: 510px;
    top: 150px;
}
table#demoBranchPerfomance tbody td{
	font-size:11px !important;
	border-right:0px solid brown !important;
}
#demoBranchPerfomance_wrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner > table > thead > tr > th.ui-state-default, .ui-widget-content .ui-state-default, .ui-widget-header .ui-state-default{
	background-color:brown !important;
	background-image: none !important;
	font-size:12px !important;
 	font-weight:normal;
 	height:20px !important;
}
#demoBranchPerfomance_wrapper > .dataTables_scroll > .dataTables_scrollHead{
 	background-color:#76943c !important;
}
#demoBranchPerfomance_wrapper > .dataTables_scroll > .dataTables_scrollBody{
	border:1px solid brown !important;
}
#demoBranchPerfomance_wrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner{
 	background-color:brown !important;
 	width:100% !important;
}
/* #demoBranchPerfomance_wrapper{
 	width:80% !important;
} */
/********* For Export Trick *********/
#dddd > table#demoBranchPerfomance{
border:1px solid brown;
}
#dddd > table#demoBranchPerfomance thead th{
    background: brown !important;
} 
</style>
</div>	
<%}%>