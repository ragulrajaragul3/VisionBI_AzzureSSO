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
<table width="100%"  class="intAssetCls"  style=" margin: 0px auto; text-align: right; width: 95%;">
	<thead>
 	<tr>
		<td align="right" style="color: #B2A2C6 ; background-color: white; border: medium none ! important; font-weight: normal ! important;  width: 100%;" colspan="4"><message:message code="inThousands" />
		</td>
		</tr>
		</thead>
	</table>
<table class="gridView" id="demoDepositBorrowings" style="cursor:hand !important;width:80% !important;margin: auto; text-align: center;" width="100%" >
 	 <thead>
 	 <% for (Ctr = 0; Ctr < 1; Ctr++){
      			  widgetVb = (ReportStgVb) dataTable2AC.get(Ctr);
      			  date1 = widgetVb.getDataColumn10();
      			  date2 = widgetVb.getDataColumn11();
 	 } %>
   			 
 		<tr style="height: 25px !important;">
	 		<th class="ui-state-default" style="text-align:center !important;color:black !important;border-right:1px solid #FFF !important;font-size: 14px !important"><message:message code="mgtLines" /></th>
	 		<th class="ui-state-default" style="text-align:center !important;color:black !important;border-right:1px solid #FFF !important;font-size: 14px !important"><message:message code="actual" /></th>
	 		<th class="ui-state-default" style="text-align:center !important;color:black !important;border-right:1px solid #FFF !important;font-size: 14px !important"><message:message code="budget" /></th>
	 		<th class="ui-state-default" style="text-align:center !important;color:black !important;border-right:1px solid #FFF !important;font-size: 14px !important"><message:message code="var" /> %</th>
 		</tr>
 		<%-- <tr>
 			<th class="ui-state-default" style="text-align:center !important;color:black !important;border-right:1px solid #FFF !important;"><%=date1%></th>
	 		<th class="ui-state-default" style="text-align:center !important;color:black !important;border-right:1px solid #FFF !important;"><%=date2%></th>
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
     <tr class="<%=dataTable2AC.size()-1%>"  <%if(Ctr%2 ==0){%> id="depositBor2" <%}else{%> id="depositBorwing"<%}%>>
	     <td <%if("Deposits".equalsIgnoreCase(reportsStgVb.getDataColumn1()) || "Borrowings".equalsIgnoreCase(reportsStgVb.getDataColumn1())){%> style="font-weight:bold;color:maroon;text-align:left !important;padding-top: 3px;padding-bottom: 3px;" <%}else{%> style="text-align:left !important;padding-top: 3px;padding-bottom: 3px;" <%}%> ><%=reportsStgVb.getDataColumn1()%></td>
	     <td <%if("Deposits".equalsIgnoreCase(reportsStgVb.getDataColumn1()) || "Borrowings".equalsIgnoreCase(reportsStgVb.getDataColumn1())){%> style="font-weight:bold;color:maroon;text-align:right !important;padding-top: 3px;padding-bottom: 3px;" <%}else{%> style="text-align:right !important;padding-top: 3px;padding-bottom: 3px;" <%}%>><%=ValidationUtil.isValid(reportsStgVb.getDataColumn2())?reportsStgVb.getDataColumn2():""%></td>
	     <td <%if("Deposits".equalsIgnoreCase(reportsStgVb.getDataColumn1()) || "Borrowings".equalsIgnoreCase(reportsStgVb.getDataColumn1())){%> style="font-weight:bold;color:maroon;text-align:right !important;padding-top: 3px;padding-bottom: 3px;" <%}else{%> style="text-align:right !important;padding-top: 3px;padding-bottom: 3px;" <%}%>><%=ValidationUtil.isValid(reportsStgVb.getDataColumn3())?reportsStgVb.getDataColumn3():""%></td>
	     <td <%if("Deposits".equalsIgnoreCase(reportsStgVb.getDataColumn1()) || "Borrowings".equalsIgnoreCase(reportsStgVb.getDataColumn1())){%> style="font-weight:bold;color:maroon;text-align:right !important;padding-top: 3px;padding-bottom: 3px;" <%}else{%> style="text-align:right !important;padding-top: 3px;padding-bottom: 3px;" <%}%>><%=ValidationUtil.isValid(reportsStgVb.getDataColumn4())?reportsStgVb.getDataColumn4():""%></td>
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
div#demoDepositBorrowings_wrapper{
	border-right:0px !important;
}
#depositBor2{
	background-color:#E7DFE8 !important;
}
#depositBorwing{
	background-color:#CBC1DA !important;
}
#tbbalcon{
    color: #a85126;
    margin-right: -420px;
    margin-top: -15px;
    position: fixed;
    right: 510px;
    top: 150px;
}
table#demoDepositBorrowings tbody td{
	font-size:12px !important;
	/* border-right:1px solid #B2A2C6 !important; */
}
#demoDepositBorrowings_wrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner > table > thead > tr > th.ui-state-default, .ui-widget-content .ui-state-default, .ui-widget-header .ui-state-default{
	background-color:#B2A2C6 !important;
	background-image: none !important;
	font-size:12px !important;
 	font-weight:bold;
 	height:20px !important;
}
#demoDepositBorrowings_wrapper > .dataTables_scroll > .dataTables_scrollHead{
 	background-color:#76943c !important;
}
#demoDepositBorrowings_wrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner{
 	background-color:#B2A2C6 !important;
 	width:100% !important;
}
#demoDepositBorrowings_wrapper{
 	width:95% !important;
}
/********* For Export Trick *********/
#dddd > table#demoDepositBorrowings{
border:1px solid #B2A2C6;
}
#dddd > table#demoDepositBorrowings thead th{
    background: #B2A2C6 !important;
} 
</style>
</div>	
<%}%>