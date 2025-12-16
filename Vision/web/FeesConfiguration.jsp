<%@page import="com.vision.util.CommonUtils"%>
<%@page import="com.vision.vb.FeesConfigurationDetVb"%>
<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@include file="taglib_includes.jsp" %>
<%@include file="MagnifierFunction.jsp"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
 <%@page import="com.vision.util.Constants"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.wb.MenuWb"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.vb.FeesConfigurationVb"%>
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
  	ArrayList<FeesConfigurationDetVb> feesConfigurationDetList  = null;
  	String strMakerName       = "";
	String strVerifierName    = "";
	NumSubTabVb vObjNumTab   = null;
	FeesConfigurationVb feesConfigurationVb = null;
	ExceptionCode exceptionCode = null;
	AlphaSubTabVb vObjAlphaTab = null;
	ArrayList<AlphaSubTabVb> feesTypeAC = new ArrayList();
	ArrayList statusAC = null;
	ArrayList recordIAC = null;
	ArrayList arrListInterestBasis = null;
	int queryPopupLength = -1;
	if(session.getAttribute("QueryPopupResult")!=null){
		String listResult =(String) session.getAttribute("QueryPopupResult");
		queryPopupLength = Integer.parseInt(listResult);
	}	
	if(httpses.getAttribute("pageLoadValues") != null){
		List list = (ArrayList)httpses.getAttribute("pageLoadValues");	
		if (list != null && list.size()>0){
			statusAC = (ArrayList) list.get(0);
			recordIAC = (ArrayList) list.get(1);
			feesTypeAC = (ArrayList) list.get(2);
			arrListInterestBasis = (ArrayList) list.get(3);
		}
	}
	if("Clear".equalsIgnoreCase(actionType)){
		feesConfigurationDetList = new ArrayList();
		feesConfigurationVb = new FeesConfigurationVb();
		FeesConfigurationDetVb feesConfigurationDetVb = new FeesConfigurationDetVb();
		feesConfigurationDetList.add(feesConfigurationDetVb);
	}
	if(request.getAttribute("QueryResults") != null){
		List queryList = (ArrayList)request.getAttribute("QueryResults");
		actionType = (String)queryList.get(0);
		exceptionCode = (ExceptionCode)queryList.get(1);
		feesConfigurationVb = (FeesConfigurationVb)exceptionCode.getOtherInfo();
		if(exceptionCode.getErrorCode() == 1){
			strSeverity = "S";
			feesConfigurationDetList = (ArrayList)exceptionCode.getResponse(); 
		}else{
			strSeverity = "F";
			strResult = exceptionCode.getErrorMsg(); 
		}
		if(feesConfigurationDetList != null){
			intRecCount = feesConfigurationDetList.size();
		}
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
		feesConfigurationVb = (FeesConfigurationVb)exceptionCode.getOtherInfo();
		actionType = exceptionCode.getActionType();
		feesConfigurationDetList = (ArrayList)exceptionCode.getResponse();
		if(feesConfigurationDetList != null){
		intRecCount = feesConfigurationDetList.size();}
	}
	String strLastMove     = "";
	int intDisplaySize     = Constants.PAGE_DISPLAY_SIZE;
	int intPreviousCount   = 0;
	int intNextCount       = 0;
	long totalRows = feesConfigurationVb.getTotalRows();
	int index = (feesConfigurationVb.getInternalStatus()==0 ? 1: feesConfigurationVb.getInternalStatus());
	ResourceBundle rsb = CommonUtils.getResourceManger();
 	String displayMessage = (((index-1) * pageSize) +1)+"    "+ CommonUtils.getErrorMsg("to ",rsb) +"    "+ ((index * pageSize) > feesConfigurationVb.getTotalRows() ? feesConfigurationVb.getTotalRows() : (index * pageSize)) +"    "+ CommonUtils.getErrorMsg("of ",rsb) +"    "+ feesConfigurationVb.getTotalRows();
%>

<script type="text/javascript" src="js/jquery.dataTables.js"></script>
<script>
var dbCalType = '<%=feesConfigurationVb.getCalculationType()%>';
var dbStatus = '<%=feesConfigurationVb.getDbStatus()%>';
screenVerificationReqd = '<%=feesConfigurationVb.isVerificationRequired()%>';
actionType = '<%=actionType%>';
isSpecialScreen = true;
mainMaker = "<%=feesConfigurationVb.getMaker()%>";
<%if(feesConfigurationDetList != null){%>
dynamicRowsSize = '<%=feesConfigurationDetList.size()%>';
<%if(feesConfigurationDetList.size() == 0){%>
	dynamicRowsSize = 1;
<%}%>
var intInitIndex = <%if(feesConfigurationDetList.size()<=0){%>0<%}else{%><%=feesConfigurationDetList.size() > intDisplaySize ? intDisplaySize : feesConfigurationDetList.size()-1 %><%}%>;
<%}else{%>
	var intInitIndex=0;
	<%if(feesConfigurationDetList == null){%>
		dynamicRowsSize = 1;
	<%}%>
<%}%>
window.history.forward(-1);
function disableKeyFields(booleanValue){
	document.frmFeesConfiguration.txtCountry.disabled = booleanValue;
	document.frmFeesConfiguration.txtLeBook.disabled = booleanValue;
	document.frmFeesConfiguration.txtChargeID.disabled = booleanValue;
	document.frmFeesConfiguration.txtBusinessLineId.disabled = booleanValue;
	document.frmFeesConfiguration.lstRecordIndicator.disabled = booleanValue;
	if(booleanValue == true){
		$("#imgCountry").removeAttr('onclick');
		$("#imgCountry").css('cursor','default');
		$("#imgLeBook").removeAttr('onclick');
		$("#imgLeBook").css('cursor','default');
		$("#imgBusinessLine").removeAttr('onclick');
		$("#imgBusinessLine").css('cursor','default');		
	}
	if(booleanValue == false){
		$("#imgCountry").css('cursor','pointer');
		$("#imgCountry").attr( "onclick", "fnCountryLeBook('txtCountry', 'txtLeBook', '', '<message:message code='countryLEBook' />')");
		$("#imgLeBook").css('cursor','pointer');
		$("#imgLeBook").attr( "onclick", "fnCountryLeBook('txtCountry', 'txtLeBook', '', '<message:message code='countryLEBook' />')");
		$("#imgBusinessLine").css('cursor','pointer');
		$("#imgBusinessLine").attr( "onclick", "fnIncomeLineId('txtBusinessLineId', 'txtBusinessLineIdDesc', '<message:message code='businessLine' />')");
	}	
	$('#lstRecordIndicator').trigger("liszt:updated");
	if(stringHasValue(document.getElementById('txtCalculationType').value) && (document.getElementById("txtCalculationType").value == "S" || document.getElementById("txtCalculationType").value == "R") ){
		for( i=0;i <= intInitIndex; i++){
		if(stringHasValue($('#txtBandSequence'+i).val())){
			document.getElementById("txtBandSequence"+i).disabled = booleanValue;
			document.getElementById("lstRecordIndicator"+i).disabled = booleanValue;
			$('#lstRecordIndicator'+i).trigger("liszt:updated");
		}
		}
	}
}
function fnSubmitPP(){
	var output=document.getElementById('lightcontent').innerHTML;
	sessionStorage.setItem("popup",output);
	disableKeyFields(false);
	enableFormItems(false);
	document.frmFeesConfiguration.txtMainPageTotalRows.value = 0;
	document.frmFeesConfiguration.txtMainPageInternalStatus.value = 0;
	fnSubmitForm("queryFeesConfiguration.html","frmFeesConfiguration");
}
function fnCopy(){
	document.getElementById('idPreviousActionType').value = 'Copy';
	setDynaProfile(dynamicRowsSize, 'Copy',screenVerificationReqd,currentMaker, pAdd, pModify, pDelete, pInquiry, pVerification);
	disableKeyFields(false);
	if(document.getElementById("divMakerVerifier1")){
		document.getElementById("divMakerVerifier1").style.display='none';
	}
	if(stringHasValue(document.getElementById('txtCalculationType').value) && (document.getElementById("txtCalculationType").value == "S" || document.getElementById("txtCalculationType").value == "R")){
		$("#divMakerVerifier > table").css('display','none');
 		$("#divMakerVerifier > hr").css('display','none');
	}
}
var ajx_req1;
function fnQuery(){
	$('#txtChargeID').val($('#txtChargeID').val().toUpperCase());
	$('#txtBusinessLineId').val($('#txtBusinessLineId').val().toUpperCase());
	document.getElementById('lightcontentreview').style.display='none';
	document.getElementById('fadecontentreview').style.display='none';
	<%if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length()>0){%>
		sessionStorage.removeItem("popup");
		disableKeyFields(false);
		enableFormItems(false);
		fnSubmitForm("queryFeesConfiguration.html","frmFeesConfiguration");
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
		queryString = $("#frmFeesConfiguration").serialize();
	    if(ajx_req1){
		  	ajx_req1.abort();
	   	}
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'queryPopupFeesConfiguration.html?'+queryString,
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
function fnReview(){
	var queryString='';
	queryString=queryString+'country='+document.getElementById('txtCountry').value;
	queryString=queryString+'&leBook='+document.getElementById('txtLeBook').value;
	queryString=queryString+'&chargeID='+document.getElementById('txtChargeID').value;
	queryString=queryString+'&businessLineId='+document.getElementById('txtBusinessLineId').value;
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
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'reviewFeesConfiguration.html?'+queryString,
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
	var queryString='';
	queryString=queryString+'country='+document.getElementById('txtCountry').value;
	queryString=queryString+'&leBook='+document.getElementById('txtLeBook').value;
	queryString=queryString+'&chargeID='+document.getElementById('txtChargeID').value;
	queryString=queryString+'&businessLineId='+document.getElementById('txtBusinessLineId').value;
	queryString=queryString+'&bandSequence='+document.getElementById('txtBandSequence'+intIndex).value;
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
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'reviewFeesConfigurationDetails.html?'+queryString,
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
	fnSubmitForm("clearFeesConfiguration.html","frmFeesConfiguration");
}
var array;
var array1;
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
	if(!stringHasValue(document.getElementById('txtChargeID').value)){
		showAlert("<message:message code='chargeId' javaScriptEscape='true' />", "<message:message code='alertChargeId' javaScriptEscape='true' />", "error", 'txtChargeID');		
		return false;
	}
	if(!stringHasValue(document.getElementById('txtShortDescription').value)){
		showAlert("<message:message code='shortDesc' javaScriptEscape='true' />", "<message:message code='alertShortDescription' javaScriptEscape='true' />", "error", 'txtShortDescription');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtChargeDescription').value)){
		showAlert("<message:message code='description' javaScriptEscape='true' />", "<message:message code='alertDescription' javaScriptEscape='true' />", "error", 'txtChargeDescription');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtBusinessLineId').value)){
		showAlert("<message:message code='businessLine' javaScriptEscape='true' />", "<message:message code='alertbl' javaScriptEscape='true' />", "error", 'txtBusinessLineId');
		return false;
	}
	if(document.getElementById('lstFeesType').value =='-1'){
		showAlert("<message:message code='feesType' javaScriptEscape='true' />", "<message:message code='alertFeesType' javaScriptEscape='true' />", 'error', 'lstFeesType');
		return false;
	}
	if(document.getElementById('lstInterestBasis').value =='-1'){
		showAlert("<message:message code='interestBasis' javaScriptEscape='true' />", "<message:message code='alertInterestBasis' javaScriptEscape='true' />", 'error', 'lstInterestBasis');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtFlatAmount').value)){
		document.getElementById('txtFlatAmount').value = "0";
	}
	if(!stringHasValue(document.getElementById('txtTax').value)){
		showAlert("<message:message code='tax' javaScriptEscape='true' />", "<message:message code='alertTax' javaScriptEscape='true' />", "error", 'txtTax');
		return false;
	}
	if(document.getElementById('lstFeesType').value == '-1'){
		showAlert("<message:message code='feesType' javaScriptEscape='true' />", "<message:message code='alertFeesType' javaScriptEscape='true' />", "error", 'lstFeesType');
		return false;
	}
	if(stringHasValue(document.getElementById('txtCalculationType').value) && document.getElementById("txtCalculationType").value == "F"){
		if(stringHasValue(document.getElementById('txtCalculationBasis').value) && document.getElementById("txtCalculationBasis").value == "U"){
			if(!stringHasValue(document.getElementById('txtUnitcharge').value)){
				showAlert("<message:message code='unitcharge' javaScriptEscape='true' />", "<message:message code='alertUnitCharge' javaScriptEscape='true' />", "error", 'txtUnitcharge');
				return false;
			}
		}else if(stringHasValue(document.getElementById('txtCalculationBasis').value) && document.getElementById("txtCalculationBasis").value == "P"){
			if(!stringHasValue(document.getElementById('txtPercentage').value)){
				showAlert("<message:message code='percentage' javaScriptEscape='true' />", "<message:message code='alertPercentage' javaScriptEscape='true' />", "error", 'txtPercentage');
				return false;
			}
		}
		if(!stringHasValue(document.getElementById('txtMinAmount').value) && stringHasValue(document.getElementById('txtMaxAmount').value)){
			showAlert("<message:message code='minAmount' javaScriptEscape='true' />", "<message:message code='alertMinAmount' javaScriptEscape='true' />", "error", 'txtMinAmount');
			return false;
		}
		if(stringHasValue(document.getElementById('txtMinAmount').value) && !stringHasValue(document.getElementById('txtMaxAmount').value)){
			showAlert("<message:message code='maxAmount' javaScriptEscape='true' />", "<message:message code='alertMaxAmount' javaScriptEscape='true' />", "error", 'txtMaxAmount');
			return false;
		}
	    var startAmt = replaceingComma(document.getElementById("txtMinAmount").value);
	    var endAmt   = replaceingComma(document.getElementById("txtMaxAmount").value);  
	    if (parseFloat(endAmt) < parseFloat(startAmt)){
	    	showAlert("<message:message code='minAmount' javaScriptEscape='true' />", "<message:message code='alertMaxAmountShouldNotBeLessThanMinAmount' javaScriptEscape='true' />", "error", 'txtMinAmount');
			return false;
	    }
		
	}
	if(document.getElementById('lstFeesConfigStatus').value == '-1'){
		document.getElementById('lstFeesConfigStatus').value = 0;
		$('#lstFeesConfigStatus').trigger("liszt:updated");
	}
	if(document.getElementById('lstFeesConfigStatus').value == '9'){
		document.getElementById('lstFeesConfigStatus').value = 0;
		$('#lstFeesConfigStatus').trigger("liszt:updated");
	}	
	if(stringHasValue(document.getElementById('txtCalculationType').value) && (document.getElementById("txtCalculationType").value == "S" || document.getElementById("txtCalculationType").value == "R")){
		var flag = false;
		array= new Array();
		array1= new Array();
		var intCount = document.frmFeesConfiguration.htxtoffset.value;
		for (intidx=0 ; intidx < intCount ; intidx++){
			if(document.getElementById("chk"+intidx).checked){
				flag = true;
				if(!fnDoValidate(intidx)){return false;};
				if(!fnValidateDynamicScreens(operation, pVerification,  currentMaker, 'lstFeesConfigDetStatus'+ intidx, "lstRecordIndicator"+ intidx, "htxtdatabasestatus"+ intidx, "txtMaker"+ intidx)){return false;};
			}
			array.push(document.getElementById("txtBandSequence" + intidx).value);
			array1.push(replaceingComma(document.getElementById("txtToAmount" + intidx).value));
		}
		for(var i=0;i<array.length;i++){
			for(var j=i+1;j<array.length;j++){
				if(array[i]==array[j]){
					$.msgBox({
					    title:"<message:message code='sequence' javaScriptEscape='true' />",
					    content:"<message:message code='alertSequencevalueenteredisalreadypresent' javaScriptEscape='true' />",
					    type:"error"
					});		
					return false;
				}
			}
		}
		if(document.getElementById("txtCalculationType").value =="R"){
			for(var i=0;i<array1.length;i++){
				for(var j=i+1;j<array1.length;j++){
					//alert("array1[i]  : "+array1[i]+" array1[j] : "+array1[j]);
					if(parseInt(replaceingComma(array1[i])) >= parseInt(replaceingComma(array1[j]))){
						showAlert("<message:message code='to1' javaScriptEscape='true' /> "+"<message:message code='range' javaScriptEscape='true' />", "<message:message code='alertRangeAleadyExits' javaScriptEscape='true' />", "error", '');					
						return false;
					}
				}
			}
		}
		//if((operation == 'Add' || operation == 'Modify') && flag == false){
		if((operation == 'Add' || !stringHasValue(document.getElementById("txtBandSequence0").value)) && flag == false){
			$.msgBox({
				title:"<message:message code='error' javaScriptEscape='true' />",
			    content:"<message:message code='alertatleastonerow' javaScriptEscape='true' />",
			    type:"error"
			});
			return false;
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
			    content:"<message:message code='alertDoyouwantto' javaScriptEscape='true' /> "+content+"<message:message code='alertConfirmFeesConfigDetails' javaScriptEscape='true' />"+"\n"+"<message:message code='alertClickYesProceed' javaScriptEscape='true' />",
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
			    content:"<message:message code='alertDoyouwantto' javaScriptEscape='true' /> "+"<message:message code='delete' javaScriptEscape='true' /> "+"<message:message code='alertConfirmFeesConfigDetails' javaScriptEscape='true' />"+"\n"+"<message:message code='alertClickYesProceed' javaScriptEscape='true' />",
			    type: "confirm",
			    buttons: [{ value: "<message:message code='yes' javaScriptEscape='true' />" }, { value: "<message:message code='no' javaScriptEscape='true' />" }],
			    success: function (result) {
			        if (result == "<message:message code='yes' javaScriptEscape='true' />") {
			        	disableFromColumn(false);
			    		fnSubmitForm("deleteFeesConfiguration.html","frmFeesConfiguration");
			        }
			    }
			});
			return;
		}
	}
	return true;
}
function fnConfirmRejAppr(operation){
	if(operation == 'Reject'){
		disableFromColumn(false);
		fnSubmitForm("rejectFeesConfiguration.html","frmFeesConfiguration");
	}else{
		disableFromColumn(false);
		fnSubmitForm("approveFeesConfiguration.html","frmFeesConfiguration");
	}	
}
function fnDoValidate(intidx){
    if(!stringHasValue(document.getElementById('txtBandSequence'+ intidx).value)){
		showAlert("<message:message code='slabSequence' javaScriptEscape='true' />", "<message:message code='alertSlabSequence' javaScriptEscape='true' />", "error", 'txtBandSequence'+ intidx);	
		return false;
    }
    if(document.getElementById("txtCalculationType").value !="R"){
	    if(!stringHasValue(document.getElementById('txtFromAmount'+ intidx).value)){
			showAlert("<message:message code='fromAmount' javaScriptEscape='true' />", "<message:message code='alertFromAmount' javaScriptEscape='true' />", "error", 'txtFromAmount'+ intidx);		
			return false;
	    }
    }
    if(document.getElementById("txtCalculationType").value =="R"){
	    if(!stringHasValue(document.getElementById('txtToAmount'+ intidx).value)){
			showAlert("<message:message code='to1' javaScriptEscape='true' /> "+"<message:message code='range' javaScriptEscape='true' />", "<message:message code='alertToRange' javaScriptEscape='true' />", "error", 'txtToAmount'+ intidx);		
			return false;
	    }
    }else{
    	if(!stringHasValue(document.getElementById('txtToAmount'+ intidx).value)){
			showAlert("<message:message code='toAmount' javaScriptEscape='true' />", "<message:message code='alertToAmount' javaScriptEscape='true' />", "error", 'txtToAmount'+ intidx);		
			return false;
	    }
    }
    if(document.getElementById("txtCalculationType").value !="R"){
	    if(parseInt(replaceingComma(document.getElementById('txtFromAmount'+ intidx).value)) >= parseInt(replaceingComma(document.getElementById('txtToAmount'+ intidx).value))){
	    	showAlert("<message:message code='toAmount' javaScriptEscape='true' />", "<message:message code='alertToAmountShouldNotBeLessThanFrinAmount' javaScriptEscape='true' />", "error", 'txtToAmount'+ intidx);		
			return false;
	    }
	    if(document.getElementById('txtToAmount'+ (intidx-1)) !=null && (parseInt(replaceingComma(document.getElementById('txtFromAmount'+ intidx).value)) <= parseInt(replaceingComma(document.getElementById('txtToAmount'+ (intidx-1)).value)))){
	    	showAlert("<message:message code='toAmount' javaScriptEscape='true' />", "<message:message code='alertFromAmountShouldNotLessThenPrviousToAmount' javaScriptEscape='true' />", "error", 'txtFromAmount'+ intidx);		
			return false;
	    }	    
    }
	if(stringHasValue(document.getElementById('txtCalculationBasis').value) && document.getElementById("txtCalculationBasis").value == "U"){
		if(!stringHasValue(document.getElementById('txtUnitcharge'+ intidx).value)){
			showAlert("<message:message code='unitcharge' javaScriptEscape='true' />", "<message:message code='alertUnitCharge' javaScriptEscape='true' />", "error", 'txtUnitcharge'+ intidx);
			return false;
		}
	}else if(stringHasValue(document.getElementById('txtCalculationBasis').value) && document.getElementById("txtCalculationBasis").value == "P"){
		if(!stringHasValue(document.getElementById('txtPercentage'+ intidx).value)){
			showAlert("<message:message code='percentage' javaScriptEscape='true' />", "<message:message code='alertPercentage' javaScriptEscape='true' />", "error", 'txtPercentage'+ intidx);
			return false;
		}
	}
	if(!stringHasValue(document.getElementById('txtMinAmt'+ intidx).value) && stringHasValue(document.getElementById('txtMaxAmt'+ intidx).value)){
		showAlert("<message:message code='minAmount' javaScriptEscape='true' />", "<message:message code='alertMinAmount' javaScriptEscape='true' />", "error", 'txtMinAmt'+ intidx);
		return false;
	}
	if(stringHasValue(document.getElementById('txtMinAmt'+ intidx).value) && !stringHasValue(document.getElementById('txtMaxAmt'+ intidx).value)){
		showAlert("<message:message code='maxAmount' javaScriptEscape='true' />", "<message:message code='alertMaxAmount' javaScriptEscape='true' />", "error", 'txtMaxAmt'+ intidx);
		return false;
	}
    var startAmt = replaceingComma(document.getElementById("txtMinAmt"+ intidx).value);
    var endAmt   = replaceingComma(document.getElementById("txtMaxAmt"+ intidx).value);  
    if (parseFloat(endAmt) < parseFloat(startAmt)){
    	showAlert("<message:message code='minAmount' javaScriptEscape='true' />", "<message:message code='alertMaxAmountShouldNotBeLessThanMinAmount' javaScriptEscape='true' />", "error", 'txtMinAmount');
		return false;
    }
    if (document.getElementById('lstFeesConfigDetStatus'+ intidx).value == -1){
    	document.getElementById('lstFeesConfigDetStatus'+ intidx).value = 0;
    	$('#lstFeesConfigDetStatus'+ intidx).trigger("liszt:updated");
    }
	return true;
}
function fnAdd(){
	if(fnValidate('Add')){
		disableFromColumn(false);
		fnSubmitForm("addFeesConfiguration.html","frmFeesConfiguration");
	}
}
function fnModify(){
	if(fnValidate('Modify')){
		if(dbStatus == 9 && document.getElementById('lstFeesConfigStatus').value == 9){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertCannotmodifyadeletedrecord' javaScriptEscape='true' />", 'error', 'lstFeesConfigStatus');			
			return false;
		}
		if(document.getElementById('lstRecordIndicator').value == 3){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertDeletePendingrecordscannotbemodified' javaScriptEscape='true' />", 'error', 'lstFeesConfigStatus');			
			return false;
		}
		if(document.getElementById('lstFeesConfigStatus').value == 9){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertDeleteStatuscannotbesetthroughModifyoption' javaScriptEscape='true' />", 'error', 'lstFeesConfigStatus');
			return false;
		}
		if ((!(dbStatus == 0)) && (!(document.getElementById('lstFeesConfigStatus').value == 0))){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertModifyallowedonlyforActiveRecord' javaScriptEscape='true' />", 'error', 'lstFeesConfigStatus');			
			return false;
		}
		if(document.getElementById('lstRecordIndicator').value == 2 && (document.getElementById('lstFeesConfigStatus').value == 1 
						|| document.getElementById('lstFeesConfigStatus').value == 9 || document.getElementById('lstFeesConfigStatus').value == 2)){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertOnlyactiverecordisallowedforAddPending' javaScriptEscape='true' />", 'error', 'lstFeesConfigStatus');			
			return false;
		}
		if(document.getElementById('lstRecordIndicator').value == 2 && document.getElementById('lstFeesConfigStatus').value !=0){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertOnlyactiverecordisallowedforAddPending' javaScriptEscape='true' />", 'error', 'lstFeesConfigStatus');			
			return false;
		}
		if(document.getElementById('lstRecordIndicator').value == -1 && document.getElementById('lstFeesConfigStatus').value != 0){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertAdditionofonlyactiverecordisallowed' javaScriptEscape='true' />", 'error', 'lstFeesConfigStatus');			
			return false;
		}
		disableFromColumn(false);
		fnSubmitForm("modifyFeesConfiguration.html","frmFeesConfiguration");
	}
}
function fnDelete(){
	if(fnValidate('Delete')){
		if (dbStatus == 9){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertRecordhasalreadybeendeleted' javaScriptEscape='true' />", 'error', '');
			return false;
		}
		disableFromColumn(false);
		fnSubmitForm("deleteFeesConfiguration.html","frmFeesConfiguration");
	}
}
function fnReject(){
	if(fnValidate('Reject')){
		disableFromColumn(false);
		fnSubmitForm("rejectFeesConfiguration.html","frmFeesConfiguration");
	}
}
function fnApprove(){
	if(fnValidate('Approve')){
		disableFromColumn(false);
		fnSubmitForm("approveFeesConfiguration.html","frmFeesConfiguration");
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
			$('#gridtableID > tbody').append('<tr id="'+intIndex+'" class="'+cls+'"><td align="center">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="center">&nbsp;</td><td class="thUnit" align="center">&nbsp;</td><td class="thPercentage"  align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td></tr>');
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
    td5.className = 'thUnit';
    td6.className = 'thPercentage';
    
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
    td1.innerHTML="<input class=checkbox type=checkbox name='chk" + intIndex + "' id='chk" + intIndex + "' >";     

    td2.innerHTML="<input class=' x-form-text x-form-field' type='text' name='txtBandSequence"+ intIndex + "' id='txtBandSequence"+ intIndex + "' value='' style='text-align:right;width:96%' size=2 maxlength=3 onkeypress='return blockNonNumbers(this, event, false, false);' onBlur='fnOnlyInt(event, this);fnChangedRecord("+ intIndex +");' >";

    td3.innerHTML="<input class=' x-form-text x-form-field' type='text' name='txtFromAmount"+ intIndex + "' id='txtFromAmount"+ intIndex + "' value='' style='text-align:right;width:96%' size=30 maxlength=18 onKeyPress='return blockNonNumbers(this, event, false, false)' onBlur='blockNonNumbers(this, event, false, false);fnChangedRecord("+ intIndex +");' onKeyUp='return blockNonNumbers(this, event, false, false)'>";

    td4.innerHTML="<input class=' x-form-text x-form-field' type='text' name='txtToAmount"+ intIndex + "' id='txtToAmount"+ intIndex + "' value='' style='text-align:right;width:96%' size=30 maxlength=18 onKeyPress='return blockNonNumbers(this, event, false, false)' onBlur='blockNonNumbers(this, event, false, false);fnChangedRecord("+ intIndex +");fnChangeAmount("+ intIndex +");' onKeyUp='return blockNonNumbers(this, event, false, false)'>";

    td5.innerHTML = "<input class=' x-form-text x-form-field' type='text' name='txtUnitcharge"+ intIndex + "' id='txtUnitcharge"+ intIndex + "' value='' style='text-align:right;width:96%' size=30 maxlength=24 onKeyPress='return blockNonNumbers(this, event, true, true);' onBlur='extractNumber(this,18,5,true);fnAddComma(this, 5);fnChangedRecord("+ intIndex +");' onKeyUp='extractNumber(this,18,5,true);'>"; 

    td6.innerHTML = "<input class=' x-form-text x-form-field' type='text' name='txtPercentage"+ intIndex + "' id='txtPercentage"+ intIndex + "' value='' style='text-align:right;width:96%' size=30 maxlength=6 onKeyPress='return blockNonNumbers(this, event, true, true);' onBlur='extractNumber(this,3,2,true);fnAddComma(this, 2);fnChangedRecord("+ intIndex +");' onKeyUp='extractNumber(this,3,2,true);'></div>"; 

    td7.innerHTML="<input class=' x-form-text x-form-field' type='text' name='txtMinAmt"+ intIndex + "' id='txtMinAmt"+ intIndex + "' value='' style='text-align:right;width:96%' size=30 maxlength=24 onKeyPress='return blockNonNumbers(this, event, true, true);' onBlur='extractNumber(this,18,5,true);fnAddComma(this, 5);fnChangedRecord("+ intIndex +");' onKeyUp='extractNumber(this,18,5,true);'>";

    td8.innerHTML="<input class=' x-form-text x-form-field' type='text' name='txtMaxAmt"+ intIndex + "' id='txtMaxAmt"+ intIndex + "' value='' style='text-align:right;width:96%' size=30 maxlength=24 onKeyPress='return blockNonNumbers(this, event, true, true);' onBlur='extractNumber(this,18,5,true);fnAddComma(this, 5);fnChangedRecord("+ intIndex +");' onKeyUp='extractNumber(this,18,5,true);'>";
    
    strInnerHtml = "<select class='chosen-select' style='width:100%' name='lstFeesConfigDetStatus"+ intIndex + "'  id='lstFeesConfigDetStatus"+ intIndex + "' onChange=\"fnChangedRecord('"+ intIndex +"',this);\" size=1>";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code='select'/></option>";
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
    strInnerHtml = strInnerHtml + " <input type = hidden name = 'txtSesToAmount" + intIndex + "' id = 'txtSesToAmount" + intIndex + "'> ";
    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtVerifier" + intIndex + "' id = 'htxtVerifier" + intIndex + "'> ";    
    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtDateCreated" + intIndex + "' id = 'htxtDateCreated" + intIndex + "'> ";
    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtDateLastModified" + intIndex + "' id = 'htxtDateLastModified" + intIndex + "'> ";
    td9.innerHTML= strInnerHtml;    
    
    strInnerHtml = "<select class='chosen-select'  style='width:100%' name='lstRecordIndicator"+ intIndex + "' id='lstRecordIndicator"+ intIndex + "' onChange=\"fnChangedRecord('"+ intIndex +"',this);\" size=1>";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code='select'/></option>";
    <% for (int intidx = 0; intidx < recordIAC.size(); intidx++){%>
    	<%NumSubTabVb frNumTab = (NumSubTabVb) recordIAC.get(intidx);%>
	    	strInnerHtml = strInnerHtml + "<option value = '<%=frNumTab.getNumSubTab()%>' ><%=frNumTab.getDescription()%></option>";
     <%}%>
    strInnerHtml = strInnerHtml + " </select>";
	td10.innerHTML= strInnerHtml;
	    //Maker
    td11.innerHTML= "<label type=text style='text-align:center;width: 75px;color:#000;' name='txtMaker" + intIndex + "' id='txtMaker" + intIndex + "'/>";
    //Verifier
    td12.innerHTML= "<label type=text style='text-align:center;width: 75px;color:#000;' name='txtVerifier" + intIndex + "' id='txtVerifier" + intIndex + "' />";
	if(enableA == true || enableA =="true"){
		td13.innerHTML=" <a  onClick='javascript:fnReviewView("+intIndex+");fnRevDrag();' style='cursor:hand;color:#4D6096;' href='#' name='Review"+intIndex+"'><message:message code='view' /></a>"; 
	}else{
    	td13.innerHTML= " <a  style='color: gray;'><message:message code='view' /></a>";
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
		}else{
			tableObj.getElementsByTagName('tbody')[0].appendChild(e1);
		}
	}
}
function fnMaxToAmount(){
	var maxAmount = 0;
	var intCount = document.frmFeesConfiguration.htxtoffset.value;
	for (var intidx=0 ; intidx < intCount ; intidx++){
		var toAmt = document.getElementById("txtToAmount"+intidx).value;
		if(parseInt(replaceingComma(toAmt)) > parseInt(replaceingComma(maxAmount))){
			maxAmount = toAmt; 
		}
	}
	return maxAmount;
}
function fnChangeAmount(indx){
	if(document.getElementById("txtCalculationType").value =="S"){
		var intCount = document.frmFeesConfiguration.htxtoffset.value;
		var toAmt = replaceingComma(document.getElementById("txtToAmount"+indx).value);
		var toSesAmt = replaceingComma(document.getElementById("txtSesToAmount"+indx).value);
		var maxAmount = fnMaxToAmount();
		//if(toAmt != toSesAmt){
			for (var intidx=indx+1 ; intidx < intCount ; intidx++){
				var toNextRowToValue = replaceingComma(document.getElementById('txtToAmount'+intidx).value);
				var toCrntRowToValue1 = replaceingComma(document.getElementById('txtToAmount'+(intidx-1)).value);
				if(parseInt(toNextRowToValue) <= parseInt(toAmt)){
					document.getElementById("txtFromAmount"+intidx).value = '';
					document.getElementById("txtToAmount"+intidx).value = '';
					document.getElementById("txtUnitcharge"+intidx).value = '';
					document.getElementById("txtPercentage"+intidx).value = '';
					document.getElementById("chk"+intidx).checked = true;
				}
/* 				if(maxAmount > parseInt(toValue)){
					document.getElementById("txtFromAmount"+intidx).value = '';
					document.getElementById("txtToAmount"+intidx).value = '';
					document.getElementById("txtUnitcharge"+intidx).value = '';
					document.getElementById("txtPercentage"+intidx).value = '';
					document.getElementById("chk"+intidx).checked = true;
				}else{
					alert("Else");
				} */
			}
			if(document.getElementById("txtFromAmount"+(indx+1)) != null){
				if(stringHasValue(toAmt)){
					document.getElementById("txtFromAmount"+(indx+1)).value =parseInt(toAmt)+1;
				}
			}
			disableFromColumn(true);
		//}
	}
}
function fnAmount(indx){
	if(document.getElementById("txtCalculationType").value =="S"){
		var fromValue = parseInt(replaceingComma(document.getElementById("txtToAmount"+(indx-1)).value));
		document.getElementById("txtFromAmount"+indx).value = fromValue+1;
		document.getElementById("chk"+indx).checked = true;
	}
	var bandSeq = parseInt(replaceingComma(document.getElementById("txtBandSequence"+(indx-1)).value));
	document.getElementById("txtBandSequence"+indx).value = bandSeq+1;
}
function fnExtraRecAdder(Obj){
    elename = '';
	var intidx = 0
	var check = 0;
	var intCount = document.frmFeesConfiguration.htxtoffset.value;
	for (intidx=intCount-1 ; intidx < intCount ; intidx++){
		check = 0;
		if(!fnDoValidate(intidx)){return false;};
	}
	intidx = intidx + 1;
	addControls(intidx-1,false,true);
	//if(document.getElementById("txtCalculationType").value =="S"){
		fnAmount(intidx-1);
	//}
	disableFromColumn(true);
	if(document.getElementById("txtCalculationBasis").value == "U"){
		$('#thUnit').show();
		$('.thUnit').show();
		$('#thPercentage').hide();
		$('.thPercentage').hide();
	}else{
		$('#thUnit').hide();
		$('.thUnit').hide();
		$('#thPercentage').show();
		$('.thPercentage').show();
	}	
	elename = "htxtrecordflag" + (intidx-1);
	document.frmFeesConfiguration.htxtoffset.value = intidx;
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
	fnSubmitForm("queryFeesConfiguration.html","frmFeesConfiguration");
}
function enableFormItems(booleanValue){
	var limit = document.frmFeesConfiguration.elements.length;
	for (i=0;i<limit;i++) {
		document.frmFeesConfiguration.elements[i].disabled = booleanValue;
	}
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
		"scrollCollapse": true,
		"bAutoWidth": false,
		"paging": false,
		"searching": false,
		"info": false,
		"ordering": false,
		"destroy": false,
		"sScrollX": "100%",
		"sScrollXInner": "130%",
        "columns": [
				{ width: "3%" },
				{ width: "10%" },
				{ width: "15%" },
				{ width: "13%" },
				{ width: "13%" },
				{ width: "10%" },
				{ width: "13%" },
				{ width: "13%" },
				{ width: "10%" },
				{ width: "15%" },
				{ width: "10%" },
				{ width: "10%" },
				{ width: "7%" }
              ]
	     });
	 	table.fnAdjustColumnSizing(false);
		var t = setTimeout(function () { table.fnAdjustColumnSizing(false);}, 100);
		$(window).resize( function () {
			table.fnAdjustColumnSizing(false);
			var t = setTimeout(function () { table.fnAdjustColumnSizing(false);}, 100);
        });
});
function checkBoxDisableUnit(chkObj){
	   var name = chkObj.id;
	   document.getElementById(name).value="";
	   document.getElementById(name).value="U";
	   document.getElementById("txtCalculationBasis").value="U";
	   table.fnAdjustColumnSizing(false);
		var t = setTimeout(function () { table.fnAdjustColumnSizing(false);}, 100);	   
}
function checkBoxDisablePercent(chkObj){
	   var name = chkObj.id;
	   document.getElementById(name).value="";
	   document.getElementById(name).value="P";
	   document.getElementById("txtCalculationBasis").value="P";
	   table.fnAdjustColumnSizing(false);
		var t = setTimeout(function () { table.fnAdjustColumnSizing(false);}, 100);	   
}
function checkBoxDisableFloat(chkObj){
	   var name = chkObj.id;
	   document.getElementById(name).value="";
	   document.getElementById(name).value="F";
	   document.getElementById("txtCalculationType").value="F";
}
function checkBoxDisableBand(chkObj){
	   var name = chkObj.id;
	   document.getElementById(name).value="";
	   document.getElementById(name).value="S";
	   document.getElementById("txtCalculationType").value="S";
	   table.fnAdjustColumnSizing(false);
		var t = setTimeout(function () { table.fnAdjustColumnSizing(false);}, 100);
}
function checkBoxDisableRange(chkObj){
	var name = chkObj.id;
	document.getElementById(name).value="";
	document.getElementById(name).value="R";
	document.getElementById("txtCalculationType").value="R";
	table.fnAdjustColumnSizing(false);
	var t = setTimeout(function () { table.fnAdjustColumnSizing(false);}, 100);
	var  calType= document.getElementById("txtCalculationType").value;
	if(calType != dbCalType){
		var intCount = document.frmFeesConfiguration.htxtoffset.value;
		for(var idx=0; idx < intCount; idx++){
			document.getElementById("chk"+idx).checked = true;
		}
	}
}
var varCalcBasis = '<%= feesConfigurationVb.getCalculationBasis()%>';
function showUnitCharge(){
	if(document.getElementById("txtPercentage")!=null)
		document.getElementById("txtPercentage").value = "";
	$('#divUnitChargeLabel').css('display','block');
	$('#divUnitChargeField').css('display','block');
	$('#divPercentageLabel').css('display','none');
	$('#divPercentageField').css('display','none');
	$('#thPercentage').hide();
	$('.thPercentage').hide();
	$('#thUnit').show();
	$('.thUnit').show();
	var txtCalcBasis = document.getElementById("txtCalculationBasis").value; 
	if(txtCalcBasis != varCalcBasis){
		var intCount = document.frmFeesConfiguration.htxtoffset.value;
		for (intidx=0 ; intidx < intCount ; intidx++){
			document.getElementById("chk"+intidx).checked = true;
		}
	}	
}
function showPecentage(){
	if(document.getElementById("txtUnitcharge")!=null)
		document.getElementById("txtUnitcharge").value = "";
	$('#divUnitChargeLabel').css('display','none');
	$('#divUnitChargeField').css('display','none');
	$('#divPercentageLabel').css('display','block');
	$('#divPercentageField').css('display','block');
	$('#thPercentage').show();
	$('#thUnit').hide();
	$('.thPercentage').show();
	$('.thUnit').hide();
	var txtCalcBasis = document.getElementById("txtCalculationBasis").value;
	if(txtCalcBasis != varCalcBasis){
		var intCount = document.frmFeesConfiguration.htxtoffset.value;
		for (intidx=0 ; intidx < intCount ; intidx++){
			document.getElementById("chk"+intidx).checked = true;
		}
	}
}
function hideGrid(){
	$('#gridCalculation').css('display','none');

	$('#trUnitPercentage').show();
	$('#trAmounts').show();
	$('#divMakerVerifier').hide();
	$('#makerTable1').parent().attr('id','divMakerVerifierInner');
	$('#divMakerVerifierInner').parent().attr('id','divMakerVerifier1');
}
function unHideGrid(){
	$('#gridCalculation').css('display','block');
	$('#trUnitPercentage').hide();
	$('#trAmounts').hide();
	$('#thFrom').text('<message:message code="fromAmount" />');
	$('#thTo').text('<message:message code="toAmount" />');
	if(document.getElementById("txtCalculationBasis").value == "U"){
		$('#thUnit').show();
		$('.thUnit').show();
		$('#thPercentage').hide();
		$('.thPercentage').hide();
	}else{
		$('#thUnit').hide();
		$('.thUnit').hide();
		$('#thPercentage').show();
		$('.thPercentage').show();
	}
	$('#divMakerVerifier').show();
	var  calType= document.getElementById("txtCalculationType").value;
	if(calType == dbCalType)
		disableFromColumn(true);
	else
		disableFromColumn(false);
	$('#divMakerVerifierInner').parent().attr('id','');
	$('#makerTable1').parent().attr('id','');
}
function unHideGrid1(){
	$('#gridCalculation').css('display','block');
	$('#trUnitPercentage').hide();
	$('#trAmounts').hide();
	$('#thFrom').text('<message:message code="from" /> '+'<message:message code="range" />');
	$('#thTo').text('<message:message code="to1" /> '+'<message:message code="range" />');
	if(document.getElementById("txtCalculationBasis").value == "U"){
		$('#thUnit').show();
		$('.thUnit').show();
		$('#thPercentage').hide();
		$('.thPercentage').hide();
	}else{
		$('#thUnit').hide();
		$('.thUnit').hide();
		$('#thPercentage').show();
		$('.thPercentage').show();
	}
	$('#divMakerVerifier').show();
	disableFromColumn(true);
}
function disableFromColumn(disValue){
 $("#gridtableID > tbody > tr > td:nth-child(3)")
	    .each(function(i) {
	  	var id=$(this).find('input').attr('id');
	  	$('#'+id+'').prop("disabled",disValue);
	  	
	});
}
function fnIncomeLineId(txtBusinessLine, txtBusinessLineDesc, title){
	var query = "SELECT INCOME_LINE_ID, INCOME_LINE_DESCRIPTION FROM LINE_BUSINESS_CONFIG where LINE_BUS_CONFIG_STATUS = 0 ";
	var businessLine = document.getElementById(txtBusinessLine).value;
	var country = document.getElementById('txtCountry').value;
	var leBook = document.getElementById('txtLeBook').value;
	if(stringHasValue(leBook)){
		query =  query+" AND LE_BOOK LIKE ___"+leBook+"---! ";
	}
	if(country != null && stringHasValue(country)){
		query =  query+" AND COUNTRY LIKE ___"+country+"---! ";
	}	
	if(businessLine!= null && stringHasValue(businessLine)){
		query =  query+" AND INCOME_LINE_ID LIKE ___"+businessLine+"---!";
	}
	query = query + " ORDER BY INCOME_LINE_ID";
	fnQueryString(txtBusinessLine,'',txtBusinessLineDesc, "<message:message code='businessLine'/>", "<message:message code='description'/>", '', title, query, 0);		
}
function fnTrimText(){
	if(stringHasValue(document.getElementById('txtIncomeExpQuery').value)){
		var budgetQuery = document.getElementById('txtIncomeExpQuery').value;
		budgetQuery = budgetQuery.trim();
		document.getElementById('txtIncomeExpQuery').value = budgetQuery;
	}
}
</script>
<form method="POST" name="frmFeesConfiguration" id="frmFeesConfiguration">
	<input type="hidden" name="MainPageInternalStatus" id="txtMainPageInternalStatus" value="<%=feesConfigurationVb.getInternalStatus() %>"/>
	<input type="hidden" name="MainPageCurrentPage" id="txtMainPageCurrentPage" value="<%=feesConfigurationVb.getCurrentPage() %>"/>
	<input type="hidden" name="MainPageTotalRows" id="txtMainPageTotalRows" value="<%=feesConfigurationVb.getTotalRows() %>"/>
	<input type="hidden" name="txtRecodCount" value="<%=intRecCount%>"/>
	<input type="hidden" name="isPagination" id="isPagination" value="false"/>
	<input type="hidden" name="htxtoffset" id="htxtoffset" value="<%=intRecCount == 0 ? 1: intRecCount%>">
	<input type="hidden" id="txtPendingRecordsCount" value="<%= feesConfigurationVb.getPendingRecordsCount()%>"/>
	<input type="hidden" id="txtOffsetRecordsCount" value="<%= feesConfigurationVb.getCalculationRecordsCount()%>"/>
	<input type="hidden" name="dateCreation" value="<%= feesConfigurationVb.getDateCreation()%>"/>
	<input type="hidden" id="txtActionType" value="<%= actionType%>"/>
	<input type="hidden" id="idPreviousActionType" name="previousActionType"/>
	<input type="hidden" id="txtCalculationBasis" value="<%= feesConfigurationVb.getCalculationBasis()%>"/>
	<input type="hidden" id="txtCalculationType" value="<%= feesConfigurationVb.getCalculationType()%>"/>

	<input type="hidden" name="maker" value="<%= feesConfigurationVb.getMaker()%>"/>
	<input type="hidden" name="verifier" value="<%= feesConfigurationVb.getVerifier()%>"/>
	<input type="hidden" name="dateCreation" value="<%= feesConfigurationVb.getDateCreation()%>"/>
	<input type="hidden" name="dateLastModified" value="<%= feesConfigurationVb.getDateLastModified()%>"/>
	
	<table width="100%" cellspacing="0" cellpadding="0" border="0" id="tableID">
	<tr>
		<td nowrap><message:message code="recordIndicator" /></td>
		<td>
	       <select class='chosen-select'  name="recordIndicator" id="lstRecordIndicator" style="width:383px;">
	       <option value="-1"><message:message code="select" /></option>
	       <% for (Ctr = 0; Ctr < recordIAC.size(); Ctr++){
				vObjNumTab = (NumSubTabVb) recordIAC.get(Ctr);
				if (feesConfigurationVb.getRecordIndicator()== vObjNumTab.getNumSubTab()){%>
				<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
				<%}else{%>
				<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
				<%}}%>
				</select>
		</td>
		<td id="tdID" nowrap><message:message code="status" /></td>
		<td id="tdID">
				<select class='chosen-select'  name="feesConfigStatus" id="lstFeesConfigStatus" style="width:383px;">
				<option value="-1"><message:message code="select" /></option>
				<% for (Ctr = 0; Ctr < statusAC.size(); Ctr++){
					vObjNumTab = (NumSubTabVb) statusAC.get(Ctr);
					if (feesConfigurationVb.getFeesConfigStatus()== vObjNumTab.getNumSubTab()){%>
						<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
					<%}else{%>
						<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
					<%}}%>
				</select>
		</td>
	</tr>
	<tr>
		<td nowrap id="tdID"><message:message code="country" />&nbsp;<span style="color:red;">*</span></td>
		 <td id="tdID">
			<input type="text" style="width: 375px;text-transform: uppercase" autocomplete="off" size="25" 
			onblur="fnEnterOnlyAlpha(event, this);" onkeyup="return fnEnterOnlyAlpha(event,this);" onkeypress="return fnEnterOnlyAlpha(event,this);" 
			maxlength="2" value="<%=feesConfigurationVb.getCountry()%>" id="txtCountry" name="country" class=" x-form-text x-form-field">
			<img src="resources/themes/images/nav_screen_23.png" id='imgCountry' class="magimg" onclick="fnCountryLeBook('txtCountry', 'txtLeBook', '', '<message:message code='countryLEBook' />')"/>
		</td>
		<td nowrap id="tdID"><message:message code="leBook" />&nbsp;<span style="color:red;">*</span></td>
		 <td id="tdID">
			<input type="text" style="width: 375px;text-transform: uppercase" autocomplete="off" size="25" 
			onkeypress="return blockNonNumbers(this, event, false, false);" onKeyUp="blockNonNumbers(this, event, false, false);" 
			maxlength="2" value="<%=feesConfigurationVb.getLeBook()%>" id="txtLeBook" name="leBook" class=" x-form-text x-form-field">
			<img src="resources/themes/images/nav_screen_23.png" id='imgLeBook' class="magimg" onclick="fnCountryLeBook('txtCountry', 'txtLeBook', '', '<message:message code='countryLEBook' />')"/>
		</td>
	</tr>
	<tr>
		<td nowrap id="tdID"><message:message code="chargeId" />&nbsp;<span style="color:red;">*</span></td>
		 <td id="tdID">
			<input type="text" style="width: 375px;text-transform: uppercase" autocomplete="off" 
			size="25" onblur="return fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
			maxlength="8" value="<%=feesConfigurationVb.getChargeID()%>" id="txtChargeID" name="chargeID" class=" x-form-text x-form-field">
		</td>
		<td nowrap id="tdID"><message:message code="shortDesc" /></td>
		 <td id="tdID">
			<input type="text" style="width: 375px;" autocomplete="off" size="25" 
			maxlength="20" value="<%=feesConfigurationVb.getShortDescription()%>" id="txtShortDescription" name="shortDescription" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>
		<td nowrap id="tdID"><message:message code="description" /></td>
		 <td id="tdID">
			<input type="text" style="width: 375px;" autocomplete="off" size="25"
			maxlength="45" value="<%=feesConfigurationVb.getChargeDescription()%>" id="txtChargeDescription" name="chargeDescription" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>
		<td nowrap id="tdID"><message:message code="businessLine" />&nbsp;<span style="color:red;">*</span></td>
		 <td id="tdID">
			<input type="text" style="width: 375px;text-transform: uppercase" autocomplete="off" 
			size="25" onblur="return fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
			maxlength="8" value="<%=feesConfigurationVb.getBusinessLineId()%>" id="txtBusinessLineId" name="businessLineId" class=" x-form-text x-form-field">
			<img src="resources/themes/images/nav_screen_23.png" id='imgBusinessLine' class="magimg" onclick="fnIncomeLineId('txtBusinessLineId', 'txtBusinessLineIdDesc', '<message:message code='businessLine' />')"/>
		</td>
		<td nowrap id="tdID"><message:message code="description" /></td>
		 <td id="tdID">
			<input type="text" style="width: 375px;" autocomplete="off" size="25" readonly="readonly"
			maxlength="20" value="<%=feesConfigurationVb.getBusinessLineIdDesc()%>" id="txtBusinessLineIdDesc" name="businessLineIdDesc" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>
		<td nowrap id="tdID"><message:message code="feesType" /></td>
		 <td id="tdID">
			<select class='chosen-select'  name="feesType" id="lstFeesType" style="width:383px;">
			<option value="-1"><message:message code="select" /></option>
			<% for (AlphaSubTabVb alphaSubTabVb : feesTypeAC){
				if (feesConfigurationVb.getFeesType().equalsIgnoreCase(alphaSubTabVb.getAlphaSubTab())){%>
					<option Selected value = "<%=alphaSubTabVb.getAlphaSubTab()%>" >  <%=alphaSubTabVb.getDescription().trim()%></option>
				<%}else{%>
					<option value = "<%=alphaSubTabVb.getAlphaSubTab()%>" >  <%=alphaSubTabVb.getDescription().trim()%></option>
				<%}}%>
			</select>		 
		</td>
		<td id="tdID" nowrap><message:message code="interestbasis" /></td>
		<td id="tdID">
				<select  name="interestBasis" id="lstInterestBasis" style="width:383px;" class='chosen-select'>
				<option value="-1"><message:message code="select" /></option>
				<% for (Ctr = 0; Ctr < arrListInterestBasis.size(); Ctr++){
				vObjNumTab = (NumSubTabVb) arrListInterestBasis.get(Ctr);
				if (feesConfigurationVb.getInterestBasis()== vObjNumTab.getNumSubTab()){%>
				<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
				<%}else{%>
				<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
				<%}}%>
				</select>
		</td>		
	</tr>
	<tr>
		<td nowrap id="tdID"><message:message code="flatAmount" /></td>
		 <td id="tdID">
			<input type="text" style="width: 375px;text-align: right;" autocomplete="off" 
			size="25"  onfocus="replaceingComma(event);"onKeyPress="return blockNonNumbers(this, event, true, false);" onBlur="extractNumber(this,18,5,false);fnAddComma(this, 5);" onKeyUp="extractNumber(this,18,5,false); blockNonNumbers(this, event, false, false);addZeroDecimal(this)" 
			maxlength="24" value="<%=feesConfigurationVb.getFlatAmount()%>" id="txtFlatAmount" name="flatAmount" class=" x-form-text x-form-field">
		</td>
		<td nowrap id="tdID"><message:message code="tax" /></td>
		 <td id="tdID">
			<input type="text" style="width: 375px;text-align: right;" autocomplete="off" 
			size="25"  onfocus="replaceingComma(event);"onKeyPress="return blockNonNumbers(this, event, true, false);" onBlur="extractNumber(this,3,2,false);fnAddComma(this, 2);" onKeyUp="extractNumber(this,3,2,false); blockNonNumbers(this, event, false, false);addZeroDecimal(this)" 
			maxlength="5" value="<%=feesConfigurationVb.getTax()%>" id="txtTax" name="tax" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>
		<td id="tdID"><message:message code="calculationBasis" /></td>
		<td id="tdID"> 
	       	<input type="radio" onClick="checkBoxDisableUnit(this); showUnitCharge()" onChange="checkBoxDisableUnit(this)" name="calculationBasis" id="txtCalculationBasis_yes" <%if("U".equalsIgnoreCase(feesConfigurationVb.getCalculationBasis())){ %>checked="checked" value="U"<%}%>>
	        <label for="txtCalculationBasis_yes"><span></span><message:message code="unit" /></label>
	       	<input type="radio" onClick="checkBoxDisablePercent(this); showPecentage();" onChange="checkBoxDisablePercent(this)" name="calculationBasis" id="txtCalculationBasis_no" <%if("P".equalsIgnoreCase(feesConfigurationVb.getCalculationBasis())){ %>checked="checked" value="P"<%}%>>
	        <label for="txtCalculationBasis_no"><span></span><message:message code="percentage" /></label>	        
		</td>
		<td id="tdID"><message:message code="calculationType" /></td>
		<td id="tdID"> 
	       	<input type="radio" onClick="checkBoxDisableFloat(this); hideGrid()" onChange="checkBoxDisableFloat(this)" name="calculationType" id="txtCalculationType_yes" <%if("F".equalsIgnoreCase(feesConfigurationVb.getCalculationType())){ %>checked="checked" value="F"<%}%>>
	        <label for="txtCalculationType_yes"><span></span><message:message code="flat" /></label>
	       	<input type="radio" onClick="checkBoxDisableBand(this); unHideGrid();" onChange="checkBoxDisableBand(this)" name="calculationType" id="txtCalculationType_no" <%if("S".equalsIgnoreCase(feesConfigurationVb.getCalculationType())){ %>checked="checked" value="S"<%}%>>
	        <label for="txtCalculationType_no"><span></span><message:message code="slab" /></label>
			<input type="radio" onClick="checkBoxDisableRange(this); unHideGrid1();" onChange="checkBoxDisableRange(this)" name="calculationType" id="txtCalculationType_Range" <%if("R".equalsIgnoreCase(feesConfigurationVb.getCalculationType())){ %>checked="checked" value="R"<%}%>>
	        <label for="txtCalculationType_Range"><span></span><message:message code="range" /></label>
		</td>
	</tr>
	<tr id="trUnitPercentage">
		<td nowrap id="tdID">
				<div id="divUnitChargeLabel"><message:message code="unitcharge" /></div>
				<div id="divPercentageLabel" style="display: none;"><message:message code="percentage" /></div>
			</td>
		 <td id="tdID">
			<div id="divUnitChargeField">		 
				<input type="text" style="width: 375px;text-align: right;" autocomplete="off" 
				size="25"  onfocus="replaceingComma(event);"onKeyPress="return blockNonNumbers(this, event, true, false);" onBlur="extractNumber(this,18,5,false);fnAddComma(this, 5);" onKeyUp="extractNumber(this,18,5,false); blockNonNumbers(this, event, false, false);addZeroDecimal(this)" 
				maxlength="24" value="<%=feesConfigurationVb.getUnitcharge()%>" id="txtUnitcharge" name="unitcharge" class=" x-form-text x-form-field">
			</div>
			<div id="divPercentageField" style="display: none;">
				<input type="text" style="width: 375px;text-align: right;" autocomplete="off" 
				size="25"  onfocus="replaceingComma(event);"onKeyPress="return blockNonNumbers(this, event, true, false);" onBlur="extractNumber(this,3,2,false);fnAddComma(this, 2);" onKeyUp="extractNumber(this,3,2,false); blockNonNumbers(this, event, false, false);addZeroDecimal(this)" 
				maxlength="5" value="<%=feesConfigurationVb.getPercentage()%>" id="txtPercentage" name="percentage" class=" x-form-text x-form-field">			
			</div>
		</td>							
	</tr>
	<tr id="trAmounts">
		<td nowrap id="tdID"><message:message code="minAmount" /></td>
		<td nowrap id="tdID">
			<input type="text" style="width: 375px;text-align: right;" autocomplete="off" 
			size="25"  onfocus="replaceingComma(event);"onKeyPress="return blockNonNumbers(this, event, true, false);" onBlur="extractNumber(this,18,5,false);fnAddComma(this, 5);" onKeyUp="extractNumber(this,18,5,false); blockNonNumbers(this, event, false, false);addZeroDecimal(this)" 
			maxlength="24" value="<%=feesConfigurationVb.getMinAmount()%>" id="txtMinAmount" name="minAmount" class=" x-form-text x-form-field">
		</td>
		<td nowrap id="tdID"><message:message code="maxAmount" /></td>
		<td nowrap id="tdID">
			<input type="text" style="width: 375px;text-align: right;" autocomplete="off" 
			size="25"  onfocus="replaceingComma(event);"onKeyPress="return blockNonNumbers(this, event, true, false);" onBlur="extractNumber(this,18,5,false);fnAddComma(this, 5);" onKeyUp="extractNumber(this,18,5,false); blockNonNumbers(this, event, false, false);addZeroDecimal(this)" 
			maxlength="24" value="<%=feesConfigurationVb.getMaxAmount()%>" id="txtMaxAmount" name="maxAmount" class=" x-form-text x-form-field">					
		</td>
		</tr>
	<tr>
		<td nowrap="" id="tdID"><message:message code="incomeExpQuery" /></td>
		<td id="tdID" colspan="3">
			<textarea name="incomeExpQuery" onblur="fnTrimText()" class="txt" style="width : 91%;background-color: white;border: 1px solid #29abe1;font-color= black;overflow: auto;border-width: 1px;" id="txtIncomeExpQuery" cols="85" rows="12"><%=feesConfigurationVb.getIncomeExpQuery()%></textarea>
		</td>
	</tr>
	</table>
 <div id="gridCalculation" style="display: none; width: 100%">
   <table class="display" id="gridtableID">
            <thead>
                  <tr>
					<th style="width:3%" class="ui-state-default" nowrap><input class=checkbox type="checkbox" name="chkAll" id="chkAll" onClick="javascript:fnCheckAll('chkAll')"/></th>
					<th style="width:10%" class="ui-state-default" nowrap><message:message code="sequence"/>&nbsp;<font color="#FF0000">*</font></th>
			        <th style="width:15%" class="ui-state-default" nowrap id="thFrom"><message:message code="fromAmount" /></th>
			        <th style="width:13%" class="ui-state-default" nowrap id="thTo"><message:message code="toAmount" /></th>
			        <th style="width:13%" class="ui-state-default" nowrap id="thUnit"><message:message code="unitcharge" /></th>
			        <th style="width:10%" class="ui-state-default" nowrap id="thPercentage"><message:message code="percentage" /></th>
			        <th style="width:13%" class="ui-state-default" nowrap><message:message code="minAmount" /></th>
			        <th style="width:13%" class="ui-state-default" nowrap><message:message code="maxAmount" /></th>
			        <th style="width:10%" class="ui-state-default" nowrap><message:message code="status" /></th>  
			        <th style="width:15%" class="ui-state-default" nowrap><message:message code="recordIndicator" /></th>
			        <th style="width:10%" class="ui-state-default" nowrap><message:message code="maker" /></th>
			        <th style="width:10%" class="ui-state-default" nowrap><message:message code="verifier" /></th>
			        <th style="width:7%" class="ui-state-default" nowrap><message:message code="review" /></th>
	            </tr>
            </thead>
			<tbody></tbody>
		</table>
<script>
<%if(feesConfigurationDetList!=null && actionType.equalsIgnoreCase("Clear")==false){%>
<%if (actionType.equalsIgnoreCase("Clear") == false && feesConfigurationDetList.size() > 0){%>
	document.frmFeesConfiguration.htxtoffset.value = <%=feesConfigurationDetList.size()%>
	<%int intidx = 0;
	for(FeesConfigurationDetVb feesConfigurationDetVb : feesConfigurationDetList){%> 
		<%if(feesConfigurationDetVb.getRecordIndicator() == 1){
			if("S".equalsIgnoreCase(strSeverity) && !"QueryResults".equalsIgnoreCase(actionType)){%>
				addControls(<%=intidx%>,false,false);
			<%}else{%>
				addControls(<%=intidx%>,true,true);
			<%}%>
		<%}else{%>
			addControls(<%=intidx%>,false,true);
		<%}if (feesConfigurationDetVb.isChecked()){%>
        	document.getElementById("chk" + <%=intidx%>).checked = true;
         <%}%>
			document.getElementById("txtBandSequence"+<%=intidx%>).value = "<%=feesConfigurationDetVb.getBandSequence()%>";
			document.getElementById("txtFromAmount"+<%=intidx%>).value = "<%=feesConfigurationDetVb.getFromAmount() %>";
			document.getElementById("txtToAmount"+<%=intidx%>).value = "<%=feesConfigurationDetVb.getToAmount()%>";
			document.getElementById("txtSesToAmount"+<%=intidx%>).value = "<%=feesConfigurationDetVb.getToAmount()%>";
			document.getElementById("txtUnitcharge"+<%=intidx%>).value = "<%=feesConfigurationDetVb.getUnitcharge()%>";
			document.getElementById("txtPercentage"+<%=intidx%>).value = "<%=feesConfigurationDetVb.getPercentage()%>";
			document.getElementById("txtMinAmt"+<%=intidx%>).value = "<%=feesConfigurationDetVb.getMinAmt()%>";
			document.getElementById("txtMaxAmt"+<%=intidx%>).value = "<%=feesConfigurationDetVb.getMaxAmt()%>";
			document.getElementById("lstFeesConfigDetStatus"+<%=intidx%>).value = "<%=feesConfigurationDetVb.getFeesConfigDetStatus()%>";
			document.getElementById("htxtdatabasestatus"+<%=intidx%>).value = "<%=feesConfigurationDetVb.getFeesConfigDetStatus()%>";
			document.getElementById("htxtnewflag" + <%=intidx%>).value="<%=feesConfigurationDetVb.isNewRecord()%>";
            document.getElementById("lstRecordIndicator" + <%=intidx%>).value = "<%=feesConfigurationDetVb.getRecordIndicator()%>";
     		document.getElementById("htxtdatabaserecodindicator" + <%=intidx%>).value="<%=feesConfigurationDetVb.getRecordIndicator()%>";
     		document.getElementById("htxtDateLastModified"+<%=intidx%>).value = "<%=feesConfigurationDetVb.getDateLastModified()%>";
     		document.getElementById("txtMaker" + <%=intidx%>).innerHTML = "<%=feesConfigurationDetVb.getMaker()!=0?""+feesConfigurationDetVb.getMaker():""%>";
     		document.getElementById("txtVerifier" + <%=intidx%>).innerHTML = "<%=feesConfigurationDetVb.getVerifier()!=0?""+feesConfigurationDetVb.getVerifier():""%>";
     		document.getElementById("htxtDateCreated"+<%=intidx%>).value = "<%=feesConfigurationDetVb.getDateCreation()%>";
			document.getElementById("htxtMaker" + <%=intidx%>).value =  "<%=feesConfigurationDetVb.getMaker()!=0?""+feesConfigurationDetVb.getMaker():""%>";
			document.getElementById("htxtVerifier" + <%=intidx%>).value = "<%=feesConfigurationDetVb.getVerifier()!=0?""+feesConfigurationDetVb.getVerifier():""%>";		
	<%intidx++;
	}
}else if(("S".equalsIgnoreCase(feesConfigurationVb.getCalculationType()) || "R".equalsIgnoreCase(feesConfigurationVb.getCalculationType()))&& feesConfigurationDetList.size() == 0){%>
	addControls(0,false,true);
<%}
	if(("S".equalsIgnoreCase(feesConfigurationVb.getCalculationType()) || "R".equalsIgnoreCase(feesConfigurationVb.getCalculationType()))&& feesConfigurationDetList.size() < 20){
		for(intRecCount=intRecCount+1;intRecCount<21;intRecCount++){
		%>
		$('#gridtableID > tbody').append('<tr id="<%=intRecCount-1%>" <%if(intRecCount%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>><td align="center">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="center">&nbsp;</td><td class="thUnit" align="center">&nbsp;</td><td class="thPercentage" align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td></tr>'); 
	<%}}
}else {%>
	createControls(20, addProfile);
<%}%>
</script>
</div>
<div width="100%" id="divMakerVerifier">
	<div id="addRowGrid">
		<a href="#" title="Add Row" onclick="javascript:fnExtraRecAdder(this);" class="msgButton" style="text-decoration:none;margin:0px !important;border-radius:0px !important;"><message:message code="addRow"/></a>
	</div>
<%if(feesConfigurationDetList==null){
	intRecCount = 0;
}%>	
<%if (intRecCount > 0 && "S".equalsIgnoreCase(strSeverity)){%>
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
<%if (actionType.equals("Clear") != true && (strSeverity == "S" || strSeverity == "")) {%>
<div id="">
	<div id="">
	  		<table border="0"  cellpadding="0" cellspacing="0"  id="makerTable1" width="98%">
					<tr style="background-color: #C9D8EB;">
						<td nowrap width="43.3%" style="padding-left:10px;padding-top:3px;padding-bottom:3px;">
							<b><message:message code="maker"/>&nbsp;&nbsp;&nbsp;:&nbsp;&nbsp;</b>
							<% if (feesConfigurationVb.getMaker() != 0){%> <%=feesConfigurationVb.getMaker()%> 
							<input type="hidden" name="htxtmainverifier" value="<%=feesConfigurationVb.getMaker()%>"/><%}%>					
						</td>
						<td nowrap width="33.3%" style="padding-top:3px;padding-bottom:3px;">
							<b><message:message code="name"/>&nbsp;:&nbsp;&nbsp;</b>
							<% if (feesConfigurationVb.getMaker() != 0){%> <%=feesConfigurationVb.getMakerName()%> <%}%>
							<input type="hidden" name="makerName" value="<%=feesConfigurationVb.getMakerName()%>"/>
						</td>
						<td nowrap style="float: right;padding-top:3px;padding-bottom:3px; padding-right: 10px;">
							<div style="width:190px;text-align: left;">
								<b><message:message code="dateCreated"/>&nbsp;&nbsp;:&nbsp;&nbsp;</b>
								<%=feesConfigurationVb.getDateCreation()%>
								<input type="hidden" name="dateCreation" value="<%=feesConfigurationVb.getDateCreation()%>"/>
							</div>
						</td>
					</tr>
			</table>
			<table border="0"  cellpadding="0" cellspacing="0"  id="makerTable1" width="98%">
					<tr style="background-color: #C9D8EB;">
					<td nowrap width="43.3%" style="padding-left:10px;padding-top:3px;padding-bottom:3px;">
						<b><message:message code="verifier" />&nbsp;:&nbsp;&nbsp;</b>
						<%if (feesConfigurationVb.getVerifier() != 0){%> <%=feesConfigurationVb.getVerifier()%> 
						<input type="hidden" name="htxtmainverifier" value="<%=feesConfigurationVb.getVerifier()%>"/><%}%>					
					</td>
					<td nowrap width="33.3%" style="padding-top:3px;padding-bottom:3px;">
						<b><message:message code="name" />&nbsp;:&nbsp;&nbsp;</b>
						<% if (feesConfigurationVb.getVerifier() != 0){%> <%=feesConfigurationVb.getVerifierName()%> <%}%>
						<input type="hidden" name="verifierName" value="<%=feesConfigurationVb.getVerifierName()%>"/>
					</td>
					<td nowrap style="float: right;padding-top:3px;padding-bottom:3px; padding-right: 10px;">
						<div style="width:190px;text-align: left;">
							<b><message:message code="dateModified" />&nbsp;:&nbsp;&nbsp;</b>
							<%=feesConfigurationVb.getDateLastModified()%>
							<input type="hidden" name="dateLastModified" value="<%=feesConfigurationVb.getDateLastModified()%>"/>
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
			actionType = '<%=feesConfigurationVb.getPreviousActionType()%>';
			showAlert("<message:message code='error' javaScriptEscape='true' />", "<%=strResult%>", 'error', '');
		</script>
<%}else if("S".equalsIgnoreCase(strSeverity)){%>
		<script>
			document.frmFeesConfiguration.txtMainPageTotalRows.value = 0;
			showAlert("<message:message code='success' javaScriptEscape='true' />", "<%=strResult%>", '', '');
			enableFormItems(true);
			document.getElementById("divMakerVerifier").style.display='none';
			document.getElementById("addRowGrid").style.display='none';
			$("#divMakerVerifier > table").css('display','none');
	 		$("#divMakerVerifier > hr").css('display','none');
		</script>
<%}}
if(feesConfigurationVb.getTotalRows() > 0 && "S".equalsIgnoreCase(strSeverity)){ %>
<script type="text/javaScript">
	disableKeyFields(true);
</script>
<%}
if(!"Clear".equalsIgnoreCase(actionType) && "S".equalsIgnoreCase(strSeverity)){ %>
<script type="text/javaScript">
	disableKeyFields(true);
</script>
<%}%>
<script type="text/javaScript">
	document.getElementById('idPreviousActionType').value = actionType;
</script>	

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
		<span class="wowwindow-title"><message:message code="feesConfiguration" /></span>
	</div>
	<div class="slidingDiv" style="display: block;background-color:#000;height:500px;width:560px;">
	</div>
</div>
<div id="fadecontent" class="black_overlaycontent"></div>
<script>
<%if (queryPopupLength>2) { %>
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
<%}
if("S".equalsIgnoreCase(feesConfigurationVb.getCalculationType())){%>
	unHideGrid();
	disableFromColumn(true);
<%}else if("R".equalsIgnoreCase(feesConfigurationVb.getCalculationType())){%>
	unHideGrid1();
<%}else{%>
	hideGrid();
<%}
if("P".equalsIgnoreCase(feesConfigurationVb.getCalculationBasis())){%>
	showPecentage();
<%}else{%>
	showUnitCharge();
<%}%>
</script>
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
  <style type="text/css">
    .even {
    	background-color: #fff !important;
	}
	.odd {
	    background-color: #e3f1f8 !important;
	}
</style>