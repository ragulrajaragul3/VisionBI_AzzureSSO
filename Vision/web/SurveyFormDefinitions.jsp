<%@page import="com.vision.util.CommonUtils"%>
<%@page import="org.dom4j.Document"%>
<%@page import="com.vision.util.ValidationUtil"%>
<%@include file="taglib_includes.jsp" %>
<%@include file="MagnifierFunction.jsp"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@page import="com.vision.wb.VisionVariablesWb"%>
<%@page import="com.vision.wb.SurveyDefinitionWb"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.vb.SurveyDefinitionVb"%>
<%@page import="com.vision.vb.SurveyDefinitionDetailsVb"%>
<%@page import="com.vision.vb.SurveyAssignmentVb"%>
<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@include file="StringUtils.jsp"%>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<%	/* JSP Variables Initialisation */
	int intRecCount        = 0;
	int intRecCount1        = 0;
  	String actionType = "Clear";
  	String strMakerName       = "";
  	String strResult = "";
  	String strSeverity = "S";
  	int Ctr =0;
  	int pageSize = 20;
	String strVerifierName    = "";
	ExceptionCode exceptionCode = null;
	SurveyDefinitionVb surveyDefinitionVb = null;
	ArrayList<SurveyDefinitionDetailsVb> surveyProcessDetailsAC = null;
	ArrayList<SurveyAssignmentVb> surveyAssignmentAC = null;
	NumSubTabVb vObjNumTab   = null;
	AlphaSubTabVb vObjAlphaTab = null;
	ArrayList tempArrayC = null;
	ArrayList statusAC = null;
	ArrayList surveyProcessStatusAC = null;
	ArrayList recordIAC = null;
	ArrayList meConversionAC = null;
	ArrayList financialDataRequiredAC = null;
	ArrayList lebAttribute1AC = null;
	ArrayList lebAttribute2AC = null;
	ArrayList lebAttribute3AC = null;
	ArrayList recordTypeAC = null;
	ArrayList assessmentStatusAC = null;
	int maximumKpis = 0;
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
			assessmentStatusAC = (ArrayList) list.get(2);
			surveyProcessStatusAC = (ArrayList) list.get(3);
			maximumKpis = (Integer) list.get(7);
		}		
	}
	if("Clear".equalsIgnoreCase(actionType)){
		surveyDefinitionVb = new SurveyDefinitionVb();
		surveyProcessDetailsAC = new ArrayList();
		SurveyDefinitionDetailsVb surveyDefinitionDetailsVb= new SurveyDefinitionDetailsVb();
		surveyProcessDetailsAC.add(surveyDefinitionDetailsVb);
		surveyDefinitionVb.setSurveryDefDetails(surveyProcessDetailsAC);
		surveyAssignmentAC = new ArrayList();
		SurveyAssignmentVb surveyAssignmentVb= new SurveyAssignmentVb();
		surveyAssignmentAC.add(surveyAssignmentVb);
		surveyDefinitionVb.setSurveryAsignmentDetails(surveyAssignmentAC);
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
		surveyDefinitionVb = (SurveyDefinitionVb)exceptionCode.getOtherInfo();
		actionType = exceptionCode.getActionType();
		
		surveyProcessDetailsAC = (ArrayList)exceptionCode.getResponse();
		intRecCount = surveyProcessDetailsAC.size();

		surveyAssignmentAC = (ArrayList)exceptionCode.getRequest();
		intRecCount1 = surveyAssignmentAC.size();
	}
	if(request.getAttribute("QueryResults") != null){
		List queryList = (ArrayList)request.getAttribute("QueryResults");
		actionType = (String)queryList.get(0);
		exceptionCode = (ExceptionCode)queryList.get(1);
		surveyDefinitionVb = (SurveyDefinitionVb)exceptionCode.getOtherInfo();
		tempArrayC  = (ArrayList)exceptionCode.getResponse();
		surveyProcessDetailsAC = (ArrayList)tempArrayC.get(0);
		surveyAssignmentAC = (ArrayList)tempArrayC.get(1);
		if(exceptionCode.getErrorCode() == 1){ 
			strSeverity = "S";
		}else{
			strSeverity = "F";
			strResult = exceptionCode.getErrorMsg(); 
		}
		intRecCount = surveyProcessDetailsAC.size();
		intRecCount1 = surveyAssignmentAC.size();
	}
	//String popup  ="";
	
	
String strLastMove     = "";
	int intDisplaySize     = 20;
	int intPreviousCount   = 0;
	int intNextCount       = 0;
	long totalRows = surveyDefinitionVb.getTotalRows();
	int index = (surveyDefinitionVb.getCurrentPage()==0 ? 1: surveyDefinitionVb.getCurrentPage());
	ResourceBundle rsb = CommonUtils.getResourceManger();
 	String displayMessage = (((index-1) * pageSize) +1)+"    "+ CommonUtils.getErrorMsg("to ",rsb) +"    "+ ((index * pageSize) > surveyDefinitionVb.getTotalRows() ? surveyDefinitionVb.getTotalRows() : (index * pageSize)) +"    "+ CommonUtils.getErrorMsg("of ",rsb) +"    "+ surveyDefinitionVb.getTotalRows();
 	
 	String displayMessageRouting = 1 +"    "+ CommonUtils.getErrorMsg("to ",rsb) +"    "+ surveyAssignmentAC.size() +"    "+ CommonUtils.getErrorMsg("of ",rsb) +"    "+ surveyAssignmentAC.size();
	
	%>
<script type="text/javascript" src="js/jquery.dataTables.js"></script>

<script>
var dbStatus = '<%=surveyDefinitionVb.getDbStatus()%>';
screenVerificationReqd = '<%=surveyDefinitionVb.isVerificationRequired()%>';
actionType = '<%=actionType%>';

status = '<%=surveyDefinitionVb.getSdStatus()%>'
sdStatus = '<%=surveyDefinitionVb.getSdStatus()%>';
oldStatus = '<%=surveyDefinitionVb.getSurveryDefStatus()%>' 
isSurveyFormScreen=true;
dynamicRowsSize = '<%=intRecCount == 0 ? 1: intRecCount%>';
dynamicRowsSize = '<%=intRecCount1 == 0 ? 1: intRecCount1%>';
recordMaker = '<%=surveyDefinitionVb.getMaker()%>';
var intInitIndex = <%if(surveyProcessDetailsAC.size()<=0){%>0<%}else{%><%=surveyProcessDetailsAC.size() > intDisplaySize ? intDisplaySize : surveyProcessDetailsAC.size()-1 %><%}%>;
var intInitIndex1 = <%if(surveyAssignmentAC.size()<=0){%>0<%}else{%><%=surveyAssignmentAC.size() > intDisplaySize ? intDisplaySize : surveyAssignmentAC.size()-1 %><%}%>;
window.history.forward(-1);

function fnUpdateRestrication(){
	if(updateRestriction == "Y"){
		if(stringHasValue(updateRestCountry)){
			document.frmSurveyFormDefintions.txtCountry.value = updateRestCountry;
			document.frmSurveyFormDefintions.txtCountry.disabled = true;
			$("#imgCountry").removeAttr('onclick');
			$("#imgCountry").css('cursor','default');
		}
		if(stringHasValue(updateRestLeBook)){
			document.frmSurveyFormDefintions.txtLeBook.value = updateRestLeBook;
			document.frmSurveyFormDefintions.txtLeBook.disabled = true;
			$("#imgLeBook").removeAttr('onclick');
			$("#imgLeBook").css('cursor','default');
		}
	}
}

function disableKeyFields(disableValue){
	for(var idx = 0;idx < document.frmSurveyFormDefintions.txtOffsetAppraiser.value;idx++){
		document.getElementById('lstAssignmentStatus'+idx).disabled = disableValue;
		document.getElementById('txtStaffId'+idx).disabled = disableValue;
		if(disableValue){
			$("#imgAppriaserId"+idx).removeAttr('onclick');
			$("#imgAppriaserId"+idx).css('cursor','default');
			$("#imgAppriaserId"+idx).css('display','none');
			
		}
	}
	for(var idx1 = 0;idx1 < document.frmSurveyFormDefintions.htxtoffset.value;idx1++){
		document.getElementById('txtQuestionId'+idx1).disabled = disableValue;
		if(disableValue){
			$("#imgKpiId"+idx1).removeAttr('onclick');
			$("#imgKpiId"+idx1).css('cursor','default');
			$("#imgKpiId"+idx1).css('display','none');
			
		}
	}
	document.frmSurveyFormDefintions.txtCountry.disabled = disableValue;
	document.frmSurveyFormDefintions.txtLeBook.disabled = disableValue;	
	document.frmSurveyFormDefintions.txtSurveryDefId.disabled = disableValue;
	document.frmSurveyFormDefintions.txtVisionOuc.disabled = disableValue;	
	document.frmSurveyFormDefintions.txtVisionOucDesc.disabled = disableValue;
	if(disableValue == true){
		$("#imgCountry").removeAttr('onclick');
		$("#imgCountry").css('cursor','default');
		$("#imgLeBook").removeAttr('onclick');
		$("#imgLeBook").css('cursor','default');
		$("#imgVisionOuc").removeAttr('onclick');
		$("#imgVisionOuc").css('cursor','default');
		$("#imgVisionOucDesc").removeAttr('onclick');
		$("#imgVisionOucDesc").css('cursor','default');
		
	}
	
	if(disableValue == false){
		$("#imgCountry").css('cursor','pointer');
		$("#imgCountry").attr( "onclick", "fnCountryLeBook('txtCountry', 'txtLeBook', '', '<message:message code='countryLEBook' />')");
		$("#imgLeBook").css('cursor','pointer');
		$("#imgLeBook").attr( "onclick", "fnCountryLeBook('txtCountry', 'txtLeBook', '', '<message:message code='countryLEBook' />')");
		$("#imgVisionOuc").css('cursor','pointer');
		$("#imgVisionOuc").attr( "onclick", "fnVisionOucLocal('txtVisionOuc', 'txtVisionOucDesc', '', '<message:message code='visionOUC' />')");
		$("#imgVisionOucDesc").css('cursor','pointer');
		$("#imgVisionOucDesc").attr( "onclick", "fnVisionOucLocal('txtVisionOuc', 'txtVisionOucDesc', '', '<message:message code='visionOUC' />')");
	}
	document.frmSurveyFormDefintions.lstRecordIndicator.disabled = disableValue;
	$('#lstRecordIndicator').trigger("liszt:updated");
	document.frmSurveyFormDefintions.lstSdStatus.disabled = disableValue;
	$('#lstSdStatus').trigger("liszt:updated");
/* 
	for(i = 0;i < document.frmSurveyFormDefintions.htxtoffset.value; i++){
		  document.getElementById("txtQuestionId"+i).disabled = disableValue;
		 }
		 for(var j=0;j <= document.frmSurveyFormDefintions.txtOffsetAppraiser.value; j++){
		  document.getElementById("txtStaffId"+j).disabled = disableValue;
		 } */
		 
}
function fnClear(){
$("#txtCsrfPreventionSalt").prop("disabled",false);
	fnSubmitForm("clearSurveyFormDefinition.html","frmSurveyFormDefintions");
}
function fnCopy(){
	document.getElementById('idPreviousActionType').value = 'Copy';
	document.getElementById("divMakerVerifier1").style.display='none';
	fnSetProfile('<%=surveyDefinitionVb.getRecordIndicator() == -1 ? 0 : surveyDefinitionVb.getRecordIndicator()%>','Copy','<%=surveyDefinitionVb.isVerificationRequired()%>','<%=surveyDefinitionVb.getMaker()%>',currentMaker, pAdd, pModify, pDelete, pInquiry, pVerification, actionSeverity);	
	disableKeyFields(false);
	$('#addRowGridKpi').css('display','block');
	$('#addRowGridApp').css('display','block');
	fnUpdateRestrication();
}
function fnApprove(){
	if(fnValidate('Approve')){
		fnSubmitForm("approveSurveyFormDefinition.html","frmSurveyFormDefintions");
	}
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
			fnSubmitForm("querySurveyFormDefinition.html","frmSurveyFormDefintions");	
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
		queryString = $("#frmSurveyFormDefintions").serialize();
		document.getElementById('lightcontent').style.display='block';
		document.getElementById('fadecontent').style.display='block';		
	    if(ajx_req1){
		  	ajx_req1.abort();
	   	}
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'queryPopupSurveyFormDefinition.html?'+queryString,
		 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		 	 beforeSend: function (){
		 	  		document.getElementById('lightcontent').style.display='none';
					document.getElementById('fadecontent').style.display='none';	
       		    showProgressBar();
    	 	  },complete: function (){
    	 		 fnAdjustColumns();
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
	var surveryDefId = '';
	if(document.getElementById('txtSurveryDefId')){
		surveryDefId=document.getElementById('txtSurveryDefId').value;
	}
	if(document.getElementById('txtCountry')){
		country=document.getElementById('txtCountry').value;
	}
	if(document.getElementById('txtLeBook')){
		leBook=document.getElementById('txtLeBook').value;
	}	
	var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
	var queryString='';
	queryString=queryString+'surveryDefId='+surveryDefId;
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
 	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'reviewSurveyFormDefinition.html?'+queryString,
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
function fnValidate(operation){
	if(!stringHasValue(document.getElementById('txtCountry').value)){
		showAlert("<message:message code='country' javaScriptEscape='true' />", "<message:message code='alertCountry' javaScriptEscape='true' />", "error", 'txtCountry');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtLeBook').value)){
		showAlert("<message:message code='leBook' javaScriptEscape='true' />", "<message:message code='alertlebook' javaScriptEscape='true' />", "error", 'txtLeBook');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtSurveryDefId').value)){
		showAlert("<message:message code='surveyDefinitionId' javaScriptEscape='true' />", "<message:message code='alertPleaseEntervalueforDefinitionId' javaScriptEscape='true' />", "error", 'txtSurveryDefId');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtTitle').value)){
		showAlert("<message:message code='title' javaScriptEscape='true' />", "Please enter value for Title", "error", 'txtTitle');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtDescription').value)){
		showAlert("<message:message code='description' javaScriptEscape='true' />", "<message:message code='alertDescription' javaScriptEscape='true' />", "error", 'txtDescription');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtVisionOuc').value)){
		showAlert("<message:message code='visionOUC' javaScriptEscape='true' />", "Please enter value for Vision OUC ", "error", 'txtVisionOuc');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtAssessmentStart').value)){
		showAlert("Appraisal Start", "Please enter value for Appraisal Start", "error", 'txtAssessmentStart');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtassessmentEnd').value)){
		showAlert("Appraisal End", "Please enter value for Appraisal End", "error", 'txtassessmentEnd');
		return false;
	}
	if(stringHasValue(document.getElementById('txtAssessmentStart').value) > stringHasValue(document.getElementById('txtassessmentEnd').value)){
		showAlert("<message:message code='appraisalStart' javaScriptEscape='true' />", "<message:message code='alertAppraisalStartEndDate' javaScriptEscape='true' />", 'error', 'txtassessmentEnd');		
		return false;
	}
	if(stringHasValue(document.getElementById('txtAssessmentStart').value) < stringHasValue(document.getElementById('txtassessmentEnd').value)){
		showAlert("<message:message code='appraisalStart' javaScriptEscape='true' />", "<message:message code='alertAppraisalToDate' javaScriptEscape='true' />", 'error', 'txtassessmentEnd');		
		return false;
	}
	if(!stringHasValue(document.getElementById('txtVisionOuc').value)){
		showAlert("<message:message code='visionOUC' javaScriptEscape='true' />", "Please enter value for Vision OUC ", "error", 'txtVisionOuc');
		return false;
	}
	if(document.getElementById('lstSdStatus').value =='-1'){
		document.getElementById('lstSdStatus').value = 0;
		$('#lstSdStatus').trigger("liszt:updated");
	}
	if(document.getElementById('lstSurveryDefStatus').value =='-1'){
		document.getElementById('lstSurveryDefStatus').value = 0;
		$('#lstSurveryDefStatus').trigger("liszt:updated");
	}
	var flag = false;
	array= new Array();
	array1= new Array();
	var flagAppraiser = false;
	var intCount = document.frmSurveyFormDefintions.htxtoffset.value;
	
	var appraiserCount =document.frmSurveyFormDefintions.txtOffsetAppraiser.value;
	for (intidx=0 ; intidx < intCount ; intidx++){
		if(document.getElementById("chkQust"+intidx).checked){
			flag = true;
			if(!fnDoValidate(intidx)){return false;};
		}
		array.push(document.getElementById("txtQuestionId" + intidx).value);
	}
	if(!flag && operation == "Add"){
		showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertPleaseselectAtleastoneQuestionAssignment' javaScriptEscape='true' />", 'error', '');
		tabs.setActiveTab(0);
		return false;
	}
	for(var i=0;i<array.length;i++){
		for(var j=i+1;j<array.length;j++){
			if(array[i]==array[j]){
				$.msgBox({
				    title:"<message:message code='questionId' javaScriptEscape='true' />",
				    content:"<message:message code='alertQuestionAlreadyPresent' javaScriptEscape='true' />",
				    type:"error"
				});		
				return false;
			}
		}
	}
	for (intAppraiseridx=0 ; intAppraiseridx < document.frmSurveyFormDefintions.txtOffsetAppraiser.value ; intAppraiseridx++){
		/* if($('#tabAppraiser > tbody > tr#'+intAppraiseridx+'')){ */
		if(document.getElementById("chkAssigment"+intAppraiseridx).checked){
			flagAppraiser = true;
			if(!fnDoValidateRouting(intAppraiseridx)){return false;};
		}
		/* } */
		if(document.getElementById("txtStaffId" + intAppraiseridx)){
			array1.push(document.getElementById("txtStaffId" + intAppraiseridx).value);
		}
		
	}
	for(var i=0;i<array1.length;i++){
		for(var j=i+1;j<array1.length;j++){
			if(stringHasValue(array1[i])){
				if(array1[i]==array1[j]){
					$.msgBox({
					    title:"<message:message code='appraiserId' javaScriptEscape='true' />",
					    content:"<message:message code='alertAlreadyStaffPresent' javaScriptEscape='true' />",
					    type:"error"
					});		
					return false;
				}
			}
		}
	}
	if(!flagAppraiser && operation == "Add"){
		showAlert("<message:message code='error' javaScriptEscape='true' />", "Please select atleast one value for Participant Assignment", 'error', '');
		tabs.setActiveTab(1);
		return false;
	}
	
	return true;
}

function fnAdd(){
	if(fnValidate('Add')){
		if(document.getElementById('lstSurveryDefStatus').value != 0){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertAdditionofonlyactiverecordisallowed' javaScriptEscape='true' />", 'error', 'lstSurveryDefStatus');			
			return false;
		}
		/* for(var i = 0;i < $('#txtOffsetAppraiser').val();i++){
			document.getElementById('lstSurveyAssignmentStatus'+intAppraiseridx).value = 1;
			$('#lstSurveyAssignmentStatus'+intAppraiseridx).trigger("liszt:updated");
		} */
		fnSubmitForm("addSurveyFormDefinition.html","frmSurveyFormDefintions");
	}
}

function fnModify(){
	if(fnValidate('Modify')){
		if(dbStatus == 9 && document.getElementById('lstSurveryDefStatus').value == 9){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertCannotmodifyadeletedrecord' javaScriptEscape='true' />", 'error', 'lstSurveryDefStatus');			
			return false;
		}
		if(document.getElementById('lstSurveryDefStatus').value == 9){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertDeleteStatuscannotbesetthroughModifyoption' javaScriptEscape='true' />", 'error', 'lstSurveryDefStatus');
			return false;
		}
		if ((!(dbStatus == 0)) && (!(document.getElementById('lstSurveryDefStatus').value == 0))){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertModifyallowedonlyforActiveRecord' javaScriptEscape='true' />", 'error', 'lstSurveryDefStatus');			
			return false;
		}
		if(document.getElementById('lstSurveryDefStatus').value != 0 && document.getElementById('lstSurveryDefStatus').value == 0){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertAdditionofonlyactiverecordisallowed' javaScriptEscape='true' />", 'error', 'lstSurveryDefStatus');			
			return false;
		}
		for(var i = 0;i < $('#txtOffsetAppraiser').val();i++){
			document.getElementById('lstAssignmentStatus'+i).value = 1;
			$('#lstAssignmentStatus'+i).trigger("liszt:updated");
		}
		fnSubmitForm("modifySurveyFormDefinition.html","frmSurveyFormDefintions");
	}
}
function fnSurveyClose(operation){
	fnSubmitForm("closeSurveyFormDefinition.html","frmSurveyFormDefintions");
}

function fnDoValidate(intidx){
	tabs.setActiveTab(0);
	if(!stringHasValue(document.getElementById('txtDetSeq'+ intidx).value)){
		showAlert("<message:message code='sequence' javaScriptEscape='true' />", "<message:message code='alertPleaseEnterValueForSequence' javaScriptEscape='true' />", 'error', 'txtDetSeq'+ intidx);		
		return false;
	}
    if (!stringHasValue(document.getElementById('txtQuestionId'+ intidx).value)){
    	showAlert("<message:message code='questionId' javaScriptEscape='true' />", "Please enter value for QuestionId", 'error', "txtQuestionId"+ intidx);
		return false;
    }
    if (document.getElementById('lstSurveryDefDetStatus'+ intidx).value == '-1'){
    	document.getElementById('lstSurveryDefDetStatus'+ intidx).value = 0;
    	$('#lstSurveryDefDetStatus'+intidx).trigger("liszt:updated");
    }
	return true;
} 
function fnDoValidateRouting(intAppraiseridx){
	if(!stringHasValue(document.getElementById('txtCountry').value)){
		showAlert("<message:message code='country' javaScriptEscape='true' />", "<message:message code='alertCountry' javaScriptEscape='true' />", "error", 'txtCountry');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtLeBook').value)){
		showAlert("<message:message code='leBook' javaScriptEscape='true' />", "<message:message code='alertlebook' javaScriptEscape='true' />", "error", 'txtLeBook');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtSurveryDefId').value)){
		showAlert("<message:message code='surveyDefinitionId' javaScriptEscape='true' />", "<message:message code='alertPleaseEntervalueforDefinitionId' javaScriptEscape='true' />", "error", 'txtSurveryDefId');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtTitle').value)){
		showAlert("<message:message code='title' javaScriptEscape='true' />", "Please enter value for Title", "error", 'txtTitle');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtDescription').value)){
		showAlert("<message:message code='question' javaScriptEscape='true' />", "<message:message code='alertDescription' javaScriptEscape='true' />", "error", 'txtDescription');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtVisionOuc').value)){
		showAlert("<message:message code='visionOUC' javaScriptEscape='true' />", "Please enter value for Vision OUC ", "error", 'txtVisionOuc');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtAssessmentStart').value)){
		showAlert("Appraisal Start", "Please enter value for Appraisal Start", "error", 'txtAssessmentStart');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtassessmentEnd').value)){
		showAlert("Appraisal End", "Please enter value for Appraisal End", "error", 'txtassessmentEnd');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtVisionOuc').value)){
		showAlert("<message:message code='visionOUC' javaScriptEscape='true' />", "Please enter value for Vision OUC ", "error", 'txtVisionOuc');
		return false;
	}
	if(document.getElementById('lstSdStatus').value =='-1'){
		document.getElementById('lstSdStatus').value = 0;
		$('#lstSdStatus').trigger("liszt:updated");
	}
	 if(document.getElementById('lstSurveryDefStatus').value =='-1'){
		document.getElementById('lstSurveryDefStatus').value = '0';
		$('#lstSurveryDefStatus').trigger("liszt:updated");
	}
	if(document.getElementById('lstSurveyAssignmentStatus'+intAppraiseridx).value =='-1'){
		document.getElementById('lstSurveyAssignmentStatus'+intAppraiseridx).value = 0;
		$('#lstSurveyAssignmentStatus'+intAppraiseridx).trigger("liszt:updated");
	}
	if(document.getElementById('lstAssignmentStatus'+intAppraiseridx).value =='-1'){
		document.getElementById('lstAssignmentStatus'+intAppraiseridx).value = 1;
		$('#lstAssignmentStatus'+intAppraiseridx).trigger("liszt:updated");
	}
	
	
	tabs.setActiveTab(1);
	if(document.getElementById('txtStaffId'+ intAppraiseridx)){
		if(!stringHasValue(document.getElementById('txtStaffId'+ intAppraiseridx).value)){
			showAlert("<message:message code='appraiserId' javaScriptEscape='true' />", "<message:message code='alertPleaseentervalueforAppraiserStaffId' javaScriptEscape='true' />", 'error', 'txtStaffId'+ intAppraiseridx);		
			return false;
		}
	}
	return true
}
function fnDelete(){
	if(fnValidate('Delete')){
		if (dbStatus == 9){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertRecordhasalreadybeendeleted' javaScriptEscape='true' />", 'error', 'lstSurveryDefStatus');			
			return false;
		}
		fnSubmitForm("deleteSurveyFormDefinition.html","frmSurveyFormDefintions");
	}
}


 
function fnReject(){
	if(fnValidate('Reject')){
		fnSubmitForm("rejectSurveyFormDefinition.html","frmSurveyFormDefintions");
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
	fnSubmitForm("querySurveyFormDefinition.html","frmSurveyFormDefintions");
}
function fnClearCountry(){
	if(!stringHasValue(document.getElementById('txtCountry').value)){
		document.getElementById('txtLeBook').value = "";	
	}
}
function fnTemplateId(txtRatingTemplateId,txtTemplateDesc,title){
	var query = "SELECT RATING_TEMPLATE_ID, DESCRIPTION FROM KPI_RATING_TEMPLATE WHERE RT_STATUS=0";
	var templateId = document.getElementById(txtRatingTemplateId).value;
	if(stringHasValue(templateId)){
		query =  query+" AND RATING_TEMPLATE_ID LIKE ___"+templateId+"--- ";
	}
	query = query + " ORDER BY RATING_TEMPLATE_ID";
	fnQueryString(txtRatingTemplateId,'', txtTemplateDesc, "<message:message code='ratingTemplateId'/>", "<message:message code='description'/>", '', title, query, 0);
}
function fnChangedRecord(intRecordno) {
	document.getElementById("chkQust"+intRecordno).checked = true;
}

function fnChangedRecord1(intRecordno1) {
	document.getElementById("chkAssigment"+intRecordno1).checked = true;
}
function positionCheck(pos){
	if((pos == 0) || (pos == 1) || (pos == 2) || (pos == 3) || (pos == 4) || (pos == 5) || (pos == 6) || (pos == 7) || (pos == 8) || (pos == 9)){
		return false;
	}
	return true;	
}

function fnCheckAll(chkAllName){
	var eles =document.getElementsByTagName('input');
	var flag=false;
	for(var i=0;i<eles.length;i++){
		if(eles[i].type != 'checkbox' || eles[i].name.substr(0,7) !='chkQust'  || eles[i].name == 'chkAll' || eles[i].name == 'chkAllAssigment'){
			continue;
		}
		eles[i].checked=document.getElementById(chkAllName).checked;
	} 	
} 

function fnCheckAllAssignment(chkAllName){
	var eles =document.getElementsByTagName('input');
	var flag=false;
	for(var i=0;i<eles.length;i++){
		if(eles[i].type != 'checkbox' || eles[i].name.substr(0,12) !='chkAssigment' || eles[i].name == 'chkAll' || eles[i].name == 'chkAllAssigment'){
			continue;
		}
		eles[i].checked=document.getElementById(chkAllName).checked;
	} 	
}
function navPageMain(d){
	var index = parseInt(document.getElementById("txtMainPageCurrentPage").value);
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
	fnSubmitForm("querySurveyFormDefinition.html","frmSurveyFormDefintions");
}
function enableFormItems(booleanValue){
	var limit = document.frmSurveyFormDefintions.elements.length;
	for (i=0;i<limit;i++) {
		document.frmSurveyFormDefintions.elements[i].disabled = booleanValue;
	}
	var intCount = document.frmSurveyFormDefintions.htxtoffset.value;
}

function fnDisplayPopUp(title,val){
		win = new Ext.Window({
    closeAction: 'hide',
    title: title,
    contentEl:'Popupdiv1',
    resizable: true,
    layout: 'fit',
    plain: true,
    modal:true,
    width:500,
    height: 300,
    draggable:true
});
win.show(this);
$('#Popupdiv1').html(val);
}

function fnMultiSelectQuestion(intIndex){
	for(var a=0;a < $('#qusAssignmentTab > tbody > tr').length;a++){
		if(stringHasValue($('#txtQuestionId'+a).val())){
			var getQuestionGrid=new Array();
			getQuestionGrid.push($('#QuestionArray').val());
			getQuestionGrid=getQuestionGrid.join(',').split(',');
		    var checkGrid = getQuestionGrid.indexOf($('#txtQuestionId'+a).val());
			if(checkGrid == '-1'){
				if(!stringHasValue($('#QuestionArray').val())){
					$('#QuestionArray').val($('#txtQuestionId'+a).val());
					$('#QuestionDescArray').val($('#txtQuestionDesc'+a).val())
				}else{
					$('#QuestionArray').val($('#QuestionArray').val()+","+$('#txtQuestionId'+a).val());
					$('#QuestionDescArray').val($('#QuestionDescArray').val()+"|"+$('#txtQuestionDesc'+a).val());
				}
			}
		}
	}
	if(!stringHasValue(document.getElementById('txtCountry').value)){
		showAlert("<message:message code='country' javaScriptEscape='true' />", "<message:message code='alertCountry' javaScriptEscape='true' />", "error", 'txtCountry');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtLeBook').value)){
		showAlert("<message:message code='leBook' javaScriptEscape='true' />", "<message:message code='alertlebook' javaScriptEscape='true' />", "error", 'txtLeBook');
		return false;
	}
	var country = '';
	var leBook = '';
	var questionId = '';
	if(document.getElementById('txtCountry')){
		country=document.getElementById('txtCountry').value;
	}
	if(document.getElementById('txtLeBook')){
		leBook=document.getElementById('txtLeBook').value;
	}
	if(document.getElementById('txtQuestionId'+intIndex).value){
		questionId = document.getElementById('txtQuestionId'+intIndex).value;
	}
	var queryString='';
	var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
	queryString=queryString+'&country='+country;
	queryString=queryString+'&leBook='+leBook;
	queryString=queryString+'&questionId='+questionId;
	queryString=queryString+'&csrfPreventionSalt='+saltToken;
    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'MultiSelectQuestion.html?'+queryString,
    
	    type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	    beforeSend: function (){
		 	document.getElementById('lightcontentselect').style.display='none';
    		document.getElementById('fadecontentselect').style.display='none';
       		 showProgressBar();
     },complete: function (){
          	hideProgressBar();
          	document.getElementById('lightcontentselect').style.display='block';
    		document.getElementById('fadecontentselect').style.display='block';
    		$('body').append('<div id="commonOverlay"></div>');
    },success: function(output) {
	     if(output!="" && output!="0"){
	    	  $('.slidingDivselect').html(output);
	        }
	    }
	 });
}

function fnMultiSelectStaff(intIndex){
	for(var a=0;a < $('#participantAssignmenttab > tbody > tr').length;a++){
		if(stringHasValue($('#txtStaffId'+a).val())){
			var getStaffGrid=new Array();
			getStaffGrid.push($('#StaffArray').val());
			getStaffGrid=getStaffGrid.join(',').split(',');
		    var checkGridStaff = getStaffGrid.indexOf($('#txtStaffId'+a).val());
			if(checkGridStaff == '-1'){
				if(!stringHasValue($('#StaffArray').val())){
					$('#StaffArray').val($('#txtStaffId'+a).val());
					$('#StaffNameArray').val($('#txtStaffName'+a).val())
				}else{
					$('#StaffArray').val($('#StaffArray').val()+","+$('#txtStaffId'+a).val());
					$('#StaffNameArray').val($('#StaffNameArray').val()+","+$('#txtStaffName'+a).val());
				}
			}
		}
	}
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
	
	var country = '';
	var leBook = '';
	var staffId = '';
	if(document.getElementById('txtCountry')){
		country=document.getElementById('txtCountry').value;
	}
	if(document.getElementById('txtLeBook')){
		leBook=document.getElementById('txtLeBook').value;
	}
	if(document.getElementById('txtStaffId'+intIndex).value){
		staffId = document.getElementById('txtStaffId'+intIndex).value;
	}
	var queryString='';
	var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
	queryString=queryString+'&country='+country;
	queryString=queryString+'&leBook='+leBook;
	queryString=queryString+'&staffId='+staffId;
	queryString=queryString+'&csrfPreventionSalt='+saltToken;
	
	
   	fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'MultiSelectStaff.html?'+queryString,
		    type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		    beforeSend: function (){
	 	  		document.getElementById('lightcontentselect1').style.display='none';
				document.getElementById('fadecontentselect1').style.display='none';	
			    showProgressBar();
		 	 },complete: function (){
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
	          	hideProgressBar();
	        	document.getElementById('lightcontentselect1').style.display='block';
			document.getElementById('fadecontentselect1').style.display='block';	
			$('body').append('<div id="commonOverlay"></div>');
			
				
	},
	success: function(output) {
	     if(output!="" && output!="0"){
	    	  $('.slidingDivselect1').html(output);
	        }
	    }
	 });
}
function fnClearVisionOuc(){
	if(!stringHasValue($('#txtVisionOuc').val()))
		$('#txtVisionOucDesc').val("");
}


function fnExtraRecAdder(Obj){
	elename = '';
	var intidx = 0
	var check = 0;
	var intCount = document.frmSurveyFormDefintions.htxtoffset.value;
	if($('#txtStaffId').val() != userStaffId){
		for (intidx=intCount-1 ; intidx < intCount ; intidx++){
			check = 0;
			if(!fnDoValidate(intidx)){return false;};
		}
		intidx = intidx + 1;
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
		addControls(intidx-1,false,true);
		document.frmSurveyFormDefintions.htxtoffset.value = intidx;
		buildScheduleDetailsDataT.fnAdjustColumnSizing(false);
		var t = setTimeout(function () { buildScheduleDetailsDataT.fnAdjustColumnSizing(false);}, 100);
	}else{
		showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertDifferentStaff' javaScriptEscape='true' />", 'error', '');
	}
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
function fnExtraRecAdder2(Obj){
	if($('#txtStaffId').val() != userStaffId){
		var intidx = 0
		var check = 0;
		var intCountAppr = document.frmSurveyFormDefintions.txtOffsetAppraiser.value;
		for (intAppraiseridx=0; intAppraiseridx < intCountAppr ; intAppraiseridx++){
			check = 0;
			if(!fnDoValidateRouting(intAppraiseridx)){return false;};
		}
		$('#participantAssignmenttab > tbody > tr').each(function() {
			$(this).removeAttr("style");
		});
		intAppraiseridx = intAppraiseridx + 1;
		addControls1(intAppraiseridx-1,false,true);
		document.frmSurveyFormDefintions.txtOffsetAppraiser.value = intAppraiseridx;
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
		 buildScheduleDetailsDataT.fnAdjustColumnSizing(false);
			var t = setTimeout(function () { buildScheduleDetailsDataT.fnAdjustColumnSizing(false);}, 100);	
	}
	else{
		showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertDifferentStaff' javaScriptEscape='true' />", 'error', '');
	}
	
}
function createControls(intVal, profileAdd){
	  for(intIndex = 0; intIndex < intVal; intIndex++){
	       
	        if(intIndex==0){
	        	 addControls(intIndex,false,profileAdd);
	        }else{
	        	 var cls="row2";
	             if(intIndex%2 ==0){
	                 cls="row1";
	             }
				$('#qusAssignmentTab > tbody').append('<tr id="'+intIndex+'" class="'+cls+'"><td align="center">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td></tr>');
	        }
	    }
}
 function createControls1(intVal,profileAdd){
	 for(intIndex = 0; intIndex < intVal; intIndex++){
	       
	        if(intIndex==0){
	        	 addControls1(intIndex,false,profileAdd);
	        }else{
	        	 var cls="row2";
	             if(intIndex%2 ==0){
	                 cls="row1";
	             }
				$('#participantAssignmenttab > tbody').append('<tr id="'+intIndex+'" class="'+cls+'"><td align="center">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td></tr>');
	        }
	    }
} 
function fnClearStaff(i){
	if(!stringHasValue($('#txtStaffId'+i).val()))
		$('#txtStaffName'+i).val("");
}
 function addControls(intIndex,enableA,enableAdd){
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
		
	var tableObj = document.getElementById("qusAssignmentTab");
	var strInnerHtml = "";
	var e1 = document.createElement('tr');
    var td1 = document.createElement('td');
    var td2 = document.createElement('td');
    var td3 = document.createElement('td');
    var td4 = document.createElement('td');
    var td5 = document.createElement('td');
    var td6 = document.createElement('td');
    var td7 = document.createElement('td');
    var td8 = document.createElement('td');
  
    if(intIndex % 2==0)
		e1.className  = 'row1';
    else
    	e1.className  = 'row2';
    td1.align='center';
    td2.align='left';
    td3.align='left';
    td4.align='left';
    td5.align='center';
    td6.align='center';
    td7.align='center';
    td8.align='center';

    td1.innerHTML="<input class=checkbox type=checkbox name='chkQust" + intIndex + "' id='chkQust" + intIndex + "' >";

    /* td2.innerHTML= "<input class='x-form-text x-form-field' readOnly= 'readOnly' type='text' name='txtDetSeq"+ intIndex + "' id='txtDetSeq"+ intIndex + "' value='' style='width:84%' size=150>"; */
    td2.innerHTML = "<input class='x-form-text x-form-field' type='text' name='txtDetSeq"+ intIndex + "' id='txtDetSeq"+ intIndex + "' value='' style='width:88%; text-align:right' size=100 maxlength=10 onkeypress='return blockNonNumbers(this, event, false, false);' onBlur='blockNonNumbers(this, event, false, false);fnChangedRecord("+ intIndex +");'>"
    
    strInnerHtml = "<input class='x-form-text x-form-field' type='text' name='txtQuestionId"+ intIndex + "' id='txtQuestionId"+ intIndex + "' value='' style='width:75%;text-transform: uppercase;' size=150 maxlength=10 onkeyup='return fnEnterAlphaNumber(event, this);' onkeypress='return fnEnterAlphaNumber(event, this);' onBlur='fnQuestionRemove("+ intIndex +");fnEnterAlphaNumber(event, this);fnChangedRecord("+ intIndex +");'>"
	strInnerHtml = strInnerHtml +"&nbsp;<img src='images/nav_screen_23.png' class='magimg' id='imgKpiId"+intIndex+"' onClick=\"fnMultiSelectQuestion("+ intIndex + ")\" style='cursor:pointer;' >";
	td3.innerHTML= strInnerHtml;

    td4.innerHTML= "<input class='x-form-text x-form-field' readonly='readonly' type='text' name='txtQuestionDesc"+ intIndex + "' id='txtQuestionDesc"+ intIndex + "' value='' style='width:98%' size=150 onBlur='fnChangedRecord("+ intIndex +");'>";

    strInnerHtml = "<select class='chosen-select' style='width:100%' name='lstSurveryDefDetStatus"+ intIndex + "'  id='lstSurveryDefDetStatus"+ intIndex + "'onChange=\"fnChangedRecord('"+ intIndex +"',this);\" size=1>";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code="select" /></option>";
    <% for (int intidx = 0; intidx < statusAC.size(); intidx++){%>
    	<%NumSubTabVb frNumTab = (NumSubTabVb) statusAC.get(intidx);%>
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
	strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtBalTypes" + intIndex + "' id = 'htxtBalTypes" + intIndex + "'> ";
	strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtIntRateFlag" + intIndex + "' id = 'htxtIntRateFlag" + intIndex + "'> ";
	strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtPoolRateFlag" + intIndex + "' id = 'htxtPoolRateFlag" + intIndex + "'> ";
	strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtSpreadFlag" + intIndex + "' id = 'htxtSpreadFlag" + intIndex + "'> ";    
	strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtDateCreated" + intIndex + "' id = 'htxtDateCreated" + intIndex + "'> ";
	strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtDateLastModified" + intIndex + "' id = 'htxtDateLastModified" + intIndex + "'> ";
	strInnerHtml = strInnerHtml + " <input type = hidden name = 'txtPrevQuestionTmp" + intIndex + "' id = 'txtPrevQuestionTmp" + intIndex + "'> ";
    td5.innerHTML= strInnerHtml;

    td6.innerHTML= "<input class='x-form-text x-form-field' readOnly= 'readOnly' type='text' name='txtMaker"+ intIndex + "' id='txtMaker"+ intIndex + "' value='' style='width:92%' size=150>";

    td7.innerHTML= "<input class='x-form-text x-form-field' readOnly= 'readOnly' type='text' name='txtVerifier"+ intIndex + "' id='txtVerifier"+ intIndex + "' value='' style='width:92%' size=150>";

  	e1.appendChild(td1);
	e1.appendChild(td2);
	e1.appendChild(td3);
	e1.appendChild(td4);
	e1.appendChild(td5);
	e1.appendChild(td6);
	e1.appendChild(td7);
	if(intIndex==0){
		tableObj.getElementsByTagName('tbody')[0].appendChild(e1);
	}else{
		if($('#qusAssignmentTab > tbody > tr#'+intIndex+'').length > 0){
			$('#qusAssignmentTab > tbody > tr#'+intIndex+'').html(td1);
			$('#qusAssignmentTab > tbody > tr#'+intIndex+'').append(td2);
			$('#qusAssignmentTab > tbody > tr#'+intIndex+'').append(td3);
			$('#qusAssignmentTab > tbody > tr#'+intIndex+'').append(td4);
			$('#qusAssignmentTab > tbody > tr#'+intIndex+'').append(td5);
			$('#qusAssignmentTab > tbody > tr#'+intIndex+'').append(td6);
			$('#qusAssignmentTab > tbody > tr#'+intIndex+'').append(td7);
		}else{
			tableObj.getElementsByTagName('tbody')[0].appendChild(e1);
		}
	}
 } 
function fnQuestionRemove(idVal){
	var list = $('#QuestionArray').val();
	var desc = $('#QuestionDescArray').val();
	var removedVal = $('#txtPrevQuestionTmp'+idVal).val();
	var currentVal = $('#txtQuestionId'+idVal).val()
	if(currentVal != removedVal){
		var values = list.split(',');
		var descs = desc.split('|');
		for(var i = 0 ; i < values.length ; i++) {
		    if(values[i] == removedVal) {
		      values.splice(i, 1);
		      descs.splice(i, 1);
		      $('#QuestionArray').val(values.join(','));
		      $('#QuestionDescArray').val(descs.join('|'));
		      
		    }
		}
	}
	if(!stringHasValue($('#txtQuestionId'+idVal).val()))
		$('#txtQuestionDesc'+idVal).val("");
}
function fnStaffRemove(idVal){
	var list = $('#StaffArray').val();
	var desc = $('#StaffNameArray').val();
	var removedVal = $('#txtPrevStaffTmp'+idVal).val();
	var currentVal = $('#txtStaffId'+idVal).val()
	if(currentVal != removedVal){
		var values = list.split(',');
		var descs = desc.split('|');
		for(var i = 0 ; i < values.length ; i++) {
		    if(values[i] == removedVal) {
		      values.splice(i, 1);
		      descs.splice(i, 1);
		      $('#StaffArray').val(values.join(','));
		      $('#StaffNameArray').val(descs.join(','));
		      
		    }
		}
	}
	
}

function addControls1(intIndex,enableA,enableAdd){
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
    var strInnerHtml = "";
	var tableObj = document.getElementById("participantAssignmenttab");
	var e1 = document.createElement('tr');
    var td1 = document.createElement('td');
    var td2 = document.createElement('td');
    var td3 = document.createElement('td');
    var td4 = document.createElement('td');
    var td5 = document.createElement('td');
    var td6 = document.createElement('td');
    var td7 = document.createElement('td');
    var td8 = document.createElement('td');
    if(intIndex % 2==0)
		e1.className  = 'row1';
    else
    	e1.className  = 'row2';
    td1.align='center';
    td2.align='left';
    td3.align='left';
    td4.align='center';
    td5.align='center';
    td6.align='center';
    td7.align='center';
    td8.align='center';
    td1.innerHTML="<input class=checkbox type=checkbox name='chkAssigment" + intIndex + "' id='chkAssigment" + intIndex + "' >";
    strInnerHtml = "<input class='x-form-text x-form-field' type='text' name='txtStaffId"+ intIndex + "' id='txtStaffId"+ intIndex + "' value='' style='width:68%;text-transform: uppercase;' size=150 maxlength=20 onkeyup='return fnEnterAlphaNumber(event, this);' onkeypress='return fnEnterAlphaNumber(event, this);' onBlur='fnClearStaff("+intIndex+");fnStaffRemove("+ intIndex +");fnEnterAlphaNumber(event, this);fnChangedRecord1("+ intIndex +");'>"
	strInnerHtml = strInnerHtml +"&nbsp;<img src='images/nav_screen_23.png' class='magimg' id='imgAppriaserId"+intIndex+"' onClick=\"fnMultiSelectStaff("+ intIndex + ")\" style='cursor:pointer;' >";
	td2.innerHTML= strInnerHtml;
    td3.innerHTML= "<input class='x-form-text x-form-field' onBlur='fnChangedRecord1("+ intIndex +");' readOnly= '	' type='text' name='txtStaffName"+ intIndex + "' id='txtStaffName"+ intIndex + "' value='' style='width:337px' size=150>";

    
    strInnerHtml = "<select class='chosen-select' style='width:100%' name='lstAssignmentStatus"+ intIndex + "'  id='lstAssignmentStatus"+ intIndex + "'onChange=\"fnChangedRecord('"+ intIndex +"',this);\" size=1>";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code="select" /></option>";
    <% for (int intidx = 0; intidx < assessmentStatusAC.size(); intidx++){%>
    	<%NumSubTabVb frNumTab = (NumSubTabVb) assessmentStatusAC.get(intidx);%>
	    	strInnerHtml = strInnerHtml + "<option value = '<%=frNumTab.getNumSubTab()%>' ><%=frNumTab.getDescription()%></option>";
     <%}%>
    strInnerHtml = strInnerHtml + " </select>";


    strInnerHtml = strInnerHtml + '<input type="hidden" name="htxtnewflag_' + intIndex + '" id="htxtnewflag_' + intIndex + '" value="true">';
    strInnerHtml = strInnerHtml + " <input type='hidden' name='htxtdatabasestatus" + intIndex + "' id='htxtdatabasestatus" + intIndex + "' value='0' >";
    strInnerHtml = strInnerHtml + " <input type='hidden' name='htxtdatabaserecodindicator" + intIndex + "' id='htxtdatabaserecodindicator" + intIndex + "' value='-1' >";
	strInnerHtml = strInnerHtml + " <input type='hidden' name='htxtaddflag" + intIndex + "' id='htxtaddflag" + intIndex + "' value='-1' >";
	strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtrecordflag" + intIndex + "' id = 'htxtrecordflag" + intIndex + "'> ";
	strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtstatus" + intIndex + "' id = 'htxtstatus" + intIndex + "' value=-1> ";
	strInnerHtml = strInnerHtml + " <input type = hidden name = 'txtPrevStaffTmp" + intIndex + "' id = 'txtPrevStaffTmp" + intIndex + "' value=''> ";
	strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtMaker" + intIndex + "' id = 'htxtMaker" + intIndex + "'> ";
	strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtVerifier" + intIndex + "' id = 'htxtVerifier" + intIndex + "'> ";
	strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtBalTypes" + intIndex + "' id = 'htxtBalTypes" + intIndex + "'> ";
	strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtIntRateFlag" + intIndex + "' id = 'htxtIntRateFlag" + intIndex + "'> ";
	strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtPoolRateFlag" + intIndex + "' id = 'htxtPoolRateFlag" + intIndex + "'> ";
	strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtSpreadFlag" + intIndex + "' id = 'htxtSpreadFlag" + intIndex + "'> ";    
	strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtDateCreated" + intIndex + "' id = 'htxtDateCreated" + intIndex + "'> ";
	strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtDateLastModified" + intIndex + "' id = 'htxtDateLastModified" + intIndex + "'> ";
    td4.innerHTML= strInnerHtml;


    
    //td4.innerHTML= "<input class='x-form-text x-form-field' readOnly= '	' type='text' name='txtSurveyAssignmentStatus"+ intIndex + "' id='txtSurveyAssignmentStatus"+ intIndex + "' value='' style='width:288px' size=150>";


     strInnerHtml = "<select class='chosen-select' style='width : 100%' name='lstSurveyAssignmentStatus"+ intIndex + "'  onChange=\"fnChangedRecord1('"+ intIndex +"',this);\" id='lstSurveyAssignmentStatus"+ intIndex + "' size=1>";
     strInnerHtml = strInnerHtml + " <option value='-1'><message:message code="select" /></option>";
    <% for (int intidx = 0; intidx < statusAC.size(); intidx++){%>
    	<%NumSubTabVb frNumTab = (NumSubTabVb) statusAC.get(intidx);%>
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
	strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtBalTypes" + intIndex + "' id = 'htxtBalTypes" + intIndex + "'> ";
	strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtIntRateFlag" + intIndex + "' id = 'htxtIntRateFlag" + intIndex + "'> ";
	strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtPoolRateFlag" + intIndex + "' id = 'htxtPoolRateFlag" + intIndex + "'> ";
	strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtSpreadFlag" + intIndex + "' id = 'htxtSpreadFlag" + intIndex + "'> ";    
	strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtDateCreated" + intIndex + "' id = 'htxtDateCreated" + intIndex + "'> ";
	strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtDateLastModified" + intIndex + "' id = 'htxtDateLastModified" + intIndex + "'> ";
	 
    td5.innerHTML= strInnerHtml;
    td6.innerHTML= "<input class='x-form-text x-form-field' readOnly= 'readOnly' type='text' name='txtMakerRouting"+ intIndex + "' id='txtMakerRouting"+ intIndex + "' value='' style='width:94%' size=150>";
    td7.innerHTML= "<input class='x-form-text x-form-field' readOnly= 'readOnly' type='text' name='txtVerifierRouting"+ intIndex + "' id='txtVerifierRouting"+ intIndex + "' value='' style='width:92%' size=150>";
 	e1.appendChild(td1);
	e1.appendChild(td2);
	e1.appendChild(td3);
	e1.appendChild(td4);
	e1.appendChild(td5);
	e1.appendChild(td6);
	e1.appendChild(td7);
	if(intIndex==0){
		tableObj.getElementsByTagName('tbody')[0].appendChild(e1);
	}else{
		if($('#participantAssignmenttab > tbody > tr#'+intIndex+'').length > 0){
			$('#participantAssignmenttab > tbody > tr#'+intIndex+'').html(td1);
			$('#participantAssignmenttab > tbody > tr#'+intIndex+'').append(td2);
			$('#participantAssignmenttab > tbody > tr#'+intIndex+'').append(td3);
			$('#participantAssignmenttab > tbody > tr#'+intIndex+'').append(td4);
			$('#participantAssignmenttab > tbody > tr#'+intIndex+'').append(td5);
			$('#participantAssignmenttab > tbody > tr#'+intIndex+'').append(td6);
			$('#participantAssignmenttab > tbody > tr#'+intIndex+'').append(td7);
		}else{
			tableObj.getElementsByTagName('tbody')[0].appendChild(e1);
		}
	}
 } 
var tabs;
$(document).ready(function() {
	 tabs = new Ext.TabPanel({
        renderTo: 'tabs1',
        width:'100%',
        activeTab: 0,
        margin:'10 0 0 10',
        frame:true,
        defaults:{autoHeight: true},
        items:[
            {contentEl:'questionAssignment', title: '<message:message code="questionAssignment"/>',id:'tab1'},
            {contentEl:'participantAssignment', title: '<message:message code="participantAssignment"/>',id:'tab2'}
        ],
        listeners: {
	                'tabchange': function(tabPanel, tab){
	                    if(tab.id=="tab2"){
	                    	//fnClickAppraiserAssgn();
	                }
	            }
	            }
    });

	 var cen=$('#center').parent().height();
		var divCen=cen-(160);
		var cenH=$('#center').parent().height();
		var mvH=0;
		var pagH=0;
		var disTabH=0;
		var tabH=0;
		var actH=0;
		var addRH=0;
		if($('#tableID').length>0){
			tabH=$('#tableID').height()+100;
		}
		if($('#divMakerVerifierInner').length>0){
			mvH=$('#divMakerVerifierInner').height();
			mvH = mvH + 20;
		}
		if($('#qusAssignmentTab > #divMakerVerifier')){
			pagH=$('#qusAssignmentTab > #divMakerVerifier').height();
			pagH = pagH + 20;
		}
		if($('#qusAssignmentTab > .display > thead > tr').length>0){
			disTabH=$('#qusAssignmentTab > .display > thead > tr').height();
		}
		var dataH=cenH - (tabH + pagH + mvH + disTabH + 10); 
		var maxH=(dataH/cenH)*100;
		var maxDataH=(maxH/100)*cenH;
		buildScheduleDetailsDataT= $('#qusAssignmentTab').dataTable( {
			"scrollY":""+dataH+"px",
			"scrollCollapse": true,
			"paging": false,
			"searching": false,
			"info": false,
			"ordering": false,
			"destroy": false,
			"bAutoWidth": false,
	        "columns": [
	              	{width: "3%" },
					{width: "6%" },
					{width: "10%"},
					{width: "52%"},
					{width: "8%"},
					{width: "7%"},
					{width: "7%"}
	              ]
		});
		 if($('.dataTables_scrollBody').length>0){
		    	$('.dataTables_scrollBody').css('max-height',maxDataH + "px");
		 }
		 buildScheduleDetailsDataT.fnAdjustColumnSizing(false);
		 var t = setTimeout(function () { buildScheduleDetailsDataT.fnAdjustColumnSizing(false);}, 100);

		 tabs.getItem('tab1').on('activate', function(){
				var cen=$('#center').parent().height();
				var divCen=cen-(160);
				var cenH=$('#center').parent().height();
				var mvH=0;
				var pagH=0;
				var disTabH=0;
				var tabH=0;
				var actH=0;
				var addRH=0;
				if($('#tableID').length>0){
					tabH=$('#tableID').height()+100;
				}
				if($('#divMakerVerifierInner').length>0){
					mvH=$('#divMakerVerifierInner').height();
				}
				if($('#qusAssignmentTab > #divMakerVerifier')){
					pagH=$('#qusAssignmentTab > #divMakerVerifier').height();
				}
				if($('#qusAssignmentTab > .display > thead > tr').length>0){
					disTabH=$('#qusAssignmentTab > .display > thead > tr').height();
				}
				var dataH=cenH - (tabH + pagH + mvH + disTabH + 10); 
				var maxH=(dataH/cenH)*100;
				var maxDataH=(maxH/100)*cenH;
				buildScheduleDetailsDataT= $('#qusAssignmentTab').dataTable( {
					"scrollY":""+dataH+"px",
			 		"scrollCollapse": true,
					"paging": false,
					"searching": false,
					"info": false,
					"ordering": false,
					"destroy": false,
					"bAutoWidth": false,
					"sScrollX": "100%",
			        "columns": [
			              	{width: "3%" },
							{width: "6%" },
							{width: "10%"},
							{width: "52%"},
							{width: "8%"},
							{width: "7%"},
							{width: "7%"}
			              ]
				});
				 if($('.dataTables_scrollBody').length>0){
				    	$('.dataTables_scrollBody').css('max-height',maxDataH + "px");
				 }
				 buildScheduleDetailsDataT.fnAdjustColumnSizing(false);
				 var t = setTimeout(function () { buildScheduleDetailsDataT.fnAdjustColumnSizing(false);}, 100);
			}); 
				tabs.getItem('tab2').on('activate', function(){
					var cen=$('#center').parent().height();
					var divCen=cen-(160);
					var cenH=$('#center').parent().height();
					var mvH=0;
					var pagH=0;
					var disTabH=0;
					var tabH=0;
					var actH=0;
					var addRH=0;
					if($('#tableID').length>0){
						tabH=$('#tableID').height()+100;
					}
					if($('#divMakerVerifierInner').length>0){
						mvH=$('#divMakerVerifierInner').height();
					}
					if($('#participantAssignmenttab > #divMakerVerifier')){
						pagH=$('#participantAssignmenttab > #divMakerVerifier').height();
					}
					if($('#participantAssignmenttab > .display > thead > tr').length>0){
						disTabH=$('#participantAssignmenttab > .display > thead > tr').height();
					}
					var dataH=cenH - (tabH + pagH + mvH + disTabH + 10); 
					var maxH=(dataH/cenH)*100;
					var maxDataH=(maxH/100)*cenH;
					tabs.setActiveTab(1);
					buildScheduleDetailsDataT= $('#participantAssignmenttab').dataTable( {
						"scrollY":""+dataH+"px",
				 		"scrollCollapse": true,
						"paging": false,
						"searching": false,
						"info": false,
						"ordering": false,
						"destroy": false,
						"bAutoWidth": false,
						"sScrollX": "100%",
				        "columns": [
				              	{width: "3%" },
								{width: "13%"},
								{width: "32%"},
								{width: "18%" },
								{width: "16%" },
								{width: "10%"},
								{width: "10%"},
				              ]
					});
					 if($('.dataTables_scrollBody').length>0){
					    	$('.dataTables_scrollBody').css('max-height',maxDataH + "px");
					  }
					 buildScheduleDetailsDataT.fnAdjustColumnSizing(false);
					 var t = setTimeout(function () { buildScheduleDetailsDataT.fnAdjustColumnSizing(false);}, 100);
					});
				
	document.getElementById('tabs1').style.display='block';
	if($('#lstSdStatus').val() != 0 && $('txtActionType').val() != 'Clear'){
		$('#divMakerVerifier > #addRowGridKpi').attr('hidden','hidden');
		$('#divMakerVerifierApp > #addRowGridApp').attr('hidden','hidden');
	}
	if($('#lstSdStatus').val() == -1){
		$('#divMakerVerifier > #addRowGridKpi').removeAttr('hidden');
		$('#divMakerVerifierApp > #addRowGridApp').removeAttr('hidden');
	}
	$('#qusAssignmentTab > tbody > tr').each(function() {
		$(this).removeAttr("style");
	});
	/* if($('#txtActionType') == 'QueryResults'){ */
	/* } */
	if($('#txtActionType').val() != 'Clear' && $('#txtActionType').val() != 'QueryResults' && $('#txtSeverity').val()!='F'){
		$('#lstSurveryDefStatus').attr('disabled','disabled');
		$('#lstSurveryDefStatus').trigger("liszt:updated");
		tabs.setActiveTab(0);
		tabs.getItem('tab1').disable();
		tabs.getItem('tab2').disable();
		for(var a = 0;a < document.frmSurveyFormDefintions.htxtoffset.value;a++){
			$('#lstSurveryDefDetStatus'+a).attr('disabled','disabled');
		}	
	}
});
function fnAdjustColumns(){
	tabs.setActiveTab(0);
	tabs.getItem('tab1').on('activate', function(){
	});
	
	tabs.getItem('tab1').on('activate', function(){
		var cen=$('#center').parent().height();
		var divCen=cen-(160);
		var cenH=$('#center').parent().height();
		var mvH=0;
		var pagH=0;
		var disTabH=0;
		var tabH=0;
		var actH=0;
		var addRH=0;
		if($('#tableID').length>0){
			tabH=$('#tableID').height()+100;
		}
		if($('#divMakerVerifierInner').length>0){
			mvH=$('#divMakerVerifierInner').height();
		}
		if($('#qusAssignmentTab > #divMakerVerifier')){
			pagH=$('#qusAssignmentTab > #divMakerVerifier').height();
		}
		if($('#qusAssignmentTab > .display > thead > tr').length>0){
			disTabH=$('#qusAssignmentTab > .display > thead > tr').height();
		}
		var dataH=cenH - (tabH + pagH + mvH + disTabH + 10); 
		var maxH=(dataH/cenH)*100;
		var maxDataH=(maxH/100)*cenH;
		buildScheduleDetailsDataT= $('#qusAssignmentTab').dataTable( {
			"scrollY":""+dataH+"px",
	 		"scrollCollapse": true,
			"paging": false,
			"searching": false,
			"info": false,
			"ordering": false,
			"destroy": false,
			"bAutoWidth": false,
			"sScrollX": "100%",
	        "columns": [
	              	{width: "3%" },
					{width: "6%" },
					{width: "10%"},
					{width: "52%"},
					{width: "8%"},
					{width: "7%"},
					{width: "7%"}
	              ]
		});
		 if($('.dataTables_scrollBody').length>0){
		    	$('.dataTables_scrollBody').css('max-height',maxDataH + "px");
		 }
		 buildScheduleDetailsDataT.fnAdjustColumnSizing(false);
		 var t = setTimeout(function () { buildScheduleDetailsDataT.fnAdjustColumnSizing(false);}, 100);
	}); 
		tabs.getItem('tab2').on('activate', function(){
			var cen=$('#center').parent().height();
			var divCen=cen-(160);
			var cenH=$('#center').parent().height();
			var mvH=0;
			var pagH=0;
			var disTabH=0;
			var tabH=0;
			var actH=0;
			var addRH=0;
			if($('#tableID').length>0){
				tabH=$('#tableID').height()+100;
			}
			if($('#divMakerVerifierInner').length>0){
				mvH=$('#divMakerVerifierInner').height();
			}
			if($('#participantAssignmenttab > #divMakerVerifier')){
				pagH=$('#participantAssignmenttab > #divMakerVerifier').height();
			}
			if($('#participantAssignmenttab > .display > thead > tr').length>0){
				disTabH=$('#participantAssignmenttab > .display > thead > tr').height();
			}
			var dataH=cenH - (tabH + pagH + mvH + disTabH + 10); 
			var maxH=(dataH/cenH)*100;
			var maxDataH=(maxH/100)*cenH;
			tabs.setActiveTab(1);
			buildScheduleDetailsDataT= $('#participantAssignmenttab').dataTable( {
				"scrollY":""+dataH+"px",
		 		"scrollCollapse": true,
				"paging": false,
				"searching": false,
				"info": false,
				"ordering": false,
				"destroy": false,
				"bAutoWidth": false,
				"sScrollX": "100%",
		        "columns": [
		              	{width: "3%" },
						{width: "13%"},
						{width: "32%"},
						{width: "18%" },
						{width: "16%" },
						{width: "10%"},
						{width: "10%"},
		              ]
			});
			 if($('.dataTables_scrollBody').length>0){
			    	$('.dataTables_scrollBody').css('max-height',maxDataH + "px");
			  }
			 buildScheduleDetailsDataT.fnAdjustColumnSizing(false);
			 var t = setTimeout(function () { buildScheduleDetailsDataT.fnAdjustColumnSizing(false);}, 100);
			});
			
}	
function fnSelectedQuestionDetails(){
	 var seqCount = 1;
	 var maxQuestionCount = $('#txtMaximumKpis').val();
	 var arrayQuestion = $('#htxtQuestionChecked').val().split(",");
	 var arrayQuestionDesc = $('#htxtQuestionDescChecked').val().split("|");
	 var getExistsKPI=new Array();
	 var getSelectedKPI = new Array();
	 getExistsKPI.push($('#QuestionArray').val());
	 getExistsKPI=getExistsKPI.join(',').split(',');
	 getSelectedKPI.push($('#htxtQuestionChecked').val());
	 getSelectedKPI = getSelectedKPI.join(',').split(',');
	 for(var a = 0;a < getSelectedKPI.length;a++){
	 var checkExistsKPI = getExistsKPI.indexOf(arrayQuestion[a]);
	 if(checkExistsKPI == '-1'){

	   $('#QuestionArray').val($('#htxtQuestionChecked').val());
	   $('#QuestionDescArray').val($('#htxtQuestionDescChecked').val());
	   var TotalQuestionSelected = arrayQuestion.length;
	   var rep = [];
	   var index1 = 1;
	 	for(var index = 0; index < TotalQuestionSelected; index++){
	  	if(index < maxQuestionCount){
	  	 if(document.getElementById("txtQuestionId" + index)){
	    	if(document.getElementById("txtQuestionId" + index).value == ""){
	   			if(!document.getElementById("txtQuestionId"+ index)){
	      			addControls(index,true,true);
	       
	      		}
	      document.getElementById("txtQuestionId" + index).value=arrayQuestion[index];
	      document.getElementById("txtQuestionDesc" + index).title=arrayQuestionDesc[index];
	      document.getElementById("txtQuestionDesc" + index).value=arrayQuestionDesc[index];
	      document.getElementById("txtPrevQuestionTmp" + index).value=arrayQuestion[index];
	      document.getElementById("chkQust" + index).checked=true;
	      if(index == 0){
	       document.getElementById("txtDetSeq" + index).value = seqCount;
	      }else{
	      index1 = index - 1;
	      $('#txtDetSeq'+index).val(parseInt($('#txtDetSeq'+index1).val())+1);
		  }
		}
	}
    	else{
	      addControls(index,true,true);
	      document.getElementById("txtQuestionId" + index).value=arrayQuestion[index];
	      document.getElementById("txtQuestionDesc" + index).value=arrayQuestionDesc[index];
	      document.getElementById("txtQuestionDesc" + index).title=arrayQuestionDesc[index];
	      document.getElementById("txtPrevQuestionTmp" + index).value=arrayQuestion[index];
	      document.getElementById("chkQust" + index).checked=true;
	      //document.getElementById("lstSurveryDefDetStatus" + index).value = 0;
	      if(index == 0){
	       document.getElementById("txtDetSeq" + index).value = seqCount;
	      }else{
	       index1 = index-1;
	       $('#txtDetSeq'+index).val(parseInt($('#txtDetSeq'+index1).val())+1);
	      }
	     }
	     if(index == maxQuestionCount - 1){
	      $('#addRowGridKpi').attr('hidden','hidden');
	      $('#addRowGridKpi').css('display','none'); 
	     }
	     $('#txtoffset').val($('#txtDetSeq'+index).val());
     	 }
	    }
	  }
	 }
	 fnAdjustColumns();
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
function fnVisionOucLocal(txtVisionOuc, txtVisionOucDesc, txtCountry, txtLeBook,title){
	var query = "SELECT VISION_OUC, OUC_DESCRIPTION FROM OUC_CODES WHERE OUC_STATUS = 0";
	var country = document.getElementById(txtCountry).value;
	var leBook = document.getElementById(txtLeBook).value;
	var visionOuc = document.getElementById(txtVisionOuc).value;
	var visionOucDesc = document.getElementById(txtVisionOucDesc).value;
	country = country.toUpperCase();
	visionOuc = visionOuc.toUpperCase();		
	if(stringHasValue(leBook)){
		query =  query+" AND LE_BOOK LIKE ___"+leBook+"---! ";
	}
	if(stringHasValue(country)){
		query =  query+" AND COUNTRY LIKE ___"+country+"---! ";
	}		
	if(stringHasValue(visionOuc)){
		query =  query+" AND VISION_OUC LIKE ___"+visionOuc+"---! ";
	}
	if(stringHasValue(visionOucDesc)){
		query =  query+" AND OUC_DESCRIPTION LIKE ___"+visionOucDesc+"---! ";
	}
	query = query + " ORDER BY VISION_OUC";
	fnQueryStringLocal(txtVisionOuc, '', txtVisionOucDesc, "<message:message code='visionOUC'/>", "<message:message code='description'/>", '', title, query, 0);
}
function fnQueryStringLocal(targetField1, targetField2, targetField3, header1, header3, header2, title, query, numberOfCol){
	queryString = '';
	queryString=queryString+'header1='+header1;
	if(stringHasValue(header2)){
		queryString=queryString+'&header2='+header2;
	}
	queryString=queryString+'&header3='+header3;
	if(parseInt(numberOfCol)>0){
		queryString=queryString+'&numberOfCols='+numberOfCol;
	}
	queryString=queryString+'&targetField1='+targetField1;
	queryString=queryString+'&targetFieldDesc='+targetField3;
	if(stringHasValue(targetField2)){
		queryString=queryString+'&targetField2='+targetField2;
	}
	queryString=queryString+'&makerName='+title;
	if(width1 != '')
		queryString=queryString+'&coumnOneWidth='+width1;

	if(width2 != '')
		queryString=queryString+'&coumnTowWidth='+width2;

	if(width3 != '')
		queryString=queryString+'&coumnThreeWidth='+width3;	

	queryString=queryString+'&query='+query;
	fnMagnifierContentLocal();
}
function fnMagnifierContentLocal(){
	var c=$('#lightcontent').attr('class');
	if(c=='white_overlaycontent ui-draggable'){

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
	if(ajx_req1){
		ajx_req1.abort();
	}
    	fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'MagnifierWindowLocalForm.html',
		type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		data: queryString,
        beforeSend: function (){
        	document.getElementById('lightcontentreview').style.display='none';
        	document.getElementById('fadecontentreview').style.display='none';
   		    showProgressBar();
	  	},complete: function (){
          	hideProgressBar();
          	$('.slidingDiv1 > .display1').dataTable( {
 		 		"scrollY":"450px",
 		 		"scrollCollapse": false,
 		 		"paging": false,
 		 		"searching": false,
 		 		"info": false,
 		 		"ordering": false,
 		 		"destroy": false
 		 	     });
        },success: function(output) {
			if(output!="" && output!="0"){
		 		$('#lightcontentreview').html(output);
	    	}else{
		 		$('#lightcontentreview').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/>.</p>');
	    	}
		}
	  });
}
function fnSelectedStaffDetails(){
 	var seqCount = 1;
	var arrayStaff = $('#htxtStaffChecked').val().split(",");
	var arrayStaffName = $('#htxtStaffNameChecked').val().split(",");	
	$('#StaffArray').val($('#htxtStaffChecked').val());
	$('#StaffNameArray').val($('#htxtStaffNameChecked').val());
	var TotalStaffSelected = arrayStaff.length;
		var rep = [];
		var index1 = 1; 
	  		for(var index = 0; index < TotalStaffSelected; index++){
	  		 	 if(document.getElementById("txtStaffId" + index)){
		  		 	if(document.getElementById("txtStaffId" + index).value == ""){
						if(!document.getElementById("txtStaffId"+ index)){
					 		addControls1(index,true,true);
					 	}
						
						document.getElementById("txtStaffId" + index).value=arrayStaff[index];
						document.getElementById("txtStaffName" + index).value=value=arrayStaffName[index];
						document.getElementById("chkAssigment" + index).checked=true;
						document.getElementById("txtPrevStaffTmp" + index).value=arrayStaff[index];
						
					}
				}else{	
		 			addControls1(index,true,true);
					document.getElementById("txtStaffId" + index).value=arrayStaff[index];
					document.getElementById("txtStaffName" + index).value=arrayStaffName[index];
					document.getElementById("chkAssigment" + index).checked=true;
					document.getElementById("txtPrevStaffTmp" + index).value=arrayStaff[index];
					
				}
				$('#txtOffsetAppraiser').val(index + 1);
		}
	  	fnAdjustColumns(); 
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
function lightclosereview(){
			document.getElementById('lightcontentreview').style.display='none';
			document.getElementById('fadecontentreview').style.display='none';
			document.getElementById('lightcontentselect').style.display='none';
			document.getElementById('fadecontentselect').style.display='none';
			document.getElementById('lightcontentselect1').style.display='none';
			document.getElementById('fadecontentselect1').style.display='none';
			sessionStorage.setItem("popup",'');
			$('#commonOverlay').remove();
		}
		
</script>
<form  action="post" name="frmSurveyFormDefintions" id="frmSurveyFormDefintions">
	<input type="hidden" id="popup" name="popup"/>
 	<input type="hidden" name="MainPageInternalStatus" id="txtMainPageInternalStatus" value="<%=surveyDefinitionVb.getInternalStatus() %>"/>
	<input type="hidden" name="MainPageCurrentPage" id="txtMainPageCurrentPage" value="<%=surveyDefinitionVb.getCurrentPage() %>"/>
	<input type="hidden" name="MainPageTotalRows" id="txtMainPageTotalRows" value="<%=surveyDefinitionVb.getTotalRows() %>"/>
	<input type="hidden" name="txtRecodCount" value="<%=intRecCount%>"/>
	<input type="hidden" name="txtRecodCount1" value="<%=intRecCount1%>"/>
	<input type="hidden" name="isPagination" id="isPagination" value="false"/>
	<input type= "hidden" id="txtoffset" name="htxtoffset" value="<%=intRecCount == 0 ? 1: intRecCount%>">
	<input type= "hidden" id="txtoffset1" name="htxtoffset1" value="<%=intRecCount1 == 0 ? 1: intRecCount1%>">
	<input type = "hidden" name ="txtOffsetAppraiser" id="txtOffsetAppraiser" value="<%=intRecCount1 == 0 ? 1: intRecCount1%>">
	<%-- <input type="hidden" id="txtPendingRecordsCount" value="<%= surveyDefinitionVb.getPendingRecordsCount()%>"/> --%>
	<input type="hidden" id="lstRecordIndicator" value="<%= surveyDefinitionVb.getRecordIndicator()%>"/>
	<input type="hidden" id="idPreviousActionType" name="previousActionType"/>
<%-- 	 <input type = "hidden" name ="roleCodeFlag" id="txtRoleCodeFlag" value="<%=surveyDefinitionVb.getRoleCodeFlag()%>">
	<input type = "hidden" name ="oucLevelFlag" id="txtOucLevelFlag" value="<%=surveyDefinitionVb.getOucLevelFlag()%>"> --%> 
	<input type = "hidden" name ="maker" id="txtMaker" value="<%=surveyDefinitionVb.getMaker()%>">
	<input type="hidden" id="txtActionType" value="<%= actionType%>"/>
	<input type="hidden" id="txtMaximumKpis" value="<%= maximumKpis%>"/>
	<input type="hidden" id="txtSeverity" value="<%= strSeverity%>"/>
	
	<input type="hidden" name="QuestionArray" id="QuestionArray" value=""/>
	<input type="hidden" name="QuestionDescArray" id="QuestionDescArray" value=""/>
	<input type="hidden" name="StaffArray" id="StaffArray" value=""/>
	<input type="hidden" name="StaffNameArray" id="StaffNameArray" value=""/>
	<input type="hidden" name="verifier" value="<%=surveyDefinitionVb.getVerifier()%>"/>
	<input type="hidden" name="csrfPreventionSalt" id="txtCsrfPreventionSalt" value="<c:out value='${csrfPreventionSalt}'/>"/>
	
<table border="0"  id="tableID"  width="100%" cellpadding="0" cellspacing="1">
<tbody>
	<tr>
		<td id="tdID" nowrap><message:message code="status" /></td>
		<td >
		<div id='tes'>
				<select  class="chosen-select" name="surveryDefStatus" id="lstSurveryDefStatus" style="width:196px;">
				<option name="surveryDefStatus" value="-1"><message:message code="select" /></option>
				<% for (Ctr = 0; Ctr < statusAC.size(); Ctr++){
					vObjNumTab = (NumSubTabVb) statusAC.get(Ctr);
					if (surveyDefinitionVb.getSurveryDefStatus()== vObjNumTab.getNumSubTab()){%>
						<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
					<%}else{%>
						<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
					<%}}%>
				</select>
			</div>
		</td>
		<td id="tdID" nowrap><message:message code="surveyProcessStatus" /></td>
		<td id="tdID">
			<div id='tes'>
				<select class="chosen-select" name="sdStatus" id="lstSdStatus" style="width:387px;">
				<option name="sdStatus" value="-1"><message:message code="select" /></option>
				<% for (Ctr = 0; Ctr < surveyProcessStatusAC.size(); Ctr++){
					vObjNumTab = (NumSubTabVb) surveyProcessStatusAC.get(Ctr);
					if (surveyDefinitionVb.getSdStatus()== vObjNumTab.getNumSubTab()){%>
						<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
					<%}else{%>
						<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
					<%}}%>
				</select>
			</div>
		</td>
	</tr>
	<tr>
		<td nowrap="" id="tdID"><message:message code="country" />&nbsp;<span style="color:red;">*</span></td>
		 <td id="tdID">
			<input type="text" style="width: 188px;text-transform: uppercase" autocomplete="off" size="25" 
			onblur="fnEnterOnlyAlpha(event, this);" onkeyup="return fnEnterOnlyAlpha(event,this);" onkeypress="return fnEnterOnlyAlpha(event,this);" 
			maxlength="2" value="<%=surveyDefinitionVb.getCountry()%>" id="txtCountry" name="country" class=" x-form-text x-form-field">
			<img src="resources/themes/images/nav_screen_23.png" id="imgCountry" class="magimg" onclick="fnCountryLeBook('txtCountry', 'txtLeBook', '', '<message:message code='countryLEBook' />')" />
		</td>
		<td nowrap="" id="tdID"><message:message code="leBook" />&nbsp;<span style="color:red;">*</span></td>
		 <td id="tdID">
			<input type="text" style="width: 378px;text-transform: uppercase" autocomplete="off" size="25" 
			onkeypress="return blockNonNumbers(this, event, false, false);" onKeyUp="blockNonNumbers(this, event, false, false);" 
			maxlength="2" value="<%=surveyDefinitionVb.getLeBook()%>" id="txtLeBook" name="leBook" class=" x-form-text x-form-field">
			<img src="resources/themes/images/nav_screen_23.png" id="imgLeBook" class="magimg" onclick="fnCountryLeBook('txtCountry', 'txtLeBook', '', '<message:message code='countryLEBook' />')" />
		</td>
	</tr>
	 <tr>
		<td nowrap="" id="tdID"><message:message code="surveyDefinitionId" />&nbsp;<span style="color:red;">*</span></td>
		 <td id="tdID">
			<input type="text" style="width: 188px;text-transform: uppercase" autocomplete="off" 
			size="25" onblur="fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
			maxlength="10" value="<%=surveyDefinitionVb.getSurveryDefId()%>" id="txtSurveryDefId" name="surveryDefId" class=" x-form-text x-form-field">
		</td>
		<td nowrap><message:message code="title" /></td>
		<td id="tdID">
			<input type="text" style="width: 378px;" autocomplete="off" size="25"  
			maxlength="45" value="<%=surveyDefinitionVb.getTitle()%>" id="txtTitle" name="title" class=" x-form-text x-form-field">
		</td> 
	</tr>
	<tr>
		<td nowrap="" id="tdID"><message:message code="description" /></td>
		<td id="tdID" colspan="3">
			<textarea name="description" style="background-color: white;border: 1px solid #29abe1;font-color= black;overflow: auto;border-width: 1px;" maxlength="200" class="txt" id="txtDescription" cols="75" rows="6"><%=surveyDefinitionVb.getDescription()%></textarea>
		</td>
	</tr>
	<tr>
		<td nowrap="" id="tdID"><message:message code="visionOUC" /></td>
		 <td id="tdID">
			<input type="text" style="width: 188px;text-transform: uppercase" autocomplete="off" size="25" 
			onblur="fnEnterAlphaNumber(event, this);fnClearVisionOuc()"  
			maxlength="10" value="<%=surveyDefinitionVb.getVisionOuc()%>" id="txtVisionOuc" name="visionOuc" class=" x-form-text x-form-field">
			<img src="resources/themes/images/nav_screen_23.png" id="imgVisionOuc" class="magimg" onclick="fnVisionOucLocal('txtVisionOuc', 'txtVisionOucDesc','txtCountry', 'txtLeBook','<message:message code='visionOUC' />')" />
		</td>
		<td nowrap="" id="tdID"><message:message code="description" /></td>
		
		<td id="tdID">
			<input type="text" style="width: 378px;" autocomplete="off" 
			size="25" maxlength="45" value="<%=surveyDefinitionVb.getVisionOucDesc()%>" id="txtVisionOucDesc" name="visionOucDesc" class=" x-form-text x-form-field">
			<img src="resources/themes/images/nav_screen_23.png" id="imgVisionOucDesc" class="magimg" onclick="fnVisionOucLocal('txtVisionOuc', 'txtVisionOucDesc','txtCountry', 'txtLeBook','<message:message code='visionOUC' />')" />
		</td>
	</tr>	
	<tr>	
		<td nowrap="" id="tdID"><message:message code="appraisalStart" /></td>
		 <td id="tdID">
			<input class=" x-form-text x-form-field" readonly="readonly" type="text"  autocomplete="off" style="width: 188px;background-color: white" value="<%=surveyDefinitionVb.getAssessmentStart()%>"
			 name="assessmentStart" id="txtAssessmentStart" maxlength=10>
		</td>
		<td nowrap="" id="tdID"><message:message code="appraisalEnd" /></td>
		 
		 <td id="tdID">
			<input class=" x-form-text x-form-field" readonly="readonly" type="text"  autocomplete="off" style="width: 378px;background-color: white" value="<%=surveyDefinitionVb.getAssessmentEnd()%>"
			 name="assessmentEnd" id="txtassessmentEnd" maxlength=10>
		</td>
	</tr>
</table>
<br>
	<div id="tabs1" style="display:none;">
	<div id="questionAssignment" class="x-hide-display" style="width: 100%">
	<table id="qusAssignmentTab" width="100%" class="display" style="width:100%">
	  <thead>
	  <tr>
	    <th style="width: 3%;" class="ui-state-default" nowrap><input class=checkbox type="checkbox" name="chkAll" id="chkAll" onClick="javascript:fnCheckAll('chkAll')"/></th>
	  	<th style="width: 6%;" class="ui-state-default" nowrap><message:message code="seq"/></th>
       	<th style="width: 10%;" class="ui-state-default" nowrap><message:message code="questionId"/>&nbsp;<span style="color:red;">*</span></th>
		<th style="width: 52%;" class="ui-state-default" nowrap><message:message code="description"/></th>
		<th style="width: 8%;" class="ui-state-default" nowrap><message:message code="status"/></th>
		<th style="width: 7%;" class="ui-state-default" nowrap><message:message code="maker"/></th>
		<th style="width: 7%;" class="ui-state-default" nowrap><message:message code="verifier"/></th>
 	 </tr>
 	 </thead>
 	 <tbody></tbody>
 	 </table>
 	 <div width="100%" id="divMakerVerifier">
		<div id="addRowGridKpi">
			<a href="#" title="Add Row" onclick="javascript:fnExtraRecAdder(this);" class="msgButton" style="text-decoration:none;margin:0px !important;border-radius:0px !important;"><message:message code="addRow"/></a>
	</div>
	<%if (intRecCount >= 1  && "S".equalsIgnoreCase(strSeverity) && "QueryResults".equalsIgnoreCase(actionType)){%>
			 	<hr id="hrcol">
			 	<table style="font-family:Arial;font-weight:bold;" border="0" width="100%" cellspacing=0 >
			   	<tr>
			    	<td width="90%" style="visibility: visible;color:#000;" >&nbsp;&nbsp;
			     	<message:message code="displayingRecords" /> <%=displayMessage%>
			    	</td>
			    	<%if (intRecCount > intDisplaySize)
					intRecCount = intDisplaySize ;%>
   			</tr>
 		</table>
		<%}%>
		</div>
	</div>
<script>
  <%if (actionType.equalsIgnoreCase("Clear") == false && surveyProcessDetailsAC.size() > 0 ){%>
	document.frmSurveyFormDefintions.htxtoffset.value = <%=surveyProcessDetailsAC.size()%>
	<%int intidx = 0;
	for(SurveyDefinitionDetailsVb surveyDefinitionDetailsVb : surveyProcessDetailsAC){
		if(intidx >0){ %> 
			 
		<%}%>
		<%if(surveyDefinitionDetailsVb.getRecordIndicator() == 1){
			if("S".equalsIgnoreCase(strSeverity) && !"QueryResults".equalsIgnoreCase(actionType)){%>
				addControls(<%=intidx%>,false,false);
			<%}else{%>
				addControls(<%=intidx%>,true,true);
			<%}%>
		<%}else{%>
			addControls(<%=intidx%>,false,true);
		<%}
			if (surveyDefinitionDetailsVb.isChecked()){ %>
        	document.getElementById("chkQust" + <%=intidx%>).checked = true;
         <%}%>
         document.getElementById("txtDetSeq"+<%=intidx%>).value="<%=surveyDefinitionDetailsVb.getDetSeq()%>";
         document.getElementById("txtQuestionId"+<%=intidx%>).value="<%=surveyDefinitionDetailsVb.getQuestionId()%>";
         document.getElementById("txtQuestionDesc"+<%=intidx%>).value="<%=surveyDefinitionDetailsVb.getQuestionDesc()!=null?surveyDefinitionDetailsVb.getQuestionDesc():""%>";
         document.getElementById("txtQuestionDesc"+<%=intidx%>).title="<%=surveyDefinitionDetailsVb.getQuestionDesc()!=null?surveyDefinitionDetailsVb.getQuestionDesc():""%>";
         document.getElementById("lstSurveryDefDetStatus"+<%=intidx%>).value="<%=surveyDefinitionDetailsVb.getSurveryDefDetStatus()%>";
     	 document.getElementById("htxtMaker" + <%=intidx%>).value =  "<%=surveyDefinitionDetailsVb.getMaker()!=0?""+surveyDefinitionDetailsVb.getMaker():""%>";
     	 document.getElementById("txtMaker" + <%=intidx%>).value =  "<%=surveyDefinitionDetailsVb.getMaker()!=0?""+surveyDefinitionDetailsVb.getMaker():""%>";
 		 document.getElementById("htxtVerifier" + <%=intidx%>).value = "<%=surveyDefinitionDetailsVb.getVerifier()!=0?""+surveyDefinitionDetailsVb.getVerifier():""%>";
 		document.getElementById("txtVerifier" + <%=intidx%>).value = "<%=surveyDefinitionDetailsVb.getVerifier()!=0?""+surveyDefinitionDetailsVb.getVerifier():""%>";
 	     document.getElementById("htxtDateLastModified"+<%=intidx%>).value = "<%=surveyDefinitionVb.getDateLastModified()%>";
		 document.getElementById("htxtnewflag" + <%=intidx%>).value="<%=surveyDefinitionVb.isNewRecord()%>";
		 document.getElementById("txtPrevQuestionTmp" + <%=intidx%>).value="<%=surveyDefinitionDetailsVb.getQuestionId()%>";
		 	
	<%intidx++;
	}
	if(surveyProcessDetailsAC.size() < 15){
		for(intRecCount=intRecCount+1;intRecCount<16;intRecCount++){
		%>
		$('#qusAssignmentTab > tbody').append('<tr id="<%=intRecCount-1%>" <%if(intRecCount%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>><td align="center">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td></tr>');
	<%}}
}else {%>
	createControls(15, addProfile);
<%}%> 
</script>
<div id="participantAssignment" class="x-hide-display" style="width: 100%;">
<table id="participantAssignmenttab" class="display" border=0 style="width: 100%;">
	  <thead>
	  <tr>
	    <th style="width: 3%;" class="ui-state-default" nowrap><input class=checkbox type="checkbox" name="chkAll" id="chkAllAssigment" onClick="javascript:fnCheckAllAssignment('chkAllAssigment')"/></th>
	  	<th style="width: 13%;" class="ui-state-default" nowrap><message:message code="staffId"/>&nbsp;<span style="color:red;">*</span></th>
       	<th style="width: 32%;" class="ui-state-default" nowrap><message:message code="stafName"/></th>
		<th style="width: 18%;" class="ui-state-default" nowrap><message:message code="assignmentStatus"/></th>
		<th style="width: 16%;" class="ui-state-default" nowrap><message:message code="status"/></th>
		<th style="width: 10%;" class="ui-state-default" nowrap><message:message code="maker"/></th>
		<th style="width: 10%;" class="ui-state-default" nowrap><message:message code="verifier"/></th>
 	 </tr>
 	 </thead>
 	 <tbody></tbody>
 	 </table>
 	 <div width="100%" id="divMakerVerifierApp">
	 	<div id="addRowGridApp">
			<a href="#" title="Add Row" onclick="javascript:fnExtraRecAdder2(this);" class="msgButton" style="text-decoration:none;margin:0px !important;border-radius:0px !important;"><message:message code="addRow"/></a>
	</div>
	<%if (intRecCount >= 1  && "S".equalsIgnoreCase(strSeverity) && "QueryResults".equalsIgnoreCase(actionType)){%>
				 	<hr id="hrcol">
				 	<table style="font-family:Arial;font-weight:bold;" border="0" width="100%" cellspacing=0 >
				   	<tr>
				    	<td width="90%" style="visibility: visible;color:#000;" >&nbsp;&nbsp;
				     	<message:message code="displayingRecords" /> <%=displayMessageRouting%>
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
	</div>
  </div>
 <script>
 <%if (actionType.equalsIgnoreCase("Clear") == false && surveyAssignmentAC.size() > 0 ){%>
	document.frmSurveyFormDefintions.txtOffsetAppraiser.value = <%=surveyAssignmentAC.size()%>
	<%int intidx = 0;
	for(SurveyAssignmentVb surveyAssignmentVb : surveyAssignmentAC){
		if(intidx >0){ %> 
			 
		<%}%>
		<%if(surveyAssignmentVb.getRecordIndicator() == 1){
			if("S".equalsIgnoreCase(strSeverity) && !"QueryResults".equalsIgnoreCase(actionType)){%>
				addControls1(<%=intidx%>,false,false);
			<%}else{%>
				addControls1(<%=intidx%>,true,true);
			<%}%>
		<%}else{%>
			addControls1(<%=intidx%>,false,true);
		<%}
			if (surveyAssignmentVb.isChecked()){ %>
        	document.getElementById("chkAssigment" + <%=intidx%>).checked = true;
         <%}%>
         document.getElementById("txtStaffId"+<%=intidx%>).value="<%=surveyAssignmentVb.getStaffId()%>";
         document.getElementById("txtStaffName"+<%=intidx%>).value="<%=surveyAssignmentVb.getStaffName()%>";

         document.getElementById("lstSurveyAssignmentStatus"+<%=intidx%>).value="<%=surveyAssignmentVb.getSurveyAssignmentStatus()%>";
         document.getElementById("lstAssignmentStatus"+<%=intidx%>).value="<%=surveyAssignmentVb.getAssignmentStatus()%>";
     	 document.getElementById("htxtMaker" + <%=intidx%>).value =  "<%=surveyAssignmentVb.getMaker()!=0?""+surveyAssignmentVb.getMaker():""%>";
     	document.getElementById("txtMakerRouting" + <%=intidx%>).value =  "<%=surveyAssignmentVb.getMaker()!=0?""+surveyAssignmentVb.getMaker():""%>";
 		 document.getElementById("htxtVerifier" + <%=intidx%>).value = "<%=surveyAssignmentVb.getVerifier()!=0?""+surveyAssignmentVb.getVerifier():""%>";
 		document.getElementById("txtVerifierRouting" + <%=intidx%>).value = "<%=surveyAssignmentVb.getVerifier()!=0?""+surveyAssignmentVb.getVerifier():""%>";
 	     document.getElementById("htxtDateLastModified"+<%=intidx%>).value = "<%=surveyDefinitionVb.getDateLastModified()%>";
		 document.getElementById("htxtnewflag_" + <%=intidx%>).value="<%=surveyDefinitionVb.isNewRecord()%>";
		 document.getElementById("txtPrevStaffTmp" + <%=intidx%>).value="<%=surveyAssignmentVb.getStaffId()%>"; 	
	<%intidx++;
	}
	
	
	if(surveyAssignmentAC.size() < 15){
		for(intRecCount1=intRecCount1+1;intRecCount1<16;intRecCount1++){
		%>
		$('#participantAssignmenttab > tbody').append('<tr id="<%=intRecCount1-1%>" <%if(intRecCount1%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>><td align="center">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td></tr>');
	<%}}
}else {%>
	createControls1(15, addProfile);
<%}%> 
</script>
<%if (actionType.equals("Clear") != true && !"reportingLine".equalsIgnoreCase(actionType) && !"selectedKpi".equalsIgnoreCase(actionType) && (strSeverity == "S" || strSeverity == "")) {%>
		<div id="divMakerVerifier1">
 		<div id="divMakerVerifierInner">
	  		<table border="0"  cellpadding="0" cellspacing="0"  id="makerTable1" width="98%">
					<tr style="background-color: #C9D8EB;">
						<td nowrap width="43.3%" style="padding-left:10px;padding-top:3px;padding-bottom:3px;">
							<b><message:message code="maker"/>&nbsp;&nbsp;&nbsp;:&nbsp;&nbsp;</b>
							<% if (surveyDefinitionVb.getMaker() != 0){%> <%=surveyDefinitionVb.getMaker()%> 
							<input type="hidden" name="htxtmainverifier" value="<%=surveyDefinitionVb.getMaker()%>"/><%}%>					
						</td>
						<td nowrap width="33.3%" style="padding-top:3px;padding-bottom:3px;">
							<b><message:message code="name"/>&nbsp;:&nbsp;&nbsp;</b>
							<% if (surveyDefinitionVb.getMaker() != 0){%> <%=surveyDefinitionVb.getMakerName()%> <%}%>
							<input type="hidden" name="makerName" value="<%=surveyDefinitionVb.getMakerName()%>"/>
						</td>
						<td nowrap style="float: right;padding-top:3px;padding-bottom:3px; padding-right: 10px;">
							<div style="width:190px;text-align: left;">
								<b><message:message code="dateCreated"/>&nbsp;&nbsp;:&nbsp;&nbsp;</b>
								<%=surveyDefinitionVb.getDateCreation()%>
								<input type="hidden" name="dateCreation" value="<%=surveyDefinitionVb.getDateCreation()%>"/>
							</div>
						</td>
					</tr>
			</table>
			<table border="0"  cellpadding="0" cellspacing="0"  id="makerTable1" width="98%">
					<tr style="background-color: #C9D8EB;">
					<td nowrap width="43.3%" style="padding-left:10px;padding-top:3px;padding-bottom:3px;">
						<b><message:message code="verifier" />&nbsp;:&nbsp;&nbsp;</b>
						<%if (surveyDefinitionVb.getVerifier() != 0){%> <%=surveyDefinitionVb.getVerifier()%> 
						<input type="hidden" name="htxtmainverifier" value="<%=surveyDefinitionVb.getVerifier()%>"/><%}%>					
					</td>
					<td nowrap width="33.3%" style="padding-top:3px;padding-bottom:3px;">
						<b><message:message code="name" />&nbsp;:&nbsp;&nbsp;</b>
						<% if (surveyDefinitionVb.getVerifier() != 0){%> <%=surveyDefinitionVb.getVerifierName()%> <%}%>
						<input type="hidden" name="verifierName" value="<%=surveyDefinitionVb.getVerifierName()%>"/>
					</td>
					<td nowrap style="float: right;padding-top:3px;padding-bottom:3px; padding-right: 10px;">
						<div style="width:190px;text-align: left;">
							<b><message:message code="dateModified" />&nbsp;:&nbsp;&nbsp;</b>
							<%=surveyDefinitionVb.getDateLastModified()%>
							<input type="hidden" name="dateLastModified" value="<%=surveyDefinitionVb.getDateLastModified()%>"/>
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
			actionType = '<%=ValidationUtil.isValid(surveyDefinitionVb.getPreviousActionType())? surveyDefinitionVb.getPreviousActionType() : actionType%>';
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
				var limit = document.frmSurveyFormDefintions.elements.length;
				for (i=0;i<limit;i++) {
					document.frmSurveyFormDefintions.elements[i].disabled = true;
				}
			</script>
	<%}}%>
	<% if(!"Clear".equalsIgnoreCase(actionType) && ("S".equalsIgnoreCase(strSeverity))){%>
	<script language="JavaScript">
		disableKeyFields(true);
	</script>
	<% }%>
	<script type="text/javascript" charset="utf-8">
	$(function() {
		$('#txtAssessmentStart').datepick();
		$('#txtassessmentEnd').datepick();
		
	});
	fnUpdateRestrication();
</script>
<script language="JavaScript">
	document.getElementById('idPreviousActionType').value = actionType;
</script>
</form>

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
		<div onclick="lightclose();" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
		<div id="show_hide" style="margin-top:5px;cursor:pointer;" class="x-tool x-tool-toggle "></div>
		<span class="wowwindow-title"><message:message code="surveyDefinitionsQuery" /></span>
	</div>
	<div class="slidingDiv" style="display: block;background-color:#000;height:500px;width:560px;">
	</div>
</div>
<div id="fadecontent" class="black_overlaycontent"></div>
<div id="lightcontentselect" class="white_overlaycontentselect" style="position: absolute;z-index:25">
	<div class="wowwindow-controlbar">
		<div onclick="lightclosereview();" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
		<span class="wowwindow-title"><message:message code='surveyQuestion' /></span>
	</div>
	<div class="slidingDivselect" style="display: block;background-color:#FFF;height:545px;width:560px;border-color: #34549A">
	</div>
</div>
<div id="fadecontentselect" class="black_overlaycontentselect"></div>


<div id="lightcontentselect1" class="white_overlaycontentselect1" style="position: absolute;z-index:25;">
	<div class="wowwindow-controlbar">
		<div onclick="lightclosereview();" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
		<span class="wowwindow-title">Staff Ids</span>
	</div>
	<div class="slidingDivselect1" style="display: block;background-color:#FFF;height:640px;width:875px;border-color: #34549A">
	</div>
</div>
<div id="fadecontentselect1" class="black_overlaycontentselect1"></div>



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
<style type="text/css">
ul.x-tab-strip-top{
	background-image:none !important;
	background-color:#FFFFFF !important;
	border-bottom:0px solid #8db2e3;
}
.x-tab-panel-header{
border:none !important;
}
#tab1 > .x-panel-bwrap > .x-panel-body {
	width:100% !important;
	overflow: hidden;
}
#tab2 > .x-panel-bwrap > .x-panel-body {
	width:100% !important;
	overflow: hidden;
}
.bgWhite{
	background:#fff;
	height:100%;
	overflow:auto;
	
}
.white_overlaycontentselect{
    background-color: #FFFFFF;
    border-top:none;
    display: none;
    left: 25%;
    position: absolute;
    top: 5%;
}
.white_overlaycontentselect1{
    background-color: #FFFFFF;
    border-top:none;
    display: none;
    position: absolute;
    top: 5%;
    left :12%;
}
.slidingDivselect{
	border: 3px solid #828EB4;
	border-top:none;
	padding-top:10px;
	padding-bottom:7px;
	width:580px;
}
.slidingDivselect1{
	border: 3px solid #828EB4;
	border-top:none;
	padding-top:10px;
	padding-bottom:7px;
	width:820px;
}

.black_overlaycontentselect {
    display: none;
    height: 100%;
    left: 0;
    top: 0;
    width: 100%;
}
.black_overlaycontentselect1 {
    display: none;
    height: 100%;
    left: 0;
    top: 0;
    width: 100%;
}
#addRowGridKpi{
	 border-top: 1px solid #005a89;
	 text-align:right;
	 padding-top:5px;
	 padding-bottom:5px;
	 height:auto;
}
#addRowGridApp{
	 border-top: 1px solid #005a89;
	 text-align:right;
	 padding-top:5px;
	 padding-bottom:5px;
	 height:auto;
}
.ext-el-mask{
	background-color:transparent;
}
</style>
<div id="Popupdiv1" class="bgWhite" style="display: none">
</div>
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