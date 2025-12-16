<%@page import="com.vision.util.ValidationUtil"%>
<%@include file="taglib_includes.jsp"%> 
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@page import="com.vision.vb.DataAcquisitionsForPreviousBusinessDateVb"%>
<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@include file="StringUtils.jsp"%>
<%@include file="MagnifierFunction.jsp"%>
<script type="text/javascript" src="js/wickedpicker.js"></script>
<link rel="stylesheet" href="css/wickedpicker.css">
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<%
	/* JSP Variables Initialisation */
	String actionType = "Clear";
	String strMakerName = "";
	String strResult = "";
	String strDEFAULTCTRYLEBOOK   = "";
	String defCountry="";
	String defLeBook="";
	String strSeverity = "S"; 
	int Ctr = 0;
	String strVerifierName = "";
	DataAcquisitionsForPreviousBusinessDateVb vObjMain = null;
	NumSubTabVb vObjNumTab = null;
	AlphaSubTabVb vObjAlphaTab = null;
	ArrayList arrListErrorStatus = null;
	ArrayList arrListRecordIndicator = null;
	ArrayList templateNameArray = null;
	ArrayList acquisitionStatusArray = null;
	ArrayList typeOfProcessArray = null;
	ArrayList processfrequencyArray = null;
	ArrayList connectivityTypeArray = null;
	ArrayList databaseTypeArray = null;
	ArrayList sourceScriptTypeArray = null;
	ArrayList targetScriptTypeArray = null;
	ArrayList readinessScriptTypeArray = null;
	ArrayList integrityScriptArray =null;
	ArrayList mandatoryflagArray =null;
	ExceptionCode exceptionCode = null;
	HttpSession httpses = request.getSession();
	int queryPopupLength = -1;
	if(httpses.getAttribute("DEFAULT_CTRY_LEBOOK") != null){
		  strDEFAULTCTRYLEBOOK =(String)session.getAttribute("DEFAULT_CTRY_LEBOOK");
		  defCountry=strDEFAULTCTRYLEBOOK.split("\\-")[0];
		  defLeBook=strDEFAULTCTRYLEBOOK.split("\\-")[1];
	}
	if (session.getAttribute("QueryPopupResult") != null) {
		String listResult = (String) session.getAttribute("QueryPopupResult");
		queryPopupLength = Integer.parseInt(listResult);
	}
	if (httpses.getAttribute("pageLoadValues") != null) {
		List list = (ArrayList) httpses.getAttribute("pageLoadValues");
		if (list != null && list.size() > 0) {
			arrListErrorStatus = (ArrayList) list.get(0);
			arrListRecordIndicator = (ArrayList) list.get(1);
			/* templateNameArray=(ArrayList) list.get(2); */
			acquisitionStatusArray=(ArrayList) list.get(2);
			typeOfProcessArray=(ArrayList) list.get(3);
			databaseTypeArray=(ArrayList) list.get(4);
			sourceScriptTypeArray=(ArrayList) list.get(5);
			targetScriptTypeArray=(ArrayList) list.get(6);
			readinessScriptTypeArray=(ArrayList) list.get(7);
			connectivityTypeArray=(ArrayList) list.get(8);
			processfrequencyArray=(ArrayList) list.get(9);
			integrityScriptArray=(ArrayList) list.get(11);
			mandatoryflagArray=(ArrayList) list.get(12);
		}
	}
	if ("Clear".equalsIgnoreCase(actionType)) {
		vObjMain = new DataAcquisitionsForPreviousBusinessDateVb();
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
				strResult = strResult.substring(0,strResult.indexOf("]; ORA-"));
		}
		vObjMain = (DataAcquisitionsForPreviousBusinessDateVb) exceptionCode.getOtherInfo();
		actionType = exceptionCode.getActionType();
	}
	if (request.getAttribute("QueryResults") != null) {
		List queryList = (ArrayList) request.getAttribute("QueryResults");
		actionType = (String) queryList.get(0);
		exceptionCode = (ExceptionCode) queryList.get(1);
		vObjMain = (DataAcquisitionsForPreviousBusinessDateVb) exceptionCode.getOtherInfo();
		if(exceptionCode.getErrorCode()==16){
			strSeverity = "F";
			strResult = exceptionCode.getErrorMsg();
		}
	}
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
isReadOnlyScreen = true;

function fnUpdateRestrication(){
	if(updateRestriction == "Y"){
		/* if(stringHasValue(updateRestLeBook)){
			document.frmDataAcquisitionsForPreviousBusinessDate.txtLeBook.value = updateRestLeBookDesc;
			document.frmDataAcquisitionsForPreviousBusinessDate.txtLeBook.disabled = true;
			$("#imgLeBook").removeAttr('onclick');
			$("#imgLeBook").css('cursor','default');
		} */
		if(stringHasValue(varUpdateRestrictLeBook)){
			document.getElementById("txtURLeBook").value = varUpdateRestrictLeBook;
		}		
	}
}
function disableKeyFields(disableValue){
	document.frmDataAcquisitionsForPreviousBusinessDate.txtBusinessDate.disabled = disableValue;
	document.frmDataAcquisitionsForPreviousBusinessDate.txtCountry.disabled = disableValue;
	document.frmDataAcquisitionsForPreviousBusinessDate.txtLeBook.disabled = disableValue;
	document.frmDataAcquisitionsForPreviousBusinessDate.txtTemplateName.disabled = disableValue;
	document.frmDataAcquisitionsForPreviousBusinessDate.lstRecordIndicator.disabled = disableValue;
	$('#lstRecordIndicator').trigger("liszt:updated");
}
function fnClear(){
	$("#txtCsrfPreventionSalt").prop("disabled",false);
	fnSubmitForm("clearDataAcquisitionsForPreviousBusinessDate.html","frmDataAcquisitionsForPreviousBusinessDate");
}
function fnCopy(){
	document.getElementById('idPreviousActionType').value = 'Copy';
	if(document.getElementById("divMakerVerifier1")){
		document.getElementById("divMakerVerifier1").style.display='none';
	}
	fnSetProfile('<%=vObjMain.getRecordIndicator() == -1 ? 0 : vObjMain.getRecordIndicator()%>','Copy','<%=vObjMain.isVerificationRequired()%>','<%=vObjMain.getMaker()%>',currentMaker, pAdd, pModify, pDelete, pInquiry, pVerification);	
	disableKeyFields(false);
	fnUpdateRestrication();
}
var ajx_req1;
function fnQuery(){
	$("#txtCsrfPreventionSalt").prop("disabled",false);
	if(fnValidate()){
		var limit = document.frmDataAcquisitionsForPreviousBusinessDate.elements.length;
		for (i = 0; i < limit; i++) {
			document.frmDataAcquisitionsForPreviousBusinessDate.elements[i].disabled = false;
		}
		document.getElementById('lightcontentreview').style.display='none';
		document.getElementById('fadecontentreview').style.display='none';
		<%if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length()>0){%>
			sessionStorage.removeItem("popup");
			disableKeyFields(false);
			fnSubmitForm("queryDataAcquisitionsForPreviousBusinessDate.html","frmDataAcquisitionsForPreviousBusinessDate");	
		<%}else{%>
		if(stringHasValue(sessionStorage.getItem("popup"))){
			fnClickYes();
		}else{
			fnClickYes();
		}
	<%}%>
	}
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
		queryString = $("#frmDataAcquisitionsForPreviousBusinessDate").serialize();
	    if(ajx_req1){
		  	ajx_req1.abort();
	   	}
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'queryPopupDataAcquisitionsForPreviousBusinessDate.html?'+queryString,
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

function fnValidate(){
	if(!stringHasValue(document.getElementById('txtBusinessDate').value)){
		$.msgBox({
		    title:"<message:message code='businessDate' javaScriptEscape='true' />",
		    content:"<message:message code='alertPleaseSelectValuefor' javaScriptEscape='true' /> <message:message code='businessDate' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() {document.getElementById('txtBusinessDate').focus();}
		});
		return false;
	}
	if(!stringHasValue(document.getElementById('txtCountry').value)){
		$.msgBox({
		    title:"<message:message code='country' javaScriptEscape='true' />",
		    content:"<message:message code='alertPleaseSelectValuefor' javaScriptEscape='true' /> <message:message code='country' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() {document.getElementById('txtCountry').focus();}
		});
		return false;
	}
	if(!stringHasValue(document.getElementById('txtLeBook').value)){
		$.msgBox({
		    title:"<message:message code='stakeHolder' javaScriptEscape='true' />",
		    content:"<message:message code='alertPleaseSelectValuefor' javaScriptEscape='true' /> <message:message code='stakeHolder' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() {document.getElementById('txtLeBook').focus();}
		});
		return false;
	}
	var screenLeBook = document.getElementById('txtLeBook').value;
	if(isLeBookExistInUpdateRestList(screenLeBook) == false){
		$.msgBox({
			title:"<message:message code='leBook' javaScriptEscape='true' />",
		    content:"<message:message code='alertThisVisionAccountIsRestrictedtoBelowSetOffLEBooks' javaScriptEscape='true' />"+" \n "+varUpdateRestrictLeBookWithoutQuote,
		    type:"error",
		    afterClose: function() { document.getElementById('txtLeBook').focus(); }
		});
		return false;
	}	
	if(!stringHasValue(document.getElementById('txtTemplateName').value)){
		$.msgBox({
		    title:"<message:message code='templateName' javaScriptEscape='true' />",
		    content:"<message:message code='alertPleaseSelectValuefor' javaScriptEscape='true' /> <message:message code='templateName' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() {document.getElementById('txtTemplateName').focus();}
		});
		return false;
	}
	return true;
}

function fnSubmitVT(){
	sessionStorage.removeItem("popup");
	var output=document.getElementById('lightcontent').innerHTML;
	sessionStorage.setItem("popup",output);
	fnSubmitForm("queryDataAcquisitionsForPreviousBusinessDate.html","frmDataAcquisitionsForPreviousBusinessDate");
}
function fnFormpagealignWithMaker(){
	if($('#divMakerVerifier1').length > 0 ){
		var makerTabHeight = $('#divMakerVerifier1').height();
		var mainCentrTabHeight = $('#partitle > .x-panel-bwrap > .x-panel-body').height();
		$('#partitle > .x-panel-bwrap > .x-panel-body > #center > form').css({'height':(mainCentrTabHeight - makerTabHeight)+'px','overflow':'auto'});
		$('#partitle > .x-panel-bwrap > .x-panel-body').css('overflow','');
	}else{
		$('#partitle > .x-panel-bwrap > .x-panel-body').css('overflow','auto');
	}
}
function fnTemplateName(txtTemplateName, txtTemplateNameDesc,title){
	var query = "select TEMPLATE_NAME,GENERAL_DESCRIPTION from TEMPLATE_NAMES where TEMPLATE_STATUS = 0";
	var templateName = document.getElementById(txtTemplateName).value;
	if(stringHasValue(templateName)){
		query =  query+" AND TEMPLATE_NAME LIKE ___"+templateName+"---! ";
	}
	query = query + " ORDER BY TEMPLATE_NAME";
	fnQueryString(txtTemplateName,'', txtTemplateNameDesc, "<message:message code='templateName'/>", "<message:message code='description'/>", '', title, query, 2,'GENERAL_DESCRIPTION');
}
function fnQueryString(targetField1, targetField2, targetField3, header1, header3, header2, title, query, numberOfCol,Des){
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
	queryString=queryString+'&targetFieldDesc='+targetField3;
	if(stringHasValue(targetField2)){
		queryString=queryString+'&targetField2='+targetField2;
	}
	queryString=queryString+'&makerName='+title;
	if(width1 != '')
		queryString=queryString+'&coumnOneWidth='+width1;

	if(width2 != '')
		queryString=queryString+'&coumnTowWidth='+width2;

	if(width3 != '')
		queryString=queryString+'&coumnThreeWidth='+width3;	
		
	if(Des != '')
		queryString=queryString+'&description='+Des;	

	queryString=queryString+'&query='+query;
	queryString=queryString+'&csrfPreventionSalt='+saltToken;
	fnMagnifierContents(numberOfCol);
}
function fnMagnifierContents(numberOfCol){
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
    	fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'MagnifierWindow.html',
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
    					{ width: '20%'},{ width: '80%' }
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
		    					{ width: '10%'},{width: '10%'},{width: '10%'},{ width: '70%' }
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
        		fnMagnifierContents(numberOfCol);
        	}
		}
	  });
}
function fnPBDclear(){
	if(!stringHasValue(document.getElementById('txtTemplateName').value)){
		document.getElementById('txtTemplateNameDesc').value = "";	
	}
}
$(document).ready(function() {
	var date = new Date();  
    var currentMonth = date.getMonth();  
    var currentDate = date.getDate();  
    var currentYear = date.getFullYear(); 
	$("#txtBusinessDate").datepick({ maxDate: new Date(currentYear, currentMonth, (currentDate-1)) , minDate: new Date(1900, currentMonth, currentDate) });
	setTimeout(function () {fnFormpagealignWithMaker();}, 200);
});

</script>

<form action="post" name="frmDataAcquisitionsForPreviousBusinessDate" id="frmDataAcquisitionsForPreviousBusinessDate">
	<input type="hidden" id="popup" name="popup" />
	<input type="hidden" id="idPreviousActionType" name="previousActionType"/>
	<input type="hidden" name="dateCreation" value="<%=vObjMain.getDateCreation()%>"/>
	<input type="hidden" name="dateLastModified" value="<%=vObjMain.getDateLastModified()%>"/>
	<input type="hidden" name="maker" value="<%=vObjMain.getMaker()%>"/>
	<input type="hidden" name="verifier" value="<%=vObjMain.getVerifier()%>"/>
	<input type="hidden" name="txtTemplateNameDesc" id="txtTemplateNameDesc" value=""/>
	<input type="hidden" name="csrfPreventionSalt" id="txtCsrfPreventionSalt" value="<c:out value='${csrfPreventionSalt}'/>"/>
	
	<table border="0" id="tableID" width="100%" cellpadding="0" cellspacing="1">
		<tr>
			<td nowrap><message:message code="businessDate" />&nbsp;<span style="color: red;">*</span></td>
			<td>
				<input type="text" 	style="width: 243px;cursor: pointer" value="<%=vObjMain.getBusinessDate()%> "
				id="txtBusinessDate" name="businessDate" readonly class=" x-form-text x-form-field"> 
			</td>
			<td nowrap><message:message code="country"/>&nbsp;<span style="color:red;">*</span></td>
			<td>
				<input class=" x-form-text x-form-field" type="text" autocomplete="off" name="country" style="width: 243px; text-transform: uppercase" 
	   			maxlength="3" id="txtCountry" value="<%=vObjMain.getCountry()%>" onkeyup="return fnEnterOnlyAlpha(event,this);" onkeypress="return fnEnterOnlyAlpha(event,this);" 
   				onBlur="fnEnterOnlyAlpha(event, this);">
   				<img src="images/nav_screen_23.png" class="magimg" style="cursor: pointer;"  onclick="fnCountryLeBook('txtCountry', 'txtLeBook', '', '<message:message code='stakeHolder' />')"/>
  			</td>
  		</tr>
  		<tr>
  			<td nowrap><message:message code="leBook"/>&nbsp;<span style="color:red;">*</span></td>
			<td>
				<%-- <input class=" x-form-text x-form-field" type="hidden" readonly autocomplete="off" name="country" style="width: 243px; text-transform: uppercase" 
	   			maxlength="3" id="txtCountry" value="<%=vObjMain.getCountry()%>" onkeyup="return fnEnterOnlyAlpha(event,this);" onkeypress="return fnEnterOnlyAlpha(event,this);" 
   				onBlur="fnEnterOnlyAlpha(event, this);">
   				<input class=" x-form-text x-form-field" type="hidden" readonly autocomplete="off" name="defLeBook" style="width: 243px; text-transform: uppercase" 
	   			maxlength="3" id="defLeBook" value="<%=defLeBook%>" onkeyup="return fnEnterOnlyAlpha(event,this);" onkeypress="return fnEnterOnlyAlpha(event,this);" 
   				onBlur="fnEnterOnlyAlpha(event, this);"> --%>
   				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="leBook" style="width: 243px;"
   				maxlength="3" id="txtLeBook" value="<%=vObjMain.getLeBook()%>" onblur="return fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);">
   				<img src="images/nav_screen_23.png" class="magimg" style="cursor: pointer;"  onclick="fnCountryLeBook('txtCountry', 'txtLeBook', '', '<message:message code='stakeHolder' />')"/>
  			</td>
			<td id="tdID" nowrap> <message:message code='templateName'/>&nbsp;<span style="color:red;">*</span></td>
			<td id="tdID">
				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="templateName" style="width: 243px;"
   				maxlength="45" id="txtTemplateName" value="<%=vObjMain.getTemplateName()%>" onblur="fnEnterAlphaNumber(event, this); fnPBDclear()" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);">
   				<img src="images/nav_screen_23.png" class="magimg" style="cursor: pointer;"  onclick="fnTemplateName('txtTemplateName','txtTemplateNameDesc','<message:message code='templateName' />')"/>
			</td>
			
		</tr>
		<tr>
			<td colspan="6" id="tdID"><hr id="hrcol"></td>
		</tr>
		<tr>
		    <td id="tdID" nowrap><message:message code="recordIndicator" />&nbsp&nbsp&nbsp</td>
			<td id="tdID">
				<select name="recordIndicator" id="lstRecordIndicator" style="width: 250px;" class='chosen-select' disabled="disabled">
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
			<td id="tdID" nowrap><message:message code="status" /></td>
			<td id="tdID">
				<select name="acquControlstatus" id="lstDataAcquisitionsForPreviousBusinessDateStatus" style="width: 250px;" class='chosen-select' disabled="disabled">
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
		<tr>
			<td id="tdID" nowrap> <message:message code='acquisitionStatus'/></td>
			<td id="tdID">
				<select name="acquisitionStatus" id="lstAcquisitionStatus" style="width: 250px;" class='chosen-select' disabled="disabled">
					<option value="-1"><message:message code="select" /></option>
					<%for (Ctr = 0; Ctr < acquisitionStatusArray.size(); Ctr++) {
						vObjAlphaTab = (AlphaSubTabVb) acquisitionStatusArray.get(Ctr);
						if (vObjMain.getAcquisitionStatus().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){
					%>
					<option Selected value="<%=vObjAlphaTab.getAlphaSubTab()%>"><%=vObjAlphaTab.getDescription().trim()%></option>
					<%} else {%>
					<option value="<%=vObjAlphaTab.getAlphaSubTab()%>"><%=vObjAlphaTab.getDescription().trim()%></option>
					<%}}%>
				</select>
			</td>
  		</tr>
  		<tr>
			<td id="tdID" nowrap> <message:message code='typeOfProcess'/></td>
			<td id="tdID">
				<select name="typeOfProcess" id="lstTypeOfProcess" style="width: 250px;" class='chosen-select' disabled="disabled">
					<option value="-1"><message:message code="select" /></option>
					 <%for (Ctr = 0; Ctr < typeOfProcessArray.size(); Ctr++) {
						vObjAlphaTab = (AlphaSubTabVb) typeOfProcessArray.get(Ctr);
						if (vObjMain.getTypeOfProcess().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){
					  %>
					  <option Selected value="<%=vObjAlphaTab.getAlphaSubTab()%>"><%=vObjAlphaTab.getDescription().trim()%></option>
					  <%} else {%>
					  <option value="<%=vObjAlphaTab.getAlphaSubTab()%>"><%=vObjAlphaTab.getDescription().trim()%></option>
					  <%}}%>
				 </select>
			</td>
		</tr>
		<tr>
			<td id="tdID" nowrap> <message:message code='processFrequency'/></td>
			<td id="tdID">
				<select name="processFrequency" id="lstProcessFrequency" style="width: 250px;" class='chosen-select' disabled="disabled">
					<option value="-1"><message:message code="select" /></option>
					<%for (Ctr = 0; Ctr < processfrequencyArray.size(); Ctr++) {
						 vObjAlphaTab = (AlphaSubTabVb) processfrequencyArray.get(Ctr);
						if (vObjMain.getProcessFrequency().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){
					%>
					<option Selected value="<%=vObjAlphaTab.getAlphaSubTab()%>"><%=vObjAlphaTab.getDescription().trim()%></option>
					<%} else {%>
					<option value="<%=vObjAlphaTab.getAlphaSubTab()%>"><%=vObjAlphaTab.getDescription().trim()%></option>
					<%}}%>
				</select>
			</td>
			<td id="tdID"><message:message code="integrityScriptName"/></td>
  			<td id="tdID">
  					<textarea name="integrityScriptName" onblur="fnTrimText()" class="txt" readonly="readonly" 
				style="width :243px;;height:100px;border: 1px solid #29abe1;font-color:#000;overflow: auto;border-width: 1px;" 
				id="txtIntegrityScriptName" cols="85" rows="12" maxlength="400"><%=vObjMain.getIntegrityScriptName()!=null?vObjMain.getIntegrityScriptName():""%></textarea>
  			</td>
  		<tr>
  		 <td id="tdID" nowrap> <message:message code='connectivitytype'/></td>
		 <td id="tdID">
			<select name="connectivityType" id="lstConnectivityType" style="width: 250px;" class='chosen-select' disabled="disabled">
				<option value="-1"><message:message code="select" /></option>
				<%for (Ctr = 0; Ctr < connectivityTypeArray.size(); Ctr++) {
				      vObjAlphaTab = (AlphaSubTabVb) connectivityTypeArray.get(Ctr);
					  if (vObjMain.getConnectivityType().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){
				%>
				<option Selected value="<%=vObjAlphaTab.getAlphaSubTab()%>"><%=vObjAlphaTab.getDescription().trim()%></option>
				<%} else {%>
				<option value="<%=vObjAlphaTab.getAlphaSubTab()%>"><%=vObjAlphaTab.getDescription().trim()%></option>
				<%}}%>
			</select>
			</td>
			<td id="tdID"><message:message code="connectivityDetails"/></td>
  			<td id="tdID">
  				<textarea name="connectivityDetails" onblur="fnTrimText()" class="txt" readonly="readonly" 
				style="width :243px;;height:100px;border: 1px solid #29abe1;font-color:#000;overflow: auto;border-width: 1px;" 
				id="txtConnectivityDetails" cols="85" rows="12" maxlength="300"><%=vObjMain.getConnectivityDetails()!=null?vObjMain.getConnectivityDetails():""%></textarea>
		  </td>
  		</tr>
  		<tr>
  			<td id="tdID" nowrap> <message:message code='integrityscripttype'/></td>
			<td id="tdID">
				<select name="integrityScriptType" id="lstIntegrityscripttype" style="width: 250px;" class='chosen-select' disabled="disabled">
					<option value="-1"><message:message code="select" /></option>
					<%for (Ctr = 0; Ctr < integrityScriptArray.size(); Ctr++) {
						vObjAlphaTab = (AlphaSubTabVb) integrityScriptArray.get(Ctr);
						if (vObjMain.getIntegrityScriptType().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){
					%>
					<option Selected value="<%=vObjAlphaTab.getAlphaSubTab()%>"><%=vObjAlphaTab.getDescription().trim()%></option>
					<%} else {%>
					<option value="<%=vObjAlphaTab.getAlphaSubTab()%>"><%=vObjAlphaTab.getDescription().trim()%></option>
					<%}}%>
				</select>
			</td>
			<td id="tdID" nowrap> <message:message code='databaseType'/></td>
			<td id="tdID">
				<select name="databaseType" id="lstDatabaseType" style="width: 250px;" class='chosen-select' disabled="disabled">
					<option value="-1"><message:message code="select" /></option>
					<%for (Ctr = 0; Ctr < databaseTypeArray.size(); Ctr++) {
						vObjAlphaTab = (AlphaSubTabVb) databaseTypeArray.get(Ctr);
						if (vObjMain.getDatabaseType().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){
					%>
					<option Selected value="<%=vObjAlphaTab.getAlphaSubTab()%>"><%=vObjAlphaTab.getDescription().trim()%></option>
					<%} else {%>
					<option value="<%=vObjAlphaTab.getAlphaSubTab()%>"><%=vObjAlphaTab.getDescription().trim()%></option>
					<%}}%>
				</select>
			</td>
		</tr>
		<tr>
			<td id="tdID"><message:message code="databaseConnectivityType"/></td>
  			<td id="tdID">
  			<textarea name="databaseConnectivityType" onblur="fnTrimText()" class="txt" readonly="readonly" 
			style="width :243px;;height:100px;border: 1px solid #29abe1;font-color= black;overflow: auto;border-width: 1px;" 
			id="txtconneCtivitydetails" cols="85" rows="12" maxlength="300"><%=vObjMain.getDatabaseConnectivityType()!=null?vObjMain.getDatabaseConnectivityType():""%></textarea>
			</td>
  			<td id="tdID"><message:message code="serverFolderDetails"/></td>
  			<td id="tdID">
  					<textarea name="serverFolderDetails" onblur="fnTrimText()" class="txt" readonly="readonly" 
				style="width :243px;;height:100px;border: 1px solid #29abe1;font-color:#000;overflow: auto;border-width: 1px;" 
				id="txtServerFolderDetails" cols="85" rows="12" maxlength="300"><%=vObjMain.getServerFolderDetails()!=null?vObjMain.getServerFolderDetails():""%></textarea>
  			</td>
  		</tr>
  		<tr>
			<td id="tdID" nowrap> <message:message code='sourceScriptType'/></td>
			<td id="tdID">
				<select name="sourceScriptType" id="lstSourceScriptType" style="width: 250px;" class='chosen-select' disabled="disabled">
					 <option value="-1"><message:message code="select" /></option>
					<%for (Ctr = 0; Ctr < sourceScriptTypeArray.size(); Ctr++) {
						vObjAlphaTab = (AlphaSubTabVb) sourceScriptTypeArray.get(Ctr);
						if (vObjMain.getSourceScriptType().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){
					%>
					<option Selected value="<%=vObjAlphaTab.getAlphaSubTab()%>"><%=vObjAlphaTab.getDescription().trim()%></option>
					<%} else {%>
					<option value="<%=vObjAlphaTab.getAlphaSubTab()%>"><%=vObjAlphaTab.getDescription().trim()%></option>
					<%}}%>
				</select>
			</td>
			
			<td id="tdID"><message:message code="processSequence"/></td>
  			<td id="tdID">
   				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="processSequence" style="width: 243px;" readonly="readonly"
   				maxlength="3" id="txtProcessSequence" value="<%=vObjMain.getProcessSequence()%>" onblur="return fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);">
  			</td>
		</tr>
		<tr>
			<td id="tdID" nowrap><message:message code='targetScriptType'/></td>
			<td id="tdID">
				<select name="targetScriptsType" disabled="disabled" id="lstTargetScriptsType" style="width: 250px;" class='chosen-select'>
					 <option value="-1"><message:message code="select" /></option>
					<%for (Ctr = 0; Ctr < targetScriptTypeArray.size(); Ctr++) {
						vObjAlphaTab = (AlphaSubTabVb) targetScriptTypeArray.get(Ctr);
						if (vObjMain.getTargetScriptsType().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){
					%>
					<option Selected value="<%=vObjAlphaTab.getAlphaSubTab()%>"><%=vObjAlphaTab.getDescription().trim()%></option>
					<%} else {%>
					<option value="<%=vObjAlphaTab.getAlphaSubTab()%>"><%=vObjAlphaTab.getDescription().trim()%></option>
					<%}}%>
				</select>
			</td>
			<td id="tdID" nowrap><message:message code='readinessScriptsType'/></td>
			<td id="tdID">
				<select name="readinessScriptsType" disabled="disabled" id="lstReadinessScriptsType" style="width: 250px;" class='chosen-select'>
					 <option value="-1"><message:message code="select" /></option>
					<%for (Ctr = 0; Ctr < readinessScriptTypeArray.size(); Ctr++) {
						vObjAlphaTab = (AlphaSubTabVb) readinessScriptTypeArray.get(Ctr);
						if (vObjMain.getReadinessScriptsType().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){
					%>
					<option Selected value="<%=vObjAlphaTab.getAlphaSubTab()%>"><%=vObjAlphaTab.getDescription().trim()%></option>
					<%} else {%>
					<option value="<%=vObjAlphaTab.getAlphaSubTab()%>"><%=vObjAlphaTab.getDescription().trim()%></option>
					<%}}%>
				</select>
			</td>
		</tr>
		<tr>
			<td id="tdID" nowrap><message:message code='preactivityScriptType'/></td>
				<td id="tdID">
					<select name="preactivityScriptType" disabled="disabled" id="lstPreactivityScriptsType" style="width: 250px;" class='chosen-select'>
						 <option value="-1"><message:message code="select" /></option>
						<%for (Ctr = 0; Ctr < targetScriptTypeArray.size(); Ctr++) {
							vObjAlphaTab = (AlphaSubTabVb) targetScriptTypeArray.get(Ctr);
							if (vObjMain.getPreactivityScriptType().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){
						%>
						<option Selected value="<%=vObjAlphaTab.getAlphaSubTab()%>"><%=vObjAlphaTab.getDescription().trim()%></option>
						<%} else {%>
						<option value="<%=vObjAlphaTab.getAlphaSubTab()%>"><%=vObjAlphaTab.getDescription().trim()%></option>
						<%}}%>
					</select>
			</td>
		</tr>
		<tr>
			<td nowrap="nowrap" id="tdID"><message:message code="processStartTime" /></td>
			<td id="tdID">
				 <input type="text" style="width: 98px;text-transform: uppercase;" autocomplete="off" disabled="disabled"
				size="25" maxlength="7" value="<%= vObjMain.getProcessStartDay() %>" id="txtProcessstartDay" name="processstartDay" class=" x-form-text x-form-field">
				<input type="text" style="width: 135px;text-transform: uppercase;" autocomplete="off" disabled="disabled"
				size="25" maxlength="7" value="<%=vObjMain.getProcessStartTime()%>" id="txtProcessStartTime" name="processStartTime" onmouseover="fnTimePick(this,0)" class=" x-form-text x-form-field">
			</td>
			<td nowrap="nowrap" id="tdID"><message:message code="processEndTime" /></td>
			<td id="tdID">
				 <input type="text" style="width: 98px;text-transform: uppercase;" autocomplete="off" disabled="disabled"
				size="25" maxlength="7" value="<%= vObjMain.getProcessEndDay() %>" id="txtProcessEndDay" name="processEndDay" class=" x-form-text x-form-field">
			 	<input type="text" style="width: 135px;text-transform: uppercase;" autocomplete="off" 
				size="25" disabled="disabled"
				maxlength="7" value="<%=vObjMain.getProcessEndTime()%>" id="txtProcessEndTime" name="processEndTime" onmouseover="fnTimePick(this,1)" class=" x-form-text x-form-field">
			</td>
		</tr>
		<tr>
  			<td id="tdID"><message:message code="accessPermission"/></td>
  			<td id="tdID">
   				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="accessPermission" style="width: 243px;" readonly="readonly"
   				maxlength="2" id="txtAccessPermission" value="<%=vObjMain.getAccessPermission()%>" onblur="return fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);">
  			</td>
  			<td nowrap id="tdID"><message:message code="eodFlag"/></td>
			<td id="tdID">
				<select class='chosen-select'  name="eodFlag" id="lstEodFlag" style="width:250px;" disabled="disabled">
					<option <% if(vObjMain.getEodFlag()== "N"){%> selected<% }%> value="N"><message:message code="no"/></option>
		         	<option <% if(vObjMain.getEodFlag()== "Y"){ %> selected <% }%> value="Y"><message:message code="yes"/></option>
				</select>
			</td>
		</tr>
		<tr>
			<td id="tdID"><message:message code="recordCount"/></td>
  			<td id="tdID">
   				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="recordCount" style="width: 243px;" readonly="readonly"
   				maxlength="10" id="txtRecordCount" style="text-align:left !important;" value="<%=vObjMain.getRecordCount()%>" onblur="return fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);">
  			</td>
  			<td id="tdID"><message:message code="filePattern"/></td>
			<td id="tdID">
			<textarea name="filePattern" onblur="fnTrimText()" class="txt"  readonly="readonly"
			style="width :243px;height:100px;border: 1px solid #29abe1;font-color= black;overflow: auto;border-width: 1px;" 
			id="txtFilePattern" cols="85" rows="12" maxlength="150"><%=vObjMain.getFilePattern()!=null?vObjMain.getFilePattern():""%>
			</textarea>
  			</td>
		</tr>
		<tr>
			<td id="tdID" nowrap><message:message code='mandatory'/></td>
				<td id="tdID">
					<select name="mandatoryFlag" disabled="disabled" id="lstmandatoryFlag" style="width: 250px;" class='chosen-select'>
						 <option value="-1"><message:message code="select" /></option>
						<%for (Ctr = 0; Ctr < mandatoryflagArray.size(); Ctr++) {
							vObjAlphaTab = (AlphaSubTabVb) mandatoryflagArray.get(Ctr);
							if (vObjMain.getMandatoryFlag().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){
						%>
						<option Selected value="<%=vObjAlphaTab.getAlphaSubTab()%>"><%=vObjAlphaTab.getDescription().trim()%></option>
						<%} else {%>
						<option value="<%=vObjAlphaTab.getAlphaSubTab()%>"><%=vObjAlphaTab.getDescription().trim()%></option>
						<%}}%>
					</select>
			</td>
	   </tr>
		<tr>
			<td nowrap id="tdID"><message:message code="authID" /></td>
			<td id="tdID">
				<input type="text" style="width: 243px;text-transform: uppercase ; text-align:right" autocomplete="off" 
				size="25"  onblur="fnOnlyInt(event, this);" onkeypress="fnOnlyInt(event, this);"  readonly="readonly"
				maxlength="6" value="<%=vObjMain.getAuthId()!= 0?vObjMain.getAuthId():""%>" id="txtAuthId" name="authId" class=" x-form-text x-form-field">
			</td>
			
			<td nowrap="nowrap" id="tdID"><message:message code="authTime" /></td>
			<td id="tdID">
				 <input type="text" style="width: 98px;text-transform: uppercase;" autocomplete="off" disabled="disabled"
				size="25" maxlength="7" value="<%= vObjMain.getAuthDay() %>" id="authDay" name="authDay" class=" x-form-text x-form-field">
				<input type="text" style="width: 135px;text-transform: uppercase;" autocomplete="off" disabled="disabled"
				size="25" maxlength="7" value="<%=vObjMain.getAuthTime()%>" id="txtAuthTime" name="authTime" onmouseover="fnTimePick(this,0)" class=" x-form-text x-form-field">
		   </td>
		</tr>
		<tr>
		  <td nowrap="nowrap" id="tdID"><message:message code="nodeRequest" /></td>
		  <td id="tdID">
				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" style="width: 243px;" value="<%=vObjMain.getNodeRequest()%>"
				 onblur="return fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
			     name="nodeRequest" id="txtNodeRequest" maxlength=3 readonly="readonly" >
			</td>
			<td nowrap="nowrap" id="tdID"><message:message code="nodeOverride" /></td>
			<td id="tdID">
				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" style="width: 243px;" value="<%=vObjMain.getNodeOverride()%>"
				 onblur="return fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
				 name="nodeOverride" id="txtNodeOverride" maxlength=3 readonly="readonly" >
			</td>
		</tr>
		<tr>
		   <td nowrap="nowrap" id="tdID"><message:message code="nodeRequestTime" /></td>
			<td id="tdID">
				 <input type="text" style="width: 98px;text-transform: uppercase;" autocomplete="off" disabled="disabled"
				size="25" maxlength="7" value="<%= vObjMain.getNodeRequestDay() %>" id="txtNodeRequestDay" name="nodeRequestDay" class=" x-form-text x-form-field">
				<input type="text" style="width: 135px;text-transform: uppercase;" autocomplete="off" disabled="disabled"
				size="25" maxlength="7" value="<%=vObjMain.getNodeRequestTime()%>" id="txtNodeRequestTime" name="nodeRequestTime" onmouseover="fnTimePick(this,0)" class=" x-form-text x-form-field">
		   </td>
		   <td nowrap="nowrap" id="tdID"><message:message code="nodeOverrideTime" /></td>
			<td id="tdID">
				 <input type="text" style="width: 98px;text-transform: uppercase;" autocomplete="off" disabled="disabled"
				size="25" maxlength="7" value="<%= vObjMain.getNodeOverrideday() %>" id="txtNodeOverrideday" name="nodeOverrideday" class=" x-form-text x-form-field">
				<input type="text" style="width: 135px;text-transform: uppercase;" autocomplete="off" disabled="disabled"
				size="25" maxlength="7" value="<%=vObjMain.getNodeOverrideTime()%>" id="txtNodeOverrideTime" name="nodeOverrideTime" onmouseover="fnTimePick(this,0)" class=" x-form-text x-form-field">
		   </td>
		 </tr>
		<tr>
			<td nowrap="nowrap" id="tdID"><message:message code="extIterationCount" /></td>
			    <td id="tdID">
				<input type="text" style="width: 243px;text-align: right;" autocomplete="off" 
				size="25" readonly="readonly"
				maxlength="2" value="<%=vObjMain.getExtIterationCount()!= 0?vObjMain.getExtIterationCount():""%>" id="txtExtIterationCount" name="extIterationCount" class=" x-form-text x-form-field">
			</td>
		
		</tr>
		<tr>
			<td id="tdID"><message:message code="excelTemplateId"/></td>
			<td id="tdID">
   				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="excelTemplateId" style="width: 243px;"
   				value="<%=vObjMain.getExcelTemplateId()!=null?vObjMain.getExcelTemplateId():""%>" readonly="readonly"
   				maxlength="45" id="txtExcelTemplateId" onblur="return fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);">
  			</td>
  			<td id="tdID"><message:message code="dateLastExtraction"/></td>
			<td id="tdID">
   				<input class=" x-form-text x-form-field" type="text" disabled="disabled" autocomplete="off" name="dateLastExtraction" style="width: 243px;" readonly="readonly"
   				maxlength="50" id="txtDateLastExtraction" value="<%=vObjMain.getDateLastExtraction()!=null?vObjMain.getDateLastExtraction():""%>" onblur="return fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);">
  			</td>
  		</tr>
		<tr>
			<td>
			</td>
		</tr>
	</table>

	<div style="margin:10px auto;"></div>
	 <table class="display dataTable no-footer" id="gridtableID" style="width:88%; margin:0px auto;">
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
				<td  class="rgt" nowrap style="padding-left:5px;"><message:message code="timeSlot"/>&nbsp;</td>
				<td  class="rgt">
				 <input type="text" style="width: 98px;text-transform: uppercase;" autocomplete="off" disabled="disabled"
				 size="25" maxlength="7" value="<%= vObjMain.getTimeslotDay1() %>" id="txtTimeslotDay1" name="timeslotDay1" class=" x-form-text x-form-field">
				<input type="text" style="width: 135px;text-transform: uppercase;" autocomplete="off" disabled="disabled"
				size="25" maxlength="7" value="<%=vObjMain.getTimeSlotL1()%>" id="txtTimeSlotL1" name="timeSlotL1" onmouseover="fnTimePick(this,0)" class=" x-form-text x-form-field">
		       </td>
				<td width="100" class="rgt">
				<input type="text" style="width: 98px;text-transform: uppercase;" autocomplete="off" disabled="disabled"
				 size="25" maxlength="7" value="<%= vObjMain.getTimeslotDay2() %>" id="txtTimeslotDay2" name="timeslotDay2" class=" x-form-text x-form-field">
				<input type="text" style="width: 135px;text-transform: uppercase;" autocomplete="off" disabled="disabled"
				size="25" maxlength="7" value="<%=vObjMain.getTimeSlotL2()%>" id="txtTimeSlotL2" name="timeSlotL2" onmouseover="fnTimePick(this,0)" class=" x-form-text x-form-field">
		       </td>
		       <td width="100" class="rgt">
				<input type="text" style="width: 98px;text-transform: uppercase;" autocomplete="off" disabled="disabled"
				 size="25" maxlength="7" value="<%= vObjMain.getTimeslotDay3() %>" id="txtTimeslotDay3" name="timeslotDay3" class=" x-form-text x-form-field">
				<input type="text" style="width: 135px;text-transform: uppercase;" autocomplete="off" disabled="disabled"
				size="25" maxlength="7" value="<%=vObjMain.getTimeSlotL3()%>" id="txtTimeSlotL3" name="timeSlotL3" onmouseover="fnTimePick(this,0)" class=" x-form-text x-form-field">
		       </td>
			 </tr>
			<tr class="row2">
				<td width="100" class="rgt" nowrap style="padding-left:5px;"><message:message code="alertMobNo" />&nbsp;</td>
				<td width="100" class="rgt">
					<input type="text" style="width: 250px;" id="txtAlertMobNoL1" name="alertMobNoL1"   readonly="readonly"
					value="<%=vObjMain.getAlertMobNoL1()!=null?vObjMain.getAlertMobNoL1():""%>"
					class=" x-form-text x-form-field">
					<input class=" x-form-text x-form-field" type="hidden" readonly="readonly" autocomplete="off" style="width:96.8%;" id="hiddenAlertMobNoL1" name="hiddenAlertMobNoL1">				 			
	 			</td>
				<td width="100" class="rgt">
					<input type="text" style="width: 250px;" id="txtAlertMobNoL2" name="alertMobNoL2" readonly="readonly"
					value="<%=vObjMain.getAlertMobNoL2()!=null?vObjMain.getAlertMobNoL2():""%>"
					class=" x-form-text x-form-field"> 
					<input class=" x-form-text x-form-field" type="hidden"  readonly="readonly" autocomplete="off" style="width:96.8%;" id="hiddenAlertMobNoL2" name="hiddenAlertMobNoL2">
				</td>
				<td width="100" class="rgt">
					<input type="text" style="width: 250px;" id="txtAlertMobNoL3" name="alertMobNoL3" readonly="readonly"
					value="<%=vObjMain.getAlertMobNoL3()!=null?vObjMain.getAlertMobNoL3():""%>"
					class=" x-form-text x-form-field">
					<input class=" x-form-text x-form-field" type="hidden" readonly="readonly" autocomplete="off" style="width:96.8%;" id="hiddenAlertMobNoL3" name="hiddenAlertMobNoL3">
				</td>
			 </tr>
			<tr class="row1">
				<td width="100" class="rgt" nowrap style="padding-left:5px;"><message:message code="alertEmailID"/>&nbsp;</td>
				<td width="100" class="rgt">
					<input type="text" style="width: 250px;" readonly="readonly"
					value="<%=vObjMain.getAlertEmailIDL1()!=null?vObjMain.getAlertEmailIDL1():""%>"
					id="txtAlertEmailIDL1" name="alertEmailIDL1" class=" x-form-text x-form-field">
					<input class=" x-form-text x-form-field" type="hidden" readonly autocomplete="off" style="width:96.8%;" id="hiddenEmailId1" name="hiddenEmailId1">			 			
	 			</td>
				<td width="100" class="rgt">
					<input type="text" style="width: 250px;" readonly="readonly"
					value="<%=vObjMain.getAlertEmailIDL2()!=null?vObjMain.getAlertEmailIDL2():""%>" 
					id="txtAlertEmailIDL2" name="alertEmailIDL2" class=" x-form-text x-form-field">
					<input class=" x-form-text x-form-field" type="hidden" readonly autocomplete="off" style="width:96.8%;" id="hiddenEmailId2" name="hiddenEmailId2"> 
				</td>
				<td width="100" class="rgt">
					<input type="text" style="width: 250px;" readonly="readonly"
					value="<%=vObjMain.getAlertEmailIDL3()!=null?vObjMain.getAlertEmailIDL3():""%>"  
					id="txtAlertEmailIDL3" name="alertEmailIDL3" class=" x-form-text x-form-field">
					<input class=" x-form-text x-form-field" type="hidden" readonly autocomplete="off" style="width:96.8%;" id="hiddenEmailId3" name="hiddenEmailId3"> 
				</td>
			 </tr>
			 <tr class="row2">
				<td width="100" class="rgt" nowrap style="padding-left:5px;"><message:message code="alertSendFlag"/>&nbsp;</td>
				<td width="100" class="rgt">
					<select class='chosen-select'  name="alertSendFlag1" disabled="disabled" id="lstAlertSendFlag1" style="width:250px;">
						<option value="-1"><message:message code="select" /></option>
						<option <% if(vObjMain.getAlertSendFlag1().equalsIgnoreCase("N")){%> selected<% }%> value="N"><message:message code="no"/></option>
			         	<option <% if(vObjMain.getAlertSendFlag1().equalsIgnoreCase("Y")){ %> selected <% }%> value="Y"><message:message code="yes"/></option>
					</select>			 			
	 			</td>
				<td width="100" class="rgt">
					<select class='chosen-select'  name="alertSendFlag2" disabled="disabled" id="lstAlertSendFlag2" style="width:250px;">
						<option value="-1"><message:message code="select" /></option>
						<option <% if(vObjMain.getAlertSendFlag2().equalsIgnoreCase("N")){%> selected<% }%> value="N"><message:message code="no"/></option>
			         	<option <% if(vObjMain.getAlertSendFlag2().equalsIgnoreCase("Y")){ %> selected <% }%> value="Y"><message:message code="yes"/></option>
					</select> 
				</td>
				<td width="100" class="rgt">
					<select class='chosen-select'  name="alertSendFlag3" disabled="disabled" id="lstAlertSendFlag3" style="width:250px;">
						<option value="-1"><message:message code="select" /></option>
						<option <% if(vObjMain.getAlertSendFlag3().equalsIgnoreCase("N")){%> selected<% }%> value="N"><message:message code="no"/></option>
			         	<option <% if(vObjMain.getAlertSendFlag3().equalsIgnoreCase("Y")){ %> selected <% }%> value="Y"><message:message code="yes"/></option>
					</select>
				</td>
			 </tr>
			</tbody>
		</table>
	<table border="0" id="tableID" width="48%" cellpadding="0" cellspacing="1"> 
		<tr>
			<td id="tdID" nowrap> <message:message code="autoAuthTime" /> <message:message code="alertHHMM" /></td>
			<td id="tdID">
				 <input type="text" style="width: 98px;text-transform: uppercase;" autocomplete="off" disabled="disabled"
				size="25" maxlength="7" value="<%= vObjMain.getAutoAuthorizationDay() %>" id="txtAutoAuthorizationDay" name="autoAuthorizationDay" class=" x-form-text x-form-field">
				<input type="text" style="width: 135px;text-transform: uppercase;" autocomplete="off" disabled="disabled"
				size="25" maxlength="7" value="<%=vObjMain.getAutoAuthorizationTime()%>" id="autoAuthorizationTime" name="autoAuthorizationTime" onmouseover="fnTimePick(this,0)" class=" x-form-text x-form-field">
	       </td>
	   </tr> 
		<tr>
			<td id="tdID" nowrap><message:message code="emailIdCompletion" /> </td>
			<td id="tdID">
				<input class=" x-form-text x-form-field" name="emailIdCompletion" id="txtEmailIdCompletion" type="text" style="width: 242px;"  readonly="readonly"
				value="<%=vObjMain.getEmailIdCompletion()!=null?vObjMain.getEmailIdCompletion():""%>">	
				<input class=" x-form-text x-form-field" type="hidden" readonly autocomplete="off" style="width:96.8%;" id="hiddenEmailIdCompletion" name="hiddenEmailIdCompletion">
			</td>
		</tr> 
		<tr>
  			<td nowrap id="tdID"><message:message code="successEmailFlag"/></td>
			<td id="tdID">
				<select class='chosen-select' disabled="disabled" name="successEmailFlag" id="lstSuccessEmailFlag" style="width:250px;">
					<option value="-1"><message:message code="select" /></option>
					<option <% if(vObjMain.getSuccessEmailFlag().equalsIgnoreCase("N")){%> selected<% }%> value="N"><message:message code="no"/></option>
		         	<option <% if(vObjMain.getSuccessEmailFlag().equalsIgnoreCase("Y")){ %> selected <% }%> value="Y"><message:message code="yes"/></option>
				</select>
			</td>
		</tr>
		<tr>
			<td id="tdID" nowrap><message:message code="emailIdFailed" /> </td>
			<td id="tdID">
				<input class=" x-form-text x-form-field" name="emailIdFailed" id="txtEmailIdFailed" type="text" style="width: 242px;"  readonly="readonly"
				value="<%=vObjMain.getEmailIdFailed()!=null?vObjMain.getEmailIdFailed():""%>"> 
				<input class=" x-form-text x-form-field" type="hidden" readonly autocomplete="off" style="width:96.8%;" id="hiddenEmailIdFailed" name="hiddenEmailIdFailed">
			</td>
		</tr> 
		<tr>
  			<td nowrap id="tdID"><message:message code="failEmailFlag"/></td>
			<td id="tdID">
				<select class='chosen-select' disabled="disabled" name="failEmailFlag" id="lstFailEmailFlag" style="width:250px;">
					<option value="-1"><message:message code="select" /></option>
					<option <% if(vObjMain.getFailEmailFlag().equalsIgnoreCase("N")){%> selected<% }%> value="N"><message:message code="no"/></option>
		         	<option <% if(vObjMain.getFailEmailFlag().equalsIgnoreCase("Y")){ %> selected <% }%> value="Y"><message:message code="yes"/></option>
				</select>
			</td>
		</tr>
		<tr>
			<td id="tdID"><message:message code="eodInitiatedFlag"/></td>
			<td id="tdID">
				<select class='chosen-select'  disabled="disabled" name="eodInitiatedFlag" id="txtEodInitiatedFlag" style="width:250px;">
					<option value="-1"><message:message code="select" /></option>
					<option <% if(vObjMain.getEodInitiatedFlag().equalsIgnoreCase("N")){%> selected<% }%> value="N"><message:message code="no"/></option>
		         	<option <% if(vObjMain.getEodInitiatedFlag().equalsIgnoreCase("Y")){ %> selected <% }%> value="Y"><message:message code="yes"/></option>
				</select>
  			</td>
  		</tr>
		<tr><td>&nbsp</td><td>&nbsp</td></tr>
	</table>
</form>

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
				var limit = document.frmDataAcquisitionsForPreviousBusinessDate.elements.length;
				for (i = 0; i < limit; i++) {
					document.frmDataAcquisitionsForPreviousBusinessDate.elements[i].disabled = true;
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
			$('#txtDateLastBackup').datepick();
		});
		fnUpdateRestrication();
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
		<span class="wowwindow-title"><message:message code="dataAcquistionQuery" /></span>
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