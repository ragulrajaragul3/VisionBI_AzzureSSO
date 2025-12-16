<%@page import="com.vision.util.ValidationUtil"%>
<%@include file="taglib_includes.jsp"%> 
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@page import="com.vision.vb.DataAcquisitionsAlertControlVb"%>
<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<script type="text/javascript" src="js/StringUtils.js"></script>
<script type="text/javascript" src="js/wickedpicker.js"></script>
<link rel="stylesheet" href="css/wickedpicker.css">
<%@include file="MagnifierFunction.jsp"%>
<%@include file="StringUtils.jsp"%>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<%
	/* JSP Variables Initialisation */
	String actionType = "Clear";
	String strMakerName = "";
	String strResult = "";
	String strDEFAULTCTRYLEBOOK   = "";
	String defCountry="";
	String strSeverity = "S"; 
	int Ctr = 0;
	String strVerifierName = "";
	DataAcquisitionsAlertControlVb vObjMain = null;
	NumSubTabVb vObjNumTab = null;
	AlphaSubTabVb vObjAlphaTab = null;
	ArrayList arrListErrorStatus = null;
	ArrayList arrListRecordIndicator = null;
	ArrayList processfrequencyArrayC = null;
	ArrayList acquisitionProcessTypeAC = null;
	ExceptionCode exceptionCode = null;
	//	VisionTablesWb visionTablesWb = (VisionTablesWb)SpringBeanFinder.lookUp("visionTablesWb");
	HttpSession httpses = request.getSession();
	int queryPopupLength = -1;
	if(httpses.getAttribute("DEFAULT_CTRY_LEBOOK") != null){
		  strDEFAULTCTRYLEBOOK =(String)session.getAttribute("DEFAULT_CTRY_LEBOOK");
		  defCountry=strDEFAULTCTRYLEBOOK.split("\\-")[0];
	}
	if (session.getAttribute("QueryPopupResult") != null) {
		String listResult = (String) session
				.getAttribute("QueryPopupResult");
		queryPopupLength = Integer.parseInt(listResult);
	}
	if (httpses.getAttribute("pageLoadValues") != null) {
		List list = (ArrayList) httpses.getAttribute("pageLoadValues");
		if (list != null && list.size() > 0) {
			arrListErrorStatus = (ArrayList) list.get(0);
			arrListRecordIndicator = (ArrayList) list.get(1);
			processfrequencyArrayC=(ArrayList) list.get(2);
			acquisitionProcessTypeAC=(ArrayList)list.get(3);
		}
	}
	if ("Clear".equalsIgnoreCase(actionType)) {
		vObjMain = new DataAcquisitionsAlertControlVb();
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
		vObjMain = (DataAcquisitionsAlertControlVb) exceptionCode.getOtherInfo();
		actionType = exceptionCode.getActionType();
	}
	if (request.getAttribute("QueryResults") != null) {
		List queryList = (ArrayList) request.getAttribute("QueryResults");
		actionType = (String) queryList.get(0);
		exceptionCode = (ExceptionCode) queryList.get(1);
		vObjMain = (DataAcquisitionsAlertControlVb) exceptionCode.getOtherInfo();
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
	
	String popup = "";
	
%>
<script type="text/javascript" src="js/jquery.dataTables.js"></script>
<script>

var dbStatus = '<%=vObjMain.getAcquControlstatus()%>';
screenVerificationReqd = '<%=vObjMain.isVerificationRequired()%>';
actionType = '<%=actionType%>';
actionSeverity = 'S';
recordMaker = '<%=vObjMain.getMaker()%>';
recordIndicator = '<%=vObjMain.getRecordIndicator()%>';
actionSeverity = '<%=strSeverity%>';
function fnUpdateRestrication(){
	if(updateRestriction == "Y"){
		 if(stringHasValue(updateRestCountry)){
			document.frmDataAcquisitionsAlertControl.txtCountry.value = updateRestCountry;
			//document.frmDataAcquisitionsAlertControl.txtCountry.disabled = true;
			$("#txtCountry").attr('readonly','readonly');
			$("#imgCountry").removeAttr('onclick');
			$("#imgCountry").css('cursor','default');
		} 
		if(stringHasValue(updateRestLeBook)){
			document.frmDataAcquisitionsAlertControl.txtLeBook.value = updateRestLeBookDesc;
			//document.frmDataAcquisitionsAlertControl.txtLeBook.disabled = true;
			$("#txtLeBook").attr('readonly','readonly');
			$("#imgLeBook").removeAttr('onclick');
			$("#imgLeBook").css('cursor','default');
		} 
					
	}
}
function disableKeyFields(disableValue){
	document.frmDataAcquisitionsAlertControl.txtCountry.disabled = disableValue;
	document.frmDataAcquisitionsAlertControl.txtLeBook.disabled = disableValue;
	document.frmDataAcquisitionsAlertControl.txtMajorBuild.disabled = disableValue;
	document.frmDataAcquisitionsAlertControl.lstProcessFrequency.disabled = disableValue;
	document.frmDataAcquisitionsAlertControl.lstAcquisitionProcessType.disabled = disableValue;
	document.frmDataAcquisitionsAlertControl.lstRecordIndicator.disabled = disableValue;
	$('#lstRecordIndicator').trigger("liszt:updated");
	$('#lstProcessFrequency').trigger("liszt:updated");
	$('#lstAcquisitionProcessType').trigger("liszt:updated");
}
function fnClear(){
	$("#txtCsrfPreventionSalt").prop("disabled",false);
	fnSubmitForm("clearDataAcquisitionsAlertControl.html","frmDataAcquisitionsAlertControl");
}
function fnCopy(){
	document.getElementById('idPreviousActionType').value = 'Copy';
	if(document.getElementById("divMakerVerifier1")){
		document.getElementById("divMakerVerifier1").style.display='none';
	}
	document.getElementById('txtMajorBuild').value = "";
	fnSetProfile('<%=vObjMain.getRecordIndicator() == -1 ? 0 : vObjMain.getRecordIndicator()%>','Copy','<%=vObjMain.isVerificationRequired()%>','<%=vObjMain.getMaker()%>',currentMaker, pAdd, pModify, pDelete, pInquiry, pVerification);
	fnUpdateRestrication();	
	disableKeyFields(false);
}
var ajx_req1;
function fnQuery(){
	$("#txtCsrfPreventionSalt").prop("disabled",false);
	var limit = document.frmDataAcquisitionsAlertControl.elements.length;
	for (i = 0; i < limit; i++) {
		document.frmDataAcquisitionsAlertControl.elements[i].disabled = false;
	}
	document.getElementById('lightcontentreview').style.display='none';
	document.getElementById('fadecontentreview').style.display='none';
	<%if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length()>0){%>
		sessionStorage.removeItem("popup");
		disableKeyFields(false);
		fnSubmitForm("queryDataAcquisitionsAlertControl.html","frmDataAcquisitionsAlertControl");	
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
        $('#lightcontent').css('width','785px');
        var w=$('#center').parent().width();
	 	 var aw=(w-586)/2;
	 	 $('.white_overlaycontent').css('left',aw);
	 	 $('.white_overlaycontent').css('right',aw);
    }
		var queryString='';
		queryString = $("#frmDataAcquisitionsAlertControl").serialize();
	    if(ajx_req1){
		  	ajx_req1.abort();
	   	}
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'queryPopupDataAcquisitionsAlertControl.html?'+queryString,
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
	var country= '';
	var leBook= '';
	var processFrequency= '';
	var acquisitionProcessType = '';
	var majorBuild = '';
	if(document.getElementById('txtCountry')){
		country=document.getElementById('txtCountry').value;
	}
	if(document.getElementById('txtLeBook')){
		leBook=document.getElementById('txtLeBook').value;
	}
	if(document.getElementById('lstProcessFrequency')){
		processFrequency=document.getElementById('lstProcessFrequency').value;
	}
	if(document.getElementById('lstAcquisitionProcessType')){
		acquisitionProcessType=document.getElementById('lstAcquisitionProcessType').value;
	}
	
	if(document.getElementById('txtMajorBuild')){
		majorBuild=document.getElementById('txtMajorBuild').value;
	}
	var queryString='';
	var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
	queryString=queryString+'&country='+country;
	queryString=queryString+'&leBook='+leBook;
	queryString=queryString+'&processFrequency='+processFrequency;
	queryString=queryString+'&acquisitionProcessType='+acquisitionProcessType;
	queryString=queryString+'&majorBuild='+majorBuild;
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
 	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'reviewDataAcquisitionsAlertControl.html?'+queryString,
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
function fnValidate(){
	if(!stringHasValue(document.getElementById('txtCountry').value)){
		$.msgBox({
			title:"<message:message code='currency' javaScriptEscape='true' />",
		    content:"<message:message code='alertCountry' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('txtCountry').focus(); }
		});
		return false;
	}
	if(!stringHasValue(document.getElementById('txtLeBook').value)){
		$.msgBox({
			title:"<message:message code='leBook' javaScriptEscape='true' />",
		    content:"<message:message code='alertCountry' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('txtLeBook').focus(); }
		});
		return false;
	}
	if(document.getElementById('lstProcessFrequency').value == "-1"){
		$.msgBox({
		    title:"<message:message code='processFrequency' javaScriptEscape='true' />",
		    content:"<message:message code='alertPleaseSelectValueFor' javaScriptEscape='true' /> <message:message code='processFrequency' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() {
		    	$('#lstProcessFrequency').chosen().trigger("liszt:activate"); 
			    document.getElementById('lstProcessFrequency').focus();}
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
	if(!stringHasValue(document.getElementById('txtMajorBuild').value)){
		document.getElementById('txtMajorBuild').value = "ACQ"+document.getElementById('lstProcessFrequency').value+"FEED";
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
	if(!stringHasValue(document.getElementById('txtAlertMobNoL1').value)){
		$.msgBox({
		    title:"<message:message code='alertMobNo' javaScriptEscape='true' /> <message:message code='productLevel01' javaScriptEscape='true' />",
		    content:"<message:message code='alertPleaseEnterValuefor' javaScriptEscape='true' /> <message:message code='alertMobNo' javaScriptEscape='true' />  <message:message code='productLevel01' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() {document.getElementById('txtAlertMobNoL1').focus();}
		});
		return false;
	}
	if(stringHasValue(document.getElementById('txtAlertMobNoL1').value)){
		var sEmail1 = $('#txtAlertMobNoL1').val();
		var checkEmailCC = sEmail1.replace(/^[\;]+|[\;]+$/g, ""); 
		var seperator = ';';
		var result = checkEmailCC.split(seperator);  	      	   	      	     	
		for (var i = 0; i < result.length; i++) {
			if (result[i] != '') {
				$('#hiddenAlertMobNoL1').append(result[i]+";");
				if(result[i].length<10){
					$.msgBox({ 
						title:"<message:message code='alertMobNo' javaScriptEscape='true' /> <message:message code='productLevel01' javaScriptEscape='true' />",
					    content:"<message:message code='alertPleaseEnterValid' javaScriptEscape='true' /> <message:message code='alertMobNo' javaScriptEscape='true' />  <message:message code='productLevel01' javaScriptEscape='true' />",
						type:"error", 
						afterClose:   function() { 
							document.getElementById('txtAlertMobNoL1').focus(); 
							}
					});
					return false;
					}else if(result[i].length>10){
						$.msgBox({ 
							title:"<message:message code='alertMobNo' javaScriptEscape='true' /> <message:message code='productLevel01' javaScriptEscape='true' />",
						    content:"<message:message code='alertPleaseEnterValid' javaScriptEscape='true' /> <message:message code='alertMobNo' javaScriptEscape='true' />  <message:message code='productLevel01' javaScriptEscape='true' />",
							type:"error", 
							afterClose:   function() { 
								document.getElementById('txtAlertMobNoL1').focus(); 
								}
						});
						return false;
						}
				}else if (result[i] != '') {
				$('#hiddenAlertMobNoL1').append(result[i]+";");     	  	  	  	  	  	          
				if(!validateMobileNo(result[i])){ 	   	  	        	
					$.msgBox({ 
						title:"<message:message code='alertMobNo' javaScriptEscape='true' /> <message:message code='productLevel01' javaScriptEscape='true' />",
						content:"<message:message code='pleaseEnterValidMobileNumber(s)' javaScriptEscape='true' />",
						type:"error", 
						afterClose:   function() { 
							document.getElementById('txtAlertMobNoL1').focus(); 
							}
					});
					return false;
					} 	            	
				}
			}
		$('#hiddenAlertMobNoL1').text("");      
		}
	if(!stringHasValue(document.getElementById('txtAlertEmailIDL1').value)){
		$.msgBox({
		    title:"<message:message code='alertEmailID' javaScriptEscape='true' /> <message:message code='productLevel01' javaScriptEscape='true' />",
		    content:"<message:message code='alertPleaseEnterValuefor' javaScriptEscape='true' /> <message:message code='alertEmailID' javaScriptEscape='true' />  <message:message code='productLevel01' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() {document.getElementById('txtAlertEmailIDL1').focus();}
		});
		return false;
	}
	if(stringHasValue(document.getElementById('txtAlertEmailIDL1').value)){
		var sEmail1 = $('#txtAlertEmailIDL1').val();
		var checkEmailCC = sEmail1.replace(/^[\;]+|[\;]+$/g, ""); 
		var seperator = ';';
		var result = checkEmailCC.split(seperator);  	      	   	      	     	
		for (var i = 0; i < result.length; i++) {  	        	  	            	            
			if (result[i] != '') {	  	  	  	  		
				$('#hiddenEmailId1').append(result[i]+";");     	  	  	  	  	  	          
				if(!validateEmailCC(result[i])){ 	   	  	        	
					$.msgBox({ 
						title:"<message:message code='alertEmailID' javaScriptEscape='true'/> <message:message code='productLevel01' javaScriptEscape='true'/>",
						content:"<message:message code='pleaseEnterValidE-MailId(s)' javaScriptEscape='true' />",
						type:"error", 
						afterClose:   function() { 
							document.getElementById('txtAlertEmailIDL1').focus(); 
							}
					});
					return false;
					} 	            	
				}
			}
		$('#hiddenEmailId1').text("");      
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
	if(!stringHasValue(document.getElementById('txtAlertMobNoL2').value)){
		$.msgBox({
		    title:"<message:message code='alertMobNo' javaScriptEscape='true' /> <message:message code='productLevel02' javaScriptEscape='true' />",
		    content:"<message:message code='alertPleaseEnterValuefor' javaScriptEscape='true' /> <message:message code='alertMobNo' javaScriptEscape='true' />  <message:message code='productLevel02' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() {document.getElementById('txtAlertMobNoL2').focus();}
		});
		return false;
	}
	if(stringHasValue(document.getElementById('txtAlertMobNoL2').value)){
		var sEmail1 = $('#txtAlertMobNoL2').val();
		var checkEmailCC = sEmail1.replace(/^[\;]+|[\;]+$/g, ""); 
		var seperator = ';';
		var result = checkEmailCC.split(seperator);  	      	   	      	     	
		for (var i = 0; i < result.length; i++) {
			if (result[i] != '') {
				$('#hiddenAlertMobNoL2').append(result[i]+";");
				if(result[i].length<10){
					$.msgBox({ 
						title:"<message:message code='alertMobNo' javaScriptEscape='true' /> <message:message code='productLevel02' javaScriptEscape='true' />",
					    content:"<message:message code='alertPleaseEnterValid' javaScriptEscape='true' /> <message:message code='alertMobNo' javaScriptEscape='true' />  <message:message code='productLevel02' javaScriptEscape='true' />",
						type:"error", 
						afterClose:   function() { 
							document.getElementById('txtAlertMobNoL2').focus(); 
							}
					});
					return false;
					}else if(result[i].length>10){
						$.msgBox({ 
							title:"<message:message code='alertMobNo' javaScriptEscape='true' /> <message:message code='productLevel02' javaScriptEscape='true' />",
						    content:"<message:message code='alertPleaseEnterValid' javaScriptEscape='true' /> <message:message code='alertMobNo' javaScriptEscape='true' />  <message:message code='productLevel02' javaScriptEscape='true' />",
							type:"error", 
							afterClose:   function() { 
								document.getElementById('txtAlertMobNoL2').focus(); 
								}
						});
						return false;
						}
				}else if (result[i] != '') {
				$('#hiddenAlertMobNoL2').append(result[i]+";");     	  	  	  	  	  	          
				if(!validateMobileNo(result[i])){ 	   	  	        	
					$.msgBox({ 
						title:"<message:message code='alertMobNo' javaScriptEscape='true' /> <message:message code='productLevel02' javaScriptEscape='true' />",
						content:"<message:message code='pleaseEnterValidMobileNumber(s)' javaScriptEscape='true' />",
						type:"error", 
						afterClose:   function() { 
							document.getElementById('txtAlertMobNoL2').focus(); 
							}
					});
					return false;
					} 	            	
				}
			}
		$('#hiddenAlertMobNoL2').text("");      
		}
	if(!stringHasValue(document.getElementById('txtAlertEmailIDL2').value)){
		$.msgBox({
		    title:"<message:message code='alertEmailID' javaScriptEscape='true' /> <message:message code='productLevel02' javaScriptEscape='true' />",
		    content:"<message:message code='alertPleaseEnterValuefor' javaScriptEscape='true' /> <message:message code='alertEmailID' javaScriptEscape='true' />  <message:message code='productLevel02' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() {document.getElementById('txtAlertEmailIDL2').focus();}
		});
		return false;
	}
	if(stringHasValue(document.getElementById('txtAlertEmailIDL2').value)){
		var sEmail2 = $('#txtAlertEmailIDL2').val();
		var checkEmailCC = sEmail2.replace(/^[\;]+|[\;]+$/g, ""); 
		var seperator = ';';
		var result = checkEmailCC.split(seperator);  	      	   	      	     	
		for (var i = 0; i < result.length; i++) {  	        	  	            	            
			if (result[i] != '') {	  	  	  	  		
				$('#hiddenEmailId2').append(result[i]+";");     	  	  	  	  	  	          
				if(!validateEmailCC(result[i])){ 	   	  	        	
					$.msgBox({ 
						title:"<message:message code='alertEmailID' javaScriptEscape='true'/> <message:message code='productLevel02' javaScriptEscape='true'/>",
						content:"<message:message code='pleaseEnterValidE-MailId(s)' javaScriptEscape='true' />",
						type:"error", 
						afterClose:   function() { 
							document.getElementById('txtAlertEmailIDL2').focus(); 
							}
					});
					return false;
					} 	            	
				}
			}
		$('#hiddenEmailId2').text("");      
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
	if(!stringHasValue(document.getElementById('txtAlertMobNoL3').value)){
		$.msgBox({
		    title:"<message:message code='alertMobNo' javaScriptEscape='true' /> <message:message code='productLevel03' javaScriptEscape='true' />",
		    content:"<message:message code='alertPleaseEnterValuefor' javaScriptEscape='true' /> <message:message code='alertMobNo' javaScriptEscape='true' />  <message:message code='productLevel03' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() {document.getElementById('txtAlertMobNoL3').focus();}
		});
		return false;
	}
	if(stringHasValue(document.getElementById('txtAlertMobNoL3').value)){
		var sEmail1 = $('#txtAlertMobNoL3').val();
		var checkEmailCC = sEmail1.replace(/^[\;]+|[\;]+$/g, ""); 
		var seperator = ';';
		var result = checkEmailCC.split(seperator);  	      	   	      	     	
		for (var i = 0; i < result.length; i++) {
			if (result[i] != '') {
				$('#hiddenAlertMobNoL3').append(result[i]+";");
				if(result[i].length<10){
					$.msgBox({ 
						title:"<message:message code='alertMobNo' javaScriptEscape='true' /> <message:message code='productLevel03' javaScriptEscape='true' />",
					    content:"<message:message code='alertPleaseEnterValid' javaScriptEscape='true' /> <message:message code='alertMobNo' javaScriptEscape='true' />  <message:message code='productLevel03' javaScriptEscape='true' />",
						type:"error", 
						afterClose:   function() { 
							document.getElementById('txtAlertMobNoL3').focus(); 
							}
					});
					return false;
					}else if(result[i].length>10){
						$.msgBox({ 
							title:"<message:message code='alertMobNo' javaScriptEscape='true' /> <message:message code='productLevel03' javaScriptEscape='true' />",
						    content:"<message:message code='alertPleaseEnterValid' javaScriptEscape='true' /> <message:message code='alertMobNo' javaScriptEscape='true' />  <message:message code='productLevel03' javaScriptEscape='true' />",
							type:"error", 
							afterClose:   function() { 
								document.getElementById('txtAlertMobNoL3').focus(); 
								}
						});
						return false;
						}
				}else if (result[i] != '') {
				$('#hiddenAlertMobNoL3').append(result[i]+";");     	  	  	  	  	  	          
				if(!validateMobileNo(result[i])){ 	   	  	        	
					$.msgBox({ 
						title:"<message:message code='alertMobNo' javaScriptEscape='true' /> <message:message code='productLevel03' javaScriptEscape='true' />",
						content:"<message:message code='pleaseEnterValidMobileNumber(s)' javaScriptEscape='true' />",
						type:"error", 
						afterClose:   function() { 
							document.getElementById('txtAlertMobNoL3').focus(); 
							}
					});
					return false;
					} 	            	
				}
			}
		$('#hiddenAlertMobNoL3').text("");      
		}
	if(!stringHasValue(document.getElementById('txtAlertEmailIDL3').value)){
		$.msgBox({
		    title:"<message:message code='alertEmailID' javaScriptEscape='true' /> <message:message code='productLevel03' javaScriptEscape='true' />",
		    content:"<message:message code='alertPleaseEnterValuefor' javaScriptEscape='true' /> <message:message code='alertEmailID' javaScriptEscape='true' />  <message:message code='productLevel03' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() {document.getElementById('txtAlertEmailIDL3').focus();}
		});
		return false;
	}
	if(stringHasValue(document.getElementById('txtAlertEmailIDL3').value)){
		var sEmail3 = $('#txtAlertEmailIDL3').val();
		var checkEmailCC = sEmail3.replace(/^[\;]+|[\;]+$/g, ""); 
		var seperator = ';';
		var result = checkEmailCC.split(seperator);  	      	   	      	     	
		for (var i = 0; i < result.length; i++) {  	        	  	            	            
			if (result[i] != '') {	  	  	  	  		
				$('#hiddenEmailId3').append(result[i]+";");     	  	  	  	  	  	          
				if(!validateEmailCC(result[i])){ 	   	  	        	
					$.msgBox({ 
						title:"<message:message code='alertEmailID' javaScriptEscape='true'/> <message:message code='productLevel03' javaScriptEscape='true'/>",
						content:"<message:message code='pleaseEnterValidE-MailId(s)' javaScriptEscape='true' />",
						type:"error", 
						afterClose:   function() { 
							document.getElementById('txtAlertEmailIDL3').focus(); 
							}
					});
					return false;
					} 	            	
				}
			}
		$('#hiddenEmailId3').text("");      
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
	if(!stringHasValue(document.getElementById('txtEmailIdCompletion').value)){
		$.msgBox({
		    title:"<message:message code='emailIdCompletion' javaScriptEscape='true' />",
		    content:"<message:message code='alertPleaseEnterValuefor' javaScriptEscape='true' /> <message:message code='emailIdCompletion' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() {document.getElementById('txtEmailIdCompletion').focus();}
		});
		return false;
	}
	if(stringHasValue(document.getElementById('txtEmailIdCompletion').value)){
		var sEmail1 = $('#txtEmailIdCompletion').val();
		var checkEmailCC = sEmail1.replace(/^[\;]+|[\;]+$/g, ""); 
		var seperator = ';';
		var result = checkEmailCC.split(seperator);  	      	   	      	     	
		for (var i = 0; i < result.length; i++) {  	        	  	            	            
			if (result[i] != '') {	  	  	  	  		
				$('#hiddenEmailIdCompletion').append(result[i]+";");     	  	  	  	  	  	          
				if(!validateEmailCC(result[i])){ 	   	  	        	
					$.msgBox({ 
						title:"<message:message code='emailIdCompletion' javaScriptEscape='true'/>",
						content:"<message:message code='pleaseEnterValidE-MailId(s)' javaScriptEscape='true' />",
						type:"error", 
						afterClose:   function() { 
							document.getElementById('txtEmailIdCompletion').focus(); 
							}
					});
					return false;
					} 	            	
				}
			}
		$('#hiddenEmailIdCompletion').text("");      
		}
	if(!stringHasValue(document.getElementById('txtEmailIdFailed').value)){
		$.msgBox({
		    title:"<message:message code='emailIdFailed' javaScriptEscape='true' />",
		    content:"<message:message code='alertPleaseEnterValuefor' javaScriptEscape='true' /> <message:message code='emailIdFailed' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() {document.getElementById('txtEmailIdFailed').focus();}
		});
		return false;
	}
	if(stringHasValue(document.getElementById('txtEmailIdFailed').value)){
		var sEmail1 = $('#txtEmailIdFailed').val();
		var checkEmailCC = sEmail1.replace(/^[\;]+|[\;]+$/g, ""); 
		var seperator = ';';
		var result = checkEmailCC.split(seperator);  	      	   	      	     	
		for (var i = 0; i < result.length; i++) {  	        	  	            	            
			if (result[i] != '') {	  	  	  	  		
				$('#hiddenEmailIdFailed').append(result[i]+";");     	  	  	  	  	  	          
				if(!validateEmailCC(result[i])){ 	   	  	        	
					$.msgBox({ 
						title:"<message:message code='emailIdFailed' javaScriptEscape='true'/>",
						content:"<message:message code='pleaseEnterValidE-MailId(s)' javaScriptEscape='true' />",
						type:"error", 
						afterClose:   function() { 
							document.getElementById('txtEmailIdFailed').focus(); 
							}
					});
					return false;
					} 	            	
				}
			}
		$('#hiddenEmailIdFailed').text("");      
		}
	if(document.getElementById('lstDataAcquisitionsAlertControlStatus').value =='-1'){
		document.getElementById('lstDataAcquisitionsAlertControlStatus').value = '0';
		$('#lstDataAcquisitionsAlertControlStatus').trigger("liszt:updated");
	}
	return true;
}
function fnAdd(){
	if(fnValidate()){
		if(document.getElementById('lstDataAcquisitionsAlertControlStatus').value != 0){
			$.msgBox({
			    title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertAdditionofonlyactiverecordisallowed' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstDataAcquisitionsAlertControlStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstDataAcquisitionsAlertControlStatus').focus(); }
			});
			return;
		}
		fnSubmitForm("addDataAcquisitionsAlertControl.html","frmDataAcquisitionsAlertControl");
	}
}
function fnModify(){
	if(fnValidate()){
		if(dbStatus == 9 && document.getElementById('lstDataAcquisitionsAlertControlStatus').value == 9){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertCannotmodifyadeletedrecord' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstDataAcquisitionsAlertControlStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstDataAcquisitionsAlertControlStatus').focus(); }
			});			
			return false;
		}
		if(document.getElementById('lstRecordIndicator').value == 3){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertDeletePendingrecordscannotbemodified' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstDataAcquisitionsAlertControlStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstDataAcquisitionsAlertControlStatus').focus(); }
			});
			return false;
		}
		if(document.getElementById('lstDataAcquisitionsAlertControlStatus').value == 9){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertDeleteStatuscannotbesetthroughModifyoption' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstDataAcquisitionsAlertControlStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstDataAcquisitionsAlertControlStatus').focus(); }
			});
			return false;
		}
		if ((!(dbStatus == 0)) && (!(document.getElementById('lstDataAcquisitionsAlertControlStatus').value == 0))){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertModifyallowedonlyforActiveRecord' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstDataAcquisitionsAlertControlStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstDataAcquisitionsAlertControlStatus').focus(); }
			});
			return false;
		}
		if(document.getElementById('lstRecordIndicator').selectedItem && document.getElementById('lstRecordIndicator').value == 2 
				&& document.getElementById('lstDataAcquisitionsAlertControlStatus').selectedItem && (document.getElementById('lstDataAcquisitionsAlertControlStatus').value == 1 
						|| document.getElementById('lstDataAcquisitionsAlertControlStatus').value == 9 || document.getElementById('lstDataAcquisitionsAlertControlStatus').value == 2)){
			document.getElementById('lstDataAcquisitionsAlertControlStatus').focus();
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertOnlyactiverecordisallowedforAddPending' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstDataAcquisitionsAlertControlStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstDataAcquisitionsAlertControlStatus').focus(); }
			});
			return false;
		}
		if(document.getElementById('lstRecordIndicator').selectedItem && document.getElementById('lstRecordIndicator').value == -1 
				&& document.getElementById('lstDataAcquisitionsAlertControlStatus').value != 0){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertAdditionofonlyactiverecordisallowed' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstDataAcquisitionsAlertControlStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstDataAcquisitionsAlertControlStatus').focus(); }
			});
			return false;
		}
		fnSubmitForm("modifyDataAcquisitionsAlertControl.html","frmDataAcquisitionsAlertControl");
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
		fnSubmitForm("deleteDataAcquisitionsAlertControl.html","frmDataAcquisitionsAlertControl");
	}
}
function fnApprove(){
	if(fnValidate()){
		fnSubmitForm("approveDataAcquisitionsAlertControl.html","frmDataAcquisitionsAlertControl");
	}
}
function fnReject(){
	if(fnValidate()){
		fnSubmitForm("rejectDataAcquisitionsAlertControl.html","frmDataAcquisitionsAlertControl");
	}
}
function fnSubmitVT(){
	sessionStorage.removeItem("popup");
	var output=document.getElementById('lightcontent').innerHTML;
	sessionStorage.setItem("popup",output);
	fnSubmitForm("queryDataAcquisitionsAlertControl.html","frmDataAcquisitionsAlertControl");
}
function EmailccValidL1(){
	if(document.getElementById('txtAlertEmailIDL1').value != "" || document.getElementById('txtAlertEmailIDL1').value != null ){
		var sEmail1 = $('#txtAlertEmailIDL1').val();
		var checkEmailCC = sEmail1.replace(/^[\;]+|[\;]+$/g, ""); 
		var seperator = ';';
		var result = checkEmailCC.split(seperator);  	      	   	      	     	
		for (var i = 0; i < result.length; i++) {  	        	  	            	            
			if (result[i] != '') {	  	  	  	  		
				$('#hiddenEmailId1').append(result[i]+";");     	  	  	  	  	  	          
				if(!validateEmailCC(result[i])){ 	   	  	        	
					$.msgBox({ 
						title:"<message:message code='alertEmailID' javaScriptEscape='true'/> <message:message code='productLevel01' javaScriptEscape='true'/>",
						content:"<message:message code='pleaseEnterValidE-MailId(s)' javaScriptEscape='true' />",
						type:"error", 
						afterClose:   function() { 
							/* document.getElementById('txtAlertEmailIDL1').value = "";
							$('#hiddenEmailId1').text(""); */
							//document.getElementById('txtAlertEmailIDL1').focus(); 
							}
					});
					return false;
					} 	            	
				/* document.getElementById('txtAlertEmailIDL1').value = $('#hiddenEmailId1').text().replace(/^[\;]+|[\;]+$/g, ""); */      	        	  	             	  	            	  
				}
			}
		$('#hiddenEmailId1').text("");      
		}
	return true; 
	}  
function EmailccValidL2(){
	if(document.getElementById('txtAlertEmailIDL2').value != "" || document.getElementById('txtAlertEmailIDL2').value != null ){
		var sEmail2 = $('#txtAlertEmailIDL2').val();
		var checkEmailCC = sEmail2.replace(/^[\;]+|[\;]+$/g, ""); 
		var seperator = ';';
		var result = checkEmailCC.split(seperator);  	      	   	      	     	
		for (var i = 0; i < result.length; i++) {  	        	  	            	            
			if (result[i] != '') {	  	  	  	  		
				$('#hiddenEmailId2').append(result[i]+";");     	  	  	  	  	  	          
				if(!validateEmailCC(result[i])){ 	   	  	        	
					$.msgBox({ 
						title:"<message:message code='alertEmailID' javaScriptEscape='true'/> <message:message code='productLevel02' javaScriptEscape='true'/>",
						content:"<message:message code='pleaseEnterValidE-MailId(s)' javaScriptEscape='true' />",
						type:"error", 
						afterClose:   function() { 
							/* document.getElementById('txtAlertEmailIDL2').value = "";
							$('#hiddenEmailId2').text(""); */
							//document.getElementById('txtAlertEmailIDL2').focus(); 
							}
					});
					return false;
					} 	            	
				/* document.getElementById('txtAlertEmailIDL2').value = $('#hiddenEmailId2').text().replace(/^[\;]+|[\;]+$/g, ""); */      	        	  	             	  	            	  
				}
			}
		$('#hiddenEmailId2').text("");      
		}
	return true; 
	}
function EmailccValidL3(){
	if(document.getElementById('txtAlertEmailIDL3').value != "" || document.getElementById('txtAlertEmailIDL3').value != null ){
		var sEmail3 = $('#txtAlertEmailIDL3').val();
		var checkEmailCC = sEmail3.replace(/^[\;]+|[\;]+$/g, ""); 
		var seperator = ';';
		var result = checkEmailCC.split(seperator);  	      	   	      	     	
		for (var i = 0; i < result.length; i++) {  	        	  	            	            
			if (result[i] != '') {	  	  	  	  		
				$('#hiddenEmailId3').append(result[i]+";");     	  	  	  	  	  	          
				if(!validateEmailCC(result[i])){ 	   	  	        	
					$.msgBox({ 
						title:"<message:message code='alertEmailID' javaScriptEscape='true'/> <message:message code='productLevel03' javaScriptEscape='true'/>",
						content:"<message:message code='pleaseEnterValidE-MailId(s)' javaScriptEscape='true' />",
						type:"error", 
						afterClose:   function() { 
							/* document.getElementById('txtAlertEmailIDL3').value = "";
							$('#hiddenEmailId3').text(""); */
							//document.getElementById('txtAlertEmailIDL3').focus(); 
							}
					});
					return false;
					} 	            	
				/* document.getElementById('txtAlertEmailIDL3').value = $('#hiddenEmailId3').text().replace(/^[\;]+|[\;]+$/g, ""); */      	        	  	             	  	            	  
				}
			}
		$('#hiddenEmailId3').text("");      
		}
	return true; 
	}
function fnEmailIdCompletion(){
	if(document.getElementById('txtEmailIdCompletion').value != "" || document.getElementById('txtEmailIdCompletion').value != null ){
		var sEmail1 = $('#txtEmailIdCompletion').val();
		var checkEmailCC = sEmail1.replace(/^[\;]+|[\;]+$/g, ""); 
		var seperator = ';';
		var result = checkEmailCC.split(seperator);  	      	   	      	     	
		for (var i = 0; i < result.length; i++) {  	        	  	            	            
			if (result[i] != '') {	  	  	  	  		
				$('#hiddenEmailIdCompletion').append(result[i]+";");     	  	  	  	  	  	          
				if(!validateEmailCC(result[i])){ 	   	  	        	
					$.msgBox({ 
						title:"<message:message code='emailIdCompletion' javaScriptEscape='true'/>",
						content:"<message:message code='pleaseEnterValidE-MailId(s)' javaScriptEscape='true' />",
						type:"error", 
						afterClose:   function() { 
							/* document.getElementById('txtEmailIdCompletion').value = "";
							$('#hiddenEmailIdCompletion').text(""); */
							//document.getElementById('txtEmailIdCompletion').focus(); 
							}
					});
					return false;
					} 	            	
				/* document.getElementById('txtEmailIdCompletion').value = $('#hiddenEmailIdCompletion').text().replace(/^[\;]+|[\;]+$/g, "");  */     	        	  	             	  	            	  
				}
			}
		$('#hiddenEmailIdCompletion').text("");      
		}
	return true; 
	}	
function fnEmailIdFailed(){
	if(document.getElementById('txtEmailIdFailed').value != "" || document.getElementById('txtEmailIdFailed').value != null ){
		var sEmail1 = $('#txtEmailIdFailed').val();
		var checkEmailCC = sEmail1.replace(/^[\;]+|[\;]+$/g, ""); 
		var seperator = ';';
		var result = checkEmailCC.split(seperator);  	      	   	      	     	
		for (var i = 0; i < result.length; i++) {  	        	  	            	            
			if (result[i] != '') {	  	  	  	  		
				$('#hiddenEmailIdFailed').append(result[i]+";");     	  	  	  	  	  	          
				if(!validateEmailCC(result[i])){ 	   	  	        	
					$.msgBox({ 
						title:"<message:message code='emailIdFailed' javaScriptEscape='true'/>",
						content:"<message:message code='pleaseEnterValidE-MailId(s)' javaScriptEscape='true' />",
						type:"error", 
						afterClose:   function() { 
							/* document.getElementById('txtEmailIdFailed').value = "";
							$('#hiddenEmailIdFailed').text(""); */
							//document.getElementById('txtEmailIdFailed').focus(); 
							}
					});
					return false;
					} 	            	
				/* document.getElementById('txtEmailIdFailed').value = $('#hiddenEmailIdFailed').text().replace(/^[\;]+|[\;]+$/g, "");   */    	        	  	             	  	            	  
				}
			}
		$('#hiddenEmailIdFailed').text("");      
		}
	return true; 
	}
function fnCBEmailIdCompletion(){
	if(document.getElementById('txtCbEmailIds').value != "" || document.getElementById('txtCbEmailIds').value != null ){
		var sEmail1 = $('#txtCbEmailIds').val();
		var checkEmailCC = sEmail1.replace(/^[\;]+|[\;]+$/g, ""); 
		var seperator = ';';
		var result = checkEmailCC.split(seperator);  	      	   	      	     	
		for (var i = 0; i < result.length; i++) {  	        	  	            	            
			if (result[i] != '') {	  	  	  	  		
				$('#hiddenCbEmailIds').append(result[i]+";");     	  	  	  	  	  	          
				if(!validateEmailCC(result[i])){ 	   	  	        	
					$.msgBox({ 
						title:"<message:message code='cbEmailIds' javaScriptEscape='true'/>",
						content:"<message:message code='pleaseEnterValidE-MailId(s)' javaScriptEscape='true' />",
						type:"error", 
						afterClose:   function() { 
							/* document.getElementById('txtEmailIdCompletion').value = "";
							$('#hiddenEmailIdCompletion').text(""); */
							//document.getElementById('txtEmailIdCompletion').focus(); 
							}
					});
					return false;
					} 	            	
				/* document.getElementById('txtEmailIdCompletion').value = $('#hiddenEmailIdCompletion').text().replace(/^[\;]+|[\;]+$/g, "");  */     	        	  	             	  	            	  
				}
			}
		$('#hiddenCbEmailIds').text("");      
		}
	return true; 
	}	
function validateEmailCC(field) {
    var regex = /^[a-zA-Z0-9._-]+@[a-zA-Z0-9.-]+\.[a-zA-Z]{2,5}$/;
    return (regex.test(field)) ? true : false;
}

function blockNonNumbersLocal(e,vfield){ // Allow number and only one dot(.) -> Ex: 100.00
	try {
	    if (window.event) {
	        var charCode = e.keyCode;
	    }
	    else if (e) {
	        var charCode = e.which;
	    }
	    else { return true; }
	    if ((charCode > 47 && charCode < 58) || (charCode == 59)){
	    	var start = vfield.selectionStart,
	        end = vfield.selectionEnd;
	    	vfield.value = vfield.value.toUpperCase()
	    	vfield.setSelectionRange(start, end);
	        return true;
	    }
	    else{
	        return false;
		}
	}
	catch (err) {
	}
}
function isValidFieldName(e,vfield){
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
	if (((",").indexOf(keychar) > -1))
		return false;
	else
		return true;
} 
function fnMobValidate1(){
	if(document.getElementById('txtAlertMobNoL1').value != "" || document.getElementById('txtAlertMobNoL1').value != null ){
		var sEmail1 = $('#txtAlertMobNoL1').val();
		var checkEmailCC = sEmail1.replace(/^[\;]+|[\;]+$/g, ""); 
		var seperator = ';';
		var result = checkEmailCC.split(seperator);  	      	   	      	     	
		for (var i = 0; i < result.length; i++) {
			if (result[i] != '') {
				$('#hiddenAlertMobNoL1').append(result[i]+";");
				if(result[i].length<10){
					$.msgBox({ 
						title:"<message:message code='alertMobNo' javaScriptEscape='true' /> <message:message code='productLevel01' javaScriptEscape='true' />",
					    content:"<message:message code='alertPleaseEnterValid' javaScriptEscape='true' /> <message:message code='alertMobNo' javaScriptEscape='true' />  <message:message code='productLevel01' javaScriptEscape='true' />",
						type:"error", 
						afterClose:   function() { 
							/* document.getElementById('txtAlertMobNoL1').value = "";
							$('#hiddenAlertMobNoL1').text(""); */
							//document.getElementById('txtAlertMobNoL1').focus(); 
							}
					});
					return false;
					}else if(result[i].length>10){
						$.msgBox({ 
							title:"<message:message code='alertMobNo' javaScriptEscape='true' /> <message:message code='productLevel01' javaScriptEscape='true' />",
						    content:"<message:message code='alertPleaseEnterValid' javaScriptEscape='true' /> <message:message code='alertMobNo' javaScriptEscape='true' />  <message:message code='productLevel01' javaScriptEscape='true' />",
							type:"error", 
							afterClose:   function() { 
								/* document.getElementById('txtAlertMobNoL1').value = "";
								$('#hiddenAlertMobNoL1').text(""); */
								//document.getElementById('txtAlertMobNoL1').focus(); 
								}
						});
						return false;
						}
				/* document.getElementById('txtAlertMobNoL1').value = $('#hiddenAlertMobNoL1').text().replace(/^[\;]+|[\;]+$/g, ""); */
				}else if (result[i] != '') {
				$('#hiddenAlertMobNoL1').append(result[i]+";");     	  	  	  	  	  	          
				if(!validateMobileNo(result[i])){ 	   	  	        	
					$.msgBox({ 
						title:"<message:message code='alertMobNo' javaScriptEscape='true' /> <message:message code='productLevel01' javaScriptEscape='true' />",
						content:"<message:message code='pleaseEnterValidMobileNumber(s)' javaScriptEscape='true' />",
						type:"error", 
						afterClose:   function() { 
							/* document.getElementById('txtAlertMobNoL1').value = "";
							$('#hiddenAlertMobNoL1').text(""); */
							//document.getElementById('txtAlertMobNoL1').focus(); 
							}
					});
					return false;
					} 	            	
				/* document.getElementById('txtAlertMobNoL1').value = $('#hiddenAlertMobNoL1').text().replace(/^[\;]+|[\;]+$/g, "");  */     	        	  	             	  	            	  
				}
			}
		$('#hiddenAlertMobNoL1').text("");      
		}
	return true; 
	}

function fnMobValidate2(){
	if(document.getElementById('txtAlertMobNoL2').value != "" || document.getElementById('txtAlertMobNoL2').value != null ){
		var sEmail1 = $('#txtAlertMobNoL2').val();
		var checkEmailCC = sEmail1.replace(/^[\;]+|[\;]+$/g, ""); 
		var seperator = ';';
		var result = checkEmailCC.split(seperator);  	      	   	      	     	
		for (var i = 0; i < result.length; i++) {
			if (result[i] != '') {
				$('#hiddenAlertMobNoL2').append(result[i]+";");
				if(result[i].length<10){
					$.msgBox({ 
						title:"<message:message code='alertMobNo' javaScriptEscape='true' /> <message:message code='productLevel02' javaScriptEscape='true' />",
					    content:"<message:message code='alertPleaseEnterValid' javaScriptEscape='true' /> <message:message code='alertMobNo' javaScriptEscape='true' />  <message:message code='productLevel02' javaScriptEscape='true' />",
						type:"error", 
						afterClose:   function() { 
							/* document.getElementById('txtAlertMobNoL2').value = "";
							$('#hiddenAlertMobNoL2').text(""); */
							//document.getElementById('txtAlertMobNoL2').focus(); 
							}
					});
					return false;
					}else if(result[i].length>10){
						$.msgBox({ 
							title:"<message:message code='alertMobNo' javaScriptEscape='true' /> <message:message code='productLevel02' javaScriptEscape='true' />",
						    content:"<message:message code='alertPleaseEnterValid' javaScriptEscape='true' /> <message:message code='alertMobNo' javaScriptEscape='true' />  <message:message code='productLevel02' javaScriptEscape='true' />",
							type:"error", 
							afterClose:   function() { 
								/* document.getElementById('txtAlertMobNoL2').value = "";
								$('#hiddenAlertMobNoL2').text(""); */
								//document.getElementById('txtAlertMobNoL2').focus(); 
								}
						});
						return false;
						}
				/* document.getElementById('txtAlertMobNoL2').value = $('#hiddenAlertMobNoL2').text().replace(/^[\;]+|[\;]+$/g, ""); */      	        	  	             	  	            	  
				}else if (result[i] != '') {
				$('#hiddenAlertMobNoL2').append(result[i]+";");     	  	  	  	  	  	          
				if(!validateMobileNo(result[i])){ 	   	  	        	
					$.msgBox({ 
						title:"<message:message code='alertMobNo' javaScriptEscape='true' /> <message:message code='productLevel02' javaScriptEscape='true' />",
						content:"<message:message code='pleaseEnterValidMobileNumber(s)' javaScriptEscape='true' />",
						type:"error", 
						afterClose:   function() { 
							/* document.getElementById('txtAlertMobNoL2').value = "";
							$('#hiddenAlertMobNoL2').text(""); */
							//document.getElementById('txtAlertMobNoL2').focus(); 
							}
					});
					return false;
					} 	            	
				/* document.getElementById('txtAlertMobNoL2').value = $('#hiddenAlertMobNoL2').text().replace(/^[\;]+|[\;]+$/g, ""); */      	        	  	             	  	            	  
				}
			}
		$('#hiddenAlertMobNoL2').text("");      
		}
	return true; 
	}

function fnMobValidate3(){
	if(document.getElementById('txtAlertMobNoL3').value != "" || document.getElementById('txtAlertMobNoL3').value != null ){
		var sEmail1 = $('#txtAlertMobNoL3').val();
		var checkEmailCC = sEmail1.replace(/^[\;]+|[\;]+$/g, ""); 
		var seperator = ';';
		var result = checkEmailCC.split(seperator);  	      	   	      	     	
		for (var i = 0; i < result.length; i++) {
			if (result[i] != '') {
				$('#hiddenAlertMobNoL3').append(result[i]+";");
				if(result[i].length<10){
					$.msgBox({ 
						title:"<message:message code='alertMobNo' javaScriptEscape='true' /> <message:message code='productLevel03' javaScriptEscape='true' />",
					    content:"<message:message code='alertPleaseEnterValid' javaScriptEscape='true' /> <message:message code='alertMobNo' javaScriptEscape='true' />  <message:message code='productLevel03' javaScriptEscape='true' />",
						type:"error", 
						afterClose:   function() { 
							/* document.getElementById('txtAlertMobNoL3').value = "";
							$('#hiddenAlertMobNoL3').text(""); */
							//document.getElementById('txtAlertMobNoL3').focus(); 
							}
					});
					return false;
					}else if(result[i].length>10){
						$.msgBox({ 
							title:"<message:message code='alertMobNo' javaScriptEscape='true' /> <message:message code='productLevel03' javaScriptEscape='true' />",
						    content:"<message:message code='alertPleaseEnterValid' javaScriptEscape='true' /> <message:message code='alertMobNo' javaScriptEscape='true' />  <message:message code='productLevel03' javaScriptEscape='true' />",
							type:"error", 
							afterClose:   function() { 
								/* document.getElementById('txtAlertMobNoL3').value = "";
								$('#hiddenAlertMobNoL3').text(""); */
								//document.getElementById('txtAlertMobNoL3').focus(); 
								}
						});
						return false;
						}
				/* document.getElementById('txtAlertMobNoL3').value = $('#hiddenAlertMobNoL3').text().replace(/^[\;]+|[\;]+$/g, ""); */      	        	  	             	  	            	  
				}else if (result[i] != '') {
				$('#hiddenAlertMobNoL3').append(result[i]+";");     	  	  	  	  	  	          
				if(!validateMobileNo(result[i])){ 	   	  	        	
					$.msgBox({ 
						title:"<message:message code='alertMobNo' javaScriptEscape='true' /> <message:message code='productLevel03' javaScriptEscape='true' />",
						content:"<message:message code='pleaseEnterValidMobileNumber(s)' javaScriptEscape='true' />",
						type:"error", 
						afterClose:   function() { 
							/* document.getElementById('txtAlertMobNoL3').value = "";
							$('#hiddenAlertMobNoL3').text(""); */
							//document.getElementById('txtAlertMobNoL3').focus(); 
							}
					});
					return false;
					} 	            	
				/* document.getElementById('txtAlertMobNoL3').value = $('#hiddenAlertMobNoL3').text().replace(/^[\;]+|[\;]+$/g, ""); */      	        	  	             	  	            	  
				}
			}
		$('#hiddenAlertMobNoL3').text("");      
		}
	return true; 
	}
function validateMobileNo(field) {
    var regex = /^[0-9]{2,5}$/;
    return (regex.test(field)) ? true : false;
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
$(document).ready(function() {
	var cenH=$('#center').parent().height();
	var mvH=0;
	if($('#divMakerVerifierInner').length>0){
		mvH=$('#divMakerVerifierInner').height();
	}
	var dataH=cenH - mvH-20+"px";
	$('#mainDiv').css('height',dataH);

});
</script>

<div id="mainDiv">
<form action="post" name="frmDataAcquisitionsAlertControl" id="frmDataAcquisitionsAlertControl">
	<input type="hidden" id="popup" name="popup" />
	<input type="hidden" id="idPreviousActionType" name="previousActionType"/>
	<input type="hidden" name="dateCreation" value="<%=vObjMain.getDateCreation()%>"/>
	<input type="hidden" name="dateLastModified" value="<%=vObjMain.getDateLastModified()%>"/>
	<input type="hidden" name="maker" value="<%=vObjMain.getMaker()%>"/>
	<input type="hidden" name="verifier" value="<%=vObjMain.getVerifier()%>"/>
	<input type="hidden"  id="hidtxtadfendtime" value="<%=vObjMain.getAdfstarttime()%>"/>
	<input type="hidden" name="csrfPreventionSalt" id="txtCsrfPreventionSalt" value="<c:out value='${csrfPreventionSalt}'/>"/>
	<table border="0" id="tableID" width="100%" cellpadding="0" cellspacing="1">
		<tr>
			<td><message:message code="recordIndicator"/></td>
			<td>
				<select name="recordIndicator" id="lstRecordIndicator" style="width: 250px;" class='chosen-select'>
					<option selected value="-1"><message:message code="select" /></option>
					<%for (Ctr = 0; Ctr < arrListRecordIndicator.size(); Ctr++) {
						vObjNumTab = (NumSubTabVb) arrListRecordIndicator.get(Ctr);
						if (vObjMain.getRecordIndicator() == vObjNumTab.getNumSubTab()) {
					%>
					<option Selected value="<%=vObjNumTab.getNumSubTab()%>"><%=vObjNumTab.getDescription().trim()%></option>
					<%} else {%>
					<option value="<%=vObjNumTab.getNumSubTab()%>"><%=vObjNumTab.getDescription().trim()%></option>
					<%}}%>
				</select>
			</td>
			<td><message:message code="status"/></td>
			<td>
				<select name="acquControlstatus" id="lstDataAcquisitionsAlertControlStatus" style="width: 250px;" class='chosen-select'>
					<option value="-1"><message:message code="select" /></option>
					<%for (Ctr = 0; Ctr < arrListErrorStatus.size(); Ctr++) {
						vObjNumTab = (NumSubTabVb) arrListErrorStatus.get(Ctr);
						if (vObjMain.getAcquControlstatus() == vObjNumTab.getNumSubTab()) {
					%>
					<option Selected value="<%=vObjNumTab.getNumSubTab()%>"><%=vObjNumTab.getDescription().trim()%></option>
					<%} else {%>
					<option value="<%=vObjNumTab.getNumSubTab()%>"><%=vObjNumTab.getDescription().trim()%></option>
					<%}}%>
				</select>
				</td>
		</tr>
<%-- 		<tr>
			<td id="tdID"><message:message code="leBook"/>&nbsp;<span style="color:red;">*</span></td>
			<td id="tdID">
				<input class=" x-form-text x-form-field" type="hidden" readonly autocomplete="off" name="country" style="width: 243px; text-transform: uppercase" 
	   			maxlength="2" id="txtCountry" value="<%=defCountry%>" onkeyup="return fnEnterOnlyAlpha(event,this);" onkeypress="return fnEnterOnlyAlpha(event,this);" 
   				onBlur="fnEnterOnlyAlpha(event, this);">
   				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="leBook" style="width: 243px;"
   				maxlength="3" id="txtLeBook" value="<%=vObjMain.getLeBook()%>" onblur="return fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);">
   				<img src="images/nav_screen_23.png" class="magimg" style="cursor: pointer;"  onclick="fnCountryLeBook('txtCountry', 'txtLeBook', '', '<message:message code='stakeHolder' />')"/>
  			</td>
  		</tr> --%>
		<tr>
			<td nowrap id="tdID"><message:message code="country" />&nbsp;<span style="color:red;">*</span></td>
			 <td id="tdID">
				<input type="text" style="width: 243px;text-transform: uppercase" autocomplete="off" size="25" 
				onblur="fnEnterOnlyAlpha(event, this);fnClearCountry()" onkeypress="fnEnterOnlyAlpha(event, this);" 
				maxlength="2" value="<%=vObjMain.getCountry()%>" id="txtCountry" name="country" class=" x-form-text x-form-field">
				<img src="resources/themes/images/nav_screen_23.png" id="imgCountry" class="magimg" onclick="fnCountryLeBook('txtCountry', 'txtLeBook', '', '<message:message code='countryLEBook' />')"/>
	
			</td>
			<td nowrap id="tdID"><message:message code="leBook" />&nbsp;<span style="color:red;">*</span></td>
			 <td id="tdID">
				<input type="text" style="width: 243px;text-transform: uppercase" autocomplete="off" size="25" 
				onblur="fnOnlyInt(event, this);" onkeypress="fnOnlyInt(event, this);" 
				maxlength="2" value="<%=vObjMain.getLeBook()%>" id="txtLeBook" name="leBook" class=" x-form-text x-form-field">
				<img src="resources/themes/images/nav_screen_23.png" id="imgLeBook" class="magimg" onclick="fnCountryLeBook('txtCountry', 'txtLeBook', '', '<message:message code='countryLEBook' />')"/>
			</td>
		</tr>  		
		<tr>
			<td id="tdID" nowrap> <message:message code='processFrequency'/>&nbsp;<span style="color:red;">*</span></td>
			<td id="tdID">
				<select name="processFrequency" id="lstProcessFrequency" style="width: 250px;" class='chosen-select'>
					<option value="-1"><message:message code="select" /></option>
					<%for (Ctr = 0; Ctr < processfrequencyArrayC.size(); Ctr++) {
						vObjAlphaTab = (AlphaSubTabVb) processfrequencyArrayC.get(Ctr);
						if (vObjMain.getProcessFrequency().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){
					%>
					<option Selected value="<%=vObjAlphaTab.getAlphaSubTab()%>"><%=vObjAlphaTab.getDescription().trim()%></option>
					<%} else {%>
					<option value="<%=vObjAlphaTab.getAlphaSubTab()%>"><%=vObjAlphaTab.getDescription().trim()%></option>
					<%}}%>
				</select>
			</td>
			<td nowrap><message:message code="acquisitionProcessType" />&nbsp;<span style="color:red;">*</span></td>
			<td id="tdID">
				<select class='chosen-select' name="acquisitionProcessType" id="lstAcquisitionProcessType" style="width: 250px;">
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
			<td nowrap id="tdID"><message:message code="majorBuild" />&nbsp;<span style="color:red;">*</span></td>
			 <td id="tdID">
				<input type="text" style="width: 243px;text-transform: uppercase" autocomplete="off" size="25"  oninput="this.value=this.value.toUpperCase()"
				onblur="fnEnterOnlyAlpha(event, this);" onkeypress="fnEnterOnlyAlpha(event, this);" 
				maxlength="20" value="<%=vObjMain.getMajorBuild()%>" id="txtMajorBuild" name="majorBuild" class=" x-form-text x-form-field">
			</td>			
		</tr>
	</table>
	
   <div style="margin:10px auto;"></div>
 	<table class="display dataTable no-footer" id="gridtableID" style="width:82%; margin:0px auto;">
            <thead>
                <tr>
			        <th style="width:10%" class="ui-state-default" nowrap> <message:message code="alert" /> </th>
			        <th style="width:10%" class="ui-state-default" nowrap> <message:message code="productLevel01" /> </th>
			        <th style="width:10%" class="ui-state-default" nowrap> <message:message code="productLevel02" /> </th>
			        <th style="width:10%" class="ui-state-default" nowrap> <message:message code="productLevel03" /> </th>
	            </tr>
            </thead>
			<tbody>
			  <tr class="row1">
				<td  class="rgt" nowrap style="padding-left:5px;"><message:message code="timeSlot"/></td>
				<td  class="rgt">
				 <select  name="timeslotDay1" id="txtTimeslotDay1" style="width:120px;" class='chosen-select'>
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
 					<%-- <input type="text" style="width:120px;height:20px;margin-top:-19px;cursor: pointer;" autocomplete="off" size="25" maxlength="10" 
					<%if(vObjMain.getTimeSlotL1().length()>7){ String[] tempdate=vObjMain.getTimeSlotL1().split("-");%> value="<%=tempdate[1]%>" <%}else{%> value="<%=vObjMain.getTimeSlotL1()%>" <%}%> 
					id="txtTimeSlotL1" onmouseover="fnTimePick(this,0)" name="timeSlotL1" class=" x-form-text x-form-field"> --%>				 			
					<input type="text" style="width:120px;height:20px;margin-top:-19px;cursor: pointer;" autocomplete="off" size="25" maxlength="10" 
					value="<%=vObjMain.getTimeSlotL1()%>" id="txtTimeSlotL1" onmouseover="fnTimePick(this,0)" name="timeSlotL1" class=" x-form-text x-form-field">					
	 			</td>
				<td  class="rgt" >
				<select  name="timeslotDay2" id="txtTimeslotDay2" style="width:120px;" class='chosen-select'>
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
					<%-- <input type="text" style="width:120px;height:20px;margin-top:-19px;cursor: pointer;" autocomplete="off" size="25" maxlength="10" 
					<%if(vObjMain.getTimeSlotL2().length()>7){ String[] tempdate=vObjMain.getTimeSlotL2().split("-");%> value="<%=tempdate[1]%>" <%}else{%> value="<%=vObjMain.getTimeSlotL2()%>" <%}%>
					id="txtTimeSlotL2" onmouseover="fnTimePick(this,1)" name="timeSlotL2" class=" x-form-text x-form-field"> --%> 
					<input type="text" style="width:120px;height:20px;margin-top:-19px;cursor: pointer;" autocomplete="off" size="25" maxlength="10" 
					value="<%=vObjMain.getTimeSlotL2()%>" id="txtTimeSlotL2" onmouseover="fnTimePick(this,0)" name="timeSlotL2" class=" x-form-text x-form-field">					
				</td>
				<td  class="rgt">
				<select  name="timeslotDay3" id="txtTimeslotDay3" style="width:120px;" class='chosen-select'>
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
<%-- 					<input type="text" style="width:120px;height:20px;margin-top:-19px;cursor: pointer;" autocomplete="off" size="25" maxlength="10" 
					<%if(vObjMain.getTimeSlotL3().length()>7){ String[] tempdate=vObjMain.getTimeSlotL3().split("-");%> value="<%=tempdate[1]%>" <%}else{%> value="<%=vObjMain.getTimeSlotL3()%>" <%}%>
					id="txtTimeSlotL3" onmouseover="fnTimePick(this,2)" name="timeSlotL3" class=" x-form-text x-form-field"> --%>
					<input type="text" style="width:120px;height:20px;margin-top:-19px;cursor: pointer;" autocomplete="off" size="25" maxlength="10" 
					value="<%=vObjMain.getTimeSlotL3()%>" id="txtTimeSlotL3" onmouseover="fnTimePick(this,0)" name="timeSlotL3" class=" x-form-text x-form-field">					
				</td>
			 </tr>
			<tr class="row2">
				<td width="100" class="rgt" nowrap style="padding-left:5px;"> <message:message code="alertMobNo" /></td>
				<td width="100" class="rgt">
					<input type="text" style="width: 280px;cursor: pointer;" autocomplete="off" size="25" onblur="fnMobValidate1()"
					maxlength="200" value="<%=vObjMain.getAlertMobNoL1()%>" id="txtAlertMobNoL1" name="alertMobNoL1" 
					onkeypress="return blockNonNumbersLocal(event, this);"
					onKeyUp="blockNonNumbersLocal(event, this);" maxlength="10" class=" x-form-text x-form-field">
					<input class=" x-form-text x-form-field" type="hidden" readonly autocomplete="off" style="width:96.8%;" id="hiddenAlertMobNoL1" name="hiddenAlertMobNoL1">				 			
	 			</td>
				<td width="100" class="rgt">
					<input type="text" style="width: 280px;cursor: pointer;" autocomplete="off" size="25" onblur="fnMobValidate2()"
					maxlength="200" value="<%=vObjMain.getAlertMobNoL2()%>" id="txtAlertMobNoL2" name="alertMobNoL2" 
					onkeypress="return blockNonNumbersLocal(event, this);"
					onKeyUp="blockNonNumbersLocal(event, this);" maxlength="10" class=" x-form-text x-form-field"> 
					<input class=" x-form-text x-form-field" type="hidden" readonly autocomplete="off" style="width:96.8%;" id="hiddenAlertMobNoL2" name="hiddenAlertMobNoL2">
				</td>
				<td width="100" class="rgt">
					<input type="text" style="width: 280px;cursor: pointer;" autocomplete="off" size="25" onblur="fnMobValidate3()"
					maxlength="200" value="<%=vObjMain.getAlertMobNoL3()%>" id="txtAlertMobNoL3" name="alertMobNoL3" 
					onkeypress="return blockNonNumbersLocal(event, this);"
					onKeyUp="blockNonNumbersLocal(event, this);" maxlength="10" class=" x-form-text x-form-field">
					<input class=" x-form-text x-form-field" type="hidden" readonly autocomplete="off" style="width:96.8%;" id="hiddenAlertMobNoL3" name="hiddenAlertMobNoL3">
				</td>
			 </tr>
			<tr class="row1">
				<td width="100" class="rgt" nowrap style="padding-left:5px;"><message:message code="alertEmailID"/></td>
				<td width="100" class="rgt">
					<input type="text" style="width: 280px;cursor: pointer;" autocomplete="off" size="25" onblur="EmailccValidL1()"
					onkeypress="return isValidFieldName(event,this)" onkeyup="return isValidFieldName(event,this)"
					maxlength="2000" value="<%=vObjMain.getAlertEmailIDL1()%>" id="txtAlertEmailIDL1" name="alertEmailIDL1" class=" x-form-text x-form-field">
					<input class=" x-form-text x-form-field" type="hidden" readonly autocomplete="off" style="width:96.8%;" id="hiddenEmailId1" name="hiddenEmailId1">			 			
	 			</td>
				<td width="100" class="rgt">
					<input type="text" style="width: 280px;cursor: pointer;" autocomplete="off" size="25" onblur="EmailccValidL2()"
					onkeypress="return isValidFieldName(event,this)" onkeyup="return isValidFieldName(event,this)"
					maxlength="2000" value="<%=vObjMain.getAlertEmailIDL2()%>" id="txtAlertEmailIDL2" name="alertEmailIDL2" class=" x-form-text x-form-field">
					<input class=" x-form-text x-form-field" type="hidden" readonly autocomplete="off" style="width:96.8%;" id="hiddenEmailId2" name="hiddenEmailId2"> 
				</td>
				<td width="100" class="rgt">
					<input type="text" style="width: 280px;cursor: pointer;" autocomplete="off" size="25" onblur="EmailccValidL3()"
					onkeypress="return isValidFieldName(event,this)" onkeyup="return isValidFieldName(event,this)"
					maxlength="2000" value="<%=vObjMain.getAlertEmailIDL3()%>" id="txtAlertEmailIDL3" name="alertEmailIDL3" class=" x-form-text x-form-field">
					<input class=" x-form-text x-form-field" type="hidden" readonly autocomplete="off" style="width:96.8%;" id="hiddenEmailId3" name="hiddenEmailId3"> 
				</td>
			 </tr>
			</tbody>
		</table>
	
	<table border="0" id="tableID" width="47%" cellpadding="0" cellspacing="1"> 
		<tr>
			<td id="tdID" nowrap> <message:message code="autoAuthTime" /> <message:message code="alertHHMM" /></td>
			<td id="tdID">
			<select  name="autoAuthorizationDay" id="txtAutoAuthorizationDay" style="width:178px;" class='chosen-select'>
					<option value="-1"><message:message code="select" /></option>
<%-- 				<% for (Ctr = 0; Ctr <= 30; Ctr++){
						String cc="";
						String sel="";
						if(ValidationUtil.isValid(vObjMain.getAutoAuthorizationDay())){
							int t=Ctr;
							if("1".equalsIgnoreCase(vObjMain.getAutoAuthorizationDay())){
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
						  	int c=Integer.parseInt(vObjMain.getAutoAuthorizationDay())-1;
						  	if(Ctr==c){sel ="Selected";}
					%>
						<option <%=sel%> value = "CBD<%=cc%>">CBD<%=cc%></option>
					<%}else{
						  	if(Ctr==0){ cc="";}else{  cc=" + "+Ctr+"";}
					 %>
						<option value = "CBD<%=cc%>">CBD<%=cc%></option>
					<%}}%> --%>
					<%for (Ctr = 0; Ctr < cbdArrayList.size(); Ctr++) {
						vObjAlphaTab = (AlphaSubTabVb) cbdArrayList.get(Ctr);
						if (vObjMain.getAutoAuthorizationDay().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){
					%>
						<option Selected value="<%=vObjAlphaTab.getAlphaSubTab()%>"><%=vObjAlphaTab.getDescription().trim()%></option>
					<%} else {%>
						<option value="<%=vObjAlphaTab.getAlphaSubTab()%>"><%=vObjAlphaTab.getDescription().trim()%></option>
					<%}}%>
				 </select>
<%-- 			<input class=" x-form-text x-form-field" onmouseover="fnTimePick(this,3)" name="autoAuthorizationTime" id="txtAutoAuthorizationTime" type="text" autocomplete="off" style="width:191px;height:20px;margin-top:-19px;cursor: pointer;"
			<%if(vObjMain.getAutoAuthorizationTime().length()>7){ String[] tempdate=vObjMain.getAutoAuthorizationTime().split("-");%> value="<%=tempdate[1]%>" <%}else{%> value="<%=vObjMain.getAutoAuthorizationTime()%>" <%}%>
			size=80 maxlength=100> --%> 
		<input type="text" style="width:120px;height:20px;margin-top:-19px;cursor: pointer;" autocomplete="off" size="25" maxlength="10" 
				value="<%=vObjMain.getAutoAuthorizationTime()%>" id="txtAutoAuthorizationTime" onmouseover="fnTimePick(this,0)" name="autoAuthorizationTime" class=" x-form-text x-form-field">
			</td>
		</tr> 
		<tr>
			<td id="tdID" nowrap> <message:message code="emailIdCompletion" /> </td>
			<td id="tdID">
				<input class=" x-form-text x-form-field" onblur="fnEmailIdCompletion()" onkeypress="return isValidFieldName(event,this)" onkeyup="return isValidFieldName(event,this)" name="emailIdCompletion" id="txtEmailIdCompletion" type="text" autocomplete="off" style="width: 372px;" 	value="<%=vObjMain.getEmailIdCompletion()%>" size=80 maxlength=2000>
				<input class=" x-form-text x-form-field" type="hidden" readonly autocomplete="off" style="width:96.8%;" id="hiddenEmailIdCompletion" name="hiddenEmailIdCompletion">
			</td>
		</tr> 
		<tr>
			<td id="tdID" nowrap>  <message:message code="emailIdFailed" /> </td>
			<td id="tdID">
				<input class=" x-form-text x-form-field" onblur="fnEmailIdFailed()" onkeypress="return isValidFieldName(event,this)" onkeyup="return isValidFieldName(event,this)" name="emailIdFailed" id="txtEmailIdFailed" type="text" autocomplete="off" style="width: 372px;" value="<%=vObjMain.getEmailIdFailed()%>" size=80 maxlength=2000>
				<input class=" x-form-text x-form-field" type="hidden" readonly autocomplete="off" style="width:96.8%;" id="hiddenEmailIdFailed" name="hiddenEmailIdFailed">
			</td>
		</tr> 
		 <tr>
		  <td nowrap id="tdID"><message:message code="starttime" /></td>
			 <td id="tdID">
			 	<select  name="adfStartDay" id="txtAdfStartDay" style="width:178px;" class='chosen-select'>
					<option value="-1"><message:message code="select" /></option>
					 <%-- <% for (Ctr = 0; Ctr <= 30; Ctr++){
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
					<%for (Ctr = 0; Ctr < cbdArrayList.size(); Ctr++) {
						vObjAlphaTab = (AlphaSubTabVb) cbdArrayList.get(Ctr);
						if (vObjMain.getAdfStartDay().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){
					%>
						<option Selected value="<%=vObjAlphaTab.getAlphaSubTab()%>"><%=vObjAlphaTab.getDescription().trim()%></option>
					<%} else {%>
						<option value="<%=vObjAlphaTab.getAlphaSubTab()%>"><%=vObjAlphaTab.getDescription().trim()%></option>
					<%}}%>
				 </select>
				<%-- <input type="text" style="width: 191px;text-transform: uppercase;margin-top: -18px;height: 20px !important;" autocomplete="off" 
				size="25" value = "<%="".equalsIgnoreCase(vObjMain.getAdfstarttime()) || vObjMain.getAdfstarttime()==null ?"":vObjMain.getAdfstarttime()%>"
				maxlength="7" id="txtADFStartTime" name="adfstarttime" onmouseover="fnTimePick(this,0)" class=" x-form-text x-form-field"> --%>
		<input type="text" style="width:120px;height:20px;margin-top:-19px;cursor: pointer;" autocomplete="off" size="25" maxlength="10" 
				value="<%=vObjMain.getAdfstarttime()%>" id="txtADFStartTime" onmouseover="fnTimePick(this,0)" name="adfstarttime" class=" x-form-text x-form-field">				
			</td>
		</tr>
		<tr>
			<td nowrap id="tdID"><message:message code="endtime" /></td>
			 <td id="tdID">
				 <select  name="adfEndDay" id="txtAdfEndDay" style="width:178px;" class='chosen-select'>
					<option value="-1"><message:message code="select" /></option>
				     <%-- <% for (Ctr = 0; Ctr <= 30; Ctr++){
						String cc="";
						String sel="";
						if(ValidationUtil.isValid(vObjMain.getAdfEndDay())){
							int t=Ctr;
							if("1".equalsIgnoreCase(vObjMain.getAdfEndDay())){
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
						  	int c=Integer.parseInt(vObjMain.getAdfEndDay())-1;
						  	if(Ctr==c){sel ="Selected";}
					%>
						<option <%=sel%> value = "CBD<%=cc%>">CBD<%=cc%></option>
					<%}else{
						  	if(Ctr==0){ cc="";}else{  cc=" + "+Ctr+"";}
					 %>
						<option value = "CBD<%=cc%>">CBD<%=cc%></option>
					<%}}%> --%>
					<%for (Ctr = 0; Ctr < cbdArrayList.size(); Ctr++) {
						vObjAlphaTab = (AlphaSubTabVb) cbdArrayList.get(Ctr);
						if (vObjMain.getAdfEndDay().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){
					%>
						<option Selected value="<%=vObjAlphaTab.getAlphaSubTab()%>"><%=vObjAlphaTab.getDescription().trim()%></option>
					<%} else {%>
						<option value="<%=vObjAlphaTab.getAlphaSubTab()%>"><%=vObjAlphaTab.getDescription().trim()%></option>
					<%}}%>					
				  </select>
<%-- 			 	<input type="text" style="width: 191px;text-transform: uppercase;margin-top: -18px;height: 20px !important;" autocomplete="off" 
				size="25" value = "<%="".equalsIgnoreCase(vObjMain.getAdfendtime()) || vObjMain.getAdfendtime()==null ?"":vObjMain.getAdfendtime()%>"
				maxlength="7" id="txtAdfendtime" name="adfendtime" onmouseover="fnTimePick(this,1)" class=" x-form-text x-form-field"> --%>
				<input type="text" style="width:120px;height:20px;margin-top:-19px;cursor: pointer;" autocomplete="off" size="25" maxlength="10" 
				value="<%=vObjMain.getAdfendtime()%>" id="txtAdfendtime" onmouseover="fnTimePick(this,0)" name="adfendtime" class=" x-form-text x-form-field">
			</td>
		</tr>
		<%-- <tr>
		<td nowrap id="tdID"><message:message code="UploadStartTime" /></td>
			 <td id="tdID">
			  <select  name="uploadStartDay" id="txtUploadStartDay" style="width:178px;" class='chosen-select'>
				<option value="-1"><message:message code="select" /></option>
					 <% for (Ctr = 0; Ctr <= 30; Ctr++){
						String cc="";
						String sel="";
						if(ValidationUtil.isValid(vObjMain.getUploadStartDay())){
							int t=Ctr;
							if("1".equalsIgnoreCase(vObjMain.getUploadStartDay())){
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
						  	int c=Integer.parseInt(vObjMain.getUploadStartDay())-1;
						  	if(Ctr==c){sel ="Selected";}
					%>
						<option <%=sel%> value = "CBD<%=cc%>">CBD<%=cc%></option>
					<%}else{
						  	if(Ctr==0){ cc="";}else{  cc=" + "+Ctr+"";}
					 %>
						<option value = "CBD<%=cc%>">CBD<%=cc%></option>
					<%}}%> 
					<%for (Ctr = 0; Ctr < cbdArrayList.size(); Ctr++) {
						vObjAlphaTab = (AlphaSubTabVb) cbdArrayList.get(Ctr);
						if (vObjMain.getUploadStartDay().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){
					%>
						<option Selected value="<%=vObjAlphaTab.getAlphaSubTab()%>"><%=vObjAlphaTab.getDescription().trim()%></option>
					<%} else {%>
						<option value="<%=vObjAlphaTab.getAlphaSubTab()%>"><%=vObjAlphaTab.getDescription().trim()%></option>
					<%}}%>
				  </select>
			 	 <input type="text" style="width: 191px;text-transform: uppercase;margin-top: -18px;" autocomplete="off" 
				size="25" value = "<%="".equalsIgnoreCase(vObjMain.getNonadfstarttime()) || vObjMain.getNonadfstarttime()==null ?"":vObjMain.getNonadfstarttime()%>"
				maxlength="7" id="txtUploadStartTime" name="nonadfstarttime" onmouseover="fnTimePick(this,2)" class=" x-form-text x-form-field"> 
				<input type="text" style="width:120px;height:20px;margin-top:-19px;cursor: pointer;" autocomplete="off" size="25" maxlength="10" 
				value="<%=vObjMain.getNonadfstarttime()%>" id="txtUploadStartTime" onmouseover="fnTimePick(this,0)" name="nonadfstarttime" class=" x-form-text x-form-field">
			</td> 
		</tr>--%>
		
	<%--	<tr>
		<td nowrap id="tdID"><message:message code="UploadEndTime" /></td>
			 <td id="tdID">
			 <select  name="uploadEndDay" id="txtUploadEndDay" style="width:178px;" class='chosen-select'>
					<option value="-1"><message:message code="select" /></option>
							<% for (Ctr = 0; Ctr <= 30; Ctr++){
							String cc="";
							String sel="";
							if(ValidationUtil.isValid(vObjMain.getUploadEndDay())){
								int t=Ctr;
								if("1".equalsIgnoreCase(vObjMain.getUploadEndDay())){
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
							  	int c=Integer.parseInt(vObjMain.getUploadEndDay())-1;
							  	if(Ctr==c){sel ="Selected";}
						%>
							<option <%=sel%> value = "CBD<%=cc%>">CBD<%=cc%></option>
						<%}else{
							  	if(Ctr==0){ cc="";}else{  cc=" + "+Ctr+"";}
						 %>
							<option value = "CBD<%=cc%>">CBD<%=cc%></option>
						<%}}%>
					<%for (Ctr = 0; Ctr < cbdArrayList.size(); Ctr++) {
						vObjAlphaTab = (AlphaSubTabVb) cbdArrayList.get(Ctr);
						if (vObjMain.getUploadEndDay().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){
					%>
						<option Selected value="<%=vObjAlphaTab.getAlphaSubTab()%>"><%=vObjAlphaTab.getDescription().trim()%></option>
					<%} else {%>
						<option value="<%=vObjAlphaTab.getAlphaSubTab()%>"><%=vObjAlphaTab.getDescription().trim()%></option>
					<%}}%>
						
				  </select>
				 <input type="text" style="width: 191px;;text-transform: uppercase;margin-top: -18px;height: 20px !important;" autocomplete="off" 
				size="25" value = "<%="".equalsIgnoreCase(vObjMain.getNonadfendtime()) || vObjMain.getNonadfendtime()==null ?"":vObjMain.getNonadfendtime()%>"
				maxlength="7" id="txtUploadEndTime" name="nonadfendtime" onmouseover="fnTimePick(this,3)" class=" x-form-text x-form-field"> 
				<input type="text" style="width:120px;height:20px;margin-top:-19px;cursor: pointer;" autocomplete="off" size="25" maxlength="10" 
				value="<%=vObjMain.getNonadfendtime()%>" id="txtUploadEndTime" onmouseover="fnTimePick(this,0)" name="nonadfendtime" class=" x-form-text x-form-field">				
			</td>
		</tr> --%>
		<tr>
			<td id="tdID" nowrap> <message:message code="cbEmailIds" /> </td>
			<td id="tdID">
				<input class=" x-form-text x-form-field" onblur="fnCBEmailIdCompletion()" onkeypress="return isValidFieldName(event,this)" onkeyup="return isValidFieldName(event,this)" name="cbEmailIds" id="txtCbEmailIds" type="text" autocomplete="off" style="width: 372px;" 	value="<%="".equalsIgnoreCase(vObjMain.getCbEmailIds()) || vObjMain.getCbEmailIds()==null ?"":vObjMain.getCbEmailIds()%>" size=80 maxlength=2000>
				<input class=" x-form-text x-form-field" type="hidden" readonly autocomplete="off" style="width:96.8%;" id="hiddenCbEmailIds" name="hiddenCbEmailIds">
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
				var limit = document.frmDataAcquisitionsAlertControl.elements.length;
				for (i = 0; i < limit; i++) {
					document.frmDataAcquisitionsAlertControl.elements[i].disabled = true;
				}
		</script>
	<%}}%>
	<% if(!"Clear".equalsIgnoreCase(actionType) && ("S".equalsIgnoreCase(strSeverity))){%>
	<script language="JavaScript">
		disableKeyFields(true);
	</script>
	<%}%>
    <script type="text/javascript">
		$(function() {
			fnUpdateRestrication();
			$('#txtDateLastBackup').datepick();
			document.getElementById('idPreviousActionType').value = actionType;
		});
	</script>
	
	
<div id="lightcontentreview" class="white_overlaycontentreview">
	<div class="wowwindow-controlbar">
		<div onclick="lightclosereview();" title="<message:message code="clickToClose"/>" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
		<span class="wowwindow-title"><message:message code="review" /></span>
	</div>
	<div class="slidingDivreview" style="display: block; background-color: #000; height: 500px; width: 560px;">
	</div>
</div>
<div id="fadecontentreview" class="black_overlaycontentreview"></div>

<div id="lightcontent" style="width: 785px" class="white_overlaycontent">
	<div class="wowwindow-controlbar">
				<div onclick="lightclose();" title="<message:message code="clickToClose"/>"  style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
		<div id="show_hide" title="<message:message code="clickToMinimize"/>" style="margin-top:5px;cursor:pointer;" class="x-tool x-tool-toggle "></div>
		<span class="wowwindow-title"><message:message code="errorCodesQuery" /></span>
	</div>
	<div class="slidingDiv" style="display: block; background-color: #000; height: 500px; width: 760px !important;">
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
   .display > tbody > tr > td > .chosen-container{
 		width:50% !important;
	}
   
  .chosen-container-single .chosen-single{
  	    height: 22px;	
  	    line-height: 24px;
  }
  .chosen-container-single .chosen-single div b{
      margin-top: -4px !important;
	}
	#txtTimeSlotL1{
		background-image:url(images/Cron_Job.png);
		background-repeat: no-repeat; 
		background-position: 2px 3px;
		padding-left:27px;
	}
 	#txtTimeSlotL2{
  		background-image:url(images/Cron_Job.png);
  		background-repeat: no-repeat; 
  		background-position: 2px 3px;
  		padding-left:27px;
 	}
 	#txtTimeSlotL3{
  		background-image:url(images/Cron_Job.png);
  		background-repeat: no-repeat; 
  		background-position: 2px 3px;
  		padding-left:27px;
 	}	
  </style>
