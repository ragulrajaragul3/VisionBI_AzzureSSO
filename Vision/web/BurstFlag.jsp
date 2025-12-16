<%@page import="com.vision.util.CommonUtils"%>
<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@page import="com.vision.util.ValidationUtil"%>
<%@include file="taglib_includes.jsp"%>
<%@include file="MagnifierFunction.jsp"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@page import="com.vision.util.Constants"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@page import="com.vision.vb.BurstFlagVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<link href="css/ui.fancytree.css" rel="stylesheet"></link>
<script type="text/javascript" src="js/StringUtils.js"></script>
<link href="css/jquery.cleditor.css" rel="stylesheet" type="text/css" />
<link href="css/Site.css" rel="stylesheet" type="text/css" />
<%@ page errorPage="error.jsp" session="true"
	import="com.*, java.util.*, java.text.*"%>
<%	/* JSP Variables Initialisation */
	int intRecCount        = 0;
	String strCategory        = "";
  	String actionType         = "Clear";
  	String strResult          = "";
  	String strSeverity        = "";
  	int Ctr                   = 0;
  	int Ctr2                  = 0;
  	int pageSize = 20;
  	HttpSession httpses       = request.getSession();
  	ArrayList<BurstFlagVb> burstFlagList     = null;
  	String strMakerName       = "";
	String strVerifierName    = "";
	NumSubTabVb vObjNumTab   = null;
	BurstFlagVb vObjMain = null;
	BurstFlagVb promptIdsVb = new BurstFlagVb();
	ExceptionCode exceptionCode = null;
	ArrayList<NumSubTabVb> BurstArrayC = null;
	ArrayList<NumSubTabVb> recordIArrayC = null;
	ArrayList<AlphaSubTabVb> emailStatusC = null;
	
	int queryPopupLength = -1;
	if(session.getAttribute("QueryPopupResult")!=null){
		String listResult =(String) session.getAttribute("QueryPopupResult");
		queryPopupLength = Integer.parseInt(listResult);
	}	
	if(httpses.getAttribute("pageLoadValues") != null){
		List list = (ArrayList)httpses.getAttribute("pageLoadValues");	
		if (list != null && list.size()>0){
			BurstArrayC = (ArrayList) list.get(0);
			recordIArrayC = (ArrayList) list.get(1);
			emailStatusC = (ArrayList) list.get(2);
		}
	}
	if("Clear".equalsIgnoreCase(actionType)){
		burstFlagList = new ArrayList();
		vObjMain = new BurstFlagVb();
		burstFlagList.add(vObjMain);
	}
	if(request.getAttribute("QueryResults") != null){
		List queryList = (ArrayList)request.getAttribute("QueryResults");
		actionType = (String)queryList.get(0);
		exceptionCode = (ExceptionCode)queryList.get(1);
		vObjMain = (BurstFlagVb)exceptionCode.getOtherInfo();
		if(exceptionCode.getErrorCode() == 1){
			strSeverity = "S";
			burstFlagList = (ArrayList)exceptionCode.getResponse(); 
		}else{
			strSeverity = "F";
			strResult = exceptionCode.getErrorMsg(); 
		}
		intRecCount = burstFlagList.size();
	}
	if(request.getAttribute("PromptIdResult") != null){
		List promptId = (ArrayList)request.getAttribute("PromptIdResult");
		promptIdsVb = (BurstFlagVb)promptId.get(0);
		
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
		vObjMain = (BurstFlagVb)exceptionCode.getOtherInfo();
		actionType = exceptionCode.getActionType();
		burstFlagList = (ArrayList)exceptionCode.getResponse();
		intRecCount = burstFlagList.size();
	}
	
	String strLastMove     = "";
	int intDisplaySize     = Constants.PAGE_DISPLAY_SIZE;
	int intPreviousCount   = 0;
	int intNextCount       = 0;
	long totalRows = vObjMain.getTotalRows();
	int index = (vObjMain.getInternalStatus()==0 ? 1: vObjMain.getInternalStatus());
	ResourceBundle rsb = CommonUtils.getResourceManger();
 	String displayMessage = (((index-1) * pageSize) +1)+"    "+ CommonUtils.getErrorMsg("to ",rsb) +"    "+ ((index * pageSize) > vObjMain.getTotalRows() ? vObjMain.getTotalRows() : (index * pageSize)) +"    "+ CommonUtils.getErrorMsg("of ",rsb) +"    "+ vObjMain.getTotalRows();
%>
<script type="text/javascript" src="js/jquery.dataTables.js"></script>
<script src="js/jquery.fancytree-all.js"></script>
<script src="js/dataTables.fixedColumns.min.js"></script>
<script src="FusionCharts/FusionCharts.js"></script>

<script>
actionSeverity = '<%=strSeverity%>';
screenVerificationReqd = false;
actionType = '<%=actionType%>';
var varPromptId1 = '<%=promptIdsVb.getPromptvalue1()%>';
var varPromptId2 = '<%=promptIdsVb.getPromptvalue2()%>';
var varPromptId3 = '<%=promptIdsVb.getPromptvalue3()%>';
var varPromptId4 = '<%=promptIdsVb.getPromptvalue4()%>';
var varPromptId5 = '<%=promptIdsVb.getPromptvalue5()%>';
var varPromptId6 = '<%=promptIdsVb.getPromptvalue6()%>';

dynamicRowsSize = '<%=burstFlagList.size()%>';
var intInitIndex = <%if(burstFlagList.size()<=0){%>0<%}else{%><%=burstFlagList.size() > intDisplaySize ? intDisplaySize : burstFlagList.size()-1 %><%}%>;
window.history.forward(-1);
function fnUpdateRestrication(){
	if(updateRestriction == "Y"){
		if(stringHasValue(updateRestCountry)){
			//document.frmBurstFlag.txtCountry.value = updateRestCountry;
			//document.frmBurstFlag.txtCountry.disabled = true;
			$("#txtCountry").attr('readonly','readonly');
			$("#imgCountry").removeAttr('onclick');
			$("#imgCountry").css('cursor','default');
		}
		if(stringHasValue(updateRestLeBook)){
			//document.frmBurstFlag.txtLeBook.value = updateRestLeBookDesc;
		    //document.frmBurstFlag.txtLeBook.disabled = true;
			$("#txtLeBook").attr('readonly','readonly');
			$("#imgLeBook").removeAttr('onclick');
			$("#imgLeBook").css('cursor','default');
		}
		/* if(stringHasValue(updateRestBuild)){
			document.frmBurstFlag.txtBuild.value = updateRestBuildDesc;
			document.frmBurstFlag.txtBuild.disabled = true;
			document.frmBurstFlag.txtBuild.disabled = true;
			document.getElementById("imgBuild").style.cursor="";
		} */
	}
}
function disableKeyFields(booleanValue){
	document.frmBurstFlag.txtReportId.disabled = booleanValue;
	document.frmBurstFlag.txtReportDescrption.disabled = booleanValue;
	document.frmBurstFlag.txtBurstId.disabled = booleanValue;
	document.frmBurstFlag.txtBurstIdDesc.disabled = booleanValue;
	for(i=0;i <= intInitIndex; i++){
		document.getElementById("txtSeqNo"+i).disabled = booleanValue;
		document.getElementById("txtEmailstatus"+i).disabled = booleanValue;
		document.getElementById("txthidEmailTo"+i).disabled = booleanValue;
	}
}
function fnSubmitPP(){
	var output=document.getElementById('lightcontentQuery').innerHTML;
	sessionStorage.setItem("popup",output);
	disableKeyFields(false);
	enableFormItems(false);
	document.frmBurstFlag.txtTotalRows.value = 0;
	document.frmBurstFlag.txtInternalStatus.value = 0;
	fnSubmitForm("burstFlagQuery.html","frmBurstFlag");
}
function fnCopy(){
	document.getElementById('idPreviousActionType').value = 'Copy';
	setDynaProfile(dynamicRowsSize,'Copy',screenVerificationReqd,currentMaker, pAdd, pModify, pDelete, pInquiry, pVerification);
	disableKeyFields(false);
	$("#divMakerVerifier > table").css('display','none');
 	$("#divMakerVerifier > hr").css('display','none');
}
var ajx_req1;
function fnQuery(){
	<%if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length()>0){%>
		sessionStorage.removeItem("popup");
		disableKeyFields(false);
		enableFormItems(false);
		document.frmBurstFlag.txtReportId.value = document.getElementById('txtReportId').value;
		document.frmBurstFlag.txtReportDescrption.value = document.getElementById('txtReportDescrption').value;
		document.frmBurstFlag.txtBurstId.value = document.getElementById('txtBurstId').value;
		document.frmBurstFlag.txtBurstIdDesc.value = document.getElementById('txtBurstIdDesc').value;
		document.frmBurstFlag.txtSeqNo.value = document.getElementById('txtSeqNo0').value;
		document.frmBurstFlag.hiddtxtpromptValueOne.value = document.getElementById('hiddtxtpromptValueOne0').value;
		document.frmBurstFlag.hiddtxtpromptValueTwo.value = document.getElementById('hiddtxtpromptValueTwo0').value;
		document.frmBurstFlag.hiddtxtpromptValueThree.value = document.getElementById('hiddtxtpromptValueThree0').value;
		document.frmBurstFlag.hiddtxtpromptValueFour.value = document.getElementById('hiddtxtpromptValueFour0').value;
		document.frmBurstFlag.hiddtxtpromptValueFive.value = document.getElementById('hiddtxtpromptValueFive0').value;
		document.frmBurstFlag.hiddtxtpromptValueSix.value = document.getElementById('hiddtxtpromptValueSix0').value;
		document.frmBurstFlag.hiddtxtpromptValueOneDesc.value = document.getElementById('hiddtxtpromptValueOneDesc0').value;
		document.frmBurstFlag.hiddtxtpromptValueTwoDesc.value = document.getElementById('hiddtxtpromptValueTwoDesc0').value;
		document.frmBurstFlag.hiddtxtpromptValueThreeDesc.value = document.getElementById('hiddtxtpromptValueThreeDesc0').value;
		document.frmBurstFlag.hiddtxtpromptValueFourDesc.value = document.getElementById('hiddtxtpromptValueFourDesc0').value;
		document.frmBurstFlag.hiddtxtpromptValueFiveDesc.value = document.getElementById('hiddtxtpromptValueFiveDesc0').value;
		document.frmBurstFlag.hiddtxtpromptValueSixDesc.value = document.getElementById('hiddtxtpromptValueSixDesc0').value;
		document.frmBurstFlag.txthidEmailTo.value = document.getElementById('txthidEmailTo0').value;
		document.frmBurstFlag.txtEmailstatus.value = document.getElementById('txtEmailstatus0').value;
		document.frmBurstFlag.txthidEmailBody.value = document.getElementById('txthidEmailBody0').value;
		document.frmBurstFlag.lstBurstStatus.value = document.getElementById('lstBurstStatus0').value;
		document.frmBurstFlag.lstRecordIndicator.value = document.getElementById('lstRecordIndicator0').value;
		
		fnSubmitForm("burstFlagQuery.html","frmBurstFlag");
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
	var c=$('#lightcontentQuery').attr('class');
    if(c=='white_overlaycontent ui-draggable expand' || c=='white_overlaycontent ui-draggable expand1' || c=='white_overlaycontent expand' || c=='white_overlaycontent expand1'){
    	$(".slidingDiv").slideToggle();
        $(this).toggleClass("expanded");
       
        if(screen.height<=768){
        	$('.white_overlaycontent').toggleClass("expand1");
        }else{
        	$('.white_overlaycontent').toggleClass("expand");
        }
        $('#lightcontentQuery').removeAttr('style');
        $('#lightcontentQuery').css('display','block');
        $('#lightcontentQuery').css('cursor','move');
        $('#lightcontentQuery').css('z-index','1002');
        var w=$('#center').parent().width();
	 	 var aw=(w-586)/2;
	 	 $('.white_overlaycontent').css('left',aw);
	 	 $('.white_overlaycontent').css('right',aw);
    }
	var queryString='';
	    document.frmBurstFlag.txtReportId.value = document.getElementById('txtReportId').value;
	    document.frmBurstFlag.txtReportDescrption.value = document.getElementById('txtReportDescrption').value;
		document.frmBurstFlag.txtBurstId.value = document.getElementById('txtBurstId').value;
		document.frmBurstFlag.txtBurstIdDesc.value = document.getElementById('txtBurstIdDesc').value;
		document.frmBurstFlag.txtSeqNo.value = document.getElementById('txtSeqNo0').value;
		document.frmBurstFlag.hiddtxtpromptValueOne.value = document.getElementById('hiddtxtpromptValueOne0').value;
		document.frmBurstFlag.hiddtxtpromptValueTwo.value = document.getElementById('hiddtxtpromptValueTwo0').value;
		document.frmBurstFlag.hiddtxtpromptValueThree.value = document.getElementById('hiddtxtpromptValueThree0').value;
		document.frmBurstFlag.hiddtxtpromptValueFour.value = document.getElementById('hiddtxtpromptValueFour0').value;
		document.frmBurstFlag.hiddtxtpromptValueFive.value = document.getElementById('hiddtxtpromptValueFive0').value;
		document.frmBurstFlag.hiddtxtpromptValueSix.value = document.getElementById('hiddtxtpromptValueSix0').value;
		document.frmBurstFlag.hiddtxtpromptValueOneDesc.value = document.getElementById('hiddtxtpromptValueOneDesc0').value;
		document.frmBurstFlag.hiddtxtpromptValueTwoDesc.value = document.getElementById('hiddtxtpromptValueTwoDesc0').value;
		document.frmBurstFlag.hiddtxtpromptValueThreeDesc.value = document.getElementById('hiddtxtpromptValueThreeDesc0').value;
		document.frmBurstFlag.hiddtxtpromptValueFourDesc.value = document.getElementById('hiddtxtpromptValueFourDesc0').value;
		document.frmBurstFlag.hiddtxtpromptValueFiveDesc.value = document.getElementById('hiddtxtpromptValueFiveDesc0').value;
		document.frmBurstFlag.hiddtxtpromptValueSixDesc.value = document.getElementById('hiddtxtpromptValueSixDesc0').value;
		document.frmBurstFlag.txthidEmailTo.value = document.getElementById('txthidEmailTo0').value;
		document.frmBurstFlag.txtEmailstatus.value = document.getElementById('txtEmailstatus0').value;
		document.frmBurstFlag.txthidEmailBody.value = document.getElementById('txthidEmailBody0').value;
		document.frmBurstFlag.lstBurstStatus.value = document.getElementById('lstBurstStatus0').value;
		document.frmBurstFlag.lstRecordIndicator.value = document.getElementById('lstRecordIndicator0').value;
	    queryString = $("#frmBurstFlag").serialize();
    if(ajx_req1){
	  	ajx_req1.abort();
   	}
    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'burstFlagPopup.html?'+queryString,
	 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	 	  beforeSend: function (){
		 		document.getElementById('lightcontentQuery').style.display='none';
		 		document.getElementById('fadecontentQuery').style.display='none';	
				showProgressBar();
	  		}, complete: function (){
	          	hideProgressBar();
	        	document.getElementById('lightcontentQuery').style.display='block';
				document.getElementById('fadecontentQuery').style.display='block';		
	  		},
	 	    success: function(output) {
		 	 if(output!="" && output!="0"){
		 		   sessionStorage.setItem("popup",output);
			 	   $('#lightcontentQuery').html(output);
		      }else{
		 		    $('#lightcontentQuery').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/></p>');
		      }
			}
	  });
}
function fnClear(){
	fnSubmitForm("clearburstFlag.html","frmBurstFlag");
}
function fnValidate(operation){
	if(!stringHasValue(document.getElementById('txtReportId').value)){
		showAlert("<message:message code='reportId' javaScriptEscape='true' />", "<message:message code='alertPleaseSelectValueFor' javaScriptEscape='true' /> <message:message code='reportId' javaScriptEscape='true' />",'error','txtReportId');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtBurstId').value)){
		$.msgBox({
			title:"<message:message code='burstId' javaScriptEscape='true' />",
		    content:"<message:message code='alertPleaseEnterValueFor' javaScriptEscape='true' /> <message:message code='burstId' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('txtBurstId').focus(); }
		});
		return false;
	}
	if(!stringHasValue(document.getElementById('txtBurstIdDesc').value)){
		$.msgBox({
			title:"<message:message code='burstId' javaScriptEscape='true' />",
		    content:"<message:message code='alertPleaseEnterValueFor' javaScriptEscape='true' /> <message:message code='BurstIdDesc' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('txtBurstIdDesc').focus(); }
		});
		return false;
	}
	
	var flag = false;
	var intCount = document.frmBurstFlag.htxtoffset.value;
	for (intidx=0 ; intidx < intCount ; intidx++){
		if(document.getElementById("chk"+intidx).checked){
			flag = true;
			if(!fnDoValidate(intidx)){return false;};
			if(!fnValidateDynamicScreens(operation, pVerification,  currentMaker, 'lstBurstStatus'+ intidx, "lstRecordIndicator"+ intidx, "htxtdatabasestatus"+ intidx, "txtMaker"+ intidx)){return false;};
		}
	}
	if(flag == false){
		showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertatleastonerow' javaScriptEscape='true' />", 'error', '');		
		return false;
	}
	return true;
}
function fnDoValidate(intidx){
	     if(!stringHasValue(document.getElementById('txtSeqNo'+ intidx).value)){
		$.msgBox({
			title:"<message:message code='sequenceNo' javaScriptEscape='true' />",
		    content:"<message:message code='alertPleaseEnterValueFor' javaScriptEscape='true' /> <message:message code='sequenceNo' javaScriptEscape='true' /> ",
		    type:"error",
		    afterClose: function() { document.getElementById('txtSeqNo'+ intidx).focus(); }
		});
		return false;
	 }
	if(!stringHasValue(document.getElementById('hiddtxtpromptValueOne'+ intidx).value) ||(document.getElementById('hiddtxtpromptValueOne'+ intidx).value =='-1')){
				$.msgBox({
				title:"<message:message code='burstPrompt' javaScriptEscape='true' />",
			    content:"<message:message code='alertPleaseSelectValueFor' javaScriptEscape='true' /> <message:message code='burstPrompt' javaScriptEscape='true' /> ",
				type:"error",
				afterClose: function() { 
				 $( '#imgPrompts'+intidx+'').trigger( "click" );}
				});
			 return false;
		}	 
	  if(!stringHasValue(document.getElementById('txthidEmailTo'+ intidx).value)){
		$.msgBox({
			title:"<message:message code='emailTo' javaScriptEscape='true' />",
		    content:"<message:message code='alertPleaseEnterValueFor' javaScriptEscape='true' /> <message:message code='emailTo' javaScriptEscape='true' /> ",
		    type:"error",
		    afterClose: function() {
		    $( '#imgEmailto'+intidx+'').trigger( "click" ); 
		    document.getElementById('txtEmailToPop').focus(); }
		});
		return false;
	 }	 
    if(document.getElementById('lstBurstStatus' + intidx).value == "-1"){
		document.getElementById('lstBurstStatus' + intidx).value = "0";
		$('#lstBurstStatus'+ intidx).trigger("liszt:updated");
	}
	return true;
}
function fnModify(){
	if(fnValidate('Modify')){
		fnSubmitForm("modifyburstFlag.html","frmBurstFlag");
	}
}
function fnAdd(){
	if(fnValidate('Add')){
		fnSubmitForm("addBurstFlag.html","frmBurstFlag");
	}
}
function fnDelete(){
	if(fnValidate('Delete')){
		fnSubmitForm("deleteburstFlag.html","frmBurstFlag");
	}
}
function fnReject(){
	if(fnValidate('Reject')){
		fnSubmitForm("rejectburstFlag.html","frmBurstFlag");
	}
}
function fnApprove(){
	if(fnValidate('Approve')){
		fnSubmitForm("approveburstFlag.html","frmBurstFlag");
	}
}
function fnChangedRecord(intRecordno) {
	document.getElementById("chk"+intRecordno).checked = true;
	//fnRowClick(intRecordno);
}
function handleDataChange(eventType, data){
		 var rowIndex = reportData['rowIndex'];
				/* document.getElementById('hiddtxtpromptValueOne'+rowIndex).value=reportData['promptId1.selectedValue1.field1']; */
				if(reportData['promptId1.selectedValue1.field1']!=null || reportData['promptId1.selectedValue1.field1']!=undefined ){
				   document.getElementById('hiddtxtpromptValueOne'+rowIndex).value = reportData['promptId1.selectedValue1.field1'];
				}else{
				   document.getElementById('hiddtxtpromptValueOne'+rowIndex).value ="";
				}
				 if(reportData['promptId2.selectedValue1.field1']!=null || reportData['promptId2.selectedValue1.field1']!=undefined ){
				   document.getElementById('hiddtxtpromptValueTwo'+rowIndex).value = reportData['promptId2.selectedValue1.field1'];
				}else{
				   document.getElementById('hiddtxtpromptValueTwo'+rowIndex).value ="";
				}
				if(reportData['promptId3.selectedValue1.field1']!=null || reportData['promptId3.selectedValue1.field1']!=undefined ){
				   document.getElementById('hiddtxtpromptValueThree'+rowIndex).value = reportData['promptId3.selectedValue1.field1'];
				}else{
				   document.getElementById('hiddtxtpromptValueThree'+rowIndex).value ="";
				}
				if(reportData['promptId4.selectedValue1.field1']!=null || reportData['promptId4.selectedValue1.field1']!=undefined ){
				   document.getElementById('hiddtxtpromptValueFour'+rowIndex).value = reportData['promptId4.selectedValue1.field1'];
				}else{
				   document.getElementById('hiddtxtpromptValueFour'+rowIndex).value ="";
				}			
				if(reportData['promptId5.selectedValue1.field1']!=null || reportData['promptId5.selectedValue1.field1']!=undefined ){
				   document.getElementById('hiddtxtpromptValueFive'+rowIndex).value = reportData['promptId5.selectedValue1.field1'];
				}else{
				   document.getElementById('hiddtxtpromptValueFive'+rowIndex).value ="";
				}
				if(reportData['promptId6.selectedValue1.field1']!=null || reportData['promptId6.selectedValue1.field1']!=undefined ){
				   document.getElementById('hiddtxtpromptValueSix'+rowIndex).value = reportData['promptId6.selectedValue1.field1'];
				}else{
				   document.getElementById('hiddtxtpromptValueSix'+rowIndex).value ="";
				}
				if(reportData['promptId1.selectedValue1.field2']!=null || reportData['promptId1.selectedValue1.field2']!=undefined ){
				   document.getElementById('hiddtxtpromptValueOneDesc'+rowIndex).value = reportData['promptId1.selectedValue1.field2'];
				}else{
				   document.getElementById('hiddtxtpromptValueOneDesc'+rowIndex).value ="";
				}
				if(reportData['promptId2.selectedValue1.field2']!=null || reportData['promptId2.selectedValue1.field2']!=undefined ){
				   document.getElementById('hiddtxtpromptValueTwoDesc'+rowIndex).value = reportData['promptId2.selectedValue1.field2'];
				}else{
				   document.getElementById('hiddtxtpromptValueTwoDesc'+rowIndex).value ="";
				}
				if(reportData['promptId3.selectedValue1.field2']!=null || reportData['promptId3.selectedValue1.field2']!=undefined ){
				   document.getElementById('hiddtxtpromptValueThreeDesc'+rowIndex).value = reportData['promptId3.selectedValue1.field2'];
				}else{
				   document.getElementById('hiddtxtpromptValueThreeDesc'+rowIndex).value ="";
				}
				if(reportData['promptId4.selectedValue1.field2']!=null || reportData['promptId4.selectedValue1.field2']!=undefined ){
				   document.getElementById('hiddtxtpromptValueFourDesc'+rowIndex).value = reportData['promptId4.selectedValue1.field2'];
				}else{
				   document.getElementById('hiddtxtpromptValueFourDesc'+rowIndex).value ="";
				}
				if(reportData['promptId5.selectedValue1.field2']!=null || reportData['promptId5.selectedValue1.field2']!=undefined ){
				   document.getElementById('hiddtxtpromptValueFiveDesc'+rowIndex).value = reportData['promptId5.selectedValue1.field2'];
				}else{
				   document.getElementById('hiddtxtpromptValueFiveDesc'+rowIndex).value ="";
				}
				if(reportData['promptId6.selectedValue1.field2']!=null || reportData['promptId6.selectedValue1.field2']!=undefined ){
				   document.getElementById('hiddtxtpromptValueSixDesc'+rowIndex).value = reportData['promptId6.selectedValue1.field2'];
				}else{
				   document.getElementById('hiddtxtpromptValueSixDesc'+rowIndex).value ="";
				}

	         winPrompt.hide(this);
	         winPrompt.destroy();
	     return;
			
	  }
function fnUserId(txtuserId,txtuserDescription,title){
	var User = document.getElementById(txtuserId).value;
	var query = "SELECT VISION_ID,USER_NAME FROM VISION_USERS WHERE USER_STATUS='0'";
	if (stringHasValue(User)) {
		query = query + " AND VISION_ID LIKE '"+User+"---! ";
	}
	query = query + " ORDER BY VISION_ID";
	fnQueryString(txtuserId, '', txtuserDescription,"<message:message code='userid'/>","<message:message code='description'/>", '', title, query, 2,'USER_NAME');	
}
function fnReceiverUserId(txtuserId,txtuserDescription,title){
	var User = document.getElementById(txtuserId).value;
	var query = "SELECT VISION_ID,USER_NAME FROM VISION_USERS WHERE USER_STATUS='0'";
	if (stringHasValue(User)) {
		query = query + " AND VISION_ID LIKE '"+User+"---! ";
	}
	query = query + " ORDER BY VISION_ID";
	fnQueryString(txtuserId, '', txtuserDescription,"<message:message code='userid'/>","<message:message code='description'/>", '', title, query, 2,'USER_NAME');	
}
function fnReportId(txtReportId,txtreportIdDescription,title){
	var Report = document.getElementById(txtReportId).value;
	var query = "SELECT REPORT_ID,REPORT_TITLE FROM REPORT_SUITE WHERE RS_STATUS='0' AND isnull(BURST_FLAG, 'N') = 'Y' AND REPORT_TYPE != 'D' ";
	if (stringHasValue(Report)) {
		query = query + " AND REPORT_ID LIKE '"+Report+"---! ";
	}
	query = query + " ORDER BY REPORT_ID";
	fnQueryString(txtReportId, '', txtreportIdDescription,"<message:message code='reportId'/>","<message:message code='description'/>", '', title, query, 2,'REPORT_TITLE');	
}
function fnEmailTo(hidEmailID,index){
    var EmailToValue= document.getElementById(hidEmailID).value;
	if(stringHasValue(EmailToValue)){
		document.getElementById('txtEmailToPop').value = EmailToValue;
	}else{
	   document.getElementById('txtEmailToPop').value = "";
	}		
	$('.savePopUp').attr('onClick',  "fnSavePopUp('"+hidEmailID+"','"+index+"')");
	$('.closePopUp').attr('onClick', "fnClosePopUp('"+hidEmailID+"','"+index+"')");
	
	document.getElementById('lightcontentSelf').style.display='block';
	$("#lightcontentSelf" ).draggable({
        containment: "body",
        cursor: "move",
        handle:".wowwindow-controlbar"
    }); 
	$('body').append('<div id="commonOverlay" style="z-index:22 !important;"></div>');
	return false;
}
function fnSavePopUp(hidEmailID,index){

	  var EmailToValue = document.getElementById('txtEmailToPop').value;
	  if(stringHasValue(EmailToValue)){
		 document.getElementById(hidEmailID).value = EmailToValue;
	  }else{
	  	document.getElementById(hidEmailID).value ="";
	   }  
	  $('body > #commonOverlay').remove();
	  document.getElementById('lightcontentSelf').style.display='none';
	  $('#lightcontentSelf > #commonOverlay').remove();
	  return false;
	}
function fnClosePopUp(hidEmailID,index){
	document.getElementById('txtEmailToPop').value="";
	$('#lightcontentSelf > #commonOverlay').remove();
	$('body > #commonOverlay').remove();
	document.getElementById('lightcontentSelf').style.display='none';
	return false;
}
function lightDailog1PopClose(){
	$('body > #commonOverlay').remove();
	$('#lightcontentSelf > #commonOverlay').remove();
	document.getElementById('lightcontentSelf').style.display='none';	
}
function fnEmailSub(hidEmailSub,index){
    var EmailSubValue= document.getElementById(hidEmailSub).value;
    
	if(stringHasValue(EmailSubValue)){
		document.getElementById('txtEmailSubPop').value = EmailSubValue;
	}else{
	   document.getElementById('txtEmailSubPop').value = "";
	}		
	$('.savePopUp').attr('onClick',  "fnSubSavePopUp('"+hidEmailSub+"','"+index+"')");
	$('.closePopUp').attr('onClick', "fnSubClosePopUp('"+hidEmailSub+"','"+index+"')");

		
	document.getElementById('lightcontentSubject').style.display='block';
 	$("#lightcontentSubject" ).draggable({
        containment: "body",
        cursor: "move",
        handle:".wowwindow-controlbar"
    }); 
	$('body').append('<div id="commonOverlay" style="z-index:22 !important;"></div>');
	return false;	
}
function fnSubSavePopUp(hidEmailSub,index){

	  var EmailSubValue = document.getElementById('txtEmailSubPop').value;
	  if(stringHasValue(EmailSubValue)){
		 document.getElementById(hidEmailSub).value = EmailSubValue;
	  }else{
	  	document.getElementById(hidEmailSub).value ="";
	  }
	  $('body > #commonOverlay').remove();
	  document.getElementById('lightcontentSubject').style.display='none';
	  $('#lightcontentSubject > #commonOverlay').remove();
	  return false;
	}
function fnSubClosePopUp(hidEmailSub,index){
	document.getElementById('txtEmailSubPop').value="";
	$('#lightcontentSubject > #commonOverlay').remove();
	$('body > #commonOverlay').remove();
	document.getElementById('lightcontentSubject').style.display='none';
	return false;
}
function lightDailog2PopClose(){
	$('body > #commonOverlay').remove();
	$('#lightcontentSubject > #commonOverlay').remove();
	document.getElementById('lightcontentSubject').style.display='none';	
}
function fnEmailBody(hidEmailBody,index){
    var EmailBodyValue = document.getElementById(hidEmailBody).value;
	if(stringHasValue(EmailBodyValue)){
		$('#editor').text(EmailBodyValue);
		$('iframe').contents().find('body').html(EmailBodyValue);       
		
	}else{
		$('#editor').text('');
   		$('iframe').contents().find('body').html('');       
	}
	$('.savePopUp').attr('onClick',  "fnBodySavePopUp('"+hidEmailBody+"','"+index+"')");
	$('.closePopUp').attr('onClick', "fnBodyClosePopUp('"+hidEmailBody+"','"+index+"')");
		
	document.getElementById('lightcontentbody').style.display='block';
	$("#lightcontentbody" ).draggable({
        containment: "body",
        cursor: "move",
        handle:".wowwindow-controlbar"
    });  
	$('body').append('<div id="commonOverlay" style="z-index:22 !important;"></div>');
	return false;	
}
function fnBodySavePopUp(hidEmailBody,index){

	  var EmailBodyValue = document.getElementById('editor').value;
	  
	  if(stringHasValue(EmailBodyValue)){
		 document.getElementById(hidEmailBody).value = EmailBodyValue;
	  } else{
	  	document.getElementById(hidEmailBody).value ="";
	  } 
	   
	  $('body > #commonOverlay').remove();
	  document.getElementById('lightcontentbody').style.display='none';
	  $('#lightcontentbody > #commonOverlay').remove();
	  return false;
 } 
function fnBodyClosePopUp(hidEmailBody,index){
   document.getElementById('editor').value="";
   
	$('#lightcontentbody > #commonOverlay').remove();
	$('body > #commonOverlay').remove();
	document.getElementById('lightcontentbody').style.display='none';
	return false;
}
function lightDailog3PopClose(){
	$('body > #commonOverlay').remove();
	$('#lightcontentbody > #commonOverlay').remove();
	document.getElementById('lightcontentbody').style.display='none';	
}
function validateEmailCC(field) {
	    var regex = /^[a-zA-Z0-9._-]+@[a-zA-Z0-9.-]+\.[a-zA-Z]{2,5}$/;
	    return (regex.test(field)) ? true : false;
}
function fnBurstPrompt(txtReportId,txtUserId,Index) {
	
	
    if(!stringHasValue(document.getElementById('txtReportId').value)){
        showAlert("<message:message code='reportId' javaScriptEscape='true' />", "<message:message code='alertPleaseSelectValueFor' javaScriptEscape='true' /> <message:message code='reportId' javaScriptEscape='true' />",'error','txtReportId');
        return true;
        }
        if(!stringHasValue(document.getElementById('txtBurstId').value)){
        showAlert("<message:message code='burstId' javaScriptEscape='true' />", "<message:message code='alertPleaseSelectValueFor' javaScriptEscape='true' /> <message:message code='burstId' javaScriptEscape='true' />",'error','txtBurstId');		
		return true;
        }
    var reportId =document.getElementById(txtReportId).value;
            
	disableKeyFields(false);
	var queryString=$("#frmBurstFlag").serialize();
	document.getElementById('txtPromptSelectedIndex').value = Index;

	//var queryString= document.getElementById('txtReportId').value;
	fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'burstPromptsDynamic.html?',
	 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	 	  data: queryString,
	 	 beforeSend: function (){
	     		showProgressBar();							     			
 	 		},complete: function (){
 	 			disableKeyFields(true);
 	 			

	        	 if(document.getElementById('htxtRowIndex')){
                 	document.getElementById('htxtRowIndex').value=Index;
                 } 
		            
			   	 var Winwidth = $(window).width();
				 if(Winwidth > 1280){
					 $('#rept_popup > #promptForm > #rept_bottom > #rept_bottom_right > .reptPromtRow > .rptPromtLabel').css({"width":"auto","min-width":"28%","max-width":"40%"});
				  }
				if ($('#scalingFactor_chosen').length > 0)
	           	  {	
	           		$('#scalingFactorTable').css('width', '200px');
	           		$('#scalingFactor_chosen').css('width', '100px');
	           		/* if (GetIEVersion() > 0){
	           			if(Winwidth == 1366){
	           				$('#rept_top').css('height', '26px');
			           		$('#scalingFactorTable').css('width', '180px');
		   				  }	
		        	 } */
	           	  }
	           
				// For Select Box values GetfromDB
			var promptValue1Val = document.getElementById('hiddtxtpromptValueOne'+Index).value;
			var promptValue2Val = document.getElementById('hiddtxtpromptValueTwo'+Index).value;
			var promptValue3Val = document.getElementById('hiddtxtpromptValueThree'+Index).value;
			var promptValue4Val = document.getElementById('hiddtxtpromptValueFour'+Index).value;
			var promptValue5Val = document.getElementById('hiddtxtpromptValueFive'+Index).value;
			var promptValue6Val = document.getElementById('hiddtxtpromptValueSix'+Index).value;
			var promptValue1DescValXt = document.getElementById('hiddtxtpromptValueOneDesc'+Index).value;
   			var promptValue2DescValXt = document.getElementById('hiddtxtpromptValueTwoDesc'+Index).value;
   			var promptValue3DescValXt = document.getElementById('hiddtxtpromptValueThreeDesc'+Index).value;
   			var promptValue4DescValXt = document.getElementById('hiddtxtpromptValueFourDesc'+Index).value;
   			var promptValue5DescValXt = document.getElementById('hiddtxtpromptValueFiveDesc'+Index).value;
   			var promptValue6DescValXt = document.getElementById('hiddtxtpromptValueSixDesc'+Index).value;
			
   			if(document.getElementById('htxtPromptType').value =="TREE"){
           		var fancytreeID = $('.popupTreeArea > div:eq(1)').attr('id');
                 var fancytreeSelID = document.getElementById('hiddtxtpromptValueOne'+Index).value; 
                   $("#"+fancytreeID+"").fancytree("getRootNode").visit(function(node){
                     var Obj=node.data;
						var PromptID=$(Obj).attr('field1');
				        if(PromptID==fancytreeSelID){
					       node.toggleExpanded();
					       node.setActive();
					       node.setSelected(true);
				        }
             	 }); 
           	}else{
           		if(promptValue1Val !="" && varPromptId1 !="" && promptValue1Val !=null){
           		$('#'+varPromptId1+' option').removeAttr('selected');
	     		$('#'+varPromptId1+' option[value="'+promptValue1Val+'"]').attr('selected', true);
	           	 }
           	 } 	 

   			
   			var PromptCountVal = document.getElementById('hiddtxtPromptCount').value;
   			if(PromptCountVal !="" && PromptCountVal >= 1 && PromptCountVal !=null)
	      			{ 
   					debugger;
		      		 	if(promptValue2Val !="" && varPromptId2 !="" && varPromptId2 !=null){
		      				if($('#input_'+varPromptId2+'') > 0){
			      			 	var Prmt2=document.getElementById('input_'+varPromptId2+'').value;
			      				Prmt2=promptValue2DescValXt;   				      			 
			      			 	$('#'+varPromptId2+' option[value="'+promptValue2Val+'"]').prop('selected', true);
				      	 	}else if($('#textBoxFrom'+varPromptId2+'') > 0){
				      			Prmt2 = document.getElementById('textBoxFrom'+varPromptId2+'').value;
				      			Prmt2=promptValue2DescValXt;
				      		}
				     		$('#'+varPromptId2+' option').removeAttr('selected');
				     		$('#'+varPromptId2+' option[value="'+promptValue2Val+'"]').attr('selected', true);
				      		if(document.getElementById('htxtPromptTextType').value =="TEXT"){
                               $('#'+varPromptId2+'').val(promptValue2Val);
					      	}
			      		 }
		      			 if(promptValue3Val !="" && varPromptId3 !="" && varPromptId3 !=null)
			      		 {
		      				var Prmt3;
			      			 if($('#input_'+varPromptId3+'') > 0){
			      				Prmt3=document.getElementById('input_'+varPromptId3+'').value;
			      				Prmt3=promptValue3DescValXt;
				      		 }else if($('#textBoxFrom'+varPromptId3+'') > 0){
				      			Prmt3 = document.getElementById('textBoxFrom'+varPromptId3+'').value;
				      			Prmt3=promptValue3DescValXt;
				      		 }
			      			$('#'+varPromptId3+' option').removeAttr('selected');
				     		$('#'+varPromptId3+' option[value="'+promptValue3Val+'"]').attr('selected', true);
			      			if(document.getElementById('htxtPromptTextType').value =="TEXT"){
		                        $('#'+varPromptId3+'').val(promptValue3Val);
							}
			      		 } 
		      			 if(promptValue4Val !="" && varPromptId4 !="" && varPromptId4 !=null)
			      		 { 
			      			 var Prmt4;
			      			if($('#input_'+varPromptId4+'') > 0){
			      				Prmt4=document.getElementById('input_'+varPromptId4+'').value;
			      				Prmt4=promptValue4DescValXt; 
				      		 }else if($('input#textBoxTo'+varPromptId4+'') > 0){
				      			Prmt4 = document.getElementById('textBoxTo'+varPromptId4+'').value;
				      			Prmt4 = promptValue4DescValXt; 
				      		 }
				     		$('#'+varPromptId4+' option').removeAttr('selected');
				     		$('#'+varPromptId4+' option[value="'+promptValue4Val+'"]').attr('selected', true);
			      			if(document.getElementById('htxtPromptTextType').value =="TEXT"){
		                        $('#'+varPromptId4+'').val(promptValue4Val);
							}
			      		 } 
		      			 if(promptValue5Val !="" && varPromptId5 !="" && varPromptId5 !=null)
			      		 { 
			      			var Prmt5=document.getElementById('input_'+varPromptId5+'').value;
			      			Prmt5=promptValue5DescValXt;
					     	$('#'+varPromptId5+' option').removeAttr('selected');
					     	$('#'+varPromptId5+' option[value="'+promptValue5Val+'"]').attr('selected', true);
			      			if(document.getElementById('htxtPromptTextType').value =="TEXT"){
		                     $('#'+varPromptId5+'').val(promptValue5Val);
							}	 
			      		 }
		      			 if(promptValue6Val !="" && varPromptId6 !="" && varPromptId6 !=null)
			      		 { 
			      			var Prmt6=document.getElementById('input_'+varPromptId6+'').value;
			      			Prmt6=promptValue6DescValXt;
				     		$('#'+varPromptId6+' option').removeAttr('selected');
				     		$('#'+varPromptId6+' option[value="'+promptValue6Val+'"]').attr('selected', true);			      				 
			      		 }
	      			}
		      	winPrompt = new Ext.Window({
		      		    constrain:true,
		                closeAction: 'hide',
		                title: reportId,
		                contentEl: "rept_popup",
		                resizable: false,
		                cls :'promptPopupWindow',
		                bodyStyle:'padding:10px;',
		                height:675,
		                layout: 'fit',
		                plain: true,
		                modal: true,
		                hideMode:"offsets",
		                listeners:{
			            	hide:function(){winPrompt.destroy();}
						}
   		  		});
		            winPrompt.show(this);
		            $('#cancel').on('click', function (){
						
		            	winPrompt.hide(this);
		            	winPrompt.destroy();
		            });
		               var REPPROMCONID=$('#rept_popup').parent().attr('id');
			     	   $('#'+REPPROMCONID+'').css('background-color','red');
			     	   $('.promptPopupWindow').css('position','absolute');
			           $('.promptPopupWindow').css('z-index','9993');
			           $('.promptPopupWindow').css('text-align','center');
			           $('.promptPopupWindow').css('top','17%');
			           if($('#rept_popup > #promptForm > #rept_bottom > #rept_bottom_right').length > 0 
						        && $('#rept_popup > #promptForm > #rept_bottom > #rept_bottom_left').length > 0 
						        && document.getElementById('rept_bottom_left').style.display != 'none'
						        && document.getElementById('rept_bottom_right').style.display != 'none'
					            )
			           {
				           $('.promptPopupWindow').css('left','10%');
				           $('.promptPopupWindow').css('min-width','50%');
				       }else if(($('#rept_popup > #promptForm > #rept_bottom > #rept_bottom_right').length > 0 
						        && $('#rept_popup > #promptForm > #rept_bottom > #rept_bottom_left').length > 0) 
						        && (document.getElementById('rept_bottom_left').style.display == 'none'
						        || document.getElementById('rept_bottom_right').style.display == 'none')
					            )
			           {
				    	   $(".promptPopupWindow").addClass("width50Percnt");
				    	   $('#rept_bottom_left').addClass("width100Percnt");
				    	   $('#rept_bottom_right').addClass("width100Percnt");
				    	   $(".promptPopupWindow").addClass("left25Percnt");
				       }else if(($('#rept_popup > #promptForm > #rept_bottom > #rept_bottom_right').length > 0 
						        && $('#rept_popup > #promptForm > #rept_bottom > #rept_bottom_left').length > 0) 
						        && (document.getElementById('rept_bottom_left').style.display != 'none'
						        || document.getElementById('rept_bottom_right').style.display == 'none')
					            )
			           {
				    	   $(".promptPopupWindow").addClass("width50Percnt");
				    	   $('#rept_bottom_left').addClass("width100Percnt");
				    	   $(".promptPopupWindow").addClass("left25Percnt");
				       }else if(($('#rept_popup > #promptForm > #rept_bottom > #rept_bottom_right').length > 0 
						        && $('#rept_popup > #promptForm > #rept_bottom > #rept_bottom_left').length > 0) 
						        && (document.getElementById('rept_bottom_left').style.display == 'none'
						        || document.getElementById('rept_bottom_right').style.display != 'none')
					            )
			           {
				    	   $(".promptPopupWindow").addClass("width50Percnt");
				    	   $('#rept_bottom_right').addClass("width100Percnt");
				    	   $(".promptPopupWindow").addClass("left25Percnt");
				       }else if($('#rept_popup > #promptForm > #rept_bottom > #rept_bottom_right').length > 0){
					       $(".promptPopupWindow").addClass("width50Percnt");
				    	   $('#rept_bottom_right').addClass("width100Percnt");
				    	   $(".promptPopupWindow").addClass("left25Percnt");
				       }else if($('#rept_popup > #promptForm > #rept_bottom > #rept_bottom_left').length > 0){
				    	   $(".promptPopupWindow").addClass("width50Percnt");
				    	   $('#rept_bottom_left').addClass("width100Percnt");
				    	   $(".promptPopupWindow").addClass("left25Percnt");
					   }else{
						   $(".promptPopupWindow").addClass("width50Percnt");
				    	   $(".promptPopupWindow").addClass("left25Percnt");
						   }
			           if ($(window).height() < 960){
	                		 $('.promptPopupWindow').css('top','20%');
		                	 }
			     	   $('#'+REPPROMCONID+'').css('height','auto');	
			     	  if ($('.x-window-body').length > 0){
			     		 $('.x-window-body').css('height','auto');	
		                	 }
			     	 setTimeout(function(){
		           			if($('div.msgBox').length > 0){
		           			 	 document.getElementById('dialog_overlay').style.display = 'block';
						    	 $('.promptPopupWindow').css('z-index','100');
						    	 $('input.msgButton').on('click',function(){
						    		 $('.promptPopupWindow').css('z-index','9993');
						    		 document.getElementById('dialog').style.display = 'none';
									 document.getElementById('dialog_overlay').style.display = 'none';
						    	 });
						    }
		            }, 200);
			     	 hideProgressBar();   
			     	lightclose(); // close old popup	
				  },success: function (output){
				         if (output != "" && output != "0")
				         {	 
				         	$('#popupDivs').append("<div id='rept_popup' class='x-hidden'></div>");
				             $('#rept_popup').html(output);
				         }else{
				         	$('#popupDivs').append("<div id='rept_popup' class='x-hidden'></div>");
				             $('#rept_popup').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound" javaScriptEscape="true" /></p>');
				         }
					}
				});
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
			$('#gridtableID > tbody').append('<tr id="trRowId'+intIndex+'" class="'+cls+'"><td align="center">&nbsp;</td><td align="left">&nbsp;</td><td align="center">&nbsp;</td><td align="right">&nbsp;</td><td align="right">&nbsp;</td><td align="center">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td></tr>');
        }
    }
}
function EmailToValid(){
          if(document.getElementById('txtEmailToPop').value != "" || document.getElementById('txtEmailToPop').value != null )
              {
        	  var sEmail1 = $('#txtEmailToPop').val();
          	  var checkEmailTo = sEmail1.replace(/^[\;]+|[\;]+$/g, ""); 
    	        var seperator = ';';
    	      	var result = checkEmailTo.split(seperator);  	      	   	      	     	
    	          for (var i = 0; i < result.length; i++) {  	        	  	            	            
    	  	          if (result[i] != '') {	  	  	  	  		
  	  	  	  	   $('#txthidEmailTo').append(result[i]+";");     	  	  	  	  	  	          
    	            	   if(!validateEmailCC(result[i])){ 	   	  	        	
    	            	        $.msgBox({ 
    	  	            	         title:"<message:message code='error' javaScriptEscape='true' />",
  								 content:"<message:message code='pleaseEnterValidE-MailId(s)' javaScriptEscape='true' />",
    	           					 type:"error", 
    	           					 afterClose:   function() { 
    	  	           					  document.getElementById('txtEmailToPop').value = "";
    	  	           					  $('#txthidEmailTo').text("");
    	  	           				  	  document.getElementById('txtEmailToPop').focus(); 
    	  	           				  }
    	           				 });
    	            	    return false;
    	            	  } 	            	
    	         document.getElementById('txtEmailToPop').value = $('#txthidEmailTo').text().replace(/^[\;]+|[\;]+$/g, "");      	        	  	             	  	            	  
    	              }
    	         }
    	        $('#txthidEmailTo').text("");      
           }
		   return true; 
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
    //e1.setAttribute('onClick', "fnRowClick("+ intIndex + ")");
    e1.id  = 'trRowId'+ intIndex + '';
    
    if(intIndex % 2==0)
		e1.className  = 'row1';
    else
    	e1.className  = 'row2';
	
    td1.align='center';
    td2.align='left';
    td3.align='center';
    td4.align='center';
    td5.align='left';
    td6.align='center';
    td7.align='center';
    td8.align='left';
    td9.align='left';
    td10.align='center';
    td11.align='center';
    td12.align='center';
   

    
    td1.innerHTML="<input class=checkbox type=checkbox name='chk" + intIndex + "' id='chk" + intIndex + "' >";     
    td2.innerHTML= "<input class='x-form-text x-form-	field' type='text' name='txtSeqNo"+ intIndex + "' id='txtSeqNo"+ intIndex + "' value='' style='width:91%; text-align:right;' size=80 maxlength=6 onkeypress='return blockNonNumbers(this, event, false, false);' onBlur='fnOnlyInt(event, this);fnChangedRecord("+ intIndex +");'>";
    strInnerHtml = "<input  type='hidden' class='x-form-text x-form-field' name='hiddtxtpromptValueOne"+ intIndex + "' id='hiddtxtpromptValueOne"+ intIndex + "' />";
    strInnerHtml = strInnerHtml +"<input  type='hidden' class='x-form-text x-form-field' name='hiddtxtpromptValueTwo"+ intIndex + "' id='hiddtxtpromptValueTwo"+ intIndex + "' />";
    strInnerHtml = strInnerHtml +"<input  type='hidden' class='x-form-text x-form-field' name='hiddtxtpromptValueThree"+ intIndex + "' id='hiddtxtpromptValueThree"+ intIndex + "' />";
    strInnerHtml = strInnerHtml +"<input  type='hidden' class='x-form-text x-form-field' name='hiddtxtpromptValueFour"+ intIndex + "' id='hiddtxtpromptValueFour"+ intIndex + "' />";
    strInnerHtml = strInnerHtml +"<input  type='hidden' class='x-form-text x-form-field' name='hiddtxtpromptValueFive"+ intIndex + "' id='hiddtxtpromptValueFive"+ intIndex + "' />";
    strInnerHtml = strInnerHtml +"<input  type='hidden' class='x-form-text x-form-field' name='hiddtxtpromptValueSix"+ intIndex + "' id='hiddtxtpromptValueSix"+ intIndex + "' />";
    strInnerHtml = strInnerHtml +"<input  type='hidden' class='x-form-text x-form-field' name='hiddtxtpromptValueOneDesc"+ intIndex + "' id='hiddtxtpromptValueOneDesc"+ intIndex + "' />";
    strInnerHtml = strInnerHtml +"<input  type='hidden' class='x-form-text x-form-field' name='hiddtxtpromptValueTwoDesc"+ intIndex + "' id='hiddtxtpromptValueTwoDesc"+ intIndex + "' />";
    strInnerHtml = strInnerHtml +"<input  type='hidden' class='x-form-text x-form-field' name='hiddtxtpromptValueThreeDesc"+ intIndex + "' id='hiddtxtpromptValueThreeDesc"+ intIndex + "' />";
    strInnerHtml = strInnerHtml +"<input  type='hidden' class='x-form-text x-form-field' name='hiddtxtpromptValueFourDesc"+ intIndex + "' id='hiddtxtpromptValueFourDesc"+ intIndex + "' />";
    strInnerHtml = strInnerHtml +"<input  type='hidden' class='x-form-text x-form-field' name='hiddtxtpromptValueFiveDesc"+ intIndex + "' id='hiddtxtpromptValueFiveDesc"+ intIndex + "' />";
    strInnerHtml = strInnerHtml +"<input  type='hidden' class='x-form-text x-form-field' name='hiddtxtpromptValueSixDesc"+ intIndex + "' id='hiddtxtpromptValueSixDesc"+ intIndex + "' />";
    strInnerHtml = strInnerHtml +"<img src='images/logdetails.gif' class='magimg' id='imgPrompts"+intIndex+"' onClick=\"fnBurstPrompt('txtReportId','txtUserId',"+intIndex+")\" style='cursor:pointer;' />";
    td3.innerHTML= strInnerHtml; 
    strInnerHtml = "<input  type='hidden' class='x-form-text x-form-field' name='txthidEmailTo"+ intIndex + "' id='txthidEmailTo"+ intIndex + "' />";
    strInnerHtml = strInnerHtml +"<img src='images/logdetails.gif' class='magimg' id='imgEmailto"+intIndex+"' onClick=\"fnEmailTo('txthidEmailTo"+ intIndex + "','"+intIndex+"')\"  style='cursor:pointer;' />";
    td4.innerHTML= strInnerHtml; 
    td5.innerHTML= " <input class='x-form-text x-form-field' type='text' readonly name='txtEmailstatus"+ intIndex + "' id='txtEmailstatus"+ intIndex + "' value='' style='width:92%; text-align:right;' size=120 maxlength=12 fnChangedRecord("+ intIndex +");'>";
    strInnerHtml = "<input  type='hidden' class='x-form-text x-form-field' name='txthidEmailSub"+ intIndex + "' id='txthidEmailSub"+ intIndex + "' />";
	strInnerHtml = strInnerHtml +"<img src='images/logdetails.gif' class='magimg' id='imgEmailSub"+intIndex+"' onClick=\"fnEmailSub('txthidEmailSub"+ intIndex + "','"+intIndex+"')\" style='cursor:pointer;' />";
	td6.innerHTML= strInnerHtml;
	strInnerHtml = "<input  type='hidden' class='x-form-text x-form-field' name='txthidEmailBody"+ intIndex + "' id='txthidEmailBody"+ intIndex + "' />";
	strInnerHtml = strInnerHtml +"<img src='images/logdetails.gif' class='magimg' id='imgEmailBody"+intIndex+"' onClick=\"fnEmailBody('txthidEmailBody"+ intIndex + "','"+intIndex+"')\" style='cursor:pointer;' />";
	td7.innerHTML= strInnerHtml;
	strInnerHtml = "<select class='chosen-select' style='width:100%' name='lstBurstStatus"+ intIndex + "'  id='lstBurstStatus"+ intIndex + "' onChange=\"fnChangedRecord('"+ intIndex +"',this);\" >";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code='select' /></option>";
       <% for (int intidx = 0; intidx < BurstArrayC.size(); intidx++){%>
  	<%NumSubTabVb frNumTab = (NumSubTabVb) BurstArrayC.get(intidx);%>
	    	strInnerHtml = strInnerHtml + "<option value = '<%=frNumTab.getNumSubTab()%>' ><%=frNumTab.getDescription()%></option>";
     <%}%>
  strInnerHtml = strInnerHtml + " </select>";
  strInnerHtml = strInnerHtml + '<input type="hidden" name="htxtnewflag' + intIndex + '" id="htxtnewflag' + intIndex + '" value="true">';
  strInnerHtml = strInnerHtml + " <input type='hidden' name='htxtdatabasestatus" + intIndex + "' id='htxtdatabasestatus" + intIndex + "' value='0' >";
  strInnerHtml = strInnerHtml + " <input type='hidden' name='htxtdatabaserecodindicator" + intIndex + "' id='htxtdatabaserecodindicator" + intIndex + "' value='-1' >";
  strInnerHtml = strInnerHtml + " <input type='hidden' name='htxtaddflag" + intIndex + "' id='htxtaddflag" + intIndex + "' value='-1' >";    
  strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtrecordflag" + intIndex + "' id = 'htxtrecordflag" + intIndex + "'> ";
  strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtstatus" + intIndex + "' id = 'htxtstatus" + intIndex + "' value=-1> ";
  strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtMaker" + intIndex + "' id = 'htxtMaker" + intIndex + "'> ";
  strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtVerifier" + intIndex + "' id = 'htxtVerifier" + intIndex + "'> ";    
  strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtDateCreated" + intIndex + "' id = 'htxtDateCreated" + intIndex + "'> ";
  strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtDateLastModified" + intIndex + "' id = 'htxtDateLastModified" + intIndex + "'> ";
  td8.innerHTML= strInnerHtml;
  strInnerHtml = "<select  class='chosen-select'  name='lstRecordIndicator"+ intIndex + "' id='lstRecordIndicator"+ intIndex + "' onChange=\"fnChangedRecord('"+ intIndex +"',this);\" size=1>";
  strInnerHtml = strInnerHtml + " <option value='-1'><message:message code='select' /></option>";
  <% for (int intidx = 0; intidx < recordIArrayC.size(); intidx++){%>
  	<%NumSubTabVb frNumTab = (NumSubTabVb) recordIArrayC.get(intidx);%>
	    	strInnerHtml = strInnerHtml + "<option value = '<%=frNumTab.getNumSubTab()%>' ><%=frNumTab.getDescription()%></option>";
   <%}%>
  strInnerHtml = strInnerHtml + " </select>";
  td9.innerHTML= strInnerHtml;
  td10.innerHTML= "<label type=text style='text-align:center;color:#000;' name='txtMaker" + intIndex + "' id='txtMaker" + intIndex + "'/>";
  td11.innerHTML= "<label type=text style='text-align:center;color:#000;' name='txtVerifier" + intIndex + "' id='txtVerifier" + intIndex + "' />";
  if(enableA == true || enableA =="true"){
		td12.innerHTML=" <a  onClick='javascript:fnReviewView("+intIndex+");fnRevDrag();' style='cursor:hand;color:#4D6096;' href='#' name='Review"+intIndex+"'><message:message code='view' /></a>"; 
	}else{
  	td12.innerHTML= " <a  style='color: gray;'><message:message code='view' /></a>";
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

	
	
	
	if(intIndex==0){
		tableObj.getElementsByTagName('tbody')[0].appendChild(e1);
	}else{
		if($('#gridtableID > tbody > tr#trRowId'+intIndex+'').length > 0){
			//$('#trRowId'+intIndex+'').attr('onClick', "fnRowClick("+ intIndex + ")");
			$('#gridtableID > tbody > tr#trRowId'+intIndex+'').html(td1);
			$('#gridtableID > tbody > tr#trRowId'+intIndex+'').append(td2);
			$('#gridtableID > tbody > tr#trRowId'+intIndex+'').append(td3);
			$('#gridtableID > tbody > tr#trRowId'+intIndex+'').append(td4);
			$('#gridtableID > tbody > tr#trRowId'+intIndex+'').append(td5);
			$('#gridtableID > tbody > tr#trRowId'+intIndex+'').append(td6);
			$('#gridtableID > tbody > tr#trRowId'+intIndex+'').append(td7);
			$('#gridtableID > tbody > tr#trRowId'+intIndex+'').append(td8);
			$('#gridtableID > tbody > tr#trRowId'+intIndex+'').append(td9);
			$('#gridtableID > tbody > tr#trRowId'+intIndex+'').append(td10);
			$('#gridtableID > tbody > tr#trRowId'+intIndex+'').append(td11);
			$('#gridtableID > tbody > tr#trRowId'+intIndex+'').append(td12);
			
			
			
		}else{
			tableObj.getElementsByTagName('tbody')[0].appendChild(e1);
		}
	}
 }
function fnExtraRecAdder(Obj){
	var intidx = 0
	var check = 0;
	var intCount = document.frmBurstFlag.htxtoffset.value;
	for (intidx=intCount-1 ; intidx < intCount ; intidx++){
		check = 0;
		if(!fnDoValidate(intidx)){return false;};
	}
	intidx = intidx + 1;
	addControls(intidx-1,false,true);
	document.frmBurstFlag.htxtoffset.value = intidx;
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
function fnCheckAll(chkAllName){
	var eles =document.getElementsByTagName('input');
	var flag=false;
	for(var i=0;i<eles.length;i++){
		if(eles[i].type != 'checkbox' || eles[i].name.substr(0,3) !='chk' || eles[i].name == 'chkAll'){
			continue;
		}
		eles[i].checked=document.getElementById(chkAllName).checked;
	} 
	var tottalRowCount =document.frmBurstFlag.htxtoffset.value;
	/* for(var idx=0; idx < tottalRowCount; idx++){
		fnRowClick(idx);
	} */ 	
}
function fnClickNo(){
	var c=$('#lightcontentQuery').attr('class');
    if(c=='white_overlaycontent ui-draggable expand' || c=='white_overlaycontent ui-draggable expand1'){

    	$(".slidingDiv").slideToggle();
        $(this).toggleClass("expanded");
       
        if(screen.height<=768){
        	$('.white_overlaycontent').toggleClass("expand1");
        }else{
        	$('.white_overlaycontent').toggleClass("expand");
        }
        $('#lightcontentQuery').removeAttr('style');
        $('#lightcontentQuery').css('display','block');
        $('#lightcontentQuery').css('cursor','move');
        $('#lightcontentQuery').css('z-index','1002');
        var w=$('#center').parent().width();
	 	 var aw=(w-586)/2;
	 	 $('.white_overlaycontent').css('left',aw);
	 	 $('.white_overlaycontent').css('right',aw);
    }
   $("#lightcontentQuery").html(sessionStorage.getItem("popup"))
	document.getElementById('lightcontentQuery').style.display='block';
	document.getElementById('fadecontentQuery').style.display='block';	
}
function navPage1(d){
	var index = parseInt(document.getElementById("txtInternalStatus").value);
	if(index == 0)
		index = index + 1;
	index +=d;
	refreshDataProvider1(index);	
}
function refreshDataProvider1(start){
	disableKeyFields(false);
	document.getElementById("isPagination").value = "true";
	document.getElementById("txtCurrentPage").value = start;
	document.getElementById("txtInternalStatus").value = start;
	document.frmBurstFlag.lstBurstStatus.value = document.getElementById('lstBurstStatus0').value;
	document.frmBurstFlag.lstRecordIndicator.value = document.getElementById('lstRecordIndicator0').value;
	fnSubmitForm("burstFlagQuery.html","frmBurstFlag");
}
function enableFormItems(booleanValue){
	var limit = document.frmBurstFlag.elements.length;
	for (i=0;i<limit;i++) {
		document.frmBurstFlag.elements[i].disabled = booleanValue;
	}
}
function isValidBurstId(e,vfield){
	var key;
	var keychar;
	if (window.event)
		key = window.event.keyCode;
	else if (e)
		key = e.which;
	else
		return true;
	keychar = String.fromCharCode(key);
	keychar = keychar.toUpperCase();
	if ((key==null) || (key==0) || (key==8) || 
		(key==9) || (key==27) )
		return true;
	else if ((("ABCDEFGHIJKLMNOPQRSTUVWXYZ_0123456789").indexOf(keychar) > -1))
		return true;
	else
		return false;
}
$(document).ready(function(){
	var cenH=$('#center').parent().height();
	
	var mvH=0;
	var pagH=0;
	var disTabH=0;
	var tabH=0;
	var actH=0;
	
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
		"scrollY":""+dataH+"px",
		"scrollCollapse": true,
		"paging": false,
		"searching": false,
		"info": false,
		"ordering": false,
		"destroy": false,
		"bAutoWidth": false,
		"sScrollX": "90%",
	    "sScrollXInner":"100%",
        "columns": [
                  { width: "2%"},
                  { width: "3%"},
                  { width: "2%"},
                  { width: "2%"},
                  { width: "2%"},
                  { width: "2%"},
                  { width: "2%"},
                  { width: "3%"},
                  { width: "3%"},
                  { width: "3%"},
                  { width: "3%"},
                  { width: "3%"},
                  { width: "3%"}
              ]
	     });
		if($('.dataTables_scrollBody').length>0){
	    	$('.dataTables_scrollBody').css('max-height',maxDataH + "px");
	    }  
		$(window).resize( function () {
			table.fnAdjustColumnSizing(false);
			var t = setTimeout(function () { table.fnAdjustColumnSizing(false);}, 100);
        });        
});
function lightclose(){ 
	document.getElementById('lightcontentQuery').style.display='none';
	document.getElementById('fadecontentQuery').style.display='none';
	sessionStorage.setItem("popup",'');
}
</script>
<form method="POST" name="frmBurstFlag" id="frmBurstFlag">
	<input type="hidden" name="currentPage" id="txtCurrentPage"
		value="<%=vObjMain.getCurrentPage() %>" /> <input type="hidden"
		name="totalRows" id="txtTotalRows"
		value="<%=vObjMain.getTotalRows() %>" /> <input type="hidden"
		name="internalStatus" id="txtInternalStatus"
		value="<%=vObjMain.getInternalStatus() %>" /> <input type="hidden"
		name="txtRecodCount" value="<%=intRecCount%>" /> <input type="hidden"
		name="isPagination" id="isPagination" value="false" /> <input
		type="hidden" name="htxtoffset" value="<%=burstFlagList.size()%>">
	<!-- <input type="hidden" name="description" id="txtdescription" value="" />  -->
		<input type="hidden" id="idPreviousActionType" name="previousActionType" /> 
		<input type="hidden" id="hiddtxtpromptValueOne" name="promptvalue1">
	<input type="hidden" id="hiddtxtpromptValueTwo" name="promptvalue2">
	<input type="hidden" id="hiddtxtpromptValueThree" name="promptvalue3">
	<input type="hidden" id="hiddtxtpromptValueFour" name="promptvalue4">
	<input type="hidden" id="hiddtxtpromptValueFive" name="promptvalue5">
	<input type="hidden" id="hiddtxtpromptValueSix" name="promptvalue6">
	<input type="hidden" id="hiddtxtpromptValueOneDesc" name="promptdesc1">
	<input type="hidden" id="hiddtxtpromptValueTwoDesc" name="promptdesc2">
	<input type="hidden" id="hiddtxtpromptValueThreeDesc" name="promptdesc3"> 
	<input type="hidden" id="hiddtxtpromptValueFourDesc" name="promptdesc4"> 
	<input
		type="hidden" id="hiddtxtpromptValueFiveDesc" name="promptdesc5">
	<input type="hidden" id="hiddtxtpromptValueSixDesc" name="promptdesc6">
	<input type="hidden" id="txtSeqNo" name="serialNo"> <input
		type="hidden" id="txthidEmailTo" name="emailto"> <input
		type="hidden" id="txtEmailstatus" name="emailstatus"> <input
		type="hidden" id="txthidEmailSub" name="emailsubject"> <input
		type="hidden" id="txthidEmailBody" name="emailbody"> 
	<input type="hidden" id="lstBurstStatus" name="rsbStatus" value="<%=vObjMain.getRsbStatus()%>">
	 <input type="hidden" name="recordIndicator" id="lstRecordIndicator" >
	<input type="hidden" id="htxtPromptType" name="htxtPromptType" />
	<input type="hidden" id="htxtPromptTextType" name="htxtPromptTextType" />
	<!-- <input type="hidden" id="txtBurstIdDesc" name="burstIdDesc" /> -->
	
		
	<input type="hidden" id="txtPromptSelectedIndex" name="txtPromptSelectedIndex">

	<table width="100%" cellspacing="4" cellpadding="0" border="0"
		id="tableID">
		<tr>
			<td>
			<td><message:message code="reportId" />&nbsp;</td>
				<td><input class=" x-form-text x-form-field" type="text" autocomplete="off" name="reportId" style="width: 100px;text-transform:UpperCase" maxlength="12" id="txtReportId" value="<%=vObjMain.getReportId()%>"
				onkeypress="return fnEnterAlphaNumber(event, this);"
				onkeyup="return fnEnterAlphaNumber(event, this);"
				onblur="fnEnterAlphaNumber(event, this);"> 
				<img src="images/nav_screen_23.png" class='magimg' id='imgReport'	onclick="fnReportId('txtReportId', 'txtReportDescrption','<message:message code='reportId' />')" />

			</td>
			<td><message:message code="description" /></td>
			<td>
			<input class=" x-form-text x-form-field" type="text" autocomplete="off" name="description" maxlength="45" readonly="readonly" style="width: 260px;" id="txtReportDescrption" value="<%=vObjMain.getDescription().replaceAll(",","")%>"> 
			</td>
			<td>			
			<td><message:message code="burstId" />&nbsp;
			<td><input class=" x-form-text x-form-field" type="text" autocomplete="off"  maxlength="10" name="burstId" onkeypress="return isValidBurstId(event,this)" onkeyup="return isValidBurstId(event,this)" onblur="isValidBurstId(event,this)"
			style="width: 100px;text-transform:UpperCase" id="txtBurstId" value="<%=ValidationUtil.isValid(vObjMain.getBurstId())?vObjMain.getBurstId():""%>"> 
		      </td>
		   <td>
              <td><message:message code="description" /></td>
         <td><input class=" x-form-text x-form-field" type="text" autocomplete="off" name="burstIdDesc" style="width: 260px;"  maxlength="45" id="txtBurstIdDesc" value="<%=ValidationUtil.isValid(vObjMain.getBurstIdDesc())?vObjMain.getBurstIdDesc():""%>"> 
          </td>			
		</tr>
	</table>
	<table class="display" id="gridtableID">
		<thead>
			<tr>
				<th class="ui-state-default1" nowrap><input class=checkbox type="checkbox" name="chkAll" id="chkAll" onClick="javascript:fnCheckAll('chkAll')" /></th>
				<th style="width: 3%" class="ui-state-default1" nowrap><message:message	code="sequenceNo" /><font color="#FF0000"> *</font></th>
				<th style="width: 2%" class="ui-state-default1" nowrap><message:message	code="prompts" /></th>
				<th style="width: 2%" class="ui-state-default1" nowrap><message:message	code="emailTo" /></th>
				<th style="width: 2%" class="ui-state-default1" nowrap><message:message	code="emailStatus" /></th>
				<th style="width: 2%" class="ui-state-default1" nowrap><message:message	code="emailsubject" /></th>
				<th style="width: 2%" class="ui-state-default1" nowrap><message:message	code="emailbody" /></th>
				<th style="width: 3%" class="ui-state-default1" nowrap><message:message	code="status" /></th>
				<th style="width: 3%" class="ui-state-default1" nowrap><message:message	code="recordIndicator" /></th>
				<th style="width: 3%" class="ui-state-default1" nowrap><message:message	code="maker" /></th>
				<th style="width: 3%" class="ui-state-default1" nowrap><message:message code="verifier" /></th>
				<th style="width: 3%" class="ui-state-default1" nowrap><message:message	code="review" /></th>
			</tr>
		</thead>
		<tbody></tbody>
	</table>
	<script>
<%if (actionType.equalsIgnoreCase("Clear") == false && burstFlagList.size() > 0 ){%>
	document.frmBurstFlag.htxtoffset.value = <%=burstFlagList.size()%>
	<%int intidx = 0;
	for(BurstFlagVb burstVb : burstFlagList){
		if(intidx >0){ %> 
			<%-- changeAddImage('<%=intidx-1%>'); --%> 
		<%}%>
		<%if(burstVb.getRecordIndicator() == 1){
			if("S".equalsIgnoreCase(strSeverity) && !"QueryResults".equalsIgnoreCase(actionType)){%>
				addControls(<%=intidx%>,false,false);
			<%}else{%>
				addControls(<%=intidx%>,true,true);
			<%}%>
		<%}else{%>
			addControls(<%=intidx%>,false,true);
		<%}
			if (burstVb.isChecked()){ %>
        	document.getElementById("chk" + <%=intidx%>).checked = true;
         <%}%>
        
            
			document.getElementById("txtSeqNo"+<%=intidx%>).value = "<%=burstVb.getSerialNo()%>";
			document.getElementById("hiddtxtpromptValueOne"+<%=intidx%>).value = "<%=ValidationUtil.isValid(burstVb.getPromptvalue1())? burstVb.getPromptvalue1() : ""%>";
			document.getElementById("hiddtxtpromptValueTwo"+<%=intidx%>).value = "<%=ValidationUtil.isValid(burstVb.getPromptvalue2())? burstVb.getPromptvalue2() : ""%>";
			document.getElementById("hiddtxtpromptValueThree"+<%=intidx%>).value = "<%=ValidationUtil.isValid(burstVb.getPromptvalue3())? burstVb.getPromptvalue3() : ""%>";
			document.getElementById("hiddtxtpromptValueFour"+<%=intidx%>).value = "<%=ValidationUtil.isValid(burstVb.getPromptvalue4())? burstVb.getPromptvalue4() : ""%>";
			document.getElementById("hiddtxtpromptValueFive"+<%=intidx%>).value = "<%=ValidationUtil.isValid(burstVb.getPromptvalue5())? burstVb.getPromptvalue5() : ""%>";
			document.getElementById("hiddtxtpromptValueSix"+<%=intidx%>).value = "<%=ValidationUtil.isValid(burstVb.getPromptvalue6())? burstVb.getPromptvalue6() : ""%>";
			
			document.getElementById("hiddtxtpromptValueOneDesc"+<%=intidx%>).value = "<%=ValidationUtil.isValid(burstVb.getPromptdesc1())? burstVb.getPromptdesc1() : ""%>";
			document.getElementById("hiddtxtpromptValueTwoDesc"+<%=intidx%>).value = "<%=ValidationUtil.isValid(burstVb.getPromptdesc2())? burstVb.getPromptdesc2() : ""%>";
			document.getElementById("hiddtxtpromptValueThreeDesc"+<%=intidx%>).value = "<%=ValidationUtil.isValid(burstVb.getPromptdesc3())? burstVb.getPromptdesc3() : ""%>";
			document.getElementById("hiddtxtpromptValueFourDesc"+<%=intidx%>).value = "<%=ValidationUtil.isValid(burstVb.getPromptdesc4())? burstVb.getPromptdesc4() : ""%>";
			document.getElementById("hiddtxtpromptValueFiveDesc"+<%=intidx%>).value = "<%=ValidationUtil.isValid(burstVb.getPromptdesc5())? burstVb.getPromptdesc5() : ""%>";
			document.getElementById("hiddtxtpromptValueSixDesc"+<%=intidx%>).value = "<%=ValidationUtil.isValid(burstVb.getPromptdesc6())? burstVb.getPromptdesc6() : ""%>";
	    	
			<%if(ValidationUtil.isValid(burstVb.getEmailto())){%>
				document.getElementById("txthidEmailTo"+<%=intidx%>).value = "<%=burstVb.getEmailto()%>";
			<%}else{%>
				document.getElementById("txthidEmailTo"+<%=intidx%>).value = "";
			<%}%>
			<%if(ValidationUtil.isValid(burstVb.getEmailsubject())){%>
			document.getElementById("txthidEmailSub"+<%=intidx%>).value = "<%=burstVb.getEmailsubject()%>";
			<%}else{%>
			document.getElementById("txthidEmailSub" + <%=intidx%>).value = "";
	    	<%}%>
	    	<%if(ValidationUtil.isValid(burstVb.getEmailstatus())){%>
		    	<%for (int i = 0; i< emailStatusC.size(); i++){ %>
			     	<%AlphaSubTabVb frAlphaTab = (AlphaSubTabVb) emailStatusC.get(i);%>
		    		<%if(burstVb.getEmailstatus().equalsIgnoreCase(frAlphaTab.getAlphaSubTab())){%>
                   document.getElementById("txtEmailstatus"+<%=intidx%>).value = "<%=frAlphaTab.getDescription()%>"; 
		    	  <%break;}%>
				<%}%>
			 <%}%>
			<%if(ValidationUtil.isValid(burstVb.getEmailbody())){%>
			document.getElementById("txthidEmailBody"+<%=intidx%>).value = '<%=burstVb.getEmailbody()%>';
			<%}else{%>
			document.getElementById("txthidEmailBody"+<%=intidx%>).value = "";
			<%}%>
			document.getElementById("htxtnewflag" + <%=intidx%>).value="<%=burstVb.isNewRecord()%>";
            document.getElementById("lstRecordIndicator" + <%=intidx%>).value = "<%=burstVb.getRecordIndicator()%>";
     		document.getElementById("htxtdatabaserecodindicator" + <%=intidx%>).value="<%=burstVb.getRecordIndicator()%>";
     		document.getElementById("htxtDateLastModified"+<%=intidx%>).value = "<%=burstVb.getDateLastModified()%>";
     		document.getElementById("lstBurstStatus"+<%=intidx%>).value = "<%=burstVb.getRsbStatus()%>";
     		document.getElementById("htxtdatabasestatus"+<%=intidx%>).value = "<%=burstVb.getRsbStatus()%>";
     		document.getElementById("txtMaker" + <%=intidx%>).innerHTML = "<%=burstVb.getMaker()!=0?""+burstVb.getMaker():""%>";
     		document.getElementById("txtVerifier" + <%=intidx%>).innerHTML = "<%=burstVb.getVerifier()!=0?""+burstVb.getVerifier():""%>";
     		document.getElementById("htxtDateCreated"+<%=intidx%>).value = "<%=burstVb.getDateCreation()%>";
			document.getElementById("htxtMaker" + <%=intidx%>).value =  "<%=burstVb.getMaker()!=0?""+burstVb.getMaker():""%>";
			document.getElementById("htxtVerifier" + <%=intidx%>).value = "<%=burstVb.getVerifier()!=0?""+burstVb.getVerifier():""%>";
	<%intidx++;
	}
	if(intRecCount < 20){
		for(intRecCount=intRecCount+1;intRecCount<21;intRecCount++){
		%>
		$('#gridtableID > tbody').append('<tr id="trRowId<%=intRecCount-1%>" <%if(intRecCount%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>><td align="center">&nbsp;</td><td align="left">&nbsp;</td><td align="center">&nbsp;</td><td align="right">&nbsp;</td><td align="right">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td></tr>');
	<%}
				}
			} else {%>
	createControls(20, addProfile);
<%}%>
document.getElementById('idPreviousActionType').value = actionType;
</script>
	<div width="100%" id="divMakerVerifier">
		<div id="addRowGrid">
			<a href="#" title="Add Row"
				onclick="javascript:fnExtraRecAdder(this);" class="msgButton"
				style="text-decoration: none; margin: 0px !important; border-radius: 0px !important;"><message:message
					code="addRow" /></a>
		</div>
		<%
			if (intRecCount >= 1 && "S".equalsIgnoreCase(strSeverity)) {
		%>
		<hr id="hrcol">
		<table style="font-family: Arial; font-weight: bold;" border="0"
			width="100%" cellspacing=0>
			<tr>
				<td width="90%" style="visibility: visible; color: #000;">&nbsp;&nbsp;
					<message:message code="displayingRecords" /> <%=displayMessage%>
				</td>
				<%
					if (index > 1) {
				%>
				<td width="100" class="rgt"
					style="visibility: visible; cursor: pointer;"><img
					id="imgprevious" onclick="navPage1(-1)" src="images/prev_on.gif"
					title="<message:message code="clickToMovePrevious" />"
					style="cursor: hand;"></td>
				<%
					} else {
				%>
				<td width="100" class="rgt" style="visibility: visible;"><img
					id="imgprevious" onclick="" src="images/prev_off.gif" title="">
				</td>
				<%
					}
						if ((index * pageSize) < totalRows) {
				%>
				<td width="100" class="left"
					style="visibility: visible; cursor: pointer;"><img
					id="imgprevious" onclick="navPage1(1);" src="images/next_on.gif"
					title="<message:message code="clickToMoveNext" />"
					style="cursor: hand;"></td>
				<%
					} else {
				%>
				<td width="100" class="left" style="visibility: visible;"><img
					id="imgprevious" onclick="" src="images/next_off.gif" title="">
				</td>
				<%
					}
						if (intRecCount > intDisplaySize)
							intRecCount = intDisplaySize;
				%>
			</tr>
		</table>
		<%
			}
		%>


		<%
			if (!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length() > 0) {
				if ("F".equalsIgnoreCase(strSeverity)) { %>
		<script>
		actionType = '<%=ValidationUtil.isValid(vObjMain.getPreviousActionType())? vObjMain.getPreviousActionType() : actionType%>';
		$.msgBox({
			title:"<message:message code='error' javaScriptEscape='true' />",
		    content:"<%=strResult%>",
		    type:"error"
		});
		</script>
		<%
			} else if ("S".equalsIgnoreCase(strSeverity)) {
		%>
		<script>
			document.frmBurstFlag.txtTotalRows.value = 0;
			showAlert("<message:message code='success' javaScriptEscape='true' />", "<%=strResult%>", '', '');
			enableFormItems(true);
			document.getElementById("divMakerVerifier").style.display='none';
		</script>
		<%
			}
			}
			if (vObjMain.getTotalRows() > 0
					&& "S".equalsIgnoreCase(strSeverity)) {
		%>
		<script type="text/javascript">
	disableKeyFields(true);
</script>
		<%
			}

			if (vObjMain.getTotalRows() == 12) {
		%>
		<script type="text/javascript">
var listSize = document.frmBurstFlag.htxtoffset.value;
for (intidx=0 ; intidx < listSize; intidx++){
	/* changeAddImage(intidx); */
}
</script>
		<%
			}
		%>
		<script type="text/javascript">
	$(function() {
		 
     }); 
  fnUpdateRestrication(); 
   
  function lightcloseQuery(){
		document.getElementById('lightcontentQuery').style.display='none';
		document.getElementById('fadecontentQuery').style.display='none';
		sessionStorage.setItem("popup",'');
	}
	
</script>
		<div id="lightcontentreview" class="white_overlaycontentreview">
			<div class="wowwindow-controlbar">
				<div onclick="lightclosereview();"
					title="<message:message code="clickToClose"/>"
					style="cursor: pointer; background-position: 0px 0px !important; margin-top: 5px;"
					class="x-tool x-tool-toggle x-tool-collapse-west"></div>
				<span class="wowwindow-title"><message:message
						code="rsburst" />&nbsp;&nbsp; <message:message
						code='review' /></span>
			</div>
			<div class="slidingDivreview"
				style="display: block; background-color: #000; height: 500px; width: 560px;">
			</div>
		</div>
		<div id="fadecontentreview" class="black_overlaycontentreview"></div>
		<div id="lightcontentreviewMapping"
			class="white_overlaycontentreviewMapping">
			<div class="wowwindow-controlbar">
				<div onclick="lightclosereviewMapping();"
					title="<message:message code="clickToClose"/>"
					style="cursor: pointer; background-position: 0px 0px !important; margin-top: 5px;"
					class="x-tool x-tool-toggle x-tool-collapse-west"></div>
				<%-- <div id="show_hide"
					title="<message:message code="clickToMinimize"/>"
					style="margin-top: 5px; cursor: pointer;"
					class="x-tool x-tool-toggle "></div>
 --%>				<span class="wowwindow-title"><message:message code="query" /></span>
			</div>
			<div class="slidingDivreviewMapping"
				style="display: block; background-color: #000; height: 500px;">
			</div>
		</div>
		<div id="fadecontentreviewMapping"
			class="black_overlaycontentreviewMapping"></div>
		<div id="lightcontentQuery" class="white_overlaycontent">
			<div class="wowwindow-controlbar">
				<div onclick="lightclose();"
					title="<message:message code="clickToClose"/>"
					style="cursor: pointer; background-position: 0px 0px !important; margin-top: 5px;"
					class="x-tool x-tool-toggle x-tool-collapse-west"></div>
				<div class="minimize"
					title="<message:message code="clickToMinimize"/>"
					style="margin-top: 5px; cursor: pointer;" id="show_hide"></div>
				<span class="wowwindow-title"><message:message
						code="rsburst" />&nbsp;&nbsp; <message:message
						code="query" /></span>
			</div>
			<div class="slidingDiv"
				style="display: block; background-color: #000; height: 500px; width: 560px;">
			</div>
		</div>
		<div id="fadecontentQuery" class="black_overlaycontent"></div>
	
		<div id="lightcontentQuery" class="white_overlaycontent">
			<div class="wowwindow-controlbar">
				<div onclick="lightclose();"
					title="<message:message code="clickToClose"/>"
					style="cursor: pointer; background-position: 0px 0px !important; margin-top: 5px;"
					class="x-tool x-tool-toggle x-tool-collapse-west"></div>
				<div class="minimize"
					title="<message:message code="clickToMinimize"/>"
					style="margin-top: 5px; cursor: pointer;" id="show_hide"></div>
				<span class="wowwindow-title"><message:message
						code="rsburst" />&nbsp;&nbsp; <message:message
						code="query" /></span>
			</div>
			<div class="slidingDiv"
				style="display: block; background-color: #000; height: 500px; width: 560px;">
			</div>
		</div>
		<div id="fadecontentQuery" class="black_overlaycontent"></div>
		
		
		<div id="lightcontentSelf" class=""
			style="display: none; top: 5%; border: 3px solid #005a89; border-top: none; z-index: 25">
			<div class="wowwindow-controlbar">
				<div onclick="lightDailog1PopClose();"
					style="cursor: pointer; background-position: 0px 0px !important; margin-top: 5px;"
					class="x-tool x-tool-toggle x-tool-collapse-west"></div>
				<div class="wowwindow-title">
					<message:message code="emailTo" />
				</div>
			</div>
			<table border="0" width="100%" cellspacing=0 id="tableID">
				<tr>
					<td><textarea name="txtEmailToPop" id="txtEmailToPop"
							class="txt" onblur="EmailToValid()"
							style="border-radius: 4px !important; margin-top: 5px; border: 1px solid #29abe1; overflow: auto; width: 99%;"
							rows="10"></textarea></td>			
				</tr>
				<tr>
				<!-- <td><div style="margin-top:10px">Note : Use ; to add multiple Email Ids.</div></td> -->
				</tr>
			</table>
			<div id="btnSaveClose"
				style="background-color: #D4EEF9 !important; margin-top: 18px;">
				<table border="0" width="200" align="center"
					style="background-color: #D4EEF9 !important">
					<tr>
						<td id="tdApproverec" width="70">
							<div align="center" id="imgSave1">
								<a href="#" style="width: 30px" class="button save savePopUp"
									onclick="fnSavePopUp()" id="buttonSave"
									title="<message:message code="save"/>"><message:message
										code="save" /></a>
							</div>
						</td>
						<td id="tdApproverec" width="70">
							<div align="center" id="imgSave1">
								<a href="#" style="width: 30px" class="button reject closePopUp"
									onclick="fnClosePopUp()" id="buttonSaveClose"
									title="<message:message code="close"/>"><message:message
										code="close" /></a>
							</div>
						</td>
					</tr>
				</table>
			</div>
		</div>

		<div id="lightcontentSubject" class=""
			style="display: none; top: 5%; border: 3px solid #005a89; border-top: none; z-index: 25">
			<div class="wowwindow-controlbar">
				<div onclick="lightDailog2PopClose();"
					style="cursor: pointer; background-position: 0px 0px !important; margin-top: 5px;"
					class="x-tool x-tool-toggle x-tool-collapse-west"></div>
				<div class="wowwindow-title">
					<message:message code="emailsubject" />
				</div>
			</div>
			<table border="0" width="100%" cellspacing=0 id="tableID">
				<tr>
					<td><textarea name="txtEmailSubPop" id="txtEmailSubPop"
							class="txt"
							style="border-radius: 4px !important; margin-top: 5px; border: 1px solid #29abe1; overflow: auto; width: 99%;"
							rows="10"></textarea></td>
				</tr>
			</table>
			<div id="btnSaveClose"
				style="background-color: #D4EEF9 !important; margin-top: 18px;">
				<table border="0" width="200" align="center"
					style="background-color: #D4EEF9 !important">
					<tr>
						<td id="tdApproverec" width="70">
							<div align="center" id="imgSave1">
								<a href="#" style="width: 30px" class="button save savePopUp"
									onclick="fnEmailSub()" id="buttonSave"
									title="<message:message code="save"/>"><message:message
										code="save" /></a>
							</div>
						</td>
						<td id="tdApproverec" width="70">
							<div align="center" id="imgSave1">
								<a href="#" style="width: 30px" class="button reject closePopUp"
									onclick="fnSubClosePopUp()" id="buttonSaveClose"
									title="<message:message code="close"/>"><message:message
										code="close" /></a>
							</div>
						</td>
					</tr>
				</table>
			</div>
		</div>

		<div id="lightcontentbody" class=""
			style="display: none; top: 5%; border: 3px solid #005a89; border-top: none; z-index: 25;width:800px">
			<div class="wowwindow-controlbar">
				<div onclick="lightDailog3PopClose();"
					style="cursor: pointer; background-position: 0px 0px !important; margin-top: 5px;"
					class="x-tool x-tool-toggle x-tool-collapse-west"></div>
				<div class="wowwindow-title">
					<message:message code="emailbody" />
				</div>
			</div>
			<!-- <table border="0" width="100%" cellspacing=0 id="tableID"> -->
			<!-- <script src="js/jquery-1.6.3.js" type="text/javascript"></script> -->
			<script src="js/jquery.cleditor.min.js" type="text/javascript"></script>
			<script src="js/jquery.cleditor.js" type="text/javascript"></script>
			 <script src="js/jquery.cleditor.table.js"></script>
			<script type="text/javascript"> 
    $(document).ready(function () {
        var options = {
            //width: 535,
             height: 460,
            controls: "bold italic underline strikethrough subscript superscript | font size " +
                    "style | color highlight removeformat | bullets numbering | outdent " +
                    "indent | alignleft center alignright justify | undo redo | " +
                    "rule table link  unlink | cut copy paste pastetext | print source"
        };
 
        var editor = $("#editor").cleditor(options)[0];

        var cenH=$('#center').parent().height();
    	var mvH=0;
    	var pagH=0;
    	var disTabH=0;
    	var tabH=0;
    	var actH=0;
    	
    	if($('#tableID').length>0){
    		tabH=$('#tableID').height()+30;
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
     	
    		if($('.dataTables_scrollBody').length>0){
    	    	$('.dataTables_scrollBody').css('max-height',maxDataH + "px");
    	    }  
    		$(window).resize( function () {
    			table.fnAdjustColumnSizing(false);
    			var t = setTimeout(function () { table.fnAdjustColumnSizing(false);}, 100);
            });
 
    });
   </script>
			<table>
				<tr>
					<td><textarea name="editor" id="editor" rows="100" cols="40"></textarea>
					</td>
				</tr>
			</table>
			<div id="btnSaveClose"
				style="background-color: #D4EEF9 !important; margin-top: 28px;">
				<table border="0" width="220" align="center"
					style="background-color: #D4EEF9 !important">
					<tr>
						<td id="tdApproverec" width="70">
							<div align="center" id="imgSave1">
								<a href="#" style="width: 30px" class="button save savePopUp"
									onclick="fnEmailBody()" id="buttonSave"
									title="<message:message code="save"/>"><message:message
										code="save" /></a>
							</div>
						</td>
						<td id="tdApproverec" width="70">
							<div align="center" id="imgSave1">
								<a href="#" style="width: 30px" class="button reject closePopUp"
									onclick="fnBodyClosePopUp()" id="buttonSaveClose"
									title="<message:message code="close"/>"><message:message
										code="close" /></a>
							</div>
						</td>
					</tr>
				</table>
			</div>
		</div>

		<div id="popupDivs"></div>
		<input type="hidden" id="hiddVisonUserId" name="hiddVisonUserId" value="<%=vObjMain.getBurstId()%>" autocomplete="off"> 
		<input type="hidden" id="hiddschedPromptVal" name="hiddschedPromptVal" value="" autocomplete="off"> 
		<input type="hidden" id="hiddtxtscheduleStartDate" name="hiddtxtscheduleStartDate" value="" autocomplete="off"> 
		<input type="hidden" id="hiddtxtendDate" name="hiddtxtendDate" value="" autocomplete="off">
		<input type="hidden" id="hiddtxtformatType" name="hiddtxtformatType" value="" autocomplete="off"> 
		<input type="hidden" id="hiddtxtReportEmptyFlag" name="hiddtxtReportEmptyFlag" value="" autocomplete="off"> 
		<input type="hidden" id="hiddtxtemailTo" name="hiddtxtemailTo" value="" autocomplete="off"> 
		<input type="hidden" id="hiddtxtemailCC" name="hiddtxtemailCC" value="" autocomplete="off"> 
		<input type="hidden" id="hiddtxtScheduleType" name="hiddtxtScheduleType" value="" autocomplete="off"> 
		<input type="hidden" id="hiddtxtScheduleStatus" name="hiddtxtScheduleStatus" value="" autocomplete="off"> 
		<input type="hidden" id="hiddtxtScalingfactor" name="hiddtxtScalingfactor" value="" autocomplete="off"> 
		<input type="hidden" id="hiddtxtSfactorPromt" name="hiddtxtSfactorPromt" value="" autocomplete="off">
		<!-- <input type="hidden" id="hiddtxtpromptValueOne" name="hiddtxtpromptValueOne" value="" autocomplete="off">
<input type="hidden" id="hiddtxtpromptValueTwo" name="hiddtxtpromptValueTwo" value="" autocomplete="off">
<input type="hidden" id="hiddtxtpromptValueThree" name="hiddtxtpromptValueThree" value="" autocomplete="off">
<input type="hidden" id="hiddtxtpromptValueFour" name="hiddtxtpromptValueFour" value="" autocomplete="off">
<input type="hidden" id="hiddtxtpromptValueFive" name="hiddtxtpromptValueFour" value="" autocomplete="off">
<input type="hidden" id="hiddtxtpromptValueSix" name="hiddtxtpromptValueFour" value="" autocomplete="off">
<input type="hidden" id="hiddtxtpromptValueOneDesc" name="hiddtxtpromptValueOneDesc" value="" autocomplete="off">
<input type="hidden" id="hiddtxtpromptValueTwoDesc" name="hiddtxtpromptValueTwoDesc" value="" autocomplete="off">
<input type="hidden" id="hiddtxtpromptValueThreeDesc" name="hiddtxtpromptValueThreeDesc" value="" autocomplete="off">
<input type="hidden" id="hiddtxtpromptValueFourDesc" name="hiddtxtpromptValueFourDesc" value="" autocomplete="off">
<input type="hidden" id="hiddtxtpromptValueFiveDesc" name="hiddtxtpromptValueFiveDesc" value="" autocomplete="off">
<input type="hidden" id="hiddtxtpromptValueSixDesc" name="hiddtxtpromptValueSixDesc" value="" autocomplete="off"> -->
		<input type="hidden" id="hiddtxtPromptCount" name="hiddtxtPromptCount" value="" autocomplete="off"> 
		<input type="hidden" id="hiddtxtTblHeight" name="hiddtxtTblHeight" value="" autocomplete="off"> 
		<input type="hidden" id="hiddtxtTblWidth" name="hiddtxtTblWidth" value="" autocomplete="off"> 
		<input type="hidden" id="hiddtxtSfactor" name="hiddtxtSfactor" value="" autocomplete="off"> 
		<input type="hidden" id="hiddtxtDDExport" name="hiddtxtDDExport" value="" autocomplete="off"> 
		<input type="hidden" id="hiddtxtErrorCodeR" name="hiddtxtErrorCodeR" value="" autocomplete="off"> 
		<input type="hidden" id="hiddtxtburstFlag" name="hiddtxtburstFlag" value="" autocomplete="off"> 
		<input type="hidden" id="hidtxtReporttypeXBRL" name="hidtxtReporttypeXBRL" value="" autocomplete="off"> 
		<input type="hidden" id="hidtxtFormatTypeXBRL" name="hidtxtFormatTypeXBRL" value="" autocomplete="off">

		<div id="lightcontentSelection"
			class="white_overlaycontentreviewselection"
			style="border: 3px solid #004e78 !important; min-width: 598px; left: 24%; top: -5%; margin: auto !important;">
		</div>
		<div id="fadecontentSelection" class="black_overlaycontentselection">
			<input type="hidden" id="hiddenGetReportType" value=""> <input
				type="hidden" id="activeNODE" value="">
		</div>

		<%
			if (queryPopupLength > 2) {
		%>
		<script>
if( sessionStorage.getItem("popup")!=''){
	document.getElementById('lightcontentQuery').style.display='block';
	document.getElementById('fadecontentQuery').style.display='block';
	$("#lightcontentQuery").html(sessionStorage.getItem("popup"));
	
	$(".slidingDiv").slideToggle();
    $(this).toggleClass("expanded");
    if(screen.height<=768){
    	$('.white_overlaycontent').toggleClass("expand1");
    }else{
    	$('.white_overlaycontent').toggleClass("expand");
    }
}
</script>
		<%
			}
		%>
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
	table.fnAdjustColumnSizing(false);
	var t = setTimeout(function () { table.fnAdjustColumnSizing(false);}, 100); 
  </script>
		<style>
#lightcontentreviewMapping {
	background-color: #FFFFFF;
	display: none;
	height: auto;
	position: absolute;
	top: 5%;
	z-index: 26;
}

#lightcontentSelf {
	z-index: 25 !important;
	background-color: #FFFFFF;
	border-top: none;
	display: none;
	left: 0;
	position: absolute;
	right: 0;
	top: 0;
	width: 40%;
	margin: auto;
}

#lightcontentSubject {
	z-index: 25 !important;
	background-color: #FFFFFF;
	border-top: none;
	display: none;
	left: 0;
	position: absolute;
	right: 0;
	top: 0;
	width: 40%;
	margin: auto;
}

#lightcontentbody {
	z-index: 25 !important;
	background-color: #FFFFFF;
	border-top: none;
	display: none;
	left: 0;
	position: absolute;
	right: 0;
	top: 0;
	width: 40%;
	margin: auto;
}

#commonOverlay {
	opacity: 0.6 !important;
}

.magimg {
	cursor: pointer;
	vertical-align: middle;
}

#lightcontentBody {
	min-width: 40%;
}

#rept_bottom_left {
	width: 52%;
	background-color: #fff;
	height: 390px;
	float: left;
}

#rept_bottom_right {
	width: 47%;
	height: 390px;
	background-color: #fff;
	float: right;
}

.promptPopupWindow {
	width: 85%;
}

.width50Percnt {
	width: 50% !important;
}

.width100Percnt {
	width: 100% !important;
}

.left25Percnt {
	left: 25% !important;
}

#rept_bottom_left {
	width: 52%;
	background-color: #fff;
	height: 390px;
	float: left;
}

#rept_bottom_right {
	width: 47%;
	height: 390px;
	background-color: #fff;
	float: right;
}

.x-panel-body p {
	margin: 10px;
	font-size: 12px;
}

.custom-combobox {
	position: relative;
	display: inline-block;
}

.custom-combobox-toggle {
	position: absolute;
	top: 0;
	bottom: 0;
	margin-left: -1px;
	padding: 0;
	/* support: IE7 */
	*height: 1.7em;
	*top: 0.1em;
	width: 20px;
}

.custom-combobox-input {
	margin: 0;
	padding: 0.3em;
}

.custom-combobox-input :disabled {
	margin: 0;
	padding: 0.3em;
	opacity: 0.7;
}

.ui-autocomplete {
	position: absolute;
	top: 0;
	left: 0;
	cursor: default;
}

.ui-front {
	z-index: 100;
}

.ui-menu {
	list-style: none;
	padding: 0;
	margin: 0;
	display: block;
	outline: none;
}

.ui-widget {
	font-family: Arial;
	font-size: 1.1em;
}

.ui-widget-content {
	min-width: 250px;
	width: auto;
	border: 1px solid #50B1FE;
	background: #fff;
	color: #222222;
	z-index: 9998;
	white-space: nowrap;
}

input[disabled].custom-combobox-input {
	width: 250px;
	border: 1px solid #50B1FE;
	background: #eee;
	color: #222222;
	z-index: 9998;
}

input[type="text"].custom-combobox-input :focus {
	width: 250px;
	border: 1px solid #50B1FE;
	box-shadow: 0 0 5px #aaa;
	background: #eee;
	color: #222222;
	z-index: 9998;
}

.ui-corner-all,.ui-corner-top,.ui-corn
er-left,.ui-corner-tl {
	border-top-left-radius: 4px;
}

.ui-corner-all,.ui-corner-top,.ui-corner-right,.ui-corner-tr {
	border-top-right-radius: 4px;
}

.ui-corner-all,.ui-corner-bottom,.ui-corner-left,.ui-corner-bl {
	border-bottom-left-radius: 4px;
}

.ui-corner-all,.ui-corner-bottom,.ui-corner-right,.ui-corner-br {
	border-bottom-right-radius: 4px;
}

.ui-helper-hidden-accessible {
	display: none;
}
 .ui-state-focus,
.ui-widget-content .ui-state-focus,
.ui-widget-header .ui-state-focus {
	border: 1px solid #50B1FE;
	background: #fff;
	font-weight: normal;
	color: #212121;
} 
 .ui-icon-triangle-1-s {
	background: url('images/arrow_bottom.png') no-repeat center;
} 

.ui-button-text-icon-primary .ui-button-icon-primary,.ui-button-text-icons .ui-button-icon-primary,.ui-button-icons-only .ui-button-icon-primary
	{
	left: .5em;
}

.ui-state-default1 {
    padding:0.3em;
    width:115px;
	background: linear-gradient(rgba(99, 158, 189, 1), #004E78) repeat scroll 0% 0% transparent;
}
.ui-state-default {
border: 1px solid #50B1FE !important;
 background: url(images/arrow_bottom.png) no-repeat center;
    font-weight: normal;
    color: #555555;
}
.ui-menu .ui-menu-item {
	width: 260px;
	position: relative;
	margin: 0;
	padding: 3px 1em 3px .4em;
	cursor: pointer;
	min-height: 0; /* support: IE7 */
	/* support: IE10, see #8844 */
	list-style-image:
		url("data:image/gif;base64,R0lGODlhAQABAIAAAAAAAP///yH5BAEAAAAALAAAAAABAAEAAAIBRAA7");
}
 .ui-menu .ui-menu-divider {
	margin: 5px 0;
	height: 0;
	font-size: 0;
	line-height: 0;
	border-width: 1px 0 0 0;
} 
 .ui-menu .ui-state-focus,
.ui-menu .ui-state-active {
	margin: -1px;
	width:100%;
} 
 .ui-menu-icons {
	position: relative;
} 
 .ui-menu-icons .ui-menu-item {
	padding-left: 2em;
} 
.ui-autocomplete {
	max-height: 100px;
	overflow-y: auto;
	/* prevent horizontal scrollbar */
	overflow-x: hidden;
}
/* IE 6 doesn't support max-height
   * we use height instead, but this forces the menu to always be this tall
   */
* html .ui-autocomplete {
	height: 200px;
}
 .exportButtonsHbox{
padding: 5px;
margin-top:5px;
vertical-align:center;
background-color:#ffffff;
height:20px;
border:1px solid #999;
}
 #img1 {
float:left;
	 margin-top:8px; 
}
#img2 {
	float: right;
	 margin-right: -20px; 
}


	 .dataTables_scrollHeadInner{
	background:linear-gradient(#639EBD, #004E78) repeat scroll 0% 0% transparent;
	filter: progid:DXImageTransform.Microsoft.Gradient(startColorstr='#639EBD', endColorstr='#004E78');
	color:#ffffff;
} 
	/*alternate rows of table*/ 
table.dataTable tbody tr {
	/* background-color: #D8E4F4; */
}
borders of table
 table.dataTable.cell-border tbody th, table.dataTable.cell-border tbody td {
    border-right: 1px solid #3D5C71;
    border-top: 1px solid #3D5C71;
} 
 table.dataTable thead th,table.dataTable thead td {
    padding: 3px 2px;
    border-right: 1px solid #3D5C71;
    border-top: 1px solid #3D5C71;
    border-bottom: 1px solid #3D5C71;
    background:linear-gradient(#639EBD, #004E78) repeat scroll 0% 0% transparent;
	filter: progid:DXImageTransform.Microsoft.Gradient(startColorstr='#639EBD', endColorstr='#004E78');
	color:#fff;
} 
 .dataTables_wrapper.no-footer .dataTables_scrollBody {
    border-bottom: 0px;
} 
 table.dataTable tbody td {
    padding: 0px 0px !important;
} 
 table#reptTableHeader tbody tr td{
	padding: 0px 3px;
} 
 table.DTFC_Cloned thead, table.DTFC_Cloned tfoot {
    background:linear-gradient(#639EBD, #004E78) repeat scroll 0% 0% transparent;
	filter: progid:DXImageTransform.Microsoft.Gradient(startColorstr='#639EBD', endColorstr='#004E78');
    color: #fff;
} 
 table.dataTable.no-footer {
    border-bottom: 1px solid #3D5C71;
} 
 Alternating Row for Fixed Column

 SECTIONS 
.section {
	clear: both;
	padding: 0px;
	margin: 0 10px;
}

/*  COLUMN SETUP  */
.col {
	display: block;
	float: left;
	margin: 10px 0 10px 0;
}

.col:first-child {
	margin-left: 0;
}

/*  GROUPING  */
.group:before,.group:after {
	content: "";
	display: table;
}

.group:after {
	clear: both;
}

.group {
	zoom: 1; /* For IE 6/7 */
}

/*  GRID OF THREE  */
.span_3_of_3 {
	width: 100%;
}

.span_2_of_3 {
	width: 66.33%;
}

.span_1_of_3 {
	width: 32.66%;
}

/*  GO FULL WIDTH AT LESS THAN 480 PIXELS */
@media only screen and (max-width: 480px) {
	.col {
		margin: 1% 0 1% 0%;
	}
}

@media only screen and (max-width: 480px) {
	.span_3_of_3 {
		width: 100%;
	}
	.span_2_of_3 {
		width: 100%;
	}
	.span_1_of_3 {
		width: 100%;
	}
}

.left {
	text-align: left;
	width: 20%;
}

.right {
	text-align: right;
	width: 20%;
}

.center {
	text-align: center;
	width: 58%;
}

.x-window-body {
	width: auto !important;
	height: auto !important;
}
/* #fusioncharts-tooltip-element{
    z-index: 999999 !important;
} */
.gridAnchor {
	text-decoration: none !important;
}

.whiteSpace {
	white-space: pre !important;
}
 #reptTableOuter{
	border:1px solid #3D5C71;
	margin:0px auto !important;
} 
 table.dataTable.cell-border tbody tr th:first-child, table.dataTable.cell-border tbody tr td:first-child {
    border-left: 1px solid #3D5C71;
} 
 #partfooter > .x-panel-bwrap > .x-panel-body{
	background-color:#d4eef9; 
} 
 .dashboardTable table{
	width:auto !important;
	margin:auto !important;
	border: 1px solid #ccc !important;
} 
 .dataTables_scrollBody > table {
border-bottom:1px solid #3D5C71 !important;
} 
.msgButtonB {
	/* background: linear-gradient(#32b3e5, #23a0cc) repeat scroll 0 0 transparent; */
	filter: progid:DXImageTransform.Microsoft.Gradient(startColorstr='#32b3e5',
		endColorstr='#23a0cc');
	border: 1px solid #afafaf;
	border-radius: 5px;
	/* color: #ffffff !important; */
	cursor: pointer;
	font-family: Arial;
	font-size: 12px;
	font-weight: bold;
	margin: 2px;
	padding: 5px 10px;
	background-color: #32b3e5;
}

.msgButtonI {
	/* background: linear-gradient(#32b3e5, #23a0cc) repeat scroll 0 0 transparent; */
	filter: progid:DXImageTransform.Microsoft.Gradient(startColorstr='#32b3e5',
		endColorstr='#23a0cc');
	border: 1px solid #afafaf;
	border-radius: 5px;
	/* color: #ffffff !important; */
	cursor: pointer;
	font-family: Arial;
	font-size: 12px;
	font-weight: bold;
	margin: 2px;
	padding: 5px 10px;
	background-color: #32b3e5;
}

.msgButtonU {
	/* background: linear-gradient(#32b3e5, #23a0cc) repeat scroll 0 0 transparent; */
	filter: progid:DXImageTransform.Microsoft.Gradient(startColorstr='#32b3e5',
		endColorstr='#23a0cc');
	border: 1px solid #afafaf;
	border-radius: 5px;
	/* color: #ffffff !important; */
	cursor: pointer;
	font-family: Arial;
	font-size: 12px;
	font-weight: bold;
	margin: 2px;
	padding: 5px 10px;
	background-color: #32b3e5;
}
#frmBurstFlag > #gridtableID_wrapper .ui-state-default1{
	font-size: 12px;
}
</style>
	</div>
</form>