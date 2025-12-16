<%@ page errorPage="error.jsp" session="true" %>
<%@page import="com.vision.authentication.EncryptionServlet"%>
<%@ page contentType="text/html;charset=windows-1250" language="java"%>
<html>
<head>
<title>Vision</title>
<meta http-equiv="X-UA-Compatible" content="IE=edge" />
<link type="icon" href="assets/favicon.ico" rel="shortcut icon"/>
<link type='text/css' rel='stylesheet' href='css/login.css'/>
<link href='css/vision.css' rel='stylesheet' type='text/css'>
<script type="text/javascript" src="js/jquery-1.9.1.js"></script>
<script type="text/javascript" src="js/jquery.msgBox.js" ></script>
<script type="text/javascript" src="js/jquery-ui-1.8.2.custom.min.js" ></script>
<script type="text/javascript" src="js/jquery.jcryption-1.1.min.js"></script>
<script type="text/javascript" src="js/framework.js"></script>
<% 
	String result = "";
	if(session.getAttribute("loginStatus") != null)
		result = (String)session.getAttribute("loginStatus");
%>
<script type="text/javascript">
var keys;
function fnLogin(){
	if(document.frmLogin.username.value==""){
		$.msgBox({
		    title:"User Name",
		    content:"Please enter value for User Name",
		    type:"error",
		    afterClose: function() { document.getElementById('username').focus(); }
		});
		return;
	}
	if(document.frmLogin.password.value==""){
		$.msgBox({
		    title:"Password",
		    content:"Please enter value for Password",
		    type:"error",
		    afterClose: function() { document.getElementById('password').focus(); }
		});		
		return;
	}
	$.jCryption.encrypt(document.frmLogin.password.value, keys, function(encryptedPasswd) {
		document.frmLogin.password.value = encryptedPasswd;
		document.frmLogin.method="POST";
		document.frmLogin.submit();
	});
}
function getKeys() {
	$.jCryption.getKeys("EncryptionServlet?generateKeypair=true", function(receivedKeys){
		keys = receivedKeys;
	});
}
</script>
</head>
<body onload="getKeys()">
<form name="frmLogin" id="frmLogin" method="POST" action="Login.do">
	<div id="imgholder">
	<div id="login_fields">
	<div class="row">
		<label class="tabalign"><strong style="color:#273A81;">User Name:</strong></label>
			<input type="text" id="username" name="username" class="tabalign" >
		</div>

		<div class="row">
		<label class="tabalign"><strong style="color:#273A81;">Password:&nbsp;&nbsp;&nbsp;</strong></label>
			<input type="password" id="password" name="password" class="tabalign" >
		</div>
		<div class="row">
		</div>

		<div style="clear:both;">&nbsp;</div>
		<div style="clear:both;">&nbsp;</div>

		<div class="row_button">
			 <div id="butlogin" style="cursor: pointer; margin-right: 120px;" onClick="fnLogin();">Login</div>
		</div>
	</div>
</div>
</form>
<% if(!"".equalsIgnoreCase(result)){ %>
<script type="text/javascript">
$.msgBox({
    title:"User Login",
    content:"<%=result%>",
    type:"error",
    afterClose: function() { document.getElementById('username').focus(); }
});
</script>
<%}%>
<script type="text/javascript">
$(function(){
	$("input#username,input#password").keypress(function (e) {
        if (e.keyCode == 13) {
        	fnLogin();
        }
    });
});
document.getElementById('username').value ="";
document.getElementById('password').value = "";
document.getElementById('username').focus();
</script>
</body>
</html>