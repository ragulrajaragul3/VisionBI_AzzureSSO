<%@page import="com.vision.util.Constants"%>
<%@page import="com.vision.vb.AllocationControlsVb"%>
<%@page import="com.vision.vb.AllocationLinesVb"%>
<%@page import="com.vision.vb.AllocationProdcutsVb"%>
<%@page import="com.vision.vb.AllocationSbusVb"%>
<%@page import="com.vision.vb.AllocationOucsVb"%>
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
<%@include file="StringUtils.jsp"%>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<%	/* JSP Variables Initialisation */
  	String actionType = "Clear";
  	String strMakerName       = "";
  	String strResult = "";
  	String strSeverity = "S";
  	int intOucRecCount = 0;
  	int intSbuRecCount = 0;
  	int intProductRecCount = 0;
  	int intLinesRecCount = 0;
  	int Ctr =0;
  	String strVerifierName    = "";
	ExceptionCode exceptionCode = null;
	HttpSession httpses = request.getSession();
	int queryPopupLength = -1;
	AllocationControlsVb allocationControlsVb= new AllocationControlsVb();
	AllocationOucsVb allocationOucsVb = new AllocationOucsVb();
	AllocationSbusVb allocationSbusVb = new AllocationSbusVb();
	AllocationProdcutsVb allocationProdcutsVb = new AllocationProdcutsVb();
	AllocationLinesVb allocationLinesVb = new AllocationLinesVb();
	
	ArrayList<NumSubTabVb> statusAC = null;
	ArrayList<NumSubTabVb> recordIAC = null;
	ArrayList<NumSubTabVb> allocationTypeAC = null;
	ArrayList<NumSubTabVb> balTypeAC = null;
	ArrayList<NumSubTabVb> varKeysBalTypeAC = null;
	ArrayList<AlphaSubTabVb> allocationFreqAC = null;
	ArrayList<AlphaSubTabVb> allocationMethodAC = null;
	ArrayList<AlphaSubTabVb> oucAttributeLevelAC = null;
	ArrayList<AlphaSubTabVb> productAttributeLevelAC = null;
	ArrayList<AlphaSubTabVb> mrlAttributeLevelAC = null;
	ArrayList<AlphaSubTabVb> visionSbuAC = null;
	ArrayList<AlphaSubTabVb> operandAC = null;
	ArrayList<AlphaSubTabVb> monthAC = null;
	ArrayList<AlphaSubTabVb> allocationDateSetsAC = null;
	
	ArrayList<AllocationOucsVb> allocationOucs = null;
	ArrayList<AllocationSbusVb> allocationSbus = null;
	ArrayList<AllocationProdcutsVb> allocationProducts = null;
	ArrayList<AllocationLinesVb> allocationMrl = null;
	if("Clear".equalsIgnoreCase(actionType)){
		allocationOucsVb = new AllocationOucsVb();
		allocationProdcutsVb = new AllocationProdcutsVb();
		allocationLinesVb = new AllocationLinesVb();
		allocationSbusVb = new AllocationSbusVb();
		allocationOucs = new ArrayList();
		allocationSbus = new ArrayList();
		allocationProducts = new ArrayList();
		allocationMrl = new ArrayList();
		
		allocationOucs.add(allocationOucsVb);
		allocationSbus.add(allocationSbusVb);
		allocationProducts.add(allocationProdcutsVb);
		allocationMrl.add(allocationLinesVb);
	}	
	if(httpses.getAttribute("pageLoadValues") != null){
		List list = (ArrayList)httpses.getAttribute("pageLoadValues");
		if (list != null && list.size()>0){
			statusAC = (ArrayList) list.get(0);
			recordIAC = (ArrayList) list.get(1);
			allocationTypeAC = (ArrayList) list.get(2);
			allocationFreqAC = (ArrayList) list.get(3);
			allocationMethodAC = (ArrayList) list.get(4);
			allocationDateSetsAC = (ArrayList) list.get(5);
			balTypeAC = (ArrayList) list.get(6);
			productAttributeLevelAC = (ArrayList) list.get(7);
			oucAttributeLevelAC = (ArrayList) list.get(8);
			mrlAttributeLevelAC = (ArrayList) list.get(9);
			monthAC = (ArrayList) list.get(10);
			visionSbuAC = (ArrayList) list.get(11);
System.out.println("visionSbuAC  :::"+visionSbuAC.size());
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
			allocationOucs = (ArrayList)list.get(0);
			allocationMrl = (ArrayList)list.get(1);
			allocationProducts = (ArrayList)list.get(2);
			allocationSbus = (ArrayList)list.get(3);
	System.out.println("allocationSbus :::"+allocationSbus.size());		
			intOucRecCount = allocationOucs.size();
			intProductRecCount = allocationProducts.size();
			intSbuRecCount = allocationSbus.size();
			intLinesRecCount = allocationMrl.size();
			
			allocationOucsVb = allocationControlsVb.getAllocationOucList().get(0);
			allocationSbusVb = allocationControlsVb.getAllocationSbuList().get(0);
			allocationLinesVb = allocationControlsVb.getAllocationLineList().get(0);
			allocationProdcutsVb = allocationControlsVb.getAllocationProdList().get(0);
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
			strSeverity = "F";
			if(strResult.indexOf("]; ORA-")>0)
				strResult = strResult.substring(0, strResult.indexOf("]; ORA-"));			
		}
		ArrayList list = (ArrayList)exceptionCode.getResponse();
		allocationOucs = (ArrayList)list.get(0);
		allocationSbus = (ArrayList)list.get(1);
		allocationMrl = (ArrayList)list.get(2);
		allocationProducts = (ArrayList)list.get(3);
	System.out.println("allocationSbus1111 :::"+allocationSbus.size());	
		intOucRecCount = allocationOucs.size();
		intProductRecCount = allocationProducts.size();
		intSbuRecCount = allocationSbus.size();
		intLinesRecCount = allocationMrl.size();
		
		allocationOucsVb = allocationControlsVb.getAllocationOucList().get(0);
		allocationSbusVb = allocationControlsVb.getAllocationSbuList().get(0);
		allocationLinesVb = allocationControlsVb.getAllocationLineList().get(0);
		allocationProdcutsVb = allocationControlsVb.getAllocationProdList().get(0);		
	}
	int pageSize = 50;
	int intDisplaySize = 50;
	
	long oucTotalRows = allocationOucsVb.getTotalRows();
	int oucIndex = (allocationOucsVb.getCurrentPage()==0 ? 1: allocationOucsVb.getCurrentPage());
	/* String oucPgnDisplayMsg = (((oucIndex-1) * pageSize) +1)   + " to " + ((oucIndex * pageSize) > allocationOucsVb.getTotalRows() ? allocationOucsVb.getTotalRows() : (oucIndex * pageSize)) + " of " + allocationOucsVb.getTotalRows(); */	
	
	int oucPgnDisplayMsg = (((oucIndex - 1) * pageSize) + 1);
	long oucPgnDisplayMsgTot = ((oucIndex * pageSize) > allocationOucsVb.getTotalRows() ? allocationOucsVb.getTotalRows() : (oucIndex * pageSize));
	long oucRowsCount = allocationOucsVb.getTotalRows();
	
	
	long productTotalRows = allocationProdcutsVb.getTotalRows();
	int productIndex = (allocationProdcutsVb.getCurrentPage()==0 ? 1: allocationProdcutsVb.getCurrentPage());
	/* String productPgnDisplayMsg = (((productIndex-1) * pageSize) +1)   + " to " + ((productIndex * pageSize) > allocationProdcutsVb.getTotalRows() ? allocationProdcutsVb.getTotalRows() : (productIndex * pageSize)) + " of " + allocationProdcutsVb.getTotalRows(); */
	
	int productPgnDisplayMsg = (((productIndex - 1) * pageSize) + 1);
	long productPgnDisplayMsgTot = ((productIndex * pageSize) > allocationProdcutsVb.getTotalRows() ? allocationProdcutsVb.getTotalRows() : (productIndex * pageSize));
	long productRowsCount = allocationProdcutsVb.getTotalRows();

	long sbuTotalRows = allocationSbusVb.getTotalRows();
	int sbuIndex = (allocationSbusVb.getCurrentPage()==0 ? 1: allocationSbusVb.getCurrentPage());
	/* String sbuPgnDisplayMsg = (((sbuIndex-1) * pageSize) +1)   + " to " + ((sbuIndex * pageSize) > allocationSbusVb.getTotalRows() ? allocationSbusVb.getTotalRows() : (sbuIndex * pageSize)) + " of " + allocationSbusVb.getTotalRows(); */
	
	int sbuPgnDisplayMsg = (((sbuIndex - 1) * pageSize) + 1);
	long sbuPgnDisplayMsgTot = ((sbuIndex * pageSize) > allocationSbusVb.getTotalRows() ? allocationSbusVb.getTotalRows() : (sbuIndex * pageSize));
	long sbuRowsCount = allocationSbusVb.getTotalRows();	

	long lineTotalRows = allocationLinesVb.getTotalRows();
	int lineIndex = (allocationLinesVb.getCurrentPage()==0 ? 1: allocationLinesVb.getCurrentPage());
	/* String linePgnDisplayMsg = (((lineIndex-1) * pageSize) +1)   + " to " + ((lineIndex * pageSize) > allocationLinesVb.getTotalRows() ? allocationLinesVb.getTotalRows() : (lineIndex * pageSize)) + " of " + allocationLinesVb.getTotalRows(); */
	
	int linePgnDisplayMsg = (((lineIndex - 1) * pageSize) + 1);
	long linePgnDisplayMsgTot = ((lineIndex * pageSize) > allocationLinesVb.getTotalRows() ? allocationLinesVb.getTotalRows() : (lineIndex * pageSize));
	long lineRowsCount = allocationLinesVb.getTotalRows();	
	
	%>
<script type="text/javascript" src="js/jquery.dataTables.js"></script>
<script>
mainMaker = '<%=allocationControlsVb.getMaker()%>';
isAllocationProfile = true;
var minYear = 1900;
var maxYear = 2100;
var ajx_req1;
var dynamicRowsSize = 0;
actionType = '<%=actionType%>';
var oucRowsSize = "<%=intOucRecCount%>"; 
var sbuRowsSize = "<%=intSbuRecCount%>";
var productRowsSize = "<%=intProductRecCount%>";
var lineRowsSize = "<%=intLinesRecCount%>";
var oucUnAuthRowsSize = "<%=allocationControlsVb.getCountOfUnauthorizedOuc()%>";
var sbuUnAuthRowsSize = "<%=allocationControlsVb.getCountOfUnauthorizedSbu()%>";
var productUnAuthRowsSize = "<%=allocationControlsVb.getCountOfUnauthorizedProd()%>";
var lineUnAuthRowsSize = "<%=allocationControlsVb.getCountOfUnauthorizedLine()%>";
var dbStatus = "<%=allocationControlsVb.getDbStatus()%>";
var intInitIndexOuc = <%if(allocationOucs.size()<=0){%>0<%}else{%><%=allocationOucs.size() > intDisplaySize ? intDisplaySize : allocationOucs.size() %><%}%>;
var intInitIndexSbu = <%if(allocationSbus.size()<=0){%>0<%}else{%><%=allocationSbus.size() > intDisplaySize ? intDisplaySize : allocationSbus.size() %><%}%>;
var intInitIndexProduct = <%if(allocationProducts.size()<=0){%>0<%}else{%><%=allocationProducts.size() > intDisplaySize ? intDisplaySize : allocationProducts.size() %><%}%>;
var intInitIndexLine = <%if(allocationMrl.size()<=0){%>0<%}else{%><%=allocationMrl.size() > intDisplaySize ? intDisplaySize : allocationMrl.size() %><%}%>;
function fnClear(){
$("#txtCsrfPreventionSalt").prop("disabled",false);
	fnSubmitForm("clearAllocationControls.html","frmAllocationControls");
}
function disableKeyFields(booleanValue){
	document.frmAllocationControls.txtYear.disabled = booleanValue;
	document.frmAllocationControls.txtAllocationSequence.disabled = booleanValue;
	document.frmAllocationControls.lstRecordIndicator.disabled = booleanValue;
	$('#lstRecordIndicator').trigger("liszt:updated");
	for( i=0;i < intInitIndexOuc; i++){
			document.getElementById("txtOucSequence"+i).disabled = booleanValue;
			document.getElementById("lstOucRecordIndicator"+i).disabled = booleanValue;
			$('#lstOucRecordIndicator'+i).trigger("liszt:updated");
	}
	for( i=0;i < intInitIndexSbu; i++){
		document.getElementById("txtSbuSequence"+i).disabled = booleanValue;
		document.getElementById("lstSbuRecordIndicator"+i).disabled = booleanValue;
		$('#lstSbuRecordIndicator'+i).trigger("liszt:updated");
	}
	for( i=0;i < intInitIndexProduct; i++){
		document.getElementById("txtProductSequence"+i).disabled = booleanValue;
		document.getElementById("lstProductRecordIndicator"+i).disabled = booleanValue;
		$('#lstProductRecordIndicator'+i).trigger("liszt:updated");
	}
	for( i=0;i < intInitIndexLine; i++){
		document.getElementById("txtLineSequence"+i).disabled = booleanValue;
		document.getElementById("lstLineRecordIndicator"+i).disabled = booleanValue;
		$('#lstLineRecordIndicator'+i).trigger("liszt:updated");
	}
}
function enableFormItems(booleanValue){
	var limit = document.frmAllocationControls.elements.length;
	for (i=0;i<limit;i++) {
		document.frmAllocationControls.elements[i].disabled = booleanValue;
	}
	var intCount = document.getElementById("htxtAllocationOucs").value;
	for (intidx=0 ; intidx < intCount; intidx++){
		changeAddImageOuc(intidx);
	}

}
var tabs;
$(document).ready(function() {
	 tabs = new Ext.TabPanel({
	        renderTo: 'tabs1',
	        width:'100%',
	        activeTab: 0,
	        margin:'10 0 0 10',
	        frame:true,
	        defaults:{autoHeight: true},
	        items:[
	            {contentEl:'oucsFunction', title: '<message:message code="oucs" javaScriptEscape="true" />',id:'tab1'},
	            {contentEl:'sbusFunction', title: '<message:message code="sbus" javaScriptEscape="true" />',id:'tab2'},
	            {contentEl:'produtsFunction', title: '<message:message code="products" javaScriptEscape="true" />',id:'tab3'},
	            {contentEl:'mrlFunction', title: '<message:message code="mrlLines" javaScriptEscape="true" />',id:'tab4'}
	        ]
	    });
		document.getElementById('tabs1').style.display='block';
		tabs.setActiveTab(0);
    	if($('#txtActionType').val() != 'Clear' && $('#txtActionType').val() != 'QueryResults' && $('#txtSeverity').val()!='F'){
	    	tabs.getItem('tab1').disable();
	    	tabs.getItem('tab2').disable();
	    	tabs.getItem('tab3').disable();
	    	tabs.getItem('tab4').disable();
    	}
});
function fnQuery(){
	document.getElementById('lightcontentSelection').style.display='none';
	document.getElementById('fadecontentreview').style.display='none';
	<%if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length()>0){%>
		sessionStorage.removeItem("popup");
		disableKeyFields(false);
		enableFormItems(false);
		$("#txtCsrfPreventionSalt").prop("disabled",false);
		fnSubmitForm("queryAllocationControls.html","frmAllocationControls");
		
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
	queryString = $("#frmAllocationControls").serialize();
   	if(ajx_req1){
		ajx_req1.abort();
	}
	fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'queryPopAllocationControls.html?'+queryString,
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
	 		    $('#lightcontent').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/></p>');
	      	}
		}
	});
}
function fnClearRecoveryOuc(){
	if(!stringHasValue(document.getElementById('txtRecoveryOuc').value)){
		document.getElementById('txtRecoveryOucDesc').value = "";	
	}
}
function fnClearRecoveryProduct(){
	if(!stringHasValue(document.getElementById('txtRecoveryProduct').value)){
		document.getElementById('txtRecoveryProductDesc').value = "";	
	}
}
function fnClearRecoveryMRLLine(){
	if(!stringHasValue(document.getElementById('txtRecoveryMrlLine').value)){
		document.getElementById('txtRecoveryMrlLineDesc').value = "";	
	}
}
function fnClearReceiverMRLLine(){
	if(!stringHasValue(document.getElementById('txtReceiverMrlLine').value)){
		document.getElementById('txtReceiverMrlLineDesc').value = "";	
	}
}
function  fnMgtReferenceLocal(txtMgtRefer, title){
	var query = "SELECT MGT_REFERENCE, YEAR FROM MGT_HEADERS WHERE MGT_HEADERS_STATUS = 40 AND UPLOAD_ALLOWED != 'Y'";
	var frlLine = document.getElementById(txtMgtRefer).value;
	var varYear = document.getElementById('txtYear').value;
	if(frlLine != null && stringHasValue(frlLine)){
		query =  query+" AND MGT_REFERENCE LIKE ___"+frlLine+"---!";
	}
	if(varYear != null && stringHasValue(varYear)){
		query =  query+" AND YEAR = "+varYear+"";
	}	
	query = query + " ORDER BY MGT_REFERENCE";		
	fnQueryString(txtMgtRefer,'', '', "<message:message code='mgtReference'/>", "<message:message code='year'/>", '', title, query, 0);
}
function fnVisionOucLocal1(txtVisionOuc, txtVisionOucDesc, txtVisionOucDesc1, title){
	var query = "SELECT VISION_OUC, OUC_DESCRIPTION FROM OUC_CODES WHERE OUC_STATUS = 0";
	var visionOuc = document.getElementById(txtVisionOuc).value;
	if(stringHasValue(visionOuc)){
		query =  query+" AND VISION_OUC LIKE ___"+visionOuc+"---! ";
	}
	query = query + " ORDER BY VISION_OUC";
	fnQueryString(txtVisionOuc, '' ,txtVisionOucDesc, "<message:message code='visionOUC'/>", "<message:message code='description'/>", '', title, query, 0);
}
function fnKeyIdAddMod(){
	var saltToken = "<c:out value='${csrfPreventionSalt}'/>"
	var queryString='';
	queryString=queryString+'keyId='+document.getElementById('txtKeyId').value;
	queryString=queryString+'&previousActionType=txtKeyId';
	queryString=queryString+'&csrfPreventionSalt='+saltToken;

   	if(ajx_req1){
  		ajx_req1.abort();
  	}
    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'allocationKeyIdAddMod.html?'+queryString,
	 	 type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	 	 beforeSend: function (){
		 	 document.getElementById('lightcontentSelection').style.display='none';
			 document.getElementById('fadecontentSelection').style.display='none';
	         showProgressBar();
         }, complete: function (){
	          	hideProgressBar();
	        	document.getElementById('lightcontentSelection').style.display='block';
				document.getElementById('fadecontentSelection').style.display='block';	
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

					var w=$('#center').parent().width();
					var aw=(w-510)/2;
					$('#lightcontentSelection').css('width','510px');
					$('.white_overlaycontentreviewselection').css('left',aw);
					$('.white_overlaycontentreviewselection').css('right',aw);
					$('.white_overlaycontentreviewselection').css('top','');
					$('.white_overlaycontentreviewselection').removeClass("top");
					$('body').append('<div id="commonOverlay"></div>');
       	  },
	 	  success: function(output) {
		 	 if(output!="" && output!="0"){
			 	 $('#lightcontentSelection').html(output);
		      }
 			}
	});
}
function fnAllocaitonMehod(){
	var strSYear = document.getElementById("txtYear").value;
	if(!stringHasValue(strSYear)){		
		showAlert("<message:message code='year' javaScriptEscape='true' />", "<message:message code='alertPleaseEnterValueForYear' javaScriptEscape='true' />", 'error', 'txtYear');
		return false;
	}
	if(strSYear.length != 4){
		showAlert("<message:message code='year' javaScriptEscape='true' />", "<message:message code='alertPleaseEnterValidYear' javaScriptEscape='true' />", 'error', 'txtYear');
		return false;
	}
	if(parseInt(strSYear) < 1900 || parseInt(strSYear) > 2100){
		showAlert("<message:message code='year' javaScriptEscape='true' />", "<message:message code='alertYearMustBeWithin' javaScriptEscape='true' />", 'error', 'txtYear');		
		return false;
	}
	if(!stringHasValue(document.getElementById("txtAllocationSequence").value)){		
		showAlert("<message:message code='sequence' javaScriptEscape='true' />", "<message:message code='alertAllocationSequence' javaScriptEscape='true' />", 'error', 'txtAllocationSequence');
		return false;
	}
	if (document.getElementById('lstAllocationMethod').value == "-1"){
		showAlert("<message:message code='allocationMethod' javaScriptEscape='true' />", "<message:message code='alertAllocationMethod' javaScriptEscape='true' />", 'error', 'lstAllocationMethod');
		return false;
	}
	if(document.getElementById('lstAllocationMethod').value == "A"){
		if (!stringHasValue(document.getElementById('txtKeyId').value)){
			showAlert("<message:message code='keyId' javaScriptEscape='true' />", "<message:message code='alertKeyId' javaScriptEscape='true' />", 'error', 'txtKeyId');
			return false;
		}
	}
	showProgressBar();
	if(document.getElementById('lstAllocationMethod').value == "V")
		fnAllocationVarKeys();
	else if(document.getElementById('lstAllocationMethod').value == "A")
		fnAllocationKeys();
	else if(document.getElementById('lstAllocationMethod').value == "F")
		fnAllocationFixedAmounts();
	else if(document.getElementById('lstAllocationMethod').value == "U")
		fnAllocationUnitCosts();
	else if(document.getElementById('lstAllocationMethod').value == "V")
		fnAllocationVarKeys();
	else if(document.getElementById('lstAllocationMethod').value == "C")
		fnAllocationVarKeys();
	else if(document.getElementById('lstAllocationMethod').value == "W")
		fnAllocationVarKeys();
	else if(document.getElementById('lstAllocationMethod').value == "B")
		fnAllocationVarKeys();

}
function fnAllocationVarKeys(){
	var queryString='';
	var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
	queryString=queryString+'year='+document.getElementById('txtYear').value;
	queryString=queryString+'&allocationSequence='+document.getElementById('txtAllocationSequence').value;
	queryString=queryString+'&screenName='+document.getElementById('lstAllocationMethod').value;
	queryString=queryString+'&csrfPreventionSalt='+saltToken;
	
   	if(ajx_req1){
  		ajx_req1.abort();
  	}
    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'allocationVariableKeys.html?'+queryString,
	 	 type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	 	 beforeSend: function (){
 	  		document.getElementById('lightcontentSelection').style.display='none';
			document.getElementById('fadecontentSelection').style.display='none';	
          	showProgressBar();
       	 }, complete: function (){
          	hideProgressBar();
        	document.getElementById('lightcontentSelection').style.display='block';
			document.getElementById('fadecontentSelection').style.display='block';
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
			$('#lightcontentSelection').css('width','98%');
        	$('#lightcontentSelection').css('left','1%');	
			$('body').append('<div id="commonOverlay"></div>');
			activeGrid(1);
      	  },
	 	  success: function(output) {
		 	 if(output!="" && output!="0"){
			 	 $('#lightcontentSelection').html(output);
		      }
 			}
	});
}
function fnAllocationKeys(){
	var queryString='';
	var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
	queryString=queryString+'year='+document.getElementById('txtYear').value;
	queryString=queryString+'&keyId='+document.getElementById('txtKeyId').value;
	queryString=queryString+'&csrfPreventionSalt='+saltToken;
   	if(ajx_req1){
  		ajx_req1.abort();
  	}
    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'allocationKeys.html?'+queryString,
	 	 type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	 	 beforeSend: function (){
 	  		document.getElementById('lightcontentSelection').style.display='none';
			document.getElementById('fadecontentSelection').style.display='none';	
          	showProgressBar();
       	 }, complete: function (){
          	hideProgressBar();
        	document.getElementById('lightcontentSelection').style.display='block';
			document.getElementById('fadecontentSelection').style.display='block';	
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
				activeGrid(1);
			$('#lightcontentSelection').css('width','98%');
        	$('#lightcontentSelection').css('left','1%');	
			$('body').append('<div id="commonOverlay"></div>');
      	  },
	 	  success: function(output) {
		 	 if(output!="" && output!="0"){
			 	 $('#lightcontentSelection').html(output);
		      }
 			}
	});
}
function fnAllocationFixedAmounts(){
	var queryString='';
     var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
	queryString=queryString+'year='+document.getElementById('txtYear').value;
	queryString=queryString+'&allocationSequence='+document.getElementById('txtAllocationSequence').value;
	queryString=queryString+'&csrfPreventionSalt='+saltToken;
   	if(ajx_req1){
  		ajx_req1.abort();
  	}
    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'allocationFixedAmt.html?'+queryString,
	 	 type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	 	 async:false,
	 	 beforeSend: function (){
 	  		document.getElementById('lightcontentSelection').style.display='none';
			document.getElementById('fadecontentSelection').style.display='none';	
          	showProgressBar();
    	 }, complete: function (){
          	hideProgressBar();
        	document.getElementById('lightcontentSelection').style.display='block';
			document.getElementById('fadecontentSelection').style.display='block';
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
			$('#lightcontentSelection').css('width','98%');
        	$('#lightcontentSelection').css('left','1%');	
			$('body').append('<div id="commonOverlay"></div>');
			activeGrid(1);
	      },
	 	  success: function(output) {
		 	 if(output!="" && output!="0"){
			 	 $('#lightcontentSelection').html(output);
		      }
 			}
	});
}
function fnAllocationUnitCosts(){
	var queryString='';
	var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
	queryString=queryString+'year='+document.getElementById('txtYear').value;
	queryString=queryString+'&allocationSequence='+document.getElementById('txtAllocationSequence').value;
	queryString=queryString+'&csrfPreventionSalt='+saltToken;
   	if(ajx_req1){
  		ajx_req1.abort();
  	}
    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'allocationUnitCosts.html?'+queryString,
	 	 type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	 	 async:false,
	 	 beforeSend: function (){
 	  		document.getElementById('lightcontentSelection').style.display='none';
			document.getElementById('fadecontentSelection').style.display='none';	
          	showProgressBar();
    	 }, complete: function (){
          	hideProgressBar();
        	document.getElementById('lightcontentSelection').style.display='block';
			document.getElementById('fadecontentSelection').style.display='block';	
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
			$('#lightcontentSelection').css('width','98%');
        	$('#lightcontentSelection').css('left','1%');	
			$('body').append('<div id="commonOverlay"></div>');
	      },
	 	  success: function(output) {
		 	 if(output!="" && output!="0"){
			 	 $('#lightcontentSelection').html(output);
		      }
 			}
	});
}
function fnSubmitPP(){
	var output=document.getElementById('lightcontent').innerHTML;
	sessionStorage.setItem("popup",output);
	disableKeyFields(false);
	enableFormItems(false);
	document.frmAllocationControls.txtOucTotalRows.value = 0;
	document.frmAllocationControls.txtOucInternalStatus.value = 0;
	document.frmAllocationControls.txtSbuTotalRows.value = 0;
	document.frmAllocationControls.txtSbuInternalStatus.value = 0;
	document.frmAllocationControls.txtProductTotalRows.value = 0;
	document.frmAllocationControls.txtProductInternalStatus.value = 0;
	document.frmAllocationControls.txtLineTotalRows.value = 0;
	document.frmAllocationControls.txtLineInternalStatus.value = 0;
	fnSubmitForm("queryAllocationControls.html","frmAllocationControls");
}
function fnAdd(){
	if(fnValidate('Add')){
		if(document.getElementById('lstAllocationControlStatus').value != 0){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertAdditionofonlyactiverecordisallowed' javaScriptEscape='true' />", 'error', 'lstAllocationControlStatus');
			return;
		}
		fnSubmitForm("addAllocationControls.html","frmAllocationControls");
	}
}
function fnModify(){
	if(fnValidate('Modify')){
		fnSubmitForm("modifyAllocationControls.html","frmAllocationControls");
	}
}
function fnDelete(){
	if(fnValidate('Delete')){
		fnSubmitForm("deleteAllocationControls.html","frmAllocationControls");
	}
}
function fnReject(){
	if(fnValidate('Reject')){
		fnSubmitForm("rejectAllocationControls.html","frmAllocationControls");
	}
}
function fnApproveAuth(){
	if(fnValidate('Approve')){
		fnSubmitForm("approveAllocationControls.html","frmAllocationControls");
	}
}
function fnValidate(operation){
	var strSYear = document.getElementById("txtYear").value;
	if(!stringHasValue(strSYear)){		
		showAlert("<message:message code='year' javaScriptEscape='true' />", "<message:message code='alertPleaseEnterValueForYear' javaScriptEscape='true' />", 'error', 'txtYear');
		return false;
	}
	if(strSYear.length != 4){
		showAlert("<message:message code='year' javaScriptEscape='true' />", "<message:message code='alertPleaseEnterValidYear' javaScriptEscape='true' />", 'error', 'txtYear');
		return false;
	}
	if(parseInt(strSYear) < 1900 || parseInt(strSYear) > 2100){
		showAlert("<message:message code='year' javaScriptEscape='true' />", "<message:message code='alertYearMustBeWithin' javaScriptEscape='true' />", 'error', 'txtYear');		
		return false;
	}
	if(!stringHasValue(document.getElementById("txtAllocationSequence").value)){		
		showAlert("<message:message code='sequence' javaScriptEscape='true' />", "<message:message code='alertAllocationSequence' javaScriptEscape='true' />", 'error', 'txtAllocationSequence');
		return false;
	}
	if(!stringHasValue(document.getElementById("txtAllocationDescription").value)){		
		showAlert("<message:message code='description' javaScriptEscape='true' />", "<message:message code='alertAllocationDescription' javaScriptEscape='true' />", 'error', 'txtAllocationDescription');
		return false;
	}
	if (document.getElementById('lstAllocationType').value =='-1'){
		showAlert("<message:message code='allocationType' javaScriptEscape='true' />", "<message:message code='alertAllocationType' javaScriptEscape='true' />", 'error', 'lstAllocationType');
		return false;
	}
	if (document.getElementById('lstAllocationFrequency').value =='-1'){
		showAlert("<message:message code='allocationFrequency' javaScriptEscape='true' />", "<message:message code='alertAllocationFrequency' javaScriptEscape='true' />", 'error', 'lstAllocationFrequency');
		return false;
	}
	var alPercentage = document.getElementById("txtAllocationPercentage").value;
	if(!stringHasValue(alPercentage)){		
		showAlert("<message:message code='allocationPercentage' javaScriptEscape='true' />", "<message:message code='alertAllocationPercentage' javaScriptEscape='true' />", 'error', 'txtAllocationPercentage');
		return false;
	}
	var pos = alPercentage.indexOf(".");
	if(pos>0){
		var strFirst = alPercentage.substring(0,pos);
		var strSecond = alPercentage.substring(pos+1,alPercentage.length);
	}
	//alert("strFirst : "+strFirst+" strSecond : "+strSecond);
	if(pos != -1){
		if( ( parseInt(strFirst) < 0  || parseInt(strFirst)> 100) ||  
			(parseInt(strSecond)<00000 || parseInt(strSecond) > 99999)) {
			showAlert("<message:message code='allocationPercentage' javaScriptEscape='true' />", "<message:message code='alertAllocationPercentageValueshouldBeBetween' javaScriptEscape='true' />", 'error', 'txtAllocationPercentage');
			return false;
		}
	}else{ 
		if(parseInt(alPercentage) < 0  || parseInt(alPercentage) > 100){
			showAlert("<message:message code='allocationPercentage' javaScriptEscape='true' />", "<message:message code='alertAllocationPercentageValueshouldBeBetween' javaScriptEscape='true' />", 'error', 'txtAllocationPercentage');
			return false;
		}
	}
	if (document.getElementById('lstRecoveryVisionSbu').value =='-1'){
		document.getElementById('lstRecoveryVisionSbu').value = "NA";
	}
	if(document.getElementById('lstAllocationType').value != "99" ){
		if (!stringHasValue(document.getElementById('txtRecoveryMrlLine').value)){
			showAlert("<message:message code='recoveryMRLLine' javaScriptEscape='true' />", "<message:message code='alertRecoveryMRLLine' javaScriptEscape='true' />", 'error', 'txtRecoveryMrlLine');
			return false;
		}
	}
	if(document.getElementById('lstAllocationType').value != "99" ){
		if (!stringHasValue(document.getElementById('txtReceiverMrlLine').value)){
			showAlert("<message:message code='receiverMRLLine' javaScriptEscape='true' />", "<message:message code='alertReceiverMRLLine' javaScriptEscape='true' />", 'error', 'txtReceiverMrlLine');
			return false;
		}
	}
	if(document.getElementById('txtRecoveryMrlLine').value != "" || document.getElementById('txtReceiverMrlLine').value != ""){
		if (document.getElementById('lstBalType').value == '-1'){
			showAlert("<message:message code='balType' javaScriptEscape='true' />", "<message:message code='alertBalType' javaScriptEscape='true' />", 'error', 'lstBalType');
			return false;
		}
	}
	if(document.getElementById('lstAllocationMethod').value == "U" || document.getElementById('lstAllocationMethod').value == "F"){
		if (!stringHasValue(document.getElementById('txtLegalVehicle').value)){
			showAlert("<message:message code='legalVehicle' javaScriptEscape='true' />", "<message:message code='alertPleaseEnterValueForLegalVehicle' javaScriptEscape='true' />", 'error', 'txtLegalVehicle');
			return false;
		}
	}
	if (!stringHasValue(document.getElementById('txtMgtReference').value)){
		showAlert("<message:message code='MGTReference' javaScriptEscape='true' />", "<message:message code='alertMGTReference' javaScriptEscape='true' />", 'error', 'txtMgtReference');
		return false;
	}
	if (document.getElementById('lstAllocationMethod').value == "-1"){
		showAlert("<message:message code='allocationMethod' javaScriptEscape='true' />", "<message:message code='alertAllocationMethod' javaScriptEscape='true' />", 'error', 'lstAllocationMethod');
		return false;
	}
	if(document.getElementById('lstAllocationMethod').value == "A"){
		if (!stringHasValue(document.getElementById('txtKeyId').value)){
			showAlert("<message:message code='keyId' javaScriptEscape='true' />", "<message:message code='alertKeyId' javaScriptEscape='true' />", 'error', 'txtKeyId');
			return false;
		}
	}else{
		document.getElementById('txtKeyId').value = "";
	}
	if(document.getElementById('lstAllocationControlStatus').value == "-1"){
		document.getElementById('lstAllocationControlStatus').value  = '0';
		$('#lstAllocationControlStatus').trigger("liszt:updated"); 	
	}	
    if(operation == "Add"){
		if(document.getElementById('lstAllocationControlStatus').value != 0){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertAdditionofonlyactiverecordisallowed' javaScriptEscape='true' />", 'error', 'lstAllocationControlStatus');			
			return false;
		}
	}else if(operation == "Modify"){
		if(dbStatus == 9 && document.getElementById('lstAllocationControlStatus').value == 9){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertCannotmodifyadeletedrecord' javaScriptEscape='true' />", 'error', 'lstAllocationControlStatus');			
			return false;
		}
		if(document.getElementById('lstRecordIndicator').value == 3){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertDeletePendingrecordscannotbemodified' javaScriptEscape='true' />", 'error', '');			
			return false;
		}		
		if(document.getElementById('lstAllocationControlStatus').value == 9){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertCannotmodifyadeletedrecord' javaScriptEscape='true' />", 'error', 'lstAllocationControlStatus');
			return false;
		}
		if ((!(dbStatus == 0)) && (!(document.getElementById('lstAllocationControlStatus').value == 0))){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertModifyallowedonlyforActiveRecord' javaScriptEscape='true' />", 'error', 'lstAllocationControlStatus');
			return false;
		}
		if(document.getElementById('lstRecordIndicator').value == 2 && (document.getElementById('lstAllocationControlStatus').value == 1 || document.getElementById('lstAllocationControlStatus').value == 9 || document.getElementById('lstAllocationControlStatus').value == 2) && commonVb.verificationRequired){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertOnlyactiverecordisallowedforAddPending' javaScriptEscape='true' />", 'error', 'lstAllocationControlStatus');			
			return false;
		}
		if(document.getElementById('lstRecordIndicator').value == -1 && document.getElementById('lstAllocationControlStatus').value != 0){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertAdditionofonlyactiverecordisallowed' javaScriptEscape='true' />", 'error', 'lstAllocationControlStatus');			
			return false;
		}
	}else if(operation == "Approve"){
		if(document.getElementById('lstRecordIndicator').value == 2 && (document.getElementById('lstAllocationControlStatus').value == 1 || document.getElementById('lstAllocationControlStatus').value == 9 || document.getElementById('lstAllocationControlStatus').value == 2)){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertOnlyactiverecordisallowedforAddPending' javaScriptEscape='true' />", 'error', 'lstAllocationControlStatus');
			return false;
		}
	}else if(operation == "Delete"){
		if(dbStatus == 9){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertRecordhasalreadybeendeleted' javaScriptEscape='true' />", 'error', 'lstAllocationControlStatus');			
			return false;
		}
		if((!(dbStatus == 0)) && (!(document.getElementById('lstAllocationControlStatus').value == 0))){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertDeleteallowedonlyforActiveRecord' javaScriptEscape='true' />", 'error', 'lstAllocationControlStatus');			
			return false;
		}
		if(document.getElementById('lstRecordIndicator').value != 0){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertPendingrecordscannotbedeleted' javaScriptEscape='true' />", 'error', '');
			return false;
		}
	}else if(operation == "Reject"){
		if ((!(dbStatus == 0)) && (!(document.getElementById('lstAllocationControlStatus').value == 0))){
			showAlert("<message:message code='reject' javaScriptEscape='true' />", "<message:message code='alertRejectallowedonlyforActiveRecord' javaScriptEscape='true' />", 'error', 'lstAllocationControlStatus');
			return false;
		}
	}
    if(!fnValidateOucs(operation)){
		return false;
	}
	if(!fnValidateSbus(operation)){
		return false;
	}
	if(!fnValidateProds(operation)){
		return false;
	}
	if(!fnValidateLines(operation)){
		return false;
	}	
	
	return true;
}
function fnValidateOucs(operation){
	var array1= new Array();
	var flag = false;
	var intCount = document.frmAllocationControls.htxtAllocationOucs.value;
	for (intidx=0 ; intidx < intCount ; intidx++){
		if(document.getElementById("chkOuc"+intidx).checked){
			flag = true;
			if(!fnDoValidateOuc(intidx)){return false;};
			if(!fnValidateDynamicScreens(operation, pVerification,  currentMaker, 'lstAllocationOucStatus'+ intidx, "lstOucRecordIndicator"+ intidx, "htxtOucDatabasestatus"+ intidx, "txtOucMaker"+ intidx)){return false;};
		}
		array1.push(document.getElementById("txtOucSequence" + intidx).value);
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
function fnValidateSbus(operation){
	var array1= new Array();
	var flag = false;
	var intCount = document.frmAllocationControls.htxtAllocationSbus.value;
	for (intidx=0 ; intidx < intCount ; intidx++){
		if(document.getElementById("chkSbu"+intidx).checked){
			flag = true;
			if(!fnDoValidateSbu(intidx)){return false;};
			if(!fnValidateDynamicScreens(operation, pVerification,  currentMaker, 'lstAllocationSbuStatus'+ intidx, "lstSbuRecordIndicator"+ intidx, "htxtSbuDatabasestatus"+ intidx, "txtSbuMaker"+ intidx)){return false;};
		}
		array1.push(document.getElementById("txtSbuSequence" + intidx).value);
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
function fnValidateProds(operation){
	var array1= new Array();
	var flag = false;
	var intCount = document.frmAllocationControls.htxtAllocationProducts.value;
	for (intidx=0 ; intidx < intCount ; intidx++){
		if(document.getElementById("chkProduct"+intidx).checked){
			flag = true;
			if(!fnDoValidateProduct(intidx)){return false;};
			if(!fnValidateDynamicScreens(operation, pVerification,  currentMaker, 'lstAllocationProductStatus'+ intidx, "lstProductRecordIndicator"+ intidx, "htxtProductDatabasestatus"+ intidx, "txtProductMaker"+ intidx)){return false;};
		}
		array1.push(document.getElementById("txtProductSequence" + intidx).value);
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
function fnValidateLines(operation){
	var array1= new Array();
	var flag = false;
	var intCount = document.frmAllocationControls.htxtAllocationLines.value;
	for (intidx=0 ; intidx < intCount ; intidx++){
		if(document.getElementById("chkLine"+intidx).checked){
			flag = true;
			if(!fnDoValidateLine(intidx)){return false;};
			if(!fnValidateDynamicScreens(operation, pVerification,  currentMaker, 'lstAllocationLineStatus'+ intidx, "lstLineRecordIndicator"+ intidx, "htxtLineDatabasestatus"+ intidx, "txtLineMaker"+ intidx)){return false;};
		}
		array1.push(document.getElementById("txtLineSequence" + intidx).value);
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
function fnReview(){
	var varYear = document.getElementById('txtYear').value;
	var varAllocationSeq = document.getElementById('txtAllocationSequence').value;
	var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
	var queryString='';
	queryString=queryString+'year='+varYear;
	queryString=queryString+'&allocationSequence='+varAllocationSeq;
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
    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'reviewAllocationControls.html?'+queryString,
	 	 type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	 	 async:false,
	 	 beforeSend: function (){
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
function fnViewApprovedOuc(idx){
	var varYear = document.getElementById('txtYear').value;
	var varAllocationSeq = document.getElementById('txtAllocationSequence').value;
	var varOucSeq = document.getElementById('txtOucSequence'+idx).value;
	var queryString='';
	var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
	queryString=queryString+'year='+varYear;
	queryString=queryString+'&allocationSequence='+varAllocationSeq;
	queryString=queryString+'&oucSequence='+varOucSeq;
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
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'reviewOucAllocationControls.html?'+queryString,
		 	 type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		 	 async:false,
		 	 beforeSend: function (){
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
function fnViewApprovedSbu(idx){
	var varYear = document.getElementById('txtYear').value;
	var varAllocationSeq = document.getElementById('txtAllocationSequence').value;
	var varSbuSeq = document.getElementById('txtSbuSequence'+idx).value;
	var queryString='';
	var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
	queryString=queryString+'year='+varYear;
	queryString=queryString+'&allocationSequence='+varAllocationSeq;
	queryString=queryString+'&sbuSequence='+varSbuSeq;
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
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'reviewSbuAllocationControls.html?'+queryString,
		 	 type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		 	 async:false,
		 	 beforeSend: function (){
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
function fnViewApprovedProduct(idx){
	var varYear = document.getElementById('txtYear').value;
	var varAllocationSeq = document.getElementById('txtAllocationSequence').value;
	var varProdSeq = document.getElementById('txtProductSequence'+idx).value;
	var queryString='';
	var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
	queryString=queryString+'year='+varYear;
	queryString=queryString+'&allocationSequence='+varAllocationSeq;
	queryString=queryString+'&productSequence='+varProdSeq;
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
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'reviewProductAllocationControls.html?'+queryString,
		 	 type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		 	 async:false,
		 	 beforeSend: function (){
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
function fnViewApprovedLine(idx){
	var varYear = document.getElementById('txtYear').value;
	var varAllocationSeq = document.getElementById('txtAllocationSequence').value;
	var varLineSeq = document.getElementById('txtLineSequence'+idx).value;
	var queryString='';
	var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
	queryString=queryString+'year='+varYear;
	queryString=queryString+'&allocationSequence='+varAllocationSeq;
	queryString=queryString+'&lineSequence='+varLineSeq;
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
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'reviewLineAllocationControls.html?'+queryString,
		 	 type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		 	 async:false,
		 	 beforeSend: function (){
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
$(document).ready(function(){
	var cenH=$('#center').parent().height();
	var mvH=0;
	 if($('#divMakerVerifierInner').length>0){
		  mvH=$('#divMakerVerifierInner').height();
		 }
	var dataH1=cenH - (mvH)+"px"; 
	$('#mainDiv').css('height',dataH1);
});

</script>
<div id="mainDiv">
<form  action="post" name="frmAllocationControls" id="frmAllocationControls">
	<input type="hidden" id="popup" name="popup"/>
	
	<input type= "hidden" name="countOfUnauthorizedOuc" value="<%=allocationControlsVb.getCountOfUnauthorizedOuc()%>">
	<input type= "hidden" name="countOfUnauthorizedSbu" value="<%=allocationControlsVb.getCountOfUnauthorizedSbu()%>">
	<input type= "hidden" name="countOfUnauthorizedProd" value="<%=allocationControlsVb.getCountOfUnauthorizedProd()%>">
	<input type= "hidden" name="countOfUnauthorizedLine" value="<%=allocationControlsVb.getCountOfUnauthorizedLine()%>">
	
	<input type= "hidden" name="verificationRequired" id="verificationRequired" value="<%=allocationControlsVb.isVerificationRequired()%>">
	
	<input type="hidden" id="idPreviousActionType" name="previousActionType"/>
	<input type= "hidden" name="htxtAllocationOucs" id="htxtAllocationOucs" value="<%=intOucRecCount == 0 ? 1: intOucRecCount%>">
	<input type="hidden" id="htxtAllocationSbus" name="htxtAllocationSbus" value="<%=intSbuRecCount == 0 ? 1: intSbuRecCount%>">
	<input type="hidden" id="htxtAllocationProducts" name="htxtAllocationProducts" value="<%=intProductRecCount == 0 ? 1: intProductRecCount%>">
	<input type="hidden" id="htxtAllocationLines" name="htxtAllocationLines" value="<%=intLinesRecCount == 0 ? 1: intLinesRecCount%>">
	
	<input type="hidden" id="htxtAllocationDataSets" name="htxtAllocationDataSets" value="<%=allocationDateSetsAC.size()%>">
	
	<input type="hidden" name="OucInternalStatus" id="txtOucInternalStatus" value="<%=allocationOucsVb.getInternalStatus() %>"/>
	<input type="hidden" name="OucCurrentPage" id="txtOucCurrentPage" value="<%=allocationOucsVb.getCurrentPage() %>"/>
	<input type="hidden" name="OucTotalRows" id="txtOucTotalRows" value="<%=allocationOucsVb.getTotalRows() %>"/>	
	
	<input type="hidden" name="ProductInternalStatus" id="txtProductInternalStatus" value="<%=allocationProdcutsVb.getInternalStatus() %>"/>
	<input type="hidden" name="ProductCurrentPage" id="txtProductCurrentPage" value="<%=allocationProdcutsVb.getCurrentPage() %>"/>
	<input type="hidden" name="ProductTotalRows" id="txtProductTotalRows" value="<%=allocationProdcutsVb.getTotalRows() %>"/>	

	<input type="hidden" name="SbuInternalStatus" id="txtSbuInternalStatus" value="<%=allocationSbusVb.getInternalStatus() %>"/>
	<input type="hidden" name="SbuCurrentPage" id="txtSbuCurrentPage" value="<%=allocationSbusVb.getCurrentPage() %>"/>
	<input type="hidden" name="SbuTotalRows" id="txtSbuTotalRows" value="<%=allocationSbusVb.getTotalRows() %>"/>	

	<input type="hidden" name="LineInternalStatus" id="txtLineInternalStatus" value="<%=allocationLinesVb.getInternalStatus() %>"/>
	<input type="hidden" name="LineCurrentPage" id="txtLineCurrentPage" value="<%=allocationLinesVb.getCurrentPage() %>"/>
	<input type="hidden" name="LineTotalRows" id="txtLineTotalRows" value="<%=allocationLinesVb.getTotalRows() %>"/>	

	<input type="hidden" name="dateCreation" value="<%=allocationControlsVb.getDateCreation()%>"/>
	<input type="hidden" name="dateLastModified" value="<%=allocationControlsVb.getDateLastModified()%>"/>
	<input type="hidden" name="maker" value="<%=allocationControlsVb.getMaker()%>"/>
	<input type="hidden" name="verifier" value="<%=allocationControlsVb.getVerifier()%>"/>
	<input type="hidden" id="txtActionType" value="<%= actionType%>"/>
	<input type="hidden" id="txtSeverity" value="<%= strSeverity%>"/>
	<input type="hidden" name="csrfPreventionSalt" id="txtCsrfPreventionSalt" value="<c:out value='${csrfPreventionSalt}'/>"/>
	
<table border="0"  id="tableID"  width="100%" cellpadding="0" cellspacing="1">
	<tr>
		<td nowrap><message:message code="recordIndicator" /></td>
		<td>
	       <select class="chosen-select"  name="recordIndicator" id="lstRecordIndicator" style="width:328px;">
	       <option value="-1"><message:message code="select" /></option>
	       <% for (NumSubTabVb numSubTabVb : recordIAC){
				if (allocationControlsVb.getRecordIndicator()== numSubTabVb.getNumSubTab()){%>
					<option Selected value = "<%=numSubTabVb.getNumSubTab()%>" >  <%=numSubTabVb.getDescription().trim()%></option>
				<%}else{%>
					<option value = "<%=numSubTabVb.getNumSubTab()%>" >  <%=numSubTabVb.getDescription().trim()%></option>
				<%}}%>
				</select>
		</td>
	</tr>
	<tr>
		<td id="tdID" nowrap><message:message code="status" /></td>
		<td id="tdID">
				<select class="chosen-select"  name="allocationControlStatus" id="lstAllocationControlStatus" style="width:328px;">
				<option value="-1"><message:message code="select" /></option>
				<% for (NumSubTabVb numSubTabVb : statusAC){
					if (allocationControlsVb.getAllocationControlStatus()== numSubTabVb.getNumSubTab()){%>
						<option Selected value = "<%=numSubTabVb.getNumSubTab()%>" >  <%=numSubTabVb.getDescription().trim()%></option>
					<%}else{%>
						<option value = "<%=numSubTabVb.getNumSubTab()%>" >  <%=numSubTabVb.getDescription().trim()%></option>
					<%}}%>
				</select>
		</td>
	</tr>
	<tr>
		<td nowrap id="tdID"><message:message code="year" />&nbsp;<span style="color:red;">*</span></td>
		<td id="tdID">
			<input type="text" style="width: 320px; text-align: right;" autocomplete="off" size="25" 
			 onkeypress="return blockNonNumbers(this, event, false, false);" onKeyUp="blockNonNumbers(this, event, false, false);"  
			maxlength="4" value="<%= allocationControlsVb.getYear()%>" id="txtYear" name="year" class=" x-form-text x-form-field">
		</td>
		<td nowrap id="tdID"><message:message code="sequence" />&nbsp;<span style="color:red;">*</span></td>
		<td id="tdID">
			<input type="text" style="width: 320px; text-align: right;" autocomplete="off" size="25" 
			 onkeypress="return blockNonNumbers(this, event, false, false);" onKeyUp="blockNonNumbers(this, event, false, false);"  
			maxlength="12" value="<%= allocationControlsVb.getAllocationSequence()%>" id="txtAllocationSequence" name="allocationSequence" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>
		<td nowrap id="tdID"><message:message code="description" /></td>
		 <td id="tdID">
			<input type="text" style="width: 320px;" autocomplete="off" size="25" 
			maxlength="40" value="<%=allocationControlsVb.getAllocationDescription()%>" id="txtAllocationDescription" name="allocationDescription" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>
		<td id="tdID" nowrap><message:message code="allocationType" /></td>
		<td id="tdID">
				<select class="chosen-select"  name="allocationType" id="lstAllocationType" style="width:328px;">
				<option value="-1"><message:message code="select" /></option>
				<% for (NumSubTabVb numSubTabVb : allocationTypeAC){
					if (allocationControlsVb.getAllocationType()== numSubTabVb.getNumSubTab()){%>
						<option Selected value = "<%=numSubTabVb.getNumSubTab()%>" >  <%=numSubTabVb.getDescription().trim()%></option>
					<%}else{%>
						<option value = "<%=numSubTabVb.getNumSubTab()%>" >  <%=numSubTabVb.getDescription().trim()%></option>
					<%}}%>
				</select>
		</td>
		<td id="tdID" nowrap><message:message code="allocationFrequency" /></td>
		<td id="tdID">
				<select class="chosen-select"  name="allocationFrequency" id="lstAllocationFrequency" style="width:328px;">
				<option value="-1"><message:message code="select" /></option>
				<% for (AlphaSubTabVb alphaSubTabVb : allocationFreqAC){
					if (allocationControlsVb.getAllocationFrequency().equalsIgnoreCase(alphaSubTabVb.getAlphaSubTab())){%>
						<option Selected value = "<%=alphaSubTabVb.getAlphaSubTab()%>" >  <%=alphaSubTabVb.getDescription().trim()%></option>
					<%}else{%>
						<option value = "<%=alphaSubTabVb.getAlphaSubTab()%>" >  <%=alphaSubTabVb.getDescription().trim()%></option>
					<%}}%>
				</select>
		</td>
	</tr>
	<tr>
		<td nowrap id="tdID"><message:message code="allocationPercentage" /></td>
		<td id="tdID" colspan="2">
			<input type="text" style="width: 320px;text-align: right;" autocomplete="off" 
			size="25"  onfocus="replaceingComma(event);" onKeyPress="return blockNonNumbers(this, event, true, false);replaceingComma(event);" 
			onBlur="extractNumber(this,3,5,false);fnAddComma(this, 5); " onKeyUp="extractNumber(this,3,5,false);"
			maxlength="9" value="<%= allocationControlsVb.getAllocationPercentage()%>" id="txtAllocationPercentage" 
			name="allocationPercentage" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>
		<td id="tdID" nowrap><message:message code="startMonth" /></td>
		<td id="tdID">
				<select class="chosen-select"  name="startMonth" id="lstStartMonth" style="width:328px;">
				<option value="-1"><message:message code="select" /></option>
				<% for (AlphaSubTabVb alphaSubTabVb : monthAC){
					if (allocationControlsVb.getStartMonth().equalsIgnoreCase(alphaSubTabVb.getAlphaSubTab())){%>
						<option Selected value = "<%=alphaSubTabVb.getAlphaSubTab()%>" >  <%=alphaSubTabVb.getDescription().trim()%></option>
					<%}else{%>
						<option value = "<%=alphaSubTabVb.getAlphaSubTab()%>" >  <%=alphaSubTabVb.getDescription().trim()%></option>
					<%}}%>
				</select>
		</td>
		<td id="tdID" nowrap><message:message code="endMonth" /></td>
		<td id="tdID">
				<select class="chosen-select"  name="endMonth" id="lstEndMonth" style="width:328px;">
				<option value="-1"><message:message code="select" /></option>
				<% for (AlphaSubTabVb alphaSubTabVb : monthAC){
					if (allocationControlsVb.getEndMonth().equalsIgnoreCase(alphaSubTabVb.getAlphaSubTab())){%>
						<option Selected value = "<%=alphaSubTabVb.getAlphaSubTab()%>" >  <%=alphaSubTabVb.getDescription().trim()%></option>
					<%}else{%>
						<option value = "<%=alphaSubTabVb.getAlphaSubTab()%>" >  <%=alphaSubTabVb.getDescription().trim()%></option>
					<%}}%>
				</select>
		</td>
	</tr>
	<tr>
		<td nowrap id="tdID"><message:message code="recoveryOUC" /></td>
		<td id="tdID">
			<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="recoveryOuc" style="width: 320px;text-transform: uppercase"" 
			maxlength="10" id="txtRecoveryOuc" value="<%=allocationControlsVb.getRecoveryOuc()%>" 
			onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);"  onBlur="fnEnterAlphaNumber(event, this);fnClearRecoveryOuc()">
			<img src="images/nav_screen_23.png" id="imgRecoveryOuc" class="magimg" 
			onclick="fnVisionOucLocal1('txtRecoveryOuc','txtRecoveryOucDesc','','<message:message code='recoveryOUC'/>')"/>
		</td>
		<td nowrap id="tdID"><message:message code="description" /></td>
		 <td id="tdID">
			<input type="text" style="width: 320px;" autocomplete="off" size="25"  
			maxlength="45"  value="<%=allocationControlsVb.getRecoveryOucDesc()!=null?allocationControlsVb.getRecoveryOucDesc():""%>" readonly="readonly" id="txtRecoveryOucDesc" name="recoveryOucDesc" 
			class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>
		<td id="tdID" nowrap><message:message code="recoverySBU" /></td>
		<td id="tdID">
				<select class="chosen-select"  name="recoveryVisionSbu" id="lstRecoveryVisionSbu" style="width:328px;">
				<option value="-1"><message:message code="select" /></option>
				<% for (AlphaSubTabVb alphaSubTabVb : visionSbuAC){
					if (allocationControlsVb.getRecoveryVisionSbu().equalsIgnoreCase(alphaSubTabVb.getAlphaSubTab())){%>
						<option Selected value = "<%=alphaSubTabVb.getAlphaSubTab()%>" >  <%=alphaSubTabVb.getDescription().trim()%></option>
					<%}else{%>
						<option value = "<%=alphaSubTabVb.getAlphaSubTab()%>" >  <%=alphaSubTabVb.getDescription().trim()%></option>
					<%}}%>
				</select>
		</td>
	</tr>
	<tr>
		<td nowrap id="tdID"><message:message code="recoveryProduct"/></td>
		<td id="tdID">
			  <input type="text" style="width: 320px;text-transform: uppercase" autocomplete="off" size="25" 
			  onblur=" fnEnterAlphaNumber(event, this);fnClearRecoveryProduct()" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
			  maxlength="8" value="<%=allocationControlsVb.getRecoveryProduct()%>" id="txtRecoveryProduct" name="recoveryProduct" class=" x-form-text x-form-field">
			  <img src="images/nav_screen_23.png" class="magimg" onclick="fnProducts('txtRecoveryProduct','txtRecoveryProductDesc','<message:message code='recoveryProduct' />',0)"/>
		</td>
		<td nowrap id="tdID"><message:message code="description" /></td>
		 <td id="tdID">
			<input type="text"  style="width: 320px;" autocomplete="off" size="25" 
			maxlength="45" readonly="readonly" value="<%=allocationControlsVb.getRecoveryProductDesc()!=null?allocationControlsVb.getRecoveryProductDesc():""%>" id="txtRecoveryProductDesc" name="recoveryProductDesc" 
			class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>
		<td nowrap id="tdID"><message:message code="recoveryMRLLine" /></td>
		 <td id="tdID">
			<input type="text" onblur=" fnEnterAlphaNumber(event, this);fnClearRecoveryMRLLine()" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
			style="width: 320px;text-transform: uppercase" autocomplete="off" maxlength="7" size="20" 
			class=" x-form-text x-form-field" value="<%=allocationControlsVb.getRecoveryMrlLine()%>" id="txtRecoveryMrlLine" name="recoveryMrlLine">
			<img src="images/nav_screen_23.png" class="magimg" onclick="fnMrl('txtRecoveryMrlLine','txtRecoveryMrlLineDesc','<message:message code='recoveryMRLLine' />',0)"/>
		</td>
		<td nowrap id="tdID"><message:message code="description" /></td>
		 <td id="tdID">
			<input type="text"  style="width: 320px;" autocomplete="off" size="25" 
			maxlength="45" readonly="readonly" value="<%=allocationControlsVb.getRecoveryMrlLineDesc()!=null?allocationControlsVb.getRecoveryMrlLineDesc():""%>" id="txtRecoveryMrlLineDesc" name="recoveryMrlLineDesc" 
			class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>
		<td nowrap id="tdID"><message:message code="receiverMRLLine" /></td>
		 <td id="tdID">
			<input type="text" onblur=" fnEnterAlphaNumber(event, this);fnClearReceiverMRLLine()" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
			style="width: 320px;text-transform: uppercase" autocomplete="off" maxlength="7" size="20" 
			class=" x-form-text x-form-field" value="<%=allocationControlsVb.getReceiverMrlLine()%>" id="txtReceiverMrlLine" name="receiverMrlLine">
			<img src="images/nav_screen_23.png" class="magimg" onclick="fnMrl('txtReceiverMrlLine','txtReceiverMrlLineDesc','<message:message code='receiverMRLLine' />',0)"/>
		</td>
		<td nowrap id="tdID"><message:message code="description" /></td>
		 <td id="tdID">
			<input type="text"  style="width: 320px;" autocomplete="off" size="25" 
			maxlength="45" readonly="readonly" value="<%=allocationControlsVb.getReceiverMrlLineDesc()!=null?allocationControlsVb.getReceiverMrlLineDesc():""%>" id="txtReceiverMrlLineDesc" name="receiverMrlLineDesc" 
			class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>
		<td id="tdID" nowrap><message:message code="balType" /></td>
		<td id="tdID">
				<select class="chosen-select"  name="balType" id="lstBalType" style="width:328px;">
				<option value="-1"><message:message code="select" /></option>
				<% for (NumSubTabVb numSubTabVb : balTypeAC){
					if (allocationControlsVb.getBalType()== numSubTabVb.getNumSubTab()){%>
						<option Selected value = "<%=numSubTabVb.getNumSubTab()%>" >  <%=numSubTabVb.getDescription().trim()%></option>
					<%}else{%>
						<option value = "<%=numSubTabVb.getNumSubTab()%>" >  <%=numSubTabVb.getDescription().trim()%></option>
				<%}}%>
				</select>
		</td>
		<td id="tdID"><message:message code="legalVehicle" /></td>
		<td id="tdID">
			<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="legalVehicle" style="width: 320px;text-align: left;text-transform: uppercase"
			maxlength="5" id="txtLegalVehicle" value="<%=allocationControlsVb.getLegalVehicle()%>" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
			>
			<img src="images/nav_screen_23.png" class='magimg' id='imgLegalVehicle' onclick="fnLegalVehicle('txtLegalVehicle', '', '<message:message code='legalVehicle' />')"/>				
		</td>
	</tr>
	<tr>
		<td nowrap id="tdID"><message:message code="allocationReference" /></td>
		 <td id="tdID">
			<input type="text"  style="width: 320px;" autocomplete="off" size="25" 
			maxlength="12" value="<%=allocationControlsVb.getAllocationReference()%>" id="txtAllocationReference" name="allocationReference" 
			class=" x-form-text x-form-field">
		</td>
		<td id="tdID"><message:message code="MGTReference" /></td>
		<td id="tdID">
			<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="mgtReference" style="width: 320px;text-align: left;"
			maxlength="8" id="txtMgtReference" value="<%=allocationControlsVb.getMgtReference()%>" onkeypress="return blockNonNumbers(this, event, false, false);" 
			onBlur="fnOnlyInt(event, this);">
			<img src="images/nav_screen_23.png" class='magimg' id='imgLegalVehicle' onclick="fnMgtReferenceLocal('txtMgtReference', '<message:message code='MGTReference' />')"/>				
		</td>
	</tr>
	<tr>
		<td id="tdID"><message:message code="keyId" /></td>
		<td id="tdID">
			<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="keyId" style="width: 320px;text-align: right;"
			maxlength="12" id="txtKeyId" value="<%=allocationControlsVb.getKeyId()%>" onkeypress="return blockNonNumbers(this, event, false, false);" 
			onBlur="fnOnlyInt(event, this);">
			<img src="images/plusminus2.gif" style="width: 20px !important; height: 20px !important;" id="imgKeyId" class="magimg" onclick="fnKeyIdAddMod()" />
		</td>
		<td id="tdID" nowrap><message:message code="allocationMethod" /></td>
		<td id="tdID">
				<select class="chosen-select"  name="allocationMethod" id="lstAllocationMethod" style="width:328px;">
				<option value="-1"><message:message code="select" /></option>
				<% for (AlphaSubTabVb alphaSubTabVb : allocationMethodAC){
					if (allocationControlsVb.getAllocationMethod().equalsIgnoreCase(alphaSubTabVb.getAlphaSubTab())){%>
						<option Selected value = "<%=alphaSubTabVb.getAlphaSubTab()%>" >  <%=alphaSubTabVb.getDescription().trim()%></option>
					<%}else{%>
						<option value = "<%=alphaSubTabVb.getAlphaSubTab()%>" >  <%=alphaSubTabVb.getDescription().trim()%></option>
					<%}}%>
				</select>
				<img src="images/plusminus2.gif" style="margin-top: -20px;width: 20px !important; height: 20px !important;" id="imgKeyId" class="magimg" onclick="fnAllocaitonMehod()" />
		</td>
	</tr>
</table>
<br/>
<div id="hrcol"></div>
<table width="70%" border="0">
  <tr>
    <td width="1%"  id="tdID">&nbsp;</td>
    <td width="20%" id="tdID" colspan="4" style="font-size: 13px; font-weight: bold;color: #29ABE1 !important"><message:message code="dataSource"/></td>
  </tr>
  <tr>
  <%int Count=1; for(AlphaSubTabVb alphaSubTabVb : allocationDateSetsAC){%>
	<td width="1%"  id="tdID">&nbsp;</td>
	<td width="10%"  id="tdID"><%=alphaSubTabVb.getDescription().trim()%></td>
	<td ><input class="checkbox" type="checkbox" name="checkDataSource<%=Count%>" id="checkDataSource<%=Count%>">
		 <input type="hidden" name="lstDataSource<%=Count%>" id="lstDataSource<%=Count%>" value ="<%=alphaSubTabVb.getAlphaSubTab() %>">
		 <input type="hidden" name="lstRecordIndicator<%=Count%>" id="lstRecordIndicator<%=Count%>" value = "-1">
	</td>
	<%if(Count%4==0 && Count != allocationDateSetsAC.size()){%></TR><TR><%}Count++;}
		  if(allocationControlsVb.getAllocationDatSetList().size()>0 && allocationControlsVb.getAllocationDatSetList() != null){
			for (AllocationDataSetsVb allocationDataSetsVb : allocationControlsVb.getAllocationDatSetList()){
				int intidx = 1;
				for (AlphaSubTabVb alphaSubTabV : allocationDateSetsAC){
					if(allocationDataSetsVb.getDataSource().equals(alphaSubTabV.getAlphaSubTab())){%>
					<script>
						document.getElementById("checkDataSource"+<%=intidx%>).checked = true;
						document.getElementById("lstDataSource"+<%=intidx%>).value = '<%=allocationDataSetsVb.getDataSource()%>';
						document.getElementById("lstRecordIndicator"+<%=intidx%>).value = '<%=allocationDataSetsVb.getRecordIndicator()%>';
					</script>
					<%}else{%>
					<script>
						document.getElementById("lstDataSource"+<%=intidx%>).value = '<%=alphaSubTabV.getAlphaSubTab()%>';
					</script>
					<%}
					intidx++;
				}
			}
  }%>	
<tr>
</table>
<br/>
<div id="tabs1" style="display:none; height: auto;">
	<div id="oucsFunction" class="x-hide-display" style="height:auto;">
		<%@include file="AllocationOucs.jsp"%>
	</div>
	<div id="sbusFunction" class="x-hide-display" style="height:auto;">
		<%@include file="AllocationSbus.jsp"%>
	</div>
	<div id="produtsFunction" class="x-hide-display" style="height:auto;">
		<%@include file="AllocationProducts.jsp"%>
	</div>
	<div id="mrlFunction" class="x-hide-display" style="height:auto;">
		<%@include file="AllocationLines.jsp"%>
	</div>
</div>

</form>
</div>
<%if (actionType.equals("Clear") != true && (strSeverity == "S" || strSeverity == "")) {%>
 	<div id="divMakerVerifier1">
 		<div id="divMakerVerifierInner">
	  		<table border="0"  cellpadding="0" cellspacing="0"  id="makerTable1" width="98%">
					<tr style="background-color: #C9D8EB;">
						<td nowrap width="43.3%" style="padding-left:10px;padding-top:3px;padding-bottom:3px;">
							<b><message:message code="maker"/>&nbsp;&nbsp;&nbsp;:&nbsp;&nbsp;</b>
							<% if (allocationControlsVb.getMaker() != 0){%> <%=allocationControlsVb.getMaker()%> 
							<input type="hidden" name="htxtmainverifier" value="<%=allocationControlsVb.getMaker()%>"/><%}%>					
						</td>
						<td nowrap width="33.3%" style="padding-top:3px;padding-bottom:3px;">
							<b><message:message code="name"/>&nbsp;:&nbsp;&nbsp;</b>
							<% if (allocationControlsVb.getMaker() != 0){%> <%=allocationControlsVb.getMakerName()%> <%}%>
							<input type="hidden" name="makerName" value="<%=allocationControlsVb.getMakerName()%>"/>
						</td>
						<td nowrap style="float: right;padding-top:3px;padding-bottom:3px; padding-right: 10px;">
							<div style="width:190px;text-align: left;">
								<b><message:message code="dateCreated"/>&nbsp;&nbsp;:&nbsp;&nbsp;</b>
								<%=allocationControlsVb.getDateCreation()%>
								<input type="hidden" name="dateCreation" value="<%=allocationControlsVb.getDateCreation()%>"/>
							</div>
						</td>
					</tr>
			</table>
			<table border="0"  cellpadding="0" cellspacing="0"  id="makerTable1" width="98%">
					<tr style="background-color: #C9D8EB;">
					<td nowrap width="43.3%" style="padding-left:10px;padding-top:3px;padding-bottom:3px;">
						<b><message:message code="verifier" />&nbsp;:&nbsp;&nbsp;</b>
						<%if (allocationControlsVb.getVerifier() != 0){%> <%=allocationControlsVb.getVerifier()%> 
						<input type="hidden" name="htxtmainverifier" value="<%=allocationControlsVb.getVerifier()%>"/><%}%>					
					</td>
					<td nowrap width="33.3%" style="padding-top:3px;padding-bottom:3px;">
						<b><message:message code="name" />&nbsp;:&nbsp;&nbsp;</b>
						<% if (allocationControlsVb.getVerifier() != 0){%> <%=allocationControlsVb.getVerifierName()%> <%}%>
						<input type="hidden" name="verifierName" value="<%=allocationControlsVb.getVerifierName()%>"/>
					</td>
					<td nowrap style="float: right;padding-top:3px;padding-bottom:3px; padding-right: 10px;">
						<div style="width:190px;text-align: left;">
							<b><message:message code="dateModified" />&nbsp;:&nbsp;&nbsp;</b>
							<%=allocationControlsVb.getDateLastModified()%>
							<input type="hidden" name="dateLastModified" value="<%=allocationControlsVb.getDateLastModified()%>"/>
						</div>
					</td>
					</tr>
			</table>
	</div>
	</div>
<%}%>

<% if(!"Clear".equalsIgnoreCase(actionType) && !"Add".equalsIgnoreCase(actionType)){%>
  <script type="text/javascript">
	disableKeyFields(true);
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
		<span class="wowwindow-title"><message:message code="allocationControl" />&nbsp;&nbsp; <message:message code="query" /></span>
	</div>
	<div class="slidingDiv" style="display: block;background-color:#000;height:500px;width:560px;">
	</div>
</div>
<div id="fadecontent" class="black_overlaycontent"></div>
<div id="lightcontentSelection" class="white_overlaycontentreviewselection" style="width:43%;border:3px solid #34549A !important;">
	<div class="wowwindow-controlbar">
		<div onclick="lightclosereview();" title="<message:message code="clickToClose"/>"
			style="cursor: pointer; background-position: 0px 0px !important; margin-top: 5px;"
			class="x-tool x-tool-toggle x-tool-collapse-west"></div>
		<span class="wowwindow-title"></span>
	</div>
	<div class="slidingDivSelection"
		style="display: block; background-color: #000; height: 500px; width: 560px; border-bottom-width: 3px !important;">
	</div>
</div>
<div id="fadecontentSelection" class="black_overlaycontentselection"></div>

<script>
<%if (queryPopupLength>2) { %>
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
<%}%>

hideProgressBar();
document.getElementById('idPreviousActionType').value = actionType;
</script>

<style type="text/css">

ul.x-tab-strip-top{
	background-image:none !important;
	background-color:#FFFFFF !important;
	border-bottom:0px solid #8db2e3;
}
.x-tab-panel-header{
	border:none !important;
}
.bgWhite{
	background:#fff;
	height:100%;
	overflow:auto;
}
#tab3{
	width:100% !important;
}
#tab3 > .x-panel-bwrap > .x-panel-body {
	width:100% !important;
	
}
#tab3 > .x-panel-bwrap{
	border:1px solid #8db2e3;
}
#tab1 > .x-panel-bwrap > .x-panel-body {
	width:100% !important;
	overflow: hidden;
}
#tab2 > .x-panel-bwrap > .x-panel-body {
	width:100% !important;
	overflow: hidden;
}
#tab4{
	width:100% !important;
}
#tab4 > .x-panel-bwrap > .x-panel-body {
	width:100% !important;
	/* overflow: auto; */
}
#tab4 > .x-panel-bwrap{
	border:1px solid #8db2e3;
}
.ext-el-mask{
	background-color:transparent;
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