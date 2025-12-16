<%@page import="com.vision.util.CommonUtils"%>
<%@include file="taglib_includes.jsp" %>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@page import="com.vision.util.ValidationUtil"%>
<%@page import="com.vision.util.Constants"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.wb.MenuWb"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.vb.AccountBucketsVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@include file="StringUtils.jsp"%>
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
  	ArrayList<AccountBucketsVb> accountBucketsList     = null;
  	String strMakerName       = "";
	String strVerifierName    = "";
	AccountBucketsVb vObjMain = null;
	ExceptionCode exceptionCode = null;
	ArrayList<NumSubTabVb> arrListApplicationCode = null;
	ArrayList<NumSubTabVb> arrListAccountStatus = null;
	ArrayList<NumSubTabVb> arrListRecordIndicator = null;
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
			arrListApplicationCode = (ArrayList) list.get(2);
		}
	}
	if("Clear".equalsIgnoreCase(actionType)){
		accountBucketsList = new ArrayList();
		vObjMain = new AccountBucketsVb();
		accountBucketsList.add(vObjMain);
	}
	if(request.getAttribute("QueryResults") != null){
		List queryList = (ArrayList)request.getAttribute("QueryResults");
		actionType = (String)queryList.get(0);
		exceptionCode = (ExceptionCode)queryList.get(1);
		vObjMain = (AccountBucketsVb)exceptionCode.getOtherInfo();
		if(exceptionCode.getErrorCode() == 1){
			strSeverity = "S";
			accountBucketsList = (ArrayList)exceptionCode.getResponse(); 
		}else{
			strSeverity = "F";
			strResult = exceptionCode.getErrorMsg(); 
		}
		intRecCount = accountBucketsList.size();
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
		vObjMain = (AccountBucketsVb)exceptionCode.getOtherInfo();
		actionType = exceptionCode.getActionType();
		accountBucketsList = (ArrayList)exceptionCode.getResponse();
		intRecCount = accountBucketsList.size();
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
dynamicRowsSize = '<%=accountBucketsList.size()%>';
actionSeverity = '<%=strSeverity%>';
var intInitIndex = <%if(accountBucketsList.size()<=0){%>0<%}else{%><%=accountBucketsList.size() > intDisplaySize ? intDisplaySize : accountBucketsList.size()-1 %><%}%>;
window.history.forward(-1);
function disableKeyFields(booleanValue){	
	document.frmAccountBuckets.lstAccountBucketApplicationCode.disabled = booleanValue;
	$('#lstAccountBucketApplicationCode').trigger("liszt:updated");
	for(i=0;i <= intInitIndex; i++){
		if($('#htxtnewflag'+i).val()!="true"){
			document.getElementById("txtAccountBucketCode"+i).disabled = booleanValue;
			document.getElementById("lstRecordIndicator"+i).disabled = booleanValue;
			$('#lstRecordIndicator'+ i).trigger("liszt:updated");
		}
	}
}
function fnSubmitPP(){
	var output=document.getElementById('lightcontent').innerHTML;
	sessionStorage.setItem("popup",output);
	disableKeyFields(false);
	enableFormItems(false);
	document.frmAccountBuckets.txtTotalRows.value = 0;
	document.frmAccountBuckets.txtInternalStatus.value = 0;
	fnSubmitForm("queryAccountBuckets.html","frmAccountBuckets");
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
		document.frmAccountBuckets.txtAccountBucketCode.value = document.getElementById('txtAccountBucketCode0').value;
		document.frmAccountBuckets.txtAccountBucketDescription.value = document.getElementById('txtAccountBucketDescription0').value;
		document.frmAccountBuckets.txtAmountStart.value = document.getElementById('txtAmountStart0').value;
		document.frmAccountBuckets.txtAmountEnd.value = document.getElementById('txtAmountEnd0').value;
		document.frmAccountBuckets.lstAccountBucketStatus.value = document.getElementById('lstAccountBucketStatus0').value;
		document.frmAccountBuckets.lstRecordIndicator.value = document.getElementById('lstRecordIndicator0').value;
		$("#txtCsrfPreventionSalt").prop("disabled",false);
		fnSubmitForm("queryAccountBuckets.html","frmAccountBuckets");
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
    var applicationCode = '';
	var accountBucketCode = '';
	var desription = '';
	var amountStart = '';
	var amountEnd = '';
	var status = '';
	var recordInd = '';
	var lastBusinessDate = '';
	var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
	if(document.getElementById('lstAccountBucketApplicationCode')){
		applicationCode=document.getElementById('lstAccountBucketApplicationCode').value;
	}
	if(document.getElementById('txtAccountBucketCode0')){
		accountBucketCode=document.getElementById('txtAccountBucketCode0').value;
	}
	if(document.getElementById('txtAccountBucketDescription0')){
		desription=document.getElementById('txtAccountBucketDescription0').value;
	}
	if(document.getElementById('txtAmountStart0')){
		amountStart=document.getElementById('txtAmountStart0').value;
	}
	if(document.getElementById('txtAmountEnd0')){
		amountEnd = document.getElementById('txtAmountEnd0').value;
	}
	if(document.getElementById('lstAccountBucketStatus0')){
		status=document.getElementById('lstAccountBucketStatus0').value;
	}
	if(document.getElementById('lstRecordIndicator0')){
		recordInd=document.getElementById('lstRecordIndicator0').value;
	}

	document.frmAccountBuckets.txtAccountBucketCode.value = accountBucketCode;
	document.frmAccountBuckets.txtAccountBucketDescription.value = desription;
	document.frmAccountBuckets.txtAmountStart.value = amountStart;
	document.frmAccountBuckets.txtAmountEnd.value = amountEnd;
	document.frmAccountBuckets.lstAccountBucketStatus.value = status;
	document.frmAccountBuckets.lstRecordIndicator.value = recordInd;
	
	var queryString='';
	queryString=queryString+'acBucketApplicationCode='+applicationCode;
	queryString=queryString+'&acBucketCode='+accountBucketCode;
	queryString=queryString+'&acBucketDescription='+desription;
	queryString=queryString+'&amountStart='+amountStart;
	queryString=queryString+'&amountEnd='+amountEnd;
	queryString=queryString+'&acBucketStatus='+status;
	queryString=queryString+'&recordIndicator='+recordInd;
	queryString=queryString+'&lastBusinessDate='+lastBusinessDate;
	queryString=queryString+'&csrfPreventionSalt='+saltToken;
   if(ajx_req1){
	  	ajx_req1.abort();
  	}
    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'queryPopupAccountBuckets.html?'+queryString,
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
	var appCode = '';
	var accountCode = '';
	if(document.getElementById('txtAccountBucketCode'+intIndex)){
		accountCode=document.getElementById('txtAccountBucketCode'+intIndex).value;
	}
	if(document.getElementById('htxtAccountBucketApplicationCode')){
		appCode=document.getElementById('htxtAccountBucketApplicationCode').value;
	}
	var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
	var queryString='';
	queryString=queryString+'acBucketApplicationCode='+appCode;
	queryString=queryString+'&acBucketCode='+accountCode;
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
 	
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'reviewAccountBuckets.html?'+queryString,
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
	$("#txtCsrfPreventionSalt").prop("disabled",false);
	fnSubmitForm("clearAccountBuckets.html","frmAccountBuckets");
}
var array;
function fnValidate(operation){
	if(document.getElementById('lstAccountBucketApplicationCode').value == "-1"){
		$.msgBox({
		    title:"<message:message code='applicationCode' javaScriptEscape='true' />",
		    content:"<message:message code='alertPleaseSelectValueForApplicationCode' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() {
		    $('#lstAccountBucketApplicationCode').chosen().trigger("liszt:activate");
		    document.getElementById('lstAccountBucketApplicationCode').focus();}
		});
		return false;
	}
	var flag = false;
	array= new Array();
	var intCount = document.frmAccountBuckets.htxtoffset.value;
	for (intidx=0 ; intidx < intCount ; intidx++){
		if(document.getElementById("chk"+intidx).checked){
			flag = true;
			if(!fnDoValidate(intidx)){return false;};
			if(!fnValidateDynamicScreens(operation, pVerification,  currentMaker, 'lstAccountBucketStatus'+ intidx, "lstRecordIndicator"+ intidx, "htxtdatabasestatus"+ intidx, "txtMaker"+ intidx)){return false;};
		}
		array.push(document.getElementById("txtAccountBucketCode" + intidx).value);
	}
	for(var i=0;i<array.length;i++){
		for(var j=i+1;j<array.length;j++){
			if(array[i]==array[j]){
				$.msgBox({
				    title:"<message:message code='bucketCode' javaScriptEscape='true' />",
				    content:"<message:message code='alertAccountCodeFieldIsRepeatedPleaseEnterAccountCode' javaScriptEscape='true' />",
				    type:"error"
				});		
				return false;
			}
		}
	}	
	if(flag == false){
		$.msgBox({
			title:"<message:message code='error' javaScriptEscape='true' />",
		    content:"<message:message code='alertatleastonerow' javaScriptEscape='true' />",
		    type:"error"
		});
		return false;
	}
	return true;
}
function fnDoValidate(intidx){
    if (!stringHasValue(document.getElementById('txtAccountBucketCode'+ intidx).value)){
		$.msgBox({
		    title:"<message:message code='bucketCode' javaScriptEscape='true' />",
		    content:"<message:message code='alertPleaseEnterValueForAccountBucketCode' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById("txtAccountBucketCode"+ intidx).focus(); }
		});		
		return false;
    }
    if (!stringHasValue(document.getElementById('txtAccountBucketDescription'+ intidx).value)){
		$.msgBox({
		    title:"<message:message code='description' javaScriptEscape='true' />",
		    content:"<message:message code='alertPleaseEnterValueForAccountBucketDescription' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById("txtAccountBucketDescription"+ intidx).focus(); }
		});		
		return false;
    }
    if (!stringHasValue(document.getElementById('txtAmountStart'+ intidx).value)){
		$.msgBox({
		    title:"<message:message code='amountStart' javaScriptEscape='true' />",
		    content:"<message:message code='alertPleaseEnterValueForAmountStart' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById("txtAmountStart"+ intidx).focus(); }
		});		
		return false;
    }
    if (!stringHasValue(document.getElementById('txtAmountEnd'+ intidx).value)){
		$.msgBox({
		    title:"<message:message code='amountEnd' javaScriptEscape='true' />",
		    content:"<message:message code='alertPleaseEnterValueForAmountEnd' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById("txtAmountEnd"+ intidx).focus(); }
		});		
		return false;
    }
    var startAmt = replaceingComma(document.getElementById("txtAmountStart" + intidx).value);
    var endAmt   = replaceingComma(document.getElementById("txtAmountEnd" + intidx).value);  
    if (parseFloat(endAmt) < parseFloat(startAmt)){
		$.msgBox({
		    title:"<message:message code='amountEnd' javaScriptEscape='true' />",
		    content:"<message:message code='alertAmountEndShouldNotBeLessThanAmountStart' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById("txtAmountEnd"+ intidx).focus(); }
		});		
		return false;
    }
    if (document.getElementById('lstAccountBucketStatus'+ intidx).value == -1){
    	document.getElementById('lstAccountBucketStatus'+ intidx).value = 0;
    	$('#lstAccountBucketStatus'+ intidx).trigger("liszt:updated");
    }
	return true;
}

function fnAdd(){
	if(fnValidate('Add')){
		fnSubmitForm("addAccountBuckets.html","frmAccountBuckets");
	}
}
function fnModify(){
	if(fnValidate('Modify')){
		fnSubmitForm("modifyAccountBuckets.html","frmAccountBuckets");
	}
}
function fnDelete(){
	if(fnValidate('Delete')){
		fnSubmitForm("deleteAccountBuckets.html","frmAccountBuckets");
	}
}
function fnReject(){
	if(fnValidate('Reject')){
		fnSubmitForm("rejectAccountBuckets.html","frmAccountBuckets");
	}
}
function fnApprove(){
	if(fnValidate('Approve')){
		fnSubmitForm("approveAccountBuckets.html","frmAccountBuckets");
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
			$('#gridtableID > tbody').append('<tr id="'+intIndex+'" class="'+cls+'"><td align="center">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td></tr>');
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
    td8.align='center';
    td9.align='center';
    td10.align='center';
    
    td1.innerHTML="<input class=checkbox type=checkbox name='chk" + intIndex + "' id='chk" + intIndex + "' >";     
    td2.innerHTML=  " <input class=' x-form-text x-form-field' type='text' name='txtAccountBucketCode"+ intIndex + "' id='txtAccountBucketCode"+ intIndex + "' value='' style='text-transform: uppercase;width:94%' maxlength=10 onkeyup='return fnEnterAlphaNumber(event, this);' onkeypress='return fnEnterAlphaNumber(event, this);' onBlur='fnEnterAlphaNumber(event, this);fnChangedRecord("+ intIndex +");' >";
    td3.innerHTML= " <input class=' x-form-text x-form-field' type='text' name='txtAccountBucketDescription"+ intIndex + "' id='txtAccountBucketDescription"+ intIndex + "' value='' style='width:98.2%' maxlength=45 onBlur='fnChangedRecord("+ intIndex +");'>";
    td4.innerHTML=  " <input class=' x-form-text x-form-field' type='text' name='txtAmountStart"+ intIndex + "' id='txtAmountStart"+ intIndex + "' value='' style='text-align:right;width:92%' size=70 maxlength=23 onKeyPress='return blockNonNumbers(this, event, true, true);' onBlur='extractNumber(this,16,5,true);fnAddComma(this, 5);fnChangedRecord("+ intIndex +");' onKeyUp='extractNumber(this,16,5,true);addZeroDecimal(this)'>";
    td5.innerHTML=  " <input class=' x-form-text x-form-field' type='text' name='txtAmountEnd"+ intIndex + "' id='txtAmountEnd"+ intIndex + "' value='' style='text-align:right;width:92.4%' size=70 maxlength=23 onKeyPress='return blockNonNumbers(this, event, true, true);' onBlur='extractNumber(this,16,5,true);fnAddComma(this, 5);fnChangedRecord("+ intIndex +");' onKeyUp='extractNumber(this,16,5,true);addZeroDecimal(this)'>";
    strInnerHtml = "<select class='chosen-select' style='width:100%' name='lstAccountBucketStatus"+ intIndex + "'  id='lstAccountBucketStatus"+ intIndex + "' onChange=\"fnChangedRecord('"+ intIndex +"',this);\" size=1>";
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
    td6.innerHTML= strInnerHtml;
    strInnerHtml = "<select  class='chosen-select' style='width:100%' name='lstRecordIndicator"+ intIndex + "' id='lstRecordIndicator"+ intIndex + "' onChange=\"fnChangedRecord('"+ intIndex +"',this);\" size=1>";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code='select' /></option>";
    <% for (int intidx = 0; intidx < arrListRecordIndicator.size(); intidx++){%>
    	<%NumSubTabVb frNumTab = (NumSubTabVb) arrListRecordIndicator.get(intidx);%>
	    	strInnerHtml = strInnerHtml + "<option value = '<%=frNumTab.getNumSubTab()%>' ><%=frNumTab.getDescription()%></option>";
     <%}%>
    strInnerHtml = strInnerHtml + " </select>";
	td7.innerHTML= strInnerHtml;
	    //Maker
    td8.innerHTML= "<label type=text style='text-align:center;width: 50px;color:#000;' name='txtMaker" + intIndex + "' id='txtMaker" + intIndex + "'/>";
    //Verifier
    td9.innerHTML= "<label type=text style='text-align:center;width: 50px;color:#000;' name='txtVerifier" + intIndex + "' id='txtVerifier" + intIndex + "' />";
	if(enableA == true || enableA =="true"){
		td10.innerHTML=" <a  onClick='javascript:fnReviewView("+intIndex+");fnRevDrag();' style='cursor:hand;color:#4D6096;' href='#' name='Review"+intIndex+"'><message:message code='view' /></a>"; 
	}else{
    	td10.innerHTML= " <a  style='color: gray;'><message:message code='view' /></a>";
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
		}else{
		tableObj.getElementsByTagName('tbody')[0].appendChild(e1);
	}
 }
}
function fnExtraRecAdder(Obj){
    elename = '';
	var intidx = 0
	var check = 0;
	var intCount = document.frmAccountBuckets.htxtoffset.value;
	for (intidx=intCount-1 ; intidx < intCount ; intidx++){
		check = 0;
		if(!fnDoValidate(intidx)){return false;};
	}
	intidx = intidx + 1;
	addControls(intidx-1,false,true);
	document.frmAccountBuckets.htxtoffset.value = intidx;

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
	fnSubmitForm("queryAccountBuckets.html","frmAccountBuckets");
}
function enableFormItems(booleanValue){
	var limit = document.frmAccountBuckets.elements.length;
	for (i=0;i<limit;i++) {
		document.frmAccountBuckets.elements[i].disabled = booleanValue;
	}
	var intCount = document.frmAccountBuckets.htxtoffset.value;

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
                  { width: "22%" },
                  { width: "14%" },
                  { width: "14%" },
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

</script>
<form method="POST" name="frmAccountBuckets" id="frmAccountBuckets">
	<input type="hidden" name="currentPage" id="txtCurrentPage" value="<%=vObjMain.getCurrentPage() %>"/>
	<input type="hidden" name="totalRows" id="txtTotalRows" value="<%=vObjMain.getTotalRows() %>"/>
	<input type="hidden" name="internalStatus" id="txtInternalStatus" value="<%=vObjMain.getInternalStatus() %>"/>
	<input type="hidden" name="txtRecodCount" value="<%=intRecCount%>"/>
	<input type="hidden" name="isPagination" id="isPagination" value="false"/>
	<input type="hidden" id="htxtAccountBucketApplicationCode" value="<%=vObjMain.getAcBucketApplicationCode()%>">
	<input type= "hidden" name="htxtoffset" value="<%=accountBucketsList.size()%>">
	<input type="hidden" name="acBucketCode" id="txtAccountBucketCode" >
	<input type="hidden" name="acBucketDescription" id="txtAccountBucketDescription" >
	<input type="hidden" name="amountStart" id="txtAmountStart" >
	<input type="hidden" name="amountEnd" id="txtAmountEnd" >
	<input type="hidden" name="acBucketStatus" id="lstAccountBucketStatus" >
	<input type="hidden" name="recordIndicator" id="lstRecordIndicator" />
	<input type="hidden" id="idPreviousActionType" name="previousActionType"/>	
	<input type="hidden" name="csrfPreventionSalt" id="txtCsrfPreventionSalt" value="<c:out value='${csrfPreventionSalt}'/>"/>
	<table width="100%" cellspacing="0" cellpadding="0" border="0" id="tableID">
		<tr>
			<td style="width:120px;"><message:message code="applicationCode"/>&nbsp;<span style="color:red;">*</span></td>
			<td>
			  <select style="width:250px;" class='chosen-select' name="acBucketApplicationCode" id="lstAccountBucketApplicationCode" size=1 >
					<option selected='selected' value="-1"><message:message code="select" /></option>
			         <% for(NumSubTabVb numSubTabVb: arrListApplicationCode){
						if (vObjMain.getAcBucketApplicationCode()== numSubTabVb.getNumSubTab()){%>
						<option Selected value = "<%=numSubTabVb.getNumSubTab()%>" ><%=numSubTabVb.getDescription().trim()%></option>
					<%}else{%>
						<option value = "<%=numSubTabVb.getNumSubTab()%>" >  <%=numSubTabVb.getDescription().trim()%></option>
					<%}}%>
				</select>
			</td>
			</tr>
		</table>
   		<table class="display" id="gridtableID" >
            <thead>
                <tr>
				<th class="ui-state-default" nowrap><input class=checkbox type="checkbox" name="chkAll" id="chkAll" onClick="javascript:fnCheckAll('chkAll')"/></th>
				<th style="width: 10%" class="ui-state-default" nowrap><message:message code="bucketCode"/>&nbsp;<font color="#FF0000">*</font></th>
		        <th style="width: 22%" class="ui-state-default" nowrap><message:message code="description" /></th>
		        <th style="width: 14%" class="ui-state-default" nowrap><message:message code="amountStart" /></th>
		        <th style="width: 14%" class="ui-state-default" nowrap><message:message code="amountEnd" /></th>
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
<%if (actionType.equalsIgnoreCase("Clear") == false && accountBucketsList.size() > 0 ){%>
	document.frmAccountBuckets.htxtoffset.value = <%=accountBucketsList.size()%>
	<%int intidx = 0;
	for(AccountBucketsVb accountBucketsVb : accountBucketsList){
		if(intidx >0){ %> 
			<%-- changeAddImage('<%=intidx-1%>'); --%> 
		<%}%>
		<%if(accountBucketsVb.getRecordIndicator() == 1){
			if("S".equalsIgnoreCase(strSeverity) && !"QueryResults".equalsIgnoreCase(actionType)){%>
				addControls(<%=intidx%>,false,false);
			<%}else{%>
				addControls(<%=intidx%>,true,true);
			<%}%>
		<%}else{%>
			addControls(<%=intidx%>,false,true);
		<%}
			if (accountBucketsVb.isChecked()){ %>
        	document.getElementById("chk" + <%=intidx%>).checked = true;
         <%}%>
			document.getElementById("txtAccountBucketCode"+<%=intidx%>).value = "<%=accountBucketsVb.getAcBucketCode() %>";
			document.getElementById("txtAccountBucketDescription"+<%=intidx%>).value = "<%=accountBucketsVb.getAcBucketDescription() %>";
			document.getElementById("txtAmountStart"+<%=intidx%>).value = "<%=accountBucketsVb.getAmountStart()!=null?accountBucketsVb.getAmountStart():"" %>";
			document.getElementById("txtAmountEnd"+<%=intidx%>).value = "<%=accountBucketsVb.getAmountEnd()!=null?accountBucketsVb.getAmountEnd():"" %>";			
			document.getElementById("lstAccountBucketStatus"+<%=intidx%>).value = "<%=accountBucketsVb.getAcBucketStatus()%>";
			document.getElementById("htxtdatabasestatus"+<%=intidx%>).value = "<%=accountBucketsVb.getAcBucketStatus()%>";
			document.getElementById("htxtnewflag" + <%=intidx%>).value="<%=accountBucketsVb.isNewRecord()%>";
            document.getElementById("lstRecordIndicator" + <%=intidx%>).value = "<%=accountBucketsVb.getRecordIndicator()%>";
     		document.getElementById("htxtdatabaserecodindicator" + <%=intidx%>).value="<%=accountBucketsVb.getRecordIndicator()%>";
     		document.getElementById("htxtDateLastModified"+<%=intidx%>).value = "<%=accountBucketsVb.getDateLastModified()%>";
     		document.getElementById("txtMaker" + <%=intidx%>).innerHTML = "<%=accountBucketsVb.getMaker()!=0?""+accountBucketsVb.getMaker():""%>";
     		document.getElementById("txtVerifier" + <%=intidx%>).innerHTML = "<%=accountBucketsVb.getVerifier()!=0?""+accountBucketsVb.getVerifier():""%>";
     		document.getElementById("htxtDateCreated"+<%=intidx%>).value = "<%=accountBucketsVb.getDateCreation()%>";
			document.getElementById("htxtMaker" + <%=intidx%>).value =  "<%=accountBucketsVb.getMaker()!=0?""+accountBucketsVb.getMaker():""%>";
			document.getElementById("htxtVerifier" + <%=intidx%>).value = "<%=accountBucketsVb.getVerifier()!=0?""+accountBucketsVb.getVerifier():""%>";		
	<%intidx++;
	}
	if(intRecCount < 20){
		for(intRecCount=intRecCount+1;intRecCount<21;intRecCount++){
		%>
		$('#gridtableID > tbody').append('<tr id="<%=intRecCount-1%>" <%if(intRecCount%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>><td align="center">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td></tr>');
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
			document.frmAccountBuckets.txtTotalRows.value = 0;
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
			<span class="wowwindow-title"><message:message code="accountBuckets" />&nbsp;&nbsp; <message:message code='review' /></span>
		</div>
		<div class="slidingDivreview" style="display: block;background-color:#000;height:500px;width:560px;">
		</div>
	</div>
	<div id="fadecontentreview" class="black_overlaycontentreview"></div>
<div id="lightcontent" class="white_overlaycontent">
	<div class="wowwindow-controlbar">
		<div onclick="lightclose();" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
		<div class="minimize" title="<message:message code="clickToMinimize"/>" style="margin-top:5px;cursor:pointer;" id="show_hide"></div>
		<span class="wowwindow-title"><message:message code="accountBuckets" />&nbsp;&nbsp;<message:message code='query' /></span>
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