<%@page import="com.vision.util.ValidationUtil"%>
<%@include file="taglib_includes.jsp" %>
<%@include file="MagnifierFunction.jsp"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@page import="com.vision.wb.AccountsDlyGLWb"%>
<%@page import="com.vision.wb.VisionVariablesWb"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.vb.AccountsDlyGLVb"%>
<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<%@include file="StringUtils.jsp"%>
<%	/* JSP Variables Initialisation */
  	String actionType = "Clear";
  	String strMakerName       = "";
  	String strResult = "";
  	String strSeverity = "S";
  	int Ctr =0;
	String strVerifierName    = "";
	ExceptionCode exceptionCode = null;
	AccountsDlyGLVb accountsDlyGLVb = null;
	NumSubTabVb vObjNumTab   = null;
	AlphaSubTabVb vObjAlphaTab = null;
	ArrayList statusArrayC = null;
	ArrayList recordIArrayC = null;
	ArrayList visionSbuArrayC = null;
	ArrayList interestBasisArrayC = null;
	ArrayList salesAquasitionChannelArrayC = null;
	ArrayList customeTiringArrayC = null;
	ArrayList accrualStatusArrayC = null;
	ArrayList accrualFlagArrayC = null;
	ArrayList accountTypeArrayC = null;
	ArrayList accountIndArrayC = null;
	ArrayList accountAttr1ArrayC = null;
	ArrayList accountAttr2ArrayC = null;
	ArrayList accountAttr3ArrayC = null;
	ArrayList freezeStatusArrayC = null;
	ArrayList sectorCodeArrayC = null;
	ArrayList subSectorCodeArrayC = null;
	ArrayList schemeCodeArrayC = null;
	ArrayList cbOrgCode1ArrayC = null;
	ArrayList cbOrgCode2ArrayC = null;
	ArrayList cbOrgCode3ArrayC = null;	
	HttpSession httpses = request.getSession();
	int queryPopupLength = -1;
	if(session.getAttribute("QueryPopupResult")!=null){
		String listResult =(String) session.getAttribute("QueryPopupResult");
		queryPopupLength = Integer.parseInt(listResult);
	}
	if(httpses.getAttribute("pageLoadValues") != null){
		List list = (ArrayList)httpses.getAttribute("pageLoadValues");
		if (list != null && list.size()>0){
			statusArrayC = (ArrayList) list.get(0);
			recordIArrayC = (ArrayList) list.get(1);
			visionSbuArrayC = (ArrayList) list.get(2);
			interestBasisArrayC = (ArrayList) list.get(3);
			salesAquasitionChannelArrayC = (ArrayList) list.get(4);
			customeTiringArrayC = (ArrayList) list.get(5);
			accrualStatusArrayC = (ArrayList) list.get(6);
			accountTypeArrayC = (ArrayList) list.get(7);
			accountIndArrayC = (ArrayList) list.get(8);
			accountAttr1ArrayC = (ArrayList) list.get(9);
			accountAttr2ArrayC = (ArrayList) list.get(10);
			accountAttr3ArrayC = (ArrayList) list.get(11);
			freezeStatusArrayC = (ArrayList) list.get(12);
			sectorCodeArrayC = (ArrayList) list.get(13);
			subSectorCodeArrayC = (ArrayList) list.get(14);
			schemeCodeArrayC = (ArrayList) list.get(15);
			cbOrgCode1ArrayC = (ArrayList) list.get(16);
			cbOrgCode2ArrayC = (ArrayList) list.get(17);
			cbOrgCode3ArrayC = (ArrayList) list.get(18);
		}		
	}
	if("Clear".equalsIgnoreCase(actionType)){
		accountsDlyGLVb = new AccountsDlyGLVb();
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
		accountsDlyGLVb = (AccountsDlyGLVb)exceptionCode.getOtherInfo();
		actionType = exceptionCode.getActionType();
	}
	if(request.getAttribute("QueryResults") != null){
		List queryList = (ArrayList)request.getAttribute("QueryResults");
		actionType = (String)queryList.get(0);
		exceptionCode = (ExceptionCode)queryList.get(1);
		accountsDlyGLVb = (AccountsDlyGLVb)exceptionCode.getOtherInfo();
		if(exceptionCode.getErrorCode()==16){
			strSeverity = "F";
			strResult = exceptionCode.getErrorMsg();
		}
	}
	String popup  ="";
	%>
<script type="text/javascript" src="js/jquery.dataTables.js"></script>
<script>
var dbStatus = '<%=accountsDlyGLVb.getDbStatus()%>';
screenVerificationReqd = '<%=accountsDlyGLVb.isVerificationRequired()%>';
actionType = '<%=actionType%>';
actionSeverity = 'S';
recordMaker = '<%=accountsDlyGLVb.getMaker()%>';
recordIndicator = '<%=accountsDlyGLVb.getRecordIndicator()%>';
actionSeverity = '<%=strSeverity%>';
function fnUpdateRestrication(){
	if(updateRestriction == "Y"){
		if(stringHasValue(updateRestCountry)){
			document.frmAccountsDlyGL.txtCountry.value = updateRestCountry;
			document.frmAccountsDlyGL.txtCountry.disabled = true;
			$("#imgCountry").removeAttr('onclick');
			$("#imgCountry").css('cursor','default');
		}
		if(stringHasValue(updateRestLeBook)){
			document.frmAccountsDlyGL.txtLeBook.value = updateRestLeBook;
			document.frmAccountsDlyGL.txtLeBook.disabled = true;
			$("#imgLeBook").removeAttr('onclick');
			$("#imgLeBook").css('cursor','default');
		}
		if(stringHasValue(updateRestAccountOfficer)){
			document.frmAccountsDlyGL.txtAccountOfficer.value = updateRestAccountOfficer;
			document.frmAccountsDlyGL.txtAccountOfficer.disabled = true;
			$("#imgTxtAccountOfficer").removeAttr('onclick');
			$("#imgTxtAccountOfficer").css('cursor','default');
		}
		if(stringHasValue(updateRestOucAttribute)){
			document.frmAccountsDlyGL.txtVisionOuc.value = updateRestOucAttribute;
			document.frmAccountsDlyGL.txtVisionOuc.disabled = true;
			$("#imgtxtVisionOuc").removeAttr('onclick');
			$("#imgtxtVisionOuc").css('cursor','default');
		}
		if(stringHasValue(updateRestVisionSbu)){
			document.frmAccountsDlyGL.lstVisionSbu.value  = updateRestVisionSbu;
			document.frmAccountsDlyGL.lstVisionSbu.disabled = true;
		}		
	}
}
function disableKeyFields(disableValue){
	document.frmAccountsDlyGL.txtCountry.disabled = disableValue;
	document.frmAccountsDlyGL.txtLeBook.disabled = disableValue;	
	document.frmAccountsDlyGL.txtAccountNo.disabled = disableValue;
	document.frmAccountsDlyGL.txtAccountStatusDate.disabled = disableValue;
	document.frmAccountsDlyGL.lstRecordIndicator.disabled = disableValue;
	$('#lstRecordIndicator').trigger("liszt:updated");
	if(disableValue == true){
		$("#imgCountry").removeAttr('onclick');
		$("#imgCountry").css('cursor','default');
		$("#imgLeBook").removeAttr('onclick');
		$("#imgLeBook").css('cursor','default');
	}
	if(disableValue == false){
		$("#imgCountry").css('cursor','pointer');
		$("#imgCountry").attr( "onclick", "fnCountryLeBook('txtCountry', 'txtLeBook', '', '<message:message code='countryLEBook' />')");
		$("#imgLeBook").css('cursor','pointer');
		$("#imgLeBook").attr( "onclick", "fnCountryLeBook('txtCountry', 'txtLeBook', '', '<message:message code='countryLEBook' />')");
	}
}
function fnClear(){
    $("#txtCsrfPreventionSalt").prop("disabled",false);
	fnSubmitForm("clearAccountsDlyGL.html","frmAccountsDlyGL");
}
function fnCopy(){
	document.getElementById('idPreviousActionType').value = 'Copy';
	if(document.getElementById("divMakerVerifier1")){
		document.getElementById("divMakerVerifier1").style.display='none';
	}
	fnSetProfile('<%=accountsDlyGLVb.getRecordIndicator() == -1 ? 0 : accountsDlyGLVb.getRecordIndicator()%>','Copy','<%=accountsDlyGLVb.isVerificationRequired()%>','<%=accountsDlyGLVb.getMaker()%>',currentMaker, pAdd, pModify, pDelete, pInquiry, pVerification, actionSeverity);	
	disableKeyFields(false);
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
	fnSubmitForm("queryAccountsDlyGL.html","frmAccountsDlyGL");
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
		queryString = $("#frmAccountsDlyGL").serialize();
	    if(ajx_req1){
		  	ajx_req1.abort();
	   	}
		 /* $('.slidingDiv').html('<img class="ajax-loader" src="images/loading.png"/>'); */
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'queryPopupAccountsDlyGL.html?'+queryString,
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
			 		  $('#lightcontent').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/>.</p>');
			      }
	 			}
		  });
}
function fnReview(){
	isReviewWindowOpen=true;
	var country = '';
	var leBook = '';	
	var accountNo = '';
	if(document.getElementById('txtAccountNo')){
		accountNo=document.getElementById('txtAccountNo').value;
	}
	if(document.getElementById('txtCountry')){
		country=document.getElementById('txtCountry').value;
	}
	if(document.getElementById('txtLeBook')){
		leBook=document.getElementById('txtLeBook').value;
	}	
	var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
	var queryString='';
	queryString=queryString+'accountNo='+accountNo;
	queryString=queryString+'&country='+country;
	queryString=queryString+'&leBook='+leBook;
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
 	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'reviewAccountsDlyGL.html?'+queryString,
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
 			 		 $('#lightcontentreview').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/>.</p>');
 			      }
 	 			}
 		  });
}
function fnValidate(){
	if(!stringHasValue(document.getElementById('txtAccountOpenDate').value)){
		$.msgBox({
		    title:"<message:message code='openDate' javaScriptEscape='true' />",
		    content:"<message:message code='alertOpenDate' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() {document.getElementById('txtAccountOpenDate').focus();}
		});
		return false;
	}
	if(!stringHasValue(document.getElementById('txtCountry').value)){
		$.msgBox({
			title:"<message:message code='currency' javaScriptEscape='true' />",
		    content:"<message:message code='alertCountry' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('txtCountry').focus(); }
		});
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
	if(!stringHasValue(document.getElementById('txtAccountNo').value)){
		$.msgBox({
			title:"<message:message code='accountNo' javaScriptEscape='true' />",
		    content:"<message:message code='alertAccountNo' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('txtAccountNo').focus(); }
		});
		return false;
	}
	if(!stringHasValue(document.getElementById('txtAccountName').value)){
		$.msgBox({
			title:"<message:message code='accountName' javaScriptEscape='true' />",
		    content:"<message:message code='alertAccountName' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('txtAccountName').focus(); }
		});
		return false;
	}
	//Validation for the field [lstAccountType]
	if (document.getElementById('lstAccountType').value =='-1'){
		$.msgBox({
		    title:"<message:message code='accountType' javaScriptEscape='true' />",
		    content:"<message:message code='alertAccountType' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() {
		    $('#lstAccountType').chosen().trigger("liszt:activate"); 
		    document.getElementById('lstAccountType').focus(); }
		});
		return false;
	}
	//Validation for the field [txtDeleteType]
	if(document.getElementById('lstAccountIndicator').value =='-1'){
		$.msgBox({
		    title:"<message:message code='accountIndicator' javaScriptEscape='true' />",
		    content:"<message:message code='alertAccountIndicator' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { 
		    $('#lstAccountIndicator').chosen().trigger("liszt:activate");
		    document.getElementById('lstAccountIndicator').focus(); }
		});
		return false;
	}
	
	if(!stringHasValue(document.getElementById('txtAccountOfficer').value)){
		$.msgBox({
			title:"<message:message code='accountOfficer' javaScriptEscape='true' />",
		    content:"<message:message code='alertAccountOfficers' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('txtAccountOfficer').focus(); }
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
	if(!stringHasValue(document.getElementById('txtVisionOuc').value)){
		$.msgBox({
			title:"<message:message code='visionOUC' javaScriptEscape='true' />",
		    content:"<message:message code='alertVisionOUC' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('txtVisionOuc').focus(); }
		});
		return false;
	}
	if(document.getElementById('lstVisionSbu').value =='-1'){
		$.msgBox({
		    title:"<message:message code='visionSBU' javaScriptEscape='true' />",
		    content:"<message:message code='alertVisionSBU' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { 
		    $('#lstVisionSbu').chosen().trigger("liszt:activate");
		    document.getElementById('lstVisionSbu').focus(); }
		});
		return false;
	}
	if(!stringHasValue(document.getElementById('txtVisionGl').value)){
		$.msgBox({
			title:"<message:message code='visionGL' javaScriptEscape='true' />",
		    content:"<message:message code='alertVisionGL' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('txtVisionGl').focus(); }
		});
		return false;
	}
	if(!stringHasValue(document.getElementById('txtGLEnrichId').value)){
		$.msgBox({
			title:"<message:message code='glEnrichId' javaScriptEscape='true' />",
		    content:"<message:message code='alertGlEnrichId' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('txtGLEnrichId').focus(); }
		});
		return false;
	}
	if(!stringHasValue(document.getElementById('txtCurrency').value)){
		$.msgBox({
			title:"<message:message code='currency' javaScriptEscape='true' />",
		    content:"<message:message code='alertCurrency' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('txtCurrency').focus(); }
		});
		return false;
	}
	if(document.getElementById('lstGenericOfficeAccount').value =='-1'){
		$.msgBox({
		    title:"<message:message code='genericOfficeAccount' javaScriptEscape='true' />",
		    content:"<message:message code='alertGenericOfficeAccount' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { 
		    $('#lstGenericOfficeAccount').chosen().trigger("liszt:activate");
		    document.getElementById('lstGenericOfficeAccount').focus(); }
		});
		return false;
	}
	if(document.getElementById('lstGenericOfficeAccount').value =='Y'){
		if(!stringHasValue(document.getElementById('txtOucStartPosition').value)){
			$.msgBox({
			    title:"<message:message code='oucstartPosition' javaScriptEscape='true' />",
			    content:"<message:message code='alertOUCStartPosition' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { document.getElementById('txtOucStartPosition').focus(); }
			});
			return false;
	}}
	if(document.getElementById('lstGenericOfficeAccount').value =='Y'){
		if(!stringHasValue(document.getElementById('txtOucNumOfChar').value)){
			$.msgBox({
			    title:"<message:message code='oucNumOfChar' javaScriptEscape='true' />",
			    content:"<message:message code='alertOUCNumOfChar' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { document.getElementById('txtOucNumOfChar').focus(); }
			});
			return false;
	}}
	if(document.getElementById('lstAccrualStatus').value =='-1'){
		$.msgBox({
		    title:"<message:message code='status' javaScriptEscape='true' />",
		    content:"<message:message code='alertAccrualStatus' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { 
		    $('#lstAccrualStatus').chosen().trigger("liszt:activate");
		    document.getElementById('lstAccrualStatus').focus(); }
		});
		return false;
	}
	if(!stringHasValue(document.getElementById('txtAccrualStatusDate').value)){
		$.msgBox({
			title:"<message:message code='statusDate' javaScriptEscape='true' />",
		    content:"<message:message code='alertAccrualStatusDate' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('txtAccrualStatusDate').focus(); }
		});
		return false;
	}
	if(stringHasValue(document.getElementById('txtAccrualStatusDate').value)){
		document.getElementById('txtAccountStatusDate').value = document.getElementById('txtAccrualStatusDate').value 
	}
	if(document.getElementById('lstFreezeStatus').value =='-1'){
		document.getElementById('lstFreezeStatus').value = 'NA';
		$('#lstFreezeStatus').trigger("liszt:updated");
	}
	if(document.getElementById('lstAccountStatus').value =='-1'){
		document.getElementById('lstAccountStatus').value = '0';
		$('#lstAccountStatus').trigger("liszt:updated");
	}
	return true;
}
function fnAdd(){
	if(fnValidate()){
		if(document.getElementById('lstAccountStatus').value != 0){
			$.msgBox({
			    title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertAdditionofonlyactiverecordisallowed' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstAccountStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstAccountStatus').focus(); }
			});
			return;
		}
		fnSubmitForm("addAccountsDlyGL.html","frmAccountsDlyGL");
	}
}
function fnModify(){
	if(fnValidate()){
		if(dbStatus == 9 && document.getElementById('lstAccountStatus').value == 9){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertCannotmodifyadeletedrecord' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstAccountStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstAccountStatus').focus(); }
			});			
			return false;
		}
		if(document.getElementById('lstRecordIndicator').value == 3){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertDeletePendingrecordscannotbemodified' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstAccountStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstAccountStatus').focus(); }
			});
			return false;
		}
		if(document.getElementById('lstAccountStatus').value == 9){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertDeleteStatuscannotbesetthroughModifyoption' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstAccountStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstAccountStatus').focus(); }
			});
			return false;
		}
		if ((!(dbStatus == 0)) && (!(document.getElementById('lstAccountStatus').value == 0))){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertModifyallowedonlyforActiveRecord' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstAccountStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstAccountStatus').focus(); }
			});
			return false;
		}
		if(document.getElementById('lstRecordIndicator').selectedItem && document.getElementById('lstRecordIndicator').value == 2 
				&& document.getElementById('lstAccountStatus').selectedItem && (document.getElementById('lstAccountStatus').value == 1 
						|| document.getElementById('lstAccountStatus').value == 9 || document.getElementById('lstAccountStatus').value == 2)){
			document.getElementById('lstAccountStatus').focus();
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertOnlyactiverecordisallowedforAddPending' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstAccountStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstAccountStatus').focus(); }
			});
			return false;
		}
		if(document.getElementById('lstRecordIndicator').value == 2 && document.getElementById('lstAccountStatus').value !=0){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertOnlyactiverecordisallowedforAddPending' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstAccountStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstAccountStatus').focus(); }
			});
			return false;
		}  
		if(document.getElementById('lstRecordIndicator').selectedItem && document.getElementById('lstRecordIndicator').value == -1 
				&& document.getElementById('lstAccountStatus').value != 0){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertAdditionofonlyactiverecordisallowed' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstAccountStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstAccountStatus').focus(); }
			});
			return false;
		}
		fnSubmitForm("modifyAccountsDlyGL.html","frmAccountsDlyGL");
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
		fnSubmitForm("deleteAccountsDlyGL.html","frmAccountsDlyGL");
	}
}
function fnApprove(){
	if(fnValidate()){
		fnSubmitForm("approveAccountsDlyGL.html","frmAccountsDlyGL");
	}
}
function fnReject(){
	if(fnValidate()){
		fnSubmitForm("rejectAccountsDlyGL.html","frmAccountsDlyGL");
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
	fnSubmitForm("queryAccountsDlyGL.html","frmAccountsDlyGL");
}
function fnClearAccountOfficers(){
	if(!stringHasValue(document.getElementById('txtAccountOfficer').value)){
		document.getElementById('txtAccountOfficerName').value = "";	
	}
}
function fnClearCustomerId(){
	if(!stringHasValue(document.getElementById('txtCustomerId').value)){
		document.getElementById('txtCustomerName').value = "";	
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
<form  action="post" name="frmAccountsDlyGL" id="frmAccountsDlyGL">
<input type="hidden" id="popup" name="popup"/>
<input type="hidden" id="idPreviousActionType" name="previousActionType"/>
<input type="hidden" name="dateCreation" value="<%=accountsDlyGLVb.getDateCreation()%>"/>
<input type="hidden" name="dateLastModified" value="<%=accountsDlyGLVb.getDateLastModified()%>"/>
<input type="hidden" name="maker" value="<%=accountsDlyGLVb.getMaker()%>"/>
<input type="hidden" name="verifier" value="<%=accountsDlyGLVb.getVerifier()%>"/>
<input type="hidden" name="csrfPreventionSalt" id="txtCsrfPreventionSalt" value="<c:out value='${csrfPreventionSalt}'/>"/>

<table border="0"  id="tableID"  width="100%" cellpadding="0" cellspacing="1">
<tbody>
	<tr>
		<td nowrap><message:message code="recordIndicator" /></td>
		<td >
	       <select  name="recordIndicator" id="lstRecordIndicator" style="width:308px;" class='chosen-select'>
	       <% for (Ctr = 0; Ctr < recordIArrayC.size(); Ctr++){
				vObjNumTab = (NumSubTabVb) recordIArrayC.get(Ctr);
				if (accountsDlyGLVb.getRecordIndicator()== vObjNumTab.getNumSubTab()){%>
				<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
				<%}else{%>
				<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
				<%}}%>
				</select>
			
		</td>
		<td nowrap id="tdID"><message:message code="statusDate" /></td>
		  <td id="tdID">
			<input class=" x-form-text x-form-field" type="text"  autocomplete="off" style="width: 300px;background-color:white" value="<%=accountsDlyGLVb.getAccountStatusDate()%>"
			 name="accountStatusDate" readonly="readonly" id="txtAccountStatusDate" maxlength=10>
		</td>
	</tr>
	<tr>
		<td id="tdID" nowrap><message:message code="status" /></td>
		<td id="tdID">
				<select  name="accountStatus" id="lstAccountStatus" style="width:308px;" class='chosen-select'>
				<option  value="-1"><message:message code="select" /></option>
				<% for (Ctr = 0; Ctr < statusArrayC.size(); Ctr++){
					vObjNumTab = (NumSubTabVb) statusArrayC.get(Ctr);
					if (accountsDlyGLVb.getAccountStatus()== vObjNumTab.getNumSubTab()){%>
						<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
					<%}else{%>
						<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
					<%}}%>
				</select>
			
		</td>
		<td nowrap id="tdID"><message:message code="openDate" /></td>
		  <td id="tdID">
			<input class=" x-form-text x-form-field" type="text"  autocomplete="off" style="width: 300px;background-color:white" value="<%=accountsDlyGLVb.getAccountOpenDate()%>"
			 name="accountOpenDate" readonly="readonly" id="txtAccountOpenDate" maxlength=10>
		</td>
	</tr>
	<tr>
		<td nowrap id="tdID"><message:message code="country" />&nbsp;<span style="color:red;">*</span></td>
		 <td id="tdID">
			<input type="text" style="width: 300px;text-transform: uppercase" autocomplete="off" size="25" 
			onblur="fnEnterOnlyAlpha(event, this);" onkeyup="return fnEnterOnlyAlpha(event,this);" onkeypress="return fnEnterOnlyAlpha(event,this);" 
			maxlength="2" value="<%=accountsDlyGLVb.getCountry()%>" id="txtCountry" name="country" class=" x-form-text x-form-field">
			<img src="resources/themes/images/nav_screen_23.png" id='imgCountry' class="magimg" onclick="fnCountryLeBook('txtCountry', 'txtLeBook', '', '<message:message code='countryLEBook' />')"/>

		</td>
		<td nowrap id="tdID"><message:message code="leBook" />&nbsp;<span style="color:red;">*</span></td>
		 <td id="tdID">
			<input type="text" style="width: 300px;text-transform: uppercase" autocomplete="off" size="25" 
			onkeypress="return blockNonNumbers(this, event, false, false);" onKeyUp="blockNonNumbers(this, event, false, false);" 
			maxlength="2" value="<%=accountsDlyGLVb.getLeBook()%>" id="txtLeBook" name="leBook" class=" x-form-text x-form-field">
			<img src="resources/themes/images/nav_screen_23.png" id='imgLeBook' class="magimg" onclick="fnCountryLeBook('txtCountry', 'txtLeBook', '', '<message:message code='countryLEBook' />')"/>
		</td>
	</tr>
	<tr>
		<td nowrap id="tdID"><message:message code="accountNo" />&nbsp;<span style="color:red;">*</span></td>
		 <td id="tdID">
			<input type="text" style="width: 300px;text-transform: uppercase" autocomplete="off" 
			size="25" onblur="fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
			maxlength="20" value="<%=accountsDlyGLVb.getAccountNo()%>" id="txtAccountNo" name="accountNo" class=" x-form-text x-form-field">
		</td>
		<td nowrap id="tdID"><message:message code="accountName" /></td>
		 <td id="tdID">
			<input type="text" style="width: 300px;" autocomplete="off" size="25" 
			maxlength="80" value="<%=accountsDlyGLVb.getAccountName()%>" id="txtAccountName" name="accountName" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>
		<td nowrap id="tdID"><message:message code="accountType" /></td>
		 <td id="tdID">
			
				<select  name="accountType" id="lstAccountType" style="width:308px;" class='chosen-select'>
				<option value="-1"><message:message code="select" /></option>
				<% for (Ctr = 0; Ctr < accountTypeArrayC.size(); Ctr++){
					vObjAlphaTab = (AlphaSubTabVb) accountTypeArrayC.get(Ctr);
					if (accountsDlyGLVb.getAccountType().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
						<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
					<%}else{%>
						<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
					<%}}%>
				</select>
			
		</td>
		<td nowrap id="tdID"><message:message code="accountIndicator" /></td>
		 <td id="tdID">
			 
				<select  name="accountIndicator" id="lstAccountIndicator" style="width:308px;"class='chosen-select'>
				<option value="-1"><message:message code="select" /></option>
				<% for (Ctr = 0; Ctr < accountIndArrayC.size(); Ctr++){
					vObjAlphaTab = (AlphaSubTabVb) accountIndArrayC.get(Ctr);
					if (accountsDlyGLVb.getAccountIndicator().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
						<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
					<%}else{%>
						<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
					<%}}%>
				</select>
			
		</td>
	</tr>
	<tr>
		<td nowrap id="tdID"><message:message code="freezeStatus" /></td>
		 <td id="tdID">
			<select  name="freezeStatus" id="lstFreezeStatus" style="width:308px;" class='chosen-select'>
			<option  value="-1"><message:message code="select" /></option>
			<% for (Ctr = 0; Ctr < freezeStatusArrayC.size(); Ctr++){
				vObjAlphaTab = (AlphaSubTabVb) freezeStatusArrayC.get(Ctr);
				if (accountsDlyGLVb.getFreezeStatus().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
					<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}else{%>
					<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}}%>
			</select>
		</td>
		<td nowrap id="tdID"><message:message code="iban" /></td>
		 <td id="tdID">
			<input type="text" style="width: 300px;" 
			autocomplete="off" size="25" maxlength="23" 
			value="<%=accountsDlyGLVb.getStrIBan()%>" 
			id="txtStrIBan" name="strIBan" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>
		<td nowrap id="tdID"><message:message code="accountOfficer" /></td>
		 <td id="tdID">
			<input type="text" onblur="fnEnterAlphaNumber(event, this);fnClearAccountOfficers()" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" style="width: 300px;text-transform: uppercase" 
			autocomplete="off" maxlength="15" size="20" class=" x-form-text x-form-field" value="<%=accountsDlyGLVb.getAccountOfficer()%>" id="txtAccountOfficer" name="accountOfficer">
			<img src="resources/themes/images/nav_screen_23.png" id='imgTxtAccountOfficer' class="magimg" onclick="fnAccountOfficer('txtAccountOfficer', 'txtAccountOfficerName', 'txtCountry', 'txtLeBook', '<message:message code='accountOfficer' />')"/>
		</td>
		<td nowrap id="tdID"><message:message code="name" /></td>
		 <td id="tdID">
			<input type="text" style="width: 300px;text-transform: uppercase;" readonly="readonly" autocomplete="off" size="25" 
			maxlength="45" value="<%=accountsDlyGLVb.getAccountOfficerName()%>" id="txtAccountOfficerName" name="accountOfficerName" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>	
		<td nowrap id="tdID"><message:message code="customerId" /></td>
		<td id="tdID">
			<input type="text" onblur="fnEnterAlphaNumber(event, this);fnClearCustomerId()" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" maxlength="14" style="width: 300px;text-transform: uppercase" 
			autocomplete="off" size="20" class=" x-form-text x-form-field" value="<%=accountsDlyGLVb.getCustomerId()%>" name="customerId" id="txtCustomerId">
			<img src="resources/themes/images/nav_screen_23.png" class="magimg" onclick="fnCustomers('txtCustomerId','txtCustomerName','txtCountry','txtLeBook','<message:message code='customerId' />')"/>
		</td>
		<td nowrap id="tdID"><message:message code="name" /></td>
		 <td id="tdID">
			<input type="text" style="width: 300px;text-transform: uppercase" readonly="readonly" autocomplete="off" size="25" 
			maxlength="80" value="<%=accountsDlyGLVb.getCustomerName()%>" id="txtCustomerName" name="customerName" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>	
		<td nowrap id="tdID"><message:message code="visionOUC" /></td>
		 <td id="tdID">
			<input type="text" style="width: 300px;text-transform: uppercase" autocomplete="off" size="25" 
			onblur="fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
			maxlength="10" value="<%=accountsDlyGLVb.getVisionOuc()%>" id="txtVisionOuc" name="visionOuc" class=" x-form-text x-form-field">
			<img src="resources/themes/images/nav_screen_23.png" id='imgtxtVisionOuc' class="magimg" onclick="fnVisionOuc('txtVisionOuc','','txtCountry','txtLeBook','<message:message code='visionOUC' />')"/>
		</td>
		<td nowrap id="tdID"><message:message code="visionSBU" /></td>
		<td id="tdID">
			<select  name="visionSbu" id="lstVisionSbu" style="width:308px;" class='chosen-select'>
			<option  value="-1"><message:message code="select" /></option>
			<% for (Ctr = 0; Ctr < visionSbuArrayC.size(); Ctr++){
				vObjAlphaTab = (AlphaSubTabVb) visionSbuArrayC.get(Ctr);
				if (accountsDlyGLVb.getVisionSbu().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
					<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}else{%>
					<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}}%>
			</select>
		</td>
	</tr>
	<tr>	
		<td id="tdID"><message:message code="visionGL" /></td>
		<td id="tdID">
			<input type="text" onkeypress="return blockNonNumbers(this, event, false, false);" maxlength="12" style="width: 300px;" 
			autocomplete="off" size="20" class=" x-form-text x-form-field" value="<%=accountsDlyGLVb.getVisionGl()%>" name="visionGl" id="txtVisionGl">
			<img src="resources/themes/images/nav_screen_23.png" class="magimg" onclick="fnGlCodes('txtVisionGl','','txtCountry','txtLeBook','<message:message code='visionGL' />')"/>
		</td>
		<td nowrap id="tdID"><message:message code="glEnrichId" /></td>
		 <td id="tdID">
			<input type="text" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" maxlength="4" style="width: 300px;text-transform: uppercase" autocomplete="off" size="20" 
			class=" x-form-text x-form-field" value="<%=accountsDlyGLVb.getGlEnrichId()%>" name="glEnrichId" id="txtGLEnrichId">
			<img src="resources/themes/images/nav_screen_23.png" class="magimg" onclick="fnGlEnrichId('txtGLEnrichId','','<message:message code='glEnrichId' />')"/>
		</td>
	</tr>
	<tr>
		<td nowrap id="tdID"><message:message code="currency" /></td>
		<td id="tdID">
			<input type="text" onblur="fnEnterOnlyAlpha(event, this)" onkeyup="return fnEnterOnlyAlpha(event, this);" onkeypress="return fnEnterOnlyAlpha(event, this);" maxlength="3" style="width: 300px;text-transform: uppercase" autocomplete="off" size="20" 
			class=" x-form-text x-form-field" value="<%=accountsDlyGLVb.getCurrency()%>" name="currency" id="txtCurrency">
			<img src="resources/themes/images/nav_screen_23.png" class="magimg" onclick="fnCurrency('txtCurrency','','<message:message code='currency' />')"/>
		</td>
		<td nowrap id="tdID"><message:message code="poolCode" /></td>
		 <td id="tdID">
			<input type="text" style="width: 300px;text-transform: uppercase" autocomplete="off" size="25" 
			onblur="fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
			maxlength="6" value="<%=accountsDlyGLVb.getPoolCode()%>" id="txtPoolCode" name="poolCode" class=" x-form-text x-form-field">
			<img src="resources/themes/images/nav_screen_23.png" class="magimg" onclick="fnPoolCodes('txtPoolCode','','txtCountry','txtLeBook','<message:message code='poolCodes' />')"/>
		</td>
	</tr>
	<tr>	
		<td nowrap id="tdID"><message:message code="genericOfficeAccount" /></td>
		<td id="tdID">
			  <select style="width:308px;" id="lstGenericOfficeAccount" name="genericOfficeAccount" class='chosen-select'>
				<option value="-1"><message:message code="select" /></option>
				<option <%if("Y".equalsIgnoreCase(accountsDlyGLVb.getGenericOfficeAccount())){%> selected<% }%> value="Y">Yes</option>
	         	<option <% if("N".equalsIgnoreCase(accountsDlyGLVb.getGenericOfficeAccount())){ %> selected <% }%> value="N">No</option>
			</select>
		</td>
		<td nowrap id="tdID"><message:message code="oucstartPosition"/></td>
		 <td id="tdID">
			<input type="text" style="width: 300px;text-transform: uppercase;text-align:right;" autocomplete="off" size="25" 
			onblur="fnOnlyInt(event, this);" onkeypress="return blockNonNumbers(this, event, false, false);" 
			maxlength="2" value="<%=accountsDlyGLVb.getOucStartPosition()%>" id="txtOucStartPosition" name="oucStartPosition" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>
		<td nowrap id="tdID"><message:message code="oucNumOfChar"/></td>
		 <td id="tdID">
			<input type="text" style="width: 300px;text-transform: uppercase;text-align:right;" autocomplete="off" size="25" 
			onblur="fnOnlyInt(event, this);" onkeypress="return blockNonNumbers(this, event, false, false);" 
			maxlength="2" value="<%=accountsDlyGLVb.getOucNumOfChar()%>" id="txtOucNumOfChar" name="oucNumOfChar" class=" x-form-text x-form-field">
		</td>	
	</tr>
	<tr>
		<td colspan="6" id="tdID"><hr id="hrcol"></td>
	</tr>
	<tr>
		<td colspan="4" id="tdID"><label style="font-size:12px;padding-bottom: 8px;color: #29ABE1 !important"><message:message code="interestbasis"/></label></td>
	</tr>	
	<tr>	
		<td nowrap id="tdID"><message:message code="debit"/></td>
		<td id="tdID">
				<select  name="interestBasisDr" id="lstInterestBasisDr" style="width:308px;" class='chosen-select'>
				<option  value="-1"><message:message code="select" /></option>
				<% for (Ctr = 0; Ctr < interestBasisArrayC.size(); Ctr++){
					vObjNumTab = (NumSubTabVb) interestBasisArrayC.get(Ctr);
					if (accountsDlyGLVb.getInterestBasisDr()== vObjNumTab.getNumSubTab()){%>
						<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
					<%}else{%>
						<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
					<%}}%>
				</select>
		</td>
		<td nowrap id="tdID"><message:message code="credit"/></td>
		<td id="tdID">
				<select  name="interestBasisCr" id="lstInterestBasisCr" style="width:308px;" class='chosen-select'>
				<option  value="-1"><message:message code="select" /></option>
				<% for (Ctr = 0; Ctr < interestBasisArrayC.size(); Ctr++){
					vObjNumTab = (NumSubTabVb) interestBasisArrayC.get(Ctr);
					if (accountsDlyGLVb.getInterestBasisCr()== vObjNumTab.getNumSubTab()){%>
						<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
					<%}else{%>
						<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
					<%}}%>
				</select>
		</td>
	</tr>
	<tr>
		<td colspan="4" id="tdID"><label style="font-size:12px;padding-bottom: 8px;color: #29ABE1 !important"><message:message code="interestRate"/></label></td>
	</tr>
	<tr>	
		<td nowrap id="tdID"><message:message code="debit"/></td>
		<td id="tdID">
			  <input type="text" style="width: 300px;text-align:right;uppercase" autocomplete="off" size="25" 
			  onfocus="replaceingComma(event);" onblur="extractNumber(this,4,7,false);fnAddComma(this, 7);" 
			  onkeypress="return blockNonNumbers(this, event, true, false);" onKeyUp="extractNumber(this,4,7,false);blockNonNumbers(this, event, true, false);" 
			  maxlength="12" value="<%=accountsDlyGLVb.getInterestRateDr()%>" id="txtInterestRateDr" name="interestRateDr" class=" x-form-text x-form-field">
		</td>
		<td nowrap id="tdID"><message:message code="credit"/></td>
		<td id="tdID">
			  <input type="text" style="width: 300px;text-align:right;text-transform: uppercase" autocomplete="off" size="25" 
			  onfocus="replaceingComma(event);" onblur="extractNumber(this,4,7,false);fnAddComma(this, 7);" 
			  onkeypress="return blockNonNumbers(this, event, true, false);" onKeyUp="extractNumber(this,4,7,false);blockNonNumbers(this, event, true, false);" 
			  maxlength="12" value="<%=accountsDlyGLVb.getInterestRateCr()%>" id="txtInterestRateCr" name="interestRateCr" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>
		<td colspan="6" id="tdID"><hr id="hrcol"></td>
	</tr>
	<tr>
		<td colspan="4" id="tdID"><label style="font-size:12px;padding-bottom: 8px;color: #29ABE1 !important"><message:message code="accrual"/></label></td>
	</tr>
	<tr>	
		<td nowrap id="tdID"><message:message code="status"/></td>
		<td id="tdID">
			
				<select  name="accrualStatus" id="lstAccrualStatus" style="width:308px;" class='chosen-select'>
				<option  value="-1"><message:message code="select" /></option>
				<% for (Ctr = 0; Ctr < accrualStatusArrayC.size(); Ctr++){
					vObjNumTab = (NumSubTabVb) accrualStatusArrayC.get(Ctr);
					if (accountsDlyGLVb.getAccrualStatus()== vObjNumTab.getNumSubTab()){%>
						<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
					<%}else{%>
						<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
					<%}}%>
				</select>
			
		</td>
		<td nowrap id="tdID"><message:message code="flag"/></td>
		<td id="tdID">
			
				<select  name="accountAccrualFlag" id="lstAccountAccrualFlag" style="width:308px;" class='chosen-select'>
					<option  value="-1"><message:message code="select" /></option>
					<option <% if("O".equalsIgnoreCase(accountsDlyGLVb.getAccountAccrualFlag())){%> selected<% }%> value="O">Open</option>
		         	<option <% if("C".equalsIgnoreCase(accountsDlyGLVb.getAccountAccrualFlag())){ %> selected <% }%> value="C">Copy</option>
				</select>
			
		</td>
	</tr>
	<tr>	
		<td nowrap id="tdID"><message:message code="statusDate"/></td>
		<td id="tdID">
			<input class=" x-form-text x-form-field" type="text"  autocomplete="off" style="width: 300px;background-color:white" value="<%=accountsDlyGLVb.getAccrualStatusDate()%>"
			 name="accrualStatusDate" readonly="readonly" id="txtAccrualStatusDate" maxlength=10>
		</td>
		<td nowrap id="tdID"><message:message code="limitDate"/></td>
		<td id="tdID">
			<input class=" x-form-text x-form-field" type="text"  autocomplete="off" style="width: 300px;background-color:white" value="<%=accountsDlyGLVb.getAccountAccrualLimitDate()%>"
			 name="accountAccrualLimitDate" readonly="readonly" id="txtAccountAccrualLimitDate" maxlength=10>
		</td>
	</tr>
	<tr>
		<td colspan="6" id="tdID"><hr id="hrcol"></td>
	</tr>
	<tr>	
		<td nowrap id="tdID"><message:message code="creditLine"/></td>
		<td id="tdID">
			<input type="text" style="width: 300px;text-transform: uppercase" autocomplete="off" size="25" 
			onblur="fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
			maxlength="10" value="<%=accountsDlyGLVb.getCreditLine()%>" id="txtCreditLine" name="creditLine" class=" x-form-text x-form-field">
		</td>
		<td nowrap id="tdID"><message:message code="internalACID"/></td>
		<td id="tdID">
			<input type="text" style="width: 300px;" autocomplete="off" size="25" 
			maxlength="10" value="<%=accountsDlyGLVb.getInternalAcid()%>" id="txtInternalAcid" name="internalAcid" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>	
		<td nowrap id="tdID"><message:message code="marketingCompaign"/></td>
		<td id="tdID">
			<input type="text" style="width: 300px;" autocomplete="off" size="25" 
			maxlength="20" value="<%=accountsDlyGLVb.getMarketingCampaign()%>" id="txtMarketingCampaign" name="marketingCampaign" class=" x-form-text x-form-field">
		</td>
		<td nowrap id="tdID"><message:message code="salesAcquisitionChannel"/></td>
		<td id="tdID">
		
			<select  name="salesAcquisitionChannel" id="lstSalesAcquisitionChannel" style="width:308px;" class='chosen-select'>
			<option value="-1"><message:message code="select" /></option>
			<% for (Ctr = 0; Ctr < salesAquasitionChannelArrayC.size(); Ctr++){
				vObjAlphaTab = (AlphaSubTabVb) salesAquasitionChannelArrayC.get(Ctr);
				if (accountsDlyGLVb.getSalesAcquisitionChannel().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
					<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}else{%>
					<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}}%>
			</select>
		
		</td>
	</tr>
	<tr>	
		<td nowrap id="tdID"><message:message code="crossSaleReferId"/></td>
		<td id="tdID">
			<input type="text" style="width: 300px;" autocomplete="off" size="25" 
			maxlength="20" value="<%=accountsDlyGLVb.getCrosssaleReferId()%>" id="txtCrosssaleReferId" name="crosssaleReferId" class=" x-form-text x-form-field">
		</td>
		<td nowrap id="tdID"><message:message code="customerTiering"/></td>
		<td id="tdID">
		 
			<select  name="customerTiering" id="lstCustomerTiering" style="width:308px;"class='chosen-select'>
			<option value="-1"><message:message code="select" /></option>
			<% for (Ctr = 0; Ctr < customeTiringArrayC.size(); Ctr++){
				vObjAlphaTab = (AlphaSubTabVb) customeTiringArrayC.get(Ctr);
				if (accountsDlyGLVb.getCustomerTiering().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
					<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}else{%>
					<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}}%>
			</select>
		  
		</td>
	</tr>
	<tr>	
		<td nowrap id="tdID"><message:message code="sectorCode"/></td>
		<td id="tdID">
		 
			<select  name="sectorCode" id="lstSectorCode" style="width:308px;"class='chosen-select'>
			<option  value="-1"><message:message code="select" /></option>
			<% for (Ctr = 0; Ctr < sectorCodeArrayC.size(); Ctr++){
				vObjAlphaTab = (AlphaSubTabVb) sectorCodeArrayC.get(Ctr);
				if (accountsDlyGLVb.getSectorCode().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
					<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}else{%>
					<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}}%>
			</select>
		  
		</td>
		<td nowrap id="tdID"><message:message code="scanMandate"/></td>
		<td id="tdID">
		 
			<select  name="scanMandate" id="lstScanMandate" style="width:308px;"class='chosen-select'>
				<option value="-1"><message:message code="select" /></option>
				<option <% if("Y".equalsIgnoreCase(accountsDlyGLVb.getScanMandate())){%> selected<% }%> value="Y">Yes</option>
	         	<option <% if("N".equalsIgnoreCase(accountsDlyGLVb.getScanMandate())){ %> selected <% }%> value="N">No</option>
			</select>
		  
		</td>
	</tr>
	<tr>	
		<td nowrap id="tdID"><message:message code="subSectorCode"/></td>
		 <td id="tdID">
			<select  name="subSectorCode" id="lstSubSectorCode" style="width:308px;" class='chosen-select'>
			<option  value="-1"><message:message code="select" /></option>
			<% for (Ctr = 0; Ctr < subSectorCodeArrayC.size(); Ctr++){
				vObjAlphaTab = (AlphaSubTabVb) subSectorCodeArrayC.get(Ctr);
				if (accountsDlyGLVb.getSubSectorCode().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
					<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}else{%>
					<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}}%>
			</select>
		</td>
	</tr>
	<tr>	
		<td nowrap id="tdID"><message:message code="schemeCode"/></td>
		<td id="tdID">
			<select  name="schemeCode" id="lstSchemeCode" style="width:308px;" class='chosen-select'>
			<option  value="-1"><message:message code="select" /></option>
			<% for (Ctr = 0; Ctr < schemeCodeArrayC.size(); Ctr++){
				vObjAlphaTab = (AlphaSubTabVb) schemeCodeArrayC.get(Ctr);
				if (accountsDlyGLVb.getSchemeCode().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
					<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}else{%>
					<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}}%>
			</select>
		</td>
		<td nowrap id="tdID"><message:message code="cbOrgCOde1"/></td>
		<td id="tdID">
			<select  name="cbOrgCode1" id="lstCbOrgCode1" style="width:308px;" class='chosen-select'>
			<option  value="-1"><message:message code="select" /></option>
			<% for (Ctr = 0; Ctr < cbOrgCode1ArrayC.size(); Ctr++){
				vObjAlphaTab = (AlphaSubTabVb) cbOrgCode1ArrayC.get(Ctr);
				if (accountsDlyGLVb.getCbOrgCode1().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
					<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}else{%>
					<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}}%>
			</select>
		</td>
	</tr>
	<tr>	
		<td nowrap id="tdID"><message:message code="cbOrgCOde2"/></td>
		<td id="tdID">
			<select  name="cbOrgCode2" id="lstCbOrgCode2" style="width:308px;" class='chosen-select'>
			<option value="-1"><message:message code="select" /></option>
			<% for (Ctr = 0; Ctr < cbOrgCode2ArrayC.size(); Ctr++){
				vObjAlphaTab = (AlphaSubTabVb) cbOrgCode2ArrayC.get(Ctr);
				if (accountsDlyGLVb.getCbOrgCode2().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
					<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}else{%>
					<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}}%>
			</select>
		</td>
		<td nowrap id="tdID"><message:message code="cbOrgCOde3"/></td>
		<td id="tdID">
			<select  name="cbOrgCode3" id="lstCbOrgCode3" style="width:308px;" class='chosen-select'>
			<option  value="-1"><message:message code="select" /></option>
			<% for (Ctr = 0; Ctr < cbOrgCode3ArrayC.size(); Ctr++){
				vObjAlphaTab = (AlphaSubTabVb) cbOrgCode3ArrayC.get(Ctr);
				if (accountsDlyGLVb.getCbOrgCode3().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
					<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}else{%>
					<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}}%>
			</select>
		</td>
	</tr>
	<tr>
		<td colspan="6" id="tdID"><hr id="hrcol"></td>
	</tr>
	<tr>	
		<td nowrap id="tdID"><message:message code="attribute1"/></td>
		<td id="tdID">
			<select  name="accountAttribute1" id="lstAccountAttribute1" style="width:308px;" class='chosen-select'>
			<option value="-1"><message:message code="select" /></option>
			<% for (Ctr = 0; Ctr < accountAttr1ArrayC.size(); Ctr++){
				vObjAlphaTab = (AlphaSubTabVb) accountAttr1ArrayC.get(Ctr);
				if (accountsDlyGLVb.getAccountAttribute1().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
					<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}else{%>
					<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}}%>
			</select>
		</td>
		<td nowrap id="tdID"><message:message code="attribute2"/></td>
		<td id="tdID">
			<select  name="accountAttribute2" id="lstAccountAttribute2" style="width:308px;" class='chosen-select'>
			<option value="-1"><message:message code="select" /></option>
			<% for (Ctr = 0; Ctr < accountAttr2ArrayC.size(); Ctr++){
				vObjAlphaTab = (AlphaSubTabVb) accountAttr2ArrayC.get(Ctr);
				if (accountsDlyGLVb.getAccountAttribute2().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
					<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}else{%>
					<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}}%>
			</select>
		</td>
	</tr>
	<tr>	
		<td nowrap id="tdID"><message:message code="attribute3"/></td>
		<td id="tdID">
			<select  name="accountAttribute3" id="lstAccountAttribute3" style="width:308px;" class='chosen-select'>
			<option  value="-1"><message:message code="select" /></option>
			<% for (Ctr = 0; Ctr < accountAttr3ArrayC.size(); Ctr++){
				vObjAlphaTab = (AlphaSubTabVb) accountAttr3ArrayC.get(Ctr);
				if (accountsDlyGLVb.getAccountAttribute3().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
					<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}else{%>
					<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}}%>
			</select>
		</td>
	</tr>
	<tr><td nowrap id="tdID"></tr>
</table>
<% if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length() > 0){
		if("F".equalsIgnoreCase(strSeverity)){%>
			<script>
			actionType = '<%=ValidationUtil.isValid(accountsDlyGLVb.getPreviousActionType())? accountsDlyGLVb.getPreviousActionType() : actionType%>';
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
				var limit = document.frmAccountsDlyGL.elements.length;
				for (i=0;i<limit;i++) {
					document.frmAccountsDlyGL.elements[i].disabled = true;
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
		$('#txtAccrualStatusDate').datepick();
		$('#txtAccountStatusDate').datepick();
		$('#txtAccountAccrualLimitDate').datepick();
		$('#txtAccountOpenDate').datepick();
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
							<% if (accountsDlyGLVb.getMaker() != 0){%> <%=accountsDlyGLVb.getMaker()%> 
							<input type="hidden" name="htxtmainverifier" value="<%=accountsDlyGLVb.getMaker()%>"/><%}%>					
						</td>
						<td nowrap width="33.3%" style="padding-top:3px;padding-bottom:3px;">
							<b><message:message code="name"/>&nbsp;:&nbsp;&nbsp;</b>
							<% if (accountsDlyGLVb.getMaker() != 0){%> <%=accountsDlyGLVb.getMakerName()%> <%}%>
							<input type="hidden" name="makerName" value="<%=accountsDlyGLVb.getMakerName()%>"/>
						</td>
						<td nowrap style="float: right;padding-top:3px;padding-bottom:3px; padding-right: 10px;">
							<div style="width:190px;text-align: left;">
								<b><message:message code="dateCreated"/>&nbsp;&nbsp;:&nbsp;&nbsp;</b>
								<%=accountsDlyGLVb.getDateCreation()%>
								<input type="hidden" name="dateCreation" value="<%=accountsDlyGLVb.getDateCreation()%>"/>
							</div>
						</td>
					</tr>
			</table>
			<table border="0"  cellpadding="0" cellspacing="0"  id="makerTable1" width="98%">
					<tr style="background-color: #C9D8EB;">
					<td nowrap width="43.3%" style="padding-left:10px;padding-top:3px;padding-bottom:3px;">
						<b><message:message code="verifier" />&nbsp;:&nbsp;&nbsp;</b>
						<%if (accountsDlyGLVb.getVerifier() != 0){%> <%=accountsDlyGLVb.getVerifier()%> 
						<input type="hidden" name="htxtmainverifier" value="<%=accountsDlyGLVb.getVerifier()%>"/><%}%>					
					</td>
					<td nowrap width="33.3%" style="padding-top:3px;padding-bottom:3px;">
						<b><message:message code="name" />&nbsp;:&nbsp;&nbsp;</b>
						<% if (accountsDlyGLVb.getVerifier() != 0){%> <%=accountsDlyGLVb.getVerifierName()%> <%}%>
						<input type="hidden" name="verifierName" value="<%=accountsDlyGLVb.getVerifierName()%>"/>
					</td>
					<td nowrap style="float: right;padding-top:3px;padding-bottom:3px; padding-right: 10px;">
						<div style="width:190px;text-align: left;">
							<b><message:message code="dateModified" />&nbsp;:&nbsp;&nbsp;</b>
							<%=accountsDlyGLVb.getDateLastModified()%>
							<input type="hidden" name="dateLastModified" value="<%=accountsDlyGLVb.getDateLastModified()%>"/>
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
			<span class="wowwindow-title"><message:message code="review"/></span>
		</div>
		<div class="slidingDivreview" style="display: block;background-color:#000;height:500px;width:560px;">
		</div>
	</div>
	<div id="fadecontentreview" class="black_overlaycontentreview"></div>
	
	
<div id="lightcontent" class="white_overlaycontent">
	<div class="wowwindow-controlbar">
		<div onclick="lightclose();" title="<message:message code="clickToClose"/>"style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
		<div id="show_hide" title="<message:message code="clickToMinimize"/>" style="margin-top:5px;cursor:pointer;" class="x-tool x-tool-toggle "></div>
		<span class="wowwindow-title"><message:message code="query"/></span>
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