<%@page import="com.vision.util.CommonUtils"%>
<%@page import="com.vision.vb.MgtCalculationsVb"%>
<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@include file="taglib_includes.jsp"%>
<%@include file="MagnifierFunction.jsp"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@page import="com.vision.util.Constants"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.wb.MenuWb"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.vb.MgtLinesVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@include file="StringUtils.jsp"%>
<%@ page errorPage="error.jsp" session="true"
	import="com.*, java.util.*, java.text.*"%>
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
  	ArrayList<MgtCalculationsVb> mgtLinesList  = null;
  	String strMakerName       = "";
	String strVerifierName    = "";
	NumSubTabVb vObjNumTab   = null;
	MgtLinesVb vObjMain = null;
	ExceptionCode exceptionCode = null;
	AlphaSubTabVb vObjAlphaTab = null;
	ArrayList statusAC = null;
	ArrayList recordIAC = null;
	ArrayList mgtCalculationsAC = null;
	ArrayList<AlphaSubTabVb> mgtLineLevelAC = new ArrayList();
	ArrayList sourceTypeAC = null;
	ArrayList mgtTypeAC = null;
	ArrayList ytdCalculationAC = null;
	ArrayList signChangeAC = null;
	ArrayList<AlphaSubTabVb> betterWorseIndAC = new ArrayList();
	ArrayList conversionAC = null;
	ArrayList<AlphaSubTabVb> operandAC = new ArrayList();
	int queryPopupLength = -1;
	if(session.getAttribute("QueryPopupResult")!=null){
		String listResult =(String) session.getAttribute("QueryPopupResult");
		queryPopupLength = Integer.parseInt(listResult);
	}	
	if(httpses.getAttribute("pageLoadValues") != null){
		List list = (ArrayList)httpses.getAttribute("pageLoadValues");	
		if (list != null && list.size()>0){
			statusAC = (ArrayList) list.get(0);
			recordIAC = (ArrayList) list.get(1);
			sourceTypeAC = (ArrayList) list.get(2);
			mgtTypeAC = (ArrayList) list.get(3);
			ytdCalculationAC = (ArrayList) list.get(4);
		}
	}
	AlphaSubTabVb alphaSubTabVb = new AlphaSubTabVb();
	alphaSubTabVb.setDescription("Better");
	alphaSubTabVb.setAlphaSubTab("B");
	betterWorseIndAC.add(alphaSubTabVb);
	alphaSubTabVb = new AlphaSubTabVb();
	alphaSubTabVb.setDescription("Worse");
	alphaSubTabVb.setAlphaSubTab("W");
	betterWorseIndAC.add(alphaSubTabVb);
	for(int i=1;i<21; i=i+1){
		alphaSubTabVb = new AlphaSubTabVb();
		alphaSubTabVb.setDescription(i+"");
		alphaSubTabVb.setAlphaSubTab(i+"");
		mgtLineLevelAC.add(alphaSubTabVb);
	}
	alphaSubTabVb = new AlphaSubTabVb();
	alphaSubTabVb.setDescription("+");
	alphaSubTabVb.setAlphaSubTab("+");
	operandAC.add(alphaSubTabVb);
	alphaSubTabVb = new AlphaSubTabVb();
	alphaSubTabVb.setDescription("-");
	alphaSubTabVb.setAlphaSubTab("-");
	operandAC.add(alphaSubTabVb);
	
	if("Clear".equalsIgnoreCase(actionType)){
		mgtLinesList = new ArrayList();
		vObjMain = new MgtLinesVb();
		MgtCalculationsVb mgtCalculationsVb = new MgtCalculationsVb();
		mgtLinesList.add(mgtCalculationsVb);
	}
	if(request.getAttribute("QueryResults") != null){
		List queryList = (ArrayList)request.getAttribute("QueryResults");
		actionType = (String)queryList.get(0);
		exceptionCode = (ExceptionCode)queryList.get(1);
		vObjMain = (MgtLinesVb)exceptionCode.getOtherInfo();
		if(exceptionCode.getErrorCode() == 1){
			strSeverity = "S";
			mgtLinesList = (ArrayList)exceptionCode.getResponse(); 
		}else{
			strSeverity = "F";
			strResult = exceptionCode.getErrorMsg(); 
		}
		if(mgtLinesList != null){
			intRecCount = mgtLinesList.size();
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
		vObjMain = (MgtLinesVb)exceptionCode.getOtherInfo();
		actionType = exceptionCode.getActionType();
		mgtLinesList = (ArrayList)exceptionCode.getResponse();
		if(mgtLinesList != null){
		intRecCount = mgtLinesList.size();}
	}
	String strLastMove     = "";
	int intDisplaySize     = Constants.PAGE_DISPLAY_SIZE;
	int intPreviousCount   = 0;
	int intNextCount       = 0;
	long totalRows = vObjMain.getTotalRows();
	int index = (vObjMain.getCurrentPage()==0 ? 1: vObjMain.getCurrentPage());
	ResourceBundle rsb = CommonUtils.getResourceManger();
 	String displayMessage = (((index-1) * pageSize) +1)+"    "+ CommonUtils.getErrorMsg("to ",rsb) +"    "+ ((index * pageSize) > vObjMain.getTotalRows() ? vObjMain.getTotalRows() : (index * pageSize)) +"    "+ CommonUtils.getErrorMsg("of ",rsb) +"    "+ vObjMain.getTotalRows();
%>

<script type="text/javascript" src="js/jquery.dataTables.js"></script>
<script>
actionSeverity = '<%=strSeverity%>';
var dbStatus = '<%=vObjMain.getDbStatus()%>';
screenVerificationReqd = '<%=vObjMain.isVerificationRequired()%>';
actionType = '<%=actionType%>';
isSpecialScreen = true;
mainMaker = '<%=vObjMain.getMaker()%>';
<%if(mgtLinesList != null){%>
dynamicRowsSize = '<%=mgtLinesList.size()%>';
<%if(mgtLinesList.size() == 0){%>
	dynamicRowsSize = 1;
<%}%>
var intInitIndex = <%if(mgtLinesList.size()<=0){%>0<%}else{%><%=mgtLinesList.size() > intDisplaySize ? intDisplaySize : mgtLinesList.size()-1 %><%}%>;
<%}else{%>
	var intInitIndex=0;
	<%if(mgtLinesList == null){%>
		dynamicRowsSize = 1;
	<%}%>
<%}%>
window.history.forward(-1);
function disableKeyFields(booleanValue){
	document.frmMgtLines.txtMgtLine.disabled = booleanValue;
	document.frmMgtLines.lstRecordIndicator.disabled = booleanValue;
	$('#lstRecordIndicator').trigger("liszt:updated");
	if(document.getElementById('lstSourceType').value == 1){
		for( i=0;i <= intInitIndex; i++){
			if($('#htxtnewflag'+i).val()!="true"){
				if(stringHasValue($('#txtSequence'+i).val())){
					document.getElementById("txtSequence"+i).disabled = booleanValue;
					document.getElementById("lstRecordIndicator"+i).disabled = booleanValue;
					$('#lstRecordIndicator'+i).trigger("liszt:updated");
				}
			}
		}
	}
}
function fnSubmitPP(){
	var output=document.getElementById('lightcontent').innerHTML;
	sessionStorage.setItem("popup",output);
	disableKeyFields(false);
	enableFormItems(false);
	document.frmMgtLines.txtMainPageTotalRows.value = 0;
	document.frmMgtLines.txtMainPageInternalStatus.value = 0;
	fnSubmitFormMgt("queryMgtLines.html","frmMgtLines");
}
function fnCopy(){
	document.getElementById('idPreviousActionType').value = 'Copy';
	setDynaProfile(dynamicRowsSize, 'Copy',screenVerificationReqd,currentMaker, pAdd, pModify, pDelete, pInquiry, pVerification);
	disableKeyFields(false);
	if(document.getElementById("divMakerVerifier1")){
		document.getElementById("divMakerVerifier1").style.display='none';
	}
	if($('#lstSourceType').val() == 1){
		$("#divMakerVerifier > table").css('display','none');
 		$("#divMakerVerifier > hr").css('display','none');
	}
}
var ajx_req1;
function fnQuery(){
	$('#txtMgtLine').val($('#txtMgtLine').val().toUpperCase());
	document.getElementById('lightcontentreview').style.display='none';
	document.getElementById('fadecontentreview').style.display='none';
	<%if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length()>0){%>
		sessionStorage.removeItem("popup");
		disableKeyFields(false);
		enableFormItems(false);
		$('#txtMgtLine').removeAttr('disabled');
		$("#txtCsrfPreventionSalt").prop("disabled",false);
		fnSubmitFormMgt("queryMgtLines.html","frmMgtLines");	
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
		queryString = $("#frmMgtLines").serialize();
	    if(ajx_req1){
		  	ajx_req1.abort();
	   	}
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'queryPopupMgtLines.html?'+queryString,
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
	var mgtLine = document.getElementById('txtMgtLine').value;
	
	var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
	var queryString='';
	queryString=queryString+'mgtLine='+mgtLine;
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
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'reviewMgtLines.html?'+queryString,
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
	var mgtLine = document.getElementById('txtMgtLine').value;
	var mgtSequence = document.getElementById('txtSequence'+intIndex).value;
	var queryString='';
	var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
	queryString=queryString+'mgtLine='+mgtLine;
	queryString=queryString+'&mgtSequence='+mgtSequence;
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
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'reviewMgtLinesDetails.html?'+queryString,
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
	fnSubmitFormMgt("clearMgtLines.html","frmMgtLines");
}
var array;
function fnValidate(operation){
	if(!stringHasValue(document.getElementById('txtMgtLine').value)){
		$.msgBox({
		    title:"<message:message code='mgtLine' javaScriptEscape='true' />",
		    content:"<message:message code='alertPleaseentervalueforMgtLine' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() {document.getElementById('txtMgtLine').focus();}
		});
		return false;
	}
	if(!stringHasValue(document.getElementById('txtMgtLineShortDesc').value)){
		$.msgBox({
		    title:"<message:message code='shortDesc' javaScriptEscape='true' />",
		    content:"<message:message code='alertPleaseentervalueforMgtLineShortDescription' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() {document.getElementById('txtMgtLineShortDesc').focus();}
		});
		return false;
	}
	if(!stringHasValue(document.getElementById('txtMgtLineDescription').value)){
		showAlert("<message:message code='description' javaScriptEscape='true' />", "<message:message code='alertPleaseentervalueforMgtLineDescription' javaScriptEscape='true' />", "error", 'txtMgtLineDescription');
		return false;
	}
	if(document.getElementById('lstMgtLineLevel').value == -1){
		showAlert("<message:message code='mgtLineLevel' javaScriptEscape='true' />", "<message:message code='alertPleaseselectvalueforMgtLineLevel' javaScriptEscape='true' />", "error", 'lstMgtLineLevel');
		return false;
	}
	if(document.getElementById('lstSourceType').value == -1){
		showAlert("<message:message code='sourceType' javaScriptEscape='true' />", "<message:message code='alertPleaseselectvalueforSourceType' javaScriptEscape='true' />", "error", 'lstSourceType');
		return false;
	}
	if(document.getElementById('lstMgtType').value == -1){
		showAlert("<message:message code='mgtType' javaScriptEscape='true' />", "<message:message code='alertPleaseselectvalueforMgtType' javaScriptEscape='true' />", "error", 'lstMgtType');
		return false;
	}
	if(document.getElementById('lstYtdCalc').value == -1){
		showAlert("<message:message code='ytdCalculation' javaScriptEscape='true' />", "<message:message code='alertPleaseselectvalueforYtdCalculation' javaScriptEscape='true' />", "error", 'lstYtdCalc');
		return false;
	}
	if(document.getElementById('lstSignChange').value == ''){
		showAlert("<message:message code='signChange' javaScriptEscape='true' />", "<message:message code='alertPleaseselectvalueforSignChange' javaScriptEscape='true' />", "error", 'lstSignChange');
		return false;
	}
	if(document.getElementById('lstBetterWorseInd').value == -1){
		showAlert("<message:message code='betterWorseIndicator' javaScriptEscape='true' />", "<message:message code='alertPleaseselectvalueforBetterWorseIndicator' javaScriptEscape='true' />", "error", 'lstBetterWorseInd');
		return false;
	}
	if(document.getElementById('lstConversion').value == ''){
		showAlert("<message:message code='conversion' javaScriptEscape='true' />", "<message:message code='alertPleaseselectvalueforConversion' javaScriptEscape='true' />", "error", 'lstConversion');
		return false;
	}
	if(document.getElementById('lstMgtStatus').value == '-1'){
		document.getElementById('lstMgtStatus').value = 0;
		$('#lstMgtStatus').trigger("liszt:updated");
	}
	if(document.getElementById('lstSourceType').value == 1){
		var flag = false;
		array= new Array();
		var intCount = document.frmMgtLines.htxtoffset.value;
		for (intidx=0 ; intidx < intCount ; intidx++){
			if(document.getElementById("chk"+intidx).checked){
				flag = true;
				if(!fnDoValidate(intidx)){return false;};
				if(!fnValidateDynamicScreens(operation, pVerification,  currentMaker, 'lstMgtCalsStatus'+ intidx, "lstRecordIndicator"+ intidx, "htxtdatabasestatus"+ intidx, "txtMaker"+ intidx)){return false;};
			}
			array.push(document.getElementById("txtSequence" + intidx).value);
		}
		for(var i=0;i<array.length;i++){
			for(var j=i+1;j<array.length;j++){
				if(array[i]==array[j]){
					$.msgBox({
					    title:"<message:message code='sequence' javaScriptEscape='true' />",
					    content:"<message:message code='alertSequencevalueenteredisalreadypresent' javaScriptEscape='true' />",
					    type:"error"
					});		
					return false;
				}
			}
		}
		if((operation == 'Add' || operation == 'Modify') && flag == false){
			$.msgBox({
				title:"<message:message code='error' javaScriptEscape='true' />",
			    content:"<message:message code='alertatleastonerow' javaScriptEscape='true' />",
			    type:"error"
			});
			return false;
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
			    content:"<message:message code='alertDoyouwantto' javaScriptEscape='true' /> "+content+"<message:message code='alertConfirmMgtDetails' javaScriptEscape='true' />"+"\n"+"<message:message code='alertClickYesProceed' javaScriptEscape='true' />",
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
			    content:"<message:message code='alertDoyouwantto' javaScriptEscape='true' /> "+"<message:message code='delete' javaScriptEscape='true' /> "+"<message:message code='alertConfirmMgtDetails' javaScriptEscape='true' />"+"\n"+"<message:message code='alertClickYesProceed' javaScriptEscape='true' />",
			    type: "confirm",
			    buttons: [{ value: "<message:message code='yes' javaScriptEscape='true' />" }, { value: "<message:message code='no' javaScriptEscape='true' />" }],
			    success: function (result) {
			        if (result == "<message:message code='yes' javaScriptEscape='true' />") {
			        	fnSubmitFormMgt("deleteMgtLines.html","frmMgtLines");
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
		fnSubmitFormMgt("rejectMgtLines.html","frmMgtLines");
	else
		fnSubmitFormMgt("approveMgtLines.html","frmMgtLines");
}
function fnDoValidate(intidx){
    if(!stringHasValue(document.getElementById('txtSequence'+ intidx).value)){
		showAlert("<message:message code='sequence' javaScriptEscape='true' />", "<message:message code='alertPleaseEnterValueForSequence' javaScriptEscape='true' />", "error", 'txtSequence'+ intidx);	
		return false;
    }
    if(document.getElementById('lstOperand'+ intidx).value == -1){
		showAlert("<message:message code='operand' javaScriptEscape='true' />", "<message:message code='alertPleaseselectvalueforOperand' javaScriptEscape='true' />", "error", 'lstOperand'+ intidx);		
		return false;
    }
    if(!stringHasValue(document.getElementById('txtMgtLineStart'+ intidx).value)){
		showAlert("<message:message code='mgtLineStart' javaScriptEscape='true' />", "<message:message code='alertPleaseentervalueforMgtLineStart' javaScriptEscape='true' />", "error", 'txtMgtLineStart'+ intidx);		
		return false;
    }
    if(!stringHasValue(document.getElementById('txtMgtLineEnd'+ intidx).value)){
		showAlert("<message:message code='mgtLineEnd' javaScriptEscape='true' />", "<message:message code='alertPleaseentervalueforMgtLineEnd' javaScriptEscape='true' />", "error", 'txtMgtLineEnd'+ intidx);		
		return false;
    }
    if(document.getElementById('txtMgtLineEnd'+ intidx).value < document.getElementById('txtMgtLineStart'+ intidx).value){
		showAlert("<message:message code='mgtLineEnd' javaScriptEscape='true' />", "<message:message code='alertMgtLineEndmustbegreaterthanMgtLineStart' javaScriptEscape='true' />", "error", 'txtMgtLineEnd'+ intidx);		
		return false;
    } 
    if (document.getElementById('lstMgtCalsStatus'+ intidx).value == -1){
    	document.getElementById('lstMgtCalsStatus'+ intidx).value = 0;
    	$('#lstMgtCalsStatus'+ intidx).trigger("liszt:updated");
    }
	return true;
}

function fnAdd(){
	if(fnValidate('Add')){
		if(document.getElementById('lstMgtStatus').value != 0){
			$.msgBox({
			    title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertAdditionofonlyactiverecordisallowed' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstMgtStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstMgtStatus').focus(); }
			});
			return;
		}
		fnSubmitFormMgt("addMgtLines.html","frmMgtLines");
	}
}
function fnModify(){
	if(fnValidate('Modify')){
		if(dbStatus == 9 && document.getElementById('lstMgtStatus').value == 9){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertCannotmodifyadeletedrecord' javaScriptEscape='true' />", 'error', 'lstMgtStatus');			
			return false;
		}
		if(document.getElementById('lstRecordIndicator').value == 3){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertDeletePendingrecordscannotbemodified' javaScriptEscape='true' />", 'error', 'lstMgtStatus');			
			return false;
		}
		if(document.getElementById('lstMgtStatus').value == 9){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertDeleteStatuscannotbesetthroughModifyoption' javaScriptEscape='true' />", 'error', 'lstMgtStatus');
			return false;
		}
		if ((!(dbStatus == 0)) && (!(document.getElementById('lstMgtStatus').value == 0))){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertModifyallowedonlyforActiveRecord' javaScriptEscape='true' />", 'error', 'lstMgtStatus');			
			return false;
		}
		if(document.getElementById('lstRecordIndicator').value == 2 && (document.getElementById('lstMgtStatus').value == 1 
						|| document.getElementById('lstMgtStatus').value == 9 || document.getElementById('lstMgtStatus').value == 2)){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertOnlyactiverecordisallowedforAddPending' javaScriptEscape='true' />", 'error', 'lstMgtStatus');			
			return false;
		}
		if(document.getElementById('lstRecordIndicator').value == 2 && document.getElementById('lstMgtStatus').value !=0){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertOnlyactiverecordisallowedforAddPending' javaScriptEscape='true' />", 'error', 'lstMgtStatus');			
			return false;
		}
		if(document.getElementById('lstRecordIndicator').value == -1 && document.getElementById('lstMgtStatus').value != 0){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertAdditionofonlyactiverecordisallowed' javaScriptEscape='true' />", 'error', 'lstMgtStatus');			
			return false;
		}
		fnSubmitFormMgt("modifyMgtLines.html","frmMgtLines");
	}
}
function fnDelete(){
	if(fnValidate('Delete')){
		fnSubmitFormMgt("deleteMgtLines.html","frmMgtLines");
	}
}
function fnReject(){
	if(fnValidate('Reject')){
		fnSubmitFormMgt("rejectMgtLines.html","frmMgtLines");
	}
}
function fnApprove(){
	if(fnValidate('Approve')){
		fnSubmitFormMgt("approveMgtLines.html","frmMgtLines");
	}
}
function fnChangedRecord(intRecordno) {
	document.getElementById("chk"+intRecordno).checked = true;
}
function positionCheck(pos){
	if((pos == 0) || (pos == 1) || (pos == 2) || (pos == 3) || (pos == 4) || (pos == 5) || (pos == 6) || (pos == 7) || (pos == 8) || (pos == 9)){
		return false;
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
			$('#gridtableID > tbody').append('<tr id="'+intIndex+'" class="'+cls+'"><td align="center">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td></tr>');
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
    td8.align='center';
    td9.align='center';
    td10.align='center';
    
    td1.innerHTML="<input class=checkbox type=checkbox name='chk" + intIndex + "' id='chk" + intIndex + "' >";     
    td2.innerHTML="<input class=' x-form-text x-form-field' type='text' name='txtSequence"+ intIndex + "' id='txtSequence"+ intIndex + "' value='' style='text-align:right;width:93%' size=2 maxlength=3 onkeypress='return blockNonNumbers(this, event, false, false);' onBlur='fnOnlyInt(event, this);fnChangedRecord("+ intIndex +");' >";
	
	strInnerHtml = "<select class='chosen-select' style='width:100%' name='lstOperand"+ intIndex + "'  id='lstOperand"+ intIndex + "' onChange=\"fnChangedRecord('"+ intIndex +"',this);\" size=1>";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code='select'/></option>";
    <% for (int intidx = 0; intidx < operandAC.size(); intidx++){%>
    	<%AlphaSubTabVb frAlphaTab = (AlphaSubTabVb) operandAC.get(intidx);%>
	    	strInnerHtml = strInnerHtml + "<option value = '<%=frAlphaTab.getAlphaSubTab()%>' ><%=frAlphaTab.getDescription()%></option>";
     <%}%>
    strInnerHtml = strInnerHtml + " </select>"; 
    td3.innerHTML= strInnerHtml;
    
	strInnerHtml = "<input class=' x-form-text x-form-field' type='text' name='txtMgtLineStart"+ intIndex + "' id='txtMgtLineStart"+ intIndex + "' value='' style='text-transform: uppercase;width:76%' maxlength=7 onKeyup='return fnEnterAlphaNumber(event,this);' onkeypress='return fnEnterAlphaNumber(event,this);' onBlur='fnEnterOnlyAlpha(event, this);fnChangedRecord("+ intIndex +");' >"
    strInnerHtml = strInnerHtml +"&nbsp;<img class='magimg' src='images/nav_screen_23.png' id='imgMgtLineStart"+intIndex+"' onClick=\"fnMgtLinesMag('txtMgtLineStart"+ intIndex + "','<message:message code='mgtLines'/>')\" style='cursor:pointer;' >";
    td4.innerHTML= strInnerHtml;
    
    strInnerHtml = "<input class=' x-form-text x-form-field' type='text' name='txtMgtLineEnd"+ intIndex + "' id='txtMgtLineEnd"+ intIndex + "' value='' style='text-transform: uppercase;width:76%' maxlength=7 onKeyup='return fnEnterAlphaNumber(event,this);' onkeypress='return fnEnterAlphaNumber(event,this);' onBlur='fnEnterOnlyAlpha(event, this);fnChangedRecord("+ intIndex +");' >"
    strInnerHtml = strInnerHtml +"&nbsp;<img class='magimg' src='images/nav_screen_23.png' id='imgMgtLineEnd"+intIndex+"' onClick=\"fnMgtLinesMag('txtMgtLineEnd"+ intIndex + "','<message:message code='mgtLines'/>')\" style='cursor:pointer;' >";
    td5.innerHTML= strInnerHtml;
    
    strInnerHtml = "<select class='chosen-select' style='width:100%' name='lstMgtCalsStatus"+ intIndex + "'  id='lstMgtCalsStatus"+ intIndex + "' onChange=\"fnChangedRecord('"+ intIndex +"',this);\" size=1>";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code='select'/></option>";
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
    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtDateCreated" + intIndex + "' id = 'htxtDateCreated" + intIndex + "'> ";
    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtDateLastModified" + intIndex + "' id = 'htxtDateLastModified" + intIndex + "'> ";
    td6.innerHTML= strInnerHtml;    
    
    strInnerHtml = "<select class='chosen-select'  style='width:100%' name='lstRecordIndicator"+ intIndex + "' id='lstRecordIndicator"+ intIndex + "' onChange=\"fnChangedRecord('"+ intIndex +"',this);\" size=1>";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code='select'/></option>";
    <% for (int intidx = 0; intidx < recordIAC.size(); intidx++){%>
    	<%NumSubTabVb frNumTab = (NumSubTabVb) recordIAC.get(intidx);%>
	    	strInnerHtml = strInnerHtml + "<option value = '<%=frNumTab.getNumSubTab()%>' ><%=frNumTab.getDescription()%></option>";
     <%}%>
    strInnerHtml = strInnerHtml + " </select>";
	td7.innerHTML= strInnerHtml;
	    //Maker
    td8.innerHTML= "<label type=text style='text-align:center;width: 50px;color:#000;' name='txtMaker" + intIndex + "' id='txtMaker" + intIndex + "'/>";
    //Verifier
    td9.innerHTML= "<label type=text style='text-align:center;width: 50px;color:#000;' name='txtVerifier" + intIndex + "' id='txtVerifier" + intIndex + "' />";
	if(enableA == true || enableA =="true"){
		td10.innerHTML=" <a  onClick='javascript:fnReviewView("+intIndex+");fnRevDrag();' style='cursor:hand;color:#4D6096;' href='#' name='Review"+intIndex+"'><message:message code='view' /></a>"; 
	}else{
    	td10.innerHTML= " <a  style='color: gray;'><message:message code='view' /></a>";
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
		}else{
			tableObj.getElementsByTagName('tbody')[0].appendChild(e1);
		}
	}
}
function fnExtraRecAdder(Obj){
    elename = '';
	var intidx = 0
	var check = 0;
	var intCount = document.frmMgtLines.htxtoffset.value;
	for (intidx=intCount-1 ; intidx < intCount ; intidx++){
		check = 0;
		if(!fnDoValidate(intidx)){return false;};
	}
	intidx = intidx + 1;
	addControls(intidx-1,false,true);
	elename = "htxtrecordflag" + (intidx-1);
	document.frmMgtLines.htxtoffset.value = intidx;
	document.getElementById(elename).value = '0';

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
	var index = parseInt(document.getElementById("txtMainPageCurrentPage").value);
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
	fnSubmitFormMgt("queryMgtLines.html","frmMgtLines");
}
function enableFormItems(booleanValue){
	var limit = document.frmMgtLines.elements.length;
	for (i=0;i<limit;i++) {
		document.frmMgtLines.elements[i].disabled = booleanValue;
	}
	var intCount = document.frmMgtLines.htxtoffset.value;

}
function fnMgtLinesMag(mgtLine,title){
	if(document.getElementById('lstMgtLineLevel').value == -1){
		showAlert("<message:message code='mgtLineLevel' javaScriptEscape='true' />", "<message:message code='alertPleaseselectvalueforMgtLineLevel' javaScriptEscape='true' />", "error", 'lstMgtLineLevel');
		return false;
	}
	var mgtLevel = document.getElementById('lstMgtLineLevel').value;
	fnMgtLines(mgtLine,'',mgtLevel,title);
}
function fnSourceType(){
	if(document.getElementById('lstSourceType').value == 1){
		document.getElementById('gridCalculation').style.display='block';
		document.getElementById('addRowGrid').style.display = 'block';
		table.fnAdjustColumnSizing(false);
		var t = setTimeout(function () { table.fnAdjustColumnSizing(false);}, 100);
	}else{
		document.getElementById('gridCalculation').style.display='none';
		document.getElementById('addRowGrid').style.display = 'none';
	}
}
function getDataTab(){
	var cenH=$('#center').parent().height();
	var mvH=0;
	var pagH=0;
	var disTabH=46;
	var tabH=0;
	var actH=0;
	
	if($('#tableID').length>0){
		tabH=$('#tableID').height()+30;
	}
	if($('#divMakerVerifierInner').length>0){
		mvH=$('#divMakerVerifierInner').height();
	}
	if($('#divMakerVerifier')){
		pagH=$('#divMakerVerifier').height();
	}
	var dataH=cenH - (tabH + pagH + mvH + disTabH); 
	table=$('.display').dataTable( {
		"scrollY":""+dataH+"px",
		"scrollCollapse": true,
		"paging": false,
		"searching": false,
		"info": false,
		"ordering": false,
		"destroy": false,
		"bAutoWidth": false,
		"columns": [
                  { width: "3%" },
                  { width: "10%" },
                  { width: "15%" },
                  { width: "13%" },
                  { width: "13%" },
                  { width: "10%" },
                  { width: "15%" },
                  { width: "7%" },
                  { width: "7%" },
                  { width: "7%" }
              ]
	     });
	table.fnAdjustColumnSizing(false);
	var t = setTimeout(function () { table.fnAdjustColumnSizing(false);}, 100);
}

$(document).ready(function(){
	document.getElementById('gridCalculation').style.display='none';
	if(document.getElementById('lstSourceType').value == 1){
		document.getElementById('gridCalculation').style.display='block';
		document.getElementById('addRowGrid').style.display = 'block';
	}else{
		document.getElementById('gridCalculation').style.display='none';
		document.getElementById('addRowGrid').style.display = 'none';
	}	
	getDataTab();
	$(window).resize( function () {
		table.fnAdjustColumnSizing(false);
		var t = setTimeout(function () { table.fnAdjustColumnSizing(false);}, 100);
    });
});
</script>
<form method="POST" name="frmMgtLines" id="frmMgtLines">
	<input type="hidden" name="MainPageInternalStatus"
		id="txtMainPageInternalStatus"
		value="<%=vObjMain.getInternalStatus() %>" /> <input type="hidden"
		name="MainPageCurrentPage" id="txtMainPageCurrentPage"
		value="<%=vObjMain.getCurrentPage() %>" /> <input type="hidden"
		name="MainPageTotalRows" id="txtMainPageTotalRows"
		value="<%=vObjMain.getTotalRows() %>" /> <input type="hidden"
		name="txtRecodCount" value="<%=intRecCount%>" /> <input type="hidden"
		name="isPagination" id="isPagination" value="false" /> <input
		type="hidden" name="htxtoffset"
		value="<%=intRecCount == 0 ? 1: intRecCount%>"> <input
		type="hidden" id="txtPendingRecordsCount"
		value="<%= vObjMain.getPendingRecordsCount()%>" /> <input
		type="hidden" id="txtOffsetRecordsCount"
		value="<%= vObjMain.getCalculationRecordsCount()%>" /> <input
		type="hidden" name="dateCreation"
		value="<%= vObjMain.getDateCreation()%>" /> <input type="hidden"
		id="txtActionType" value="<%= actionType%>" /> <input type="hidden"
		id="idPreviousActionType" name="previousActionType" /> 
	<input type="hidden" name="maker" value="<%=vObjMain.getMaker()%>" /> <input
		type="hidden" name="verifier" value="<%=vObjMain.getVerifier()%>" />
		<input type="hidden" name="dateLastModified" value="<%=vObjMain.getDateLastModified()%>"/>
			<input type="hidden" name="csrfPreventionSalt" id="txtCsrfPreventionSalt" value="<c:out value='${csrfPreventionSalt}'/>"/>
	<table width="100%" cellspacing="0" cellpadding="0" border="0"
		id="tableID">
		<tr>
			<td nowrap><message:message code="recordIndicator" /></td>
			<td><select class='chosen-select' name="recordIndicator"
				id="lstRecordIndicator" style="width: 383px;">
					<option value="-1"><message:message code="select" /></option>
					<% for (Ctr = 0; Ctr < recordIAC.size(); Ctr++){
				vObjNumTab = (NumSubTabVb) recordIAC.get(Ctr);
				if (vObjMain.getRecordIndicator()== vObjNumTab.getNumSubTab()){%>
					<option Selected value="<%=vObjNumTab.getNumSubTab()%>">
						<%=vObjNumTab.getDescription().trim()%></option>
					<%}else{%>
					<option value="<%=vObjNumTab.getNumSubTab()%>">
						<%=vObjNumTab.getDescription().trim()%></option>
					<%}}%>
			</select></td>
		</tr>
		<tr>
			<td id="tdID" nowrap><message:message code="status" /></td>
			<td id="tdID"><select class='chosen-select' name="mgtStatus"
				id="lstMgtStatus" style="width: 383px;">
					<option value="-1"><message:message code="select" /></option>
					<% for (Ctr = 0; Ctr < statusAC.size(); Ctr++){
					vObjNumTab = (NumSubTabVb) statusAC.get(Ctr);
					if (vObjMain.getMgtStatus()== vObjNumTab.getNumSubTab()){%>
					<option Selected value="<%=vObjNumTab.getNumSubTab()%>">
						<%=vObjNumTab.getDescription().trim()%></option>
					<%}else{%>
					<option value="<%=vObjNumTab.getNumSubTab()%>">
						<%=vObjNumTab.getDescription().trim()%></option>
					<%}}%>
			</select></td>
		</tr>
		<tr>
			<td nowrap id="tdID"><message:message code="mgtLine" />&nbsp;<span
				style="color: red;">*</span></td>
			<td id="tdID"><input type="text"
				style="width: 375px; text-transform: uppercase" autocomplete="off"
				size="25" onblur="return fnEnterAlphaNumber(event, this);"
				onkeyup="return fnEnterAlphaNumber(event, this);"
				onkeypress="return fnEnterAlphaNumber(event, this);" maxlength="7"
				value="<%=vObjMain.getMgtLine()%>" id="txtMgtLine" name="mgtLine"
				class=" x-form-text x-form-field"></td>
			<td nowrap id="tdID"><message:message code="shortDesc" /></td>
			<td id="tdID"><input type="text" style="width: 375px;"
				autocomplete="off" size="25" maxlength="20"
				value="<%=vObjMain.getMgtLineShortDesc()%>" id="txtMgtLineShortDesc"
				name="mgtLineShortDesc" class=" x-form-text x-form-field"></td>
		</tr>
		<tr>
			<td nowrap id="tdID"><message:message code="description" /></td>
			<td id="tdID"><input type="text" style="width: 375px;"
				autocomplete="off" size="25" maxlength="45"
				value="<%=vObjMain.getMgtLineDescription()%>"
				id="txtMgtLineDescription" name="mgtLineDescription"
				class=" x-form-text x-form-field"></td>
		</tr>
		<tr>
			<td nowrap id="tdID"><message:message code="mgtLineLevel" /></td>
			<td id="tdID"><select class='chosen-select' name="mgtLineLevel"
				id="lstMgtLineLevel" style="width: 383px;">
					<option value="-1"><message:message code="select" /></option>
					<% for (Ctr = 0; Ctr < mgtLineLevelAC.size(); Ctr++){
				vObjAlphaTab = (AlphaSubTabVb) mgtLineLevelAC.get(Ctr);
				if (vObjMain.getMgtLineLevel() == (Integer.parseInt(vObjAlphaTab.getAlphaSubTab()))){%>
					<option Selected value="<%=vObjAlphaTab.getAlphaSubTab()%>">
						<%=vObjAlphaTab.getDescription().trim()%></option>
					<%}else{%>
					<option value="<%=vObjAlphaTab.getAlphaSubTab()%>">
						<%=vObjAlphaTab.getDescription().trim()%></option>
					<%}}%>
			</select></td>
			<td nowrap id="tdID"><message:message code="description" /></td>
			<td id="tdID"><input type="text" style="width: 375px;"
				autocomplete="off" size="25" maxlength="45" readonly="readonly"
				value="<%=vObjMain.getMgtLineLevelDesc()!=null?vObjMain.getMgtLineLevelDesc():""%>" id="txtMgtLineLevelDesc"
				name="mgtLineLevelDesc" class=" x-form-text x-form-field"></td>
		</tr>
		<tr>
			<td nowrap id="tdID"><message:message code="sourceType" /></td>
			<td id="tdID"><select class='chosen-select'
				onchange="fnSourceType()" name="sourceType" id="lstSourceType"
				style="width: 383px;">
					<option value="-1"><message:message code="select" /></option>
					<% for (Ctr = 0; Ctr < sourceTypeAC.size(); Ctr++){
				vObjNumTab = (NumSubTabVb) sourceTypeAC.get(Ctr);
				if (vObjMain.getSourceType()== vObjNumTab.getNumSubTab()){%>
					<option Selected value="<%=vObjNumTab.getNumSubTab()%>">
						<%=vObjNumTab.getDescription().trim()%></option>
					<%}else{%>
					<option value="<%=vObjNumTab.getNumSubTab()%>">
						<%=vObjNumTab.getDescription().trim()%></option>
					<%}}%>
			</select></td>
			<td nowrap id="tdID"><message:message code="mgtType" /></td>
			<td id="tdID"><select class='chosen-select' name="mgtType"
				id="lstMgtType" style="width: 383px;">
					<option value="-1"><message:message code="select" /></option>
					<% for (Ctr = 0; Ctr < mgtTypeAC.size(); Ctr++){
				vObjNumTab = (NumSubTabVb) mgtTypeAC.get(Ctr);
				if (vObjMain.getMgtType() == vObjNumTab.getNumSubTab()){%>
					<option Selected value="<%=vObjNumTab.getNumSubTab()%>">
						<%=vObjNumTab.getDescription().trim()%></option>
					<%}else{%>
					<option value="<%=vObjNumTab.getNumSubTab()%>">
						<%=vObjNumTab.getDescription().trim()%></option>
					<%}}%>
			</select></td>
		</tr>
		<tr>
			<td nowrap id="tdID"><message:message code="ytdCalculation" /></td>
			<td id="tdID"><select class='chosen-select' name="ytdCalc"
				id="lstYtdCalc" style="width: 383px;">
					<option value="-1"><message:message code="select" /></option>
					<% for (Ctr = 0; Ctr < ytdCalculationAC.size(); Ctr++){
				vObjNumTab = (NumSubTabVb) ytdCalculationAC.get(Ctr);
				if (vObjMain.getYtdCalc() == vObjNumTab.getNumSubTab()){%>
					<option Selected value="<%=vObjNumTab.getNumSubTab()%>">
						<%=vObjNumTab.getDescription().trim()%></option>
					<%}else{%>
					<option value="<%=vObjNumTab.getNumSubTab()%>">
						<%=vObjNumTab.getDescription().trim()%></option>
					<%}}%>
			</select></td>
			<td id="tdID"><message:message code="signChange" /></td>
			<td id="tdID"><select class='chosen-select' name="signChange"
				id="lstSignChange" style="width: 383px;">
					<option value=""><message:message code="select" /></option>
					<option value="1"
						<%if(1 == vObjMain.getSignChange() && "Clear".equalsIgnoreCase(actionType) != true){ %>
						selected <%} %>>1</option>
					<option value="-1"
						<%if(-1 == vObjMain.getSignChange() && "Clear".equalsIgnoreCase(actionType) != true){ %>
						selected <%} %>>-1</option>
			</select></td>
		</tr>
		<tr>
			<td nowrap id="tdID"><message:message
					code="betterWorseIndicator" /></td>
			<td id="tdID"><select class='chosen-select'
				name="betterWorseInd" id="lstBetterWorseInd" style="width: 383px;">
					<option value="-1"><message:message code="select" /></option>
					<% for (Ctr = 0; Ctr < betterWorseIndAC.size(); Ctr++){
				vObjAlphaTab = (AlphaSubTabVb) betterWorseIndAC.get(Ctr);
				if (vObjMain.getBetterWorseInd().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
					<option Selected value="<%=vObjAlphaTab.getAlphaSubTab()%>">
						<%=vObjAlphaTab.getDescription().trim()%></option>
					<%}else{%>
					<option value="<%=vObjAlphaTab.getAlphaSubTab()%>">
						<%=vObjAlphaTab.getDescription().trim()%></option>
					<%}}%>
			</select></td>
			<td id="tdID"><message:message code="conversion" /></td>
			<td id="tdID"><select class='chosen-select' name="conversion"
				id="lstConversion" style="width: 383px;">
					<option value=""><message:message code="select" /></option>
					<option value="Y"
						<%if("Y".equalsIgnoreCase(vObjMain.getConversion()) && "Clear".equalsIgnoreCase(actionType) != true){ %>
						selected <%} %>><message:message code="yes" /></option>
					<option value="N"
						<%if("N".equalsIgnoreCase(vObjMain.getConversion()) && "Clear".equalsIgnoreCase(actionType) != true){ %>
						selected <%} %>><message:message code="no" /></option>
			</select></td>
		</tr>
	</table>
	<div id="gridCalculation">
		<table class="display" id="gridtableID">
			<thead>
				<tr>
					<th style="width: 3%" class="ui-state-default" nowrap><input
						class=checkbox type="checkbox" name="chkAll" id="chkAll"
						onClick="javascript:fnCheckAll('chkAll')" /></th>
					<th style="width: 10%" class="ui-state-default" nowrap><message:message
							code="sequence" />&nbsp;<font color="#FF0000">*</font></th>
					<th style="width: 15%" class="ui-state-default" nowrap><message:message
							code="operand" /></th>
					<th style="width: 13%" class="ui-state-default" nowrap><message:message
							code="mgtLineStart" /></th>
					<th style="width: 13%" class="ui-state-default" nowrap><message:message
							code="mgtLineEnd" /></th>
					<th style="width: 10%" class="ui-state-default" nowrap><message:message
							code="status" /></th>
					<th style="width: 15%" class="ui-state-default" nowrap><message:message
							code="recordIndicator" /></th>
					<th style="width: 7%" class="ui-state-default" nowrap><message:message
							code="maker" /></th>
					<th style="width: 7%" class="ui-state-default" nowrap><message:message
							code="verifier" /></th>
					<th style="width: 7%" class="ui-state-default" nowrap><message:message
							code="review" /></th>
				</tr>
			</thead>
			<tbody></tbody>
		</table>
		<script>
<%if(mgtLinesList!=null && actionType.equalsIgnoreCase("Clear")==false){%>
	<%if (actionType.equalsIgnoreCase("Clear") == false && mgtLinesList.size() > 0){%>
		document.frmMgtLines.htxtoffset.value = <%=mgtLinesList.size()%>
		<%int intidx = 0;
		for(MgtCalculationsVb mgtCalculationsVb : mgtLinesList){
			if(intidx > 0){ %> 
				<%-- changeAddImage('<%=intidx-1%>'); --%> 
			<%}%>
			<%if(mgtCalculationsVb.getRecordIndicator() == 1){
				if("S".equalsIgnoreCase(strSeverity) && !"QueryResults".equalsIgnoreCase(actionType)){%>
					addControls(<%=intidx%>,false,false);
				<%}else{%>
					addControls(<%=intidx%>,true,true);
				<%}%>
			<%}else{%>
				addControls(<%=intidx%>,false,true);
			<%}
				if (mgtCalculationsVb.isChecked()){ %>
	        	document.getElementById("chk" + <%=intidx%>).checked = true;
	         <%}%>
				document.getElementById("txtSequence"+<%=intidx%>).value = "<%=mgtCalculationsVb.getMgtSequence()%>";
				document.getElementById("lstOperand"+<%=intidx%>).value = "<%=mgtCalculationsVb.getOperand() %>";			
				document.getElementById("txtMgtLineStart"+<%=intidx%>).value = "<%=mgtCalculationsVb.getMgtLineStart()%>";
				document.getElementById("txtMgtLineEnd"+<%=intidx%>).value = "<%=mgtCalculationsVb.getMgtLineEnd()%>";
				document.getElementById("lstMgtCalsStatus"+<%=intidx%>).value = "<%=mgtCalculationsVb.getMgtCalcStatus()%>";
				document.getElementById("htxtdatabasestatus"+<%=intidx%>).value = "<%=mgtCalculationsVb.getMgtCalcStatus()%>";
				document.getElementById("htxtnewflag" + <%=intidx%>).value="<%=mgtCalculationsVb.isNewRecord()%>";
	            document.getElementById("lstRecordIndicator" + <%=intidx%>).value = "<%=mgtCalculationsVb.getRecordIndicator()%>";
	     		document.getElementById("htxtdatabaserecodindicator" + <%=intidx%>).value="<%=mgtCalculationsVb.getRecordIndicator()%>";
	     		document.getElementById("htxtDateLastModified"+<%=intidx%>).value = "<%=mgtCalculationsVb.getDateLastModified()%>";
	     		document.getElementById("txtMaker" + <%=intidx%>).innerHTML = "<%=mgtCalculationsVb.getMaker()!=0?""+mgtCalculationsVb.getMaker():""%>";
	     		document.getElementById("txtVerifier" + <%=intidx%>).innerHTML = "<%=mgtCalculationsVb.getVerifier()!=0?""+mgtCalculationsVb.getVerifier():""%>";
	     		document.getElementById("htxtDateCreated"+<%=intidx%>).value = "<%=mgtCalculationsVb.getDateCreation()%>";
				document.getElementById("htxtMaker" + <%=intidx%>).value =  "<%=mgtCalculationsVb.getMaker()!=0?""+mgtCalculationsVb.getMaker():""%>";
				document.getElementById("htxtVerifier" + <%=intidx%>).value = "<%=mgtCalculationsVb.getVerifier()!=0?""+mgtCalculationsVb.getVerifier():""%>";		
		<%intidx++;
		}
	}else if(vObjMain.getSourceType() == 1 && (mgtLinesList != null && mgtLinesList.size() == 0)){%>
		addControls(0,false,true);
		<%for(intRecCount=1;intRecCount<21;intRecCount++){
		%>
			$('#gridtableID > tbody').append('<tr id="<%=intRecCount%>" <%if((intRecCount)%2 ==0){%> class="row1" <%}else{%> class="row2"<%}%>><td align="center">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td></tr>'); 
		<%}
	}
	if(vObjMain.getSourceType() == 1 && mgtLinesList.size() < 20 && mgtLinesList.size() != 0){
		for(intRecCount=intRecCount+1;intRecCount<21;intRecCount++){
		%>
			$('#gridtableID > tbody').append('<tr id="<%=intRecCount-1%>" <%if((intRecCount-1)%2 ==0){%> class="row1" <%}else{%> class="row2"<%}%>><td align="center">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td></tr>'); 
		<%}
	}
} else {%>
	createControls(20, addProfile);
<%}%>
</script>
	</div>
	<div width="100%" id="divMakerVerifier">
		<div id="addRowGrid" style="display: none;">
			<a href="#" title="Add Row"
				onclick="javascript:fnExtraRecAdder(this);" class="msgButton"
				style="text-decoration: none; margin: 0px !important; border-radius: 0px !important;"><message:message
					code="addRow" /></a>
		</div>
		<%
			if (mgtLinesList == null) {
				intRecCount = 0;
			}
		%>
		<%
		if(mgtLinesList != null){
			if (mgtLinesList.size() > 0 && "S".equalsIgnoreCase(strSeverity)) {
			%>
			<hr id="hrcol">
			<table style="font-family: Arial; font-weight: bold;" border="0"
				width="100%" cellspacing=0>
				<tr>
					<td width="90%" style="visibility: visible; color: #000;">&nbsp;&nbsp;
						<message:message code="displayingRecords" /> <%=displayMessage%>
					</td>
					<%
						if (index > 1) {
					%>
					<td width="100" class="rgt"
						style="visibility: visible; cursor: pointer;"><img
						id="imgprevious" onclick="navPage(-1)" src="images/prev_on.gif"
						title="<message:message code="clickToMovePrevious" />"
						style="cursor: hand;"></td>
					<%
						} else {
					%>
					<td width="100" class="rgt" style="visibility: visible;"><img
						id="imgprevious" onclick="" src="images/prev_off.gif" title="">
					</td>
					<%
						}
							if ((index * pageSize) < totalRows) {
					%>
					<td width="100" class="left"
						style="visibility: visible; cursor: pointer;"><img
						id="imgprevious" onclick="navPage(1);" src="images/next_on.gif"
						title="<message:message code="clickToMoveNext" />"
						style="cursor: hand;"></td>
					<%
						} else {
					%>
					<td width="100" class="left" style="visibility: visible;"><img
						id="imgprevious" onclick="" src="images/next_off.gif" title="">
					</td>
					<%
						}
							if (intRecCount > intDisplaySize)
								intRecCount = intDisplaySize;
					%>
				</tr>
			</table>
		<%
			}
		}
		%>
	</div>
</form>

<%
	if (actionType.equals("Clear") != true
			&& (strSeverity == "S" || strSeverity == "")) {
%>
<div id="divMakerVerifier1">
	<div id="divMakerVerifierInner">
		<table border="0" cellpadding="0" cellspacing="0" id="makerTable1"
			width="98%">
			<tr style="background-color: #C9D8EB;">
				<td nowrap width="43.3%"
					style="padding-left: 10px; padding-top: 3px; padding-bottom: 3px;">
					<b><message:message code="maker" />&nbsp;&nbsp;&nbsp;:&nbsp;&nbsp;</b>
					<%
						if (vObjMain.getMaker() != 0) {
					%> <%=vObjMain.getMaker()%> <input
					type="hidden" name="htxtmainverifier"
					value="<%=vObjMain.getMaker()%>" />
					<%
						}
					%>
				</td>
				<td nowrap width="33.3%"
					style="padding-top: 3px; padding-bottom: 3px;"><b><message:message
							code="name" />&nbsp;:&nbsp;&nbsp;</b> <%
 	if (vObjMain.getMaker() != 0) {
 %>
					<%=vObjMain.getMakerName()%> <%
 	}
 %> <input type="hidden"
					name="makerName" value="<%=vObjMain.getMakerName()%>" /></td>
				<td nowrap
					style="float: right; padding-top: 3px; padding-bottom: 3px; padding-right: 10px;">
					<div style="width: 190px; text-align: left;">
						<b><message:message code="dateCreated" />&nbsp;&nbsp;:&nbsp;&nbsp;</b>
						<%=vObjMain.getDateCreation()%>
						<input type="hidden" name="dateCreation"
							value="<%=vObjMain.getDateCreation()%>" />
					</div>
				</td>
			</tr>
		</table>
		<table border="0" cellpadding="0" cellspacing="0" id="makerTable1"
			width="98%">
			<tr style="background-color: #C9D8EB;">
				<td nowrap width="43.3%"
					style="padding-left: 10px; padding-top: 3px; padding-bottom: 3px;">
					<b><message:message code="verifier" />&nbsp;:&nbsp;&nbsp;</b> <%
 	if (vObjMain.getVerifier() != 0) {
 %>
					<%=vObjMain.getVerifier()%> <input type="hidden"
					name="htxtmainverifier" value="<%=vObjMain.getVerifier()%>" />
					<%
						}
					%>
				</td>
				<td nowrap width="33.3%"
					style="padding-top: 3px; padding-bottom: 3px;"><b><message:message
							code="name" />&nbsp;:&nbsp;&nbsp;</b> <%
 	if (vObjMain.getVerifier() != 0) {
 %>
					<%=vObjMain.getVerifierName()%> <%
 	}
 %> <input type="hidden"
					name="verifierName" value="<%=vObjMain.getVerifierName()%>" /></td>
				<td nowrap
					style="float: right; padding-top: 3px; padding-bottom: 3px; padding-right: 10px;">
					<div style="width: 190px; text-align: left;">
						<b><message:message code="dateModified" />&nbsp;:&nbsp;&nbsp;</b>
						<%=vObjMain.getDateLastModified()%>
						<input type="hidden" name="dateLastModified1"
							value="<%=vObjMain.getDateLastModified()%>" />
					</div>
				</td>
			</tr>
		</table>
	</div>
</div>
<%
	}
%>
<%
	if (!"Clear".equalsIgnoreCase(actionType)
			&& strResult.trim().length() > 0) {
		if ("F".equalsIgnoreCase(strSeverity)) {
%>
<script>
			actionType = '<%=vObjMain.getPreviousActionType()%>';
			showAlert("<message:message code='error' javaScriptEscape='true' />", "<%=strResult%>", 'error', '');
		</script>
<%
	} else if ("S".equalsIgnoreCase(strSeverity)) {
%>
<script>
			document.frmMgtLines.txtMainPageTotalRows.value = 0;
			showAlert("<message:message code='success' javaScriptEscape='true' />", "<%=strResult%>", '', '');
			enableFormItems(true);
			document.getElementById("divMakerVerifier").style.display='none';
		</script>
<%
	}
	}
if((vObjMain.getTotalRows() > 0 && "S".equalsIgnoreCase(strSeverity)) || ("F".equalsIgnoreCase(strSeverity) && actionType!="Clear" && actionType!="Add")){ %>
<script type="text/javaScript">
	disableKeyFields(true);
</script>
<%
	}
	if (!"Clear".equalsIgnoreCase(actionType)
			&& "S".equalsIgnoreCase(strSeverity)) {
%>
<script type="text/javaScript">
	disableKeyFields(true);
</script>
<%
	}
%>
<script type="text/javaScript">
	document.getElementById('idPreviousActionType').value = actionType;
</script>

<div id="lightcontentreview" class="white_overlaycontentreview">
	<div class="wowwindow-controlbar">
		<div onclick="lightclosereview();"
			title="<message:message code="clickToClose"/>"
			style="cursor: pointer; background-position: 0px 0px !important; margin-top: 5px;"
			class="x-tool x-tool-toggle x-tool-collapse-west"></div>
		<span class="wowwindow-title"><message:message code='review' /></span>
	</div>
	<div class="slidingDivreview"
		style="display: block; background-color: #000; height: 500px; width: 560px;">
	</div>
</div>
<div id="fadecontentreview" class="black_overlaycontentreview"></div>
<div id="lightcontent" class="white_overlaycontent">
	<div class="wowwindow-controlbar">
		<div onclick="lightclose();"
			title="<message:message code="clickToClose"/>"
			style="cursor: pointer; background-position: 0px 0px !important; margin-top: 5px;"
			class="x-tool x-tool-toggle x-tool-collapse-west"></div>
		<div id="show_hide" title="<message:message code="clickToMinimize"/>"
			style="margin-top: 5px; cursor: pointer;"
			class="x-tool x-tool-toggle "></div>
		<span class="wowwindow-title"><message:message
				code="mgtLinesQuery" /></span>
	</div>
	<div class="slidingDiv"
		style="display: block; background-color: #000; height: 500px; width: 560px;">
	</div>
</div>
<div id="fadecontent" class="black_overlaycontent"></div>

<%
	if (queryPopupLength > 2) {
%>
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
<%
	}
%>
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
    function fnSubmitFormMgt(action, formId){
    	disableKeyFields(false);
    	var queryString='';
    	queryString = $("#"+formId).serialize();
    	if(ajx_req1){
    		ajx_req1.abort();
    	}
        fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: action,
    	 	 type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
    	 	 data:queryString,
    	 	 beforeSend: function (){
    		     showProgressBar();
    	 	 },complete: function (){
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
  </script>
<style type="text/css">
.even {
	background-color: #fff !important;
}

.odd {
	background-color: #e3f1f8 !important;
}
</style>