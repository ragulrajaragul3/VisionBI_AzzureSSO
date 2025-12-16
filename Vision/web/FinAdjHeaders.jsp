<%@page import="com.vision.vb.FinAdjDetailsVb"%>
<%@page import="com.vision.util.CommonUtils"%>
<%@page import="com.vision.vb.FinAdjPostingsVb"%>
<%@page import="org.apache.activemq.kaha.MapContainer"%>
<%@page import="javax.swing.text.Document"%>
<%@page import="com.vision.util.ValidationUtil"%>
<%@include file="taglib_includes.jsp" %>
<%@include file="MagnifierFunction.jsp"%>
<%@page import="com.vision.util.Constants"%>
<%@page import="java.util.Map"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@page import="com.vision.wb.FinAdjHeadersWb"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.vb.FinAdjHeadersVb"%>
<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.vb.CommonVb"%>
<%@include file="StringUtils.jsp"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<!-- <script src="js/jquery-ui.js"></script>
 --><%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<%	/* JSP Variables Initialisation */
  	String actionType = "Clear";
  	String strMakerName       = "";
  	String strResult = "";
  	String strSeverity = "S";
  	int Ctr =0;
  	ArrayList arrListMain  = null;
  	int intRecCount        = 0;
	Map map = null;	
  	String strVerifierName    = "";
	ExceptionCode exceptionCode = null;
	FinAdjHeadersVb finAdjHeadersVb = null;
	FinAdjDetailsVb finAdjDetailsVbTemp = null;
	NumSubTabVb vObjNumTab   = null;
	AlphaSubTabVb vObjAlphaTab = null;
	CommonVb commonVb = null;
	ArrayList<AlphaSubTabVb> finDlyAC = new ArrayList();
	ArrayList<AlphaSubTabVb> revFlagAC = new ArrayList();
	ArrayList<AlphaSubTabVb> overrideAC = new ArrayList();
	ArrayList days= null;
	ArrayList finAdjHeadersStatus= null;
	ArrayList finAdjSource= null;
	ArrayList finAdjReason = null;
	ArrayList finAdjDatatype= null;
	ArrayList<NumSubTabVb> finAdjHeadersStatus1 = null;
	ArrayList visionSbuArrayC= null;
	ArrayList accrualStatusArrayC= null;
	ArrayList sourceIdArrayC= null;
	ArrayList recordTypeArrayC= null;
	String yearmonth = null;
	String defaultCountry = null;
	String defaultLeBook = null;
	String openFinAdjPostings = "";
	ArrayList<FinAdjHeadersVb> statusReportAC = new ArrayList();
	int label1=0;
	int label2=0;
	int label3=0;
	int label4=0;
	int label5=0;
  	int pageSize = 20;
	HttpSession httpses = request.getSession();
	int queryPopupLength = -1;
	if(session.getAttribute("QueryPopupResult")!=null){
		String listResult =(String) session.getAttribute("QueryPopupResult");
		queryPopupLength = Integer.parseInt(listResult);
	}
	if("Clear".equalsIgnoreCase(actionType)){
		finAdjHeadersVb = new FinAdjHeadersVb();
	}
	if(httpses.getAttribute("pageLoadValues") != null){
		List list = (ArrayList)httpses.getAttribute("pageLoadValues");
		if (list != null && list.size()>0){
			finAdjHeadersStatus = (ArrayList) list.get(0);
			finAdjHeadersStatus1 = (ArrayList) list.get(0);
			finAdjSource = (ArrayList) list.get(1);
			finAdjReason = (ArrayList) list.get(2);
			finAdjDatatype = (ArrayList) list.get(3);
			visionSbuArrayC = (ArrayList) list.get(5);
			accrualStatusArrayC = (ArrayList) list.get(6);
			sourceIdArrayC = (ArrayList) list.get(7);
			recordTypeArrayC = (ArrayList) list.get(8);
			yearmonth  = (String) list.get(9);
			defaultCountry = (String) list.get(10);
			defaultLeBook = (String) list.get(11);
			
			finAdjHeadersVb.setYearMonth(yearmonth);
			if(commonVb == null ){
				commonVb = new CommonVb();
				commonVb.setVerificationRequired(true);
				commonVb.setStaticDelete(true);
			}
		}		
	}
	AlphaSubTabVb alphaSubTabVb = new AlphaSubTabVb();
	alphaSubTabVb.setDescription("Yes");
	alphaSubTabVb.setAlphaSubTab("Y");
	finDlyAC.add(alphaSubTabVb);
	revFlagAC.add(alphaSubTabVb);
	overrideAC.add(alphaSubTabVb);
	alphaSubTabVb = new AlphaSubTabVb();
	alphaSubTabVb.setDescription("No");
	alphaSubTabVb.setAlphaSubTab("N");
	finDlyAC.add(alphaSubTabVb);
	revFlagAC.add(alphaSubTabVb);
	overrideAC.add(alphaSubTabVb);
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
		arrListMain = (ArrayList)exceptionCode.getResponse();
		if(arrListMain != null){
			intRecCount = arrListMain.size();
		}
		finAdjHeadersVb = (FinAdjHeadersVb)exceptionCode.getOtherInfo();
		actionType = exceptionCode.getActionType();
	}
	if(request.getAttribute("UpdatePostingExceptionCode") != null){
		exceptionCode = (ExceptionCode)request.getAttribute("UpdatePostingExceptionCode");
		finAdjHeadersVb = (FinAdjHeadersVb)exceptionCode.getOtherInfo();
		actionType = exceptionCode.getActionType();
		openFinAdjPostings = (String)exceptionCode.getResponse(); 
		strResult = exceptionCode.getErrorMsg();
		

	}
	if(request.getAttribute("QueryResults") != null){
		List queryList = (ArrayList)request.getAttribute("QueryResults");
		actionType = (String)queryList.get(0);
		exceptionCode = (ExceptionCode)queryList.get(1);
		finAdjHeadersVb = (FinAdjHeadersVb)exceptionCode.getOtherInfo();
		finAdjDetailsVbTemp = (FinAdjDetailsVb)exceptionCode.getRequest();
		
		if(exceptionCode.getErrorCode()!=1){
			strSeverity = "F";
			strResult = exceptionCode.getErrorMsg();
		}
		
		intRecCount = (int)finAdjHeadersVb.getTotalRows();
	}
	String popup  ="";
	String strLastMove     = "";
	int intDisplaySize     = Constants.PAGE_DISPLAY_SIZE;
	int intPreviousCount   = 0;
	int intNextCount       = 0;
	long totalRows = 0;
	totalRows =finAdjHeadersVb.getTotalRows();
	int index =0;		
	index = (finAdjHeadersVb.getInternalStatus()==0 ? 1: finAdjHeadersVb.getInternalStatus());
	ResourceBundle rsb = CommonUtils.getResourceManger();
 	String displayMessage = (((index-1) * pageSize) +1)+"    "+ CommonUtils.getErrorMsg("to ",rsb) +"    "+ ((index * pageSize) > finAdjHeadersVb.getTotalRows() ? finAdjHeadersVb.getTotalRows() : (index * pageSize)) +"    "+ CommonUtils.getErrorMsg("of ",rsb) +"    "+ finAdjHeadersVb.getTotalRows();
	%>
<script type="text/javascript" src="js/jquery.dataTables.js"></script>

<script type="text/javascript">
$(function() {
	$('#txtFinDlyEndDate').datepick();
});
var finAdjUpdatePostings = '<%=openFinAdjPostings%>'
var dbStatus = '<%=finAdjHeadersVb.getDbStatus()%>';
status = <%=finAdjHeadersVb.getFinAdjHeadersStatus()%>;
<%if(finAdjHeadersVb.getAdjSource() != ""){%>
 adjSource = "<%=finAdjHeadersVb.getAdjSource()%>";
<%}else{%>
 adjSource = "-1";
<%}%>
var  a = <%=finAdjHeadersVb.getAuthorizeDetailCount()%>;
var b = <%=finAdjHeadersVb.getUnAuthorizeDetailCount()%>;
var c = a + b;
oldStatus = c;
unAuthDetCount = <%=finAdjHeadersVb.getUnAuthorizeDetailCount()%>;
PendingDetailCount = <%=finAdjHeadersVb.getUnAuthorizationPOCount()%>;
<%if(finAdjDetailsVbTemp!=null){%>
count = <%=finAdjDetailsVbTemp.getPostingsCount()%>;
<%}%>
revEnable = false;
screenVerificationReqd = '<%=finAdjHeadersVb.isVerificationRequired()%>';
actionType = '<%=actionType%>';
actionSeverity = 'S';
isDataCorrectionScreenProfile=true;
recordMaker = '<%=finAdjHeadersVb.getMaker()%>';
recordIndicator = '<%=finAdjHeadersVb.getRecordIndicator()%>';
actionSeverity = '<%=strSeverity%>';
function fnUpdateRestrication(){
	if(updateRestriction == "Y"){
		if(stringHasValue(updateRestCountry)){
			document.frmFinAdjHeaders.txtCountry.value = updateRestCountry;
			document.frmFinAdjHeaders.txtCountry.disabled = true;
			$("#imgCountry").css('cursor','default');
		}
		if(stringHasValue(updateRestLeBook)){
			document.frmFinAdjHeaders.txtLeBook.value = updateRestLeBook;
			document.frmFinAdjHeaders.txtLeBook.disabled = true;
			$("#imgLeBook").css('cursor','default');
		}
	}
}
function disableKeyFields(disableValue){
	document.frmFinAdjHeaders.txtCountry.disabled = disableValue;
	document.frmFinAdjHeaders.txtLeBook.disabled = disableValue;
	document.frmFinAdjHeaders.lstAdjSource.disabled = disableValue;
	document.frmFinAdjHeaders.txtAdjReference.disabled = disableValue;
	document.frmFinAdjHeaders.txtYearMonth.disabled = disableValue;
	document.frmFinAdjHeaders.lstStatus.disabled = disableValue;
	if(disableValue == true){
		$("#imgCountry").removeAttr('onclick');
		$("#imgCountry").css('cursor','default');
		$("#imgLeBook").removeAttr('onclick');
		$("#imgLeBook").css('cursor','default');
	}
	if(disableValue == false){
		$("#imgCountry").css('cursor','pointer');
		$("#imgCountry").attr( "onclick", "fnCountryLeBook('txtCountry', 'txtLeBook', '', '<message:message code='countryLEBook' />')");
		$("#imgLeBook").css('cursor','pointer');
		$("#imgLeBook").attr( "onclick", "fnCountryLeBook('txtCountry', 'txtLeBook', '', '<message:message code='countryLEBook' />')");
	}
}


function fnValidate(){
	if(fnValidYearMonth() == false){
		return false;
	}
	/* $('#txtCountry').val($('#txtCountry').val().toUpperCase()); */
	$('#txtAdjReference').val($('#txtAdjReference').val().toUpperCase());
	//Validation for the field [txtCountry]
	if(!stringHasValue(document.getElementById('txtCountry').value)){
		showAlert("<message:message code='country' javaScriptEscape='true' />", "<message:message code='alertPleaseEnterValueForCountry' javaScriptEscape='true' />", "error", 'txtCountry');
		return false;
	}
	//Validation for the field [txtLeBook]
	if(!stringHasValue(document.getElementById('txtLeBook').value)){
		showAlert("<message:message code='leBook' javaScriptEscape='true' />", "<message:message code='alertPleaseEnterValueForLEBook' javaScriptEscape='true' />", "error", 'txtLeBook');
		return false;
	}

	//Validation for the field [lstAdjSource] == -1
	if(document.getElementById('lstAdjSource').value=="-1"){
		showAlert("<message:message code='adjustmentSource' javaScriptEscape='true' />", "<message:message code='alertAdjustmentSource' javaScriptEscape='true' />", "error", 'lstAdjSource');
		return false;
	}
	//Validation for the field [lstAdjSource]  == DC
	if(document.getElementById('lstAdjSource').value != "DC"){
		showAlert("<message:message code='adjustmentSource' javaScriptEscape='true' />", "<message:message code='alertSelectedAdjustmentSourceNotValid' javaScriptEscape='true' />", "error", 'lstAdjSource');
		return false;
	}
	//Validation for the field [txtAdjReference]
	if(!stringHasValue(document.getElementById('txtAdjReference').value)){
		showAlert("<message:message code='adjustmentReference' javaScriptEscape='true' />", "<message:message code='alertAdjustmentReference' javaScriptEscape='true' />", "error", 'txtAdjReference');
		return false;
	} 
	
	//Validation for the field [lstReason]
	if (document.getElementById('lstFaReasonCode').value == -1){
		showAlert("<message:message code='reason' javaScriptEscape='true' />", "<message:message code='alertReasonCode' javaScriptEscape='true' />", "error", 'lstFaReasonCode');
		return false;
	}	 
	
	//Validation for the field [txtSupplement]
	if(!stringHasValue(document.getElementById('txtSupplement').value)){
		showAlert("<message:message code='supplement' javaScriptEscape='true' />", "<message:message code='alertSupplement' javaScriptEscape='true' />", "error", 'txtSupplement');
		return false;
	}

	//Validation for the field [txtOriginatingOuc] 
	if(!stringHasValue(document.getElementById('txtOriginatingOuc').value)){
		showAlert("<message:message code='originalOUC' javaScriptEscape='true' />", "<message:message code='alertOriginatingOUC' javaScriptEscape='true' />", "error", 'txtOriginatingOuc');
		return false;
	}
	//Validation for the field [lstDataType]
	if (document.getElementById('lstDataType').value == -1){
		showAlert("<message:message code='dataType' javaScriptEscape='true' />", "<message:message code='alertDataType' javaScriptEscape='true' />", "error", 'lstDataType');
		return false;
	}

	if (document.getElementById('lstFinancialsDaily').value == "Y"){

		var currentYearMonth = document.getElementById('currentYearMonth').value;
		var intScreenYearMonth = document.getElementById('txtYearMonth').value;
		
		if (parseInt(intScreenYearMonth) > parseInt(currentYearMonth)){
			showAlert("<message:message code='finDailyEndDate' javaScriptEscape='true' />", "<message:message code='alertFutureMonths' javaScriptEscape='true' />", "error", 'lstFinancialsDaily');
			return false;
		}
		if (document.getElementById('txtFinDlyEndDate').value == ""){
			showAlert("<message:message code='finDailyEndDate' javaScriptEscape='true' />", "<message:message code='alertFinDailyEndDateIsRequired' javaScriptEscape='true' />", "error", 'txtFinDlyEndDate');
			return false;
		}
	}
	if(document.getElementById('lstFinancialsDaily').value == -1 ){
		document.getElementById('lstFinancialsDaily').value == "N"
	}
	
	if(document.getElementById('lstReversalFlag').value == -1){
		document.getElementById('lstReversalFlag').value == "N"
	} 
	return true;
} 
function validate(){
	for(i=0;i< $('#htxtoffset').val();i++){
		$('#lstoverrideImbalance'+i).removeAttr('disabled');
	}
	if(fnValidate()){
		fnSubmitForm("validateFinAdjHeaders.html","frmFinAdjHeaders");
	}
}
function fnApproveAuth(){
	if(fnValidate()){
	var i = 0;
	for(i=0;i< $('#htxtoffset').val();i++){
		if($('#txtFinAdjDetailsStatus'+i).val() == 30){
			if($('#txtBatchTotalAmount'+i).val() != 0 && $('#lstoverrideImbalance'+i).val() == 'N'){
				showAlert("<message:message code='overrideImbal' javaScriptEscape='true' />", "<message:message code='alertBatchTotalAmountIsNotZeroOverrideImbalanceShouldBeYesForThePendingAdjustment' javaScriptEscape='true' />", "error", 'lstoverrideImbalance'+i);
				return false;
			}
		}
	}
	fnSubmitForm("approveFinAdjHeaders.html","frmFinAdjHeaders");
	}
}
function fnValidYearMonth(){

	var txtYearMonth = document.getElementById('txtYearMonth').value;
	var l = txtYearMonth.length;

	if(txtYearMonth.length != 6){
		showAlert("<message:message code='yearMonth' javaScriptEscape='true' />", "<message:message code='alertValidYearMonth' javaScriptEscape='true' />", "error", 'txtYearMonth');
		return false;
	}

	var strSDate = txtYearMonth;
	var strSYear = strSDate.substring(0,4);
	var strSMonth = strSDate.substring(4,6);

	if(parseInt(strSYear) < 1900 || parseInt(strSYear) > 2100){
		showAlert("<message:message code='yearMonth' javaScriptEscape='true' />", "<message:message code='alertRange' javaScriptEscape='true' />", "error", 'txtYearMonth');
		return false;
	}
	if(parseInt(strSMonth) == 0){strSMonth = strSMonth.substring(1,2);}
	if(parseInt(strSMonth) < 1 || parseInt(strSMonth) > 12){
		showAlert("<message:message code='yearMonth' javaScriptEscape='true' />", "<message:message code='alertMonth' javaScriptEscape='true' />", "error", 'txtYearMonth');
		return false;
	}  
	return true;
}


function fnClear(){
	$("#txtCsrfPreventionSalt").prop("disabled",false);
	fnSubmitForm("clearfinAdjHeaders.html","frmFinAdjHeaders");
}
function fnClearOUC(){
	if(!stringHasValue(document.getElementById('txtOriginatingOuc').value) && stringHasValue($('#txtOriginatingOucDesc').val())){
		$('#txtOriginatingOucDesc').val("");	
	}
}

function fnAdd(){
	if(!fnValidate()){
		return;
	} //End fnValidate
	
		var currentYearMonth = document.getElementById('currentYearMonth').value;
		var intScreenYearMonth = document.getElementById('txtYearMonth').value;
		if (parseInt(intScreenYearMonth) != parseInt(currentYearMonth)){
			showAlert("<message:message code='yearMonth' javaScriptEscape='true' />", "<message:message code='alertAdjustmentsallowedForCurrentYearMonth' javaScriptEscape='true' />", "error", 'txtYearMonth');
			return false;
		}	
		fnSubmitForm("addFinAdjHeaders.html","frmFinAdjHeaders");
	}

function fnModify(){
	if(!fnValidate()){
			return;
	}
	var authcount = document.getElementById('authorizeDetailCount').value;
	var Ctr = <%= finAdjHeadersVb.getFinAdjDetailsList().size() %>
	var lstStatus = document.getElementById("lstStatus").value;
	var dbDataType = document.getElementById("dbDataType").value;
	var lstDataType = document.getElementById("lstDataType").value;
	var dbDataType = document.getElementById("lstReversalFlag").value;
	var lstDataType = document.getElementById("lstDataType").value;

	 for( i=0;i < Ctr; i++){
		if(document.getElementById("chk"+i).checked){
			showAlert("<message:message code='delete' javaScriptEscape='true' />", "<message:message code='alertAllowedToSelectCheckboxOnlyForDeletingTheRecord' javaScriptEscape='true' />", "error", '');
			return;
		}
	 } 
	if (authcount != 0 && ((document.getElementById("dbDataType").value  == "RE" && document.getElementById("lstDataType").value != "RE") ||
		(document.getElementById("dbDataType").value != "RE" && document.getElementById("lstDataType").value == "RE"))){
			showAlert("<message:message code='delete' javaScriptEscape='true' />", "<message:message code='alertAuthorisedDetailRecordExist' javaScriptEscape='true' />", "error", 'lstDataType');
			return;
		}	 
			 
		if (authcount != 0 && document.getElementById("lstReversalFlag").value != document.getElementById("dbReversalFlag").value ){
			showAlert("<message:message code='delete' javaScriptEscape='true' />", "<message:message code='alertAuthorisedDetailRecordExistCannotChangeReversalFlag' javaScriptEscape='true' />", "error", 'lstReversalFlag');
			return;
		}  
		fnSubmitForm("modifyFinAdjHeaders.html","frmFinAdjHeaders");
} 
 
function fnDelete(){
	if(!fnValidate()){
		return;
	} //End fnValidate

	var delcount = 0;
	var authcount = document.getElementById('authorizeDetailCount').value;
	var postcount = 0;
	var isDetailSelected = false;

	var Ctr = <%= finAdjHeadersVb.getFinAdjDetailsList().size() %>

	for( i=0;i < Ctr; i++){
		if(document.getElementById("chk"+i).checked){
			if(document.getElementById("lstStatus").value == 40){
				showAlert("<message:message code='delete' javaScriptEscape='true' />", "<message:message code='alertCanNotDeleteHeaderHavingAuthorisedDetailRecords' javaScriptEscape='true' />", "error", '');
				return;
			}
			isDetailSelected = true;
			delcount = parseInt(delcount) + 1;
			postcount = document.getElementById("txtPostingCount"+<%=Ctr%>).value;
		}
	}

 	var unAuthCount= document.getElementById('unAuthorizeDetailCount').value;
 	if (delcount == 0 && authcount != 0 && unAuthCount != 0){
 		showAlert("<message:message code='delete' javaScriptEscape='true' />", "<message:message code='alertPleaseSelectTheDetailRecordToDelete' javaScriptEscape='true' />", "error", '');
		return;
	}
	if (delcount == 0 && authcount != 0){
		showAlert("<message:message code='delete' javaScriptEscape='true' />", "<message:message code='alertCanNotDeleteHeaderHavingAuthorisedDetailRecords' javaScriptEscape='true' />", "error", '');
		return;
	}
	
	if (unAuthCount == 0){
		$.msgBox({
		    title:"<message:message code='confirm' javaScriptEscape='true' />",
		    content:"<message:message code='alertHeaderDeleteYes' javaScriptEscape='true' /> ",
		    type: "confirm",
		    buttons: [{ value: "<message:message code='yes' javaScriptEscape='true' />" }, { value: "<message:message code='no' javaScriptEscape='true' />" }],
		    success: function (result) {
		        if (result == "<message:message code='yes' javaScriptEscape='true' />") {
		    		fnSubmitForm("deleteFinAdjHeaders.html","frmFinAdjHeaders");
		        }
		    }
		});
		return;
	} 

	if (delcount != 0 && isDetailSelected == true){
		if ( postcount != 0 ){
			$.msgBox({
			    title:"<message:message code='confirm' javaScriptEscape='true' />",
			    content:"<message:message code='alertDetailAndCorrespondingPostingWillBeDeletedPermanently' javaScriptEscape='true' /> ",
			    type: "confirm",
			    buttons: [{ value: "<message:message code='yes' javaScriptEscape='true' />" }, { value: "<message:message code='no' javaScriptEscape='true' />" }],
			    success: function (result) {
			        if (result == "<message:message code='yes' javaScriptEscape='true' />") {
			    		fnSubmitForm("deleteDetailPostingRecord.html","frmFinAdjHeaders");
			        }
			    }
			});
			return;
		}else{
			$.msgBox({
			    title:"<message:message code='confirm' javaScriptEscape='true' />",
			    content:"<message:message code='alertDetailRecordsWillBeDeletedPermanently' javaScriptEscape='true' /> ",
			    type: "confirm",
			    buttons: [{ value: "<message:message code='yes' javaScriptEscape='true' />" }, { value: "<message:message code='no' javaScriptEscape='true' />" }],
			    success: function (result) {
			        if (result == "<message:message code='yes' javaScriptEscape='true' />") {
			    		fnSubmitForm("deleteDetailPostingRecord.html","frmFinAdjHeaders");
			        }
			    }
			});
			return;
		}
	}

	if (authcount == 0 && unAuthCount != 0 && isDetailSelected == false){
		if ( postcount != 0 ){
			$.msgBox({
			    title:"<message:message code='confirm' javaScriptEscape='true' />",
			    content:"<message:message code='alertHeaderDetailAndCorrespondingPostingRecordsWillBeDeletedPermanently' javaScriptEscape='true' /> ",
			    type: "confirm",
			    buttons: [{ value: "<message:message code='yes' javaScriptEscape='true' />" }, { value: "<message:message code='no' javaScriptEscape='true' />" }],
			    success: function (result) {
			        if (result == "<message:message code='yes' javaScriptEscape='true' />") {
			    		fnSubmitForm("deleteHeaderDetailPostingRecord.html","frmFinAdjHeaders");
			        }
			    }
			});
			return;
		}else{
			$.msgBox({
			    title:"<message:message code='confirm' javaScriptEscape='true' />",
			    content:"<message:message code='alertHeaderAndDetailRecordsWillBeDeletedPermanently' javaScriptEscape='true' /> ",
			    type: "confirm",
			    buttons: [{ value: "<message:message code='yes' javaScriptEscape='true' />" }, { value: "<message:message code='no' javaScriptEscape='true' />" }],
			    success: function (result) {
			        if (result == "<message:message code='yes' javaScriptEscape='true' />") {
			    		fnSubmitForm("deleteHeaderDetailPostingRecord.html","frmFinAdjHeaders");
			        }
			    }
			});
			return;
		}
	}
} 

var ajx_req1;
function fnQuery(){
	$("#txtCsrfPreventionSalt").prop("disabled",false);
	/* $('#txtCountry').val($('#txtCountry').val().toUpperCase()); */
	$('#txtAdjReference').val($('#txtAdjReference').val().toUpperCase());
	document.getElementById('lightcontentreview').style.display='none';
	document.getElementById('fadecontentreview').style.display='none';
	<%if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length()>0){%>
		sessionStorage.removeItem("popup");
		disableKeyFields(false);
		fnSubmitForm("queryfinAdjHeaders.html","frmFinAdjHeaders");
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
		queryString = $("#frmFinAdjHeaders").serialize();
		document.getElementById('lightcontent').style.display='block';
		document.getElementById('fadecontent').style.display='block';		
	    if(ajx_req1){
		  	ajx_req1.abort();
	   	}
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'queryPopupfinAdjHeaders.html?'+queryString,
		 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		 	  beforeSend: function (){
		 	  		document.getElementById('lightcontent').style.display='none';
					document.getElementById('fadecontent').style.display='none';	
         		 showProgressBar();
      	  		}, complete: function (){
		          	hideProgressBar();
		        	document.getElementById('lightcontent').style.display='block';
					document.getElementById('fadecontent').style.display='block';		
     	  		},
		 	  success: function(output) {
			 	 if(output!="" && output!="0"){
			 		sessionStorage.setItem("popup",output);
				 	 $('#lightcontent').html(output);
			      }else{
			 		  $('#lightcontent').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/></p>');
			      }
	 			}
		  });
}
function fnSubmitVT(){
	sessionStorage.removeItem("popup");
	var output=document.getElementById('lightcontent').innerHTML;
	sessionStorage.setItem("popup",output);
	disableKeyFields(false);
	fnSubmitForm("queryfinAdjHeaders.html","frmFinAdjHeaders");
}
//Fin Adj Header View Pop Up
function fnView(adjId,detStatus){
		var queryString='';
		queryString = $("#frmFinAdjHeaders").serialize();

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
	    var country = document.getElementById('txtCountry').value;
		var leBook = document.getElementById('txtLeBook').value;
		var supplement = document.getElementById('txtSupplement').value;
		var adjReference = document.getElementById('txtAdjReference').value;
		var adjSource = document.getElementById('lstAdjSource').value;
		var yearMonth = document.getElementById('txtYearMonth').value;
		var adjId = adjId;
		var queryString='';
		queryString=queryString+'country='+country;
		queryString=queryString+'&leBook='+leBook;
		queryString=queryString+'&yearMonth='+yearMonth;
		queryString=queryString+'&adjReference='+adjReference;
		queryString=queryString+'&adjSource='+adjSource;
		queryString=queryString+'&adjId='+adjId;
		queryString=queryString+'&supplement='+supplement;
		queryString=queryString+'&finAdjDetailsStatus='+detStatus;
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ 
		      url: 'queryViewfinAdjHeaders.html?',
		 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		 	  data : queryString,
		 	  beforeSend: function (){
         		 showProgressBar();
         		document.getElementById('lightcontentSelection').style.display='none';
        		document.getElementById('fadecontentSelection').style.display='none';
      	  	  }, complete: function (){
		          	hideProgressBar();
		        	document.getElementById('lightcontentSelection').style.display='block';
					document.getElementById('fadecontentSelection').style.display='block';
				    $('body').append('<div id="commonOverlay"></div>');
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
     	  	  },
		 	 success: function(output) {
			 	 if(output!="" && output!="0"){
			 		$('#lightcontentSelection').html(output);
				 }else{
			 		$('#lightcontentSelection').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/></p>');
			      }
	 			}
		  });
}
function fnUpdatePosting(){
	if(fnValidYearMonth() == false){
		return false;
	}
	/* $('#txtCountry').val($('#txtCountry').val().toUpperCase()); */
	$('#txtAdjReference').val($('#txtAdjReference').val().toUpperCase());
	//Validation for the field [txtCountry]
	if(!stringHasValue(document.getElementById('txtCountry').value)){
		showAlert("<message:message code='country' javaScriptEscape='true' />", "<message:message code='alertPleaseEnterValueForCountry' javaScriptEscape='true' />", "error", 'txtCountry');
		return false;
	}
	//Validation for the field [txtLeBook]
	if(!stringHasValue(document.getElementById('txtLeBook').value)){
		showAlert("<message:message code='leBook' javaScriptEscape='true' />", "<message:message code='alertPleaseEnterValueForLEBook' javaScriptEscape='true' />", "error", 'txtLeBook');
		return false;
	}

	//Validation for the field [lstAdjSource] == -1
	if(document.getElementById('lstAdjSource').value=="-1"){
		showAlert("<message:message code='adjustmentSource' javaScriptEscape='true' />", "<message:message code='alertAdjustmentSource' javaScriptEscape='true' />", "error", 'lstAdjSource');
		return false;
	}
	//Validation for the field [lstAdjSource]  == DC
	if(document.getElementById('lstAdjSource').value != "DC"){
		showAlert("<message:message code='adjustmentSource' javaScriptEscape='true' />", "<message:message code='alertSelectedAdjustmentSourceNotValid' javaScriptEscape='true' />", "error", 'lstAdjSource');
		return false;
	}
	//Validation for the field [txtAdjReference]
	if(!stringHasValue(document.getElementById('txtAdjReference').value)){
		showAlert("<message:message code='adjustmentReference' javaScriptEscape='true' />", "<message:message code='alertAdjustmentReference' javaScriptEscape='true' />", "error", 'txtAdjReference');
		return false;
	} 
	
	//Validation for the field [lstReason]
	if (document.getElementById('lstFaReasonCode').value == -1){
		showAlert("<message:message code='reason' javaScriptEscape='true' />", "<message:message code='alertReasonCode' javaScriptEscape='true' />", "error", 'lstFaReasonCode');
		return false;
	}	 
	
	//Validation for the field [txtSupplement]
	if(!stringHasValue(document.getElementById('txtSupplement').value)){
		showAlert("<message:message code='supplement' javaScriptEscape='true' />", "<message:message code='alertSupplement' javaScriptEscape='true' />", "error", 'txtSupplement');
		return false;
	}

	//Validation for the field [txtOriginatingOuc] 
	if(!stringHasValue(document.getElementById('txtOriginatingOuc').value)){
		showAlert("<message:message code='originalOUC' javaScriptEscape='true' />", "<message:message code='alertOriginatingOUC' javaScriptEscape='true' />", "error", 'txtOriginatingOuc');
		return false;
	}
	//Validation for the field [lstDataType]
	if (document.getElementById('lstDataType').value == -1){
		showAlert("<message:message code='dataType' javaScriptEscape='true' />", "<message:message code='alertDataType' javaScriptEscape='true' />", "error", 'lstDataType');
		return false;
	}

	if (document.getElementById('lstFinancialsDaily').value == "Y"){

		var currentYearMonth = document.getElementById('currentYearMonth').value;
		var intScreenYearMonth = document.getElementById('txtYearMonth').value;
		
		if (parseInt(intScreenYearMonth) > parseInt(currentYearMonth)){
			showAlert("<message:message code='finDailyEndDate' javaScriptEscape='true' />", "<message:message code='alertFutureMonths' javaScriptEscape='true' />", "error", 'lstFinancialsDaily');
			return false;
		}
		if (document.getElementById('txtFinDlyEndDate').value == ""){
			showAlert("<message:message code='finDailyEndDate' javaScriptEscape='true' />", "<message:message code='alertFinDailyEndDateIsRequired' javaScriptEscape='true' />", "error", 'txtFinDlyEndDate');
			return false;
		}
	}
	if(document.getElementById('lstFinancialsDaily').value == -1 ){
		document.getElementById('lstFinancialsDaily').value == "N"
		$('#lstFinancialsDaily').trigger("liszt:updated");
	}
	
	if(document.getElementById('lstReversalFlag').value == -1){
		document.getElementById('lstReversalFlag').value == "N"
		$('#lstReversalFlag').trigger("liszt:updated");
	}
	disableKeyFields(false);
 	var queryString = ''; 
 	queryString = $("#frmFinAdjHeaders").serialize();
    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'isUpdatePostingHeaders.html?',
	 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	 	  data:queryString,
	 	  beforeSend: function (){
	 	  		document.getElementById('dialog2').style.display='none';
     		    showProgressBar();
  	       },complete: function (){
	          	 hideProgressBar();
	        	/* document.getElementById('dialog2').style.display='block';*/
 	       },success: function(output) {
		 	 var el = document.createElement( 'div' );
	    	 el.innerHTML = output;
	    	 var post = $(el).find('input#testPosting').attr('class');
			    if(post=="Add Posting"){
			    	fnOpenPostings();
			    }else{
			    	disableKeyFields(true);
			    	$.msgBox({
						title:"<message:message code='error' javaScriptEscape='true' />",
					    content:post,
					    type:"error"
					});
		      }
 			}
	  });
}
function fnOpenPostings(){
	var queryString='';
	queryString = $("#frmFinAdjHeaders").serialize();
    if(ajx_req1){
	  	ajx_req1.abort();
   	}
	var country = document.getElementById('txtCountry').value;
	var leBook = document.getElementById('txtLeBook').value;
	var supplement = document.getElementById('txtSupplement').value;
	var adjReference = document.getElementById('txtAdjReference').value;
	var adjSource = document.getElementById('lstAdjSource').value;
	var yearMonth = document.getElementById('txtYearMonth').value;
	var adjId = "";
	if(document.getElementById('txtFinAdjDetails')){
		var count = document.getElementById('txtFinAdjDetails').value;
		for(var indx= 0; indx < count; indx++){
			if(document.getElementById('txtFinAdjDetailsStatus'+indx).value!=40){
				adjId = document.getElementById('txtFinAdjId'+indx).value;
				break;
			}
		}
	}
	var queryString='';
	queryString=queryString+'country='+country;
	queryString=queryString+'&leBook='+leBook;
	queryString=queryString+'&yearMonth='+yearMonth;
	queryString=queryString+'&adjReference='+adjReference;
	queryString=queryString+'&adjSource='+adjSource;
	queryString=queryString+'&adjId='+adjId;
	queryString=queryString+'&supplement='+supplement;
	document.getElementById('dialog2').style.display='block';
	//document.getElementById('fadecontentdialog1').style.display='block';		
	 if(ajx_req1){
		  	ajx_req1.abort();
	 }
    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'openFinAdjPostings.html',
	 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	 	  data:queryString,
	 	  beforeSend: function (){
	 	  		document.getElementById('dialog2').style.display='none';
  				showProgressBar();
	  	  }, complete: function (){
	        	document.getElementById('dialog2').style.display='block';
	        	if(!document.getElementById('commonOverlay'))
	        		$('body').append('<div id="commonOverlay"></div>');
	        	hideProgressBar();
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
	      },
	 	  success: function(output) {
		 	 if(output!="" && output!="0"){
			 	 $('#dialog2').html(output);
		      }else{
		 		  $('#dialog2').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/></p>');
			 }
	 	  }
	 	 }); 
}
function fnShowErrors(){
	var queryString='';
	var country = document.getElementById('txtCountry').value;
	var leBook = document.getElementById('txtLeBook').value;
	var adjReference = document.getElementById('txtAdjReference').value;
	var adjSource = document.getElementById('lstAdjSource').value;
	var yearMonth = document.getElementById('txtYearMonth').value;
	
	queryString=queryString+'country='+country;
	queryString=queryString+'&leBook='+leBook;
	queryString=queryString+'&yearMonth='+yearMonth;
	queryString=queryString+'&adjReference='+adjReference;
	queryString=queryString+'&adjSource='+adjSource;
	document.getElementById('lightcontentreview').style.display='none';
 	document.getElementById('fadecontentreview').style.display='none';
	
	document.getElementById('lightcontent').style.display='none';
 	document.getElementById('fadecontent').style.display='none';
 		
     if(ajx_req1){
 	  	ajx_req1.abort();
    	}
	 showProgressBar();
 	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'finAdjHeaderValidationErrors.html?'+queryString,
 		 	 type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
 		 	 beforeSend: function (){
 	 	  		document.getElementById('lightcontentSelection').style.display='none';
 				document.getElementById('fadecontentSelection').style.display='none';	
      			showProgressBar();
   	  	     },complete: function (){
 	          	hideProgressBar();
 	        	document.getElementById('lightcontentSelection').style.display='block';
 				document.getElementById('fadecontentSelection').style.display='block';
 				$('#lightcontentSelection').css('width','47%');
				 $('#lightcontentSelection').css('left','24%');		
  		     },
 		 	  success: function(output) {
 			 	 if(output!="" && output!="0"){
 			 	 	hideProgressBar();
 				 	 $('#lightcontentSelection').html(output);
 			      }else{
 			 		 $('#lightcontentSelection').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/></p>');
 			      }
 	 			}
 		  });
}
function fnShowValidationErrors(){
	var queryString='';
	var country = document.getElementById('txtCountry').value;
	var leBook = document.getElementById('txtLeBook').value;
	var adjReference = document.getElementById('txtAdjReference').value;
	var adjSource = document.getElementById('lstAdjSource').value;
	var yearMonth = document.getElementById('txtYearMonth').value;
	
	queryString=queryString+'country='+country;
	queryString=queryString+'&leBook='+leBook;
	queryString=queryString+'&yearMonth='+yearMonth;
	queryString=queryString+'&adjReference='+adjReference;
	queryString=queryString+'&adjSource='+adjSource;
	document.getElementById('lightcontentreview').style.display='none';
 	document.getElementById('fadecontentreview').style.display='none';
	
	document.getElementById('lightcontent').style.display='none';
 	document.getElementById('fadecontent').style.display='none';
 	
     if(ajx_req1){
 	  	ajx_req1.abort();
    	}
 	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'finAdjErrors.html?'+queryString,
 		 	 type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
 		 	 beforeSend: function (){
  	 	  		document.getElementById('lightcontentSelection').style.display='none';
  				document.getElementById('fadecontentSelection').style.display='none';	
       			showProgressBar();
    	  	 },complete: function (){
  	          	hideProgressBar();
  	        	document.getElementById('lightcontentSelection').style.display='block';
  				document.getElementById('fadecontentSelection').style.display='block';
  				$('#lightcontentSelection').css('left','24%');
		        $('#lightcontentSelection').css('width','47%');		
   		     },
 		 	  success: function(output) {
 			 	 if(output!="" && output!="0"){
 				 	 $('#lightcontentSelection').html(output);
 			      }else{
 			 		 $('#lightcontentSelection').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/></p>');
 			      }
 	 			}
 		  });
}

function lightDailogPopClose(){
	document.getElementById('dialog1Pop').style.display='none';
	document.getElementById('lightcontentSelection').style.display='none';
}
function lightDailogClose(){
	document.getElementById('dialog2').style.display='none';
}
function fnDeleteEachselectall(highid){
   	 $("table#gridtableID > tbody > tr#"+highid+"").css('background-color','#32b3e5');
	 $("table#gridtableID > tbody > tr").removeAttr('style');

    $('table#gridtableID > tbody > tr td#ch input[type="checkbox"]:checked').each(function() {
		var highid=$(this).closest('tr').attr('id');
	   	$("table#gridtableID > tbody > tr#"+highid+"").css('background-color','#32b3e5');
 });
}	

</script>

<form  action="post" name="frmFinAdjHeaders" id="frmFinAdjHeaders">
<input type="hidden" id="popup" name="popup"/>
<input type="hidden" id="idPreviousActionType" name="previousActionType"/>
<input type="hidden" id="currentYearMonth" name="currentYearMonth" value="<%=finAdjHeadersVb.getYearMonth()%>" />
<input type="hidden" id="authorizeDetailCount" name="authorizeDetailCount" value="<%=finAdjHeadersVb.getAuthorizeDetailCount()%>" />
<input type="hidden" id="unAuthorizeDetailCount" name="unAuthorizeDetailCount" value="<%=finAdjHeadersVb.getUnAuthorizeDetailCount()%>" />

<input type="hidden" id="dbDataType" name="dbDataType" value="<%=finAdjHeadersVb.getDataType()%>" />
<input type="hidden" id="dbReversalFlag" name="dbReversalFlag" value="<%=finAdjHeadersVb.getReversalFlag()%>" />
<input type="hidden" id="testPosting" name="testPosting" class="<%=actionType%>" />
<input type="hidden" id="htxtoffset" name="htxtoffset" value="<%=finAdjHeadersVb.getTotalRows()%>" />
<input type="hidden" id="maker" name="maker" value="<%=finAdjHeadersVb.getMaker()%>" />
<input type="hidden" name="dateCreation" value="<%=finAdjHeadersVb.getDateCreation()%>"/>
<input type="hidden" name="dateLastModified" value="<%=finAdjHeadersVb.getDateLastModified()%>"/>
<input type="hidden" name="csrfPreventionSalt" id="txtCsrfPreventionSalt" value="<c:out value='${csrfPreventionSalt}'/>"/>
<table border="0"  id="tableID"  width="100%" cellpadding="0" cellspacing="1">
<tbody>
	<tr>
		<td nowrap><message:message code="status" /></td>
		<td>
	       <select class='chosen-select'name="finAdjHeadersStatus" id="lstStatus" style="width:190px;">
	       <option value="-1"><message:message code="select" /></option>
	       <% for (Ctr = 0; Ctr < finAdjHeadersStatus.size(); Ctr++){
				vObjNumTab = (NumSubTabVb) finAdjHeadersStatus.get(Ctr);
				if (finAdjHeadersVb.getFinAdjHeadersStatus()== vObjNumTab.getNumSubTab()){%>
				<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
				<%}else{%>
				<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
				<%}}%>
				</select>
				<%if(actionType=="Validate"){
					if(exceptionCode.getErrorCode() == 1){
						if(finAdjHeadersVb.getStatus().equalsIgnoreCase("E")){%>
							<a onclick="fnShowErrors()" style="color: red;text-decoration: underline;cursor: pointer;"><message:message code="errors" /></a>
					<%}else if(finAdjHeadersVb.getStatus().equalsIgnoreCase("W")){%>
						<a onclick="fnShowErrors()" style="color: red;text-decoration: underline;cursor: pointer;"><message:message code="warnings" /></a>
				<%}}}%>
				<%if(actionType=="Add" || actionType=="Modify" || actionType=="Authorize"){
					if(exceptionCode.getErrorCode() == 1){
						if(finAdjHeadersVb.getStatus().equalsIgnoreCase("E")){%>
							<a onclick="fnShowValidationErrors()" style="color: red;text-decoration: underline;cursor: pointer;"><message:message code="errors" /></a>
					<%}else if(finAdjHeadersVb.getStatus().equalsIgnoreCase("W")){%>
						<a onclick="fnShowValidationErrors()" style="color: red;text-decoration: underline;cursor: pointer;"><message:message code="warnings" /></a>
				<%}}}%>
				<%if(finAdjHeadersVb.isAuthorizationEnable()){
					if(exceptionCode.getErrorCode() == 1){
						if(finAdjHeadersVb.getStatus().equalsIgnoreCase("E")){%>
							<a onclick="fnShowValidationErrors()" style="color: blue;text-decoration: underline;cursor: pointer;"><message:message code="proceed" /></a>
					<%}else{%>
						<a onclick="fnShowErrors()" style="color: red;text-decoration: underline;cursor: pointer;"><message:message code="errors" /></a>
				<%}}}%>
		</td>
		
	</tr>
	<tr>
		<td nowrap id="tdID"><message:message code="yearMonth" />&nbsp;<span style="color:red;">*</span></td>
		 <td id="tdID">
			<input type="text" style="width: 180px;text-align:right" autocomplete="off" size="25"
			onkeypress="return blockNonNumbers(this, event, false, false);" onblur=""
			maxlength="6"  value="<%=finAdjHeadersVb.getYearMonth()%>"  id="txtYearMonth" name="yearMonth" class=" x-form-text x-form-field">
		</td>
		
		<td nowrap id="tdID"><message:message code="country" />&nbsp;<span style="color:red;">*</span></td>
		 <td nowrap id="tdID">
			<input type="text" style="width: 300px;text-transform: uppercase;" autocomplete="off" size="25" 
			onblur="fnEnterOnlyAlpha(event, this);" onkeyup="return fnEnterOnlyAlpha(event,this);" onkeypress="return fnEnterOnlyAlpha(event,this);"
			maxlength="2" value="<%=finAdjHeadersVb.getCountry()%>" id="txtCountry" name="country" class=" x-form-text x-form-field">
			<img src="resources/themes/images/nav_screen_23.png" id="imgCountry" class="magimg" onclick="fnCountryLeBook('txtCountry', 'txtLeBook', '', '<message:message code='countryLEBook' />')" />

		</td>
		<td nowrap id="tdID"><message:message code="leBook" />&nbsp;<span style="color:red;">*</span></td>
		 <td nowrap id="tdID">
			<input type="text" style="width: 180px;text-transform: uppercase" autocomplete="off" size="25" 
			onkeypress="return blockNonNumbers(this, event, false, false);" onKeyUp="blockNonNumbers(this, event, false, false);"
			maxlength="2" value="<%=finAdjHeadersVb.getLeBook()%>" id="txtLeBook" name="leBook" class=" x-form-text x-form-field">
			<img src="resources/themes/images/nav_screen_23.png" id="imgLeBook" class="magimg" onclick="fnCountryLeBook('txtCountry', 'txtLeBook', '', '<message:message code='countryLEBook' />')" />
		</td>
	</tr>
	 <tr>
		<td nowrap id="tdID"><message:message code="adjustmentSource" />&nbsp;<span style="color:red;">*</span></td>
		<td id="tdID">
	       <select class='chosen-select' name="adjSource" id="lstAdjSource" style="width:190px;">
	       <option value="-1"><message:message code="select" /></option>
	       <% for (Ctr = 0; Ctr < finAdjSource.size(); Ctr++){
	    	   vObjAlphaTab = (AlphaSubTabVb) finAdjSource.get(Ctr);
				
				if (finAdjHeadersVb.getAdjSource().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
				<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}else{%>
				<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}}%>
				</select>
		</td>
		<td nowrap id="tdID"><message:message code="adjustmentReference" />&nbsp;<span style="color:red;">*</span></td>
		 <td id="tdID">
			<input type="text" style="width: 300px;text-transform: uppercase;" autocomplete="off" size="25"  
			maxlength="10"  value="<%=finAdjHeadersVb.getAdjReference()%>"  id="txtAdjReference" name="adjReference" class=" x-form-text x-form-field"
			onblur="return fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);">
		</td> 
		<td nowrap id="tdID"><message:message code="reason" /></td>
		<td id="tdID">
	       <select class='chosen-select'name="faReasonCode" id="lstFaReasonCode" style="width:190px;">
	       <option value="-1"><message:message code="select" /></option>
	       <% for (Ctr = 0; Ctr < finAdjReason.size(); Ctr++){
				vObjNumTab = (NumSubTabVb) finAdjReason.get(Ctr);
				if (finAdjHeadersVb.getFaReasonCode()== vObjNumTab.getNumSubTab()){%>
				<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
				<%}else{%>
				<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
				<%}}%>
				</select>
		</td>
	</tr>
	<tr>
		<td nowrap id="tdID"><message:message code="supplement" /></td>
		 <td id="tdID">
			<input type="text" style="width:180px;" autocomplete="off" size="25"  
			maxlength="60"  value="<%=finAdjHeadersVb.getSupplement()%>"  id="txtSupplement" name="supplement" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>
		<td nowrap id="tdID"><message:message code="originatingOUC" /></td>
		 <td id="tdID">
			<input type="text" style="width:180px;text-transform: uppercase;" autocomplete="off" size="25"  
			maxlength="6"  value="<%=finAdjHeadersVb.getOriginatingOuc()%>"  id="txtOriginatingOuc" name="originatingOuc" class=" x-form-text x-form-field"
			onblur="fnEnterAlphaNumber(event, this);fnClearOUC();" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);">
			<img src="resources/themes/images/nav_screen_23.png" id="imgCountry" class="magimg" onclick="fnVisionOuc('txtOriginatingOuc','txtOriginatingOucDesc','txtCountry','txtLeBook','<message:message code='originalOUC' />')" />
		</td>
		
		<td nowrap id="tdID"><message:message code="description" /></td>
		 <td id="tdID">
			<input type="text" style="width: 300px;" autocomplete="off" size="25"  
			maxlength="6"  value="<%=finAdjHeadersVb.getOriginatingOucDesc()%>" readonly="readonly" id="txtOriginatingOucDesc" name="originatingOucDesc" class=" x-form-text x-form-field">
		</td>
	</tr>
	
	<tr>
	<td nowrap id="tdID"><message:message code="dataType" /></td>
		<td id="tdID">
	       <select class='chosen-select'name="dataType" id="lstDataType" style="width:190px;">
	       <option value="-1"><message:message code="select" /></option>
	       <% for (Ctr = 0; Ctr < finAdjDatatype.size(); Ctr++){
	    	   vObjAlphaTab = (AlphaSubTabVb) finAdjDatatype.get(Ctr);
				
				if (finAdjHeadersVb.getDataType().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
				<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}else{%>
				<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}}%>
				</select>
	</td>
	<td nowrap id="tdID"><message:message code="reversalFlag" /></td>
		<td id="tdID">
	       <select class='chosen-select' name="reversalFlag" id="lstReversalFlag" style="width:310px;">
	       <option value="-1"><message:message code="select" /></option>
	       <% for (Ctr = 0; Ctr < revFlagAC.size(); Ctr++){
				vObjAlphaTab = (AlphaSubTabVb) revFlagAC.get(Ctr);
				if (finAdjHeadersVb.getReversalFlag().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
				<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}else{%>
				<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}}%>
				</select>
		</td>
	</tr>
	<tr>
	<td nowrap id="tdID"><message:message code="finDaily" /></td>
		<td id="tdID">
	       <select class='chosen-select' name="financialsDaily" id="lstFinancialsDaily" style="width:190px;">
	       <option value="-1"><message:message code="select" /></option>
	       <% for (Ctr = 0; Ctr < finDlyAC.size(); Ctr++){
				vObjAlphaTab = (AlphaSubTabVb) finDlyAC.get(Ctr);
				if (finAdjHeadersVb.getFinancialsDaily().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
				<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}else{%>
				<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}}%>
				</select>
		</td>
		
	<td id="tdID" nowrap><message:message code="finDailyEndDate" /></td>
	<td id="tdID"> 
		<input class=" x-form-text x-form-field" type="text"  autocomplete="off" style="width: 300px;" value="<%=finAdjHeadersVb.getFinDlyEndDate()%>"
		 name="finDlyEndDate" id="txtFinDlyEndDate" maxlength=10>
	</td>
	</tr>
	<tr>
	<td id="tdID" nowrap><message:message code="details"/></td>
	
	<%if(actionType!="Clear"){
	if(finAdjHeadersVb.getAdjSource().equalsIgnoreCase("DC")){%>
	<td id="tdID" nowrap style="padding-top:10px;padding-bottom:10px;">
      <div align="center" id="imgSelectionCriteria" style="width: 15px;padding-top:10px;" >
		<a class="msgButton" style="text-align: center;cursor: pointer;text-decoration: none;" onclick="fnUpdatePosting();" href="#"><message:message code="updatePosting"/></a>
      </div>
    </td>
    <%}else{%>
	<td id="tdID" nowrap style="padding-top:10px;padding-bottom:10px;">
      <div align="center" id="imgSelectionCriteria" style="padding-top:10px;opacity: 0.4; width: 15px;cursor:default">
      <a class="msgButton" style="text-align: center;text-decoration: none;" href="#"><message:message code="updatePosting"/></a>
      </div>
    </td>
    <%}}%>
    <%if(actionType=="Clear"){%>
	<td id="tdID" nowrap style="padding-top:10px;padding-bottom:10px;">
      <div align="center" id="imgSelectionCriteria" style="width: 15px;padding-top:10px;">
            <a class="msgButton" style="text-align: center;cursor: pointer;text-decoration: none;" onclick="fnUpdatePosting();" href="#"><message:message code="updatePosting"/></a>
      </div>
    </td>
    <%} %>
	</tr>
	</tbody>
</table>
 <table class="display" id="gridtableID">
		<thead>
		    <tr>
		  		<th style="width:10%" class="ui-state-default" style="border-right:1px solid #CCC !important;" style="border-right:1px solid #CCC !important;" nowrap><message:message code="adjId"/>&nbsp;<span style="color:red;">*</span></th>
				<th style="width:8%" class="ui-state-default" style="border-right:1px solid #CCC !important;" nowrap><message:message code="posting"/></th>
				<th style="width:10%" class="ui-state-default" style="border-right:1px solid #CCC !important;" nowrap><message:message code="postedDate"/></th>
				<th style="width:10%" class="ui-state-default" style="border-right:1px solid #CCC !important;" nowrap><message:message code="validationDate"/></th>
				<th style="width:5%" class="ui-state-default" style="border-right:1px solid #CCC !important;" nowrap><message:message code="count"/></th>
				<th style="width:15%" class="ui-state-default" style="border-right:1px solid #CCC !important;" nowrap><message:message code="batchTotal"/></th>
				<th style="width:10%" class="ui-state-default" style="border-right:1px solid #CCC !important;" nowrap><message:message code="overrideImbal"/></th>
				<th style="width:15%" class="ui-state-default" style="border-right:1px solid #CCC !important;" nowrap><message:message code="adjStatus"/></th>
				<th style="width:5%" class="ui-state-default" style="border-right:1px solid #CCC !important;" nowrap><message:message code="maker"/></th>
				<th style="width:5%" class="ui-state-default" style="border-right:1px solid #CCC !important;" nowrap><message:message code="verifier"/></th>
				<th style="width:5%" class="ui-state-default" style="border-right:1px solid #CCC !important;" nowrap><message:message code="delete"/></th>
		   </tr>
		</thead>
	<tbody>
	<% if(finAdjHeadersVb.getFinAdjDetailsList()!=null){
		int size=finAdjHeadersVb.getFinAdjDetailsList().size();%>
		<% for(Ctr = 0; Ctr < size; Ctr++){ 
			 FinAdjDetailsVb finAdjDetailsVb= finAdjHeadersVb.getFinAdjDetailsList().get(Ctr);%>
		 
			 <tr <%if(Ctr%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%> id='<%=Ctr %>n'>
			 	
				<td id="t"  style="text-align: right;padding-right: 3px;">
					<%=finAdjDetailsVb.getAdjId() %>
							<input type="hidden" id="txtFinAdjDetails" name="txtFinAdjDetails" value="<%=finAdjHeadersVb.getFinAdjDetailsList().size() %>" />
					
				</td>
				
				<td id="t" style="text-align: center;">
					<%if (finAdjDetailsVb.getFinAdjDetailsStatus() != 40 && finAdjDetailsVb.getPostingsCount()>0 )  {%>
						<a href="javascript:fnView(<%=finAdjDetailsVb.getAdjId() %>,<%=finAdjDetailsVb.getFinAdjDetailsStatus()%>);"  
						style='cursor:hand;color:#4D6096;' href='#'><message:message code='view' /></a>
					<% }
					else if (finAdjDetailsVb.getFinAdjDetailsStatus() == 40 && finAdjDetailsVb.getPostingsCount() >0 ) { %>
						<a href="javascript:fnView(<%=finAdjDetailsVb.getAdjId() %>,<%=finAdjDetailsVb.getFinAdjDetailsStatus()%>);"  
						style='cursor:hand;color:#4D6096;' href='#'><message:message code='view' /></a>
					<% }
					else  {%>
						<a style='cursor:default;color:gray;' href='#'><message:message code='view' /></a>
					<% } %>
				</td>
				
				<td id="t"  style="text-align: center;">
					<%=finAdjDetailsVb.getPostedDate()!=null?finAdjDetailsVb.getPostedDate():"" %>
				</td>
				<td id="t"  style="text-align: center;">
					<%=finAdjDetailsVb.getValidationDate()!=null?finAdjDetailsVb.getValidationDate():"" %>
				</td>
				<td id="t"  style="text-align: right;padding-right: 3px;">
					<%=finAdjDetailsVb.getPostingsCount() %>
				</td>
				
				<td id="t"  style="text-align: right;padding-right: 3px;">
					<%=finAdjDetailsVb.getBatchTotalAmount() %>
				</td>
				<%if(finAdjHeadersVb.getAdjSource().equalsIgnoreCase("DC") && finAdjDetailsVb.getFinAdjDetailsStatus() == 40){%>
					<td id="t"  style="text-align: left;padding-left: 0px;">
						<select class='chosen-select'disabled="disabled"  name="lstoverrideImbalance<%=Ctr%>" id="lstoverrideImbalance<%=Ctr%>" style="width:100%;">
			      	 	<option  value="-1"><message:message code="select" /></option>
			       		<% for (int bal = 0; bal < overrideAC.size(); bal++){
						vObjAlphaTab = (AlphaSubTabVb) overrideAC.get(bal);
						if (finAdjDetailsVb.getOverrideImbalance().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
						<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
						<%}else{%>
						<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
						<%}}%>
						</select>
					</td>
				<%}if(finAdjHeadersVb.getAdjSource().equalsIgnoreCase("DC") && finAdjDetailsVb.getFinAdjDetailsStatus() != 40) {%>
					<td id="t"  style="text-align: left;padding-left: 0px;">
						<select class='chosen-select'name="lstoverrideImbalance<%=Ctr%>" id="lstoverrideImbalance<%=Ctr%>" style="width:100%;">
			      	 	<option value="-1"><message:message code="select" /></option>
			       		<% for (int bal = 0; bal < overrideAC.size(); bal++){
						vObjAlphaTab = (AlphaSubTabVb) overrideAC.get(bal);
						if (finAdjDetailsVb.getOverrideImbalance().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
						<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
						<%}else{%>
						<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
						<%}}%>
						</select>
					</td>
				<%}else if(!finAdjHeadersVb.getAdjSource().equalsIgnoreCase("DC")){%>
					<td id="t"  style="text-align: left;padding-left: 0px;">
						<select class='chosen-select'disabled="disabled"  name="lstoverrideImbalance<%=Ctr%>" id="lstoverrideImbalance<%=Ctr%>" style="width:100%;">
			      	 	<option value="-1"><message:message code="select" /></option>
			       		<% for (int bal = 0; bal < overrideAC.size(); bal++){
						vObjAlphaTab = (AlphaSubTabVb) overrideAC.get(bal);
						if (finAdjDetailsVb.getOverrideImbalance().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
						<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
						<%}else{%>
						<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
						<%}}%>
						</select>
					</td>
				<%}%>
				<td id="t"  style="text-align: left;padding-left:4px">
					<%for (NumSubTabVb numSubTabVb: finAdjHeadersStatus1){
				if (finAdjDetailsVb.getFinAdjDetailsStatus() == numSubTabVb.getNumSubTab()){
				%><%=numSubTabVb.getDescription().trim()%>
				<%}}%>
				</td>
				
				
				<td id="t"  style="text-align: center;">
					<%=finAdjDetailsVb.getMaker() %>
				</td>
				
				<td id="t"  style="text-align: center;">
				<%=finAdjDetailsVb.getVerifier()!=0 ?finAdjDetailsVb.getVerifier():"" %>
				</td>
				<%if(finAdjDetailsVb.getFinAdjDetailsStatus() !=40){%>
				<td align="center" id="ch">
					<input onClick="fnDeleteEachselectall('<%=Ctr %>n')" class="checkbox" type="checkbox" name="chk<%=Ctr%>" id="chk<%=Ctr%>">
				</td>
				<%}else{%>
				<td align="center" id="ch">
				<input style="opacity:3;" disabled="true" type="checkbox" name="chk<%=Ctr%>" id="chk<%=Ctr%>">
				</td>
				<%}%>
				<%-- <%if(Ctr==0){%> --%>
				 
				<%-- <%}%> --%>
				<input type="hidden" id="txtFinAdjId<%=Ctr%>" name="txtAdjId<%=Ctr%>" value="<%=finAdjDetailsVb.getAdjId() %>" />
				<input type="hidden" id="txtPostedDate<%=Ctr%>" name="txtPostedDate<%=Ctr%>" value="<%=finAdjDetailsVb.getPostedDate() %>" />
				<input type="hidden" id="txtValidationDate<%=Ctr%>" name="txtValidationDate<%=Ctr%>" value="<%=finAdjDetailsVb.getValidationDate()!=null?finAdjDetailsVb.getValidationDate():"" %>" />
				<input type="hidden" id="txtBatchTotalAmount<%=Ctr%>" name="txtBatchTotalAmount<%=Ctr%>" value="<%=finAdjDetailsVb.getBatchTotalAmount() %>" />
				<input type="hidden" id="txtOverrideImbalance<%=Ctr%>" name="txtOverrideImbalance<%=Ctr%>" value="<%=finAdjDetailsVb.getOverrideImbalance() %>" />
				<input type="hidden" id="txtFinAdjDetailsStatus<%=Ctr%>" name="txtFinAdjDetailsStatus<%=Ctr%>" value="<%=finAdjDetailsVb.getFinAdjDetailsStatus()%>"/>
				<input type="hidden" id="txtMaker<%=Ctr%>" name="txtMaker<%=Ctr%>" value="<%=finAdjDetailsVb.getMaker()%>" />
				<input type="hidden" id="txtVerifier<%=Ctr%>" name="txtVerifier<%=Ctr%>" value="<%=finAdjDetailsVb.getVerifier()%>" />	
				<input type="hidden" id="txtPostingCount<%=Ctr%>" name="postingCount<%=Ctr%>" value="<%=finAdjDetailsVb.getPostingsCount()%>" />
		 	 </tr>
		    <% } 
		 } %>
	
	<%if(intRecCount<21){
		for(; Ctr<20; Ctr++){%>
	  	<tr <%if(Ctr%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>>
		  	<td id="t">&nbsp;</td>
		    <td id="t">&nbsp;</td>
		    <td id="t">&nbsp;</td>
		    <td id="t">&nbsp;</td>
		    <td id="t">&nbsp;</td>
		    <td id="t">&nbsp;</td>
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
  
	<% if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length() > 0){
		if("F".equalsIgnoreCase(strSeverity)){%>
			<script>
			actionType = '<%=ValidationUtil.isValid(finAdjHeadersVb.getPreviousActionType())? finAdjHeadersVb.getPreviousActionType() : actionType%>';
			<%if(exceptionCode.getErrorCode()==41){%>
				actionType = 'Delete';
			<%}%>
			$.msgBox({
					title:"<message:message code='error' javaScriptEscape='true' />",
				    content:"<%=strResult%>",
				    type:"error"
				});
			</script>	
	<%}else if("S".equalsIgnoreCase(strSeverity)){%>
			<script>
			if(finAdjUpdatePostings == ""){
				$.msgBox({
				    title:"<message:message code='success' javaScriptEscape='true'/>",
				    content:"<%=strResult%>"
				});
				
				var limit = document.frmFinAdjHeaders.elements.length;
				for (i=0;i<limit;i++) {
					if(actionType=="Validate"){
						document.frmFinAdjHeaders.elements[i].disabled = false;
					}
				}
			}else{
				fnOpenPostings();
			}
			</script>
	<%}}%>
	<% if(!"Clear".equalsIgnoreCase(actionType) && ("S".equalsIgnoreCase(strSeverity))){%>
	<script type="text/javaScript">
		disableKeyFields(true);
	</script>
	<% }%>
	<% if((!"Add".equalsIgnoreCase(actionType) && !"Clear".equalsIgnoreCase(actionType)) && !"S".equalsIgnoreCase(strSeverity)){%>
	<script type="text/javaScript">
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

<div width="100%" id="divMakerVerifier">

<%if (intRecCount > 0){%>
 	<hr id="hrcol">
 	<table style="font-family:Arial;font-weight:bold;font-size:12px;" border="0" width="100%" cellspacing=0 >
   	<tr>
    	<td width="90%" style="visibility: visible;color:#000;" >&nbsp;&nbsp;
     	<message:message code="displayingRecords" /> <%=displayMessage%>
    	</td>
    	<%if(index > 1){%>
    		<td width="100" class="rgt" style="visibility:visible; cursor: pointer;" >
    		<img id = "imgprevious" onclick="navPage(-1)" src="images/prev_on.gif" title="<message:message code="clickToMovePrevious" />" style="cursor:hand;">
    		</td>
    	<%}else{%>
    		<td width="100" class="rgt" style="visibility:visible;" >
    		<img id = "imgprevious" onclick="" src="images/prev_off.gif" title="" >
    		</td>
    	<%}if ((index * pageSize) < totalRows){%>
    		<td width="100" class="left" style="visibility:visible; cursor: pointer;" >
    		<img id = "imgprevious" onclick="navPage(1);" src="images/next_on.gif" title="<message:message code="clickToMoveNext" />" style="cursor:hand;">
    		</td>
    	<%}else{%>
    		<td width="100" class="left" style="visibility:visible;" >
    		<img id = "imgprevious" onclick="" src="images/next_off.gif" title="" >
    		</td>
    	<%}if (intRecCount > intDisplaySize)
		intRecCount = intDisplaySize ;%>
   </tr>
 </table>
<%}%>
</div>

<%if (actionType.equals("Clear") != true && (strSeverity == "S" || strSeverity == "")) {%>
	<div width="100%" id="divMakerVerifier1">
		<div id="divMakerVerifierInner">
				<table border="0"  cellpadding="0" cellspacing="0"  id="makerTable1" width="98%">
					<tr style="background-color: #C9D8EB;">
						<td nowrap width="43.3%" style="padding-left:10px;padding-top:3px;padding-bottom:3px;">
							<b><message:message code="maker"/>&nbsp;&nbsp;&nbsp;:&nbsp;&nbsp;</b>
							<% if (finAdjHeadersVb.getMaker() != 0){%> <%=finAdjHeadersVb.getMaker()%> 
							<input type="hidden" name="htxtmainverifier" value="<%=finAdjHeadersVb.getMaker()%>"/><%}%>					
						</td>
						<td nowrap width="33.3%" style="padding-top:3px;padding-bottom:3px;">
							<b><message:message code="name"/>&nbsp;:&nbsp;&nbsp;</b>
							<% if (finAdjHeadersVb.getMaker() != 0){%> <%=finAdjHeadersVb.getMakerName()%> <%}%>
							<input type="hidden" name="makerName" value="<%=finAdjHeadersVb.getMakerName()%>"/>
						</td>
						<td nowrap style="float: right;padding-top:3px;padding-bottom:3px; padding-right: 10px;">
							<div style="width:190px;text-align: left;">
								<b><message:message code="dateCreated"/>&nbsp;&nbsp;:&nbsp;&nbsp;</b>
								<%=finAdjHeadersVb.getDateCreation()%>
								<input type="hidden" name="dateCreation" value="<%=finAdjHeadersVb.getDateCreation()%>"/>
							</div>
						</td>
					</tr>
			</table>
			<table border="0"  cellpadding="0" cellspacing="0"  id="makerTable1" width="98%">
					<tr style="background-color: #C9D8EB;">
					<td nowrap width="43.3%" style="padding-left:10px;padding-top:3px;padding-bottom:3px;">
						<b><message:message code="verifier" />&nbsp;:&nbsp;&nbsp;</b>
						<%if (finAdjHeadersVb.getVerifier() != 0){%> <%=finAdjHeadersVb.getVerifier()%> 
						<input type="hidden" name="htxtmainverifier" value="<%=finAdjHeadersVb.getVerifier()%>"/><%}%>					
					</td>
					<td nowrap width="33.3%" style="padding-top:3px;padding-bottom:3px;">
						<b><message:message code="name" />&nbsp;:&nbsp;&nbsp;</b>
						<% if (finAdjHeadersVb.getVerifier() != 0){%> <%=finAdjHeadersVb.getVerifierName()%> <%}%>
						<input type="hidden" name="verifierName" value="<%=finAdjHeadersVb.getVerifierName()%>"/>
					</td>
					<td nowrap style="float: right;padding-top:3px;padding-bottom:3px; padding-right: 10px;">
						<div style="width:190px;text-align: left;">
							<b><message:message code="dateModified" />&nbsp;:&nbsp;&nbsp;</b>
							<%=finAdjHeadersVb.getDateLastModified()%>
							<input type="hidden" name="dateLastModified" value="<%=finAdjHeadersVb.getDateLastModified()%>"/>
						</div>
					</td>
					</tr>
			</table>
		</div>
  </div>
<%}%>


<style> 
  .centerheading {
	  background-color:#CCC; 
	  text-align: center;
   }
    #ViewPopupdiv{
	   	background:#fff;
	   	border:1px solid #999;
	   	overflow: auto;
	   	height:600px;
	   	z-index: 99;
   }    
   .PopupWindow{
		width:85%;
		height:90%;
	}
</style>

 	
<div id="lightcontent" class="white_overlaycontent">
	<div class="wowwindow-controlbar">
		<div onclick="lightclose();" title="<message:message code="clickToClose"/>" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
		<div id="show_hide" style="margin-top:5px;cursor:pointer;" class="x-tool x-tool-toggle "></div>
		<span class="wowwindow-title"><message:message code="dataCorrections" />&nbsp;<message:message code="query"/></span>
	</div>
	<div class="slidingDiv" style="display: block;background-color:#000;">
	</div>
</div>
<div id="fadecontent" class="black_overlaycontent" ></div>
 
<div id="dialog2" class="white_overlaycontentdialog1">
	<div class="wowwindow-controlbar">
		<div onclick="lightclose();" title="<message:message code="clickToClose"/>" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
		<div id="show_hide" style="margin-top:5px;cursor:pointer;" class="x-tool x-tool-toggle "></div>
		<span class="wowwindow-title"><message:message code="finDlyHeadersQuery" /></span>
	</div>
	<div class="slidingDivdialog1" style="display: block;background-color:#000;">
	</div>
</div>
<div id="fadecontentdialog1" class="black_overlaycontentdialog1" style="background-color: #000;opacity: 0.2;position: absolute;"></div>


<div id="lightcontentreview" class="white_overlaycontentreview" style="z-index: 1005;">
	<div class="wowwindow-controlbar">
		<div onclick="lightclosereview();" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
		<span class="wowwindow-title"><message:message code="review" /></span>
	</div>
	<div class="slidingDivreview" style="display: block;background-color:#000;height:500px;width:560px;">
	</div>
</div>
<div id="fadecontentreview" class="black_overlaycontentreview"></div>
	

<div id="dialog2" class="white_overlaycontentreviewdialog1" style="left: 6%">
	<div class="wowwindow-controlbar">
		<div onclick="lightDailogPopClose();" title="<message:message code="clickToClose"/>"
			style="cursor: pointer; background-position: 0px 0px !important; margin-top: 5px;"
			class="x-tool x-tool-toggle x-tool-collapse-west"></div>
		<span class="wowwindow-title"></span>
	</div>
	<div class="slidingDivdialog1"
		style="display: block; background-color: #000; height: 500px; width: 560px; border-bottom-width: 3px !important;">
	</div>
</div>
<div id="fadecontentdialog1" class="black_overlaycontentdialog1"></div>


<div id="dialog1Pop" class="white_overlaycontentreviewdialog1Pop" style="border:3px solid #34549A !important;left: 3%;">
	<div class="wowwindow-controlbar">
		<div onclick="lightDailogPopClose();" title="<message:message code="clickToClose"/>"
			style="cursor: pointer; background-position: 0px 0px !important; margin-top: 5px;"
			class="x-tool x-tool-toggle x-tool-collapse-west"></div>
		<span class="wowwindow-title"></span>
	</div>
	<div class="slidingDivdialog1Pop"
		style="display: block; background-color: #FFF; height: 500px; width: 100%; border-bottom-width: 3px !important;">
	</div>
</div>
<div id="fadecontentdialog1Pop" class="black_overlaycontentdialog1Pop"></div>


<div id="lightcontentSelection" class="white_overlaycontentreviewselection" style="border:3px solid #34549A !important;left: 2%;top:3%;width:95%;margin:auto !important;">
	<div class="wowwindow-controlbar">
		<div onclick="lightDailogPopClose();" title="<message:message code="clickToClose"/>"
			style="cursor: pointer; background-position: 0px 0px !important; margin-top: 5px;"
			class="x-tool x-tool-toggle x-tool-collapse-west"></div>
		<span class="wowwindow-title"></span>
	</div>
	<div class="slidingDivSelection"
		style="display: block; background-color: #000; height: 500px; width: 560px; border-bottom-width: 3px !important;">
	</div>
</div>
<div id="fadecontentSelection" class="black_overlaycontentselection"></div>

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
<style type="text/css">
#dialog_overlay{
    background-color: #000000;
    display: none;
    height: 100%;
    left: 0;
    opacity: 0.3;
    position: absolute;
    top: 0;
    width: 100%;
    z-index: 1001;
}
#dialog{
    height: 180px;
    left: 38%;
    position: absolute;
    top: 42%;
    width: 300px;
    z-index: 1002;
    text-align:center;
}
#lightcontentSelection{
   background-color: #FFFFFF;
    display: none;
    height: auto;
    position: absolute;
    top: 0%;
    z-index: 25;
    left:5%;
    /* border-right:6px solid #005a89;
    border-left:6px solid #005a89;
    border-bottom:6px solid #005a89;
	border-top:none; */
}
.ajax-loader1{
	margin-top: 80px;
}
#dialog1Pop{
    background-color: #FFFFFF;
    display: none;
    height: auto;
    position: absolute;
    top: 0%;
    width: 93%;
    z-index: 25;
    left:3%;
    border-right:6px solid #005a89;
    border-left:6px solid #005a89;
    border-bottom:6px solid #005a89;
	border-top:none;
}
#dialog2{
	border: 3px solid #34549a !important;
    display: none;
    left: 2%;
    margin: auto !important;
    top: -4%;
    width: 95%;
    position: absolute;
    z-index: 25;
    height: auto;
    background-color: #ffffff
}
.white_overlaycontentreviewdialog1Pop {
    background-color: #ffffff;
    border-top: medium none;
  left: 24%;
    position: absolute;
    top: 5%;
    z-index: 45;
    display: none;
}
.black_overlaycontentdialog1Pop {
    background-color: #000000;
    display: none;
    height: 100%;
    left: 0;
    opacity: 0.2;
    position: absolute;
    top: 0;
    width: 100%;
}
.white_overlaycontentreviewdialog1{
    background-color: #ffffff;
    border-top: medium none;
    left: 24%;
    position: absolute;
    top: 5%;
    z-index: 45;
    display: none;
}
.black_overlaycontentdialog1{
    background-color: #000000;
    display: none;
    height: 100%;
    left: 0;
    opacity: 0.2;
    position: absolute;
    top: 0;
    width: 100%;
}
.x-tab-panel{
	width:100% !important;
}
</style>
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


    $(document).ready(function(){
    	var cenH=$('#center').parent().height();
    	
    	var mvH=0;
    	var pagH=0;
    	var disTabH=0;
    	var tabH=0;
    	var actH=0;
    	
    	if($('#tableID').length>0){
    		tabH=$('#tableID').height()+32;
    	}
    	if($('#divMakerVerifier1').length>0){
    		mvH=$('#divMakerVerifier1').height();
    	}
    	if($('#divMakerVerifier')){
    		pagH=$('#divMakerVerifier').height();
    	}
    	if($('.display > thead > tr').length>0){
    		disTabH=$('.display > thead > tr').height();
    	}

    	
    	var dataH=cenH - (tabH + pagH + mvH + disTabH);
    	var maxH=(dataH/cenH)*100;
    	var maxDataH=(maxH/100)*cenH;
    		
    	table=$('.display').dataTable( {
    		"scrollY":""+dataH+"px",
    		"scrollCollapse": true,
    		"paging": false,
    		"searching": false,
    		"info": false,
    		"ordering": false,
    		"destroy": false,
    		"bAutoWidth": false,
            "columns": [
                      { width: "10%" },
                      { width: "8%" },
                      { width: "10%" },
                      { width: "10%" },
                      { width: "5%" },
                      { width: "15%" },
                      { width: "10%" },
                      { width: "15%" },
                      { width: "5%" },
                      { width: "5%" },
                      { width: "5%" }
                  ]
    	     });
    	    if($('.dataTables_scrollBody').length>0){
    	    	$('.dataTables_scrollBody').css('max-height',maxDataH + "px");
    	    }
    		$(window).resize( function () {
    			table.fnAdjustColumnSizing(false);
    			var t = setTimeout(function () { table.fnAdjustColumnSizing(false);}, 100);
            });
    		hideProgressBar();
    });
   </script> 