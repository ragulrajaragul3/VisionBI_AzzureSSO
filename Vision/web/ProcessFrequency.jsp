<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@page import="com.vision.vb.RsAccessVb"%>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<%@taglib uri="http://www.springframework.org/tags" prefix="message"%>
<%  ArrayList<AlphaSubTabVb> arrListMain  = null;
	ExceptionCode exceptionCode = null;
	if(request.getAttribute("ExceptionCode")!=null){
		arrListMain = (ArrayList)request.getAttribute("ExceptionCode");
	}if (arrListMain != null && arrListMain.size() >= 1){%>
		<option value="-1"><message:message code="select" /></option>
		<%for(AlphaSubTabVb AlphaSubTabVb: arrListMain){ %>
			<option value="<%=AlphaSubTabVb.getAlphaSubTab()%>"><%=AlphaSubTabVb.getDescription()%></option>
		<%}%>
	<%}else{%>
		<option value="-1"><message:message code="select" /></option>
	<%}%>