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
	String yearMonth = (String)session.getAttribute("dateFmtD_MONYYYY");
	if(request.getAttribute("pageLoadValues") != null){
		arrListMain = (ArrayList)request.getAttribute("pageLoadValues");
		if (arrListMain != null && arrListMain.size()>0){
			RecCount=arrListMain.size();
		}	
	}
%>
<%if(RecCount>0){%>		
<!-- 	<span style="color: rgb(38, 188, 242); background-color: white; font-weight: normal ! important; text-align: right ! important; float: right;">in Thousands</span>
<div style="clear:both;"> </div> -->
<div id="dddd">	
<!-- <table width="100%"  class="intAnlysisCls"  style=" margin: 0px auto; text-align: right; width: 100%;">
	<thead>
 	<tr>
		<td align="right" style="color: rgb(38, 188, 242); background-color: white; border: medium none ! important; font-weight: normal ! important;  width: 100%;" colspan="5">in Thousands
		</td>
		</tr>
		</thead>
	</table> -->
 <table class="gridView" id="demo4" style="cursor:hand !important;" width="100%">
 	<thead>
 		<tr>
 	 		<th class="ui-state-default" style="text-align:center !important;color:#E3853A !important;"><message:message code="managementLines" /></th>
	 		<th class="ui-state-default" style="text-align:center !important;color:#E3853A !important;"><%=yearMonth%> (<message:message code="mtd" />)</th>
	 		<th class="ui-state-default" style="text-align:center !important;color:#E3853A !important;"><message:message code="budget" /></th>
	 		<th class="ui-state-default" style="text-align:center !important;color:#E3853A !important;"><message:message code="variance" /></th>
	 		<th class="ui-state-default" style="text-align:center !important;color:#E3853A !important;"><message:message code="var" /> %</th>
 		</tr>
 	</thead>
 	<tbody>
	 	 <% for (Ctr = 0; Ctr < arrListMain.size(); Ctr++){
	        widgetVb = (ReportStgVb) arrListMain.get(Ctr);
	     %>
	     <tr data-name="<%=widgetVb.getDataColumn1()%>" <%if(("Total Income".equalsIgnoreCase(widgetVb.getDataColumn1()))){%>  id="Exp4" <%}else if( ("Total Expense".equalsIgnoreCase(widgetVb.getDataColumn1()))){%> id="Exp9" <%}else{%> id="<%=Ctr%>"<%}%> class="<%=arrListMain.size()-1%>" >
	         <td <%if(("Total Income".equalsIgnoreCase(widgetVb.getDataColumn1())) || ("Total Expense".equalsIgnoreCase(widgetVb.getDataColumn1()))){%> style="text-align:left !important;cursor:pointer;color:red;"   <%}else{%> style="text-align:left !important;cursor:pointer;" data-param='<%=widgetVb.getDataColumn6()%>' onClick="fnExpPop(this);" <%}%>><%=widgetVb.getDataColumn1()%></td>
		     <td  <%if((Ctr==4) || (Ctr==9)){%>  style="border-right:1px solid #99BAE3;text-align:right !important;" <%}else{%>  style="border-right:1px solid #99BAE3;cursor:pointer;text-align:right !important;" data-param='<%=widgetVb.getDataColumn6()%>'  onClick="fnExpPop(this);" <%}%>><%=widgetVb.getDataColumn2()%></td>
		     <td  <%if((Ctr==4) || (Ctr==9)){%>  style="border-right:1px solid #99BAE3;text-align:right !important;" <%}else{%>  style="border-right:1px solid #99BAE3;cursor:pointer;text-align:right !important;" data-param='<%=widgetVb.getDataColumn6()%>' onClick="fnExpPop(this);" <%}%>><%=widgetVb.getDataColumn3()%></td>
		     <td  <%if((Ctr==4) || (Ctr==9)){%>  style="border-right:1px solid #99BAE3;text-align:right !important;" <%}else{%>  style="border-right:1px solid #99BAE3;cursor:pointer;text-align:right !important;" data-param='<%=widgetVb.getDataColumn6()%>' onClick="fnExpPop(this);" <%}%>><%=widgetVb.getDataColumn4()%></td>
		     <td  <%if((Ctr==4) || (Ctr==9)){%>  style="border-right:1px solid #99BAE3;text-align:right !important;" <%}else{%>  style="border-right:1px solid #99BAE3;cursor:pointer;text-align:right !important;" data-param='<%=widgetVb.getDataColumn6()%>' onClick="fnExpPop(this);" <%}%>><%=widgetVb.getDataColumn5()%></td>
		 </tr>
		 <%}%>
		 
		<%--   <% 
			 NumberFormat formatter = NumberFormat.getInstance(new Locale("en_US"));

	         widgetVb = (ReportStgVb) arrListMain.get(4);
	         String mtd4=widgetVb.getDataColumn2().trim();
	         String forecast4=widgetVb.getDataColumn3().trim();
	         String variance4=widgetVb.getDataColumn4().trim();

	         widgetVb = (ReportStgVb) arrListMain.get(9);
	         String mtd9=widgetVb.getDataColumn2().trim();
	         String forecast9=widgetVb.getDataColumn3().trim();
	         String variance9=widgetVb.getDataColumn4().trim();

			 BigDecimal catMtd1 = new BigDecimal(mtd4.replaceAll(",", ""));
			 BigDecimal catMtd2 = new BigDecimal(mtd9.replaceAll(",", ""));
			 BigDecimal catSumMtd3= catMtd1.add(catMtd2);
			 String catSumMtd=  formatter.format(catSumMtd3.longValue());

			 BigDecimal catSumForeCast1 = new BigDecimal(forecast4.replaceAll(",", ""));
			 BigDecimal catSumForeCast2 = new BigDecimal(forecast9.replaceAll(",", ""));
			 BigDecimal catSumForeCast3= catSumForeCast1.add(catSumForeCast2);
			 String catSumForeCast=  formatter.format(catSumForeCast3.longValue());
			 
			 BigDecimal catSumVariance1 = new BigDecimal(variance4.replaceAll(",", ""));
			 BigDecimal catSumVariance2 = new BigDecimal(variance9.replaceAll(",", ""));
			 BigDecimal catSumVariance3= catSumVariance1.add(catSumVariance2);
			 String catSumVariance=  formatter.format(catSumVariance3.longValue());
			 
			 BigDecimal s= catSumVariance3.divide(catSumForeCast3,0,RoundingMode.HALF_UP);
			 BigDecimal s3= new BigDecimal("-100");
			 BigDecimal catSumVarPer3=s.multiply(s3);
			 String catSumVarPer=  formatter.format(catSumVarPer3.longValue());
				
		%>
		 <tr>
		     <td style="color:#01B0F0 !important;font-weight:bold !important;text-align:left !important;"><message:message code="ebit" /></td>
		     <td style="color:#01B0F0 !important;font-weight:bold !important;border-right:1px solid #99BAE3;text-align:right !important;"><%=catSumMtd%></td>
		     <td style="color:#01B0F0 !important;font-weight:bold !important;border-right:1px solid #99BAE3;text-align:right !important;"><%=catSumForeCast%></td>
		     <td style="color:#01B0F0 !important;font-weight:bold !important;border-right:1px solid #99BAE3;text-align:right !important;"><%=catSumVariance%></td>
		     <td style="color:#01B0F0 !important;font-weight:bold !important;border-right:1px solid #99BAE3;text-align:right !important;"><%=catSumVarPer%>%</td>
		 </tr> --%>
 	</tbody>
 	</table>

<style type="text/css">
.white_overlaycontent{
	/* position:relative !important; */
	margin:0 auto !important;
}
.wowwindow-controlbar{
	width:100% !important;
	padding:0px !important;
}
.wowwindow-title{
	margin-left:5px;
}
#dddd {
	display:table-cell;
	vertical-align:middle;
	text-align:center;
	margin:auto;
}
#tbcon{
   color: #e3853a;
   float: right;
}
#Exp4 > td,#Exp9 > td{
	cursor:none !important;
}
#Exp4{
	border-bottom:4px solid #DCE6F2 !important;
	color:#01B0F0 !important;
	font-weight:bold !important;
	cursor:none !important;
}
#Exp9{
	border-bottom:4px solid #DCE6F2 !important;
	color:#FF2A2A !important;
	font-weight:bold !important;
	cursor:none !important;
}
#demo4_wrapper > .dataTables_scroll > .dataTables_scrollHead
{
 	background-color:#DCE6F2 !important;
 	border-bottom: 1px solid #99BAE3 !important;
}
#demo4_wrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner > table > thead > tr > th.ui-state-default, .ui-widget-content .ui-state-default, .ui-widget-header .ui-state-default{
 	background-color:#DCE6F2 !important;
 	background-image: none !important;
}
#demo4_wrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner{
 	background-color:#DCE6F2 !important;
 	width:100% !important;
}
#demo4_wrapper{
 	border: 1px solid #99BAE3 !important;
 	border-right: 1px solid #99BAE3 !important;
}
#demo4 table.gridView tbody th, table.gridView tbody td{
	padding:2px 10px !important;
}
#demo4DrillDown tbody tr td{
 	border: 1px solid #CCC !important;
}
#demo4DrillDown tbody tr.even {
    background-color: #f0f0f2 !important;
}
#commonOverlay{
	opacity:0.6 !important;
}
.slidingDiv{
	border:none !important;
	box-shadow: 5px 7px 0 0 #cccccc;
}
.grower {width:0; height:0; background:red; position:absolute; top:150px; left:150px;opacity: 0}
/********* For Export Trick *********/
#dddd > table#demo4{
border:1px solid #99BAE3;
}
#dddd > table#demo4 thead th{
    background: #DCE6F2 !important;
}
</style>
</div>
<%}%>