<%@include file="taglib_includes.jsp" %>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@page import="com.vision.wb.VisionTablesWb"%>
<%@page import="com.vision.wb.VisionVariablesWb"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.vb.VisionDynamicHashVariablesVb"%>
<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@include file="StringUtils.jsp"%>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<%	/* JSP Variables Initialisation */
  	String actionType = "Clear";
  	String strMakerName       = "";
  	String strResult = "";
  	String strSeverity = "S";
  	int Ctr =0;
	String strVerifierName = "";
	VisionDynamicHashVariablesVb vObjMain = null;
	NumSubTabVb vObjNumTab = null;
	AlphaSubTabVb vObjAlphaTab = null;
	ArrayList arrListRecordIndicator = null;
	ArrayList arrListStatus = null;
	ArrayList arrListVariableType = null;
	ArrayList arrListscriptType = null;
	ExceptionCode exceptionCode = null;
//	VisionTablesWb visionTablesWb = (VisionTablesWb)SpringBeanFinder.lookUp("visionTablesWb");
	HttpSession httpses = request.getSession();
	int queryPopupLength = -1;
	if(session.getAttribute("QueryPopupResult")!=null){
		String listResult =(String) session.getAttribute("QueryPopupResult");
		queryPopupLength = Integer.parseInt(listResult);
	}
	if(httpses.getAttribute("pageLoadValues") != null){
		List list = (ArrayList) httpses.getAttribute("pageLoadValues");
		if (list != null && list.size() > 0) {
		     arrListStatus = (ArrayList) list.get(0);
			arrListRecordIndicator = (ArrayList) list.get(1);
			arrListVariableType = (ArrayList) list.get(2);
			arrListscriptType=(ArrayList) list.get(3);
		}		
	}
	if ("Clear".equalsIgnoreCase(actionType)) {
		vObjMain = new VisionDynamicHashVariablesVb();
	}
	if (request.getAttribute("ExceptionCode") != null) {
		exceptionCode = (ExceptionCode) request
				.getAttribute("ExceptionCode");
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
		vObjMain = (VisionDynamicHashVariablesVb) exceptionCode.getOtherInfo();
		actionType = exceptionCode.getActionType();
	}
	if (request.getAttribute("QueryResults") != null) {
		List queryList = (ArrayList) request
				.getAttribute("QueryResults");
		actionType = (String) queryList.get(0);
		exceptionCode = (ExceptionCode) queryList.get(1);
		vObjMain = (VisionDynamicHashVariablesVb) exceptionCode.getOtherInfo();
		if(exceptionCode.getErrorCode()==16){
			strSeverity = "F";
			strResult = exceptionCode.getErrorMsg();
		}
	}
	String popup = "";
%>
<script type="text/javascript" src="js/jquery.dataTables.js"></script>
<script>
actionSeverity = '<%=strSeverity%>';
var dbStatus = '<%=vObjMain.getVariableStatus()%>';
screenVerificationReqd = '<%=vObjMain.isVerificationRequired()%>';
actionType = '<%=actionType%>';
recordMaker = '<%=vObjMain.getMaker()%>';
recordIndicator = '<%=vObjMain.getRecordIndicator()%>';
function disableKeyFields(disableValue){
	document.frmVisionDynamicHashVariables.txtVariableName.disabled = disableValue;
	document.frmVisionDynamicHashVariables.lstRecordIndicator.disabled = disableValue;
	$('#lstRecordIndicator').trigger("liszt:updated");
	}
function fnClear(){
	$("#txtCsrfPreventionSalt").prop("disabled",false);
	fnSubmitForm("clearVisionDynamicHashVariables.html","frmVisionDynamicHashVariables");
	}
function fnCopy(){
	document.getElementById('idPreviousActionType').value = 'Copy';
	if(document.getElementById("divMakerVerifier1")){
		document.getElementById("divMakerVerifier1").style.display='none';
	}
	fnSetProfile('<%=vObjMain.getRecordIndicator() == -1 ? 0 : vObjMain.getRecordIndicator()%>','Copy','<%=vObjMain.isVerificationRequired()%>','<%=vObjMain.getMaker()%>',currentMaker, pAdd, pModify, pDelete, pInquiry, pVerification);	
	disableKeyFields(false);
}
var ajx_req1;
function fnQuery(){
	$("#txtCsrfPreventionSalt").prop("disabled",false);
	
	$('#txtVariableName').val($('#txtVariableName').val().toUpperCase());
	document.getElementById('lightcontentreview').style.display='none';
	document.getElementById('fadecontentreview').style.display='none';
	
	<%if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length()>0){%>
		sessionStorage.removeItem("popup");
		disableKeyFields(false);
		fnSubmitForm("queryVisionDynamicHashVariables.html","frmVisionDynamicHashVariables");	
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
		queryString = $("#frmVisionDynamicHashVariables").serialize();
	    if(ajx_req1){
		  	ajx_req1.abort();
	   	}
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'queryPopupVisionDynamicHashVariables.html?'+queryString,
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
	isReviewWindowOpen=true;
	var variableNames = '';
	var saltToken = "<c:out value='${csrfPreventionSalt}'/>"
	if(document.getElementById('txtVariableName')){
		variableNames=document.getElementById('txtVariableName').value;
	}
	var queryString='';
	queryString=queryString+'variableName='+variableNames;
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
 	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'reviewVisionDynamicHashVariables.html?'+queryString,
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
function fnValidate(){
$('#txtVariableName').val($('#txtVariableName').val().toUpperCase());
	if(!stringHasValue(document.getElementById('txtVariableName').value)){
		$.msgBox({
		    title:"<message:message code='variableName' javaScriptEscape='true' />",
		    content:"<message:message code='alertPleaseSelectValueForVariableName' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() {document.getElementById('txtVariableName').focus();}
		});
		return false;
	}
	
	if (document.getElementById('lstVariableType').value =='-1'){
		$.msgBox({
		    title:"<message:message code='variableType' javaScriptEscape='true' />",
		    content:"<message:message code='alertPleaseSelectValueForVariableType' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { 
		    $('#lstVariableType').chosen().trigger("liszt:activate");
		    document.getElementById('lstVariableType').focus(); }
		});
		return false;
	}
	if (document.getElementById('lstScriptType').value =='-1'){
		$.msgBox({
		    title:"<message:message code='scriptType' javaScriptEscape='true' />",
		    content:"<message:message code='alertPleaseSelectValueForScriptType' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { 
		    $('#lstScriptType').chosen().trigger("liszt:activate");
		    document.getElementById('lstScriptType').focus(); }
		});
		return false;
	}
    /* if(document.getElementById('lstVariableType').value=="2" && document.getElementById('lstScriptType').value !='MACROVAR'){
		$.msgBox({
			    title:"<message:message code='scriptType' javaScriptEscape='true' />",
			    content:"<message:message code='alertPleaseSelectValueasMicroVariables' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstScriptType').chosen().trigger("liszt:activate");
			    document.getElementById('lstScriptType').focus(); }
			});
			return false;
	
	}
	if(document.getElementById('lstVariableType').value!="2" && document.getElementById('lstScriptType').value =='MACROVAR'){
		$.msgBox({
			    title:"<message:message code='variableType' javaScriptEscape='true' />",
			    content:"<message:message code='alertPleaseSelectValueasMicroVariables' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstVariableType').chosen().trigger("liszt:activate");
			    document.getElementById('lstVariableType').focus(); }
			});
			return false;
	
	} */
	if(!stringHasValue(document.getElementById('txtVariableScript').value)){
		$.msgBox({
		    title:"Variable Script",
		    content:"Please Select Value for Variable Script",
		    type:"error",
		    afterClose: function() {document.getElementById('txtVariableScript').focus();}
		});
		return false;
	}
	if(document.getElementById('lstVariableStatus').value =='-1'){
		document.getElementById('lstVariableStatus').value = '0';
		$('#lstVariableStatus').trigger("liszt:updated");
	}
	return true;
}
function fnAdd(){
	if(fnValidate()){
		if(document.getElementById('lstVariableStatus').value != 0){
			$.msgBox({
			    title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertAdditionofonlyactiverecordisallowed' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstVariableStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstVariableStatus').focus(); }
			});
			return;
		}
		fnSubmitForm("addVisionDynamicHashVariables.html","frmVisionDynamicHashVariables");
	}
}
function fnModify(){
	if(fnValidate()){
		if(dbStatus == 9 && document.getElementById('lstVariableStatus').value == 9){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertCannotmodifyadeletedrecord' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstVariableStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstVariableStatus').focus(); }
			});			
			return false;
		}
		if(document.getElementById('lstRecordIndicator').value == 3){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertDeletePendingrecordscannotbemodified' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstVariableStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstVariableStatus').focus(); }
			});
			return false;
		}
		if(document.getElementById('lstVariableStatus').value == 9){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertDeleteStatuscannotbesetthroughModifyoption' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() {
			    $('#lstVariableStatus').chosen().trigger("liszt:activate"); 
			    document.getElementById('lstVariableStatus').focus(); }
			});
			return false;
		}
		if ((!(dbStatus == 0)) && (!(document.getElementById('lstVariableStatus').value == 0))){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertModifyallowedonlyforActiveRecord' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstVariableStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstVariableStatus').focus(); }
			});
			return false;
		}
		if(document.getElementById('lstRecordIndicator').selectedItem && document.getElementById('lstRecordIndicator').value == 2 
				&& document.getElementById('lstVariableStatus').selectedItem && (document.getElementById('lstVariableStatus').value == 1 
						|| document.getElementById('lstVariableStatus').value == 9 || document.getElementById('lstVariableStatus').value == 2)){
			document.getElementById('lstVariableStatus').focus();
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertOnlyactiverecordisallowedforAddPending' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstVariableStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstVariableStatus').focus(); }
			});
			return false;
		}
		if(document.getElementById('lstRecordIndicator').value==2 && document.getElementById('lstVariableStatus').value !=0)
			{
				$.msgBox({
					title:"<message:message code='status' javaScriptEscape='true' />",
				    content:"<message:message code='alertOnlyactiverecordisallowedforAddPending' javaScriptEscape='true' />",
				    type:"error",
				    afterClose: function() { 
				    $('#lstVariableStatus').chosen().trigger("liszt:activate");
				    document.getElementById('lstVariableStatus').focus(); }
				});
				return false;
			} 
			
		if(document.getElementById('lstRecordIndicator').selectedItem && document.getElementById('lstRecordIndicator').value == -1 
				&& document.getElementById('lstVariableStatus').value != 0){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertAdditionofonlyactiverecordisallowed' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstVariableStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstVariableStatus').focus(); }
			});
			return false;
		}
		fnSubmitForm("modifyVisionDynamicHashVariables.html","frmVisionDynamicHashVariables");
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
		fnSubmitForm("deleteVisionDynamicHashVariables.html","frmVisionDynamicHashVariables");
	}
}
function fnApprove(){
	if(fnValidate()){
		fnSubmitForm("approveVisionDynamicHashVariables.html","frmVisionDynamicHashVariables");
	}
}
function fnReject(){
	if(fnValidate()){
		fnSubmitForm("rejectVisionDynamicHashVariables.html","frmVisionDynamicHashVariables");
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
	fnSubmitForm("queryVisionDynamicHashVariables.html","frmVisionDynamicHashVariables");
}

$(document).ready(function() {

	var cenH=$('#center').parent().height();
	var mvH=0;
	if($('#divMakerVerifierInner').length>0){
		mvH=$('#divMakerVerifierInner').height();
	}
	var dataH=cenH - mvH+"px";
	$('#mainDiv').css('height',dataH);
	
	
	if(document.getElementById('lstScriptType').value=="MACROVAR"){
	    document.getElementById('imgVariableScript').style.display = "Block";
	}else{
	    document.getElementById('imgVariableScript').style.display = "none";
	} 
});

function fnvariableScriptLinkLevel(){
	var queryString='';
	var variableScript ="";
	var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
	if(stringHasValue(document.getElementById('txtVariableScript').value)){
	variableScript = document.getElementById('txtVariableScript').value;
	}
    	queryString=queryString+'&variableScript='+variableScript;
    	queryString=queryString+'&csrfPreventionSalt='+saltToken;
	 document.getElementById('lightcontentreview').style.display='none';
	   if(ajx_req1){
	    ajx_req1.abort();
	   }
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'DynamicHashVariablesValidate.html?',
		    type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		    data:queryString,
		    beforeSend: function (){
		 	  		document.getElementById('lightcontentSelection').style.display='none';
					document.getElementById('fadecontentSelection').style.display='none';	
	           		showProgressBar();
	        }, complete: function (){
		          	hideProgressBar();
	        		document.getElementById('lightcontentSelection').style.display='block';
					document.getElementById('fadecontentSelection').style.display='block';
					var w=$('#center').parent().width();
					var aw=(w-520)/2;
					$('#lightcontentSelection').css('width','520px');
					$('.white_overlaycontentreviewselection').css('left',aw);
					$('.white_overlaycontentreviewselection').css('right',aw);
					$('.white_overlaycontentreviewselection').css('top','');
					$('.white_overlaycontentreviewselection').removeClass("top");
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
        	},success: function(output) {
	     			if(output!="" && output!="0"){
	     				 $('#lightcontentSelection').html(output);
	       			 }
	   		 }
	 });
}
function fnvariableType(fieldID,tarField1,tarField2,tarField3,tarField4){ 
	if(fieldID == "lstScriptType"){
		if("2"==document.getElementById(fieldID).value ||'MACROVAR'==document.getElementById(fieldID).value){
			document.getElementById(tarField1).style.display = "block";
			if(document.getElementById(tarField2))
				document.getElementById(tarField2).style.display = "block";
			document.getElementById(tarField3).value='';
			if(document.getElementById(tarField4))
				document.getElementById(tarField4).value='';
		}else{
			document.getElementById(tarField1).style.display = "none";
			if(document.getElementById(tarField2))
				document.getElementById(tarField2).style.display = "none";
			document.getElementById(tarField3).value='';
			if(document.getElementById(tarField4))
				document.getElementById(tarField4).value='';
		}
	}
}

</script>

 <div id="mainDiv">
    <form action="post" name="frmVisionDynamicHashVariables" id="frmVisionDynamicHashVariables">
	<input type="hidden" id="popup" name="popup" />
    <input type="hidden" id="idPreviousActionType" name="previousActionType"/>
	<input type="hidden" name="dateCreation" value="<%=vObjMain.getDateCreation()%>"/>
	<input type="hidden" name="dateLastModified" value="<%=vObjMain.getDateLastModified()%>"/>
	<input type="hidden" name="maker" value="<%=vObjMain.getMaker()%>"/>
	<input type="hidden" name="verifier" value="<%=vObjMain.getVerifier()%>"/>
    <input type="hidden" name="csrfPreventionSalt" id="txtCsrfPreventionSalt" value="<c:out value='${csrfPreventionSalt}'/>"/>
	<table border="0" id="tableID" width="50%" cellpadding="0"
		cellspacing="1">
		<tr>
			<td nowrap><message:message code="recordIndicator" /></td>
			<td>
					<select  class='chosen-select' name="recordIndicator" id="lstRecordIndicator"
						style="width:  384px;">
						<option selected value="-1"><message:message code="select"/></option>
						<%for (Ctr = 0; Ctr < arrListRecordIndicator.size(); Ctr++) {
							vObjNumTab = (NumSubTabVb) arrListRecordIndicator.get(Ctr);
							if (vObjMain.getRecordIndicator() == vObjNumTab.getNumSubTab()) {%>
						<option Selected value="<%=vObjNumTab.getNumSubTab()%>">
							<%=vObjNumTab.getDescription().trim()%></option>
						<%} else {%>
							<option value="<%=vObjNumTab.getNumSubTab()%>">
							<%=vObjNumTab.getDescription().trim()%></option>
						<%}}%>
					</select>
				</td>
		</tr>
		<tr>
			<td id="tdID" nowrap><message:message code="status" /></td>
			<td id="tdID">
					<select class='chosen-select' name="variableStatus" id="lstVariableStatus" style="width:  384px;">
						<option value="-1"><message:message code="select"/></option>
						<%for (Ctr = 0; Ctr < arrListStatus.size(); Ctr++) {
							vObjNumTab = (NumSubTabVb) arrListStatus.get(Ctr);
							if (vObjMain.getVariableStatus() == vObjNumTab.getNumSubTab()) {%>
						<option Selected value="<%=vObjNumTab.getNumSubTab()%>">
							<%=vObjNumTab.getDescription().trim()%></option>
						<%} else {%>
						<option value="<%=vObjNumTab.getNumSubTab()%>">
							<%=vObjNumTab.getDescription().trim()%></option>
						<%}}%>
					</select>
				</td>
		</tr>
		<tr>
			<td id="tdID" nowrap><message:message code="variableName" />&nbsp;<span style="color: red;">*</span></td>
			<td id="tdID"><input class=" x-form-text x-form-field"
				name="variableName" id="txtVariableName"
				value="<%=vObjMain.getVariableName()%>" maxlength="50"
			    onkeypress="return fnEnterAlphaNumberSpecialChars(event, this,'_');" 
				onBlur="fnEnterAlphaNumberSpecialChars(event, this,'_');fnTrimText()"
				style="width: 375px;text-transform: uppercase;" 
				type="text" size="25" autocomplete="off"
				></td>
		</tr>
		<tr>
			<td id="tdID" nowrap><message:message code="variableType" /></td>
			<td id="tdID">
					<select  class='chosen-select' name="variableType" id="lstVariableType" style="width:  384px;" onchange="fnvariableType('lstVariableType','imgVariableScript','','txtVariableScript','');">
						<option value="-1"><message:message code="select"/></option>
						<%for (Ctr = 0; Ctr < arrListVariableType.size(); Ctr++) {
							vObjNumTab = (NumSubTabVb) arrListVariableType.get(Ctr);
							if (vObjMain.getVariableType() == vObjNumTab.getNumSubTab()) {%>
						<option Selected value="<%=vObjNumTab.getNumSubTab()%>">
							<%=vObjNumTab.getDescription().trim()%></option>
						<%} else {%>
						<option value="<%=vObjNumTab.getNumSubTab()%>">
							<%=vObjNumTab.getDescription().trim()%></option>
						<%}}%>
					</select>
				</td>
		</tr>
		<tr>
		<td nowrap id="tdID"><message:message code="scriptType"/></td>
			<td id="tdID">
				<select class='chosen-select' name="scriptType" id="lstScriptType" style="width:384px;" onchange="fnvariableType('lstScriptType','imgVariableScript','','txtVariableScript','');">
				<option value="-1"><message:message code="select" /></option>
				<% for (Ctr = 0; Ctr < arrListscriptType.size(); Ctr++){
					vObjAlphaTab = (AlphaSubTabVb) arrListscriptType.get(Ctr);
					if (vObjMain.getScriptType().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
						<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
					<%}else{%>
						<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
					<%}}%>
				</select>
			</td>
		</tr>
		<tr>
		<td id="tdID" nowrap><message:message code="variableScript"/></td>
		 <td id="tdID">
				<textarea name="variableScript" onblur="fnTrimText()" class="txt" 
            style="width :378px;height:100px;border: 1px solid #29abe1;font-color:#000;overflow: auto;border-width: 1px;float:left; " 
			id="txtVariableScript" cols="85" rows="12" maxlength="4000"><%=vObjMain.getVariableScript()!=null?vObjMain.getVariableScript():""%></textarea>
			<img src="images/Macro_Variable.png" id='imgVariableScript' class="magMacrovariable"style="cursor:pointer;display: none;float:left; margin:42px 0px 0px 3px;" onclick="fnvariableScriptLinkLevel()"/>
		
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
	
	<% if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length() > 0){
		if("F".equalsIgnoreCase(strSeverity)){%>
			<script>
			actionType = '<%=vObjMain.getPreviousActionType()%>';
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
				var limit = document.frmVisionDynamicHashVariables.elements.length;
				for (i=0;i<limit;i++) {
					document.frmVisionDynamicHashVariables.elements[i].disabled = true;
				}
			</script>
	<%}}%>
	<% if(!"Clear".equalsIgnoreCase(actionType) && !"Add".equalsIgnoreCase(actionType)){%>
    <script type="text/javascript">
		disableKeyFields(true);
	</script>
	<% }%>

<script type="text/javascript">
	document.getElementById('idPreviousActionType').value = actionType;
</script>

<!--  Add/Modify PopUP -->
	<div id="lightcontentSelection" class="white_overlaycontentreviewselection" style="left: 20%;border:3px solid #34549A !important; ">
		 <div class="wowwindow-controlbar">
		  <div onclick="lightclosereview();"
		   style="cursor: pointer; background-position: 0px 0px !important; margin-top: 5px;"
		   class="x-tool x-tool-toggle x-tool-collapse-west"></div>
		  <span class="wowwindow-title"><message:message code="dynamichashvariablevaliade" /></span>
		 </div>
		 <div class="slidingDivSelection"
		  style="display: block; background-color: #000; height: 200px; width: 560px;">
		 </div>
	</div>
	<div id="fadecontentSelection" class="black_overlaycontentselection"></div>	
	
	<div id="lightcontentreview" class="white_overlaycontentreview">
		<div class="wowwindow-controlbar">
			<div onclick="lightclosereview();" title="<message:message code="clickToClose"/>" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
			<span class="wowwindow-title"><message:message code="dynamichashvariablevaliade"/><message:message code='review'/></span>
		</div>
		<div class="slidingDivreview" style="display: block;background-color:#000;height:500px;width:560px;">
		</div>
	</div>
	<div id="fadecontentreview" class="black_overlaycontentreview"></div>
<div id="lightcontent" class="white_overlaycontent">
	<div class="wowwindow-controlbar">
		<div onclick="lightclose();" title="<message:message code="clickToClose"/>" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
		<div id="show_hide" style="margin-top:5px;cursor:pointer;" class="x-tool x-tool-toggle "></div>
		<span class="wowwindow-title"><message:message code="dynamichashvariablevaliade"/>&nbsp;<message:message code="query"/></span>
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
<style type="text/css">
#navtext {
	position:inherit;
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