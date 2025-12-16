<%@page import="org.apache.activemq.kaha.MapContainer"%>
<%@page import="javax.swing.text.Document"%>
<%@page import="com.vision.util.ValidationUtil"%>
<%@include file="taglib_includes.jsp" %>
<%@include file="MagnifierFunction.jsp"%>
<%@page import="java.util.Map"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@page import="com.vision.wb.FinDlyHeadersWb"%>
<%@page import="com.vision.wb.VisionVariablesWb"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.vb.FinDlyHeadersVb"%>
<%@page import="com.vision.vb.FinDlyAuditVb"%>
<%@page import="com.vision.vb.FinDlyBalancesVb"%>
<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@include file="StringUtils.jsp"%>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<%	/* JSP Variables Initialisation */
  	String actionType = "Clear";
  	String strMakerName       = "";
  	String strResult = "";
  	String strSeverity = "S";
  	int Ctr =0;
	Map map = null;	
  	String strVerifierName    = "";
	ExceptionCode exceptionCode = null;
	FinDlyHeadersVb finDlyHeadersVb = null;
	FinDlyAuditVb finDlyAuditVb = null;
	NumSubTabVb vObjNumTab   = null;
	AlphaSubTabVb vObjAlphaTab = null;
	ArrayList days= null;
	ArrayList accrualStatusAC= null;
	ArrayList sourceIdAC= null;
	ArrayList finDlyAuditAC = null;
	ArrayList recordTypeAC= null;
	ArrayList visionSbuAC= null;
	int label1=0;
	int label2=0;
	int label3=0;
	int label4=0;
	int label5=0;
	HttpSession httpses = request.getSession();
	int queryPopupLength = -1;
	if(session.getAttribute("QueryPopupResult")!=null){
		String listResult =(String) session.getAttribute("QueryPopupResult");
		queryPopupLength = Integer.parseInt(listResult);
	}
	if(httpses.getAttribute("pageLoadValues") != null){
		List list = (ArrayList)httpses.getAttribute("pageLoadValues");
		if (list != null && list.size()>0){
			accrualStatusAC = (ArrayList) list.get(0);
			sourceIdAC = (ArrayList) list.get(1);
			recordTypeAC = (ArrayList) list.get(2);
			visionSbuAC = (ArrayList) list.get(3);
		}		
	}
	if("Clear".equalsIgnoreCase(actionType)){
		finDlyHeadersVb = new FinDlyHeadersVb();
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
		finDlyHeadersVb = (FinDlyHeadersVb)exceptionCode.getOtherInfo();
		actionType = exceptionCode.getActionType();
	}
	if(request.getAttribute("QueryResults") != null){
		List queryList = (ArrayList)request.getAttribute("QueryResults");
		actionType = (String)queryList.get(0);
		exceptionCode = (ExceptionCode)queryList.get(1);
		finDlyHeadersVb = (FinDlyHeadersVb)exceptionCode.getOtherInfo();
		finDlyAuditAC = (ArrayList)finDlyHeadersVb.getFinDlyAudit();
		map = (HashMap)exceptionCode.getResponse();
	}
	String popup  ="";
	%>

<script>
var dbStatus = '<%=finDlyHeadersVb.getDbStatus()%>';
screenVerificationReqd = '<%=finDlyHeadersVb.isVerificationRequired()%>';
actionType = '<%=actionType%>';
isReadOnlyScreen = true;
actionSeverity = 'S';
recordMaker = '<%=finDlyHeadersVb.getMaker()%>';
recordIndicator = '<%=finDlyHeadersVb.getRecordIndicator()%>';
actionSeverity = '<%=strSeverity%>';
function fnUpdateRestrication(){
	if(updateRestriction == "Y"){
		if(stringHasValue(updateRestCountry)){
			document.frmFinDlyHeaders.txtCountry.value = updateRestCountry;
			document.frmFinDlyHeaders.txtCountry.disabled = true;
			$("#imgCountry").css('cursor','default');
		}
		if(stringHasValue(updateRestLeBook)){
			document.frmFinDlyHeaders.txtLeBook.value = updateRestLeBook;
			document.frmFinDlyHeaders.txtLeBook.disabled = true;
			$("#imgLeBook").css('cursor','default');
		}
	}
}
function disableKeyFields(disableValue){
	document.frmFinDlyHeaders.txtCountry.disabled = disableValue;
	document.frmFinDlyHeaders.txtLeBook.disabled = disableValue;	
	document.frmFinDlyHeaders.txtSequenceFd.disabled = disableValue;
	document.frmFinDlyHeaders.txtYearMonth.disabled = disableValue;
	document.frmFinDlyHeaders.txtCustomerId.disabled = disableValue;
	document.frmFinDlyHeaders.txtContractId.disabled = disableValue;
	document.frmFinDlyHeaders.txtBsGl.disabled = disableValue;
	document.frmFinDlyHeaders.txtPlGl.disabled = disableValue;
	document.frmFinDlyHeaders.txtGLEnrichId.disabled = disableValue;
	document.frmFinDlyHeaders.txtCurrency.disabled = disableValue;
	document.frmFinDlyHeaders.txtMisCurrency.disabled = disableValue;
	document.frmFinDlyHeaders.lstRecordType.disabled = disableValue;
	document.frmFinDlyHeaders.lstSourceId.disabled = disableValue;
	document.frmFinDlyHeaders.txtVisionOuc.disabled = disableValue;
	document.frmFinDlyHeaders.txtOriginalOuc.disabled = disableValue;
	document.frmFinDlyHeaders.lstVisionSbu.disabled = disableValue;
	document.frmFinDlyHeaders.txtCostCenter.disabled = disableValue;
	document.frmFinDlyHeaders.txtAccountOfficer.disabled = disableValue;
	document.frmFinDlyHeaders.lstAccrualStatus.disabled = disableValue;
	document.frmFinDlyHeaders.txtFinancialAttribute1.disabled = disableValue;
	document.frmFinDlyHeaders.txtFinancialAttribute2.disabled = disableValue;
	document.frmFinDlyHeaders.txtFinancialAttribute3.disabled = disableValue;
	document.frmFinDlyHeaders.txtOfficeAccount.disabled = disableValue;
	document.frmFinDlyHeaders.txtCreditLine.disabled = disableValue;
	document.frmFinDlyHeaders.txtPoolCode.disabled = disableValue;
	if(disableValue == true){
		$("#imgCountry").css('cursor','default');
		$("#imgLeBook").css('cursor','default');
		$("#imgCustomerId").css('cursor','default');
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
}
function fnClear(){
$("#txtCsrfPreventionSalt").prop("disabled",false);
	fnSubmitForm("clearFinDlyHeaders.html","frmFinDlyHeaders");
}
var ajx_req1;
function fnQuery(){
	<%if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length()>0){%>
		sessionStorage.removeItem("popup");
		disableKeyFields(false);
		$("#txtCsrfPreventionSalt").prop("disabled",false);
		fnSubmitForm("queryFinDlyHeaders.html","frmFinDlyHeaders");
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
		queryString = $("#frmFinDlyHeaders").serialize();
		document.getElementById('lightcontent').style.display='block';
		document.getElementById('fadecontent').style.display='block';		
	    if(ajx_req1){
		  	ajx_req1.abort();
	   	}
		/*$('.slidingDiv').html('<img class="ajax-loader" src="images/loading.png"/>');*/
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'queryPopupFinDlyHeaders.html?'+queryString,
		 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		 	  beforeSend: function (){
		 	  		document.getElementById('lightcontent').style.display='none';
					document.getElementById('fadecontent').style.display='none';	
          			showProgressBar();
       	  	  },complete: function (){
		          	hideProgressBar();
		        	document.getElementById('lightcontent').style.display='block';
					document.getElementById('fadecontent').style.display='block';		
      	  	  },success: function(output) {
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
	sessionStorage.removeItem("popup");
	var output=document.getElementById('lightcontent').innerHTML;
	sessionStorage.setItem("popup",output);
	fnSubmitForm("queryFinDlyHeaders.html","frmFinDlyHeaders");
	
}
function fnClearCountry(){
	if(!stringHasValue(document.getElementById('txtCountry').value)){
		document.getElementById('txtLeBook').value = "";	
	}
}
function fnClearBsGl(){
	if(!stringHasValue(document.getElementById('txtBsGl').value)){
		document.getElementById('txtBsGlDes').value = "";	
	}
}
function changeValues(reference){
	var originalArray=new Array();
	var selectedArray=new Array();
	var originalIndex=reference.options[0].value;
	originalArray=originalIndex.split('#');
	if(originalArray==null && originalArray.length==0){
		return;
	}
	var selectedIndex=reference.value;
	selectedArray=selectedIndex.split('#');
	if(originalArray[0]!=selectedArray[0]){
		document.getElementById("tdCustomerId").innerHTML="<font color='red'><message:message code="customerId"/></font>";
		document.getElementById("txtCustomerId").value=selectedArray[0];
	}else{
		document.getElementById("tdCustomerId").innerHTML="<message:message code="customerId"/>";
		document.getElementById("txtCustomerId").value=selectedArray[0];
	}
	if(originalArray[1]!=selectedArray[1]){
		document.getElementById("tdContractId").innerHTML="<font color='red'><message:message code="ContractId"/></font>";
		document.getElementById("txtContractId").value=selectedArray[1];
	}else{
		document.getElementById("tdContractId").innerHTML="<message:message code="ContractId"/>";
		document.getElementById("txtContractId").value=selectedArray[1];
	}
	if(originalArray[2]!=selectedArray[2]){
		document.getElementById("tdBsGl").innerHTML="<font color='red'><message:message code="bsGL" /></font>";
		document.getElementById("txtBsGl").value=selectedArray[2];
	}else{
		document.getElementById("tdBsGl").innerHTML="<message:message code="bsGL" />";
		document.getElementById("txtBsGl").value=selectedArray[2];
	}
	if(originalArray[3]!=selectedArray[3]){
		document.getElementById("tdPlGl").innerHTML="<font color='red'><message:message code="plGL" /></font>";
		document.getElementById("txtPlGl").value=selectedArray[3];
	}else{
		document.getElementById("tdPlGl").innerHTML="<message:message code="plGL" />";
		document.getElementById("txtPlGl").value=selectedArray[3];
	}
	if(originalArray[4]!=selectedArray[4]){
		document.getElementById("tdVisionOuc").innerHTML="<font color='red'><message:message code="visionOUC" /></font>";
		document.getElementById("txtVisionOuc").value=selectedArray[4];
	}else{
		document.getElementById("tdVisionOuc").innerHTML="<message:message code="visionOUC" />";
		document.getElementById("txtVisionOuc").value=selectedArray[4];
	}
	if(originalArray[5]!=selectedArray[5]){
		document.getElementById("tdCurrency").innerHTML="<font color='red'><message:message code="currency" /></font>";
		document.getElementById("txtCurrency").value=selectedArray[5];
	}else{
		document.getElementById("tdCurrency").innerHTML="<message:message code="currency" />";
		document.getElementById("txtCurrency").value=selectedArray[5];
	}
	if(originalArray[6]!=selectedArray[6]){
		document.getElementById("tdMisCurrency").innerHTML="<font color='red'><message:message code="misCurrency" /></font>";
		document.getElementById("txtMisCurrency").value=selectedArray[6];
	}else{
		document.getElementById("tdMisCurrency").innerHTML="<message:message code="misCurrency" />";
		document.getElementById("txtMisCurrency").value=selectedArray[6];
	}
	if(originalArray[7]!=selectedArray[7]){
		document.getElementById("tdAccrualStatus").innerHTML="<font color='red'><message:message code="accrualStatus" /></font>";
		document.getElementById("lstAccrualStatus").value=selectedArray[7];
	}else{
		document.getElementById("tdAccrualStatus").innerHTML="<message:message code="accrualStatus" />";
		if(selectedArray[7]==0)
		document.forms[0].lstAccrualStatus.value="-@^!";
	}
	if(originalArray[8]!=selectedArray[8]){
		document.getElementById("tdCreditLine").innerHTML="<font color='red'><message:message code="creditLine"/></font>";
		document.getElementById("txtCreditLine").value=selectedArray[8];
	}else{
		document.getElementById("tdCreditLine").innerHTML="<message:message code="creditLine"/>";
		document.getElementById("txtCreditLine").value=selectedArray[8];
	}
	if(originalArray[9]!=selectedArray[9]){
		document.getElementById("tdPoolCode").innerHTML="<font color='red'><message:message code="poolCode" /></font>";
		document.getElementById("txtPoolCode").value=selectedArray[9];
	}else{
		document.getElementById("tdPoolCode").innerHTML="<message:message code="poolCode" />";
		document.getElementById("txtPoolCode").value=selectedArray[9];
	}
	if(originalArray[10]!=selectedArray[10]){
		document.getElementById("tdSourceId").innerHTML="<font color='red'><message:message code="sourceId" /></font>";
		document.getElementById("lstSourceId").value=selectedArray[10];
	}else{
		document.getElementById("tdSourceId").innerHTML="<message:message code="sourceId" />";
		document.getElementById("lstSourceId").value=selectedArray[10];
	}
	if(originalArray[11]!=selectedArray[11]){
		document.getElementById("tdRecordType").innerHTML="<font color='red'><message:message code="recordType" /></font>";
		document.getElementById("lstRecordType").value=selectedArray[11];
	}else{
		document.getElementById("tdRecordType").innerHTML="<message:message code="recordType" />";
		document.getElementById("lstRecordType").value=selectedArray[11];
	}
	if(originalArray[12]!=selectedArray[12]){
		document.getElementById("tdOriginalOuc").innerHTML="<font color='red'><message:message code="originalOUC" /></font>";
		document.getElementById("txtOriginalOuc").value=selectedArray[12];
	}else{
		document.getElementById("tdOriginalOuc").innerHTML="<message:message code="originalOUC" />";
		document.getElementById("txtOriginalOuc").value=selectedArray[12];
	}
	if(originalArray[13]!=selectedArray[13]){
		document.getElementById("tdVisionSbu").innerHTML="<font color='red'><message:message code="visionSBU" /></font>";
		document.getElementById("lstVisionSbu").value=selectedArray[13];
	}else{
		document.getElementById("tdVisionSbu").innerHTML="<message:message code="visionSBU" />";
		document.getElementById("lstVisionSbu").value=selectedArray[13];
	}
	if(originalArray[14]!=selectedArray[14]){
		document.getElementById("tdCostCenter").innerHTML="<font color='red'><message:message code="costCenter" /></font>";
		document.getElementById("txtCostCenter").value=selectedArray[14];
	}else{
		document.getElementById("tdCostCenter").innerHTML="<message:message code="costCenter" />";
		document.getElementById("txtCostCenter").value=selectedArray[14];
	}
	if(originalArray[15]!=selectedArray[15]){
		document.getElementById("tdFinancialAttribute1").innerHTML="<font color='red'><message:message code="attribute1"/></font>";
		document.getElementById("txtFinancialAttribute1").value=selectedArray[15];
	}else{
		document.getElementById("tdFinancialAttribute1").innerHTML="<message:message code="attribute1"/>";
		document.getElementById("txtFinancialAttribute1").value=selectedArray[15];
	}
	if(originalArray[16]!=selectedArray[16]){
		document.getElementById("tdFinancialAttribute2").innerHTML="<font color='red'><message:message code="attribute2"/></font>";
		document.getElementById("txtFinancialAttribute2").value=selectedArray[16];
	}else{
		document.getElementById("tdFinancialAttribute2").innerHTML="<message:message code="attribute2"/>";
		document.getElementById("txtFinancialAttribute2").value=selectedArray[16];
	}
	if(originalArray[17]!=selectedArray[17]){
		document.getElementById("tdFinancialAttribute3").innerHTML="<font color='red'><message:message code="attribute3"/></font>";
		document.getElementById("txtFinancialAttribute3").value=selectedArray[17];
	}else{
		document.getElementById("tdFinancialAttribute3").innerHTML="<message:message code="attribute3"/>";
		document.getElementById("txtFinancialAttribute3").value=selectedArray[17];
	}
	if(originalArray[18]!=selectedArray[18]){
		document.getElementById("tdAccountOfficer").innerHTML="<font color='red'><message:message code="accountOfficer" /></font>";
		document.getElementById("txtAccountOfficer").value=selectedArray[18];
	}else{
		document.getElementById("tdAccountOfficer").innerHTML="<message:message code="accountOfficer" />";
		document.getElementById("txtAccountOfficer").value=selectedArray[18];
	}
	if(originalArray[19]!=selectedArray[19]){
		document.getElementById("tdGlEnrichId").innerHTML="<font color='red'><message:message code="glEnrichId" /></font>";
		document.getElementById("txtGLEnrichId").value=selectedArray[19];
	}else{
		document.getElementById("tdGlEnrichId").innerHTML="<message:message code="glEnrichId" />";
		document.getElementById("txtGLEnrichId").value=selectedArray[19];
	}
}
function dynamicRows(key){
	if(key!='-1'){
		$('#fcyLcyBal').removeAttr("hidden");
	}else{
		$('#fcyLcyBal').attr("hidden");
	}
}
function fnClearPlGl(){
	if(!stringHasValue(document.getElementById('txtPlGl').value)){
		document.getElementById('txtPlGlDes').value = "";	
	}
}
function fnClearAccountOfficer(){
	if(!stringHasValue(document.getElementById('txtAccountOfficer').value)){
		document.getElementById('txtAccountOfficerName').value = "";	
	}
}
function OnLoadDay(day){
	for(var i=1; i<=31; i++){
		document.getElementById("table"+i).style.display = "none";
	}
	if(day!="-1"){
		var day1 = document.getElementById(day).style;
		day1.display = "block";
	}
}
function fnClearGlEnrichId(){
	if(!stringHasValue(document.getElementById('txtGLEnrichId').value)){
		document.getElementById('txtGLEnrichIdDesc').value = "";	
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
<form  action="post" name="frmFinDlyHeaders" id="frmFinDlyHeaders">
<input type="hidden" id="popup" name="popup"/>
<input type="hidden" id="idPreviousActionType" name="previousActionType"/>
<input type="hidden" name="dateCreation" value="<%=finDlyHeadersVb.getDateCreation()%>"/>
<input type="hidden" name="dateLastModified" value="<%=finDlyHeadersVb.getDateLastModified()%>"/>
<input type="hidden" name="maker" value="<%=finDlyHeadersVb.getMaker()%>"/>
<input type="hidden" name="verifier" value="<%=finDlyHeadersVb.getVerifier()%>"/>
<input type="hidden" name="csrfPreventionSalt" id="txtCsrfPreventionSalt" value="<c:out value='${csrfPreventionSalt}'/>"/>
<table border="0"  id="tableID"  width="100%" cellpadding="0" cellspacing="1">
<tbody>
	<tr>
		<td nowrap><message:message code="country" />&nbsp;<span style="color:red;">*</span></td>
		 <td>
			<input type="text" style="width: 180px;text-transform: uppercase" autocomplete="off" size="25" 
			onblur="fnEnterOnlyAlpha(event, this);" onkeyup="return fnEnterOnlyAlpha(event,this);" onkeypress="return fnEnterOnlyAlpha(event,this);" 
			maxlength="2" value="<%=finDlyHeadersVb.getCountry()%>" id="txtCountry" name="country" class=" x-form-text x-form-field">
			<img src="resources/themes/images/nav_screen_23.png" id="imgCountry" class="magimg" onclick="fnCountryLeBook('txtCountry', 'txtLeBook', '', '<message:message code='countryLEBook' />')" />

		</td>
		<td nowrap><message:message code="leBook" />&nbsp;<span style="color:red;">*</span></td>
		 <td>
			<input type="text" style="width: 330px;text-transform: uppercase" autocomplete="off" size="25" 
			onblur="fnOnlyInt(event, this);" onkeypress="return blockNonNumbers(this, event, false, false);" 
			maxlength="2" value="<%=finDlyHeadersVb.getLeBook()%>" id="txtLeBook" name="leBook" class=" x-form-text x-form-field">
			<img src="resources/themes/images/nav_screen_23.png" id="imgLeBook" class="magimg" onclick="fnCountryLeBook('txtCountry', 'txtLeBook', '', '<message:message code='countryLEBook' />')" />
		</td>
		<td nowrap><message:message code="adjReference"/></td>
		<td>
			<select class='chosen-select'  name="adjReference" id="adjReference" style="width:198px;" onchange="changeValues(this)">
			<%if(actionType == "QueryResults"){%>
			<option value = "<%=finDlyHeadersVb.getCustomerId()+'#'+finDlyHeadersVb.getContractId()+'#'+finDlyHeadersVb.getBsGl()+'#'+finDlyHeadersVb.getPlGl()+'#'+finDlyHeadersVb.getVisionOuc()+'#'+finDlyHeadersVb.getCurrency()+'#'+finDlyHeadersVb.getMisCurrency()+'#'+finDlyHeadersVb.getAccrualStatus()+'#'+finDlyHeadersVb.getCreditLine()+'#'+finDlyHeadersVb.getPoolCode()+'#'+finDlyHeadersVb.getSourceId()+'#'+finDlyHeadersVb.getRecordType()+'#'+finDlyHeadersVb.getOriginalOuc()+'#'+finDlyHeadersVb.getVisionSbu()+'#'+finDlyHeadersVb.getCostCenter()+'#'+(finDlyHeadersVb.getFinancialAttribute1()!=null  && !"".equalsIgnoreCase(finDlyHeadersVb.getFinancialAttribute1())?finDlyHeadersVb.getFinancialAttribute1():"") +'#'+(finDlyHeadersVb.getFinancialAttribute2()!=null  && !"".equalsIgnoreCase(finDlyHeadersVb.getFinancialAttribute2())?finDlyHeadersVb.getFinancialAttribute2():"")+'#'+(finDlyHeadersVb.getFinancialAttribute3()!=null  && !"".equalsIgnoreCase(finDlyHeadersVb.getFinancialAttribute3())?finDlyHeadersVb.getFinancialAttribute3():""+'#'+finDlyHeadersVb.getAccountOfficer()+'#'+finDlyHeadersVb.getGlEnrichId())%>" ><message:message code="select" /> </option>
			<%}%>
			<%if(finDlyAuditAC!=null && finDlyAuditAC.size()!=0){ 
				for(Ctr=0;Ctr < finDlyAuditAC.size();Ctr++){
				finDlyAuditVb = (FinDlyAuditVb) finDlyAuditAC.get(Ctr);%>
				<option  value = "<%=finDlyAuditVb.getCustomerId()+'#'+finDlyAuditVb.getContractId()+'#'+finDlyAuditVb.getBsGl()+'#'+finDlyAuditVb.getPlGl()+'#'+finDlyAuditVb.getVisionOuc()+'#'+finDlyAuditVb.getCurrency()+'#'+finDlyAuditVb.getMisCurrency()+'#'+finDlyAuditVb.getAccrualStatus()+'#'+finDlyAuditVb.getCreditLine()+'#'+finDlyAuditVb.getPoolCode()+'#'+finDlyAuditVb.getSourceId()+'#'+finDlyAuditVb.getRecordType()+'#'+finDlyAuditVb.getOriginalOuc()+'#'+finDlyAuditVb.getVisionSbu()+'#'+finDlyAuditVb.getCostCenter()+'#'+(finDlyAuditVb.getFinancialAttribute1()!=null  && !"".equalsIgnoreCase(finDlyAuditVb.getFinancialAttribute1())?finDlyAuditVb.getFinancialAttribute1():"") +'#'+(finDlyAuditVb.getFinancialAttribute2()!=null  && !"".equalsIgnoreCase(finDlyAuditVb.getFinancialAttribute2())?finDlyAuditVb.getFinancialAttribute2():"")+'#'+(finDlyAuditVb.getFinancialAttribute3()!=null  && !"".equalsIgnoreCase(finDlyAuditVb.getFinancialAttribute3())?finDlyAuditVb.getFinancialAttribute3():""+'#'+finDlyAuditVb.getAccountOfficer()+'#'+finDlyAuditVb.getGlEnrichId())%>" > <%=finDlyAuditVb.getAdjRefSeq().trim()%></option>
			<%}}%>
			</select>
		</td>
	</tr>
	<tr>
	<td nowrap id="tdID"><message:message code="yearMonth" />&nbsp;<span style="color:red;">*</span></td>
		<td id="tdID">
		<input type="text" onblur="fnOnlyInt(event, this);" onkeypress="return blockNonNumbers(this, event, false, false);" style="width: 190px;text-align: right;" 
		autocomplete="off" maxlength="6" size="20" class=" x-form-text x-form-field" value="<%=finDlyHeadersVb.getYearMonth()%>" id="txtYearMonth" name="yearMonth">
	</td>
	<td nowrap id="tdID"><message:message code="sequenceFd" />&nbsp;<span style="color:red;">*</span></td>
		<td id="tdID">
		<input type="text" onblur="fnOnlyInt(event, this);" onkeypress="return blockNonNumbers(this, event, false, false);" style="width: 330px;text-align:right" 
		autocomplete="off" maxlength="12" size="20" class=" x-form-text x-form-field" value="<%=finDlyHeadersVb.getSequenceFd()%>" id="txtSequenceFd" name="sequenceFd">
	</td>
	<td nowrap id="tdID"><message:message code="officeAccount" /></td>
		<td id="tdID">
		<input type="text" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" style="width: 190px;text-transform: uppercase;" 
		autocomplete="off" maxlength="20" size="20" class=" x-form-text x-form-field" value="<%=finDlyHeadersVb.getOfficeAccount()%>" id="txtOfficeAccount" name="officeAccount">
	</td>
	</tr>
	<tr>
		<td nowrap id="tdCustomerId" style="padding-top: 10Px;"><message:message code="customerId" /></td>
		 <td id="tdID">
			<input type="text" onblur="fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" style="width: 190px;text-transform:uppercase;" 
			autocomplete="off" maxlength="14" size="20" class=" x-form-text x-form-field" value="<%=finDlyHeadersVb.getCustomerId()%>" id="txtCustomerId" name="customerId">
			<img src="resources/themes/images/nav_screen_23.png" class="magimg" id="imgCustomerId" onclick="fnCustomers('txtCustomerId','','txtCountry','txtLeBook','<message:message code='customerId' />')"/>
		</td>
		<td nowrap id="tdContractId" style="padding-top: 10Px;"><message:message code="ContractId" /></td>
		 <td id="tdID" colspan="3">
			<input type="text" style="width: 330px;text-transform:uppercase;" autocomplete="off" size="25"  onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
			maxlength="20" value="<%=finDlyHeadersVb.getContractId()%>" id="txtContractId" name="contractId" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>
		<td nowrap id="tdBsGl" style="padding-top: 10Px;"><message:message code="bsGL" /></td>
		 <td id="tdID">
			<input type="text" onblur="fnEnterAlphaNumber(event, this);fnClearBsGl()" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" style="width: 190px;text-transform:uppercase;" 
			autocomplete="off" maxlength="12" size="20" class=" x-form-text x-form-field" value="<%=finDlyHeadersVb.getBsGl()%>" id="txtBsGl" name="bsGl">
			<img src="resources/themes/images/nav_screen_23.png" class="magimg" id="imgBsGl" onclick="fnGlCodes('txtBsGl','txtBsGlDes','txtCountry','txtLeBook','<message:message code='bsGL' />')"/>
		</td>
		<td nowrap id="tdID" ><message:message code="description" /></td>
		 <td id="tdID" colspan="3">
			<input type="text" style="width: 330px;" autocomplete="off" size="25" 
			maxlength="45" readonly="readonly" value="<%=finDlyHeadersVb.getBsGlDes()%>" id="txtBsGlDes" name="bsGlDes" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>
		<td nowrap id="tdPlGl" style="padding-top: 10Px;"><message:message code="plGL" /></td>
		 <td id="tdID">
			<input type="text" onblur="fnEnterAlphaNumber(event, this);fnClearPlGl()" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" style="width: 190px;text-transform:uppercase;" 
			autocomplete="off" maxlength="12" size="20" class=" x-form-text x-form-field" value="<%=finDlyHeadersVb.getPlGl()%>" id="txtPlGl" name="plGl">
			<img src="resources/themes/images/nav_screen_23.png" class="magimg" id="imgPlGl" onclick="fnGlCodes('txtPlGl','txtPlGlDes','txtCountry','txtLeBook','<message:message code='plGL' />')"/>
		</td>
		<td nowrap id="tdID"><message:message code="description" /></td>
		 <td id="tdID" colspan="3">
			<input type="text" style="width: 330px;" autocomplete="off" size="25" 
			maxlength="45" readonly="readonly" value="<%=finDlyHeadersVb.getPlGlDes()%>" id="txtPlGlDes" name="plGlDes" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>
	<td nowrap id="tdGlEnrichId" style="padding-top: 10Px;"><message:message code="glEnrichId" /></td>
		 <td id="tdID">
			<input type="text" onblur="fnEnterAlphaNumber(event, this);fnClearGlEnrichId()" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" maxlength="4" style="width: 190px;text-transform:uppercase;" autocomplete="off" size="20" 
			class=" x-form-text x-form-field" value="<%=finDlyHeadersVb.getGlEnrichId()%>" name="glEnrichId" id="txtGLEnrichId">
			<img src="resources/themes/images/nav_screen_23.png" id="imgGlEnrichId" class="magimg" onclick="fnGlEnrichId('txtGLEnrichId','','<message:message code='glEnrichId' />')"/>
	</td>
	<td nowrap id="tdPoolCode" style="padding-top: 10Px;"><message:message code="poolCode" /></td>
		 <td id="tdID" colspan="3">
			<input type="text" onblur="fnEnterAlphaNumber(event, this);fnClearGlEnrichId()" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
			maxlength="6" style="width: 330px;text-transform:uppercase;" autocomplete="off" size="20" 
			class=" x-form-text x-form-field" value="<%=finDlyHeadersVb.getPoolCode()%>" name="poolCode" id="txtPoolCode">
			<img src="resources/themes/images/nav_screen_23.png" id="imgPoolCodes" class="magimg" onclick="fnPoolCodes('txtPoolCode','','txtCountry','txtLeBook','<message:message code='poolCodes' />')"/>
	</td>
	</tr>
	<tr>
	<td nowrap id="tdCurrency" style="padding-top: 10Px;"><message:message code="currency" /></td>
		 <td id="tdID">
			<input type="text" onblur="fnEnterAlphaNumber(event, this);fnClearGlEnrichId()" 
			onkeyup="return fnEnterOnlyAlpha(event,this);" onkeypress="return fnEnterOnlyAlpha(event,this);" maxlength="3" style="width: 190px;text-transform:uppercase;" autocomplete="off" size="20" 
			class=" x-form-text x-form-field" value="<%=finDlyHeadersVb.getCurrency()%>" name="currency" id="txtCurrency">
			<img src="resources/themes/images/nav_screen_23.png" id="imgCurrency" class="magimg" onclick="fnCurrency('txtCurrency','','<message:message code='currency' />')"/>
	</td>
	<td nowrap id="tdMisCurrency" style="padding-top: 10Px;"><message:message code="misCurrencyMIS" /></td>
		 <td id="tdID" colspan="3">
			<input type="text" onblur="fnEnterAlphaNumber(event, this);fnClearGlEnrichId()" onkeyup="return fnEnterOnlyAlpha(event,this);" onkeypress="return fnEnterOnlyAlpha(event,this);" 
			maxlength="3" style="width: 330px;text-transform:uppercase;" autocomplete="off" size="20" 
			class=" x-form-text x-form-field" value="<%=finDlyHeadersVb.getMisCurrency()%>" name="misCurrency" id="txtMisCurrency">
			<img src="resources/themes/images/nav_screen_23.png" id="imgMISCurrecny" class="magimg" onclick="fnCurrency('txtMisCurrency','','<message:message code='misCurrencyMIS' />')"/>
	</td>
	</tr>
	<tr>
		<td id="tdRecordType" style="padding-top: 10Px;" nowrap><message:message code="recordType" /></td>
		<td id="tdID">
				<select class='chosen-select'  name="recordType" id="lstRecordType" style="width:198px;">
				<option name="recordType" value="-1"><message:message code="select" /></option>
				<% for (Ctr = 0; Ctr < recordTypeAC.size(); Ctr++){
					vObjNumTab = (NumSubTabVb) recordTypeAC.get(Ctr);
					if (finDlyHeadersVb.getRecordType()== vObjNumTab.getNumSubTab()){%>
						<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
					<%}else{%>
						<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
					<%}}%>
				</select>
		</td>
		<td id="tdSourceId" style="padding-top: 10Px;" nowrap><message:message code="sourceId" /></td>
		<td id="tdID" colspan="3">
				<select class='chosen-select'  name="sourceId" id="lstSourceId" style="width:338px;">
				<option name="sourceId" value="-1"><message:message code="select" /></option>
				<% for (Ctr = 0; Ctr < sourceIdAC.size(); Ctr++){
					vObjNumTab = (NumSubTabVb) sourceIdAC.get(Ctr);
					if (finDlyHeadersVb.getSourceId()== vObjNumTab.getNumSubTab()){%>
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
			<input type="text" style="width: 190px;text-transform: uppercase" autocomplete="off" size="25" 
			onblur="fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
			maxlength="10" value="<%=finDlyHeadersVb.getVisionOuc()%>" id="txtVisionOuc" name="visionOuc" class=" x-form-text x-form-field">
			<img src="resources/themes/images/nav_screen_23.png" id='imgtxtVisionOuc' class="magimg" onclick="fnVisionOuc('txtVisionOuc','','txtCountry','txtLeBook','<message:message code='visionOuc' />')"/>
		</td>
		<td nowrap id="tdOriginalOuc" style="padding-top: 10Px;"><message:message code="originalOUC" /></td>
		<td id="tdID" colspan="3">
			<input type="text" style="width: 330px;text-transform: uppercase" autocomplete="off" size="25" 
			onblur="fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
			maxlength="10" value="<%=finDlyHeadersVb.getOriginalOuc()%>" id="txtOriginalOuc" name="originalOuc" class=" x-form-text x-form-field">
			<img src="resources/themes/images/nav_screen_23.png" id='imgOrgOuc' class="magimg" onclick="fnVisionOuc('txtOriginalOuc','','txtCountry','txtLeBook','<message:message code='originalOUC' />')"/>
		</td>
	</tr>
	<tr>
	<td nowrap id="tdVisionSbu" style="padding-top: 10Px;"><message:message code="visionSBU" /></td>
		<td id="tdID">
			<select class='chosen-select'  name="visionSbu" id="lstVisionSbu" style="width:198px;">
			<option name="visionSbu" value="-1"><message:message code="select" /></option>
			<% for (Ctr = 0; Ctr < visionSbuAC.size(); Ctr++){
				vObjAlphaTab = (AlphaSubTabVb) visionSbuAC.get(Ctr);
				if (finDlyHeadersVb.getVisionSbu().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
					<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}else{%>
					<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}}%>
			</select>
		</td>
		<td nowrap id="tdCostCenter" style="padding-top: 10Px;"><message:message code="costCenter" /></td>
		<td id="tdID" colspan="3">
			<input type="text" style="width: 330px;text-transform: uppercase" autocomplete="off" size="25" 
			onblur="fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
			maxlength="10" value="<%=finDlyHeadersVb.getCostCenter()%>" id="txtCostCenter" name="costCenter" class=" x-form-text x-form-field">
			<img src="resources/themes/images/nav_screen_23.png" id='imgCostCenter' class="magimg" onclick="fnCostCenter('txtCostCenter','','<message:message code='costCenter' />')"/>
		</td>
	</tr>
	<tr>
		<td nowrap id="tdAccountOfficer" style="padding-top: 10Px;"><message:message code="accountOfficer" /></td>
		 <td id="tdID">
			<input type="text" onblur="fnEnterAlphaNumber(event, this);fnClearAccountOfficer()" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" style="width: 190px;text-transform:uppercase;" 
			autocomplete="off" maxlength="15" size="20" class=" x-form-text x-form-field" value="<%=finDlyHeadersVb.getAccountOfficer()%>" id="txtAccountOfficer" name="accountOfficer">
			<img src="resources/themes/images/nav_screen_23.png" id="imgAccOfficer" class="magimg" onclick="fnAccountOfficer('txtAccountOfficer', 'txtAccountOfficerName', 'txtCountry', 'txtLeBook', '<message:message code='accountOfficer' />')"/>
		</td>
		<td nowrap id="tdID"><message:message code="name" /></td>
		 <td id="tdID" colspan="3">
			<input type="text" style="width: 330px;" autocomplete="off" size="25" 
			maxlength="45" readonly="readonly" value="<%=finDlyHeadersVb.getAccountOfficerName()!=null?finDlyHeadersVb.getAccountOfficerName():""%>" id="txtAccountOfficerName" name="accountOfficerName" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>
	<td nowrap id="tdAccrualStatus" style="padding-top: 10Px;"><message:message code="accrualStatus" /></td>
		<td id="tdID">
			<select class='chosen-select'  name="accrualStatus" id="lstAccrualStatus" style="width:198px;">
			<option name="accrualStatus" value="-1"><message:message code="select" /></option>
			<% for (Ctr = 0; Ctr < accrualStatusAC.size(); Ctr++){
				vObjNumTab = (NumSubTabVb) accrualStatusAC.get(Ctr);
				if (finDlyHeadersVb.getAccrualStatus()==(vObjNumTab.getNumSubTab())){%>
					<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
				<%}else{%>
					<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
				<%}}%>
			</select>
		</td>
		<td nowrap id="tdCreditLine" style="padding-top: 10Px;"><message:message code="creditLine"/></td>
		<td id="tdID" colspan="3">
			<input type="text" style="width: 330px;text-transform: uppercase" autocomplete="off" size="25" 
			onblur="fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
			maxlength="11" value="<%=finDlyHeadersVb.getCreditLine()%>" id="txtCreditLine" name="creditLine" class=" x-form-text x-form-field">
			<img src="resources/themes/images/nav_screen_23.png" id='imgCreditLine' class="magimg" onclick="fnCreditLine('txtCreditLine','','<message:message code='creditLine' />')"/>
		</td>
	</tr>
	<tr>
		<td nowrap id="tdFinancialAttribute1" style="padding-top: 10Px;"><message:message code="attribute1"/></td>
		<td id="tdID">
			<input type="text" style="width: 190px;text-transform: uppercase" autocomplete="off" size="25" 
			onblur="fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
			maxlength="12" value="<%=finDlyHeadersVb.getFinancialAttribute1()%>" id="txtFinancialAttribute1" name="financialAttribute1" class=" x-form-text x-form-field">
		</td>
		<td nowrap id="tdFinancialAttribute2" style="padding-top: 10Px;"><message:message code="attribute2"/></td>
		<td id="tdID">
			<input type="text" style="width: 330px;text-transform: uppercase" autocomplete="off" size="25" 
			onblur="fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
			maxlength="12" value="<%=finDlyHeadersVb.getFinancialAttribute2()%>" id="txtFinancialAttribute2" name="financialAttribute2" class=" x-form-text x-form-field">
		</td>
		<td nowrap id="tdFinancialAttribute3" style="padding-top: 10Px;"><message:message code="attribute3"/></td>
		<td id="tdID">
			<input type="text" style="width: 190px;text-transform: uppercase" autocomplete="off" size="25" 
			onblur="fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
			maxlength="12" value="<%=finDlyHeadersVb.getFinancialAttribute3()%>" id="txtFinancialAttribute3" name="financialAttribute3" class=" x-form-text x-form-field">
		</td>
		</tr>
		</tbody>
	</table>
	<table width="100%" border="0" id="tableID" style="padding-top:0px;">
	<tr>
		<td colspan="6" id="tdID"><hr id="hrcol"></td>
	</tr>
	<tr>
		<td colspan="4" id="tdID"><label style="font-size:13px;padding-bottom: 8px;color: #29ABE1 !important"><message:message code="balances"/></label></td>
	</tr>
	</table>
<table width="100%" border="0" id="tableID" style="padding-top:0px;">
    <tr>
     <td id="tdID" nowrap width="16%"><message:message code="day" /></td>
          <td id="tdID" >
			<select class='chosen-select'  name="days" id="lstDays" style="width:258px;" onload="OnLoadDay(this.value);" onchange="OnLoadDay(this.value);">
			<option selected value="-1"><message:message code="select" /></option>
			<option value="table1"><message:message code="day" /> 1</option>
			<option value="table2"><message:message code="day" /> 2</option>
			<option value="table3"><message:message code="day" /> 3</option>
			<option value="table4"><message:message code="day" /> 4</option>
			<option value="table5"><message:message code="day" /> 5</option>
			<option value="table6"><message:message code="day" /> 6</option>
			<option value="table7"><message:message code="day" /> 7</option>
			<option value="table8"><message:message code="day" /> 8</option>
			<option value="table9"><message:message code="day" /> 9</option>
			<option value="table10"><message:message code="day" /> 10</option>
			<option value="table11"><message:message code="day" /> 11</option>
			<option value="table12"><message:message code="day" /> 12</option>
			<option value="table13"><message:message code="day" /> 13</option>
			<option value="table14"><message:message code="day" /> 14</option>
			<option value="table15"><message:message code="day" /> 15</option>
			<option value="table16"><message:message code="day" /> 16</option>
			<option value="table17"><message:message code="day" /> 17</option>
			<option value="table18"><message:message code="day" /> 18</option>
			<option value="table19"><message:message code="day" /> 19</option>
			<option value="table20"><message:message code="day" /> 20</option>
			<option value="table21"><message:message code="day" /> 21</option>
			<option value="table22"><message:message code="day" /> 22</option>
			<option value="table23"><message:message code="day" /> 23</option>
			<option value="table24"><message:message code="day" /> 24</option>
			<option value="table25"><message:message code="day" /> 25</option>
			<option value="table26"><message:message code="day" /> 26</option>
			<option value="table27"><message:message code="day" /> 27</option>
			<option value="table28"><message:message code="day" /> 28</option>
			<option value="table29"><message:message code="day" /> 29</option>
			<option value="table30"><message:message code="day" /> 30</option>
			<option value="table31"><message:message code="day" /> 31</option>
			</select>
		</td>
	</tr>
	</tbody>
	</table>
	<table width="100%" cellspacing="5" cellpadding="7" border="0" id="tableID" style="padding-top:0px;">	
       <tr class="txt">
    	 <td width="15%" class="txt">&nbsp;</td>
        <td colspan="2" class="centerheading" width="40%"><b><message:message code="fcy" /></b></td>
        <td colspan="2" class="centerheading" width="40%"><b><message:message code="lcy" /></b></td>
    </tr>
  	<tr class="txt" >
     <td class="txt">&nbsp;</td>
        <td class="centerheading" width="20%"><b><message:message code="dr" /></b></td>
        <td class="centerheading" width="20%"><b><message:message code="cr" /></b></td>
        <td class="centerheading" width="20%"><b><message:message code="dr" /></b></td>
        <td class="centerheading" width="20%"><b><message:message code="cr" /></b></td>
  	</tr>
  	</table>
	<%if(map!=null && map.size()!=0){
		 //for (Set key : map.keySet()){
			Set key= map.keySet();
			List list=new ArrayList(key);
			Collections.sort(list);
			for(int day= 0;day<31; day++){%>
				<table width="98%" border="0" cellspacing="2" id="table<%=day+1%>" style="display: none">
				<%
			for (int Ctr1 = 0; Ctr1 < list.size(); Ctr1++){
				Map mapChild=(Map)map.get(list.get(Ctr1));
				List drList=(List)mapChild.get("DR");
				List crList=(List)mapChild.get("CR");
				List plList=(List)mapChild.get("PL");
				if(plList.size()==0){%>
				<tr class="txt">
        			<td width="385px" style="padding-left: 5px"><%=(drList.size()!=0)?drList.get(31):crList.get(31)%></td>
			        <td width="315px"><input class='txt' style="text-align:right; border: 0px" readonly="readonly" value ="<%=drList.size()>0?drList.get(day):"0.00"%>"></td>
			        <td width="310px"><input class='txt' style="text-align:right; border: 0px" readonly="readonly" value ="<%=crList.size()>0?crList.get(day):"0.00"%>"></td>
			        <td width="310px"><input class='txt' style="text-align:right; border: 0px" readonly="readonly" value="<%=drList.size()>0?drList.get(day+32):"0.00"%>"></td>
			        <td><input class='txt' style="text-align:right; border: 0px" readonly="readonly" value="<%=crList.size()>0?crList.get(day+32):"0.00"%>"></td>
	  			</tr>
				<%}else{%>
					<tr class="txt">
        				<td width="385px"><%=(plList.size()!=0)?plList.get(31):plList.get(31)%></td>
       					<td width="315px"><input class='txt' style="text-align:right; border: 0px" readonly="readonly" value ="<%=plList.size()>0?plList.get(day):"0.00"%>"></td>
        				<td width="310px"><%=plList.size()>0?plList.get(day):"0.00"%></td>
        				<td width="310px"><%=plList.size()>0?plList.get(day+32):"0.00"%></td>
        				<td><%=plList.size()>0?plList.get(day+32):"0.00"%></td>
	  				</tr>
			<%}
				}%>
			</table>				
				<%	
			}
		  //}
		}%>
	<table border="0"  id="tableID"  width="100%" cellpadding="0" cellspacing="1">
	<tbody>
	<tr>
		<td colspan="15" id="tdID"><hr id="hrcol"></td>
	</tr>
	</tbody>
	</table>
	<table border="0"  id="tableID"  width="90%" cellpadding="0" cellspacing="1">
	<tr>
		<td colspan="4" id="tdID"><label style="font-size:13px;padding-bottom: 8px;color: #29ABE1 !important"><message:message code="mappings"/></label></td>
	</tr>
	<tr>
	<td nowrap id="tdID"><message:message code="frlLineBS"/></td>
		<td id="tdID">
			<input type="text" style="width: 200px;text-transform: uppercase" autocomplete="off" size="25" 
			onblur="fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
			maxlength="8" value="<%=finDlyHeadersVb.getFrlLineBs()!=null?finDlyHeadersVb.getFrlLineBs():""%>" readonly="readonly" id="txtFrlLineBs" name="frlLineBs" class=" x-form-text x-form-field">
		</td>
		<td nowrap id="tdID"></td>
		<td id="tdID">
			<input type="text" style="width: 365px;text-transform: uppercase" autocomplete="off" size="25" 
			onblur="fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
			maxlength="45" value="<%=finDlyHeadersVb.getFrlLineBsDesc()!=null?finDlyHeadersVb.getFrlLineBsDesc():""%>" readonly="readonly" id="txtFrlLineBsDesc" name="frlLineBsDesc" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>
	<td nowrap id="tdID"><message:message code="frlLinePL"/></td>
		<td id="tdID">
			<input type="text" style="width: 200px;text-transform: uppercase" autocomplete="off" size="25" 
			onblur="fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
			maxlength="8" value="<%=finDlyHeadersVb.getFrlLinePl()!=null?finDlyHeadersVb.getFrlLinePl():""%>" readonly="readonly" id="txtFrlLinePl" name="frlLinePl" class=" x-form-text x-form-field">
		</td>
		<td nowrap id="tdID"></td>
		<td id="tdID">
			<input type="text" style="width: 365px;text-transform: uppercase" autocomplete="off" size="25" 
			onblur="fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
			maxlength="45" value="<%=finDlyHeadersVb.getFrlLinePlDesc()!=null?finDlyHeadersVb.getFrlLinePlDesc():""%>" readonly="readonly" id="txtFrlLinePlDesc" name="frlLinePlDesc" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>
		<td nowrap id="tdID"><message:message code="mrlLine"/></td>
		<td id="tdID">
			<input type="text" style="width: 200px;text-transform: uppercase" autocomplete="off" size="25" 
			onblur="fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
			maxlength="8" value="<%=finDlyHeadersVb.getMrlLine()!=null?finDlyHeadersVb.getMrlLine():""%>" readonly="readonly" id="txtMrlLine" name="mrlLine" class=" x-form-text x-form-field">
		</td>
		<td nowrap id="tdID"></td>
		<td id="tdID">
			<input type="text" style="width: 365px;text-transform: uppercase" autocomplete="off" size="25" 
			onblur="fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
			maxlength="45" value="<%=finDlyHeadersVb.getMrlLineDesc()!=null?finDlyHeadersVb.getMrlLineDesc():""%>" readonly="readonly" id="txtMrlLineDesc" name="mrlLineDesc" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>
		<td nowrap id="tdID"><message:message code="product"/></td>
		<td id="tdID">
			<input type="text" style="width: 200px;text-transform: uppercase" autocomplete="off" size="25" 
			onblur="fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
			maxlength="8" value="<%=finDlyHeadersVb.getProduct()!=null?finDlyHeadersVb.getProduct():""%>" readonly="readonly" id="txtProduct" name="product" class=" x-form-text x-form-field">
		</td>
		<td nowrap id="tdID"></td>
		<td id="tdID">
			<input type="text" style="width: 365px;text-transform: uppercase" autocomplete="off" size="25" 
			onblur="fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
			maxlength="45" value="<%=finDlyHeadersVb.getProductDesc()!=null?finDlyHeadersVb.getProductDesc():""%>" readonly="readonly" id="txtProductDesc" name="productDesc" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>
		<td nowrap id="tdID"><message:message code="gLProduct"/></td>
		<td id="tdID">
			<input type="text" style="width: 200px;text-transform: uppercase" autocomplete="off" size="25" 
			onblur="fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
			maxlength="8" value="<%=finDlyHeadersVb.getGlProduct()!=null?finDlyHeadersVb.getGlProduct():""%>" readonly="readonly" id="txtGlProduct" name="glProduct" class=" x-form-text x-form-field">
		</td>
		<td nowrap id="tdID"></td>
		<td id="tdID">
			<input type="text" style="width: 365px;text-transform: uppercase" autocomplete="off" size="25" 
			onblur="fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
			maxlength="45" value="<%=finDlyHeadersVb.getGlProductDesc()!=null?finDlyHeadersVb.getGlProductDesc():""%>" readonly="readonly" id="txtGlProductDesc" name="glProductDesc" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>
		<td nowrap id="tdID"><message:message code="oucproduct"/></td>
		<td id="tdID">
			<input type="text" style="width: 200px;text-transform: uppercase" autocomplete="off" size="25" 
			onblur="fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
			maxlength="8" value="<%=finDlyHeadersVb.getOucProduct()%>" readonly="readonly" id="txtOucProduct" name="oucProduct" class=" x-form-text x-form-field">
		</td>
		<td nowrap id="tdID"></td>
		<td id="tdID">
			<input type="text" style="width: 365px;text-transform: uppercase" autocomplete="off" size="25" 
			onblur="fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
			maxlength="45" value="<%=finDlyHeadersVb.getOucProductDesc()%>" readonly="readonly" id="txtOucProductDesc" name="oucProductDesc" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>
		<td nowrap id="tdID"><message:message code="oucOverride"/></td>
		<td id="tdID">
			<input type="text" style="width: 200px;text-transform: uppercase" autocomplete="off" size="25" 
			onblur="fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
			maxlength="8" value="<%=finDlyHeadersVb.getOucOverride()%>" readonly="readonly" id="txtOucOverride" name="oucOverride" class=" x-form-text x-form-field">
		</td>
		<td nowrap id="tdID"></td>
		<td id="tdID">
			<input type="text" style="width: 365px;text-transform: uppercase" autocomplete="off" size="25" 
			onblur="fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
			maxlength="45" value="<%=finDlyHeadersVb.getOucOverrideDesc()%>" readonly="readonly" id="txtOucOverrideDesc" name="oucOverrideDesc" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>
	<td nowrap id="tdID"></td>
	</tr>
</table>
	<% if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length() > 0){
		if("F".equalsIgnoreCase(strSeverity)){%>
			<script>
			actionType = '<%=finDlyHeadersVb.getPreviousActionType()%>';
			$.msgBox({
					title:"<message:message code='error' javaScriptEscape='true' />",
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
				var limit = document.frmFinDlyHeaders.elements.length;
				for (i=0;i<limit;i++) {
					document.frmFinDlyHeaders.elements[i].disabled = true;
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
		$('#txtDateLastBackup').datepick();
	});
	fnUpdateRestrication();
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
			<span class="wowwindow-title"><message:message code="review" /></span>
		</div>
		<div class="slidingDivreview" style="display: block;background-color:#000;height:500px;width:560px;">
		</div>
	</div>
	<div id="fadecontentreview" class="black_overlaycontentreview"></div>
	
	
<div id="lightcontent" class="white_overlaycontent">
	<div class="wowwindow-controlbar">
		<div onclick="lightclose();" title="<message:message code="clickToClose"/>" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
			<div id="show_hide" title="<message:message code="clickToMinimize"/>" style="margin-top:5px;cursor:pointer;" class="x-tool x-tool-toggle "></div>
		<span class="wowwindow-title"><message:message code="finDlyHeadersQuery" /></span>
	</div>
	<div class="slidingDiv" style="display: block;background-color:#000;height:500px;width:560px;">
	</div>
</div>
<div id="fadecontent" class="black_overlaycontent"></div>
<%if(queryPopupLength >2){%>
	<script>
	if(sessionStorage.getItem("popup")!=''){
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