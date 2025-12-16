<%@page import="com.vision.util.*"%>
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
  	int pageSize = 20;
  	VisionUsersVb visionUsersVb = new VisionUsersVb();
  	String strArrFlag[]    = null;
	String strLastMove     = "NEXT";
	int intDisplaySize     = 50;
	int intPreviousCount   = 0;
	int intNextCount       = 0;
	AppraisalStatusReportVb vObjMain = new AppraisalStatusReportVb();
	AppraisalStatusReportVb vObjTemp = new AppraisalStatusReportVb();
	ArrayList<NumSubTabVb> appraiserStatusAC = null;
	HttpSession httpses = request.getSession();
	ArrayList<NumSubTabVb> categoryAC = null;
	ArrayList<NumSubTabVb> subCategoryAC = null;
	ExceptionCode exceptionCode = null;
	if(session.getAttribute("userDetails")!=null)
		visionUsersVb = (VisionUsersVb)session.getAttribute("userDetails");
 	if(request.getAttribute("queryRatingDetail") != null){
		exceptionCode = (ExceptionCode)request.getAttribute("queryRatingDetail");
		arrListMain = (ArrayList)exceptionCode.getResponse();
		if(arrListMain != null){
			intRecCount = arrListMain.size();
			vObjMain = (AppraisalStatusReportVb)arrListMain.get(0);
		}else{vObjMain = (AppraisalStatusReportVb)exceptionCode.getOtherInfo();}
		vObjTemp = (AppraisalStatusReportVb)exceptionCode.getOtherInfo();
		ArrayList collTemp = (ArrayList)exceptionCode.getRequest();
		categoryAC = (ArrayList)collTemp.get(0);
		subCategoryAC = (ArrayList)collTemp.get(1);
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
 	long totalRows = 0;
 	if(vObjMain != null){
	 	totalRows = vObjMain.getTotalRows();
 	}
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
        
    });
});

$( "#lightcontentSelection" ).draggable({ handle: ".wowwindow-controlbar" });
function fnCloseReport(){
	document.getElementById('lightcontentSelection').style.display='none';
 	document.getElementById('fadecontentSelection').style.display='none';
 	document.getElementById('lightcontent').style.display='block';
 	document.getElementById('fadecontent').style.display='block';
 	$('#lightcontent > #commonOverlay').remove();
}
function fnApprove(){
	var mydata = $("#frmWorkFlowViewRating").serialize();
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
$(document).ready(function() {
	var tabs = new Ext.TabPanel({
        renderTo: 'tabs1',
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
	tabs.getItem('tab1').on('activate', function(){
	var cen=$('#center').parent().height();
	var divCen=cen-(160);
	
	buildScheduleDetailsDataT= $('#frmWorkFlowViewRating > #gridtableID').dataTable( {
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
              { width: "13%" },
              { width: "13%" },
              { width: "7%" },
              { width: "22%" },
              { width: "6%" },
              { width: "6%" },
              { width: "5%" },
              { width: "8%" },
              { width: "7%" },
              { width: "7%" },
              { width: "7%" }
              ]
	});
	 buildScheduleDetailsDataT.fnAdjustColumnSizing(false);
	 var t = setTimeout(function () { buildScheduleDetailsDataT.fnAdjustColumnSizing(false);}, 100);
	});
});
function fnDisplayPopUp(title,val){
	  		win = new Ext.Window({
		    closeAction: 'hide',
		    title: title,
		    contentEl:'Popupdiv1',
		    resizable: true,
		    layout: 'fit',
		    plain: true,
		    bodyStyle: {
		        padding: '2px',
		        overflow: 'auto',
		    },
		    width:500,
		    height: 300,
		    modal:true,
		    draggable:true
		});
        win.show(this);
    	$('#Popupdiv1').html(val);
}
</script>
<FORM NAME="frmWorkFlowViewRating" METHOD="POST" id="frmWorkFlowViewRating">

<div class="wowwindow-controlbar">
	<div class="close" style="cursor:pointer;margin-top:5px;" onClick="fnCloseReport();"></div>
	<div class="wowwindow-title"><th class="ui-state-default" nowrap><message:message code="performanceAppraisalRating"/></th></div>
 </div>
<div class="slidingDivSelection" style="display: block;width: 100%;height: 100%;position: 5px;overflow: auto;border:0px !important;padding-bottom:0px">
	<!-- Pagination Perpose -->
	<input type="hidden" name="currentPage" id="txtCurrentPage" value="<%=vObjMain.getCurrentPage()%>"/>
	<input type="hidden" name="totalRows" id="txtTotalRows" value="<%=vObjMain.getTotalRows()%>"/>
	<input type="hidden" name="internalStatus" id="txtInternalStatus" value="<%=vObjMain.getInternalStatus()%>"/>
	<input type="hidden" name="txtRecodCount" value="<%=intRecCount%>"/>
	
	<!-- Query Based on main page fields -->
	<input type="hidden" name="country" value="<%=vObjMain.getCountry()%>"/>
	<input type="hidden" name="leBook" value="<%=vObjMain.getLeBook()%>"/>
	<input type="hidden" name="staffId" value="<%=vObjMain.getStaffId()%>"/>
	<input type="hidden" name="definitionId" value="<%=vObjMain.getDefinitionId()%>"/>
	<input type="hidden" name="kpiVersionId" value="<%=vObjMain.getKpiVersionId()%>"/>
	
		<table border="0" id="tableID" width="75%" cellpadding="0"
			cellspacing="1" style="padding: 0 10px !important;">
			<tbody>
				<tr>
					<td nowrap><message:message code="staffId"/>&nbsp;</td>
					<td nowrap style="color: #29ABE1 !important"><%=vObjTemp.getStaffId()!=null?vObjTemp.getStaffId():""%></td>
					<td nowrap ><message:message code="staffNameDesc"/>&nbsp;</td>
					<td nowrap style="color: #29ABE1 !important"><%=vObjTemp.getStaffIdName()!=null?vObjTemp.getStaffIdName():""%></td>
				</tr>
				<tr>
					<td nowrap id="tdID"><message:message code="staffDesignation"/>&nbsp;</td>
					<td nowrap id="tdID" style="color: #29ABE1 !important"><%=vObjTemp.getDesignation()!=null?vObjTemp.getDesignation():""%></td>
					<td nowrap id="tdID"><message:message code="staffDoj"/>&nbsp;</td>
					<td nowrap id="tdID" style="color: #29ABE1 !important"><%=vObjTemp.getDoj()!=null?vObjTemp.getDoj():""%></td>
				</tr>
				<tr>
					<td nowrap id="tdID"><message:message code="appraiserId"/>&nbsp;</td>
					<td nowrap id="tdID" style="color: #29ABE1 !important"><%=vObjTemp.getAppraiserId()!=null?vObjTemp.getAppraiserId():""%></td>
					<td nowrap id="tdID"><message:message code="appraiserName"/>&nbsp;</td>
					<td nowrap id="tdID" style="color: #29ABE1 !important"><%=vObjTemp.getAppraiserName()!=null?vObjTemp.getAppraiserName():""%></td>
				</tr>
				<tr>
					<td nowrap id="tdID"><message:message code="appraiserDesignation"/>&nbsp;</td>
					<td nowrap id="tdID" style="color: #29ABE1 !important"><%=vObjTemp.getAppraiserDesignation()!=null?vObjTemp.getAppraiserDesignation():""%></td>
					<td nowrap id="tdID"><message:message code="appraiserDOJ"/>&nbsp;</td>
					<td nowrap id="tdID" style="color: #29ABE1 !important"><%=vObjTemp.getAppraiserDOJ()!=null?vObjTemp.getAppraiserDOJ():""%></td>
				</tr>
			</tbody>
		</table>
	<div id="tabs1" style="margin-top:20px;margin-left:10px;">
	<div id="kpiRating" class="x-hide-display">
		 <table class="display" id="gridtableID" style="width:150%;table-layout: fixed; overflow: hidden;">
            <thead>
                <tr>
				<th style="width:13%" class="ui-state-default" nowrap><message:message code="category"/></th>
				<th style="width:13%" class="ui-state-default" nowrap><message:message code="subCategory"/></th>
				<th style="width:7%" class="ui-state-default" nowrap><message:message code="kpiId" /></th>
				<th style="width:22%" class="ui-state-default" nowrap><message:message code="kpiDescription" /></th>
		        <th style="width:6%" class="ui-state-default" nowrap><message:message code="weightage" /></th>
		        <th style="width:6%" class="ui-state-default" nowrap><message:message code="Target/Range" /></th>
		        <th style="width:6%" class="ui-state-default" nowrap><message:message code="actualScore" /></th>
		        <th style="width:8%" class="ui-state-default" nowrap><message:message code="computedWeightage" /></th>
		        <th style="width:7%" class="ui-state-default" nowrap><message:message code="achievements" /></th>
		        <th style="width:7%" class="ui-state-default" nowrap><message:message code="remarks" /></th>
		        <th style="width:7%" class="ui-state-default" nowrap><message:message code="selfAppraisal" /></th>
                </tr>
            </thead>
	        <tbody>
	        <%if (intRecCount > 0){
				for(Ctr=0; Ctr < arrListMain.size(); Ctr++){%>
				<tr id='<%=Ctr %>n' <%if(Ctr%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>>
				<%vObjMain = (AppraisalStatusReportVb) arrListMain.get(Ctr);%>
		<%if(ValidationUtil.isValid(vObjMain.getKpiId())){ %>
		<td id="t" style="padding-left:4px">
			<%for(NumSubTabVb numSubTabVb: categoryAC){
				if (vObjMain.getCategory() == numSubTabVb.getNumSubTab()){
					%><%=numSubTabVb.getDescription().trim()%>
			<%}}%>
		</td>
		<%}else{%>
		<td id="t" style="font-weight: bold !important;padding-left:4px"">
			<%for(NumSubTabVb numSubTabVb: categoryAC){
				if (vObjMain.getCategory() == numSubTabVb.getNumSubTab()){
					%><%=numSubTabVb.getDescription().trim()%>
			<%}}%>
		</td>
		<%} %>
		<td id="t" style="padding-left:4px">
			<%String desc ="";
			for(NumSubTabVb numSubTabVb: subCategoryAC){
				if (vObjMain.getSubCategory() == numSubTabVb.getNumSubTab()){
				%><%=((numSubTabVb.getDescription().length()>30)?numSubTabVb.getDescription().substring(0, 30)+"..":numSubTabVb.getDescription())%>
			<%desc = numSubTabVb.getDescription().trim();
			}}%>
		<a id="aID" title="<%=desc%>"></a>
		</td>
		<td id="t">
			<a id="aID"><%=vObjMain.getKpiId()!=null?vObjMain.getKpiId():""%></a>
		</td>
		<%-- <td id="t">
			<a id="aID" title="<%=vObjMain.getKpiIdDescription()%>"><%=vObjMain.getKpiIdDescription()%></a>
		</td> --%>
		<td id="t">
		<%if(ValidationUtil.isValid(vObjMain.getKpiIdDescription())){%>
			<a id="aID" title="<%=vObjMain.getKpiIdDescription()%>"><%=((vObjMain.getKpiIdDescription().length()>55)?vObjMain.getKpiIdDescription().substring(0, 55)+"..":vObjMain.getKpiIdDescription())%></a>
		<%}else{%>
			<a id="aID" ></a>
		<%}%>	
		</td>
		<%if(ValidationUtil.isValid(vObjMain.getKpiId())){ %>
			<td id="t" style="text-align: right;padding-right: 4px">
				<a id="txtWeightage<%=Ctr%>" style="text-align: right"><%=vObjMain.getWeigtage()!=null?vObjMain.getWeigtage():""%></a>
			</td>
		<%}else{%>
			<td id="t" style="text-align: right;font-weight: bold !important;padding-right: 4px">
				<a style="font-weight: bold !important;text-align: right;" id="txtWeightage<%=Ctr%>"><%=(!ValidationUtil.isValid(vObjMain.getWeigtage()))?"":vObjMain.getWeigtage()%></a>
			</td>
		<%} %>
		<td id="t" style="text-align: right;">
			<a id="aID" style="text-align: right"><%=(vObjMain.getDisplayTarget())!=null?vObjMain.getDisplayTarget():""%></a>
		</td>
		<td id="t" style="text-align: right">
			<a id="aID" style="text-align: right"><%=(vObjMain.getActual())!=null?vObjMain.getActual():""%></a>
		</td>
		<%if(ValidationUtil.isValid(vObjMain.getKpiId())){ %>
			<td id="t" style="text-align: right">
				<a id="aID" style="text-align: right"><%=(vObjMain.getActualWeightage())!=null?vObjMain.getActualWeightage():""%></a>
			</td>
		<%}else{%>
			<td id="t" style="text-align: right">
					<a id="aID" style="font-weight: bold !important;text-align: right" id="aID"><%=(!ValidationUtil.isValid(vObjMain.getActualWeightage()))?"":vObjMain.getActualWeightage()%></a>
					
			</td>
		<%}%>
		<td id="t" title="<message:message code="doubleClick"/>">
			<a style="cursor: pointer;" id="aID" ondblclick="fnDisplayPopUp('<message:message code="achievements"/>','<%=(vObjMain.getAchivements())!=null?vObjMain.getAchivements():""%>');"><%=(vObjMain.getAchivements())!=null?vObjMain.getAchivements():""%></a>
		</td>
		<td id="t" title="<message:message code="doubleClick"/>">
			<a style="cursor: pointer;" id="aID" ondblclick="fnDisplayPopUp('<message:message code="remarks"/>','<%=(vObjMain.getRemarks())!=null?vObjMain.getRemarks():""%>');"><%=(vObjMain.getRemarks())!=null?vObjMain.getRemarks():""%></a>
		</td>
		<td id="t" title="<message:message code="doubleClick"/>">
			<a style="cursor: pointer;" id="aID" ondblclick="fnDisplayPopUp('<message:message code="selfAppraisal"/>','<%=(vObjMain.getSelfAppraisal())!=null?vObjMain.getSelfAppraisal():""%>')"><%=(vObjMain.getSelfAppraisal())!=null?vObjMain.getSelfAppraisal():""%></a>
		</td>
		<%}%>
		</tr>
		<%}else{
			Ctr = Ctr+2;
		%>
		<tr style="height: 22px !important">
			<td width="100%" colspan=11 align=center style="color:red;text-align:center;"><message:message code="sorryNoRecordsFound" /></td>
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
	<div id="" style="width: 100%;height: 420px;overflow: auto;">
		<table border="0"  id="tableID"  width="100%" cellpadding="0" cellspacing="1">
			<tr>
				<td nowrap id="tdID"><message:message code="feedBack" /></td>
				<td id="tdID" colspan="3">
					<textarea name="query1" class="txt" style="background-color: white;border: 1px solid #29abe1;font-color= black;overflow: auto;border-width: 1px;"  disabled="disabled" cols="85" rows="6"><%=vObjTemp.getFeedBack()!=null?vObjTemp.getFeedBack():""%></textarea>
				</td>
			</tr>
			<tr>
				<td nowrap id="tdID"><message:message code="actionPlan" /></td>
				<td id="tdID" colspan="3">
					<textarea name="query1" class="txt" style="background-color: white;border: 1px solid #29abe1;font-color= black;overflow: auto;border-width: 1px;" disabled="disabled" cols="85" rows="6"><%=vObjTemp.getActionPlan()!=null?vObjTemp.getActionPlan():""%></textarea>
				</td>
			</tr>
			<tr>
				<td nowrap id="tdID"><message:message code="trainingNeeds" /></td>
				<td id="tdID" colspan="3">
					<textarea name="query1" class="txt" style="background-color: white;border: 1px solid #29abe1;font-color= black;overflow: auto;border-width: 1px;" disabled="disabled" cols="85" rows="6"><%=vObjTemp.getTrainingNeeds()!=null?vObjTemp.getTrainingNeeds():""%></textarea>
				</td>
			</tr>
			<tr>
				<td nowrap id="tdID"><message:message code="comments" /></td>
				<td id="tdID" colspan="3">
					<textarea name="query1" class="txt" style="background-color: white;border: 1px solid #29abe1;font-color= black;overflow: auto;border-width: 1px;" disabled="disabled" cols="85" rows="6"><%=vObjTemp.getComments()!=null?vObjTemp.getComments():""%></textarea>
				</td>
			</tr>
			<tr>
				<td nowrap id="tdID"><message:message code="appraiseeComments" /></td>
				<td id="tdID" colspan="3">
					<textarea name="query1" class="txt" style="background-color: white;border: 1px solid #29abe1;font-color= black;overflow: auto;border-width: 1px;" disabled="disabled" cols="85" rows="6"><%=vObjTemp.getAppraiseeComments()!=null?vObjTemp.getAppraiseeComments():""%></textarea>
				</td>
			</tr>
		</table>
	</div>
	</div>
	</div>
	<table border="0"  id="tableID"  width="20%" cellpadding="0" cellspacing="1" style="padding-bottom: 10px">
		<tr>
		<td nowrap id="tdID"><message:message code="finalScore" /></td>
			<td id="tdID">
			<input type="text" style="width: 50px;font-weight: bolder !important;text-align: right;" autocomplete="off" size="25"  
			value="<%=(vObjTemp.getFinalScore())!=null?vObjTemp.getFinalScore():""%>" readonly="readonly" id="txtfinalScore" name="finalScore" class=" x-form-text x-form-field">
			<label style="font-weight: bolder !important;">%</label>
		</td>
		</tr>
	</table>
	<div style="background-color: #D4EEF9 !important;">
	<table id="btnOnlyClose" border="0" width="200" align="center">
	  <tr>
	    <td></td>
	    <td id="tdRejectrec" > 
	      <div align="center" id="imgClose" >
	       <a href="#" style="width: 30px" class="button reject" title="<message:message code="close" />" onclick="fnCloseReport()"><message:message code="close" /></a>
	      </div>
	    </td>
	</tr>
	</table>
</div>
</div>
</FORM>
<div id="Popupdiv1" style="background-color: white;height: 100%"></div>


<style type="text/css">
input:disabled {
	color:#CCC !important
}
ul.x-tab-strip-top{
	background-image:none !important;
	background-color:#FFFFFF !important;
	border-bottom:0px solid #8db2e3;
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
</style>