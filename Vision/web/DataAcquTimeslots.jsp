<%@page import="com.vision.util.ValidationUtil"%>
<%@include file="taglib_includes.jsp"%> 
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@page import="com.vision.vb.DataAcquTimeslotsVb"%>
<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<script type="text/javascript" src="js/StringUtils.js"></script>
<script type="text/javascript" src="js/wickedpicker.js"></script>
<link rel="stylesheet" href="css/wickedpicker.css">
<%@include file="StringUtils.jsp"%>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<% 
	/* JSP Variables Initialisation */
	String actionType = "Clear";
	String strMakerName = "";
	String strResult = "";
	String strSeverity = "S"; 
	int Ctr = 0;
	String strVerifierName = "";
	DataAcquTimeslotsVb vObjMain = null;
	NumSubTabVb vObjNumTab = null;
	AlphaSubTabVb vObjAlphaTab = null;
	ArrayList arrListErrorStatus = null;
	ArrayList arrListRecordIndicator = null;
	ArrayList businessCategoryArrayC = null;
	ArrayList frequencyprocessArrayC = null;
	ExceptionCode exceptionCode = null;
	ArrayList acquisitionProcessTypeAC = null;
	HttpSession httpses = request.getSession();
	int queryPopupLength = -1;
	if (session.getAttribute("QueryPopupResult") != null) {
		String listResult = (String) session.getAttribute("QueryPopupResult");
		queryPopupLength = Integer.parseInt(listResult);
	}
	if (httpses.getAttribute("pageLoadValues") != null) {
		List list = (ArrayList) httpses.getAttribute("pageLoadValues");
		if (list != null && list.size() > 0) {
			arrListErrorStatus = (ArrayList) list.get(0);
			arrListRecordIndicator = (ArrayList) list.get(1);
			businessCategoryArrayC = (ArrayList) list.get(2);
			frequencyprocessArrayC=(ArrayList) list.get(3);
			acquisitionProcessTypeAC=(ArrayList)list.get(4);
		}
	}
	if ("Clear".equalsIgnoreCase(actionType)) {
		vObjMain = new DataAcquTimeslotsVb();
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
				strResult = strResult.substring(0,
						strResult.indexOf("]; ORA-"));
		}
		vObjMain = (DataAcquTimeslotsVb) exceptionCode.getOtherInfo();
		actionType = exceptionCode.getActionType();
	}
	if (request.getAttribute("QueryResults") != null) {
		List queryList = (ArrayList) request.getAttribute("QueryResults");
		actionType = (String) queryList.get(0);
		exceptionCode = (ExceptionCode) queryList.get(1);
		vObjMain = (DataAcquTimeslotsVb) exceptionCode.getOtherInfo();
		if(exceptionCode.getErrorCode()==16){
			strSeverity = "F";
			strResult = exceptionCode.getErrorMsg();
		}
	}
	ArrayList<AlphaSubTabVb> cbdArrayList = new ArrayList<AlphaSubTabVb>();
	AlphaSubTabVb alphaSubTabVb = null;
	for(int cbdIndex = 0; cbdIndex<=30; cbdIndex++){
		alphaSubTabVb = new AlphaSubTabVb();
		if(cbdIndex == 0){
			alphaSubTabVb.setAlphaSubTab("CBD");
			alphaSubTabVb.setDescription("CBD");
		}else{
			alphaSubTabVb.setAlphaSubTab("CBD + "+cbdIndex);
			alphaSubTabVb.setDescription("CBD + "+cbdIndex);
		}
		cbdArrayList.add(alphaSubTabVb);
	}
		/* if(ValidationUtil.isValid(vObjMain.getAdfStartDay())){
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
		if(ValidationUtil.isValid(vObjMain.getUploadStartDay())){
			if("CBD".equalsIgnoreCase(vObjMain.getUploadStartDay().trim())){
				vObjMain.setUploadStartDay("1");
			}
			if(vObjMain.getUploadStartDay()!="" && vObjMain.getUploadStartDay().trim().length() > 3){
				String[] uploadTempStartDay=vObjMain.getUploadStartDay().split("\\+");
				int c=Integer.parseInt(uploadTempStartDay[1].trim())+1;
				vObjMain.setUploadStartDay(String.valueOf(c));
			}
		}
		if(ValidationUtil.isValid(vObjMain.getUploadEndDay())){
			if("CBD".equalsIgnoreCase(vObjMain.getUploadEndDay().trim())){
				vObjMain.setUploadEndDay("1");
			}
			if(vObjMain.getUploadEndDay()!="" && vObjMain.getUploadEndDay().trim().length() > 3){
				String[] uploadTempStartDay=vObjMain.getUploadEndDay().split("\\+");
				int c=Integer.parseInt(uploadTempStartDay[1].trim())+1;
				vObjMain.setUploadEndDay(String.valueOf(c));
			}
		} */
		
	String popup = "";
%>
<script type="text/javascript" src="js/jquery.dataTables.js"></script>
<script>

var dbStatus = '<%=vObjMain.getDbStatus()%>';
screenVerificationReqd = '<%=vObjMain.isVerificationRequired()%>';
actionType = '<%=actionType%>';
actionSeverity = 'S';
recordMaker = '<%=vObjMain.getMaker()%>';
recordIndicator = '<%=vObjMain.getRecordIndicator()%>';
actionSeverity = '<%=strSeverity%>';

function disableKeyFields(disableValue){
	document.frmDataAcquTimeslots.lstBusinessCategory.disabled = disableValue;
	document.frmDataAcquTimeslots.lstfrequencyprocess.disabled = disableValue;
	document.frmDataAcquTimeslots.lstRecordIndicator.disabled = disableValue;
	document.frmDataAcquTimeslots.lstAcquisitionProcessType.disabled = disableValue;
	$('#lstRecordIndicator').trigger("liszt:updated");
	$('#lstfrequencyprocess').trigger("liszt:updated");
	$('#lstBusinessCategory').trigger("liszt:updated");
	$('#lstAcquisitionProcessType').trigger("liszt:updated");
}
function fnClear(){
	$("#txtCsrfPreventionSalt").prop("disabled",false);
	fnSubmitForm("clearDataAcquTimeslots.html","frmDataAcquTimeslots");
}
function fnCopy(){
	document.getElementById('idPreviousActionType').value = 'Copy';
	if(document.getElementById("divMakerVerifier1")){
		document.getElementById("divMakerVerifier1").style.display='none';
	}
	fnSetProfile('<%=vObjMain.getRecordIndicator() == -1 ? 0 : vObjMain
					.getRecordIndicator()%>','Copy','<%=vObjMain.isVerificationRequired()%>','<%=vObjMain.getMaker()%>',currentMaker, pAdd, pModify, pDelete, pInquiry, pVerification);	
	disableKeyFields(false);
}
var ajx_req1;
function fnQuery(){
	$("#txtCsrfPreventionSalt").prop("disabled",false);
	document.getElementById('lightcontentreview').style.display='none';
	document.getElementById('fadecontentreview').style.display='none';
	<%if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length()>0){%>
		sessionStorage.removeItem("popup");
		disableKeyFields(false);
		fnSubmitForm("queryDataAcquTimeslots.html","frmDataAcquTimeslots");	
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
		queryString = $("#frmDataAcquTimeslots").serialize();
	    if(ajx_req1){
		  	ajx_req1.abort();
	   	}
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'queryPopupDataAcquTimeslots.html?'+queryString,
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
			 		  $('#lightcontent').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/>"/></p>');
			      }
	 			}
		  });
}

function fnReview(){
	isReviewWindowOpen=true;
	var categorytype = '';
	var frequencyprocess = '';
	var acquisitionProcessType = '';
	var saltToken = "<c:out value='${csrfPreventionSalt}'/>"
	if(document.getElementById('lstBusinessCategory')){
		categorytype=document.getElementById('lstBusinessCategory').value;
	}
	if(document.getElementById('lstfrequencyprocess')){
		frequencyprocess=document.getElementById('lstfrequencyprocess').value;
	}
	if(document.getElementById('lstAcquisitionProcessType')){
		acquisitionProcessType=document.getElementById('lstAcquisitionProcessType').value;
	}
	var queryString='';
	queryString=queryString+'&categorytype='+categorytype;
	queryString=queryString+'&frequencyprocess='+frequencyprocess;
	queryString=queryString+'&acquisitionProcessType='+acquisitionProcessType;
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
	 $('.slidingDivreview').html('<img class="ajax-loader" src="images/loading.png"/>');
 	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'reviewDataAcquTimeslots.html?'+queryString,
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
 			 		 $('#lightcontentreview').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/>"/></p>');
 			      }
 	 			}
 		  });
}
function minFromMidnight(tm){
 var ampm= tm.substr(-2);
 var clk = tm.substr(0, 5);
 var m  = parseInt(clk.match(/\d+$/)[0], 10);
 var h  = parseInt(clk.match(/^\d+/)[0], 10);
 h += (ampm.match(/pm/i))? 12: 0;
 return h*60+m;
}
function fnValidate(){
	if(document.getElementById('lstBusinessCategory').value =='-1'){
		$.msgBox({
			title:"<message:message code='businessCategory' javaScriptEscape='true' />",
		    content:"<message:message code='alertPleaseSelectValueforBusinessCategory' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { 
		    $('#lstBusinessCategory').chosen().trigger("liszt:activate");
		    document.getElementById('lstBusinessCategory').focus(); }
		});
		return false;			
	}
	if(document.getElementById('lstfrequencyprocess').value =='-1'){
		$.msgBox({
			title:"<message:message code='processFrequency' javaScriptEscape='true' />",
		    content:"<message:message code='alertPleaseSelectValueforfrequencyprocess' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { 
		    $('#lstfrequencyprocess').chosen().trigger("liszt:activate");
		    document.getElementById('lstfrequencyprocess').focus(); }
		});
		return false;			
	}
	 if(document.getElementById('lstAcquisitionProcessType').value =='-1'){
			$.msgBox({
				title:"<message:message code='acquisitionProcessType' javaScriptEscape='true' />",
			    content:"<message:message code='alertPleaseSelectValuefor' javaScriptEscape='true' /> <message:message code='acquisitionProcessType' javaScriptEscape='true' /> ",
			    type:"error",
			    afterClose: function() { 
				    $('#lstAcquisitionProcessType').chosen().trigger("liszt:activate");
				    document.getElementById('lstAcquisitionProcessType').focus(); }
			});
			return false;
		 }	
	if(document.getElementById('txtAdfStartDay').value =='-1'){
		$.msgBox({
			title:"<message:message code='ADFStartTime' javaScriptEscape='true' />",
		    content:"<message:message code='alertPleaseSelectValuefor' javaScriptEscape='true' /> <message:message code='starttime' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { 
		    $('#txtAdfStartDay').chosen().trigger("liszt:activate");
		    document.getElementById('txtAdfStartDay').focus(); }
		});
		return false;			
	}
	if(!stringHasValue(document.getElementById('txtADFStartTime').value)){
			$.msgBox({
				title:"<message:message code='starttime' javaScriptEscape='true' />",
			    content:"<message:message code='alertPleaseSelectValuefor' javaScriptEscape='true' /> <message:message code='starttime' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { document.getElementById('txtADFStartTime').focus(); }
			});
			return false;
		}
	if(document.getElementById('txtAdfEndDay').value =='-1'){
		$.msgBox({
			title:"<message:message code='endtime' javaScriptEscape='true' />",
		    content:"<message:message code='alertPleaseSelectValuefor' javaScriptEscape='true' /> <message:message code='endtime' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { 
		    $('#txtAdfEndDay').chosen().trigger("liszt:activate");
		    document.getElementById('txtAdfEndDay').focus(); }
		});
		return false;			
	}
	if(!stringHasValue(document.getElementById('txtAdfendtime').value)){
		$.msgBox({
			title:"<message:message code='endtime' javaScriptEscape='true' />",
			content:"<message:message code='alertPleaseSelectValuefor' javaScriptEscape='true' /> <message:message code='endtime' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('txtAdfendtime').focus(); }
		});
		return false;
	}
	if(stringHasValue(document.getElementById('txtAdfStartDay').value)&&stringHasValue(document.getElementById('txtAdfEndDay').value)){
		var ASD="0";
		if($("#txtAdfStartDay").val().indexOf("+")!=-1){
			var ASDay=$("#txtAdfStartDay").val().split('+');
			ASD=ASDay[1].trim();
		}
		if(ASD.length==1)
			ASD=0+ASD;
		var AST=$("#txtADFStartTime").val().split(':');
		var ASH=$.trim(AST[0]);
		var ASM=$.trim(AST[1]);
		
		var AED="0";
		if($("#txtAdfEndDay").val().indexOf("+")!=-1){
			var AEDay=$("#txtAdfEndDay").val().split('+');
			AED=AEDay[1].trim();
		}
		if(AED.length==1)
			AED=0+AED;
		var AET=$("#txtAdfendtime").val().split(':');
		var AEH=$.trim(AET[0]);
		var AEM=$.trim(AET[1]);
		if(ASD>AED){
			$.msgBox({
				title:"<message:message code='starttime' javaScriptEscape='true' />",
				content:"<message:message code='alertPleaseSelectValuefor' javaScriptEscape='true' /> <message:message code='starttime' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
				    $('#txtAdfStartDay').chosen().trigger("liszt:activate");
				    document.getElementById('txtAdfStartDay').focus(); } 
			});
			return false;	
		}
		if(ASD==AED && ASH==AEH && ASM==AEM){
			$.msgBox({
				title:"<message:message code='starttime' javaScriptEscape='true' />",
				content:"<message:message code='alertPleaseSelectValuefor' javaScriptEscape='true' /> <message:message code='starttime' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { document.getElementById('txtADFStartTime').focus(); }
			});
			return false;
		}
		if(ASD==AED && ASH>AEH){
			$.msgBox({
				title:"<message:message code='starttime' javaScriptEscape='true' />",
				content:"<message:message code='alertPleaseSelectValuefor' javaScriptEscape='true' /> <message:message code='starttime' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { document.getElementById('txtADFStartTime').focus(); }
			});
			return false;
		}
		if(ASD==AED && ASH==AEH && ASM>AEM){
			$.msgBox({
				title:"<message:message code='starttime' javaScriptEscape='true' />",
				content:"<message:message code='alertPleaseSelectValuefor' javaScriptEscape='true' /> <message:message code='starttime' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { document.getElementById('txtADFStartTime').focus(); }
			});
			return false;
		}
	}
	if(document.getElementById('txtTimeslotDay1').value =='-1'){
		$.msgBox({
			title:"<message:message code='timeSlot' javaScriptEscape='true' />",
		    content:"<message:message code='alertPleaseSelectValuefor' javaScriptEscape='true' /> <message:message code='timeSlot' javaScriptEscape='true' /> <message:message code='productLevel01' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { 
		    $('#txtTimeslotDay1').chosen().trigger("liszt:activate");
		    document.getElementById('txtTimeslotDay1').focus(); }
		});
		return false;			
	}	
	if(!stringHasValue(document.getElementById('txtTimeSlotL1').value)){
		$.msgBox({
			title:"<message:message code='timeSlot' javaScriptEscape='true' />",
		    content:"<message:message code='alertPleaseSelectValuefor' javaScriptEscape='true' /> <message:message code='timeSlot' javaScriptEscape='true' /> <message:message code='productLevel01' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('txtTimeSlotL1').focus(); }
		});
		return false;
	}
	if(document.getElementById('txtTimeslotDay2').value =='-1'){
		$.msgBox({
			title:"<message:message code='timeSlot' javaScriptEscape='true' />",
		    content:"<message:message code='alertPleaseSelectValuefor' javaScriptEscape='true' /> <message:message code='timeSlot' javaScriptEscape='true' /> <message:message code='productLevel02' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { 
		    $('#txtTimeslotDay2').chosen().trigger("liszt:activate");
		    document.getElementById('txtTimeslotDay2').focus(); }
		});
		return false;			
	}
	if(!stringHasValue(document.getElementById('txtTimeSlotL2').value)){
		$.msgBox({
			title:"<message:message code='timeSlot' javaScriptEscape='true' />",
		    content:"<message:message code='alertPleaseSelectValuefor' javaScriptEscape='true' /> <message:message code='timeSlot' javaScriptEscape='true' /> <message:message code='productLevel02' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('txtTimeSlotL2').focus(); }
		});
		return false;
	}
	if(document.getElementById('txtTimeslotDay3').value =='-1'){
		$.msgBox({
			title:"<message:message code='timeSlot' javaScriptEscape='true' />",
		    content:"<message:message code='alertPleaseSelectValuefor' javaScriptEscape='true' /> <message:message code='timeSlot' javaScriptEscape='true' /> <message:message code='productLevel03' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { 
		    $('#txtTimeslotDay3').chosen().trigger("liszt:activate");
		    document.getElementById('txtTimeslotDay3').focus(); }
		});
		return false;			
	}
	if(!stringHasValue(document.getElementById('txtTimeSlotL3').value)){
		$.msgBox({
			title:"<message:message code='timeSlot' javaScriptEscape='true' />",
		    content:"<message:message code='alertPleaseSelectValuefor' javaScriptEscape='true' /> <message:message code='timeSlot' javaScriptEscape='true' /> <message:message code='productLevel03' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('txtTimeSlotL3').focus(); }
		});
		return false;
	}	
	if(document.getElementById('txtAutoAuthorizationDay').value =='-1'){
		$.msgBox({
			title:"<message:message code='autoAuthTime' javaScriptEscape='true' />",
		    content:"<message:message code='alertPleaseSelectValuefor' javaScriptEscape='true' /> <message:message code='autoAuthTime' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { 
		    $('#txtAutoAuthorizationDay').chosen().trigger("liszt:activate");
		    document.getElementById('txtAutoAuthorizationDay').focus(); }
		});
		return false;			
	}
	if(!stringHasValue(document.getElementById('txtAutoAuthorizationTime').value)){
		$.msgBox({
			title:"<message:message code='timeSlot' javaScriptEscape='true' />",
		    content:"<message:message code='alertPleaseSelectValuefor' javaScriptEscape='true' /> <message:message code='autoAuthTime' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('txtAutoAuthorizationTime').focus(); }
		});
		return false;
	}
	if(document.getElementById('lstDataAcquTimeslotsStatus').value =='-1'){
		document.getElementById('lstDataAcquTimeslotsStatus').value = '0';
		$('#lstDataAcquTimeslotsStatus').trigger("liszt:updated");
	}
	return true;
}
function fnAdd(){
	if(fnValidate()){
		if(document.getElementById('lstDataAcquTimeslotsStatus').value != 0){
			$.msgBox({
			    title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertAdditionofonlyactiverecordisallowed' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstDataAcquTimeslotsStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstDataAcquTimeslotsStatus').focus(); }
			});
			return;
		}
		fnSubmitForm("addDataAcquTimeslots.html","frmDataAcquTimeslots");
	}
}
function fnModify(){
	if(fnValidate()){
		if(dbStatus == 9 && document.getElementById('lstDataAcquTimeslotsStatus').value == 9){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertCannotmodifyadeletedrecord' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstDataAcquTimeslotsStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstDataAcquTimeslotsStatus').focus(); }
			});			
			return false;
		}
		if(document.getElementById('lstRecordIndicator').value == 3){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertDeletePendingrecordscannotbemodified' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstDataAcquTimeslotsStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstDataAcquTimeslotsStatus').focus(); }
			});
			return false;
		}
		if(document.getElementById('lstDataAcquTimeslotsStatus').value == 9){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertDeleteStatuscannotbesetthroughModifyoption' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstDataAcquTimeslotsStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstDataAcquTimeslotsStatus').focus(); }
			});
			return false;
		}
		if ((!(dbStatus == 0)) && (!(document.getElementById('lstDataAcquTimeslotsStatus').value == 0))){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertModifyallowedonlyforActiveRecord' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstDataAcquTimeslotsStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstDataAcquTimeslotsStatus').focus(); }
			});
			return false;
		}
		if(document.getElementById('lstRecordIndicator').selectedItem && document.getElementById('lstRecordIndicator').value == 2 
				&& document.getElementById('lstDataAcquTimeslotsStatus').selectedItem && (document.getElementById('lstDataAcquTimeslotsStatus').value == 1 
						|| document.getElementById('lstDataAcquTimeslotsStatus').value == 9 || document.getElementById('lstDataAcquTimeslotsStatus').value == 2)){
			document.getElementById('lstDataAcquTimeslotsStatus').focus();
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertOnlyactiverecordisallowedforAddPending' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstDataAcquTimeslotsStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstDataAcquTimeslotsStatus').focus(); }
			});
			return false;
		}
		if(document.getElementById('lstRecordIndicator').selectedItem && document.getElementById('lstRecordIndicator').value == -1 
				&& document.getElementById('lstDataAcquTimeslotsStatus').value != 0){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertAdditionofonlyactiverecordisallowed' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstDataAcquTimeslotsStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstDataAcquTimeslotsStatus').focus(); }
			});
			return false;
		}
		fnSubmitForm("modifyDataAcquTimeslots.html","frmDataAcquTimeslots");
	}
}
function fnDelete(){
	if(fnValidate()){
		if (dbStatus == 9){
			$.msgBox({
			    title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertRecordhasalreadybeendeleted' javaScriptEscape='true' />",
			    type:"error"
			});			
			return false;
		}
		fnSubmitForm("deleteDataAcquTimeslots.html","frmDataAcquTimeslots");
	}
}
function fnApprove(){
	if(fnValidate()){
		fnSubmitForm("approveDataAcquTimeslots.html","frmDataAcquTimeslots");
	}
}
function fnReject(){
	if(fnValidate()){
		fnSubmitForm("rejectDataAcquTimeslots.html","frmDataAcquTimeslots");
	}
}
function fnTimePick(obj,SlNo){
	var time =obj.value;
	var arr = time.split(':');
		if(stringHasValue(arr[0])&&stringHasValue(arr[1])){
			var options = {
					now: arr[0] + ':' + arr[1],
					twentyFour: true,  //Display 24 hour format, defaults to false
					upArrow: 'wickedpicker__controls__control-up',  //The up arrow class selector to use, for custom CSS
					downArrow: 'wickedpicker__controls__control-down', //The down arrow class selector to use, for custom CSS
					close: 'wickedpicker__close', //The close class selector to use, for custom CSS
					hoverState: 'hover-state', //The hover state class to use, for custom CSS
					title: 'Timepicker' //The Wickedpicker's title
			    };
			$('#'+obj.id).wickedpicker(options,SlNo);
		}else{
			var today = new Date();
			var options = {
				now: today.getHours() + ':' + today.getMinutes(),
		        twentyFour: true,  //Display 24 hour format, defaults to false
		        upArrow: 'wickedpicker__controls__control-up',  //The up arrow class selector to use, for custom CSS
		        downArrow: 'wickedpicker__controls__control-down', //The down arrow class selector to use, for custom CSS
		        close: 'wickedpicker__close', //The close class selector to use, for custom CSS
		        hoverState: 'hover-state', //The hover state class to use, for custom CSS
		        title: 'Timepicker' //The Wickedpicker's title
		    };
			$('#'+obj.id).wickedpicker(options,SlNo);
		}
}
function fnSubmitVT(){
	sessionStorage.removeItem("popup");
	var output=document.getElementById('lightcontent').innerHTML;
	sessionStorage.setItem("popup",output);
	fnSubmitForm("queryDataAcquTimeslots.html","frmDataAcquTimeslots");
}
</script>
<div id="mainDiv">
<form action="post" name="frmDataAcquTimeslots" id="frmDataAcquTimeslots">
	<input type="hidden" id="popup" name="popup" />
	<input type="hidden" id="idPreviousActionType" name="previousActionType"/>
	<input type="hidden" name="dateCreation" value="<%=vObjMain.getDateCreation()%>"/>
	<input type="hidden" name="dateLastModified" value="<%=vObjMain.getDateLastModified()%>"/>
	<input type="hidden" name="maker" value="<%=vObjMain.getMaker()%>"/>
	<input type="hidden" name="verifier" value="<%=vObjMain.getVerifier()%>"/>
	<input type="hidden"  id="hidtxtadfendtime" value="<%=vObjMain.getAdfstarttime()%>"/>
	<input type="hidden" name="csrfPreventionSalt" id="txtCsrfPreventionSalt" value="<c:out value='${csrfPreventionSalt}'/>"/>
	<table border="0" id="tableID" width="50%" cellpadding="0" cellspacing="1">
		<tr>
			<td nowrap><message:message code="recordIndicator" /></td>
			<td>
		       <select  name="recordIndicator" id="lstRecordIndicator" style="width:378px;" class='chosen-select'>
		       <option value="-1"><message:message code="select" /></option>
		       <% for (Ctr = 0; Ctr < arrListRecordIndicator.size(); Ctr++){
					vObjNumTab = (NumSubTabVb) arrListRecordIndicator.get(Ctr);
					if (vObjMain.getRecordIndicator()== vObjNumTab.getNumSubTab()){%>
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
			<select  name="acqutimeslotstatus" id="lstDataAcquTimeslotsStatus" style="width:378px;" class='chosen-select'>
			<option value="-1"><message:message code="select" /></option>
			<% for (Ctr = 0; Ctr < arrListErrorStatus.size(); Ctr++){
				vObjNumTab = (NumSubTabVb) arrListErrorStatus.get(Ctr);
				if (vObjMain.getAcqutimeslotstatus()== vObjNumTab.getNumSubTab()){%>
					<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" ><%=vObjNumTab.getDescription().trim()%></option>
				<%}else{%>
					<option value = "<%=vObjNumTab.getNumSubTab()%>" ><%=vObjNumTab.getDescription().trim()%></option>
				<%}}%>
		   </select>
		</td>
	  </tr>
	   <tr>
		<td id="tdID"><message:message code="businessCategory"/>&nbsp;<span style="color:red;">*</span></td>
		<td id="tdID">
			<select  name="categorytype" id="lstBusinessCategory" style="width:378px;" class='chosen-select'>
			<option value="-1"><message:message code="select" /></option>
			<% for (Ctr = 0; Ctr < businessCategoryArrayC.size(); Ctr++){
				vObjAlphaTab = (AlphaSubTabVb) businessCategoryArrayC.get(Ctr);
				if (vObjMain.getCategorytype().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
					<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" ><%=vObjAlphaTab.getDescription().trim()%></option>
				<%}else{%>
					<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" ><%=vObjAlphaTab.getDescription().trim()%></option>
				<%}}%>
			</select>
		</td>
		</tr>
		<tr>
		<td id="tdID"><message:message code="processFrequency"/>&nbsp;<span style="color:red;">*</span></td>
		<td id="tdID">
			<select  name="frequencyprocess" id="lstfrequencyprocess" style="width:378px;" class='chosen-select'>
			<option value="-1"><message:message code="select" /></option>
			<% for (Ctr = 0; Ctr < frequencyprocessArrayC.size(); Ctr++){
				vObjAlphaTab = (AlphaSubTabVb) frequencyprocessArrayC.get(Ctr);
				if (vObjMain.getFrequencyprocess().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
					<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" ><%=vObjAlphaTab.getDescription().trim()%></option>
				<%}else{%>
				<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" ><%=vObjAlphaTab.getDescription().trim()%></option>
				<%}}%>
			</select>
		</td>
		</tr>
		<tr>
		<td nowrap><message:message code="acquisitionProcessType" />&nbsp;<span style="color:red;">*</span></td>
			<td id="tdID">
				<select class='chosen-select' name="acquisitionProcessType" id="lstAcquisitionProcessType" style="width: 378px;">
					<option value="-1"><message:message code="select" /></option>
					<%for (Ctr = 0; Ctr < acquisitionProcessTypeAC.size(); Ctr++) {
					      vObjAlphaTab = (AlphaSubTabVb) acquisitionProcessTypeAC.get(Ctr);
						  if (vObjMain.getAcquisitionProcessType().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){
					%>
					<option Selected value="<%=vObjAlphaTab.getAlphaSubTab()%>"><%=vObjAlphaTab.getDescription().trim()%></option>
						<%} else {%>
					<option value="<%=vObjAlphaTab.getAlphaSubTab()%>"><%=vObjAlphaTab.getDescription().trim()%></option>
						<%}}%>
				</select>
			</td>
		</tr>
		<tr>
		  <td nowrap id="tdID"><message:message code="starttime" /></td>
			 <td id="tdID">
			 	<select  name="adfStartDay" id="txtAdfStartDay" style="width:178px;" class='chosen-select'>
					<option value="-1"><message:message code="select" /></option>
					<%for (Ctr = 0; Ctr < cbdArrayList.size(); Ctr++) {
						vObjAlphaTab = (AlphaSubTabVb) cbdArrayList.get(Ctr);
						if (vObjMain.getAdfStartDay().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){
					%>
						<option Selected value="<%=vObjAlphaTab.getAlphaSubTab()%>"><%=vObjAlphaTab.getDescription().trim()%></option>
					<%} else {%>
						<option value="<%=vObjAlphaTab.getAlphaSubTab()%>"><%=vObjAlphaTab.getDescription().trim()%></option>
					<%}}%>
					<%-- <option value="-1"><message:message code="select" /></option>
					 <% for (Ctr = 0; Ctr <= 30; Ctr++){
						String cc="";
						String sel="";
						if(ValidationUtil.isValid(vObjMain.getAdfStartDay())){
							int t=Ctr;
							if("1".equalsIgnoreCase(vObjMain.getAdfStartDay())){
								if(Ctr==0){ 
									cc="";	
								}else{
									cc=" + "+t+"";
								}
							}else{ 
								if(t==0){ 
									cc="";	
								}else{
									cc=" + "+t+"";
								}
							}
						  	int c=Integer.parseInt(vObjMain.getAdfStartDay())-1;
						  	if(Ctr==c){sel ="Selected";}
					%>
						<option <%=sel%> value = "CBD<%=cc%>">CBD<%=cc%></option>
					<%}else{
						  	if(Ctr==0){ cc="";}else{  cc=" + "+Ctr+"";}
					 %>
						<option value = "CBD<%=cc%>">CBD<%=cc%></option>
					<%}}%> --%>
				 </select>
				<input type="text" style="width: 191px;text-transform: uppercase;margin-top: -18px;height: 20px !important;" autocomplete="off" 
				size="25"
				maxlength="7" value="<%=vObjMain.getAdfstarttime()%>" id="txtADFStartTime" name="adfstarttime" onmouseover="fnTimePick(this,0)" class=" x-form-text x-form-field">
			</td>
		</tr>
		<tr>
			<td nowrap id="tdID"><message:message code="endtime" /></td>
			 <td id="tdID">
				 <select  name="adfEndDay" id="txtAdfEndDay" style="width:178px;" class='chosen-select'>
					<option value="-1"><message:message code="select" /></option>
					<%for (Ctr = 0; Ctr < cbdArrayList.size(); Ctr++) {
						vObjAlphaTab = (AlphaSubTabVb) cbdArrayList.get(Ctr);
						if (vObjMain.getAdfEndDay().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){
					%>
						<option Selected value="<%=vObjAlphaTab.getAlphaSubTab()%>"><%=vObjAlphaTab.getDescription().trim()%></option>
					<%} else {%>
						<option value="<%=vObjAlphaTab.getAlphaSubTab()%>"><%=vObjAlphaTab.getDescription().trim()%></option>
					<%}}%>				 
				  </select>
			 	<input type="text" style="width: 191px;text-transform: uppercase;margin-top: -18px;height: 20px !important;" autocomplete="off" 
				size="25" 
				maxlength="7" value="<%=vObjMain.getAdfendtime()%>" id="txtAdfendtime" name="adfendtime" onmouseover="fnTimePick(this,1)" class=" x-form-text x-form-field">
			</td>
		</tr>
		<tr>
			<td   id="tdID" nowrap ><message:message code="timeSlot"/> 1</td>
			<td   id="tdID">
			 <select  name="timeslotDay1" id="txtTimeslotDay1" style="width:178px;" class='chosen-select'>
				<option value="-1"><message:message code="select" /></option>
				<%for (Ctr = 0; Ctr < cbdArrayList.size(); Ctr++) {
					vObjAlphaTab = (AlphaSubTabVb) cbdArrayList.get(Ctr);
					if (vObjMain.getTimeslotDay1().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){
				%>
					<option Selected value="<%=vObjAlphaTab.getAlphaSubTab()%>"><%=vObjAlphaTab.getDescription().trim()%></option>
				<%} else {%>
					<option value="<%=vObjAlphaTab.getAlphaSubTab()%>"><%=vObjAlphaTab.getDescription().trim()%></option>
				<%}}%>
			 </select>
				<input type="text" style="width: 191px;text-transform: uppercase;margin-top: -18px;height: 20px !important;"  autocomplete="off" size="25" maxlength="10" 
				value="<%=vObjMain.getTimeSlotL1()%>" id="txtTimeSlotL1" onmouseover="fnTimePick(this,0)" name="timeSlotL1" class=" x-form-text x-form-field">					
 			</td>
		</tr>
		<tr>
			<td   id="tdID" nowrap ><message:message code="timeSlot"/> 2 </td>
			<td   id="tdID" >
				<select  name="timeslotDay2" id="txtTimeslotDay2" style="width:178px;" class='chosen-select'>
				<option value="-1"><message:message code="select" /></option>
				<%for (Ctr = 0; Ctr < cbdArrayList.size(); Ctr++) {
					vObjAlphaTab = (AlphaSubTabVb) cbdArrayList.get(Ctr);
					if (vObjMain.getTimeslotDay2().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){
				%>
					<option Selected value="<%=vObjAlphaTab.getAlphaSubTab()%>"><%=vObjAlphaTab.getDescription().trim()%></option>
				<%} else {%>
					<option value="<%=vObjAlphaTab.getAlphaSubTab()%>"><%=vObjAlphaTab.getDescription().trim()%></option>
				<%}}%>					
				 </select>
				<input type="text" style="width: 191px;text-transform: uppercase;margin-top: -18px;height: 20px !important;"  autocomplete="off" size="25" maxlength="10"
				value="<%=vObjMain.getTimeSlotL2()%>" id="txtTimeSlotL2" onmouseover="fnTimePick(this,0)" name="timeSlotL2" class=" x-form-text x-form-field">					
			</td>
		</tr>
		<tr>
			<td   id="tdID" nowrap ><message:message code="timeSlot"/> 3</td>
			<td   id="tdID">
				<select  name="timeslotDay3" id="txtTimeslotDay3" style="width:178px;" class='chosen-select'>
					<option value="-1"><message:message code="select" /></option>
					<%for (Ctr = 0; Ctr < cbdArrayList.size(); Ctr++) {
						vObjAlphaTab = (AlphaSubTabVb) cbdArrayList.get(Ctr);
						if (vObjMain.getTimeslotDay3().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){
					%>
						<option Selected value="<%=vObjAlphaTab.getAlphaSubTab()%>"><%=vObjAlphaTab.getDescription().trim()%></option>
					<%} else {%>
						<option value="<%=vObjAlphaTab.getAlphaSubTab()%>"><%=vObjAlphaTab.getDescription().trim()%></option>
					<%}}%>					
				 </select>
					<input type="text" style="width: 191px;text-transform: uppercase;margin-top: -18px;height: 20px !important;"  autocomplete="off" size="25" maxlength="10" 
					value="<%=vObjMain.getTimeSlotL3()%>" id="txtTimeSlotL3" onmouseover="fnTimePick(this,0)" name="timeSlotL3" class=" x-form-text x-form-field">					
				</td>
		</tr>
<tr>
			<td id="tdID" nowrap> <message:message code="autoAuthTime" /> <message:message code="alertHHMM" /></td>
			<td id="tdID">
			<select  name="autoAuthorizationDay" id="txtAutoAuthorizationDay" style="width:178px;" class='chosen-select'>
					<option value="-1"><message:message code="select" /></option>
					<%for (Ctr = 0; Ctr < cbdArrayList.size(); Ctr++) {
						vObjAlphaTab = (AlphaSubTabVb) cbdArrayList.get(Ctr);
						if (vObjMain.getAutoAuthorizationDay().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){
					%>
						<option Selected value="<%=vObjAlphaTab.getAlphaSubTab()%>"><%=vObjAlphaTab.getDescription().trim()%></option>
					<%} else {%>
						<option value="<%=vObjAlphaTab.getAlphaSubTab()%>"><%=vObjAlphaTab.getDescription().trim()%></option>
					<%}}%>
				 </select>
				<input type="text" style="width: 191px;text-transform: uppercase;margin-top: -18px;height: 20px !important;"  autocomplete="off" size="25" maxlength="10"
				value="<%=vObjMain.getAutoAuthorizationTime()%>" id="txtAutoAuthorizationTime" onmouseover="fnTimePick(this,0)" name="autoAuthorizationTime" class=" x-form-text x-form-field">
			</td>
		</tr> 
	</table>
</form>
</div> 

<%if (actionType.equals("Clear") != true && (strSeverity == "S" || strSeverity == "")) {%>
 		<div width="100%" id="divMakerVerifier1">
		<div id="divMakerVerifierInner">
				<table border="0"  cellpadding="0" cellspacing="0"  id="makerTable1" width="98%">
					<tr style="background-color: #C9D8EB;">
						<td nowrap width="43.3%" style="padding-left:10px;padding-top:3px;padding-bottom:3px;">
							<b><message:message code="maker"/>&nbsp;&nbsp;&nbsp;:&nbsp;&nbsp;</b>
							<% if (vObjMain.getMaker() != 0){%> <%=vObjMain.getMaker()%> 
							<input type="hidden" name="htxtmainverifier" value="<%=vObjMain.getMaker()%>"/><%}%>					
						</td>
						<td nowrap width="33.3%" style="padding-top:3px;padding-bottom:3px;">
							<b><message:message code="name"/>&nbsp;:&nbsp;&nbsp;</b>
							<% if (vObjMain.getMaker() != 0){%> <%=vObjMain.getMakerName()%> <%}%>
							<input type="hidden" name="makerName" value="<%=vObjMain.getMakerName()%>"/>
						</td>
						<td nowrap style="float: right;padding-top:3px;padding-bottom:3px; padding-right: 10px;">
							<div style="width:190px;text-align: left;">
								<b><message:message code="dateCreated"/>&nbsp;&nbsp;:&nbsp;&nbsp;</b>
								<%=vObjMain.getDateCreation()%>
								<input type="hidden" name="dateCreation" value="<%=vObjMain.getDateCreation()%>"/>
							</div>
						</td>
					</tr>
			</table>
			<table border="0"  cellpadding="0" cellspacing="0"  id="makerTable1" width="98%">
					<tr style="background-color: #C9D8EB;">
					<td nowrap width="43.3%" style="padding-left:10px;padding-top:3px;padding-bottom:3px;">
						<b><message:message code="verifier" />&nbsp;:&nbsp;&nbsp;</b>
						<%if (vObjMain.getVerifier() != 0){%> <%=vObjMain.getVerifier()%> 
						<input type="hidden" name="htxtmainverifier" value="<%=vObjMain.getVerifier()%>"/><%}%>					
					</td>
					<td nowrap width="33.3%" style="padding-top:3px;padding-bottom:3px;">
						<b><message:message code="name" />&nbsp;:&nbsp;&nbsp;</b>
						<% if (vObjMain.getVerifier() != 0){%> <%=vObjMain.getVerifierName()%> <%}%>
						<input type="hidden" name="verifierName" value="<%=vObjMain.getVerifierName()%>"/>
					</td>
					<td nowrap style="float: right;padding-top:3px;padding-bottom:3px; padding-right: 10px;">
						<div style="width:190px;text-align: left;">
							<b><message:message code="dateModified" />&nbsp;:&nbsp;&nbsp;</b>
							<%=vObjMain.getDateLastModified()%>
							<input type="hidden" name="dateLastModified" value="<%=vObjMain.getDateLastModified()%>"/>
						</div>
					</td>
					</tr>
			</table>
		</div>
  </div>
	<%}%>
	<%if (!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length() > 0) {
		if ("F".equalsIgnoreCase(strSeverity)) {%>
		<script>
			actionType = '<%=ValidationUtil.isValid(vObjMain.getPreviousActionType())? vObjMain.getPreviousActionType() : actionType%>';
			<%if(exceptionCode.getErrorCode()==16){%>
				actionType = 'Delete';
			<%}%>
			showAlert("<message:message code='error' javaScriptEscape='true' />", "<%=strResult%>", "error", '');
		</script>
	<%} else if ("S".equalsIgnoreCase(strSeverity)) {%>
		<script>
				$.msgBox({
				    title:"<message:message code='success' javaScriptEscape='true'/>",
				    content:"<%=strResult%>"
				});
				var limit = document.frmDataAcquTimeslots.elements.length;
				for (i = 0; i < limit; i++) {
					document.frmDataAcquTimeslots.elements[i].disabled = true;
				}
		</script>
	<%}}%>
	<% if(!"Clear".equalsIgnoreCase(actionType) && ("S".equalsIgnoreCase(strSeverity))){%>
	<script language="JavaScript">
		disableKeyFields(true);
	</script>
	<%}%>
    <script type="text/javascript">
	document.getElementById('idPreviousActionType').value = actionType;
	</script>
<div id="lightcontentreview" class="white_overlaycontentreview">
	<div class="wowwindow-controlbar">
		<div onclick="lightclosereview();" title="<message:message code="clickToClose"/>" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
		<span class="wowwindow-title"><message:message code="review" /></span>
	</div>
	<div class="slidingDivreview"
		style="display: block; background-color: #000; height: 500px; width: 560px;">
	</div>
</div>
<div id="fadecontentreview" class="black_overlaycontentreview"></div>


<div id="lightcontent" class="white_overlaycontent">
	<div class="wowwindow-controlbar">
				<div onclick="lightclose();" title="<message:message code="clickToClose"/>"  style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
		<div id="show_hide" title="<message:message code="clickToMinimize"/>" style="margin-top:5px;cursor:pointer;" class="x-tool x-tool-toggle "></div>
		<span class="wowwindow-title"><message:message code="errorCodesQuery" /></span>
	</div>
	<div class="slidingDiv"
		style="display: block; background-color: #000; height: 500px; width: 560px;">
	</div>
</div>
<div id="fadecontent" class="black_overlaycontent"></div>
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
  <style type="text/css">
  .chosen-container-single .chosen-single{
  	    height: 22px;	
  	    line-height: 24px;
  }
  </style>