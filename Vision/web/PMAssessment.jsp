<%@page import="com.vision.vb.KPIProcessDefinitionDetailsVb"%>
<%@page import="com.vision.vb.PMTaskListVb"%>
<%@page import="org.apache.xmlbeans.impl.xb.xsdschema.Public"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.vb.AppraisalStatusReportVb"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.wb.AppraisalStatusReportWb"%>
<%@page import="com.vision.vb.VisionUsersVb"%>
<%@page import="com.vision.vb.KpiTemplateDetailsVb"%>
<%@page import="com.vision.util.*"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<script src="js/jquery-ui.js"></script>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<%@taglib uri="http://www.springframework.org/tags" prefix="message"%>
<%
	/* JSP Variables Initialisation */
  	String strResult       = "";
  	ArrayList arrListMain  = null;
  	long intMaker           = 0;
  	int intApproveEnabling = 0;
  	int intRecCount        = 0;
  	int Ctr                = 0;
  	String strSeverity = "";
  	int pageSize = 20;
  	VisionUsersVb visionUsersVb = new VisionUsersVb();
  	String strArrFlag[]    = null;
	String strLastMove     = "NEXT";
	int intDisplaySize     = 50;
	int intPreviousCount   = 0;
	String actionType = "Clear";
	String actionTypeTmp = "";
	int intNextCount       = 0;
	KpiTemplateDetailsVb kpiTemplateDetailsVb =null;
	ArrayList templateDetails  =null;
	KPIProcessDefinitionDetailsVb vObjMain = null;
	PMTaskListVb pmTaskListTmpVb = new PMTaskListVb();
	ArrayList<NumSubTabVb> appraiserStatusAC = null;
	HttpSession httpses = request.getSession();
	ArrayList<NumSubTabVb> categoryAC = null;
	ArrayList<NumSubTabVb> subCategoryAC = null;
	ExceptionCode exceptionCode = null;
	if(session.getAttribute("userDetails")!=null)
		visionUsersVb = (VisionUsersVb)session.getAttribute("userDetails");
 	
 	if(request.getAttribute("pmAssessmentResult") != null){
		exceptionCode = (ExceptionCode)request.getAttribute("pmAssessmentResult");
		arrListMain = (ArrayList)exceptionCode.getResponse();
		pmTaskListTmpVb = (PMTaskListVb) exceptionCode.getOtherInfo();
		ArrayList collTemp = (ArrayList)exceptionCode.getRequest();
		categoryAC = (ArrayList)collTemp.get(0);
		subCategoryAC = (ArrayList)collTemp.get(1);
		if (arrListMain != null) {
			intRecCount = arrListMain.size();
		}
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
	}
	if(session.getAttribute("tmpPageLoadValues")!=null){
		exceptionCode = (ExceptionCode)session.getAttribute("tmpPageLoadValues");
		arrListMain = (ArrayList)exceptionCode.getResponse();
		pmTaskListTmpVb = (PMTaskListVb) exceptionCode.getOtherInfo();
		ArrayList collTemp = (ArrayList)exceptionCode.getRequest();
		categoryAC = (ArrayList)collTemp.get(0);
		subCategoryAC = (ArrayList)collTemp.get(1);
		if (arrListMain != null) {
			intRecCount = arrListMain.size();
		}
	}
	if (request.getAttribute("saveAssessmentResultsHandler") != null) {
		exceptionCode = (ExceptionCode) request.getAttribute("saveAssessmentResultsHandler");
		strResult = exceptionCode.getErrorMsg();
		strResult = strResult.replace("'", "");
		strResult = strResult.replace('"', ' ');
		strResult = strResult.replaceAll("  ", "");
		strResult = strResult.trim();
		arrListMain = (ArrayList)exceptionCode.getResponse();
		pmTaskListTmpVb = (PMTaskListVb) exceptionCode.getOtherInfo();
		ArrayList collTemp = (ArrayList)exceptionCode.getRequest();
		categoryAC = (ArrayList)collTemp.get(0);
		subCategoryAC = (ArrayList)collTemp.get(1);
		if (arrListMain != null) {
			intRecCount = arrListMain.size();
		}
		if (exceptionCode.getErrorCode() == 1) {
			strSeverity = "S";
		} else {
			strSeverity = "F";
			if (strResult.indexOf("]; ORA-") > 0)
				strResult = strResult.substring(0,
						strResult.indexOf("]; ORA-"));
		}
		if (exceptionCode.getErrorCode() == 1) {
			strSeverity = "S";
		} else {
			strSeverity = "F";
			if (strResult.indexOf("]; ORA-") > 0)
				strResult = strResult.substring(0,
						strResult.indexOf("]; ORA-"));
		}
		actionType = "Save";
		actionTypeTmp = "saveResult";
	}
	
	long totalRows = pmTaskListTmpVb.getTotalRows();
	intMaker = visionUsersVb.getVisionId();
%>
<script>
$(function(){ // DOM READY shorthand

	$('#show_hide').click(function( e ){
        e.preventDefault();
       	if(document.getElementById('lightcontentreview')){
        	document.getElementById('lightcontentreview').style.display='none';
        	document.getElementById('fadecontentreview').style.display='none';
        }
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
    });
});

$( "#lightcontent" ).draggable({
   	    containment: "body",
   	    cursor: "move",
   	    handle:".wowwindow-controlbar"
});
$( "#lightcontentSelection" ).draggable({
	    containment: "body",
	    cursor: "move",
	    handle:".wowwindow-controlbar"
});


function fnCloseAssessment(){
	document.getElementById('lightcontentSelection').style.display='none';
 	document.getElementById('fadecontentSelection').style.display='none';
 	fnQuery();
 	$('body > #commonOverlay').remove();
}
function fnApprove(){
	var mydata = $("#frmWorkFlowView").serialize();
	  var act = "approveAppraisalProcess.html";
	  
		 fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({
	            type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	            url: act,
	            data: mydata,
	            success: function(response, textStatus, xhr) {
	               $('#lightcontent').html(response);
	            },
	            error: function(xhr, textStatus, errorThrown) {
	    	 		$('#lightcontent').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound" javaScriptEscape="true" /></p>');
	            }
	        });
}
var tabs;
$(document).ready(function() {
	tabs = new Ext.TabPanel({
        renderTo: 'tabs2',
        width:'100%',
        activeTab: 0,
        margin:'10 0 0 10',
        frame:true,
        defaults:{autoHeight: true},
        items:[
            {contentEl:'kpiRating', title: '<message:message code="kpiRating" />',id:'tab1'},
            {contentEl:'recommendations', title: '<message:message code="recommendations" />',id:'tab2'},
        ]
    });
    		 document.getElementById('tabs2').style.display='block';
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
     if($('#txtActionTmp').val() == 'saveResult' && $('#txtSeverity').val() !='F'){
 		tabs.setActiveTab(0);
 		tabs.getItem('tab2').disable();
 		for(var a= 0;a < $('#txtRecodCount').val();a++){
 			if($('txtKpiType'+a).val() == 'QL'){
 				$('#lstScore'+a).attr('disabled','disabled');
 				$('#lstScore'+a).trigger("liszt:updated");
 			}
 		}
     }
});

function fnCalculate(){
	var sumOfTotalComputedWeightage= 0;
	var computedValuByCat=0;
	var actualWeightageByCat=0;
	var categoryTmp = 0;
	var sumOfTotalActualWeightage=0;
	if($('#txtRecodCount').val() > 0) 
	 	categoryTmp = $('#txtCategoryTmpFirst').val();
	 for(intidx = 0;intidx < $('#txtRecodCount').val();intidx++){
	 	if(document.getElementById('txtKpiType'+ intidx).value == 'QL'){
	 		if($('#lstScore'+intidx).val() == null || $('#lstScore'+intidx).val() == '-1'){
	 			$('#txtComputedValue'+intidx).val("");
	 			$('#txtComputedWeightage'+intidx).html("");
	 		}else{
	 			var score = $('#lstScore'+intidx).val();
	 			var target = $('#txtTarget'+intidx).val();
	 			var computedValue = score/target;
	 			var weightage = $('#txtWeightage'+intidx).val();
	 			$('#txtComputedValue'+intidx).val(computedValue.toFixed(2));
	 			$('#txtComputedWeightage'+intidx).html((weightage * computedValue).toFixed(2));
	 		}
	 	}
	 	if(($('#newRecord'+intidx).val() == false || $('#newRecord'+intidx).val() == 'false') && stringHasValue($('#txtComputedWeightage'+intidx).html())){
	 		var tempComp = $('#txtComputedWeightage'+intidx).html();
	 		computedValuByCat = parseFloat(computedValuByCat) + parseFloat(tempComp);
	 		actualWeightageByCat = parseFloat(actualWeightageByCat) + parseFloat($('#txtWeightage'+intidx).val());
	 	}else if(($('#newRecord'+intidx).val() == true || $('#newRecord'+intidx).val() == 'true') && categoryTmp == $('#txtCategory'+intidx).val()){
	 		//Calculate Sum of Cumputed weightage by category
	 		if(computedValuByCat != '0'){
	 			$('#txtComputedWeightage'+intidx).html(computedValuByCat.toFixed(2));
	 			$('#txtComputedWeightage'+intidx).val(computedValuByCat.toFixed(2));
	 			
	 		}else{
	 			$('#txtComputedWeightage'+intidx).html("");
	 			$('#txtComputedWeightage'+intidx).val("");
	 		}
	 		//Calculate Sum of Weightage by category
	 		if(actualWeightageByCat != 0){
	 			$('#gridtableID > tbody > tr > td#t > #txtWeightage'+intidx).html(actualWeightageByCat.toFixed(2));
	 			$('#gridtableID > tbody > tr > td#t > #txtWeightage'+intidx).val(actualWeightageByCat.toFixed(2));
	 		}else{
	 			$('#gridtableID > tbody > tr > td#t > #txtWeightage'+intidx).html("");
	 			$('#gridtableID > tbody > tr > td#t > #txtWeightage'+intidx).val("");
	 		}
	 		if($('#gridtableID > tbody > tr > td#t > #txtWeightage'+intidx).html() != null && $('#gridtableID > tbody > tr > td#t > #txtWeightage'+intidx).html() != "" && $('#gridtableID > tbody > tr > td#t > #txtWeightage'+intidx).html() != '0'){
	 			sumOfTotalActualWeightage =parseFloat(sumOfTotalActualWeightage) + parseFloat($('#gridtableID > tbody > tr > td#t > #txtWeightage'+intidx).html());
	 			sumOfTotalActualWeightage = sumOfTotalActualWeightage.toFixed(2);
	 		}else{
	 			sumOfTotalActualWeightage = parseFloat(sumOfTotalActualWeightage) +  0;
	 		}
	 		if($('#txtComputedWeightage'+intidx).html() != null && $('#txtComputedWeightage'+intidx).html() != "" && $('#txtComputedWeightage'+intidx).html() != '0'){
	 			sumOfTotalComputedWeightage = parseFloat(sumOfTotalComputedWeightage) + parseFloat($('#txtComputedWeightage'+intidx).html());
	 			sumOfTotalComputedWeightage = sumOfTotalComputedWeightage.toFixed(2);
	 		}else{
	 			sumOfTotalComputedWeightage = parseFloat(sumOfTotalComputedWeightage) + 0;
	 		}
	 		computedValuByCat = 0;
			actualWeightageByCat = 0;
	 	}
	 		categoryTmp = $('#txtCategory'+intidx).val();
	 }
	 var result = ((sumOfTotalComputedWeightage*100)/sumOfTotalActualWeightage);
	$('#txtfinalScore').val(isNaN(result) == true?'': result.toFixed(2));
}
function fnValidateRating(){
	var kpiCount = document.frmWorkFlowView.txtRecodCount.value;
	for (intidx = 0 ; intidx < kpiCount ; intidx++){
		if(stringHasValue(document.getElementById('txtKpiId'+ intidx).value)){
			if($('#txtKpiType'+intidx).val() == "QL" && ($('#lstScore'+intidx).val() == -1 || $('#lstScore'+intidx).val() == null)){
				showAlert("<message:message code='actualScore' javaScriptEscape='true' />", "<message:message code='alertPleaseselectvalueforScore' javaScriptEscape='true' />", 'error', "lstScore"+intidx);
				return false;
			}
			if($('#txtKpiType'+intidx).val() == 'QT' && (!stringHasValue($('#txtScore'+intidx).html()) || !stringHasValue($('#txtTarget'+intidx).val()))){
				showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertComputationsHappen' javaScriptEscape='true' />", 'error', '');
				return false;
			}
		}
	}
	if(!stringHasValue($('#txtTrainingNeeds').val())){
		showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertPleaseenterValueforTrainingNeeds' javaScriptEscape='true' />", 'error', 'txtTrainingNeeds');
		tabs.setActiveTab(1);
		return false;
	}
	if(!stringHasValue($('#txtComments').val())){
		showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertComments' javaScriptEscape='true' />", 'error', 'txtComments');
		tabs.setActiveTab(1);
		return false;
	}
	return true;
}
function buttonClickHandler(buttonClicked){
	if(buttonClicked == "Save"){
		$('#assessmentStatus').val(2);
		saveAssessmentResults();
	}else if(buttonClicked == "Submit"){
		if(fnValidateRating()){
			if($('#txtAllowSelfAppraisalInd').val() == true || $('#txtAllowSelfAppraisalInd').val() == 'true'){
				$('#assessmentStatus').val(4);
			}else{
				$('#assessmentStatus').val(3);
			}
			saveAssessmentResults();
		}
	}
}
function saveAssessmentResults(){
	var queryString='';
	queryString = queryString+$("#frmWorkFlowView").serialize();
	
	var kpiCount = document.frmWorkFlowView.txtRecodCount.value;
	
	for (intidx = 0 ; intidx < kpiCount ; intidx++){
		var weightageTmp=$('#gridtableID > tbody > tr > td#t > #txtWeightage'+intidx).html();
		var compWeig=$('#txtComputedWeightage'+intidx).html();
		queryString=queryString+'&txtWeightage'+intidx+'='+weightageTmp;
		queryString=queryString+'&txtComputedWeightage'+intidx+'='+compWeig;
	}
	if(ajx_req1){
 	  	ajx_req1.abort();
    }
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'saveAssessmentResult.html?',
	    	data: queryString,
		 	type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		 	beforeSend: function (){
       		 showProgressBar();
    	},
    	complete: function (){
          	hideProgressBar();
        	document.getElementById('lightcontentSelection').style.display='block';
			document.getElementById('fadecontentSelection').style.display='block';
			$('body').append('<div id="commonOverlay"></div>');
					var cenH=$('#center').parent().height();
					var tabH=100;
					var dataH=cenH - (tabH + 225);
					buildScheduleDetailsDataT= $('#kpiRating > #gridtableID').dataTable( {
						"scrollY":""+dataH+"px",
				 		"scrollCollapse": true,
						"paging": false,
						"searching": false,
						"info": false,
						"ordering": false,
						"destroy": false,
						"bAutoWidth": false,
						"sScrollX": "100%",
					    "sScrollXInner": "140%",
				        "columns": [
				               { width: "12%" },
				               { width: "12%" },
				              { width: "18%" },
				              { width: "5%" },
				              { width: "6%" },
				              { width: "9%" },
				              { width: "9%" },
				              { width: "7%" },
				              { width: "7%" },
				              { width: "7%" }
				              ]
					});
					 buildScheduleDetailsDataT.fnAdjustColumnSizing(false);
					 var t = setTimeout(function () { buildScheduleDetailsDataT.fnAdjustColumnSizing(false);}, 100);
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
		 	  success: function(output) {
			 	 if(output!="" && output!="0"){
				 	 $('#lightcontentSelection').html(output);
				 	 hideProgressBar();
			      }else{
			 		 $('#lightcontentSelection').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/></p>');
			 		 hideProgressBar();
			      }
	 			}
		}); 

} 

function fnDisplayPopRemarks(commentIndex,kpi){
	$('#lightcontentSelection').append('<div id="commonOverlay"></div>');
	document.getElementById('lightcontentRemark').style.display='block';
	if(kpi == true){
		$('#lightcontentRemark > #btnSaveClose > table > tbody > tr > td > div#imgSave1 > a').attr('onClick', 'fnCloseRemarks('+commentIndex+',true)');
		document.getElementById('txtRemarksPop').value = document.getElementById('txtRemarks'+commentIndex+'').value;
	}
}
function fnCloseRemarks(commentIndex,kpi){
	$('#lightcontentSelection > #commonOverlay').remove();
	document.getElementById('lightcontentRemark').style.display='none';
	if(kpi == true){
		document.getElementById('txtRemarks'+commentIndex+'').value=document.getElementById('txtRemarksPop').value;
	}
	document.getElementById('txtRemarksPop').value="";
}
function fnDisplayPopSelfAppraisal(commentIndex,kpi){
	$('#lightcontentSelection').append('<div id="commonOverlay"></div>');
	document.getElementById('lightcontentSelf').style.display='block';
	if(kpi == true){
		$('#lightcontentSelf > #btnSaveClose > table > tbody > tr > td > div#imgSave1 > a').attr('onClick', 'fnCloseSelfAppraisal('+commentIndex+',true)');
		document.getElementById('txtSelfAppraisalPop').value = document.getElementById('txtSelfAppraisal'+commentIndex+'').value;
	}
}
function fnCloseSelfAppraisal(commentIndex,kpi){
	$('#lightcontentSelection > #commonOverlay').remove();
	document.getElementById('lightcontentSelf').style.display='none';
	if(kpi == true){
		document.getElementById('txtSelfAppraisal'+commentIndex+'').value=document.getElementById('txtSelfAppraisalPop').value;
	}
	document.getElementById('txtSelfAppraisalPop').value="";
}
function fnDisplayPopUp(commentIndex,kpi){
	$('#lightcontentSelection').append('<div id="commonOverlay"></div>');
	document.getElementById('lightcontent').style.display='block';
	if(kpi == true){
		$('#lightcontent > #btnSaveClose > table > tbody > tr > td > div#imgSave1 > a').attr('onClick', 'fnCloseComments('+commentIndex+',true)');
		document.getElementById('txtAcheievementsPop').value = document.getElementById('txtAchievements'+commentIndex+'').value;
	}
}
function fnCloseComments(commentIndex,kpi){
	$('#lightcontentSelection > #commonOverlay').remove();
	document.getElementById('lightcontent').style.display='none';
	if(kpi == true){
		document.getElementById('txtAchievements'+commentIndex+'').value=document.getElementById('txtAcheievementsPop').value;
	}
	document.getElementById('txtAcheievementsPop').value="";
}
function lightDailog1PopClose(){
	$('#lightcontentSelection > #commonOverlay').remove();
	document.getElementById('lightcontent').style.display='none';
	document.getElementById('lightcontentRemark').style.display='none';
	document.getElementById('lightcontentSelf').style.display='none';
}

</script>

<div class="wowwindow-controlbar">
	<div class="close" style="cursor:pointer;margin-top:5px;" onClick="fnCloseAssessment();"></div>
	<div class="wowwindow-title"><th class="ui-state-default" nowrap><message:message code="performanceAppraisalRating"/></th></div>
 </div>
<div class="slidingDivSelection" style="border: none !important;width: 100%">
<FORM NAME="frmWorkFlowView" METHOD="POST" id="frmWorkFlowView">
<!-- Pagination Perpose -->
<input type="hidden" name="currentPage" id="txtCurrentPage" value="<%=pmTaskListTmpVb.getCurrentPage()%>"/>
<input type="hidden" name="totalRows" id="txtTotalRows" value="<%=pmTaskListTmpVb.getTotalRows()%>"/>
<input type="hidden" name="internalStatus" id="txtInternalStatus" value="<%=pmTaskListTmpVb.getInternalStatus()%>"/>
<input type="hidden" name="txtRecodCount" id="txtRecodCount" value="<%=intRecCount%>"/>
<input type="hidden" name="txtActionType" id="txtActionType" value="<%=actionType%>"/>
<input type="hidden" id="txtActionTmp" value="<%=actionTypeTmp%>"/>

<!-- Query Based on main page fields -->
<input type="hidden" name="counrty" value="<%=pmTaskListTmpVb.getCounrty()%>"/>
<input type="hidden" name="leBook" value="<%=pmTaskListTmpVb.getLeBook()%>"/>
<input type="hidden" name="staffId" value="<%=pmTaskListTmpVb.getStaffId()%>"/>
<input type="hidden" name="staffName" value="<%=pmTaskListTmpVb.getStaffName()%>"/>
<input type="hidden" name="staffDesignation" value="<%=pmTaskListTmpVb.getStaffDesignation()%>"/>
<input type="hidden" name="staffDOJ" value="<%=pmTaskListTmpVb.getStaffDOJ()%>"/>
<input type="hidden" name="visionOUC" value="<%=pmTaskListTmpVb.getVisionOUC()%>"/>
<input type="hidden" name="visionOUCDesc" value="<%=pmTaskListTmpVb.getVisionOUCDesc()%>"/>
<input type="hidden" name="periodStart" value="<%=pmTaskListTmpVb.getPeriodStart()%>"/>
<input type="hidden" name="periodEnd" value="<%=pmTaskListTmpVb.getPeriodEnd()%>"/>
<input type="hidden" name="definitionId" value="<%=pmTaskListTmpVb.getDefinitionId()%>"/>
<input type="hidden" name="versionId" value="<%=pmTaskListTmpVb.getVersionId()%>"/>
<input type="hidden" name="appraiserId" value="<%=pmTaskListTmpVb.getAppraiserId()%>"/>
<input type="hidden" name="processMethod" value="<%=pmTaskListTmpVb.getProcessMethod()%>"/>
<input type="hidden" name="assessmentStatus" id="assessmentStatus" value=""/>
<input type="hidden" name="allowSelfAppraisal" id="txtAllowSelfAppraisalInd" value="<%=pmTaskListTmpVb.isAllowSelfAppraisal()%>"/>

		<table border="0" id="tableID" width="75%" cellpadding="0" cellspacing="1" style="padding-top: 0px">
			<tbody>
				<tr>
					<td nowrap id="tdID"><message:message code="staffId"/>&nbsp;</td>
					<td nowrap id="tdID" style="color: #29ABE1 !important"><%=pmTaskListTmpVb.getStaffId()%></td>
					<td nowrap id="tdID"><message:message code="stafName"/>&nbsp;</td>
					<td nowrap id="tdID" style="color: #29ABE1 !important"><%=pmTaskListTmpVb.getStaffName()%></td>
				</tr>
				<tr>
					<td nowrap id="tdID"><message:message code="designation"/>&nbsp;</td>
					<td nowrap id="tdID" style="color: #29ABE1 !important"><%=pmTaskListTmpVb.getStaffDesignation()%></td>
					<td nowrap id="tdID"><message:message code="staffDoj"/>&nbsp;</td>
					<td nowrap id="tdID" style="color: #29ABE1 !important"><%=pmTaskListTmpVb.getStaffDOJ()%></td>
				</tr>
				<tr>
					<td nowrap id="tdID"><message:message code="visionOUC"/>&nbsp;</td>
					<td nowrap id="tdID" style="color: #29ABE1 !important"><%=pmTaskListTmpVb.getVisionOUC()%></td>
					<td nowrap id="tdID"><message:message code="description"/>&nbsp;</td>
					<td nowrap id="tdID" style="color: #29ABE1 !important"><%=pmTaskListTmpVb.getVisionOUCDesc()%></td>
				</tr>
				<tr>
					<td nowrap id="tdID"><message:message code="assessmentPeriodFrom"/>&nbsp;</td>
					<td nowrap id="tdID" style="color: #29ABE1 !important"><%=pmTaskListTmpVb.getPeriodStart()%></td>
					<td nowrap id="tdID"><message:message code="To"/>&nbsp;</td>
					<td nowrap id="tdID" style="color: #29ABE1 !important"><%=pmTaskListTmpVb.getPeriodEnd()%></td>
				</tr>
			</tbody>
		</table>
	<div id="tabs2" style="margin-top:20px;margin-left:10px;">
	<div id="kpiRating" class="x-hide-display">
		 <table class="display1" id="gridtableID" style="width:120%;table-layout: fixed; overflow: hidden;">
            <thead>
                <tr>
				<th style="width:12%" class="ui-state-default" nowrap><message:message code="category"/></th>
				<th style="width:12%" class="ui-state-default" nowrap><message:message code="subCategory"/></th>
				<th style="width:18%" class="ui-state-default" nowrap><message:message code="kpiDescription" /></th>
		        <th style="width:5%" class="ui-state-default" nowrap><message:message code="weightage" /></th>
		        <th style="width:6%" class="ui-state-default" nowrap><message:message code="Target/Range" /></th>
		        <th style="width:9%" class="ui-state-default" nowrap><message:message code="actualScore" /></th>
		        <th style="width:9%" class="ui-state-default" nowrap><message:message code="computedWeightage" /></th>
		        <th style="width:7%" class="ui-state-default" nowrap><message:message code="achievements" /></th>
		        <th style="width:7%" class="ui-state-default" nowrap><message:message code="remarks" /></th>
		        <th style="width:7%" class="ui-state-default" nowrap><message:message code="selfAppraisal" /></th>
                </tr>
            </thead>
	        <tbody>
	        <%if (intRecCount > 0){
				for(Ctr=0; Ctr < arrListMain.size(); Ctr++){%>
				<tr id='<%=Ctr %>n' <%if(Ctr%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>>
				<%vObjMain = (KPIProcessDefinitionDetailsVb) arrListMain.get(Ctr);%>
				<input type="hidden" name="txtTarget<%=Ctr%>" id="txtTarget<%=Ctr%>" value="<%=vObjMain.getTarget()%>"/>
				<input type="hidden" id="txtWeightage<%=Ctr%>" value="<%=vObjMain.getWeightage()%>"/>
				<input type="hidden" id="txtTotalKpis" value="<%=arrListMain.size()%>"/>
				<input type="hidden" name="txtKpiId<%=Ctr%>" id="txtKpiId<%=Ctr%>" value="<%=vObjMain.getKpiId()%>"/>
				<input type="hidden" id="txtCategory<%=Ctr%>" value="<%=vObjMain.getCategory()%>"/>
				<input type="hidden" name="txtKpiType<%=Ctr%>" id="txtKpiType<%=Ctr%>" value="<%=vObjMain.getKpiType()%>"/>
				<input type="hidden" id="newRecord<%=Ctr%>" value="<%=vObjMain.isNewRecord()%>"/>
				<%if(Ctr==0){%>
					<input type="hidden" id="txtCategoryTmpFirst" value="<%=vObjMain.getCategory()%>"/>
				<%}%>
		<%if(ValidationUtil.isValid(vObjMain.getKpiIdDesc())){ %>
		<td id="t">
			<%for(NumSubTabVb numSubTabVb: categoryAC){
				if (vObjMain.getCategory() == numSubTabVb.getNumSubTab()){
					%><%=((numSubTabVb.getDescription().length()>35)?numSubTabVb.getDescription().substring(0, 35)+"..":numSubTabVb.getDescription())%>
			<%}}%>
		</td>
		<%}else{%>
		<td id="t" style="font-weight: bold !important;">
			<%for(NumSubTabVb numSubTabVb: categoryAC){
				if (vObjMain.getCategory() == numSubTabVb.getNumSubTab()){
					%><%=((numSubTabVb.getDescription().length()>35)?numSubTabVb.getDescription().substring(0, 35)+"..":numSubTabVb.getDescription())%>
			<%}}%>
		</td>
		<%} %>
		<%if(ValidationUtil.isValid(vObjMain.getKpiIdDesc())){ %>
		<td id="t">
			<%for(NumSubTabVb numSubTabVb: subCategoryAC){
				if (vObjMain.getSubCategory() == numSubTabVb.getNumSubTab()){
					%><%=((numSubTabVb.getDescription().length()>35)?numSubTabVb.getDescription().substring(0, 35)+"..":numSubTabVb.getDescription())%>
			<%}}%>
		</td>
		<%}else{%>
			<td id="t">
			</td>
		<%}%>
		<td id="t">
		<%if(ValidationUtil.isValid(vObjMain.getKpiIdDesc())){%>
			<a id="aID" title="<%=vObjMain.getKpiIdDesc()%>"><%=((vObjMain.getKpiIdDesc().length()>55)?vObjMain.getKpiIdDesc().substring(0, 55)+"..":vObjMain.getKpiIdDesc())%></a>
		<%}else{%>
			<a id="aID" ></a>
		<%}%>	
		</td>
		<%if(ValidationUtil.isValid(vObjMain.getKpiId())){ %>
			<td id="t" style="text-align: right;padding-right: 4px">
				<a id="txtWeightage<%=Ctr%>" style="text-align: right"><%=vObjMain.getWeightage()!=null?vObjMain.getWeightage():""%></a>
			</td>
		<%}else{%>
			<td id="t" style="text-align: right;font-weight: bold !important;padding-right: 4px">
				<a style="font-weight: bold !important;text-align: right;" id="txtWeightage<%=Ctr%>"><%=(!ValidationUtil.isValid(vObjMain.getWeightage()))?"":vObjMain.getWeightage()%></a>
			</td>
		<%} %>
		<td id="t" style="text-align: right;">
			<a id="aID" style="text-align: right"><%=(vObjMain.getDisplayTarget())!=null?vObjMain.getDisplayTarget():""%></a>
		</td>
		
		<%if(ValidationUtil.isValid(vObjMain.getKpiId())){
			if(vObjMain.getKpiType().equalsIgnoreCase("QL")){%>
			<td id="t" style="text-align: left;">
			<select  class="chosen-select" name="lstScore<%=Ctr%>" id="lstScore<%=Ctr%>" style="width:150px;" onchange="fnCalculate()">
			<%	templateDetails = (ArrayList)vObjMain.getTemplateDetails();
				 for (int ctr1 = 0; ctr1 < templateDetails.size(); ctr1++){
					 kpiTemplateDetailsVb = (KpiTemplateDetailsVb) templateDetails.get(ctr1);
					 if(vObjMain.getScore() == null){
					 	vObjMain.setScore("-1");
					 }
					 if (vObjMain.getScore().equalsIgnoreCase(kpiTemplateDetailsVb.getValue())){%>
						<option Selected value = "<%=kpiTemplateDetailsVb.getValue().trim()%>" >  <%=kpiTemplateDetailsVb.getCaption().trim()%></option>
					<%}else{%>	
					<option value = "<%=kpiTemplateDetailsVb.getValue().trim()%>" >  <%=kpiTemplateDetailsVb.getCaption().trim()%></option>
				<% }}%>
				</select>	
			<%}else{%>
				<td id="t" style="text-align: right;">				
				<a id="txtScore" name="lstScore<%=Ctr%>" style="text-align: right"><%=(vObjMain.getScore())!=null?vObjMain.getScore():""%></a>
			<%}
			}else{%>
			<td id="t" style="text-align: right;">
				<a id="aID"></a>
			<%}%>
			</td>
		<%if(ValidationUtil.isValid(vObjMain.getKpiId())){ %>
			<td id="t" style="text-align: right;padding-right: 4px">
				<input type="hidden" name="txtComputedValue<%=Ctr%>" id="txtComputedValue<%=Ctr%>" value="<%=vObjMain.getComputedValue()!=null?vObjMain.getComputedValue():""%>"/>
				<a id="txtComputedWeightage<%=Ctr%>" style="text-align: right"><%=(vObjMain.getComputedWeightage())!=null?vObjMain.getComputedWeightage():""%></a>
			</td>
		<%}else{%>
			<td id="t" style="text-align: right;font-weight: bold !important;padding-right: 4px">
					<a id="txtComputedWeightage<%=Ctr%>" style="font-weight: bold !important;text-align: right" id="aID"><%=(!ValidationUtil.isValid(vObjMain.getComputedWeightage()))?"":vObjMain.getComputedWeightage()%></a>
			</td>
		<%}%>
		<td id="t" title="<message:message code="doubleClick"/>">
		<%if(ValidationUtil.isValid(vObjMain.getKpiId())){ %>
		<input id = "txtAchievements<%=Ctr%>" name="txtAchievemets<%=Ctr%>" class="x-form-text x-form-field type" readonly="readonly" type="text" value="<%=vObjMain.getAchievements()!=null?vObjMain.getAchievements():""%>" style="cursor: pointer;border: none;background: none;width: 89%" ondblclick="fnDisplayPopUp(<%=Ctr%>,true)"></input>
		<%}else{%>
		<a id="aID"></a>
		<%}%>	
		</td>
		<td id="t" title="<message:message code="doubleClick"/>">
		<%if(ValidationUtil.isValid(vObjMain.getKpiId())){ %>
			<input name="txtRemarks<%=Ctr%>" class="x-form-text x-form-field type" readonly="readonly" type="text" value="<%=vObjMain.getRemarks()!=null?vObjMain.getRemarks():""%>" style="cursor: pointer;border: none;background: none;width: 89%" id="txtRemarks<%=Ctr%>" ondblclick="fnDisplayPopRemarks(<%=Ctr%>,true)"></input>
		</td>
		<%}else{%>
		<a id="aID"></a>
		<%}%>
		<td id="t" title="<message:message code="doubleClick"/>">
		<%if(ValidationUtil.isValid(vObjMain.getKpiId())){ %>
			<input id = "txtSelfAppraisal<%=Ctr%>" name="txtSelfAppraisal<%=Ctr%>" class="x-form-text x-form-field type" readonly="readonly" type="text" value="<%=vObjMain.getSelfAppraisal()!=null?vObjMain.getSelfAppraisal():""%>" style="cursor: pointer;border: none;background: none" id="txtRemarks<%=Ctr%>" ondblclick="fnDisplayPopSelfAppraisal(<%=Ctr%>,true)"></input>
		<%}else{%>
		<a id="aID"></a>
		<%}%>
		</td>
		<%}%>
		</tr>
		<%}else{
			Ctr = Ctr+2;
		%>
		<tr style="height: 22px !important">
			<td width="100%" colspan=12 align=center style="color:red;text-align:center;"><message:message code="sorryNoRecordsFound" /></td>
		</tr>
	<%}
	 
	if(intRecCount<21){
	  /* Ctr = Ctr+2; */
	  for(; Ctr<=20; Ctr++){%>
	  	<tr <%if(Ctr%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>>
	  	<td id="t">&nbsp;</td>
	    <td id="t">&nbsp;</td>
	    <td id="t">&nbsp;</td>
	    <td id="t">&nbsp;</td>
	    <td id="t">&nbsp;</td>
	    <td id="t">&nbsp;</td>
	    <td id="t">&nbsp;</td>
	    <td id="t">&nbsp;</td>
	    <td id="t">&nbsp;</td>
	    <td id="t">&nbsp;</td>
	   </tr>
	 <%}
	  } %> 
	</tbody>
	</table>
	</div>
	<div id="recommendations" class="x-hide-display">
	<div id="" style="width: 100%;height: 450px;overflow: auto;">
		<table border="0"  id="tableID"  width="100%" cellpadding="0" cellspacing="1">
			<tr>
				<td nowrap id="tdID"></td>
				<%if(pmTaskListTmpVb!=null && ValidationUtil.isValid(pmTaskListTmpVb.getMakerName())){%>
					<td nowrap id="tdID" colspan="2">
						<label style="color: #29ABE1 !important;font-weight: bold;">Level 2</label>
					</td>
				<%}%>
				<td nowrap id="tdID">
					<label style="color: #29ABE1 !important;font-weight: bold;">Level 1</label>
				</td>
				
			</tr>
			<tr>
				<td nowrap id="tdID"><message:message code="feedBack" /></td>
				<td id="tdID" colspan="2">
					<textarea name="feedBack" id="txtFeedBack" class="txt" style="background-color: white;border: 1px solid #29abe1;font-color= black;overflow: auto;border-width: 1px;"   cols="65" rows="6"><%=pmTaskListTmpVb.getFeedBack()!=null?pmTaskListTmpVb.getFeedBack():""%></textarea>
				</td>
				<%if(pmTaskListTmpVb!=null && ValidationUtil.isValid(pmTaskListTmpVb.getMakerName())){%>
					<td id="tdID" colspan="2">
						<textarea id="txtFeedBack1"  class="txt" readonly="readonly" style="background-color: white;border: 1px solid #29abe1;font-color= black;overflow: auto;border-width: 1px;"   cols="65" rows="6"><%=pmTaskListTmpVb.getFeedBackLevel1()!=null?pmTaskListTmpVb.getFeedBackLevel1():""%></textarea>
					</td>
				<%}%>
			</tr>
			<tr>
				<td nowrap id="tdID"><message:message code="actionPlan" /></td>
				<td id="tdID" colspan="2">
					<textarea name="actionPlan" id="txtActionPlan" class="txt" style="background-color: white;border: 1px solid #29abe1;font-color= black;overflow: auto;border-width: 1px;"  cols="65" rows="6"><%=pmTaskListTmpVb.getActionPlan()!=null?pmTaskListTmpVb.getActionPlan():""%></textarea>
				</td>
				<%if(pmTaskListTmpVb!=null && ValidationUtil.isValid(pmTaskListTmpVb.getMakerName())){%>
					<td id="tdID" colspan="2">
						<textarea id="txtActionPlan1" class="txt" readonly="readonly" style="background-color: white;border: 1px solid #29abe1;font-color= black;overflow: auto;border-width: 1px;"  cols="65" rows="6"><%=pmTaskListTmpVb.getActionPlanLevel1()!=null?pmTaskListTmpVb.getActionPlanLevel1():""%></textarea>
					</td>
				<%}%>
			</tr>
			<tr>
				<td nowrap id="tdID"><message:message code="trainingNeeds" /></td>
				<td id="tdID" colspan="2">
					<textarea name="trainingNeeds" id="txtTrainingNeeds" class="txt" style="background-color: white;border: 1px solid #29abe1;font-color= black;overflow: auto;border-width: 1px;"  cols="65" rows="6"><%=pmTaskListTmpVb.getTrainingNeeds()!=null?pmTaskListTmpVb.getTrainingNeeds():""%></textarea>
				</td>
				<%if(pmTaskListTmpVb!=null && ValidationUtil.isValid(pmTaskListTmpVb.getMakerName())){%>
					<td id="tdID" colspan="2">
						<textarea id="txtTrainingNeeds1" class="txt" readonly="readonly" style="background-color: white;border: 1px solid #29abe1;font-color= black;overflow: auto;border-width: 1px;"  cols="65" rows="6"><%=pmTaskListTmpVb.getTrainingNeedsLevel1()!=null?pmTaskListTmpVb.getTrainingNeedsLevel1():""%></textarea>
					</td>
				<%}%>
			</tr>
			<tr>
				<td nowrap id="tdID"><message:message code="comments" /></td>
				<td id="tdID" colspan="2">
					<textarea name="comments" id="txtComments" class="txt" style="background-color: white;border: 1px solid #29abe1;font-color= black;overflow: auto;border-width: 1px;"  cols="65" rows="6"><%=pmTaskListTmpVb.getComments()!=null?pmTaskListTmpVb.getComments():""%></textarea>
				</td>
				<%if(pmTaskListTmpVb!=null && ValidationUtil.isValid(pmTaskListTmpVb.getMakerName())){%>
					<td id="tdID" colspan="2">
						<textarea name="txtComments1" class="txt" readonly="readonly" style="background-color: white;border: 1px solid #29abe1;font-color= black;overflow: auto;border-width: 1px;"  cols="65" rows="6"><%=pmTaskListTmpVb.getGeneralCommentsLevel1()!=null?pmTaskListTmpVb.getGeneralCommentsLevel1():""%></textarea>
					</td>
				<%}%>
			</tr>
			<tr>
				<td nowrap id="tdID"><message:message code="appraiseeComments" /></td>
				<td id="tdID" colspan="2">
					<textarea name="query1" class="txt" style="background-color: white;border: 1px solid #29abe1;font-color= black;overflow: auto;border-width: 1px;" disabled="disabled" cols="65" rows="6"><%=pmTaskListTmpVb.getAppraiseeComments()!=null?pmTaskListTmpVb.getAppraiseeComments():""%></textarea>
				</td>
			</tr>
		</table>
		</div>
	</div>
</div>
<table border="0"  id="tableID"  width="20%" cellpadding="0" cellspacing="1">
	<tr>
	<td nowrap id="tdID"><message:message code="finalScore" /></td>
		<td id="tdID">
		<input type="text" style="background-color:white;width: 50px;font-weight: bolder !important;text-align: right;" autocomplete="off" size="25"  
		value="<%=(pmTaskListTmpVb.getFinalScore())!=null?pmTaskListTmpVb.getFinalScore():""%>" readonly="readonly" id="txtfinalScore" name="finalScore" class=" x-form-text x-form-field">
		<label style="font-weight: bolder !important;">%</label>
	</td>
	</tr>
</table>

<% if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length() > 0){
		if("F".equalsIgnoreCase(strSeverity)){%>
			<script>
			showAlert("<message:message code='error' javaScriptEscape='true' />", "<%=strResult%>", "error", '');			
			</script>	
	<%}else if("S".equalsIgnoreCase(strSeverity)){%>
			<script>
				$.msgBox({
				    title:"<message:message code='success' javaScriptEscape='true'/>",
				    content:"<%=strResult%>"
				});
				var limit = document.frmWorkFlowView.elements.length;
				for (i=0;i<limit;i++) {
						document.frmWorkFlowView.elements[i].disabled = true;
				}
			</script>
<%}}%>


<table id="btnOnlyClose" border="0" width="300" align="center">
<%if(actionType == "Clear"){%>
  <tr>
    <td></td>
    <td style="width:10%"></td>
    <td id="tdSave" > 
      <div align="center" id="imgSave">
       <a href="#" style="width: 30px" class="button add" title="<message:message code="save" />" onclick="buttonClickHandler('Save')"><message:message code="save"/></a>
      </div>
    </td>
    <td style="width:10%"></td>
    <td id="tdSubmit" > 
      <div align="center" id="imgSubmit" >
       <a href="#" style="width: 30px" class="button add" title="<message:message code="submit" />" onclick="buttonClickHandler('Submit')"><message:message code="submit" /></a>
      </div>
    </td>
    <td style="width:10%"></td>
    <td id="tdRejectrec" > 
      <div align="center" id="imgClose" >
       <a href="#" style="width: 30px" class="button reject" title="<message:message code="close" />" onclick="fnCloseAssessment()"><message:message code="close" /></a>
      </div>
    </td>
</tr>
<%}else{%>
 <tr>
<td style="width:10%"></td>
    <td id="tdRejectrec" > 
      <div align="center" id="imgClose" >
       <a href="#" style="width: 30px" class="button reject" title="<message:message code="close" />" onclick="fnCloseAssessment()"><message:message code="close" /></a>
      </div>
    </td>
</tr> 
<%}%>
</table>
</FORM>
</div>
<div id="Popupdiv1" style="background-color: white;height: 100%">
</div>
<style type="text/css">
input:disabled {
color:#CCC !important
}
ul.x-tab-strip-top{
background-image:none !important;
background-color:#FFFFFF !important;
}


.x-tab-panel-header{
border:none !important;
}
</style>


<div id="lightcontent" class="white_overlaycontentApp" style="display: none;top: 20%;border: 2px solid #005a89;border-top: none;z-index: 25">
 <div class="wowwindow-controlbar">
   <div onclick="lightDailog1PopClose();" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
   <div class="wowwindow-title"><message:message code="achievements" /></div>
  </div>
  <table border="0" width="100%" cellspacing=0 id="tableID">
   <tr style="padding-top: 0px">
    <textarea name="txtAcheievementsPop" id="txtAcheievementsPop" class="txt" style="font-color= black;overflow: auto;border: none" id="txtQuery1" cols="60" rows="12"></textarea>
   </tr>
 </table>
 <div id="btnSaveClose"  style="background-color: #D4EEF9 !important;">
  <table border="0" width="200" align="center" style="background-color: #D4EEF9 !important">
    <tr>
      <td id="tdApproverec" width="70">
        <div align="center" id="imgSave1">
         <a href="#" style="width: 30px" class="button approve" onclick="fnCloseComments()" id="buttonSave" title="<message:message code="ok"/>"><message:message code="ok" /></a>
        </div>
      </td>
  </tr>
  </table>
 </div> 
  </div>
  <div id="fadecontent" class="black_overlaycontent"></div>
  
  <div id="lightcontentRemark" class="white_overlaycontentApp" style="display: none;top: 20%;border: 2px solid #005a89;border-top: none;z-index: 25">
 <div class="wowwindow-controlbar">
   <div onclick="lightDailog1PopClose();" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
   <div class="wowwindow-title"><message:message code="remarks" /></div>
  </div>
  <table border="0" width="100%" cellspacing=0 id="tableID">
   <tr style="padding-top: 0px">
    <textarea name="txtRemarksPop" id="txtRemarksPop" class="txt" style="font-color= black;overflow: auto;border: none" cols="60" rows="12"></textarea>
   </tr>
 </table>
 <div id="btnSaveClose"  style="background-color: #D4EEF9 !important;">
  <table border="0" width="200" align="center" style="background-color: #D4EEF9 !important">
    <tr>
      <td id="tdApproverec" width="70">
        <div align="center" id="imgSave1">
         <a href="#" style="width: 30px" class="button approve" onclick="fnCloseRemarks()" id="buttonSave" title="<message:message code="ok"/>"><message:message code="ok" /></a>
        </div>
      </td>
  </tr>
  </table>
 </div> 
  </div>
  <div id="fadecontentRemark" class="black_overlaycontent"></div>
  
  <div id="lightcontentSelf" class="white_overlaycontentApp" style="display: none;top: 20%;border: 2px solid #005a89;border-top: none;z-index: 25">
 <div class="wowwindow-controlbar">
   <div onclick="lightDailog1PopClose();" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
   <div class="wowwindow-title"><message:message code="selfAppraisal" /></div>
  </div>
  <table border="0" width="100%" cellspacing=0 id="tableID">
   <tr style="padding-top: 0px">
    <textarea name="txtSelfAppraisalPop" readonly="readonly" id="txtSelfAppraisalPop" class="txt" style="font-color= black;overflow: auto;border: none;background-color: white" cols="60" rows="12"></textarea>
   </tr>
 </table>
 <div id="btnSaveClose"  style="background-color: #D4EEF9 !important;">
  <table border="0" width="200" align="center" style="background-color: #D4EEF9 !important">
    <tr>
      <td id="tdApproverec" width="70">
        <div align="center" id="imgSave1">
         <a href="#" style="width: 30px" class="button approve" onclick="fnCloseSelfAppraisal()" id="buttonSave" title="<message:message code="ok"/>"><message:message code="ok" /></a>
        </div>
      </td>
  </tr>
  </table>
 </div> 
  </div>
  <div id="fadecontentSelf" class="black_overlaycontent"></div>
  
<style>

.chosen-container-single .chosen-single {
    border: 0px solid #29abe1;
    border-radius: 5px;
    color: #000;
    display: block;
    font-weight: normal;
    height: 23px;
    line-height: 24px;
    overflow: hidden;
    padding: 0 4px;
    position: relative;
    text-decoration: none;
    white-space: nowrap;
}
.white_overlaycontentApp{
    z-index: 25 !important;
	background-color: #FFFFFF;
    border-top:none;
    display: none;
    left:30%; 
    max-width: 856px;
    min-width: 33%;
    position: absolute;
    right: 0;
    top: 5%;
    width: 185px; 
}
</style>