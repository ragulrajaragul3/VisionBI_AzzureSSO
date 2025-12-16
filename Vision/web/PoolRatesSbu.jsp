<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@include file="taglib_includes.jsp" %>
<%@include file="MagnifierFunction.jsp"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
 <%@page import="com.vision.util.Constants"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.wb.MenuWb"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.vb.PoolRatesVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<script type="text/javascript" src="js/StringUtils.js"></script>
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
  	ArrayList<PoolRatesVb> legalVehicleRatesList     = null;
  	String strMakerName       = "";
	String strVerifierName    = "";
	NumSubTabVb vObjNumTab   = null;
	PoolRatesVb vObjMain = null;
	ExceptionCode exceptionCode = null;
	ArrayList<NumSubTabVb> arrListCcyRatesMonthlyStatus = null;
	ArrayList<AlphaSubTabVb> visionSbuArrayC = null;
	ArrayList<AlphaSubTabVb> arrListDataSource = null;
	ArrayList<NumSubTabVb> arrListRecordIndicator = null;
	int queryPopupLength = -1;
	if(session.getAttribute("QueryPopupResult")!=null){
		String listResult =(String) session.getAttribute("QueryPopupResult");
		queryPopupLength = Integer.parseInt(listResult);
	}
	if(httpses.getAttribute("pageLoadValues") != null){
		List list = (ArrayList)httpses.getAttribute("pageLoadValues");	
		if (list != null && list.size()>0){
			arrListDataSource  = (ArrayList) list.get(2);
			arrListCcyRatesMonthlyStatus = (ArrayList) list.get(0);
			arrListRecordIndicator = (ArrayList) list.get(1);
			visionSbuArrayC = (ArrayList) list.get(3);
		}
	}
	if("Clear".equalsIgnoreCase(actionType)){
		legalVehicleRatesList = new ArrayList();
		vObjMain = new PoolRatesVb();
		legalVehicleRatesList.add(vObjMain);
	}
	if(request.getAttribute("QueryResults") != null){
		List queryList = (ArrayList)request.getAttribute("QueryResults");
		actionType = (String)queryList.get(0);
		exceptionCode = (ExceptionCode)queryList.get(1);
		vObjMain = (PoolRatesVb)exceptionCode.getOtherInfo();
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
		vObjMain = (PoolRatesVb)exceptionCode.getOtherInfo();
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
function fnUpdateRestrication(){
	if(updateRestriction == "Y"){
		if(stringHasValue(updateRestCountry)){
			document.frmPoolRatesSbu.txtCountry.value = updateRestCountry;
			document.frmPoolRatesSbu.txtCountry.disabled = true;
			$("#imgCountry").removeAttr('onclick');
			$("#imgCountry").css('cursor','default');
		}
		if(stringHasValue(updateRestLeBook)){
			document.frmPoolRatesSbu.txtLeBook.value = updateRestLeBook;
			document.frmPoolRatesSbu.txtLeBook.disabled = true;
			$("#imgLeBook").removeAttr('onclick');
			$("#imgLeBook").css('cursor','default');
		}
	}
}
function disableKeyFields(booleanValue){	
	document.frmPoolRatesSbu.txtCountry.disabled = booleanValue;
	document.frmPoolRatesSbu.txtLeBook.disabled = booleanValue;
	document.frmPoolRatesSbu.txtYear.disabled = booleanValue;
	document.frmPoolRatesSbu.txtMonth.disabled = booleanValue;
	document.frmPoolRatesSbu.lstDataSource.disabled = booleanValue;
	$('#lstDataSource').trigger("liszt:updated");
	document.frmPoolRatesSbu.lstVisionSbu.disabled = booleanValue;
	$('#lstVisionSbu').trigger("liszt:updated");
	document.frmPoolRatesSbu.txtPoolCode.disabled = booleanValue;
	document.frmPoolRatesSbu.txtInterestRateStart.disabled = booleanValue;
	document.frmPoolRatesSbu.txtInterestRateEnd.disabled = booleanValue;
	document.frmPoolRatesSbu.txtAverageStart.disabled = booleanValue;
	document.frmPoolRatesSbu.txtAverageEnd.disabled = booleanValue;
 	if(booleanValue){
		$("#imgCountry").removeAttr('onclick');
		$("#imgCountry").css('cursor','default');
		$("#imgLeBook").removeAttr('onclick');
		$("#imgLeBook").css('cursor','default');
		$("#imgPoolCode").removeAttr('onclick');
		$("#imgPoolCode").css('cursor','default');
	}
	else if(!booleanValue){
		$("#imgCountry").css('cursor','pointer');
		$("#imgCountry").attr( "onclick", "fnCountryLeBook('txtCountry', 'txtLeBook', '', '<message:message code='countryLEBook' />')");
		$("#imgLeBook").css('cursor','pointer');
		$("#imgLeBook").attr( "onclick", "fnCountryLeBook('txtCountry', 'txtLeBook', '', '<message:message code='countryLEBook' />')");
		$("#imgPoolCode").css('cursor','pointer');
		$("#imgPoolCode").attr( "onclick", "fnPoolCodes('txtPoolCode', 'txtPoolCodeDesc', 'txtCountry', 'txtLeBook', '<message:message code='poolCode' />')");
	}
	for( i=0;i <= intInitIndex; i++){
		if($('#htxtnewflag'+i).val()!="true"){
			document.getElementById("txtCurrency"+i).disabled = booleanValue;
			document.getElementById("lstRecordIndicator"+i).disabled = booleanValue;
			$('#lstRecordIndicator'+i).trigger("liszt:updated");
			if(booleanValue){
				$("#imgCurrencyr"+i).removeAttr('onclick');
				$("#imgCurrencyr"+i).css('cursor','default');
				$("#imgCurrencyr"+i).css('display','none');
			}
			else if(!booleanValue){
				$("#imgCurrencyr"+i).css('cursor','pointer');
				$("#imgCurrencyr").attr( "onclick", "fnCurrency('txtCurrency"+i + "', '', '<message:message code='currency'/>')");
				$("#imgCurrencyr"+i).css('display','inline-block');
			}
		}
	}
}
function fnSubmitPP(){
	var output=document.getElementById('lightcontent').innerHTML;
	sessionStorage.setItem("popup",output);
	disableKeyFields(false);
	enableFormItems(false);
	document.frmPoolRatesSbu.txtMainPageTotalRows.value = 0;
	document.frmPoolRatesSbu.txtMainPageInternalStatus.value = 0;
	fnSubmitForm("queryPoolRatesSbu.html","frmPoolRatesSbu");
}
function fnCopy(){
	document.getElementById('idPreviousActionType').value = 'Copy';
	setDynaProfile(dynamicRowsSize, 'Copy',screenVerificationReqd,currentMaker, pAdd, pModify, pDelete, pInquiry, pVerification);
	disableKeyFields(false);
	fnUpdateRestrication();
	var intCount = document.frmPoolRatesSbu.htxtoffset.value;
	for (intidx=0 ; intidx < intCount ; intidx++){
		document.getElementById("txtMaker" +intidx).innerHTML = "";
		document.getElementById("txtVerifier" +intidx).innerHTML = "";
	}
	if(document.getElementById("divMakerVerifier1")){
		document.getElementById("divMakerVerifier1").style.display='none';
	}
}
var ajx_req1;
function fnQuery(){
	$('#txtCountry').val($('#txtCountry').val().toUpperCase());
	$('#txtPoolCode').val($('#txtPoolCode').val().toUpperCase());
	document.getElementById('lightcontentreview').style.display='none';
	document.getElementById('fadecontentreview').style.display='none';
	<%if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length()>0){%>
		sessionStorage.removeItem("popup");
		disableKeyFields(false);
		enableFormItems(false);
		document.frmPoolRatesSbu.txtCurrency.value = document.getElementById('txtCurrency0').value;
		document.frmPoolRatesSbu.txtDebitPoolRate.value = document.getElementById('txtDebitPoolRate0').value;
		document.frmPoolRatesSbu.txtCreditPoolRate.value = document.getElementById('txtCreditPoolRate0').value;
		document.frmPoolRatesSbu.lstPoolRatesStatus.value = document.getElementById('lstPoolRatesStatus0').value;
		document.frmPoolRatesSbu.lstRecordIndicator.value = document.getElementById('lstRecordIndicator0').value;
		fnSubmitForm("queryPoolRatesSbu.html","frmPoolRatesSbu");	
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
		document.frmPoolRatesSbu.txtCurrency.value = document.getElementById('txtCurrency0').value;
		document.frmPoolRatesSbu.txtDebitPoolRate.value = document.getElementById('txtDebitPoolRate0').value;
		document.frmPoolRatesSbu.txtCreditPoolRate.value = document.getElementById('txtCreditPoolRate0').value;
		document.frmPoolRatesSbu.lstPoolRatesStatus.value = document.getElementById('lstPoolRatesStatus0').value;
		document.frmPoolRatesSbu.lstRecordIndicator.value = document.getElementById('lstRecordIndicator0').value;
		queryString = $("#frmPoolRatesSbu").serialize();
	    if(ajx_req1){
		  	ajx_req1.abort();
	   	}
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'queryPopupPoolRatesSbu.html?'+queryString,
		 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		 	  beforeSend: function (){
		 	  		document.getElementById('lightcontent').style.display='none';
					document.getElementById('fadecontent').style.display='none';	
          		    showProgressBar();
       		  }, complete: function (){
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
	var poolCode = document.getElementById('txtPoolCode').value;
	var currency = document.getElementById('txtCurrency'+intIndex).value;	
	var queryString='';
	queryString=queryString+'poolCode='+poolCode;
	queryString=queryString+'&currency='+currency;
	queryString=queryString+'&country='+document.frmPoolRatesSbu.txtCountry.value;
	queryString=queryString+'&leBook='+document.frmPoolRatesSbu.txtLeBook.value;
	queryString=queryString+'&year='+document.frmPoolRatesSbu.txtYear.value;
	queryString=queryString+'&month='+document.frmPoolRatesSbu.txtMonth.value;
	queryString=queryString+'&dataSource='+document.frmPoolRatesSbu.lstDataSource.value;
	queryString=queryString+'&visionSbu='+document.frmPoolRatesSbu.lstVisionSbu.value;
	queryString=queryString+'&interestRateStart='+document.frmPoolRatesSbu.txtInterestRateStart.value;
	queryString=queryString+'&interestRateEnd='+document.frmPoolRatesSbu.txtInterestRateEnd.value;
	queryString=queryString+'&avgStart='+document.frmPoolRatesSbu.txtAverageStart.value;
	queryString=queryString+'&avgEnd='+document.frmPoolRatesSbu.txtAverageEnd.value;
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
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'reviewPoolRatesSbu.html?'+queryString,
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
	fnSubmitForm("clearPoolRatesSbu.html","frmPoolRatesSbu");
}
var array;
function fnValidate(operation){
	$('#txtCountry').val($('#txtCountry').val().toUpperCase());
	$('#txtPoolCode').val($('#txtPoolCode').val().toUpperCase());
	if(!stringHasValue(document.getElementById('txtCountry').value)){
		showAlert("<message:message code='country' javaScriptEscape='true' />", "<message:message code='alertPleaseEnterValueForCountry' javaScriptEscape='true' />", 'error', 'txtCountry');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtLeBook').value)){
		showAlert("<message:message code='leBook' javaScriptEscape='true' />", "<message:message code='alertPleaseEnterValueForLEBook' javaScriptEscape='true' />", 'error', 'txtLeBook');		
		return false;
	}
	if(!stringHasValue(document.getElementById('txtPoolCode').value)){
		showAlert("<message:message code='poolCode' javaScriptEscape='true' />", "<message:message code='alertPoolCodes' javaScriptEscape='true' />", 'error', 'txtPoolCode');
		return false;
	}
	if(document.getElementById('lstVisionSbu').value == '-1'){
		showAlert("<message:message code='visionSBU' javaScriptEscape='true' />", "<message:message code='alertvisionSbu' javaScriptEscape='true' />", 'error', 'lstVisionSbu');		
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
	if	(!stringHasValue(document.getElementById('txtMonth').value)){
		showAlert("<message:message code='month' javaScriptEscape='true' />", "<message:message code='alertPleaseEnterValueForMonth' javaScriptEscape='true' />", 'error', 'txtMonth');		
		return false;
	}
	if (parseInt(document.getElementById('txtMonth').value) < 1 || parseInt(document.getElementById('txtMonth').value) > 12){
		showAlert("<message:message code='month' javaScriptEscape='true' />", "<message:message code='alertMonthShouldBe' javaScriptEscape='true' />", 'error', 'txtMonth');		
		document.getElementById('txtMonth').value == "";
		return false;
	}
	if(!stringHasValue(document.getElementById('txtInterestRateStart').value) && stringHasValue(document.getElementById('txtInterestRateEnd').value)){
		showAlert("<message:message code='interestRateStart' javaScriptEscape='true' />", "<message:message code='alertInterestRateStart' javaScriptEscape='true' />", 'error', 'txtInterestRateStart');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtInterestRateEnd').value) && stringHasValue(document.getElementById('txtInterestRateStart').value)){
		showAlert("<message:message code='interestRateEnd' javaScriptEscape='true' />", "<message:message code='alertInterestRateEnd' javaScriptEscape='true' />", 'error', 'txtInterestRateEnd');
		return false;
	}
	if(parseInt(document.getElementById('txtInterestRateEnd').value) < parseInt(document.getElementById('txtInterestRateStart').value)){
		showAlert("<message:message code='interestRateEnd' javaScriptEscape='true' />", "<message:message code='alertInterestRateEndShouldNotBeLesserThanInterestRateStart' javaScriptEscape='true' />", 'error', 'txtInterestRateEnd');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtAverageStart').value) && stringHasValue(document.getElementById('txtAverageEnd').value)){
		showAlert("<message:message code='averageStart' javaScriptEscape='true' />", "<message:message code='alertAverageStart' javaScriptEscape='true' />", 'error', 'txtAverageStart');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtAverageEnd').value) && stringHasValue(document.getElementById('txtAverageStart').value)){
		showAlert("<message:message code='averageEnd' javaScriptEscape='true' />", "<message:message code='alertAverageEnd' javaScriptEscape='true' />", 'error', 'txtAverageEnd');
		return false;
	}
	if(parseInt(document.getElementById('txtAverageEnd').value) < parseInt(document.getElementById('txtAverageStart').value)){
		showAlert("<message:message code='averageEnd' javaScriptEscape='true' />", "<message:message code='alertAverageEndShouldNotBeLesserThanAverageStart' javaScriptEscape='true' />", 'error', 'txtAverageEnd');
		return false;
	}
	var flag = false;
	array= new Array();
	var intCount = document.frmPoolRatesSbu.htxtoffset.value;
	for (intidx=0 ; intidx < intCount ; intidx++){
		if(document.getElementById("chk"+intidx).checked){
			flag = true;
			if(!fnDoValidate(intidx)){return false;};
			if(!fnValidateDynamicScreens(operation, pVerification,  currentMaker, 'lstPoolRatesStatus'+ intidx, "lstRecordIndicator"+ intidx, "htxtdatabasestatus"+ intidx, "txtMaker"+ intidx)){return false;};
		}
		array.push((document.getElementById("txtCurrency" + intidx).value).toUpperCase());
	}
	for(var i=0;i<array.length;i++){
		for(var j=i+1;j<array.length;j++){
			if(array[i]==array[j]){
				showAlert("<message:message code='currency' javaScriptEscape='true' />", "<message:message code='alertCurrencyFieldIsRepeatedPleaseEnterCurrency' javaScriptEscape='true' />", 'error', '');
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
    if(!stringHasValue(document.getElementById('txtCurrency'+ intidx).value)){
    	showAlert("<message:message code='currency' javaScriptEscape='true' />", "<message:message code='alertCurrency' javaScriptEscape='true' />", 'error', "txtCurrency"+ intidx);
		return false;
    }
    
    if (!stringHasValue(document.getElementById('txtDebitPoolRate'+ intidx).value) || parseFloat(document.getElementById('txtDebitPoolRate'+ intidx).value) == 0){
    	showAlert("<message:message code='debitPoolRate' javaScriptEscape='true' />", "<message:message code='alertDebitRate' javaScriptEscape='true' />", 'error', "txtDebitPoolRate"+ intidx);        
		return false;
    }
    if (!stringHasValue(document.getElementById('txtCreditPoolRate'+ intidx).value) || parseFloat(document.getElementById('txtCreditPoolRate'+ intidx).value) == 0){
    	showAlert("<message:message code='creditPoolRate' javaScriptEscape='true' />", "<message:message code='alertCreditRate' javaScriptEscape='true' />", 'error', "txtCreditPoolRate"+ intidx);        
		return false;
    }    
    if (document.getElementById('lstPoolRatesStatus'+ intidx).value == -1){
    	document.getElementById('lstPoolRatesStatus'+ intidx).value = 0;
    	$('#lstPoolRatesStatus'+intidx).trigger("liszt:updated");
    }
	return true;
}

function fnAdd(){
	if(fnValidate('Add')){
		fnSubmitForm("addPoolRatesSbu.html","frmPoolRatesSbu");
	}
}
function fnModify(){
	if(fnValidate('Modify')){
		fnSubmitForm("modifyPoolRatesSbu.html","frmPoolRatesSbu");
	}
}
function fnDelete(){
	if(fnValidate('Delete')){
		fnSubmitForm("deletePoolRatesSbu.html","frmPoolRatesSbu");
	}
}
function fnReject(){
	if(fnValidate('Reject')){
		fnSubmitForm("rejectPoolRatesSbu.html","frmPoolRatesSbu");
	}
}
function fnApprove(){
	if(fnValidate('Approve')){
		fnSubmitForm("approvePoolRatesSbu.html","frmPoolRatesSbu");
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
			$('#gridtableID > tbody').append('<tr id="'+intIndex+'" class="'+cls+'"><td align="center">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td></tr>');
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
    
    td1.innerHTML="<input class=checkbox type=checkbox name='chk" + intIndex + "' id='chk" + intIndex + "' >";     
    strInnerHtml = strInnerHtml +"<input class='x-form-text x-form-field' type='text' name='txtCurrency"+ intIndex + "' id='txtCurrency"+ intIndex + "' value='' style='width:70%;text-transform: uppercase' size=80 maxlength=3 onkeypress='return fnEnterOnlyAlpha(event, this);' onkeyup='return fnEnterOnlyAlpha(event, this);' onBlur='fnEnterOnlyAlpha(event, this);fnChangedRecord("+ intIndex +");'>";
    strInnerHtml = strInnerHtml +"&nbsp;<img src='images/nav_screen_23.png' class='magimg' id='imgCurrencyr"+intIndex+"' onClick=\"fnCurrency('txtCurrency"+ intIndex + "', '', '<message:message code='currency'/>')\" style='cursor:pointer;' >";
    td2.innerHTML= strInnerHtml;
    td3.innerHTML= "<input class=' x-form-text x-form-field' type='text' name='txtDebitPoolRate"+ intIndex + "' id='txtDebitPoolRate"+ intIndex + "' value='' style='width:94%;text-align: right' maxlength=14 onKeyUp='extractNumber(this,14,7,true);addZeroDecimal(this)' onkeypress='return blockNonNumbers(this, event, true, false);' onBlur='extractNumber(this,4,7,true);fnAddComma(this, 7);fnChangedRecord("+ intIndex +");'>";
    td4.innerHTML= "<input class=' x-form-text x-form-field' type='text' name='txtCreditPoolRate"+ intIndex + "' id='txtCreditPoolRate"+ intIndex + "' value='' style='width:94%;text-align: right' maxlength=14 onKeyUp='extractNumber(this,14,7,true);addZeroDecimal(this)' onkeypress='return blockNonNumbers(this, event, true, false);' onBlur='extractNumber(this,4,7,true);fnAddComma(this, 7);fnChangedRecord("+ intIndex +");'>";	
    strInnerHtml = "<select class='chosen-select' style='width:100%' name='lstPoolRatesStatus"+ intIndex + "'  id='lstPoolRatesStatus"+ intIndex + "' onChange=\"fnChangedRecord('"+ intIndex +"',this);\" size=1>";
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
    td5.innerHTML= strInnerHtml;
    
    strInnerHtml = "<select class='chosen-select' style='width:100%' name='lstRecordIndicator"+ intIndex + "' id='lstRecordIndicator"+ intIndex + "' onChange=\"fnChangedRecord('"+ intIndex +"',this);\" size=1>";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code="select" /></option>";
    <% for (int intidx = 0; intidx < arrListRecordIndicator.size(); intidx++){%>
    	<%NumSubTabVb frNumTab = (NumSubTabVb) arrListRecordIndicator.get(intidx);%>
	    	strInnerHtml = strInnerHtml + "<option value = '<%=frNumTab.getNumSubTab()%>' ><%=frNumTab.getDescription()%></option>";
     <%}%>
    strInnerHtml = strInnerHtml + " </select>";
	td6.innerHTML= strInnerHtml;
    td7.innerHTML= "<label type=text style='text-align:center;width: 50px;color:#000;' name='txtMaker" + intIndex + "' id='txtMaker" + intIndex + "'/>";
    td8.innerHTML= "<label type=text style='text-align:center;width: 50px;color:#000;' name='txtVerifier" + intIndex + "' id='txtVerifier" + intIndex + "' />";
	if(enableA == true || enableA =="true"){
		td9.innerHTML="<a onClick='javascript:fnReviewView("+intIndex+");fnRevDrag();' style='cursor:hand;color:#4D6096;' href='#' name='Review"+intIndex+"'><message:message code='view' /></a>"; 
	}else{
    	td9.innerHTML="<a style='color: gray;'><message:message code='view' /></a>";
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
		}else{
			tableObj.getElementsByTagName('tbody')[0].appendChild(e1);
		}
	}
 }

function fnExtraRecAdder(Obj){
    elename = '';
	var intidx = 0
	var check = 0;
	var intCount = document.frmPoolRatesSbu.htxtoffset.value;
	for (intidx=0 ; intidx < intCount ; intidx++){
		check = 0;
		if(!fnDoValidate(intidx)){return false;};
	}
	intidx = intidx + 1;
	addControls(intidx-1,false,true);
	document.frmPoolRatesSbu.htxtoffset.value = intidx;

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
	fnSubmitForm("queryPoolRatesSbu.html","frmPoolRatesSbu");
}
function enableFormItems(booleanValue){
	var limit = document.frmPoolRatesSbu.elements.length;
	for (i=0;i<limit;i++) {
		document.frmPoolRatesSbu.elements[i].disabled = booleanValue;
	}
	var intCount = document.frmPoolRatesSbu.htxtoffset.value;
	for (intidx=0 ; intidx < intCount ; intidx++){			
/* 		changeAddImage(intidx);
 */	}

}
function fnClearDescription(){
	if(!stringHasValue(document.getElementById('txtPoolCode').value)){
		document.getElementById('txtPoolCodeDesc').value = '';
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
                  { width: "15%" },
                  { width: "15%" },
                  { width: "10%" },
                  { width: "15%" },
                  { width: "8%" },
                  { width: "8%" },
                  { width: "8%" }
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
<form method="POST" name="frmPoolRatesSbu" id="frmPoolRatesSbu">
	<input type="hidden" name="MainPageInternalStatus" id="txtMainPageInternalStatus" value="<%=vObjMain.getInternalStatus() %>"/>
	<input type="hidden" name="MainPageCurrentPage" id="txtMainPageCurrentPage" value="<%=vObjMain.getCurrentPage() %>"/>
	<input type="hidden" name="MainPageTotalRows" id="txtMainPageTotalRows" value="<%=vObjMain.getTotalRows() %>"/>
	<input type="hidden" name="txtRecodCount" value="<%=intRecCount%>"/>
	<input type="hidden" name="isPagination" id="isPagination" value="false"/>
	<input type= "hidden" name="htxtoffset" value="<%=legalVehicleRatesList.size()%>">
	<input type="hidden" name="debitPoolRate" id="txtDebitPoolRate" value="<%=vObjMain.getDebitPoolRate()%>"/>
	<input type="hidden" name="currency" id="txtCurrency" value="<%=vObjMain.getCurrency()%>"/>
	<input type="hidden" name="creditPoolRate" id="txtCreditPoolRate" value="<%=vObjMain.getCreditPoolRate()%>"/>
	<input type="hidden" name="poolRateStatus" id="lstPoolRatesStatus" value="<%=vObjMain.getPoolRateStatus()%>"/>
	<input type="hidden" name="recordIndicator" id="lstRecordIndicator" value="<%=vObjMain.getRecordIndicator()%>"/>
	<input type="hidden" id="idPreviousActionType" name="previousActionType"/>	
	<table width="100%" cellspacing="0" cellpadding="0" border="0" id="tableID">
		<tr>
			<td><message:message code="country" />&nbsp;<span style="color:red;">*</span></td>
			<td> 
				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="country" style="width: 180px; text-transform: uppercase" 
				maxlength="2" id="txtCountry" value="<%=vObjMain.getCountry()%>" onkeyup="return fnEnterOnlyAlpha(event,this);" onkeypress="return fnEnterOnlyAlpha(event,this);" 
				onBlur="fnEnterOnlyAlpha(event, this);">
				<img src="images/nav_screen_23.png" class='magimg' id='imgCountry' onclick="fnCountryLeBook('txtCountry', 'txtLeBook', '', '<message:message code='countryLEBook' />')"/>
			</td>
			<td><message:message code="leBook" />&nbsp;<span style="color:red;">*</span></td>
			<td style="display:table-row;">
				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="leBook" style="display:table-cell;width: 300px;"
				maxlength="2" id="txtLeBook" value="<%=vObjMain.getLeBook()%>" onkeypress="return blockNonNumbers(this, event, false, false);" 
				onBlur="blockNonNumbers(this, event, true, true);">
				<span style="display:table-cell;padding-left: 2px;"><img src="images/nav_screen_23.png" class='magimg' id='imgLeBook' onclick="fnCountryLeBook('txtCountry', 'txtLeBook', '', '<message:message code='countryLEBook' />')"/></span>
			</td>
		</tr>	
		<tr>
			<td id="tdID" style="white-space:nowrap;"><message:message code="poolCode" />&nbsp;<span style="color:red;">*</span></td>
			<td id="tdID" style="white-space:nowrap;">
				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="poolCode" style="width: 180px;text-align: left;text-transform: uppercase"
				maxlength="6" id="txtPoolCode" value="<%=vObjMain.getPoolCode()%>" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
				onBlur="fnEnterAlphaNumber(event, this); fnClearDescription();">
				<img src="images/nav_screen_23.png" class='magimg' id='imgPoolCode' onclick="fnPoolCodes('txtPoolCode', 'txtPoolCodeDesc', 'txtCountry', 'txtLeBook', '<message:message code='poolCode' />')"/>				
			</td>
			<td id="tdID" style="white-space:nowrap;"><message:message code="description" /></td>
			<td id="tdID" style="white-space:nowrap;">
				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="poolCodeDesc" style="width: 300px;text-align: left;"
				id="txtPoolCodeDesc" value="<%=vObjMain.getPoolCodeDesc()%>" readonly="readonly">
			</td>
			<td id="tdID" style="white-space:nowrap;"><message:message code="visionSBU" />&nbsp;<span style="color:red;">*</span></td>
			<td id="tdID" style="white-space:nowrap;">
				<select name="visionSbu" id="lstVisionSbu" style="width:188px;" class='chosen-select'>
				<option value="-1"><message:message code="select" /></option>
				<% for(AlphaSubTabVb alphaSubTabVb: visionSbuArrayC){
				if (vObjMain.getVisionSbu().equalsIgnoreCase(alphaSubTabVb.getAlphaSubTab())){%>
					<option Selected value = "<%=alphaSubTabVb.getAlphaSubTab()%>" >  <%=alphaSubTabVb.getDescription().trim()%></option>
				<%}else{%>
					<option value = "<%=alphaSubTabVb.getAlphaSubTab()%>" >  <%=alphaSubTabVb.getDescription().trim()%></option>
				<%}}%>
				</select>
			</td>
		</tr>	
		<tr>
			<td style="width:120px;"><message:message code="dataSource"/>&nbsp;<span style="color:red;">*</span></td>
			<td id="tdID" style="white-space:nowrap;">
			  <select name="dataSource" id="lstDataSource" size=1 style="width:188px;" class='chosen-select'>
					<option selected='selected' value="-1"><message:message code="select" /></option>
			         <% for(AlphaSubTabVb alphaSubTabVb: arrListDataSource){
						if (vObjMain.getDataSource().equalsIgnoreCase(alphaSubTabVb.getAlphaSubTab())){%>
						<option Selected value = "<%=alphaSubTabVb.getAlphaSubTab()%>" ><%=alphaSubTabVb.getDescription().trim()%></option>
					<%}else{%>
						<option value = "<%=alphaSubTabVb.getAlphaSubTab()%>" >  <%=alphaSubTabVb.getDescription().trim()%></option>
					<%}}%>
				</select>
			</td>
			<td id="tdID" style="white-space:nowrap;"><message:message code="year" />&nbsp;<span style="color:red;">*</span></td>
			<td id="tdID" style="white-space:nowrap;">
				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="year" style="width: 300px;text-align: right;"
				maxlength="4" id="txtYear" value="<%=vObjMain.getYear()%>" onkeypress="return blockNonNumbers(this, event, false, false);"
				onBlur="fnIntDec(event, this);">
			</td>
			<td id="tdID" style="white-space:nowrap;"><message:message code="month" />&nbsp;<span style="color:red;">*</span></td>
			<td id="tdID" style="white-space:nowrap;">
				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="month" style="width: 180px;text-align: right;"
				maxlength="2" id="txtMonth" value="<%=vObjMain.getMonth()%>" onkeypress="return blockNonNumbers(this, event, false, false);" onBlur="fnOnlyInt(event, this);">
			</td>			
		</tr>
		<tr>
			<td id="tdID" style="white-space:nowrap;"><message:message code="interestRateStart" />&nbsp;<span style="color:red;">*</span></td>
			<td id="tdID" style="white-space:nowrap;">
				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="interestRateStart" style="width: 180px;text-align: right;"
				maxlength="5" id="txtInterestRateStart" value="<%=vObjMain.getInterestRateStart()%>" onkeypress="return blockNonNumbers(this, event, true, false);" 
				onBlur="extractNumber(this,2,2,true);fnAddComma(this, 2);" onKeyUp="extractNumber(this,2,2,true);addZeroDecimal(this)">
			</td>
			<td id="tdID" style="white-space:nowrap;"><message:message code="interestRateEnd" />&nbsp;<span style="color:red;">*</span></td>
			<td id="tdID" style="white-space:nowrap;">
				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="interestRateEnd" style="width: 300px;text-align: right;"
				maxlength="5" id="txtInterestRateEnd" value="<%=vObjMain.getInterestRateEnd()%>" onkeypress="return blockNonNumbers(this, event, true, false);" 
				onBlur="extractNumber(this,2,2,true);fnAddComma(this, 2);" onKeyUp="extractNumber(this,2,2,true);addZeroDecimal(this)">
			</td>			
		</tr>
		<tr>
			<td id="tdID" style="white-space:nowrap;"><message:message code="averageStart" />&nbsp;<span style="color:red;">*</span></td>
			<td id="tdID" style="white-space:nowrap;">
				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="avgStart" style="width: 180px;text-align: right;"
				maxlength="24" id="txtAverageStart" value="<%=vObjMain.getAvgStart()%>" onkeypress="return blockNonNumbers(this, event, true, true);" 
				onBlur="extractNumber(this,18,5,true);fnAddComma(this, 5);" onKeyUp="extractNumber(this,18,5,true);addZeroDecimal(this)">
			</td>
			<td id="tdID" style="white-space:nowrap;"><message:message code="averageEnd" />&nbsp;<span style="color:red;">*</span></td>
			<td id="tdID" style="white-space:nowrap;">
				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="avgEnd" style="width: 300px;text-align: right;"
				maxlength="24" id="txtAverageEnd" value="<%=vObjMain.getAvgEnd()%>" onkeypress="return blockNonNumbers(this, event, true, true);" 
				onBlur="extractNumber(this,18,5,true);fnAddComma(this, 5);" onKeyUp="extractNumber(this,18,5,true);addZeroDecimal(this)">
			</td>			
		</tr>
	</table>
	   <table class="display" id="gridtableID">
            <thead>
                <tr>
				<th class="ui-state-default" nowrap><input class=checkbox type="checkbox" name="chkAll" id="chkAll" onClick="javascript:fnCheckAll('chkAll')"/></th>
				<th width="10%" class="ui-state-default" nowrap><message:message code="currency"/>&nbsp;<font color="#FF0000">*</font></th>
		        <th style="width:15%" class="ui-state-default" nowrap><message:message code="debitPoolRate" /></th>
		        <th style="width:15%" class="ui-state-default" nowrap><message:message code="creditPoolRate" /></th>
		        <th style="width:10%" class="ui-state-default" nowrap><message:message code="status" /></th>  
		        <th style="width:15%" class="ui-state-default" nowrap><message:message code="recordIndicator" /></th>
		        <th style="width:8%" class="ui-state-default" nowrap><message:message code="maker" /></th>
		        <th style="width:8%" class="ui-state-default" nowrap><message:message code="verifier" /></th>
		        <th style="width:8%" class="ui-state-default" nowrap><message:message code="review" /></th>
                </tr>
            </thead>
			<tbody></tbody>
		</table>
<script>
<%if (actionType.equalsIgnoreCase("Clear") == false && legalVehicleRatesList.size() > 0 ){%>
	document.frmPoolRatesSbu.htxtoffset.value = <%=legalVehicleRatesList.size()%>
	<%int intidx = 0;
	for(PoolRatesVb poolRatesVb : legalVehicleRatesList){
		if(intidx >0){ %> 
<%-- 			changeAddImage('<%=intidx-1%>'); 
 --%>		<%}%>
		<%if(poolRatesVb.getRecordIndicator() == 1){
			if("S".equalsIgnoreCase(strSeverity) && !"QueryResults".equalsIgnoreCase(actionType)){%>
				addControls(<%=intidx%>,false,false);
			<%}else{%>
				addControls(<%=intidx%>,true,true);
			<%}%>
		<%}else{%>
			addControls(<%=intidx%>,false,true);
		<%}
			if (poolRatesVb.isChecked()){ %>
        	document.getElementById("chk" + <%=intidx%>).checked = true;
         <%}%>
			document.getElementById("txtCurrency"+<%=intidx%>).value = "<%=poolRatesVb.getCurrency() %>";			
			document.getElementById("txtDebitPoolRate"+<%=intidx%>).value = "<%=poolRatesVb.getDebitPoolRate()%>";
			document.getElementById("txtCreditPoolRate"+<%=intidx%>).value = "<%=poolRatesVb.getCreditPoolRate()%>";
			document.getElementById("lstPoolRatesStatus"+<%=intidx%>).value = "<%=poolRatesVb.getPoolRateStatus()%>";
			document.getElementById("htxtdatabasestatus"+<%=intidx%>).value = "<%=poolRatesVb.getPoolRateStatus()%>";
			document.getElementById("htxtnewflag" + <%=intidx%>).value="<%=poolRatesVb.isNewRecord()%>";
            document.getElementById("lstRecordIndicator" + <%=intidx%>).value = "<%=poolRatesVb.getRecordIndicator()%>";
     		document.getElementById("htxtdatabaserecodindicator" + <%=intidx%>).value="<%=poolRatesVb.getRecordIndicator()%>";
     		document.getElementById("htxtDateLastModified"+<%=intidx%>).value = "<%=poolRatesVb.getDateLastModified()%>";
     		document.getElementById("txtMaker" + <%=intidx%>).innerHTML = "<%=poolRatesVb.getMaker()!=0?""+poolRatesVb.getMaker():""%>";
     		document.getElementById("txtVerifier" + <%=intidx%>).innerHTML = "<%=poolRatesVb.getVerifier()!=0?""+poolRatesVb.getVerifier():""%>";
     		document.getElementById("htxtDateCreated"+<%=intidx%>).value = "<%=poolRatesVb.getDateCreation()%>";
			document.getElementById("htxtMaker" + <%=intidx%>).value =  "<%=poolRatesVb.getMaker()!=0?""+poolRatesVb.getMaker():""%>";
			document.getElementById("htxtVerifier" + <%=intidx%>).value = "<%=poolRatesVb.getVerifier()!=0?""+poolRatesVb.getVerifier():""%>";		
	<%intidx++;
	}
	if(intRecCount < 20){
		for(intRecCount=intRecCount+1;intRecCount<21;intRecCount++){
		%>
		$('#gridtableID > tbody').append('<tr id="<%=intRecCount-1%>" <%if(intRecCount%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>><td align="center">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td></tr>');
	<%}}
}else {%>
	createControls(20, addProfile);
<%}%>
fnUpdateRestrication();
</script>
<div width="100%" id="divMakerVerifier">
	<div id="addRowGrid">
		<a href="#" title="Add Row" onclick="javascript:fnExtraRecAdder(this);" class="msgButton" style="text-decoration:none;margin:0px !important;border-radius:0px !important;">Add Row</a>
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
			document.frmPoolRatesSbu.txtMainPageTotalRows.value = 0;
			showAlert("<message:message code='success' javaScriptEscape='true' />", "<%=strResult%>", 'success', '');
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
		<span class="wowwindow-title"><message:message code="poolRates" />&nbsp;<message:message code="query" /></span>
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