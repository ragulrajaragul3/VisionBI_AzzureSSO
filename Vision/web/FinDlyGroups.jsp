<%@page import="com.vision.util.CommonUtils"%>
<%@page import="com.vision.vb.FinDlyGroupSelectionVb"%>
<%@page import="com.vision.vb.FinDlyGroupSelectionVb"%>
<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@include file="taglib_includes.jsp" %>
<%@include file="MagnifierFunction.jsp"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
 <%@page import="com.vision.util.Constants"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.wb.MenuWb"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.vb.FinDlyGroupsVb"%>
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
  	ArrayList<FinDlyGroupSelectionVb> finDlyGroupSelectionAC     = null;
  	String strMakerName       = "";
	String strVerifierName    = "";
	NumSubTabVb vObjNumTab   = null;
	FinDlyGroupsVb finDlyGroupsVb = null;
	ExceptionCode exceptionCode = null;
	ArrayList<NumSubTabVb> statusAC = null;
	ArrayList<AlphaSubTabVb> postedStatusAC = null;
	ArrayList<AlphaSubTabVb> aggregationTypeAC = null;
	ArrayList<NumSubTabVb> recordIndicatorAC = null;
	ArrayList<NumSubTabVb> processTypeAC = null;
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
			aggregationTypeAC = (ArrayList) list.get(2);
			processTypeAC = (ArrayList) list.get(3);
			postedStatusAC = (ArrayList) list.get(4);
		}
	}
	if("Clear".equalsIgnoreCase(actionType)){
		finDlyGroupsVb = new FinDlyGroupsVb();
		finDlyGroupSelectionAC = new ArrayList();
		FinDlyGroupSelectionVb lvOffsetsVb = new FinDlyGroupSelectionVb();
		finDlyGroupSelectionAC.add(lvOffsetsVb);
	}
	if(request.getAttribute("QueryResults") != null){
		List queryList = (ArrayList)request.getAttribute("QueryResults");
		actionType = (String)queryList.get(0);
		exceptionCode = (ExceptionCode)queryList.get(1);
		finDlyGroupsVb = (FinDlyGroupsVb)exceptionCode.getOtherInfo();
		if(exceptionCode.getErrorCode() == 1){
			strSeverity = "S";
			finDlyGroupSelectionAC = (ArrayList)exceptionCode.getResponse();
		}else{
			strSeverity = "F";
			strResult = exceptionCode.getErrorMsg(); 
		}
		intRecCount = finDlyGroupSelectionAC.size();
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
		finDlyGroupsVb = (FinDlyGroupsVb)exceptionCode.getOtherInfo();
		actionType = exceptionCode.getActionType();
		finDlyGroupSelectionAC = (ArrayList)exceptionCode.getResponse();
		if(finDlyGroupSelectionAC==null){
			finDlyGroupSelectionAC = (ArrayList)finDlyGroupsVb.getFinDlyGrpSelection();
		}
		if(finDlyGroupSelectionAC!=null)
			intRecCount = finDlyGroupSelectionAC.size();
	}
	String strLastMove     = "";
	int intDisplaySize     = 20;
	int intPreviousCount   = 0;
	int intNextCount       = 0;
	long totalRows = finDlyGroupsVb.getTotalRows();
	int index = (finDlyGroupsVb.getCurrentPage() == 0 ? 1: finDlyGroupsVb.getCurrentPage());
	ResourceBundle rsb = CommonUtils.getResourceManger();
 	String displayMessage = (((index-1) * pageSize) +1)+"    "+ CommonUtils.getErrorMsg("to ",rsb) +"    "+ ((index * pageSize) > finDlyGroupsVb.getTotalRows() ? finDlyGroupsVb.getTotalRows() : (index * pageSize)) +"    "+ CommonUtils.getErrorMsg("of ",rsb) +"    "+ finDlyGroupsVb.getTotalRows();
%>
<script type="text/javascript" src="js/jquery.dataTables.js"></script>
<script>
actionSeverity = '<%=strSeverity%>';
var dbStatus = '<%=finDlyGroupsVb.getDbStatus()%>';
screenVerificationReqd = '<%=finDlyGroupsVb.isVerificationRequired()%>';
actionType = '<%=actionType%>';
dynamicRowsSize = '<%=intRecCount == 0 ? 1: intRecCount%>';
mainMaker = '<%=finDlyGroupsVb.getMaker()%>';
isSpecialScreen = true;
var intInitIndex = <%if(finDlyGroupSelectionAC.size()<=0){%>0<%}else{%><%=finDlyGroupSelectionAC.size() > intDisplaySize ? intDisplaySize : finDlyGroupSelectionAC.size()-1 %><%}%>;
window.history.forward(-1);
function disableKeyFields(booleanValue){
	document.frmFinDlyGroups.txtCountry.disabled = booleanValue;
	document.frmFinDlyGroups.txtLeBook.disabled = booleanValue;
	document.frmFinDlyGroups.txtGroupReference.disabled = booleanValue;
	document.frmFinDlyGroups.lstRecordIndicator.disabled = booleanValue;
	$('#lstRecordIndicator').trigger("liszt:updated");
	if($('#txtMainPageTotalRows').val() > 0){
		for( i=0;i <= intInitIndex; i++){
			if($('#htxtnewflag'+i).val()!="true"){
				document.getElementById("txtSelectionSequence"+i).disabled = booleanValue;
				document.getElementById("lstRecordIndicator"+i).disabled = booleanValue;
				$('#lstRecordIndicator'+i).trigger("liszt:updated");
			}
		}
	}
}
function fnUpdateRestrication(){
	if(updateRestriction == "Y"){
		if(stringHasValue(updateRestCountry)){
			document.frmFinDlyGroups.txtCountry.value = updateRestCountry;
			document.frmFinDlyGroups.txtCountry.disabled = true;
			$("#imgCountry").removeAttr('onclick');
			$("#imgCountry").css('cursor','default');
		}
		if(stringHasValue(updateRestLeBook)){
			document.frmFinDlyGroups.txtLeBook.value = updateRestLeBook;
			document.frmFinDlyGroups.txtLeBook.disabled = true;
			$("#imgLeBook").removeAttr('onclick');
			$("#imgLeBook").css('cursor','default');
		}		
	}
}
function fnSubmitPP(){
	var output=document.getElementById('lightcontent').innerHTML;
	sessionStorage.setItem("popup",output);
	disableKeyFields(false);
	enableFormItems(false);
	document.frmFinDlyGroups.txtMainPageTotalRows.value = 0;
	document.frmFinDlyGroups.txtMainPageInternalStatus.value = 0;
	fnSubmitForm("queryFinDlyGroups.html","frmFinDlyGroups");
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
function fnQuery(){
	document.getElementById('lightcontentreview').style.display='none';
	document.getElementById('fadecontentreview').style.display='none';
	<%if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length()>0){%>
		sessionStorage.removeItem("popup");
		disableKeyFields(false);
		enableFormItems(false);
		$("#txtCsrfPreventionSalt").prop("disabled",false);
		fnSubmitForm("queryFinDlyGroups.html","frmFinDlyGroups");	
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
		queryString = $("#frmFinDlyGroups").serialize();
		document.getElementById('lightcontent').style.display='block';
		document.getElementById('fadecontent').style.display='block';		
	    if(ajx_req1){
		  	ajx_req1.abort();
	   	}
		/* $('.slidingDiv').html('<img class="ajax-loader" src="images/loading.png"/>');*/
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'queryPopupFinDlyGroups.html?'+queryString,
		 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		 	  beforeSend: function (){
		 	  		document.getElementById('lightcontent').style.display='none';
					document.getElementById('fadecontent').style.display='none';	
         			showProgressBar();
      	  	  },complete: function (){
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
function fnReview(){
	var country = document.getElementById('txtCountry').value;
	var leBook = document.getElementById('txtLeBook').value;
	var groupReference = document.getElementById('txtGroupReference').value;
	var queryString='';
	var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
	queryString=queryString+'groupReference='+groupReference;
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
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'reviewFinDlyGroups.html?'+queryString,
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
	var selectionSequence = document.getElementById('txtSelectionSequence'+intIndex).value;	
	var country = document.getElementById('txtCountry').value;
	var leBook = document.getElementById('txtLeBook').value;
	var groupReference = document.getElementById('txtGroupReference').value;
	var queryString='';
	var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
	queryString=queryString+'groupReference='+groupReference;
	queryString=queryString+'&country='+country;
	queryString=queryString+'&leBook='+leBook;
	queryString=queryString+'&selectionSequence='+selectionSequence;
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
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'reviewFinDlyGroupsOffset.html?'+queryString,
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
	fnSubmitForm("clearFinDlyGroups.html","frmFinDlyGroups");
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
	if(!stringHasValue(document.getElementById('txtGroupReference').value)){
		showAlert("<message:message code='groupReference' javaScriptEscape='true' />", "<message:message code='alertGroupReference' javaScriptEscape='true' />", 'error', 'txtGroupReference');
		return false;
	}
	$('#txtGroupReference').val($('#txtGroupReference').val().toUpperCase());
	if(document.getElementById('lstAggregationType').value == '-1'){
		showAlert("<message:message code='aggregationType' javaScriptEscape='true' />", "<message:message code='alertAggregationType' javaScriptEscape='true' />", 'error', 'lstAggregationType');
		return false;
	}
	if(document.getElementById('lstProcessType').value == '-1'){
		document.getElementById('lstProcessType').value = '1';
	}
	if(!stringHasValue(document.getElementById('txtNewContractId').value) && (document.getElementById('lstAggregationType').value == "OUC" || 
		document.getElementById('lstAggregationType').value == "GROUPREF" || document.getElementById('lstAggregationType').value == "CUSTOMER_ID")) {
		showAlert("<message:message code='newContractId' javaScriptEscape='true' />", "<message:message code='alertNewContractId' javaScriptEscape='true' />", 'error', 'txtNewContractId');
		return false;
	}
	$('#txtNewContractId').val($('#txtNewContractId').val().toUpperCase());
	if(stringHasValue(document.getElementById('txtNewContractId').value) && document.getElementById('lstAggregationType').value == 'ACCOUNT') {
		showAlert("<message:message code='newContractId' javaScriptEscape='true' />", "<message:message code='alertCannotEnterNewContractIdWhereAggregationTypeIsACCOUNT' javaScriptEscape='true' />", 'error', 'txtNewContractId');
		return false;
	}
	if(stringHasValue(document.getElementById('txtNewContractId').value) && document.getElementById('lstAggregationType').value == "CUSTOMER_ID") {
		VisionAlert.show("Cannot enter New Customer Id where Aggregation Type is CUSTOMER_ID", Operations.ERROR);
		showAlert("<message:message code='newContractId' javaScriptEscape='true' />", "<message:message code='alertCannotEnterNewCustomerIdWhereAggregationTypeIsCUSTOMERID' javaScriptEscape='true' />", 'error', 'txtNewContractId');		
		return false;
	}
	if(stringHasValue(document.getElementById('txtNewOuc').value) && document.getElementById('lstAggregationType').value == "OUC") {
		showAlert("<message:message code='newOUC' javaScriptEscape='true' />", "<message:message code='alertCannotEnterNewOUCWhereAggregationTypeIsOUC' javaScriptEscape='true' />", 'error', 'txtNewOuc');
		return false;
	}
	$('#txtNewOuc').val($('#txtNewOuc').val().toUpperCase());
	if(!stringHasValue(document.getElementById('txtNewOuc').value) && document.getElementById('lstAggregationType').value == "GROUPREF") {
		showAlert("<message:message code='newOUC' javaScriptEscape='true' />", "<message:message code='alertNewOUC' javaScriptEscape='true' />", 'error', 'txtNewOuc');		
		return false;
	}
	if(stringHasValue(document.getElementById('txtAvgBsGl').value) && document.getElementById('lstProcessType').value == '1'){
		showAlert("<message:message code='avgBSGL' javaScriptEscape='true' />", "<message:message code='alertCannotEnterAvgBSGLWhereProcessTypeIsInsertNewRecord' javaScriptEscape='true' />", 'error', 'txtAvgBsGl');
		return false;
	}
	$('#txtAvgBsGl').val($('#txtAvgBsGl').val().toUpperCase());
	if(!stringHasValue(document.getElementById('txtAvgBsGl').value) && document.getElementById('lstAggregationType').value == 'GROUPREF'){
		showAlert("<message:message code='avgBSGL' javaScriptEscape='true' />", "<message:message code='alertAvgBSGL' javaScriptEscape='true' />", 'error', 'txtAvgBsGl');
		return false;
	}
	if(document.getElementById('lstApplyFmbAvg').value == '-1'){
		document.getElementById('lstApplyFmbAvg').value= 'N';
	}
	if(!stringHasValue(document.getElementById('txtAvgBsGl').value) && document.getElementById('lstApplyFmbAvg').value == "Y"){
		showAlert("<message:message code='avgBSGL' javaScriptEscape='true' />", "<message:message code='alertAvgBSGL' javaScriptEscape='true' />", 'error', 'txtAvgBsGl');		
		return false;
	}
	if(document.getElementById('lstApplyFmbAvg').value == "Y" && document.getElementById('lstProcessType').value != '2'){
		showAlert("<message:message code='applyFmbAvg' javaScriptEscape='true' />", "<message:message code='alertApplyFMBAvgCanOnlySetToYesWhereProcessTypeIsUpdateExistingRecord' javaScriptEscape='true' />", 'error', 'lstApplyFmbAvg');		
		return false;
	}
	if(document.getElementById('lstFinDlyGroupStatus').value == '-1'){
		document.getElementById('lstFinDlyGroupStatus').value = 0;
	}
	if(stringHasValue(document.getElementById('txtPostedDate').value) && operation == 'Add'){
		document.getElementById('txtPostedDate').value = "";
	}
	
	array= new Array();
	var flag = false;
	var intCount = document.frmFinDlyGroups.htxtoffset.value;
	for (intidx=0 ; intidx < intCount ; intidx++){
		if(document.getElementById("chk"+intidx).checked){
			flag = true;
			if(!fnDoValidate(intidx)){return false;};
			if(!fnValidateDynamicScreens(operation, pVerification,  currentMaker, 'lstFinDlyGroupSelectionStatus'+ intidx, "lstRecordIndicator"+ intidx, "htxtdatabasestatus"+ intidx, "txtMaker"+ intidx)){return false;};
		}
		array.push(document.getElementById("txtSelectionSequence" + intidx).value);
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
			    content:"<message:message code='alertDoyouwantto' javaScriptEscape='true' /> "+content+"<message:message code='alertFinDlyGroupsAllFinDlyGroupsSelectionRecords' javaScriptEscape='true' />"+"\n"+"<message:message code='alertClickYesProceed' javaScriptEscape='true' />",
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
			    content:"<message:message code='alertDoyouwantto' javaScriptEscape='true' /> "+"<message:message code='delete' javaScriptEscape='true' /> "+"<message:message code='alertFinDlyGroupsAllFinDlyGroupsSelectionRecords' javaScriptEscape='true' />"+"\n"+"<message:message code='alertClickYesProceed' javaScriptEscape='true' />",
			    type: "confirm",
			    buttons: [{ value: "<message:message code='yes' javaScriptEscape='true' />" }, { value: "<message:message code='no' javaScriptEscape='true' />" }],
			    success: function (result) {
			        if (result == "<message:message code='yes' javaScriptEscape='true' />") {
			        	fnSubmitForm("deleteFinDlyGroups.html","frmFinDlyGroups");
			        }
			    }
			});
			return;
		}
	}
	return true;
}
function fnConfirmRejAppr(operation){
	if(operation == 'Reject')
		fnSubmitForm("rejectFinDlyGroups.html","frmFinDlyGroups");
	else
		fnSubmitForm("approveFinDlyGroups.html","frmFinDlyGroups");
}
function fnDoValidate(intidx){
	if(!stringHasValue(document.getElementById('txtSelectionSequence'+ intidx).value)){
		showAlert("<message:message code='sequence' javaScriptEscape='true' />", "<message:message code='alertPleaseEnterValueForSequence' javaScriptEscape='true' />", 'error', 'txtSelectionSequence'+ intidx);		
		return false;
	}
	if (!stringHasValue(document.getElementById('txtContractId'+ intidx).value) && !stringHasValue(document.getElementById('txtCustomerId'+ intidx).value)
			&& !stringHasValue(document.getElementById('txtBsGl'+ intidx).value) && !stringHasValue(document.getElementById('txtGlEnrichId'+ intidx).value)
			&& !stringHasValue(document.getElementById('txtVisionOuc'+ intidx).value) && !stringHasValue(document.getElementById('txtOfficeAccount'+ intidx).value)
			&& !stringHasValue(document.getElementById('txtCurrency'+ intidx).value)){
			showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='atleastContractIdCustomerIdBSGLVisionOUCGLEnrichIdOfficeAccountCurrency' javaScriptEscape='true' />", 'error', '');			
			return false;
		}
	if(!stringHasValue(document.getElementById('txtGlEnrichId'+ intidx).value)){
		document.getElementById('txtGlEnrichId'+ intidx).value = "0";
	}
    if (document.getElementById('lstFinDlyGroupSelectionStatus'+ intidx).value == -1 ||document.getElementById("lstFinDlyGroupSelectionStatus" + intidx).value == null){
    	document.getElementById('lstFinDlyGroupSelectionStatus'+ intidx).value = 0;
    	 $('#lstFinDlyGroupSelectionStatus'+intidx).trigger("liszt:updated");
    }
	return true;
}
function fnAdd(){
	if(fnValidate('Add')){
		if(document.getElementById('lstFinDlyGroupStatus').value != 0){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertAdditionofonlyactiverecordisallowed' javaScriptEscape='true' />", 'error', 'lstFinDlyGroupStatus');
			return;
		}		
		fnSubmitForm("addFinDlyGroups.html","frmFinDlyGroups");
	}
}
function fnModify(){
	if(fnValidate('Modify')){
		if(dbStatus == 9 && document.getElementById('lstFinDlyGroupStatus').value == 9){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertCannotmodifyadeletedrecord' javaScriptEscape='true' />", 'error', 'lstFinDlyGroupStatus');			
			return false;
		}
		if(document.getElementById('lstRecordIndicator').value == 3){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertDeletePendingrecordscannotbemodified' javaScriptEscape='true' />", 'error', 'lstFinDlyGroupStatus');			
			return false;
		}
		if(document.getElementById('lstFinDlyGroupStatus').value == 9){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertDeleteStatuscannotbesetthroughModifyoption' javaScriptEscape='true' />", 'error', 'lstFinDlyGroupStatus');
			return false;
		}
		if ((!(dbStatus == 0)) && (!(document.getElementById('lstFinDlyGroupStatus').value == 0))){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertModifyallowedonlyforActiveRecord' javaScriptEscape='true' />", 'error', 'lstFinDlyGroupStatus');			
			return false;
		}
		if(document.getElementById('lstRecordIndicator').value == 2 && (document.getElementById('lstFinDlyGroupStatus').value == 1 
						|| document.getElementById('lstFinDlyGroupStatus').value == 9 || document.getElementById('lstFinDlyGroupStatus').value == 2)){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertOnlyactiverecordisallowedforAddPending' javaScriptEscape='true' />", 'error', 'lstFinDlyGroupStatus');			
			return false;
		}
		if(document.getElementById('lstRecordIndicator').value == 2 && document.getElementById('lstFinDlyGroupStatus').value !=0){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertOnlyactiverecordisallowedforAddPending' javaScriptEscape='true' />", 'error', 'lstFinDlyGroupStatus');			
			return false;
		}
		if(document.getElementById('lstRecordIndicator').value == -1 && document.getElementById('lstFinDlyGroupStatus').value != 0){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertAdditionofonlyactiverecordisallowed' javaScriptEscape='true' />", 'error', 'lstFinDlyGroupStatus');			
			return false;
		}		
		fnSubmitForm("modifyFinDlyGroups.html","frmFinDlyGroups");
	}
}
function fnDelete(){
	if(fnValidate('Delete')){
		if (dbStatus == 9){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertRecordhasalreadybeendeleted' javaScriptEscape='true' />", 'error', 'lstFinDlyGroupStatus');			
			return false;
		}
		fnSubmitForm("deleteFinDlyGroups.html","frmFinDlyGroups");
	}
}
function fnReject(){
	if(fnValidate('Reject')){
		fnSubmitForm("rejectFinDlyGroups.html","frmFinDlyGroups");
	}
}
function fnApprove(){
	if(fnValidate('Approve')){
		var intCount = document.frmFinDlyGroups.htxtoffset.value;
		for (intidx=0 ; intidx < intCount ; intidx++){
			if(document.getElementById("chk"+intidx).checked){
				if(currentMaker == document.getElementById("txtMaker"+intidx).innerHTML){
					showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertMakercannotapprove' javaScriptEscape='true' />", 'error', '');
				}
			}
		}		
		fnSubmitForm("approveFinDlyGroups.html","frmFinDlyGroups");
	}
}
function fnChangedRecord(intRecordno) {
	document.getElementById("chk"+intRecordno).checked = true;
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
			$('#gridtableID > tbody').append('<tr id="'+intIndex+'" class="'+cls+'"><td align="center">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td></tr>');
        }
    }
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
    
    if(intIndex % 2==0)
		e1.className  = 'row1';
    else
    	e1.className  = 'row2';
    td1.align='center';
    td2.align='left';
    td3.align='left';
    td4.align='left';
    td5.align='left';
    td6.align='left';
    td7.align='left';
    td8.align='left';
    td9.align='left';
    td10.align='left';
    td11.align='left';
    td12.align='center';
    td13.align='center';
    td14.align='center';
    
    td1.innerHTML="<input class=checkbox type=checkbox name='chk" + intIndex + "' id='chk" + intIndex + "' >";

	td2.innerHTML = "<input class='x-form-text x-form-field' type='text' name='txtSelectionSequence"+ intIndex + "' id='txtSelectionSequence"+ intIndex + "' value='' style='width:80%; text-align:right' size=100 maxlength=12 onkeypress='return blockNonNumbers(this, event, false, false);' onBlur='fnOnlyInt(event, this);fnChangedRecord("+ intIndex +");'>"

	td3.innerHTML = "<input class='x-form-text x-form-field' type='text' name='txtContractId"+ intIndex + "' id='txtContractId"+ intIndex + "' value='' style='width:94%;text-transform: uppercase' size=180 maxlength=20 onkeyup='return fnEnterAlphaNumber(event, this);' onkeypress='return fnEnterAlphaNumber(event, this);' onBlur='fnEnterAlphaNumber(event, this);fnChangedRecord("+ intIndex +");'>"

	strInnerHtml = "<input class='x-form-text x-form-field' type='text' name='txtCustomerId"+ intIndex + "' id='txtCustomerId"+ intIndex + "' value='' style='width:80%;text-transform: uppercase' size=150 maxlength=14 onkeyup='return fnEnterAlphaNumber(event, this);' onkeypress='return fnEnterAlphaNumber(event, this);' onBlur='fnEnterAlphaNumber(event, this);fnChangedRecord("+ intIndex +");'>"
	strInnerHtml = strInnerHtml +"&nbsp;<img src='images/nav_screen_23.png' class='magimg' id='imgCustomerId"+intIndex+"' onClick=\"fnCustomers('txtCustomerId"+ intIndex + "', '', 'txtCountry', 'txtLeBook', '<message:message code='customerId'/>')\" style='cursor:pointer;' >";
	td4.innerHTML= strInnerHtml;
	
    strInnerHtml = "<input class='x-form-text x-form-field' type='text' name='txtBsGl"+ intIndex + "' id='txtBsGl"+ intIndex + "' value='' style='width:70%' size=85 maxlength=12 onkeypress='return blockNonNumbers(this, event, false, false);' onBlur='fnOnlyInt(event, this);fnChangedRecord("+ intIndex +");'>";
    strInnerHtml = strInnerHtml +"&nbsp;<img src='images/nav_screen_23.png' class='magimg' id='imgBsGl"+intIndex+"' onClick=\"fnGlCodes('txtBsGl"+ intIndex + "', '', 'txtCountry', 'txtLeBook', '<message:message code='bsGl'/>')\" style='cursor:pointer;' >";
    td5.innerHTML= strInnerHtml;

    strInnerHtml = "<input class='x-form-text x-form-field' type='text' name='txtGlEnrichId"+ intIndex + "' id='txtGlEnrichId"+ intIndex + "' value='' style='width:70%;text-transform: uppercase' size=85 maxlength=4 onkeyup='return fnEnterAlphaNumber(event, this);' onkeypress='return fnEnterAlphaNumber(event, this);' onBlur='fnOnlyInt(event, this);fnChangedRecord("+ intIndex +");'>";
    strInnerHtml = strInnerHtml +"&nbsp;<img src='images/nav_screen_23.png' class='magimg' id='imgPlGl"+intIndex+"' onClick=\"fnGlEnrichId('txtGlEnrichId"+ intIndex + "', '', '<message:message code='plGL'/>')\" style='cursor:pointer;' >";
    td6.innerHTML= strInnerHtml;

    strInnerHtml = "<input class='x-form-text x-form-field' type='text' name='txtVisionOuc"+ intIndex + "' id='txtVisionOuc"+ intIndex + "' value='' style='width:70%;text-transform: uppercase' size=120 maxlength=20 onkeyup='return fnEnterAlphaNumber(event, this);' onkeypress='return fnEnterAlphaNumber(event, this);' onBlur='fnEnterAlphaNumber(event, this);fnChangedRecord("+ intIndex +");'>";
    strInnerHtml = strInnerHtml +"&nbsp;<img src='images/nav_screen_23.png' class='magimg' id='imgVisionOuc"+intIndex+"' onClick=\"fnVisionOuc('txtVisionOuc"+ intIndex + "', '', 'txtCountry', 'txtLeBook', '<message:message code='visionOUC'/>')\" style='cursor:pointer;' >";
    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtrecordflag" + intIndex + "' id = 'htxtrecordflag" + intIndex + "'> ";
    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtstatus" + intIndex + "' id = 'htxtstatus" + intIndex + "' value=-1> ";
    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtMaker" + intIndex + "' id = 'htxtMaker" + intIndex + "'> ";
    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtVerifier" + intIndex + "' id = 'htxtVerifier" + intIndex + "'> ";    
    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtDateCreated" + intIndex + "' id = 'htxtDateCreated" + intIndex + "'> ";
    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtDateLastModified" + intIndex + "' id = 'htxtDateLastModified" + intIndex + "'> ";
    td7.innerHTML= strInnerHtml;

    td8.innerHTML = "<input class='x-form-text x-form-field' type='text' name='txtOfficeAccount"+ intIndex + "' id='txtOfficeAccount"+ intIndex + "' value='' style='width:90%;text-transform: uppercase' size=180 maxlength=20 onkeyup='return fnEnterAlphaNumber(event, this);' onkeypress='return fnEnterAlphaNumber(event, this);' onBlur='fnEnterAlphaNumber(event, this);fnChangedRecord("+ intIndex +");'>"

    strInnerHtml = "<input class=' x-form-text x-form-field' type='text' name='txtCurrency"+ intIndex + "' id='txtCurrency"+ intIndex + "' value='' style='text-transform: uppercase;width:65%' maxlength=3 onKeyup='return fnEnterOnlyAlpha(event,this);' onkeypress='return fnEnterOnlyAlpha(event,this);' onBlur='fnEnterOnlyAlpha(event, this);fnChangedRecord("+ intIndex +");' >"
    strInnerHtml = strInnerHtml +"&nbsp;<img src='images/nav_screen_23.png' class='magimg' id='magnifUser"+intIndex+"' onClick=\"fnCurrency('txtCurrency"+ intIndex + "', '', '<message:message code='currency'/>')\" style='cursor:pointer;' >";     
    td9.innerHTML= strInnerHtml;    
    
    strInnerHtml = " <select class='chosen-select' style='width:100%' name='lstFinDlyGroupSelectionStatus"+ intIndex + "'  id='lstFinDlyGroupSelectionStatus"+ intIndex + "' onChange=\"fnChangedRecord('"+ intIndex +"',this);\" size=1>";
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
    td10.innerHTML= strInnerHtml;
    
    strInnerHtml = " <select class='chosen-select'  style='width:100%' name='lstRecordIndicator"+ intIndex + "' id='lstRecordIndicator"+ intIndex + "' onChange=\"fnChangedRecord('"+ intIndex +"',this);\" size=1>";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code="select" /></option>";
    <% for (int intidx = 0; intidx < recordIndicatorAC.size(); intidx++){%>
    	<%NumSubTabVb frNumTab = (NumSubTabVb) recordIndicatorAC.get(intidx);%>
	    	strInnerHtml = strInnerHtml + "<option value = '<%=frNumTab.getNumSubTab()%>' ><%=frNumTab.getDescription()%></option>";
     <%}%>
    strInnerHtml = strInnerHtml + " </select>";
	td11.innerHTML= strInnerHtml;
	    //Maker
    td12.innerHTML= "<label type=text style='text-align:center;width: 50px;color:#000;' name='txtMaker" + intIndex + "' id='txtMaker" + intIndex + "'/>";
    //Verifier
    td13.innerHTML= "<label type=text style='text-align:center;width: 50px;color:#000;' name='txtVerifier" + intIndex + "' id='txtVerifier" + intIndex + "' />";
	if(enableA == true || enableA =="true"){
		td14.innerHTML=" <a  onClick='javascript:fnReviewView("+intIndex+");fnRevDrag()' style='cursor:hand;color:#4D6096;' href='#' name='Review"+intIndex+"'><message:message code='view' /></a>"; 
	}else{
    	td14.innerHTML= " <a  style='color: gray;'><message:message code='view' /></a>";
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
		}else{
			tableObj.getElementsByTagName('tbody')[0].appendChild(e1);
		}
	}
 }

function fnExtraRecAdder(Obj){
    elename = '';
	var intidx = 0
	var check = 0;
	var intCount = document.frmFinDlyGroups.htxtoffset.value;
	for (intidx=intCount-1 ; intidx < intCount ; intidx++){
		check = 0;
		if(!fnDoValidate(intidx)){return false;};
	}
	intidx = intidx + 1;
	addControls(intidx-1,false,true);
	document.frmFinDlyGroups.htxtoffset.value = intidx;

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
	fnSubmitForm("queryFinDlyGroups.html","frmFinDlyGroups");
}
function enableFormItems(booleanValue){
	var limit = document.frmFinDlyGroups.elements.length;
	for (i=0;i<limit;i++) {
		document.frmFinDlyGroups.elements[i].disabled = booleanValue;
	}
	var intCount = document.frmFinDlyGroups.htxtoffset.value;
}

$(document).ready(function(){
	var cenH=$('#center').parent().height();
	
	var mvH=0;
	var pagH=0;
	var disTabH=0;
	var tabH=0;
	var actH=0;
	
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
	
	var dataH=cenH - (tabH + pagH + mvH + disTabH+10); 
	var maxH=(dataH/cenH)*100;
	var maxDataH=(maxH/100)*cenH;
		
	table=$('.display').dataTable( {
		"scrollY":""+dataH+"px",
 		"scrollCollapse": true,
		"paging": false,
		"searching": false,
		"info": false,
		"ordering": false,
		"destroy": false,
		"bAutoWidth": false,
		"sScrollX": "99%",
	    "sScrollXInner": "135%",
        "columns": [
                  { width: "2%" },
                  { width: "5%" },
                  { width: "12%" },
                  { width: "12%" },
                  { width: "10%" },
                  { width: "10%" },
                  { width: "10%" },
                  { width: "6%" },
                  { width: "7%" },
                  { width: "6%" },
                  { width: "8%" },
                  { width: "5%" },
                  { width: "5%" },
                  { width: "17%" }
              ]
	     });
	    if($('.dataTables_scrollBody').length>0){
	    	$('.dataTables_scrollBody').css('max-height',maxDataH + "px");
	    }
		$(window).resize( function () {
			table.fnAdjustColumnSizing(false);
			var t = setTimeout(function () { table.fnAdjustColumnSizing(false);}, 100);
        });
});
</script>
<form method="POST" name="frmFinDlyGroups" id="frmFinDlyGroups">
	<input type="hidden" name="MainPageInternalStatus" id="txtMainPageInternalStatus" value="<%=finDlyGroupsVb.getInternalStatus() %>"/>
	<input type="hidden" name="MainPageCurrentPage" id="txtMainPageCurrentPage" value="<%=finDlyGroupsVb.getCurrentPage() %>"/>
	<input type="hidden" name="MainPageTotalRows" id="txtMainPageTotalRows" value="<%=finDlyGroupsVb.getTotalRows() %>"/>
	<input type="hidden" name="txtRecodCount" value="<%=intRecCount%>"/>
	<input type="hidden" name="isPagination" id="isPagination" value="false"/>
	<input type="hidden" name="htxtoffset" value="<%=intRecCount == 0 ? 1: intRecCount%>">
	<input type="hidden" id="idPreviousActionType" name="previousActionType"/>	
	<input type="hidden" id="txtPendingRecordsCount" value="<%= finDlyGroupsVb.getPendingRecordsCount()%>"/>
	<input type="hidden" id="txtOffsetRecordsCount" value="<%= finDlyGroupsVb.getFinDlyGrpSeleRecordsCount()%>"/>
	<input type="hidden" name="dateCreation" value="<%=finDlyGroupsVb.getDateCreation()%>"/>
<input type="hidden" name="dateLastModified" value="<%=finDlyGroupsVb.getDateLastModified()%>"/>
<input type="hidden" name="maker" value="<%=finDlyGroupsVb.getMaker()%>"/>
<input type="hidden" name="verifier" value="<%=finDlyGroupsVb.getVerifier()%>"/>
<input type="hidden" name="csrfPreventionSalt" id="txtCsrfPreventionSalt" value="<c:out value='${csrfPreventionSalt}'/>"/>
	<table width="100%" cellspacing="0" cellpadding="0" border="0" id="tableID">
		<tr>
		<td nowrap><message:message code="recordIndicator" /></td>
		<td >
	       <select class='chosen-select'  name="recordIndicator" id="lstRecordIndicator" style="width:188px;">
	       <option selected value="-1"><message:message code="select" /></option>
				<% for (Ctr = 0; Ctr < recordIndicatorAC.size(); Ctr++){
				vObjNumTab = (NumSubTabVb) recordIndicatorAC.get(Ctr);
				if (finDlyGroupsVb.getRecordIndicator()== vObjNumTab.getNumSubTab()){%>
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
				<select class='chosen-select'  name="finDlyGroupStatus" id="lstFinDlyGroupStatus" style="width:188px;">
				<option value="-1"><message:message code="select" /></option>
				<% for (NumSubTabVb numSubTabVb : statusAC){
				if (finDlyGroupsVb.getFinDlyGroupStatus()== numSubTabVb.getNumSubTab()){%>
				<option Selected value = "<%=numSubTabVb.getNumSubTab()%>" >  <%=numSubTabVb.getDescription().trim()%></option>
				<%}else{%>
				<option value = "<%=numSubTabVb.getNumSubTab()%>" >  <%=numSubTabVb.getDescription().trim()%></option>
				<%}}%>
				</select>
		</td>
	</tr>
		<tr>
			<td id="tdID"><message:message code="country" />&nbsp;<span style="color:red;">*</span></td>
			<td id="tdID"> 
				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="country" style="width: 180px; text-transform: uppercase" 
				maxlength="2" id="txtCountry" value="<%=finDlyGroupsVb.getCountry()%>" onkeyup="return fnEnterOnlyAlpha(event,this);" onkeypress="return fnEnterOnlyAlpha(event,this);" 
				onBlur="fnEnterOnlyAlpha(event, this);">
				<img src="images/nav_screen_23.png" class='magimg' id='imgCountry' onclick="fnCountryLeBook('txtCountry', 'txtLeBook', '', '<message:message code='countryLEBook' />')"/>
			</td>
			<td id="tdID"><message:message code="leBook" />&nbsp;<span style="color:red;">*</span></td>
			<td id="tdID">
				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="leBook" style="width: 180px;"
				maxlength="2" id="txtLeBook" value="<%=finDlyGroupsVb.getLeBook()%>" onkeypress="return blockNonNumbers(this, event, false, false);">
				<img src="images/nav_screen_23.png" class='magimg' id='imgLeBook' onclick="fnCountryLeBook('txtCountry', 'txtLeBook', '', '<message:message code='countryLEBook' />')"/>
			</td>
			<td id="tdID" nowrap><message:message code="postedStatus" /></td>
			<td id="tdID">
				<select class='chosen-select'  name="postedStatus" id="lstPostedStatus" style="width:188px;">
				<option value="-1"><message:message code="select" /></option>
				<% for (AlphaSubTabVb alphaSubTabVb : postedStatusAC){
					if (finDlyGroupsVb.getPostedStatus().equalsIgnoreCase(alphaSubTabVb.getAlphaSubTab())){%>
						<option Selected value = "<%=alphaSubTabVb.getAlphaSubTab()%>" >  <%=alphaSubTabVb.getDescription().trim()%></option>
					<%}else{%>
						<option value = "<%=alphaSubTabVb.getAlphaSubTab()%>" >  <%=alphaSubTabVb.getDescription().trim()%></option>
					<%}}%>
				</select>
			</td>
		</tr>
		<tr>
			<td id="tdID"><message:message code="groupReference" />&nbsp;<span style="color:red;">*</span></td>
			<td id="tdID">
				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="groupReference" style="width: 180px;text-transform: uppercase;"
				maxlength="10" id="txtGroupReference" value="<%=finDlyGroupsVb.getGroupReference()%>" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
				onBlur="fnEnterAlphaNumber(event, this);">
			</td>
			<td id="tdID"><message:message code="postdate" /></td>
			<td id="tdID">
				<input class=" x-form-text x-form-field" readonly="readonly" type="text" autocomplete="off" name="postedDate" style="width: 180px;background-color: white" 
				id="txtPostedDate" value="<%=finDlyGroupsVb.getPostedDate()%>">
			</td>			
		</tr>	
		<tr>
			<td id="tdID"><message:message code="aggregationType" /></td>
			<td id="tdID">
			  
				<select class='chosen-select'  name="aggregationType" id="lstAggregationType" style="width:188px;">
				<option value="-1"><message:message code="select" /></option>
				<% for (AlphaSubTabVb alphaSubTabVb : aggregationTypeAC){
					if (finDlyGroupsVb.getAggregationType().equalsIgnoreCase(alphaSubTabVb.getAlphaSubTab())){%>
						<option Selected value = "<%=alphaSubTabVb.getAlphaSubTab()%>" >  <%=alphaSubTabVb.getDescription().trim()%></option>
					<%}else{%>
						<option value = "<%=alphaSubTabVb.getAlphaSubTab()%>" >  <%=alphaSubTabVb.getDescription().trim()%></option>
					<%}}%>
				</select>
			</td>
			<td id="tdID"><message:message code="processType" /></td>
			<td id="tdID">
			  
				<select class='chosen-select'  name="processType" id="lstProcessType" style="width:188px;">
				<option value="-1"><message:message code="select" /></option>
				<% for (NumSubTabVb numSubTabVb : processTypeAC){
				if (finDlyGroupsVb.getProcessType()== numSubTabVb.getNumSubTab()){%>
				<option Selected value = "<%=numSubTabVb.getNumSubTab()%>" >  <%=numSubTabVb.getDescription().trim()%></option>
				<%}else{%>
				<option value = "<%=numSubTabVb.getNumSubTab()%>" >  <%=numSubTabVb.getDescription().trim()%></option>
				<%}}%>
				</select>
			</td>
			<td id="tdID"><message:message code="applyFmbAvg"/></td>
			<td id="tdID"> 
				 <select class='chosen-select' name="applyFmbAvg" id="lstApplyFmbAvg" style="width:188px;" >
	              <option selected value="-1" ><message:message code="select" /></option>
	 	           <option  value = "Y" <%if("Y".equalsIgnoreCase(finDlyGroupsVb.getApplyFmbAvg()) && "Clear".equalsIgnoreCase(actionType) != true){ %> selected <%} %> ><message:message code="yes" /></option>
			       <option value = "N" <%if("N".equalsIgnoreCase(finDlyGroupsVb.getApplyFmbAvg()) && "Clear".equalsIgnoreCase(actionType) != true){ %> selected <%} %> ><message:message code="no" /></option>				
				 </select>
			</td>			
		</tr>
		<tr>
			<td id="tdID"><message:message code="newContractId" /></td>
			<td id="tdID">
				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="newContractId" style="width: 180px;text-transform: uppercase;"
				maxlength="20" id="txtNewContractId" value="<%=finDlyGroupsVb.getNewContractId()%>" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
				onBlur="fnEnterAlphaNumber(event, this);">
			</td>
			<td id="tdID"><message:message code="newCustomerId" /></td>
			<td id="tdID"> 
				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="newCustomerId" style="width: 180px; text-transform: uppercase" 
				maxlength="14" id="txtNewCustomerId" value="<%=finDlyGroupsVb.getNewCustomerId()%>" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
				onBlur="fnEnterAlphaNumber(event, this);">
				<img src="images/nav_screen_23.png" style="cursor: pointer;" onclick="fnCustomers('txtNewCustomerId', '', 'txtCountry', 'txtLeBook', '<message:message code='newCustomerId' />')"/>
			</td>			
		</tr>		
		<tr>
			<td id="tdID"><message:message code="newOUC" /></td>
			<td id="tdID"> 
				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="newOuc" style="width: 180px; text-transform: uppercase" 
				maxlength="20" id="txtNewOuc" value="<%=finDlyGroupsVb.getNewOuc()%>" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
				onBlur="fnEnterAlphaNumber(event, this);">
				<img src="images/nav_screen_23.png" class='magimg' id='imgCountry' onclick="fnVisionOuc('txtNewOuc', '', 'txtCountry', 'txtLeBook', '<message:message code='newOUC' />')"/>
			</td>
			<td id="tdID"><message:message code="avgBSGL" /></td>
			<td id="tdID">
				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="avgBsGl" style="width: 180px;text-transform: uppercase"
				maxlength="12" id="txtAvgBsGl" value="<%=finDlyGroupsVb.getAvgBsGl()%>" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
				onBlur="fnEnterAlphaNumber(event, this);">
				<img src="images/nav_screen_23.png" class='magimg' id='imgLeBook' onclick="fnGlCodes('txtAvgBsGl', '', 'txtCountry', 'txtLeBook', '<message:message code='avgBSGL' />')"/>
			</td>
		</tr>
	</table>
	   <table class="display" id="gridtableID">
            <thead>
                <tr>
             
				<th style="width: 2%" class="ui-state-default" nowrap><input class=checkbox type="checkbox" name="chkAll" id="chkAll" onClick="javascript:fnCheckAll('chkAll')"/></th>
				<th style="width: 5%" class="ui-state-default" nowrap><message:message code="sequence"/>&nbsp;<font color="#FF0000">*</font></th>
		        <th style="width: 12%" class="ui-state-default" nowrap><message:message code="ContractId" /></th>
		        <th style="width: 12%" class="ui-state-default" nowrap><message:message code="customerId" /></th>
		        <th style="width: 10%" class="ui-state-default" nowrap><message:message code="bsGL" /></th>
		        <th style="width: 10%" class="ui-state-default" nowrap><message:message code="glEnrichId" /></th>
		        <th style="width: 10%" class="ui-state-default" nowrap><message:message code="visionOUC" /></th>
		        <th style="width: 6%" class="ui-state-default" nowrap><message:message code="officeAccount" /></th>
		        <th style="width: 7%" class="ui-state-default" nowrap><message:message code="currency" /></th>
		        <th style="width: 5%" class="ui-state-default" nowrap><message:message code="status" /></th>  
		        <th style="width: 8%" class="ui-state-default" nowrap><message:message code="recordIndicator" /></th>
		        <th style="width: 5%" class="ui-state-default" nowrap><message:message code="maker" /></th>
		        <th style="width: 5%" class="ui-state-default" nowrap><message:message code="verifier" /></th>
		        <th style="width: 17%" class="ui-state-default" nowrap><message:message code="review" /></th>
                </tr>
            </thead>
			<tbody></tbody>
		</table>
<script>
<%if (actionType.equalsIgnoreCase("Clear") == false && finDlyGroupSelectionAC.size() > 0 ){%>
	document.frmFinDlyGroups.htxtoffset.value = <%=finDlyGroupSelectionAC.size()%>
	<%int intidx = 0;
	for(FinDlyGroupSelectionVb finDlyGroupSelectionVb : finDlyGroupSelectionAC){
		if(intidx >0){ %> 
			<%-- changeAddImage('<%=intidx-1%>'); --%> 
		<%}%>
		<%if(finDlyGroupSelectionVb.getRecordIndicator() == 1){
			if("S".equalsIgnoreCase(strSeverity) && !"QueryResults".equalsIgnoreCase(actionType)){%>
				addControls(<%=intidx%>,false,false);
			<%}else{%>
				addControls(<%=intidx%>,true,true);
			<%}%>
		<%}else{%>
			addControls(<%=intidx%>,false,true);
		<%}
			if (finDlyGroupSelectionVb.isChecked()){ %>
        	document.getElementById("chk" + <%=intidx%>).checked = true;
         <%}%>
			document.getElementById("txtSelectionSequence"+<%=intidx%>).value = "<%=finDlyGroupSelectionVb.getSelectionSequence() %>";			
			document.getElementById("txtContractId"+<%=intidx%>).value = "<%=finDlyGroupSelectionVb.getContractId()%>";
			document.getElementById("txtCustomerId"+<%=intidx%>).value = "<%=finDlyGroupSelectionVb.getCustomerId()%>";
			document.getElementById("txtBsGl"+<%=intidx%>).value = "<%=finDlyGroupSelectionVb.getBsGl()%>";
			document.getElementById("txtGlEnrichId"+<%=intidx%>).value = "<%=finDlyGroupSelectionVb.getGlEnrichId()%>";
			document.getElementById("txtVisionOuc"+<%=intidx%>).value = "<%=finDlyGroupSelectionVb.getVisionOuc()%>";
			document.getElementById("txtCurrency"+<%=intidx%>).value = "<%=finDlyGroupSelectionVb.getCurrency()%>";
			document.getElementById("lstFinDlyGroupSelectionStatus"+<%=intidx%>).value = "<%=finDlyGroupSelectionVb.getFinDlyGroupSelectionStatus()%>";
			document.getElementById("htxtdatabasestatus"+<%=intidx%>).value = "<%=finDlyGroupSelectionVb.getFinDlyGroupSelectionStatus()%>";
			document.getElementById("htxtnewflag" + <%=intidx%>).value="<%=finDlyGroupSelectionVb.isNewRecord()%>";
            document.getElementById("lstRecordIndicator" + <%=intidx%>).value = "<%=finDlyGroupSelectionVb.getRecordIndicator()%>";
     		document.getElementById("htxtdatabaserecodindicator" + <%=intidx%>).value="<%=finDlyGroupSelectionVb.getRecordIndicator()%>";
     		document.getElementById("htxtDateLastModified"+<%=intidx%>).value = "<%=finDlyGroupSelectionVb.getDateLastModified()%>";
     		document.getElementById("txtMaker" + <%=intidx%>).innerHTML = "<%=finDlyGroupSelectionVb.getMaker()!=0?""+finDlyGroupSelectionVb.getMaker():""%>";
     		document.getElementById("txtVerifier" + <%=intidx%>).innerHTML = "<%=finDlyGroupSelectionVb.getVerifier()!=0?""+finDlyGroupSelectionVb.getVerifier():""%>";
     		document.getElementById("htxtDateCreated"+<%=intidx%>).value = "<%=finDlyGroupSelectionVb.getDateCreation()%>";
			document.getElementById("htxtMaker" + <%=intidx%>).value =  "<%=finDlyGroupSelectionVb.getMaker()!=0?""+finDlyGroupSelectionVb.getMaker():""%>";
			document.getElementById("htxtVerifier" + <%=intidx%>).value = "<%=finDlyGroupSelectionVb.getVerifier()!=0?""+finDlyGroupSelectionVb.getVerifier():""%>";		
	<%intidx++;
	}
	if(intRecCount < 20){
		for(intRecCount=intRecCount+1;intRecCount<21;intRecCount++){
		%>
		$('#gridtableID > tbody').append('<tr id="<%=intRecCount-1%>" <%if(intRecCount%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>><td align="center">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td></tr>');
	<%}}
}else {%>
	createControls(20, addProfile);
<%}%>
fnUpdateRestrication();
$(function() {
	$('#txtPostedDate').datepick();
});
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
<%if (actionType.equals("Clear") != true && (strSeverity == "S" || strSeverity == "")) {%>
	<div width="100%" id="divMakerVerifier1">

		<div id="divMakerVerifierInner">
				<table border="0"  cellpadding="0" cellspacing="0"  id="makerTable1" width="98%">
					<tr style="background-color: #C9D8EB;">
						<td nowrap width="43.3%" style="padding-left:10px;padding-top:3px;padding-bottom:3px;">
							<b><message:message code="maker"/>&nbsp;&nbsp;&nbsp;:&nbsp;&nbsp;</b>
							<% if (finDlyGroupsVb.getMaker() != 0){%> <%=finDlyGroupsVb.getMaker()%> 
							<input type="hidden" name="htxtmainverifier" value="<%=finDlyGroupsVb.getMaker()%>"/><%}%>					
						</td>
						<td nowrap width="33.3%" style="padding-top:3px;padding-bottom:3px;">
							<b><message:message code="name"/>&nbsp;:&nbsp;&nbsp;</b>
							<% if (finDlyGroupsVb.getMaker() != 0){%> <%=finDlyGroupsVb.getMakerName()%> <%}%>
							<input type="hidden" name="makerName" value="<%=finDlyGroupsVb.getMakerName()%>"/>
						</td>
						<td nowrap style="float: right;padding-top:3px;padding-bottom:3px; padding-right: 10px;">
							<div style="width:190px;text-align: left;">
								<b><message:message code="dateCreated"/>&nbsp;&nbsp;:&nbsp;&nbsp;</b>
								<%=finDlyGroupsVb.getDateCreation()%>
								<input type="hidden" name="dateCreation" value="<%=finDlyGroupsVb.getDateCreation()%>"/>
							</div>
						</td>
					</tr>
			</table>
			<table border="0"  cellpadding="0" cellspacing="0"  id="makerTable1" width="98%">
					<tr style="background-color: #C9D8EB;">
					<td nowrap width="43.3%" style="padding-left:10px;padding-top:3px;padding-bottom:3px;">
						<b><message:message code="verifier" />&nbsp;:&nbsp;&nbsp;</b>
						<%if (finDlyGroupsVb.getVerifier() != 0){%> <%=finDlyGroupsVb.getVerifier()%> 
						<input type="hidden" name="htxtmainverifier" value="<%=finDlyGroupsVb.getVerifier()%>"/><%}%>					
					</td>
					<td nowrap width="33.3%" style="padding-top:3px;padding-bottom:3px;">
						<b><message:message code="name" />&nbsp;:&nbsp;&nbsp;</b>
						<% if (finDlyGroupsVb.getVerifier() != 0){%> <%=finDlyGroupsVb.getVerifierName()%> <%}%>
						<input type="hidden" name="verifierName" value="<%=finDlyGroupsVb.getVerifierName()%>"/>
					</td>
					<td nowrap style="float: right;padding-top:3px;padding-bottom:3px; padding-right: 10px;">
						<div style="width:190px;text-align: left;">
							<b><message:message code="dateModified" />&nbsp;:&nbsp;&nbsp;</b>
							<%=finDlyGroupsVb.getDateLastModified()%>
							<input type="hidden" name="dateLastModified" value="<%=finDlyGroupsVb.getDateLastModified()%>"/>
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
			actionType = '<%=finDlyGroupsVb.getPreviousActionType()%>';
			showAlert("<message:message code='error' javaScriptEscape='true' />", "<%=strResult%>", 'error', '');
		</script>	
<%}else if("S".equalsIgnoreCase(strSeverity)){%>
		<script>
			document.frmFinDlyGroups.txtMainPageTotalRows.value = 0;
			showAlert("<message:message code='success' javaScriptEscape='true' />", "<%=strResult%>", '', '');
			enableFormItems(true);
			document.getElementById("divMakerVerifier").style.display='none';
		</script>
<%}}
if(!"Clear".equalsIgnoreCase(actionType) && finDlyGroupsVb.getTotalRows() >= 0 && "S".equalsIgnoreCase(strSeverity)){ %>
<script language="JavaScript">
	disableKeyFields(true);
</script>
<%}%>
<script language="JavaScript">
document.getElementById('idPreviousActionType').value = actionType;
</script>

	<div id="lightcontentreview" class="white_overlaycontentreview">
		<div class="wowwindow-controlbar">
			<div onclick="lightclosereview();" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
			<span class="wowwindow-title"><message:message code="finDlyGroups" />&nbsp;&nbsp; <message:message code='review' /></span>
		</div>
		<div class="slidingDivreview" style="display: block;background-color:#000;height:500px;width:560px;">
		</div>
	</div>
	<div id="fadecontentreview" class="black_overlaycontentreview"></div>
<div id="lightcontent" class="white_overlaycontent">
	<div class="wowwindow-controlbar">
		<div onclick="lightclose();" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
		<div id="show_hide" style="margin-top:5px;cursor:pointer;" class="x-tool x-tool-toggle "></div>
		<span class="wowwindow-title"><message:message code="finDlyGroups" />&nbsp;&nbsp; <message:message code="query" /></span>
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