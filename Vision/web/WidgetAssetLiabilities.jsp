<%@page import="com.vision.util.ValidationUtil"%>
<%@include file="taglib_includes.jsp"%> 
<%@page import="com.vision.util.Constants"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@page import="com.vision.wb.WidgetWb"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.vb.ReportStgVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<%	/* JSP Variables Initialisation */
  	int RecCount=0;
	int Ctr =0;
  	ArrayList arrListMain  = null;
  	ReportStgVb arrListwidgetReport = null;
  	HttpSession httpses  = request.getSession();
	ReportStgVb widgetVb = null;
	String widgetId="";
	if(request.getAttribute("pageLoadValues")!=null){
		arrListMain = (ArrayList)request.getAttribute("pageLoadValues");
		if (arrListMain != null && arrListMain.size()>0){
			RecCount=arrListMain.size();
		}
		/*widgetId = (String)request.getAttribute("widgetId");*/
	}
%>
<%if(RecCount>0){%>
<div id="dddd">
<%-- <table width="100%"  class="intAssetLiabilities"  style=" margin: 0px auto; text-align: right; width: 82%;">
	<thead>
 	<tr>
		<td align="right" style="color: #A85126 ; background-color: white; border: medium none ! important; font-weight: normal ! important;  width: 100%;" colspan="4"><message:message code="inMillions" />
		</td>
		</tr>
		</thead>
	</table> --%>
  <table class="gridView" id="demoAssetLiabilities" style="cursor:hand !important;width:100% !important;margin: auto; text-align: center;" width="82%" >
 	<thead>
 		<tr>
	 		<th class="ui-state-default" style="text-align:center !important;"><message:message code="financialLines" /></th>
	 		<% for (Ctr = 0; Ctr < 1; Ctr++){
      			  widgetVb = (ReportStgVb) arrListMain.get(Ctr);
   			 %>
	 		<%-- <th class="ui-state-default" style="text-align:center !important;"><%=widgetVb.getDataColumn4()%></th>
	 		<th class="ui-state-default" style="text-align:center !important;"><%=widgetVb.getDataColumn5()%></th> --%>
	 		<th class="ui-state-default" style="text-align:center !important;">05-May-2015</th>
	 		<th class="ui-state-default" style="text-align:center !important;">04-May-2015</th>
	 		<%}%>
	 		<th class="ui-state-default" style="text-align:center !important;"><message:message code="var" /> %</th>
 		</tr>
 	</thead>
 	<tbody>
 	 <% for (Ctr = 0; Ctr < arrListMain.size(); Ctr++){
			  widgetVb = (ReportStgVb) arrListMain.get(Ctr);
    %>
     <tr <%if("Total Assets".equalsIgnoreCase(widgetVb.getDataColumn1()) || "Total Liabilities".equalsIgnoreCase(widgetVb.getDataColumn1())){%>  id="DailyAsset" <%}else{%> id="<%=Ctr%>"<%}%> class="<%=arrListMain.size()-1%>" >
	     <td  <%if("Total Assets".equalsIgnoreCase(widgetVb.getDataColumn1()) || "Total Liabilities".equalsIgnoreCase(widgetVb.getDataColumn1())){%>  style="text-align:left !important;" <%}else{%>  style="cursor:pointer;text-align:left !important;" onClick="fnExpAssetPop(this,<%=widgetVb.getDataColumn1()%>);" <%}%>><%=widgetVb.getDataColumn1()%></td>
	     <td  <%if("Total Assets".equalsIgnoreCase(widgetVb.getDataColumn1()) || "Total Liabilities".equalsIgnoreCase(widgetVb.getDataColumn1())){%>  style="text-align:right !important;"  <%}else{%>  style="text-align:right !important;cursor:pointer;" onClick="fnExpAssetPop(this,<%=widgetVb.getDataColumn1()%>);" <%}%>><%=widgetVb.getDataColumn2()%></td>
	     <td  <%if("Total Assets".equalsIgnoreCase(widgetVb.getDataColumn1()) || "Total Liabilities".equalsIgnoreCase(widgetVb.getDataColumn1())){%>  style="text-align:right !important;" <%}else{%>  style="text-align:right !important;cursor:pointer;" onClick="fnExpAssetPop(this,<%=widgetVb.getDataColumn1()%>);" <%}%>><%=widgetVb.getDataColumn3()%></td>
	     <td  <%if("Total Assets".equalsIgnoreCase(widgetVb.getDataColumn1()) || "Total Liabilities".equalsIgnoreCase(widgetVb.getDataColumn1())){%>  style="text-align:right !important;cursor:none !important;border-right:1px solid rgb(36,64,98) !important;" <%}else{%>  style="text-align:right !important;cursor:pointer;border-right:1px solid rgb(36,64,98) !important;" onClick="fnExpAssetPop(this,<%=widgetVb.getDataColumn1()%>);" <%}%>><%=widgetVb.getDataColumn6()%>%</td>
	 </tr>
	  <%}%>
 	</tbody>
 	</table>
<style type="text/css">
.white_overlaycontent{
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
#dddd {
	display:table-cell;
	vertical-align:middle;
	text-align:center;
	margin:auto;
}
#tbbalcon{
    color: #a85126;
    margin-right: -420px;
    margin-top: -15px;
    position: fixed;
    right: 510px;
    top: 150px;
 }
 #demoAssetLiabilities_wrapper > .dataTables_scroll {
  border-bottom:1px solid rgb(36,64,98) !important;
 }
#demoAssetLiabilities_wrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner > table > thead > tr > th.ui-state-default, .ui-widget-content .ui-state-default, .ui-widget-header .ui-state-default{
	background-color:rgb(36,64,98) !important;
	background-image: none !important;
}
#DailyAsset{
    border-bottom:4px solid rgb(36,64,98) !important;
    color:#FF2A2A !important;
    font-weight:bold !important;
}
#demoAssetLiabilities_wrapper > .dataTables_scroll > .dataTables_scrollBody{
	border-left:1px solid rgb(36,64,98) !important;
	/*border-bottom:1px solid rgb(36,64,98) !important;*/
}
#demoAssetLiabilities_wrapper > .dataTables_scroll > .dataTables_scrollHead{
 	background-color:rgb(36,64,98) !important;
}
#demoAssetLiabilities_wrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner{
 	background-color:rgb(36,64,98) !important;
 	width:100% !important;
}
#demoAssetLiabilities_wrapper{
 	width:82% !important;
}
#demoAssetLiabilitiesDrillDown tbody tr td{
 	border: 1px solid #CCC !important;
}
#demoAssetLiabilitiesDrillDown tbody tr.even {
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
#dddd > table#demoAssetLiabilities{ 
border:1px solid rgb(36,64,98);
}
#dddd > table#demoAssetLiabilities thead th{
    background: rgb(36,64,98) !important;
} 
#demoAssetLiabilitiesDrillDown_wrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner{
	    padding-left: 0px !important;
}
</style>
</div>
<%}%>
