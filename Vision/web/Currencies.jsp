<%@page import="com.vision.util.ValidationUtil"%>
<%@include file="taglib_includes.jsp" %>
<%@include file="MagnifierFunction.jsp"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@page import="com.vision.wb.CurrenciesWb"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.vb.CurrenciesVb"%>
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
	CurrenciesVb vObjMain = null;
	NumSubTabVb vObjNumTab   = null;
	AlphaSubTabVb vObjAlphaTab = null;
	ArrayList arrListinterestBasis = null; 
	ArrayList arrListcbMajorCcy =  null ; 
	ArrayList arrListfinMajorCcy = null ; 
	ArrayList arrListccyAttribute1 = null ;
	ArrayList arrListccyAttribute2 = null ;
	ArrayList arrListccyAttribute3 = null ;
	ArrayList arrListccyAttribute4 = null ;
	ArrayList arrListccyAttribute5 = null ;
	ArrayList arrListccyAttribute6 = null ;
	ArrayList arrListccyAttribute7 = null ;
	ArrayList arrListccyAttribute8 = null ;
	ArrayList arrListccyAttribute9 = null ;
	ArrayList arrListccyAttribute10 = null ;
	ArrayList arrListccyAttribute11 = null ;
	ArrayList arrListccyAttribute12 = null ;
	ArrayList arrListccyAttribute13 = null ;
	ArrayList arrListccyAttribute14 = null ;
	ArrayList arrListccyAttribute15 = null ;
	ArrayList arrListccyAttribute16 = null ;
	ArrayList arrListccyAttribute17 = null ;
	ArrayList arrListccyAttribute18 = null ;
	ArrayList arrListccyAttribute19 = null ;
	ArrayList arrListccyAttribute20 = null ;
	ArrayList arrListccyAttribute21 = null ;
	ArrayList arrListccyAttribute22 = null ;
	ArrayList arrListccyAttribute23 = null ;
	ArrayList arrListccyAttribute24 = null ;
	ArrayList arrListccyAttribute25 = null ;
	ArrayList arrListccyAttribute26 = null ;
	ArrayList arrListccyAttribute27 = null ;
	ArrayList arrListccyAttribute28 = null ;
	ArrayList arrListccyAttribute29 = null ;
	ArrayList arrListccyAttribute30 = null ;
	ArrayList arrListTableStatus = null ;
	ArrayList arrListRecordIndicator = null ;
	ExceptionCode exceptionCode = null;
	
//	CurrenciesWb currenciesWb = (CurrenciesWb)SpringBeanFinder.lookUp("CurrenciesWb");
	HttpSession httpses = request.getSession();
	int queryPopupLength = -1;
	if(session.getAttribute("QueryPopupResult")!=null){
		String listResult =(String) session.getAttribute("QueryPopupResult");
		queryPopupLength = Integer.parseInt(listResult);
	}
	if(httpses.getAttribute("pageLoadValues") != null){
		List list = (ArrayList)httpses.getAttribute("pageLoadValues");
		if (list != null && list.size()>0){
		arrListTableStatus = (ArrayList) list.get(0);
		arrListRecordIndicator = (ArrayList) list.get(1);
		arrListinterestBasis =  (ArrayList) list.get(2);  
		arrListcbMajorCcy =  (ArrayList) list.get(3);     
		arrListfinMajorCcy =  (ArrayList) list.get(4);    
		arrListccyAttribute1 =  (ArrayList) list.get(5);  
		arrListccyAttribute2 =  (ArrayList) list.get(6);  
		arrListccyAttribute3 =  (ArrayList) list.get(7);  
		arrListccyAttribute4 =  (ArrayList) list.get(8);  
		arrListccyAttribute5 =  (ArrayList) list.get(9);  
		arrListccyAttribute6 =  (ArrayList) list.get(10); 
		arrListccyAttribute7 =  (ArrayList) list.get(11); 
		arrListccyAttribute8 =  (ArrayList) list.get(12); 
		arrListccyAttribute9 =  (ArrayList) list.get(13); 
		arrListccyAttribute10 =  (ArrayList) list.get(14);
		arrListccyAttribute11 =  (ArrayList) list.get(15);
		arrListccyAttribute12 =  (ArrayList) list.get(16);
		arrListccyAttribute13 =  (ArrayList) list.get(17);
		arrListccyAttribute14 =  (ArrayList) list.get(18);
		arrListccyAttribute15 =  (ArrayList) list.get(19);
		arrListccyAttribute16 =  (ArrayList) list.get(20);
		arrListccyAttribute17 =  (ArrayList) list.get(21);
		arrListccyAttribute18 =  (ArrayList) list.get(22);
		arrListccyAttribute19 =  (ArrayList) list.get(23);
		arrListccyAttribute20 =  (ArrayList) list.get(24);
		arrListccyAttribute21 =  (ArrayList) list.get(25);
		arrListccyAttribute22 =  (ArrayList) list.get(26);
		arrListccyAttribute23 =  (ArrayList) list.get(27);
		arrListccyAttribute24 =  (ArrayList) list.get(28);
		arrListccyAttribute25 =  (ArrayList) list.get(29);
		arrListccyAttribute26 =  (ArrayList) list.get(30);
		arrListccyAttribute27 =  (ArrayList) list.get(31);
		arrListccyAttribute28 =  (ArrayList) list.get(32);
		arrListccyAttribute29 =  (ArrayList) list.get(33);
		arrListccyAttribute30 =  (ArrayList) list.get(34);
		}		
	}
	if("Clear".equalsIgnoreCase(actionType)){
		vObjMain = new CurrenciesVb();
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
		vObjMain = (CurrenciesVb)exceptionCode.getOtherInfo();
		actionType = exceptionCode.getActionType();
	}
	if(request.getAttribute("QueryResults") != null){
		List queryList = (ArrayList)request.getAttribute("QueryResults");
		actionType = (String)queryList.get(0);
		exceptionCode = (ExceptionCode)queryList.get(1);
		vObjMain = (CurrenciesVb)exceptionCode.getOtherInfo();
		if(exceptionCode.getErrorCode()==16){
			strSeverity = "F";
			strResult = exceptionCode.getErrorMsg();
		}
	}
	String popup  ="";
	String locale = (String)session.getAttribute("locale");
	%>
<script type="text/javascript" src="js/jquery.dataTables.js"></script>
<script>
var dbStatus = '<%=vObjMain.getDbStatus()%>';
screenVerificationReqd = '<%=vObjMain.isVerificationRequired()%>';
actionType = '<%=actionType%>';
recordMaker = '<%=vObjMain.getMaker()%>';
recordIndicator = '<%=vObjMain.getRecordIndicator()%>';
actionSeverity = '<%=strSeverity%>';
function fnUpdateRestrication(){
	if(updateRestriction == "Y"){
		if(stringHasValue(updateRestCountry)){
			document.frmCurrencies.txtCountry.value = updateRestCountry;
			document.frmCurrencies.txtCountry.disabled = true;
			$("#imgCountry").removeAttr('onclick');
			$("#imgCountry").css('cursor','default');
		}
	}
}
function disableKeyFields(disableValue){
	document.frmCurrencies.txtCurrency.disabled = disableValue;
	document.frmCurrencies.lstRecordIndicator.disabled = disableValue;
	$('#lstRecordIndicator').trigger("liszt:updated");
}
function fnClear(){
	$("#txtCsrfPreventionSalt").prop("disabled",false);
	fnSubmitForm("clearCurrencies.html","frmCurrencies");
}
function fnCopy(){
	document.getElementById('idPreviousActionType').value = 'Copy';
	if(document.getElementById("divMakerVerifier1")){
		document.getElementById("divMakerVerifier1").style.display='none';
	}
	fnSetProfile('<%=vObjMain.getRecordIndicator() == -1 ? 0 : vObjMain.getRecordIndicator()%>','Copy','<%=vObjMain.isVerificationRequired()%>','<%=vObjMain.getMaker()%>',currentMaker, pAdd, pModify, pDelete, pInquiry, pVerification);	
	disableKeyFields(false);
	fnUpdateRestrication();
}
var ajx_req1;
function fnQuery(){
$('#txtCurrency').val($('#txtCurrency').val().toUpperCase());
	document.getElementById('lightcontentreview').style.display='none';
	document.getElementById('fadecontentreview').style.display='none';
	<%if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length()>0){%>
		sessionStorage.removeItem("popup");
		disableKeyFields(false);
			$("#txtCsrfPreventionSalt").prop("disabled",false);
		fnSubmitForm("queryCurrencies.html","frmCurrencies");	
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
		queryString = $("#frmCurrencies").serialize();
	    if(ajx_req1){
		  	ajx_req1.abort();
	   	}
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'queryPopupCurrencies.html?'+queryString,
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
	isReviewWindowOpen=true;
	var currency = '';
	if(document.getElementById('txtCurrency')){
		currency=document.getElementById('txtCurrency').value;
	}
	var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
	var queryString='';
	queryString=queryString+'currency='+currency;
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
 	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'reviewCurrencies.html?'+queryString,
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
function fnValidate(){
$('#txtCurrency').val($('#txtCurrency').val().toUpperCase());
	if(!stringHasValue(document.getElementById('txtCurrency').value)){
		$.msgBox({
			title:"<message:message code='currency' javaScriptEscape='true' />",
		    content:"<message:message code='alertCurrency' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('txtCurrency').focus(); }
		});
		return false;
	}
	if(!stringHasValue(document.getElementById('txtCcyDescription').value)){
		$.msgBox({
			title:"<message:message code='description' javaScriptEscape='true' />",
		    content:"<message:message code='alertDescription' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('txtCcyDescription').focus(); }
		});
		return false;
	}
	//Validation for the field [Country]
	if(!stringHasValue(document.getElementById('txtCountry').value)){
		$.msgBox({
			title:"<message:message code='country' javaScriptEscape='true' />",
		    content:"<message:message code='alertCountry' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('txtCountry').focus(); }
		});
		return false;
	}
	if(!stringHasValue(document.getElementById('txtUnitsPrecision').value)){
		$.msgBox({
			title:"<message:message code='unitsPrecision' javaScriptEscape='true' />",
		    content:"<message:message code='alertUnitsPrecision' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('txtUnitsPrecision').focus(); }
		});
		return false;
	}
	if((stringHasValue(document.getElementById('txtUnitsPrecision').value) && (document.getElementById('txtUnitsPrecision').value > 7))){
		showAlert("<message:message code='unitsPrecision' javaScriptEscape='true' />", "<message:message code='alertUnitPrecisionDigit' javaScriptEscape='true' />", "error", 'txtUnitsPrecision');
		return false;
	}
	//Validation for the field [Country]
	if (document.getElementById('lstCbMajorCcy').value =='-1'){
		$.msgBox({
			title:"<message:message code='cbMajorCcy' javaScriptEscape='true' />",
		    content:"<message:message code='alertCBMajorCcy' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { 
		    $('#lstCbMajorCcy').chosen().trigger("liszt:activate");
		    document.getElementById('lstCbMajorCcy').focus(); }
		});
		return false;
	}
	//Validation for the field [lstGeogConcentrationCode]
	if (document.getElementById('lstFinMajorCcy').value =='-1'){
		$.msgBox({
			title:"<message:message code='finMajorCcy' javaScriptEscape='true' />",
		    content:"<message:message code='alertFinMajorCcy' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { 
		    $('#lstFinMajorCcy').chosen().trigger("liszt:activate");
		    document.getElementById('lstFinMajorCcy').focus(); }
		});
		return false;
	}
	if (document.getElementById('lstInterestBasis').value =='-1'){
		$.msgBox({
			title:"<message:message code='interestbasis' javaScriptEscape='true' />",
		    content:"<message:message code='alertInterestBasis' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { 
		    $('#lstInterestBasis').chosen().trigger("liszt:activate");
		    document.getElementById('lstInterestBasis').focus(); }
		});
		return false;
	}
	if (document.getElementById('lstCcyAttribute1').value =='-1'){
		$.msgBox({
			title:"<message:message code='attribute1' javaScriptEscape='true' />",
		    content:"<message:message code='alertAttribute1' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { 
		    $('#lstCcyAttribute1').chosen().trigger("liszt:activate");
		    document.getElementById('lstCcyAttribute1').focus(); }
		});
		return false;
	}
	if (document.getElementById('lstCcyAttribute2').value =='-1'){
		$.msgBox({
			title:"<message:message code='attribute2' javaScriptEscape='true' />",
		    content:"<message:message code='alertAttribute2' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { 
		    $('#lstCcyAttribute2').chosen().trigger("liszt:activate");
		    document.getElementById('lstCcyAttribute2').focus(); }
		});
		return false;
	}
	if (document.getElementById('lstCcyAttribute3').value =='-1'){
		$.msgBox({
			title:"<message:message code='attribute3' javaScriptEscape='true' />",
		    content:"<message:message code='alertAttribute3' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { 
		    $('#lstCcyAttribute3').chosen().trigger("liszt:activate");
		    document.getElementById('lstCcyAttribute3').focus(); }
		});
		return false;
	}
	if (document.getElementById('lstCcyAttribute4').value =='-1'){
		$.msgBox({
			title:"<message:message code='attribute4' javaScriptEscape='true' />",
		    content:"<message:message code='alertAttribute4' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() {
		    $('#lstCcyAttribute4').chosen().trigger("liszt:activate"); 
		    document.getElementById('lstCcyAttribute4').focus(); }
		});
		return false;
	}
	if (document.getElementById('lstCcyAttribute5').value =='-1'){
		$.msgBox({
			title:"<message:message code='attribute5' javaScriptEscape='true' />",
		    content:"<message:message code='alertAttribute5' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { 
		    $('#lstCcyAttribute5').chosen().trigger("liszt:activate");
		    document.getElementById('lstCcyAttribute5').focus(); }
		});
		return false;
	}
	if (document.getElementById('lstCcyAttribute6').value =='-1'){
		$.msgBox({
			title:"<message:message code='attribute6' javaScriptEscape='true' />",
		    content:"<message:message code='alertAttribute6' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { 
		    $('#lstCcyAttribute6').chosen().trigger("liszt:activate");
		    document.getElementById('lstCcyAttribute6').focus(); }
		});
		return false;
	}
	if (document.getElementById('lstCcyAttribute7').value =='-1'){
		$.msgBox({
			title:"<message:message code='attribute7' javaScriptEscape='true' />",
		    content:"<message:message code='alertAttribute7' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { 
		    $('#lstCcyAttribute7').chosen().trigger("liszt:activate");
		    document.getElementById('lstCcyAttribute7').focus(); }
		});
		return false;
	}
	if (document.getElementById('lstCcyAttribute8').value =='-1'){
		$.msgBox({
			title:"<message:message code='attribute8' javaScriptEscape='true' />",
		    content:"<message:message code='alertAttribute8' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { 
		    $('#lstCcyAttribute8').chosen().trigger("liszt:activate");
		    document.getElementById('lstCcyAttribute8').focus(); }
		});
		return false;
	}
	if (document.getElementById('lstCcyAttribute9').value =='-1'){
		$.msgBox({
			title:"<message:message code='attribute9' javaScriptEscape='true' />",
		    content:"<message:message code='alertAttribute9' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { 
		    $('#lstCcyAttribute9').chosen().trigger("liszt:activate");
		    document.getElementById('lstCcyAttribute9').focus(); }
		});
		return false;
	}
	if (document.getElementById('lstCcyAttribute10').value =='-1'){
		$.msgBox({
			title:"<message:message code='attribute10' javaScriptEscape='true' />",
		    content:"<message:message code='alertAttribute10' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { 
		    $('#lstCcyAttribute10').chosen().trigger("liszt:activate");
		    document.getElementById('lstCcyAttribute10').focus(); }
		});
		return false;
	}
	if (document.getElementById('lstCcyAttribute11').value =='-1'){
		$.msgBox({
			title:"<message:message code='attribute11' javaScriptEscape='true' />",
		    content:"<message:message code='alertAttribute11' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { 
		    $('#lstCcyAttribute11').chosen().trigger("liszt:activate");
		    document.getElementById('lstCcyAttribute11').focus(); }
		});
		return false;
	}
	if (document.getElementById('lstCcyAttribute12').value =='-1'){
		$.msgBox({
			title:"<message:message code='attribute12' javaScriptEscape='true' />",
		    content:"<message:message code='alertAttribute12' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { 
		    $('#lstCcyAttribute12').chosen().trigger("liszt:activate");
		    document.getElementById('lstCcyAttribute12').focus(); }
		});
		return false;
	}
	if (document.getElementById('lstCcyAttribute13').value =='-1'){
		$.msgBox({
			title:"<message:message code='attribute13' javaScriptEscape='true' />",
		    content:"<message:message code='alertAttribute13' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { 
		    $('#lstCcyAttribute13').chosen().trigger("liszt:activate");
		    document.getElementById('lstCcyAttribute13').focus(); }
		});
		return false;
	}
	if (document.getElementById('lstCcyAttribute14').value =='-1'){
		$.msgBox({
			title:"<message:message code='attribute14' javaScriptEscape='true' />",
		    content:"<message:message code='alertAttribute14' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { 
		    $('#lstCcyAttribute14').chosen().trigger("liszt:activate");
		    document.getElementById('lstCcyAttribute14').focus(); }
		});
		return false;
	}
	if (document.getElementById('lstCcyAttribute15').value =='-1'){
		$.msgBox({
			title:"<message:message code='attribute15' javaScriptEscape='true' />",
		    content:"<message:message code='alertAttribute15' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { 
		    $('#lstCcyAttribute15').chosen().trigger("liszt:activate");
		    document.getElementById('lstCcyAttribute15').focus(); }
		});
		return false;
	}
	if (document.getElementById('lstCcyAttribute16').value =='-1'){
		$.msgBox({
			title:"<message:message code='attribute16' javaScriptEscape='true' />",
		    content:"<message:message code='alertAttribute16' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { 
		    $('#lstCcyAttribute16').chosen().trigger("liszt:activate");
		    document.getElementById('lstCcyAttribute16').focus(); }
		});
		return false;
	}
	if (document.getElementById('lstCcyAttribute17').value =='-1'){
		$.msgBox({
			title:"<message:message code='attribute17' javaScriptEscape='true' />",
		    content:"<message:message code='alertAttribute17' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { 
		    $('#lstCcyAttribute17').chosen().trigger("liszt:activate");
		    document.getElementById('lstCcyAttribute17').focus(); }
		});
		return false;
	}
	if (document.getElementById('lstCcyAttribute18').value =='-1'){
		$.msgBox({
			title:"<message:message code='attribute18' javaScriptEscape='true' />",
		    content:"<message:message code='alertAttribute18' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { 
		    $('#lstCcyAttribute18').chosen().trigger("liszt:activate");
		    document.getElementById('lstCcyAttribute18').focus(); }
		});
		return false;
	}
	if (document.getElementById('lstCcyAttribute19').value =='-1'){
		$.msgBox({
			title:"<message:message code='attribute19' javaScriptEscape='true' />",
		    content:"<message:message code='alertAttribute19' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { 
		    $('#lstCcyAttribute19').chosen().trigger("liszt:activate");
		    document.getElementById('lstCcyAttribute19').focus(); }
		});
		return false;
	}
	if (document.getElementById('lstCcyAttribute20').value =='-1'){
		$.msgBox({
			title:"<message:message code='attribute20' javaScriptEscape='true' />",
		    content:"<message:message code='alertAttribute20' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() {
		    $('#lstCcyAttribute20').chosen().trigger("liszt:activate"); 
		    document.getElementById('lstCcyAttribute20').focus(); }
		});
		return false;
	}
	if (document.getElementById('lstCcyAttribute21').value =='-1'){
		$.msgBox({
			title:"<message:message code='attribute21' javaScriptEscape='true' />",
		    content:"<message:message code='alertAttribute21' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { 
		    $('#lstCcyAttribute21').chosen().trigger("liszt:activate");
		    document.getElementById('lstCcyAttribute21').focus(); }
		});
		return false;
	}
	if (document.getElementById('lstCcyAttribute22').value =='-1'){
		$.msgBox({
			title:"<message:message code='attribute22' javaScriptEscape='true' />",
		    content:"<message:message code='alertAttribute22' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { 
		    $('#lstCcyAttribute22').chosen().trigger("liszt:activate");
		    document.getElementById('lstCcyAttribute22').focus(); }
		});
		return false;
	}
	if (document.getElementById('lstCcyAttribute23').value =='-1'){
		$.msgBox({
			title:"<message:message code='attribute23' javaScriptEscape='true' />",
		    content:"<message:message code='alertAttribute23' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { 
		    $('#lstCcyAttribute23').chosen().trigger("liszt:activate");
		    document.getElementById('lstCcyAttribute23').focus(); }
		});
		return false;
	}
	if (document.getElementById('lstCcyAttribute24').value =='-1'){
		$.msgBox({
			title:"<message:message code='attribute24' javaScriptEscape='true' />",
		    content:"<message:message code='alertAttribute24' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { 
		    $('#lstCcyAttribute24').chosen().trigger("liszt:activate");
		    document.getElementById('lstCcyAttribute24').focus(); }
		});
		return false;
	}
	if (document.getElementById('lstCcyAttribute25').value =='-1'){
		$.msgBox({
			title:"<message:message code='attribute25' javaScriptEscape='true' />",
		    content:"<message:message code='alertAttribute25' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { 
		    $('#lstCcyAttribute25').chosen().trigger("liszt:activate");
		    document.getElementById('lstCcyAttribute25').focus(); }
		});
		return false;
	}
	if (document.getElementById('lstCcyAttribute26').value =='-1'){
		$.msgBox({
			title:"<message:message code='attribute26' javaScriptEscape='true' />",
		    content:"<message:message code='alertAttribute26' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { 
		    $('#lstCcyAttribute26').chosen().trigger("liszt:activate");
		    document.getElementById('lstCcyAttribute26').focus(); }
		});
		return false;
	}
	if (document.getElementById('lstCcyAttribute27').value =='-1'){
		$.msgBox({
			title:"<message:message code='attribute27' javaScriptEscape='true' />",
		    content:"<message:message code='alertAttribute27' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { 
		    $('#lstCcyAttribute27').chosen().trigger("liszt:activate");
		    document.getElementById('lstCcyAttribute27').focus(); }
		});
		return false;
	}
	if (document.getElementById('lstCcyAttribute28').value =='-1'){
		$.msgBox({
			title:"<message:message code='attribute28' javaScriptEscape='true' />",
		    content:"<message:message code='alertAttribute28' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { 
		    $('#lstCcyAttribute28').chosen().trigger("liszt:activate");
		    document.getElementById('lstCcyAttribute28').focus(); }
		});
		return false;
	}
	if (document.getElementById('lstCcyAttribute29').value =='-1'){
		$.msgBox({
			title:"<message:message code='attribute29' javaScriptEscape='true' />",
		    content:"<message:message code='alertAttribute29' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { 
		    $('#lstCcyAttribute29').chosen().trigger("liszt:activate");
		    document.getElementById('lstCcyAttribute29').focus(); }
		});
		return false;
	}
	if (document.getElementById('lstCcyAttribute30').value =='-1'){
		$.msgBox({
			title:"<message:message code='attribute30' javaScriptEscape='true' />",
		    content:"<message:message code='alertAttribute30' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { 
		    $('#lstCcyAttribute30').chosen().trigger("liszt:activate");
		    document.getElementById('lstCcyAttribute30').focus(); }
		});
		return false;
	}
	if(document.getElementById('lstCcyStatus').value =='-1'){
		document.getElementById('lstCcyStatus').value = '0';
		$('#lstCcyStatus').trigger("liszt:updated");
	}
	return true;
}
function fnAdd(){
	if(fnValidate()){
		if(document.getElementById('lstCcyStatus').value != 0){
			$.msgBox({
			    title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertAdditionofonlyactiverecordisallowed' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstCcyStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstCcyStatus').focus(); }
			});
			return;
		}
		fnSubmitForm("addCurrencies.html","frmCurrencies");
	}
}
function fnModify(){
	if(fnValidate()){
		if(dbStatus == 9 && document.getElementById('lstCcyStatus').value == 9){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertCannotmodifyadeletedrecord' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstCcyStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstCcyStatus').focus(); }
			});			
			return false;
		}
		if(document.getElementById('lstRecordIndicator').value == 3){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertDeletePendingrecordscannotbemodified' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstCcyStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstCcyStatus').focus(); }
			});
			return false;
		}
		if(document.getElementById('lstCcyStatus').value == 9){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertDeleteStatuscannotbesetthroughModifyoption' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstCcyStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstCcyStatus').focus(); }
			});
			return false;
		}
		if ((!(dbStatus == 0)) && (!(document.getElementById('lstCcyStatus').value == 0))){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertModifyallowedonlyforActiveRecord' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() {
			    $('#lstCcyStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstCcyStatus').focus(); }
			});
			return false;
		}
		if(document.getElementById('lstRecordIndicator').selectedItem && document.getElementById('lstRecordIndicator').value == 2 
				&& document.getElementById('lstCcyStatus').selectedItem && (document.getElementById('lstCcyStatus').value == 1 
						|| document.getElementById('lstCcyStatus').value == 9 || document.getElementById('lstCcyStatus').value == 2)){
			document.getElementById('lstCcyStatus').focus();
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertOnlyactiverecordisallowedforAddPending' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstCcyStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstCcyStatus').focus(); }
			});
			return false;
		}
		if(document.getElementById('lstRecordIndicator').value == 2 && document.getElementById('lstCcyStatus').value !=0){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertOnlyactiverecordisallowedforAddPending' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstCcyStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstCcyStatus').focus(); }
			});
			return false;
		}
		if(document.getElementById('lstRecordIndicator').selectedItem && document.getElementById('lstRecordIndicator').value == -1 
				&& document.getElementById('lstCcyStatus').value != 0){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertAdditionofonlyactiverecordisallowed' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstCcyStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstCcyStatus').focus(); }
			});
			return false;
		}
		fnSubmitForm("modifyCurrencies.html","frmCurrencies");
	}
}
function fnCountryLocal(txtCurrentCountry, txtCurrentCountryDesc,title){
	var query = "SELECT COUNTRY, COUNTRY_DESCRIPTION AS DESCRIPTION FROM COUNTRIES WHERE COUNTRY_STATUS = 0";
	var currentCountry = document.getElementById(txtCurrentCountry).value;
	if(stringHasValue(currentCountry)){
		query =  query+" AND COUNTRY LIKE ___"+currentCountry+"---! ";
	}
	query = query + " ORDER BY COUNTRY";
	fnQueryString(txtCurrentCountry, '' , txtCurrentCountryDesc, "<message:message code='country'/>", "<message:message code='description'/>", '', title, query, 0,"COUNTRY_DESCRIPTION");	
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
		fnSubmitForm("deleteCurrencies.html","frmCurrencies");
	}
}
function fnApprove(){
	if(fnValidate()){
		fnSubmitForm("approveCurrencies.html","frmCurrencies");
	}
}
function fnReject(){
	if(fnValidate()){
		fnSubmitForm("rejectCurrencies.html","frmCurrencies");
	}
}
 

function fnSubmitVT(){
	sessionStorage.removeItem("popup");
	var output=document.getElementById('lightcontent').innerHTML;
	sessionStorage.setItem("popup",output);
	fnSubmitForm("queryCurrencies.html","frmCurrencies");
}
function fnClearCountry(){
	if(!stringHasValue(document.getElementById('txtCountry').value)){
		document.getElementById('txtCountryDesc').value = "";	
	}
}
$(document).ready(function() {

	var cenH=$('#center').parent().height();
	var mvH=0;
	if($('#divMakerVerifierInner').length>0){
		mvH=$('#divMakerVerifierInner').height();
	}
	var dataH=cenH - mvH+"px";
	$('#mainDiv').css('height',dataH);
});

</script>
<div id="mainDiv">
<form  action="post" name="frmCurrencies" id="frmCurrencies">
<input type="hidden" id="popup" name="popup"/>
<input type="hidden" id="idPreviousActionType" name="previousActionType"/>
<input type="hidden" name="dateCreation" value="<%=vObjMain.getDateCreation()%>"/>
<input type="hidden" name="dateLastModified" value="<%=vObjMain.getDateLastModified()%>"/>
<input type="hidden" name="maker" value="<%=vObjMain.getMaker()%>"/>
<input type="hidden" name="verifier" value="<%=vObjMain.getVerifier()%>"/>
<input type="hidden" name="csrfPreventionSalt" id="txtCsrfPreventionSalt" value="<c:out value='${csrfPreventionSalt}'/>"/>

<table border="0"  id="tableID"  width="100%" height="98%" cellpadding="0" cellspacing="1">
	<tr>
		<td nowrap><message:message code="recordIndicator" /></td>
		<td>
	       <select class='chosen-select'  name="recordIndicator" id="lstRecordIndicator" style="width:328px;">
	       <option selected value="-1"><message:message code="select" /></option>
				<% for (Ctr = 0; Ctr < arrListRecordIndicator.size(); Ctr++){
				vObjNumTab = (NumSubTabVb) arrListRecordIndicator.get(Ctr);
				if (vObjMain.getRecordIndicator()== vObjNumTab.getNumSubTab()){%>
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
				<select class='chosen-select'  name="ccyStatus" id="lstCcyStatus" style="width:328px;">
				<option value="-1"><message:message code="select" /></option>
				<% for (Ctr = 0; Ctr < arrListTableStatus.size(); Ctr++){
				vObjNumTab = (NumSubTabVb) arrListTableStatus.get(Ctr);
				if (vObjMain.getCcyStatus()== vObjNumTab.getNumSubTab()){%>
				<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
				<%}else{%>
				<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
				<%}}%>
				</select>
			</td>
			<td nowrap style="visibility: hidden"><message:message code="recordIndicator" /></td>
			<td></td>
		</tr>
		<tr>
				<td nowrap id="tdID"><message:message code="currency" />&nbsp;<span style="color:red;">*</span></td>
				  <td id="tdID">
					<input type="text" style="width:320px;text-transform: uppercase" autocomplete="off" 
					size="25" onblur="fnEnterOnlyAlpha(event, this);" 
					onkeyup="return fnEnterOnlyAlpha(event,this);" onkeypress="return fnEnterOnlyAlpha(event,this);" 
					maxlength="3" value="<%=vObjMain.getCurrency()%>" id="txtCurrency" 
					name="currency" class=" x-form-text x-form-field">
				</td>
				<td nowrap id="tdID"><message:message code="description" /></td>
				  <td id="tdID">
					<input type="text" maxlength="45" colspan="2" size="80" value="<%=vObjMain.getCcyDescription()%>" 
					id="txtCcyDescription" name="ccyDescription" style="width: 320px;" 
					autocomplete="off" class=" x-form-text x-form-field">
				</td>
			</tr>
			<tr>
				<td nowrap id="tdID"><message:message code="country" /></td>
				  <td id="tdID">
					<input type="text" style="width:320px;text-transform: uppercase" autocomplete="off" size="25" 
					onblur="fnEnterOnlyAlpha(event, this);fnClearCountry()" 
					onkeyup="return fnEnterOnlyAlpha(event,this);" onkeypress="return fnEnterOnlyAlpha(event,this);"  
					maxlength="2" value="<%=vObjMain.getCountry()%>" id="txtCountry" name="country" class=" x-form-text x-form-field">
				     <img src="resources/themes/images/nav_screen_23.png" id="imgCountry" class="magimg" onclick="fnCountryLocal('txtCountry','txtCountryDesc','<message:message code='country'/>')" />
				</td>
				<td nowrap id="tdID"><message:message code="description" /></td>
				  <td id="tdID">
					<input type="text" maxlength="45" size="80" value="<%=vObjMain.getCountryDesc()%>" 
					id="txtCountryDesc" name="countryDesc" style="width: 320px;"
					autocomplete="off" class=" x-form-text x-form-field" readonly="readonly">
				</td>
			</tr>
			<tr>
				<td nowrap id="tdID"><message:message code="unitsPrecision" /></td>
				  <td id="tdID">
					<input type="text" style="width:320px;text-transform: uppercase;text-align: right;" 
					autocomplete="off" size="25" onkeypress="return blockNonNumbers(this, event, false, false);" onKeyUp="blockNonNumbers(this, event, false, false);" 
					maxlength="1" value="<%=vObjMain.getUnitsPrecision()%>" id="txtUnitsPrecision" name="unitsPrecision" 
					class=" x-form-text x-form-field">
				</td>
				<td nowrap id="tdID"><message:message code="cbMajorCcy" /></td>
				  <td id="tdID">
				    <select class='chosen-select' style="width:328px;" id="lstCbMajorCcy" name="cbMajorCcy">
						<option value="-1"><message:message code="select" /></option>
						<% for (Ctr = 0; Ctr < arrListcbMajorCcy.size(); Ctr++){
							vObjNumTab = (NumSubTabVb) arrListcbMajorCcy.get(Ctr);
							if (vObjMain.getCbMajorCcy()== vObjNumTab.getNumSubTab()){%>
							<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
							<%}else{%>
							<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
						<%}}%>
					</select>
				</td>
			</tr>
			<tr>
				<td nowrap id="tdID"><message:message code="finMajorCcy" /></td>
				  <td id="tdID">
				    <select class='chosen-select' style="width:328px;" id="lstFinMajorCcy" name="finMajorCcy">
						<option value="-1"><message:message code="select" /></option>
						<% for (Ctr = 0; Ctr < arrListfinMajorCcy.size(); Ctr++){
							vObjNumTab = (NumSubTabVb) arrListfinMajorCcy.get(Ctr);
							if (vObjMain.getFinMajorCcy()== vObjNumTab.getNumSubTab()){%>
							<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
							<%}else{%>
							<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
						<%}}%>
					</select>
				</td>
				<td nowrap id="tdID"><message:message code="interestbasis" /></td>
				  <td id="tdID">
				    <select class='chosen-select' style="width:328px;" id="lstInterestBasis" name="interestBasis">
				    <option value="-1"><message:message code="select" /></option>
						<% for (Ctr = 0; Ctr < arrListinterestBasis.size(); Ctr++){
							vObjNumTab = (NumSubTabVb) arrListinterestBasis.get(Ctr);
							if (vObjMain.getInterestBasis()== vObjNumTab.getNumSubTab()){%>
							<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
							<%}else{%>
							<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
						<%}}%>
					</select>
				</td>
				<td nowrap style="visibility: hidden"><message:message code="recordIndicator" /></td>
				<td>
				</td>
			</tr>
			<tr>
				<td colspan="6" id="tdID"><hr id="hrcol"></td>
			</tr>
			</table>
			<table border="0"  id="tableID"  width="100%" height="98%" cellpadding="0" cellspacing="1">
			<tr>
				<td nowrap id="tdID"><message:message code="attribute1" /></td>
				  <td id="tdID">
				    <select class='chosen-select' style="width:210px;" id="lstCcyAttribute1" name="ccyAttribute1">
						<option value="-1"><message:message code="select" /></option>
						<% for (Ctr = 0; Ctr < arrListccyAttribute1.size(); Ctr++){
							vObjAlphaTab = (AlphaSubTabVb) arrListccyAttribute1.get(Ctr);
							if (vObjMain.getCcyAttribute1().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
							<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
							<%}else{%>
						<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
						<%}}%>
						</select>
				</td>
				<td nowrap id="tdID"><message:message code="attribute2" /></td>
				  <td id="tdID">
				    <select class='chosen-select' style="width:210px;" id="lstCcyAttribute2" name="ccyAttribute2">
						<option value="-1"><message:message code="select" /></option>
						<% for (Ctr = 0; Ctr < arrListccyAttribute2.size(); Ctr++){
							vObjAlphaTab = (AlphaSubTabVb) arrListccyAttribute2.get(Ctr);
							if (vObjMain.getCcyAttribute2().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
							<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
							<%}else{%>
						<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
						<%}}%>
					</select>
				</td>
				<td nowrap id="tdID"><message:message code="attribute3" /></td>
				  <td id="tdID">
				    <select class='chosen-select' style="width:210px;" id="lstCcyAttribute3" name="ccyAttribute3">
						<option value="-1"><message:message code="select" /></option>
						<% for (Ctr = 0; Ctr < arrListccyAttribute3.size(); Ctr++){
							vObjAlphaTab = (AlphaSubTabVb) arrListccyAttribute3.get(Ctr);
							if (vObjMain.getCcyAttribute3().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
							<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
							<%}else{%>
						<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
						<%}}%>
					</select>
				</td>
			</tr>
			<tr>
				<td nowrap id="tdID"><message:message code="attribute4" /></td>
				  <td id="tdID">
				    <select class='chosen-select' style="width:210px;" id="lstCcyAttribute4" name="ccyAttribute4">
						<option value="-1"><message:message code="select" /></option>
						<% for (Ctr = 0; Ctr < arrListccyAttribute4.size(); Ctr++){
							vObjAlphaTab = (AlphaSubTabVb) arrListccyAttribute4.get(Ctr);
							if (vObjMain.getCcyAttribute4().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
							<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
							<%}else{%>
						<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
						<%}}%>
					</select>
				</td>
			
			<td nowrap id="tdID"><message:message code="attribute5" /></td>
				  <td id="tdID">
				    <select class='chosen-select' style="width:210px;" id="lstCcyAttribute5" name="ccyAttribute5">
						<option value="-1"><message:message code="select" /></option>
						<% for (Ctr = 0; Ctr < arrListccyAttribute5.size(); Ctr++){
							vObjAlphaTab = (AlphaSubTabVb) arrListccyAttribute5.get(Ctr);
							if (vObjMain.getCcyAttribute5().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
							<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
							<%}else{%>
						<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
						<%}}%>
					</select>
				</td>
				<td nowrap id="tdID"><message:message code="attribute6" /></td>
				  <td id="tdID">
				    <select class='chosen-select' style="width:210px;" id="lstCcyAttribute6" name="ccyAttribute6">
						<option value="-1"><message:message code="select" /></option>
						<% for (Ctr = 0; Ctr < arrListccyAttribute6.size(); Ctr++){
							vObjAlphaTab = (AlphaSubTabVb) arrListccyAttribute6.get(Ctr);
							if (vObjMain.getCcyAttribute6().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
							<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
							<%}else{%>
						<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
						<%}}%>
					</select>
				</td>
			</tr>
			<tr>
				<td nowrap id="tdID"><message:message code="attribute7" /></td>
				  <td id="tdID">
				    <select class='chosen-select' style="width:210px;" id="lstCcyAttribute7" name="ccyAttribute7">
						<option value="-1"><message:message code="select" /></option>
						<% for (Ctr = 0; Ctr < arrListccyAttribute7.size(); Ctr++){
							vObjAlphaTab = (AlphaSubTabVb) arrListccyAttribute7.get(Ctr);
							if (vObjMain.getCcyAttribute7().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
							<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
							<%}else{%>
						<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
						<%}}%>
					</select>
				</td>
			
			<td nowrap id="tdID"><message:message code="attribute8" /></td>
				  <td id="tdID">
				    <select class='chosen-select' style="width:210px;" id="lstCcyAttribute8" name="ccyAttribute8">
						<option value="-1"><message:message code="select" /></option>
						<% for (Ctr = 0; Ctr < arrListccyAttribute8.size(); Ctr++){
							vObjAlphaTab = (AlphaSubTabVb) arrListccyAttribute8.get(Ctr);
							if (vObjMain.getCcyAttribute8().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
							<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
							<%}else{%>
						<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
						<%}}%>
					</select>
				</td>
				<td nowrap id="tdID"><message:message code="attribute9" /></td>
				  <td id="tdID">
				    <select class='chosen-select' style="width:210px;" id="lstCcyAttribute9" name="ccyAttribute9">
						<option value="-1"><message:message code="select" /></option>
						<% for (Ctr = 0; Ctr < arrListccyAttribute9.size(); Ctr++){
							vObjAlphaTab = (AlphaSubTabVb) arrListccyAttribute9.get(Ctr);
							if (vObjMain.getCcyAttribute9().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
							<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
							<%}else{%>
						<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
						<%}}%>
					</select>
				</td>
			</tr>
			<tr>
				<td nowrap id="tdID"><message:message code="attribute10" /></td>
				  <td id="tdID">
				    <select class='chosen-select' style="width:210px;" id="lstCcyAttribute10" name="ccyAttribute10">
						<option value="-1"><message:message code="select" /></option>
						<% for (Ctr = 0; Ctr < arrListccyAttribute10.size(); Ctr++){
							vObjAlphaTab = (AlphaSubTabVb) arrListccyAttribute10.get(Ctr);
							if (vObjMain.getCcyAttribute10().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
							<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
							<%}else{%>
						<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
						<%}}%>
					</select>
				</td>
			
			<td nowrap id="tdID"><message:message code="attribute11" /></td>
				  <td id="tdID">
				    <select class='chosen-select' style="width:210px;" id="lstCcyAttribute11" name="ccyAttribute11">
						<option value="-1"><message:message code="select" /></option>
						<% for (Ctr = 0; Ctr < arrListccyAttribute11.size(); Ctr++){
							vObjAlphaTab = (AlphaSubTabVb) arrListccyAttribute11.get(Ctr);
							if (vObjMain.getCcyAttribute11().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
							<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
							<%}else{%>
						<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
						<%}}%>
					</select>
				</td>
				<td nowrap id="tdID"><message:message code="attribute12" /></td>
				  <td id="tdID">
				    <select class='chosen-select' style="width:210px;" id="lstCcyAttribute12" name="ccyAttribute12">
						<option value="-1"><message:message code="select" /></option>
						<% for (Ctr = 0; Ctr < arrListccyAttribute12.size(); Ctr++){
							vObjAlphaTab = (AlphaSubTabVb) arrListccyAttribute12.get(Ctr);
							if (vObjMain.getCcyAttribute12().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
							<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
							<%}else{%>
						<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
						<%}}%>
					</select>
				</td>
			</tr>
			<tr>
				<td nowrap id="tdID"><message:message code="attribute13" /></td>
				  <td id="tdID">
				    <select class='chosen-select' style="width:210px;" id="lstCcyAttribute13" name="ccyAttribute13">
						<option value="-1"><message:message code="select" /></option>
						<% for (Ctr = 0; Ctr < arrListccyAttribute13.size(); Ctr++){
							vObjAlphaTab = (AlphaSubTabVb) arrListccyAttribute13.get(Ctr);
							if (vObjMain.getCcyAttribute13().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
							<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
							<%}else{%>
						<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
						<%}}%>
					</select>
				</td>
			
			<td nowrap id="tdID"><message:message code="attribute14" /></td>
				  <td id="tdID">
				    <select class='chosen-select' style="width:210px;" id="lstCcyAttribute14" name="ccyAttribute14">
						<option value="-1"><message:message code="select" /></option>
						<% for (Ctr = 0; Ctr < arrListccyAttribute14.size(); Ctr++){
							vObjAlphaTab = (AlphaSubTabVb) arrListccyAttribute14.get(Ctr);
							if (vObjMain.getCcyAttribute14().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
							<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
							<%}else{%>
						<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
						<%}}%>
					</select>
				</td>
				<td nowrap id="tdID"><message:message code="attribute15" /></td>
				  <td id="tdID">
				    <select class='chosen-select' style="width:210px;" id="lstCcyAttribute15" name="ccyAttribute15">
						<option value="-1"><message:message code="select" /></option>
						<% for (Ctr = 0; Ctr < arrListccyAttribute15.size(); Ctr++){
							vObjAlphaTab = (AlphaSubTabVb) arrListccyAttribute15.get(Ctr);
							if (vObjMain.getCcyAttribute15().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
							<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
							<%}else{%>
						<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
						<%}}%>
					</select>
				</td>
			</tr>
			<tr>
				<td nowrap id="tdID"><message:message code="attribute16" /></td>
				  <td id="tdID">
				    <select class='chosen-select' style="width:210px;" id="lstCcyAttribute16" name="ccyAttribute16">
						<option value="-1"><message:message code="select" /></option>
						<% for (Ctr = 0; Ctr < arrListccyAttribute16.size(); Ctr++){
							vObjAlphaTab = (AlphaSubTabVb) arrListccyAttribute16.get(Ctr);
							if (vObjMain.getCcyAttribute16().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
							<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
							<%}else{%>
						<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
						<%}}%>
					</select>
				</td>
			
			<td nowrap id="tdID"><message:message code="attribute17" /></td>
				  <td id="tdID">
				    <select class='chosen-select' style="width:210px;" id="lstCcyAttribute17" name="ccyAttribute17">
						<option value="-1"><message:message code="select" /></option>
						<% for (Ctr = 0; Ctr < arrListccyAttribute17.size(); Ctr++){
							vObjAlphaTab = (AlphaSubTabVb) arrListccyAttribute17.get(Ctr);
							if (vObjMain.getCcyAttribute17().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
							<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
							<%}else{%>
						<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
						<%}}%>
					</select>
				</td>
				<td nowrap id="tdID"><message:message code="attribute18" /></td>
				  <td id="tdID">
				    <select class='chosen-select' style="width:210px;" id="lstCcyAttribute18" name="ccyAttribute18">
						<option value="-1"><message:message code="select" /></option>
						<% for (Ctr = 0; Ctr < arrListccyAttribute18.size(); Ctr++){
							vObjAlphaTab = (AlphaSubTabVb) arrListccyAttribute18.get(Ctr);
							if (vObjMain.getCcyAttribute18().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
							<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
							<%}else{%>
						<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
						<%}}%>
					</select>
				</td>
			</tr>
			<tr>
				<td nowrap id="tdID"><message:message code="attribute19" /></td>
				  <td id="tdID">
				    <select class='chosen-select' style="width:210px;" id="lstCcyAttribute19" name="ccyAttribute19">
						<option value="-1"><message:message code="select" /></option>
						<% for (Ctr = 0; Ctr < arrListccyAttribute19.size(); Ctr++){
							vObjAlphaTab = (AlphaSubTabVb) arrListccyAttribute19.get(Ctr);
							if (vObjMain.getCcyAttribute19().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
							<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
							<%}else{%>
						<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
						<%}}%>
					</select>
				</td>
			
			<td nowrap id="tdID"><message:message code="attribute20" /></td>
				  <td id="tdID">
				    <select class='chosen-select' style="width:210px;" id="lstCcyAttribute20" name="ccyAttribute20">
						<option value="-1"><message:message code="select" /></option>
						<% for (Ctr = 0; Ctr < arrListccyAttribute20.size(); Ctr++){
							vObjAlphaTab = (AlphaSubTabVb) arrListccyAttribute21.get(Ctr);
							if (vObjMain.getCcyAttribute20().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
							<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
							<%}else{%>
						<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
						<%}}%>
					</select>
				</td>
				<td nowrap id="tdID"><message:message code="attribute21" /></td>
				  <td id="tdID">
				    <select class='chosen-select' style="width:210px;" id="lstCcyAttribute21" name="ccyAttribute21">
						<option value="-1"><message:message code="select" /></option>
						<% for (Ctr = 0; Ctr < arrListccyAttribute21.size(); Ctr++){
							vObjAlphaTab = (AlphaSubTabVb) arrListccyAttribute21.get(Ctr);
							if (vObjMain.getCcyAttribute21().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
							<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
							<%}else{%>
						<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
						<%}}%>
					</select>
				</td>
			</tr>
			<tr>
				<td nowrap id="tdID"><message:message code="attribute22" /></td>
				  <td id="tdID">
				    <select class='chosen-select' style="width:210px;" id="lstCcyAttribute22" name="ccyAttribute22">
						<option value="-1"><message:message code="select" /></option>
						<% for (Ctr = 0; Ctr < arrListccyAttribute22.size(); Ctr++){
							vObjAlphaTab = (AlphaSubTabVb) arrListccyAttribute22.get(Ctr);
							if (vObjMain.getCcyAttribute22().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
							<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
							<%}else{%>
						<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
						<%}}%>
					</select>
				</td>
		
			<td nowrap id="tdID"><message:message code="attribute23" /></td>
				  <td id="tdID">
				    <select class='chosen-select' style="width:210px;" id="lstCcyAttribute23" name="ccyAttribute23">
						<option value="-1"><message:message code="select" /></option>
						<% for (Ctr = 0; Ctr < arrListccyAttribute23.size(); Ctr++){
							vObjAlphaTab = (AlphaSubTabVb) arrListccyAttribute23.get(Ctr);
							if (vObjMain.getCcyAttribute23().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
							<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
							<%}else{%>
						<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
						<%}}%>
					</select>
				</td>
				<td nowrap id="tdID"><message:message code="attribute24" /></td>
				  <td id="tdID">
				    <select class='chosen-select' style="width:210px;" id="lstCcyAttribute24" name="ccyAttribute24">
						<option value="-1"><message:message code="select" /></option>
						<% for (Ctr = 0; Ctr < arrListccyAttribute24.size(); Ctr++){
							vObjAlphaTab = (AlphaSubTabVb) arrListccyAttribute24.get(Ctr);
							if (vObjMain.getCcyAttribute24().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
							<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
							<%}else{%>
						<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
						<%}}%>
					</select>
				</td>
			</tr>
			<tr>
				<td nowrap id="tdID"><message:message code="attribute25" /></td>
				  <td id="tdID">
				    <select class='chosen-select' style="width:210px;" id="lstCcyAttribute25" name="ccyAttribute25">
						<option value="-1"><message:message code="select" /></option>
						<% for (Ctr = 0; Ctr < arrListccyAttribute25.size(); Ctr++){
							vObjAlphaTab = (AlphaSubTabVb) arrListccyAttribute25.get(Ctr);
							if (vObjMain.getCcyAttribute25().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
							<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
							<%}else{%>
						<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
						<%}}%>
					</select>
				</td>
			
			<td nowrap id="tdID"><message:message code="attribute26" /></td>
				  <td id="tdID">
				    <select class='chosen-select' style="width:210px;" id="lstCcyAttribute26" name="ccyAttribute26">
						<option value="-1"><message:message code="select" /></option>
						<% for (Ctr = 0; Ctr < arrListccyAttribute26.size(); Ctr++){
							vObjAlphaTab = (AlphaSubTabVb) arrListccyAttribute26.get(Ctr);
							if (vObjMain.getCcyAttribute26().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
							<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
							<%}else{%>
						<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
						<%}}%>
					</select>
				</td>
				<td nowrap id="tdID"><message:message code="attribute27" /></td>
				  <td id="tdID">
				    <select class='chosen-select' style="width:210px;" id="lstCcyAttribute27" name="ccyAttribute27">
						<option value="-1"><message:message code="select" /></option>
						<% for (Ctr = 0; Ctr < arrListccyAttribute27.size(); Ctr++){
							vObjAlphaTab = (AlphaSubTabVb) arrListccyAttribute27.get(Ctr);
							if (vObjMain.getCcyAttribute27().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
							<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
							<%}else{%>
						<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
						<%}}%>
					</select>
				</td>
			</tr>
			<tr>
				<td nowrap id="tdID"><message:message code="attribute28" /></td>
				  <td id="tdID">
				    <select class='chosen-select' style="width:210px;" id="lstCcyAttribute28" name="ccyAttribute28">
						<option value="-1"><message:message code="select" /></option>
						<% for (Ctr = 0; Ctr < arrListccyAttribute28.size(); Ctr++){
							vObjAlphaTab = (AlphaSubTabVb) arrListccyAttribute28.get(Ctr);
							if (vObjMain.getCcyAttribute28().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
							<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
							<%}else{%>
						<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
						<%}}%>
					</select>
				</td>
			
			<td nowrap id="tdID"><message:message code="attribute29" /></td>
				  <td id="tdID">
				    <select class='chosen-select' style="width:210px;" id="lstCcyAttribute29" name="ccyAttribute29">
						<option value="-1"><message:message code="select" /></option>
						<% for (Ctr = 0; Ctr < arrListccyAttribute29.size(); Ctr++){
							vObjAlphaTab = (AlphaSubTabVb) arrListccyAttribute29.get(Ctr);
							if (vObjMain.getCcyAttribute29().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
							<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
							<%}else{%>
						<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
						<%}}%>
					</select>
				</td>
				<td nowrap id="tdID"><message:message code="attribute30" /></td>
				  <td id="tdID">
				    <select class='chosen-select' style="width:210px;" id="lstCcyAttribute30" name="ccyAttribute30">
						<option value="-1"><message:message code="select" /></option>
						<% for (Ctr = 0; Ctr < arrListccyAttribute30.size(); Ctr++){
							vObjAlphaTab = (AlphaSubTabVb) arrListccyAttribute30.get(Ctr);
							if (vObjMain.getCcyAttribute30().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
							<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
							<%}else{%>
						<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
						<%}}%>
					</select>
				</td>
</table>
	<% if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length() > 0){
		if("F".equalsIgnoreCase(strSeverity)){%>
			<script>
			actionType = '<%=ValidationUtil.isValid(vObjMain.getPreviousActionType())? vObjMain.getPreviousActionType() : actionType%>';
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
				var limit = document.frmCurrencies.elements.length;
				for (i=0;i<limit;i++) {
					document.frmCurrencies.elements[i].disabled = true;
				}
			</script>
	<%}}%>
	<% if(!"Clear".equalsIgnoreCase(actionType) && !"Add".equalsIgnoreCase(actionType)){%>
<script type="text/javascript">
		disableKeyFields(true);
	</script>
	<% }%>

<script type="text/javascript">
	$(function() {
		$('#txtDateLastBackup').datepick();
    });
	document.getElementById('idPreviousActionType').value = actionType;
	fnUpdateRestrication();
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
							<% if (vObjMain.getMaker() != 0){%> <%=vObjMain.getMaker()%> 
							<input type="hidden" name="htxtmainverifier" value="<%=vObjMain.getMaker()%>"/><%}%>					
						</td>
						<td nowrap width="33.3%" style="padding-top:3px;padding-bottom:3px;">
							<b><message:message code="name"/>&nbsp;:&nbsp;&nbsp;</b>
							<% if (vObjMain.getMaker() != 0){%> <%=vObjMain.getMakerName()%> <%}%>
							<input type="hidden" name="makerName" value="<%=vObjMain.getMakerName()%>"/>
						</td>
						<td nowrap style="float: right;padding-top:3px;padding-bottom:3px; padding-right: 10px;">
							<div style="width:190px;text-align: left;">
								<b><message:message code="dateCreated"/>&nbsp;&nbsp;:&nbsp;&nbsp;</b>
								<%=vObjMain.getDateCreation()%>
								<input type="hidden" name="dateCreation" value="<%=vObjMain.getDateCreation()%>"/>
							</div>
						</td>
					</tr>
			</table>
			<table border="0"  cellpadding="0" cellspacing="0"  id="makerTable1" width="98%">
					<tr style="background-color: #C9D8EB;">
					<td nowrap width="43.3%" style="padding-left:10px;padding-top:3px;padding-bottom:3px;">
						<b><message:message code="verifier" />&nbsp;:&nbsp;&nbsp;</b>
						<%if (vObjMain.getVerifier() != 0){%> <%=vObjMain.getVerifier()%> 
						<input type="hidden" name="htxtmainverifier" value="<%=vObjMain.getVerifier()%>"/><%}%>					
					</td>
					<td nowrap width="33.3%" style="padding-top:3px;padding-bottom:3px;">
						<b><message:message code="name" />&nbsp;:&nbsp;&nbsp;</b>
						<% if (vObjMain.getVerifier() != 0){%> <%=vObjMain.getVerifierName()%> <%}%>
						<input type="hidden" name="verifierName" value="<%=vObjMain.getVerifierName()%>"/>
					</td>
					<td nowrap style="float: right;padding-top:3px;padding-bottom:3px; padding-right: 10px;">
						<div style="width:190px;text-align: left;">
							<b><message:message code="dateModified" />&nbsp;:&nbsp;&nbsp;</b>
							<%=vObjMain.getDateLastModified()%>
							<input type="hidden" name="dateLastModified" value="<%=vObjMain.getDateLastModified()%>"/>
						</div>
					</td>
					</tr>
			</table>
		</div>
  </div>
<%}%>

	<div id="lightcontentreview" class="white_overlaycontentreview">
		<div class="wowwindow-controlbar">
			<div onclick="lightclosereview();" title="<message:message code="clickToClose"/>" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
			<span class="wowwindow-title"><message:message code="currencies"/> <message:message code="review" /></span>
		</div>
		<div class="slidingDivreview" style="display: block;background-color:#000;height:500px;width:560px;">
		</div>
	</div>
	<div id="fadecontentreview" class="black_overlaycontentreview"></div>
	
	
<div id="lightcontent" class="white_overlaycontent">
	<div class="wowwindow-controlbar">
		<div onclick="lightclose();" title="<message:message code="clickToClose"/>" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
			<div id="show_hide" title="<message:message code="clickToMinimize"/>" style="margin-top:5px;cursor:pointer;" class="x-tool x-tool-toggle "></div>
		<span class="wowwindow-title"><message:message code="currencies"/> <message:message code="query" /></span>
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