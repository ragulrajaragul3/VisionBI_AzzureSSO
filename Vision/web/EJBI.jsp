<%@page import="com.vision.vb.VisionUsersVb"%>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<%
VisionUsersVb visionUsersVb = null;
if(session.getAttribute("userDetails")!=null)
	visionUsersVb = (VisionUsersVb)session.getAttribute("userDetails");
%>

	<script type="text/javascript" src="js/jquery-1.9.1.js"></script>

	<form id="loginFormBI" name="loginFormBI" action="http://192.168.1.149:7070/elegantjbi/j_spring_security_check" method="POST" target="frameInfo">
		<div>
		    <input type="hidden" name="j_username" value="admin">
		 </div>
		<div>
		    <input type="hidden" name="j_password" value="admin">
		</div>
	</form>
	<iframe width="100%" height="98%;" style="border:none;" name="frameInfo" id="frameInfo" scrolling="yes">
	</iframe>
</body>
<script type="text/javascript">
	document.forms['loginFormBI'].submit();
</script>
