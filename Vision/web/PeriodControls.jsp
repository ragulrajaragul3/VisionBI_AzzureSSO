<%@page import="com.vision.util.ValidationUtil"%>
<%@include file="taglib_includes.jsp" %>
<%@include file="MagnifierFunction.jsp"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@page import="com.vision.wb.VisionVariablesWb"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.vb. PeriodControlsVb"%>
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
	String strVerifierName    = "";
	ExceptionCode exceptionCode = null;
	PeriodControlsVb  periodControlsVb = null;
	NumSubTabVb vObjNumTab   = null;
	AlphaSubTabVb vObjAlphaTab = null;
	ArrayList statusArrayC = null;
	ArrayList recordIArrayC = null;
	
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
		}		
	}
	if("Clear".equalsIgnoreCase(actionType)){
		 periodControlsVb = new  PeriodControlsVb();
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
		 periodControlsVb = ( PeriodControlsVb)exceptionCode.getOtherInfo();
		actionType = exceptionCode.getActionType();
	}
	if(request.getAttribute("QueryResults") != null){
		List queryList = (ArrayList)request.getAttribute("QueryResults");
		actionType = (String)queryList.get(0);
		exceptionCode = (ExceptionCode)queryList.get(1);
		 periodControlsVb = ( PeriodControlsVb)exceptionCode.getOtherInfo();
		 if(exceptionCode.getErrorCode()==16){
				strSeverity = "F";
				strResult = exceptionCode.getErrorMsg();
			}
	}
	String popup  ="";
	String strYear = periodControlsVb.getYear() == 0 ? "" : periodControlsVb.getYear()+"";
	String stMonth = periodControlsVb.getMonth() == 0 ? "" : periodControlsVb.getMonth()+"";
	String stNoOfDays = periodControlsVb.getNoOfDays() == 0 ? "" : periodControlsVb.getNoOfDays()+"";
	%>
<script type="text/javascript" src="js/jquery.dataTables.js"></script>
<script>
var dbStatus = '<%=periodControlsVb.getDbStatus()%>';
screenVerificationReqd = '<%= periodControlsVb.isVerificationRequired()%>';
actionType = '<%=actionType%>';
actionSeverity = 'S';
recordMaker = '<%= periodControlsVb.getMaker()%>';
recordIndicator = '<%= periodControlsVb.getRecordIndicator()%>';
var intInitIndex = '1'
actionSeverity = '<%=strSeverity%>';
function disableKeyFields(disableValue){
	document.frmPeriodControls.txtMonth.disabled = disableValue;
	document.frmPeriodControls.txtYear.disabled = disableValue;	
	document.frmPeriodControls.lstRecordIndicator.disabled = disableValue;
	$('#lstRecordIndicator').trigger("liszt:updated");
}
function fnClear(){
	$("#txtCsrfPreventionSalt").prop("disabled",false);
	fnSubmitForm("clearPeriodControls.html","frmPeriodControls");
}
function fnCopy(){
	document.getElementById('idPreviousActionType').value = 'Copy';
	if(document.getElementById("divMakerVerifier1")){
		document.getElementById("divMakerVerifier1").style.display='none';
	}
	fnSetProfile('<%= periodControlsVb.getRecordIndicator() == -1 ? 0 :  periodControlsVb.getRecordIndicator()%>','Copy','<%= periodControlsVb.isVerificationRequired()%>','<%= periodControlsVb.getMaker()%>',currentMaker, pAdd, pModify, pDelete, pInquiry, pVerification, actionSeverity);	
	disableKeyFields(false);
}
var ajx_req1;
function fnQuery(){
	document.getElementById('lightcontentreview').style.display='none';
	document.getElementById('fadecontentreview').style.display='none';
	<%if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length()>0){%>
		sessionStorage.removeItem("popup");
		disableKeyFields(false);
		$("#txtCsrfPreventionSalt").prop("disabled",false);
		fnSubmitForm("queryPeriodControls.html","frmPeriodControls");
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
		queryString = $("#frmPeriodControls").serialize();
	    if(ajx_req1){
		  	ajx_req1.abort();
	   	}
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'queryPopupPeriodControls.html?'+queryString,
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
	var year = '';
	var month = '';	
	if(document.getElementById('txtYear')){
		year=document.getElementById('txtYear').value;
	}
	
	if(document.getElementById('txtMonth')){
		month=document.getElementById('txtMonth').value;
	}	
	var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
	var queryString='';
	
	queryString=queryString+'&year='+year;
	queryString=queryString+'&month='+month;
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
 	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'reviewPeriodControls.html?'+queryString,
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
	if(!stringHasValue(document.getElementById('txtYear').value)){
		$.msgBox({
		    title:"<message:message code='year' javaScriptEscape='true' />",
		    content:"<message:message code='alertPleaseEnterValueForYear' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() {document.getElementById('txtYear').focus();}
		});
		return false;
	}
	 if( ((parseInt(document.getElementById('txtYear').value))<=1900) || (parseInt(document.getElementById('txtYear').value)>=2100) ){
		
		$.msgBox({
		    title:"<message:message code='year' javaScriptEscape='true' />",
		    content:"<message:message code='alertPleaseEnterValidYea,YearMustBeWithin' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() {document.getElementById('txtYear').focus();}
		});
		return false;
	} 
	if (!stringHasValue(document.getElementById('txtMonth').value)){
		$.msgBox({
		    title:"<message:message code='month' javaScriptEscape='true' />",
		    content:"<message:message code='alertPleaseEnterValueForMonth' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById("txtMonth").focus(); }
		});		
		return false;
    }
    if (parseInt(document.getElementById("txtMonth" ).value)<1  || parseInt(document.getElementById("txtMonth").value) > 12){
		$.msgBox({
		    title:"<message:message code='month' javaScriptEscape='true' />",
		    content:"<message:message code='alertMonthShouldBe' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById("txtMonth").focus(); }
		});		
		return false;
    }
	if(!stringHasValue(document.getElementById('txtNoOfDays').value)){
		$.msgBox({
			title:"<message:message code='NoOfDays' javaScriptEscape='true' />",
		    content:"<message:message code='alertNoOfDays' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('txtNoOfDays').focus(); }
		});
		return false;
	}
	if (parseInt(document.getElementById("txtNoOfDays" ).value)<0  || parseInt(document.getElementById("txtNoOfDays").value) > 31){
		$.msgBox({
		    title:"<message:message code='NoOfDays' javaScriptEscape='true' />",
		    content:"<message:message code='alertNoOfDaysShouldbe' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById("txtNoOfDays").focus(); }
		});		
		return false;
    }
	if(!stringHasValue(document.getElementById('txtGlobalTaxRate').value)){
		$.msgBox({
			title:"<message:message code='GlobalTaxRate' javaScriptEscape='true' />",
		    content:"<message:message code='alertGlobalTaxRate' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('txtGlobalTaxRate').focus(); }
		});
		return false;
	}
	
		if(!stringHasValue(document.getElementById('txtCapitalPoolRate').value)){
			$.msgBox({
				title:"<message:message code='CapitalPoolRate' javaScriptEscape='true' />",
			    content:"<message:message code='alertCapitalPoolRate' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { document.getElementById('txtCapitalPoolRate').focus(); }
			});
			return false;
		}
	
		if(!stringHasValue(document.getElementById('txtReportingDate').value)){
			$.msgBox({
				title:"<message:message code='ReportingDate' javaScriptEscape='true' />",
			    content:"<message:message code='alertReportingDate' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { document.getElementById('txtReportingDate').focus(); }
			});
			return false;
		}
	if(document.getElementById('lstPcStatus').value =='-1'){
		document.getElementById('lstPcStatus').value = '0';
		$('#lstPcStatus').trigger("liszt:updated");
	}
	return true;
}
function fnAdd(){
	if(fnValidate()){
		if(document.getElementById('lstPcStatus').value != 0){
			$.msgBox({
			    title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertAdditionofonlyactiverecordisallowed' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstPcStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstPcStatus').focus(); }
			});
			return;
		}
		fnSubmitForm("addPeriodControls.html","frmPeriodControls");
	}
}
function fnModify(){
	if(fnValidate()){
		if(dbStatus == 9 && document.getElementById('lstPcStatus').value == 9){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertCannotmodifyadeletedrecord' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstPcStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstPcStatus').focus(); }
			});			
			return false;
		}
		if(document.getElementById('lstRecordIndicator').value == 3){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertDeletePendingrecordscannotbemodified' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstPcStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstPcStatus').focus(); }
			});
			return false;
		}
		if(document.getElementById('lstPcStatus').value == 9){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertDeleteStatuscannotbesetthroughModifyoption' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstPcStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstPcStatus').focus(); }
			});
			return false;
		}
		if ((!(dbStatus == 0)) && (!(document.getElementById('lstPcStatus').value == 0))){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertModifyallowedonlyforActiveRecord' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstPcStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstPcStatus').focus(); }
			});
			return false;
		}
		if(document.getElementById('lstRecordIndicator').selectedItem && document.getElementById('lstRecordIndicator').value == 2 
				&& document.getElementById('lstPcStatus').selectedItem && (document.getElementById('lstPcStatus').value == 1 
						|| document.getElementById('lstPcStatus').value == 9 || document.getElementById('lstPcStatus').value == 2)){
			document.getElementById('lstPcStatus').focus();
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertOnlyactiverecordisallowedforAddPending' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstPcStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstPcStatus').focus(); }
			});
			return false;
		}
		if(document.getElementById('lstRecordIndicator').value == 2 && document.getElementById('lstPcStatus').value !=0){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertOnlyactiverecordisallowedforAddPending' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstPcStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstPcStatus').focus(); }
			});
			return false;
		}
		if(document.getElementById('lstRecordIndicator').selectedItem && document.getElementById('lstRecordIndicator').value == -1 
				&& document.getElementById('lstPcStatus').value != 0){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertAdditionofonlyactiverecordisallowed' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstPcStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstPcStatus').focus(); }
			});
			return false;
		}
		fnSubmitForm("modifyPeriodControls.html","frmPeriodControls");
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
		fnSubmitForm("deletePeriodControls.html","frmPeriodControls");
	}
}
function fnApprove(){
	if(fnValidate()){
		fnSubmitForm("approvePeriodControls.html","frmPeriodControls");
	}
}
function fnReject(){
	if(fnValidate()){
		fnSubmitForm("rejectPeriodControls.html","frmPeriodControls");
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
	fnSubmitForm("queryPeriodControls.html","frmPeriodControls");
}

$(document).ready(function() {

	var cenH=$('#center').parent().height();
	var mvH=0;
	if($('#divMakerVerifierInner').length>0){
		mvH=$('#divMakerVerifierInner').height();
	}
	var dataH=cenH - mvH+"px";
	$('#mainDiv').css('height',dataH);
});
</script>
<div id="mainDiv">
<form  action="post" name="frmPeriodControls" id="frmPeriodControls">
<input type="hidden" id="popup" name="popup"/>
<input type="hidden" id="idPreviousActionType" name="previousActionType"/>
<input type="hidden" name="dateCreation" value="<%=periodControlsVb.getDateCreation()%>"/>
<input type="hidden" name="dateLastModified" value="<%=periodControlsVb.getDateLastModified()%>"/>
<input type="hidden" name="maker" value="<%=periodControlsVb.getMaker()%>"/>
<input type="hidden" name="verifier" value="<%=periodControlsVb.getVerifier()%>"/>
<input type="hidden" name="csrfPreventionSalt" id="txtCsrfPreventionSalt" value="<c:out value='${csrfPreventionSalt}'/>"/>

<table border="0"  id="tableID"  width="100%" cellpadding="0" cellspacing="1">
<tbody>
	<tr>
		<td nowrap><message:message code="recordIndicator" /></td>
		<td >
	       <select class='chosen-select'  name="recordIndicator" id="lstRecordIndicator" style="width:262px;">
	      <option selected value="-1"><message:message code="select"/></option>
	       <% for (Ctr = 0; Ctr < recordIArrayC.size(); Ctr++){
				vObjNumTab = (NumSubTabVb) recordIArrayC.get(Ctr);
				if ( periodControlsVb.getRecordIndicator()== vObjNumTab.getNumSubTab()){%>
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
				<select class='chosen-select'  name="pcStatus" id="lstPcStatus" style="width:262px;">
				<option value="-1"><message:message code="select"/></option>
				<% for (Ctr = 0; Ctr < statusArrayC.size(); Ctr++){
					vObjNumTab = (NumSubTabVb) statusArrayC.get(Ctr);
					if ( periodControlsVb. getPcStatus()== vObjNumTab.getNumSubTab()){%>
						<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
					<%}else{%>
						<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
					<%}}%>
				</select>
		</td>
	</tr>
	<tr>
		<td nowrap id="tdID"><message:message code="year" />&nbsp;<span style="color:red;">*</span></td>
		 <td id="tdID">
			<input type="text" style="width: 254px; text-align: right; text-transform: uppercase" autocomplete="off" size="25" 
			 onkeypress="return blockNonNumbers(this, event, false, false);" onKeyUp="blockNonNumbers(this, event, false, false);"  
			maxlength="4" value="<%= strYear%>" id="txtYear" name="year" class=" x-form-text x-form-field">

		</td>
	</tr>
	<tr>
		<td nowrap id="tdID"><message:message code="month" />&nbsp;<span style="color:red;">*</span></td>
		 <td id="tdID">
			<input type="text" style="width: 254px; text-align: right; text-transform: uppercase;" autocomplete="off" size="25"  
			onkeypress="return blockNonNumbers(this, event, false, false);" onKeyUp="blockNonNumbers(this, event, false, false);" 
			maxlength="2" value="<%=stMonth%>" id="txtMonth" name="month" class=" x-form-text x-form-field">
			
		</td>
		<td nowrap id="tdID"><message:message code="PcRate1" /></td>
		 <td id="tdID">
			<input type="text" style="width: 254px;text-align: right; text-transform: uppercase" autocomplete="off" 
			size="25"  onfocus="replaceingComma(event);"onKeyPress="return blockNonNumbers(this, event, true, false);" onBlur="extractNumber(this,2,7,false);fnAddComma(this, 7);" onKeyUp="extractNumber(this,2,7,false); blockNonNumbers(this, event, false, false);addZeroDecimal(this)" 
			maxlength="10" value="<%=periodControlsVb.getPcRate1()%>" id="txtPcRate1" name="pcRate1" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>
		<td nowrap id="tdID"><message:message code="NoOfDays" /></td>
		 <td id="tdID">
			<input type="text" style="width: 254px;text-align: right; text-transform: uppercase" autocomplete="off" 
			size="25" onkeypress="return blockNonNumbers(this, event, false, false);" onKeyUp="blockNonNumbers(this, event, false, false);"
			maxlength="3" value="<%= stNoOfDays%>" id="txtNoOfDays" name="noOfDays" class=" x-form-text x-form-field">
		</td>
		<td nowrap id="tdID"><message:message code="PcRate2" /></td>
		 <td id="tdID">
			<input type="text" style="width: 254px;text-align: right; text-transform: uppercase" autocomplete="off" 
			size="25"  onfocus="replaceingComma(event);"  onKeyPress="return blockNonNumbers(this, event, true, false);" onBlur="extractNumber(this,2,7,false);fnAddComma(this, 7);" onKeyUp="extractNumber(this,2,7,false); blockNonNumbers(this, event, false, false);addZeroDecimal(this)" 
			maxlength="10" value="<%= periodControlsVb.getPcRate3()%>" id="txtPcRate2" name="pcRate2" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>
		<td nowrap id="tdID"><message:message code="GlobalTaxRate" /></td>
		 <td id="tdID">
			<input type="text" style="width: 254px;text-align: right; text-transform: uppercase" autocomplete="off" 
			size="25"  onfocus="replaceingComma(event);" onKeyPress="return blockNonNumbers(this, event, true, false);replaceingComma(event);" onBlur="extractNumber(this,2,4,false);fnAddComma(this, 4); " onKeyUp="extractNumber(this,2,4,false);addZeroDecimal(this)"
			maxlength="7" value="<%= periodControlsVb.getGlobalTaxRate()%>" id="txtGlobalTaxRate" name="globalTaxRate" class=" x-form-text x-form-field">
		</td>
		<td nowrap id="tdID"><message:message code="PcRate3" /></td>
		 <td id="tdID">
			<input type="text" style="width: 254px; text-align: right; text-transform: uppercase" autocomplete="off" 
			size="25" onfocus="replaceingComma(event);" onKeyPress="return blockNonNumbers(this, event, true, false);" onBlur="extractNumber(this,2,7,false);fnAddComma(this, 7);" onKeyUp="extractNumber(this,2,7,false);blockNonNumbers(this, event, false, false);addZeroDecimal(this)" 
			maxlength="10" value="<%= periodControlsVb.getPcRate3()%>" id="txtPcRate3" name="pcRate3" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>
		<td nowrap id="tdID"><message:message code="CapitalPoolRate" /></td>
		 <td id="tdID">
			<input type="text" style="width: 254px; text-align: right; text-transform: uppercase" autocomplete="off" 
			size="25" onfocus="replaceingComma(event);" onKeyPress="return blockNonNumbers(this, event, true, false);replaceingComma(event);" onBlur="extractNumber(this,2,4,false);fnAddComma(this, 4);" onKeyUp="extractNumber(this,2,4,false);addZeroDecimal(this)"
			maxlength="7" value="<%= periodControlsVb.getCapitalPoolRate()%>" id="txtCapitalPoolRate" name="capitalPoolRate" class=" x-form-text x-form-field">
		</td>
		<td nowrap id="tdID"><message:message code="PcField4" /></td>
		 <td id="tdID">
			<input type="text" style="width: 254px;text-transform: uppercase" autocomplete="off" 
			size="25" onblur="fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);"
			maxlength="15" value="<%= periodControlsVb.getPcField4()%>" id="txtPcField4" name="pcField4" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>
		<td nowrap id="tdID"><message:message code="ReportingDate" /></td>
		 <td id="tdID">
			<input type="text" style="width: 254px;text-transform: uppercase;background-color: white;" autocomplete="off" 
			size="25" readonly = "true"
			maxlength="7" value="<%= periodControlsVb.getReportingDate() %>" id="txtReportingDate" name="reportingDate" class=" x-form-text x-form-field">
		</td>
		<td nowrap id="tdID"><message:message code="PcField5" /></td>
		 <td id="tdID">
			<input type="text" style="width: 254px;text-transform: uppercase" autocomplete="off" 
			size="25"  onblur="fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
			maxlength="15" value="<%= periodControlsVb.getPcField5()%>" id="txtPcField5" name="pcField5" class=" x-form-text x-form-field">
		</td>
	</tr>
	
	</tbody>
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
							<% if (periodControlsVb.getMaker() != 0){%> <%=periodControlsVb.getMaker()%> 
							<input type="hidden" name="htxtmainverifier" value="<%=periodControlsVb.getMaker()%>"/><%}%>					
						</td>
						<td nowrap width="33.3%" style="padding-top:3px;padding-bottom:3px;">
							<b><message:message code="name"/>&nbsp;:&nbsp;&nbsp;</b>
							<% if (periodControlsVb.getMaker() != 0){%> <%=periodControlsVb.getMakerName()%> <%}%>
							<input type="hidden" name="makerName" value="<%=periodControlsVb.getMakerName()%>"/>
						</td>
						<td nowrap style="float: right;padding-top:3px;padding-bottom:3px; padding-right: 10px;">
							<div style="width:190px;text-align: left;">
								<b><message:message code="dateCreated"/>&nbsp;&nbsp;:&nbsp;&nbsp;</b>
								<%=periodControlsVb.getDateCreation()%>
								<input type="hidden" name="dateCreation" value="<%=periodControlsVb.getDateCreation()%>"/>
							</div>
						</td>
					</tr>
			</table>
			<table border="0"  cellpadding="0" cellspacing="0"  id="makerTable1" width="98%">
					<tr style="background-color: #C9D8EB;">
					<td nowrap width="43.3%" style="padding-left:10px;padding-top:3px;padding-bottom:3px;">
						<b><message:message code="verifier" />&nbsp;:&nbsp;&nbsp;</b>
						<%if (periodControlsVb.getVerifier() != 0){%> <%=periodControlsVb.getVerifier()%> 
						<input type="hidden" name="htxtmainverifier" value="<%=periodControlsVb.getVerifier()%>"/><%}%>					
					</td>
					<td nowrap width="33.3%" style="padding-top:3px;padding-bottom:3px;">
						<b><message:message code="name" />&nbsp;:&nbsp;&nbsp;</b>
						<% if (periodControlsVb.getVerifier() != 0){%> <%=periodControlsVb.getVerifierName()%> <%}%>
						<input type="hidden" name="verifierName" value="<%=periodControlsVb.getVerifierName()%>"/>
					</td>
					<td nowrap style="float: right;padding-top:3px;padding-bottom:3px; padding-right: 10px;">
						<div style="width:190px;text-align: left;">
							<b><message:message code="dateModified" />&nbsp;:&nbsp;&nbsp;</b>
							<%=periodControlsVb.getDateLastModified()%>
							<input type="hidden" name="dateLastModified" value="<%=periodControlsVb.getDateLastModified()%>"/>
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
			actionType = '<%= periodControlsVb.getPreviousActionType()%>';
			<%if(exceptionCode.getErrorCode()==16){%>
			actionType = 'Delete';
		    <%}%>
			showAlert("<message:message code='error' javaScriptEscape='true' />", "<%=strResult%>", "error", '');			
			</script>	
	<%}else if("S".equalsIgnoreCase(strSeverity)){%>
			<script>
				$.msgBox({
				    title:"<message:message code='success' javaScriptEscape='true'/>",
				    content:"<%=strResult%>"
				});
				var limit = document.frmPeriodControls.elements.length;
				for (i=0;i<limit;i++) {
					document.frmPeriodControls.elements[i].disabled = true;
				}
			</script>
	<%}}%>
	<% if(!"Clear".equalsIgnoreCase(actionType) && !"Add".equalsIgnoreCase(actionType)){%>
	<script type="text/javascript">
		disableKeyFields(true);
	</script>
	<% }%>
	<script type="text/javascript">
	$(function() {
		$('#txtReportingDate').datepick();
	});
	
	document.getElementById('idPreviousActionType').value = actionType;
</script>
<div id="lightcontentreview" class="white_overlaycontentreview">
		<div class="wowwindow-controlbar">
			<div onclick="lightclosereview();" title="<message:message code="clickToClose"/>" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
			<span class="wowwindow-title"><message:message code="review" /></span>
		</div>
		<div class="slidingDivreview" style="display: block;background-color:#000;height:500px;width:560px;">
		</div>
	</div>
	<div id="fadecontentreview" class="black_overlaycontentreview"></div>
	
	
<div id="lightcontent" class="white_overlaycontent">
	<div class="wowwindow-controlbar">
		<div onclick="lightclose();" title="<message:message code="clickToClose"/>" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
		<div id="show_hide" title="<message:message code="clickToMinimize"/>" style="margin-top:5px;cursor:pointer;" class="x-tool x-tool-toggle "></div>
		<span class="wowwindow-title"><message:message code="query" /></span>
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