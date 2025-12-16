<%@page import="com.vision.util.ValidationUtil"%>
<%@include file="taglib_includes.jsp"%>
<%@page import="java.math.BigDecimal"%>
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
	String finTotal="";
	BigDecimal total = new BigDecimal(0);  // Succeeds
	String finTotal1="";
	BigDecimal total1= new BigDecimal(0);  // Succeeds
	String finTotal5="";
	BigDecimal total5= new BigDecimal(0);  // Succeeds
%>
<%if(RecCount>0){%>

<div id="dddd">
<!-- <table width="100%"  class=""  style=" margin: 0px auto; text-align: right; width: 75%;">
	<thead>
 	<tr>
		<td align="right" style="color:#00B2A4; background-color: white; border: medium none ! important; font-weight: normal ! important;  width: 100%;" colspan="4">in Thousands
		</td>
		</tr>
		</thead>
</table> -->
  <table class="gridView" id="demo10" style="cursor:hand !important;width:75% !important;margin: auto; text-align: center;">
 	<thead>
   		<tr style="height: 25px !important;font-size: 14px !important;">
	 		<th class="ui-state-default" style="text-align:center !important;border-right: 1px solid #FFF !important;color:#FFF !important;"><message:message code="category" /></th>
	 		<% for (Ctr = 0; Ctr < 1; Ctr++){
      			  widgetVb = (ReportStgVb) arrListMain.get(Ctr);
   			 %>
	 		<th class="ui-state-default" style="text-align:center !important;border-right: 1px solid #FFF !important;color:#FFF !important;"><%=widgetVb.getCaptionColumn1()%></th>
	 		<th class="ui-state-default" style="text-align:center !important;border-right: 1px solid #FFF !important;color:#FFF !important;"><%=widgetVb.getCaptionColumn2()%></th>
	 		<%}%>
	 		<th class="ui-state-default" style="text-align:center !important;color:#FFF !important;">Variance</th>
 		</tr>
 	</thead>
 	<tbody>
 	 <%
		NumberFormat formatter = NumberFormat.getInstance(new Locale("en_US"));
	 	for (Ctr = 0; Ctr < arrListMain.size(); Ctr++){
    	    widgetVb = (ReportStgVb) arrListMain.get(Ctr);
    	    
    	    if(!widgetVb.getDataColumn3().contains("#")){
		        String mtdCur=widgetVb.getDataColumn3().trim();
				BigDecimal catSumMtd = new BigDecimal(mtdCur.replaceAll(",", ""));
				total= total.add(catSumMtd);
			    finTotal=  formatter.format(total);
			    if("0".equalsIgnoreCase(finTotal)){
			    	finTotal="0.00";  
				  }
	        } 
    	    
    	    if(!widgetVb.getDataColumn4().contains("#")){
		        String mtd4=widgetVb.getDataColumn4().trim();
				BigDecimal catSumMtd = new BigDecimal(mtd4.replaceAll(",", ""));
				total1= total1.add(catSumMtd);
			    finTotal1=  formatter.format(total1);
			    if("0".equalsIgnoreCase(finTotal1)){
			    	finTotal1="0.00";  
				  }
	        } 
    	    
    	    if(!widgetVb.getDataColumn5().contains("#")){
		        String mtd5=widgetVb.getDataColumn5().trim();
				BigDecimal catSumMtd = new BigDecimal(mtd5.replaceAll(",", ""));
				total5= total5.add(catSumMtd);
			    finTotal5=  formatter.format(total5);
			    if("0".equalsIgnoreCase(finTotal5)){
			    	finTotal5="0.00";  
				  }
	        } 
    %>
     <tr class="<%=arrListMain.size()-1%>"  <%if(Ctr%2 ==0){%> id="NonInt2" <%}else{%> id="NonInt1"<%}%>>
	     <td style="text-align:left !important;cursor:pointer;" onClick="fnDrillDownNonInterestIncome(this,'<%=widgetVb.getDataColumn1()%>','<%=widgetVb.getDataColumn2()%>','<%=widgetVb.getCaptionColumn2()%>','<%=widgetVb.getCaptionColumn1()%>');"><%=widgetVb.getDataColumn2()%></td>
	     <td style="text-align:right !important;cursor:pointer;" onClick="fnDrillDownNonInterestIncome(this,'<%=widgetVb.getDataColumn1()%>','<%=widgetVb.getDataColumn2()%>','<%=widgetVb.getCaptionColumn2()%>','<%=widgetVb.getCaptionColumn1()%>');"><%=widgetVb.getDataColumn3()%></td>
	     <td style="text-align:right !important;cursor:pointer;" onClick="fnDrillDownNonInterestIncome(this,'<%=widgetVb.getDataColumn1()%>','<%=widgetVb.getDataColumn2()%>','<%=widgetVb.getCaptionColumn2()%>','<%=widgetVb.getCaptionColumn1()%>');"><%=widgetVb.getDataColumn4()%></td>
	     <td style="text-align:right !important;cursor:pointer;" onClick="fnDrillDownNonInterestIncome(this,'<%=widgetVb.getDataColumn1()%>','<%=widgetVb.getDataColumn2()%>','<%=widgetVb.getCaptionColumn2()%>','<%=widgetVb.getCaptionColumn1()%>');"><%=widgetVb.getDataColumn5()%></td>
	     
	 </tr>
	  <%}%>
  	  <tr>
     	 <td style="text-align:left !important;font-weight:bold;color: #00B2A4 !important;"><message:message code="total" /></td>
         <td style="text-align:right !important;font-weight:bold !important;color: #00B2A4 !important;"><%=finTotal%></td>
         <td style="text-align:right !important;font-weight:bold !important;color: #00B2A4 !important;"><%=finTotal1%></td>
         <td style="text-align:right !important;font-weight:bold !important;color: #00B2A4 !important;"><%=finTotal5%></td>
	 </tr>
 	</tbody>
 	</table>
	
<style type="text/css">
#dddd {
	display:table-cell;
	vertical-align:middle;
	text-align:center;
	margin:auto;
}
#NonInt2{
	background-color:#f3fafd !important;
}
#NonInt1{
	background-color:#e2f3fb !important;
}
#demo10_wrapper{
	border:1px solid #00B2A4 !important;
}
#tbbalcon{
    color: #a85126;
    margin-right: -420px;
    margin-top: -15px;
    position: fixed;
    right: 510px;
    top: 150px;
 }
table#demo10 tbody td {
    font-size: 12px !important;
}
#demo10_wrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner > table > thead > tr > th.ui-state-default, .ui-widget-content .ui-state-default, .ui-widget-header .ui-state-default{
	background-color:#00B2A4 !important;
	background-image: none !important;
	font-size:14px !important;
 	font-weight:normal;
}
#demo10_wrapper > .dataTables_scroll > .dataTables_scrollHead{
 	background-color:#00B2A4 !important;
}
#demo10_wrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner{
 	background-color:#00B2A4 !important;
 	width:100% !important;
}
#demo10_wrapper{
 	width:75% !important;
}
/********* For Export Trick *********/
#dddd > table#demo10{
border:1px solid #00B2A4;
}
#dddd > table#demo10 thead th{
    background:#00B2A4 !important;
    font-size:14px !important;
} 
</style>
</div>	
<%}%>