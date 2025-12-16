<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@include file="taglib_includes.jsp"%>
<%@include file="MagnifierFunction.jsp"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@page import="com.vision.util.Constants"%>
<%@page import="com.vision.util.ValidationUtil"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.vb.FrlMemoMappingsNewVb"%>
<%@page import="com.vision.vb.ReportsWriterVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<script type="text/javascript" src="js/StringUtils.js"></script>
<link href="css/ui.fancytree.css" rel="stylesheet"></link> 
<script src="js/jquery-ui.js"></script>
<script src="js/ReportWriterFrl.js"></script>
<link href="css/style.css" rel="stylesheet"></link>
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
  	ArrayList<FrlMemoMappingsNewVb> mergeTableList     = null;
  	String strMakerName       = "";
	String strVerifierName    = "";
	NumSubTabVb vObjNumTab   = null;
	FrlMemoMappingsNewVb vObjMain = null;
	ReportsWriterVb reportsWriterVb = new ReportsWriterVb();
	ArrayList<ReportsWriterVb> arrListReportsWriterVb = null;
	ExceptionCode exceptionCode = null;
	ArrayList<NumSubTabVb> arrListFrlMemoMappingStatus = null;
	ArrayList<NumSubTabVb> arrListBalType = null;
	ArrayList<AlphaSubTabVb> arrListTables = null;
	ArrayList<AlphaSubTabVb> arrListCondition = new ArrayList();
	AlphaSubTabVb alphaSubTabVb = new AlphaSubTabVb();
	alphaSubTabVb.setAlphaSubTab("=");
	alphaSubTabVb.setDescription("=");
	arrListCondition.add(alphaSubTabVb);
	alphaSubTabVb = new AlphaSubTabVb();
	alphaSubTabVb.setAlphaSubTab("!=");
	alphaSubTabVb.setDescription("!=");
	arrListCondition.add(alphaSubTabVb);
	alphaSubTabVb = new AlphaSubTabVb();
	alphaSubTabVb.setAlphaSubTab("LIKE");
	alphaSubTabVb.setDescription("LIKE");
	arrListCondition.add(alphaSubTabVb);
	alphaSubTabVb = new AlphaSubTabVb();
	alphaSubTabVb.setAlphaSubTab(">=");
	alphaSubTabVb.setDescription(">=");
	arrListCondition.add(alphaSubTabVb);
	alphaSubTabVb = new AlphaSubTabVb();
	alphaSubTabVb.setAlphaSubTab("<=");
	alphaSubTabVb.setDescription("<=");
	arrListCondition.add(alphaSubTabVb);
	alphaSubTabVb = new AlphaSubTabVb();
	alphaSubTabVb.setAlphaSubTab("<");
	alphaSubTabVb.setDescription("<");
	arrListCondition.add(alphaSubTabVb);
	alphaSubTabVb = new AlphaSubTabVb();
	alphaSubTabVb.setAlphaSubTab(">");
	alphaSubTabVb.setDescription(">");
	arrListCondition.add(alphaSubTabVb);
	alphaSubTabVb = new AlphaSubTabVb();
	alphaSubTabVb.setAlphaSubTab("IN");
	alphaSubTabVb.setDescription("IN");
	arrListCondition.add(alphaSubTabVb);
	alphaSubTabVb = new AlphaSubTabVb();
	alphaSubTabVb.setAlphaSubTab("NOT IN");
	alphaSubTabVb.setDescription("NOT IN");
	arrListCondition.add(alphaSubTabVb);
	alphaSubTabVb = new AlphaSubTabVb();
	alphaSubTabVb.setAlphaSubTab("IS NULL");
	alphaSubTabVb.setDescription("IS NULL");
	arrListCondition.add(alphaSubTabVb);
	alphaSubTabVb = new AlphaSubTabVb();
	alphaSubTabVb.setAlphaSubTab("IS NOT NULL");
	alphaSubTabVb.setDescription("IS NOT NULL");
	arrListCondition.add(alphaSubTabVb);
	alphaSubTabVb = new AlphaSubTabVb();
	alphaSubTabVb.setAlphaSubTab("BETWEEN");
	alphaSubTabVb.setDescription("BETWEEN");
	arrListCondition.add(alphaSubTabVb);
	alphaSubTabVb = new AlphaSubTabVb();
	alphaSubTabVb.setAlphaSubTab("EXPRESSION");
	alphaSubTabVb.setDescription("EXPRESSION");
	arrListCondition.add(alphaSubTabVb);
	ArrayList<NumSubTabVb> arrListRecordIndicator = null;
	int queryPopupLength = -1;
	String dbOwner = "Vision";
	if(session.getAttribute("QueryPopupResult")!=null){
		String listResult =(String) session.getAttribute("QueryPopupResult");
		queryPopupLength = Integer.parseInt(listResult);
	}
	if(httpses.getAttribute("owner") != null){
		dbOwner = (String)httpses.getAttribute("owner");
	}
	if(httpses.getAttribute("pageLoadValues") != null){
		List list = (ArrayList)httpses.getAttribute("pageLoadValues");
		if (list != null && list.size()>0){
			arrListFrlMemoMappingStatus = (ArrayList) list.get(0);
			arrListRecordIndicator = (ArrayList) list.get(1);
			arrListBalType  = (ArrayList) list.get(2);
			arrListTables  = (ArrayList) list.get(3);
			arrListReportsWriterVb = (ArrayList)list.get(5);
		}
		if(arrListReportsWriterVb!=null && arrListReportsWriterVb.size()>0){
			reportsWriterVb = arrListReportsWriterVb.get(0);
		}
	}
	if("Clear".equalsIgnoreCase(actionType)){
		mergeTableList = new ArrayList();
		vObjMain = new FrlMemoMappingsNewVb();
		mergeTableList.add(vObjMain);
	}
	if(request.getAttribute("QueryResults") != null){
		List queryList = (ArrayList)request.getAttribute("QueryResults");
		actionType = (String)queryList.get(0);
		exceptionCode = (ExceptionCode)queryList.get(1);
		vObjMain = (FrlMemoMappingsNewVb)exceptionCode.getOtherInfo();
		if(exceptionCode.getErrorCode() == 1){
			strSeverity = "S";
			mergeTableList = (ArrayList)exceptionCode.getResponse(); 
		}else{
			strSeverity = "F";
			strResult = exceptionCode.getErrorMsg(); 
		}
		intRecCount = mergeTableList.size();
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
		vObjMain = (FrlMemoMappingsNewVb)exceptionCode.getOtherInfo();
		actionType = exceptionCode.getActionType();
		mergeTableList = (ArrayList)exceptionCode.getResponse();
		intRecCount = mergeTableList.size();
	}
	String strLastMove     = "";
	int intDisplaySize     = Constants.PAGE_DISPLAY_SIZE;
	int intPreviousCount   = 0;
	int intNextCount       = 0;
	long totalRows = vObjMain.getTotalRows();
	int index = (vObjMain.getInternalStatus()==0 ? 1: vObjMain.getInternalStatus());
	int displayMessage = (((index - 1) * pageSize) + 1);
	long dispMsgTot = ((index * pageSize) > vObjMain.getTotalRows() ? vObjMain.getTotalRows() : (index * pageSize));
	long rowsCount = vObjMain.getTotalRows();
%>
<script type="text/javascript" src="js/jquery.dataTables.js"></script>
<script>
var varDbOwner = '<%=dbOwner%>';
actionSeverity = '<%=strSeverity%>';
screenVerificationReqd = '<%=vObjMain.isVerificationRequired()%>';
actionType = '<%=actionType%>';
dynamicRowsSize = '<%=mergeTableList.size()%>';
var intInitIndex = <%if(mergeTableList.size()<=0){%>0<%}else{%><%=mergeTableList.size() > intDisplaySize ? intDisplaySize : mergeTableList.size()-1 %><%}%>;
window.history.forward(-1);
function disableKeyFields(booleanValue){
	document.frmFrlMemoMappingsNew.txtFrlLine.disabled = booleanValue;
	/* document.frmFrlMemoMappingsNew.txtMappingSequence.disabled = booleanValue; */
	document.frmFrlMemoMappingsNew.lstBalType.disabled = booleanValue;
	$('#lstBalType').trigger("liszt:updated");
	 if(booleanValue){
		$("#imgFrlLine").removeAttr('onclick');
		$("#imgFrlLine").css('cursor','default');
	}else if(!booleanValue){
		$("#imgFrlLine").attr( "onclick", "fnFrlWithSourceTypeLocal('txtFrlLine','txtFrlLineDesc','<message:message code='frlLine' />')");
		$("#imgFrlLine").css('cursor','pointer');		
	}
	for( i=0;i <= intInitIndex; i++){
		if(document.getElementById("txtMappingSequence"+i))
			document.getElementById("txtMappingSequence"+i).disabled = booleanValue;
		document.getElementById("txtFilterSequence"+i).disabled = booleanValue;
		document.getElementById("lstRecordIndicator"+i).disabled = booleanValue;
		$('#lstRecordIndicator'+i).trigger("liszt:updated");
	}
}
function fnSubmitPP(){
	sessionStorage.removeItem("popup");
	var output=document.getElementById('lightcontent').innerHTML;
	sessionStorage.setItem("popup",output);
	disableKeyFields(false);
	enableFormItems(false);
	document.frmFrlMemoMappingsNew.txtMainPageTotalRows.value = 0;
	document.frmFrlMemoMappingsNew.txtMainPageInternalStatus.value = 0;
	fnSubmitForm("queryFrlMemoMappingsNew.html","frmFrlMemoMappingsNew");
}
function fnCopy(){
	document.getElementById('idPreviousActionType').value = 'Copy';
	setDynaProfile(dynamicRowsSize, 'Copy',screenVerificationReqd,currentMaker, pAdd, pModify, pDelete, pInquiry, pVerification);
	disableKeyFields(false);
	var intCount = document.frmFrlMemoMappingsNew.htxtoffset.value;
	for (intidx=0 ; intidx < intCount ; intidx++){
		document.getElementById("txtMaker" +intidx).innerHTML = "";
		document.getElementById("txtVerifier" +intidx).innerHTML = "";
	}
	$("#divMakerVerifier > table").css('display','none');
 	$("#divMakerVerifier > hr").css('display','none');
}
var ajx_req1;
function fnQuery(){
	document.getElementById('lightcontentreview').style.display='none';
	document.getElementById('fadecontentreview').style.display='none';
	<%if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length()>0){%>
		sessionStorage.removeItem("popup");
		disableKeyFields(false);
		enableFormItems(false);
		document.frmFrlMemoMappingsNew.txtMappingSequence.value = (document.getElementById('txtMappingSequence0').value).toUpperCase();
		document.frmFrlMemoMappingsNew.txtFilterSequence.value = (document.getElementById('txtFilterSequence0').value).toUpperCase();
		document.frmFrlMemoMappingsNew.lstFilterTable.value = document.getElementById('lstFilterTable0').value;
		document.frmFrlMemoMappingsNew.txtFilterColumn.value = document.getElementById('txtFilterColumn0').value;
		document.frmFrlMemoMappingsNew.lstConditionOperation.value = document.getElementById('lstConditionOperation0').value;
		document.frmFrlMemoMappingsNew.txtConditionValue1.value = document.getElementById('txtConditionValue10').value;
		document.frmFrlMemoMappingsNew.txtConditionValue2.value = document.getElementById('txtConditionValue20').value;
		document.frmFrlMemoMappingsNew.lstFrlMemoMapStatus.value = document.getElementById('lstFrlMemoMapStatus0').value;
		document.frmFrlMemoMappingsNew.lstRecordIndicator.value = document.getElementById('lstRecordIndicator0').value;
		fnSubmitForm("queryFrlMemoMappingsNew.html","frmFrlMemoMappingsNew");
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
	document.frmFrlMemoMappingsNew.txtMappingSequence.value = (document.getElementById('txtMappingSequence0').value).toUpperCase();
	document.frmFrlMemoMappingsNew.txtFilterSequence.value = (document.getElementById('txtFilterSequence0').value).toUpperCase();
	document.frmFrlMemoMappingsNew.lstFilterTable.value = document.getElementById('lstFilterTable0').value;
	document.frmFrlMemoMappingsNew.txtFilterColumn.value = document.getElementById('txtFilterColumn0').value;
	document.frmFrlMemoMappingsNew.lstConditionOperation.value = document.getElementById('lstConditionOperation0').value;
	document.frmFrlMemoMappingsNew.txtConditionValue1.value = document.getElementById('txtConditionValue10').value;
	document.frmFrlMemoMappingsNew.txtConditionValue2.value = document.getElementById('txtConditionValue20').value;
	document.frmFrlMemoMappingsNew.lstFrlMemoMapStatus.value = document.getElementById('lstFrlMemoMapStatus0').value;
	document.frmFrlMemoMappingsNew.lstRecordIndicator.value = document.getElementById('lstRecordIndicator0').value;
	queryString = $("#frmFrlMemoMappingsNew").serialize();
    if(ajx_req1){
	  	ajx_req1.abort();
   	}
    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'queryPopupFrlMemoMappingsNew.html?'+queryString,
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
		 		    $('#lightcontent').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/></p>');
		      }
			}
	  });
}
function fnReviewView(intIndex){
	var frlLine = leBook=document.getElementById('txtFrlLine').value;
	var balType = document.getElementById('lstBalType').value;
	var mappingSequence = document.getElementById('txtMappingSequence'+intIndex).value;
	var filterSequence = document.getElementById('txtFilterSequence'+intIndex).value;	
	var queryString='';
	queryString=queryString+'frlLine='+frlLine;
	queryString=queryString+'&balType='+balType;
	queryString=queryString+'&mappingSequence='+mappingSequence;
	queryString=queryString+'&filterSequence='+filterSequence;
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
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'reviewFrlMemoMappingsNew.html?'+queryString,
		 	 type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		 	 beforeSend: function (){
		 	  		document.getElementById('lightcontentreview').style.display='none';
					document.getElementById('fadecontentreview').style.display='none';	
	     		    showProgressBar();
	  	 	 },complete: function (){
		          	hideProgressBar();
		        	document.getElementById('lightcontentreview').style.display='block';
					document.getElementById('fadecontentreview').style.display='block';	
					$('.slidingDiv1 > .display1').dataTable( {
				 		"scrollY":"450px",
				 		"scrollCollapse": true,
				 		"paging": false,
				 		"searching": false,
				 		"info": false,
				 		"ordering": false,
				 		"destroy": false
				 	});	
	 	     },
		 	  success: function(output) {
			 	 if(output!="" && output!="0"){
				 	 $('#lightcontentreview').html(output);
			      }else{
			 		 $('#lightcontentreview').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/></p>');
			      }
	 			}
		  });
}
function fnClear(){
	fnSubmitForm("clearFrlMemoMappingsNew.html","frmFrlMemoMappingsNew");
}
var array;
var arrayType;
function fnValidate(operation){
	if(!stringHasValue(document.getElementById('txtFrlLine').value)){
		showAlert("<message:message code='frlLine' javaScriptEscape='true' />", "<message:message code='alertPleaseSelectValuefor' javaScriptEscape='true' />&nbsp;<message:message code='frlLine' javaScriptEscape='true' />", 'error', 'txtFrlLine');		
		return false;
	}
	if(document.getElementById('lstBalType').value == '-1'){
		showAlert("<message:message code='balType' javaScriptEscape='true' />", "<message:message code='alertBalType' javaScriptEscape='true' />", 'error', 'lstBalType');		
		return false;
	}
	/* if(!stringHasValue(document.getElementById('txtMappingSequence').value)){
		showAlert("<message:message code='leBook' javaScriptEscape='true' />", "<message:message code='alertPleaseSelectValuefor' javaScriptEscape='true' /> <message:message code='mappingSequence' javaScriptEscape='true' />", 'error', 'txtMappingSequence');		
		return false;
	} */
	var flag = false;
	var intCount = document.frmFrlMemoMappingsNew.htxtoffset.value;
	for (intidx=0 ; intidx < intCount ; intidx++){
		if(document.getElementById("chk"+intidx).checked){
			flag = true;
			if(!fnDoValidate(intidx)){return false;};
			if(!fnValidateDynamicScreens(operation, pVerification,  currentMaker, 'lstFrlMemoMapStatus'+ intidx, "lstRecordIndicator"+ intidx, "htxtdatabasestatus"+ intidx, "txtMaker"+ intidx)){return false;};
		}
	}
	if(flag == false){
		showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertatleastonerow' javaScriptEscape='true' />", 'error', '');
		return false;
	}
	return true;
}
function fnDoValidate(intidx){
	if(!stringHasValue(document.getElementById('txtMappingSequence'+intidx).value)){
		showAlert("<message:message code='mappingSequence' javaScriptEscape='true' />", "<message:message code='alertPleaseSelectValuefor' javaScriptEscape='true' /> <message:message code='mappingSequence' javaScriptEscape='true' />", 'error', "txtMappingSequence"+ intidx);		
		return false;
	}
    if (!stringHasValue(document.getElementById('txtFilterSequence'+intidx).value)){
    	showAlert("<message:message code='filterSequence' javaScriptEscape='true' />", "<message:message code='alertPleaseSelectValuefor' javaScriptEscape='true' /> <message:message code='filterSequence' javaScriptEscape='true' />", 'error', "txtFilterSequence"+ intidx);
		return false;
    }
    if (document.getElementById('lstFilterTable'+intidx).value == '-1'){
    	showAlert("<message:message code='filterTable' javaScriptEscape='true' />", "<message:message code='alertPleaseSelectValuefor' javaScriptEscape='true' /> <message:message code='filterTable' javaScriptEscape='true' />", 'error', "lstFilterTable"+ intidx);
		return false;
    }
    if (!stringHasValue(document.getElementById('txtFilterColumn'+intidx).value)){
    	showAlert("<message:message code='filterColumn' javaScriptEscape='true' />", "<message:message code='alertPleaseSelectValuefor' javaScriptEscape='true' /> <message:message code='filterColumn' javaScriptEscape='true' />", 'error', "txtFilterColumn"+ intidx);
		return false;
    }
    if (document.getElementById('lstConditionOperation'+intidx).value == -1){
    	showAlert("<message:message code='conditionOperation' javaScriptEscape='true' />", "<message:message code='alertPleaseSelectValuefor' javaScriptEscape='true' /> <message:message code='conditionOperation' javaScriptEscape='true' />", 'error', "lstConditionOperation"+ intidx);
		return false;
    }
    if (!stringHasValue(document.getElementById('txtConditionValue1'+intidx).value)){
    	showAlert("<message:message code='conditionValue' javaScriptEscape='true' /> 1", "<message:message code='alertPleaseSelectValuefor' javaScriptEscape='true' /> <message:message code='conditionValue' javaScriptEscape='true' /> 1", 'error', "");
		return false;
    }
    if (!stringHasValue(document.getElementById('txtConditionValue2'+intidx).value) && (document.getElementById('lstConditionOperation'+intidx).value == 'BETWEEN' || document.getElementById('lstConditionOperation'+intidx).value == 'EXPRESSION')){
    	showAlert("<message:message code='conditionValue' javaScriptEscape='true' /> 2", "<message:message code='alertPleaseSelectValuefor' javaScriptEscape='true' /> <message:message code='conditionValue' javaScriptEscape='true' /> 2", 'error', "");
		return false;
    }    
    if (document.getElementById('lstFrlMemoMapStatus'+ intidx).value == -1 || document.getElementById("lstFrlMemoMapStatus" + intidx).value == null){
    	document.getElementById('lstFrlMemoMapStatus'+ intidx).value = 0;
    	 $('#lstFrlMemoMapStatus'+intidx).trigger("liszt:updated");
    }
	return true;
}
function fnAdd(){
	if(fnValidate('Add')){
		fnSubmitForm("addFrlMemoMappingsNew.html","frmFrlMemoMappingsNew");
	}
}
function fnModify(){
	if(fnValidate('Modify')){
		fnSubmitForm("modifyFrlMemoMappingsNew.html","frmFrlMemoMappingsNew");
	}
}
function fnDelete(){
	if(fnValidate('Delete')){
		fnSubmitForm("deleteFrlMemoMappingsNew.html","frmFrlMemoMappingsNew");
	}
}
function fnReject(){
	if(fnValidate('Reject')){
		fnSubmitForm("rejectFrlMemoMappingsNew.html","frmFrlMemoMappingsNew");
	}
}
function fnApprove(){
	if(fnValidate('Approve')){
		fnSubmitForm("approveFrlMemoMappingsNew.html","frmFrlMemoMappingsNew");
	}
}
function fnChangedRecord(intRecordno) {
	document.getElementById("chk"+intRecordno).checked = true;
	fnRowClick(intRecordno);
}
function positionCheck(pos){
	if((pos == 0) || (pos == 1) || (pos == 2) || (pos == 3) || (pos == 4) || (pos == 5) || (pos == 6) || (pos == 7) || (pos == 8) || (pos == 9)){
		return false;
	}
	return true;	
}
function createControls(intVal, profileAdd){
	for(intIndex = 0; intIndex < intVal; intIndex++){
        if(intIndex==0){
        	 addControls(intIndex,false,profileAdd, false);
        }else{
        	 var cls="row2";
             if(intIndex%2 ==0){
                 cls="row1";
             }
			 $('#gridtableID > tbody').append('<tr id="trRowId'+intIndex+'" class="'+cls+'"><td align="center">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td></tr>'); 
        }
    }
}

function addControls(intIndex,enableA,enableAdd, enableB){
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
    //var td14 = document.createElement('td');
    e1.setAttribute('onClick', "fnRowClick("+ intIndex + ")");
    e1.id  = 'trRowId'+ intIndex + '';  
    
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
    td7.align='center';
    td8.align='center';
    td9.align='center';
    td10.align='center';
    td11.align='center';
    td12.align='center';
    td13.align='center';
    //td14.align='center';
    
    td1.innerHTML="<input class=checkbox type=checkbox name='chk" + intIndex + "' id='chk" + intIndex + "' >";     
    td2.innerHTML= "<input class='x-form-text x-form-field' type='text' name='txtMappingSequence"+ intIndex + "' id='txtMappingSequence"+ intIndex + "' value='' style='width:70%;text-transform: uppercase;text-align:right' size=80 maxlength=4 onkeypress='return blockNonNumbers(this, event, false, false);' onBlur='fnOnlyInt(event, this);fnChangedRecord("+ intIndex +");'>";
    td3.innerHTML= "<input class='x-form-text x-form-field' type='text' name='txtFilterSequence"+ intIndex + "' id='txtFilterSequence"+ intIndex + "' value='' style='width:70%;text-transform: uppercase;text-align:right' size=80 maxlength=4 onkeypress='return blockNonNumbers(this, event, false, false);' onBlur='fnOnlyInt(event, this);fnChangedRecord("+ intIndex +");'>";

    strInnerHtml = "<select class='chosen-select lstFilterTableCheck"+ intIndex + "'  style='width:100%' name='lstFilterTable"+ intIndex + "' id='lstFilterTable"+ intIndex + "' onChange=\"fnChangedRecord('"+ intIndex +"',this);\" size=1>";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code="select" /></option>";
     <% for (int intidx = 0; intidx < arrListTables.size(); intidx++){%>
	<%AlphaSubTabVb frAlphaTab = (AlphaSubTabVb) arrListTables.get(intidx);%>
    	strInnerHtml = strInnerHtml + "<option value = '<%=frAlphaTab.getAlphaSubTab()%>' ><%=frAlphaTab.getDescription()%></option>";
 	<%}%>
 	strInnerHtml = strInnerHtml + "</select>";
	td4.innerHTML= strInnerHtml;      

    strInnerHtml = strInnerHtml +"<input class='x-form-text x-form-field' type='text' name='txtFilterColumn"+ intIndex + "' id='txtFilterColumn"+ intIndex + "' value='' style='width:70%;text-transform: uppercase' size=80 maxlength=3 onKeyup='return fnEnterOnlyAlpha(event,this);' onkeypress='return fnEnterOnlyAlpha(event,this);' onBlur='fnEnterOnlyAlpha(event, this);fnChangedRecord("+ intIndex +");'>";
    strInnerHtml = strInnerHtml +"&nbsp;<img src='images/nav_screen_23.png' class='magimg' id='imgFilterColumn"+intIndex+"' onClick=\"fnFilterColumn('txtFilterColumn"+ intIndex + "',"+ intIndex + ",  '<message:message code='filterColumn'/>')\" style='cursor:pointer;' >";
    td5.innerHTML= strInnerHtml;
    	
    /* td4.innerHTML= "<input class='x-form-text x-form-field' type='text' name='txtFilterColumn"+ intIndex + "' id='txtFilterColumn"+ intIndex + "' value='' style='width:70%;text-transform: uppercase' size=80 maxlength=30 onKeyup='return fnEnterOnlyAlpha(event,this);' onkeypress='return fnEnterOnlyAlpha(event,this);' onBlur='fnEnterOnlyAlpha(event, this);fnChangedRecord("+ intIndex +");'>";; */

    strInnerHtml = "<select class='chosen-select' style='width:100%' name='lstConditionOperation"+ intIndex + "'  id='lstConditionOperation"+ intIndex + "' onChange=\"fnChangedRecord('"+ intIndex +"',this);\" size=1>";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code="select" /></option>";
    <% for (int intidx = 0; intidx < arrListCondition.size(); intidx++){%>
	<%AlphaSubTabVb frAlphaTab = (AlphaSubTabVb) arrListCondition.get(intidx);%>
    	strInnerHtml = strInnerHtml + "<option value = '<%=frAlphaTab.getAlphaSubTab()%>' ><%=frAlphaTab.getDescription()%></option>";
 	<%}%>
    strInnerHtml = strInnerHtml + "</select>";
	td6.innerHTML= strInnerHtml;    

	strInnerHtml= "<img src='images/logdetails.gif' class='magimg' id='imgFilePattern"+intIndex+"' onClick=\"fnOpenPopUp('txtConditionValue1"+ intIndex + "','1');fnChangedRecord("+ intIndex +")\" style='cursor:pointer; height:15px;text-align:center' >";
	strInnerHtml= strInnerHtml +"<input class='x-form-text x-form-field' type='hidden' name='txtConditionValue1"+ intIndex + "' id='txtConditionValue1"+ intIndex + "' value='' >";
    td7.innerHTML= strInnerHtml; 

	strInnerHtml= "<img src='images/logdetails.gif' class='magimg' id='imgFilePattern"+intIndex+"' onClick=\"fnOpenPopUp('txtConditionValue2"+ intIndex + "','2');fnChangedRecord("+ intIndex +")\" style='cursor:pointer; height:15px;text-align:center' >";
	strInnerHtml= strInnerHtml +"<input class='x-form-text x-form-field' type='hidden' name='txtConditionValue2"+ intIndex + "' id='txtConditionValue2"+ intIndex + "' value=''>";
    td8.innerHTML= strInnerHtml;     


    strInnerHtml = "<select class='chosen-select' style='width:100%' name='lstFrlMemoMapStatus"+ intIndex + "'  id='lstFrlMemoMapStatus"+ intIndex + "' onChange=\"fnChangedRecord('"+ intIndex +"',this);\" size=1>";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code="select" /></option>";
    <% for (int intidx = 0; intidx < arrListFrlMemoMappingStatus.size(); intidx++){%>
    	<%NumSubTabVb frNumTab = (NumSubTabVb) arrListFrlMemoMappingStatus.get(intidx);%>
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
    td9.innerHTML= strInnerHtml;
    
    strInnerHtml = "<select class='chosen-select' style='width:100%' name='lstRecordIndicator"+ intIndex + "' id='lstRecordIndicator"+ intIndex + "' onChange=\"fnChangedRecord('"+ intIndex +"',this);\" size=1>";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code="select" /></option>";
    <% for (int intidx = 0; intidx < arrListRecordIndicator.size(); intidx++){%>
    	<%NumSubTabVb frNumTab = (NumSubTabVb) arrListRecordIndicator.get(intidx);%>
	    	strInnerHtml = strInnerHtml + "<option value = '<%=frNumTab.getNumSubTab()%>' ><%=frNumTab.getDescription()%></option>";
     <%}%>
    strInnerHtml = strInnerHtml + "</select>";
	td10.innerHTML= strInnerHtml;
	
    td11.innerHTML= "<label type=text style='text-align:center;width: 50px;color:#000;' name='txtMaker" + intIndex + "' id='txtMaker" + intIndex + "'/>";
    td12.innerHTML= "<label type=text style='text-align:center;width: 50px;color:#000;' name='txtVerifier" + intIndex + "' id='txtVerifier" + intIndex + "' />";
	if(enableA == true || enableA =="true"){
		td13.innerHTML="<a onClick='javascript:fnReviewView("+intIndex+");fnRevDrag();' style='cursor:hand;color:#4D6096;' href='#' name='Review"+intIndex+"'><message:message code='view' /></a>"; 
	}else{
    	td13.innerHTML="<a style='color: gray;'><message:message code='view' /></a>";
    }
/* 	if(enableB == true || enableB =="true"){
		td14.innerHTML="<a onClick='javascript:fnTuning("+intIndex+");' style='cursor:hand;color:#4D6096;' href='#' name='Hint"+intIndex+"'>Hint</a>";
	}else{
    	td14.innerHTML="<a style='color: gray;'>Hint</a>";
    } */
    if((enableAdd == true || enableAdd =="true") && addProfile){
    	strInnerHtml= " <img id = 'imgAddCtrl" + intIndex + "' onclick='javascript:fnExtraRecAdder(this);' src='images/NewRecord.png' style='cursor:pointer;'>";
    }else{strInnerHtml= "<img id = 'imgAddCtrl" + intIndex + "' src='images/minus.gif' style='cursor:pointer;'>";}
    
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
//	e1.appendChild(td14);
	
	if(intIndex==0){
		tableObj.getElementsByTagName('tbody')[0].appendChild(e1);
	}else{
		if($('#gridtableID > tbody > tr#trRowId'+intIndex+'').length > 0){
		    $('#trRowId'+intIndex+'').attr('onClick', "fnRowClick("+ intIndex + ")");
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
			$('#gridtableID > tbody > tr#trRowId'+intIndex+'').append(td13);
			//$('#gridtableID > tbody > tr#trRowId'+intIndex+'').append(td14);
		}else{
			tableObj.getElementsByTagName('tbody')[0].appendChild(e1);
		}
	}
	if(intIndex > 19){
		document.frmFrlMemoMappingsNew.htxtoffset.value = intIndex + 1;
		$('#gridtableID > tbody').append('<tr id="trRowId'+intIndex+'" class="'+cls+'"><td align="center">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td></tr>');
	}
 }
function fnExtraRecAdder(Obj){
    elename = '';
	var intidx = 0
	var check = 0;
	var intCount = document.frmFrlMemoMappingsNew.htxtoffset.value;
	for (intidx=intCount-1 ; intidx < intCount ; intidx++){
		check = 0;
		if(!fnDoValidate(intidx)){return false;};
	}
	  intidx = intidx + 1;
      addControls(intidx-1,false,true, false);
	  document.frmFrlMemoMappingsNew.htxtoffset.value = intidx;
	  elename = "htxtrecordflag" + (intidx-1);
	  document.getElementById(elename).value = '0';
	
	  var config = {
	  	      '.chosen-select'           : {},
	  	      '.chosen-select-deselect'  : {allow_single_deselect:true},
	  	      '.chosen-select-no-single' : {disable_search_threshold:10},
	  	      '.chosen-select-no-results': {no_results_text:'Oops, nothing found!'},
	  	      '.chosen-select-width'     : {width:"100%"}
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
	var tottalRowCount =document.frmFrlMemoMappingsNew.htxtoffset.value;
	for(var idx=0; idx < tottalRowCount; idx++){
		fnRowClick(idx);
	} 	
}  
function changeAddImage(index){
/* 	var Obj =  document.getElementById('imgAddCtrl'+index);
	if(Obj.style) { Obj.style.cursor = "";}
	Obj.src='images/minus.gif';
	Obj.disabled=true; */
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
	fnSubmitForm("queryFrlMemoMappingsNew.html","frmFrlMemoMappingsNew");
}
function enableFormItems(booleanValue){
	var limit = document.frmFrlMemoMappingsNew.elements.length;
	for (i=0;i<limit;i++) {
		document.frmFrlMemoMappingsNew.elements[i].disabled = booleanValue;
	}
	var intCount = document.frmFrlMemoMappingsNew.htxtoffset.value;
}
var tdColor = 0;
function MergeGridCells() {
	var first_instance_td = null;
	var first_instance_td_Val = null;
	var rowspan = 1;
	// iterate through rows
	$("#gridtableID tbody").find('tr').each(function () {
	
		var dimension_td = $(this).find("td:eq(1)");
		var dimension_td_Val = $(this).find("td:eq(1) input").val();
		
		if (first_instance_td == null && first_instance_td_Val == null) {
			first_instance_td = dimension_td;
			first_instance_td_Val = dimension_td_Val;
   		} else if (dimension_td_Val == first_instance_td_Val) {
			dimension_td.remove();
			++rowspan;
			first_instance_td.attr('rowspan', rowspan);
			if(tdColor==0)
				first_instance_td.attr('style',  'background-color:lightgreen')
			else
				first_instance_td.attr('style',  'background-color:limegreen')
		} else {
			first_instance_td = dimension_td;
			first_instance_td_Val = dimension_td_Val;
			rowspan = 1;
			if(tdColor==0)
				tdColor=1;
			else
				tdColor=0;
		}
	});
}
$(document).ready(function(){
	$('#example').dataTable();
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
	var dataH=cenH - (tabH + pagH + mvH + disTabH + 10); 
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
	                  { width: "3%" },
	                  { width: "4%" },
	                  { width: "4%" },
	                  { width: "10%" },
	                  { width: "16%" },
	                  { width: "10%" },
	                  { width: "10%" },
	                  { width: "8%" },
	                  { width: "8%" },
	                  { width: "8%" },
	                  { width: "6%" },
	                  { width: "6%" },
	                  { width: "6%" },
	                  { width: "3%" }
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
function  fnFrlLineLocal(txtFrlLine, txtFrlLineDesc,title){
	var query = "SELECT FRL_LINE, FRL_DESCRIPTION FROM FRL_LINES WHERE FRL_STATUS IN (0,2)";
	var frlLine = document.getElementById(txtFrlLine).value;
	if(stringHasValue(frlLine)){
		query =  query+" AND FRL_LINE LIKE ___"+frlLine+"---!";
	}
	query = query + " ORDER BY FRL_LINE";
	fnQueryString(txtFrlLine,'', txtFrlLineDesc, "<message:message code='frlLine'/>", "<message:message code='description'/>", '', title, query, 2,'FRL_DESCRIPTION');
}
function  fnFilterColumn(txtFilterTableNew, index ,title){
    if (document.getElementById('lstFilterTable'+index).value == '-1'){
    	showAlert("<message:message code='filterTable' javaScriptEscape='true' />", "<message:message code='alertPleaseSelectValuefor' javaScriptEscape='true' /> <message:message code='filterTable' javaScriptEscape='true' />", 'error', "lstFilterTable"+ index);
		return false;
    }
    var filterTable =  document.getElementById('lstFilterTable'+index).value;
    var filterColumn =  document.getElementById('txtFilterColumn'+index).value;
	/* var query = "SELECT COLUMN_NAME, REPLACE( INITCAP(COLUMN_NAME), '_', ' ' )  DESCTPTION FROM ALL_TAB_COLS WHERE TABLE_NAME = '"+filterTable+"' AND OWNER = '"+varDbOwner+"' AND (COLUMN_NAME NOT LIKE ____NT' AND COLUMN_NAME NOT LIKE ____AT'  AND COLUMN_NAME NOT LIKE ____STATUS') AND COLUMN_NAME NOT IN ('INTERNAL_STATUS', 'MAKER', 'VERIFIER', 'RECORD_INDICATOR', 'DATE_CREATION', 'DATE_LAST_MODIFIED') ";
	 */
	 var query = "	Select Upper(LTrim(RTrim(COLUMN_NAME))) COLUMN_NAME, REPLACE( dbo.InitCap(COLUMN_NAME), '_', ' ' ) DESCTPTION "+
	 "FROM information_schema.columns WHERE TABLE_NAME = '"+filterTable+"' AND TABLE_CATALOG = '"+varDbOwner+"' "+
	 " AND (COLUMN_NAME NOT LIKE ____NT' AND COLUMN_NAME NOT LIKE ____AT' AND COLUMN_NAME NOT LIKE ____STATUS')"+
	 " AND COLUMN_NAME NOT IN ('INTERNAL_STATUS', 'MAKER', 'VERIFIER', 'RECORD_INDICATOR', 'DATE_CREATION', 'DATE_LAST_MODIFIED') order by column_name ";

	if("FIN_HEADERS"==filterTable){
		/* query = " select t1.* from "+
			" (select column_name, REPLACE( INITCAP(COLUMN_NAME), '_', ' ' ) DESCTPTION  from ALL_TAB_COLS where table_name = 'FIN_DLY_HEADERS' "+
			" intersect "+
			" select column_name, REPLACE( INITCAP(COLUMN_NAME), '_', ' ' ) DESCTPTION  from ALL_TAB_COLS where table_name = 'FIN_MTH_BALANCES' "+
			" intersect "+
			" select column_name, REPLACE( INITCAP(COLUMN_NAME), '_', ' ' ) DESCTPTION  from ALL_TAB_COLS where table_name = 'FIN_HISTORY_HEADERS' "+
			" AND (COLUMN_NAME NOT LIKE ____NT' AND COLUMN_NAME NOT LIKE ____AT' 
			AND COLUMN_NAME NOT LIKE ____STATUS') AND COLUMN_NAME NOT IN
			('INTERNAL_STATUS', 'MAKER', 'VERIFIER', 'RECORD_INDICATOR', 'DATE_CREATION', 'DATE_LAST_MODIFIED')) t1, "+
			" ALL_TAB_COLS t2 where t2.owner = '"+varDbOwner+"' and  t2.table_name = 'FIN_DLY_HEADERS' "+
			" and t1.column_name = t2.column_name "+
			" order by t2.column_id " */
			query = " select t1.* from "+
			" (select Upper(LTrim(RTrim(COLUMN_NAME))) COLUMN_NAME, REPLACE( dbo.InitCap(COLUMN_NAME), '_', ' ' ) DESCTPTION FROM information_schema.columns WHERE TABLE_NAME = 'FIN_DLY_HEADERS' "+
			" intersect "+
			" Select Upper(LTrim(RTrim(COLUMN_NAME))) COLUMN_NAME, REPLACE( dbo.InitCap(COLUMN_NAME), '_', ' ' ) DESCTPTION FROM information_schema.columns WHERE TABLE_NAME = 'FIN_MTH_BALANCES' "+
			" intersect "+
			" Select Upper(LTrim(RTrim(COLUMN_NAME))) COLUMN_NAME, REPLACE( dbo.InitCap(COLUMN_NAME), '_', ' ' ) DESCTPTION FROM information_schema.columns WHERE TABLE_NAME = 'FIN_HISTORY_HEADERS' "+
			" AND (COLUMN_NAME NOT LIKE ____NT' AND COLUMN_NAME NOT LIKE ____AT'  AND COLUMN_NAME NOT LIKE ____STATUS') AND COLUMN_NAME NOT IN ('INTERNAL_STATUS', 'MAKER', 'VERIFIER', 'RECORD_INDICATOR', 'DATE_CREATION', 'DATE_LAST_MODIFIED')) t1, "+
			" information_schema.columns t2 where t2.TABLE_CATALOG = '"+varDbOwner+"' and  t2.table_name = 'FIN_DLY_HEADERS' "+
			" and t1.column_name = t2.column_name "+
			" order by column_name " 
		//	alert("query:"+query)
	}
	if(stringHasValue(filterColumn) && "FIN_HEADERS"!=filterTable){
		query =  query+" AND COLUMN_NAME LIKE ___"+filterColumn+"---!";
	}
	/* query = query + " ORDER BY 1"; */
	fnQueryString(txtFilterTableNew,'', '', "<message:message code='filterColumn'/>", "<message:message code='description'/>", '', title, query, 0,'COLUMN_NAME');
}
function testSampleReport() {
	if(!stringHasValue(document.getElementById('txtFrlLine').value)){
		showAlert("<message:message code='frlLine' javaScriptEscape='true' />", "<message:message code='alertPleaseSelectValuefor' javaScriptEscape='true' />&nbsp;<message:message code='frlLine' javaScriptEscape='true' />", 'error', 'txtFrlLine');		
		return false;
	}
	/* if(document.getElementById('lstBalType').value == '-1'){
		showAlert("<message:message code='balType' javaScriptEscape='true' />", "<message:message code='alertBalType' javaScriptEscape='true' />", 'error', 'lstBalType');		
		return false;
	} */
	
	var reportId=document.getElementById('hTxtFrlReportId').value;
	var promptId1=document.getElementById('hTxtFrlPromptId1').value;
	var promptId2=document.getElementById('hTxtFrlPromptId2').value;
	var promptId3=document.getElementById('hTxtFrlPromptId3').value;
	var promptId4=document.getElementById('hTxtFrlPromptId4').value;
	var promptId5=document.getElementById('hTxtFrlPromptId5').value;
	var promptId6=document.getElementById('hTxtFrlPromptId6').value;
	
	var templateName=document.getElementById('hTxtFrlTemplateName').value;
	
	var PromptID1Label=document.getElementById('hTxtFrlPromptID1Label1').value;
	var PromptID2Label=document.getElementById('hTxtFrlPromptID1Label2').value;
	var PromptID3Label=document.getElementById('hTxtFrlPromptID1Label3').value;
	var PromptID4Label=document.getElementById('hTxtFrlPromptID1Label4').value;
	var PromptID5Label=document.getElementById('hTxtFrlPromptID1Label5').value;
	var PromptID6Label=document.getElementById('hTxtFrlPromptID1Label6').value;

	var PromptPosition1=document.getElementById('hTxtFrlPromptPosition1').value;
	var PromptPosition2=document.getElementById('hTxtFrlPromptPosition2').value;
	var PromptPosition3=document.getElementById('hTxtFrlPromptPosition3').value;
	var PromptPosition4=document.getElementById('hTxtFrlPromptPosition4').value;
	var PromptPosition5=document.getElementById('hTxtFrlPromptPosition5').value;
	var PromptPosition6=document.getElementById('hTxtFrlPromptPosition6').value;
	 
	var DependentPrompt1=document.getElementById('hTxtFrlDependentPrompts1').value;
	var DependentPrompt2=document.getElementById('hTxtFrlDependentPrompts2').value;
	var DependentPrompt3=document.getElementById('hTxtFrlDependentPrompts3').value;
	var DependentPrompt4=document.getElementById('hTxtFrlDependentPrompts4').value;
	var DependentPrompt5=document.getElementById('hTxtFrlDependentPrompts5').value;
	var DependentPrompt6=document.getElementById('hTxtFrlDependentPrompts6').value;

	var queryString = 'reportId='+reportId+'&promptId1='+promptId1+'&promptId2='+promptId2+'&promptId3='+promptId3+'&promptId4='+promptId4+'&promptId5='+promptId5+'&promptId6='+promptId6+'&templateName='+templateName+'';
	queryString = queryString+'&promptLabel1=' +PromptID1Label+'&promptLabel2=' +PromptID2Label+'&promptLabel3=' +PromptID3Label+'&promptLabel4=' +PromptID4Label+'&promptLabel5=' +PromptID5Label+'&promptLabel6=' +PromptID6Label+'&promptPosition1=' +PromptPosition1+'&promptPosition2=' +PromptPosition2+'&promptPosition3=' +PromptPosition3+'&promptPosition4=' +PromptPosition4+'&promptPosition5=' +PromptPosition5+'&promptPosition6=' +PromptPosition6;
	queryString = queryString+'&dependentPrompts1='+DependentPrompt1+'&dependentPrompts2='+DependentPrompt2+'&dependentPrompts3='+DependentPrompt3+'&dependentPrompts4='+DependentPrompt4+'&dependentPrompts5='+DependentPrompt5+'&dependentPrompts6='+DependentPrompt6;
	queryString = queryString+"&frlMemoMapSampleFrlLine="+document.getElementById('txtFrlLine').value;
	queryString = queryString+"&frlMemoMapSampleBalType=ALL";
	 if(ajx_req1){
		  	ajx_req1.abort();
	   	}
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({
       url: 'ReportPrompts.html?' + queryString,
      type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
       async: false,
       cache: false,
       beforeSend: function (){
           showProgressBar();
       },complete: function (){
        	if($.browser.msie  && parseInt($.browser.version, 10) == 9){
       	   		if($('#rept_bottom > #rept_bottom_left > .popupTreeArea').length > 0){
       		 		 $('#rept_bottom > #rept_bottom_left > .popupTreeArea').css({'background':'url(images/TreeGradientBg20x20.png) repeat'});
       	  		}
       		} 
		   	var Winwidth = $(window).width();
			if(Winwidth > 1280){
			   $('#rept_popup > #promptForm > #rept_bottom > #rept_bottom_right > .reptPromtRow > .rptPromtLabel').css({"width":"auto","min-width":"28%","max-width":"40%"});
			}	
			if ($('#scalingFactor_chosen').length > 0){	
         		$('#scalingFactorTable').css('width', '200px');
         		$('#scalingFactor_chosen').css('width', '100px');
         		if (GetIEVersion() > 0){
         			if(Winwidth == 1366){
         				$('#rept_top').css('height', '26px');
	           		$('#scalingFactorTable').css('width', '180px');
   				  }	
        		 }
         	  }
       	hideProgressBar();
       },success: function (output){
           if (output != "" && output != "0"){	 
            	$('#popupDivs').append("<div id='rept_popup' class='x-hidden'></div>");
                $('#rept_popup').html(output);
           }else{
           	    $('#popupDivs').append("<div id='rept_popup' class='x-hidden'></div>");
               $('#rept_popup').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound" javaScriptEscape="true" /></p>');
           }
       }
   });
   var repTitle= document.getElementById('hTxtFrlReportTitle').value
   	   if(!stringHasValue(repTitle)){
   	 	  repTitle="FRL Memo";
   	   }
   
   winPrompt = new Ext.Window({
   	constrain:true,
       closeAction: 'hide',
       title: repTitle,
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
       	hide:function(){ // Prompt Close event
           	winPrompt.destroy();
           	}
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
		   && document.getElementById('rept_bottom_right').style.display != 'none'){
	           $('.promptPopupWindow').css('left','9%');
	           $('.promptPopupWindow').css('min-width','50%');
	    }else if(($('#rept_popup > #promptForm > #rept_bottom > #rept_bottom_right').length > 0 
		        && $('#rept_popup > #promptForm > #rept_bottom > #rept_bottom_left').length > 0) 
		        && (document.getElementById('rept_bottom_left').style.display == 'none'
		        || document.getElementById('rept_bottom_right').style.display == 'none')){
	    	   $(".promptPopupWindow").addClass("width50Percnt");
	    	   $('#rept_bottom_left').addClass("width100Percnt");
	    	   $('#rept_bottom_right').addClass("width100Percnt");
	    	   $(".promptPopupWindow").addClass("left25Percnt");
	    }else if(($('#rept_popup > #promptForm > #rept_bottom > #rept_bottom_right').length > 0 
		        && $('#rept_popup > #promptForm > #rept_bottom > #rept_bottom_left').length > 0) 
		        && (document.getElementById('rept_bottom_left').style.display != 'none'
			    || document.getElementById('rept_bottom_right').style.display == 'none')){
	    	   $(".promptPopupWindow").addClass("width50Percnt");
	    	   $('#rept_bottom_left').addClass("width100Percnt");
	    	   $(".promptPopupWindow").addClass("left25Percnt");
	    }else if(($('#rept_popup > #promptForm > #rept_bottom > #rept_bottom_right').length > 0 
			    && $('#rept_popup > #promptForm > #rept_bottom > #rept_bottom_left').length > 0) 
			    && (document.getElementById('rept_bottom_left').style.display == 'none'
			    || document.getElementById('rept_bottom_right').style.display != 'none')){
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
	    	setTimeout(function(){
      			if($('div.msgBox').length > 0){
      			 	 document.getElementById('dialog_overlay').style.display = 'block';
			    	 $('.promptPopupWindow').css('z-index','100');
			    	 $('input.msgButton').on('click',function(){
			    		 document.getElementById('dialog').style.display = 'none';
						 document.getElementById('dialog_overlay').style.display = 'none';
			    		 $('.promptPopupWindow').css('z-index','9993');
			    	 });
			    }
	    	},100);
}
function fnTuning(intIndex){
	var frlLine = leBook=document.getElementById('txtFrlLine').value;
	var mappingSequence = document.getElementById('txtMappingSequence'+intIndex).value;
	var queryString='';
	queryString=queryString+'frlLine='+frlLine;
	queryString=queryString+'&mappingSequence='+mappingSequence;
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
    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'addFrlTuning.htm?'+queryString,
type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	 	 beforeSend: function (){
 	  		document.getElementById('lightcontentSelection1').style.display='none';
			document.getElementById('fadecontentSelection1').style.display='none';	
 		        showProgressBar();
 	     },complete: function (){
          	hideProgressBar();
        	document.getElementById('lightcontentSelection1').style.display='block';
			document.getElementById('fadecontentSelection1').style.display='block';
			$('.white_overlaycontentreviewselection1').css('left','15%');
        	$('.white_overlaycontentreviewselection1').css('top','4%');		
         },
	 	  success: function(output) {
		 	 if(output!="" && output!="0"){
			 	 $('#lightcontentSelection1').html(output);
		      }else{
		 		 $('#lightcontentSelection1').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/></p>');
		      }
 			}
	  });
}

</script>
<form method="POST" name="frmFrlMemoMappingsNew" id="frmFrlMemoMappingsNew">
	<input type="hidden" name="MainPageInternalStatus" id="txtMainPageInternalStatus" value="<%=vObjMain.getInternalStatus() %>" />
	<input type="hidden" name="MainPageCurrentPage" id="txtMainPageCurrentPage" value="<%=vObjMain.getCurrentPage() %>" />
	<input type="hidden" name="MainPageTotalRows" id="txtMainPageTotalRows" value="<%=vObjMain.getTotalRows() %>" />
	<input type="hidden" name="txtRecodCount" value="<%=intRecCount%>" />
	<input type="hidden" name="isPagination" id="isPagination" value="false" />
	<input type="hidden" name="htxtoffset" value="<%=mergeTableList.size()%>">
	<input type="hidden" name="filterSequence" id="txtFilterSequence" value="<%=vObjMain.getFilterSequence()%>" />
	<input type="hidden" name="filterTable" id="lstFilterTable" value="<%=vObjMain.getFilterTable()%>" />
	<input type="hidden" name="filterColumn" id="txtFilterColumn" value="<%=vObjMain.getFilterColumn()%>" />
	<input type="hidden" name="conditionOperation" id="lstConditionOperation" value="<%=vObjMain.getConditionOperation()%>" />
	<input type="hidden" name="conditionValue1" id="txtConditionValue1" value="<%=vObjMain.getConditionValue1()%>" />
	<input type="hidden" name="conditionValue2" id="txtConditionValue2" value="<%=vObjMain.getConditionValue2()%>" />
	<input type="hidden" name="frlMemoMapStatus" id="lstFrlMemoMapStatus" value="<%=vObjMain.getFrlMemoMapStatus()%>" />
	<input type="hidden" name="recordIndicator" id="lstRecordIndicator" value="<%=vObjMain.getRecordIndicator()%>" />
	<input type="hidden" id="idPreviousActionType" name="previousActionType" />
	<input type="hidden" name="mappingSequence" id="txtMappingSequence" value="<%=vObjMain.getMappingSequence()%>">
	
	<input type="hidden" id="hiddtxtSfactorPromt" name="hiddtxtSfactorPromt" value="">
	<input type="hidden" id="hiddtxtSfactor" name="hiddtxtSfactor" value="">
	<input type="hidden" id="hiddtxtDDExport" name="hiddtxtDDExport" value="">
	<input type="hidden" id="hiddtxtErrorCodeR" name="hiddtxtErrorCodeR" value="">
	
	<input type="hidden" id="hTxtFrlReportId" name="hTxtFrlReportId" value="<%=reportsWriterVb.getReportId()%>">
	<input type="hidden" id="hTxtFrlReportTitle" name="hTxtFrlReportTitle" value="<%=reportsWriterVb.getReportTitle()%>">
	<input type="hidden" id="hTxtFrlPromptId1" name="hTxtFrlPromptId1" value="<%=reportsWriterVb.getPromptId1()%>">
	<input type="hidden" id="hTxtFrlPromptId2" name="hTxtFrlPromptId2" value="<%=reportsWriterVb.getPromptId2()%>">
	<input type="hidden" id="hTxtFrlPromptId3" name="hTxtFrlPromptId3" value="<%=reportsWriterVb.getPromptId3()%>">
	<input type="hidden" id="hTxtFrlPromptId4" name="hTxtFrlPromptId4" value="<%=reportsWriterVb.getPromptId4()%>">
	<input type="hidden" id="hTxtFrlPromptId5" name="hTxtFrlPromptId5" value="<%=reportsWriterVb.getPromptId5()%>">
	<input type="hidden" id="hTxtFrlPromptId6" name="hTxtFrlPromptId6" value="<%=reportsWriterVb.getPromptId6()%>">
	<input type="hidden" id="hTxtFrlPromptPosition1" name="hTxtFrlPromptPosition1" value="<%=reportsWriterVb.getPromptPosition1()%>">
	<input type="hidden" id="hTxtFrlPromptPosition2" name="hTxtFrlPromptPosition2" value="<%=reportsWriterVb.getPromptPosition2()%>">
	<input type="hidden" id="hTxtFrlPromptPosition3" name="hTxtFrlPromptPosition3" value="<%=reportsWriterVb.getPromptPosition3()%>">
	<input type="hidden" id="hTxtFrlPromptPosition4" name="hTxtFrlPromptPosition4" value="<%=reportsWriterVb.getPromptPosition4()%>">
	<input type="hidden" id="hTxtFrlPromptPosition5" name="hTxtFrlPromptPosition5" value="<%=reportsWriterVb.getPromptPosition5()%>">
	<input type="hidden" id="hTxtFrlPromptPosition6" name="hTxtFrlPromptPosition6" value="<%=reportsWriterVb.getPromptPosition6()%>">
	<input type="hidden" id="hTxtFrlDependentPrompts1" name="hTxtFrlDependentPrompts1" value="<%=reportsWriterVb.getPromptMacroMappings1()%>">
	<input type="hidden" id="hTxtFrlDependentPrompts2" name="hTxtFrlDependentPrompts2" value="<%=reportsWriterVb.getPromptMacroMappings2()%>">
	<input type="hidden" id="hTxtFrlDependentPrompts3" name="hTxtFrlDependentPrompts3" value="<%=reportsWriterVb.getPromptMacroMappings3()%>">
	<input type="hidden" id="hTxtFrlDependentPrompts4" name="hTxtFrlDependentPrompts4" value="<%=reportsWriterVb.getPromptMacroMappings4()%>">
	<input type="hidden" id="hTxtFrlDependentPrompts5" name="hTxtFrlDependentPrompts5" value="<%=reportsWriterVb.getPromptMacroMappings5()%>">
	<input type="hidden" id="hTxtFrlDependentPrompts6" name="hTxtFrlDependentPrompts6" value="<%=reportsWriterVb.getPromptMacroMappings6()%>">
	
	<input type="hidden" id="hTxtFrlReportType" name="hTxtFrlReportType" value="<%=reportsWriterVb.getReportType()%>">
	<input type="hidden" id="hTxtFrlReportIdDD" name="hTxtFrlReportIdDD" value="<%=reportsWriterVb.getDdReportId()%>">
	<input type="hidden" id="hTxtFrlProcedure" name="hTxtFrlProcedure" value="<%=reportsWriterVb.getProcedure1()%>">
	<input type="hidden" id="hTxtFrlOrientation" name="hTxtFrlOrientation" value="<%=reportsWriterVb.getOrientation()%>">
	<input type="hidden" id="hTxtFrlLabelRowCount" name="hTxtFrlLabelRowCount" value="<%=reportsWriterVb.getLabelRowCount()%>">
	<input type="hidden" id="hTxtFrlLabelColCount" name="hTxtFrlLabelColCount" value="<%=reportsWriterVb.getLabelColCount()%>">
	<input type="hidden" id="hTxtFrlTemplateName" name="hTxtFrlTemplateName" value="<%=reportsWriterVb.getTemplateName()%>">
	<input type="hidden" id="hTxtFrlScalingFactor" name="hTxtFrlScalingFactor" value="<%=reportsWriterVb.getScalingFactor()%>">

	<input type="hidden" id="hTxtFrlPromptID1Label1" name="hTxtFrlPromptID1Label1" value="<%=reportsWriterVb.getPromptLabel1()%>">
	<input type="hidden" id="hTxtFrlPromptID1Label2" name="hTxtFrlPromptID1Label2" value="<%=reportsWriterVb.getPromptLabel2()%>">
	<input type="hidden" id="hTxtFrlPromptID1Label3" name="hTxtFrlPromptID1Label3" value="<%=reportsWriterVb.getPromptLabel3()%>">
	<input type="hidden" id="hTxtFrlPromptID1Label4" name="hTxtFrlPromptID1Label4" value="<%=reportsWriterVb.getPromptLabel4()%>">
	<input type="hidden" id="hTxtFrlPromptID1Label5" name="hTxtFrlPromptID1Label5" value="<%=reportsWriterVb.getPromptLabel5()%>">
	<input type="hidden" id="hTxtFrlPromptID1Label6" name="hTxtFrlPromptID1Label6" value="<%=reportsWriterVb.getPromptLabel6()%>">
	
	<table width="100%" cellspacing="0" cellpadding="2" border="0" id="tableID">
		<tr>
			<td><message:message code="frlLine" />&nbsp;<span style="color: red;">*</span></td>
			<td>
				<input type="text" style="width: 75px; text-transform: uppercase" autocomplete="off" size="25" onblur="return fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" maxlength="8" value="<%=vObjMain.getFrlLine()%>" id="txtFrlLine" name="frlLine" class=" x-form-text x-form-field"> <img src="images/nav_screen_23.png" class="magimg" id="imgFrlLine" onclick="fnFrlLineLocal('txtFrlLine','txtFrlLineDesc','<message:message code='frlLine' />')" />
			</td>
			<td><message:message code="description" /></td>
			<td>
				<input class=" x-form-text x-form-field" type="text" readonly="readonly" autocomplete="off" name="frlLineDesc" style="width: 250px;" id="txtFrlLineDesc" value="<%=vObjMain.getFrlLineDesc().trim()%>">
			</td>
			<td><message:message code="balType" />&nbsp;<span style="color: red;">*</span></td>
			<td>
				<select style="width: 250px;" name="balType" id="lstBalType"
					size=1 class='chosen-select'>
					<option value="-1"><message:message code="select" /></option>
					<% for(NumSubTabVb numSubTabVb: arrListBalType){
						if (vObjMain.getBalType()  == numSubTabVb.getNumSubTab()){%>
					<option Selected value="<%=numSubTabVb.getNumSubTab()%>"><%=numSubTabVb.getDescription().trim()%></option>
					<%}else{%>
					<option value="<%=numSubTabVb.getNumSubTab()%>">
						<%=numSubTabVb.getDescription().trim()%></option>
					<%}}%>
				</select>
			</td>
			<%if(ValidationUtil.isValid(reportsWriterVb.getReportId())){%>
				<td>
					<img src="images/Reports.png" onclick="testSampleReport()" title="<message:message code='alertTestReportResult' javaScriptEscape='true' />" width="30" height="30" style="float: right;cursor:pointer; position: relative;"/>
				</td>
			<%}%>
		</tr>
	</table>
	<table class="display" id="gridtableID">
		<thead>
			<tr>
				<th style="width: 3%" class="ui-state-default1" nowrap><input class=checkbox type="checkbox" name="chkAll" id="chkAll" onClick="javascript:fnCheckAll('chkAll')" /></th>
				<th style="width: 4%" class="ui-state-default1" nowrap><message:message code="mappingSequence" />&nbsp;<font color="#FF0000">*</font></th>
				<th style="width: 4%" class="ui-state-default1" nowrap><message:message code="filterSequence" />&nbsp;<font color="#FF0000">*</font></th>
				<th style="width: 10%" class="ui-state-default1" nowrap><message:message code="filterTable" /></th>
				<th style="width: 16%" class="ui-state-default1" nowrap><message:message code="filterColumn" /></th>
				<th style="width: 10%" class="ui-state-default1" nowrap><message:message code="conditionOperation" /></th>
				<th style="width: 10%" class="ui-state-default1" nowrap><message:message code="conditionValue" /> 1</th>
				<th style="width: 8%" class="ui-state-default1" nowrap><message:message code="conditionValue" /> 2</th>
				<th style="width: 8%" class="ui-state-default1" nowrap><message:message code="status" /></th>
				<th style="width: 8%" class="ui-state-default1" nowrap><message:message code="recordIndicator" /></th>
				<th style="width: 6%" class="ui-state-default1" nowrap><message:message code="maker" /></th>
				<th style="width: 6%" class="ui-state-default1" nowrap><message:message code="verifier" /></th>
				<th style="width: 6%" class="ui-state-default1" nowrap><message:message code="review" /></th>
				<!-- <th style="width: 3%" class="ui-state-default1" nowrap>Hint</th> -->
			</tr>
		</thead>
		<tbody></tbody>
	</table>
	<script>
<%if (actionType.equalsIgnoreCase("Clear") == false && mergeTableList.size() > 0 ){%>
	document.frmFrlMemoMappingsNew.htxtoffset.value = <%=mergeTableList.size()%>
	var baseValue = null;
	var dimension_tr = null;
	var dimension_td = null;
	var dimension_td_input = null;
	var dimension_tdVal = null;
	<%int intidx = 0;
	for(FrlMemoMappingsNewVb frlMemoMappingsNewVb : mergeTableList){
		if(intidx >0){ %> 
			<%-- changeAddImage('<%=intidx-1%>'); --%> 
		<%}%>
		<%if(frlMemoMappingsNewVb.getRecordIndicator() == 1){
			if("S".equalsIgnoreCase(strSeverity) && !"QueryResults".equalsIgnoreCase(actionType)){%>
				addControls(<%=intidx%>,false,false, false);
			<%}else{%>
				addControls(<%=intidx%>,true,true, true);
			<%}%>
		<%}else{%>
			addControls(<%=intidx%>,false,true, true);
		<%}
			if (frlMemoMappingsNewVb.isChecked()){ %>
        	document.getElementById("chk" + <%=intidx%>).checked = true;
         <%}%>
         	document.getElementById("txtMappingSequence"+<%=intidx%>).value = "<%=frlMemoMappingsNewVb.getMappingSequence() %>";
			document.getElementById("txtFilterSequence"+<%=intidx%>).value = "<%=frlMemoMappingsNewVb.getFilterSequence() %>";
			 $(".lstFilterTableCheck"+<%=intidx%>).val("<%=frlMemoMappingsNewVb.getFilterTable()%>");
			 $('.lstFilterTableCheck' + <%=intidx%>).trigger("liszt:updated"); 		
			document.getElementById("txtFilterColumn"+<%=intidx%>).value = "<%=frlMemoMappingsNewVb.getFilterColumn()%>";
			document.getElementById("lstConditionOperation"+<%=intidx%>).value = "<%=frlMemoMappingsNewVb.getConditionOperation()%>";
			document.getElementById("txtConditionValue1"+<%=intidx%>).value = "<%=frlMemoMappingsNewVb.getConditionValue1().replaceAll("\r", " ").replaceAll("\n", " ")%>";
			document.getElementById("txtConditionValue2"+<%=intidx%>).value = "<%=frlMemoMappingsNewVb.getConditionValue2().replaceAll("\r", " ").replaceAll("\n", " ")%>";
			document.getElementById("lstFrlMemoMapStatus"+<%=intidx%>).value = "<%=frlMemoMappingsNewVb.getFrlMemoMapStatus()%>";
			document.getElementById("htxtdatabasestatus"+<%=intidx%>).value = "<%=frlMemoMappingsNewVb.getFrlMemoMapStatus()%>";
			document.getElementById("htxtnewflag" + <%=intidx%>).value="<%=frlMemoMappingsNewVb.isNewRecord()%>";
            document.getElementById("lstRecordIndicator" + <%=intidx%>).value = "<%=frlMemoMappingsNewVb.getRecordIndicator()%>";
     		document.getElementById("htxtdatabaserecodindicator" + <%=intidx%>).value="<%=frlMemoMappingsNewVb.getRecordIndicator()%>";
     		document.getElementById("htxtDateLastModified"+<%=intidx%>).value = "<%=frlMemoMappingsNewVb.getDateLastModified()%>";
     		document.getElementById("txtMaker" + <%=intidx%>).innerHTML = "<%=frlMemoMappingsNewVb.getMaker()!=0?""+frlMemoMappingsNewVb.getMaker():""%>";
     		document.getElementById("txtVerifier" + <%=intidx%>).innerHTML = "<%=frlMemoMappingsNewVb.getVerifier()!=0?""+frlMemoMappingsNewVb.getVerifier():""%>";
     		document.getElementById("htxtDateCreated"+<%=intidx%>).value = "<%=frlMemoMappingsNewVb.getDateCreation()%>";
			document.getElementById("htxtMaker" + <%=intidx%>).value =  "<%=frlMemoMappingsNewVb.getMaker()!=0?""+frlMemoMappingsNewVb.getMaker():""%>";
			document.getElementById("htxtVerifier" + <%=intidx%>).value = "<%=frlMemoMappingsNewVb.getVerifier()!=0?""+frlMemoMappingsNewVb.getVerifier():""%>";
			
			dimension_tr = $("#gridtableID tbody").find("tr:eq("+<%=intidx%>+")");
			dimension_td = $("#gridtableID tbody").find("tr:eq("+<%=intidx%>+") td:eq(1)");
			dimension_td_input = dimension_td.find("input");
			dimension_tdVal = dimension_td_input.val();
			
			if(baseValue==null){
				baseValue = "<%=frlMemoMappingsNewVb.getMappingSequence() %>";
				dimension_td.attr('style',  'background-color:lightyellow');
			}else if(baseValue==dimension_tdVal){
				$(dimension_td_input).prop("type", "hidden");
				dimension_td.attr('style',  'background-color:lightyellow');
			}else{
				baseValue = dimension_tdVal;
				dimension_tr.attr('style',  'border-top-style:inset;border-top-color:lightblue')
				dimension_td.attr('style',  'background-color:lightyellow');
			}
	<%intidx++;}%> /* MergeGridCells(); */
	
	<%if(intRecCount < 20){
		for(intRecCount=intRecCount+1;intRecCount<21;intRecCount++){
		%>
		$('#gridtableID > tbody').append('<tr onClick="fnRowClick(<%=intRecCount-1%>)" id="trRowId<%=intRecCount-1%>" <%if(intRecCount%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>><td align="center">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td></tr>');
	<%}
				}
			} else {%>
	createControls(20, addProfile);
<%}%>
function lightDailog1PopClose(){
	$('body > #commonOverlay').remove();
	$('#lightcontentSelf > #commonOverlay').remove();
	document.getElementById('lightcontentSelf').style.display='none';	
}
function fnOpenPopUp(txtConditionValue ,index){
    var varConditionValue = document.getElementById(txtConditionValue).value;
	if(stringHasValue(varConditionValue)){
		document.getElementById('txtDetailPop').value = varConditionValue;
	}else{
	   document.getElementById('txtDetailPop').value = "";
	}
	if(index == 1){
		$("#lightcontentSelf > .wowwindow-controlbar > .wowwindow-title").html("<message:message code='conditionValue' /> 1");
	}else{
		$("#lightcontentSelf > .wowwindow-controlbar > .wowwindow-title").html("<message:message code='conditionValue' /> 2");
	}
	$('.savePopUp').attr('onClick',  "fnSavePopUp('"+txtConditionValue+"')");
	$('.closePopUp').attr('onClick', "fnClosePopUp('"+txtConditionValue+"')");

	document.getElementById('lightcontentSelf').style.display='block';
	$("#lightcontentSelf" ).draggable({
        containment: "body",
        cursor: "move",
        handle:".wowwindow-controlbar"
    });
	$('body').append('<div id="commonOverlay" style="z-index:22 !important;"></div>');
	return false;
}
function fnSavePopUp(txtConditionValue){
	  var hidValue = document.getElementById('txtDetailPop').value;
	  if(stringHasValue(hidValue)){
		 document.getElementById(txtConditionValue).value = hidValue;
	  }else{
	  	document.getElementById(txtConditionValue).value ="";
	  }
	  $('body > #commonOverlay').remove();
	  document.getElementById('lightcontentSelf').style.display='none';
	  $('#lightcontentSelf > #commonOverlay').remove();
	  return false;
}
function fnClosePopUp(txtConditionValue, index){
	document.getElementById('txtDetailPop').value="";
	$('#lightcontentSelf > #commonOverlay').remove();
	$('body > #commonOverlay').remove();
	document.getElementById('lightcontentSelf').style.display='none';
	return false;
}
</script>
<style>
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
</style>
<div id="lightcontentSelf" class=""
	style="display: none; top: 5%; border: 3px solid #005a89; border-top: none; z-index: 25">
	<div class="wowwindow-controlbar">
		<div onclick="lightDailog1PopClose();"
			style="cursor: pointer; background-position: 0px 0px !important; margin-top: 5px;"
			class="x-tool x-tool-toggle x-tool-collapse-west"></div>
		<div class="wowwindow-title">&nbsp;</div>
	</div>
	<table border="0" width="100%" cellspacing=0 id="tableID">
		<tr>
			<td><label style='font-size: 11px; display: inherit;'
				id="textAreaLabel"></label> <textarea name="txtDetailPop"
					id="txtDetailPop" class="txt" maxlength="255"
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
							onclick="fnSavePopUp()" id="buttonSave"
							title="<message:message code="save"/>"><message:message
							code="save" /></a>
					</div>
				</td>
				<td id="tdApproverec" width="70">
					<div align="center" id="imgSave1">
						<a href="#" style="width: 30px" class="button reject closePopUp"
							onclick="fnClosePopUp()" id="buttonSaveClose"
							title="<message:message code="close"/>"><message:message code="close" /></a>
					</div>
				</td>
			</tr>
		</table>
	</div>
</div>

<div width="100%" id="divMakerVerifier">
	<div id="addRowGrid">
		<a href="#" title="Add Row" 
		onclick="javascript:fnExtraRecAdder(this);" class="msgButton"
			style="text-decoration: none; margin: 0px !important; border-radius: 0px !important;">
			<message:message code="addRow" /></a>
    </div>

 <%if (intRecCount >= 1 && "S".equalsIgnoreCase(strSeverity)) {%>
		<hr id="hrcol">
		<table style="font-family: Arial; font-weight: bold; font-size: 10px;" border="0" width="100%" cellspacing=0>
			<tr>
				<td width="90%" style="visibility: visible; color: #000;">&nbsp;&nbsp;
				<message:message code="displayingRecords" /> <%=displayMessage%> <message:message code="to" /> <%=dispMsgTot%> <message:message code="of" /> <%=rowsCount%>
				</td>
				<%if (index > 1) {%>
				<td width="100" class="rgt" style="visibility: visible; cursor: pointer;">
				<img id="imgprevious" onclick="navPage(-1)" src="images/prev_on.gif" title="<message:message code="clickToMovePrevious" />" style="cursor: hand;">
				</td>
				<%}else {%>
				<td width="100" class="rgt" style="visibility: visible;">
				<img id="imgprevious" onclick="" src="images/prev_off.gif" title="">
				</td>
				<%}if ((index * pageSize) < totalRows) {%>
				<td width="100" class="left" style="visibility: visible; cursor: pointer;">
				<img id="imgprevious" onclick="navPage(1);" src="images/next_on.gif" title="<message:message code="clickToMoveNext" />" style="cursor: hand;">
				</td>
				<%}else {%>
				<td width="100" class="left" style="visibility: visible;">
				<img id="imgprevious" onclick="" src="images/next_off.gif" title="">
				</td>
				<%}if (intRecCount > intDisplaySize)
				  intRecCount = intDisplaySize;%>
			</tr>
		</table>
		<%}%>
	</div>
	<%if (!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length() > 0) {
		if ("F".equalsIgnoreCase(strSeverity)) {%>
	<script>
			actionType = '<%=vObjMain.getPreviousActionType()%>';
			showAlert("<message:message code='error' javaScriptEscape='true' />", "<%=strResult%>", 'error', '');
	</script>
	<%} else if ("S".equalsIgnoreCase(strSeverity)) {%>
	<script>
			document.frmFrlMemoMappingsNew.txtMainPageTotalRows.value = 0;
			showAlert("<message:message code='success' javaScriptEscape='true' />", "<%=strResult%>", '', '');
			enableFormItems(true);
			document.getElementById("divMakerVerifier").style.display='none';
		</script>
	<%}}
	if (vObjMain.getTotalRows() > 0 && "S".equalsIgnoreCase(strSeverity)) {%>
	<script type="text/javascript">
	disableKeyFields(true);
    </script>
	<%}%>
	<script type="text/javascript">
	document.getElementById('idPreviousActionType').value = actionType;
</script>
</form>

<div id="lightcontentreview" class="white_overlaycontentreview">
	<div class="wowwindow-controlbar">
		<div onclick="lightclosereview();"
			title="<message:message code="clickToClose"/>"
			style="cursor: pointer; background-position: 0px 0px !important; margin-top: 5px;"
			class="x-tool x-tool-toggle x-tool-collapse-west"></div>
		<span class="wowwindow-title"><message:message code="currencyRatesMonthly" />&nbsp;&nbsp; <message:message code='review' /></span>
	</div>
	<div class="slidingDivreview"
		style="display: block; background-color: #000; height: 500px; width: 560px;">
	</div>
</div>
<div id="fadecontentreview" class="black_overlaycontentreview"></div>
<div id="lightcontent" class="white_overlaycontent">
	<div class="wowwindow-controlbar">
		<div onclick="lightclose();"
			title="<message:message code="clickToClose"/>"
			style="cursor: pointer; background-position: 0px 0px !important; margin-top: 5px;"
			class="x-tool x-tool-toggle x-tool-collapse-west"></div>
		<div id="show_hide" title="<message:message code="clickToMinimize"/>"
			style="margin-top: 5px; cursor: pointer;"
			class="x-tool x-tool-toggle "></div>
		<span class="wowwindow-title"><message:message
				code="currencyRatesMonthly" />&nbsp;<message:message code="query" /></span>
	</div>
	<div class="slidingDiv" style="display: block;background-color:#000;height:500px;width:560px;">
	</div>
</div>
<div id="fadecontent" class="black_overlaycontent"></div>
<div id="popupDivs"></div>
<div id="lightcontentSelection1" class="white_overlaycontentreviewselection1" style="width: 50%;z-index:23;border:3px solid #34549A !important;left: 15% !important;top: 1% !important;margin:auto !important;position: absolute;display:none;background: white;">
	<div class="wowwindow-controlbar">
		<div onclick="lightDailogSelectionPopClose();"
			style="cursor: pointer; background-position: 0px 0px !important; margin-top: 5px;"
			class="x-tool x-tool-toggle x-tool-collapse-west"></div>
		<span class="wowwindow-title"></span>
	</div>
	<div class="slidingDivSelection1"
		style="display: block; background-color: #000; height: 500px; width: 560px; border-bottom-width: 3px !important;">
	</div>
</div>
<div id="fadecontentSelection1" class="black_overlaycontentselection"></div>

<%if (queryPopupLength > 2) {%>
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
<style>
.ui-state-default1{
    border: 1px solid #50B1FE !important;
    background-repeat: repeat-x !important;
    padding: 0.4em;
    font-size: 12px;
    background: linear-gradient(rgba(99, 158, 189, 1), #004E78) repeat scroll 0% 0% transparent;
}
</style>