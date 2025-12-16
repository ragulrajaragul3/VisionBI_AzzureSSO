<%@page import="com.vision.vb.StaffIdVb"%>
<%@page import="org.apache.xmlbeans.impl.xb.xsdschema.Public"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.vb.KPIProcessDefinitionDetailsVb"%>
<%@page import="com.vision.vb.PMTaskListVb"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.wb.SurveyStatusReportWb"%>
<%@page import="com.vision.vb.VisionUsersVb"%>
<%@page import="com.vision.vb.KpiTemplateDetailsVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<%@taglib uri="http://www.springframework.org/tags" prefix="message"%>
<script src="js/jquery-ui.js"></script>
<%/* JSP Variables Initialisation */
  	String strResult       = "";
  	ArrayList arrListMain  = null;
  	long intMaker           = 0;
  	int intApproveEnabling = 0;
  	int intRecCount        = 0;
  	int Ctr                = 0;
  	String actionType = "Clear";
  	String strSeverity = "";
  	int pageSize = 20;
  	KpiTemplateDetailsVb kpiTemplateDetailsVb =null;
  	NumSubTabVb vObjNumTab   = null;
  	VisionUsersVb visionUsersVb = new VisionUsersVb();
  	String strArrFlag[]    = null;
	String strLastMove     = "NEXT";
	int intDisplaySize     = 50;
	int intPreviousCount   = 0;
	int intNextCount       = 0;
	KPIProcessDefinitionDetailsVb vObjMain = null;
	PMTaskListVb vObjTemp = new PMTaskListVb();
	StaffIdVb staffIdVb = null;
	ArrayList<NumSubTabVb> appraiserStatusAC = null;
	ArrayList templateDetails  =null;
	HttpSession httpses = request.getSession();
	ArrayList<NumSubTabVb> categoryAC = null;
	ArrayList<NumSubTabVb> subCategoryAC = null;
	ExceptionCode exceptionCode = null;
	if(session.getAttribute("userDetails")!=null)
		visionUsersVb = (VisionUsersVb)session.getAttribute("userDetails");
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
		arrListMain = (ArrayList)exceptionCode.getResponse();
		intRecCount = arrListMain.size();
		vObjTemp = (PMTaskListVb)exceptionCode.getOtherInfo();
	}
	if (request.getAttribute("saveAssessmentResultsHandler") != null) {
		exceptionCode = (ExceptionCode) request.getAttribute("saveAssessmentResultsHandler");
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
		actionType = "Save";
		arrListMain = (ArrayList)exceptionCode.getResponse();
		intRecCount = arrListMain.size();
		vObjTemp = (PMTaskListVb)exceptionCode.getOtherInfo();
	}
	
	long totalRows = vObjTemp.getTotalRows();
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

$( "#lightcontentSelection" ).draggable({
   	    containment: "body",
   	    cursor: "move",
   	    handle:".wowwindow-controlbar"
});

function collectionChange(){
	var sumOfTotalComputedWeightage= 0;
	var sumOfTotalActualWeightage=0;
	for(intidx = 0;intidx < $('#txtRecodCount').val();intidx++){
	 	if(document.getElementById('txtKpiType'+ intidx).value == 'QL'){
	 		if($('#lActual'+intidx).val() == null || $('#lActual'+intidx).val() == '-1'){
	 			$('#txtComputedValue'+intidx).val("");
	 			$('#txtComputedWeightage'+intidx).html("");
	 		}else{
	 			sumOfTotalActualWeightage =parseFloat(sumOfTotalActualWeightage) + parseFloat($('#txtWeightage'+intidx).val());
	 			sumOfTotalActualWeightage = sumOfTotalActualWeightage.toFixed(2);
	 			sumOfTotalComputedWeightage =parseFloat(sumOfTotalComputedWeightage) + parseFloat($('#lActual'+intidx).val());
	 			sumOfTotalComputedWeightage = sumOfTotalComputedWeightage.toFixed(2);
	 	}
	 }
 }
	 var result = ((sumOfTotalComputedWeightage)/sumOfTotalActualWeightage*100);
	$('#txtfinalScore').val(isNaN(result) == true?'': result.toFixed(2));
}
function fnValidateRating(){
	var kpiCount = document.frmAssessment.txtRecodCount.value;
	for (intidx = 0 ; intidx < kpiCount ; intidx++){
		if(stringHasValue(document.getElementById('txtKpiId'+ intidx).value)){
			if($('#txtKpiType'+intidx).val() == "QL" && ($('#lActual'+intidx).val() == -1 || $('#lActual'+intidx).val() == null)){
				showAlert("<message:message code='actualScore' javaScriptEscape='true' />", "<message:message code='alertPleaseselectvalueforScore' javaScriptEscape='true' />", 'error', "lActual"+intidx);
				return false;
			}
		}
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
			if($('#txtAllowSelfAppraisal').val() == true || $('#txtAllowSelfAppraisal').val() == 'true'){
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
	queryString = queryString+$("#frmAssessment").serialize();
	var kpiCount = document.frmAssessment.txtRecodCount.value;
	for (intidx = 0 ; intidx < kpiCount ; intidx++){
		var weightageTmp=$('#txtWeightage'+intidx).val();
		queryString=queryString+'&txtWeightage'+intidx+'='+weightageTmp;
	}
	if(ajx_req1){
 	  	ajx_req1.abort();
    }
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'saveSurveyRating.html?',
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
					buildScheduleDetailsDataT= $('#surveyRating > #gridtableID').dataTable( {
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
						       { width: "45%" },
				               { width: "10%" },
				              { width: "25%" },
				              { width: "105%" },
				              { width: "60%" }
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

function fnCloseReport(){
	fnQuery();
	document.getElementById('lightcontentSelection').style.display='none';
	document.getElementById('fadecontentSelection').style.display='none';
    $('body > #commonOverlay').remove();
}

function fnApprove(){
	var mydata = $("#frmAssessment").serialize();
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
        renderTo: 'tabs1',
        width:'100%',
        height:'395px',
        activeTab: 0,
        margin:'10 0 0 10',
        frame:true,
        defaults:{autoHeight: true},
        items:[
            {contentEl:'surveyRating', title: '<message:message code="surveyRating" />',id:'tab1'},
            {contentEl:'comments', title: '<message:message code="comments" />',id:'tab2'},
        ]
    });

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
    if($('#txtActionTypePop').val() == 'Save' && $('#txtSeverity').val() !='F'){
		tabs.setActiveTab(0);
		tabs.getItem('tab2').disable();
		for(var a= 0;a < $('#txtRecodCount').val();a++){
			if($('txtKpiType'+a).val() == 'QL'){
				$('#lActual'+a).attr('disabled','disabled');
				$('#lActual'+a).trigger("liszt:updated");
			}else{
				$('#txtAnswer'+a).attr('disabled','disabled');
			}
			
		}
    }
    
});
function fnDisplayPopUp(title,val){
	  		win = new Ext.Window({
		    closeAction: 'hide',
		    title: title,
		    contentEl:'Popupdiv1',
		    resizable: true,
		    bodyStyle: {
		        padding: '10px',
		        overflow: 'auto',
		    },
		    layout: 'fit',
		    plain: true,
		    modal:true,
		    width:500,
		    height: 300,
		    draggable:true
		});
        win.show(this);
    	$('#Popupdiv1').html(val);
}
</script>
<div class="wowwindow-controlbar" style="width: 99.3% !important">
	<div class="close" title="<message:message code="clickToClose"/>" style="cursor:pointer;margin-top:5px;" onClick="fnCloseReport();"></div>
	<div class="wowwindow-title"><th class="ui-state-default" nowrap>&nbsp;</th></div>
 </div>
 <div class="slidingDivSelection" style="display: block;width: 100% !important;border:none !important;height: 100%;position: 5px;overflow: auto;padding-top:0px !important;">
<FORM NAME="frmAssessment" METHOD="POST" id="frmAssessment">
	<input type="hidden" name="previousActionType" id="txtPreviousActionType" value=""/>
	<input type="hidden" name="txtRecodCount" id="txtRecodCount" value="<%=intRecCount%>"/>
	<input type= "hidden" name="htxtcountry" value="<%=vObjTemp.getCounrty() %>">
	<input type= "hidden" name="txtStaffId" value="<%=vObjTemp.getStaffId() %>">
	<input type= "hidden" name="appraiserId" id = "txtAppraiserId" value="<%=vObjTemp.getStaffId() %>">
	<input type= "hidden" name="txtDefinitionId" value="<%=vObjTemp.getDefinitionId() %>">
	<input type= "hidden" name="txtLeBook" value="<%=vObjTemp.getLeBook() %>">
	<input type= "hidden" name="txtStaffName" value="<%=vObjTemp.getStaffName() %>">
	<input type= "hidden" name="txtStaffDesignation" value="<%=vObjTemp.getStaffDesignation() %>">
	<input type= "hidden" name="maker" value="<%=vObjTemp.getMaker()%>">
	<input type="hidden" name="assessmentStatus" id="assessmentStatus" value=""/>
	<input type="hidden" name="txtActionTypePop" id="txtActionTypePop" value="<%=actionType%>"/>
	<input type="hidden" name="txtSeverity" id="txtSeverity" value="<%=strSeverity%>"/>
	<input type="hidden" name="txtDesignation" id="txtDesignation" value="<%=vObjTemp.getDesignation()%>"/>
	
	
	<input type="hidden" name="allowSelfAppraisal" id="txtAllowSelfAppraisal" value="<%=vObjTemp.isAllowSelfAppraisal()%>"/>
	<div id="parent_wrap" style="width:100%;display: inline-block;">
		<!-- <div id="child_left"> -->
			<table border="0" id="tableID" width="60%" cellpadding="0" cellspacing="1">
				<tbody>
					<tr>
						<td nowrap id="tdID" style="text-align: right !important;"><message:message code="country"/>&nbsp;</td>
						<td nowrap id="txtCountry" name="country" style="text-align:left !important;padding-left: 10px; padding-top: 12px;color: #29ABE1 !important"><%=vObjTemp.getCounrty()%></td>
						<td nowrap id="tdID" style="text-align: right !important;"><message:message code="leBook"/>&nbsp;</td>
						<td nowrap id="txtLeBook" name="leBook" style="text-align:left !important;padding-left: 10px; padding-top: 12px;color: #29ABE1 !important"><%=vObjTemp.getLeBook()%></td>
						</tr>
					<tr>
						<td nowrap id="tdID" style="text-align: right !important;"><message:message code="staffId"/>&nbsp;</td>
						<td nowrap id="txtStaffId" name="staffId" style="text-align:left !important;padding-left: 10px; padding-top: 12px;color: #29ABE1 !important"><%=vObjTemp.getStaffId()%></td>
						<td nowrap id="tdID" style="text-align: right !important;"><message:message code="staffName"/>&nbsp;</td>
						<td nowrap id="txtstaffName" name="staffName" style="text-align:left !important;padding-left: 10px; padding-top: 12px;color: #29ABE1 !important"><%=vObjTemp.getStaffName()%></td>						
					</tr>
					<tr>
						<td nowrap id="tdID" style="text-align: right !important;"><message:message code="definitionId"/>&nbsp;</td>
						<td nowrap id="txtDefinitionId" name="definitionId" style="text-align:left !important;padding-left: 10px; padding-top: 12px;color: #29ABE1 !important"><%=vObjTemp.getDefinitionId()%></td>
						<td nowrap id="tdID" style="text-align: right !important;"><message:message code="description"/>&nbsp;</td>
						<td nowrap id="txtDescription" name="designation" style="text-align:left !important;padding-left: 10px; padding-top: 12px;color: #29ABE1 !important"><%=vObjTemp.getDesignation()%></td>
					</tr>
				</tbody>
			</table>
	<div id="tabs1" style="margin-top:20px;">
	<div id="surveyRating" class="x-hide-display">
	<div id="" style="width: 100%;height: 395px;overflow: none;">
		 <table class="display" id="gridtableID" style="width:100%;table-layout: fixed; overflow: hidden;margin-left:0px !important;margin-right:0px !important; " >
		 <colgroup>
	        <col width="45px">
	        <col width="10px">
	       <col width="25px">
	       <col width="105px">
	       <col width="60px">
   		 </colgroup>
            <thead>
                <tr>
				<th class="ui-state-default" nowrap><message:message code="category"/></th>
				<th class="ui-state-default" nowrap><message:message code="seq"/></th>
				<th class="ui-state-default" nowrap><message:message code="questionId" /></th>
				<th class="ui-state-default" nowrap><message:message code="description" /></th>
		        <th class="ui-state-default" nowrap><message:message code="actual/score" /></th>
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
				<input type="hidden" name="newRecord<%=Ctr%>" id="newRecord<%=Ctr%>" value="<%=vObjMain.isNewRecord()%>"/>
		
		<%if(Ctr==0){%>
					<input type="hidden" id="txtCategoryTmpFirst" value="<%=vObjMain.getCategory()%>"/>
				<%}%>
				
		<td id="t" style="font-weight: bold !important">
			<a id="aID" style="font-weight: bold !important"><%=vObjMain.getCategoryDesc()!=null?vObjMain.getCategoryDesc():""%></a>
		</td>
		<td id="t" style="text-align: right">
			<a id="aID"><%=vObjMain.getKpiProcessDefSequence()!=null?vObjMain.getKpiProcessDefSequence():""%></a>
		</td>
		<td id="t">
			<a id="aID"><%=vObjMain.getKpiId()!=null?vObjMain.getKpiId():""%></a>
		</td>
		<td id="t" style="padding-left:5px;padding-bottom: 5px;padding-top: 5px;">
			<a id="aID" style="padding-left:0px"><%=vObjMain.getKpiIdDesc()!=null?vObjMain.getKpiIdDesc():""%></a>
		</td>
		 <td id="t">
		 <%if(vObjMain.getKpiId()!=null){
		 if(vObjMain.getKpiType().equalsIgnoreCase("QL")){%>
			 <select class="chosen-select" name="lActual<%=Ctr%>" id="lActual<%=Ctr%>" style="width:275px;background-color:transparent;border: none;" onchange="collectionChange()">
				<%templateDetails = (ArrayList)vObjMain.getTemplateDetails();
					 for (int ctr1 = 0; ctr1 < templateDetails.size(); ctr1++){
						 kpiTemplateDetailsVb = (KpiTemplateDetailsVb) templateDetails.get(ctr1);
						 if(vObjMain.getScore() == null){
							 	vObjMain.setScore("-1");
							 }
						 if(vObjMain.getScore().equalsIgnoreCase(kpiTemplateDetailsVb.getValue())){%>
						 <option Selected value = "<%=kpiTemplateDetailsVb.getValue()%>" >  <%=kpiTemplateDetailsVb.getCaption().trim()%></option>
						 <%}else{%>
						<option value = "<%=kpiTemplateDetailsVb.getValue().trim()%>" >  <%=kpiTemplateDetailsVb.getCaption().trim()%></option>
				<%}}%>
			</select> 	
			<%}
		 else{%>
			<textarea id='txtAnswer<%=Ctr%>' name="txtDisplayTarget<%=Ctr%>" class="txt" style="background-color: white;background-color:transparent;border: none;font-color= black;overflow: auto;border-width: 1px;" cols="48" rows="6"><%=vObjMain.getScore()!=null?vObjMain.getScore():""%></textarea> 
		<% }}%>
			</td>
			<%}%>
		</tr>
		
		<%}else{
			Ctr = Ctr+2;
		%>
		<tr style="height: 22px !important">
			<td width="100%" colspan=12 align=center style="color:red;text-align:center;"><message:message code="sorryNoRecordsFound" /></td>
		</tr>
	<%}%>
	<!-- For Grid -->
	<%if(intRecCount<21){
	  //Ctr = Ctr+2;
	  for(; Ctr<=20; Ctr++){%>
	  	<tr <%if(Ctr%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>>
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
	</div>
	<div id="comments" class="x-hide-display">
	<div id="" style="width: 100%;height: 395px;overflow: auto;">
		<table border="0"  id="tableID"  width="100%" cellpadding="0" cellspacing="1">
			<tr>
				<td nowrap="" id="tdID"><message:message code="comments" />&nbsp; :</td>
				<td id="tdID" colspan="3">
					<textarea name="comments" id="txtComments" class="txt" style="background-color: white;border: 1px solid #29abe1;font-color= black;overflow: auto;border-width: 1px;" cols="85" rows="6"><%=vObjTemp.getComments()!=null?vObjTemp.getComments():""%></textarea>
				</td>
			</tr>
		</table>
		</div>
	</div>
</div>
<table border="0"  id="tableID"  width="20%" cellpadding="0" cellspacing="1">
	<tr>
	<td nowrap="" id="tdID"><message:message code="finalScore" /></td>
		<td id="tdID">
		<input type="text" style="width: 50px;font-weight: bold !important;text-align: right;background-color:white" autocomplete="off" size="25"  
		value="<%=(vObjTemp.getFinalScore())!=null?vObjTemp.getFinalScore():""%>" readonly="readonly" id="txtfinalScore" name="finalScore" class=" x-form-text x-form-field">
		<label style="font-weight: bolder !important;">%</label>
	</td>
	</tr>
</table>
 <%if(strResult.trim().length() > 0){
	if("F".equalsIgnoreCase(strSeverity) && !"Clear".equalsIgnoreCase(actionType)){%>
		<script>
			$.msgBox({
				title:"<message:message code='error' javaScriptEscape='true' />",
			    content:"<%=strResult%>",
			    type:"error"
			});
		</script>	
<%}else if("S".equalsIgnoreCase(strSeverity) && !"Clear".equalsIgnoreCase(actionType)){%>
		<script>
			$.msgBox({
			    title:"<message:message code='success' javaScriptEscape='true' />",
			    content:"<%=strResult%>"
			});
					
		</script>
<%}}%>
<%if(!"Save".equalsIgnoreCase(actionType) || "F".equalsIgnoreCase(strSeverity)){%> 
<table id="btnOnlyClose" border="0" width="350" align="center">
  <tr>
    <td id="tdSaverec" > 
      <div align="center" id="imgSave" >
       <a href="#" style="width: 40px" class="button add" onclick="buttonClickHandler('Save')" title="<message:message code="save" />" ><message:message code="save" /></a>
      </div>
    </td>
    <td id="tdSubmitrec" > 
      <div align="center" id="imgSubmit" >
       <a href="#" style="width: 40px" class="button add" onclick="buttonClickHandler('Submit')" title="<message:message code="submit" />"><message:message code="submit" /></a>
      </div>
    </td>
  	<td id="tdRejectrec" > 
      <div align="center" id="imgClose" >
       <a href="#" style="width: 40px" class="button reject" title="<message:message code="close" />" onclick="fnCloseReport()"><message:message code="close" /></a>
      </div>
    </td>
</tr>
</table>
<%}else{%>
<table id="btnOnlyClose" border="0" width="350" align="center">
  <tr>
  	<td id="tdRejectrec" > 
      <div align="center" id="imgClose" >
       <a href="#" style="width: 40px" class="button reject" title="<message:message code="close" />" onclick="fnCloseReport()"><message:message code="close" /></a>
      </div>
    </td>
</tr>
</table>
<%}%>
<!-- </div> -->
</FORM>
</div>
<div id="Popupdiv1">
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