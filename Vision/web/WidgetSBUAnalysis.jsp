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
<table width="95%" class="sbuAnlysisCls" style=" margin: 0px auto; text-align: right; width: 90%;">
	<thead>
	 	<tr>
			<td colspan=5 style="text-align:right !important; color:#26bcf2; background-color:white;width:90%;font-weight: normal!important;"><message:message code="inMillions"/></td>
		</tr>
	</thead>
</table>
<table class="gridView" id="demo11" style="cursor:hand !important;width:90% !important;margin: auto; text-align: center;" width="100%" >
 	 <thead>
 		<tr>
	 		<th class="ui-state-default" style="text-align:center !important;height:30px;color:#fff !important;"><message:message code="sbuAnalysis"/></th>
	 		<th class="ui-state-default" style="text-align:center !important;height:30px;color:#fff !important;">&nbsp;&nbsp;<message:message code="asset"/>&nbsp;&nbsp;</th>
	 		<th class="ui-state-default" style="text-align:center !important;height:30px;color:#fff !important;"><message:message code="growth"/>&nbsp;%</th>
	 		<th class="ui-state-default" style="text-align:center !important;height:30px;color:#fff !important;"><message:message code="liability"/></th>
	 		<th class="ui-state-default" style="text-align:center !important;height:30px;color:#fff !important;"><message:message code="growth"/>&nbsp;%</th>
 		</tr>
 	</thead>
 	<tbody>
 	 <% for (ReportStgVb reportsStgVb : dataTable2AC){
			boolean negVal1 = false;
        	boolean negVal2 = false;
        	if(ValidationUtil.isValid(reportsStgVb.getDataColumn2()) && reportsStgVb.getDataColumn2().indexOf('-')>=0){	                	
        		negVal1 = true;
        	}
			if(ValidationUtil.isValid(reportsStgVb.getDataColumn4()) && reportsStgVb.getDataColumn4().indexOf('-')>=0){
        		negVal2 = true;
        	}
    %>
     <tr class="<%=dataTable2AC.size()-1%>"  <%if(Ctr%2 ==0){%> id="dep22" <%}else{%> id="dep11"<%}%>>
	     <td style="text-align:left !important;"><%=reportsStgVb.getCaptionColumn1()%></td>
	     <td style="text-align:right !important;"><%=ValidationUtil.isValid(reportsStgVb.getDataColumn1())?reportsStgVb.getDataColumn1():""%></td>
	     <td  <%if(negVal1){ %> style="text-align:right !important;color:#fb1c1c !important;" <%}else{%>  style="text-align:right !important;color:#26bcf2 !important;" <%}%> ><%=ValidationUtil.isValid(reportsStgVb.getDataColumn2())?reportsStgVb.getDataColumn2()+"":""%></td>
	     <td style="text-align:right !important;"><%=ValidationUtil.isValid(reportsStgVb.getDataColumn3())?reportsStgVb.getDataColumn3():""%></td>
	     <td  <%if(negVal2){ %> style="text-align:right !important;color:#fb1c1c !important;" <%}else{%>  style="text-align:right !important;color:#26bcf2 !important;" <%}%> ><%=ValidationUtil.isValid(reportsStgVb.getDataColumn4())?reportsStgVb.getDataColumn4()+"":""%></td>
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
div#demo11_wrapper{
	border-right:0px !important;
}
#dep22{
	background-color:#f3fafd !important;
}
#dep11{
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
table#demo11 tbody td{
	font-size:12px !important;
}
#demo11_wrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner > table > thead > tr > th.ui-state-default, .ui-widget-content .ui-state-default, .ui-widget-header .ui-state-default{
	background-color:#1b7faf !important;
	background-image: none !important;
	font-size:16px !important;
 	font-weight:normal;
 	height:25px !important;
}
#demo11_wrapper > .dataTables_scroll > .dataTables_scrollHead{
 	background-color:#76943c !important;
}
#demo11_wrapper > .dataTables_scroll > .dataTables_scrollBody{
	border:1px solid #1b7faf !important;
}
#demo11_wrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner{
 	background-color:#1b7faf !important;
 	width:100% !important;
}
#demo11_wrapper{
 	width:90% !important;
}
/********* For Export Trick *********/
#dddd > table#demo11{
border:1px solid #1b7faf;
}
#dddd > table#demo11 thead th{
    background: #1b7faf !important;
} 
</style>
</div>	
<%}%>