<%@page import="com.vision.util.ValidationUtil"%>
<%@include file="taglib_includes.jsp" %>
<%@include file="MagnifierFunction.jsp"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@page import="com.vision.util.Constants"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.vb.FinMthBalancesVb"%>
<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@include file="StringUtils.jsp"%>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<%	/* JSP Variables Initialisation */

  	String actionType         = "Clear";
  	String strResult          = "";
  	String strSeverity = "S";
  	int Ctr                   = 0;
  	HttpSession httpses       = request.getSession();
  	String strMakerName       = "";
	String strVerifierName    = "";
	FinMthBalancesVb finMthBalancesVb = null;
	NumSubTabVb vObjNumTab   = null;
	AlphaSubTabVb vObjAlphaTab = null;
	ExceptionCode exceptionCode = null;
	ArrayList accrualStatusAC= null;
	ArrayList sourceIdAC= null;
	ArrayList recordTypeAC= null;
	ArrayList visionSbuAC= null;
	int queryPopupLength = -1;
	if(session.getAttribute("QueryPopupResult")!=null){
		String listResult =(String) session.getAttribute("QueryPopupResult");
		queryPopupLength = Integer.parseInt(listResult);
	}	
	if(httpses.getAttribute("pageLoadValues") != null){
		List list = (ArrayList)httpses.getAttribute("pageLoadValues");	
		if (list != null && list.size()>0){
			visionSbuAC = (ArrayList) list.get(0);
			accrualStatusAC = (ArrayList) list.get(1);
			sourceIdAC = (ArrayList) list.get(2);
			recordTypeAC = (ArrayList) list.get(3);
			
			
		}
	}
	if("Clear".equalsIgnoreCase(actionType)){
		finMthBalancesVb = new FinMthBalancesVb();
	}
	if(request.getAttribute("ExceptionCode")!=null){
		exceptionCode = (ExceptionCode)request.getAttribute("ExceptionCode");
		strResult = exceptionCode.getErrorMsg();
		strResult = strResult.replace("'", "");
		strResult = strResult.replace('"', ' ');
		strResult = strResult.replaceAll("  ", "");
		strResult = strResult.trim();		
		if(exceptionCode.getErrorCode() == 1){
			strSeverity = "S";
		}else{
			strSeverity = "F";
			if(strResult.indexOf("]; ORA-")>0)
				strResult = strResult.substring(0, strResult.indexOf("]; ORA-"));			
		}
		finMthBalancesVb = (FinMthBalancesVb)exceptionCode.getOtherInfo();
		actionType = exceptionCode.getActionType();
	}
		if(request.getAttribute("QueryResults") != null){
		List queryList = (ArrayList)request.getAttribute("QueryResults");
		actionType = (String)queryList.get(0);
		exceptionCode = (ExceptionCode)queryList.get(1);
		finMthBalancesVb = (FinMthBalancesVb)exceptionCode.getOtherInfo();
		if(exceptionCode.getErrorCode()==16){
			strSeverity = "F";
			strResult = exceptionCode.getErrorMsg();
		}
	}
	String popup  ="";
%>
<script>
var dbStatus = '<%=finMthBalancesVb.getDbStatus()%>';
screenVerificationReqd = '<%=finMthBalancesVb.isVerificationRequired()%>';
actionType = '<%=actionType%>';
actionSeverity = 'S';
recordMaker = '<%=finMthBalancesVb.getMaker()%>';
recordIndicator = '<%=finMthBalancesVb.getRecordIndicator()%>';
actionSeverity = '<%=strSeverity%>';

isReadOnlyScreen = true;

function fnUpdateRestriction(){
	if(updateRestriction == "Y"){
		if(stringHasValue(updateRestCountry)){
			document.frmFinMthBalances.txtCountry.value = updateRestCountry;
			document.frmFinMthBalances.txtCountry.disabled = true;
			$("#imgCountry").removeAttr('onclick');
			$("#imgCountry").css('cursor','default');
		}
		if(stringHasValue(updateRestLeBook)){
			document.frmFinMthBalances.txtLeBook.value = updateRestLeBook;
			document.frmFinMthBalances.txtLeBook.disabled = true;
			$("#imgLeBook").removeAttr('onclick');
			$("#imgLeBook").css('cursor','default');
		}
	}
}

function disableKeyFields(booleanValue){	
	document.frmFinMthBalances.txtCountry.disabled = booleanValue;
	document.frmFinMthBalances.txtLeBook.disabled = booleanValue;
	document.frmFinMthBalances.txtCustomerId.disabled = booleanValue;
	document.frmFinMthBalances.txtContractId.disabled = booleanValue;
	document.frmFinMthBalances.txtBsGl.disabled = booleanValue;
	document.frmFinMthBalances.txtPlGl.disabled = booleanValue;
	document.frmFinMthBalances.txtGLEnrichId.disabled = booleanValue;
	document.frmFinMthBalances.txtCurrency.disabled = booleanValue;
	document.frmFinMthBalances.txtMisCurrency.disabled = booleanValue;
	document.frmFinMthBalances.lstRecordType.disabled = booleanValue;
	document.frmFinMthBalances.lstSourceId.disabled = booleanValue;
	document.frmFinMthBalances.txtVisionOuc.disabled = booleanValue;
	document.frmFinMthBalances.txtOriginalOuc.disabled = booleanValue;
	document.frmFinMthBalances.lstVisionSbu.disabled = booleanValue;
	document.frmFinMthBalances.txtCostCenter.disabled = booleanValue;
	document.frmFinMthBalances.txtAccountOfficer.disabled = booleanValue;
	document.frmFinMthBalances.lstAccrualStatus.disabled = booleanValue;
	document.frmFinMthBalances.txtFinancialAttribute1.disabled = booleanValue;
	document.frmFinMthBalances.txtFinancialAttribute2.disabled = booleanValue;
	document.frmFinMthBalances.txtFinancialAttribute3.disabled = booleanValue;
	document.frmFinMthBalances.txtCreditLine.disabled = booleanValue;
	document.frmFinMthBalances.txtPoolCode.disabled = booleanValue;
	document.frmFinMthBalances.txtOfficeAccount.disabled = booleanValue;
	document.frmFinMthBalances.txtCustomerIdMgt.disabled = booleanValue;
	if(booleanValue == true){
		$("#imgCountry").css('cursor','default');
		$("#imgLeBook").css('cursor','default');
		$("#imgCustomerId").css('cursor','default');
		$("#imgCustomerIdMgt").css('cursor','default');
		$("#imgBsGl").css('cursor','default');
		$("#imgPlGl").css('cursor','default');
		$("#imgGlEnrichId").css('cursor','default');
		$("#imgPoolCodes").css('cursor','default');
		$("#imgtxtVisionOuc").css('cursor','default');
		$("#imgOrgOuc").css('cursor','default');
		$("#imgCostCenter").css('cursor','default');
		$("#imgAccOfficer").css('cursor','default');
		$("#imgCreditLine").css('cursor','default');
		$("#imgMISCurrecny").css('cursor','default');
		$("#imgCurrency").css('cursor','default');

		$("#imgCountry").removeAttr('onclick');
		$("#imgLeBook").removeAttr('onclick');
		$("#imgCustomerId").removeAttr('onclick');
		$("#imgCustomerIdMgt").removeAttr('onclick');
		$("#imgBsGl").removeAttr('onclick');
		$("#imgPlGl").removeAttr('onclick');
		$("#imgGlEnrichId").removeAttr('onclick');
		$("#imgPoolCodes").removeAttr('onclick');
		$("#imgtxtVisionOuc").removeAttr('onclick');
		$("#imgOrgOuc").removeAttr('onclick');
		$("#imgCostCenter").removeAttr('onclick');
		$("#imgAccOfficer").removeAttr('onclick');
		$("#imgCreditLine").removeAttr('onclick');
		$("#imgMISCurrecny").removeAttr('onclick');
		$("#imgCurrency").removeAttr('onclick');
	}
	document.frmFinMthBalances.txtYearMonth.disabled = booleanValue;
	document.frmFinMthBalances.txtSequenceFm.disabled = booleanValue;
}
function fnClear(){
$("#txtCsrfPreventionSalt").prop("disabled",false);
	fnSubmitForm("clearFinMthBalances.html","frmFinMthBalances");
}
var ajx_req1;
function fnQuery(){
	<%if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length()>0){%>
		sessionStorage.removeItem("popup");
		disableKeyFields(false);
			$("#txtCsrfPreventionSalt").prop("disabled",false);
		fnSubmitForm("queryFinMthBalances.html","frmFinMthBalances");
	<%}else{%>
	if(stringHasValue(sessionStorage.getItem("popup"))){
		$.msgBox({
		    title:"<message:message code='confirm' javaScriptEscape='true' />",
		    content:"<message:message code='alertDoyouwanttorefreshthepopup' javaScriptEscape='true' />",
		    type: "confirm",
		    buttons: [{ value: "<message:message code='yes' javaScriptEscape='true' />" }, { value: "<message:message code='no' javaScriptEscape='true' />" }],
		    success: function (result) {
		        if (result == "<message:message code='yes' javaScriptEscape='true' />") {
		        	fnClickYes();
		        }else{
		        	fnClickNo();
		        }
		    }
		});
		return;
	}else{
		fnClickYes();
	}
<%}%>
}
function fnClickYes(){
	var c=$('#lightcontent').attr('class');
    if(c=='white_overlaycontent ui-draggable expand' || c=='white_overlaycontent ui-draggable expand1' || c=='white_overlaycontent expand' || c=='white_overlaycontent expand1'){

    	$(".slidingDiv").slideToggle();
        $(this).toggleClass("expanded");
       
        if(screen.height<=768){
        	$('.white_overlaycontent').toggleClass("expand1");
        }else{
        	$('.white_overlaycontent').toggleClass("expand");
        }
        $('#lightcontent').removeAttr('style');
        $('#lightcontent').css('display','block');
        $('#lightcontent').css('cursor','move');
        $('#lightcontent').css('z-index','1002');
        var w=$('#center').parent().width();
	 	 var aw=(w-586)/2;
	 	 $('.white_overlaycontent').css('left',aw);
	 	 $('.white_overlaycontent').css('right',aw);
    }
		var queryString='';
		queryString = $("#frmFinMthBalances").serialize();
		document.getElementById('lightcontent').style.display='block';
		document.getElementById('fadecontent').style.display='block';		
	    if(ajx_req1){
		  	ajx_req1.abort();
	   	}
		/* $('.slidingDiv').html('<img class="ajax-loader" src="images/loading.png"/>');*/
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'queryPopupFinMthBalances.html?'+queryString,
		 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		 	  beforeSend: function (){
		 	  		document.getElementById('lightcontent').style.display='none';
					document.getElementById('fadecontent').style.display='none';	
           			showProgressBar();
        	  }, complete: function (){
		          	hideProgressBar();
		        	document.getElementById('lightcontent').style.display='block';
					document.getElementById('fadecontent').style.display='block';		
       	  	  }, success: function(output) {
			 	 if(output!="" && output!="0"){
				 	 sessionStorage.setItem("popup",output);
				 	 $('#lightcontent').html(output);
			      }else{
			 		  $('#lightcontent').html('<p style="padding:5px;color:red;">No Records Found.</p>');
			      }
	 			}
		  });
}
function fnSubmitVT(){
	disableKeyFields(false);
	sessionStorage.removeItem("popup");
	var output=document.getElementById('lightcontent').innerHTML;
	sessionStorage.setItem("popup",output);
	fnSubmitForm("queryFinMthBalances.html","frmFinMthBalances");
}
function fnClearBsGl(){
	if(!stringHasValue(document.getElementById('txtBsGl').value)){
		document.getElementById('txtBsGlDes').value = "";	
	}
}
function fnClearPlGl(){
	if(!stringHasValue(document.getElementById('txtPlGl').value)){
		document.getElementById('txtPlGlDes').value = "";	
	}
}
function fnClearAccountOfficers(){
	if(!stringHasValue(document.getElementById('txtAccountOfficer').value)){
		document.getElementById('txtAccountOfficerName').value = "";	
	}
}
$(document).ready(function() {

	var cenH=$('#center').parent().height();
	var mvH=0;
	if($('#divMakerVerifierInner').length>0){
		mvH=$('#divMakerVerifierInner').height();
	}
	var dataH=cenH - mvH+"px";
	$('#mainDiv').css('height',dataH);
});
</script>
<div id="mainDiv">
<form method="POST" name="frmFinMthBalances" id="frmFinMthBalances">
<input type="hidden" id="popup" name="popup"/>
<input type="hidden" id="idPreviousActionType" name="previousActionType"/>
<input type="hidden" name="dateCreation" value="<%=finMthBalancesVb.getDateCreation()%>"/>
<input type="hidden" name="dateLastModified" value="<%=finMthBalancesVb.getDateLastModified()%>"/>
<input type="hidden" name="maker" value="<%=finMthBalancesVb.getMaker()%>"/>
<input type="hidden" name="verifier" value="<%=finMthBalancesVb.getVerifier()%>"/>	
<input type="hidden" name="csrfPreventionSalt" id="txtCsrfPreventionSalt" value="<c:out value='${csrfPreventionSalt}'/>"/>
<table border="0"  id="tableID"  width="100%" cellpadding="0" cellspacing="1">
	<tr>
		<td nowrap><message:message code="country" />&nbsp;<span style="color:red;">*</span></td>
		 <td>
			<input type="text" style="width: 192px;text-transform: uppercase;color: black;" autocomplete="off" size="25" 
			onblur="fnEnterOnlyAlpha(event, this);" onkeyup="return fnEnterOnlyAlpha(event,this);" onkeypress="return fnEnterOnlyAlpha(event,this);" 
			maxlength="2" value="<%=finMthBalancesVb.getCountry()%>" id="txtCountry" name="country" class=" x-form-text x-form-field">
			<img src="resources/themes/images/nav_screen_23.png" id="imgCountry" class="magimg" onclick="fnCountryLeBook('txtCountry', 'txtLeBook', '', '<message:message code='countryLEBook' />')" />

		</td>
		<td nowrap><message:message code="leBook" />&nbsp;<span style="color:red;">*</span></td>
		 <td>
			<input type="text" style="width: 375px;text-transform: uppercase" autocomplete="off" size="25" 
			onkeypress="return blockNonNumbers(this, event, false, false);" onKeyUp="blockNonNumbers(this, event, false, false);" 
			maxlength="2" value="<%=finMthBalancesVb.getLeBook()%>" id="txtLeBook" name="leBook" class=" x-form-text x-form-field">
			<img src="resources/themes/images/nav_screen_23.png" id="imgLeBook" class="magimg" onclick="fnCountryLeBook('txtCountry', 'txtLeBook', '', '<message:message code='countryLEBook' />')" />
		</td>
	</tr>
	<tr>
		<td nowrap id="tdID"><message:message code="yearMonth" />&nbsp;<span style="color:red;">*</span></td>
			<td id="tdID"><input type="text" style="width: 192px;text-align: right;"
			onkeypress="return blockNonNumbers(this, event, false, false);" onKeyUp="blockNonNumbers(this, event, false, false);"
			autocomplete="off" size="25" maxlength="6"
			value="<%=finMthBalancesVb.getYearMonth()%>" id="txtYearMonth"
			name="yearMonth" class=" x-form-text x-form-field">
		</td>
		<td nowrap id="tdID"><message:message code="sequenceFm" />&nbsp;<span style="color:red;">*</span></td>
			<td id="tdID"><input type="text" style="width: 375px;text-align: right;"
			autocomplete="off" size="25" maxlength="12"
			onkeypress="return blockNonNumbers(this, event, false, false);" onKeyUp="blockNonNumbers(this, event, false, false);"
			value="<%=finMthBalancesVb.getSequenceFm()%>" id="txtSequenceFm"
			name="sequenceFm" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>
		<td nowrap id="tdCustomerId" style="padding-top: 10Px;"></font><message:message code="customerId" /></td>
		<td id="tdID">
			<input type="text" onblur="fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" style="width: 192px;text-transform: uppercase;" 
			autocomplete="off" maxlength="14" size="20" class=" x-form-text x-form-field" value="<%=finMthBalancesVb.getCustomerId()%>" id="txtCustomerId" name="CustomerId">
			<img src="resources/themes/images/nav_screen_23.png" class="magimg" id="imgCustomerId" onclick="fnCustomers('txtCustomerId','','txtCountry','txtLeBook','<message:message code='customerId' />')"/>
		</td>
		<td nowrap id="tdCustomerId" style="padding-top: 10Px;"></font><message:message code="customerIdMgt" /></td>
		<td id="tdID">
			<input type="text" onblur="fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" style="width: 375px;text-transform: uppercase;" 
			autocomplete="off" maxlength="14" size="20" class=" x-form-text x-form-field" value="<%=finMthBalancesVb.getCustomerIdMgt()%>" id="txtCustomerIdMgt" name="CustomerIdMgt">
			<img src="resources/themes/images/nav_screen_23.png" class="magimg" id="imgCustomerIdMgt" onclick="fnCustomers('txtCustomerIdMgt','','txtCountry','txtLeBook','<message:message code='customerIdMgt' />')"/>
		</td>
	</tr>
	<tr>
		<td nowrap id="tdContractId"  style="padding-top: 10Px;"><message:message code="officeAccount" /></td>
		<td id="tdID">
			<input type="text" style="width: 192px;text-transform: uppercase;" autocomplete="off" size="25" 
			onblur="fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);"
			maxlength="20" value="<%=finMthBalancesVb.getOfficeAccount()%>" id="txtOfficeAccount" name="OfficeAccount" class=" x-form-text x-form-field">
		</td>
		<td nowrap id="tdContractId"  style="padding-top: 10Px;"><message:message code="ContractId" /></td>
		 <td id="tdID">
			<input type="text" style="width: 375px;text-transform: uppercase;" autocomplete="off" size="25"
			onblur="fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
			 maxlength="20" value="<%=finMthBalancesVb.getContractId()%>" id="txtContractId" name="ContractId" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>
		<td nowrap id="tdBsGl" style="padding-top: 10Px;"><message:message code="bsGL" /></td>
		 <td id="tdID">
			<input type="text" onkeypress="return blockNonNumbers(this, event, false, false);" onblur="blockNonNumbers(this, event, false, false);fnClearBsGl()" style="width: 192px;" 
			autocomplete="off" maxlength="12" size="20" class=" x-form-text x-form-field" value="<%=finMthBalancesVb.getBsGl()%>" id="txtBsGl" name="bsGl">
			<img src="resources/themes/images/nav_screen_23.png" class="magimg" id="imgBsGl" onclick="fnGlCodes('txtBsGl','txtBsGlDes','txtCountry','txtLeBook','<message:message code='bsGL' />')"/>
		</td>
		<td nowrap id="tdID"><message:message code="description" /></td>
		 <td id="tdID">
			<input type="text" style="width: 375px;" autocomplete="off" size="25" 
			maxlength="45" readonly="readonly" value="<%=finMthBalancesVb.getBsGlDes()%>" id="txtBsGlDes" name="bsGlDes" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>
		<td nowrap id="tdPlGl" style="padding-top: 10Px;"><message:message code="plGL" /></td>
		 <td id="tdID">
			<input type="text" onkeypress="return blockNonNumbers(this, event, false, false);" onblur="blockNonNumbers(this, event, false, false);fnClearPlGl()" style="width: 192px;" 
			autocomplete="off" maxlength="12" size="20" class=" x-form-text x-form-field" value="<%=finMthBalancesVb.getPlGl()%>" id="txtPlGl" name="plGl">
			<img src="resources/themes/images/nav_screen_23.png" class="magimg" id="imgPlGl" onclick="fnGlCodes('txtPlGl','txtPlGlDes','txtCountry','txtLeBook','<message:message code='plGL' />')"/>
		</td>
		<td nowrap id="tdID"><message:message code="description" /></td>
		 <td id="tdID">
			<input type="text" style="width: 375px;" autocomplete="off" size="25" 
			maxlength="45" readonly="readonly" value="<%=finMthBalancesVb.getPlGlDes()%>" id="txtPlGlDes" name="plGlDes" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>
		<td nowrap id="tdGlEnrichId" style="padding-top: 10Px;"><message:message code="glEnrichId" /></td>
		 <td id="tdID">
			<input type="text" onblur="fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" maxlength="4" style="width: 192px;text-transform: uppercase;" autocomplete="off" size="20" 
			class=" x-form-text x-form-field" value="<%=finMthBalancesVb.getGlEnrichId()%>" name="glEnrichId" id="txtGLEnrichId">
			<img src="resources/themes/images/nav_screen_23.png" id="imgGlEnrichId" class="magimg" onclick="fnGlEnrichId('txtGLEnrichId','','<message:message code='glEnrichId' />')"/>
		</td>
		<td nowrap id="tdPoolCode" style="padding-top: 10Px;"><message:message code="poolCode" /></td>
		 <td id="tdID">
			<input type="text" onblur="fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
			maxlength="6" style="width: 375px;text-transform: uppercase;" autocomplete="off" size="20" 
			class=" x-form-text x-form-field" value="<%=finMthBalancesVb.getPoolCode()%>" name="poolCode" id="txtPoolCode">
			<img src="resources/themes/images/nav_screen_23.png" id="imgPoolCodes" class="magimg" onclick="fnPoolCodes('txtPoolCode','','txtCountry','txtLeBook','<message:message code='poolCodes' />')"/>
		</td>
	</tr>
	<tr>
	<td nowrap id="tdCurrency" style="padding-top: 10Px;"><message:message code="currency" /></td>
		 <td id="tdID">
			<input type="text" onblur="fnEnterOnlyAlpha(event, this);" 
			onkeyup="return fnEnterOnlyAlpha(event,this);" onkeypress="return fnEnterOnlyAlpha(event,this);" maxlength="3" style="width: 192px;text-transform: uppercase;" autocomplete="off" size="20" 
			class=" x-form-text x-form-field" value="<%=finMthBalancesVb.getCurrency()%>" name="currency" id="txtCurrency">
			<img src="resources/themes/images/nav_screen_23.png" id="imgCurrency" class="magimg" onclick="fnCurrency('txtCurrency','','<message:message code='currency' />')"/>
	</td>
	<td nowrap id="tdMisCurrency" style="padding-top: 10Px;"><message:message code="misCurrencyMIS" /></td>
		 <td id="tdID">
			<input type="text" onblur="fnClearGlEnrichId()" onkeyup="return fnEnterOnlyAlpha(event,this);" onkeypress="return fnEnterOnlyAlpha(event,this);" 
			maxlength="3" style="width: 375px;text-transform: uppercase;" autocomplete="off" size="20" 
			class=" x-form-text x-form-field" value="<%=finMthBalancesVb.getMisCurrency()%>" name="misCurrency" id="txtMisCurrency">
			<img src="resources/themes/images/nav_screen_23.png" id="imgMISCurrecny" class="magimg" onclick="fnCurrency('txtMisCurrency','','<message:message code='misCurrencyMIS' />')"/>
	</td>
	</tr>
	<tr>
		<td id="tdRecordType" style="padding-top: 10Px;" nowrap><message:message code="recordType" /></td>
		<td id="tdID">
				<select class='chosen-select'  name="recordType" id="lstRecordType" style="width:200px;">
				<option name="recordType" value="-1"><message:message code="select" /></option>
				<% for (Ctr = 0; Ctr < recordTypeAC.size(); Ctr++){
					vObjNumTab = (NumSubTabVb) recordTypeAC.get(Ctr);
					if (Integer.parseInt(finMthBalancesVb.getRecordType())== vObjNumTab.getNumSubTab()){%>
						<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
					<%}else{%>
						<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
					<%}}%>
				</select>
		</td>
		<td id="tdSourceId" style="padding-top: 10Px;" nowrap><message:message code="sourceId" /></td>
		<td id="tdID">
				<select class='chosen-select'  name="sourceId" id="lstSourceId" style="width:383px;">
				<option name="sourceId" value="-1"><message:message code="select" /></option>
				<% for (Ctr = 0; Ctr < sourceIdAC.size(); Ctr++){
					vObjNumTab = (NumSubTabVb) sourceIdAC.get(Ctr);
					if (Integer.parseInt(finMthBalancesVb.getSourceId())== vObjNumTab.getNumSubTab()){%>
						<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
					<%}else{%>
						<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
					<%}}%>
				</select>
		</td>
	</tr>
	<tr>
		<td nowrap id="tdVisionOuc" style="padding-top: 10Px;"><message:message code="visionOUC" /></td>
		<td id="tdID">
			<input type="text" style="width: 192px;text-transform: uppercase" autocomplete="off" size="25" 
			onblur="return fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
			maxlength="20" value="<%=finMthBalancesVb.getVisionOuc()%>" id="txtVisionOuc" name="visionOuc" class=" x-form-text x-form-field">
			<img src="resources/themes/images/nav_screen_23.png" id='imgtxtVisionOuc' class="magimg" onclick="fnVisionOuc('txtVisionOuc','','txtCountry','txtLeBook','<message:message code='visionOuc' />')"/>
		</td>
		<td nowrap id="tdOriginalOuc" style="padding-top: 10Px;"><message:message code="originalOUC" /></td>
		<td id="tdID">
			<input type="text" style="width: 375px;text-transform: uppercase" autocomplete="off" size="25" 
			onblur="fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
			maxlength="20" value="<%=finMthBalancesVb.getOriginalOuc()%>" id="txtOriginalOuc" name="originalOuc" class=" x-form-text x-form-field">
			<img src="resources/themes/images/nav_screen_23.png" id='imgOrgOuc' class="magimg" onclick="fnVisionOuc('txtOriginalOuc','','txtCountry','txtLeBook','<message:message code='originalOUC' />')"/>
		</td>
	</tr>
	<tr>
	<td nowrap id="tdVisionSbu" style="padding-top: 10Px;"><message:message code="visionSBU" /></td>
		<td id="tdID">
			<select class='chosen-select'  name="visionSbu" id="lstVisionSbu" style="width:200px;">
			<option name="visionSbu" value="-1"><message:message code="select" /></option>
			<% for (Ctr = 0; Ctr < visionSbuAC.size(); Ctr++){
				vObjAlphaTab = (AlphaSubTabVb) visionSbuAC.get(Ctr);
				if (finMthBalancesVb.getVisionSbu().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
					<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}else{%>
					<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}}%>
			</select>
		</td>
		<td nowrap id="tdCostCenter" style="padding-top: 10Px;"><message:message code="costCenter" /></td>
		<td id="tdID">
			<input type="text" style="width: 375px;text-transform: uppercase" autocomplete="off" size="25" 
			onblur="fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
			maxlength="10" value="<%=finMthBalancesVb.getCostCenter()%>" id="txtCostCenter" name="costCenter" class=" x-form-text x-form-field">
			<img src="resources/themes/images/nav_screen_23.png" id='imgCostCenter' class="magimg" onclick="fnCostCenter('txtCostCenter','','<message:message code='costCenter' />')"/>
		</td>
	</tr>
	<tr>
		<td nowrap id="tdAccountOfficer" style="padding-top: 10Px;"><message:message code="accountOfficer" /></td>
		 <td id="tdID">
			<input type="text" onblur="fnEnterAlphaNumber(event, this);fnClearAccountOfficers()" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" style="width: 192px;text-transform: uppercase;" 
			autocomplete="off" maxlength="15" size="20" class=" x-form-text x-form-field" value="<%=finMthBalancesVb.getAccountOfficer()%>" id="txtAccountOfficer" name="accountOfficer">
			<img src="resources/themes/images/nav_screen_23.png" id="imgAccOfficer" class="magimg" onclick="fnAccountOfficer('txtAccountOfficer', 'txtAccountOfficerName', 'txtCountry', 'txtLeBook', '<message:message code='accountOfficer' />')"/>
		</td>
		<td nowrap id="tdID"><message:message code="name" /></td>
		 <td id="tdID">
			<input type="text" style="width: 375px;" autocomplete="off" size="25" 
			maxlength="45" readonly="readonly" value="<%=finMthBalancesVb.getAccountOfficerName()!=null?finMthBalancesVb.getAccountOfficerName():""%>" id="txtAccountOfficerName" name="accountOfficerName" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>
	<td nowrap id="tdAccrualStatus" style="padding-top: 10Px;"><message:message code="accrualStatus" /></td>
		<td id="tdID">
		  <select class='chosen-select'  name="accrualStatus" id="lstAccrualStatus" style="width:200px;">
			<option name="accrualStatus" value="-1"><message:message code="select" /></option>
			<% for (Ctr = 0; Ctr < accrualStatusAC.size(); Ctr++){
				vObjNumTab = (NumSubTabVb) accrualStatusAC.get(Ctr);
				if (Integer.parseInt(finMthBalancesVb.getAccrualStatus())==(vObjNumTab.getNumSubTab())){%>
					<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
				<%}else{%>
					<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
				<%}}%>
			</select>
		</td>
		<td nowrap id="tdCreditLine" style="padding-top: 10Px;"><message:message code="creditLine"/></td>
		<td id="tdID">
			<input type="text" style="width: 375px;text-transform: uppercase" autocomplete="off" size="25" 
			onblur="fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
			maxlength="10" value="<%=finMthBalancesVb.getCreditLine()%>" id="txtCreditLine" name="creditLine" class=" x-form-text x-form-field">
			<img src="resources/themes/images/nav_screen_23.png" id='imgCreditLine' class="magimg" onclick="fnCreditLine('txtCreditLine','','<message:message code='creditLine' />')"/>
		</td>
	</tr>
	<tr>
		<td nowrap id="tdFinancialAttribute1" style="padding-top: 10Px;"><message:message code="attribute1"/></td>
		<td id="tdID">
			<input type="text" style="width: 192px;text-transform: uppercase" autocomplete="off" size="25" 
			onblur="fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
			maxlength="12" value="<%=finMthBalancesVb.getFinancialAttribute1()%>" id="txtFinancialAttribute1" name="financialAttribute1" class=" x-form-text x-form-field">
		</td>
		<td nowrap id="tdFinancialAttribute2" style="padding-top: 10Px;"><message:message code="attribute2"/></td>
		<td id="tdID">
			<input type="text" style="width: 375px;text-transform: uppercase" autocomplete="off" size="25" 
			onblur="fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
			maxlength="12" value="<%=finMthBalancesVb.getFinancialAttribute2()%>" id="txtFinancialAttribute2" name="financialAttribute2" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>
		<td nowrap id="tdFinancialAttribute3" style="padding-top: 10Px;"><message:message code="attribute3"/></td>
		<td id="tdID">
			<input type="text" style="width: 192px;text-transform: uppercase" autocomplete="off" size="25" 
			onblur="fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
			maxlength="12" value="<%=finMthBalancesVb.getFinancialAttribute3()%>" id="txtFinancialAttribute3" name="financialAttribute3" class=" x-form-text x-form-field">
		</td>
	</tr>
	</table>
	<table border="0"  id="tableID"  width="100%" cellpadding="0" cellspacing="1">
	<tr>
		<td colspan="4" id="tdID"><hr id="hrcol"></td>
	</tr>
	<tr>
		<td colspan="4" id="tdID"><label style="font-size:13px;padding-bottom: 8px;color: #29ABE1 !important"><message:message code="balances"/></label></td>
	</tr>
	</table>
	 <table width="70%" cellspacing="1" cellpadding="0" border="0" id="tableID" style="border-spacing:38px 0px; padding-left:0px;">
	<tr class="txt" >
     <td class="txt">&nbsp;</td>
        <td class="centerheading" width="20%" height="23px"><b><message:message code="dr" /></b></td>
        <td class="centerheading" width="20%" height="23px"><b><message:message code="cr" /></b></td>
  	</tr>
  	</td>
  	<tr>
  		<td nowrap id="td1" style="padding-top: 10Px;"><message:message code="EOPBalanceFCY"/></td>
		<td id="tdID">
			<input type="text" style="width: 250px;text-align: right;" autocomplete="off" size="25" 
			maxlength="24" readonly="readonly" value="<%=finMthBalancesVb.getEopBalanceFcy()%>" id="txtEopBalanceFcyDr"  class=" x-form-text x-form-field">
		</td>
		<td id="tdID">
			<input type="text" style="width: 250px;text-align: right;" autocomplete="off" size="25" 
			maxlength="24" readonly="readonly" value="<%=finMthBalancesVb.getEopBalanceFcy()%>" id="txtEopBalanceFcyCr"  class=" x-form-text x-form-field">
		</td>
  	</tr>
  	<tr>
  		<td nowrap id="td1" style="padding-top: 10Px;"><message:message code="EOPBalanceLCY"/></td>
		<td id="tdID">
			<input type="text" style="width: 250px;text-align: right;" autocomplete="off" size="25" 
			maxlength="24" readonly="readonly" value="<%=finMthBalancesVb.getEopBalanceLcy()%>" id="txtEopBalanceLcyDr" class=" x-form-text x-form-field">
		</td>
		<td id="tdID">
			<input type="text" style="width: 250px;text-align: right;" autocomplete="off" size="25" 
			maxlength="24" readonly="readonly" value="<%=finMthBalancesVb.getEopBalanceLcy()%>" id="txtEopBalanceLcyCr" class=" x-form-text x-form-field">
		</td>
  	</tr>
  	<tr>
  		<td nowrap id="td1" style="padding-top: 10Px;"><message:message code="Profit&LossLCY"/></td>
		<td id="tdID">
			<input type="text" style="width: 250px;text-align: right;" autocomplete="off" size="25" 
			maxlength="24" readonly="readonly" value="<%=finMthBalancesVb.getProfitLossLcy()%>" id="txtProfitLossLcyDr" class=" x-form-text x-form-field">
		</td>
		<td id="tdID">
			<input type="text" style="width: 250px;text-align: right;" autocomplete="off" size="25" 
			maxlength="24" readonly="readonly" value="<%=finMthBalancesVb.getProfitLossLcy()%>" id="txtProfitLossLcyCr" class=" x-form-text x-form-field">
		</td>
  	</tr>
  	<tr>
  		<td nowrap id="td1" style="padding-top: 10Px;"><message:message code="AvgBalanceLCY"/></td>
		<td id="tdID">
			<input type="text" style="width: 250px;text-align: right;" autocomplete="off" size="25" 
			maxlength="24" readonly="readonly" value="<%=finMthBalancesVb.getAvgBalanceDrLcy()%>" id="txtAvgBalanceDrLcy" class=" x-form-text x-form-field">
		</td>
		<td id="tdID">
			<input type="text" style="width: 250px;text-align: right;" autocomplete="off" size="25" 
			maxlength="24" readonly="readonly" value="<%=finMthBalancesVb.getAvgBalanceCrLcy()%>" id="txtAvgBalanceCrLcy" class=" x-form-text x-form-field">
		</td>
  	</tr>
  	<tr>
  		<td nowrap id="td1" style="padding-top: 10Px;"><message:message code="FloatingPoolLCY"/></td>
		<td id="tdID">
			<input type="text" style="width: 250px;text-align: right;" autocomplete="off" size="25" 
			maxlength="24" readonly="readonly" value="<%=finMthBalancesVb.getFloatingPoolDrLcy()%>" id="txtFloatingPoolDrLcy" class=" x-form-text x-form-field">
		</td>
		<td id="tdID">
			<input type="text" style="width: 250px;text-align: right;" autocomplete="off" size="25" 
			maxlength="24" readonly="readonly" value="<%=finMthBalancesVb.getFloatingPoolCrLcy()%>" id="txtFloatingPoolCrLcy" class=" x-form-text x-form-field">
		</td>
  	</tr>
  	<tr>
  		<td nowrap id="td1" style="padding-top: 10Px;"><message:message code="CorrespondingPoolLCY"/></td>
		<td id="tdID">
			<input type="text" style="width: 250px;text-align: right;" autocomplete="off" size="25" 
			maxlength="24" readonly="readonly" value="<%=finMthBalancesVb.getCorresPoolDrLcy()%>" id="txtCorresPoolDrLcy" class=" x-form-text x-form-field">
		</td>
		<td id="tdID">
			<input type="text" style="width: 250px;text-align: right;" autocomplete="off" size="25" 
			maxlength="24" readonly="readonly" value="<%=finMthBalancesVb.getCorresPoolCrLcy()%>" id="txtCorresPoolCrLcy" class=" x-form-text x-form-field">
		</td>
  	</tr>
  	<tr>
  		<td nowrap id="td1" style="padding-top: 10Px;"><message:message code="ReserveAssetCostLCY"/></td>
		<td id="tdID">
			<input type="text" style="width: 250px;text-align: right;" autocomplete="off" size="25" 
			maxlength="24" readonly="readonly" value="<%=finMthBalancesVb.getReserveAssetCostLcy()%>" id="txtReserveAssetCostLcyDr" class=" x-form-text x-form-field">
		</td>
		<td id="tdID">
			<input type="text" style="width: 250px;text-align: right;" autocomplete="off" size="25" 
			maxlength="24" readonly="readonly" value="<%=finMthBalancesVb.getReserveAssetCostLcy()%>" id="txtReserveAssetCostLcyCr" class=" x-form-text x-form-field">
		</td>
  	</tr>
  	<tr>
  		<td nowrap id="td1" style="padding-top: 10Px;"><message:message code="MGTTaxLCY"/></td>
		<td id="tdID">
			<input type="text" style="width: 250px;text-align: right;" autocomplete="off" size="25" 
			maxlength="24" readonly="readonly" value="<%=finMthBalancesVb.getMgtTaxLcy()%>" id="txtMgtTaxLcyDr" class=" x-form-text x-form-field">
		</td>
		<td id="tdID">
			<input type="text" style="width: 250px;text-align: right;" autocomplete="off" size="25" 
			maxlength="24" readonly="readonly" value="<%=finMthBalancesVb.getMgtTaxLcy()%>" id="txtMgtTaxLcyCr" class=" x-form-text x-form-field">
		</td>
  	</tr>
  	</table>
  	<table border="0"  id="tableID"  width="100%" cellpadding="0" cellspacing="1">
	  	<tr>
			<td colspan="15" id="tdID"><hr id="hrcol"></td>
		</tr>
		<tr>
			<td colspan="4" id="tdID"><label style="font-size:13px;padding-bottom: 8px;color: #29ABE1 !important"><message:message code="mappings"/></label></td>
		</tr>
	</table>
	<table width="79%" cellspacing="1" cellpadding="0" border="0" id="tableID" style="border-spacing:38px 0px; padding-left:0px;">
	<tr>
		<td nowrap id="tdID"><message:message code="frlLineBS" /></td>
		 <td id="tdID">
			<input type="text" style="width: 250px;" autocomplete="off" 
			size="25" readonly="readonly" maxlength="8" value="<%=finMthBalancesVb.getFrlLineBs()%>" id="txtFrlLineBs" name="frlLineBs" class=" x-form-text x-form-field">
		</td>
		<td id="tdID">
			<input type="text" style="width: 400px;" autocomplete="off" size="25" 
			value="<%=finMthBalancesVb.getFrlLineBsDesc()%>" readonly="readonly" id="txtFrlLineBsDesc" name="frlLineBsDesc" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>
		<td nowrap id="tdID"><message:message code="frlLinePL" /></td>
		 <td id="tdID">
			<input type="text" style="width: 250px;" autocomplete="off" 
			size="25" maxlength="8" readonly="readonly" value="<%=finMthBalancesVb.getFrlLinePl()%>" id="txtFrlLinePl" name="frlLinePl" class=" x-form-text x-form-field">
		</td>
		<td id="tdID">
			<input type="text" style="width: 400px;" autocomplete="off" size="25" 
			value="<%=finMthBalancesVb.getFrlLinePlDesc()%>" readonly="readonly" id="txtFrlLinePlDesc" name="frlLinePlDesc" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>
		<td nowrap id="tdID"><message:message code="mrlLine" /></td>
		 <td id="tdID">
			<input type="text" style="width: 250px;" autocomplete="off" 
			size="25" maxlength="8" readonly="readonly" value="<%=finMthBalancesVb.getMrlLine()%>" id="txtMrlLine" name="mrlLine" class=" x-form-text x-form-field">
		</td>
		<td id="tdID">
			<input type="text" style="width: 400px;" autocomplete="off" size="25" readonly="readonly" 
			value="<%=finMthBalancesVb.getMrlLineDesc()%>" id="txtMrlLineDesc" name="mrlLineDesc" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>
		<td nowrap id="tdID"><message:message code="product" /></td>
		 <td id="tdID">
			<input type="text" style="width: 250px;" autocomplete="off"  readonly="readonly"
			size="25" maxlength="8" value="<%=finMthBalancesVb.getProduct()%>" id="txtProduct" name="product" class=" x-form-text x-form-field">
		</td>
		<td id="tdID">
			<input type="text" style="width: 400px;" autocomplete="off" size="25" readonly="readonly" 
			value="<%=finMthBalancesVb.getProductDesc()%>" id="txtProductDesc" name="productDesc" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>
		<td nowrap id="tdID"><message:message code="gLProduct" /></td>
		 <td id="tdID">
			<input type="text" style="width: 250px;" autocomplete="off" readonly="readonly" 
			size="25" maxlength="8" value="<%=finMthBalancesVb.getGlProduct()%>" id="txtGlProduct" name="glProduct" class=" x-form-text x-form-field">
		</td>
		<td id="tdID">
			<input type="text" style="width: 400px;" autocomplete="off" size="25" readonly="readonly" 
			value="<%=finMthBalancesVb.getGlProductDesc()%>" id="txtGlProductDesc" name="glProductDesc" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>
		<td nowrap id="tdID"><message:message code="oucproduct" /></td>
		 <td id="tdID">
			<input type="text" style="width: 250px;" autocomplete="off" readonly="readonly" 
			size="25" maxlength="8" value="<%=finMthBalancesVb.getOucProduct()%>" id="txtOucProduct" name="oucProduct" class=" x-form-text x-form-field">
		</td>
		<td id="tdID">
			<input type="text" style="width: 400px;" autocomplete="off" size="25" readonly="readonly" 
			value="<%=finMthBalancesVb.getOucProductDesc()%>" id="txtOucProductDesc" name="oucProductDesc" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>
		<td nowrap id="tdID"><message:message code="oucOverride" /></td>
		 <td id="tdID">
			<input type="text" style="width: 250px;" autocomplete="off" readonly="readonly" 
			size="25" maxlength="10" value="<%=finMthBalancesVb.getOucOverride()%>" id="txtOucOverride" name="oucOverride" class=" x-form-text x-form-field">
		</td>
		<td id="tdID">
			<input type="text" style="width: 400px;" autocomplete="off" size="25" readonly="readonly" 
			value="<%=finMthBalancesVb.getOucOverrideDesc()%>" id="txtOucOverrideDesc" name="oucOverrideDesc" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr height="20px">
	</tr>
	<tr>
		<td nowrap id="tdID"><message:message code="tenorApplicationCode" /></td>
		 <td id="tdID">
			<input type="text" style="width: 250px;" autocomplete="off" readonly="readonly" 
			size="25" maxlength="10" value="<%=finMthBalancesVb.getTenorApplicationCode()%>" id="txtTenorApplicationCode" name="tenorApplicationCode" class=" x-form-text x-form-field">
		</td>
		<td id="tdID">
			<input type="text" style="width: 400px;" autocomplete="off" size="25" readonly="readonly" 
			value="<%=finMthBalancesVb.getTenorApplicationCodeDesc()%>" id="txtTenorApplicationCodeDesc" name="tenorApplicationCodeDesc" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>
		<td nowrap id="tdID"><message:message code="tenorCodeStart" /></td>
		 <td id="tdID">
			<input type="text" style="width: 250px;" autocomplete="off" readonly="readonly" 
			size="25" maxlength="10" value="<%=finMthBalancesVb.getTenorCodeStart()%>" id="txtTenorCodeStart" name="tenorCodeStart" class=" x-form-text x-form-field">
		</td>
		<td id="tdID">
			<input type="text" style="width: 400px;" autocomplete="off" size="25" readonly="readonly"
			value="<%=finMthBalancesVb.getTenorCodeStartDesc()%>" id="txtTenorCodeStartDesc" name="tenorCodeStartDesc" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>
		<td nowrap id="tdID"><message:message code="tenorCodeRem" /></td>
		 <td id="tdID">
			<input type="text" style="width: 250px;" autocomplete="off" readonly="readonly" 
			size="25" maxlength="10" value="<%=finMthBalancesVb.getTenorCodeRem()%>" id="txtTenorCodeRem" name="tenorCodeRem" class=" x-form-text x-form-field">
		</td>
		<td id="tdID">
			<input type="text" style="width: 400px;" autocomplete="off" size="25" readonly="readonly" 
			value="<%=finMthBalancesVb.getTenorCodeRemDesc()%>" id="txtTenorCodeRemDesc" name="tenorCodeRemDesc" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr height="20px">
	</tr>
  </table>

<% if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length() > 0){
	if("F".equalsIgnoreCase(strSeverity)){%>
		<script>
		actionType = '<%=ValidationUtil.isValid(finMthBalancesVb.getPreviousActionType())? finMthBalancesVb.getPreviousActionType() : actionType%>';
		<%if(exceptionCode.getErrorCode()==16){%>
			actionType = 'Clear';
		<%}%>
			$.msgBox({
				title:"<message:message code='error' javaScriptEscape='true'/>",
			    content:"<%=strResult%>",
			    type:"error"
			});
		</script>	
<%}else if("S".equalsIgnoreCase(strSeverity)){%>
			<script>
				$.msgBox({
				    title:"<message:message code='success' javaScriptEscape='true'/>",
				    content:"<%=strResult%>"
				});
				var limit = document.frmFinMthBalances.elements.length;
				for (i=0;i<limit;i++) {
					document.frmFinMthBalances.elements[i].disabled = true;
				}
			</script>
	<%}}%>

<% if(!"Clear".equalsIgnoreCase(actionType) && ("S".equalsIgnoreCase(strSeverity))){%>
<script language="JavaScript">
	disableKeyFields(true);
	</script>
	<% }%>
	<script type="text/javascript">
	$(function() {
		$('#txtGLStatusDate').datepick();
	});
	fnUpdateRestriction();
	document.getElementById('idPreviousActionType').value = actionType;
</script>
</form>
</div>
<style> 
   .centerheading {
   background-color:#CCC; 
   text-align: center;
   
    }    
</style>
	<div id="lightcontentreview" class="white_overlaycontentreview">
		<div class="wowwindow-controlbar">
			<div onclick="lightclosereview();" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
			<span class="wowwindow-title"><message:message code='glCodes'/> <message:message code='review'/></span>
		</div>
		<div class="slidingDivreview" style="display: block;background-color:#000;height:500px;width:560px;">
		</div>
	</div>
	<div id="fadecontentreview" class="black_overlaycontentreview"></div>
<div id="lightcontent" class="white_overlaycontent">
	<div class="wowwindow-controlbar">
		<div onclick="lightclose();" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
		<div id="show_hide" style="margin-top:5px;cursor:pointer;" class="x-tool x-tool-toggle "></div>
		<span class="wowwindow-title"><message:message code='finMthBalQuery'/></span>
	</div>
	<div class="slidingDiv" style="display: block;background-color:#000;height:500px;width:560px;">
	</div>
</div>
<div id="fadecontent" class="black_overlaycontent"></div>
<%if (queryPopupLength>2) { %>
<script>
if( sessionStorage.getItem("popup")!=''){
	document.getElementById('lightcontent').style.display='block';
	document.getElementById('fadecontent').style.display='block';
	$("#lightcontent").html(sessionStorage.getItem("popup"));
	
	$(".slidingDiv").slideToggle();
    $(this).toggleClass("expanded");
    if(screen.height<=768){
    	$('.white_overlaycontent').toggleClass("expand1");
    }else{
    	$('.white_overlaycontent').toggleClass("expand");
    }
}
</script>
<%}%>
<script type="text/javascript">
    var config = {
      '.chosen-select'           : {},
      '.chosen-select-deselect'  : {allow_single_deselect:true},
      '.chosen-select-no-single' : {disable_search_threshold:10},
      '.chosen-select-no-results': {no_results_text:'Oops, nothing found!'},
      '.chosen-select-width'     : {width:"95%"}
    }
    for (var selector in config) {
      $(selector).chosen(config[selector]);
    }
  </script>