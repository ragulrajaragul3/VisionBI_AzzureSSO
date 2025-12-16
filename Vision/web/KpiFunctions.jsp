<%@page import="com.vision.vb.KPIProcessDefinitionVb"%>
<%@page import="org.apache.activemq.kaha.MapContainer"%>
<%@page import="javax.swing.text.Document"%>
<%@page import="com.vision.util.ValidationUtil"%>
<%@include file="taglib_includes.jsp" %>
<%@include file="MagnifierFunction.jsp"%>
<%@page import="java.util.Map"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@page import="com.vision.wb.KpiFunctionsWb"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.vb.KpiFunctionsVb"%>
<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@include file="StringUtils.jsp"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>

<%	/* JSP Variables Initialisation */
  	String actionType = "clear";
  	String strMakerName       = "";
  	String strResult = "";
  	String strSeverity = "S";
  	int Ctr =0;
  	
	Map map = null;	
  	String strVerifierName    = "";
	ExceptionCode exceptionCode = null;
	KpiFunctionsVb vObjMain = new KpiFunctionsVb();
	//FinDlyAuditVb finDlyAuditVb = null;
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
	KPIProcessDefinitionVb kpiProcessDefinitionVb = new KPIProcessDefinitionVb();
	ArrayList errorsApprove = new ArrayList();
	int label3=0;
	int label4=0;
	int label5=0;
	HttpSession httpses = request.getSession();
	ArrayList arrayListTmp = new ArrayList();
	int queryPopupLength = -1;
	if(session.getAttribute("pageLoadValues")!=null){
		ExceptionCode excepCode =(ExceptionCode) session.getAttribute("pageLoadValues");
		arrayListTmp = (ArrayList)excepCode.getResponse();
		kpiProcessDefinitionVb = (KPIProcessDefinitionVb)arrayListTmp.get(0);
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
		vObjMain = (KpiFunctionsVb)exceptionCode.getOtherInfo();
		actionType = exceptionCode.getActionType();
		errorsApprove = (ArrayList)exceptionCode.getResponse();
	}
	
	if(request.getAttribute("QueryResults") != null){
		List queryList = (ArrayList)request.getAttribute("QueryResults");
		actionType = (String)queryList.get(0);
		exceptionCode = (ExceptionCode)queryList.get(1);
		vObjMain = (KpiFunctionsVb)exceptionCode.getOtherInfo();
		//finDlyAuditAC = (ArrayList)vObjMain.getFinDlyAudit();
		map = (HashMap)exceptionCode.getResponse();
	}
	String popup  ="";
	%>

<script>
var dbStatus = '<%=vObjMain.getDbStatus()%>';
screenVerificationReqd = '<%=vObjMain.isVerificationRequired()%>';
actionType = '<%=actionType%>';
isKpiFunctionScreen = true;
actionSeverity = 'S';
recordMaker = '<%=vObjMain.getMaker()%>';
recordIndicator = '<%=vObjMain.getRecordIndicator()%>';
actionSeverity = '<%=strSeverity%>';
function fnUpdateRestrication(){
	if(updateRestriction == "Y"){
		if(stringHasValue(updateRestCountry)){
			document.frmKpiFunctions.txtCountry.value = updateRestCountry;
			document.frmKpiFunctions.txtCountry.disabled = true;
			$("#imgCountry").css('cursor','default');
		}
		if(stringHasValue(updateRestLeBook)){
			document.frmKpiFunctions.txtLeBook.value = updateRestLeBook;
			document.frmKpiFunctions.txtLeBook.disabled = true;
			$("#imgLeBook").css('cursor','default');
		}
	}
}
function fnCopy(){
	if(fnValidate()){
		fnSubmitForm("copyKPIFunctions.html","frmKpiFunctions");
	}
}
function fnValidate(){
 if(!stringHasValue(document.getElementById('txtCountry').value)){
  showAlert("<message:message code='country' javaScriptEscape='true' />", "<message:message code='alertCountry' javaScriptEscape='true' />", "error", 'txtCountry');
  return false;
 }
if(!stringHasValue(document.getElementById('txtLeBook').value)){
  showAlert("<message:message code='leBook' javaScriptEscape='true' />", "<message:message code='alertlebook' javaScriptEscape='true' />", "error", 'txtLeBook');
  return false;
 }
 if(!stringHasValue(document.getElementById('txtOldVersionId').value)){
  showAlert("<message:message code='versionId' javaScriptEscape='true' />", "<message:message code='alertVersionId' javaScriptEscape='true' />", "error", 'txtOldVersionId');
  return false;
 }
 if(!stringHasValue(document.getElementById('txtPeriodFrom').value)){
		showAlert("<message:message code='assessmentStart' javaScriptEscape='true' />", "<message:message code='alertPleaseentervalueforAssessmentPeriodStart' javaScriptEscape='true' />", 'error', 'txtPeriodFrom');		
		return false;
 }
 if(!stringHasValue(document.getElementById('txtPeriodTo').value)){
	showAlert("<message:message code='appraisalEnd' javaScriptEscape='true' />", "<message:message code='alertPleaseentervalueforAssessmentPeriodEnd' javaScriptEscape='true' />", 'error', 'txtPeriodTo');		
	return false;
 }
 if(!stringHasValue(document.getElementById('txtNewVersionId').value)){
  showAlert("<message:message code='versionId' javaScriptEscape='true' />", "<message:message code='alertOldVersionId' javaScriptEscape='true' />", "error", 'txtNewVersionId');
  return false;
 }
 if(document.getElementById('txtOldVersionId').value == document.getElementById('txtNewVersionId').value){
 	showAlert("<message:message code='versionId' javaScriptEscape='true' />", "<message:message code='alertNewVersionIdshouldnotbesameasOldVersionId' javaScriptEscape='true' />", "error", 'txtNewVersionId');
 	return false;
 }
 return true;
}

function fnValidateApprove(){
 if(!stringHasValue(document.getElementById('txtAppCountry').value)){
  showAlert("<message:message code='country' javaScriptEscape='true' />", "<message:message code='alertCountry' javaScriptEscape='true' />", "error", 'txtAppCountry');
  return false;
 }
 if(!stringHasValue(document.getElementById('txtAppLeBook').value)){
  showAlert("<message:message code='leBook' javaScriptEscape='true' />", "<message:message code='alertlebook' javaScriptEscape='true' />", "error", 'txtAppLeBook');
  return false;
 }
 
 if(!stringHasValue(document.getElementById('txtAppVersionId').value)){
  showAlert("<message:message code='versionId' javaScriptEscape='true' />", "<message:message code='alertVersionId' javaScriptEscape='true' />", "error", 'txtAppVersionId');
  return false;
 }
 if(!stringHasValue(document.getElementById('txtKpiProcessDefId').value)){
  showAlert("<message:message code='definitionId' javaScriptEscape='true' />", "<message:message code='alertPleaseEntervalueforDefinitionId' javaScriptEscape='true' />", "error", 'txtKpiProcessDefId');
  return false;
 }
 return true;
}
function disableKeyFields(disableValue){
	/* document.frmKpiFunctions.txtCountry.disabled = disableValue;
	document.frmKpiFunctions.txtLeBook.disabled = disableValue;
	document.frmKpiFunctions.txtOldVersionId.disabled = disableValue;
	document.frmKpiFunctions.txtNewVersionId.disabled = disableValue;	
	if(disableValue == true){
		$("#imgCountry").css('cursor','default');
		$("#imgLeBook").css('cursor','default');
	} */
}
function fnClear(){
$("#txtCsrfPreventionSalt").prop("disabled",false);
	fnSubmitForm("clearKPIFunctions.html","frmKpiFunctions");
}
var ajx_req1;

function fnClearCountry(){
	if(!stringHasValue(document.getElementById('txtCountry').value)){
		document.getElementById('txtLeBook').value = "";	
	}
}
function fnClearBsGl(){
	if(!stringHasValue(document.getElementById('txtBsGl').value)){
		document.getElementById('txtBsGlDesc').value = "";	
	}
}
function fnClearGlEnrichId(){
	if(!stringHasValue(document.getElementById('txtGLEnrichId').value)){
		document.getElementById('txtGLEnrichIdDesc').value = "";	
	}
}
// Magnifier PopUp for Frl Line Debit/Credit
$(document).ready(function() {
	if(actionType=='Clear'){
		sessionStorage.setItem("popup",'');
	}
});

function fnVersionId(txtOldVersionId, txtVersionDesc, txtperiodFrom, txtPeriodTo,txtCountry, txtLeBook,title){
	
	var leBook = document.getElementById('txtLeBook').value;
	var country = document.getElementById('txtCountry').value;
	var oldVersionId = document.getElementById('txtOldVersionId').value;

	var query = "SELECT KPI_VERSION_ID, DESCRIPTION, Format(START_DATE, 'dd-MM-yyyy') START_DATE, Format(END_DATE, 'dd-MM-yyyy') END_DATE, COUNTRY, LE_BOOK FROM KPI_VERSIONS WHERE KPI_VERSION_STATUS = 0";

	if(leBook != null && stringHasValue(leBook)){
		query =  query+"  AND LE_BOOK = ___"+leBook+"--- ";
	}
	if(country != null && stringHasValue(country)){
		query =  query+" AND COUNTRY = ___"+country+"--- ";
	}
	if(oldVersionId != null && stringHasValue(oldVersionId)){
		query =  query+" AND KPI_VERSION_ID LIKE ___"+oldVersionId+"---! ";
	}
 
	query = query + " ORDER BY KPI_VERSION_ID";
	fnQueryString1('txtPeriodFrom','txtPeriodTo','txtOldVersionId','txtVersionDesc', "<message:message code='country'/>", "<message:message code='leBook'/>", "<message:message code='kpiVersionId'/>","<message:message code='description'/>", title, query, 6,"DESCRIPTION");
}
function fnAppVersionId(txtAppVersionId, txtAppVersionDesc, txtAppperiodFrom, txtAppPeriodTo,txtAppCountry, txtAppLeBook,title){
	
	var leBook = document.getElementById('txtLeBook').value;
	var country = document.getElementById('txtCountry').value;
	var oldVersionId = document.getElementById('txtOldVersionId').value;

	var query = "SELECT KPI_VERSION_ID, DESCRIPTION, Format(START_DATE, 'dd-MM-yyyy') START_DATE, Format(END_DATE, 'dd-MM-yyyy') END_DATE, COUNTRY, LE_BOOK FROM KPI_VERSIONS WHERE KPI_VERSION_STATUS = 0";

	if(leBook != null && stringHasValue(leBook)){
		query =  query+"  AND LE_BOOK = ___"+leBook+"--- ";
	}
	if(country != null && stringHasValue(country)){
		query =  query+" AND COUNTRY = ___"+country+"--- ";
	}
	if(oldVersionId != null && stringHasValue(oldVersionId)){
		query =  query+" AND KPI_VERSION_ID LIKE ___"+oldVersionId+"---! ";
	}
 
	query = query + " ORDER BY KPI_VERSION_ID";
	fnQueryString1('txtAppPeriodFrom','txtAppPeriodTo','txtAppVersionId','txtAppVersionDesc', "<message:message code='country'/>", "<message:message code='leBook'/>", "<message:message code='kpiVersionId'/>","<message:message code='description'/>", title, query, 6, "DESCRIPTION");
}

function fnQueryString1(targetField1, targetField2, targetField3, targetFieldDesc, header1, header2, header3, header4, title, query, numberOfCol,Des){
	
	var queryString = '';
	queryString=queryString+'header1='+header1;
	queryString=queryString+'&header2='+header2;
	queryString=queryString+'&header3='+header3;
	queryString=queryString+'&header4='+header4;
	
	if(parseInt(numberOfCol)>0){
		queryString=queryString+'&numberOfCols='+numberOfCol;
	}

	queryString=queryString+'&targetField1='+targetField1;
	queryString=queryString+'&targetField2='+targetField2;
	queryString=queryString+'&targetField3='+targetField3;
	queryString=queryString+'&targetFieldDesc='+targetFieldDesc;
	
	queryString=queryString+'&makerName='+title;
	if(width1 != '')
		queryString=queryString+'&coumnOneWidth='+width1;

	if(width2 != '')
		queryString=queryString+'&coumnTowWidth='+width2;

	if(width3 != '')
		queryString=queryString+'&coumnThreeWidth='+width3;	

	var width4 = '';
	if(width4 != '')
		queryString=queryString+'&coumnFourWidth='+width4;	
	
	if(Des != '')
		queryString=queryString+'&description='+Des;	
	
		queryString=queryString+'&query='+query;
		if(ajx_req1){
			ajx_req1.abort();
		}
    	fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'MagnifierWindow1.html?'+queryString,
		type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		beforeSend: function (){
     	   showProgressBar();
  	 	},complete: function (){
        	hideProgressBar();
 	    },success: function(output) {
			if(output!="" && output!="0"){
		 		$('#lightcontentreview').html(output);
	    	}else{
		 		$('#lightcontentreview').html('<p style="padding:5px;color:red;">No Records Found.</p>');
	    	}
		}
	  });
}
function fnClearVersionId(){
	if(!stringHasValue(document.getElementById('txtOldVersionId').value)){
		document.getElementById('txtVersionDesc').value = "";
		document.getElementById('txtPeriodFrom').value = "";
		document.getElementById('txtPeriodTo').value = "";	
	}
}
function fnClearVersionIdApp(){
	if(!stringHasValue(document.getElementById('txtAppVersionId').value)){
		document.getElementById('txtAppVersionDesc').value = "";
		document.getElementById('txtAppPeriodFrom').value = "";
		document.getElementById('txtAppPeriodTo').value = "";	
	}
}
function fnClearNewVersionId(){
	if(!stringHasValue(document.getElementById('txtNewVersionId').value)){
		document.getElementById('txtNewVersionDesc').value = "";
		document.getElementById('txtNewPeriodFrom').value = "";
		document.getElementById('txtNewPeriodTo').value = "";	
	}
}
function fnApprove(){
	if(fnValidateApprove()){
		fnSubmitForm("approveKpiFunctions.html","frmKpiFunctions");
	}
}
function fnDefinitionId(title){

	var leBook = $('#txtAppLeBook').val();
	var country = document.getElementById('txtAppCountry').value;
	var definitionId = document.getElementById('txtKpiProcessDefId').value;
	var versionId = document.getElementById('txtAppVersionId').value;

	var query = "SELECT DISTINCT DEFINITION_ID, KPI_VERSION_ID, '' DC1, '' DC2, COUNTRY, LE_BOOK FROM KPI_PROCESS_DEF WHERE KPI_PROCESS_DEF_STATUS = 0 AND PROCESS_STATUS = 0";
	
	if(leBook != null && stringHasValue(leBook)){
		query =  query+"  AND LE_BOOK = ___"+leBook+"--- ";
	}
	if(country != null && stringHasValue(country)){
		query =  query+" AND COUNTRY = ___"+country+"--- ";
	}
	if(definitionId != null && stringHasValue(definitionId)){
		query =  query+" AND DEFINITION_ID LIKE ___"+definitionId+"---! ";
	}
	if(versionId != null && stringHasValue(versionId)){
		query =  query+" AND KPI_VERSION_ID LIKE ___"+versionId+"---! ";
	}
 
	query = query + " ORDER BY COUNTRY, LE_BOOK, KPI_VERSION_ID, DEFINITION_ID";
	
	fnQueryString1('','','txtKpiProcessDefId','', "<message:message code='country'/>", "<message:message code='leBook'/>", "<message:message code='definitionId'/>","<message:message code='kpiVersionId'/>", title, query, 6);
	}
function fnErrorRecord(){
	var queryString='';
		queryString = $("#frmKpiFunction").serialize();     
		if(ajx_req1){
 	  		ajx_req1.abort();
    	}
 	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'KpiFunctionsErrors.html',
 	    	 data:queryString,
 		 	 type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
 		 	 beforeSend: function (){
 		 		document.getElementById('lightcontent').style.display='none';
				document.getElementById('fadecontent').style.display='none';
     			showProgressBar();
  	  	     },complete: function (){
	          	hideProgressBar();
	          	document.getElementById('lightcontent').style.display='block';
				document.getElementById('fadecontent').style.display='block';

				 var w=$('#center').parent().width();
				 var aw=(w-586)/2;
				 $('.white_overlaycontent').css('top','5%');
				 $('.white_overlaycontent').css('left',aw);
				 $('.white_overlaycontent').css('right',aw);
		 		 $('#lightcontent').css('width','586px');
 		     },
 		 	  success: function(output) {
 			 	 if(output!="" && output!="0"){
 				 	 $('#lightcontent').html(output);
 			      }else{
 			 		 $('#lightcontent').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/></p>');
 			      }
 	 			}
 		  });
}	
function fnNewVersionId(txtNewVersionId, txtNewVersionDesc, txtNewPeriodFrom, txtNewPeriodTo,txtCountry, txtLeBook,title){

	var leBook = document.getElementById('txtLeBook').value;
	var country = document.getElementById('txtCountry').value;
	var newVersionId = document.getElementById('txtNewVersionId').value;

	var query = "SELECT KPI_VERSION_ID, DESCRIPTION, Format(START_DATE, 'dd-MM-yyyy') START_DATE, Format(END_DATE, 'dd-MM-yyyy') END_DATE, COUNTRY, LE_BOOK FROM KPI_VERSIONS WHERE KPI_VERSION_STATUS = 0";
	
	if(leBook != null && stringHasValue(leBook)){
		query =  query+"  AND LE_BOOK = ___"+leBook+"--- ";
	}
	if(country != null && stringHasValue(country)){
		query =  query+" AND COUNTRY = ___"+country+"--- ";
	}
	if(newVersionId != null && stringHasValue(newVersionId)){
		query =  query+" AND KPI_VERSION_ID LIKE ___"+newVersionId+"---! ";
	}
 
	query = query + " ORDER BY KPI_VERSION_ID";
	
	fnQueryString1('txtNewPeriodFrom','txtNewPeriodTo','txtNewVersionId','txtNewVersionDesc', "<message:message code='country'/>", "<message:message code='leBook'/>", "<message:message code='kpiVersionId'/>","<message:message code='description'/>", title, query, 6);
	}
	var tabs;
$(document).ready(function() {
	tabs = new Ext.TabPanel({
	        renderTo: 'tabs1',
	        width:'100%',
	        activeTab: 0,
	        margin:'10 0 0 10',
	        frame:true,
	        defaults:{autoHeight: true},
	        items:[
	            {contentEl:'kpi', title: '<message:message code="kpi" javaScriptEscape="true" />',id:'tab1'},
	            {contentEl:'approve', title: '<message:message code="approve" javaScriptEscape="true" />',id:'tab2'},
	        ]
	    });
		document.getElementById('tabs1').style.display='block';
		tabs.getItem('tab1').on('activate', function(){
			setKpiTabProfile( 'Copy',currentMaker, 'Y', pModify, pDelete, actionSeverity);
		});
		tabs.getItem('tab2').on('activate', function(){
				setKpiTabProfile( 'Approve',currentMaker, 'Y', pModify, pDelete, actionSeverity);
		});
		if($('#txtActionType').val() == 'QueryResults'){
			tabs.setActiveTab(0);
			tabs.getItem('tab2').disable();
		}
		if($('#txtActionType').val() == 'ApproveResults'){
			tabs.setActiveTab(1);
			tabs.getItem('tab1').disable();
		}
		if($('#txtActionType').val() == 'clear'){
			$('#txtCountry').val('<%=kpiProcessDefinitionVb.getCountry()%>');
			$('#txtAppCountry').val('<%=kpiProcessDefinitionVb.getCountry()%>');
			$('#txtLeBook').val('<%=kpiProcessDefinitionVb.getLeBook()%>');
			$('#txtAppLeBook').val('<%=kpiProcessDefinitionVb.getLeBook()%>');
			$('#txtOldVersionId').val('<%=kpiProcessDefinitionVb.getKpiVersionId()!=null?kpiProcessDefinitionVb.getKpiVersionId():""%>');
			$('#txtAppVersionId').val('<%=kpiProcessDefinitionVb.getKpiVersionId()!=null?kpiProcessDefinitionVb.getKpiVersionId():""%>');
			$('#txtVersionDesc').val('<%=kpiProcessDefinitionVb.getKpiVersionDescription()%>');
			$('#txtAppVersionDesc').val('<%=kpiProcessDefinitionVb.getKpiVersionDescription()%>');
			$('#txtPeriodFrom').val('<%=kpiProcessDefinitionVb.getValidityStart()!=null?kpiProcessDefinitionVb.getValidityStart():""%>');
			$('#txtPeriodTo').val('<%=kpiProcessDefinitionVb.getValidityEnd()!=null?kpiProcessDefinitionVb.getValidityEnd():""%>');
			$('#txtAppPeriodFrom').val('<%=kpiProcessDefinitionVb.getValidityStart()!=null?kpiProcessDefinitionVb.getValidityStart():""%>');
			$('#txtAppPeriodTo').val('<%=kpiProcessDefinitionVb.getValidityEnd()!=null?kpiProcessDefinitionVb.getValidityEnd():""%>');
			
		}
		if($('#txtActionType').val() == 'ApproveResults'){
			$('#txtAppCountry').val('<%=kpiProcessDefinitionVb.getCountry()%>');
			$('#txtAppLeBook').val('<%=kpiProcessDefinitionVb.getLeBook()%>');
			$('#txtAppVersionId').val('<%=kpiProcessDefinitionVb.getKpiVersionId()!=null?kpiProcessDefinitionVb.getKpiVersionId():""%>');
			$('#txtAppVersionDesc').val('<%=kpiProcessDefinitionVb.getKpiVersionDescription()%>');
			$('#txtAppPeriodFrom').val('<%=kpiProcessDefinitionVb.getValidityStart()!=null?kpiProcessDefinitionVb.getValidityStart():""%>');
			$('#txtAppPeriodTo').val('<%=kpiProcessDefinitionVb.getValidityEnd()!=null?kpiProcessDefinitionVb.getValidityEnd():""%>');
			
		}
	  
});		 
</script>

<form  action="post" name="frmKpiFunctions" id="frmKpiFunctions">
<input type="hidden" id="popup" name="popup"/>
<input type="hidden" id="idPreviousActionType" name="previousActionType"/>
<input type="hidden" id="txtActionType" value="<%=actionType%>"/>
<input type="hidden" id="txtSeverity" value="<%=strSeverity%>"/>
<input type="hidden" name="csrfPreventionSalt" id="txtCsrfPreventionSalt" value="<c:out value='${csrfPreventionSalt}'/>"/>

<div id="tabs1" style="display:none;">
	<div id="kpi" class="x-hide-display">
	<table border="0"  id="tableID"  width="95%" cellpadding="0" cellspacing="1" style="padding-bottom: 10px">
	<tbody>
	<tr>
		<td nowrap><message:message code="country" />&nbsp;<span style="color:red;">*</span></td>
		 <td>
			<input type="text" style="width: 250px;text-transform: uppercase" autocomplete="off" size="25" 
			onblur="fnEnterOnlyAlpha(event, this);" onkeyup="return fnEnterOnlyAlpha(event,this);" onkeypress="return fnEnterOnlyAlpha(event,this);"
			maxlength="2" value="<%=vObjMain.getCountry()%>" id="txtCountry" name="country" class=" x-form-text x-form-field">
			<img src="resources/themes/images/nav_screen_23.png" id="imgCountry" class="magimg" onclick="fnCountryLeBook('txtCountry', 'txtLeBook', '', '<message:message code='countryLEBook' />')" />

		</td>
		<td nowrap><message:message code="leBook" />&nbsp;<span style="color:red;">*</span></td>
		 <td>
			<input type="text" style="width: 375px;text-transform: uppercase" autocomplete="off" size="25" 
			onkeypress="return blockNonNumbers(this, event, false, false);" onKeyUp="blockNonNumbers(this, event, false, false);"
			maxlength="2" value="<%=vObjMain.getLeBook()%>" id="txtLeBook" name="leBook" class=" x-form-text x-form-field">
			<img src="resources/themes/images/nav_screen_23.png" id="imgLeBook" class="magimg" onclick="fnCountryLeBook('txtCountry', 'txtLeBook', '', '<message:message code='countryLEBook' />')" />
		</td>
	</tr>
	
	<tr>
		<td nowrap id="tdID"><message:message code="versionId" />&nbsp;<span style="color:red;">*</span></td>
		 <td id="tdID">
			<input type="text" style="width: 250px;text-transform: uppercase" autocomplete="off" size="25"
			onblur="blockNonNumbers(this, event, false, false);fnClearVersionId();" 
			onkeypress="return blockNonNumbers(this, event, false, false);" onKeyUp="blockNonNumbers(this, event, false, false);"
			maxlength="10" value="<%=vObjMain.getVersionid()!=null?vObjMain.getVersionid():""%>" id="txtOldVersionId" name="versionid" class=" x-form-text x-form-field">
			<img src="resources/themes/images/nav_screen_23.png" id="imgCountry" class="magimg" onclick="fnVersionId(txtOldVersionId, txtVersionDesc, txtPeriodFrom, txtPeriodTo, txtCountry, txtLeBook,'KPI Version Id')" />
			<%if(vObjMain.getCopySuccessStatus() != null && vObjMain.getCopySuccessStatus().length() > 0 && !vObjMain.getCopySuccessStatus().equalsIgnoreCase("C")){%>
				<a onclick="fnErrorRecord()" style="padding-left:5px;color: red;text-decoration: underline;cursor: pointer;">Errors</a>
			<%}%>
		</td>
		<td nowrap id="tdID"><message:message code="description" /></td>             
		 <td id="tdID">
			<input type="text" style="width: 375px;" autocomplete="off" size="25" 
			maxlength="45" value="<%=vObjMain.getVersiondesc()%>" readonly="readonly" id="txtVersionDesc" name="versiondesc" class=" x-form-text x-form-field">
			
		</td>
	</tr>
	
	<tr>
		<td nowrap id="tdID"><message:message code="assesmentPeriodFrom" /></td>             
		 <td id="tdID">
			<input type="text" style="width: 250px;" autocomplete="off" size="25" 
			maxlength="45" value="<%=vObjMain.getFromPeriod()%>" readonly="readonly" id="txtPeriodFrom" name="fromPeriod" class=" x-form-text x-form-field">
		</td>
		<td nowrap id="tdID"><message:message code="To" /></td>
		 <td id="tdID">
			<input type="text" style="width: 375px;text-transform: uppercase" autocomplete="off" size="25" 
			maxlength="45" value="<%=vObjMain.getToPeriod()%>" readonly="readonly" id="txtPeriodTo" name="toPeriod" class=" x-form-text x-form-field">
		</td>
	</tr>
	
	<tr>
		<td nowrap id="tdID"><message:message code="newVersionId" />&nbsp;<span style="color:red;">*</span></td>
		 <td id="tdID">
			<input type="text" style="width: 250px;text-transform: uppercase" autocomplete="off" size="25" 
			onkeypress="return blockNonNumbers(this, event, false, false);" onKeyUp="blockNonNumbers(this, event, false, false);"
			onblur="blockNonNumbers(this, event, false, false);fnClearNewVersionId();"
			maxlength="10" value="<%=vObjMain.getCopyNewVersion()%>" id="txtNewVersionId" name="copyNewVersion" class=" x-form-text x-form-field">
			<img src="resources/themes/images/nav_screen_23.png" id="imgCountry" class="magimg" onclick="fnNewVersionId(txtNewVersionId, txtNewVersionDesc, txtNewPeriodFrom, txtNewPeriodTo, txtCountry, txtLeBook,'KPI Version Id');fnRevDrag();" />

		</td>
		<td nowrap id="tdID"><message:message code="description" /></td>             
		 <td id="tdID">
			<input type="text" style="width: 375px;" autocomplete="off" size="25" 
			maxlength="45" value="<%=vObjMain.getNewversiondesc()%>" readonly="readonly" id="txtNewVersionDesc" name="newversiondesc" class=" x-form-text x-form-field">
		</td>
	</tr>
	
	<tr>
		<td nowrap id="tdID"><message:message code="newAssesmentPeriodFrom" /></td>             
		 <td id="tdID">
			<input type="text" style="width: 250px;" autocomplete="off" size="25" 
			maxlength="45" value="<%=vObjMain.getNewfromPeriod()%>" readonly="readonly" id="txtNewPeriodFrom" name="newfromPeriod" class=" x-form-text x-form-field">
		</td>
		<td nowrap id="tdID"><message:message code="To" /></td>
		 <td id="tdID">
			<input type="text" style="width: 375px;text-transform: uppercase" autocomplete="off" size="25" 
			maxlength="45" value="<%=vObjMain.getNewToPeriod()%>" readonly="readonly" id="txtNewPeriodTo" name="newToPeriod" class=" x-form-text x-form-field">
		</td>
	</tr>
	
	<% 
			if(request.getAttribute("QueryResults") != null){
 				if(vObjMain.getStrTableList()!=null){
 			%>
	 		<table style="width:35% !important" border="0" cellspacing="0" cellpadding="0" id="tableID" align="center" class="disptable">
	           <thead>
	               <tr>
			        <th style="text-align: left" class="ui-state-default" nowrap><message:message code="siNo"/></th>
			        <th style="text-align: left" class="ui-state-default" nowrap><message:message code="tableName"/></th>
			        <th style="text-align: left" class="ui-state-default" nowrap><message:message code="status"/></th>
	              </tr>
	           </thead>
	        <% 			
				String [] s2 = vObjMain.getStrTableList().split("!"); 
				String v = "";
				    for( int i = 0; i < s2.length; i++){
        				v=s2 [i];
           				String[] k=v.split(";");
   					    for( int j = 0; j < 1; j++){
		    %>		
		 		<tr <%if(i%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>>
					<td id="tdID" style="font-weight:normal;color:#000;text-align:left;padding-left:4px" nowrap><%=i+1%></td>
					<td id="tdID" style="font-weight:normal;color:#000;text-align:left;padding-left:4px" nowrap><%=k[0]%></td>
					<td id="tdID" style="font-weight:normal;color:#000;text-align:left;padding-left:4px" nowrap><%=k[2]%> rows affected</td>
				</tr>
		    <% } %>
		    <% } %>
		      </table> 
		    <% } %> 
		    <% } %> 
</tbody>
</table>
</div>
<div id="approve" class="x-hide-display">
<table border="0"  id="tableID"  width="95%" cellpadding="0" cellspacing="1" style="padding-bottom: 10px">
	<tbody>
	<tr>
		<td nowrap><message:message code="country" />&nbsp;<span style="color:red;">*</span></td>
		 <td>
			<input type="text" style="width: 250px;text-transform: uppercase" autocomplete="off" size="25" 
			onblur="fnEnterOnlyAlpha(event, this);" onkeyup="return fnEnterOnlyAlpha(event,this);" onkeypress="return fnEnterOnlyAlpha(event,this);"
			maxlength="2" value="<%=vObjMain.getCountry()%>" id="txtAppCountry" name="countryApp" class=" x-form-text x-form-field">
			<img src="resources/themes/images/nav_screen_23.png" id="imgCountry" class="magimg" onclick="fnCountryLeBook('txtAppCountry', 'txtAppLeBook', '', '<message:message code='countryLEBook' />')" />

		</td>
		<td nowrap><message:message code="leBook" />&nbsp;<span style="color:red;">*</span></td>
		 <td>
			<input type="text" style="width: 375px;text-transform: uppercase" autocomplete="off" size="25" 
			onkeypress="return blockNonNumbers(this, event, false, false);" onKeyUp="blockNonNumbers(this, event, false, false);"
			maxlength="2" value="<%=vObjMain.getLeBook()%>" id="txtAppLeBook" name="leBookApp" class=" x-form-text x-form-field">
			<img src="resources/themes/images/nav_screen_23.png" id="imgLeBook" class="magimg" onclick="fnCountryLeBook('txtAppCountry', 'txtAppLeBook', '', '<message:message code='countryLEBook' />')" />
		</td>
	</tr>
	
	<tr>
		<td nowrap id="tdID"><message:message code="versionId" />&nbsp;<span style="color:red;">*</span></td>
		 <td id="tdID">
			<input type="text" style="width: 250px;text-transform: uppercase" autocomplete="off" size="25"
			onblur="blockNonNumbers(this, event, false, false);fnClearVersionIdApp();" 
			onkeypress="return blockNonNumbers(this, event, false, false);" onKeyUp="blockNonNumbers(this, event, false, false);"
			maxlength="10" value="<%=vObjMain.getVersionid()%>" id="txtAppVersionId" name="versionIdApp" class=" x-form-text x-form-field">
			<img src="resources/themes/images/nav_screen_23.png" id="imgCountry" class="magimg" onclick="fnAppVersionId(txtAppVersionId, txtAppVersionDesc, txtAppPeriodFrom, txtAppPeriodTo, txtAppCountry, txtAppLeBook,'KPI Version Id');fnRevDrag();" />
			<%if(vObjMain.getSuccessStatus() != null && vObjMain.getSuccessStatus().length() > 0 && !vObjMain.getSuccessStatus().equalsIgnoreCase("C")){%>
				<a onclick="fnErrorRecord()" style="padding-left:5px;color: red;text-decoration: underline;cursor: pointer;">Errors</a>
			<%}%>
		</td>
		<td nowrap id="tdID"><message:message code="description" /></td>             
		 <td id="tdID">
			<input type="text" style="width: 375px;" autocomplete="off" size="25" 
			maxlength="45" value="<%=vObjMain.getVersiondesc()%>" readonly="readonly" id="txtAppVersionDesc" name="versiondescApp" class=" x-form-text x-form-field">
			
		</td>
	</tr>
	
	<tr>
		<td nowrap id="tdID"><message:message code="assesmentPeriodFrom" /></td>             
		 <td id="tdID">
			<input type="text" style="width: 250px;" autocomplete="off" size="25" 
			maxlength="45" value="<%=vObjMain.getFromPeriod()%>" readonly="readonly" id="txtAppPeriodFrom" name="fromAppPeriod" class=" x-form-text x-form-field">
		</td>
		<td nowrap id="tdID"><message:message code="To" /></td>
		 <td id="tdID">
			<input type="text" style="width: 375px;text-transform: uppercase" autocomplete="off" size="25" 
			maxlength="45" value="<%=vObjMain.getToPeriod()%>" readonly="readonly" id="txtAppPeriodTo" name="toPeriodApp" class=" x-form-text x-form-field">
		</td>
	</tr>
	
	<tr>
		<td nowrap id="tdID"><message:message code="definitionId" />&nbsp;<span style="color:red;">*</span></td>
		 <td id="tdID">
			<input type="text" style="width: 250px;text-transform: uppercase" autocomplete="off" size="25" 
			onkeypress="return fnEnterAlphaNumber(event,this);" onKeyUp="return fnEnterAlphaNumber(event,this);"
			onblur="fnEnterAlphaNumber(event,this);"
			maxlength="10" value="<%=vObjMain.getKpiProcessDefId()!=null?vObjMain.getKpiProcessDefId():""%>" id="txtKpiProcessDefId" name="kpiProcessDefId" class=" x-form-text x-form-field">
			<img src="resources/themes/images/nav_screen_23.png" id="imgCountry" class="magimg" onclick="fnDefinitionId('KPI Process Definitions');fnRevDrag();" />

		</td>
	</tr>
	
	
</tbody>
</table>
<%if(actionType.equalsIgnoreCase("ApproveResults") && errorsApprove != null){%>
<table class="display1" id="gridtableID" style="width:98%;table-layout: fixed; overflow: hidden;margin-bottom:10px">
		 <colgroup>
	        <col width="30px">
	        <col width="50px">
	        <col width="50px">
	       <col width="65px">
	       <col width="180px">
	       <col width="250px">
   		 </colgroup>
   		 
            <thead>
                <tr>
				<th class="ui-state-default" nowrap>SI.No</th>
				<th class="ui-state-default" nowrap><message:message code="country" /></th>
				<th class="ui-state-default" nowrap><message:message code="leBook" /></th>
				<th class="ui-state-default" nowrap><message:message code="staffId" /></th>
		        <th class="ui-state-default" nowrap><message:message code="staffNameDesc" /></th>
		        <th class="ui-state-default" nowrap><message:message code="status" /></th>
		      
                </tr>
            </thead>
	        <tbody>
	        <%if (errorsApprove.size() > 1){
				for(Ctr=0; Ctr < errorsApprove.size(); Ctr++){
					
					/*if (intDisplaySize != 0){
						// If the total record is > display range, then remove the Last record from the array List
						if (Ctr == intDisplaySize){
							break;
						}
					}*/%>
<!-- 					All the Key to be Added Here -->
		<tr id='<%=Ctr %>n' <%if(Ctr%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>>
				<%kpiProcessDefinitionVb = (KPIProcessDefinitionVb) errorsApprove.get(Ctr);%>
		<td id="t">
			<a id="aID"><%=kpiProcessDefinitionVb.getSeqNo()%></a>
		</td>
		<td id="t">
			<a id="aID"><%=kpiProcessDefinitionVb.getCountry()%></a>
		</td>
		<td id="t">
			<a id="aID"><%=kpiProcessDefinitionVb.getLeBook()%></a>
		</td>
		<td id="t">
			<a id="aID"><%=kpiProcessDefinitionVb.getStaffId()%></a>
		</td>
		<td id="t">
			<a id="aID"><%=kpiProcessDefinitionVb.getStaffIdName()%></a>
		</td>		
		<td id="t">
			<a id="aID"><%=kpiProcessDefinitionVb.getErrorDescription()%></a>
		</td>
		<%}%>
		</tr>
		<%}else{
			Ctr = Ctr+2;
		%>
		<tr style="height: 22px !important">
			<td width="100%" colspan=6 align=center style="color:red;text-align:center;"><message:message code="sorryNoRecordsFound" /></td>
		</tr>
	<%}%>
	<%if(errorsApprove.size()<10){
	  //Ctr = Ctr+2;
	  for(; Ctr<=10; Ctr++){%>
	  	<tr <%if(Ctr%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>>
	  	<td id="ch">&nbsp;</td>
	    <td id="t">&nbsp;</td>
	    <td id="t">&nbsp;</td>
	    <td id="t">&nbsp;</td>
	    <td id="t">&nbsp;</td>
	    <td id="t">&nbsp;</td>
	   </tr>
	 <%}
	  } %>
	</tbody>
	</table>
	<%}%>
</div>
</div>





	<% if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length() > 0){
		if("F".equalsIgnoreCase(strSeverity)){%>
			<script>
			<%-- actionType = '<%=vObjMain.getPreviousActionType()%>'; --%>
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
				var limit = document.frmKpiFunctions.elements.length;
				for (i=0;i<limit;i++) {
					document.frmKpiFunctions.elements[i].disabled = true;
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


	
	/*  $('#table1').tableScroll({height:400});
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
	} */
	</script>
	
</form>
<style> 
   .centerheading {
        
   background-color:#CCC; 
   text-align: center;
   
    }    
    ul.x-tab-strip-top{
background-image:none !important;
background-color:#FFFFFF !important;
border-bottom:0px solid #8db2e3;
}


.x-tab-panel-header{
border:none !important;
}
.bgWhite{
	background:#fff;
	height:100%;
	overflow:auto;
	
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
	
	
<div id="lightcontent" class="white_overlaycontent" style="border:1px solid #DFE8F6 !important">
	<div class="wowwindow-controlbar">
		<div onclick="lightclose();" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
		<div id="show_hide" style="margin-top:5px;cursor:pointer;" class="x-tool x-tool-toggle "></div>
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