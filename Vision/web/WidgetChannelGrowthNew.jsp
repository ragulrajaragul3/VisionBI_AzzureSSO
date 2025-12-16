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
<table width="100%" class="channelGrowthCls" style=" margin: 0px auto; text-align: right; width: 100%;">
	<thead>
	 	<tr>
			<td colspan=4 style="text-align:right !important; color:#26bcf2; background-color:white;widht:100%; font-weight: normal!important;"><message:message code="daily" /></td>
		</tr>
	</thead>
</table>
<table class="gridView" id="demo22" style="cursor:hand !important;width:100% !important;margin: auto; text-align: center;" width="100%" >
        <thead>
	    <tr>
	        <th class="ui-state-default" style="text-align:center !important;height:30px;color:#fff !important;border-right: 1px solid #f5d6eb !important;">
	        	<message:message code="channelGrowth"/>
	        </th>
	        <th class="ui-state-default" style="text-align:center !important;height:30px;color:#fff !important; border-right: 1px solid #f5d6eb !important;">
	        	<message:message code="growthOfCustomers"/>
	        </th>
	        <th class="ui-state-default" style="text-align:center !important;height:30px;color:#fff !important;border-right: 1px solid #f5d6eb !important;">
	        	<%-- <message:message code="growthOfTransactions"/> --%>
	        	<message:message code="growthOfTrans" />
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
			<tr class="<%=dataTable2AC.size()-1%>"  <%if(Ctr%2 ==0){%> id="dep2222" <%}else{%> id="dep1111"<%}%>>
              		<td style="text-align: left !important; font-size: 12px !important;"><%=reportsStgVb.getCaptionColumn1()%></td>
					<td <%if(negVal1){%> style="color: #E00000 !important; text-align: right !important; font-size: 16px !important;" <%}else{%> style="color: #678000 !important; text-align: right !important; font-size: 12px !important;" <%}%> >
	       			<%=ValidationUtil.isValid(reportsStgVb.getDataColumn1())?reportsStgVb.getDataColumn1()+" %":""%>
	       			</td>              		
		       		<td <%if(negVal2){%> style="color: #E00000 !important; text-align: right !important; font-size: 16px !important;" <%}else{%> style="color: #678000 !important; text-align: right !important; font-size: 12px !important;" <%}%> >
		       			<%=ValidationUtil.isValid(reportsStgVb.getDataColumn2())?reportsStgVb.getDataColumn2()+" %":""%>
		       		</td>              		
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
div#demo22_wrapper{
	border-right:0px !important;
}
#dep2222{
	background-color:#f5d6eb !important;
}
#dep1111{
	background-color:#faebf5 !important;
}
#tbbalcon{
    color: #a85126;
    margin-right: -420px;
    margin-top: -15px;
    position: fixed;
    right: 510px;
    top: 150px;
}
table#demo22 tbody td{
	font-size:12px !important;
}
#demo22_wrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner > table > thead > tr > th.ui-state-default, .ui-widget-content .ui-state-default, .ui-widget-header .ui-state-default{
	background-color:#d65cad !important;
	background-image: none !important;
	font-size:16px !important;
 	font-weight:normal;
 	height:25px !important;
}
#demo22_wrapper > .dataTables_scroll > .dataTables_scrollBody{
	border:1px solid #d65cad !important;
}
#demo22_wrapper > .dataTables_scroll > .dataTables_scrollHead{
 	background-color:#76943c !important;
}
#demo22_wrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner{
 	background-color:#76943c !important;
 	width:100% !important;
}
#demo22_wrapper{
 	width:100% !important;
}
/********* For Export Trick *********/
#dddd > table#demo22{
border:1px solid #d65cad;
}
#dddd > table#demo22 thead th{
    background: #d65cad !important;
} 
</style>
</div>	
<%}%>