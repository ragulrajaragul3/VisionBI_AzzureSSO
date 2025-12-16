<%@page import="java.math.RoundingMode"%>
<%@include file="taglib_includes.jsp"%> 
<%@page import="java.math.BigDecimal"%>
<%@page import="com.vision.util.ValidationUtil"%>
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
	String scaling ="";
	if(request.getAttribute("pageLoadValues") != null){
		arrListMain = (ArrayList)request.getAttribute("pageLoadValues");
		if (arrListMain != null && arrListMain.size()>0){
			RecCount=arrListMain.size();
			ReportStgVb Rvb = (ReportStgVb) arrListMain.get(RecCount-1);
			scaling =Rvb.getDdKeyFieldId();
			if(ValidationUtil.isValid(scaling) && scaling.equalsIgnoreCase("1")){
				scaling ="";
			}else if(ValidationUtil.isValid(scaling) && scaling.equalsIgnoreCase("1000")){
				scaling= "in Thousands";
			}else if(scaling!= "in Thousands"  && scaling !=""){ 
				scaling= "in Millions"; 
			}
		}	
	}
	String finTotal="";
	String finTotalExp="";
	BigDecimal total = new BigDecimal(0);  // Succeeds
	BigDecimal totalExp = new BigDecimal(0);  // Succeeds
	
%>
<%if(RecCount>0){%>	
	
<div class="slidingDiv" style="display: block;width:auto;">
<div id="panel2_header" class="widget-head">
	<div>
		<a class="ui-link" title="Click to close" onclick="closePerformingLoansDrillDownPanel();" href="#">
			<i class="fa fa-times" style="margin-top:2px;float:right;font-size:14px;color:#B0BDC3; margin-right: 4px;"></i>
		</a>
	</div>	
		<div id="widget-head-content" class="panel2_content">Performing Loans</div>
	</div>
	<table width="97" style=" margin: 0px auto; text-align: right; width: 97%;">
	<thead>
 	<tr>
		<td align="right" style="color: #ff7724 ; background-color: white; border: medium none ! important; font-weight: normal ! important;  width: 97%;" colspan="5"><%=scaling%>
		</td>
		</tr>
		</thead>
	</table>
	
<div id="dDrillDown">	
 <table class="gridView" id="demoPerformingLoansDrillDown" style="cursor:hand !important;" width="100%">
 	<thead>
 		<tr>
 			<th class="ui-state-default" style="text-align:center !important;border-right:1px solid #CCC !important;color:#FFF !important;"><message:message code="visionOUC" /></th>
 			<th class="ui-state-default" style="text-align:center !important;border-right:1px solid #CCC !important;color:#FFF !important;"><message:message code="visionSBU" /></th>
 			<th class="ui-state-default" style="text-align:center !important;border-right:1px solid #CCC !important;color:#FFF !important;"><message:message code="accountName" /></th>
 		    <th class="ui-state-default" style="text-align:center !important;border-right:1px solid #CCC !important;color:#FFF !important;"><message:message code="customerId" /></th>
 		    <th class="ui-state-default" style="text-align:center !important;border-right:1px solid #CCC !important;color:#FFF !important;"><message:message code="customerName" /></th>
 			<th class="ui-state-default" style="text-align:center !important;border-right:1px solid #CCC !important;color:#FFF !important;"><message:message code="ContractId" /></th>
 			<th class="ui-state-default" style="text-align:center !important;border-right:1px solid #CCC !important;color:#FFF !important;"><message:message code="BsGl" /></th>
 		    <th class="ui-state-default" style="text-align:center !important;border-right:1px solid #CCC !important;color:#FFF !important;"><message:message code="officeAccount" /></th>
   		    <th class="ui-state-default" style="text-align:center !important;border-right:1px solid #CCC !important;color:#FFF !important;">Int Rate</th>
 		    <th class="ui-state-default" style="text-align:center !important;border-right:1px solid #CCC !important;color:#FFF !important;"><message:message code="balances" /></th>
 
 		</tr>
 	</thead>
 	<tbody>
	 	 <% 
			NumberFormat formatter = NumberFormat.getInstance(new Locale("en_US"));
	 	 	for (Ctr = 0; Ctr < arrListMain.size()-1; Ctr++){
	     	   widgetVb = (ReportStgVb) arrListMain.get(Ctr);
	     	  if(!widgetVb.getDataColumn14().contains("#")){
			        String mtd4=widgetVb.getDataColumn14().trim();
					BigDecimal catSumMtd = new BigDecimal(mtd4.replaceAll(",", ""));
					total= total.add(catSumMtd);
					  finTotal=  formatter.format(total);
					  if("0".equalsIgnoreCase(finTotal)){
						  finTotal="0.00";  
						  }
		        }
	     %>
	     <tr <%if((Ctr==4) || (Ctr==9)){%>  id="ExpAssetDrillDown<%=Ctr%>" <%}else{%> id="<%=Ctr%>"<%}%> class="<%=arrListMain.size()-1%>" >
		     <td style="border-right:1px solid #CCC;text-align:left !important;"><%=widgetVb.getDataColumn5()%></td>
		     <td style="border-right:1px solid #CCC;text-align:left !important;"><%=widgetVb.getDataColumn6()%></td>
		     <td style="border-right:1px solid #CCC;text-align:left !important;"><%=widgetVb.getDataColumn7()%></td>
	         <td style="border-right:1px solid #CCC;text-align:left !important;"><%=widgetVb.getDataColumn8()%></td>
	         <td style="border-right:1px solid #CCC;text-align:left !important;"><%=widgetVb.getDataColumn9()%></td>
	     	 <td style="border-right:1px solid #CCC;text-align:left !important;"><%=widgetVb.getDataColumn10()%></td>
	     	 <td style="border-right:1px solid #CCC;text-align:left !important;"><%=widgetVb.getDataColumn11()%></td>
	     	 <td style="border-right:1px solid #CCC;text-align:left !important;"><%=widgetVb.getDataColumn12()%></td>
	     	 <td style="border-right:1px solid #CCC;text-align:right !important;"><%=widgetVb.getDataColumn13()%> %</td>
	     	 <td style="border-right:1px solid #CCC;text-align:right !important;"><%=widgetVb.getDataColumn14()%></td>
		 </tr>
		 <%}%>
		 <tr>
	     	 <td style="border-right:1px solid #CCC;text-align:left !important;font-weight:bold;"><message:message code="total" /></td>
	         <td style="border-right:1px solid #99BAE3;text-align:right !important;font-weight:bold !important;color: #ff7724 !important;"></td>
	         <td style="border-right:1px solid #99BAE3;text-align:right !important;font-weight:bold !important;color: #ff7724 !important;"></td>
	         <td style="border-right:1px solid #99BAE3;text-align:right !important;font-weight:bold !important;color: #ff7724 !important;"></td>
	         <td style="border-right:1px solid #99BAE3;text-align:right !important;font-weight:bold !important;color: #ff7724 !important;"></td>
	         <td style="border-right:1px solid #99BAE3;text-align:right !important;font-weight:bold !important;color: #ff7724 !important;"></td>
	         <td style="border-right:1px solid #99BAE3;text-align:right !important;font-weight:bold !important;color: #ff7724 !important;"></td>
	         <td style="border-right:1px solid #99BAE3;text-align:right !important;font-weight:bold !important;color: #ff7724 !important;"></td>
	         <td style="border-right:1px solid #99BAE3;text-align:right !important;font-weight:bold !important;color: #ff7724 !important;"></td>
	         <td style="border-right:1px solid #99BAE3;text-align:right !important;font-weight:bold !important;color: #ff7724 !important;"><%=finTotal%></td>
		 </tr>  
 	</tbody>
 	</table>

<style type="text/css">
.widget-head h3 {
    color: #000 !important;
    padding: 2px 7px;
    font-size: 16px;
    float:left;
}
#dDrillDown {
	vertical-align:middle;
	text-align:center;
	margin-right:10px;
	margin-left:10px;
}
#tbcon{
   color: #e3853a;
   float: right;
}
#ExpAssetDrillDown4 > td,#ExpAssetDrillDown9 > td{
	cursor:none !important;
}
#demoPerformingLoansDrillDown_wrapper > .dataTables_scroll > .dataTables_scrollHead
{
 	background-color:#CCC !important;
 	/*border: 1px solid rgb(36,64,98) !important;*/
}
#demoPerformingLoansDrillDown_wrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner > table > thead > tr > th.ui-state-default, .ui-widget-content .ui-state-default, .ui-widget-header .ui-state-default{
 	/* background-color:#CCC !important; */
 	background-color:#ff7724 !important;
 	background-image: none !important;
}
#demoPerformingLoansDrillDown_wrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner{
 	background-color:#CCC !important;
 	/*width:100% !important;*/
}
#demoPerformingLoansDrillDown_wrapper{
 	border: 1px solid #CCC !important;
 	border-right: 1px solid #CCC !important;
}
#demoPerformingLoansDrillDown table.gridView tbody th, table.gridView tbody td{
	padding:2px 10px !important;
}
#demoPerformingLoansDrillDown tbody tr.even {
    background-color: #ffe7d8 !important;
}
#demoPerformingLoansDrillDown_wrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner{
	    padding-left: 0px !important;
	}
</style>
</div>
</div>
<%}%>