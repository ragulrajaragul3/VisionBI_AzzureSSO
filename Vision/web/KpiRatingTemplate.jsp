<%@page import="com.vision.util.CommonUtils"%>
<%@page import="com.vision.vb.FinAdjRemapsVb"%>
<%@page import="com.vision.vb.KpiTemplateDetailsVb"%>
<%@page import="com.vision.vb.KpiTemplateDetailsVb"%>
<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@include file="taglib_includes.jsp" %>
<%@include file="MagnifierFunction.jsp"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
 <%@page import="com.vision.util.Constants"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.wb.MenuWb"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.vb.KpiRatingTemplateVb"%>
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
  	ArrayList<KpiTemplateDetailsVb> kpiTemplateDetailsAC     = null;
  	String strMakerName       = "";
	String strVerifierName    = "";
	NumSubTabVb vObjNumTab   = null;
	KpiRatingTemplateVb kpiRatingTemplateVb = null;
	ExceptionCode exceptionCode = null;
	ArrayList<NumSubTabVb> statusAC = null;
	ArrayList<NumSubTabVb> ratingTypAC = null;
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
		}
	}
	if("Clear".equalsIgnoreCase(actionType)){
		kpiRatingTemplateVb = new KpiRatingTemplateVb();
		kpiTemplateDetailsAC = new ArrayList();
		KpiTemplateDetailsVb kpiTemplateDetailsVb = new KpiTemplateDetailsVb();
		kpiTemplateDetailsAC.add(kpiTemplateDetailsVb);
	}
	if(request.getAttribute("QueryResults") != null){
		List queryList = (ArrayList)request.getAttribute("QueryResults");
		actionType = (String)queryList.get(0);
		exceptionCode = (ExceptionCode)queryList.get(1);
		kpiRatingTemplateVb = (KpiRatingTemplateVb)exceptionCode.getOtherInfo();
		if(exceptionCode.getErrorCode() == 1){
			strSeverity = "S";
			kpiTemplateDetailsAC = (ArrayList)exceptionCode.getResponse();
		}else{
			strSeverity = "F";
			strResult = exceptionCode.getErrorMsg(); 
		}
		intRecCount = kpiTemplateDetailsAC.size();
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
		kpiRatingTemplateVb = (KpiRatingTemplateVb)exceptionCode.getOtherInfo();
		actionType = exceptionCode.getActionType();
		kpiTemplateDetailsAC = (ArrayList)exceptionCode.getResponse();
		intRecCount = kpiTemplateDetailsAC.size();
	}
	String strLastMove     = "";
	int intDisplaySize     = Constants.PAGE_DISPLAY_SIZE;
	int intPreviousCount   = 0;
	int intNextCount       = 0;
	long totalRows = kpiRatingTemplateVb.getTotalRows();
	int index = (kpiRatingTemplateVb.getInternalStatus()==0 ? 1: kpiRatingTemplateVb.getInternalStatus());
	ResourceBundle rsb = CommonUtils.getResourceManger();
 	String displayMessage = (((index-1) * pageSize) +1)+"    "+ CommonUtils.getErrorMsg("to ",rsb) +"    "+ ((index * pageSize) > kpiRatingTemplateVb.getTotalRows() ? kpiRatingTemplateVb.getTotalRows() : (index * pageSize)) +"    "+ CommonUtils.getErrorMsg("of ",rsb) +"    "+ kpiRatingTemplateVb.getTotalRows();
%>
<script type="text/javascript" src="js/jquery.dataTables.js"></script>
<script>
actionSeverity = '<%=strSeverity%>';
var dbStatus = '<%=kpiRatingTemplateVb.getDbStatus()%>';
screenVerificationReqd = '<%=kpiRatingTemplateVb.isVerificationRequired()%>';
actionType = '<%=actionType%>';
dynamicRowsSize = '<%=intRecCount == 0 ? 1: intRecCount%>';
mainMaker = '<%=kpiRatingTemplateVb.getMaker()%>';
isSpecialScreen = true;
var intInitIndex = <%if(kpiTemplateDetailsAC.size()<=0){%>0<%}else{%><%=kpiTemplateDetailsAC.size() > intDisplaySize ? intDisplaySize : kpiTemplateDetailsAC.size()-1 %><%}%>;
window.history.forward(-1);
function disableKeyFields(booleanValue){
	document.frmKpiRatingTemplate.txtTemplateId.disabled = booleanValue;
	document.frmKpiRatingTemplate.lstRatingType.disabled = booleanValue;
	document.frmKpiRatingTemplate.lstRecordIndicator.disabled = booleanValue;
	for( i=0;i <= intInitIndex; i++){
		if($('#htxtnewflag'+i).val()!="true"){
			document.getElementById("txtSequence"+i).disabled = booleanValue;
			document.getElementById("lstRecordIndicator"+i).disabled = booleanValue;
			$('#lstRecordIndicator'+i).trigger("liszt:updated");
		}
	}
}
function fnSubmitPP(){
	var output=document.getElementById('lightcontent').innerHTML;
	sessionStorage.setItem("popup",output);
	disableKeyFields(false);
	enableFormItems(false);
	document.frmKpiRatingTemplate.txtMainPageTotalRows.value = 0;
	document.frmKpiRatingTemplate.txtMainPageInternalStatus.value = 0;
	fnSubmitFormLocal("queryKpiRatingTemplate.html","frmKpiRatingTemplate");
}
function fnCopy(){
	document.getElementById('idPreviousActionType').value = 'Copy';
	setDynaProfile(dynamicRowsSize, 'Copy',screenVerificationReqd,currentMaker, pAdd, pModify, pDelete, pInquiry, pVerification);
	disableKeyFields(false);
	if(document.getElementById("divMakerVerifier1")){
		document.getElementById("divMakerVerifier1").style.display='none';
	}
	$("#divMakerVerifier > table").css('display','none');
 	$("#divMakerVerifier > hr").css('display','none');
}
var ajx_req1;
function fnQuery(){
	<%if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length()>0){%>
		sessionStorage.removeItem("popup");
		disableKeyFields(false);
		enableFormItems(false);
			$("#txtCsrfPreventionSalt").prop("disabled",false);
		fnSubmitFormLocal("queryKpiRatingTemplate.html","frmKpiRatingTemplate");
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
	queryString = $("#frmKpiRatingTemplate").serialize();
   if(ajx_req1){
	  	ajx_req1.abort();
  	}
    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'queryPopupKpiRatingTemplate.html?'+queryString,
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
		 		    $('#lightcontent').html('<p style="padding:5px;color:red;">No Records Found.</p>');
		      }
 			}
	  });
}
function fnReview(){
	var templateId = document.getElementById('txtTemplateId').value;
	var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
	var queryString='';
	queryString=queryString+'templateId='+templateId;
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
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'reviewKpiRatingTemplate.html?'+queryString,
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
			 		 $('#lightcontentreview').html('<p style="padding:5px;color:red;">No Records Found.</p>');
			      }
	 			}
		  });

}
function fnReviewView(intIndex){
	var templateId = document.getElementById('txtTemplateId').value;
	var sequence = document.getElementById('txtSequence'+intIndex).value;
	var queryString='';
	var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
	queryString=queryString+'templateId='+templateId;
	queryString=queryString+'&sequence='+sequence;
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
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'reviewKpiRatingTemplateDetails.html?'+queryString,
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
			 		 $('#lightcontentreview').html('<p style="padding:5px;color:red;">No Records Found.</p>');
			      }
	 			}
		  });

}
function fnClear(){
$("#txtCsrfPreventionSalt").prop("disabled",false);
	fnSubmitFormLocal("clearKpiRatingTemplate.html","frmKpiRatingTemplate");
}
var array;
function fnValidate(operation){
	if(!stringHasValue(document.getElementById('txtTemplateId').value)){
		showAlert("<message:message code='ratingTemplateId' javaScriptEscape='true' />", "<message:message code='alertRatingTemplateId' javaScriptEscape='true' />", 'error', 'txtTemplateId');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtTemplateIdDesc').value)){
		showAlert("<message:message code='description' javaScriptEscape='true' />", "<message:message code='alertDescription' javaScriptEscape='true' />", 'error', 'txtTemplateIdDesc');		
		return false;
	}
	if(document.getElementById('lstRatingType').value == '-1'){
		showAlert("<message:message code='ratingType' javaScriptEscape='true' />", "<message:message code='alertRatingType' javaScriptEscape='true' />", 'error', 'lstRatingType');		
		return false;
	}
	if(document.getElementById('lstRTStatus').value == '-1'){
		document.getElementById('lstRTStatus').value = 0;
	}
	array= new Array();
	var flag = false;
	var intCount = document.frmKpiRatingTemplate.htxtoffset.value;
	for (intidx=0 ; intidx < intCount ; intidx++){
		if(document.getElementById("chk"+intidx).checked){
			flag = true;
			if(!fnDoValidate(intidx)){return false;};
			if(!fnValidateDynamicScreens(operation, pVerification,  currentMaker, 'lstRtDetailStatus'+ intidx, "lstRecordIndicator"+ intidx, "htxtdatabasestatus"+ intidx, "txtMaker"+ intidx)){return false;};
		}
		array.push(document.getElementById("txtSequence" + intidx).value);
	}
	if(flag == false && operation=='Add'){
		showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertatleastonerow' javaScriptEscape='true' />", 'error', '');
		return false;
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
			    content:"<message:message code='alertDoyouwantto' javaScriptEscape='true' /> "+content+"<message:message code='alertConfirmTemplateDetails' javaScriptEscape='true' />"+"\n"+"<message:message code='alertClickYesProceed' javaScriptEscape='true' />",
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
			    content:"<message:message code='alertDoyouwantto' javaScriptEscape='true' /> "+"<message:message code='delete' javaScriptEscape='true' /> "+"<message:message code='alertConfirmTemplateDetails' javaScriptEscape='true' />"+"\n"+"<message:message code='alertClickYesProceed' javaScriptEscape='true' />",
			    type: "confirm",
			    buttons: [{ value: "<message:message code='yes' javaScriptEscape='true' />" }, { value: "<message:message code='no' javaScriptEscape='true' />" }],
			    success: function (result) {
			        if (result == "<message:message code='yes' javaScriptEscape='true' />") {
			        	fnSubmitFormLocal("deleteKpiRatingTemplate.html","frmKpiRatingTemplate");
			        }
			    }
			});
			return;
		}
	}
	return true;
}
function fnDoValidate(intidx){
	if(!stringHasValue(document.getElementById('txtSequence'+ intidx).value)){
		showAlert("<message:message code='sequence' javaScriptEscape='true' />", "<message:message code='alertSequence' javaScriptEscape='true' />", 'error', 'txtSequence'+ intidx);		
		return false;
	}
    if (!stringHasValue(document.getElementById('txtCaption'+ intidx).value)){
    	showAlert("<message:message code='ratingCaption' javaScriptEscape='true' />", "<message:message code='alertCaption' javaScriptEscape='true' />", 'error', "txtCaption"+ intidx);
		return false;
    }
    if (!stringHasValue(document.getElementById('txtValue'+ intidx).value)){
    	showAlert("<message:message code='ratingResult' javaScriptEscape='true' />", "<message:message code='alertRatingResult' javaScriptEscape='true' />", 'error', "txtValue"+ intidx);
		return false;
    }
    if (document.getElementById('lstRatingType').value == 'R'){
    	if (!stringHasValue(document.getElementById('txtRatingFrom'+ intidx).value)){
        	showAlert("<message:message code='ratingFrom' javaScriptEscape='true' />", "<message:message code='alertRatingFrom' javaScriptEscape='true' />", 'error', "txtRatingFrom"+ intidx);
    		return false;
        }
    	if (!stringHasValue(document.getElementById('txtRatingTo'+ intidx).value)){
        	showAlert("<message:message code='ratingTo' javaScriptEscape='true' />", "<message:message code='alertRatingTo' javaScriptEscape='true' />", 'error', "txtRatingTo"+ intidx);
    		return false;
        }
        if(parseFloat($('#txtRatingFrom'+ intidx).val()) > parseFloat($('#txtRatingTo'+ intidx).val())){
        	showAlert("<message:message code='ratingTo' javaScriptEscape='true' />", "<message:message code='alertRatingFromTo' javaScriptEscape='true' />", 'error', "txtRatingTo"+ intidx);
        	return false;
        }
        
    }
    if(document.getElementById('txtRatingFrom'+ intidx).value == 'null'){
    	document.getElementById('txtRatingFrom'+ intidx).value = '';
    }
    if(document.getElementById('txtRatingTo'+ intidx).value == 'null'){
    	document.getElementById('txtRatingTo'+ intidx).value = '';
    }
    if (document.getElementById('lstRtDetailStatus'+ intidx).value == '-1'){
    	document.getElementById('lstRtDetailStatus'+ intidx).value = 0;
    }
	return true;
}

function fnAdd(){
	if(fnValidate('Add')){
		if(document.getElementById('lstRTStatus').value != 0){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertAdditionofonlyactiverecordisallowed' javaScriptEscape='true' />", 'error', 'lstRTStatus');
			return;
		}		
		fnSubmitFormLocal("addKpiRatingTemplate.html","frmKpiRatingTemplate");
	}
}
function fnModify(){
	if(fnValidate('Modify')){
		if(dbStatus == 9 && document.getElementById('lstRTStatus').value == 9){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertCannotmodifyadeletedrecord' javaScriptEscape='true' />", 'error', 'lstRTStatus');			
			return false;
		}
		if(document.getElementById('lstRecordIndicator').value == 3){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertDeletePendingrecordscannotbemodified' javaScriptEscape='true' />", 'error', 'lstRTStatus');			
			return false;
		}
		if(document.getElementById('lstRTStatus').value == 9){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertDeleteStatuscannotbesetthroughModifyoption' javaScriptEscape='true' />", 'error', 'lstRTStatus');
			return false;
		}
		if ((!(dbStatus == 0)) && (!(document.getElementById('lstRTStatus').value == 0))){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertModifyallowedonlyforActiveRecord' javaScriptEscape='true' />", 'error', 'lstRTStatus');			
			return false;
		}
		if(document.getElementById('lstRecordIndicator').value == 2 && (document.getElementById('lstRTStatus').value == 1 
						|| document.getElementById('lstRTStatus').value == 9 || document.getElementById('lstRTStatus').value == 2)){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertOnlyactiverecordisallowedforAddPending' javaScriptEscape='true' />", 'error', 'lstRTStatus');			
			return false;
		}
		if(document.getElementById('lstRecordIndicator').value == 2 && document.getElementById('lstRTStatus').value !=0){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertOnlyactiverecordisallowedforAddPending' javaScriptEscape='true' />", 'error', 'lstRTStatus');			
			return false;
		}
		if(document.getElementById('lstRecordIndicator').value == -1 && document.getElementById('lstRTStatus').value != 0){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertAdditionofonlyactiverecordisallowed' javaScriptEscape='true' />", 'error', 'lstRTStatus');			
			return false;
		}		
		fnSubmitFormLocal("modifyKpiRatingTemplate.html","frmKpiRatingTemplate");
	}
}
function fnDelete(){
	if(fnValidate('Delete')){
		if (dbStatus == 9){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertRecordhasalreadybeendeleted' javaScriptEscape='true' />", 'error', 'lstRTStatus');			
			return false;
		}
		fnSubmitFormLocal("deleteKpiRatingTemplate.html","frmKpiRatingTemplate");
	}
}
function fnReject(){
	if(fnValidate('Reject')){
		fnSubmitFormLocal("rejectKpiRatingTemplate.html","frmKpiRatingTemplate");
	}
}
function fnConfirmRejAppr(operation){
	if(operation == 'Reject')
		fnSubmitFormLocal("rejectKpiRatingTemplate.html","frmKpiRatingTemplate");
	else
		fnSubmitFormLocal("approveKpiRatingTemplate.html","frmKpiRatingTemplate");
}
function fnApprove(){
	if(fnValidate('Approve')){
		fnSubmitFormLocal("approveKpiRatingTemplate.html","frmKpiRatingTemplate");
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
             if($('#lstRatingType').val() == 'R'){
             	$('#gridtableID > tbody').append('<tr id="'+intIndex+'" class="'+cls+'"><td align="center">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="center">&nbsp;</td><td align="center" class="ratingFrom">&nbsp;</td><td align="center" class="ratingTo">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td></tr>');
             }else{
             	$('#gridtableID > tbody').append('<tr id="'+intIndex+'" class="'+cls+'"><td align="center">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="center">&nbsp;</td><td align="center" class="ratingFrom">&nbsp;</td><td align="center" class="ratingTo">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td></tr>');
             }
			
        }
        fnChangeType();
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
    td11.align='center';
    td5.className  = 'ratingFrom';
    td6.className  = 'ratingTo';
    
    td1.innerHTML="<input class=checkbox type=checkbox name='chk" + intIndex + "' id='chk" + intIndex + "' >";

    td2.innerHTML = "<input class='x-form-text x-form-field' type='text' name='txtSequence"+ intIndex + "' id='txtSequence"+ intIndex + "' value='' style='width:95%; text-align:left' size=100 maxlength=10 onkeypress='fnOnlyInt(event, this);' onBlur='fnOnlyInt(event, this);fnChangedRecord("+ intIndex +");'>"

	td3.innerHTML= " <input class=' x-form-text x-form-field' type='text' name='txtCaption"+ intIndex + "' id='txtCaption"+ intIndex + "' value='' style='width:98%' maxlength=45 onBlur='fnChangedRecord("+ intIndex +");'>";

	td4.innerHTML = "<input class='x-form-text x-form-field' type='text' name='txtValue"+ intIndex + "' id='txtValue"+ intIndex + "' value='' style='width:95%' size=180 maxlength=5 onkeypress='return blockNonNumbers(this, event, true, false);' onBlur='fnOnlyInt(event, this);fnChangedRecord("+ intIndex +");'>"

	td5.innerHTML=  "<input class=' x-form-text x-form-field' type='text' name='txtRatingFrom"+ intIndex + "' id='txtRatingFrom"+ intIndex + "' value='' style='text-align:right;width:95%' size=70 maxlength=7 onKeyPress='return blockNonNumbers(this, event, true, false);' onBlur='extractNumber(this,3,2,true);fnAddComma(this, 2);fnChangedRecord("+ intIndex +");fnValidateRatingFrom(this,"+ intIndex +");' onKeyUp='extractNumber(this,3,2,true);'>";
	td6.innerHTML=  "<input class=' x-form-text x-form-field' type='text' name='txtRatingTo"+ intIndex + "' id='txtRatingTo"+ intIndex + "' value='' style='text-align:right;width:94%' size=70 maxlength=7 onKeyPress='return blockNonNumbers(this, event, true, false);' onBlur='extractNumber(this,3,2,true);fnAddComma(this, 2);fnChangedRecord("+ intIndex +");fnValidateRatingTo(this,"+ intIndex +");' onKeyUp='extractNumber(this,3,2,true);'>";

	strInnerHtml = "<select class='chosen-select' style='width:100%' name='lstRtDetailStatus"+ intIndex + "'  id='lstRtDetailStatus"+ intIndex + "' onChange=\"fnChangedRecord('"+ intIndex +"',this);\" size=1>";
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
    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtDateCreated" + intIndex + "' id = 'htxtDateCreated" + intIndex + "'> ";
    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtDateLastModified" + intIndex + "' id = 'htxtDateLastModified" + intIndex + "'> ";
    td7.innerHTML= strInnerHtml;
    
    strInnerHtml = "<select class='chosen-select' style='width:100%' name='lstRecordIndicator"+ intIndex + "' id='lstRecordIndicator"+ intIndex + "' onChange=\"fnChangedRecord('"+ intIndex +"',this);\" size=1>";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code="select" /></option>";
    <% for (int intidx = 0; intidx < recordIndicatorAC.size(); intidx++){%>
    	<%NumSubTabVb frNumTab = (NumSubTabVb) recordIndicatorAC.get(intidx);%>
	    	strInnerHtml = strInnerHtml + "<option value = '<%=frNumTab.getNumSubTab()%>' ><%=frNumTab.getDescription()%></option>";
     <%}%>
    strInnerHtml = strInnerHtml + " </select>";
	td8.innerHTML= strInnerHtml;
	    //Maker
    td9.innerHTML= "<label type=text style='text-align:center;width: 50px;color:#000;' name='txtMaker" + intIndex + "' id='txtMaker" + intIndex + "'/>";
    //Verifier
    td10.innerHTML= "<label type=text style='text-align:center;width: 50px;color:#000;' name='txtVerifier" + intIndex + "' id='txtVerifier" + intIndex + "' />";
	if(enableA == true || enableA =="true"){
		td11.innerHTML=" <a  onClick='javascript:fnReviewView("+intIndex+");fnRevDrag();' style='cursor:hand;color:#4D6096;' href='#' name='Review"+intIndex+"'><message:message code='view' /></a>"; 
	}else{
    	td11.innerHTML= " <a  style='color: gray;'><message:message code='view' /></a>";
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
		}else{
			tableObj.getElementsByTagName('tbody')[0].appendChild(e1);
		}
	}
 }
function fnValidateRatingFrom(range,intidex){
	if(range.value > 100 || range.value >100.00 || range.value < 0){
			showAlert("<message:message code='ratingFrom' javaScriptEscape='true' />", "<message:message code='alertRatingRange' javaScriptEscape='true' />", "error", "txtRatingFrom"+ intidex);
			return false;
	}
}
function fnValidateRatingTo(range,intidex){
	if(range.value > 100 || range.value >100.00 || range.value < 0){
			showAlert("<message:message code='ratingFrom' javaScriptEscape='true' />", "<message:message code='alertRatingRange' javaScriptEscape='true' />", "error", "txtRatingTo"+ intidex);
			return false;
	}
}
function fnExtraRecAdder(Obj){
    elename = '';
	var intidx = 0
	var check = 0;
	var intCount = document.frmKpiRatingTemplate.htxtoffset.value;
	for (intidx=intCount-1 ; intidx < intCount ; intidx++){
		check = 0;
		if(!fnDoValidate(intidx)){return false;};
	}
	intidx = intidx + 1;
	addControls(intidx-1,false,true);
	document.frmKpiRatingTemplate.htxtoffset.value = intidx;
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
function fnChangeType(){
	if($('#lstRatingType').val()=='R'){
		 $("#ratingFrom").show();
		 $("#ratingTo").show();
		 $(".ratingFrom").show();
		 $(".ratingTo").show();
      
			if(table){
				if(table.length>0){
					table.fnAdjustColumnSizing(false);
					var t = setTimeout(function () { table.fnAdjustColumnSizing(false);}, 100);
				}
			}
	}
	if($('#lstRatingType').val() == 'S' || $('#lstRatingType').val() == -1) {
		$("#ratingFrom").hide();
		$("#ratingTo").hide();
		$(".ratingFrom").hide();
		$(".ratingTo").hide();
		if(table){
			if(table.length>0){
				table.fnAdjustColumnSizing(false);
				var t = setTimeout(function () { table.fnAdjustColumnSizing(false);}, 100);
			}
		}
	}
}
function refreshDataProvider1(start){
	disableKeyFields(false);
	document.getElementById("isPagination").value = "true";
	document.getElementById("txtMainPageCurrentPage").value = start;
	document.getElementById("txtMainPageInternalStatus").value = start;
	document.frmKpiRatingTemplate.action="queryKpiRatingTemplate.html";
	document.frmKpiRatingTemplate.submit();
	showProgressBar();
}
function fnSubmitFormLocal(action, formId){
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
}
$(document).ready(function() {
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
	
	var dataH=cenH - (tabH + pagH + mvH + disTabH + 10); 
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
        "columns": [
                  { width: "2%" },
                  { width: "5%" },
                  { width: "10%" },
                  { width: "10%" },
                  { width: "10%" },
                  { width: "10%" },
                  { width: "8%" },
                  { width: "10%" },
                  { width: "6%" },
                  { width: "6%" },
                  { width: "6%" }
              ]
	     });
		$(window).resize( function () {
			table.fnAdjustColumnSizing(false);
			var t = setTimeout(function () { table.fnAdjustColumnSizing(false);}, 100);
        });
});

function enableFormItems(booleanValue){
	var limit = document.frmKpiRatingTemplate.elements.length;
	for (i=0;i<limit;i++) {
		document.frmKpiRatingTemplate.elements[i].disabled = booleanValue;
	}
	var intCount = document.frmKpiRatingTemplate.htxtoffset.value;

}

</script>
<form method="POST" name="frmKpiRatingTemplate" id="frmKpiRatingTemplate">
	<input type="hidden" name="MainPageInternalStatus" id="txtMainPageInternalStatus" value="<%=kpiRatingTemplateVb.getInternalStatus() %>"/>
	<input type="hidden" name="MainPageCurrentPage" id="txtMainPageCurrentPage" value="<%=kpiRatingTemplateVb.getCurrentPage() %>"/>
	<input type="hidden" name="MainPageTotalRows" id="txtMainPageTotalRows" value="<%=kpiRatingTemplateVb.getTotalRows() %>"/>
	<input type="hidden" name="txtRecodCount" value="<%=intRecCount%>"/>
	<input type="hidden" name="isPagination" id="isPagination" value="false"/>
	<input type= "hidden" name="htxtoffset" value="<%=intRecCount == 0 ? 1: intRecCount%>">
	<input type="hidden" id="txtPendingRecordsCount" value="<%= kpiRatingTemplateVb.getPendingRecordsCount()%>"/>
	<input type="hidden" id="txtOffsetRecordsCount" value="<%= kpiRatingTemplateVb.getOffsetRecordsCount()%>"/>
	<input type="hidden" id="idPreviousActionType" name="previousActionType"/>
	<input type="hidden" name="dateCreation" value="<%=kpiRatingTemplateVb.getDateCreation()%>"/>
	<input type="hidden" name="dateLastModified" value="<%=kpiRatingTemplateVb.getDateLastModified()%>"/>
	<input type="hidden" name="maker" value="<%=kpiRatingTemplateVb.getMaker()%>"/>
	<input type="hidden" name="verifier" value="<%=kpiRatingTemplateVb.getVerifier()%>"/>
	<input type="hidden" name="csrfPreventionSalt" id="txtCsrfPreventionSalt" value="<c:out value='${csrfPreventionSalt}'/>"/>
		
	<table width="100%" cellspacing="0" cellpadding="0" border="0" id="tableID">
		<tr>
		<td nowrap><message:message code="recordIndicator" /></td>
		<td >
	       <select class='chosen-select' name="recordIndicator" id="lstRecordIndicator" style="width:168px;">
	       <option selected value="-1"><message:message code="select" /></option>
				<% for (Ctr = 0; Ctr < recordIndicatorAC.size(); Ctr++){
				vObjNumTab = (NumSubTabVb) recordIndicatorAC.get(Ctr);
				if (kpiRatingTemplateVb.getRecordIndicator()== vObjNumTab.getNumSubTab()){%>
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
				<select class='chosen-select' name="rtStatus" id="lstRTStatus" style="width:168px;">
				<option name="rtStatus" value="-1"><message:message code="select" /></option>
				<% for (NumSubTabVb numSubTabVb : statusAC){
				if (kpiRatingTemplateVb.getRtStatus()== numSubTabVb.getNumSubTab()){%>
				<option Selected value = "<%=numSubTabVb.getNumSubTab()%>" >  <%=numSubTabVb.getDescription().trim()%></option>
				<%}else{%>
				<option value = "<%=numSubTabVb.getNumSubTab()%>" >  <%=numSubTabVb.getDescription().trim()%></option>
				<%}}%>
				</select>
		</td>
	</tr>
	<tr>
		<td id="tdID"><message:message code="ratingTemplateId" />&nbsp;<span style="color:red;">*</span></td>
			<td id="tdID"> 
				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="templateId" style="width: 160px;" 
				maxlength="10" id="txtTemplateId" value="<%=kpiRatingTemplateVb.getTemplateId()%>" onkeypress="fnOnlyInt(event, this);" 
				onBlur="fnOnlyInt(event, this);">
			</td>
			<td id="tdID"><message:message code="description" /></td>
			<td id="tdID">
				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="templateIdDesc" style="width: 300px;"
				id="txtTemplateIdDesc" maxlength="45" value="<%=kpiRatingTemplateVb.getTemplateIdDesc()%>">
		</td>
		<td nowrap="" id="tdID"><message:message code="ratingType" /></td>
		<td id="tdID">
			<select class='chosen-select' onchange="fnChangeType()" style="width:168px;" id="lstRatingType" name="ratingType">
				<option value="-1" name="ratingType"><message:message code="select" /></option>
				<option <% if("S".equalsIgnoreCase(kpiRatingTemplateVb.getRatingType())){%> selected<% }%> value="S">Single</option>
	         	<option <% if("R".equalsIgnoreCase(kpiRatingTemplateVb.getRatingType())){ %> selected <% }%> value="R">Range</option>
			</select>
		</td>			
	</tr>
	<tr>
	<td nowrap id="tdID"><message:message code="target" />&nbsp;</td>
		 <td id="tdID">
			<input type="text" style="width: 160px;text-align:right;" autocomplete="off" size="25"
			onfocus="replaceingComma(event);" onblur="extractNumber(this,12,2,false);fnAddComma(this, 2);"  
			onkeypress="return blockNonNumbers(this, event, true, false);" onKeyUp="extractNumber(this,12,2,true);blockNonNumbers(this, event, true, false);addZeroDecimal(this)"
			maxlength="25" value="<%=kpiRatingTemplateVb.getTarget()!=null?kpiRatingTemplateVb.getTarget():""%>" id="txtTarget" name="target" class=" x-form-text x-form-field">
		</td>
	</tr>	
	</table>
	<div  style="width: 100%;!important;overflow: auto;height: 100%">
	   <table class="display" id="gridtableID" style="width: 100%; !important;margin-top:0px !important;margin-bottom:0px !important;">
            <thead>
                <tr>
				<th class="ui-state-default" nowrap><input class=checkbox type="checkbox" name="chkAll" id="chkAll" onClick="javascript:fnCheckAll('chkAll')"/></th>
				<th style="width: 5%" class="ui-state-default" nowrap><message:message code="seq"/>&nbsp;<font color="#FF0000">*</font></th>
		        <th style="width: 10%" class="ui-state-default" nowrap><message:message code="ratingCaption" /></th>
		        <th style="width: 10%" class="ui-state-default" nowrap><message:message code="ratingResult" /></th>
		        <th style="width: 10%" id="ratingFrom" class="ui-state-default" nowrap><message:message code="ratingFrom" /></th>
		        <th style="width: 10%" id="ratingTo" class="ui-state-default" nowrap><message:message code="ratingTo" /></th>
		        <th style="width: 8%" class="ui-state-default" nowrap><message:message code="status" /></th>  
		        <th style="width: 10%" class="ui-state-default" nowrap><message:message code="recordIndicator" /></th>
		        <th style="width: 6%" class="ui-state-default" nowrap><message:message code="maker" /></th>
		        <th style="width: 6%" class="ui-state-default" nowrap><message:message code="verifier" /></th>
		        <th style="width: 6%" class="ui-state-default" nowrap><message:message code="review" /></th>
                </tr>
            </thead>
			<tbody></tbody>
		</table>
	</div>
<script>
<%if (actionType.equalsIgnoreCase("Clear") == false && kpiTemplateDetailsAC.size() > 0 ){%>
	document.frmKpiRatingTemplate.htxtoffset.value = <%=kpiTemplateDetailsAC.size()%>
	<%int intidx = 0;
	for(KpiTemplateDetailsVb kpiTemplateDetailsVb : kpiTemplateDetailsAC){
		if(intidx >0){ %> 
			<%-- changeAddImage('<%=intidx-1%>'); --%> 
		<%}%>
		<%if(kpiTemplateDetailsVb.getRecordIndicator() == 1){
			if("S".equalsIgnoreCase(strSeverity) && !"QueryResults".equalsIgnoreCase(actionType)){%>
				addControls(<%=intidx%>,false,false);
			<%}else{%>
				addControls(<%=intidx%>,true,true);
			<%}%>
		<%}else{%>
			addControls(<%=intidx%>,false,true);
		<%}
			if (kpiTemplateDetailsVb.isChecked()){ %>
        	document.getElementById("chk" + <%=intidx%>).checked = true;
         <%}%>
			document.getElementById("txtSequence"+<%=intidx%>).value = "<%=kpiTemplateDetailsVb.getSequence() %>";			
			document.getElementById("txtCaption"+<%=intidx%>).value = "<%=kpiTemplateDetailsVb.getCaption()%>";
			document.getElementById("txtValue"+<%=intidx%>).value = "<%=kpiTemplateDetailsVb.getValue()%>";
			document.getElementById("txtRatingFrom"+<%=intidx%>).value = "<%=kpiTemplateDetailsVb.getRatingFrom()!=null?kpiTemplateDetailsVb.getRatingFrom():""%>";
			document.getElementById("txtRatingTo"+<%=intidx%>).value = "<%=kpiTemplateDetailsVb.getRatingTo()!=null?kpiTemplateDetailsVb.getRatingTo():""%>";
			document.getElementById("lstRtDetailStatus"+<%=intidx%>).value = "<%=kpiTemplateDetailsVb.getRtDetailStatus()%>";
			document.getElementById("htxtdatabasestatus"+<%=intidx%>).value = "<%=kpiTemplateDetailsVb.getRtDetailStatus()%>";
			document.getElementById("htxtnewflag" + <%=intidx%>).value="<%=kpiTemplateDetailsVb.isNewRecord()%>";
            document.getElementById("lstRecordIndicator" + <%=intidx%>).value = "<%=kpiTemplateDetailsVb.getRecordIndicator()%>";
     		document.getElementById("htxtdatabaserecodindicator" + <%=intidx%>).value="<%=kpiTemplateDetailsVb.getRecordIndicator()%>";
     		document.getElementById("htxtDateLastModified"+<%=intidx%>).value = "<%=kpiTemplateDetailsVb.getDateLastModified()%>";
     		document.getElementById("txtMaker" + <%=intidx%>).innerHTML = "<%=kpiTemplateDetailsVb.getMaker()!=0?""+kpiTemplateDetailsVb.getMaker():""%>";
     		document.getElementById("txtVerifier" + <%=intidx%>).innerHTML = "<%=kpiTemplateDetailsVb.getVerifier()!=0?""+kpiTemplateDetailsVb.getVerifier():""%>";
     		document.getElementById("htxtDateCreated"+<%=intidx%>).value = "<%=kpiTemplateDetailsVb.getDateCreation()%>";
			document.getElementById("htxtMaker" + <%=intidx%>).value =  "<%=kpiTemplateDetailsVb.getMaker()!=0?""+kpiTemplateDetailsVb.getMaker():""%>";
			document.getElementById("htxtVerifier" + <%=intidx%>).value = "<%=kpiTemplateDetailsVb.getVerifier()!=0?""+kpiTemplateDetailsVb.getVerifier():""%>";		
	<%intidx++;
	}
	if(intRecCount < 20){
		for(intRecCount=intRecCount+1;intRecCount<20;intRecCount++){
		%>
		$('#gridtableID > tbody').append('<tr id="<%=intRecCount-1%>" <%if(intRecCount%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>><td align="center">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="center">&nbsp;</td><td align="center" class="ratingFrom">&nbsp;</td><td align="center" class="ratingTo">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td></tr>');
	<%}}
}else {%>
	createControls(20, addProfile);
<%}%>
</script>
<div width="100%" id="divMakerVerifier">

	<div id="addRowGrid">
		<a href="#" title="Add Row" onclick="javascript:fnExtraRecAdder(this);" class="msgButton" style="text-decoration:none;margin:0px !important;border-radius:0px !important;">Add Row</a>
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
<%if (!"Clear".equalsIgnoreCase(actionType)){%>
		<div id="divMakerVerifier1">
 		<div id="divMakerVerifierInner">
	  		<table border="0"  cellpadding="0" cellspacing="0"  id="makerTable1" width="98%">
					<tr style="background-color: #C9D8EB;">
						<td nowrap width="43.3%" style="padding-left:10px;padding-top:3px;padding-bottom:3px;">
							<b><message:message code="maker"/>&nbsp;&nbsp;&nbsp;:&nbsp;&nbsp;</b>
							<% if (kpiRatingTemplateVb.getMaker() != 0){%> <%=kpiRatingTemplateVb.getMaker()%> 
							<input type="hidden" name="htxtmainverifier" value="<%=kpiRatingTemplateVb.getMaker()%>"/><%}%>					
						</td>
						<td nowrap width="33.3%" style="padding-top:3px;padding-bottom:3px;">
							<b><message:message code="name"/>&nbsp;:&nbsp;&nbsp;</b>
							<% if (kpiRatingTemplateVb.getMaker() != 0){%> <%=kpiRatingTemplateVb.getMakerName()%> <%}%>
							<input type="hidden" name="makerName" value="<%=kpiRatingTemplateVb.getMakerName()%>"/>
						</td>
						<td nowrap style="float: right;padding-top:3px;padding-bottom:3px; padding-right: 10px;">
							<div style="width:190px;text-align: left;">
								<b><message:message code="dateCreated"/>&nbsp;&nbsp;:&nbsp;&nbsp;</b>
								<%=kpiRatingTemplateVb.getDateCreation()%>
								<input type="hidden" name="dateCreation" value="<%=kpiRatingTemplateVb.getDateCreation()%>"/>
							</div>
						</td>
					</tr>
			</table>
			<table border="0"  cellpadding="0" cellspacing="0"  id="makerTable1" width="98%">
					<tr style="background-color: #C9D8EB;">
					<td nowrap width="43.3%" style="padding-left:10px;padding-top:3px;padding-bottom:3px;">
						<b><message:message code="verifier" />&nbsp;:&nbsp;&nbsp;</b>
						<%if (kpiRatingTemplateVb.getVerifier() != 0){%> <%=kpiRatingTemplateVb.getVerifier()%> 
						<input type="hidden" name="htxtmainverifier" value="<%=kpiRatingTemplateVb.getVerifier()%>"/><%}%>					
					</td>
					<td nowrap width="33.3%" style="padding-top:3px;padding-bottom:3px;">
						<b><message:message code="name" />&nbsp;:&nbsp;&nbsp;</b>
						<% if (kpiRatingTemplateVb.getVerifier() != 0){%> <%=kpiRatingTemplateVb.getVerifierName()%> <%}%>
						<input type="hidden" name="verifierName" value="<%=kpiRatingTemplateVb.getVerifierName()%>"/>
					</td>
					<td nowrap style="float: right;padding-top:3px;padding-bottom:3px; padding-right: 10px;">
						<div style="width:190px;text-align: left;">
							<b><message:message code="dateModified" />&nbsp;:&nbsp;&nbsp;</b>
							<%=kpiRatingTemplateVb.getDateLastModified()%>
							<input type="hidden" name="dateLastModified" value="<%=kpiRatingTemplateVb.getDateLastModified()%>"/>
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
			actionType = '<%=kpiRatingTemplateVb.getPreviousActionType()%>';
			showAlert("<message:message code='error' javaScriptEscape='true' />", "<%=strResult%>", 'error', '');
		</script>	
<%}else if("S".equalsIgnoreCase(strSeverity)){%>
		<script>
			document.frmKpiRatingTemplate.txtMainPageTotalRows.value = 0;
			showAlert("<message:message code='success' javaScriptEscape='true' />", "<%=strResult%>", '', '');
			enableFormItems(true);
			document.getElementById("divMakerVerifier").style.display='none';
		</script>
<%}}
if(kpiRatingTemplateVb.getTotalRows() > 0 && "S".equalsIgnoreCase(strSeverity)){ %>
<script language="JavaScript">
	disableKeyFields(true);
</script>
<%}%>
<script language="JavaScript">
document.getElementById('idPreviousActionType').value = actionType;
</script> 
</form>
	<div id="lightcontentreview" class="white_overlaycontentreview">
		<div class="wowwindow-controlbar">
			<div onclick="lightclosereview();" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
			<span class="wowwindow-title"><message:message code='review' /></span>
		</div>
		<div class="slidingDivreview" style="display: block;background-color:#000;height:500px;width:560px;">
		</div>
	</div>
	<div id="fadecontentreview" class="black_overlaycontentreview"></div>
<div id="lightcontent" class="white_overlaycontent">
	<div class="wowwindow-controlbar">
		<div onclick="lightclose();" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
		<div id="show_hide" style="margin-top:5px;cursor:pointer;" class="x-tool x-tool-toggle "></div>
		<span class="wowwindow-title"><message:message code="kpiRatingTemplateQuery" /></span>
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