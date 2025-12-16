<%@page import="com.vision.util.ValidationUtil"%>
<%@include file="taglib_includes.jsp"%> 
<%@page import="com.vision.util.Constants"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@page import="com.vision.wb.WidgetWb"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.vb.WidgetVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@page import="com.vision.vb.ReportStgVb"%>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<%	/* JSP Variables Initialisation */
int Ctr =0;
int RecCount=0;
ArrayList<ReportStgVb> dataTable2AC  = null;
ReportStgVb widgetVb = null;
ReportStgVb arrListwidgetReport = null;
  	HttpSession httpses       = request.getSession();
	String chartData = null;
	if(request.getAttribute("pageLoadValues") != null)
	{
		chartData = (String)request.getAttribute("pageLoadValues");
	}
 %>

<%=chartData%> 





