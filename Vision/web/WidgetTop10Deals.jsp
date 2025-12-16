<%@page import="com.vision.util.ValidationUtil"%>
<%@include file="taglib_includes.jsp"%> 
<%@page import="com.vision.util.Constants"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@page import="com.vision.wb.WidgetWb"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.vb.WidgetVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<%	/* JSP Variables Initialisation */
	int intRecCount        = 0;
  	String actionType = "Clear";
  	String strMakerName = "";
  	String strResult = "";
  	String strSeverity = "S";
  	int Ctr =0;
	String strVerifierName    = "";
  	HttpSession httpses       = request.getSession();
	ExceptionCode exceptionCode = null;
	WidgetVb widgetVb = null;
	ArrayList arrListwidgetReport = null;
	int queryPopupLength = -1;
	String chartData = null;
	if(session.getAttribute("QueryPopupResult")!=null){
		String listResult =(String) session.getAttribute("QueryPopupResult");
		queryPopupLength = Integer.parseInt(listResult);
	}
	if(httpses.getAttribute("pageLoadValues") != null){
		chartData = (String)httpses.getAttribute("pageLoadValues");
	}
	if("Clear".equalsIgnoreCase(actionType)){
		widgetVb = new WidgetVb();
	}
	
	%>

<%=chartData%>