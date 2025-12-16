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
<%@page import="com.vision.vb.FinAdjOffsetsNewVb"%>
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
  	FinAdjOffsetsNewVb finAdjOffsetsNewVb = null;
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
	String dbOwner = "Vision";
	int queryPopupLength = -1;
	
	ArrayList postedStatusArrayC = null;
	ArrayList offsetTypeArrayC = null;
	ArrayList faReasonCodeArrayC = null;
	ArrayList currencyOffsetAC = null;
	ArrayList offsetFactorAC = null;
	ArrayList balTypeArrayC = null;
	
	if(session.getAttribute("userDetails")!=null)
		visionUsersVb = (VisionUsersVb)session.getAttribute("userDetails");
	if (session.getAttribute("QueryPopupResult") != null) {
		String listResult = (String) session.getAttribute("QueryPopupResult");
		queryPopupLength = Integer.parseInt(listResult);
	}
	if (httpses.getAttribute("pageLoadValues") != null) {
		List list = (ArrayList) httpses.getAttribute("pageLoadValues");
		if (list != null && list.size() > 0) {
			statusArrayC = (ArrayList) list.get(0);
			recordIArrayC = (ArrayList) list.get(1);
			offsetTypeArrayC = (ArrayList) list.get(2);
			faReasonCodeArrayC = (ArrayList) list.get(3);
			balTypeArrayC = (ArrayList) list.get(4);
			postedStatusArrayC = (ArrayList) list.get(5);
			arrListFrlMemoMappingStatus= (ArrayList) list.get(6);
			arrListRecordIndicator= (ArrayList) list.get(7);
			arrListTables= (ArrayList) list.get(8);
		}
	}
	if ("Clear".equalsIgnoreCase(actionType)) {
		finAdjOffsetsNewVb = new FinAdjOffsetsNewVb();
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
		finAdjOffsetsNewVb = (FinAdjOffsetsNewVb) exceptionCode.getOtherInfo();
		actionType = exceptionCode.getActionType();
		gridTableList = (ArrayList<FrlMemoMappingsNewVb>)finAdjOffsetsNewVb.getFrlMemoMappingsNewList();
		intRecCount = gridTableList.size();
	}
	if (request.getAttribute("QueryResults") != null) {
		List queryList = (ArrayList) request.getAttribute("QueryResults");
		actionType = (String) queryList.get(0);
		exceptionCode = (ExceptionCode) queryList.get(1);
		finAdjOffsetsNewVb = (FinAdjOffsetsNewVb) exceptionCode.getOtherInfo();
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
	long totalRows = finAdjOffsetsNewVb.getTotalRows();
	int index = (finAdjOffsetsNewVb.getCurrentPage()==0 ? 1: finAdjOffsetsNewVb.getCurrentPage());
	ResourceBundle rsb = CommonUtils.getResourceManger();
 	String displayMessage = (((index-1) * pageSize) +1)+"    "+ CommonUtils.getErrorMsg("to ",rsb) +"    "+ ((index * pageSize) > finAdjOffsetsNewVb.getTotalRows() ? finAdjOffsetsNewVb.getTotalRows() : (index * pageSize)) +"    "+ CommonUtils.getErrorMsg("of ",rsb) +"    "+ finAdjOffsetsNewVb.getTotalRows();
%>
<script type="text/javascript" src="js/jquery.dataTables.js"></script>
<script>
var varDbOwner = '<%=dbOwner%>';
var dbStatus = '<%=finAdjOffsetsNewVb.getDbStatus()%>';
var newRecord = '<%=finAdjOffsetsNewVb.isNewRecord()%>';
status = <%=finAdjOffsetsNewVb.getFinAdjOffsetStatus()%>;
oldStatus = dbStatus;
revEnable = <%=finAdjOffsetsNewVb.isReviewEnable()%>;
screenVerificationReqd = '<%=finAdjOffsetsNewVb.isVerificationRequired()%>';
actionType = '<%=actionType%>';
actionSeverity = 'S';
isSpecialTabScreen=true;
isRemapScreen = true;
recordMaker = '<%=finAdjOffsetsNewVb.getMaker()%>';
recordIndicator = '<%=finAdjOffsetsNewVb.getRecordIndicator()%>';
actionSeverity = '<%=strSeverity%>';
<%-- dynamicRowsSize = '<%=intRecCount == 0 ? 1: intRecCount%>'; --%>
var intInitIndex = <%if(gridTableList.size()<=0){%>0<%}else{%><%=gridTableList.size() > intDisplaySize ? intDisplaySize : gridTableList.size()-1 %><%}%>;
window.history.forward(-1);
function fnUpdateRestrication(){
	if(updateRestriction == "Y"){
		if(stringHasValue(updateRestCountry)){
			document.frmFinAdjOffsetsNew.txtCountry.value = updateRestCountry;
			document.frmFinAdjOffsetsNew.txtCountry.disabled = true;
			$("#imgCountry").removeAttr('onclick');
			$("#imgCountry").css('cursor','default');
		}
		if(stringHasValue(updateRestLeBook)){
			document.frmFinAdjOffsetsNew.txtLeBook.value = updateRestLeBook;
			document.frmFinAdjOffsetsNew.txtLeBook.disabled = true;
			$("#imgLeBook").removeAttr('onclick');
			$("#imgLeBook").css('cursor','default');
		}
		
	}
}
function disableKeyFields(disableValue){
	document.frmFinAdjOffsetsNew.txtCountry.disabled = disableValue;
	document.frmFinAdjOffsetsNew.txtLeBook.disabled = disableValue;	
	document.frmFinAdjOffsetsNew.txtAdjReference.disabled = disableValue;
	document.frmFinAdjOffsetsNew.lstOffsetType.disabled = disableValue;
	document.frmFinAdjOffsetsNew.lstPostedStatus.disabled = disableValue;
	$('#lstPostedStatus').trigger("liszt:updated");
	$('#lstOffsetType').trigger("liszt:updated");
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
	document.frmFinAdjOffsetsNew.lstRecordIndicator.disabled = disableValue;
	$('#lstRecordIndicator').trigger("liszt:updated");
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
	document.frmFinAdjOffsetsNew.txtMainPageTotalRows.value = 0;
	document.frmFinAdjOffsetsNew.txtMainPageInternalStatus.value = 0;
	fnSubmitForm("queryFinAdjOffsetsNew.html","frmFinAdjOffsetsNew");
}
function fnClear(){
	$("#txtCsrfPreventionSalt").prop("disabled",false);
	fnSubmitForm("clearFinAdjOffsetsNew.html","frmFinAdjOffsetsNew");
}
function fnCopy(){
	document.getElementById('idPreviousActionType').value = 'Copy';
	if(document.getElementById("divMakerVerifier1")){
		document.getElementById("divMakerVerifier1").style.display='none';
	}
	fnSetProfile('<%=finAdjOffsetsNewVb.getRecordIndicator() == -1 ? 0
					: finAdjOffsetsNewVb.getRecordIndicator()%>','Copy','<%=finAdjOffsetsNewVb.isVerificationRequired()%>','<%=finAdjOffsetsNewVb.getMaker()%>',currentMaker, pAdd, pModify, pDelete, pInquiry, pVerification, actionSeverity);	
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
		fnSubmitForm("queryFinAdjOffsetsNew.html","frmFinAdjOffsetsNew");	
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
		queryString = $("#frmFinAdjOffsetsNew").serialize();
	    if(ajx_req1){
		  	ajx_req1.abort();
	   	}
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'queryPopupFinAdjOffsetsNew.html?'+queryString,
		 	  type: 'post',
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
	var offsetType = '';
	if(document.getElementById('txtAdjReference')){
		adjReference=document.getElementById('txtAdjReference').value;
	}
	if(document.getElementById('txtCountry')){
		country=document.getElementById('txtCountry').value;
	}
	if(document.getElementById('txtLeBook')){
		leBook=document.getElementById('txtLeBook').value;
	}
	if(document.getElementById('lstOffsetType')){
		offsetType=document.getElementById('lstOffsetType').value;
	}
	var queryString='';
	queryString=queryString+'adjReference='+adjReference;
	queryString=queryString+'&country='+country;
	queryString=queryString+'&leBook='+leBook;
	queryString=queryString+'&offsetType='+offsetType;	
	if(document.getElementById('lightcontent')){
        var c=$('#lightcontent').attr('class');
        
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
 	document.getElementById('lightcontent').style.display='none';
	document.getElementById('fadecontent').style.display='none';
     if(ajx_req1){
 	  	ajx_req1.abort();
    	}
 	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'finAdjOffsetsNewValidationErrors.html?'+queryString,
 		 	 type: 'post',
 		 	 beforeSend: function (){
	 	  		document.getElementById('lightcontentSelection').style.display='none';
				document.getElementById('fadecontentSelection').style.display='none';	
     			showProgressBar();
  	  	     },complete: function (){
	          	hideProgressBar();
	        	document.getElementById('lightcontentSelection').style.display='block';
				document.getElementById('fadecontentSelection').style.display='block';		
 		     },
 		 	  success: function(output) {
 			 	 if(output!="" && output!="0"){
 				 	 $('#lightcontentSelection').html(output);
 			      }else{
 			 		 $('#lightcontentSelection').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/></p>');
 			      }
 	 			}
 		  });
}
function fnReview(){
	isReviewWindowOpen=true;
	var country = '';
	var leBook = '';	
	var adjReference = '';
	var offsetType = '';
	var saltToken = "<c:out value='${csrfPreventionSalt}'/>"
	if(document.getElementById('txtAdjReference')){
		adjReference=document.getElementById('txtAdjReference').value;
	}
	if(document.getElementById('txtCountry')){
		country=document.getElementById('txtCountry').value;
	}
	if(document.getElementById('txtLeBook')){
		leBook=document.getElementById('txtLeBook').value;
	}
	if(document.getElementById('lstOffsetType')){
		offsetType=document.getElementById('lstOffsetType').value;
	}	
	var queryString='';
	queryString=queryString+'adjReference='+adjReference;
	queryString=queryString+'&country='+country;
	queryString=queryString+'&leBook='+leBook;
	queryString=queryString+'&offsetType='+offsetType;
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
 	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'reviewFinAdjOffsets.html?'+queryString,
 		 	 type: 'post',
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
	var country = '';
	var leBook = '';	
	var adjReference = '';
	var offsetType = '';
	var saltToken = "<c:out value='${csrfPreventionSalt}'/>"
	if(document.getElementById('txtAdjReference')){
		adjReference=document.getElementById('txtAdjReference').value;
	}
	if(document.getElementById('txtCountry')){
		country=document.getElementById('txtCountry').value;
	}
	if(document.getElementById('txtLeBook')){
		leBook=document.getElementById('txtLeBook').value;
	}
	if(document.getElementById('lstOffsetType')){
		offsetType=document.getElementById('lstOffsetType').value;
	}	
	var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
	var queryString='';
	queryString=queryString+'adjReference='+adjReference;
	queryString=queryString+'&country='+country;
	queryString=queryString+'&leBook='+leBook;
	queryString=queryString+'&offsetType='+offsetType;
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
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'reviewFinAdjOffsetsNewOffset.html?'+queryString,
		 	 type: 'post',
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
		showAlert("<message:message code='country' javaScriptEscape='true' />", "<message:message code='alertCountry' javaScriptEscape='true' />", "error", 'txtCountry');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtLeBook').value)){
		showAlert("<message:message code='leBook' javaScriptEscape='true' />", "<message:message code='alertlebook' javaScriptEscape='true' />", "error", 'txtLeBook');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtAdjReference').value)){
		showAlert("<message:message code='adjReference' javaScriptEscape='true' />", "<message:message code='alertAdjReference' javaScriptEscape='true' />", "error", 'txtAdjReference');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtSupplement').value)){
		showAlert("<message:message code='supplement' javaScriptEscape='true' />", "<message:message code='alertSupplement' javaScriptEscape='true' />", "error", 'txtSupplement');
		return false;
	}
	$('#txtCountry').val($('#txtCountry').val().toUpperCase());
	$('#txtAdjReference').val($('#txtAdjReference').val().toUpperCase());
	if(document.getElementById('lstOffsetType').value=='-1'){
		showAlert("<message:message code='offsetType' javaScriptEscape='true' />", "<message:message code='alertOffsetType' javaScriptEscape='true' />", "error", 'lstOffsetType');
		return false;
	}
	if(document.getElementById('lstFaReasonCode').value=='-1'){
		showAlert("<message:message code='reason' javaScriptEscape='true' />", "<message:message code='alertReason' javaScriptEscape='true' />", "error", 'lstFaReasonCode');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtOriginatingOuc').value)){
		showAlert("<message:message code='originatingOUC' javaScriptEscape='true' />", "<message:message code='alertOriginatingOUC' javaScriptEscape='true' />", "error", 'txtOriginatingOuc');
		return false;
	}
	if(document.getElementById('lstCurrencyOffset').value =='-1'){
		showAlert("<message:message code='currencyOffset' javaScriptEscape='true' />", "<message:message code='alertCurrencyOffset' javaScriptEscape='true' />", "error", 'lstCurrencyOffset');
		return false;
	}
	if(document.getElementById('lstFdFactor').value =='0'){
		showAlert("<message:message code='offsetsFactor' javaScriptEscape='true' />", "<message:message code='alertFdFactor' javaScriptEscape='true' />", "error", 'lstFdFactor');
		return false;
	}
	if(document.getElementById('lstBalType').value =='-1'){
		showAlert("<message:message code='balType' javaScriptEscape='true' />", "<message:message code='alertBalType' javaScriptEscape='true' />", "error", 'lstBalType');
		return false;	
	}	
	array= new Array();
	var flag = false;
	var intCount = document.frmFinAdjOffsetsNew.htxtoffset.value;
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
				showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertAuthorizeOffsetsHeader' javaScriptEscape='true' /> ", 'error', '');
				return false;
			} 
		}
		if(!flag && document.getElementById("txtPendingRecordsCount").value>0){
			$.msgBox({
			    title:"<message:message code='confirm' javaScriptEscape='true' />",
			    content:"<message:message code='alertDoyouwantto' javaScriptEscape='true' /> "+content+"<message:message code='alertFinAdjOffsetsAllFinAdjOffsetsSelectionRecords' javaScriptEscape='true' />"+"\n"+"<message:message code='alertClickYesProceed' javaScriptEscape='true' />",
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
	
	if(document.getElementById('txtFinancialDly').checked==false){
		document.getElementById('txtFinancialDly').value='N';
	}
	return true;
}
function fnAdd(){
	if(fnValidate('Add')){
		fnSubmitForm("addFinAdjOffsetsNew.html","frmFinAdjOffsetsNew");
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
		if(document.getElementById('lstFinAdjOffsetStatus').value == 60){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertDeleteStatuscannotbesetthroughModifyoption' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstFinAdjOffsetStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstFinAdjOffsetStatus').focus(); }
			});
			return false;
		}
		<%int recordIndicator = finAdjOffsetsNewVb.getRecordIndicator();%>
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
			        	fnSubmitForm("modifyFinAdjOffsetsNew.html","frmFinAdjOffsetsNew");
			        }
			    }
			});
			return false;
		}	
		document.frmFinAdjOffsetsNew.lstRecordIndicator.disabled = false;
		fnSubmitForm("modifyFinAdjOffsetsNew.html","frmFinAdjOffsetsNew");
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
	        	fnSubmitForm("deleteFinAdjOffsetsNew.html","frmFinAdjOffsetsNew");
	        	}
	   	 	}
		});
			return false;	
		}
		fnSubmitForm("deleteFinAdjOffsetsNew.html","frmFinAdjOffsetsNew");
	}
}
function fnApproveAuth(){
	if(fnValidate('Authorize')){
		
		fnSubmitForm("approveFinAdjOffsetsNew.html","frmFinAdjOffsetsNew");
	}
}
function validate(){
	enableFormItems(false);
	disableKeyFields(false);
	$('#lstRecordIndicator').removeAttr('disabled');
	if(fnValidate()){
		fnSubmitForm("validateFinAdjOffsetsNew.html","frmFinAdjOffsetsNew");
	}
}
function fnReject(){
	if(fnValidate('Reject')){
		fnSubmitForm("rejectFinAdjOffsetsNew.html","frmFinAdjOffsetsNew");
	}
}
function checkBoxDisableYes(chkObj){
	var name = chkObj.id;
	document.getElementById(name).value="";
	document.getElementById(name).value="N";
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
	fnSubmitForm("queryFinAdjOffsetsNew.html","frmFinAdjOffsetsNew");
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
function fnConfirmRejAppr(operation){
	if(operation == 'Reject')
		fnSubmitForm("rejectFinAdjOffsetsNew.html","frmFinAdjOffsetsNew");
	else
		fnSubmitForm("approveFinAdjOffsetsNew.html","frmFinAdjOffsetsNew");
}
function enableFormItems(booleanValue){
	var limit = document.frmFinAdjOffsetsNew.elements.length;
	for (i=0;i<limit;i++) {
		document.frmFinAdjOffsetsNew.elements[i].disabled = booleanValue;
	}
	var intCount = document.frmFinAdjOffsetsNew.htxtoffset.value;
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
	}
	if(stringHasValue(filterColumn) && "FIN_HEADERS"!=filterTable){
		query =  query+" AND COLUMN_NAME LIKE ___"+filterColumn+"---!";
	}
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
	fnSubmitForm("queryFinAdjOffsetsNew.html","frmFinAdjOffsetsNew");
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
		document.frmFinAdjOffsetsNew.htxtoffset.value = intIndex + 1; 
		$('#gridtableID > tbody').append('<tr id="trRowId'+intIndex+'" class="'+cls+'"><td align="center">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td></tr>');
	}
}
function fnExtraRecAdder(Obj){
    elename = '';
	var intidx = 0
	var check = 0;
	var intCount = document.frmFinAdjOffsetsNew.htxtoffset.value;
	for (intidx=intCount-1 ; intidx < intCount ; intidx++){
		check = 0;
		if(!fnDoValidate(intidx)){return false;};
	}
	intidx = intidx + 1;
	addControls(intidx-1,false,true);
	document.frmFinAdjOffsetsNew.htxtoffset.value = intidx;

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
<form action="post" name="frmFinAdjOffsetsNew" id="frmFinAdjOffsetsNew">
	<input type="hidden" id="popup" name="popup" /> 
	<input type="hidden" name="MainPageInternalStatus" id="txtMainPageInternalStatus" value="<%=finAdjOffsetsNewVb.getInternalStatus() %>"/>
	<input type="hidden" name="MainPageCurrentPage" id="txtMainPageCurrentPage" value="<%=finAdjOffsetsNewVb.getCurrentPage() %>"/>
	<input type="hidden" name="MainPageTotalRows" id="txtMainPageTotalRows" value="<%=finAdjOffsetsNewVb.getTotalRows() %>"/>
	<input type="hidden" name="txtRecodCount" value="<%=intRecCount%>"/>
	<input type="hidden" name="isPagination" id="isPagination" value="false"/>
	<input type="hidden" id="reviewEnable" name="reviewEnable" value="<%= finAdjOffsetsNewVb.isReviewEnable()%>" />
	<input type="hidden" name="htxtoffset" value="<%=intRecCount == 0 ? 1: intRecCount%>">
	<input type="hidden" id="txtPendingRecordsCount" value="<%= finAdjOffsetsNewVb.getPendingRecordsCount()%>"/>
	<input type="hidden" id="txtOffsetRecordsCount" value="<%= finAdjOffsetsNewVb.getOffsetRecordsCount()%>"/>
	<input type="hidden" id="idPreviousActionType" name="previousActionType" />
	<input type="hidden" name="dateCreation" value="<%=finAdjOffsetsNewVb.getDateCreation()%>"/>
	<input type="hidden" name="dateLastModified" value="<%=finAdjOffsetsNewVb.getDateLastModified()%>"/>
	<input type="hidden" name="maker" value="<%=finAdjOffsetsNewVb.getMaker()%>"/>
	<input type="hidden" name="finFrmFilterStatus" id="txtFinFrmFilterStatus" value="<%=finAdjOffsetsNewVb.getFinFrmFilterStatus()%>"/>
	<input type="hidden" name="reviewEnableVal" value="<%=finAdjOffsetsNewVb.isReviewEnable()%>"/>
	<input type="hidden" name="csrfPreventionSalt" id="txtCsrfPreventionSalt" value="<c:out value='${csrfPreventionSalt}'/>"/>

	
	<table border="0" id="tableID" width="100%" cellpadding="0" cellspacing="1">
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
									if (finAdjOffsetsNewVb.getRecordIndicator() == vObjNumTab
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
						<%if(finAdjOffsetsNewVb.getFinAdjOffsetStatus()==20){%>
						<%if(actionType=="QueryResults" || actionType=="Validate"){ %>
						<%errorLable = true;%>
						<%}}%>
						<%if(errorLable == true){%>
						<a onclick="fnErrorRecord()" style="padding-left:5px;color: red;text-decoration: underline;cursor: pointer;">Errors</a>
						<%}%>
					</td>
			</tr>
			<tr>
				<td id="tdID" nowrap><message:message code="status" /></td>
				<td id="tdID">
					
						<select class='chosen-select' name="finAdjOffsetStatus" id="lstFinAdjOffsetStatus"
							style="width: 255px;">
							<option value="-1"><message:message code="select" /></option>
							<%
								for (Ctr = 0; Ctr < statusArrayC.size(); Ctr++) {
									vObjNumTab = (NumSubTabVb) statusArrayC.get(Ctr);
									if (finAdjOffsetsNewVb.getFinAdjOffsetStatus() == vObjNumTab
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
							<option value="-1"><message:message code="select" /></option>
							<%
								for (Ctr = 0; Ctr < postedStatusArrayC.size(); Ctr++) {
									vObjAlphaTab = (AlphaSubTabVb) postedStatusArrayC.get(Ctr);
									if (finAdjOffsetsNewVb.getPostedStatus().equalsIgnoreCase(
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
					value="<%=finAdjOffsetsNewVb.getCountry()%>" id="txtCountry"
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
					value="<%=finAdjOffsetsNewVb.getLeBook()%>" id="txtLeBook"
					name="leBook" class=" x-form-text x-form-field"> <img
					src="resources/themes/images/nav_screen_23.png" id="imgLeBook"
					class="magimg"
					onclick="fnCountryLeBook('txtCountry', 'txtLeBook', '', '<message:message code='countryLEBook' />')" />
				</td>
			</tr>
			<tr>
			<td nowrap id="tdID"><message:message code="adjReference" />&nbsp;<span
					style="color: red;">*</span></td>
				<td id="tdID"><input type="text"
					style="width: 247px; text-transform: uppercase" autocomplete="off"
					size="25" onblur="fnEnterAlphaNumber(event, this);"
					onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" maxlength="10"
					value="<%=finAdjOffsetsNewVb.getAdjReference()%>" id="txtAdjReference"
					name="adjReference" class=" x-form-text x-form-field">
				</td>
			<td nowrap id="tdID"><message:message code="supplement" /></td>
				<td id="tdID"><input type="text" style="width: 345px;"
					autocomplete="off" size="25" maxlength="60"
					value="<%=finAdjOffsetsNewVb.getSupplement()%>" id="txtSupplement"
					name="supplement" class=" x-form-text x-form-field"></td>
			</tr>
			<tr>
				<td id="tdID" nowrap><message:message code="offsetType" />&nbsp;<span
					style="color: red;">*</span></td>
				<td id="tdID">
					
						<select class='chosen-select' name="offsetType" id="lstOffsetType" style="width: 255px;">
							<option value="-1"><message:message code="select" /></option>
							<%
								for (Ctr = 0; Ctr < offsetTypeArrayC.size(); Ctr++) {
									vObjNumTab = (NumSubTabVb) offsetTypeArrayC.get(Ctr);
									if (finAdjOffsetsNewVb.getOffsetType() == vObjNumTab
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
				<td id="tdID" nowrap><message:message code="reason" /></td>
				<td id="tdID">
					
						<select class='chosen-select' name="faReasonCode" id="lstFaReasonCode"
							style="width: 353px;">
							<option value="-1"><message:message code="select" /></option>
							<%
								for (Ctr = 0; Ctr < faReasonCodeArrayC.size(); Ctr++) {
									vObjNumTab = (NumSubTabVb) faReasonCodeArrayC.get(Ctr);
									if (finAdjOffsetsNewVb.getFaReasonCode() == vObjNumTab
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
					style="width: 247px;text-transform:uppercase" maxlength="10" id="txtOriginatingOuc"
					value="<%=finAdjOffsetsNewVb.getOriginatingOuc()%>"
					onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);"
					onBlur="fnEnterAlphaNumber(event, this);"> <img
					src="images/nav_screen_23.png" id="imgtxtVisionOuc" class="magimg"
					onclick="fnVisionOuc('txtOriginatingOuc','','txtCountry','txtLeBook', '<message:message code='visionOUC'/>')" />
				</td>
				<td nowrap id="tdID"><message:message code="currencyOffset" /></td>
				<td id="tdID"><select class='chosen-select' style="width: 353px;"
					id="lstCurrencyOffset" name="currencyOffset">
						<option value="-1" ><message:message code="select" /></option>
						<option
							<%if ("Y".equalsIgnoreCase(finAdjOffsetsNewVb.getCurrencyOffset())) {%>
							selected <%}%> value="Y">Yes</option>
						<option
							<%if ("N".equalsIgnoreCase(finAdjOffsetsNewVb.getCurrencyOffset())) {%>
							selected <%}%> value="N">No</option>
				</select></td>
			</tr>
			<tr>
				<td nowrap id="tdID"><message:message code="offsetsFactor" /></td>
				<td id="tdID"><select class='chosen-select' style="width: 255px;" id="lstFdFactor"
					name="fdFactor">
						<option value="0"><message:message code="select" /></option>
						<option
							<%if ("1.00".equalsIgnoreCase(finAdjOffsetsNewVb.getFdFactor()) || "1".equalsIgnoreCase(finAdjOffsetsNewVb.getFdFactor())) {%>
							selected <%}%> value="1">1</option>
						<option
							<%if ("-1.00".equalsIgnoreCase(finAdjOffsetsNewVb.getFdFactor()) || "-1".equalsIgnoreCase(finAdjOffsetsNewVb.getFdFactor())) {%>
							selected <%}%> value="-1">-1</option>
				</select></td>
			</tr>
			<tr>
				<td id="tdID" nowrap style="padding-top: 16px"><message:message code="financialDly" /></td>
				<td id="tdID"><input type="checkbox"
					name="financialDly"
					id="txtFinancialDly"
					<%if ("y".equalsIgnoreCase(finAdjOffsetsNewVb.getFinancialDly())) {%>
					onClick="checkBoxDisableNo(this);" onChange="checkBoxDisableNo(this)"
					checked="checked" value="Y" <%}%>></td>
				<td id="tdID" nowrap style="padding-top: 16px"><message:message code="eliminationAdj" /></td>
				<td id="tdID"><input type="checkbox"
					onClick="checkBoxDisableNo(this);" onChange="checkBoxDisableNo(this)"
					name="elemintationAdj"
					id="txtElemintationAdj"
					<%if ("y".equalsIgnoreCase(finAdjOffsetsNewVb.getElemintationAdj())) {%>
					checked="checked" value="Y" <%}%>></td>
			</tr>
			<tr>
				<td id="tdID" nowrap style="padding-top: 16px"><message:message code="minorityInterest" /></td>
				<td id="tdID" style="padding-top: 11px"><input type="checkbox"
					onClick="checkBoxDisableNo(this);" onChange="checkBoxDisableNo(this)"
					name="minorityInterestFlag"
					id="txtMinorityInterestFlag"
					<%if ("y".equalsIgnoreCase(finAdjOffsetsNewVb.getMinorityInterestFlag())) {%>
					checked="checked" value="Y" <%}%>>
				</td>
								<td id="tdID" nowrap><message:message code="balType" /></td>
				<td id="tdID">
					
						<select class='chosen-select' name="balType" id="lstBalType" style="width: 353px;">
							<option value="-1"><message:message code="select" /></option>
							<%
								for (Ctr = 0; Ctr < balTypeArrayC.size(); Ctr++) {
									vObjNumTab = (NumSubTabVb) balTypeArrayC.get(Ctr);
									if(finAdjOffsetsNewVb.getBalType() == ""  || finAdjOffsetsNewVb.getBalType() == null){
										finAdjOffsetsNewVb.setBalType("-1");
									}
									if (Integer.parseInt(finAdjOffsetsNewVb.getBalType())==(vObjNumTab.getNumSubTab())) {
							%>
							<option Selected value="<%=vObjNumTab.getNumSubTab()%>">
								<%=vObjNumTab.getDescription().trim()%></option>
							<%
								}else {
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
	</table>
	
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
	document.frmFinAdjOffsetsNew.htxtoffset.value = <%=gridTableList.size()%>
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
							<% if (finAdjOffsetsNewVb.getMaker() != 0){%> <%=finAdjOffsetsNewVb.getMaker()%> 
							<input type="hidden" name="htxtmainverifier" value="<%=finAdjOffsetsNewVb.getMaker()%>"/><%}%>					
						</td>
						<td nowrap width="33.3%" style="padding-top:3px;padding-bottom:3px;">
							<b><message:message code="name"/>&nbsp;:&nbsp;&nbsp;</b>
							<% if (finAdjOffsetsNewVb.getMaker() != 0){%> <%=finAdjOffsetsNewVb.getMakerName()%> <%}%>
							<input type="hidden" name="makerName" value="<%=finAdjOffsetsNewVb.getMakerName()%>"/>
						</td>
						<td nowrap style="float: right;padding-top:3px;padding-bottom:3px; padding-right: 10px;">
							<div style="width:190px;text-align: left;">
								<b><message:message code="dateCreated"/>&nbsp;&nbsp;:&nbsp;&nbsp;</b>
								<%=finAdjOffsetsNewVb.getDateCreation()%>
								<input type="hidden" name="dateCreation" value="<%=finAdjOffsetsNewVb.getDateCreation()%>"/>
							</div>
						</td>
					</tr>
			</table>
			<table border="0"  cellpadding="0" cellspacing="0"  id="makerTable1" width="98%">
					<tr style="background-color: #C9D8EB;">
					<td nowrap width="43.3%" style="padding-left:10px;padding-top:3px;padding-bottom:3px;">
						<b><message:message code="verifier" />&nbsp;:&nbsp;&nbsp;</b>
						<%if (finAdjOffsetsNewVb.getVerifier() != 0){%> <%=finAdjOffsetsNewVb.getVerifier()%> 
						<input type="hidden" name="htxtmainverifier" value="<%=finAdjOffsetsNewVb.getVerifier()%>"/><%}%>					
					</td>
					<td nowrap width="33.3%" style="padding-top:3px;padding-bottom:3px;">
						<b><message:message code="name" />&nbsp;:&nbsp;&nbsp;</b>
						<% if (finAdjOffsetsNewVb.getVerifier() != 0){%> <%=finAdjOffsetsNewVb.getVerifierName()%> <%}%>
						<input type="hidden" name="verifierName" value="<%=finAdjOffsetsNewVb.getVerifierName()%>"/>
					</td>
					<td nowrap style="float: right;padding-top:3px;padding-bottom:3px; padding-right: 10px;">
						<div style="width:190px;text-align: left;">
							<b><message:message code="dateModified" />&nbsp;:&nbsp;&nbsp;</b>
							<%=finAdjOffsetsNewVb.getDateLastModified()%>
							<input type="hidden" name="dateLastModified" value="<%=finAdjOffsetsNewVb.getDateLastModified()%>"/>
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
			actionType = '<%=finAdjOffsetsNewVb.getPreviousActionType()%>';
			showAlert("<message:message code='error' javaScriptEscape='true' />", "<%=strResult%>", 'error', '');
		</script>	
<%}else if("S".equalsIgnoreCase(strSeverity)){%>
		<script>
			document.frmFinAdjOffsetsNew.txtMainPageTotalRows.value = 0;
			showAlert("<message:message code='success' javaScriptEscape='true' />", "<%=strResult%>", '', '');
			enableFormItems(true);
			document.getElementById("divMakerVerifier").style.display='none';
		</script>
<%}
	}
if(finAdjOffsetsNewVb.getTotalRows() >= 0 && "S".equalsIgnoreCase(strSeverity) && !"Clear".equalsIgnoreCase(actionType)){ %>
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