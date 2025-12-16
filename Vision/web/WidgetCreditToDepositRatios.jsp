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
<table width="95%" class="depositGrowthCls" style=" margin: 0px auto; text-align: right; width: 80%;">
	<thead>
 	<tr>
		<td align="right" style="color:#B03060; background-color: white; border: medium none ! important; font-weight: normal ! important; width: 80%;" colspan="2"><message:message code="daily" />
		</td>
		</tr>
		</thead>
	</table>
<table class="display" id="table4" style="margin:0 auto;width: 80%; border: 1px solid #B03060 !important;">
     <thead>
        <tr style="background-color:#B03060;">
			<td style="width: 80%;color: #FFF !important; height: 25px !important;text-align: left !important; border-bottom: 2px solid #B03060 !important" nowrap>
				<label style="font-size: 14px !important; padding-left: 10px;  padding-top: 3px;"><message:message code="creditToDepositRatiosCurrencyWise"/></label>
			</td>
       		<td style="width: 20%; font-size: 14px !important;color: #FFF !important; height: 25px !important;text-align: right !important; border-bottom: 2px solid #B03060 !important" nowrap>
       			<label style="font-size: 14px !important; padding-right: 10px; padding-top: 3px;"><message:message code="ratio"/></label>
       		</td>
        </tr>
		<%for (ReportStgVb reportsStgVb : dataTable2AC){%>
    	<tr style="height: 25px !important;">
       		<td style="text-align: left !important; padding-left: 10px; font-size: 12px !important"><%=reportsStgVb.getCaptionColumn1()%></td>
       		<td style="text-align: right; padding-right: 10px; font-size: 12px !important">&nbsp;&nbsp;<%=reportsStgVb.getDataColumn1()%></td>
       	</tr>
        <%}%>
     </thead>
</table> 	
</div>	
<%}%>