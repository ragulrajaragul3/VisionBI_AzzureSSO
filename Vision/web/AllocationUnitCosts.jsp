<%@page import="com.vision.util.Constants"%>
<%@page import="com.vision.vb.AllocationUnitCostChangesVb"%>
<%@page import="com.vision.vb.AllocationUnitCostsVb"%>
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
  	int intUcChngRecCount = 0;
  	int Ctr =0;
  	String strVerifierName    = "";
	ExceptionCode exceptionCode = null;
	HttpSession httpses = request.getSession();
	int queryPopupLength = -1;
	AllocationUnitCostsVb allocationUnitCostsVb = new AllocationUnitCostsVb();
	AllocationUnitCostChangesVb allocationUnitCostChangesVb = new AllocationUnitCostChangesVb();
	
	ArrayList<NumSubTabVb> statusAC = null;
	ArrayList<NumSubTabVb> recordIAC = null;
	ArrayList<AlphaSubTabVb> visionSbuAC = null;
	ArrayList<AlphaSubTabVb> monthAC = null;
	ArrayList<AlphaSubTabVb> dateSourceAC = null;
	ArrayList<AllocationUnitCostChangesVb> allocationUcChanges = null;
	if("Clear".equalsIgnoreCase(actionType)){
		allocationUnitCostChangesVb = new AllocationUnitCostChangesVb();
		allocationUcChanges = new ArrayList();
		allocationUcChanges.add(allocationUnitCostChangesVb);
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
		List tempList = (ArrayList)exceptionCode.getResponse();;
		allocationUnitCostsVb = (AllocationUnitCostsVb)exceptionCode.getOtherInfo();
		allocationUcChanges = (ArrayList)tempList.get(0);
	}
	if(request.getAttribute("ExceptionCode") != null){
		exceptionCode = (ExceptionCode)request.getAttribute("ExceptionCode");
		actionType = exceptionCode.getActionType();
		allocationUnitCostsVb = (AllocationUnitCostsVb)exceptionCode.getOtherInfo();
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
		
		allocationUcChanges = (ArrayList)list.get(0);
		
		intUcChngRecCount = allocationUcChanges.size();
		
		allocationUnitCostChangesVb = allocationUnitCostsVb.getUnitCostChangesList().get(0);
	}
	int pageSize = 50;
	int intDisplaySize = 50;
	AllocationUnitCostChangesVb tmpAllocationUnitCostChangesVb = new AllocationUnitCostChangesVb();
	if(allocationUcChanges != null && allocationUcChanges.size() > 0){
		tmpAllocationUnitCostChangesVb = allocationUcChanges.get(0);
	}
	long ucChangesTotalRows = tmpAllocationUnitCostChangesVb.getTotalRows();
	int ucChangesIndex = (tmpAllocationUnitCostChangesVb.getCurrentPage()==0 ? 1: tmpAllocationUnitCostChangesVb.getCurrentPage());
	
	int ucChngPgnDisplayMsg = (((ucChangesIndex - 1) * pageSize) + 1);
	long ucChngPgnDisplayMsgTot = ((ucChangesIndex * pageSize) > ucChangesTotalRows ? ucChangesTotalRows : (ucChangesIndex * pageSize));
	long ucChngRowsCount = tmpAllocationUnitCostChangesVb.getTotalRows();
		

	%>
<script>
$( "#lightcontentSelection" ).draggable({ handle: ".wowwindow-controlbar" });
var minYear = 1900;
var maxYear = 2100;
var ajx_req1;
var intInitIndexUcChng = <%if(allocationUcChanges.size()<=0){%>0<%}else{%><%=allocationUcChanges.size() > intDisplaySize ? intDisplaySize : allocationUcChanges.size() %><%}%>;
function disableKeyFieldsUc(booleanValue){
	document.getElementById("lstUcRecordIndicator").disabled = booleanValue;
	document.getElementById("txtUcYear").disabled = booleanValue;
	document.getElementById("txtUCAllocationSequence").disabled = booleanValue;
	for( i=0;i < intInitIndexUcChng; i++){
		document.getElementById("lstUcChngDataSource"+i).disabled = booleanValue;
		document.getElementById("lstStartMonth"+i).disabled = booleanValue;
		document.getElementById("lstUcChngRecordIndicator"+i).disabled = booleanValue;
	}
}
function enableFormItemsUc(booleanValue){
	var limit = document.frmAllocationUnitCost.elements.length;
	for (i=0;i<limit;i++) {
		document.frmAllocationUnitCost.elements[i].disabled = booleanValue;
	}
	var intCount = document.getElementById("htxtAllocationUcChng").value;
	for (intidx=0 ; intidx < intCount; intidx++){
/* 		changeAddImageUcChng(intidx);
 */	}
}
var UnitCostTabs;
$(document).ready(function() {
	UnitCostTabs = new Ext.TabPanel({
	        renderTo: 'unitCostTable',
	        width:'100%',
	        activeTab: 0,
	        margin:'10 0 0 10',
	        frame:true,
	        defaults:{autoHeight: true},
	        items:[
	            {contentEl:'UCFunction', title: '<message:message code="allocationUnitCost" javaScriptEscape="true" />',id:'varTab1'},
	            {contentEl:'UCChngFunction', title: '<message:message code="allocationUnitCostChanges" javaScriptEscape="true" />',id:'varTab2'},
	        ]
	    });
		 document.getElementById('unitCostTable').style.display='block';

		 UnitCostTabs.getItem('varTab2').on('activate', function(){
			 	if(document.getElementById('gridTableUCChng_wrapper')){
				 	if(document.getElementById('gridTableUCChng_wrapper').length=="0"){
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
		gridID="gridTableUCChng";
		var tabGH=$('#UCChngFunction > #tableID').height();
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
	                  { width: "3%"  },
	  	              { width: "12%"  },
	  	              { width: "12%" },
	  	              { width: "15%" },
	  	              { width: "12%" },
	  	              { width: "10%" },
	  	              { width: "14%" },
	  	              { width: "6%"  },
	  	              { width: "6%"  },
	  	              { width: "8%"  }
	              ]
		});
	}
}	
function fnVarSubmitForm(act){
	disableKeyFieldsUc(false);
	enableFormItemsUc(false);
	showProgressBar();
	var mydata = $("#frmAllocationUnitCost").serialize();
	fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({
		type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		url: act,
		data: mydata,
		success: function(response, textStatus, xhr) {
			$('#lightcontentSelection').html(response);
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
         error: function(xhr, textStatus, errorThrown) {
 	 		$('#lightcontentSelection').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound" javaScriptEscape="true" /></p>');
         }
     });
}
function fnSave(){
	if(fnUcValidate('Modify')){
		if(document.getElementById("lstUcRecordIndicator").value == "-1")
			document.getElementById("varNewRecord").value = true;
		fnVarSubmitForm("modifyAllocationUc.html");
	}
}
function fnUcDelete(){
	if(fnUcValidate('Delete')){
		fnVarSubmitForm("deleteAllocationUc.html");
	}
}
var dbUcStatus = "<%=allocationUnitCostsVb.getUnitCostStatus()%>"; 
function fnUcValidate(operation){
	if(operation == "Modify"){
		if(!stringHasValue(document.getElementById('txtUcCharge').value)){
			showAlert("<message:message code='ucCharge' javaScriptEscape='true' />", "<message:message code='alertUCCharge' javaScriptEscape='true' />", 'error', 'txtUcCharge');		
			return false;
		}
		if(!stringHasValue(document.getElementById('txtUcCurrency').value)){
			showAlert("<message:message code='ucCurrency' javaScriptEscape='true' />", "<message:message code='alertUCCurrency' javaScriptEscape='true' />", 'error', 'txtUcCurrency');		
			return false;
		}
		if($('#lstUnitCostStatus').val() == "-1"){
			$('#lstUnitCostStatus').val(0);
		}
		if(dbUcStatus == 9 && document.getElementById('lstUnitCostStatus').value == 9){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertCannotmodifyadeletedrecord' javaScriptEscape='true' />", 'error', 'lstUnitCostStatus');
			return false;
		}
		if(document.getElementById('lstUcRecordIndicator').value == 3){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertDeletePendingrecordscannotbemodified' javaScriptEscape='true' />", 'error', 'lstUnitCostStatus');		
			return false;
		}
		if(document.getElementById('lstUnitCostStatus').value == 9){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertDeleteStatuscannotbesetthroughModifyoption' javaScriptEscape='true' />", 'error', 'lstUnitCostStatus');
			return false;
		}
		if ((!(dbUcStatus == 0)) && (!(document.getElementById('lstUnitCostStatus').value == 0))){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertModifyallowedonlyforActiveRecord' javaScriptEscape='true' />", 'error', 'lstUnitCostStatus');
			return false;
		}
		if(document.getElementById('lstUcRecordIndicator').selectedItem && document.getElementById('lstUcRecordIndicator').value == 2 
				&& document.getElementById('lstUnitCostStatus').selectedItem && (document.getElementById('lstUnitCostStatus').value == 1 
						|| document.getElementById('lstUnitCostStatus').value == 9 || document.getElementById('lstUnitCostStatus').value == 2)){
			document.getElementById('lstUnitCostStatus').focus();
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertOnlyactiverecordisallowedforAddPending' javaScriptEscape='true' />", 'error', 'lstUnitCostStatus');
			return false;
		}
		if(document.getElementById('lstUcRecordIndicator').value == 2 && document.getElementById('lstUnitCostStatus').value !=0){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertOnlyactiverecordisallowedforAddPending' javaScriptEscape='true' />", 'error', 'lstUnitCostStatus');
			return false;
		}
		if(document.getElementById('lstUcRecordIndicator').selectedItem && document.getElementById('lstUcRecordIndicator').value == -1 
				&& document.getElementById('lstUnitCostStatus').value != 0){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertAdditionofonlyactiverecordisallowed' javaScriptEscape='true' />", 'error', 'lstUnitCostStatus');		
			return false;
		}
	}else if(operation == "Delete"){
		if (dbUcStatus == 9){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertRecordhasalreadybeendeleted' javaScriptEscape='true' />", 'error', 'lstUnitCostStatus');			
			return false;
		}
	}
	if(!fnValidateUcChng(operation)){
		return false;
	}
	return true;
}
function fnValidateUcChng(operation){
	var array1= new Array();
	var flag = false;
	var intCount = document.frmAllocationUnitCost.htxtAllocationUcChng.value;
	for (intidx=0 ; intidx < intCount ; intidx++){
		if(document.getElementById("chkUCChng"+intidx).checked){
			flag = true;
			flagChild = true;
			if(!fnDoValidateUcChng(intidx)){return false;};
			if(!fnValidateDynamicScreens(operation, pVerification,  currentMaker, "lstAllocationUcChngStatus"+ intidx, "lstUcChngRecordIndicator"+ intidx, "htxtUcChngDatabasestatus"+ intidx, "txtUcChngMaker"+ intidx)){return false;}
		}
	}
	return true;
}
function fnViewApprovedUcChng(idx){
	var varYear = document.getElementById('txtUcChngYear').value;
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
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'reviewAllocationUcChng.html?'+queryString,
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
function fnCurrencyLocal(indx){
    $('#lightcontentreview').css('z-index','1010');
	$('#lightcontentreview').css('left','30%');
	$('#lightcontentreview').css('top','10%');
	fnCurrency('txtUcCurrency', '', '<message:message code='ucCurrency' />');
}
</script>
<div class="wowwindow-controlbar">
	<div class="close" title="<message:message code="clickToClose"/>" style="cursor:pointer;margin-top:5px;" onClick="fnClose();"></div>
	<div class="wowwindow-title"><th class="ui-state-default" nowrap><message:message code="allocationUnitCost"/></th></div>
 </div>
<div class="slidingDivSelection" style="display: block;width: 100%;height: 100%;position: 5px;overflow: auto;border:0px !important;">
 <div id="innerDiv">
   <form action="post" name="frmAllocationUnitCost" id="frmAllocationUnitCost">
	 <input type="hidden" id="popup" name="popup"/>
	 <input type="hidden" id="varNewRecord" name="newRecord" value="<%=allocationUnitCostsVb.isNewRecord()%>"/>	
	 <input type="hidden" id="varIdPreviousActionType" name="previousActionType"/>
	 <input type="hidden" id="htxtAllocationUcChng" name="htxtAllocationUcChng" value="<%=intUcChngRecCount == 0 ? 1: intUcChngRecCount%>">
	
	 <input type="hidden" name="UcChngInternalStatus" id="txtUcChngInternalStatus" value="<%=allocationUnitCostChangesVb.getInternalStatus() %>"/>
	 <input type="hidden" name="UcChngCurrentPage" id="txtUcChngCurrentPage" value="<%=allocationUnitCostChangesVb.getCurrentPage() %>"/>
	 <input type="hidden" name="UcChngTotalRows" id="txtUcChngTotalRows" value="<%=allocationUnitCostChangesVb.getTotalRows() %>"/>	

	 <input type="hidden" name="year" id="txtUcChngYear" value="<%=allocationUnitCostsVb.getYear() %>"/>
	 <input type="hidden" name="allocationSequence" id="txtUCAllocationSequence" value="<%=allocationUnitCostsVb.getAllocationSequence() %>"/>	

  <div id="unitCostTable" style="display:none;">
	<div id="UCFunction" class="x-hide-display">
		<table border="0"  id="tableID"  width="100%" cellpadding="0" style="height:auto;padding-bottom:10px !important;">
	 	  <tbody>
			<tr>
				<td nowrap><message:message code="recordIndicator" /></td>
				<td>
			       <select class="chosen-select" name="recordIndicator" id="lstUcRecordIndicator" style="width:157px;">
			         <option value="-1"><message:message code="select" /></option>
			       		<% for (NumSubTabVb numSubTabVb :recordIAC){
						if (allocationUnitCostsVb.getRecordIndicator()== numSubTabVb.getNumSubTab()){%>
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
						<select class="chosen-select" name="unitCostStatus" id="lstUnitCostStatus" style="width:157px;">
							<option value="-1"><message:message code="select" /></option>
				       		<% for (NumSubTabVb numSubTabVb :statusAC){
							if (allocationUnitCostsVb.getUnitCostStatus()== numSubTabVb.getNumSubTab()){%>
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
					<input type="text" style="width: 150px; text-align: right;" autocomplete="off" size="25" 
					 onkeypress="return blockNonNumbers(this, event, false, false);" onKeyUp="blockNonNumbers(this, event, false, false);"  
					maxlength="4" value="<%= allocationUnitCostsVb.getYear()%>" id="txtUcYear" name="ucYear" class=" x-form-text x-form-field">
				</td>
				<td nowrap id="tdID"><message:message code="sequence" />&nbsp;<span style="color:red;">*</span></td>
				<td id="tdID">
					<input type="text" style="width: 150px; text-align: right;" autocomplete="off" size="25" 
					 onkeypress="return blockNonNumbers(this, event, false, false);" onKeyUp="blockNonNumbers(this, event, false, false);"  
					maxlength="12" value="<%= allocationUnitCostsVb.getAllocationSequence()%>" id="txtUCAllocationSequence" name="ucAllocationSequence" class=" x-form-text x-form-field">
				</td>
			</tr>
			<tr>
				<td nowrap id="tdID"><message:message code="ucCharge" /></td>
				 <td id="tdID">
					<input type="text" style="width: 150px; text-align: right;" autocomplete="off" 
					size="25" onfocus="replaceingComma(event);" onKeyPress="return blockNonNumbers(this, event, true, false);replaceingComma(event);" onBlur="extractNumber(this,18,5,false);fnAddComma(this, 5);" onKeyUp="extractNumber(this,18,5,false);"
					maxlength="24" value="<%= allocationUnitCostsVb.getUcCharge()%>" id="txtUcCharge" name="ucCharge" class=" x-form-text x-form-field">
				</td>
				<td id="tdID"><message:message code="ucCurrency" /></td>
				 <td id="tdID">
					<input type="text" onblur="fnEnterOnlyAlpha(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" style="width: 150px;text-transform: uppercase"" 
					autocomplete="off" maxlength="3" size="20" class=" x-form-text x-form-field" value="<%=allocationUnitCostsVb.getUcCurrency()%>" id="txtUcCurrency" name="ucCurrency">
					<img src="resources/themes/images/nav_screen_23.png" class="magimg" onclick="fnCurrencyLocal()"/>
				</td>
			</tr>
		</table>
  <%if (!"Clear".equalsIgnoreCase(actionType) && allocationUnitCostsVb.getUnitCostStatus() != -1){%>
		<div width="100%" id="divMakerVerifier1" style="position: relative !important;">
			<div id="divMakerVerifierInner">
					<table border="0"  cellpadding="0" cellspacing="0"  id="makerTable1" width="98%">
						<tr style="background-color: #C9D8EB;">
							<td nowrap width="43.3%" style="padding-left:10px;padding-top:3px;padding-bottom:3px;">
								<b><message:message code="maker"/>&nbsp;&nbsp;&nbsp;:&nbsp;&nbsp;</b>
								<% if (allocationUnitCostsVb.getMaker() != 0){%> <%=allocationUnitCostsVb.getMaker()%> 
								<input type="hidden" name="htxtmainverifier" value="<%=allocationUnitCostsVb.getMaker()%>"/><%}%>					
							</td>
							<td nowrap width="33.3%" style="padding-top:3px;padding-bottom:3px;">
								<b><message:message code="name"/>&nbsp;:&nbsp;&nbsp;</b>
								<% if (allocationUnitCostsVb.getMaker() != 0){%> <%=allocationUnitCostsVb.getMakerName()%> <%}%>
								<input type="hidden" name="makerName" value="<%=allocationUnitCostsVb.getMakerName()%>"/>
							</td>
							<td nowrap style="float: right;padding-top:3px;padding-bottom:3px; padding-right: 10px;">
								<div style="width:190px;text-align: left;">
									<b><message:message code="dateCreated"/>&nbsp;&nbsp;:&nbsp;&nbsp;</b>
									<%=allocationUnitCostsVb.getDateCreation()%>
									<input type="hidden" name="dateCreation" value="<%=allocationUnitCostsVb.getDateCreation()%>"/>
								</div>
							</td>
						</tr>
					</table>
					<table border="0"  cellpadding="0" cellspacing="0"  id="makerTable1" width="98%">
							<tr style="background-color: #C9D8EB;">
							<td nowrap width="43.3%" style="padding-left:10px;padding-top:3px;padding-bottom:3px;">
								<b><message:message code="verifier" />&nbsp;:&nbsp;&nbsp;</b>
								<%if (allocationUnitCostsVb.getVerifier() != 0){%> <%=allocationUnitCostsVb.getVerifier()%> 
								<input type="hidden" name="htxtmainverifier" value="<%=allocationUnitCostsVb.getVerifier()%>"/><%}%>					
							</td>
							<td nowrap width="33.3%" style="padding-top:3px;padding-bottom:3px;">
								<b><message:message code="name" />&nbsp;:&nbsp;&nbsp;</b>
								<% if (allocationUnitCostsVb.getVerifier() != 0){%> <%=allocationUnitCostsVb.getVerifierName()%> <%}%>
								<input type="hidden" name="verifierName" value="<%=allocationUnitCostsVb.getVerifierName()%>"/>
							</td>
							<td nowrap style="float: right;padding-top:3px;padding-bottom:3px; padding-right: 10px;">
								<div style="width:190px;text-align: left;">
									<b><message:message code="dateModified" />&nbsp;:&nbsp;&nbsp;</b>
									<%=allocationUnitCostsVb.getDateLastModified()%>
									<input type="hidden" name="dateLastModified" value="<%=allocationUnitCostsVb.getDateLastModified()%>"/>
								</div>
							</td>
							</tr>
					</table>
			</div>
  		</div>
 <%}%>

	<div id="UCChngFunction" class="x-hide-display">
		<table border="0"  id="tableID"  width="35%" cellpadding="0" style="height:auto;padding-bottom:10px !important;">
			<tr>
				<td width="7%"><message:message code="year" />&nbsp;<span style="color:red;">*</span></td>
				<td width="10%"><label style="color: blue;"><%= allocationUnitCostsVb.getYear()%></label></td>
				<td width="10%"><message:message code="sequence" />&nbsp;<span style="color:red;">*</span></td>
				<td width="10%"><label style="color: blue;"><%= allocationUnitCostsVb.getAllocationSequence()%></label></td>
			</tr>
		</table>
		<%@include file="AllocationUCChanges.jsp"%>
	</div>
</div>
</div>
  </form>
 </div>
</div>
<% if(!"Clear".equalsIgnoreCase(actionType) && !"F".equalsIgnoreCase(strSeverity)){%>
<script type="text/javaScript">
	disableKeyFieldsUc(true);
</script>
<%}%>
<% if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length() > 0){
	if("F".equalsIgnoreCase(strSeverity)){%>
		<script>
			actionType = '<%=allocationUnitCostsVb.getPreviousActionType()%>';		
 			showAlert("<message:message code='error' javaScriptEscape='true' />", "<%=strResult%>", 'error', '');
		</script>	
<%}else if("S".equalsIgnoreCase(strSeverity)){%>
		<script>
			showAlert("<message:message code='success' javaScriptEscape='true' />", "<%=strResult%>", '', '');
			enableFormItemsUc(true);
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
		      	<a href="#" class="button delete" id="buttonDelete" title="<message:message code="delete" />" onclick="fnUcDelete()"><message:message code="delete" /></a>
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