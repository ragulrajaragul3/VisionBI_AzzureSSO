<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@page import="com.vision.util.CommonUtils"%>
<%@include file="taglib_includes.jsp" %>
<%@include file="MagnifierFunction.jsp"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@page import="com.vision.util.ValidationUtil"%>
<%@page import="com.vision.util.Constants"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.wb.MenuWb"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.vb.TransTypeConfigVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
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
  	ArrayList<TransTypeConfigVb> transTypeConfigList     = null;
  	String strMakerName       = "";
	String strVerifierName    = "";
	TransTypeConfigVb vObjMain = null;
	ExceptionCode exceptionCode = null;
	ArrayList<AlphaSubTabVb> arrListProductAttributeLevel = null;
	ArrayList<NumSubTabVb> arrListAccountStatus = null;
	ArrayList<NumSubTabVb> arrListRecordIndicator = null;
	ArrayList<NumSubTabVb> sourceAC = null;
	ArrayList<AlphaSubTabVb> channelsAC = null;
	int queryPopupLength = -1;
	if(session.getAttribute("QueryPopupResult")!=null){
		String listResult =(String) session.getAttribute("QueryPopupResult");
		queryPopupLength = Integer.parseInt(listResult);
	}	
	if(httpses.getAttribute("pageLoadValues") != null){
		List list = (ArrayList)httpses.getAttribute("pageLoadValues");	
		if (list != null && list.size()>0){
			arrListAccountStatus = (ArrayList) list.get(0);
			arrListRecordIndicator = (ArrayList) list.get(1);
			arrListProductAttributeLevel = (ArrayList) list.get(2);
			sourceAC = (ArrayList) list.get(3);
			channelsAC = (ArrayList) list.get(4);
		}
	}
	if("Clear".equalsIgnoreCase(actionType)){
		transTypeConfigList = new ArrayList();
		vObjMain = new TransTypeConfigVb();
		transTypeConfigList.add(vObjMain);
	}
	if(request.getAttribute("QueryResults") != null){
		List queryList = (ArrayList)request.getAttribute("QueryResults");
		actionType = (String)queryList.get(0);
		exceptionCode = (ExceptionCode)queryList.get(1);
		vObjMain = (TransTypeConfigVb)exceptionCode.getOtherInfo();
		if(exceptionCode.getErrorCode() == 1){
			strSeverity = "S";
			transTypeConfigList = (ArrayList)exceptionCode.getResponse(); 
		}else{
			strSeverity = "F";
			strResult = exceptionCode.getErrorMsg(); 
		}
		intRecCount = transTypeConfigList.size();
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
		vObjMain = (TransTypeConfigVb)exceptionCode.getOtherInfo();
		actionType = exceptionCode.getActionType();
		transTypeConfigList = (ArrayList)exceptionCode.getResponse();
		intRecCount = transTypeConfigList.size();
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
<script>
screenVerificationReqd = '<%=vObjMain.isVerificationRequired()%>';
actionType = '<%=actionType%>';
dynamicRowsSize = '<%=transTypeConfigList.size()%>';
actionSeverity = '<%=strSeverity%>';
var intInitIndex = <%if(transTypeConfigList.size()<=0){%>0<%}else{%><%=transTypeConfigList.size() > intDisplaySize ? intDisplaySize : transTypeConfigList.size()-1 %><%}%>;
window.history.forward(-1);
function disableKeyFields(booleanValue){	
	document.frmTransTypeConfig.txtCountry.disabled = booleanValue;
	document.frmTransTypeConfig.txtLeBook.disabled = booleanValue;
	document.frmTransTypeConfig.lstProductAttributeLevel.disabled = booleanValue;
	document.frmTransTypeConfig.txtProductCode.disabled = booleanValue;
	document.frmTransTypeConfig.txtTransactionTypeCode.disabled = booleanValue;
	for( i=0;i <= intInitIndex; i++){
		document.getElementById("txtChargeId"+i).disabled = booleanValue;
		document.getElementById("lstRecordIndicator"+i).disabled = booleanValue;
		$('#lstRecordIndicator'+ i).trigger("liszt:updated");
	}
}
function fnSubmitPP(){
	var output=document.getElementById('lightcontent').innerHTML;
	sessionStorage.setItem("popup",output);
	disableKeyFields(false);
	enableFormItems(false);
	document.frmTransTypeConfig.txtTotalRows.value = 0;
	document.frmTransTypeConfig.txtInternalStatus.value = 0;
	fnSubmitForm("queryTransTypeConfig.html","frmTransTypeConfig");
	/* document.frmTransTypeConfig.action="queryTransTypeConfig.html";
	document.frmTransTypeConfig.method="POST";
	document.frmTransTypeConfig.submit(); 
	showProgressBar();*/
}
function fnCopy(){
	document.getElementById('idPreviousActionType').value = 'Copy';
	setDynaProfile(dynamicRowsSize, 'Copy',screenVerificationReqd,currentMaker, pAdd, pModify, pDelete, pInquiry, pVerification);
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
		enableFormItems(false);
		document.frmTransTypeConfig.txtChargeId.value = document.getElementById('txtChargeId0').value;
		document.frmTransTypeConfig.txtTransactionCode.value = document.getElementById('txtTransactionCode0').value;
		document.frmTransTypeConfig.txtIncomeCode.value = document.getElementById('txtIncomeCode0').value;
		document.frmTransTypeConfig.lstTransTypeConfigStatus.value = document.getElementById('lstTransTypeConfigStatus0').value;
		document.frmTransTypeConfig.lstRecordIndicator.value = document.getElementById('lstRecordIndicator0').value;
		fnSubmitForm("queryTransTypeConfig.html","frmTransTypeConfig");
		/* document.frmTransTypeConfig.action="queryTransTypeConfig.html";
		document.frmTransTypeConfig.method="POST";
		document.frmTransTypeConfig.submit(); */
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
	var varChargeId = '';
	var varTransCode = '';
	var incomeCode = '';
	var status = '';
	var recordInd = '';
	var lastBusinessDate = '';
	if(document.getElementById('txtChargeId0')){
		varChargeId=document.getElementById('txtChargeId0').value;
	}
	if(document.getElementById('txtTransactionCode0')){
		varTransCode=document.getElementById('txtTransactionCode0').value;
	}
	if(document.getElementById('txtIncomeCode0')){
		incomeCode=document.getElementById('txtIncomeCode0').value;
	}
	if(document.getElementById('lstTransTypeConfigStatus0')){
		status=document.getElementById('lstTransTypeConfigStatus0').value;
	}
	if(document.getElementById('lstRecordIndicator0')){
		recordInd=document.getElementById('lstRecordIndicator0').value;
	}

	document.frmTransTypeConfig.txtChargeId.value = varChargeId;
	document.frmTransTypeConfig.txtTransactionCode.value = varTransCode;
	document.frmTransTypeConfig.txtIncomeCode.value = incomeCode;
	document.frmTransTypeConfig.lstTransTypeConfigStatus.value = status;
	document.frmTransTypeConfig.lstRecordIndicator.value = recordInd;
	
	var queryString='';
	queryString = $("#frmTransTypeConfig").serialize();
   if(ajx_req1){
	  	ajx_req1.abort();
  	}
    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'queryPopupTransTypeConfig.html?'+queryString,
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
	var queryString='';
	queryString=queryString+'country='+document.getElementById('txtCountry').value;
	queryString=queryString+'&leBook='+document.getElementById('txtLeBook').value;
	queryString=queryString+'&productAttributeLevel='+document.getElementById('lstProductAttributeLevel').value;
	queryString=queryString+'&productCode='+document.getElementById('txtProductCode').value;
	queryString=queryString+'&transactionTypeCode='+document.getElementById('txtTransactionTypeCode').value;
	queryString=queryString+'&chargeId='+document.getElementById('txtChargeId'+intIndex).value;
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
 	
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'reviewTransTypeConfig.html?'+queryString,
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
	//$("#txtCsrfPreventionSalt").prop("disabled",false);
	fnSubmitForm("clearTransTypeConfig.html","frmTransTypeConfig");
	/* document.frmTransTypeConfig.action="clearTransTypeConfig.html";
	document.frmTransTypeConfig.method="POST";
	document.frmTransTypeConfig.submit();
	showProgressBar(); */
}
var array;
function fnValidate(operation){
	if(!stringHasValue(document.getElementById('txtCountry').value)){
		showAlert("<message:message code='country' javaScriptEscape='true' />", "<message:message code='alertCountry' javaScriptEscape='true' />", "error", 'txtCountry');
		return false;
	}
	document.getElementById('txtCountry').value = (document.getElementById('txtCountry').value).toUpperCase();
	if(!stringHasValue(document.getElementById('txtLeBook').value)){
		showAlert("<message:message code='leBook' javaScriptEscape='true' />", "<message:message code='alertlebook' javaScriptEscape='true' />", "error", 'txtLeBook');
		return false;
	}
	if(document.getElementById('lstProductAttributeLevel').value == ""){
		showAlert("<message:message code='productAttributeLevel' javaScriptEscape='true' />", "<message:message code='alertProductAttributeLevel' javaScriptEscape='true' />", "error", 'lstProductAttributeLevel');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtProductCode').value)){
		showAlert("<message:message code='productCode' javaScriptEscape='true' />", "<message:message code='alertProductCode' javaScriptEscape='true' />", "error", 'txtProductCode');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtTransactionTypeCode').value)){
		showAlert("<message:message code='transactionTypeCode' javaScriptEscape='true' />", "<message:message code='alertTransTypeCode' javaScriptEscape='true' />", "error", 'txtTransactionTypeCode');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtTransactionTypeDescription').value)){
		showAlert("<message:message code='description' javaScriptEscape='true' />", "<message:message code='alertDescription' javaScriptEscape='true' />", "error", 'txtTransactionTypeDescription');
		return false;
	}
	var flag = false;
	array= new Array();
	var intCount = document.frmTransTypeConfig.htxtoffset.value;
	for (intidx=0 ; intidx < intCount ; intidx++){
		if(document.getElementById("chk"+intidx).checked){
			flag = true;
			if(!fnDoValidate(intidx)){return false;};
			if(!fnValidateDynamicScreens(operation, pVerification,  currentMaker, 'lstTransTypeConfigStatus'+ intidx, "lstRecordIndicator"+ intidx, "htxtdatabasestatus"+ intidx, "txtMaker"+ intidx)){return false;};
		}
		array.push(document.getElementById("txtChargeId" + intidx).value);
	}
	for(var i=0;i<array.length;i++){
		for(var j=i+1;j<array.length;j++){
			if(array[i]==array[j]){
				showAlert("<message:message code='chargeId' javaScriptEscape='true' />", "<message:message code='alertChargeIdFieldIsRepeatedPleaseEnterChargeId' javaScriptEscape='true' />", "error", '');				
				return false;
			}
		}
	}	
	if(flag == false){
		showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertatleastonerow' javaScriptEscape='true' />", "error", '');		
		return false;
	}
	return true;
}
function fnDoValidate(intidx){
    if (!stringHasValue(document.getElementById('txtChargeId'+ intidx).value)){
    	showAlert("<message:message code='chargeId' javaScriptEscape='true' />", "<message:message code='alertChargeId' javaScriptEscape='true' />", "error", 'txtChargeId'+ intidx);
		return false;
    }
	if (document.getElementById('lstSourceId'+ intidx).value =='-1'){
		showAlert("<message:message code='sourceId' javaScriptEscape='true' />", "<message:message code='alertSourceId' javaScriptEscape='true' />", "error", 'lstSourceId'+ intidx);		
		return false;
	}
	if (document.getElementById('lstTransactionChannel'+ intidx).value =='-1'){
		showAlert("<message:message code='TransactionChannel' javaScriptEscape='true' />", "<message:message code='alertTransactionChannel' javaScriptEscape='true' />", "error", 'lstTransactionChannel'+ intidx);
		return false;
		
	}
    if (!stringHasValue(document.getElementById('txtTransactionCode'+ intidx).value)){
    	showAlert("<message:message code='TransactionCode' javaScriptEscape='true' />", "<message:message code='alertTransactionCode' javaScriptEscape='true' />", "error", 'txtTransactionCode'+ intidx);
		return false;
    }
    if (!stringHasValue(document.getElementById('txtIncomeCode'+ intidx).value)){
    	showAlert("<message:message code='incomeCode' javaScriptEscape='true' />", "<message:message code='alertIncomeCode' javaScriptEscape='true' />", "error", 'txtIncomeCode'+ intidx);        
		return false;
    }
    if (document.getElementById('lstTransTypeConfigStatus'+ intidx).value == -1){
    	document.getElementById('lstTransTypeConfigStatus'+ intidx).value = 0;
    	$('#lstTransTypeConfigStatus'+ intidx).trigger("liszt:updated");
    }
	return true;
}
function fnSubmitForm(){
	disableKeyFields(false);
	document.frmTransTypeConfig.method="POST";
	document.frmTransTypeConfig.submit();
	showProgressBar();
}
function fnAdd(){
	if(fnValidate('Add')){
		document.frmTransTypeConfig.action="addTransTypeConfig.html";
		fnSubmitForm();
	}
}
function fnModify(){
	if(fnValidate('Modify')){
		document.frmTransTypeConfig.action="modifyTransTypeConfig.html";
		fnSubmitForm();
	}
}
function fnDelete(){
	if(fnValidate('Delete')){
		document.frmTransTypeConfig.action="deleteTransTypeConfig.html";
		fnSubmitForm();
	}
}
function fnReject(){
	if(fnValidate('Reject')){
		document.frmTransTypeConfig.action="rejectTransTypeConfig.html";
		fnSubmitForm();
	}
}
function fnApprove(){
	if(fnValidate('Approve')){
		document.frmTransTypeConfig.action="approveTransTypeConfig.html";
		fnSubmitForm();
	}
}
function fnChangedRecord(intRecordno) {
	document.getElementById("chk"+intRecordno).checked = true;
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
        	 addControls(intIndex,false,profileAdd);
        }else{
        	 var cls="row2";
             if(intIndex%2 ==0){
                 cls="row1";
             }
			$('#gridtableID > tbody').append('<tr id="'+intIndex+'" class="'+cls+'"><td align="center">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td></tr>');
        }
    }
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
    
    td1.innerHTML="<input class=checkbox type=checkbox name='chk" + intIndex + "' id='chk" + intIndex + "' >";     

    strInnerHtml = " <input class=' x-form-text x-form-field' type='text' name='txtChargeId"+ intIndex + "' id='txtChargeId"+ intIndex + "' value='' style='text-transform: uppercase;width:60%' maxlength=8 onkeyup='return fnEnterAlphaNumber(event, this);' onkeypress='return fnEnterAlphaNumber(event, this);' onBlur='fnEnterAlphaNumber(event, this);fnChangedRecord("+ intIndex +");' >";
	strInnerHtml = strInnerHtml +"&nbsp;<img src='images/nav_screen_23.png' class='magimg' id='imgChaegeId"+intIndex+"' onClick=\"fnChargeId('txtChargeId"+ intIndex + "', '<message:message code='chargeId'/>')\" style='cursor:pointer;' >";
	td2.innerHTML= strInnerHtml;

    strInnerHtml = "<select class='chosen-select' style='width:100%' name='lstSourceId"+ intIndex + "'  id='lstSourceId"+ intIndex + "' onChange=\"fnChangedRecord('"+ intIndex +"',this);\" size=1>";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code='select' /></option>";
    <% for (int intidx = 0; intidx < sourceAC.size(); intidx++){%>
    	<%NumSubTabVb frNumTab = (NumSubTabVb) sourceAC.get(intidx);%>
	    	strInnerHtml = strInnerHtml + "<option value = '<%=frNumTab.getNumSubTab()%>' ><%=frNumTab.getDescription()%></option>";
     <%}%>
    strInnerHtml = strInnerHtml + " </select>";
    td3.innerHTML= strInnerHtml;

    strInnerHtml = "<select class='chosen-select' style='width:100%' name='lstTransactionChannel"+ intIndex + "'  id='lstTransactionChannel"+ intIndex + "' onChange=\"fnChangedRecord('"+ intIndex +"',this);\" size=1>";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code='select' /></option>";
    <% for (int intidx = 0; intidx < channelsAC.size(); intidx++){%>
    	<%AlphaSubTabVb frAlphaTab = (AlphaSubTabVb) channelsAC.get(intidx);%>
	    	strInnerHtml = strInnerHtml + "<option value = '<%=frAlphaTab.getAlphaSubTab()%>' ><%=frAlphaTab.getDescription()%></option>";
     <%}%>
    strInnerHtml = strInnerHtml + " </select>";
    td4.innerHTML= strInnerHtml;
    
	strInnerHtml = " <input class=' x-form-text x-form-field' type='text' name='txtTransactionCode"+ intIndex + "' id='txtTransactionCode"+ intIndex + "' value='' style='width:70%' maxlength=10 onBlur='fnChangedRecord("+ intIndex +");'  onkeyup='return fnEnterAlphaNumber(event, this);' onkeypress='return fnEnterAlphaNumber(event, this);' onBlur='fnEnterAlphaNumber(event, this);fnChangedRecord("+ intIndex +");' >";
    strInnerHtml = strInnerHtml +"&nbsp;<img src='images/nav_screen_23.png' class='magimg' id='imgTransactionCode"+intIndex+"' onClick=\"fnTransactionCode('txtTransactionCode"+ intIndex + "',"+ intIndex + ", '<message:message code='transactionCode'/>')\" style='cursor:pointer;' >";
	td5.innerHTML= strInnerHtml;

	strInnerHtml = " <input class=' x-form-text x-form-field' type='text' name='txtIncomeCode"+ intIndex + "' id='txtIncomeCode"+ intIndex + "' value='' style='width:70%' maxlength=10 onBlur='fnChangedRecord("+ intIndex +");'  onkeyup='return fnEnterAlphaNumber(event, this);' onkeypress='return fnEnterAlphaNumber(event, this);' onBlur='fnEnterAlphaNumber(event, this);fnChangedRecord("+ intIndex +");' >";
    strInnerHtml = strInnerHtml +"&nbsp;<img src='images/nav_screen_23.png' class='magimg' id='imgIncomeCode"+intIndex+"' onClick=\"fnTransactionCode('txtIncomeCode"+ intIndex + "',"+ intIndex + ", '<message:message code='transactionCode'/>')\" style='cursor:pointer;' >";
    td6.innerHTML= strInnerHtml;
	
    strInnerHtml = "<select class='chosen-select' style='width:100%' name='lstTransTypeConfigStatus"+ intIndex + "'  id='lstTransTypeConfigStatus"+ intIndex + "' onChange=\"fnChangedRecord('"+ intIndex +"',this);\" size=1>";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code='select' /></option>";
    <% for (int intidx = 0; intidx < arrListAccountStatus.size(); intidx++){%>
    	<%NumSubTabVb frNumTab = (NumSubTabVb) arrListAccountStatus.get(intidx);%>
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
    td7.innerHTML= strInnerHtml;
    
    strInnerHtml = "<select  class='chosen-select' style='width:100%' name='lstRecordIndicator"+ intIndex + "' id='lstRecordIndicator"+ intIndex + "' onChange=\"fnChangedRecord('"+ intIndex +"',this);\" size=1>";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code='select' /></option>";
    <% for (int intidx = 0; intidx < arrListRecordIndicator.size(); intidx++){%>
    	<%NumSubTabVb frNumTab = (NumSubTabVb) arrListRecordIndicator.get(intidx);%>
	    	strInnerHtml = strInnerHtml + "<option value = '<%=frNumTab.getNumSubTab()%>' ><%=frNumTab.getDescription()%></option>";
     <%}%>
    strInnerHtml = strInnerHtml + " </select>";
	td8.innerHTML= strInnerHtml;
	    //Maker
    td9.innerHTML= "<label type=text style='text-align:center;width: 50px;color:#000;' name='txtMaker" + intIndex + "' id='txtMaker" + intIndex + "'/>";
    //Verifier
    td10.innerHTML= "<label type=text style='text-align:center;width: 50px;color:#000;' name='txtVerifier" + intIndex + "' id='txtVerifier" + intIndex + "' />";
	if(enableA == true || enableA =="true"){
		td11.innerHTML=" <a  onClick='javascript:fnReviewView("+intIndex+");fnRevDrag();' style='cursor:hand;color:#4D6096;' href='#' name='Review"+intIndex+"'><message:message code='view' /></a>"; 
	}else{
    	td11.innerHTML= " <a  style='color: gray;'><message:message code='view' /></a>";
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
		}else{
		tableObj.getElementsByTagName('tbody')[0].appendChild(e1);
	}
 }
}
function fnExtraRecAdder(Obj){
    elename = '';
	var intidx = 0
	var check = 0;
	var intCount = document.frmTransTypeConfig.htxtoffset.value;
	for (intidx=intCount-1 ; intidx < intCount ; intidx++){
		check = 0;
		if(!fnDoValidate(intidx)){return false;};
	}
	intidx = intidx + 1;
	addControls(intidx-1,false,true);
	document.frmTransTypeConfig.htxtoffset.value = intidx;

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
}  

function navPage(d){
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
	document.frmTransTypeConfig.action="queryTransTypeConfig.html";
	document.frmTransTypeConfig.submit();
	showProgressBar();
}
function enableFormItems(booleanValue){
	var limit = document.frmTransTypeConfig.elements.length;
	for (i=0;i<limit;i++) {
		document.frmTransTypeConfig.elements[i].disabled = booleanValue;
	}
	var intCount = document.frmTransTypeConfig.htxtoffset.value;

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
        "columns": [
                  { width: "3%" },
                  { width: "10%" },
                  { width: "18%" },
                  { width: "18%" },
                  { width: "10%" },
                  { width: "10%" },
                  { width: "10%" },
                  { width: "10%" },
                  { width: "6%" },
                  { width: "6%" },
                  { width: "10%" }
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
function fnProductAttr(txtProductAttribute, txtProductCodeDesc,title){
	var productAttribute = document.getElementById(txtProductAttribute).value;
	productAttrLevel = document.getElementById('lstProductAttributeLevel').value;
	if (document.getElementById('lstProductAttributeLevel').value ==''){
		showAlert("<message:message code='productAttributeLevel' javaScriptEscape='true' />", "<message:message code='alertProductAttributeLevel' javaScriptEscape='true' />", "error", 'lstProductAttributeLevel');
		return false;
	}
	var query = "";
	query = "SELECT PRODUCT, PRODUCT_DESCRIPTION FROM PRODUCT_CODES WHERE PRODUCT_STATUS = 0 ";
	if(stringHasValue(productAttrLevel)){
		query =  query+" AND PRODUCT_LEVEL_01 LIKE ___"+productAttrLevel+"---!";
	}	
	if(stringHasValue(productAttribute)){
		query =  query+" AND PRODUCT LIKE ___"+productAttribute+"---!";
	}
	query = query + " ORDER BY PRODUCT";
	fnQueryString(txtProductAttribute,'',txtProductCodeDesc, "<message:message code='productCode'/>", "<message:message code='description'/>", '', title, query, 0);	
}
function fnChargeId(txtChargeId,title){
	var chargeId = document.getElementById(txtChargeId).value;
	var country = document.getElementById('txtCountry').value;
	var leBook = document.getElementById('txtLeBook').value;	
	var query = "SELECT CHARGE_ID, CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE FEES_CONFIG_STATUS = 0";
	if(stringHasValue(chargeId)){
		query =  query+" AND CHARGE_ID LIKE ___"+chargeId+"---!";
	}
	if(stringHasValue(leBook)){
		query =  query+" AND LE_BOOK LIKE ___"+leBook+"---! ";
	}
	if(stringHasValue(country)){
		query =  query+" AND COUNTRY LIKE ___"+country+"---! ";
	}
	query = query + " ORDER BY CHARGE_ID";
	fnQueryString(txtChargeId,'','', "<message:message code='chargeId'/>", "<message:message code='description'/>", '', title, query, 0);	
}
function fnTransactionCode(txtTransactionCode, index,title){
	var transCode = document.getElementById(txtTransactionCode).value;
	var sourceId = document.getElementById("lstSourceId"+index).value;
	var transChannel = document.getElementById("lstTransactionChannel"+index).value;
	var country = document.getElementById('txtCountry').value;
	var leBook = document.getElementById('txtLeBook').value;	
	var query = "SELECT TRANSACTION_CODE, TRANS_CODE_DESCRIPTION FROM TRANSACTION_CODES WHERE TRANS_CODE_STATUS = 0";
	if (sourceId =='-1'){
		showAlert("<message:message code='sourceId' javaScriptEscape='true' />", "<message:message code='alertSourceId' javaScriptEscape='true' />", "error", 'lstSourceId'+ index);		
		return false;
	}
	if (transChannel =='-1'){
		showAlert("<message:message code='TransactionChannel' javaScriptEscape='true' />", "<message:message code='alertTransactionChannel' javaScriptEscape='true' />", "error", 'lstTransactionChannel'+ index);
		return false;
		
	}
	if(stringHasValue(transChannel) && "-1" != transChannel){
		query =  query+" AND TRANSACTION_CHANNEL = '"+transChannel+"' ";
	}
	if("-1" != sourceId){
		query =  query+" AND SOURCE_ID = '"+sourceId+"' ";
	}
	if(stringHasValue(transCode)){
		query =  query+" AND TRANSACTION_CODE LIKE ___"+transCode+"---!";
	}
	if(stringHasValue(leBook)){
		query =  query+" AND LE_BOOK LIKE ___"+leBook+"---! ";
	}

	if(stringHasValue(country)){
		query =  query+" AND COUNTRY LIKE ___"+country+"---! ";
	}
	query = query + " ORDER BY TRANSACTION_CODE";
	fnQueryString(txtTransactionCode,'','', "<message:message code='TransactionCode'/>", "<message:message code='description'/>", '', title, query, 0);
}
</script>
<form method="POST" name="frmTransTypeConfig" id="frmTransTypeConfig">
	<input type="hidden" name="currentPage" id="txtCurrentPage" value="<%=vObjMain.getCurrentPage() %>"/>
	<input type="hidden" name="totalRows" id="txtTotalRows" value="<%=vObjMain.getTotalRows() %>"/>
	<input type="hidden" name="internalStatus" id="txtInternalStatus" value="<%=vObjMain.getInternalStatus() %>"/>
	<input type="hidden" name="txtRecodCount" value="<%=intRecCount%>"/>
	<input type="hidden" name="isPagination" id="isPagination" value="false"/>
	<input type= "hidden" name="htxtoffset" value="<%=transTypeConfigList.size()%>">
	<input type="hidden" name="chargeId" id="txtChargeId" >
	<input type="hidden" name="transactionCode" id="txtTransactionCode" >
	<input type="hidden" name="incomeCode" id="txtIncomeCode" >
	<input type="hidden" name="transTypeConfigStatus" id="lstTransTypeConfigStatus" >
	<input type="hidden" name="recordIndicator" id="lstRecordIndicator" />
	<input type="hidden" id="idPreviousActionType" name="previousActionType"/>	
	<table width="100%" cellspacing="0" cellpadding="0" border="0" id="tableID">
		<tr>
			<td nowrap id="tdID"><message:message code="country" />&nbsp;<span style="color:red;">*</span></td>
			 <td id="tdID">
				<input type="text" style="width: 370px;text-transform: uppercase" autocomplete="off" size="25" 
				onblur="fnEnterOnlyAlpha(event, this);" onkeyup="return fnEnterOnlyAlpha(event,this);" onkeypress="return fnEnterOnlyAlpha(event,this);"
				maxlength="2" value="<%=vObjMain.getCountry()%>" id="txtCountry" name="country" class=" x-form-text x-form-field">
				<img src="resources/themes/images/nav_screen_23.png" id="imgCountry" class="magimg" onclick="fnCountryLeBook('txtCountry', 'txtLeBook', '', '<message:message code='countryLEBook' />')" />
	
			</td>
			<td nowrap id="tdID"><message:message code="leBook" />&nbsp;<span style="color:red;">*</span></td>
			 <td id="tdID">
				<input type="text" onpaste="return fnPaste(this);" style="width: 370px;text-transform: uppercase" autocomplete="off" size="25" 
				onkeypress="return blockNonNumbers(this, event, false, false);" onKeyUp="blockNonNumbers(this, event, false, false);" 
				maxlength="2" value="<%=vObjMain.getLeBook()%>" id="txtLeBook" name="leBook" class=" x-form-text x-form-field">
				<img src="resources/themes/images/nav_screen_23.png" id="imgLeBook" class="magimg" onclick="fnCountryLeBook('txtCountry', 'txtLeBook', '', '<message:message code='countryLEBook' />')" />
			</td>
		</tr>
		<tr>
			<td id="tdSourceId" style="padding-top: 10Px;" nowrap><message:message code="productGroup" />&nbsp;<span style="color:red;">*</span></td>
			<td id="tdID">
				<select class='chosen-select'  name="productAttributeLevel" id="lstProductAttributeLevel" style="width:378px;">
				<option value=""><message:message code="select" /></option>
				<% for (AlphaSubTabVb alphaSubTabVb : arrListProductAttributeLevel){
					if(ValidationUtil.isValid(vObjMain.getProductAttributeLevel())){%>
						<option <%if (vObjMain.getProductAttributeLevel().equalsIgnoreCase(alphaSubTabVb.getAlphaSubTab())){%>Selected <%}%> value = "<%=alphaSubTabVb.getAlphaSubTab()%>" >  <%=alphaSubTabVb.getDescription().trim()%></option>
					<%}else{%>
						<option value = "<%=alphaSubTabVb.getAlphaSubTab()%>" >  <%=alphaSubTabVb.getDescription().trim()%></option>
					<%}}%>
				</select>
			</td>
		</tr>
		<tr>			
			<td nowrap id="tdID"><message:message code="productCode" />&nbsp;<span style="color:red;">*</span></td>
				<td id="tdID"><input class=" x-form-text x-form-field"
					type="text" autocomplete="off" name="productCode"
					style="width: 370px;text-transform: uppercase;" maxlength="8" id="txtProductCode"
					value="<%=vObjMain.getProductCode()%>"
					onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);"
					onBlur="fnEnterAlphaNumber(event, this);"> 
					<img src="images/nav_screen_23.png" id="imgMrlAttributeStart" class="magimg"
					onclick="fnProductAttr('txtProductCode', 'txtProductCodeDesc','<message:message code='productAttribute'/>')" />
			</td>
			<td nowrap id="tdID"><message:message code="description" /></td>
				<td id="tdID"><input class=" x-form-text x-form-field" readonly="readonly"
					type="text" autocomplete="off" name="productCodeDesc"
					style="width: 370px;" maxlength="45" id="txtProductCodeDesc"
					value="<%=vObjMain.getProductCodeDesc()%>">
			</td>			
		</tr>
		<tr>
			<td nowrap id="tdID"><message:message code="transactionTypeCode" />&nbsp;<span style="color:red;">*</span></td>
				<td id="tdID"><input class=" x-form-text x-form-field"
					type="text" autocomplete="off" name="transactionTypeCode"
					style="width: 370px;text-transform: uppercase;" maxlength="8" id="txtTransactionTypeCode"
					value="<%=vObjMain.getTransactionTypeCode()%>"
					onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);"
					onBlur="fnEnterAlphaNumber(event, this);"> 
			</td>
			<td nowrap id="tdID"><message:message code="description" /></td>
				<td id="tdID"><input class=" x-form-text x-form-field"
					type="text" autocomplete="off" name="transactionTypeDescription"
					style="width: 370px;" maxlength="45" id="txtTransactionTypeDescription"
					value="<%=vObjMain.getTransactionTypeDescription()%>"> 
			</td>			
		</tr>
		</table>
   		<table class="display" id="gridtableID" >
            <thead>
                <tr>
				<th class="ui-state-default" nowrap><input class=checkbox type="checkbox" name="chkAll" id="chkAll" onClick="javascript:fnCheckAll('chkAll')"/></th>
				<th style="width: 10%" class="ui-state-default" nowrap><message:message code="chargeId"/>&nbsp;<font color="#FF0000">*</font></th>
				<th style="width: 18%" class="ui-state-default" nowrap><message:message code="sourceId" /></th>
				<th style="width: 18%" class="ui-state-default" nowrap><message:message code="TransactionChannel" /></th>
		        <th style="width: 10%" class="ui-state-default" nowrap><message:message code="transactionCode" /></th>
		        <th style="width: 10%" class="ui-state-default" nowrap><message:message code="incomeCode" /></th>
		        <th style="width: 10%" class="ui-state-default" nowrap><message:message code="status" /></th>  
		        <th style="width: 10%" class="ui-state-default" nowrap><message:message code="recordIndicator" /></th>
		        <th style="width: 6%" class="ui-state-default" nowrap><message:message code="maker" /></th>
		        <th style="width: 6%" class="ui-state-default" nowrap><message:message code="verifier" /></th>
		        <th style="width: 10%" class="ui-state-default" nowrap><message:message code="review" /></th>
                </tr>
            </thead>
			<tbody></tbody>
		</table>
<script>
<%if (actionType.equalsIgnoreCase("Clear") == false && transTypeConfigList.size() > 0 ){%>
	document.frmTransTypeConfig.htxtoffset.value = <%=transTypeConfigList.size()%>
	<%int intidx = 0;
	for(TransTypeConfigVb transTypeConfigVb : transTypeConfigList){
		if(intidx >0){ %> 
			<%-- changeAddImage('<%=intidx-1%>'); --%> 
		<%}%>
		<%if(transTypeConfigVb.getRecordIndicator() == 1){
			if("S".equalsIgnoreCase(strSeverity) && !"QueryResults".equalsIgnoreCase(actionType)){%>
				addControls(<%=intidx%>,false,false);
			<%}else{%>
				addControls(<%=intidx%>,true,true);
			<%}%>
		<%}else{%>
			addControls(<%=intidx%>,false,true);
		<%}
			if (transTypeConfigVb.isChecked()){ %>
        	document.getElementById("chk" + <%=intidx%>).checked = true;
         <%}%>
			document.getElementById("txtChargeId"+<%=intidx%>).value = "<%=transTypeConfigVb.getChargeId() %>";
			document.getElementById("txtTransactionCode"+<%=intidx%>).value = "<%=transTypeConfigVb.getTransactionCode()%>";
			document.getElementById("txtIncomeCode"+<%=intidx%>).value = "<%=transTypeConfigVb.getIncomeCode() %>";
			document.getElementById("lstSourceId"+<%=intidx%>).value = "<%=transTypeConfigVb.getSourceId()%>";
			document.getElementById("lstTransactionChannel"+<%=intidx%>).value = "<%=transTypeConfigVb.getTransactionChannel()%>";
			document.getElementById("lstTransTypeConfigStatus"+<%=intidx%>).value = "<%=transTypeConfigVb.getTransTypeConfigStatus()%>";
			document.getElementById("htxtdatabasestatus"+<%=intidx%>).value = "<%=transTypeConfigVb.getTransTypeConfigStatus()%>";
			document.getElementById("htxtnewflag" + <%=intidx%>).value="<%=transTypeConfigVb.isNewRecord()%>";
            document.getElementById("lstRecordIndicator" + <%=intidx%>).value = "<%=transTypeConfigVb.getRecordIndicator()%>";
     		document.getElementById("htxtdatabaserecodindicator" + <%=intidx%>).value="<%=transTypeConfigVb.getRecordIndicator()%>";
     		document.getElementById("htxtDateLastModified"+<%=intidx%>).value = "<%=transTypeConfigVb.getDateLastModified()%>";
     		document.getElementById("txtMaker" + <%=intidx%>).innerHTML = "<%=transTypeConfigVb.getMaker()!=0?""+transTypeConfigVb.getMaker():""%>";
     		document.getElementById("txtVerifier" + <%=intidx%>).innerHTML = "<%=transTypeConfigVb.getVerifier()!=0?""+transTypeConfigVb.getVerifier():""%>";
     		document.getElementById("htxtDateCreated"+<%=intidx%>).value = "<%=transTypeConfigVb.getDateCreation()%>";
			document.getElementById("htxtMaker" + <%=intidx%>).value =  "<%=transTypeConfigVb.getMaker()!=0?""+transTypeConfigVb.getMaker():""%>";
			document.getElementById("htxtVerifier" + <%=intidx%>).value = "<%=transTypeConfigVb.getVerifier()!=0?""+transTypeConfigVb.getVerifier():""%>";		
	<%intidx++;
	}
	if(intRecCount < 20){
		for(intRecCount=intRecCount+1;intRecCount<21;intRecCount++){
		%>
		$('#gridtableID > tbody').append('<tr id="<%=intRecCount-1%>" <%if(intRecCount%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>><td align="center">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td></tr>');
	<%}}
}else {%>
	createControls(20, addProfile);
<%}%>
if(actionSeverity == 'S')
	document.getElementById('idPreviousActionType').value = actionType;
else
	document.getElementById('idPreviousActionType').value = '<%=vObjMain.getPreviousActionType()%>';
</script>
<div width="100%" id="divMakerVerifier">

	<div id="addRowGrid">
		<a href="#" title="Add Row" onclick="javascript:fnExtraRecAdder(this);" class="msgButton" style="text-decoration:none;margin:0px !important;border-radius:0px !important;"><message:message code="addRow"/></a>
	</div>
	
<%if (intRecCount >= 1  && "S".equalsIgnoreCase(strSeverity)){%>
 	<hr id="hrcol">
 	<table style="font-family:Arial;font-weight:bold;" border="0" width="100%" cellspacing=0 >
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
</form>
<% if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length() > 0){
	if("F".equalsIgnoreCase(strSeverity)){%>
		<script>
			actionType = '<%=ValidationUtil.isValid(vObjMain.getPreviousActionType())? vObjMain.getPreviousActionType() : actionType%>';
			$.msgBox({
				title:"<message:message code='error' javaScriptEscape='true' />",
			    content:"<%=strResult%>",
			    type:"error"
			});
		</script>	
<%}else if("S".equalsIgnoreCase(strSeverity)){%>
		<script>
			document.frmTransTypeConfig.txtTotalRows.value = 0;
			$.msgBox({
			    title:"<message:message code='success' javaScriptEscape='true' />",
			    content:"<%=strResult%>"
			});
			enableFormItems(true);
			document.getElementById("divMakerVerifier").style.display='none';
		</script>
<%}}
if(vObjMain.getTotalRows() > 0 && "S".equalsIgnoreCase(strSeverity)){ %>
<script language="JavaScript">
	disableKeyFields(true);
</script>
<%}%>
<script language="JavaScript">
	document.getElementById('idPreviousActionType').value = actionType;
</script>
	<div id="lightcontentreview" class="white_overlaycontentreview">
		<div class="wowwindow-controlbar">
			<div onclick="lightclosereview();" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
			<span class="wowwindow-title"><message:message code="transTypeConfig" />&nbsp;&nbsp; <message:message code='review' /></span>
		</div>
		<div class="slidingDivreview" style="display: block;background-color:#000;height:500px;width:560px;">
		</div>
	</div>
	<div id="fadecontentreview" class="black_overlaycontentreview"></div>
<div id="lightcontent" class="white_overlaycontent">
	<div class="wowwindow-controlbar">
		<div onclick="lightclose();" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
		<div class="minimize" title="<message:message code="clickToMinimize"/>" style="margin-top:5px;cursor:pointer;" id="show_hide"></div>
		<span class="wowwindow-title"><message:message code="transTypeConfig" />&nbsp;&nbsp;<message:message code='query' /></span>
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