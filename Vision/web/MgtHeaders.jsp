<%@page import="com.vision.vb.MgtHeadersVb"%>
<%@page import="com.vision.vb.MgtDetailsVb"%>
<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@include file="taglib_includes.jsp" %>
<%@include file="MagnifierFunction.jsp"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@page import="com.vision.util.Constants"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.wb.MenuWb"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.vb.MgtHeadersVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@include file="StringUtils.jsp"%>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<%	/* JSP Variables Initialisation */
	int intRecCount        = 0;
	String strCategory        = "";
  	String actionType         = "Clear";
  	String strResult          = "";
  	String strSeverity        = "S";
  	int Ctr                   = 0;
  	int Ctr2                  = 0;
  	int pageSize = 20;
  	HttpSession httpses       = request.getSession();
  	ArrayList<MgtDetailsVb> mgtDetails     = null;
  	String strMakerName       = "";
	String strVerifierName    = "";
	NumSubTabVb vObjNumTab   = null;
	MgtHeadersVb mgtHeadersVb = null;
	ExceptionCode exceptionCode = null;
	ArrayList<NumSubTabVb> statusAC = null;
	ArrayList<NumSubTabVb> batchSequenceAC = new ArrayList();
	ArrayList<AlphaSubTabVb> dataTypeAC = null;
	ArrayList<NumSubTabVb> reasonCodeAC = null;
	ArrayList<AlphaSubTabVb> visionSbuAC = null;
	
	NumSubTabVb numSubTabVb1 = new NumSubTabVb();
	numSubTabVb1.setDescription("1");
	numSubTabVb1.setNumSubTab(1);
	batchSequenceAC.add(numSubTabVb1);
	
	numSubTabVb1 = new NumSubTabVb();
	numSubTabVb1.setDescription("10");
	numSubTabVb1.setNumSubTab(10);
	batchSequenceAC.add(numSubTabVb1);
	
	numSubTabVb1 = new NumSubTabVb();
	numSubTabVb1.setDescription("100");
	numSubTabVb1.setNumSubTab(100);
	batchSequenceAC.add(numSubTabVb1);	
	
	int queryPopupLength = -1;
	if(session.getAttribute("QueryPopupResult")!=null){
		String listResult =(String) session.getAttribute("QueryPopupResult");
		queryPopupLength = Integer.parseInt(listResult);
	}	
	if(httpses.getAttribute("pageLoadValues") != null){
		List list = (ArrayList)httpses.getAttribute("pageLoadValues");	
		if (list != null && list.size()>0){
			statusAC = (ArrayList) list.get(0);
			dataTypeAC = (ArrayList) list.get(1);
			reasonCodeAC = (ArrayList) list.get(2);
			visionSbuAC =  (ArrayList) list.get(3);
		}
	}
	if("Clear".equalsIgnoreCase(actionType)){
		mgtHeadersVb = new MgtHeadersVb();
		mgtDetails = new ArrayList();
		MgtDetailsVb lvOffsetsVb = new MgtDetailsVb();
		mgtDetails.add(lvOffsetsVb);
	}
	if(request.getAttribute("QueryResults") != null){
		List queryList = (ArrayList)request.getAttribute("QueryResults");
		actionType = (String)queryList.get(0);
		exceptionCode = (ExceptionCode)queryList.get(1);
		mgtHeadersVb = (MgtHeadersVb)exceptionCode.getOtherInfo();
		if(exceptionCode.getErrorCode() == 1){
			strSeverity = "S";
			mgtDetails = (ArrayList)exceptionCode.getResponse();
		}else{
			strSeverity = "F";
			strResult = exceptionCode.getErrorMsg(); 
		}
		intRecCount = mgtDetails.size();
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
		}else if(exceptionCode.getErrorCode() == 20){
			strSeverity = exceptionCode.getErrorSevr();
		}else{
			strSeverity = "F";
			if(strResult.indexOf("]; ORA-")>0)
				strResult = strResult.substring(0, strResult.indexOf("]; ORA-"));			
		}
		mgtHeadersVb = (MgtHeadersVb)exceptionCode.getOtherInfo();
		actionType = exceptionCode.getActionType();
		mgtDetails = (ArrayList)exceptionCode.getResponse();
		intRecCount = mgtDetails.size();
	}
	String strLastMove     = "";
	int intDisplaySize     = Constants.PAGE_DISPLAY_SIZE;
	int intPreviousCount   = 0;
	int intNextCount       = 0;
	long totalRows = mgtHeadersVb.getTotalRows();
	int index = (mgtHeadersVb.getInternalStatus()==0 ? 1: mgtHeadersVb.getInternalStatus());
	int displayMessage = (((index - 1) * pageSize) + 1);
	long dispMsgTot = ((index * pageSize) > mgtHeadersVb.getTotalRows() ? mgtHeadersVb.getTotalRows() : (index * pageSize));
	long rowsCount = mgtHeadersVb.getTotalRows();
%>
<script type="text/javascript" src="js/jquery.dataTables.js"></script>
<script>
var dbStatus = '<%=mgtHeadersVb.getDbStatus()%>';
screenVerificationReqd = '<%=mgtHeadersVb.isVerificationRequired()%>';
actionType = '<%=actionType%>';
dynamicRowsSize = '<%=intRecCount == 0 ? 1: intRecCount%>';
mainMaker = '<%=mgtHeadersVb.getMaker()%>';
isSpecialScreen = false;
isGroupScreen = false;
isGroupSpecialScreen = true;
var intInitIndex = <%if(mgtDetails.size()<=0){%>0<%}else{%><%=mgtDetails.size() > intDisplaySize ? intDisplaySize : mgtDetails.size()-1 %><%}%>;
function disableKeyFields(booleanValue){
	document.frmMgtHeaders.txtYear.disabled = booleanValue;
	document.frmMgtHeaders.txtMgtReference.disabled = booleanValue;
	document.frmMgtHeaders.txtCurrency.disabled = booleanValue;
	if(document.getElementById("lstDataType").value == 'CA'){
		document.frmMgtHeaders.lstUploadAllowed.disabled = true;
	}
	document.frmMgtHeaders.lstMaReasonCode.disabled = booleanValue;
	document.frmMgtHeaders.lstDataType.disabled = booleanValue;
	document.frmMgtHeaders.lstMgtHeadersStatus.disabled = booleanValue;
	document.frmMgtHeaders.txtLegalVehicle.disabled = booleanValue;

	if(booleanValue == true){
		$("#imgParentLv").removeAttr('onclick');
		$("#imgParentLv").css('cursor','default');
		$("#imgCurrency").removeAttr('onclick');
		$("#imgCurrency").css('cursor','default');
	}else if(booleanValue == false){
		$("#imgParentLv").css('cursor','pointer');
		$("#imgParentLv").attr( "onclick", "fnLegalVehicle('txtLegalVehicle', 'txtLegalVehicleDesc', '<message:message code='legalVehicle' />')");
		$("#imgCurrency").css('cursor','pointer');
		$("#imgCurrency").attr( "onclick", "fnCurrency('txtCurrency', '', '<message:message code='currency' />')");
	}
	var cnt = document.frmMgtHeaders.htxtDetails.value;
	for( i=0;i< cnt; i++){
		if(document.getElementById("txtMaSequence"+i).value != "")
			document.getElementById("txtMaSequence"+i).disabled = booleanValue;
	}
}
function disableAllFields(){
var cnt = document.frmMgtHeaders.htxtDetails.value;
	for( i=0;i< cnt; i++){
		if(document.getElementById("txtMaSequence"+i).value != "")
			document.getElementById("txtMaSequence"+i).disabled = true;
	}
	document.getElementById("lstUploadAllowed").disabled = true;
	document.getElementById("lstBatchSequence").disabled = true;
	document.getElementById("lstMaReasonCode").disabled = true;
	document.getElementById("lstMaReasonCode").disabled = true;
	document.getElementById("txtMaSource").disabled = true;
	document.getElementById("txtUserResponsibility").disabled = true;
	
	$("#imgUserResponsible").removeAttr('onclick');
	$("#imgUserResponsible").css('cursor','default');
	
	var intCount = document.frmMgtHeaders.htxtDetails.value;
}
function fnCheckAll(chkAllName){
	var intCount = document.frmMgtHeaders.htxtDetails.value;	
	 for(var intLoop = 0; intLoop < intCount; intLoop++){
		if (document.getElementById('chk'+intLoop).disabled == false)
	    	document.getElementById('chk'+intLoop).checked = document.getElementById(chkAllName).checked;
	} 	
}
function disableDetailFields(booleanValue){
	$("#imgUserResponsible").removeAttr('onclick');
	$("#imgUserResponsible").css('cursor','default');
	var intCount = document.frmMgtHeaders.htxtDetails.value;
	for (intidx=0 ; intidx < intCount ; intidx++){
		document.getElementById("txtContractId"+intidx).disabled = booleanValue;
		document.getElementById("txtCustomerId"+intidx).disabled = booleanValue;
		
		document.getElementById("txtVisionOuc"+intidx).disabled = booleanValue;
		document.getElementById("lstVisionSbu"+intidx).disabled = booleanValue;
		document.getElementById("txtMrlLine"+intidx).disabled = booleanValue;
		document.getElementById("txtProduct"+intidx).disabled = booleanValue;
		document.getElementById("txtMisCurrency"+intidx).disabled = booleanValue;
		document.getElementById("txtCountry"+intidx).disabled = booleanValue;
		document.getElementById("txtLeBook"+intidx).disabled = booleanValue;
		document.getElementById("txtAccountOfficer"+intidx).disabled = booleanValue;
		document.getElementById("txtOffsetSequence"+intidx).disabled = booleanValue;
		document.getElementById("chk"+intidx).disabled = booleanValue;
		if(booleanValue == true){
			removeImageClick('#labelInputAmount');
			//$("#labelInputAmount").css('color','greay')
			removeImageClick('#imgCustomerId'+intidx);
			removeImageClick('#imgVisionOuc'+intidx);
			removeImageClick('#imgCustomerId'+intidx);
			removeImageClick('#imgMrlLine'+intidx);
			removeImageClick('#imgProduct'+intidx);
			removeImageClick('#imgCurrencyr'+intidx);
			removeImageClick('#imgCountry'+intidx);
			removeImageClick('#imgLeBook'+intidx);
			removeImageClick('#imgAccountOfficer'+intidx);
		}				
		/* changeAddImage(intidx); */
	}
}
function removeImageClick(field){
	$(field).removeAttr('onclick');
	$(field).css('cursor','default');
	$(field).css('opacity','0.2');	
}
var ajx_req1;
function enableFormItems(booleanValue){
	var limit = document.frmMgtHeaders.elements.length;
	for (i=0;i<limit;i++) {
		document.frmMgtHeaders.elements[i].disabled = booleanValue;
	}
	var intCount = document.frmMgtHeaders.htxtDetails.value;
}
function fnProductsLocal(index){
	var title = '<message:message code="product" javaScriptEscape="true"/>';
	fnProducts("txtProduct"+index, '', title, [0,2]);
}
function fnMrlLineLocal(index){
	var title = '<message:message code="mrlLine" javaScriptEscape="true"/>';
	if(document.getElementById("lstMaReasonCode").value== 9){
		fnMrl("txtMrlLine"+index, '', title, [0,1,2,9]);
	}else{
		fnMrlWithSourceType("txtMrlLine"+index, '', title);
	}
}
function fnClear(){
$("#txtCsrfPreventionSalt").prop("disabled",false);
	fnSubmitForm("clearMgtHeaders.html","frmMgtHeaders");
}
function fnShowBalances(){
	if(fnValidate()){
		var intCount = document.frmMgtHeaders.htxtDetails.value;
		for (intidx=0 ; intidx < intCount ; intidx++){
			if (!stringHasValue(document.getElementById('txtMaSequence'+ intidx).value)){
				showAlert("<message:message code='sequence' javaScriptEscape='true' />", "<message:message code='alertPleaseEnterValueForSequence' javaScriptEscape='true' />", 'error', 'txtMaSequence'+ intidx);		
				return false;
			}
		    if (!stringHasValue(document.getElementById('txtContractId'+ intidx).value)){
		    	showAlert("<message:message code='ContractId' javaScriptEscape='true' />", "<message:message code='alertContractId' javaScriptEscape='true' />", 'error', "txtContractId"+ intidx);
				return false;
		    }
		    if (!stringHasValue(document.getElementById('txtCustomerId'+ intidx).value)){
		    	showAlert("<message:message code='CustomerId' javaScriptEscape='true' />", "<message:message code='alertcustomerId' javaScriptEscape='true' />", 'error', "txtCustomerId"+ intidx);
				return false;
		    }
		    if (!stringHasValue(document.getElementById('txtVisionOuc'+ intidx).value)){
		    	showAlert("<message:message code='visionOUC' javaScriptEscape='true' />", "<message:message code='alertvisionOuc' javaScriptEscape='true' />", 'error', "txtVisionOuc"+ intidx);
				return false;
		    }
			if(document.getElementById('lstVisionSbu'+ intidx).value == '-1'){
				showAlert("<message:message code='visionSBU' javaScriptEscape='true' />", "<message:message code='alertvisionSbu' javaScriptEscape='true' />", 'error', 'lstVisionSbu'+ intidx);		
				return false;
			}
			if (!stringHasValue(document.getElementById('txtMrlLine'+ intidx).value)){
		    	showAlert("<message:message code='mrlLine' javaScriptEscape='true' />", "<message:message code='alertMrlLine' javaScriptEscape='true' />", 'error', "txtMrlLine"+ intidx);
				return false;
		    }
			if (!stringHasValue(document.getElementById('txtProduct'+ intidx).value)){
		    	showAlert("<message:message code='product' javaScriptEscape='true' />", "<message:message code='alertproduct' javaScriptEscape='true' />", 'error', "txtProduct"+ intidx);
				return false;
		    }
			if (!stringHasValue(document.getElementById('txtMisCurrency'+ intidx).value)){
		    	showAlert("<message:message code='misCCY' javaScriptEscape='true' />", "<message:message code='alertMISCurrency' javaScriptEscape='true' />", 'error', "txtMisCurrency"+ intidx);
				return false;
		    }
			if (!stringHasValue(document.getElementById('txtAccountOfficer'+ intidx).value)){
		    	showAlert("<message:message code='accountOfficer' javaScriptEscape='true' />", "<message:message code='alertaccountOfficer' javaScriptEscape='true' />", 'error', "txtAccountOfficer"+ intidx);
				return false;
		    }
		}
	   	if(ajx_req1){
	  		ajx_req1.abort();
	  	}
		disableKeyFields(false);
		/* enableFormItems(false); */	  	
		var queryString='';
		queryString = $("#frmMgtHeaders").serialize();
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'mgtBalances.html',
		 	 type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		 	  beforeSend: function (){
		 	  		document.getElementById('lightcontentSelection').style.display='none';
					document.getElementById('fadecontentSelection').style.display='none';	
            		 showProgressBar();
         	  }, complete: function (){
		          	hideProgressBar();
		          	$('#lightcontentSelection').css('width','97%');
		          	$('#lightcontentSelection').css('left','1%');
		        	document.getElementById('lightcontentSelection').style.display='block';
					document.getElementById('fadecontentSelection').style.display='block';	
					var cenH=$('#center').parent().height();
					var tabH=100;
					var dataH=cenH - (tabH);
					var cm=document.getElementById('txtCurrentMonth').value;
					tabs.setActiveTab(cm);
					//activeGrid(cm);
					$(".slidingDiv > #gridtableID > tbody").find("tr:gt(19)").remove();
				    $('body').append('<div id="commonOverlay"></div>');
        	  },
		 	 data: queryString,
		 	  success: function(output) {
			 	 if(output!="" && output!="0"){
				 	 $('#lightcontentSelection').html(output);
			      }
	 			}
		});		
		return true;
	}else{
		return false;
	}
}

function fnAdd(){
	$('#lstUploadAllowed').removeAttr('disabled');
	if(fnValidate()){
		fnSubmitForm("addMgtHeaders.html","frmMgtHeaders");
	}
}
function fnModify(){
	
	if(!fnValidate()){
		return;
	}
	if(!showWarnings()){
		return;
	}
	fnSubmitForm("modifyMgtHeaders.html","frmMgtHeaders");	
}
function showWarnings(){
	var count = document.frmMgtHeaders.htxtDetails.value;
	var flag=true;
	var mrlChangeFlag = true;
	for(var intidx=0;intidx<count;intidx++){
		if (!stringHasValue(document.getElementById('txtMaSequence'+ intidx).value))break;
		if(document.getElementById('txtContractId'+intidx).value!=document.getElementById('htxtContractId'+intidx).value
			||document.getElementById('txtCustomerId'+intidx).value!=document.getElementById('htxtCustomerId'+intidx).value
			||document.getElementById('txtVisionOuc'+intidx).value!=document.getElementById('htxtVisionOuc'+intidx).value
			||document.getElementById('lstVisionSbu'+intidx).value!=document.getElementById('hlstVisionSbu'+intidx).value
			||document.getElementById('txtMrlLine'+intidx).value!=document.getElementById('htxtMrlLine'+intidx).value
			||document.getElementById('txtProduct'+intidx).value!=document.getElementById('htxtProduct'+intidx).value
			||document.getElementById('txtMisCurrency'+intidx).value!=document.getElementById('htxtMisCurrency'+intidx).value
			||document.getElementById('txtCountry'+intidx).value!=document.getElementById('htxtCountry'+intidx).value
			||document.getElementById('txtLeBook'+intidx).value!=document.getElementById('htxtLeBook'+intidx).value
			||document.getElementById('txtAccountOfficer'+intidx).value!=document.getElementById('htxtAccountOfficer'+intidx).value
			||document.getElementById('txtOffsetSequence'+intidx).value!=document.getElementById('htxtOffsetSequence'+intidx).value
			){
				flag=false;
				break;
			}
	}
	if(!flag || document.getElementById('showPrvMonthWar').value == true){
		$.msgBox({
		    title:"<message:message code='confirm' javaScriptEscape='true' />",
		    content:"<message:message code='alertAnyPriorAuthorizedBalancesWillBeSetToUnauthorizedWithTheDetailRecordChanges' javaScriptEscape='true' /> "+"\n"+"<message:message code='alertClickYesProceed' javaScriptEscape='true' />",
		    type: "confirm",
		    buttons: [{ value: "<message:message code='yes' javaScriptEscape='true' />" }, { value: "<message:message code='no' javaScriptEscape='true' />" }],
		    success: function (result) {
		        if (result == "<message:message code='yes' javaScriptEscape='true' />") {
		        	fnSubmitForm("modifyMgtHeaders.html","frmMgtHeaders");
		        }
		    }
		});	
		return false;
	}
	return true;
}
function fnDelete(){
	if(!fnValidate()){
		return;
	}
	if(isAnyDetailSelected()){
		$.msgBox({
		    title:"<message:message code='confirm' javaScriptEscape='true' />",
		    content:"<message:message code='alertDeletingTheDetailRecordWillDeleteAllTheAuthorizedBalances' javaScriptEscape='true' /> "+"\n"+"<message:message code='alertClickYesProceed' javaScriptEscape='true' />",
		    type: "confirm",
		    buttons: [{ value: "<message:message code='yes' javaScriptEscape='true' />" }, { value: "<message:message code='no' javaScriptEscape='true' />" }],
		    success: function (result) {
		        if (result == "<message:message code='yes' javaScriptEscape='true' />") {
		        	fnSubmitForm("deleteMgtHeaders.html","frmMgtHeaders");
		        }
		    }
		});	
		return;
	}
	fnSubmitForm("deleteMgtHeaders.html","frmMgtHeaders");	
}
function isAnyDetailSelected(){
	var flag = false;
	var count = document.frmMgtHeaders.htxtDetails.value;
	for(var intidx=0;intidx<count;intidx++){
		if(document.getElementById("chk"+intidx).checked && stringHasValue(document.getElementById('txtMaSequence'+intidx).value)){
			flag = true;
			break;
		}
	}
	return flag;
}
function fnReject(){
	if(!fnValidate()){
		return;
	}
	fnSubmitForm("rejectMgtHeaders.html","frmMgtHeaders");	
}
function fnAuthorizeProceed(){
	document.getElementById("htxtWarningsProcessed").value= true;
	if(document.getElementById("txtMonth").value!=""){
		fnAuthorizeMonth(document.getElementById("txtMonth").value);
	}else{
		fnApproveAuth();
	}
}
function fnApproveAuth(){
	if(!fnValidate()){
		return;
	}
	fnSubmitForm("approveMgtHeaders.html","frmMgtHeaders");	
}
function fnAuthorizeProceedByMonth(month){
	document.getElementById("txtMonth").value= month;
	document.getElementById("htxtWarningsProcessed").value= true;
	fnControlState(false);
	document.frmMgtHeaders.submit();
}
function fnAuthorizeMonth(month){
	if(!fnValidate()){
		return;
	}
	document.getElementById("txtMonth").value= month;
	fnSubmitForm("approveByMonthMgtHeaders.html","frmMgtHeaders");
}
function validate(){
	fnSubmitForm("validateMgtHeaders.html","frmMgtHeaders");
}
function fnValidate(){
	if(fnValidateHeaders() == false){
		return false;
	}
	return fnValidateDetails();
}
var array;
function fnValidateDetails(){
	var intCount = document.frmMgtHeaders.htxtDetails.value;
	array= new Array();
	for (intidx=0 ; intidx < intCount ; intidx++){
		if(document.getElementById("chk"+intidx).checked){	
			if (!stringHasValue(document.getElementById('txtMaSequence'+ intidx).value)){
				showAlert("<message:message code='sequence' javaScriptEscape='true' />", "<message:message code='alertPleaseEnterValueForSequence' javaScriptEscape='true' />", 'error', 'txtMaSequence'+ intidx);		
				return false;
			}
		    if (!stringHasValue(document.getElementById('txtContractId'+ intidx).value)){
		    	showAlert("<message:message code='ContractId' javaScriptEscape='true' />", "<message:message code='alertContractId' javaScriptEscape='true' />", 'error', "txtContractId"+ intidx);
				return false;
		    }
		    document.getElementById('txtContractId'+ intidx).value = (document.getElementById('txtContractId'+ intidx).value).toUpperCase();
		    if (!stringHasValue(document.getElementById('txtCustomerId'+ intidx).value)){
		    	showAlert("<message:message code='CustomerId' javaScriptEscape='true' />", "<message:message code='alertcustomerId' javaScriptEscape='true' />", 'error', "txtCustomerId"+ intidx);
				return false;
		    }
		    if (!stringHasValue(document.getElementById('txtVisionOuc'+ intidx).value)){
		    	showAlert("<message:message code='visionOUC' javaScriptEscape='true' />", "<message:message code='alertvisionOuc' javaScriptEscape='true' />", 'error', "txtVisionOuc"+ intidx);
				return false;
		    }
			if(document.getElementById('lstVisionSbu'+ intidx).value == '-1'){
				showAlert("<message:message code='visionSBU' javaScriptEscape='true' />", "<message:message code='alertvisionSbu' javaScriptEscape='true' />", 'error', 'lstVisionSbu'+ intidx);		
				return false;
			}
			if (!stringHasValue(document.getElementById('txtMrlLine'+ intidx).value)){
		    	showAlert("<message:message code='mrlLine' javaScriptEscape='true' />", "<message:message code='alertMrlLine' javaScriptEscape='true' />", 'error', "txtMrlLine"+ intidx);
				return false;
		    }
			if (!stringHasValue(document.getElementById('txtProduct'+ intidx).value)){
		    	showAlert("<message:message code='product' javaScriptEscape='true' />", "<message:message code='alertproduct' javaScriptEscape='true' />", 'error', "txtProduct"+ intidx);
				return false;
		    }
			if (!stringHasValue(document.getElementById('txtMisCurrency'+ intidx).value)){
		    	showAlert("<message:message code='misCCY' javaScriptEscape='true' />", "<message:message code='alertMISCurrency' javaScriptEscape='true' />", 'error', "txtMisCurrency"+ intidx);
				return false;
		    }
			if (!stringHasValue(document.getElementById('txtAccountOfficer'+ intidx).value)){
		    	showAlert("<message:message code='accountOfficer' javaScriptEscape='true' />", "<message:message code='alertaccountOfficer' javaScriptEscape='true' />", 'error', "txtAccountOfficer"+ intidx);
				return false;
		    }
		    array.push(document.getElementById("txtMaSequence" + intidx).value);
		}
	}
	for(var i=0;i<array.length;i++){
		for(var j=i+1;j<array.length;j++){
			if(array[i]==array[j]){
				showAlert("<message:message code='sequence' javaScriptEscape='true' />", "<message:message code='alertSequenceValueEnteredIsAlreadyPresentPleaseEnterValidValue' javaScriptEscape='true' />", 'error', "");		
				return false;
			}
		}
	}
	return true;
}
function fnDoValidate(intidx){
	if (!stringHasValue(document.getElementById('txtMaSequence'+ intidx).value)){
		showAlert("<message:message code='sequence' javaScriptEscape='true' />", "<message:message code='alertPleaseEnterValueForSequence' javaScriptEscape='true' />", 'error', 'txtMaSequence'+ intidx);		
		return false;
	}
    if (!stringHasValue(document.getElementById('txtContractId'+ intidx).value)){
    	showAlert("<message:message code='ContractId' javaScriptEscape='true' />", "<message:message code='alertContractId' javaScriptEscape='true' />", 'error', "txtContractId"+ intidx);
		return false;
    }
    if (!stringHasValue(document.getElementById('txtCustomerId'+ intidx).value)){
    	showAlert("<message:message code='CustomerId' javaScriptEscape='true' />", "<message:message code='alertcustomerId' javaScriptEscape='true' />", 'error', "txtCustomerId"+ intidx);
		return false;
    }
    if (!stringHasValue(document.getElementById('txtVisionOuc'+ intidx).value)){
    	showAlert("<message:message code='visionOUC' javaScriptEscape='true' />", "<message:message code='alertvisionOuc' javaScriptEscape='true' />", 'error', "txtVisionOuc"+ intidx);
		return false;
    }
	if(document.getElementById('lstVisionSbu'+ intidx).value == '-1'){
		showAlert("<message:message code='visionSBU' javaScriptEscape='true' />", "<message:message code='alertvisionSbu' javaScriptEscape='true' />", 'error', 'lstVisionSbu'+ intidx);		
		return false;
	}
	if (!stringHasValue(document.getElementById('txtMrlLine'+ intidx).value)){
    	showAlert("<message:message code='mrlLine' javaScriptEscape='true' />", "<message:message code='alertMrlLine' javaScriptEscape='true' />", 'error', "txtMrlLine"+ intidx);
		return false;
    }
	if (!stringHasValue(document.getElementById('txtProduct'+ intidx).value)){
    	showAlert("<message:message code='product' javaScriptEscape='true' />", "<message:message code='alertproduct' javaScriptEscape='true' />", 'error', "txtProduct"+ intidx);
		return false;
    }
	if (!stringHasValue(document.getElementById('txtMisCurrency'+ intidx).value)){
    	showAlert("<message:message code='misCCY' javaScriptEscape='true' />", "<message:message code='alertMISCurrency' javaScriptEscape='true' />", 'error', "txtMisCurrency"+ intidx);
		return false;
    }
	if (!stringHasValue(document.getElementById('txtAccountOfficer'+ intidx).value)){
    	showAlert("<message:message code='accountOfficer' javaScriptEscape='true' />", "<message:message code='alertaccountOfficer' javaScriptEscape='true' />", 'error', "txtAccountOfficer"+ intidx);
		return false;
    }
	return true;
}
function fnValidYear(){
	var strSYear = document.getElementById("txtYear").value
	if(strSYear.length != 4){
		showAlert("<message:message code='year' javaScriptEscape='true' />", "<message:message code='alertPleaseEnterValidYear' javaScriptEscape='true' />", 'error', 'txtYear');
		return false;
	}
	if(parseInt(strSYear) < 1900 || parseInt(strSYear) > 2100){
		showAlert("<message:message code='year' javaScriptEscape='true' />", "<message:message code='alertYearMustBeWithin' javaScriptEscape='true' />", 'error', 'txtYear');		
		return false;
	}
	return true;
}
function fnValidateHeaders(){
	if (!stringHasValue(document.getElementById("txtYear").value) || document.getElementById("txtYear").value == "0" ){
		showAlert("<message:message code='year' javaScriptEscape='true' />", "<message:message code='alertPleaseEnterValueForYear' javaScriptEscape='true' />", 'error', 'txtYear');		
		return false;
	}
	if(fnValidYear() == false){
		return false;
	}
	if (!stringHasValue(document.getElementById("txtMgtReference").value) || document.getElementById("txtMgtReference").value == "0"){
		showAlert("<message:message code='mgtReference' javaScriptEscape='true' />", "<message:message code='alertMgtReference' javaScriptEscape='true' />", 'error', 'txtMgtReference');
		return false;
	}
	//Validation for the field [txtMaDescription]
	if (!stringHasValue(document.getElementById("txtMaDescription").value)){
		showAlert("<message:message code='description' javaScriptEscape='true' />", "<message:message code='alertDescription' javaScriptEscape='true' />", 'error', 'txtMaDescription');		
		return false;
	}
	//Validation for the field [txtCurrency]
	if (!stringHasValue(document.getElementById("txtCurrency").value)){
		showAlert("<message:message code='currency' javaScriptEscape='true' />", "<message:message code='alertCurrency' javaScriptEscape='true' />", 'error', 'txtCurrency');		
		return false;
	}
	document.getElementById("txtCurrency").value = (document.getElementById("txtCurrency").value).toUpperCase();
	//Validation for the field [lstDataType]
	if (document.getElementById("lstDataType").value == "-1"){
		showAlert("<message:message code='dataType' javaScriptEscape='true' />", "<message:message code='alertDataType' javaScriptEscape='true' />", 'error', 'lstDataType');		
		return false;
	}
	//Validation for the field [lstMaReasonCode]
	if (document.getElementById("lstMaReasonCode").value == "-1"){
		showAlert("<message:message code='reasonCode' javaScriptEscape='true' />", "<message:message code='alertReasonCode' javaScriptEscape='true' />", 'error', 'lstMaReasonCode');
		return false;
	}
	//Validation for the field [txtLegalVehicle]
	if (!stringHasValue(document.getElementById("txtLegalVehicle").value)){
		showAlert("<message:message code='legalVehicle' javaScriptEscape='true' />", "<message:message code='alertPleaseEnterValueForLegalVehicle' javaScriptEscape='true' />", 'error', 'txtLegalVehicle');		
		return false;
	}
	//Validation for the field [txtMaSource]
	if (!stringHasValue(document.getElementById("txtMaSource").value)){
		showAlert("<message:message code='source' javaScriptEscape='true' />", "<message:message code='alertSource' javaScriptEscape='true' />", 'error', 'txtMaSource');
		return false;
	}
	//Validation for the field [txtUploadAllowed]
	if (document.getElementById("lstUploadAllowed").value == "-1"){
		showAlert("<message:message code='uploadAllowed' javaScriptEscape='true' />", "<message:message code='alertUploadAllowed' javaScriptEscape='true' />", 'error', 'lstUploadAllowed');
		return false;
	}
	return true;
}
function fnQuery(){
	$('#txtCurrency').val($('#txtCurrency').val().toUpperCase());
	document.getElementById('lightcontentSelection').style.display='none';
	document.getElementById('fadecontentreview').style.display='none';
	<%if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length()>0){%>
		sessionStorage.removeItem("popup");
		disableKeyFields(false);
		enableFormItems(false);
		$("#txtCsrfPreventionSalt").prop("disabled",false);
		fnSubmitForm("queryMgtHeaders.html","frmMgtHeaders");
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
	queryString = $("#frmMgtHeaders").serialize();
   if(ajx_req1){
	  	ajx_req1.abort();
  	}
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'queryPopupMgtHeaders.html?'+queryString,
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
function fnSubmitPP(){
	var output=document.getElementById('lightcontent').innerHTML;
	sessionStorage.setItem("popup",output);
	disableKeyFields(false);
	enableFormItems(false);
	document.frmMgtHeaders.txtMainPageTotalRows.value = 0;
	document.frmMgtHeaders.txtMainPageInternalStatus.value = 0;
	fnSubmitForm("queryMgtHeaders.html","frmMgtHeaders");	
}
function navPage(d){
	var index = parseInt(document.getElementById("txtMainPageInternalStatus").value);
	if(index == 0)
		index = index + 1;
	index +=d;
	refreshDataProvider1(index);	
}
function refreshDataProvider1(start){
	disableKeyFields(false);
	document.getElementById("isPagination").value = "true";
	document.getElementById("txtMainPageCurrentPage").value = start;
	document.getElementById("txtMainPageInternalStatus").value = start;
	fnSubmitForm("queryMgtHeaders.html","frmMgtHeaders");
}
function createControls(intVal, profileAdd){
    for(intIndex = 0; intIndex < intVal; intIndex++){
        if(intIndex==0){
        	addControls(intIndex,false,profileAdd);
        }else{
        	 var cls="row2";
             if(intIndex%2 ==0){
                 cls="row1";
             }
			$('#gridtableID > tbody').append('<tr id="'+intIndex+'" class="'+cls+'"><td align="center">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td></tr>');
        }
    }
}
function fnChangedRecord(intRecordno) {
	document.getElementById("chk"+intRecordno).checked = true;
}
function addControls(intIndex,enableA,enableAdd){
    var strInnerHtml = "";
	var tableObj = document.getElementById("gridtableID");
	var e1 = document.createElement('tr');
    var td1 = document.createElement('td');
    var td2 = document.createElement('td');
    var td3 = document.createElement('td');
    var td4 = document.createElement('td');
    var td5 = document.createElement('td');
    var td6 = document.createElement('td');
    var td7 = document.createElement('td');
    var td8 = document.createElement('td');
    var td9 = document.createElement('td');
    var td10 = document.createElement('td');
    var td11 = document.createElement('td');
    var td12 = document.createElement('td');
    var td13 = document.createElement('td');
    var td14 = document.createElement('td');
    var td15 = document.createElement('td');
    
    if(intIndex % 2==0)
		e1.className  = 'row1';
    else
    	e1.className  = 'row2';
    td1.align='center';
    td2.align='left';
    td3.align='left';
    td4.align='left';
    td5.align='left';
    td6.align='left';
    td7.align='left';
    td8.align='left';
    td9.align='left';
    td10.align='left';
    td11.align='left';
    td12.align='left';
    td13.align='left';
    td14.align='center';
    td15.align='center';
    
   	td1.innerHTML="<input class=checkbox type=checkbox name='chk" + intIndex + "' id='chk" + intIndex + "' >";

	td2.innerHTML = "<input class='x-form-text x-form-field' type='text' name='txtMaSequence"+ intIndex + "' id='txtMaSequence"+ intIndex + "' value='' style='width:91%; text-align: right;' maxlength=8 onkeypress='return blockNonNumbers(this, event, false, false);' onBlur='fnOnlyInt(event, this);fnChangedRecord("+ intIndex +");'>"

	td3.innerHTML = "<input class='x-form-text x-form-field' type='text' name='txtContractId"+ intIndex + "' id='txtContractId"+ intIndex + "' value='' style='width:95%;text-transform: uppercase;' size=180 maxlength=20 onkeyup='return fnEnterAlphaNumber(event, this);' onkeypress='return fnEnterAlphaNumber(event, this);' onBlur='fnEnterAlphaNumber(event, this);fnChangedRecord("+ intIndex +");'>"

	strInnerHtml = '';
	strInnerHtml = strInnerHtml +"<input class='x-form-text x-form-field' type='text' name='txtCustomerId"+ intIndex + "' id='txtCustomerId"+ intIndex + "' value='' style='width:81%;text-transform: uppercase;' size=150 maxlength=14 onkeyup='return fnEnterAlphaNumber(event, this);' onkeypress='return fnEnterAlphaNumber(event, this);' onBlur='fnEnterAlphaNumber(event, this);fnChangedRecord("+ intIndex +");'>"
	strInnerHtml = strInnerHtml +"&nbsp;<img src='images/nav_screen_23.png' class='magimg' id='imgCustomerId"+intIndex+"' onClick=\"fnCustomers('txtCustomerId"+ intIndex + "', '', 'txtCountry"+ intIndex + "', 'txtLeBook"+ intIndex + "', '<message:message code='customerId'/>')\" style='cursor:pointer;' >";
	td4.innerHTML= strInnerHtml;

    strInnerHtml = "<input class='x-form-text x-form-field' type='text' name='txtVisionOuc"+ intIndex + "' id='txtVisionOuc"+ intIndex + "' value='' style='width:81%;text-transform: uppercase;' size=120 maxlength=10 onkeyup='return fnEnterAlphaNumber(event, this);' onkeypress='return fnEnterAlphaNumber(event, this);' onBlur='fnEnterAlphaNumber(event, this);fnChangedRecord("+ intIndex +");'>";
    strInnerHtml = strInnerHtml +"&nbsp;<img src='images/nav_screen_23.png' class='magimg' id='imgVisionOuc"+intIndex+"' onClick=\"fnVisionOuc('txtVisionOuc"+ intIndex + "', '', 'txtCountry"+ intIndex + "', 'txtLeBook"+ intIndex + "', '<message:message code='visionOUC'/>')\" style='cursor:pointer;' >";
    td5.innerHTML= strInnerHtml;

    strInnerHtml = "<select class='chosen-select'  style='width:100%' name='lstVisionSbu"+ intIndex + "' id='lstVisionSbu"+ intIndex + "' onChange=\"fnChangedRecord('"+ intIndex +"',this);\" size=1>";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code="select" /></option>";
    <% for (AlphaSubTabVb frAlphaTab : visionSbuAC){%>
	   	strInnerHtml = strInnerHtml + "<option value = '<%=frAlphaTab.getAlphaSubTab()%>' ><%=frAlphaTab.getDescription()%></option>";
     <%}%>
    strInnerHtml = strInnerHtml + " </select>";
	td6.innerHTML= strInnerHtml;
	
    strInnerHtml = "<input class='x-form-text x-form-field' type='text' name='txtMrlLine"+ intIndex + "' id='txtMrlLine"+ intIndex + "' value='' style='width:75%;text-transform: uppercase;' size=85 maxlength=7 onkeyup='return fnEnterAlphaNumber(event, this);' onkeypress='return fnEnterAlphaNumber(event, this);' onBlur='fnEnterAlphaNumber(event, this);fnChangedRecord("+ intIndex +");'>";
    strInnerHtml = strInnerHtml +"&nbsp;<img src='images/nav_screen_23.png' class='magimg' id='imgMrlLine"+intIndex+"' onClick=\"fnMrlLineLocal("+ intIndex + ")\" style='cursor:pointer;' >";
    td7.innerHTML= strInnerHtml;

    strInnerHtml = "<input class='x-form-text x-form-field' type='text' name='txtProduct"+ intIndex + "' id='txtProduct"+ intIndex + "' value='' style='width:75%;text-transform: uppercase;' size=85 maxlength=8 onkeyup='return fnEnterAlphaNumber(event, this);' onkeypress='return fnEnterAlphaNumber(event, this);' onBlur='fnEnterAlphaNumber(event, this);fnChangedRecord("+ intIndex +");'>";
    strInnerHtml = strInnerHtml +"&nbsp;<img src='images/nav_screen_23.png' class='magimg' id='imgProduct"+intIndex+"' onClick=\"fnProductsLocal("+ intIndex +")\" style='cursor:pointer;' >";
    td8.innerHTML= strInnerHtml;

    strInnerHtml = "<input class='x-form-text x-form-field' type='text' name='txtMisCurrency"+ intIndex + "' id='txtMisCurrency"+ intIndex + "' value='' style='width:68%;text-transform: uppercase;' size=80 maxlength=3 onKeyup='return fnEnterOnlyAlpha(event,this);' onkeypress='return fnEnterOnlyAlpha(event,this);' onBlur='fnEnterOnlyAlpha(event, this);fnChangedRecord("+ intIndex +");'>";
    strInnerHtml = strInnerHtml +"&nbsp;<img src='images/nav_screen_23.png' class='magimg' id='imgCurrencyr"+intIndex+"' onClick=\"fnCurrency('txtMisCurrency"+ intIndex + "', '', '<message:message code='currency'/>')\" style='cursor:pointer;' >";
    td9.innerHTML= strInnerHtml;

	strInnerHtml = "<input class='x-form-text x-form-field' type='text' name='txtCountry"+ intIndex + "' id='txtCountry"+ intIndex + "' value='' style='width:66%;text-transform: uppercase;' size=40 maxlength=2 onKeyup='return fnEnterOnlyAlpha(event,this);' onkeypress='return fnEnterOnlyAlpha(event,this);' onBlur='fnEnterOnlyAlpha(event, this);fnChangedRecord("+ intIndex +");'>";
	strInnerHtml = strInnerHtml +"&nbsp;<img src='images/nav_screen_23.png' class='magimg' id='imgCountry"+intIndex+"'onClick=\"fnCountryLeBook('txtCountry"+ intIndex + "', 'txtLeBook"+ intIndex + "', '', '', '<message:message code='countryLEBook'/>')\" style='cursor:pointer;' >";
	td10.innerHTML= strInnerHtml;
	
    strInnerHtml = "<input class='x-form-text x-form-field' type='text' name='txtLeBook"+ intIndex + "' id='txtLeBook"+ intIndex + "' value='' style='width:66%' size=40 maxlength=2 onkeypress='return blockNonNumbers(this, event, false, false);' onBlur='fnEnterAlphaNumber(event, this);fnChangedRecord("+ intIndex +");'>";
    strInnerHtml = strInnerHtml +"&nbsp;<img src='images/nav_screen_23.png' class='magimg' id='imgLeBook"+intIndex+"'onClick=\"fnCountryLeBook('txtCountry"+ intIndex + "', 'txtLeBook"+ intIndex + "', '', '', '<message:message code='countryLEBook'/>')\" style='cursor:pointer;' >";
    td11.innerHTML= strInnerHtml;	
	    
    strInnerHtml = "<input class='x-form-text x-form-field' type='text' name='txtAccountOfficer"+ intIndex + "' id='txtAccountOfficer"+ intIndex + "' value='' style='width:80%;text-transform: uppercase;' size=150 maxlength=15 onkeyup='return fnEnterAlphaNumber(event, this);' onkeypress='return fnEnterAlphaNumber(event, this);' onBlur='fnEnterOnlyAlpha(event, this);fnChangedRecord("+ intIndex +");'>";
    strInnerHtml = strInnerHtml +"&nbsp;<img src='images/nav_screen_23.png' class='magimg' id='imgAccountOfficer"+intIndex+"' onClick=\"fnAccountOfficer('txtAccountOfficer"+ intIndex + "', '', 'txtCountry"+ intIndex + "', 'txtLeBook"+ intIndex + "', '<message:message code='accountOfficer'/>')\" style='cursor:pointer;' >";
    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtrecordflag" + intIndex + "' id = 'htxtrecordflag" + intIndex + "'> ";
    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtMaker" + intIndex + "' id = 'htxtMaker" + intIndex + "'> ";
    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtVerifier" + intIndex + "' id = 'htxtVerifier" + intIndex + "'> ";    
    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtDateCreated" + intIndex + "' id = 'htxtDateCreated" + intIndex + "'> ";
    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtDateLastModified" + intIndex + "' id = 'htxtDateLastModified" + intIndex + "'> ";

    
    strInnerHtml = strInnerHtml + " <input type = hidden name = 'txtMaInputType" + intIndex + "' id = 'txtMaInputType" + intIndex + "'> ";
    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtContractId" + intIndex + "' id = 'htxtContractId" + intIndex + "'> ";
    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtCustomerId" + intIndex + "' id = 'htxtCustomerId" + intIndex + "'> ";
    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtVisionOuc" + intIndex + "' id = 'htxtVisionOuc" + intIndex + "'> ";
    strInnerHtml = strInnerHtml + " <input type = hidden name = 'hlstVisionSbu" + intIndex + "' id = 'hlstVisionSbu" + intIndex + "'> ";
    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtMrlLine" + intIndex + "' id = 'htxtMrlLine" + intIndex + "'> ";
    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtProduct" + intIndex + "' id = 'htxtProduct" + intIndex + "'> ";
    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtMisCurrency" + intIndex + "' id = 'htxtMisCurrency" + intIndex + "'> ";
    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtCountry" + intIndex + "' id = 'htxtCountry" + intIndex + "'> ";
    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtLeBook" + intIndex + "' id = 'htxtLeBook" + intIndex + "'> ";
    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtAccountOfficer" + intIndex + "' id = 'htxtAccountOfficer" + intIndex + "'> ";
    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtOffsetSequence" + intIndex + "' id = 'htxtOffsetSequence" + intIndex + "'> ";
    td12.innerHTML= strInnerHtml;

    strInnerHtml = "<input class='x-form-text x-form-field' type='text' name='txtOffsetSequence"+ intIndex + "' id='txtOffsetSequence"+ intIndex + "' value='' style='width:60px;text-align: right;' maxlength=8 onkeypress='return blockNonNumbers(this, event, false, false);' onBlur='fnOnlyInt(event, this);fnChangedRecord("+ intIndex +");'>"
    strInnerHtml = strInnerHtml + '<input type="hidden" name="htxtnewflag' + intIndex + '" id="htxtnewflag' + intIndex + '" value="true">';
	strInnerHtml = strInnerHtml + " <input type='hidden' name='htxtaddflag" + intIndex + "' id='htxtaddflag" + intIndex + "' value='-1' >";    
    td13.innerHTML= strInnerHtml;
    
    td14.innerHTML= "<label type=text style='text-align:center;width: 50px;color:#000;' name='txtMaker" + intIndex + "' id='txtMaker" + intIndex + "'/>";
	if(enableA == true || enableA =="true"){
		td15.innerHTML=" <a  onClick='javascript:fnReviewView("+intIndex+")' style='cursor:hand;color:#4D6096;' href='#' name='Review"+intIndex+"'><message:message code='review' /></a>"; 
	}else{
    	td15.innerHTML= " <a  style='color: gray;'><message:message code='view' /></a>";
    }
    e1.appendChild(td1);
	e1.appendChild(td2);
	e1.appendChild(td3);
	e1.appendChild(td4);
	e1.appendChild(td5);
	e1.appendChild(td6);
	e1.appendChild(td7);
	e1.appendChild(td8);
	e1.appendChild(td9);
	e1.appendChild(td10);
	e1.appendChild(td11);
	e1.appendChild(td12);
	e1.appendChild(td13);
	e1.appendChild(td14);
	e1.appendChild(td15);
	if(intIndex==0){
		tableObj.getElementsByTagName('tbody')[0].appendChild(e1);
	}else{
		if($('#gridtableID > tbody > tr#'+intIndex+'').length > 0){
			$('#gridtableID > tbody > tr#'+intIndex+'').html(td1);
			$('#gridtableID > tbody > tr#'+intIndex+'').append(td2);
			$('#gridtableID > tbody > tr#'+intIndex+'').append(td3);
			$('#gridtableID > tbody > tr#'+intIndex+'').append(td4);
			$('#gridtableID > tbody > tr#'+intIndex+'').append(td5);
			$('#gridtableID > tbody > tr#'+intIndex+'').append(td6);
			$('#gridtableID > tbody > tr#'+intIndex+'').append(td7);
			$('#gridtableID > tbody > tr#'+intIndex+'').append(td8);
			$('#gridtableID > tbody > tr#'+intIndex+'').append(td9);
			$('#gridtableID > tbody > tr#'+intIndex+'').append(td10);
			$('#gridtableID > tbody > tr#'+intIndex+'').append(td11);
			$('#gridtableID > tbody > tr#'+intIndex+'').append(td12);
			$('#gridtableID > tbody > tr#'+intIndex+'').append(td13);
			$('#gridtableID > tbody > tr#'+intIndex+'').append(td14);
			$('#gridtableID > tbody > tr#'+intIndex+'').append(td15);
		}else{
			tableObj.getElementsByTagName('tbody')[0].appendChild(e1);
		}
	}
 }
function fnExtraRecAdder(Obj){
    elename = '';
	var intidx = 0
	var check = 0;
	var intCount = document.frmMgtHeaders.htxtDetails.value;
	for (intidx=intCount-1 ; intidx < intCount ; intidx++){
		check = 0;
		if(!fnDoValidate(intidx)){return false;};
	}
	intidx = intidx + 1;
	addControls(intidx-1,false,true);
	document.frmMgtHeaders.htxtDetails.value = intidx ;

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
	    table.fnAdjustColumnSizing(false);
		var t = setTimeout(function () { table.fnAdjustColumnSizing(false);}, 100);
}
function fnClearLVDescription(){
	if(!stringHasValue(document.getElementById('txtLegalVehicle').value)){
		document.getElementById('txtLegalVehicleDesc').value = "";	
	}
}
function fnClearDescription(){
	if(!stringHasValue(document.getElementById('txtUserResponsibility').value)){
		document.getElementById('txtUserDesc').value = "";	
	}
}
function fnReview(){
	var varYear = document.getElementById('txtYear').value;
	var varMgtRef = document.getElementById('txtMgtReference').value;
	var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
	var queryString='';
	queryString=queryString+'year='+varYear;
	queryString=queryString+'&mgtReference='+varMgtRef;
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
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'reviewMgtHeaders.html?'+queryString,
		 	 type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		 	 async:false,
		 	 beforeSend: function (){
			     showProgressBar();
			  	 document.getElementById('lightcontentreview').style.display='none';
				 document.getElementById('fadecontentreview').style.display='none';
		 	 },complete: function (){
	             hideProgressBar();
	         	 document.getElementById('lightcontentreview').style.display='block';
	        	 document.getElementById('fadecontentreview').style.display='block';
		 	 },success: function(output) {
			 	 if(output!="" && output!="0"){
				 	 $('#lightcontentreview').html(output);
			      }else{
			 		 $('#lightcontentreview').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/></p>');
			      }
	 			}
		  });
}
function fnReviewView(intIndex){
	var varYear = document.getElementById('txtYear').value;
	var varMgtRef = document.getElementById('txtMgtReference').value;
	var varMaSequence = document.getElementById('txtMaSequence'+intIndex).value;
	var queryString='';
	var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
	queryString=queryString+'year='+varYear;
	queryString=queryString+'&mgtReference='+varMgtRef;
	queryString=queryString+'&maSequence='+varMaSequence;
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
    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'reviewMgtDeatils.html?'+queryString,
	 	 type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	 	 async:false,
	 	 beforeSend: function (){
		     showProgressBar();
		  	 document.getElementById('lightcontentreview').style.display='none';
			 document.getElementById('fadecontentreview').style.display='none';
	 	 },complete: function (){
             hideProgressBar();
         	 document.getElementById('lightcontentreview').style.display='block';
        	 document.getElementById('fadecontentreview').style.display='block';
	 	 },success: function(output) {
		 	 if(output!="" && output!="0"){
			 	 $('#lightcontentreview').html(output);
		      }else{
		 		 $('#lightcontentreview').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/></p>');
		      }
 			}
	  });
}
function fnChangeDataType(){
	if($('#lstDataType').val() == 'CA'){
		$('#lstUploadAllowed').val('N');
		$('#lstUploadAllowed').attr('disabled','disabled');
		$('#labelInputAmount').removeAttr('onclick');
		$('#labelInputAmount').css('cursor','default');
		$('#labelInputAmount').css('opacity','0.2');
		$('#gridtableID').attr('disabled','disabled');
	}
	if($('#lstDataType').val() != 'CA' && $('#txtActionTypeTmp').val()=='Clear'){
		$('#lstUploadAllowed').val('-1');
		$('#lstUploadAllowed').removeAttr('disabled');
		$('#labelInputAmount').attr('onclick','fnShowBalances()');
		$('#labelInputAmount').css('cursor','pointer');
		$('#labelInputAmount').css('opacity','1');
		$('#gridtableID').removeAttr('disabled');
	}
}
function fnErrorRecord(){
	var mgtReference = '';
	var year = '';
	if(document.getElementById('txtMgtReference')){
		mgtReference=document.getElementById('txtMgtReference').value;
	}
	if(document.getElementById('txtYear')){
		year=document.getElementById('txtYear').value;
	}
	var queryString='';
	var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
	queryString=queryString+'mgtReference='+mgtReference;
	queryString=queryString+'&year='+year;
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
    document.getElementById('lightcontentSelection').style.display='block';
 	document.getElementById('fadecontentSelection').style.display='block';
 	
     if(ajx_req1){
 	  	ajx_req1.abort();
    	}
 	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'mgtHeaderValidationErrors.html?'+queryString,
 		 	 type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
 		 	 beforeSend: function (){
 			    showProgressBar();
 			    document.getElementById('lightcontentSelection').style.display='none';
 			 	document.getElementById('fadecontentSelection').style.display='none';
 	 	 	 },complete: function (){
 	          	hideProgressBar();
 	            document.getElementById('lightcontentSelection').style.display='block';
 	         	document.getElementById('fadecontentSelection').style.display='block';
 	         	var w=$('#center').parent().width();
 				var aw=(w-586)/2;
 				$('#lightcontentSelection').css('top','5%');
 				$('#lightcontentSelection').css('left',aw);
 				$('#lightcontentSelection').css('right',aw);
 		 		$('#lightcontentSelection').css('width','586px');
 			    $('body').append('<div id="commonOverlay"></div>');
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
function fnClearLegalVehicle(){
	if(!stringHasValue($('#txtLegalVehicle').val()))
		$('#txtLegalVehicleDesc').val("");
}


function fnShowNotes(){
	var varYear = document.getElementById('txtYear').value;
	var varMgtRef = document.getElementById('txtMgtReference').value;
	var varMaNotes = document.getElementById('txtMaNotes').value;
	var varFileName = document.getElementById('txtFileName').value;
	if(!stringHasValue(varYear)){
		showAlert("<message:message code='year' javaScriptEscape='true' />", "<message:message code='alertPleaseEnterValueForYear' javaScriptEscape='true' />", 'error', 'txtYear');		
		return;
	}
	if(!stringHasValue(varMgtRef)){
		showAlert("<message:message code='mgtReference' javaScriptEscape='true' />", "<message:message code='alertMgtReference' javaScriptEscape='true' />", 'error', 'txtMgtReference');
		return;
	}
	
	var queryString='';
    var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
	queryString=queryString+'year='+varYear;
	queryString=queryString+'&mgtReference='+varMgtRef;
	queryString=queryString+'&maNotes='+varMaNotes;
	queryString=queryString+'&fileName='+varFileName;
	queryString=queryString+'&csrfPreventionSalt='+saltToken;
     if(ajx_req1){
	  	ajx_req1.abort();
   	}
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
    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'mgtNotesAndAttachments.html?',
	 	 type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	 	 data :queryString,
	 	 beforeSend: function (){
		    showProgressBar();
		    document.getElementById('lightcontentSelection').style.display='none';
		 	document.getElementById('fadecontentSelection').style.display='none';
 	 	 },complete: function (){
          	hideProgressBar();
            document.getElementById('lightcontentSelection').style.display='block';
         	document.getElementById('fadecontentSelection').style.display='block';
        	 var w=$('#center').parent().width();
			 var aw=(w-586)/2;
			 $('#lightcontentSelection').css('top','5%');
			 $('#lightcontentSelection').css('left',aw);
			 $('#lightcontentSelection').css('right',aw);
	 		 $('#lightcontentSelection').css('width','586px');
	 		 
		    $('body').append('<div id="commonOverlay"></div>');
 	 	 }, success: function(output) {
		 	 if(output!="" && output!="0"){
			 	 $('#lightcontentSelection').html(output);
		      }else{
		 		 $('#lightcontentSelection').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/></p>');
		      }
 			}
	  });
}

$(document).ready(function(){
	var cenH=$('#center').parent().height();
	 
	 var mvH=0;
	 var pagH=0;
	 var disTabH=0;
	 var tabH=0;
	 var actH=0;
	 var gridTabH=0;
	 
		 if($('#tableID').length>0){
		  tabH=$('#tableID').height()+22;
		 }
		 if($('#divMakerVerifierInner').length>0){
		  mvH=$('#divMakerVerifierInner').height();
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
		"scrollY":"auto",
		"paging": false,
		"searching": false,
		"info": false,
		"ordering": false,
		"destroy": false,
		"bAutoWidth": false,
		"sScrollX": "100%",
	    "sScrollXInner": "150%",
        "columns": [
                  { width: "2%" },
                  { width: "5%" },
                  { width: "9%" },
                  { width: "10%" },
                  { width: "10%" },
                  { width: "10%" },
                  { width: "8%" },
                  { width: "8%" },
                  { width: "6%" },
                  { width: "6%" },
                  { width: "6%" },
                  { width: "12%" },
                  { width: "4%" },
                  { width: "9%" },
                  { width: "9%" }
              ]
	     });
	if($('#gridtableID_wrapper')){
		  gridTabH=$('#gridtableID_wrapper').height();
	 }	
	 	table.fnAdjustColumnSizing(false);
		var t = setTimeout(function () { table.fnAdjustColumnSizing(false);}, 100);

		var dataH1=cenH - (mvH)+"px"; 
		$('#mainDiv').css('height',dataH1);
	 
	  if($('.dataTables_scrollBody').length>0){
  	// $('.dataTables_scrollBody').css('overflow-y','hidden');
		// $('.dataTables_scrollBody').css('overflow-x','auto');
   }
	 $(window).resize( function () {
			table.fnAdjustColumnSizing(false);
			var t = setTimeout(function () { table.fnAdjustColumnSizing(false);}, 100);
  });
	 if(actionType == 'QueryResults' && $('#lstDataType').val() == 'CA'){
		 document.getElementById('addRowGrid').style.display='none';
	 }
});

</script>
<div id="mainDiv">
	<form method="POST" name="frmMgtHeaders" id="frmMgtHeaders">
	<input type="hidden" name="MainPageInternalStatus" id="txtMainPageInternalStatus" value="<%=mgtHeadersVb.getInternalStatus() %>"/>
	<input type="hidden" name="MainPageCurrentPage" id="txtMainPageCurrentPage" value="<%=mgtHeadersVb.getCurrentPage() %>"/>
	<input type="hidden" name="MainPageTotalRows" id="txtMainPageTotalRows" value="<%=mgtHeadersVb.getTotalRows() %>"/>
	<input type="hidden" name="txtRecodCount" value="<%=intRecCount%>"/>
	<input type="hidden" name="isPagination" id="isPagination" value="false"/>
	<input type= "hidden" name="htxtDetails" value="<%=intRecCount == 0 ? 1: intRecCount%>">
	<input type="hidden" id="idPreviousActionType" name="previousActionType"/>
	<input type="hidden" id="txtCountOfAuthorizedBalances" name="countOfAuthorizedBalances" value="<%=mgtHeadersVb.getCountOfAuthorizedBalances()%>"/>
	<input type="hidden" id="txtTotalBalancesCount" name="totalBalancesCount" value="<%=mgtHeadersVb.getTotalBalancesCount()%>"/>
	<input type="hidden" id="txtTotalDetailsCount" name="totalDetailsCount" value="<%=mgtHeadersVb.getTotalDetailsCount()%>"/>
	<input type="hidden" id="txtCountUnauthorizedDetails" name="countUnauthorizedDetails" value="<%=mgtHeadersVb.getCountUnauthorizedDetails()%>"/>
	<input type="hidden" id="txtCountUnAuthDetailsBySessionUser" name="countUnAuthDetailsBySessionUser" value="<%=mgtHeadersVb.getCountUnAuthDetailsBySessionUser()%>"/>
	<input type="hidden" id="txtCountOfBalancesByMaker" name="countOfBalancesByMaker" value="<%=mgtHeadersVb.getCountOfBalancesByMaker()%>"/>
	<input type="hidden" id="txtCountOfUnauthorizedBalances" name="countOfUnauthorizedBalances" value="<%=mgtHeadersVb.getCountOfUnauthorizedBalances()%>"/>
	<input type="hidden" id="lstRecordIndicator" name="recordIndicator" value="<%=mgtHeadersVb.getRecordIndicator()%>"/>
	<input type="hidden" name="warningsProcessed" id="htxtWarningsProcessed" value=""/>
	<input type="hidden" id="txtActionTypeTmp" value="<%=actionType%>"/>
	<input type="hidden" name="maker" value="<%=mgtHeadersVb.getMaker()%>"/>
	<input type="hidden" name="verifier" value="<%=mgtHeadersVb.getVerifier()%>"/>
	<input type="hidden" name="dateCreation" value="<%=mgtHeadersVb.getDateCreation()%>"/>
	<input type="hidden" name="dateLastModified" value="<%=mgtHeadersVb.getDateLastModified()%>"/>
	<input type="hidden" name="month" id="txtMonth" value="<%=mgtHeadersVb.getMonth()%>"/>
	<input type="hidden" id="showPrvMonthWar" name="showPrvMonthWar" value="false"/>
		<input type="hidden" name="csrfPreventionSalt" id="txtCsrfPreventionSalt" value="<c:out value='${csrfPreventionSalt}'/>"/>

  <table width="100%" cellspacing="0" cellpadding="0" border="0" id="tableID" contenteditable="false">
	<tr>
		<td nowrap><message:message code="status" /></td>
		<td>
			<select class='chosen-select'  name="mgtHeadersStatus" id="lstMgtHeadersStatus" style="width:308px;">
			<option value="-1"><message:message code="select" /></option>
			<% for (NumSubTabVb numSubTabVb : statusAC){
			if (mgtHeadersVb.getMgtHeadersStatus() == numSubTabVb.getNumSubTab()){%>
				<option Selected value = "<%=numSubTabVb.getNumSubTab()%>" >  <%=numSubTabVb.getDescription().trim()%></option>
			<%}else{%>
				<option value = "<%=numSubTabVb.getNumSubTab()%>" >  <%=numSubTabVb.getDescription().trim()%></option>
			<%}}%>
			</select>
			<%if(mgtHeadersVb.getMgtHeadersStatus()==20 && "Validate".equalsIgnoreCase(actionType)){%>
				&nbsp;<a onclick="fnErrorRecord()" style="color: red;text-decoration: underline;cursor: pointer; font-weight: bold;"><message:message code="errors"/></a>
			<%}%>
			<%if("W".equalsIgnoreCase(strSeverity) && "Approve".equalsIgnoreCase(actionType)){%>
				&nbsp;<a onclick="fnErrorRecord()" style="color: red;text-decoration: underline;cursor: pointer; font-weight: bold;"><message:message code="errors"/></a>
			<%}%>			
			<%if("W".equalsIgnoreCase(strSeverity)  && "Approve".equalsIgnoreCase(actionType)){%>
				&nbsp;<input type="button" name="Proceed" Value="Proceed" class="msgButton" style="text-align:center" onClick="fnAuthorizeProceed()"/>
			<%}%>			
			
		</td>
	</tr>
	<tr>
		<td id="tdID"><message:message code="year" />&nbsp;<span style="color:red;">*</span></td>
		<td id="tdID">
			<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="year" style="width: 300px;text-align: right;"
			maxlength="4" id="txtYear" value="<%=mgtHeadersVb.getYear()%>" onkeypress="return blockNonNumbers(this, event, false, false);" onKeyUp="blockNonNumbers(this, event, false, false);" 
			onBlur="fnIntDec(event, this);">
		</td>
		<td id="tdID"><message:message code="managementReference" />&nbsp;<span style="color:red;">*</span></td>
		<td id="tdID">
			<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="mgtReference" style="width: 300px;"
			maxlength="8" id="txtMgtReference" value="<%=mgtHeadersVb.getMgtReference()%>" onkeypress="return blockNonNumbers(this, event, false, false);" onKeyUp="blockNonNumbers(this, event, false, false);" 
			onBlur="fnOnlyInt(event, this);">
		</td>
	</tr>
	<tr>
		<td id="tdID"><message:message code="description" /></td>
		<td id="tdID">
			<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="maDescription" style="width: 300px;text-align: left;"
			id="txtMaDescription" value="<%=mgtHeadersVb.getMaDescription()%>" maxlength="45">
		</td>
		<td colspan="2">
			<label style="color: blue;cursor: pointer; font-weight: bold; text-decoration: underline;" onclick="fnShowNotes()"><message:message code="notesAndAttachment"/></label>
			<input type="hidden" name="maNotes" id="txtMaNotes" value="<%=mgtHeadersVb.getMaNotes()%>">
			<input type="hidden" name="fileName" id="txtFileName" value="<%=mgtHeadersVb.getFileName()%>">
		</td>
	</tr>
	<tr>
		<td id="tdID"><message:message code="currency" /></td>
		<td id="tdID">
			<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="currency" style="width: 300px; text-transform: uppercase" 
			maxlength="3" id="txtCurrency" value="<%=mgtHeadersVb.getCurrency()%>" onkeyup="return fnEnterOnlyAlpha(event,this);" onkeypress="return fnEnterOnlyAlpha(event,this);" 
			onBlur="return fnEnterOnlyAlpha(event, this);">
			<img id="imgCurrency" src="images/nav_screen_23.png" class='magimg' style="cursor: pointer;" onclick="fnCurrency('txtCurrency', '', '<message:message code='currency' />')"/>
		</td>
		<td id="tdID"><message:message code="batchSequence" /></td>
		<td id="tdID">
				<select class='chosen-select'  name="batchSequence" id="lstBatchSequence" style="width:308px;">
				<option value="-1"><message:message code="select" /></option>
				<% for (NumSubTabVb numSubTabVb : batchSequenceAC){
				if(mgtHeadersVb.getBatchSequence()!=null)
					if (mgtHeadersVb.getBatchSequence() == numSubTabVb.getNumSubTab()){%>
						<option Selected value = "<%=numSubTabVb.getNumSubTab()%>" >  <%=numSubTabVb.getDescription().trim()%></option>
					<%}else{%>
						<option value = "<%=numSubTabVb.getNumSubTab()%>" >  <%=numSubTabVb.getDescription().trim()%></option>
					<%}}%>
				</select>
		</td>
	</tr>
	<tr>
		<td id="tdID"><message:message code="dataType" /></td>
		<td id="tdID">
				<select class='chosen-select' onchange="fnChangeDataType()" name="dataType" id="lstDataType" style="width:308px;">
				<option value="-1"><message:message code="select" /></option>
				<% for (AlphaSubTabVb alphaSubTabVb : dataTypeAC){
				if (mgtHeadersVb.getDataType().equalsIgnoreCase(alphaSubTabVb.getAlphaSubTab())){%>
					<option Selected value = "<%=alphaSubTabVb.getAlphaSubTab()%>" >  <%=alphaSubTabVb.getDescription().trim()%></option>
				<%}else{%>
					<option value = "<%=alphaSubTabVb.getAlphaSubTab()%>" >  <%=alphaSubTabVb.getDescription().trim()%></option>
				<%}}%>
				</select>
		</td>
		<td id="tdID"><message:message code="reasonCode"/></td>
		<td id="tdID">
				<select class='chosen-select'  name="maReasonCode" id="lstMaReasonCode" style="width:308px;">
				<option value="-1"><message:message code="select" /></option>
				<% for (NumSubTabVb numSubTabVb : reasonCodeAC){
				if (mgtHeadersVb.getMaReasonCode() == numSubTabVb.getNumSubTab()){%>
					<option Selected value = "<%=numSubTabVb.getNumSubTab()%>" >  <%=numSubTabVb.getDescription().trim()%></option>
				<%}else{%>
					<option value = "<%=numSubTabVb.getNumSubTab()%>" >  <%=numSubTabVb.getDescription().trim()%></option>
				<%}}%>
				</select>
		</td>
	</tr>
	<tr>
		<td id="tdID"><message:message code="legalVehicle" /></td>
		<td id="tdID">
			<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="legalVehicle" style="width: 300px;"
			maxlength="5" id="txtLegalVehicle" value="<%=mgtHeadersVb.getLegalVehicle()%>" onkeypress="return blockNonNumbers(this, event, false, false);" onKeyUp="blockNonNumbers(this, event, false, false);"
			onBlur="fnOnlyInt(event, this);fnClearLegalVehicle();">
			<img src="images/nav_screen_23.png" class='magimg' id='imgParentLv' onclick="fnLegalVehicle('txtLegalVehicle', 'txtLegalVehicleDesc', '<message:message code='legalVehicle' />')"/>				
		</td>
		<td id="tdID"><message:message code="description" /></td>
		<td id="tdID">
			<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="legalVehicleDesc" style="width: 300px;"
			id="txtLegalVehicleDesc" value="<%=mgtHeadersVb.getLegalVehicleDesc()%>" readonly="readonly">
		</td>			
	</tr>
	<tr>
		<td id="tdID"><message:message code="source" /></td>
		<td id="tdID">
			<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="maSource" style="width: 300px;text-align: left;"
			id="txtMaSource" value="<%=mgtHeadersVb.getMaSource()%>" maxlength="30">
		</td>
		<td id="tdID"><message:message code="uploadAllowed" /></td>
		<td id="tdID">
				<select class='chosen-select'  name="uploadAllowed" id="lstUploadAllowed" style="width:308px;">
				<option	value="-1"><message:message code="select" /></option>
				<option 
				<% if("Y".equalsIgnoreCase(mgtHeadersVb.getUploadAllowed())){%> 
				Selected 
				<%}%> 
				value="Y">Yes</option>
	         	<option 
	         	<% if("N".equalsIgnoreCase(mgtHeadersVb.getUploadAllowed())){%> 
	         	Selected <% 
	         	}%>
	         	value="N">No</option>
				</select>
		</td>			
	</tr>
	<tr>
		<td id="tdID"><message:message code="userResponsible" /></td>
		<td id="tdID">
			<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="userResponsibility" style="width: 300px;text-align:right"
			maxlength="6" id="txtUserResponsibility" value="<%=mgtHeadersVb.getUserResponsibility() == null ? "" : mgtHeadersVb.getUserResponsibility()%>" onkeypress="return blockNonNumbers(this, event, false, false);" onKeyUp="blockNonNumbers(this, event, false, false);" 
			onBlur="fnClearDescription();">
			<img src="images/nav_screen_23.png" class='magimg' id='imgUserResponsible' onclick="fnUsers('txtUserResponsibility','txtUserDesc', '<message:message code='userResponsible' />')"/>				
		</td>
		
		<td id="tdID"><message:message code="description" /></td>
		<td id="tdID">
			<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="userDesc" style="width: 300px;"
			id="txtUserDesc" value="<%=mgtHeadersVb.getUserDesc()%>" readonly="readonly">
		</td>			
	</tr>
	<tr>
		<td id="tdID" nowrap><message:message code="mgtDetails"/></td>
		<td id="tdID" nowrap style="padding-top:10px;padding-bottom:10px;">
	      <div align="center" id="imgSelectionCriteria" style="width: 15px;padding-top:10px;" >
			<label class="msgButton" id="labelInputAmount" onclick="fnShowBalances()"><message:message code="inputAmount" /></label>
	      </div>
	    </td>
	</table>

	   	<table class="display" id="gridtableID">
            <thead>
                <tr>
				<th class="ui-state-default" nowrap><input class=checkbox type="checkbox" name="chkAll" id="chkAll" onClick="javascript:fnCheckAll('chkAll')"/></th>
				<th style="width: 6%" class="ui-state-default" nowrap><message:message code="sequence"/>&nbsp;<font color="#FF0000">*</font></th>
		        <th style="width: 8%" class="ui-state-default" nowrap><message:message code="ContractId" /></th>
		        <th style="width: 10%" class="ui-state-default" nowrap><message:message code="customerId" /></th>
		        <th style="width: 10%" class="ui-state-default" nowrap><message:message code="visionOUC" /></th>
		        <th style="width: 10%" class="ui-state-default" nowrap><message:message code="visionSBU" /></th>
		        <th style="width: 8%" class="ui-state-default" nowrap><message:message code="mrlLine" /></th>
		        <th style="width: 8%" class="ui-state-default" nowrap><message:message code="product" /></th>
		        <th style="width: 6%" class="ui-state-default" nowrap><message:message code="misCurrency" /></th>
		        <th style="width: 6%" class="ui-state-default" nowrap><message:message code="country" /></th>
		        <th style="width: 6%" class="ui-state-default" nowrap><message:message code="leBook" /></th>
		        <th style="width: 12%" class="ui-state-default" nowrap><message:message code="accountOfficer" /></th>
		        <th style="width: 4%" class="ui-state-default" nowrap><message:message code="offsetSeq" /></th>  
		        <th style="width: 9%" class="ui-state-default" nowrap><message:message code="maker" /></th>
		        <th style="width: 9%" class="ui-state-default" nowrap><message:message code="review" /></th>
                </tr>
            </thead>
			<tbody></tbody>
		</table>
<script>
hideProgressBar();
<%if (actionType.equalsIgnoreCase("Clear") == false && mgtDetails.size() > 0 ){%>
	document.frmMgtHeaders.htxtDetails.value = <%=mgtDetails.size()%>
	<%int intidx = 0;
	for(MgtDetailsVb mgtDetailsVb : mgtDetails){
		if(intidx >0){ %> 
			<%-- changeAddImage('<%=intidx-1%>'); --%> 
		<%}%>
		<%if(mgtDetailsVb.getRecordIndicator() == 1){
			if("S".equalsIgnoreCase(strSeverity) && !"QueryResults".equalsIgnoreCase(actionType)){%>
				addControls(<%=intidx%>,false,false);
			<%}else{%>
				addControls(<%=intidx%>,true,addProfile);
			<%}%>
		<%}else{%>
			addControls(<%=intidx%>,false,addProfile);
		<%}
			if (mgtDetailsVb.isChecked()){ %>
        	document.getElementById("chk" + <%=intidx%>).checked = true;
         <%}%>
			document.getElementById("txtMaSequence"+<%=intidx%>).value = "<%=mgtDetailsVb.getMaSequence() %>";
			document.getElementById("txtContractId"+<%=intidx%>).value = "<%=mgtDetailsVb.getContractId()%>";
			document.getElementById("txtCustomerId"+<%=intidx%>).value = "<%=mgtDetailsVb.getCustomerId()%>";
			document.getElementById("txtVisionOuc"+<%=intidx%>).value = "<%=mgtDetailsVb.getVisionOuc()%>";
			document.getElementById("lstVisionSbu"+<%=intidx%>).value = "<%=mgtDetailsVb.getVisionSbu()%>";
			document.getElementById("txtMrlLine"+<%=intidx%>).value = "<%=mgtDetailsVb.getMrlLine()%>";
			document.getElementById("txtProduct"+<%=intidx%>).value = "<%=mgtDetailsVb.getProduct()%>";
			document.getElementById("txtMisCurrency"+<%=intidx%>).value = "<%=mgtDetailsVb.getMisCurrency()%>";
			document.getElementById("txtCountry"+<%=intidx%>).value = "<%=mgtDetailsVb.getCountry()%>";
			document.getElementById("txtLeBook"+<%=intidx%>).value = "<%=mgtDetailsVb.getLeBook()%>";
			document.getElementById("txtAccountOfficer"+<%=intidx%>).value = "<%=mgtDetailsVb.getAccountOfficer()%>";
			document.getElementById("htxtnewflag"+<%=intidx%>).value = "<%=mgtDetailsVb.isNewRecord()%>";
			document.getElementById("txtOffsetSequence"+<%=intidx%>).value = "<%=mgtDetailsVb.getOffsetSequence() == null? "" : mgtDetailsVb.getOffsetSequence()%>";
     		document.getElementById("htxtDateLastModified"+<%=intidx%>).value = "<%=mgtDetailsVb.getDateLastModified()%>";
     		document.getElementById("txtMaker" + <%=intidx%>).innerHTML = "<%=mgtDetailsVb.getMaker()!=0?""+mgtDetailsVb.getMaker():""%>";
     		document.getElementById("htxtDateCreated"+<%=intidx%>).value = "<%=mgtDetailsVb.getDateCreation()%>";
			document.getElementById("htxtMaker" + <%=intidx%>).value =  "<%=mgtDetailsVb.getMaker()!=0?""+mgtDetailsVb.getMaker():""%>";
			document.getElementById("htxtVerifier" + <%=intidx%>).value = "<%=mgtDetailsVb.getVerifier()!=0?""+mgtDetailsVb.getVerifier():""%>";

			document.getElementById("txtMaInputType"+<%=intidx%>).value = "<%=mgtDetailsVb.getMaInputType()%>";

			document.getElementById("htxtContractId"+<%=intidx%>).value = "<%=mgtDetailsVb.getContractId()%>";
			document.getElementById("htxtCustomerId"+<%=intidx%>).value = "<%=mgtDetailsVb.getCustomerId()%>";
			document.getElementById("htxtVisionOuc"+<%=intidx%>).value = "<%=mgtDetailsVb.getVisionOuc()%>";
			document.getElementById("hlstVisionSbu"+<%=intidx%>).value = "<%=mgtDetailsVb.getVisionSbu()%>";
			document.getElementById("htxtMrlLine"+<%=intidx%>).value = "<%=mgtDetailsVb.getMrlLine()%>";
			document.getElementById("htxtProduct"+<%=intidx%>).value = "<%=mgtDetailsVb.getProduct()%>";
			document.getElementById("htxtMisCurrency"+<%=intidx%>).value = "<%=mgtDetailsVb.getMisCurrency()%>";
			document.getElementById("htxtCountry"+<%=intidx%>).value = "<%=mgtDetailsVb.getCountry()%>";
			document.getElementById("htxtLeBook"+<%=intidx%>).value = "<%=mgtDetailsVb.getLeBook()%>";
			document.getElementById("htxtAccountOfficer"+<%=intidx%>).value = "<%=mgtDetailsVb.getAccountOfficer()%>";
			document.getElementById("htxtOffsetSequence"+<%=intidx%>).value = "<%=mgtDetailsVb.getOffsetSequence() == null? "" : mgtDetailsVb.getOffsetSequence()%>";			
	<%intidx++;
	}
	if(intRecCount < 20){
		for(intRecCount=intRecCount+1;intRecCount<21;intRecCount++){
		%>
		$('#gridtableID > tbody').append('<tr id="<%=intRecCount-1%>" <%if(intRecCount%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>><td align="center">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td></tr>');
	<%}}
}else {%>
	createControls(20, addProfile);
<%}%>
</script>
<div width="100%" id="divMakerVerifier">
	<div id="addRowGrid">
		<a href="#" title="Add Row" onclick="javascript:fnExtraRecAdder(this);" class="msgButton" style="text-decoration:none;margin:0px !important;border-radius:0px !important;"><message:message code="addRow"/></a>
	</div>
	
<%if (intRecCount >= 1  && !"F".equalsIgnoreCase(strSeverity)){%>
 	<hr id="hrcol">
 	<table style="font-family:Arial;font-weight:bold;" border="0" width="100%" cellspacing=0 >
   	<tr>
    	<td width="90%" style="visibility: visible;color:#000;" >&nbsp;&nbsp;
     	<message:message code="displayingRecords" /> <%=displayMessage%> <message:message code="to" /> <%=dispMsgTot%> <message:message code="of" /> <%=rowsCount%>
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
</form>
</div>
	<%if (!"Clear".equalsIgnoreCase(actionType) && !"F".equalsIgnoreCase(actionType)){%>
		<div id="divMakerVerifier1">
 		<div id="divMakerVerifierInner">
	  		<table border="0"  cellpadding="0" cellspacing="0"  id="makerTable1" width="98%">
					<tr style="background-color: #C9D8EB;">
						<td nowrap width="43.3%" style="padding-left:10px;padding-top:3px;padding-bottom:3px;">
							<b><message:message code="maker"/>&nbsp;&nbsp;&nbsp;:&nbsp;&nbsp;</b>
							<% if (mgtHeadersVb.getMaker() != 0){%> <%=mgtHeadersVb.getMaker()%> 
							<input type="hidden" name="htxtmainverifier" value="<%=mgtHeadersVb.getMaker()%>"/><%}%>					
						</td>
						<td nowrap width="33.3%" style="padding-top:3px;padding-bottom:3px;">
							<b><message:message code="name"/>&nbsp;:&nbsp;&nbsp;</b>
							<% if (mgtHeadersVb.getMaker() != 0){%> <%=mgtHeadersVb.getMakerName()%> <%}%>
							<input type="hidden" name="makerName" value="<%=mgtHeadersVb.getMakerName()%>"/>
						</td>
						<td nowrap style="float: right;padding-top:3px;padding-bottom:3px; padding-right: 10px;">
							<div style="width:190px;text-align: left;">
								<b><message:message code="dateCreated"/>&nbsp;&nbsp;:&nbsp;&nbsp;</b>
								<%=mgtHeadersVb.getDateCreation()%>
								<input type="hidden" name="dateCreation" value="<%=mgtHeadersVb.getDateCreation()%>"/>
							</div>
						</td>
					</tr>
			</table>
			<table border="0"  cellpadding="0" cellspacing="0"  id="makerTable1" width="98%">
					<tr style="background-color: #C9D8EB;">
					<td nowrap width="43.3%" style="padding-left:10px;padding-top:3px;padding-bottom:3px;">
						<b><message:message code="verifier" />&nbsp;:&nbsp;&nbsp;</b>
						<%if (mgtHeadersVb.getVerifier() != 0){%> <%=mgtHeadersVb.getVerifier()%> 
						<input type="hidden" name="htxtmainverifier" value="<%=mgtHeadersVb.getVerifier()%>"/><%}%>					
					</td>
					<td nowrap width="33.3%" style="padding-top:3px;padding-bottom:3px;">
						<b><message:message code="name" />&nbsp;:&nbsp;&nbsp;</b>
						<% if (mgtHeadersVb.getVerifier() != 0){%> <%=mgtHeadersVb.getVerifierName()%> <%}%>
						<input type="hidden" name="verifierName" value="<%=mgtHeadersVb.getVerifierName()%>"/>
					</td>
					<td nowrap style="float: right;padding-top:3px;padding-bottom:3px; padding-right: 10px;">
						<div style="width:190px;text-align: left;">
							<b><message:message code="dateModified" />&nbsp;:&nbsp;&nbsp;</b>
							<%=mgtHeadersVb.getDateLastModified()%>
							<input type="hidden" name="dateLastModified" value="<%=mgtHeadersVb.getDateLastModified()%>"/>
						</div>
					</td>
					</tr>
			</table>
	</div>
	</div>
<%}%>
<% if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length() > 0){
	if("F".equalsIgnoreCase(strSeverity) || "W".equalsIgnoreCase(strSeverity)){%>
		<script>
			actionType = '<%=mgtHeadersVb.getPreviousActionType()%>';
			showAlert("<message:message code='error' javaScriptEscape='true' />", "<%=strResult%>", 'error', '');
		</script>	
<%}else if("S".equalsIgnoreCase(strSeverity)){%>
		<script>
			document.frmMgtHeaders.txtMainPageTotalRows.value = 0;
			showAlert("<message:message code='success' javaScriptEscape='true' />", "<%=strResult%>", '', '');
			document.getElementById("divMakerVerifier").style.display='none';
		</script>
		<%if(!"QueryResults".equalsIgnoreCase(actionType) && !"Validate".equalsIgnoreCase(actionType) ){%>
		<script>		
			enableFormItems(true);
		</script>
<%}}}
if("QueryResults".equalsIgnoreCase(actionType) || "Validate".equalsIgnoreCase(actionType)){ %>
<script type="text/javaScript">
	disableKeyFields(true);
	if(document.getElementById("lstMgtHeadersStatus").value == 40 &&  document.getElementById("lstDataType").value == "CA")
		disableAllFields();
</script>
<%}%>
<script type="text/javascript">
	document.getElementById('idPreviousActionType').value = actionType;
	fnChangeDataType();
</script>
	<div id="lightcontentreview" class="white_overlaycontentreview" style="z-index:50;">
		<div class="wowwindow-controlbar">
			<div onclick="lightclosereview();" title="<message:message code="clickToClose"/>" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
			<span class="wowwindow-title"><message:message code="mgtHeaders" />&nbsp;&nbsp; <message:message code='review' /></span>
		</div>
		<div class="slidingDivreview" style="display: block;background-color:#000;height:500px;width:560px;">
		</div>
	</div>
		<div id="fadecontentreview" class="black_overlaycontentreview"></div>
<div id="lightcontent" class="white_overlaycontent">
	<div class="wowwindow-controlbar">
		<div onclick="lightclose();" title="<message:message code="clickToClose"/>" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
		<div id="show_hide" title="<message:message code="clickToMinimize"/>" style="margin-top:5px;cursor:pointer;" class="x-tool x-tool-toggle "></div>
		<span class="wowwindow-title"><message:message code="mgtHeaders" />&nbsp;&nbsp; <message:message code="query" /></span>
	</div>
	<div class="slidingDiv" style="display: block;background-color:#000;height:500px;width:560px;">
	</div>
</div>
<div id="fadecontent" class="black_overlaycontent"></div>
<div id="lightcontentSelection" class="white_overlaycontentreviewselection" style="border:3px solid #34549A !important;left: 24%;width:45%;">
	<div class="wowwindow-controlbar">
		<div onclick="lightclosereview();" title="<message:message code="clickToClose"/>"
			style="cursor: pointer; background-position: 0px 0px !important; margin-top: 5px;"
			class="x-tool x-tool-toggle x-tool-collapse-west"></div>
		<span class="wowwindow-title"><message:message code="mgtBalances" /></span>
	</div>
	<div class="slidingDivSelection"
		style="display: block; background-color: #000; height: 400px; width: 560px; border-bottom-width: 3px !important;">
	</div>
</div>
<div id="fadecontentSelection" class="black_overlaycontentselection"></div>
<%if(queryPopupLength > 2){ %>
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
<style type="text/css">
 	.msgButton{
 	background: linear-gradient(#32b3e5, #23a0cc) repeat scroll 0 0 transparent;
 	filter: progid:DXImageTransform.Microsoft.Gradient(startColorstr='#32b3e5', endColorstr='#23a0cc');
    border: 1px solid #afafaf;
    border-radius: 5px;
    color: #ffffff !important;
    cursor: pointer;
    font-family: Arial;
    font-size: 12px;
    font-weight: bold;
    margin: 2px;
    padding: 5px 10px;
    background-color: #32b3e5;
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
</script>