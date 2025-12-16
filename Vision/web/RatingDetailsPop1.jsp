<%@page import="com.vision.util.ValidationUtil"%>
<%@page import="org.apache.xmlbeans.impl.xb.xsdschema.Public"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.vb.SurveyStatusReportVb"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.wb.SurveyStatusReportWb"%>
<%@page import="com.vision.vb.VisionUsersVb"%>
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
  	String strSeverity = "";
  	int pageSize = 20;
  	VisionUsersVb visionUsersVb = new VisionUsersVb();
  	String strArrFlag[]    = null;
	String strLastMove     = "NEXT";
	int intDisplaySize     = 50;
	int intPreviousCount   = 0;
	int intNextCount       = 0;
	SurveyStatusReportVb vObjMain = null;
	SurveyStatusReportVb vObjTemp = null;
	ArrayList<NumSubTabVb> appraiserStatusAC = null;
	HttpSession httpses = request.getSession();
	ArrayList<NumSubTabVb> categoryAC = null;
	ArrayList<NumSubTabVb> subCategoryAC = null;
	ExceptionCode exceptionCode = null;
	if(session.getAttribute("userDetails")!=null)
		visionUsersVb = (VisionUsersVb)session.getAttribute("userDetails");
 	if(request.getAttribute("queryPopupList") != null){
		exceptionCode = (ExceptionCode)request.getAttribute("queryPopupList");
		arrListMain = (ArrayList)exceptionCode.getResponse();
		if(arrListMain != null){
			intRecCount = arrListMain.size();
			vObjMain = (SurveyStatusReportVb)arrListMain.get(0);
		}else{vObjMain = (SurveyStatusReportVb)exceptionCode.getOtherInfo();}
		vObjTemp = (SurveyStatusReportVb)exceptionCode.getOtherInfo();
		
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
 	$('#commonOverlay').remove();
}
$(document).ready(function() {
	var tabs = new Ext.TabPanel({
        renderTo: 'tabs1',
        width:'100%',
        height:'395px',
        activeTab: 0,
        margin:'10 0 0 10',
        frame:true,
        defaults:{autoHeight: true},
        items:[
            {contentEl:'kpiRating', title: '<message:message code="surveyRating" />',id:'tab1'},
            {contentEl:'recommendations', title: '<message:message code="comments" />',id:'tab2'},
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
		"overflow-x":"hidden",
        "columns": [
              { width: "12%" },
              { width: "2%" },
              { width: "5%" },
              { width: "20%" },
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
        //$('#close_btn').on('Click'function(){win.hide(this);});
    	$('#Popupdiv1').html(val);
}
</script>
<div class="wowwindow-controlbar">
	 <div class="close" style="cursor:pointer;margin-top:5px;" onClick="fnCloseReport();"></div>
	<div class="wowwindow-title"><th class="ui-state-default" nowrap><message:message code="surveyRating"/>&nbsp;<message:message code="view"/></th></div>
 </div>
<div class="slidingDivSelection" style="border:none !important;width:100%;padding-bottom:0px">



<FORM NAME="frmWorkFlowView" METHOD="POST" id="frmWorkFlowView">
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

		<table border="0" id="tableID" width="60%" cellpadding="0" cellspacing="1">
			<tbody>
				<tr>
					<td nowrap ><message:message code="staffId"/>&nbsp;</td>
					<td nowrap style="color: #29ABE1 !important"><%=(vObjTemp.getStaffId())!=null?vObjTemp.getStaffId():""%></td>
					<td nowrap ><message:message code="stafName"/>&nbsp;</td>
					<td nowrap style="color: #29ABE1 !important"><%=(vObjTemp.getStaffIdName())!=null?vObjTemp.getStaffIdName():""%></td>
				</tr>
				<tr>
					<td nowrap id="tdID"><message:message code="staffDesignation"/>&nbsp;</td>
					<td nowrap id="tdID" style="color: #29ABE1 !important"><%=vObjTemp.getDesignation()!=null?vObjTemp.getDesignation():""%></td>
					<td nowrap id="tdID"><message:message code="staffDoj"/>&nbsp;</td>
					<td nowrap id="tdID" style="color: #29ABE1 !important"><%=(vObjTemp.getDoj())!=null?vObjTemp.getDoj():""%></td>
				</tr>
				<tr>
					<td nowrap id="tdID"><message:message code="definitionId"/>&nbsp;</td>
					<td nowrap id="tdID" style="color: #29ABE1 !important"><%=(vObjTemp.getDefinitionId())!=null?vObjTemp.getDefinitionId():""%></td>
					<td nowrap id="tdID"><message:message code="description"/>&nbsp;</td>
					<td nowrap id="tdID" style="color: #29ABE1 !important"><%=(vObjTemp.getDefinitionDesc())!=null?vObjTemp.getDefinitionDesc():""%></td>
				</tr>
			</tbody>
		</table>
	</form>
	<div id="tabs1" style="margin-top:10px;margin-left:10px;">
	<div id="kpiRating" class="x-hide-display">
		 <table class="display" id="gridtableID" style="width:100%;table-layout: fixed; overflow: hidden;">
            <thead>
                <tr>
				<th style="width: 12%" class="ui-state-default" nowrap><message:message code="category"/></th>
				<th style="width: 2%" class="ui-state-default" nowrap><message:message code="siNo"/></th>
				<th style="width: 5%" class="ui-state-default" nowrap><message:message code="questionId" /></th>
				<th style="width: 20%" class="ui-state-default" nowrap><message:message code="question" /></th>
		        <th style="width: 7%" class="ui-state-default" nowrap><message:message code="actual" /></th>
		        <th style="width: 7%" class="ui-state-default" nowrap><message:message code="score" /></th>
                </tr>
            </thead>
	        <tbody>
	        <%if (intRecCount > 0){
				for(Ctr=0; Ctr < arrListMain.size(); Ctr++){%>
		<tr id='<%=Ctr %>n' <%if(Ctr%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>>
				<%vObjMain = (SurveyStatusReportVb) arrListMain.get(Ctr);%>
		
		<td id="t" align="center">
			<a id="aID" style="font-weight: bold !important;"><%=(vObjMain.getCategoryDesc())!=null?vObjMain.getCategoryDesc():""%></a>
		</td>
		
		<td id="t" align="center">
			<a id="aID"><%=(vObjMain.getSequence())!=null?vObjMain.getSequence():""%></a>
		</td>
		<td id="t" align="center">
			<a id="aID"><%=(vObjMain.getQuestionId())!=null?vObjMain.getQuestionId():""%></a>
		</td>
		<td id="t" style="padding-left:5px;padding-bottom: 5px;padding-top: 5px;">
			<a id="aID" style="padding-left:0px"><%=(vObjMain.getQuestionIdDesc())!=null?vObjMain.getQuestionIdDesc():""%></a>
		</td>
		<td id="t">
			<a id="aID"><%=(vObjMain.getActual())!=null?vObjMain.getActual():""%></a>
		</td>
		<td id="t">
			<a id="aID"><%=(vObjMain.getScore())!=null?vObjMain.getScore():""%></a>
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
	    <td id="t">&nbsp;</td>
	    </tr>
	 <%}
	  } %>
	</tbody>
	</table>
	</div>
	<div id="recommendations" class="x-hide-display">
	<div id="" style="width: 100%;height: 400px;overflow: auto;">
		<table border="0"  id="tableID"  width="100%" cellpadding="0" cellspacing="1">
			<tr>
				<td nowrap id="tdID"><message:message code="comments" /></td>
				<td id="tdID" colspan="3">
					<textarea name="query1" class="txt" style="background-color: white;border: 1px solid #29abe1;font-color= black;overflow: auto;border-width: 1px;" disabled="disabled" cols="85" rows="10"><%=vObjTemp.getComments()!=null?vObjTemp.getComments():""%></textarea>
				</td>
			</tr>
		</table>
		</div>
	</div>
</div>
<table border="0"  id="tableID"  width="20%" cellpadding="0" cellspacing="1" style="margin-bottom: 8px;margin-top:-11px">
	<tr>
	<td nowrap id="tdID"><message:message code="finalScore" /></td>
		<td id="tdID">
		<input type="text" style="width: 50px;font-weight: bolder !important;text-align: right;" autocomplete="off" size="25"  
		value="<%=(vObjTemp.getFinalScore())!=null?vObjTemp.getFinalScore():""%>" readonly="readonly" id="txtfinalScore" name="finalScore" class=" x-form-text x-form-field">
		<label style="font-weight: bolder !important;">%</label>
	</td>
	</tr>
</table>
 <%if(strResult.trim().length() > 0){
	if("F".equalsIgnoreCase(strSeverity)){%>
		<script>
		if(sessionStorage.getItem("CheckOperation")=='Yes'){
			$.msgBox({
				title:"<message:message code='error' javaScriptEscape='true' />",
			    content:"<%=strResult%>",
			    type:"error"
			});
		}
		</script>	
<%}else if("S".equalsIgnoreCase(strSeverity)){%>
		<script>
		if(sessionStorage.getItem("CheckOperation")=='Yes'){
			$.msgBox({
			    title:"<message:message code='success' javaScriptEscape='true' />",
			    content:"<%=strResult%>"
			});
		}
					
		</script>
<%}}%>
<table id="btnOnlyClose" border="0" width="100%" align="center" style="background-color: #D4EEF9 !important">
  <tr>
    <td></td>
    <td id="tdRejectrec" > 
      <div align="center" id="imgClose" >
       <a href="#" style="width:35px" class="button reject" title="<message:message code="close" />" onclick="fnCloseReport()"><message:message code="close" /></a>
      </div>
    </td>
</tr>
</table>
<!-- </div> -->
<div id="Popupdiv1">
</div>
</div>
<style>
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
.dataTables_scrollBody{
	width:100%;
	overflow-x:hidden;
}
</style>
