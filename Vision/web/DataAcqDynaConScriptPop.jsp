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
<%@include file="StringUtils.jsp" %>
<script src="js/jquery-ui.js"></script>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<%	/* JSP Variables Initialisation */
	String actionType = "Clear";
	String strMakerName       = "";
	String strResult = "";
	String strSeverity = "S";
	int Ctr =0;
	AlphaSubTabVb vObjAlphaTab = null;
	String strVerifierName    = "";
	ExceptionCode exceptionCode = null;
	String paramConnectivityType = "";
	String serverip="";
	String serverhostname="";
	String serveruser="";
	String serverpwd="";
	String serverport="";
	String paramVarName = "";
	String paramNewRec = "";
	ArrayList paramConTypeArr = null;
	DataAcquisitionDynamicVb  dataAcqVb  = null;
	ArrayList<DataAcquisitionDynamicVb> paramsAC = null;
	HttpSession httpses = request.getSession();
	int queryPopupLength = -1;
	int tabCount=0;
	int intRecCount=0;
	String ConnectivityCheck="";
	if(httpses.getAttribute("QueryPopupConnectMacro")!=null){
		List list = (ArrayList) httpses.getAttribute("QueryPopupConnectMacro");
		if (list != null && list.size()>0){
		paramsAC = (ArrayList) list.get(0);
		paramConTypeArr=(ArrayList) list.get(1);
		paramConnectivityType=(String)list.get(2);
		paramVarName=(String)list.get(3);
		paramNewRec=(String)list.get(4);
		intRecCount=paramsAC.size();

	  }
	}
	if(httpses.getAttribute("ConnectivityCheck")!=null){
		 ConnectivityCheck= (String) httpses.getAttribute("ConnectivityCheck");
	}
	if("Clear".equalsIgnoreCase(actionType)){
		dataAcqVb  = new DataAcquisitionDynamicVb ();
	}
%>
<script>
var queryStringClose="";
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
	if((document.getElementById('txtPopConnectivityType').value =='-1')){
		$.msgBox({
			title:"<message:message code='connectivitytype' javaScriptEscape='true' />",
		    content:"<message:message code='alertPleaseSelectValuefor' javaScriptEscape='true' /> <message:message code='connectivitytype' javaScriptEscape='true' /> ",
		    type:"error",
		    afterClose: function() { 
			    $('#txtPopConnectivityType').chosen().trigger("liszt:activate");
			    document.getElementById('txtPopConnectivityType').focus(); }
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
function fnConnectivityTypePop(PopConnectivityType){
     var lstConnectivityType=document.getElementById(PopConnectivityType).value;
     var lstConnectivityDetail=document.getElementById('txtpopVarName').value;
     var popDbVarName =document.getElementById('txtPopDbVarName').value;
     var  flag ="true" 
	var queryString='';
	queryString = $("#frmVisionMacroMap").serialize();
	queryString=queryString+'&ConType='+lstConnectivityType;	 
	queryString=queryString+'&conDet='+lstConnectivityDetail;
	 queryString=queryString+'&flag='+flag;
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
	fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'connectivityDetailsPopDynamic.html',
		type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		data: queryString,
		beforeSend: function (){
			document.getElementById('lightcontentreviewMapping').style.display='none';
			document.getElementById('fadecontentreviewMapping').style.display='none';	
			//showProgressBar();
		},complete: function (){
			//hideProgressBar();
			document.getElementById('txtPopDbVarName').value=popDbVarName;
			document.getElementById('txtConnectDetPop').value=popDbVarName;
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

function okMacroMapping(){
var dynScriptFormation ="{CONNECTIVITY_TYPE:#CONSTANT$@!"
	if(document.getElementById('txtParamNewRec').value=="false"){
		$.msgBox({
		    title:"<message:message code='confirm' javaScriptEscape='true' />",
		    content:"<message:message code='alertDoYouWantToOverrideExistingRecord' javaScriptEscape='true' />?",
		    type: "confirm",
		    buttons: [{ value: "<message:message code='yes' javaScriptEscape='true' />" }, { value: "<message:message code='no' javaScriptEscape='true' />" }],
		    success: function (result) {
		        if (result == "<message:message code='yes' javaScriptEscape='true' />") {
		        	if(fnValidatePop()){
		    			var queryStringMapping=document.getElementById('txtPopDbVarName').value;
		    			var queryStringMappingValidate ="";
		    			var newRec=document.getElementById('txtParamNewRec').value;
		    if(stringHasValue(document.getElementById('txtPopConnectivityType').value) && " "!=document.getElementById('txtPopConnectivityType').value){
		            dynScriptFormation=dynScriptFormation+document.getElementById('txtPopConnectivityType').value+"#}{";
	                }  			
		    $( ".dymAcqTag" ).each(function( index ) {
		     var tagClsName= $( this ).attr('data-tagname');
		     var exactTagName=$( this ).attr('data-name');
			 exactTagName = exactTagName.replace(/\s/g,"_");
	        	dynScriptFormation=dynScriptFormation+exactTagName+":#CONSTANT$@!"+$('.'+tagClsName+'').val()+"#}{";
	          });
		        dynScriptFormation=dynScriptFormation.substring(0,dynScriptFormation.length - 1);
		        document.getElementById('txtConnectDetPop').value=document.getElementById('txtPopDbVarName').value;
                   		var queryString= $("#frmVisionMacroMap").serialize();
                   		queryString=queryString+'&newRec='+newRec;
                   		queryString=queryString+'&connectScript='+encodeURIComponent(dynScriptFormation);
                   		queryString=queryString+'&databaseType='+$('#lstConnectivityPop option:selected').val();
			        	queryString=queryString+'&AuditDbPop='+true;
			        	queryString=queryString+'&ConnetPopOperation='+'ConnectionDetails';
			        	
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
		    			fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'varScriptAddPopDynamic.html',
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
			var queryStringMapping=document.getElementById('txtPopDbVarName').value;
			var queryStringMappingValidate ="";
			var newRec=document.getElementById('txtParamNewRec').value;
			if(stringHasValue(document.getElementById('txtPopConnectivityType').value) && " "!=document.getElementById('txtPopConnectivityType').value){
		       dynScriptFormation=dynScriptFormation+document.getElementById('txtPopConnectivityType').value+"#}{";
	          }  			
			$( ".dymAcqTag" ).each(function( index ) {
		     var tagClsName= $( this ).attr('data-tagname');
		     var exactTagName=$( this ).attr('data-name');
			 exactTagName = exactTagName.replace(/\s/g,"_");
	        	dynScriptFormation=dynScriptFormation+exactTagName+":#CONSTANT$@!"+$('.'+tagClsName+'').val()+"#}{";
	          });
		        dynScriptFormation=dynScriptFormation.substring(0,dynScriptFormation.length - 1);
			document.getElementById('txtConnectDetPop').value=document.getElementById('txtPopDbVarName').value;
			
			/*var invalidFlag= $('#txtOverrideInvalidValue_yes'+curValidationRuleID).attr('data-value');*/
			var queryString= $("#frmVisionMacroMap").serialize();
			queryString=queryString+'&newRec='+newRec;
			queryString=queryString+'&connectScript='+encodeURIComponent(dynScriptFormation);
       		queryString=queryString+'&databaseType='+$('#lstConnectivityPop option:selected').val();
        	queryString=queryString+'&AuditDbPop='+true;
        	queryString=queryString+'&ConnetPopOperation='+'ConnectionDetails';
			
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
			fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'varScriptAddPopDynamic.html',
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
function paramChangeFunc(divColumns,divConstant,obj){
	var val=$(obj).val();
	if(val =="COLUMN"){
	   document.getElementById(divConstant).style.display="none";
	   document.getElementById(divColumns).style.display="block";
	}else{
	   document.getElementById(divColumns).style.display="none";
	   document.getElementById(divConstant).style.display="block";
	}
	return false;
}

function checkBoxDisableNo(chkObj,updateField){
	   var name = chkObj.id;
	   document.getElementById(name).value="";
	   document.getElementById(name).value="Y";
	   document.getElementById(updateField).value="Y";
}

function checkBoxDisableYes(chkObj,updateField){
	var name = chkObj.id;
	document.getElementById(name).value="";
	document.getElementById(name).value="N";
	document.getElementById(updateField).value="N";
}

function fnErrorCode(txterrorCode, txtErrorCodeDesc,title){
	var query = "select ERROR_CODE,ERROR_DESCRIPTION from ERROR_CODES where error_status = 0";
	var errorCodes = document.getElementById(txterrorCode).value;
	if(stringHasValue(errorCodes)){
		query =  query+" AND ERROR_CODE LIKE ___"+errorCodes+"---! ";
	}
	query = query + " ORDER BY ERROR_CODE";
	fnQueryString(txterrorCode,'', txtErrorCodeDesc, "<message:message code='errorCodes'/>", "<message:message code='description'/>", '', title, query, 2);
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
			/* vfield.value = vfield.value.toUpperCase() */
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
			/* vfield.value = vfield.value.toUpperCase() */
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
	return false;
}
$(document).ready(function() {
	var cenH=$('#center').parent().height();
	var mvH=0;
	if($('#divMakerVerifierInner').length>0){
		mvH=$('#divMakerVerifierInner').height();
	}
	document.getElementById('txtConnectDetPop').value=document.getElementById('txtPopDbVarName').value;
	<%if(paramConnectivityType!=null && paramConnectivityType.equalsIgnoreCase("MACROVAR")){%>
		document.getElementById('txtPopConnectivityType').value="-1";
		$('#txtPopConnectivityType').trigger("liszt:updated");
	<%}else if(paramConnectivityType!=null && paramConnectivityType!="MACROVAR"){%>
		var paramConnectivityType="<%=paramConnectivityType%>";
		document.getElementById('txtPopConnectivityType').value=paramConnectivityType;
		$('#txtPopConnectivityType').trigger("liszt:updated");
	<%}%>
	<%if(!paramVarName.equalsIgnoreCase(null) && !paramVarName.equalsIgnoreCase("")){%> 
	document.getElementById('txtPopDbVarName').readOnly = true; 
	$('#txtPopConnectivityType').trigger("liszt:updated");
	<%}%>	
	var dataH=cenH - mvH+"px";
	$('#mainDiv').css('height',dataH);

});
</script>
<form  action="post" name="frmVisionMacroMap" id="frmVisionMacroMap">
	<input type= "hidden" name="htxtDynamicColumns" id="txtDynamicColumns" value="<%=paramsAC.size()%>">
	<input type= "hidden" name="popVarName" id="txtpopVarName" value="<%=paramVarName%>">
	<input type="hidden" name="csrfPreventionSalt" id="txtCsrfPreventionSalt" value="<c:out value='${csrfPreventionSalt}'/>"/>
	<div class="wowwindow-controlbar">
		<div class="close" style="cursor: pointer; margin-top: 5px;" onClick="lightclosereviewMapping();"></div>
		<span class="wowwindow-title"><message:message code="connectivitydetails" /></span>
	</div>
	<div class="slidingDivreviewMapping" style="display: block;padding-top:0px !important;">
	<input type="hidden"  name="ConnectivityCheck" id="txtDbConnectivityCheck" value="<%=ConnectivityCheck%>"/>
		<input type="hidden"  name="ParamNewRec" id="txtParamNewRec" value="<%=paramNewRec%>"/>
				<table border="0" cellspacing="0" cellpadding="0" id="tableID" style="vertical-align: middle !important;padding:10px 0px 10px 0px !important;width: 50% !important;margin: auto !important;font-weight:normal;">     
			<tr>
				<td nowrap id="tdID"><p><message:message code="variable" /> <message:message code="name" />&nbsp;</p></td>
				<td id="tdID" nowrap>
					<input type="text" data-value="<%=paramVarName!=null?paramVarName:""%>" onblur=" fnblockSpaceLocal(event, this);"  onkeyup="return fnblockSpaceLocal(event, this);" onkeypress="return fnblockSpaceLocal(event, this);" 
					maxlength="50" style="width: 219px;text-transform: uppercase" autocomplete="off" size="20" 
					class=" x-form-text x-form-field" name="popDbVarName" id="txtPopDbVarName" 
					value="<%=paramVarName!=null?paramVarName:""%>">
				</td>
			</tr>
			<tr>
				<td nowrap id="tdID"><p><message:message code="connectivitytype" />&nbsp;</p></td>
				<td id="tdID">
				<select name="popConnectivityType" id="txtPopConnectivityType" style="width: 225px;" data-value="<%=paramConnectivityType!=null?paramConnectivityType:""%>" onchange="fnConnectivityTypePop('txtPopConnectivityType');" class='chosen-select' >
					<option value="-1"><message:message code="select" /></option>
					<%if(paramConnectivityType !=null){
					for (Ctr = 0; Ctr < paramConTypeArr.size(); Ctr++) {
					      vObjAlphaTab = (AlphaSubTabVb) paramConTypeArr.get(Ctr);
						  if (paramConnectivityType.equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){
					%>
					<option Selected value="<%=vObjAlphaTab.getAlphaSubTab()%>"><%=vObjAlphaTab.getDescription().trim()%></option>
					<%} else {%>
					<option value="<%=vObjAlphaTab.getAlphaSubTab()%>"><%=vObjAlphaTab.getDescription().trim()%></option>
					<%}}}%>
				</select>
				</td>
			</tr>
			  <%if(paramsAC.size() !=0 || paramsAC !=null){ 
			  for(int t =0;t<paramsAC.size();t++){
				  String tagName = paramsAC.get(t).getTagName().replaceAll(" ", "").toLowerCase();
			  	%>  
			  	 <% if(tagName.equalsIgnoreCase("serverip")) {%>
			          <tr class="dymAcqTag"id="dynamicTr<%=t%>" data-tagname="<%=tagName%>" data-name="<%=paramsAC.get(t).getTagName()%>">  
			            <td nowrap id="tdID"><p><%=paramsAC.get(t).getDisplayName()%>&nbsp;</p></td>
		   					<td id="tdID" nowrap>
			   				<input class=" x-form-text x-form-field <%=tagName%>" type="text"  autocomplete="off"  data-name="<%=paramsAC.get(t).getTagName()%>"style="width:220px; text-align:left;"  autocomplete="off" size="20" 
			   				onblur=" return ValidateIPaddress();" onkeyup="return fnblockAlphaSpecialLocal(event, this);" onkeypress="return fnblockAlphaSpecialLocal(event, this);"
			   				value='<%=paramsAC.get(t).getTagValue() !=null ?paramsAC.get(t).getTagValue():""%>'
							name="<%=tagName%>" id="dynamicTd<%=t%>"></td>
		              </tr>	
		              <%}else{%>
		              <tr class="dymAcqTag"id="dynamicTr<%=t%>" data-tagname="<%=tagName%>" data-name="<%=paramsAC.get(t).getTagName()%>"> 
			            <td nowrap id="tdID"><p><%=paramsAC.get(t).getDisplayName()%>&nbsp;</p></td>
		   					<td id="tdID" nowrap>
		   					<%if(!"SERVER_PWD".equalsIgnoreCase(paramsAC.get(t).getTagName())){%>
				   				<input class=" x-form-text x-form-field <%=tagName%>" type="text" data-name="<%=paramsAC.get(t).getTagName()%> autocomplete="off" style="width:220px; text-align:left;"  autocomplete="off" size="20" value='<%=paramsAC.get(t).getTagValue() !=null ?paramsAC.get(t).getTagValue():""%>'
								name="<%=tagName%>" id="dynamicTd<%=t%>">
							<%}else{%>
								<input class=" x-form-text x-form-field <%=tagName%>" type="password" data-name="<%=paramsAC.get(t).getTagName()%> autocomplete="off" style="width:220px; text-align:left;border:1px solid #29abe1;"  autocomplete="off" size="20" value='<%=paramsAC.get(t).getTagValue() !=null ?paramsAC.get(t).getTagValue():""%>'
								name="<%=tagName%>" id="dynamicTd<%=t%>">
							<%}%>
							</td>
							
		              </tr>
		               <script>
						   var valSingleCot = "<%=ValidationUtil.isValid(paramsAC.get(t).getTagValue())?String.valueOf(paramsAC.get(t).getTagValue()).replaceAll("\"", "#}"):""%>";
						   var regrex = new RegExp('#}', 'g');
						   valSingleCot = valSingleCot.replace(regrex, '\"');
						   document.getElementById('dynamicTd'+<%=t%>).value=valSingleCot;
			          </script>	   
		              <%}%>
			   <%}}%>

		</table>
		<div style="background-color: #D4EEF9 !important" >
  			<table id="btnOnlyClose" border="0" width="50%" align="center">
  				<tr>
					<td  id="tdClear" style="width:10%"></td>
				    <td  id="imgClear1" > 
				      <div align="center" id="imgClear2" >
				       <a href="#" title="Ok" class="button add" onclick="okMacroMapping()">Ok</a>
				      </div>
				    </td>
				    
					<td id="tdClose" style="width:10%"></td>
				    <td id="imgClose1" > 
					    <div align="center" id="imgClose2" >
					    	<a href="#" title="Cancel" class="button reject"  style="width: 45px" onclick="lightclosereviewMapping();">Cancel</a>
					    </div>
				    </td>
				</tr>
			</table>
		</div>
	</div>
</form>