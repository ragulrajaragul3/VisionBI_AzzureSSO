<%@page import="com.vision.util.CommonUtils"%>
<%@page import="com.vision.util.ValidationUtil"%>
<%@page import="com.vision.vb.LeBookOffsetsVb"%>
<%@page import="com.vision.vb.LeBookOffsetsVb"%>
<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@include file="taglib_includes.jsp" %>
<%@include file="MagnifierFunction.jsp"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
 <%@page import="com.vision.util.Constants"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.wb.MenuWb"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.vb.LeBookVb"%>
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
  	int pageSize = 20;
  	HttpSession httpses       = request.getSession();
  	ArrayList<LeBookOffsetsVb> leBookOffsetsAC     = null;
  	String strMakerName       = "";
	String strVerifierName    = "";
	NumSubTabVb vObjNumTab   = null;
	LeBookVb leBookVb = null;
	ExceptionCode exceptionCode = null;
	ArrayList<NumSubTabVb> statusAC = null;
	ArrayList<NumSubTabVb> offsetTypeAC = null;
	ArrayList<NumSubTabVb> recordTypeAC = null;
	ArrayList<NumSubTabVb> accountTypeAC = null;
	ArrayList<AlphaSubTabVb> visionSbuAC = null;
	ArrayList<AlphaSubTabVb> lbAttributeAC1 = null;
	ArrayList<AlphaSubTabVb> lbAttributeAC2 = null;
	ArrayList<AlphaSubTabVb> lbAttributeAC3 = null;
	ArrayList<NumSubTabVb> monthEndConversionAC = null;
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
			monthEndConversionAC = (ArrayList) list.get(2);
			lbAttributeAC1 = (ArrayList) list.get(3);
			lbAttributeAC2 = (ArrayList) list.get(4);
			lbAttributeAC3 = (ArrayList) list.get(5);
			offsetTypeAC = (ArrayList) list.get(6);
			visionSbuAC = (ArrayList) list.get(7);
			recordTypeAC = (ArrayList) list.get(8);
		}
	}
	if("Clear".equalsIgnoreCase(actionType)){
		leBookVb = new LeBookVb();
		leBookOffsetsAC = new ArrayList();
		LeBookOffsetsVb lvOffsetsVb = new LeBookOffsetsVb();
		leBookOffsetsAC.add(lvOffsetsVb);
	}
	if(request.getAttribute("QueryResults") != null){
		List queryList = (ArrayList)request.getAttribute("QueryResults");
		actionType = (String)queryList.get(0);
		exceptionCode = (ExceptionCode)queryList.get(1);
		leBookVb = (LeBookVb)exceptionCode.getOtherInfo();
		if(exceptionCode.getErrorCode() == 1){
			strSeverity = "S";
			leBookOffsetsAC = (ArrayList)exceptionCode.getResponse();
		}else{
			strSeverity = "F";
			strResult = exceptionCode.getErrorMsg(); 
		}
		intRecCount = leBookOffsetsAC.size();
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
		leBookVb = (LeBookVb)exceptionCode.getOtherInfo();
		actionType = exceptionCode.getActionType();
		leBookOffsetsAC = (ArrayList)exceptionCode.getResponse();
		intRecCount = leBookOffsetsAC.size();
	}
	String strLastMove     = "";
	int intDisplaySize     = Constants.PAGE_DISPLAY_SIZE;
	int intPreviousCount   = 0;
	int intNextCount       = 0;
	long totalRows = leBookVb.getTotalRows();
	int index = (leBookVb.getInternalStatus()==0 ? 1: leBookVb.getInternalStatus());
	ResourceBundle rsb = CommonUtils.getResourceManger();
 	String displayMessage = (((index-1) * pageSize) +1)+"    "+ CommonUtils.getErrorMsg("to ",rsb) +"    "+ ((index * pageSize) > leBookVb.getTotalRows() ? leBookVb.getTotalRows() : (index * pageSize)) +"    "+ CommonUtils.getErrorMsg("of ",rsb) +"    "+ leBookVb.getTotalRows();
%>
<script type="text/javascript" src="js/jquery.dataTables.js"></script>
<script>
actionSeverity = '<%=strSeverity%>';
var dbStatus = '<%=leBookVb.getDbStatus()%>';
screenVerificationReqd = '<%=leBookVb.isVerificationRequired()%>';
actionType = '<%=actionType%>';
dynamicRowsSize = '<%=intRecCount == 0 ? 1: intRecCount%>';
mainMaker = '<%=leBookVb.getMaker()%>';
isSpecialScreen = true;
var intInitIndex = <%if(leBookOffsetsAC.size()<=0){%>0<%}else{%><%=leBookOffsetsAC.size() > intDisplaySize ? intDisplaySize : leBookOffsetsAC.size()-1 %><%}%>;
window.history.forward(-1);
function disableKeyFields(booleanValue){
	document.frmLeBook.txtCountry.disabled = booleanValue;
	document.frmLeBook.txtLeBook.disabled = booleanValue;
	document.frmLeBook.lstRecordIndicator.disabled = booleanValue;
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
			document.frmLeBook.txtCountry.value = updateRestCountry;
			document.frmLeBook.txtCountry.disabled = true;
			$("#imgCountry").removeAttr('onclick');
			$("#imgCountry").css('cursor','default');
		}
		if(stringHasValue(updateRestLeBook)){
			document.frmLeBook.txtLeBook.value = updateRestLeBook;
			document.frmLeBook.txtLeBook.disabled = true;
			$("#imgLeBook").removeAttr('onclick');
			$("#imgLeBook").css('cursor','default');
		}		
		if(stringHasValue(updateRestLegalVehicle)){
			document.frmLeBook.txtLegalVehicle.value = updateRestLegalVehicle;
			document.frmLeBook.txtLegalVehicle.disabled = true;
			$("#imgCountry").removeAttr('onclick');
			$("#imgCountry").css('cursor','default');
		}
		for( i=0;i <= intInitIndex; i++){
			if(stringHasValue(updateRestVisionSbu)){
				document.getElementById('lstVisionSbu'+i).value =  updateRestCountry;
				document.getElementById('lstVisionSbu'+i).disabled = true;
			}
			if(stringHasValue(updateRestAccountOfficer)){
				document.getElementById('txtAccountOfficer'+i).value = updateRestLeBook;
				document.getElementById('txtAccountOfficer'+i).disabled = true;
				$("#imgAccountOfficer"+i).removeAttr('onclick');
				$("#imgAccountOfficer"+i).css('cursor','default');
			}			
		}		
	}
}
function fnSubmitPP(){
	var output=document.getElementById('lightcontent').innerHTML;
	sessionStorage.setItem("popup",output);
	disableKeyFields(false);
	enableFormItems(false);
	document.frmLeBook.txtMainPageTotalRows.value = 0;
	document.frmLeBook.txtMainPageInternalStatus.value = 0;
	fnSubmitForm("queryLeBook.html","frmLeBook");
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
	queryString = $("#frmLeBook").serialize();
    if(ajx_req1){
	  	ajx_req1.abort();
   	}
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'queryPopupLeBook.html?',
	    data :queryString,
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
			 		    $('#lightcontent').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/></p>');
			      }
	 			}
		  });
}
function fnQuery(){
	$('#txtCountry').val($('#txtCountry').val().toUpperCase());	
	<%if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length()>0){%>
		sessionStorage.removeItem("popup");
		disableKeyFields(false);
		enableFormItems(false);
		$("#txtCsrfPreventionSalt").prop("disabled",false);
		fnSubmitForm("queryLeBook.html","frmLeBook");
		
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
function fnReview(){
	var country = document.getElementById('txtCountry').value;
	var leBook = document.getElementById('txtLeBook').value;
	var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
	var queryString='';
	queryString=queryString+'country='+country;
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
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'reviewLeBook.html?'+queryString,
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
	var country = document.getElementById('txtCountry').value;
	var leBook = document.getElementById('txtLeBook').value;
	var offsetType = document.getElementById('lstOffsetType'+intIndex).value;
	var queryString='';
	queryString=queryString+'country='+country;
	queryString=queryString+'&leBook='+leBook;
	queryString=queryString+'&offsetType='+offsetType;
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
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'reviewLeBookOffset.html?'+queryString,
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
	$("#txtCsrfPreventionSalt").prop("disabled",false);
	fnSubmitForm("clearLeBook.html","frmLeBook");
}
var array;
function fnValidate(operation){
	if(!stringHasValue(document.getElementById('txtCountry').value)){
		showAlert("<message:message code='country' javaScriptEscape='true' />", "<message:message code='alertPleaseEnterValueForCountry' javaScriptEscape='true' />", 'error', 'txtCountry');
		return false;
	}
	$('#txtCountry').val($('#txtCountry').val().toUpperCase());
	if(!stringHasValue(document.getElementById('txtLeBook').value)){
		showAlert("<message:message code='leBook' javaScriptEscape='true' />", "<message:message code='alertPleaseEnterValueForLEBook' javaScriptEscape='true' />", 'error', 'txtLeBook');		
		return false;
	}
	if(!stringHasValue(document.getElementById('txtLebDescription').value)){
		showAlert("<message:message code='description' javaScriptEscape='true' />", "<message:message code='alertLEBookDescription' javaScriptEscape='true' />", 'error', 'txtLebDescription');		
		return false;
	}
	if(!stringHasValue(document.getElementById('txtLegalVehicle').value)){
		showAlert("<message:message code='legalVehicle' javaScriptEscape='true' />", "<message:message code='alertPleaseEnterValueForLegalVehicle' javaScriptEscape='true' />", 'error', 'txtLegalVehicle');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtMappingSourceLeBook').value)){
		showAlert("<message:message code='mappingSourceLeBook' javaScriptEscape='true' />", "<message:message code='alertMappingSourceLEBook' javaScriptEscape='true' />", 'error', 'txtMappingSourceLeBook');		
		return false;
	}
	if(!stringHasValue(document.getElementById('txtMappingTargetLeBook').value)){
		showAlert("<message:message code='mappingTargetLEBook' javaScriptEscape='true' />", "<message:message code='alertMappingTargetLEBook' javaScriptEscape='true' />", 'error', 'txtMappingTargetLeBook');		
		return false;
	}
	if(document.getElementById('lstMonthEndConversion').value == '-1'){
		showAlert("<message:message code='monthEndConversion' javaScriptEscape='true' />", "<message:message code='alertMonthEndConversion' javaScriptEscape='true' />", 'error', 'lstMonthEndConversion');		
		return false;
	}
	if(!stringHasValue(document.getElementById('txtBookCcy').value)){
		showAlert("<message:message code='bookCCY' javaScriptEscape='true' />", "<message:message code='alertBookCCY' javaScriptEscape='true' />", 'error', 'txtBookCcy');
		return false;
	}
	$('#txtBookCcy').val($('#txtBookCcy').val().toUpperCase());
	if(!stringHasValue(document.getElementById('txtLocalCcy').value)){
		showAlert("<message:message code='localCcy' javaScriptEscape='true' />", "<message:message code='alertLocalCCY' javaScriptEscape='true' />", 'error', 'txtLocalCcy');		
		return false;
	}
	$('#txtLocalCcy').val($('#txtLocalCcy').val().toUpperCase());	
	if(!stringHasValue(document.getElementById('txtReportingCcy').value)){
		showAlert("<message:message code='reportingCCY' javaScriptEscape='true' />", "<message:message code='alertReportingCCY' javaScriptEscape='true' />", 'error', 'txtReportingCcy');		
		return false;
	}
	$('#txtReportingCcy').val($('#txtReportingCcy').val().toUpperCase());
	if(!stringHasValue(document.getElementById('txtLocalCcy2').value)){
		showAlert("<message:message code='localCCY2' javaScriptEscape='true' />", "<message:message code='alertLocalCCY2' javaScriptEscape='true' />", 'error', 'txtLocalCcy2');		
		return false;
	}
	$('#txtLocalCcy2').val($('#txtLocalCcy2').val().toUpperCase());
	if(document.getElementById('lstFinancialDataRequired').value == '-1'){
		showAlert("<message:message code='financialDataRequired' javaScriptEscape='true' />", "<message:message code='alertFinancialDataRequired' javaScriptEscape='true' />", 'error', 'lstFinancialDataRequired');		
		return false;
	}
	if(!stringHasValue(document.getElementById('txtDataLoad').value)){
		showAlert("<message:message code='dataLoad' javaScriptEscape='true' />", "<message:message code='alertDataLoad' javaScriptEscape='true' />", 'error', 'txtDataLoad');		
		return false;
	}
	if(!stringHasValue(document.getElementById('txtDefaultOuc').value)){
		showAlert("<message:message code='defaultOUC' javaScriptEscape='true' />", "<message:message code='alertDefaultOUC' javaScriptEscape='true' />", 'error', 'txtDefaultOuc');		
		return false;
	}
	if(!stringHasValue(document.getElementById('txtOucPrefix').value)){
		showAlert("<message:message code='oucPrefix' javaScriptEscape='true' />", "<message:message code='alertOUCPrefix' javaScriptEscape='true' />", 'error', 'txtOucPrefix');		
		return false;
	}
	$('#txtOucPrefix').val($('#txtOucPrefix').val().toUpperCase());
	if(!stringHasValue(document.getElementById('txtBsGlStart').value)){
		showAlert("<message:message code='bsGLStart' javaScriptEscape='true' />", "<message:message code='alertBSGLStart' javaScriptEscape='true' />", 'error', 'txtBsGlStart');		
		return false;
	}
	if(!stringHasValue(document.getElementById('txtBsGlEnd').value)){
		showAlert("<message:message code='bsGLEnd' javaScriptEscape='true' />", "<message:message code='alertBSGLEnd' javaScriptEscape='true' />", 'error', 'txtBsGlEnd');		
		return false;
	}
	if(!stringHasValue(document.getElementById('txtPlGlStart').value)){
		showAlert("<message:message code='plGlStart' javaScriptEscape='true' />", "<message:message code='alertPLGLStart' javaScriptEscape='true' />", 'error', 'txtPlGlStart');		
		return false;
	}
	if(!stringHasValue(document.getElementById('txtPlGlEnd').value)){
		showAlert("<message:message code='plGlEnd' javaScriptEscape='true' />", "<message:message code='alertPLGLEnd' javaScriptEscape='true' />", 'error', 'txtPlGlEnd');		
		return false;
	}
	if(!stringHasValue(document.getElementById('txtContGlStart').value)){
		showAlert("<message:message code='contingentGLStart' javaScriptEscape='true' />", "<message:message code='alertContingentGLStart' javaScriptEscape='true' />", 'error', 'txtContGlStart');		
		return false;
	}
	if(!stringHasValue(document.getElementById('txtContGlEnd').value)){
		showAlert("<message:message code='contingentGLEnd' javaScriptEscape='true' />", "<message:message code='alertContingentGLEnd' javaScriptEscape='true' />", 'error', 'txtContGlEnd');		
		return false;
	}
	if(!stringHasValue(document.getElementById('txtAssetPlStart').value)){
		showAlert("<message:message code='assetPLStart' javaScriptEscape='true' />", "<message:message code='alertAssetPLStart' javaScriptEscape='true' />", 'error', 'txtAssetPlStart');		
		return false;
	}
	if(!stringHasValue(document.getElementById('txtAssetPlEnd').value)){
		showAlert("<message:message code='assetPLEnd' javaScriptEscape='true' />", "<message:message code='alertAssetPLEnd' javaScriptEscape='true' />", 'error', 'txtAssetPlEnd');		
		return false;
	}
	if(!stringHasValue(document.getElementById('txtLiabilityPlStart').value)){
		showAlert("<message:message code='liabilityPLStart' javaScriptEscape='true' />", "<message:message code='alertLiabilityPLStart' javaScriptEscape='true' />", 'error', 'txtLiabilityPlStart');		
		return false;
	}
	if(!stringHasValue(document.getElementById('txtLiabilityPlEnd').value)){
		showAlert("<message:message code='liabilityPLEnd' javaScriptEscape='true' />", "<message:message code='alertLiabilityPLEnd' javaScriptEscape='true' />", 'error', 'txtLiabilityPlEnd');		
		return false;
	}
	if(!stringHasValue(document.getElementById('txtGenericAssetPlGl').value)){
		showAlert("<message:message code='genericAssetPLGL' javaScriptEscape='true' />", "<message:message code='alertGenericAssetPLGL' javaScriptEscape='true' />", 'error', 'txtGenericAssetPlGl');		
		return false;
	}
	if(!stringHasValue(document.getElementById('txtGenericLiabilityPlGl').value)){
		showAlert("<message:message code='genericLiabilityPLGL' javaScriptEscape='true' />", "<message:message code='alertGenericLiabilityPLGL' javaScriptEscape='true' />", 'error', 'txtGenericLiabilityPlGl');		
		return false;
	}
	if(!stringHasValue(document.getElementById('txtMinorityInterestPercent').value)){
		showAlert("<message:message code='minorityInterestPercent' javaScriptEscape='true' />", "<message:message code='alertMinorityInterestPercent' javaScriptEscape='true' />", 'error', 'txtMinorityInterestPercent');		
		return false;
	}
	if(!stringHasValue(document.getElementById('txtYtdPlGl').value)){
		showAlert("<message:message code='ytdPLGL' javaScriptEscape='true' />", "<message:message code='alertYtdPLGL' javaScriptEscape='true' />", 'error', 'txtYtdPlGl');		
		return false;
	}
	if(!stringHasValue(document.getElementById('txtYearEndYtdPlGl').value)){
		showAlert("<message:message code='yearEndYTDPLGL' javaScriptEscape='true' />", "<message:message code='alertYearEndYtdPLGL' javaScriptEscape='true' />", 'error', 'txtYearEndYtdPlGl');		
		return false;
	}
	if(document.getElementById('txtGenericOfficeAccount').checked && !stringHasValue(document.getElementById('txtOucStartPosition').value)){
		showAlert("<message:message code='oucstartPosition' javaScriptEscape='true' />", "<message:message code='alertOUCStartPosition' javaScriptEscape='true' />", 'error', 'txtOucStartPosition');		
		return false;
	}
	if(document.getElementById('txtGenericOfficeAccount').checked &&  !stringHasValue(document.getElementById('txtOucNumOfChar').value)){
		showAlert("<message:message code='oucNumOfChar' javaScriptEscape='true' />", "<message:message code='alertOUCNumOfChar' javaScriptEscape='true' />", 'error', 'txtOucNumOfChar');		
		return false;
	}
	if(document.getElementById('lstLebAttribute1').value == '-1'){
		showAlert("<message:message code='leBookAttribute1' javaScriptEscape='true' />", "<message:message code='alertLEBookAttribute1' javaScriptEscape='true' />", 'error', 'lstLebAttribute1');		
		return false;
	}
	if(document.getElementById('lstLebAttribute2').value == '-1'){
		showAlert("<message:message code='leBookAttribute2' javaScriptEscape='true' />", "<message:message code='alertLEBookAttribute2' javaScriptEscape='true' />", 'error', 'lstLebAttribute2');		
		return false;
	}
	if(document.getElementById('lstLebAttribute3').value == '-1'){
		showAlert("<message:message code='leBookAttribute3' javaScriptEscape='true' />", "<message:message code='alertLEBookAttribute3' javaScriptEscape='true' />", 'error', 'lstLebAttribute3');		
		return false;
	}
	if(document.getElementById('lstLebStatus').value == '-1'){
		document.getElementById('lstLebStatus').value = 0;
		$('#lstLebStatus').trigger("liszt:updated");
	}
	array= new Array();
	var flag = false;
	var intCount = document.frmLeBook.htxtoffset.value;
	for (intidx=0 ; intidx < intCount ; intidx++){
		if(document.getElementById("chk"+intidx).checked){
			flag = true;
			if(!fnDoValidate(intidx)){return false;};
			if(!fnValidateDynamicScreens(operation, pVerification,  currentMaker, 'lstLebOffsetStatus'+ intidx, "lstRecordIndicator"+ intidx, "htxtdatabasestatus"+ intidx, "txtMaker"+ intidx)){return false;};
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
			    content:"<message:message code='alertDoyouwantto' javaScriptEscape='true' /> "+content+"<message:message code='confirmLeBookLeBookOffsetRecords' javaScriptEscape='true' />"+"\n"+"<message:message code='alertClickYesProceed' javaScriptEscape='true' />",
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
			    content:"<message:message code='alertDoyouwantto' javaScriptEscape='true' /> "+"<message:message code='delete' javaScriptEscape='true' /> "+"<message:message code='confirmLeBookLeBookOffsetRecords' javaScriptEscape='true' />"+"\n"+"<message:message code='alertClickYesProceed' javaScriptEscape='true' />",
			    type: "confirm",
			    buttons: [{ value: "<message:message code='yes' javaScriptEscape='true' />" }, { value: "<message:message code='no' javaScriptEscape='true' />" }],
			    success: function (result) {
			        if (result == "<message:message code='yes' javaScriptEscape='true' />") {
			        	fnSubmitForm("deleteLeBook.html","frmLeBook");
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
	if(document.getElementById('lstVisionSbu'+ intidx).value == '-1'){
		showAlert("<message:message code='visionSBU' javaScriptEscape='true' />", "<message:message code='alertvisionSbu' javaScriptEscape='true' />", 'error', 'lstVisionSbu'+ intidx);		
		return false;
	}
	if(!stringHasValue(document.getElementById('txtAccountOfficer'+ intidx).value)){
		showAlert("<message:message code='accountOfficer' javaScriptEscape='true' />", "<message:message code='alertaccountOfficer' javaScriptEscape='true' />", 'error', 'txtAccountOfficer'+ intidx);
		return false;
	}
	if(!stringHasValue(document.getElementById('txtOfficeAccount'+ intidx).value)){
		showAlert("<message:message code='officeAccount' javaScriptEscape='true' />", "<message:message code='alertOfficeAccount' javaScriptEscape='true' />", 'error', 'txtOfficeAccount'+ intidx);
		return false;
	}    
	if(document.getElementById('lstRecordType'+ intidx).value == '-1'){
		showAlert("<message:message code='recordType' javaScriptEscape='true' />", "<message:message code='alertRecordType' javaScriptEscape='true' />", 'error', 'lstRecordType'+ intidx);		
		return false;
	}
    if (document.getElementById('lstLebOffsetStatus'+ intidx).value == -1){
    	document.getElementById('lstLebOffsetStatus'+ intidx).value = 0;
    	$('#lstLebOffsetStatus'+intidx).trigger("liszt:updated");
    }
	return true;
}
function fnAdd(){
	if(fnValidate('Add')){
		if(document.getElementById('lstLebStatus').value != 0){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertAdditionofonlyactiverecordisallowed' javaScriptEscape='true' />", 'error', 'lstLebStatus');
			return;
		}		
		fnSubmitForm("addLeBook.html","frmLeBook");
	}
}
function fnModify(){
	if(fnValidate('Modify')){
		if(dbStatus == 9 && document.getElementById('lstLebStatus').value == 9){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertCannotmodifyadeletedrecord' javaScriptEscape='true' />", 'error', 'lstLebStatus');			
			return false;
		}
		if(document.getElementById('lstRecordIndicator').value == 3){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertDeletePendingrecordscannotbemodified' javaScriptEscape='true' />", 'error', 'lstLebStatus');			
			return false;
		}
		if(document.getElementById('lstLebStatus').value == 9){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertDeleteStatuscannotbesetthroughModifyoption' javaScriptEscape='true' />", 'error', 'lstLebStatus');
			return false;
		}
		if ((!(dbStatus == 0)) && (!(document.getElementById('lstLebStatus').value == 0))){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertModifyallowedonlyforActiveRecord' javaScriptEscape='true' />", 'error', 'lstLebStatus');			
			return false;
		}
		if(document.getElementById('lstRecordIndicator').value == 2 && (document.getElementById('lstLebStatus').value == 1 
						|| document.getElementById('lstLebStatus').value == 9 || document.getElementById('lstLebStatus').value == 2)){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertOnlyactiverecordisallowedforAddPending' javaScriptEscape='true' />", 'error', 'lstLebStatus');			
			return false;
		}
		if(document.getElementById('lstRecordIndicator').value == 2 && document.getElementById('lstLebStatus').value !=0){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertOnlyactiverecordisallowedforAddPending' javaScriptEscape='true' />", 'error', 'lstLebStatus');			
			return false;
		}
		if(document.getElementById('lstRecordIndicator').value == -1 && document.getElementById('lstLebStatus').value != 0){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertAdditionofonlyactiverecordisallowed' javaScriptEscape='true' />", 'error', 'lstLebStatus');			
			return false;
		}		
		fnSubmitForm("modifyLeBook.html","frmLeBook");
	}
}
function fnDelete(){
	if(fnValidate('Delete')){
		if (dbStatus == 9){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertRecordhasalreadybeendeleted' javaScriptEscape='true' />", 'error', 'lstLebStatus');			
			return false;
		}
		fnSubmitForm("deleteLeBook.html","frmLeBook");
	}
}
function fnReject(){
	if(fnValidate('Reject')){
		fnSubmitForm("rejectLeBook.html","frmLeBook");
	}
}
function fnConfirmRejAppr(operation){
	if(operation == 'Reject')
		fnSubmitForm("rejectLeBook.html","frmLeBook");
	else
		fnSubmitForm("approveLeBook.html","frmLeBook");
}
function fnApprove(){
	if(fnValidate('Approve')){
		fnSubmitForm("approveLeBook.html","frmLeBook");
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
    var td16 = document.createElement('td');
    
    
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
    td8.align='center';
    td9.align='left';
    td10.align='center';
    td11.align='center';
    td12.align='center';
    td13.align='center';
    td14.align='center';
    td15.align='center';
    td16.align='center';
    
    td1.innerHTML="<input class=checkbox type=checkbox name='chk" + intIndex + "' id='chk" + intIndex + "' >";

    strInnerHtml = " <select class='chosen-select'  style='width:99%' name='lstOffsetType"+ intIndex + "' id='lstOffsetType"+ intIndex + "' onChange=\"fnChangedRecord('"+ intIndex +"',this);\" size=1>";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code="select" /></option>";
    <% for (NumSubTabVb frNumTab : offsetTypeAC){%>
	   	strInnerHtml = strInnerHtml + "<option value = '<%=frNumTab.getNumSubTab()%>' ><%=frNumTab.getDescription()%></option>";
     <%}%>
    strInnerHtml = strInnerHtml + " </select>";
	td2.innerHTML= strInnerHtml;

	td3.innerHTML = "<input class='x-form-text x-form-field' type='text' name='txtContractId"+ intIndex + "' id='txtContractId"+ intIndex + "' value='' style='width:95%;text-transform: uppercase;' size=180 maxlength=20 onkeyup='return fnEnterAlphaNumber(event, this);' onkeypress='return fnEnterAlphaNumber(event, this);' onBlur='fnEnterAlphaNumber(event, this);fnChangedRecord("+ intIndex +");'>"

	strInnerHtml = "<input class='x-form-text x-form-field' type='text' name='txtCustomerId"+ intIndex + "' id='txtCustomerId"+ intIndex + "' value='' style='width:80%;text-transform: uppercase;' size=150 maxlength=14 onkeyup='return fnEnterAlphaNumber(event, this);' onkeypress='return fnEnterAlphaNumber(event, this);' onBlur='fnEnterAlphaNumber(event, this);fnChangedRecord("+ intIndex +");'>"
	strInnerHtml = strInnerHtml +"&nbsp;<img src='images/nav_screen_23.png' class='magimg' id='imgCustomerId"+intIndex+"' onClick=\"fnCustomers('txtCustomerId"+ intIndex + "', '', 'txtCountry', 'txtLeBook', '<message:message code='customerId'/>')\" style='cursor:pointer;' >";
	td4.innerHTML= strInnerHtml;
	
    strInnerHtml = "<input class='x-form-text x-form-field' type='text' name='txtBsGl"+ intIndex + "' id='txtBsGl"+ intIndex + "' value='' style='width:71%' size=85 maxlength=12 onkeypress='return blockNonNumbers(this, event, false, false);' onBlur='fnOnlyInt(event, this);fnChangedRecord("+ intIndex +");'>";
    strInnerHtml = strInnerHtml +"&nbsp;<img src='images/nav_screen_23.png' class='magimg' id='imgBsGl"+intIndex+"' onClick=\"fnGlCodes('txtBsGl"+ intIndex + "', '', 'txtCountry', 'txtLeBook', '<message:message code='bsGl'/>')\" style='cursor:pointer;' >";
    td5.innerHTML= strInnerHtml;

    strInnerHtml = "<input class='x-form-text x-form-field' type='text' name='txtPlGl"+ intIndex + "' id='txtPlGl"+ intIndex + "' value='' style='width:71%' size=85 maxlength=12 onkeypress='return blockNonNumbers(this, event, false, false);' onBlur='fnOnlyInt(event, this);fnChangedRecord("+ intIndex +");'>";
    strInnerHtml = strInnerHtml +"&nbsp;<img src='images/nav_screen_23.png' class='magimg' id='imgPlGl"+intIndex+"' onClick=\"fnGlCodes('txtPlGl"+ intIndex + "', '', 'txtCountry', 'txtLeBook', '<message:message code='plGL'/>')\" style='cursor:pointer;' >";
    td6.innerHTML= strInnerHtml;

    strInnerHtml = "<input class='x-form-text x-form-field' type='text' name='txtVisionOuc"+ intIndex + "' id='txtVisionOuc"+ intIndex + "' value='' style='width:78%;text-transform: uppercase;' size=120 maxlength=10 onkeyup='return fnEnterAlphaNumber(event, this);' onkeypress='return fnEnterAlphaNumber(event, this);' onBlur='fnEnterAlphaNumber(event, this);fnChangedRecord("+ intIndex +");'>";
    strInnerHtml = strInnerHtml +"&nbsp;<img src='images/nav_screen_23.png' class='magimg' id='imgVisionOuc"+intIndex+"' onClick=\"fnVisionOuc('txtVisionOuc"+ intIndex + "', '', 'txtCountry', 'txtLeBook', '<message:message code='visionOUC'/>')\" style='cursor:pointer;' >";
    td7.innerHTML= strInnerHtml;

    strInnerHtml = "<select class='chosen-select'  style='width:100%' name='lstVisionSbu"+ intIndex + "' id='lstVisionSbu"+ intIndex + "' onChange=\"fnChangedRecord('"+ intIndex +"',this);\" size=1>";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code="select" /></option>";
    <% for (AlphaSubTabVb frAlphaTab : visionSbuAC){%>
	   	strInnerHtml = strInnerHtml + "<option value = '<%=frAlphaTab.getAlphaSubTab()%>' ><%=frAlphaTab.getDescription()%></option>";
     <%}%>
    strInnerHtml = strInnerHtml + " </select>";
	td8.innerHTML= strInnerHtml;


    strInnerHtml = "<input class='x-form-text x-form-field' type='text' name='txtAccountOfficer"+ intIndex + "' id='txtAccountOfficer"+ intIndex + "' value='' style='width:77%;text-transform:uppercase' size=150 maxlength=15 onKeyup='return fnEnterOnlyAlpha(event,this);' onkeypress='return fnEnterAlphaNumber(event,this);' onBlur='fnEnterAlphaNumber(event, this);fnChangedRecord("+ intIndex +");'>";
    strInnerHtml = strInnerHtml +"&nbsp;<img src='images/nav_screen_23.png' class='magimg' id='imgVisionOuc"+intIndex+"' onClick=\"fnAccountOfficer('txtAccountOfficer"+ intIndex + "', '', 'txtCountry', 'txtLeBook', '<message:message code='accountOfficer'/>')\" style='cursor:pointer;' >";
    td9.innerHTML= strInnerHtml;
    
	td10.innerHTML = "<input class='x-form-text x-form-field' type='text' name='txtOfficeAccount"+ intIndex + "' id='txtOfficeAccount"+ intIndex + "' value='' style='width:97%;text-transform: uppercase;' size=180 maxlength=20 onkeyup='return fnEnterAlphaNumber(event, this);' onkeypress='return fnEnterAlphaNumber(event, this);' onBlur='fnEnterAlphaNumber(event, this);fnChangedRecord("+ intIndex +");'>"	
    
    strInnerHtml = "<select class='chosen-select'  style='width:100%' name='lstRecordType"+ intIndex + "' id='lstRecordType"+ intIndex + "' onChange=\"fnChangedRecord('"+ intIndex +"',this);\" size=1>";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code="select" /></option>";
    <% for (NumSubTabVb frNumTab : recordTypeAC){%>
	   	strInnerHtml = strInnerHtml + "<option value = '<%=frNumTab.getNumSubTab()%>' ><%=frNumTab.getDescription()%></option>";
     <%}%>
    strInnerHtml = strInnerHtml + " </select>";
	td11.innerHTML= strInnerHtml;

	
    strInnerHtml = "<select class='chosen-select' style='width:100%' name='lstLebOffsetStatus"+ intIndex + "'  id='lstLebOffsetStatus"+ intIndex + "' onChange=\"fnChangedRecord('"+ intIndex +"',this);\" size=1>";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code="select" /></option>";
    <% for (int intidx = 0; intidx < statusAC.size(); intidx++){%>
    	<%NumSubTabVb frNumTab = (NumSubTabVb) statusAC.get(intidx);%>
	    	strInnerHtml = strInnerHtml + "<option value = '<%=frNumTab.getNumSubTab()%>' ><%=frNumTab.getDescription()%></option>";
     <%}%>
    strInnerHtml = strInnerHtml + " </select>";
    strInnerHtml = strInnerHtml + '<input  type="hidden" name="htxtnewflag' + intIndex + '" id="htxtnewflag' + intIndex + '" value="true">';
    strInnerHtml = strInnerHtml + "<input type='hidden' name='htxtdatabasestatus" + intIndex + "' id='htxtdatabasestatus" + intIndex + "' value='0' >";
    strInnerHtml = strInnerHtml + "<input type='hidden' name='htxtdatabaserecodindicator" + intIndex + "' id='htxtdatabaserecodindicator" + intIndex + "' value='-1' >";
	strInnerHtml = strInnerHtml + "<input type='hidden' name='htxtaddflag" + intIndex + "' id='htxtaddflag" + intIndex + "' value='-1' >";
	strInnerHtml = strInnerHtml + "<input type = hidden name = 'htxtrecordflag" + intIndex + "' id = 'htxtrecordflag" + intIndex + "'> ";
    strInnerHtml = strInnerHtml + "<input type = hidden name = 'htxtstatus" + intIndex + "' id = 'htxtstatus" + intIndex + "' value=-1> ";
    strInnerHtml = strInnerHtml + "<input type = hidden name = 'htxtMaker" + intIndex + "' id = 'htxtMaker" + intIndex + "'> ";
    strInnerHtml = strInnerHtml + "<input type = hidden name = 'htxtVerifier" + intIndex + "' id = 'htxtVerifier" + intIndex + "'> ";    
    strInnerHtml = strInnerHtml + "<input type = hidden name = 'htxtDateCreated" + intIndex + "' id = 'htxtDateCreated" + intIndex + "'> ";
    strInnerHtml = strInnerHtml + "<input type = hidden name = 'htxtDateLastModified" + intIndex + "' id = 'htxtDateLastModified" + intIndex + "'> ";    
    td12.innerHTML= strInnerHtml;
    
    strInnerHtml = "<select class='chosen-select'  style='width:100%' name='lstRecordIndicator"+ intIndex + "' id='lstRecordIndicator"+ intIndex + "' onChange=\"fnChangedRecord('"+ intIndex +"',this);\" size=1>";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code="select" /></option>";
    <% for (int intidx = 0; intidx < recordIndicatorAC.size(); intidx++){%>
    	<%NumSubTabVb frNumTab = (NumSubTabVb) recordIndicatorAC.get(intidx);%>
	    	strInnerHtml = strInnerHtml + "<option value = '<%=frNumTab.getNumSubTab()%>' ><%=frNumTab.getDescription()%></option>";
     <%}%>
    strInnerHtml = strInnerHtml + " </select>";
	td13.innerHTML= strInnerHtml;
	    //Maker
    td14.innerHTML= "<label type=text style='text-align:center;width: 150px;color:#000;' name='txtMaker" + intIndex + "' id='txtMaker" + intIndex + "'/>";
    //Verifier
    td15.innerHTML= "<label type=text style='text-align:center;width: 150px;color:#000;' name='txtVerifier" + intIndex + "' id='txtVerifier" + intIndex + "' />";
	if(enableA == true || enableA =="true"){
		td16.innerHTML=" <a  onClick='javascript:fnReviewView("+intIndex+");fnRevDrag();' style='cursor:hand;color:#4D6096;' href='#' name='Review"+intIndex+"'><message:message code='view' /></a>"; 
	}else{
    	td16.innerHTML= " <a  style='color: gray;'><message:message code='view' /></a>";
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
	e1.appendChild(td16);
	
	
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
			$('#gridtableID > tbody > tr#'+intIndex+'').append(td16);
		}else{
			tableObj.getElementsByTagName('tbody')[0].appendChild(e1);
		}
	}
 }
function fnClearLegalVehicle(){
	if(!stringHasValue(document.getElementById('txtLegalVehicle').value)){
		document.getElementById('txtLegalVehicleDescription').value = "";	
	}
}
function fnExtraRecAdder(Obj){
    elename = '';
	var intidx = 0
	var check = 0;
	var intCount = document.frmLeBook.htxtoffset.value;
	for (intidx=intCount-1 ; intidx < intCount ; intidx++){
		check = 0;
		if(!fnDoValidate(intidx)){return false;};
	}
	intidx = intidx + 1;
	addControls(intidx-1,false,true);
	document.frmLeBook.htxtoffset.value = intidx;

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
	var Obj =  document.getElementById('imgAddCtrl'+index);
	if(Obj.style) { Obj.style.cursor = "";}
	Obj.src='images/minus.gif';
	Obj.disabled=true;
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
	fnSubmitForm("queryLeBook.html","frmLeBook");
}
function enableFormItems(booleanValue){
	var limit = document.frmLeBook.elements.length;
	for (i=0;i<limit;i++) {
		document.frmLeBook.elements[i].disabled = booleanValue;
	}
	var intCount = document.frmLeBook.htxtoffset.value;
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
function fnCountryLeBookLocal(txtLeBook, txtDescription, title){
	var query = "SELECT COUNTRY, LE_BOOK, LEB_DESCRIPTION FROM LE_BOOK WHERE LEB_STATUS = 0";
	var leBook = document.getElementById(txtLeBook).value;
	if(stringHasValue(leBook)){
		query =  query+" AND LE_BOOK LIKE ___"+leBook+"---! ";
	}
	query = query + " ORDER BY COUNTRY, LE_BOOK";
	fnQueryString('',txtLeBook, txtDescription, "<message:message code='country'/>", "<message:message code='description'/>", "<message:message code='leBook'/>", title, query, 3);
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
		 "sScrollX": "99%",
		 "sScrollXInner": "182.8%",
		 "columns": [
                  { width: "2%" },
                  { width: "9%" },
                  { width: "8%" },
                  { width: "8%" },
                  { width: "6%" },
                  { width: "6%" },
                  { width: "8%" },
                  { width: "8%" },
                  { width: "9%" },
                  { width: "10%" },
                  { width: "10%" },
                  { width: "6%" },
                  { width: "8%" },
                  { width: "12%" },
                  { width: "8%" },
                  { width: "8%" }
              ]   
		    
	 });

	if($('#gridtableID_wrapper')){
		  gridTabH=$('#gridtableID_wrapper').height();
	 }	
	 	table.fnAdjustColumnSizing(false);
		var t = setTimeout(function () { table.fnAdjustColumnSizing(false);}, 100);
  
 		var dataH1=cenH - (mvH)+"px"; 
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

function createControls(intVal, profileAdd){
    for(intIndex = 0; intIndex < intVal; intIndex++){
           if(intIndex==0){
          	 addControls(intIndex,false,profileAdd);
         
          }else{
          	 var cls="row2";
               if(intIndex%2 ==0){
                   cls="row1";
               }
  			$('#gridtableID > tbody').append('<tr id="'+intIndex+'" class="'+cls+'"><td align="center">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td></tr>');
  			
          }
    }
}
</script>
<div id="mainDiv">
 <form method="POST" name="frmLeBook" id="frmLeBook">
	<input type="hidden" name="MainPageInternalStatus" id="txtMainPageInternalStatus" value="<%=leBookVb.getInternalStatus() %>"/>
	<input type="hidden" name="MainPageCurrentPage" id="txtMainPageCurrentPage" value="<%=leBookVb.getCurrentPage() %>"/>
	<input type="hidden" name="MainPageTotalRows" id="txtMainPageTotalRows" value="<%=leBookVb.getTotalRows() %>"/>
	<input type="hidden" name="txtRecodCount" value="<%=intRecCount%>"/>
	<input type="hidden" name="isPagination" id="isPagination" value="false"/>
	<input type= "hidden" name="htxtoffset" value="<%=intRecCount == 0 ? 1: intRecCount%>">
	<input type="hidden" id="txtPendingRecordsCount" value="<%= leBookVb.getPendingRecordsCount()%>"/>
	<input type="hidden" id="txtOffsetRecordsCount" value="<%= leBookVb.getOffsetRecordsCount()%>"/>
	<input type="hidden" name="maker" id="htxmainmaker" value="<%=leBookVb.getMaker()%>"/>
	<input type="hidden" name="verifier" id="htxmainverifier" value="<%=leBookVb.getVerifier()%>"/>
	<input type="hidden" name="dateLastModified" id="htxLastModified" value="<%=leBookVb.getDateLastModified()%>"/>
	<input type="hidden" name="dateCreation" id="htxCreation" value="<%=leBookVb.getDateCreation()%>"/>
	<input type="hidden" id="idPreviousActionType" name="previousActionType"/>	
	<input type="hidden" name="csrfPreventionSalt" id="txtCsrfPreventionSalt" value="<c:out value='${csrfPreventionSalt}'/>"/>
	<table width="100%" cellspacing="0" cellpadding="0" border="0" id="tableID">
		<tr>
		<td nowrap><message:message code="recordIndicator" /></td>
		<td>
	       <select class='chosen-select' name="recordIndicator" id="lstRecordIndicator" style="width:190px;">
	       <option selected value="-1"><message:message code="select" /></option>
				<% for (Ctr = 0; Ctr < recordIndicatorAC.size(); Ctr++){
				vObjNumTab = (NumSubTabVb) recordIndicatorAC.get(Ctr);
				if (leBookVb.getRecordIndicator()== vObjNumTab.getNumSubTab()){%>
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
				<select class='chosen-select' name="lebStatus" id="lstLebStatus" style="width:190px;">
				<option value="-1"><message:message code="select" /></option>
				<% for (NumSubTabVb numSubTabVb : statusAC){
				if (leBookVb.getLebStatus()== numSubTabVb.getNumSubTab()){%>
				<option Selected value = "<%=numSubTabVb.getNumSubTab()%>" >  <%=numSubTabVb.getDescription().trim()%></option>
				<%}else{%>
				<option value = "<%=numSubTabVb.getNumSubTab()%>" >  <%=numSubTabVb.getDescription().trim()%></option>
				<%}}%>
				</select>
		</td>
	</tr>
		<tr>
			<td id="tdID" nowrap><message:message code="country" />&nbsp;<span style="color:red;">*</span></td>
			<td id="tdID"> 
				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="country" style="width: 180px; text-transform: uppercase" 
				maxlength="2" id="txtCountry" value="<%=leBookVb.getCountry()%>" onkeyup="return fnEnterOnlyAlpha(event,this);" onkeypress="return fnEnterOnlyAlpha(event,this);" 
				onBlur="fnEnterOnlyAlpha(event, this);">
				<img src="images/nav_screen_23.png" class='magimg' id='imgCountry' onclick="fnCountryLocal('txtCountry', '','<message:message code='country' />')"/>
			</td>
			<td id="tdID" nowrap><message:message code="leBook" />&nbsp;<span style="color:red;">*</span></td>
			<td id="tdID">
				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="leBook" style="width: 180px;"
				maxlength="2" id="txtLeBook" value="<%=leBookVb.getLeBook()%>" onkeypress="return blockNonNumbers(this, event, false, false);" 
				onBlur="fnOnlyInt(event, this);">
			</td>
		</tr>
		<tr>
			<td id="tdID" nowrap><message:message code="description" /></td>
			<td id="tdID">
				<input class=" x-form-text x-form-field" type="text" maxlength="45"  autocomplete="off" name="lebDescription" style="width: 180px;"
				id="txtLebDescription" value="<%=leBookVb.getLebDescription()%>">
			</td>			
		</tr>
		<tr>
			<td id="tdID" nowrap><message:message code="legalVehicle" /></td>
			<td id="tdID">
				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="legalVehicle" style="width: 180px;"
				maxlength="5" id="txtLegalVehicle" value="<%=leBookVb.getLegalVehicle()%>" onkeypress="return blockNonNumbers(this, event, false, false);" 
				onBlur="fnOnlyInt(event, this);fnClearLegalVehicle()">
				<img src="images/nav_screen_23.png" class='magimg' id='imgLegalVehicle' onclick="fnLegalVehicle('txtLegalVehicle', 'txtLegalVehicleDescription', '<message:message code='legalVehicle' />')"/>
			</td>
			<td id="tdID" nowrap><message:message code="description" /></td>
			<td id="tdID">
				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="lvDescription" style="width: 180px;" readonly="readonly"
				id="txtLegalVehicleDescription" value="<%=leBookVb.getLegalVehicleDescription()%>">
			</td>			
		</tr>
		<tr>
			<td id="tdID" nowrap><message:message code="mappingSourceLeBook" /></td>
			<td id="tdID">
				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="mappingSourceLeBook" style="width: 180px;"
				maxlength="2" id="txtMappingSourceLeBook" value="<%=leBookVb.getMappingSourceLeBook()%>" onkeypress="return blockNonNumbers(this, event, false, false);" 
				onBlur="fnOnlyInt(event, this);">
				<img src="images/nav_screen_23.png" class='magimg' id='imgLeBook' onclick="fnCountryLeBookLocal('txtMappingSourceLeBook', '', '<message:message code='countryLEBook' />')"/>
			</td>
			<td id="tdID" nowrap><message:message code="mappingTargetLEBook" /></td>
			<td id="tdID">
				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="mappingTargetLeBook" style="width: 180px;"
				maxlength="2" id="txtMappingTargetLeBook" value="<%=leBookVb.getMappingTargetLeBook()%>" onkeypress="return blockNonNumbers(this, event, false, false);" 
				onBlur="fnOnlyInt(event, this);">
				<img src="images/nav_screen_23.png" class='magimg' id='imgLeBook' onclick="fnCountryLeBookLocal('txtMappingTargetLeBook', '', '<message:message code='countryLEBook' />')"/>
			</td>
			<td id="tdID" nowrap><message:message code="meConversion" /></td>
			<td id="tdID">
					<select class='chosen-select' name="monthEndConversion" id="lstMonthEndConversion" style="width:190px;">
					<option value="-1"><message:message code="select" /></option>
					<% for (NumSubTabVb numSubTabVb : monthEndConversionAC){
					if (leBookVb.getMonthEndConversion()== numSubTabVb.getNumSubTab()){%>
					<option Selected value = "<%=numSubTabVb.getNumSubTab()%>" >  <%=numSubTabVb.getDescription().trim()%></option>
					<%}else{%>
					<option value = "<%=numSubTabVb.getNumSubTab()%>" >  <%=numSubTabVb.getDescription().trim()%></option>
					<%}}%>
					</select>
		</tr>
		<tr>
			<td colspan="6" id="tdID"><hr id="hrcol"></td>
		</tr>
		<tr>
			<td id="tdID" nowrap><message:message code="bookCCY" /></td>
			<td id="tdID">
				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="bookCcy" style="width: 180px; text-transform: uppercase" 
				maxlength="3" id="txtBookCcy" value="<%=leBookVb.getBookCcy()%>" onkeyup="return fnEnterOnlyAlpha(event,this);" onkeypress="return fnEnterOnlyAlpha(event,this);" 
				onBlur="fnEnterOnlyAlpha(event, this);">
				<img src="images/nav_screen_23.png" class='magimg' style="cursor: pointer;" onclick="fnCurrency('txtBookCcy', '', '<message:message code='bookCCY' />')"/>
			</td>
			<td id="tdID" nowrap><message:message code="localCcy" /></td>
			<td id="tdID"> 
				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="localCcy" style="width: 180px; text-transform: uppercase" 
				maxlength="3" id="txtLocalCcy" value="<%=leBookVb.getLocalCcy()%>" onkeyup="return fnEnterOnlyAlpha(event,this);" onkeypress="return fnEnterOnlyAlpha(event,this);" 
				onBlur="fnEnterOnlyAlpha(event, this);">
				<img src="images/nav_screen_23.png" class='magimg' style="cursor: pointer;" onclick="fnCurrency('txtLocalCcy', '', '<message:message code='localCcy' />')"/>
			</td>
		</tr>
		<tr>
			<td id="tdID" nowrap><message:message code="reportingCCY" /></td>
			<td id="tdID">
				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="reportingCcy" style="width: 180px; text-transform: uppercase" 
				maxlength="3" id="txtReportingCcy" value="<%=leBookVb.getReportingCcy()%>" onkeyup="return fnEnterOnlyAlpha(event,this);" onkeypress="return fnEnterOnlyAlpha(event,this);" 
				onBlur="fnEnterOnlyAlpha(event, this);">
				<img src="images/nav_screen_23.png" class='magimg' style="cursor: pointer;" onclick="fnCurrency('txtReportingCcy', '', '<message:message code='reportingCCY' />')"/>
			</td>
			<td id="tdID" nowrap><message:message code="localCCY2" /></td>
			<td id="tdID"> 
				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="localCcy2" style="width: 180px; text-transform: uppercase" 
				maxlength="3" id="txtLocalCcy2" value="<%=leBookVb.getLocalCcy2()%>" onkeyup="return fnEnterOnlyAlpha(event,this);" onkeypress="return fnEnterOnlyAlpha(event,this);" 
				onBlur="fnEnterOnlyAlpha(event, this);">
				<img src="images/nav_screen_23.png" class='magimg' style="cursor: pointer;" onclick="fnCurrency('txtLocalCcy2', '', '<message:message code='localCCY2' />')"/>
			</td>
		</tr>
		<tr>
			<td id="tdID" nowrap><message:message code="financialDataRequired"/></td>
			<td id="tdID"> 
				 <select class='chosen-select' name="financialDataRequired" id="lstFinancialDataRequired" style="width:190px;" >
	              <option selected value="-1" ><message:message code="select" /></option>
	 	           <option  value = "Y" <%if("Y".equalsIgnoreCase(leBookVb.getFinancialDataRequired()) && "Clear".equalsIgnoreCase(actionType) != true){ %> selected <%} %> ><message:message code="yes" /></option>
			       <option value = "N" <%if("N".equalsIgnoreCase(leBookVb.getFinancialDataRequired()) && "Clear".equalsIgnoreCase(actionType) != true){ %> selected <%} %> ><message:message code="no" /></option>				
				 </select>
			</td>
			<td id="tdID" nowrap><message:message code="dataLoad" /></td>
			<td id="tdID"> 
				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="dataLoad" style="width: 180px; text-transform: uppercase" 
				maxlength="10" id="txtDataLoad" value="<%=leBookVb.getDataLoad()%>" onkeyup="return fnEnterAlphaNumber(event,this);" onkeypress="return fnEnterAlphaNumber(event,this);" 
				onBlur="fnEnterOnlyAlpha(event, this);">
			</td>
		</tr>
		<tr>
			<td colspan="6" id="tdID"><hr id="hrcol"></td>
		</tr>
		<tr>
			<td id="tdID" nowrap><message:message code="defaultOUC"/></td>
			<td id="tdID"> 
				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="defaultOuc" style="width: 180px; text-transform: uppercase" 
				maxlength="10" id="txtDefaultOuc" value="<%=leBookVb.getDefaultOuc()%>" onkeypress="return fnEnterAlphaNumber(event, this);" 
				onBlur="fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);">
				<img src="resources/themes/images/nav_screen_23.png" id='imgtxtVisionOuc' class="magimg" onclick="fnVisionOuc('txtDefaultOuc','','txtCountry','txtLeBook','<message:message code='visionOUC' />')"/>
			</td>
			<td id="tdID" nowrap><message:message code="oucPrefix" /></td>
			<td id="tdID"> 
				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="oucPrefix" style="width: 180px; text-transform: uppercase" 
				maxlength="2" id="txtOucPrefix" value="<%=leBookVb.getOucPrefix()%>" onkeyup="return fnEnterOnlyAlpha(event,this);" onkeypress="return fnEnterOnlyAlpha(event,this);" 
				onBlur="fnEnterAlphaNumber(event, this);">
			</td>
		</tr>
		<tr>
			<td colspan="6" id="tdID"><hr id="hrcol"></td>
		</tr>
		<tr>
			<td id="tdID" nowrap><message:message code="bsGLStart" /></td>
			<td id="tdID">
				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="bsGlStart" style="width: 180px;"
				maxlength="12" id="txtBsGlStart" value="<%=leBookVb.getBsGlStart()%>" onkeypress="return blockNonNumbers(this, event, false, false);" 
				onBlur="fnOnlyInt(event, this);">
			</td>
			<td id="tdID" nowrap><message:message code="bsGLEnd" /></td>
			<td id="tdID">
				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="bsGlEnd" style="width: 180px;"
				maxlength="12" id="txtBsGlEnd" value="<%=leBookVb.getBsGlEnd()%>" onkeypress="return blockNonNumbers(this, event, false, false);" 
				onBlur="fnOnlyInt(event, this);">
			</td>
		</tr>
		<tr>
			<td id="tdID" nowrap><message:message code="plGlStart" /></td>
			<td id="tdID">
				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="plGlStart" style="width: 180px;"
				maxlength="12" id="txtPlGlStart" value="<%=leBookVb.getPlGlStart()%>" onkeypress="return blockNonNumbers(this, event, false, false);" 
				onBlur="fnOnlyInt(event, this);">
			</td>
			<td id="tdID" nowrap><message:message code="plGlEnd" /></td>
			<td id="tdID">
				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="plGlEnd" style="width: 180px;"
				maxlength="12" id="txtPlGlEnd" value="<%=leBookVb.getPlGlEnd()%>" onkeypress="return blockNonNumbers(this, event, false, false);" 
				onBlur="fnOnlyInt(event, this);">
			</td>
		</tr>
		<tr>
			<td id="tdID" nowrap><message:message code="contingentGLStart" /></td>
			<td id="tdID">
				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="contGlStart" style="width: 180px;"
				maxlength="12" id="txtContGlStart" value="<%=leBookVb.getContGlStart()%>" onkeypress="return blockNonNumbers(this, event, false, false);" 
				onBlur="fnOnlyInt(event, this);">
			</td>
			<td id="tdID" nowrap><message:message code="contingentGLEnd" /></td>
			<td id="tdID">
				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="contGlEnd" style="width: 180px;"
				maxlength="12" id="txtContGlEnd" value="<%=leBookVb.getContGlEnd()%>" onkeypress="return blockNonNumbers(this, event, false, false);" 
				onBlur="fnOnlyInt(event, this);">
			</td>
		</tr>
		<tr>
			<td id="tdID" nowrap><message:message code="assetPLStart" /></td>
			<td id="tdID">
				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="assetPlStart" style="width: 180px;"
				maxlength="12" id="txtAssetPlStart" value="<%=leBookVb.getAssetPlStart()%>" onkeypress="return blockNonNumbers(this, event, false, false);" 
				onBlur="fnOnlyInt(event, this);">
			</td>
			<td id="tdID" nowrap><message:message code="assetPLEnd" /></td>
			<td id="tdID">
				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="assetPlEnd" style="width: 180px;"
				maxlength="12" id="txtAssetPlEnd" value="<%=leBookVb.getAssetPlEnd()%>" onkeypress="return blockNonNumbers(this, event, false, false);" 
				onBlur="fnOnlyInt(event, this);">
			</td>
		</tr>
		<tr>
			<td id="tdID" nowrap><message:message code="liabilityPLStart" /></td>
			<td id="tdID">
				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="liabilityPlStart" style="width: 180px;"
				maxlength="12" id="txtLiabilityPlStart" value="<%=leBookVb.getLiabilityPlStart()%>" onkeypress="return blockNonNumbers(this, event, false, false);" 
				onBlur="fnOnlyInt(event, this);">
			</td>
			<td id="tdID" nowrap><message:message code="liabilityPLEnd" /></td>
			<td id="tdID">
				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="liabilityPlEnd" style="width: 180px;"
				maxlength="12" id="txtLiabilityPlEnd" value="<%=leBookVb.getLiabilityPlEnd()%>" onkeypress="return blockNonNumbers(this, event, false, false);" 
				onBlur="fnOnlyInt(event, this);">
			</td>
		</tr>
		<tr>
			<td id="tdID" nowrap><message:message code="genericAssetPLGL" /></td>
			<td id="tdID">
				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="genericAssetPlGl" style="width: 180px;"
				maxlength="12" id="txtGenericAssetPlGl" value="<%=leBookVb.getGenericAssetPlGl()%>" onkeypress="return blockNonNumbers(this, event, false, false);" 
				onBlur="fnOnlyInt(event, this);">
			</td>
			<td id="tdID" nowrap><message:message code="genericLiabilityPLGL" /></td>
			<td id="tdID">
				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="genericLiabilityPlGl" style="width: 180px;"
				maxlength="12" id="txtGenericLiabilityPlGl" value="<%=leBookVb.getGenericLiabilityPlGl()%>" onkeypress="return blockNonNumbers(this, event, false, false);" 
				onBlur="fnOnlyInt(event, this);">
			</td>
			<td id="tdID" nowrap><message:message code="minorityInterestPercent" /></td>
			<td id="tdID">
				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="minorityInterestPercent" style="width: 180px;text-align:right"
				maxlength="8" id="txtMinorityInterestPercent" value="<%=leBookVb.getMinorityInterestPercent()%>" 
				onKeyPress="return blockNonNumbers(this, event, true, false);" onBlur="extractNumber(this,2,5,false);fnAddComma(this, 5);" onKeyUp="extractNumber(this,2,5,false);">
			</td>
		</tr>
		<tr>
			<td id="tdID" nowrap><message:message code="ytdPLGL" /></td>
			<td id="tdID">
				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="ytdPlGl" style="width: 180px;"
				maxlength="12" id="txtYtdPlGl" value="<%=leBookVb.getYtdPlGl()%>" onkeypress="return blockNonNumbers(this, event, false, false);" 
				onBlur="fnOnlyInt(event, this);">
			</td>
			<td id="tdID" nowrap><message:message code="yearEndYTDPLGL" /></td>
			<td id="tdID">
				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="yearEndYtdPlGl" style="width: 180px;"
				maxlength="12" id="txtYearEndYtdPlGl" value="<%=leBookVb.getYearEndYtdPlGl()%>" onkeypress="return blockNonNumbers(this, event, false, false);" 
				onBlur="fnOnlyInt(event, this);">
			</td>
			<td id="tdID" nowrap><message:message code="misYTDPLGL" /></td>
			<td id="tdID">
				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="miYtdPlGl" style="width: 180px;"
				maxlength="12" id="txtMiYtdPlGl" value="<%=leBookVb.getMiYtdPlGl()%>" onkeypress="return blockNonNumbers(this, event, false, false);" 
				onBlur="fnOnlyInt(event, this);">
			</td>
		</tr>
		<tr>
			<td id="tdID" nowrap><message:message code="genericOfficeAccount" /></td>
			<td id="tdID">
			<input type="checkbox" onClick="checkBoxDisableNo(this);" onChange="checkBoxDisableNo(this)" name="genericOfficeAccount" id="txtGenericOfficeAccount"
			 <%if("y".equalsIgnoreCase(leBookVb.getGenericOfficeAccount())){ %>checked="checked" value="Y"<%}%>>			
			</td>
			<td nowrap id="tdID"><message:message code="oucstartPosition"/></td>
			 <td id="tdID">
				<input type="text" style="width: 180px;text-transform: uppercase;text-align:right" autocomplete="off" size="25" 
				onblur="fnOnlyInt(event, this);" onkeypress="return blockNonNumbers(this, event, false, false);" 
				maxlength="2" value="<%=leBookVb.getOucStartPosition()%>" id="txtOucStartPosition" name="oucStartPosition" class=" x-form-text x-form-field">
			</td>
			<td nowrap id="tdID"><message:message code="oucNumOfChar"/></td>
			 <td id="tdID">
				<input type="text" style="width: 180px;text-transform: uppercase;text-align:right" autocomplete="off" size="25" 
				onblur="fnOnlyInt(event, this);" onkeypress="return blockNonNumbers(this, event, false, false);" 
				maxlength="2" value="<%=leBookVb.getOucNumOfChar()%>" id="txtOucNumOfChar" name="oucNumOfChar" class=" x-form-text x-form-field">
			</td>
		</tr>
		<tr>
			<td colspan="6" id="tdID"><hr id="hrcol"></td>
		</tr>
		<tr>
			<td id="tdID" nowrap><message:message code="leBookAttribute1" /></td>
			<td id="tdID">
				<select class='chosen-select' name="lebAttribute1" id="lstLebAttribute1" style="width:190px;">
				<option value="-1"><message:message code="select" /></option>
				<% for (AlphaSubTabVb alphaSubTabVb : lbAttributeAC1){
					if (leBookVb.getLebAttribute1().equalsIgnoreCase(alphaSubTabVb.getAlphaSubTab())){%>
						<option Selected value = "<%=alphaSubTabVb.getAlphaSubTab()%>" >  <%=alphaSubTabVb.getDescription().trim()%></option>
					<%}else{%>
						<option value = "<%=alphaSubTabVb.getAlphaSubTab()%>" >  <%=alphaSubTabVb.getDescription().trim()%></option>
					<%}}%>
				</select>
			</td>
			<td id="tdID" nowrap><message:message code="leBookAttribute2" /></td>
			<td id="tdID">
				<select class='chosen-select' name="lebAttribute2" id="lstLebAttribute2" style="width:190px;">
				<option value="-1"><message:message code="select" /></option>
				<% for (AlphaSubTabVb alphaSubTabVb : lbAttributeAC2){
					if (leBookVb.getLebAttribute2().equalsIgnoreCase(alphaSubTabVb.getAlphaSubTab())){%>
						<option Selected value = "<%=alphaSubTabVb.getAlphaSubTab()%>" >  <%=alphaSubTabVb.getDescription().trim()%></option>
					<%}else{%>
						<option value = "<%=alphaSubTabVb.getAlphaSubTab()%>" >  <%=alphaSubTabVb.getDescription().trim()%></option>
					<%}}%>
				</select>
			</td>
			<td id="tdID" nowrap><message:message code="leBookAttribute3" /></td>
			<td id="tdID">
				<select class='chosen-select' name="lebAttribute3" id="lstLebAttribute3" style="width:190px;">
				<option value="-1"><message:message code="select" /></option>
				<% for (AlphaSubTabVb alphaSubTabVb : lbAttributeAC3){
					if (leBookVb.getLebAttribute3().equalsIgnoreCase(alphaSubTabVb.getAlphaSubTab())){%>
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
					<th style="width:9%" class="ui-state-default" nowrap><message:message code="offsetType"/>&nbsp;<font color="#FF0000">*</font></th>
			        <th style="width:8%" class="ui-state-default" nowrap><message:message code="ContractId" /></th>
			        <th style="width:8%" class="ui-state-default" nowrap><message:message code="customerId" /></th>
			        <th style="width:6%" class="ui-state-default" nowrap><message:message code="bsGL" /></th>
			        <th style="width:6%" class="ui-state-default" nowrap><message:message code="plGL" /></th>
			        <th style="width:8%" class="ui-state-default" nowrap><message:message code="visionOUC" /></th>
			        <th style="width:8%" class="ui-state-default" nowrap><message:message code="visionSBU" /></th>
			        <th style="width:9%" class="ui-state-default" nowrap><message:message code="accountOfficer" /></th>
			        <th style="width:10%" class="ui-state-default" nowrap><message:message code="officeAccount" /></th>
			        <th style="width:10%" class="ui-state-default" nowrap><message:message code="recordType" /></th>
			        <th style="width:6%" class="ui-state-default" nowrap><message:message code="status" /></th>  
			        <th style="width:8%" class="ui-state-default" nowrap><message:message code="recordIndicator" /></th>
			        <th style="width:12%" class="ui-state-default" nowrap><message:message code="maker" /></th>
			        <th style="width:8%" class="ui-state-default" nowrap><message:message code="verifier" /></th>
			        <th style="width:8%" class="ui-state-default" nowrap><message:message code="review" /></th>
            </tr>
            </thead>
			<tbody></tbody>
		</table>
	<!-- </div> -->
<script>
<%if (actionType.equalsIgnoreCase("Clear") == false && leBookOffsetsAC.size() > 0 ){%>
	document.frmLeBook.htxtoffset.value = <%=leBookOffsetsAC.size()%>
	<%int intidx = 0;
	for(LeBookOffsetsVb leBookOffsetsVb : leBookOffsetsAC){
		if(intidx >0){ %> 
			<%-- changeAddImage('<%=intidx-1%>'); --%> 
		<%}%>
		<%if(leBookOffsetsVb.getRecordIndicator() == 1){
			if("S".equalsIgnoreCase(strSeverity) && !"QueryResults".equalsIgnoreCase(actionType)){%>
				addControls(<%=intidx%>,false,false);
			<%}else{%>
				addControls(<%=intidx%>,true,true);
			<%}%>
		<%}else{%>
			addControls(<%=intidx%>,false,true);
		<%}
			if (leBookOffsetsVb.isChecked()){ %>
        	document.getElementById("chk" + <%=intidx%>).checked = true;
         <%}%>
			document.getElementById("lstOffsetType"+<%=intidx%>).value = "<%=leBookOffsetsVb.getOffsetType() %>";			
			document.getElementById("txtAccountOfficer"+<%=intidx%>).value = "<%=leBookOffsetsVb.getAccountOfficer()%>";
			document.getElementById("txtOfficeAccount"+<%=intidx%>).value = "<%=leBookOffsetsVb.getOfficeAccount()%>";
			document.getElementById("txtContractId"+<%=intidx%>).value = "<%=leBookOffsetsVb.getContractId()%>";
			document.getElementById("txtCustomerId"+<%=intidx%>).value = "<%=leBookOffsetsVb.getCustomerId()%>";
			document.getElementById("txtBsGl"+<%=intidx%>).value = "<%=leBookOffsetsVb.getBsGl()%>";
			document.getElementById("txtPlGl"+<%=intidx%>).value = "<%=leBookOffsetsVb.getPlGl()%>";
			document.getElementById("txtVisionOuc"+<%=intidx%>).value = "<%=leBookOffsetsVb.getVisionOuc()%>";
			document.getElementById("lstVisionSbu"+<%=intidx%>).value = "<%=leBookOffsetsVb.getVisionSbu()%>";
			document.getElementById("lstRecordType"+<%=intidx%>).value = "<%=leBookOffsetsVb.getRecordType()%>";
			document.getElementById("lstLebOffsetStatus"+<%=intidx%>).value = "<%=leBookOffsetsVb.getLebOffsetStatus()%>";
			document.getElementById("htxtdatabasestatus"+<%=intidx%>).value = "<%=leBookOffsetsVb.getLebOffsetStatus()%>";
			document.getElementById("htxtnewflag" + <%=intidx%>).value="<%=leBookOffsetsVb.isNewRecord()%>";
            document.getElementById("lstRecordIndicator" + <%=intidx%>).value = "<%=leBookOffsetsVb.getRecordIndicator()%>";
     		document.getElementById("htxtdatabaserecodindicator" + <%=intidx%>).value="<%=leBookOffsetsVb.getRecordIndicator()%>";
     		document.getElementById("htxtDateLastModified"+<%=intidx%>).value = "<%=leBookOffsetsVb.getDateLastModified()%>";
     		document.getElementById("txtMaker" + <%=intidx%>).innerHTML = "<%=leBookOffsetsVb.getMaker()!=0?""+leBookOffsetsVb.getMaker():""%>";
     		document.getElementById("txtVerifier" + <%=intidx%>).innerHTML = "<%=leBookOffsetsVb.getVerifier()!=0?""+leBookOffsetsVb.getVerifier():""%>";
     		document.getElementById("htxtDateCreated"+<%=intidx%>).value = "<%=leBookOffsetsVb.getDateCreation()%>";
			document.getElementById("htxtMaker" + <%=intidx%>).value =  "<%=leBookOffsetsVb.getMaker()!=0?""+leBookOffsetsVb.getMaker():""%>";
			document.getElementById("htxtVerifier" + <%=intidx%>).value = "<%=leBookOffsetsVb.getVerifier()!=0?""+leBookOffsetsVb.getVerifier():""%>";		
	<%intidx++;
	}
	if(intRecCount < 20){
		for(intRecCount=intRecCount+1;intRecCount<21;intRecCount++){
		%>
		$('#gridtableID > tbody').append('<tr id="<%=intRecCount-1%>" <%if(intRecCount%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="center">&nbsp;</td><td align="left">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td></tr>');
	<%}}
}else {%>
	createControls(20, addProfile);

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
							<% if (leBookVb.getMaker() != 0){%> <%=leBookVb.getMaker()%> 
							<input type="hidden" name="htxtmainverifier" value="<%=leBookVb.getMaker()%>"/><%}%>					
						</td>
						<td nowrap width="33.3%" style="padding-top:3px;padding-bottom:3px;">
							<b><message:message code="name"/>&nbsp;:&nbsp;&nbsp;</b>
							<% if (leBookVb.getMaker() != 0){%> <%=leBookVb.getMakerName()%> <%}%>
							<input type="hidden" name="makerName" value="<%=leBookVb.getMakerName()%>"/>
						</td>
						<td nowrap style="float: right;padding-top:3px;padding-bottom:3px; padding-right: 10px;">
							<div style="width:190px;text-align: left;">
								<b><message:message code="dateCreated"/>&nbsp;&nbsp;:&nbsp;&nbsp;</b>
								<%=leBookVb.getDateCreation()%>
								<input type="hidden" name="dateCreation" value="<%=leBookVb.getDateCreation()%>"/>
							</div>
						</td>
					</tr>
			</table>
			<table border="0"  cellpadding="0" cellspacing="0"  id="makerTable1" width="98%">
					<tr style="background-color: #C9D8EB;">
					<td nowrap width="43.3%" style="padding-left:10px;padding-top:3px;padding-bottom:3px;">
						<b><message:message code="verifier" />&nbsp;:&nbsp;&nbsp;</b>
						<%if (leBookVb.getVerifier() != 0){%> <%=leBookVb.getVerifier()%> 
						<input type="hidden" name="htxtmainverifier" value="<%=leBookVb.getVerifier()%>"/><%}%>					
					</td>
					<td nowrap width="33.3%" style="padding-top:3px;padding-bottom:3px;">
						<b><message:message code="name" />&nbsp;:&nbsp;&nbsp;</b>
						<% if (leBookVb.getVerifier() != 0){%> <%=leBookVb.getVerifierName()%> <%}%>
						<input type="hidden" name="verifierName" value="<%=leBookVb.getVerifierName()%>"/>
					</td>
					<td nowrap style="float: right;padding-top:3px;padding-bottom:3px; padding-right: 10px;">
						<div style="width:190px;text-align: left;">
							<b><message:message code="dateModified" />&nbsp;:&nbsp;&nbsp;</b>
							<%=leBookVb.getDateLastModified()%>
							<input type="hidden" name="dateLastModified" value="<%=leBookVb.getDateLastModified()%>"/>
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
			actionType = '<%=leBookVb.getPreviousActionType()%>';
			showAlert("<message:message code='error' javaScriptEscape='true' />", "<%=strResult%>", 'error', '');
		</script>	
<%}else if("S".equalsIgnoreCase(strSeverity)){%>
		<script>
			document.frmLeBook.txtMainPageTotalRows.value = 0;
			showAlert("<message:message code='success' javaScriptEscape='true' />", "<%=strResult%>", '', '');
			enableFormItems(true);
			document.getElementById("divMakerVerifier").style.display='none';
		</script>
<%}}
if((leBookVb.getTotalRows() >= 0 && "S".equalsIgnoreCase(strSeverity) && !"Clear".equalsIgnoreCase(actionType)) || ("F".equalsIgnoreCase(strSeverity) && actionType!="Clear" && actionType!="Add")){ %>
<script type="text/javascript">
	disableKeyFields(true);
</script>
<%}%>
<script type="text/javascript">
	document.getElementById('idPreviousActionType').value = actionType;
</script>
	<div id="lightcontentreview" class="white_overlaycontentreview">
		<div class="wowwindow-controlbar">
			<div onclick="lightclosereview();" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
			<span class="wowwindow-title"><message:message code="leBook" />&nbsp;&nbsp; <message:message code='review' /></span>
		</div>
		<div class="slidingDivreview" style="display: block;background-color:#000;height:500px;width:560px;">
		</div>
	</div>
	<div id="fadecontentreview" class="black_overlaycontentreview"></div>
<div id="lightcontent" class="white_overlaycontent">
	<div class="wowwindow-controlbar">
		<div onclick="lightclose();" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
		<div id="show_hide" style="margin-top:5px;cursor:pointer;" class="x-tool x-tool-toggle "></div>
		<span class="wowwindow-title"><message:message code="leBook" />&nbsp;&nbsp; <message:message code="query" /></span>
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
