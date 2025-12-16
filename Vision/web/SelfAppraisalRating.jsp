<%@page import="com.vision.util.*"%>
<%@page import="com.vision.vb.PMTaskListVb"%>
<%@page import="com.vision.vb.KPIProcessDefinitionDetailsVb"%>
<%@page import="org.apache.xmlbeans.impl.xb.xsdschema.Public"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.vb.AppraisalStatusReportVb"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.wb.AppraisalStatusReportWb"%>
<%@page import="com.vision.vb.VisionUsersVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<script src="js/jquery-ui.js"></script>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<%@taglib uri="http://www.springframework.org/tags" prefix="message"%>
<%/* JSP Variables Initialisation */
  	String strResult       = "";
  	ArrayList arrListMain  = null;
  	long intMaker           = 0;
  	int intApproveEnabling = 0;
  	int intRecCount        = 0;
  	int Ctr                = 0;
  	String strSeverity = "";
  	String actionType = "Clear";
  	int pageSize = 20;
  	VisionUsersVb visionUsersVb = new VisionUsersVb();
  	String strArrFlag[]    = null;
	String strLastMove     = "NEXT";
	int intDisplaySize     = 50;
	int intPreviousCount   = 0;
	int intNextCount       = 0;
	PMTaskListVb vObjMain = null;
	KPIProcessDefinitionDetailsVb vObjTemp = null;
	ArrayList<NumSubTabVb> appraiserStatusAC = null;
	NumSubTabVb vObjNumTab = new NumSubTabVb();
	HttpSession httpses = request.getSession();
	ArrayList<NumSubTabVb> categoryAC = null;
	ArrayList<NumSubTabVb> subCategoryAC = null;
	ArrayList<NumSubTabVb> statusArrayC = null;
	ExceptionCode exceptionCode = null;
	if(session.getAttribute("userDetails")!=null)
		visionUsersVb = (VisionUsersVb)session.getAttribute("userDetails");
 	if(request.getAttribute("queryRatingDetail") != null){
		exceptionCode = (ExceptionCode)request.getAttribute("queryRatingDetail");
		arrListMain = (ArrayList)exceptionCode.getResponse();
		intRecCount = arrListMain.size();
		vObjMain = (PMTaskListVb)exceptionCode.getOtherInfo();
		ArrayList collTemp = (ArrayList)exceptionCode.getRequest();
		statusArrayC = (ArrayList)collTemp.get(0);
		categoryAC = (ArrayList)collTemp.get(1);
		subCategoryAC = (ArrayList)collTemp.get(2);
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
	}
	if(session.getAttribute("tmpSelfAssessValues")!=null){
		exceptionCode = (ExceptionCode)session.getAttribute("tmpSelfAssessValues");
		arrListMain = (ArrayList)exceptionCode.getResponse();
		intRecCount = arrListMain.size();
		vObjMain = (PMTaskListVb)exceptionCode.getOtherInfo();
		ArrayList collTemp = (ArrayList)exceptionCode.getRequest();
		statusArrayC = (ArrayList)collTemp.get(0);
		categoryAC = (ArrayList)collTemp.get(1);
		subCategoryAC = (ArrayList)collTemp.get(2);
	}
	if (request.getAttribute("selfAppraisalResultHandler") != null) {
		exceptionCode = (ExceptionCode) request.getAttribute("selfAppraisalResultHandler");
		strResult = exceptionCode.getErrorMsg();
		strResult = strResult.replace("'", "");
		strResult = strResult.replace('"', ' ');
		strResult = strResult.replaceAll("  ", "");
		strResult = strResult.trim();
		 
		/* arrListMain = (ArrayList)exceptionCode.getResponse();
		intRecCount = arrListMain.size();
		vObjMain = (PMTaskListVb)exceptionCode.getOtherInfo();
		if (arrListMain != null) {
			intRecCount = arrListMain.size();
		} */
		if (exceptionCode.getErrorCode() == 1) {
			strSeverity = "S";
		} else {
			strSeverity = "F";
			if (strResult.indexOf("]; ORA-") > 0)
				strResult = strResult.substring(0,
						strResult.indexOf("]; ORA-"));
		}
		actionType = "Save";
	}
	 	long totalRows = vObjMain.getTotalRows();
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
        	$('.white_overlaycontentApp').toggleClass("expand1");
        }else{
        	$('.white_overlaycontentApp').toggleClass("expand");
        }
        $('#lightcontent').removeAttr('style');
        $('#lightcontent').css('display','block');
        $('#lightcontent').css('cursor','move');
        $('#lightcontent').css('z-index','1002');
        
    });
});

$( "#lightcontentSelection" ).draggable({ handle: ".wowwindow-controlbar" });
$( "#lightcontentSelf" ).draggable({ handle: ".wowwindow-controlbar" });
function fnCloseReport(){
	document.getElementById('lightcontentSelection').style.display='none';
 	document.getElementById('fadecontentSelection').style.display='none';
 	document.getElementById('lightcontent').style.display='none';
 	document.getElementById('fadecontent').style.display='none';
 	fnQuery();
 	$('body > #commonOverlay').remove();
}
function fnSubmit(){
	var kpiCount = document.frmSelfAppraisal.txtOffsetKpi.value;
	var rejectedCount = 0;
	for (intidx = 0 ; intidx < kpiCount ; intidx++){
		if(stringHasValue(document.getElementById('txtKpiId'+ intidx).value)){
			if(document.getElementById('txtReviewStatus'+ intidx).value == '0'){
				tabs.setActiveTab(0);
				showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertStatus' javaScriptEscape='true' />", 'error', "txtReviewStatus"+ intidx);
				return false;
			}
			if(document.getElementById('txtReviewStatus'+ intidx).value == '2'){
				if(!stringHasValue(document.getElementById('txtSelfAppraisal'+intidx).value)){
					tabs.setActiveTab(0);
					showAlert("<message:message code='selfAppraisal' javaScriptEscape='true' />", "<message:message code='alertPleaseentervalueforSelfAppraisalComments' javaScriptEscape='true' />", 'error', 'txtSelfAppraisal'+ intidx);
					return false;
				}		
			}
			if(document.getElementById('txtReviewStatus'+ intidx).value == '2'){
				rejectedCount = rejectedCount+1;
			}
		}
	}
	if(!stringHasValue(document.getElementById('txtAppraiseReviewComments').value)){
		showAlert("<message:message code='appraiseeComments' javaScriptEscape='true' />", "<message:message code='alertPleaseentervalueforAppraiseeComments' javaScriptEscape='true' />", "error", 'txtAppraiseReviewComments');
		tabs.setActiveTab(1);
		return false;
	}
	if(rejectedCount > 0){
				document.getElementById('assessmentStatus').value=5;
	}else{
		document.getElementById('assessmentStatus').value=3;
	}
	
	var queryString='';
	queryString = $("#frmSelfAppraisal").serialize();
	
	var kpiCount = document.frmSelfAppraisal.txtOffsetKpi.value;
	
	for (intidx = 0 ; intidx < kpiCount ; intidx++){
		var weightageTmp=$('#gridtableID > tbody > tr > td#t > #txtWeightage'+intidx).html();
		var compWeig=$('#txtComputedWeightage'+intidx).html();
		queryString=queryString+'&txtWeightage'+intidx+'='+weightageTmp;
		queryString=queryString+'&txtComputedWeightage'+intidx+'='+compWeig;
	}
	
	if(ajx_req1){
 	  	ajx_req1.abort();
    }
 	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'submitSelfAppraisal.html?',
 	    data : queryString,
 		 	 type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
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
	
	
	/* 
	
	document.frmSelfAppraisal.action="submitSelfAppraisal.html";
	document.frmSelfAppraisal.method="POST";
	document.frmSelfAppraisal.submit(); */	
}
var tabs;
$(document).ready(function() {
	tabs = new Ext.TabPanel({
        renderTo: 'tabs3',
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
	 document.getElementById('tabs3').style.display='block';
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
    
    tabs.getItem('tab1').on('activate', function(){
		 	if(document.getElementById('gridtableID_wrapper')){
			 	if(document.getElementById('gridtableID_wrapper').length=="0"){
					activeGrid(1);
			 	}	
		 	}else{
				activeGrid(1);
			}
		 buildScheduleDetailsDataT.fnAdjustColumnSizing(false);
		 var t = setTimeout(function () { buildScheduleDetailsDataT.fnAdjustColumnSizing(false);}, 100);
	});
	if($('#txtActionTypeTmp').val() == 'Save'){
	    tabs.getItem('tab1').disable();
	    tabs.getItem('tab2').disable();
	}
});
function fnOpenComments(commentIndex,kpi){
	document.getElementById('lightcontent').style.display='block';
		$('#lightcontent > #btnSaveClose > table > tbody > tr > td > div#imgSave1 > a').attr('onClick', 'fnCloseComments('+commentIndex+',true)');
		document.getElementById('txtCommentsPop').value = document.getElementById('txtComments'+commentIndex+'').value;
}
function fnCloseComments(commentIndex,kpi){
	document.getElementById('lightcontent').style.display='none';
	document.getElementById('txtComments'+commentIndex+'').value=document.getElementById('txtCommentsPop').value;
	document.getElementById('txtCommentsPop').value="";
}
function lightDailog1PopClose(){
	document.getElementById('lightcontent').style.display='none';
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
function activeGrid(gridID){

	var cen=$('#center').parent().height();

	if(gridID=="1"){
		gridID="gridtableID";
		var cen=$('#center').parent().height();
		var tabH=$('#frmSelfAppraisal > #tableID').height();
		
		var divCen=cen-(tabH+200);
		buildScheduleDetailsDataT= $('#kpiRating > #gridtableID').dataTable( {
				"scrollY":""+divCen+"px",
		 		"scrollCollapse": true,
				"paging": false,
				"searching": false,
				"info": false,
				"ordering": false,
				"destroy": false,
				"bAutoWidth": false,
				"sScrollX": "100%",
			    "sScrollXInner": "150%",
		        "columns": [
		              { width: "12%" },
		              { width: "12%" },
		              { width: "18%" },
		              { width: "5%" },
		              { width: "6%" },
		              { width: "10%" },
		              { width: "7%" },
		              { width: "7%" },
		              { width: "7%" },
		              { width: "7%" },
		              { width: "8%" }
		              ]
			});
	}
}
</script>

<div class="wowwindow-controlbar">
	<div class="close" style="cursor:pointer;margin-top:5px;" onClick="fnCloseReport();"></div>
	<div class="wowwindow-title"><th class="ui-state-default" nowrap><message:message code="performanceAppraisalRating"/></th></div>
 </div>
<div class="slidingDivSelection" style="display: block;width: 100%;height: 100%;position: 5px;overflow: auto;border:0px !important;padding-bottom:0px">
<FORM NAME="frmSelfAppraisal" METHOD="POST" id="frmSelfAppraisal">
<!-- Pagination Perpose -->
<input type="hidden" name="currentPage" id="txtCurrentPage" value="<%=vObjMain.getCurrentPage()%>"/>
<input type="hidden" name="totalRows" id="txtTotalRows" value="<%=vObjMain.getTotalRows()%>"/>
<input type="hidden" name="internalStatus" id="txtInternalStatus" value="<%=vObjMain.getInternalStatus()%>"/>
<input type="hidden" name="txtRecodCount" value="<%=intRecCount%>"/>
<input type= "hidden" name="txtOffsetKpi" value="<%=intRecCount%>"/>
<input type= "hidden" name="processMethod" value="<%=vObjMain.getProcessMethod()%>"/>
<input type= "hidden" name="assessmentStatus" id="assessmentStatus" value=""/>

<!-- Query Based on main page fields -->
<input type="hidden" name="counrty" value="<%=vObjMain.getCounrty()%>"/>
<input type="hidden" name="leBook" value="<%=vObjMain.getLeBook()%>"/>
<input type="hidden" name="staffId" value="<%=vObjMain.getStaffId()%>"/>
<input type="hidden" name="definitionId" value="<%=vObjMain.getDefinitionId()%>"/>
<input type="hidden" name="versionId" value="<%=vObjMain.getVersionId()%>"/>
<input type="hidden" name="appraiserId" value="<%=vObjMain.getAppraiserId()%>"/>
<input type="hidden" name="appraiserName" value="<%=vObjMain.getAppraiserName()%>"/>
<input type="hidden" name="appraiserDesignation" value="<%=vObjMain.getAppraiserDesignation()%>"/>
<input type="hidden" name="visionOUC" value="<%=vObjMain.getVisionOUC()%>"/>
<input type="hidden" name="visionOUCDesc" value="<%=vObjMain.getVisionOUCDesc()%>"/>
<input type="hidden" name="periodStart" value="<%=vObjMain.getPeriodStart()%>"/>
<input type="hidden" name="periodEnd" value="<%=vObjMain.getPeriodEnd()%>"/>
<input type="hidden" id="txtActionTypeTmp" value="<%=actionType%>"/>


		<table border="0" id="tableID" width="75%" cellpadding="0" cellspacing="1" style="padding-top:0px !important;">
			<tbody>
				<tr>
					<td nowrap><message:message code="appraiserId"/>&nbsp;</td>
					<td nowrap style="color: #29ABE1 !important"><%=vObjMain.getAppraiserId()%></td>
					<td nowrap ><message:message code="appraiserName"/>&nbsp;</td>
					<td nowrap style="color: #29ABE1 !important"><%=vObjMain.getAppraiserName()%></td>
				</tr>
				<tr>
					<td nowrap id="tdID"><message:message code="designation"/>&nbsp;</td>
					<td nowrap id="tdID" style="color: #29ABE1 !important"><%=vObjMain.getAppraiserDesignation()%></td>
				</tr>
				<tr>
					<td nowrap id="tdID"><message:message code="visionOUC"/>&nbsp;</td>
					<td nowrap id="tdID" style="color: #29ABE1 !important"><%=vObjMain.getVisionOUC()%></td>
					<td nowrap id="tdID"><message:message code="description"/>&nbsp;</td>
					<td nowrap id="tdID" style="color: #29ABE1 !important"><%=vObjMain.getVisionOUCDesc()%></td>
				</tr>
				<tr>
					<td nowrap id="tdID"><message:message code="assessmentPeriodFrom"/>&nbsp;</td>
					<td nowrap id="tdID" style="color: #29ABE1 !important"><%=vObjMain.getPeriodStart()%></td>
					<td nowrap id="tdID"><message:message code="To"/>&nbsp;</td>
					<td nowrap id="tdID" style="color: #29ABE1 !important"><%=vObjMain.getPeriodEnd()%></td>
				</tr>
			</tbody>
		</table>
	<div id="tabs3" style="margin-top:10px;margin-left:10px;">
	<div id="kpiRating" class="x-hide-display">
		 <table class="display" id="gridtableID" style="width:150%;table-layout: fixed; overflow: hidden;">
            <thead>
                <tr>
				<th style="width:12%" class="ui-state-default" nowrap><message:message code="category"/></th>
				<th style="width:12%" class="ui-state-default" nowrap><message:message code="subCategory"/></th>
				<th style="width:18%" class="ui-state-default" nowrap><message:message code="kpiDescription" /></th>
		        <th style="width:5%" class="ui-state-default" nowrap><message:message code="weightage" /></th>
		        <th style="width:6%" class="ui-state-default" nowrap><message:message code="Target/Range" /></th>
		        <th style="width:10%" class="ui-state-default" nowrap><message:message code="actualScore" /></th>
		        <th style="width:7%" class="ui-state-default" nowrap><message:message code="computedWeightage" /></th>
		        <th style="width:7%" class="ui-state-default" nowrap><message:message code="achievements" /></th>
		        <th style="width:7%" class="ui-state-default" nowrap><message:message code="remarks" /></th>
		        <th style="width:7%" class="ui-state-default" nowrap><message:message code="selfAppraisal" /></th>
		        <th style="width:8%" class="ui-state-default" nowrap><message:message code="status" /></th>
                </tr>
            </thead>
	        <tbody>
	        <%if (intRecCount > 0){
				for(Ctr=0; Ctr < arrListMain.size(); Ctr++){%>
				<tr id='<%=Ctr %>n' <%if(Ctr%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>>
				<%vObjTemp = (KPIProcessDefinitionDetailsVb) arrListMain.get(Ctr);%>
				<input type="hidden" name="txtKpiId<%=Ctr %>" id="txtKpiId<%=Ctr%>" value="<%=vObjTemp.getKpiId()%>"/>
				<input type="hidden" name="txtTarget<%=Ctr%>" id="txtTarget<%=Ctr%>" value="<%=vObjTemp.getTarget()%>"/>
				<input type="hidden" id="txtWeightage<%=Ctr%>" value="<%=vObjTemp.getWeightage()%>"/>
				<input type="hidden" id="txtCategory<%=Ctr%>" value="<%=vObjTemp.getCategory()%>"/>
				<input type="hidden" name="txtKpiType<%=Ctr%>" id="txtKpiType<%=Ctr%>" value="<%=vObjTemp.getKpiType()%>"/>
				<input type="hidden" id="newRecord<%=Ctr%>" value="<%=vObjTemp.isNewRecord()%>"/>
				
				
		<%if(ValidationUtil.isValid(vObjTemp.getKpiId())){ %>
		<td id="t" style="padding-left:4px">
			<%for(NumSubTabVb numSubTabVb: categoryAC){
				if (vObjTemp.getCategory() == numSubTabVb.getNumSubTab()){
					%><%=numSubTabVb.getDescription().trim()%>
			<%}}%>
		</td>
		<%}else{%>
		<td id="t" style="font-weight: bold !important;padding-left:4px"">
			<%for(NumSubTabVb numSubTabVb: categoryAC){
				if (vObjTemp.getCategory() == numSubTabVb.getNumSubTab()){
					%><%=numSubTabVb.getDescription().trim()%>
			<%}}%>
		</td>
		<%} %>
		<%if(ValidationUtil.isValid(vObjTemp.getKpiIdDesc())){ %>
		<td id="t" style="padding-left: 4px">
			<%for(NumSubTabVb numSubTabVb: subCategoryAC){
				if (vObjTemp.getSubCategory() == numSubTabVb.getNumSubTab()){
					%><%=((numSubTabVb.getDescription().length()>35)?numSubTabVb.getDescription().substring(0, 35)+"..":numSubTabVb.getDescription())%>
			<%}}%>
		</td>
		<%}else{%>
			<td id="t">
			</td>
		<%}%>
		<td id="t">
		<%if(ValidationUtil.isValid(vObjTemp.getKpiIdDesc())){%>
			<a id="aID" title="<%=vObjTemp.getKpiIdDesc()%>"><%=((vObjTemp.getKpiIdDesc().length()>55)?vObjTemp.getKpiIdDesc().substring(0, 55)+"..":vObjTemp.getKpiIdDesc())%></a>
		<%}else{%>
			<a id="aID" ></a>
		<%}%>	
		</td>
		<%if(ValidationUtil.isValid(vObjTemp.getKpiId())){ %>
			<td id="t" style="text-align: right;padding-right: 4px">
				<a id="txtWeightage<%=Ctr%>" style="text-align: right"><%=vObjTemp.getWeightage()%></a>
			</td>
		<%}else{%>
			<td id="t" style="text-align: right;padding-right: 4px">
				<a style="font-weight: bold !important;text-align: right;" id="txtWeightage<%=Ctr%>"><%=vObjTemp.getWeightage()!=null?vObjTemp.getWeightage():""%></a>
			</td>
		<%} %>
		<td id="t" style="text-align: right;">
			<a id="aID" style="text-align: right"><%=(vObjTemp.getDisplayTarget())!=null?vObjTemp.getDisplayTarget():""%></a>
		</td>
		<td id="t" style="text-align: right">
			<a id="aID" style="text-align: right"><%=(vObjTemp.getScore())!=null?vObjTemp.getScore():""%></a>
		</td>
		<%if(ValidationUtil.isValid(vObjTemp.getKpiId())){ %>
			<td id="t" style="text-align: right;padding-right: 4px">
				<input type="hidden" name="txtComputedValue<%=Ctr%>" id="txtComputedValue<%=Ctr%>" value="<%=vObjTemp.getComputedValue()!=null?vObjTemp.getComputedValue():""%>"/>
				<a id="txtComputedWeightage<%=Ctr%>" style="text-align: right"><%=(vObjTemp.getComputedWeightage())!=null?vObjTemp.getComputedWeightage():""%></a>
			</td>
		<%}else{%>
			<td id="t" style="text-align: right;font-weight: bold !important;padding-right: 4px">
					<a id="txtComputedWeightage<%=Ctr%>" style="font-weight: bold !important;text-align: right" id="aID"><%=(!ValidationUtil.isValid(vObjTemp.getComputedWeightage()))?"":vObjTemp.getComputedWeightage()%></a>
			</td>
		<%}%>		<td id="t" title="<message:message code="doubleClick"/>">
		<%if(ValidationUtil.isValid(vObjTemp.getKpiId())){ %>
		<input id = "txtAchievements<%=Ctr%>" name="txtAchievemets<%=Ctr%>" class="x-form-text x-form-field type" readonly="readonly" type="text" value="<%=vObjTemp.getAchievements()!=null?vObjTemp.getAchievements():""%>" style="cursor: pointer;border: none;background: none;width: 89%" ondblclick="fnDisplayPopUp(<%=Ctr%>,true)"></input>
		<%}else{%>
		<a id="aID"></a>
		<%}%>	
		</td>
		<td id="t" title="<message:message code="doubleClick"/>">
		<%if(ValidationUtil.isValid(vObjTemp.getKpiId())){ %>
			<input name="txtRemarks<%=Ctr%>" class="x-form-text x-form-field type" readonly="readonly" type="text" value="<%=vObjTemp.getRemarks()!=null?vObjTemp.getRemarks():""%>" style="cursor: pointer;border: none;background: none;width: 89%" id="txtRemarks<%=Ctr%>" ondblclick="fnDisplayPopRemarks(<%=Ctr%>,true)"></input>
		</td>
		<%}else{%>
		<a id="aID"></a>
		<%}%>
		<td id="t" title="<message:message code="doubleClick"/>">
		<%if(ValidationUtil.isValid(vObjTemp.getKpiId())){ %>
			<input id = "txtSelfAppraisal<%=Ctr%>" name="txtSelfAppraisal<%=Ctr%>" class="x-form-text x-form-field type" readonly="readonly" type="text" value="<%=vObjTemp.getSelfAppraisal()!=null?vObjTemp.getSelfAppraisal():""%>" style="cursor: pointer;border: none;background: none;width: 89%" id="txtRemarks<%=Ctr%>" ondblclick="fnDisplayPopSelfAppraisal(<%=Ctr%>,true)"></input>
		<%}else{%>
		<a id="aID"></a>
		<%}%>
		</td>
		<td id="t" style="text-align: right;">
			<%if(ValidationUtil.isValid(vObjTemp.getKpiId())){%>
			<select class='chosen-select' name="txtReviewStatus<%=Ctr%>" id="txtReviewStatus<%=Ctr%>" style="width:100%;">
	       		<% for (int bal = 0; bal < statusArrayC.size(); bal++){
				vObjNumTab = (NumSubTabVb) statusArrayC.get(bal);
				if (vObjTemp.getAppraiseeReviewStatus()== vObjNumTab.getNumSubTab()){%>
				<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
				<%}else{%>
				<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
				<%}}%>
			</select>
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
	  Ctr = Ctr+2;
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
	    <td id="t">&nbsp;</td>
	   </tr>
	 <%}
	  } %> 
	</tbody>
	</table>
	</div>
	<div id="recommendations" class="x-hide-display">
	<div id="" style="width: 100%;height: 460px;overflow: auto;">
		<table border="0"  id="tableID"  width="90%" cellpadding="0" cellspacing="1">
			<tr>
			<td nowrap id="tdID"></td>
			<td nowrap id="tdID" colspan="2">
				<label style="color: #29ABE1 !important;font-weight: bold;">Level 1</label>
			</td>
			<%if(ValidationUtil.isValidId(vObjMain.getMakerName())){%>
				<td nowrap id="tdID">
					<label style="color: #29ABE1 !important;font-weight: bold;">Level 2</label>
				</td>
			<%}%>
			</tr>
			<tr>
				<td nowrap id="tdID"><message:message code="feedBack" /></td>
				<td id="tdID" colspan="2">
					<textarea name="feedBack" class="txt" style="background-color: white;border: 1px solid #29abe1;font-color= black;overflow: auto;border-width: 1px;"  disabled="disabled" cols="65" rows="6"><%=vObjMain.getFeedBack()!=null?vObjMain.getFeedBack():""%></textarea>
				</td>
				<%if(ValidationUtil.isValidId(vObjMain.getMakerName())){%>
					<td id="tdID" colspan="2">
						<textarea class="txt" style="background-color: white;border: 1px solid #29abe1;font-color= black;overflow: auto;border-width: 1px;"  disabled="disabled" cols="65" rows="6"><%=vObjMain.getFeedBackLevel1()!=null?vObjMain.getFeedBackLevel1():""%></textarea>
					</td>
				<%}%>
			</tr>
			<tr>
				<td nowrap id="tdID"><message:message code="actionPlan" /></td>
				<td id="tdID" colspan="2">
					<textarea name="actionPlan" class="txt" style="background-color: white;border: 1px solid #29abe1;font-color= black;overflow: auto;border-width: 1px;" disabled="disabled" cols="65" rows="6"><%=vObjMain.getActionPlan()!=null?vObjMain.getActionPlan():""%></textarea>
				</td>
				<%if(ValidationUtil.isValidId(vObjMain.getMakerName())){%>
					<td id="tdID" colspan="2">
						<textarea name="query1" class="txt" style="background-color: white;border: 1px solid #29abe1;font-color= black;overflow: auto;border-width: 1px;" disabled="disabled" cols="65" rows="6"><%=vObjMain.getActionPlanLevel1()!=null?vObjMain.getActionPlanLevel1():""%></textarea>
					</td>
				<%}%>
			</tr>
			<tr>
				<td nowrap id="tdID"><message:message code="trainingNeeds" /></td>
				<td id="tdID" colspan="2">
					<textarea name="trainingNeeds" class="txt" style="background-color: white;border: 1px solid #29abe1;font-color= black;overflow: auto;border-width: 1px;" disabled="disabled" cols="65" rows="6"><%=vObjMain.getTrainingNeeds()!=null?vObjMain.getTrainingNeeds():""%></textarea>
				</td>
				<%if(ValidationUtil.isValidId(vObjMain.getMakerName())){%>
					<td id="tdID" colspan="2">
						<textarea name="query1" class="txt" style="background-color: white;border: 1px solid #29abe1;font-color= black;overflow: auto;border-width: 1px;" disabled="disabled" cols="65" rows="6"><%=vObjMain.getTrainingNeedsLevel1()!=null?vObjMain.getTrainingNeedsLevel1():""%></textarea>
					</td>
				<%}%>
			</tr>
			<tr>
				<td nowrap id="tdID"><message:message code="comments" /></td>
				<td id="tdID" colspan="2">
					<textarea name=comments class="txt" style="background-color: white;border: 1px solid #29abe1;font-color= black;overflow: auto;border-width: 1px;" disabled="disabled" cols="65" rows="6"><%=vObjMain.getComments()!=null?vObjMain.getComments():""%></textarea>
				</td>
				<%if(ValidationUtil.isValidId(vObjMain.getMakerName())){%>
					<td id="tdID" colspan="2">
						<textarea name="query1" class="txt" style="background-color: white;border: 1px solid #29abe1;font-color= black;overflow: auto;border-width: 1px;" disabled="disabled" cols="65" rows="6"><%=vObjMain.getGeneralCommentsLevel1()!=null?vObjMain.getGeneralCommentsLevel1():""%></textarea>
					</td>
				<%}%>
			</tr>
			<tr>
				<td nowrap id="tdID"><message:message code="appraiseeComments" /></td>
				<td id="tdID" colspan="2">
					<textarea name="appraiseeComments" id="txtAppraiseReviewComments" class="txt" style="background-color: white;border: 1px solid #29abe1;font-color= black;overflow: auto;border-width: 1px;" cols="65" rows="6"><%=vObjMain.getAppraiseeComments()!=null?vObjMain.getAppraiseeComments():""%></textarea>
				</td>
			</tr>
		</table>
	</div>
	</div>
	</div>
	</form>
<table border="0"  id="tableID" style="padding-top: 10px;padding-bottom: 10px"  width="20%" cellpadding="0" cellspacing="1">
	<tr>
	<td nowrap><message:message code="finalScore" /></td>
		<td>
		<input type="text" style="width: 50px;font-weight: bolder !important;text-align: right;" autocomplete="off" size="25"  
		value="<%=(vObjMain.getFinalScore())!=null?vObjMain.getFinalScore():""%>" readonly="readonly" id="txtfinalScore" name="finalScore" class=" x-form-text x-form-field">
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
				var limit = document.frmSelfAppraisal.elements.length;
				for (i=0;i<limit;i++) {
						document.frmSelfAppraisal.elements[i].disabled = true;
				}
			</script>
<%}}%>

<div style="background-color: #D4EEF9 !important;">
<table id="btnOnlyClose" border="0" width="220" align="center">
<%if(actionType == "Clear"){%>
  <tr>
    <td></td>
    <td style="width:10%"></td>
    <td id="tdSubmit" > 
      <div align="center" id="imgSubmit" >
       <a href="#" style="width: 30px" class="button add" title="<message:message code="submit" />" onclick="fnSubmit()"><message:message code="submit" /></a>
      </div>
    </td>
    <td style="width:10%"></td>
    <td id="tdClose" > 
      <div align="center" id="imgClose" >
       <a href="#" style="width: 30px" class="button reject" title="<message:message code="close" />" onclick="fnCloseReport()"><message:message code="close" /></a>
      </div>
    </td>
</tr>
<%}else{%>
<tr>
<td id="tdClose" > 
      <div align="center" id="imgClose" >
       <a href="#" style="width: 30px" class="button reject" title="<message:message code="close" />" onclick="fnCloseReport()"><message:message code="close" /></a>
      </div>
    </td>
<%}%>
</tr>
</table>
</div>
</div>
<div id="lightcontent" class="white_overlaycontentApp" style="display: none;top: 20%;border: 2px solid #005a89;border-top: none;z-index: 25">
 <div class="wowwindow-controlbar">
   <div onclick="lightDailog1PopClose();" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
   <div class="wowwindow-title"><message:message code="achievements" /></div>
  </div>
  <table border="0" width="100%" cellspacing=0 id="tableID">
   <tr style="padding-top: 0px">
    <textarea name="txtAcheievementsPop" readonly="readonly" id="txtAcheievementsPop" class="txt" style="font-color= black;overflow: auto;border: none;background-color: white" id="txtQuery1" cols="68" rows="12"></textarea>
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
    <textarea name="txtRemarksPop" readonly="readonly" id="txtRemarksPop" class="txt" style="font-color= black;overflow: auto;border: none;background-color: white" cols="68" rows="12"></textarea>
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
    <textarea name="txtSelfAppraisalPop" id="txtSelfAppraisalPop" class="txt" style="font-color= black;overflow: auto;border: none;background-color: white" cols="68" rows="12"></textarea>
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


<style type="text/css">
input:disabled {
color:#CCC !important
}
ul.x-tab-strip-top{
background-image:none !important;
background-color:#FFFFFF !important;
}
.ext-el-mask{
	background-color:transparent;
}

.x-tab-panel-header{
border:none !important;
}
#content{
 	height: 95%;
    overflow: auto;
    position: absolute;
    width: 100%;
    z-index: 25;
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