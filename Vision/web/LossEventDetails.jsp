<%@page import="com.vision.util.ValidationUtil"%>
<%@page import="com.vision.util.CommonUtils"%>
<%@include file="taglib_includes.jsp" %>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
 <%@page import="com.vision.util.Constants"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.wb.MenuWb"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.vb.LossEventDetailsVb"%>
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
  	ArrayList arrListAlphaNum = null;
  	ArrayList<LossEventDetailsVb> lostEventDetailsList = null;
  	String strMakerName       = "";
	String strVerifierName    = "";
	NumSubTabVb vObjNumTab   = null;
	LossEventDetailsVb vObjMain = null;
	ExceptionCode exceptionCode = null;
	ArrayList<NumSubTabVb> groupIdAC = null;
	ArrayList<NumSubTabVb> countryAC = null;
	ArrayList<NumSubTabVb> regionAC = null;
	ArrayList<NumSubTabVb> legalEntityAC = null;
	ArrayList<NumSubTabVb> lossTypeAC = null;
	ArrayList<NumSubTabVb> lossCatAC = null;
	ArrayList<NumSubTabVb> lossSubCatAC = null;
	ArrayList<NumSubTabVb> intBlidAC = null;
	ArrayList<NumSubTabVb> bslidAC = null;
	ArrayList<NumSubTabVb> baidAC = null;
	ArrayList<NumSubTabVb> insuranceRecoverAC = null;
	ArrayList<NumSubTabVb> lossActAC = null;
	ArrayList statusArrayC = null;
	ArrayList recordIArrayC = null;
	ArrayList arrListRecMode = null;
	int queryPopupLength = -1;
	LossEventDetailsVb lossEventDetailsVb = new LossEventDetailsVb();
	
	if(session.getAttribute("QueryPopupResult")!=null){
		String listResult =(String) session.getAttribute("QueryPopupResult");
		queryPopupLength = Integer.parseInt(listResult);
	}	
	if("Clear".equalsIgnoreCase(actionType)){
		lossEventDetailsVb = new LossEventDetailsVb();
	}
	if(httpses.getAttribute("pageLoadValues") != null){
		List list = (ArrayList)httpses.getAttribute("pageLoadValues");	
		if (list != null && list.size()>0){
			groupIdAC = (ArrayList) list.get(0);
			countryAC = (ArrayList) list.get(1);
			regionAC = (ArrayList) list.get(2);
			legalEntityAC = (ArrayList) list.get(3);
			lossTypeAC = (ArrayList) list.get(4);
			lossCatAC = (ArrayList) list.get(5);
			lossSubCatAC = (ArrayList) list.get(6);
			intBlidAC = (ArrayList) list.get(7);
			bslidAC = (ArrayList) list.get(8);
			baidAC = (ArrayList) list.get(9);
			insuranceRecoverAC = (ArrayList) list.get(10);
			lossActAC = (ArrayList) list.get(11);
			statusArrayC = (ArrayList) list.get(12);
			recordIArrayC = (ArrayList) list.get(13);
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
		lossEventDetailsVb = (LossEventDetailsVb)exceptionCode.getOtherInfo();
		actionType = exceptionCode.getActionType();
	}
	if(request.getAttribute("QueryResults") != null){
		List queryList = (ArrayList)request.getAttribute("QueryResults");
		actionType = (String)queryList.get(0);
		exceptionCode = (ExceptionCode)queryList.get(1);
		lossEventDetailsVb = (LossEventDetailsVb)exceptionCode.getOtherInfo();
		if(exceptionCode.getErrorCode()==16){
			strSeverity = "F";
			strResult = exceptionCode.getErrorMsg();
		}
	}
	if(httpses.getAttribute("subCatg") != null && actionType == "QueryResults"){
		lossSubCatAC = (ArrayList)httpses.getAttribute("subCatg");
		/* lossSubCatAC = (ArrayList) list.get(0); */
	}
	String popup  ="";
	%>
<script type="text/javascript" src="js/jquery.dataTables.js"></script>
<script>
var dbStatus = '<%=lossEventDetailsVb.getDbStatus()%>';
screenVerificationReqd = 'false';
actionType = '<%=actionType%>';
actionSeverity = 'S';
recordMaker = '<%=lossEventDetailsVb.getMaker()%>';
recordIndicator = 0;
/* pDelete = "N"; */
actionSeverity = '<%=strSeverity%>';
function fnUpdateRestrication(){
	/* if(updateRestriction == "Y"){
		if(stringHasValue(updateRestCountry)){
			document.frmLossEventDetails.txtCountry.value = updateRestCountry;
			document.frmLossEventDetails.txtCountry.disabled = true;
			$("#imgCountry").removeAttr('onclick');
			$("#imgCountry").css('cursor','default');
		}
		if(stringHasValue(updateRestLeBook)){
			document.frmLossEventDetails.txtLeBook.value = updateRestLeBook;
			document.frmLossEventDetails.txtLeBook.disabled = true;
			$("#imgLeBook").removeAttr('onclick');
			$("#imgLeBook").css('cursor','default');
		}
		if(stringHasValue(updateRestAccountOfficer)){
			document.frmLossEventDetails.txtAccountOfficer.value = updateRestAccountOfficer;
			document.frmLossEventDetails.txtAccountOfficer.disabled = true;
		}
		if(stringHasValue(updateRestOucAttribute)){
			document.frmLossEventDetails.txtVisionOuc.value = updateRestOucAttribute;
			document.frmLossEventDetails.txtVisionOuc.disabled = true;
			$("#imgtxtVisionOuc").removeAttr('onclick');
			$("#imgtxtVisionOuc").css('cursor','default');
		}
		
	} */
}
function disableKeyFields(disableValue){
	document.frmLossEventDetails.txtId.disabled = disableValue;
	document.frmLossEventDetails.lstRecordIndicator.disabled = disableValue;
	$('#lstRecordIndicator').trigger("liszt:updated");
}
function fnClear(){
	/* document.frmLossEventDetails.action="clearLossEventDetails.html";
	document.frmLossEventDetails.method="POST";
	document.frmLossEventDetails.submit();
	showProgressBar();
 */
	var queryString='';
	queryString = $("#frmLossEventDetails").serialize();

 if(ajx_req1){
	  	ajx_req1.abort();
 }
    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: "clearLossEventDetails.html",
	 	 type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	 	 data:queryString,
	 	 beforeSend: function (){
		     showProgressBar();
	 	 },complete: function (){
      		hideProgressBar();
		 },success: function(output) {
		 	 if(output!="" && output!="0"){
			 	 var el = document.createElement( 'div' );
	             el.innerHTML = output;
	             var out1 = $(el).find('#center').html();
	             var out2 = $(el).find('#footer').html();
	             var out3 = $(el).find('#getScript').html();
	   	      	 $('#getScript').html(out3);
	             document.getElementById('partfooter').style.display='block';
	   	      	 $('#center').html(out1);
	   	    	 testScript(); 
	   	      	 document.getElementById('north').style.display='block';
	   	      	 document.getElementById('partitle').style.display='block';
		      }
			} 
	  });


	
}
function fnCopy(){
	document.getElementById('idPreviousActionType').value = 'Copy';
	fnSetProfile('<%=lossEventDetailsVb.getRecordIndicator() == -1 ? 0 : lossEventDetailsVb.getRecordIndicator()%>','Copy','<%=lossEventDetailsVb.isVerificationRequired()%>','<%=lossEventDetailsVb.getMaker()%>',currentMaker, pAdd, pModify, pDelete, pInquiry, pVerification, actionSeverity);	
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
		var limit = document.frmLossEventDetails.elements.length;
		for (i=0;i<limit;i++) {
			document.frmLossEventDetails.elements[i].disabled = false;
		}
		/* document.frmLossEventDetails.action="queryLossEventDetails.html";
		document.frmLossEventDetails.method="POST";
		document.frmLossEventDetails.submit(); */

		var queryString='';
		queryString = $("#frmLossEventDetails").serialize();

	 if(ajx_req1){
		  	ajx_req1.abort();
	 }
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: "queryLossEventDetails.html",
		 	 type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		 	 data:queryString,
		 	 beforeSend: function (){
			     showProgressBar();
		 	 },complete: function (){
	      		hideProgressBar();
			 },success: function(output) {
			 	 if(output!="" && output!="0"){
				 	 var el = document.createElement( 'div' );
		             el.innerHTML = output;
		             var out1 = $(el).find('#center').html();
		             var out2 = $(el).find('#footer').html();
		             var out3 = $(el).find('#getScript').html();
		   	      	 $('#getScript').html(out3);
		             document.getElementById('partfooter').style.display='block';
		   	      	 $('#center').html(out1);
		   	    	 testScript(); 
		   	      	 document.getElementById('north').style.display='block';
		   	      	 document.getElementById('partitle').style.display='block';
			      }
				} 
		  });

			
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
		queryString = $("#frmLossEventDetails").serialize();
	    if(ajx_req1){
		  	ajx_req1.abort();
	   	}
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'queryPopupLossEventDetails.html?'+queryString,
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
function fnValidate(){
	if(document.getElementById('lstGroup').value == -1){
		showAlert("<message:message code='group' javaScriptEscape='true' />", "<message:message code='alertGroupId' javaScriptEscape='true' />", "error", 'lstGroup');
		return false;
	}
	if(document.getElementById('lstRegion').value == -1){
		showAlert("<message:message code='region' javaScriptEscape='true' />", "<message:message code='alertRegionId' javaScriptEscape='true' />", "error", 'lstRegion');
		return false;
	}
	if(document.getElementById('lstCountry').value == -1){
		showAlert("<message:message code='country' javaScriptEscape='true' />", "<message:message code='alertCountryId' javaScriptEscape='true' />", "error", 'lstCountry');
		return false;
	}
	if(document.getElementById('lstLegalEntity').value == -1){
		showAlert("<message:message code='legalEntity' javaScriptEscape='true' />", "<message:message code='alertLegalEntityId' javaScriptEscape='true' />", "error", 'lstLegalEntity');
		return false;
	}
	if(document.getElementById('lstLossType').value == -1){
		showAlert("<message:message code='lossType' javaScriptEscape='true' />", "<message:message code='alertLossType' javaScriptEscape='true' />", "error", 'lstLossType');
		return false;
	}
	if(document.getElementById('lstLossCatgId').value == -1){
		showAlert("<message:message code='lossCategory' javaScriptEscape='true' />", "<message:message code='alertLossCatgId' javaScriptEscape='true' />", "error", 'lstLossCatgId');
		return false;
	}
	if(document.getElementById('lstLossCatgSubId').value == -1){
		showAlert("<message:message code='lossSubCategory' javaScriptEscape='true' />", "<message:message code='alertLossSubcatgId' javaScriptEscape='true' />", "error", 'lstLossCatgSubId');
		return false;
	}
	if(document.getElementById('lstInterestBussinessLine').value == -1){
		showAlert("<message:message code='interestBussinessLine' javaScriptEscape='true' />", "<message:message code='alertIntbl' javaScriptEscape='true' />", "error", 'lstInterestBussinessLine');
		return false;
	}
	if(document.getElementById('lstBussinessLine').value == -1){
		showAlert("<message:message code='bussinessLine' javaScriptEscape='true' />", "<message:message code='alertbl' javaScriptEscape='true' />", "error", 'lstBussinessLine');
		return false;
	}
	if(document.getElementById('lstBussinessActivity').value == -1){
		showAlert("<message:message code='bussinessActivity' javaScriptEscape='true' />", "<message:message code='alertblActivity' javaScriptEscape='true' />", "error", 'lstBussinessActivity');
		return false;
	}
	if(document.getElementById('lstInsuranceRecoverId').value == -1){
		showAlert("<message:message code='insuranceCover' javaScriptEscape='true' />", "<message:message code='alertInsuranceRecoveries' javaScriptEscape='true' />", "error", 'lstInsuranceRecoverId');
		return false;
	}
	if(document.getElementById('lstLossActId').value == -1){
		showAlert("<message:message code='lossActivity' javaScriptEscape='true' />", "<message:message code='alertLossActivty' javaScriptEscape='true' />", "error", 'lstLossActId');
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
		/* document.frmLossEventDetails.action="addLossEventDetails.html"; */
		var queryString='';
		queryString = $("#frmLossEventDetails").serialize();

	 if(ajx_req1){
		  	ajx_req1.abort();
	 }
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: "addLossEventDetails.html",
		 	 type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		 	 data:queryString,
		 	 beforeSend: function (){
			     showProgressBar();
		 	 },complete: function (){
	      		hideProgressBar();
			 },success: function(output) {
			 	 if(output!="" && output!="0"){
				 	 var el = document.createElement( 'div' );
		             el.innerHTML = output;
		             var out1 = $(el).find('#center').html();
		             var out2 = $(el).find('#footer').html();
		             var out3 = $(el).find('#getScript').html();
		   	      	 $('#getScript').html(out3);
		             document.getElementById('partfooter').style.display='block';
		   	      	 $('#center').html(out1);
		   	    	 testScript(); 
		   	      	 document.getElementById('north').style.display='block';
		   	      	 document.getElementById('partitle').style.display='block';
			      }
				} 
		  });
	}
}
function fnTrimText(){
	if(stringHasValue(document.getElementById('txtRemarks').value)){
		var budgetQuery = document.getElementById('txtRemarks').value;
		budgetQuery = budgetQuery.trim();
		document.getElementById('txtRemarks').value = budgetQuery;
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
		/* document.frmLossEventDetails.action="modifyLossEventDetails.html"; */
		var queryString='';
		queryString = $("#frmLossEventDetails").serialize();

	 if(ajx_req1){
		  	ajx_req1.abort();
	 }
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: "modifyLossEventDetails.html",
		 	 type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		 	 data:queryString,
		 	 beforeSend: function (){
			     showProgressBar();
		 	 },complete: function (){
	      		hideProgressBar();
			 },success: function(output) {
			 	 if(output!="" && output!="0"){
				 	 var el = document.createElement( 'div' );
		             el.innerHTML = output;
		             var out1 = $(el).find('#center').html();
		             var out2 = $(el).find('#footer').html();
		             var out3 = $(el).find('#getScript').html();
		   	      	 $('#getScript').html(out3);
		             document.getElementById('partfooter').style.display='block';
		   	      	 $('#center').html(out1);
		   	    	 testScript(); 
		   	      	 document.getElementById('north').style.display='block';
		   	      	 document.getElementById('partitle').style.display='block';
			      }
				} 
		  });
	}
}
function fnDelete(){
	if(fnValidate()){
		/* document.frmLossEventDetails.action="deleteLossEventDetails.html"; */
		var queryString='';
		queryString = $("#frmLossEventDetails").serialize();

	 if(ajx_req1){
		  	ajx_req1.abort();
	 }
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: "deleteLossEventDetails.html",
		 	 type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		 	 data:queryString,
		 	 beforeSend: function (){
			     showProgressBar();
		 	 },complete: function (){
	      		hideProgressBar();
			 },success: function(output) {
			 	 if(output!="" && output!="0"){
				 	 var el = document.createElement( 'div' );
		             el.innerHTML = output;
		             var out1 = $(el).find('#center').html();
		             var out2 = $(el).find('#footer').html();
		             var out3 = $(el).find('#getScript').html();
		   	      	 $('#getScript').html(out3);
		             document.getElementById('partfooter').style.display='block';
		   	      	 $('#center').html(out1);
		   	    	 testScript(); 
		   	      	 document.getElementById('north').style.display='block';
		   	      	 document.getElementById('partitle').style.display='block';
			      }
				} 
		  });
	}
}
function fnSubmitForm(){
	disableKeyFields(false);
	document.frmLossEventDetails.method="POST";
	document.frmLossEventDetails.submit();
	showProgressBar();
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
	/* document.frmLossEventDetails.action="queryLossEventDetails.html";
	document.frmLossEventDetails.method="POST";
	document.frmLossEventDetails.submit();
	showProgressBar(); */

	var queryString='';
	queryString = $("#frmLossEventDetails").serialize();

 if(ajx_req1){
	  	ajx_req1.abort();
 }
    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: "queryLossEventDetails.html",
	 	 type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	 	 data:queryString,
	 	 beforeSend: function (){
		     showProgressBar();
	 	 },complete: function (){
      		hideProgressBar();
		 },success: function(output) {
		 	 if(output!="" && output!="0"){
			 	 var el = document.createElement( 'div' );
	             el.innerHTML = output;
	             var out1 = $(el).find('#center').html();
	             var out2 = $(el).find('#footer').html();
	             var out3 = $(el).find('#getScript').html();
	   	      	 $('#getScript').html(out3);
	             document.getElementById('partfooter').style.display='block';
	   	      	 $('#center').html(out1);
	   	    	 testScript(); 
	   	      	 document.getElementById('north').style.display='block';
	   	      	 document.getElementById('partitle').style.display='block';
		      }
			} 
	  });

	
}
function fnValidateCategory(){
	if(document.getElementById('lstLossCatgId').value == -1){
		showAlert("<message:message code='lossCategory' javaScriptEscape='true' />", "<message:message code='alertLossCatgId' javaScriptEscape='true' />", "error", 'lstLossCatgId');
		document.getElementById('lstLossCatgSubId').value = -1;
		$('#lstLossCatgSubId').trigger("liszt:updated");
		return false;
	}
	return true;	
}
function fnGetSubCategory(){
	 var queryString = '';
	var category = document.getElementById('lstLossCatgId').value;
	queryString=queryString+'lossCatgId='+category;
		  fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'getLossSubCategory.html?'+queryString,
	 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	 	  success: function(output) {
		 	 if(output!="" && output!="0"){
			 	 $('#lstLossCatgSubId').html(output);
			 	 $('#lstLossCatgSubId').trigger("liszt:updated");
		     }/* else{
		 		  $('#chkObj').html('<option value="NA">Not Applicable</option>');
		     } */
			}
	});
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
<form  action="post" name="frmLossEventDetails" id="frmLossEventDetails">
<input type="hidden" id="popup" name="popup"/>
<input type="hidden" id="idPreviousActionType" name="previousActionType"/>
<input type="hidden" id="txtId" name="id" value="<%=lossEventDetailsVb.getId()%>"/>

<input type="hidden" name="dateCreation" value="<%=lossEventDetailsVb.getDateCreation()%>"/>
<input type="hidden" name="dateLastModified" value="<%=lossEventDetailsVb.getDateLastModified()%>"/>
<input type="hidden" name="maker" value="<%=lossEventDetailsVb.getMaker()%>"/>
<input type="hidden" name="verifier" value="<%=lossEventDetailsVb.getVerifier()%>"/>

<table border="0"  id="tableID"  width="100%" cellpadding="0" cellspacing="1">
<tbody>
	<tr>
		<td nowrap><message:message code="recordIndicator" /></td>
		<td>
	       <select  name="recordIndicator" id="lstRecordIndicator" style="width:300px;" class='chosen-select'>
	       <option value="-1"><message:message code="select" /></option>
	       <% for (Ctr = 0; Ctr < recordIArrayC.size(); Ctr++){
				vObjNumTab = (NumSubTabVb) recordIArrayC.get(Ctr);
				if (lossEventDetailsVb.getRecordIndicator()== vObjNumTab.getNumSubTab()){%>
				<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
				<%}else{%>
				<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
				<%}}%>
				</select>
			
		</td>
		<td  nowrap><message:message code="status" /></td>
		<td >
				<select  name="status" id="lstStatus" style="width:300px;" class='chosen-select'>
				<option value="-1"><message:message code="select" /></option>
				<% for (Ctr = 0; Ctr < statusArrayC.size(); Ctr++){
					vObjNumTab = (NumSubTabVb) statusArrayC.get(Ctr);
					if (lossEventDetailsVb.getStatus()== vObjNumTab.getNumSubTab()){%>
						<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
					<%}else{%>
						<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
					<%}}%>
				</select>
		</td>
	</tr>
	<tr>
		<td id="tdID" nowrap><message:message code="group" /></td>
		<td id="tdID">
	       <select  name="groupId" id="lstGroup" style="width:300px;" class='chosen-select'>
	       <option value="-1"><message:message code="select" /></option>
	       <% for (Ctr = 0; Ctr < groupIdAC.size(); Ctr++){
				vObjNumTab = (NumSubTabVb) groupIdAC.get(Ctr);
				if (lossEventDetailsVb.getGroupId() == vObjNumTab.getNumSubTab()){%>
				<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
				<%}else{%>
				<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
				<%}}%>
				</select>
			
		</td>
		<td id="tdID" nowrap><message:message code="region" /></td>
		<td id="tdID">
				<select  name="regionId" id="lstRegion" style="width:300px;" class='chosen-select'>
				<option value="-1"><message:message code="select" /></option>
				<% for (Ctr = 0; Ctr < regionAC.size(); Ctr++){
					vObjNumTab = (NumSubTabVb) regionAC.get(Ctr);
					if (lossEventDetailsVb.getRegionId()== vObjNumTab.getNumSubTab()){%>
						<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
					<%}else{%>
						<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
					<%}}%>
				</select>
		</td>
	</tr>
	<tr>
		<td id="tdID" nowrap><message:message code="country" /></td>
		<td id="tdID">
				<select  name="countryId" id="lstCountry" style="width:300px;" class='chosen-select'>
				<option value="-1"><message:message code="select" /></option>
				<% for (Ctr = 0; Ctr < countryAC.size(); Ctr++){
					vObjNumTab = (NumSubTabVb) countryAC.get(Ctr);
					if (lossEventDetailsVb.getCountryId()== vObjNumTab.getNumSubTab()){%>
						<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
					<%}else{%>
						<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
					<%}}%>
				</select>
		</td>
		<td id="tdID" nowrap><message:message code="legalEntity" /></td>
		<td id="tdID">
				<select  name="legalEntityId" id="lstLegalEntity" style="width:300px;" class='chosen-select'>
				<option value="-1"><message:message code="select" /></option>
				<% for (Ctr = 0; Ctr < legalEntityAC.size(); Ctr++){
					vObjNumTab = (NumSubTabVb) legalEntityAC.get(Ctr);
					if (lossEventDetailsVb.getLegalEntityId()== vObjNumTab.getNumSubTab()){%>
						<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
					<%}else{%>
						<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
					<%}}%>
				</select>
		</td>
	</tr>
	<tr>
		<td id="tdID" nowrap><message:message code="lossType" /></td>
		<td id="tdID">
				<select  name="lossTypeId" id="lstLossType" style="width:300px;" class='chosen-select'>
				<option value="-1"><message:message code="select" /></option>
				<% for (Ctr = 0; Ctr < lossTypeAC.size(); Ctr++){
					vObjNumTab = (NumSubTabVb) lossTypeAC.get(Ctr);
					if (lossEventDetailsVb.getLossTypeId() == vObjNumTab.getNumSubTab()){%>
						<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
					<%}else{%>
						<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
					<%}}%>
				</select>
		</td>
		<td nowrap id="tdID"><message:message code="dateOfOccurence" /></td>
		 <td id="tdID">
			<input type="text" style="width: 293px;background-color: white" autocomplete="off" size="25" readonly="readonly" 
			maxlength="10" value="<%=lossEventDetailsVb.getDateOfOccurence()%>" id="txtDateOfOccurence" name="dateOfOccurence" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>
		<td nowrap id="tdID"><message:message code="dateOfDiscovery" /></td>
		 <td id="tdID">
			<input type="text" style="width: 293px;background-color: white" autocomplete="off" size="25" readonly="readonly" 
			maxlength="10" value="<%=lossEventDetailsVb.getDateOfDiscovery()!=null?lossEventDetailsVb.getDateOfDiscovery():""%>" id="txtDateOfDiscovery" name="dateOfDiscovery" class=" x-form-text x-form-field">
		</td>
		<td nowrap id="tdID"><message:message code="dateOfAccounting" /></td>
		 <td id="tdID">
			<input type="text" style="width: 293px;background-color: white" autocomplete="off" size="25" readonly="readonly" 
			maxlength="10" value="<%=lossEventDetailsVb.getDateOfAccounting()!=null?lossEventDetailsVb.getDateOfAccounting():""%>" id="txtDateOfAccounting" name="dateOfAccounting" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>
		<td nowrap id="tdID"><message:message code="dateOfContingentLiabiltity" /></td>
		 <td id="tdID">
			<input type="text" style="width: 293px;background-color: white" autocomplete="off" size="25" readonly="readonly" 
			maxlength="10" value="<%=lossEventDetailsVb.getDateOfContigentLiablity()!=null?lossEventDetailsVb.getDateOfContigentLiablity():""%>" id="txtDateOfContigentLiablity" name="DateOfContigentLiablity" class=" x-form-text x-form-field">
		</td>
		<td nowrap id="tdID"><message:message code="dateOfSettlement" /></td>
		 <td id="tdID">
			<input type="text" style="width: 293px;background-color: white" autocomplete="off" size="25" readonly="readonly" 
			maxlength="10" value="<%=lossEventDetailsVb.getDateOfContigentSettlement()!=null?lossEventDetailsVb.getDateOfContigentSettlement():""%>" id="txtDateOfContigentSettlement" name="dateOfContigentSettlement" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>
		<td nowrap id="tdID"><message:message code="dateOfFirstRiskTranPay" /></td>
		 <td id="tdID">
			<input type="text" style="width: 293px;background-color: white" autocomplete="off" size="25" readonly="readonly" 
			maxlength="10" value="<%=lossEventDetailsVb.getDateOfFirstRiskTranPay()!=null?lossEventDetailsVb.getDateOfFirstRiskTranPay():""%>" id="txtDateOfFirstRiskTranPay" name="dateOfFirstRiskTranPay" class=" x-form-text x-form-field">
		</td>
		<td nowrap id="tdID"><message:message code="dateOfLastRiskTranPay" /></td>
		 <td id="tdID">
			<input type="text" style="width: 293px;background-color: white" autocomplete="off" size="25" readonly="readonly" 
			maxlength="10" value="<%=lossEventDetailsVb.getDateOfLastRiskTranPay()!=null?lossEventDetailsVb.getDateOfLastRiskTranPay():""%>" id="txtDateOfLastRiskTranPay" name="dateOfLastRiskTranPay" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>	
		<td id="tdID" nowrap><message:message code="lossCategory" /></td>
		<td id="tdID">
				<select onchange="fnGetSubCategory();" name="lossCatgId" id="lstLossCatgId" style="width:300px;" class='chosen-select'>
				<option value="-1"><message:message code="select" /></option>
				<% for (Ctr = 0; Ctr < lossCatAC.size(); Ctr++){
					vObjNumTab = (NumSubTabVb) lossCatAC.get(Ctr);
					if (lossEventDetailsVb.getLossCatgId() == vObjNumTab.getNumSubTab()){%>
						<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
					<%}else{%>
						<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
					<%}}%>
				</select>
		</td>
		<td id="tdID" nowrap><message:message code="lossSubCategory" /></td>
		<td id="tdID">
				<select onchange="fnValidateCategory();"  name="lossCatgSubId" id="lstLossCatgSubId" style="width:300px;" class='chosen-select'>
				<option value="-1"><message:message code="select" /></option>
				<%/* if(!actionType.equalsIgnoreCase("Clear")){ */
					for (Ctr = 0; Ctr < lossSubCatAC.size(); Ctr++){
					vObjNumTab = (NumSubTabVb) lossSubCatAC.get(Ctr);
					if (lossEventDetailsVb.getLossCatgSubId() == vObjNumTab.getNumSubTab()){%>
						<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
					<%}else{%>
						<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
				<%}}/* } */%>
				</select>
		</td>
	</tr>
	<tr>	
		<td id="tdID" nowrap><message:message code="interestBussinessLine" /></td>
		<td id="tdID">
				<select  name="intBlid" id="lstInterestBussinessLine" style="width:300px;" class='chosen-select'>
				<option value="-1"><message:message code="select" /></option>
				<% for (Ctr = 0; Ctr < intBlidAC.size(); Ctr++){
					vObjNumTab = (NumSubTabVb) intBlidAC.get(Ctr);
					if (lossEventDetailsVb.getIntBlid() == vObjNumTab.getNumSubTab()){%>
						<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
					<%}else{%>
						<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
					<%}}%>
				</select>
		</td>
		<td id="tdID" nowrap><message:message code="businessSubLine" /></td>
		<td id="tdID">
				<select  name="bslid" id="lstBussinessLine" style="width:300px;" class='chosen-select'>
				<option value="-1"><message:message code="select" /></option>
				<% for (Ctr = 0; Ctr < intBlidAC.size(); Ctr++){
					vObjNumTab = (NumSubTabVb) intBlidAC.get(Ctr);
					if (lossEventDetailsVb.getBslid() == vObjNumTab.getNumSubTab()){%>
						<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
					<%}else{%>
						<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
					<%}}%>
				</select>
		</td>
	</tr>
	<tr>	
		<td id="tdID" nowrap><message:message code="bussinessActivity" /></td>
		<td id="tdID">
				<select  name="baid" id="lstBussinessActivity" style="width:300px;" class='chosen-select'>
				<option value="-1"><message:message code="select" /></option>
				<% for (Ctr = 0; Ctr < baidAC.size(); Ctr++){
					vObjNumTab = (NumSubTabVb) baidAC.get(Ctr);
					if (lossEventDetailsVb.getBaid() == vObjNumTab.getNumSubTab()){%>
						<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
					<%}else{%>
						<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
					<%}}%>
				</select>
		</td>
		<td nowrap id="tdID"><message:message code="lossActivity" /></td>
		 <td id="tdID">
				<select  name="lossActId" id="lstLossActId" style="width:300px;" class='chosen-select'>
				<option value="-1"><message:message code="select" /></option>
				<% for (Ctr = 0; Ctr < lossActAC.size(); Ctr++){
					vObjNumTab = (NumSubTabVb) lossActAC.get(Ctr);
					if (lossEventDetailsVb.getLossActId() == vObjNumTab.getNumSubTab()){%>
						<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
					<%}else{%>
						<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
					<%}}%>
				</select>
		</td>
	</tr>
	<tr>
		<td nowrap id="tdID"><message:message code="grossSale" /></td>
		 <td id="tdID">
			<input type="text" style="width: 293px;text-align: right;" autocomplete="off" size="25" 
			onkeypress="return blockNonNumbers(this, event, true, true);" onblur="extractNumber(this,18,6,true);fnAddComma(this, 6);"
			onfocus="replaceingComma(event);"
			onKeyUp="extractNumber(this,18,6,true);blockNonNumbers(this, event, true, false);"
			maxlength="25" value="<%=lossEventDetailsVb.getGrossSale()!=null?lossEventDetailsVb.getGrossSale():""%>" id="txtGrossSale" name="grossSale" class=" x-form-text x-form-field">
		</td>
		<td nowrap id="tdID"><message:message code="unrealizedLoss" /></td>
		 <td id="tdID">
			<input type="text" style="width: 293px;text-align: right;" autocomplete="off" size="25" 
			onkeypress="return blockNonNumbers(this, event, true, true);" onblur="extractNumber(this,18,6,true);fnAddComma(this, 6);"
			onfocus="replaceingComma(event);"
			onKeyUp="extractNumber(this,18,6,true);blockNonNumbers(this, event, true, false);"
			maxlength="25" value="<%=lossEventDetailsVb.getUnrealizedLoss()!=null?lossEventDetailsVb.getUnrealizedLoss():""%>" id="txtUnrealizedLoss" name="unrealizedLoss" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>
		<td nowrap id="tdID"><message:message code="directRecoveries" /></td>
		 <td id="tdID">
			<input type="text" style="width: 293px;text-align: right;" autocomplete="off" size="25" 
			onkeypress="return blockNonNumbers(this, event, true, true);" onblur="extractNumber(this,18,6,true);fnAddComma(this, 6);"
			onfocus="replaceingComma(event);"
			onKeyUp="extractNumber(this,18,6,true);blockNonNumbers(this, event, true, false);"
			maxlength="25" value="<%=lossEventDetailsVb.getDirectRecoveries()!=null?lossEventDetailsVb.getDirectRecoveries():""%>" id="txtDirectRecoveries" name="directRecoveries" class=" x-form-text x-form-field">
		</td>
		<td nowrap id="tdID"><message:message code="insuranceCover" /></td>
		 <td id="tdID">
				<select  name="insuranceRecoverId" id="lstInsuranceRecoverId" style="width:300px;" class='chosen-select'>
				<option value="-1"><message:message code="select" /></option>
				<% for (Ctr = 0; Ctr < insuranceRecoverAC.size(); Ctr++){
					vObjNumTab = (NumSubTabVb) insuranceRecoverAC.get(Ctr);
					if (lossEventDetailsVb.getInsuranceRecoverId() == vObjNumTab.getNumSubTab()){%>
						<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
					<%}else{%>
						<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
					<%}}%>
				</select>
		</td>
	</tr>
	<tr>
		<td nowrap id="tdID"><message:message code="insuranceRecoveries" /></td>
		 <td id="tdID">
			<input type="text" style="width: 293px;text-align: right;" autocomplete="off" size="25" 
			onkeypress="return blockNonNumbers(this, event, true, true);" onblur="extractNumber(this,18,6,true);fnAddComma(this, 6);"
			onfocus="replaceingComma(event);"
			onKeyUp="extractNumber(this,18,6,true);blockNonNumbers(this, event, true, false);"
			maxlength="25" value="<%=lossEventDetailsVb.getInsuranceRecoveries()!=null?lossEventDetailsVb.getInsuranceRecoveries():""%>" id="txtInsuranceRecoveries" name="insuranceRecoveries" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>
		<td nowrap id="tdID"><message:message code="remarks" /></td>
		 <td id="tdID" colspan="2">
			<textarea name="remarks"  maxlength="500" onblur="fnTrimText()" class="txt" style="background-color: white;border: 1px solid #29abe1;font-color= black;overflow: auto;border-width: 1px;" id="txtRemarks" cols="53" rows="6"><%=lossEventDetailsVb.getRemarks().trim()%></textarea>
		</td>
		
	</tr>
</table>
</form>
</div>
<%if (actionType.equals("Clear") != true && (strSeverity == "S" || strSeverity == "")) {%>
 		<div width="100%" id="divMakerVerifier1">
		<div id="divMakerVerifierInner">
				<table border="0"  cellpadding="0" cellspacing="0"  id="makerTable1" width="98%">
					<tr style="background-color: #C9D8EB;">
						<td nowrap width="43.3%" style="padding-left:10px;padding-top:3px;padding-bottom:3px;">
							<b><message:message code="maker"/>&nbsp;&nbsp;&nbsp;:&nbsp;&nbsp;</b>
							<% if (lossEventDetailsVb.getMaker() != 0){%> <%=lossEventDetailsVb.getMaker()%> 
							<input type="hidden" name="htxtmainverifier" value="<%=lossEventDetailsVb.getMaker()%>"/><%}%>					
						</td>
						<td nowrap width="33.3%" style="padding-top:3px;padding-bottom:3px;">
							<b><message:message code="name"/>&nbsp;:&nbsp;&nbsp;</b>
							<% if (lossEventDetailsVb.getMaker() != 0){%> <%=lossEventDetailsVb.getMakerName()%> <%}%>
							<input type="hidden" name="makerName" value="<%=lossEventDetailsVb.getMakerName()%>"/>
						</td>
						<td nowrap style="float: right;padding-top:3px;padding-bottom:3px; padding-right: 10px;">
							<div style="width:190px;text-align: left;">
								<b><message:message code="dateCreated"/>&nbsp;&nbsp;:&nbsp;&nbsp;</b>
								<%=lossEventDetailsVb.getDateCreation()%>
								<input type="hidden" name="dateCreation" value="<%=lossEventDetailsVb.getDateCreation()%>"/>
							</div>
						</td>
					</tr>
			</table>
			<table border="0"  cellpadding="0" cellspacing="0"  id="makerTable1" width="98%">
					<tr style="background-color: #C9D8EB;">
					<td nowrap width="43.3%" style="padding-left:10px;padding-top:3px;padding-bottom:3px;">
						<b><message:message code="verifier" />&nbsp;:&nbsp;&nbsp;</b>
						<%if (lossEventDetailsVb.getVerifier() != 0){%> <%=lossEventDetailsVb.getVerifier()%> 
						<input type="hidden" name="htxtmainverifier" value="<%=lossEventDetailsVb.getVerifier()%>"/><%}%>					
					</td>
					<td nowrap width="33.3%" style="padding-top:3px;padding-bottom:3px;">
						<b><message:message code="name" />&nbsp;:&nbsp;&nbsp;</b>
						<% if (lossEventDetailsVb.getVerifier() != 0){%> <%=lossEventDetailsVb.getVerifierName()%> <%}%>
						<input type="hidden" name="verifierName" value="<%=lossEventDetailsVb.getVerifierName()%>"/>
					</td>
					<td nowrap style="float: right;padding-top:3px;padding-bottom:3px; padding-right: 10px;">
						<div style="width:190px;text-align: left;">
							<b><message:message code="dateModified" />&nbsp;:&nbsp;&nbsp;</b>
							<%=lossEventDetailsVb.getDateLastModified()%>
							<input type="hidden" name="dateLastModified" value="<%=lossEventDetailsVb.getDateLastModified()%>"/>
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
			actionType = '<%=ValidationUtil.isValid(lossEventDetailsVb.getPreviousActionType())? lossEventDetailsVb.getPreviousActionType() : actionType%>';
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
				var limit = document.frmLossEventDetails.elements.length;
				for (i=0;i<limit;i++) {
					document.frmLossEventDetails.elements[i].disabled = true;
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
		$('#txtDateOfDiscovery').datepick();
		$('#txtDateOfOccurence').datepick();
		$('#txtDateOfContigentLiablity').datepick();
		$('#txtDateOfContigentSettlement').datepick();
		$('#txtDateOfFirstRiskTranPay').datepick();
		$('#txtDateOfLastRiskTranPay').datepick();
		$('#txtDateOfAccounting').datepick();
    });
	document.getElementById('idPreviousActionType').value = actionType;
</script>
<div id="lightcontentreview" class="white_overlaycontentreview">
		<div class="wowwindow-controlbar">
			<div onclick="lightclosereview();" title="<message:message code="clickToClose"/>" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
			<span class="wowwindow-title"><message:message code="review" /></span>
		</div>
		<div class="slidingDivreview" style="display: block;background-color:#000;height:500px;width:560px;">
		</div>
	</div>
	<div id="fadecontentreview" class="black_overlaycontentreview"></div>
	
	
<div id="lightcontent" class="white_overlaycontent">
	<div class="wowwindow-controlbar">
		<div onclick="lightclose();" title="<message:message code="clickToClose"/>" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
		<div id="show_hide"  title="<message:message code="clickToMinimize"/>"  style="margin-top:5px;cursor:pointer;" class="x-tool x-tool-toggle "></div>
		<span class="wowwindow-title">Loss Event Details Query</span>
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