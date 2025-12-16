<%@page import="com.vision.util.ValidationUtil"%>
<%@page import="com.vision.util.CommonUtils"%>
<%@include file="taglib_includes.jsp" %>
<%@include file="MagnifierFunction.jsp"%>
<%@page import="com.vision.util.Constants"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.vb.DataAcquisitionDynamicVb "%>
<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@include file="StringUtils.jsp"%>
<script type="text/javascript" src="js/dataAcqdynamic.js"></script>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<%	/* JSP Variables Initialisation */
  	int intRecCount        = 0;
  	String actionType = "Clear";
  	String strMakerName       = "";
  	String strResult = "";
  	String strSeverity = "S";
  	int Ctr =0;
  	int Ctr2 =0;
  	int pageSize = 50;
	String strVerifierName    = "";
	String strDEFAULTCTRYLEBOOK   = "";
	String defCountry="";
	ExceptionCode exceptionCode = null;
	DataAcquisitionDynamicVb  vObjMain  = null;
	NumSubTabVb vObjNumTab   = null;
	AlphaSubTabVb vObjAlphaTab = null;
	ArrayList<DataAcquisitionDynamicVb> dataAcqList =null;
	ArrayList<NumSubTabVb> statusArrayC = null;
	ArrayList recordIArrayC = null;
	ArrayList<AlphaSubTabVb> acqProTypeArrayC = null;	
	ArrayList<AlphaSubTabVb> conTypeArrayC = null;	
	ArrayList<AlphaSubTabVb> dbTypeArrayC = null;	
	ArrayList<AlphaSubTabVb> srcScrTypeArrayC = null;	
	ArrayList<AlphaSubTabVb> trgScrTypeArrayC = null;	
	ArrayList<AlphaSubTabVb> readyScrTypeArrayC = null;	
	ArrayList<AlphaSubTabVb> preScrTypeArrayC = null;
	ArrayList<AlphaSubTabVb> rttNextIntervalTypeArrayC = null;
	ArrayList<AlphaSubTabVb> freProArrayC = null;
	ArrayList<AlphaSubTabVb> integrityScriptArrayC = null;
	ArrayList<AlphaSubTabVb> currentBusinessArrayC = new ArrayList<AlphaSubTabVb>();
	ArrayList<AlphaSubTabVb> manadatoryArray = null;
	for (int cbdIndex = 0; cbdIndex <= 30; cbdIndex++){
		AlphaSubTabVb  alphaSubTabVb = new AlphaSubTabVb();
		if(cbdIndex == 0){
			alphaSubTabVb.setAlphaSubTab("CBD");
			alphaSubTabVb.setDescription("CBD");
		}else{
			alphaSubTabVb.setAlphaSubTab("CBD + "+cbdIndex);
			alphaSubTabVb.setDescription("CBD + "+cbdIndex);
		}
		currentBusinessArrayC.add(alphaSubTabVb);
	}
	ArrayList<AlphaSubTabVb> templateControlStatusAtArray = null;
	HttpSession httpses = request.getSession();
	int queryPopupLength = -1;
	if(httpses.getAttribute("DEFAULT_CTRY_LEBOOK") != null){
		  strDEFAULTCTRYLEBOOK =(String)session.getAttribute("DEFAULT_CTRY_LEBOOK");
		  defCountry=strDEFAULTCTRYLEBOOK.split("\\-")[0];
	}
	if(session.getAttribute("QueryPopupResult")!=null){
		String listResult =(String) session.getAttribute("QueryPopupResult");
		queryPopupLength = Integer.parseInt(listResult);
	}
	if(httpses.getAttribute("pageLoadValues") != null){
		List list = (ArrayList)httpses.getAttribute("pageLoadValues");
		if (list != null && list.size()>0){
			statusArrayC = (ArrayList) list.get(0);
			recordIArrayC = (ArrayList) list.get(1);
			acqProTypeArrayC = (ArrayList) list.get(2);
			conTypeArrayC = (ArrayList) list.get(3);
			dbTypeArrayC = (ArrayList) list.get(4);
			srcScrTypeArrayC = (ArrayList) list.get(5);
			trgScrTypeArrayC = (ArrayList) list.get(6);
			readyScrTypeArrayC = (ArrayList) list.get(7);
			preScrTypeArrayC = (ArrayList) list.get(8);
			freProArrayC = (ArrayList) list.get(9);	
			integrityScriptArrayC = (ArrayList) list.get(11);
			templateControlStatusAtArray = (ArrayList) list.get(12);
			manadatoryArray =(ArrayList) list.get(13);
			rttNextIntervalTypeArrayC=(ArrayList) list.get(14);
		}		
	}
	if("Clear".equalsIgnoreCase(actionType)){
	    dataAcqList = new ArrayList();
		vObjMain  = new DataAcquisitionDynamicVb ();
		dataAcqList.add(vObjMain);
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
		vObjMain = (DataAcquisitionDynamicVb )exceptionCode.getOtherInfo();
		actionType = exceptionCode.getActionType();
		dataAcqList = (ArrayList)exceptionCode.getResponse();
		intRecCount = dataAcqList.size();
	}
	if(request.getAttribute("QueryResults") != null){
		List queryList = (ArrayList)request.getAttribute("QueryResults");
		actionType = (String)queryList.get(0);
		exceptionCode = (ExceptionCode)queryList.get(1);
		vObjMain  = (DataAcquisitionDynamicVb )exceptionCode.getOtherInfo();
		if(exceptionCode.getErrorCode()== 1){
			strSeverity = "S";
           dataAcqList = (ArrayList<DataAcquisitionDynamicVb>)exceptionCode.getResponse();
		}
		else {
		    strSeverity = "F";
			strResult = exceptionCode.getErrorMsg();
		}
		intRecCount = dataAcqList.size();
	}
	System.out.println(vObjMain.getAdfStartDay());
	  if(ValidationUtil.isValid(vObjMain.getAdfStartDay())){
		if("CBD".equalsIgnoreCase(vObjMain.getAdfStartDay().trim())){
			vObjMain.setAdfStartDay("1");
		}
		if(vObjMain.getAdfStartDay()!="" && vObjMain.getAdfStartDay().trim().length() > 3){
			String[] AdfTempStartDay=vObjMain.getAdfStartDay().split("\\+");
			int c=Integer.parseInt(AdfTempStartDay[1].trim())+1;
			vObjMain.setAdfStartDay(String.valueOf(c));
		}
    }
	if(ValidationUtil.isValid(vObjMain.getAdfEndDay())){
		if("CBD".equalsIgnoreCase(vObjMain.getAdfEndDay().trim())){
			vObjMain.setAdfEndDay("1");
		}
		if(vObjMain.getAdfEndDay()!="" && vObjMain.getAdfEndDay().trim().length() > 3){
			String[] AdfTempEndDay=vObjMain.getAdfEndDay().split("\\+");
			int c=Integer.parseInt(AdfTempEndDay[1].trim())+1;
			vObjMain.setAdfEndDay(String.valueOf(c));
		}
	} 
	String strLastMove     = "";
	int intDisplaySize     = pageSize;
	int intPreviousCount   = 0;
	int intNextCount       = 0;
	long totalRows = vObjMain.getTotalRows();
	int index = (vObjMain.getInternalStatus()==0 ? 1: vObjMain.getInternalStatus());
	ResourceBundle rsb = CommonUtils.getResourceManger();
	String displayMessage ="";
	if(intRecCount==1){
	 	 displayMessage = ((("1    "+ CommonUtils.getErrorMsg("to ",rsb) +"    "+1+"    "+ CommonUtils.getErrorMsg("of ",rsb) +"    1"))) ;
	}else{
 	     displayMessage = (((index-1) * pageSize) +1)+"    "+ CommonUtils.getErrorMsg("to ",rsb) +"    "+ ((index * pageSize) > vObjMain.getTotalRows() ? vObjMain.getTotalRows() : (index * pageSize)) +"    "+ CommonUtils.getErrorMsg("of ",rsb) +"    "+ vObjMain.getTotalRows();
 	}
	%>
<script type="text/javascript" src="js/jquery.dataTables.js"></script>
<!-- <script type="text/javascript" src="js/dataTables.fixedColumns.min.js"></script> -->
<script>
screenVerificationReqd = '<%=vObjMain .isVerificationRequired()%>';
actionType = '<%=actionType%>';
if(actionType!="Clear"){
	fnGetAcquisitionProcessType();
}
actionSeverity = '<%=strSeverity%>';
dynamicRowsSize = '<%=dataAcqList.size()%>';
var intInitIndex = <%if(dataAcqList.size()<=0){%>0<%}else{%><%=dataAcqList.size() > intDisplaySize ? intDisplaySize : dataAcqList.size()-1 %><%}%>;
window.history.forward(-1);
function disableKeyFields(booleanValue){
    document.frmDataAcq.txtCountry.disabled = booleanValue;	
	document.frmDataAcq.txtLeBook.disabled = booleanValue;
	document.frmDataAcq.lstAdfProcessTypeFilter.disabled = booleanValue;
	$('#lstAdfProcessTypeFilter').trigger("liszt:updated");
	document.frmDataAcq.lstMajorBuild.disabled = booleanValue;
	$('#lstMajorBuild').trigger("liszt:updated");
	document.frmDataAcq.lstFrequencyProcessFilter.disabled = booleanValue;
	$('#lstFrequencyProcessFilter').trigger("liszt:updated");
	for(i=0;i <= intInitIndex; i++){
		if($('#htxtnewflag'+i).val()!="true"){
			document.getElementById("txtTemplateName"+i).disabled = booleanValue;
			document.getElementById("lstRecordIndicator"+i).disabled = booleanValue;
			$('#lstRecordIndicator'+ i).trigger("liszt:updated");
		}
	}
}
function fnUpdateRestrication(){
	if(updateRestriction == "Y"){
		if(stringHasValue(updateRestCountry)){
			document.frmCustomers.txtCountry.value = updateRestCountry;
			document.frmCustomers.txtCountry.disabled = true;
			$("#imgCountry").removeAttr('onclick');
			$("#imgCountry").css('cursor','default');
		}
		if(stringHasValue(updateRestLeBook)){
			document.frmCustomers.txtLeBook.value = updateRestLeBook;
			document.frmCustomers.txtLeBook.disabled = true;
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
	document.frmDataAcq.txtTotalRows.value = 0;
	document.frmDataAcq.txtInternalStatus.value = 0;
	fnSubmitForm("queryDataAcquisitionDynamic.html","frmDataAcq");
}
function fnCopy(){
	document.getElementById('idPreviousActionType').value = 'Copy';
	document.getElementById('isCopyOpertionDone').value = 'Copy';
	setDynaProfile(dynamicRowsSize,'Copy',screenVerificationReqd,currentMaker, pAdd, pModify, pDelete, pInquiry, pVerification);
	disableKeyFields(false);
	for(i=0;i <= intInitIndex; i++){
		document.getElementById("txtDateLastExtraction"+i).value = '01-01-1900';
		document.getElementById("lstConnectivityType"+i).value = '-1';
		document.getElementById("txtConnectivityDetails"+i).value = "";
		document.getElementById("txtDatabaseConnectivityDetails"+i).value = "";
		document.getElementById("lstRecordIndicator"+i).value = '-1';
		$('#lstRecordIndicator'+ i).trigger("liszt:updated");
		document.getElementById("lstDataAcqStatus"+i).value = '-1';
		$('#lstDataAcqStatus'+ i).trigger("liszt:updated");
	}
	showAlert("<message:message code='alert' javaScriptEscape='true' />", "<message:message code='alertConnectivityDetailsCopy' javaScriptEscape='true' />", "error", '');
	fnConnectPopUp('lstConnectivityType0','txtConnectivityDetails0','lstDatabaseType0','txtDatabaseConnectivityDetails0','chkaccessPermission0','txtServerFolderDetails0','txtAdfstartDay0','txtAdfStartTime0','txtAdfEndday0','txtAdfEndTime0','0')
	$("#divMakerVerifier > table").css('display','none');
 	$("#divMakerVerifier > hr").css('display','none');
}

function fnAdd(){
	if(fnValidate('Add')){
		fnSubmitForm("addDataAcquisitionDynamic.html","frmDataAcq");
	}
}
function fnModify(){
	if(fnValidate('Modify')){
		fnSubmitForm("modifyDataAcquisitionDynamic.html","frmDataAcq");
	}
}
function fnDelete(){
	if(fnValidate('Delete')){
		fnSubmitForm("deleteDataAcquisitionDynamic.html","frmDataAcq");
	}
}
function fnReject(){
	if(fnValidate('Reject')){
		fnSubmitForm("rejectDataAcquisitionDynamic.html","frmDataAcq");
	}
}
function fnApprove(){
	if(fnValidate('Approve')){
		fnSubmitForm("approveDataAcquisitionDynamic.html","frmDataAcq");
	}
}
function fnChangedRecord(intRecordno) {
	document.getElementById("chk"+intRecordno).checked = true;
	/* fnRowClick(intRecordno); */
}
function positionCheck(pos){
	if((pos == 0) || (pos == 1) || (pos == 2) || (pos == 3) || (pos == 4) || (pos == 5) || (pos == 6) || (pos == 7) || (pos == 8) || (pos == 9)){
		return false;
	}
	return true;	
}
function fnClear(){
	$("#txtCsrfPreventionSalt").prop("disabled",false);
	fnSubmitForm("clearDataAcquisitionDynamic.html","frmDataAcq");
}

var ajx_req1;
function fnQuery(){
	$("#txtCsrfPreventionSalt").prop("disabled",false);
	<%if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length()>0){%>
		sessionStorage.removeItem("popup");
		disableKeyFields(false);
		enableFormItems(false);
		document.frmDataAcq.txtLeBook.value = document.getElementById('txtLeBook').value;
		document.frmDataAcq.txtTemplateName.value = document.getElementById('txtTemplateName0').value;
		document.frmDataAcq.txtTemplateDesc.value = document.getElementById('txtTemplateDesc0').value;
		document.frmDataAcq.txtSubAdfNumber.value = document.getElementById('txtSubAdfNumber0').value;
		document.frmDataAcq.lstTemplateControlStatus.value = document.getElementById('lstTemplateControlStatus0').value;
		document.frmDataAcq.txtFilePattern.value = document.getElementById('txtFilePattern0').value;
		document.frmDataAcq.txtExcelFilePattern.value = document.getElementById('txtExcelFilePattern0').value;
		document.frmDataAcq.txtExcelTemplateId.value = document.getElementById('txtExcelTemplateId0').value;
		document.frmDataAcq.lstAcquisitionProcessType.value = document.getElementById('lstAcquisitionProcessType0').value; 
		document.frmDataAcq.lstConnectivityType.value = document.getElementById('lstConnectivityType0').value;
		document.frmDataAcq.txtConnectivityDetails.value = document.getElementById('txtConnectivityDetails0').value;
		document.frmDataAcq.lstDatabaseType.value = document.getElementById('lstDatabaseType0').value;
		document.frmDataAcq.txtDatabaseConnectivityDetails.value = document.getElementById('txtDatabaseConnectivityDetails0').value;
		document.frmDataAcq.txtServerFolderDetails.value = document.getElementById('txtServerFolderDetails0').value;
		document.frmDataAcq.txtServerFolderDetails.value = document.getElementById('txtServerFolderDetails0').value;
		document.frmDataAcq.txtAdfstartDay.value = document.getElementById('txtAdfStartTime0').value;
	    document.frmDataAcq.txtAdfStartTime.value = document.getElementById('txtAdfStartTime0').value;
	    document.frmDataAcq.txtAdfEndday.value = document.getElementById('txtAdfEndday0').value;
		document.frmDataAcq.txtAdfEndTime.value = document.getElementById('txtAdfEndTime0').value;
		document.frmDataAcq.lstSourceScriptType.value = document.getElementById('lstSourceScriptType0').value;
		document.frmDataAcq.txtSourceServerScript.value = document.getElementById('txtSourceServerScript0').value;
		document.frmDataAcq.lstTargetScriptType.value = document.getElementById('lstTargetScriptType0').value;
		document.frmDataAcq.txtTargetServerScript.value = document.getElementById('txtTargetServerScript0').value;
		document.frmDataAcq.lstreadinessScriptType.value = document.getElementById('lstreadinessScriptType0').value;
		document.frmDataAcq.txtAcquisitionReadinessScripts.value = document.getElementById('txtAcquisitionReadinessScripts0').value;
		document.frmDataAcq.lstPreactivityScriptType.value = document.getElementById('lstPreactivityScriptType0').value;
		document.frmDataAcq.txtPreactivityScripts.value = document.getElementById('txtPreactivityScripts0').value;
		document.frmDataAcq.txtIntegrityScriptName.value = document.getElementById('txtIntegrityScriptName0').value;
		/* document.frmDataAcq.lstFrequencyProcess.value = document.getElementById('lstFrequencyProcess0').value; */
		document.frmDataAcq.txtProcessSequence.value = document.getElementById('txtProcessSequence0').value;		
		document.frmDataAcq.txtDateLastExtraction.value = document.getElementById('txtDateLastExtraction0').value;
		document.frmDataAcq.lstIntegrityScriptType.value = document.getElementById('lstIntegrityScriptType0').value;
		document.frmDataAcq.lstDataAcqStatus.value = document.getElementById('lstDataAcqStatus0').value;
		document.frmDataAcq.lstRecordIndicator.value = document.getElementById('lstRecordIndicator0').value;
		document.frmDataAcq.chkaccessPermission.value = document.getElementById('chkaccessPermission0').value;
		document.frmDataAcq.chkmandatoryFlag.value = document.getElementById('chkmandatoryFlag0').value;
		
		
		fnSubmitForm("queryDataAcquisitionDynamic.html","frmDataAcq");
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
        document.frmDataAcq.txtLeBook.value = document.getElementById('txtLeBook').value;
		document.frmDataAcq.txtTemplateName.value = document.getElementById('txtTemplateName0').value;
		document.frmDataAcq.txtTemplateDesc.value = document.getElementById('txtTemplateDesc0').value;
		document.frmDataAcq.txtSubAdfNumber.value = document.getElementById('txtSubAdfNumber0').value;
		document.frmDataAcq.lstTemplateControlStatus.value = document.getElementById('lstTemplateControlStatus0').value;
		document.frmDataAcq.txtFilePattern.value = document.getElementById('txtFilePattern0').value;
		document.frmDataAcq.txtExcelFilePattern.value = document.getElementById('txtExcelFilePattern0').value;
		document.frmDataAcq.txtExcelTemplateId.value = document.getElementById('txtExcelTemplateId0').value;
		document.frmDataAcq.lstAcquisitionProcessType.value = document.getElementById('lstAcquisitionProcessType0').value; 
		document.frmDataAcq.lstConnectivityType.value = document.getElementById('lstConnectivityType0').value;
		document.frmDataAcq.txtConnectivityDetails.value = document.getElementById('txtConnectivityDetails0').value;
		document.frmDataAcq.lstDatabaseType.value = document.getElementById('lstDatabaseType0').value;
		document.frmDataAcq.txtDatabaseConnectivityDetails.value = document.getElementById('txtDatabaseConnectivityDetails0').value;
		document.frmDataAcq.txtServerFolderDetails.value = document.getElementById('txtServerFolderDetails0').value;
		document.frmDataAcq.txtAdfstartDay.value = document.getElementById('txtAdfStartTime0').value;
	    document.frmDataAcq.txtAdfStartTime.value = document.getElementById('txtAdfStartTime0').value;
	    document.frmDataAcq.txtAdfEndday.value = document.getElementById('txtAdfEndday0').value;
		document.frmDataAcq.txtAdfEndTime.value = document.getElementById('txtAdfEndTime0').value;
		document.frmDataAcq.lstSourceScriptType.value = document.getElementById('lstSourceScriptType0').value;
		document.frmDataAcq.txtSourceServerScript.value = document.getElementById('txtSourceServerScript0').value;
		document.frmDataAcq.lstTargetScriptType.value = document.getElementById('lstTargetScriptType0').value;
		document.frmDataAcq.txtTargetServerScript.value = document.getElementById('txtTargetServerScript0').value;
		document.frmDataAcq.lstreadinessScriptType.value = document.getElementById('lstreadinessScriptType0').value;
		document.frmDataAcq.txtAcquisitionReadinessScripts.value = document.getElementById('txtAcquisitionReadinessScripts0').value;
		document.frmDataAcq.lstPreactivityScriptType.value = document.getElementById('lstPreactivityScriptType0').value;
		document.frmDataAcq.txtPreactivityScripts.value = document.getElementById('txtPreactivityScripts0').value;
		document.frmDataAcq.txtIntegrityScriptName.value = document.getElementById('txtIntegrityScriptName0').value;
		document.frmDataAcq.lstFrequencyProcess.value = document.getElementById('lstFrequencyProcess0').value;
		document.frmDataAcq.txtProcessSequence.value = document.getElementById('txtProcessSequence0').value;		
		document.frmDataAcq.txtDateLastExtraction.value = document.getElementById('txtDateLastExtraction0').value;
		document.frmDataAcq.lstIntegrityScriptType.value = document.getElementById('lstIntegrityScriptType0').value;
		document.frmDataAcq.lstDataAcqStatus.value = document.getElementById('lstDataAcqStatus0').value;
		document.frmDataAcq.lstRecordIndicator.value = document.getElementById('lstRecordIndicator0').value;
		document.frmDataAcq.chkaccessPermission.value = document.getElementById('chkaccessPermission0').value;
		document.frmDataAcq.chkmandatoryFlag.value = document.getElementById('chkmandatoryFlag0').value;
		
		queryString = $("#frmDataAcq").serialize();
   if(ajx_req1){
	  	ajx_req1.abort();
  	}
    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'queryPopupDataAcquisitionDynamic.html?'+queryString,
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
function fnReviewView(intIndex){
	var country = country=document.getElementById('txtCountry').value;
	var leBook = leBook=document.getElementById('txtLeBook').value;
	var templateName = document.getElementById('txtTemplateName'+ intIndex).value;
	var saltToken = "<c:out value='${csrfPreventionSalt}'/>"
	var queryString='';
		queryString=queryString+'country='+country;
		queryString=queryString+'&leBook='+leBook;
		queryString=queryString+'&templateName='+templateName;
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
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'reviewDataAcquisitionDynamic.html?'+queryString,
		 	 type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		 	 beforeSend: function (){
	 	  		document.getElementById('lightcontentreview').style.display='none';
				document.getElementById('fadecontentreview').style.display='none';	
        		showProgressBar();
      	 	  },complete: function (){
	          	 hideProgressBar();
	        	 document.getElementById('lightcontentreview').style.display='block';
				 document.getElementById('fadecontentreview').style.display='block';
				 $('.slidingDiv1 > .display1').dataTable({
			 		"scrollY":"450px",
			 		"scrollCollapse": true,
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
			 		 $('#lightcontentreview').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/></p>');
			      }
	 			}
		  });
}

function fnRevDragPopUp(){
	var w=$('#center').parent().width();
	var aw=(w-450)/2;
	$('.white_overlaycontentreviewMapping').css('left',aw);
	$('.white_overlaycontentreviewMapping').css('right',aw);
	$('.white_overlaycontentreviewMapping').css('top','');
	$('.white_overlaycontentreviewMapping').removeClass("top");
}

var array;
function fnValidate(operation){
    $('#txtCountry').val($('#txtCountry').val().toUpperCase());
	if(!stringHasValue(document.getElementById('txtCountry').value)){
		$.msgBox({
		    title:"<message:message code='country' javaScriptEscape='true' />",
		    content:"<message:message code='alertPleaseEnterValueForCountry' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() {document.getElementById('txtCountry').focus();}
		});
		return false;
	} 
	if(!stringHasValue(document.getElementById('txtLeBook').value)){
		$.msgBox({
		    title:"<message:message code='leBook' javaScriptEscape='true' />",
		    content:"<message:message code='alertPleaseEnterValueForLEBook' javaScriptEscape='true' /> DDDD",
		    type:"error",
		    afterClose: function() {document.getElementById('txtLeBook').focus();}
		});
		return false;
	}
/* 	var screenLeBook = document.getElementById('txtLeBook').value;
	if(isLeBookExistInUpdateRestList(screenLeBook) == false){
		$.msgBox({
			title:"<message:message code='leBook' javaScriptEscape='true' />",
		    content:"<message:message code='alertThisVisionAccountIsRestrictedtoBelowSetOffLEBooks' javaScriptEscape='true' />"+" \n "+varUpdateRestrictLeBookWithoutQuote,
		    type:"error",
		    afterClose: function() { document.getElementById('txtLeBook').focus(); }
		});
		return false;
	} */
	var flag = false;
		array= new Array();
	var intCount = document.frmDataAcq.htxtoffset.value;
	for (intidx=0 ; intidx < intCount ; intidx++){
		if(document.getElementById("chk"+intidx).checked){
			flag = true;
			if(!fnDoValidate(intidx)){return false;};
			if(!fnValidateDynamicScreens(operation, pVerification,  currentMaker, 'lstDataAcqStatus'+ intidx, "lstRecordIndicator"+ intidx, "htxtdatabasestatus"+ intidx, "txtMaker"+ intidx)){return false;};
		}
		array.push(document.getElementById("txtTemplateName"+intidx).value);
	}
/* 	for(var i=0;i<array.length;i++){
		for(var j=i+1;j<array.length;j++){
			if(array[i]==array[j]){
				$.msgBox({
				    title:"<message:message code='leBook' javaScriptEscape='true' />",
				    content:"<message:message code='alertPleaseEnterValuefor' javaScriptEscape='true' /> <message:message code='leBook' javaScriptEscape='true' />",
				    type:"error"
				});		
				return false;
			}
		}
	} */	
	if(flag == false){
		$.msgBox({
			title:"<message:message code='error' javaScriptEscape='true' />",
		    content:"<message:message code='alertatleastonerow' javaScriptEscape='true' />",
		    type:"error"
		});
		return false;
	}
	return true;
}

function fnDoValidate(intidx){
    if (!stringHasValue(document.getElementById('txtTemplateName'+ intidx).value)){
		$.msgBox({
		    title:"<message:message code='templateName' javaScriptEscape='true' />",
		    content:"<message:message code='alertPleaseSelectValueFor' javaScriptEscape='true' /> <message:message code='templateName' javaScriptEscape='true' /> ",
		    type:"error",
		    afterClose: function() { document.getElementById("txtTemplateName"+ intidx).focus(); }
		});		
		return false;
    }
    /*  if (!stringHasValue(document.getElementById('txtTemplateDesc'+ intidx).value)){
		$.msgBox({
		    title:"<message:message code='description' javaScriptEscape='true' />",
		    content:"<message:message code='alertDescription' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('txtTemplateDesc'+ intidx).focus(); }
		});		
		return false;
    }  */
     if(!stringHasValue(document.getElementById('txtSubAdfNumber'+ intidx).value)){
		$.msgBox({
			title:"<message:message code='subAdfNumber' javaScriptEscape='true' />",
		    content:"<message:message code='alertPleaseSelectValueFor' javaScriptEscape='true' /> <message:message code='subAdfNumber' javaScriptEscape='true' /> ",
		    type:"error",
		    afterClose: function() { document.getElementById('txtSubAdfNumber'+ intidx).focus(); }
		});
		return false;
	 }
	 if((document.getElementById('lstFrequencyProcess'+ intidx).value =='-1')){
		$.msgBox({
			title:"<message:message code='processFrequency' javaScriptEscape='true' />",
		    content:"<message:message code='alertPleaseSelectValuefor' javaScriptEscape='true' /> <message:message code='processFrequency' javaScriptEscape='true' /> ",
		    type:"error",
		    afterClose: function() { 
			    $('#lstFrequencyProcess'+ intidx).chosen().trigger("liszt:activate");
			    document.getElementById('lstFrequencyProcess'+ intidx).focus(); }
		});
		return false;
	}
	 if((document.getElementById('chkmandatoryFlag'+ intidx).value =='-1')){
			$.msgBox({
				title:"<message:message code='mandatory' javaScriptEscape='true' />",
			    content:"<message:message code='alertPleaseSelectValuefor' javaScriptEscape='true' /> <message:message code='mandatory' javaScriptEscape='true' /> Flag ",
			    type:"error",
			    afterClose: function() { 
				    $('#chkmandatoryFlag'+ intidx).chosen().trigger("liszt:activate");
				    document.getElementById('chkmandatoryFlag'+ intidx).focus(); }
			});
			return false;
		}
    if(!stringHasValue(document.getElementById('txtFilePattern'+ intidx).value)){
		$.msgBox({
			title:"<message:message code='filePattern' javaScriptEscape='true' />",
		    content:"<message:message code='alertPleaseEnterValuefor' javaScriptEscape='true' /> <message:message code='filePattern' javaScriptEscape='true' /> ",
		    type:"error",
		    afterClose: function() {
		    $( '#imgFilePattern'+intidx+'').trigger( "click" ); 
		    document.getElementById('txtDetailPop').focus(); }
		});
		return false;
	 }
     if(stringHasValue(document.getElementById('txtExcelTemplateId'+ intidx).value) && !stringHasValue(document.getElementById('txtExcelFilePattern'+ intidx).value)){
		$.msgBox({
			title:"<message:message code='excelFilePattern' javaScriptEscape='true' />",
		    content:"<message:message code='alertPleaseEnterValuefor' javaScriptEscape='true' /> <message:message code='excelFilePattern' javaScriptEscape='true' /> ",
		    type:"error",
		    afterClose: function() { 
		    $( '#imgFilePattern'+intidx+'').trigger( "click" );
		    document.getElementById('txtExcelTempPop').focus(); }
		});
		return false;
	 }  
	 if(document.getElementById('lstAcquisitionProcessType'+ intidx).value =='-1'){
		$.msgBox({
			title:"<message:message code='acquisitionProcessType' javaScriptEscape='true' />",
		    content:"<message:message code='alertPleaseSelectValuefor' javaScriptEscape='true' /> <message:message code='acquisitionProcessType' javaScriptEscape='true' /> ",
		    type:"error",
		    afterClose: function() { 
			    $('#lstAcquisitionProcessType'+ intidx).chosen().trigger("liszt:activate");
			    document.getElementById('lstAcquisitionProcessType'+ intidx).focus(); }
		});
		return false;
	 }
	 if(!stringHasValue(document.getElementById('lstConnectivityType'+ intidx).value) ||(document.getElementById('lstConnectivityType'+ intidx).value =='-1')){
		$.msgBox({
			title:"<message:message code='serverType' javaScriptEscape='true' />",
		    content:"<message:message code='alertPleaseSelectValuefor' javaScriptEscape='true' /> <message:message code='serverType' javaScriptEscape='true' /> ",
		    type:"error",
		    afterClose: function() { 
		        $( '#imgConnectivityDetails'+intidx+'').trigger( "click" );
			    $('#lstConnectivityPop').chosen().trigger("liszt:activate");
			    document.getElementById('lstConnectivityPop').focus(); }
		});
		return false;
	}
	if(!stringHasValue(document.getElementById('txtConnectivityDetails'+ intidx).value)){
		$.msgBox({
			title:"<message:message code='serverdetail' javaScriptEscape='true' />",
		    content:"<message:message code='alertPleaseEnterValuefor' javaScriptEscape='true' /> <message:message code='serverdetail' javaScriptEscape='true' /> ",
		    type:"error",
		    afterClose: function() { 
		    $( '#imgConnectivityDetails'+intidx+'').trigger( "click" );
		    document.getElementById('txtConnectDetPop').focus(); }
		});
		return false;
	}
	if(!stringHasValue(document.getElementById('lstDatabaseType'+ intidx).value) || (document.getElementById('lstDatabaseType'+ intidx).value =='-1')){
		$.msgBox({
			title:"<message:message code='databaseType' javaScriptEscape='true' />",
		    content:"<message:message code='alertPleaseSelectValuefor' javaScriptEscape='true' /> <message:message code='databaseType' javaScriptEscape='true' /> ",
		    type:"error",
		    afterClose: function() { 
		        $( '#imgConnectivityDetails'+intidx+'').trigger( "click" );
			    $('#lstdataTypePop').chosen().trigger("liszt:activate");
			    document.getElementById('lstdataTypePop').focus(); }
		});
		return false;
	}
	if((document.getElementById('lstDatabaseType'+ intidx).value !='-1')&&!stringHasValue(document.getElementById('txtDatabaseConnectivityDetails'+ intidx).value)){
		$.msgBox({
			title:"<message:message code='databaseConnectivityDetails' javaScriptEscape='true' />",
		    content:"<message:message code='alertPleaseEnterValuefor' javaScriptEscape='true' /> <message:message code='databaseConnectivityDetails' javaScriptEscape='true' /> ",
		    type:"error",
		    afterClose: function() { 
		    $( '#imgConnectivityDetails'+intidx+'').trigger( "click" );
		    document.getElementById('txtDataDetPop').focus(); }
		});
		return false;
	}  
	if(!stringHasValue(document.getElementById('lstPreactivityScriptType'+ intidx).value) || document.getElementById('lstPreactivityScriptType'+ intidx).value =='-1'){
		$.msgBox({
			title:"<message:message code='preactivityScriptType' javaScriptEscape='true' />",
		    content:"<message:message code='alertPleaseSelectValuefor' javaScriptEscape='true' /> <message:message code='preactivityScriptType' javaScriptEscape='true' /> ",
		    type:"error",
		    afterClose: function() { 
		   		$( '#imgScriptsDetails'+intidx+'').trigger( "click" );
		    	$('#lstPreactTypePop').chosen().trigger("liszt:activate"); 
			    document.getElementById('lstPreactTypePop').focus(); }
		});
		return false;
	}
	if((document.getElementById('lstPreactivityScriptType'+ intidx).value !='-1') && !stringHasValue(document.getElementById('txtPreactivityScripts'+ intidx).value)){
		if((document.getElementById('lstPreactivityScriptType'+ intidx).value !='NONE')){
			$.msgBox({
				title:"<message:message code='preactivityScripts' javaScriptEscape='true' />",
			    content:"<message:message code='alertPleaseEnterValuefor' javaScriptEscape='true' /> <message:message code='preactivityScripts' javaScriptEscape='true' /> ",
			    type:"error",
			    afterClose: function() { 
			    $( '#imgScriptsDetails'+intidx+'').trigger( "click" );
			    document.getElementById('txtPreactDetPop').focus(); }
			});
			return false;
		}
	}  	
	if(!stringHasValue(document.getElementById('lstreadinessScriptType'+ intidx).value) || (document.getElementById('lstreadinessScriptType'+ intidx).value =='-1')){
		$.msgBox({
			title:"<message:message code='readinessScriptsType' javaScriptEscape='true' />",
		    content:"<message:message code='alertPleaseSelectValuefor' javaScriptEscape='true' /> <message:message code='readinessScriptsType' javaScriptEscape='true' /> ",
		    type:"error",
		    afterClose: function() {
		        $( '#imgScriptsDetails'+intidx+'').trigger( "click" ); 
			    $('#lstReadTypePop').chosen().trigger("liszt:activate");
			    document.getElementById('lstReadTypePop').focus(); }
		});
		return false;
	}
	if((document.getElementById('lstreadinessScriptType'+ intidx).value !='-1') && !stringHasValue(document.getElementById('txtAcquisitionReadinessScripts'+ intidx).value)){
		if((document.getElementById('lstreadinessScriptType'+ intidx).value !='NONE')){
			$.msgBox({
				title:"<message:message code='acquisitionReadinessScripts' javaScriptEscape='true' />",
			    content:"<message:message code='alertPleaseEnterValuefor' javaScriptEscape='true' /> <message:message code='acquisitionReadinessScripts' javaScriptEscape='true' /> ",
			    type:"error",
			    afterClose: function() { 
			    $( '#imgScriptsDetails'+intidx+'').trigger( "click" );
			    document.getElementById('txtReadDetPop').focus(); }
			});
			return false;
		  }
	    }	
	 if(!stringHasValue(document.getElementById('lstSourceScriptType'+ intidx).value)||(document.getElementById('lstSourceScriptType'+ intidx).value =='-1')){
		$.msgBox({
			title:"<message:message code='sourceScriptType' javaScriptEscape='true' />",
		    content:"<message:message code='alertPleaseSelectValuefor' javaScriptEscape='true' /> <message:message code='sourceScriptType' javaScriptEscape='true' /> ",
		    type:"error",
		    afterClose: function() {
		        $( '#imgScriptsDetails'+intidx+'').trigger( "click" );
			    $('#lstsourceTypePop').chosen().trigger("liszt:activate");
			    document.getElementById('lstsourceTypePop').focus(); }
		});
		return false;
	}
	if((document.getElementById('lstSourceScriptType'+intidx).value !='-1') && !stringHasValue(document.getElementById('txtSourceServerScript'+intidx).value)){
		if((document.getElementById('lstSourceScriptType'+intidx).value !='NONE')){
			$.msgBox({
				title:"<message:message code='sourceServerScript' javaScriptEscape='true' />",
			    content:"<message:message code='alertPleaseEnterValuefor' javaScriptEscape='true' /> <message:message code='sourceServerScript' javaScriptEscape='true' /> ",
			    type:"error",
			    afterClose: function() { 
			    $( '#imgScriptsDetails'+intidx+'').trigger( "click" );
			    document.getElementById('txtsourceDetPop').focus(); 
			    }
			});
			return false;
		}
	}
	if(!stringHasValue(document.getElementById('lstTargetScriptType'+ intidx).value)||(document.getElementById('lstTargetScriptType'+ intidx).value =='-1')){
		$.msgBox({
			title:"<message:message code='targetScriptType' javaScriptEscape='true' />",
		    content:"<message:message code='alertPleaseSelectValuefor' javaScriptEscape='true' /> <message:message code='targetScriptType' javaScriptEscape='true' /> ",
		    type:"error",
		    afterClose: function() { 
		        $( '#imgScriptsDetails'+intidx+'').trigger( "click" );
			    $('#lsttargetTypePop').chosen().trigger("liszt:activate");
			    document.getElementById('lsttargetTypePop').focus(); }
		});
		return false;
	}
	if((document.getElementById('lstTargetScriptType'+ intidx).value !='-1') && !stringHasValue(document.getElementById('txtTargetServerScript'+ intidx).value)){
		if((document.getElementById('lstTargetScriptType'+ intidx).value !='NONE')){
			$.msgBox({
				title:"<message:message code='targetServerScript' javaScriptEscape='true' />",
			    content:"<message:message code='alertPleaseEnterValuefor' javaScriptEscape='true' /> <message:message code='targetServerScript' javaScriptEscape='true' /> ",
			    type:"error",
			    afterClose: function() { 
			    $( '#imgScriptsDetails'+intidx+'').trigger( "click" );
			    document.getElementById('txttargetDetPop').focus(); 
			    }
			});
			return false;
		}
	}
	if(!stringHasValue(document.getElementById('lstIntegrityScriptType'+ intidx).value)||(document.getElementById('lstIntegrityScriptType'+ intidx).value =='-1')){
		$.msgBox({
			title:"<message:message code='integrityscripttype' javaScriptEscape='true' />",
		    content:"<message:message code='alertPleaseSelectValuefor' javaScriptEscape='true' /> <message:message code='integrityscripttype' javaScriptEscape='true' /> ",
		    type:"error",
		    afterClose: function() {
		        $( '#imgScriptsDetails'+intidx+'').trigger( "click" );
			    $('#lstintegrityPop').chosen().trigger("liszt:activate");
			    document.getElementById('lstintegrityPop').focus(); }
		});
		return false;
	}
	if((document.getElementById('lstIntegrityScriptType'+ intidx).value !='-1') && !stringHasValue(document.getElementById('txtIntegrityScriptName'+ intidx).value)){
		if((document.getElementById('lstIntegrityScriptType'+ intidx).value !='NONE')){
			$.msgBox({
				title:"<message:message code='integrityScriptName' javaScriptEscape='true' />",
			    content:"<message:message code='alertPleaseEnterValuefor' javaScriptEscape='true' /> <message:message code='integrityScriptName' javaScriptEscape='true' /> ",
			    type:"error",
			    afterClose: function() { 
			    $( '#imgScriptsDetails'+intidx+'').trigger( "click" );
			    document.getElementById('txtintegrityDetPop').focus(); 
			    }
			});
			return false;
		}
	}
	if(document.getElementById("chkdebugMode"+ intidx).checked){
		document.getElementById("chkdebugMode"+ intidx).value="Y";
	}else{
		document.getElementById("chkdebugMode"+ intidx).value="N";
	}
	if(document.getElementById('lstDataAcqStatus'+ intidx).value =='-1'){
		document.getElementById('lstDataAcqStatus'+ intidx).value = '0';
		$('#lstDataAcqStatus'+ intidx).trigger("liszt:updated");
	}
    return true;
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
			$('#gridtableID > tbody').append('<tr id="trRowId'+intIndex+'" class="'+cls+'"><td align="center">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="center">&nbsp;</td><td align="left">&nbsp;</td><td align="center">&nbsp;</td><td align="left">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td></tr>');
        }
    }
}
function addControls(intIndex,enableA,enableAdd){
    var strInnerHtml = "";
	var tableObj = document.getElementById('gridtableID');
	var e1  =  document.createElement('tr');
    var td1 =  document.createElement('td');
    var td2 =  document.createElement('td');
    var td3 =  document.createElement('td');
    var td4 =  document.createElement('td');
    var td5 =  document.createElement('td');
    var td6 =  document.createElement('td');
    var td7 =  document.createElement('td');
    var td8 =  document.createElement('td');
    var td9 =  document.createElement('td');
    var td10 = document.createElement('td');
    var td11 = document.createElement('td');
    var td12 = document.createElement('td');
    var td13 = document.createElement('td');
    var td14 = document.createElement('td');
    var td15 = document.createElement('td');
    var td16 = document.createElement('td');
    var td17 = document.createElement('td');
    var td18 = document.createElement('td');
    
    var td19 = document.createElement('td');
    var td20 = document.createElement('td');
    var td21 = document.createElement('td');
    var td22 = document.createElement('td');
    //e1.setAttribute('onClick', "fnRowClick("+ intIndex + ")");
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
    td6.align='left';
    td7.align='center';
    td8.align='left';
    td9.align='center';  
    td10.align='left';
    td11.align='center';
    td12.align='center';
    td13.align='center';
    td14.align='center';
    td15.align='left';
    td16.align='left';
    td17.align='center';
    td18.align='left';
    td19.align='center';
    td20.align='center';
    td21.align='center';
    td22.align='center';
    
    td1.innerHTML="<input class='checkbox' type=checkbox name='chk" + intIndex + "' id='chk" + intIndex + "' >";     
    strInnerHtml = "<input class='x-form-text x-form-field' type='text' name='txtTemplateName"+ intIndex + "' id='txtTemplateName"+ intIndex + "' value='' style='width:78%;text-transform :uppercase;' maxlength=45 onkeyup='return fnEnterAlphaNumber(event, this);' onkeypress='return fnEnterAlphaNumber(event, this);' onBlur='fnEnterAlphaNumber(event, this);fnChangedRecord("+ intIndex +");'>"
    strInnerHtml = strInnerHtml +"<input  type='hidden' class='x-form-text x-form-field' name='txtTemplateDesc"+ intIndex + "' id='txtTemplateDesc"+ intIndex + "' />";
	strInnerHtml = strInnerHtml +"<img src='images/nav_screen_23.png' class='magimg' id='imgTemplateName"+intIndex+"' onClick=\"fnTemplateName('txtTemplateName"+ intIndex + "','txtTemplateDesc" + intIndex + "', '<message:message code='templateName'/>')\" style='cursor:pointer;' />";
    td2.innerHTML =strInnerHtml
    
    strInnerHtml = "<input class='x-form-text x-form-field' type='text' name='txtMajorBuild"+ intIndex + "' id='txtMajorBuild"+ intIndex + "' value='' style='width:78%;text-transform :uppercase;' maxlength=20 onkeyup='return fnEnterAlphaNumber(event, this);' onkeypress='return fnEnterAlphaNumber(event, this);' onBlur='fnEnterAlphaNumber(event, this);fnChangedRecord("+ intIndex +");'>"
    td3.innerHTML =strInnerHtml
    
    td4.innerHTML="<input class='x-form-text x-form-field' type='text' name='txtSubAdfNumber"+ intIndex + "' id='txtSubAdfNumber"+ intIndex + "' value='' style='width:89%; height:19px;' size=150 maxlength=2  onkeypress='return blockNonNumbers(this, event, false, false);' onblur='fnOnlyInt(event, this);fnChangedRecord("+ intIndex +");'>";
    
    td5.innerHTML="<input class='x-form-text x-form-field' type='text' name='txtProcessSequence"+ intIndex + "' id='txtProcessSequence"+ intIndex + "' value='' style='width:89%;' maxlength=3  onkeypress='return blockNonNumbers(this, event, false, false);' onblur='fnOnlyInt(event, this);fnChangedRecord("+ intIndex +");'>";
     strInnerHtml = "<select class='chosen-select' name='lstFrequencyProcess"+ intIndex + "'  id='lstFrequencyProcess"+ intIndex + "' onChange=\"fnChangedRecord('"+ intIndex +"',this);\" size=1>";
     strInnerHtml = strInnerHtml + " <option value='-1'><message:message code='select'/></option>";
		     <% for (int intidx = 0; intidx < freProArrayC.size(); intidx++){%>
		    	<%AlphaSubTabVb frAlphaTab = (AlphaSubTabVb) freProArrayC.get(intidx);%>
			    	strInnerHtml = strInnerHtml + "<option value = '<%=frAlphaTab.getAlphaSubTab()%>' ><%=frAlphaTab.getDescription()%></option>";
		     <%}%> 
    strInnerHtml=strInnerHtml + " </select>";
    td6.innerHTML=strInnerHtml
    
    td7.innerHTML="<input class='x-form-text x-form-field dateLastExtraction' type='text' name='txtDateLastExtraction"+ intIndex + "' id='txtDateLastExtraction"+ intIndex + "' onblur='fnChangedRecord("+ intIndex +")' value='' style='width:88%;' maxlength=12 >";
    strInnerHtml = "<select  class='chosen-select'  name='chkmandatoryFlag"+ intIndex + "' id='chkmandatoryFlag"+ intIndex + "' onChange=\"fnChangedRecord('"+ intIndex +"',this);\" size=1>";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code='select' /></option>";
    <% for (int intidx = 0; intidx < manadatoryArray.size(); intidx++){%>
    	<%AlphaSubTabVb frAlphaTab = (AlphaSubTabVb) manadatoryArray.get(intidx);%>
	    	strInnerHtml = strInnerHtml + "<option value = '<%=frAlphaTab.getAlphaSubTab()%>' ><%=frAlphaTab.getDescription()%></option>";
     <%}%>
    strInnerHtml = strInnerHtml + " </select>";
    td8.innerHTML= strInnerHtml;
    
    strInnerHtml = "<select class='chosen-select'  name='lstTemplateControlStatus"+ intIndex + "'  id='lstTemplateControlStatus"+ intIndex + "'onChange=\"fnChangedRecord('"+ intIndex +"',this);\" size=1>";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code='select'/></option>";
            <% for (int intidx = 0; intidx < templateControlStatusAtArray.size(); intidx++){%>
    	        <%AlphaSubTabVb frAlphaTab = (AlphaSubTabVb) templateControlStatusAtArray.get(intidx);%>
	    	     strInnerHtml = strInnerHtml + "<option value = '<%=frAlphaTab.getAlphaSubTab()%>' ><%=frAlphaTab.getDescription()%></option>";
           <%}%> 
    strInnerHtml=strInnerHtml + " </select>";
    td9.innerHTML=strInnerHtml
    
    strInnerHtml= "<input  type='hidden' name='txtFilePattern"+ intIndex + "' id='txtFilePattern"+ intIndex + "' value='' />";
    strInnerHtml=strInnerHtml+"<input  type='hidden' name='txtExcelFilePattern"+ intIndex + "' id='txtExcelFilePattern"+ intIndex + "' value='' />";
    strInnerHtml=strInnerHtml+"<input  type='hidden' name='txtExcelTemplateId"+ intIndex + "' id='txtExcelTemplateId"+ intIndex + "' value='' />";
    strInnerHtml= strInnerHtml +"<img src='images/logdetails.gif' class='magimg' id='imgFilePattern"+intIndex+"' onClick=\"fnOpenPopUp('txtFilePattern"+ intIndex + "','txtExcelFilePattern"+ intIndex + "','txtExcelTemplateId"+ intIndex + "','"+intIndex+"')\" style='cursor:pointer; height:15px;text-align:center' >";
    td10.innerHTML=strInnerHtml;
    
    strInnerHtml = "<select class='chosen-select' style='width:100%' name='lstAcquisitionProcessType"+ intIndex + "'  id='lstAcquisitionProcessType"+ intIndex + "' onChange=\"fnChangedRecord('"+ intIndex +"',this);\" size=1>";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code='select'/></option>";
    <% for (int intidx = 0; intidx < acqProTypeArrayC.size(); intidx++){%>
    	<%AlphaSubTabVb frAlphaTab = (AlphaSubTabVb) acqProTypeArrayC.get(intidx);%>
	    	strInnerHtml = strInnerHtml + "<option value = '<%=frAlphaTab.getAlphaSubTab()%>' ><%=frAlphaTab.getDescription()%></option>";
     <%}%>
    strInnerHtml = strInnerHtml + " </select>";
    td11.innerHTML=strInnerHtml
    
    strInnerHtml= "<input  type='hidden' name='lstConnectivityType"+ intIndex + "' id='lstConnectivityType"+ intIndex + "' value='' />";
    strInnerHtml=strInnerHtml+"<input  type='hidden' name='txtConnectivityDetails"+ intIndex + "' id='txtConnectivityDetails"+ intIndex + "' value='' />";
    strInnerHtml=strInnerHtml+"<input  type='hidden' name='lstDatabaseType"+ intIndex + "' id='lstDatabaseType"+ intIndex + "' value='' />";
    strInnerHtml=strInnerHtml+"<input  type='hidden' name='txtDatabaseConnectivityDetails"+ intIndex + "' id='txtDatabaseConnectivityDetails"+ intIndex + "' value='' />";
    strInnerHtml=strInnerHtml+"<input  type='hidden' name='chkaccessPermission"+ intIndex + "' id='chkaccessPermission"+ intIndex + "' value='' />";
    strInnerHtml=strInnerHtml+"<input  type='hidden' name='txtServerFolderDetails"+ intIndex + "' id='txtServerFolderDetails"+ intIndex + "' value='' />";
    strInnerHtml=strInnerHtml+"<input  type='hidden' name='txtAdfstartDay"+ intIndex + "' id='txtAdfstartDay"+ intIndex + "' value='' />";
    strInnerHtml=strInnerHtml+"<input  type='hidden' name='txtAdfStartTime"+ intIndex + "' id='txtAdfStartTime"+ intIndex + "' value='' />";
    strInnerHtml=strInnerHtml+"<input  type='hidden' name='txtAdfEndday"+ intIndex + "' id='txtAdfEndday"+ intIndex + "' value='' />";
    strInnerHtml=strInnerHtml+"<input  type='hidden' name='txtAdfEndTime"+ intIndex + "' id='txtAdfEndTime"+ intIndex + "' value='' />";
    strInnerHtml=strInnerHtml+"<img src='images/logdetails.gif' class='magimg' id='imgConnectivityDetails"+intIndex+"' onClick=\"fnConnectPopUp('lstConnectivityType"+ intIndex + "','txtConnectivityDetails"+ intIndex + "','lstDatabaseType"+ intIndex + "','txtDatabaseConnectivityDetails"+ intIndex + "','chkaccessPermission"+ intIndex + "','txtServerFolderDetails"+ intIndex + "','txtAdfstartDay"+ intIndex + "','txtAdfStartTime"+ intIndex + "','txtAdfEndday"+ intIndex + "','txtAdfEndTime"+ intIndex + "','"+intIndex+"')\" style='cursor:pointer; height:15px;text-align:center' >";
    td12.innerHTML=strInnerHtml
    
    strInnerHtml= "<input  type='hidden' name='lstPreactivityScriptType"+ intIndex + "' id='lstPreactivityScriptType"+ intIndex + "' value='' />";
    strInnerHtml=strInnerHtml+"<input  type='hidden' name='txtPreactivityScripts"+ intIndex + "' id='txtPreactivityScripts"+ intIndex + "' value='' />";
    strInnerHtml=strInnerHtml+"<input  type='hidden' name='lstreadinessScriptType"+ intIndex + "' id='lstreadinessScriptType"+ intIndex + "' value='' />";
    strInnerHtml=strInnerHtml+"<input  type='hidden' name='txtAcquisitionReadinessScripts"+ intIndex + "' id='txtAcquisitionReadinessScripts"+ intIndex + "' value='' />";
    strInnerHtml=strInnerHtml+"<input  type='hidden' name='lstSourceScriptType"+ intIndex + "' id='lstSourceScriptType"+ intIndex + "' value='' />";
    strInnerHtml=strInnerHtml+"<input  type='hidden' name='txtSourceServerScript"+ intIndex + "' id='txtSourceServerScript"+ intIndex + "' value='' />";
    strInnerHtml=strInnerHtml+"<input  type='hidden' name='lstTargetScriptType"+ intIndex + "' id='lstTargetScriptType"+ intIndex + "' value='' />";
    strInnerHtml=strInnerHtml+"<input  type='hidden' name='txtTargetServerScript"+ intIndex + "' id='txtTargetServerScript"+ intIndex + "' value='' />";
    strInnerHtml=strInnerHtml+"<input  type='hidden' name='lstIntegrityScriptType"+ intIndex + "' id='lstIntegrityScriptType"+ intIndex + "' value='' />";
    strInnerHtml=strInnerHtml+"<input  type='hidden' name='txtIntegrityScriptName"+ intIndex + "' id='txtIntegrityScriptName"+ intIndex + "' value='' />";
    strInnerHtml=strInnerHtml+"<img src='images/logdetails.gif' class='magimg' id='imgScriptsDetails"+intIndex+"' onClick=\"fnScriptsPopUp('lstPreactivityScriptType"+ intIndex + "','txtPreactivityScripts"+ intIndex + "','lstreadinessScriptType"+ intIndex + "','txtAcquisitionReadinessScripts"+ intIndex + "','lstSourceScriptType"+ intIndex + "','txtSourceServerScript"+ intIndex + "','lstTargetScriptType"+ intIndex + "','txtTargetServerScript"+ intIndex + "','lstIntegrityScriptType"+ intIndex + "','txtIntegrityScriptName"+ intIndex + "','"+intIndex+"')\" style='cursor:pointer; height:15px;text-align:center' >";
    td13.innerHTML=strInnerHtml
    
    td14.innerHTML="<input class=checkbox type=checkbox name='chkdebugMode" + intIndex + "' id='chkdebugMode" + intIndex + "' onblur ='fnChangedRecord("+ intIndex +")' >";
    
    strInnerHtml = "<select  class='chosen-select'  name='lstRttNextIntervalType"+ intIndex + "' id='lstRttNextIntervalType"+ intIndex + "' onChange=\"fnChangedRecord('"+ intIndex +"',this);\" size=1>";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code='select' /></option>";
    <% for (int intidx = 0; intidx < rttNextIntervalTypeArrayC.size(); intidx++){%>
    	<%AlphaSubTabVb frNumTab = (AlphaSubTabVb) rttNextIntervalTypeArrayC.get(intidx);%>
	    	strInnerHtml = strInnerHtml + "<option value = '<%=frNumTab.getAlphaSubTab()%>' ><%=frNumTab.getDescription()%></option>";
     <%}%>
    strInnerHtml = strInnerHtml + " </select>";
    td15.innerHTML= strInnerHtml;
    
    td16.innerHTML="<input class='x-form-text x-form-field' type='text' name='txtRttEveryXMins"+ intIndex + "' id='txtRttEveryXMins"+ intIndex + "' value='' style='width:89%; height:19px;' size=150 maxlength=4  onkeypress='return blockNonNumbers(this, event, false, false);' onblur='fnOnlyInt(event, this);fnChangedRecord("+ intIndex +");'>";
    
    td17.innerHTML="<input class=checkbox type=checkbox name='txtBuildRunFlag" + intIndex + "' id='txtBuildRunFlag" + intIndex + "' onblur ='fnChangedRecord("+ intIndex +")' >";
    
    strInnerHtml = "<select class='chosen-select'  name='lstTemplateControlStatus"+ intIndex + "'  id='lstTemplateControlStatus"+ intIndex + "' onblur='fnChangedRecord("+ intIndex +")'>";
    strInnerHtml = "<select class='chosen-select' style='width:100%' name='lstDataAcqStatus"+ intIndex + "'  id='lstDataAcqStatus"+ intIndex + "' onChange=\"fnChangedRecord('"+ intIndex +"',this);\" size=1>";
         strInnerHtml = strInnerHtml + " <option value='-1'><message:message code='select' /></option>";
         <% for (int intidx = 0; intidx < statusArrayC.size(); intidx++){%>
    	<%NumSubTabVb frNumTab = (NumSubTabVb) statusArrayC.get(intidx);%>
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
    td18.innerHTML= strInnerHtml;
    
    strInnerHtml = "<select  class='chosen-select'  name='lstRecordIndicator"+ intIndex + "' id='lstRecordIndicator"+ intIndex + "' onChange=\"fnChangedRecord('"+ intIndex +"',this);\" size=1>";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code='select' /></option>";
    <% for (int intidx = 0; intidx < recordIArrayC.size(); intidx++){%>
    	<%NumSubTabVb frNumTab = (NumSubTabVb) recordIArrayC.get(intidx);%>
	    	strInnerHtml = strInnerHtml + "<option value = '<%=frNumTab.getNumSubTab()%>' ><%=frNumTab.getDescription()%></option>";
     <%}%>
    strInnerHtml = strInnerHtml + " </select>";
    td19.innerHTML= strInnerHtml;
    
    
    td20.innerHTML= "<label type=text style='text-align:center;color:#000;' name='txtMaker" + intIndex + "' id='txtMaker" + intIndex + "'/>";
    
    td21.innerHTML= "<label type=text style='text-align:center;color:#000;' name='txtVerifier" + intIndex + "' id='txtVerifier" + intIndex + "' />";
    if(enableA == true || enableA =="true"){
		td22.innerHTML=" <a  onClick='javascript:fnReviewView("+intIndex+");fnRevDrag();' style='cursor:hand;color:#4D6096;' href='#' name='Review"+intIndex+"'><message:message code='view' /></a>"; 
	}else{
    	td22.innerHTML= " <a  style='color: gray;'><message:message code='view' /></a>";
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
	e1.appendChild(td17);
	e1.appendChild(td18);
	
	e1.appendChild(td19);
	e1.appendChild(td20);
	e1.appendChild(td21);
	e1.appendChild(td22);
	
	if(intIndex==0){
		tableObj.getElementsByTagName('tbody')[0].appendChild(e1);
	}else{
		if($('#gridtableID > tbody > tr#trRowId'+intIndex+'').length > 0){
		/* $('#trRowId'+intIndex+'').attr('onClick', "fnRowClick("+ intIndex + ")"); */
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
			$('#gridtableID > tbody > tr#trRowId'+intIndex+'').append(td13);
			$('#gridtableID > tbody > tr#trRowId'+intIndex+'').append(td14);
			$('#gridtableID > tbody > tr#trRowId'+intIndex+'').append(td15);
			$('#gridtableID > tbody > tr#trRowId'+intIndex+'').append(td16);
			$('#gridtableID > tbody > tr#trRowId'+intIndex+'').append(td17);
			$('#gridtableID > tbody > tr#trRowId'+intIndex+'').append(td18);
			
			$('#gridtableID > tbody > tr#trRowId'+intIndex+'').append(td19);
			$('#gridtableID > tbody > tr#trRowId'+intIndex+'').append(td20);
			$('#gridtableID > tbody > tr#trRowId'+intIndex+'').append(td21);
			$('#gridtableID > tbody > tr#trRowId'+intIndex+'').append(td22);
		}else{
			tableObj.getElementsByTagName('tbody')[0].appendChild(e1);
	}
 }
}
 function fnExtraRecAdder(Obj){
    elename = '';
	var intidx = 0
	var check = 0;
	var intCount = document.frmDataAcq.htxtoffset.value;
	for (intidx=intCount-1 ; intidx < intCount ; intidx++){
		check = 0;
		if(!fnDoValidate(intidx)){return false;};
	}
	intidx = intidx + 1;
	addControls(intidx-1,false,true);
	document.frmDataAcq.htxtoffset.value = intidx;
	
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
    $('.dateLastExtraction').datepick(); 
}
function fnCheckAll(chkAllName){
	var eles =document.getElementsByTagName('input');
	var flag=false;
		for(var i=0;i<eles.length;i++){
		if(eles[i].type != 'checkbox' || eles[i].name.substr(0,3) !='chk' || eles[i].name == 'chkAll' ){
				continue;
		}
		else if(eles[i].name.substr(0,4) !='chkm' && eles[i].name.substr(0,4) !='chkd')
			eles[i].checked=document.getElementById(chkAllName).checked;
	} 
	var tottalRowCount =document.frmDataAcq.htxtoffset.value;
	for(var idx=0; idx < tottalRowCount; idx++){
		/* fnRowClick(idx); */
	} 		
}  
function navPage1(d){
	var index = parseInt(document.getElementById("txtInternalStatus").value);
	if(index == 0)
		index = index + 1;
	index +=d;
	refreshDataProvider1(index);	
}
function refreshDataProvider1(start){
	disableKeyFields(false);
	document.getElementById("isPagination").value = "true";
	document.getElementById("txtCurrentPage").value = start;
	document.getElementById("txtInternalStatus").value = start;
	fnSubmitForm("queryDataAcquisitionDynamic.html","frmDataAcq");
}
function enableFormItems(booleanValue){
	var limit = document.frmDataAcq.elements.length;
	for (i=0;i<limit;i++) {
		document.frmDataAcq.elements[i].disabled = booleanValue;
	}
	var intCount = document.frmDataAcq.htxtoffset.value;
}
$(document).ready(function(){
	var cenH=$('#center').parent().height();
	var mvH=0;
	var pagH=0;
	var disTabH=0;
	var tabH=0;
	var actH=0;
	setTimeout(function () { 	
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
	 if(pagH !="0"){
		pagH =pagH +40;
	} 
		
	var dataH=cenH - (tabH + pagH + mvH + disTabH); 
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
		"sScrollX": "160%",
	    "sScrollXInner":"175%",
	    scrollX:        true,
        scrollCollapse: true,
        paging:         false,
        fixedColumns:   true,
        "columns": [
                 { width: "2%"  },
                 { width: "4%" },
                 { width: "5%" },
                 { width: "5%" },
                 { width: "5%" },
                 { width: "5%" },
                 { width: "8%" },                  
                 { width: "11%"},
                 { width: "4%" },
                 { width: "5%" },
                 { width: "5%" },
                 { width: "3%" },
                 { width: "3%" },
                 { width: "3%" },
                 { width: "5%" },
                 { width: "3%" },
                 { width: "3%" },
                 { width: "4%" },
                 { width: "6%" },
                 { width: "3%" },
                 { width: "1%" },
                 { width: "1%" }
              ]
	   });
		if($('.dataTables_scrollBody').length>0){
	    	$('.dataTables_scrollBody').css('max-height',maxDataH + "px");
	    }
	}, 50);
		$(window).resize( function () {
			table.fnAdjustColumnSizing(false);
			var t = setTimeout(function () { table.fnAdjustColumnSizing(false);
			}, 100);
        });
});

$( "#txtCountry" ).change(function() {
	fnGetAcquisitionProcessType();
});
$( "#txtLeBook" ).change(function() {
	fnGetAcquisitionProcessType();
});
function fnGetAcquisitionProcessType(){
	var queryString = '';
	var country = document.getElementById('txtCountry').value;
	var leBook = '';
	leBook = document.getElementById('txtLeBook').value;
	if(stringHasValue(updateRestLeBook)){
		leBook = updateRestLeBook;
	}
	var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
	queryString=queryString+'&country='+country;
	queryString=queryString+'&leBook='+leBook;
	queryString=queryString+'&csrfPreventionSalt='+saltToken;
	if(leBook!='' && country!=''){
		fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'getAcquisitionProcessType.html?'+queryString,
			type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
			async:false,
			success: function(output) {
				if(output!="" && output!="0"){
					$('#lstAdfProcessTypeFilter').html(output);
					document.getElementById('lstAdfProcessTypeFilter').value = document.getElementById('htxtAcquisitionProcessType').value;
					$('#lstAdfProcessTypeFilter').trigger("liszt:updated");
					$('#lstAdfProcessTypeFilter').chosen().trigger("liszt:activate");
					fnGetFrequencyProcess();
				}else{
					$('#lstAdfProcessTypeFilter').html('<option value="-1"><message:message code="select" /></option>');
				}
			}
		});
	}else{
		$('#lstAdfProcessTypeFilter').html('<option value="-1"><message:message code="select" /></option>');
		$('#lstAdfProcessTypeFilter').trigger("liszt:updated");
		$('#lstFrequencyProcessFilter').html('<option value="-1"><message:message code="select" /></option>');
		$('#lstFrequencyProcessFilter').trigger("liszt:updated");
		$('#lstMajorBuild').html('<option value="-1"><message:message code="select" /></option>');
		$('#lstMajorBuild').trigger("liszt:updated");			
	}
}

function fnGetFrequencyProcess(){
	var queryString = '';
	var country = document.getElementById('txtCountry').value;
	var leBook = '';
	leBook = document.getElementById('txtLeBook').value;
	if(stringHasValue(updateRestLeBook)){
		leBook = updateRestLeBook;
	}
	var adfProcessType = '';
	var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
	adfProcessType = document.getElementById('lstAdfProcessTypeFilter').value;
	queryString=queryString+'&country='+country;
	queryString=queryString+'&leBook='+leBook;
	queryString=queryString+'&acquisitionProcessType='+adfProcessType;
	queryString=queryString+'&requestType=FREQUENCYPROCESS';
	queryString=queryString+'&csrfPreventionSalt='+saltToken;
	if(leBook!=''){
		fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'getAcquisitionProcessType.html?'+queryString,
		 	type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
			async:false,
		 	success: function(output) {
				if(output!="" && output!="0"){
					$('#lstFrequencyProcessFilter').html(output);
				 	document.getElementById('lstFrequencyProcessFilter').value = document.getElementById('htxtFrequencyProcess').value;
				 	$('#lstFrequencyProcessFilter').trigger("liszt:updated");
				 	$('#lstFrequencyProcessFilter').chosen().trigger("liszt:activate");
				 	fnGetMajorBuild();
				}else{
					$('#lstFrequencyProcessFilter').html('<option value="-1"><message:message code="select" /></option>');
				}
			}
		});
	}else{
		$('#lstFrequencyProcessFilter').html('<option value="-1"><message:message code="select" /></option>');
		$('#lstFrequencyProcessFilter').trigger("liszt:updated");
		$('#lstMajorBuild').html('<option value="-1"><message:message code="select" /></option>');
		$('#lstMajorBuild').trigger("liszt:updated");
	}
}

function fnGetMajorBuild(){
	var queryString = '';
	var country = document.getElementById('txtCountry').value;
	var leBook = '';
	leBook = document.getElementById('txtLeBook').value;
	if(stringHasValue(updateRestLeBook)){
		leBook = updateRestLeBook;
	}
	var adfProcessType = '';
	var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
	adfProcessType = document.getElementById('lstAdfProcessTypeFilter').value;
	frequencyProcess = document.getElementById('lstFrequencyProcessFilter').value;
	queryString=queryString+'&country='+country;
	queryString=queryString+'&leBook='+leBook;
	queryString=queryString+'&acquisitionProcessType='+adfProcessType;
	queryString=queryString+'&frequencyProcess='+frequencyProcess;
	queryString=queryString+'&requestType=MAJOR';
	queryString=queryString+'&csrfPreventionSalt='+saltToken;
	if(leBook!=''){
		fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'getAcquisitionProcessType.html?'+queryString,
		 	type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
			async:false,
		 	success: function(output) {
				if(output!="" && output!="0"){
					$('#lstMajorBuild').html(output);
				 	document.getElementById('lstMajorBuild').value = document.getElementById('htxtMajorBuild').value;
				 	$('#lstMajorBuild').trigger("liszt:updated");
				 	$('#lstMajorBuild').chosen().trigger("liszt:activate");
				}else{
					$('#lstMajorBuild').html('<option value="-1"><message:message code="select" /></option>');
				}
			}
		});
	}else{
		$('#lstMajorBuild').html('<option value="-1"><message:message code="select" /></option>');
		$('#lstMajorBuild').trigger("liszt:updated");
	}
}
</script>
<form  action="post" name="frmDataAcq" id="frmDataAcq">
	<input type="hidden" id="popup" name="popup"/>
	<input type="hidden" id="idPreviousActionType" name="previousActionType"/>
	<input type="hidden" name="currentPage" id="txtCurrentPage" value="<%=vObjMain.getCurrentPage() %>">
	<input type="hidden" name="totalRows" id="txtTotalRows" value="<%=vObjMain.getTotalRows() %>">
	<input type="hidden" name="internalStatus" id="txtInternalStatus" value="<%=vObjMain.getInternalStatus() %>">
	<input type="hidden" name="isPagination" id="isPagination" value="false">
	<input type="hidden" id="htxtCountry" value="<%=vObjMain.getCountry()%>">
	<input type="hidden" id="htxtleBook" value="<%=vObjMain.getLeBook()%>">
	<input type= "hidden" name="htxtoffset" value="<%=dataAcqList.size()%>">
	<input type="hidden" name="dateCreation" value="<%=vObjMain.getDateCreation()%>">
	<input type="hidden" name="dateLastModified" value="<%=vObjMain.getDateLastModified()%>">
	<input type="hidden" name="maker" value="<%=vObjMain.getMaker()%>">
	<input type="hidden" name="verifier" value="<%=vObjMain.getVerifier()%>">
	<input type= "hidden" name="templateName" id="txtTemplateName">
	<input type= "hidden" name="templateDesc" id="txtTemplateDesc">
	<input type= "hidden" name="filePattern" id="txtFilePattern">
	<input type= "hidden" name="excelFilePattern" id="txtExcelFilePattern">
	<input type= "hidden" name="excelTemplateId" id="txtExcelTemplateId">
	<input type= "hidden" id="lstAcquisitionProcessType">
	<input type= "hidden" name="connectivityType" id="lstConnectivityType">
	<input type= "hidden" name="connectivityDetails" id="txtConnectivityDetails">
	<input type= "hidden" name="databaseType" id="lstDatabaseType">
	<input type= "hidden" name="databaseConnectivityDetails" id="txtDatabaseConnectivityDetails">
	<input type= "hidden" name="serverFolderDetails" id="txtServerFolderDetails">
	<input type= "hidden" name="sourceScriptType" id="lstSourceScriptType">
	<input type= "hidden" name="sourceServerScript" id="txtSourceServerScript">
	<input type= "hidden" name="targetScriptType" id="lstTargetScriptType">
	<input type= "hidden" name="targetServerScript" id="txtTargetServerScript">
	<input type= "hidden" name="readinessScriptType" id="lstreadinessScriptType">
	<input type= "hidden" name="acquisitionReadinessScripts" id="txtAcquisitionReadinessScripts">
	<input type= "hidden" name="preactivityScriptType" id="lstPreactivityScriptType">
	<input type= "hidden" name="preactivityScripts" id="txtPreactivityScripts">
	<input type= "hidden" name="integrityScriptName" id="txtIntegrityScriptName">
	<input type= "hidden" id="lstFrequencyProcess">
	<input type= "hidden" name="processSequence" id="txtProcessSequence">
	<input type= "hidden" name="adfstartDay" id="txtAdfstartDay">
	<input type= "hidden" name="adfStartTime" id="txtAdfStartTime">
	<input type= "hidden" name="adfEndday" id="txtAdfEndday">
	<input type= "hidden" name="adfEndTime" id="txtAdfEndTime">
	<input type= "hidden" name="dateLastExtraction" id="txtDateLastExtraction">
	<input type= "hidden" name="integrityScriptType" id="lstIntegrityScriptType">
	<input type= "hidden" name="templateControlStatus" id="lstTemplateControlStatus">
	<input type= "hidden" name="subAdfNumber" id="txtSubAdfNumber">
	<input type= "hidden" name="dataAcqStatus" id="lstDataAcqStatus" value="<%=vObjMain.getDataAcqStatus()%>">
	<input type= "hidden" name="recordIndicator" id="lstRecordIndicator">
	<input type= "hidden" name="accessPermission" id="chkaccessPermission">
	<input type= "hidden" name="mandatoryFlag" id="chkmandatoryFlag">
	<input type="hidden" id="isCopyOpertionDone" />
	<input type="hidden" name="htxtAcquisitionProcessType" id="htxtAcquisitionProcessType" value="<%=vObjMain.getAcquisitionProcessType()%>">
	<input type="hidden" name="htxtFrequencyProcess" id="htxtFrequencyProcess" value="<%=vObjMain.getFrequencyProcess()%>">
	<input type="hidden" name="htxtMajorBuild" id="htxtMajorBuild" value="<%=vObjMain.getMajorBuild()%>">
	<%-- <input type="hidden" id="htxtCountry" value="<%=vObjMain.getCountry()%>"/> --%>
	<input type="hidden" name="csrfPreventionSalt" id="txtCsrfPreventionSalt" value="<c:out value='${csrfPreventionSalt}'/>"/>
	
	<table width="100%" cellspacing="0" cellpadding="0" border="0" id="tableID">
      <tr>
			<%-- <td><message:message code="leBook" />&nbsp;<span style="color:red;">*</span></td>
			<td><input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="leBook" style="width: 360px;"
				maxlength="3" id="txtLeBook" value="<%=vObjMain.getLeBook()%>" 
				 onblur="return fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);">
				<img src="images/nav_screen_23.png" style="cursor: pointer;" class="magimg" id='imgLeBook' onclick="fnCountryLeBook('txtCountry', 'txtLeBook', '', '<message:message code='countryLEBook' />')"/>
				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="country" style="display:none;width: 70px; text-transform: uppercase" 
				maxlength="2" id="txtCountry" value="<%=defCountry%>" onkeyup="return fnEnterOnlyAlpha(event,this);" onkeypress="return fnEnterOnlyAlpha(event,this);" 
				onBlur="fnEnterOnlyAlpha(event, this);">
			</td> --%>
			<td nowrap><message:message code="country" />&nbsp;<span style="color:red;">*</span></td>
			 <td >
				<input type="text" style="width: 290px;text-transform: uppercase" autocomplete="off" size="25" 
				onkeyup="return fnEnterOnlyAlpha(event,this);" onkeypress="return fnEnterOnlyAlpha(event,this);" onBlur="fnEnterOnlyAlpha(event, this);"
				maxlength="2" value="<%=vObjMain.getCountry()%>" id="txtCountry" name="country" class=" x-form-text x-form-field">
				<img src="resources/themes/images/nav_screen_23.png" id="imgCountry" class="magimg" onclick="fnCountryLeBook('txtCountry', 'txtLeBook', '', '<message:message code='countryLEBook' />')"/>
	
			</td>
			<td style="padding:5px"><message:message code="leBook" />&nbsp;<span style="color:red;">*</span></td>
			 <td >
				<input type="text" style="width: 290px;text-transform: uppercase" autocomplete="off" size="25" 
				onblur="fnOnlyInt(event, this);" onkeypress="fnOnlyInt(event, this);" 
				maxlength="2" value="<%=vObjMain.getLeBook()%>" id="txtLeBook" name="leBook" class=" x-form-text x-form-field">
				<img src="resources/themes/images/nav_screen_23.png" id="imgLeBook" class="magimg" onclick="fnCountryLeBook('txtCountry', 'txtLeBook', '', '<message:message code='countryLEBook' />');fnGetAcquisitionProcessType();"/>
			</td>
		 </tr>
		 <tr>
			<td id="tdID"><message:message code="acquisitionProcessType" />&nbsp;<span style="color:red;">*</span></td>
			<td id="tdID">
				<select class='chosen-select' name="acquisitionProcessType" id="lstAdfProcessTypeFilter" size=1 onchange="fnGetFrequencyProcess()" readonly="readonly"  style="width: 300px;" >
					<option selected='selected' value="-1"><message:message code="select" /></option>
				</select>
			</td>
			<td id="tdID"><message:message code="frequencyprocess" />&nbsp;<span style="color:red;">*</span></td>
			<td id="tdID">
				<select class='chosen-select' name="frequencyProcess" id="lstFrequencyProcessFilter" size=1 onchange="fnGetMajorBuild()" style="width: 300px;" >
					<option selected='selected' value="-1"><message:message code="select" /></option>
				</select>
			</td> 
		</tr>
		<tr>
			<td id="tdID"><message:message code="majorBuild" />&nbsp;<span style="color:red;">*</span></td>
			<td id="tdID">
				<select class='chosen-select' name="majorBuild" id="lstMajorBuild" size=1 onchange="fnQuery()" style="width: 300px;" >
					<option selected='selected' value="-1"><message:message code="select" /></option>
				</select>
			</td>
		</tr>
	</table>
	 <table class="display" id="gridtableID">
	 <thead>
	    <tr>
		  <th class="ui-state-default" nowrap><input class=checkbox type="checkbox" name="chkAll" id="chkAll" onClick="javascript:fnCheckAll('chkAll')"/></th>
	    		<th style="width: 4%" class="ui-state-default" nowrap><message:message code="templateName"/>&nbsp;<font color="#FF0000">*</font></th>
	    		<th style="width: 5%" class="ui-state-default" nowrap><message:message code="majorBuild" /></th>
		        <th style="width: 5%" class="ui-state-default" nowrap><message:message code="subAdfNumber" /></th>
		        <th style="width: 5%" class="ui-state-default" nowrap><message:message code="processSequence" /></th>
		        <th style="width: 5%" class="ui-state-default" nowrap><message:message code="processFrequency" /></th>
		        <th style="width: 5%"  class="ui-state-default" nowrap><message:message code="dateLastExtraction" /></th>
		        <th style="width: 6%"  class="ui-state-default" nowrap><message:message code="mandatory" /></th>
		        <th style="width: 13%" class="ui-state-default" nowrap><message:message code="templateControlStatus" /></th>
		        <th style="width: 4%"  class="ui-state-default" nowrap><message:message code="filePattern" /></th>
		        <th style="width: 5%" class="ui-state-default" nowrap><message:message code="acquisitionProcessType" /></th>
		        <th style="width: 5%" class="ui-state-default" nowrap><message:message code="connectivitydetails" /></th>
		        <th style="width: 3%"  class="ui-state-default" nowrap><message:message code="scripts" /></th>
		        <th style="width: 3%"  class="ui-state-default" nowrap><message:message code="debugMode" /></th>
		        <th style="width: 5%"  class="ui-state-default" nowrap><message:message code="nextIntType" /></th>
		        <th style="width: 3%"  class="ui-state-default" nowrap><message:message code="everyMinutes" /></th>
		        <th style="width: 3%"  class="ui-state-default" nowrap><message:message code="buildRunFlag" /></th>
		        <th style="width: 4%"  class="ui-state-default" nowrap><message:message code="status" /></th>
		        <th style="width: 6%" class="ui-state-default" nowrap><message:message code="recordIndicator" /></th>
		        <th style="width: 3%" class="ui-state-default" nowrap><message:message code="maker" /></th>
		        <th style="width: 1%" class="ui-state-default" nowrap><message:message code="verifier" /></th>
		        <th style="width: 1%" class="ui-state-default" nowrap><message:message code="review" /></th>
		      </tr>
		 </thead>
		  <tbody></tbody>
	  </table> 
<script>
<%if (actionType.equalsIgnoreCase("Clear") == false && dataAcqList.size() > 0 ){%>
	document.frmDataAcq.htxtoffset.value = <%=dataAcqList.size()%>
	<%int intidx = 0;
	for(DataAcquisitionDynamicVb dataAcqVb : dataAcqList){
		if(intidx >0){ %> 
			<%-- changeAddImage('<%=intidx-1%>'); --%> 
		<%}%>
		<%if(dataAcqVb.getRecordIndicator() == 1){
			if("S".equalsIgnoreCase(strSeverity) && !"QueryResults".equalsIgnoreCase(actionType)){%>
				addControls(<%=intidx%>,false,false);
			<%}else{%>
				addControls(<%=intidx%>,true,true);
			<%}%>
		<%}else{%>
			addControls(<%=intidx%>,false,true);
		<%}
			if (dataAcqVb.isChecked()){ %>
        	document.getElementById("chk" + <%=intidx%>).checked = true;
         <%}%>
         <%String TargetScript = (ValidationUtil.isValid(dataAcqVb.getTargetServerScript())?dataAcqVb.getTargetServerScript().replaceAll("\\r|\\n", "") : "");%> 
         <%String SourceScript = (ValidationUtil.isValid(dataAcqVb.getSourceServerScript())?dataAcqVb.getSourceServerScript().replaceAll("\\r|\\n", "") : "");%> 
         <%String ReadinessScript = (ValidationUtil.isValid(dataAcqVb.getAcquisitionReadinessScripts())?dataAcqVb.getAcquisitionReadinessScripts().replaceAll("\\r|\\n", "") : "");%> 
         <%String PreactiveScript = (ValidationUtil.isValid(dataAcqVb.getPreactivityScripts())?dataAcqVb.getPreactivityScripts().replaceAll("\\r|\\n", "") : "");%> 
         
			document.getElementById("txtTemplateName"+<%=intidx%>).value = "<%=dataAcqVb.getTemplateName()%>";
			document.getElementById("txtTemplateDesc"+<%=intidx%>).value = "<%=dataAcqVb.getTemplateDesc()%>";
			document.getElementById("txtSubAdfNumber"+<%=intidx%>).value = "<%=dataAcqVb.getSubAdfNumber()%>";
			document.getElementById("txtProcessSequence"+<%=intidx%>).value = "<%=dataAcqVb.getProcessSequence()%>";
			document.getElementById("lstFrequencyProcess"+<%=intidx%>).value = "<%=dataAcqVb.getFrequencyProcess()%>";
			<%if(ValidationUtil.isValid(dataAcqVb.getDateLastExtraction())){%>
				document.getElementById("txtDateLastExtraction"+<%=intidx%>).value = "<%=dataAcqVb.getDateLastExtraction()%>";
			<%}else{%>
				document.getElementById("txtDateLastExtraction"+<%=intidx%>).value = "";
			<%}%>
			document.getElementById("chkmandatoryFlag" + <%=intidx%>).value = "<%=dataAcqVb.getMandatoryFlag()%>";
			document.getElementById("lstTemplateControlStatus"+<%=intidx%>).value = "<%=dataAcqVb.getTemplateControlStatus()%>";
			document.getElementById("txtFilePattern"+<%=intidx%>).value = "<%=dataAcqVb.getFilePattern()%>";
			<%if(ValidationUtil.isValid(dataAcqVb.getExcelFilePattern())){%>
			document.getElementById("txtExcelFilePattern"+<%=intidx%>).value = "<%=dataAcqVb.getExcelFilePattern()%>";
			<%}else{%>
			document.getElementById("txtExcelFilePattern" + <%=intidx%>).value = "";
	    	<%}%>
	    	<%if(ValidationUtil.isValid(dataAcqVb.getExcelTemplateId())){%>
			document.getElementById("txtExcelTemplateId"+<%=intidx%>).value = "<%=dataAcqVb.getExcelTemplateId()%>";
			<%}else{%>
			document.getElementById("txtExcelTemplateId"+<%=intidx%>).value = "";
			<%}%>
			document.getElementById("txtExcelTemplateId" + <%=intidx%>).value = "";
			document.getElementById("lstAcquisitionProcessType"+<%=intidx%>).value = "<%=dataAcqVb.getAcquisitionProcessType()%>";
			document.getElementById("lstConnectivityType"+<%=intidx%>).value = "<%=dataAcqVb.getConnectivityType()%>";
			document.getElementById("txtConnectivityDetails"+<%=intidx%>).value = "<%=dataAcqVb.getConnectivityDetails()%>";
			document.getElementById("lstDatabaseType"+<%=intidx%>).value = "<%=dataAcqVb.getDatabaseType()%>";
			document.getElementById("txtDatabaseConnectivityDetails"+<%=intidx%>).value = "<%=dataAcqVb.getDatabaseConnectivityDetails()%>";
			<%if(ValidationUtil.isValid(dataAcqVb.getAccessPermission()) && "Y".equalsIgnoreCase(dataAcqVb.getAccessPermission())){%>
				document.getElementById("chkaccessPermission" + <%=intidx%>).value = "Y";
			<%}else{%>
				document.getElementById("chkaccessPermission" + <%=intidx%>).value = "N";
			<%}%>
			<%if(ValidationUtil.isValid(dataAcqVb.getServerFolderDetails())){%>
				document.getElementById("txtServerFolderDetails" + <%=intidx%>).value ="<%=dataAcqVb.getServerFolderDetails()%>";
			<%}else{%>
				document.getElementById("txtServerFolderDetails" + <%=intidx%>).value = "";
			<%}%>
			document.getElementById("txtAdfstartDay"+<%=intidx%>).value = "<%=dataAcqVb.getAdfStartDay()%>";
			document.getElementById("txtAdfStartTime"+<%=intidx%>).value = "<%=dataAcqVb.getAdfStartTime()%>";
			document.getElementById("txtAdfEndday"+<%=intidx%>).value = "<%=dataAcqVb.getAdfEndDay()%>";
			document.getElementById("txtAdfEndTime"+<%=intidx%>).value = "<%=dataAcqVb.getAdfEndTime()%>";
			document.getElementById("lstPreactivityScriptType"+<%=intidx%>).value = "<%=dataAcqVb.getPreactivityScriptType()%>";
			<%if(ValidationUtil.isValid(dataAcqVb.getPreactivityScripts())){%>
			document.getElementById("txtPreactivityScripts"+<%=intidx%>).value = "<%=PreactiveScript%>";
			<%}%>
			document.getElementById("lstreadinessScriptType"+<%=intidx%>).value = "<%=dataAcqVb.getReadinessScriptType()%>";
			<%if(ValidationUtil.isValid(dataAcqVb.getAcquisitionReadinessScripts())){%>
			document.getElementById("txtAcquisitionReadinessScripts"+<%=intidx%>).value = "<%=ReadinessScript%>";
            <%}%>
			document.getElementById("lstSourceScriptType"+<%=intidx%>).value = "<%=dataAcqVb.getSourceScriptType()%>";
			<%if(ValidationUtil.isValid(dataAcqVb.getSourceServerScript())){%>
			document.getElementById("txtSourceServerScript"+<%=intidx%>).value = "<%=SourceScript%>";
			<%}%>
			document.getElementById("lstTargetScriptType"+<%=intidx%>).value = "<%=dataAcqVb.getTargetScriptType()%>";
			<%if(ValidationUtil.isValid(dataAcqVb.getTargetServerScript())){%>
			document.getElementById("txtTargetServerScript"+<%=intidx%>).value = "<%=dataAcqVb.getTargetServerScript()%>";
            <%}%>
			document.getElementById("lstIntegrityScriptType"+<%=intidx%>).value = "<%=dataAcqVb.getIntegrityScriptType()%>";
			document.getElementById("txtIntegrityScriptName"+<%=intidx%>).value = "<%=dataAcqVb.getIntegrityScriptName()%>";
			<%if (dataAcqVb.getDebugMode() != null && "Y".equalsIgnoreCase(dataAcqVb.getDebugMode())){%>
			document.getElementById("chkdebugMode" + <%=intidx%>).checked = true;
			<%}%>
			document.getElementById("htxtdatabasestatus"+<%=intidx%>).value = "<%=dataAcqVb.getDataAcqStatus()%>";
			document.getElementById("htxtnewflag" + <%=intidx%>).value="<%=dataAcqVb.isNewRecord()%>";
            document.getElementById("lstRecordIndicator" + <%=intidx%>).value = "<%=dataAcqVb.getRecordIndicator()%>";
     		document.getElementById("htxtdatabaserecodindicator" + <%=intidx%>).value="<%=dataAcqVb.getRecordIndicator()%>";
     		document.getElementById("htxtDateLastModified"+<%=intidx%>).value = "<%=dataAcqVb.getDateLastModified()%>";
     		document.getElementById("lstDataAcqStatus"+<%=intidx%>).value = "<%=dataAcqVb.getDataAcqStatus()%>";
     		document.getElementById("txtMaker" + <%=intidx%>).innerHTML = "<%=dataAcqVb.getMaker()!=0?""+dataAcqVb.getMaker():""%>";
     		document.getElementById("txtVerifier" + <%=intidx%>).innerHTML = "<%=dataAcqVb.getVerifier()!=0?""+dataAcqVb.getVerifier():""%>";
     		document.getElementById("htxtDateCreated"+<%=intidx%>).value = "<%=dataAcqVb.getDateCreation()%>";
			document.getElementById("htxtMaker" + <%=intidx%>).value =  "<%=dataAcqVb.getMaker()!=0?""+dataAcqVb.getMaker():""%>";
			document.getElementById("htxtVerifier" + <%=intidx%>).value = "<%=dataAcqVb.getVerifier()!=0?""+dataAcqVb.getVerifier():""%>";
			
			document.getElementById("txtMajorBuild"+<%=intidx%>).value = "<%=dataAcqVb.getMajorBuild()%>";
			document.getElementById("lstRttNextIntervalType"+<%=intidx%>).value = "<%=dataAcqVb.getRttNextIntervalType()%>";
			document.getElementById("txtRttEveryXMins"+<%=intidx%>).value = "<%=dataAcqVb.getRttEveryXMins()%>";
			<%if (dataAcqVb.getBuildRunFlag() != null && "Y".equalsIgnoreCase(dataAcqVb.getBuildRunFlag())){%>
				document.getElementById("txtBuildRunFlag" + <%=intidx%>).checked = true;
			<%}%>
	<%intidx++;
	}
	if(intRecCount <= 50){
		for(intRecCount=intRecCount+1;intRecCount<=50;intRecCount++){
		%>
		$('#gridtableID > tbody').append('<tr <%-- onClick="fnRowClick(<%=intRecCount-1%>)" --%> id="trRowId<%=intRecCount-1%>" <%if(intRecCount%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>><td align="center">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="center">&nbsp;</td><td align="left">&nbsp;</td><td align="center">&nbsp;</td><td align="left">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td></tr>');
	<%}}
}else {%>
	createControls(50, addProfile);
<%}%>
if(actionSeverity == 'S')
	document.getElementById('idPreviousActionType').value = actionType;
else
	document.getElementById('idPreviousActionType').value = '<%=vObjMain.getPreviousActionType()%>';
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
    		<img id = "imgprevious" onclick="navPage1(-1)" src="images/prev_on.gif" title="<message:message code="clickToMovePrevious" />" style="cursor:hand;">
    		</td>
    	<%}else{%>
    		<td width="100" class="rgt" style="visibility:visible;" >
    		<img id = "imgprevious" onclick="" src="images/prev_off.gif" title="" >
    		</td>
    	<%}if ((index * pageSize) < totalRows){%>
    		<td width="100" class="left" style="visibility:visible; cursor: pointer;" >
    		<img id = "imgprevious" onclick="navPage1(1);" src="images/next_on.gif" title="<message:message code="clickToMoveNext" />" style="cursor:hand;">
    		</td>
    	<%}else{%>
    		<td width="100" class="left" style="visibility:visible;" >
    		<img id = "imgprevious" onclick="" src="images/next_off.gif" title="" >
    		</td>
    	<%}%>
    	<%if (intRecCount > intDisplaySize)
		intRecCount = intDisplaySize ;%>
   </tr>
 </table>
<%}%>
</div>
</form>
<% if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length() > 0){
	if("F".equalsIgnoreCase(strSeverity)){%>
		<script>
			actionType = '<%=ValidationUtil.isValid(vObjMain.getPreviousActionType())? vObjMain.getPreviousActionType() : actionType%>';
			$.msgBox({
				title:"<message:message code='error' javaScriptEscape='true' />",
			    content:"<%=strResult%>",
			    type:"error"
			});	
		</script>	
<%}else if("S".equalsIgnoreCase(strSeverity)){%>
		<script>
			document.frmDataAcq.txtTotalRows.value = 0;
			$.msgBox({
			    title:"<message:message code='success' javaScriptEscape='true' />",
			    content:"<%=strResult%>"
			});
			enableFormItems(true);
			document.getElementById("divMakerVerifier").style.display='none';
		</script>
<%}}%>
<% if(vObjMain.getTotalRows() > 0 && "S".equalsIgnoreCase(strSeverity)){ %>
<script language="JavaScript">
	disableKeyFields(true);
</script>
<%}%>
<script language="JavaScript">
	document.getElementById('idPreviousActionType').value = actionType;		
</script> 	
<div id="lightcontentreview" class="white_overlaycontentreview" style="z-index: 27 !important;">
		<div class="wowwindow-controlbar">
			<div onclick="lightclosereview();" title="<message:message code="clickToClose"/>" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
			<span class="wowwindow-title"><message:message code="dataAcquistion" />&nbsp;&nbsp; <message:message code='review' /></span>
		</div>
		<div class="slidingDivreview" style="display: block;background-color:#000;height:500px;width:560px;">
		</div>
	</div>
	<div id="fadecontentreview" class="black_overlaycontentreview"></div>
<div id="lightcontent" class="white_overlaycontent">
	<div class="wowwindow-controlbar">
		<div onclick="lightclose();" title="<message:message code="clickToClose"/>" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
		<div id="show_hide" title="<message:message code="clickToMinimize"/>" style="margin-top:5px;cursor:pointer;" class="x-tool x-tool-toggle "></div>
		<span class="wowwindow-title"><message:message code="dataAcquistion" />&nbsp;&nbsp; <message:message code="query" /></span>
	</div>
	<div class="slidingDiv" style="display: block;background-color:#000;height:500px;width:560px;">
	</div>
</div>
<div id="fadecontent" class="black_overlaycontent"></div>


<div id="lightcontentSelf" class="" style="display: none;top: 5%;border: 3px solid #005a89;border-top: none;z-index: 25">
 <div class="wowwindow-controlbar">
   <div onclick="lightDailog1PopClose();" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
   	<div class="wowwindow-title"><message:message code="filePattern"/></div>
   </div>
	 <table border="0" width="100%" cellspacing=0 id="tableID">
	   <tr>
	     <td>
	        <label style='font-size:11px;display: inherit;'><message:message code="filePattern"/></label>
	    	<textarea name="txtDetailPop"  id="txtDetailPop" class="txt"  style="border-radius: 4px !important;margin-top: 5px;border: 1px solid #29abe1;overflow: auto;width:80%;" rows="10"></textarea>
	     </td>
	   </tr>
	   <tr>
		  <td style="padding-top:10px;">
			<label style='font-size:11px;display: inherit;'><message:message code="excelFilePattern"/></label>
		    <textarea name="txtExcFilePop"  id="txtExcFilePop" class="txt"  style="border-radius:4px !important;margin-top: 5px;border: 1px solid #29abe1;overflow: auto;width:80%;" rows="10"></textarea>
		 </td>
	   </tr>
	   <tr>
	   	 <td style="padding-top:10px;">
	    	<label style='font-size:11px;'><message:message code="excelTemplateId"/></label>&nbsp; 
	    	<input class=" x-form-text x-form-field" name ="txtExcelTempPop"  id="txtExcelTempPop" maxlength="45"   onblur="return fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" type="text" size="25"  style="margin-top: 5px;width:400px;height:25px;text-transform: uppercase;"/>
	    </td>
	   </tr>
	</table>
	 <div id="btnSaveClose"  style="background-color: #D4EEF9 !important;margin-top: 18px;">
		  <table border="0" width="200" align="center" style="background-color: #D4EEF9 !important">
			  <tr>
			      <td id="tdApproverec" width="70">
				      <div align="center" id="imgSave1">
				  	 		<a href="#" style="width: 30px" class="button save savePopUp" onclick="fnSavePopUp()" id="buttonSave" title="<message:message code="save"/>"><message:message code="save" /></a>
				      </div>
			       </td>
			       <td id="tdApproverec" width="70">
			           <div align="center" id="imgSave1">
			      		 <a href="#" style="width: 30px" class="button reject closePopUp" onclick="fnClosePopUp()" id="buttonSaveClose" title="<message:message code="close"/>"><message:message code="close" /></a>
			           </div>
			      </td>  
			  </tr>
		  </table>
	 </div> 
</div>

<div id="lightcontentreviewMapping" class="white_overlaycontentreviewMapping">
	<div class="wowwindow-controlbar">
		<div onclick="lightclosereviewMapping();" title="<message:message code="clickToClose"/>" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
		<div id="show_hide" title="<message:message code="clickToMinimize"/>" style="margin-top:5px;cursor:pointer;" class="x-tool x-tool-toggle "></div>
		<span class="wowwindow-title"><message:message code="query" /></span>
	</div>
	<div class="slidingDivreviewMapping" style="display: block;background-color:#000;height:500px;">
	</div>
</div>
<div id="fadecontentreviewMapping" class="black_overlaycontentreviewMapping"></div>

<div id="lightcontentConnect" class="" style="display: none;top: 5%;border: 3px solid #005a89;border-top: none;">
 <div class="wowwindow-controlbar">
   <div onclick="lightDailog2PopClose();" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
   <div class="wowwindow-title"><message:message code="connectivitydetails"/></div>
  </div>
    <div id="lightcontentConnectMainDiv" style="height:350px; overflow: auto;">
	  <table border="0" width="100%" cellspacing=0 id="tableID">
		   <tr>
		        <td><label style="font-size:11px !important;"><message:message code="serverType"/>&nbsp;</label>
		    		<select name="lstConnectivityPop" id="lstConnectivityPop" style="width: 200px;vertical-align:middle;" class='chosen-select' onchange="fnMacroChange('lstConnectivityPop','imgConnectivityDetails','popImgConnectivityDetails','txtConnectDetPop','');">
						<option value="-1"><message:message code="select" /></option>
						<%for (Ctr = 0; Ctr < conTypeArrayC.size(); Ctr++) {
				  		    vObjAlphaTab = (AlphaSubTabVb) conTypeArrayC.get(Ctr);%>
			    		<option value="<%=vObjAlphaTab.getAlphaSubTab()%>"><%=vObjAlphaTab.getDescription().trim()%></option>
						<%}%>
					</select>
					 <img src="images/nav_screen_23.png" id="imgConnectivityDetails" class="magimg" style="display: none;"
						onclick="fnHashVariables('txtConnectDetPop','','<message:message code='connectivitydetails' />')"/>
						<img src="images/Macro_Variable.png" id="popImgConnectivityDetails" class="magMacrovariable" style="cursor:pointer;display: none;"
						onclick="fnConnectivityDetailsPop('txtConnectDetPop', 'lstConnectivityPop');fnRevDragPopUp();"/>
		 	   </td>
		    </tr>   
		<tr>
		  <td colspan="1">
		    <label style="padding-top:10px;display:inherit;font-size:11px !important;"><message:message code="serverdetail"/>&nbsp;
			</label>
		    <textarea name="txtConnectDetPop"  id="txtConnectDetPop" class="txt" readonly="readonly"  style="border-radius: 4px !important;margin-top: 5px;border: 1px solid #29abe1;overflow: auto;width:80%;text-transform:uppercase;" rows="10"></textarea>
		     <img src="images/nav_screen_23.png" id="imgConnectivityDetails" class="magimg" style="display: none;"
				onclick="fnHashVariables('txtConnectDetPop','','<message:message code='connectivitydetails' />')"/>
				<img src="images/Macro_Variable.png" id="popImgConnectivityDetails" class="magMacrovariable" style="cursor:pointer;display: none;"
				onclick="fnConnectivityDetailsPop('txtConnectDetPop', 'lstConnectivityPop');fnRevDragPopUp();"/>
		    
		   </td>
		 </tr>
		 <tr><td colspan="1" id="tdID"><hr id="hrcol"></td></tr>
		    <tr>
		      <td style="padding-top:10px;">
		      	<label style="font-size:11px !important;"><message:message code="databaseType"/>&nbsp;</label>
		      	  <select name="lstdataTypePop" id="lstdataTypePop" style="width: 200px;vertical-align:middle;" class='chosen-select' onchange="fnMacroChange('lstdataTypePop','imgDatabaseConnectivityDetails','popImgDatabaseConnectivityDetails','txtDataDetPop','');">
					<option value="-1"><message:message code="select" /></option>
					<%for (Ctr = 0; Ctr < dbTypeArrayC.size(); Ctr++) {
						vObjAlphaTab = (AlphaSubTabVb) dbTypeArrayC.get(Ctr);%>
					<option value="<%=vObjAlphaTab.getAlphaSubTab()%>"><%=vObjAlphaTab.getDescription().trim()%></option>
					<%}%>
				</select>
				 <img src="images/nav_screen_23.png" id="imgDatabaseConnectivityDetails" class="magimg" style="display: none;"
				onclick="fnHashVariables('txtDataDetPop','','<message:message code='databaseConnectivityDetails' />')"/>                                                                
			  <img src="images/Macro_Variable.png" id="popImgDatabaseConnectivityDetails" class="magMacrovariable" style="cursor:pointer;display: none;"
				onclick="fnDbConnectivityDetailsPop('lstdataTypePop','txtDataDetPop');fnRevDragPopUp();"/>
		   
		    </td>
		   </tr>
		  <tr>
		    <td>
		      <label style="padding-top:10px;display:inherit;font-size:11px !important;"><message:message code="databaseConnectivityDetails"/>
		         </label>
		      <textarea name="txtDataDetPop"  id="txtDataDetPop" class="txt" readonly="readonly"  style="border-radius: 4px !important;margin-top: 5px;border: 1px solid #29abe1;overflow: auto;width:80%;text-transform:uppercase;" rows="10"></textarea>
   		    </td>
		 </tr> 
		 <tr><td colspan="1" id="tdID"><hr id="hrcol"></td></tr>
		 <tr>
		   <td>
		   	  <label style="font-size:11px !important;"><message:message code="accessPermission"/></label>
		   	  <input style="vertical-align:middle;" type="checkbox" name="chkAcessPop" id="chkAcessPop" />   
	      	</td>
	      </tr>  
	     <tr><td colspan="1"><hr id="hrcol"></td></tr>
	     <tr>
	      	<td style="padding-top:10px;">
	      	   <label style="display:inherit;font-size:11px !important;"><message:message code="serverFolderDetails"/></label>
	           <textarea name="txtserverDetPop"  id="txtserverDetPop" class="txt"  style="border-radius: 4px !important;margin-top: 5px;border: 1px solid #29abe1;overflow: auto;width:80%;"  rows="10"></textarea>
	         <td>
	      </tr>
	     <%--  <tr><td colspan="2" id="tdID"><hr id="hrcol"></td></tr>
	      <tr>
	        <td  style="padding-top:10px;">
	          <label style="font-size:11px !important;"><message:message code="starttime"/></label>
	          		<select  name="txtAdfStartPop" id="txtAdfStartPop" style="width:98px;" class='chosen-select'>
					<option value="-1"><message:message code="select" /></option>
					<%for (Ctr = 0; Ctr < currentBusinessArrayC.size(); Ctr++) {
						vObjAlphaTab = (AlphaSubTabVb) currentBusinessArrayC.get(Ctr);%>
						<option value="<%=vObjAlphaTab.getAlphaSubTab()%>"><%=vObjAlphaTab.getDescription().trim()%></option>
					<%}%>
				 </select>
				<input type="text" style="width: 141px;text-transform: uppercase;margin-top: -19px;margin-left: 99px;height: 18px !important;" autocomplete="off" 
				size="25"
				maxlength="7"  id="txtStartTimepop" name="txtStartTimepop"  onmouseover="fnTimePick(this,0)" class=" x-form-text x-form-field">
			</td>
	      </tr>
	      <tr>
	       <td>
	      <label  style="font-size:11px !important;"><message:message code="endtime"/></label>
	     		 <select  name="txtAdfEndPop" id="txtAdfEndPop" style="width:98px;" class='chosen-select'>
					<option value="-1"><message:message code="select" /></option>
					<%for (Ctr = 0; Ctr < currentBusinessArrayC.size(); Ctr++) {
						vObjAlphaTab = (AlphaSubTabVb) currentBusinessArrayC.get(Ctr);%>
						<option value="<%=vObjAlphaTab.getAlphaSubTab()%>"><%=vObjAlphaTab.getDescription().trim()%></option>
					<%}%>
				  </select>
			 	<input type="text" style="width: 141px;text-transform: uppercase;margin-top: -19px;margin-left: 99px;height: 18px !important;" autocomplete="off" 
				size="25" 
				maxlength="7" id="txtEndTimePop" name="adfEndTime"  onmouseover="fnTimePick(this,1)" class=" x-form-text x-form-field">
	           </td>
	      </tr>   --%>   
	 </table>
	  </div> 
	   <div id="btnSaveClose"  style="background-color: #D4EEF9 !important;margin-top: 18px;">
		  <table border="0" width="200" align="center" style="background-color: #D4EEF9 !important">
			    <tr>
			      <td id="tdApproverec" width="70">
			        <div align="center" id="imgSave1">
			  	   		<a href="#" style="width: 30px" class="button save savePopUp" onclick="fnConnectPopUp()" id="buttonSave" title="<message:message code="save"/>"><message:message code="save" /></a>
			        </div>
			        </td>
			        <td id="tdApproverec" width="70">
				        <div align="center" id="imgSave1">
				      		 <a href="#" style="width: 30px" class="button reject closePopUp" onclick="fnContClosePopUp()" id="buttonSaveClose" title="<message:message code="close"/>"><message:message code="close" /></a>
				        </div>
			      </td>  
			  </tr>
		  </table>
	 </div>
</div>
<div id="lightcontentScripts" class="" style="display: none;top: 5%;border: 3px solid #005a89;border-top: none;z-index: 25">
 <div class="wowwindow-controlbar">
   <div onclick="lightDailog3PopClose();" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
   <div class="wowwindow-title"><message:message code="scripts"/></div>
  </div>
 <div id="lightcontentScriptsMainDiv" style="height:350px; overflow: auto;"> 
	  <table border="0" width="100%" cellspacing=0 id="tableID" >
		   <tr>
		       <td><label style="font-size:11px !important;"><message:message code="preactivityScriptType"/>&nbsp;</label>
		    	<select name="lstPreactTypePop"  id="lstPreactTypePop" style="width: 200px;vertical-align:middle;" class='chosen-select'  onchange="fnScriptMacroChange('lstPreactTypePop','imgPreactivityScripts','popImgScriptDetails','txtPreactDetPop','');">
			      	    <option value="-1"><message:message code="select" /></option>
			        <%for (Ctr = 0; Ctr < preScrTypeArrayC.size(); Ctr++) {
				       vObjAlphaTab = (AlphaSubTabVb) preScrTypeArrayC.get(Ctr);%>
			   			<option value="<%=vObjAlphaTab.getAlphaSubTab()%>"><%=vObjAlphaTab.getDescription().trim()%></option>
					<%}%>
		         </select>
		         <img src="images/nav_screen_23.png" id="imgPreactivityScripts" class="magimg" style="display: none;"
				onclick="fnHashVariables('txtPreactDetPop','','<message:message code='preactivityScripts'/>')"/>
				<img src="images/Macro_Variable.png" id="popImgScriptDetails" class="magMacrovariable" style="cursor:pointer;display: none;"
                onclick="fnDataScriptPopup('txtPreactDetPop','<message:message code='preactivityScripts'/>');fnRevDragPopUp();"/>
		      </td>
		    </tr> 
		  <tr>   
		 <td>
		    <label style="padding-top:10px;display:inherit;font-size:11px !important;"><message:message code="preactivityScripts"/>&nbsp;</label>
		    <textarea name="txtPreactDetPop"  id="txtPreactDetPop" class="txt"  style="border-radius: 4px !important;margin-top: 5px;border: 1px solid #29abe1;overflow: auto;width:80%;" rows="10"></textarea>
			</td>	
		 </tr>
		 <tr><td colspan="2" id="tdID"><hr id="hrcol"></td></tr>
		    <tr>
		      <td style="padding-top:10px;"><label style="padding-top:10px;font-size:11px !important;"><message:message code="readinessScriptsType"/></label>&nbsp;
		    	 <select name="lstReadTypePop" id="lstReadTypePop" style="width: 200px;vertical-align:middle;" class='chosen-select'   onchange="fnScriptMacroChange('lstReadTypePop','imgAcquisitionReadinessScripts','popImgReadScriptDetails','txtReadDetPop','');">
						<option value="-1"><message:message code="select" /></option>
					<%for (Ctr = 0; Ctr < readyScrTypeArrayC.size(); Ctr++) {
					    vObjAlphaTab = (AlphaSubTabVb) readyScrTypeArrayC.get(Ctr);%>
						<option value="<%=vObjAlphaTab.getAlphaSubTab()%>"><%=vObjAlphaTab.getDescription().trim()%></option>
				   <%}%>
				</select>
				<img src="images/nav_screen_23.png" id="imgAcquisitionReadinessScripts" class="magimg" style="display: none; "
				onclick="fnHashVariables('txtReadDetPop','','<message:message code='acquisitionReadinessScripts'/>')"/>
				<img src="images/Macro_Variable.png" id="popImgReadScriptDetails" class="magMacrovariable" style="cursor:pointer;display: none;"
                 onclick="fnDataScriptPopup('txtReadDetPop','<message:message code='acquisitionReadinessScripts'/>');fnRevDragPopUp();"/>
		     </td>
		   </tr>
		  <tr>
		    <td>
		      <label style="padding-top:10px;display:inherit;font-size:11px !important;">Readiness Script  </label>
		      <textarea name="txtReadDetPop"  id="txtReadDetPop" class="txt"  style="border-radius: 4px !important;margin-top: 5px;border: 1px solid #29abe1;overflow: auto;width:80%;" rows="10"></textarea>
		     </td>
		   </tr> 
		   <tr><td colspan="2" id="tdID"><hr id="hrcol"></td></tr>
		   <tr>
		   <td style="padding-top:10px;"><label style="padding-top:10px;font-size:11px !important;"><message:message code="sourceScriptType"/></label>&nbsp;
		      	<select name="lstsourceTypePop" id="lstsourceTypePop" style="width: 200px;vertical-align:middle;" class='chosen-select'  onchange="fnScriptMacroChange('lstsourceTypePop','imgSourceServerScript','popImgScrScriptDetails','txtsourceDetPop','');">
					<option value="-1"><message:message code="select" /></option>
					<%for (Ctr = 0; Ctr < srcScrTypeArrayC.size(); Ctr++) {
					vObjAlphaTab = (AlphaSubTabVb) srcScrTypeArrayC.get(Ctr);%>
				    <option value="<%=vObjAlphaTab.getAlphaSubTab()%>"><%=vObjAlphaTab.getDescription().trim()%></option>
				<%}%>
			</select>
			<img src="images/nav_screen_23.png" id="imgSourceServerScript" class="magimg" style="display: none;"
				onclick="fnHashVariables('txtsourceDetPop','','<message:message code='sourceServerScript'/>')"/>
				<img src="images/Macro_Variable.png" id="popImgScrScriptDetails" class="magMacrovariable" style="cursor:pointer;display: none;"
                 onclick="fnDataScriptPopup('txtsourceDetPop','<message:message code='sourceServerScript'/>');fnRevDragPopUp();"/>
	      </td>
	      </tr>
	      <tr>
		    <td colspan="1">
		        <label style="padding-top:10px;display:inherit;font-size:11px !important;"><message:message code="sourceScript"/></label>
		     	<textarea name="txtsourceDetPop"  id="txtsourceDetPop" class="txt"   style="border-radius: 4px !important;margin-top: 5px;border: 1px solid #29abe1;overflow: auto;width:80%;"  rows="10"></textarea>
		  	    </td>
		  </tr> 
	      <tr><td colspan="2" id="tdID"><hr id="hrcol"></td></tr>
	      <tr>
		    <td style="padding-top:10px;"><label style="padding-top:10px;font-size:11px !important;"><message:message code="targetScriptType"/></label>&nbsp;
		    	<select name="lsttargetTypePop" id="lsttargetTypePop" style="width: 200px;vertical-align:middle;" class='chosen-select'  onchange="fnScriptMacroChange('lsttargetTypePop','imgTargetServerScript','popImgtrgtScriptDetails','txttargetDetPop','');">
					<option value="-1"><message:message code="select" /></option>
					<%for (Ctr = 0; Ctr < trgScrTypeArrayC.size(); Ctr++) {
						vObjAlphaTab = (AlphaSubTabVb) trgScrTypeArrayC.get(Ctr);%>
						<option value="<%=vObjAlphaTab.getAlphaSubTab()%>"><%=vObjAlphaTab.getDescription().trim()%></option>
					<%}%>
			</select>
			  <img src="images/nav_screen_23.png" id="imgTargetServerScript" class="magimg" style="display: none;"
				onclick="fnHashVariables('txttargetDetPop','','<message:message code='targetServerScript'/>')"/>
			  <img src="images/Macro_Variable.png" id="popImgtrgtScriptDetails" class="magMacrovariable" style="cursor:pointer;display: none;"
                 onclick="fnDataScriptPopup('txttargetDetPop','<message:message code='targetServerScript'/>');fnRevDragPopUp();"/>
	      </td>
	      </tr> 
	      <tr>
		     <td colspan="1">
		      <label style="padding-top:10px;display:inherit;font-size:11px !important;">Target Script</label>
		      <textarea name="txttargetDetPop"  id="txttargetDetPop" class="txt" 
		      style="border-radius: 4px !important;margin-top: 5px;border: 1px solid #29abe1;overflow: auto;width:80%;"  rows="10"></textarea>
		     </td>
		  </tr> 
	      <tr><td colspan="2" id="tdID"><hr id="hrcol"></td></tr>
	      <tr>
		   <td style="padding-top:10px;">
		   		<label style="padding-top:10px;font-size:11px !important;"><message:message code="integrityscripttype"/></label>&nbsp;
		   		<select name="lstintegrityPop" id="lstintegrityPop" style="width: 200px;vertical-align:middle;" class='chosen-select'  onchange="fnScriptMacroChange('lstintegrityPop','imgIntegrityScriptName','popImgintScriptDetails','txtintegrityDetPop','');">
					<option value="-1"><message:message code="select" /></option>
					<%for (Ctr = 0; Ctr < integrityScriptArrayC.size(); Ctr++) {
						 vObjAlphaTab = (AlphaSubTabVb) integrityScriptArrayC.get(Ctr);%>
						<option value="<%=vObjAlphaTab.getAlphaSubTab()%>"><%=vObjAlphaTab.getDescription().trim()%></option>
					<%}%>
				</select>
				  <img src="images/nav_screen_23.png" id="imgIntegrityScriptName" class="magimg" style="display: none;"
		         onclick="fnHashVariables('txtintegrityDetPop','','<message:message code='integrityScriptName'/>')"/>
		    	 <img src="images/Macro_Variable.png" id="popImgintScriptDetails" class="magMacrovariable" style="cursor:pointer;display: none;"
                 onclick="fnDataScriptPopup('txtintegrityDetPop','<message:message code='integrityScriptName'/>');fnRevDragPopUp();"/>
			  </td>
	        </tr>
	     <tr>
		    <td colspan="1">
		   	 <label style="padding-top:10px;display:inherit;font-size:11px !important;">Integrity Script</label>
		     <textarea name="txtintegrityDetPop"  id="txtintegrityDetPop" class="txt"  style="border-radius: 4px !important;margin-top: 5px;border: 1px solid #29abe1;overflow: auto;width:80%;" rows="10"></textarea>
	   </td>
    </tr>  
	</table>
	</div> 	
	 <div id="btnSaveClose"  style="background-color: #D4EEF9 !important;margin-top: 18px;">
		  <table border="0" width="200" align="center" style="background-color: #D4EEF9 !important">
			    <tr>
			      <td id="tdApproverec" width="90">
			        <div align="center" id="imgSave1">
			  	   		<a href="#" style="width: 30px" class="button save savePopUp" onclick="fnScriptsPopUp()" id="buttonSave" title="<message:message code="save"/>"><message:message code="save" /></a>
			        </div>
			        </td>
			        <td id="tdApproverec" width="90">
			        <div align="center" id="imgSave1">
			      		 <a href="#" style="width: 30px" class="button reject closePopUp" onclick="fnScriptClosePopUp()" id="buttonSaveClose" title="<message:message code="close"/>"><message:message code="close" /></a>
			        </div>
			      </td>  
			  </tr>
		  </table>
	 </div>  
</div>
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
	$(function() {
		var intCount = document.frmDataAcq.htxtoffset.value;
		for (intidx=0 ; intidx < intCount ; intidx++){
			$('.dateLastExtraction').datepick();			
		}			
  });
</script>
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
  <style>
.magimg {
    cursor: pointer;
    vertical-align: middle;
}
.white_overlaycontentreviewMapping {
    background-color: #FFFFFF;
    border-top: none;
    display: none;
    z-index: 1002;
    left: 0;
    max-width: 700px;
    min-width: 33%;
    position: absolute;
    right: 0;
    top: 5%;
    width: 350px;
}
#lightcontentConnect{
    z-index: 25 !important;
	background-color: #FFFFFF;
    border-top:none;
    display: none;
    left:0; 
    position: absolute;
    right: 0;
    top: 0;
    width:40%;
    margin:auto;
}
#lightcontentScripts{
    z-index: 25 !important;
	background-color: #FFFFFF;
    border-top:none;
    display: none;
    left:0; 
    position: absolute;
    right: 0;
    top: 0;
    width:40%;
    margin:auto;
}
#lightcontentSelf{
 	 z-index: 25 !important;
	background-color: #FFFFFF;
    border-top:none;
    display: none;
    left:0; 
    position: absolute;
    right: 0;
    top: 0;
    width:40%;
    margin:auto;
}
.white_overlaycontentApp{
    z-index: 25 !important;
	background-color: #FFFFFF;
    border-top:none;
    display: none;
    left:30%; 
    /* max-width: 856px;
    min-width: 40%; */
    position: absolute;
    right: 0;
    top: 5%;
    /* width: 185px;  */
}
#lightcontentreviewMapping {
    background-color: #FFFFFF;
    display: none;
    height: auto;
    position: absolute;
    top: 5%;
    z-index: 26;
}
.black_overlaycontentreviewMapping {
    background-color: #000000;
    display: none;
    height: 100%;
    left: 0;
    opacity: 0.2;
    position: absolute;
    top: 0;
    width: 100%;
}
#lightcontentScripts{
	min-width: 40%;
}
.slidingDivreviewMapping {
    border: 3px solid #34549A;
    border-top: none;
    padding-top: 10px;
}
#commonOverlay{
	opacity:0.6 !important;
}
.chosen-container{
	vertical-align:middle;
}
.magMacrovariable{
    width: 15px !important;
    height: 15px !important;
}
</style>