<%@page import="com.vision.util.ValidationUtil"%>
<%@include file="taglib_includes.jsp" %>
<%@include file="MagnifierFunction.jsp"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@page import="com.vision.wb.ContractsWb"%>
<%@page import="com.vision.wb.VisionVariablesWb"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.vb.ContractsVb"%>
<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@include file="StringUtils.jsp"%>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<%	/* JSP Variables Initialisation */
  	String actionType = "Clear";
  	String strMakerName       = "";
  	String strResult = "";
  	String strSeverity = "S";
  	int Ctr =0;
	String strVerifierName    = "";
	ExceptionCode exceptionCode = null;
	ContractsVb contractsVb = null;
	NumSubTabVb vObjNumTab   = null;
	AlphaSubTabVb vObjAlphaTab = null;
	ArrayList statusAC = null;
	ArrayList contractStatusAC = null;
	ArrayList recordIAC = null;
	ArrayList recordTypeAC = null;
	ArrayList sourceIdAC = null;
	ArrayList visionSbuAC = null;
	ArrayList accrualStatusAC = null;
	ArrayList tenorApplicationCodeAC = null;
	ArrayList commonVb = null;
	HttpSession httpses = request.getSession();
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
			recordTypeAC = (ArrayList) list.get(2);
			sourceIdAC = (ArrayList) list.get(3);
			accrualStatusAC = (ArrayList) list.get(4);
			contractStatusAC = (ArrayList) list.get(5);
			visionSbuAC = (ArrayList) list.get(6);
			tenorApplicationCodeAC = (ArrayList) list.get(7);
			commonVb = (ArrayList) list.get(8);
		}		
	}
	if("Clear".equalsIgnoreCase(actionType)){
		contractsVb = new ContractsVb();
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
		contractsVb = (ContractsVb)exceptionCode.getOtherInfo();
		actionType = exceptionCode.getActionType();
	}
	if(request.getAttribute("QueryResults") != null){
		List queryList = (ArrayList)request.getAttribute("QueryResults");
		actionType = (String)queryList.get(0);
		exceptionCode = (ExceptionCode)queryList.get(1);
		contractsVb = (ContractsVb)exceptionCode.getOtherInfo();
		actionType = exceptionCode.getActionType();
		if(exceptionCode.getErrorCode()==16){
			strSeverity = "F";
			strResult = exceptionCode.getErrorMsg();
		}
	}
	String popup  ="";
	%>

<script>
var dbStatus = '<%=contractsVb.getDbStatus()%>';
screenVerificationReqd = '<%=contractsVb.isVerificationRequired()%>';
actionType = '<%=actionType%>';
actionSeverity = 'S';
recordMaker = '<%=contractsVb.getMaker()%>';
recordIndicator = '<%=contractsVb.getRecordIndicator()%>';
actionSeverity = '<%=strSeverity%>';
function fnUpdateRestrication(){
	if(updateRestriction == "Y"){
		if(stringHasValue(updateRestCountry)){
			document.frmContracts.txtCountry.value = updateRestCountry;
			document.frmContracts.txtCountry.disabled = true;
			$("#imgCountry").removeAttr('onclick');
			$("#imgCountry").css('cursor','default');
		}
		if(stringHasValue(updateRestLeBook)){
			document.frmContracts.txtLeBook.value = updateRestLeBook;
			document.frmContracts.txtLeBook.disabled = true;
			$("#imgLeBook").removeAttr('onclick');
			$("#imgLeBook").css('cursor','default');
		}
		if(stringHasValue(updateRestAccountOfficer)){
			document.frmContracts.txtContractSequenceNo.value = updateRestAccountOfficer;
			document.frmContracts.txtContractSequenceNo.disabled = true;
		}
		if(stringHasValue(updateRestOucAttribute)){
			document.frmContracts.txtVisionOuc.value = updateRestOucAttribute;
			document.frmContracts.txtVisionOuc.disabled = true;
			$("#imgtxtVisionOuc").removeAttr('onclick');
			$("#imgtxtVisionOuc").css('cursor','default');
		}
		
	}
}
function disableKeyFields(disableValue){
	document.frmContracts.txtCountry.disabled = disableValue;
	document.frmContracts.txtLeBook.disabled = disableValue;	
	document.frmContracts.txtContractSequenceNo.disabled = disableValue;
	document.frmContracts.txtContractId.disabled = disableValue;
	document.frmContracts.txtCustomerId.disabled = disableValue;
	document.frmContracts.txtCustomerName.disabled = disableValue;
	document.frmContracts.txtVisionOUCDesc.disabled = disableValue;
	document.frmContracts.txtAccountOfficerName.disabled = disableValue;
	
	if(disableValue == true){
		$("#imgCountry").removeAttr('onclick');
		$("#imgCountry").css('cursor','default');
		$("#imgLeBook").removeAttr('onclick');
		$("#imgLeBook").css('cursor','default');
		$("#imgCustomerId").removeAttr('onclick');
		$("#imgCustomerId").css('cursor','default');
	}
	if(disableValue == false){
		$("#imgCountry").css('cursor','pointer');
		$("#imgCountry").attr( "onclick", "fnCountryLeBook('txtCountry', 'txtLeBook', '', '<message:message code='countryLEBook' />')");
		$("#imgLeBook").css('cursor','pointer');
		$("#imgLeBook").attr( "onclick", "fnCountryLeBook('txtCountry', 'txtLeBook', '', '<message:message code='countryLEBook' />')");
		$("#imgCustomerId").css('cursor','pointer');
		$("#imgCustomerId").attr( "onclick", "fnCustomers('txtCustomerId','txtCustomerName','txtCountry','txtLeBook','<message:message code='customerId' />')");
		                                       															
	}
	document.frmContracts.lstRecordIndicator.disabled = disableValue;
	$('#lstRecordIndicator').trigger("liszt:updated");
	document.frmContracts.lstRecordType.disabled = disableValue;
	$('#lstRecordType').trigger("liszt:updated");
	document.frmContracts.lstSourceId.disabled = disableValue;
	$('#lstSourceId').trigger("liszt:updated");
}
function fnClear(){
    $("#txtCsrfPreventionSalt").prop("disabled",false);
	fnSubmitForm("clearContracts.html","frmContracts");
}
function fnCopy(){
	document.getElementById('idPreviousActionType').value = 'Copy';
	if(document.getElementById("divMakerVerifier1")){
		document.getElementById("divMakerVerifier1").style.display='none';
	}
	fnSetProfile('<%=contractsVb.getRecordIndicator() == -1 ? 0 : contractsVb.getRecordIndicator()%>','Copy','<%=contractsVb.isVerificationRequired()%>','<%=contractsVb.getMaker()%>',currentMaker, pAdd, pModify, pDelete, pInquiry, pVerification, actionSeverity);	
	disableKeyFields(false);
	$('#buttonTable').css('display','none');
	fnUpdateRestrication();
}
var ajx_req1;
function fnQuery(){
    document.getElementById('lightcontentreview').style.display='none';
	document.getElementById('fadecontentreview').style.display='none';
	<%if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length()>0){%>
		sessionStorage.removeItem("popup");
		disableKeyFields(false);
			$("#txtCsrfPreventionSalt").prop("disabled",false);
		fnSubmitForm("queryContracts.html","frmContracts");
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
		queryString = $("#frmContracts").serialize();
	    if(ajx_req1){
		  	ajx_req1.abort();
	   	}
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'queryPopupContracts.html?'+queryString,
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
			 		  $('#lightcontent').html('<p style="padding:5px;color:red;">No Records Found.</p>');
			      }
	 			}
		  });
}

function fnReview(){
	isReviewWindowOpen=true;
	var country = '';
	var leBook = '';	
	var contractSequenceNumber = '';
    var customerId = '';
    var contractId = '';
    var sourceId = ''; 
	if(document.getElementById('txtContractSequenceNo')){
		contractSequenceNumber=document.getElementById('txtContractSequenceNo').value;
	}
	if(document.getElementById('txtCountry')){
		country=document.getElementById('txtCountry').value;
	}
	if(document.getElementById('txtLeBook')){
		leBook=document.getElementById('txtLeBook').value;
	}

	 if(document.getElementById('txtCustomerId')){
		 customerId=document.getElementById('txtCustomerId').value;
	}
	if(document.getElementById('txtContractId')){
		contractId=document.getElementById('txtContractId').value;
	}
	if(document.getElementById('lstSourceId')){
		sourceId=document.getElementById('lstSourceId').value;
	} 
	var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
	var queryString='';
	queryString=queryString+'contractSequenceNumber='+contractSequenceNumber;
	queryString=queryString+'&country='+country;
	queryString=queryString+'&leBook='+leBook;
	queryString=queryString+'&customerId='+customerId;
	queryString=queryString+'&contractId='+contractId;
	queryString=queryString+'&sourceId='+sourceId; 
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
    document.getElementById('lightcontentreview').style.display='block';
 	document.getElementById('fadecontentreview').style.display='block';
 	
     if(ajx_req1){
 	  	ajx_req1.abort();
    	}
	 $('.slidingDivreview').html('<img class="ajax-loader" src="images/loading.png"/>');
 	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'reviewContracts.html?'+queryString,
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
 	   $( "#lightcontentreview" ).draggable({ handle: ".wowwindow-controlbar" }); 
}
function fnValidate(){
	 if (document.getElementById('lstContractStatus').value =='-1'){
		$.msgBox({
		    title:"<message:message code='contractStatus' javaScriptEscape='true' />",
		    content:"<message:message code='alertContractStatus' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { 
		    	$('#lstContractStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstContractStatus').focus(); }
		});
		return false;
	}

	if(!stringHasValue(document.getElementById('txtCountry').value)){
		showAlert("<message:message code='country' javaScriptEscape='true' />", "<message:message code='alertCountry' javaScriptEscape='true' />", "error", 'txtCountry');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtLeBook').value)){
		$.msgBox({
			title:"<message:message code='leBook' javaScriptEscape='true' />",
		    content:"<message:message code='alertlebook' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('txtLeBook').focus(); }
		});
		return false;
	}
	if(!stringHasValue(document.getElementById('txtContractSequenceNo').value)){
		$.msgBox({
			title:"<message:message code='contractSequenceNo' javaScriptEscape='true' />",
		    content:"<message:message code='alertContracts' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('txtContractSequenceNo').focus(); }
		});
		return false;
	}
	if(!stringHasValue(document.getElementById('txtContractSequenceNo').value)){
		$.msgBox({
			title:"<message:message code='contractSequenceNo' javaScriptEscape='true' />",
		    content:"<message:message code='alertContracts' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('txtContractSequenceNo').focus(); }
		});
		return false;
	}

	if(!stringHasValue(document.getElementById('txtContractId').value)){
		$.msgBox({
			title:"<message:message code='contractId' javaScriptEscape='true' />",
		    content:"<message:message code='alertContractId' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('txtContractId').focus(); }
		});
		return false;
	}

	if(!stringHasValue(document.getElementById('txtCustomerId').value)){
		$.msgBox({
			title:"<message:message code='customerId' javaScriptEscape='true' />",
		    content:"<message:message code='alertCustomerId' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('txtCustomerId').focus(); }
		});
		return false;
	}
	if (document.getElementById('lstRecordType').value =='-1'){
		$.msgBox({
		    title:"<message:message code='recordType' javaScriptEscape='true' />",
		    content:"<message:message code='alertRecordType' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { 
		    	$('#lstRecordType').chosen().trigger("liszt:activate");
			    document.getElementById('lstRecordType').focus(); }
		});
		return false;
	}
	if (document.getElementById('lstSourceId').value =='-1'){
		$.msgBox({
		    title:"<message:message code='sourceId' javaScriptEscape='true' />",
		    content:"<message:message code='alertSourceId' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { 
		    	$('#lstSourceId').chosen().trigger("liszt:activate");
			    document.getElementById('lstSourceId').focus(); }
		});
		return false;
	}
	if(!stringHasValue(document.getElementById('txtPrincipalGl').value)){
		$.msgBox({
			title:"<message:message code='principalGL' javaScriptEscape='true' />",
		    content:"<message:message code='alertPrincipalGl' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('txtPrincipalGl').focus(); }
		});
		return false;
	}
	if(!stringHasValue(document.getElementById('txtPoolCode').value)){
		$.msgBox({
			title:"<message:message code='poolCode' javaScriptEscape='true' />",
		    content:"<message:message code='alertPoolCode' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('txtPoolCode').focus(); }
		});
		return false;
	}
	if(!stringHasValue(document.getElementById('txtMisCurrency').value)){
		$.msgBox({
			title:"<message:message code='misCurrency' javaScriptEscape='true' />",
		    content:"<message:message code='alertMisCurrency' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('txtMisCurrency').focus(); }
		});
		return false;
	}
	if (document.getElementById('lstVisionSbu').value =='-1'){
		$.msgBox({
		    title:"<message:message code='visionSBU' javaScriptEscape='true' />",
		    content:"<message:message code='alertvisionSbu' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { 
		    	$('#lstVisionSbu').chosen().trigger("liszt:activate");
			    document.getElementById('lstVisionSbu').focus(); }
		});
		return false;
	}
	if(!stringHasValue(document.getElementById('txtVisionOUC').value)){
		$.msgBox({
			title:"<message:message code='visionOuc' javaScriptEscape='true' />",
		    content:"<message:message code='alertVisionOUC' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('txtVisionOUC').focus(); }
		});
		return false;
	}
	if(!stringHasValue(document.getElementById('txtAccountOfficer').value)){
		$.msgBox({
			title:"<message:message code='accountOfficer' javaScriptEscape='true' />",
		    content:"<message:message code='alertAccountOfficer' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('txtAccountOfficer').focus(); }
		});
		return false;
	}
	if(!stringHasValue(document.getElementById('txtDealType').value)){
		$.msgBox({
			title:"<message:message code='dealType' javaScriptEscape='true' />",
		    content:"<message:message code='alertDealType' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('txtDealType').focus(); }
		});
		return false;
	}
	if(!stringHasValue(document.getElementById('txtDealSubType').value)){
		$.msgBox({
			title:"<message:message code='DealSubType' javaScriptEscape='true' />",
		    content:"<message:message code='alertDealSubType' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('txtDealSubType').focus(); }
		});
		return false;
	}
	if(!stringHasValue(document.getElementById('txtStartDate').value)){
		$.msgBox({
			title:"<message:message code='startDate' javaScriptEscape='true' />",
		    content:"<message:message code='alertStartDate' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('txtStartDate').focus(); }
		});
		return false;
	}
	if(!stringHasValue(document.getElementById('txtMaturityDate').value)){
		$.msgBox({
			title:"<message:message code='maturityDate' javaScriptEscape='true' />",
		    content:"<message:message code='alertMaturityDate' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('txtMaturityDate').focus(); }
		});
		return false;
	}
	if(!stringHasValue(document.getElementById('txtDaysStartMatStart').value)){
		$.msgBox({
			title:"<message:message code='daysStartMatStart' javaScriptEscape='true' />",
		    content:"<message:message code='alertDaysStartMatStart' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('txtDaysStartMatStart').focus(); }
		});
		return false;
	}
	if(!stringHasValue(document.getElementById('txtDaysStartMatEnd').value)){
		$.msgBox({
			title:"<message:message code='daysRemainingMat' javaScriptEscape='true' />",
		    content:"<message:message code='alertDaysRemainingMat' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('txtDaysStartMatEnd').focus(); }
		});
		return false;
	}
	if (document.getElementById('lstAccrualStatus').value =='-1'){
		$.msgBox({
		    title:"<message:message code='accrualStatus' javaScriptEscape='true' />",
		    content:"<message:message code='alertAccrualStatus' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { 
		    	$('#lstAccrualStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstAccrualStatus').focus(); }
		});
		return false;
	}	
	if(!stringHasValue(document.getElementById('txtPrincipalAmt').value)){
		$.msgBox({
			title:"<message:message code='principalAmount' javaScriptEscape='true' />",
		    content:"<message:message code='alertPrincipalAmount' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('txtPrincipalAmt').focus(); }
		});
		return false;
	}
	if(document.getElementById('lstStatus').value =='-1'){
		document.getElementById('lstStatus').value = '0';
		$('#lstStatus').trigger("liszt:updated");
		}
	return true;
}
function fnAdd(){
	if(fnValidate()){
		if(document.getElementById('lstStatus').value != 0){
			$.msgBox({
			    title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertAdditionofonlyactiverecordisallowed' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    	$('#lstStatus').chosen().trigger("liszt:activate");
				    document.getElementById('lstStatus').focus(); }
			});
			return;
		}
		fnSubmitForm("addContracts.html","frmContracts");
	}
}
function fnModify(){
	if(fnValidate()){
		if(dbStatus == 9 && document.getElementById('lstStatus').value == 9){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertCannotmodifyadeletedrecord' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    	$('#lstStatus').chosen().trigger("liszt:activate");
				    document.getElementById('lstStatus').focus(); }
			});			
			return false;
		}
		if(document.getElementById('lstRecordIndicator').value == 3){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertDeletePendingrecordscannotbemodified' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    	$('#lstStatus').chosen().trigger("liszt:activate");
				    document.getElementById('lstStatus').focus(); }
			});
			return false;
		}
		if(document.getElementById('lstStatus').value == 9){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertDeleteStatuscannotbesetthroughModifyoption' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    	$('#lstStatus').chosen().trigger("liszt:activate");
				    document.getElementById('lstStatus').focus(); }
			});
			return false;
		}
		if ((!(dbStatus == 0)) && (!(document.getElementById('lstStatus').value == 0))){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertModifyallowedonlyforActiveRecord' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    	$('#lstStatus').chosen().trigger("liszt:activate");
				    document.getElementById('lstStatus').focus(); }
			});
			return false;
		}
		if(document.getElementById('lstRecordIndicator').selectedItem && document.getElementById('lstRecordIndicator').value == 2 
				&& document.getElementById('lstStatus').selectedItem && (document.getElementById('lstStatus').value == 1 
						|| document.getElementById('lstStatus').value == 9 || document.getElementById('lstStatus').value == 2)){
			document.getElementById('lstStatus').focus();
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertOnlyactiverecordisallowedforAddPending' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    	$('#lstStatus').chosen().trigger("liszt:activate");
				    document.getElementById('lstStatus').focus(); }
			});
			return false;
		}
		if(document.getElementById('lstRecordIndicator').value == 2 && document.getElementById('lstStatus').value !=0){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertOnlyactiverecordisallowedforAddPending' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    	$('#lstStatus').chosen().trigger("liszt:activate");
				    document.getElementById('lstStatus').focus(); }
			});
			return false;
		}
		if(document.getElementById('lstRecordIndicator').selectedItem && document.getElementById('lstRecordIndicator').value == -1 
				&& document.getElementById('lstStatus').value != 0){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertAdditionofonlyactiverecordisallowed' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    	$('#lstStatus').chosen().trigger("liszt:activate");
				    document.getElementById('lstStatus').focus(); }
			});
			return false;
		}
		fnSubmitForm("modifyContracts.html","frmContracts");
	}
}
function fnDelete(){
	if(fnValidate()){
		if (dbStatus == 9){
			$.msgBox({
			    title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertRecordhasalreadybeendeleted' javaScriptEscape='true' />",
			    type:"error"
			});			
			return false;
		}
		fnSubmitForm("deleteContracts.html","frmContracts");
	}
}
function fnApprove(){
	if(fnValidate()){
		fnSubmitForm("approveContracts.html","frmContracts");
	}
}
function fnReject(){
	if(fnValidate()){
	fnSubmitForm("rejectContracts.html","frmContracts");
	}
}
function checkBoxDisableYes(chkObj){
	var name = chkObj.id;
	document.getElementById(name).value="";
	document.getElementById(name).value="N";
}
function fnClearCheckBox(chkObj){
   document.getElementById(chkObj).value="";
   document.getElementById(chkObj).value="Y";
}
function checkBoxDisableNo(chkObj){
	   var name = chkObj.id;
	   document.getElementById(name).value="";
	   document.getElementById(name).value="Y";
}
function fnSubmitVT(){
	sessionStorage.removeItem("popup");
	var output=document.getElementById('lightcontent').innerHTML;
	sessionStorage.setItem("popup",output);
	fnSubmitForm("queryContracts.html","frmContracts");

}
function fnClearVisionOUC(){
	if(!stringHasValue(document.getElementById('txtVisionOUC').value)){
		document.getElementById('txtVisionOUCDesc').value = "";	
	}
}
function fnClearAoBackup(){
	if(!stringHasValue(document.getElementById('txtAoBackUp').value)){
		document.getElementById('txtAoBackUpName').value = "";	
	}
}
function fnClearVisionOUC(){
	if(!stringHasValue(document.getElementById('txtVisionOUC').value)){
		document.getElementById('txtVisionOUCDesc').value = "";	
	}
}
function fnContractSchedules(){
	var contractSequenceNumber = '';
	if(document.getElementById('txtContractSequenceNo')){
		contractSequenceNumber=document.getElementById('txtContractSequenceNo').value;
	}
	var queryString='';
	var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
	queryString=queryString+'contractSequenceNumber='+contractSequenceNumber;
	queryString=queryString+'&csrfPreventionSalt='+saltToken;
    if(ajx_req1){
	  	ajx_req1.abort();
   	}
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'contractsSchedules.html?'+queryString,
		 	 type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		 	beforeSend: function (){
	 	  		document.getElementById('dialog1').style.display='none';	
     		    showProgressBar();
 	      },complete: function (){
	          	hideProgressBar();
	        	document.getElementById('dialog1').style.display='block';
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
	        	var cenH=$('#center').parent().height();
				var tabH=220;
				var dataH=cenH - (tabH);
				buildScheduleDetailsDataT= $('#frmContractSchedule > #gridtableID').dataTable( {
					    "scrollY":"280px",
				 		"scrollCollapse": true,
				 		"paging": false,
				 		"searching": false,
				 		"info": false,
				 		"ordering": false,
				 		"destroy": false,
						"bAutoWidth": false,
				        "columns": [
				                  { width: "10%" },
				                  { width: "10%" },
				                  { width: "10%" },
				                  { width: "10%" },
				                  { width: "10%" },
				                  { width: "10%" },
				                  { width: "10%" },
				                  { width: "10%" },
				                  { width: "10%" }
				              ]
					     });		
	      },
		 	  success: function(output) {
		 		// if(output!=""){
				  if(output!="" && output!="0"){
				 	 $('#dialog1').html(output);
			      }else{
			 		 $('#dialog1').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/></p>');
			      }
	 			}
		  });
}

function fnContractTreasury(){
	var contractSequenceNumber = '';
	if(document.getElementById('txtContractSequenceNo')){
		contractSequenceNumber=document.getElementById('txtContractSequenceNo').value;
	}
	var queryString='';
	var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
	queryString=queryString+'contractSequenceNumber='+contractSequenceNumber;
	queryString=queryString+'&csrfPreventionSalt='+saltToken;
    if(ajx_req1){
	  	ajx_req1.abort();
   	}
    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'contractTreasury.html?'+queryString,
		 	 type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		 	beforeSend: function (){
	 	  		document.getElementById('dialog1').style.display='none';	
     		    showProgressBar();
 	      },complete: function (){
	          	hideProgressBar();
	        	document.getElementById('dialog1').style.display='block';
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
	        	var cenH=$('#center').parent().height();
				var tabH=220;
				var dataH=cenH - (tabH);
				buildScheduleDetailsDataT= $('#frmContractTreasury > #gridtableID').dataTable( {
					    "scrollY":"280px",
				 		"scrollCollapse": true,
				 		"paging": false,
				 		"searching": false,
				 		"info": false,
				 		"ordering": false,
				 		"destroy": false,
						"bAutoWidth": false,
				        "columns": [
				                  { width: "10%" },
				                  { width: "10%" },
				                  { width: "10%" },
				                  { width: "10%" },
				                  { width: "10%" },
				                  { width: "10%" },
				                  { width: "10%" },
				                  { width: "10%" },
				                  { width: "10%" },
				                  { width: "10%" },
				                  { width: "10%" },
				                  { width: "10%" },
				                  { width: "10%" },
				                  { width: "10%" }
				              ]
					     });		
	      },
		 	  success: function(output) {
			 	 if(output!="" && output!="0"){
				 	 $('#dialog1').html(output);
			      }else{
			 		 $('#dialog1').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/></p>');
			      }
	 			}
		  });
}

function fnContractLoans(){
	var contractSequenceNumber = '';
	if(document.getElementById('txtContractSequenceNo')){
		contractSequenceNumber=document.getElementById('txtContractSequenceNo').value;
	}
	var queryString='';
	var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
	queryString=queryString+'contractSequenceNumber='+contractSequenceNumber;
	queryString=queryString+'&csrfPreventionSalt='+saltToken;
    if(ajx_req1){
	  	ajx_req1.abort();
   	}
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'contractLoans.html?'+queryString,
		 	 type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		 	beforeSend: function (){
	 	  		document.getElementById('dialog1').style.display='none';	
     		    showProgressBar();
 	      },complete: function (){
	          	hideProgressBar();
	        	document.getElementById('dialog1').style.display='block';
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
	        	var cenH=$('#center').parent().height();
				var tabH=220;
				var dataH=cenH - (tabH);
				buildScheduleDetailsDataT= $('#frmContractLoans > #gridtableID').dataTable( {
					    "scrollY":"280px",
				 		"scrollCollapse": true,
				 		"paging": false,
				 		"searching": false,
				 		"info": false,
				 		"ordering": false,
				 		"destroy": false,
						"bAutoWidth": false,
				        "columns": [
				                  { width: "10%" },
				                  { width: "10%" },
				                  { width: "10%" },
				                  { width: "10%" },
				                  { width: "10%" },
				                  { width: "10%" },
				                  { width: "10%" }
				              ]
					     });		
	      },
		 	  success: function(output) {
			 	 if(output!="" && output!="0"){
				 	 $('#dialog1').html(output);
			      }else{
			 		 $('#dialog1').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/></p>');
			      }
	 			}
		  });
}

function fnContractsIssues(){
	var issueId = '';
	if(document.getElementById('txtIssueId')){
		issueId=document.getElementById('txtIssueId').value;
	}
	var queryString='';
	var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
	queryString=queryString+'issueId='+issueId;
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
    
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'contractsIssues.html?'+queryString,
		 	 type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		 	beforeSend: function (){
	 	  		document.getElementById('dialog1').style.display='none';	
     		    showProgressBar();
 	      },complete: function (){
	          	hideProgressBar();
	        	document.getElementById('dialog1').style.display='block';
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
				 	 $('#dialog1').html(output);
			      }else{
			 		 $('#dialog1').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/></p>');
			      }
	 			}
		  });
}

function fnContractLegs(){
	var contractSequenceNumber = '';
	if(document.getElementById('txtContractSequenceNo')){
		contractSequenceNumber=document.getElementById('txtContractSequenceNo').value;
	}
	var queryString='';
	var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
	queryString=queryString+'contractSequenceNumber='+contractSequenceNumber;
	queryString=queryString+'&csrfPreventionSalt='+saltToken;
    if(ajx_req1){
	  	ajx_req1.abort();
   	}

    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'contractsLegs.html?'+queryString,
		 	 type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		 	beforeSend: function (){
	 	  		document.getElementById('dialog1').style.display='none';	
     		    showProgressBar();
 	      },complete: function (){
	          	hideProgressBar();
	        	document.getElementById('dialog1').style.display='block';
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
				 	 $('#dialog1').html(output);
			      }else{
			 		 $('#dialog1').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/></p>');
			      }
	 			}
		  });
}

function fnContractExtras(){
	var contractSequenceNumber = '';
	if(document.getElementById('txtContractSequenceNo')){
		contractSequenceNumber=document.getElementById('txtContractSequenceNo').value;
	}
	var queryString='';
	var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
	queryString=queryString+'contractSequenceNumber='+contractSequenceNumber;
	queryString=queryString+'&csrfPreventionSalt='+saltToken;
    if(ajx_req1){
	  	ajx_req1.abort();
   	}
    
    
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'contractsExtras.html?'+queryString,
		 	 type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		 	 beforeSend: function (){
		 	  		document.getElementById('dialog1').style.display='none';	
         		    showProgressBar();
     	      },complete: function (){
		          	hideProgressBar();
		        	document.getElementById('dialog1').style.display='block';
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
				 	 $('#dialog1').html(output);
			      }else{
			 		 $('#dialog1').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/></p>');
			      }
	 			}
		  });
}


function fnContractOds(){
	var contractSequenceNumber = '';
	if(document.getElementById('txtContractSequenceNo')){
		contractSequenceNumber=document.getElementById('txtContractSequenceNo').value;
	}
	var queryString='';
	var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
	queryString=queryString+'contractSequenceNumber='+contractSequenceNumber;
	queryString=queryString+'&csrfPreventionSalt='+saltToken;
    if(ajx_req1){
	  	ajx_req1.abort();
   	}
  
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'contractsOds.html?'+queryString,
		 	 type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		 	beforeSend: function (){
	 	  		document.getElementById('dialog1').style.display='none';	
     		    showProgressBar();
 	      },complete: function (){
	          	hideProgressBar();
	        	document.getElementById('dialog1').style.display='block';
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
	        	var cenH=$('#center').parent().height();
				var tabH=220;
				var dataH=cenH - (tabH);
				buildScheduleDetailsDataT= $('#frmContractsOds > #gridtableID').dataTable( {
					    "scrollY":"280px",
				 		"scrollCollapse": true,
				 		"paging": false,
				 		"searching": false,
				 		"info": false,
				 		"ordering": false,
				 		"destroy": false,
						"bAutoWidth": false,
				        "columns": [
				                  { width: "10%" },
				                  { width: "10%" },
				                  { width: "10%" },
				                  { width: "10%" },
				                  { width: "10%" },
				                  { width: "10%" }
				              ]
					     });		
	      },
		 	  success: function(output) {
			 	 if(output!="" && output!="0"){
				 	 $('#dialog1').html(output);
			      }else{
			 		 $('#dialog1').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/></p>');
			      }
	 			}
		  });
}

function fnContractDpd(){
	var contractSequenceNumber = '';
	if(document.getElementById('txtContractSequenceNo')){
		contractSequenceNumber=document.getElementById('txtContractSequenceNo').value;
	}
	var queryString='';
	
    var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
	queryString=queryString+'contractSequenceNumber='+contractSequenceNumber;
	queryString=queryString+'&csrfPreventionSalt='+saltToken;
    if(ajx_req1){
	  	ajx_req1.abort();
   	}
   
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'contractsDpd.html?'+queryString,
		 	 type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		 	beforeSend: function (){
	 	  		document.getElementById('dialog1').style.display='none';	
     		    showProgressBar();
 	      },complete: function (){
	          	hideProgressBar();
	        	document.getElementById('dialog1').style.display='block';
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
	        	var cenH=$('#center').parent().height();
				var tabH=220;
				var dataH=cenH - (tabH);
				buildScheduleDetailsDataT= $('#frmContractsDpd > #gridtableID').dataTable( {
					    "scrollY":"280px",
				 		"scrollCollapse": true,
				 		"paging": false,
				 		"searching": false,
				 		"info": false,
				 		"ordering": false,
				 		"destroy": false,
						"bAutoWidth": false,
				        "columns": [
				                  { width: "10%" },
				                  { width: "10%" },
				                  { width: "10%" },
				                  { width: "10%" },
				                  { width: "10%" },
				                  { width: "15%" },
				                  { width: "10%" },
				                  { width: "10%" },
				                  { width: "10%" }
				              ]
					     });		
	      },
		 	  success: function(output) {
			 	 if(output!="" && output!="0"){
				 	 $('#dialog1').html(output);
			      }else{
			 		 $('#dialog1').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/></p>');
			      }
	 			}
		  });
}
function fnClearPrincipalGl(){
	if(!stringHasValue($('#txtPrincipalGl').val()))
		$('#txtPrincipalGlDesc').val("");
}
function fnClearCustomerId(){
	if(!stringHasValue($('#txtCustomerId').val()))
		$('#txtCustomerName').val("");
}
function fnClearAccountOfficer(){
	if(!stringHasValue($('#txtAccountOfficer').val()))
		$('#txtAccountOfficerName').val("");
}

$(document).ready(function() {
     if($('#txtActionType').val() == 'QueryResults'){
		 if(stringHasValue($('#issueIdTmp').val())){
			 document.getElementById('tdIssues').style.display = 'inline-block';
			 document.getElementById('tdTreasury').style.display = 'inline-block';
		 }
		 if($('#extrasCountTmp').val() > '0'){
			 document.getElementById('tdExtras').style.display = 'inline-block';
		  }
		 if($('#legsCountTmp').val() > '0'){
			 document.getElementById('tdLegs').style.display = 'inline-block';
		  }
		 if($('#loansCountTmp').val() > '0'){
			 document.getElementById('tdLoans').style.display = 'inline-block';
		  }
		 if($('#schedulesCountTmp').val() > '0'){
			 document.getElementById('tdSchedules').style.display = 'inline-block';
		  }
		 if($('#dpdCountTmp').val() > '0'){
			 document.getElementById('tdDPD').style.display = 'inline-block';
		  }
		 if($('#doCountTmp').val() > '0'){
			 document.getElementById('tdOD').style.display = 'inline-block';
		  }
     }
     if(stringHasValue($('#txtPrincipalAmt').val())){
	     var amt = $('#txtPrincipalAmt').val();
	     amt = parseFloat(amt).toFixed(2);
	     $('#txtPrincipalAmt').val(commaSeparateNumber(amt));
     }
     
    var cenH=$('#center').parent().height();
 	var mvH=0;
 	if($('#divMakerVerifierInner').length>0){
 		mvH=$('#divMakerVerifierInner').height();
 	}
 	var dataH=cenH - mvH+"px";
 	$('#mainDiv').css('height',dataH);
});
function commaSeparateNumber(nStr){
    nStr += '';
	x = nStr.split('.');
	x1 = x[0];
	x2 = x.length > 1 ? '.' + x[1] : '';
	var rgx = /(\d+)(\d{3})/;
	while (rgx.test(x1)) {
		x1 = x1.replace(rgx, '$1' + ',' + '$2');
	}
	return x1 + x2;
    
}
</script>
<div id="mainDiv">
<form  action="post" name="frmContracts" id="frmContracts">
<input type="hidden" id="popup" name="popup"/>
<input type="hidden" id="idPreviousActionType" name="previousActionType"/>
<input type="hidden" id="extrasCountTmp" name="extrasCountTmp" value="<%=contractsVb.getExtrasCount()%>"/>
<input type="hidden" id="legsCountTmp" name="legsCountTmp" value="<%=contractsVb.getLegsCount()%>"/>
<input type="hidden" id="loansCountTmp" name="loansCountTmp" value="<%=contractsVb.getLoansCount()%>"/>
<input type="hidden" id="schedulesCountTmp" name="schedulesCountTmp" value="<%=contractsVb.getSchedulesCount()%>"/>
<input type="hidden" id="dpdCountTmp" name="dpdCountTmp" value="<%=contractsVb.getDpdCount()%>"/>
<input type="hidden" id="doCountTmp" name="doCountTmp" value="<%=contractsVb.getDoCount()%>"/>
<input type="hidden" id="issueIdTmp" value="<%=contractsVb.getIssueId()%>"/>
<input type="hidden" id="txtActionType" name="txtActionType" value="<%=actionType%>"/>
<input type="hidden" name="dateCreation" value="<%=contractsVb.getDateCreation()%>"/>
<input type="hidden" name="dateLastModified" value="<%=contractsVb.getDateLastModified()%>"/>
<input type="hidden" name="maker" value="<%=contractsVb.getMaker()%>"/>
<input type="hidden" name="verifier" value="<%=contractsVb.getVerifier()%>"/>
<input type="hidden" name="csrfPreventionSalt" id="txtCsrfPreventionSalt" value="<c:out value='${csrfPreventionSalt}'/>"/>
<table border="0"  id="tableID"  width="100%" cellpadding="0" cellspacing="1">
<tbody>
	<tr>
		<td nowrap><message:message code="recordIndicator" /></td>
		<td >
	       <select  name="recordIndicator" id="lstRecordIndicator" style="width:270px;" class='chosen-select'>
	       <option value="-1"><message:message code="select" /></option>
	       <% for (Ctr = 0; Ctr < recordIAC.size(); Ctr++){
				vObjNumTab = (NumSubTabVb) recordIAC.get(Ctr);
				if (contractsVb.getRecordIndicator()== vObjNumTab.getNumSubTab()){%>
				<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
				<%}else{%>
				<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
				<%}}%>
				</select>
		</td>
	</tr>
	<tr>
		<td id="tdID" nowrap><message:message code="status" /></td>
		<td id="tdID">
				<select  name="status" id="lstStatus" style="width:270px;" class='chosen-select'>
				<option value="-1"><message:message code="select" /></option>
				<% for (Ctr = 0; Ctr < statusAC.size(); Ctr++){
					vObjNumTab = (NumSubTabVb) statusAC.get(Ctr);
					if (contractsVb.getStatus()== vObjNumTab.getNumSubTab()){%>
						<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
					<%}else{%>
						<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
					<%}}%>
				</select>
		</td>
		
		<td id="tdID" nowrap><message:message code="contractStatus" /></td>
		<td id="tdID">
				<select  name="contractStatus" id="lstContractStatus" style="width:391px;" class='chosen-select'>
				<option value="-1"><message:message code="select" /></option>
				<% for (Ctr = 0; Ctr < contractStatusAC.size(); Ctr++){
					vObjNumTab = (NumSubTabVb) contractStatusAC.get(Ctr);
					if (contractsVb.getContractStatus()== vObjNumTab.getNumSubTab()){%>
						<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
					<%}else{%>
						<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
					<%}}%>
				</select>
		</td>
	</tr>
	<tr>
		<td nowrap="" id="tdID"><message:message code="country" /></td>
		 <td id="tdID">
			<input type="text" style="width: 262px;text-transform: uppercase" autocomplete="off" size="25" 
			onblur="fnEnterOnlyAlpha(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterOnlyAlpha(event,this);"
			maxlength="2" value="<%=contractsVb.getCountry()%>" id="txtCountry" name="country" class=" x-form-text x-form-field">
			<img src="resources/themes/images/nav_screen_23.png" id="imgCountry" class="magimg" onclick="fnCountryLeBook('txtCountry', 'txtLeBook', '', '<message:message code='countryLEBook' />')" />

		</td>
		<td nowrap="" id="tdID"><message:message code="leBook" /></td>
		 <td id="tdID">
			<input type="text" style="width: 383px;text-transform: uppercase" autocomplete="off" size="25" 
			onkeypress="return blockNonNumbers(this, event, false, false);" onKeyUp="blockNonNumbers(this, event, false, false);" 
			maxlength="2" value="<%=contractsVb.getLeBook()%>" id="txtLeBook" name="leBook" class=" x-form-text x-form-field">
			<img src="resources/themes/images/nav_screen_23.png" id="imgLeBook" class="magimg" onclick="fnCountryLeBook('txtCountry', 'txtLeBook', '', '<message:message code='countryLEBook' />')" />
		</td>
	</tr>
	<tr>
	<td nowrap="" id="tdID"><message:message code="contractSequenceNo" />&nbsp;<span style="color:red;">*</span></td>
		 <td id="tdID">
			<input type="text" style="width: 262px;text-align: right;" 
			autocomplete="off"  size="25" onkeypress="return blockNonNumbers(this, event, false, false);" onKeyUp="blockNonNumbers(this, event, false, false);"
			maxlength="12" value="<%=contractsVb.getContractSequenceNumber()%>" id="txtContractSequenceNo" name="contractSequenceNumber" class=" x-form-text x-form-field">
		</td>
			
			<td nowrap="" id="tdContractId"><message:message code="contractId" /></td>
				<td id="tdID">
					<input type="text" onblur="fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" 
					style="width: 383px;text-transform: uppercase" autocomplete="off" size="25" 
					maxlength="20" value="<%=contractsVb.getContractId()%>" id="txtContractId" name="contractId" class=" x-form-text x-form-field">
				</td>
	</tr>
	<tr>
		<td nowrap="" id="tdID"><message:message code="customerId" /></td>
		<td id="tdID">
			<input type="text" style="width: 262px;text-transform: uppercase" 
			 onblur="fnEnterAlphaNumber(event, this);fnClearCustomerId()" onkeypress="return fnEnterAlphaNumber(event, this);"  
             maxlength="14" autocomplete="off" size="20" class=" x-form-text x-form-field" value="<%=contractsVb.getCustomerId()%>" name="customerId" id="txtCustomerId">
			<img src="resources/themes/images/nav_screen_23.png" id="imgCustomerId" readonly="readonly" class="magimg" onclick="fnCustomers('txtCustomerId','txtCustomerName','txtCountry','txtLeBook','<message:message code='customerId' />')"/>
		</td>
		<td nowrap="" id="tdID"><message:message code="name" /></td>
		 <td id="tdID">
			<input type="text" style="width: 383px;text-transform: uppercase" autocomplete="off" size="25" readonly="readonly" 
			maxlength="80" value="<%=contractsVb.getCustomerIdDesc()%>" id="txtCustomerName" name="customerIdDesc" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>	
		<td id="tdID" nowrap><message:message code="recordType" /></td>
		<td id="tdID">			
				<select  name="recordType" id="lstRecordType" style="width:270px;" class='chosen-select'>
				<option value="-1"><message:message code="select"/></option>
				<% for (Ctr = 0; Ctr < recordTypeAC .size(); Ctr++){
					vObjNumTab = (NumSubTabVb) recordTypeAC .get(Ctr);
				if (contractsVb.getRecordType()== vObjNumTab.getNumSubTab()){%>
						<option Selected value = "<%=vObjNumTab.getNumSubTab()%>"><%=vObjNumTab.getDescription().trim()%></option>
					<%}else{%>
						<option value = "<%=vObjNumTab.getNumSubTab()%>" ><%=vObjNumTab.getDescription().trim()%></option>
					<%}}%>
				</select>
		</td>
		<td nowrap="" id="tdID"><message:message code="sourceId" /></td>
		<td id="tdID">
				<select  name="sourceId" id="lstSourceId" style="width:391px;" class='chosen-select'>
				<option value="-1"><message:message code="select"/></option>
				<% for (Ctr = 0; Ctr < sourceIdAC.size(); Ctr++){
					vObjNumTab = (NumSubTabVb) sourceIdAC.get(Ctr);
					if (contractsVb.getSourceId()== vObjNumTab.getNumSubTab()){%>
						<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" > <%=vObjNumTab.getDescription().trim()%></option>
					<%}else{%>
						<option value = "<%=vObjNumTab.getNumSubTab()%>" ><%=vObjNumTab.getDescription().trim()%></option>
					<%}}%>
				</select>
		</td>
	</tr>
	<tr>	
	<td nowrap="" id="tdID"><message:message code="principalGL" /></td>
		 <td id="tdID">
			<input type="text" style="width: 262px;text-transform: uppercase" autocomplete="off" size="25" 
			onblur="fnEnterAlphaNumber(event, this);fnClearPrincipalGl()" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
			maxlength="12" value="<%=contractsVb.getPrincipalGl()%>" id="txtPrincipalGl" name="principalGl" class=" x-form-text x-form-field">
			<img src="resources/themes/images/nav_screen_23.png" class="magimg" onclick="fnGlCodes('txtPrincipalGl', 'txtPrincipalGlDesc', 'txtCountry', 'txtLeBook','<message:message code='principalGL' />')"/>
		</td>
	<td id="tdID"><message:message code="description" /></td>
		 <td id="tdID">
			<input type="text" onkeypress="return fnEnterAlphaNumber(event, this);" maxlength="45" style="width: 383px;" autocomplete="off" size="20" 
			class=" x-form-text x-form-field" value="<%=contractsVb.getPrincipalGlDesc()%>" name="principalGlDesc" id="txtPrincipalGlDesc" readonly="readonly">
		</td>
	</tr>
	<tr>	
	<td id="tdID"><message:message code="glEnrichId" /></td>
			 <td id="tdID">
			<input type="text"  onblur="return fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);"   
			maxlength="4" style="width: 262px; text-transform: uppercase" autocomplete="off" size="20" 
			class=" x-form-text x-form-field" value="<%=contractsVb.getGlEnrichId()%>" name="glEnrichId" id="txtGLEnrichId">
		</td>
			<td nowrap="" id="tdID"><message:message code="poolCode" /></td>
		 <td id="tdID">
			<input type="text" style="width: 383px;text-transform: uppercase" autocomplete="off" size="25" 
			onblur="fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
			maxlength="6" value="<%=contractsVb.getPoolCode()%>" id="txtPoolCode" name="poolCode" class=" x-form-text x-form-field">
			<img src="resources/themes/images/nav_screen_23.png" class="magimg" onclick="fnPoolCodes('txtPoolCode','','txtCountry','txtLeBook','<message:message code='poolCodes' />')"/>
		</td>
	</tr>
	<tr>
	<td nowrap id="tdID"><message:message code="misCurrencyMIS" /></td>
	<td id="tdID">
		<input type="text" onblur="fnEnterOnlyAlpha(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterOnlyAlpha(event, this);" maxlength="3"
			style="width: 262px;text-transform: uppercase" autocomplete="off" size="20" class=" x-form-text x-form-field" value="<%=contractsVb.getMisCurrency()%>" 
			name="misCurrency" id="txtMisCurrency">
			<img src="resources/themes/images/nav_screen_23.png" id="imgGlEnrichId" class="magimg" onclick="fnCurrency('txtMisCurrency','','<message:message code='misCurrencyMIS' />')" />
			</td>
		<td nowrap="" id="tdID"><message:message code="visionSBU" /></td>
		<td id="tdID">
			<select  name="visionSbu" id="lstVisionSbu" style="width:391px;" class='chosen-select'>
			<option value="-1"><message:message code="select" /></option>
			<% for (Ctr = 0; Ctr < visionSbuAC.size(); Ctr++){
				vObjAlphaTab = (AlphaSubTabVb) visionSbuAC.get(Ctr);
				if (contractsVb.getVisionSbu().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
					<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}else{%>
					<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}}%>
			</select>
		</td>
	</tr>
<tr>	
		<td nowrap="" id="tdID"><message:message code="visionOUC" /></td>
		<td id="tdID">
			<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="visionOuc" style="width: 262px;text-transform: uppercase"" 
			maxlength="20" id="txtVisionOUC" value="<%=contractsVb.getVisionOuc()%>" 
			onkeypress="return fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onBlur="fnEnterAlphaNumber(event, this);fnClearVisionOUC()">
			<img src="images/nav_screen_23.png" id="imgtxtVisionOuc" class="magimg" onclick="fnVisionOuc('txtVisionOUC','txtVisionOUCDesc','txtCountry','txtLeBook', '<message:message code='visionOuc'/>')"/>
		</td>
		<td nowrap="" id="tdID"><message:message code="description" /></td>
		 <td id="tdID">
			<input type="text" style="width: 383px;" autocomplete="off" size="25"  
			maxlength="45"  value="<%=contractsVb.getVisionOucDesc()%>" readonly="readonly" id="txtVisionOUCDesc" name="visionOUCDesc" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>
		<td nowrap="" id="tdID"><message:message code="accountOfficer" /></td>
		 <td id="tdID">
			<input type="text" onblur="fnEnterAlphaNumber(event, this);fnClearAccountOfficer()" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);"style="width: 262px;text-transform: uppercase" 
			autocomplete="off" maxlength="15" size="20" class=" x-form-text x-form-field" value="<%=contractsVb.getAccountOfficer()%>" id="txtAccountOfficer" name="accountOfficer">
			<img src="resources/themes/images/nav_screen_23.png" id="imgTxtAccountOfficer" class="magimg" onclick="fnAccountOfficer('txtAccountOfficer', 'txtAccountOfficerName', 'txtCountry', 'txtLeBook', '<message:message code='accountOfficer' />')"/>
		</td>
		<td nowrap="" id="tdID"><message:message code="name" /></td>
		 <td id="tdID">
			<input type="text" style="width: 383px;text-transform: uppercase;" autocomplete="off" size="25" 
			maxlength="45" value="<%=contractsVb.getAccountOfficerDesc()%>" readonly="readonly" id="txtAccountOfficerName" name="accountOfficerDesc" class=" x-form-text x-form-field">
		</td>
	</tr>
	 	<tr>	
		<td nowrap="" id="tdID"><message:message code="dealType" /></td>
		 <td id="tdID">
			<input type="text" style="width: 262px;text-transform: uppercase" autocomplete="off" size="25" 
			onblur="return fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);"  
			maxlength="20" value="<%=contractsVb.getDealType()%>"
			 id="txtDealType" name="dealType" class=" x-form-text x-form-field"/>
		</td>
		<td nowrap="" id="tdID"><message:message code="subDealType" /></td>
		 <td id="tdID">
			<input type="text" style="width:383px;text-transform: uppercase;" autocomplete="off" size="25" 
			onblur="return fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);"  
			maxlength="40"  id="txtDealSubType" value="<%=contractsVb.getDealSubType()%>"
			 name="DealSubType" class=" x-form-text x-form-field"/>
		</td>
	</tr>
		<tr>	
		<td nowrap="" id="tdID"><message:message code="startDate" /></td>
		  <td id="tdID">
			<input class=" x-form-text x-form-field" type="text"  autocomplete="off" style="width: 262px;background-color:white" value="<%=contractsVb.getStartDate()%>"
			 name="startDate" id="txtStartDate" readonly="readonly" maxlength=10>
		</td>
		<td nowrap="" id="tdID"><message:message code="maturityDate" /></td>
		  <td id="tdID">
			<input class=" x-form-text x-form-field" type="text"  autocomplete="off" style="width: 383px;background-color:white" value="<%=contractsVb.getMaturityDate()%>"
			 name="maturityDate" id="txtMaturityDate" readonly="readonly" maxlength=10>
		</td>
	</tr>
	<tr>
			<td nowrap="" id="tdID"><message:message code="daysStartMat" /></td>
				<td id="tdID"><input type="text" style="width: 262px;text-align: right;"
					autocomplete="off" size="25" maxlength="5"
					onkeypress="return blockNonNumbers(this, event, false, false);" onKeyUp="blockNonNumbers(this, event, false, false);"
					value="<%=contractsVb.getDaysStartMat()%>" id="txtDaysStartMatStart"
				    name="daysStartMat" class=" x-form-text x-form-field">
			</td>
			<td nowrap="" id="tdID"><message:message code="daysRemainingMat" /></td>
				<td id="tdID"><input type="text" style="width: 383px;text-align: right;"
					autocomplete="off" size="25" maxlength="5"
					onkeypress="return blockNonNumbers(this, event, false, false);" onKeyUp="blockNonNumbers(this, event, false, false);"
					value="<%=contractsVb.getDaysRemainingMat()%>" id="txtDaysStartMatEnd"
				    name="daysRemainingMat" class=" x-form-text x-form-field">
			</td>
		</tr>
	<tr>
	<td nowrap id="tdID"><message:message code="interestRate" /></td>
		 <td id="tdID">
			<input class=" x-form-text x-form-field" type="text" autocomplete="off" name="interestRate" style="width: 262px;text-align: right;"  
			maxlength="7" id="txtInterestRate"  value="<%=contractsVb.getInterestRate()!=null?contractsVb.getInterestRate():""%>" onKeyUp="extractNumber(this,4,2,true);addZeroDecimal(this)" 
			onblur="extractNumber(this,4,2,true);fnAddComma(this, 2);"onkeypress="return blockNonNumbers(this, event, true, false);" >
			
		</td> 
		<td nowrap id="tdID"><message:message code="costOfFundsRate" /></td>
		 <td id="tdID">
			<input type="text" style="width: 383px;text-align: right;" autocomplete="off" size="25"
			onkeypress="return blockNonNumbers(this, event, true, false);" onblur="extractNumber(this,4,2,true);fnAddComma(this, 2);"
			onfocus="replaceingComma(event);" onBlur="extractNumber(this,2,2,true);fnAddComma(this, 2);" onKeyUp="extractNumber(this,4,2,true);blockNonNumbers(this, event, true, false);"
			maxlength="7" value="<%=contractsVb.getCostOfFundsRate()!=null?contractsVb.getCostOfFundsRate():""%>" id="txtCostOfFundsRate" name="costOfFundsRate" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>
			<td nowrap="" id="tdID"><message:message code="issueId" /></td>
			 <td id="tdID">
				<input type="text" style="width: 262px;text-transform: uppercase;" autocomplete="off" 
				size="25" onblur="fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
				maxlength="15" value="<%=contractsVb.getIssueId()!=null?contractsVb.getIssueId():""%>" id="txtIssueId" name="issueId" class=" x-form-text x-form-field">
				<img src="resources/themes/images/nav_screen_23.png" id="imgTxtIssueId" class="magimg" onclick="fnContractIssue('txtIssueId','','', '<message:message code='issueId' />')"/>
			</td>
			
				<td nowrap="" id="tdID"><message:message code="accrualStatus"/></td>
		<td id="tdID">
				<select  name="accrualStatus" id="lstAccrualStatus" style="width:391px;" class='chosen-select'>
				<option value="-1"><message:message code="select" /></option>
				<% for (Ctr = 0; Ctr < accrualStatusAC.size(); Ctr++){
					vObjNumTab = (NumSubTabVb) accrualStatusAC.get(Ctr);
					if (contractsVb.getAccrualStatus()== vObjNumTab.getNumSubTab()){%>
						<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
					<%}else{%>
						<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
					<%}}%>
				</select>
		</td>
			</tr>
<tr>	
		<td nowrap="" id="tdID"><message:message code="settlementDate" /></td>
		  <td id="tdID">
			<input class=" x-form-text x-form-field" type="text" readonly="readonly"  autocomplete="off" style="width: 262px;background-color:white" value="<%=contractsVb.getSettlementDate()%>"
			 name="settlementDate" id="txtSettlementDate" maxlength=10>
		</td>
		<td nowrap id="tdID"><message:message code="principalAmount" /></td>
		 <td id="tdID">
			<input type="text" style="width: 383px;text-align: right;" autocomplete="off" size="25" 
			onkeypress="return blockNonNumbers(this, event, true, true);" onblur="extractNumber(this,17,2,true);fnAddComma(this, 2);"
			onfocus="replaceingComma(event);"
			onKeyUp="extractNumber(this,17,2,true);blockNonNumbers(this, event, true, false);"
			maxlength="23" value="<%=contractsVb.getPrincipalAmt()!=null?contractsVb.getPrincipalAmt():""%>" id="txtPrincipalAmt" name="principalAmt" class=" x-form-text x-form-field">
		</td>
	</tr>
</table>
<div style="padding-top:30px;" id="buttonTable">
	 <div id="navcontainer">
	 	 <table style="width: 100%;" cellpadding="5" cellspacing="5">
	 		<tr>
			<td style="padding-right: 35px; display:none;" id="tdIssues"><a style="width: 35px" href="#" class="button add" title="<message:message code="issues" />" onclick="fnContractsIssues()"><message:message code="issues" /></a></td>
			<td style="padding-right: 35px; display:none;" id="tdTreasury"><a style="width: 45px" href="#" class="button add" title="<message:message code="treasury" />" onclick="fnContractTreasury()"><message:message code="treasury" /></a></td>
			<td style="padding-right: 35px; display:none;" id="tdExtras"><a  style="width: 35px" href="#" class="button add" title="<message:message code="extras" />" onclick="fnContractExtras()"><message:message code="extras" /></a></td>
			<td style="padding-right: 35px; display:none;" id="tdLegs"><a href="#" class="button add" title="<message:message code="legs" />" onclick="fnContractLegs()"><message:message code="legs" /></a></td>			
			<td style="padding-right: 35px; display:none;" id="tdSchedules"><a style="width: 50px" href="#" class="button add" title="<message:message code="schedules" />" onclick="fnContractSchedules()"><message:message code="schedules" /></a></td>
			<td style="padding-right: 35px; display:none;" id="tdLegs"><a href="#" class="button add" title="<message:message code="legs" />" onclick="fnContractLegs()"><message:message code="legs" /></a></td>
			<td style="padding-right: 35px; display:none;" id="tdOD"><a href="#" class="button add" title="<message:message code="oD" />" onclick="fnContractOds()"><message:message code="oD" /></a></td>
			<td style="padding-right: 35px; display:none;" id="tdLoans"><a href="#" class="button add" title="<message:message code="loans" />" onclick="fnContractLoans()"><message:message code="loans" /></a></td>
			<td style="padding-right: 35px; display:none;" id="tdDPD"><a href="#" class="button add" title="<message:message code="dPD" />" onclick="fnContractDpd()"><message:message code="dPD" /></a></td>
		</tr>
	</table>
	 </div> 
</div>
	<% if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length() > 0){
		if("F".equalsIgnoreCase(strSeverity)){%>
			<script>
			actionType = '<%=ValidationUtil.isValid(contractsVb.getPreviousActionType())? contractsVb.getPreviousActionType() : actionType%>';
			<%if(exceptionCode.getErrorCode()==16){%>
				actionType = 'Delete';
			<%}%>
			showAlert("<message:message code='error' javaScriptEscape='true' />", "<%=strResult%>", "error", '');			
			</script>	
	<%}else if("S".equalsIgnoreCase(strSeverity)){%>
			<script>
				$.msgBox({
				    title:"<message:message code='success' javaScriptEscape='true'/>",
				    content:"<%=strResult%>"
				});
				var limit = document.frmContracts.elements.length;
				for (i=0;i<limit;i++) {
					document.frmContracts.elements[i].disabled = true;
				}
			</script>
	<%}}%>
	<% if(!"Clear".equalsIgnoreCase(actionType) && ("S".equalsIgnoreCase(strSeverity))){%>
	<script type="text/javascript">
		disableKeyFields(true);
	</script>
	<% }%>
	<script type="text/javascript">
	$(function() {
		$('#txtStartDate').datepick();
		$('#txtMaturityDate').datepick();
		$('#txtSettlementDate').datepick();
	});
	fnUpdateRestrication();
	document.getElementById('idPreviousActionType').value = actionType;
</script>
</form>
</div>
<%if (actionType.equals("Clear") != true && (strSeverity == "S" || strSeverity == "")) {%>
 	<div width="100%" id="divMakerVerifier1">
		<div id="divMakerVerifierInner">
				<table border="0"  cellpadding="0" cellspacing="0"  id="makerTable1" width="98%">
					<tr style="background-color: #C9D8EB;">
						<td nowrap width="43.3%" style="padding-left:10px;padding-top:3px;padding-bottom:3px;">
							<b><message:message code="maker"/>&nbsp;&nbsp;&nbsp;:&nbsp;&nbsp;</b>
							<% if (contractsVb.getMaker() != 0){%> <%=contractsVb.getMaker()%> 
							<input type="hidden" name="htxtmainverifier" value="<%=contractsVb.getMaker()%>"/><%}%>					
						</td>
						<td nowrap width="33.3%" style="padding-top:3px;padding-bottom:3px;">
							<b><message:message code="name"/>&nbsp;:&nbsp;&nbsp;</b>
							<% if (contractsVb.getMaker() != 0){%> <%=contractsVb.getMakerName()%> <%}%>
							<input type="hidden" name="makerName" value="<%=contractsVb.getMakerName()%>"/>
						</td>
						<td nowrap style="float: right;padding-top:3px;padding-bottom:3px; padding-right: 10px;">
							<div style="width:190px;text-align: left;">
								<b><message:message code="dateCreated"/>&nbsp;&nbsp;:&nbsp;&nbsp;</b>
								<%=contractsVb.getDateCreation()%>
								<input type="hidden" name="dateCreation" value="<%=contractsVb.getDateCreation()%>"/>
							</div>
						</td>
					</tr>
			</table>
			<table border="0"  cellpadding="0" cellspacing="0"  id="makerTable1" width="98%">
					<tr style="background-color: #C9D8EB;">
					<td nowrap width="43.3%" style="padding-left:10px;padding-top:3px;padding-bottom:3px;">
						<b><message:message code="verifier" />&nbsp;:&nbsp;&nbsp;</b>
						<%if (contractsVb.getVerifier() != 0){%> <%=contractsVb.getVerifier()%> 
						<input type="hidden" name="htxtmainverifier" value="<%=contractsVb.getVerifier()%>"/><%}%>					
					</td>
					<td nowrap width="33.3%" style="padding-top:3px;padding-bottom:3px;">
						<b><message:message code="name" />&nbsp;:&nbsp;&nbsp;</b>
						<% if (contractsVb.getVerifier() != 0){%> <%=contractsVb.getVerifierName()%> <%}%>
						<input type="hidden" name="verifierName" value="<%=contractsVb.getVerifierName()%>"/>
					</td>
					<td nowrap style="float: right;padding-top:3px;padding-bottom:3px; padding-right: 10px;">
						<div style="width:190px;text-align: left;">
							<b><message:message code="dateModified" />&nbsp;:&nbsp;&nbsp;</b>
							<%=contractsVb.getDateLastModified()%>
							<input type="hidden" name="dateLastModified" value="<%=contractsVb.getDateLastModified()%>"/>
						</div>
					</td>
					</tr>
			</table>
		</div>
  </div>
  <%}%>
<div id="lightcontentreview" class="white_overlaycontentreview">
		<div class="wowwindow-controlbar">	
			<div onclick="lightclosereview();"  title="<message:message code="clickToClose"/>"style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
			<span class="wowwindow-title"><message:message code="review" /></span>
		</div>
		
		<div class="slidingDivreview" style="display: block;background-color:#000;height:500px;width:560px;">
		
		</div>
	</div>
	<div id="fadecontentreview" class="black_overlaycontentreview"></div>
	
	
<div id="lightcontent" class="white_overlaycontent">
	<div class="wowwindow-controlbar">
		<div onclick="lightclose();" title="<message:message code="clickToClose"/>" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
		<div id="show_hide" title="<message:message code="clickToMinimize"/>" style="margin-top:5px;cursor:pointer;" class="x-tool x-tool-toggle "></div>
		<span class="wowwindow-title"><message:message code="contractsQuery" /></span>
	</div>
	<div class="slidingDiv" style="display: block;background-color:#000;height:500px;width:560px;">
	</div>
</div>
<div id="fadecontent" class="black_overlaycontent"></div>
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
<div id="Popupdiv" style="background-color: white"></div>
<div id="dialog1" class="white_overlaycontentdialog1">
	<div class="wowwindow-controlbar">
		<div onclick="lightclose();" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
		<div id="show_hide" style="margin-top:5px;cursor:pointer;" ></div>
		<span class="wowwindow-title"><message:message code="contractsQuery" /></span>
	</div>
	<div class="slidingDivdialog1" style="display: block;background-color:#000;">
	</div>
</div>
<div id="fadecontentdialog1" class="black_overlaycontentdialog1" style="background-color: #000;opacity: 0.2;position: absolute;"></div>
 <style>
#dialog1{
    background-color: #FFFFFF;
    display: none;
    height: auto;
    position: absolute;
    top: 18px;
    width: 95%;
    z-index: 25;
    border-right:3px solid #005a89;
    border-left:3px solid #005a89;
    border-bottom:3px solid #005a89;
 	border-top:none;
 	left:1.7%;
 	overflow: auto;
 	    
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