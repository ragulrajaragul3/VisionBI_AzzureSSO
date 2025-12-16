<%@page import="org.apache.activemq.kaha.MapContainer"%>
<%@page import="javax.swing.text.Document"%>
<%@page import="com.vision.util.ValidationUtil"%>
<%@include file="taglib_includes.jsp" %>
<%@include file="MagnifierFunction.jsp"%>
<%@page import="java.util.Map"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@page import="com.vision.wb.AllocationFunctionWb"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.vb.AllocationFunctionVb"%>
<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@page import="java.io.BufferedReader"%>
<%@page import="java.io.File"%>
<%@page import="java.io.FileReader"%>
<%@include file="StringUtils.jsp"%>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<%	/* JSP Variables Initialisation */
  	String actionType = "Clear";
  	String strMakerName       = "";
  	String strResult = "";
  	String tabActionType = "";
  	String strSeverity = "S";
  	int Ctr =0;
	Map map = null;	
  	String strVerifierName    = "";
	ExceptionCode exceptionCode = null;
	AllocationFunctionVb allocationFunctionVb = null;
	NumSubTabVb vObjNumTab   = null;
	AlphaSubTabVb vObjAlphaTab = null;
	ArrayList dataSource= null;

	HttpSession httpses = request.getSession();
	int queryPopupLength = -1;
	if(session.getAttribute("QueryPopupResult")!=null){
		String listResult =(String) session.getAttribute("QueryPopupResult");
		queryPopupLength = Integer.parseInt(listResult);
	}
	if(httpses.getAttribute("pageLoadValues") != null){
		List list = (ArrayList)httpses.getAttribute("pageLoadValues");
		if (list != null && list.size()>0){
			dataSource = (ArrayList) list.get(0);
		}		
	}
	if("Clear".equalsIgnoreCase(actionType)){
		allocationFunctionVb = new AllocationFunctionVb();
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
		allocationFunctionVb = (AllocationFunctionVb)exceptionCode.getOtherInfo();
		actionType = exceptionCode.getActionType();
	}
	if(request.getAttribute("QueryResults") != null){
		List queryList = (ArrayList)request.getAttribute("QueryResults");
		actionType = (String)queryList.get(0);
		exceptionCode = (ExceptionCode)queryList.get(1);
		tabActionType = (String)queryList.get(2);
		allocationFunctionVb = (AllocationFunctionVb)exceptionCode.getOtherInfo();
	}
		String popup  ="";


	%>

<script>
var dbStatus = '<%=allocationFunctionVb.getDbStatus()%>';
screenVerificationReqd = '<%=allocationFunctionVb.isVerificationRequired()%>';
actionType = '<%=actionType%>';
var varTabActionType = '<%=tabActionType%>';
isTabScreen = true;
actionSeverity = 'S';
recordMaker = '<%=allocationFunctionVb.getMaker()%>';
recordIndicator = '<%=allocationFunctionVb.getRecordIndicator()%>';
actionSeverity = '<%=strSeverity%>';

function fnClear(){
$("#txtCsrfPreventionSalt").prop("disabled",false);
	fnSubmitForm("clearAllocationFunction.html","frmAllocationFunction");
}
function fnMove(){
	if(!fnValidateMove()){
		return;
	}
	fnSubmitForm("moveAllocationFunction.html","frmAllocationFunction");
}
function fnCopy(){
	if(!fnValidateCopy()){
		return;
	}
	fnSubmitForm("copyAllocationFunction.html","frmAllocationFunction");
}
function disableKeyFields(disableValue){}
function fnDelete(){
	if(!fnValidateDelete()){
		return;
	}
	fnSubmitForm("deleteAllocationFunction.html","frmAllocationFunction");
}
var ajx_req1;
function fnQuery(){
	if(!fnValidateCopy()){
		return;
	}
	fnSubmitForm("copyAllocationFunction.html","frmAllocationFunction");
}
function fnEnableMoveRow(){
	$('.fromto').css('display','block');
    if (document.frmAllocationFunction.strAll.disabled == false)
   		document.frmAllocationFunction.strAll.checked = false;
			document.frmAllocationFunction.strAll.value = "R";
		document.getElementById("txtMoveStrRange").value="on";
		document.getElementById("txtMoveStrRange").checked="checked";
		document.frmAllocationFunction.fromAllocationSeq.value="";
		document.frmAllocationFunction.toAllocationSeq.value="";
}
function fnDisableMoveRow(ctrlName){
	$('.fromto').css('display','none');
    if (document.frmAllocationFunction.strRange.disabled == false)
   		document.frmAllocationFunction.strRange.checked = false;
		document.frmAllocationFunction.strRange.value = "";
		document.getElementById("txtMoveStrAll").value="A";
		document.getElementById("txtMoveStrAll").checked="checked";
		document.frmAllocationFunction.fromAllocationSeq.value="0";
		document.frmAllocationFunction.toAllocationSeq.value="0";
}
function fnDeleteEnableMoveRow(){
	$('.fromto').css('display','block');
    if (document.frmAllocationFunction.strDltAll.disabled == false)
   		document.frmAllocationFunction.strDltAll.checked = false;
			document.frmAllocationFunction.strDltAll.value = "R";
		document.getElementById("txtDeleteStrRange").value="on";
		document.getElementById("txtDeleteStrRange").checked="checked";
		document.getElementById("txtDeleteFromAllocationSeq").value="";
		document.getElementById("txtDeleteToAllocationSeq").value="";
}
function fnDeleteDisableMoveRow(ctrlName){
	$('.fromto').css('display','none');
    if (document.frmAllocationFunction.strDeleteRange.disabled == false)
   		document.frmAllocationFunction.strDeleteRange.checked = false;
		document.frmAllocationFunction.strDeleteRange.value = "";
		document.getElementById("txtDeleteStrAll").value="A";
		document.getElementById("txtDeleteStrAll").checked="checked";
		document.getElementById("txtDeleteFromAllocationSeq").value="0";
		document.getElementById("txtDeleteToAllocationSeq").value="0";
}
function fnCopyEnableMoveRow(){
	$('.fromto').css('display','block');
    if (document.frmAllocationFunction.strCopyAll.disabled == false)
   		document.frmAllocationFunction.strCopyAll.checked = false;
			document.frmAllocationFunction.strCopyAll.value = "R";
		document.getElementById("txtCopyStrRange").value="on";
		document.getElementById("txtCopyStrRange").checked="checked";
		document.getElementById("txtCopyFromAllocationSeq").value="";
		document.getElementById("txtCopyToAllocationSeq").value="";
}
function fnCopyDisableMoveRow(ctrlName){
	$('.fromto').css('display','none');
    if (document.frmAllocationFunction.strCopyRange.disabled == false)
   		document.frmAllocationFunction.strCopyRange.checked = false;
		document.frmAllocationFunction.strCopyRange.value = "";
		document.getElementById("txtCopyStrAll").value="A";
		document.getElementById("txtCopyStrAll").checked="checked";
		document.getElementById("txtCopyFromAllocationSeq").value="0";
		document.getElementById("txtCopyToAllocationSeq").value="0";
}
function fnCheckAll(ctrlName){
	  if (document.frmAllocationFunction.chkAllocationControls.disabled == false)
	   		document.frmAllocationFunction.chkAllocationControls.checked = document.getElementById(ctrlName).checked;
	  if (document.frmAllocationFunction.chkAllocationProduct.disabled == false)
		   document.frmAllocationFunction.chkAllocationProduct.checked = document.getElementById(ctrlName).checked;
	  if (document.frmAllocationFunction.chkAllocationVariableKeys.disabled == false)
		   document.frmAllocationFunction.chkAllocationVariableKeys.checked = document.getElementById(ctrlName).checked;
	  if (document.frmAllocationFunction.chkAllocationKeys.disabled == false)
		   document.frmAllocationFunction.chkAllocationKeys.checked = document.getElementById(ctrlName).checked;
	  if (document.frmAllocationFunction.chkAllocationLink.disabled == false)
		   document.frmAllocationFunction.chkAllocationLink.checked = document.getElementById(ctrlName).checked;
	  if (document.frmAllocationFunction.chkAllocationFixedAmmounts.disabled == false)
		   document.frmAllocationFunction.chkAllocationFixedAmmounts.checked = document.getElementById(ctrlName).checked;
	  if (document.frmAllocationFunction.chkAllocationOUC.disabled == false)
		   document.frmAllocationFunction.chkAllocationOUC.checked = document.getElementById(ctrlName).checked;
	  if (document.frmAllocationFunction.chkAllocationUnitCost.disabled == false)
		   document.frmAllocationFunction.chkAllocationUnitCost.checked = document.getElementById(ctrlName).checked;
	  if (document.frmAllocationFunction.chkAllocationDataSets.disabled == false)
		   document.frmAllocationFunction.chkAllocationDataSets.checked = document.getElementById(ctrlName).checked;
	  if (document.frmAllocationFunction.chkAllocationVarKeysOUCs.disabled == false)
		   document.frmAllocationFunction.chkAllocationVarKeysOUCs.checked = document.getElementById(ctrlName).checked;
	  if (document.frmAllocationFunction.chkAllocationVarKeysProd.disabled == false)
		   document.frmAllocationFunction.chkAllocationVarKeysProd.checked = document.getElementById(ctrlName).checked;
	  if (document.frmAllocationFunction.chkAllocationSbus.disabled == false)
		   document.frmAllocationFunction.chkAllocationSbus.checked = document.getElementById(ctrlName).checked;
	  if (document.frmAllocationFunction.chkAllocationVarKeySbus.disabled == false)
		   document.frmAllocationFunction.chkAllocationVarKeySbus.checked = document.getElementById(ctrlName).checked;
	}
function selectChAllocationVariableKeys(ctrlName){
	  if (document.frmAllocationFunction.chkAllocationVariableKeys.disabled == false)
		   document.frmAllocationFunction.chkAllocationVariableKeys.checked = document.getElementById(ctrlName).checked;
	  if (document.frmAllocationFunction.chkAllocationVarKeysOUCs.disabled == false)
		   document.frmAllocationFunction.chkAllocationVarKeysOUCs.checked = document.getElementById(ctrlName).checked;
	  if (document.frmAllocationFunction.chkAllocationVarKeysProd.disabled == false)
		   document.frmAllocationFunction.chkAllocationVarKeysProd.checked = document.getElementById(ctrlName).checked;
}
function fnValidateMove(){
	if(!stringHasValue(document.getElementById('txtYearMove').value)){
		$.msgBox({
		    title:"<message:message code='year' javaScriptEscape='true' />",
		    content:"<message:message code='alertpleaseEnterValueForYear' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() {document.getElementById('txtYearMove').focus();}
		});
		return false;
	}
	var minMonth= 0; 
	var maxMonth = 12;
	var minYear = 1900;
	var maxYear = 2100;
		
 	if (document.getElementById('txtYearMove').value.length != 4 || parseInt(document.getElementById('txtYearMove').value) == 0 || parseInt(document.getElementById('txtYearMove').value) < minYear || parseInt(document.getElementById('txtYearMove').value) > maxYear){
 		document.getElementById('txtYearMove').value = "";
 		document.getElementById('txtYearMove').focus();
 		$.msgBox({
		    title:"<message:message code='year' javaScriptEscape='true' />",
		    content:"Please enter a valid 4 digit year between "+minYear+" and "+maxYear +" !",
		    type:"error",
		    afterClose: function() {document.getElementById('txtYearMove').focus();}
		});
		return false;
	}
 	if (document.getElementById('txtMoveStrRange').checked == true){
 		if(document.getElementById('txtToAllocationSeq').value == ""){
 			document.getElementById('txtToAllocationSeq').focus();
 			$.msgBox({
 			    title:"<message:message code='To' javaScriptEscape='true' />",
 			    content:"<message:message code='alertPleaseEnterValueTo' javaScriptEscape='true' />",
 			    type:"error",
 			    afterClose: function() {document.getElementById('txtToAllocationSeq').focus();}
 			});
         return false;
       }
 		if((document.getElementById('txtFromAllocationSeq').value == "")){
 			document.getElementById('txtFromAllocationSeq').focus();
 			$.msgBox({
 			    title:"<message:message code='from' javaScriptEscape='true' />",
 			    content:"<message:message code='alertPleaseEnterValueFrom' javaScriptEscape='true' />",
 			    type:"error",
 			    afterClose: function() {document.getElementById('txtFromAllocationSeq').focus();}
 			});
         return false;
       } 
 	   if(parseInt(document.getElementById('txtToAllocationSeq').value) <= parseInt(document.getElementById('txtFromAllocationSeq').value)){
 		 	document.getElementById('txtFromAllocationSeq').focus();
 		 	$.msgBox({
 			    title:"<message:message code='from' javaScriptEscape='true' />",
 			    content:"<message:message code='alertFromRangeMustBeLessThanToRange' javaScriptEscape='true' />",
 			    type:"error",
 			    afterClose: function() {document.getElementById('txtFromAllocationSeq').focus();}
 			});
			return false;
		}	
    }
	return true;
}

function fnValidateDelete(){
	if(!stringHasValue(document.getElementById('txtDeleteYear').value)){
		$.msgBox({
		    title:"<message:message code='year' javaScriptEscape='true' />",
		    content:"<message:message code='alertpleaseEnterValueForYear' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() {document.getElementById('txtDeleteYear').focus();}
		});
		return false;
	}
	var minMonth= 0; 
	var maxMonth = 12;
	var minYear = 1900;
	var maxYear = 2100;
 	if (document.getElementById('txtDeleteYear').value.length != 4 || parseInt(document.getElementById('txtDeleteYear').value) == 0 || parseInt(document.getElementById('txtDeleteYear').value) < minYear || parseInt(document.getElementById('txtDeleteYear').value) > maxYear){
 		document.getElementById('txtDeleteYear').value = "";
 		document.getElementById('txtDeleteYear').focus();
 		$.msgBox({
		    title:"<message:message code='year' javaScriptEscape='true' />",
		    content:"Please enter a valid 4 digit year between "+minYear+" and "+maxYear +" !",
		    type:"error",
		    afterClose: function() {document.getElementById('txtDeleteYear').focus();}
		});
		return false;
	}
 	if (document.getElementById('txtDeleteStrRange').checked == true){
 		if(document.getElementById('txtDeleteToAllocationSeq').value == ""){
 			document.getElementById('txtDeleteToAllocationSeq').focus();
 			$.msgBox({
 			    title:"<message:message code='To' javaScriptEscape='true' />",
 			    content:"<message:message code='alertPleaseEnterValueTo' javaScriptEscape='true' />",
 			    type:"error",
 			    afterClose: function() {document.getElementById('txtDeleteToAllocationSeq').focus();}
 			});
         return false;
       }
 		if((document.getElementById('txtDeleteFromAllocationSeq').value == "")){
 			document.getElementById('txtDeleteFromAllocationSeq').focus();
 			$.msgBox({
 			    title:"<message:message code='from' javaScriptEscape='true' />",
 			    content:"<message:message code='alertPleaseEnterValueFrom' javaScriptEscape='true' />",
 			    type:"error",
 			    afterClose: function() {document.getElementById('txtDeleteFromAllocationSeq').focus();}
 			});
         return false;
       } 
 	   if(parseInt(document.getElementById('txtDeleteToAllocationSeq').value) <= parseInt(document.getElementById('txtDeleteFromAllocationSeq').value)){
 		 	document.getElementById('txtDeleteFromAllocationSeq').focus();
 		 	$.msgBox({
 			    title:"<message:message code='from' javaScriptEscape='true' />",
 			    content:"<message:message code='alertFromRangeMustBeLessThanToRange' javaScriptEscape='true' />",
 			    type:"error",
 			    afterClose: function() {document.getElementById('txtDeleteFromAllocationSeq').focus();}
 			});
			return false;
		}	
    }

    if((document.getElementById('txtAllocationControls').checked==true) || (document.getElementById('txtAllocationDataSets').checked==true) || (document.getElementById('txtAllocationProducts').checked==true)
    	     || (document.getElementById('txtAllocationVariableKeys').checked==true) || (document.getElementById('txtAllocationVarKeyOUCs').checked==true) || (document.getElementById('txtAllocationVarKeyProd').checked==true)
    	     || (document.getElementById('txtAllocationKeys').checked==true) || (document.getElementById('txtAllocationUnitCosts').checked==true) || (document.getElementById('txtAllocationLines').checked==true)
    	     || (document.getElementById('txtAllocationFixedAmounts').checked==true) || (document.getElementById('txtAllocationOUCs').checked==true) || (document.getElementById('txtAllocationSBUs').checked==true)
    	     || (document.getElementById('txtAllocationVarKeySBUs').checked==true)){

    }else{
    	$.msgBox({
			    title:"<message:message code='error' javaScriptEscape='true' />",
			    content:"<message:message code='alertCheckAtleastOneTable' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() {}
			});
		return false;

    }    
 	return true;
}

function fnValidateCopy(){

	if(!stringHasValue(document.getElementById('txtCopyYear').value)){
		$.msgBox({
		    title:"<message:message code='year' javaScriptEscape='true' />",
		    content:"<message:message code='alertpleaseEnterValueForYear' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() {document.getElementById('txtCopyYear').focus();}
		});
		return false;
	}
	var minMonth= 0; 
	var maxMonth = 12;
	var minYear = 1900;
	var maxYear = 2100;
		 if (document.getElementById('txtCopyYear').value.length != 4 || parseInt(document.getElementById('txtCopyYear').value) == 0 || parseInt(document.getElementById('txtCopyYear').value) < minYear || parseInt(document.getElementById('txtCopyYear').value) > maxYear){
			document.getElementById('txtCopyYear').value = "";
			document.getElementById('txtCopyYear').focus();
			$.msgBox({
		    title:"<message:message code='year' javaScriptEscape='true' />",
		    content:"Please enter a valid 4 digit year between "+minYear+" and "+maxYear +" !",
		    type:"error",
		    afterClose: function() {document.getElementById('txtCopyYear').focus();}
		});
			return false;
		}
 	
		if (document.getElementById('txtCopyStrRange').checked == true){
			if(document.getElementById('txtCopyToAllocationSeq').value == ""){
				document.getElementById('txtCopyToAllocationSeq').focus();
				$.msgBox({
				    title:"<message:message code='To' javaScriptEscape='true' />",
				    content:"<message:message code='alertPleaseEnterValueTo' javaScriptEscape='true' />",
				    type:"error",
				    afterClose: function() {document.getElementById('txtCopyToAllocationSeq').focus();}
				});
		       return false;
		     }
			if((document.getElementById('txtCopyFromAllocationSeq').value == "")){
				document.getElementById('txtCopyFromAllocationSeq').focus();
				$.msgBox({
				    title:"<message:message code='from' javaScriptEscape='true' />",
				    content:"<message:message code='alertPleaseEnterValueFrom' javaScriptEscape='true' />",
				    type:"error",
				    afterClose: function() {document.getElementById('txtCopyFromAllocationSeq').focus();}
				});
			      return false;
			    } 
			  if(parseInt(document.getElementById('txtCopyToAllocationSeq').value) <= parseInt(document.getElementById('txtCopyFromAllocationSeq').value)){
			 	document.getElementById('txtCopyFromAllocationSeq').focus();
			 	$.msgBox({
				    title:"<message:message code='from' javaScriptEscape='true' />",
				    content:"<message:message code='alertFromRangeMustBeLessThanToRange' javaScriptEscape='true' />",
				    type:"error",
				    afterClose: function() {document.getElementById('txtCopyFromAllocationSeq').focus();}
				});
			return false;
			}	
		  }
	 	if(!stringHasValue(document.getElementById('txtCopyNewYear').value)){
			$.msgBox({
			    title:"<message:message code='year' javaScriptEscape='true' />",
			    content:"<message:message code='alertpleaseEnterValueForNewYear' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() {document.getElementById('txtCopyNewYear').focus();}
			});
			return false;
		}
		if (document.getElementById('txtCopyNewYear').value.length != 4 || parseInt(document.getElementById('txtCopyNewYear').value) == 0 || parseInt(document.getElementById('txtCopyNewYear').value) < minYear || parseInt(document.getElementById('txtCopyNewYear').value) > maxYear){
	 		document.getElementById('txtCopyNewYear').value = "";
	 		document.getElementById('txtCopyNewYear').focus();
	 		$.msgBox({
			    title:"<message:message code='newYear' javaScriptEscape='true' />",
			    content:"Please enter a valid 4 digit year between "+minYear+" and "+maxYear +" !",
			    type:"error",
			    afterClose: function() {document.getElementById('txtCopyNewYear').focus();}
			});
			return false;
		}
   		return true;
}

$(document).ready(function() {
	 var tabs = new Ext.TabPanel({
	        renderTo: 'tabs1',
	        width:'100%',
	        activeTab: 0,
	        margin:'10 0 0 10',
	        frame:true,
	        defaults:{autoHeight: true},
	        items:[
	            {contentEl:'moveFunction', title: '<message:message code="moveFunction" javaScriptEscape="true" />',id:'tab1'},
	            {contentEl:'deleteFunction', title: '<message:message code="deleteFunction" javaScriptEscape="true" />',id:'tab2'},
	            {contentEl:'copyFunction',title:'<message:message code="copyFunction" javaScriptEscape="true" />',id:'tab3'}
	        ]
	    });
	    
	document.getElementById('tabs1').style.display='block';
	if((document.getElementById('txtMoveStrAll').value=="") || (document.getElementById('txtMoveStrAll').value=="R")){
		document.getElementById("txtMoveStrAll").value="R";
		document.getElementById("txtMoveStrRange").value="on";
		document.getElementById("txtMoveStrRange").checked="checked";
		 if (document.frmAllocationFunction.strAll.disabled == false)
		   	document.frmAllocationFunction.strAll.checked = false;
	}else{
		$('.fromto').css('display','none');
		document.getElementById("txtMoveStrAll").value="A";
		document.getElementById("txtMoveStrAll").checked="checked";
		 if (document.frmAllocationFunction.strRange.disabled == false)
		   	document.frmAllocationFunction.strRange.checked = false;
	}
	if((document.getElementById('txtDeleteStrAll').value=="") || (document.getElementById('txtDeleteStrAll').value=="R")){
		document.getElementById("txtDeleteStrAll").value="R";
		document.getElementById("txtDeleteStrRange").value="on";
		document.getElementById("txtDeleteStrRange").checked="checked";
		 if (document.frmAllocationFunction.strDltAll.disabled == false)
		   	document.frmAllocationFunction.strDltAll.checked = false;
	}else{
		$('.fromto').css('display','none');
		document.getElementById("txtDeleteStrAll").value="A";
		document.getElementById("txtDeleteStrAll").checked="checked";
		if(document.frmAllocationFunction.strDeleteRange.disabled == false)
			document.frmAllocationFunction.strDeleteRange.checked = false;
	}

	tabs.getItem('tab1').on('activate', function(){
		if(varTabActionType == "")
			setTabProfile( 'Move',currentMaker, 'Y', pModify, pDelete, actionSeverity);
		});
		tabs.getItem('tab2').on('activate', function(){
		if(varTabActionType == "")
			setTabProfile( 'Delete',currentMaker,  pAdd, pModify, 'Y', actionSeverity);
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
	});
	tabs.getItem('tab3').on('activate', function(){
		if(varTabActionType == "")
			setTabProfile( 'Copy',currentMaker,  pAdd, 'Y', pDelete, actionSeverity);
			$('#lstCopyDataSource').addClass('chosen-select');
			$('#txtCopyNewDataSource').addClass('chosen-select');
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
	});
	if(varTabActionType == "MoveResult"){
		tabs.getItem('tab1').isVisible();
		tabs.setActiveTab(0);
		tabs.getItem('tab2').disable();
		tabs.getItem('tab3').disable();
	}else if(varTabActionType == "DeleteResult"){
		tabs.getItem('tab2').isVisible();
		tabs.setActiveTab(1);
		tabs.getItem('tab1').disable();
		tabs.getItem('tab3').disable();			
	}else if(varTabActionType == "CopyResult"){
		tabs.getItem('tab3').isVisible();
		tabs.setActiveTab(2);
		tabs.getItem('tab1').disable();
		tabs.getItem('tab2').disable();
	}
	if(varTabActionType == "DeleteResult" && $('#txtStrSeverity').val() == "F"){
		setTabProfile( 'Delete',currentMaker,  pAdd, pModify, 'Y', actionSeverity);
	}
	if(varTabActionType == "CopyResult" && $('#txtStrSeverity').val() == "F"){
		setTabProfile( 'Copy',currentMaker,  pAdd, pModify, 'Y', actionSeverity);
	}
	if(varTabActionType == "MoveResult" && $('#txtStrSeverity').val() == "F"){
		setTabProfile( 'Move',currentMaker,  pAdd, pModify, 'Y', actionSeverity);
	}
	var cenH=$('#center').parent().height();
	var mvH=50;
	var dataH=cenH - mvH+"px";
	$('#mainDiv').css('height',dataH);
	
});


</script>
<div id="mainDiv">
<form  action="post" name="frmAllocationFunction" id="frmAllocationFunction">
	<input type="hidden" id="popup" name="popup"/>
	<input type="hidden" id="idPreviousActionType" name="previousActionType"/>
	<input type="hidden" id="txtStrSeverity" value="<%=strSeverity%>"/>
	<input type="hidden" name="csrfPreventionSalt" id="txtCsrfPreventionSalt" value="<c:out value='${csrfPreventionSalt}'/>"/>

  <div id="tabs1" style="display:none;">

	<div id="moveFunction" class="x-hide-display">
		<table width="25%" border="0" cellspacing="0" cellpadding="0" id="tableID">	
			 <tbody>
				<tr>
					<td id="tdID" nowrap><message:message code="year"/>&nbsp;<span style="color:red;">*</span></td>
					<td id="tdID">
					 <input class=" x-form-text x-form-field" type="text"  autocomplete="off" style="width:120px; text-align:right;" value="<%=allocationFunctionVb.getYear()%>"
					 onkeypress="return blockNonNumbers(this, event, false, false);" 
					 name="year" id="txtYearMove" maxlength=4 onblur="fnOnlyInt(event, this);" onkeypress="fnOnlyInt(event, this);">
				</td>
				</tr>
				<tr>
					<td id="tdID" nowrap><message:message code="allocationSequence"/></td>
					<td id="tdID" style="font-weight:normal">
  					  <input type="radio" name="strRange" id="txtMoveStrRange" onClick="fnEnableMoveRow()" value="<%=allocationFunctionVb.getStrRange()%>"> 
					  <label style="padding-left:20px" for="txtMoveStrRange"><span></span><message:message code="range"/></label>
					</td>
					</tr>
				</tbody>	
			</table>
					
			<div style="margin-left: 15%; margin-top: -10px;">
				<table class="fromto" style="display: block;" width="50%" border="0" cellspacing="0" cellpadding="0" id="tableID">	
					<tr>
						<td id="tdID" style="font-weight:normal;" nowrap><message:message code="from"/></td>
						<td id="tdID" nowrap style="width:100px;font-weight:normal;">
							<input class=" x-form-text x-form-field" type="text"  autocomplete="off" style="width: 100px;margin-left: 20px;text-align:right;" value="<%=allocationFunctionVb.getFromAllocationSeq()%>"
			                name="fromAllocationSeq" id="txtFromAllocationSeq" maxlength=12 onkeypress="return blockNonNumbers(this, event, false, false);"/>
			 			</td>
			 			<td id="tdID" nowrap style="padding-left:15px;padding-right:30px;font-weight:normal"><message:message code="To"/></td>
						<td id="tdID" style="padding-left:10px;">
							<input class=" x-form-text x-form-field" type="text"  autocomplete="off" style="width: 100px;margin-left: -30px;text-align:right;" value="<%=allocationFunctionVb.getToAllocationSeq()%>"
			               
			               name="toAllocationSeq" id="txtToAllocationSeq" maxlength=12 onkeypress="return blockNonNumbers(this, event, false, false);"/>
			 			</td>
			 		</tr>
				</table>
		    </div>
		    
			<div style="margin-left: 154px; margin-top: -10px;margin-bottom: 10px;">
				<table width="50%" border="0" cellspacing="0" cellpadding="0" id="tableID">	
					<tr>
						<td  id="tdID" nowrap></td>
						<td  id="tdID" style="font-weight:normal;padding-left: 2.5%">
	  					  <input type="radio" id="txtMoveStrAll" name="strAll" onClick="fnDisableMoveRow('txtMoveStrAll');" value="<%=allocationFunctionVb.getStrAll()%>"> 
						  <label for="txtMoveStrAll"><span></span><message:message code="all" /></label>
						</td>
					</tr>
				</table>	
			</div>
			<% 
			if(request.getAttribute("QueryResults") != null && "MoveResult".equalsIgnoreCase(tabActionType)){
 				if(allocationFunctionVb.getStrTableList()!=null){
 			%>
	 		<table style="width:40% !important" border="0" cellspacing="0" cellpadding="0" id="tableID" align="center" class="disptable">
	           <thead>
	               <tr>
			        <th class="ui-state-default" nowrap><message:message code="siNo"/></th>
			        <th class="ui-state-default" nowrap><message:message code="tableName"/></th>
			        <th class="ui-state-default" nowrap><message:message code="status"/></th>
	              </tr>
	           </thead>
	        <% 			
				String [] s2 = allocationFunctionVb.getStrTableList().split("!"); 
				String v = "";
				    for( int i = 0; i < s2.length; i++){
        				v=s2 [i];
           				String[] k=v.split(";");
   					    for( int j = 0; j < 1; j++){
		    %>		
		 		<tr <%if(i%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>>
					<td id="tdID" style="font-weight:normal;color:#000;text-align:center;" nowrap><%=i+1%></td>
					<td id="tdID" style="font-weight:normal;color:#000;" nowrap><%=k[0]%></td>
					<td id="tdID" style="font-weight:normal;color:#000;" nowrap><%=k[2]%> rows affected</td>
				</tr>
		    <% } %>
		    <% } %>
		      </table> 
		    <% } %> 
		    <% } %> 
		  
	</div>
	
	<div id="deleteFunction" class="x-hide-display">
		<table width="31%" border="0" cellspacing="0" cellpadding="0" id="tableID">	
			 <tbody>
				<tr>
					<td id="tdID" nowrap><message:message code="year"/>&nbsp;<span style="color:red;">*</span></td>
					<td id="tdID">
					 <input class=" x-form-text x-form-field" type="text"  autocomplete="off" style="width: 120px;text-align:right" value="<%=allocationFunctionVb.getYear()%>"
							onkeypress="return blockNonNumbers(this, event, false, false);" 
							name="deleteYear" id="txtDeleteYear" maxlength=4>
					</td>
				</tr>
				<tr>
					<td id="tdID" nowrap><message:message code="dataSource"/></td>
					<td id="tdID">
					<select class='chosen-select' name="dataSource" id="lstDataSource" style="width:128px;">
						<option value="-1"><message:message code="select" /> </option>
						<% for (Ctr = 0; Ctr < dataSource.size(); Ctr++){
							vObjAlphaTab = (AlphaSubTabVb) dataSource.get(Ctr);
							if (allocationFunctionVb.getDataSource().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
								<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
							<%}else{%>
								<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
							<%}}%>
					</select>
					</td>
				</tr>
				<tr>
					<td id="tdID" nowrap><message:message code="allocationSequence"/></td>
					<td id="tdID" style="font-weight:normal">
  					  <input type="radio" name="strDeleteRange" id="txtDeleteStrRange" onClick="fnDeleteEnableMoveRow()" checked="checked"> 
					  <label for="txtDeleteStrRange"><span></span><message:message code="range"/></label>
					</td>
					</tr>
				</tbody>	
			</table>
					
			<div style="margin-left: 150px; margin-top: -10px;">
				<table class="fromto" style="display: block;padding-left: 7%" width="50%" border="0" cellspacing="0" cellpadding="0" id="tableID">	
					<tr>
						<td id="tdID" nowrap style="font-weight:normal;"><message:message code="from"/></td>
						<td id="tdID" nowrap style="width:100px;font-weight:normal;">
							<input class=" x-form-text x-form-field" type="text"  autocomplete="off" style="width: 100px;margin-left: 20px;text-align:right;" value="<%=allocationFunctionVb.getFromAllocationSeq()%>"
			                 onkeypress="return blockNonNumbers(this, event, false, false);" 
			                  name="fromDeleteAllocationSeq" id="txtDeleteFromAllocationSeq" maxlength=12>
			 			</td>
			 			<td id="tdID" nowrap style="padding-left:15px;padding-right:30px;font-weight:normal;"><message:message code="To"/></td>
						<td id="tdID" style="padding-left:10px;">
							<input class=" x-form-text x-form-field" type="text"  autocomplete="off" style="width: 100px;margin-left: -30px;text-align:right;" value="<%=allocationFunctionVb.getToAllocationSeq()%>"
			                           onkeypress="return blockNonNumbers(this, event, false, false);" 
			                          name="toDeleteAllocationSeq" id="txtDeleteToAllocationSeq" maxlength=12>
			 			</td>
			 		</tr>
				</table>
		    </div>
		    
			<div style="margin-left: 151px; margin-top: -10px;">
				<table width="50%" border="0" cellspacing="0" cellpadding="0" id="tableID">	
					<tr>
						<td  id="tdID" nowrap></td>
						<td  id="tdID" style="font-weight:normal;padding-left: 6%">
	  					  <input type="radio" name="strDltAll" id="txtDeleteStrAll" onClick="fnDeleteDisableMoveRow('txtMoveStrAll');" value="<%=allocationFunctionVb.getStrAll()%>">
						  <label for="txtDeleteStrAll"><span></span><message:message code="all" /></label>
						</td>
					</tr>
				</table>	
			</div>
			
			<div style="margin-left: 150px; margin-top: 10px;">
				<table style="display: block;" width="60%" border="0" cellspacing="0" cellpadding="0" id="tableID">	
					<tr>
						<td id="tdID" style="font-weight:normal;" nowrap></td>
						<td id="tdID" nowrap style="padding-left: 25px;color:#29ABE1;width:100px;"><message:message code="tables"/>
			 		</tr>
				</table>
		    </div>	
		    
		    <div style="margin-left: 190px;margin-bottom: 10px;">
				<table width="65%" border="0" cellspacing="0" cellpadding="0" id="tableID">	
					<tr>
						<td id="tdID" style="font-weight:normal;" nowrap>
						 <input type="checkbox" id="txtAllocationControls" name="chkAllocationControls" onclick="javascript:fnCheckAll('txtAllocationControls')">
		            	 <label for="txtAllocationControls"><span></span></label>
							<span style="padding-left: 5px;vertical-align: top;"><message:message code="allocationControls"/></span>
						</td>
						<td id="tdID" style="font-weight:normal;" nowrap>
						 <input type="checkbox" id="txtAllocationDataSets" name="chkAllocationDataSets">
		            	 <label for="txtAllocationDataSets"><span></span></label>
							<span style="padding-left: 5px;vertical-align: top;"><message:message code="allocationDataSets"/></span>
						</td>
						<td id="tdID" style="font-weight:normal;" nowrap>
						 <input type="checkbox" id="txtAllocationProducts" name="chkAllocationProduct">
		            	 <label for="txtAllocationProducts"><span></span></label>
							<span style="padding-left: 5px;vertical-align: top;"><message:message code="allocationProducts"/></span>
						</td>
					</tr>
					<tr>
						<td id="tdID" style="font-weight:normal;" nowrap>
						 <input type="checkbox" id="txtAllocationVariableKeys" name="chkAllocationVariableKeys" onclick="javascript:selectChAllocationVariableKeys('txtAllocationVariableKeys')">
		            	 <label for="txtAllocationVariableKeys"><span></span></label>
							<span style="padding-left: 5px;vertical-align: top;"><message:message code="allocationVariableKeys"/></span>
						</td>
						<td id="tdID" style="font-weight:normal;" nowrap>
						 <input type="checkbox" id="txtAllocationVarKeyOUCs" name="chkAllocationVarKeysOUCs">
		            	 <label for="txtAllocationVarKeyOUCs"><span></span></label>
							<span style="padding-left: 5px;vertical-align: top;"><message:message code="allocationVarKeyOUCs"/></span>
						</td>
						<td id="tdID" style="font-weight:normal;" nowrap>
						 <input type="checkbox" id="txtAllocationVarKeyProd" name="chkAllocationVarKeysProd">
		            	 <label for="txtAllocationVarKeyProd"><span></span></label>
							<span style="padding-left: 5px;vertical-align: top;"><message:message code="allocationVarKeyProd"/></span>
						</td>
					</tr>
					<tr>
						<td id="tdID" style="font-weight:normal;" nowrap>
						 <input type="checkbox" id="txtAllocationKeys" name="chkAllocationKeys">
		            	 <label for="txtAllocationKeys"><span></span></label>
							<span style="padding-left: 5px;vertical-align: top;"><message:message code="allocationKeys"/></span>
						</td>
						<td id="tdID" style="font-weight:normal;" nowrap>
						 <input type="checkbox" id="txtAllocationUnitCosts" name="chkAllocationUnitCost">
		            	 <label for="txtAllocationUnitCosts"><span></span></label>
							<span style="padding-left: 5px;vertical-align: top;"><message:message code="allocationUnitCosts"/></span>
						</td>
						<td id="tdID" style="font-weight:normal;" nowrap>
						 <input type="checkbox" id="txtAllocationLines" name="chkAllocationLink">
		            	 <label for="txtAllocationLines"><span></span></label>
							<span style="padding-left: 5px;vertical-align: top;"><message:message code="allocationLines"/></span>
						</td>
					</tr>
					<tr>
						<td id="tdID" style="font-weight:normal;" nowrap>
						 <input type="checkbox" id="txtAllocationFixedAmounts" name="chkAllocationFixedAmmounts">
		            	 <label for="txtAllocationFixedAmounts"><span></span></label>
							<span style="padding-left: 5px;vertical-align: top;"><message:message code="allocationFixedAmounts"/></span>
						</td>
						<td id="tdID" style="font-weight:normal;" nowrap>
						 <input type="checkbox" id="txtAllocationOUCs" name="chkAllocationOUC">
		            	 <label for="txtAllocationOUCs"><span></span></label>
							<span style="padding-left: 5px;vertical-align: top;"><message:message code="allocationOUCs"/></span>
						</td>
						<td id="tdID" style="font-weight:normal;" nowrap>
						 <input type="checkbox" id="txtAllocationSBUs" name="chkAllocationSbus">
		            	 <label for="txtAllocationSBUs"><span></span></label>
							<span style="padding-left: 5px;vertical-align: top;"><message:message code="allocationSBUs"/></span>
						</td>
					</tr>
					<tr>
						<td id="tdID" style="font-weight:normal;" nowrap>
						 <input type="checkbox" id="txtAllocationVarKeySBUs" name="chkAllocationVarKeySbus">
		            	 <label for="txtAllocationVarKeySBUs"><span></span></label>
							<span style="padding-left: 5px;vertical-align: top;"><message:message code="allocationVarKeySBUs"/></span>
						</td>
					</tr>
				</table>
				 <% 
			if(request.getAttribute("QueryResults") != null && "DeleteResult".equalsIgnoreCase(tabActionType)){
 				if(allocationFunctionVb.getStrTableList()!=null){
 			%>
	 		<table style="width:40% !important" border="0" cellspacing="0" cellpadding="0" id="tableID" align="center" class="disptable">
	           <thead>
	               <tr>
			        <th class="ui-state-default" nowrap><message:message code="siNo"/></th>
			        <th class="ui-state-default" nowrap><message:message code="tableName"/></th>
			        <th class="ui-state-default" nowrap><message:message code="status"/></th>
	              </tr>
	           </thead>
	        <% 			
				String [] s2 = allocationFunctionVb.getStrTableList().split("!"); 
				String v = "";
				    for( int i = 0; i < s2.length; i++){
        				v=s2 [i];
           				String[] k=v.split(";");
   					    for( int j = 0; j < 1; j++){
		    %>		
		 		<tr <%if(i%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>>
					<td id="tdID" style="font-weight:normal;color:#000;text-align:center;" nowrap><%=i+1%></td>
					<td id="tdID" style="font-weight:normal;color:#000;" nowrap><%=k[0]%></td>
					<td id="tdID" style="font-weight:normal;color:#000;" nowrap><%=k[2]%> rows affected</td>
				</tr>
		    <% } %>
		    <% } %>
		      </table> 
		    <% } %> 
		    <% } %> 
		  
		    </div>	
		
		</div>
		
	<div id="copyFunction" class="x-hide-display">
		<table width="31%" border="0" cellspacing="0" cellpadding="0" id="tableID">	
			 <tbody>
				<tr>
					<td id="tdID" nowrap><message:message code="year"/>&nbsp;<span style="color:red;">*</span></td>
					<td id="tdID" style="font-weight:normal;">
					 <input class=" x-form-text x-form-field" type="text"  autocomplete="off" style="width: 120px;text-align:right;" value="<%=allocationFunctionVb.getYear()%>"
						 onkeypress="return blockNonNumbers(this, event, false, false);" 
						 name="copyyear" id="txtCopyYear" maxlength=4>
					</td>
				</tr>
				<tr>
					<td id="tdID" nowrap><message:message code="dataSource"/></td>
					<td id="tdID">
					<select name="copydataSource" id="lstCopyDataSource" style="width:128px;">
						<option value="-1"><message:message code="select" /> </option>
						<% for (Ctr = 0; Ctr < dataSource.size(); Ctr++){
							vObjAlphaTab = (AlphaSubTabVb) dataSource.get(Ctr);
							if (allocationFunctionVb.getDataSource().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
								<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
							<%}else{%>
								<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
							<%}}%>
					</select>
					</td>
				</tr>
				<tr>
					<td id="tdID" nowrap><message:message code="allocationSequence"/></td>
					<td id="tdID" style="font-weight:normal;">
  					  <input type="radio" name="strCopyRange" id="txtCopyStrRange" onClick="fnCopyEnableMoveRow()" checked="checked"> 
					  <label for="txtCopyStrRange"><span></span><message:message code="range"/></label>
					</td>
					</tr>
				</tbody>	
			</table>
					
			<div style="margin-left: 150px; margin-top: -10px;">
				<table class="fromto" style="display: block;padding-left: 6.5%" width="50%" border="0" cellspacing="0" cellpadding="0" id="tableID">	
					<tr>
						<td id="tdID" style="font-weight:normal;" nowrap><message:message code="from"/></td>
						<td id="tdID" nowrap style="font-weight:normal;width:100px;text-align:right;">
							<input class=" x-form-text x-form-field" type="text"  autocomplete="off" 
							 onkeypress="return blockNonNumbers(this, event, false, false);" 
							 style="width: 100px;margin-left: 20px;text-align:right;" value="<%=allocationFunctionVb.getFromAllocationSeq()%>" name="fromCopyAllocationSeq" id="txtCopyFromAllocationSeq" maxlength=12>
			 			</td>
			 			<td id="tdID" nowrap style="padding-left:15px;font-weight:normal;padding-right:30px;text-align:right;"><message:message code="To"/></td>
						<td id="tdID" style="padding-left:10px;">
							<input class=" x-form-text x-form-field" type="text"  autocomplete="off" style="width: 100px;margin-left: -30px;text-align:right;" value="<%=allocationFunctionVb.getToAllocationSeq()%>" 
							 onkeypress="return blockNonNumbers(this, event, false, false);" 
							name="toCopyAllocationSeq" id="txtCopyToAllocationSeq" maxlength=12>
			 			</td>
			 		</tr>
				</table>
		    </div>
		    
			<div style="margin-left: 151px; margin-top: -10px;">
				<table width="50%" border="0" cellspacing="0" cellpadding="0" id="tableID">	
					<tr>
						<td  id="tdID" nowrap></td>
						<td  id="tdID" style="font-weight:normal;padding-left: 6%">
	  					  <input type="radio" name="strCopyAll" id="txtCopyStrAll" onClick="fnCopyDisableMoveRow();"> 
						  <label for="txtCopyStrAll"><span></span><message:message code="all" /></label>
						</td>
					</tr>
				</table>	
			</div>
			
			 <table width="35%" border="0" cellspacing="0" cellpadding="0" id="tableID" style="margin-top:50px !important;margin-bottom:10px !important">	
			 <tbody>
				 <tr>
					<td id="tdID" nowrap><message:message code="copyBy"/></td>
					<td id="tdID" style="font-weight:normal;">
  					  <input type="radio" name="copyByNewYear" id="txtCopyByNewYear" checked="checked"> 
					  <label for="txtCopyByNewYear"><span></span><message:message code="year"/></label>
  					  <input type="radio" name="copyByNewYear" id="txtCopyByNewDataSource" > 
					  <label for="txtCopyByNewDataSource"><span></span><message:message code="dataSource"/></label>
					</td>
				</tr>
				<tr>
					<td id="tdID" nowrap><message:message code="newYear"/></td>
					<td id="tdID">
					 <input class=" x-form-text x-form-field" type="text"  autocomplete="off" style="width: 120px;text-align:right;" value="<%=allocationFunctionVb.getCopyNewYear()%>"
						onkeypress="return blockNonNumbers(this, event, false, false);" 
						 name="copyNewYear" id="txtCopyNewYear" maxlength=4>
					</td>
				</tr>
				<tr>
					<td id="tdID" nowrap><message:message code="newDataSource"/></td>
					<td id="tdID">
					<select name="copyNewDataSource" id="txtCopyNewDataSource" style="width:128px;">
						<option value="-1"><message:message code="select" /> </option>
						<% for (Ctr = 0; Ctr < dataSource.size(); Ctr++){
							vObjAlphaTab = (AlphaSubTabVb) dataSource.get(Ctr);
							if (allocationFunctionVb.getCopyNewDataSource().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
								<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
							<%}else{%>
								<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
							<%}}%>
					</select>
					</td>
				</tr>
				</tbody>	
			</table>
			 <% 
			if(request.getAttribute("QueryResults") != null && "CopyResult".equalsIgnoreCase(tabActionType)){
 				if(allocationFunctionVb.getStrTableList()!=null){
 			%>
 			<div>
	 		<table style="width:40% !important" border="0" cellspacing="0" cellpadding="0" id="tableID" align="center" class="disptable">
	           <thead>
	               <tr>
			        <th class="ui-state-default" nowrap><message:message code="siNo"/></th>
			        <th class="ui-state-default" nowrap><message:message code="tableName"/></th>
			        <th class="ui-state-default" nowrap><message:message code="status"/></th>
	              </tr>
	           </thead>
	        <% 			
				String [] s2 = allocationFunctionVb.getStrTableList().split("!"); 
				String v = "";
				    for( int i = 0; i < s2.length; i++){
        				v=s2 [i];
           				String[] k=v.split(";");
   					    for( int j = 0; j < 1; j++){
		    %>		
		 		<tr <%if(i%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>>
					<td id="tdID" style="font-weight:normal;color:#000;text-align:center;" nowrap><%=i+1%></td>
					<td id="tdID" style="font-weight:normal;color:#000;" nowrap><%=k[0]%></td>
					<td id="tdID" style="font-weight:normal;color:#000;" nowrap><%=k[2]%> rows affected</td>
				</tr>
		    <% } %>
		    <% } %>
		      </table> 
		    <% } %> 
		    <% } %> 
		  
		</div>	
        
</div>

	<% if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length() > 0){
		if("F".equalsIgnoreCase(strSeverity)){%>
			<script>
				<%if("CopyResult".equalsIgnoreCase(tabActionType)){%>
					actionType = "Copy";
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
			</script>
	<%}}%>
	
	<script type="text/javascript">
		var rangeSelected = "<%=allocationFunctionVb.getStrAll()%>";
		var tabActionType = "<%=tabActionType%>";
		if(actionType == "QueryResults" && tabActionType == "MoveResult"){
			if(rangeSelected == 'A'){
				fnDisableMoveRow();		
			}
		}else if(actionType == "QueryResults" && tabActionType == "DeleteResult"){
			if(rangeSelected == 'A'){
				fnDeleteDisableMoveRow();		
			}
		}else if(actionType == "QueryResults" && tabActionType == "CopyResult"){
			if(rangeSelected == 'A'){
				fnCopyDisableMoveRow();		
			}
		}
		document.getElementById('idPreviousActionType').value = actionType;
		hideProgressBar();
	</script>
</form>
</div>
<style>
ul.x-tab-strip-top{
background-image:none !important;
background-color:#FFFFFF !important;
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
.bgWhite{
	background:#fff;
	height:100%;
	overflow:auto;
	
}
ul.x-tab-strip-top{
background-image:none !important;
background-color:#FFFFFF !important;
border-bottom:0px solid #8db2e3;
}


.x-tab-panel-header{
border:none !important;
}
</style>
<!-- <script type="text/javascript">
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
</script> -->