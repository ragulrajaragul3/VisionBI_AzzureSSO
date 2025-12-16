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
  <table class="gridView" id="demoSpire" style="cursor:hand !important;width:100% !important;margin: auto; text-align: center;" width="82%" >
 	<thead>
 		<tr>
	 		<th class="ui-state-default" style="text-align:center !important;border-right:1px solid #CCC !important;" colspan="2">TOP TEN DEPOSTIS DECREASE</th>
	 		<th class="ui-state-default" style="text-align:center !important;" colspan="2">TOP TEN DEPOSITS INCREASE</th>
 		</tr>
 		<tr>
	 		<th class="ui-state-default" style="text-align:center !important;border-right:1px solid #CCC !important;border-top:1px solid #CCC !important;">Name</th>
	 		<th class="ui-state-default" style="text-align:center !important;border-right:1px solid #CCC !important;border-top:1px solid #CCC !important;"><message:message code="amount" /></th>
	 		<th class="ui-state-default" style="text-align:center !important;border-right:1px solid #CCC !important;border-top:1px solid #CCC !important;">Name</th>
	 		<th class="ui-state-default" style="text-align:center !important;"><message:message code="amount" /></th>
 		</tr>
 	</thead>
 	<tbody>
 	 <% for (Ctr = 0; Ctr < arrListMain.size(); Ctr++){
			  widgetVb = (ReportStgVb) arrListMain.get(Ctr);
     %>
     <tr>
	     <td style="text-align:left !important;"><%=widgetVb.getDataColumn1()%></td>
	     <td style="text-align:right !important;"><%=widgetVb.getDataColumn2()%></td>
	     <td style="text-align:left !important;"><%=widgetVb.getDataColumn4()%></td>
	     <td style="text-align:right !important;"><%=widgetVb.getDataColumn3()%></td>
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
 #demoSpire_wrapper > .dataTables_scroll {
  border-bottom:1px solid rgb(36,64,98) !important;
 }
#demoSpire_wrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner > table > thead > tr > th.ui-state-default, .ui-widget-content .ui-state-default, .ui-widget-header .ui-state-default{
	background-color:rgb(36,64,98) !important;
	background-image: none !important;
}
#Daily4{
    border-bottom:4px solid rgb(36,64,98) !important;
    color:#A85126 !important;
    font-weight:bold !important;
}
#Daily9{
	border-bottom:4px solid rgb(36,64,98) !important;
	color:#A85126 !important;
	font-weight:bold !important;
}
#demoSpire_wrapper > .dataTables_scroll > .dataTables_scrollBody{
	border-left:1px solid rgb(36,64,98) !important;
	/*border-bottom:1px solid rgb(36,64,98) !important;*/
}
#demoSpire_wrapper > .dataTables_scroll > .dataTables_scrollHead{
 	background-color:rgb(36,64,98) !important;
}
#demoSpire_wrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner{
 	background-color:rgb(36,64,98) !important;
 	width:100% !important;
}
#demoSpire_wrapper{
 	width:82% !important;
}
#demoSpireDrillDown tbody tr.even {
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
#dddd > table#demoSpire{ 
border:1px solid rgb(36,64,98);
}
#dddd > table#demoSpire thead th{
    background: rgb(36,64,98) !important;
} 
#demoSpireDrillDown_wrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner{
	    padding-left: 0px !important;
}
</style>
</div>
<%}%>
