<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@include file="taglib_includes.jsp" %>
<%@include file="MagnifierFunction.jsp"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
 <%@page import="com.vision.util.Constants"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.wb.MenuWb"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.vb.LegalVehicleRatesVb"%>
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
  	ArrayList<LegalVehicleRatesVb> legalVehicleRatesList     = null;
  	String strMakerName       = "";
	String strVerifierName    = "";
	NumSubTabVb vObjNumTab   = null;
	LegalVehicleRatesVb vObjMain = null;
	ExceptionCode exceptionCode = null;
	ArrayList<NumSubTabVb> arrListCcyRatesMonthlyStatus = null;
	ArrayList<AlphaSubTabVb> arrListDataSource = null;
	ArrayList<NumSubTabVb> arrListRecordIndicator = null;
	ArrayList<NumSubTabVb> arrListMonth = new ArrayList();
	int queryPopupLength = -1;
	if(session.getAttribute("QueryPopupResult")!=null){
		String listResult =(String) session.getAttribute("QueryPopupResult");
		queryPopupLength = Integer.parseInt(listResult);
	}
	for(int month=1; month<=12; month++){
		NumSubTabVb numSubVb = new NumSubTabVb();
		numSubVb.setNumSubTab(month);
		numSubVb.setDescription(""+month);
		arrListMonth.add(numSubVb);
	}
	if(httpses.getAttribute("pageLoadValues") != null){
		List list = (ArrayList)httpses.getAttribute("pageLoadValues");	
		if (list != null && list.size()>0){
			arrListCcyRatesMonthlyStatus = (ArrayList) list.get(0);
			arrListRecordIndicator = (ArrayList) list.get(1);
			arrListDataSource  = (ArrayList) list.get(2);
		}
	}
	if("Clear".equalsIgnoreCase(actionType)){
		legalVehicleRatesList = new ArrayList();
		vObjMain = new LegalVehicleRatesVb();
		legalVehicleRatesList.add(vObjMain);
	}
	if(request.getAttribute("QueryResults") != null){
		List queryList = (ArrayList)request.getAttribute("QueryResults");
		actionType = (String)queryList.get(0);
		exceptionCode = (ExceptionCode)queryList.get(1);
		vObjMain = (LegalVehicleRatesVb)exceptionCode.getOtherInfo();
		if(exceptionCode.getErrorCode() == 1){
			strSeverity = "S";
			legalVehicleRatesList = (ArrayList)exceptionCode.getResponse(); 
		}else{
			strSeverity = "F";
			strResult = exceptionCode.getErrorMsg(); 
		}
		intRecCount = legalVehicleRatesList.size();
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
		vObjMain = (LegalVehicleRatesVb)exceptionCode.getOtherInfo();
		actionType = exceptionCode.getActionType();
		legalVehicleRatesList = (ArrayList)exceptionCode.getResponse();
		intRecCount = legalVehicleRatesList.size();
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
actionSeverity = '<%=strSeverity%>';
screenVerificationReqd = '<%=vObjMain.isVerificationRequired()%>';
actionType = '<%=actionType%>';
dynamicRowsSize = '<%=legalVehicleRatesList.size()%>';
var intInitIndex = <%if(legalVehicleRatesList.size()<=0){%>0<%}else{%><%=legalVehicleRatesList.size() > intDisplaySize ? intDisplaySize : legalVehicleRatesList.size()-1 %><%}%>;
window.history.forward(-1);
function disableKeyFields(booleanValue){	
	document.frmLegalVehicleRates.txtLegalVehicle.disabled = booleanValue;
	document.frmLegalVehicleRates.txtYear.disabled = booleanValue;
	document.frmLegalVehicleRates.lstDataSource.disabled = booleanValue;
	$('#lstDataSource').trigger("liszt:updated");
	if(booleanValue){
		$("#imgLegalVehicle").removeAttr('onclick');
		$("#imgLegalVehicle").css('cursor','default');
	}
	for( i=0;i <= intInitIndex; i++){
		if($('#htxtnewflag'+i).val()!="true"){
			document.getElementById("lstMonth"+i).disabled = booleanValue;
			$('#lstMonth'+i).trigger("liszt:updated");
			document.getElementById("lstRecordIndicator"+i).disabled = booleanValue;
			$('#lstRecordIndicator'+i).trigger("liszt:updated");
		}
	}
}
function fnUpdateRestrication(){
	if(updateRestriction == "Y"){
		if(stringHasValue(updateRestLegalVehicle)){
			document.frmLegalVehicleRates.txtLegalVehicle.value = updateRestLegalVehicle;
			document.frmLegalVehicleRates.txtLegalVehicle.disabled = true;
			$("#imgLegalVehicle").removeAttr('onclick');
			$("#imgLegalVehicle").css('cursor','default');
		}
	}
}
function fnSubmitPP(){
	var output=document.getElementById('lightcontent').innerHTML;
	sessionStorage.setItem("popup",output);
	disableKeyFields(false);
	enableFormItems(false);
	document.frmLegalVehicleRates.txtMainPageTotalRows.value = 0;
	document.frmLegalVehicleRates.txtMainPageInternalStatus.value = 0;
	fnSubmitForm("queryLegalVehicleRates.html","frmLegalVehicleRates");
}
function fnCopy(){
	document.getElementById('idPreviousActionType').value = 'Copy';
	setDynaProfile(dynamicRowsSize, 'Copy',screenVerificationReqd,currentMaker, pAdd, pModify, pDelete, pInquiry, pVerification);
	disableKeyFields(false);
	fnUpdateRestrication();
	var intCount = document.frmLegalVehicleRates.htxtoffset.value;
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
		document.frmLegalVehicleRates.lstMonth.value = document.getElementById('lstMonth0').value;
		document.frmLegalVehicleRates.txtBusinessTaxRate.value = document.getElementById('txtBusinessTaxRate0').value;
		document.frmLegalVehicleRates.txtFxRate.value = document.getElementById('txtFxRate0').value;
		document.frmLegalVehicleRates.txtRate1.value = document.getElementById('txtRate10').value;
		document.frmLegalVehicleRates.txtRate2.value = document.getElementById('txtRate20').value;
		document.frmLegalVehicleRates.lstLegalVehicleRatesStatus.value = document.getElementById('lstLegalVehicleRatesStatus0').value;
		document.frmLegalVehicleRates.lstRecordIndicator.value = document.getElementById('lstRecordIndicator0').value;
		$("#txtCsrfPreventionSalt").prop("disabled",false);
		fnSubmitForm("queryLegalVehicleRates.html","frmLegalVehicleRates");	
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
		document.frmLegalVehicleRates.lstMonth.value = document.getElementById('lstMonth0').value;
		document.frmLegalVehicleRates.txtBusinessTaxRate.value = document.getElementById('txtBusinessTaxRate0').value;
		document.frmLegalVehicleRates.txtFxRate.value = document.getElementById('txtFxRate0').value;
		document.frmLegalVehicleRates.txtRate1.value = document.getElementById('txtRate10').value;
		document.frmLegalVehicleRates.txtRate2.value = document.getElementById('txtRate20').value;
		document.frmLegalVehicleRates.lstLegalVehicleRatesStatus.value = document.getElementById('lstLegalVehicleRatesStatus0').value;
		document.frmLegalVehicleRates.lstRecordIndicator.value = document.getElementById('lstRecordIndicator0').value;
		queryString = $("#frmLegalVehicleRates").serialize();
	    if(ajx_req1){
		  	ajx_req1.abort();
	   	}
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'queryPopupLegalVehicleRates.html?'+queryString,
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
function fnReviewView(intIndex){
	var legalVehicle = document.getElementById('txtLegalVehicle').value;
	var dataSource = document.getElementById('lstDataSource').value;
	var year = document.getElementById('txtYear').value;
	var month = document.getElementById('lstMonth'+intIndex).value;	
	var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
	var queryString='';
	queryString=queryString+'legalVehicle='+legalVehicle;
	queryString=queryString+'&dataSource='+dataSource;
	queryString=queryString+'&year='+year;
	queryString=queryString+'&month='+month;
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
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'reviewLegalVehicleRates.html?'+queryString,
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
			 		 $('#lightcontentreview').html('<p style="padding:5px;color:red;">No Records Found.</p>');
			      }
	 			}
		  });

}
function fnClear(){
$("#txtCsrfPreventionSalt").prop("disabled",false);
	fnSubmitForm("clearLegalVehicleRates.html","frmLegalVehicleRates");
}
var array;
function fnValidate(operation){
	if(!stringHasValue(document.getElementById('txtLegalVehicle').value)){
		showAlert("<message:message code='legalVehicle' javaScriptEscape='true' />", "<message:message code='alertPleaseEnterValueForLegalVehicle' javaScriptEscape='true' />", 'error', 'txtLegalVehicle');
		return false;
	}	
	if(document.getElementById('lstDataSource').value == '-1'){
		showAlert("<message:message code='dataSource' javaScriptEscape='true' />", "<message:message code='alertPleaseEelectValueForDataSource' javaScriptEscape='true' />", 'error', 'lstDataSource');		
		return false;
	}	
	if(!stringHasValue(document.getElementById('txtYear').value)){
		showAlert("<message:message code='year' javaScriptEscape='true' />", "<message:message code='alertPleaseEnterValueForYear' javaScriptEscape='true' />", 'error', 'txtYear');		
		return false;
	}
	if ((parseInt(document.getElementById('txtYear').value))<=1900 || parseInt(document.getElementById('txtYear').value)>=2100){
		showAlert("<message:message code='year' javaScriptEscape='true' />", "<message:message code='alertPleaseEnterValidYea,YearMustBeWithin' javaScriptEscape='true' />", 'error', 'txtYear');		
		return false;
	}
	var flag = false;
	array= new Array();
	var intCount = document.frmLegalVehicleRates.htxtoffset.value;
	for (intidx=0 ; intidx < intCount ; intidx++){
		if(document.getElementById("chk"+intidx).checked){
			flag = true;
			if(!fnDoValidate(intidx)){return false;};
			if(!fnValidateDynamicScreens(operation, pVerification,  currentMaker, 'lstLegalVehicleRatesStatus'+ intidx, "lstRecordIndicator"+ intidx, "htxtdatabasestatus"+ intidx, "txtMaker"+ intidx)){return false;};
		}
		array.push(document.getElementById("lstMonth" + intidx).value);
	}
	for(var i=0;i<array.length;i++){
		for(var j=i+1;j<array.length;j++){
			if(array[i]==array[j]){
				showAlert("<message:message code='month' javaScriptEscape='true' />", "<message:message code='alertMonthFieldSsRepeatePleaseEnterMonth' javaScriptEscape='true' />", 'error', '');
				return false;
			}
		}
	}
	if(flag == false){
		showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertatleastonerow' javaScriptEscape='true' />", 'error', '');
		return false;
	}
	return true;
}
function fnDoValidate(intidx){
    if(!stringHasValue(document.getElementById('lstMonth'+ intidx).value) && document.getElementById('lstMonth'+ intidx).value == -1){
    	showAlert("<message:message code='month' javaScriptEscape='true' />", "<message:message code='alertPleaseEnterValueForMonth' javaScriptEscape='true' />", 'error', "lstMonth"+ intidx);
		return false;
    }
    if(parseInt(document.getElementById('lstMonth'+ intidx).value) < 1 || parseInt(document.getElementById('lstMonth'+ intidx).value) > 12){
    	showAlert("<message:message code='month' javaScriptEscape='true' />", "<message:message code='alertMonthShouldBe' javaScriptEscape='true' />", 'error', "lstMonth"+ intidx);
		return false;
    }
    if (!stringHasValue(document.getElementById('txtBusinessTaxRate'+ intidx).value)){
    	showAlert("<message:message code='businessTaxRate' javaScriptEscape='true' />", "<message:message code='alertBusinessTaxRate' javaScriptEscape='true' />", 'error', "txtBusinessTaxRate"+ intidx);        
		return false;
    }
    if (!stringHasValue(document.getElementById('txtFxRate'+ intidx).value)){
    	showAlert("<message:message code='fxRate' javaScriptEscape='true' />", "<message:message code='alertFXRate' javaScriptEscape='true' />", 'error', "txtFxRate"+ intidx);        
		return false;
    }
    if (!stringHasValue(document.getElementById('txtRate1'+ intidx).value)){
    	showAlert("<message:message code='rate1' javaScriptEscape='true' />", "<message:message code='alerRate1' javaScriptEscape='true' />", 'error', "txtRate1"+ intidx);        
		return false;
    }
    if (!stringHasValue(document.getElementById('txtRate2'+ intidx).value)){
    	showAlert("<message:message code='rate2' javaScriptEscape='true' />", "<message:message code='alerRate2' javaScriptEscape='true' />", 'error', "txtRate2"+ intidx);        
		return false;
    }
    if (document.getElementById('lstLegalVehicleRatesStatus'+ intidx).value == -1 || document.getElementById("lstLegalVehicleRatesStatus" + intidx).value == null){
    	document.getElementById('lstLegalVehicleRatesStatus'+ intidx).value = 0;
    	 $('#lstLegalVehicleRatesStatus'+intidx).trigger("liszt:updated");
    }
	return true;
}

function fnAdd(){
	if(fnValidate('Add')){
		fnSubmitForm("addLegalVehicleRates.html","frmLegalVehicleRates");
	}
}
function fnModify(){
	if(fnValidate('Modify')){
		fnSubmitForm("modifyLegalVehicleRates.html","frmLegalVehicleRates");
	}
}
function fnDelete(){
	if(fnValidate('Delete')){
		fnSubmitForm("deleteLegalVehicleRates.html","frmLegalVehicleRates");
	}
}
function fnReject(){
	if(fnValidate('Reject')){
		fnSubmitForm("rejectLegalVehicleRates.html","frmLegalVehicleRates");
	}
}
function fnApprove(){
	if(fnValidate('Approve')){
		fnSubmitForm("approveLegalVehicleRates.html","frmLegalVehicleRates");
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
 			$('#gridtableID > tbody').append('<tr id="'+intIndex+'" class="'+cls+'"><td align="center">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td>/tr>');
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
    td7.align='left';
    td8.align='left';
    td9.align='center';
    td10.align='center';
    td11.align='center';
    
    td1.innerHTML="<input class=checkbox type=checkbox name='chk" + intIndex + "' id='chk" + intIndex + "' >";     
    strInnerHtml ="<select class='chosen-select' style='width:100%' name='lstMonth"+ intIndex + "' id='lstMonth"+ intIndex + "' onChange=\"fnChangedRecord('"+ intIndex +"',this);\" size=1>";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code="select" /></option>";
    <% for (int intidx = 0; intidx < arrListMonth.size(); intidx++){%>
    	<%NumSubTabVb frNumTab = (NumSubTabVb) arrListMonth.get(intidx);%>
	    	strInnerHtml = strInnerHtml + "<option value = '<%=frNumTab.getNumSubTab()%>' ><%=frNumTab.getDescription()%></option>";
     <%}%>
    strInnerHtml = strInnerHtml + " </select>";
	td2.innerHTML= strInnerHtml;
    td3.innerHTML="<input class=' x-form-text x-form-field' type='text' name='txtBusinessTaxRate"+ intIndex + "' id='txtBusinessTaxRate"+ intIndex + "' value='' style='width:92%;text-align: right' maxlength=14 onKeyUp='extractNumber(this,16,7,true);' onkeypress='return blockNonNumbers(this, event, true, false);' onBlur='extractNumber(this,6,7,true);fnAddComma(this, 7);fnChangedRecord("+ intIndex +");'>";
    
    td4.innerHTML="<input class=' x-form-text x-form-field' type='text' name='txtFxRate"+ intIndex + "' id='txtFxRate"+ intIndex + "' value='' style='width:92%;text-align: right' maxlength=14 onKeyUp='extractNumber(this,14,7,true);' onkeypress='return blockNonNumbers(this, event, true, false);' onBlur='extractNumber(this,4,7,true);fnAddComma(this, 7);fnChangedRecord("+ intIndex +");'>";

    td5.innerHTML="<input class=' x-form-text x-form-field' type='text' name='txtRate1"+ intIndex + "' id='txtRate1"+ intIndex + "' value='' style='width:92%;text-align: right' maxlength=14 onKeyUp='extractNumber(this,15,7,true);' onkeypress='return blockNonNumbers(this, event, true, false);' onBlur='extractNumber(this,5,7,true);fnAddComma(this, 7);fnChangedRecord("+ intIndex +");'>";
    
    td6.innerHTML="<input class=' x-form-text x-form-field' type='text' name='txtRate2"+ intIndex + "' id='txtRate2"+ intIndex + "' value='' style='width:92%;text-align: right' maxlength=14 onKeyUp='extractNumber(this,15,7,true);' onkeypress='return blockNonNumbers(this, event, true, false);' onBlur='extractNumber(this,5,7,true);fnAddComma(this, 7);fnChangedRecord("+ intIndex +");'>";

    strInnerHtml ="<select class='chosen-select' style='width:100%' name='lstLegalVehicleRatesStatus"+ intIndex + "'  id='lstLegalVehicleRatesStatus"+ intIndex + "' onChange=\"fnChangedRecord('"+ intIndex +"',this);\" size=1>";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code="select" /></option>";
    <% for (int intidx = 0; intidx < arrListCcyRatesMonthlyStatus.size(); intidx++){%>
    	<%NumSubTabVb frNumTab = (NumSubTabVb) arrListCcyRatesMonthlyStatus.get(intidx);%>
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
    
    strInnerHtml = "<select class='chosen-select' style='width:100%' name='lstRecordIndicator"+ intIndex + "' id='lstRecordIndicator"+ intIndex + "' onChange=\"fnChangedRecord('"+ intIndex +"',this);\" size=1>";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code="select" /></option>";
    <% for (int intidx = 0; intidx < arrListRecordIndicator.size(); intidx++){%>
    	<%NumSubTabVb frNumTab = (NumSubTabVb) arrListRecordIndicator.get(intidx);%>
	    	strInnerHtml = strInnerHtml + "<option value = '<%=frNumTab.getNumSubTab()%>' ><%=frNumTab.getDescription()%></option>";
     <%}%>
    strInnerHtml = strInnerHtml + " </select>";
	td8.innerHTML= strInnerHtml;
    td9.innerHTML="<label type=text style='text-align:center;width: 50px;color:#000;' name='txtMaker" + intIndex + "' id='txtMaker" + intIndex + "'/>";
    td10.innerHTML="<label type=text style='text-align:center;width: 50px;color:#000;' name='txtVerifier" + intIndex + "' id='txtVerifier" + intIndex + "' />";
	if(enableA == true || enableA =="true"){
		td11.innerHTML="<a onClick='javascript:fnReviewView("+intIndex+");fnRevDrag();' style='cursor:hand;color:#4D6096;' href='#' name='Review"+intIndex+"'><message:message code='view' /></a>"; 
	}else{
    	td11.innerHTML="<a style='color: gray;'><message:message code='view' /></a>";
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
	var intCount = document.frmLegalVehicleRates.htxtoffset.value;
	for (intidx=intCount-1 ; intidx < intCount ; intidx++){
		check = 0;
		if(!fnDoValidate(intidx)){return false;};
	}
	 intidx = intidx + 1;
     addControls(intidx-1,false,true);
	 document.frmLegalVehicleRates.htxtoffset.value = intidx ;
	 elename = "htxtrecordflag" + (intidx-1);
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
function changeAddImage(index){
	/* var Obj =  document.getElementById('imgAddCtrl'+index);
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
	fnSubmitForm("queryLegalVehicleRates.html","frmLegalVehicleRates");
}
function enableFormItems(booleanValue){
	var limit = document.frmLegalVehicleRates.elements.length;
	for (i=0;i<limit;i++) {
		document.frmLegalVehicleRates.elements[i].disabled = booleanValue;
	}
	var intCount = document.frmLegalVehicleRates.htxtoffset.value;
	for (intidx=0 ; intidx < intCount ; intidx++){			
		changeAddImage(intidx);
	}

}
function fnClearDescription(){
	if(!stringHasValue(document.getElementById('txtLegalVehicle').value)){
		document.getElementById('txtLegalVehicleDescription').value = '';
	}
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
                  { width: "10%" },
                  { width: "12%" },
                  { width: "12%" },
                  { width: "12%" },
                  { width: "12%" },
                  { width: "10%" },
                  { width: "10%" },
                  { width: "6%" },
                  { width: "6%" },
                  { width: "9%" },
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
<form method="POST" name="frmLegalVehicleRates" id="frmLegalVehicleRates">
	<input type="hidden" name="MainPageInternalStatus" id="txtMainPageInternalStatus" value="<%=vObjMain.getInternalStatus() %>"/>
	<input type="hidden" name="MainPageCurrentPage" id="txtMainPageCurrentPage" value="<%=vObjMain.getCurrentPage() %>"/>
	<input type="hidden" name="MainPageTotalRows" id="txtMainPageTotalRows" value="<%=vObjMain.getTotalRows() %>"/>
	<input type="hidden" name="txtRecodCount" value="<%=intRecCount%>"/>
	<input type="hidden" name="isPagination" id="isPagination" value="false"/>
	<input type= "hidden" name="htxtoffset" value="<%=legalVehicleRatesList.size()%>">
	<input type="hidden" name="businessTaxRate" id="txtBusinessTaxRate" value="<%=vObjMain.getBusinessTaxRate()%>"/>
	<input type="hidden" name="month" id="lstMonth" value="<%=vObjMain.getMonth()%>"/>
	<input type="hidden" name="fxRate" id="txtFxRate" value="<%=vObjMain.getFxRate()%>"/>
	<input type="hidden" name="rate1" id="txtRate1" value="<%=vObjMain.getRate1()%>"/>
	<input type="hidden" name="rate2" id="txtRate2" value="<%=vObjMain.getRate2()%>"/>
	<input type="hidden" name="lvRateStatus" id="lstLegalVehicleRatesStatus" value="<%=vObjMain.getLvRateStatus()%>"/>
	<input type="hidden" name="recordIndicator" id="lstRecordIndicator" value="<%=vObjMain.getRecordIndicator()%>"/>
	<input type="hidden" id="idPreviousActionType" name="previousActionType"/>	
	<input type="hidden" name="csrfPreventionSalt" id="txtCsrfPreventionSalt" value="<c:out value='${csrfPreventionSalt}'/>"/>
	<table width="100%" cellspacing="0" cellpadding="0" border="0" id="tableID">
		<tr>
			<td><message:message code="legalVehicle" />&nbsp;<span style="color:red;">*</span></td>
			<td>
				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="legalVehicle" style="width: 120px;text-align: left;"
				maxlength="5" id="txtLegalVehicle" value="<%=vObjMain.getLegalVehicle()%>" onkeypress="return blockNonNumbers(this, event, false, false);" 
				onBlur="blockNonNumbers(this, event, false, false); fnClearDescription();">
				<img src="images/nav_screen_23.png" class='magimg' id='imgLegalVehicle' onclick="fnLegalVehicle('txtLegalVehicle', 'txtLegalVehicleDescription', '<message:message code='legalVehicle' />')"/>				
			</td>
			<td><message:message code="description" /></td>
			<td>
				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="lvDescription" style="width: 370px;text-align: left;padding-right:4px"
				id="txtLegalVehicleDescription" value="<%=vObjMain.getLvDescription()%>" readonly="readonly">
			</td>			
		</tr>	
		<tr>
			<td id="tdID"style="width:120px;"><message:message code="dataSource"/>&nbsp;<span style="color:red;">*</span></td>
			<td id="tdID">
			  <select name="dataSource" id="lstDataSource" size=1 style="width:131px;" class='chosen-select'>
					<option selected='selected' value="-1"><message:message code="select" /></option>
			         <% for(AlphaSubTabVb alphaSubTabVb: arrListDataSource){
						if (vObjMain.getDataSource().equalsIgnoreCase(alphaSubTabVb.getAlphaSubTab())){%>
						<option Selected value = "<%=alphaSubTabVb.getAlphaSubTab()%>" ><%=alphaSubTabVb.getDescription().trim()%></option>
					<%}else{%>
						<option value = "<%=alphaSubTabVb.getAlphaSubTab()%>" >  <%=alphaSubTabVb.getDescription().trim()%></option>
					<%}}%>
				</select>
			</td>
			<td id="tdID"><message:message code="year" />&nbsp;<span style="color:red;">*</span></td>
			<td id="tdID">
				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="year" style="width: 370px;text-align: right;padding-right:4px"
				maxlength="4" id="txtYear" value="<%=vObjMain.getYear()%>" onkeypress="return blockNonNumbers(this, event, false, false);" onBlur="return blockNonNumbers(this, event, false, false);">
			</td>			
		</tr>
	</table>
	   <table class="display" id="gridtableID" style="width: 100%; !important;margin-top:0px !important;">
            <thead>
                <tr>
				<th class="ui-state-default" nowrap><input class=checkbox type="checkbox" name="chkAll" id="chkAll" onClick="javascript:fnCheckAll('chkAll')"/></th>
				<th style="width: 10%" class="ui-state-default" nowrap><message:message code="month"/>&nbsp;<font color="#FF0000">*</font></th>
		        <th style="width: 12%" class="ui-state-default" nowrap><message:message code="businessTaxRate" /></th>
		        <th style="width: 12%" class="ui-state-default" nowrap><message:message code="fxRate" /></th>
		        <th style="width: 12%" class="ui-state-default" nowrap><message:message code="rate1" /></th>
		        <th style="width: 12%" class="ui-state-default" nowrap><message:message code="rate2" /></th>
		        <th style="width: 10%" class="ui-state-default" nowrap><message:message code="status" /></th>  
		        <th style="width: 10%" class="ui-state-default" nowrap><message:message code="recordIndicator" /></th>
		        <th style="width: 6%" class="ui-state-default" nowrap><message:message code="maker" /></th>
		        <th style="width: 6%" class="ui-state-default" nowrap><message:message code="verifier" /></th>
		        <th style="width: 9%" class="ui-state-default" nowrap><message:message code="review" /></th>
                </tr>
            </thead>
			<tbody></tbody>
		</table>
<script>
<%if (actionType.equalsIgnoreCase("Clear") == false && legalVehicleRatesList.size() > 0 ){%>
	document.frmLegalVehicleRates.htxtoffset.value = <%=legalVehicleRatesList.size()%>
	<%int intidx = 0;
	for(LegalVehicleRatesVb legalVehicleRatesVb : legalVehicleRatesList){
		if(intidx >0){ %> 
			changeAddImage('<%=intidx-1%>'); 
		<%}%>
		<%if(legalVehicleRatesVb.getRecordIndicator() == 1){
			if("S".equalsIgnoreCase(strSeverity) && !"QueryResults".equalsIgnoreCase(actionType)){%>
				addControls(<%=intidx%>,false,false);
			<%}else{%>
				addControls(<%=intidx%>,true,true);
			<%}%>
		<%}else{%>
			addControls(<%=intidx%>,false,true);
		<%}
			if (legalVehicleRatesVb.isChecked()){ %>
        	document.getElementById("chk" + <%=intidx%>).checked = true;
         <%}%>
			document.getElementById("lstMonth"+<%=intidx%>).value = "<%=legalVehicleRatesVb.getMonth() %>";			
			document.getElementById("txtBusinessTaxRate"+<%=intidx%>).value = "<%=legalVehicleRatesVb.getBusinessTaxRate()%>";
			document.getElementById("txtFxRate"+<%=intidx%>).value = "<%=legalVehicleRatesVb.getFxRate()%>";
			document.getElementById("txtRate1"+<%=intidx%>).value = "<%=legalVehicleRatesVb.getRate1()%>";
			document.getElementById("txtRate2"+<%=intidx%>).value = "<%=legalVehicleRatesVb.getRate2()%>";
			document.getElementById("lstLegalVehicleRatesStatus"+<%=intidx%>).value = "<%=legalVehicleRatesVb.getLvRateStatus()%>";
			document.getElementById("htxtdatabasestatus"+<%=intidx%>).value = "<%=legalVehicleRatesVb.getLvRateStatus()%>";
			document.getElementById("htxtnewflag" + <%=intidx%>).value="<%=legalVehicleRatesVb.isNewRecord()%>";
            document.getElementById("lstRecordIndicator" + <%=intidx%>).value = "<%=legalVehicleRatesVb.getRecordIndicator()%>";
     		document.getElementById("htxtdatabaserecodindicator" + <%=intidx%>).value="<%=legalVehicleRatesVb.getRecordIndicator()%>";
     		document.getElementById("htxtDateLastModified"+<%=intidx%>).value = "<%=legalVehicleRatesVb.getDateLastModified()%>";
     		document.getElementById("txtMaker" + <%=intidx%>).innerHTML = "<%=legalVehicleRatesVb.getMaker()!=0?""+legalVehicleRatesVb.getMaker():""%>";
     		document.getElementById("txtVerifier" + <%=intidx%>).innerHTML = "<%=legalVehicleRatesVb.getVerifier()!=0?""+legalVehicleRatesVb.getVerifier():""%>";
     		document.getElementById("htxtDateCreated"+<%=intidx%>).value = "<%=legalVehicleRatesVb.getDateCreation()%>";
			document.getElementById("htxtMaker" + <%=intidx%>).value =  "<%=legalVehicleRatesVb.getMaker()!=0?""+legalVehicleRatesVb.getMaker():""%>";
			document.getElementById("htxtVerifier" + <%=intidx%>).value = "<%=legalVehicleRatesVb.getVerifier()!=0?""+legalVehicleRatesVb.getVerifier():""%>";		
	<%intidx++;
	}
	if(intRecCount < 20){
		for(intRecCount=intRecCount+1;intRecCount<21;intRecCount++){
		%>
		$('#gridtableID > tbody').append('<tr id="<%=intRecCount-1%>" <%if(intRecCount%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>><td align="center">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td></tr>');
	<%}}
}else {%>
	createControls(20, addProfile);
<%}%>
fnUpdateRestrication();
</script>
<div width="100%" id="divMakerVerifier">
<div id="addRowGrid">
		<a href="#" title="Add Row" onclick="javascript:fnExtraRecAdder(this);" class="msgButton" style="text-decoration:none;margin:0px !important;border-radius:0px !important;"><message:message code="addRow"/></a>
	</div>
<%if (intRecCount >= 1 && "S".equalsIgnoreCase(strSeverity)){%>
 	<hr id="hrcol">
 	<table style="font-family:Arial;font-weight:bold;font-size:12px;" border="0" width="100%" cellspacing=0 >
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
<% if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length() > 0){
	if("F".equalsIgnoreCase(strSeverity)){%>
		<script>
			actionType = '<%=vObjMain.getPreviousActionType()%>';
			showAlert("<message:message code='error' javaScriptEscape='true' />", "<%=strResult%>", 'error', '');
		</script>	
<%}else if("S".equalsIgnoreCase(strSeverity)){%>
		<script>
			document.frmLegalVehicleRates.txtMainPageTotalRows.value = 0;
			showAlert("<message:message code='success' javaScriptEscape='true' />", "<%=strResult%>", '', '');
			enableFormItems(true);
			document.getElementById("divMakerVerifier").style.display='none';
		</script>
<%}}
if(vObjMain.getTotalRows() > 0 && "S".equalsIgnoreCase(strSeverity)){ %>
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
			<div onclick="lightclosereview();" title="<message:message code="clickToClose"/>" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
			<span class="wowwindow-title"><message:message code='review' /></span>
		</div>
		<div class="slidingDivreview" style="display: block;background-color:#000;height:500px;width:560px;">
		</div>
	</div>
	<div id="fadecontentreview" class="black_overlaycontentreview"></div>
<div id="lightcontent" class="white_overlaycontent">
	<div class="wowwindow-controlbar">
		<div onclick="lightclose();" title="<message:message code="clickToClose"/>" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
		<div id="show_hide" title="<message:message code="clickToMinimize"/>" style="margin-top:5px;cursor:pointer;" class="x-tool x-tool-toggle "></div>
		<span class="wowwindow-title"><message:message code="legalVehicles" />&nbsp;<message:message code="query" /></span>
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