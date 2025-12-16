<%@page import="com.vision.util.Constants"%>
<%@page import="com.vision.vb.AllocationControlsVb"%>
<%@page import="com.vision.vb.AllocationKeyChangesVb"%>
<%@page import="com.vision.vb.AllocationKeysVb"%>
<%@page import="com.vision.vb.MISFunctionsVb"%>
<%@page import="org.apache.activemq.kaha.MapContainer"%>
<%@page import="javax.swing.text.Document"%>
<%@page import="com.vision.util.ValidationUtil"%>
<%@include file="taglib_includes.jsp" %>
<%@include file="MagnifierFunction.jsp"%>
<%@page import="java.util.Map"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<script src="js/jquery-ui.js"></script>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<%	/* JSP Variables Initialisation */
  	String actionType = "Clear";
  	String strMakerName       = "";
  	String strResult = "";
  	String strSeverity = "S";
  	int intKeysRecCount = 0;
  	int intKeysChngRecCount = 0;
  	int Ctr =0;
  	String strVerifierName    = "";
	ExceptionCode exceptionCode = null;
	HttpSession httpses = request.getSession();
	int queryPopupLength = -1;
	AllocationControlsVb allocationControlsVb= new AllocationControlsVb();
	AllocationKeysVb allocationKeysVb = new AllocationKeysVb();
	AllocationKeyChangesVb allocationKeyChangesVb = new AllocationKeyChangesVb();
	
	ArrayList<NumSubTabVb> statusAC = null;
	ArrayList<NumSubTabVb> recordIAC = null;
	ArrayList<AlphaSubTabVb> visionSbuAC = null;
	ArrayList<AlphaSubTabVb> monthAC = null;
	ArrayList<AlphaSubTabVb> dateSourceAC = null;
	
	
	ArrayList<AllocationKeysVb> allocationKeys = null;
	ArrayList<AllocationKeyChangesVb> allocationKeysChng = null;
	if("Clear".equalsIgnoreCase(actionType)){
		allocationKeysVb = new AllocationKeysVb();
		allocationKeyChangesVb = new AllocationKeyChangesVb();
		allocationKeys = new ArrayList();
		allocationKeysChng = new ArrayList();
		
		allocationKeys.add(allocationKeysVb);
		allocationKeysChng.add(allocationKeyChangesVb);
	}	
	if(httpses.getAttribute("pageLoadValues") != null){
		List list = (ArrayList)httpses.getAttribute("pageLoadValues");
		if (list != null && list.size()>0){
			statusAC = (ArrayList) list.get(0);
			recordIAC = (ArrayList) list.get(1);
			dateSourceAC = (ArrayList) list.get(5);
			monthAC = (ArrayList) list.get(10);
			visionSbuAC = (ArrayList) list.get(11);
		}		
	}
	if(request.getAttribute("QueryResults") != null){
		List queryList = (ArrayList)request.getAttribute("QueryResults");
		actionType = (String)queryList.get(0);
		exceptionCode = (ExceptionCode)queryList.get(1);
		allocationControlsVb = (AllocationControlsVb)exceptionCode.getOtherInfo();
		if(exceptionCode.getErrorCode() == 1){
			ArrayList list = (ArrayList)exceptionCode.getResponse();
			allocationKeys = (ArrayList)list.get(0);
			allocationKeysChng = (ArrayList)list.get(1);
			
			intKeysRecCount = allocationKeys.size();
			intKeysChngRecCount = allocationKeysChng.size();
			
			allocationKeysVb = allocationControlsVb.getAllocationKeyList().get(0);
			allocationKeyChangesVb = allocationControlsVb.getAllocationKeyChangesList().get(0);
		}else{
			strSeverity = "F";
			strResult = exceptionCode.getErrorMsg(); 
		}
	}
	if(request.getAttribute("ExceptionCode") != null){
		exceptionCode = (ExceptionCode)request.getAttribute("ExceptionCode");
		actionType = exceptionCode.getActionType();
		allocationControlsVb = (AllocationControlsVb)exceptionCode.getOtherInfo();
		strResult = exceptionCode.getErrorMsg();
		strResult = strResult.replace("'", "");
		strResult = strResult.replace('"', ' ');
		strResult = strResult.replaceAll("  ", "");
		strResult = strResult.trim();		
		if(exceptionCode.getErrorCode() == 1){
			strSeverity = "S";
		}else{
			actionType = "QueryResults";
			strSeverity = "F";
			if(strResult.indexOf("]; ORA-")>0)
				strResult = strResult.substring(0, strResult.indexOf("]; ORA-"));			
		}
		ArrayList list = (ArrayList)exceptionCode.getResponse();
		
		allocationKeys = (ArrayList)list.get(0);
		allocationKeysChng = (ArrayList)list.get(1);
		
		intKeysRecCount = allocationKeys.size();
		intKeysChngRecCount = allocationKeysChng.size();
		
		allocationKeysVb = allocationControlsVb.getAllocationKeyList().get(0);
		allocationKeyChangesVb = allocationControlsVb.getAllocationKeyChangesList().get(0);
	}
	int pageSize = 50;
	int intDisplaySize = 50;
	
	long keyTotalRows = allocationKeysVb.getTotalRows();
	int keyIndex = (allocationKeysVb.getCurrentPage()==0 ? 1: allocationKeysVb.getCurrentPage());
	/* String keysPgnDisplayMsg = (((keyIndex-1) * pageSize) +1)   + " to " + ((keyIndex * pageSize) > allocationKeysVb.getTotalRows() ? allocationKeysVb.getTotalRows() : (keyIndex * pageSize)) + " of " + allocationKeysVb.getTotalRows(); */	
	
	int keysPgnDisplayMsg = (((keyIndex - 1) * pageSize) + 1);
	long keysPgnDisplayMsgTot = ((keyIndex * pageSize) > allocationKeysVb.getTotalRows() ? allocationKeysVb.getTotalRows() : (keyIndex * pageSize));
	long keysRowsCount = allocationKeysVb.getTotalRows();
	
	long keyChangesTotalRows = allocationKeyChangesVb.getTotalRows();
	int keyChangesIndex = (allocationKeyChangesVb.getCurrentPage()==0 ? 1: allocationKeyChangesVb.getCurrentPage());
	/* String keysChngPgnDisplayMsg = (((keyChangesIndex-1) * pageSize) +1)   + " to " + ((keyChangesIndex * pageSize) > allocationKeyChangesVb.getTotalRows() ? allocationKeyChangesVb.getTotalRows() : (keyChangesIndex * pageSize)) + " of " + allocationKeyChangesVb.getTotalRows(); */	
	
	int keysChngPgnDisplayMsg = (((keyChangesIndex - 1) * pageSize) + 1);
	long keysChngPgnDisplayMsgTot = ((keyChangesIndex * pageSize) > allocationKeyChangesVb.getTotalRows() ? allocationKeyChangesVb.getTotalRows() : (keyChangesIndex * pageSize));
	long keysChngRowsCount = allocationKeyChangesVb.getTotalRows();
	%>
<script>
$( "#lightcontentSelection" ).draggable({ handle: ".wowwindow-controlbar" });
var minYear = 1900;
var maxYear = 2100;
var ajx_req1;
var intInitIndexKeys = <%if(allocationKeys.size()<=0){%>0<%}else{%><%=allocationKeys.size() > intDisplaySize ? intDisplaySize : allocationKeys.size() %><%}%>;
var intInitIndexKeysChng = <%if(allocationKeysChng.size()<=0){%>0<%}else{%><%=allocationKeysChng.size() > intDisplaySize ? intDisplaySize : allocationKeysChng.size() %><%}%>;
function disableKeyFieldsKeys(booleanValue){
	for( i=0;i < intInitIndexKeys; i++){
		document.getElementById("txtKeySequence"+i).disabled = booleanValue;
		document.getElementById("lstKeyRecordIndicator"+i).disabled = booleanValue;
	}
	for( i=0;i < intInitIndexKeysChng; i++){
		document.getElementById("txtKeyChngSequence"+i).disabled = booleanValue;
		document.getElementById("lstKeyChngRecordIndicator"+i).disabled = booleanValue;
	}
}
function enableFormItemsKeys(booleanValue){
	var limit = document.frmAllocationKeys.elements.length;
	for (i=0;i<limit;i++) {
		document.frmAllocationKeys.elements[i].disabled = booleanValue;
	}
	var intCount = document.getElementById("htxtAllocationKeys").value;
	for (intidx=0 ; intidx < intCount; intidx++){
		/* changeAddImageKeys(intidx); */
	}
}
var KeysTabs;
$(document).ready(function() {
	KeysTabs = new Ext.TabPanel({
	        renderTo: 'keysTable',
	        width:'100%',
	        activeTab: 0,
	        margin:'10 0 0 10',
	        frame:true,
	        defaults:{autoHeight: true},
	        items:[
	            {contentEl:'keysFunction', title: '<message:message code="allocationKeys" javaScriptEscape="true" />',id:'varTab1'},
	            {contentEl:'keysChngFunction', title: '<message:message code="allocationKeyChanges" javaScriptEscape="true" />',id:'varTab2'},
	        ]
	    });
		 document.getElementById('keysTable').style.display='block';
		 $(window).resize( function () {
				buildScheduleDetailsDataT.fnAdjustColumnSizing(false);
				var t = setTimeout(function () { buildScheduleDetailsDataT.fnAdjustColumnSizing(false);}, 100);
		 });

	KeysTabs.getItem('varTab2').on('activate', function(){
	 	if(document.getElementById('gridTableKeysChng_wrapper')){
		 	if(document.getElementById('gridTableKeysChng_wrapper').length=="0"){
				activeGrid(2);
		 	}
	 	}else{
			activeGrid(2);
		}
		 buildScheduleDetailsDataT.fnAdjustColumnSizing(false);
		 var t = setTimeout(function () { buildScheduleDetailsDataT.fnAdjustColumnSizing(false);}, 100);
	});
	KeysTabs.getItem('varTab1').on('activate', function(){
	 	if(document.getElementById('gridTableKeys_wrapper')){
		 	if(document.getElementById('gridTableKeys_wrapper').length=="0"){
				activeGrid(1);
		 	}
	 	}else{
			activeGrid(1);
		}
		 buildScheduleDetailsDataT.fnAdjustColumnSizing(false);
		 var t = setTimeout(function () { buildScheduleDetailsDataT.fnAdjustColumnSizing(false);}, 100);
	});
});
function activeGrid(gridID){

	var cen=$('#center').parent().height();

	if(gridID=="1"){
		gridID="gridTableKeys";
		var tabGH=$('#keysFunction > #tableID').height();
		var butGH=$('#popButtonGrid').height();
		var cen=$('#center').parent().height();
		var divCen=cen-(100 + tabGH + butGH + 100);
		
		buildScheduleDetailsDataT= $('#'+gridID+'').dataTable( {
			"scrollY":""+divCen+"px",
	 		"scrollCollapse": true,
			"paging": false,
			"searching": false,
			"info": false,
			"ordering": false,
			"destroy": false,
			"bAutoWidth": false,
	        "columns": [
	                  { width: "3%" },
	  	              { width: "8%" },
	  	              { width: "12%" },
	  	              { width: "12%" },
	  	              { width: "12%" },
	  	              { width: "12%" },
	  	              { width: "8%" },
	  	              { width: "12%" },
	  	              { width: "4%" },
	  	              { width: "4%" },
	  	              { width: "6%" }
	              ]
		});
	}else{
		gridID="gridTableKeysChng";
		var tabGH=$('#keysChngFunction > #tableID').height();
		var butGH=$('#popButtonGrid').height();
		var cen=$('#center').parent().height();
		var divCen=cen-(100 + tabGH + butGH + 100);
	
		buildScheduleDetailsDataT= $('#'+gridID+'').dataTable( {
			"scrollY":""+divCen+"px",
	 		"scrollCollapse": true,
			"paging": false,
			"searching": false,
			"info": false,
			"ordering": false,
			"destroy": false,
			"bAutoWidth": false,
	        "columns": [
	              { width: "3%" },
	              { width: "8%" },
	              { width: "12%" },
	              { width: "12%" },
	              { width: "12%" },
	              { width: "12%" },
	              { width: "8%" },
	              { width: "12%" },
	              { width: "4%" },
	              { width: "4%" },
	              { width: "6%" }
	              ]
		});
	}
	 buildScheduleDetailsDataT.fnAdjustColumnSizing(false);
	 var t = setTimeout(function () { buildScheduleDetailsDataT.fnAdjustColumnSizing(false);}, 100);
}
function fnVarSubmitForm(act){
	disableKeyFieldsKeys(false);
	enableFormItemsKeys(false);
	showProgressBar();
	var mydata = $("#frmAllocationKeys").serialize();
	fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({
		type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		url: act,
		data: mydata,
		success: function(response, textStatus, xhr) {
			$('#lightcontentSelection').html(response);
			activeGrid(1);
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
			 $('#divMakerVerifier > #addRowGrid').css('display','none');
         },
         error: function(xhr, textStatus, errorThrown) {
 	 		$('#lightcontentSelection').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound" javaScriptEscape="true" /></p>');
         }
     });
}
function fnSave(){
	if(fnKeysValidate('Modify')){
		fnVarSubmitForm("modifyAllocationKeys.html");
	}
}
function fnKeyDelete(){
	if(fnKeysValidate('Delete')){
		fnVarSubmitForm("deleteAllocationKeys.html");
	}
}
var flagChild = false;
function fnKeysValidate(operation){
    if(!fnValidateKeys(operation)){
		return false;
	}
	if(!fnValidateKeysChng(operation)){
		return false;
	}
	if(!flagChild){
		showAlert("<message:message code='allocationKeys' javaScriptEscape='true' />", "<message:message code='alertatleastonerow' javaScriptEscape='true' />", 'error', '');
		return false;
	}	
	return true;
}
function fnValidateKeys(operation){
	var array1= new Array();
	var flag = false;
	var intCount = document.frmAllocationKeys.htxtAllocationKeys.value;
	for (intidx=0 ; intidx < intCount ; intidx++){
		if(document.getElementById("chkKeys"+intidx).checked){
			flag = true;
			flagChild = true;
			if(!fnDoValidateKeys(intidx)){return false;};
			if(!fnValidateDynamicScreens(operation, pVerification,  currentMaker, 'lstAllocationKeyStatus'+ intidx, "lstKeyRecordIndicator"+ intidx, "htxtKeyDatabasestatus"+ intidx, "txtKeyMaker"+ intidx)){return false;};
		}
		array1.push(document.getElementById("txtKeySequence" + intidx).value);
	}
	for(var i=0;i<array1.length;i++){
		for(var j=i+1;j<array1.length;j++){
			if(array1[i]==array1[j]){
				showAlert("<message:message code='keySequence' javaScriptEscape='true' />", "<message:message code='alertKeySequenceRepeatedValidKeySequence' javaScriptEscape='true' />", 'error', '');
				return false;
			}
		}
	}
	return true;
}
function fnValidateKeysChng(operation){
	var array1= new Array();
	var flag = false;
	var intCount = document.frmAllocationKeys.htxtAllocationKeysChng.value;
	for (intidx=0 ; intidx < intCount ; intidx++){
		if(document.getElementById("chkKeysChng"+intidx).checked){
			flag = true;
			flagChild = true;
			if(document.getElementById('lstKeyDataSource').value == "-1"){
				showAlert("<message:message code='dataSource' javaScriptEscape='true' />", "<message:message code='alertPleaseEelectValueForDataSource' javaScriptEscape='true' />", 'error', 'lstKeyDataSource');
				return false;
			}
			if(document.getElementById('lstKeysChngStartMonth').value == "-1"){
				showAlert("<message:message code='startMonth' javaScriptEscape='true' />", "<message:message code='alertStartMonth' javaScriptEscape='true' />", 'error', 'lstKeysChngStartMonth');
				return false;
			}
			if(!fnDoValidateKeysChng(intidx)){return false;};
			if(!fnValidateDynamicScreens(operation, pVerification,  currentMaker, 'lstAllocationKeyChngStatus'+ intidx, "lstKeyChngRecordIndicator"+ intidx, "htxtKeyChngDatabasestatus"+ intidx, "txtKeyChngMaker"+ intidx)){return false;};
		}
		array1.push(document.getElementById("txtKeyChngSequence" + intidx).value);
	}
	for(var i=0;i<array1.length;i++){
		for(var j=i+1;j<array1.length;j++){
			if(array1[i]==array1[j]){
				showAlert("<message:message code='keySequence' javaScriptEscape='true' />", "<message:message code='alertKeyChangeSequenceRepeatedValidKeyChangeSequenc' javaScriptEscape='true' />", 'error', '');
				return false;
			}
		}
	}
	return true;
}
function fnViewApprovedKeys(idx){
	var varYear = document.getElementById('txtKeysYear').value;
	var varAllocationSeq = document.getElementById('txtKeysKeyId').value;
	var varOucSeq = document.getElementById('txtKeySequence'+idx).value;
	var queryString='';
	queryString=queryString+'year='+varYear;
	queryString=queryString+'&keyId='+varAllocationSeq;
	queryString=queryString+'&keySequence='+varOucSeq;
    if(ajx_req1){
	  	ajx_req1.abort();
   	}
    $('#lightcontentreview').css('z-index','1010');
	$('#lightcontentreview').css('left','30%');
	$('#lightcontentreview').css('top','10%');
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'reviewAllocationKeys.html?'+queryString,
		 	 type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		 	 async:false,
		 	 beforeSend: function (){
		 	  	document.getElementById('lightcontentreview').style.display='none';
				document.getElementById('fadecontentreview').style.display='none';	
	   		    showProgressBar();
		 	 },complete: function (){
		         hideProgressBar();
		         document.getElementById('lightcontentreview').style.display='block';
		         document.getElementById('fadecontentreview').style.display='block';
		 	 },success: function(output) {
			 	 if(output!="" && output!="0"){
				 	 $('#lightcontentreview').html(output);
			      }else{
			 		 $('#lightcontentreview').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/></p>');
			      }
	 			}
		  });
}
function fnViewApprovedKeysChng(idx){
	var varYear = document.getElementById('txtKeysYear').value;
	var varAllocationSeq = document.getElementById('txtKeysKeyId').value;
	var varSbuSeq = document.getElementById('txtKeyChngSequence'+idx).value;
	var startMonth = document.getElementById('lstKeysChngStartMonth').value;
	var dataSource = document.getElementById('lstKeyDataSource').value;
	var queryString='';
	queryString=queryString+'year='+varYear;
	queryString=queryString+'&keyId='+varAllocationSeq;
	queryString=queryString+'&keySequence='+varSbuSeq;
	queryString=queryString+'&startMonth='+startMonth;
	queryString=queryString+'&dataSource='+dataSource;
    if(ajx_req1){
	  	ajx_req1.abort();
   	}
    $('#lightcontentreview').css('z-index','1010');
	$('#lightcontentreview').css('left','30%');
	$('#lightcontentreview').css('top','10%');   	
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'reviewAllocationKeysChng.html?'+queryString,
		 	 type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		 	 async:false,
		 	 beforeSend: function (){
		 	  	document.getElementById('lightcontentreview').style.display='none';
				document.getElementById('fadecontentreview').style.display='none';	
   		        showProgressBar();
		 	 },complete: function (){
		         hideProgressBar();
		         document.getElementById('lightcontentreview').style.display='block';
		         document.getElementById('fadecontentreview').style.display='block';
		 	 },success: function(output) {
			 	 if(output!="" && output!="0"){
				 	 $('#lightcontentreview').html(output);
			      }else{
			 		 $('#lightcontentreview').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/></p>');
			      }
	 			}
		  });
}

function fnClose(){
	document.getElementById('lightcontentSelection').style.display='none';
	document.getElementById('fadecontentSelection').style.display='none';
	$('#commonOverlay').remove();
}
</script>
<div class="wowwindow-controlbar">
	<div class="close" title="<message:message code="clickToClose"/>"  style="cursor:pointer;margin-top:5px;" onClick="fnClose();"></div>
	<div class="wowwindow-title"><th class="ui-state-default" nowrap><message:message code="allocationKeys"/></th></div>
 </div>
 
<div class="slidingDivSelection" style="display: block;width: 100%;height: 100%;position: 5px;overflow: auto;border:0px !important;">
<div id="innerDiv">
<form  action="post" name="frmAllocationKeys" id="frmAllocationKeys">
	<input type="hidden" id="popup" name="popup"/>
	<input type= "hidden" name="verificationRequired" id="verificationRequired" value="<%=allocationControlsVb.isVerificationRequired()%>">
	
	<input type="hidden" id="varIdPreviousActionType" name="previousActionType"/>
	<input type= "hidden" name="htxtAllocationKeys" id="htxtAllocationKeys" value="<%=intKeysRecCount == 0 ? 1: intKeysRecCount%>">
	<input type="hidden" id="htxtAllocationKeysChng" name="htxtAllocationKeysChng" value="<%=intKeysChngRecCount == 0 ? 1: intKeysChngRecCount%>">
	
	
	<input type="hidden" name="KeysInternalStatus" id="txtKeysInternalStatus" value="<%=allocationKeysVb.getInternalStatus() %>"/>
	<input type="hidden" name="KeysCurrentPage" id="txtKeysCurrentPage" value="<%=allocationKeysVb.getCurrentPage() %>"/>
	<input type="hidden" name="KeysTotalRows" id="txtKeysTotalRows" value="<%=allocationKeysVb.getTotalRows() %>"/>	
	
	<input type="hidden" name="KeysChngInternalStatus" id="txtKeysChngInternalStatus" value="<%=allocationKeyChangesVb.getInternalStatus() %>"/>
	<input type="hidden" name="KeysChngCurrentPage" id="txtKeysChngCurrentPage" value="<%=allocationKeyChangesVb.getCurrentPage() %>"/>
	<input type="hidden" name="KeysChngTotalRows" id="txtKeysChngTotalRows" value="<%=allocationKeyChangesVb.getTotalRows() %>"/>	

	<input type="hidden" name="year" id="txtKeysYear" value="<%=allocationControlsVb.getYear() %>"/>
	<input type="hidden" name="keyId" id="txtKeysKeyId" value="<%=allocationControlsVb.getKeyId() %>"/>	

<div id="keysTable" style="display:none;">
	<div id="keysFunction" class="x-hide-display">
			<table border="0"  id="tableID"  width="35%" cellpadding="0" style="height:auto;padding-bottom:10px !important;">
			<tr>
				<td width="7%"><message:message code="year" />&nbsp;<span style="color:red;">*</span></td>
				<td width="10%"><label style="color: blue;"><%= allocationControlsVb.getYear()%></label></td>
				<td width="10%"><message:message code="sequence" />&nbsp;<span style="color:red;">*</span></td>
				<td width="10%"><label style="color: blue;"><%= allocationControlsVb.getKeyId()%></label></td>
			</tr>
		</table>
		<%@include file="AllocationKeys.jsp"%>
	</div>
	<div id="keysChngFunction" class="x-hide-display">
		<table border="0"  id="tableID"  width="50%" cellpadding="0" style="height:auto;padding-bottom:10px !important;">
			<tr>
				<td width="25%"><message:message code="year" />&nbsp;<span style="color:red;">*</span></td>
				<td width="25%"><label style="color: blue;"><%= allocationControlsVb.getYear()%></label></td>
				<td width="25%"><message:message code="sequence" />&nbsp;<span style="color:red;">*</span></td>
				<td width="25%"><label style="color: blue;"><%= allocationControlsVb.getKeyId()%></label></td>
			</tr>
			<tr>
				<td width="25%"><message:message code="dataSource" />&nbsp;<span style="color:red;">*</span></td>
				<td width="25%"><label style="color: blue;">
				<select name="dataSource" id="lstKeyDataSource" onchange="fnChangeDataSourceMonth()">
				<option value="-1"><message:message code="select" /></option>
				<% for (AlphaSubTabVb alphaSubTabVb : dateSourceAC){
					if (allocationKeyChangesVb.getDataSource().equalsIgnoreCase(alphaSubTabVb.getAlphaSubTab())){%>
						<option Selected value = "<%=alphaSubTabVb.getAlphaSubTab()%>" >  <%=alphaSubTabVb.getDescription().trim()%></option>
					<%}else{%>
						<option value = "<%=alphaSubTabVb.getAlphaSubTab()%>" >  <%=alphaSubTabVb.getDescription().trim()%></option>
					<%}}%>
				</select>
				</td>
				<td width="25%"><message:message code="startMonth" />&nbsp;<span style="color:red;">*</span></td>
				<td width="25%"><label style="color: blue;">
					<select  name="startMonth" id="lstKeysChngStartMonth" onchange="fnChangeDataSourceMonth()">
					<option value="-1"><message:message code="select" /></option>
					<% for (AlphaSubTabVb alphaSubTabVb : monthAC){
						if (allocationKeyChangesVb.getStartMonth().equalsIgnoreCase(alphaSubTabVb.getAlphaSubTab())){%>
							<option Selected value = "<%=alphaSubTabVb.getAlphaSubTab()%>" >  <%=alphaSubTabVb.getDescription().trim()%></option>
						<%}else{%>
							<option value = "<%=alphaSubTabVb.getAlphaSubTab()%>" >  <%=alphaSubTabVb.getDescription().trim()%></option>
						<%}}%>
					</select>
				</td>
			</tr>
		</table>
		<%@include file="AllocationKeyChanges.jsp"%>
	</div>
</div>
</form>
</div>
</div>
<% if(!"Clear".equalsIgnoreCase(actionType) && !"Add".equalsIgnoreCase(actionType)){%>
<script type="text/javaScript">
	disableKeyFieldsKeys(true);
</script>
<%}%>
<% if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length() > 0){
	if("F".equalsIgnoreCase(strSeverity)){%>
		<script>
			actionType = '<%=allocationControlsVb.getPreviousActionType()%>';		
 			showAlert("<message:message code='error' javaScriptEscape='true' />", "<%=strResult%>", 'error', '');
		</script>	
<%}else if("S".equalsIgnoreCase(strSeverity)){%>
		<script>
			showAlert("<message:message code='success' javaScriptEscape='true' />", "<%=strResult%>", '', '');
			enableFormItemsKeys(true);
			document.getElementById("divMakerVerifier").style.display='none';
		</script>
<%}}%>
<div id="lightcontentreview" class="white_overlaycontentreviewselection">
	<div class="wowwindow-controlbar">
		<div onclick="lightclosereview();" title="<message:message code="clickToClose"/>" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
		<span class="wowwindow-title"><message:message code='review' /></span>
	</div>
	<div class="slidingDivreview" style="display: block;background-color:#000;height:500px;width:560px;">
	</div>
</div>
<div id="fadecontentreview" class="black_overlaycontentselection"></div>
<script>
hideProgressBar();
document.getElementById('varIdPreviousActionType').value = actionType;
</script>
<div id="popButtonGrid" style="height:auto;background-color: #D4EEF9 !important">
<%if("QueryResults".equalsIgnoreCase(actionType)){%>
<table id="btnSaveClose" border="0" width="300" align="center">
  <tr>
    <td id="tdApproverec" width="70">
      <div align="center" id="imgSave" >
      	<a href="#" class="button save" id="buttonSave" title="<message:message code="save" />" onclick="fnSave()"><message:message code="save" /></a>
      </div>
    </td>
    <td style="width:10%"></td>
    <td id="tdApproverec" width="70">
      <div align="center" id="imgSave" >
      	<a href="#" class="button delete" id="buttonDelete" title="<message:message code="delete" />" onclick="fnKeyDelete()"><message:message code="delete" /></a>
      </div>
    </td>
    <td style="width:10%"></td>
    <td width="70" id="tdRejectrec" > 
      <div align="center" id="imgClose" >
       <a href="#" class="button reject" title="<message:message code="close" />" onclick="fnClose()"><message:message code="close" /></a>
      </div>
    </td>
</tr>
</table>
<%}else{%>
<table id="btnOnlyClose" border="0" width="300" align="center">
  <tr>
    <td style="width:10%"></td>
    <td width="70" id="tdRejectrec" > 
      <div align="center" id="imgClose" >
       <a href="#" style="width:35px" class="button reject" title="<message:message code="close" />" onclick="fnClose()"><message:message code="close" /></a>
      </div>
    </td>
</tr>
</table>
<%}%>
</div>
<style>
#varTab2 > .x-panel-bwrap{
	border:1px solid #8db2e3;
}
#varTab2{
	width:100% !important;
}
#varTab2 > .x-panel-bwrap > .x-panel-body {
	width:100% !important;
	
}
#varTab1 > .x-panel-bwrap{
	border:1px solid #8db2e3;
}
#varTab1{
	width:100% !important;
}
#varTab1 > .x-panel-bwrap > .x-panel-body {
	width:100% !important;
	
}
</style>