<%@page import="com.vision.util.ValidationUtil"%>
<%@include file="taglib_includes.jsp" %>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@page import="com.vision.wb.CustomerEnrichMappingsWb"%>
<%@page import="com.vision.wb.VisionVariablesWb"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.vb.CustomerEnrichMappingsVb"%>
<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@include file="MagnifierFunction.jsp"%>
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
	CustomerEnrichMappingsVb customerEnrichMappingsVb = null;
	NumSubTabVb vObjNumTab   = null;
	AlphaSubTabVb vObjAlphaTab = null;
	ArrayList statusArrayC = null;
	ArrayList recordIArrayC = null;
	ArrayList sourceIdArrayC = null;
	ArrayList visionSbuArrayC = null;
	ArrayList recordTypeArrayC = null;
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
			recordTypeArrayC = (ArrayList) list.get(2);
			sourceIdArrayC = (ArrayList) list.get(3);
			visionSbuArrayC  = (ArrayList) list.get(4);
		}		
	}
	if("Clear".equalsIgnoreCase(actionType)){
		customerEnrichMappingsVb = new CustomerEnrichMappingsVb();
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
		customerEnrichMappingsVb = (CustomerEnrichMappingsVb)exceptionCode.getOtherInfo();
		actionType = exceptionCode.getActionType();
	}
	if(request.getAttribute("QueryResults") != null){
		List queryList = (ArrayList)request.getAttribute("QueryResults");
		actionType = (String)queryList.get(0);
		exceptionCode = (ExceptionCode)queryList.get(1);
		customerEnrichMappingsVb = (CustomerEnrichMappingsVb)exceptionCode.getOtherInfo();
		if(exceptionCode.getErrorCode()==16){
			strSeverity = "F";
			strResult = exceptionCode.getErrorMsg();
		}
	}
	String popup  ="";
	%>
<script type="text/javascript" src="js/jquery.dataTables.js"></script>
<script>
var dbStatus = '<%=customerEnrichMappingsVb.getDbStatus()%>';
screenVerificationReqd = '<%=customerEnrichMappingsVb.isVerificationRequired()%>';
actionType = '<%=actionType%>';
actionSeverity = 'S';
recordMaker = '<%=customerEnrichMappingsVb.getMaker()%>';
recordIndicator = '<%=customerEnrichMappingsVb.getRecordIndicator()%>';
actionSeverity = '<%=strSeverity%>';

function fnUpdateRestrication(){
	if(updateRestriction == "Y"){
		if(stringHasValue(updateRestCountry)){
			document.frmCustomerEnrichMappings.txtCountry.value = updateRestCountry;
			document.frmCustomerEnrichMappings.txtCountry.disabled = true;
			document.getElementById("imgCountry").style.cursor="";
		}
		if(stringHasValue(updateRestLeBook)){
			document.frmCustomerEnrichMappings.txtLeBook.value = updateRestLeBook;
			document.frmCustomerEnrichMappings.txtLeBook.disabled = true;
			document.getElementById("imgLeBook").style.cursor="";
		}
		if(stringHasValue(updateRestOucAttribute)){
			document.frmCustomerEnrichMappings.txtVisionOuc.value = updateRestOucAttribute;
			document.frmCustomerEnrichMappings.txtVisionOuc.disabled = true;
			document.getElementById("imgtxtVisionOuc").style.cursor="";
		}
		if(stringHasValue(updateRestVisionSbu)){
			document.frmCustomerEnrichMappings.lstVisionSbu.value  = updateRestVisionSbu;
			document.frmCustomerEnrichMappings.lstVisionSbu.disabled = true;
		}		
	}
}
function disableKeyFields(disableValue){
	document.frmCustomerEnrichMappings.txtCountry.disabled = disableValue;
	document.frmCustomerEnrichMappings.txtLeBook.disabled = disableValue;	
	document.frmCustomerEnrichMappings.txtDealType.disabled = disableValue;
	document.frmCustomerEnrichMappings.lstSourceId.disabled = disableValue;
	document.frmCustomerEnrichMappings.txtDealSubType.disabled = disableValue;
	document.frmCustomerEnrichMappings.txtBsGl.disabled = disableValue;
	document.frmCustomerEnrichMappings.txtPlGl.disabled = disableValue;
	document.frmCustomerEnrichMappings.txtGlEnrichId.disabled = disableValue;
	if(disableValue == true){
		$("#imgCountry").removeAttr('onclick');
		$("#imgCountry").css('cursor','default');
		$("#imgLeBook").removeAttr('onclick');
		$("#imgLeBook").css('cursor','default');
		$("#imgbsGl").removeAttr('onclick');
		$("#imgbsGl").css('cursor','default');
		$("#imgplGL").removeAttr('onclick');
		$("#imgplGL").css('cursor','default');
		$("#imgglEnrichId").removeAttr('onclick');
		$("#imgglEnrichId").css('cursor','default');
	}
	if(disableValue == false){
		$("#imgCountry").css('cursor','pointer');
		$("#imgCountry").attr( "onclick", "fnCountryLeBook('txtCountry', 'txtLeBook', '', '<message:message code='countryLEBook' />')");
		$("#imgLeBook").css('cursor','pointer');
		$("#imgLeBook").attr( "onclick", "fnCountryLeBook('txtCountry', 'txtLeBook', '', '<message:message code='countryLEBook' />')");
		$("#imgbsGl").css('cursor','pointer');  
		$("#imgbsGl").attr( "onclick", "fnGlCodes('txtBsGl', 'txtBsGlDesc', 'txtCountry', 'txtLeBook','<message:message code='bsGl'/>')");
		$("#imgplGL").css('cursor','pointer'); 
		$("#imgplGL").attr( "onclick", "fnGlCodes('txtPlGl', 'txtPlGlDesc', 'txtCountry', 'txtLeBook','<message:message code='plGL'/>')");
		$("#imgglEnrichId").css('cursor','pointer');
		$("#imgglEnrichId").attr( "onclick", "fnGlCodes('txtGlEnrichId','txtGLEnrichIdDesc','<message:message code='glEnrichId'/>')");
	}
	document.frmCustomerEnrichMappings.lstRecordIndicator.disabled = disableValue;
	$('#lstRecordIndicator').trigger("liszt:updated");
	$('#lstSourceId').trigger("liszt:updated");
}
function fnClear(){
   $("#txtCsrfPreventionSalt").prop("disabled",false);
	fnSubmitForm("clearCustomerEnrichMappings.html","frmCustomerEnrichMappings");
}
function fnCopy(){
	document.getElementById('idPreviousActionType').value = 'Copy';
	if(document.getElementById("divMakerVerifier1")){
		document.getElementById("divMakerVerifier1").style.display='none';
	}
	fnSetProfile('<%=customerEnrichMappingsVb.getRecordIndicator() == -1 ? 0 : customerEnrichMappingsVb.getRecordIndicator()%>','Copy','<%=customerEnrichMappingsVb.isVerificationRequired()%>','<%=customerEnrichMappingsVb.getMaker()%>',currentMaker, pAdd, pModify, pDelete, pInquiry, pVerification, actionSeverity);	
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
		fnSubmitForm("queryCustomerEnrichMappings.html","frmCustomerEnrichMappings");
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
		queryString = $("#frmCustomerEnrichMappings").serialize();
	    if(ajx_req1){
		  	ajx_req1.abort();
	   	}
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'queryPopupCustomerEnrichMappings.html?'+queryString,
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
	var country = '';
	var leBook = '';	
	var sourceId = '';
	var dealType = '';
	var dealSubType = '';
	var bsGl  = '';
	var plGl = '';
	var glEnrichId = '';
	
	if(document.getElementById('lstSourceId')){
		sourceId =document.getElementById('lstSourceId').value;
	}
	if(document.getElementById('txtDealType')){
		dealType=document.getElementById('txtDealType').value;
	}
	if(document.getElementById('txtDealSubType')){
		dealSubType=document.getElementById('txtDealSubType').value;
	}
	if(document.getElementById('txtBsGl')){
		 bsGl=document.getElementById('txtBsGl').value;
	}
	if(document.getElementById('txtPlGl')){
		plGl=document.getElementById('txtPlGl').value;
	}
	if(document.getElementById('txtGlEnrichId')){
		glEnrichId=document.getElementById('txtGlEnrichId').value;
	}
	if(document.getElementById('txtCountry')){
		country=document.getElementById('txtCountry').value;
	}
	if(document.getElementById('txtLeBook')){
		leBook=document.getElementById('txtLeBook').value;
	}	
	var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
	var queryString='';
	queryString=queryString+'&sourceId='+sourceId;
	queryString=queryString+'&dealType='+dealType;
	queryString=queryString+'&dealSubType='+dealSubType;
	queryString=queryString+'&bsGl='+bsGl;
	queryString=queryString+'&plGl='+plGl;
	queryString=queryString+'&glEnrichId='+glEnrichId;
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
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'reviewCustomerEnrichMappings.html?'+queryString,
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
	
	if(!stringHasValue(document.getElementById('txtCountry').value)){
		$.msgBox({
			title:"<message:message code='country' javaScriptEscape='true' />",
		    content:"<message:message code='alertCountry' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() {document.getElementById('txtCountry').focus(); }
		});
		return false;
	}
	if(!stringHasValue(document.getElementById('txtLeBook').value)){
		$.msgBox({
			title:"<message:message code='leBook' javaScriptEscape='true' />",
		    content:"<message:message code='alertCountry' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('txtLeBook').focus(); }
		});
		return false;
	}
	if(document.getElementById('lstSourceId').value =='-1'){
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
	if(!stringHasValue(document.getElementById('txtContractId').value)){
		$.msgBox({
			title:"<message:message code='ContractId' javaScriptEscape='true' />",
		    content:"<message:message code='alertContractId' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('txtContractId').focus(); }
		});
		return false;
	}
	
	if (!stringHasValue(document.getElementById('txtDealType').value)){
		$.msgBox({
		    title:"<message:message code='DealType' javaScriptEscape='true' />",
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
	if(!stringHasValue(document.getElementById('txtBsGl').value)){
		$.msgBox({
			title:"<message:message code='BsGl' javaScriptEscape='true' />",
		    content:"<message:message code='alertBsGl' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('txtBsGl').focus(); }
		});
		return false;
	}
	if(!stringHasValue(document.getElementById('txtPlGl').value)){
		$.msgBox({
			title:"<message:message code='PlGl' javaScriptEscape='true' />",
		    content:"<message:message code='alertPlGl' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('txtPlGl').focus(); }
		});
		return false;
	}
	if(!stringHasValue(document.getElementById('txtGlEnrichId').value)){
		$.msgBox({
			title:"<message:message code='GlEnrichId' javaScriptEscape='true' />",
		    content:"<message:message code='alertGlEnrichId' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('txtGlEnrichId').focus(); }
		});
		return false;
	}
	if(!stringHasValue(document.getElementById('txtPoolCode').value )){
		$.msgBox({
		    title:"<message:message code='poolCodes' javaScriptEscape='true' />",
		    content:"<message:message code='alertPoolCodes' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('txtPoolCode').focus(); }
		});
		return false;
	}
	if(!stringHasValue(document.getElementById('txtCustomerId').value)){
		$.msgBox({
			title:"<message:message code='CustomerId' javaScriptEscape='true' />",
		    content:"<message:message code='alertCustomerId' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('txtCustomerId').focus(); }
		});
		return false;
	}
	if(!stringHasValue(document.getElementById('txtVisionOuc').value)){
		$.msgBox({
			title:"<message:message code='visionOuc' javaScriptEscape='true' />",
		    content:"<message:message code='alertvisionOuc' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('txtVisionOuc').focus(); }
		});
		return false;
	}
	if(document.getElementById('lstvisionSbu').value =='-1'){
		$.msgBox({
			title:"<message:message code='visionSBU' javaScriptEscape='true' />",
		    content:"<message:message code='alertvisionSbu' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { 
		    $('#lstvisionSbu').chosen().trigger("liszt:activate");
		    document.getElementById('lstvisionSbu').focus(); }
		});
		return false;
	}
	if(document.getElementById('lstRecordType').value =='-1'){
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
	if(!stringHasValue(document.getElementById('txtAccountOfficer').value)){
		$.msgBox({
			title:"<message:message code='accountOfficer' javaScriptEscape='true' />",
		    content:"<message:message code='alertAccountOfficers' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('txtAccountOfficer').focus(); }
		});
		return false;
	}
	if(document.getElementById('lstcidRemapStatus').value =='-1'){
		document.getElementById('lstcidRemapStatus').value = '0';
		$('#lstcidRemapStatus').trigger("liszt:updated");
	}
	return true;
}
function fnAdd(){
	if(fnValidate()){
		if(document.getElementById('lstcidRemapStatus').value != 0){
			$.msgBox({
			    title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertAdditionofonlyactiverecordisallowed' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstcidRemapStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstcidRemapStatus').focus(); }
			});
			return;
		}
		fnSubmitForm("addCustomerEnrichMappings.html","frmCustomerEnrichMappings");
	}
}
function fnModify(){
	if(fnValidate()){
		if(dbStatus == 9 && document.getElementById('lstcidRemapStatus').value == 9){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertCannotmodifyadeletedrecord' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstcidRemapStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstcidRemapStatus').focus(); }
			});			
			return false;
		}
		if(document.getElementById('lstRecordIndicator').value == 3){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertDeletePendingrecordscannotbemodified' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstcidRemapStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstcidRemapStatus').focus(); }
			});
			return false;
		}
		if(document.getElementById('lstcidRemapStatus').value == 9){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertDeleteStatuscannotbesetthroughModifyoption' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstcidRemapStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstcidRemapStatus').focus(); }
			});
			return false;
		}
		if ((!(dbStatus == 0)) && (!(document.getElementById('lstcidRemapStatus').value == 0))){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertModifyallowedonlyforActiveRecord' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstcidRemapStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstcidRemapStatus').focus(); }
			});
			return false;
		}
		if(document.getElementById('lstRecordIndicator').selectedItem && document.getElementById('lstRecordIndicator').value == 2 
				&& document.getElementById('lstcidRemapStatus').selectedItem && (document.getElementById('lstcidRemapStatus').value == 1 
						|| document.getElementById('lstcidRemapStatus').value == 9 || document.getElementById('lstcidRemapStatus').value == 2)){
			document.getElementById('lstcidRemapStatus').focus();
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertOnlyactiverecordisallowedforAddPending' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstcidRemapStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstcidRemapStatus').focus(); }
			});
			return false;
		}
		if(document.getElementById('lstRecordIndicator').value == 2 && document.getElementById('lstcidRemapStatus').value !=0){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertOnlyactiverecordisallowedforAddPending' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstcidRemapStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstcidRemapStatus').focus(); }
			});
			return false;
		}  
		if(document.getElementById('lstRecordIndicator').selectedItem && document.getElementById('lstRecordIndicator').value == -1 
				&& document.getElementById('lstcidRemapStatus').value != 0){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertAdditionofonlyactiverecordisallowed' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstcidRemapStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstcidRemapStatus').focus(); }
			});
			return false;
		}
		fnSubmitForm("modifyCustomerEnrichMappings.html","frmCustomerEnrichMappings");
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
		fnSubmitForm("deleteCustomerEnrichMappings.html","frmCustomerEnrichMappings");
	}
}
function fnApprove(){
	if(fnValidate()){
		fnSubmitForm("approveCustomerEnrichMappings.html","frmCustomerEnrichMappings");
	}
}
function fnReject(){
	if(fnValidate()){
		fnSubmitForm("rejectCustomerEnrichMappings.html","frmCustomerEnrichMappings");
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
	fnSubmitForm("queryCustomerEnrichMappings.html","frmCustomerEnrichMappings");
}
function fnClearBsGl(){
	if(!stringHasValue(document.getElementById('txtBsGl').value)){
		document.getElementById('txtBsGlDesc').value = "";	
	}
}
function fnClearPsGl(){
	if(!stringHasValue(document.getElementById('txtPlGl').value)){
		document.getElementById('txtPlGlDesc').value = "";	
	}
}
function fnClearGlEnrichId(){
	if(!stringHasValue(document.getElementById('txtGlEnrichId').value)){
		document.getElementById('txtGLEnrichIdDesc').value = "";	
	}
}
function fnClearPoolCode(){
	if(!stringHasValue(document.getElementById('txtPoolCode').value)){
		document.getElementById('txtPoolCodeDesc').value = "";	
	}
}
function fnClearVisionOuc(){
	if(!stringHasValue(document.getElementById('txtVisionOuc').value)){
		document.getElementById('txtVisionOucDesc').value = "";	
	}
}
function fnClearCustomerId(){
	if(!stringHasValue(document.getElementById('txtCustomerId').value)){
		document.getElementById('txtCustomerName').value = "";	
	}
}
function fnClearAccountOfficer(){
	if(!stringHasValue(document.getElementById('txtAccountOfficer').value)){
		document.getElementById('txtAccountOfficerName').value = "";	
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
<form  action="post" name="frmCustomerEnrichMappings" id="frmCustomerEnrichMappings">
<input type="hidden" id="popup" name="popup"/>
<input type="hidden" id="idPreviousActionType" name="previousActionType"/>
<input type="hidden" name="dateCreation" value="<%=customerEnrichMappingsVb.getDateCreation()%>"/>
<input type="hidden" name="dateLastModified" value="<%=customerEnrichMappingsVb.getDateLastModified()%>"/>
<input type="hidden" name="maker" value="<%=customerEnrichMappingsVb.getMaker()%>"/>
<input type="hidden" name="verifier" value="<%=customerEnrichMappingsVb.getVerifier()%>"/>
<input type="hidden" name="csrfPreventionSalt" id="txtCsrfPreventionSalt" value="<c:out value='${csrfPreventionSalt}'/>"/>

<table border="0"  id="tableID"  width="100%" cellpadding="0" cellspacing="1">
<tbody>
	<tr>
		<td nowrap><message:message code="recordIndicator" /></td>
		<td >
	       <select  name="recordIndicator" id="lstRecordIndicator" style="width:189px;" class='chosen-select'>
	       <option  value="-1"><message:message code="select"/></option>
	       <% for (Ctr = 0; Ctr < recordIArrayC.size(); Ctr++){
				vObjNumTab = (NumSubTabVb) recordIArrayC.get(Ctr);
				if (customerEnrichMappingsVb.getRecordIndicator()== vObjNumTab.getNumSubTab()){%>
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
				<select  name="customerEmStatus" id="lstcidRemapStatus" style="width:189px;" class='chosen-select'>
				<option  value="-1"><message:message code="select"/></option>
				<% for (Ctr = 0; Ctr < statusArrayC.size(); Ctr++){
					vObjNumTab = (NumSubTabVb) statusArrayC.get(Ctr);
					if (customerEnrichMappingsVb.getCustomerEmStatus()== vObjNumTab.getNumSubTab()){%>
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
			<input type="text" style="width: 180px;text-transform: uppercase" autocomplete="off" size="25" 
		    onblur="fnEnterOnlyAlpha(event, this);" onkeyup="return fnEnterOnlyAlpha(event,this);" onkeypress="return fnEnterOnlyAlpha(event,this);"
			maxlength="2" value="<%=customerEnrichMappingsVb.getCountry()%>" 
			id="txtCountry" name="country" class=" x-form-text x-form-field"/>
			<img src="resources/themes/images/nav_screen_23.png" id="imgCountry" class="magimg" onclick="fnCountryLeBook('txtCountry', 'txtLeBook', '', '<message:message code='countryLEBook' />')"/>

		</td>
		<td nowrap id="tdID"><message:message code="leBook" />&nbsp;<span style="color:red;">*</span></td>
		 <td id="tdID">
			<input type="text" style="width:375px;text-transform: uppercase" autocomplete="off" size="25" 
			onkeypress="return blockNonNumbers(this, event, false, false);" onKeyUp="blockNonNumbers(this, event, false, false);" 
			maxlength="2" value="<%=customerEnrichMappingsVb.getLeBook()%>" id="txtLeBook" name="leBook" class=" x-form-text x-form-field"/>
			<img src="resources/themes/images/nav_screen_23.png" id="imgLeBook" class="magimg" onclick="fnCountryLeBook('txtCountry', 'txtLeBook', '', '<message:message code='countryLEBook' />')"/>
		</td>
	</tr>
	<tr>
		<td nowrap id="tdID"><message:message code="sourceId" />&nbsp;<span style="color:red;">*</span></td>
		<td id="tdID">
				<select  name="sourceId" id="lstSourceId" style="width:189px;" class='chosen-select'>
				<option value="-1"><message:message code="select"/></option>
				<% for (Ctr = 0; Ctr < sourceIdArrayC.size(); Ctr++){
					vObjNumTab = (NumSubTabVb) sourceIdArrayC.get(Ctr);
					if (Integer.parseInt(customerEnrichMappingsVb.getSourceId())== vObjNumTab.getNumSubTab()){%>
						<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" > <%=vObjNumTab.getDescription().trim()%></option>
					<%}else{%>
						<option value = "<%=vObjNumTab.getNumSubTab()%>" ><%=vObjNumTab.getDescription().trim()%></option>
					<%}}%>
				</select>
		</td>
		<td nowrap id="tdID"><message:message code="ContractId" /></td>
		 <td id="tdID">
			<input type="text" style="width: 375px;text-transform: uppercase;" autocomplete="off" size="25" 
			value="<%=customerEnrichMappingsVb.getContractId()%>"
			id="txtContractId" onkeypress="return fnEnterAlphaNumber(event,this);" maxlength="20" name="contractId" class=" x-form-text x-form-field"/>
		</td>
	</tr>
	<tr>	
		<td nowrap id="tdID"><message:message code="DealType" />&nbsp;<span style="color:red;">*</span></td>
		 <td id="tdID">
			<input type="text" style="width: 180px;text-transform: uppercase" autocomplete="off" size="25" 
			onblur="return fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);"  
			maxlength="20" value="<%=customerEnrichMappingsVb.getDealType()%>"
			 id="txtDealType" name="dealType" class=" x-form-text x-form-field"/>
		</td>
		<td nowrap id="tdID"><message:message code="DealSubType" />&nbsp;<span style="color:red;">*</span></td>
		 <td id="tdID">
			<input type="text" style="width:375px;text-transform: uppercase;" autocomplete="off" size="25" 
			onblur="return fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);"  
			maxlength="40"  id="txtDealSubType" value="<%=customerEnrichMappingsVb.getDealSubType()%>"
			 name="dealSubType" class=" x-form-text x-form-field"/>
		
		</td>
	</tr>
	<tr>	
		<td nowrap id="tdID"><message:message code="bsGl"/>&nbsp;<span style="color:red;">*</span></td>
		 <td id="tdID">
			<input type="text" style="width: 180px;text-transform: uppercase" autocomplete="off" onblur="fnClearBsGl();"
			size="25" onkeypress="return blockNonNumbers(this, event, false, false);fnClearBsGl();" onKeyUp="blockNonNumbers(this, event, false, false);"  
			maxlength="12" value="<%=customerEnrichMappingsVb.getBsGl()%>" id="txtBsGl" name="bsGl" class=" x-form-text x-form-field"/>
			<img src="resources/themes/images/nav_screen_23.png" id="imgbsGl" class="magimg" onclick="fnGlCodes('txtBsGl', 'txtBsGlDesc', 'txtCountry', 'txtLeBook','<message:message code='bsGl'/>')"  />
		</td>
		<td nowrap id="tdID"><message:message code="description" /></td>
				  <td id="tdID">
					<input type="text" maxlength="45" size="80" value="<%=customerEnrichMappingsVb.getBsGlDesc()!=null?customerEnrichMappingsVb.getBsGlDesc():""%>" 
					id="txtBsGlDesc" name="bsGlDesc" style="width:  375px;"
					autocomplete="off" class=" x-form-text x-form-field" readonly="readonly"/>
				</td>
	   </tr>
	   <tr>	
		<td nowrap id="tdID"><message:message code="plGL"/>&nbsp;<span style="color:red;">*</span></td>
		 <td id="tdID">
			<input type="text" style="width: 180px;text-transform: uppercase" autocomplete="off" onblur="fnClearPsGl();"
			size="25"onkeypress="return blockNonNumbers(this, event, false, false);" onKeyUp="blockNonNumbers(this, event, false, false);"  
			maxlength="12" value="<%=customerEnrichMappingsVb.getPlGl()%>" id="txtPlGl" name="plGl" class="x-form-text x-form-field"/>
		<img src="resources/themes/images/nav_screen_23.png" id="imgplGL" class="magimg" onclick="fnGlCodes('txtPlGl', 'txtPlGlDesc', 'txtCountry', 'txtLeBook','<message:message code='plGL'/>')"  />
		</td>
		<td nowrap id="tdID"><message:message code="description" /></td>
				  <td id="tdID">
					<input type="text" maxlength="45" size="80" value="<%=customerEnrichMappingsVb.getPlGlDesc()%>" 
					id="txtPlGlDesc" name="plGlDesc" style="width: 375px;"
					autocomplete="off" class=" x-form-text x-form-field" readonly="readonly"/>
				</td>
	   </tr>
	   <tr>	
		<td nowrap id="tdID"><message:message code="glEnrichId"/>&nbsp;<span style="color:red;">*</span></td>
		 <td id="tdID">
			<input type="text" style="width: 180px;text-transform: uppercase" autocomplete="off" 
			size="25" onblur="fnEnterAlphaNumber(event, this);fnClearGlEnrichId();" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);"  
			maxlength="4" value="<%=customerEnrichMappingsVb.getGlEnrichId()%>" id="txtGlEnrichId" name="glEnrichId" class=" x-form-text x-form-field"/>
		<img src="resources/themes/images/nav_screen_23.png" id="imgglEnrichId" class="magimg" onclick="fnGlEnrichId('txtGlEnrichId','txtGLEnrichIdDesc','<message:message code='glEnrichId'/>')"  />
		</td>
		<td nowrap id="tdID"><message:message code="description" /></td>
				  <td id="tdID">
					<input type="text" maxlength="45" size="80" value="<%=customerEnrichMappingsVb.getGlEnrichIdDesc()%>" 
					id="txtGLEnrichIdDesc" name="glEnrichIdDesc" style="width:375px;"
					autocomplete="off" class=" x-form-text x-form-field" readonly="readonly"/>
				</td>
	    </tr>  
	  <tr>	
		<td nowrap id="tdID"><message:message code="poolCode"/></td>
		 <td id="tdID">
			<input type="text" style="width: 180px;text-transform: uppercase" autocomplete="off" 
			size="25" onblur="fnEnterAlphaNumber(event, this); fnClearPoolCode();" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
			maxlength="6" value="<%=customerEnrichMappingsVb.getPoolCode()%>" id="txtPoolCode" name="poolCode" class=" x-form-text x-form-field"/>
		<img src="resources/themes/images/nav_screen_23.png"class="magimg" onclick="fnPoolCodes('txtPoolCode','txtPoolCodeDesc', 'txtCountry', 'txtLeBook','<message:message code='poolCode'/>')"  />
		</td>
		<td nowrap id="tdID"><message:message code="description" /></td>
				  <td id="tdID">
					<input type="text" maxlength="45" size="25" value="<%=customerEnrichMappingsVb.getPoolCodeDesc()%>" 
					id="txtPoolCodeDesc" name="poolCodeDesc" style="width: 375px; "
					autocomplete="off" class=" x-form-text x-form-field" readonly="readonly"/>
				</td>
	      </tr>
	   <tr>	
		<td nowrap id="tdID"><message:message code="CustomerId"/></td>
		 <td id="tdID">
			<input type="text" style="width: 180px;text-transform: uppercase" autocomplete="off" 
			size="25"onblur="fnEnterAlphaNumber(event, this);fnClearCustomerId();" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
			maxlength="14" value="<%=customerEnrichMappingsVb.getCustomerId()%>" id="txtCustomerId" name="customerId" class=" x-form-text x-form-field"/>
		<img src="resources/themes/images/nav_screen_23.png" class="magimg" onclick="fnCustomers('txtCustomerId', 'txtCustomerName','txtCountry','txtLeBook','<message:message code='CustomerId'/>')"  />
		</td>
		<td nowrap id="tdID"><message:message code="name" /></td>
				  <td id="tdID">
					<input type="text" maxlength="45" size="80" value="<%=customerEnrichMappingsVb.getCustomerName()%>" 
					id="txtCustomerName" name="customerName" style="width:  375px;" readonly="readonly"
					autocomplete="off" class=" x-form-text x-form-field"/>
				</td>
	      </tr>
	    <tr>	
		<td nowrap id="tdID"><message:message code="visionOUC"/></td>
		 <td id="tdID">
			<input type="text" style="width: 180px;text-transform: uppercase" autocomplete="off" 
			size="25" onblur="fnEnterAlphaNumber(event, this);fnClearVisionOuc();" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);"  
			maxlength="20" value="<%=customerEnrichMappingsVb.getVisionOuc()%>" id="txtVisionOuc" name="visionOuc" class=" x-form-text x-form-field"/>
		<img src="resources/themes/images/nav_screen_23.png" class="magimg" onclick="fnVisionOuc('txtVisionOuc', 'txtVisionOucDesc', 'txtCountry','txtLeBook','<message:message code='visionOUC'/>')"  />
		</td>
		<td nowrap id="tdID"><message:message code="description" /></td>
				  <td id="tdID">
					<input type="text" maxlength="45" size="25" value="<%=customerEnrichMappingsVb.getVisionOucDesc()%>" 
					id="txtVisionOucDesc" name="visionOucDesc" style="width:  375px; "
					autocomplete="off" class=" x-form-text x-form-field" readonly="readonly"/>
				</td>
	      </tr>
	       <tr>	
	    <td nowrap id="tdID"><message:message code="visionSBU"/></td>
		<td id="tdID">
				<select  name="visionSbu" id="lstvisionSbu" style="width:189px;" class='chosen-select'>
			<option value="-1"><message:message code="select"/></option>
			<% for (Ctr = 0; Ctr < visionSbuArrayC.size(); Ctr++){
				vObjAlphaTab = (AlphaSubTabVb) visionSbuArrayC.get(Ctr);
				if (customerEnrichMappingsVb.getVisionSbu().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
					<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" > <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}else{%>
					<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}}%>
			</select>
		</td>
		<td id="tdID" nowrap><message:message code="recordType" /></td>
		<td id="tdID">
				<select  name="recordType" id="lstRecordType" style="width:384px;" class='chosen-select'>
				<option  value="-1"><message:message code="select"/></option>
				<% for (Ctr = 0; Ctr < recordTypeArrayC .size(); Ctr++){
					vObjNumTab = (NumSubTabVb) recordTypeArrayC .get(Ctr);
				if (Integer.parseInt(customerEnrichMappingsVb.getRecordType())== vObjNumTab.getNumSubTab()){%>
						<option Selected value = "<%=vObjNumTab.getNumSubTab()%>"><%=vObjNumTab.getDescription().trim()%></option>
					<%}else{%>
						<option value = "<%=vObjNumTab.getNumSubTab()%>" ><%=vObjNumTab.getDescription().trim()%></option>
					<%}}%>
				</select>
		</td>
	</tr>
	<tr>
	<td nowrap id="tdID"><message:message code="accountOfficer"/></td>
		 <td id="tdID">
			<input type="text" style="width: 180px;text-transform: uppercase" autocomplete="off" onblur="fnClearAccountOfficer()"
			size="25"onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);"  onBlur="fnEnterAlphaNumber(event, this);fnClearAccountOfficer();" 
			maxlength="15" value="<%=customerEnrichMappingsVb.getAccountOfficer()%>" id="txtAccountOfficer" name="accountOfficer" class=" x-form-text x-form-field"/>
		<img src="resources/themes/images/nav_screen_23.png" class="magimg" onclick="fnAccountOfficer('txtAccountOfficer','txtAccountOfficerName', 'txtCountry', 'txtLeBook','<message:message code='accountOfficer'/>')"  />
		</td>
		<td nowrap id="tdID"><message:message code="name" /></td>
				  <td id="tdID">
					<input type="text" maxlength="45" size="25" value="<%=customerEnrichMappingsVb.getAoName()%>" 
					id="txtAccountOfficerName" name="aoName" style="width:  375px;"
					autocomplete="off" class=" x-form-text x-form-field" readonly="readonly"/>
				</td>
	      </tr>
	    
	</tbody>
</table>

	<% if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length() > 0){
		if("F".equalsIgnoreCase(strSeverity)){%>
			<script>
			actionType = '<%=customerEnrichMappingsVb.getPreviousActionType()%>';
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
				var limit = document.frmCustomerEnrichMappings.elements.length;
				for (i=0;i<limit;i++) {
					document.frmCustomerEnrichMappings.elements[i].disabled = true;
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
							<% if (customerEnrichMappingsVb.getMaker() != 0){%> <%=customerEnrichMappingsVb.getMaker()%> 
							<input type="hidden" name="htxtmainverifier" value="<%=customerEnrichMappingsVb.getMaker()%>"/><%}%>					
						</td>
						<td nowrap width="33.3%" style="padding-top:3px;padding-bottom:3px;">
							<b><message:message code="name"/>&nbsp;:&nbsp;&nbsp;</b>
							<% if (customerEnrichMappingsVb.getMaker() != 0){%> <%=customerEnrichMappingsVb.getMakerName()%> <%}%>
							<input type="hidden" name="makerName" value="<%=customerEnrichMappingsVb.getMakerName()%>"/>
						</td>
						<td nowrap style="float: right;padding-top:3px;padding-bottom:3px; padding-right: 10px;">
							<div style="width:190px;text-align: left;">
								<b><message:message code="dateCreated"/>&nbsp;&nbsp;:&nbsp;&nbsp;</b>
								<%=customerEnrichMappingsVb.getDateCreation()%>
								<input type="hidden" name="dateCreation" value="<%=customerEnrichMappingsVb.getDateCreation()%>"/>
							</div>
						</td>
					</tr>
			</table>
			<table border="0"  cellpadding="0" cellspacing="0"  id="makerTable1" width="98%">
					<tr style="background-color: #C9D8EB;">
					<td nowrap width="43.3%" style="padding-left:10px;padding-top:3px;padding-bottom:3px;">
						<b><message:message code="verifier" />&nbsp;:&nbsp;&nbsp;</b>
						<%if (customerEnrichMappingsVb.getVerifier() != 0){%> <%=customerEnrichMappingsVb.getVerifier()%> 
						<input type="hidden" name="htxtmainverifier" value="<%=customerEnrichMappingsVb.getVerifier()%>"/><%}%>					
					</td>
					<td nowrap width="33.3%" style="padding-top:3px;padding-bottom:3px;">
						<b><message:message code="name" />&nbsp;:&nbsp;&nbsp;</b>
						<% if (customerEnrichMappingsVb.getVerifier() != 0){%> <%=customerEnrichMappingsVb.getVerifierName()%> <%}%>
						<input type="hidden" name="verifierName" value="<%=customerEnrichMappingsVb.getVerifierName()%>"/>
					</td>
					<td nowrap style="float: right;padding-top:3px;padding-bottom:3px; padding-right: 10px;">
						<div style="width:190px;text-align: left;">
							<b><message:message code="dateModified" />&nbsp;:&nbsp;&nbsp;</b>
							<%=customerEnrichMappingsVb.getDateLastModified()%>
							<input type="hidden" name="dateLastModified" value="<%=customerEnrichMappingsVb.getDateLastModified()%>"/>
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
			<span class="wowwindow-title"><message:message code="review" /></span>
		</div>
		<div class="slidingDivreview" style="display: block;background-color:#000;height:500px;width:560px;">
		</div>
	</div>
	<div id="fadecontentreview" class="black_overlaycontentreview"></div>
	
<div id="lightcontent" class="white_overlaycontent">
	<div class="wowwindow-controlbar">
		<div onclick="lightclose();" title="<message:message code="clickToClose"/>"  style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
		<div id="show_hide" title="<message:message code="clickToMinimize"/>" style="margin-top:5px;cursor:pointer;" class="x-tool x-tool-toggle "></div>
		<span class="wowwindow-title"><message:message code="CustomerEnrichMappingsquery" /></span>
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