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
<table width="95%" class="depositGrowthCls" style=" margin: 0px auto; text-align: right; width: 95%;">
	<thead>
 	<tr>
		<td align="right" style="color: green; background-color: white; border: medium none ! important; font-weight: normal ! important; width: 80%;" colspan="3"><message:message code="daily" />
		</td>
		</tr>
		</thead>
	</table>
<table border="0" class="gridView" id="demo13" style="cursor:hand !important;width:100% !important;margin: auto; text-align: center;" width="80%"  >
   <thead>
    <tr>
	<th class="ui-state-default" style="text-align:left !important;color:#fff !important;">
		&nbsp;&nbsp;&nbsp;<message:message code="depositGrowthRatios"/>
	</th>
	<th class="ui-state-default" style="text-align:center !important;color:#fff !important;">
		<message:message code="budget"/>
	</th>
	<th class="ui-state-default" style="text-align:center !important;color:#fff !important;">
		<message:message code="actual"/>&nbsp;&nbsp;&nbsp;
	</th>
	</tr>
	</thead>
	<tbody>
       <% for (ReportStgVb reportsStgVb : dataTable2AC){ 
       	boolean negVal1 = false;
       	boolean negVal2 = false;
       	if(ValidationUtil.isValid(reportsStgVb.getDataColumn1()) && reportsStgVb.getDataColumn1().indexOf('-')>=0){
       		negVal1 = true;
       	}
       	if(ValidationUtil.isValid(reportsStgVb.getDataColumn2()) && reportsStgVb.getDataColumn2().indexOf('-')>=0){
       		negVal2 = true;
       	}
       	%>
       	<tr style="text-align:centre class="<%=dataTable2AC.size()-2%>"  <%if(Ctr%2 ==0){%> id="dep222" <%}else{%> id="dep111"<%}%>>
       		<%if(RecCount != (Ctr+1)){ %>
	       		<td style="text-align:left !important;"><%=reportsStgVb.getCaptionColumn1()%></td>
	       		<td <%if(negVal1){%> style="color: #E00000 !important; text-align: center !important;" <%}else{%> style="color: #678000 !important; text-align: center !important;" <%}%> >
	       			<%if(Integer.parseInt(reportsStgVb.getCaptionColumn2())<5){ %>
	       				<%=ValidationUtil.isValid(reportsStgVb.getDataColumn1())?reportsStgVb.getDataColumn1()+" %":""%>
	       			<%}else{%>
	       				<%=ValidationUtil.isValid(reportsStgVb.getDataColumn1())?reportsStgVb.getDataColumn1()+"":""%>
	       			<%}%>
	       			</td>
	       		<td <%if(negVal2){%> style="color: #E00000 !important; text-align: center !important;" <%}else{%> style="color: #678000 !important; text-align: center !important;" <%}%> >
	       			<%if(Integer.parseInt(reportsStgVb.getCaptionColumn2())<5){ %>
	       				<%=ValidationUtil.isValid(reportsStgVb.getDataColumn2())?reportsStgVb.getDataColumn2()+" %":""%>
	       			<%}else{%>
	       				<%=ValidationUtil.isValid(reportsStgVb.getDataColumn2())?reportsStgVb.getDataColumn2()+"":""%>
	       			<%}%>
	       		</td>
       		<%}else{ %>
	       		<td style="text-align: left !important; "><%=reportsStgVb.getCaptionColumn1()%></td>
	       		<td <%if(negVal1){%> style="color: #E00000 !important; text-align: center !important;" <%}else{%> style="color: #678000 !important; text-align: center !important;" <%}%> >
	       			<%if(Integer.parseInt(reportsStgVb.getCaptionColumn2())<5){ %>
	       				<%=ValidationUtil.isValid(reportsStgVb.getDataColumn1())?reportsStgVb.getDataColumn1()+" %":""%>
	       			<%}else{%>
	       				<%=ValidationUtil.isValid(reportsStgVb.getDataColumn1())?reportsStgVb.getDataColumn1()+"":""%>
	       			<%}%>
	       			</td>
	       		<td <%if(negVal2){%> style="color: #E00000 !important; text-align: center !important;" <%}else{%> style="color: #678000 !important; text-align: center !important;" <%}%> >
	       			<%if(Integer.parseInt(reportsStgVb.getCaptionColumn2())<5){ %>
	       				<%=ValidationUtil.isValid(reportsStgVb.getDataColumn2())?reportsStgVb.getDataColumn2()+" %":""%>
	       			<%}else{%>
	       				<%=ValidationUtil.isValid(reportsStgVb.getDataColumn2())?reportsStgVb.getDataColumn2()+"":""%>
	       			<%}%>
	       		</td>       		
       		<%}%>
       	</tr>
       <%Ctr++;}%>
      <tbody>	
</table> 	
<style type="text/css">
#dddd {
	display:table-cell;
	vertical-align:middle;
	text-align:center;
	margin:auto;
}
div#demo13_wrapper{
	border-right:0px !important;
}
#tbbalcon{
    color: #a85126;
    margin-right: -420px;
    margin-top: -15px;
    position: fixed;
    right: 510px;
    top: 150px;
}
table#demo13 tbody td{
	font-size:12px !important;
	border: 1px solid #CCC;
}
#demo13_wrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner > table > thead > tr > th.ui-state-default, .ui-widget-content .ui-state-default, .ui-widget-header .ui-state-default{
	background-color:green !important;
	background-image: none !important;
	font-size:12px !important;
 	font-weight:normal;
}
#demo13_wrapper > .dataTables_scroll > .dataTables_scrollHead{
 	background-color:#76943c !important;
}
#demo13_wrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner{
 	background-color:#76943c !important;
 	width:100% !important;
}
#demo13_wrapper > .dataTables_scroll > .dataTables_scrollBody{
	border:1px solid green !important;
}
#demo13_wrapper{
 	width:95% !important;
}
/********* For Export Trick *********/
#dddd > table#demo13{
border:1px solid green;
}
#dddd > table#demo13 thead th{
    background: green !important;
} 
</style>
</div>	
<%}%>