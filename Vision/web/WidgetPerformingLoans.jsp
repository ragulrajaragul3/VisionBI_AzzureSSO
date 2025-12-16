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
<%-- <table width="95%" class="PerformingLoansCls" style=" margin: 0px auto; text-align: right; width: 95%;">
	<thead>
	 	<tr>
			<td colspan=5 style="text-align:right !important; color:#26bcf2; background-color:white;width:100%;font-weight: normal!important;"><message:message code="inMillions"/></td>
		</tr>
	</thead>
</table> --%>
<table class="gridView" id="demoPerformingLoans" style="cursor:hand !important;width:100% !important;margin: auto; text-align: center;" width="100%" >
 	 <thead>
 		<tr>
	 		<th class="ui-state-default" style="text-align:center !important;height:30px;color:#fff !important;"><message:message code="performanceClass"/></th>
	 		<th class="ui-state-default" style="text-align:center !important;height:30px;color:#fff !important;">&nbsp;&nbsp;<message:message code="tenorDescription"/>&nbsp;&nbsp;</th>
	 		<th class="ui-state-default" style="text-align:center !important;height:30px;color:#fff !important;"><message:message code="noOfAccounts"/>&nbsp</th>
	 		<th class="ui-state-default" style="text-align:center !important;height:30px;color:#fff !important;"><message:message code="balances"/></th>
 		</tr>
 	</thead>
 	<tbody>
 	 <% for (ReportStgVb reportsStgVb : dataTable2AC){
			
    %>
     <tr class="<%=dataTable2AC.size()-1%>"  <%if(Ctr%2 ==0){%> id="depPerformingLoans22" <%}else{%> id="depPerformingLoans11"<%}%>>
	     <td style="text-align:left !important;" onClick="fnPerformingLoans(this,'<%=reportsStgVb.getDataColumn2()%>');"><%=ValidationUtil.isValid(reportsStgVb.getDataColumn1())?reportsStgVb.getDataColumn1():""%></td>
	     <td style="text-align:right !important;" onClick="fnPerformingLoans(this,'<%=reportsStgVb.getDataColumn2()%>');"><%=ValidationUtil.isValid(reportsStgVb.getDataColumn5())?reportsStgVb.getDataColumn5()+"":""%></td>
	     <td style="text-align:right !important;" onClick="fnPerformingLoans(this,'<%=reportsStgVb.getDataColumn2()%>');"><%=ValidationUtil.isValid(reportsStgVb.getDataColumn3())?reportsStgVb.getDataColumn3():""%></td>
	     <td style="text-align:right !important;" onClick="fnPerformingLoans(this,'<%=reportsStgVb.getDataColumn2()%>');"><%=ValidationUtil.isValid(reportsStgVb.getDataColumn4())?reportsStgVb.getDataColumn4()+"":""%></td>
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
div#demoPerformingLoans_wrapper{
	border-right:0px !important;
}
#depPerformingLoans22{
	background-color:#ffffff !important;
}
#depPerformingLoans11{
	background-color:#ffe7d8 !important;
}
#tbbalcon{
    color: #a85126;
    margin-right: -420px;
    margin-top: -15px;
    position: fixed;
    right: 510px;
    top: 150px;
}
table#demoPerformingLoans tbody td{
	font-size:14px !important;
	border-right:1px solid #ffe7d8 !important;
}
#demoPerformingLoans_wrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner > table > thead > tr > th.ui-state-default, .ui-widget-content .ui-state-default, .ui-widget-header .ui-state-default{
	background-color:#ff7724 !important;
	background-image: none !important;
	font-size:16px !important;
 	font-weight:normal;
 	height:25px !important;
}
#demoPerformingLoans_wrapper > .dataTables_scroll > .dataTables_scrollHead{
 	background-color:#76943c !important;
}
#demoPerformingLoans_wrapper > .dataTables_scroll > .dataTables_scrollBody{
	border:1px solid #ff7724 !important;
}
#demoPerformingLoans_wrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner{
 	background-color:#ff7724 !important;
 	width:100% !important;
}
#demoPerformingLoans_wrapper{
 	width:95% !important;
}
/********* For Export Trick *********/
#dddd > table#demoPerformingLoans{
border:1px solid #ff7724;
}
#dddd > table#demoPerformingLoans thead th{
    background: #ff7724 !important;
} 
</style>
</div>	
<%}%>