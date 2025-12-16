<%@page import="com.vision.util.ValidationUtil"%>
<%@include file="taglib_includes.jsp"%> 
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.vb.VcReportGenerationVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<%	/* JSP Variables Initialisation */
  	HttpSession httpses       = request.getSession();
	ExceptionCode exceptionCode = new ExceptionCode();
	VcReportGenerationVb vcReportGenerationVb = new VcReportGenerationVb();
	String chartData = null;
	if(request.getAttribute("pageLoadValues") != null){
		exceptionCode = (ExceptionCode)request.getAttribute("pageLoadValues");
	}
	if(exceptionCode!=null){
		chartData = (String)exceptionCode.getResponse();
		vcReportGenerationVb = (VcReportGenerationVb)exceptionCode.getOtherInfo();
		
	}
	chartData = chartData+"|WIDGETVC|"+((ValidationUtil.isValid(vcReportGenerationVb.getSwfFileName()))?vcReportGenerationVb.getSwfFileName():"");
%>		
<%=chartData%>