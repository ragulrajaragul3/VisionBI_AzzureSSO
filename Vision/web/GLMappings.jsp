<%@page import="javax.swing.text.Document"%>
<%@page import="com.vision.util.ValidationUtil"%>
<%@include file="taglib_includes.jsp" %>
<%@include file="MagnifierFunction.jsp"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@page import="com.vision.wb.GLMappingsWb"%>
<%@page import="com.vision.wb.VisionVariablesWb"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.vb.GLMappingsVb"%>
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
	GLMappingsVb glMappingsVb = null;
	NumSubTabVb vObjNumTab   = null;
	AlphaSubTabVb vObjAlphaTab = null;
	ArrayList statusArrayC = null;
	ArrayList recordIArrayC = null;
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
		}		
	}
	if("Clear".equalsIgnoreCase(actionType)){
		glMappingsVb = new GLMappingsVb();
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
		glMappingsVb = (GLMappingsVb)exceptionCode.getOtherInfo();
		actionType = exceptionCode.getActionType();
	}
	if(request.getAttribute("QueryResults") != null){
		List queryList = (ArrayList)request.getAttribute("QueryResults");
		actionType = (String)queryList.get(0);
		exceptionCode = (ExceptionCode)queryList.get(1);
		glMappingsVb = (GLMappingsVb)exceptionCode.getOtherInfo();
		if(exceptionCode.getErrorCode()==16){
			strSeverity = "F";
			strResult = exceptionCode.getErrorMsg();
		}
	}
	String popup  ="";
	%>
<script type="text/javascript" src="js/jquery.dataTables.js"></script>
<script>
var dbStatus = '<%=glMappingsVb.getDbStatus()%>';
screenVerificationReqd = '<%=glMappingsVb.isVerificationRequired()%>';
actionType = '<%=actionType%>';
actionSeverity = 'S';
recordMaker = '<%=glMappingsVb.getMaker()%>';
recordIndicator = '<%=glMappingsVb.getRecordIndicator()%>';
actionSeverity = '<%=strSeverity%>';
function fnUpdateRestrication(){
	if(updateRestriction == "Y"){
		if(stringHasValue(updateRestCountry)){
			document.frmGlMappings.txtCountry.value = updateRestCountry;
			document.frmGlMappings.txtCountry.disabled = true;
			$("#imgCountry").css('cursor','default');
		}
		if(stringHasValue(updateRestLeBook)){
			document.frmGlMappings.txtLeBook.value = updateRestLeBook;
			document.frmGlMappings.txtLeBook.disabled = true;
			$("#imgLeBook").css('cursor','default');
		}
	}
}
function disableKeyFields(disableValue){
	document.frmGlMappings.txtCountry.disabled = disableValue;
	document.frmGlMappings.txtLeBook.disabled = disableValue;	
	document.frmGlMappings.txtBsGl.disabled = disableValue;
	document.frmGlMappings.txtPlGl.disabled = disableValue;
	document.frmGlMappings.txtGLEnrichId.disabled = disableValue;
	if(disableValue == true){
		$("#imgCountry").css('cursor','default');
		$("#imgLeBook").css('cursor','default');
		$("#imgBsGl").css('cursor','default');
		$("#imgPlGl").css('cursor','default');
		$("#imgGlEnrichId").css('cursor','default');
	}
	if(disableValue == false){
		$("#imgCountry").css('cursor','pointer');
		$("#imgCountry").attr( "onclick", "fnCountryLeBook('txtCountry', 'txtLeBook', '', '<message:message code='countryLEBook' />')");
		$("#imgLeBook").css('cursor','pointer');
		$("#imgLeBook").attr( "onclick", "fnCountryLeBook('txtCountry', 'txtLeBook', '', '<message:message code='countryLEBook' />')");
		$("#imgBsGl").css('cursor','pointer');
		$("#imgBsGl").attr( "onclick", "fnGlCodes('txtBsGl','txtBsGlDesc','txtCountry','txtLeBook','<message:message code='bsGL' />')");
		$("#imgPlGl").css('cursor','pointer');
		$("#imgPlGl").attr( "onclick", "fnGlCodes('txtPlGl','txtPlGlDesc','txtCountry','txtLeBook','<message:message code='plGL' />')");
		$("#imgGlEnrichId").css('cursor','pointer');
		$("#imgGlEnrichId").attr( "onclick", "fnGlEnrichId('txtGLEnrichId','txtGLEnrichIdDesc','<message:message code='glEnrichId' />')");
	}
	document.frmGlMappings.lstRecordIndicator.disabled = disableValue;
	$('#lstRecordIndicator').trigger("liszt:updated");
}
function fnClear(){
   $("#txtCsrfPreventionSalt").prop("disabled",false);
	fnSubmitForm("clearGLMappings.html","frmGlMappings");
}
function fnCopy(){
	document.getElementById('idPreviousActionType').value = 'Copy';
	if(document.getElementById("divMakerVerifier1")){
		document.getElementById("divMakerVerifier1").style.display='none';
	}
	fnSetProfile('<%=glMappingsVb.getRecordIndicator() == -1 ? 0 : glMappingsVb.getRecordIndicator()%>','Copy','<%=glMappingsVb.isVerificationRequired()%>','<%=glMappingsVb.getMaker()%>',currentMaker, pAdd, pModify, pDelete, pInquiry, pVerification, actionSeverity);	
	disableKeyFields(false);
	fnUpdateRestrication();
}
var ajx_req1;
function fnQuery(){
$('#txtCountry').val($('#txtCountry').val().toUpperCase());
	document.getElementById('lightcontentreview').style.display='none';
	document.getElementById('fadecontentreview').style.display='none';		
	
	<%if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length()>0){%>
		sessionStorage.removeItem("popup");
		disableKeyFields(false);
		$("#txtCsrfPreventionSalt").prop("disabled",false);
		fnSubmitForm("queryGLMappings.html","frmGlMappings");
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
		queryString = $("#frmGlMappings").serialize();
		document.getElementById('lightcontent').style.display='block';
		document.getElementById('fadecontent').style.display='block';		
	    if(ajx_req1){
		  	ajx_req1.abort();
	   	}
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'queryPopupGLMappings.html?'+queryString,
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
	var bsGl = '';
	var plGl = '';
	var glEnrichId ='';

	if(document.getElementById('txtCountry')){
		country=document.getElementById('txtCountry').value;
	}
	if(document.getElementById('txtLeBook')){
		leBook=document.getElementById('txtLeBook').value;
	}
	if(document.getElementById('txtBsGl')){
		bsGl=document.getElementById('txtBsGl').value;
	}
	if(document.getElementById('txtPlGl')){
		plGl=document.getElementById('txtPlGl').value;
	}
	if(document.getElementById('txtGLEnrichId')){
		glEnrichId=document.getElementById('txtGLEnrichId').value;
	}
	var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
	var queryString='';
	queryString=queryString+'country='+country;
	queryString=queryString+'&leBook='+leBook;
	queryString=queryString+'&bsGl='+bsGl;
	queryString=queryString+'&plGl='+plGl;
	queryString=queryString+'&glEnrichId='+glEnrichId;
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
 	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'reviewGLMappings.html?'+queryString,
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
$('#txtCountry').val($('#txtCountry').val().toUpperCase());
	if(!stringHasValue(document.getElementById('txtCountry').value)){
		$.msgBox({
			title:"<message:message code='country' javaScriptEscape='true' />",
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
	if(!stringHasValue(document.getElementById('txtBsGl').value)){
		$.msgBox({
			title:"<message:message code='bsGL' javaScriptEscape='true' />",
		    content:"<message:message code='alertBsGl' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('txtBsGl').focus(); }
		});
		return false;
	}
	if(!stringHasValue(document.getElementById('txtPlGl').value)){
		$.msgBox({
			title:"<message:message code='plGL' javaScriptEscape='true' />",
		    content:"<message:message code='alertPlGl' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('txtPlGl').focus(); }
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
	if(!stringHasValue(document.getElementById('txtFrlLineBsDr').value)){
		$.msgBox({
			title:"<message:message code='lineBSDebit' javaScriptEscape='true' />",
		    content:"<message:message code='alertFrlBsDebit' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('txtFrlLineBsDr').focus(); }
		});
		return false;
	}
	if(!stringHasValue(document.getElementById('txtFrlLineBsCr').value)){
		$.msgBox({
			title:"<message:message code='lineBSCredit' javaScriptEscape='true' />",
		    content:"<message:message code='alertFrlBsCredit' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('txtFrlLineBsCr').focus(); }
		});
		return false;
	}
	if(!stringHasValue(document.getElementById('txtFrlLinePlDr').value)){
		$.msgBox({
			title:"<message:message code='linePLDebit' javaScriptEscape='true' />",
		    content:"<message:message code='alertFrlPlDebit' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('txtFrlLinePlDr').focus(); }
		});
		return false;
	}
	if(!stringHasValue(document.getElementById('txtFrlLinePlCr').value)){
		$.msgBox({
			title:"<message:message code='linePLCredit' javaScriptEscape='true' />",
		    content:"<message:message code='alertFrlPlCredit' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('txtFrlLinePlCr').focus(); }
		});
		return false;
	}
	if(!stringHasValue(document.getElementById('txtMrlLineDr').value)){
		$.msgBox({
			title:"<message:message code='lineDebit' javaScriptEscape='true' />",
		    content:"<message:message code='alertMrlDebit' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('txtMrlLineDr').focus(); }
		});
		return false;
	}
	if(!stringHasValue(document.getElementById('txtMrlLineCr').value)){
		$.msgBox({
			title:"<message:message code='lineCredit' javaScriptEscape='true' />",
		    content:"<message:message code='alertMrlCredit' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('txtMrlLineCr').focus(); }
		});
		return false;
	}
	if(!stringHasValue(document.getElementById('txtProductDr').value)){
		$.msgBox({
			title:"<message:message code='debit' javaScriptEscape='true' />",
		    content:"<message:message code='alertProductDebit' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('txtProductDr').focus(); }
		});
		return false;
	}
	if(!stringHasValue(document.getElementById('txtProductCr').value)){
		$.msgBox({
			title:"<message:message code='credit' javaScriptEscape='true' />",
		    content:"<message:message code='alertProductCredit' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('txtProductCr').focus(); }
		});
		return false;
	}
	if(!stringHasValue(document.getElementById('txtProductCr').value)){
		$.msgBox({
			title:"<message:message code='credit' javaScriptEscape='true' />",
		    content:"<message:message code='alertProductCredit' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('txtProductCr').focus(); }
		});
		return false;
	}
	if(!stringHasValue(document.getElementById('txtTaxAllowable').value)){
		$.msgBox({
			title:"<message:message code='taxAllowable' javaScriptEscape='true' />",
		    content:"<message:message code='alertTaxAllowable' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('txtTaxAllowable').focus(); }
		});
		return false;
	}
	if(document.getElementById('lstGlMapStatus').value =='-1'){
		document.getElementById('lstGlMapStatus').value = '0';
		$('#lstGlMapStatus').trigger("liszt:updated");
	}
	return true;
}
function fnAdd(){
	if(fnValidate()){
		if(document.getElementById('lstGlMapStatus').value != 0){
			$.msgBox({
			    title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertAdditionofonlyactiverecordisallowed' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() {
			    $('#lstGlMapStatus').chosen().trigger("liszt:activate"); 
			    document.getElementById('lstGlMapStatus').focus(); }
			});
			return;
		}
		fnSubmitForm("addGLMappings.html","frmGlMappings");
	}
}
function fnModify(){
	if(fnValidate()){
		if(dbStatus == 9 && document.getElementById('lstGlMapStatus').value == 9){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertCannotmodifyadeletedrecord' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstGlMapStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstGlMapStatus').focus(); }
			});			
			return false;
		}
		if(document.getElementById('lstRecordIndicator').value == 3){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertDeletePendingrecordscannotbemodified' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstGlMapStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstGlMapStatus').focus(); }
			});
			return false;
		}
		if(document.getElementById('lstGlMapStatus').value == 9){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertDeleteStatuscannotbesetthroughModifyoption' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstGlMapStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstGlMapStatus').focus(); }
			});
			return false;
		}
		if ((!(dbStatus == 0)) && (!(document.getElementById('lstGlMapStatus').value == 0))){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertModifyallowedonlyforActiveRecord' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstGlMapStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstGlMapStatus').focus(); }
			});
			return false;
		}
		if(document.getElementById('lstRecordIndicator').selectedItem && document.getElementById('lstRecordIndicator').value == 2 
				&& document.getElementById('lstGlMapStatus').selectedItem && (document.getElementById('lstGlMapStatus').value == 1 
						|| document.getElementById('lstGlMapStatus').value == 9 || document.getElementById('lstGlMapStatus').value == 2)){
			document.getElementById('lstGlMapStatus').focus();
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertOnlyactiverecordisallowedforAddPending' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstGlMapStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstGlMapStatus').focus(); }
			});
			return false;
		}
		if(document.getElementById('lstRecordIndicator').value == 2 && document.getElementById('lstGlMapStatus').value !=0){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertOnlyactiverecordisallowedforAddPending' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstGlMapStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstGlMapStatus').focus(); }
			});
			return false;
		}
		if(document.getElementById('lstRecordIndicator').selectedItem && document.getElementById('lstRecordIndicator').value == -1 
				&& document.getElementById('lstGlMapStatus').value != 0){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertAdditionofonlyactiverecordisallowed' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstGlMapStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstGlMapStatus').focus(); }
			});
			return false;
		}
		fnSubmitForm("modifyGLMappings.html","frmGlMappings");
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
		fnSubmitForm("deleteGLMappings.html","frmGlMappings");
	}
}
function fnApprove(){
	if(fnValidate()){
		fnSubmitForm("approveGLMappings.html","frmGlMappings");
	}
}
function fnReject(){
	if(fnValidate()){
		fnSubmitForm("rejectGLMappings.html","frmGlMappings");
	}
}
function fnSubmitVT(){
	sessionStorage.removeItem("popup");
	var output=document.getElementById('lightcontent').innerHTML;
	sessionStorage.setItem("popup",output);
	fnSubmitForm("queryGLMappings.html","frmGlMappings");
}
function fnClearCountry(){
	if(!stringHasValue(document.getElementById('txtCountry').value)){
		document.getElementById('txtLeBook').value = "";	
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
function fnClearFrlLineBsDr(){
	if(!stringHasValue(document.getElementById('txtFrlLineBsDr').value)){
		document.getElementById('txtFrlLineBsDrDes').value = "";	
	}
}
function fnClearFrlLineBsCr(){
	if(!stringHasValue(document.getElementById('txtFrlLineBsCr').value)){
		document.getElementById('txtFrlLineBsCrDesc').value = "";	
	}
}
function fnClearFrlLinePlDr(){
	if(!stringHasValue(document.getElementById('txtFrlLinePlDr').value)){
		document.getElementById('txtFrlLinePlDrDesc').value = "";	
	}
}
function fnClearFrlLinePlCr(){
	if(!stringHasValue(document.getElementById('txtFrlLinePlCr').value)){
		document.getElementById('txtFrlLinePlCrDesc').value = "";	
	}
}
function fnClearMrlDr(){
	if(!stringHasValue(document.getElementById('txtMrlLineDr').value)){
		document.getElementById('txtMrlLineDrDesc').value = "";	
	}
}
function fnClearMrlCr(){
	if(!stringHasValue(document.getElementById('txtMrlLineCr').value)){
		document.getElementById('txtMrlLineCrDesc').value = "";	
	}
}
function fnClearProductDr(){
	if(!stringHasValue(document.getElementById('txtProductDr').value)){
		document.getElementById('txtProductDrDesc').value = "";	
	}
}
function fnClearProductCr(){
	if(!stringHasValue(document.getElementById('txtProductCr').value)){
		document.getElementById('txtProductCrDesc').value = "";	
	}
}
function fnClearOucOverride(){
	if(!stringHasValue(document.getElementById('txtOucOverride').value)){
		document.getElementById('txtOucOverrideDesc').value = "";	
	}
}
// Magnifier PopUp for Frl Line Debit/Credit
function fnFrlLineBsWithSourceTypeAndFrlType(txtFrlLine, txtFrlLineDesc,title){
	var query = "SELECT FRL_LINE, FRL_DESCRIPTION AS DESCRIPTION FROM FRL_LINES WHERE FRL_STATUS = 0";
	var frlLine = document.getElementById(txtFrlLine).value;
	if(stringHasValue(frlLine)){
		query =  query+" AND FRL_LINE LIKE ___"+frlLine+"---! ";
	}
query = query + " ORDER BY FRL_LINE";
fnQueryString(txtFrlLine,'', txtFrlLineDesc, "<message:message code='frlLine'/>", "<message:message code='description'/>", '', title, query, 0,"FRL_DESCRIPTION");
}
//Magnifier PopUp for Mrl Line Debit/Credit
function  fnFrlLinePlWithSourceTypeAndFrlType(txtFrlLine, txtFrlLineDesc,title){
		var query = "SELECT FRL_LINE, FRL_DESCRIPTION AS DESCRIPTION FROM FRL_LINES WHERE FRL_STATUS = 0";
		var frlLine = document.getElementById(txtFrlLine).value;
		if(stringHasValue(frlLine)){
		query =  query+" AND FRL_LINE LIKE ___"+frlLine+"---! ";
	}
query = query + " ORDER BY FRL_LINE";
fnQueryString(txtFrlLine,'', txtFrlLineDesc, "<message:message code='frlLine'/>", "<message:message code='description'/>", '', title, query, 0,"FRL_DESCRIPTION");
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
 <form  action="post" name="frmGlMappings" id="frmGlMappings">
	<input type="hidden" id="popup" name="popup"/>
	<input type="hidden" id="idPreviousActionType" name="previousActionType"/>
	<input type="hidden" name="dateCreation" value="<%=glMappingsVb.getDateCreation()%>"/>
		<input type="hidden" name="dateLastModified" value="<%=glMappingsVb.getDateLastModified()%>"/>
		<input type="hidden" name="maker" value="<%=glMappingsVb.getMaker()%>"/>
		<input type="hidden" name="verifier" value="<%=glMappingsVb.getVerifier()%>"/>
		<input type="hidden" name="csrfPreventionSalt" id="txtCsrfPreventionSalt" value="<c:out value='${csrfPreventionSalt}'/>"/>

<table border="0"  id="tableID"  width="100%" cellpadding="0" cellspacing="1">
<tbody>
	<tr>
		<td nowrap><message:message code="recordIndicator" /></td>
		<td>
	       <select name="recordIndicator" id="lstRecordIndicator" style="width:189px;" class='chosen-select'>
	      	 <option value="-1"><message:message code="select" /></option>
	       <% for (Ctr = 0; Ctr < recordIArrayC.size(); Ctr++){
				vObjNumTab = (NumSubTabVb) recordIArrayC.get(Ctr);
				if (glMappingsVb.getRecordIndicator()== vObjNumTab.getNumSubTab()){%>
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
				<select name="glMapStatus" id="lstGlMapStatus" style="width:189px;" class='chosen-select'>
				<option value="-1"><message:message code="select" /></option>
				<% for (Ctr = 0; Ctr < statusArrayC.size(); Ctr++){
					vObjNumTab = (NumSubTabVb) statusArrayC.get(Ctr);
					if (glMappingsVb.getGlMapStatus()== vObjNumTab.getNumSubTab()){%>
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
			maxlength="2" value="<%=glMappingsVb.getCountry()%>" id="txtCountry" name="country" class=" x-form-text x-form-field">
			<img src="resources/themes/images/nav_screen_23.png" id="imgCountry" class="magimg" onclick="fnCountryLeBook('txtCountry', 'txtLeBook', '', '<message:message code='countryLEBook' />')" />

		</td>
		<td nowrap id="tdID"><message:message code="leBook" />&nbsp;<span style="color:red;">*</span></td>
		 <td id="tdID">
			<input type="text" style="width: 375px;text-transform: uppercase" autocomplete="off" size="25" 
			onkeypress="return blockNonNumbers(this, event, false, false);" onKeyUp="blockNonNumbers(this, event, false, false);" 
			maxlength="2" value="<%=glMappingsVb.getLeBook()%>" id="txtLeBook" name="leBook" class=" x-form-text x-form-field">
			<img src="resources/themes/images/nav_screen_23.png" id="imgLeBook" class="magimg" onclick="fnCountryLeBook('txtCountry', 'txtLeBook', '', '<message:message code='countryLEBook' />')" />
		</td>
	</tr>
	<tr>
		<td nowrap id="tdID"><message:message code="bsGL" />&nbsp;<span style="color:red;">*</span></td>
		 <td id="tdID">
			<input type="text" onblur="fnEnterAlphaNumber(event, this);fnClearBsGl()" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" style="width: 180px;text-transform: uppercase" 
			autocomplete="off" maxlength="12" size="20" class=" x-form-text x-form-field" value="<%=glMappingsVb.getBsGl()%>" id="txtBsGl" name="bsGl">
			<img src="resources/themes/images/nav_screen_23.png" class="magimg" id="imgBsGl" onclick="fnGlCodes('txtBsGl','txtBsGlDesc','txtCountry','txtLeBook','<message:message code='bsGL' />')"/>
		</td>
		<td nowrap id="tdID"><message:message code="description" /></td>
		 <td id="tdID">
			<input type="text"  style="width: 375px;" autocomplete="off" size="25" 
			maxlength="45" readonly="readonly" value="<%=glMappingsVb.getBsGlDesc()%>" id="txtBsGlDesc" name="bsGlDesc" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>
		<td nowrap id="tdID"><message:message code="plGL" />&nbsp;<span style="color:red;">*</span></td>
		 <td id="tdID">
			<input type="text" onblur=" fnEnterAlphaNumber(event, this);fnClearPlGl()" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" style="width: 180px;text-transform: uppercase" 
			autocomplete="off" maxlength="12" size="20" class=" x-form-text x-form-field" value="<%=glMappingsVb.getPlGl()%>" id="txtPlGl" name="plGl">
			<img src="resources/themes/images/nav_screen_23.png" class="magimg" id="imgPlGl" onclick="fnGlCodes('txtPlGl','txtPlGlDesc','txtCountry','txtLeBook','<message:message code='plGL' />')"/>
		</td>
		<td nowrap id="tdID"><message:message code="description" /></td>
		 <td id="tdID">
			<input type="text"  style="width: 375px;" autocomplete="off" size="25" 
			maxlength="45" readonly="readonly" value="<%=glMappingsVb.getPlGlDesc()%>" id="txtPlGlDesc" name="plGlDesc" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>
	<td nowrap id="tdID"><message:message code="glEnrichId" />&nbsp;<span style="color:red;">*</span></td>
		 <td id="tdID">
			<input type="text" onblur=" fnEnterAlphaNumber(event, this);fnClearGlEnrichId()" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" maxlength="4" style="width: 180px;text-transform: uppercase" autocomplete="off" size="20" 
			class=" x-form-text x-form-field" value="<%=glMappingsVb.getGlEnrichId()%>" name="glEnrichId" id="txtGLEnrichId">
			<img src="resources/themes/images/nav_screen_23.png" id="imgGlEnrichId" class="magimg" onclick="fnGlEnrichId('txtGLEnrichId','txtGLEnrichIdDesc','<message:message code='glEnrichId' />')"/>
	</td>
	<td nowrap id="tdID"><message:message code="description" /></td>
		 <td id="tdID">
			<input type="text"  style="width: 375px;" autocomplete="off" size="25" 
			maxlength="45" readonly="readonly" value="<%=glMappingsVb.getGlEnrichIdDesc()!=null?glMappingsVb.getGlEnrichIdDesc():""%>" id="txtGLEnrichIdDesc" name="glEnrichIdDesc" class=" x-form-text x-form-field">
	</td>
	</tr>
	<tr>
		<td colspan="6" id="tdID"><div id="hrcol"></div></td>
	</tr>
	<tr>
  <td colspan="4" id="tdID"><label style="font-size:12px;padding-bottom: 8px;color: #29ABE1 !important"><message:message code="frl"/></label></td>
 </tr>
	
	<tr>
		<td nowrap id="tdID"><message:message code="lineBSDebit" /></td>
		 <td id="tdID">
			<input type="text" onblur=" fnEnterAlphaNumber(event, this);fnClearFrlLineBsDr()" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" style="width: 180px;text-transform: uppercase" 
			autocomplete="off" maxlength="8" size="20" class=" x-form-text x-form-field" value="<%=glMappingsVb.getFrlLineBsDr()%>" id="txtFrlLineBsDr" name="frlLineBsDr">
			<img src="resources/themes/images/nav_screen_23.png" class="magimg" onclick="fnFrlLineBsWithSourceTypeAndFrlType('txtFrlLineBsDr','txtFrlLineBsDrDes','<message:message code='frlLineBSDebit' />')"/>
		</td>
		<td nowrap id="tdID"><message:message code="description" /></td>
		 <td id="tdID">
			<input type="text"  style="width: 375px;" autocomplete="off" size="25" 
			maxlength="45" readonly="readonly" value="<%=glMappingsVb.getFrlLineBsDrDes()%>" id="txtFrlLineBsDrDes" name="frlLineBsDrDes" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>
		<td nowrap id="tdID"><message:message code="lineBSCredit" /></td>
		 <td id="tdID">
			<input type="text" onblur=" fnEnterAlphaNumber(event, this);fnClearFrlLineBsCr()" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" style="width: 180px;text-transform: uppercase" 
			autocomplete="off" maxlength="8" size="20" class=" x-form-text x-form-field" value="<%=glMappingsVb.getFrlLineBsCr()%>" id="txtFrlLineBsCr" name="frlLineBsCr">
			<img src="resources/themes/images/nav_screen_23.png" class="magimg" onclick="fnFrlLineBsWithSourceTypeAndFrlType('txtFrlLineBsCr','txtFrlLineBsCrDesc','<message:message code='frlLineBSCredit' />')"/>
		</td>
		<td nowrap id="tdID"><message:message code="description" /></td>
		 <td id="tdID">
			<input type="text"  style="width: 375px;" autocomplete="off" size="25" 
			maxlength="45" readonly="readonly" value="<%=glMappingsVb.getFrlLineBsCrDesc()%>" id="txtFrlLineBsCrDesc" name="frlLineBsCrDesc" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>
		<td nowrap id="tdID"><message:message code="linePLDebit" /></td>
		 <td id="tdID">
			<input type="text" onblur=" fnEnterAlphaNumber(event, this);fnClearFrlLinePlDr()" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" style="width: 180px;text-transform: uppercase" 
			autocomplete="off" maxlength="8" size="20" class=" x-form-text x-form-field" value="<%=glMappingsVb.getFrlLinePlDr()%>" id="txtFrlLinePlDr" name="frlLinePlDr">
			<img src="resources/themes/images/nav_screen_23.png" class="magimg" onclick="fnFrlLinePlWithSourceTypeAndFrlType('txtFrlLinePlDr','txtFrlLinePlDrDesc','<message:message code='frlLinePLDebit' />')"/>
		</td>
		<td nowrap id="tdID"><message:message code="description" /></td>
		 <td id="tdID">
			<input type="text"  style="width: 375px;" autocomplete="off" size="25" 
			maxlength="45" readonly="readonly" value="<%=glMappingsVb.getFrlLinePlDrDesc()%>" id="txtFrlLinePlDrDesc" name="frlLinePlDrDesc" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>
		<td nowrap id="tdID"><message:message code="linePLCredit" /></td>
		 <td id="tdID">
			<input type="text" onblur=" fnEnterAlphaNumber(event, this);fnClearFrlLinePlCr()" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" style="width: 180px;text-transform: uppercase" 
			autocomplete="off" maxlength="8" size="20" class=" x-form-text x-form-field" value="<%=glMappingsVb.getFrlLinePlCr()%>" id="txtFrlLinePlCr" name="frlLinePlCr">
			<img src="resources/themes/images/nav_screen_23.png" class="magimg" onclick="fnFrlLinePlWithSourceTypeAndFrlType('txtFrlLinePlCr','txtFrlLinePlCrDesc','<message:message code='frlLinePLCredit' />')"/>
		</td>
		<td nowrap id="tdID"><message:message code="description" /></td>
		 <td id="tdID">
			<input type="text"  style="width: 375px;" autocomplete="off" size="25" 
			maxlength="45" readonly="readonly" value="<%=glMappingsVb.getFrlLinePlCrDesc()%>" id="txtFrlLinePlCrDesc" name="frlLinePlCrDesc" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>
		<td colspan="6" id="tdID"><div id="hrcol"></div></td>
	</tr>
	<tr>
  <td colspan="4" id="tdID"><label style="font-size:12px;padding-bottom: 8px;color: #29ABE1 !important"><message:message code="mrl"/></label></td>
 </tr>
 
	<tr>
		<td nowrap id="tdID"><message:message code="lineDebit" /></td>
		 <td id="tdID">
			<input type="text" onblur=" fnEnterAlphaNumber(event, this);fnClearMrlDr()" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" style="width: 180px;text-transform: uppercase" 
			autocomplete="off" maxlength="7" size="20" class=" x-form-text x-form-field" value="<%=glMappingsVb.getMrlLineDr()%>" id="txtMrlLineDr" name="mrlLineDr">
			<img src="resources/themes/images/nav_screen_23.png" class="magimg" onclick="fnMrlWithSourceType('txtMrlLineDr','txtMrlLineDrDesc','<message:message code='mrlLineDebit' />')"/>
		</td>
		<td nowrap id="tdID"><message:message code="description" /></td>
		 <td id="tdID">
			<input type="text"  style="width: 375px;" autocomplete="off" size="25" 
			maxlength="45" readonly="readonly" value="<%=glMappingsVb.getMrlLineDrDesc()%>" id="txtMrlLineDrDesc" name="mrlLineDrDesc" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>
		<td nowrap id="tdID"><message:message code="lineCredit" /></td>
		 <td id="tdID">
			<input type="text" onblur=" fnEnterAlphaNumber(event, this);fnClearMrlCr()" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" style="width: 180px;text-transform: uppercase" 
			autocomplete="off" maxlength="7" size="20" class=" x-form-text x-form-field" value="<%=glMappingsVb.getMrlLineCr()%>" id="txtMrlLineCr" name="mrlLineCr">
			<img src="resources/themes/images/nav_screen_23.png" class="magimg" onclick="fnMrlWithSourceType('txtMrlLineCr','txtMrlLineCrDesc','<message:message code='mrlLineCredit' />')"/>
		</td>
		<td nowrap id="tdID"><message:message code="description" /></td>
		 <td id="tdID">
			<input type="text"  style="width: 375px;" autocomplete="off" size="25" 
			maxlength="45" readonly="readonly" value="<%=glMappingsVb.getMrlLineCrDesc()%>" id="txtMrlLineCrDesc" name="mrlLineCrDesc" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>
		<td colspan="6" id="tdID"><div id="hrcol"></div></td>
	</tr>
	<tr>
  <td colspan="4" id="tdID"><label style="font-size:12px;padding-bottom: 8px;color: #29ABE1 !important"><message:message code="product"/></label></td>
 </tr>
 	
	<tr>	
		<td nowrap id="tdID"><message:message code="debit"/></td>
		<td id="tdID">
			  <input type="text" style="width: 180px;text-transform: uppercase" autocomplete="off" size="25" 
			  onblur=" fnEnterAlphaNumber(event, this);fnClearProductDr()" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
			  maxlength="8" value="<%=glMappingsVb.getProductDr()%>" id="txtProductDr" name="productDr" class=" x-form-text x-form-field">
			  <img src="resources/themes/images/nav_screen_23.png" class="magimg" onclick="fnProducts('txtProductDr','txtProductDrDesc','<message:message code='productDebit' />',0)"/>
		</td>
		<td nowrap id="tdID"><message:message code="description" /></td>
		 <td id="tdID">
			<input type="text"  style="width: 375px;" autocomplete="off" size="25" 
			maxlength="45" readonly="readonly" value="<%=glMappingsVb.getProductDrDesc()%>" id="txtProductDrDesc" name="productDrDesc" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>
		<td nowrap id="tdID"><message:message code="credit"/></td>
		<td id="tdID">
			  <input type="text" style="width: 180px;text-transform: uppercase" autocomplete="off" size="25" 
			  onblur=" fnEnterAlphaNumber(event, this);fnClearProductCr()" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
			  maxlength="8" value="<%=glMappingsVb.getProductCr()%>" id="txtProductCr" name="productCr" class=" x-form-text x-form-field">
			  <img src="resources/themes/images/nav_screen_23.png" class="magimg" onclick="fnProducts('txtProductCr','txtProductCrDesc','<message:message code='productCredit' />',0)"/>
		</td>
		<td nowrap id="tdID"><message:message code="description" /></td>
		 <td id="tdID">
			<input type="text"  style="width: 375px;" autocomplete="off" size="25" 
			maxlength="45" readonly="readonly" value="<%=glMappingsVb.getProductCrDesc()%>" id="txtProductCrDesc" name="productCrDesc" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>
		<td colspan="6" id="tdID"><div id="hrcol"></div></td>
	</tr>
	<tr>
	<td nowrap id="tdID"><message:message code="oucOverride" /></td>
		 <td id="tdID">
			<input type="text" style="width: 180px;text-transform: uppercase" autocomplete="off" size="25" 
			onblur=" fnEnterAlphaNumber(event, this);fnClearOucOverride()" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
			maxlength="20" value="<%=glMappingsVb.getOucOverride()%>" id="txtOucOverride" name="oucOverride" class=" x-form-text x-form-field">
			<img src="resources/themes/images/nav_screen_23.png" id='imgtxtVisionOuc' class="magimg" onclick="fnVisionOuc('txtOucOverride','txtOucOverrideDesc','txtCountry','txtLeBook','<message:message code='oucOverride' />')"/>
	</td>
	<td nowrap id="tdID"><message:message code="description" /></td>
		 <td id="tdID">
			<input type="text"  style="width: 375px;" autocomplete="off" size="25" 
			maxlength="45" readonly="readonly" value="<%=glMappingsVb.getOucOverrideDesc()%>" id="txtOucOverrideDesc" name="oucOverrideDesc" class=" x-form-text x-form-field">
	</td>
	</tr>
	<tr>
	<td nowrap id="tdID"><message:message code="taxAllowable" /></td>
		 <td id="tdID">
			<input type="text" style="width: 180px;text-align:right;text-transform: uppercase" autocomplete="off" 
			size="25" onfocus="replaceingComma(event);" onblur="extractNumber(this,17,3,false);fnAddComma(this, 2);" 
			onkeypress="return blockNonNumbers(this, event, true, false);" onKeyUp="extractNumber(this,3,2,false);blockNonNumbers(this, event, true, false);addZeroDecimal(this)"
			maxlength="6" value="<%=glMappingsVb.getTaxAllowable()%>" id="txtTaxAllowable" name="taxAllowable" class=" x-form-text x-form-field">
	</td>
	</tr>
</table>
	<% if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length() > 0){
		if("F".equalsIgnoreCase(strSeverity)){%>
			<script>
			actionType = '<%=ValidationUtil.isValid(glMappingsVb.getPreviousActionType())? glMappingsVb.getPreviousActionType() : actionType%>';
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
				var limit = document.frmGlMappings.elements.length;
				for (i=0;i<limit;i++) {
					document.frmGlMappings.elements[i].disabled = true;
				}
			</script>
	<%}}%>
	<% if(!"Clear".equalsIgnoreCase(actionType) && ("S".equalsIgnoreCase(strSeverity))){%>
	<script type="text/javascript">
		disableKeyFields(true);
	</script>
	<% }%>
	<% if(!"Clear".equalsIgnoreCase(actionType) && !"Add".equalsIgnoreCase(actionType) && ("F".equalsIgnoreCase(strSeverity))){%>
	<script type="text/javascript">
		disableKeyFields(true);
	</script>
	<% }%>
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
							<% if (glMappingsVb.getMaker() != 0){%> <%=glMappingsVb.getMaker()%> 
							<input type="hidden" name="htxtmainverifier" value="<%=glMappingsVb.getMaker()%>"/><%}%>					
						</td>
						<td nowrap width="33.3%" style="padding-top:3px;padding-bottom:3px;">
							<b><message:message code="name"/>&nbsp;:&nbsp;&nbsp;</b>
							<% if (glMappingsVb.getMaker() != 0){%> <%=glMappingsVb.getMakerName()%> <%}%>
							<input type="hidden" name="makerName" value="<%=glMappingsVb.getMakerName()%>"/>
						</td>
						<td nowrap style="float: right;padding-top:3px;padding-bottom:3px; padding-right: 10px;">
							<div style="width:190px;text-align: left;">
								<b><message:message code="dateCreated"/>&nbsp;&nbsp;:&nbsp;&nbsp;</b>
								<%=glMappingsVb.getDateCreation()%>
								<input type="hidden" name="dateCreation" value="<%=glMappingsVb.getDateCreation()%>"/>
							</div>
						</td>
					</tr>
			</table>
			<table border="0"  cellpadding="0" cellspacing="0"  id="makerTable1" width="98%">
					<tr style="background-color: #C9D8EB;">
					<td nowrap width="43.3%" style="padding-left:10px;padding-top:3px;padding-bottom:3px;">
						<b><message:message code="verifier" />&nbsp;:&nbsp;&nbsp;</b>
						<%if (glMappingsVb.getVerifier() != 0){%> <%=glMappingsVb.getVerifier()%> 
						<input type="hidden" name="htxtmainverifier" value="<%=glMappingsVb.getVerifier()%>"/><%}%>					
					</td>
					<td nowrap width="33.3%" style="padding-top:3px;padding-bottom:3px;">
						<b><message:message code="name" />&nbsp;:&nbsp;&nbsp;</b>
						<% if (glMappingsVb.getVerifier() != 0){%> <%=glMappingsVb.getVerifierName()%> <%}%>
						<input type="hidden" name="verifierName" value="<%=glMappingsVb.getVerifierName()%>"/>
					</td>
					<td nowrap style="float: right;padding-top:3px;padding-bottom:3px; padding-right: 10px;">
						<div style="width:190px;text-align: left;">
							<b><message:message code="dateModified" />&nbsp;:&nbsp;&nbsp;</b>
							<%=glMappingsVb.getDateLastModified()%>
							<input type="hidden" name="dateLastModified" value="<%=glMappingsVb.getDateLastModified()%>"/>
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
		<div onclick="lightclose();" title="<message:message code="clickToClose"/>"style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
		<div id="show_hide" title="<message:message code="clickToMinimize"/>" style="margin-top:5px;cursor:pointer;" class="x-tool x-tool-toggle "></div>
		<span class="wowwindow-title"><message:message code="glMerge"/></span>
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