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
<table width="100%"  class="intExpRevLeaCls"  style=" margin: 0px auto; text-align: right; width: 100%;">
	<thead>
 	<tr>
		<td align="right" style="color: #008EE4 !important; background-color: white; border: medium none ! important; font-weight: normal ! important;  width: 100%;" colspan="5">in Thousands
		</td>
		</tr>
		</thead>
	</table>
 <table class="gridView" id="incExp" style="cursor:default !important;" width="80%  !important">
 	<thead>
 		<tr>
 	 		<th id="headerTxt" class="ui-state-default" style="text-align:center !important;color:white !important;">Income Type</th>
	 		<th id="headerTxt" class="ui-state-default" style="text-align:center !important;color:white !important;">Txn Amount</th>
	 		<th id="headerTxt" class="ui-state-default" style="text-align:center !important;color:white !important;">Actual</th>
	 		<th id="headerTxt" class="ui-state-default" style="text-align:center !important;color:white !important;">Expected</th>
	 		<th id="headerTxt" class="ui-state-default" style="text-align:center !important;color:white !important;">Variance</th>
 		</tr>
 	</thead>
 	<tbody>
	 	 <% for (Ctr = 0; Ctr < arrListMain.size(); Ctr++){
	        widgetVb = (ReportStgVb) arrListMain.get(Ctr);
	     %>
	     <tr style="height:24px" data-name="<%=widgetVb.getDataColumn1()%>" <%if(("Total".equalsIgnoreCase(widgetVb.getDataColumn1()))){%>  id="incExp4" <%}else{%> id="<%=Ctr%>"<%}%> class="<%=arrListMain.size()-1%>" >
	         <td style="text-align: left" id="columnTxt" data-param='<%=widgetVb.getDataColumn6()%>'><%=widgetVb.getDataColumn1()%></td>
		     <td style="text-align: right" id="columnTxt" data-param='<%=widgetVb.getDataColumn6()%>'><%=widgetVb.getDataColumn2()%></td>
		     <td style="text-align: right" id="columnTxt" data-param='<%=widgetVb.getDataColumn6()%>'><%=widgetVb.getDataColumn3()%></td>
		     <td style="text-align: right" id="columnTxt" data-param='<%=widgetVb.getDataColumn6()%>'><%=widgetVb.getDataColumn4()%></td>
		     <td style="text-align: right" id="columnTxt" data-param='<%=widgetVb.getDataColumn6()%>'><%=widgetVb.getDataColumn5()%></td>
		 </tr>
		 <%}%>
		 <!-- For Grid -->
			<%if(arrListMain !=  null && arrListMain.size() < 5){
				for(; Ctr<5; Ctr++){%>
			  	<tr style="height:24px" id="<%=Ctr%>" class="<%=arrListMain.size()-1%>">
				  	<td id="columnTxt">&nbsp;</td>
				  	<td id="columnTxt">&nbsp;</td>
				  	<td id="columnTxt">&nbsp;</td>
				    <td id="columnTxt">&nbsp;</td>
				    <td id="columnTxt">&nbsp;</td>
			   </tr>
			 <%}
			  } %> 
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
   color: white;
   float: right;
}
#incExp4 > td,#incExp9 > td{
	cursor:none !important;
}
#incExp4{
	/* border-bottom:4px solid #29ABE1 !important; */
	color:#01B0F0 !important;
	font-weight:bold !important;
	cursor:none !important;
}
#incExp9{
	/* border-bottom:4px solid #29ABE1 !important; */
	color:#FF2A2A !important;
	font-weight:bold !important;
	cursor:none !important;
}
#incExp_wrapper > .dataTables_scroll > .dataTables_scrollHead
{
 	background-color:#29ABE1 !important;
 	/* border-bottom: 1px solid #99BAE3 !important; */
}
#incExp_wrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner > table > thead > tr > th.ui-state-default, .ui-widget-content .ui-state-default, .ui-widget-header .ui-state-default{
 	background-color:#29ABE1 !important;
 	background-image: none !important;
}
#incExp_wrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner{
 	background-color:#29ABE1 !important;
 	width:100% !important;
}
#incExp_wrapper{
 	border: 1px solid #99BAE3 !important;
 	border-right: 1px solid #99BAE3 !important;
}
#incExp table.gridView tbody th, table.gridView tbody td{
	padding:2px 10px !important;
	border-right: 1px solid #99BAE3;
}
#incExpDrillDown tbody tr td{
 	border: 1px solid #CCC !important;
}
#incExpDrillDown tbody tr.even {
    background-color: #f0f0f2 !important;
}
#commonOverlay{
	opacity:0.6 !important;
}
.even {
    background-color: #E3F1F8 !important;
}
.slidingDiv{
	border:none !important;
	box-shadow: 5px 7px 0 0 #cccccc;
}
.grower {width:0; height:0; background:red; position:absolute; top:150px; left:150px;opacity: 0}
/********* For Export Trick *********/
#dddd > table#incExp{
border:1px solid #99BAE3;
}
#dddd > table#incExp thead th{
    background: #29ABE1 !important;
}
#headerTxt{
	font-size: 14px !important;
	font-weight: normal;
}
#columnTxt{
	font-size: 14px !important;
	font-weight: normal;
}
</style>
</div>
<%}%>






