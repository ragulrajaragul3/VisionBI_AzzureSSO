<%@page import="com.vision.util.CommonUtils"%>
<%@page import="com.vision.util.ValidationUtil"%>
<%@page import="com.vision.vb.FrlCalculationsVb"%>
<%@page import="com.vision.vb.FrlBalanceTypesVb"%>
<%@page import="com.vision.vb.FrlBalanceTypesVb"%>
<%@page import="com.vision.vb.FrlBalanceTypesVb"%>
<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@include file="taglib_includes.jsp" %>
<%@include file="MagnifierFunction.jsp"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
 <%@page import="com.vision.util.Constants"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.wb.MenuWb"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.vb.FrlLinesVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@include file="StringUtils.jsp"%>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<%	/* JSP Variables Initialisation */
	int intRecCount        = 0;
	int intRecCount1        = 0;
	int intRecCount2        = 0;
	String strCategory        = "";
  	String actionType         = "Clear";
  	String strResult          = "";
  	String strSeverity        = "S";
  	int Ctr                   = 0;
  	int Ctr2                  = 0;
  	int pageSize = 20;
  	HttpSession httpses       = request.getSession();
  	String strMakerName       = "";
	String strVerifierName    = "";
	NumSubTabVb vObjNumTab   = null;
	FrlLinesVb frlLinesVb = null;
	ExceptionCode exceptionCode = null;
	ArrayList<NumSubTabVb> statusAC = null;
	ArrayList<NumSubTabVb> recordIAC = null;
	ArrayList<NumSubTabVb> sourceTypeAC = null;
	ArrayList<NumSubTabVb> balTypeAC = null;
	ArrayList<NumSubTabVb> ytdCalAC = null;
	ArrayList<NumSubTabVb> signChangeAC = null;
	ArrayList<NumSubTabVb> betterWorseIndAC = null;
	ArrayList<NumSubTabVb> conversionAC = null;
	ArrayList<NumSubTabVb> frlTypeAC  = null;
	ArrayList<FrlBalanceTypesVb> balancesAC  = null;
	ArrayList<ArrayList<FrlCalculationsVb>> frlCalculationsAC  = null;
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
			frlTypeAC = (ArrayList) list.get(3);
			balTypeAC = (ArrayList) list.get(4);
			ytdCalAC = (ArrayList) list.get(5);
		}
	}
	if("Clear".equalsIgnoreCase(actionType)){
		frlLinesVb = new FrlLinesVb();
		balancesAC = new ArrayList();
		FrlBalanceTypesVb lvOffsetsVb = new FrlBalanceTypesVb();
		balancesAC.add(lvOffsetsVb);
	}
	if(request.getAttribute("QueryResults") != null){
		List queryList = (ArrayList)request.getAttribute("QueryResults");
		actionType = (String)queryList.get(0);
		exceptionCode = (ExceptionCode)queryList.get(1);
		frlLinesVb = (FrlLinesVb)exceptionCode.getOtherInfo();
		if(exceptionCode.getErrorCode() == 1){
			strSeverity = "S";
			balancesAC = (ArrayList)exceptionCode.getResponse();
			frlCalculationsAC = (ArrayList)exceptionCode.getRequest();
		}else{
			strSeverity = "F";
			strResult = exceptionCode.getErrorMsg(); 
		}
		intRecCount = balancesAC.size();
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
		frlLinesVb = (FrlLinesVb)exceptionCode.getOtherInfo();
		actionType = exceptionCode.getActionType();
		balancesAC = (ArrayList)exceptionCode.getResponse();
		frlCalculationsAC = (ArrayList)exceptionCode.getRequest();
		intRecCount = balancesAC.size();
		if(frlCalculationsAC!= null && frlCalculationsAC.size()>0)
			intRecCount1 = frlCalculationsAC.size();
	}
	String strLastMove     = "";
	int intDisplaySize     = Constants.PAGE_DISPLAY_SIZE;
	int intPreviousCount   = 0;
	int intNextCount       = 0;
	long totalRows = frlLinesVb.getTotalRows();
	int index = (frlLinesVb.getInternalStatus()==0 ? 1: frlLinesVb.getInternalStatus());
	ResourceBundle rsb = CommonUtils.getResourceManger();
 	String displayMessage = (((index-1) * pageSize) +1)+"    "+ CommonUtils.getErrorMsg("to ",rsb) +"    "+ ((index * pageSize) > frlLinesVb.getTotalRows() ? frlLinesVb.getTotalRows() : (index * pageSize)) +"    "+ CommonUtils.getErrorMsg("of ",rsb) +"    "+ frlLinesVb.getTotalRows();
%>
<script type="text/javascript" src="js/jquery.dataTables.js"></script>

<script>
recordMaker = '<%=frlLinesVb.getMaker()%>';
isGroupScreen = true;
mappingsAllowed = false;
var dbStatus = '<%=frlLinesVb.getDbStatus()%>';
var dbSourceType = '<%=frlLinesVb.getSourceType()%>';
screenVerificationReqd = '<%=frlLinesVb.isVerificationRequired()%>';
actionType = '<%=actionType%>';
dynamicRowsSize = '<%=intRecCount == 0 ? 1: intRecCount%>';
mainMaker = '<%=frlLinesVb.getMaker()%>';
var intInitIndex = <%if(balancesAC.size()<=0){%>0<%}else{%><%=balancesAC.size() > intDisplaySize ? intDisplaySize : balancesAC.size()-1 %><%}%>;
window.history.forward(-1);
function disableKeyFields(booleanValue){
	document.frmFrlLines.txtFrlLine.disabled = booleanValue;
	document.frmFrlLines.lstRecordIndicator.disabled = booleanValue;
	$('#lstRecordIndicator').trigger("liszt:updated");
	for( i=0;i <= intInitIndex; i++){
		if($('#htxtnewflag'+i).val()!="true"){
			document.getElementById("lstFrlBalType"+i).disabled = booleanValue;
			document.getElementById("lstRecordIndicator"+i).disabled = booleanValue;
		}
		$('#lstRecordIndicator'+i).trigger("liszt:updated");
		if(document.getElementById('htxtcountCalculations'+i)){
			var count=document.getElementById('htxtcountCalculations'+i).value;
			for(var intLoop = 0; intLoop < count; intLoop++){
				document.getElementById("lstMrlCalcRecordIndicator"+i+intLoop).disabled = booleanValue;
				$('#lstMrlCalcRecordIndicator'+i+intLoop).trigger("liszt:updated");
				document.getElementById("txtSequence"+i+intLoop).disabled = booleanValue;
			}
		}
	}
}
function fnSubmitPP(){
	var output=document.getElementById('lightcontent').innerHTML;
	sessionStorage.setItem("popup",output);
	disableKeyFields(false);
	enableFormItems(false);
	fnSubmitForm("queryFrlLines.html","frmFrlLines");
}
function fnCopy(){
	document.getElementById('idPreviousActionType').value = 'Copy';
	setDynaProfile(dynamicRowsSize, 'Copy',screenVerificationReqd,currentMaker, pAdd, pModify, pDelete, pInquiry, pVerification);
	disableKeyFields(false);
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
	queryString = $("#frmFrlLines").serialize();
    if(ajx_req1){
	  	ajx_req1.abort();
   	}
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'queryPopupFrlLines.html?'+queryString,
		 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		 	 beforeSend: function (){
         		 showProgressBar();
         		 document.getElementById('lightcontent').style.display='none';
				 document.getElementById('fadecontent').style.display='none';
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
	document.getElementById('lightcontentSelection').style.display='none';
	document.getElementById('fadecontentreview').style.display='none';
	<%if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length()>0){%>
		sessionStorage.removeItem("popup");
		disableKeyFields(false);
		enableFormItems(false);
			$("#txtCsrfPreventionSalt").prop("disabled",false);
		fnSubmitForm("queryFrlLines.html","frmFrlLines");
		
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
	var varFrlLine = document.getElementById('txtFrlLine').value;
	var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
	var queryString='';
	queryString=queryString+'frlLine='+varFrlLine;
	var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
	queryString=queryString+'&csrfPreventionSalt='+saltToken;
    document.getElementById('lightcontentreview').style.display='block';
 	document.getElementById('fadecontentreview').style.display='block';
 	queryString=queryString+'&csrfPreventionSalt='+saltToken;
    if(ajx_req1){
	  	ajx_req1.abort();
   	}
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
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'reviewFrlLines.html?'+queryString,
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
 	    	  },success: function(output) {
			 	 if(output!="" && output!="0"){
				 	 $('#lightcontentreview').html(output);
			      }else{
			 		 $('#lightcontentreview').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/></p>');
			      }
	 			}
		  });
}
function fnReviewView(intIndex){
	var varFrlLine = document.getElementById('txtFrlLine').value;
	var varBalType = document.getElementById('lstFrlBalType'+intIndex).value;
	var queryString='';
	var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
	queryString=queryString+'frlLine='+varFrlLine;
	queryString=queryString+'&balType='+varBalType;
	queryString=queryString+'&csrfPreventionSalt='+saltToken;
    if(ajx_req1){
	  	ajx_req1.abort();
   	}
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
    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'reviewFrlLinesBalType.html?'+queryString,
	 	 type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	 	 beforeSend: function (){
     		 showProgressBar();
     		 document.getElementById('lightcontentreview').style.display='none';
			 document.getElementById('fadecontentreview').style.display='none';
  	      },complete: function (){
          	 hideProgressBar();
        	 document.getElementById('lightcontentreview').style.display='block';
			 document.getElementById('fadecontentreview').style.display='block';		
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
function fnViewApprovedCalculations(count, intIndex){
	var varFrlLine = document.getElementById('txtFrlLine').value;
	var varBalType = document.getElementById('htxtdatabasebaltype'+count).value;
	var varSequence = document.getElementById('txtSequence'+intIndex).value;
	var queryString='';
	
     var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
	queryString=queryString+'frlLine='+varFrlLine;
	queryString=queryString+'&balType='+varBalType;
	queryString=queryString+'&frlSequence='+varSequence;
    document.getElementById('lightcontentreview').style.display='block';
 	document.getElementById('fadecontentreview').style.display='block';
 	queryString=queryString+'&csrfPreventionSalt='+saltToken;
    if(ajx_req1){
	  	ajx_req1.abort();
   	}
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
    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'reviewFrlLinesCalculations.html?'+queryString,
	 	 type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	 	 beforeSend: function (){
    		 showProgressBar();
    		 document.getElementById('lightcontentreview').style.display='none';
			 document.getElementById('fadecontentreview').style.display='none';
 	      },complete: function (){
         	 hideProgressBar();
       	 	 document.getElementById('lightcontentreview').style.display='block';
			 document.getElementById('fadecontentreview').style.display='block';		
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
	fnSubmitForm("clearFrlLines.html","frmFrlLines");
}
var array1;
var array2;
var balTypeChecked = false;
var calculationChecked = false;
function fnValidate(operation){
	if(!stringHasValue(document.getElementById('txtFrlLine').value)){		
		showAlert("<message:message code='frlLine' javaScriptEscape='true' />", "<message:message code='alertFrlLine' javaScriptEscape='true' />", 'error', 'txtFrlLine');
		return false;
	}
	if (!stringHasValue(document.getElementById('txtFrlShortDesc').value)){
		showAlert("<message:message code='shortDescription' javaScriptEscape='true' />", "<message:message code='alertFRLLineShortDescription' javaScriptEscape='true' />", 'error', 'txtFrlShortDesc');
		return false;
	}
	if (!stringHasValue(document.getElementById('txtFrlDescription').value)){
		showAlert("<message:message code='description' javaScriptEscape='true' />", "<message:message code='alertFRLLineDescription' javaScriptEscape='true' />", 'error', 'txtFrlDescription');
		return false;
	}
	if(document.getElementById('lstSourceType').value == "-1"){
		showAlert("<message:message code='sourceType' javaScriptEscape='true' />", "<message:message code='alertSourceType' javaScriptEscape='true' />", 'error', 'lstSourceType');
		return false;
	}
	if(document.getElementById('lstFrlType').value == "-1"){
		showAlert("<message:message code='frlType' javaScriptEscape='true' />", "<message:message code='alertFRLType' javaScriptEscape='true' />", 'error', 'lstFrlType');
		return false;
	}
	if (!stringHasValue(document.getElementById('txtMrlControlLine').value)){		
		showAlert("<message:message code='mrlControlLine' javaScriptEscape='true' />", "<message:message code='alertMRLControlLine' javaScriptEscape='true' />", 'error', 'txtMrlControlLine');
		return false;
	}
    if (document.getElementById('lstFrlStatus').value == -1){
    	document.getElementById('lstFrlStatus').value = 0;
    	$('#lstFrlStatus').trigger("liszt:updated");
    }
    var intCount = document.frmFrlLines.htxtBalanceTypes.value;
	for (var intidx=0 ; intidx < intCount ; intidx++){
		if(document.getElementById("chk"+intidx).checked) balTypeChecked = true;
		if(document.getElementById('lstSourceType').value == 1 || 
				document.getElementById('lstSourceType').value == 2 || 
				document.getElementById('lstSourceType').value == 3 || 
				document.getElementById('lstSourceType').value == 4){
			if(document.getElementById('htxtcountCalculations'+intidx)){
				var calCont = document.getElementById('htxtcountCalculations'+intidx).value
				for (var calcIdx = 0 ; calcIdx < calCont ; calcIdx++){
					var idx = intidx+""+calcIdx;
					if(document.getElementById('chkCalc'+idx).checked) calculationChecked = true;
				}
			}
		}
	}
    if(operation == "Add"){
		if(document.getElementById('lstFrlStatus').value != 0){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertAdditionofonlyactiverecordisallowed' javaScriptEscape='true' />", 'error', 'lstFrlStatus');			
			return false;
		}
	}else if(operation == "Modify"){
		if(dbStatus == 9 && document.getElementById('lstFrlStatus').value == 9){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertCannotmodifyadeletedrecord' javaScriptEscape='true' />", 'error', 'lstFrlStatus');			
			return false;
		}
		if(document.getElementById('lstRecordIndicator').value == 3){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertDeletePendingrecordscannotbemodified' javaScriptEscape='true' />", 'error', '');			
			return false;
		}		
		if(document.getElementById('lstFrlStatus').value == 9){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertCannotmodifyadeletedrecord' javaScriptEscape='true' />", 'error', 'lstFrlStatus');
			return false;
		}
		if ((!(dbStatus == 0)) && (!(document.getElementById('lstFrlStatus').value == 0))){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertModifyallowedonlyforActiveRecord' javaScriptEscape='true' />", 'error', 'lstFrlStatus');
			return false;
		}
		if(document.getElementById('lstRecordIndicator').value == 2 && (document.getElementById('lstFrlStatus').value == 1 || document.getElementById('lstFrlStatus').value == 9 || document.getElementById('lstFrlStatus').value == 2) && commonVb.verificationRequired){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertOnlyactiverecordisallowedforAddPending' javaScriptEscape='true' />", 'error', 'lstFrlStatus');			
			return false;
		}
		if(document.getElementById('lstRecordIndicator').value == -1 && document.getElementById('lstFrlStatus').value != 0){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertAdditionofonlyactiverecordisallowed' javaScriptEscape='true' />", 'error', 'lstFrlStatus');			
			return false;
		}
	}else if(operation == "Approve"){
		if((!balTypeChecked && !calculationChecked) && document.getElementById('lstRecordIndicator').value == 0){
			showAlert("<message:message code='approve' javaScriptEscape='true' />", "<message:message code='alertOnlypendingrecordscanbeApproved' javaScriptEscape='true' />", 'error', '');
			return false;
		}
		if((!balTypeChecked && !calculationChecked) && mainMaker == currentMaker){
			showAlert("<message:message code='approve' javaScriptEscape='true' />", "<message:message code='alertMakercannotapprove' javaScriptEscape='true' />", 'error', '');
			return false;
		}
		if(document.getElementById('lstRecordIndicator').value == 2 && (document.getElementById('lstFrlStatus').value == 1 || document.getElementById('lstFrlStatus').value == 9 || document.getElementById('lstFrlStatus').value == 2)){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertOnlyactiverecordisallowedforAddPending' javaScriptEscape='true' />", 'error', 'lstFrlStatus');
			return false;
		}
	}else if(operation == "Delete"){
		if(dbStatus == 9){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertRecordhasalreadybeendeleted' javaScriptEscape='true' />", 'error', 'lstFrlStatus');			
			return false;
		}
		if((!(dbStatus == 0)) && (!(document.getElementById('lstFrlStatus').value == 0))){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertDeleteallowedonlyforActiveRecord' javaScriptEscape='true' />", 'error', 'lstFrlStatus');			
			return false;
		}
		if((!balTypeChecked && !calculationChecked) && document.getElementById('lstRecordIndicator').value != 0){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertPendingrecordscannotbedeleted' javaScriptEscape='true' />", 'error', '');
			return false;
		}
	}else if(operation == "Reject"){
		if((!balTypeChecked && !calculationChecked) && document.getElementById('lstRecordIndicator').value == 0){
			showAlert("<message:message code='reject' javaScriptEscape='true' />", "<message:message code='alertOnlypendingrecordscanbeRejected' javaScriptEscape='true' />", 'error', '');
			return false;
		}
		if ((!(dbStatus == 0)) && (!(document.getElementById('lstFrlStatus').value == 0))){
			showAlert("<message:message code='reject' javaScriptEscape='true' />", "<message:message code='alertRejectallowedonlyforActiveRecord' javaScriptEscape='true' />", 'error', 'lstFrlStatus');
			return false;
		}
	}
    array1= new Array();
	var flag = false;
	var pendingRecordCount = 0;
	var intCount = document.frmFrlLines.htxtBalanceTypes.value;
	for (intidx=0 ; intidx < intCount ; intidx++){
		if(document.getElementById("chk"+intidx).checked){
			flag = true;
			if(!fnDoValidate(intidx)){return false;};
			if(!fnValidateDynamicScreens(operation, pVerification,  currentMaker, 'lstFrlBalanceStatus'+ intidx, "lstRecordIndicator"+ intidx, "htxtdatabasestatus"+ intidx, "txtMaker"+ intidx)){return false;};
		}
		if(document.getElementById("lstRecordIndicator" + intidx).value != 0)
			pendingRecordCount++;
		array1.push(document.getElementById("lstFrlBalType" + intidx).value);
	}
	for(var i=0;i<array1.length;i++){
		for(var j=i+1;j<array1.length;j++){
			if(array1[i]==array1[j]){
				showAlert("<message:message code='balanceType' javaScriptEscape='true' />", "<message:message code='alertBalanceTypeIsAlreadySelectedPleaseselectCalidBalanceType' javaScriptEscape='true' />", 'error', '');
				return false;
			}
		}
	}
	if(!flag && operation == "Add"){
		showAlert("<message:message code='calculations' javaScriptEscape='true' />", "<message:message code='alertSelectAtleastOneBalanceType' javaScriptEscape='true' />", 'error', '');
		tabs.setActiveTab(1);
		return false;
	}
	if(operation == "Delete" && (document.getElementById('lstSourceType').value == 1 || document.getElementById('lstSourceType').value == 4) && balTypeChecked){
			$.msgBox({
			    title:"<message:message code='confirm' javaScriptEscape='true' />",
			    content:"<message:message code='alertDeletionOfBalanceTypeWillDeleteAllChildCalculations' javaScriptEscape='true' /> "+"\n"+"<message:message code='alertClickYesProceed' javaScriptEscape='true' />",
			    type: "confirm",
			    buttons: [{ value: "<message:message code='yes' javaScriptEscape='true' />" }, { value: "<message:message code='no' javaScriptEscape='true' />" }],
			    success: function (result) {
			        if (result == "<message:message code='yes' javaScriptEscape='true' />") {
			        	fnConfirmRejApprDeleteModify(operation);
			        }
			    }
			});
			return false;
	}
	if(operation == "Modify"){
		if(dbSourceType >0 && dbSourceType<5){
			if(!balTypeChecked && !(document.getElementById('lstSourceType').value >0 && document.getElementById('lstSourceType').value<5)){
				$.msgBox({
				    title:"<message:message code='confirm' javaScriptEscape='true' />",
				    content:"<message:message code='alertModifyingTheMRLSourceTypeWillRemoveAllTheCalculations' javaScriptEscape='true' /> "+"\n"+"<message:message code='alertClickYesProceed' javaScriptEscape='true' />",
				    type: "confirm",
				    buttons: [{ value: "<message:message code='yes' javaScriptEscape='true' />" }, { value: "<message:message code='no' javaScriptEscape='true' />" }],
				    success: function (result) {
				        if (result == "<message:message code='yes' javaScriptEscape='true' />") {
				        	fnConfirmRejApprDeleteModify(operation);
				        }
				    }
				});
				return false;
			}
		}
	}
	if(operation == "Add" || operation == "Modify" || operation == "Delete" || operation == "Approve" || operation == "Reject"){
		for (var intidx1=0 ; intidx1 < intCount ; intidx1++){
			if(document.getElementById('htxtcountCalculations'+intidx1)){
				var calCont = document.getElementById('htxtcountCalculations'+intidx1).value
				array2= new Array();
				for (var calcIdx = 0 ; calcIdx < calCont ; calcIdx++){
					var idx = intidx1+""+calcIdx;
					if(document.getElementById('chkCalc'+idx).checked){
						calculationChecked = true;
						var varSourceTypeTmp=document.getElementById("lstSourceType").value;
						if(varSourceTypeTmp != "-1" && ( varSourceTypeTmp==1 ||varSourceTypeTmp==4)){
							if(!fnDoValidateCalc(idx)){return false;};
							if(!fnValidateDynamicScreens(operation, pVerification,  currentMaker, 'lstFrlCalcStatus'+ idx, "lstMrlCalcRecordIndicator"+ idx, "htxtdatabasestatus_"+ idx, "txtmkr_"+ idx)){return false;};
						}
						array2.push(document.getElementById("txtSequence" + idx).value);
						//break;
					}
				}
				for(var i=0;i<array2.length;i++){
					for(var j=i+1;j<array2.length;j++){
						if(array2[i]==array2[j]){
							showAlert("<message:message code='balanceType' javaScriptEscape='true' />", "<message:message code='alertBalanceTypeIsAlreadySelectedPleaseselectCalidBalanceType' javaScriptEscape='true' />", 'error', '');
							return false;
						}
					}
				}			
			}
		}
		if(operation == "Modify"){
			if( document.getElementById('lstSourceType').value == 1 || 
				document.getElementById('lstSourceType').value == 2 || 
				document.getElementById('lstSourceType').value == 3 || 
				document.getElementById('lstSourceType').value == 4){
				var modflag = false;
				for (var intidx2=0 ; intidx2 < intCount ; intidx2++){
					if(document.getElementById('lstFrlBalType'+intidx2).value != -1){
						tabs.setActiveTab(2);
						tabs.setActiveTab(1);
						if(document.getElementById('htxtcountCalculations'+intidx2)){
							var calCont = document.getElementById('htxtcountCalculations'+intidx2).value;
							for (var calcIdx = 0 ; calcIdx < calCont ; calcIdx++){
								var idx = intidx2+""+calcIdx;
								if (document.getElementById('lstFrlCalcStatus'+idx).value == -1){
									modflag=true;
								}
							}
						}
					}
				}
				if(modflag){
					showAlert("<message:message code='calculations' javaScriptEscape='true' />", "<message:message code='alertPleaseSelectAtleastOneRowOfCalculations' javaScriptEscape='true' />", 'error', '');
					tabs.setActiveTab(2);
					return false;
				}
			}
		}
		if(operation == "Add"){
			if( document.getElementById('lstSourceType').value == 1 || 
					document.getElementById('lstSourceType').value == 2 || 
					document.getElementById('lstSourceType').value == 3 || 
					document.getElementById('lstSourceType').value == 4){
				for (intidx3=0 ; intidx3 < intCount ; intidx3++){
					if(document.getElementById('htxtcountCalculations'+intidx3)){
						var calCont = document.getElementById('htxtcountCalculations'+intidx3).value
						var checkCount = 0;
						var intCountCalc = calCont;
						for (var calcIdx = 0 ; calcIdx < calCont ; calcIdx++){
							var idx = intidx3+""+calcIdx;
							if((document.getElementById('chkCalc'+idx).checked == true && intCountCalc <=0) 
									|| (intCountCalc >0  && document.getElementById('chkCalc'+idx).checked == false)){
									showAlert("<message:message code='calculations' javaScriptEscape='true' />", "<message:message code='alertPleaseSelectAtleastOneCalculationForEachBalancetype' javaScriptEscape='true' />", 'error', '');
									tabs.setActiveTab(2);
									return false;
							}
							if(document.getElementById('chkCalc'+idx).checked){checkCount = checkCount + 1;break;}
						}
					}
			  	}
		  	}
		}
	}
	if(!isDeleteAll(operation)){
		showAlert("<message:message code='calculations' javaScriptEscape='true' />", "<message:message code='alertCannotDeleteAllTheCalculatonsForBalanceType' javaScriptEscape='true' />", 'error', '');
		return false;	
	}
	if(operation != "Add" && operation != "Modify"){
		if((document.getElementById('lstRecordIndicator').value != 0) && !balTypeChecked && !calculationChecked &&
			(checkRIForNValueLocal(intCount,0, 'lstRecordIndicator', 1) || 
			(checkRIForNValueLocal(intCount, 0, 'lstMrlCalcRecordIndicator', 2)))){
			var content = '';
			if(operation == 'Reject'){
				content = "<message:message code='reject' javaScriptEscape='true' /> ";
			}else if(operation == 'Approve'){
				content = "<message:message code='approve' javaScriptEscape='true' /> ";
			}else if(operation == 'Delete'){
				content = "<message:message code='delete' javaScriptEscape='true' /> ";
			}
			$.msgBox({
			    title:"<message:message code='confirm' javaScriptEscape='true' />",
			    content:"<message:message code='alertDoyouwantto' javaScriptEscape='true' /> "+content+"<message:message code='alertAllRheData' javaScriptEscape='true' />"+"\n"+"<message:message code='alertClickYesProceed' javaScriptEscape='true' />",
			    type: "confirm",
			    buttons: [{ value: "<message:message code='yes' javaScriptEscape='true' />" }, { value: "<message:message code='no' javaScriptEscape='true' />" }],
			    success: function (result) {
			        if (result == "<message:message code='yes' javaScriptEscape='true' />") {
			        	fnConfirmRejApprDeleteModify(operation);
			        }
			    }
			});
			return false;
		}
	}
	if(document.getElementById('lstRecordIndicator').value == 0 && operation == "Delete" && 
			(!balTypeChecked && !calculationChecked &&(checkRIForNValueLocal(intCount,0, 'lstRecordIndicator', 1) || 
			(checkRIForNValueLocal(intCount, 0, 'lstMrlCalcRecordIndicator', 2))))){
		showAlert("<message:message code='delete' javaScriptEscape='true' />", "<message:message code='alertApprovedEecordsNotFoundForSelectedMRLLineDeleteOperationCannotProceed' javaScriptEscape='true' />", 'error', '');		
		return false;
	}
	if(document.getElementById('lstRecordIndicator').value == 0 && operation == "Delete" && !balTypeChecked && !calculationChecked){
			var content = '';
			if(operation == 'Delete'){
				content = "<message:message code='delete' javaScriptEscape='true' /> ";
			}		
			$.msgBox({
			    title:"<message:message code='confirm' javaScriptEscape='true' />",
			    content:"<message:message code='alertDoyouwantto' javaScriptEscape='true' /> "+content+"<message:message code='alertAllRheData' javaScriptEscape='true' />"+"\n"+"<message:message code='alertClickYesProceed' javaScriptEscape='true' />",
			    type: "confirm",
			    buttons: [{ value: "<message:message code='yes' javaScriptEscape='true' />" }, { value: "<message:message code='no' javaScriptEscape='true' />" }],
			    success: function (result) {
			        if (result == "<message:message code='yes' javaScriptEscape='true' />") {
			        	fnConfirmRejApprDeleteModify(operation);
			        }
			    }
			});
			return false;
	} 
	if(document.getElementById('lstRecordIndicator').value == 3 && operation == "Modify"){
		showAlert("<message:message code='modify' javaScriptEscape='true' />", "<message:message code='alertDeletePendingrecordscannotbemodified' javaScriptEscape='true' />", 'error', '');
		return false;
	}

	
	return true;
}
function checkRIForNValueLocal(intCount, value, recordIndicator, tab){
	if(tab != 2){
		for (intidx=0 ; intidx < intCount ; intidx++){
			if(document.getElementById(recordIndicator+intidx).value != value && document.getElementById(recordIndicator+intidx).value != -1){return true;}
		}
	}else{
		for (intidx=0 ; intidx < intCount ; intidx++){
			if(document.getElementById('htxtcountCalculations'+intidx)){
				var calCont = document.getElementById('htxtcountCalculations'+intidx).value
				for (var calcIdx = 0 ; calcIdx < calCont ; calcIdx++){
					var idx = intidx+""+calcIdx;
					if(document.getElementById(recordIndicator+idx).value != value && document.getElementById(recordIndicator+idx).value != -1){return true;}
				}
			}
		}
	}
	return false;
}
function isDeleteAll(strOprMode){
 	if(strOprMode == "Delete"){
	 	var checkCount = 0;
		var sourceType1 = document.getElementById('lstSourceType').value;
		var intCount = document.frmFrlLines.htxtBalanceTypes.value;
		if(sourceType1 == 1 || sourceType1 == 2 || sourceType1 == 3 || sourceType1 == 4){
			for (intidx=0 ; intidx < intCount ; intidx++){
				if(document.getElementById('htxtcountCalculations'+intidx)){
					var calCont = document.getElementById('htxtcountCalculations'+intidx).value
					var checkCount = 0;
					var intCountCalc = calCont;
					for (var calcIdx = 0 ; calcIdx < calCont ; calcIdx++){
						var idx = intidx+""+calcIdx;
						if((intCountCalc<=1) && document.getElementById('chkCalc'+idx).checked){
							return false;
						}
						if(document.getElementById('chkCalc'+idx).checked)
							checkCount = checkCount + 1;
						
						if(checkCount == intCountCalc){
							return false;
						}
					}
				}
			}
		}
 	}
	return true;
}
function fnDoValidate(intidx){
	tabs.setActiveTab(1);
	if(document.getElementById('lstFrlBalType'+ intidx).value == '-1'){
		showAlert("<message:message code='balanceType' javaScriptEscape='true' />", "<message:message code='alertBalanceType' javaScriptEscape='true' />", 'error', 'lstFrlBalType'+ intidx);		
		return false;
	}
	if(document.getElementById('lstYtdCalc'+ intidx).value == '-1'){
		showAlert("<message:message code='ytdCalc' javaScriptEscape='true' />", "<message:message code='alertYtdCalculation' javaScriptEscape='true' />", 'error', 'lstYtdCalc'+ intidx);		
		return false;
	}
	if(document.getElementById('lstSignChange'+ intidx).value == '-2'){
		showAlert("<message:message code='signChange' javaScriptEscape='true' />", "<message:message code='alertSignChange' javaScriptEscape='true' />", 'error', 'lstSignChange'+ intidx);		
		return false;
	}
	if(document.getElementById('lstIndicator'+ intidx).value == '-1'){
		showAlert("<message:message code='indicator' javaScriptEscape='true' />", "<message:message code='alertBetterWorseIndicator' javaScriptEscape='true' />", 'error', 'lstIndicator'+ intidx);		
		return false;
	}
	if(document.getElementById('lstConversion'+ intidx).value == '-1'){
		showAlert("<message:message code='conversion' javaScriptEscape='true' />", "<message:message code='alertConversion' javaScriptEscape='true' />", 'error', 'lstConversion'+ intidx);		
		return false;
	}
    if (document.getElementById('lstFrlBalanceStatus'+ intidx).value == -1){
    	document.getElementById('lstFrlBalanceStatus'+ intidx).value = 0;
    	$('#lstFrlBalanceStatus'+ intidx).trigger("liszt:updated");
    }	
	return true;
}
function fnDoValidateCalc(intidx){
	tabs.setActiveTab(2);
	if(!stringHasValue(document.getElementById('txtSequence'+ intidx).value)){
		showAlert("<message:message code='sequence' javaScriptEscape='true' />", "<message:message code='alertCalculationSequence' javaScriptEscape='true' />", 'error', 'txtSequence'+ intidx);		
		return false;
	}
	if(document.getElementById('lstOperand'+ intidx).value == '-1'){
		showAlert("<message:message code='operand' javaScriptEscape='true' />", "<message:message code='alertOperand' javaScriptEscape='true' />", 'error', 'lstOperand'+ intidx);		
		return false;
	}
	if(!stringHasValue(document.getElementById('txtMRLFrom'+ intidx).value)){
		showAlert("<message:message code='frlLineStart' javaScriptEscape='true' />", "<message:message code='alertFRLLineStart' javaScriptEscape='true' />", 'error', 'txtMRLFrom'+ intidx);		
		return false;
	}
	if(!stringHasValue(document.getElementById('txtMRLTo'+ intidx).value)){
		showAlert("<message:message code='frlLineEnd' javaScriptEscape='true' />", "<message:message code='alertFRLLineEnd' javaScriptEscape='true' />", 'error', 'txtMRLTo'+ intidx);		
		return false;
	}
	if(document.getElementById('txtMRLTo'+ intidx).value < document.getElementById('txtMRLFrom'+ intidx).value){
		showAlert("<message:message code='frlLineEnd' javaScriptEscape='true' />", "<message:message code='alertSourceFRLLineStartShouldBeLesserThanSourceFRLLineEnd' javaScriptEscape='true' />", 'error', 'txtMRLTo'+ intidx);		
		return false;
	}
	if(document.getElementById('lstCalcSrcBalanceType'+ intidx).value == '-1'){
		showAlert("<message:message code='sourceBalanceType' javaScriptEscape='true' />", "<message:message code='alertSourceBalanceType' javaScriptEscape='true' />", 'error', 'lstCalcSrcBalanceType'+ intidx);		
		return false;
	}
	var varSourceType=document.getElementById('lstSourceType').value;
	if(varSourceType != '-1' && (varSourceType == 2 || varSourceType == 3 || varSourceType == 4)){
		if(!stringHasValue(document.getElementById('txtConstant'+ intidx).value)){
			showAlert("<message:message code='constant' javaScriptEscape='true' />", "<message:message code='alertConstant' javaScriptEscape='true' />", 'error', 'txtConstant'+ intidx);		
			return false;
		}
		if(document.getElementById('lstPeriodYear'+ intidx).value == '-1'){
			showAlert("<message:message code='periodYear' javaScriptEscape='true' />", "<message:message code='alertPeriodYear' javaScriptEscape='true' />", 'error', 'lstPeriodYear'+ intidx);		
			return false;
		}
		if(document.getElementById('lstPeriodMonth'+ intidx).value == '-1'){
			showAlert("<message:message code='periodYear' javaScriptEscape='true' />", "<message:message code='alertPeriodMonth' javaScriptEscape='true' />", 'error', 'lstPeriodMonth'+ intidx);		
			return false;
		}
	}else{
		if(stringHasValue(document.getElementById('txtConstant'+ intidx).value)){
			showAlert("<message:message code='constant' javaScriptEscape='true' />", "<message:message code='alertDoNotConstant' javaScriptEscape='true' />", 'error', 'txtConstant'+ intidx);		
			return false;
		}
		if(document.getElementById('lstPeriodYear'+ intidx).value != '-1'){
			showAlert("<message:message code='periodYear' javaScriptEscape='true' />", "<message:message code='alertDoNotPeriodYear' javaScriptEscape='true' />", 'error', 'lstPeriodYear'+ intidx);		
			return false;
		}
		if(document.getElementById('lstPeriodMonth'+ intidx).value != '-1'){
			showAlert("<message:message code='periodYear' javaScriptEscape='true' />", "<message:message code='alertDoNotPeriodMonth' javaScriptEscape='true' />", 'error', 'lstPeriodMonth'+ intidx);		
			return false;
		}
	}
    if (document.getElementById('lstFrlCalcStatus'+ intidx).value == -1){
    	document.getElementById('lstFrlCalcStatus'+ intidx).value = 0;
    	$('#lstFrlCalcStatus'+ intidx).trigger("liszt:updated");
    }
	return true;
}

function fnAdd(){
	if(fnValidate('Add')){
		if(document.getElementById('lstFrlStatus').value != 0){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertAdditionofonlyactiverecordisallowed' javaScriptEscape='true' />", 'error', 'lstFrlStatus');
			return;
		}
		fnSubmitForm("addFrlLines.html","frmFrlLines");
	}
}
function fnModify(){
	if(fnValidate('Modify')){
		fnSubmitForm("modifyFrlLines.html","frmFrlLines");
	}
}
function fnDelete(){
	if(fnValidate('Delete')){
		if (dbStatus == 9){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertRecordhasalreadybeendeleted' javaScriptEscape='true' />", 'error', 'lstFrlStatus');			
			return false;
		}
		fnSubmitForm("deleteFrlLines.html","frmFrlLines");
	}
}
function fnReject(){
	if(fnValidate('Reject')){
		var balTypes = document.frmFrlLines.htxtBalanceTypes.value;
		for (count1 = 0 ; count1 < balTypes ; count1++){
			if(document.getElementById("chk"+count1).checked){
				balTypeChecked = true;
			}
			if(document.getElementById('htxtcountCalculations'+count1)){
				var calCont = document.getElementById('htxtcountCalculations'+count1).value
				for (var calcIdx = 0 ; calcIdx < calCont ; calcIdx++){
					if(document.getElementById('chkCalc'+count1+calcIdx).checked){
						calculationChecked = true;
					}
				}
			}
		}
		if((!balTypeChecked && !calculationChecked) && document.getElementById('lstRecordIndicator').value == 0){
			showAlert("<message:message code='reject' javaScriptEscape='true' />", "<message:message code='alertOnlypendingrecordscanbeRejected' javaScriptEscape='true' />", 'error', '');
			return false;
		}
		if ((!(document.getElementById('htxtFrlLineDbStaus').value == 0)) && (!(document.getElementById('lstFrlStatus').value == 0))){
			showAlert("<message:message code='reject' javaScriptEscape='true' />", "<message:message code='alertRejectallowedonlyforActiveRecord' javaScriptEscape='true' />", 'error', 'lstFrlStatus');			
			return false;
		}
		
		fnSubmitForm("rejectFrlLines.html","frmFrlLines");
	}
}
function fnConfirmRejApprDeleteModify(operation){
	if(operation == 'Reject')
		fnSubmitForm("rejectFrlLines.html","frmFrlLines");
	else if(operation == 'Approve')
		fnSubmitForm("approveFrlLines.html","frmFrlLines");
	else if(operation == 'Delete')
		fnSubmitForm("deleteFrlLines.html","frmFrlLines");
	else
		fnSubmitForm("modifyFrlLines.html","frmFrlLines");
}
function fnApprove(){
	if(fnValidate('Approve')){
		var balTypes = document.frmFrlLines.htxtBalanceTypes.value;
		for (count1 = 0 ; count1 < balTypes ; count1++){
			if(document.getElementById("chk"+count1).checked){
				balTypeChecked = true;
			}
			if(document.getElementById('htxtcountCalculations'+count1)){
				var calCont = document.getElementById('htxtcountCalculations'+count1).value
				for (var calcIdx = 0 ; calcIdx < calCont ; calcIdx++){
					if(document.getElementById('chkCalc'+count1+calcIdx).checked){
						calculationChecked = true;
					}
				}
			}
		}
		if((!balTypeChecked && !calculationChecked) && document.getElementById('lstRecordIndicator').value == 0){
			showAlert("<message:message code='approve' javaScriptEscape='true' />", "<message:message code='alertOnlypendingrecordscanbeApproved' javaScriptEscape='true' />", 'error', '');
			return false;
		}
		if((!balTypeChecked && !calculationChecked) && recordMaker == currentMaker){
			showAlert("<message:message code='approve' javaScriptEscape='true' />", "<message:message code='alertMakercannotapprove' javaScriptEscape='true' />", 'error', '');
			return false;
		}
		if(document.getElementById('lstRecordIndicator').value == 2 && (document.getElementById('lstFrlStatus').value == 1 || document.getElementById('lstFrlStatus').value == 9 || document.getElementById('lstFrlStatus').value == 2)){
			showAlert("<message:message code='approve' javaScriptEscape='true' />", "<message:message code='alertOnlyactiverecordisallowedforAddPending' javaScriptEscape='true' />", 'error', 'lstFrlStatus');
			return false;
		}
		fnSubmitForm("approveFrlLines.html","frmFrlLines");
	}
}
function fnChangedRecord(intRecordno) {
	document.getElementById("chk"+intRecordno).checked = true;
	var varSourceType=document.getElementById('lstSourceType').value;
	if(varSourceType == 1 || varSourceType == 2 || varSourceType == 3 || varSourceType == 4){	
		tabs.setActiveTab(2);
	}
	tabs.setActiveTab(1);
}
function fnCalcChangedRecord(intRecordno,index) {
	document.getElementById(intRecordno).checked = true;
	$('#tabCalculations'+index+'').dataTable().fnAdjustColumnSizing(false);
	var t = setTimeout(function () { $('#tabCalculations'+index+'').dataTable().fnAdjustColumnSizing(false);},147);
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
 			$('#gridtableID > tbody').append('<tr id="'+intIndex+'" class="'+cls+'"><td align="center">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td>/tr>');
        }
    }
}
function createControlsSimple(intVal, profileAdd){
    for(intIndex = 0; intIndex < intVal; intIndex++){
        if(intIndex==0){
        	 addControls(intIndex,false,profileAdd);
        }else{
        	 var cls="row2";
             if(intIndex%2 ==0){
                 cls="row1";
             }
 			$('#tsbleMain > tbody').append('<tr id="'+intIndex+'" class="'+cls+'"><td align="center">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td>/tr>');
        }
    }
}
function fnExtraRecAdder(Obj){
    elename = '';
	var intidx = 0
	var check = 0;
	var intCount = document.frmFrlLines.htxtBalanceTypes.value;
	for (intidx=intCount-1 ; intidx < intCount ; intidx++){
		check = 0;
		if(!fnDoValidate(intidx)){return false;};
	}
	intidx = intidx + 1;
    addControls(intidx-1,false,true);
	document.frmFrlLines.htxtBalanceTypes.value = intidx ;
	elename = "htxtrecordflag" + (intidx-1);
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
function fnExtraRecAdder2(Obj,count){
    elename = '';
	var intidx = 0
	var check = 0;
	var intCount = document.getElementById("htxtcountCalculations"+count).value;
	for (intidx=intCount-1 ; intidx < intCount ; intidx++){
		check = 0;
		var id=count+""+intidx;
		if(!fnDoValidateCalc(id)){return false;};
	}
        intidx = intidx + 1;
        addControls2(intidx-1,false,true, count);
        document.getElementById("htxtcountCalculations"+count).value = intidx ;
		elename = "htxtrecordflag_" +count+ (intidx-1);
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

		$('#tabCalculations'+count+' > tbody > tr > td > .chosen-container-single .chosen-single div b').css('display','none');
		$('#tabCalculations'+count+'').dataTable().fnAdjustColumnSizing(false);
	    var t = setTimeout(function () { $('#tabCalculations'+count+'').dataTable().fnAdjustColumnSizing(false);}, 100);
	       if('#tabCalculations'+count+'_info'){
        	$('#tabCalculations'+count+'_info').remove();
	       }
	       if('#tabCalculations'+count+'_paginate'){
	   		  $('#tabCalculations'+count+'_paginate').remove();
	       }
	       if('#tabCalculations'+count+'_length'){
	    	 $('#tabCalculations'+count+'_length').remove();
	       }
	       if('#tabCalculations'+count+'_filter'){
	    	 $('#tabCalculations'+count+'_filter').remove();
	       }

}

function fnCheckAllCalca(ctrlName,chkAllName,index){
	  if(ctrlName=='chk'){
	  	  var count=document.getElementById('htxtBalanceTypes').value;
		  for(var intLoop = 0; intLoop < count; intLoop++){
		   if (document.getElementById('chk'+intLoop).disabled == false)
		    document.getElementById('chk'+intLoop).checked = document.getElementById(chkAllName).checked;
		  }
	  }else{
	  	  var count=document.getElementById('htxtcountCalculations'+index).value;
		  for(var intLoop = 0; intLoop < count; intLoop++){
		   if (document.getElementById('chkCalc'+index+intLoop).disabled == false)
		    document.getElementById('chkCalc'+index+intLoop).checked = document.getElementById(chkAllName+index).checked;
		  }
	  }	
}
function fnCheckAll(chkAllName){
	 var count=document.getElementById('htxtBalanceTypes').value;	
	 for(var intLoop = 0; intLoop < count; intLoop++){
		if (document.getElementById('chk'+intLoop).disabled == false)
	    	document.getElementById('chk'+intLoop).checked = document.getElementById(chkAllName).checked;
	} 	
}  
function changeAddImage(index){
	/* var Obj =  document.getElementById('imgAddCtrl'+index);
	if(Obj.style) { Obj.style.cursor = "";}
	Obj.src='images/minus.gif';
	Obj.disabled=true; */
}
function enableFormItems(booleanValue){
	var limit = document.frmFrlLines.elements.length;
	for (i=0;i<limit;i++) {
		document.frmFrlLines.elements[i].disabled = booleanValue;
	}
	var intCount = document.frmFrlLines.htxtBalanceTypes.value;
	for (intidx=0 ; intidx < intCount ; intidx++){			
		changeAddImage(intidx);
	}

}
function fnCountryFrlLinesLocal(txtFrlLines, txtDescription, title){
	var query = "SELECT COUNTRY, LE_BOOK, LEB_DESCRIPTION FROM LE_BOOK WHERE LEB_STATUS = 0";
	var leBook = document.getElementById(txtFrlLines).value;
	if(stringHasValue(leBook)){
		query =  query+" AND LE_BOOK LIKE ___"+leBook+"---! ";
	}
	query = query + " ORDER BY COUNTRY, LE_BOOK";
	fnQueryString('',txtFrlLines, txtDescription, "<message:message code='country'/>", "<message:message code='description'/>", "<message:message code='leBook'/>", title, query, 3);
}
function fnClearFrlBs(){
	if(!stringHasValue(document.getElementById('txtMrlControlLine').value)){
		document.getElementById('txtMrlControlLineDesc').value = "";	
	}
}
function fnClearFrlPl(){
	if(!stringHasValue(document.getElementById('txtFrlControlLinePl').value)){
		document.getElementById('txtFrlControlLinePlDesc').value = "";	
	}
}
var tabs;
var	buildScheduleDetailsDataT1;

$(document).ready(function() {
	 tabs = new Ext.TabPanel({
	        renderTo: 'tabs1',
	        width:'100%',
	        activeTab: 0,
	        margin:'10 0 0 10',
	        frame:true,
	        defaults:{autoHeight: true},
	        items:[
	            {contentEl:'divFrlAttributes', title: "<message:message code='frlAttributes' javaScriptEscape='true'/> ",id:'tab1'},
	            {contentEl:'divBalanceTypes', title: "<message:message code='balanceTypes' javaScriptEscape='true'/>" ,id:'tab2'},
	            {contentEl:'divCalculations', title: "<message:message code='calculations' javaScriptEscape='true'/>" ,id:'tab3'}
	        ]/* ,
	         listeners: {
	                'tabchange': function(tabPanel, tab){
	                    if(tab.id=="tab3"){
	                    	fnClickCalculations();
	                    }
	                }
	            } */
	    });
	  
		document.getElementById('tabs1').style.display='block';

		var cenH=$('#center').parent().height();
		var tabH=0;
		var mvH=0;
		var pagH=0;
		if($('#tableID').length > 0){
			if($('#tableID').height() <= 0){
				tabH = 195;
			}else{
				tabH=$('#tableID').height();
			}
			tabH = tabH + 60; 
		}
		if($('#divMakerVerifier').length>0){
			pagH=$('#divMakerVerifier').height();
		}
		if($('#divMakerVerifierInner').length>0){
			mvH=$('#divMakerVerifierInner').height();
		}

		<% if("Clear".equalsIgnoreCase(actionType)){%>
				var dataH=cenH-tabH-mvH-pagH;
		<%}else{%>
				var dataH=cenH-tabH-mvH-pagH;
		<%}%>
		
	    	$('#divFrlAttributes').css('height',dataH + "px");
	    	$('#divBalanceTypes').css('height',dataH + "px");
	    	$('#divCalculations').css('height',dataH + "px");
	    	
    	tabs.getItem('tab2').on('activate', function(){
		 	if(document.getElementById('gridtableID_wrapper')){
			 	if(document.getElementById('gridtableID_wrapper').length=="0"){
					activeGrid(2);
			 	}
		 	}else{
				activeGrid(2);
			}
			 buildScheduleDetailsDataT.fnAdjustColumnSizing(false);
			 var t = setTimeout(function () { buildScheduleDetailsDataT.fnAdjustColumnSizing(false);}, 100);
		});

    	
    	tabs.getItem('tab3').on('activate', function(){
        	if(fnClickCalculations()){
        		var numItems=document.getElementById("htxtBalanceTypes").value;
        		$('#divCalculations > #tableMain > .display > tbody > tr > td > .chosen-container-single .chosen-single div b').css('display','none');
    			for(var i=0;i<numItems;i++){
    				activeCalgrid(i);
    			}
            }
    	});

    	$(window).resize( function () {
			if(buildScheduleDetailsDataT){
				if(buildScheduleDetailsDataT.length>0){
					buildScheduleDetailsDataT.fnAdjustColumnSizing(false);
					var t = setTimeout(function () { buildScheduleDetailsDataT.fnAdjustColumnSizing(false);}, 100);
				}
			}
			var numItems=document.getElementById("htxtBalanceTypes").value;
			for(var index=0;index<numItems;index++){
				activeCalgrid(index);
			}
        });
    	if($('#txtActionTmp').val() != 'Clear' && $('#txtActionTmp').val() !='QueryResults' && $('#txtSeverity').val() !='F'){
        	tabs.getItem('tab1').disable();
        	tabs.getItem('tab2').disable();
        	tabs.getItem('tab3').disable();
        }
});

function activeGrid(gridID){

	var cenH=$('#center').parent().height();

	if(gridID=="2"){
		gridID="gridtableID";
		var cenH=$('#center').parent().height();
		var tabGH=$('#divBalanceTypes').height();
		var mvH=0;
		var pagH=0;
		
		if($('#divMakerVerifier').length>0){
			pagH=$('#divMakerVerifier').height();
		}
		
		var dataH=tabGH - 60;
		var maxH=(dataH/cenH)*100;
		var maxDataH=(maxH/100)*cenH;
		
		buildScheduleDetailsDataT= $('#'+gridID+'').dataTable( {
			"scrollY":""+dataH+"px",
			"scrollCollapse": true,
			"paging": false,
			"searching": false,
			"info": false,
			"ordering": false,
			"destroy": false,
			"sScrollX": "99%",
			"sScrollXInner": "100%",
			"bAutoWidth": false,
	        "columns": [
	              { width: "3%" },
	              { width: "20%" },
	              { width: "10%" },
	              { width: "10%" },
	              { width: "10%" },
	              { width: "10%" },
	              { width: "10%" },
	              { width: "12%" },
	              { width: "8%" },
	              { width: "8%" },
	              { width: "10%" }
	              ]
		});
		  if($('.dataTables_scrollBody').length>0){
		    	$('.dataTables_scrollBody').css('min-height',"auto");
		    	$('.dataTables_scrollBody').css('max-height',maxDataH + "px");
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
}	
			
function fnClickCalculations(){
	if (!isValidSourceType()){
		showAlert("<message:message code='sourceType' javaScriptEscape='true' />", "<message:message code='alertValidSourceType' javaScriptEscape='true' />", 'error', 'lstSourceType');
		tabs.setActiveTab(0);
		return false;
	}
	var count = document.getElementById("htxtBalanceTypes").value;
	if (count>0){
		for(var i=0;i<count;i++){
			if(document.getElementById("lstFrlBalType"+i).value =='-1'){
				showAlert("<message:message code='balanceType' javaScriptEscape='true' />", "<message:message code='alertBalanceType' javaScriptEscape='true' />", 'error', 'lstFrlBalType'+i);
				tabs.setActiveTab(1);
				return false;				
			}
		}
	}
	if(!checkBalanceTypes()){
		tabs.setActiveTab(1);
		return false;
	}
	return true;
}
function isValidSourceType(){
	var varSourceType=document.getElementById("lstSourceType").value;
	if(varSourceType == -1 || varSourceType== 0 || varSourceType==5){
		return false;
	}
	return true;
}
function checkBalanceTypes(){
	var count=document.getElementById("htxtBalanceTypes").value;
	var flag=true;
	for(var i=0;i<count;i++){
		if(document.getElementById("lstFrlBalType"+i)){
			flag=false;
		   	var BalTypeObj = document.getElementById('lstFrlBalType'+i);
		   	var balTypeDesc = BalTypeObj.options[BalTypeObj.selectedIndex].innerHTML;
			if(document.getElementById("lstCalcBalanceType"+i)==null){
				createTable(i,true);
			   	document.getElementById("lstCalcBalanceType"+i).innerHTML=balTypeDesc;
			   	document.getElementById("htxtdatabasebaltype"+i).value = BalTypeObj.value;
			}else{
			   	document.getElementById("lstCalcBalanceType"+i).innerHTML=balTypeDesc;
			   	document.getElementById("htxtdatabasebaltype"+i).value = BalTypeObj.value;
			}
		}
	}
	if(flag){
		showAlert("<message:message code='calculations' javaScriptEscape='true' />", "<message:message code='alertSelectAtleastOneBalanceType' javaScriptEscape='true' />", 'error', '');
		return false;
	}
	return true;
}
function fnClearAttribute(attrLevel){
	if(attrLevel <10) attrLevel = "0"+attrLevel
	if(!stringHasValue(document.getElementById('txtFrlAttribute'+attrLevel).value)){
		document.getElementById('txtFrlAttribute'+attrLevel+'Desc').value = "";
	}
}
function isHavingDuplicateBalanceTypes(intIndex){
	var array=new Array();
	var intCount = document.frmFrlLines.htxtBalanceTypes.value;
	for(var i=0;i<intCount;i++){
		if(document.getElementById('lstFrlBalType'+i).value!="-1"){
			array.push(document.getElementById('lstFrlBalType'+i).value);
		}	
	}
	for(var i=0;i<array.length;i++){
		for(var j=i+1;j<array.length;j++){
			if(array[i]==array[j]){
				showAlert("<message:message code='calculations' javaScriptEscape='true' />", "Duplicate balance type found.Please select valid Balance type.", '', 'lstFrlBalType'+intIndex);
				return true;
			}
		}
	}
	return false;
}

function fnCopyCalculations(index){
	var totRows=document.getElementById("htxtcountCalculations"+index).value;
	var count=document.getElementById("htxtBalanceTypes").value;
	var seq=0;
	for(var l=0;l<totRows;l++){
		if(!validData(index+""+l))continue;
		seq=seq+1;
	}
	seq=seq+1;
	var isSelected=false;
	var multipleSelected=new Array();	
	for(var i=0;i<count;i++){
		if(document.getElementById("htxtcountCalculations"+i)==null || i==index)continue;
		var countCalc=document.getElementById("htxtcountCalculations"+i).value;
		if(multipleSelected.length==2)break;
		for(var j=0;j<countCalc;j++){
			if(document.getElementById("chkCalc"+i+j).checked){
				multipleSelected.push(i+j);
			}		
		}
	}
	if(multipleSelected.length>=2){
		showAlert("<message:message code='calculations' javaScriptEscape='true' />", "<message:message code='alertPleaseSelectOnlyOneBalanceTypeCalculationstoCopy' javaScriptEscape='true' />", 'error', '');
		return false;
	}
	for(var i=0;i<count;i++){
			if(document.getElementById("htxtcountCalculations"+i)==null || i==index)continue;
			var countCalc=document.getElementById("htxtcountCalculations"+i).value;
			for(var j=0;j<countCalc;j++){
				if(!document.getElementById("chkCalc"+i+j).checked)continue;
				if(!validData(i+""+j)){
					showAlert("<message:message code='calculations' javaScriptEscape='true' />", "<message:message code='alertValidDataNotFoundPleaseCheckOneOfTheSelectedrow' javaScriptEscape='true' />", 'error', '');
					return false;
				}
				isSelected=true;
				var k=0;
				var flag=false;
				for(k=0;k<totRows;k++){
					if(!validData(index+""+k)){//check on the target table rows,if no valid data, dont create new row
						flag=true;
						break;
					}
				}
				if(!flag){
					//alert('no empty row,creating new. dest:'+index+""+totRows);
					addControls2(totRows,false,true,index);
					document.getElementById("htxtcountCalculations"+index).value=parseInt(totRows)+1;
					insertValues(i+""+j,index+""+totRows,seq,index);
					changeAddImage2((parseInt(totRows)-1),index);
					totRows =parseInt(totRows)+1;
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
				}else{
					//alert('found empty row. dest:'+index+""+k);
					insertValues(i+""+j,index+""+k,seq,index);
				}
				seq=seq+1;
			}
	}
	if(!isSelected){
		if(count==1){
			showAlert("<message:message code='copy' javaScriptEscape='true' />", "<message:message code='alertNoOtherBalanceTypesCalculationsFoundToCopy' javaScriptEscape='true' />", 'error', '');
			return false;
		}else{
			showAlert("<message:message code='copy' javaScriptEscape='true' />", "<message:message code='alertPleaseSelectAtleastOneRowOfTheOtherBalanceTypeAndThenClickCopy' javaScriptEscape='true' />", 'error', '');
			return false;
		}
	}
	return true;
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
function insertValues(srcrow,destrow,seq,destBaltype){
	document.getElementById("txtSequence" + destrow).value =seq;
	document.getElementById("lstOperand" + destrow).value =document.getElementById("lstOperand" + srcrow).value;
	document.getElementById("txtMRLFrom" + destrow).value =document.getElementById("txtMRLFrom" + srcrow).value; 
	document.getElementById("txtMRLTo" + destrow).value =document.getElementById("txtMRLTo" + srcrow).value;
	document.getElementById("lstCalcSrcBalanceType" + destrow).value =document.getElementById("lstCalcSrcBalanceType" + srcrow).value;
	document.getElementById("txtConstant" + destrow).value =document.getElementById("txtConstant" + srcrow).value;
	document.getElementById("lstPeriodYear" + destrow).value =document.getElementById("lstPeriodYear" + srcrow).value;
	document.getElementById("lstPeriodMonth" + destrow).value=document.getElementById("lstPeriodMonth" + srcrow).value;
	document.getElementById("lstPeriodMonth" + destrow).value=document.getElementById("lstPeriodMonth" + srcrow).value;
	document.getElementById("lstFrlCalcStatus" + destrow).value = 0;
}
function validData(intidx){
	if (document.getElementById('lstOperand'+intidx).value == "-1"){
		return false;
	}
	if(!stringHasValue(document.getElementById('txtMRLFrom'+intidx).value)){
		return false;
	}
	if(!stringHasValue(document.getElementById('txtMRLTo'+intidx).value)){
		return false;
	}
	var varSourceType=document.getElementById('lstSourceType').value;
	if(varSourceType != "-1" &&
		( varSourceType==2||varSourceType==3 ||varSourceType==4)){
		if(!stringHasValue(document.getElementById('txtConstant'+intidx).value)){
			return false;
		}
		if (document.getElementById('lstPeriodYear'+intidx).value == "-1"){
			return false;
		}
		if (document.getElementById('lstPeriodMonth'+intidx).value == "-1"){
			return false;
		}
	}else{
		if(stringHasValue(document.getElementById('txtConstant'+ intidx).value)){
			return false;
		}
		if (document.getElementById('lstPeriodYear'+intidx).value != "-1"){
			return false;
		}
		if (document.getElementById('lstPeriodMonth'+intidx).value != "-1"){
			return false;
		}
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
    
    if(intIndex % 2==0)
		e1.className  = 'row1';
    else
    	e1.className  = 'row2';
    td1.align='center';
    td2.align='center';
    td3.align='center';
    td4.align='center';
    td5.align='center';
    td6.align='center';
    td7.align='center';
    td8.align='center';
    td9.align='center';
    td10.align='center';
    td11.align='center';
    td1.innerHTML="<input class=checkbox type=checkbox name='chk" + intIndex + "' id='chk" + intIndex + "' >";
    strInnerHtml ="<select class='chosen-select' style='width:100%' name='lstFrlBalType"+ intIndex + "' id='lstFrlBalType"+ intIndex + "' onChange=\"fnChangedRecord('"+ intIndex +"',this);\" onBlur=\"isHavingDuplicateBalanceTypes('"+ intIndex +"');\" size=1>";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code='select' javaScriptEscape='true'/></option>";
    <% for (NumSubTabVb frNumTab : balTypeAC){%>
	   	strInnerHtml = strInnerHtml + "<option value = '<%=frNumTab.getNumSubTab()%>' ><%=frNumTab.getDescription()%></option>";
     <%}%>
    strInnerHtml = strInnerHtml + " </select>";
	td2.innerHTML= strInnerHtml;

	strInnerHtml = "<select class='chosen-select' style='width:100%' name='lstYtdCalc"+ intIndex + "' id='lstYtdCalc"+ intIndex + "' onChange=\"fnChangedRecord('"+ intIndex +"',this);\" size=1>";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code='select' javaScriptEscape='true'/></option>";
    <% for (NumSubTabVb frNumTab : ytdCalAC){%>
	   	strInnerHtml = strInnerHtml + "<option value = '<%=frNumTab.getNumSubTab()%>' ><%=frNumTab.getDescription()%></option>";
     <%}%>
    strInnerHtml = strInnerHtml + " </select>";
	td3.innerHTML= strInnerHtml;
	
    strInnerHtml = "<select class='chosen-select' style='width:100%' name='lstSignChange"+ intIndex + "' id='lstSignChange"+ intIndex + "' onChange=\"fnChangedRecord('"+ intIndex +"',this);\" size=1>";
    strInnerHtml = strInnerHtml + " <option value='-2'><message:message code='select' javaScriptEscape='true'/></option>";
   	strInnerHtml = strInnerHtml + "<option value='1'> 1 </option>";
   	strInnerHtml = strInnerHtml + "<option value='-1'> -1 </option>";
    strInnerHtml = strInnerHtml + " </select>";
	td4.innerHTML= strInnerHtml;

    strInnerHtml = "<select class='chosen-select'  style='width:100%' name='lstIndicator"+ intIndex + "' id='lstIndicator"+ intIndex + "' onChange=\"fnChangedRecord('"+ intIndex +"',this);\" size=1>";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code='select' javaScriptEscape='true'/></option>";
   	strInnerHtml = strInnerHtml + "<option value='B'> <message:message code='better' javaScriptEscape='true'/> </option>";
   	strInnerHtml = strInnerHtml + "<option value='W'> <message:message code='worse' javaScriptEscape='true'/> </option>";
    strInnerHtml = strInnerHtml + " </select>";
	td5.innerHTML= strInnerHtml;

    strInnerHtml = " <select class='chosen-select' style='width:100%' name='lstConversion"+ intIndex + "' id='lstConversion"+ intIndex + "' onChange=\"fnChangedRecord('"+ intIndex +"',this);\" size=1>";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code='select' javaScriptEscape='true'/></option>";
   	strInnerHtml = strInnerHtml + "<option value='Y'> <message:message code='yes' javaScriptEscape='true'/> </option>";
   	strInnerHtml = strInnerHtml + "<option value='N'> <message:message code='no' javaScriptEscape='true'/> </option>";
    strInnerHtml = strInnerHtml + " </select>";
	td6.innerHTML= strInnerHtml;
		
    strInnerHtml = "<select class='chosen-select'  style='width:100%' name='lstFrlBalanceStatus"+ intIndex + "'  id='lstFrlBalanceStatus"+ intIndex + "' onChange=\"fnChangedRecord('"+ intIndex +"',this);\" size=1>";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code='select' javaScriptEscape='true'/></option>";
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
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code='select' javaScriptEscape='true'/></option>";
    <% for (int intidx = 0; intidx < recordIAC.size(); intidx++){%>
    	<%NumSubTabVb frNumTab = (NumSubTabVb) recordIAC.get(intidx);%>
	    	strInnerHtml = strInnerHtml + "<option value = '<%=frNumTab.getNumSubTab()%>' ><%=frNumTab.getDescription()%></option>";
     <%}%>
    strInnerHtml = strInnerHtml + " </select>";
	td8.innerHTML= strInnerHtml;
	    //Maker
    td9.innerHTML ="<label type=text style='text-align:center;width: 80px;color:#000;' name='txtMaker" + intIndex + "' id='txtMaker" + intIndex + "'/>";
    //Verifier
    td10.innerHTML="<label type=text style='text-align:center;width: 80px;color:#000;' name='txtVerifier" + intIndex + "' id='txtVerifier" + intIndex + "' />";
	if(enableA == true || enableA =="true"){
		td11.innerHTML="<a onClick='javascript:fnReviewView("+intIndex+")' style='cursor:hand;color:#4D6096;' href='#' name='Review"+intIndex+"'><message:message code='view' /></a>"; 
	}else{
    	td11.innerHTML="<a style='color: gray;'><message:message code='view' /></a>";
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
function createTable(index,addRow){
    var tableObj = document.getElementById("tableMain");
	var strHtml='<table width="50%" id="tableBalType'+index+'">'+	
		  '<tr height="30px" class="txt">'+
	        '<td class="txt" nowrap="nowrap">Balance Type <font color="#FF0000">*</font></td>'+
	        '<td  width="3" width="30px">:</td>'+
	        '<td width="937"  colspan="13">'+
        	'<label type=text style="text-align:center;width: 80px;color:#000; font-weight: bold; padding-left:10px; padding-right:10px;" name="lstCalcBalanceType'+index+'" id="lstCalcBalanceType'+index+'"></label>'+
          '&nbsp;<label onClick="fnCopyCalculations('+index+');" id="btnCopy" class="msgButton" style="border-radius:0px !important;"><message:message code="copy" javaScriptEscape="true"/></label>'+
	          '<input type="hidden" name="htxtcountCalculations'+index+'" id="htxtcountCalculations'+index+'" value="0">'+
	          '<input type="hidden" name="htxtdatabasebaltype'+index+'" id="htxtdatabasebaltype'+index+'" value="-1">'+
	        '</td>'+
	      '</tr>'+
	      '</table>'+
      	      '<table  class="display" id="tabCalculations'+index+'">'+
		      '<thead>'+
		      '<tr>'+
				'<th style="width:2%" class="ui-state-default" nowrap="nowrap" >'+
					'<input class=checkbox type="checkbox" name="chkCalcAll'+index+'" id="chkCalcAll'+index+'" onClick="javascript:fnCheckAllCalca(\'chkCalc\',\'chkCalcAll\','+index+')" />'+
				'</th>'+      
				'<th style="width:5%" class="ui-state-default" nowrap="nowrap"><message:message code="seq" javaScriptEscape="true" /> <font color="#FF0000">*</font></th>'+
		        '<th style="width:5%" class="ui-state-default" nowrap="nowrap"><message:message code="operand" javaScriptEscape="true" /></th>'+
		        '<th style="width:8%" class="ui-state-default" nowrap="nowrap"><message:message code="frlLineStart" javaScriptEscape="true" /></th>'+
		        '<th style="width:8%" class="ui-state-default" nowrap="nowrap"><message:message code="frlLineEnd" javaScriptEscape="true" /></th>'+
		        '<th style="width:14%" class="ui-state-default" nowrap="nowrap"><message:message code="sourceBalanceType" javaScriptEscape="true" /></th>'+
		        '<th style="width:10%" class="ui-state-default" nowrap="nowrap"><message:message code="constant" javaScriptEscape="true" /></th>'+
		        '<th style="width:7%" class="ui-state-default" nowrap="nowrap"><message:message code="periodYear" javaScriptEscape="true" /></th>'+
				'<th style="width:7%" class="ui-state-default" nowrap="nowrap"><message:message code="periodMonth" javaScriptEscape="true" /></th>'+
				'<th style="width:8%" class="ui-state-default" nowrap="nowrap"><message:message code="status" javaScriptEscape="true" /></th>'+
				'<th style="width:10%" class="ui-state-default" nowrap="nowrap" style="white-space: nowrap;"><message:message code="recordIndicator" javaScriptEscape="true" /></th>'+	
				'<th style="width:5%" class="ui-state-default" nowrap="nowrap"><message:message code="maker" javaScriptEscape="true" /></th>'+
				'<th style="width:5%" class="ui-state-default" nowrap="nowrap"><message:message code="verifier" javaScriptEscape="true" /></th>'+
				'<th style="width:7%" class="ui-state-default" nowrap="nowrap"><message:message code="review" javaScriptEscape="true" /></th>'+	
			  '</tr>'+
			  '</thead>'+
			  '<tbody>'+
			  '</tbody>'+
			'</table>'+
			'<div width="100%" id="divMakerVerifier">'+
			  '<div id="addRowGrid">'+
					'<a href="#" title="Add Row" onclick="javascript:fnExtraRecAdder2(this,'+index+');" class="msgButton" style="text-decoration:none;margin:0px !important;border-radius:0px !important;"><message:message code="addRow"/></a>'+
				'</div><br/>';
				if(tableObj.innerHTML==""){
					tableObj.innerHTML=strHtml;
				}else{
					$("#tableMain").append(strHtml);
				}		
		if(addRow){
			var count=document.getElementById("htxtcountCalculations"+index).value;
			addControls2(parseInt(count),false,true,index);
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
			document.getElementById("htxtcountCalculations"+index).value=parseInt(count)+1;
		}
}

function activeCalgrid(index){
	var cenH=$('#center').parent().height();
	var tabGH=$('#divBalanceTypes').height();
	var mvH=0;
	var pagH=0;
	if($('#divMakerVerifier').length>0){
		pagH=$('#divMakerVerifier').height();
	}
	var dataH=tabGH - (pagH+37);
	var maxH=(dataH/cenH)*100;
	var maxDataH=(maxH/100)*cenH;

	if(document.getElementById('tabCalculations'+index+'_wrapper')){
		 $('#tabCalculations'+index+'').dataTable().fnAdjustColumnSizing(false);
		 var t = setTimeout(function () { $('#tabCalculations'+index+'').dataTable().fnAdjustColumnSizing(false);}, 147);
	}else{
			table = $('#tabCalculations'+index+'').dataTable( {
			"scrollY":"auto",
			"scrollCollapse": true,
			"paging": false,
			"searching": false,
			"info": false,
			"ordering": false,
			"destroy": false,
			"sScrollX": "99%",
			"sScrollXInner": "100%",
			"bAutoWidth": false,
	        "columns": [
	              { width: "2%" },
	              { width: "5%" },
	              { width: "5%" },
	              { width: "8%" },
	              { width: "8%" },
	              { width: "14%" },
	              { width: "10%" },
	              { width: "7%" },
	              { width: "7%" },
	              { width: "8%" },
	              { width: "10%" },
	              { width: "5%" },
	              { width: "5%" },
	              { width: "7%" }
	              ]
		});
		$('#tabCalculations'+index+'').dataTable().fnAdjustColumnSizing(false);
		 var t = setTimeout(function () { $('#tabCalculations'+index+'').dataTable().fnAdjustColumnSizing(false);}, 147);
		 
	    if($('.dataTables_scrollBody').length>0){
		    $('.dataTables_scrollBody').css('height',"auto");
		    $('.dataTables_scrollBody').css('min-height',"150px");
	    	$('.dataTables_scrollBody').css('max-height',maxDataH + "px");
	    }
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

function checkDuplicateBalType(obj,index){
	if(obj.value=='-1'){
		return;
	}
	var count =document.getElementById("htxtBalanceTypes").value;
	for(var i=0;i<count;i++){
		if(document.getElementById("lstCalcBalanceType"+i)==null || i==index)continue;
		if(obj.value==document.getElementById("lstCalcBalanceType"+i).value){
			showAlert("<message:message code='calculations' javaScriptEscape='true' />", "<message:message code='alertDuplicateBalanceTypeFoundPleaseChangeTheBalanceType' javaScriptEscape='true' />", 'error', '');
			obj.value='-1';
			obj.focus();
			return;		
		}
	}
}
function changeAddImage2(index,count){
	/* var Obj =  document.getElementById('imgAddCtrl2'+count+index);
	if(Obj.style) { Obj.style.cursor = "";}
	Obj.src='images/minus.gif';
	Obj.disabled=true; */
}
function addControls2(intIndex,aEnable,enableAddRow,count){
    var strInnerHtml = "";
    var tableObj = document.getElementById("tabCalculations"+count);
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
    /* if(intIndex % 2==0)
		e1.className  = 'row1';
    else
    	e1.className  = 'row2'; */
    td1.align='center';
    td2.align='center';
    td3.align='center';
    td4.align='left';
    td5.align='left';
    td6.align='center';
    td7.align='center';
    td8.align='center';
    td9.align='center';
    td10.align='center';
    td11.align='center';
    td12.align='center';
    td13.align='center';
    td14.align='center';
    td15.align='center'; 
    
    //checkbox.
    intIndex=count+""+intIndex;
    strInnerHtml ='<input class=checkbox type="checkbox" name="chkCalc'+intIndex+'" id="chkCalc'+intIndex+'" />';
   	var value="";
   	if(document.getElementById('lstCalcBalanceType'+count) && document.getElementById('lstCalcBalanceType'+count).innerHTML != ""){
		value=document.getElementById('lstCalcBalanceType'+count).innerHTML;
	}
	strInnerHtml = strInnerHtml +'<input type="hidden" name="lstCalBalanceType'+intIndex+'" id="lstCalBalanceType'+intIndex+'" value="'+value+'"/>';
    td1.innerHTML=strInnerHtml;
    td2.innerHTML='<input class=" x-form-text x-form-field" type="text" name="txtSequence'+intIndex+'" id="txtSequence'+intIndex+'" style="text-align:right;width:92%;" size="5" maxlength="3" value="" onkeypress="return blockNonNumbers(this, event, false, false);fnCalcChangedRecord(\'chkCalc'+ intIndex +'\','+ count+');insertBalType('+count+');" onBlur="fnOnlyInt(event,this);fnCalcChangedRecord(\'chkCalc'+ intIndex +'\','+ count+');isHavingDuplicateCalculations(\''+intIndex+'\','+count+');">';
    
    strInnerHtml = '<select class="chosen-select" style="width:100%" name="lstOperand'+intIndex+'" id="lstOperand'+intIndex+'" size="1" onChange="insertBalType('+count+');fnCalcChangedRecord(\'chkCalc'+ intIndex +'\','+ count+');">';
	strInnerHtml = strInnerHtml +'<option value="-1"><message:message code="select" javaScriptEscape="true"/></option>';
	strInnerHtml = strInnerHtml +'<option value="+">+</option>';
	strInnerHtml = strInnerHtml +'<option value="-" >-</option>';
	strInnerHtml = strInnerHtml +'<option value="*">*</option>';
	strInnerHtml = strInnerHtml +'<option value="/">/</option>';
	strInnerHtml = strInnerHtml +'</select>';
    td3.innerHTML=strInnerHtml;
   	strInnerHtml = '<input class=" x-form-text x-form-field" type="text" style="text-transform: uppercase;width:70%;" name="txtMRLFrom'+intIndex+'" id="txtMRLFrom'+intIndex+'" size="13" maxlength="8" value="" onkeyup="return fnEnterAlphaNumber(event, this);" onKeyPress="return fnEnterAlphaNumber(event, this);fnCalcChangedRecord(\'chkCalc'+ intIndex +'\','+ count+');insertBalType('+count+');" onBlur="fnEnterAlphaNumber(event, this);fnCalcChangedRecord(\'chkCalc'+ intIndex +'\','+ count+');">';
	strInnerHtml = strInnerHtml +'&nbsp;<img src="resources/themes/images/nav_screen_23.png" class="magimg" width="17" height="16" style="cursor:hand" name="1" onClick="fnShowPopup3(\'txtMRLFrom'+intIndex+'\',this);">';        	
    td4.innerHTML=strInnerHtml;
    strInnerHtml = '<input class=" x-form-text x-form-field" type="text" style="text-transform: uppercase;width:70%;" name="txtMRLTo'+intIndex+'" id="txtMRLTo'+intIndex+'" size="13" maxlength="8" value="" onKeyup="return fnEnterAlphaNumber(event, this);" onKeyPress="return fnEnterAlphaNumber(event, this);insertBalType('+count+');fnCalcChangedRecord(\'chkCalc'+ intIndex +'\','+ count+');" onBlur="fnEnterAlphaNumber(event, this);fnCalcChangedRecord(\'chkCalc'+ intIndex +'\','+ count+');">';
	strInnerHtml = strInnerHtml +'&nbsp;<img src="resources/themes/images/nav_screen_23.png" class="magimg" width="17" height="16" style="cursor:hand" name="1" onClick="fnShowPopup3(\'txtMRLTo'+intIndex+'\',this);">';        	
    td5.innerHTML=strInnerHtml;
	strInnerHtml = '<select class="chosen-select" style="width:100%" name="lstCalcSrcBalanceType'+intIndex+'" id="lstCalcSrcBalanceType'+intIndex+'" size="1" onChange="insertBalType('+count+');fnCalcChangedRecord(\'chkCalc'+ intIndex +'\','+ count+');">';
	strInnerHtml = strInnerHtml +'<option value="-1"><message:message code="select" javaScriptEscape="true"/></option>';
    <% for (NumSubTabVb frNumTab : balTypeAC){%>
   		strInnerHtml = strInnerHtml + "<option value = '<%=frNumTab.getNumSubTab()%>' ><%=frNumTab.getDescription()%></option>";
 	<%}%>
    strInnerHtml = strInnerHtml +'</select>';
    td6.innerHTML=strInnerHtml;
   	strInnerHtml = '<input class=" x-form-text x-form-field" type="text" name="txtConstant'+intIndex+'" id="txtConstant'+intIndex+'" style="text-align:right;width:96%" size="27" maxlength="20" onBlur="extractNumber(this,16,2,false);fnCalcChangedRecord(\'chkCalc'+ intIndex +'\','+ count+');fnAddComma(this, 2);" onKeyUp="extractNumber(this,16,2,false);" onKeyPress="return blockNonNumbers(this, event, true, false);insertBalType('+count+');fnCalcChangedRecord(\'chkCalc'+ intIndex +'\','+ count+');">';
   	td7.innerHTML=strInnerHtml;
    strInnerHtml = '<select class="chosen-select" style="width:100%" name="lstPeriodYear'+intIndex+'" id="lstPeriodYear'+intIndex+'" size="1" onChange="insertBalType('+count+');fnCalcChangedRecord(\'chkCalc'+ intIndex +'\','+ count+');">';
    strInnerHtml = strInnerHtml +'<option value="-1"><message:message code="select" javaScriptEscape="true"/></option>';
    strInnerHtml = strInnerHtml +'<option value="-2"> -2</option>';
    strInnerHtml = strInnerHtml +'<option value="-1"> -1</option>';
    strInnerHtml = strInnerHtml +'<option value="0"> 0</option>';
    strInnerHtml = strInnerHtml +'</select>';
    td8.innerHTML=strInnerHtml;
    strInnerHtml = '<select class="chosen-select" style="width:100%" name="lstPeriodMonth'+intIndex+'" id="lstPeriodMonth'+intIndex+'" size="1" onChange="insertBalType('+count+');fnCalcChangedRecord(\'chkCalc'+ intIndex +'\','+ count+');">';
    strInnerHtml = strInnerHtml +'<option value="-1"><message:message code="select" javaScriptEscape="true"/></option>';
    strInnerHtml = strInnerHtml +'<option value="-2"> -2</option>';
    strInnerHtml = strInnerHtml +'<option value="-1"> -1</option>';
    strInnerHtml = strInnerHtml +'<option value="0"> 0</option>';
    strInnerHtml = strInnerHtml +'</select>';
	td9.innerHTML=strInnerHtml;
    strInnerHtml = '<select class="chosen-select" style="width:100%" name="lstFrlCalcStatus'+intIndex+'" id="lstFrlCalcStatus'+intIndex+'" size="1" onChange="insertBalType('+count+');fnCalcChangedRecord(\'chkCalc'+ intIndex +'\','+ count+');">';
	strInnerHtml = strInnerHtml +'<option value="-1"><message:message code="select" javaScriptEscape="true"/></option>';
    <% for (int intidx = 0; intidx < statusAC.size(); intidx++){%>
	<%NumSubTabVb frNumTab = (NumSubTabVb) statusAC.get(intidx);%>
    	strInnerHtml = strInnerHtml + "<option value = '<%=frNumTab.getNumSubTab()%>' ><%=frNumTab.getDescription()%></option>";
 	<%}%>
	strInnerHtml = strInnerHtml +'</select>';
	strInnerHtml = strInnerHtml + " <input type='hidden' name='htxtdatabasestatus_" + intIndex + "' id='htxtdatabasestatus_" + intIndex + "' value='0' >";
	strInnerHtml = strInnerHtml + " <input type='hidden' name='htxtdatabaserecordindicator_" + intIndex + "' id='htxtdatabaserecordindicator_" + intIndex + "' value='-1' >";
	strInnerHtml = strInnerHtml + " <input type='hidden' name='htxtaddflag_" + intIndex + "' id='htxtaddflag_" + intIndex + "' value='-1' >";
	td10.innerHTML=strInnerHtml;
    strInnerHtml = '<select class="chosen-select"style="width:100%" name="lstMrlCalcRecordIndicator'+intIndex+'" id="lstMrlCalcRecordIndicator'+intIndex+'" size="1" onChange="fnCalcChangedRecord(\'chkCalc'+ intIndex +'\','+ count+');">';
	strInnerHtml = strInnerHtml +'<option value="-1"><message:message code="select" javaScriptEscape="true"/></option>';
    <% for (int intidx = 0; intidx < recordIAC.size(); intidx++){%>
	<%NumSubTabVb frNumTab = (NumSubTabVb) recordIAC.get(intidx);%>
    	strInnerHtml = strInnerHtml + "<option value = '<%=frNumTab.getNumSubTab()%>' ><%=frNumTab.getDescription()%></option>";
 	<%}%>
    strInnerHtml = strInnerHtml +'</select>';
    strInnerHtml = strInnerHtml + " <input type = hidden name='htxtCalcnewflag" + intIndex + "' id='htxtCalcnewflag" + intIndex + "' value='true'> ";
    strInnerHtml = strInnerHtml + " <input type = hidden name='htxtrecordflag_" + intIndex + "' id='htxtrecordflag_" + intIndex + "'> ";
    strInnerHtml = strInnerHtml + " <input type = hidden name='htxtstatus_" + intIndex + "' id='htxtstatus_" + intIndex + "' value=-1> ";
    strInnerHtml = strInnerHtml + " <input type = hidden name='htxtDateCreated_" + intIndex + "' id='htxtDateCreated_" + intIndex + "'> ";
    strInnerHtml = strInnerHtml + " <input type = hidden name='htxtDateLastModified_" + intIndex + "' id='htxtDateLastModified_" + intIndex + "'> ";
    td11.innerHTML=strInnerHtml;
    //Maker
    td12.innerHTML=  " <input class='txt' type=text style='border:0px;text-align:center' name='txtmkr_" + intIndex + "' id='txtmkr_" + intIndex + "' maxlength=10 size=10 readonly>";
    //Verifier
    td13.innerHTML=   " <input class='txt' type=text style='border:0px;text-align:center' name='txtverifr_" + intIndex + "' id='txtverifr_" + intIndex + "' maxlength=10 size=10 readonly>";
   if(aEnable == true || aEnable == "true")
    td14.innerHTML= "<a href='#' style='cursor:hand;color:#4D6096;' onclick='javascript:fnViewApprovedCalculations("+count+",\""+intIndex+"\");' name='Review"+intIndex+"' id='Review"+intIndex+"'><message:message code='view'/></a>";
   else
    td14.innerHTML= "<a style='color: gray;'><message:message code='view'/></a>";
 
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
		if($('#tabCalculations'+count+' > tbody > tr#'+intIndex+'').length > 0){
			$('#tabCalculations'+count+' > tbody > tr#'+intIndex+'').html(td1);
			$('#tabCalculations'+count+' > tbody > tr#'+intIndex+'').append(td2);
			$('#tabCalculations'+count+' > tbody > tr#'+intIndex+'').append(td3);
			$('#tabCalculations'+count+' > tbody > tr#'+intIndex+'').append(td4);
			$('#tabCalculations'+count+' > tbody > tr#'+intIndex+'').append(td5);
			$('#tabCalculations'+count+' > tbody > tr#'+intIndex+'').append(td6);
			$('#tabCalculations'+count+' > tbody > tr#'+intIndex+'').append(td7);
			$('#tabCalculations'+count+' > tbody > tr#'+intIndex+'').append(td8);
			$('#tabCalculations'+count+' > tbody > tr#'+intIndex+'').append(td9);
			$('#tabCalculations'+count+' > tbody > tr#'+intIndex+'').append(td10);
			$('#tabCalculations'+count+' > tbody > tr#'+intIndex+'').append(td11);
			$('#tabCalculations'+count+' > tbody > tr#'+intIndex+'').append(td12);
			$('#tabCalculations'+count+' > tbody > tr#'+intIndex+'').append(td13);
			$('#tabCalculations'+count+' > tbody > tr#'+intIndex+'').append(td14);
		}else{
			tableObj.getElementsByTagName('tbody')[0].appendChild(e1);
		}
	}
}
function fnShowPopup3(element,obj){
	fnFrl(element, '', "<message:message code='frlLineStart' javaScriptEscape='true' />", 0);
}
function addAddImage2(index){
	var tableId=document.getElementById('tabCalculations');
	tableId.rows[index+1].cells[14].innerHTML="<img id = 'imgAddCtrl2" + index + "' width=20 onclick='javascript:fnExtraRecAdder2(this);' src='images/NewRecord.png' style='cursor:hand;'>";	
}
function isHavingDuplicateCalculations(intIndex,count){
	var array=new Array();
	var intCount = document.getElementById('htxtcountCalculations'+count).value;
	for(var i=0;i<intCount;i++){
		if(document.getElementById('htxtdatabasebaltype'+count).value!="-1" && document.getElementById('txtSequence'+count+i).value!=""){
			array.push(document.getElementById('htxtdatabasebaltype'+count).value+'$'+document.getElementById('txtSequence'+count+i).value);
		}	
	}
	for(var i=0;i<array.length;i++){
		for(var j=i+1;j<array.length;j++){
			if(array[i]==array[j]){
				showAlert("<message:message code='sequence' javaScriptEscape='true' />", "<message:message code='alertDuplicateBalanceTypeAndSequenceCombinationFoundPleaseModifyTheSequence' javaScriptEscape='true' />", 'error', 'txtSequence'+intIndex);
				calculations();
				if(!document.getElementById('txtSequence'+intIndex).disabled){
					document.getElementById('txtSequence'+intIndex).value="";
					document.getElementById('txtSequence'+intIndex).focus();
				}
				return true;
			}
		}
	}
	return false;
}
function insertBalType(index){
	if(document.getElementById('htxtdatabasebaltype'+index).value == "-1"){
		showAlert("<message:message code='balType' javaScriptEscape='true' />", "<message:message code='alertSelectBalanceType' javaScriptEscape='true' />", 'error', '');
		document.getElementById('htxtdatabasebaltype'+index).focus();
	}
}
function minimizeQueryPopup(){
       	if(document.getElementById('lightcontentreview')){
        	document.getElementById('lightcontentreview').style.display='none';
        	document.getElementById('fadecontentreview').style.display='none';
        }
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
}
function fnFrlAttributeAddMod(level, attribute){
	if(attribute < 10) attribute = "0"+attribute;
	var queryString='';
	var attributeId = 'txtFrlAttribute'+attribute;
	var attributeDescId = 'txtFrlAttribute'+attribute+'Desc';
	var saltToken = "<c:out value='${csrfPreventionSalt}'/>"
	queryString=queryString+'frlAttribute='+document.getElementById('txtFrlAttribute'+attribute).value;
	queryString=queryString+'&makerName='+attributeId;
	queryString=queryString+'&verifierName='+attributeDescId;
	queryString=queryString+'&frlAttributeLevel='+level;
	queryString=queryString+'&csrfPreventionSalt='+saltToken
	
   	if(ajx_req1){
  		ajx_req1.abort();
  	}
    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'frlAttributesAddMod.html?'+queryString,
	 	 type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	 	 beforeSend: function (){
         	showProgressBar();
         	document.getElementById('lightcontentSelection').style.display='none';
			document.getElementById('fadecontentSelection').style.display='none';
      	 }, complete: function (){
	       	hideProgressBar();
	       	document.getElementById('lightcontentSelection').style.display='block';
			document.getElementById('fadecontentSelection').style.display='block';
 	        $('#lightcontentSelection').css('width','540px');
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
	 			$('body').append('<div id="commonOverlay"></div>');
     	 }, success: function(output) {
		 	 if(output!="" && output!="0"){
			 	 $('#lightcontentSelection').html(output);
		      }
 			}
	});
}
function fnSourceTypeChange(){
	var varSourceType=document.getElementById("lstSourceType").value;
	if(varSourceType != "-1" && ( varSourceType != 1 ||varSourceType !=2 || varSourceType !=3 || varSourceType !=4 )){
		tabs.setActiveTab(0);
	}
}
</script>
<form method="POST" name="frmFrlLines" id="frmFrlLines">
	<input type="hidden" name="txtRecodCount" value="<%=intRecCount%>"/>
	<input type="hidden" name="isPagination" id="isPagination" value="false"/>
	<input type= "hidden" name="htxtBalanceTypes" id="htxtBalanceTypes" value="<%=intRecCount == 0 ? 1: intRecCount%>">
	<input type="hidden" id="idPreviousActionType" name="previousActionType"/>
	
	<input type="hidden" name="maker" value="<%=frlLinesVb.getMaker()%>"/>
	<input type="hidden" name="verifier" value="<%=frlLinesVb.getVerifier()%>"/>
	<input type = "hidden" name="htxtFrlLineDbStaus" id="htxtFrlLineDbStaus" value="<%=frlLinesVb.getFrlStatus()%>">
	
	<input type = "hidden" name = "htxtMapingBaltypes" id="htxtMapingBaltypes" value="0">
	<input type = "hidden" name="htxtCountMappings" id="htxtCountMappings" value="0">
	
	<input type="hidden" id="txtActionTmp" value="<%=actionType%>"/>
	<input type="hidden" id="txtSeverity" value="<%=strSeverity%>"/>
	<input type="hidden" name="csrfPreventionSalt" id="txtCsrfPreventionSalt" value="<c:out value='${csrfPreventionSalt}'/>"/>
	
	<table width="100%" cellspacing="0" cellpadding="0" border="0" id="tableID">
		<tr>
		<td nowrap><message:message code="recordIndicator" /></td>
		<td>
	       <select class="chosen-select" name="recordIndicator" id="lstRecordIndicator" style="width:383px;">
	       <option selected value="-1"><message:message code="select" /></option>
				<% for (Ctr = 0; Ctr < recordIAC.size(); Ctr++){
					vObjNumTab = (NumSubTabVb) recordIAC.get(Ctr);
					if (frlLinesVb.getRecordIndicator()== vObjNumTab.getNumSubTab()){%>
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
				<select class="chosen-select" name="frlStatus" id="lstFrlStatus" style="width:383px;">
				<option value="-1"><message:message code="select" /></option>
				<% for (NumSubTabVb numSubTabVb : statusAC){
				if (frlLinesVb.getFrlStatus()== numSubTabVb.getNumSubTab()){%>
				<option Selected value = "<%=numSubTabVb.getNumSubTab()%>" >  <%=numSubTabVb.getDescription().trim()%></option>
				<%}else{%>
				<option value = "<%=numSubTabVb.getNumSubTab()%>" >  <%=numSubTabVb.getDescription().trim()%></option>
				<%}}%>
				</select>
		</td>
	</tr>
		<tr>
			<td id="tdID"><message:message code="frlLine" />&nbsp;<span style="color:red;">*</span></td>
			<td id="tdID"> 
				<input type="text" style="width: 375px;text-transform: uppercase" autocomplete="off" 
				size="25" onblur="return fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
				maxlength="8" value="<%=frlLinesVb.getFrlLine()%>" id="txtFrlLine" name="frlLine" class=" x-form-text x-form-field">
			</td>
			<td id="tdID"><message:message code="shortDescription" /></td>
			<td id="tdID">
				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="frlShortDesc" style="width: 375px;"
				id="txtFrlShortDesc" value="<%=frlLinesVb.getFrlShortDesc()%>" maxlength="20">
			</td>
		</tr>
		<tr>
			<td id="tdID"><message:message code="description" /></td>
			<td id="tdID">
				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="frlDescription" style="width: 375px;"
				id="txtFrlDescription" value="<%=frlLinesVb.getFrlDescription()%>" maxlength="45">
			</td>
		</tr>
		<tr>
			<td id="tdID"><message:message code="sourceType" /></td>
			<td id="tdID">
				<select class="chosen-select"  name="sourceType" id="lstSourceType" style="width:383px;" onchange="fnSourceTypeChange()">
					<option value="-1"><message:message code="select" /></option>
					<% for (NumSubTabVb numSubTabVb : sourceTypeAC){
						if (frlLinesVb.getSourceType()== numSubTabVb.getNumSubTab()){%>
							<option Selected value = "<%=numSubTabVb.getNumSubTab()%>" >  <%=numSubTabVb.getDescription().trim()%></option>
						<%}else{%>
							<option value = "<%=numSubTabVb.getNumSubTab()%>" >  <%=numSubTabVb.getDescription().trim()%></option>
						<%}}%>
				</select>
			</td>
			<td id="tdID"><message:message code="frlType" /></td>
			<td id="tdID">
				<select class="chosen-select" name="frlType" id="lstFrlType" style="width:383px;">
					<option value="-1"><message:message code="select" /></option>
					<% for (NumSubTabVb numSubTabVb : frlTypeAC){
						if (frlLinesVb.getFrlType() == numSubTabVb.getNumSubTab()){%>
							<option Selected value = "<%=numSubTabVb.getNumSubTab()%>" >  <%=numSubTabVb.getDescription().trim()%></option>
						<%}else{%>
							<option value = "<%=numSubTabVb.getNumSubTab()%>" >  <%=numSubTabVb.getDescription().trim()%></option>
						<%}}%>
				</select>
			</td>			
		</tr>
		<tr>
			<td nowrap id="tdID"><message:message code="mrlControlLine" /></td>
			 <td id="tdID">
				<input type="text" onblur=" fnEnterAlphaNumber(event, this);fnClearFrlBs()" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" style="width: 375px;text-transform: uppercase" 
				autocomplete="off" maxlength="7" size="20" class=" x-form-text x-form-field" value="<%=frlLinesVb.getMrlControlLine()%>" id="txtMrlControlLine" name="mrlControlLine">
				<img src="resources/themes/images/nav_screen_23.png" class="magimg" onclick="fnMrl('txtMrlControlLine','txtMrlControlLineDesc','<message:message code='mrlControlLine' />',0)"/>
			</td>
			<td nowrap id="tdID"><message:message code="description" /></td>
			 <td id="tdID">
				<input type="text"  style="width: 375px;" autocomplete="off" size="25" 
				maxlength="45" readonly="readonly" value="<%=frlLinesVb.getMrlControlLineDesc()%>" id="txtMrlControlLineDesc" name="mrlControlLineDesc" class=" x-form-text x-form-field">
			</td>
		</tr>
	</table>
	<div id="tabs1" style="display:none;padding:10px;">
		<div id="divFrlAttributes" class="x-hide-display">
			<table style="width: 100%; padding-top: 5px; padding-bottom: 15px;" >
				<tr>
					<td style="padding-left: 10px;" nowrap id="tdID"><message:message code="attribute1" /></td>
					<td id="tdID">
						<input class=" x-form-text x-form-field" type="text" autocomplete="off" name="frlAttribute01" 
						style="width: 100px; text-transform: uppercase;" maxlength="8" id="txtFrlAttribute01" value="<%=frlLinesVb.getFrlAttribute01()%>"
						onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" onBlur="fnEnterAlphaNumber(event, this); fnClearAttribute(1);">
						 
						<img src="images/nav_screen_23.png" id="imgFrlAttribute01" class="magimg" 
						onclick="fnFrlAttributePending('txtFrlAttribute01','txtFrlAttribute01Desc', 1,'<message:message code='attribute1'/>')" />
					</td>
					<td nowrap style="padding-left: 50px;" id="tdID"><message:message code="description" /></td>
					<td id="tdID"><input class=" x-form-text x-form-field"
						type="text" autocomplete="off" name="frlAttribute01Desc"
						style="width: 375px;" id="txtFrlAttribute01Desc" value="<%=frlLinesVb.getFrlAttribute01Desc()%>" readonly="readonly"/>
						<img src="images/plusminus2.gif" style="width: 20px !important; height: 20px !important;" id="imgFrlAttributeAddMod" class="magimg" onclick="fnFrlAttributeAddMod(1, 1)" />						
					</td>
				</tr>
				<tr>
					<td style="padding-left: 10px;" nowrap id="tdID"><message:message code="attribute2" /></td>
					<td id="tdID">
						<input class=" x-form-text x-form-field" type="text" autocomplete="off" name="frlAttribute02" 
						style="width: 100px; text-transform: uppercase;" maxlength="8" id="txtFrlAttribute02" value="<%=frlLinesVb.getFrlAttribute02()%>"
						onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" onBlur="fnEnterAlphaNumber(event, this); fnClearAttribute(2);">
						 
						<img src="images/nav_screen_23.png" id="imgFrlAttribute02" class="magimg" 
						onclick="fnFrlAttributePending('txtFrlAttribute02','txtFrlAttribute02Desc', 2,'<message:message code='attribute2'/>')" />
					</td>
					<td nowrap style="padding-left: 50px;" id="tdID"><message:message code="description" /></td>
					<td id="tdID"><input class=" x-form-text x-form-field"
						type="text" autocomplete="off" name="frlAttribute02Desc"
						style="width: 375px;" id="txtFrlAttribute02Desc" value="<%=frlLinesVb.getFrlAttribute02Desc()%>" readonly="readonly"/>
						<img src="images/plusminus2.gif" style="width: 20px !important; height: 20px !important;" id="imgFrlAttributeAddMod" class="magimg" onclick="fnFrlAttributeAddMod(2, 2)" />
					</td>
				</tr>
				<tr>
					<td style="padding-left: 10px;" nowrap id="tdID"><message:message code="attribute3" /></td>
					<td id="tdID">
						<input class=" x-form-text x-form-field" type="text" autocomplete="off" name="frlAttribute03" 
						style="width: 100px; text-transform: uppercase;" maxlength="8" id="txtFrlAttribute03" value="<%=frlLinesVb.getFrlAttribute03()%>"
						onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" onBlur="fnEnterAlphaNumber(event, this); fnClearAttribute(3);">
						 
						<img src="images/nav_screen_23.png" id="imgFrlAttribute03" class="magimg" 
						onclick="fnFrlAttributePending('txtFrlAttribute03','txtFrlAttribute03Desc', 3,'<message:message code='attribute3'/>')" />
					</td>
					<td nowrap style="padding-left: 50px;" id="tdID"><message:message code="description" /></td>
					<td id="tdID"><input class=" x-form-text x-form-field"
						type="text" autocomplete="off" name="frlAttribute03Desc"
						style="width: 375px;" id="txtFrlAttribute03Desc" value="<%=frlLinesVb.getFrlAttribute03Desc()%>" readonly="readonly"/>
						<img src="images/plusminus2.gif" style="width: 20px !important; height: 20px !important;" id="imgFrlAttributeAddMod" class="magimg" onclick="fnFrlAttributeAddMod(3, 3)" />
					</td>
				</tr>
				<tr>
					<td style="padding-left: 10px;" nowrap id="tdID"><message:message code="attribute4" /></td>
					<td id="tdID">
						<input class=" x-form-text x-form-field" type="text" autocomplete="off" name="frlAttribute04" 
						style="width: 100px; text-transform: uppercase;" maxlength="8" id="txtFrlAttribute04" value="<%=frlLinesVb.getFrlAttribute04()%>"
						onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" onBlur="fnEnterAlphaNumber(event, this); fnClearAttribute(4);">
						 
						<img src="images/nav_screen_23.png" id="imgFrlAttribute04" class="magimg" 
						onclick="fnFrlAttributePending('txtFrlAttribute04','txtFrlAttribute04Desc', 4,'<message:message code='attribute4'/>')" />
					</td>
					<td nowrap style="padding-left: 50px;" id="tdID"><message:message code="description" /></td>
					<td id="tdID"><input class=" x-form-text x-form-field"
						type="text" autocomplete="off" name="frlAttribute04Desc"
						style="width: 375px;" id="txtFrlAttribute04Desc" value="<%=frlLinesVb.getFrlAttribute04Desc()%>" readonly="readonly"/>
						<img src="images/plusminus2.gif" style="width: 20px !important; height: 20px !important;" id="imgFrlAttributeAddMod" class="magimg" onclick="fnFrlAttributeAddMod(4, 4)" />
					</td>
				</tr>
				<tr>
					<td style="padding-left: 10px;" nowrap id="tdID"><message:message code="attribute5" /></td>
					<td id="tdID">
						<input class=" x-form-text x-form-field" type="text" autocomplete="off" name="frlAttribute05" 
						style="width: 100px; text-transform: uppercase;" maxlength="8" id="txtFrlAttribute05" value="<%=frlLinesVb.getFrlAttribute05()%>"
						onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" onBlur="fnEnterAlphaNumber(event, this); fnClearAttribute(5);">
						 
						<img src="images/nav_screen_23.png" id="imgFrlAttribute05" class="magimg" 
						onclick="fnFrlAttributePending('txtFrlAttribute05','txtFrlAttribute05Desc', 5,'<message:message code='attribute5'/>')" />
					</td>
					<td nowrap style="padding-left: 50px;" id="tdID"><message:message code="description" /></td>
					<td id="tdID"><input class=" x-form-text x-form-field"
						type="text" autocomplete="off" name="frlAttribute05Desc"
						style="width: 375px;" id="txtFrlAttribute05Desc" value="<%=frlLinesVb.getFrlAttribute05Desc()%>" readonly="readonly"/>
						<img src="images/plusminus2.gif" style="width: 20px !important; height: 20px !important;" id="imgFrlAttributeAddMod" class="magimg" onclick="fnFrlAttributeAddMod(5, 5)" />
					</td>
				</tr>
				<tr>
					<td style="padding-left: 10px;" nowrap id="tdID"><message:message code="attribute6" /></td>
					<td id="tdID">
						<input class=" x-form-text x-form-field" type="text" autocomplete="off" name="frlAttribute06" 
						style="width: 100px; text-transform: uppercase;" maxlength="8" id="txtFrlAttribute06" value="<%=frlLinesVb.getFrlAttribute06()%>"
						onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" onBlur="fnEnterAlphaNumber(event, this); fnClearAttribute(6);">
						 
						<img src="images/nav_screen_23.png" id="imgFrlAttribute06" class="magimg" 
						onclick="fnFrlAttributePending('txtFrlAttribute06','txtFrlAttribute06Desc', 6,'<message:message code='attribute6'/>')" />
					</td>
					<td nowrap style="padding-left: 50px;" id="tdID"><message:message code="description" /></td>
					<td id="tdID"><input class=" x-form-text x-form-field"
						type="text" autocomplete="off" name="frlAttribute06Desc"
						style="width: 375px;" id="txtFrlAttribute06Desc" value="<%=frlLinesVb.getFrlAttribute06Desc()%>" readonly="readonly"/>
						<img src="images/plusminus2.gif" style="width: 20px !important; height: 20px !important;" id="imgFrlAttributeAddMod" class="magimg" onclick="fnFrlAttributeAddMod(6, 6)" />
					</td>
				</tr>
				<tr>
					<td style="padding-left: 10px;" nowrap id="tdID"><message:message code="attribute7" /></td>
					<td id="tdID">
						<input class=" x-form-text x-form-field" type="text" autocomplete="off" name="frlAttribute07" 
						style="width: 100px; text-transform: uppercase;" maxlength="8" id="txtFrlAttribute07" value="<%=frlLinesVb.getFrlAttribute07()%>"
						onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" onBlur="fnEnterAlphaNumber(event, this); fnClearAttribute(7);">
						 
						<img src="images/nav_screen_23.png" id="imgFrlAttribute07" class="magimg" 
						onclick="fnFrlAttributePending('txtFrlAttribute07','txtFrlAttribute07Desc', 7,'<message:message code='attribute7'/>')" />
					</td>
					<td nowrap style="padding-left: 50px;" id="tdID"><message:message code="description" /></td>
					<td id="tdID"><input class=" x-form-text x-form-field"
						type="text" autocomplete="off" name="frlAttribute07Desc"
						style="width: 375px;" id="txtFrlAttribute07Desc" value="<%=frlLinesVb.getFrlAttribute07Desc()%>" readonly="readonly"/>
						<img src="images/plusminus2.gif" style="width: 20px !important; height: 20px !important;" id="imgFrlAttributeAddMod" class="magimg" onclick="fnFrlAttributeAddMod(7, 7)" />
					</td>
				</tr>
				<tr>
					<td style="padding-left: 10px;" nowrap id="tdID"><message:message code="attribute8" /></td>
					<td id="tdID">
						<input class=" x-form-text x-form-field" type="text" autocomplete="off" name="frlAttribute08" 
						style="width: 100px; text-transform: uppercase;" maxlength="8" id="txtFrlAttribute08" value="<%=frlLinesVb.getFrlAttribute08()%>"
						onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" onBlur="fnEnterAlphaNumber(event, this); fnClearAttribute(8);">
						 
						<img src="images/nav_screen_23.png" id="imgFrlAttribute08" class="magimg" 
						onclick="fnFrlAttributePending('txtFrlAttribute08','txtFrlAttribute08Desc', 8,'<message:message code='attribute8'/>')" />
					</td>
					<td nowrap style="padding-left: 50px;" id="tdID"><message:message code="description" /></td>
					<td id="tdID"><input class=" x-form-text x-form-field"
						type="text" autocomplete="off" name="frlAttribute08Desc"
						style="width: 375px;" id="txtFrlAttribute08Desc" value="<%=frlLinesVb.getFrlAttribute08Desc()%>" readonly="readonly"/>
						<img src="images/plusminus2.gif" style="width: 20px !important; height: 20px !important;" id="imgFrlAttributeAddMod" class="magimg" onclick="fnFrlAttributeAddMod(8, 8)" />
					</td>
				</tr>
				<tr>
					<td style="padding-left: 10px;" nowrap id="tdID"><message:message code="attribute9" /></td>
					<td id="tdID">
						<input class=" x-form-text x-form-field" type="text" autocomplete="off" name="frlAttribute09" 
						style="width: 100px; text-transform: uppercase;" maxlength="8" id="txtFrlAttribute09" value="<%=frlLinesVb.getFrlAttribute09()%>"
						onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" onBlur="fnEnterAlphaNumber(event, this); fnClearAttribute(9);">
						 
						<img src="images/nav_screen_23.png" id="imgFrlAttribute09" class="magimg" 
						onclick="fnFrlAttributePending('txtFrlAttribute09','txtFrlAttribute09Desc', 9,'<message:message code='attribute9'/>')" />
					</td>
					<td nowrap style="padding-left: 50px;" id="tdID"><message:message code="description" /></td>
					<td id="tdID"><input class=" x-form-text x-form-field"
						type="text" autocomplete="off" name="frlAttribute09Desc"
						style="width: 375px;" id="txtFrlAttribute09Desc" value="<%=frlLinesVb.getFrlAttribute09Desc()%>" readonly="readonly"/>
						<img src="images/plusminus2.gif" style="width: 20px !important; height: 20px !important;" id="imgFrlAttributeAddMod" class="magimg" onclick="fnFrlAttributeAddMod(9, 9)" />
					</td>
				</tr>
				<tr>
					<td style="padding-left: 10px;" nowrap id="tdID"><message:message code="attribute10" /></td>
					<td id="tdID">
						<input class=" x-form-text x-form-field" type="text" autocomplete="off" name="frlAttribute10" 
						style="width: 100px; text-transform: uppercase;" maxlength="8" id="txtFrlAttribute10" value="<%=frlLinesVb.getFrlAttribute10()%>"
						onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" onBlur="fnEnterAlphaNumber(event, this); fnClearAttribute(10);">
						 
						<img src="images/nav_screen_23.png" id="imgFrlAttribute10" class="magimg" 
						onclick="fnFrlAttributePending('txtFrlAttribute10','txtFrlAttribute10Desc', 10,'<message:message code='attribute10'/>')" />
					</td>
					<td nowrap style="padding-left: 50px;" id="tdID"><message:message code="description" /></td>
					<td id="tdID"><input class=" x-form-text x-form-field"
						type="text" autocomplete="off" name="frlAttribute10Desc"
						style="width: 375px;" id="txtFrlAttribute10Desc" value="<%=frlLinesVb.getFrlAttribute10Desc()%>" readonly="readonly"/>
						<img src="images/plusminus2.gif" style="width: 20px !important; height: 20px !important;" id="imgFrlAttributeAddMod" class="magimg" onclick="fnFrlAttributeAddMod(10, 10)" />
					</td>
				</tr>
				<tr>
					<td style="padding-left: 10px;" nowrap id="tdID"><message:message code="attribute11" /></td>
					<td id="tdID">
						<input class=" x-form-text x-form-field" type="text" autocomplete="off" name="frlAttribute11" 
						style="width: 100px; text-transform: uppercase;" maxlength="8" id="txtFrlAttribute11" value="<%=frlLinesVb.getFrlAttribute11()%>"
						onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" onBlur="fnEnterAlphaNumber(event, this); fnClearAttribute(11);">
						 
						<img src="images/nav_screen_23.png" id="imgFrlAttribute10" class="magimg" 
						onclick="fnFrlAttributePending('txtFrlAttribute11','txtFrlAttribute11Desc', 11,'<message:message code='attribute11'/>')" />
					</td>
					<td nowrap style="padding-left: 50px;" id="tdID"><message:message code="description" /></td>
					<td id="tdID"><input class=" x-form-text x-form-field"
						type="text" autocomplete="off" name="frlAttribute11Desc"
						style="width: 375px;" id="txtFrlAttribute11Desc" value="<%=frlLinesVb.getFrlAttribute11Desc()%>" readonly="readonly"/>
						<img src="images/plusminus2.gif" style="width: 20px !important; height: 20px !important;" id="imgFrlAttributeAddMod" class="magimg" onclick="fnFrlAttributeAddMod(11, 11)" />
					</td>
				</tr>
				<tr>
					<td style="padding-left: 10px;" nowrap id="tdID"><message:message code="attribute12" /></td>
					<td id="tdID">
						<input class=" x-form-text x-form-field" type="text" autocomplete="off" name="frlAttribute12" 
						style="width: 100px; text-transform: uppercase;" maxlength="8" id="txtFrlAttribute12" value="<%=frlLinesVb.getFrlAttribute12()%>"
						onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" onBlur="fnEnterAlphaNumber(event, this); fnClearAttribute(12);">
						 
						<img src="images/nav_screen_23.png" id="imgFrlAttribute10" class="magimg" 
						onclick="fnFrlAttributePending('txtFrlAttribute12','txtFrlAttribute12Desc', 12,'<message:message code='attribute12'/>')" />
					</td>
					<td nowrap style="padding-left: 50px;" id="tdID"><message:message code="description" /></td>
					<td id="tdID"><input class=" x-form-text x-form-field"
						type="text" autocomplete="off" name="frlAttribute12Desc"
						style="width: 375px;" id="txtFrlAttribute12Desc" value="<%=frlLinesVb.getFrlAttribute12Desc()%>" readonly="readonly"/>
						<img src="images/plusminus2.gif" style="width: 20px !important; height: 20px !important;" id="imgFrlAttributeAddMod" class="magimg" onclick="fnFrlAttributeAddMod(12, 12)" />
					</td>
				</tr>
				<tr>
					<td style="padding-left: 10px;" nowrap id="tdID"><message:message code="attribute13" /></td>
					<td id="tdID">
						<input class=" x-form-text x-form-field" type="text" autocomplete="off" name="frlAttribute13" 
						style="width: 100px; text-transform: uppercase;" maxlength="8" id="txtFrlAttribute13" value="<%=frlLinesVb.getFrlAttribute13()%>"
						onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" onBlur="fnEnterAlphaNumber(event, this); fnClearAttribute(13);">
						 
						<img src="images/nav_screen_23.png" id="imgFrlAttribute10" class="magimg" 
						onclick="fnFrlAttributePending('txtFrlAttribute13','txtFrlAttribute13Desc', 13,'<message:message code='attribute13'/>')" />
					</td>
					<td nowrap style="padding-left: 50px;" id="tdID"><message:message code="description" /></td>
					<td id="tdID"><input class=" x-form-text x-form-field"
						type="text" autocomplete="off" name="frlAttribute13Desc"
						style="width: 375px;" id="txtFrlAttribute13Desc" value="<%=frlLinesVb.getFrlAttribute13Desc()%>" readonly="readonly"/>
						<img src="images/plusminus2.gif" style="width: 20px !important; height: 20px !important;" id="imgFrlAttributeAddMod" class="magimg" onclick="fnFrlAttributeAddMod(13, 13)" />
					</td>
				</tr>
				<tr>
					<td style="padding-left: 10px;" nowrap id="tdID"><message:message code="attribute14" /></td>
					<td id="tdID">
						<input class=" x-form-text x-form-field" type="text" autocomplete="off" name="frlAttribute14" 
						style="width: 100px; text-transform: uppercase;" maxlength="8" id="txtFrlAttribute14" value="<%=frlLinesVb.getFrlAttribute14()%>"
						onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" onBlur="fnEnterAlphaNumber(event, this); fnClearAttribute(14);">
						 
						<img src="images/nav_screen_23.png" id="imgFrlAttribute10" class="magimg" 
						onclick="fnFrlAttributePending('txtFrlAttribute14','txtFrlAttribute14Desc', 14,'<message:message code='attribute14'/>')" />
					</td>
					<td nowrap style="padding-left: 50px;" id="tdID"><message:message code="description" /></td>
					<td id="tdID"><input class=" x-form-text x-form-field"
						type="text" autocomplete="off" name="frlAttribute14Desc"
						style="width: 375px;" id="txtFrlAttribute14Desc" value="<%=frlLinesVb.getFrlAttribute14Desc()%>" readonly="readonly"/>
						<img src="images/plusminus2.gif" style="width: 20px !important; height: 20px !important;" id="imgFrlAttributeAddMod" class="magimg" onclick="fnFrlAttributeAddMod(14, 14)" />
					</td>
				</tr>
				<tr>
					<td style="padding-left: 10px;" nowrap id="tdID"><message:message code="attribute15" /></td>
					<td id="tdID">
						<input class=" x-form-text x-form-field" type="text" autocomplete="off" name="frlAttribute15" 
						style="width: 100px; text-transform: uppercase;" maxlength="8" id="txtFrlAttribute15" value="<%=frlLinesVb.getFrlAttribute15()%>"
						onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" onBlur="fnEnterAlphaNumber(event, this); fnClearAttribute(15);">
						 
						<img src="images/nav_screen_23.png" id="imgFrlAttribute10" class="magimg" 
						onclick="fnFrlAttributePending('txtFrlAttribute15','txtFrlAttribute15Desc', 15,'<message:message code='attribute15'/>')" />
					</td>
					<td nowrap style="padding-left: 50px;" id="tdID"><message:message code="description" /></td>
					<td id="tdID"><input class=" x-form-text x-form-field"
						type="text" autocomplete="off" name="frlAttribute15Desc"
						style="width: 375px;" id="txtFrlAttribute15Desc" value="<%=frlLinesVb.getFrlAttribute15Desc()%>" readonly="readonly"/>
						<img src="images/plusminus2.gif" style="width: 20px !important; height: 20px !important;" id="imgFrlAttributeAddMod" class="magimg" onclick="fnFrlAttributeAddMod(15, 15)" />
					</td>
				</tr>
				<tr>
					<td style="padding-left: 10px;" nowrap id="tdID"><message:message code="attribute16" /></td>
					<td id="tdID">
						<input class=" x-form-text x-form-field" type="text" autocomplete="off" name="frlAttribute16" 
						style="width: 100px; text-transform: uppercase;" maxlength="8" id="txtFrlAttribute16" value="<%=frlLinesVb.getFrlAttribute16()%>"
						onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" onBlur="fnEnterAlphaNumber(event, this); fnClearAttribute(16);">
						 
						<img src="images/nav_screen_23.png" id="imgFrlAttribute10" class="magimg" 
						onclick="fnFrlAttributePending('txtFrlAttribute16','txtFrlAttribute16Desc', 16,'<message:message code='attribute16'/>')" />
					</td>
					<td nowrap style="padding-left: 50px;" id="tdID"><message:message code="description" /></td>
					<td id="tdID"><input class=" x-form-text x-form-field"
						type="text" autocomplete="off" name="frlAttribute16Desc"
						style="width: 375px;" id="txtFrlAttribute16Desc" value="<%=frlLinesVb.getFrlAttribute16Desc()%>" readonly="readonly"/>
						<img src="images/plusminus2.gif" style="width: 20px !important; height: 20px !important;" id="imgFrlAttributeAddMod" class="magimg" onclick="fnFrlAttributeAddMod(16, 16)" />
					</td>
				</tr>
				<tr>
					<td style="padding-left: 10px;" nowrap id="tdID"><message:message code="attribute17" /></td>
					<td id="tdID">
						<input class=" x-form-text x-form-field" type="text" autocomplete="off" name="frlAttribute17" 
						style="width: 100px; text-transform: uppercase;" maxlength="8" id="txtFrlAttribute17" value="<%=frlLinesVb.getFrlAttribute17()%>"
						onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" onBlur="fnEnterAlphaNumber(event, this); fnClearAttribute(17);">
						 
						<img src="images/nav_screen_23.png" id="imgFrlAttribute10" class="magimg" 
						onclick="fnFrlAttributePending('txtFrlAttribute17','txtFrlAttribute17Desc', 17,'<message:message code='attribute17'/>')" />
					</td>
					<td nowrap style="padding-left: 50px;" id="tdID"><message:message code="description" /></td>
					<td id="tdID"><input class=" x-form-text x-form-field"
						type="text" autocomplete="off" name="frlAttribute17Desc"
						style="width: 375px;" id="txtFrlAttribute17Desc" value="<%=frlLinesVb.getFrlAttribute17Desc()%>" readonly="readonly"/>
						<img src="images/plusminus2.gif" style="width: 20px !important; height: 20px !important;" id="imgFrlAttributeAddMod" class="magimg" onclick="fnFrlAttributeAddMod(17, 17)" />
					</td>
				</tr>
				<tr>
					<td style="padding-left: 10px;" nowrap id="tdID"><message:message code="attribute18" /></td>
					<td id="tdID">
						<input class=" x-form-text x-form-field" type="text" autocomplete="off" name="frlAttribute18" 
						style="width: 100px; text-transform: uppercase;" maxlength="8" id="txtFrlAttribute18" value="<%=frlLinesVb.getFrlAttribute18()%>"
						onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" onBlur="fnEnterAlphaNumber(event, this); fnClearAttribute(18);">
						 
						<img src="images/nav_screen_23.png" id="imgFrlAttribute10" class="magimg" 
						onclick="fnFrlAttributePending('txtFrlAttribute18','txtFrlAttribute18Desc', 18,'<message:message code='attribute18'/>')" />
					</td>
					<td nowrap style="padding-left: 50px;" id="tdID"><message:message code="description" /></td>
					<td id="tdID"><input class=" x-form-text x-form-field"
						type="text" autocomplete="off" name="frlAttribute18Desc"
						style="width: 375px;" id="txtFrlAttribute18Desc" value="<%=frlLinesVb.getFrlAttribute18Desc()%>" readonly="readonly"/>
						<img src="images/plusminus2.gif" style="width: 20px !important; height: 20px !important;" id="imgFrlAttributeAddMod" class="magimg" onclick="fnFrlAttributeAddMod(18, 18)" />
					</td>
				</tr>
				<tr>
					<td style="padding-left: 10px;" nowrap id="tdID"><message:message code="attribute19" /></td>
					<td id="tdID">
						<input class=" x-form-text x-form-field" type="text" autocomplete="off" name="frlAttribute19" 
						style="width: 100px; text-transform: uppercase;" maxlength="8" id="txtFrlAttribute19" value="<%=frlLinesVb.getFrlAttribute19()%>"
						onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" onBlur="fnEnterAlphaNumber(event, this); fnClearAttribute(19);">
						 
						<img src="images/nav_screen_23.png" id="imgFrlAttribute10" class="magimg" 
						onclick="fnFrlAttributePending('txtFrlAttribute19','txtFrlAttribute19Desc', 19,'<message:message code='attribute19'/>')" />
					</td>
					<td nowrap style="padding-left: 50px;" id="tdID"><message:message code="description" /></td>
					<td id="tdID"><input class=" x-form-text x-form-field"
						type="text" autocomplete="off" name="frlAttribute19Desc"
						style="width: 375px;" id="txtFrlAttribute19Desc" value="<%=frlLinesVb.getFrlAttribute19Desc()%>" readonly="readonly"/>
						<img src="images/plusminus2.gif" style="width: 20px !important; height: 20px !important;" id="imgFrlAttributeAddMod" class="magimg" onclick="fnFrlAttributeAddMod(19, 19)" />
					</td>
				</tr>
				<tr>
					<td style="padding-left: 10px;" nowrap id="tdID"><message:message code="attribute20" /></td>
					<td id="tdID">
						<input class=" x-form-text x-form-field" type="text" autocomplete="off" name="frlAttribute20" 
						style="width: 100px; text-transform: uppercase;" maxlength="8" id="txtFrlAttribute20" value="<%=frlLinesVb.getFrlAttribute20()%>"
						onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" onBlur="fnEnterAlphaNumber(event, this); fnClearAttribute(20);">
						 
						<img src="images/nav_screen_23.png" id="imgFrlAttribute10" class="magimg" 
						onclick="fnFrlAttributePending('txtFrlAttribute20','txtFrlAttribute20Desc', 20,'<message:message code='attribute20'/>')" />
					</td>
					<td nowrap style="padding-left: 50px;" id="tdID"><message:message code="description" /></td>
					<td id="tdID"><input class=" x-form-text x-form-field"
						type="text" autocomplete="off" name="frlAttribute20Desc"
						style="width: 375px;" id="txtFrlAttribute20Desc" value="<%=frlLinesVb.getFrlAttribute20Desc()%>" readonly="readonly"/>
						<img src="images/plusminus2.gif" style="width: 20px !important; height: 20px !important;" id="imgFrlAttributeAddMod" class="magimg" onclick="fnFrlAttributeAddMod(20, 20)" />
					</td>
				</tr>
				<tr>
					<td style="padding-left: 10px;" nowrap id="tdID"><message:message code="attribute21" /></td>
					<td id="tdID">
						<input class=" x-form-text x-form-field" type="text" autocomplete="off" name="frlAttribute21" 
						style="width: 100px; text-transform: uppercase;" maxlength="8" id="txtFrlAttribute21" value="<%=frlLinesVb.getFrlAttribute21()%>"
						onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" onBlur="fnEnterAlphaNumber(event, this); fnClearAttribute(21);">
						 
						<img src="images/nav_screen_23.png" id="imgFrlAttribute10" class="magimg" 
						onclick="fnFrlAttributePending('txtFrlAttribute21','txtFrlAttribute21Desc', 21,'<message:message code='attribute21'/>')" />
					</td>
					<td nowrap style="padding-left: 50px;" id="tdID"><message:message code="description" /></td>
					<td id="tdID"><input class=" x-form-text x-form-field"
						type="text" autocomplete="off" name="frlAttribute21Desc"
						style="width: 375px;" id="txtFrlAttribute21Desc" value="<%=frlLinesVb.getFrlAttribute21Desc()%>" readonly="readonly"/>
						<img src="images/plusminus2.gif" style="width: 20px !important; height: 20px !important;" id="imgFrlAttributeAddMod" class="magimg" onclick="fnFrlAttributeAddMod(21, 21)" />
					</td>
				</tr>
				<tr>
					<td style="padding-left: 10px;" nowrap id="tdID"><message:message code="attribute22" /></td>
					<td id="tdID">
						<input class=" x-form-text x-form-field" type="text" autocomplete="off" name="frlAttribute22" 
						style="width: 100px; text-transform: uppercase;" maxlength="8" id="txtFrlAttribute22" value="<%=frlLinesVb.getFrlAttribute22()%>"
						onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" onBlur="fnEnterAlphaNumber(event, this); fnClearAttribute(22);">
						 
						<img src="images/nav_screen_23.png" id="imgFrlAttribute10" class="magimg" 
						onclick="fnFrlAttributePending('txtFrlAttribute22','txtFrlAttribute22Desc', 22,'<message:message code='attribute22'/>')" />
					</td>
					<td nowrap style="padding-left: 50px;" id="tdID"><message:message code="description" /></td>
					<td id="tdID"><input class=" x-form-text x-form-field"
						type="text" autocomplete="off" name="frlAttribute22Desc"
						style="width: 375px;" id="txtFrlAttribute22Desc" value="<%=frlLinesVb.getFrlAttribute22Desc()%>" readonly="readonly"/>
						<img src="images/plusminus2.gif" style="width: 20px !important; height: 20px !important;" id="imgFrlAttributeAddMod" class="magimg" onclick="fnFrlAttributeAddMod(22, 22)" />
					</td>
				</tr>
				<tr>
					<td style="padding-left: 10px;" nowrap id="tdID"><message:message code="attribute23" /></td>
					<td id="tdID">
						<input class=" x-form-text x-form-field" type="text" autocomplete="off" name="frlAttribute23" 
						style="width: 100px; text-transform: uppercase;" maxlength="8" id="txtFrlAttribute23" value="<%=frlLinesVb.getFrlAttribute23()%>"
						onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" onBlur="fnEnterAlphaNumber(event, this); fnClearAttribute(23);">
						 
						<img src="images/nav_screen_23.png" id="imgFrlAttribute10" class="magimg" 
						onclick="fnFrlAttributePending('txtFrlAttribute23','txtFrlAttribute23Desc', 23,'<message:message code='attribute23'/>')" />
					</td>
					<td nowrap style="padding-left: 50px;" id="tdID"><message:message code="description" /></td>
					<td id="tdID"><input class=" x-form-text x-form-field"
						type="text" autocomplete="off" name="frlAttribute23Desc"
						style="width: 375px;" id="txtFrlAttribute23Desc" value="<%=frlLinesVb.getFrlAttribute23Desc()%>" readonly="readonly"/>
						<img src="images/plusminus2.gif" style="width: 20px !important; height: 20px !important;" id="imgFrlAttributeAddMod" class="magimg" onclick="fnFrlAttributeAddMod(23, 23)" />
					</td>
				</tr>
				<tr>
					<td style="padding-left: 10px;" nowrap id="tdID"><message:message code="attribute24" /></td>
					<td id="tdID">
						<input class=" x-form-text x-form-field" type="text" autocomplete="off" name="frlAttribute24" 
						style="width: 100px; text-transform: uppercase;" maxlength="8" id="txtFrlAttribute24" value="<%=frlLinesVb.getFrlAttribute24()%>"
						onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" onBlur="fnEnterAlphaNumber(event, this); fnClearAttribute(24);">
						 
						<img src="images/nav_screen_23.png" id="imgFrlAttribute10" class="magimg" 
						onclick="fnFrlAttributePending('txtFrlAttribute24','txtFrlAttribute24Desc', 24,'<message:message code='attribute24'/>')" />
					</td>
					<td nowrap style="padding-left: 50px;" id="tdID"><message:message code="description" /></td>
					<td id="tdID"><input class=" x-form-text x-form-field"
						type="text" autocomplete="off" name="frlAttribute24Desc"
						style="width: 375px;" id="txtFrlAttribute24Desc" value="<%=frlLinesVb.getFrlAttribute24Desc()%>" readonly="readonly"/>
						<img src="images/plusminus2.gif" style="width: 20px !important; height: 20px !important;" id="imgFrlAttributeAddMod" class="magimg" onclick="fnFrlAttributeAddMod(24, 24)" />
					</td>
				</tr>
				<tr>
					<td style="padding-left: 10px;" nowrap id="tdID"><message:message code="attribute25" /></td>
					<td id="tdID">
						<input class=" x-form-text x-form-field" type="text" autocomplete="off" name="frlAttribute25" 
						style="width: 100px; text-transform: uppercase;" maxlength="8" id="txtFrlAttribute25" value="<%=frlLinesVb.getFrlAttribute25()%>"
						onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" onBlur="fnEnterAlphaNumber(event, this); fnClearAttribute(25);">
						 
						<img src="images/nav_screen_23.png" id="imgFrlAttribute10" class="magimg" 
						onclick="fnFrlAttributePending('txtFrlAttribute25','txtFrlAttribute25Desc', 25,'<message:message code='attribute25'/>')" />
					</td>
					<td nowrap style="padding-left: 50px;" id="tdID"><message:message code="description" /></td>
					<td id="tdID"><input class=" x-form-text x-form-field"
						type="text" autocomplete="off" name="frlAttribute25Desc"
						style="width: 375px;" id="txtFrlAttribute25Desc" value="<%=frlLinesVb.getFrlAttribute25Desc()%>" readonly="readonly"/>
						<img src="images/plusminus2.gif" style="width: 20px !important; height: 20px !important;" id="imgFrlAttributeAddMod" class="magimg" onclick="fnFrlAttributeAddMod(25, 25)" />
					</td>
				</tr>
				<tr>
					<td style="padding-left: 10px;" nowrap id="tdID"><message:message code="attribute26" /></td>
					<td id="tdID">
						<input class=" x-form-text x-form-field" type="text" autocomplete="off" name="frlAttribute26" 
						style="width: 100px; text-transform: uppercase;" maxlength="8" id="txtFrlAttribute26" value="<%=frlLinesVb.getFrlAttribute26()%>"
						onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" onBlur="fnEnterAlphaNumber(event, this); fnClearAttribute(26);">
						 
						<img src="images/nav_screen_23.png" id="imgFrlAttribute10" class="magimg" 
						onclick="fnFrlAttributePending('txtFrlAttribute26','txtFrlAttribute26Desc', 26,'<message:message code='attribute26'/>')" />
					</td>
					<td nowrap style="padding-left: 50px;" id="tdID"><message:message code="description" /></td>
					<td id="tdID"><input class=" x-form-text x-form-field"
						type="text" autocomplete="off" name="frlAttribute26Desc"
						style="width: 375px;" id="txtFrlAttribute26Desc" value="<%=frlLinesVb.getFrlAttribute26Desc()%>" readonly="readonly"/>
						<img src="images/plusminus2.gif" style="width: 20px !important; height: 20px !important;" id="imgFrlAttributeAddMod" class="magimg" onclick="fnFrlAttributeAddMod(26, 26)" />
					</td>
				</tr>
				<tr>
					<td style="padding-left: 10px;" nowrap id="tdID"><message:message code="attribute27" /></td>
					<td id="tdID">
						<input class=" x-form-text x-form-field" type="text" autocomplete="off" name="frlAttribute27" 
						style="width: 100px; text-transform: uppercase;" maxlength="8" id="txtFrlAttribute27" value="<%=frlLinesVb.getFrlAttribute27()%>"
						onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" onBlur="fnEnterAlphaNumber(event, this); fnClearAttribute(27);">
						 
						<img src="images/nav_screen_23.png" id="imgFrlAttribute10" class="magimg" 
						onclick="fnFrlAttributePending('txtFrlAttribute27','txtFrlAttribute27Desc', 27,'<message:message code='attribute27'/>')" />
					</td>
					<td nowrap style="padding-left: 50px;" id="tdID"><message:message code="description" /></td>
					<td id="tdID"><input class=" x-form-text x-form-field"
						type="text" autocomplete="off" name="frlAttribute27Desc"
						style="width: 375px;" id="txtFrlAttribute27Desc" value="<%=frlLinesVb.getFrlAttribute27Desc()%>" readonly="readonly"/>
						<img src="images/plusminus2.gif" style="width: 20px !important; height: 20px !important;" id="imgFrlAttributeAddMod" class="magimg" onclick="fnFrlAttributeAddMod(27, 27)" />
					</td>
				</tr>
				<tr>
					<td style="padding-left: 10px;" nowrap id="tdID"><message:message code="attribute28" /></td>
					<td id="tdID">
						<input class=" x-form-text x-form-field" type="text" autocomplete="off" name="frlAttribute28" 
						style="width: 100px; text-transform: uppercase;" maxlength="8" id="txtFrlAttribute28" value="<%=frlLinesVb.getFrlAttribute28()%>"
						onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" onBlur="fnEnterAlphaNumber(event, this); fnClearAttribute(28);">
						 
						<img src="images/nav_screen_23.png" id="imgFrlAttribute10" class="magimg" 
						onclick="fnFrlAttributePending('txtFrlAttribute28','txtFrlAttribute28Desc', 28,'<message:message code='attribute28'/>')" />
					</td>
					<td nowrap style="padding-left: 50px;" id="tdID"><message:message code="description" /></td>
					<td id="tdID"><input class=" x-form-text x-form-field"
						type="text" autocomplete="off" name="frlAttribute28Desc"
						style="width: 375px;" id="txtFrlAttribute28Desc" value="<%=frlLinesVb.getFrlAttribute28Desc()%>" readonly="readonly"/>
						<img src="images/plusminus2.gif" style="width: 20px !important; height: 20px !important;" id="imgFrlAttributeAddMod" class="magimg" onclick="fnFrlAttributeAddMod(28, 28)" />
					</td>
				</tr>
				<tr>
					<td style="padding-left: 10px;" nowrap id="tdID"><message:message code="attribute29" /></td>
					<td id="tdID">
						<input class=" x-form-text x-form-field" type="text" autocomplete="off" name="frlAttribute29" 
						style="width: 100px; text-transform: uppercase;" maxlength="8" id="txtFrlAttribute29" value="<%=frlLinesVb.getFrlAttribute29()%>"
						onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" onBlur="fnEnterAlphaNumber(event, this); fnClearAttribute(29);">
						 
						<img src="images/nav_screen_23.png" id="imgFrlAttribute10" class="magimg" 
						onclick="fnFrlAttributePending('txtFrlAttribute29','txtFrlAttribute29Desc', 29,'<message:message code='attribute29'/>')" />
					</td>
					<td nowrap style="padding-left: 50px;" id="tdID"><message:message code="description" /></td>
					<td id="tdID"><input class=" x-form-text x-form-field"
						type="text" autocomplete="off" name="frlAttribute29Desc"
						style="width: 375px;" id="txtFrlAttribute29Desc" value="<%=frlLinesVb.getFrlAttribute29Desc()%>" readonly="readonly"/>
						<img src="images/plusminus2.gif" style="width: 20px !important; height: 20px !important;" id="imgFrlAttributeAddMod" class="magimg" onclick="fnFrlAttributeAddMod(29, 29)" />
					</td>
				</tr>
				<tr>
					<td style="padding-left: 10px;" nowrap id="tdID"><message:message code="attribute30" /></td>
					<td id="tdID">
						<input class=" x-form-text x-form-field" type="text" autocomplete="off" name="frlAttribute30" 
						style="width: 100px; text-transform: uppercase;" maxlength="8" id="txtFrlAttribute30" value="<%=frlLinesVb.getFrlAttribute30()%>"
						onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" onBlur="fnEnterAlphaNumber(event, this); fnClearAttribute(30);">
						 
						<img src="images/nav_screen_23.png" id="imgFrlAttribute10" class="magimg" 
						onclick="fnFrlAttributePending('txtFrlAttribute30','txtFrlAttribute30Desc', 30,'<message:message code='attribute30'/>')" />
					</td>
					<td nowrap style="padding-left: 50px;" id="tdID"><message:message code="description" /></td>
					<td id="tdID"><input class=" x-form-text x-form-field"
						type="text" autocomplete="off" name="frlAttribute30Desc"
						style="width: 375px;" id="txtFrlAttribute30Desc" value="<%=frlLinesVb.getFrlAttribute30Desc()%>" readonly="readonly"/>
						<img src="images/plusminus2.gif" style="width: 20px !important; height: 20px !important;" id="imgFrlAttributeAddMod" class="magimg" onclick="fnFrlAttributeAddMod(30, 30)" />
					</td>
				</tr>
			</table>
		</div>
		<div id="divBalanceTypes" class="x-hide-display" style="overflow:auto;">
			<table class="display" id="gridtableID">
	            <thead>
	                <tr>
					<th style="width: 3%" class="ui-state-default" nowrap><input class=checkbox type="checkbox" name="chkAll" id="chkAll" onClick="javascript:fnCheckAll('chkAll')"/></th>
					<th style="width: 20%" class="ui-state-default" nowrap><message:message code="balanceType"/>&nbsp;<font color="#FF0000">*</font></th>
			        <th style="width: 10%" class="ui-state-default" nowrap><message:message code="ytdCalc" /></th>
			        <th style="width: 10%" class="ui-state-default" nowrap><message:message code="signChange" /></th>
			        <th style="width: 10%" class="ui-state-default" nowrap><message:message code="indicator" /></th>
			        <th style="width: 10%" class="ui-state-default" nowrap><message:message code="conversion" /></th>
			        <th style="width: 10%" class="ui-state-default" nowrap><message:message code="status" /></th>  
			        <th style="width: 12%" class="ui-state-default" nowrap><message:message code="recordIndicator" /></th>
			        <th style="width: 8%" class="ui-state-default" nowrap><message:message code="maker" /></th>
			        <th style="width: 8%" class="ui-state-default" nowrap><message:message code="verifier" /></th>
			        <th style="width: 10%" class="ui-state-default" nowrap><message:message code="review" /></th>
	                </tr>
	            </thead>
				<tbody></tbody>
			</table>
			<div width="100%" id="divMakerVerifier">
				<div id="addRowGrid">
					<a href="#" title="<message:message code="addRow"/>" onclick="javascript:fnExtraRecAdder(this);" class="msgButton" style="text-decoration:none;margin:0px !important;border-radius:0px !important;"><message:message code="addRow"/></a>
				</div>
		</div>	
		</div>
		<script>
		<%if (actionType.equalsIgnoreCase("Clear") == false && balancesAC.size() > 0 ){%>
			document.frmFrlLines.htxtBalanceTypes.value = <%=balancesAC.size()%>
			<%int intidx = 0;
			for(FrlBalanceTypesVb frlBalanceTypesTempVb : balancesAC){
				if(intidx >0){ %> 
					<%-- changeAddImage('<%=intidx-1%>');  --%>
				<%}%>
				<%if(frlBalanceTypesTempVb.getRecordIndicator() == 1){
					if("S".equalsIgnoreCase(strSeverity) && !"QueryResults".equalsIgnoreCase(actionType)){%>
						addControls(<%=intidx%>,false,false);
					<%}else{%>
						addControls(<%=intidx%>,true,true);
					<%}%>
				<%}else{%>
					addControls(<%=intidx%>,false,true);
				<%}
				  if(frlBalanceTypesTempVb.isChecked()){ %>
		        	document.getElementById("chk" + <%=intidx%>).checked = true;
		         <%}%>
					document.getElementById("lstFrlBalType"+<%=intidx%>).value = "<%=frlBalanceTypesTempVb.getBalType() %>";			
					document.getElementById("lstYtdCalc"+<%=intidx%>).value = "<%=frlBalanceTypesTempVb.getYtdCalc()%>";
					document.getElementById("lstSignChange"+<%=intidx%>).value = "<%=frlBalanceTypesTempVb.getSignChange()%>";
					document.getElementById("lstIndicator"+<%=intidx%>).value = "<%=frlBalanceTypesTempVb.getBetterWorseInd()%>";
					document.getElementById("lstConversion"+<%=intidx%>).value = "<%=frlBalanceTypesTempVb.getConversion()%>";
					document.getElementById("lstFrlBalanceStatus"+<%=intidx%>).value = "<%=frlBalanceTypesTempVb.getFrlBalStatus()%>";
					document.getElementById("htxtdatabasestatus"+<%=intidx%>).value = "<%=frlBalanceTypesTempVb.getFrlBalStatus()%>";
					document.getElementById("htxtnewflag" + <%=intidx%>).value="<%=frlBalanceTypesTempVb.isNewRecord()%>";
		            document.getElementById("lstRecordIndicator" + <%=intidx%>).value = "<%=frlBalanceTypesTempVb.getRecordIndicator()%>";
		     		document.getElementById("htxtdatabaserecodindicator" + <%=intidx%>).value="<%=frlBalanceTypesTempVb.getRecordIndicator()%>";
		     		document.getElementById("htxtDateLastModified"+<%=intidx%>).value = "<%=frlBalanceTypesTempVb.getDateLastModified()%>";
		     		document.getElementById("txtMaker" + <%=intidx%>).innerHTML = "<%=frlBalanceTypesTempVb.getMaker()!=0?""+frlBalanceTypesTempVb.getMaker():""%>";
		     		document.getElementById("txtVerifier" + <%=intidx%>).innerHTML = "<%=frlBalanceTypesTempVb.getVerifier()!=0?""+frlBalanceTypesTempVb.getVerifier():""%>";
		     		document.getElementById("htxtDateCreated"+<%=intidx%>).value = "<%=frlBalanceTypesTempVb.getDateCreation()%>";
					document.getElementById("htxtMaker" + <%=intidx%>).value =  "<%=frlBalanceTypesTempVb.getMaker()!=0?""+frlBalanceTypesTempVb.getMaker():""%>";
					document.getElementById("htxtVerifier" + <%=intidx%>).value = "<%=frlBalanceTypesTempVb.getVerifier()!=0?""+frlBalanceTypesTempVb.getVerifier():""%>";		
			<%intidx++;
			}
			if(intRecCount < 20){
				for(intRecCount=intRecCount+1;intRecCount<21;intRecCount++){
				%>
				$('#gridtableID > tbody').append('<tr id="<%=intRecCount-1%>" <%if(intRecCount%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>><td align="center">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td></tr>');
				<%}}
			}else {%>
				createControls(20, addProfile);
			<%}%>
		</script>	
		
	<div id="divCalculations" class="x-hide-display" style="overflow: auto;">
<!-- 	   <table id="tableMain" width="130%" border="0" cellspacing="1" cellpadding="1" class="txt">
 -->
 		<div id="tableMain">
 		<script type="text/javascript">
		<%if (actionType.equalsIgnoreCase("Clear") == false && (frlCalculationsAC !=null &&  frlCalculationsAC.size() > 0) ){
			int count=0;
			for(ArrayList<FrlCalculationsVb> list :frlCalculationsAC){
				if(list != null && list.size()>0){
					int intidx=0;%>
					createTable('<%=count%>',false);
					document.getElementById("htxtcountCalculations<%=count%>").value='<%=list.size()%>';
					<% for(FrlCalculationsVb calcSubVb : list){
					   	if(intidx > 0){%>
							<%-- changeAddImage2('<%=intidx-1%>',<%=count%>);  --%>
						<%} if(calcSubVb.getRecordIndicator() == 1){%>
							addControls2(<%=intidx%>,true,true,'<%=count%>');
						<%}else{%>
							addControls2(<%=intidx%>,false,true,'<%=count%>');
						<%} if(calcSubVb.isChecked()){%>
							document.getElementById("chkCalc<%=count%><%=intidx%>").checked = true;
						<%}%>
						document.getElementById("lstCalBalanceType<%=count%><%=intidx%>").value = "<%=calcSubVb.getBalType()%>";
						document.getElementById("htxtdatabasebaltype<%=count%>").value="<%=calcSubVb.getBalType()%>";
						document.getElementById("lstCalcBalanceType<%=count%>").innerHTML= "<%=calcSubVb.getBalTypeDesc()%>";
						document.getElementById("txtSequence<%=count%><%=intidx%>").value = "<%=calcSubVb.getFrlSequence()%>";
						document.getElementById("lstOperand<%=count%><%=intidx%>").value = "<%=calcSubVb.getOperand()%>";
						document.getElementById("txtMRLFrom<%=count%><%=intidx%>").value = "<%=calcSubVb.getSourceFrlLineStart()%>";
						document.getElementById("txtMRLTo<%=count%><%=intidx%>").value = "<%=calcSubVb.getSourceFrlLineEnd()%>";
						document.getElementById("lstCalcSrcBalanceType<%=count%><%=intidx%>").value = "<%=calcSubVb.getSourceBalType()%>";
						document.getElementById("txtConstant<%=count%><%=intidx%>").value = "<%=calcSubVb.getFrlConstant()%>";
						document.getElementById("lstPeriodYear<%=count%><%=intidx%>").value = "<%=calcSubVb.getPeriodYear()%>";
						document.getElementById("lstPeriodMonth<%=count%><%=intidx%>").value="<%=calcSubVb.getPeriodMonth()%>";
						document.getElementById("htxtCalcnewflag<%=count%><%=intidx%>").value="<%=calcSubVb.isNewRecord()%>";
						document.getElementById("lstFrlCalcStatus<%=count%><%=intidx%>").value = "<%=calcSubVb.getFrlCalcStatus()%>";
						document.getElementById("htxtdatabaserecordindicator_<%=count%><%=intidx%>").value="<%=calcSubVb.getRecordIndicator()%>";
						document.getElementById("htxtdatabasestatus_<%=count%><%=intidx%>").value="<%=calcSubVb.getFrlCalcStatus()%>";
						document.getElementById("lstMrlCalcRecordIndicator<%=count%><%=intidx%>").value = "<%=calcSubVb.getRecordIndicator()%>";
						document.getElementById("htxtstatus_<%=count%><%=intidx%>").value = "<%=calcSubVb.getRecordIndicator()%>";
						document.getElementById("txtmkr_<%=count%><%=intidx%>").value = "<%=calcSubVb.getMaker() == 0 ? "" :calcSubVb.getMaker()%>";
						document.getElementById("txtverifr_<%=count%><%=intidx%>").value = "<%=calcSubVb.getVerifier() == 0 ? "" : calcSubVb.getVerifier()%>";
						document.getElementById("htxtDateCreated_<%=count%><%=intidx%>").value = "<%=calcSubVb.getDateCreation()%>";
						document.getElementById("htxtDateLastModified_<%=count%><%=intidx%>").value = "<%=calcSubVb.getDateLastModified()%>";
												 
			<%		intidx++;}
				}
			count++;
			}
		}%>
		</script>
	</div>
</div>
</div>
<%if (actionType.equals("Clear") != true && (strSeverity == "S" || strSeverity == "")) {%>	
   <div width="100%" id="divMakerVerifier1">
		<div id="divMakerVerifierInner">
				<table border="0"  cellpadding="0" cellspacing="0"  id="makerTable1" width="98%">
					<tr style="background-color: #C9D8EB;">
						<td nowrap width="43.3%" style="padding-left:10px;padding-top:3px;padding-bottom:3px;">
							<b><message:message code="maker"/>&nbsp;&nbsp;&nbsp;:&nbsp;&nbsp;</b>
							<% if (frlLinesVb.getMaker() != 0){%> <%=frlLinesVb.getMaker()%> 
							<input type="hidden" name="htxtmainverifier" value="<%=frlLinesVb.getMaker()%>"/><%}%>					
						</td>
						<td nowrap width="33.3%" style="padding-top:3px;padding-bottom:3px;">
							<b><message:message code="name"/>&nbsp;:&nbsp;&nbsp;</b>
							<% if (frlLinesVb.getMaker() != 0){%> <%=frlLinesVb.getMakerName()%> <%}%>
							<input type="hidden" name="makerName" value="<%=frlLinesVb.getMakerName()%>"/>
						</td>
						<td nowrap style="float: right;padding-top:3px;padding-bottom:3px; padding-right: 10px;">
							<div style="width:190px;text-align: left;">
								<b><message:message code="dateCreated"/>&nbsp;&nbsp;:&nbsp;&nbsp;</b>
								<%=frlLinesVb.getDateCreation()%>
								<input type="hidden" name="dateCreation" value="<%=frlLinesVb.getDateCreation()%>"/>
							</div>
						</td>
					</tr>
			</table>
			<table border="0"  cellpadding="0" cellspacing="0"  id="makerTable1" width="98%">
					<tr style="background-color: #C9D8EB;">
					<td nowrap width="43.3%" style="padding-left:10px;padding-top:3px;padding-bottom:3px;">
						<b><message:message code="verifier" />&nbsp;:&nbsp;&nbsp;</b>
						<%if (frlLinesVb.getVerifier() != 0){%> <%=frlLinesVb.getVerifier()%> 
						<input type="hidden" name="htxtmainverifier" value="<%=frlLinesVb.getVerifier()%>"/><%}%>					
					</td>
					<td nowrap width="33.3%" style="padding-top:3px;padding-bottom:3px;">
						<b><message:message code="name" />&nbsp;:&nbsp;&nbsp;</b>
						<% if (frlLinesVb.getVerifier() != 0){%> <%=frlLinesVb.getVerifierName()%> <%}%>
						<input type="hidden" name="verifierName" value="<%=frlLinesVb.getVerifierName()%>"/>
					</td>
					<td nowrap style="float: right;padding-top:3px;padding-bottom:3px; padding-right: 10px;">
						<div style="width:190px;text-align: left;">
							<b><message:message code="dateModified" />&nbsp;:&nbsp;&nbsp;</b>
							<%=frlLinesVb.getDateLastModified()%>
							<input type="hidden" name="dateLastModified" value="<%=frlLinesVb.getDateLastModified()%>"/>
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
			actionType = '<%=frlLinesVb.getPreviousActionType()%>';		
 			showAlert("<message:message code='error' javaScriptEscape='true' />", "<%=strResult%>", 'error', '');
		</script>	
<%}else if("S".equalsIgnoreCase(strSeverity)){%>
		<script>
			showAlert("<message:message code='success' javaScriptEscape='true' />", "<%=strResult%>", '', '');
			enableFormItems(true);
			document.getElementById("divMakerVerifier").style.display='none';
		</script>
<%}}
if(!"Clear".equalsIgnoreCase(actionType) && !"Add".equalsIgnoreCase(actionType)){%>
<script type="text/javaScript">
	disableKeyFields(true);
</script>
<%}%>
<script type="text/javascript">
document.getElementById('idPreviousActionType').value = actionType;
</script>
</form>
	<div id="lightcontentreview" class="white_overlaycontentreview">
		<div class="wowwindow-controlbar">
			<div onclick="lightclosereview();" title="<message:message code="clickToClose"/>" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
			<span class="wowwindow-title"><message:message code='review' /></span>
		</div>
		<div class="slidingDivreview" style="display: block;background-color:#000;height:500px;width:560px;">
		</div>
	</div>
	<div id="fadecontentreview" class="black_overlaycontentreview"></div>
<div id="lightcontent" class="white_overlaycontent">
	<div class="wowwindow-controlbar">
		<div onclick="lightclose();" title="<message:message code="clickToClose"/>" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
		<div id="show_hide" title="<message:message code="clickToMinimize"/>" style="margin-top:5px;cursor:pointer;" class="x-tool x-tool-toggle "></div>
		<span class="wowwindow-title"><message:message code="frlLines" />&nbsp;&nbsp; <message:message code="query" /></span>
	</div>
	<div class="slidingDiv" style="display: block;background-color:#000;height:500px;width:560px;">
	</div>
</div>
<div id="fadecontent" class="black_overlaycontent"></div>
<div id="lightcontentSelection" class="white_overlaycontentreviewselection" style="left: 6%;border:3px solid #34549A !important;">
	<div class="wowwindow-controlbar">
		<div onclick="lightclosereview();" title="<message:message code="clickToClose"/>" 
			style="cursor: pointer; background-position: 0px 0px !important; margin-top: 5px;"
			class="x-tool x-tool-toggle x-tool-collapse-west"></div>
		<span class="wowwindow-title"><message:message code="frlAttributes" /></span>
	</div>
	<div class="slidingDivSelection"
		style="display: block; background-color: #000; height: 500px; width: 560px; border-bottom-width: 3px !important;">
	</div>
</div>
<div id="fadecontentSelection" class="black_overlaycontentselection"></div>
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
.ext-el-mask{
	background-color:transparent;
}
.x-item-disabled *{
	color :black !important;
}
.dataTables_scrollBody{
 	background: rgba(0, 0, 0, 0) repeating-linear-gradient(#ffffff, #ffffff 22px, #e3f1f8 22px, #e3f1f8 44px) repeat scroll 0 0;
}
#tableMain > div > .dataTables_scroll > .dataTables_scrollBody{
	background: rgba(0, 0, 0, 0) repeating-linear-gradient(#e3f1f8, #e3f1f8 25px, #ffffff 25px, #ffffff 50px) repeat scroll 0 0;
}
.display{
	border:none !important;
}
.msgButton{
  background: linear-gradient(#32b3e5, #23a0cc) repeat scroll 0 0 transparent;
  filter: progid:DXImageTransform.Microsoft.Gradient(startColorstr='#32b3e5', endColorstr='#23a0cc');
  border: 1px solid #afafaf;
  border-radius: 5px;
  color: #ffffff !important;
  cursor: pointer;
  font-family: Arial;
  font-size: 12px;
  font-weight: bold;
  margin: 2px;
  padding: 3px 5px;
  background-color: #32b3e5;
}
ul.x-tab-strip-top{
	background-image:none !important;
	background-color:#FFFFFF !important;
	border-bottom:0px solid #8db2e3;
}
.x-tab-panel-header{
 	border:none !important;
}
#tab3{
	width:100% !important;
}
#tab3 > .x-panel-bwrap > .x-panel-body {
	width:100% !important;
	overflow: auto;
}
#tab3 > .x-panel-bwrap{
	border:1px solid #8db2e3;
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
