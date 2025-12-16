<%@page import="com.vision.util.CommonUtils"%>
<%@page import="com.vision.util.Constants"%>
<%@page import="com.vision.vb.AllocationControlsVb"%>
<%@page import="com.vision.vb.AllocationVariableKeysVb"%>
<%@page import="com.vision.vb.AllocationVarKeyProductVb"%>
<%@page import="com.vision.vb.AllocationVarKeySbusVb"%>
<%@page import="com.vision.vb.AllocationVarKeyOucsVb"%>
<%@page import="com.vision.vb.AllocationDataSetsVb"%>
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
  	int intVarOucRecCount = 0;
  	int intVarSbuRecCount = 0;
  	int intVarProductRecCount = 0;
  	int intVarLinesRecCount = 0;
  	int Ctr =0;
  	String strVerifierName    = "";
	ExceptionCode exceptionCode = null;
	HttpSession httpses = request.getSession();
	int queryPopupLength = -1;
	AllocationControlsVb allocationControlsVb= new AllocationControlsVb();
	AllocationVarKeyOucsVb allocationVarKeyOucsVb = new AllocationVarKeyOucsVb();
	AllocationVarKeySbusVb allocationVarKeySbusVb = new AllocationVarKeySbusVb();
	AllocationVarKeyProductVb allocationVarKeyProductVb = new AllocationVarKeyProductVb();
	AllocationVariableKeysVb allocationVariableKeysVb = new AllocationVariableKeysVb();
	
	ArrayList<NumSubTabVb> statusAC = null;
	ArrayList<NumSubTabVb> recordIAC = null;
	ArrayList<NumSubTabVb> varKeysBalTypeAC = null;
	ArrayList<AlphaSubTabVb> oucAttributeLevelAC = null;
	ArrayList<AlphaSubTabVb> productAttributeLevelAC = null;
	ArrayList<AlphaSubTabVb> mrlAttributeLevelAC = null;
	ArrayList<AlphaSubTabVb> visionSbuAC = null;
	ArrayList<AlphaSubTabVb> operandAC = null;
	
	ArrayList<AllocationVarKeyOucsVb> allocationVarOucs = null;
	ArrayList<AllocationVarKeySbusVb> allocationVarSbus = null;
	ArrayList<AllocationVarKeyProductVb> allocationVarProducts = null;
	ArrayList<AllocationVariableKeysVb> allocationVarMrl = null;
	if("Clear".equalsIgnoreCase(actionType)){
		allocationVarKeyOucsVb = new AllocationVarKeyOucsVb();
		allocationVarKeyProductVb = new AllocationVarKeyProductVb();
		allocationVariableKeysVb = new AllocationVariableKeysVb();
		allocationVarKeySbusVb = new AllocationVarKeySbusVb();
		allocationVarOucs = new ArrayList();
		allocationVarSbus = new ArrayList();
		allocationVarProducts = new ArrayList();
		allocationVarMrl = new ArrayList();
		
		allocationVarOucs.add(allocationVarKeyOucsVb);
		allocationVarSbus.add(allocationVarKeySbusVb);
		allocationVarProducts.add(allocationVarKeyProductVb);
		allocationVarMrl.add(allocationVariableKeysVb);
	}	
	if(httpses.getAttribute("pageLoadValues") != null){
		List list = (ArrayList)httpses.getAttribute("pageLoadValues");
		if (list != null && list.size()>0){
			statusAC = (ArrayList) list.get(0);
			recordIAC = (ArrayList) list.get(1);
			productAttributeLevelAC = (ArrayList) list.get(7);
			oucAttributeLevelAC = (ArrayList) list.get(8);
			mrlAttributeLevelAC = (ArrayList) list.get(9);
			visionSbuAC = (ArrayList) list.get(11);
			varKeysBalTypeAC = (ArrayList) list.get(12);
		}		
	}
	if(request.getAttribute("QueryResults") != null){
		List queryList = (ArrayList)request.getAttribute("QueryResults");
		actionType = (String)queryList.get(0);
		exceptionCode = (ExceptionCode)queryList.get(1);
		allocationControlsVb = (AllocationControlsVb)exceptionCode.getOtherInfo();
		if(exceptionCode.getErrorCode() == 1){
			ArrayList list = (ArrayList)exceptionCode.getResponse();
			allocationVarOucs = (ArrayList)list.get(0);
			allocationVarMrl = (ArrayList)list.get(1);
			allocationVarProducts = (ArrayList)list.get(2);
			allocationVarSbus = (ArrayList)list.get(3);
			
			intVarOucRecCount = allocationVarOucs.size();
			intVarProductRecCount = allocationVarProducts.size();
			intVarSbuRecCount = allocationVarSbus.size();
			intVarLinesRecCount = allocationVarMrl.size();
			
			allocationVarKeyOucsVb = allocationControlsVb.getAllocationVarKeyOucList().get(0);
			allocationVarKeySbusVb = allocationControlsVb.getAllocationVarKeySbuList().get(0);
			allocationVariableKeysVb = allocationControlsVb.getAllocationVarKeyLineList().get(0);
			allocationVarKeyProductVb = allocationControlsVb.getAllocationVarKeyProdList().get(0);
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
		
		allocationVarOucs = (ArrayList)list.get(0);
		allocationVarMrl = (ArrayList)list.get(1);
		allocationVarProducts = (ArrayList)list.get(2);
		allocationVarSbus = (ArrayList)list.get(3);
		
		intVarOucRecCount = allocationVarOucs.size();
		intVarProductRecCount = allocationVarProducts.size();
		intVarSbuRecCount = allocationVarSbus.size();
		intVarLinesRecCount = allocationVarMrl.size();
		
		allocationVarKeyOucsVb = allocationControlsVb.getAllocationVarKeyOucList().get(0);
		allocationVarKeySbusVb = allocationControlsVb.getAllocationVarKeySbuList().get(0);
		allocationVariableKeysVb = allocationControlsVb.getAllocationVarKeyLineList().get(0);
		allocationVarKeyProductVb = allocationControlsVb.getAllocationVarKeyProdList().get(0);		
	}
	int pageSize = 50;
	int intDisplaySize = 50;
	ResourceBundle rsb = CommonUtils.getResourceManger();
	long oucTotalRows = allocationVarKeyOucsVb.getTotalRows();
	int oucIndex = (allocationVarKeyOucsVb.getCurrentPage()==0 ? 1: allocationVarKeyOucsVb.getCurrentPage());
	String varOucPgnDisplayMsg = (((oucIndex-1) * pageSize) +1)+"    "+ CommonUtils.getErrorMsg("to ",rsb) +"    "+ ((oucIndex * pageSize) > allocationVarKeyOucsVb.getTotalRows() ? allocationVarKeyOucsVb.getTotalRows() : (oucIndex * pageSize)) +"    "+ CommonUtils.getErrorMsg("of ",rsb) +"    "+ allocationVarKeyOucsVb.getTotalRows();	
	
	long productTotalRows = allocationVarKeyProductVb.getTotalRows();
	int productIndex = (allocationVarKeyProductVb.getCurrentPage()==0 ? 1: allocationVarKeyProductVb.getCurrentPage());
	String varProductPgnDisplayMsg = (((productIndex-1) * pageSize) +1)+"    "+ CommonUtils.getErrorMsg("to ",rsb) +"    "+ ((productIndex * pageSize) > allocationVarKeyProductVb.getTotalRows() ? allocationVarKeyProductVb.getTotalRows() : (productIndex * pageSize)) +"    "+ CommonUtils.getErrorMsg("of ",rsb) +"    "+ allocationVarKeyProductVb.getTotalRows();
	
	long sbuTotalRows = allocationVarKeySbusVb.getTotalRows();
	int sbuIndex = (allocationVarKeySbusVb.getCurrentPage()==0 ? 1: allocationVarKeySbusVb.getCurrentPage());
	String varSbuPgnDisplayMsg = (((sbuIndex-1) * pageSize) +1)+"    "+ CommonUtils.getErrorMsg("to ",rsb) +"    "+ ((sbuIndex * pageSize) > allocationVarKeySbusVb.getTotalRows() ? allocationVarKeySbusVb.getTotalRows() : (sbuIndex * pageSize)) +"    "+ CommonUtils.getErrorMsg("of ",rsb) +"    "+ allocationVarKeySbusVb.getTotalRows();
	
	long lineTotalRows = allocationVariableKeysVb.getTotalRows();
	int lineIndex = (allocationVariableKeysVb.getCurrentPage()==0 ? 1: allocationVariableKeysVb.getCurrentPage());
	String varLinePgnDisplayMsg = (((lineIndex-1) * pageSize) +1)+"    "+ CommonUtils.getErrorMsg("to ",rsb) +"    "+ ((lineIndex * pageSize) > allocationVariableKeysVb.getTotalRows() ? allocationVariableKeysVb.getTotalRows() : (lineIndex * pageSize)) +"    "+ CommonUtils.getErrorMsg("of ",rsb) +"    "+ allocationVariableKeysVb.getTotalRows();	
	
	%>
<script type="text/javascript" src="js/jquery.dataTables.js"></script>
<script>
$( "#lightcontentSelection" ).draggable({ handle: ".wowwindow-controlbar" });
var minYear = 1900;
var maxYear = 2100;
var ajx_req1;
var intInitIndexVarOuc = <%if(allocationVarOucs.size()<=0){%>0<%}else{%><%=allocationVarOucs.size() > intDisplaySize ? intDisplaySize : allocationVarOucs.size() %><%}%>;
var intInitIndexVarSbu = <%if(allocationVarSbus.size()<=0){%>0<%}else{%><%=allocationVarSbus.size() > intDisplaySize ? intDisplaySize : allocationVarSbus.size() %><%}%>;
var intInitIndexVarProduct = <%if(allocationVarProducts.size()<=0){%>0<%}else{%><%=allocationVarProducts.size() > intDisplaySize ? intDisplaySize : allocationVarProducts.size() %><%}%>;
var intInitIndexVarLine = <%if(allocationVarMrl.size()<=0){%>0<%}else{%><%=allocationVarMrl.size() > intDisplaySize ? intDisplaySize : allocationVarMrl.size() %><%}%>;
function disableKeyFieldsVarKeys(booleanValue){
	for( i=0;i < intInitIndexVarOuc; i++){
		document.getElementById("txtVarOucSequence"+i).disabled = booleanValue;
		document.getElementById("lstVarOucRecordIndicator"+i).disabled = booleanValue;
	}
	for( i=0;i < intInitIndexVarSbu; i++){
		document.getElementById("txtVarSbuSequence"+i).disabled = booleanValue;
		document.getElementById("lstVarSbuRecordIndicator"+i).disabled = booleanValue;
	}
	for( i=0;i < intInitIndexVarProduct; i++){
		document.getElementById("txtVarProductSequence"+i).disabled = booleanValue;
		document.getElementById("lstVarProductRecordIndicator"+i).disabled = booleanValue;
	}
	for( i=0;i < intInitIndexVarLine; i++){
		document.getElementById("txtVarLineSequence"+i).disabled = booleanValue;
		document.getElementById("lstVarLineRecordIndicator"+i).disabled = booleanValue;
	}
}
function enableFormItems(booleanValue){
	var limit = document.frmAllocationVariableKeys.elements.length;
	for (i=0;i<limit;i++) {
		document.frmAllocationVariableKeys.elements[i].disabled = booleanValue;
	}
	var intCount = document.getElementById("htxtAllocationVarOucs").value;
	for (intidx=0 ; intidx < intCount; intidx++){
/* 		changeAddImageVarOuc(intidx);
 */	}

}
var varKeyTabs;
$(document).ready(function() {
	varKeyTabs = new Ext.TabPanel({
	        renderTo: 'varKeytabs',
	        width:'100%',
	        activeTab: 0,
	        margin:'10 0 0 10',
	        frame:true,
	        defaults:{autoHeight: true},
	        items:[
	            {contentEl:'varOucsFunction', title: '<message:message code="keyOucs" javaScriptEscape="true" />',id:'varTab1'},
	            {contentEl:'varSbusFunction', title: '<message:message code="KeySbus" javaScriptEscape="true" />',id:'varTab2'},
	            {contentEl:'varProdutsFunction', title: '<message:message code="keyProducts" javaScriptEscape="true" />',id:'varTab3'},
	            {contentEl:'varMrlFunction', title: '<message:message code="keyLines" javaScriptEscape="true" />',id:'varTab4'}
	        ]
	    });
		 document.getElementById('varKeytabs').style.display='block';

		 varKeyTabs.getItem('varTab1').on('activate', function(){
			 	if(document.getElementById('gridTableVarOuc_wrapper')){
				 	if(document.getElementById('gridTableVarSbu_wrapper').length=="0"){
						activeGrid(1);
				 	}
			 	}else{
					activeGrid(1);
				}
				 buildScheduleDetailsDataT.fnAdjustColumnSizing(false);
				 var t = setTimeout(function () { buildScheduleDetailsDataT.fnAdjustColumnSizing(false);}, 100);
			});
		 varKeyTabs.getItem('varTab2').on('activate', function(){
			 	if(document.getElementById('gridTableVarSbu_wrapper')){
				 	if(document.getElementById('gridTableVarSbu_wrapper').length=="0"){
						activeGrid(2);
				 	}
			 	}else{
					activeGrid(2);
				}
				 buildScheduleDetailsDataT.fnAdjustColumnSizing(false);
				 var t = setTimeout(function () { buildScheduleDetailsDataT.fnAdjustColumnSizing(false);}, 100);
			});
		 varKeyTabs.getItem('varTab3').on('activate', function(){
			 	if(document.getElementById('gridTableVarProduct_wrapper')){
				 	if(document.getElementById('gridTableVarProduct_wrapper').length=="0"){
						activeGrid(3);
				 	}
		     	}else{
					activeGrid(3);
				}
			 	 buildScheduleDetailsDataT.fnAdjustColumnSizing(false);
				 var t = setTimeout(function () { buildScheduleDetailsDataT.fnAdjustColumnSizing(false);}, 100);
			});
		 varKeyTabs.getItem('varTab4').on('activate', function(){
			 	if(document.getElementById('gridTableVarLine_wrapper')){
				 	if(document.getElementById('gridTableVarLine_wrapper').length=="0"){
						activeGrid(4);
				 	}	
			 	}else{
					activeGrid(4);
				}
				 buildScheduleDetailsDataT.fnAdjustColumnSizing(false);
				 var t = setTimeout(function () { buildScheduleDetailsDataT.fnAdjustColumnSizing(false);}, 100);

			});
	$(window).resize( function () {
		buildScheduleDetailsDataT.fnAdjustColumnSizing(false);
		var t = setTimeout(function () { buildScheduleDetailsDataT.fnAdjustColumnSizing(false);}, 100);
	});
});


function activeGrid(gridID){

	var cen=$('#center').parent().height();

	if(gridID=="1"){
		gridID="gridTableVarOuc";
		var tabGH=$('#varOucsFunction > #tableID').height();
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
	              { width: "7%" },
	              { width: "15%" },
	              { width: "15%" },
	              { width: "15%" },
	              { width: "10%" },
	              { width: "15%" },
	              { width: "6%" },
	              { width: "6%" },
	              { width: "8%" }
	              ]
		});
	}else if(gridID=="2"){
		gridID="gridTableVarSbu";
		var tabGH=$('#varSbusFunction > #tableID').height();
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
	              { width: "7%" },
	              { width: "12%" },
	              { width: "23%" },
	              { width: "12%" },
	              { width: "15%" },
	              { width: "8%" },
	              { width: "8%" },
	              { width: "15%" }
	              ]
		});
	}else if(gridID=="3"){
		gridID="gridTableVarProduct";
		var tabGH=$('#varProdutsFunction > #tableID').height();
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
	              { width: "9%" },
	              { width: "15%" },
	              { width: "14%" },
	              { width: "14%" },
	              { width: "10%" },
	              { width: "15%" },
	              { width: "6%" },
	              { width: "6%" },
	              { width: "8%" }
	              ]
		});
	}else{
		gridID="gridTableVarLine";
		var tabGH=$('#varMrlFunction > #tableID').height();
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
	              { width: "15%" },
	              { width: "12%" },
	              { width: "10%" },
	              { width: "12%" },
	              { width: "8%" },
	              { width: "12%" },
	              { width: "6%" },
	              { width: "6%" },
	              { width: "8%" }
	              ]
		});

	}
	 buildScheduleDetailsDataT.fnAdjustColumnSizing(false);
	 var t = setTimeout(function () { buildScheduleDetailsDataT.fnAdjustColumnSizing(false);}, 100);
}

function fnVarSubmitForm(act){
	disableKeyFieldsVarKeys(false);
	enableFormItems(false);
	var mydata = $("#frmAllocationVariableKeys").serialize();
	fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({
		type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		url: act,
		data: mydata,
		beforeSend: function (){
             showProgressBar();
       	 }, complete: function (){
          	hideProgressBar();
        	document.getElementById('lightcontentSelection').style.display='block';
			document.getElementById('fadecontentSelection').style.display='block';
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
      	  },
		success: function(response, textStatus, xhr) {
			$('#lightcontentSelection').html(response);
         },
         error: function(xhr, textStatus, errorThrown) {
 	 		$('#lightcontentSelection').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound" javaScriptEscape="true" /></p>');
         }
     });
}
function fnSave(){
	if(fnVarkeyValidate('Modify')){
		fnVarSubmitForm("modifyAllocationVariableKeys.html");
	}
}
function fnVarDelete(){
	if(fnVarkeyValidate('Delete')){
		fnVarSubmitForm("deleteAllocationVariableKeys.html");
	}
}
function fnVarkeyValidate(operation){
    if(!fnValidateVarOucs(operation)){
		return false;
	}
	if(!fnValidateVarSbus(operation)){
		return false;
	}
	if(!fnValidateVarProds(operation)){
		return false;
	}
	if(!fnValidateVarLines(operation)){
		return false;
	}	
	return true;
}
function fnValidateVarOucs(operation){
	var array1= new Array();
	var flag = false;
	var intCount = document.frmAllocationVariableKeys.htxtAllocationVarOucs.value;
	for (intidx=0 ; intidx < intCount ; intidx++){
		if(document.getElementById("chkVarOuc"+intidx).checked){
			flag = true;
			if(!fnDoValidateVarOuc(intidx)){return false;};
			if(!fnValidateDynamicScreens(operation, pVerification,  currentMaker, 'lstAllocationVarOucStatus'+ intidx, "lstVarOucRecordIndicator"+ intidx, "htxtVarOucDatabasestatus"+ intidx, "txtVarOucMaker"+ intidx)){return false;};
		}
		array1.push(document.getElementById("txtVarOucSequence" + intidx).value);
	}
	if(!flag && operation == "Add"){
		showAlert("<message:message code='oucs' javaScriptEscape='true' />", "<message:message code='alertAtleastOneOUC' javaScriptEscape='true' />", 'error', '');
		return false;
	}
	for(var i=0;i<array1.length;i++){
		for(var j=i+1;j<array1.length;j++){
			if(array1[i]==array1[j]){
				showAlert("<message:message code='oucs' javaScriptEscape='true' />", "<message:message code='alertOUCSequenceRepeatedEnterValidOUCSequence' javaScriptEscape='true' />", 'error', '');
				return false;
			}
		}
	}
	return true;
}
function fnValidateVarSbus(operation){
	var array1= new Array();
	var flag = false;
	var intCount = document.frmAllocationVariableKeys.htxtAllocationVarSbus.value;
	for (intidx=0 ; intidx < intCount ; intidx++){
		if(document.getElementById("chkVarSbu"+intidx).checked){
			flag = true;
			if(!fnDoValidateVarSbu(intidx)){return false;};
			if(!fnValidateDynamicScreens(operation, pVerification,  currentMaker, 'lstAllocationVarSbuStatus'+ intidx, "lstVarSbuRecordIndicator"+ intidx, "htxtVarSbuDatabasestatus"+ intidx, "txtVarSbuMaker"+ intidx)){return false;};
		}
		array1.push(document.getElementById("txtVarSbuSequence" + intidx).value);
	}
	for(var i=0;i<array1.length;i++){
		for(var j=i+1;j<array1.length;j++){
			if(array1[i]==array1[j]){
				showAlert("<message:message code='sbus' javaScriptEscape='true' />", "<message:message code='alertSBUSequenceRepeatedEnterValidSBUSequence' javaScriptEscape='true' />", 'error', '');
				return false;
			}
		}
	}
	return true;
}
function fnValidateVarProds(operation){
	var array1= new Array();
	var flag = false;
	var intCount = document.frmAllocationVariableKeys.htxtAllocationVarProducts.value;
	for (intidx=0 ; intidx < intCount ; intidx++){
		if(document.getElementById("chkVarProduct"+intidx).checked){
			flag = true;
			if(!fnDoValidateVarProduct(intidx)){return false;};
			if(!fnValidateDynamicScreens(operation, pVerification,  currentMaker, 'lstVarAllocationProductStatus'+ intidx, "lstVarProductRecordIndicator"+ intidx, "htxtVarProductDatabasestatus"+ intidx, "txtVarProductMaker"+ intidx)){return false;};
		}
		array1.push(document.getElementById("txtVarProductSequence" + intidx).value);
	}
	for(var i=0;i<array1.length;i++){
		for(var j=i+1;j<array1.length;j++){
			if(array1[i]==array1[j]){
				showAlert("<message:message code='products' javaScriptEscape='true' />", "<message:message code='alertProductSequenceRepeatedEnterValidProductSequence' javaScriptEscape='true' />", 'error', '');
				return false;
			}
		}
	}
	return true;
}
function fnValidateVarLines(operation){
	var array1= new Array();
	var flag = false;
	var intCount = document.frmAllocationVariableKeys.htxtAllocationVarLines.value;
	for (intidx=0 ; intidx < intCount ; intidx++){
		if(document.getElementById("chkVarLine"+intidx).checked){
			flag = true;
			if(!fnDoValidateVarLine(intidx)){return false;};
			if(!fnValidateDynamicScreens(operation, pVerification,  currentMaker, 'lstAllocationVarLineStatus'+ intidx, "lstVarLineRecordIndicator"+ intidx, "htxtVarLineDatabasestatus"+ intidx, "txtVarLineMaker"+ intidx)){return false;};
		}
		array1.push(document.getElementById("txtVarLineSequence" + intidx).value);
	}
	for(var i=0;i<array1.length;i++){
		for(var j=i+1;j<array1.length;j++){
			if(array1[i]==array1[j]){
				showAlert("<message:message code='mrlLines' javaScriptEscape='true' />", "<message:message code='alertMRLSequenceRepeatedPleaseValidMRLSequence' javaScriptEscape='true' />", 'error', '');
				return false;
			}
		}
	}
	return true;
}
function fnViewApprovedVarOuc(idx){
	var varYear = document.getElementById('txtVarYear').value;
	var varAllocationSeq = document.getElementById('txtVarAllocationSequence').value;
	var varOucSeq = document.getElementById('txtVarOucSequence'+idx).value;
	var queryString='';
	queryString=queryString+'year='+varYear;
	queryString=queryString+'&allocationSequence='+varAllocationSeq;
	queryString=queryString+'&vkOucSequence='+varOucSeq;
    if(ajx_req1){
	  	ajx_req1.abort();
   	}
    $('#lightcontentreview').css('z-index','1010');
	$('#lightcontentreview').css('left','30%');
	$('#lightcontentreview').css('top','10%');
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'reviewOucAllocationVariableKeys.html?'+queryString,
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
function fnViewApprovedVarSbu(idx){
	var varYear = document.getElementById('txtVarYear').value;
	var varAllocationSeq = document.getElementById('txtVarAllocationSequence').value;
	var varSbuSeq = document.getElementById('txtVarSbuSequence'+idx).value;
	var queryString='';
	queryString=queryString+'year='+varYear;
	queryString=queryString+'&allocationSequence='+varAllocationSeq;
	queryString=queryString+'&vkSbuSequence='+varSbuSeq;
    if(ajx_req1){
	  	ajx_req1.abort();
   	}
    $('#lightcontentreview').css('z-index','1010');
	$('#lightcontentreview').css('left','30%');
	$('#lightcontentreview').css('top','10%');   	
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'reviewSbuAllocationVariableKeys.html?'+queryString,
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
function fnViewApprovedVarProduct(idx){
	var varYear = document.getElementById('txtVarYear').value;
	var varAllocationSeq = document.getElementById('txtVarAllocationSequence').value;
	var varProdSeq = document.getElementById('txtVarProductSequence'+idx).value;
	var queryString='';
	queryString=queryString+'year='+varYear;
	queryString=queryString+'&allocationSequence='+varAllocationSeq;
	queryString=queryString+'&vkProductSequence='+varProdSeq;
    if(ajx_req1){
	  	ajx_req1.abort();
   	}
    $('#lightcontentreview').css('z-index','1010');
	$('#lightcontentreview').css('left','30%');
	$('#lightcontentreview').css('top','10%');
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'reviewProductAllocationVariableKeys.html?'+queryString,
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
function fnViewApprovedVarLine(idx){
	var varYear = document.getElementById('txtVarYear').value;
	var varAllocationSeq = document.getElementById('txtVarAllocationSequence').value;
	var varLineSeq = document.getElementById('txtVarLineSequence'+idx).value;
	var queryString='';
	queryString=queryString+'year='+varYear;
	queryString=queryString+'&allocationSequence='+varAllocationSeq;
	queryString=queryString+'&vkSequence='+varLineSeq;
    if(ajx_req1){
	  	ajx_req1.abort();
   	}
    $('#lightcontentreview').css('z-index','1010');
	$('#lightcontentreview').css('left','30%');
	$('#lightcontentreview').css('top','10%');
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'reviewLineAllocationVariableKeys.html?'+queryString,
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
	<%if(ValidationUtil.isValid(allocationControlsVb.getScreenName()) && "C".equalsIgnoreCase(allocationControlsVb.getScreenName())){%>
		<div class="wowwindow-title"><th class="ui-state-default" nowrap><message:message code="costAllocation"/></th></div>
	<%}else if(ValidationUtil.isValid(allocationControlsVb.getScreenName()) && "W".equalsIgnoreCase(allocationControlsVb.getScreenName())){%>
		<div class="wowwindow-title"><th class="ui-state-default" nowrap><message:message code="allocationCustomerKeys"/></th></div>
	<%}else if(ValidationUtil.isValid(allocationControlsVb.getScreenName()) && "B".equalsIgnoreCase(allocationControlsVb.getScreenName())){%>
		<div class="wowwindow-title"><th class="ui-state-default" nowrap><message:message code="allocationActivityKeys"/></th></div>
	<%}else{%>
		<div class="wowwindow-title"><th class="ui-state-default" nowrap><message:message code="allocationVariableKeys"/></th></div>
	<%}%>
 </div>
<div class="slidingDivSelection" style="display: block;width: 100%;height: 100%;position: 5px;overflow: auto;border:0px !important;">
<div id="innerDiv">
 <form  action="post" name="frmAllocationVariableKeys" id="frmAllocationVariableKeys">
	<input type="hidden" id="popup" name="popup"/>
	
	<input type="hidden" id="screenName" name="screenName" value = "<%=allocationControlsVb.getScreenName()%>"/>
	<input type= "hidden" name="verificationRequired" id="verificationRequired" value="<%=allocationControlsVb.isVerificationRequired()%>">
	
	<input type="hidden" id="varIdPreviousActionType" name="previousActionType"/>
	<input type= "hidden" name="htxtAllocationVarOucs" id="htxtAllocationVarOucs" value="<%=intVarOucRecCount == 0 ? 1: intVarOucRecCount%>">
	<input type="hidden" id="htxtAllocationVarSbus" name="htxtAllocationVarSbus" value="<%=intVarSbuRecCount == 0 ? 1: intVarSbuRecCount%>">
	<input type="hidden" id="htxtAllocationVarProducts" name="htxtAllocationVarProducts" value="<%=intVarProductRecCount == 0 ? 1: intVarProductRecCount%>">
	<input type="hidden" id="htxtAllocationVarLines" name="htxtAllocationVarLines" value="<%=intVarLinesRecCount == 0 ? 1: intVarLinesRecCount%>">
	
	
	<input type="hidden" name="VarOucInternalStatus" id="txtVarOucInternalStatus" value="<%=allocationVarKeyOucsVb.getInternalStatus() %>"/>
	<input type="hidden" name="VarOucCurrentPage" id="txtVarOucCurrentPage" value="<%=allocationVarKeyOucsVb.getCurrentPage() %>"/>
	<input type="hidden" name="VarOucTotalRows" id="txtVarOucTotalRows" value="<%=allocationVarKeyOucsVb.getTotalRows() %>"/>	
	
	<input type="hidden" name="VarProductInternalStatus" id="txtVarProductInternalStatus" value="<%=allocationVarKeyProductVb.getInternalStatus() %>"/>
	<input type="hidden" name="VarProductCurrentPage" id="txtVarProductCurrentPage" value="<%=allocationVarKeyProductVb.getCurrentPage() %>"/>
	<input type="hidden" name="VarProductTotalRows" id="txtVarProductTotalRows" value="<%=allocationVarKeyProductVb.getTotalRows() %>"/>	

	<input type="hidden" name="VarSbuInternalStatus" id="txtVarSbuInternalStatus" value="<%=allocationVarKeySbusVb.getInternalStatus() %>"/>
	<input type="hidden" name="VarSbuCurrentPage" id="txtVarSbuCurrentPage" value="<%=allocationVarKeySbusVb.getCurrentPage() %>"/>
	<input type="hidden" name="VarSbuTotalRows" id="txtVarSbuTotalRows" value="<%=allocationVarKeySbusVb.getTotalRows() %>"/>	

	<input type="hidden" name="VarLineInternalStatus" id="txtVarLineInternalStatus" value="<%=allocationVariableKeysVb.getInternalStatus() %>"/>
	<input type="hidden" name="VarLineCurrentPage" id="txtVarLineCurrentPage" value="<%=allocationVariableKeysVb.getCurrentPage() %>"/>
	<input type="hidden" name="VarLineTotalRows" id="txtVarLineTotalRows" value="<%=allocationVariableKeysVb.getTotalRows() %>"/>
	
	<input type="hidden" name="year" id="txtVarYear" value="<%=allocationControlsVb.getYear() %>"/>
	<input type="hidden" name="allocationSequence" id="txtVarAllocationSequence" value="<%=allocationControlsVb.getAllocationSequence() %>"/>	

<div id="varKeytabs" style="display:none;">
	<div id="varOucsFunction" class="x-hide-display">
		<table border="0"  id="tableID"  width="35%" cellpadding="0" style="height:auto;padding-bottom:10px !important;">
			<tr>
				<td width="7%"><message:message code="year" />&nbsp;<span style="color:red;">*</span></td>
				<td width="10%"><label style="color: blue;"><%= allocationControlsVb.getYear()%></label></td>
				<td width="10%"><message:message code="sequence" />&nbsp;<span style="color:red;">*</span></td>
				<td width="10%"><label style="color: blue;"><%= allocationControlsVb.getAllocationSequence()%></label></td>
			</tr>
		</table>
		<%@include file="AllocationVarOucs.jsp"%>
	</div>
	<div id="varSbusFunction" class="x-hide-display">
		<table border="0"  id="tableID"  width="35%" cellpadding="0" style="height:auto;padding-bottom:10px !important;">
			<tr>
				<td width="7%"><message:message code="year" />&nbsp;<span style="color:red;">*</span></td>
				<td width="10%"><label style="color: blue;"><%= allocationControlsVb.getYear()%></label></td>
				<td width="10%"><message:message code="sequence" />&nbsp;<span style="color:red;">*</span></td>
				<td width="10%"><label style="color: blue;"><%= allocationControlsVb.getAllocationSequence()%></label></td>
			</tr>
		</table>
		<%@include file="AllocationVarSbus.jsp"%>
	</div>
	<div id="varProdutsFunction" class="x-hide-display">
		<table border="0"  id="tableID"  width="35%" cellpadding="0" style="height:auto;padding-bottom:10px !important;">
			<tr>
				<td width="7%"><message:message code="year" />&nbsp;<span style="color:red;">*</span></td>
				<td width="10%"><label style="color: blue;"><%= allocationControlsVb.getYear()%></label></td>
				<td width="10%"><message:message code="sequence" />&nbsp;<span style="color:red;">*</span></td>
				<td width="10%"><label style="color: blue;"><%= allocationControlsVb.getAllocationSequence()%></label></td>
			</tr>
		</table>
		<%@include file="AllocationVarProducts.jsp"%>
	</div>
	<div id="varMrlFunction" class="x-hide-display">
		<table border="0"  id="tableID"  width="35%" cellpadding="0" style="height:auto;padding-bottom:10px !important;">
			<tr>
				<td width="7%"><message:message code="year" />&nbsp;<span style="color:red;">*</span></td>
				<td width="10%"><label style="color: blue;"><%= allocationControlsVb.getYear()%></label></td>
				<td width="10%"><message:message code="sequence" />&nbsp;<span style="color:red;">*</span></td>
				<td width="10%"><label style="color: blue;"><%= allocationControlsVb.getAllocationSequence()%></label></td>
			</tr>
		</table>
		<%@include file="AllocationVarLines.jsp"%>
	</div>
</div>
</form>
</div>
</div>
<% if(!"Clear".equalsIgnoreCase(actionType) && !"Add".equalsIgnoreCase(actionType) && !"F".equalsIgnoreCase(strSeverity)){%>
<script type="text/javaScript">
	disableKeyFieldsVarKeys(true);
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
			enableFormItems(true);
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
      	<a href="#" class="button delete" id="buttonDelete" title="<message:message code="delete" />" onclick="fnVarDelete()"><message:message code="delete" /></a>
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
#varTab3 > .x-panel-bwrap{
	border:1px solid #8db2e3;
}
#varTab3{
	width:100% !important;
}
#varTab3 > .x-panel-bwrap > .x-panel-body {
	width:100% !important;
	
}
#varTab4 > .x-panel-bwrap{
	border:1px solid #8db2e3;
}
#varTab4{
	width:100% !important;
}
#varTab4 > .x-panel-bwrap > .x-panel-body {
	width:100% !important;
	
}
</style>