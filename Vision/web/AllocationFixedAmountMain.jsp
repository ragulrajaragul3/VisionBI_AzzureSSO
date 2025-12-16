<%@page import="com.vision.util.Constants"%>
<%@page import="com.vision.vb.AllocationControlsVb"%>
<%@page import="com.vision.vb.AllocationFAChangeVb"%>
<%@page import="com.vision.vb.AllocationFixedAmountsVb"%>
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
  	int intFixedAmtRecCount = 0;
  	int intFixedAmtChngRecCount = 0;
  	int Ctr =0;
  	String strVerifierName    = "";
	ExceptionCode exceptionCode = null;
	HttpSession httpses = request.getSession();
	int queryPopupLength = -1;
	AllocationControlsVb allocationControlsVb= new AllocationControlsVb();
	AllocationFixedAmountsVb allocationFixedAmountsVb = new AllocationFixedAmountsVb();
	AllocationFAChangeVb allocationFAChangeVb = new AllocationFAChangeVb();
	
	ArrayList<NumSubTabVb> statusAC = null;
	ArrayList<NumSubTabVb> recordIAC = null;
	ArrayList<AlphaSubTabVb> visionSbuAC = null;
	ArrayList<AlphaSubTabVb> monthAC = null;
	ArrayList<AlphaSubTabVb> dateSourceAC = null;
	
	
	ArrayList<AllocationFixedAmountsVb> allocationFixedAmounts = null;
	ArrayList<AllocationFAChangeVb> allocationFAChanges = null;
	if("Clear".equalsIgnoreCase(actionType)){
		allocationFixedAmountsVb = new AllocationFixedAmountsVb();
		allocationFAChangeVb = new AllocationFAChangeVb();
		allocationFixedAmounts = new ArrayList();
		allocationFAChanges = new ArrayList();
		
		allocationFixedAmounts.add(allocationFixedAmountsVb);
		allocationFAChanges.add(allocationFAChangeVb);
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
			allocationFixedAmounts = (ArrayList)list.get(0);
			allocationFAChanges = (ArrayList)list.get(1);
			
			intFixedAmtRecCount = allocationFixedAmounts.size();
			intFixedAmtChngRecCount = allocationFAChanges.size();
			
			allocationFixedAmountsVb = allocationControlsVb.getAllocationFixedAmountList().get(0);
			allocationFAChangeVb = allocationControlsVb.getAllocationFAChangesList().get(0);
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
		
		allocationFixedAmounts = (ArrayList)list.get(0);
		allocationFAChanges = (ArrayList)list.get(1);
		
		intFixedAmtRecCount = allocationFixedAmounts.size();
		intFixedAmtChngRecCount = allocationFAChanges.size();
		
		allocationFixedAmountsVb = allocationControlsVb.getAllocationFixedAmountList().get(0);
		allocationFAChangeVb = allocationControlsVb.getAllocationFAChangesList().get(0);
	}
	int pageSize = 50;
	int intDisplaySize = 50;
	
	long fixedAmtTotalRows = allocationFixedAmountsVb.getTotalRows();
	int fixedAmtIndex = (allocationFixedAmountsVb.getCurrentPage()==0 ? 1: allocationFixedAmountsVb.getCurrentPage());
	/* String fixeAmtPgnDisplayMsg = (((fixedAmtIndex-1) * pageSize) +1)   + " to " + ((fixedAmtIndex * pageSize) > allocationFixedAmountsVb.getTotalRows() ? allocationFixedAmountsVb.getTotalRows() : (fixedAmtIndex * pageSize)) + " of " + allocationFixedAmountsVb.getTotalRows(); */	
	
	int fixeAmtPgnDisplayMsg = (((fixedAmtIndex - 1) * pageSize) + 1);
	long fixeAmtPgnDisplayMsgTot = ((fixedAmtIndex * pageSize) > allocationFixedAmountsVb.getTotalRows() ? allocationFixedAmountsVb.getTotalRows() : (fixedAmtIndex * pageSize));
	long fixeAmtRowsCount = allocationFixedAmountsVb.getTotalRows();
	
	long fixedAmtChangesTotalRows = allocationFAChangeVb.getTotalRows();
	int fixedAmtChangesIndex = (allocationFAChangeVb.getCurrentPage()==0 ? 1: allocationFAChangeVb.getCurrentPage());
	/* String fixedAmtChngPgnDisplayMsg = (((fixedAmtChangesIndex-1) * pageSize) +1)   + " to " + ((fixedAmtChangesIndex * pageSize) > allocationFAChangeVb.getTotalRows() ? allocationFAChangeVb.getTotalRows() : (fixedAmtChangesIndex * pageSize)) + " of " + allocationFAChangeVb.getTotalRows(); */
	
	int fixedAmtChngPgnDisplayMsg = (((fixedAmtIndex - 1) * pageSize) + 1);
	long fixedAmtChngPgnDisplayMsgTot = ((fixedAmtIndex * pageSize) > allocationFixedAmountsVb.getTotalRows() ? allocationFixedAmountsVb.getTotalRows() : (fixedAmtIndex * pageSize));
	long fixedAmtChngRowsCount = allocationFixedAmountsVb.getTotalRows();
		
	%>
<script type="text/javascript" src="js/jquery.dataTables.js"></script>
<script>
$( "#lightcontentSelection" ).draggable({ handle: ".wowwindow-controlbar" });
var minYear = 1900;
var maxYear = 2100;
var ajx_req1;
var intInitIndexFixedAmt = <%if(allocationFixedAmounts.size()<=0){%>0<%}else{%><%=allocationFixedAmounts.size() > intDisplaySize ? intDisplaySize : allocationFixedAmounts.size() %><%}%>;
var intInitIndexFixedAmtChng = <%if(allocationFAChanges.size()<=0){%>0<%}else{%><%=allocationFAChanges.size() > intDisplaySize ? intDisplaySize : allocationFAChanges.size() %><%}%>;
function disableKeyFieldsFixedAmt(booleanValue){
	for( i=0;i < intInitIndexFixedAmt; i++){
		document.getElementById("txtFixedAmtSequence"+i).disabled = booleanValue;
		document.getElementById("lstFixedAmtRecordIndicator"+i).disabled = booleanValue;
	}
	for( i=0;i < intInitIndexFixedAmtChng; i++){
		document.getElementById("txtFixedAmtChngSequence"+i).disabled = booleanValue;
		document.getElementById("lstFixedAmtChngRecordIndicator"+i).disabled = booleanValue;
	}
}
function enableFormItemsFixedAmt(booleanValue){
	var limit = document.frmAllocationFixedAmt.elements.length;
	for (i=0;i<limit;i++) {
		document.frmAllocationFixedAmt.elements[i].disabled = booleanValue;
	}
	var intCount = document.getElementById("htxtAllocationFixedAmt").value;
	for (intidx=0 ; intidx < intCount; intidx++){
		/* changeAddImageFixedAmt(intidx); */
	}
}
var FixedAmtTabs;
$(document).ready(function() {
	FixedAmtTabs = new Ext.TabPanel({
	        renderTo: 'fixedAmtTable',
	        width:'100%',
	        activeTab: 0,
	        margin:'10 0 0 10',
	        frame:true,
	        defaults:{autoHeight: true},
	        items:[
	            {contentEl:'fixedAmtFunction', title: '<message:message code="allocationFixedAmounts" javaScriptEscape="true" />',id:'varTab1'},
	            {contentEl:'fixedAmtChngFunction', title: '<message:message code="fixedAmountChanges" javaScriptEscape="true" />',id:'varTab2'},
	        ]
	    });
		 document.getElementById('fixedAmtTable').style.display='block';
		 $(window).resize( function () {
				buildScheduleDetailsDataT.fnAdjustColumnSizing(false);
				var t = setTimeout(function () { buildScheduleDetailsDataT.fnAdjustColumnSizing(false);}, 100);
		 });
		FixedAmtTabs.getItem('varTab1').on('activate', function(){
		 	if(document.getElementById('gridTableFixedAmt_wrapper')){
			 	if(document.getElementById('gridTableFixedAmt_wrapper').length=="0"){
					activeGrid(1);
			 	}
		 	}else{
				activeGrid(1);
			}
			 buildScheduleDetailsDataT.fnAdjustColumnSizing(false);
			 var t = setTimeout(function () { buildScheduleDetailsDataT.fnAdjustColumnSizing(false);}, 100);
		});
		FixedAmtTabs.getItem('varTab2').on('activate', function(){
		 	if(document.getElementById('gridTableFixedAmtChng_wrapper')){
			 	if(document.getElementById('gridTableFixedAmtChng_wrapper').length=="0"){
					activeGrid(2);
			 	}
		 	}else{
				activeGrid(2);
			}
			 buildScheduleDetailsDataT.fnAdjustColumnSizing(false);
			 var t = setTimeout(function () { buildScheduleDetailsDataT.fnAdjustColumnSizing(false);}, 100);
		});
});


function activeGrid(gridID){

	var cen=$('#center').parent().height();

	if(gridID=="1"){
		gridID="gridTableFixedAmt";
		var tabGH=$('#fixedAmtFunction > #tableID').height();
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
	                  { width: "2%"  },
	  	              { width: "6%"  },
	  	              { width: "8%" },
	  	              { width: "12%" },
	  	              { width: "15%" },
	  	              { width: "12%" },
	  	              { width: "10%" },
	  	              { width: "9%"  },
	  	              { width: "11%" },
	  	              { width: "5%"  },
	  	              { width: "5%"  },
	  	              { width: "5%"  }
	              ]
		});
	}else{
		gridID="gridTableFixedAmtChng";
		var tabGH=$('#fixedAmtChngFunction > #tableID').height();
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
	              { width: "2%"  },
	              { width: "6%"  },
	              { width: "7%" },
	              { width: "12%" },
	              { width: "15%" },
	              { width: "12%" },
	              { width: "10%" },
	              { width: "9%"  },
	              { width: "12%" },
	              { width: "5%"  },
	              { width: "5%"  },
	              { width: "5%"  }
	              ]
		});
	}
	 buildScheduleDetailsDataT.fnAdjustColumnSizing(false);
	 var t = setTimeout(function () { buildScheduleDetailsDataT.fnAdjustColumnSizing(false);}, 100);
}
function fnVarSubmitForm(act){
	disableKeyFieldsFixedAmt(false);
	enableFormItemsFixedAmt(false);
	showProgressBar();
	var mydata = $("#frmAllocationFixedAmt").serialize();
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
         },
         error: function(xhr, textStatus, errorThrown) {
 	 		$('#lightcontentSelection').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound" javaScriptEscape="true" /></p>');
         }
     });
}
function fnSave(){
	if(fnFixedAmtValidate('Modify')){
		fnVarSubmitForm("modifyAllocationFixedAmt.html");
	}
}
function fnFixedAmtDelete(){
	if(fnFixedAmtValidate('Delete')){
		fnVarSubmitForm("deleteAllocationFixedAmt.html");
	}
}
var flagChild = false;
function fnFixedAmtValidate(operation){
    if(!fnValidateFixedAmt(operation)){
		return false;
	}
	if(!fnValidateFixedAmtChng(operation)){
		return false;
	}
	if(!flagChild){
		showAlert("<message:message code='allocationFixedAmounts' javaScriptEscape='true' />", "<message:message code='alertatleastonerow' javaScriptEscape='true' />", 'error', '');
		return false;
	}	
	return true;
}
function fnValidateFixedAmt(operation){
	var array1= new Array();
	var flag = false;
	var intCount = document.frmAllocationFixedAmt.htxtAllocationFixedAmt.value;
	for (intidx=0 ; intidx < intCount ; intidx++){
		if(document.getElementById("chkFixedAmt"+intidx).checked){
			flag = true;
			flagChild = true;
			if(!fnDoValidateFixedAmt(intidx)){return false;};
			if(!fnValidateDynamicScreens(operation, pVerification,  currentMaker, 'lstAllocationFixedAmtStatus'+ intidx, "lstFixedAmtRecordIndicator"+ intidx, "htxtFixedAmtDatabasestatus"+ intidx, "txtFixedAmtMaker"+ intidx)){return false;};
		}
		array1.push(document.getElementById("txtFixedAmtSequence" + intidx).value);
	}
	for(var i=0;i<array1.length;i++){
		for(var j=i+1;j<array1.length;j++){
			if(array1[i]==array1[j]){
				showAlert("<message:message code='faSequence' javaScriptEscape='true' />", "<message:message code='alertFASequenceRepeatedValidFASequence' javaScriptEscape='true' />", 'error', '');
				return false;
			}
		}
	}
	return true;
}
function fnValidateFixedAmtChng(operation){
	var array1= new Array();
	var flag = false;
	var intCount = document.frmAllocationFixedAmt.htxtAllocationFixedAmtChng.value;
	for (intidx=0 ; intidx < intCount ; intidx++){
		if(document.getElementById("chkFixedAmtChng"+intidx).checked){
			flag = true;
			flagChild = true;
			if(document.getElementById('lstFixedAmtChngDataSource').value == "-1"){
				showAlert("<message:message code='dataSource' javaScriptEscape='true' />", "<message:message code='alertPleaseEelectValueForDataSource' javaScriptEscape='true' />", 'error', 'lstFixedAmtChngDataSource');
				return false;
			}
			if(document.getElementById('lstFixedAmtChngStartMonth').value == "-1"){
				showAlert("<message:message code='startMonth' javaScriptEscape='true' />", "<message:message code='alertStartMonth' javaScriptEscape='true' />", 'error', 'lstFixedAmtChngStartMonth');
				return false;
			}
			if(!fnDoValidateFixedAmtChng(intidx)){return false;};
			if(!fnValidateDynamicScreens(operation, pVerification,  currentMaker, 'lstAllocationFixedAmtChngStatus'+ intidx, "lstFixedAmtChngRecordIndicator"+ intidx, "htxtFixedAmtChngDatabasestatus"+ intidx, "txtFixedAmtChngMaker"+ intidx)){return false;};
		}
		array1.push(document.getElementById("txtFixedAmtChngSequence" + intidx).value);
	}
	for(var i=0;i<array1.length;i++){
		for(var j=i+1;j<array1.length;j++){
			if(array1[i]==array1[j]){
				showAlert("<message:message code='faSequence' javaScriptEscape='true' />", "<message:message code='alertFAChangeSequenceRepeatedValidFAChangeSequence' javaScriptEscape='true' />", 'error', '');
				return false;
			}
		}
	}
	return true;
}
function fnViewApprovedFixedAmt(idx){
	var varYear = document.getElementById('txtFixedAmtYear').value;
	var varAllocationSeq = document.getElementById('txtFixedAmtAllocationSequence').value;
	var varOucSeq = document.getElementById('txtFixedAmtSequence'+idx).value;
	var queryString='';
	queryString=queryString+'year='+varYear;
	queryString=queryString+'&allocationSequence='+varAllocationSeq;
	queryString=queryString+'&faSequence='+varOucSeq;
    if(ajx_req1){
	  	ajx_req1.abort();
   	}
    $('#lightcontentreview').css('z-index','1010');
	$('#lightcontentreview').css('left','30%');
	$('#lightcontentreview').css('top','10%');
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'reviewAllocationFixedAmt.html?'+queryString,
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
function fnViewApprovedFixedAmtChng(idx){
	var varYear = document.getElementById('txtFixedAmtYear').value;
	var varAllocationSeq = document.getElementById('txtFixedAmtAllocationSequence').value;
	var varSbuSeq = document.getElementById('txtFixedAmtChngSequence'+idx).value;
	var startMonth = document.getElementById('lstFixedAmtChngStartMonth').value;
	var dataSource = document.getElementById('lstFixedAmtChngDataSource').value;
	var queryString='';
	queryString=queryString+'year='+varYear;
	queryString=queryString+'&allocationSequence='+varAllocationSeq;
	queryString=queryString+'&faSequence='+varSbuSeq;
	queryString=queryString+'&startMonth='+startMonth;
	queryString=queryString+'&dataSource='+dataSource;
    if(ajx_req1){
	  	ajx_req1.abort();
   	}
    $('#lightcontentreview').css('z-index','1010');
	$('#lightcontentreview').css('left','30%');
	$('#lightcontentreview').css('top','10%');   	
 	$('.slidingDivreview').html('<img class="ajax-loader" src="images/loading.png"/>');
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'reviewAllocationFixedAmtChng.html?'+queryString,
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
	 	 	 }, success: function(output) {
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
	<div class="close" title="<message:message code="clickToClose"/>" style="cursor:pointer;margin-top:5px;" onClick="fnClose();"></div>
	<div class="wowwindow-title"><th class="ui-state-default" nowrap><message:message code="allocationFixedAmounts"/></th></div>
 </div>
<div class="slidingDivSelection" style="display: block;width: 100%;height: 100%;position: 5px;overflow: auto;border:0px !important;">
<div id="innerDiv">
  <form  action="post" name="frmAllocationFixedAmt" id="frmAllocationFixedAmt">
	<input type="hidden" id="popup" name="popup"/>
	<input type= "hidden" name="verificationRequired" id="verificationRequired" value="<%=allocationControlsVb.isVerificationRequired()%>">
	
	<input type="hidden" id="varIdPreviousActionType" name="previousActionType"/>
	<input type= "hidden" name="htxtAllocationFixedAmt" id="htxtAllocationFixedAmt" value="<%=intFixedAmtRecCount == 0 ? 1: intFixedAmtRecCount%>">
	<input type="hidden" id="htxtAllocationFixedAmtChng" name="htxtAllocationFixedAmtChng" value="<%=intFixedAmtChngRecCount == 0 ? 1: intFixedAmtChngRecCount%>">
	
	
	<input type="hidden" name="FixedAmtInternalStatus" id="txtFixedAmtInternalStatus" value="<%=allocationFixedAmountsVb.getInternalStatus() %>"/>
	<input type="hidden" name="FixedAmtCurrentPage" id="txtFixedAmtCurrentPage" value="<%=allocationFixedAmountsVb.getCurrentPage() %>"/>
	<input type="hidden" name="FixedAmtTotalRows" id="txtFixedAmtTotalRows" value="<%=allocationFixedAmountsVb.getTotalRows() %>"/>	
	
	<input type="hidden" name="FixedAmtChngInternalStatus" id="txtFixedAmtChngInternalStatus" value="<%=allocationFAChangeVb.getInternalStatus() %>"/>
	<input type="hidden" name="FixedAmtChngCurrentPage" id="txtFixedAmtChngCurrentPage" value="<%=allocationFAChangeVb.getCurrentPage() %>"/>
	<input type="hidden" name="FixedAmtChngTotalRows" id="txtFixedAmtChngTotalRows" value="<%=allocationFAChangeVb.getTotalRows() %>"/>	

	<input type="hidden" name="year" id="txtFixedAmtYear" value="<%=allocationControlsVb.getYear() %>"/>
	<input type="hidden" name="allocationSequence" id="txtFixedAmtAllocationSequence" value="<%=allocationControlsVb.getAllocationSequence() %>"/>	

<div id="fixedAmtTable" style="display:none;">
	<div id="fixedAmtFunction" class="x-hide-display">
		<table border="0"  id="tableID"  width="35%" cellpadding="0" style="height:auto;padding-bottom:10px !important;">
			<tr>
				<td width="7%"><message:message code="year" />&nbsp;<span style="color:red;">*</span></td>
				<td width="10%"><label style="color: blue;"><%= allocationControlsVb.getYear()%></label></td>
				<td width="10%"><message:message code="sequence" />&nbsp;<span style="color:red;">*</span></td>
				<td width="10%"><label style="color: blue;"><%= allocationControlsVb.getAllocationSequence()%></label></td>
			</tr>
		</table>
		<%@include file="AllocationFixedAmounts.jsp"%>
	</div>
	<div id="fixedAmtChngFunction" class="x-hide-display">
		<table border="0"  id="tableID"  width="50%" cellpadding="0" style="height:auto;padding-bottom:10px !important;">
			<tr>
				<td width="25%"><message:message code="year" />&nbsp;<span style="color:red;">*</span></td>
				<td width="25%"><label style="color: blue;"><%= allocationControlsVb.getYear()%></label></td>
				<td width="25%"><message:message code="sequence" />&nbsp;<span style="color:red;">*</span></td>
				<td width="25%"><label style="color: blue;"><%= allocationControlsVb.getAllocationSequence()%></label></td>
			</tr>
			<tr>
				<td width="25%"><message:message code="dataSource" />&nbsp;<span style="color:red;">*</span></td>
				<td width="25%">
				<select name="dataSource" id="lstFixedAmtChngDataSource" onchange="fnChangeDataSourceMonth()" style="width:100px">
				<option value="-1"><message:message code="select" /></option>
				<% for (AlphaSubTabVb alphaSubTabVb : dateSourceAC){
					if (allocationFAChangeVb.getDataSource().equalsIgnoreCase(alphaSubTabVb.getAlphaSubTab())){%>
						<option Selected value = "<%=alphaSubTabVb.getAlphaSubTab()%>" >  <%=alphaSubTabVb.getDescription().trim()%></option>
					<%}else{%>
						<option value = "<%=alphaSubTabVb.getAlphaSubTab()%>" >  <%=alphaSubTabVb.getDescription().trim()%></option>
					<%}}%>
				</select>
				</td>
				<td width="25%"><message:message code="startMonth" />&nbsp;<span style="color:red;">*</span></td>
				<td width="25%">
					<select name="startMonth" id="lstFixedAmtChngStartMonth" onchange="fnChangeDataSourceMonth()" style="width:100px">
					<option value="-1"><message:message code="select" /></option>
					<% for (AlphaSubTabVb alphaSubTabVb : monthAC){
						if (allocationFAChangeVb.getStartMonth().equalsIgnoreCase(alphaSubTabVb.getAlphaSubTab())){%>
							<option Selected value = "<%=alphaSubTabVb.getAlphaSubTab()%>" >  <%=alphaSubTabVb.getDescription().trim()%></option>
						<%}else{%>
							<option value = "<%=alphaSubTabVb.getAlphaSubTab()%>" >  <%=alphaSubTabVb.getDescription().trim()%></option>
						<%}}%>
					</select>
				
				</td>
			</tr>
		</table>
		<%@include file="AllocationFAChanges.jsp"%>
	</div>
</div>
</form>
</div>
</div>
<% if(!"Clear".equalsIgnoreCase(actionType) && !"Add".equalsIgnoreCase(actionType)){%>
<script type="text/javaScript">
	disableKeyFieldsFixedAmt(true);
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
			enableFormItemsFixedAmt(true);
		</script>
<%}}%>
<div id="lightcontentreview" class="white_overlaycontentreviewselection">
	<div class="wowwindow-controlbar">
		<div onclick="lightclosereview();" title="<message:message code="clickToClose"/>"  style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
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
	      	<a href="#" class="button delete" id="buttonDelete" title="<message:message code="delete" />" onclick="fnFixedAmtDelete()"><message:message code="delete" /></a>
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