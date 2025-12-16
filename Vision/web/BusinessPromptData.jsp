<%@page import="com.vision.util.ValidationUtil"%>
<%@ page errorPage="error.jsp" session="true" import="java.util.*, java.text.*"%>
<%@taglib uri="http://www.springframework.org/tags" prefix="message"%>
<%	String prmptBusinessDate = null;
	if(request.getAttribute("prmptBusinessDate")!=null){
		prmptBusinessDate = (String)request.getAttribute("prmptBusinessDate");
	}
	if (ValidationUtil.isValid(prmptBusinessDate)){%>
	 <%=prmptBusinessDate%>
<%}%>