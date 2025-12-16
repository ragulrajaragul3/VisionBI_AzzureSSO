<%@page import="com.vision.vb.FrlMemoMappingsNewVb"%>
<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@page import="com.vision.util.ValidationUtil"%>
<%@include file="taglib_includes.jsp" %>
<%@page import="com.vision.util.CommonUtils"%>
<%@include file="MagnifierFunction.jsp"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@page import="com.vision.util.Constants"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.wb.MenuWb"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.vb.FinAdjRemapsVb"%>
<%@page import="com.vision.vb.VisionUsersVb"%>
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
  	ArrayList<FrlMemoMappingsNewVb> gridTableList  = new ArrayList<FrlMemoMappingsNewVb>();
 	String strMakerName       = "";
	String strVerifierName    = "";
	NumSubTabVb vObjNumTab   = null;
  	FinAdjRemapsVb finAdjRemapsVb = null;
  	ExceptionCode exceptionCode = null;
  	AlphaSubTabVb vObjAlphaTab = null;
	Boolean errorLable = false; 
	VisionUsersVb visionUsersVb = new VisionUsersVb();
	ArrayList<AlphaSubTabVb> arrListTables = null;
	ArrayList<AlphaSubTabVb> arrListCondition = new ArrayList<AlphaSubTabVb>();
	AlphaSubTabVb alphaSubTabVb = new AlphaSubTabVb();
	alphaSubTabVb.setAlphaSubTab("=");
	alphaSubTabVb.setDescription("=");
	arrListCondition.add(alphaSubTabVb);
	alphaSubTabVb = new AlphaSubTabVb();
	alphaSubTabVb.setAlphaSubTab("!=");
	alphaSubTabVb.setDescription("!=");
	arrListCondition.add(alphaSubTabVb);
	alphaSubTabVb = new AlphaSubTabVb();
	alphaSubTabVb.setAlphaSubTab("LIKE");
	alphaSubTabVb.setDescription("LIKE");
	arrListCondition.add(alphaSubTabVb);
	alphaSubTabVb = new AlphaSubTabVb();
	alphaSubTabVb.setAlphaSubTab(">=");
	alphaSubTabVb.setDescription(">=");
	arrListCondition.add(alphaSubTabVb);
	alphaSubTabVb = new AlphaSubTabVb();
	alphaSubTabVb.setAlphaSubTab("<=");
	alphaSubTabVb.setDescription("<=");
	arrListCondition.add(alphaSubTabVb);
	alphaSubTabVb = new AlphaSubTabVb();
	alphaSubTabVb.setAlphaSubTab("<");
	alphaSubTabVb.setDescription("<");
	arrListCondition.add(alphaSubTabVb);
	alphaSubTabVb = new AlphaSubTabVb();
	alphaSubTabVb.setAlphaSubTab(">");
	alphaSubTabVb.setDescription(">");
	arrListCondition.add(alphaSubTabVb);
	alphaSubTabVb = new AlphaSubTabVb();
	alphaSubTabVb.setAlphaSubTab("IN");
	alphaSubTabVb.setDescription("IN");
	arrListCondition.add(alphaSubTabVb);
	alphaSubTabVb = new AlphaSubTabVb();
	alphaSubTabVb.setAlphaSubTab("NOT IN");
	alphaSubTabVb.setDescription("NOT IN");
	arrListCondition.add(alphaSubTabVb);
	alphaSubTabVb = new AlphaSubTabVb();
	alphaSubTabVb.setAlphaSubTab("IS NULL");
	alphaSubTabVb.setDescription("IS NULL");
	arrListCondition.add(alphaSubTabVb);
	alphaSubTabVb = new AlphaSubTabVb();
	alphaSubTabVb.setAlphaSubTab("IS NOT NULL");
	alphaSubTabVb.setDescription("IS NOT NULL");
	arrListCondition.add(alphaSubTabVb);
	alphaSubTabVb = new AlphaSubTabVb();
	alphaSubTabVb.setAlphaSubTab("BETWEEN");
	alphaSubTabVb.setDescription("BETWEEN");
	arrListCondition.add(alphaSubTabVb);
	alphaSubTabVb = new AlphaSubTabVb();
	alphaSubTabVb.setAlphaSubTab("EXPRESSION");
	alphaSubTabVb.setDescription("EXPRESSION");
	arrListCondition.add(alphaSubTabVb);
	ArrayList<NumSubTabVb> arrListFrlMemoMappingStatus = null;
	ArrayList<NumSubTabVb> arrListRecordIndicator = null;
	ArrayList<NumSubTabVb> statusArrayC = null;
	ArrayList<NumSubTabVb> recordIArrayC = null;
	ArrayList<NumSubTabVb> faReasonCodeAC = null;
	ArrayList<AlphaSubTabVb> visionSbuAC = null;
	ArrayList<AlphaSubTabVb> postedStatusAC = null;
	String dbOwner = "Vision";
	int queryPopupLength = -1;
	if(session.getAttribute("userDetails")!=null)
		visionUsersVb = (VisionUsersVb)session.getAttribute("userDetails");
	if (session.getAttribute("QueryPopupResult") != null) {
		String listResult = (String) session.getAttribute("QueryPopupResult");
		queryPopupLength = Integer.parseInt(listResult);
	}
	if (httpses.getAttribute("pageLoadValues") != null) {
		List list = (ArrayList) httpses.getAttribute("pageLoadValues");
		if (list != null && list.size() > 0) {
			faReasonCodeAC = (ArrayList) list.get(0);
			statusArrayC = (ArrayList) list.get(1);
			recordIArrayC = (ArrayList) list.get(2);
			visionSbuAC = (ArrayList) list.get(3);
			postedStatusAC = (ArrayList) list.get(4);
			arrListFrlMemoMappingStatus = (ArrayList) list.get(5);
			arrListRecordIndicator = (ArrayList) list.get(6);
			arrListTables  = (ArrayList) list.get(7);
		}
	}
	if ("Clear".equalsIgnoreCase(actionType)) {
		finAdjRemapsVb = new FinAdjRemapsVb();
		gridTableList = new ArrayList();
		FrlMemoMappingsNewVb frlMemoMappingsNewVb = new FrlMemoMappingsNewVb();
		gridTableList.add(frlMemoMappingsNewVb);
	}
	if (request.getAttribute("ExceptionCode") != null) {
		exceptionCode = (ExceptionCode) request.getAttribute("ExceptionCode");
		strResult = exceptionCode.getErrorMsg();
		strResult = strResult.replace("'", "");
		strResult = strResult.replace('"', ' ');
		strResult = strResult.replaceAll("  ", "");
		strResult = strResult.trim();
		if (exceptionCode.getErrorCode() == 1) {
			strSeverity = "S";
		} else {
			strSeverity = "F";
			if (strResult.indexOf("]; ORA-") > 0)
				strResult = strResult.substring(0,strResult.indexOf("]; ORA-"));
		}
		finAdjRemapsVb = (FinAdjRemapsVb) exceptionCode.getOtherInfo();
		actionType = exceptionCode.getActionType();
		gridTableList = (ArrayList<FrlMemoMappingsNewVb>)finAdjRemapsVb.getFrlMemoMappingsNewVb();
		intRecCount = gridTableList.size();
	}
	if (request.getAttribute("QueryResults") != null) {
		List queryList = (ArrayList) request.getAttribute("QueryResults");
		actionType = (String) queryList.get(0);
		exceptionCode = (ExceptionCode) queryList.get(1);
		finAdjRemapsVb = (FinAdjRemapsVb) exceptionCode.getOtherInfo();
		gridTableList = (ArrayList) exceptionCode.getResponse();
		if(exceptionCode.getErrorCode() == 1){
			strSeverity = "S";
			gridTableList = (ArrayList)exceptionCode.getResponse();
		}else{
			strSeverity = "F";
			strResult = exceptionCode.getErrorMsg(); 
		}
		intRecCount = gridTableList.size();
	}
	String popup = "";
	String strLastMove     = "";
	int intDisplaySize     = Constants.PAGE_DISPLAY_SIZE;
	int intPreviousCount   = 0;
	int intNextCount       = 0;
	long totalRows = finAdjRemapsVb.getTotalRows();
	int index = (finAdjRemapsVb.getCurrentPage()==0 ? 1: finAdjRemapsVb.getCurrentPage());
	ResourceBundle rsb = CommonUtils.getResourceManger();
 	String displayMessage = (((index-1) * pageSize) +1)+"    "+ CommonUtils.getErrorMsg("to ",rsb) +"    "+ ((index * pageSize) > finAdjRemapsVb.getTotalRows() ? finAdjRemapsVb.getTotalRows() : (index * pageSize)) +"    "+ CommonUtils.getErrorMsg("of ",rsb) +"    "+ finAdjRemapsVb.getTotalRows();
%>
<script type="text/javascript" src="js/jquery.dataTables.js"></script>
<script>
var varDbOwner = '<%=dbOwner%>';
var dbStatus = '<%=finAdjRemapsVb.getDbStatus()%>';
var newRecord = '<%=finAdjRemapsVb.isNewRecord()%>';
status = <%=finAdjRemapsVb.getFinAdjRemapsStatus()%>;
oldStatus = dbStatus;
revEnable = <%=finAdjRemapsVb.isReviewEnable()%>;
screenVerificationReqd = '<%=finAdjRemapsVb.isVerificationRequired()%>';
actionType = '<%=actionType%>';
actionSeverity = 'S';
isSpecialTabScreen=true;
isRemapScreen = true;
recordMaker = '<%=finAdjRemapsVb.getMaker()%>';
recordIndicator = '<%=finAdjRemapsVb.getRecordIndicator()%>';
actionSeverity = '<%=strSeverity%>';
<%-- dynamicRowsSize = '<%=intRecCount == 0 ? 1: intRecCount%>'; --%>
var intInitIndex = <%if(gridTableList.size()<=0){%>0<%}else{%><%=gridTableList.size() > intDisplaySize ? intDisplaySize : gridTableList.size()-1 %><%}%>;
window.history.forward(-1);
function fnUpdateRestrication(){
	if(updateRestriction == "Y"){
		if(stringHasValue(updateRestCountry)){
			document.frmFinAdjRemaps.txtCountry.value = updateRestCountry;
			document.frmFinAdjRemaps.txtCountry.disabled = true;
			$("#imgCountry").removeAttr('onclick');
			$("#imgCountry").css('cursor','default');
		}
		if(stringHasValue(updateRestLeBook)){
			document.frmFinAdjRemaps.txtLeBook.value = updateRestLeBook;
			document.frmFinAdjRemaps.txtLeBook.disabled = true;
			$("#imgLeBook").removeAttr('onclick');
			$("#imgLeBook").css('cursor','default');
		}
		
	}
}
function disableKeyFields(disableValue){
	document.frmFinAdjRemaps.txtCountry.disabled = disableValue;
	document.frmFinAdjRemaps.txtLeBook.disabled = disableValue;	
	document.frmFinAdjRemaps.txtAdjReference.disabled = disableValue;
	document.frmFinAdjRemaps.lstPostedStatus.disabled = disableValue;
	document.frmFinAdjRemaps.lstRecordIndicator.disabled = disableValue;
	$('#lstRecordIndicator').trigger("liszt:updated");
	$('#lstPostedStatus').trigger("liszt:updated");
	if($('#txtMainPageTotalRows').val() > 0){
		for( i=0;i <= intInitIndex; i++){
			if($('#htxtnewflag'+i).val()!="true"){
				document.getElementById("txtFilterSequence"+i).disabled = disableValue;
				document.getElementById("lstRecordIndicator"+i).disabled = disableValue;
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
	document.frmFinAdjRemaps.txtMainPageTotalRows.value = 0;
	document.frmFinAdjRemaps.txtMainPageInternalStatus.value = 0;
	fnSubmitForm("queryFinAdjRemaps.html","frmFinAdjRemaps");
}
function fnClear(){
	$("#txtCsrfPreventionSalt").prop("disabled",false);
	fnSubmitForm("clearFinAdjRemaps.html","frmFinAdjRemaps");
}
function fnCopy(){
	document.getElementById('idPreviousActionType').value = 'Copy';
	if(document.getElementById("divMakerVerifier1")){
		document.getElementById("divMakerVerifier1").style.display='none';
	}
	fnSetProfile('<%=finAdjRemapsVb.getRecordIndicator() == -1 ? 0
					: finAdjRemapsVb.getRecordIndicator()%>','Copy','<%=finAdjRemapsVb.isVerificationRequired()%>','<%=finAdjRemapsVb.getMaker()%>',currentMaker, pAdd, pModify, pDelete, pInquiry, pVerification, actionSeverity);	
	disableKeyFields(false);
	fnUpdateRestrication();
}
var ajx_req1;
function fnQuery(){
	$("#txtCsrfPreventionSalt").prop("disabled",false);
	$('#txtCountry').val($('#txtCountry').val().toUpperCase());
	$('#txtAdjReference').val($('#txtAdjReference').val().toUpperCase());
	document.getElementById('lightcontentreview').style.display='none';
	document.getElementById('fadecontentreview').style.display='none';
	<%if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length()>0){%>
		sessionStorage.removeItem("popup");
		disableKeyFields(false);
		fnSubmitForm("queryFinAdjRemaps.html","frmFinAdjRemaps");	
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
		queryString = $("#frmFinAdjRemaps").serialize();
	    if(ajx_req1){
		  	ajx_req1.abort();
	   	}
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'queryPopupFinAdjRemaps.html?'+queryString,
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
function fnErrorRecord(){
	var country = '';
	var leBook = '';
	var adjReference = '';
	if(document.getElementById('txtAdjReference')){
		adjReference=document.getElementById('txtAdjReference').value;
	}
	if(document.getElementById('txtCountry')){
		country=document.getElementById('txtCountry').value;
	}
	if(document.getElementById('txtLeBook')){
		leBook=document.getElementById('txtLeBook').value;
	}
	var queryString='';
	queryString=queryString+'adjReference='+adjReference;
	queryString=queryString+'&country='+country;
	queryString=queryString+'&leBook='+leBook;
	     if(ajx_req1){
 	  	ajx_req1.abort();
    	}
 	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'finAdjRemapsValidationErrors.html?'+queryString,
 		 	 type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
 		 	 beforeSend: function (){
 	 	  		document.getElementById('lightcontentSelection').style.display='none';
 				document.getElementById('fadecontentSelection').style.display='none';	
      			showProgressBar();
   	  	     },complete: function (){
 	          	hideProgressBar();
 	        	document.getElementById('lightcontentSelection').style.display='block';
 				document.getElementById('fadecontentSelection').style.display='block';	
 				 $('#lightcontentSelection').css('width','55%');
				 $('#lightcontentSelection').css('left','24%');
			     $('body').append('<div id="commonOverlay"></div>');
  		     },
 		 	  success: function(output) {
 			 	 if(output!="" && output!="0"){
 				 	 $('#lightcontentSelection').html(output);
 				 }else{
 			 		 $('#fadecontentSelection').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/></p>');
 			      }
 	 			}
 		  });
}
function fnReview(){
	var country = document.getElementById('txtCountry').value;
	var leBook = document.getElementById('txtLeBook').value;
	var adjReference = document.getElementById('txtAdjReference').value;

	var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
	var queryString='';
	queryString=queryString+'adjReference='+adjReference;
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
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'reviewFinAdjRemaps.html?'+queryString,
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
	var filterSequence = document.getElementById('txtFilterSequence'+intIndex).value;	
	var country = document.getElementById('txtCountry').value;
	var leBook = document.getElementById('txtLeBook').value;
	var adjReference = document.getElementById('txtAdjReference').value;
	
	var queryString='';
	var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
	queryString=queryString+'adjReference='+adjReference;
	queryString=queryString+'&country='+country;
	queryString=queryString+'&leBook='+leBook;
	queryString=queryString+'&filterSequence='+filterSequence;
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
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'reviewFinAdjRemapsOffset.html?'+queryString,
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
	if ((document.getElementById('lstPostedStatus').value == 0 || document.getElementById('lstPostedStatus').value != 0) && operation == 'Add'){
		document.getElementById('lstPostedStatus').value = 'N';
	}
	if (document.getElementById('lstPostedStatus').value == '-1' && operation != 'Add'){
		showAlert("<message:message code='postedStatus' javaScriptEscape='true' />", "<message:message code='alertPostedStatus' javaScriptEscape='true' />", 'error', 'lstPostedStatus');
		return false;
	}
	if(document.getElementById('lstPostedStatus').value == 'Y'){
		showAlert("<message:message code='postedStatus' javaScriptEscape='true' />", "<message:message code='cannotSetPostedStatusToYesPosted' javaScriptEscape='true' />", 'error', 'lstPostedStatus');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtAdjReference').value)){
		showAlert("<message:message code='adjReference' javaScriptEscape='true' />", "<message:message code='alertAdjReference' javaScriptEscape='true' />", 'error', 'txtAdjReference');
		return false;
	}
	$('#txtAdjReference').val($('#txtAdjReference').val().toUpperCase());

	
	if(document.getElementById('lstFaReasonCode').value=='-1'){
		showAlert("<message:message code='faReasonCode' javaScriptEscape='true' />", "<message:message code='alertFaReasonCode' javaScriptEscape='true' />", "error", 'lstFaReasonCode');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtOriginatingOuc').value)){
		showAlert("<message:message code='originatingOUC' javaScriptEscape='true' />", "<message:message code='alertOriginatingOUC' javaScriptEscape='true' />", "error", 'txtOriginatingOuc');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtSupplement').value)){
		showAlert("<message:message code='supplement' javaScriptEscape='true' />", "<message:message code='alertSupplement' javaScriptEscape='true' />", "error", 'txtSupplement');
		return false;
	}
	if(document.getElementById('txtFinancialsHistory').checked == true){
		if(!stringHasValue(document.getElementById('txtYearMonthStart').value)){
			showAlert("<message:message code='yearMonthStart' javaScriptEscape='true' />", "<message:message code='alertYearMonthStart' javaScriptEscape='true' />", "error", 'txtYearMonthStart');
			return false;	
		}
		if(!stringHasValue(document.getElementById('txtYearMonthEnd').value)){
			showAlert("<message:message code='yearMonthEnd' javaScriptEscape='true' />", "<message:message code='alertYearMonthEnd' javaScriptEscape='true' />", "error", 'txtYearMonthEnd');
			return false;	
		}
	} 

	var tempStartYear = document.getElementById('txtYearMonthStart').value;
	var tempEndYear = document.getElementById('txtYearMonthEnd').value;
	var tempStartYearValidate = tempStartYear.substring(0,4);
	var tempStartMonthValidate = tempStartYear.substring(4,6);
	var tempEndYearValidate = tempEndYear.substring(0,4);
	var tempEndMonthValidate = tempEndYear.substring(4,6);
	var date = new Date();
	var currentYear = String(date.getFullYear());
	if(stringHasValue(tempStartYear)){
		if(document.getElementById('txtYearMonthStart').value.length<6){
			showAlert("<message:message code='yearMonthStart' javaScriptEscape='true' />", "<message:message code='alertLength' javaScriptEscape='true' />", "error", 'txtYearMonthStart');
			return false;
		}
		if(tempStartYearValidate < 1900 && tempStartYearValidate >2100){
			showAlert("<message:message code='yearMonthStart' javaScriptEscape='true' />", "<message:message code='alertPleaseEnterValidYea,YearMustBeWithin' javaScriptEscape='true' />", "error", 'txtYearMonthStart');
			return false;
		}
		if(parseInt(currentYear) < parseInt(tempStartYearValidate)){
			showAlert("<message:message code='yearMonthStart' javaScriptEscape='true' />", "<message:message code='alertCurrentYear' javaScriptEscape='true' />", "error", 'txtYearMonthStart');	
			return false;
		}
		
		if(parseInt(tempStartMonthValidate) > 12 || parseInt(tempStartMonthValidate) < 1 ){
			showAlert("<message:message code='yearMonthStart' javaScriptEscape='true' />", "<message:message code='alertMonthRange' javaScriptEscape='true' />", "error", 'txtYearMonthStart');
			return false;
		}
		if(parseInt(tempStartMonthValidate) != 1){
			showAlert("<message:message code='yearMonthStart' javaScriptEscape='true' />", "<message:message code='alertMonthMusbe' javaScriptEscape='true' /> 1" , "error", 'txtYearMonthStart');	
			return false;
		}
	}
	if(stringHasValue(tempEndYear)){
		if(document.getElementById('txtYearMonthEnd').value.length<6){
			showAlert("<message:message code='yearMonthEnd' javaScriptEscape='true' />", "<message:message code='alertLength' javaScriptEscape='true' />", "error", 'txtYearMonthEnd');
			return false;
		}
		if(tempEndYearValidate < 1900 && tempEndYearValidate >2100){
			showAlert("<message:message code='yearMonthEnd' javaScriptEscape='true' />", "<message:message code='alertPleaseEnterValidYea,YearMustBeWithin' javaScriptEscape='true' />", "error", 'txtYearMonthEnd');
			return false;
		}
		if(parseInt(currentYear) < parseInt(tempEndYearValidate)){
			showAlert("<message:message code='yearMonthEnd' javaScriptEscape='true' />", "<message:message code='alertCurrentYear' javaScriptEscape='true' />", "error", 'txtYearMonthEnd');	
			return false;
		}
		if(parseInt(tempEndMonthValidate) > 12 || parseInt(tempEndMonthValidate) < 1){
			showAlert("<message:message code='yearMonthEnd' javaScriptEscape='true' />", "<message:message code='alertMonthRange' javaScriptEscape='true' />", "error", 'txtYearMonthEnd');
			return false;
		}
		if(parseInt(tempEndMonthValidate) != 12){
			showAlert("<message:message code='yearMonthEnd' javaScriptEscape='true' />", "<message:message code='alertMonthMusbe' javaScriptEscape='true' /> 12", "error", 'txtYearMonthEnd');	
			return false;
		}
	}
	if(parseInt(tempEndYearValidate) < parseInt(tempStartYearValidate)){
		showAlert("<message:message code='yearMonthStart' javaScriptEscape='true' />", "<message:message code='alertStartEndDate' javaScriptEscape='true' />", "error", 'txtYearMonthStart');
		return false;
	}
	if((document.getElementById('txtFinancialsHistory').checked == true || document.getElementById('txtFinancialsDaily').checked == true) && stringHasValue(document.getElementById('txtRemapPoolCode').value)){
		showAlert("<message:message code='poolCode' javaScriptEscape='true' />", "<message:message code='alertPoolCodecannotsetwhenHistoryDailyFinancialhasbeenchosen' javaScriptEscape='true' />", "error", 'txtRemapPoolCode');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtRemapCustomerId').value) &&
			!stringHasValue(document.getElementById('txtRemapCustomerIdMgt').value) &&
			!stringHasValue(document.getElementById('txtRemapContractId').value) &&
			!stringHasValue(document.getElementById('txtRemapOfficeAccount').value) &&
			!stringHasValue(document.getElementById('txtRemapBsGl').value) &&
			!stringHasValue(document.getElementById('txtRemapPlGl').value) &&
			!stringHasValue(document.getElementById('txtRemapGlEnrichId').value) &&
			!stringHasValue(document.getElementById('txtRemapPoolCode').value) &&
			!stringHasValue(document.getElementById('txtRemapVisionOuc').value) &&
			!stringHasValue(document.getElementById('txtRemapAccountOfficer').value) &&
			!stringHasValue(document.getElementById('txtRemapCostCenter').value) &&
			!stringHasValue(document.getElementById('txtRemapFinancialAttribute1').value) &&
			!stringHasValue(document.getElementById('txtRemapFinancialAttribute2').value) &&
			!stringHasValue(document.getElementById('txtRemapFinancialAttribute3').value) &&
			(document.getElementById('lstRemapVisionSbu').value =='')){
			showAlert("<message:message code='remappedTo' javaScriptEscape='true' />", "<message:message code='alertRemappedTo' javaScriptEscape='true' />", "error", '');
			return false;
		}
	array= new Array();
	var flag = false;
	var intCount = document.frmFinAdjRemaps.htxtoffset.value;
	for (intidx=0 ; intidx < intCount ; intidx++){
		if(document.getElementById("chk"+intidx).checked){
			flag = true;
			if(!fnDoValidate(intidx)){return false;};
			if(!fnValidateDynamicScreens(operation, pVerification,  currentMaker, 'lstFrlMemoMapStatus'+ intidx, "lstRecordIndicator"+ intidx, "htxtdatabasestatus"+ intidx, "txtMaker"+ intidx)){return false;};
		}
		array.push(document.getElementById("txtFilterSequence" + intidx).value);
	}
	for(var i=0;i<array.length;i++){
		for(var j=i+1;j<array.length;j++){
			if(array[i]==array[j]){
				$.msgBox({
				    title:"<message:message code='sequence' javaScriptEscape='true' />",
				    content:"<message:message code='alertSequenceValueEnteredIsAlreadyPresentPleaseEnterValidValue' javaScriptEscape='true' />",
				    type:"error"
				});		
				return false;
			}
		}
	}
	if(operation == 'Reject' || operation == 'Authorize'){
		var content = '';
		if(operation == 'Reject'){
			content = "<message:message code='reject' javaScriptEscape='true' /> ";
		}else if(operation == 'Authorize'){
			content = "<message:message code='authorize' javaScriptEscape='true' /> ";
		}		
		if(!flag && document.getElementById("lstRecordIndicator").value == 0 && document.getElementById("txtPendingRecordsCount").value>0){
			showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertPleaseSelectAnyPendingSelectionsRecords' javaScriptEscape='true' /> "+content, 'error', '');
			return false;
		}
		if(operation == 'Authorize'){
			if((newRecord == false || newRecord == "false") && flag == true){
				showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertAuthorizeRemapHeader' javaScriptEscape='true' /> ", 'error', '');
				return false;
			} 
		}
		if(!flag && document.getElementById("txtPendingRecordsCount").value>0){
			$.msgBox({
			    title:"<message:message code='confirm' javaScriptEscape='true' />",
			    content:"<message:message code='alertDoyouwantto' javaScriptEscape='true' /> "+content+"<message:message code='alertFinAdjRemapsAllFinAdjRemapsSelectionRecords' javaScriptEscape='true' />"+"\n"+"<message:message code='alertClickYesProceed' javaScriptEscape='true' />",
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
			    content:"<message:message code='alertDoyouwantto' javaScriptEscape='true' /> "+"<message:message code='delete' javaScriptEscape='true' /> "+"<message:message code='alertFinAdjRemapsAllFinAdjRemapsSelectionRecords' javaScriptEscape='true' />"+"\n"+"<message:message code='alertClickYesProceed' javaScriptEscape='true' />",
			    type: "confirm",
			    buttons: [{ value: "<message:message code='yes' javaScriptEscape='true' />" }, { value: "<message:message code='no' javaScriptEscape='true' />" }],
			    success: function (result) {
			        if (result == "<message:message code='yes' javaScriptEscape='true' />") {
			        	fnSubmitForm("deleteFinAdjRemaps.html","frmFinAdjRemaps");
			        }
			    }
			});
			return;
		}
	}
	
	 if (document.getElementById("txtFinancialsDaily").checked != true) {
		 toggleLinkDaily(this);
     } 
	 if (document.getElementById("txtFinancialsHistory").checked != true) {
		 toggleLinkHistory(this);
     }
	 if (document.getElementById("txtFinancialsMonthly").checked != true) {
		 toggleLinkMonthly(this);  
     } 
	 if( stringHasValue(document.getElementById('txtHintMonthly').value) ||  stringHasValue(document.getElementById('txtHintDaily').value) || stringHasValue(document.getElementById('txtHintHistory').value ) ){ 
		 if(document.getElementById('txtFinFrmFilterStatus').value =='-1'){
				document.getElementById('txtFinFrmFilterStatus').value = '0';
		}
	 }
	return true;
}
function fnAdd(){
	if(fnValidate('Add')){
		fnSubmitForm("addFinAdjRemaps.html","frmFinAdjRemaps");
	}
}
function fnModify(){
	enableFormItems(false);
	disableKeyFields(false);
	if(fnValidate('Modify')){
		if(document.getElementById('lstRecordIndicator').value != 2){
			document.getElementById('lstRecordIndicator').value = 1;
			$('#lstRecordIndicator').trigger("liszt:updated");
		}
		if(document.getElementById('lstRecordIndicator').value == 3){
			showAlert("<message:message code='recordIndicator' javaScriptEscape='true' />", "<message:message code='alertDeletePendingrecordscannotbemodified' javaScriptEscape='true' />", "error", 'lstRecordIndicator');
		}
		if(document.getElementById('lstFinAdjRemapsStatus').value == 60){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertDeleteStatuscannotbesetthroughModifyoption' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstFinAdjRemapsStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstFinAdjRemapsStatus').focus(); }
			});
			return false;
		}
		<%int recordIndicator = finAdjRemapsVb.getRecordIndicator();%>
		if ((document.getElementById('lstRecordIndicator').value == 2 && recordIndicator==1)){
			showAlert("<message:message code='recordIndicator' javaScriptEscape='true' />", "<message:message code='alertInactivePending' javaScriptEscape='true' />", "error", 'lstRecordIndicator');
			return false;
		}
		if(document.getElementById('lstPostedStatus').value == "Y"){
			$.msgBox({
		    title:"<message:message code='confirm' javaScriptEscape='true' />",
		    content:"<message:message code='alertModifyPostedRecord' javaScriptEscape='true' />",
		    type: "confirm",
		    buttons: [{ value: "<message:message code='yes' javaScriptEscape='true' />" }, { value: "<message:message code='no' javaScriptEscape='true' />" }],
			    success: function (result) {
			        if (result == "<message:message code='yes' javaScriptEscape='true' />") {
			        	document.getElementById('lstPostedStatus').value='R';
			        	fnSubmitForm("modifyFinAdjRemaps.html","frmFinAdjRemaps");
			        }
			    }
			});
			return false;
		}	
		document.frmFinAdjRemaps.lstRecordIndicator.disabled = false;
		fnSubmitForm("modifyFinAdjRemaps.html","frmFinAdjRemaps");
 	}
}
function fnDelete(){
	if(fnValidate('Delete')){
		if (dbStatus == 9){
			$.msgBox({
			    title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertRecordhasalreadybeendeleted' javaScriptEscape='true' />",
			    type:"error"
			});			
			return false;
		}
		if(document.getElementById('lstPostedStatus').value == "Y")
		{
		$.msgBox({
	    title:"<message:message code='confirm' javaScriptEscape='true' />",
	    content:"<message:message code='alertModifyPostedRecord' javaScriptEscape='true' />",
	    type: "confirm",
	    buttons: [{ value: "<message:message code='yes' javaScriptEscape='true' />" }, { value: "<message:message code='no' javaScriptEscape='true' />" }],
	    success: function (result) {
	        if (result == "<message:message code='yes' javaScriptEscape='true' />") {
	        	document.getElementById('lstPostedStatus').value='N';
	        	fnSubmitForm("deleteFinAdjRemaps.html","frmFinAdjRemaps");
	        	}
	   	 	}
		});
			return false;	
		}
		fnSubmitForm("deleteFinAdjRemaps.html","frmFinAdjRemaps");
	}
}
function fnApproveAuth(){
	if(fnValidate('Authorize')){
		
		fnSubmitForm("approveFinAdjRemaps.html","frmFinAdjRemaps");
	}
}
function validate(){
	enableFormItems(false);
	disableKeyFields(false);
	$('#lstRecordIndicator').removeAttr('disabled');
	if(fnValidate()){
		fnSubmitForm("validateFinAdjRemaps.html","frmFinAdjRemaps");
	}
}
function fnReject(){
	if(fnValidate('Reject')){
		fnSubmitForm("rejectFinAdjRemaps.html","frmFinAdjRemaps");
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
	fnSubmitForm("queryFinAdjRemaps.html","frmFinAdjRemaps");
}
function fnClearCountry(){
	if(!stringHasValue(document.getElementById('txtCountry').value)){
		document.getElementById('txtLeBook').value = "";	
	}
}
function fnClearOrgOUC(){
	if(!stringHasValue($('#txtOriginatingOuc').val()))
		$('#txtOriginatingOucDesc').val("");
}
function fnAccountsLocal(txtRemapOfficeAccount, txtAccountName, txtCountry, txtLeBook,title){
	var remapOfficeAccount = document.getElementById(txtRemapOfficeAccount).value;
	var country = document.getElementById(txtCountry).value;
	var leBook = document.getElementById(txtLeBook).value;
	var query = "SELECT ACCOUNT_NO, ACCOUNT_NAME AS DESCRIPTION FROM ACCOUNTS WHERE ACCOUNT_STATUS = 0 AND ACCOUNT_INDICATOR IN ('I','N')";
	if(stringHasValue(leBook)){
		query =  query+" AND LE_BOOK = ___"+leBook+"--- ";
	} 
	if(stringHasValue(country)){
		query =  query+" AND COUNTRY = ___"+country+"--- "; 
	}
	if(stringHasValue(remapOfficeAccount)){
		query =  query+" AND ACCOUNT_NO LIKE ___"+remapOfficeAccount+"---! ";
	}
	query = query + " ORDER BY ACCOUNT_NO";
	fnQueryString(txtRemapOfficeAccount, '' , txtAccountName, "<message:message code='accountNo'/>", "<message:message code='accountName'/>", '', title, query, 0,"ACCOUNT_NAME");	
}
function fnContractIdLocal(txtRemapContractId, txtAccountName, txtCountry, txtLeBook, title ){
	var remapContractId = document.getElementById(txtRemapContractId).value;
	var country = document.getElementById(txtCountry).value;
	var leBook = document.getElementById(txtLeBook).value;
	var query = "SELECT ACCOUNT_NO, ACCOUNT_NAME AS DESCRIPTION FROM ACCOUNTS WHERE ACCOUNT_STATUS = 0 AND ACCOUNT_INDICATOR NOT IN ('I','N') ";
	if(stringHasValue(leBook)){
		query =  query+" AND LE_BOOK = ___"+leBook+"--- ";
	} 
	if(stringHasValue(country)){
		query =  query+" AND COUNTRY = ___"+country+"--- "; 
	}
	if(stringHasValue(remapContractId)){
		query =  query+" AND ACCOUNT_NO LIKE ___"+remapContractId+"---! ";
	}
	query = query + " ORDER BY ACCOUNT_NO";
	fnQueryString(txtRemapContractId, '', txtAccountName, "<message:message code='accountNo'/>", "<message:message code='accountName'/>", '', title, query, 0,"ACCOUNT_NAME");
}
function fnConfirmRejAppr(operation){
	if(operation == 'Reject')
		fnSubmitForm("rejectFinAdjRemaps.html","frmFinAdjRemaps");
	else
		fnSubmitForm("approveFinAdjRemaps.html","frmFinAdjRemaps");
}
function enableFormItems(booleanValue){
	var limit = document.frmFinAdjRemaps.elements.length;
	for (i=0;i<limit;i++) {
		document.frmFinAdjRemaps.elements[i].disabled = booleanValue;
	}
	var intCount = document.frmFinAdjRemaps.htxtoffset.value;
}
function fnDoValidate(intidx){
	if(!stringHasValue(document.getElementById('txtFilterSequence'+ intidx).value)){
		showAlert("<message:message code='sequence' javaScriptEscape='true' />", "<message:message code='alertPleaseEnterValueForSequence' javaScriptEscape='true' />", 'error', 'txtFilterSequence'+ intidx);		
		return false;
	}
    if (document.getElementById('lstFrlMemoMapStatus'+ intidx).value == -1 ||document.getElementById("lstFrlMemoMapStatus" + intidx).value == null){
    	document.getElementById('lstFrlMemoMapStatus'+ intidx).value = 0;
    	 $('#lstFrlMemoMapStatus'+intidx).trigger("liszt:updated");
    }
	
	return true;
}
function fnChangedRecord(intRecordno) {
	document.getElementById("chk"+intRecordno).checked = true;
}
/* function  fnFilterColumn(txtFilterTableNew, index ,title){
    if (document.getElementById('lstFilterTable'+index).value == '-1'){
    	showAlert("<message:message code='filterTable' javaScriptEscape='true' />", "<message:message code='alertPleaseSelectValuefor' javaScriptEscape='true' /> <message:message code='filterTable' javaScriptEscape='true' />", 'error', "lstFilterTable"+ index);
		return false;
    }
    var filterTable =  document.getElementById('lstFilterTable'+index).value;
    var filterColumn =  document.getElementById('txtFilterColumn'+index).value;
	var query = "SELECT COLUMN_NAME, REPLACE( INITCAP(COLUMN_NAME), '_', ' ' )  DESCTPTION FROM ALL_TAB_COLS WHERE TABLE_NAME = '"+filterTable+"' AND OWNER = '"+varDbOwner+"' AND (COLUMN_NAME NOT LIKE ____NT' AND COLUMN_NAME NOT LIKE ____AT'  AND COLUMN_NAME NOT LIKE ____STATUS') AND COLUMN_NAME NOT IN ('INTERNAL_STATUS', 'MAKER', 'VERIFIER', 'RECORD_INDICATOR', 'DATE_CREATION', 'DATE_LAST_MODIFIED') ";
	
	if("FIN_HEADERS"==filterTable){
		query = " select t1.* from "+
			" (select column_name, REPLACE( INITCAP(COLUMN_NAME), '_', ' ' ) DESCTPTION  from ALL_TAB_COLS where table_name = 'FIN_DLY_HEADERS' "+
			" intersect "+
			" select column_name, REPLACE( INITCAP(COLUMN_NAME), '_', ' ' ) DESCTPTION  from ALL_TAB_COLS where table_name = 'FIN_MTH_BALANCES' "+
			" intersect "+
			" select column_name, REPLACE( INITCAP(COLUMN_NAME), '_', ' ' ) DESCTPTION  from ALL_TAB_COLS where table_name = 'FIN_HISTORY_HEADERS' "+
			" AND (COLUMN_NAME NOT LIKE ____NT' AND COLUMN_NAME NOT LIKE ____AT'  AND COLUMN_NAME NOT LIKE ____STATUS') AND COLUMN_NAME NOT IN ('INTERNAL_STATUS', 'MAKER', 'VERIFIER', 'RECORD_INDICATOR', 'DATE_CREATION', 'DATE_LAST_MODIFIED')) t1, "+
			" ALL_TAB_COLS t2 where t2.owner = '"+varDbOwner+"' and  t2.table_name = 'FIN_DLY_HEADERS' "+
			" and t1.column_name = t2.column_name "+
			" order by t2.column_id "
	}
	if(stringHasValue(filterColumn) && "FIN_HEADERS"!=filterTable){
		query =  query+" AND COLUMN_NAME LIKE ___"+filterColumn+"---!";
	}
	fnQueryString(txtFilterTableNew,'', '', "<message:message code='filterColumn'/>", "<message:message code='description'/>", '', title, query, 0,'COLUMN_NAME');
} */
function  fnFilterColumn(txtFilterTableNew, index ,title){
    if (document.getElementById('lstFilterTable'+index).value == '-1'){
    	showAlert("<message:message code='filterTable' javaScriptEscape='true' />", "<message:message code='alertPleaseSelectValuefor' javaScriptEscape='true' /> <message:message code='filterTable' javaScriptEscape='true' />", 'error', "lstFilterTable"+ index);
		return false;
    }
    var filterTable =  document.getElementById('lstFilterTable'+index).value;
    var filterColumn =  document.getElementById('txtFilterColumn'+index).value;
	/* var query = "SELECT COLUMN_NAME, REPLACE( INITCAP(COLUMN_NAME), '_', ' ' )  DESCTPTION FROM ALL_TAB_COLS WHERE TABLE_NAME = '"+filterTable+"' AND OWNER = '"+varDbOwner+"' AND (COLUMN_NAME NOT LIKE ____NT' AND COLUMN_NAME NOT LIKE ____AT'  AND COLUMN_NAME NOT LIKE ____STATUS') AND COLUMN_NAME NOT IN ('INTERNAL_STATUS', 'MAKER', 'VERIFIER', 'RECORD_INDICATOR', 'DATE_CREATION', 'DATE_LAST_MODIFIED') ";
	 */
	 var query = "	Select Upper(LTrim(RTrim(COLUMN_NAME))) COLUMN_NAME, REPLACE( dbo.InitCap(COLUMN_NAME), '_', ' ' ) DESCTPTION "+
	 "FROM information_schema.columns WHERE TABLE_NAME = '"+filterTable+"' AND TABLE_CATALOG = '"+varDbOwner+"' "+
	 " AND (COLUMN_NAME NOT LIKE ____NT' AND COLUMN_NAME NOT LIKE ____AT' AND COLUMN_NAME NOT LIKE ____STATUS')"+
	 " AND COLUMN_NAME NOT IN ('INTERNAL_STATUS', 'MAKER', 'VERIFIER', 'RECORD_INDICATOR', 'DATE_CREATION', 'DATE_LAST_MODIFIED') order by column_name ";

	if("FIN_HEADERS"==filterTable){
		/* query = " select t1.* from "+
			" (select column_name, REPLACE( INITCAP(COLUMN_NAME), '_', ' ' ) DESCTPTION  from ALL_TAB_COLS where table_name = 'FIN_DLY_HEADERS' "+
			" intersect "+
			" select column_name, REPLACE( INITCAP(COLUMN_NAME), '_', ' ' ) DESCTPTION  from ALL_TAB_COLS where table_name = 'FIN_MTH_BALANCES' "+
			" intersect "+
			" select column_name, REPLACE( INITCAP(COLUMN_NAME), '_', ' ' ) DESCTPTION  from ALL_TAB_COLS where table_name = 'FIN_HISTORY_HEADERS' "+
			" AND (COLUMN_NAME NOT LIKE ____NT' AND COLUMN_NAME NOT LIKE ____AT' 
			AND COLUMN_NAME NOT LIKE ____STATUS') AND COLUMN_NAME NOT IN
			('INTERNAL_STATUS', 'MAKER', 'VERIFIER', 'RECORD_INDICATOR', 'DATE_CREATION', 'DATE_LAST_MODIFIED')) t1, "+
			" ALL_TAB_COLS t2 where t2.owner = '"+varDbOwner+"' and  t2.table_name = 'FIN_DLY_HEADERS' "+
			" and t1.column_name = t2.column_name "+
			" order by t2.column_id " */
			query = " select t1.* from "+
			" (select Upper(LTrim(RTrim(COLUMN_NAME))) COLUMN_NAME, REPLACE( dbo.InitCap(COLUMN_NAME), '_', ' ' ) DESCTPTION FROM information_schema.columns WHERE TABLE_NAME = 'FIN_DLY_HEADERS' "+
			" intersect "+
			" Select Upper(LTrim(RTrim(COLUMN_NAME))) COLUMN_NAME, REPLACE( dbo.InitCap(COLUMN_NAME), '_', ' ' ) DESCTPTION FROM information_schema.columns WHERE TABLE_NAME = 'FIN_MTH_BALANCES' "+
			" intersect "+
			" Select Upper(LTrim(RTrim(COLUMN_NAME))) COLUMN_NAME, REPLACE( dbo.InitCap(COLUMN_NAME), '_', ' ' ) DESCTPTION FROM information_schema.columns WHERE TABLE_NAME = 'FIN_HISTORY_HEADERS' "+
			" AND (COLUMN_NAME NOT LIKE ____NT' AND COLUMN_NAME NOT LIKE ____AT'  AND COLUMN_NAME NOT LIKE ____STATUS') AND COLUMN_NAME NOT IN ('INTERNAL_STATUS', 'MAKER', 'VERIFIER', 'RECORD_INDICATOR', 'DATE_CREATION', 'DATE_LAST_MODIFIED')) t1, "+
			" information_schema.columns t2 where t2.TABLE_CATALOG = '"+varDbOwner+"' and  t2.table_name = 'FIN_DLY_HEADERS' "+
			" and t1.column_name = t2.column_name "+
			" order by column_name " 
		//	alert("query:"+query)
	}
	if(stringHasValue(filterColumn) && "FIN_HEADERS"!=filterTable){
		query =  query+" AND COLUMN_NAME LIKE ___"+filterColumn+"---!";
	}
	/* query = query + " ORDER BY 1"; */
	fnQueryString(txtFilterTableNew,'', '', "<message:message code='filterColumn'/>", "<message:message code='description'/>", '', title, query, 0,'COLUMN_NAME');
}
function fnClearOUC(){
	if(!stringHasValue(document.getElementById('txtOriginatingOuc').value) && stringHasValue($('#txtOriginatingOucDesc').val())){
		$('#txtOriginatingOucDesc').val("");	
	}
}
function fnChangedRecord(intRecordno) {
	document.getElementById("chk"+intRecordno).checked = true;
}
function fnCheckAll(chkAllName){
	var eles = document.getElementsByTagName('input');
	var flag=false;
	for(var i=0;i<eles.length;i++){
		if(eles[i].type != 'checkbox' || eles[i].name.substr(0,3) !='chk' || eles[i].name == 'chkAll'){
			continue;
		}
		eles[i].checked=document.getElementById(chkAllName).checked;
	} 	
}
function toggleLinkDaily(checkBox)
{
    var linkDaily = document.getElementById("linkDaily");

    if (checkBox.checked)
    	linkDaily.style.display = "inline";
    else
    	linkDaily.style.display = "none";
}
function toggleLinkMonthly(checkBox)
{
    var linkMonthly = document.getElementById("linkMonthly");

    if (checkBox.checked)
    	linkMonthly.style.display = "inline";
    else
    	linkMonthly.style.display = "none";
}
function toggleLinkHistory(checkBox)
{
    var linkHistory = document.getElementById("linkHistory");

    if (checkBox.checked)
    	linkHistory.style.display = "inline";
    else
    	linkHistory.style.display = "none";
}
function navPageMain(d){
	var index = parseInt(document.getElementById("txtMainPageInternalStatus").value);
	if(index == 0)
		index = index + 1;
	index +=d;
	refreshDataProviderMain(index);	
}
function refreshDataProviderMain(start){
	disableKeyFields(false);
	document.getElementById("isPagination").value = "true";
	document.getElementById("txtMainPageCurrentPage").value = start;
	document.getElementById("txtMainPageInternalStatus").value = start;
	fnSubmitForm("queryFinAdjRemaps.html","frmFinAdjRemaps");
}
function lightDailog1PopClose(){
	$('body > #commonOverlay').remove();
	$('#lightcontentSelf > #commonOverlay').remove();
	document.getElementById('lightcontentSelf').style.display='none';	
}
function fnOpenPopUp(txtConditionValue ,index){
    var varConditionValue = document.getElementById(txtConditionValue).value;
	if(stringHasValue(varConditionValue)){
		document.getElementById('txtDetailPop').value = varConditionValue;
	}else{
	   document.getElementById('txtDetailPop').value = "";
	}
	if(index == 1){
		$("#lightcontentSelf > .wowwindow-controlbar > .wowwindow-title").html("<message:message code='conditionValue' /> 1");
	}else{
		$("#lightcontentSelf > .wowwindow-controlbar > .wowwindow-title").html("<message:message code='conditionValue' /> 2");
	}
	$('.savePopUp').attr('onClick',  "fnSavePopUp('"+txtConditionValue+"')");
	$('.closePopUp').attr('onClick', "fnClosePopUp('"+txtConditionValue+"')");

	document.getElementById('lightcontentSelf').style.display='block';
	$("#lightcontentSelf" ).draggable({
        containment: "body",
        cursor: "move",
        handle:".wowwindow-controlbar"
    });
	$('body').append('<div id="commonOverlay" style="z-index:22 !important;"></div>');
	return false;
}
function fnSavePopUp(txtConditionValue){
	  var hidValue = document.getElementById('txtDetailPop').value;
	  if(stringHasValue(hidValue)){
		 document.getElementById(txtConditionValue).value = hidValue;
	  }else{
	  	document.getElementById(txtConditionValue).value ="";
	  }
	  $('body > #commonOverlay').remove();
	  document.getElementById('lightcontentSelf').style.display='none';
	  $('#lightcontentSelf > #commonOverlay').remove();
	  return false;
}
function fnClosePopUp(txtConditionValue, index){
	document.getElementById('txtDetailPop').value="";
	$('#lightcontentSelf > #commonOverlay').remove();
	$('body > #commonOverlay').remove();
	document.getElementById('lightcontentSelf').style.display='none';
	return false;
}
function createControls(intVal, profileAdd){
	for(intIndex = 0; intIndex < intVal; intIndex++){
        if(intIndex==0){
        	 addControls(intIndex,false,profileAdd, false);
        }else{
        	 var cls="row2";
             if(intIndex%2 ==0){
                 cls="row1";
             }
			 $('#gridtableID > tbody').append('<tr id="trRowId'+intIndex+'" class="'+cls+'"><td align="center">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td></tr>'); 
        }
    }
}
function addControls(intIndex,enableA,enableAdd, enableB){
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
    e1.id  = 'trRowId'+ intIndex + '';  
    
    if(intIndex % 2==0)
		e1.className  = 'row1';
    else
    	e1.className  = 'row2';
    td1.align='center';
    td2.align='left';
    td3.align='left';
    td4.align='left';
    td5.align='left';
    td6.align='center';
    td7.align='center';
    td8.align='center';
    td9.align='center';
    td10.align='center';
    td11.align='center';
    td12.align='center';
    
    td1.innerHTML="<input class=checkbox type=checkbox name='chk" + intIndex + "' id='chk" + intIndex + "' >";     
    td2.innerHTML= "<input class='x-form-text x-form-field' type='text' name='txtFilterSequence"+ intIndex + "' id='txtFilterSequence"+ intIndex + "' value='' style='width:70%;text-transform: uppercase;text-align:right' size=80 maxlength=4 onkeypress='return blockNonNumbers(this, event, false, false);' onBlur='fnOnlyInt(event, this);fnChangedRecord("+ intIndex +");'>";

    strInnerHtml = "<select class='chosen-select lstFilterTableCheck"+ intIndex + "'  style='width:100%' name='lstFilterTable"+ intIndex + "' id='lstFilterTable"+ intIndex + "' onChange=\"fnChangedRecord('"+ intIndex +"',this);\" size=1>";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code="select" /></option>";
    
     <% for (int intidx = 0; intidx < arrListTables.size(); intidx++){%>
	<%AlphaSubTabVb frAlphaTab = (AlphaSubTabVb) arrListTables.get(intidx);%>
    	strInnerHtml = strInnerHtml + "<option value = '<%=frAlphaTab.getAlphaSubTab()%>' ><%=frAlphaTab.getDescription()%></option>";
 	<%}%>
 	strInnerHtml = strInnerHtml + "</select>";
	td3.innerHTML= strInnerHtml;      

    strInnerHtml = strInnerHtml +"<input class='x-form-text x-form-field' type='text' name='txtFilterColumn"+ intIndex + "' id='txtFilterColumn"+ intIndex + "' value='' style='width:70%;text-transform: uppercase' size=80 maxlength=3 onKeyup='return fnEnterOnlyAlpha(event,this);' onkeypress='return fnEnterOnlyAlpha(event,this);' onBlur='fnEnterOnlyAlpha(event, this);fnChangedRecord("+ intIndex +");'>";
    strInnerHtml = strInnerHtml +"&nbsp;<img src='images/nav_screen_23.png' class='magimg' id='imgFilterColumn"+intIndex+"' onClick=\"fnFilterColumn('txtFilterColumn"+ intIndex + "',"+ intIndex + ",  '<message:message code='filterColumn'/>')\" style='cursor:pointer;' >";
    td4.innerHTML= strInnerHtml;
    	

    strInnerHtml = "<select class='chosen-select' style='width:100%' name='lstConditionOperation"+ intIndex + "'  id='lstConditionOperation"+ intIndex + "' onChange=\"fnChangedRecord('"+ intIndex +"',this);\" size=1>";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code="select" /></option>";
     <% for (int intidx = 0; intidx < arrListCondition.size(); intidx++){%>
	<%AlphaSubTabVb frAlphaTab = (AlphaSubTabVb) arrListCondition.get(intidx);%>
    	strInnerHtml = strInnerHtml + "<option value = '<%=frAlphaTab.getAlphaSubTab()%>' ><%=frAlphaTab.getDescription()%></option>";
 	<%}%> 
    strInnerHtml = strInnerHtml + "</select>";
	td5.innerHTML= strInnerHtml;    

	strInnerHtml= "<img src='images/logdetails.gif' class='magimg' id='imgFilePattern"+intIndex+"' onClick=\"fnOpenPopUp('txtConditionValue1"+ intIndex + "','1');fnChangedRecord("+ intIndex +")\" style='cursor:pointer; height:15px;text-align:center' >";
	strInnerHtml= strInnerHtml +"<input class='x-form-text x-form-field' type='hidden' name='txtConditionValue1"+ intIndex + "' id='txtConditionValue1"+ intIndex + "' value='' >";
    td6.innerHTML= strInnerHtml; 

	strInnerHtml= "<img src='images/logdetails.gif' class='magimg' id='imgFilePattern"+intIndex+"' onClick=\"fnOpenPopUp('txtConditionValue2"+ intIndex + "','2');fnChangedRecord("+ intIndex +")\" style='cursor:pointer; height:15px;text-align:center' >";
	strInnerHtml= strInnerHtml +"<input class='x-form-text x-form-field' type='hidden' name='txtConditionValue2"+ intIndex + "' id='txtConditionValue2"+ intIndex + "' value=''>";
    td7.innerHTML= strInnerHtml;     

    strInnerHtml = "<select class='chosen-select' style='width:100%' name='lstFrlMemoMapStatus"+ intIndex + "'  id='lstFrlMemoMapStatus"+ intIndex + "' onChange=\"fnChangedRecord('"+ intIndex +"',this);\" size=1>";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code="select" /></option>";
    <% for (int intidx = 0; intidx < arrListFrlMemoMappingStatus.size(); intidx++){%>
    	<%NumSubTabVb frNumTab = (NumSubTabVb) arrListFrlMemoMappingStatus.get(intidx);%>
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
    td8.innerHTML= strInnerHtml;
    
    strInnerHtml = "<select class='chosen-select' style='width:100%' name='lstRecordIndicator"+ intIndex + "' id='lstRecordIndicator"+ intIndex + "' onChange=\"fnChangedRecord('"+ intIndex +"',this);\" size=1>";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code="select" /></option>";
    <% for (int intidx = 0; intidx < arrListRecordIndicator.size(); intidx++){%>
    	<%NumSubTabVb frNumTab = (NumSubTabVb) arrListRecordIndicator.get(intidx);%>
	    	strInnerHtml = strInnerHtml + "<option value = '<%=frNumTab.getNumSubTab()%>' ><%=frNumTab.getDescription()%></option>";
     <%}%>
    strInnerHtml = strInnerHtml + "</select>";
	td9.innerHTML= strInnerHtml;
	
    td10.innerHTML= "<label type=text style='text-align:center;width: 50px;color:#000;' name='txtMaker" + intIndex + "' id='txtMaker" + intIndex + "'/>";
    td11.innerHTML= "<label type=text style='text-align:center;width: 50px;color:#000;' name='txtVerifier" + intIndex + "' id='txtVerifier" + intIndex + "' />";
	if(enableA == true || enableA =="true"){
		td12.innerHTML="<a onClick='javascript:fnReviewView("+intIndex+");fnRevDrag();' style='cursor:hand;color:#4D6096;' href='#' name='Review"+intIndex+"'><message:message code='view' /></a>"; 
	}else{
    	td12.innerHTML="<a style='color: gray;'><message:message code='view' /></a>";
    }
	
    if((enableAdd == true || enableAdd =="true") && addProfile){
    	strInnerHtml= " <img id = 'imgAddCtrl" + intIndex + "' onclick='javascript:fnExtraRecAdder(this);' src='images/NewRecord.png' style='cursor:pointer;'>";
    }else{strInnerHtml= "<img id = 'imgAddCtrl" + intIndex + "' src='images/minus.gif' style='cursor:pointer;'>";}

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
	
	if(intIndex==0){
		tableObj.getElementsByTagName('tbody')[0].appendChild(e1);
	}else{
		if($('#gridtableID > tbody > tr#trRowId'+intIndex+'').length > 0){
			$('#gridtableID > tbody > tr#trRowId'+intIndex+'').html(td1);
			$('#gridtableID > tbody > tr#trRowId'+intIndex+'').append(td2);
			$('#gridtableID > tbody > tr#trRowId'+intIndex+'').append(td3);
			$('#gridtableID > tbody > tr#trRowId'+intIndex+'').append(td4);
			$('#gridtableID > tbody > tr#trRowId'+intIndex+'').append(td5);
			$('#gridtableID > tbody > tr#trRowId'+intIndex+'').append(td6);
			$('#gridtableID > tbody > tr#trRowId'+intIndex+'').append(td7);
			$('#gridtableID > tbody > tr#trRowId'+intIndex+'').append(td8);
			$('#gridtableID > tbody > tr#trRowId'+intIndex+'').append(td9);
			$('#gridtableID > tbody > tr#trRowId'+intIndex+'').append(td10);
			$('#gridtableID > tbody > tr#trRowId'+intIndex+'').append(td11);
			$('#gridtableID > tbody > tr#trRowId'+intIndex+'').append(td12);
		}else{
			tableObj.getElementsByTagName('tbody')[0].appendChild(e1);
		}
	}
	if(intIndex > 19){
		document.frmFinAdjRemaps.htxtoffset.value = intIndex + 1; 
		$('#gridtableID > tbody').append('<tr id="trRowId'+intIndex+'" class="'+cls+'"><td align="center">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td></tr>');
	}
}
function fnExtraRecAdder(Obj){
    elename = '';
	var intidx = 0
	var check = 0;
	var intCount = document.frmFinAdjRemaps.htxtoffset.value;
	for (intidx=intCount-1 ; intidx < intCount ; intidx++){
		check = 0;
		if(!fnDoValidate(intidx)){return false;};
	}
	intidx = intidx + 1;
	addControls(intidx-1,false,true);
	document.frmFinAdjRemaps.htxtoffset.value = intidx;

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
$(document).ready(function() {

	var cenH=$('#center').parent().height();
	var mvH=0;
	if($('#divMakerVerifierInner').length>0){
		mvH=$('#divMakerVerifierInner').height();
	}
	var dataH=cenH - mvH+"px";
	$('#mainDiv').css('height',dataH);

	 $(window).resize( function () {
			table.fnAdjustColumnSizing(false);
			var t = setTimeout(function () { table.fnAdjustColumnSizing(false);}, 100);
	 });

	 if (document.getElementById("txtFinancialsDaily").checked != true) {
		 toggleLinkDaily(this);
     } 
	 if (document.getElementById("txtFinancialsHistory").checked != true) {
		 toggleLinkHistory(this);
     }
	 if (document.getElementById("txtFinancialsMonthly").checked != true) {
		 toggleLinkMonthly(this);  
     } 
	
});
function isValidContractId(e,vfield){
	var key;
	var keychar;
	if (window.event)
		key = window.event.keyCode;
	else if (e)
		key = e.which;
	else
		return true;
	keychar = String.fromCharCode(key);
	keychar = keychar.toUpperCase();
	if ((key==null) || (key==0) || (key==8) || 
		(key==9) || (key==27) )
		return true;
	else if ((("ABCDEFGHIJKLMNOPQRSTUVWXYZ-0123456789").indexOf(keychar) > -1))
		return true;
	else
		return false;
}
function fnDisplayMonthlyHint(){
	$('#lightcontentSelection').append('<div id="commonOverlay"></div>');
	document.getElementById('lightcontentSelfMonthly').style.display='block';
	document.getElementById('txtHintMonthly').value = document.getElementById('txtMonthOracleHint').value;
}
function fnCloseMonthlyHint(){
	document.getElementById('txtMonthOracleHint').value = document.getElementById('txtHintMonthly').value;
	document.getElementById('lightcontentSelfMonthly').style.display='none';
}
function fnDisplayDailyHint(){
	$('#lightcontentSelection').append('<div id="commonOverlay"></div>');
	document.getElementById('lightcontentSelfDaily').style.display='block';
	document.getElementById('txtHintDaily').value = document.getElementById('txtDailyOracleHint').value;
}
function fnCloseDailyHint(){
	document.getElementById('txtDailyOracleHint').value = document.getElementById('txtHintDaily').value;
	document.getElementById('lightcontentSelfDaily').style.display='none';
}
function fnDisplayHistoryHint(){
	$('#lightcontentSelection').append('<div id="commonOverlay"></div>');
	document.getElementById('lightcontentSelfHistory').style.display='block';
	document.getElementById('txtHintHistory').value = document.getElementById('txtHistoryOracleHint').value;
}
function fnCloseHistoryHint(){
	document.getElementById('txtHistoryOracleHint').value = document.getElementById('txtHintHistory').value;
	document.getElementById('lightcontentSelfHistory').style.display='none';
}
function lightDailog1PopCloseMonthly(){
	$('body > #commonOverlay').remove();
	$('#lightcontentSelfMonthly > #commonOverlay').remove();
	document.getElementById('lightcontentSelfMonthly').style.display='none';	
}
function lightDailog1PopCloseDaily(){
	$('body > #commonOverlay').remove();
	$('#lightcontentSelfDaily > #commonOverlay').remove();
	document.getElementById('lightcontentSelfDaily').style.display='none';	
}
function lightDailog1PopCloseHistory(){
	$('body > #commonOverlay').remove();
	$('#lightcontentSelfHistory > #commonOverlay').remove();
	document.getElementById('lightcontentSelfHistory').style.display='none';	
}
</script>
<div id="mainDiv">
<form action="post" name="frmFinAdjRemaps" id="frmFinAdjRemaps">
	<input type="hidden" id="popup" name="popup" /> 
	<input type="hidden" name="MainPageInternalStatus" id="txtMainPageInternalStatus" value="<%=finAdjRemapsVb.getInternalStatus() %>"/>
	<input type="hidden" name="MainPageCurrentPage" id="txtMainPageCurrentPage" value="<%=finAdjRemapsVb.getCurrentPage() %>"/>
	<input type="hidden" name="MainPageTotalRows" id="txtMainPageTotalRows" value="<%=finAdjRemapsVb.getTotalRows() %>"/>
	<input type="hidden" name="txtRecodCount" value="<%=intRecCount%>"/>
	<input type="hidden" name="isPagination" id="isPagination" value="false"/>
	<input type="hidden" id="reviewEnable" name="reviewEnable" value="<%= finAdjRemapsVb.isReviewEnable()%>" />
	<input type="hidden" name="htxtoffset" value="<%=intRecCount == 0 ? 1: intRecCount%>">
	<input type="hidden" id="txtPendingRecordsCount" value="<%= finAdjRemapsVb.getPendingRecordsCount()%>"/>
	<input type="hidden" id="txtOffsetRecordsCount" value="<%= finAdjRemapsVb.getOffsetRecordsCount()%>"/>
	<input type="hidden" id="idPreviousActionType" name="previousActionType" />
	<input type="hidden" name="dateCreation" value="<%=finAdjRemapsVb.getDateCreation()%>"/>
	<input type="hidden" name="dateLastModified" value="<%=finAdjRemapsVb.getDateLastModified()%>"/>
	<input type="hidden" name="maker" value="<%=finAdjRemapsVb.getMaker()%>"/>
	<input type="hidden" name="verifier" value="<%=finAdjRemapsVb.getVerifier()%>"/>
	<input type="hidden" name="dailyOracleHint" id="txtDailyOracleHint" value="<%=finAdjRemapsVb.getDailyOracleHint()%>"/>
	<input type="hidden" name="monthOracleHint" id="txtMonthOracleHint" value="<%=finAdjRemapsVb.getMonthOracleHint()%>"/>
	<input type="hidden" name="historyOracleHint" id="txtHistoryOracleHint" value="<%=finAdjRemapsVb.getHistoryOracleHint()%>"/>
	<input type="hidden" name="csrfPreventionSalt" id="txtCsrfPreventionSalt" value="<c:out value='${csrfPreventionSalt}'/>"/>
	<input type="hidden" name="finFrmFilterStatus" id="txtFinFrmFilterStatus" value="<%=finAdjRemapsVb.getFinFrmFilterStatus()%>"/>
	<input type="hidden" name="hintRecordIndicator" id = "txtRecordIndicator" value=""/> 
	
	<table border="0" id="tableID" width="99%" cellpadding="0" cellspacing="1">
		<tbody>
			<tr>
			<td nowrap><message:message code="recordIndicator" /></td>
				<td>
						<select class='chosen-select' name="recordIndicator" id="lstRecordIndicator"
							style="width: 255px;">
							<option value="-1"><message:message code="select" /></option>
							<%
								for (Ctr = 0; Ctr < recordIArrayC.size(); Ctr++) {
									vObjNumTab = (NumSubTabVb) recordIArrayC.get(Ctr);
									if (finAdjRemapsVb.getRecordIndicator() == vObjNumTab.getNumSubTab()) {
							%><option Selected value="<%=vObjNumTab.getNumSubTab()%>"><%=vObjNumTab.getDescription().trim()%></option>
							<%} else {%>
							<option value="<%=vObjNumTab.getNumSubTab()%>"><%=vObjNumTab.getDescription().trim()%></option>
							<%}}%>
						</select>
						<%if(finAdjRemapsVb.getFinAdjRemapsStatus()==20){%>
						<%if(actionType=="QueryResults" || actionType=="Validate"){ %>
						<%errorLable = true;%>
						<%}}%>
						<%if(errorLable == true){%>
						<a onclick="fnErrorRecord()" style="color: red;text-decoration: underline;cursor: pointer;"><message:message code="errors" /></a>
						<%}%>
					</td>
			</tr>
			<tr>
				<td id="tdID" nowrap><message:message code="status" /></td>
				<td id="tdID">
						<select class='chosen-select' name="finAdjRemapsStatus" id="lstFinAdjRemapsStatus"
							style="width: 255px;">
							<option value="-1"><message:message code="select" /></option>
							<%
								for (Ctr = 0; Ctr < statusArrayC.size(); Ctr++) {
									vObjNumTab = (NumSubTabVb) statusArrayC.get(Ctr);
									if (finAdjRemapsVb.getFinAdjRemapsStatus() == vObjNumTab
											.getNumSubTab()) {
							%>
							<option Selected value="<%=vObjNumTab.getNumSubTab()%>">
								<%=vObjNumTab.getDescription().trim()%></option>
							<%
								} else {
							%>
							<option value="<%=vObjNumTab.getNumSubTab()%>">
								<%=vObjNumTab.getDescription().trim()%></option>
							<%
								}
								}
							%>
						</select>
				</td>
				<td id="tdID" nowrap><message:message code="postedStatus" /></td>
				<td id="tdID">
						<select class='chosen-select' name="postedStatus" id="lstPostedStatus"
							style="width: 353px;">
							<option  value="-1"><message:message code="select" /></option>
							<%
								for (Ctr = 0; Ctr < postedStatusAC.size(); Ctr++) {
									vObjAlphaTab = (AlphaSubTabVb) postedStatusAC.get(Ctr);
									if (finAdjRemapsVb.getPostedStatus().equalsIgnoreCase(
											vObjAlphaTab.getAlphaSubTab())) {
							%>
							<option Selected value="<%=vObjAlphaTab.getAlphaSubTab()%>">
								<%=vObjAlphaTab.getDescription().trim()%></option>
							<%
								} else {
							%>
							<option value="<%=vObjAlphaTab.getAlphaSubTab()%>">
								<%=vObjAlphaTab.getDescription().trim()%></option>
							<%
								}
								}
							%>
						</select>
				</td>
		</tr>
		<tr>
				<td nowrap id="tdID"><message:message code="country" />&nbsp;<span
					style="color: red;">*</span></td>
				<td id="tdID"><input type="text"
					style="width: 247px; text-transform: uppercase" autocomplete="off"
					size="25" onblur="fnEnterOnlyAlpha(event, this);"
					onkeyup="return fnEnterOnlyAlpha(event,this);" onkeypress="return fnEnterOnlyAlpha(event,this);" maxlength="2"
					value="<%=finAdjRemapsVb.getCountry()%>" id="txtCountry"
					name="country" class=" x-form-text x-form-field"> <img
					src="resources/themes/images/nav_screen_23.png" id="imgCountry"
					class="magimg"
					onclick="fnCountryLeBook('txtCountry', 'txtLeBook', '', '<message:message code='countryLEBook' />')" />

			</td>
			<td nowrap id="tdID"><message:message code="leBook" />&nbsp;<span
					style="color: red;">*</span></td>
			<td id="tdID"><input type="text"
					style="width: 345px; text-transform: uppercase" autocomplete="off"
					size="25" onblur="fnOnlyInt(event, this);"
					onkeypress="return blockNonNumbers(this, event, false, false);" maxlength="2"
					value="<%=finAdjRemapsVb.getLeBook()%>" id="txtLeBook"
					name="leBook" class=" x-form-text x-form-field"> <img
					src="resources/themes/images/nav_screen_23.png" id="imgLeBook"
					class="magimg"
					onclick="fnCountryLeBook('txtCountry', 'txtLeBook', '', '<message:message code='countryLEBook' />')" />
			</td>
		</tr>
		<tr>
			<td nowrap id="tdID"><message:message code="adjustmentReference" />&nbsp;<span
					style="color: red;">*</span></td>
				<td id="tdID"><input type="text"
					style="width: 247px; text-transform: uppercase" autocomplete="off"
					size="25" onblur="fnEnterAlphaNumber(event, this);"
					onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" maxlength="10"
					value="<%=finAdjRemapsVb.getAdjReference()%>" id="txtAdjReference"
					name="adjReference" class=" x-form-text x-form-field">
			</td>
			<td id="tdID" nowrap><message:message code="faReasonCode" /></td>
				<td id="tdID">
						<select class='chosen-select' class='chosen-select' name="faReasonCode" id="lstFaReasonCode"
							style="width: 353px;">
							<option value="-1"><message:message code="select" /></option>
							<%
								for (Ctr = 0; Ctr < faReasonCodeAC.size(); Ctr++) {
									vObjNumTab = (NumSubTabVb) faReasonCodeAC.get(Ctr);
									if (finAdjRemapsVb.getFaReasonCode() == vObjNumTab
											.getNumSubTab()) {
							%>
							<option Selected value="<%=vObjNumTab.getNumSubTab()%>">
								<%=vObjNumTab.getDescription().trim()%></option>
							<%
								} else {
							%>
							<option value="<%=vObjNumTab.getNumSubTab()%>">
								<%=vObjNumTab.getDescription().trim()%></option>
							<%
								}
								}
							%>
						</select>
				</td>
			</tr>
			<tr>
				<td nowrap id="tdID"><message:message code="originatingOUC" /></td>
				<td id="tdID"><input class=" x-form-text x-form-field"
					type="text" autocomplete="off" name="originatingOuc"
					style="width: 247px;text-transform: uppercase" maxlength="20" id="txtOriginatingOuc"
					value="<%=finAdjRemapsVb.getOriginatingOuc()%>"
					onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);"
					onBlur="fnEnterAlphaNumber(event, this);fnClearOrgOUC();"> <img
					src="images/nav_screen_23.png" id="imgtxtVisionOuc" class="magimg"
					onclick="fnVisionOuc('txtOriginatingOuc','txtOriginatingOucDesc','txtCountry','txtLeBook', '<message:message code='visionOUC'/>')" />
				</td>
				<td nowrap id="tdID"><message:message code="description" /></td>
				<td id="tdID"><input type="text" style="width: 345px;"
					autocomplete="off" size="25" maxlength="45" readonly="readonly"
					value="<%=finAdjRemapsVb.getOriginatingOucDesc()%>"
					id="txtOriginatingOucDesc" name="originatingOucDesc"
					class=" x-form-text x-form-field"></td>	
			</tr>
			<tr>
			<td nowrap id="tdID"><message:message code="supplement" /></td>
				<td id="tdID"><input type="text" style="width: 247px;"
					autocomplete="off" size="25" maxlength="60"
					value="<%=finAdjRemapsVb.getSupplement()%>" id="txtSupplement"
					name="supplement" class=" x-form-text x-form-field"></td>
			</tr>
			 <tr>
				<td id="tdID" style="padding-top: 16px"><message:message code="financialsMonthly" /></td>
				<td id="tdID"><input type="checkbox"
					name="financialsMonthly"
					id="txtFinancialsMonthly"
					<%
					if("Clear".equalsIgnoreCase(actionType)){
						finAdjRemapsVb.setFinancialsMonthly("Y");
					}
					if ("Y".equalsIgnoreCase(finAdjRemapsVb.getFinancialsMonthly())) {%>
					onClick="checkBoxDisableNo(this);" onChange="checkBoxDisableNo(this);toggleLinkMonthly(this);"
					value="Y" checked="checked" <%}%>>
					<a class="hover"  href="" onclick="fnDisplayMonthlyHint()" id="linkMonthly"> Hint </a> 
					</td>
				<td id="tdID" style="padding-top: 16px"><message:message code="financialsDaily" /></td>
				<td id="tdID"><input type="checkbox"
					onClick="checkBoxDisableNo(this);" onChange="checkBoxDisableNo(this);toggleLinkDaily(this);"
					name="financialsDaily"
					id="txtFinancialsDaily"
					<%if ("y".equalsIgnoreCase(finAdjRemapsVb.getFinancialsDaily())) {%>
					checked="checked" value="Y" <%}%>>
					<a class="hover"  href="" onclick="fnDisplayDailyHint()" id="linkDaily"> Hint </a> 
					</td>
				</tr> 
			 <tr>
				<td id="tdID" style="padding-top: 16px"><message:message code="financialsHistory" /></td>
			
				<td id="tdID" style="padding-top: 11px"><input type="checkbox"
					onClick="checkBoxDisableNo(this);" onChange="checkBoxDisableNo(this);toggleLinkHistory(this);"
					name="financialsHistory"
					id="txtFinancialsHistory"
					<%if ("y".equalsIgnoreCase(finAdjRemapsVb.getFinancialsHistory())) {%>
					checked="checked" value="Y" <%}%>>
					<a class="hover"  href="" onclick="fnDisplayHistoryHint()" id="linkHistory"> Hint </a> 
				</td>
		</tr> 
		 <tr>
			<td nowrap id="tdID" style="padding-top: 16px"><message:message code="yearMonthStart" /></td>
				<td id="tdID"><input type="text" style="width: 247px;text-align: right;"
					autocomplete="off" size="25" maxlength="6" onkeypress="return blockNonNumbers(this, event, false, false);"
					value="<%=finAdjRemapsVb.getYearMonthStart()%>" id="txtYearMonthStart"
				    name="yearMonthStart" class=" x-form-text x-form-field">
			</td>
			<td nowrap id="tdID" style="padding-top: 16px"><message:message code="yearMonthEnd" /></td>
				<td id="tdID"><input type="text" style="width: 345px;text-align: right;"
					autocomplete="off" size="25" maxlength="6" onkeypress="return blockNonNumbers(this, event, false, false);"
					value="<%=finAdjRemapsVb.getYearMonthEnd()%>" id="txtYearMonthEnd"
				    name="yearMonthEnd" class=" x-form-text x-form-field">
			</td>
		</tr> 
		<tr>
			<td colspan="6" id="tdID"><hr id="hrcol"></td>
		</tr>
		<tr>
			<td colspan="4"><label style="font-size:13px;padding-bottom: 8px;color: #29ABE1 !important"><message:message code="remappedTo"/></label></td>
		</tr>
		<tr>
			<td nowrap id="tdCustomerId" style="padding-top: 10Px;"><message:message code="customerId" /></td>
			 <td id="tdID">
				<input type="text" onblur="fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" style="width: 247px;text-transform: uppercase" 
				autocomplete="off" maxlength="14" size="20" class=" x-form-text x-form-field" value="<%=finAdjRemapsVb.getRemapCustomerId()%>" id="txtRemapCustomerId" name="remapCustomerId">
				<img src="resources/themes/images/nav_screen_23.png" class="magimg" id="imgBsGl" onclick="fnCustomers('txtRemapCustomerId','','txtCountry','txtLeBook','<message:message code='customerId' />')"/>
			</td>
			<td nowrap id="tdCustomerId" style="padding-top: 10Px;"><message:message code="customerIdMgt" /></td>
			 <td id="tdID">
				<input type="text" onblur="fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" style="width: 345px;text-transform: uppercase" 
				autocomplete="off" maxlength="14" size="20" class=" x-form-text x-form-field" value="<%=finAdjRemapsVb.getRemapCustomerIdMgt()%>" id="txtRemapCustomerIdMgt" name="remapCustomerIdMgt">
				<img src="resources/themes/images/nav_screen_23.png" class="magimg" id="imgBsGl" onclick="fnCustomers('txtRemapCustomerIdMgt','','txtCountry','txtLeBook','<message:message code='customerIdMgt' />')"/>
			</td>
		</tr>
		<tr>
			<td nowrap id="tdContractId" style="padding-top: 10Px;"><message:message code="ContractId" /></td>
			 <td id="tdID">
				<input type="text" style="width: 247px;text-transform: uppercase" autocomplete="off" size="25"
				onkeypress="return isValidContractId(event,this)" onkeyup="return isValidContractId(event,this)" onblur="isValidContractId(event,this)"
				maxlength="20" value="<%=finAdjRemapsVb.getRemapContractId()%>" id="txtRemapContractId" name="remapContractId" class=" x-form-text x-form-field">
				<img src = "resources/themes/images/nav_screen_23.png"  class="magimg" id = "imgContractId" onclick = "fnContractIdLocal('txtRemapContractId','','txtCountry','txtLeBook','<message:message code='ContractId' />')"/>
			</td>
			<td nowrap id="tdContractId" style="padding-top: 10Px;"><message:message code="officeAccount" /></td>
			 <td id="tdID">
				<input type="text" style="width: 345px;text-transform: uppercase" autocomplete="off" size="25"
				onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
				maxlength="20" value="<%=finAdjRemapsVb.getRemapOfficeAccount()%>" id="txtRemapOfficeAccount" name="remapOfficeAccount" class=" x-form-text x-form-field">
				<img src="resources/themes/images/nav_screen_23.png" class="magimg" id="imgBsGl" onclick="fnAccountsLocal('txtRemapOfficeAccount','','txtCountry','txtLeBook','<message:message code='officeAccount' />')"/>
			</td>
		</tr>
		<tr>
			<td nowrap id="tdBsGl" style="padding-top: 10Px;"><message:message code="bsGL" /></td>
		 	<td id="tdID">
				<input type="text" onblur="fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" style="width: 247px;text-transform: uppercase" 
				autocomplete="off" maxlength="12" size="20" class=" x-form-text x-form-field" value="<%=finAdjRemapsVb.getRemapBsGl()%>" id="txtRemapBsGl" name="remapBsGl">
				<img src="resources/themes/images/nav_screen_23.png" class="magimg" id="imgBsGl" onclick="fnGlCodes('txtRemapBsGl','','txtCountry','txtLeBook','<message:message code='bsGL' />')"/>
			</td>
			<td nowrap id="tdPlGl" style="padding-top: 10Px;"><message:message code="plGL" /></td>
		 	<td id="tdID">
				<input type="text" onblur="fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" style="width: 345px;text-transform: uppercase" 
				autocomplete="off" maxlength="12" size="20" class=" x-form-text x-form-field" value="<%=finAdjRemapsVb.getRemapPlGl()%>" id="txtRemapPlGl" name="remapPlGl">
				<img src="resources/themes/images/nav_screen_23.png" class="magimg" id="imgPlGl" onclick="fnGlCodes('txtRemapPlGl','','txtCountry','txtLeBook','<message:message code='plGL' />')"/>
			</td>
		</tr>
		<tr>
			<td nowrap id="tdID"><message:message code="glEnrichId" /></td>
			<td id="tdID"><input type="text"
					onblur="fnEnterAlphaNumber(event, this);"
					onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" maxlength="4"
					style="width: 247px;text-transform: uppercase" autocomplete="off" size="20"
					class=" x-form-text x-form-field"
					value="<%=finAdjRemapsVb.getRemapGlEnrichId()%>" name="remapGlEnrichId"
					id="txtRemapGlEnrichId"> <img
					src="resources/themes/images/nav_screen_23.png" id="imgGlEnrichId"
					class="magimg"
					onclick="fnGlEnrichId('txtRemapGlEnrichId','','<message:message code='glEnrichId' />')" />
			</td>
			<td nowrap id="tdPoolCode" style="padding-top: 10Px;"><message:message code="poolCode" /></td>
		 	<td id="tdID">
				<input type="text" onblur="fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
				maxlength="6" style="width: 345px;text-transform: uppercase" autocomplete="off" size="20" 
				class=" x-form-text x-form-field" value="<%=finAdjRemapsVb.getRemapPoolCode()%>" name="remapPoolCode" id="txtRemapPoolCode">
				<img src="resources/themes/images/nav_screen_23.png" id="imgPoolCodes" class="magimg" onclick="fnPoolCodes('txtRemapPoolCode','','txtCountry','txtLeBook','<message:message code='poolCodes' />')"/>
			</td>
		</tr>
		<tr>	
			<td nowrap id="tdID"><message:message code="visionOUC" /></td>
			 <td id="tdID">
				<input type="text" style="width: 247px;text-transform: uppercase" autocomplete="off" size="25" 
				onblur="fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
				maxlength="20" value="<%=finAdjRemapsVb.getRemapVisionOuc()%>" id="txtRemapVisionOuc" name="remapVisionOuc" class=" x-form-text x-form-field">
				<img src="resources/themes/images/nav_screen_23.png" id='imgtxtVisionOuc' class="magimg" onclick="fnVisionOuc('txtRemapVisionOuc','','txtCountry','txtLeBook','<message:message code='visionOUC' />')"/>
			</td>
			<td nowrap id="tdID"><message:message code="visionSBU" /></td>
			<td id="tdID">
				<select class='chosen-select'  name="remapVisionSbu" id="lstRemapVisionSbu" style="width:353px;">
				<option value=""><message:message code="select" /></option>
				<% for (Ctr = 0; Ctr < visionSbuAC.size(); Ctr++){
					vObjAlphaTab = (AlphaSubTabVb) visionSbuAC.get(Ctr);
					if(ValidationUtil.isValid(finAdjRemapsVb.getRemapVisionSbu()) && (finAdjRemapsVb.getRemapVisionSbu()!="-1")){%>
						<option <%if (finAdjRemapsVb.getRemapVisionSbu().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>Selected <%}%> value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
					<%}else{%>
						<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
					<%}}%>
				</select>
			</td>
		</tr>
		<tr>
			<td nowrap id="tdID"><message:message code="accountOfficer" /></td>
			 <td id="tdID">
				<input type="text" onblur="fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" style="width: 247px;text-transform: uppercase" 
				autocomplete="off" maxlength="15" size="20" class=" x-form-text x-form-field" value="<%=finAdjRemapsVb.getRemapAccountOfficer()%>" id="txtRemapAccountOfficer" name="remapAccountOfficer">
				<img src="resources/themes/images/nav_screen_23.png" id='imgTxtAccountOfficer' class="magimg" onclick="fnAccountOfficer('txtRemapAccountOfficer', '', 'txtCountry', 'txtLeBook', '<message:message code='accountOfficer' />')"/>
			</td>
			<td nowrap id="tdID"><message:message code="costCenter" /></td>
			 <td id="tdID">
				<input type="text" onblur="fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" style="width: 345px;text-transform: uppercase" 
				autocomplete="off" maxlength="10" size="20" class=" x-form-text x-form-field" value="<%=finAdjRemapsVb.getRemapCostCenter()%>" id="txtRemapCostCenter" name="remapCostCenter">
				<img src="resources/themes/images/nav_screen_23.png" id='imgRemapCostCenter' class="magimg" onclick="fnCostCenter('txtRemapCostCenter', '', '<message:message code='costCenter' />')"/>
			</td>
		</tr>
		<tr>
			<td nowrap id="tdFinancialAttribute1" style="padding-top: 10Px;"><message:message code="financialAttribute1"/></td>
			<td id="tdID">
				<input type="text" style="width: 247px;text-transform: uppercase" autocomplete="off" size="25" 
				onblur="fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
				maxlength="12" value="<%=finAdjRemapsVb.getRemapFinancialAttribute1()%>" id="txtRemapFinancialAttribute1" name="remapFinancialAttribute1" class=" x-form-text x-form-field">
			</td>
			<td nowrap id="tdFinancialAttribute2" style="padding-top: 10Px;"><message:message code="financialAttribute2"/></td>
			<td id="tdID">
				<input type="text" style="width: 345px;text-transform: uppercase" autocomplete="off" size="25" 
				onblur="fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
				maxlength="12" value="<%=finAdjRemapsVb.getRemapFinancialAttribute2()%>" id="txtRemapFinancialAttribute2" name="remapFinancialAttribute2" class=" x-form-text x-form-field">
			</td>
			</tr>
			<tr>
			<td nowrap id="tdFinancialAttribute3" style="padding-top: 10Px;"><message:message code="financialAttribute3"/></td>
			<td id="tdID">
				<input type="text" style="width: 247px;text-transform: uppercase" autocomplete="off" size="25" 
				onblur="fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
				maxlength="12" value="<%=finAdjRemapsVb.getRemapFinancialAttribute3()%>" id="txtRemapFinancialAttribute3" name="remapFinancialAttribute3" class=" x-form-text x-form-field">
			</td>
		</tr>
		<tr>
			<td colspan="6" id="tdID"><hr id="hrcol"></td>
		</tr>
	</table>
	
	<%-- <div align="center">	
		<input type="button" class="msgButton" value="<message:message code="selectionCriteria" />" name="<message:message code="selectionCriteria" />" style="text-align: center;margin:12px; cursor: pointer; display: none;" onclick="fnSelections();">
	</div> --%>
	<br>  
	<table class="display" id="gridtableID">
		<thead>
			<tr>
				<th style="width: 3%" class="ui-state-default1" nowrap><input class=checkbox type="checkbox" name="chkAll" id="chkAll" onClick="javascript:fnCheckAll('chkAll')" /></th>
				<th style="width: 4%" class="ui-state-default1" nowrap><message:message code="filterSequence" />&nbsp;<font color="#FF0000">*</font></th>
				<th style="width: 10%" class="ui-state-default1" nowrap><message:message code="filterTable" /></th>
				<th style="width: 12%" class="ui-state-default1" nowrap><message:message code="filterColumn" /></th>
				<th style="width: 10%" class="ui-state-default1" nowrap><message:message code="conditionOperation" /></th>
				<th style="width: 10%" class="ui-state-default1" nowrap><message:message code="conditionValue" /> 1</th>
				<th style="width: 8%" class="ui-state-default1" nowrap><message:message code="conditionValue" /> 2</th>
				<th style="width: 8%" class="ui-state-default1" nowrap><message:message code="status" /></th>
				<th style="width: 8%" class="ui-state-default1" nowrap><message:message code="recordIndicator" /></th>
				<th style="width: 6%" class="ui-state-default1" nowrap><message:message code="maker" /></th>
				<th style="width: 8%" class="ui-state-default1" nowrap><message:message code="verifier" /></th>
				<th style="width: 8%" class="ui-state-default1" nowrap><message:message code="review" /></th>
			</tr>
		</thead>
		<tbody></tbody>
	</table>
	<script>
	<%if (actionType.equalsIgnoreCase("Clear") == false && gridTableList.size() > 0 ){%>
	document.frmFinAdjRemaps.htxtoffset.value = <%=gridTableList.size()%>
	<%int intidx = 0;
	for(FrlMemoMappingsNewVb frlMemoMappingsNewVb : gridTableList){
		if(intidx >0){ %> 
		
		<%}%>
		<%if(frlMemoMappingsNewVb.getRecordIndicator() == 1){
			if("S".equalsIgnoreCase(strSeverity) && !"QueryResults".equalsIgnoreCase(actionType)){%>
				addControls(<%=intidx%>,false,false, false);
			<%}else{%>
				addControls(<%=intidx%>,true,true, true);
			<%}%>
		<%}else{%>
			addControls(<%=intidx%>,false,true, true);
		<%}
			if (frlMemoMappingsNewVb.isChecked()){ %>
    		document.getElementById("chk" + <%=intidx%>).checked = true;
   	 	 <%}%>
	   	 	document.getElementById("txtFilterSequence"+<%=intidx%>).value = "<%=frlMemoMappingsNewVb.getFilterSequence() %>";
			$(".lstFilterTableCheck"+<%=intidx%>).val("<%=frlMemoMappingsNewVb.getFilterTable()%>");
			$('.lstFilterTableCheck' + <%=intidx%>).trigger("liszt:updated"); 		
			document.getElementById("txtFilterColumn"+<%=intidx%>).value = "<%=frlMemoMappingsNewVb.getFilterColumn()%>";
			document.getElementById("lstConditionOperation"+<%=intidx%>).value = "<%=frlMemoMappingsNewVb.getConditionOperation()%>";
			document.getElementById("txtConditionValue1"+<%=intidx%>).value = "<%=frlMemoMappingsNewVb.getConditionValue1().replaceAll("\r", " ").replaceAll("\n", " ")%>";
			document.getElementById("txtConditionValue2"+<%=intidx%>).value = "<%=frlMemoMappingsNewVb.getConditionValue2().replaceAll("\r", " ").replaceAll("\n", " ")%>";
			document.getElementById("lstFrlMemoMapStatus"+<%=intidx%>).value = "<%=frlMemoMappingsNewVb.getFinFrmFilterStatus()%>";
			document.getElementById("htxtdatabasestatus"+<%=intidx%>).value = "<%=frlMemoMappingsNewVb.getFinFrmFilterStatus()%>";
			document.getElementById("htxtnewflag" + <%=intidx%>).value="<%=frlMemoMappingsNewVb.isNewRecord()%>";
	        document.getElementById("lstRecordIndicator" + <%=intidx%>).value = "<%=frlMemoMappingsNewVb.getRecordIndicator()%>";
			document.getElementById("htxtdatabaserecodindicator" + <%=intidx%>).value="<%=frlMemoMappingsNewVb.getRecordIndicator()%>";
			document.getElementById("htxtDateLastModified"+<%=intidx%>).value = "<%=frlMemoMappingsNewVb.getDateLastModified()%>";
			document.getElementById("txtMaker" + <%=intidx%>).innerHTML = "<%=frlMemoMappingsNewVb.getMaker()!=0?""+frlMemoMappingsNewVb.getMaker():""%>";
			document.getElementById("txtVerifier" + <%=intidx%>).innerHTML = "<%=frlMemoMappingsNewVb.getVerifier()!=0?""+frlMemoMappingsNewVb.getVerifier():""%>";
			document.getElementById("htxtDateCreated"+<%=intidx%>).value = "<%=frlMemoMappingsNewVb.getDateCreation()%>";
			document.getElementById("htxtMaker" + <%=intidx%>).value =  "<%=frlMemoMappingsNewVb.getMaker()!=0?""+frlMemoMappingsNewVb.getMaker():""%>";
			document.getElementById("htxtVerifier" + <%=intidx%>).value = "<%=frlMemoMappingsNewVb.getVerifier()!=0?""+frlMemoMappingsNewVb.getVerifier():""%>";
			<%intidx++;
			}%> 
			
			<%if(intRecCount < 20){
				for(intRecCount=intRecCount+1;intRecCount<21;intRecCount++){
				%>
				$('#gridtableID > tbody').append('<tr id="trRowId<%=intRecCount-1%>" <%if(intRecCount%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>><td align="center">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td></tr>');
			<%}
						}
					} else {%>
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
    		<img id = "imgprevious" onclick="navPageMain(-1)" src="images/prev_on.gif" title="<message:message code="clickToMovePrevious" />" style="cursor:hand;">
    		</td>
    	<%}else{%>
    		<td width="100" class="rgt" style="visibility:visible;" >
    		<img id = "imgprevious" onclick="" src="images/prev_off.gif" title="" >
    		</td>
    	<%}if ((index * pageSize) < totalRows){%>
    		<td width="100" class="left" style="visibility:visible; cursor: pointer;" >
    		<img id = "imgprevious" onclick="navPageMain(1);" src="images/next_on.gif" title="<message:message code="clickToMoveNext" />" style="cursor:hand;">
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
	 	
 	<div width="100%" id="divMakerVerifier1">
		<div id="divMakerVerifierInner">
				<table border="0"  cellpadding="0" cellspacing="0"  id="makerTable1" width="98%">
					<tr style="background-color: #C9D8EB;">
						<td nowrap width="43.3%" style="padding-left:10px;padding-top:3px;padding-bottom:3px;">
							<b><message:message code="maker"/>&nbsp;&nbsp;&nbsp;:&nbsp;&nbsp;</b>
							<% if (finAdjRemapsVb.getMaker() != 0){%> <%=finAdjRemapsVb.getMaker()%> 
							<input type="hidden" name="htxtmainverifier" value="<%=finAdjRemapsVb.getMaker()%>"/><%}%>					
						</td>
						<td nowrap width="33.3%" style="padding-top:3px;padding-bottom:3px;">
							<b><message:message code="name"/>&nbsp;:&nbsp;&nbsp;</b>
							<% if (finAdjRemapsVb.getMaker() != 0){%> <%=finAdjRemapsVb.getMakerName()%> <%}%>
							<input type="hidden" name="makerName" value="<%=finAdjRemapsVb.getMakerName()%>"/>
						</td>
						<td nowrap style="float: right;padding-top:3px;padding-bottom:3px; padding-right: 10px;">
							<div style="width:190px;text-align: left;">
								<b><message:message code="dateCreated"/>&nbsp;&nbsp;:&nbsp;&nbsp;</b>
								<%=finAdjRemapsVb.getDateCreation()%>
								<input type="hidden" name="dateCreation" value="<%=finAdjRemapsVb.getDateCreation()%>"/>
							</div>
						</td>
					</tr>
			</table>
			<table border="0"  cellpadding="0" cellspacing="0"  id="makerTable1" width="98%">
					<tr style="background-color: #C9D8EB;">
					<td nowrap width="43.3%" style="padding-left:10px;padding-top:3px;padding-bottom:3px;">
						<b><message:message code="verifier" />&nbsp;:&nbsp;&nbsp;</b>
						<%if (finAdjRemapsVb.getVerifier() != 0){%> <%=finAdjRemapsVb.getVerifier()%> 
						<input type="hidden" name="htxtmainverifier" value="<%=finAdjRemapsVb.getVerifier()%>"/><%}%>					
					</td>
					<td nowrap width="33.3%" style="padding-top:3px;padding-bottom:3px;">
						<b><message:message code="name" />&nbsp;:&nbsp;&nbsp;</b>
						<% if (finAdjRemapsVb.getVerifier() != 0){%> <%=finAdjRemapsVb.getVerifierName()%> <%}%>
						<input type="hidden" name="verifierName" value="<%=finAdjRemapsVb.getVerifierName()%>"/>
					</td>
					<td nowrap style="float: right;padding-top:3px;padding-bottom:3px; padding-right: 10px;">
						<div style="width:190px;text-align: left;">
							<b><message:message code="dateModified" />&nbsp;:&nbsp;&nbsp;</b>
							<%=finAdjRemapsVb.getDateLastModified()%>
							<input type="hidden" name="dateLastModified" value="<%=finAdjRemapsVb.getDateLastModified()%>"/>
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
			actionType = '<%=finAdjRemapsVb.getPreviousActionType()%>';
			showAlert("<message:message code='error' javaScriptEscape='true' />", "<%=strResult%>", 'error', '');
		</script>	
<%}else if("S".equalsIgnoreCase(strSeverity)){%>
		<script>
			document.frmFinAdjRemaps.txtMainPageTotalRows.value = 0;
			showAlert("<message:message code='success' javaScriptEscape='true' />", "<%=strResult%>", '', '');
			enableFormItems(true);
			document.getElementById("divMakerVerifier").style.display='none';
		</script>
<%}
	}
if(finAdjRemapsVb.getTotalRows() >= 0 && "S".equalsIgnoreCase(strSeverity) && !"Clear".equalsIgnoreCase(actionType)){ %>
<script type="text/javascript">
	disableKeyFields(true);
</script>
<%}%>
<script type="text/javascript">
	document.getElementById('idPreviousActionType').value = actionType;
</script>

<div id="lightcontentreview" class="white_overlaycontentreview">
	<div class="wowwindow-controlbar">
		<div onclick="lightclosereview();" title="<message:message code="clickToClose"/>"
			style="cursor: pointer; background-position: 0px 0px !important; margin-top: 5px;"
			class="x-tool x-tool-toggle x-tool-collapse-west"></div>
		<span class="wowwindow-title"><message:message code="review" /></span>
	</div>
	<div class="slidingDivreview"
		style="display: block; background-color: #000; height: 500px; width: 560px;">
	</div>
</div>
<div id="fadecontentreview" class="black_overlaycontentreview"></div>
<div id="lightcontent" class="white_overlaycontent">
	<div class="wowwindow-controlbar">
		<div onclick="lightclose();" title="<message:message code="clickToClose"/>"
			style="cursor: pointer; background-position: 0px 0px !important; margin-top: 5px;"
			class="x-tool x-tool-toggle x-tool-collapse-west"></div>
		<div id="show_hide" title="<message:message code="clickToMinimize"/>" style="margin-top: 5px; cursor: pointer;"			
		class="x-tool x-tool-toggle "></div>		
		<span class="wowwindow-title"><message:message
				code="finAdjRemapsQuery" /></span>
	</div>
	<div class="slidingDiv"
		style="display: block; background-color: #000; height: 500px; width: 560px;">
	</div>
</div>
<div id="fadecontent" class="black_overlaycontent"></div>
<!-- Code For Fin Adj Remaps Selection Popup -->
<div id="lightcontentSelection" class="white_overlaycontentreviewselection" style="border:3px solid #34549A !important;left: 0.2%;top:3%;width:90%;margin:auto !important;">
	<div class="wowwindow-controlbar">
		<div onclick="lightDailogPopClose();" title="<message:message code="clickToClose"/>"
			style="cursor: pointer; background-position: 0px 0px !important; margin-top: 5px;"
			class="x-tool x-tool-toggle x-tool-collapse-west"></div>
		<span class="wowwindow-title"></span>
	</div>
	<div class="slidingDivSelection"
		style="display: block; background-color: #000; height: 500px;">
	</div>
</div>
<div id="fadecontentSelection" class="black_overlaycontentselection"></div>
<div id="lightcontentSelfMonthly" class="white_overlaycontentApp" style="display: none;top: 20%;border: 2px solid #005a89;border-top: none;z-index: 25">
 <div class="wowwindow-controlbar">
   <div onclick="lightDailog1PopCloseMonthly();" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
   <div class="wowwindow-title"><message:message code="financialsMonthly" /></div>
  </div>
 <!--  <table border="0" width="100%" cellspacing=0 id="tableID">
   <tr style="padding-top: 0px"> -->
    <textarea name="txtHintMonthly"  id="txtHintMonthly" class="txt" style="font-color= black;overflow: auto;border: none;background-color: white" cols="90" rows="12"></textarea>
  <!--  </tr>
 </table> -->
 <div id="btnSaveClose"  style="background-color: #D4EEF9 !important;">
  <table border="0" width="200" align="center" style="background-color: #D4EEF9 !important">
    <tr>
      <td id="tdApproverec" width="70">
        <div align="center" id="imgSave1">
         <a href="#" style="width: 30px" class="button approve" onclick="fnCloseMonthlyHint()" id="buttonSave" title="<message:message code="ok"/>"><message:message code="ok" /></a>
        </div>
      </td>
  </tr>
  </table>
 </div> 
  </div>
<div id="fadecontentSelfMonthly" class="black_overlaycontent"></div>
<div id="lightcontentSelfDaily" class="white_overlaycontentApp" style="display: none;top: 20%;border: 2px solid #005a89;border-top: none;z-index: 25">
 <div class="wowwindow-controlbar">
   <div onclick="lightDailog1PopCloseDaily();" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
   <div class="wowwindow-title"><message:message code="financialsDaily" /></div>
  </div>
  <!-- <table border="0" width="100%" cellspacing=0 id="tableIDDaily">
   <tr style="padding-top: 0px"> -->
    <textarea name="txtHintDaily"  id="txtHintDaily" class="txt" style="font-color= black;overflow: auto;border: none;background-color: white" cols="90" rows="12"></textarea>
  <!--  </tr>
 </table> -->
 <div id="btnSaveClose"  style="background-color: #D4EEF9 !important;">
  <table border="0" width="200" align="center" style="background-color: #D4EEF9 !important">
    <tr>
      <td id="tdApproverec" width="70">
        <div align="center" id="imgSave1">
         <a href="#" style="width: 30px" class="button approve" onclick="fnCloseDailyHint()" id="buttonSave" title="<message:message code="ok"/>"><message:message code="ok" /></a>
        </div>
      </td>
  </tr>
  </table>
 </div> 
  </div>
<div id="fadecontentSelfDaily" class="black_overlaycontent"></div>
<div id="lightcontentSelfHistory" class="white_overlaycontentApp" style="display: none;top: 20%;border: 2px solid #005a89;border-top: none;z-index: 25">
 <div class="wowwindow-controlbar">
   <div onclick="lightDailog1PopCloseHistory();" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
   <div class="wowwindow-title"><message:message code="financialsHistory" /></div>
  </div>
 <!--  <table border="0" width="100%" cellspacing=0 id="tableIDHistory">
   <tr style="padding-top: 0px"> -->
    <textarea name="txtHintHistory"  id="txtHintHistory" class="txt" style="font-color= black;overflow: auto;border: none;background-color: white" cols="90" rows="12"></textarea>
  <!--  </tr>
 </table> -->
 <div id="btnSaveClose"  style="background-color: #D4EEF9 !important;">
  <table border="0" width="200" align="center" style="background-color: #D4EEF9 !important">
    <tr>
      <td id="tdApproverec" width="70">
        <div align="center" id="imgSave1">
         <a href="#" style="width: 30px" class="button approve" onclick="fnCloseHistoryHint()" id="buttonSave" title="<message:message code="ok"/>"><message:message code="ok" /></a>
        </div>
      </td>
  </tr>
  </table>
 </div> 
  </div>
<div id="fadecontentSelfHistory" class="black_overlaycontent"></div> 
<div id="lightcontentSelf" class=""
	style="display: none; top: 5%; border: 3px solid #005a89; border-top: none; z-index: 25">
	<div class="wowwindow-controlbar">
		<div onclick="lightDailog1PopClose();"
			style="cursor: pointer; background-position: 0px 0px !important; margin-top: 5px;"
			class="x-tool x-tool-toggle x-tool-collapse-west"></div>
		<div class="wowwindow-title">&nbsp;</div>
	</div>
	<table border="0" width="100%" cellspacing=0 id="tableID">
		<tr>
			<td><label style='font-size: 11px; display: inherit;'
				id="textAreaLabel"></label> <textarea name="txtDetailPop"
					id="txtDetailPop" class="txt" maxlength="255"
					style="border-radius: 4px !important; margin-top: 5px; border: 1px solid #29abe1; overflow: auto; width: 99%; white-space: normal;"
					rows="10"></textarea></td>
		</tr>
	</table>
	<div id="btnSaveClose"
		style="background-color: #D4EEF9 !important; margin-top: 18px;">
		<table border="0" width="200" align="center"
			style="background-color: #D4EEF9 !important">
			<tr>
				<td id="tdApproverec" width="70">
					<div align="center" id="imgSave1">
						<a href="#" style="width: 30px" class="button save savePopUp"
							onclick="fnSavePopUp()" id="buttonSave"
							title="<message:message code="save"/>"><message:message
							code="save" /></a>
					</div>
				</td>
				<td id="tdApproverec" width="70">
					<div align="center" id="imgSave1">
						<a href="#" style="width: 30px" class="button reject closePopUp"
							onclick="fnClosePopUp()" id="buttonSaveClose"
							title="<message:message code="close"/>"><message:message code="close" /></a>
					</div>
				</td>
			</tr>
		</table>
	</div>
</div>
<%
	if (queryPopupLength > 2) {
%>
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
<%
	}
%>
<style>
#lightcontentSelection{
   background-color: #FFFFFF;
    display: none;
    height: auto;
    position: absolute;
    top: 0%;
    z-index: 25;
    left:0.2%;
}
#lightcontentSelf,#lightcontentSelfDaily,#lightcontentSelfMonthly,#lightcontentSelfHistory {
	z-index: 25 !important;
	background-color: #FFFFFF;
	border-top: none;
	display: none;
	left: 0;
	position: absolute;
	right: 0;
	top: 0;
	width: 40%;
	margin: auto;
}
.black_overlaycontentselection{
    background-color: #000000;
    display: none;
    height: 100%;
    left: 0;
    opacity: 0.2;
    position: absolute;
    top: 0;
    width: 100%;
}
.ui-state-default1{
    border: 1px solid #50B1FE !important;
    background-repeat: repeat-x !important;
    padding: 0.4em;
    font-size: 12px;
    background: linear-gradient(rgba(99, 158, 189, 1), #004E78) repeat scroll 0% 0% transparent;
}
a.hover{
    text-decoration: none;
    color:blue;
    font-family: Arial !important;
    Cursor:pointer;
}
a.hover:hover{
   text-decoration: underline;
    font-family: Arial !important;
    Cursor:pointer;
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