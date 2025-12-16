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
<div id="dddd">	
<table width="100%"  class="intAnlysisCls"  style=" margin: 0px auto; text-align: right; width: 100%;">
	<thead>
 	<tr>
		<td align="right" style="color: rgb(38, 188, 242); background-color: white; border: medium none ! important; font-weight: normal ! important;  width: 100%;" colspan="5">in Millions
		</td>
		</tr>
		</thead>
	</table>
 <table class="gridView" id="demoIncExpAnalysis" style="cursor:hand !important;" width="100%">
 	<thead>
 		<tr>
 	 		<th class="ui-state-default" style="text-align:center !important;color:#E3853A !important;"><message:message code="managementLines" /></th>
	 		<%-- <th class="ui-state-default" style="text-align:center !important;color:#E3853A !important;"><%=yearMonth%> (<message:message code="mtd" />)</th> --%>
	 		<th class="ui-state-default" style="text-align:center !important;color:#E3853A !important;">May 2015 (<message:message code="mtd" />)</th>
	 		<th class="ui-state-default" style="text-align:center !important;color:#E3853A !important;"><message:message code="budget" /></th>
	 		<th class="ui-state-default" style="text-align:center !important;color:#E3853A !important;"><message:message code="variance" /></th>
	 		<th class="ui-state-default" style="text-align:center !important;color:#E3853A !important;"><message:message code="var" /> %</th>
 		</tr>
 	</thead>
 	<tbody>
	 	 <% for (Ctr = 0; Ctr < arrListMain.size(); Ctr++){
	        widgetVb = (ReportStgVb) arrListMain.get(Ctr);
	     %>
	     <tr data-name="<%=widgetVb.getDataColumn1()%>" <%if( ("Total Income".equalsIgnoreCase(widgetVb.getDataColumn1()))){%>  id="ExpAnalysis4" <%}else if("Total Expenses".equalsIgnoreCase(widgetVb.getDataColumn1())){%> id="ExpAnalysis9" <%}else{%> id="<%=Ctr%>"<%}%> class="<%=arrListMain.size()-1%>" >
	         <td style="text-align:left !important;cursor:pointer;" <%if((Ctr==4) || (Ctr==9)){%>  <%}else{%>   <%}%>><%=widgetVb.getDataColumn1()%></td>
		     <td  <%if((Ctr==4) || (Ctr==9)){%>  style="border-right:1px solid #99BAE3;text-align:right !important;" <%}else{%>  style="border-right:1px solid #99BAE3;text-align:right !important;"  <%}%>><%=widgetVb.getDataColumn2()%></td>
		     <td  <%if((Ctr==4) || (Ctr==9)){%>  style="border-right:1px solid #99BAE3;text-align:right !important;" <%}else{%>  style="border-right:1px solid #99BAE3;text-align:right !important;" <%}%>><%=widgetVb.getDataColumn3()%></td>
		     <td  <%if((Ctr==4) || (Ctr==9)){%>  style="border-right:1px solid #99BAE3;text-align:right !important;" <%}else{%>  style="border-right:1px solid #99BAE3;text-align:right !important;"  <%}%>><%=widgetVb.getDataColumn4()%></td>
		     <td  <%if((Ctr==4) || (Ctr==9)){%>  style="border-right:1px solid #99BAE3;text-align:right !important;" <%}else{%>  style="border-right:1px solid #99BAE3;text-align:right !important;"  <%}%>><%=widgetVb.getDataColumn5()%></td>
		 </tr>
		 <%}%>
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
#ExpAnalysis4{
	border-bottom:4px solid #DCE6F2 !important;
	color:#FF2A2A !important;
	font-weight:bold !important;
	cursor:none !important;
}
#ExpAnalysis9{
	color:#FF2A2A !important;
	font-weight:bold !important;
	cursor:none !important;
}
#demoIncExpAnalysis_wrapper > .dataTables_scroll > .dataTables_scrollHead
{
 	background-color:#DCE6F2 !important;
 	border-bottom: 1px solid #99BAE3 !important;
}
#demoIncExpAnalysis_wrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner > table > thead > tr > th.ui-state-default, .ui-widget-content .ui-state-default, .ui-widget-header .ui-state-default{
 	background-color:#DCE6F2 !important;
 	background-image: none !important;
}
#demoIncExpAnalysis_wrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner{
 	background-color:#DCE6F2 !important;
 	width:100% !important;
}
#demoIncExpAnalysis_wrapper{
 	border: 1px solid #99BAE3 !important;
 	border-right: 1px solid #99BAE3 !important;
}
#demoIncExpAnalysis table.gridView tbody th, table.gridView tbody td{
	padding:2px 10px !important;
}
#demoIncExpAnalysisDrillDown tbody tr td{
 	border: 1px solid #CCC !important;
}
#demoIncExpAnalysisDrillDown tbody tr.even {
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
#dddd > table#demoIncExpAnalysis{
border:1px solid #99BAE3;
}
#dddd > table#demoIncExpAnalysis thead th{
    background: #DCE6F2 !important;
}
</style>
</div>
<%}%>