<%@page import="com.vision.util.CommonUtils"%>
<%@page import="com.vision.vb.FinAdjRemapsVb"%>
<%@page import="com.vision.vb.KPIProcessDefinitionVb"%>
<%@page import="com.vision.vb.KPIProcessDefinitionDetailsVb"%>
<%@page import="com.vision.vb.KPIProcessRoutingVb"%>
<%@page import="com.vision.vb.KPIProcessRoutingDetailsVb"%>
<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@include file="taglib_includes.jsp" %>
<%@include file="MagnifierFunction.jsp"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
 <%@page import="com.vision.util.Constants"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.wb.MenuWb"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@include file="StringUtils.jsp"%>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<%	/* JSP Variables Initialisation */
	int intRecCount        = 0;
	int intAppraiserRecCount = 0;
	String strCategory        = "";
	String detKpi="";
  	String actionType         = "Clear";
  	String strResult          = "";
  	String strSeverity        = "S";
  	int Ctr                   = 0;
  	int Ctr2                  = 0;
  	int pageSize = 20;
  	String previousActionType =""; 
  	HttpSession httpses       = request.getSession();
  	String strMakerName       = "";
	String strVerifierName    = "";
	NumSubTabVb vObjNumTab   = null;
	KPIProcessDefinitionVb kpiProcessDefinitionTmpVb = null;
	KPIProcessDefinitionVb kpiProcessDefinitionVb = null;
	ExceptionCode exceptionCode = null;
	ArrayList<NumSubTabVb> statusAC = null;
	ArrayList<NumSubTabVb> processStatusAC = null;
	ArrayList<NumSubTabVb> processMethodAC = null;
	ArrayList recordIAC = null;
	ArrayList<AlphaSubTabVb> assignmentTypeAC = null;
	ArrayList<KPIProcessRoutingVb> kpiRoutingAC = null;
	ArrayList<KPIProcessDefinitionDetailsVb> kpiProcessDetailsAC = null;
	ArrayList meConversionAC = null;
	ArrayList financialDataRequiredAC = null;
	ArrayList assessmentStatusAC = null;
	ArrayList appraiserReviewStatusAC = null;
	ArrayList recordTypeAC = null;
	ArrayList<AlphaSubTabVb> roleCodeAC = null;
	ArrayList selectedList = new ArrayList();
	String kpiSelected = "";
	String kpiDescSelected = "";
	String kpiDispTarget = "";
	String kpiWeightage = "";
	String kpiTarget = "";
	String kpiBudget = "";
	String kpiTypeCheck = "";
	int maximumKpis = 0;
	int maxSeqCount = 0;
	int queryPopupLength = -1;
	if(session.getAttribute("QueryPopupResult")!=null){
		String listResult =(String) session.getAttribute("QueryPopupResult");
		queryPopupLength = Integer.parseInt(listResult);
	}	
	if(httpses.getAttribute("pageLoadValues") != null){
		exceptionCode = (ExceptionCode)httpses.getAttribute("pageLoadValues");
		ArrayList list = (ArrayList)exceptionCode.getResponse();	
		if (list != null && list.size()>0){
			statusAC=  (ArrayList) list.get(0);
			recordIAC=  (ArrayList) list.get(1);
			assignmentTypeAC=  (ArrayList) list.get(2);
			processStatusAC=  (ArrayList) list.get(3);
			assessmentStatusAC=  (ArrayList) list.get(4);
			appraiserReviewStatusAC=  (ArrayList) list.get(5);
			roleCodeAC=  (ArrayList) list.get(6);
			maximumKpis = (Integer) list.get(7);
			kpiProcessDefinitionTmpVb = (KPIProcessDefinitionVb)list.get(8);
			kpiProcessDefinitionVb = kpiProcessDefinitionTmpVb;
			processMethodAC = (ArrayList)list.get(10);
		}
	}
	if("Clear".equalsIgnoreCase(actionType)){
		KPIProcessDefinitionDetailsVb kpiProcessDefinitionDetailsVb = new KPIProcessDefinitionDetailsVb();
		KPIProcessRoutingVb kpiProRoutingVb = new KPIProcessRoutingVb();
		kpiProcessDefinitionDetailsVb.setNewRecord(true);
		kpiProcessDetailsAC = new ArrayList();
		kpiRoutingAC = new ArrayList();
		kpiRoutingAC.add(kpiProRoutingVb);
		kpiProcessDetailsAC.add(kpiProcessDefinitionDetailsVb);
	}
	if(request.getAttribute("QueryResults") != null){
		List queryList = (ArrayList)request.getAttribute("QueryResults");
		actionType = (String)queryList.get(0);
		exceptionCode = (ExceptionCode)queryList.get(1);
		kpiProcessDefinitionVb = (KPIProcessDefinitionVb)exceptionCode.getOtherInfo();
		ArrayList tempArrayC  = (ArrayList)exceptionCode.getResponse();
		if(tempArrayC != null){
			kpiProcessDetailsAC = (ArrayList)tempArrayC.get(0);
			kpiRoutingAC = (ArrayList)tempArrayC.get(1);
		}
		if(exceptionCode.getErrorCode() == 1){
			strSeverity = "S";
		}else{
			strSeverity = "F";
			strResult = exceptionCode.getErrorMsg(); 
		}
		intRecCount = kpiProcessDetailsAC.size();
		intAppraiserRecCount = kpiRoutingAC.size();
	}
	if(request.getAttribute("ExceptionCode")!=null){
		exceptionCode = (ExceptionCode)request.getAttribute("ExceptionCode");
		strResult = exceptionCode.getErrorMsg();
		strResult = strResult.replace("'", "");
		strResult = strResult.replace('"', ' ');
		strResult = strResult.replaceAll("  ", "");
		strResult = strResult.trim();		
		if(exceptionCode.getErrorCode() == 0 || exceptionCode.getErrorCode() == 1){
			strSeverity = "S";
		}else{
			strSeverity = "F";
			if(strResult.indexOf("]; ORA-")>0)
				strResult = strResult.substring(0, strResult.indexOf("]; ORA-"));			
		}
		kpiProcessDefinitionVb = (KPIProcessDefinitionVb)exceptionCode.getOtherInfo();
		actionType = exceptionCode.getActionType();
		kpiProcessDetailsAC = (ArrayList)exceptionCode.getResponse();
		kpiRoutingAC = (ArrayList<KPIProcessRoutingVb>)kpiProcessDefinitionVb.getKpiProcessRoutings();
		intRecCount = kpiProcessDetailsAC.size();
	}
	if(request.getAttribute("reportingLine")!=null){
		List reportingList = (ArrayList)request.getAttribute("reportingLine");
		actionType = (String)reportingList.get(0);
		exceptionCode = (ExceptionCode)reportingList.get(2);
		kpiProcessDetailsAC = (ArrayList)reportingList.get(1);
		intRecCount = kpiProcessDetailsAC.size();
		kpiProcessDefinitionVb = (KPIProcessDefinitionVb)exceptionCode.getResponse();
		previousActionType = kpiProcessDefinitionVb.getPreviousActionType();
		selectedList = (ArrayList)reportingList.get(3);
		if(selectedList != null && selectedList.size() > 0){
			kpiSelected = (String)selectedList.get(0);
			kpiDescSelected = (String)selectedList.get(1);
			kpiDispTarget = (String)selectedList.get(2);
			kpiWeightage = (String)selectedList.get(3);
			kpiTarget = (String)selectedList.get(4);
			kpiBudget = (String)selectedList.get(5);
			kpiTypeCheck = (String)selectedList.get(6);
		}
		if(exceptionCode.getErrorCode() == 0){
			strSeverity = "S";
			kpiRoutingAC = (ArrayList)exceptionCode.getOtherInfo();
			intAppraiserRecCount = kpiRoutingAC.size(); 
		}else{
			strSeverity = "F";
			if(strResult.indexOf("]; ORA-")>0)
				strResult = strResult.substring(0, strResult.indexOf("]; ORA-"));		
		}
	}
	if(session.getAttribute("multiSelectedKpi") != null){
		List selectedKpiList = (ArrayList)session.getAttribute("multiSelectedKpi");
		kpiProcessDetailsAC = (ArrayList)selectedKpiList;
		actionType = "selectedKpi"; 
	}	 
		
		
	String strLastMove     = "";
	int intDisplaySize     = 20;
	int intPreviousCount   = 0;
	int intNextCount       = 0;
	long totalRows = kpiProcessDefinitionVb.getTotalRows();
	int index = (kpiProcessDefinitionVb.getCurrentPage()==0 ? 1: kpiProcessDefinitionVb.getCurrentPage());
	ResourceBundle rsb = CommonUtils.getResourceManger();
 	
 	String displayMessage = (((index-1) * pageSize) +1)+"    "+ CommonUtils.getErrorMsg("to ",rsb) +"    "+ kpiProcessDefinitionVb.getTotalRows() +"    "+ CommonUtils.getErrorMsg("of ",rsb) +"    "+ kpiProcessDefinitionVb.getTotalRows();
 	String displayMessageRouting = 1 +"    "+ CommonUtils.getErrorMsg("to ",rsb) +"    "+ kpiRoutingAC.size() +"    "+ CommonUtils.getErrorMsg("of ",rsb) +"    "+ kpiRoutingAC.size();
 	
 	
%>
<script type="text/javascript" src="js/jquery.dataTables.js"></script>
<script>
var dbStatus = '<%=kpiProcessDefinitionVb.getDbStatus()%>';
screenVerificationReqd = '<%=kpiProcessDefinitionVb.isVerificationRequired()%>';
actionType = '<%=actionType%>';
userStaffId = '<%=kpiProcessDefinitionTmpVb.getStaffId()%>'
currentStaffId = '<%=kpiProcessDefinitionVb.getStaffId()%>'
status = '<%=kpiProcessDefinitionVb.getProcessStatus()%>'
oldStatus = '<%=kpiProcessDefinitionVb.getKpiProcessDefStatus()%>' 
isKpiProcessScreen=true;
<%if(previousActionType.equalsIgnoreCase("Copy") && actionType.equalsIgnoreCase("reportingLine")){%>
	pInquiry = 'N';
<%}%>
dynamicRowsSize = '<%=intRecCount == 0 ? 1: intRecCount%>';
recordMaker = '<%=kpiProcessDefinitionVb.getMaker()%>';
var intInitIndex = <%if(kpiProcessDetailsAC.size()<=0){%>0<%}else{%><%=kpiProcessDetailsAC.size() > intDisplaySize ? intDisplaySize : kpiProcessDetailsAC.size()-1 %><%}%>;
window.history.forward(-1);
function disableKeyFields(disableValue){
	document.frmKpiProcess.txtCountry.disabled = disableValue;
	document.frmKpiProcess.txtLeBook.disabled = disableValue;
	document.frmKpiProcess.txtKpiProcessDefId.disabled = disableValue;
	document.frmKpiProcess.txtKpiVersionId.disabled = disableValue;
	document.frmKpiProcess.txtVisionOUC.disabled = disableValue;
	document.frmKpiProcess.txtVisionOUCDesc.disabled = disableValue;
	document.frmKpiProcess.txtStaffId.disabled = disableValue;
	document.frmKpiProcess.txtStaffIdName.disabled = disableValue;
	document.frmKpiProcess.lstProcessStatus.disabled = disableValue;
	if(disableValue == true){
		$("#imgCountry").removeAttr('onclick');
		$("#imgCountry").css('cursor','default');
		$("#imgLeBook").removeAttr('onclick');
		$("#imgLeBook").css('cursor','default');
		$("#imgVersionId").removeAttr('onclick');
		$("#imgVersionId").css('cursor','default');
		$("#imgtxtVisionOuc").removeAttr('onclick');
		$("#imgtxtVisionOuc").css('cursor','default');
		$("#imgtxtVisionOucDesc").removeAttr('onclick');
		$("#imgtxtVisionOucDesc").css('cursor','default');
		$("#imgStaffId").removeAttr('onclick');
		$("#imgStaffId").css('cursor','default');
		$("#imgStaffIdName").removeAttr('onclick');
		$("#imgStaffIdName").css('cursor','default');
	}
	if(disableValue == false){
		$("#imgCountry").css('cursor','pointer');
		$("#imgCountry").attr( "onclick", "fnCountryLeBook('txtCountry', 'txtLeBook', '', '<message:message code='countryLEBook' />')");
		$("#imgLeBook").css('cursor','pointer');
		$("#imgLeBook").attr( "onclick", "fnCountryLeBook('txtCountry', 'txtLeBook', '', '<message:message code='countryLEBook' />')");
		$("#imgVersionId").css('cursor','pointer');
		$("#imgVersionId").attr( "onclick", "fnVersionId(txtKpiVersionId, txtKpiVersionDescription, txtValidityStart, txtValidityEnd, txtCountry, txtLeBook,'KPI Version Id')");
		$("#imgtxtVisionOuc").css('cursor','pointer');
		$("#imgtxtVisionOuc").attr( "onclick", "fnVisionOuc('txtVisionOUC','txtVisionOUCDesc','txtCountry','txtLeBook', 'Vision OUC')");
		$("#imgtxtVisionOucDesc").css('cursor','pointer');
		$("#imgtxtVisionOucDesc").attr( "onclick", "fnVisionOuc('txtVisionOUC','txtVisionOUCDesc','txtCountry','txtLeBook', 'Vision OUC')");
		$("#imgStaffId").css('cursor','pointer');
		$("#imgStaffId").attr( "onclick", "fnStaffIdsLocal('txtStaffId','txtStaffIdName','','','Staff Id','txtVisionOUC','lstRoleCode');fnRevDrag();");
		$("#imgStaffIdName").css('cursor','pointer');
		$("#imgStaffIdName").attr( "onclick", "fnStaffIdsLocal('txtStaffId','txtStaffIdName','','','Staff Id','txtVisionOUC','lstRoleCode');fnRevDrag();");
		
	}
	$('#lstProcessStatus').trigger("liszt:updated");
	document.frmKpiProcess.lstAssignmentType.disabled = disableValue;
	$('#lstAssignmentType').trigger("liszt:updated");
	document.frmKpiProcess.lstProcessMethod.disabled = disableValue;
	$('#lstProcessMethod').trigger("liszt:updated");
	document.frmKpiProcess.lstRoleCode.disabled = disableValue;
	$('#lstRoleCode').trigger("liszt:updated");
	for(var k = 0;k < document.frmKpiProcess.htxtoffset.value; k++){
		if(document.getElementById("txtKpiId"+k)){
			document.getElementById("txtKpiId"+k).disabled = disableValue;
			if(disableValue){
				$("#imgKpiId"+k).removeAttr('onclick');
				$("#imgKpiId"+k).css('cursor','default');
				$("#imgKpiId"+k).css('display','none');
				
			}else{
				$("#imgKpiId"+k).attr('onclick','fnMultiSelectKpi(j)');
				$("#imgKpiId"+k).css('cursor','pointer');
				$("#imgKpiId"+k).css('display','inline-block');
			}
		}
		
	}
	for(var j=0;j < document.frmKpiProcess.txtOffsetAppraiser.value; j++){
		if(document.getElementById("txtAppraiserId"+j)){
			document.getElementById("txtAppraiserId"+j).disabled = disableValue;
			if(disableValue){
				$("#imgAppraiserId"+j).removeAttr('onclick');
				$("#imgAppraiserId"+j).css('cursor','default');
				$("#imgAppraiserId"+j).css('display','none');
				
			}else{
				$("#imgAppraiserId"+j).attr('onclick',"fnStaffIds('txtAppraiserId"+ j + "', 'txtAppraiserName"+ j + "','txtCountry','txtLeBook', '<message:message code='staffId'/>')");
				$("#imgAppraiserId"+j).css('cursor','pointer');
				$("#imgAppraiserId"+j).css('display','inline-block');
			}
		}
		
	} 
}
function fnCopy(){
	document.getElementById('idPreviousActionType').value = 'Copy';
	document.getElementById('txtActionType').value = 'Copy';
	setProcessProfile('Copy',pAdd,pModify,pDelete,pInquiry,pVerification,recordMaker,currentMaker,status);
	disableKeyFields(false);
	$('#addRowGridKpi').css('display','block');
	$('#addRowGrid').css('display','block');
	$('#divMakerVerifierInner').attr('hidden','hidden');
	if(document.getElementById("divMakerVerifier1")){
		document.getElementById("divMakerVerifier1").style.display='none';
	}
	$("#divMakerVerifier > table").css('display','none');
 	$("#divMakerVerifier > hr").css('display','none');

	for(idc = 0;idc < document.frmKpiProcess.txtOffsetAppraiser.value ;idc++){
		/* $('#txtAppraiserId'+idc).remove();
		$('#txtAppraiserName'+idc).remove();
		$('#txtAppraiserWeightage'+idc).remove();
		$('#txtAppraiserWeightage'+idc).remove(); */
		$('#lstAssesstmentStatus'+idc).val(-1);
		$('#lstRoutingStatus'+idc).val(-1);
		/* $('#lstRoutingStatus'+idc).chosen().trigger("liszt:activate");
		$('#chkAppraiser'+idc).remove();
		$('#txtAppraiserKpi'+idc).remove();
		$('#txtAllowSelfAppraisal'+idc).remove();
		$('#imgAppraiserId'+idc).remove();*/
		$('#txtKPIProcessRoutingDetails'+idc).val(''); 
	}
}
var ajx_req1;
function fnQuery(){
	<%if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length()>0){%>
		sessionStorage.removeItem("popup");
		disableKeyFields(false);
		enableFormItems(false);
		$("#txtCsrfPreventionSalt").prop("disabled",false);
		fnSubmitFormLocal("queryKpiProcess.html");
		/* document.frmKpiProcess.action="queryKpiProcess.html";
		document.frmKpiProcess.method="POST";
		document.frmKpiProcess.submit(); */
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
	queryString = $("#frmKpiProcess").serialize();
	document.getElementById('lightcontent').style.display='block';
	document.getElementById('fadecontent').style.display='block';
   if(ajx_req1){
	  	ajx_req1.abort();
  	}
    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'queryPopupKpiProcess.html?'+queryString,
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
	      },
	 	  success: function(output) {
		 	 if(output!="" && output!="0"){
		 		   sessionStorage.setItem("popup",output);
			 	   $('#lightcontent').html(output);
		      }else{
		 		    $('#lightcontent').html('<p style="padding:5px;color:red;">No Records Found.</p>');
		      }
 			}
	  });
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
function fnClear(){
$("#txtCsrfPreventionSalt").prop("disabled",false);
	$('#kpiArray').val("");
	fnSubmitFormLocal("clearKpiProcess.html");
	/* document.frmKpiProcess.action="clearKpiProcess.html";
	document.frmKpiProcess.method="POST";
	document.frmKpiProcess.submit();
	showProgressBar(); */
}
var array;
function fnValidate(operation){
	if(!stringHasValue(document.getElementById('txtCountry').value)){
		showAlert("<message:message code='country' javaScriptEscape='true' />", "<message:message code='alertCountry' javaScriptEscape='true' />", "error", 'txtCountry');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtLeBook').value)){
		showAlert("<message:message code='leBook' javaScriptEscape='true' />", "<message:message code='alertDescription' javaScriptEscape='true' />", 'error', 'txtLeBook');		
		return false;
	}
	if(!stringHasValue(document.getElementById('txtKpiProcessDefId').value)){
		showAlert("<message:message code='definitionId' javaScriptEscape='true' />", "<message:message code='alertPleaseEntervalueforDefinitionId' javaScriptEscape='true' />", 'error', 'txtKpiProcessDefId');		
		return false;
	}
	$('#txtKpiProcessDefId').val($('#txtKpiProcessDefId').val().toUpperCase());
	if(!stringHasValue(document.getElementById('txtKpiVersionId').value)){
		showAlert("<message:message code='versionId' javaScriptEscape='true' />", "<message:message code='alertVersionId' javaScriptEscape='true' />", 'error', 'txtKpiVersionId');		
		return false;
	}
	if(document.getElementById('lstAssignmentType').value == "OUC" && !stringHasValue(document.getElementById('txtVisionOUC').value)){
		showAlert("<message:message code='visionOUC' javaScriptEscape='true' />", "<message:message code='alertvisionOuc' javaScriptEscape='true' />", 'error', 'txtVisionOUC');		
		return false;
	}
	/* if(document.getElementById('lstProcessMethod').value == '-1'){
		showAlert("<message:message code='processMethod' javaScriptEscape='true' />", "<message:message code='alertPleaseselectvalueforProcessMethod' javaScriptEscape='true' />", 'error', 'lstProcessMethod');		
		return false;
	} */
	if(document.getElementById('lstAssignmentType').value == "RC" && document.getElementById('lstRoleCode').value=='-1'){
		showAlert("<message:message code='roleCode' javaScriptEscape='true' />", "<message:message code='alertRoleCode' javaScriptEscape='true' />", 'error', 'lstRoleCode');		
		return false;
	}
	if(document.getElementById('lstAssignmentType').value == "INDIVIDUAL" && !stringHasValue(document.getElementById('txtStaffId').value)){
		showAlert("<message:message code='staffId' javaScriptEscape='true' />", "<message:message code='alertStaffId' javaScriptEscape='true' />", 'error', 'txtStaffId');		
		return false;
	}
	if(operation == "Add"){
		if($('#currentStaff').val() == $('#txtStaffId').val()){
			showAlert("<message:message code='staffId' javaScriptEscape='true' />", "<message:message code='alertDifferentStaff' javaScriptEscape='true' />", 'error', 'txtStaffId');		
			return false;
		}
	}
	if(document.getElementById('lstProcessStatus').value == '-1'){
		document.getElementById('lstProcessStatus').value = 0;
	}
	if(document.getElementById('lstKpiProcessDefStatus').value == '-1'){
		document.getElementById('lstKpiProcessDefStatus').value = 0;
	}
	if(document.getElementById('txtAllowAppraiseReview').checked == true){
		document.getElementById('txtAllowAppraiseReview').value = 'Y';
	}else{
		document.getElementById('txtAllowAppraiseReview').value = 'N';
	}
	if(document.getElementById('lstAssignmentType').value == "OUC"){
		document.getElementById('txtOucLevelFlag').value == 'Y';
	}
	if(document.getElementById('lstAssignmentType').value == "RC"){
		document.getElementById('txtRoleCodeFlag').value == 'Y';
	}
	if(!stringHasValue(document.getElementById('txtAppraisalStart').value)){
		showAlert("<message:message code='appraisalStart' javaScriptEscape='true' />", "<message:message code='alertAppraisalStartDate' javaScriptEscape='true' />", 'error', 'txtAppraisalStart');		
		return false;
	}
	if(!stringHasValue(document.getElementById('txtAppraisalEnd').value)){
		showAlert("<message:message code='appraisalEnd' javaScriptEscape='true' />", "<message:message code='alertAppraisalEndDate' javaScriptEscape='true' />", 'error', 'txtAppraisalEnd');		
		return false;
	}
	if(stringHasValue(document.getElementById('txtAppraisalStart').value) > stringHasValue(document.getElementById('txtAppraisalEnd').value)){
		showAlert("<message:message code='appraisalStart' javaScriptEscape='true' />", "<message:message code='alertAppraisalStartEndDate' javaScriptEscape='true' />", 'error', 'txtAppraisalStart');		
		return false;
	}
	if(stringHasValue(document.getElementById('txtAppraisalStart').value) < stringHasValue(document.getElementById('txtValidityEnd').value)){
		showAlert("<message:message code='appraisalStart' javaScriptEscape='true' />", "<message:message code='alertAppraisalToDate' javaScriptEscape='true' />", 'error', 'txtAppraisalStart');		
		return false;
	}
	if(document.getElementById('lstKpiProcessDefStatus').value == '-1'){
		document.getElementById('lstKpiProcessDefStatus').value == '0';
	}
	array= new Array();
	array1= new Array();
	var flag = false;
	var flagAppraiser = false;
	var intCount = document.frmKpiProcess.htxtoffset.value;
	var appraiserCount =document.frmKpiProcess.txtOffsetAppraiser.value;
	for (intidx=0 ; intidx < intCount ; intidx++){
		/* if(document.getElementById("chk"+intidx).checked){ */
			flag = true;
			if(!fnDoValidate(intidx)){return false;};
		/* } */
		array.push(document.getElementById("txtKpiId" + intidx).value);
	}
	for(var i=0;i<array.length;i++){
		for(var j=i+1;j<array.length;j++){
			if(array[i]==array[j]){
				$.msgBox({
				    title:"<message:message code='kpiId' javaScriptEscape='true' />",
				    content:"<message:message code='alertKpiAlreadyPresent' javaScriptEscape='true' />",
				    type:"error"
				});		
				return false;
			}
		}
	}
	
	for (intAppraiseridx=0 ; intAppraiseridx < document.frmKpiProcess.txtOffsetAppraiser.value ; intAppraiseridx++){
		if($('#tabAppraiser > tbody > tr#'+intAppraiseridx+'')){
			if(document.getElementById("chkAppraiser0") && document.getElementById("chkAppraiser0").checked){
			flagAppraiser = true;
			
				if(!fnDoValidateRouting(intAppraiseridx)){return false;};
			}
		}
		if(document.getElementById("txtAppraiserId" + intAppraiseridx)){
			array1.push(document.getElementById("txtAppraiserId" + intAppraiseridx).value);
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
	if(!flag && operation == "Add"){
		showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertPleaseselectAtleastoneKPIDefinitionDetails' javaScriptEscape='true' />", 'error', '');
		tabs.setActiveTab(0);
		return false;
	}
	if(operation == 'Delete'){
		if(!flag && document.getElementById("txtoffset").value > 0){
			$.msgBox({
			    title:"<message:message code='confirm' javaScriptEscape='true' />",
			    content:"<message:message code='alertDoyouwantto' javaScriptEscape='true' /> "+"<message:message code='delete' javaScriptEscape='true' /> "+"<message:message code='alertConfirmKpiProcessDetails' javaScriptEscape='true' />"+"\n"+"<message:message code='alertClickYesProceed' javaScriptEscape='true' />",
			    type: "confirm",
			    buttons: [{ value: "<message:message code='yes' javaScriptEscape='true' />" }, { value: "<message:message code='no' javaScriptEscape='true' />" }],
			    success: function (result) {
			        if (result == "<message:message code='yes' javaScriptEscape='true' />") {
			        	/* document.frmKpiProcess.action="deleteKpiProcess.html"; */
			        	fnSubmitFormLocal("deleteKpiProcess.html");
			        }
			    }
			});
			return;
		}
	}
	return true;
}
function fnDoValidate(intidx){
	tabs.setActiveTab(0);
	if(!stringHasValue(document.getElementById('txtSequence'+ intidx).value)){
		showAlert("<message:message code='sequence' javaScriptEscape='true' />", "<message:message code='alertPleaseEnterValueForSequence' javaScriptEscape='true' />", 'error', 'txtSequence'+ intidx);		
		return false;
	}
    if (!stringHasValue(document.getElementById('txtKpiId'+ intidx).value)){
    	showAlert("<message:message code='kpiId' javaScriptEscape='true' />", "<message:message code='alertKpiId' javaScriptEscape='true' />", 'error', "txtKpiId"+ intidx);
		return false;
    }
    if($('#txtKpiType'+intidx).val() == 'QT' && (!stringHasValue($('txtBudgetQuery'+ intidx).val()) || $('#txtBudgetValue').val() == 'true' || $('#txtBudgetValue').val() == true) && document.getElementById('txtDisplayTarget'+ intidx).disabled == false){
	    if (!stringHasValue(document.getElementById('txtDisplayTarget'+ intidx).value)){
	    	showAlert("<message:message code='target' javaScriptEscape='true' />", "<message:message code='alertPleaseEnterValueforTarget' javaScriptEscape='true' />", 'error', "txtDisplayTarget"+ intidx);
			return false;
	    }
    }
    if (!stringHasValue(document.getElementById('txtWeightage'+ intidx).value)){
    	showAlert("<message:message code='weightage' javaScriptEscape='true' />", "<message:message code='alertPleaseEnterValueforWeightage' javaScriptEscape='true' />", 'error', "txtWeightage"+ intidx);
		return false;
    }
    if (document.getElementById('lstKpiProcessDetailsStatus'+ intidx).value == '-1'){
    	document.getElementById('lstKpiProcessDetailsStatus'+ intidx).value = 0;
    }
	return true;
} 
function fnDoValidateRouting(intAppraiseridx){
	if(!stringHasValue(document.getElementById('txtCountry').value)){
		showAlert("<message:message code='country' javaScriptEscape='true' />", "<message:message code='alertCountry' javaScriptEscape='true' />", "error", 'txtCountry');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtLeBook').value)){
		showAlert("<message:message code='leBook' javaScriptEscape='true' />", "<message:message code='alertDescription' javaScriptEscape='true' />", 'error', 'txtLeBook');		
		return false;
	}
	if(!stringHasValue(document.getElementById('txtKpiProcessDefId').value)){
		showAlert("<message:message code='definitionId' javaScriptEscape='true' />", "<message:message code='alertPleaseEntervalueforDefinitionId' javaScriptEscape='true' />", 'error', 'txtKpiProcessDefId');		
		return false;
	}
	$('#txtKpiProcessDefId').val($('#txtKpiProcessDefId').val().toUpperCase());
	if(!stringHasValue(document.getElementById('txtKpiVersionId').value)){
		showAlert("<message:message code='versionId' javaScriptEscape='true' />", "<message:message code='alertVersionId' javaScriptEscape='true' />", 'error', 'txtKpiVersionId');		
		return false;
	}
	if(document.getElementById('lstAssignmentType').value == "OUC" && !stringHasValue(document.getElementById('txtVisionOUC').value)){
		showAlert("<message:message code='visionOUC' javaScriptEscape='true' />", "<message:message code='alertvisionOuc' javaScriptEscape='true' />", 'error', 'txtVisionOUC');		
		return false;
	}
	if(document.getElementById('lstProcessMethod').value == '-1'){
		showAlert("<message:message code='processMethod' javaScriptEscape='true' />", "<message:message code='alertPleaseselectvalueforProcessMethod' javaScriptEscape='true' />", 'error', 'lstProcessMethod');		
		return false;
	}
	if(document.getElementById('lstAssignmentType').value == "RC" && document.getElementById('lstRoleCode').value=='-1'){
		showAlert("<message:message code='roleCode' javaScriptEscape='true' />", "<message:message code='alertRoleCode' javaScriptEscape='true' />", 'error', 'lstRoleCode');		
		return false;
	}
	if(document.getElementById('lstAssignmentType').value == "INDIVIDUAL" && !stringHasValue(document.getElementById('txtStaffId').value)){
		showAlert("<message:message code='staffId' javaScriptEscape='true' />", "<message:message code='alertStaffId' javaScriptEscape='true' />", 'error', 'txtStaffId');		
		return false;
	}
	/* if(operation == "Add"){
		if($('#currentStaff').val() == $('#txtStaffId').val()){
			showAlert("<message:message code='staffId' javaScriptEscape='true' />", "<message:message code='alertDifferentStaff' javaScriptEscape='true' />", 'error', 'txtStaffId');		
			return false;
		}
	} */
	if(document.getElementById('lstProcessStatus').value == '-1'){
		document.getElementById('lstProcessStatus').value = 0;
	}
	if(document.getElementById('lstKpiProcessDefStatus').value == '-1'){
		document.getElementById('lstKpiProcessDefStatus').value = 0;
	}
	if(document.getElementById('txtAllowAppraiseReview').checked == true){
		document.getElementById('txtAllowAppraiseReview').value = 'Y';
	}else{
		document.getElementById('txtAllowAppraiseReview').value = 'N';
	}
	if(document.getElementById('lstAssignmentType').value == "OUC"){
		document.getElementById('txtOucLevelFlag').value == 'Y';
	}
	if(document.getElementById('lstAssignmentType').value == "RC"){
		document.getElementById('txtRoleCodeFlag').value == 'Y';
	}
	if(!stringHasValue(document.getElementById('txtAppraisalStart').value)){
		showAlert("<message:message code='appraisalStart' javaScriptEscape='true' />", "<message:message code='alertAppraisalStartDate' javaScriptEscape='true' />", 'error', 'txtAppraisalStart');		
		return false;
	}
	if(!stringHasValue(document.getElementById('txtAppraisalEnd').value)){
		showAlert("<message:message code='appraisalEnd' javaScriptEscape='true' />", "<message:message code='alertAppraisalEndDate' javaScriptEscape='true' />", 'error', 'txtAppraisalEnd');		
		return false;
	}
	if(stringHasValue(document.getElementById('txtAppraisalStart').value) > stringHasValue(document.getElementById('txtAppraisalEnd').value)){
		showAlert("<message:message code='appraisalStart' javaScriptEscape='true' />", "<message:message code='alertAppraisalStartEndDate' javaScriptEscape='true' />", 'error', 'txtAppraisalStart');		
		return false;
	}
	if(stringHasValue(document.getElementById('txtAppraisalStart').value) < stringHasValue(document.getElementById('txtValidityEnd').value)){
		showAlert("<message:message code='appraisalStart' javaScriptEscape='true' />", "<message:message code='alertAppraisalToDate' javaScriptEscape='true' />", 'error', 'txtAppraisalStart');		
		return false;
	}
	if(document.getElementById('lstKpiProcessDefStatus').value == '-1'){
		document.getElementById('lstKpiProcessDefStatus').value == '0';
	}
	tabs.setActiveTab(1);
	if(document.getElementById('txtAppraiserId'+ intAppraiseridx)){
		if(!stringHasValue(document.getElementById('txtAppraiserId'+ intAppraiseridx).value)){
			showAlert("<message:message code='appraiserId' javaScriptEscape='true' />", "<message:message code='alertPleaseentervalueforAppraiserStaffId' javaScriptEscape='true' />", 'error', 'txtAppraiserId'+ intAppraiseridx);		
			return false;
		}
		if(document.getElementById('lstRoutingStatus'+ intAppraiseridx).value == '-1'){
			document.getElementById('lstRoutingStatus'+ intAppraiseridx).value = 0;
		}
		if(document.getElementById('lstAssesstmentStatus'+ intAppraiseridx).value == '-1'){
			document.getElementById('lstAssesstmentStatus'+ intAppraiseridx).value = 1;
		}
	}
	return true
}
function fnSubmitFormLocal(action){
	disableKeyFields(false);
	fnDisableTarget(false);
	var queryString='';
	queryString = $("#frmKpiProcess").serialize();
	if(ajx_req1){
		ajx_req1.abort();
	}
    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: action,
	 	 type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	 	 data:queryString,
	 	 beforeSend: function (){
		     showProgressBar();
	 	 },complete: function (){
	 		var intCount = document.frmKpiProcess.htxtoffset.value;
	 		document.getElementById("lstProcessMethod").disabled = false;
	 		for(idx = 0;idx < intCount;idx++){
	 			document.getElementById("txtDisplayTarget" + idx).disabled = false;
	 		}
	 		fnDisableTarget(true);
			fnDetailsCollection();
			
	 		if($('#gridtableID_wrapper').length>0){
 	 			if(table){
 	 				if(table.length>0){
 	 					table.fnAdjustColumnSizing(false);
 	 					var t = setTimeout(function () { table.fnAdjustColumnSizing(false);}, 100);
 	 				}
 	 			}
 	 			if(buildScheduleDetailsDataT){
 	 				if(buildScheduleDetailsDataT.length>0){
 	 					buildScheduleDetailsDataT.fnAdjustColumnSizing(false);
 	 					var t = setTimeout(function () { buildScheduleDetailsDataT.fnAdjustColumnSizing(false);}, 100);
 	 				}
 	 			}
 	 		}
	 		if(!Ext.getCmp('west-panel').collapsed){
	 			Ext.getCmp('west-panel').toggleCollapse();
	 		}
	 		fnAdjustColumns();
	 		fnChangeType();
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
	/* disableKeyFields(false);
	document.frmKpiProcess.method="POST";
	document.frmKpiProcess.submit();
	showProgressBar(); */
}
function fnAdd(){
	if(fnValidate('Add')){
		if(document.getElementById('lstKpiProcessDefStatus').value != 0){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertAdditionofonlyactiverecordisallowed' javaScriptEscape='true' />", 'error', 'lstKpiProcessDefStatus');			
			return false;
		}
		fnSubmitFormLocal("addKpiProcess.html");
	}
}
function fnModify(){
	if(fnValidate('Modify')){
		if(dbStatus == 9 && document.getElementById('lstKpiProcessDefStatus').value == 9){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertCannotmodifyadeletedrecord' javaScriptEscape='true' />", 'error', 'lstKpiProcessDefStatus');			
			return false;
		}
		if(document.getElementById('lstKpiProcessDefStatus').value == 9){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertDeleteStatuscannotbesetthroughModifyoption' javaScriptEscape='true' />", 'error', 'lstKpiProcessDefStatus');
			return false;
		}
		if ((!(dbStatus == 0)) && (!(document.getElementById('lstKpiProcessDefStatus').value == 0))){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertModifyallowedonlyforActiveRecord' javaScriptEscape='true' />", 'error', 'lstKpiProcessDefStatus');			
			return false;
		}
		if(document.getElementById('lstKpiProcessDefStatus').value != 0 && document.getElementById('lstProcessStatus').value == 0){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertAdditionofonlyactiverecordisallowed' javaScriptEscape='true' />", 'error', 'lstKpiProcessDefStatus');			
			return false;
		}
		fnSubmitFormLocal("modifyKpiProcess.html");
	}
}
function fnDelete(){
	if(fnValidate('Delete')){
		if (dbStatus == 9){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertRecordhasalreadybeendeleted' javaScriptEscape='true' />", 'error', 'lstKpiProcessDefStatus');			
			return false;
		}
		fnSubmitFormLocal("deleteKpiProcess.html");
	}
}
function fnReject(){
	if(fnValidate('Reject')){
		fnSubmitFormLocal("rejectKpiProcess.html");
	}
}
function fnConfirmRejAppr(operation){
	fnSubmitFormLocal("approveKpiProcess.html");
}
function fnApprove(){
	if(fnValidate('Approve')){
		fnSubmitFormLocal("approveKpiProcess.html");
	}
}
function fnChangedRecord(intRecordno) {
	document.getElementById("chkKpiMain"+intRecordno).checked = true;
}
function fnChangedRecord1(intRecordno1) {
	document.getElementById("chkAppraiser"+intRecordno1).checked = true;
}
function positionCheck(pos){
	if((pos == 0) || (pos == 1) || (pos == 2) || (pos == 3) || (pos == 4) || (pos == 5) || (pos == 6) || (pos == 7) || (pos == 8) || (pos == 9)){
		return false;
	}
	return true;	
}
function createControls(intVal, profileAdd){
     for(intIndex = 0; intIndex < intVal; intIndex++){
        
        if(intIndex==0 && $('txtActionType')!='Clear'){
        	
        	addControls(intIndex,false,profileAdd);
        	fnChangeType();
        	/* $('#tabKpi > tbody').append('<tr id="'+intIndex+'" class="'+cls+'"><td align="center">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center"></tr>'); */
        }else{
        	 var cls="row2";
             if(intIndex%2 ==0){
                 cls="row1";
             }
             $('#tabKpi > tbody').append('<tr id="'+intIndex+'" class="'+cls+'"><td align="center">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center"></tr>');
        }
    }
}
function createControls1(intVal,profileAdd){
    for(intIndex = 0; intIndex < intVal; intIndex++){
        
        if(intIndex==0){
        	/* addControls1(intIndex,false,profileAdd); */
        }else{
        	 var cls="row2";
             if(intIndex%2 ==0){
                 cls="row1";
             }
             
             $('#tabAppraiser > tbody').append('<tr id="'+intIndex+'" class="'+cls+'"><td align="center">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center"></tr>');
        }
    }
}
function addControls1(intIndex,enableA,enableAdd){
    var strInnerHtml = "";
	var tableObj = document.getElementById("tabAppraiser");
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
    td9.className  = 'kpiReviewCom';
    td10.className  = 'kpiReviewStatus';
    td11.className  = 'addKpi';
    
    if(intIndex % 2==0)
		e1.className  = 'row1';
    else
    	e1.className  = 'row2';
    td1.align='center';
    td2.align='left';
    td3.align='left';
    td4.align='center';
    td5.align='center';
    td6.align='left';
    td7.align='left';
    td8.align='left';
	td9.align='left';
	td10.align='left';
	td11.align='center';
	
	td1.innerHTML="<input class=checkbox type=checkbox name='chkAppraiser" + intIndex + "' id='chkAppraiser" + intIndex + "' >";
    
    strInnerHtml = "<input class='x-form-text x-form-field' type='text' name='txtAppraiserId"+ intIndex + "' id='txtAppraiserId"+ intIndex + "' onkeyup='return fnEnterAlphaNumber(event, this);' onkeypress='return fnEnterAlphaNumber(event, this);' onBlur='fnChangedRecord1("+ intIndex +");' value='' style='width:80%;text-transform:uppercase;' size=150>";
	strInnerHtml = strInnerHtml +"&nbsp;<img src='images/nav_screen_23.png' class='magimg' id='imgAppraiserId"+intIndex+"' onClick=\"fnStaffIds('txtAppraiserId"+ intIndex + "', 'txtAppraiserName"+ intIndex + "','txtCountry','txtLeBook', '<message:message code='staffId'/>')\" style='cursor:pointer;' >";
	td2.innerHTML= strInnerHtml;

    td3.innerHTML= "<input class='x-form-text x-form-field' onBlur='fnChangedRecord1("+ intIndex +");' readonly='readonly' type='text' name='txtAppraiserName"+ intIndex + "' id='txtAppraiserName"+ intIndex + "' value='' style='width:98%' size=150>";
    td4.innerHTML= "<input class=checkbox onBlur='fnChangedRecord1("+ intIndex +");' type=checkbox onClick='fnAppraiserKpi("+intIndex+");fnRevDragSelect();' name='txtAppraiserKpi" + intIndex + "' id='txtAppraiserKpi" + intIndex + "' >";

    td5.innerHTML="<input class=checkbox  onClick='checkBoxDisableNo(this);' onChange='checkBoxDisableNo(this)' type='checkbox' name='txtAllowSelfAppraisal" + intIndex + "' id='txtAllowSelfAppraisal" + intIndex + "' >";

    td6.innerHTML= "<input class='x-form-text x-form-field' type='text' name='txtAppraiserWeightage"+ intIndex + "' id='txtAppraiserWeightage"+ intIndex + "' value='' maxlength=7 onKeyPress='return blockNonNumbers(this, event, true, true);' onBlur='extractNumber(this,3,2,true);fnAddComma(this, 2);fnChangedRecord1("+ intIndex +");fnValidateAppraiserWeightage(this,"+ intIndex +");' onKeyUp='extractNumber(this,3,2,true);' style='width:95.5%;text-align:right' size=150>";
    
    strInnerHtml = "<select class='chosen-select' style='height :25px;width : 100%' disabled='disabled' name='lstAssesstmentStatus"+ intIndex + "' id='lstAssesstmentStatus"+ intIndex + "' size=1>";
    strInnerHtml = strInnerHtml + " <option  value='-1'><message:message code="select" /></option>";
    <% for (int intidx = 0; intidx < assessmentStatusAC.size(); intidx++){%>
    	<%NumSubTabVb numSubTabVb = (NumSubTabVb) assessmentStatusAC.get(intidx);%>
	    	strInnerHtml = strInnerHtml + "<option value = '<%=numSubTabVb.getNumSubTab()%>' ><%=numSubTabVb.getDescription()%></option>";
    <%}%>
    strInnerHtml = strInnerHtml + " </select>";
	td7.innerHTML= strInnerHtml;
    
    strInnerHtml = "<select class='chosen-select' style='height :25px;width : 100%' name='lstRoutingStatus"+ intIndex + "'  id='lstRoutingStatus"+ intIndex + "' onChange=\"fnChangedRecord1('"+ intIndex +"',this);\" size=1>";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code="select" /></option>";
    <% for (int intidx = 0; intidx < statusAC.size(); intidx++){%>
    	<%NumSubTabVb frNumTab = (NumSubTabVb) statusAC.get(intidx);%>
	    	strInnerHtml = strInnerHtml + "<option value = '<%=frNumTab.getNumSubTab()%>' ><%=frNumTab.getDescription()%></option>";
     <%}%>
    strInnerHtml = strInnerHtml + " </select>";
    strInnerHtml = strInnerHtml + '<input type="hidden" name="htxtnewflag_' + intIndex + '" id="htxtnewflag_' + intIndex + '" value="true">';
    strInnerHtml = strInnerHtml + " <input type='hidden' name='htxtdatabasestatus" + intIndex + "' id='htxtdatabasestatus" + intIndex + "' value='0' >";
    strInnerHtml = strInnerHtml + " <input type='hidden' name='htxtdatabaserecodindicator" + intIndex + "' id='htxtdatabaserecodindicator" + intIndex + "' value='-1' >";
	strInnerHtml = strInnerHtml + " <input type='hidden' name='htxtaddflag" + intIndex + "' id='htxtaddflag" + intIndex + "' value='-1' >";
	strInnerHtml = strInnerHtml + '<input type="hidden" name="txtRouteType' + intIndex + '" id="txtRouteType' + intIndex + '" value="true">';
	strInnerHtml = strInnerHtml + '<input type="hidden" name="txtRoutingSequence' + intIndex + '" id="txtRoutingSequence' + intIndex + '" value="">';
	strInnerHtml = strInnerHtml + '<input type="hidden" name="txtParentSequence' + intIndex + '" id="txtParentSequence' + intIndex + '" value="">';
	strInnerHtml = strInnerHtml + '<input type="hidden" name="txtCompletionDate' + intIndex + '" id="txtCompletionDate' + intIndex + '" value="true">';
	strInnerHtml = strInnerHtml + '<input type="hidden" name="txtKPIProcessRoutingDetails' + intIndex + '" id="txtKPIProcessRoutingDetails' + intIndex + '">';
	strInnerHtml = strInnerHtml + '<input type="hidden" name="txtAppraiserRouting' + intIndex + '" id="txtAppraiserRouting' + intIndex + '">';
	strInnerHtml = strInnerHtml + '<input type="hidden" name="lstRoutingDetailAC' + intIndex + '" id="lstRoutingDetailAC' + intIndex + '" value="true">';    
    td8.innerHTML= strInnerHtml;
    
    td9.innerHTML= "<input class='x-form-text x-form-field' readonly='readonly' type='text' name='txtAppraiseReviewComments"+ intIndex + "' id='txtAppraiseReviewComments"+ intIndex + "' ondblclick=\"fnDisplayPopUp('<message:message code="reviewComments"/>',$('#txtAppraiseReviewComments"+intIndex+"').val());\"  value='' style='width:93%' size=150>";
	
    strInnerHtml = "<select class='chosen-select' style='width : 100%' name='txtAppriseeReviewStatus"+ intIndex + "' id='txtAppriseeReviewStatus"+ intIndex + "' size=1>";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code="select" /></option>";
    <% for (int intidx = 0; intidx < appraiserReviewStatusAC.size(); intidx++){%>
    	<%NumSubTabVb numSubTabVb = (NumSubTabVb) appraiserReviewStatusAC.get(intidx);%>
	    	strInnerHtml = strInnerHtml + "<option value = '<%=numSubTabVb.getNumSubTab()%>' ><%=numSubTabVb.getDescription()%></option>";
    <%}%>
    strInnerHtml = strInnerHtml + " </select>";
	td10.innerHTML= strInnerHtml;
    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtrecordflag_" + intIndex + "' id = 'htxtrecordflag_" + intIndex + "'> ";
    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtstatus" + intIndex + "' id = 'htxtstatus" + intIndex + "' value=-1> ";
    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtMaker" + intIndex + "' id = 'htxtMaker" + intIndex + "'> ";
    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtVerifier" + intIndex + "' id = 'htxtVerifier" + intIndex + "'> ";    
    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtDateCreated" + intIndex + "' id = 'htxtDateCreated" + intIndex + "'> ";
    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtDateLastModified" + intIndex + "' id = 'htxtDateLastModified" + intIndex + "'> ";
    td11.innerHTML= strInnerHtml;
    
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
	/* e1.appendChild(td11); */
	
	if(intIndex==0){
		tableObj.getElementsByTagName('tbody')[0].appendChild(e1);
	}else{
		if($('#tabAppraiser > tbody > tr#'+intIndex+'').length > 0){
			$('#tabAppraiser > tbody > tr#'+intIndex+'').html(td1);
			$('#tabAppraiser > tbody > tr#'+intIndex+'').append(td2);
			$('#tabAppraiser > tbody > tr#'+intIndex+'').append(td3);
			$('#tabAppraiser > tbody > tr#'+intIndex+'').append(td4);
			$('#tabAppraiser > tbody > tr#'+intIndex+'').append(td5);
			$('#tabAppraiser > tbody > tr#'+intIndex+'').append(td6);
			$('#tabAppraiser > tbody > tr#'+intIndex+'').append(td7);
			$('#tabAppraiser > tbody > tr#'+intIndex+'').append(td8);
			$('#tabAppraiser > tbody > tr#'+intIndex+'').append(td9);
			$('#tabAppraiser > tbody > tr#'+intIndex+'').append(td10);
		}else{
			tableObj.getElementsByTagName('tbody')[0].appendChild(e1);
		}
	}
}
function fnKpiRemove(idVal){
	var list = $('#kpiArray').val();
	var desc = $('#kpiDescArray').val();
	var dispTarget = $('#kpiDisTargetArray').val();
	var weight = $('#kpiWeightageArray').val();
	var targetArry = $('#kpiTargetArray').val();
	var queryBudget = $('#kpiBudgetArray').val();
	var typeKpi = $('#kpiTypeArray').val();
	
	var removedVal = $('#txtPrevKpiTmp'+idVal).val();
	var currentVal = $('#txtKpiId'+idVal).val()
	if(currentVal != removedVal){
		var values = list.split(',');
		var descs = desc.split('|');
		var dispTargets = dispTarget.split(',');
		var weights = weight.split(',');
		var targetArrys = targetArry.split(',');
		var queryBudgets = queryBudget.split(',');
		var typeKpis = typeKpi.split(',');

		for(var i = 0 ; i < values.length ; i++) {
		    if(values[i] == removedVal) {
		      values.splice(i, 1);
		      descs.splice(i, 1);
		      $('#kpiArray').val(values.join(','));
		      $('#kpiDescArray').val(descs.join('|'));
		      $('#kpiDisTargetArray').val(values.join(','));
		      $('#kpiWeightageArray').val(values.join(','));
		      $('#kpiTargetArray').val(values.join(','));
		      $('#kpiBudgetArray').val(values.join(','));
		      $('#kpiTypeArray').val(values.join(','));
		    }
		}
	}
	if(!stringHasValue($('#txtKpiId'+idVal).val()))
		$('#txtKpiIdDesc'+idVal).val("");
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
		document.getElementById('txtoffset').value = intIndex + 1;
		var strInnerHtml = "";
		var tableObj = document.getElementById("tabKpi");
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
	    td8.className  = 'kpiReviewCom';
	    td9.className  = 'kpiReviewStatus';
	    td10.className  = 'addKpi';
	    td10.id  = 'addKpi'+intIndex+'';
	    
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
	    /* td10.align='center'; */
	    
	    td1.innerHTML="<input class=checkbox type=checkbox name='chkKpiMain" + intIndex + "' id='chkKpiMain" + intIndex + "' >";
	
	    td2.innerHTML = "<input class='x-form-text x-form-field' type='text' name='txtSequence"+ intIndex + "' id='txtSequence"+ intIndex + "' value='' style='width:92%; text-align:right' size=100 maxlength=10 onkeypress='return blockNonNumbers(this, event, false, false);' onBlur='blockNonNumbers(this, event, false, false);fnChangedRecord("+ intIndex +");'>"
			
		strInnerHtml = "<input class='x-form-text x-form-field' type='text' name='txtKpiId"+ intIndex + "' id='txtKpiId"+ intIndex + "' value='' style='width:74%;text-transform: uppercase;' size=150 maxlength=10 onkeyup='return fnEnterAlphaNumber(event, this);' onkeypress='return fnEnterAlphaNumber(event, this);' onBlur='fnKpiRemove("+ intIndex +");fnEnterAlphaNumber(event, this);fnChangedRecord("+ intIndex +");'>"
		strInnerHtml = strInnerHtml +"&nbsp;<img src='images/nav_screen_23.png' class='magimg' id='imgKpiId"+intIndex+"' onClick='fnMultiSelectKpi("+ intIndex + ");fnRevDrag();' style='cursor:pointer;' >";
		
		td3.innerHTML= strInnerHtml;
		
		td4.innerHTML = "<input class='x-form-text x-form-field' readonly='readonly' type='text' name='txtKpiIdDesc"+ intIndex + "' id='txtKpiIdDesc"+ intIndex + "' value='' style='width:98.4%; text-align:left' size=100 onBlur='fnChangedRecord("+ intIndex +");'>"
		
		td5.innerHTML= " <input class=' x-form-text x-form-field' type='text' name='txtDisplayTarget"+ intIndex + "' id='txtDisplayTarget"+ intIndex + "' value='' style='width:96.2%;text-align: right' maxlength=21 onKeyUp='addZeroDecimal(this);extractNumber(this,18,2,true);' onkeypress='return blockNonNumbers(this, event, true, false);' onBlur='extractNumber(this,18,2,true);fnAddComma(this, 2);fnChangedRecord("+ intIndex +");'>";
		
		td6.innerHTML = "<input class='x-form-text x-form-field' type='text' name='txtWeightage"+ intIndex + "' id='txtWeightage"+ intIndex + "' value='' style='width:94%;text-align: right' size=180 maxlength=6 onKeyPress='return blockNonNumbers(this, event, true, false);' onBlur='addZeroDecimal(this);extractNumber(this,3,2,true);fnAddComma(this, 2);fnChangedRecord("+ intIndex +");fnValidateWeightage(this,"+ intIndex +");' onKeyUp='extractNumber(this,3,2,true);'>"
		
		strInnerHtml = "<select class='chosen-select' style='width:100%' name='lstKpiProcessDetailsStatus"+ intIndex + "'  id='lstKpiProcessDetailsStatus"+ intIndex + "' onChange=\"fnChangedRecord('"+ intIndex +"',this);\" size=1>";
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
	    strInnerHtml = strInnerHtml + '<input type="hidden" name="txtTarget' + intIndex + '" id="txtTarget' + intIndex + '" value="">';
	    strInnerHtml = strInnerHtml + '<input type="hidden" name="txtBudgetQuery' + intIndex + '" id="txtBudgetQuery' + intIndex + '" value="true">';
	    strInnerHtml = strInnerHtml + '<input type="hidden" name="txtKpiType' + intIndex + '" id="txtKpiType' + intIndex + '" value="true">';
	    strInnerHtml = strInnerHtml + '<input type="hidden" name="txtBudgetValue' + intIndex + '" id="txtBudgetValue' + intIndex + '" value="true">';
	    td7.innerHTML= strInnerHtml;
	    
	    strInnerHtml = "<input class=' x-form-text x-form-field' type='text' readonly = 'readonly' name='txtReviewComments"+ intIndex + "' id='txtReviewComments"+ intIndex + "' value='' ondblclick=\"fnDisplayPopUp('<message:message code="reviewComments"/>',$('#txtReviewComments"+intIndex+"').val());\" onkeypress='fnChangedRecord("+ intIndex +");' >"
	    td8.innerHTML= strInnerHtml; 
	    
	    strInnerHtml = "<select class='chosen-select' style='width:100%' name='lstAppraiseeReviewStatus"+ intIndex + "' id='lstAppraiseeReviewStatus"+ intIndex + "' onChange=\"fnChangedRecord('"+ intIndex +"',this);\" size=1>";
	    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code="select" /></option>";
	    <% for (int intidx = 0; intidx < appraiserReviewStatusAC.size(); intidx++){%>
	    	<%NumSubTabVb frNumTab = (NumSubTabVb) appraiserReviewStatusAC.get(intidx);%>
		    	strInnerHtml = strInnerHtml + "<option value = '<%=frNumTab.getNumSubTab()%>' ><%=frNumTab.getDescription()%></option>";
	     <%}%>
	    strInnerHtml = strInnerHtml + " </select>";
	    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtrecordflag" + intIndex + "' id = 'htxtrecordflag" + intIndex + "'> ";
	    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtstatus" + intIndex + "' id = 'htxtstatus" + intIndex + "' value=-1> ";
	    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtMaker" + intIndex + "' id = 'htxtMaker" + intIndex + "'> ";
	    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtVerifier" + intIndex + "' id = 'htxtVerifier" + intIndex + "'> ";    
	    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtDateCreated" + intIndex + "' id = 'htxtDateCreated" + intIndex + "'> ";
	    strInnerHtml = strInnerHtml + " <input type = hidden name = 'txtPrevKpiTmp" + intIndex + "' id = 'txtPrevKpiTmp" + intIndex + "' value=''> ";
	    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtDateLastModified" + intIndex + "' id = 'htxtDateLastModified" + intIndex + "'> ";
		td9.innerHTML= strInnerHtml;
	/* 	   
	    if((enableAdd == true || enableAdd =="true") && addProfile){
	    	strInnerHtml= "<img id = 'imgAddCtrl" + intIndex + "' src='images/minus.gif' style='cursor:pointer;'>";
	    }else{strInnerHtml= "<img id = 'imgAddCtrl" + intIndex + "' src='images/minus.gif' style='cursor:pointer;'>";}
	    td10.innerHTML= strInnerHtml;
	     */
	    e1.appendChild(td1);
		e1.appendChild(td2);
		e1.appendChild(td3);
		e1.appendChild(td4);
		e1.appendChild(td5);
		e1.appendChild(td6);
		e1.appendChild(td7);
		e1.appendChild(td8);
		e1.appendChild(td9);
		/* e1.appendChild(td10); */
		if(intIndex==0){
		tableObj.getElementsByTagName('tbody')[0].appendChild(e1);
	}else{
		if($('#tabKpi > tbody > tr#'+intIndex+'').length > 0){
			$('#tabKpi > tbody > tr#'+intIndex+'').html(td1);
			$('#tabKpi > tbody > tr#'+intIndex+'').append(td2);
			$('#tabKpi > tbody > tr#'+intIndex+'').append(td3);
			$('#tabKpi > tbody > tr#'+intIndex+'').append(td4);
			$('#tabKpi > tbody > tr#'+intIndex+'').append(td5);
			$('#tabKpi > tbody > tr#'+intIndex+'').append(td6);
			$('#tabKpi > tbody > tr#'+intIndex+'').append(td7);
			$('#tabKpi > tbody > tr#'+intIndex+'').append(td8);
			$('#tabKpi > tbody > tr#'+intIndex+'').append(td9);
		}else{
			tableObj.getElementsByTagName('tbody')[0].appendChild(e1);
		}
	}
 }
function fnValidateWeightage(range,intidex){
	if(range.value > 100 || range.value >100.00 || range.value < 0){
			showAlert("<message:message code='weightage' javaScriptEscape='true' />", "<message:message code='alertWeightageRange' javaScriptEscape='true' />", "error", "txtWeightage"+ intidex);
			return false;
	}
}
function lightclosekpi(){
	document.getElementById('lightcontentreviewKpi').style.display='none';
	document.getElementById('fadecontentreviewKpi').style.display='none';
}
function fnValidateAppraiserWeightage(range,intidex){
	if(range.value > 100 || range.value >100.00 || range.value < 0){
			showAlert("<message:message code='weightage' javaScriptEscape='true' />", "<message:message code='alertWeightageRange' javaScriptEscape='true' />", "error", "txtAppraiserWeightage"+ intidex);
			return false;
	}
}
function fnValidateRatingTo(range,intidex){
	if(range.value > 100 || range.value >100.00 || range.value < 0){
			showAlert("<message:message code='ratingFrom' javaScriptEscape='true' />", "<message:message code='alertRatingRange' javaScriptEscape='true' />", "error", "txtRatingTo"+ intidex);
			return false;
	}
}

function fnChangeType(){
	if(document.getElementById('lstProcessStatus').value == '2'){
		 $("#kpiReviewCom").show();
		 $("#kpiReviewStatus").show();
		 $("#appReviewCom").show();
		 $("#appReviewStatus").show();
		 $(".kpiReviewCom").show();
		 $(".kpiReviewStatus").show();
	}
	if( (document.getElementById('lstProcessStatus').value != 2) || (document.getElementById('lstProcessStatus').value == '-1')) {
		$("#kpiReviewCom").hide();
		$("#kpiReviewStatus").hide();
		$("#appReviewCom").hide();
		$("#appReviewStatus").hide();
		$(".kpiReviewCom").hide();
		$(".kpiReviewStatus").hide();
	}
	if(document.getElementById('lstProcessStatus').value != 0 || document.getElementById('lstProcessStatus').value != 2 || document.getElementById('lstProcessStatus').value != -1){
		 $("#addKpiimg").hide();
		 $("#addAppimg").hide();
		 $(".addKpi").hide();
	}
	if(document.getElementById('lstProcessStatus').value == 0 || document.getElementById('lstProcessStatus').value == 2 || document.getElementById('lstProcessStatus').value == -1){
		 $("#addKpiimg").show();
		 $("#addAppimg").show();
		 $(".addKpi").show();
	}
}
function fnExtraRecAdder(Obj){
	elename = '';
	var intidx = 0
	var check = 0;
	var intCount = document.frmKpiProcess.htxtoffset.value;
	if($('#txtStaffId').val() != userStaffId){
		for (intidx=intCount-1 ; intidx < intCount ; intidx++){
			check = 0;
			if(!fnValidate(intidx)){return false;};
		}
		intidx = intidx + 1;
		addControls(intidx-1,false,true);
		document.frmKpiProcess.htxtoffset.value = intidx;
		fnChangeType();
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
	}else{
		showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertDifferentStaff' javaScriptEscape='true' />", 'error', '');
	}
}
function fnExtraRecAdder2(Obj){
	if($('#txtStaffId').val() != userStaffId){
		var intidx = 0
		var check = 0;
		var intCount = document.frmKpiProcess.txtOffsetAppraiser.value;
		for (intAppraiseridx=intCount-1 ; intAppraiseridx < intCount ; intAppraiseridx++){
			check = 0;
			if(!fnDoValidateRouting(intAppraiseridx)){return false;};
		}
		intAppraiseridx = intAppraiseridx + 1;
		addControls1(intAppraiseridx-1,false,true);
		document.frmKpiProcess.txtOffsetAppraiser.value = intAppraiseridx;
		fnChangeType();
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
	else{
		showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertDifferentStaff' javaScriptEscape='true' />", 'error', '');
	}
}
function fnCheckAllKpi(chkAllName){
	 var count=document.frmKpiProcess.htxtoffset.value;
	 if(document.getElementById('chkAll').checked == true){
		 for(var intLoop = 0; intLoop < count; intLoop++){
		    	document.getElementById('chkKpiMain'+intLoop).checked = true;
		 }
	 }else{
		 for(var intLoop = 0; intLoop < count; intLoop++){
		    	document.getElementById('chkKpiMain'+intLoop).checked = false;
		 }
	 }
	 
}
function fnCheckAllAppraiser(chkAllName){
	 var count=document.frmKpiProcess.txtOffsetAppraiser.value;
	 if(document.getElementById('chkAllApp').checked == true){
		 for(var intLoop = 0; intLoop < count; intLoop++){
		    document.getElementById('chkAppraiser'+intLoop).checked = true;
		 }
	 }else{
		 for(var intLoop = 0; intLoop < count; intLoop++){
			 document.getElementById('chkAppraiser'+intLoop).checked = false;
		 }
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
	document.frmKpiProcess.action="queryKpiProcess.html";
	document.frmKpiProcess.submit();
}
function checkBoxDisableNo(chkObj){
	   var name = chkObj.id;
	   document.getElementById(name).value="";
	   document.getElementById(name).value="Y";
}
function enableFormItems(booleanValue){
	var limit = document.frmKpiProcess.elements.length;
	for (i=0;i<limit;i++) {
		document.frmKpiProcess.elements[i].disabled = booleanValue;
	}
	var intCount = document.frmKpiProcess.htxtoffset.value;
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
function fnSubmitVT(){
	sessionStorage.removeItem("popup");
	var output=document.getElementById('lightcontent').innerHTML;
	sessionStorage.setItem("popup",output);
	fnSubmitFormLocal("queryKpiProcess.html");
	/* document.frmKpiProcess.action="queryKpiProcess.html";
	document.frmKpiProcess.method="POST";
	document.frmKpiProcess.submit();
	showProgressBar(); */
}
//To get Appraiser Staffs Based on the Reporting Line
function fnReportingLine(){
	fnSubmitFormLocal("reportingLineStaff.html");
	/* document.frmKpiProcess.action="reportingLineStaff.html";
	document.frmKpiProcess.method="POST";
	document.frmKpiProcess.submit(); */
}
function fnMultiSelectKpi(intIndex){
	for(var a=0;a < $('#kpiTab > tbody > tr').length;a++){
		if(stringHasValue($('#txtKpiId'+a).val())){
			var getQuestionGrid=new Array();
			getQuestionGrid.push($('#kpiArray').val());
			getQuestionGrid=getQuestionGrid.join(',').split(',');
		    var checkGrid = getQuestionGrid.indexOf($('#txtKpiId'+a).val());
			if(checkGrid == '-1'){
				if(!stringHasValue($('#kpiArray').val())){
					$('#kpiArray').val($('#txtKpiId'+a).val());
					$('#kpiDescArray').val($('#txtKpiIdDesc'+a).val());
					$('#kpiDisTargetArray').val($('#txtDisplayTarget'+a).val());
					$('#kpiWeightageArray').val($('#txtWeightage'+a).val());
					$('#kpiTargetArray').val($('#txtTarget'+a).val());
					$('#kpiBudgetArray').val($('#txtBudgetQuery'+a).val());
					$('#kpiTypeArray').val($('#txtKpiType'+a).val());
				}else{
					$('#kpiArray').val($('#kpiArray').val()+","+$('#txtKpiId'+a).val());
					$('#kpiDescArray').val($('#kpiDescArray').val()+"|"+$('#txtKpiIdDesc'+a).val());
					$('#kpiDisTargetArray').val($('#kpiDisTargetArray').val()+","+$('#txtDisplayTarget'+a).val());
					$('#kpiWeightageArray').val($('#kpiWeightageArray').val()+","+$('#txtWeightage'+a).val());
					$('#kpiTargetArray').val($('#kpiTargetArray').val()+","+$('#txtTarget'+a).val());
					$('#kpiBudgetArray').val($('#kpiBudgetArray').val()+","+$('#txtBudgetQuery'+a).val());
					$('#kpiTypeArray').val($('#kpiTypeArray').val()+","+$('#txtKpiType'+a).val());
				}
			}
		}
	}
	if($('#txtStaffId').val() != userStaffId){
		var country = '';
		var leBook = '';
		var kpiId = '';
		if(document.getElementById('txtCountry')){
			country=document.getElementById('txtCountry').value;
		}
		if(document.getElementById('txtLeBook')){
			leBook=document.getElementById('txtLeBook').value;
		}
		if(document.getElementById('txtKpiId'+intIndex).value){
			kpiId = document.getElementById('txtKpiId'+intIndex).value;
		}
		var queryString='';
		var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
		queryString=queryString+'&country='+country;
		queryString=queryString+'&leBook='+leBook;
		queryString=queryString+'&kpiId='+kpiId;
		queryString=queryString+'&csrfPreventionSalt='+saltToken;
		
		 fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'MultiSelectKpi.html?'+queryString,
		    type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
			 beforeSend: function (){
					document.getElementById('lightcontent').style.display='none';
		    		document.getElementById('fadecontent').style.display='none';
		    		
				 	document.getElementById('lightcontentselect').style.display='none';
		    		document.getElementById('fadecontentselect').style.display='none';
	           		 showProgressBar();
	         },complete: function (){
		          	hideProgressBar();
		          	$('.slidingDivSelect > .display3').dataTable( {
		 		 		"scrollY":"450px",
		 		 		"scrollCollapse": true,
		 		 		"paging": false,
		 		 		"searching": false,
		 		 		"info": false,
		 		 		"ordering": false,
		 		 		"destroy": false
		 		 	});
		          	document.getElementById('lightcontentselect').style.display='block';
		    		document.getElementById('fadecontentselect').style.display='block';
		    		$('body').append('<div id="commonOverlay"></div>');
		    		document.getElementById('txtKpiId').value=kpiId;
	        },
		     success: function(output) {
		     if(output!="" && output!="0"){
		    	  $('.slidingDivselect').html(output);
		    }
		    }
		 });
	}else{
		showAlert("<message:message code='alertDifferentStaff' javaScriptEscape='true' />", 'error', '');
	}
}
function fnRevDragSelect(){
	var w=$('#center').parent().width();
	var aw=(w-586)/2;
	$('.white_overlaycontentSelection').css('left',aw);
	$('.white_overlaycontentSelection').css('right',aw);
	$('.white_overlaycontentSelection').css('top','');
	$('.white_overlaycontentSelection').removeClass("top");
}
function fnAppraiserKpi(intIndex){
	if(stringHasValue($('#txtAppraiserId'+intIndex).val())){
		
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
  		var queryString='';
  		var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
		var index = intIndex;
		var rowCount = $('#txtoffset').val();
		var tmpActionType = document.getElementById('txtActionType').value;
		/* queryString = $("#frmKpiProcess").serialize(); */
		
		queryString=queryString+'&country='+document.getElementById('txtCountry').value;
		queryString=queryString+'&leBook='+document.getElementById('txtLeBook').value;
		queryString=queryString+'&kpiProcessDefId='+document.getElementById('txtKpiProcessDefId').value;
		queryString=queryString+'&kpiVersionId='+document.getElementById('txtKpiVersionId').value;
		queryString=queryString+'&staffId='+document.getElementById('txtStaffId').value;
		for(idx = 0;idx<rowCount;idx++){
			queryString=queryString+'&txtKpiId'+idx+'='+document.getElementById('txtKpiId'+idx+'').value;
			queryString=queryString+'&txtKpiIdDesc'+idx+'='+document.getElementById('txtKpiIdDesc'+idx+'').value;
		    /* queryString=queryString+'&txtAppraiserId'+idx+'='+document.getElementById('txtAppraiserId'+idx+'').value; */
		}
		queryString=queryString+'&rowCount='+rowCount;
		queryString=queryString+'&tmpActionType='+tmpActionType;
		queryString=queryString+'&index='+index;
		queryString=queryString+'&csrfPreventionSalt='+saltToken;
		showProgressBar();
	    $('.slidingDivSelection').css('width','580px');
		    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'AppraiserKpi.html?',
			data : queryString,
		    type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		    success: function(output) {
		     if(output!="" && output!="0"){
		    	 hideProgressBar();
		    	 document.getElementById('lightcontentSelection').style.display='block';
		    	 $('body').append('<div id="commonOverlay"></div>');
		    	  $('.slidingDivSelection').html(output);
		    	  fnCheckedAppraiserKpis();
		        }
		    }
		 });
	}
}
function fnStaffIdsLocal(txtStaffId, txtName, txtStfCountry, txtStfLeBook,title,txtVisionOUC,lstRoleCode){
	var intCount = document.frmKpiProcess.htxtoffset.value;
	for(idx = 0;idx < intCount;idx++){
			document.getElementById("txtDisplayTarget" + idx).disabled = false;
	}
	if(document.getElementById('lstProcessMethod').value == '-1'){
		/* document.getElementById('lstProcessMethod').value = '10'; */
		showAlert("<message:message code='processMethod' javaScriptEscape='true' />", "<message:message code='alertPleaseselectvalueforProcessMethod' javaScriptEscape='true' />", 'error', 'lstProcessMethod');		
		return false;
	}
	var staffId = document.getElementById(txtStaffId).value;
	var query = "SELECT STAFF_ID, STAFF_NAME , ST.VISION_OUC,(SELECT OUC_SHORT_DESC FROM OUC_CODES WHERE ST.VISION_OUC = VISION_OUC) OUC_SHORT_DESC, ST.ROLE_CODE FROM STAFF_ID ST WHERE STF_STATUS = 0 AND DATE_OF_EMPLOYMENT <= add_months(SYSDATE, NVL((SELECT VALUE FROM VISION_VARIABLES WHERE VARIABLE ='NEW_HIRES_INTERVAL_IN_MONTHS'),6)*-1)";
	var country = document.getElementById("txtCountry").value;
	var leBook = document.getElementById("txtLeBook").value;
	var visionOuc = document.getElementById("txtVisionOUC").value;
	if(leBook != null && stringHasValue(leBook)){
		query =  query+" AND LE_BOOK LIKE ___"+leBook+"--- ";
	}
	if(country != null && stringHasValue(country)){
		query =  query+" AND COUNTRY LIKE ___"+country+"--- ";
	}
	if(stringHasValue(staffId)){
		query =  query+" AND STAFF_ID LIKE ___"+staffId+"---! ";
	}
	if(stringHasValue(visionOuc)){
		query =  query+" AND VISION_OUC LIKE ___"+visionOuc+"---! ";
	}
	if(document.getElementById("lstRoleCode").value != '-1'){
		var roleCode = document.getElementById("lstRoleCode").value;
		query =  query+" AND ROLE_CODE = ___"+roleCode+"---";
	}
	query = query + " ORDER BY STAFF_ID";
	fnQueryString1('txtVisionOUC','txtVisionOUCDesc','txtStaffId','txtStaffIdName','lstRoleCode', "", "", "<message:message code='staffId'/>","<message:message code='name'/>", title, query, 6);	
}

function fnQueryString1(targetField1, targetField2, targetField3, targetFieldDesc,targetField4, header1, header2, header3, header4, title, query, numberOfCol){
	
	var queryString = '';
	var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
	queryString=queryString+'header1='+header1;
	queryString=queryString+'&header2='+header2;
	queryString=queryString+'&header3='+header3;
	queryString=queryString+'&header4='+header4;
	
	if(parseInt(numberOfCol)>0){
		queryString=queryString+'&numberOfCols='+numberOfCol;
	}

	queryString=queryString+'&targetField1='+targetField1;
	queryString=queryString+'&targetField2='+targetField2;
	queryString=queryString+'&targetField3='+targetField3;
	queryString=queryString+'&targetField4='+targetField4;
	queryString=queryString+'&targetFieldDesc='+targetFieldDesc;

	
	queryString=queryString+'&makerName='+title;
	if(width1 != '')
		queryString=queryString+'&coumnOneWidth='+width1;

	if(width2 != '')
		queryString=queryString+'&coumnTowWidth='+width2;

	if(width3 != '')
		queryString=queryString+'&coumnThreeWidth='+width3;	

	var width4 = '';
	if(width4 != '')
		queryString=queryString+'&coumnFourWidth='+width4;	
	
		queryString=queryString+'&query='+query;
		queryString=queryString+'&csrfPreventionSalt='+saltToken;
	if(document.getElementById('lightcontent')){
		document.getElementById('lightcontent').style.display='none';
    }
	if(ajx_req1){
		ajx_req1.abort();
	}
    	fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'MagWindowReportLine.html?'+queryString,
		type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	beforeSend: function (){
       		 showProgressBar();
     },complete: function (){
          	hideProgressBar();
        	document.getElementById('lightcontentreview').style.display='block';
	    	document.getElementById('fadecontentreview').style.display='block';
     },
		success: function(output) {
			if(output!="" && output!="0"){
		 		$('#lightcontentreview').html(output);
	    	}else{
		 		$('#lightcontentreview').html('<p style="padding:5px;color:red;">No Records Found.</p>');
	    	}
		}
	  });
}
function fnChangeProcessMethod(){
	if(stringHasValue($('#txtStaffId').val()) && ($('#txtActionType').val() == "Copy" || $('#txtActionType').val() == "reportingLine")){
		var intCount = document.frmKpiProcess.txtOffsetAppraiser.value;
		for (intidx=0 ; intidx < intCount ; intidx++){
			$('#txtAppraiserId'+intidx).val("");
			$('#txtAppraiserName'+intidx).val("");
			$('#txtAppraiserWeightage'+intidx).val("");
			$('#lstAssesstmentStatus'+intidx).val("-1");
		}	
		if($('#lstAssignmentType').val() != 'INDIVIDUAL'){
			$('#txtStaffId').val("");
			return;
		}
	fnStaffIdsLocal('txtStaffId','txtStaffIdName','','','<message:message code='staffId' />','txtVisionOUC','lstRoleCode');
	}
}
function fnClearStaffId(){
	if(!stringHasValue($('#txtStaffId').val())){
		$('#txtStaffIdName').val("");
		var intCount = document.frmKpiProcess.txtOffsetAppraiser.value;
		
		for (intidx=0 ; intidx < intCount ; intidx++){
			$('#txtAppraiserId'+intidx).val("");
			$('#txtAppraiserName'+intidx).val("");
			$('#txtAppraiserWeightage'+intidx).val("");
			$('#lstAssesstmentStatus'+intidx).val("-1");
		}
	}
}
function fnVersionId(txtKpiVersionId, txtKpiVersionDescription,txtValidityStart, txtValidityEnd,txtCountry, txtLeBook,title){
	
	var leBook = document.getElementById('txtLeBook').value;
	var country = document.getElementById('txtCountry').value;
	var oldVersionId = document.getElementById('txtKpiVersionId').value;

	var query = "SELECT KPI_VERSION_ID, DESCRIPTION, To_Char(START_DATE, 'DD-MM-YYYY') START_DATE, To_Char(END_DATE, 'DD-MM-YYYY') END_DATE, COUNTRY, LE_BOOK FROM KPI_VERSIONS WHERE KPI_VERSION_STATUS = 0";

	if(leBook != null && stringHasValue(leBook)){
		query =  query+"  AND LE_BOOK = ___"+leBook+"--- ";
	}
	if(country != null && stringHasValue(country)){
		query =  query+" AND COUNTRY = ___"+country+"--- ";
	}
	if(oldVersionId != null && stringHasValue(oldVersionId)){
		query =  query+" AND KPI_VERSION_ID LIKE ___"+oldVersionId+"---! ";
	}
 
	query = query + " ORDER BY KPI_VERSION_ID";
	fnQueryString2('txtValidityStart','txtValidityEnd','txtKpiVersionId','txtKpiVersionDescription', "<message:message code='country'/>", "<message:message code='leBook'/>", "<message:message code='kpiVersionId'/>","<message:message code='description'/>", title, query, 6);
}
function fnQueryString2(targetField1, targetField2, targetField3, targetFieldDesc, header1, header2, header3, header4, title, query, numberOfCol){
	
	var queryString = '';
	var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
	queryString=queryString+'header1='+header1;
	queryString=queryString+'&header2='+header2;
	queryString=queryString+'&header3='+header3;
	queryString=queryString+'&header4='+header4;
	if(parseInt(numberOfCol)>0){
		queryString=queryString+'&numberOfCols='+numberOfCol;
	}
	queryString=queryString+'&targetField1='+targetField1;
	queryString=queryString+'&targetField2='+targetField2;
	queryString=queryString+'&targetField3='+targetField3;
	queryString=queryString+'&targetFieldDesc='+targetFieldDesc;
	queryString=queryString+'&makerName='+title;
	if(width1 != '')
		queryString=queryString+'&coumnOneWidth='+width1;

	if(width2 != '')
		queryString=queryString+'&coumnTowWidth='+width2;

	if(width3 != '')
		queryString=queryString+'&coumnThreeWidth='+width3;	

	var width4 = '';
	if(width4 != '')
		queryString=queryString+'&coumnFourWidth='+width4;	
	
		queryString=queryString+'&query='+query;
		queryString=queryString+'&csrfPreventionSalt='+saltToken;

	var c=$('#lightcontent').attr('class');
    if(c=='white_overlaycontent'){
    	$(".slidingDiv").slideToggle();
        $(this).toggleClass("expanded");
       
        if(screen.height<=768){
        	$('.white_overlaycontent').toggleClass("expand1");
        }else{
        	$('.white_overlaycontent').toggleClass("expand");
        }
    }
	if(ajx_req1){
		ajx_req1.abort();
	}
    	fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'MagnifierWindow1.html?'+queryString,
		type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		beforeSend: function (){
 		    showProgressBar();
	 	},complete: function (){
          	hideProgressBar();
	    },
		success: function(output) {
			if(output!="" && output!="0"){
		 		$('#lightcontentreview').html(output);
	    	}else{
		 		$('#lightcontentreview').html('<p style="padding:5px;color:red;">No Records Found.</p>');
	    	}
		}
	  });
}
function fnClickAppraiserAssgn(){
	if (document.getElementById('lstAssignmentType').value != "INDIVIDUAL"){
		showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertOnlyIndividuakStaffLevel' javaScriptEscape='true' />", 'error', 'lstAssignmentType');
		tabs.setActiveTab(0);
		return;
	}
}
function lightclosereview(){
	document.getElementById('lightcontentreview').style.display='none';
	document.getElementById('fadecontentreview').style.display='none';
	document.getElementById('lightcontentselect').style.display='none';
	document.getElementById('fadecontentselect').style.display='none';
	$('body > #commonOverlay').remove();
}

function lightcloseSelection(){
	document.getElementById('lightcontentSelection').style.display='none';
	document.getElementById('fadecontentSelection').style.display='none';
	$('body > #commonOverlay').remove();
}

function fnClearVersionId(){
	if(!stringHasValue($('#txtKpiVersionId').val())){
		$('#txtKpiVersionDescription').val("");
		$('#txtValidityStart').val("");
		$('#txtValidityEnd').val("");
	}
}
function fnClearVisionOUC(){
	if(!stringHasValue($('#txtVisionOUC').val())){
		$('#txtVisionOUCDesc').val("");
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
            {contentEl:'kpiTab', title: '<message:message code="kpiAssignment"/>',id:'tab1'},
            {contentEl:'appraiserTab', title: '<message:message code="appraiserAssignment"/>',id:'tab2'}
        ],
        listeners: {
	                'tabchange': function(tabPanel, tab){
	                    if(tab.id=="tab2"){
	                    	fnClickAppraiserAssgn();
	                }
	            }
	            }
    });
	document.getElementById('tabs1').style.display='block';
	fnDisableTarget(true);
	/* fnAdjustColumns(); */
	fnChangeType();
	
	if($('#lstProcessStatus').val() != 0 && $('txtActionType').val() != 'Clear'){
		$('#addRowGridKpi').attr('hidden','hidden');
		$('#addRowGrid').attr('hidden','hidden');
	}
	if($('#lstProcessStatus').val() == -1){
		$('#addRowGridKpi').removeAttr('hidden');
		$('#addRowGrid').removeAttr('hidden');
	}
	if($('#txtActionType').val() != 'Clear' && $('#txtActionType').val() != 'QueryResults' && $('#txtActionType').val() != 'reportingLine' && $('#txtSeverity').val()!='F'){
		tabs.setActiveTab(0);
		tabs.getItem('tab1').disable();
		tabs.getItem('tab2').disable();
	}

});
function fnAdjustColumns(){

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
	if($('#kpiTab > #divMakerVerifier')){
		pagH=$('#kpiTab > #divMakerVerifier').height();
	}
	if($('#kpiTab > .display > thead > tr').length>0){
		disTabH=$('#kpiTab > .display > thead > tr').height();
	}
	var dataH=cenH - (tabH + pagH + mvH + disTabH - 20); 
	var maxH=(dataH/cenH)*100;
	var maxDataH=(maxH/100)*cenH;
	tabs.setActiveTab(0);
	
		buildScheduleDetailsDataT= $('#tabKpi').dataTable( {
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
					{width: "5%" },
					{width: "12%"},
					{width: "43%"},
					{width: "15%"},
					{width: "10%"},
					{width: "10%"},
					{width: "10%"},
					{width: "10%"}
	              ]
		});
		 if($('.dataTables_scrollBody').length>0){
		    	$('.dataTables_scrollBody').css('max-height',maxDataH + "px");
		 }
		 buildScheduleDetailsDataT.fnAdjustColumnSizing(false);
		 var t = setTimeout(function () { buildScheduleDetailsDataT.fnAdjustColumnSizing(false);}, 100);
	
		tabs.getItem('tab2').on('activate', function(){
			buildScheduleDetailsDataT= $('#tabAppraiser').dataTable( {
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
						{width: "12%"},
						{width: "25%"},
						{width: "5%" },
						{width: "5%" },
						{width: "10%"},
						{width: "10%"},
						{width: "10%"},
						{width: "8%" },
						{width: "8%" }
		              ]
			});
			 if($('.dataTables_scrollBody').length>0){
			    	$('.dataTables_scrollBody').css('max-height',maxDataH + "px");
			  }
			 buildScheduleDetailsDataT.fnAdjustColumnSizing(false);
			 var t = setTimeout(function () { buildScheduleDetailsDataT.fnAdjustColumnSizing(false);}, 100);
			});
}
function fnSelectedKpiDetails(){
 	var seqCount = 1;
	var maxKpiCount = $('#txtMaximumKpis').val();
	var arrayKpi = $('#htxtKpiChecked').val().split(",");
	var arrayKpiDesc = $('#htxtKpiDescChecked').val().split("|");
	var arrayKpiDisplayTarget = $('#checkedDisplayTarget').val().split(",");
	var arrayKpiWeightage = $('#checkedWeightage').val().split(",");
	var arrayKpiTarget = $('#checkedTarget').val().split(",");
	var arrayKpiBudgetQuery = $('#checkedBudgetQuery').val().split(",");
	var arrayKpiType = $('#checkedKpiType').val().split(",");

	var getExistsKPI=new Array();
	var getSelectedKPI = new Array();
	getExistsKPI.push($('#kpiArray').val());
	getExistsKPI=getExistsKPI.join(',').split(',');
	getSelectedKPI.push($('#htxtKpiChecked').val());
	getSelectedKPI = getSelectedKPI.join(',').split(',');
	for(var a = 0;a < getSelectedKPI.length;a++){
		var checkExistsKPI = getExistsKPI.indexOf(arrayKpi[a]);
		if(checkExistsKPI == '-1'){
			$('#kpiArray').val($('#htxtKpiChecked').val());
			$('#kpiDescArray').val($('#htxtKpiDescChecked').val());
			$('#kpiDisTargetArray').val($('#checkedDisplayTarget').val());
			$('#kpiWeightageArray').val($('#checkedWeightage').val());
			$('#kpiTargetArray').val($('#checkedTarget').val());
			$('#kpiBudgetArray').val($('#checkedBudgetQuery').val());
			$('#kpiTypeArray').val($('#checkedKpiType').val());
			
			
			var TotalKpiSelected = arrayKpi.length;
			var rep = [];
			var index1 = 1; 
			$('#tabKpi > tbody').html('');
		  		for(var index = 0; index < TotalKpiSelected; index++){
		  		 if(index < maxKpiCount){
		  		 	if(document.getElementById("txtKpiId" + index)){
			  		 	if(document.getElementById("txtKpiId" + index).value == ""){
							if(!document.getElementById("txtKpiId"+ index)){
						 		addControls(index,true,true);
						 	}
							fnChangeType();
							document.getElementById("txtKpiId" + index).value=arrayKpi[index];
							document.getElementById("txtPrevKpiTmp" + index).value=arrayKpi[index];
							document.getElementById("txtKpiIdDesc" + index).value=arrayKpiDesc[index];
							document.getElementById("txtDisplayTarget" + index).value=arrayKpiDisplayTarget[index];
							document.getElementById("txtWeightage" + index).value=arrayKpiWeightage[index];
							document.getElementById("txtBudgetQuery" + index).value=arrayKpiBudgetQuery[index];
							document.getElementById("txtKpiType" + index).value=arrayKpiType[index];
							document.getElementById("txtTarget" + index).value=arrayKpiTarget[index];
							document.getElementById("chkKpiMain" + index).checked=true;
							document.getElementById("lstAppraiseeReviewStatus" + index).value = 0;
							if(index == 0){
								document.getElementById("txtSequence" + index).value = seqCount;
							}else{
								index1 = index - 1;
								$('#txtSequence'+index).val(parseInt($('#txtSequence'+index1).val())+1);
								
							}
						}
					}
					else{		
				 			addControls(index,true,true);
							fnChangeType();
							document.getElementById("txtKpiId" + index).value=arrayKpi[index];
							document.getElementById("txtPrevKpiTmp" + index).value=arrayKpi[index];
							document.getElementById("txtKpiIdDesc" + index).value=arrayKpiDesc[index];
							document.getElementById("txtDisplayTarget" + index).value=arrayKpiDisplayTarget[index];
							document.getElementById("txtWeightage" + index).value=arrayKpiWeightage[index];
							document.getElementById("txtBudgetQuery" + index).value=arrayKpiBudgetQuery[index];
							document.getElementById("txtKpiType" + index).value=arrayKpiType[index];
							document.getElementById("txtTarget" + index).value=arrayKpiTarget[index];
							document.getElementById("chkKpiMain" + index).checked=true;
							document.getElementById("lstAppraiseeReviewStatus" + index).value = 0;
							if(index == 0){
								document.getElementById("txtSequence" + index).value = seqCount;
							}else{
								index1 = index-1;
								$('#txtSequence'+index).val(parseInt($('#txtSequence'+index1).val())+1);
							}
						}
						if(index == maxKpiCount - 1){
							$('#addRowGridKpi').attr('hidden','hidden');
							$('#addRowGridKpi').css('display','none');	
						}
						$('#txtoffset').val($('#txtSequence'+index).val());
					}
		  		}
		  		if(TotalKpiSelected < 15){
				  	for(i = parseInt(TotalKpiSelected)+1;i < 16 ;i++){
				  		var cls="row1";
			            if(i%2 ==0){
			                cls="row2";
			            }
			            var a = i - 1;
			            $('#tabKpi > tbody').append('<tr id="'+a+'" class="'+cls+'"><td align="center">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center"></tr>');
					}
		  		}
		  		fnDisableTarget(true);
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
	}
		
}
function changeAssignmentType(){
	if($('#lstAssignmentType').val() != 'INDIVIDUAL'){
		$('#txtStaffId').val("");
		$('#txtStaffIdName').val("");
		$('#txtStaffId').attr('readonly','readonly');
		$('#txtStaffIdName').attr('readonly','readonly');
		$('#imgStaffId').removeAttr('onClick');
		$('#imgStaffId').attr('cursor','default');
		$('#imgStaffIdName').removeAttr('onClick');
		$('#imgStaffIdName').attr('cursor','default');
	}else{
		$('#txtStaffId').removeAttr('readonly');
		$('#txtStaffIdName').removeAttr('readonly');
		$('#imgStaffId').attr("onClick","fnStaffIdsLocal('txtStaffId','txtStaffIdName','','','<message:message code='staffId' />','txtVisionOUC','lstRoleCode');fnRevDrag();");
		$('#imgStaffId').attr('cursor','pointer');
	}
}

function fnDisableTarget(booleanvalue){
	var recCount = $('#txtoffset').val();
	for(idx = 0;idx < recCount;idx++){
		if($('#txtKpiType'+idx).val() == "QL"){
			document.getElementById("txtDisplayTarget" + idx).disabled = booleanvalue;
		}
		if($('#txtKpiType'+idx).val() == "QT" && (stringHasValue($('#txtBudgetQuery'+idx).val()) || $('#txtBudgetValue'+idx).val() == 'true' || $('#txtBudgetValue'+idx).val() == true)){
			document.getElementById("txtDisplayTarget" + idx).disabled = booleanvalue;
		}
	} 
}
function fnDetailsCollection(){
	var recCountKpi = $('#txtoffset').val();
	for(var a=0;a < recCountKpi;a++){

		var KpiResSelected =  document.getElementById('txtKpiId'+a).value;
		var KpiResSelectedDesc =  document.getElementById('txtKpiIdDesc'+a).value;
		var KpiResDisplayTarget =  document.getElementById('txtDisplayTarget'+a).value;
		var KpiResWeightage =  document.getElementById('txtWeightage'+a).value;
		var KpiResTarget =  document.getElementById('txtTarget'+a).value;
		var KpiResBudgetQuery =  document.getElementById('txtBudgetQuery'+a).value;
		var KpiResSelType =  document.getElementById('txtKpiType'+a).value;
		if(KpiResSelected != "" || KpiResSelected != null){
			if(!stringHasValue(document.getElementById('kpiArray').value)){
				document.getElementById('kpiArray').value = KpiResSelected;
				document.getElementById('kpiDescArray').value = KpiResSelectedDesc; 
				document.getElementById('kpiDisTargetArray').value = KpiResDisplayTarget;
				document.getElementById('kpiWeightageArray').value = KpiResWeightage;
				document.getElementById('kpiTargetArray').value = KpiResTarget;       
				document.getElementById('kpiBudgetArray').value = KpiResBudgetQuery;  
				document.getElementById('kpiTypeArray').value = KpiResSelType;
			}else{
				$('#kpiArray').val($('#kpiArray').val()+','+KpiResSelected);
				$('#kpiDescArray').val($('#kpiDescArray').val()+'|'+KpiResSelectedDesc);
				$('#kpiDisTargetArray').val($('#kpiDisTargetArray').val()+','+KpiResDisplayTarget);
				$('#kpiWeightageArray').val($('#kpiWeightageArray').val()+','+KpiResWeightage);
				$('#kpiTargetArray').val($('#kpiTargetArray').val()+','+KpiResTarget);
				$('#kpiBudgetArray').val($('#kpiBudgetArray').val()+','+KpiResBudgetQuery);
				$('#kpiTypeArray').val($('#kpiTypeArray').val()+','+KpiResSelType);
			}
		}
	}
}
</script>
<form method="POST" name="frmKpiProcess" id="frmKpiProcess">
	<input type="hidden" name="internalStatus" id="txtMainPageInternalStatus" value="<%=kpiProcessDefinitionVb.getInternalStatus() %>"/>
	<input type="hidden" name="currentPage" id="txtMainPageCurrentPage" value="<%=kpiProcessDefinitionVb.getCurrentPage() %>"/>
	<input type="hidden" name="totalRows" id="txtMainPageTotalRows" value="<%=kpiProcessDefinitionVb.getTotalRows() %>"/>
	<input type="hidden" name="txtRecodCount" value="<%=intRecCount%>"/>
	<input type="hidden" name="isPagination" id="isPagination" value="false"/>
	<input type= "hidden" id="txtoffset" name="htxtoffset" value="<%=intRecCount == 0 ? 1: intRecCount%>">
	<input type = "hidden" name ="txtOffsetAppraiser" id="txtOffsetAppraiser" value="<%=kpiRoutingAC!=null?kpiRoutingAC.size():""%>">
	<input type="hidden" id="txtPendingRecordsCount" value="<%= kpiProcessDefinitionVb.getPendingRecordsCount()%>"/>
	<input type="hidden" id="lstRecordIndicator" value="<%= kpiProcessDefinitionVb.getRecordIndicator()%>"/>
	<input type="hidden" id="idPreviousActionType" name="previousActionType"/>
	<input type = "hidden" name ="roleCodeFlag" id="txtRoleCodeFlag" value="<%=kpiProcessDefinitionVb.getRoleCodeFlag()%>">
	<input type = "hidden" name ="oucLevelFlag" id="txtOucLevelFlag" value="<%=kpiProcessDefinitionVb.getOucLevelFlag()%>">
	<input type = "hidden" name ="maker" id="txtMaker" value="<%=kpiProcessDefinitionVb.getMaker()%>">
	<input type="hidden" id="txtActionType" value="<%=actionType%>"/>
	<input type="hidden" id="txtDetKpi" value="<%=detKpi%>"/>
	<input type="hidden" id="txtMaximumKpis" value="<%= maximumKpis%>"/>
	<input type="hidden" id="currentStaff" value="<%= kpiProcessDefinitionTmpVb.getStaffId()%>"/>
	
	<input type="hidden" name="kpiArray" id="kpiArray" value="<%=kpiSelected%>"/>
	<input type="hidden" name="kpiDescArray" id="kpiDescArray" value="<%=kpiDescSelected%>"/>
	<input type="hidden" name="kpiDisTargetArray" id="kpiDisTargetArray" value="<%=kpiDispTarget%>"/>
	<input type="hidden" name="kpiWeightageArray" id="kpiWeightageArray" value="<%=kpiWeightage%>"/>
	<input type="hidden" name="kpiTargetArray" id="kpiTargetArray" value="<%=kpiTarget%>"/>
	<input type="hidden" name="kpiBudgetArray" id="kpiBudgetArray" value="<%=kpiBudget%>"/>
	<input type="hidden" name="kpiTypeArray" id="kpiTypeArray" value="<%=kpiTypeCheck%>"/>
	<input type="hidden" id="txtSeverity" value="<%= strSeverity%>"/>
	<input type="hidden" id="txtProcessStatusOnLoad" value="<%= kpiProcessDefinitionVb.getProcessStatus()%>"/>
	<input type="hidden" id="selectedKpiDetailsCount"/>
	<input type="hidden" id="selectedKpis"/>
	<input type="hidden" name="csrfPreventionSalt" id="txtCsrfPreventionSalt" value="<c:out value='${csrfPreventionSalt}'/>"/>
	
	<%-- <input type="hidden" name="dateCreation" value="<%=kpiProcessDefinitionVb.getDateCreation()%>"/>
	<input type="hidden" name="dateLastModified" value="<%=kpiProcessDefinitionVb.getDateLastModified()%>"/>
	<input type="hidden" name="verifier" value="<%=kpiProcessDefinitionVb.getVerifier()%>"/> --%>
	
	<table width="100%" cellspacing="0" cellpadding="0" border="0" id="tableID">
	<tr>
		<td style="white-space:nowrap;"><message:message code="status" /></td>
		<td style="white-space:nowrap;">
				<select class="chosen-select" name="kpiProcessDefStatus" id="lstKpiProcessDefStatus" style="width:188px;">
				<option value="-1"><message:message code="select"/></option>
				<% for (NumSubTabVb numSubTabVb : statusAC){
				if (kpiProcessDefinitionVb.getKpiProcessDefStatus() == numSubTabVb.getNumSubTab()){%>
				<option Selected value = "<%=numSubTabVb.getNumSubTab()%>" >  <%=numSubTabVb.getDescription().trim()%></option>
				<%}else{%>
				<option value = "<%=numSubTabVb.getNumSubTab()%>" >  <%=numSubTabVb.getDescription().trim()%></option>
				<%}}%>
				</select>
		</td>
		<td style="white-space:nowrap;"><message:message code="processStatus" /></td>
		<td style="white-space:nowrap;">
				<select class="chosen-select" name="processStatus" id="lstProcessStatus" style="width:267px;">
				<option value="-1"><message:message code="select"/></option>
				<% for (NumSubTabVb numSubTabVb : processStatusAC){
				if (kpiProcessDefinitionVb.getProcessStatus() == numSubTabVb.getNumSubTab()){%>
				<option Selected value = "<%=numSubTabVb.getNumSubTab()%>" >  <%=numSubTabVb.getDescription().trim()%></option>
				<%}else{%>
				<option value = "<%=numSubTabVb.getNumSubTab()%>" >  <%=numSubTabVb.getDescription().trim()%></option>
				<%}}%>
				</select>
		</td>
	</tr>
	<tr>
		<td id="tdID" style="white-space:nowrap;"><message:message code="country" />&nbsp;<span style="color:red;">*</span></td>
		 <td id="tdID" style="white-space:nowrap;">
			<input type="text" style="width: 180px;text-transform: uppercase" autocomplete="off" size="25" 
			onblur="fnEnterOnlyAlpha(event, this);" onkeyup="return fnEnterOnlyAlpha(event,this);" onkeypress="return fnEnterOnlyAlpha(event,this);"
			maxlength="2" value="<%=kpiProcessDefinitionVb.getCountry()%>" id="txtCountry" name="country" class=" x-form-text x-form-field">
			<img src="resources/themes/images/nav_screen_23.png" id="imgCountry" class="magimg" onclick="fnCountryLeBook('txtCountry', 'txtLeBook', '', '<message:message code='countryLEBook' />')" />

		</td>
		<td id="tdID" style="white-space:nowrap;"><message:message code="leBook" />&nbsp;<span style="color:red;">*</span></td>
		 <td id="tdID" style="white-space:nowrap;">
			<input type="text" style="width: 260px;text-transform: uppercase" autocomplete="off" size="25" 
			onkeypress="return blockNonNumbers(this, event, false, false);" onKeyUp="blockNonNumbers(this, event, false, false);"
			maxlength="2" value="<%=kpiProcessDefinitionVb.getLeBook()%>" id="txtLeBook" name="leBook" class=" x-form-text x-form-field">
			<img src="resources/themes/images/nav_screen_23.png" id="imgLeBook" class="magimg" onclick="fnCountryLeBook('txtCountry', 'txtLeBook', '', '<message:message code='countryLEBook' />')" />
		</td>
		<td id="tdID" style="white-space:nowrap;"><message:message code="definitionId" />&nbsp;<span style="color:red;">*</span></td>
			<td id="tdID" style="white-space:nowrap;">
				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="kpiProcessDefId" style="width: 180px;text-align: left;text-transform: uppercase;"
				id="txtKpiProcessDefId" maxlength="10" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);"  onBlur="fnEnterAlphaNumber(event, this);" 
				value="<%=kpiProcessDefinitionVb.getKpiProcessDefId()!=null?kpiProcessDefinitionVb.getKpiProcessDefId():""%>">
		</td>
	</tr>
	<tr>
		<td id="tdID" style="white-space:nowrap;"><message:message code="versionId" />&nbsp;<span style="color:red;">*</span></td>
		 <td id="tdID" style="white-space:nowrap;">
			<input type="text" style="width: 180px;text-transform: uppercase" autocomplete="off" size="25" 
			onkeypress="return blockNonNumbers(this, event, false, false);" onblur="blockNonNumbers(this, event, false, false);fnClearVersionId();"
			maxlength="10" value="<%=kpiProcessDefinitionVb.getKpiVersionId()!=null?kpiProcessDefinitionVb.getKpiVersionId():""%>" id="txtKpiVersionId" name="kpiVersionId" class=" x-form-text x-form-field">
			<img src="resources/themes/images/nav_screen_23.png" id="imgVersionId" class="magimg" onclick="fnVersionId(txtKpiVersionId, txtKpiVersionDescription, txtValidityStart, txtValidityEnd, txtCountry, txtLeBook,'KPI Version Id')" />

		</td>
		<td id="tdID" style="white-space:nowrap;"><message:message code="description" /></td>             
		 <td id="tdID" style="white-space:nowrap;">
			<input type="text" style="width: 260px;" autocomplete="off" size="25" 
			maxlength="45" value="<%=kpiProcessDefinitionVb.getKpiVersionDescription()%>" readonly="readonly" id="txtKpiVersionDescription" name="kpiVersionDescription" class=" x-form-text x-form-field">
		</td>
		<td id="tdID" nowrap><message:message code="assignmentType" /></td>
		<td id="tdID" style="white-space:nowrap;">
				<select onChange="changeAssignmentType()" class="chosen-select" name="assignmentType" id="lstAssignmentType" style="width:188px;">
				<% for (AlphaSubTabVb alphaSubTabVb : assignmentTypeAC){
				if (kpiProcessDefinitionVb.getAssignmentType() == alphaSubTabVb.getAlphaSubTab()){%>
				<option Selected value = "<%=alphaSubTabVb.getAlphaSubTab()%>" >  <%=alphaSubTabVb.getDescription().trim()%></option>
				<%}else{%>
				<option value = "<%=alphaSubTabVb.getAlphaSubTab()%>" >  <%=alphaSubTabVb.getDescription().trim()%></option>
				<%}}%>
				</select>
		</td>
	</tr>
	<tr>	
		<td id="tdID" style="white-space:nowrap;"><message:message code="visionOUC" /></td>
		<td id="tdID" style="white-space:nowrap;">
			<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="VisionOuc" style="width: 180px;text-transform: uppercase" 
			maxlength="20" id="txtVisionOUC" value="<%=kpiProcessDefinitionVb.getVisionOuc()!=null?kpiProcessDefinitionVb.getVisionOuc():""%>" 
			onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);"  onBlur="fnEnterAlphaNumber(event, this);fnClearVisionOUC()">
			<img src="images/nav_screen_23.png" id="imgtxtVisionOuc" class="magimg" onclick="fnVisionOuc('txtVisionOUC','txtVisionOUCDesc','txtCountry','txtLeBook', '<message:message code='visionOUC'/>')"/>
		</td>
		<td id="tdID" style="white-space:nowrap;"><message:message code="description" /></td>
		 <td id="tdID" style="white-space:nowrap;">
			<input type="text" style="width: 260px;" autocomplete="off" size="25"  
			maxlength="45"  value="<%=kpiProcessDefinitionVb.getVisionOucDesc()!=null?kpiProcessDefinitionVb.getVisionOucDesc():""%>" id="txtVisionOUCDesc" name="visionOucDesc" class=" x-form-text x-form-field">
			<img src="images/nav_screen_23.png" id="imgtxtVisionOucDesc" class="magimg" onclick="fnVisionOuc('txtVisionOUC','txtVisionOUCDesc','txtCountry','txtLeBook', '<message:message code='visionOUC'/>')"/>
		</td>
		<td id="tdID" nowrap><message:message code="processMethod" /></td>
		<td id="tdID" style="white-space:nowrap;">
				<select class="chosen-select" onchange="fnChangeProcessMethod()" name="processMethod" id="lstProcessMethod" style="width:188px;">
				<option  value="-1"><message:message code="select"/></option>
				<%
				for (NumSubTabVb numSubTabVb : processMethodAC){
				if (kpiProcessDefinitionVb.getProcessMethod() == numSubTabVb.getNumSubTab()){%>
				<option Selected value = "<%=numSubTabVb.getNumSubTab()%>" >  <%=numSubTabVb.getDescription().trim()%></option>
				<%}else{%>
				<option value = "<%=numSubTabVb.getNumSubTab()%>" >  <%=numSubTabVb.getDescription().trim()%></option>
				<%}}%>
				</select>
		</td>
	</tr>
	<tr>		
		<td  id="tdID"><message:message code="staffId" /></td>
		<td id="tdID" style="white-space:nowrap;">
			<input class=" x-form-text x-form-field" value="<%=kpiProcessDefinitionVb.getStaffId()!=null && actionType!="Clear" && actionType!="selectedKpi"?kpiProcessDefinitionVb.getStaffId():""%>" type="text" 
			id="txtStaffId" onchange="fnChangeProcessMethod()" maxlength="15" onblur="fnEnterAlphaNumber(event, this);fnClearStaffId();" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);"  
			autocomplete="off" name="staffId" style="width: 180px;text-transform: uppercase;">
			<img src="images/nav_screen_23.png" style="cursor: pointer;" id="imgStaffId" class="magimg" onclick="fnStaffIdsLocal('txtStaffId','txtStaffIdName','','','<message:message code='staffId' />','txtVisionOUC','lstRoleCode');fnRevDrag();"/>
		</td>
		<td id="tdID" style="white-space:nowrap;"><message:message code="staffName" /></td>
		<td id="tdID" style="white-space:nowrap;"> 
			<input class=" x-form-text x-form-field" type="text" value="<%=kpiProcessDefinitionVb.getStaffIdName()!=null?kpiProcessDefinitionVb.getStaffIdName():""%>" 
			autocomplete="off" name="staffIdName" id="txtStaffIdName" style="width: 260px;">
			<img src="images/nav_screen_23.png" style="cursor: pointer;" id="imgStaffIdName" class="magimg" onclick="fnStaffIdsLocal('txtStaffId','txtStaffIdName','','','<message:message code='staffId' />','txtVisionOUC','lstRoleCode')"/>
		</td>
		<td id="tdID" nowrap><message:message code="roleCode" /></td>
		<td id="tdID" style="white-space:nowrap;">
				<select class="chosen-select" name="roleCode" id="lstRoleCode" style="width:188px;">
				<option value="-1"><message:message code="select"/></option>
				<% for (AlphaSubTabVb alphaSubTabVb : roleCodeAC){
				/* if(kpiProcessDefinitionVb.getRoleCode() !=null){ */	
				if (kpiProcessDefinitionVb.getRoleCode().equalsIgnoreCase(alphaSubTabVb.getAlphaSubTab())){%>
				<option Selected value = "<%=alphaSubTabVb.getAlphaSubTab()%>" >  <%=alphaSubTabVb.getDescription().trim()%></option>
				<%}/* } */else{%>
				<option value = "<%=alphaSubTabVb.getAlphaSubTab()%>" >  <%=alphaSubTabVb.getDescription().trim()%></option>
				<%}}%>
				</select>
		</td>
	</tr>
	<tr>
		<td id="tdID" style="white-space:nowrap;"><message:message code="assesmentPeriodFrom" /></td>             
		 <td id="tdID" style="white-space:nowrap;">
			<input type="text" style="width: 180px;" autocomplete="off" size="25" 
			maxlength="45" value="<%=kpiProcessDefinitionVb.getValidityStart()!=null?kpiProcessDefinitionVb.getValidityStart():""%>" readonly="readonly" id="txtValidityStart" name="validityStart" class=" x-form-text x-form-field">
		</td>
		<td id="tdID" style="white-space:nowrap;"><message:message code="To" /></td>
		 <td id="tdID" style="white-space:nowrap;">
			<input type="text" style="width: 260px;text-transform: uppercase;" autocomplete="off" size="25" 
			maxlength="45" value="<%=kpiProcessDefinitionVb.getValidityEnd()!=null?kpiProcessDefinitionVb.getValidityEnd():""%>" readonly="readonly" id="txtValidityEnd" name="validityEnd" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>	
		<td id="tdID" style="white-space:nowrap;"><message:message code="appraisalStart" /></td>
		  <td id="tdID" style="white-space:nowrap;">
			<input class=" x-form-text x-form-field" type="text"  autocomplete="off" style="width: 180px;background-color: white;" value="<%=kpiProcessDefinitionVb.getAppraisalStart()%>"
			 name="appraisalStart" readonly="readonly" id="txtAppraisalStart" maxlength=10>
		</td>
		<td id="tdID" style="white-space:nowrap;"><message:message code="appraisalEnd" /></td>
		  <td id="tdID" style="white-space:nowrap;">
			<input class=" x-form-text x-form-field" type="text"  autocomplete="off" style="width: 260px;background-color: white;" value="<%=kpiProcessDefinitionVb.getAppraisalEnd()%>"
			 name="appraisalEnd" readonly="readonly" id="txtAppraisalEnd" maxlength=10>
		</td>
		<td id="tdID" nowrap><message:message code="allowAppraiseeReview"/></td>
			<td id="tdID" style="white-space:nowrap;">
			<input type="checkbox" onClick="checkBoxDisableNo(this);" onChange="checkBoxDisableNo(this)" name="allowAppraiseReview" id="txtAllowAppraiseReview" 
			<%if("y".equalsIgnoreCase(kpiProcessDefinitionVb.getAllowAppraiseReview())){ %>checked="checked" value="Y"<%}%>>
		</td>
		<%-- <td id="tdID" nowrap><message:message code="allowSelfAppraisal"/></td>
			<td id="tdID" style="white-space:nowrap;">
			<input type="checkbox" onClick="checkBoxDisableNo(this);" onChange="checkBoxDisableNo(this)" name="allowSelfAppraisal" id="txtAllowSelfAppraisal" 
			<%if("y".equalsIgnoreCase(kpiProcessDefinitionVb.getAllowSelfAppraisal())){ %>checked="checked" value="Y"<%}%>>
		</td> --%>
	</tr>
	</table>
	<br>
	<div id="tabs1" style="display:none;">
	<div id="kpiTab" class="x-hide-display" style="width: 100%">
	   <table id="tabKpi" class="display" style="width: 100% !important;overflow: auto;">
            <thead>
                <tr>
				<th style="width: 3%" class="ui-state-default" nowrap><input class=checkbox type="checkbox" name="chkAll" id="chkAll" onClick="fnCheckAllKpi('chkAll')"/></th>
				<th style="width: 5%" class="ui-state-default" nowrap><message:message code="seq"/></th>
		        <th style="width: 12%" class="ui-state-default" nowrap><message:message code="kpiId" />&nbsp;<span style="color:red;">*</span></th>
		        <th style="width: 43%" class="ui-state-default" nowrap><message:message code="kpiDescription" /></th>
		        <th style="width: 15%" class="ui-state-default" nowrap><message:message code="Target/Range" /></th>
		        <th style="width: 10%" class="ui-state-default" nowrap><message:message code="weightage" /></th>
		        <th style="width: 10%" class="ui-state-default" nowrap><message:message code="status" /></th>
		        <th style="width: 10%" id="kpiReviewCom" class="ui-state-default" nowrap><message:message code="reviewComments" /></th>
			    <th style="width: 10%" id="kpiReviewStatus" class="ui-state-default" nowrap><message:message code="reviewStatus" /></th>
		        <!-- <th style="width: 3%" id="addKpiimg" class="ui-state-default" nowrap></th> -->
                </tr>
            </thead>
			<tbody>
			</tbody>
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
<%if (!actionType.equalsIgnoreCase("Clear") &&  kpiProcessDetailsAC.size() > 0 ){%>
	document.frmKpiProcess.htxtoffset.value = <%=kpiProcessDetailsAC.size()%>
	<%int intidx = 0;
	for(KPIProcessDefinitionDetailsVb kpiProcessDefinitionDetailsVb:  kpiProcessDetailsAC){
		if(intidx >0){ %> 
		<%}%>
		
		<%if(kpiProcessDefinitionDetailsVb.getRecordIndicator() == 1){
			if("S".equalsIgnoreCase(strSeverity) && !"QueryResults".equalsIgnoreCase(actionType)){%>
				addControls(<%=intidx%>,false,false);
			<%}else{%>
				addControls(<%=intidx%>,true,true);
			<%}%>
		<%}else{%>
			addControls(<%=intidx%>,false,true);
		<%}
			if (kpiProcessDefinitionDetailsVb.isChecked()){ %>
        	document.getElementById("chkKpiMain" + <%=intidx%>).checked = true;
         <%}%>
         	document.getElementById("txtSequence" + <%=intidx%>).value="<%=kpiProcessDefinitionDetailsVb.getKpiProcessDefSequence()!=null?kpiProcessDefinitionDetailsVb.getKpiProcessDefSequence():""%>";
         	document.getElementById("txtKpiId" + <%=intidx%>).value="<%=kpiProcessDefinitionDetailsVb.getKpiId()!=null?kpiProcessDefinitionDetailsVb.getKpiId():""%>";
         	document.getElementById("txtKpiIdDesc" + <%=intidx%>).value="<%=kpiProcessDefinitionDetailsVb.getKpiIdDesc()!=null?((kpiProcessDefinitionDetailsVb.getKpiIdDesc().length()>75)?kpiProcessDefinitionDetailsVb.getKpiIdDesc().substring(0, 75)+"..":kpiProcessDefinitionDetailsVb.getKpiIdDesc()):""%>";
         	document.getElementById("txtDisplayTarget" + <%=intidx%>).value="<%=kpiProcessDefinitionDetailsVb.getDisplayTarget()!=null?kpiProcessDefinitionDetailsVb.getDisplayTarget():""%>";
         	document.getElementById("txtWeightage" + <%=intidx%>).value="<%=kpiProcessDefinitionDetailsVb.getWeightage()!=null?kpiProcessDefinitionDetailsVb.getWeightage():""%>";
         	document.getElementById("lstKpiProcessDetailsStatus" + <%=intidx%>).value="<%=kpiProcessDefinitionDetailsVb.getKpiProcessDetailsStatus()%>";
         	document.getElementById("txtReviewComments" + <%=intidx%>).value="<%=kpiProcessDefinitionDetailsVb.getAppraiseReviewComments()!=null?kpiProcessDefinitionDetailsVb.getAppraiseReviewComments():""%>";
         	document.getElementById("lstAppraiseeReviewStatus" + <%=intidx%>).value="<%=kpiProcessDefinitionDetailsVb.getAppraiseeReviewStatus()%>";
			document.getElementById("htxtnewflag" + <%=intidx%>).value="<%=kpiProcessDefinitionDetailsVb.isNewRecord()%>";
     		document.getElementById("htxtdatabaserecodindicator" + <%=intidx%>).value="<%=kpiProcessDefinitionDetailsVb.getRecordIndicator()%>";
     		document.getElementById("htxtDateLastModified"+<%=intidx%>).value = "<%=kpiProcessDefinitionDetailsVb.getDateLastModified()%>";
     		document.getElementById("htxtDateCreated"+<%=intidx%>).value = "<%=kpiProcessDefinitionDetailsVb.getDateCreation()%>";
     		document.getElementById("txtTarget" + <%=intidx%>).value="<%=kpiProcessDefinitionDetailsVb.getTarget()!=null?kpiProcessDefinitionDetailsVb.getTarget():""%>";
     		document.getElementById("txtBudgetQuery" + <%=intidx%>).value="<%=kpiProcessDefinitionDetailsVb.getBudgetQueryValue()!=null?kpiProcessDefinitionDetailsVb.getBudgetQueryValue():""%>";
     		document.getElementById("txtKpiType" + <%=intidx%>).value="<%=kpiProcessDefinitionDetailsVb.getKpiType()%>";
     		document.getElementById("txtBudgetValue" + <%=intidx%>).value="<%=kpiProcessDefinitionDetailsVb.getBudgetQuery()%>";
     		document.getElementById("txtPrevKpiTmp" + <%=intidx%>).value="<%=kpiProcessDefinitionDetailsVb.getKpiId()!=null?kpiProcessDefinitionDetailsVb.getKpiId():""%>";
     		
     		
	<%intidx++;
	}
	if(!actionType.equalsIgnoreCase("reportingLine")){
		if(kpiProcessDetailsAC.size() < 20){
			for(intRecCount=intRecCount+1;intRecCount<21;intRecCount++){
			%>
			$('#tabKpi > tbody').append('<tr id="<%=intRecCount-1%>" <%if(intRecCount%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>><td align="center">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td class="kpiReviewCom" align="center">&nbsp;</td><td class="kpiReviewStatus" align="center">&nbsp;</td></tr>');
		<%}}
	}else{
		if(kpiProcessDetailsAC.size() < 15){
			for(intRecCount=intRecCount+1;intRecCount<16;intRecCount++){
			%>
			$('#tabKpi > tbody').append('<tr id="<%=intRecCount-1%>" <%if(intRecCount%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>><td align="center">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td class="kpiReviewCom" align="center">&nbsp;</td><td class="kpiReviewStatus" align="center">&nbsp;</td></tr>');
		<%}}
	}
}else {%>
	createControls(15, addProfile);
<%}%>
document.getElementById('idPreviousActionType').value = actionType;
</script>
<div id="appraiserTab" class="x-hide-display" style="width: 100%;">
	<table id="tabAppraiser" class="display" border=0 width="100%">
	  <thead>
	  <tr>
	  	<th style="width: 3%;" class="ui-state-default" nowrap><input class=checkbox type="checkbox" name="chkAll" id="chkAllApp" onClick="javascript:fnCheckAllAppraiser('chkAllApp')"/></th>
       	<th style="width: 12%;" class="ui-state-default" nowrap><message:message code="appraiserId"/>&nbsp;<span style="color:red;">*</span></th>
		<th style="width: 25%;" class="ui-state-default" nowrap><message:message code="appraiserName"/></th>
		<th style="width: 5%;" class="ui-state-default" nowrap><message:message code="kpi"/></th>
		<th style="width: 5%;" class="ui-state-default" nowrap><message:message code="self"/></th>
		<th style="width: 10%;" class="ui-state-default" nowrap><message:message code="weightagePercnt"/></th>
		<th style="width: 10%;" class="ui-state-default" nowrap><message:message code="assessmentStatus"/></th>
		<th style="width: 10%;" class="ui-state-default" nowrap><message:message code="status"/></th>
		<th style="width: 8%;" id="appReviewCom" class="ui-state-default" nowrap><message:message code="reviewComments" /></th>
		<th id="appReviewStatus" class="ui-state-default" nowrap><message:message code="reviewStatus" /></th>
 	 </tr>
 	 </thead>
 	 <tbody></tbody> 
 	</table>
 	<div width="100%" id="divMakerVerifier">
	 	<div id="addRowGrid">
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
<%if (actionType.equalsIgnoreCase("Clear") == false && kpiRoutingAC != null && kpiRoutingAC.size() > 0 && kpiRoutingAC.get(0).getStaffId()!=null){%>
	document.frmKpiProcess.txtOffsetAppraiser.value = <%=kpiRoutingAC.size()%>
	<%int intAppraiseridx = 0;
	for(KPIProcessRoutingVb kpiProcessRoutingVb:  kpiRoutingAC){
	
	if(actionType.equalsIgnoreCase("reportingLine") == true || actionType.equalsIgnoreCase("selectedKpi") == true){
		kpiProcessRoutingVb.setAppraiserStaffId(kpiProcessRoutingVb.getStaffId());
		kpiProcessRoutingVb.setAppraiserStaffName(kpiProcessRoutingVb.getStaffIdName());
		kpiProcessRoutingVb.setAssessmentStatsus(1);
	}
	if(intAppraiseridx >0){ %> 
		<%}%>
		<%if(kpiProcessRoutingVb.getRecordIndicator() == 1){
			if("S".equalsIgnoreCase(strSeverity) && !"QueryResults".equalsIgnoreCase(actionType)){%>
				addControls1(<%=intAppraiseridx%>,false,false);
			<%}else{%>
				addControls1(<%=intAppraiseridx%>,true,true);
			<%}%>
		<%}else{%>
			addControls1(<%=intAppraiseridx%>,false,true);
		<%}%>
		 document.getElementById("txtAppraiserId"+<%=intAppraiseridx%>).value="<%=kpiProcessRoutingVb.getAppraiserStaffId()%>";
         document.getElementById("txtAppraiserName"+<%=intAppraiseridx%>).value="<%=kpiProcessRoutingVb.getAppraiserStaffName()%>";
         document.getElementById("txtAppraiserWeightage"+<%=intAppraiseridx%>).value="<%=kpiProcessRoutingVb.getAppraiserWeightage()%>";
         document.getElementById("lstAssesstmentStatus"+<%=intAppraiseridx%>).value="<%=kpiProcessRoutingVb.getAssessmentStatsus()%>";
         document.getElementById("lstRoutingStatus"+<%=intAppraiseridx%>).value="<%=kpiProcessRoutingVb.getRoutingStatus()%>";
         document.getElementById("txtAppraiseReviewComments"+<%=intAppraiseridx%>).value="<%=kpiProcessRoutingVb.getAppraiseReviewComments()!=null?kpiProcessRoutingVb.getAppraiseReviewComments():""%>";
         document.getElementById("txtAppriseeReviewStatus"+<%=intAppraiseridx%>).value="<%=kpiProcessRoutingVb.getAppriseeReviewStatus()%>";
         document.getElementById("txtRouteType"+<%=intAppraiseridx%>).value="<%=kpiProcessRoutingVb.getRouteType()%>";
         document.getElementById("txtRoutingSequence"+<%=intAppraiseridx%>).value="<%=kpiProcessRoutingVb.getRoutingSequence()%>";
         document.getElementById("txtCompletionDate"+<%=intAppraiseridx%>).value="<%=kpiProcessRoutingVb.getCompletionDate()%>";
         document.getElementById("lstRoutingDetailAC"+<%=intAppraiseridx%>).value="<%=kpiProcessRoutingVb.getRoutingDetailsAC().size()%>";
         document.getElementById("htxtnewflag_"+<%=intAppraiseridx%>).value="<%=kpiProcessRoutingVb.isNewRecord()%>";
         document.getElementById("txtParentSequence"+<%=intAppraiseridx%>).value="<%=kpiProcessRoutingVb.getParentSequence()%>";
         <%if("reportingLine".equalsIgnoreCase(actionType) && kpiProcessDefinitionVb.getProcessMethod() == 20){%>
         	document.getElementById("txtRoutingSequence"+<%=intAppraiseridx%>).value="<%=kpiProcessRoutingVb.getInternalStatus()%>";
         	document.getElementById("txtParentSequence"+<%=intAppraiseridx%>).value="<%=kpiProcessRoutingVb.getInternalStatus() - 1%>";
         	if(document.getElementById("txtParentSequence"+<%=intAppraiseridx%>).value == 0){
         		document.getElementById("txtParentSequence"+<%=intAppraiseridx%>).value == "";
            } 
         <%}%>
		<%if(kpiProcessRoutingVb.getAllowSelfAppraisal().equalsIgnoreCase("Y") || actionType.equals("reportingLine")){%>
			if($('#txtStaffId').val() != $('#txtAppraiserId'+<%=intAppraiseridx%>).val()){
		    	document.getElementById("txtAllowSelfAppraisal"+<%=intAppraiseridx%>).checked=true;
			}
		<%}%>
		<%if(actionType != "QueryResults"){%>        
         	document.getElementById("chkAppraiser"+<%=intAppraiseridx%>).checked=true;
         <%}if(kpiProcessRoutingVb.getRoutingDetailsAC()!=null && kpiProcessRoutingVb.getRoutingDetailsAC().size() > 0){
         detKpi = "";%>
         
         	$('#txtAppraiserKpi<%=intAppraiseridx%>').prop('checked',true);
         
        	<%for(int k=0;k<kpiProcessRoutingVb.getRoutingDetailsAC().size();k++){
        		KPIProcessRoutingDetailsVb kpiProDetailsVb = kpiProcessRoutingVb.getRoutingDetailsAC().get(k);
        		detKpi = detKpi+kpiProDetailsVb.getKpiId();
        		if(k+1 == kpiProcessRoutingVb.getRoutingDetailsAC().size()){
        			detKpi = detKpi+"";
        		}else{
        			detKpi = detKpi+",";
        		}
        	%>
         <%}}%>
         document.getElementById('txtKPIProcessRoutingDetails<%=intAppraiseridx%>').value="<%=detKpi%>";
       <%intAppraiseridx++;
	}
	if(!actionType.equalsIgnoreCase("reportingLine")){
		if(kpiRoutingAC.size() < 20){
			for(intAppraiserRecCount=intAppraiserRecCount+1;intAppraiserRecCount<21;intAppraiserRecCount++){
			%>
			$('#tabAppraiser > tbody').append('<tr id="<%=intAppraiserRecCount-1%>" <%if(intAppraiserRecCount%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>><td align="center">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td class="kpiReviewCom" align="center">&nbsp;</td><td class="kpiReviewStatus" align="center">&nbsp;</td></tr>');
		<%}}
	}else{
		if(kpiRoutingAC.size() < 15){
			for(intAppraiserRecCount=intAppraiserRecCount+1;intAppraiserRecCount<16;intAppraiserRecCount++){
			%>
			$('#tabAppraiser > tbody').append('<tr id="<%=intAppraiserRecCount-1%>" <%if(intAppraiserRecCount%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>><td align="center">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td class="kpiReviewCom" align="center">&nbsp;</td><td class="kpiReviewStatus" align="center">&nbsp;</td></tr>');
		<%}}
	}
}else {%>
	createControls1(15,addProfile);
<%}%>
</script>

<%if (actionType.equals("Clear") != true && !"reportingLine".equalsIgnoreCase(actionType) && !"selectedKpi".equalsIgnoreCase(actionType) && (strSeverity == "S" || strSeverity == "")) {%>
		<div id="divMakerVerifier1">
 		<div id="divMakerVerifierInner">
	  		<table border="0"  cellpadding="0" cellspacing="0"  id="makerTable1" width="98%">
					<tr style="background-color: #C9D8EB;">
						<td nowrap width="43.3%" style="padding-left:10px;padding-top:3px;padding-bottom:3px;">
							<b><message:message code="maker"/>&nbsp;&nbsp;&nbsp;:&nbsp;&nbsp;</b>
							<% if (kpiProcessDefinitionVb.getMaker() != 0){%> <%=kpiProcessDefinitionVb.getMaker()%> 
							<input type="hidden" name="htxtmainverifier" value="<%=kpiProcessDefinitionVb.getMaker()%>"/><%}%>					
						</td>
						<td nowrap width="33.3%" style="padding-top:3px;padding-bottom:3px;">
							<b><message:message code="name"/>&nbsp;:&nbsp;&nbsp;</b>
							<% if (kpiProcessDefinitionVb.getMaker() != 0){%> <%=kpiProcessDefinitionVb.getMakerName()%> <%}%>
							<input type="hidden" name="makerName" value="<%=kpiProcessDefinitionVb.getMakerName()%>"/>
						</td>
						<td nowrap style="float: right;padding-top:3px;padding-bottom:3px; padding-right: 10px;">
							<div style="width:190px;text-align: left;">
								<b><message:message code="dateCreated"/>&nbsp;&nbsp;:&nbsp;&nbsp;</b>
								<%=kpiProcessDefinitionVb.getDateCreation()%>
								<input type="hidden" name="dateCreation" value="<%=kpiProcessDefinitionVb.getDateCreation()%>"/>
							</div>
						</td>
					</tr>
			</table>
			<table border="0"  cellpadding="0" cellspacing="0"  id="makerTable1" width="98%">
					<tr style="background-color: #C9D8EB;">
					<td nowrap width="43.3%" style="padding-left:10px;padding-top:3px;padding-bottom:3px;">
						<b><message:message code="verifier" />&nbsp;:&nbsp;&nbsp;</b>
						<%if (kpiProcessDefinitionVb.getVerifier() != 0){%> <%=kpiProcessDefinitionVb.getVerifier()%> 
						<input type="hidden" name="htxtmainverifier" value="<%=kpiProcessDefinitionVb.getVerifier()%>"/><%}%>					
					</td>
					<td nowrap width="33.3%" style="padding-top:3px;padding-bottom:3px;">
						<b><message:message code="name" />&nbsp;:&nbsp;&nbsp;</b>
						<% if (kpiProcessDefinitionVb.getVerifier() != 0){%> <%=kpiProcessDefinitionVb.getVerifierName()%> <%}%>
						<input type="hidden" name="verifierName" value="<%=kpiProcessDefinitionVb.getVerifierName()%>"/>
					</td>
					<td nowrap style="float: right;padding-top:3px;padding-bottom:3px; padding-right: 10px;">
						<div style="width:190px;text-align: left;">
							<b><message:message code="dateModified" />&nbsp;:&nbsp;&nbsp;</b>
							<%=kpiProcessDefinitionVb.getDateLastModified()%>
							<input type="hidden" name="dateLastModified" value="<%=kpiProcessDefinitionVb.getDateLastModified()%>"/>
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
			actionType = '<%=kpiProcessDefinitionVb.getPreviousActionType()%>';
			showAlert("<message:message code='error' javaScriptEscape='true' />", "<%=strResult%>", 'error', '');
		</script>	
<%}else if("S".equalsIgnoreCase(strSeverity)){%>
		<script>
			document.frmKpiProcess.txtMainPageTotalRows.value = 0;
			showAlert("<message:message code='success' javaScriptEscape='true' />", "<%=strResult%>", '', '');
			enableFormItems(true);
			document.getElementById("divMakerVerifier").style.display='none';
		</script>
<%}}
if(exceptionCode.getErrorCode() == 0 && "Add".equalsIgnoreCase(actionType)){%>
<script>
actionType = '<%=kpiProcessDefinitionVb.getPreviousActionType()%>';
</script>
<%}
if(kpiProcessDefinitionVb.getTotalRows() >= 0 && "S".equalsIgnoreCase(strSeverity) && !"reportingLine".equalsIgnoreCase(actionType) &&  !"Clear".equalsIgnoreCase(actionType)){%>
<script type="text/javaScript">
	disableKeyFields(true);
</script>
<%}%>
<script type="text/javascript" charset="utf-8">
  $(function(){
         $("#txtAppraisalStart").datepick();
      	 $("#txtAppraisalEnd").datepick();
     });
</script>
<script type="text/javaScript">
	document.getElementById('idPreviousActionType').value = actionType;
</script>
</form>
<div id="lightcontentreview" class="white_overlaycontentreview" style="position: absolute;">
	<div class="wowwindow-controlbar">
		<div onclick="lightclosereview();" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
		<span class="wowwindow-title"><message:message code='kpi' /></span>
	</div>
	<div class="slidingDivreview" style="display: block;background-color:#FFF;height:575px;width:560px;border-color: #34549A">
	</div>
</div>
<div id="fadecontentreview" class="black_overlaycontentreview"></div>
<div id="lightcontent" class="white_overlaycontent">
	<div class="wowwindow-controlbar">
		<div onclick="lightclose();" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
		<div id="show_hide" style="margin-top:5px;cursor:pointer;" class="x-tool x-tool-toggle "></div>
		<span class="wowwindow-title"><message:message code="kpiProcessQuery" /></span>
	</div>
	<div class="slidingDiv" style="display: block;background-color:#000;height:500px;width:560px;">
	</div>
</div>
<div id="fadecontent" class="black_overlaycontent"></div>
<div id="lightcontentselect" class="white_overlaycontentselect" style="position: absolute;z-index:25">
	<div class="wowwindow-controlbar">
		<div onclick="lightclosereview();" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
		<span class="wowwindow-title"><message:message code='kpi'/>s</span>
	</div>
	<div class="slidingDivselect" style="display: block;background-color:#FFF;width:560px;border-color: #34549A">
	</div>
</div>
<div id="fadecontentselect" class="black_overlaycontentselect"></div>

<div id="lightcontentSelection" class="white_overlaycontentSelection" style="position: absolute;">
	<div class="wowwindow-controlbar">
		<div onclick="lightcloseSelection();" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
		<span class="wowwindow-title"><message:message code='kpi'/>s</span>
	</div>
	<div class="slidingDivSelection" style="display: block;background-color:#FFF;width:560px;border-color: #34549A">
	</div>
</div>
<div id="fadecontentSelection" class="black_overlaycontentSelection"></div>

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
<style type="text/css">
.display1 thead tr th {
    border-right: 1px solid #FFF !important;
}
ul.x-tab-strip-top{
	background-image:none !important;
	background-color:#FFFFFF !important;
	border-bottom:0px solid #8db2e3;
}
.ext-el-mask{
	background-color:transparent;
}
.x-tab-panel-header{
border:none !important;
}

#tab1 > .x-item-disabled{
    cursor: default !important;
}
#tab1 > .ext-el-mask {
    height: 100%;
    left: 0;
    opacity: 0.5;
    position: absolute;
    top: 0;
    width: 100%;
    z-index: 20000;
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
.black_overlaycontentselect {
    display: none;
    height: 100%;
    left: 0;
    top: 0;
    width: 100%;
}
.display1 thead tr th {
    border-right: 1px solid #FFF !important;
} 
.display3 thead tr th {
    border-right: 1px solid #FFF !important;
} 
.slidingDivselect{
	border: 3px solid #828EB4;
	border-top:none;
	/*padding-top:10px;
	padding-bottom:7px;*/
	width:580px;
}
#addRowGridKpi{
	 border-top: 1px solid #005a89;
	 text-align:right;
	 padding-top:5px;
	 padding-bottom:5px;
	 height:auto;
}
#lightcontentSelection{
   background-color: #FFFFFF;
    display: none;
    height: auto;
    position: absolute;
    top: 5%;
    z-index: 27;
}
.white_overlaycontentSelection{
    background-color: #FFFFFF;
    border-top:none;
    display: none;
    z-index: 1002;
    left: 0;
    max-width: 856px;
    min-width: 33%;
    position: absolute;
    right: 0;
    top: 5%;
    width: 586px;
}
.slidingDivSelection{
	border: 3px solid #828EB4;
	border-top:none;
	padding-top:10px;
	padding-bottom:10px;
	width:580px;
}
.black_overlaycontentSelection{
    background-color: #000000;
    display: none;
    height: 100%;
    left: 0;
    opacity: 0.2;
    position: absolute;
    top: 0;
    width: 100%;
}
</style>
<div id="Popupdiv1" class="bgWhite">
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
    /* fnAdjustColumns(); */
  </script>