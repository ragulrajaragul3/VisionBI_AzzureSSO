<%@page import="com.vision.vb.PromptTreeVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@ page errorPage="error.jsp" session="true" import="java.util.*, java.text.*"%>
<%@taglib uri="http://www.springframework.org/tags" prefix="message"%>
<%	ExceptionCode exceptionCode = null;
	List<PromptTreeVb> promptDataList = null; 
	if(request.getAttribute("exceptionCode")!=null){
		exceptionCode = (ExceptionCode)request.getAttribute("exceptionCode");
		promptDataList = (List<PromptTreeVb>) exceptionCode.getResponse();
	}
	if (promptDataList != null && promptDataList.size() >= 1){%>
		<option value="-1">- Select -</option>
		<%for(PromptTreeVb promptTreeVb: promptDataList){ %>
			<option <%if(promptDataList.size() ==1){%> selected="selected"<%}%> value="<%=promptTreeVb.getField1()%>"><%=promptTreeVb.getField2()%></option> 
		<%}%>
	<%}else{%>
		<option value="-1">- Select -</option>
	<%}%>