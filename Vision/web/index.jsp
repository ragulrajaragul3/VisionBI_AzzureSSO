<html>
<head>
<%-- <%@page contentType="text/html" pageEncoding="UTF-8"%> --%>
<%@page contentType="text/html;charset=windows-1250" language="java"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@taglib uri="http://www.springframework.org/tags" prefix="message"%>
<script type="text/javascript" src="js/jquery-1.9.1.js"></script>
<script type="text/javascript" src="js/jquery.jcryption-1.1.min.js"></script>
<script type="text/javascript" src="js/StringUtils.js"></script>
<%
	String status ="";
	String newAccessToken = "";
	String newRefreshToken = "";
	HttpSession httpses = request.getSession();
	if(request.getAttribute("Status")!=null){
		status =(String)request.getAttribute("Status");
		if(status.equalsIgnoreCase("JWT Token Expired")){
			
		}else{
			if(request.getAttribute("newAccessToken")!=null){
				newAccessToken = (String)request.getAttribute("newAccessToken");
				newRefreshToken = (String)request.getAttribute("newRefreshToken"); 
			}
		}
	}
	Boolean ssoFlag = (Boolean)httpses.getAttribute("ssoFlag");
	String ssoFallBackUrl = (String)httpses.getAttribute("ssoFallBackUrl");
	String ssoBiAppUrl = (String)httpses.getAttribute("ssoBiAppUrl");
	String ssoTokenUrl = (String)session.getAttribute("ssoTokenUrl");
	String ssoDomain = (String)httpses.getAttribute("ssoDomain");

%>
<script type="text/javascript">
	var ssoStatus="<%=status%>";
    var newAccessToken="<%=newAccessToken%>";
    var newRefreshToken="<%=newRefreshToken%>";	
	var accessTokenTmp;
	var refreshTokenTmp;
	var ssoFlagVar = "<%=ssoFlag%>";
	sessionStorage.setItem("ssoFlagVar",ssoFlagVar);
	var ssoFallBackUrlVar = "<%=ssoFallBackUrl%>";
	sessionStorage.setItem("ssoFallBackUrlVar",ssoFallBackUrlVar);
	var ssoBiAppUrlVar = "<%=ssoBiAppUrl%>";
	sessionStorage.setItem("ssoBiAppUrlVar",ssoBiAppUrlVar);
	var ssoDomain = "<%=ssoDomain%>";
	sessionStorage.setItem("ssoDomain",ssoDomain);
	sessionStorage.setItem("ssoStatus",ssoStatus);
	var ssoTokenUrl="<%=ssoTokenUrl%>";

	var keys;
	function getKeys(){
	   $.jCryption.getKeys("EncryptionServlet?generateKeypair=true", function(receivedKeys){
		keys = receivedKeys;
		encryptCSRF();
	  }); 
	}
	function encryptCSRF(){
		$.jCryption.encrypt(document.frmHeader.txtCsrfPreventionSalt.value, keys, function(encryptedPasswd) {
			document.frmHeader.txtCsrfPreventionSalt.value = encryptedPasswd;
			if(ssoFlagVar== true || ssoFlagVar=="true"){
				proceedToWelcomeWithSSO();
			}else{
			 	proceedToWelcome();
			}
				
		});
	}
	function proceedToWelcome(){
		var saltToken = "<c:out value='${csrfPreventionSalt}'/>"; 
		var reqString = "welcome.htm?csrfPreventionSalt=crypter"+document.frmHeader.txtCsrfPreventionSalt.value;
		window.moveTo(0,0);
		window.open(reqString,"",'scrollbars=0,menubar=0,height='+screen.availHeight+',width='+screen.availWidth+',resizable=0,toolbar=0,location=0,status=0,directories=0,copyhistory=0,fullscreen=1'); // open the new window
		window.open("",'_parent',''); //this is needed to close this
		window.close(); //window without confirmation
	}
	function proceedToWelcomeWithSSO(){
		var saltToken = "<c:out value='${csrfPreventionSalt}'/>"; 
	    var accessToken=getCookie("accessToken");
	    var refreshToken=getCookie("refreshToken");
	    
	    var reqString = "";
	    if(accessToken ==""){
	        redirectSSO();
		}else if(ssoStatus == "OAUTH_URL_NOT_WORKING"){
			 delete_cookie('accessToken');
			 delete_cookie('refreshToken'); 
			 redirectSSO();
		 }else{
			if(ssoStatus == "NEW_TOKEN"){
				accessToken =newAccessToken;
				refreshToken =newRefreshToken;
				delete_cookie('accessToken');
				delete_cookie('refreshToken'); 
				setCookie("accessToken", newAccessToken, 30);
				setCookie("refreshToken",newRefreshToken, 30);
			}
			/* refreshToken="eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJhdWQiOlsiVVNFUl9DTElFTlRfUkVTT1VSQ0UiLCJVU0VSX0FETUlOX1JFU09VUkNFIl0sInVzZXJfbmFtZSI6InByYWJ1LmNqIiwic2NvcGUiOlsicm9sZV9hZG1pbiIsInJvbGVfdXNlciJdLCJhdGkiOiI0NTJiZTM0OS00MWFkLTRkMzgtYWI5NC1hMWEyZmQxOTA1MGYiLCJyZXN0cmljdGlvbkxpc3QiOm51bGwsImV4cCI6MTYxMDcwOTY3NCwiYXV0aG9yaXRpZXMiOlsiQURNSU4tTUFOQUdFTUVOVCJdLCJqdGkiOiJhYzUzMmVlNC1iOTBjLTQwNDItODQ2ZS0wOGJmMGExYTcyYWMiLCJwcm9kdWN0TGlzdCI6W3sidmlzaW9uSWQiOjYwMDAsImFwcGxpY2F0aW9uQWNjZXNzIjoiTURNIiwiYWNjZXNzU3RhdHVzIjowLCJhY2Nlc3NTdGF0dXNOdCI6MSwiYXBwbGljYXRpb25BY2Nlc3NEZXNjIjoiTWFzdGVyIERhdGEgTWFuYWdlbWVudCIsImFwcGxpY2F0aW9uQWNjZXNzQXQiOjB9LHsidmlzaW9uSWQiOjYwMDAsImFwcGxpY2F0aW9uQWNjZXNzIjoiU1NCSSIsImFjY2Vzc1N0YXR1cyI6MCwiYWNjZXNzU3RhdHVzTnQiOjEsImFwcGxpY2F0aW9uQWNjZXNzRGVzYyI6IlZpc2lvbiBTZWxmIFNlcnZpY2UgQkkiLCJhcHBsaWNhdGlvbkFjY2Vzc0F0IjowfV0sImNsaWVudF9pZCI6IlVTRVJfQ0xJRU5UX0FQUF8xIn0.nu3BdtETXcSh6nAGkcOlGwEHr7WlVQuwwTmm9wnA_rk"; */
			 //reqString = "accessToken="+accessToken+"&refreshToken="+refreshToken+"&csrfPreventionSalt=crypter"+document.frmHeader.txtCsrfPreventionSalt.value;
			
			   reqString = "csrfPreventionSalt=crypter"+saltToken;
			   $.ajax({ url: 'welcome.htm',
	 		 	 type: 'post',
	 		 	 data:reqString,
	 		 	 headers: {"Authorization": 'Bearer '+accessToken+'!@#'+refreshToken},
	 		 	 beforeSend: function (){
	 				  fnScreenAudit1("PoolCodes.htm", "ABCMENU", "ABCMENU");
	   	 	 	 },complete: function (){
	  	         },success: function(output) {
	 			 	 	var newHTML = document.open("text/html", "replace"); 
	           			newHTML.write(output); 
	           			newHTML.close(); 
	 	 		 }
	 		 }); 
	     }
    }
	 function clearRedirectSso1(){
	    	sessionStorage.setItem("isFirstTimeLogin","");
	    	sessionStorage.setItem("isHomeScreen","");
	    	sessionStorage.setItem("ssoFlagVar","");
	    	sessionStorage.setItem("ssoFallBackUrlVar","");
	    	sessionStorage.setItem("ssoBiAppUrlVar","");
	    	delete_cookie('accessToken');
	        delete_cookie('refreshToken');
	        redirectSSO1();
	    }
	 function redirectSSO1(){
			var ssoFallBackUrlVar = sessionStorage.getItem("ssoFallBackUrlVar");
			var ssoBiAppUrlVar = sessionStorage.getItem("ssoBiAppUrlVar");
			var url= ssoFallBackUrlVar+"?url="+ssoBiAppUrlVar; 
		    window.location = url;
		}
	var ajx_req88;
	function fnScreenAudit1(currentAction, menuName, menuGroup){
	    if(ajx_req88){
	    	ajx_req88.abort();
	   	}
	  	var queryString='';
	    queryString=queryString+'menuGroup='+menuGroup;
		queryString=queryString+'&menuProgram='+currentAction;
		queryString=queryString+'&menuName='+menuName;
		ajx_req88= $.ajax({ url: 'PoolCodes.htm?'+queryString,
			 	 type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
			 	  beforeSend: function (){
	      	 	  },complete: function (){
	     	      },
	     	      data :queryString,
			 	  success: function(output) {
			 		 var el = document.createElement( 'div' );
		 	             el.innerHTML = output;
		 	          if($(el).find('#ssoStatus').val()=="Refresh token (expired)"){
							  alert("Refresh token (expired) ["+ssoTokenUrl+"]");
						      clearRedirectSso();
							 /*$.msgBox({
								    title:"SSO Status",
								    content:"OAUTH url not working ["+ssoTokenUrl+"]",
								    type:"error"
								});*/
								return;
					  }else if($(el).find('#ssoStatus').val()=="OAUTH_URL_NOT_WORKING"){
						  alert("OAUTH url not working ["+ssoTokenUrl+"]");
					      clearRedirectSso();
						 /*$.msgBox({
							    title:"SSO Status",
							    content:"OAUTH url not working ["+ssoTokenUrl+"]",
							    type:"error"
							});*/
							return;
					  }else if($(el).find('#ssoStatus').val()=="NEW_TOKEN"){
		 	  		 	    var salt =$(el).find('#txtCsrfPreventionSalt').val();
		 	  				var accessToken =$(el).find('#newAccessToken').val();
		 	  		 	    var refreshToken =$(el).find('#newRefreshToken').val();
		 	  			 	var newAccessToken = accessToken;
		 	            	var newRefreshToken = refreshToken;
		 	  				delete_cookie('accessToken');
		 	  				delete_cookie('refreshToken'); 
		 	  				setCookie("accessToken", newAccessToken, 30);
		 	  				setCookie("refreshToken",newRefreshToken, 30);
		 			}
			 	  }
			  });
	}
</script>
			
</head>
<body onload="getKeys()">
	<form  method="post" name="frmHeader">
	<input type="hidden" id="ssoStatus" name="ssoStatus" value="<%=status%>"/>
	<input type="hidden" id="newAccessToken" name="newAccessToken" value="<%=newAccessToken%>"/>
	<input type="hidden" id="newRefreshToken" name="newRefreshToken" value="<%=newRefreshToken%>"/>
	
		<input type="hidden" name="csrfPreventionSalt" id="txtCsrfPreventionSalt" value="<c:out value='${csrfPreventionSalt}'/>"/>
		<script type="text/javascript">
		
		
		</script>
	</form>
</body>
</html>