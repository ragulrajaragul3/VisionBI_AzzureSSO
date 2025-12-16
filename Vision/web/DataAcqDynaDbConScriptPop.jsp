<%@page import="com.vision.util.ValidationUtil"%>
<%@page import="com.vision.util.CommonUtils"%>
<%@include file="taglib_includes.jsp" %>
<%@include file="MagnifierFunction.jsp"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@page import="com.vision.util.Constants"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.vb.DataAcquisitionDynamicVb"%>
<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<script type="text/javascript" src="js/StringUtils.js"></script>
<script src="js/jquery-ui.js"></script>
<script src="js/crypto.js"></script>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<%	/* JSP Variables Initialisation */
	String actionType = "Clear";
	String strMakerName       = "";
	String strResult = "";
	String strSeverity = "S";
	int Ctr =0;
	String strVerifierName    = "";
	AlphaSubTabVb vObjAlphaTab = null;
	ExceptionCode exceptionCode = null;
	String paramDbType = "";
	String paramServiceName = "";
	String paramSID = "";
	String paramDbUser = "";
	String paramDbPwd = "";
	/* String paramSchema = ""; */
	String paramDbLink = "";
	String paramDbPort = "";
	String paramSuffix = "";
	String paramPrefix = "";
	String paramDbName = "";
	String paramDbInst = "";
	String paramVarName = "";
	String paramNewRec = "";
	String paramDbIp = "";
	String dburl ="";
	ArrayList paramConTypeArr = null;
	ArrayList<DataAcquisitionDynamicVb> paramsDB = null;
	DataAcquisitionDynamicVb  dataAcqVb  = null;
	HttpSession httpses = request.getSession();
	int queryPopupLength = -1;
	int tabCount=0;
	int intRecCount=0;
	String dbConnectivityCheck="";
	String testErrorDesc = null;
	if(httpses.getAttribute("QueryPopupResultMacro")!=null){
		List list = (ArrayList) httpses.getAttribute("QueryPopupResultMacro");
		if (list != null && list.size()>0){
			paramsDB=(ArrayList) list.get(0);
			paramConTypeArr=(ArrayList) list.get(1);
			paramDbType=(String) list.get(2);
			paramVarName=(String)list.get(3);
			paramNewRec=(String)list.get(4);
			dburl=(String)list.get(5);
			intRecCount=paramsDB.size();
		}		
	}
	if(httpses.getAttribute("dbConnectivityCheck")!=null){
		 dbConnectivityCheck= (String) httpses.getAttribute("dbConnectivityCheck");
	}
	if(httpses.getAttribute("erroDesc")!=null){
		testErrorDesc= (String) httpses.getAttribute("erroDesc");
	}
	if("Clear".equalsIgnoreCase(actionType)){
		dataAcqVb  = new DataAcquisitionDynamicVb ();
	}
%>
<script>
var DynDBIntRecCount='<%=intRecCount%>';

function fnDataBaseChngPop(PopDbConnectivityType){
    var lstDbType=$(PopDbConnectivityType).val();
    var lstDbConnectDetail=document.getElementById('txtpopVarName').value;
    var popDbVarName =document.getElementById('txtPopDbVarName').value;
    var saltToken = "<c:out value='${csrfPreventionSalt}'/>"
    var  flag ="true"
           
	var queryString='';
	queryString =$("#frmDataAcqPop").serialize();
	queryString=queryString+'&DbConType='+lstDbType;
	queryString=queryString+'&DbConDet='+lstDbConnectDetail;
	queryString=queryString+'&flag='+flag;
	queryString=queryString+'&csrfPreventionSalt='+saltToken;
		
	if(document.getElementById('lightcontent')){
       var c=$('#lightcontent').attr('class');
	    if(c!='white_overlaycontent ui-draggable expand' && c!='white_overlaycontent ui-draggable expand1' && c!='white_overlaycontent expand' && c!='white_overlaycontent expand1'){
			$(".slidingDiv").slideToggle();
			$(this).toggleClass("expanded");
			if(screen.height<=768){
				$('.white_overlaycontent').toggleClass("expand1");
			}else{
				$('.white_overlaycontent').toggleClass("expand");
			}
	    }
	}	
	if(ajx_req1){
		ajx_req1.abort();
	}
	 fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'dbConnectivityDetailsPopDynamic.html',
		type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		data: queryString,
		beforeSend: function (){
			document.getElementById('lightcontentreviewMapping').style.display='none';
			document.getElementById('fadecontentreviewMapping').style.display='none';	
			//showProgressBar();
		},complete: function (){
			//hideProgressBar();
			document.getElementById('txtPopDbVarName').value=popDbVarName;
			document.getElementById('txtDataDetPop').value=popDbVarName;
			document.getElementById('lightcontentreviewMapping').style.display='block';
			document.getElementById('fadecontentreviewMapping').style.display='block';
		},success: function(output) {
			if(output!="" && output!="0"){
				$('#lightcontentreviewMapping').html(output);
			}else{
				$('#lightcontentreviewMapping').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/></p>');
			}
		}
	}); 
}
var queryStringClose="";
function okMacroMapping(){
	var saltToken = "<c:out value='${csrfPreventionSalt}'/>"
	if(document.getElementById('txtParamNewRec').value=="false"){
		$.msgBox({
		    title:"<message:message code='confirm' javaScriptEscape='true' />",
		    content:"<message:message code='alertDoYouWantToOverrideExistingRecord' javaScriptEscape='true' />?",
		    type: "confirm",
		    buttons: [{ value: "<message:message code='yes' javaScriptEscape='true' />" }, { value: "<message:message code='no' javaScriptEscape='true' />" }],
		    success: function (result) {
				if (result == "<message:message code='yes' javaScriptEscape='true' />") {
					if(fnValidatePop()){
		        		var queryStringMappings=document.getElementById('txtPopDbVarName').value;
		        		var queryStringMappingValidate ="";
		        		var newRec=document.getElementById('txtParamNewRec').value;
		        		document.getElementById('txtDataDetPop').value=document.getElementById('txtPopDbVarName').value;
		        		var queryString= $("#frmDataAcqPop").serialize();
			        	queryString=queryString+'&newRec='+newRec;
			        	queryString=queryString+'&databaseType='+$('#lstdataTypePop option:selected').val();
			        	queryString=queryString+'&auditDbPop='+true;
			        	queryString=queryString+'&popDbLink='+document.getElementById('txtpopDburl').value;
			        	queryString=queryString+'&csrfPreventionSalt='+saltToken;
			        		
		        		if(document.getElementById('lightcontent')){
		        	        var c=$('#lightcontent').attr('class');
		        		    if(c!='white_overlaycontent ui-draggable expand' && c!='white_overlaycontent ui-draggable expand1' && c!='white_overlaycontent expand' && c!='white_overlaycontent expand1'){
		        				$(".slidingDiv").slideToggle();
		        				$(this).toggleClass("expanded");
		        				if(screen.height<=768){
		        					$('.white_overlaycontent').toggleClass("expand1");
		        				}else{
		        					$('.white_overlaycontent').toggleClass("expand");
		        				}
		        		    }
		        		}
		        		if(ajx_req1){
		        			ajx_req1.abort();
		        		}
						fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'dbVarScriptAddPopDynamic.html',
							type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
							cache: false,
		        			data: queryString,
		        			beforeSend: function (){
		        				showProgressBar();
		        			},complete: function (){
		        				hideProgressBar();
		        			},success: function(output) {
		        				if(output!="" && output!="0"){
		        					 var el = document.createElement( 'div' );
		        		             el.innerHTML = output;
		        		             var topLength = $(el).find('#txtDbConnectivityCheck').val();
		        		             var resultContent =topLength.split(":-:");
		        		             var result = resultContent[0];
		        		             var resultDesc = resultContent[1];
		        		             var find ='"';
		        		             var re = new RegExp(find, 'g');
		        		             resultDesc=resultDesc.replace(re,'');
		        		             if(result=="1"){
		        		            	 $.msgBox({
		        			         			title:"Success",
		        			         			content:"<message:message code='insSucc' javaScriptEscape='true' />",
		        			         		    type:"success",
		        			         		   afterClose: function() { lightclosereviewMapping(); }
		        			         		});
		        		             }else if(result=="2"){
		        		            	 $.msgBox({
		        			         			title:"Success",
		        				       	     	content:"<message:message code='modSucc' javaScriptEscape='true' />",
		        			         		    type:"success",
		        			         		   afterClose: function() { lightclosereviewMapping(); }
		        			         		});
		        		             }else{
		        		            	$.msgBox({
		        			       	        title:"Error",
		        			       	     	content:"<message:message code='insUnSucc' javaScriptEscape='true' />'"+resultDesc+"'",
		        			       	        type:"error"
		        			       	     });
		        		             }
		        				}else{
		        					$.msgBox({
		        		       	        title:"Error",
		        		       	     	content:"<message:message code='insUnSucc' javaScriptEscape='true' />'"+resultDesc+"'",
		        		       	        type:"error"
		        		       	     });
		        				}
		        			}
		        		}); 
		        		return false;
		        	}
		        }
		    }
		});
		return false;	
	}else{
		if(fnValidatePop()){
			var queryStringMappings=document.getElementById('txtPopDbVarName').value;
			var queryStringMappingValidate ="";
			var newRec=document.getElementById('txtParamNewRec').value;
			document.getElementById('txtDataDetPop').value=document.getElementById('txtPopDbVarName').value;
			var queryString= $("#frmDataAcqPop").serialize();
			queryString=queryString+'&newRec='+newRec;
			queryString=queryString+'&databaseType='+$('#lstdataTypePop option:selected').val();
			queryString=queryString+'&auditDbPop='+true;
			queryString=queryString+'&popDbLink='+document.getElementById('txtpopDburl').value;
			queryString=queryString+'&csrfPreventionSalt='+saltToken;
			
			if(document.getElementById('lightcontent')){
		        var c=$('#lightcontent').attr('class');
			    if(c!='white_overlaycontent ui-draggable expand' && c!='white_overlaycontent ui-draggable expand1' && c!='white_overlaycontent expand' && c!='white_overlaycontent expand1'){
					$(".slidingDiv").slideToggle();
					$(this).toggleClass("expanded");
					if(screen.height<=768){
						$('.white_overlaycontent').toggleClass("expand1");
					}else{
						$('.white_overlaycontent').toggleClass("expand");
					}
			    }
			}
			if(ajx_req1){
				ajx_req1.abort();
			}
			fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'dbVarScriptAddPopDynamic.html',
				type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
				data: queryString,
				beforeSend: function (){
					showProgressBar();
				},complete: function (){
					hideProgressBar();
				},success: function(output) {
					if(output!="" && output!="0"){
						 var el = document.createElement( 'div' );
			             el.innerHTML = output;
			             var topLength = $(el).find('#txtDbConnectivityCheck').val();
    		             var resultContent =topLength.split(":-:");
    		             var result = resultContent[0];
    		             var resultDesc = resultContent[1];
    		             var find ='"';
    		             var re = new RegExp(find, 'g');
    		             resultDesc=resultDesc.replace(re,'');
			             if(result=="1"){
			            	 $.msgBox({
				         			title:"Success",
				         			content:"<message:message code='insSucc' javaScriptEscape='true' />",
				         		    type:"success",
				         		   afterClose: function() { lightclosereviewMapping(); }
				         		});
			             }else if(result=="2"){
			            	 $.msgBox({
				         			title:"Success",
					       	     	content:"<message:message code='modSucc' javaScriptEscape='true' />",
				         		    type:"success",
				         		   afterClose: function() { lightclosereviewMapping(); }
				         		});
			             }else{
			            	$.msgBox({
				       	        title:"Error",
				       	     	content:"<message:message code='insUnSucc' javaScriptEscape='true' />'"+resultDesc+"'",
				       	        type:"error"
				       	     });
			             }
					}else{
						$.msgBox({
			       	        title:"Error",
			       	     	content:"<message:message code='insUnSucc' javaScriptEscape='true' />'"+resultDesc+"'",
			       	        type:"error"
			       	     });
					}
				}
			});
			return false;
		} 	
	}
}
 function fnValidateTest(){
	if((document.getElementById('txtPopDbConnectivityType').value =='-1')){
		$.msgBox({
			title:"<message:message code='databaseType' javaScriptEscape='true' />",
		    content:"<message:message code='alertPleaseSelectValuefor' javaScriptEscape='true' /> <message:message code='databaseType' javaScriptEscape='true' /> ",
		    type:"error",
		    afterClose: function() { 
			    $('#txtPopDbConnectivityType').chosen().trigger("liszt:activate");
			    document.getElementById('txtPopDbConnectivityType').focus(); }
		});
		return false;
	}
	<%
	List  tagList=new ArrayList();
	tagList=(ArrayList)session.getAttribute("QueryPopupResultMacro");
	tagList=(ArrayList)tagList.get(0);%>
	var serviceName="";
	var serviceID="";
<%-- 	<% for(int r =0;r < tagList.size();r++){%>
	if(!stringHasValue(document.getElementById('dynamicTd'+<%=r%>).value)){
		var name=$('#dynamicTd'+<%=r%>).attr('data-name');
		var Classname=$('#dynamicTd'+<%=r%>).attr('name');
		if(name=="Service Name"){
			serviceName=$('.'+Classname+'').val();
		}
		if(name=="Service ID"){
			serviceID=$('.'+Classname).val();
		} --%>
<%-- 		if(name!="Prefix" && name!="Suffix" && name!="Service Name"  && name!="Service ID"  ){
			 $.msgBox({
					title:"<message:message code='dbIp' javaScriptEscape='true' />",
				    content:"<message:message code='alertPleaseEnterValuefor' javaScriptEscape='true' />"+ name,
				    type:"error",
				    afterClose: function() { document.getElementById('dynamicTd'+<%=r%>).focus(); }
				});
		  return false;
		   } --%>		
		  <%--   else if(name=="Service Name" || name=="Service ID"){
			    if(!stringHasValue(serviceName) && !stringHasValue(serviceID)){
		      	 $.msgBox({
					title:"<message:message code='dbIp' javaScriptEscape='true' />",
			    	content:"<message:message code='alertPleaseEnterValuefor' javaScriptEscape='true' />"+ name,
			    	type:"error",
			    	afterClose: function() { document.getElementById('dynamicTd'+<%=r%>).focus(); }
				});
		      return false;		
			}   
		} --%>
	 /* } */
	 <%-- else{
			var name=$('#dynamicTd'+<%=r%>).attr('data-name');
			var Classname=$('#dynamicTd'+<%=r%>).attr('name');
			if(name=="Service Name"){
				serviceName=$('.'+Classname+'').val();
			}
			if(name=="Service ID"){
				serviceID=$('.'+Classname).val();
			}
	 }
	<%}%> --%>
	return true;
} 
function fnValidatePop(){
	var chkSpecialFlag = false;
	var displayTagName = "";
	var tagIdName="";
	if(!stringHasValue(document.getElementById('txtPopDbVarName').value)){
		$.msgBox({
			title:"<message:message code='variable' javaScriptEscape='true' /> <message:message code='name' javaScriptEscape='true' />",
		    content:"<message:message code='alertPleaseEnterValuefor' javaScriptEscape='true' /> <message:message code='variable' javaScriptEscape='true' /> <message:message code='name' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('txtPopDbVarName').focus(); }
		});
		return false;
	}
	$('.slidingDivreviewMapping #tableID tr').each(function(){
		var tagName= $(this).find("td:eq(0)  P").text();
		var tagValue=  $(this).find('td:eq(1)').find("input").val();
		var tagId =  $(this).find('td:eq(1)').find('input').attr("id");
		if(tagValue !=undefined) {
			if(tagValue.indexOf("#}") !=-1 && !chkSpecialFlag){
				chkSpecialFlag = true;
				displayTagName = tagName.trim();
				tagIdName =tagId.trim();
			}
		}
	});
	if(chkSpecialFlag){
		$.msgBox({
			title:displayTagName,
		    content:"Character #} is not allowed in '"+displayTagName+"'",
		    type:"error",
		    afterClose: function() { 
			    document.getElementById(tagIdName).focus(); }
		});
		return false
	}
	return true;
}

 function testConnection(){
	if(fnValidateTest()){
		var txtDatabaseConnectivityDetails=document.getElementById('txtDataDetPop').value;
		
				if(!stringHasValue(document.getElementById('txtpopDburl').value)){
					/*URL not der means form URL based on Input text*/
					if(document.getElementById('txtPopDbConnectivityType').value == "ORACLE"){
						fnGenerateOralceConnectionURL();
					}else if(document.getElementById('txtPopDbConnectivityType').value == "MYSQL"){
						fnGenerateMySqlConnectionURL();
					}else if(document.getElementById('txtPopDbConnectivityType').value == "MSSQL"){
						fnGenerateMsSqlConnectionURL();
					}else if(document.getElementById('txtPopDbConnectivityType').value == "POSTGRESQL"){
						fnGeneratePostgreSqlConnectionURL();
					}else if(document.getElementById('txtPopDbConnectivityType').value == "SYBASE"){
						fnGenerateSybaseConnectionURL();
					}
				}
			
		var dbUrl =document.getElementById('txtpopDburl').value;
		var saltToken = "<c:out value='${csrfPreventionSalt}'/>"
		var queryString='';
		queryString = $("#frmDataAcqPop").serialize();
		queryString =queryString+'&dburl='+encodeURIComponent(dbUrl);
		queryString =queryString+'&dbip='+$('#dynamicTd0').val();
		queryString =queryString+'&dbport='+$('#dynamicTd1').val();
		queryString =queryString+'&user='+$('#dynamicTd2').val();
		queryString =queryString+'&pwd='+$('#dynamicTd3').val();
		queryString =queryString+'&dbuser='+$('#dynamicTd2').val();
		queryString =queryString+'&dbpwd='+$('#dynamicTd3').val();
		queryString=queryString+'&csrfPreventionSalt='+saltToken;
		
		if(document.getElementById('lightcontent')){
	        var c=$('#lightcontent').attr('class');
		    if(c!='white_overlaycontent ui-draggable expand' && c!='white_overlaycontent ui-draggable expand1' && c!='white_overlaycontent expand' && c!='white_overlaycontent expand1'){
				$(".slidingDiv").slideToggle();
				$(this).toggleClass("expanded");
				if(screen.height<=768){
					$('.white_overlaycontent').toggleClass("expand1");
				}else{
					$('.white_overlaycontent').toggleClass("expand");
				}
		    }
		}
		if(ajx_req1){
			ajx_req1.abort();
		}
		fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'dbConnectivityTestDynamic.html',
			type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
			data: queryString,
			beforeSend: function (){
				showProgressBar();
			},complete: function (){
				hideProgressBar();
			},success: function(output) {
				if(output!="" && output!="0"){
					var el = document.createElement( 'div' );
	 	            el.innerHTML = output;
	 	            var topLength = $(el).find('#txtDbConnectivityCheck').val();
					var ErrorDesc = $(el).find('#txtErrorDesc').val();
					if(topLength=="1"){
						$.msgBox({ 
							title:"<message:message code='test' javaScriptEscape='true' />",
							content:"<message:message code='conSucc' javaScriptEscape='true' />",
							type:"success"
						});
					}else{
						$.msgBox({
							title:"<message:message code='test' javaScriptEscape='true' />",
							content:"<message:message code='conFail' javaScriptEscape='true' /><br/> '"+ErrorDesc+"'",
							type:"error"
						});
					}
				}else{
					$.msgBox({
						title:"<message:message code='test' javaScriptEscape='true' />",
						content:"<message:message code='sorryNoRecordsFound'/>",
						type:"error"
					});
				}
			}
		});
	}
} 
function fnblockAlphaSpecialLocal(e,vfield){
	try{
		if (window.event) {
			var charCode = e.keyCode;
		}else if (e) {
			var charCode = e.which;
		}else { return true; }
		if ((charCode > 47 && charCode < 58) || (charCode == 46)){
			var start = vfield.selectionStart,
			end = vfield.selectionEnd;
			vfield.setSelectionRange(start, end);
			return true;
		}else{
			return false;
		}
	}catch(err){
		alert(err.Description);
	}
}
function fnblockSpaceLocal(e,vfield){
	try{
		if (window.event) {
			var charCode = e.keyCode;
		}else if (e) {
			var charCode = e.which;
		}else { return true; }
		if ((charCode > 32 && charCode < 58) || (charCode == 95) || (charCode > 64 && charCode < 91) || (charCode > 96 && charCode < 123)){
			var start = vfield.selectionStart,
			end = vfield.selectionEnd;
			vfield.setSelectionRange(start, end);
			return true;
		}else{
			return false;
		}
	}catch(err){
		alert(err.Description);
	}
}

function ValidateIPaddress(){
	var ipformat = /^(25[0-5]|2[0-4][0-9]|[01]?[0-9][0-9]?)\.(25[0-5]|2[0-4][0-9]|[01]?[0-9][0-9]?)\.(25[0-5]|2[0-4][0-9]|[01]?[0-9][0-9]?)\.(25[0-5]|2[0-4][0-9]|[01]?[0-9][0-9]?)$/;  
		if(stringHasValue(document.getElementById('dynamicTd0').value)){
			if(!document.getElementById('dynamicTd0').value.match(ipformat)){
				$.msgBox({
					title:"<message:message code='dbIp' javaScriptEscape='true' />",
				    content:"Please enter Valid IP Address",
				    type:"error",
				    afterClose: function() { document.getElementById('dynamicTd0').focus(); }
				});
				return false;
			}
		}
	return true;
}

function fnUrlUpdate(update){
	if(!stringHasValue(update.value) && $.trim( update.value ) == ''){
		document.getElementById('htxtpopDburl').value=update.oldvalue;	
	}
}	
function urlOnChange(prop){
	if(!stringHasValue(document.getElementById('txtpopDburl').value) && $.trim($('#txtpopDburl').val()) == '')
		document.getElementById('txtpopDburl').value=document.getElementById('htxtpopDburl').value;
		
	if(document.getElementById('txtPopDbConnectivityType').value == "ORACLE"){
		fnGenerateOralceConnectionURL();
	}else if(document.getElementById('txtPopDbConnectivityType').value == "MYSQL"){
		if(fnValidatePop()){
		fnGenerateMySqlConnectionURL();
		}
	}
	else if(document.getElementById('txtPopDbConnectivityType').value == "MSSQL"){
		if(fnValidatePop()){
		fnGenerateMsSqlConnectionURL();
		}
	}
	else if(document.getElementById('txtPopDbConnectivityType').value == "POSTGRESQL"){
		fnGeneratePostgreSqlConnectionURL();
	}
}

function fnGenerateOralceConnectionURL(){
	var url = document.getElementById('txtpopDburl').value;
		var ip = $('.dbip').val();
		var port = $('.dbport').val();
		var user = $('.user').val();
		var pwd = $('.pwd').val();
		var service = $('.servicename').val();
		var sid = $('.sid').val();

		if(stringHasValue(service)){
			service=service;
		}else if(stringHasValue(sid)){
			service=sid;
		}
		
		if(!stringHasValue(ip)){
			ip="[IP]";
		}
		if(!stringHasValue(port)){
			port="[PORT]";
		}
		if(!stringHasValue(user)){
			user="[USERNAME]";
		}
		if(!stringHasValue(pwd)){
			pwd="[PASSWORD]";
		}
		if(!stringHasValue(service)){
			service="[SERVICE/SID]";
		}else if(!stringHasValue(service) && !stringHasValue(sid)){
			service="[SERVICE/SID]";
		}
		
		url = "jdbc:oracle:thin:"+"@"+ip+":"+port+":"+service;
	 	document.getElementById('txtpopDburl').value = url;
}

function fnGenerateMySqlConnectionURL(){
	var url = document.getElementById('txtpopDburl').value;
		var dbip = $('.dbip').val();
		var dbport = $('.dbport').val();
		var dbuser = $('.user').val();
		var dbpwd = $('.pwd').val();
		var dbname = $('.dbname').val();
		var timezone = $('.timezone').val();
		if(!stringHasValue(dbip)){
			dbip="[IP]";
		}
		if(!stringHasValue(dbport)){
			dbport="[PORT]";
		}
		if(!stringHasValue(dbuser)){
			dbuser="[USERNAME]";
		}
		if(!stringHasValue(dbpwd)){
			dbpwd="[PASSWORD]";
		}
		if(!stringHasValue(dbname)){
			dbname="";
		}
		if(!stringHasValue(timezone)){
			timezone="";
		}
		if(stringHasValue(dbname) && stringHasValue(timezone)){
			url="jdbc:mysql://"+dbip+":"+dbport+"/"+dbname+"?"+"useTimezone"+"=true@-:@"+"serverTimezone"+"="+timezone+"@-:@"+"user"+"="+dbuser+"@-:@"+"password"+"="+dbpwd;
		}else if(!stringHasValue(dbname) && stringHasValue(timezone)){
			url="jdbc:mysql://"+dbip+":"+dbport+"?"+"useTimezone"+"=true@-:@"+"serverTimezone"+"="+timezone+"@-:@"+"user"+"="+dbuser+"@-:@"+"password"+"="+dbpwd;
		}else if(stringHasValue(dbname)){
			url="jdbc:mysql://"+dbip+":"+dbport+"/"+dbname+"?"+"user"+"="+dbuser+"@-:@"+"password"+"="+dbpwd;
		}else{
			url="jdbc:mysql://"+dbip+":"+dbport+"?"+"user"+"="+dbuser+"@-:@"+"password"+"="+dbpwd;
			//jdbc:mysql://localhost/feedback?user=sqluser&password=sqluserp
		}
	 	document.getElementById('txtpopDburl').value = url;
}
function fnGenerateMsSqlConnectionURL(){

	var url = document.getElementById('txtpopDburl').value;
		var ip = $('.dbip').val();
		var port = $('.dbport').val();
		var user = $('.user').val();
		var pwd = $('.pwd').val();
		var dbname = $('.dbname').val();
		var dbinstance = $('.dbinstance').val();

		if(!stringHasValue(ip)){
			ip="[IP]";
		}
		if(!stringHasValue(port)){
			port="[PORT]";
		}
		if(!stringHasValue(user)){
			user="[USERNAME]";
		}
		if(!stringHasValue(pwd)){
			pwd="[PASSWORD]";
		}
		if(!stringHasValue(dbname)){
			dbname="";
		}
		if(!stringHasValue(dbinstance)){
			dbinstance="";
		}
		//url="jdbc:sqlserver://"+ip+":"+port+";databaseName="+dbname+";user="+user+";password="+pwd;
		 if(( stringHasValue(dbinstance) ) && (stringHasValue(dbname) )){
			url = "jdbc:sqlserver://"+ip+":"+port+";instanceName="+dbinstance+";databaseName="+dbname+";user="+user+";password="+pwd;
		}else if(( stringHasValue(dbinstance) )  && (!stringHasValue(dbname))){
			url = "jdbc:sqlserver://"+ip+":"+port+";instanceName="+dbinstance+";user="+user+";password="+pwd;
		}else if(( !stringHasValue(dbinstance) )  && (stringHasValue(dbname))){
			url = "jdbc:sqlserver://"+ip+":"+port+";databaseName="+dbname+";user="+user+";password="+pwd;
		}else{
			url = "jdbc:sqlserver://"+ip+":"+port+";databaseName="+dbname+";user="+user+";password="+pwd;
		}
	 	document.getElementById('txtpopDburl').value = url;
}
function fnGeneratePostgreSqlConnectionURL(){
	var url = document.getElementById('txtpopDburl').value;
		var ip = $('.dbip').val();
		var port = $('.dbport').val();
		var user = $('.user').val();
		var pwd = $('.pwd').val();
		var dbname = $('.dbname').val();
		
		if(!stringHasValue(ip)){
			ip="[IP]";
		}
		if(!stringHasValue(port)){
			port="[PORT]";
		}
		if(!stringHasValue(user)){
			user="[USERNAME]";
		}
		if(!stringHasValue(pwd)){
			pwd="[PASSWORD]";
		}
		if(!stringHasValue(dbname)){
			dbname="[DATABASENAME]";
		}
		url="jdbc:postgresql://"+ip+":"+port+"/"+dbname+"?"+"user"+"="+user+"&"+"password"+"="+pwd;	
		document.getElementById('txtpopDburl').value = url;
}
function fnGenerateSybaseConnectionURL(){
	var url = document.getElementById('txtpopDburl').value;
		var ip = $('.dbip').val();
		var port = $('.dbport').val();
		var user = $('.user').val();
		var pwd = $('.pwd').val();
		var servicename = $('.servicename').val();
		
		if(!stringHasValue(ip)){
			ip="[IP]";
		}
		if(!stringHasValue(port)){
			port="[PORT]";
		}
		if(!stringHasValue(user)){
			user="[USERNAME]";
		}
		if(!stringHasValue(pwd)){
			pwd="[PASSWORD]";
		}
		if(!stringHasValue(servicename)){
			servicename="[SERVICENAME]";
		}
		url = "jdbc:sybase:Tds:"+ip+":"+port+"?ServiceName="+servicename;
		document.getElementById('txtpopDburl').value = url;
}
function fnHiddenValue(Obj,index){
	var id = $(Obj).attr('id');
	$('#hidVarEncode'+index).text($('#'+id).val());	
}
$(document).ready(function() {
	var cenH=$('#center').parent().height();
	var mvH=0;
	if($('#divMakerVerifierInner').length>0){
		mvH=$('#divMakerVerifierInner').height();
	}
	var paramDbType="<%=paramDbType%>";
	document.getElementById('txtDataDetPop').value=document.getElementById('txtPopDbVarName').value;
	<%if(paramDbType!=null && paramDbType.equalsIgnoreCase("MACROVAR")){%>
		document.getElementById('txtPopDbConnectivityType').value="-1";
		$('#txtPopDbConnectivityType').trigger("liszt:updated");
	<%}else if(paramDbType!=null && !paramDbType.equalsIgnoreCase("MACROVAR")){%>
		document.getElementById('txtPopDbConnectivityType').value=paramDbType;
		$('#txtPopDbConnectivityType').trigger("liszt:updated");
	<%}else{%>
		document.getElementById('txtPopDbConnectivityType').value="-1";
		$('#txtPopDbConnectivityType').trigger("liszt:updated");
	<%}%>
	<%if(!paramVarName.equalsIgnoreCase(null) && !paramVarName.equalsIgnoreCase("")){%> 
	document.getElementById('txtPopDbVarName').readOnly = true; 
	$('#txtPopDbConnectivityType').trigger("liszt:updated");
	<%}%>
	var dataH=cenH - mvH+"px";
	$('#mainDiv').css('height',dataH); 
	
	$('.hidMaskEncode').hide();

});
</script>
<form  action="post" name="frmDataAcqPop" id="frmDataAcqPop">
	<input type="hidden" name="htxtmaker" id="htxtmaker" value="<%=dataAcqVb.getMaker()%>">
	<input type= "hidden" name="popVarName" id="txtpopVarName" value="<%=paramVarName%>">
	<input type="hidden" name="splCharReplace" id="htxtSplCharReplace" value="<%=dataAcqVb.getSplCharReplace()%>">
	<%-- <input type="hidden" name="csrfPreventionSalt" id="txtCsrfPreventionSalt" value="<c:out value='${csrfPreventionSalt}'/>"/> --%>
	<input type="hidden" name="htxtDBOffset" id="htxtDBOffset" value="<%=intRecCount%>">
	
	<div class="wowwindow-controlbar">
		<div class="close" style="cursor: pointer; margin-top: 5px;" onClick="lightclosereviewMapping();"></div>
		<span class="wowwindow-title"><message:message code="databaseConnectivityDetails" /></span>
	</div>
	<div class="slidingDivreviewMapping" style="display: block;padding-top:0px !important;">
	    <input type="hidden"  name="ParamNewRec" id="txtParamNewRec" value="<%=paramNewRec%>"/>
		<input type="hidden"  name="dbConnectivityCheck" id="txtDbConnectivityCheck" value="<%=dbConnectivityCheck%>"/>
		<input type="hidden"  name="errorDesc" id="txtErrorDesc" value="<%=testErrorDesc%>"/>	
		
		<table border="0" cellspacing="0" cellpadding="0" id="tableID" style="vertical-align: middle !important;padding:10px 0px 10px 0px !important;width: 50% !important;margin: auto !important;font-weight:normal;">
			<tr>
				<td nowrap id="tdID"><p><message:message code="variable" /> <message:message code="name" />&nbsp;</p></td>
				<td id="tdID" nowrap>
					<input type="text" data-value="<%=paramVarName!=null?paramVarName:""%>" onblur=" fnblockSpaceLocal(event, this);" onkeyup="return fnblockSpaceLocal(event, this);" onkeypress="return fnblockSpaceLocal(event, this);" 
					maxlength="50" style="width: 219px;text-transform: uppercase" autocomplete="off" size="20" 
					class=" x-form-text x-form-field" name="popDbVarName" id="txtPopDbVarName" 
					value="<%=paramVarName!=null?paramVarName:""%>">
				</td>
			</tr>
			<tr>
				<td nowrap id="tdID"><p><message:message code="databaseType" />&nbsp;</p></td>
				<td id="tdID">
				<select name="popDbConnectivityType" id="txtPopDbConnectivityType" style="width: 225px;" data-value="<%=paramDbType!=null?paramDbType:""%>"  onchange="fnDataBaseChngPop(this);" class='chosen-select' >
					<option value="-1"><message:message code="select" /></option>
					<%if(paramDbType !=null){
					for (Ctr = 0; Ctr < paramConTypeArr.size(); Ctr++) {
					      vObjAlphaTab = (AlphaSubTabVb) paramConTypeArr.get(Ctr);
						  if (paramDbType.equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){
					%>
					<option Selected value="<%=vObjAlphaTab.getAlphaSubTab()%>"><%=vObjAlphaTab.getDescription().trim()%></option>
					<%} else {%>
					<option value="<%=vObjAlphaTab.getAlphaSubTab()%>"><%=vObjAlphaTab.getDescription().trim()%></option>
					<%}}}%>
				</select>
					<input type="hidden"   onchange ="fnUrlUpdate(this);" onfocus="this.oldvalue = this.value;"  
					 style="width: 219px;" size="20" class=" x-form-text x-form-field" name="popDburl" id="txtpopDburl" value='<%=dburl !=null?dburl :""%>' >
				</td>
			</tr>
			 <%if(paramsDB.size() !=0 || paramsDB !=null){
			 for(int t =0;t<paramsDB.size();t++){
				  String tagName = paramsDB.get(t).getTagName().replaceAll("_", "").toLowerCase();
				  String displayName = paramsDB.get(t).getDisplayName();
			  	%> 
			  	<% if(tagName.equalsIgnoreCase("dbip")) {%>
			          <tr class="dymAcqTag" id="dynamicTr<%=t%>" data-tagname="<%=tagName%>" data-name="<%=paramsDB.get(t).getTagName()%>" data-encrypt="<%=ValidationUtil.isValid(paramsDB.get(t).getEncryption())?paramsDB.get(t).getEncryption():""%>">  
			            <td nowrap id="tdID"><p><%=displayName%>&nbsp;</p></td>
		   					<td id="tdID" nowrap>
			   				<input class=" x-form-text x-form-field <%=tagName%>" <%if(paramsDB.get(t).getMasked().equalsIgnoreCase("YES")){%> type="password"  onchange="urlOnChange(this);" onkeyup="fnHiddenValue(this,<%=t%>)" <%}else{%> type="text" onchange="urlOnChange(this);" <%}%> data-name="<%=paramsDB.get(t).getTagName()%>" data-encrypt="<%=ValidationUtil.isValid(paramsDB.get(t).getEncryption())?paramsDB.get(t).getEncryption():""%>" onfocus="this.oldvalue = this.value;" 
			   				autocomplete="off" style="width:220px; text-align:left;"  autocomplete="off" size="20" 
			   				onblur=" return ValidateIPaddress();" onkeyup="return fnblockAlphaSpecialLocal(event, this);" onkeypress="return fnblockAlphaSpecialLocal(event, this);" 
			   				value=""
							name="dynamicTd<%=t%>" id="dynamicTd<%=t%>">
							</td>
							<td>
								<input type="hidden" name="dynamicTag<%=t%>" id="dynamicTag<%=t%>" value="<%=paramsDB.get(t).getTagName().toUpperCase()%>"/>
								<input type="hidden"  name="dynamicEncrypt<%=t%>" id="dynamicEncrypt<%=t%>" value="<%=paramsDB.get(t).getEncryption()%>"/>
							</td>
		              </tr>	   
			   <%}else if(tagName.equalsIgnoreCase("dburl")) {%>
			     <tr class="dymAcqTag"id="dynamicTr<%=t%>" data-tagname="<%=tagName%>" data-name="<%=paramsDB.get(t).getTagName()%>" data-encrypt="<%=ValidationUtil.isValid(paramsDB.get(t).getEncryption())?paramsDB.get(t).getEncryption():""%>">  
			            <td nowrap id="tdID"><p><%=paramsDB.get(t).getDisplayName()%>&nbsp;</p></td>
		   					<td id="tdID" nowrap>
			   				<input class=" x-form-text x-form-field <%=tagName%>"  <%if(paramsDB.get(t).getMasked().equalsIgnoreCase("YES")){%> type="password"  onchange="urlOnChange(this);" onkeyup="fnHiddenValue(this,<%=t%>)" <%}else{%> type="text" onchange="urlOnChange(this);" <%}%> data-name="<%=paramsDB.get(t).getTagName()%>"  onfocus="this.oldvalue = this.value;" 
			   				autocomplete="off" style="width:220px; text-align:left;"  autocomplete="off" size="20" 
			   				value="" name="dynamicTd<%=t%>" id="dynamicTd<%=t%>">
						 	 <%-- <span  class="hidMaskEncode" id="hidVarEncode<%=t%>" ></span> --%>
							</td>
							<td>
								<input type="hidden" name="dynamicTag<%=t%>" id="dynamicTag<%=t%>" value="<%=paramsDB.get(t).getTagName().toUpperCase()%>"/>
								<input type="hidden" name="dynamicEncrypt<%=t%>" id="dynamicEncrypt<%=t%>" value="<%=paramsDB.get(t).getEncryption()%>"/>
							</td>
		            </tr>

			   <%}else{%>
			     <tr class="dymAcqTag"id="dynamicTr<%=t%>" data-tagname="<%=tagName%>" data-name="<%=paramsDB.get(t).getTagName()%>" data-encrypt="<%=ValidationUtil.isValid(paramsDB.get(t).getEncryption())?paramsDB.get(t).getEncryption():""%>">  
			            <td nowrap id="tdID"><p><%=paramsDB.get(t).getDisplayName()%>&nbsp;</p></td>
		   					<td id="tdID" nowrap>
			   				<input class=" x-form-text x-form-field <%=tagName%>"  <%if(paramsDB.get(t).getMasked().equalsIgnoreCase("YES")){%> type="password"  onchange="urlOnChange(this);" onkeyup="fnHiddenValue(this,<%=t%>)" <%}else{%> type="text" onchange="urlOnChange(this);" <%}%> data-name="<%=paramsDB.get(t).getTagName()%>"  onfocus="this.oldvalue = this.value;" 
			   				autocomplete="off" style="width:220px; text-align:left;"  autocomplete="off" size="20" 
			   				value="" name="dynamicTd<%=t%>" id="dynamicTd<%=t%>">
						 	 <%-- <span  class="hidMaskEncode" id="hidVarEncode<%=t%>" ></span> --%>
							</td>
							<td>
								<input type="hidden" name="dynamicTag<%=t%>" id="dynamicTag<%=t%>" value="<%=paramsDB.get(t).getTagName().toUpperCase()%>"/>
								<input type="hidden" name="dynamicEncrypt<%=t%>" id="dynamicEncrypt<%=t%>" value="<%=paramsDB.get(t).getEncryption()%>"/>
							</td>
		            </tr>
		       <%-- <script>
				   var valSingleCot = "<%=ValidationUtil.isValid(paramsDB.get(t).getTagValue())?String.valueOf(paramsDB.get(t).getTagValue()).replaceAll("\"", "#}"):""%>";
				   var regrex = new RegExp('#}', 'g');
				   valSingleCot = valSingleCot.replace(regrex, '\"');
				   document.getElementById('dynamicTd'+<%=t%>).value=valSingleCot;
			   </script> --%>
		       <%}%>
		      <%}}%> 
		      	<tr>
  				<td nowrap id="tdID"><p>DB URL</p></td>
				<td id="tdID" nowrap>
					<input type="hidden" name="hPopDburl" id="htxtpopDburl" value="" >
					<input type="text"   onchange ="fnUrlUpdate(this);" onfocus="this.oldvalue = this.value;"  
					 style="width: 219px;" size="20" class=" x-form-text x-form-field" name="popDburl" id="txtpopDburl" value='<%=dburl !=null?dburl :""%>' >
				</td>
				<script>
				   var valSingleCotUrl = "<%=ValidationUtil.isValid(dburl)?String.valueOf(dburl).replaceAll("\"", "#}"):""%>";
				   var regrex = new RegExp('#}', 'g');
				   valSingleCotUrl = valSingleCotUrl.replace(regrex, '\"');
				   document.getElementById('txtpopDburl').value=valSingleCotUrl;
			   </script>
			</tr> 	   
 		</table>
 		
	
		<div style="background-color: #D4EEF9 !important" >
		<div id="hidVarEncode123"></div>
  			<table id="btnOnlyClose" border="0" width="80%" align="center">
  				<tr>
					<td  id="tdClear" style="width:10%"></td>
				    <td  id="imgClear1" > 
				      <div align="center" id="imgClear2" >
				       <a href="#" title="Test" class="button clear" style="width: 40px;" onclick="testConnection()">Test</a>
				      </div>
				    </td>
				    
					<td id="tdClose" style="width:10%"></td>
				    <td id="imgClose1" > 
					    <div align="center" id="imgClose2" >
					    	<a href="#" title="Ok" class="button add" onclick="okMacroMapping()">Ok</a>
					    </div>
				    </td>
				     
					<td  id="tdDelete"  style="width:10%"></td>
					<td  id="imgDelete1" > 
				    	<div align="center" id="imgDelete2" >
							<a href="#" title="Cancel" class="button reject" style="width: 40px;" onclick="lightclosereviewMapping();">Cancel</a>
						</div>
					</td>
				</tr>
			</table>
		</div>
	</div>
</form>
<script>
	 <% for (int t = 0; t < paramsDB.size(); t++) {
				String displayValue = ValidationUtil.isValid(paramsDB.get(t).getTagValue())? paramsDB.get(t).getTagValue(): "";
				String tagName = paramsDB.get(t).getTagName().replaceAll("_", "").toLowerCase();
				if(tagName.equalsIgnoreCase("dburl")){
					displayValue = dburl;
				}
				%>
						$('#dynamicTd'+<%=t%>).val('<%=displayValue%>');
  			
  	   		
  	<%}%>
</script>