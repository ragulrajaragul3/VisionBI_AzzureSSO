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
		<td align="right" style="color: blue ; background-color: white; border: medium none ! important; font-weight: normal ! important;  width: 80%;" colspan="4"><message:message code="inThousands" />
		</td>
		</tr>
		</thead>
	</table>
<table class="gridView" id="demoNonFundedIncome" style="cursor:hand !important;width:80% !important;margin: auto; text-align: center;" >
 	 <thead>
 	 <% for (Ctr = 0; Ctr < 1; Ctr++){
      			  widgetVb = (ReportStgVb) dataTable2AC.get(Ctr);
      			  date1 = widgetVb.getDataColumn10();
      			  date2 = widgetVb.getDataColumn11();
 	 } %>
   		
   		<tr style="height: 23px !important;font-size: 12px !important;">
	 		<th class="ui-state-default" style="text-align:center !important;color:#fff !important;border-right:1px solid #FFF !important;"><message:message code="visionSBU"/></th>
	 		<th class="ui-state-default" style="text-align:center !important;color:#fff !important;border-right:1px solid #FFF !important;"><message:message code="actual" /></th>
	 		<th class="ui-state-default" style="text-align:center !important;color:#fff !important;border-right:1px solid #FFF !important;"><message:message code="budget" /></th>
	 		<th class="ui-state-default" style="text-align:center !important;color:#fff !important;border-right:1px solid #FFF !important;"><message:message code="var" /> %</th>
 		</tr>
 		<%-- <tr>
 			<th class="ui-state-default" style="text-align:center !important;color:#fff !important;border-right:1px solid #FFF !important;"><%=date1%></th>
	 		<th class="ui-state-default" style="text-align:center !important;color:#fff !important;border-right:1px solid #FFF !important;"><%=date2%></th>
 		</tr> --%>
 	</thead>
 	<tbody>
 	 <% for (ReportStgVb reportsStgVb : dataTable2AC){
			boolean negVal1 = false;
        	boolean negVal2 = false;
        	if(ValidationUtil.isValid(reportsStgVb.getDataColumn4()) && reportsStgVb.getDataColumn4().indexOf('-')>=0){
        		negVal2 = true;
        	}
    %>
     <tr class="<%=dataTable2AC.size()-1%>"  <%if(Ctr%2 ==0){%> id="nonFunded2" <%}else{%> id="nonFunded1"<%}%>>
	     <td <%if("Total".equalsIgnoreCase(reportsStgVb.getDataColumn1().trim())){%> style="font-weight:bold;color:#1b7faf;text-align:left !important;" <%}else{%> style="text-align:left !important;" <%}%> ><%=reportsStgVb.getDataColumn1()%></td>
	     <td <%if("Total".equalsIgnoreCase(reportsStgVb.getDataColumn1().trim())){%> style="font-weight:bold;color:#1b7faf;text-align:right !important;" <%}else{%> style="text-align:right !important;" <%}%>><%=ValidationUtil.isValid(reportsStgVb.getDataColumn2())?reportsStgVb.getDataColumn2():""%></td>
	     <td <%if("Total".equalsIgnoreCase(reportsStgVb.getDataColumn1().trim())){%> style="font-weight:bold;color:#1b7faf;text-align:right !important;" <%}else{%> style="text-align:right !important;" <%}%>><%=ValidationUtil.isValid(reportsStgVb.getDataColumn3())?reportsStgVb.getDataColumn3():""%></td>
	     <td <%if("Total".equalsIgnoreCase(reportsStgVb.getDataColumn1().trim())){%> style="font-weight:bold;color:#1b7faf;text-align:right !important;" <%}else if(negVal2){ %> style="text-align:right !important;color:#fb1c1c !important;" <%}else{%>  style="text-align:right !important;color:#1b7faf;" <%}%> ><%=ValidationUtil.isValid(reportsStgVb.getDataColumn4())?reportsStgVb.getDataColumn4()+"":""%></td>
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
div#demoNonFundedIncome_wrapper{
	border-right:0px !important;
}
#nonFunded2{
	background-color:#f3fafd !important;
}
#nonFunded1{
	background-color:#e2f3fb !important;
}
#tbbalcon{
    color: #a85126;
    margin-right: -420px;
    margin-top: -15px;
    position: fixed;
    right: 510px;
    top: 150px;
}
table#demoNonFundedIncome tbody td{
	font-size:12px !important;
	border-right:1px solid #1b7faf !important;
	
}
#demoNonFundedIncome_wrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner > table > thead > tr > th.ui-state-default, .ui-widget-content .ui-state-default, .ui-widget-header .ui-state-default{
	background-color:#1b7faf !important;
	background-image: none !important;
	font-size:12px !important;
 	font-weight:normal;
 	height:23px !important;
}
#demoNonFundedIncome_wrapper > .dataTables_scroll > .dataTables_scrollHead{
 	background-color:#76943c !important;
}
#demoNonFundedIncome_wrapper > .dataTables_scroll > .dataTables_scrollBody{
	border:1px solid #1b7faf !important;
}
#demoNonFundedIncome_wrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner{
 	background-color:#1b7faf !important;
 	width:100% !important;
}
/* #demoNonFundedIncome_wrapper{
 	width:80% !important;
} */
/********* For Export Trick *********/
#dddd > table#demoNonFundedIncome{
border:1px solid #1b7faf;
}
#dddd > table#demoNonFundedIncome thead th{
    background: #1b7faf !important;
} 
</style>
</div>	
<%}%>