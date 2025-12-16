<%@page import="com.vision.util.ValidationUtil"%>
<%@include file="taglib_includes.jsp" %>
<%@include file="MagnifierFunction.jsp"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@page import="com.vision.wb.DataAcqProcessContWb"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.vb.DataAcqProcessContVb"%>
<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<%@include file="StringUtils.jsp"%>
<script type="text/javascript" src="js/wickedpicker.js"></script>
<link rel="stylesheet" href="css/wickedpicker.css">
<%	/* JSP Variables Initialisation */
  	String actionType = "Clear";
  	String strMakerName       = "";
  	String strResult = "";
  	String strSeverity = "S";
  	int Ctr =0;
	String strVerifierName    = "";
	ExceptionCode exceptionCode = null;
	DataAcqProcessContVb dataAcqProcessCont = null;
	NumSubTabVb vObjNumTab   = null;
	AlphaSubTabVb vObjAlphaTab = null;
	ArrayList statusArrayC = null;
	ArrayList recordIArrayC = null;
	ArrayList templatenameArrayC = null;
	ArrayList acquisitionprocesstypeArrayC = null;
	ArrayList frequencyprocessArrayC = null;
	ArrayList acquisitionstatusArrayC = null;
	ArrayList connectivitytypeArrayC = null;
	ArrayList databasetypeArrayC = null;
	ArrayList sourcescripttypeArrayC = null;
	ArrayList integrityscripttypeArrayC = null;
	ArrayList manadatoryFlagArrayC = null;
	 String strDEFAULTCTRYLEBOOK   = "";
     String dateBusinessDate ="";
	HttpSession httpses = request.getSession();
	int queryPopupLength = -1;
	if(session.getAttribute("QueryPopupResult")!=null){
		String listResult =(String) session.getAttribute("QueryPopupResult");
		queryPopupLength = Integer.parseInt(listResult);
	}
	if(httpses.getAttribute("pageLoadValues") != null){
		List list = (ArrayList)httpses.getAttribute("pageLoadValues");
		if (list != null && list.size()>0){
			statusArrayC = (ArrayList) list.get(0);
			recordIArrayC = (ArrayList) list.get(1);
			templatenameArrayC = (ArrayList) list.get(2);
			acquisitionprocesstypeArrayC = (ArrayList) list.get(3);
			frequencyprocessArrayC = (ArrayList) list.get(4);
			acquisitionstatusArrayC = (ArrayList) list.get(5);
		    connectivitytypeArrayC= (ArrayList) list.get(6);
			databasetypeArrayC= (ArrayList) list.get(7);
			sourcescripttypeArrayC= (ArrayList) list.get(8);
			integrityscripttypeArrayC= (ArrayList) list.get(10);
			manadatoryFlagArrayC =(ArrayList) list.get(11);
		}		
	}
	
	if("Clear".equalsIgnoreCase(actionType)){
		dataAcqProcessCont = new DataAcqProcessContVb();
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
		dataAcqProcessCont = (DataAcqProcessContVb)exceptionCode.getOtherInfo();
		actionType = exceptionCode.getActionType();
	}
	if(request.getAttribute("QueryResults") != null){
		List queryList = (ArrayList)request.getAttribute("QueryResults");
		actionType = (String)queryList.get(0);
		exceptionCode = (ExceptionCode)queryList.get(1);
		dataAcqProcessCont = (DataAcqProcessContVb)exceptionCode.getOtherInfo();
		if(exceptionCode.getErrorCode()==16){
			strSeverity = "F";
			strResult = exceptionCode.getErrorMsg();
		}
	}
	String popup  ="";
    if(httpses.getAttribute("dateFmtADF_DDMONYYYY") != null){
       dateBusinessDate = (String)session.getAttribute("dateFmtADF_DDMONYYYY");
   }
  String stProcesssequence = dataAcqProcessCont.getProcesssequence() == 0 ? "" : dataAcqProcessCont.getProcesssequence()+"";
  String stRecordsfetchedcount = dataAcqProcessCont.getRecordsfetchedcount() == 0 ? "" : dataAcqProcessCont.getRecordsfetchedcount()+"";
  
	%>
<script type="text/javascript" src="js/jquery.dataTables.js"></script>
<script>
 var dbStatus = '<%=dataAcqProcessCont.getDbStatus()%>';
screenVerificationReqd = '<%=dataAcqProcessCont.isVerificationRequired()%>';
actionType = '<%=actionType%>';
actionSeverity = 'S';
recordMaker = '<%=dataAcqProcessCont.getMaker()%>';
recordIndicator = '<%=dataAcqProcessCont.getRecordIndicator()%>';
actionSeverity = '<%=strSeverity%>';
pAdd  = false;

function fnUpdateRestrication(){
	if(updateRestriction == "Y"){
		if(stringHasValue(updateRestCountry)){
			document.frmDataAcqProcessCont.txtCountry.value = updateRestCountry;
			document.frmDataAcqProcessCont.txtCountry.disabled = true;
			$("#imgCountry").removeAttr('onclick');
			$("#imgCountry").css('cursor','default');
		}
		if(stringHasValue(updateRestLeBook)){
			document.frmDataAcqProcessCont.txtLeBook.value = updateRestLeBookDesc;
			document.frmDataAcqProcessCont.txtLeBook.disabled = true;
			$("#imgLeBook").removeAttr('onclick');
			$("#imgLeBook").css('cursor','default');
		}
		if(stringHasValue(updateRestOucAttribute)){
			document.frmOucCodes.txtVisionOUC.value = updateRestOucAttribute;
			document.frmOucCodes.txtVisionOUC.disabled = true;
			$("#imgtxtVisionOuc").removeAttr('onclick');
			$("#imgtxtVisionOuc").css('cursor','default');
		}
		
	}
}
function disableKeyFields(disableValue){
	document.frmDataAcqProcessCont.txtCountry.disabled = disableValue;
	document.frmDataAcqProcessCont.txtLeBook.disabled = disableValue;
	document.frmDataAcqProcessCont.txtTemplatename.disabled = disableValue;
	document.frmDataAcqProcessCont.txtBusinessDate.disabled = disableValue;
	document.frmDataAcqProcessCont.lstRecordIndicator.disabled = disableValue;
	$('#lstRecordIndicator').trigger("liszt:updated");
}
function fnClear(){
	$("#txtCsrfPreventionSalt").prop("disabled",false);
	fnSubmitForm("clearDataAcqProcessCont.html","frmDataAcqProcessCont");
}
function fnCopy(){
	document.getElementById('idPreviousActionType').value = 'Copy';
	if(document.getElementById("divMakerVerifier1")){
		document.getElementById("divMakerVerifier1").style.display='none';
	}
	fnSetProfile('<%=dataAcqProcessCont.getRecordIndicator() == -1 ? 0 : dataAcqProcessCont.getRecordIndicator()%>','Copy','<%=dataAcqProcessCont.isVerificationRequired()%>','<%=dataAcqProcessCont.getMaker()%>',currentMaker, pAdd, pModify, pDelete, pInquiry, pVerification, actionSeverity);	
	disableKeyFields(false);
	fnUpdateRestrication();
}
var ajx_req1;
function fnQuery(){
	$("#txtCsrfPreventionSalt").prop("disabled",false);
   document.getElementById('lightcontentreview').style.display='none';
	document.getElementById('fadecontentreview').style.display='none';
	<%if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length()>0){%>
		sessionStorage.removeItem("popup");
		disableKeyFields(false);
		fnSubmitForm("queryDataAcqProcessCont.html","frmDataAcqProcessCont");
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
		    queryString = $("#frmDataAcqProcessCont").serialize();
	    if(ajx_req1){
		  	ajx_req1.abort();
	   	}
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'queryPopupDataAcqProcessCont.html?'+queryString,
		 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		 	  beforeSend: function (){
		 	  		document.getElementById('lightcontent').style.display='none';
					document.getElementById('fadecontent').style.display='none';	
            		 showProgressBar();
         	  }, complete: function (){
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
	var lebook = '';	
	var templatename = '';
	var businessDate = '';
	var saltToken = "<c:out value='${csrfPreventionSalt}'/>"
	if(document.getElementById('txtTemplatename')){
		templatename=document.getElementById('txtTemplatename').value;
	}
	if(document.getElementById('txtCountry')){
		country=document.getElementById('txtCountry').value;
	}
	if(document.getElementById('txtLeBook')){
		lebook=document.getElementById('txtLeBook').value;
	}
	if(document.getElementById('txtBusinessDate')){
		businessdate=document.getElementById('txtBusinessDate').value;
	}	
	var queryString='';
	queryString=queryString+'templatename='+templatename;
	queryString=queryString+'&country='+country;
	queryString=queryString+'&businessdate='+businessdate;
	queryString=queryString+'&lebook='+lebook;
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
 	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'reviewDataAcqProcessCont.html?'+queryString,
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
function fnValidate(){
	if(!stringHasValue(document.getElementById('txtLeBook').value)){
		$.msgBox({
			title:"<message:message code='stakeHolder' javaScriptEscape='true' />",
		    content:"<message:message code='alertstakeHolder' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('txtLeBook').focus(); }
		});
		return false;
	}
	var screenLeBook = document.getElementById('txtLeBook').value;
/* 	if(isLeBookExistInUpdateRestList(screenLeBook) == false){
		$.msgBox({
			title:"<message:message code='leBook' javaScriptEscape='true' />",
		    content:"<message:message code='alertThisVisionAccountIsRestrictedtoBelowSetOffLEBooks' javaScriptEscape='true' />"+" \n "+varUpdateRestrictLeBookWithoutQuote,
		    type:"error",
		    afterClose: function() { document.getElementById('txtLeBook').focus(); }
		});
		return false;
	} */
	if(!stringHasValue(document.getElementById('txtBusinessDate').value)){
		$.msgBox({
			title:"<message:message code='businessDate' javaScriptEscape='true' />",
		    content:"<message:message code='alertbusinessDate' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('txtBusinessDate').focus(); }
		});
		return false;
	}
	if(!stringHasValue(document.getElementById('txtAdfNumber').value)){
		$.msgBox({
			title:"<message:message code='adfNumber' javaScriptEscape='true' />",
		    content:"<message:message code='alertPleaseSelectValueFor' javaScriptEscape='true' /> <message:message code='adfNumber' javaScriptEscape='true' /> ",
		    type:"error",
		    afterClose: function() { document.getElementById('txtAdfNumber').focus(); }
		});
		return false;
	}
	if(!stringHasValue(document.getElementById('txtSubAdfNumber').value)){
		$.msgBox({
			title:"<message:message code='subAdfNumber' javaScriptEscape='true' />",
		    content:"<message:message code='alertPleaseSelectValueFor' javaScriptEscape='true' /> <message:message code='subAdfNumber' javaScriptEscape='true' /> ",
		    type:"error",
		    afterClose: function() { document.getElementById('txtSubAdfNumber').focus(); }
		});
		return false;
	}
	if(!stringHasValue(document.getElementById('txtTemplatename').value)){
		$.msgBox({
		    title:"<message:message code='dataInputTemplateName' javaScriptEscape='true' />",
		    content:"<message:message code='alertdataInputTemplateName' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('txtTemplatename').focus(); }
		});
		return false;
	}
	if(!stringHasValue(document.getElementById('txtFilePattern').value)){
		$.msgBox({
		    title:"<message:message code='filePattern' javaScriptEscape='true' />",
		    content:"<message:message code='alertdataInputFilePattern' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('txtFilePattern').focus(); }
		});
		return false;
	}
	if(document.getElementById('lstAcquisitionProcessType').value =='-1'){
			$.msgBox({
			    title:"<message:message code='acquisitionProcessType' javaScriptEscape='true' />",
			    content:"<message:message code='alertAcquisitionProcessType' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstAcquisitionProcessType').chosen().trigger("liszt:activate");
			    document.getElementById('lstAcquisitionProcessType').focus(); }
			});
			return false;
	} 
	if(document.getElementById('lstFrequencyProcess').value =='-1'){
		$.msgBox({
		    title:"<message:message code='frequencyprocess' javaScriptEscape='true' />",
		    content:"<message:message code='alertfrequencyprocess' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { 
		    $('#lstFrequencyProcess').chosen().trigger("liszt:activate");
		    document.getElementById('lstFrequencyProcess').focus(); }
		});
		return false;
	}
	if(!stringHasValue(document.getElementById('txtProcesssequence').value)){
		$.msgBox({
			title:"<message:message code='processSequence' javaScriptEscape='true' />",
		    content:"<message:message code='alertprocessSequence' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('txtProcesssequence').focus(); }
		});
		return false;
	}
	if(stringHasValue(document.getElementById('txtStarttime').value) && stringHasValue(document.getElementById('txtNextprocesstime').value)){
		var AST=$("#txtStarttime").val().split(':');
		var ASH=$.trim(AST[0]);
		var ASM=$.trim(AST[1]);
		var AET=$("#txtNextprocesstime").val().split(':');
		var AEH=$.trim(AET[0]);
		var AEM=$.trim(AET[1]);
		if(ASH!=AEH || ASM!=AEM){
			$.msgBox({
				title:"<message:message code='nextprocesstime' javaScriptEscape='true' />",
			    content:"<message:message code='alertNextProcessTimeshouldbesameasStartTime' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { document.getElementById('txtNextprocesstime').focus(); }
			});
		$('#txtNextprocesstime').val(document.getElementById('txtStarttime').value);
		$('#txtAdfNextDay').val(document.getElementById('txtAdfStartDay').value);
			return false;
		}
	}
	if(document.getElementById('txtAdfStartDay').value!=-1 && document.getElementById('txtAdfNextDay').value !='-1'){
	    var ASH=$("#txtAdfStartDay").val().trim();
		var ASM=$("#txtAdfNextDay").val().trim();
		if(ASH!=ASM){
			$.msgBox({
				title:"<message:message code='nextprocesstime' javaScriptEscape='true' />",
			    content:"<message:message code='alertNextProcessTimeshouldbesameasStartTime' javaScriptEscape='true' />",
			    type:"error",
			       afterClose: function() {
			        $('#txtAdfNextDay').chosen().trigger("liszt:activate");
			    document.getElementById('txtAdfNextDay').focus(); }
			});
		$('#txtNextprocesstime').val(document.getElementById('txtStarttime').value);
		$('#txtAdfNextDay').val(document.getElementById('txtAdfStartDay').value);
			return false;
		}
	}
	if((document.getElementById('txtDatabasetype').value =='-1')){
		$.msgBox({
			title:"<message:message code='databaseType' javaScriptEscape='true' />",
		    content:"<message:message code='alertPleaseSelectValuefor' javaScriptEscape='true' /> <message:message code='databaseType' javaScriptEscape='true' /> ",
		    type:"error",
		    afterClose: function() { 
			    $('#txtDatabasetype').chosen().trigger("liszt:activate");
			    document.getElementById('txtDatabasetype').focus(); }
		});
		return false;
	}
	if((document.getElementById('txtConnectivitytype').value !='-1')&&!stringHasValue(document.getElementById('txtConnectivityDetails').value)){
		$.msgBox({
			title:"<message:message code='databaseConnectivityDetails' javaScriptEscape='true' />",
		    content:"<message:message code='alertPleaseEnterValuefor' javaScriptEscape='true' /> <message:message code='databaseConnectivityDetails' javaScriptEscape='true' /> ",
		    type:"error",
		    afterClose: function() { document.getElementById('txtConnectivityDetails').focus(); }
		});
		return false;
	}
	if((document.getElementById('lstPreactivityScriptType').value =='-1')||document.getElementById('lstPreactivityScriptType').value ==''){
		$.msgBox({
			title:"<message:message code='preactivityScriptType' javaScriptEscape='true' />",
		    content:"<message:message code='alertPleaseSelectValuefor' javaScriptEscape='true' /> <message:message code='preactivityScriptType' javaScriptEscape='true' /> ",
		    type:"error",
		    afterClose: function() { 
			    $('#lstPreactivityScriptType').chosen().trigger("liszt:activate");
			    document.getElementById('lstPreactivityScriptType').focus(); }
		});
		return false;
	}
	 if((document.getElementById('lstPreactivityScriptType').value !='-1' || document.getElementById('lstPreactivityScriptType').value !='') && !stringHasValue(document.getElementById('txtpreactivityScript').value)){
		if((document.getElementById('lstPreactivityScriptType').value !='NONE')){
			$.msgBox({
				title:"<message:message code='preactivityScript' javaScriptEscape='true' />",
			    content:"<message:message code='alertPleaseEnterValuefor' javaScriptEscape='true' /> <message:message code='preactivityScript' javaScriptEscape='true' /> ",
			    type:"error",
			    afterClose: function() { document.getElementById('txtpreactivityScript').focus(); }
			});
			return false;
		}
	} 
	if((document.getElementById('lstReadinessScriptsType').value =='-1')){
		$.msgBox({
			title:"<message:message code='readinessScriptsType' javaScriptEscape='true' />",
		    content:"<message:message code='alertPleaseSelectValuefor' javaScriptEscape='true' /> <message:message code='readinessScriptsType' javaScriptEscape='true' /> ",
		    type:"error",
		    afterClose: function() { 
			    $('#lstReadinessScriptsType').chosen().trigger("liszt:activate");
			    document.getElementById('lstReadinessScriptsType').focus(); }
		});
		return false;
	}
	if((document.getElementById('lstReadinessScriptsType').value !='-1') && !stringHasValue(document.getElementById('txtAcquisitionReadinessScripts').value)){
		if((document.getElementById('lstReadinessScriptsType').value !='NONE')){
			$.msgBox({
				title:"<message:message code='acquisitionReadinessScripts' javaScriptEscape='true' />",
			    content:"<message:message code='alertPleaseEnterValuefor' javaScriptEscape='true' /> <message:message code='acquisitionReadinessScripts' javaScriptEscape='true' /> ",
			    type:"error",
			    afterClose: function() { document.getElementById('txtAcquisitionReadinessScripts').focus(); }
			});
			return false;
		}
	}
	if((document.getElementById('txtSourcescripttype').value =='-1')){
		$.msgBox({
			title:"<message:message code='sourceScriptType' javaScriptEscape='true' />",
		    content:"<message:message code='alertPleaseSelectValuefor' javaScriptEscape='true' /> <message:message code='sourceScriptType' javaScriptEscape='true' /> ",
		    type:"error",
		    afterClose: function() { 
			    $('#txtSourcescripttype').chosen().trigger("liszt:activate");
			    document.getElementById('txtSourcescripttype').focus(); }
		});
		return false;
	}
	if((document.getElementById('txtSourcescripttype').value !='-1') && !stringHasValue(document.getElementById('txtSourceServerScript').value)){
		if((document.getElementById('txtSourcescripttype').value !='NONE')){
			$.msgBox({
				title:"<message:message code='sourceServerScript' javaScriptEscape='true' />",
			    content:"<message:message code='alertPleaseEnterValuefor' javaScriptEscape='true' /> <message:message code='sourceServerScript' javaScriptEscape='true' /> ",
			    type:"error",
			    afterClose: function() { document.getElementById('txtSourceServerScript').focus(); }
			});
			return false;
		}
	}
	if((document.getElementById('lstTargetScriptType').value =='-1')){
		$.msgBox({
			title:"<message:message code='targetScriptType' javaScriptEscape='true' />",
		    content:"<message:message code='alertPleaseSelectValuefor' javaScriptEscape='true' /> <message:message code='targetScriptType' javaScriptEscape='true' /> ",
		    type:"error",
		    afterClose: function() { 
			    $('#lstTargetScriptType').chosen().trigger("liszt:activate");
			    document.getElementById('lstTargetScriptType').focus(); }
		});
		return false;
	}
	if((document.getElementById('lstTargetScriptType').value !='-1') && !stringHasValue(document.getElementById('txtTargetServerScript').value)){
		if((document.getElementById('lstTargetScriptType').value !='NONE')){
			$.msgBox({
				title:"<message:message code='targetServerScript' javaScriptEscape='true' />",
			    content:"<message:message code='alertPleaseEnterValuefor' javaScriptEscape='true' /> <message:message code='targetServerScript' javaScriptEscape='true' /> ",
			    type:"error",
			    afterClose: function() { document.getElementById('txtTargetServerScript').focus(); }
			});
			return false;
		}
	}
	if((document.getElementById('txtIntergrityScriptsType').value =='-1')){
		$.msgBox({
			title:"<message:message code='integrityscripttype' javaScriptEscape='true' />",
		    content:"<message:message code='alertPleaseSelectValuefor' javaScriptEscape='true' /> <message:message code='integrityscripttype' javaScriptEscape='true' /> ",
		    type:"error",
		    afterClose: function() { 
			    $('#txtIntergrityScriptsType').chosen().trigger("liszt:activate");
			    document.getElementById('txtIntergrityScriptsType').focus(); }
		});
		return false;
	}
	if((document.getElementById('txtIntergrityScriptsType').value !='-1') && !stringHasValue(document.getElementById('txtIntegrityScriptName').value)){
		if((document.getElementById('txtIntergrityScriptsType').value !='NONE')){
			$.msgBox({
				title:"<message:message code='integrityScriptName' javaScriptEscape='true' />",
			    content:"<message:message code='alertPleaseEnterValuefor' javaScriptEscape='true' /> <message:message code='integrityScriptName' javaScriptEscape='true' /> ",
			    type:"error",
			    afterClose: function() { document.getElementById('txtIntegrityScriptName').focus(); }
			});
			return false;
		}
	}
		
	if(document.getElementById('lstAcquisitionstatus').value =='-1'){
		$.msgBox({
		    title:"<message:message code='acquisitionStatus' javaScriptEscape='true' />",
		    content:"<message:message code='alertAcquisitionStatus' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { 
		    $('#lstAcquisitionstatus').chosen().trigger("liszt:activate");
		    document.getElementById('lstAcquisitionstatus').focus(); }
		});
		return false;
	}
	
	if(document.getElementById('lstAcquprocontStatus').value =='-1'){
		document.getElementById('lstAcquprocontStatus').value = '0';
		$('#lstAcquprocontStatus').trigger("liszt:updated");
	}
	return true;
}
function fnAdd(){
	if(fnValidate()){
		if(document.getElementById('lstAcquprocontStatus').value != 0){
			$.msgBox({
			    title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertAdditionofonlyactiverecordisallowed' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstAccrualStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstAcquprocontStatus').focus(); }
			});
			return;
		}
		fnSubmitForm("addDataAcqProcessCont.html","frmDataAcqProcessCont");
	}
}
function fnModify(){
	if(fnValidate()){
		if(dbStatus == 9 && document.getElementById('lstAcquprocontStatus').value == 9){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertCannotmodifyadeletedrecord' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstAcquprocontStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstAcquprocontStatus').focus(); }
			});			
			return false;
		}
		if(document.getElementById('lstRecordIndicator').value == 3){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertDeletePendingrecordscannotbemodified' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstRecordIndicator').chosen().trigger("liszt:activate");
			    document.getElementById('lstRecordIndicator').focus(); }
			});
			return false;
		}
		if(document.getElementById('lstAcquprocontStatus').value == 9){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertDeleteStatuscannotbesetthroughModifyoption' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstAcquprocontStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstAcquprocontStatus').focus(); }
			});
			return false;
		}
		if ((!(dbStatus == 0)) && (!(document.getElementById('lstAcquprocontStatus').value == 0))){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertModifyallowedonlyforActiveRecord' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstAcquprocontStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstAcquprocontStatus').focus(); }
			});
			return false;
		}
		if(document.getElementById('lstRecordIndicator').selectedItem && document.getElementById('lstRecordIndicator').value == 2 
				&& document.getElementById('lstAcquprocontStatus').selectedItem && (document.getElementById('lstAcquprocontStatus').value == 1 
						|| document.getElementById('lstAcquprocontStatus').value == 9 || document.getElementById('lstAcquprocontStatus').value == 2)){
			document.getElementById('lstAcquprocontStatus').focus();
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertOnlyactiverecordisallowedforAddPending' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstAcquprocontStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstAcquprocontStatus').focus(); }
			});
			return false;
		}
		if(document.getElementById('lstRecordIndicator').value == 2 && document.getElementById('lstAcquprocontStatus').value !=0){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertOnlyactiverecordisallowedforAddPending' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstAcquprocontStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstAcquprocontStatus').focus(); }
			});
			return false;
		}
		if(document.getElementById('lstRecordIndicator').selectedItem && document.getElementById('lstRecordIndicator').value == -1 
				&& document.getElementById('lstAcquprocontStatus').value != 0){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertAdditionofonlyactiverecordisallowed' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstAcquprocontStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstAcquprocontStatus').focus(); }
			});
			return false;
		}
		fnSubmitForm("modifyDataAcqProcessCont.html","frmDataAcqProcessCont");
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
		fnSubmitForm("deleteDataAcqProcessCont.html","frmDataAcqProcessCont");
	}
}
function fnApprove(){
	if(fnValidate()){
		fnSubmitForm("approveDataAcqProcessCont.html","frmDataAcqProcessCont");
	}
}
function fnReject(){
	if(fnValidate()){
		fnSubmitForm("rejectDataAcqProcessCont.html","frmDataAcqProcessCont");
	}
}
function fnClearCheckBox(chkObj){
   document.getElementById(chkObj).value="";
   document.getElementById(chkObj).value="Y";
}
function fnSubmitVT(){
	sessionStorage.removeItem("popup");
	var output=document.getElementById('lightcontent').innerHTML;
	sessionStorage.setItem("popup",output);
	fnSubmitForm("queryDataAcqProcessCont.html","frmDataAcqProcessCont");
}
function fnClearTemplatename(){
	if(!stringHasValue(document.getElementById('txtTemplatename').value)){
		document.getElementById('txtTemplateDescription').value = "";
		document.getElementById('txtFeedstgname').value = "";
		document.getElementById('txtConnectivityDetails').value = "";
 
	    $('#txtConnectivitytype option[value="-1"]').attr('selected','selected');
	    $('#txtConnectivitytype').trigger("liszt:updated");

	    $('#txtDatabasetype option[value="-1"]').attr('selected','selected');
	    $('#txtDatabasetype').trigger("liszt:updated");

	    $('#txtSourcescripttype option[value="-1"]').attr('selected','selected');
	    $('#txtSourcescripttype').trigger("liszt:updated");
	 
		document.getElementById('txtAccesspermision').value = "";	
		document.getElementById('txtStarttime').value = "";	
	}
}
function fnClearstakeHolder(){
	if(!stringHasValue(document.getElementById('txtLeBook').value)){
	    document.getElementById('txtTemplatename').value = "";
		document.getElementById('txtTemplateDescription').value = "";
		document.getElementById('txtFeedstgname').value = "";
		document.getElementById('txtConnectivityDetails').value = "";

	    $('#txtConnectivitytype option[value="-1"]').attr('selected','selected');
	    $('#txtConnectivitytype').trigger("liszt:updated");

	    $('#txtDatabasetype option[value="-1"]').attr('selected','selected');
	    $('#txtDatabasetype').trigger("liszt:updated");

	    $('#txtSourcescripttype option[value="-1"]').attr('selected','selected');
	    $('#txtSourcescripttype').trigger("liszt:updated");

		document.getElementById('txtAccesspermision').value = "";	
		document.getElementById('txtStarttime').value = "";	
	}
}
function fnTemplateName(txtLeBook, txtTemplatename,txtTemplateDescription,txtFeedstgname ,txtConnectivitytype,txtConnectivityDetails,txtDatabasetype,txtSourcescripttype,txtAccesspermision,txtAlert1timeslot,txtAlert1emailids,txtStarttime,txtEndtime,txtdatabaseconneCtivitydetails, title){
	var leBook = $('#txtLeBook').val();
	   if(leBook.length>2){
		  var leb=leBook.split(" ");
		  leBook=leb[0];
		} 
	var templatename = $('#txtTemplatename').val();
	  if(!stringHasValue(document.getElementById('txtLeBook').value)){
		   showAlert("<message:message code='stakeHolder' javaScriptEscape='true' />", "<message:message code='alertstakeHolder' javaScriptEscape='true' />", "error", 'txtLeBook');  
		   return false;
      	}
	var query = " SELECT T1.TEMPLATE_NAME,T5.GENERAL_DESCRIPTION TEMPLATE_DESCRIPTION,T4.LE_BOOK,T5.FEED_STG_NAME,T1.CONNECTIVITY_TYPE,T1.CONNECTIVITY_DETAILS,T1.DATABASE_TYPE,T1.SOURCE_SCRIPT_TYPE,T1.ACCESS_PERMISSION," +
			    " TO_CHAR(T3.ALERT1_TIMESLOT, 'DD-MM-RRRR HH24:MI:SS') ALERT1_TIMESLOT, T3.ALERT1_EMAIL_IDS,TO_CHAR(T2.ADF_START_TIME, 'HH24 : MI') ADF_START_TIME,TO_CHAR(T2.ADF_END_TIME, 'HH24 : MI') ADF_END_TIME,T1.DATABASE_CONNECTIVITY_DETAILS FROM ADF_DATA_ACQUISITION T1, " +
			    " ADF_ACQUISITION_TIMESLOT T2,ADF_ACQUISITION_CONTROL T3 ,LE_BOOK T4,TEMPLATE_NAMES T5   WHERE T1.TEMPLATE_NAME=T5.TEMPLATE_NAME AND  T2.CATEGORY_TYPE=T4.CATEGORY_TYPE AND " +
			    " T1.COUNTRY=T3.COUNTRY AND T1.LE_BOOK=T3.LE_BOOK  AND T1.COUNTRY=T4.COUNTRY AND T1.LE_BOOK=T4.LE_BOOK AND T3.COUNTRY=T4.COUNTRY AND T3.LE_BOOK=T4.LE_BOOK AND T1.FREQUENCY_PROCESS=T3.FREQUENCY_PROCESS  AND T1.FREQUENCY_PROCESS=T2.FREQUENCY_PROCESS " 
		if(leBook!= null && stringHasValue(leBook)){
			query =  query+" AND T1.LE_BOOK LIKE ___"+leBook+"---!";
		}
		if(templatename!= null && stringHasValue(templatename)){
			query =  query+" AND T1.TEMPLATE_NAME LIKE ___"+templatename+"---!";
		}
		query =  query+" ORDER BY T1.LE_BOOK ,T1.TEMPLATE_NAME";
	    fnQueryStringADF(txtTemplatename,'', txtTemplateDescription,'',txtFeedstgname,txtConnectivitytype,txtConnectivityDetails,txtDatabasetype,txtSourcescripttype,txtAccesspermision,txtAlert1timeslot,txtAlert1emailids,txtStarttime,txtEndtime, txtdatabaseconneCtivitydetails, "<message:message code='templateName' javaScriptEscape='true' />", "<message:message code='description' javaScriptEscape='true' />", '', title, query, 13,'GENERAL_DESCRIPTION');
}
function fnQueryStringADF(targetField1, targetField2, targetField3,targetField4,targetField5,targetField6,targetField7,targetField8,targetField9,targetField10,targetField11,targetField12,targetField13,targetField14, targetField15,header1, header3, header2, title, query, numberOfCol,desc){
	queryString = '';
	var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
	queryString=queryString+'header1='+header1;
	if(stringHasValue(header2)){
		queryString=queryString+'&header2='+header2;
	}
	queryString=queryString+'&header3='+header3;
	if(parseInt(numberOfCol)>0){
		queryString=queryString+'&numberOfCols='+numberOfCol;
	}
    
	queryString=queryString+'&targetField1='+targetField1;
	queryString=queryString+'&targetFieldDesc='+targetField2;
	queryString=queryString+'&targetField2='+targetField3;
	queryString=queryString+'&targetField3='+targetField4;
	queryString=queryString+'&targetField4='+targetField5;
	queryString=queryString+'&targetField5='+targetField6;
	queryString=queryString+'&targetField6='+targetField7;
	queryString=queryString+'&targetField7='+targetField8;
	queryString=queryString+'&targetField8='+targetField9;
	queryString=queryString+'&targetField9='+targetField10;
	queryString=queryString+'&targetField10='+targetField11;
	queryString=queryString+'&targetField11='+targetField12;
	queryString=queryString+'&targetField12='+targetField13;
	queryString=queryString+'&targetField13='+targetField14;
	queryString=queryString+'&targetField14='+targetField15;
	queryString=queryString+'&targetField15='+targetField15;
	
	queryString=queryString+'&makerName='+title;
	if(width1 != '')
		queryString=queryString+'&coumnOneWidth='+width1;

	if(width2 != '')
		queryString=queryString+'&coumnTowWidth='+width2;

	if(width3 != '')
		queryString=queryString+'&coumnThreeWidth='+width3;	
    if(desc != '')
		queryString=queryString+'&description='+desc;
		
	queryString=queryString+'&query='+query;
	queryString=queryString+'&csrfPreventionSalt='+saltToken;
	fnMagnifierContentADF(numberOfCol);
}
var queryString='';
var width1 = '';
var width2 = '';
var width3 = '';
function fnMagnifierContentADF(numberOfCol){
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
    	fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'MagnifierWindowsADF.html',
		type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		data: queryString,
        beforeSend: function (){
        	document.getElementById('lightcontentreview').style.display='none';
        	document.getElementById('fadecontentreview').style.display='none';
   		    showProgressBar();
	  	},complete: function (){
          	hideProgressBar();
			if(numberOfCol==2 || numberOfCol==0){
          		$('.slidingDiv1 > .display1').dataTable( {
     		 		"scrollY":"450px",
     		 		"scrollCollapse": true,
     		 		"paging": false,
     		 		"searching": false,
     		 		"info": false,
     		 		"ordering": false,
     		 		"destroy": false,
     		 		"bAutoWidth": false,
    	            "columns": [
    					{ width: '30%'},{ width: '70%' }
                          ]
     		 	  }); 
          	}else if(numberOfCol==3){
          		$('.slidingDiv1 > .display1').dataTable( {
     		 		"scrollY":"450px",
     		 		"scrollCollapse": true,
     		 		"paging": false,
     		 		"searching": false,
     		 		"info": false,
     		 		"ordering": false,
     		 		"destroy": false,
     		 		"bAutoWidth": false,
    	            "columns": [
		    					{ width: '15%'},{width: '15%'},{ width: '70%' }
                          ]
     		 	  }); 
          	}else{
          		$('.slidingDiv1 > .display1').dataTable( {
     		 		"scrollY":"450px",
     		 		"scrollCollapse": true,
     		 		"paging": false,
     		 		"searching": false,
     		 		"info": false,
     		 		"ordering": false,
     		 		"destroy": false,
     		 		"bAutoWidth": false,
    	            "columns": [
		    					{ width: '20%'},{width: '40%'},{width: '10%'},{ width: '40%' }
                          ]
     		 	  }); 
          	} 
        },success: function(output) {
        	var el = document.createElement( 'div' );
		    el.innerHTML = output;
		    var errorMsg = $(el).find('#txtErrorMsg').val();
        	if(errorMsg != 'Resend'){
	        	if(output!="" && output!="0"){
			 		$('#lightcontentreview').html(output);
		    	}else{
			 		$('#lightcontentreview').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/>.</p>');
		    	}
        	}else{
        		fnMagnifierContentADF(numberOfCol);
        	}
		}
	  });
}
function fnHashVariables(target1,Desc,title){
	var valTarget1 = document.getElementById(target1).value;
	var query = "select VARIABLE_NAME from VISION_DYNAMIC_HASH_VAR WHERE SCRIPT_TYPE='MACROVAR' AND VARIABLE_STATUS = 0 ";
	if(stringHasValue(valTarget1)){
		query =  query+" AND VARIABLE_NAME LIKE ___"+valTarget1+"---! ";
	}
	query = query + " ORDER BY VARIABLE_NAME";
	fnQueryString(target1, '', '', "<message:message code='variable'/> <message:message code='name'/>", '', '', title, query, 1,"VARIABLE_NAME");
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
			var options = {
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
function fnMacroChange(fieldID,tarField1,tarField2,tarField3,tarField4){
	if("MACROVAR"==document.getElementById(fieldID).value){
		document.getElementById(tarField1).style.display = "block";
		if(document.getElementById(tarField2))
			document.getElementById(tarField2).style.display = "block";
		document.getElementById(tarField3).value='';
		if(document.getElementById(tarField4))
			document.getElementById(tarField4).value='';
	}else{
		document.getElementById(tarField1).style.display = "none";
		if(document.getElementById(tarField2))
			document.getElementById(tarField2).style.display = "block";
		document.getElementById(tarField3).value='';
		if(document.getElementById(tarField4))
			document.getElementById(tarField4).value='';
	}
}

function fnAfterComplete(){
	document.getElementById('txtStarttime').focus();
}

$(document).ready(function() {
	var cenH=$('#center').parent().height();
	var mvH=0;
	if($('#divMakerVerifierInner').length>0){
		mvH=$('#divMakerVerifierInner').height();
	}
	var dataH=cenH - mvH-30+"px";
	$('#mainDiv').css('height',dataH);
	$('#txtBusinessDate').datepick();
	$('#txtNodeOverrideTime').datepick();
	
	if(document.getElementById('txtConnectivitytype').value=="MACROVAR"){
	    document.getElementById('imgConnectivityDetails').style.display = "Block";
	}else if(document.getElementById('txtConnectivitytype').value!="-1"){
	    document.getElementById('imgConnectivityDetails').style.display = "none";
	}
	if(document.getElementById('txtDatabasetype').value=="MACROVAR"){
		document.getElementById('imgDatabaseConnectivityDetails').style.display = "Block";
	}else if(document.getElementById('txtDatabasetype').value!="-1"){
		document.getElementById('imgDatabaseConnectivityDetails').style.display = "none";
	}
	if(document.getElementById('txtSourcescripttype').value=="MACROVAR"){
	    document.getElementById('imgSourceServerScript').style.display = "Block";
	}else{
	    document.getElementById('imgSourceServerScript').style.display = "none";
	}
	if(document.getElementById('lstTargetScriptType').value=="MACROVAR"){
	    document.getElementById('imgTargetServerScript').style.display = "Block";
	}else{
	    document.getElementById('imgTargetServerScript').style.display = "none";
	}
	if(document.getElementById('lstReadinessScriptsType').value=="MACROVAR"){
	    document.getElementById('imgAcquisitionReadinessScripts').style.display = "Block";
	}else{
	    document.getElementById('imgAcquisitionReadinessScripts').style.display = "none";
	}

	if(document.getElementById('txtIntergrityScriptsType').value=="MACROVAR"){
	    document.getElementById('imgIntegrityScriptName').style.display = "Block";
	}else{
	    document.getElementById('imgIntegrityScriptName').style.display = "none";
	}
	if(document.getElementById('lstPreactivityScriptType').value=="MACROVAR"){
	    document.getElementById('imgpreactivityScript').style.display = "Block";
	}else{
	    document.getElementById('imgpreactivityScript').style.display = "none";
	}
}); 
function checkBoxDisableNo(chkObj,updateField){
	   var name = chkObj.id;
	   document.getElementById(name).value="";
	   document.getElementById(name).value="Y";
	   document.getElementById(updateField).value="Y";
}
function checkBoxDisableYes(chkObj,updateField){
	var name = chkObj.id;
	document.getElementById(name).value="";
	document.getElementById(name).value="N";
	document.getElementById(updateField).value="N";
}

</script>
<div id="mainDiv">
	<form  action="post" name="frmDataAcqProcessCont" id="frmDataAcqProcessCont">
	<input type="hidden" id="popup" name="popup"/>
	<input type="hidden" id="idPreviousActionType" name="previousActionType"/>
	<input type="hidden" name="dateCreation" value="<%=dataAcqProcessCont.getDateCreation()%>"/>
	<input type="hidden" name="dateLastModified" value="<%=dataAcqProcessCont.getDateLastModified()%>"/>
	<input type="hidden" name="maker" value="<%=dataAcqProcessCont.getMaker()%>"/>
	<input type="hidden" name="verifier" value="<%=dataAcqProcessCont.getVerifier()%>"/>
	<input type="hidden" name="alert1timeslot" id='txtAlert1timeslot' value="<%=dataAcqProcessCont.getAlert1timeslot()%>"/>
	<input type="hidden" name="alert1emailids" id='txtAlert1emailids' value="<%=dataAcqProcessCont.getAlert1emailids()!=null?dataAcqProcessCont.getAlert1emailids():""%>"/>
	<input type="hidden" name="alert1mobileno" id='txtalert1mobileno' value="<%=dataAcqProcessCont.getAlert1mobileno()!=null?dataAcqProcessCont.getAlert1mobileno():""%>"/>
	<input type="hidden" name="alert2emailids" id='txtalert2emailids' value="<%=dataAcqProcessCont.getAlert2emailids()!=null?dataAcqProcessCont.getAlert2emailids():""%>"/>
	<input type="hidden" name="alert2mobileno" id='txtalert2mobileno' value="<%=dataAcqProcessCont.getAlert2mobileno()!=null?dataAcqProcessCont.getAlert2mobileno():""%>"/>
	<input type="hidden" name="alert3emailids" id='txtalert3emailids' value="<%=dataAcqProcessCont.getAlert3emailids()!=null?dataAcqProcessCont.getAlert3emailids():""%>"/>
	<input type="hidden" name="alert3timeslot" id='txttimetoalert3' value="<%=dataAcqProcessCont.getAlert3timeslot()!=null?dataAcqProcessCont.getAlert3timeslot():""%>"/>
	<input type="hidden" name="alert3mobileno" id='txtalert3mobileno' value="<%=dataAcqProcessCont.getAlert3mobileno()!=null?dataAcqProcessCont.getAlert3mobileno():""%>"/>
	<input type="hidden" name="adfsuccessfulemailids" id='txtadfsuccessfulemailids' value="<%=dataAcqProcessCont.getAdfsuccessfulemailids()!=null?dataAcqProcessCont.getAdfsuccessfulemailids():""%>"/>
	<input type="hidden" name="adffailedemailids" id='txtadffailedemailids' value="<%=dataAcqProcessCont.getAdffailedemailids()!=null?dataAcqProcessCont.getAdffailedemailids():""%>"/>
	<input type="hidden" name="autoauthtime" id='txtautoauthtime' value="<%=dataAcqProcessCont.getAutoauthtime()%>"/>
 	<input type="hidden" name="txtFeedstgname" id='txtFeedstgname' value=""/>
	<input type="hidden" name="txtTemplateDescription" id='txtTemplateDescription' value=""/>
	<input type="hidden" name="csrfPreventionSalt" id="txtCsrfPreventionSalt" value="<c:out value='${csrfPreventionSalt}'/>"/>
	<table border="0"  id="tableID"  width="100%" cellpadding="0" cellspacing="1">
	<tbody>
		<tr>
			<td nowrap><message:message code="recordIndicator" /></td>
			<td>
			      <select  name="recordIndicator" id="lstRecordIndicator" style="width:262px;" class='chosen-select'>
			      <option name="recordIndicator" value="-1"><message:message code="select" /></option>
					<% for (Ctr = 0; Ctr < recordIArrayC.size(); Ctr++){
					vObjNumTab = (NumSubTabVb) recordIArrayC.get(Ctr);
					if (dataAcqProcessCont.getRecordIndicator()== vObjNumTab.getNumSubTab()){%>
					<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
					<%}else{%>
					<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
					<%}}%>
				</select>
			</td>
			<td nowrap><message:message code="status" /></td>
			<td>
				<select  name="acquprocontstatus" id="lstAcquprocontStatus" style="width:262px;" class='chosen-select'>
					<option name="acquprocontstatus" value="-1"><message:message code="select" /></option>
					<% for (Ctr = 0; Ctr < statusArrayC.size(); Ctr++){
					vObjNumTab = (NumSubTabVb) statusArrayC.get(Ctr);
					if (dataAcqProcessCont.getAcquprocontstatus()== vObjNumTab.getNumSubTab()){%>
					<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
					<%}else{%>
					<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
					<%}}%>
					</select>
				</td>
		</tr>
		<tr>
			<td nowrap id="tdID"><message:message code="country" />&nbsp;<span style="color:red;">*</span></td>
			 <td id="tdID">
				<input type="text" style="width: 250px;text-transform: uppercase" autocomplete="off" size="25" 
				onblur="fnEnterOnlyAlpha(event, this)" onkeypress="fnEnterOnlyAlpha(event, this);" 
				maxlength="2" value="<%=dataAcqProcessCont.getCountry()%>" id="txtCountry" name="country" class=" x-form-text x-form-field">
				<img src="resources/themes/images/nav_screen_23.png" id="imgCountry" class="magimg" onclick="fnCountryLeBook('txtCountry', 'txtLeBook', '', '<message:message code='countryLEBook' />')"/>
	
			</td>
			<td nowrap id="tdID"><message:message code="leBook" />&nbsp;<span style="color:red;">*</span></td>
			 <td id="tdID">
				<input type="text" style="width: 254px;text-transform: uppercase" autocomplete="off" size="25" 
				onblur="fnOnlyInt(event, this);" onkeypress="fnOnlyInt(event, this);" 
				maxlength="2" value="<%=dataAcqProcessCont.getLebook()%>" id="txtLeBook" name="lebook" class=" x-form-text x-form-field">
				<img src="resources/themes/images/nav_screen_23.png" id="imgLeBook" class="magimg" onclick="fnCountryLeBook('txtCountry', 'txtLeBook', '', '<message:message code='countryLEBook' />')"/>
			</td>
		</tr>
		<tr>
			<td nowrap="nowrap" id="tdID"><message:message code="businessDate" />&nbsp;<span style="color:red;">*</span></td>
			    <td id="tdID">
				<input type="text" style="width: 254px;text-transform: uppercase;" autocomplete="off" 
				size="25" 
				maxlength="7" value="<%= dataAcqProcessCont.getBusinessdate() %>" id="txtBusinessDate" name="businessdate" class=" x-form-text x-form-field">
			</td>
		</tr>
		<tr>
			<td id="tdID"><message:message code="adfNumber"/></td>
			<td id="tdID">
				<input class=" x-form-text x-form-field" type="text" autocomplete="off" name="adfNumber" style="width: 254px;text-align: right;" 
				maxlength="6" id="txtAdfNumber" value="<%=ValidationUtil.isValid(dataAcqProcessCont.getSubAdfNumber())?dataAcqProcessCont.getSubAdfNumber():""%>" onkeypress="return blockNonNumbers(this, event, false, false);" onKeyUp="blockNonNumbers(this, event, false, false);">
			</td>
			<td id="tdID"><message:message code="subAdfNumber"/></td>
			<td id="tdID">
				<input class=" x-form-text x-form-field" type="text" autocomplete="off" name="subAdfNumber" style="width: 254px;text-align: right;" 
				maxlength="2" id="txtSubAdfNumber" value="<%=ValidationUtil.isValid(dataAcqProcessCont.getSubAdfNumber())?dataAcqProcessCont.getSubAdfNumber():""%>" onkeypress="return blockNonNumbers(this, event, false, false);" onKeyUp="blockNonNumbers(this, event, false, false);">
			</td>
		</tr>
	    <tr>
	    	<td nowrap id="tdID"><message:message code="templateName" />&nbsp;<span style="color:red;">*</span></td>
			<td id="tdID">
				<input type="text" style="width:254px;text-transform: uppercase" autocomplete="off" size="25" 
				onblur="fnEnterAlphaNumber(event, this);fnClearTemplatename()" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
				maxlength="45" value="<%=dataAcqProcessCont.getTemplatename()%>" id="txtTemplatename" name="templatename" class=" x-form-text x-form-field">
				<img src="images/nav_screen_23.png" id="imgLeBook" class="magimg" 
				onclick="fnTemplateName('txtLeBook', 'txtTemplatename','txtTemplateDescription','lstPreactivityScriptType','txtConnectivitytype','txtConnectivityDetails','txtDatabasetype','txtSourcescripttype','txtAccesspermision','txtAlert1timeslot','txtAlert1emailids','','', 'txtdatabaseconneCtivitydetails','<message:message code='dataInputTemplateName' />')"/>
			</td>
			<td nowrap="nowrap" id="tdID"><message:message code="filePattern" /></td>
			<td id="tdID">
				 <textarea name="filePattern" onblur="fnTrimText()" class="txt" 
			style="width :254px;height:50px;border: 1px solid #29abe1;font-color= black;overflow: auto;border-width: 1px;" 
			id="txtFilePattern" cols="85" rows="12" maxlength="150"><%=dataAcqProcessCont.getFilePattern()!=null?dataAcqProcessCont.getFilePattern():""%></textarea>
			</td>
		<tr>
			<td nowrap id="tdID"><message:message code="sheetId" /></td>
	    	<td id="tdID">
				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" style="width: 254px;text-transform: uppercase" value="<%=dataAcqProcessCont.getExcelTemplateId()%>"
				 onblur="return fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
				 name="excelTemplateId" id="txtExcelTemplateId" maxlength=45>
			</td>
			<td id="tdID" nowrap><message:message code="acquisitionProcessType" /></td>
			<td id="tdID">
				<select  name="acquisitionprocesstype" id="lstAcquisitionProcessType" style="width:262px;" class='chosen-select'>
					<option  value="-1"><message:message code="select"/></option>
					<% for (Ctr = 0; Ctr < acquisitionprocesstypeArrayC.size(); Ctr++){
					vObjAlphaTab = (AlphaSubTabVb) acquisitionprocesstypeArrayC.get(Ctr);
					if (dataAcqProcessCont.getAcquisitionprocesstype().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
					<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
					<%}else{%>
					<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
					<%}}%>
				 </select>
			</td>
		</tr>
		<tr>
			<td nowrap id="tdID"><message:message code="frequencyprocess" /></td>
			<td id="tdID">
				<select  name="frequencyprocess" id="lstFrequencyProcess" style="width:262px;" class='chosen-select'>
					<option  value="-1"><message:message code="select"/></option>
					<% for (Ctr = 0; Ctr < frequencyprocessArrayC.size(); Ctr++){
					vObjAlphaTab = (AlphaSubTabVb) frequencyprocessArrayC.get(Ctr);
					if (dataAcqProcessCont.getFrequencyprocess().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
					<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
					<%}else{%>
					<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
					<%}}%>
				</select>
			</td>
			<td nowrap id="tdID"><message:message code="processSequence" /></td>
			<td id="tdID">
				<input type="text" style="width: 254px;text-transform: uppercase; text-align:right" autocomplete="off" 
				size="25"  onblur="fnOnlyInt(event, this);" onkeypress="fnOnlyInt(event, this);" 
				maxlength="3" value="<%=stProcesssequence%>" id="txtProcesssequence" name="processsequence" class=" x-form-text x-form-field">
			</td>
		</tr>
		<tr>
			<td nowrap="nowrap" id="tdID"><message:message code="starttime" /></td>
			<td id="tdID">
				 <input type="text" style="width: 98px;text-transform: uppercase;" autocomplete="off" 
				size="25" maxlength="7" value="<%= dataAcqProcessCont.getAdfStartDay() %>" id="txtAdfStartDay" name="adfStartDay" class=" x-form-text x-form-field">
				<input type="text" style="width: 145px;text-transform: uppercase;" autocomplete="off" 
				size="25" maxlength="7" value="<%=dataAcqProcessCont.getStarttime()%>" id="txtStarttime" name="starttime" onmouseover="fnTimePick(this,0)" class=" x-form-text x-form-field">
			</td>
			<td nowrap="nowrap" id="tdID"><message:message code="endtime" /></td>
			<td id="tdID">
				 <input type="text" style="width: 98px;text-transform: uppercase;" autocomplete="off" 
				size="25" maxlength="7" value="<%= dataAcqProcessCont.getAdfEndDay() %>" id="txtAdfEndDay" name="adfEndDay" class=" x-form-text x-form-field">
			 	<input type="text" style="width: 145px;text-transform: uppercase;" autocomplete="off" 
				size="25" 
				maxlength="7" value="<%=dataAcqProcessCont.getEndtime()%>" id="txtEndtime" name="endtime" onmouseover="fnTimePick(this,1)" class=" x-form-text x-form-field">
			</td>
		</tr>
		<tr>
		<td nowrap="nowrap" id="tdID"><message:message code="nextprocesstime" /></td>
			<td id="tdID">
				 <input type="text" style="width: 98px;text-transform: uppercase;" autocomplete="off" 
				size="25" maxlength="7" value="<%= dataAcqProcessCont.getAdfNextDay() %>" id="txtAdfNextDay" name="adfNextDay" class=" x-form-text x-form-field">
				<input type="text" style="width: 145px;text-transform: uppercase;" autocomplete="off" 
				size="25"
				maxlength="7" value="<%=dataAcqProcessCont.getNextprocesstime()%>" id="txtNextprocesstime" name="nextprocesstime" onmouseover="fnTimePick(this,2)" class=" x-form-text x-form-field">
			</td>
		</tr>
		<tr>
		 <td id="tdID" nowrap> <message:message code='connectivitytype'/></td>
		 <td id="tdID">
			<select name="connectivitytype" id="txtConnectivitytype" style="width: 262px;" class='chosen-select'  onchange="fnMacroChange('txtConnectivitytype','imgConnectivityDetails','','txtConnectivityDetails','');"> 
				<option value="-1"><message:message code="select" /></option>
				<%for (Ctr = 0; Ctr < connectivitytypeArrayC.size(); Ctr++) {
				      vObjAlphaTab = (AlphaSubTabVb) connectivitytypeArrayC.get(Ctr);
					  if (dataAcqProcessCont.getConnectivitytype().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){
				%>
				<option Selected value="<%=vObjAlphaTab.getAlphaSubTab()%>"><%=vObjAlphaTab.getDescription().trim()%></option>
				<%} else {%>
				<option value="<%=vObjAlphaTab.getAlphaSubTab()%>"><%=vObjAlphaTab.getDescription().trim()%></option>
				<%}}%>
			</select>
			</td>
		 <td nowrap="nowrap" id="tdID"><message:message code="connectivitydetails" /></td>
			 <td nowrap="nowrap" id="tdID">
				<textarea name="connectivitydetails" onblur="fnTrimText()" class="txt" 
				style="width :254px;height:50px;border: 1px solid #29abe1;font-color: black;overflow: auto;border-width: 1px; float:left;text-transform: uppercase;"
				id="txtConnectivityDetails" cols="85" rows="12" maxlength="300" ><%=dataAcqProcessCont.getConnectivitydetails()!=null?dataAcqProcessCont.getConnectivitydetails():""%></textarea>
				<img src="images/nav_screen_23.png" id="imgConnectivityDetails" class="magimg" style="display: none;float:left; margin:26px 0px 0px 3px;"
					onclick="fnHashVariables('txtConnectivityDetails','','<message:message code='connectivitydetails' />')"/>
			</td>
				  
		</tr>
		<tr>
		<td id="tdID" nowrap> <message:message code='databaseType'/></td>
			<td id="tdID">
				<select name="databasetype" id="txtDatabasetype" style="width: 262px;" class='chosen-select'  onchange="fnMacroChange('txtDatabasetype','imgDatabaseConnectivityDetails','','txtdatabaseconneCtivitydetails','');" >
					<option value="-1"><message:message code="select" /></option>
					<%for (Ctr = 0; Ctr < databasetypeArrayC.size(); Ctr++) {
						vObjAlphaTab = (AlphaSubTabVb) databasetypeArrayC.get(Ctr);
						if (dataAcqProcessCont.getDatabasetype().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){
					%>
					<option Selected value="<%=vObjAlphaTab.getAlphaSubTab()%>"><%=vObjAlphaTab.getDescription().trim()%></option>
					<%} else {%>
					<option value="<%=vObjAlphaTab.getAlphaSubTab()%>"><%=vObjAlphaTab.getDescription().trim()%></option>
					<%}}%>
				</select>
			</td>
			
			<td nowrap="nowrap" id="tdID"><message:message code="databaseConnectivityDetails" /></td>
			<td nowrap="nowrap" id="tdID">
				<textarea name="databaseconnectivitydetails" onblur="fnTrimText()" class="txt" 
				style="width :254px;height:50px;border: 1px solid #29abe1;font-color: black;overflow: auto;border-width: 1px; float:left;text-transform: uppercase;" 
				id="txtdatabaseconneCtivitydetails" cols="85" rows="12" maxlength="300" ><%=dataAcqProcessCont.getDatabaseconnectivitydetails()!=null?dataAcqProcessCont.getDatabaseconnectivitydetails():""%></textarea>
				<img src="images/nav_screen_23.png" id="imgDatabaseConnectivityDetails" class="magimg" style="display: none;float:left; margin:26px 0px 0px 3px;"
					onclick="fnHashVariables('txtdatabaseconneCtivitydetails','','<message:message code='databaseConnectivityDetails' />')"/>
				 </td>
	   </tr>
		<tr>
		<td id="tdID" nowrap><message:message code="preactivityScriptType" /></td>
			<td id="tdID">
				<select  name="preactivityScriptType" id="lstPreactivityScriptType" style="width:262px;" class='chosen-select'  onchange="fnMacroChange('lstPreactivityScriptType','imgpreactivityScript','','txtpreactivityScript','');">
					<option  value="-1"><message:message code="select"/></option>
					<% for (Ctr = 0; Ctr < sourcescripttypeArrayC.size(); Ctr++){
					vObjAlphaTab = (AlphaSubTabVb) sourcescripttypeArrayC.get(Ctr);
					if (dataAcqProcessCont.getPreactivityScriptType().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
					<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
					<%}else{%>
					<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
					<%}}%>
				 </select>
			</td>
		<td id="tdID"><message:message code="preactivityScript"/></td>
			<td nowrap="nowrap" id="tdID">
				<textarea name="preactivityScript" onblur="fnTrimText()" class="txt" 
				style="width :254px;height:50px;border: 1px solid #29abe1;font-color: black;overflow: auto;border-width: 1px; float:left;" 
				id="txtpreactivityScript" cols="85" rows="12"  ><%=dataAcqProcessCont.getPreactivityScript()!=null?dataAcqProcessCont.getPreactivityScript():""%></textarea>
				<img src="images/nav_screen_23.png" id="imgpreactivityScript" class="magimg" style="display: none;float:left; margin:20px 0px 0px 3px;"
					onclick="fnHashVariables('txtpreactivityScript','','<message:message code='preactivityScript'/>')"/>
			</td>
		</tr>
		<tr>
		<td id="tdID" nowrap><message:message code="readinessScriptsType" /></td>
			<td id="tdID">
				<select  name="readinessScriptsType" id="lstReadinessScriptsType" style="width:262px;" class='chosen-select' onchange="fnMacroChange('lstReadinessScriptsType','imgAcquisitionReadinessScripts','','txtAcquisitionReadinessScripts','');">
					<option  value="-1"><message:message code="select"/></option>
					<% for (Ctr = 0; Ctr < sourcescripttypeArrayC.size(); Ctr++){
					vObjAlphaTab = (AlphaSubTabVb) sourcescripttypeArrayC.get(Ctr);
					if (dataAcqProcessCont.getReadinessScriptsType().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
					<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
					<%}else{%>
					<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
					<%}}%>
				 </select>
			</td>
		<td id="tdID"><message:message code="acquisitionReadinessScripts"/></td>
			<td nowrap="nowrap" id="tdID">
				<textarea name="acquisitionreadinessscripts" onblur="fnTrimText()" class="txt" 
				style="width :254px;height:50px;border: 1px solid #29abe1;font-color: black;overflow: auto;border-width: 1px; float:left;"
				id="txtAcquisitionReadinessScripts" cols="85" rows="12"  ><%=dataAcqProcessCont.getAcquisitionreadinessscripts()!=null?dataAcqProcessCont.getAcquisitionreadinessscripts():""%></textarea>
				<img src="images/nav_screen_23.png" id="imgAcquisitionReadinessScripts" class="magimg" style="display: none;float:left; margin:20px 0px 0px 3px;"
					onclick="fnHashVariables('txtAcquisitionReadinessScripts','','<message:message code='acquisitionReadinessScripts'/>')"/>
			</td>
		</tr>
		<tr>
		 <td id="tdID" nowrap> <message:message code='sourcescripttype'/></td>
		 <td id="tdID">
			<select name="sourcescripttype" id="txtSourcescripttype" style="width: 262px;" class='chosen-select'  onchange="fnMacroChange('txtSourcescripttype','imgSourceServerScript','','txtSourceServerScript','');">
				<option value="-1"><message:message code="select" /></option>
				<%for (Ctr = 0; Ctr < sourcescripttypeArrayC.size(); Ctr++) {
				      vObjAlphaTab = (AlphaSubTabVb) sourcescripttypeArrayC.get(Ctr);
					  if (dataAcqProcessCont.getSourcescripttype().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){
				%>
				<option Selected value="<%=vObjAlphaTab.getAlphaSubTab()%>"><%=vObjAlphaTab.getDescription().trim()%></option>
				<%} else {%>
				<option value="<%=vObjAlphaTab.getAlphaSubTab()%>"><%=vObjAlphaTab.getDescription().trim()%></option>
				<%}}%>
			</select>
			</td>
			<td id="tdID"><message:message code="sourceServerScript"/></td>
			<td nowrap="nowrap" id="tdID">
				<textarea name="sourceserverscripts" onblur="fnTrimText()" class="txt" 
				style="width :254px;height:50px;border: 1px solid #29abe1;font-color: black;overflow: auto;border-width: 1px; float:left;"
				id="txtSourceServerScript" cols="85" rows="12"  ><%=dataAcqProcessCont.getSourceserverscripts()!=null?dataAcqProcessCont.getSourceserverscripts():""%></textarea>
				<img src="images/nav_screen_23.png" id="imgSourceServerScript" class="magimg" style="display: none;float:left; margin:20px 0px 0px 3px;"
					onclick="fnHashVariables('txtSourceServerScript','','<message:message code='sourceServerScript' />')"/>
			    <input  type="hidden" name="accesspermision" id="txtAccesspermision" readonly="readonly"  value="<%=dataAcqProcessCont.getAccesspermision()%>"/>
			</td>
		</tr>
		<tr>
			<td id="tdID" nowrap><message:message code="targetScriptType" /></td>
			<td id="tdID">
				<select  name="targetScriptType" id="lstTargetScriptType" style="width:262px;" class='chosen-select' onchange="fnMacroChange('lstTargetScriptType','imgTargetServerScript','','txtTargetServerScript','');">>
					<option  value="-1"><message:message code="select"/></option>
					<% for (Ctr = 0; Ctr < sourcescripttypeArrayC.size(); Ctr++){
					vObjAlphaTab = (AlphaSubTabVb) sourcescripttypeArrayC.get(Ctr);
					if (dataAcqProcessCont.getTargetScriptType().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
					<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
					<%}else{%>
					<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
					<%}}%>
				 </select>
			</td>
			<td id="tdID"><message:message code="targetServerScript"/></td>
			<td nowrap="nowrap" id="tdID">
				<textarea name="targetserverscripts" onblur="fnTrimText()" class="txt" 
				style="width :254px;height:50px;border: 1px solid #29abe1;font-color: black;overflow: auto;border-width: 1px; float:left;" 
				id="txtTargetServerScript" cols="85" rows="12"  ><%=dataAcqProcessCont.getTargetserverscripts()!=null?dataAcqProcessCont.getTargetserverscripts():""%></textarea>
				<img src="images/nav_screen_23.png" id="imgTargetServerScript" class="magimg" style="display: none;float:left; margin:20px 0px 0px 3px;"
					onclick="fnHashVariables('txtTargetServerScript','','<message:message code='targetServerScript' />')"/>
			</td>
		</tr>
		<tr>
		 <td id="tdID" nowrap> <message:message code='integrityscripttype'/></td>
		 <td id="tdID">
			<select name="intergrityScriptsType" id="txtIntergrityScriptsType" style="width: 262px;" class='chosen-select' onchange="fnMacroChange('txtIntergrityScriptsType','imgIntegrityScriptName','','txtIntegrityScriptName','');" >
				<option value="-1"><message:message code="select" /></option>
				<%for (Ctr = 0; Ctr < integrityscripttypeArrayC.size(); Ctr++) {
				      vObjAlphaTab = (AlphaSubTabVb) integrityscripttypeArrayC.get(Ctr);
					  if (dataAcqProcessCont.getIntergrityScriptsType().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){
				%>
				<option Selected value="<%=vObjAlphaTab.getAlphaSubTab()%>"><%=vObjAlphaTab.getDescription().trim()%></option>
				<%} else {%>
				<option value="<%=vObjAlphaTab.getAlphaSubTab()%>"><%=vObjAlphaTab.getDescription().trim()%></option>
				<%}}%>
			</select>
			</td>
			<td id="tdID"><message:message code="integrityScriptName"/></td>
			<td id="tdID">
				<textarea name="integrityscriptname" onblur="fnTrimText()" class="txt" 
				style="width :254px;height:50px;border: 1px solid #29abe1;font-color: black;overflow: auto;border-width: 1px; float:left;" 
				id="txtIntegrityScriptName" cols="85" rows="12" maxlength="400" ><%=dataAcqProcessCont.getIntegrityscriptname()!=null?dataAcqProcessCont.getIntegrityscriptname():""%></textarea>
				<img src="images/nav_screen_23.png" id="imgIntegrityScriptName" class="magimg" style="display: none; float: left; margin:20px 0px 0px 3px;" onclick="fnHashVariables('txtIntegrityScriptName','','<message:message code="integrityScriptName"/>')">
			</td>
		</tr>
		<tr>
		    <td nowrap id="tdID"><message:message code="recordsFetchedCount" /></td>
			<td id="tdID">
				<input type="text" style="width: 254px;text-transform: uppercase ; text-align:right" autocomplete="off" 
				size="25"  onblur="fnOnlyInt(event, this);" onkeypress="fnOnlyInt(event, this);" 
				maxlength="10" value="<%=stRecordsfetchedcount%>" id="txtRecordsfetchedcount" name="recordsfetchedcount" class=" x-form-text x-form-field">
			</td>
			<td id="tdID"><message:message code="serverFolderDetails"/></td>
			<td id="tdID">
				<textarea name="serverfolderdetails" onblur="fnTrimText()" class="txt" 
				style="width :254px;height:50px;border: 1px solid #29abe1;font-color: black;overflow: auto;border-width: 1px; float:left;"
				id="txtServerFolderDetails" cols="85" rows="12" maxlength="300" ><%=dataAcqProcessCont.getServerfolderdetails()!=null?dataAcqProcessCont.getServerfolderdetails():""%></textarea>
			</td>
	   </tr>
		<tr>
		<td nowrap id="tdID"><message:message code="acquisitionStatus" /></td>
			<td id="tdID">
				<select  name="acquisitionstatus" id="lstAcquisitionstatus" style="width:262px;" class='chosen-select'>
					<option  value="-1"><message:message code="select"/></option>
					<% for (Ctr = 0; Ctr < acquisitionstatusArrayC.size(); Ctr++){
					vObjAlphaTab = (AlphaSubTabVb) acquisitionstatusArrayC.get(Ctr);
					if (dataAcqProcessCont.getAcquisitionstatus().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
					<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
					<%}else{%>
					<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
					<%}}%>
				</select>
			</td>
			<td nowrap="nowrap" id="tdID"><message:message code="extIterationCount" /></td>
			    <td id="tdID">
				<input type="text" style="width: 254px;text-align: right;" autocomplete="off" 
				size="25" readonly="readonly"
				maxlength="2" value="<%=dataAcqProcessCont.getExtIterationCount()!= 0?dataAcqProcessCont.getExtIterationCount():""%>" id="txtExtIterationCount" name="extIterationCount" class=" x-form-text x-form-field">
			</td>
		</tr>
		<tr>
		   <td nowrap id="tdID"><message:message code="eodInitiatedFlag" /></td>
		    <td id="tdID"> 
		       	<input type="radio" onClick="checkBoxDisableNo(this,'txtUpdateRestriction_yes');" onChange="checkBoxDisableNo(this,'txtUpdateRestriction_yes'))" name="eodInitiatedFlag" id="txtUpdateRestriction_yes" <%if("y".equalsIgnoreCase(dataAcqProcessCont.getEodInitiatedFlag())){ %>checked="checked" value="Y"<%}%>>
		        <label for="txtUpdateRestriction_yes"><span></span><message:message code="yes" /></label>
		       	<input type="radio" onClick="checkBoxDisableYes(this,'txtUpdateRestriction_yes');" onChange="checkBoxDisableYes(this,'txtUpdateRestriction_yes')" name="eodInitiatedFlag" id="txtUpdateRestriction_no" <%if(!"y".equalsIgnoreCase(dataAcqProcessCont.getEodInitiatedFlag())){ %>checked="checked" value="N"<%}%>>
		        <label for="txtUpdateRestriction_no"><span></span><message:message code="no" /></label>
			</td>
		<td nowrap id="tdID"><message:message code="mandatory" /></td>
			<td id="tdID">
				<select  name="mandatoryFlag" id="lstmanadatoryFlag" style="width:262px;" class='chosen-select'>
					<option  value="-1"><message:message code="select"/></option>
					<% for (Ctr = 0; Ctr < manadatoryFlagArrayC.size(); Ctr++){
					vObjAlphaTab = (AlphaSubTabVb) manadatoryFlagArrayC.get(Ctr);
					if (dataAcqProcessCont.getMandatoryFlag().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
					<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
					<%}else{%>
					<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
					<%}}%>
				</select>
			</td>
	   </tr>
		<tr>
			<td nowrap id="tdID"><message:message code="authID" /></td>
			<td id="tdID">
				<input type="text" style="width: 254px;text-transform: uppercase ; text-align:right" autocomplete="off" 
				size="25"  onblur="fnOnlyInt(event, this);" onkeypress="fnOnlyInt(event, this);"  readonly="readonly"
				maxlength="6" value="<%=dataAcqProcessCont.getAuthId()!= 0?dataAcqProcessCont.getAuthId():""%>" id="txtAuthId" name="authId" class=" x-form-text x-form-field">
			</td>
			<td nowrap="nowrap" id="tdID"><message:message code="authTime" /></td>
			    <td id="tdID">
				<input type="text" style="width: 254px;text-transform: uppercase;" autocomplete="off" 
				size="25" readonly="readonly"
				maxlength="7" value="<%=dataAcqProcessCont.getAuthTime()%>" id="txtAuthTime" name="authTime" class=" x-form-text x-form-field">
			</td>
		</tr>
		<tr>
		  <td nowrap="nowrap" id="tdID"><message:message code="nodeRequest" /></td>
		  <td id="tdID">
				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" style="width: 254px; text-transform: uppercase;" value="<%=dataAcqProcessCont.getNodeRequest()%>"
				 onblur="return fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
			     name="nodeRequest" id="txtNodeRequest" maxlength=3>
			</td>
			<td nowrap="nowrap" id="tdID"><message:message code="nodeOverride" /></td>
			<td id="tdID">
				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" style="width: 254px;text-transform: uppercase;" value="<%=dataAcqProcessCont.getNodeOverride()%>"
				 onblur="return fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
				 name="nodeOverride" id="txtNodeOverride" maxlength=3>
			</td>
		</tr>
		<tr>
		   <td nowrap="nowrap" id="tdID"><message:message code="nodeRequestTime" /></td>
			    <td id="tdID">
				<input type="text" style="width: 254px;text-transform: uppercase;" autocomplete="off" 
				size="25" 
				maxlength="7" value="<%=dataAcqProcessCont.getNodeRequestTime() %>" id="txtNodeRequestTime" name="nodeRequestTime" class=" x-form-text x-form-field">
			</td>
			<td nowrap="nowrap" id="tdID"><message:message code="nodeOverrideTime" /></td>
			    <td id="tdID">
				<input type="text" style="width: 254px;text-transform: uppercase;" autocomplete="off" 
				size="25" 
				maxlength="7" value="<%=dataAcqProcessCont.getNodeOverrideTime() %>" id="txtNodeOverrideTime" name="nodeOverrideTime" class=" x-form-text x-form-field">
			</td>
		</tr>
	</table>
	
<% if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length() > 0){
	if("F".equalsIgnoreCase(strSeverity)){%>
		<script>
		actionType = '<%=ValidationUtil.isValid(dataAcqProcessCont.getPreviousActionType())? dataAcqProcessCont.getPreviousActionType() : actionType%>';
		<%if(exceptionCode.getErrorCode()==16){%>
			actionType = 'Delete';
		<%}%>
		$.msgBox({
				title:"<message:message code='error' javaScriptEscape='true' />",
			    content:"<%=strResult%>",
			    type:"error"
			});
		</script>	
	<%}else if("S".equalsIgnoreCase(strSeverity)){%>
		<script>
			$.msgBox({
			    title:"<message:message code='success' javaScriptEscape='true'/>",
			    content:"<%=strResult%>"
			});
			var limit = document.frmDataAcqProcessCont.elements.length;
			for (i=0;i<limit;i++) {
				document.frmDataAcqProcessCont.elements[i].disabled = true;
			}
		</script>
<%}}%>
<% if(!"Clear".equalsIgnoreCase(actionType) && !"Add".equalsIgnoreCase(actionType)){%>
	<script type="text/javascript">
		disableKeyFields(true);
	</script>
<%}%>
<script type="text/javascript">
$(function() {
	$('#txtNodeOverrideTime').datepick();
	$('#txtNodeRequestTime').datepick();
	$('#txtAdfEndDay').datepick();
	$('#txtAdfNextDay').datepick();
	$('#txtAdfStartDay').datepick();
});
fnUpdateRestrication();
document.getElementById('idPreviousActionType').value = actionType;
 </script>
</form>
</div>
  
<%if (actionType.equals("Clear") != true && (strSeverity == "S" || strSeverity == "")) {%>
 		<div width="100%" id="divMakerVerifier1">
		<div id="divMakerVerifierInner">
				<table border="0"  cellpadding="0" cellspacing="0"  id="makerTable1" width="98%">
					<tr style="background-color: #C9D8EB;">
						<td nowrap width="43.3%" style="padding-left:10px;padding-top:3px;padding-bottom:3px;">
							<b><message:message code="maker"/>&nbsp;&nbsp;&nbsp;:&nbsp;&nbsp;</b>
							<% if (dataAcqProcessCont.getMaker() != 0){%> <%=dataAcqProcessCont.getMaker()%> 
							<input type="hidden" name="htxtmainverifier" value="<%=dataAcqProcessCont.getMaker()%>"/><%}%>					
						</td>
						<td nowrap width="33.3%" style="padding-top:3px;padding-bottom:3px;">
							<b><message:message code="name"/>&nbsp;:&nbsp;&nbsp;</b>
							<% if (dataAcqProcessCont.getMaker() != 0){%> <%=dataAcqProcessCont.getMakerName()%> <%}%>
							<input type="hidden" name="makerName" value="<%=dataAcqProcessCont.getMakerName()%>"/>
						</td>
						<td nowrap style="float: right;padding-top:3px;padding-bottom:3px; padding-right: 10px;">
							<div style="width:190px;text-align: left;">
								<b><message:message code="dateCreated"/>&nbsp;&nbsp;:&nbsp;&nbsp;</b>
								<%=dataAcqProcessCont.getDateCreation()%>
								<input type="hidden" name="dateCreation" value="<%=dataAcqProcessCont.getDateCreation()%>"/>
							</div>
						</td>
					</tr>
			</table>
			<table border="0"  cellpadding="0" cellspacing="0"  id="makerTable1" width="98%">
					<tr style="background-color: #C9D8EB;">
					<td nowrap width="43.3%" style="padding-left:10px;padding-top:3px;padding-bottom:3px;">
						<b><message:message code="verifier" />&nbsp;:&nbsp;&nbsp;</b>
						<%if (dataAcqProcessCont.getVerifier() != 0){%> <%=dataAcqProcessCont.getVerifier()%> 
						<input type="hidden" name="htxtmainverifier" value="<%=dataAcqProcessCont.getVerifier()%>"/><%}%>					
					</td>
					<td nowrap width="33.3%" style="padding-top:3px;padding-bottom:3px;">
						<b><message:message code="name" />&nbsp;:&nbsp;&nbsp;</b>
						<% if (dataAcqProcessCont.getVerifier() != 0){%> <%=dataAcqProcessCont.getVerifierName()%> <%}%>
						<input type="hidden" name="verifierName" value="<%=dataAcqProcessCont.getVerifierName()%>"/>
					</td>
					<td nowrap style="float: right;padding-top:3px;padding-bottom:3px; padding-right: 10px;">
						<div style="width:190px;text-align: left;">
							<b><message:message code="dateModified" />&nbsp;:&nbsp;&nbsp;</b>
							<%=dataAcqProcessCont.getDateLastModified()%>
							<input type="hidden" name="dateLastModified" value="<%=dataAcqProcessCont.getDateLastModified()%>"/>
						</div>
					</td>
					</tr>
			</table>
		</div>
  </div>
	<%}%>
	<div id="lightcontentreview" class="white_overlaycontentreview">
		<div class="wowwindow-controlbar">
			<div onclick="lightclosereview();" title="<message:message code="clickToClose"/>" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
			<span class="wowwindow-title"><message:message code="review"/></span>
		</div>
		<div class="slidingDivreview" style="display: block;background-color:#000;height:500px;width:560px;">
		</div>
	</div>
	<div id="fadecontentreview" class="black_overlaycontentreview"></div>
	
	
<div id="lightcontent" class="white_overlaycontent">
	<div class="wowwindow-controlbar">
		<div onclick="lightclose();" title="<message:message code="clickToClose"/>" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
		<div id="show_hide" title="<message:message code="clickToMinimize"/>" style="margin-top:5px;cursor:pointer;" class="x-tool x-tool-toggle "></div>
		<span class="wowwindow-title"><message:message code="query"/></span>
	</div>
	<div class="slidingDiv" style="display: block;background-color:#000;height:500px;width:560px;">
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