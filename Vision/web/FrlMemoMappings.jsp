<%@page import="com.itextpdf.text.log.SysoLogger"%>
<%@page import="javax.swing.text.Document"%>
<%@page import="com.vision.util.ValidationUtil"%>
<%@include file="taglib_includes.jsp" %>
<%@include file="MagnifierFunction.jsp"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@page import="com.vision.wb.FrlMemoMappingsWb"%>
<%@page import="com.vision.wb.VisionVariablesWb"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.vb.FrlMemoMappingsVb"%>
<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<script type="text/javascript" src="js/StringUtils.js"></script>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<%	/* JSP Variables Initialisation */
  	String actionType = "Clear";
  	String strMakerName       = "";
  	String strResult = "";
  	String strSeverity = "S";
  	int Ctr =0;
	String strVerifierName    = "";
	ExceptionCode exceptionCode = null;
	FrlMemoMappingsVb frlMemoMappingsVb = null;
	NumSubTabVb vObjNumTab   = null;
	AlphaSubTabVb vObjAlphaTab = null;
	ArrayList statusArrayC = null;
	ArrayList recordIArrayC = null;
	ArrayList balTypeAC= null;
	ArrayList sourceBalTypeAC= null;
	ArrayList cbOrgCodeAC= null;
	ArrayList cbEconomicActAC= null;
	ArrayList sourceIdAC= null;
	ArrayList issueCategoryAC= null;
	ArrayList issueTypeAC= null;
	ArrayList issuePortfolioTypeAC= null;
	ArrayList quotedUnquotedAC= null;
	ArrayList issueGovtNonGovtAC= null;
	ArrayList issueMarketTypeAC= null;
	ArrayList fixedFolatingIndAC= null;
	ArrayList optionTypeAC= null;
	ArrayList putCalIndiAC= null;
	ArrayList hedgeTradingAC= null;
	ArrayList portfolioTypeAC= null;
	ArrayList contractAttribute1AC= null;
	ArrayList contractAttribute2AC= null;
	ArrayList contractAttribute3AC= null;
	ArrayList productAttributeLevelsAC= null;
	ArrayList currencyOperandAC= null;
	ArrayList domicleOperandAC= null;
	ArrayList nationalityOperandAC= null;
	ArrayList residencyOperandAC= null;
	ArrayList cbOrgCode1AC= null;
	ArrayList cbOrgCode2AC= null;
	ArrayList cbOrgCode3AC= null;
	HttpSession httpses = request.getSession();
	int queryPopupLength = -1;
	if(session.getAttribute("QueryPopupResult")!=null){
		String listResult =(String) session.getAttribute("QueryPopupResult");
		queryPopupLength = Integer.parseInt(listResult);
	}
	if(httpses.getAttribute("pageLoadValues") != null){
		List list = (ArrayList)httpses.getAttribute("pageLoadValues");
		System.out.println("list size:"+list.size());
		if (list != null && list.size()>0){
			statusArrayC = (ArrayList) list.get(0);
			recordIArrayC = (ArrayList) list.get(1);
			balTypeAC= (ArrayList) list.get(2);
			sourceBalTypeAC = (ArrayList) list.get(3);
			cbOrgCodeAC = (ArrayList) list.get(4);
			cbEconomicActAC = (ArrayList) list.get(5);
			sourceIdAC = (ArrayList) list.get(6);
			issueCategoryAC = (ArrayList) list.get(7);
			issueTypeAC = (ArrayList) list.get(8);
			issuePortfolioTypeAC = (ArrayList) list.get(9);
			quotedUnquotedAC = (ArrayList) list.get(10);
			issueGovtNonGovtAC = (ArrayList) list.get(11);
			issueMarketTypeAC = (ArrayList) list.get(12);
			fixedFolatingIndAC = (ArrayList) list.get(13);
			optionTypeAC = (ArrayList) list.get(14);
			putCalIndiAC = (ArrayList) list.get(15);
			hedgeTradingAC = (ArrayList) list.get(16);
			portfolioTypeAC = (ArrayList) list.get(17);
			contractAttribute1AC = (ArrayList) list.get(18);
			contractAttribute2AC = (ArrayList) list.get(19);
			contractAttribute3AC = (ArrayList) list.get(20);
			currencyOperandAC = (ArrayList) list.get(21);
			domicleOperandAC = (ArrayList) list.get(22);
			nationalityOperandAC = (ArrayList) list.get(23);
			residencyOperandAC = (ArrayList) list.get(24);
			productAttributeLevelsAC = (ArrayList) list.get(25);
			cbOrgCode1AC = (ArrayList) list.get(26);
			cbOrgCode2AC = (ArrayList) list.get(27);
			cbOrgCode3AC = (ArrayList) list.get(28);
		}		
	}
	if("Clear".equalsIgnoreCase(actionType)){
		frlMemoMappingsVb = new FrlMemoMappingsVb();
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
		frlMemoMappingsVb = (FrlMemoMappingsVb)exceptionCode.getOtherInfo();
		actionType = exceptionCode.getActionType();
	}
	if(request.getAttribute("QueryResults") != null){
		List queryList = (ArrayList)request.getAttribute("QueryResults");
		actionType = (String)queryList.get(0);
		exceptionCode = (ExceptionCode)queryList.get(1);
		frlMemoMappingsVb = (FrlMemoMappingsVb)exceptionCode.getOtherInfo();
		if(exceptionCode.getErrorCode()==16){
			strSeverity = "F";
			strResult = exceptionCode.getErrorMsg();
		}
	}
	String popup  ="";
	%>
<script type="text/javascript" src="js/jquery.dataTables.js"></script>
<script>
var dbStatus = '<%=frlMemoMappingsVb.getDbStatus()%>';
screenVerificationReqd = '<%=frlMemoMappingsVb.isVerificationRequired()%>';
actionType = '<%=actionType%>';
actionSeverity = 'S';
recordMaker = '<%=frlMemoMappingsVb.getMaker()%>';
recordIndicator = '<%=frlMemoMappingsVb.getRecordIndicator()%>';
actionSeverity = '<%=strSeverity%>';
function fnUpdateRestrication(){
	if(updateRestriction == "Y"){
		if(stringHasValue(updateRestCountry)){
			document.frmFrlMemoMappings.txtCountry.value = updateRestCountry;
			document.frmFrlMemoMappings.txtCountry.disabled = true;
			$("#imgCountry").css('cursor','default');
		}
		if(stringHasValue(updateRestLeBook)){
			document.frmFrlMemoMappings.txtLeBook.value = updateRestLeBook;
			document.frmFrlMemoMappings.txtLeBook.disabled = true;
			$("#imgLeBook").css('cursor','default');
		}
	}
}
function disableKeyFields(disableValue){
	document.frmFrlMemoMappings.txtFrlLine.disabled = disableValue;
	document.frmFrlMemoMappings.txtMappingSequence.disabled = disableValue;
	document.frmFrlMemoMappings.lstBalType.disabled = disableValue;
	$('#lstBalType').trigger("liszt:updated");
	if(disableValue == true){
		$("#imgFrlLine").css('cursor','default');
		$("#imgFrlLine").removeAttr('onclick');
	}
	if(disableValue == false){
		$("#imgFrlLine").css('cursor','pointer');
		$("#imgFrlLine").attr( "onclick", "fnFrlWithSourceTypeLocal('txtFrlLine','txtFrlLineDesc','<message:message code='frlLine' />')");
		
	}
	document.frmFrlMemoMappings.lstRecordIndicator.disabled = disableValue;
	$('#lstRecordIndicator').trigger("liszt:updated");
}
function fnClear(){
$("#txtCsrfPreventionSalt").prop("disabled",false);
	fnSubmitForm("clearFrlMemoMappings.html","frmFrlMemoMappings");
}
function fnCopy(){
	document.getElementById('idPreviousActionType').value = 'Copy';
	if(document.getElementById("divMakerVerifier1")){
		document.getElementById("divMakerVerifier1").style.display='none';
	}
	fnSetProfile('<%=frlMemoMappingsVb.getRecordIndicator() == -1 ? 0 : frlMemoMappingsVb.getRecordIndicator()%>','Copy','<%=frlMemoMappingsVb.isVerificationRequired()%>','<%=frlMemoMappingsVb.getMaker()%>',currentMaker, pAdd, pModify, pDelete, pInquiry, pVerification, actionSeverity);	
	disableKeyFields(false);
	fnUpdateRestrication();
}
var ajx_req1;
function fnQuery(){
$('#txtCountry').val($('#txtCountry').val().toUpperCase());
	<%if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length()>0){%>
		sessionStorage.removeItem("popup");
		disableKeyFields(false);

		fnSubmitForm("queryFrlMemoMappings.html","frmFrlMemoMappings");	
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
		queryString = $("#frmFrlMemoMappings").serialize();
	    if(ajx_req1){
		  	ajx_req1.abort();
	   	}


	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU"); 
	  ajx_req1= $.ajax({ url: 'queryPopupFrlMemoMappings.html?'+queryString,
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
	var frlLine = '';
	var mappingSequence = '';	
	var balType = '';

	if(document.getElementById('txtFrlLine')){
		frlLine=document.getElementById('txtFrlLine').value;
	}
	if(document.getElementById('txtMappingSequence')){
		mappingSequence=document.getElementById('txtMappingSequence').value;
	}
	if(document.getElementById('lstBalType')){
		balType=document.getElementById('lstBalType').value;
	}
	var queryString='';
	queryString=queryString+'frlLine='+frlLine;
	queryString=queryString+'&mappingSequence='+mappingSequence;
	queryString=queryString+'&balType='+balType;
		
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
 	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'reviewFrlMemoMappings.html?'+queryString,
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
function fnValidate(){
$('#txtCountry').val($('#txtCountry').val().toUpperCase());
	if(!stringHasValue(document.getElementById('txtFrlLine').value)){
		showAlert("<message:message code='frlLine' javaScriptEscape='true' />", "<message:message code='alertFrlLine' javaScriptEscape='true' />", "error", 'txtFrlLine');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtMappingSequence').value)){
		showAlert("<message:message code='mappingSequence' javaScriptEscape='true' />", "<message:message code='alertMappingSeq' javaScriptEscape='true' />", "error", 'txtMappingSequence');
		return false;
	}
	if(document.getElementById('lstBalType').value == '-1'){
		showAlert("<message:message code='balType' javaScriptEscape='true' />", "<message:message code='alertBalType' javaScriptEscape='true' />", "error", 'lstBalType');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtCountry').value)){
		showAlert("<message:message code='country' javaScriptEscape='true' />", "<message:message code='alertCountry' javaScriptEscape='true' />", "error", 'txtCountry');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtLeBook').value)){
		showAlert("<message:message code='leBook' javaScriptEscape='true' />", "<message:message code='alertlebook' javaScriptEscape='true' />", "error", 'txtLeBook');
		return false;
	}
	
	if(!stringHasValue(document.getElementById('txtFrlLineStart').value) &&
		!stringHasValue(document.getElementById('txtFrlLineEnd').value) &&
		!stringHasValue(document.getElementById('txtMrlLine').value) &&
		(document.getElementById('lstProductAttributeLevel').value == '')&&
		!stringHasValue(document.getElementById('txtProductAttribute').value) &&
		!stringHasValue(document.getElementById('txtCountry').value) &&
		!stringHasValue(document.getElementById('txtLeBook').value) &&
		!stringHasValue(document.getElementById('txtBsGl').value) &&
		!stringHasValue(document.getElementById('txtPlGl').value) &&
		!stringHasValue(document.getElementById('txtGLEnrichId').value) &&
		!stringHasValue(document.getElementById('txtCurrency').value) &&
		!stringHasValue(document.getElementById('txtOfficeAccountStart').value) &&
		!stringHasValue(document.getElementById('txtOfficeAccountEnd').value) &&
		!stringHasValue(document.getElementById('txtCbDomicile').value) &&
		!stringHasValue(document.getElementById('txtCbNationality').value) &&
		!stringHasValue(document.getElementById('txtCbResidence').value) &&
		!stringHasValue(document.getElementById('txtNaicsCode').value) &&
		!stringHasValue(document.getElementById('txtDaysRemainingMatStart').value) &&
		!stringHasValue(document.getElementById('txtDaysRemainingMatEnd').value) &&
		!stringHasValue(document.getElementById('txtDaysStartMatStart').value) &&
		!stringHasValue(document.getElementById('txtDaysStartMatEnd').value) &&
		!stringHasValue(document.getElementById('txtDealType').value) &&
		!stringHasValue(document.getElementById('txtDealSubType').value) &&
		!stringHasValue(document.getElementById('txtFinancialAttribute1').value) &&
		!stringHasValue(document.getElementById('txtFinancialAttribute2').value) &&
		!stringHasValue(document.getElementById('txtFinancialAttribute3').value)&&
		(document.getElementById('lstSourceBalType').value == '-1') &&
		(document.getElementById('lstCurrencyOperand').value == '')&&
		(document.getElementById('lstCbOrgCode').value == '-1')&&
		(document.getElementById('lstCbEconomicActCode').value == '-1')&&
		(document.getElementById('lstDomicileOperand').value == '')&&
		(document.getElementById('lstNationalityOperand').value == '')&&
		(document.getElementById('lstResidenceOperand').value == '')&&
		(document.getElementById('lstSourceId').value == '')&&
		(document.getElementById('lstIssueCategory').value == '') &&
		(document.getElementById('lstIssueType').value == '') &&
		(document.getElementById('lstIssuePortfolioType').value == '') &&
		(document.getElementById('lstQuotedUnquoted').value == '') &&
		(document.getElementById('lstIssueGovtNongov').value == '') &&
		(document.getElementById('lstIssueMarketType').value == '') &&
		(document.getElementById('lstFixedFloatingInd').value == '') &&
		(document.getElementById('lstOptionType').value == '') &&
		(document.getElementById('lstPutCallInd').value == '') &&
		(document.getElementById('lstHedgeTradingInd').value == '') &&
		(document.getElementById('lstPortfolioType').value == '') &&
		(document.getElementById('lstContractAttribute1').value == '') &&
		(document.getElementById('lstContractAttribute2').value == '') &&
		(document.getElementById('lstContractAttribute3').value == '')){
		showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertFinancialCustomerContracts' javaScriptEscape='true' />", "error", '');
		return false;
	}
	if((stringHasValue(document.getElementById('txtCountry').value) && !stringHasValue(document.getElementById('txtLeBook').value)) ||
			(!stringHasValue(document.getElementById('txtCountry').value) && stringHasValue(document.getElementById('txtLeBook').value))){
		showAlert("<message:message code='countryleBook' javaScriptEscape='true' />", "<message:message code='alertCountryLeBook' javaScriptEscape='true' />", "error", 'txtCountry');
		return false;
	}
	if((stringHasValue(document.getElementById('txtFrlLineStart').value) && !stringHasValue(document.getElementById('txtFrlLineEnd').value)) ||
			(!stringHasValue(document.getElementById('txtFrlLineStart').value) && stringHasValue(document.getElementById('txtFrlLineEnd').value))){
		showAlert("<message:message code='frlLineStart' javaScriptEscape='true' />", "<message:message code='alertFrlLineStartEnd' javaScriptEscape='true' />", "error", 'txtFrlLineStart');
		return false;
	}
	if((stringHasValue(document.getElementById('txtFrlLineStart').value) && stringHasValue(document.getElementById('txtFrlLineEnd').value)) &&
			((document.getElementById('txtFrlLineStart').value) > (document.getElementById('txtFrlLineEnd').value))){
		showAlert("<message:message code='frlLineEnd' javaScriptEscape='true' />", "<message:message code='alertFrlLineStartgreaterEnd' javaScriptEscape='true' />", "error", 'txtFrlLineEnd');
		return false;
	}
	if((stringHasValue(document.getElementById('txtFrlLineStart').value) || stringHasValue(document.getElementById('txtMrlLine').value)) && 
		(document.getElementById('lstSourceBalType').value =='-1')){ 
			showAlert("<message:message code='sourceBalType' javaScriptEscape='true' />", "<message:message code='alertSourceBalType' javaScriptEscape='true' />", "error", 'lstSourceBalType');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtFrlLineStart').value) && !stringHasValue(document.getElementById('txtMrlLine').value) && 
			(document.getElementById('lstSourceBalType').value !='-1')){
		showAlert("<message:message code='frlLineStart' javaScriptEscape='true' />", "<message:message code='alertFrlMrl' javaScriptEscape='true' />", "error", 'txtFrlLineStart');
		return false;
	}
	if((stringHasValue(document.getElementById('txtBsGl').value) || stringHasValue(document.getElementById('txtPlGl').value)) && 
			(!stringHasValue(document.getElementById('txtCountry').value) && !stringHasValue(document.getElementById('txtLeBook').value))){
		showAlert("<message:message code='countryleBook' javaScriptEscape='true' />", "<message:message code='alertCountryLeBook' javaScriptEscape='true' />", "error", 'txtCountry');
		return false;
	}
	if((stringHasValue(document.getElementById('txtOfficeAccountStart').value) && !stringHasValue(document.getElementById('txtOfficeAccountEnd').value)) ||
			(!stringHasValue(document.getElementById('txtOfficeAccountStart').value) && stringHasValue(document.getElementById('txtOfficeAccountEnd').value))){
		showAlert("<message:message code='officeAccountStart' javaScriptEscape='true' />", "<message:message code='alertOfficeAccountStartEnd' javaScriptEscape='true' />", "error", 'txtOfficeAccountStart');
		return false;
	}
	if((stringHasValue(document.getElementById('txtOfficeAccountStart').value) && stringHasValue(document.getElementById('txtOfficeAccountEnd').value)) &&
			((document.getElementById('txtOfficeAccountStart').value) > (document.getElementById('txtOfficeAccountEnd').value))){
		showAlert("<message:message code='officeAccountEnd' javaScriptEscape='true' />", "<message:message code='alertOfficeAccountStartGreaterEnd' javaScriptEscape='true' />", "error", 'txtOfficeAccountEnd');
		return false;
	}
	if((document.getElementById('lstProductAttributeLevel').value !='') && (!stringHasValue(document.getElementById('txtProductAttribute').value))){
		if(!stringHasValue(document.getElementById('txtProductAttribute').value)){
			showAlert("<message:message code='productAttribute' javaScriptEscape='true' />", "<message:message code='alertProductAttr' javaScriptEscape='true' />", "error", 'txtProductAttribute');
			return false;
			}
		return false;
	}
	if((stringHasValue(document.getElementById('txtCurrency').value) || (document.getElementById('lstCurrencyOperand').value == '-1')) && 
			(document.getElementById('lstCurrencyOperand').value != '-1') && !stringHasValue(document.getElementById('txtCurrency').value)){
		showAlert("<message:message code='currencyOperand' javaScriptEscape='true' />", "<message:message code='alertCurrencyOperandCurrency' javaScriptEscape='true' />", "error", 'lstCurrencyOperand');
		return false;
	}
	if((stringHasValue(document.getElementById('txtCbDomicile').value) && (document.getElementById('lstDomicileOperand').value == '')) || 
			(document.getElementById('lstDomicileOperand').value != '') && !stringHasValue(document.getElementById('txtCbDomicile').value)){
		showAlert("<message:message code='domicileOperand' javaScriptEscape='true' />", "<message:message code='alertDomiecileCBDomicile' javaScriptEscape='true' />", "error", 'lstDomicileOperand');
		return false;
	}
	if((stringHasValue(document.getElementById('txtCbNationality').value) && (document.getElementById('lstNationalityOperand').value == '')) || 
			(document.getElementById('lstNationalityOperand').value != '') && !stringHasValue(document.getElementById('txtCbNationality').value)){
		showAlert("<message:message code='nationalityOperand' javaScriptEscape='true' />", "<message:message code='alertNationalityCBNationality' javaScriptEscape='true' />", "error", 'lstNationalityOperand');
		return false;
	}
	if((stringHasValue(document.getElementById('txtCbResidence').value) && (document.getElementById('lstResidenceOperand').value == '')) || 
			(document.getElementById('lstResidenceOperand').value != '') && !stringHasValue(document.getElementById('txtCbResidence').value)){
		showAlert("<message:message code='residenceOperand' javaScriptEscape='true' />", "<message:message code='alertResidenceCbResidence' javaScriptEscape='true' />", "error", 'lstResidenceOperand');
		return false;
	}
	var daysRemStar=parseInt(document.getElementById('txtDaysRemainingMatStart').value); 
	var daysRemEnd=parseInt(document.getElementById('txtDaysRemainingMatEnd').value); 
		
	//Days Remaining Mat Start and End
	if((stringHasValue(document.getElementById('txtDaysRemainingMatStart').value)) &&
		(document.getElementById('txtDaysRemainingMatStart').value) <='0'){
		showAlert("<message:message code='daysRemainingMatStart' javaScriptEscape='true' />", "<message:message code='alertDaysRemainingMatStartgreaterthan0' javaScriptEscape='true' />", "error", 'txtDaysRemainingMatStart');
		return false;
	}
	if((stringHasValue(document.getElementById('txtDaysRemainingMatEnd').value)) &&
			(document.getElementById('txtDaysRemainingMatEnd').value) <='0'){
			showAlert("<message:message code='daysRemainingMatEnd' javaScriptEscape='true' />", "<message:message code='alertDaysRemainingMatEndgreaterthan0' javaScriptEscape='true' />", "error", 'txtDaysRemainingMatEnd');
			return false;
	}
	if((stringHasValue(document.getElementById('txtDaysRemainingMatStart').value) && !stringHasValue(document.getElementById('txtDaysRemainingMatEnd').value)) ||
			(!stringHasValue(document.getElementById('txtDaysRemainingMatStart').value) && stringHasValue(document.getElementById('txtDaysRemainingMatEnd').value))){
		showAlert("<message:message code='daysRemainingMatStart' javaScriptEscape='true' />", "<message:message code='alertDaysRemainingStartEnd' javaScriptEscape='true' />", "error", 'txtDaysRemainingMatEnd');
		return false;
	}
	if(daysRemStar > daysRemEnd){
		showAlert("<message:message code='daysRemainingMatEnd' javaScriptEscape='true' />", "<message:message code='alertDaysRemGreaterDaysEnd' javaScriptEscape='true' />", "error", 'txtDaysRemainingMatEnd');
		return false;
	}
	//Days Start Mat Start & Days Start Mat End
	var daysMatStar=parseInt(document.getElementById('txtDaysStartMatStart').value); 
	var daysMatEnd=parseInt(document.getElementById('txtDaysStartMatEnd').value);
	
	if((stringHasValue(document.getElementById('txtDaysStartMatStart').value)) &&
			(document.getElementById('txtDaysStartMatStart').value) <='0'){
			showAlert("<message:message code='daysStartMatStart' javaScriptEscape='true' />", "<message:message code='alertDaysStartMatStartGreater0' javaScriptEscape='true' />", "error", 'txtDaysStartMatStart');
			return false;
	}
	if((stringHasValue(document.getElementById('txtDaysStartMatStart').value)) &&
			(document.getElementById('txtDaysRemainingMatEnd').value) <='0'){
			showAlert("<message:message code='daysStartMatEnd' javaScriptEscape='true' />", "<message:message code='alertDaysStartMatEndGreater0' javaScriptEscape='true' />", "error", 'txtDaysStartMatEnd');
			return false;
	}
	if((stringHasValue(document.getElementById('txtDaysStartMatStart').value) && !stringHasValue(document.getElementById('txtDaysStartMatEnd').value)) ||
			(!stringHasValue(document.getElementById('txtDaysStartMatStart').value) && stringHasValue(document.getElementById('txtDaysStartMatEnd').value))){
		showAlert("<message:message code='daysStartMatStart' javaScriptEscape='true' />", "<message:message code='alertDaysMatStartEnd' javaScriptEscape='true' />", "error", 'txtDaysStartMatStart');
		return false;
	}
	if(daysMatStar > daysMatEnd){
		showAlert("<message:message code='daysStartMatEnd' javaScriptEscape='true' />", "<message:message code='aalertDaysMatStartGreaterDaysEnd' javaScriptEscape='true' />", "error", 'txtDaysStartMatEnd');
		return false;
	}
	if(document.getElementById('lstFrlMemoMapStatus').value =='-1'){
		document.getElementById('lstFrlMemoMapStatus').value = '0';
		$('#lstFrlMemoMapStatus').trigger("liszt:updated");
	}
	return true;
}
function fnAdd(){
	if(fnValidate()){
		if(document.getElementById('lstFrlMemoMapStatus').value != 0){
			$.msgBox({
			    title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertAdditionofonlyactiverecordisallowed' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstFrlMemoMapStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstFrlMemoMapStatus').focus(); }
			});
			return;
		}
		fnSubmitForm("addFrlMemoMappings.html","frmFrlMemoMappings");
	}
}
function fnModify(){
	if(fnValidate()){
		if(dbStatus == 9 && document.getElementById('lstFrlMemoMapStatus').value == 9){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertCannotmodifyadeletedrecord' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstFrlMemoMapStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstFrlMemoMapStatus').focus(); }
			});			
			return false;
		}
		if(document.getElementById('lstRecordIndicator').value == 3){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertDeletePendingrecordscannotbemodified' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstFrlMemoMapStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstFrlMemoMapStatus').focus(); }
			});
			return false;
		}
		if(document.getElementById('lstFrlMemoMapStatus').value == 9){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertDeleteStatuscannotbesetthroughModifyoption' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstFrlMemoMapStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstFrlMemoMapStatus').focus(); }
			});
			return false;
		}
		if ((!(dbStatus == 0)) && (!(document.getElementById('lstFrlMemoMapStatus').value == 0))){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertModifyallowedonlyforActiveRecord' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstFrlMemoMapStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstFrlMemoMapStatus').focus(); }
			});
			return false;
		}
		if(document.getElementById('lstRecordIndicator').selectedItem && document.getElementById('lstRecordIndicator').value == 2 
				&& document.getElementById('lstFrlMemoMapStatus').selectedItem && (document.getElementById('lstFrlMemoMapStatus').value == 1 
						|| document.getElementById('lstFrlMemoMapStatus').value == 9 || document.getElementById('lstFrlMemoMapStatus').value == 2)){
			document.getElementById('lstFrlMemoMapStatus').focus();
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertOnlyactiverecordisallowedforAddPending' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() {
			    $('#lstFrlMemoMapStatus').chosen().trigger("liszt:activate"); 
			    document.getElementById('lstFrlMemoMapStatus').focus(); }
			});
			return false;
		}
		if(document.getElementById('lstRecordIndicator').value == 2 && document.getElementById('lstFrlMemoMapStatus').value !=0){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertOnlyactiverecordisallowedforAddPending' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstFrlMemoMapStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstFrlMemoMapStatus').focus(); }
			});
			return false;
		}
		if(document.getElementById('lstRecordIndicator').selectedItem && document.getElementById('lstRecordIndicator').value == -1 
				&& document.getElementById('lstFrlMemoMapStatus').value != 0){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertAdditionofonlyactiverecordisallowed' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstFrlMemoMapStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstFrlMemoMapStatus').focus(); }
			});
			return false;
		}
		fnSubmitForm("modifyFrlMemoMappings.html","frmFrlMemoMappings");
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
		fnSubmitForm("deleteFrlMemoMappings.html","frmFrlMemoMappings");
	}
}
function fnApprove(){
	if(fnValidate()){
		fnSubmitForm("approveFrlMemoMappings.html","frmFrlMemoMappings");
	}
}
function fnReject(){
	if(fnValidate()){
		fnSubmitForm("rejectFrlMemoMappings.html","frmFrlMemoMappings");
		}
}
function fnSubmitVT(){
	sessionStorage.removeItem("popup");
	var output=document.getElementById('lightcontent').innerHTML;
	sessionStorage.setItem("popup",output);
	fnSubmitForm("queryFrlMemoMappings.html","frmFrlMemoMappings");
}
function fnClearFrlLine(){
	if(!stringHasValue(document.getElementById('txtFrlLine').value) && (stringHasValue(document.getElementById('txtFrlLineDesc').value))){
		document.getElementById('txtFrlLineDesc').value = "";	
	}
	else if(!stringHasValue(document.getElementById('txtFrlLineStart').value) && (stringHasValue(document.getElementById('txtFrlLineStartDesc').value))){
		document.getElementById('txtFrlLineStartDesc').value = "";	
	}
	else if(!stringHasValue(document.getElementById('txtFrlLineEnd').value) && (stringHasValue(document.getElementById('txtFrlLineEndDesc').value))){
		document.getElementById('txtFrlLineEndDesc').value = "";	
	}
}
function fnClearMrlDr(){
	if(!stringHasValue(document.getElementById('txtMrlLine').value) && (stringHasValue(document.getElementById('txtMrlLineDesc').value))){
		document.getElementById('txtMrlLineDesc').value = "";}
}

function fnClearOfficeAccount(){
	if(!stringHasValue(document.getElementById('txtOfficeAccountStart').value) && (stringHasValue(document.getElementById('txtOfficeAccountStartDesc').value))){
		document.getElementById('txtOfficeAccountStartDesc').value = "";	
	}
	else if(!stringHasValue(document.getElementById('txtOfficeAccountEnd').value) && (stringHasValue(document.getElementById('txtOfficeAccountEndDesc').value))){
		document.getElementById('txtOfficeAccountEndDesc').value = "";	
	}
	
}
function fnClearBsGl(){
	if(!stringHasValue(document.getElementById('txtBsGl').value)){
		document.getElementById('txtBsGlDesc').value = "";	
	}
}
function fnClearPlGl(){
	if(!stringHasValue(document.getElementById('txtPlGl').value)){
		document.getElementById('txtPlGlDesc').value = "";	
	}
}
function fnClearGlEnrichId(){
	if(!stringHasValue(document.getElementById('txtGLEnrichId').value)){
		document.getElementById('txtGLEnrichIdDesc').value = "";	
	}
}
function  fnFrlWithSourceTypeLocal(txtFrlLine, txtFrlLineDesc,title){
	var query = "SELECT FRL_LINE, FRL_DESCRIPTION AS DESCRIPTION FROM FRL_LINES WHERE FRL_STATUS IN (0, 2) AND SOURCE_TYPE = 5";
	var frlLine = document.getElementById(txtFrlLine).value;
	if(stringHasValue(frlLine)){
		query =  query+" AND FRL_LINE LIKE ___"+frlLine+"---!";
	}
query = query + " ORDER BY FRL_LINE";
fnQueryString(txtFrlLine,'', txtFrlLineDesc, "<message:message code='frlLine'/>", "<message:message code='description'/>", '', title, query, 0,"FRL_DESCRIPTION");
}
function fnMrlLineWithSourceTypeLocal(txtMrlLine, txtMrlLineDesc,title){
	var query = "SELECT MRL_LINE, MRL_DESCRIPTION AS DESCRIPTION FROM MRL_LINES WHERE MRL_STATUS IN (0,2) AND SOURCE_TYPE = 0";
	var mrlLine = document.getElementById(txtMrlLine).value;
	if(stringHasValue(mrlLine)){
		query =  query+" AND MRL_LINE LIKE ___"+mrlLine+"---!";
	}
query = query + " ORDER BY MRL_LINE";
fnQueryString(txtMrlLine,'', txtMrlLineDesc, "<message:message code='mrlLine'/>", "<message:message code='description'/>", '', title, query, 0,"MRL_DESCRIPTION");
}		
function  fnFrlLineLocal(txtFrlLine, txtFrlLineDesc,title){
	var query = "SELECT FRL_LINE, FRL_DESCRIPTION AS DESCRIPTION FROM FRL_LINES WHERE FRL_STATUS IN (0,2)";
	var frlLine = document.getElementById(txtFrlLine).value;
	if(stringHasValue(frlLine)){
		query =  query+" AND FRL_LINE LIKE ___"+frlLine+"---!";
	}
query = query + " ORDER BY FRL_LINE";
fnQueryString(txtFrlLine,'', txtFrlLineDesc, "<message:message code='frlLine'/>", "<message:message code='description'/>", '', title, query, 0,"FRL_DESCRIPTION");
}
function fnGlEnrichIdLocal(txtGLEnrichId, txtGLEnrichIdDesc,title){
	var query = "SELECT GL_ENRICH_ID, GL_ENRICH_DESCRIPTION AS DESCRIPTION FROM GL_ENRICH_IDS WHERE GL_ENRICH_STATUS IN (0,2)";
	var glEnrichId = document.getElementById(txtGLEnrichId).value;
	if(stringHasValue(glEnrichId)){
		query =  query+" AND GL_ENRICH_ID LIKE ___"+glEnrichId+"---!";
	}
query = query + " ORDER BY GL_ENRICH_ID";
fnQueryString(txtGLEnrichId,'', txtGLEnrichIdDesc, "<message:message code='glEnrichId'/>", "<message:message code='description'/>", '', title, query, 0,"GL_ENRICH_DESCRIPTION");
}
function  fnAccountsMappingExpanded(txtOfficeAccount, txtOfficeAccountDesc,txtCountry,txtLeBook,title){
	var query = "SELECT ACCOUNT_NO, ACCOUNT_NAME AS DESCRIPTION FROM ACCOUNTS_DLY Where 1=1 ";
	var officeAccount = document.getElementById(txtOfficeAccount).value;
	var country = document.getElementById(txtCountry).value;
	var leBook = document.getElementById(txtLeBook).value;
	if(stringHasValue(leBook)){
		query =  query+" AND LE_BOOK LIKE ___"+leBook+"---! ";
	}
	if(country != null && stringHasValue(country)){
		query =  query+" AND COUNTRY LIKE ___"+country+"---! ";
	}
	if(stringHasValue(officeAccount)){
		query =  query+" AND ACCOUNT_NO LIKE ___"+officeAccount+"---!";
	}
query = query + " ORDER BY ACCOUNT_NO";
fnQueryString(txtOfficeAccount,'', txtOfficeAccountDesc, "<message:message code='accountNo'/>", "<message:message code='accountName'/>", '', title, query, 0,"ACCOUNT_NAME");
}
function fnProductAttr(txtProductAttribute,title){
	if (document.getElementById('lstProductAttributeLevel').value ==''){
		showAlert("<message:message code='productAttributeLevel' javaScriptEscape='true' />", "<message:message code='alertProductAttributeLevel' javaScriptEscape='true' />", "error", 'lstProductAttributeLevel');
		return false;
	}
	productAttrLevel = document.getElementById('lstProductAttributeLevel').value;
	if(productAttrLevel == '0'){
		fnProductLocal(txtProductAttribute,'',title);
	}
	else if(productAttrLevel!='0'){
		fnProductAttributeLocal(txtProductAttribute,'',[productAttrLevel],title);
	}
}
function fnProductAttributeLocal(txtProductAttribute, txtProductAttributeDesc, level ,title){
	var query = "SELECT Product_ATTRIBUTE, PRODUCT_ATTR_DESCRIPTION AS DESCRIPTION FROM PRODUCT_ATTRIBUTES WHERE PRODUCT_ATTR_STATUS IN (0,2) AND PRODUCT_ATTRIBUTE_LEVEL = "+level;
	var productAttribute = document.getElementById(txtProductAttribute).value;
	if(stringHasValue(productAttribute)){
		query =  query+" AND Product_ATTRIBUTE LIKE ___"+productAttribute+"---! ";
	}
	query = query + " ORDER BY Product_ATTRIBUTE";
	fnQueryString(txtProductAttribute, '', txtProductAttributeDesc, "<message:message code='productAttribute'/>", "<message:message code='description'/>", '', title, query, 0,"PRODUCT_ATTR_DESCRIPTION");	
}
function fnProductLocal(txtProduct, txtProductDesc,title){
	var query = "SELECT PRODUCT, PRODUCT_DESCRIPTION AS DESCRIPTION FROM PRODUCT_CODES WHERE PRODUCT_STATUS IN (0,2)";
	var product = document.getElementById(txtProduct).value;
	if(stringHasValue(product)){
		query =  query+" AND PRODUCT LIKE ___"+product+"---! ";
	}
	query = query + " ORDER BY PRODUCT";
	fnQueryString(txtProduct, '', txtProductDesc, "<message:message code='product'/>", "<message:message code='description'/>", '', title, query, 0,"PRODUCT_DESCRIPTION");	
}
function  fnGlCodesLocal(txtGl, txtGlDesc,txtCountry,txtLeBook,title){
	var query = "SELECT VISION_GL, GL_DESCRIPTION AS DESCRIPTION FROM GL_CODES WHERE GL_STATUS IN(0,1,2)";
	var glCodes = document.getElementById(txtGl).value;
	var country = document.getElementById(txtCountry).value;
	var leBook = document.getElementById(txtLeBook).value;
	if(stringHasValue(leBook)){
		query =  query+" AND LE_BOOK LIKE ___"+leBook+"---! ";
	}
	if(country != null && stringHasValue(country)){
		query =  query+" AND COUNTRY LIKE ___"+country+"---! ";
	}
	if(stringHasValue(glCodes)){
		query =  query+" AND VISION_GL LIKE ___"+glCodes+"---!";
	}
query = query + " ORDER BY VISION_GL";
fnQueryString(txtGl,'', txtGlDesc, "<message:message code='visionGL'/>", "<message:message code='description'/>", '', title, query, 0,"GL_DESCRIPTION");
}
function fnCurrencyLocal(txtCurrency, txtCurrencyDesc,title){
	var query = "SELECT CURRENCY, CCY_DESCRIPTION AS DESCRIPTION FROM CURRENCIES WHERE CCY_STATUS IN (0,2)";
	var currency = document.getElementById(txtCurrency).value;
	if(stringHasValue(currency)){
		query =  query+" AND CURRENCY LIKE ___"+currency+"---!";
	}
query = query + " ORDER BY CURRENCY";
fnQueryString(txtCurrency,'', txtCurrencyDesc, "<message:message code='currency'/>", "<message:message code='description'/>", '', title, query, 0,"CCY_DESCRIPTION");
}
function  fnCountryLocal(txtCountry, txtCountryDesc,title){
	var query = "SELECT COUNTRY, COUNTRY_DESCRIPTION AS DESCRIPTION FROM COUNTRIES WHERE COUNTRY_STATUS IN (0,2)";
	var currentCountry = document.getElementById(txtCountry).value;
	if(stringHasValue(currentCountry)){
		query =  query+" AND COUNTRY LIKE ___"+currentCountry+"---!";
	}
query = query + " ORDER BY COUNTRY";
fnQueryString(txtCountry,'', txtCountryDesc, "<message:message code='country'/>", "<message:message code='description'/>", '', title, query, 0,"COUNTRY_DESCRIPTION");
}
function fnNaicsCodesLocal(txtNaicsCode, txtNaicsCodeDesc,title){
	var query = "SELECT NAICS_CODE, NAICS_DESCRIPTION AS DESCRIPTION FROM NAICS_CODES WHERE NAICS_STATUS IN (0,2)";
	var naicsCode = document.getElementById(txtNaicsCode).value;
	if(stringHasValue(naicsCode)){
		query =  query+" AND NAICS_CODE LIKE ___"+naicsCode+"---! ";
	}
	query = query + " ORDER BY NAICS_CODE";
	fnQueryString(txtNaicsCode, '', txtNaicsCodeDesc, "<message:message code='naicsCode'/>", "<message:message code='description'/>", '', title, query, 0,"NAICS_DESCRIPTION");	
}

$(document).ready(function() {

	var cenH=$('#center').parent().height();
	var mvH=65;

	<% if("Clear".equalsIgnoreCase(actionType)){%>
		var dataH=cenH - 10+"px";
	<%}else{%>
		var dataH=cenH - mvH+"px";
		
	<%}%>
	$('#mainDiv').css('height',dataH);
});
</script>
<div id="mainDiv">
<form  action="post" name="frmFrlMemoMappings" id="frmFrlMemoMappings">
<input type="hidden" id="popup" name="popup"/>
<input type="hidden" id="idPreviousActionType" name="previousActionType"/>
<input type="hidden" name="dateCreation" value="<%=frlMemoMappingsVb.getDateCreation()%>"/>
<input type="hidden" name="dateLastModified" value="<%=frlMemoMappingsVb.getDateLastModified()%>"/>
<input type="hidden" name="maker" value="<%=frlMemoMappingsVb.getMaker()%>"/>
<input type="hidden" name="verifier" value="<%=frlMemoMappingsVb.getVerifier()%>"/>
<table border="0"  id="tableID"  width="100%" cellpadding="0" cellspacing="1">
<tbody>
	<tr>
		<td nowrap style="padding-left:10px "><message:message code="recordIndicator" /></td>
		<td >
	       <select class='chosen-select'  name="recordIndicator" id="lstRecordIndicator" style="width:280px;">
	       <option name="recordIndicator" value="-1"><message:message code="select" /></option>
	       <% for (Ctr = 0; Ctr < recordIArrayC.size(); Ctr++){
				vObjNumTab = (NumSubTabVb) recordIArrayC.get(Ctr);
				if (frlMemoMappingsVb.getRecordIndicator()== vObjNumTab.getNumSubTab()){%>
				<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
				<%}else{%>
				<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
				<%}}%>
				</select>
		</td>
		<td id="tdID" nowrap ><message:message code="status" /></td>
		<td id="tdID">
			
				<select class='chosen-select'  name="frlMemoMapStatus" id="lstFrlMemoMapStatus" style="width:378px;">
				<option name="frlMemoMapStatus" value="-1"><message:message code="select" /></option>
				<% for (Ctr = 0; Ctr < statusArrayC.size(); Ctr++){
					vObjNumTab = (NumSubTabVb) statusArrayC.get(Ctr);
					if (frlMemoMappingsVb.getFrlMemoMapStatus()== vObjNumTab.getNumSubTab()){%>
						<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
					<%}else{%>
						<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
					<%}}%>
				</select>
		</td>
	</tr>
	<tr>
		<td nowrap id="tdID" style="padding-left:10px "><message:message code="frlLine" />&nbsp;<span style="color:red;">*</span></td>
		 <td id="tdID">
			<input type="text" onblur="fnEnterAlphaNumber(event, this);fnClearFrlLine()" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" style="width: 272px;text-transform: uppercase;" 
			autocomplete="off" maxlength="8" size="20" class=" x-form-text x-form-field" value="<%=frlMemoMappingsVb.getFrlLine()%>" id="txtFrlLine" name="frlLine">
			<img src="resources/themes/images/nav_screen_23.png" class="magimg" id="imgFrlLine" onclick="fnFrlWithSourceTypeLocal('txtFrlLine','txtFrlLineDesc','<message:message code='frlLine' />')"/>
		</td>
		<td nowrap id="tdID"><message:message code="description" /></td>
		 <td id="tdID">
			<input type="text" style="width: 370px;" autocomplete="off" size="25" 
 			maxlength="45" readonly="readonly" value="<%=ValidationUtil.isValid(frlMemoMappingsVb.getFrlLineDesc())?frlMemoMappingsVb.getFrlLineDesc():""%>" id="txtFrlLineDesc" name="frlLineDesc" class=" x-form-text x-form-field"> 
		</td>
	</tr>
	<tr>
		<td nowrap id="tdID" style="padding-left:10px "><message:message code="mappingSequence" />&nbsp;<span style="color:red;">*</span></td>
		 <td id="tdID">
			<input type="text" style="width: 272px;text-align:right" autocomplete="off" size="25" 
			onkeypress="return blockNonNumbers(this, event, false, false);" onKeyUp="blockNonNumbers(this, event, false, false);"
			maxlength="4"  value="<%=frlMemoMappingsVb.getMappingSequence()%>" id="txtMappingSequence" name="mappingSequence" class=" x-form-text x-form-field">
		</td>
		<td id="tdID" nowrap><message:message code="balType" />&nbsp;<span style="color:red;">*</span></td>
		<td id="tdID">
			
				<select class='chosen-select'  name="balType" id="lstBalType" style="width:378px;">
				<option name="balType" value="-1"><message:message code="select" /></option>
				<% for (Ctr = 0; Ctr < balTypeAC.size(); Ctr++){
					vObjNumTab = (NumSubTabVb) balTypeAC.get(Ctr);
					if (frlMemoMappingsVb.getBalType()== vObjNumTab.getNumSubTab()){%>
						<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
					<%}else{%>
						<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
					<%}}%>
				</select>
		</td>
	</tr>
	<tr>
		<td colspan="6" id="tdID"><hr id="hrcol"></td>
	</tr>	
	<tr>
		<td colspan="4" id="tdID"><label style="font-size:12px;color: #29ABE1 !important"><message:message code="financials"/></label></td>
	</tr>
	<tr>
		<td nowrap id="tdID" style="padding-left:10px "><message:message code="country" /></td>
		 <td id="tdID">
			<input type="text" style="width: 272px;text-transform: uppercase" autocomplete="off" size="25" 
			onblur="fnEnterOnlyAlpha(event, this);" onkeyup="return fnEnterOnlyAlpha(event,this);" onkeypress="return fnEnterOnlyAlpha(event,this);"
			maxlength="2" value="<%=frlMemoMappingsVb.getCountry()%>" id="txtCountry" name="country" class=" x-form-text x-form-field">
			<img src="resources/themes/images/nav_screen_23.png" id='imgCountry' class="magimg" onclick="fnCountryLeBook('txtCountry', 'txtLeBook', '', '<message:message code='countryLEBook' />')"/>

		</td>
		<td nowrap id="tdID"><message:message code="leBook" /></td>
		 <td id="tdID">
			<input type="text" style="width: 370px;text-transform: uppercase" autocomplete="off" size="25" 
			onkeypress="return blockNonNumbers(this, event, false, false);" onKeyUp="blockNonNumbers(this, event, false, false);" 
			maxlength="2" value="<%=frlMemoMappingsVb.getLeBook()%>" id="txtLeBook" name="leBook" class=" x-form-text x-form-field">
			<img src="resources/themes/images/nav_screen_23.png" id='imgLeBook' class="magimg" onclick="fnCountryLeBook('txtCountry', 'txtLeBook', '', '<message:message code='countryLEBook' />')" />
		</td>
	</tr>
	<tr>
	<td id="tdID" nowrap style="padding-left:10px "><message:message code="sourceBalType" /></td>
		<td id="tdID">
			
				<select class='chosen-select'  name="sourceBalType" id="lstSourceBalType" style="width:280px;">
				<option name="sourceBalType" value="-1"><message:message code="select" /></option>
				<% for (Ctr = 0; Ctr < sourceBalTypeAC.size(); Ctr++){
					vObjNumTab = (NumSubTabVb) sourceBalTypeAC.get(Ctr);
				if(ValidationUtil.isValid(frlMemoMappingsVb.getSourceBalType())){%>
					<option <%if ((Integer.parseInt(frlMemoMappingsVb.getSourceBalType()))==vObjNumTab.getNumSubTab()){%>Selected <%}%> value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
				<%}else{%>
					<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
				<%}}%>
				</select>
		</td>
	</tr>
	<tr>
		<td nowrap id="tdID" style="padding-left:10px "><message:message code="frlLineStart" /></td>
		 <td id="tdID">
			<input type="text" onblur="fnEnterAlphaNumber(event, this);fnClearFrlLine()" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" style="width: 272px;text-transform: uppercase;" 
			autocomplete="off" maxlength="8" size="20" class=" x-form-text x-form-field" value="<%=frlMemoMappingsVb.getFrlLineStart()%>" id="txtFrlLineStart" name="frlLineStart">
			<img src="resources/themes/images/nav_screen_23.png" class="magimg" id="imgFrlLineStart" onclick="fnFrlLineLocal('txtFrlLineStart','txtFrlLineStartDesc','<message:message code='frlLineStart' />')"/>
		</td>
		<td nowrap id="tdID"><message:message code="description" /></td>
		 <td id="tdID">
			<input type="text" style="width: 370px;" autocomplete="off" size="25" 
			maxlength="45" readonly="readonly" value="<%=frlMemoMappingsVb.getFrlLineStartDesc()!=null?frlMemoMappingsVb.getFrlLineStartDesc():""%>" id="txtFrlLineStartDesc" name="frlLineStartDesc" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>
		<td nowrap id="tdID" style="padding-left:10px "><message:message code="frlLineEnd" /></td>
		 <td id="tdID">
			<input type="text" onblur="fnEnterAlphaNumber(event, this);fnClearFrlLine()" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" style="width: 272px;text-transform: uppercase;" 
			autocomplete="off" maxlength="8" size="20" class=" x-form-text x-form-field" value="<%=frlMemoMappingsVb.getFrlLineEnd()%>" id="txtFrlLineEnd" name="frlLineEnd">
			<img src="resources/themes/images/nav_screen_23.png" class="magimg" id="imgFrlLineStart" onclick="fnFrlLineLocal('txtFrlLineEnd','txtFrlLineEndDesc','<message:message code='frlLineEnd' />')"/>
		</td>
		<td nowrap id="tdID"><message:message code="description" /></td>
		 <td id="tdID">
			<input type="text" style="width: 370px;" autocomplete="off" size="25" 
			maxlength="45" readonly="readonly" value="<%=frlMemoMappingsVb.getFrlLineEndDesc()!=null?frlMemoMappingsVb.getFrlLineEndDesc():""%>" id="txtFrlLineEndDesc" name="frlLineEndDesc" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>
		<td nowrap id="tdID" style="padding-left:10px "><message:message code="mrlLine" /></td>
		 <td id="tdID">
			<input type="text" onblur="fnEnterAlphaNumber(event, this);fnClearMrlDr()" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" style="width: 272px;text-transform: uppercase;" 
			autocomplete="off" maxlength="7" size="20" class=" x-form-text x-form-field" value="<%=frlMemoMappingsVb.getMrlLine()%>" id="txtMrlLine" name="mrlLine">
			<img src="resources/themes/images/nav_screen_23.png" class="magimg" onclick="fnMrlLineWithSourceTypeLocal('txtMrlLine','txtMrlLineDesc','<message:message code='mrlLine' />')"/>
		</td>
		<td nowrap id="tdID"><message:message code="description" /></td>
		 <td id="tdID">
			<input type="text" style="width: 370px;" autocomplete="off" size="25" 
			maxlength="45" readonly="readonly" value="<%=frlMemoMappingsVb.getMrlLineDesc()%>" id="txtMrlLineDesc" name="mrlLineDesc" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>
		<td nowrap id="tdID" style="padding-left:10px "><message:message code="bsGL" /></td>
		 <td id="tdID">
			<input type="text" onblur="fnEnterAlphaNumber(event, this);fnClearBsGl()" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" style="width: 272px;text-transform: uppercase;" 
			autocomplete="off" maxlength="12" size="20" class=" x-form-text x-form-field" value="<%=frlMemoMappingsVb.getBsGl()%>" id="txtBsGl" name="bsGl">
			<img src="resources/themes/images/nav_screen_23.png" class="magimg" id="imgBsGl" onclick="fnGlCodesLocal('txtBsGl','txtBsGlDesc','txtCountry','txtLeBook','<message:message code='bsGL' />')"/>
		</td>
		<td nowrap id="tdID"><message:message code="description" /></td>
		 <td id="tdID">
			<input type="text" style="width: 370px;" autocomplete="off" size="25" 
			maxlength="45" readonly="readonly" value="<%=frlMemoMappingsVb.getBsGlDesc()%>" id="txtBsGlDesc" name="bsGlDesc" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>
		<td nowrap id="tdID" style="padding-left:10px "><message:message code="plGL" /></td>
		 <td id="tdID">
			<input type="text" onblur="fnEnterAlphaNumber(event, this);fnClearPlGl()" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" style="width: 272px;text-transform: uppercase;	" 
			autocomplete="off" maxlength="12" size="20" class=" x-form-text x-form-field" value="<%=frlMemoMappingsVb.getPlGl()%>" id="txtPlGl" name="plGl">
			<img src="resources/themes/images/nav_screen_23.png" class="magimg" id="imgPlGl" onclick="fnGlCodesLocal('txtPlGl','txtPlGlDesc','txtCountry','txtLeBook','<message:message code='plGL' />')"/>
		</td>
		<td nowrap id="tdID"><message:message code="description" /></td>
		 <td id="tdID">
			<input type="text" style="width: 370px;" autocomplete="off" size="25" 
			maxlength="45" readonly="readonly" value="<%=frlMemoMappingsVb.getPlGlDesc()%>" id="txtPlGlDesc" name="plGlDesc" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>
		<td nowrap id="tdID" style="padding-left:10px "><message:message code="glEnrichId" /></td>
			 <td id="tdID">
				<input type="text" onblur="fnEnterAlphaNumber(event, this);fnClearGlEnrichId()" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" maxlength="4" style="width: 272px;text-transform: uppercase;" autocomplete="off" size="20" 
				class=" x-form-text x-form-field" value="<%=frlMemoMappingsVb.getGlEnrichId()%>" name="glEnrichId" id="txtGLEnrichId">
				<img src="resources/themes/images/nav_screen_23.png" id="imgGlEnrichId" class="magimg" onclick="fnGlEnrichIdLocal('txtGLEnrichId','txtGLEnrichIdDesc','<message:message code='glEnrichId' />')"/>
		</td>
		<td nowrap id="tdID" ><message:message code="description" /></td>
			 <td id="tdID">
				<input type="text" style="width: 370px;" autocomplete="off" size="25" 
				maxlength="45" readonly="readonly" value="<%=frlMemoMappingsVb.getGlEnrichIdDesc()%>" id="txtGLEnrichIdDesc" name="glEnrichIdDesc" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>
		<td nowrap id="tdI" style="padding-left:10px "><message:message code="officeAccountStart" /></td>
		<td id="tdID">
				<input type="text" style="width: 272px;text-transform: uppercase;" autocomplete="off" size="25" onblur="fnEnterAlphaNumber(event, this);fnClearOfficeAccount()" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
				maxlength="20" value="<%=frlMemoMappingsVb.getOfficeAccountStart()%>" id="txtOfficeAccountStart" name="officeAccountStart" class=" x-form-text x-form-field">
				<img src="resources/themes/images/nav_screen_23.png" class="magimg" id="imgBsGl" onclick="fnAccountsMappingExpanded('txtOfficeAccountStart','txtOfficeAccountStartDesc','txtCountry','txtLeBook','<message:message code='officeAccountStart' />')"/>
		</td>
		<td nowrap id="tdID"><message:message code="description" /></td>
			 <td id="tdID">
				<input type="text" style="width: 370px;" autocomplete="off" size="25" 
				maxlength="45" readonly="readonly" value="<%=frlMemoMappingsVb.getOfficeAccountStartDesc()%>" id="txtOfficeAccountStartDesc" name="officeAccountStartDesc" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>	
		<td nowrap id="tdCustomerId" style="padding-left:10px "><message:message code="officeAccountEnd" /></td>
		<td id="tdID">
			<input type="text" onblur="fnEnterAlphaNumber(event, this);fnClearOfficeAccount()" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" style="width: 272px;text-transform: uppercase;" 
			autocomplete="off" maxlength="20" size="20" class=" x-form-text x-form-field" value="<%=frlMemoMappingsVb.getOfficeAccountEnd()%>" id="txtOfficeAccountEnd" name="officeAccountEnd">
			<img src="resources/themes/images/nav_screen_23.png" class="magimg" id="imgBsGl" onclick="fnAccountsMappingExpanded('txtOfficeAccountEnd','txtOfficeAccountEndDesc','txtCountry','txtLeBook','<message:message code='officeAccountEnd' />')"/>
		</td>
		<td nowrap id="tdID"><message:message code="description" /></td>
			 <td id="tdID">
				<input type="text" style="width: 370px;" autocomplete="off" size="25" 
				maxlength="45" readonly="readonly" value="<%=frlMemoMappingsVb.getOfficeAccountEndDesc()%>" id="txtOfficeAccountEndDesc" name="officeAccountEndDesc" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>
		<td id="tdSourceId" style="padding-left:10px " nowrap><message:message code="productAttributeLevel" /></td>
		<td id="tdID">
			
				<select class='chosen-select'  name="productAttributeLevel" id="lstProductAttributeLevel" style="width:280px;">
				<option name="productAttributeLevel" value=""><message:message code="select" /></option>
				<% for (Ctr = 0; Ctr < productAttributeLevelsAC.size(); Ctr++){
					vObjAlphaTab = (AlphaSubTabVb) productAttributeLevelsAC.get(Ctr);
					if (frlMemoMappingsVb.getProductAttributeLevel().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
					<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
					<%}else{%>
					<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
					<%}}%>
				</select>
			</td>
			<td nowrap id="tdID"><message:message code="productAttribute" /></td>
				<td id="tdID"><input class=" x-form-text x-form-field"
					type="text" autocomplete="off" name="productAttribute"
					style="width: 370px;text-transform: uppercase;" maxlength="8" id="txtProductAttribute"
					value="<%=frlMemoMappingsVb.getProductAttribute()%>"
					onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);"
					onBlur="fnEnterAlphaNumber(event, this);"> <img
					src="images/nav_screen_23.png" id="imgMrlAttributeStart"
					class="magimg"
					onclick="fnProductAttr('txtProductAttribute','<message:message code='productAttribute'/>')" />
			</td>
		</tr>
		<tr>
			<td id="tdId" style="padding-left:10px " nowrap><message:message code="currencyOperand" /></td>
			<td id="tdID">
			
				<select class='chosen-select'  name="currencyOperand" id="lstCurrencyOperand" style="width:280px;">
				<option name="currencyOperand" value=""><message:message code="select" /></option>
				<% for (Ctr = 0; Ctr < currencyOperandAC.size(); Ctr++){
					vObjAlphaTab = (AlphaSubTabVb) currencyOperandAC.get(Ctr);
					if (frlMemoMappingsVb.getCurrencyOperand().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
					<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
					<%}else{%>
					<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
					<%}}%>
				</select>
			</td>
			<td nowrap id="tdCustomerId" style="padding-top: 10Px;"><message:message code="currency" /></td>
				<td id="tdID">
					<input type="text" onblur="fnEnterOnlyAlpha(event, this);" onkeyup="return fnEnterOnlyAlpha(event,this);" onkeypress="return fnEnterOnlyAlpha(event,this);" style="width: 370px;text-transform: uppercase;" 
					autocomplete="off" maxlength="3" size="20" class=" x-form-text x-form-field" value="<%=frlMemoMappingsVb.getCurrency()%>" id="txtCurrency" name="currency">
					<img src="resources/themes/images/nav_screen_23.png" class="magimg" id="imgBsGl" onclick="fnCurrencyLocal('txtCurrency','','<message:message code='currency' />')"/>
				</td>
		</tr>
		<tr>
			<td nowrap id="tdFinancialAttribute1" style="padding-left:10px "><message:message code="financialAttribute1"/></td>
			<td id="tdID">
				<input type="text" style="width: 272px;text-transform: uppercase" autocomplete="off" size="25" 
				onblur="fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
				maxlength="12" value="<%=frlMemoMappingsVb.getFinancialAttribute1()%>" id="txtFinancialAttribute1" name="financialAttribute1" class=" x-form-text x-form-field">
			</td>
			<td nowrap id="tdFinancialAttribute2" style="padding-top: 10Px;"><message:message code="financialAttribute2"/></td>
			<td id="tdID">
				<input type="text" style="width: 370px;text-transform: uppercase" autocomplete="off" size="25" 
				onblur="fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
				maxlength="12" value="<%=frlMemoMappingsVb.getFinancialAttribute2()%>" id="txtFinancialAttribute2" name="financialAttribute2" class=" x-form-text x-form-field">
			</td>
		</tr>
		<tr>
			<td nowrap id="tdFinancialAttribute3" style="padding-left:10px "><message:message code="financialAttribute3"/></td>
			<td id="tdID">
				<input type="text" style="width: 272px;text-transform: uppercase" autocomplete="off" size="25" 
				onblur="fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
				maxlength="12" value="<%=frlMemoMappingsVb.getFinancialAttribute3()%>" id="txtFinancialAttribute3" name="financialAttribute3" class=" x-form-text x-form-field">
			</td>
		</tr>
		<tr>
			<td colspan="6" id="tdID"><hr id="hrcol"></td>
		</tr>	
		<tr>
			<td colspan="4" id="tdID"><label style="font-size:12px;color: #29ABE1 !important"><message:message code="customers"/></label></td>
		</tr>
		<tr>
			<td nowrap id="tdID" style="padding-left:10px "><message:message code="cbOrgCode"/></td>
			<td id="tdID">
			
			<select class='chosen-select'  name="cbOrgCode" id="lstCbOrgCode" style="width:280px;">
			<option name="cbOrgCode" value="-1"><message:message code="select" /></option>
			<% for (Ctr = 0; Ctr < cbOrgCodeAC.size(); Ctr++){
				vObjAlphaTab = (AlphaSubTabVb) cbOrgCodeAC.get(Ctr);
				if (frlMemoMappingsVb.getCbOrgCode().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
					<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}else{%>
					<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}}%>
			</select>
		</td>
		<td nowrap id="tdID"><message:message code="cbEconomicActCode"/></td>
		<td id="tdID">
		  
			<select class='chosen-select'  name="cbEconomicActCode" id="lstCbEconomicActCode" style="width:378px;">
			<option name="cbEconomicActCode" value="-1"><message:message code="select" /></option>
			<% for (Ctr = 0; Ctr < cbEconomicActAC.size(); Ctr++){
				vObjAlphaTab = (AlphaSubTabVb) cbEconomicActAC.get(Ctr);
				if (frlMemoMappingsVb.getCbEconomicActCode().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
					<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}else{%>
					<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}}%>
			</select>
		</td>
		</tr>
		<tr>
			<td id="tdId" style="padding-left:10px " nowrap><message:message code="domicileOperand" /></td>
			<td id="tdID">
			
				<select class='chosen-select'  name="domicileOperand" id="lstDomicileOperand" style="width: 280px;">
				<option name="domicileOperand" value=""><message:message code="select" /></option>
				<% for (Ctr = 0; Ctr < domicleOperandAC.size(); Ctr++){
					vObjAlphaTab = (AlphaSubTabVb) domicleOperandAC.get(Ctr);
					if (frlMemoMappingsVb.getDomicileOperand().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
					<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
					<%}else{%>
					<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
					<%}}%>
				</select>
			</td>
			<td nowrap id="tdID"><message:message code="cbDomicile" /></td>
		 <td id="tdID">
			<input type="text" style="width: 370px;text-transform: uppercase;" autocomplete="off" 
			size="25" onblur="fnEnterOnlyAlpha(event, this);" onkeyup="return fnEnterOnlyAlpha(event,this);" onkeypress="return fnEnterOnlyAlpha(event,this);" 
			maxlength="2" value="<%=frlMemoMappingsVb.getCbDomicile()%>" id="txtCbDomicile" name="cbDomicile" class=" x-form-text x-form-field">
			<img src="resources/themes/images/nav_screen_23.png" class="magimg" onclick="fnCountryLocal('txtCbDomicile', '','<message:message code='cbDomicile' />')"/>
		</td>
		</tr>
		<tr>
			<td id="tdId" style="padding-left:10px " nowrap><message:message code="nationalityOperand" /></td>
			<td id="tdID">
			
				<select class='chosen-select'  name="nationalityOperand" id="lstNationalityOperand" style="width:280px;">
				<option name="nationalityOperand" value=""><message:message code="select" /></option>
				<% for (Ctr = 0; Ctr < nationalityOperandAC.size(); Ctr++){
					vObjAlphaTab = (AlphaSubTabVb) nationalityOperandAC.get(Ctr);
					if (frlMemoMappingsVb.getNationalityOperand().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
					<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
					<%}else{%>
					<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
					<%}}%>
				</select>
			</td>
			<td nowrap id="tdID"><message:message code="cbNationality" /></td>
		 <td id="tdID">
			<input type="text" style="width: 370px;text-transform: uppercase;" autocomplete="off" 
			size="25" onblur="fnEnterOnlyAlpha(event, this);" onkeyup="return fnEnterOnlyAlpha(event,this);" onkeypress="return fnEnterOnlyAlpha(event,this);" 
			maxlength="2" value="<%=frlMemoMappingsVb.getCbNationality()%>" id="txtCbNationality" name="cbNationality" class=" x-form-text x-form-field">
			<img src="resources/themes/images/nav_screen_23.png" class="magimg" onclick="fnCountryLocal('txtCbNationality', '','<message:message code='cbNationality' />')"/>
		</td>
		</tr>
		<tr>
			<td id="tdId" style="padding-left:10px " nowrap><message:message code="residenceOperand" /></td>
			<td id="tdID">
			
				<select class='chosen-select'  name="residenceOperand" id="lstResidenceOperand" style="width:280px;">
				<option name="residenceOperand" value=""><message:message code="select" /></option>
				<% for (Ctr = 0; Ctr < residencyOperandAC.size(); Ctr++){
					vObjAlphaTab = (AlphaSubTabVb) residencyOperandAC.get(Ctr);
					if (frlMemoMappingsVb.getResidenceOperand().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
					<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
					<%}else{%>
					<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
					<%}}%>
				</select>
			</td>
			<td nowrap id="tdID"><message:message code="cbResidence" /></td>
			 <td id="tdID">
				<input type="text" style="width: 370px;text-transform: uppercase;" autocomplete="off" 
				size="25" onblur="fnEnterOnlyAlpha(event, this);" onkeyup="return fnEnterOnlyAlpha(event,this);" onkeypress="return fnEnterOnlyAlpha(event,this);" 
				maxlength="2" value="<%=frlMemoMappingsVb.getCbResidence()%>" id="txtCbResidence" name="cbResidence" class=" x-form-text x-form-field">
				<img src="resources/themes/images/nav_screen_23.png" class="magimg" onclick="fnCountryLocal('txtCbResidence', '','<message:message code='cbResidence' />')"/>
			</td>
		</tr>
		<tr>
			<td nowrap id="tdID" style="padding-left:10px "><message:message code="naicsCode" /></td>
			 <td id="tdID">
				<input type="text" style="width: 272px;text-align:right" autocomplete="off" 
				size="25" onkeypress="return blockNonNumbers(this, event, false, false);" onKeyUp="blockNonNumbers(this, event, false, false);" 
				maxlength="6" value="<%=frlMemoMappingsVb.getNaicsCode()%>" id="txtNaicsCode" name="naicsCode" class=" x-form-text x-form-field">
				<img src="resources/themes/images/nav_screen_23.png" class="magimg" onclick="fnNaicsCodesLocal('txtNaicsCode', '', '<message:message code='naicsCode' />')"/>
			</td>
		</tr>
		<tr>
			<td colspan="6" id="tdID"><hr id="hrcol"></td>
		</tr>	
		<tr>
			<td colspan="4" id="tdID"><label style="font-size:12px;color: #29ABE1 !important"><message:message code="contracts"/></label></td>
		</tr>
		<tr>
			<td nowrap id="tdID" style="padding-left:10px "><message:message code="cbOrgCOde1"/></td>
			<td id="tdID">
			
			<select class='chosen-select'  name="cbOrgCode1" id="lstCbOrgCode1" style="width:280px;">
			<option name="cbOrgCode1" value="-1"><message:message code="select" /></option>
			<% for (Ctr = 0; Ctr < cbOrgCode1AC.size(); Ctr++){
				vObjAlphaTab = (AlphaSubTabVb) cbOrgCode1AC.get(Ctr);
				if (frlMemoMappingsVb.getCbOrgCode1().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
				<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}else{%>
				<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}}%>
			</select>
		</td>
			<td nowrap id="tdID"><message:message code="cbOrgCOde2"/></td>
			<td id="tdID">
			  
				<select class='chosen-select'  name="cbOrgCode2" id="lstCbOrgCode2" style="width:378px;">
				<option name="cbOrgCode2" value="-1"><message:message code="select" /></option>
				<% for (Ctr = 0; Ctr < cbOrgCode2AC.size(); Ctr++){
					vObjAlphaTab = (AlphaSubTabVb) cbOrgCode2AC.get(Ctr);
					if (frlMemoMappingsVb.getCbOrgCode2().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
					<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
					<%}else{%>
					<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
					<%}}%>
				</select>
			</td>
		</tr>
		<tr>
		<td nowrap id="tdID" style="padding-left:10px "><message:message code="cbOrgCOde3"/></td>
		<td id="tdID">
		  
			<select class='chosen-select'  name="cbOrgCode3" id="lstCbOrgCode3" style="width:280px;">
			<option name="cbOrgCode3" value="-1"><message:message code="select" /></option>
			<% for (Ctr = 0; Ctr < cbOrgCode3AC.size(); Ctr++){
				vObjAlphaTab = (AlphaSubTabVb) cbOrgCode3AC.get(Ctr);
				if (frlMemoMappingsVb.getCbOrgCode3().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
				<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}else{%>
				<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}}%>
			</select>
		</td>
	</tr>
	<tr>
			<td nowrap id="tdID" style="padding-left:10px "><message:message code="daysRemainingMatStart" /></td>
				<td id="tdID"><input type="text" style="width: 272px;text-align: right;"
					autocomplete="off" size="25" maxlength="6"
					onkeypress="return blockNonNumbers(this, event, false, false);" onKeyUp="blockNonNumbers(this, event, false, false);"
					value="<%=frlMemoMappingsVb.getDaysRemainingMatStart()%>" id="txtDaysRemainingMatStart"
				    name="daysRemainingMatStart" class=" x-form-text x-form-field">
			</td>
			<td nowrap id="tdID"><message:message code="daysRemainingMatEnd" /></td>
				<td id="tdID"><input type="text" style="width: 370px;text-align: right;"
					autocomplete="off" size="25" maxlength="6"
					onkeypress="return blockNonNumbers(this, event, false, false);" onKeyUp="blockNonNumbers(this, event, false, false);"
					value="<%=frlMemoMappingsVb.getDaysRemainingMatEnd()%>" id="txtDaysRemainingMatEnd"
				    name="daysRemainingMatEnd" class=" x-form-text x-form-field">
			</td>
		</tr>
		<tr>
			<td nowrap id="tdID" style="padding-left:10px "><message:message code="daysStartMatStart" /></td>
				<td id="tdID"><input type="text" style="width: 272px;text-align: right;"
					autocomplete="off" size="25" maxlength="6"
					onkeypress="return blockNonNumbers(this, event, false, false);" onKeyUp="blockNonNumbers(this, event, false, false);"
					value="<%=frlMemoMappingsVb.getDaysStartMatStart()%>" id="txtDaysStartMatStart"
				    name="daysStartMatStart" class=" x-form-text x-form-field">
			</td>
			<td nowrap id="tdID"><message:message code="daysStartMatEnd" /></td>
				<td id="tdID"><input type="text" style="width: 370px;text-align: right;"
					autocomplete="off" size="25" maxlength="6"
					onkeypress="return blockNonNumbers(this, event, false, false);" onKeyUp="blockNonNumbers(this, event, false, false);"
					value="<%=frlMemoMappingsVb.getDaysStartMatEnd()%>" id="txtDaysStartMatEnd"
				    name="daysStartMatEnd" class=" x-form-text x-form-field">
			</td>
		</tr>
		<tr>
		<td id="tdSourceId" style="padding-left:10px " nowrap><message:message code="sourceId" /></td>
			<td id="tdID">
			
				<select class='chosen-select'  name="sourceId" id="lstSourceId" style="width:280px;">
				<option name="sourceId" value=""><message:message code="select" /></option>
				<%
					for (Ctr = 0; Ctr < sourceIdAC.size(); Ctr++){
							vObjNumTab = (NumSubTabVb) sourceIdAC.get(Ctr);
							if(ValidationUtil.isValid(frlMemoMappingsVb.getSourceId())){
							if (Integer.parseInt(frlMemoMappingsVb.getSourceId()) == vObjNumTab
									.getNumSubTab()) {
				%>
					<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
				<%}}else{%>
					<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
				<%}}%>
				</select>
			</td>
		</tr>
		<tr>
			<td nowrap id="tdID" style="padding-left:10px "><message:message code="dealType" /></td>
			 <td id="tdID">
				<input type="text" style="width: 272px;text-transform: uppercase;" autocomplete="off" 
				size="25" onblur="fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
				maxlength="20" value="<%=frlMemoMappingsVb.getDealType()%>" id="txtDealType" name="dealType" class=" x-form-text x-form-field">
			</td>
			<td nowrap id="tdID"><message:message code="DealSubType" /></td>
			 <td id="tdID">
				<input type="text" style="width: 370px;text-transform: uppercase;" autocomplete="off" 
				size="25" onblur="fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
				maxlength="40" value="<%=frlMemoMappingsVb.getDealSubType()%>" id="txtDealSubType" name="dealSubType" class=" x-form-text x-form-field">
			</td>
		</tr>
		<tr>
			<td nowrap id="tdID" style="padding-left:10px "><message:message code="issueCategory"/></td>
			<td id="tdID">
			  
				<select class='chosen-select'  name="issueCategory" id="lstIssueCategory" style="width:280px;">
				<option name="issueCategory" value=""><message:message code="select" /></option>
				<% for (Ctr = 0; Ctr < issueCategoryAC.size(); Ctr++){
					vObjAlphaTab = (AlphaSubTabVb) issueCategoryAC.get(Ctr);
					if (frlMemoMappingsVb.getIssueCategory().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
					<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
					<%}else{%>
					<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
					<%}}%>
				</select>
			</td>
			<td nowrap id="tdID"><message:message code="issueType"/></td>
			<td id="tdID">
			  
				<select class='chosen-select'  name="issueType" id="lstIssueType" style="width:378px;">
				<option name="issueType" value=""><message:message code="select" /></option>
				<% for (Ctr = 0; Ctr < issueTypeAC.size(); Ctr++){
					vObjAlphaTab = (AlphaSubTabVb) issueTypeAC.get(Ctr);
					if (frlMemoMappingsVb.getIssueType().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
					<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
					<%}else{%>
					<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
					<%}}%>
				</select>
			</td>
		</tr>
		<tr>
		<td nowrap id="tdID" style="padding-left:10px "><message:message code="issuePortfolioType"/></td>
			<td id="tdID">
			  
				<select class='chosen-select'  name="issuePortfolioType" id="lstIssuePortfolioType" style="width:280px;">
				<option name="issuePortfolioType" value=""><message:message code="select" /></option>
				<% for (Ctr = 0; Ctr < issuePortfolioTypeAC.size(); Ctr++){
					vObjAlphaTab = (AlphaSubTabVb) issuePortfolioTypeAC.get(Ctr);
					if (frlMemoMappingsVb.getIssuePortfolioType().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
					<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
					<%}else{%>
					<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
					<%}}%>
				</select>
			</td>
			<td nowrap id="tdID"><message:message code="quotedUnquoted1"/></td>
			<td id="tdID">
			  
				<select class='chosen-select'  name="quotedUnquoted" id="lstQuotedUnquoted" style="width:378px;">
				<option name="quotedUnquoted" value=""><message:message code="select" /></option>
				<% for (Ctr = 0; Ctr < quotedUnquotedAC.size(); Ctr++){
					vObjAlphaTab = (AlphaSubTabVb) quotedUnquotedAC.get(Ctr);
					if (frlMemoMappingsVb.getQuotedUnquoted().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
					<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
					<%}else{%>
					<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
					<%}}%>
				</select>
			</td>
		</tr>
		<tr>
		<td nowrap id="tdID" style="padding-left:10px "><message:message code="IssueGovtNongov"/></td>
			<td id="tdID">
			  
				<select class='chosen-select'  name="issueGovtNongov" id="lstIssueGovtNongov" style="width:280px;">
				<option name="issueGovtNongov" value=""><message:message code="select" /></option>
				<% for (Ctr = 0; Ctr < issueGovtNonGovtAC.size(); Ctr++){
					vObjAlphaTab = (AlphaSubTabVb) issueGovtNonGovtAC.get(Ctr);
					if (frlMemoMappingsVb.getIssueGovtNongov().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
					<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
					<%}else{%>
					<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
					<%}}%>
				</select>
			</td>
			<td nowrap id="tdID"><message:message code="issueMarketType"/></td>
			<td id="tdID">
				<select class='chosen-select'  name="issueMarketType" id="lstIssueMarketType" style="width:378px;">
				<option name="issueMarketType" value=""><message:message code="select" /></option>
				<% for (Ctr = 0; Ctr < issueMarketTypeAC.size(); Ctr++){
					vObjAlphaTab = (AlphaSubTabVb) issueMarketTypeAC.get(Ctr);
					if (frlMemoMappingsVb.getIssueMarketType().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
					<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
					<%}else{%>
					<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
					<%}}%>
				</select>
			</td>
		</tr>
		<tr>
		<td nowrap id="tdID" style="padding-left:10px "><message:message code="fixedFloatingInd"/></td>
			<td id="tdID">
			  
				<select class='chosen-select'  name="fixedFloatingInd" id="lstFixedFloatingInd" style="width:280px;">
				<option name="fixedFloatingInd" value=""><message:message code="select" /></option>
				<% for (Ctr = 0; Ctr < fixedFolatingIndAC.size(); Ctr++){
					vObjAlphaTab = (AlphaSubTabVb) fixedFolatingIndAC.get(Ctr);
					if (frlMemoMappingsVb.getFixedFloatingInd().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
					<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
					<%}else{%>
					<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
					<%}}%>
				</select>
			  </div>
			</td>
		<td nowrap id="tdID"><message:message code="optionType"/></td>
			<td id="tdID">
			  
				<select class='chosen-select'  name="optionType" id="lstOptionType" style="width:378px;">
				<option name="optionType" value=""><message:message code="select" /></option>
				<% for (Ctr = 0; Ctr < optionTypeAC.size(); Ctr++){
					vObjAlphaTab = (AlphaSubTabVb) optionTypeAC.get(Ctr);
					if (frlMemoMappingsVb.getOptionType().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
					<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
					<%}else{%>
					<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
					<%}}%>
				</select>
			</td>
		</tr>
		<tr>
		<td nowrap id="tdID" style="padding-left:10px "><message:message code="putCallIndicator"/></td>
			<td id="tdID">
			  
				<select class='chosen-select'  name="putCallInd" id="lstPutCallInd" style="width:280px;">
				<option name="putCallInd" value=""><message:message code="select" /></option>
				<% for (Ctr = 0; Ctr < putCalIndiAC.size(); Ctr++){
					vObjAlphaTab = (AlphaSubTabVb) putCalIndiAC.get(Ctr);
					if (frlMemoMappingsVb.getPutCallInd().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
					<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
					<%}else{%>
					<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
					<%}}%>
				</select>
			</td>
			<td nowrap id="tdID"><message:message code="hedgeTradingIndicator"/></td>
			<td id="tdID">
			  
				<select class='chosen-select'  name="hedgeTradingInd" id="lstHedgeTradingInd" style="width:378px;">
				<option name="hedgeTradingInd" value=""><message:message code="select" /></option>
				<% for (Ctr = 0; Ctr < hedgeTradingAC.size(); Ctr++){
					vObjAlphaTab = (AlphaSubTabVb) hedgeTradingAC.get(Ctr);
					if (frlMemoMappingsVb.getHedgeTradingInd().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
					<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
					<%}else{%>
					<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
					<%}}%>
				</select>
			</td>
		</tr>
		<tr>
			<td nowrap id="tdID" style="padding-left:10px "><message:message code="portfolioType"/></td>
			<td id="tdID">
			  
				<select class='chosen-select'  name="portfolioType" id="lstPortfolioType" style="width:280px;">
				<option name="portfolioType" value=""><message:message code="select" /></option>
				<% for (Ctr = 0; Ctr < portfolioTypeAC.size(); Ctr++){
					vObjAlphaTab = (AlphaSubTabVb) portfolioTypeAC.get(Ctr);
					if (frlMemoMappingsVb.getPortfolioType().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
					<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
					<%}else{%>
					<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
					<%}}%>
				</select>
			</td>
		</tr>
		<tr>
			<td nowrap id="tdID" style="padding-left:10px "><message:message code="contractAttribute1"/></td>
			<td id="tdID">
			  
				<select class='chosen-select'  name="contractAttribute1" id="lstContractAttribute1" style="width:280px;">
				<option name="contractAttribute1" value=""><message:message code="select" /></option>
				<% for (Ctr = 0; Ctr < contractAttribute1AC.size(); Ctr++){
					vObjAlphaTab = (AlphaSubTabVb) contractAttribute1AC.get(Ctr);
					if (frlMemoMappingsVb.getContractAttribute1().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
					<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
					<%}else{%>
					<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
					<%}}%>
				</select>
			</td>
			<td nowrap id="tdID"><message:message code="contractAttribute2"/></td>
			<td id="tdID">
			  
				<select class='chosen-select'  name="contractAttribute2" id="lstContractAttribute2" style="width:378px;">
				<option name="contractAttribute2" value=""><message:message code="select" /></option>
				<% for (Ctr = 0; Ctr < contractAttribute2AC.size(); Ctr++){
					vObjAlphaTab = (AlphaSubTabVb) contractAttribute2AC.get(Ctr);
					if (frlMemoMappingsVb.getContractAttribute2().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
					<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
					<%}else{%>
					<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
					<%}}%>
				</select>
			</td>
		</tr>
		<tr>
			<td nowrap id="tdID" style="padding-left:10px "><message:message code="contractAttribute3"/></td>
			<td id="tdID">
			  
				<select class='chosen-select'  name="contractAttribute3" id="lstContractAttribute3" style="width:280px;">
				<option name="contractAttribute3" value=""><message:message code="select" /></option>
				<% for (Ctr = 0; Ctr < contractAttribute3AC.size(); Ctr++){
					vObjAlphaTab = (AlphaSubTabVb) contractAttribute2AC.get(Ctr);
					if (frlMemoMappingsVb.getContractAttribute3().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
					<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
					<%}else{%>
					<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
					<%}}%>
				</select>
			</td>
		</tr>
		<tr>
		<td nowrap id="tdID"></td>
		</tr>	
</table>
	<% if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length() > 0){
		if("F".equalsIgnoreCase(strSeverity)){%>
			<script>
			actionType = '<%=ValidationUtil.isValid(frlMemoMappingsVb.getPreviousActionType())? frlMemoMappingsVb.getPreviousActionType() : actionType%>';
			<%if(exceptionCode.getErrorCode()==16){%>
				actionType = 'Delete';
			<%}%>
			$.msgBox({
					title:"<message:message code='error' javaScriptEscape='true' />",
				    content:"<%=strResult%>",
				    type:"error"
				});
			</script>	
	<%}else if("S".equalsIgnoreCase(strSeverity)){%>
			<script>
				$.msgBox({
				    title:"<message:message code='success' javaScriptEscape='true'/>",
				    content:"<%=strResult%>"
				});
				var limit = document.frmFrlMemoMappings.elements.length;
				for (i=0;i<limit;i++) {
					document.frmFrlMemoMappings.elements[i].disabled = true;
				}
			</script>
	<%}}%>
	<% if(!"Clear".equalsIgnoreCase(actionType) && ("S".equalsIgnoreCase(strSeverity))){%>
	<script language="JavaScript">
		disableKeyFields(true);
	</script>
	<% }%>
	<%if(!"Clear".equalsIgnoreCase(actionType) && ("F".equalsIgnoreCase(strSeverity)) && exceptionCode.getErrorCode()==20){%>
	<script language="JavaScript">
		disableKeyFields(false);
	</script>
	<%}%>
	<script type="text/javascript">
	$(function() {
		$('#txtDateLastBackup').datepick();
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
							<% if (frlMemoMappingsVb.getMaker() != 0){%> <%=frlMemoMappingsVb.getMaker()%> 
							<input type="hidden" name="htxtmainverifier" value="<%=frlMemoMappingsVb.getMaker()%>"/><%}%>					
						</td>
						<td nowrap width="33.3%" style="padding-top:3px;padding-bottom:3px;">
							<b><message:message code="name"/>&nbsp;:&nbsp;&nbsp;</b>
							<% if (frlMemoMappingsVb.getMaker() != 0){%> <%=frlMemoMappingsVb.getMakerName()%> <%}%>
							<input type="hidden" name="makerName" value="<%=frlMemoMappingsVb.getMakerName()%>"/>
						</td>
						<td nowrap style="float: right;padding-top:3px;padding-bottom:3px; padding-right: 10px;">
							<div style="width:190px;text-align: left;">
								<b><message:message code="dateCreated"/>&nbsp;&nbsp;:&nbsp;&nbsp;</b>
								<%=frlMemoMappingsVb.getDateCreation()%>
								<input type="hidden" name="dateCreation" value="<%=frlMemoMappingsVb.getDateCreation()%>"/>
							</div>
						</td>
					</tr>
			</table>
			<table border="0"  cellpadding="0" cellspacing="0"  id="makerTable1" width="98%">
					<tr style="background-color: #C9D8EB;">
					<td nowrap width="43.3%" style="padding-left:10px;padding-top:3px;padding-bottom:3px;">
						<b><message:message code="verifier" />&nbsp;:&nbsp;&nbsp;</b>
						<%if (frlMemoMappingsVb.getVerifier() != 0){%> <%=frlMemoMappingsVb.getVerifier()%> 
						<input type="hidden" name="htxtmainverifier" value="<%=frlMemoMappingsVb.getVerifier()%>"/><%}%>					
					</td>
					<td nowrap width="33.3%" style="padding-top:3px;padding-bottom:3px;">
						<b><message:message code="name" />&nbsp;:&nbsp;&nbsp;</b>
						<% if (frlMemoMappingsVb.getVerifier() != 0){%> <%=frlMemoMappingsVb.getVerifierName()%> <%}%>
						<input type="hidden" name="verifierName" value="<%=frlMemoMappingsVb.getVerifierName()%>"/>
					</td>
					<td nowrap style="float: right;padding-top:3px;padding-bottom:3px; padding-right: 10px;">
						<div style="width:190px;text-align: left;">
							<b><message:message code="dateModified" />&nbsp;:&nbsp;&nbsp;</b>
							<%=frlMemoMappingsVb.getDateLastModified()%>
							<input type="hidden" name="dateLastModified" value="<%=frlMemoMappingsVb.getDateLastModified()%>"/>
						</div>
					</td>
					</tr>
			</table>
		</div>
  </div>
	<%}%>
<div id="lightcontentreview" class="white_overlaycontentreview">
		<div class="wowwindow-controlbar">
			<div onclick="lightclosereview();" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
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
		<span class="wowwindow-title"><message:message code="frlMemoMappingsQuery" /></span>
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