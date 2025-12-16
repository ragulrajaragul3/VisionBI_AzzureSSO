<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@page import="com.vision.vb.RsAccessVb"%>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<%@taglib uri="http://www.springframework.org/tags" prefix="message"%>
<%  ArrayList<NumSubTabVb> arrListMain  = null;
	ExceptionCode exceptionCode = null;
	if(request.getAttribute("ExceptionCode")!=null){
		arrListMain = (ArrayList)request.getAttribute("ExceptionCode");
	}if (arrListMain != null && arrListMain.size() >= 1){%>
		<option value="-1">- Select -</option>
		<%for(NumSubTabVb NumSubTabVb: arrListMain){ %>
			<option value="<%=NumSubTabVb.getNumSubTab()%>"><%=NumSubTabVb.getDescription()%></option> 
		<%}%>
	<%}%>
	<%-- else{%>
			<option value="NA">Not Applicable</option>
	<%}%> --%>