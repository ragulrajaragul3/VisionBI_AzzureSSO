<%@page import="com.vision.vb.LvOffsetsVb"%>
<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@include file="taglib_includes.jsp" %>
<%@page import="com.vision.util.CommonUtils"%>
<%@include file="MagnifierFunction.jsp"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@page import="com.vision.util.Constants"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.wb.MenuWb"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.vb.LegalVehiclesVb"%>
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
  	int pageSize = 10;
  	HttpSession httpses       = request.getSession();
  	ArrayList<LvOffsetsVb> lvOffsetsAC     = null;
  	String strMakerName       = "";
	String strVerifierName    = "";
	NumSubTabVb vObjNumTab   = null;
	LegalVehiclesVb legalVehiclesVb = null;
	ExceptionCode exceptionCode = null;
	ArrayList<NumSubTabVb> statusAC = null;
	ArrayList<NumSubTabVb> lvTypeAC = null;
	ArrayList<NumSubTabVb> offsetTypeAC = null;
	ArrayList<NumSubTabVb> recordTypeAC = null;
	ArrayList<NumSubTabVb> accountTypeAC = null;
	ArrayList<AlphaSubTabVb> lvAttributeAC1 = null;
	ArrayList<AlphaSubTabVb> lvAttributeAC2 = null;
	ArrayList<AlphaSubTabVb> lvAttributeAC3 = null;
	ArrayList<NumSubTabVb> aboveLineFlagAC = null;
	ArrayList<NumSubTabVb> belowLineFlagAC = null;
	ArrayList<NumSubTabVb> lowerTierFlagAC = null;
	ArrayList<NumSubTabVb> recordIndicatorAC = null;
	int queryPopupLength = -1;
	if(session.getAttribute("QueryPopupResult")!=null){
		String listResult =(String) session.getAttribute("QueryPopupResult");
		queryPopupLength = Integer.parseInt(listResult);
	}	
	if(httpses.getAttribute("pageLoadValues") != null){
		List list = (ArrayList)httpses.getAttribute("pageLoadValues");	
		if (list != null && list.size()>0){
			statusAC = (ArrayList) list.get(0);
			recordIndicatorAC = (ArrayList) list.get(1);
			lvTypeAC = (ArrayList) list.get(2);
			accountTypeAC = (ArrayList) list.get(3);
			lvAttributeAC1 = (ArrayList) list.get(4);
			lvAttributeAC2 = (ArrayList) list.get(5);
			lvAttributeAC3 = (ArrayList) list.get(6);
			offsetTypeAC = (ArrayList) list.get(7);
			recordTypeAC = (ArrayList) list.get(8);
			aboveLineFlagAC = (ArrayList) list.get(9);
			belowLineFlagAC = (ArrayList) list.get(10);
			lowerTierFlagAC = (ArrayList) list.get(11);			
		}
	}
	if("Clear".equalsIgnoreCase(actionType)){
		legalVehiclesVb = new LegalVehiclesVb();
		lvOffsetsAC = new ArrayList();
		LvOffsetsVb lvOffsetsVb = new LvOffsetsVb();
		lvOffsetsAC.add(lvOffsetsVb);
	}
	if(request.getAttribute("QueryResults") != null){
		List queryList = (ArrayList)request.getAttribute("QueryResults");
		actionType = (String)queryList.get(0);
		exceptionCode = (ExceptionCode)queryList.get(1);
		legalVehiclesVb = (LegalVehiclesVb)exceptionCode.getOtherInfo();
		if(exceptionCode.getErrorCode() == 1){
			strSeverity = "S";
			lvOffsetsAC = (ArrayList)exceptionCode.getResponse();
		}else{
			strSeverity = "F";
			strResult = exceptionCode.getErrorMsg(); 
		}
		intRecCount = lvOffsetsAC.size();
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
		legalVehiclesVb = (LegalVehiclesVb)exceptionCode.getOtherInfo();
		actionType = exceptionCode.getActionType();
		lvOffsetsAC = (ArrayList)exceptionCode.getResponse();
		intRecCount = lvOffsetsAC.size();
	}
	String strLastMove     = "";
	int intDisplaySize     = Constants.PAGE_DISPLAY_SIZE;
	int intPreviousCount   = 0;
	int intNextCount       = 0;
	long totalRows = legalVehiclesVb.getTotalRows();
	int index = (legalVehiclesVb.getInternalStatus()==0 ? 1: legalVehiclesVb.getInternalStatus());
	ResourceBundle rsb = CommonUtils.getResourceManger();
 	String displayMessage = (((index-1) * pageSize) +1)+"    "+ CommonUtils.getErrorMsg("to ",rsb) +"    "+ ((index * pageSize) > legalVehiclesVb.getTotalRows() ? legalVehiclesVb.getTotalRows() : (index * pageSize)) +"    "+ CommonUtils.getErrorMsg("of ",rsb) +"    "+ legalVehiclesVb.getTotalRows();
%>
<script type="text/javascript" src="js/jquery.dataTables.js"></script>
<script>
actionSeverity = '<%=strSeverity%>';
var dbStatus = '<%=legalVehiclesVb.getDbStatus()%>';
screenVerificationReqd = '<%=legalVehiclesVb.isVerificationRequired()%>';
actionType = '<%=actionType%>';
dynamicRowsSize = '<%=intRecCount == 0 ? 1: intRecCount%>';
mainMaker = '<%=legalVehiclesVb.getMaker()%>';
isSpecialScreen = true;
var intInitIndex = <%if(lvOffsetsAC.size()<=0){%>0<%}else{%><%=lvOffsetsAC.size() > intDisplaySize ? intDisplaySize : lvOffsetsAC.size()-1 %><%}%>;
window.history.forward(-1);
function disableKeyFields(booleanValue){
	document.frmLegalVehicles.txtLegalVehicle.disabled = booleanValue;
	document.frmLegalVehicles.lstRecordIndicator.disabled = booleanValue;
	$('#lstRecordIndicator').trigger("liszt:updated");
	if($('#txtMainPageTotalRows').val() > 0){
		for( i=0;i <= intInitIndex; i++){
			if($('#htxtnewflag'+i).val()!="true"){
				document.getElementById("lstOffsetType"+i).disabled = booleanValue;
				$('#lstOffsetType'+i).trigger("liszt:updated");
				document.getElementById("lstRecordIndicator"+i).disabled = booleanValue;
				$('#lstRecordIndicator'+i).trigger("liszt:updated");
			}
		}
	}
}
function fnUpdateRestrication(){
	if(updateRestriction == "Y"){
		if(stringHasValue(updateRestCountry)){
			document.frmLegalVehicles.txtDefaultCountry.value = updateRestCountry;
			document.frmLegalVehicles.txtDefaultCountry.disabled = true;
			$("#imgCountry").removeAttr('onclick');
			$("#imgCountry").css('cursor','default');
		}
		if(stringHasValue(updateRestLeBook)){
			document.frmLegalVehicles.txtDefaultLeBook.value = updateRestLeBook;
			document.frmLegalVehicles.txtDefaultLeBook.disabled = true;
			$("#imgLeBook").removeAttr('onclick');
			$("#imgLeBook").css('cursor','default');
		}		
		if(stringHasValue(updateRestLegalVehicle)){
			document.frmLegalVehicles.txtLegalVehicle.value = updateRestLegalVehicle;
			document.frmLegalVehicles.txtLegalVehicle.disabled = true;
			$("#imgCountry").removeAttr('onclick');
			$("#imgCountry").css('cursor','default');
		}
		if(stringHasValue(updateRestLegalVehicle)){
			document.frmLegalVehicles.txtParentLv.value = updateRestLegalVehicle;
			document.frmLegalVehicles.txtParentLv.disabled = true;
			$("#imgParentLv").removeAttr('onclick');
			$("#imgParentLv").css('cursor','default');
		}
		for( i=0;i <= intInitIndex; i++){
			if(stringHasValue(updateRestCountry)){
				document.getElementById('txtCountry'+i).value =  updateRestCountry;
				document.getElementById('txtCountry'+i).disabled = true;
				$("#imgCountry"+i).removeAttr('onclick');
				$("#imgCountry"+i).css('cursor','default');
			}
			if(stringHasValue(updateRestLeBook)){
				document.getElementById('txtLeBook'+i).value = updateRestLeBook;
				document.getElementById('txtLeBook'+i).disabled = true;
				$("#imgLeBook"+i).removeAttr('onclick');
				$("#imgLeBook"+i).css('cursor','default');
			}			
		}		
	}
}
function fnSubmitPP(){
	var output=document.getElementById('lightcontent').innerHTML;
	sessionStorage.setItem("popup",output);
	disableKeyFields(false);
	enableFormItems(false);
	document.frmLegalVehicles.txtMainPageTotalRows.value = 0;
	document.frmLegalVehicles.txtMainPageInternalStatus.value = 0;
	fnSubmitForm("queryLegalVehicles.html","frmLegalVehicles");
}
function fnCopy(){
	document.getElementById('idPreviousActionType').value = 'Copy';
	setDynaProfile(dynamicRowsSize, 'Copy',screenVerificationReqd,currentMaker, pAdd, pModify, pDelete, pInquiry, pVerification);
	disableKeyFields(false);
	fnUpdateRestrication();
	if(document.getElementById("divMakerVerifier1")){
		document.getElementById("divMakerVerifier1").style.display='none';
	}
	$("#divMakerVerifier > table").css('display','none');
 	$("#divMakerVerifier > hr").css('display','none');
}
var ajx_req1;
function fnQuery(){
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
	<%if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length()>0){%>
		sessionStorage.removeItem("popup");
		disableKeyFields(false);
		enableFormItems(false);
		$("#txtCsrfPreventionSalt").prop("disabled",false);
		fnSubmitForm("queryLegalVehicles.html","frmLegalVehicles");
	<%}else{%>
		var queryString='';
		queryString = $("#frmLegalVehicles").serialize();
	    if(ajx_req1){
		  	ajx_req1.abort();
	   	}
		    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'queryPopupLegalVehicles.html?'+queryString,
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
		    <%}%>
}
function fnReview(){
	var legalVehicle = document.getElementById('txtLegalVehicle').value;
	var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
	var queryString='';
	queryString=queryString+'legalVehicle='+legalVehicle;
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
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'reviewLegalVehicles.html?'+queryString,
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
function fnReviewView(intIndex){
	var legalVehicle = document.getElementById('txtLegalVehicle').value;
	var offsetType = document.getElementById('lstOffsetType'+intIndex).value;	
	var queryString='';
	var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
	queryString=queryString+'legalVehicle='+legalVehicle;
	queryString=queryString+'&offsetType='+offsetType;
	queryString=queryString+'&csrfPreventionSalt='+saltToken;
	if(document.getElementById('lightcontent')){
        var c=$('#lightcontent').attr('class');
        if(c=='white_overlaycontent expand1'){
            c='white_overlaycontent expand';
        }
        if(c!='white_overlaycontent expand'){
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
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'reviewLegalVehiclesOffset.html?'+queryString,
		 	 type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		 	beforeSend: function (){
		 	  		document.getElementById('lightcontentreview').style.display='none';
					document.getElementById('fadecontentreview').style.display='none';	
         		    showProgressBar();
      	 	  },complete: function (){
		          	hideProgressBar();
		        	document.getElementById('lightcontentreview').style.display='block';
					document.getElementById('fadecontentreview').style.display='block';	
					$('.display1').dataTable( {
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
	fnSubmitForm("clearLegalVehicles.html","frmLegalVehicles");
}
var array;
function fnValidate(operation){
	if(!stringHasValue(document.getElementById('txtLegalVehicle').value)){
		showAlert("<message:message code='legalVehicle' javaScriptEscape='true' />", "<message:message code='alertPleaseEnterValueForLegalVehicle' javaScriptEscape='true' />", 'error', 'txtLegalVehicle');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtLegalVehicleDescription').value)){
		showAlert("<message:message code='description' javaScriptEscape='true' />", "<message:message code='alertLVDescription' javaScriptEscape='true' />", 'error', 'txtLegalVehicleDescription');		
		return false;
	}
	if(!stringHasValue(document.getElementById('txtParentLv').value)){
		showAlert("<message:message code='parentLV' javaScriptEscape='true' />", "<message:message code='alertParentLV' javaScriptEscape='true' />", 'error', 'txtParentLv');		
		return false;
	}
	if(!stringHasValue(document.getElementById('txtExtReportingCode').value)){
		showAlert("<message:message code='extReportingCode' javaScriptEscape='true' />", "<message:message code='alertExtReportingCode' javaScriptEscape='true' />", 'error', 'txtExtReportingCode');		
		return false;
	}
	if(!stringHasValue(document.getElementById('txtFunctionalCurrency').value)){
		showAlert("<message:message code='functionCurrency' javaScriptEscape='true' />", "<message:message code='alertFunctionalCurrency' javaScriptEscape='true' />", 'error', 'txtFunctionalCurrency');		
		return false;
	}
	$('#txtFunctionalCurrency').val($('#txtFunctionalCurrency').val().toUpperCase());
	if(!stringHasValue(document.getElementById('txtDefaultCountry').value)){
		showAlert("<message:message code='defaultCountry' javaScriptEscape='true' />", "<message:message code='alertDefaultCountry' javaScriptEscape='true' />", 'error', 'txtDefaultCountry');
		return false;
	}
	$('#txtDefaultCountry').val($('#txtDefaultCountry').val().toUpperCase());
	if(!stringHasValue(document.getElementById('txtDefaultLeBook').value)){
		showAlert("<message:message code='defaultLeBook' javaScriptEscape='true' />", "<message:message code='alertDefaultLEBook' javaScriptEscape='true' />", 'error', 'txtDefaultLeBook');		
		return false;
	}
	if(document.getElementById('lstLvType').value == '-1'){
		showAlert("<message:message code='lvType' javaScriptEscape='true' />", "<message:message code='alertLVType' javaScriptEscape='true' />", 'error', 'lstLvType');		
		return false;
	}
	if(document.getElementById('lstAccountingType').value == '-1'){
		showAlert("<message:message code='accountingType' javaScriptEscape='true' />", "<message:message code='alertAccountingType' javaScriptEscape='true' />", 'error', 'lstAccountingType');		
		return false;
	}
	if(!stringHasValue(document.getElementById('txtCountryOfInc').value)){
		showAlert("<message:message code='countryofInc' javaScriptEscape='true' />", "<message:message code='alertCountryOfInc' javaScriptEscape='true' />", 'error', 'txtCountryOfInc');
		return false;
	}
	$('#txtCountryOfInc').val($('#txtCountryOfInc').val().toUpperCase());
	if(document.getElementById('lstAboveLineFlag').value == '-1'){
		showAlert("<message:message code='aboveLineFlag' javaScriptEscape='true' />", "<message:message code='alertAboveLineFlag' javaScriptEscape='true' />", 'error', 'lstAboveLineFlag');		
		return false;
	}
	if(document.getElementById('lstBelowLineFlag').value == '-1'){
		showAlert("<message:message code='belowLineFlag' javaScriptEscape='true' />", "<message:message code='alertBelowLineFlag' javaScriptEscape='true' />", 'error', 'lstBelowLineFlag');		
		return false;
	}
	if(document.getElementById('lstConsolidated').value == '-1'){
		showAlert("<message:message code='consolidated' javaScriptEscape='true' />", "<message:message code='alertConsolidated' javaScriptEscape='true' />", 'error', 'lstConsolidated');		
		return false;
	}
	if(document.getElementById('lstLowerTierFlag').value == '-1'){
		showAlert("<message:message code='lowerTierFlag' javaScriptEscape='true' />", "<message:message code='alertLowerTierFlag' javaScriptEscape='true' />", 'error', 'lstLowerTierFlag');		
		return false;
	}
	if(document.getElementById('lstLvAttribute1').value == '-1'){
		showAlert("<message:message code='lvAttribute1' javaScriptEscape='true' />", "<message:message code='alertLVAttribute1' javaScriptEscape='true' />", 'error', 'lstLvAttribute1');		
		return false;
	}
	if(document.getElementById('lstLvAttribute2').value == '-1'){
		showAlert("<message:message code='lvAttribute2' javaScriptEscape='true' />", "<message:message code='alertLVAttribute2' javaScriptEscape='true' />", 'error', 'lstLvAttribute2');		
		return false;
	}
	if(document.getElementById('lstLvAttribute3').value == '-1'){
		showAlert("<message:message code='lvAttribute3' javaScriptEscape='true' />", "<message:message code='alertLVAttribute3' javaScriptEscape='true' />", 'error', 'lstLvAttribute3');		
		return false;
	}
	if(document.getElementById('lstLvStatus').value == '-1'){
		document.getElementById('lstLvStatus').value = 0;
		$('#lstLvStatus').trigger("liszt:updated");
	}
	array= new Array();
	var flag = false;
	var intCount = document.frmLegalVehicles.htxtoffset.value;
	for (intidx=0 ; intidx < intCount ; intidx++){
		if(document.getElementById("chk"+intidx).checked){
			flag = true;
			if(!fnDoValidate(intidx)){return false;};
			if(!fnValidateDynamicScreens(operation, pVerification,  currentMaker, 'lstLvOffsetStatus'+ intidx, "lstRecordIndicator"+ intidx, "htxtdatabasestatus"+ intidx, "txtMaker"+ intidx)){return false;};
		}
		array.push(document.getElementById("lstOffsetType" + intidx).value);
	}
	for(var i=0;i<array.length;i++){
		for(var j=i+1;j<array.length;j++){
			if(array[i]==array[j]){
				$.msgBox({
				    title:"<message:message code='offsetType' javaScriptEscape='true' />",
				    content:"<message:message code='alertOffsetTypeAalreadyPresent' javaScriptEscape='true' />",
				    type:"error"
				});		
				return false;
			}
		}
	}
	if(operation == 'Reject' || operation == 'Approve'){
		var content = '';
		if(operation == 'Reject'){
			content = "<message:message code='reject' javaScriptEscape='true' /> ";
		}else if(operation == 'Approve'){
			content = "<message:message code='approve' javaScriptEscape='true' /> ";
		}		
		if(!flag && document.getElementById("lstRecordIndicator").value == 0 && document.getElementById("txtPendingRecordsCount").value>0){
			showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertPleaseSelectAnyPendingSelectionsRecords' javaScriptEscape='true' /> "+content, 'error', '');
			return false;
		}
		if(!flag && document.getElementById("txtPendingRecordsCount").value>0){
			$.msgBox({
			    title:"<message:message code='confirm' javaScriptEscape='true' />",
			    content:"<message:message code='alertDoyouwantto' javaScriptEscape='true' /> "+content+"<message:message code='confirmLegalVehiclesLegalVehiclesOffsetRecords' javaScriptEscape='true' />"+"\n"+"<message:message code='alertClickYesProceed' javaScriptEscape='true' />",
			    type: "confirm",
			    buttons: [{ value: "<message:message code='yes' javaScriptEscape='true' />" }, { value: "<message:message code='no' javaScriptEscape='true' />" }],
			    success: function (result) {
			        if (result == "<message:message code='yes' javaScriptEscape='true' />") {
			        	fnConfirmRejAppr(operation);
			        }
			    }
			});
			return;
		}
	}
	if(operation == 'Delete'){
		if(!flag && document.getElementById('lstRecordIndicator').value == 0 && document.getElementById("txtOffsetRecordsCount").value > 0){
			$.msgBox({
			    title:"<message:message code='confirm' javaScriptEscape='true' />",
			    content:"<message:message code='alertDoyouwantto' javaScriptEscape='true' /> "+"<message:message code='delete' javaScriptEscape='true' /> "+"<message:message code='confirmLegalVehiclesLegalVehiclesOffsetRecords' javaScriptEscape='true' />"+"\n"+"<message:message code='alertClickYesProceed' javaScriptEscape='true' />",
			    type: "confirm",
			    buttons: [{ value: "<message:message code='yes' javaScriptEscape='true' />" }, { value: "<message:message code='no' javaScriptEscape='true' />" }],
			    success: function (result) {
			        if (result == "<message:message code='yes' javaScriptEscape='true' />") {
			        	fnSubmitForm("deleteLegalVehicles.html","frmLegalVehicles");
			        }
			    }
			});
			return;
		}
	}
	return true;
}
function fnDoValidate(intidx){
	if(document.getElementById('lstOffsetType'+ intidx).value == '-1'){
		showAlert("<message:message code='offsetType' javaScriptEscape='true' />", "<message:message code='alertOffsetType' javaScriptEscape='true' />", 'error', 'lstOffsetType'+ intidx);		
		return false;
	}
	if(!stringHasValue(document.getElementById('txtCountry'+ intidx).value)){
		showAlert("<message:message code='country' javaScriptEscape='true' />", "<message:message code='alertPleaseEnterValueForCountry' javaScriptEscape='true' />", 'error', 'txtCountry'+ intidx);
		return false;
	}
	$('#txtCountry'+ intidx).val($('#txtCountry'+ intidx).val().toUpperCase());
	if(!stringHasValue(document.getElementById('txtLeBook'+ intidx).value)){
		showAlert("<message:message code='leBook' javaScriptEscape='true' />", "<message:message code='alertPleaseEnterValueForLEBook' javaScriptEscape='true' />", 'error', 'txtLeBook'+ intidx);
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
    if (!stringHasValue(document.getElementById('txtBsGl'+ intidx).value)){
    	showAlert("<message:message code='bsGl' javaScriptEscape='true' />", "<message:message code='alertBsGl' javaScriptEscape='true' />", 'error', "txtBsGl"+ intidx);
		return false;
    }
    if (!stringHasValue(document.getElementById('txtPlGl'+ intidx).value)){
    	showAlert("<message:message code='plGL' javaScriptEscape='true' />", "<message:message code='alertPlGl' javaScriptEscape='true' />", 'error', "txtPlGl"+ intidx);
		return false;
    }
    if (!stringHasValue(document.getElementById('txtVisionOuc'+ intidx).value)){
    	showAlert("<message:message code='visionOUC' javaScriptEscape='true' />", "<message:message code='alertvisionOuc' javaScriptEscape='true' />", 'error', "txtVisionOuc"+ intidx);
		return false;
    }
	if(document.getElementById('lstRecordType'+ intidx).value == '-1'){
		showAlert("<message:message code='recordType' javaScriptEscape='true' />", "<message:message code='alertRecordType' javaScriptEscape='true' />", 'error', 'lstRecordType'+ intidx);		
		return false;
	}    
    if (document.getElementById('lstLvOffsetStatus'+ intidx).value == -1){
    	document.getElementById('lstLvOffsetStatus'+ intidx).value = 0;
    	$('#lstLvOffsetStatus'+intidx).trigger("liszt:updated");
    }
	return true;
}
function fnAdd(){
	if(fnValidate('Add')){
		if(document.getElementById('lstLvStatus').value != 0){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertAdditionofonlyactiverecordisallowed' javaScriptEscape='true' />", 'error', 'lstLvStatus');
			return;
		}		
		fnSubmitForm("addLegalVehicles.html","frmLegalVehicles");
	}
}
function fnModify(){
	if(fnValidate('Modify')){
		if(dbStatus == 9 && document.getElementById('lstLvStatus').value == 9){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertCannotmodifyadeletedrecord' javaScriptEscape='true' />", 'error', 'lstLvStatus');			
			return false;
		}
		if(document.getElementById('lstRecordIndicator').value == 3){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertDeletePendingrecordscannotbemodified' javaScriptEscape='true' />", 'error', 'lstLvStatus');			
			return false;
		}
		if(document.getElementById('lstLvStatus').value == 9){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertDeleteStatuscannotbesetthroughModifyoption' javaScriptEscape='true' />", 'error', 'lstLvStatus');
			return false;
		}
		if ((!(dbStatus == 0)) && (!(document.getElementById('lstLvStatus').value == 0))){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertModifyallowedonlyforActiveRecord' javaScriptEscape='true' />", 'error', 'lstLvStatus');			
			return false;
		}
		if(document.getElementById('lstRecordIndicator').value == 2 && (document.getElementById('lstLvStatus').value == 1 
						|| document.getElementById('lstLvStatus').value == 9 || document.getElementById('lstLvStatus').value == 2)){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertOnlyactiverecordisallowedforAddPending' javaScriptEscape='true' />", 'error', 'lstLvStatus');			
			return false;
		}
		if(document.getElementById('lstRecordIndicator').value == 2 && document.getElementById('lstLvStatus').value !=0){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertOnlyactiverecordisallowedforAddPending' javaScriptEscape='true' />", 'error', 'lstLvStatus');			
			return false;
		}
		if(document.getElementById('lstRecordIndicator').value == -1 && document.getElementById('lstLvStatus').value != 0){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertAdditionofonlyactiverecordisallowed' javaScriptEscape='true' />", 'error', 'lstLvStatus');			
			return false;
		}		
		fnSubmitForm("modifyLegalVehicles.html","frmLegalVehicles");
	}
}
function fnDelete(){
	if(fnValidate('Delete')){
		if (dbStatus == 9){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertRecordhasalreadybeendeleted' javaScriptEscape='true' />", 'error', 'lstLvStatus');			
			return false;
		}
		fnSubmitForm("deleteLegalVehicles.html","frmLegalVehicles");
	}
}
function fnReject(){
	if(fnValidate('Reject')){
		fnSubmitForm("rejectLegalVehicles.html","frmLegalVehicles");
	}
}
function fnConfirmRejAppr(operation){
	if(operation == 'Reject')
		fnSubmitForm("rejectLegalVehicles.html","frmLegalVehicles");
	else
		fnSubmitForm("approveLegalVehicles.html","frmLegalVehicles");
}
function fnApprove(){
	if(fnValidate('Approve')){
		fnSubmitForm("approveLegalVehicles.html","frmLegalVehicles");
	}
}
function fnClearDescription(){
	if(!stringHasValue(document.getElementById('txtParentLv').value)){
		document.getElementById('txtParentLvDesc').value = "";	
	}
}
function fnChangedRecord(intRecordno) {
	document.getElementById("chk"+intRecordno).checked = true;
	table.fnAdjustColumnSizing(false);
	var t = setTimeout(function () { table.fnAdjustColumnSizing(false);}, 100);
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
			$('#gridtableID > tbody').append('<tr id="'+intIndex+'" class="'+cls+'"><td align="center">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td></tr>');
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
    var td12 = document.createElement('td');
    var td13 = document.createElement('td');
    var td14 = document.createElement('td');
    var td15 = document.createElement('td');
    
    
    if(intIndex % 2==0)
		e1.className  = 'row1';
    else
    	e1.className  = 'row2';
    td1.align='center';
    td2.align='center';
    td3.align='left';
    td4.align='left';
    td5.align='left';
    td6.align='left';
    td7.align='left';
    td8.align='left';
    td9.align='left';
    td10.align='left';
    td11.align='center';
    td12.align='center';
    td13.align='center';
    td14.align='center';
    td15.align='center';
    
    
    td1.innerHTML="<input class=checkbox type=checkbox name='chk" + intIndex + "' id='chk" + intIndex + "' >";

    strInnerHtml = "<select class='chosen-select'  style='width:100%' name='lstOffsetType"+ intIndex + "' id='lstOffsetType"+ intIndex + "' onChange=\"fnChangedRecord('"+ intIndex +"',this);\" size=1>";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code="select" /></option>";
    <% for (NumSubTabVb frNumTab : offsetTypeAC){%>
	   	strInnerHtml = strInnerHtml + "<option value = '<%=frNumTab.getNumSubTab()%>' ><%=frNumTab.getDescription()%></option>";
     <%}%>
    strInnerHtml = strInnerHtml + " </select>";
	td2.innerHTML= strInnerHtml;

	td3.innerHTML = "<input class='x-form-text x-form-field' type='text' name='txtCountry"+ intIndex + "' id='txtCountry"+ intIndex + "' value='' style='width:93%;text-transform :uppercase;' size=40 maxlength=2 onKeyup='return fnEnterOnlyAlpha(event,this);' onkeypress='return fnEnterOnlyAlpha(event,this);' onBlur='fnEnterOnlyAlpha(event, this);fnChangedRecord("+ intIndex +");'>"

	td4.innerHTML = "<input class='x-form-text x-form-field' type='text' name='txtLeBook"+ intIndex + "' id='txtLeBook"+ intIndex + "' value='' style='width:93.5%' size=40 maxlength=2 onkeypress='return blockNonNumbers(this, event, false, false);' onBlur='fnEnterAlphaNumber(event, this);fnChangedRecord("+ intIndex +");'>"

	td5.innerHTML = "<input class='x-form-text x-form-field' type='text' name='txtContractId"+ intIndex + "' id='txtContractId"+ intIndex + "' value='' style='width:97%;text-transform :uppercase;' size=180 maxlength=20 onkeyup='return fnEnterAlphaNumber(event, this);' onkeypress='return fnEnterAlphaNumber(event, this);' onBlur='fnEnterAlphaNumber(event, this);fnChangedRecord("+ intIndex +");'>"

	strInnerHtml = "<input class='x-form-text x-form-field' type='text' name='txtCustomerId"+ intIndex + "' id='txtCustomerId"+ intIndex + "' value='' style='width:78%;text-transform :uppercase;' maxlength=14 onkeyup='return fnEnterAlphaNumber(event, this);' onkeypress='return fnEnterAlphaNumber(event, this);' onBlur='fnEnterAlphaNumber(event, this);fnChangedRecord("+ intIndex +");'>"
	strInnerHtml = strInnerHtml +"&nbsp;<img src='images/nav_screen_23.png' class='magimg' id='imgCustomerId"+intIndex+"' onClick=\"fnCustomers('txtCustomerId"+ intIndex + "', '', 'txtCountry"+ intIndex + "', 'txtLeBook"+ intIndex + "', '<message:message code='customerId'/>')\" style='cursor:pointer;' >";
	td6.innerHTML= strInnerHtml;
	
    strInnerHtml = "<input class='x-form-text x-form-field' type='text' name='txtBsGl"+ intIndex + "' id='txtBsGl"+ intIndex + "' value='' style='width:78%' size=85 maxlength=12 onkeypress='return blockNonNumbers(this, event, false, false);' onBlur='fnOnlyInt(event, this);fnChangedRecord("+ intIndex +");'>";
    strInnerHtml = strInnerHtml +"&nbsp;<img src='images/nav_screen_23.png' class='magimg' id='imgBsGl"+intIndex+"' onClick=\"fnGlCodes('txtBsGl"+ intIndex + "', '', 'txtCountry"+ intIndex + "', 'txtLeBook"+ intIndex + "', '<message:message code='bsGl'/>')\" style='cursor:pointer;' >";
    td7.innerHTML= strInnerHtml;

    strInnerHtml = "<input class='x-form-text x-form-field' type='text' name='txtPlGl"+ intIndex + "' id='txtPlGl"+ intIndex + "' value='' style='width:78%' size=85 maxlength=12 onkeypress='return blockNonNumbers(this, event, false, false);' onBlur='fnOnlyInt(event, this);fnChangedRecord("+ intIndex +");'>";
    strInnerHtml = strInnerHtml +"&nbsp;<img src='images/nav_screen_23.png' class='magimg' id='imgPlGl"+intIndex+"' onClick=\"fnGlCodes('txtPlGl"+ intIndex + "', '', 'txtCountry"+ intIndex + "', 'txtLeBook"+ intIndex + "', '<message:message code='plGL'/>')\" style='cursor:pointer;' >";
    td8.innerHTML= strInnerHtml;

    strInnerHtml = "<input class='x-form-text x-form-field' type='text' name='txtVisionOuc"+ intIndex + "' id='txtVisionOuc"+ intIndex + "' value='' style='width:78%;text-transform :uppercase;' size=120 maxlength=10 onkeyup='return fnEnterAlphaNumber(event, this);' onkeypress='return fnEnterAlphaNumber(event, this);' onBlur='fnEnterAlphaNumber(event, this);fnChangedRecord("+ intIndex +");'>";
    strInnerHtml = strInnerHtml +"&nbsp;<img src='images/nav_screen_23.png' class='magimg' id='imgVisionOuc"+intIndex+"' onClick=\"fnVisionOuc('txtVisionOuc"+ intIndex + "', '', 'txtCountry"+ intIndex + "', 'txtLeBook"+ intIndex + "', '<message:message code='visionOUC'/>')\" style='cursor:pointer;' >";
    td9.innerHTML= strInnerHtml;
    
    strInnerHtml = "<select class='chosen-select'  style='width:100%' name='lstRecordType"+ intIndex + "' id='lstRecordType"+ intIndex + "' onChange=\"fnChangedRecord('"+ intIndex +"',this);\" size=1>";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code="select" /></option>";
    <% for (NumSubTabVb frNumTab : recordTypeAC){%>
	   	strInnerHtml = strInnerHtml + "<option value = '<%=frNumTab.getNumSubTab()%>' ><%=frNumTab.getDescription()%></option>";
     <%}%>
    strInnerHtml = strInnerHtml + " </select>";
	td10.innerHTML= strInnerHtml;	
	
    strInnerHtml = "<select class='chosen-select' style='width:100%' name='lstLvOffsetStatus"+ intIndex + "'  id='lstLvOffsetStatus"+ intIndex + "' onChange=\"fnChangedRecord('"+ intIndex +"',this);\" size=1>";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code="select" /></option>";
    <% for (int intidx = 0; intidx < statusAC.size(); intidx++){%>
    	<%NumSubTabVb frNumTab = (NumSubTabVb) statusAC.get(intidx);%>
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
    td11.innerHTML= strInnerHtml;
    
    strInnerHtml = "<select class='chosen-select'  style='width:100%' name='lstRecordIndicator"+ intIndex + "' id='lstRecordIndicator"+ intIndex + "' onChange=\"fnChangedRecord('"+ intIndex +"',this);\" size=1>";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code="select" /></option>";
    <% for (int intidx = 0; intidx < recordIndicatorAC.size(); intidx++){%>
    	<%NumSubTabVb frNumTab = (NumSubTabVb) recordIndicatorAC.get(intidx);%>
	    	strInnerHtml = strInnerHtml + "<option value = '<%=frNumTab.getNumSubTab()%>' ><%=frNumTab.getDescription()%></option>";
     <%}%>
    strInnerHtml = strInnerHtml + " </select>";
	td12.innerHTML= strInnerHtml;
	    //Maker
    td13.innerHTML= "<label type=text style='text-align:center;width: 50px;color:#000;' name='txtMaker" + intIndex + "' id='txtMaker" + intIndex + "'/>";
    //Verifier
    td14.innerHTML= "<label type=text style='text-align:center;width: 50px;color:#000;' name='txtVerifier" + intIndex + "' id='txtVerifier" + intIndex + "' />";
	if(enableA == true || enableA =="true"){
		td15.innerHTML=" <a  onClick='javascript:fnReviewView("+intIndex+");fnRevDrag();' style='cursor:hand;color:#4D6096;' href='#' name='Review"+intIndex+"'><message:message code='view' /></a>"; 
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
	var intCount = document.frmLegalVehicles.htxtoffset.value;
	for (intidx=intCount-1 ; intidx < intCount ; intidx++){
		check = 0;
		if(!fnDoValidate(intidx)){return false;};
	}
	intidx = intidx + 1;
    addControls(intidx-1,false,true);
	document.frmLegalVehicles.htxtoffset.value = intidx ;
	elename = "htxtrecordflag" + (intidx-1);
	document.getElementById(elename).value = '0';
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
	fnSubmitForm("queryLegalVehicles.html","frmLegalVehicles");
}
function fnCountryLocal(txtCurrentCountry, txtCurrentCountryDesc,title){
	var query = "SELECT COUNTRY, COUNTRY_DESCRIPTION FROM COUNTRIES WHERE COUNTRY_STATUS = 0";
	var currentCountry = document.getElementById(txtCurrentCountry).value;
	if(stringHasValue(currentCountry)){
		query =  query+" AND COUNTRY LIKE ___"+currentCountry+"---! ";
	}
	query = query + " ORDER BY COUNTRY";
	fnQueryString(txtCurrentCountry, '' , txtCurrentCountryDesc, "<message:message code='country'/>", "<message:message code='description'/>", '', title, query, 0);	
}

function enableFormItems(booleanValue){
	var limit = document.frmLegalVehicles.elements.length;
	for (i=0;i<limit;i++) {
		document.frmLegalVehicles.elements[i].disabled = booleanValue;
	}
	var intCount = document.frmLegalVehicles.htxtoffset.value;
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
		"sScrollX": "100%",
		"sScrollXInner": "160%",
     	"columns": [
                    { width: "2%" },
                  { width: "10%" },
                  { width: "4%" },
                  { width: "4%" },
                  { width: "10%" },
                  { width: "10%" },
                  { width: "8%" },
                  { width: "8%" },
                  { width: "8%" },
                  { width: "10%" },
                  { width: "6%" },
                  { width: "10%" },
                  { width: "5%" },
                  { width: "14%" },
                  { width: "19%" }
              ]   
		    
	 });

	if($('#gridtableID_wrapper')){
		  gridTabH=$('#gridtableID_wrapper').height();
	 }	
	 	table.fnAdjustColumnSizing(false);
		var t = setTimeout(function () { table.fnAdjustColumnSizing(false);}, 100);
  		<% if(!"Clear".equalsIgnoreCase(actionType)){%>
 		var dataH1=cenH - (mvH+pagH)+"px"; 
 		<%}else{%>
 			var dataH1=cenH - (mvH)+"px";
 		<%}%>
		$('#mainDiv').css('height',dataH1);
	 
	  if($('.dataTables_scrollBody').length>0){
    	// $('.dataTables_scrollBody').css('overflow-y','hidden');
		// $('.dataTables_scrollBody').css('overflow-x','auto');
     }
	 $(window).resize( function () {
			table.fnAdjustColumnSizing(false);
			var t = setTimeout(function () { table.fnAdjustColumnSizing(false);}, 100);
    });
});

</script>
<div id="mainDiv">
<form method="POST" name="frmLegalVehicles" id="frmLegalVehicles">
	<input type="hidden" name="MainPageInternalStatus" id="txtMainPageInternalStatus" value="<%=legalVehiclesVb.getInternalStatus() %>"/>
	<input type="hidden" name="MainPageCurrentPage" id="txtMainPageCurrentPage" value="<%=legalVehiclesVb.getCurrentPage() %>"/>
	<input type="hidden" name="MainPageTotalRows" id="txtMainPageTotalRows" value="<%=legalVehiclesVb.getTotalRows() %>"/>
	<input type="hidden" name="txtRecodCount" value="<%=intRecCount%>"/>
	<input type="hidden" name="isPagination" id="isPagination" value="false"/>
	<input type= "hidden" name="htxtoffset" value="<%=intRecCount == 0 ? 1: intRecCount%>">
	<input type="hidden" id="txtPendingRecordsCount" value="<%= legalVehiclesVb.getPendingRecordsCount()%>"/>
	<input type="hidden" id="txtOffsetRecordsCount" value="<%= legalVehiclesVb.getOffsetRecordsCount()%>"/>
	<input type="hidden" id="idPreviousActionType" name="previousActionType"/>
	<input type="hidden" name="maker" id="htxmainmaker" value="<%=legalVehiclesVb.getMaker()%>"/>
	<input type="hidden" name="verifier" id="htxmainverifier" value="<%=legalVehiclesVb.getVerifier()%>"/>
	<input type="hidden" name="dateLastModified" id="htxLastModified" value="<%=legalVehiclesVb.getDateLastModified()%>"/>
	<input type="hidden" name="dateCreation" id="htxCreation" value="<%=legalVehiclesVb.getDateCreation()%>"/>	
    <input type="hidden" name="csrfPreventionSalt" id="txtCsrfPreventionSalt" value="<c:out value='${csrfPreventionSalt}'/>"/>
	<table width="100%" cellspacing="0" cellpadding="0" border="0" id="tableID">
		<tr>
		<td nowrap><message:message code="recordIndicator" /></td>
		<td >
	       <select class='chosen-select'  name="recordIndicator" id="lstRecordIndicator" style="width:308px;">
	       <option selected value="-1"><message:message code="select" /></option>
				<% for (Ctr = 0; Ctr < recordIndicatorAC.size(); Ctr++){
				vObjNumTab = (NumSubTabVb) recordIndicatorAC.get(Ctr);
				if (legalVehiclesVb.getRecordIndicator()== vObjNumTab.getNumSubTab()){%>
				<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
				<%}else{%>
				<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
				<%}}%>
				</select>
		</td>
		<td id="tdID" nowrap><message:message code="status" /></td>
		<td id="tdID">
				<select class='chosen-select'  name="lvStatus" id="lstLvStatus" style="width:308px;">
				<option value="-1"><message:message code="select" /></option>
				<% for (NumSubTabVb numSubTabVb : statusAC){
				if (legalVehiclesVb.getLvStatus()== numSubTabVb.getNumSubTab()){%>
				<option Selected value = "<%=numSubTabVb.getNumSubTab()%>" >  <%=numSubTabVb.getDescription().trim()%></option>
				<%}else{%>
				<option value = "<%=numSubTabVb.getNumSubTab()%>" >  <%=numSubTabVb.getDescription().trim()%></option>
				<%}}%>
				</select>
		</td>
	</tr>
		<tr>
			<td id="tdID"><message:message code="legalVehicle" />&nbsp;<font color="#FF0000">*</font></td>
			<td id="tdID">
				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="legalVehicle" style="width: 300px;"
				maxlength="5" id="txtLegalVehicle" value="<%=legalVehiclesVb.getLegalVehicle()%>" onkeypress="return blockNonNumbers(this, event, false, false);" 
				onBlur="fnOnlyInt(event, this);">
			</td>
			<td id="tdID"><message:message code="description" /></td>
			<td id="tdID">
				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="lvDescription" style="width: 300px;"
				maxlength="45" id="txtLegalVehicleDescription" value="<%=legalVehiclesVb.getLvDescription()%>">
			</td>			
		</tr>	
		<tr>
			<td id="tdID"><message:message code="parentLV" /></td>
			<td id="tdID">
				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="parentLv" style="width: 300px;"
				maxlength="5" id="txtParentLv" value="<%=legalVehiclesVb.getParentLv()%>" onkeypress="return blockNonNumbers(this, event, false, false);" 
				onBlur="fnOnlyInt(event, this); fnClearDescription();">
				<img src="images/nav_screen_23.png" class='magimg' id='imgParentLv' onclick="fnLegalVehicle('txtParentLv', 'txtParentLvDesc', '<message:message code='parentLV' />')"/>				
			</td>
			<td id="tdID"><message:message code="description" /></td>
			<td id="tdID">
				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="parentLvDesc" style="width: 300px;"
				id="txtParentLvDesc" value="<%=legalVehiclesVb.getParentLvDesc()%>" readonly="readonly">
			</td>			
		</tr>
		<tr>
			<td id="tdID"><message:message code="extReportingCode" /></td>
			<td id="tdID">
				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="extReportingCode" style="width: 300px;text-transform: uppercase;"
				maxlength="10" id="txtExtReportingCode" value="<%=legalVehiclesVb.getExtReportingCode()%>" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
				onBlur="fnEnterAlphaNumber(event, this);">
			</td>
			<td id="tdID"><message:message code="functionCurrency" /></td>
			<td id="tdID"> 
				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="functionalCurrency" style="width: 300px; text-transform: uppercase" 
				maxlength="3" id="txtFunctionalCurrency" value="<%=legalVehiclesVb.getFunctionalCurrency()%>" onkeyup="return fnEnterOnlyAlpha(event,this);" onkeypress="return fnEnterOnlyAlpha(event,this);" 
				onBlur="fnEnterOnlyAlpha(event, this);">
				<img src="images/nav_screen_23.png" style="cursor: pointer;" class="magimg" onclick="fnCurrency('txtFunctionalCurrency', '', '<message:message code='functionCurrency' />')"/>
			</td>			
		</tr>		
		<tr>
			<td id="tdID"><message:message code="defaultCountry" /></td>
			<td id="tdID"> 
				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="defaultCountry" style="width: 300px; text-transform: uppercase" 
				maxlength="2" id="txtDefaultCountry" value="<%=legalVehiclesVb.getDefaultCountry()%>" onkeyup="return fnEnterOnlyAlpha(event,this);" onkeypress="return fnEnterOnlyAlpha(event,this);" 
				onBlur="fnEnterOnlyAlpha(event, this);">
				<img src="images/nav_screen_23.png" class='magimg' id='imgCountry' onclick="fnCountryLeBook('txtDefaultCountry', 'txtDefaultLeBook', '', '<message:message code='countryLEBook' />')"/>
			</td>
			<td id="tdID"><message:message code="defaultLeBook" /></td>
			<td id="tdID">
				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="defaultLeBook" style="width: 300px;"
				maxlength="2" id="txtDefaultLeBook" value="<%=legalVehiclesVb.getDefaultLeBook()%>" onkeypress="return blockNonNumbers(this, event, false, false);" 
				onBlur="fnEnterAlphaNumber(event, this);">
				<img src="images/nav_screen_23.png" class='magimg' id='imgLeBook' onclick="fnCountryLeBook('txtDefaultCountry', 'txtDefaultLeBook', '', '<message:message code='countryLEBook' />')"/>
			</td>
		</tr>
		<tr>
			<td id="tdID" nowrap><message:message code="lvType" /></td>
			<td id="tdID">
					<select class='chosen-select'  name="lvType" id="lstLvType" style="width:308px;">
					<option value="-1"><message:message code="select" /></option>
					<% for (NumSubTabVb numSubTabVb : lvTypeAC){
					if (legalVehiclesVb.getLvType()== numSubTabVb.getNumSubTab()){%>
					<option Selected value = "<%=numSubTabVb.getNumSubTab()%>" >  <%=numSubTabVb.getDescription().trim()%></option>
					<%}else{%>
					<option value = "<%=numSubTabVb.getNumSubTab()%>" >  <%=numSubTabVb.getDescription().trim()%></option>
					<%}}%>
					</select>
			</td>
			<td id="tdID" nowrap><message:message code="accountingType" /></td>
			<td id="tdID">
					<select class='chosen-select'  name="accountingType" id="lstAccountingType" style="width:308px;">
					<option value="-1"><message:message code="select" /></option>
					<% for (NumSubTabVb numSubTabVb : accountTypeAC){
					if (legalVehiclesVb.getAccountingType()== numSubTabVb.getNumSubTab()){%>
					<option Selected value = "<%=numSubTabVb.getNumSubTab()%>" >  <%=numSubTabVb.getDescription().trim()%></option>
					<%}else{%>
					<option value = "<%=numSubTabVb.getNumSubTab()%>" >  <%=numSubTabVb.getDescription().trim()%></option>
					<%}}%>
					</select>
			</td>
		</tr>
		<tr>
			<td id="tdID"><message:message code="countryofInc" /></td>
			<td id="tdID"> 
				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="countryOfInc" style="width: 300px; text-transform: uppercase" 
				maxlength="2" id="txtCountryOfInc" value="<%=legalVehiclesVb.getCountryOfInc()%>" onkeyup="return fnEnterOnlyAlpha(event,this);" onkeypress="return fnEnterOnlyAlpha(event,this);" 
				onBlur="fnEnterOnlyAlpha(event, this);">
				<img src="images/nav_screen_23.png" class='magimg' id='imgCountryOfInce' onclick="fnCountryLocal('txtCountryOfInc', '','<message:message code='country' />')"/>
			</td>
		</tr>
		<tr>
			<td colspan="6" id="tdID"><hr id="hrcol"></td>
		</tr>
		<tr>
			<td id="tdID" nowrap><message:message code="aboveLineFlag" /></td>
			<td id="tdID">
					<select class='chosen-select'  name="aboveLineFlag" id="lstAboveLineFlag" style="width:308px;">
					<option value="-1"><message:message code="select" /></option>
					<% for (NumSubTabVb numSubTabVb : aboveLineFlagAC){
					if (legalVehiclesVb.getAboveLineFlag()== numSubTabVb.getNumSubTab()){%>
					<option Selected value = "<%=numSubTabVb.getNumSubTab()%>" >  <%=numSubTabVb.getDescription().trim()%></option>
					<%}else{%>
					<option value = "<%=numSubTabVb.getNumSubTab()%>" >  <%=numSubTabVb.getDescription().trim()%></option>
					<%}}%>
					</select>
			</td>
			<td id="tdID" nowrap><message:message code="belowLineFlag" /></td>
			<td id="tdID">
					<select class='chosen-select'  name="belowLineFlag" id="lstBelowLineFlag" style="width:308px;">
					<option value="-1"><message:message code="select" /></option>
					<% for (NumSubTabVb numSubTabVb : belowLineFlagAC){
					if (legalVehiclesVb.getBelowLineFlag()== numSubTabVb.getNumSubTab()){%>
					<option Selected value = "<%=numSubTabVb.getNumSubTab()%>" >  <%=numSubTabVb.getDescription().trim()%></option>
					<%}else{%>
					<option value = "<%=numSubTabVb.getNumSubTab()%>" >  <%=numSubTabVb.getDescription().trim()%></option>
					<%}}%>
					</select>
			</td>
		</tr>	
		<tr>
			<td id="tdID" nowrap><message:message code="consolidated" /></td>
			<td id="tdID">
				<select class='chosen-select' style="width:308px;" id="lstConsolidated" name="consolidated">
				<option value="-1"><message:message code="select" /></option>
				<option <% if("Y".equalsIgnoreCase(legalVehiclesVb.getConsolidated())){%> selected<% }%> value="Y">Yes</option>
	         	<option <% if("N".equalsIgnoreCase(legalVehiclesVb.getConsolidated())){ %> selected <% }%> value="N">No</option>
				</select>
			</td>
			<td id="tdID" nowrap><message:message code="lowerTierFlag" /></td>
			<td id="tdID">
					<select class='chosen-select'  name="lowerTierFlag" id="lstLowerTierFlag" style="width:308px;">
					<option value="-1"><message:message code="select" /></option>
					<% for (NumSubTabVb numSubTabVb : lowerTierFlagAC){
					if (legalVehiclesVb.getLowerTierFlag()== numSubTabVb.getNumSubTab()){%>
					<option Selected value = "<%=numSubTabVb.getNumSubTab()%>" >  <%=numSubTabVb.getDescription().trim()%></option>
					<%}else{%>
					<option value = "<%=numSubTabVb.getNumSubTab()%>" >  <%=numSubTabVb.getDescription().trim()%></option>
					<%}}%>
					</select>
			</td>
		</tr>
		<tr>
			<td colspan="6" id="tdID"><hr id="hrcol"></td>
		</tr>
		<tr>
			<td id="tdID" nowrap><message:message code="lvAttribute1" /></td>
			<td id="tdID">
				<select class='chosen-select'  name="lvAttribute1" id="lstLvAttribute1" style="width:308px;">
				<option value="-1"><message:message code="select" /></option>
				<% for (AlphaSubTabVb alphaSubTabVb : lvAttributeAC1){
					if (legalVehiclesVb.getLvAttribute1().equalsIgnoreCase(alphaSubTabVb.getAlphaSubTab())){%>
						<option Selected value = "<%=alphaSubTabVb.getAlphaSubTab()%>" >  <%=alphaSubTabVb.getDescription().trim()%></option>
					<%}else{%>
						<option value = "<%=alphaSubTabVb.getAlphaSubTab()%>" >  <%=alphaSubTabVb.getDescription().trim()%></option>
					<%}}%>
				</select>
			</td>
			<td id="tdID" nowrap><message:message code="lvAttribute2" /></td>
			<td id="tdID">
				<select class='chosen-select'  name="lvAttribute2" id="lstLvAttribute2" style="width:308px;">
				<option value="-1"><message:message code="select" /></option>
				<% for (AlphaSubTabVb alphaSubTabVb : lvAttributeAC2){
					if (legalVehiclesVb.getLvAttribute2().equalsIgnoreCase(alphaSubTabVb.getAlphaSubTab())){%>
						<option Selected value = "<%=alphaSubTabVb.getAlphaSubTab()%>" >  <%=alphaSubTabVb.getDescription().trim()%></option>
					<%}else{%>
						<option value = "<%=alphaSubTabVb.getAlphaSubTab()%>" >  <%=alphaSubTabVb.getDescription().trim()%></option>
					<%}}%>
				</select>
			</td>
			</tr>
			<tr>
			<td id="tdID" nowrap><message:message code="lvAttribute3" /></td>
			<td id="tdID">
			 
				<select class='chosen-select'  name="lvAttribute3" id="lstLvAttribute3" style="width:308px;">
				<option value="-1"><message:message code="select" /></option>
				<% for (AlphaSubTabVb alphaSubTabVb : lvAttributeAC3){
					if (legalVehiclesVb.getLvAttribute3().equalsIgnoreCase(alphaSubTabVb.getAlphaSubTab())){%>
						<option Selected value = "<%=alphaSubTabVb.getAlphaSubTab()%>" >  <%=alphaSubTabVb.getDescription().trim()%></option>
					<%}else{%>
						<option value = "<%=alphaSubTabVb.getAlphaSubTab()%>" >  <%=alphaSubTabVb.getDescription().trim()%></option>
					<%}}%>
				</select>
			</td>
		</tr>
	</table>
	   <table class="display" id="gridtableID">
            <thead>
                <tr>
            
				<th class="ui-state-default" nowrap><input class=checkbox type="checkbox" name="chkAll" id="chkAll" onClick="javascript:fnCheckAll('chkAll')"/></th>
				<th style="width: 10%" class="ui-state-default" nowrap><message:message code="offsetType"/>&nbsp;<font color="#FF0000">*</font></th>
		        <th style="width: 4%" class="ui-state-default" nowrap><message:message code="country" /></th>
		        <th style="width: 4%" class="ui-state-default" nowrap><message:message code="leBook" /></th>
		        <th style="width: 10%" class="ui-state-default" nowrap><message:message code="ContractId" /></th>
		        <th style="width: 10%" class="ui-state-default" nowrap><message:message code="customerId" /></th>
		        <th style="width: 8%" class="ui-state-default" nowrap><message:message code="bsGL" /></th>
		        <th style="width: 8%" class="ui-state-default" nowrap><message:message code="plGL" /></th>
		        <th style="width: 8%" class="ui-state-default" nowrap><message:message code="visionOUC" /></th>
		        <th style="width: 10%" class="ui-state-default" nowrap><message:message code="recordType" /></th>
		        <th style="width: 6%" class="ui-state-default" nowrap><message:message code="status" /></th>  
		        <th style="width: 10%" class="ui-state-default" nowrap><message:message code="recordIndicator" /></th>
		        <th style="width: 4%" class="ui-state-default" nowrap><message:message code="maker" /></th>
		        <th style="width: 19%" class="ui-state-default" nowrap><message:message code="verifier" /></th>
		        <th style="width: 19%" class="ui-state-default" nowrap><message:message code="review" /></th>
                </tr>
            </thead>
			<tbody></tbody>
		</table>
<script>
<%if (actionType.equalsIgnoreCase("Clear") == false && lvOffsetsAC.size() > 0 ){%>
	document.frmLegalVehicles.htxtoffset.value = <%=lvOffsetsAC.size()%>
	<%int intidx = 0;
	for(LvOffsetsVb lvOffsetVb : lvOffsetsAC){
		if(intidx >0){ %> 
			<%-- changeAddImage('<%=intidx-1%>'); --%> 
		<%}%>
		<%if(lvOffsetVb.getRecordIndicator() == 1){
			if("S".equalsIgnoreCase(strSeverity) && !"QueryResults".equalsIgnoreCase(actionType)){%>
				addControls(<%=intidx%>,false,false);
			<%}else{%>
				addControls(<%=intidx%>,true,true);
			<%}%>
		<%}else{%>
			addControls(<%=intidx%>,false,true);
		<%}
			if (lvOffsetVb.isChecked()){ %>
        	document.getElementById("chk" + <%=intidx%>).checked = true;
         <%}%>
			document.getElementById("lstOffsetType"+<%=intidx%>).value = "<%=lvOffsetVb.getOffsetType() %>";			
			document.getElementById("txtCountry"+<%=intidx%>).value = "<%=lvOffsetVb.getCountry()%>";
			document.getElementById("txtLeBook"+<%=intidx%>).value = "<%=lvOffsetVb.getLeBook()%>";
			document.getElementById("txtContractId"+<%=intidx%>).value = "<%=lvOffsetVb.getContractId()%>";
			document.getElementById("txtCustomerId"+<%=intidx%>).value = "<%=lvOffsetVb.getCustomerId()%>";
			document.getElementById("txtBsGl"+<%=intidx%>).value = "<%=lvOffsetVb.getBsGl()%>";
			document.getElementById("txtPlGl"+<%=intidx%>).value = "<%=lvOffsetVb.getPlGl()%>";
			document.getElementById("txtVisionOuc"+<%=intidx%>).value = "<%=lvOffsetVb.getVisionOuc()%>";
			document.getElementById("lstRecordType"+<%=intidx%>).value = "<%=lvOffsetVb.getRecordType()%>";
			document.getElementById("lstLvOffsetStatus"+<%=intidx%>).value = "<%=lvOffsetVb.getLvOffsetStatus()%>";
			document.getElementById("htxtdatabasestatus"+<%=intidx%>).value = "<%=lvOffsetVb.getLvOffsetStatus()%>";
			document.getElementById("htxtnewflag" + <%=intidx%>).value="<%=lvOffsetVb.isNewRecord()%>";
            document.getElementById("lstRecordIndicator" + <%=intidx%>).value = "<%=lvOffsetVb.getRecordIndicator()%>";
     		document.getElementById("htxtdatabaserecodindicator" + <%=intidx%>).value="<%=lvOffsetVb.getRecordIndicator()%>";
     		document.getElementById("htxtDateLastModified"+<%=intidx%>).value = "<%=lvOffsetVb.getDateLastModified()%>";
     		document.getElementById("txtMaker" + <%=intidx%>).innerHTML = "<%=lvOffsetVb.getMaker()!=0?""+lvOffsetVb.getMaker():""%>";
     		document.getElementById("txtVerifier" + <%=intidx%>).innerHTML = "<%=lvOffsetVb.getVerifier()!=0?""+lvOffsetVb.getVerifier():""%>";
     		document.getElementById("htxtDateCreated"+<%=intidx%>).value = "<%=lvOffsetVb.getDateCreation()%>";
			document.getElementById("htxtMaker" + <%=intidx%>).value =  "<%=lvOffsetVb.getMaker()!=0?""+lvOffsetVb.getMaker():""%>";
			document.getElementById("htxtVerifier" + <%=intidx%>).value = "<%=lvOffsetVb.getVerifier()!=0?""+lvOffsetVb.getVerifier():""%>";		
	<%intidx++;
	}
	if(intRecCount < 8){
		for(intRecCount=intRecCount+1;intRecCount<9;intRecCount++){
		%>
		$('#gridtableID > tbody').append('<tr id="<%=intRecCount-1%>" <%if(intRecCount%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>><td align="center">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td></tr>');
	<%}}
}else {%>
	createControls(8, addProfile);
<%}%>
fnUpdateRestrication();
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
</div>
<%if (actionType.equals("Clear") != true && (strSeverity == "S" || strSeverity == "")) {%>
		<div id="divMakerVerifier1">
 		<div id="divMakerVerifierInner">
	  		<table border="0"  cellpadding="0" cellspacing="0"  id="makerTable1" width="98%">
					<tr style="background-color: #C9D8EB;">
						<td nowrap width="43.3%" style="padding-left:10px;padding-top:3px;padding-bottom:3px;">
							<b><message:message code="maker"/>&nbsp;&nbsp;&nbsp;:&nbsp;&nbsp;</b>
							<% if (legalVehiclesVb.getMaker() != 0){%> <%=legalVehiclesVb.getMaker()%> 
							<input type="hidden" name="htxtmainverifier" value="<%=legalVehiclesVb.getMaker()%>"/><%}%>					
						</td>
						<td nowrap width="33.3%" style="padding-top:3px;padding-bottom:3px;">
							<b><message:message code="name"/>&nbsp;:&nbsp;&nbsp;</b>
							<% if (legalVehiclesVb.getMaker() != 0){%> <%=legalVehiclesVb.getMakerName()%> <%}%>
							<input type="hidden" name="makerName" value="<%=legalVehiclesVb.getMakerName()%>"/>
						</td>
						<td nowrap style="float: right;padding-top:3px;padding-bottom:3px; padding-right: 10px;">
							<div style="width:190px;text-align: left;">
								<b><message:message code="dateCreated"/>&nbsp;&nbsp;:&nbsp;&nbsp;</b>
								<%=legalVehiclesVb.getDateCreation()%>
								<input type="hidden" name="dateCreation" value="<%=legalVehiclesVb.getDateCreation()%>"/>
							</div>
						</td>
					</tr>
			</table>
			<table border="0"  cellpadding="0" cellspacing="0"  id="makerTable1" width="98%">
					<tr style="background-color: #C9D8EB;">
					<td nowrap width="43.3%" style="padding-left:10px;padding-top:3px;padding-bottom:3px;">
						<b><message:message code="verifier" />&nbsp;:&nbsp;&nbsp;</b>
						<%if (legalVehiclesVb.getVerifier() != 0){%> <%=legalVehiclesVb.getVerifier()%> 
						<input type="hidden" name="htxtmainverifier" value="<%=legalVehiclesVb.getVerifier()%>"/><%}%>					
					</td>
					<td nowrap width="33.3%" style="padding-top:3px;padding-bottom:3px;">
						<b><message:message code="name" />&nbsp;:&nbsp;&nbsp;</b>
						<% if (legalVehiclesVb.getVerifier() != 0){%> <%=legalVehiclesVb.getVerifierName()%> <%}%>
						<input type="hidden" name="verifierName" value="<%=legalVehiclesVb.getVerifierName()%>"/>
					</td>
					<td nowrap style="float: right;padding-top:3px;padding-bottom:3px; padding-right: 10px;">
						<div style="width:190px;text-align: left;">
							<b><message:message code="dateModified" />&nbsp;:&nbsp;&nbsp;</b>
							<%=legalVehiclesVb.getDateLastModified()%>
							<input type="hidden" name="dateLastModified" value="<%=legalVehiclesVb.getDateLastModified()%>"/>
						</div>
					</td>
					</tr>
			</table>
	</div>
	</div>
<%}%>
<% if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length() > 0){
	if("F".equalsIgnoreCase(strSeverity)){%>
		<script>
			actionType = '<%=legalVehiclesVb.getPreviousActionType()%>';
			showAlert("<message:message code='error' javaScriptEscape='true' />", "<%=strResult%>", 'error', '');
		</script>	
<%}else if("S".equalsIgnoreCase(strSeverity)){%>
		<script>
			document.frmLegalVehicles.txtMainPageTotalRows.value = 0;
			showAlert("<message:message code='success' javaScriptEscape='true' />", "<%=strResult%>", '', '');
			enableFormItems(true);
			document.getElementById("divMakerVerifier").style.display='none';
		</script>
<%}}
if(legalVehiclesVb.getTotalRows() >= 0 && "S".equalsIgnoreCase(strSeverity) && !"Clear".equalsIgnoreCase(actionType)){ %>
<script type="text/javascript">
	disableKeyFields(true);
</script>
<%}%>
<script type="text/javascript">
	document.getElementById('idPreviousActionType').value = actionType;
</script>
	<div id="lightcontentreview" class="white_overlaycontentreview">
		<div class="wowwindow-controlbar">
			<div onclick="lightclosereview();" title="<message:message code="clickToClose"/>" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
			<span class="wowwindow-title"><message:message code="legalVehicles" />&nbsp;&nbsp; <message:message code='review' /></span>
		</div>
		<div class="slidingDivreview" style="display: block;background-color:#000;height:500px;width:560px;">
		</div>
	</div>
	<div id="fadecontentreview" class="black_overlaycontentreview"></div>
<div id="lightcontent" class="white_overlaycontent">
	<div class="wowwindow-controlbar">
		<div onclick="lightclose();" title="<message:message code="clickToClose"/>" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
		<div id="show_hide" title="<message:message code="clickToMinimize"/>" style="margin-top:5px;cursor:pointer;" class="x-tool x-tool-toggle "></div>
		<span class="wowwindow-title"><message:message code="legalVehicles" />&nbsp;&nbsp; <message:message code="query" /></span>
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