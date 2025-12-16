<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<%	/* JSP Variables Initialisation */
%>
<script>
isNoOpsProfile = true;
window.history.forward(-1);
</script>
<!-- form id="loginFormRBI" name="loginFormRBI" action="http://192.168.1.149:7070/elegantjbi/j_spring_security_check" method="POST" target="frameInfo">
			<div>
			    <input type="hidden" name="j_username" value="admin">
			 </div>
			<div>
			    <input type="hidden" name="j_password" value="admin">
			</div>
</form> -->
<iframe width="100%" name="frameInfo1" id="frameInfo1" src="http://localhost:8080/Vision/EJBI.jsp" scrolling="yes">
</iframe>
<%-- <%@include file="EJBI.jsp"%> --%>


<style type="text/css">
#partitle > .x-panel-bwrap >.x-panel-body{
	overflow:hidden !important;
}
#frameInfo1{
    /*border: 1px solid #004e78;*/
    border:none;
    height: 98%;
    position: absolute;
    text-align: center;
    top: 2%;
    width: 100%;
}
#frameInfo{
	height: 98%;
	border: 1px solid #004e78;
}
#partfooter > .x-panel-bwrap >.x-panel-body{
	background-color:#d4eef9 !important;
}
</style>