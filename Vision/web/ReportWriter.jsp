<%@include file="taglib_includes.jsp"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@page import="com.vision.wb.ReportWriterWb"%>
<%@page import="com.vision.vb.ReportsWriterVb"%>
<%@page import="com.vision.vb.VisionUsersVb"%>
<%@page import="com.vision.vb.PromptTreeVb"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<%	
	int Ctr=0;
	int reportData=0;
	StringBuffer htmlDataLegal = new StringBuffer();
	VisionUsersVb visionUsersVb = null;
	if(session.getAttribute("userDetails")!=null)
		visionUsersVb = (VisionUsersVb)session.getAttribute("userDetails");
	String actionType = "Clear";
	AlphaSubTabVb vObjAlphaTab = null;
	ArrayList reportsArrayC = null;
	ReportsWriterVb vObjMain = new ReportsWriterVb();	
	HttpSession httpses = request.getSession();
	ArrayList arrListExportAs = null;
	if (httpses.getAttribute("pageLoadValues") != null) {
		List list = (ArrayList) httpses.getAttribute("pageLoadValues");
		if (list != null && list.size() > 0) {
			reportsArrayC = (ArrayList) list.get(0);
			reportData =reportsArrayC.size();
			arrListExportAs = (ArrayList) list.get(5);
		}
	}
%>
<script>
var chartARR =[];
var chartSWFF =[];
var chartREPF =[];
var chartREPW =[];
var chartREPH =[];

var userID='<%=visionUsersVb.getVisionId()%>';
var reportData ="<%=reportData%>";

$( "#lightcontentMagreview" ).draggable({
	    containment: "body",
	    cursor: "move",
	    handle:".wowwindow-controlbar"
});
<%!
private StringBuffer constructReportSuiteTree(List<ReportsWriterVb> vObjects , StringBuffer htmlDataLegal){
	try{
		htmlDataLegal.append("<ul>");
		for (ReportsWriterVb dataObject : vObjects){
			if (dataObject.getChildren() != null && dataObject.getChildren().size() > 0){
		    	htmlDataLegal.append("<li class='folder'  id='folders"+dataObject.getReportId()+"'>").append(dataObject.getSubCategoryDesc());
		    	constructReportSuiteTree(dataObject.getChildren(),htmlDataLegal);
		    }else{
		    	 htmlDataLegal.append("<li  id='report"+dataObject.getReportId().replaceAll("-","_")+"' "+ 
		    		" data-reportid='"+dataObject.getSubCategory()+"'  "+
		    		" data-promptid1='"+dataObject.getPromptId1()+"' data-promptid2='"+dataObject.getPromptId2()+"' "+ 
		    	    " data-promptid3='"+dataObject.getPromptId3()+"' data-promptid4='"+dataObject.getPromptId4()+"' "+
		    	    " data-promptid5='"+dataObject.getPromptId5()+"' data-promptid6='"+dataObject.getPromptId6()+"' "+
		    	    " data-promptlabel1='"+dataObject.getPromptLabel1()+"' data-promptlabel2='"+dataObject.getPromptLabel2()+"' "+
		    	    " data-promptlabel3='"+dataObject.getPromptLabel3()+"' data-promptlabel4='"+dataObject.getPromptLabel4()+"' "+
		    	    " data-promptlabel5='"+dataObject.getPromptLabel5()+"' data-promptlabel6='"+dataObject.getPromptLabel6()+"' "+
		    	    " data-reporttype='"+dataObject.getReportType()+"' data-reportid='"+dataObject.getReportId()+"' "+
		    	    " data-procedure1='"+dataObject.getProcedure1()+"' data-labelrowcount='"+dataObject.getLabelRowCount()+"' "+
		    	    " data-labelcolcount='"+dataObject.getLabelColCount()+"' data-reporttitle='"+dataObject.getReportTitle()+"' "+
		    	    " data-orientation='"+dataObject.getOrientation()+"' data-sfactor='"+dataObject.getScalingFactor()+"' "+
		    	    " data-ddflag='"+dataObject.isDrillFlag()+"' data-ddid='"+dataObject.getDrillDownId()+"' "+
		    	    " data-templateName='"+dataObject.getTemplateName()+"' data-burstflag='"+dataObject.getBurstFlag()+"' "+ 
		    		" title='"+dataObject.getReportId()+"'>").append(dataObject.getSubCategoryDesc());
		    }
	    	htmlDataLegal.append("</li>");
		}
		htmlDataLegal.append("</ul>");
		return htmlDataLegal;
	}catch(Exception e){
		e.printStackTrace();
		return htmlDataLegal;
	}
}
%>
</script>
<link href = "https://code.jquery.com/ui/1.10.4/themes/ui-lightness/jquery-ui.css" rel = "stylesheet">
<link href="css/jquery.dataTables.css" rel="stylesheet"></link>
<link href="css/dataTables.fixedColumns.min.css" rel="stylesheet"></link>
<script src="js/jquery.dataTables.js"></script>
<script src="js/dataTables.fixedColumns.min.js"></script>
<link href="css/gridstack.css" rel="stylesheet" type='text/css'>
<script src="js/lodash.min.js"></script>
<script src="js/knockout-min.js"></script>
<script src="js/gridstack.js"></script>
<script src="js/gridstack.jQueryUI.js"></script>

<link href="css/ui.fancytree.css" rel="stylesheet"></link> 
<script src="js/jquery-ui.js"></script>
<script src="js/jquery.fancytree-all.js"></script>
<script src="FusionCharts/FusionCharts.js"></script>
<link href="css/style.css" rel="stylesheet"></link>
<link href='css/design.css' rel='stylesheet' type='text/css'>

<script type="text/javascript" src="js/rgbcolor.js"></script>  
<script type="text/javascript" src="js/canvg.js"></script>
<script type="text/javascript" src="js/html2canvas.js"></script>
<script type="text/javascript" src="js/jquery.plugin.html2canvas.js"></script>
<script type="text/javascript" src="js/SelfBIReportGeneration.js"></script>


<form>
  <input type="hidden" id="popup" name="popup" autocomplete="off">
  <input type="hidden" name="csrfPreventionSalt" id="txtCsrfPreventionSalt" value="<c:out value='${csrfPreventionSalt}'/>"/>
  <table border="0" id="tableID" style="width:auto;">
	 <tr>
		  <td style="white-space:nowrap;"><message:message code="filterReportWriter"/>&nbsp;</td>
		  <td style="white-space:nowrap;"><input class=" x-form-text x-form-field" type="text" autocomplete="off" style="width: 250px !important;" name="filterString" id="txtFilter" value="<%=vObjMain.getFilterString() == null ?"":vObjMain.getFilterString()%>" size=80"/></td>
		  <td style="padding-left:5px;"></td>
		  <td style="padding-right:5px;white-space:nowrap;"><img id="refresh" src="images/refresh_icon.png" title="<message:message code='refresh' />" onClick="refreshTree();"/></td>
		  <td style="padding-right:5px;white-space:nowrap;"><input type="image" id="expand" src="images/ExpandAllIcon.png" title="<message:message code='expandAll' />"/></td>
		  <td style="padding-right:5px;white-space:nowrap;"><input type="image" id="collapse" src="images/CollapseAllIcon.png" title="<message:message code='collapseAll' />"/></td>
		  <td style="padding-right:5px;border-left:1px solid grey;"><div class="vertical-line" style="height: 20px;" ></div></td>
		  <td style="padding-right:5px;white-space:nowrap;"><img style="padding-left:5px;cursor:pointer;" id="exeBtn" class="executeButton" src="images/execute.png" title="<message:message code='execute'/>"/> </td>
		  <td style="padding-right:5px;white-space:nowrap;"><img style="padding-left:5px;cursor:pointer;" id="scheBtn" class="scheduleButton" onClick="fnScheduleReport();" src="images/date_add.png" title="<message:message code='scheduleReport' />"/> </td>
	  </tr>	
	</table>
	 <div id="hiddenExportAs" style="display:none;">
	 	<select style="width: 150px;">
			<% for (Ctr = 0; Ctr < arrListExportAs.size(); Ctr++) {
				vObjAlphaTab = (AlphaSubTabVb) arrListExportAs.get(Ctr);
			%>
				<option value="<%=vObjAlphaTab.getAlphaSubTab()%>"><%=vObjAlphaTab.getDescription().trim()%></option>
			<%}%>
		</select>
	 </div>
 
 <div class="treearea">
	  <div id="tree" >
	 	<%if(reportsArrayC != null && reportsArrayC.size() > 0) {%>
			<%=constructReportSuiteTree(reportsArrayC, htmlDataLegal)%>
		<%}%>
	 	<input type="hidden" id="reportType" value=""/>
	 </div>
 </div>
</form>


<div id="popupDivs"></div>

<input type="hidden" id="hiddVisonUserId" name="hiddVisonUserId" value="<%=visionUsersVb.getVisionId()%>"  autocomplete="off">
<input type="hidden" id="hiddschedPromptVal" name="hiddschedPromptVal" value=""  autocomplete="off">
<input type="hidden" id="hiddtxtscheduleStartDate" name="hiddtxtscheduleStartDate" value=""  autocomplete="off">
<input type="hidden" id="hiddtxtendDate" name="hiddtxtendDate" value="" autocomplete="off">
<input type="hidden" id="hiddtxtformatType" name="hiddtxtformatType" value=""autocomplete="off">
<input type="hidden" id="hiddtxtemailTo" name="hiddtxtemailTo" value=""  autocomplete="off">
<input type="hidden" id="hiddtxtemailCC" name="hiddtxtemailCC" value="" autocomplete="off">
<input type="hidden" id="hiddtxtburstId" name="hiddtxtburstId" value="">
<input type="hidden" id="hiddtxtReportEmptyFlag" name="hiddtxtReportEmptyFlag" value="">
<input type="hidden" id="hiddtxtscheduleSequenceNo" name="hiddtxtscheduleSequenceNo" value="">
<input type="hidden" id="hiddtxtScheduleType" name="hiddtxtScheduleType" value="" autocomplete="off">
<input type="hidden" id="hiddtxtScheduleStatus" name="hiddtxtScheduleStatus" value="" autocomplete="off">
<input type="hidden" id="hiddtxtScalingfactor" name="hiddtxtScalingfactor" value="" autocomplete="off">
<input type="hidden" id="hiddtxtSfactorPromt" name="hiddtxtSfactorPromt" value="" autocomplete="off">
<input type="hidden" id="hiddtxtpromptValue1" name="hiddtxtpromptValue1" value="">
<input type="hidden" id="hiddtxtpromptValue2" name="hiddtxtpromptValue2" value="" autocomplete="off">
<input type="hidden" id="hiddtxtpromptValue3" name="hiddtxtpromptValue3" value="" autocomplete="off">
<input type="hidden" id="hiddtxtpromptValue4" name="hiddtxtpromptValue4" value="" autocomplete="off">
<input type="hidden" id="hiddtxtpromptValue5" name="hiddtxtpromptValue5" value="" autocomplete="off">
<input type="hidden" id="hiddtxtpromptValue6" name="hiddtxtpromptValue6" value="" autocomplete="off">
<input type="hidden" id="hiddtxtpromptValue1Desc" name="hiddtxtpromptValue1Desc" value="">
<input type="hidden" id="hiddtxtpromptValue2Desc" name="hiddtxtpromptValue2Desc" value="" autocomplete="off">
<input type="hidden" id="hiddtxtpromptValue3Desc" name="hiddtxtpromptValue3Desc" value="" autocomplete="off">
<input type="hidden" id="hiddtxtpromptValue4Desc" name="hiddtxtpromptValue4Desc" value="" autocomplete="off">
<input type="hidden" id="hiddtxtpromptValue5Desc" name="hiddtxtpromptValue5Desc" value="" autocomplete="off">
<input type="hidden" id="hiddtxtpromptValue6Desc" name="hiddtxtpromptValue6Desc" value="" autocomplete="off">
<input type="hidden" id="hiddtxtPromptCount" name="hiddtxtPromptCount" value="" autocomplete="off">
<input type="hidden" id="hiddtxtTblHeight" name="hiddtxtTblHeight" value="" autocomplete="off">
<input type="hidden" id="hiddtxtTblWidth" name="hiddtxtTblWidth" value="" autocomplete="off">
<input type="hidden" id="hiddtxtSfactor" name="hiddtxtSfactor" value="" autocomplete="off">
<input type="hidden" id="hiddtxtDDExport" name="hiddtxtDDExport" value="" autocomplete="off">
<input type="hidden" id="hidtxtNewRadioflag" name="hidtxtNewRadioflag" value="">
<input type="hidden" id="hiddtxtErrorCodeR" name="hiddtxtErrorCodeR" value="" autocomplete="off">
<input type="hidden" id="hiddtxtburstFlag" name="hiddtxtburstFlag" value="" autocomplete="off">
<input type="hidden" id="hiddtxtFTPDetail" name="hiddtxtFTPDetail" value="" autocomplete="off">
<input type="hidden" id="hiddtxtScheduleOption" name="hiddtxtScheduleOption" value="" autocomplete="off">
<input type="hidden" id="hidtxtReporttypeXBRL" name="hidtxtReporttypeXBRL" value="" autocomplete="off">
<input type="hidden" id="hidtxtFormatTypeXBRL" name="hidtxtFormatTypeXBRL" value="" autocomplete="off">

<div id="lightcontentSelection"  class="white_overlaycontentreviewselection" style="border:3px solid #004e78 !important;margin:auto !important;"></div>
<div id="fadecontentSelection" class="black_overlaycontentselection">  
	 <input type="hidden" id="hiddenGetReportType" value=""> 
 	 <input type="hidden" id="activeNODE" value=""> 	
</div>

<!-- For FTP SCHEDULE Pop Up -->
<div id="lightcontentFTP" class="white_overlaycontentFTPPop">
	<div class="wowwindow-controlbar">
		<div onclick="lightcloseFTPMapping();" title="<message:message code="clickToClose"/>" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
		<div id="show_hide" title="<message:message code="clickToMinimize"/>" style="margin-top:5px;cursor:pointer;" class="x-tool x-tool-toggle "></div>
		<span class="wowwindow-title">FTP Credential</span>
	</div>
	<div class="slidingDiv" style="display: block;padding:0px !important;background-color:#000;height:500px;">
	</div>
</div>
<div id="fadecontentFTP" class="black_overlaycontentFTP"></div>

<!-- For XBRL Report Format Type -->
<div id="lightcontentXBRL"  class="white_overlaycontentreviewselection" style="z-index: 99999; display: none; width: 44%; left: 30%; top: 2%; height: 190px; border: 4px solid rgb(18, 93, 132); ">
	<div class="wowwindow-controlbar">
		<div class="close" style="cursor:pointer;margin-top:5px;" onClick="lightcloseXBRL();"></div>	
		<div class="wowwindow-title"> </div>
	</div>
	<div class="slidingDivSelection x-window-body" style="display:block; background-color:#C7D6E9; height:80% !important; width:99.5%; border:1px solid #DFE8F6; padding-bottom:0px !important;">
	<div style="margin: 5px 10px; background:#fff;height:55px;border: 1px solid #999;">
		<table id="tableID" style="width:280px; margin:0px auto;">
		<tbody>		 
			<tr> 
				<td nowrap id="tdID"> <message:message code="formatType" /> : </td>
				<td id="tdID" class="clsFormatTypeTD">	
					<div style="float:left;"> 
						<label for="chkExcel" style="margin-right:10px; cursor:pointer; white-space:nowrap; font-weight:normal;"> 
							<input type="radio" checked="checked" name="radioFormateType" id="chkExcel" value="EXCEL" style="margin-right:5px; cursor:pointer;  display:inline-block;"> <message:message code="excel" />
						</label>
					</div>  
					<div style="float:left; margin-left:15px;"> 
						<label for="chkXBRL" style="margin-right:10px; cursor:pointer; white-space:nowrap; font-weight:normal;">	
							<input type="radio" name=radioFormateType id="chkXBRL" value="XBRL" style="margin-right:5px; cursor:pointer;  display:inline-block;"> <message:message code="xbrl" />
						</label> 
					</div>
				</td>
			</tr>	
			</tbody>
	 	</table>
	 	</div>
	 	<div style="margin: 10px 10px; background:#fff;height: 60px;border: 1px solid #999;"> 
	 	<table style="margin: 0px auto;">
				<tr>
				<td><a href="#" title="<message:message code="ok" />" id="btnFormatTypeOK" class="button approve" style="width: 35px;"><message:message code="ok" /></a></td>
				</tr>
		 </table>
	 	</div>
	</div>
</div>

<div id="lightcontentQueryPropmtPop" class="white_overlaycontentQuery">
	<div class="wowwindow-controlbarQuery">
	<div class="del"><a href="#" onclick="lightcloseQueryPromptPop(this);" title="Close Panel">X</a></div>
		<span class="wowwindow-titleQuery">Report Prompts</span>
	</div>
	<div class="slidingDivQueryPromptPop" style="display: block;background-color:#D4EEF9;">
	</div>
</div>

<div id="lightcontentQueryDrillDownPop" class="white_overlaycontentQueryDrillDown">
	<div class="wowwindow-controlbarQuery">
	<div class="del"><a href="#" onclick="lightcloseQueryPromptPop(this);" title="Close Panel">X</a></div>
		<span class="wowwindow-titleQuery">Report Prompts</span>
	</div>
	<div class="slidingDivQueryDrillDownPop" style="display: block;background-color:#D4EEF9;">
	</div>
</div>

<div id="lightcontentReportGenPop" class="white_overlaycontentReportGenPop">
	<div class="wowwindow-controlbar">
		<div class="del"><span class="wowwindow-titleQuery">Report Prompts</span><a href="#" onclick="lightcloseReportGenPop(this);" title="Close Report" class='fr'>X</a></div>
	</div>
	<div class="slidingDivReportGenPop">
		<div class="bor999 whiteBg repGenPromptHead">
		</div>
		<form  action="post" name="frmVrdReportDesign" id="frmVrdReportDesign">
			<div id='txtCnt'></div>
			<div class="exportButtonsHbox clear"></div>
			<div class="panelFluid">
				<div class="container-fluid">
					<div id="layout" style="display:none;">
						<div>
							<!-- <button id="addNewWidget" data-bind="click: addNewWidget">Add new widget</button> -->
							<button id="addNewWidget">Add new widget</button>
						</div>
					</div>
					<!-- <div id="leftPane">
							<a href="#leftpanel3" id="show_split" class="ui-link"><img id="minimizeWid" src="images/mini-left.png"></a>
					</div>
 -->					<!-- <div id="leftdock">
						<div style="background: #23a0cd;">
							<div class="gridPropHead">Prompts</div>
						</div>
					</div> -->
					<div class="gridAreaHold" id="gridAreaHold">
						<!-- <div class="gridArea" id="gridArea" data-bind="component: {name: 'dashboard-grid1', params: $data}"></div> -->
						<div class="grid-stack"></div>
					</div>
				</div>
				<div class="xmlValues"></div>
			</div>
		</form>
	</div>
</div>

<div id="lightcontentreview" class="white_overlaycontentreview" style="z-index:9999">
	<div class="wowwindow-controlbar">
		<div onclick="lightclosereview();" title="<message:message code="clickToClose"/>" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
		<span class="wowwindow-title"><message:message code="review" /></span>
	</div>
	<div class="slidingDivreview" style="display: block;background-color:#000;height:500px;width:560px;">
	</div>
</div>
<div id="fadecontentreview" class="black_overlaycontentreview"></div>	


<div id="runtimePopUpOverlay"></div>
<div id="runtimePopup">
	<div id="runtimePopupHead">
		<div class="wowwindow-controlbar">
			<div class="del clear">
				<span class="realTimePromptValTitle fl">Real Time Prompt values</span>
				<a href="#" class='fr' onclick="fnCloseGetRealTimeValuePop();" title="Close Panel">X</a>
			</div>
		</div>
	</div>
	<div id="runtimePopupBody"></div>
	<div id="runtimePopupFoot">
		<a href="javascript:;" class="button approve" title="Save" onclick="fnSaveRealTimeValue()">Ok</a>
	</div>
</div>

<div id="fadecontentXBRL" class="black_overlaycontentselection"></div>

<div id="lightcontentMagreview" class="classFixed" style="z-index:9999;left: 20%;right: 20%;margin: 0 auto;max-width:60%;">
		<div class="wowwindow-controlbar">
			<div onclick="fnMagClose();" title="<message:message code="clickToClose"/>" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
			<span class="wowwindow-title"><message:message code="review" /></span>
		</div>
		<div class="slidingDivreview" style="display: block;background-color:#FFF;border:none;width:100%;">
			<input type='hidden' id='magPromptId' value=''/>
			<div class="clear">
				<div class="midCol1 Column">
				</div>
				<div class="midCol Column">
					<img src="images/col_right.png" onclick="fnConfirmSelected()" id="midColRt" style="display:block;cursor:pointer;">
			 	</div>
			 	<div class="midCol2 Column" style="width:300px !important">
			 	</div>
		 	</div>
			<div class="confirmTable" align="center">
				<table style="width:auto;">
					<tbody>
						<tr>
							<td style="padding-right:15px"><a href="#" title="Ok" id="magOk" onclick="fnMagSave();" class="button approve">Ok</a></td>
							<td style="padding-left:15px"><a href="#" title="Cancel" id="cancel" onclick="fnMagClose();" class="button reject">Cancel</a></td>
						</tr>
					</tbody>
				</table>
			</div>
		</div>
	</div>

<!-- End XBRL Report Format Type -->
<script>

function refreshTree(){
	var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
	var queryString="";
	queryString=queryString+'&csrfPreventionSalt='+saltToken;
	 var tree = $("#tree").fancytree("getTree");
	 if(ajx_req1){
		  	ajx_req1.abort();
	   	}
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1=$.ajax({
			    url: "ReportWriter.htm?"+queryString, 
			    type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
			    cache: false,
			    beforeSend: function (){
			     showProgressBar();
			    },
			    complete: function (){
			     hideProgressBar();
			     //geting the tree nodes as a object 
				    var tree = $("#tree").fancytree("getTree");
				    //tree.options.filter.mode = "dimm";
				    //for expand function of tree
				    $("#expand").on('click', function (e){
				        e.preventDefault();
				        // Expand all tree nodes
				        tree.visit(function (node){
				            node.setExpanded(true);
				        });
					    setTimeout(function(){
					    	DestroyTreeColorFun();
					    },100); 			    
					    setTimeout(function(){
						    treeColorFun();
					    },200); 
				    });
				    //for collapse function of a tree
				    $("#collapse").on('click', function (e){
				        e.preventDefault();
				        // Expand all tree nodes
				        tree.visit(function (node){
				            node.setExpanded(false);
				        });
					    setTimeout(function(){
					    	DestroyTreeColorFun();
					    },100); 			    
					    setTimeout(function(){
						    treeColorFun();
					    },200); 
				    });
				    
				    //for filter function of tree
				    $("input[name=filterString]").keyup(function (e){
				        var n;
				        match = $(this).val();
				        if (e && e.which === $.ui.keyCode.ESCAPE || $.trim(match) === ""){
				            tree.clearFilter();
				            $("input[name=filterString]").val("");
				            tree.reload();
							    DestroyTreeColorFun();
							    setTimeout(function(){
								    treeColorFun();
							    },100); 
				            return;
				        }
				        tree.visit(function (node){
				            node.setExpanded(true);
				        });
				        $('.fancytree-hide').parent().css("display","block");
				        //tree.options.filter.mode = "dimm";
				        n = tree.filterNodes(match, true);
				        $('.fancytree-hide').parent().css("display","none");
					    setTimeout(function(){
					    	DestroyTreeColorFun();
					    },100); 			    
					    setTimeout(function(){
						    treeColorFun();
					    },200); 
				    });
				    
				    $("#tree").css("display","none");
				    tree.visit(function (node){
			            node.setExpanded(true);
			        });
				    tree.visit(function (node){
			            node.setExpanded(false);
			        });
				    setTimeout(function(){
				    	DestroyTreeColorFun();
				    },400);
					setTimeout(function(){
					    treeColorFun();
					    $("#tree").css("display","block");
				    },500);
			    },
				success: function (output){
					 var el = document.createElement( 'div' );
		             el.innerHTML = output;
		             var out1 = $(el).find('#tree').html();
		             $('#tree').html(out1);
				      $(":ui-fancytree").fancytree("destroy");
		             $("#tree").fancytree({
		 		        extensions: ["filter"],
		 		        activate: function (event, data){
		 					clickHandler(event, data)		      
		 		        },
		 		        filter: {
		 		           mode: "hide",
		 		           autoApply: true
		 		        },  
		 		        dblclick: function (event, data){
		 		        	setTimeout(function(){
		 				    	DestroyTreeColorFun();
		 				    },100); 			    
		 				    setTimeout(function(){
		 					    treeColorFun();
		 				    },200);         	        
		 		        	//dblClickHandler(event, data)
				       		if(data.node.data.reporttype != "V"){
						    	dblClickHandler(event, data);
						    }else{
						    	dblVCClickHandler(event, data);
						    }
		 		        }
		 		    });
			    }  
			});
}
function lightcloserptPage(){ 
	 document.getElementById('lightcontentSelection').style.display='none';
 	 document.getElementById('fadecontentSelection').style.display='none';
 	 $('body > #commonOverlay').remove();
}
function lightDailogPopClose(){ 
    document.getElementById('lightcontentSelection').style.display='none';
    document.getElementById('fadecontentSelection').style.display='none';  
}

function lightcloseXBRL(){ 
     document.getElementById('lightcontentXBRL').style.display='none';
     document.getElementById('fadecontentXBRL').style.display='none'; 
	 $('body > .promptPopupWindow > .x-window-bwrap > .ext-el-mask').remove(); 
}

$(document).ready(function (){

	if(reportData =="0"){
 		$.msgBox({
		    title:"Report Suite",
		    content:"No report found",
	    	type : "error"
		});
 	}else{
		if ($.browser.msie  && parseInt($.browser.version, 10) == 9){
			if($('.treearea').length > 0){
				$('.treearea').css({'background':'url(images/TreeGradientBg20x20.png) repeat'});
			 }
		} // End IE9
		
	 	$.fn.textWidth = function(text, font) { // Text width calculation
		    if (!$.fn.textWidth.fakeEl) $.fn.textWidth.fakeEl = $('<span>').hide().appendTo(document.body);
		    $.fn.textWidth.fakeEl.text(text || this.val() || this.text()).css('font', font || this.css('font'));
		    return $.fn.textWidth.fakeEl.width();
		};

	    //intial disable of schedule rept btn
	    $('#scheBtn').attr("disabled", true);
	    //loader hide
	    $('.loader').hide();
	    //setting the height
	    if( (screen.availHeight || screen.height-30) <= window.innerHeight) {
   		// browser is fullscreen
				var myHeight=screen.availHeight-100;
		}else{
			 var myHeight=screen.availHeight-200;
		}
			var headerHeight=$('#adminheader').height();
			var minusHeight=myHeight-headerHeight;
			/* $('.treearea').height(minusHeight); */
			setTimeout(function () {resizeGrid()}, 100); 
			var westPanel = $("#west-panel-xcollapsed").width();
		var westPanelApprox = 20 + westPanel;
		var windowWidth = $(window).width();
		reptPanelWidth = windowWidth - westPanelApprox;
		//initiating the tree
	    $("#tree").fancytree({
	        extensions: ["filter"],
	        activate: function (event, data){
				clickHandler(event, data)		      
	        },
	        filter: {
	           mode: "hide",
	           autoApply: true
	        },  
	        dblclick: function (event, data){
		        
			    setTimeout(function(){
			    	DestroyTreeColorFun();
			    },100); 			    
			    setTimeout(function(){
				    treeColorFun();
			    },200);  
	       		if(data.node.data.reporttype != "V"){
	       			dblClickHandler(event, data);
			    }else{
			    	dblVCClickHandler(event, data);
			    } 	
	        }
	    });

	    //geting the tree nodes as a object 
	    var tree = $("#tree").fancytree("getTree");
	    //tree.options.filter.mode = "dimm";
	    //for expand function of tree
	    $("#expand").on('click', function (e){
	        e.preventDefault();
	        // Expand all tree nodes
	        tree.visit(function (node){
	            node.setExpanded(true);
	        });
		    setTimeout(function(){
		    	DestroyTreeColorFun();
		    },100); 			    
		    setTimeout(function(){
			    treeColorFun();
		    },200); 
	    });
	    //for collapse function of a tree
	    $("#collapse").on('click', function (e){
	        e.preventDefault();
	        // Expand all tree nodes
	        tree.visit(function (node){
	            node.setExpanded(false);
	        });
		    setTimeout(function(){
		    	DestroyTreeColorFun();
		    },100); 			    
		    setTimeout(function(){
			    treeColorFun();
		    },200); 
	    });
	    
	    //for filter function of tree
	    $("input[name=filterString]").keyup(function (e){
	        var n;
	        match = $(this).val();
	        if (e && e.which === $.ui.keyCode.ESCAPE || $.trim(match) === ""){
	            tree.clearFilter();
	            $("input[name=filterString]").val("");
	            tree.reload();
				    DestroyTreeColorFun();
				    setTimeout(function(){
					    treeColorFun();
				    },100); 
	            return;
	        }
	        tree.visit(function (node){
	            node.setExpanded(true);
	        });
	        $('.fancytree-hide').parent().css("display","block");
	        //tree.options.filter.mode = "dimm";
	        n = tree.filterNodes(match, true);
	        $('.fancytree-hide').parent().css("display","none");
		    setTimeout(function(){
		    	DestroyTreeColorFun();
		    },100); 			    
		    setTimeout(function(){
			    treeColorFun();
		    },200); 
	    });
	    
	    $("#tree").css("display","none");
	    tree.visit(function (node){
            node.setExpanded(true);
        });
	    tree.visit(function (node){
            node.setExpanded(false);
        });
	    setTimeout(function(){
	    	DestroyTreeColorFun();
	    },400);
		setTimeout(function(){
		    treeColorFun();
		    $("#tree").css("display","block");
	    },500);
		$(window).resize( function () {
			setTimeout(function () {resizeGrid()}, 100);
	    });  
 	}

});
function resizeGrid(){
	var cenH=$('#center').parent().height();
	$('.treearea').height((cenH-50)+"px");
}

$(function () {
	var gridTemplate = '<div class="grid-stack-item" >'+ // \'data-gs-auto\': $data.auto, \'data-gs-float\': $data.auto_float, \'data-gs-locked\': $data.locked, \'data-gs-no-resize\': $data.no_resize, \'data-gs-no-move\': $data.no_move 
							' <div class="grid-stack-item-content">'+
						'<div class="grid-panel-title clear">'+
							'<div class="headLeft fl">'+
								'<div class="head">'+
									'<span class="panelTitle fl" style="color:maroon;width:250px;">Panel </span>'+
									//'<label class="fr"><b>Panel Title</b></label>'+
									'<label class="fr"><b></b></label>'+
								'</div>'+
							'</div>'+
							'<div class="headRight fr">'+
							'<div class="objIcon">'+
							'</div>'+
							'<div class="del">'+
								'<a href="javascript:;" name="toggleBtn" onclick="removePanel();" title="Close"><i class="icomoon-icon-close"></i></a>'+
							'</div>'+
							'</div>'+
							'</div>'+
						'<div class="ctn"></div>'+
						'</div>'+
						'   </div>'+
						'</div> ';
    var options = {
        float: false,
        disableDrag:true,
        disableResize: true
    };
    $('#frmVrdReportDesign .grid-stack').gridstack(options);
	var widgetWidth = "";
	var widgetHeight = "";
	var widgetWidth1 = 3;
	var widgetHeight1 = 3;
    new function () {
        this.items = [];
        this.grid = $('#frmVrdReportDesign .grid-stack').data('gridstack');
        this.addNewWidget = function () {
            var node = this.items.pop() || {
            	x: 0,
                y: 0,
                width: 6,
                height: 3,
                auto: true,
                autoPosition: true
            };
            this.grid.addWidget($(gridTemplate), node.x, node.y, node.width, node.height, node.autoPosition);
        }.bind(this);
        $('#frmVrdReportDesign #addNewWidget').click(this.addNewWidget);
        
        setTimeout(function(){
        	altSeq();
        }, 1000);
    };
});
function GetIEVersion() {
	  var sAgent = window.navigator.userAgent;
	  var Idx = sAgent.indexOf("MSIE");
	  // If IE, return version number.
	  if (Idx > 0) 
	    return parseInt(sAgent.substring(Idx+ 5, sAgent.indexOf(".", Idx)));
	  // If IE 11 then look for Updated user agent string.
	  else if (!!navigator.userAgent.match(/Trident\/7\./)) 
	    return 11;
	  else
	    return 0; //It is not IE
  }
		//for popup
		//for tree click event
function fnScheduleReport(){
	var ajx_req1;
	 if(ajx_req1){
	     	ajx_req1.abort();
	     }
      var node = $("#tree").fancytree("getActiveNode");
		 var reportID=node.data.reportid;
		 var reportType = node.data.reporttype;
		 var queryString = 'reportId='+ reportID +'&userId='+userID +'&reportType='+reportType;
		 document.getElementById('hiddtxtburstFlag').value = node.data.burstflag;
			var PromptID1Label=node.data.promptlabel1;
			var PromptID2Label=node.data.promptlabel2;
			var PromptID3Label=node.data.promptlabel3;
			var PromptID4Label=node.data.promptlabel4;
			var PromptID5Label=node.data.promptlabel5;
			var PromptID6Label=node.data.promptlabel6;
			var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
			queryString  = queryString+'&promptLabel1=' +PromptID1Label+'&promptLabel2=' +PromptID2Label+'&promptLabel3=' +PromptID3Label+'&promptLabel4=' +PromptID4Label+'&promptLabel5=' +PromptID5Label+'&promptLabel6=' +PromptID6Label+'&csrfPreventionSalt='+saltToken;
				 if(ajx_req1){
				  	ajx_req1.abort();
			   	}
		 			fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'ScheduleReportPop.html?' + queryString,
		      		type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
				    beforeSend: function (){
				         showProgressBar();
				    },complete: function (){
				          hideProgressBar();
				          var node = $("#tree").fancytree("getActiveNode");		            
						  var reportNodetitle = node.title.replace("&amp;", "&");
				          $('#lightcontentSelection > .wowwindow-controlbar > .wowwindow-title').text(reportNodetitle); 			       
				          document.getElementById('lightcontentSelection').style.display='block';
				     	  document.getElementById('fadecontentSelection').style.display='block';      
				     	  if ($(window).width() > 1280){
				     		//$('#lightcontentSelection').css('width','70%');
				     	  }else{
				     		//$('#lightcontentSelection').css('width','54%');
					      }
				     	  /* $('#lightcontentSelection').css('left','24%');
				     	  $('#lightcontentSelection').css('top','5%'); */
				     	  $('#lightcontentSelection').css('border','4px solid #125D84');
				     	 $('#lightcontentSelection').css('top','0%');
				     	  var cenH=$('#center').parent().height();
				     	 var dataH=cenH - 50;
	    			     $('.slidingDivSelection').css('height',dataH+"px");
				     	  $('body').append('<div id="commonOverlay"></div>');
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
				    },success: function(output) {
				         if(output!="" && output!="0"){			        		       		        
				       		 $('#lightcontentSelection').html(output);
				         }else{ 			           
				         	$('#lightcontentSelection').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/></p>');
				         }
		     		 }
		     });			
}		
var stable;		
function clickHandler(event, data){	
		    $("#activeNODE").val(data.node.data.reportid);
		    document.getElementById('hiddenGetReportType').value = data.node.data.reporttype;
		    document.getElementById('hiddtxtSfactorPromt').value = data.node.data.sfactor;
		    
		    if (data.node.hasChildren() == false){
		        if (data.node.data.reporttype != 'C'){
		            $('#scheBtn').removeAttr('disabled');
	                $("#scheBtn").css("opacity", "1");
	                $("#scheBtn").css("cursor", "pointer");
	                //-----------------	    
					var ajx_req1;  
		        }else{			        
		            $('#scheBtn').attr('disabled', true);
		            $("#scheBtn").off("click");
	                $("#scheBtn[disabled]").css("opacity", "0.5");
	                $("#scheBtn[disabled]").css("cursor", "default"); 
		        }
			// Execute btn click	  
				 $('#exeBtn').unbind().click(function() {
					 var node = $("#tree").fancytree("getActiveNode");
					 var reportID=node.data.reportid;
					 var PromptID1=node.data.promptid1;
					 var PromptID2=node.data.promptid2;
					 var PromptID3=node.data.promptid3;
					 var PromptID4=node.data.promptid4;
					 var PromptID5=node.data.promptid5;
					 var PromptID6=node.data.promptid6;
					 
					 var PromptID1Label=node.data.promptlabel1;
					 var PromptID2Label=node.data.promptlabel2;
					 var PromptID3Label=node.data.promptlabel3;
					 var PromptID4Label=node.data.promptlabel4;
					 var PromptID5Label=node.data.promptlabel5;
					 var PromptID6Label=node.data.promptlabel6;
					 if (node.data.promptid1 != null && $.trim(node.data.promptid1) != ''){
						 var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
						 var queryString = 'reportId='+ reportID +'&promptId1='+PromptID1+'&promptId2='+(PromptID2 == null ? '' : PromptID2)+ '&promptId3='+(PromptID3 == null ? '' : PromptID3)+ '&promptId4='+(PromptID4 == null ? '' : PromptID4)+'&promptId5='+(PromptID5 == null ? '' : PromptID5)+'&promptId6=' +(PromptID6 == null ? '' : PromptID6);
						 queryString  = queryString+'&promptLabel1=' +PromptID1Label+'&promptLabel2=' +PromptID2Label+'&promptLabel3=' +PromptID3Label+'&promptLabel4=' +PromptID4Label+'&promptLabel5=' +PromptID5Label+'&promptLabel6=' +PromptID6Label+'&csrfPreventionSalt='+saltToken;
						  ajx_req1 = $.ajax(
						            {
						                url: 'ReportPrompts.html?' + queryString,
						                type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
						                async: false,
						                cache: false,
						                beforeSend: function ()
						                {
							                showProgressBar();			                
						                },
						                complete: function ()
						                {  
						                	 if(node.data.reporttype == 'X'){
								                	document.getElementById('hidtxtReporttypeXBRL').value=node.data.reporttype;
								                	$('input#hidtxtReporttypeXBRL').attr('class',data.node.data.reporttitle);
									         }
								             
						                	if ($.browser.msie  && parseInt($.browser.version, 10) == 9){
						                		if($('#rept_bottom > #rept_bottom_left > .popupTreeArea').length > 0){
						                			$('#rept_bottom > #rept_bottom_left > .popupTreeArea').css({'background':'url(images/TreeGradientBg20x20.png) repeat'});
						                		 }
						                	} // End IE9
							   			     var Winwidth = $(window).width();
							   				 if(Winwidth > 1280){
							   					 $('#rept_popup > #promptForm > #rept_bottom > #rept_bottom_right > .reptPromtRow > .rptPromtLabel').css({"width":"auto","min-width":"28%","max-width":"40%"});
							   				  }		
						                	if ($('#scalingFactor_chosen').length > 0)
								           	  {	
								           		//$('#scalingFactorTable').css('width', '220px');
								           		//$('#scalingFactor_chosen').css('width', '140px');
								           		if (GetIEVersion() > 0){
								           			if(Winwidth == 1366){
								           				$('#rept_top').css('height', '26px');
										           		$('#scalingFactorTable').css('width', '180px');
									   				  }	
									        	 }
								           	  }
					                		   //$('.promptPopupWindow').removeAttr('style');
					                		   $('.promptPopupWindow').css('position','absolute');
					    			           $('.promptPopupWindow').css('z-index','9993');
					    			           $('.promptPopupWindow').css('text-align','center');
					    			           $('.promptPopupWindow').css('top','17%');
						    			       if($('#rept_popup > #promptForm > #rept_bottom > #rept_bottom_right').length > 0 
						   						        && $('#rept_popup > #promptForm > #rept_bottom > #rept_bottom_left').length > 0 
						   						        && document.getElementById('rept_bottom_left').style.display != 'none'
						   						        && document.getElementById('rept_bottom_right').style.display != 'none'
						   					            )
						   			           {
						   				           $('.promptPopupWindow').css('left','8%');
						   				           $('.promptPopupWindow').css('min-width','50%');
						   				       }else if(($('#rept_popup > #promptForm > #rept_bottom > #rept_bottom_right').length > 0 
						   						        && $('#rept_popup > #promptForm > #rept_bottom > #rept_bottom_left').length > 0) 
						   						        && (document.getElementById('rept_bottom_left').style.display == 'none'
						   						        || document.getElementById('rept_bottom_right').style.display == 'none')
						   					            )
						   			           {
						   				    	   $(".promptPopupWindow").addClass("width50Percnt");
						   				    	   $('#rept_bottom_left').addClass("width100Percnt");
						   				    	   $('#rept_bottom_right').addClass("width100Percnt");
						   				    	   $(".promptPopupWindow").addClass("left25Percnt");
						   				       }else if(($('#rept_popup > #promptForm > #rept_bottom > #rept_bottom_right').length > 0 
						   						        && $('#rept_popup > #promptForm > #rept_bottom > #rept_bottom_left').length > 0) 
						   						        && (document.getElementById('rept_bottom_left').style.display != 'none'
						   						        || document.getElementById('rept_bottom_right').style.display == 'none')
						   					            )
						   			           {
						   				    	   $(".promptPopupWindow").addClass("width50Percnt");
						   				    	   $('#rept_bottom_left').addClass("width100Percnt");
						   				    	   $(".promptPopupWindow").addClass("left25Percnt");
						   				       }else if(($('#rept_popup > #promptForm > #rept_bottom > #rept_bottom_right').length > 0 
						   						        && $('#rept_popup > #promptForm > #rept_bottom > #rept_bottom_left').length > 0) 
						   						        && (document.getElementById('rept_bottom_left').style.display == 'none'
						   						        || document.getElementById('rept_bottom_right').style.display != 'none')
						   					            )
						   			           {
					   				    	   $(".promptPopupWindow").addClass("width50Percnt");
					   				    	   $('#rept_bottom_right').addClass("width100Percnt");
					   				    	   $(".promptPopupWindow").addClass("left25Percnt");
						   			           }else if($('#rept_popup > #promptForm > #rept_bottom > #rept_bottom_right').length > 0){
						   					       $(".promptPopupWindow").addClass("width50Percnt");
						   				    	   $('#rept_bottom_right').addClass("width100Percnt");
						   				    	   $(".promptPopupWindow").addClass("left25Percnt");
						   				       }else if($('#rept_popup > #promptForm > #rept_bottom > #rept_bottom_left').length > 0){
						   				    	   $(".promptPopupWindow").addClass("width50Percnt");
						   				    	   $('#rept_bottom_left').addClass("width100Percnt");
						   				    	   $(".promptPopupWindow").addClass("left25Percnt");
						   					   }else{
						   						   $(".promptPopupWindow").addClass("width50Percnt");
						   				    	   $(".promptPopupWindow").addClass("left25Percnt");
						   						   }
						   			           if ($(window).height() < 960){
						   	                		 $('.promptPopupWindow').css('top','20%');
						   		                   }
								           		setTimeout(function(){
									           			if($('div.msgBox').length > 0){
									           			 	 document.getElementById('dialog_overlay').style.display = 'block';
													    	 $('.promptPopupWindow').css('z-index','100');
													    	 $('input.msgButton').on('click',function(){
													    		 $('.promptPopupWindow').css('z-index','9993');
													    		 document.getElementById('dialog').style.display = 'none';
																 document.getElementById('dialog_overlay').style.display = 'none';
													    	 });
													    }
									           }, 100);
						                	hideProgressBar();						                	 
						                },
						                success: function (output)
						                { 
						                    if (output != "" && output != "0"){	 
						                    	$('#popupDivs').append("<div id='rept_popup' class='x-hidden'></div>");
						                    	$('#rept_popup').html(output);
						                    }else{
						                    	$('#popupDivs').append("<div id='rept_popup' class='x-hidden'></div>");
						                        $('#rept_popup').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound" javaScriptEscape="true" /></p>');
						                    } 
						                }

						            });
								  winPrompt = new Ext.Window({
									  constrain:true,
						                closeAction: 'hide',
						                title: data.node.title,
						                contentEl: "rept_popup",
						                resizable: false,
						                cls :'promptPopupWindow',
						                bodyStyle:'padding:10px;',
						                height:675,
						                layout: 'fit',
						                plain: true,
						                modal: true,
						                hideMode:"offsets",
						                listeners:{
							            	hide:function(){// Prompt Close event
								            	winPrompt.destroy();
							            		document.getElementById('hidtxtReporttypeXBRL').value ="";
								            	}
										}
		
						            });
						            //scaling factor show/hide
						            /* if (node.data.reporttype == 'L'){			            		            	 
						                $("#scalingFactorTable").css('display', 'none');
						            }else{		           		
						                $("#scalingFactorTable").css('display', 'block'); 
						            } */
						            //show popup
						            winPrompt.show(this);
						            $('#cancel').on('click', function (){
						            	winPrompt.hide(this);
						            	winPrompt.destroy(); 
						            	document.getElementById('hidtxtReporttypeXBRL').value ="";
						            });

						               var REPPROMCONID=$('#rept_popup').parent().attr('id');
							     	   $('#'+REPPROMCONID+'').css('background-color','red');
							     	   //$('.promptPopupWindow').removeAttr('style');
							     	   $('.promptPopupWindow').css('position','absolute');
							           $('.promptPopupWindow').css('z-index','9993');
							           $('.promptPopupWindow').css('text-align','center');
							           $('.promptPopupWindow').css('top','17%');
							           if($('#rept_popup > #promptForm > #rept_bottom > #rept_bottom_right').length > 0 
				   						        && $('#rept_popup > #promptForm > #rept_bottom > #rept_bottom_left').length > 0 
				   						        && document.getElementById('rept_bottom_left').style.display != 'none'
				   						        && document.getElementById('rept_bottom_right').style.display != 'none'
				   					            )
				   			           {
				   				           $('.promptPopupWindow').css('left','9%');
				   				           $('.promptPopupWindow').css('min-width','50%');
				   				       }else if(($('#rept_popup > #promptForm > #rept_bottom > #rept_bottom_right').length > 0 
				   						        && $('#rept_popup > #promptForm > #rept_bottom > #rept_bottom_left').length > 0) 
				   						        && (document.getElementById('rept_bottom_left').style.display == 'none'
				   						        || document.getElementById('rept_bottom_right').style.display == 'none')
				   					            )
				   			           {
				   				    	   $(".promptPopupWindow").addClass("width50Percnt");
				   				    	   $('#rept_bottom_left').addClass("width100Percnt");
				   				    	   $('#rept_bottom_right').addClass("width100Percnt");
				   				    	   $(".promptPopupWindow").addClass("left25Percnt");
				   				       }else if(($('#rept_popup > #promptForm > #rept_bottom > #rept_bottom_right').length > 0 
				   						        && $('#rept_popup > #promptForm > #rept_bottom > #rept_bottom_left').length > 0) 
				   						        && (document.getElementById('rept_bottom_left').style.display != 'none'
				   						        || document.getElementById('rept_bottom_right').style.display == 'none')
				   					            )
				   			           {
				   				    	   $(".promptPopupWindow").addClass("width50Percnt");
				   				    	   $('#rept_bottom_left').addClass("width100Percnt");
				   				    	   $(".promptPopupWindow").addClass("left25Percnt");
				   				       }else if(($('#rept_popup > #promptForm > #rept_bottom > #rept_bottom_right').length > 0 
				   						        && $('#rept_popup > #promptForm > #rept_bottom > #rept_bottom_left').length > 0) 
				   						        && (document.getElementById('rept_bottom_left').style.display == 'none'
				   						        || document.getElementById('rept_bottom_right').style.display != 'none')
				   					            )
				   			           {
			   				    	   $(".promptPopupWindow").addClass("width50Percnt");
			   				    	   $('#rept_bottom_right').addClass("width100Percnt");
			   				    	   $(".promptPopupWindow").addClass("left25Percnt");
				   			           }else if($('#rept_popup > #promptForm > #rept_bottom > #rept_bottom_right').length > 0){
				   					       $(".promptPopupWindow").addClass("width50Percnt");
				   				    	   $('#rept_bottom_right').addClass("width100Percnt");
				   				    	   $(".promptPopupWindow").addClass("left25Percnt");
				   				       }else if($('#rept_popup > #promptForm > #rept_bottom > #rept_bottom_left').length > 0){
				   				    	   $(".promptPopupWindow").addClass("width50Percnt");
				   				    	   $('#rept_bottom_left').addClass("width100Percnt");
				   				    	   $(".promptPopupWindow").addClass("left25Percnt");
				   					   }else{
				   						   $(".promptPopupWindow").addClass("width50Percnt");
				   				    	   $(".promptPopupWindow").addClass("left25Percnt");
				   						   }
				   			           if ($(window).height() < 960){
				   	                		 $('.promptPopupWindow').css('top','20%');
				   		                	 }
							     	   $('#'+REPPROMCONID+'').css('height','auto');
							        
						        }else{
						            handleDataChange('REPORTVIEW', data);
						        } 		
			            
				 });
			// end execute btn click		        
		    }else{
		        $('#scheBtn').attr('disabled', true);
		    }
  		}

	
		//for tree dblclick event
		function dblClickHandler(event, data){
			if (data.node.hasChildren() == false){
				if (data.node.data.promptid1 != null && $.trim(data.node.data.promptid1) != '') {
		            //Open Prompt Window
		            //Show progress bar if any
		            //showProgressBar();
		             var PromptID1Label=data.node.data.promptlabel1;
					 var PromptID2Label=data.node.data.promptlabel2;
					 var PromptID3Label=data.node.data.promptlabel3;
					 var PromptID4Label=data.node.data.promptlabel4;
					 var PromptID5Label=data.node.data.promptlabel5;
					 var PromptID6Label=data.node.data.promptlabel6;
					 var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
		           	 var queryString = 'reportId='+ data.node.data.reportid +'&promptId1='+data.node.data.promptid1+'&promptId2='+(data.node.data.promptid2 == null ? '' : data.node.data.promptid2)+ '&promptId3='+(data.node.data.promptid3 == null ? '' : data.node.data.promptid3)+ '&promptId4='+(data.node.data.promptid4 == null ? '' : data.node.data.promptid4)+'&promptId5='+(data.node.data.promptid5 == null ? '' : data.node.data.promptid5)+'&promptId6=' +(data.node.data.promptid6 == null ? '' : data.node.data.promptid6)+'&templateName='+data.node.data.templatename;
		           		queryString  = queryString+'&promptLabel1=' +PromptID1Label+'&promptLabel2=' +PromptID2Label+'&promptLabel3=' +PromptID3Label+'&promptLabel4=' +PromptID4Label+'&promptLabel5=' +PromptID5Label+'&promptLabel6=' +PromptID6Label+'&csrfPreventionSalt='+saltToken;
		           	ajx_req1 = $.ajax(
		            {
		                url: 'ReportPrompts.html?' + queryString,
		                type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		                async: false,
		                cache: false,
		                beforeSend: function ()
		                {
			                showProgressBar();
		                },
		                complete: function ()
		                {
			                if(data.node.data.reporttype == 'X'){
			                	document.getElementById('hidtxtReporttypeXBRL').value=data.node.data.reporttype;
			                	$('input#hidtxtReporttypeXBRL').attr('class',data.node.data.reporttitle);
				             }
		                	if ($.browser.msie  && parseInt($.browser.version, 10) == 9){
		                		if($('#rept_bottom > #rept_bottom_left > .popupTreeArea').length > 0){
		                			$('#rept_bottom > #rept_bottom_left > .popupTreeArea').css({'background':'url(images/TreeGradientBg20x20.png) repeat'});
		                		 }
		                	} // End IE9
			   			   	 var Winwidth = $(window).width();
			   				 if(Winwidth > 1280){
			   					 $('#rept_popup > #promptForm > #rept_bottom > #rept_bottom_right > .reptPromtRow > .rptPromtLabel').css({"width":"auto","min-width":"28%","max-width":"40%"});
			   				  }	
			   				if ($('#scalingFactor_chosen').length > 0)
				           	  {	
				           		//$('#scalingFactorTable').css('width', '220px');
				           		//$('#scalingFactor_chosen').css('width', '140px');
				           		if (GetIEVersion() > 0){
				           			if(Winwidth == 1366){
				           				$('#rept_top').css('height', '26px');
						           		$('#scalingFactorTable').css('width', '180px');
					   				  }	
					        	 }
				           	  }
			   				
			               if(data.node.data.reporttype == 'C' && data.node.data.reportid.indexOf('VITN') > -1){
			                	fnCBKHardCDRecordsForPrompts(data.node.data.reportid);
							}
				           	  
		                	hideProgressBar();
		                },
		                success: function (output)
		                {
		                    if (output != "" && output != "0")
		                    {	 
		                    	$('#popupDivs').append("<div id='rept_popup' class='x-hidden'></div>");
		                        $('#rept_popup').html(output);
		                    }else{
		                    	$('#popupDivs').append("<div id='rept_popup' class='x-hidden'></div>");
		                        $('#rept_popup').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound" javaScriptEscape="true" /></p>');
		                    }
		                }

		            });
		             winPrompt = new Ext.Window({
		            	constrain:true,
		                closeAction: 'hide',
		                title: data.node.title,
		                contentEl: "rept_popup",
		                resizable: false,
		                cls :'promptPopupWindow',
		                bodyStyle:'padding:10px;',
		                height:675,
		                layout: 'fit',
		                plain: true,
		                modal: true,
		                hideMode:"offsets",
		                listeners:{
			            	hide:function(){ // Prompt Close event
				            	winPrompt.destroy();
				            	document.getElementById('hidtxtReporttypeXBRL').value ="";
				            	}
						}
		            });

// 		            scaling factor show/hide
		            /* if (data.node.data.reporttype == 'L'){
		                $("#scalingFactorTable").css('display', 'none');
		            }else{		           		
		                $("#scalingFactorTable").css('display', 'block'); 
		            } */
		            //show popup
		            winPrompt.show(this);
		            $('#cancel').on('click', function (){
		            	winPrompt.hide(this);
		            	winPrompt.destroy(); 
		            	document.getElementById('hidtxtReporttypeXBRL').value ="";
		            });
		               var REPPROMCONID=$('#rept_popup').parent().attr('id');
			     	   $('#'+REPPROMCONID+'').css('background-color','red');
			     	   $('.promptPopupWindow').css('position','absolute');
			           $('.promptPopupWindow').css('z-index','9993');
			           $('.promptPopupWindow').css('text-align','center');
			           $('.promptPopupWindow').css('top','17%');
			           if($('#rept_popup > #promptForm > #rept_bottom > #rept_bottom_right').length > 0 
  						        && $('#rept_popup > #promptForm > #rept_bottom > #rept_bottom_left').length > 0 
  						        && document.getElementById('rept_bottom_left').style.display != 'none'
  						        && document.getElementById('rept_bottom_right').style.display != 'none'
  					            )
  			           {
  				           $('.promptPopupWindow').css('left','9%');
  				           $('.promptPopupWindow').css('min-width','50%');
  				       }else if(($('#rept_popup > #promptForm > #rept_bottom > #rept_bottom_right').length > 0 
  						        && $('#rept_popup > #promptForm > #rept_bottom > #rept_bottom_left').length > 0) 
  						        && (document.getElementById('rept_bottom_left').style.display == 'none'
  						        || document.getElementById('rept_bottom_right').style.display == 'none')
  					            )
  			           {
  				    	   $(".promptPopupWindow").addClass("width50Percnt");
  				    	   $('#rept_bottom_left').addClass("width100Percnt");
  				    	   $('#rept_bottom_right').addClass("width100Percnt");
  				    	   $(".promptPopupWindow").addClass("left25Percnt");
  				       }else if(($('#rept_popup > #promptForm > #rept_bottom > #rept_bottom_right').length > 0 
  						        && $('#rept_popup > #promptForm > #rept_bottom > #rept_bottom_left').length > 0) 
  						        && (document.getElementById('rept_bottom_left').style.display != 'none'
  						        || document.getElementById('rept_bottom_right').style.display == 'none')
  					            )
  			           {
  				    	   $(".promptPopupWindow").addClass("width50Percnt");
  				    	   $('#rept_bottom_left').addClass("width100Percnt");
  				    	   $(".promptPopupWindow").addClass("left25Percnt");
  				       }else if(($('#rept_popup > #promptForm > #rept_bottom > #rept_bottom_right').length > 0 
  						        && $('#rept_popup > #promptForm > #rept_bottom > #rept_bottom_left').length > 0) 
  						        && (document.getElementById('rept_bottom_left').style.display == 'none'
  						        || document.getElementById('rept_bottom_right').style.display != 'none')
  					            )
  			           {
				    	   $(".promptPopupWindow").addClass("width50Percnt");
				    	   $('#rept_bottom_right').addClass("width100Percnt");
				    	   $(".promptPopupWindow").addClass("left25Percnt");
  			           }else if($('#rept_popup > #promptForm > #rept_bottom > #rept_bottom_right').length > 0){
  					       $(".promptPopupWindow").addClass("width50Percnt");
  				    	   $('#rept_bottom_right').addClass("width100Percnt");
  				    	   $(".promptPopupWindow").addClass("left25Percnt");
  				       }else if($('#rept_popup > #promptForm > #rept_bottom > #rept_bottom_left').length > 0){
  				    	   $(".promptPopupWindow").addClass("width50Percnt");
  				    	   $('#rept_bottom_left').addClass("width100Percnt");
  				    	   $(".promptPopupWindow").addClass("left25Percnt");
  					   }else{
  						   $(".promptPopupWindow").addClass("width50Percnt");
  				    	   $(".promptPopupWindow").addClass("left25Percnt");
  						   }
  			           if ($(window).height() < 960){
  	                		 $('.promptPopupWindow').css('top','20%');
  		                	 }
			     	   $('#'+REPPROMCONID+'').css('height','auto');

			     	  setTimeout(function(){
		           			if($('div.msgBox').length > 0){
		           			 	 document.getElementById('dialog_overlay').style.display = 'block';
						    	 $('.promptPopupWindow').css('z-index','100');
						    	 $('input.msgButton').on('click',function(){
						    		 document.getElementById('dialog').style.display = 'none';
									 document.getElementById('dialog_overlay').style.display = 'none';
						    		 $('.promptPopupWindow').css('z-index','9993');
						    	 });
						    }
		            },100);
		        }else{
		            handleDataChange('REPORTVIEW', data);
		        }
		    }
		 }
		isNoOpsProfile = true;
		function handleDataChange(eventType, data){
			if(document.getElementById('hiddtxtSfactor').value ==""){
				document.getElementById('hiddtxtSfactor').value ="1";
			}
			debugger;
			var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
			if(eventType == "REPORTVIEW" ){
				ajaxData={};
				reportData={};
				ajaxData['reportType']=data.node.data.reporttype;
				reportData['reportId']=data.node.data.reportid;
				reportData['drillDownId'] = data.node.data.ddid;
				reportData['drillDownId2'] = data.node.data.ddid2;
				reportData['drillDownId3'] = data.node.data.ddid3;
				reportData['drillDownId4'] = data.node.data.ddid4;
				reportData['scalingFactor']=document.getElementById('hiddtxtSfactor').value;
				reportData['procedure1']=data.node.data.procedure1;
				reportData['reportTitle']=data.node.data.reporttitle;
				reportData['labelRowCount']=data.node.data.labelrowcount;
				reportData['labelColCount']=data.node.data.labelcolcount;
				reportData['templateName']=data.node.data.templatename;
				reportData['csrfPreventionSalt']=saltToken;
				ajaxData['reportData']=reportData;

			}else if (eventType == "PROMPTDATA"){
				ajaxData=data;
				node=$('#tree').fancytree('getActiveNode');
				ajaxData['reportType']=node.data.reporttype;
				ajaxData.reportData['reportId']=node.data.reportid.trim();
				ajaxData.reportData['drillDownId'] = node.data.ddid;
				ajaxData.reportData['drillDownId2'] = node.data.ddid2;
				ajaxData.reportData['drillDownId3'] = node.data.ddid3;
				ajaxData.reportData['drillDownId4'] = node.data.ddid4;
				ajaxData.reportData['reportType']=node.data.reporttype;
				ajaxData.reportData['procedure1']=node.data.procedure1;
				ajaxData.reportData['reportTitle']=node.data.reporttitle;
				ajaxData.reportData['orientation']=node.data.orientation;
				ajaxData.reportData['labelRowCount']=node.data.labelrowcount;
				ajaxData.reportData['labelColCount']=node.data.labelcolcount;
				ajaxData.reportData['templateName']=node.data.templatename;
				ajaxData.reportData['scalingFactor']=document.getElementById('hiddtxtSfactor').value;
				ajaxData.reportData['csrfPreventionSalt']=saltToken;
			} 
			if(ajaxData.reportType == 'L'){
				ajaxData['reportUrl']="ListReport.html";	
			}else if (ajaxData.reportType == 'R'){
				ajaxData['reportUrl']="ReportsDisplay.html";
			}else if (ajaxData.reportType == 'D' || ajaxData.reportType == 'T'){
				ajaxData['reportUrl']="Dashboard.html";	
			}else if(ajaxData.reportType == 'C'){
						var repData=ajaxData.reportData;
						 if(ajx_req1){
							  	ajx_req1.abort();
						   	}
						    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1=$.ajax({
					    url: "CreateCBKReport.html",
					    type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
					    cache: false,
					    beforeSend: function() {
					        showProgressBar();
					    },
					    complete: function (){
					     hideProgressBar();
					    },
					    data:ajaxData.reportData,
						success: function (data, textStatus,XMLHttpRequest ){
					        	var msg = data;
							var fileName = "";
							if(stringHasValue(msg) && msg.indexOf('#') == '-1'){
								fileName = data+".zip";
								var myWindow =window.open("ExportXlsServlet?fileType=.zip&fileName="+fileName+"&makerId="+currentMaker+"","_blank","height=200,location=no,menubar=no,resizable=no,scrollbars=no,status=no,titlebar=no"); 
							}else{
								fileName = msg.replace('#','');
								var myWindow =window.open("ExportXlsServlet?fileType=.xlsx&fileName="+fileName+"&makerId="+currentMaker+"","_blank","height=200,location=no,menubar=no,resizable=no,scrollbars=no,status=no,titlebar=no");
							}
						},error: function (XMLHttpRequest, textStatus, errorThrown) {
						    //var errStatus = XMLHttpRequest.status;
						    var strResult = "";
						  	strResult = XMLHttpRequest.responseText;
							strResult = strResult.replace("'", "");
							strResult = strResult.replace('"', ' ');
							strResult = strResult.replace("<", "");
							strResult = strResult.replace(">", "");
					        if(!stringHasValue(strResult)){
					        	strResult="Error on Template : Please contact the Vision Administrator/Sorry No Records Found!!";
					        }
						        $.msgBox({
									title:"<message:message code='error' javaScriptEscape='true' />",
								    content:strResult,
								    type:"error"
								});
						     if($('div.msgBox').length > 0){
						    	 document.getElementById('dialog_overlay').style.display = 'block';
						    	 $('.promptPopupWindow').css('z-index','100');
						    	 $('input.msgButton').on('click',function(){
						    		 $('.promptPopupWindow').css('z-index','9993');
						    		 document.getElementById('dialog').style.display = 'none';
									 document.getElementById('dialog_overlay').style.display = 'none';
						    	 });
						    }
					    } 
						});  
				return;
			}else if(ajaxData.reportType == 'X'){ 
						var ReportFormatType = document.getElementById('hidtxtFormatTypeXBRL').value;
						var repData=ajaxData.reportData;
						
						if(ReportFormatType =="XBRL"){
							var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
							var queryString="";
							queryString=queryString+'&csrfPreventionSalt='+saltToken;
							 if(ajx_req1){
								  	ajx_req1.abort();
							   	}
							    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1=	$.ajax({
								    url: "CreateXBLRReport.html?"+queryString,
								    type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
								    cache: false,
								    beforeSend: function (){
								     showProgressBar();
								    },
								    complete: function (){
								     hideProgressBar();
								    },
								    data:ajaxData.reportData,
									success: function (XMLHttpRequest,data, textStatus){
								        var fileName = ajaxData.reportData.reportId;
								        var myWindow =window.open("ExportXlsServlet?fileType=.zip&fileName="+fileName+"_BBON_"+XMLHttpRequest+".zip&makerId="+currentMaker+"","_blank","height=200,location=no,menubar=no,resizable=no,scrollbars=no,status=no,titlebar=no");
								    },error: function (XMLHttpRequest, textStatus, errorThrown) {
									    //var errStatus = XMLHttpRequest.status;
									    var strResult = "";
									  	strResult = XMLHttpRequest.responseText;
										strResult = strResult.replace("'", "");
										strResult = strResult.replace('"', ' ');
										strResult = strResult.replace("<", "");
										strResult = strResult.replace(">", "");
										if(!stringHasValue(strResult)){
											strResult="Error on Template : Please contact the Vision Administrator";
										}
									    $.msgBox({
											 title:"<message:message code='error' javaScriptEscape='true' />",
											 content:strResult,
											 type:"error"
										});
									    if($('div.msgBox').length > 0){
									    	 document.getElementById('dialog_overlay').style.display = 'block';
									    	 $('.promptPopupWindow').css('z-index','100');
									    	 $('input.msgButton').on('click',function(){
									    		 $('.promptPopupWindow').css('z-index','9993');
									    		 document.getElementById('dialog').style.display = 'none';
												 document.getElementById('dialog_overlay').style.display = 'none';
									    	 });
									    }
								    } 
									});
								return; 
						}else{ // if EXCEL
							var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
							var queryString="";
							queryString=queryString+'&csrfPreventionSalt='+saltToken;
							 if(ajx_req1){
								  	ajx_req1.abort();
							   	}
							    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1=$.ajax({
								    url: "CreateCBKReport.html?"+queryString,
								    type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
								    cache: false,
								    beforeSend: function() {
								        showProgressBar();
								    },
								    complete: function (){
								     hideProgressBar();
								    },
								    data:ajaxData.reportData,
									success: function (data, textStatus,XMLHttpRequest ){
								        var fileName = ajaxData.reportData.templateName;
								        var myWindow =window.open("ExportXlsServlet?fileType=.xlsx&fileName="+fileName+"&makerId="+currentMaker+"","_blank","height=200,location=no,menubar=no,resizable=no,scrollbars=no,status=no,titlebar=no");
								    },error: function (XMLHttpRequest, textStatus, errorThrown) {
									    var strResult = "";
									  	strResult = XMLHttpRequest.responseText;
										strResult = strResult.replace("'", "");
										strResult = strResult.replace('"', ' ');
										strResult = strResult.replace("<", "");
										strResult = strResult.replace(">", "");
								        if(!stringHasValue(strResult)){
								        	strResult="Error on Template : Please contact the Vision Administrator";
								        }
									    $.msgBox({
											 title:"<message:message code='error' javaScriptEscape='true' />",
											 content:strResult,
											 type:"error"
										});
									    if($('div.msgBox').length > 0){
									    	 document.getElementById('dialog_overlay').style.display = 'block';
									    	 $('.promptPopupWindow').css('z-index','100');
									    	 $('input.msgButton').on('click',function(){
									    		 $('.promptPopupWindow').css('z-index','9993');
									    		 document.getElementById('dialog').style.display = 'none';
												 document.getElementById('dialog_overlay').style.display = 'none';
									    });
									   }
								    } 
							 	}); 
							return;
						} // End if else
				} // End Report Type = X
			loadReport(ajaxData);
		}

		function loadReport(ajaxData1){
			//document.getElementById('hiddtxtErrorCodeR').value = '';
			var reptTableVar;
			var promptsReportPageLoadValues = "";
			window['data'+ajaxData1.reportData.reportId] = $.extend( true, {}, ajaxData1 );
			 if(ajx_req1){
				  	ajx_req1.abort();
			   	}
			    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({
		            url: ajaxData1.reportUrl,
		            type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		            //async: false,
		            cache: false,
		            beforeSend: function (){
		            	showProgressBar(); 
		            },
		            complete: function (output){
	            	     if (output != "" && output != "0"){
		                	 var el = document.createElement( 'div' );
				             el.innerHTML = output;
					         if($(el).find('#promptsReportPageLoadValues').length>0){
					         	 promptsReportPageLoadValues = $(el).find('#promptsReportPageLoadValues').val();
					         }
	            	     }
			     	  if(stringHasValue(promptsReportPageLoadValues)){
				     		loadReport(ajaxData);
		              }else{
			           	 if ($('.dPanelRight').length > 0)
			           	  {	
			           		setTimeout(function(){
				           		$('.dPanelRight').css('height', 'auto');
				           		}, 1000);
			           	  }		            	
			           	 if ($('.dPanelLeft').length > 0)
			           	  {	
			           		setTimeout(function(){
				           		$('.dPanelLeft').css('height', 'auto');
				           		}, 1000);
			           	  }

		            		reptWin.show(this);
					        var myHeight=window.innerHeight;
			      			var minusHeight=myHeight-60;
			      			var minusHeight1=myHeight-100;
			    	     	var REPID=$('.reptsd').attr('id');
				     	    var REPHT=minusHeight+"px";
				     	    $('#'+REPID+'').removeAttr('style');
				            $('.reptsd').css('left','0px');
				            $('.reptsd').css('top','20px');
				            $('.reptsd').css('position','absolute');
				            $('.reptsd').css('z-index','9993');
				            $('.reptsd').css('width','96%');
				            $('.reptsd').css('margin','0 2%');
				            $('.reptsd').css('text-align','center');
				            $('.reptsd').css('height',REPHT);
				        	var minusHeight1=myHeight-100;
			 	     	    var REPCONHT=minusHeight1+"px";
				  		    var REPCONID=$('.reptChildPopup').parent().attr('id')
				          				 $('#'+REPCONID+'').css('height',REPCONHT);
				  			// For Header Heading Alignments
				  			if($('#reptTableHeader').length > 0){
				  				 var headingCount = 0;
				  				 var headerId = $('#'+ajaxData1.reportData.reportId+' > div.viewRept_top > div > table > tbody > tr > td > div > table#reptTableHeader');
						  		     headingCount = $('#'+ajaxData1.reportData.reportId+' > div.viewRept_top > div > table > tbody > tr > td > div > table#reptTableHeader tr > td > div').length;
						  		 if(headingCount == 3){
						  			$('#'+ajaxData1.reportData.reportId+' > div.viewRept_top > div > table > tbody > tr > td > div > table#reptTableHeader').find("div").eq(0).css({"clear":"left","float":"left"});
						  			$('#'+ajaxData1.reportData.reportId+' > div.viewRept_top > div > table > tbody > tr > td > div > table#reptTableHeader').find("div").eq(1).css({"float":"right","padding-right":"0px"});
						  			$('#'+ajaxData1.reportData.reportId+' > div.viewRept_top > div > table > tbody > tr > td > div > table#reptTableHeader').find("div").eq(2).css({"width":"100%","clear":"left","text-align":"center"});
							  	 }else if(headingCount == 4){
							  		$('#'+ajaxData1.reportData.reportId+' > div.viewRept_top > div > table > tbody > tr > td > div > table#reptTableHeader').find("div").eq(1).css({"clear":"right","float":"right","padding-right":"0px"});
							  		$('#'+ajaxData1.reportData.reportId+' > div.viewRept_top > div > table > tbody > tr > td > div > table#reptTableHeader').find("div").eq(2).css({"clear":"left","float":"left"}); 
							  		$('#'+ajaxData1.reportData.reportId+' > div.viewRept_top > div > table > tbody > tr > td > div > table#reptTableHeader').find("div").eq(3).css({"float":"right","float":"right","padding-right":"0px"});
							  	 }else if(headingCount == 5){
							  		$('#'+ajaxData1.reportData.reportId+' > div.viewRept_top > div > table > tbody > tr > td > div > table#reptTableHeader').find("div").eq(1).css({"clear":"right","float":"right","padding-right":"0px"});
							  		$('#'+ajaxData1.reportData.reportId+' > div.viewRept_top > div > table > tbody > tr > td > div > table#reptTableHeader').find("div").eq(2).css({"clear":"left","float":"left"}); 
							  		$('#'+ajaxData1.reportData.reportId+' > div.viewRept_top > div > table > tbody > tr > td > div > table#reptTableHeader').find("div").eq(3).css({"float":"right","clear":"right","padding-right":"0px"});
							  		$('#'+ajaxData1.reportData.reportId+' > div.viewRept_top > div > table > tbody > tr > td > div > table#reptTableHeader').find("div").eq(4).css({"width":"100%","clear":"left","text-align":"center"});
							  	 }
						  		 headingCount = 0;
				  			}
		          				 
					  		 var layerWidth=$('.viewRept_bottom').width();
					  		 var layerHeight=$('.viewRept_bottom').height();
				  		 if(ajaxData1.reportType == 'D' || ajaxData1.reportType == 'T' ){
					  	    if($("#reptPanelDashboard table").length == 1 )
							 {
								 var tblHeight = $('#reptTableDashboardID').height();
					  		 	 if(tblHeight > 450){
								  		reptTableVar = $('#reptTableDashboardID').dataTable({
								  			"scrollX": "99.5%",
						           			"scrollY":"450px",
							                "scrollCollapse": true,
							                "paging": false,
							                "searching": false,
							                "destroy": true,
							        		"info": false,
							        		"ordering": false
						           		});
						  			  	reptTableVar.fnAdjustColumnSizing(false);
					  				    var tblWidthBigg  = ""; 
					  					var tblHeightBigg  = ""; 
						  				setTimeout(function () {
									  		var layerWidth= $('#reptTableDashboardID_wrapper').parent().parent().width();
									  		var layerHeight=$('#reptTableDashboardID_wrapper').parent().parent().height();
									  		var iColumnsL = reptTableVar.fnSettings().aoColumns.length; 
										 	if(iColumnsL >0){
										 		var TotalTblWidth=0;
										 		for(var k=1;k<=iColumnsL;k++){
													 var MaxTdTextVal = 0;
													 $('#reptTableDashboardID tr > :nth-child('+k+')').each(function(){
														 var thisText =  $(this).text();
														 var thisFsize = $(this).css('font-size');
														 var thisFfamily = $(this).css('font-family');
														 var tdTextVal =  $.fn.textWidth(thisText, ""+thisFsize+" "+thisFfamily+"");
														 if (tdTextVal > MaxTdTextVal){
															 MaxTdTextVal = tdTextVal;
															 } 
													 });
													 TotalTblWidth = TotalTblWidth + MaxTdTextVal + 4; // For Extra space td content
												 }
											}
										 	layerWidth = layerWidth-16; // padding top,bottom 16px reduced
										 	if(TotalTblWidth < layerWidth){
											   	   $('#reptTableDashboardID_wrapper').css('width',TotalTblWidth+ "px");
												   $('#reptTableDashboardID_wrapper > .dataTables_scroll').css('width',$('#reptTableDashboardID_wrapper').width()+2+ "px");
												   $('#reptTableDashboardID_wrapper > .dataTables_scroll > .dataTables_scrollBody > table').css('width',TotalTblWidth + "px");
												   $('#reptTableDashboardID_wrapper > .dataTables_scroll > .dataTables_scrollBody > table').css('float','left');
												   $('#reptTableDashboardID_wrapper > .dataTables_scroll > .dataTables_scrollHead').css('width',TotalTblWidth + "px");
												   $('#reptTableDashboardID_wrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner').css('width',TotalTblWidth + "px");
												   $('#reptTableDashboardID_wrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner > table').css('width',TotalTblWidth + "px");
												   $('#reptTableDashboardID_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('width',$('#reptTableDashboardID_wrapper').width() + "px");
												   $('#reptTableDashboardID_wrapper').parent().css('width',$('#reptTableDashboardID_wrapper > .dataTables_scroll').width()+ "px");
											 }else{
												 tblWidthBigg ="Y";
											 }
											 var tblBodyContentHeight = $('#reptTableDashboardID_wrapper > .dataTables_scroll > .dataTables_scrollBody > table').height();
											 var tblHeaderContentHeight = $('#reptTableDashboardID_wrapper > .dataTables_scroll > .dataTables_scrollHead').height();
											 var tblTitleHeight = $('#reptTableDashboardID_wrapper').parent().prev().height();
											 var ContainerTopBottomPadding = 16;
											 var curTblBodyHeight = layerHeight - (ContainerTopBottomPadding + tblTitleHeight + tblHeaderContentHeight);
											 if(curTblBodyHeight < tblBodyContentHeight){
												   tblHeightBigg = "Y";
											 }
						  				},200); 
						  				
							  			setTimeout(function () { 
								  			reptTableVar.fnAdjustColumnSizing();
							  			},300);
							  			setTimeout(function (){
									  		   if(tblHeightBigg == "Y" && tblWidthBigg != "Y"){
										  			var FinalWidthSet = $('#reptTableDashboardID_wrapper > .dataTables_scroll > .dataTables_scrollBody > table').width();
									  				FinalWidthSet = FinalWidthSet+18;
									  				$('#reptTableDashboardID_wrapper').css('width',FinalWidthSet + "px");
													$('#reptTableDashboardID_wrapper > .dataTables_scroll').css('width',$('#reptTableDashboardID_wrapper').width()+2+ "px");
													$('#reptTableDashboardID_wrapper').parent().css('width',$('#reptTableDashboardID_wrapper > .dataTables_scroll').width() + "px");
										  		}else{
										  			$('#reptTableDashboardID_wrapper').parent().css('width',$('#reptTableDashboardID_wrapper > .dataTables_scroll > .dataTables_scrollBody > table').width()+ "px !important");
											  		}
								  		 	    reptTableVar.fnAdjustColumnSizing(); 
							  			},500);
		    				  			 
								        $('.dashboardTable').css('width','auto');
								        $('.dashboardTable').css('overflow','visible');

 										setTimeout(function(){
										  var scrollYHeight=$('#reptTableDashboardID_wrapper > .dataTables_scroll > .dataTables_scrollBody').height();
										  document.getElementById('hiddtxtTblHeight').value = scrollYHeight;
								        }, 1000); 
						  		 	 } // if tblHeight > 450
					  		 	   
								} 
					  		 	  
				  		 }else if(ajaxData1.reportType == 'L'){
				  			    reptTableVar = $('#reptTable'+ajaxData1.reportData.reportId+'').dataTable({
				           		    "scrollX": "100%",
				           		 	"scrollY":""+$("div#"+ajaxData1.reportData.reportId+">div.viewRept_bottom").height()-22+"px",
					                "scrollCollapse": true,
					                "paging": false,
					                "searching": false,
					                "destroy": true,
					        		"info": false,
					        		"ordering": false
				           		});
				  			  listReportPromptAlignment(ajaxData1.reportData.reportId);
				  			  	reptTableVar.fnAdjustColumnSizing(false);
			  					var tblWidthBigg  = ""; 
			  					var tblHeightBigg  = ""; 
			  					setTimeout(function () {
				  					 	var TableOuterDivWidth = $('#reptTableOuter').width();
							  		var layerWidth=$('.viewRept_bottom').width();
							  		var layerHeight=$('.viewRept_bottom').height();
							  		var iColumnsL = reptTableVar.fnSettings().aoColumns.length; 
								 	if(iColumnsL >0){
								 		var TotalTblWidth=0;
								 		for(var k=1;k<=iColumnsL;k++){
											 var MaxTdTextVal = 0;
											 $('#reptTable'+ajaxData1.reportData.reportId+' tr > :nth-child(1)').each(function(){
												 var thisText =  $(this).text();
												 var thisFsize = $(this).css('font-size');
												 var thisFfamily = $(this).css('font-family');
												 var tdTextVal =  $.fn.textWidth(thisText, ""+thisFsize+" "+thisFfamily+"");
												 //console.log("tdTextVal : "+tdTextVal+" MaxTdTextVal : "+MaxTdTextVal);
												 if (tdTextVal > MaxTdTextVal){
													 MaxTdTextVal = tdTextVal;
												 }
											 });
											 TotalTblWidth = TotalTblWidth + MaxTdTextVal + 20; // For Extra space td content
										 }
									}
								 	layerWidth = layerWidth-20; // padding top,bottom 20px reduced
								 	if(TotalTblWidth < layerWidth){
									   	   $('#reptTable'+ajaxData1.reportData.reportId+'_wrapper').css('width',TotalTblWidth+ "px");
										   $('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll').css('width',$('#reptTable'+ajaxData1.reportData.reportId+'_wrapper').width()+2+ "px");
										   $('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollBody > table').css('width',TotalTblWidth + "px");
										   $('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollBody > table').css('float','left');
										   $('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollHead').css('width',TotalTblWidth + "px");
										   $('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner').css('width',TotalTblWidth + "px");
										   $('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner > table').css('width',TotalTblWidth + "px");
										   $('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('width',$('#reptTable'+ajaxData1.reportData.reportId+'_wrapper').width() + "px");
										   $('#reptTable'+ajaxData1.reportData.reportId+'_wrapper').parent().css('width',$('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll').width()+ "px");
									 }else{
										 tblWidthBigg ="Y";
									 }
									 var tblBodyContentHeight = $('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollBody > table').height();
									 var tblHeaderContentHeight = $('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollHead').height();
									 var curTblBodyHeight = (layerHeight - 22) - tblHeaderContentHeight;
									 if(curTblBodyHeight < tblBodyContentHeight){
										   tblHeightBigg = "Y";
									 }
				  				},200);
					  			setTimeout(function () { 
						  			reptTableVar.fnAdjustColumnSizing();
					  			},300);
					  			setTimeout(function (){
							  		   if(tblHeightBigg == "Y" && tblWidthBigg != "Y"){
								  			var FinalWidthSet = $('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollBody > table').width();
							  				FinalWidthSet = FinalWidthSet+18;
							  				$('#reptTable'+ajaxData1.reportData.reportId+'_wrapper').css('width',FinalWidthSet + "px");
											$('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll').css('width',$('#reptTable'+ajaxData1.reportData.reportId+'_wrapper').width()+2+ "px");
											$('#reptTable'+ajaxData1.reportData.reportId+'_wrapper').parent().css('width',$('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll').width() + "px");
								  		}else{
								  			$('#reptTable'+ajaxData1.reportData.reportId+'_wrapper').parent().css('width',$('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollBody > table').width()+ "px !important");
									  		}
						  		 reptTableVar.fnAdjustColumnSizing(); 
					  			},500);
    				  			setTimeout(function (){ 
        				  			reptTableVar.fnAdjustColumnSizing(false);
    					  			if(tblWidthBigg != "Y"){
    						  			if($('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollBody > table').width()+2 > $('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll').width()){
    	    				  				   $('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollBody > table').css('width','auto');
    									   	   $('#reptTable'+ajaxData1.reportData.reportId+'_wrapper').css('width','auto');
    										   $('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollBody > table').css('width','auto');
    										   $('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollBody > table').css('width','auto');
    										   $('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollHead').css('width','auto');
    										   $('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner').css('width','auto');
    										   $('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner > table').css('width','auto');
    										   $('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('width','auto');
    								  	 }
    							  	   }

    					  			    if(tblHeightBigg != "Y"){
	    					  				$('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('height','auto');
									  	}

										if(tblHeightBigg == "Y"){
									  	  if($("div#Above1000rows").length>0 && tblWidthBigg != "Y"){
									  			$('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('height',$('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollBody').height()-25+"px");
									  			$('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollBody > table').css('width','auto');
									  			$('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner').css('width','auto');
									  			$('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner table').css('width','auto');
									       }else if($("div#Above1000rows").length>0 && tblWidthBigg == "Y"){
									  			setTimeout(function(){
									  				$('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('height',$('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll').height()-25+"px");
										  		},500);
									       }
									       
										   if($('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollHead').height() > 22){
									  		    $('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('height',$('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollBody').height()-55+"px");
										   }
										   var tblHedrHeight = $('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollHead').height();
											var MaindivHeight = $('#reptTable'+ajaxData1.reportData.reportId+'_wrapper').parent().parent().height();
											var FixedBodyHeight = MaindivHeight - tblHedrHeight -5;
										    $('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('height',FixedBodyHeight+"px");
								  	    }
										if(tblHeightBigg == "Y" && tblWidthBigg == "Y"){
											var tblHedrHeight = $('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollHead').height();
											var MaindivHeight = $('#reptTable'+ajaxData1.reportData.reportId+'_wrapper').parent().parent().height();
											var FixedBodyHeight = MaindivHeight - tblHedrHeight -40;
										    $('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('height',FixedBodyHeight+"px");
								  			//reptTableVar.fnAdjustColumnSizing(false);
										}/* else {
											reptTableVar.fnAdjustColumnSizing(false);
										} */

    				  			}, 800);
					  			
			  		  }else if(ajaxData1.reportType == 'R'){
				  		  var headCnt=$(".viewRept_bottom thead tr").length;

				  		    if(document.getElementById('hiddLabelRowCount')){
					  		    if(document.getElementById('hiddLabelRowCount').value == 2){
					  		    	reptTableVar = $('#reptTable'+ajaxData1.reportData.reportId+'').dataTable({
					           		    "scrollX": "100%",
					           			"scrollY":""+$("div#"+ajaxData1.reportData.reportId+">div.viewRept_bottom").height()-50+"px",
						                "scrollCollapse": true,
						                "paging": false,
						                "searching": false,
						                "destroy": true,
						        		"info": false,
						        		"ordering": false
					           		});
						  		 }else if(document.getElementById('hiddLabelRowCount').value >= 3){
						  			var spHeight=$("div#"+ajaxData1.reportData.reportId+">div.viewRept_bottom").height()-75;
									if(headCnt>4){
										spHeight=spHeight-40;
									}
						  			 reptTableVar = $('#reptTable'+ajaxData1.reportData.reportId+'').dataTable({
					           		    "scrollX": "100%",
					           			"scrollY":spHeight+"px",
						                "scrollCollapse": true,
						                "paging": false,
						                "searching": false,
						                "destroy": true,
						        		"info": false,
						        		"ordering": false
					           		});
							  	 }
					  		 }else{
					  			reptTableVar = $('#reptTable'+ajaxData1.reportData.reportId+'').dataTable({
				           		    "scrollX": "100%",
				           			"scrollY":""+$("div#"+ajaxData1.reportData.reportId+">div.viewRept_bottom").height()-22+"px",
					                "scrollCollapse": true,
					                "paging": false,
					                "searching": false,
					                "destroy": true,
					        		"info": false,
					        		"ordering": false
				           		});
						   }
				  		  regularReportPromptAlignment(ajaxData1.reportData.reportId);
			  			  	reptTableVar.fnAdjustColumnSizing(false);
		  					var tblWidthBigg  = ""; 
		  					var tblHeightBigg  = "";
		  					var tblHeightDefVar  = ""; 
			  				setTimeout(function () { 
				  			  	var TableOuterDivWidth = $('#reptTableOuter').width();
						  		var layerWidth=$('.viewRept_bottom').width();
						  		var layerHeight=$('.viewRept_bottom').height();
						  		var iColumnsL = reptTableVar.fnSettings().aoColumns.length;
							 	if(iColumnsL >0){
							 		var TotalTblWidth=0;
							 		for(var k=1;k<=iColumnsL;k++){
										 var MaxTdTextVal = 0;
										 $('#reptTable'+ajaxData1.reportData.reportId+' tr > :nth-child('+k+')').each(function(){
											 var thisText =  $(this).text();
											 var thisFsize = $(this).css('font-size');
											 var thisFfamily = $(this).css('font-family');
											 var tdTextVal =  $.fn.textWidth(thisText, ""+thisFsize+" "+thisFfamily+"");
											 if (tdTextVal > MaxTdTextVal){
												 MaxTdTextVal = tdTextVal;
												 } 
										 });
										TotalTblWidth = TotalTblWidth + MaxTdTextVal + 20; // For Extra space td content
									 }
								}
							 	layerWidth = layerWidth-20; // padding top,bottom 20px reduced
							 	if(TotalTblWidth < layerWidth){
							 		 //if(GetIEVersion() > 0){
							 		//	 TotalTblWidth=TotalTblWidth+18;
							 		//	 $('#reptTable'+ajaxData1.reportData.reportId+'_wrapper').css('width',TotalTblWidth+ "px");
									//	 $('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll').css('width',$('#reptTable'+ajaxData1.reportData.reportId+'_wrapper').width()+2+ "px");
							 		// }else{
							 			 $('#reptTable'+ajaxData1.reportData.reportId+'_wrapper').css('width',TotalTblWidth+ "px");
										 $('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll').css('width',$('#reptTable'+ajaxData1.reportData.reportId+'_wrapper').width()+2+ "px");
							 		// }
								   	   $('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollBody > table').css('width',TotalTblWidth + "px");
									   $('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollBody > table').css('float','left');
									   $('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollHead').css('width',TotalTblWidth + "px");
									   $('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner').css('width',TotalTblWidth + "px");
									   $('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner > table').css('width',TotalTblWidth + "px");
									   $('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('width',$('#reptTable'+ajaxData1.reportData.reportId+'_wrapper').width() + "px");
									   $('#reptTable'+ajaxData1.reportData.reportId+'_wrapper').parent().css('width',$('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll').width()+ "px");
								 }else{
									 tblWidthBigg ="Y";
								 }
								 var tblBodyContentHeight = $('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollBody').height();
								 var tblHeaderContentHeight = $('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollHead').height();
								 var curTblBodyHeight = (layerHeight - 20) - tblHeaderContentHeight;
								 if(curTblBodyHeight < tblBodyContentHeight){
									   tblHeightBigg = "Y";
									   var TblHeightDeff = tblBodyContentHeight - curTblBodyHeight;
									   if(TblHeightDeff <= 10){
										   tblHeightDefVar ="Deff";
										}
								 }
			  				},200);
 				  			setTimeout(function (){ 
					  			reptTableVar.fnAdjustColumnSizing(false);
				  			},400); 
				  			 setTimeout(function (){
				  				 if(tblHeightBigg == "Y" && tblWidthBigg != "Y"){
						  			var FinalWidthSet = $('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollBody > table').width();
					  				FinalWidthSet = FinalWidthSet+18;
					  				$('#reptTable'+ajaxData1.reportData.reportId+'_wrapper').css('width',FinalWidthSet + "px");
									$('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll').css('width',$('#reptTable'+ajaxData1.reportData.reportId+'_wrapper').width()+2+ "px");
									$('#reptTable'+ajaxData1.reportData.reportId+'_wrapper').parent().css('width',$('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll').width() + "px");
						  		}else{
						  			$('#reptTable'+ajaxData1.reportData.reportId+'_wrapper').parent().css('width',$('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollBody > table').width()+ "px !important");
							  		}
				  				reptTableVar.fnAdjustColumnSizing();
				  			},600); 
				  			setTimeout(function (){ 
					  			reptTableVar.fnAdjustColumnSizing(false);
						  			if(tblWidthBigg != "Y"){
							  			if($('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollBody > table').width()+2 > $('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll').width()){
		    				  				   $('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollBody > table').css('width','auto');
										   	   $('#reptTable'+ajaxData1.reportData.reportId+'_wrapper').css('width','auto');
											   $('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollBody > table').css('width','auto');
											   $('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollBody > table').css('width','auto');
											   $('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollHead').css('width','auto');
											   $('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner').css('width','auto');
											   $('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner > table').css('width','auto');
											   $('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('width','auto');
									  	 }
								  	 }
						  			if( tblHeightBigg != "Y"){
    					  			    $('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('height','auto'); 
								  	}

									if(tblHeightBigg == "Y" && tblWidthBigg != "Y"){
										var tblHedrHeight = $('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollHead').height();
										var MaindivHeight = $('#reptTable'+ajaxData1.reportData.reportId+'_wrapper').parent().parent().height();
										var FixedBodyHeight = MaindivHeight - tblHedrHeight -5;
									    $('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('height',FixedBodyHeight+"px");
									    if(tblHeightDefVar =="Deff"){
									    	 $('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollBody > table').css('height',$('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollBody').height()+"px");
										}
								  	}else if(tblHeightBigg == "Y" && tblWidthBigg == "Y"){
										var tblHedrHeight = $('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollHead').height();
										var MaindivHeight = $('#reptTable'+ajaxData1.reportData.reportId+'_wrapper').parent().parent().height();
										var FixedBodyHeight = MaindivHeight - tblHedrHeight -5;
									    $('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('height',FixedBodyHeight+"px");
								  	}
									if(tblWidthBigg == "Y"){
								  		 new $.fn.dataTable.FixedColumns( reptTableVar, {
								                leftColumns: ajaxData1.reportData.labelColCount
								            });
								  		$('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .DTFC_ScrollWrapper > .DTFC_LeftWrapper > .DTFC_LeftBodyWrapper').css('height',$('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .DTFC_ScrollWrapper > .DTFC_LeftWrapper > .DTFC_LeftBodyWrapper').height()-1+"px");
								  		$('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .DTFC_ScrollWrapper > .DTFC_LeftWrapper > .DTFC_LeftBodyWrapper > .DTFC_LeftBodyLiner').css('height',$('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .DTFC_ScrollWrapper > .DTFC_LeftWrapper > .DTFC_LeftBodyWrapper > .DTFC_LeftBodyLiner').height()-1+"px");
								  		
								  		if(headCnt>1){
											headCnt =headCnt-1;
											var paddingForheadCnt =headCnt*2+"px";
											$('.DTFC_LeftBodyLiner > .DTFC_Cloned').css('padding-top',paddingForheadCnt);
										}
							  		}
									            
				  			}, 700); 

				  			setTimeout(function (){ 
    				  			reptTableVar.fnAdjustColumnSizing(false);
					  			if(tblWidthBigg != "Y"){
						  			if($('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollBody > table').width()+2 > $('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll').width()){
	    				  				   $('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollBody > table').css('width','auto');
									   	   $('#reptTable'+ajaxData1.reportData.reportId+'_wrapper').css('width','auto');
										   $('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollBody > table').css('width','auto');
										   $('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollBody > table').css('width','auto');
										   $('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollHead').css('width','auto');
										   $('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner').css('width','auto');
										   $('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner > table').css('width','auto');
										   $('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('width','auto');
								  	 }
							  	   }
    					  			/* if(tblHeightBigg != "Y"){
    					  				console.log("333");
    					  				$('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('height','auto');
								  	} */
									if(tblHeightBigg == "Y"){
								  	  if($("div#Above1000rows").length>0 && tblWidthBigg != "Y"){
								  			$('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .DTFC_ScrollWrapper > .dataTables_scroll > .dataTables_scrollBody').css('height',$('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .DTFC_ScrollWrapper > .dataTables_scroll > .dataTables_scrollBody').height()-25+"px");
									  		$('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .DTFC_ScrollWrapper > .DTFC_LeftWrapper > .DTFC_LeftBodyWrapper > .DTFC_LeftBodyLiner').css('height',$('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .DTFC_ScrollWrapper > .DTFC_LeftWrapper > .DTFC_LeftBodyWrapper > .DTFC_LeftBodyLiner').height()-25+"px");
									  		$('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .DTFC_ScrollWrapper').css('height',$('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .DTFC_ScrollWrapper').height()-25+"px");     
								  			$('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollBody > table').css('width','auto');
								  			$('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner').css('width','auto');
								  			$('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner table').css('width','auto');
								       }else if($("div#Above1000rows").length>0 && tblWidthBigg == "Y"){
								  			$('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .DTFC_ScrollWrapper > .dataTables_scroll > .dataTables_scrollBody').css('height',$('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .DTFC_ScrollWrapper > .dataTables_scroll > .dataTables_scrollBody').height()-25+"px");
									  		$('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .DTFC_ScrollWrapper > .DTFC_LeftWrapper > .DTFC_LeftBodyWrapper > .DTFC_LeftBodyLiner').css('height',$('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .DTFC_ScrollWrapper > .DTFC_LeftWrapper > .DTFC_LeftBodyWrapper > .DTFC_LeftBodyLiner').height()-25+"px");
									  		$('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .DTFC_ScrollWrapper').css('height',$('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .DTFC_ScrollWrapper').height()-25+"px");     
								       }
							  	   }

									if(tblHeightBigg == "Y" && tblWidthBigg == "Y"){
							  			reptTableVar.fnAdjustColumnSizing(false);
									}else if(tblHeightBigg != "Y" && tblWidthBigg == "Y"){
							  			reptTableVar.fnAdjustColumnSizing(false);
									}else if(tblHeightBigg == "Y" && tblWidthBigg != "Y"){
										 reptTableVar.fnAdjustColumnSizing(false);
										 layerWidth = $('.viewRept_bottom').width();
	                                     var TotalTblWidthPer = (90/100)*layerWidth;
	                                     TotalTblWidth = $('#reptTable'+ajaxData1.reportData.reportId+'_wrapper').width();

	                                     if(GetIEVersion() > 0 && TotalTblWidth < TotalTblWidthPer && tblWidthBigg != "Y"){
	         					 			TotalTblWidth=TotalTblWidth+14;
	         					 			$('#reptTable'+ajaxData1.reportData.reportId+'_wrapper').css('width',TotalTblWidth+ "px");
											$('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll').css('width',$('#reptTable'+ajaxData1.reportData.reportId+'_wrapper').width()+"px");
											$('#reptTable'+ajaxData1.reportData.reportId+'_wrapper').parent().css('width',$('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll').width()+"px");
											$('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll  > .dataTables_scrollBody').css('width',$('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll').width()+ "px");
											$('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll  > .dataTables_scrollBody > table').css('width',$('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll').width()-18+ "px");
											$('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll  > .dataTables_scrollHead > .dataTables_scrollHeadInner').css('width',$('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll').width()-18+ "px");
											$('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll  > .dataTables_scrollHead > .dataTables_scrollHeadInner > table').css('width',$('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll').width()-18+ "px");
	         					 		} 
									}
				  			}, 800);

			  		  }// END R
		  		 			$(window).bind('resize', function(){
		            		    if(ajaxData1.reportType == 'R'){
			            	    	if(reptTableVar){
			        					if(reptTableVar.length>0){
			        						reptTableVar.fnAdjustColumnSizing(); 
			    				  			setTimeout(function () { reptTableVar.fnAdjustColumnSizing(false);
				    				  			if(tblHeightBigg == "Y"){
												    if($("div#Above1000rows").length>0){
											  			$('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .DTFC_ScrollWrapper > .dataTables_scroll > .dataTables_scrollBody').css('height',$('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .DTFC_ScrollWrapper > .dataTables_scroll > .dataTables_scrollBody').height()-25+"px");
												  		$('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .DTFC_ScrollWrapper > .DTFC_LeftWrapper > .DTFC_LeftBodyWrapper > .DTFC_LeftBodyLiner').css('height',$('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .DTFC_ScrollWrapper > .DTFC_LeftWrapper > .DTFC_LeftBodyWrapper > .DTFC_LeftBodyLiner').height()-25+"px");
												  		$('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .DTFC_ScrollWrapper').css('height',$('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .DTFC_ScrollWrapper').height()-25+"px");     
										  				$('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollBody > table').css('width','auto');
										  				$('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner').css('width','auto');
										  				$('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner table').css('width','auto');
										   			}
											   }
			    				  			}, 300);
			        					}
			            		    }
				            		    
				             }else if(ajaxData1.reportType == 'L'){
			            	    	if(reptTableVar){
			        					if(reptTableVar.length>0){
				        					reptTableVar.fnAdjustColumnSizing(); 
			    				  			setTimeout(function () { 
				    				  			reptTableVar.fnAdjustColumnSizing(false);
												if(tblHeightBigg == "Y"){
												    if($("div#Above1000rows").length>0){
												  				$('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('height',$('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollBody').height()-25+"px");
												  				$('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollBody > table').css('width','auto');
												  				$('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner').css('width','auto');
												  				$('#reptTable'+ajaxData1.reportData.reportId+'_wrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner table').css('width','auto');
												   }
											  }
			    				  			}, 300);
			        					}
			            		    }
				            }else if(ajaxData1.reportType == 'D'){
		            	    	if(reptTableVar){
		        					if(reptTableVar.length>0){
				        						var scrollYHeightUp = $('#reptTableDashboardID_wrapper > .dataTables_scroll > .dataTables_scrollBody').height();
				        							scrollYHeightUp = document.getElementById('hiddtxtTblHeight').value
				        							$('#reptTableDashboardID_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('height',scrollYHeightUp + "px");
		        					}
		            		    }
			            	  }  
				  		  }); // if Window.resize
					  		
					        $('#promptPopupWindow').css('height');
				            var REPPROMCONID=$('#rept_popup').parent().attr('id');
				     	    $('#'+REPPROMCONID+'').css('height','auto');
				     	    $('#'+REPPROMCONID+'').css('background-color','red'); 

				     		setTimeout(function(){
				     			 if($('div.msgBox').length > 0){
				     				$('.reptsd').css('z-index','200');
				     				$('.promptPopupWindow').css('z-index','100');
				     				$('input.msgButton').on('click',function(){
					     				if(document.getElementById('dialog').length > 0){
					     					document.getElementById('dialog').style.display = 'none';
											document.getElementById('dialog_overlay').style.display = 'none';
						     			 }
				     					$('.reptsd').css('z-index','9993');
				     					$('.promptPopupWindow').css('z-index','9993');
				     				 });
				     			   } 
				     	   		}, 500);

				     		setTimeout(function(){hideProgressBar();},500);
		            	}
		            },
		            data:ajaxData1.reportData,
		            success: function (output){
		                if (output != "" && output != "0"){
		                	 var el = document.createElement( 'div' );
				             el.innerHTML = output;
					         if($(el).find('#promptsReportPageLoadValues').length>0){
					         	 promptsReportPageLoadValues = $(el).find('#promptsReportPageLoadValues').val();
					         }
				    		if(stringHasValue(promptsReportPageLoadValues) && promptsReportPageLoadValues == "Error"){
					    	}else{
		                    	$('#popupDivs').append("<div id='"+ajaxData1.reportData.reportId+"' class='reptChildPopup x-hidden'></div>");
	                       		$("#"+ajaxData1.reportData.reportId).html(output);
					    	}
		                }
		                else
		                {
		                	$('#popupDivs').append("<div id='"+ajaxData1.reportData.reportId+"' class='reptChildPopup x-hidden'></div>");
		                	$("#"+ajaxData1.reportData.reportId).html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound" javaScriptEscape="true" /></p>');
		                }
		                
		            }
			               
		        });
		         if( (screen.availHeight || screen.height-30) <= window.innerHeight) {
		    		// browser is fullscreen
		 				var myHeight=screen.availHeight-100;
					}else{
						 var myHeight=screen.availHeight-200;
					}
 			var headerHeight=$('#adminheader').height();
 			var minusHeight=myHeight-headerHeight;
	      	 reptWin = new Ext.Window({
	      			constrain:true,
		            closeAction: 'hide',
		            title: ajaxData1.reportData.reportTitle,
		            contentEl: ajaxData1.reportData.reportId,
		            resizable: false,
		            cls :'reptsd',
		            height:minusHeight+"px",
		            bodyStyle:'padding:10px;',
		            layout: 'fit',
		            plain: true,
		            modal: true,
		            hideMode:"offsets",
		            listeners:{
		            	beforeshow : function(){
		            		var myHeightPOP=window.innerHeight;
		          			var minusHeightPOP1=myHeightPOP-100;
		          			var viewRept_topPOP1=$("div#"+ajaxData1.reportData.reportId+">div.viewRept_top").height();
		          			var exportButtonsHboxPOP1=$("div#"+ajaxData1.reportData.reportId+">div.exportButtonsHbox").height();
							var viewRept_bottomPOP1=minusHeightPOP1-viewRept_topPOP1-exportButtonsHboxPOP1-50+"px";
		          			$("div#"+ajaxData1.reportData.reportId+">div.viewRept_bottom").height(viewRept_bottomPOP1);
		          			 if(ajaxData1.reportType == 'R'){
			            	if ($('#reptTable'+ajaxData1.reportData.reportId+'').length > 0){

			            	}}else if(ajaxData1.reportType == 'D'){
				            		 if ($(".dashboardTable").length > 0){
										var heightA = $('#panel11').height();
										var heightB = $('#panel12').height();
										var heightC = $('#panel21').height();
										var heightD = $('#panel22').height();
										if(heightA>heightB){
													$("#panel11,#panel12").height(heightA);
												}else if(heightB>heightA){
													$("#panel11,#panel12").height(heightB);
												}
										if(heightC > heightD){
													$("#panel21,#panel22").height(heightC);
												}else if(heightD > heightC){
													$("#panel21,#panel22").height(heightD);
												}	
									} 
								}
							},
		            		hide:function(){ // Report Screen close btn
			            		if(document.getElementById('hiddtxtDDExport').value=='1'){
			            			if(document.getElementById('hiddtxtErrorCodeR').value != '1'){
			            			    document.getElementById('hiddtxtErrorCodeR').value ='1';
				            			if($('img#btnPdf').length > 0){
				            				$('img#btnPdf').removeAttr('disabled');
				            				$('img#btnPdf').css('cursor','pointer');
				            				$("img#btnPdf").css("opacity", "1.0");
				            				$('img#btnPdf').addClass("PdfClass");
					            		 }
				            			$('img#btnExl').removeAttr('disabled');	
				            			$('img#btnCsv').removeAttr('disabled');
				            			$('img#btnExl').css('cursor','pointer');	
				            			$('img#btnCsv').css('cursor','pointer');
				            			$("img#btnExl").css("opacity", "1.0");
				            			$("img#btnCsv").css("opacity", "1.0");
				            			
				            			$('img#btnExl').addClass("ExlClass");	
				            			$('img#btnCsv').addClass("CsvClass");
				            		}
				            	 }
			            		var reptWinid=$(this).attr('id');
				            	reptWin.destroy();
				            	$('#'+reptWinid+'').remove();
				            	$('#'+ajaxData1.reportData.reportId).remove();
				            	eval("delete data"+ajaxData1.reportData.reportId);
				            	if(ajaxData1.reportData.drillDownId != "null"){
					            	eval("delete drillDownData"+ajaxData1.reportData.reportId); 
					            }
					            
				          }
					}
		        });	    	
          	  	
	}
	function fnChosenConfig(){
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
	} 

	function fnCBKHardCDRecordsForPrompts(CBKreportid){
		if(CBKreportid == 'VITN11' || CBKreportid == 'VITN15' || CBKreportid == 'VITN16'){
			$("#PRV01").empty();		 
		 	$("#PRV01").append('<option value="-1">- Select -</option> <option value="10100-VN-01" selected="selected"> VN-01 - D&amp;C Bank Vietnam</option>');
		 	$("#PRV01>option:eq(1)").attr('selected', true);
		 	$("#PRV01").removeAttr("disabled");
		 	$("#input_PRV01").removeAttr("disabled");
		 	$("#input_PRV01").val($("#PRV01>option:eq(1)").text());
		 	$("#button_PRV01").removeAttr("disabled");
		 	$("#button_PRV01").removeClass("ui-button-disabled ui-state-disabled");
		 	$("#button_PRV01").removeClass("disabled");
			$("#PRV02").empty();		 
		 	$("#PRV02").append('<option value="-1">- Select -</option> <option value="May-2016" selected="selected"> May-2016</option>');
		 	$("#PRV02>option:eq(1)").attr('selected', true);
		 	$("#PRV02").removeAttr("disabled");
		 	$("#input_PRV02").removeAttr("disabled");
		 	$("#input_PRV02").val($("#PRV02>option:eq(1)").text());
		 	$("#button_PRV02").removeAttr("disabled");
		 	$("#button_PRV02").removeClass("ui-button-disabled ui-state-disabled");
		 	$("#button_PRV02").removeClass("disabled");
		 }else if(CBKreportid == 'VITN12'){
			$("#PRV01").empty();		 
			$("#PRV01").append('<option value="-1">- Select -</option> <option value="10100-VN-01" selected="selected"> VN-01 - D&amp;C Bank Vietnam</option>');
			$("#PRV01>option:eq(1)").attr('selected', true);
			$("#PRV01").removeAttr("disabled");
			$("#input_PRV01").removeAttr("disabled");
			$("#input_PRV01").val($("#PRV01>option:eq(1)").text());
			$("#button_PRV01").removeAttr("disabled");
			$("#button_PRV01").removeClass("ui-button-disabled ui-state-disabled");
			$("#button_PRV01").removeClass("disabled");
			$("#PRV02").empty();		 
		 	$("#PRV02").append('<option value="-1">- Select -</option> <option value="Feb-2016" selected="selected"> Feb-2016</option>');
		 	$("#PRV02>option:eq(1)").attr('selected', true);
		 	$("#PRV02").removeAttr("disabled");
		 	$("#input_PRV02").removeAttr("disabled");
		 	$("#input_PRV02").val($("#PRV02>option:eq(1)").text());
		 	$("#button_PRV02").removeAttr("disabled");
		 	$("#button_PRV02").removeClass("ui-button-disabled ui-state-disabled");
		 	$("#button_PRV02").removeClass("disabled"); 
		}else if(CBKreportid == 'VITN13'){
			$("#PRV01").empty();		 
			$("#PRV01").append('<option value="-1">- Select -</option> <option value="10100-VN-01" selected="selected"> VN-01 - D&amp;C Bank Vietnam</option>');
			$("#PRV01>option:eq(1)").attr('selected', true);
			$("#PRV01").removeAttr("disabled");
			$("#input_PRV01").removeAttr("disabled");
			$("#input_PRV01").val($("#PRV01>option:eq(1)").text());
			$("#button_PRV01").removeAttr("disabled");
			$("#button_PRV01").removeClass("ui-button-disabled ui-state-disabled");
			$("#button_PRV01").removeClass("disabled");
			$("#PRV02").empty();		 
		 	$("#PRV02").append('<option value="-1">- Select -</option> <option value="Mar-2016" selected="selected"> Mar-2016</option>');
		 	$("#PRV02>option:eq(1)").attr('selected', true);
		 	$("#PRV02").removeAttr("disabled");
		 	$("#input_PRV02").removeAttr("disabled");
		 	$("#input_PRV02").val($("#PRV02>option:eq(1)").text());
		 	$("#button_PRV02").removeAttr("disabled");
		 	$("#button_PRV02").removeClass("ui-button-disabled ui-state-disabled");
		 	$("#button_PRV02").removeClass("disabled");  
		}else if(CBKreportid == 'VITN14'){
			$("#PRV01").empty();		 
			$("#PRV01").append('<option value="-1">- Select -</option> <option value="10100-VN-01" selected="selected"> VN-01 - D&amp;C Bank Vietnam</option>');
			$("#PRV01>option:eq(1)").attr('selected', true);
			$("#PRV01").removeAttr("disabled");
			$("#input_PRV01").removeAttr("disabled");
			$("#input_PRV01").val($("#PRV01>option:eq(1)").text());
			$("#button_PRV01").removeAttr("disabled");
			$("#button_PRV01").removeClass("ui-button-disabled ui-state-disabled");
			$("#button_PRV01").removeClass("disabled");
			$("#PRV02").empty();		 
		 	$("#PRV02").append('<option value="-1">- Select -</option> <option value="May-2016" selected="selected"> May-2016</option>');
		 	$("#PRV02>option:eq(1)").attr('selected', true);
		 	$("#PRV02").removeAttr("disabled");
		 	$("#input_PRV02").removeAttr("disabled");
		 	$("#input_PRV02").val($("#PRV02>option:eq(1)").text());
		 	$("#button_PRV02").removeAttr("disabled");
		 	$("#button_PRV02").removeClass("ui-button-disabled ui-state-disabled");
		 	$("#button_PRV02").removeClass("disabled");  
		}
	}		    

/* Self BI
 * 
 */
 function dblVCClickHandler(event, data){
    if (data.node.hasChildren() == false){
    		var reportId = data.node.data.reportid;
    		var reportTitle = data.node.data.reporttitle;
    		var reportDesc = data.node.data.reportdesc;
    		var queryXml = data.node.data.queryxml;
    		var conditionalFormatting = data.node.data.conditionalxml;
    		var callOkWithOutPrompt = false;
    		var queryString='';
    			var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
    			queryString=queryString+'&reportId='+reportId;
    			queryString=queryString+'&queryXml='+queryXml;
    			queryString=queryString+'&conditionalFormatting='+conditionalFormatting;
    			queryString=queryString+'&reportTitle='+reportTitle;
    			queryString=queryString+'&reportDescription='+reportDesc;
    			queryString=queryString+'&csrfPreventionSalt='+saltToken;
    		    if(ajx_req1){
    		    	ajx_req1.abort();
    		   	}
    		   	fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'getVcGencreatePrompts.html',
    			 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
    			 	  data:queryString,
    			 	  beforeSend: function (){
    		      			showProgressBar();
    		   	 	  },complete: function (){
    		   	 		  if(callOkWithOutPrompt){
    		   	 			  fnOkClickVCWithNoPrompts(reportId);
    		   	 		  }else{
    		   	 			if($('.msgBoxBackGround').length==0){
      			   	           $('#lightcontentQueryPropmtPop').fadeIn("fast");
      			   	 			var mainDivH = $("#lightcontentQueryPropmtPop").height();
      			   	 			var mainWH = $("#lightcontentQueryPropmtPop .wowwindow-controlbarQuery").height();
      		   	 	  			$("#lightcontentQueryPropmtPop .slidingDivQueryPromptPop").height(mainDivH-mainWH);
      		
      			   	 	  	    var slidingDivHgt = $("#lightcontentQueryPropmtPop .slidingDivQueryPromptPop").outerHeight();
      			   	 	  		var footHeight = $("#lightcontentQueryPropmtPop #rept_footer").outerHeight();
      		   	   	 	  		
      			   	 	  		$("#lightcontentQueryPropmtPop #rept_popup").height(slidingDivHgt - footHeight -20);
      			   	 	  		
      			   	 	  		var headHgt = $("#lightcontentQueryPropmtPop #rept_top").outerHeight();
      			   	 	  		
      			   	 	  		$("#lightcontentQueryPropmtPop #rept_bottom").height($("#lightcontentQueryPropmtPop #rept_popup").outerHeight() - headHgt -20);
      			   	 	  		
      			   	 	  		var bottomHgt = $("#lightcontentQueryPropmtPop #rept_bottom").height();
      			   	 	  		var popup_tree_header_hgt = $("#popup_tree_header").height();
      			   	 	  		if($('.popupTreeArea').length>0){
      			   	 	  			var headerTop = $("#lightcontentQueryPropmtPop .popupTreeArea").position().top;
      				   	 	  		$("#lightcontentQueryPropmtPop .popupTreeArea").height(bottomHgt-(popup_tree_header_hgt + headerTop));
      			   	 	  		}
      			   	 	  		
	      			   	 	 	/*fnOkClickVCDOC();
				   	 	  		 var docking="left";
				   	 	  		if(docking=="left" || docking=="right"){
			   	 	  				$('#leftPane').css('display','block');
				   	 	  		}*/	
      			   	 	    }
    		   	 		
    		   	 			$('body').append('<div id="commonOverlay" style="z-index:23 !important;opacity:0.7"></div>');
    		   	 			hideProgressBar();
    		   	 		  }
    		  	  	  },success: function(output) {
    		  	  		if(output!="" && output!="0"){
    		   			 	 var el = document.createElement( 'div' );
    		   	             el.innerHTML = output;
    		   	             var errorCode = $(el).find('#htxtErrorCode').val();
    		   	             if(errorCode=="404"){
    		   	            	callOkWithOutPrompt=true;
    		   	            	$('#lightcontentQueryPropmtPop').html(output);
    		   	             }else{
       		   	             	$('#lightcontentQueryPropmtPop').html(output);
    		   	             }
    		   		      }
    		 			}
    			  });
    }
 }
 
$(function(){
	$('#show_split img').click(function( e ){
       e.preventDefault();
       var effect = 'slide';
       var options = { direction: 'right' };
       var duration = 700;
       if(toggled == false){
    	   $('#minimizeWid').attr('src', 'images/mini-left.png');
    	   $('#lightcontentQueryPropmtPop').css({'display':'block', 'left':'-30%','top':'21%','width':'30%','z-index':'1001'});
    	   $('#rept_bottom_right').css({'float':'left'});
    	   toggled = true;
       }else{
    	   $('#minimizeWid').attr('src', 'images/mini-right.gif');
    	   $('#lightcontentQueryPropmtPop').css({'display':'block','left':'4.1%','top':'21%','width':'30%','z-index':'1001'});
    	   $('#rept_bottom_right').css({'float':'left'});
	       toggled = false;
       }        
   });
});

 function fnOkClickVCDOC(){
		var reportId = document.getElementById('htxtReportId').value;
		var reportTitle = document.getElementById('htxtReportTitle').value;
		var reportDescription = document.getElementById('htxtReportDesc').value;
		var htxtoffset = document.getElementById('htxtoffset').value;
		var scalingFactorValue = $("#scalingFactor").val();
		hashArr = [];
		hashValArr = [];
		hashDisplayValArr = [];
		promptsLabels = [];
		promptsValue = [];
		longestDivArr = [];
		reportStyle = []; 
		reportTitle1 = []; 
		reportType = []; 
		reportSubReportId = [];
		reportSubReportTabId = [];
		reportPanelTitleOption = [];
		reportPanelBorderOption = [];
		reportPanelTitleColor = [];
		var promptLayout='ONLY';
		var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
		 if(ajx_req1){
			  	ajx_req1.abort();
		   	}
		    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1 = $.ajax({
			url: 'vcReportGeneration.html',
			type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
			data: {promptLayout:promptLayout,reportId:reportId,reportTitle:reportTitle,reportDescription:reportDescription,htxtoffset:htxtoffset,hashArr:hashArr,hashValArr:hashValArr,hashDisplayValArr:hashDisplayValArr,scalingFactorValue:scalingFactorValue,csrfPreventionSalt:saltToken},
			cache: false,
			beforeSend: function (){
				showProgressBar(); 
				if($('.slidingDivReportGenPop #txtreportId').length>0){
					$('.grid-stack').html('');
				}
			},complete: function (output){
				setTimeout(function(){
				   $('#lightcontentReportGenPop .wowwindow-titleQuery').text($('.reportTitle').text());
			   	   $("#lightcontentReportGenPop").show();
				   $("#lightcontentReportGenPop").css("visibility", "visible");
					var reportGenPopHgt = $("#lightcontentReportGenPop .slidingDivReportGenPop").outerHeight();
					var headHgt = $("#lightcontentReportGenPop .repGenPromptHead").height();
					var exportSecHgt = $("#lightcontentReportGenPop .exportButtonsHbox").outerHeight();
					var finalPanelHgt = reportGenPopHgt -(headHgt+exportSecHgt);
					var marPadHgt = 60;
					$("#lightcontentReportGenPop .panelFluid").height(finalPanelHgt-marPadHgt);
					$("#lightcontentReportGenPop .exportButtonsHbox").css({"height":"33px"});
					
					hideProgressBar();
				},2000);
			},success: function (output){
				if(output!="" && output!="0"){
					var el = document.createElement( 'div' );
					el.innerHTML = output;
					reportId = $(el).find('#txtreportId').val();
					reportTitle = $(el).find('#txtpageTitle').val();
					
					$(".repGenPromptHead").html($(el).find('.repGenPromptHead').html());
					$(".repGenPromptHead .promptTblHld").html('');
					$(".exportButtonsHbox").html($(el).find('.exportButtonsHbox').html());
					
					//$('#leftdock').append('<div class="gridData">'+$('.slidingDivQueryPromptPop').html()+'</div>');
					//$('.slidingDivQueryPromptPop').html('');
				}
			}
		});
	}
 function asignData(k, titleOption, borderOption, titleColor , type, titleText){

 	var panHgt = $('#frmVrdReportDesign .grid-stack-item:eq('+k+')').height();
 	var panTitleHgt = $('#frmVrdReportDesign .grid-stack-item:eq('+k+')').find(".grid-panel-title").height();
 	var panelItemh=panHgt-28-22;

 	if(type=="S"){
 		titleOption=false;
 		titleOption="false";
 		if(stringHasValue(titleColor) && titleColor.indexOf("#")=="-1"){
 			titleColor="#"+titleColor;
 		}
 		$('#reportPanelContent'+k+'').css({"background-color":titleColor+" !important"});
 	}
 	if(typeof titleOption!=='undefined'){
 		if(titleOption!='true'){
 			$('#frmVrdReportDesign .grid-stack-item:eq('+k+')').find(".grid-panel-title").hide();
 		    $('#frmVrdReportDesign .grid-stack-item:eq('+k+') .reportContentArea').height(panHgt-4);
 	    	$('#frmVrdReportDesign .grid-stack-item:eq('+k+')').find(".reportContentArea").css({"margin-top":"0"});
 	    	$('#frmVrdReportDesign .grid-stack-item:eq('+k+')').find(".grid-stack-item-content").css('border','none');
 		}else{
 			$('#frmVrdReportDesign .grid-stack-item:eq('+k+')').find(".grid-panel-title").show();
 			$('#frmVrdReportDesign .grid-stack-item:eq('+k+') .reportContentArea').height(panelItemh+20);
 	    	$('#frmVrdReportDesign .grid-stack-item:eq('+k+')').find(".reportContentArea").css({"margin-top":"22px"});
 		}
 	}
 	
 	if(stringHasValue(titleColor) && titleColor.indexOf("#")=="-1"){
		titleColor="#"+titleColor;
	}else if(stringHasValue(titleColor) && titleColor.indexOf("#")!="-1"){
		titleColor=titleColor;
	}else{
		titleColor="#006599";
	}
 	if(typeof borderOption!=='undefined'){
 		if(borderOption=='false'){
 		    $('#gridAreaHold .grid-stack-item-content:eq('+k+') .reportContentArea').css('border','none');
 		    $('#gridAreaHold .grid-stack-item-content:eq('+k+')').css('border','none');
 		}else{
 	  		$('#gridAreaHold .grid-stack-item-content:eq('+k+')').css({"border":"1px solid "+titleColor+""});
 		}
 	}
 	
	$('#gridAreaHold .grid-stack-item-content:eq('+k+') .reportContentArea').css('border','1px solid #CCC');

  	if(typeof titleColor!=='undefined'){
  		
 	 	if(titleOption=='true'){
 	 		$('#frmVrdReportDesign .grid-stack-item:eq('+k+') .grid-panel-title').css({"background-color":titleColor+" !important"});
 	 	}

 	   	$('#frmVrdReportDesign .grid-stack-item:eq('+k+') .reportContentArea th').attr('class','thCls');
 	   	$('#frmVrdReportDesign .grid-stack-item:eq('+k+') .reportContentArea .thCls').attr('style', 'background-color:'+titleColor+' !important;border-color:'+titleColor+' !important;border-right: 1px solid #CCC !important;color:#FFF !important;border-bottom:1px solid #CCC !important;');
 	   	
 	    $('#frmVrdReportDesign .grid-stack-item:eq('+k+') .reportContentArea .thCls:last-child').addClass('thClsLastchild');
 	    $('#frmVrdReportDesign .grid-stack-item:eq('+k+') .reportContentArea .thClsLastchild').attr('style','background-color:'+titleColor+' !important;border-color:'+titleColor+' !important;border-right: 1px solid '+titleColor+' !important;color:#FFF !important;border-bottom:1px solid #CCC !important;');
 	   	
 	   	$('#frmVrdReportDesign .grid-stack-item:eq('+k+') .reportContentArea #dataBoder').attr('class','dataBorderCls');
 	   	if(borderOption=='true'){
 	   		$('#frmVrdReportDesign .grid-stack-item:eq('+k+') .reportContentArea .dataBorderCls').attr('style', 'border-top:none !important;border:1px solid '+titleColor+' !important;');
 		}else{
 			$('#frmVrdReportDesign .grid-stack-item:eq('+k+') .reportContentArea .dataBorderCls').attr('style', 'border:none !important;border-right:1px solid '+titleColor+' !important;border-bottom:1px solid '+titleColor+' !important;');
 		}
 	}

 	if(type=="S"){
 		titleOption=false;
 		titleOption="false";
 		if(stringHasValue(titleColor) && titleColor.indexOf("#")=="-1"){
 			titleColor="#"+titleColor;
 		}
 		if($('#reportPanelContent'+k+' > .singletonsite-wrapper > .head-new > h1').length>0){
 			$('#reportPanelContent'+k+' > .singletonsite-wrapper > .head-new > h1').text(titleText);
 		}
 		$('#reportPanelContent'+k+'').css({"background-color":titleColor+" !important"});
 	}

	if(type=="T"){
		$('#gridAreaHold .grid-stack-item-content:eq('+k+') .reportContentArea').css('text-align','left');
		$('#gridAreaHold .grid-stack-item-content:eq('+k+') .reportContentArea').css('border','none');
		$('#gridAreaHold .grid-stack-item-content:eq('+k+')').css('height','20px');
		$('#gridAreaHold .grid-stack-item-content:eq('+k+')').css('min-height','20px');
		$('#gridAreaHold .grid-stack-item:eq('+k+')').css('height','20px');
		$('#gridAreaHold .grid-stack-item:eq('+k+')').css('height','20px');
 	}
	$('#gridAreaHold .grid-stack-item:eq('+k+')').attr('data-type',type);
 }
 
function fnOkClickVCWithNoPrompts(reportId){
	hashArr = [];
	hashValArr = [];
	hashDisplayValArr = [];
	promptsLabels = [];
	promptsValue = [];
	longestDivArr = [];
	reportStyle = []; 
	reportTitle1 = []; 
	reportType = [];
	reportSubReportId = [];
	reportSubReportTabId = [];
	reportPanelTitleOption = [];
	reportPanelBorderOption = [];
	reportPanelTitleColor = [];
	var errorStrFlag =false;
	
	var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
	 if(ajx_req1){
		  	ajx_req1.abort();
	   	}
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1 = $.ajax({
		url: 'vcReportGeneration.html',
		type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		data: {reportId:reportId,scalingFactorValue:"1",csrfPreventionSalt:saltToken},
		cache: false,
		beforeSend: function (){
			showProgressBar();
			if($('.slidingDivReportGenPop #txtreportId').length>0){
				$('.grid-stack').html('');
			}
		},complete: function (output){
			if(errorStrFlag ==true){
				setTimeout(function(){
					if($('#frmVrdReportDesign .grid-stack-item').length>0){
						if(reportType[0] == "L"){
							$('#frmVrdReportDesign #btnCsv').css('display','block');
							$('#frmVrdReportDesign #btnCsv').attr('onclick','fnExport(this, "'+reportId+'","'+reportSubReportId[0]+'","'+reportType[0]+'", "Csv","'+0+'", "LIST")');
							
							$('#frmVrdReportDesign #btnPdf').css('display','block');
							$('#frmVrdReportDesign #btnPdf').attr('onclick','fnExport(this, "'+reportId+'","'+reportSubReportId[0]+'","'+reportType[0]+'", "Pdf","'+0+'", "LIST")');
	
							$('#frmVrdReportDesign #btnExl').css('display','block');
							$('#frmVrdReportDesign #btnExl').attr('onclick','fnExport(this, "'+reportId+'","'+reportSubReportId[0]+'","'+reportType[0]+'", "Excel","'+0+'", "LIST")');
						}else{
							$('#frmVrdReportDesign #btnExl').css('display','block');
							$('#frmVrdReportDesign #btnExl').attr('onclick','fnExport(this, "'+reportId+'","'+reportSubReportId[0]+'","'+reportType[0]+'", "Excel","'+0+'", "GRID")');
						}
						//$('#frmVrdReportDesign #btnExl').css('display','block');
						//$('#frmVrdReportDesign #btnExl').attr('onclick','fnExport(this, " '+reportId+'","'+reportSubReportId[0]+'","'+reportType[0]+'", "Excel","'+0+'")');
						for(var k=0; k<reportStyle.length; k++){
							if(stringHasValue(reportStyle[k])){
								var repStsData=reportStyle[k].split(";");
								$('#frmVrdReportDesign .grid-stack-item:eq('+k+')').attr('data-gs-height',repStsData[0].replace("height:",""));
								$('#frmVrdReportDesign .grid-stack-item:eq('+k+')').attr('data-gs-y',repStsData[1].replace("left:",""));
								$('#frmVrdReportDesign .grid-stack-item:eq('+k+')').attr('data-gs-x',repStsData[2].replace("top:",""));
								$('#frmVrdReportDesign .grid-stack-item:eq('+k+')').attr('data-gs-width',repStsData[3].replace("width:",""));
							}
							$('#frmVrdReportDesign .grid-stack-item:eq('+k+') .headLeft .head span').text(reportTitle1[k]);
							$('#frmVrdReportDesign .grid-stack:eq('+k+')').show();
							VcListdataDisplay(reportSubReportId[k], k, reportSubReportTabId[k]);
							var dataStyle= reportStyle[k];
							dataStyle =dataStyle.replace("height:","");
							var dat= dataStyle.split("px;");
							/* if(reportPanelTitleColor[k].indexOf("#")=="-1"){
					    		reportPanelTitleColor[k]="#"+reportPanelTitleColor[k];
					    	} */
							asignData(k,reportPanelTitleOption[k], reportPanelBorderOption[k],reportPanelTitleColor[k], reportType[k],reportTitle1[k]);
						}
				   }
				    $('#lightcontentReportGenPop .wowwindow-titleQuery').text($('.reportTitle').text());
			   	   	$("#lightcontentReportGenPop").show();
			   		/*$("#lightcontentReportGenPop").resizable();
				   	$(".white_overlaycontentReportGenPop").draggable();*/
				   	$("#frmVrdReportDesign .reportContentArea").each(function(i){
						var $this = $(this);
						//if(i<3){
						    if($('#VcListgridtableID').is('top')){
								var tableOffset = $(this).find("#VcListgridtableID").offset().top;
							}
							var tableHeadHeight = $(this).find("#VcListgridtableID > thead").height();
							var $header = $(this).find("#VcListgridtableID > thead").clone();
							var $headerWidth = $(this).find("#VcListgridtableID > thead").width();
							var $fixedHeader = $(this).find(".header-fixed").append($header);
							$(this).find(".display thead th").each(function(j){
								var thisWidth = $(this).outerWidth(true);
								$this.find(".header-fixed th").eq(j).outerWidth(thisWidth);
							});
						//}
					});
					$("#lightcontentReportGenPop").css("visibility", "visible");
					$("#frmVrdReportDesign .reportContentArea").bind("scroll", function(e) {
					    var offset = $(this).scrollTop();
					    var left = $(this).scrollLeft();
					    var thisWidth = $(this).width();
					    var thisHgt = $(this).height()
					    var thisTblHgt = $(this).find("#VcListgridtableID").height();
					    if (offset >= 25 && $(this).find(".header-fixed").is(":hidden")) {
						    if(thisHgt<thisTblHgt){
				          		$(this).find(".header-fixed-hold").width(thisWidth-17);
				          	}else{
					    		$(this).find(".header-fixed-hold").width(thisWidth-1);
					    	}
					    	$(this).find(".header-fixed").width($(this).find("#VcListgridtableID > thead").width()+1);
					        $(this).find(".header-fixed-hold").show();
					    }
					    else if (offset < 25) {
					        $(this).find(".header-fixed-hold").hide();
					    }
		          		$(this).find(".header-fixed-hold").scrollLeft(left);
					});
					
					var lblmaxWdt=0;
					var contmaxWdt=0;
					$(".lbl").each(function(){
						var thisWdt1=Math.ceil($(this).outerWidth(true)+2);
						if(lblmaxWdt<thisWdt1){
							lblmaxWdt=thisWdt1;
						}
					});				
					$(".cont").each(function(){
						var thisWdt=Math.ceil($(this).outerWidth(true)+2);
						if(contmaxWdt<thisWdt){
							contmaxWdt=thisWdt;
						}
					});
					var gridCellWd = contmaxWdt + lblmaxWdt;
					$(".promptDetails").width(gridCellWd);
					var promptDetailsWd = $(".promptDetails").outerWidth();
					var promptDetailsLength = $(".promptDetails").length;
					if(promptDetailsLength>=3){
						$(".promptRowL").width(promptDetailsWd*3);
					}else{
						$(".promptRowL").width(promptDetailsWd*promptDetailsLength);
					}
					$("#reptTableHeader .promptRowL").css({"margin":"0 auto"});
					$("#reptTableHeader .promptDetails").css({ "clear":"both", "float":"none", "margin-left":"-4px"});
					var reportGenPopHgt = $("#lightcontentReportGenPop .slidingDivReportGenPop").outerHeight();
					var headHgt = $("#lightcontentReportGenPop .repGenPromptHead").height();
					var exportSecHgt = $("#lightcontentReportGenPop .exportButtonsHbox").outerHeight();
					var finalPanelHgt = reportGenPopHgt -(headHgt+exportSecHgt);
					var marPadHgt = 70;
					$("#lightcontentReportGenPop .panelFluid").height(finalPanelHgt-marPadHgt);
					$("#lightcontentReportGenPop .exportButtonsHbox").css({"height":"33px"});
					hideProgressBar();
					fnMergeGridTables();
					$(".grid-panel-title").each(function(){
						var thisWidth = $(this).parent().width();
						$(this).outerWidth(thisWidth);
					});
					
				},2000);
			}else{
				hideProgressBar();
			}
		},success: function (output){
			if(output!="" && output!="0"){
				var el = document.createElement( 'div' );
				el.innerHTML = output;
				var mainLayoutVal =$(el).find('#hTxtMainLayout').val();
				var promptScript = $(el).find('#hTxtPromptScript').val();
				reportId = $(el).find('#txtreportId').val();
				reportTitle = $(el).find('#txtpageTitle').val();
				//$('#lightcontentReportGenPop').find(".ipHdnPromptval").val(promptScript);
				$(".repGenPromptHead").html($(el).find('.repGenPromptHead').html());
				$(".exportButtonsHbox").html($(el).find('.exportButtonsHbox').html());
				$("#txtCnt").html($(el).find('#txtCnt').html());
    			if(stringHasValue(mainLayoutVal)){
    				errorStrFlag=true;
    				mainLayoutVal=mainLayoutVal.replace(new RegExp("&", 'g'), "&amp;");
				    var xml="<Container>"+mainLayoutVal+"</Container>";
					var parser = new DOMParser();
					var xmlDoc = parser.parseFromString(xml,"text/xml");
					var x = xmlDoc.getElementsByTagName("reportContent");
					for (var i = 0; i <x.length; i++) {
					  	for (var k = 0; k <x[i].childNodes.length; k++) {
						  	var nodeName =x[0].childNodes[k].nodeName;
							if(nodeName=="style"){
								reportStyle.push(x[i].childNodes[k].textContent);
							}else if(nodeName=="type"){
								reportType.push(x[i].childNodes[k].textContent);
							}else if(nodeName=="text"){
								reportTitle1.push(x[i].childNodes[k].textContent);
							}else if(nodeName=="subReportId"){
								reportSubReportId.push(x[i].childNodes[k].textContent);
							}else if(nodeName=="tab"){
								reportSubReportTabId.push(x[i].childNodes[k].textContent);
							}else if(nodeName=="titleOption"){
								reportPanelTitleOption.push(x[i].childNodes[k].textContent);
							}else if(nodeName=="borderOption"){
								reportPanelBorderOption.push(x[i].childNodes[k].textContent);
							}else if(nodeName=="titleColor"){
								reportPanelTitleColor.push(x[i].childNodes[k].textContent);
							}
						}
						$('#addNewWidget').trigger('click');
					}	
				}else{
					if(!stringHasValue(reportId) && !stringHasValue(mainLayoutVal)){
						var errorStrResult = $(el).find('#txtStrResult').val();
						showAlert("<message:message code='error' javaScriptEscape='true' />", errorStrResult, "error", '');
					}
				}
			}
		}
	});
} 

function altSeq(){
	$('.grid-stack-item').each(function(i){
		var k=i+1;
		$(this).find('.ctn a').attr('data-seq',k);
		$(this).find('.ctn a').attr('id','panelSeq'+k);
		$(this).find('.objIcon a:eq(0)').attr('data-seq',k);
		$(this).find('.objIcon a:eq(0)').attr('id','chart'+k);
		$(this).find('.objIcon a:eq(1)').attr('data-seq',k);
		$(this).find('.objIcon a:eq(1)').attr('id','list'+k);
	});
}
function SVGtoCanvasFunForDashboard(){
	if ($("#gridAreaHold svg").length > 0){	
		$("#gridAreaHold svg").each(function(){
			var chartContainer = $(this).parent().parent().get(0);
			var chartDoc = chartContainer.ownerDocument;
			chartImgArray.push(getImgDataForDashboard(chartContainer));
		});
	}
	return chartImgArray; 
}

function getImgDataForDashboard(chartContainer) {
    var chartArea = chartContainer.getElementsByTagName('svg')[0].parentNode;	  
    var svg = chartArea.innerHTML;
    	svg = svg.replace(/>\s+/g, ">").replace(/\s+</g, "<");

    var chartDoc = chartContainer.ownerDocument;
    var canvas = chartDoc.createElement('canvas');
    canvas.setAttribute('width', (chartArea.offsetWidth * 5));
    canvas.setAttribute('height', (chartArea.offsetHeight * 5));        
    canvas.setAttribute(
        'style',
        'position: absolute; ' +
        'top: ' + (-chartArea.offsetHeight * 2) + 'px;' +
        'left: ' + (-chartArea.offsetWidth * 2) + 'px;'); 
    canvg(canvas, svg);
	var dataUriImage = canvas.toDataURL('image/png');
	return dataUriImage;   	 
}



var dataImage =[];
var dataImageIds =[];
function fnExport(thisObj, varReportId, varSubReportId, varReportType, exportType, divIndex, varReportExportType){
	var $this = thisObj;
	hashArr = [];
	hashValArr = [];
	hashDisplayValArr = [];
	fnReturnHashArrayOnExprt(thisObj);
	var postingData ='';
	var reportTitleTemp = $('#htxtReportTitle').val();
	var currentDivPromptScript = $(thisObj).parents(".white_overlaycontentReportGenPop").find(".ipHdnPromptval").val();
	var prevReportPromptManipulated = "";
	var regExe = /{(.*?):#(.*?)\$@!(.*?)#}/g;
	var match = regExe.exec(currentDivPromptScript);
	while(match!=null){
		prevReportPromptManipulated = prevReportPromptManipulated + "{" + match[1].toUpperCase() + ":#" + match[2] + "$@!" + match[3] +"#}";
		match = regExe.exec(currentDivPromptScript); 
	}
	chartImgArraySingleton = [];
	chartImgArray = [];
	var imageWidth="";
	var imageHeight="";
	var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
	var groupCount = 0;
	if(document.getElementById('hTxtMainLayout')){
		var listLayoutXml = document.getElementById('hTxtMainLayout').value;
		groupCount = (listLayoutXml.match(/<subReportId>/g) || []).length;
	}
	if(groupCount=="1"){
		exportSelfBIData(exportType,varReportId,varSubReportId,varReportType,imageWidth,imageHeight,reportTitleTemp);
	}else{
		var contentString=$('#hiddenExportAs > select').html();
		var contentSelect = "\n Export As : <select class='chosen-select' name='reportExportAs' id='lstreportExportAs' size=1 style='width: 150px;'>";
			contentSelect = contentSelect + contentString;
			contentSelect = contentSelect + "</select>";
		$.msgBox({
		    title:"<message:message code='confirm' javaScriptEscape='true' />",
			content:contentSelect,
		    type: "confirm",
		    beforeShow: function () {
		    	document.getElementById('lstreportExportAs').value = "S";
		    	$('#lstreportExportAs').trigger("liszt:updated");
			},				    
		    buttons: [{ value: "<message:message code='yes' javaScriptEscape='true' />" }, { value: "<message:message code='no' javaScriptEscape='true' />" }],
		    success: function (result) {
	        if (result == "<message:message code='yes' javaScriptEscape='true' />") {
	        		exportSelfBIData(exportType,varReportId,varSubReportId,varReportType,imageWidth,imageHeight,reportTitleTemp);
	      		 }
		    	}
			 });
	}
}

function exportSelfBIData( exportType,varReportId, varSubReportId,varReportType,imageWidth,imageHeight,reportTitleTemp){
	var exportAs="S";
	if(document.getElementById('lstreportExportAs')){
		exportAs=document.getElementById('lstreportExportAs').value;	
	}
	var chartImgList=SVGtoCanvasFunForDashboard();
	var dataIMG=chartImgList;
	
	var imageWidth = "";
	var imageHeight = "";
	var JSON0 = "";
	if (dataIMG !="" && dataIMG !="undefined" && dataIMG !=null ){JSON0=dataIMG}
	postingData =  {exportAs : exportAs,chartImgList: JSON0, makerName : exportType,reportId : varReportId,subReportId : varSubReportId, verifierName : varReportType, imageWidth : imageWidth, imageHeight : imageHeight, reportTitle : reportTitleTemp};
	var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
	var queryString="";
		queryString=queryString+'&csrfPreventionSalt='+saltToken;
		 if(ajx_req1){
			  	ajx_req1.abort();
		   	}
		    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1=$.ajax({
		    url: "exportListReportData.html?"+queryString,
		    type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		    data: postingData,
		    beforeSend: function (){
		 	    showProgressBar();
		    },complete: function (){
			        $('.fa').css({ "display":"inline-block"});
			        if ($('.dataTables_wrapper').length > 0){
					   	$('.dataTables_wrapper >.dataTables_scroll > .dataTables_scrollBody > .dataTable thead').css({ "display":"block"});
				    }
		    	 hideProgressBar();
		    },success: function (data, textStatus ){
		    	var fileName = "";
		    	var fileType = "";
			    if(exportType == "Excel"){
					fileName = reportTitleTemp+".xlsx";
					fileType = ".xlsx";
			    }else if(exportType == "Pdf"){
			    	fileName = reportTitleTemp+".pdf";
			    	fileType = ".pdf";
			    }else{
			    	fileName = reportTitleTemp+".csv";
			    	fileType = ".csv";
				}
		        var myWindow =window.open("ExportXlsServlet?fileType="+fileType+"&fileName="+encodeURIComponent(fileName)+"&makerId="+currentMaker+"","_blank","height=200,location=no,menubar=no,resizable=no,scrollbars=no,status=no,titlebar=no");
		    },error: function (XMLHttpRequest, textStatus, errorThrown) {
			    $.msgBox({
				  title:"<message:message code='error' javaScriptEscape='true' />",
			      content:"<message:message code='alertUnabletoperformtherequestedoperationpleasetryagainlater' javaScriptEscape='true' />",
				  type:"error"
			    });
	    	}  
	 	 });
}
function SVGtoCanvasFunSingle(id){
	  if ($('#'+id+' svg').length > 0){	
		  $('#'+id+' svg').each(function(){
				 var chartContainer = $(this).parent().parent().get(0)
				 var chartDoc = chartContainer.ownerDocument;
				 var img = chartDoc.createElement('img');
				 	 img.src = getImgData(chartContainer);
		 });
	 } 
}
function getImgData(chartContainer) {
  var chartArea = chartContainer.getElementsByTagName('svg')[0].parentNode;
  var svg = chartArea.innerHTML;
  svg = svg.replace(/>\s+/g, ">").replace(/\s+</g, "<");
  var chartDoc = chartContainer.ownerDocument;
  var canvas = chartDoc.createElement('canvas');
  canvas.setAttribute('width', (chartArea.offsetWidth * 5));
  canvas.setAttribute('height', (chartArea.offsetHeight * 5));        
  canvas.setAttribute(
      'style',
      'position: absolute; ' +
      'top: ' + (-chartArea.offsetHeight * 2) + 'px;' +
      'left: ' + (-chartArea.offsetWidth * 2) + 'px;');
  canvg(canvas, svg);
	var imgData1 = canvas.toDataURL('image/png');
	// For Bottom chart Item5 - lower resolution
	var Panel5 = $(chartContainer).parent().parent().parent().get(0);
	if(Panel5.id =="item5"){
		$(chartContainer).append("<img src='"+imgData1+"' id='SVGimgID' alt='' style='display:block; position:relative; margin-top:-5px; margin-left:-5px; width:100%;' />");
	}else{
		$(chartContainer).append("<img src='"+imgData1+"' id='SVGimgID' alt='' style='display:block; position:relative; margin-top:-5px; margin-left:-5px;' />");
	}
	return imgData1;     	 
}

/* Exprt All Chat Images */
var chartImgArray = [];
function fnExcelExportAllChats(){
		var chartImagList = SVGtoCanvasFunForExcel();
		//var repData=eval("data"+$("#btnExl").attr('data-reportid'));
		var repData = "";
		var reportTitleTemp = "ExcelDownload";
		var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
		repData =  {chartImgList: chartImagList,reportTitle : reportTitleTemp,csrfPreventionSalt:saltToken};
		//replaceAmpersand(repData);
		 if(ajx_req1){
			  	ajx_req1.abort();
		   	}
		    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1=$.ajax({
		    url: "ReportsDashboardXls.html",
		    type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		    cache: false,
		    beforeSend: function (){
		     //showProgressBar();
		    },
		    complete: function (){
		     hideProgressBar();
		    },
		    data: repData,
			success: function (data, textStatus ){
				chartImagList =[];
				chartImgArray =[];
		        var fileName = reportTitleTemp+".xlsx";
		        var myWindow =window.open("ExportXlsServlet?fileType=.xlsx&fileName="+encodeURIComponent(fileName)+"&makerId="+currentMaker+"","_blank","height=200,location=no,menubar=no,resizable=no,scrollbars=no,status=no,titlebar=no");
		    },error: function (XMLHttpRequest, textStatus, errorThrown) {
			        $.msgBox({
						title:"<message:message code='error' javaScriptEscape='true' />",
					    content:"<message:message code='alertUnabletoperformtherequestedoperationpleasetryagainlater' javaScriptEscape='true' />",
					    type:"error"
					});
	    	}  
	 	});
}
/* All Charts convert to Images */
function SVGtoCanvasFunForExcel(){
		if ($("#gridArea svg").length > 0){	
			$("#gridArea svg").each(function(){
				var chartContainer = $(this).parent().parent().get(0)
				var chartDoc = chartContainer.ownerDocument;
				chartImgArray.push(getImgDataForExcel(chartContainer));
			});
		}
		return chartImgArray; 
}

function getImgDataForExcel(chartContainer) {
    var chartArea = chartContainer.getElementsByTagName('svg')[0].parentNode;	   
    var svg = chartArea.innerHTML;
    	svg = svg.replace(/>\s+/g, ">").replace(/\s+</g, "<");
    var chartDoc = chartContainer.ownerDocument;
    var canvas = chartDoc.createElement('canvas');
    canvas.setAttribute('width', (chartArea.offsetWidth * 5));
    canvas.setAttribute('height', (chartArea.offsetHeight * 5));        
    canvas.setAttribute(
        'style',
        'position: absolute; ' +
        'top: ' + (-chartArea.offsetHeight * 2) + 'px;' +
        'left: ' + (-chartArea.offsetWidth * 2) + 'px;'); 
    canvg(canvas, svg);
	var dataUriImage = canvas.toDataURL('image/png');
return dataUriImage;   	 
}

/* Exprt All Chat Images End */


function fnExportIndividaulImagesToExcel(exportType){
	showProgressBar();
	document.getElementById("txtExportType").value = exportType;
	setTimeout(function(){ GetPagePrintFun(); },1000);
}
function GetPagePrintFun(){
	var chartImagList = SVGtoCanvasFunForExcel();
	var ContainerNode = $("#gridArea .reportContentArea #VcListgridtableID ");
	fnLoopNext(ContainerNode);
}
function doSend(chartImgArray){
	var repData = "";
	var allChartImagList = chartImgArray; 
	var reportTitleTemp = "ExcelDownload";
	var exportType = document.getElementById("txtExportType").value;
	var fileType = "";
	var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
	var varURL = "SelfBIReportsExportTodExcel.html";
    if(exportType == "Excel"){
		fileType = ".xlsx";
		varURL = "SelfBIReportsExportTodExcel.html";
    }else if(exportType == "PDF"){
    	fileType = ".pdf";
    	varURL = "SelfBIReportsExportTodPdf.html";
    }
	 repData =  {chartImgList: allChartImagList,reportTitle : reportTitleTemp, pdfWidth:500, pdfHeight:200,csrfPreventionSalt:saltToken};
	 if(ajx_req1){
		  	ajx_req1.abort();
	   	}
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1=$.ajax({
	    url: varURL,
	    type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	    cache: false,
	    beforeSend: function (){
	     //showProgressBar();
	    },
	    complete: function (){
	     hideProgressBar();
	    },
	    data: repData,
		success: function (data, textStatus ){
			hideProgressBar();
			chartImagList =[];
			chartImgArray =[];
	        var fileName = reportTitleTemp+""+fileType;
	        var myWindow =window.open("ExportXlsServlet?fileType="+fileType+"&fileName="+encodeURIComponent(fileName)+"&makerId="+currentMaker+"","_blank","height=200,location=no,menubar=no,resizable=no,scrollbars=no,status=no,titlebar=no");
	    },error: function (XMLHttpRequest, textStatus, errorThrown) {
		        $.msgBox({
					title:"<message:message code='error' javaScriptEscape='true' />",
				    content:"<message:message code='alertUnabletoperformtherequestedoperationpleasetryagainlater' javaScriptEscape='true' />",
				    type:"error"
				});
    	}  
 	});
}
var OnrenderCount = -1;
function fnLoopNext(ContainerNodeEle){
	var exportcls ="";
	OnrenderCount++;
	if(OnrenderCount >= (ContainerNodeEle.length)){
		doSend(chartImgArray);
		OnrenderCount= -1;
		chartImgArray = [];
		return false;
	}
	var exportcls = $(ContainerNodeEle).eq(OnrenderCount).attr("ID");
	var ParentExportID = $("#"+exportcls+"").parent().attr('ID');
	if($("#"+exportcls+" table").length > 0 ){
	 theadTHFontSize = $("#"+exportcls+" #VcListgridtableID thead tr th").css('font-size');
	 tbodyTHFontSize = $("#"+exportcls+" #VcListgridtableID tbody tr td").css('font-size');
	}		
	fnAligneDataTableBeforeCapture(ParentExportID);
	fnCallhtml2canvas(ContainerNodeEle,ParentExportID);
}
function fnCallhtml2canvas(ContainerNodeEle,exportcls){
	html2canvas($("#"+exportcls+""),{
		onrendered: function (canvas) {
			dataIMG = canvas.toDataURL("image/png");
			chartImgArray.push(dataIMG);
			//gridImgArray.push(dataIMG); 
			dataIMG ="";
			fnLoopNext(ContainerNodeEle);	 
		} 			   
	});
}
function fnAligneDataTableBeforeCapture(exportID){
	$("#gridArea").css({"overflow":"visible","min-height":"400px","height":"auto","border":"none" });				  
	$(".dPanelBottom").css({ "margin-top":"0px"});
	if($("#gridArea > #"+exportID+" svg").length > 0 ){
		$("#gridArea > #"+exportID+" svg").each(function(){
			$("#gridArea > #"+exportID+" img").css({ "display":"inline-block"});
			var svgParentId = $(this).parent().get(0).id
			document.getElementById(svgParentId).style.display = 'none'; 													 
	 	});
	}	
	 //Table Data Align before capture the image 
	 if($("."+exportID+" table").length > 0 ){ 
		 if($("."+exportID+" #reptTableDashboardID_wrapper").length > 0 ){
			  $("."+exportID+" #reptTableDashboardID").dataTable().fnDestroy();
		  }
		  $("."+exportID+" #VcListgridtableID").css({"border":"none"});							 
		  $("."+exportID+" #VcListgridtableID ").css({ "border-collapse":"separate"});
		  $("."+exportID+" #VcListgridtableID tr th").css({"position":"relative","z-index":"99999"});	
		  					 
		  $("."+exportID+" table").each(function(){
		  	var tbloutDIVwidth = $(this).parent().width();
		  	var tblinnerwidth = $(this).width();
		  	var tblDIVDtblwidthDef =  tblinnerwidth - tbloutDIVwidth;	 			  	
		  	if(tbloutDIVwidth<=tblinnerwidth){ 
				 $(".viewRept_bottom").css({ "padding":"0px"});										 
				 $("."+exportID+" #VcListgridtableID tr td").css({"font-size":"8.3pt", "padding":"3px 2px"});
				 $("."+exportID+" #VcListgridtableID tr td").css({ "text-stroke":"0.4px", "-webkit-text-stroke":"0.4px"});
				 if ($(window).width() > 1152) {
					var reportTitleTmp2 = $(".reportTitle").text(); 		
					if (reportTitleTmp2 == "Analysis Of Classified Accounts By Class (13 Months)"){	
						 $("."+exportID+" #VcListgridtableID").css({ "font-size":"6.4pt"});
						 $("."+exportID+" #VcListgridtableID tr th").css({ "font-size":"6.4pt", "padding":"1px 1px"});
						 $("."+exportID+" #VcListgridtableID tr td").css({"font-size":"6.4pt", "padding":"1px 1px"});
					}											    
				  }  	
				  if(tblDIVDtblwidthDef>=(95.6/100)*tbloutDIVwidth){
					 $("."+exportID+" #VcListgridtableID").css({ "font-size":"4pt"});
					 $("."+exportID+" #VcListgridtableID tr th").css({ "font-size":"4pt", "padding":"1px 1px"});
					 $("."+exportID+" #VcListgridtableID tr td").css({"font-size":"4pt", "padding":"1px 1px"});
				   }else if(tblDIVDtblwidthDef>=(90.6/100)*tbloutDIVwidth && tblDIVDtblwidthDef<=(95.5/100)*tbloutDIVwidth){
					 $("."+exportID+" #VcListgridtableID").css({ "font-size":"4pt"});
					 $("."+exportID+" #VcListgridtableID tr th").css({ "font-size":"4pt", "padding":"2px 1px"});
					 $("."+exportID+" #VcListgridtableID tr td").css({"font-size":"4pt", "padding":"2px 1px"}); 
				   }else if(tblDIVDtblwidthDef>=(85.6/100)*tbloutDIVwidth && tblDIVDtblwidthDef<=(90.5/100)*tbloutDIVwidth){
					 $("."+exportID+" #VcListgridtableID").css({ "font-size":"4pt"});
					 $("."+exportID+" #VcListgridtableID tr th").css({ "font-size":"4pt", "padding":"2px 1px"});
					 $("."+exportID+" #VcListgridtableID tr td").css({"font-size":"4pt", "padding":"2px 1px"}); 
				   }else if(tblDIVDtblwidthDef>=(80.6/100)*tbloutDIVwidth && tblDIVDtblwidthDef<=(85.5/100)*tbloutDIVwidth){
					 $("."+exportID+" #VcListgridtableID").css({ "font-size":"4pt"});
					 $("."+exportID+" #VcListgridtableID tr th").css({ "font-size":"4pt", "padding":"2px 1px"});
					 $("."+exportID+" #VcListgridtableID tr td").css({"font-size":"4pt", "padding":"2px 1px"}); 
				   }else if(tblDIVDtblwidthDef>=(75.6/100)*tbloutDIVwidth && tblDIVDtblwidthDef<=(80.5/100)*tbloutDIVwidth){
					 $("."+exportID+" #VcListgridtableID").css({ "font-size":"4pt"});
					 $("."+exportID+" #VcListgridtableID tr th").css({ "font-size":"4pt", "padding":"2px 1px"});
					 $("."+exportID+" #VcListgridtableID tr td").css({"font-size":"4pt", "padding":"2px 1px"});
				   }else if(tblDIVDtblwidthDef>=(70.6/100)*tbloutDIVwidth && tblDIVDtblwidthDef<=(75.5/100)*tbloutDIVwidth){
					 $("."+exportID+" #VcListgridtableID").css({ "font-size":"4pt"});
					 $("."+exportID+" #VcListgridtableID tr th").css({ "font-size":"4pt", "padding":"2px 1px"});
					 $("."+exportID+" #VcListgridtableID tr td").css({"font-size":"4pt", "padding":"2px 1px"});
				   }else if(tblDIVDtblwidthDef>=(65.6/100)*tbloutDIVwidth && tblDIVDtblwidthDef<=(70.5/100)*tbloutDIVwidth){
					 $("."+exportID+" #VcListgridtableID").css({ "font-size":"4pt"});
					 $("."+exportID+" #VcListgridtableID tr th").css({ "font-size":"4pt", "padding":"2px 1px"});
					 $("."+exportID+" #VcListgridtableID tr td").css({"font-size":"4pt", "padding":"2px 1px"});
				   }else if(tblDIVDtblwidthDef>=(60.6/100)*tbloutDIVwidth && tblDIVDtblwidthDef<=(65.5/100)*tbloutDIVwidth){
					 $("."+exportID+" #VcListgridtableID").css({ "font-size":"4.2pt"});
					 $("."+exportID+" #VcListgridtableID tr th").css({ "font-size":"4.2pt", "padding":"2px 1px"});
					 $("."+exportID+" #VcListgridtableID tr td").css({"font-size":"4.2pt", "padding":"2px 1px"});
				   }else if(tblDIVDtblwidthDef>=(55.6/100)*tbloutDIVwidth && tblDIVDtblwidthDef<=(60.5/100)*tbloutDIVwidth){
					 $("."+exportID+" #VcListgridtableID").css({ "font-size":"4.4pt"});
					 $("."+exportID+" #VcListgridtableID tr th").css({ "font-size":"4.4pt", "padding":"2px 1px"});
					 $("."+exportID+" #VcListgridtableID tr td").css({"font-size":"4.4pt", "padding":"2px 1px"});
				   }else if(tblDIVDtblwidthDef>=(50.6/100)*tbloutDIVwidth && tblDIVDtblwidthDef<=(55.5/100)*tbloutDIVwidth){
					 $("."+exportID+" #VcListgridtableID").css({ "font-size":"4.6pt"});
					 $("."+exportID+" #VcListgridtableID tr th").css({ "font-size":"4.6pt", "padding":"2px 1px"});
					 $("."+exportID+" #VcListgridtableID tr td").css({"font-size":"4.6pt", "padding":"2px 1px"});
				   }else if(tblDIVDtblwidthDef>=(45.6/100)*tbloutDIVwidth && tblDIVDtblwidthDef<=(50.5/100)*tbloutDIVwidth){
					 $("."+exportID+" #VcListgridtableID").css({ "font-size":"4.8pt"});
					 $("."+exportID+" #VcListgridtableID tr th").css({ "font-size":"4.8pt"});
					 $("."+exportID+" #VcListgridtableID tr td").css({"font-size":"4.8pt"});
					}else if(tblDIVDtblwidthDef>=(40.6/100)*tbloutDIVwidth && tblDIVDtblwidthDef<=(45.5/100)*tbloutDIVwidth){
					 $("."+exportID+" #VcListgridtableID").css({ "font-size":"5pt"});
					 $("."+exportID+" #VcListgridtableID tr th").css({ "font-size":"5pt"});
					 $("."+exportID+" #VcListgridtableID tr td").css({"font-size":"5pt"});
					}else if(tblDIVDtblwidthDef>=(35.6/100)*tbloutDIVwidth && tblDIVDtblwidthDef<=(40.5/100)*tbloutDIVwidth){
					 $("."+exportID+" #VcListgridtableID").css({ "font-size":"5.2pt"});
					 $("."+exportID+" #VcListgridtableID tr th").css({ "font-size":"5.2pt"});
					 $("."+exportID+" #VcListgridtableID tr td").css({"font-size":"5.2pt"});
					}else if(tblDIVDtblwidthDef>=(30.6/100)*tbloutDIVwidth && tblDIVDtblwidthDef<=(35.5/100)*tbloutDIVwidth){
					 $("."+exportID+" #VcListgridtableID").css({ "font-size":"5.4pt"});
					 $("."+exportID+" #VcListgridtableID tr th").css({ "font-size":"5.4pt"});
					 $("."+exportID+" #VcListgridtableID tr td").css({"font-size":"5.4pt"});
					}else if(tblDIVDtblwidthDef>=(25.6/100)*tbloutDIVwidth && tblDIVDtblwidthDef<=(30.5/100)*tbloutDIVwidth){
					 $("."+exportID+" #VcListgridtableID").css({ "font-size":"5.8pt"});
					 $("."+exportID+" #VcListgridtableID tr th").css({ "font-size":"5.8pt"});
					 $("."+exportID+" #VcListgridtableID tr td").css({"font-size":"5.8pt"});
				   }else if(tblDIVDtblwidthDef>=(20.6/100)*tbloutDIVwidth && tblDIVDtblwidthDef<=(25.5/100)*tbloutDIVwidth){
					 $("."+exportID+" #VcListgridtableID").css({ "font-size":"6pt"});
					 $("."+exportID+" #VcListgridtableID tr th").css({ "font-size":"6pt"});
					 $("."+exportID+" #VcListgridtableID tr td").css({"font-size":"6pt"});
				   }else if(tblDIVDtblwidthDef>=(15.6/100)*tbloutDIVwidth && tblDIVDtblwidthDef<=(20.5/100)*tbloutDIVwidth){
					 $("."+exportID+" #VcListgridtableID").css({ "font-size":"6.2pt"});
					 $("."+exportID+" #VcListgridtableID tr th").css({ "font-size":"6.2pt"});
					 $("."+exportID+" #VcListgridtableID tr td").css({"font-size":"6.2pt"});
				   }else if(tblDIVDtblwidthDef>=(10.6/100)*tbloutDIVwidth && tblDIVDtblwidthDef<=(15.5/100)*tbloutDIVwidth){
					 $("."+exportID+" #VcListgridtableID").css({ "font-size":"6.4pt"});
					 $("."+exportID+" #VcListgridtableID tr th").css({ "font-size":"6.4pt"});
					 $("."+exportID+" #VcListgridtableID tr td").css({"font-size":"6.4pt"});
				   }else if(tblDIVDtblwidthDef>=(5.6/100)*tbloutDIVwidth && tblDIVDtblwidthDef<=(10.5/100)*tbloutDIVwidth){
				    $("."+exportID+" #VcListgridtableID").css({ "font-size":"6.6pt"});
					 $("."+exportID+" #VcListgridtableID tr th").css({ "font-size":"6.6pt"});
					 $("."+exportID+" #VcListgridtableID tr td").css({"font-size":"6.6pt"});
				   }else if(tblDIVDtblwidthDef>=(1/100)*tbloutDIVwidth && tblDIVDtblwidthDef<=(5.5/100)*tbloutDIVwidth){
				     $("."+exportID+" #VcListgridtableID").css({ "font-size":"6.8pt"});
					 $("."+exportID+" #VcListgridtableID tr th").css({ "font-size":"6.8pt"});
					 $("."+exportID+" #VcListgridtableID tr td").css({"font-size":"6.8pt"});
				   }									      
				 $('.dPanelRight').css({"height":"auto"});									  
			 }	 //End tbloutDIVwidth<=tblinnerwidth		 		 		 				 													 
		 });  //for each table in Container					 
		$("."+exportID+" #VcListgridtableID").css({"width":"100%"});	 			 		
	} 
	$('body').css({"overflow":"visible"});	
	}


/* Whole Page PDF Export */

function SVGtoCanvasFun() {
	if ($('#gridAreaHold svg').length > 0){	
	$("#gridAreaHold svg").each(function(){
		var chartContainer = $(this).parent().get(0)
		var chartDoc = chartContainer.ownerDocument;
		var img = chartDoc.createElement('img');
		dataImageIds.push(chartContainer.id);
		img.src = getImgDataNew(chartContainer);  								  
	});
	} 
}
function getImgDataNew(chartContainer) {
    var chartArea = chartContainer.getElementsByTagName('svg')[0].parentNode;	   
    var svg = chartArea.innerHTML;
    	svg = svg.replace(/>\s+/g, ">").replace(/\s+</g, "<");
    var chartDoc = chartContainer.ownerDocument;
    var canvas = chartDoc.createElement('canvas');
    canvas.setAttribute('width', (chartArea.offsetWidth * 5));
    canvas.setAttribute('height', (chartArea.offsetHeight * 5));        
    canvas.setAttribute(
        'style',
        'position: absolute; ' +
        'top: ' + (-chartArea.offsetHeight * 2) + 'px;' +
        'left: ' + (-chartArea.offsetWidth * 2) + 'px;'); 
    canvg(canvas, svg);
	var imgData1 = canvas.toDataURL('image/png');
	$("<img src='"+imgData1+"' id='SVGimgID' alt='' style='display:block;' />" ).insertBefore(chartContainer);    
return imgData1;   	 
}

function GetWholePagePrintFun(){
	showProgressBar();
	$(".grid-stack-item").each(function(){
		var thisTop = $(this).position().top;
		var thisLeft = $(this).position().left;
		$(this).css({"top":thisTop, "left": thisLeft});
	});
	SVGtoCanvasFun();
//	mainParentNode = $('#gridAreaHold').parent().parent().get(0)
		//fnAligneDataTableBeforeCaptureNew($("#gridArea"));
		//$('#gridArea').height(500);
		//$('#gridArea').width(1000);
		fnAligneDataTableBeforeCaptureNew("gridAreaHold");
		html2canvas($('#gridAreaHold'), {
			onrendered: function (canvas) {
				dataIMG = canvas.toDataURL("image/png");
				dataImage.push(dataIMG);
				fnExportToPDF(dataImage,canvas.width,canvas.height);
				dataImage = [];
				dataIMG ="";
				document.getElementById('hiddenGetPrevHeightND1').value = "";								 	
				document.getElementById('hiddenGetPrevHeightND2').value = "";								 	
				document.getElementById('hiddenGetPagePrint').value = "";	 
			} 			   
		}); 
		$(".grid-stack-item").removeAttr("style");
}
function fnAligneDataTableBeforeCaptureNew(exportID){
	//$("#gridAreaHold").css({"overflow":"visible","min-height":"400px","height":"auto","border":"none" });				  
	//$(".dPanelBottom").css({ "margin-top":"0px"});
	if($("#gridArea svg").length > 0 ){
		$("#gridArea svg").each(function(){
			$("#gridArea img").css({ "display":"inline-block"});
			var svgParentId = $(this).parent().get(0).id
			document.getElementById(svgParentId).style.display = 'none'; 													 
	 	});
    }	
	// Table Data Align before capture the image 
 	 if($(".gridArea table").length > 0 ){ 
		 if($(".gridArea #reptTableDashboardID_wrapper").length > 0 ){
			  $(".gridArea #reptTableDashboardID").dataTable().fnDestroy();
		  }
		  $(".gridArea .dashboardTable").css({"border":"none"});							 
		  $(".gridArea .dashboardTable table").css({ "border-collapse":"separate"});
		  $(".gridArea .dashboardTable table tr th").css({"position":"relative","z-index":"99999"});	
		  					 
		  $(".gridArea table").each(function(){
		  	var tbloutDIVwidth = $(this).parent().width();
		  	var tblinnerwidth = $(this).width();
		  	var tblDIVDtblwidthDef =  tblinnerwidth - tbloutDIVwidth;	 			  	
		  	if(tbloutDIVwidth<=tblinnerwidth){ 
				 									  
			 }	// End tbloutDIVwidth<=tblinnerwidth		 		 		 				 													 
		 }); // for each table in Container					 
 	$(".gridArea .dashboardTable table").css({"width":"100%"});	  			 		
 }
 //$('body').css({"overflow":"visible"});	
}
function fnExportToPDF(allChartImagList,imgWidth,imgHeight){
	var JSON0 = "";
	var JSON1 = "";
	var JSON2 = "";
	var JSON3 = "";
	var JSON4 = "";
/* 	if (getDataImage[0] !="" && getDataImage[0] !="undefined" && getDataImage[0] !=null ){JSON0=getDataImage[0];}
	if (getDataImage[1] !="" && getDataImage[1] !="undefined" && getDataImage[1] !=null ){JSON1=getDataImage[1];}
	if (getDataImage[2] !="" && getDataImage[2] !="undefined" && getDataImage[2] !=null ){JSON2=getDataImage[2];}
	if (getDataImage[3] !="" && getDataImage[3] !="undefined" && getDataImage[3] !=null ){JSON3=getDataImage[3];}
	if (getDataImage[4] !="" && getDataImage[4] !="undefined" && getDataImage[4] !=null ){JSON4=getDataImage[4];}
 */
	//var reportTitleTemp = "WHolePagePDF";
 	var reportTitleTemp = $('#htxtReportTitle').val();
 	var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
	repData =  {chartImgList: allChartImagList,reportTitle : reportTitleTemp, pdfWidth:imgWidth, pdfHeight:imgHeight,csrfPreventionSalt:saltToken}; 
	 if(ajx_req1){
		  	ajx_req1.abort();
	   	}
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1=$.ajax({ 
			url: 'SelfBIReportsExportTodPdf.html?',
		 	type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		 	//data: {JSONKey0: JSON0,JSONKey1 : JSON1,JSONKey2 : JSON2,JSONKey3 : JSON3,JSONKey4 : JSON4,orientation : 'P',imageWidth : imgWidth,imageHeight : imgHeight, reportTitle:reportTitleTemp},
		 	data:repData,
		 	success: function (data, textStatus ){
		 		hideProgressBar();
		 		dataImage = [];
		        var fileName = reportTitleTemp+".pdf";
		 		var reportTitleTmp = encodeURIComponent(fileName);
			 	var myWindow =("ExportXlsServlet?fileType=.pdf&fileName="+reportTitleTmp+"")
			        myWindow = window.open(myWindow);
					 setTimeout(function(){
							 $("#gridAreaHold > div").each(function(index){
								 var exportID =$(this).attr('class');
								 if($('.'+exportID+'')){
									 if($("."+exportID+" img").length > 0 ){
										$("."+exportID+" .reportContentArea img").remove();
									 }
									 $("."+exportID+" .reportContentArea span").show();
									 //fnAlignDefault(exportID);
								 }
							 });
					 },1000);
		    },
		    error: function (XMLHttpRequest, textStatus, errorThrown) {
		    	hideProgressBar();
		   	 	setTimeout(function(){	
					 document.getElementById('textimgloading').value ="0";
						 $("#gridAreaHold > div").each(function(index){
							 var exportID =$(this).attr('class');
							 if($('.'+exportID+'')){
								 if($("."+exportID+" img").length > 0 ){
									 $("."+exportID+" .reportContentArea img").remove();
									 //fnAlignDefault(exportID);
								 }
							 }
						 });
						 if(document.getElementById('textimgloading').value == '0'){						 	 				 
						 	document.getElementById('dialog').style.display = 'none';
			 				 document.getElementById('dialog_overlay').style.display = 'none';
			 			 	document.getElementById('dialog_overlay').style.opacity = '0.3';
						 }
			 		},1000);
			     $.msgBox({
						title:"<message:message code='error' javaScriptEscape='true' />",
					    content:"<message:message code='alertUnabletoperformtherequestedoperationpleasetryagainlater' javaScriptEscape='true' />",
					    type:"error"
				});
		   }  								 
	}); 
}

function comboCIdFocusOutEventHandlerForPR50(event, comboInput){
	var comboId = comboInput.id.split("_")[1];
	var post =$(comboInput).attr('data-position');
	var promptLogic= $('#'+comboId).attr('data-promptlogic');
	textInputValue = $('#'+comboId).val();
	if(textInputValue != null && textInputValue.length >=4){
		prevValue= textInputValue;
		var field1 = textInputValue;
		var data={node:{data:{promptid:comboId,field1:field1}}};
		treePromptClickHandler(event,data,comboId,post);
	}else{
		chkEnableOk();
		var promptLogic= $('#'+comboId).attr('data-promptlogic');
		cascadePromptDataPopulation(comboId,post);
	}
}
function comboCIdFocusOutEventHandler(event, comboInput){

	var comboId = $(comboInput).attr('id');
	var post =$(comboInput).attr('data-promtorder');
	var promptLogic= $('#'+comboId).attr('data-promptlogic');
		textInputValue = $('#'+comboId).val();
		
	if(textInputValue != null && textInputValue.length >0){
		prevValue= textInputValue;
		var field1 = textInputValue;
		var data={node:{data:{promptid:comboId,field1:field1}}};
		treePromptClickHandler(event,data,comboId,post);
	}else{
		chkEnableOk();
		cascadePromptDataPopulation(comboId,post);
	}
	var widh=$(".custom-combobox input").width() + $(".custom-combobox a").width();
		$(".ui-autocomplete").width(widh+8);
}

function chkEnableOk(){
	for (var loopcount in prompts){
		if("TREE"==prompts[loopcount].promptType){
			if($("#"+prompts[loopcount].promptId).fancytree("getActiveNode")== null ||$("#"+prompts[loopcount].promptId).fancytree("getActiveNode")== ""){
				$('#ok').addClass('disabled');
				$('#ok').attr('disabled', true);
				return;
			}
		}else if("COMBO" == prompts[loopcount].promptType){
			if($("."+prompts[loopcount].promptId+"_"+loopcount).val()== null ||$("."+prompts[loopcount].promptId+"_"+loopcount).val()== "" || $("."+prompts[loopcount].promptId+"_"+loopcount).val()== "-1" ){
				$('#ok').addClass('disabled');
				$('#ok').attr('disabled', true);
				return;
			}
		}else if("RANGE" == prompts[loopcount].promptType){
			if($("#textBoxFrom"+prompts[loopcount].promptId).val()== null ||$("#textBoxFrom"+prompts[loopcount].promptId).val()== ""){
				$('#ok').addClass('disabled');
				$('#ok').attr('disabled', true);
				return;
			}
			if($("#textBoxTo"+prompts[loopcount].promptId).val()== null ||$("#textBoxTo"+prompts[loopcount].promptId).val()== ""){
				$('#ok').addClass('disabled');
				$('#ok').attr('disabled', true);
				return;
			}
		}else if("TEXT"==prompts[loopcount].promptType){
			if($("#"+prompts[loopcount].promptId).val()== null ||$("#"+prompts[loopcount].promptId).val()== ""){
				$('#ok').addClass('disabled');
				$('#ok').attr('disabled', true);
				return;
			}
		}else if("UNTEXT"==prompts[loopcount].promptType){
			if($("#"+prompts[loopcount].promptId).val()== null ||$("#"+prompts[loopcount].promptId).val()== ""){
				$('#ok').addClass('disabled');
				$('#ok').attr('disabled', true);
				return;
			}
		}
	}
	if($('#rept_bottom > #rept_bottom_left').length > 0 || $('#rept_bottom > #rept_bottom_right').length > 0 ){
		$('#ok').removeClass('disabled');
		$('#ok').removeAttr('disabled');
	}else{
		$('#lightcontentQueryPropmtPop').css('width','50%');
		$('#lightcontentQueryPropmtPop').css('left','25%');
		$('#rept_bottom_right').css('width','97%'); 
	}
	
}
function treePromptClickHandler(event,data,checkData,post){
 	var treeObj = true;
 	try {
 	   data.node.hasChildren();
 	}catch(err) {
 	    treeObj = false;
 	} 
 	if(treeObj  && data.node.hasChildren() == true){
		var field1 = data.node.data.field1;
		var tempVal=field1.split("-");
		var countryLeBook= tempVal[1]+"-"+tempVal[2];
		var queryString='';
			queryString=queryString+'&countryId='+countryLeBook;
			
			 if(ajx_req2){
				  	ajx_req2.abort();
			   	}
			    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req2== $.ajax({ 
				url: 'BusinessPromptData.html?'+queryString,
	 		 	type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	 		 	async:false,
	 		 	data: {countryId:countryLeBook},
	 		 	beforeSend:function(){
	 	 		 	showProgressBar();
	 	 		},complete:function(){
	 	 	 		hideProgressBar();
	 	 	 	},success: function(output1) {
		  		   if(output1!="" && output1!="0"){
			  		  if(stringHasValue(output1.trim())){
				  		 if($('#PR083').attr('data-promptstring') == "Day"){
				  		 	var val=output1.trim();
				  			var length =$("select#PR083").find("[value='" + val + "']").length;
				  				if(length > 0){
				  					$("#input_PR083").val(output1.trim());
				  					$("select#PR083").find("[value='" + val + "']").attr('selected', true);
				  				}
				  			}
			  			}
		  			}
	 		 	}
 	    }); 
    } 
 	//Below script is only for NIC Bank
    if(treeObj  && data.node.hasChildren() == false){
		if($('#input_PR084')){
			$('#input_PR084').removeAttr('disabled');
			$('#button_PR084').removeClass("disabled");
		}
 	}else{
		if($('#input_PR084')){
			var comboEl = "PR084";
       		$(function() {
           		$('#PR084').removeAttr('selected');
				$("#PR084 > option:eq(1)").attr('selected',true);
       		});
	       	if($('#rept_popup > #promptForm > #rept_bottom > #rept_bottom_left').length > 0){
				if(data.node.getLevel !== undefined){
	       			if(data.node.getLevel() =="1" || data.node.getLevel() == 1){
	    				$('#input_PR084').attr("disabled","disabled");
	    				$('#button_PR084').addClass("disabled");
	       			}else{
	    				$('#input_PR084').removeAttr('disabled');
	    				$('#button_PR084').removeClass("disabled");
					}
				}
	       	}
		}
 	}
 	var promptsTemp = "";
 	var dblPromptID1 = "";
 	var dblPromptID2 = "";

 	chkEnableOk();
	/*Cascade Prompt -  Start*/
 	if(!stringHasValue(checkData)){
		  var node = $("#tree").fancytree("getActiveNode");
		  if(stringHasValue(node) && stringHasValue(data)){
			  checkData=data.node.data.promptid;
		  }
	}
	cascadePromptDataPopulation(checkData,post);
  	/* Cascade Prompt -  End*/
  	
  	
 	promptsTemp = getDependentPrompts(data.node.data.promptid);
 	for(var i=0;i<promptsTemp.length;i++){
 		if(promptsTemp[i].promptId=='PR050'){
 			if($('#textInputTCmb').val().length >=4){
 				var field1 = data.node.data.field1 +"!|#"+ $('#textInputTCmb').val();
 				pr050TextInputHandler(promptsTemp[i],field1);
 			}
 		}else if(promptsTemp[i].promptType=='COMBO'){ 		
 			 if(promptsTemp[i].dependentPromptId != null && promptsTemp[i].dependentPromptId !="" && promptsTemp[i].dependentPromptId !="undefined"){
 				if(promptsTemp[i].dependentPromptId.indexOf(",") >= 0){ 
 					 var dptPromptIDArray = promptsTemp[i].dependentPromptId.split(',');
 					  for(var j = 0; j < dptPromptIDArray.length; j++) {
 						 dptPromptIDArray[j] = dptPromptIDArray[j].replace(/^\s*/, "").replace(/\s*$/, "");
 						 if(dptPromptIDArray[j] != null && dptPromptIDArray[j] !="" && dptPromptIDArray[j] !="undefined"){ 
 							 if(j == 0){
 								 dblPromptID1 = dptPromptIDArray[j];
 							 }else if(j == 1){
 								 dblPromptID2 = dptPromptIDArray[j];
 							 }
 						}	 
 					 } 
 				 }
 			} 
	 		if(dblPromptID1 != null && dblPromptID1 !="" && dblPromptID1 !="undefined"){
	 			var dblPromptValue1 = "";
	 			var dblPromptValue2 = "";
	 				dblPromptValue1 = $("#promptForm > #rept_bottom > #rept_bottom_right > .reptPromtRow > #bx2 input#input_"+dblPromptID1+"").val();
	 				dblPromptValue2 = $("#promptForm > #rept_bottom > #rept_bottom_right > .reptPromtRow > #bx2 input#input_"+dblPromptID2+"").val();
	 				 if(ajx_req2){
	 				  	ajx_req2.abort();
	 			   	}
	 			    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req2= $.ajax({ 
	 					url: 'ComboPromptData.html',
			 		 	type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
			 		 	async:false,
			 		 	data: {promptId: promptsTemp[i].promptId, promptScript: promptsTemp[i].promptScript, field1:dblPromptValue1, field2:dblPromptValue2},
			 		 	beforeSend:function(){
				 		 	showProgressBar();
				 		},complete:function(){
					 		hideProgressBar();
					 	},success: function(output1) {
				  			if(output1!="" && output1!="0"){
	 				  			sessionStorage.setItem("popup",output1);
				  				$("#"+promptsTemp[i].promptId+"").empty();		 
				  			 	$("#"+promptsTemp[i].promptId+"").append(output1);
				  			 	$("#"+promptsTemp[i].promptId+">option:eq(0)").attr('selected', true);
				  			 	$("#"+promptsTemp[i].promptId+"").removeAttr("disabled");
				  			 	$("#input_"+promptsTemp[i].promptId+"").removeAttr("disabled");
				  			 	$("#input_"+promptsTemp[i].promptId+"").val($("#"+promptsTemp[i].promptId+">option:eq(0)").text());
				  			 	$("#button_"+promptsTemp[i].promptId+"").removeAttr("disabled");
				  			 	$("#button_"+promptsTemp[i].promptId+"").removeClass("ui-button-disabled ui-state-disabled");
				  			 	$("#button_"+promptsTemp[i].promptId+"").removeClass("disabled");
	 				  		 }
	 			 		}
	 		 		});
	 		}else{
	 			 if(ajx_req2){
	 			  	ajx_req2.abort();
	 		   	}
	 		    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req2= $.ajax({ 
	 				url: 'ComboPromptData.html',
		 		 	type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		 		 	async:false,
		 		 	data: { promptId: promptsTemp[i].promptId, promptScript: promptsTemp[i].promptScript, field1:data.node.data.field1},
		 		 	beforeSend:function(){
			 		 	showProgressBar();
			 		},complete:function(){
				 		hideProgressBar();
				 	},success: function(output1) {
			  			if(output1!="" && output1!="0"){
			  				sessionStorage.setItem("popup",output1);
			  				$("#"+promptsTemp[i].promptId+"").empty();		 
			  			 	$("#"+promptsTemp[i].promptId+"").append(output1);
			  			 	$("#"+promptsTemp[i].promptId+">option:eq(0)").attr('selected', true);
			  			 	$("#"+promptsTemp[i].promptId+"").removeAttr("disabled");
			  			 	$("#input_"+promptsTemp[i].promptId+"").removeAttr("disabled");
			  			 	$("#input_"+promptsTemp[i].promptId+"").val($("#"+promptsTemp[i].promptId+">option:eq(0)").text());
			  			 	$("#button_"+promptsTemp[i].promptId+"").removeAttr("disabled");
			  			 	$("#button_"+promptsTemp[i].promptId+"").removeClass("ui-button-disabled ui-state-disabled");
			  			 	$("#button_"+promptsTemp[i].promptId+"").removeClass("disabled");
			  			}
		 		    }
	 		 	}); 
	 		}
 		}else{
 			if(promptsTemp[i].promptType=="RANGE"){
 				$('#textBoxFrom'+promptsTemp[i].promptId).removeAttr('disabled');
 				$('#textBoxTo'+promptsTemp[i].promptId).removeAttr('disabled');
 			}else{
 				$('#'+promptsTemp[i].promptId).removeAttr('disabled');
 			}	
 		}	
   	}
 }
function getDependentPrompts(promptId){
	var dependentPromptsTmp = new Array();  
	for(loopCount in prompts){
		if(prompts[loopCount].dependentPromptId != null && prompts[loopCount].dependentPromptId !="" && prompts[loopCount].dependentPromptId !="undefined"){
			if(prompts[loopCount].dependentPromptId.indexOf(",") >= 0){ 
				 var PromptIDArray = prompts[loopCount].dependentPromptId.split(',');
				 for(var i = 0; i < PromptIDArray.length; i++) {
					 PromptIDArray[i] = PromptIDArray[i].replace(/^\s*/, "").replace(/\s*$/, "");
					 if(PromptIDArray[i]==promptId){ 
						 dependentPromptsTmp.push(prompts[loopCount]);
					 }	 
				 }
			 }else if(prompts[loopCount].dependentPromptId==promptId){
				dependentPromptsTmp.push(prompts[loopCount]);
			}
		}
	}
	return dependentPromptsTmp;
}
function cascadePromptDataPopulation(currentId,currentPosition){
	/*Cascade Prompt -  Start*/
	var cascadePrompt = document.getElementById('cascadePrompt').value;
	 	if(cascadePrompt==true|| cascadePrompt=="true"){
	 		   var currentPosition =currentPosition;
	 		   var currentId =currentId;
	 	       var promptsLength = $('#cascadePrompt').attr('data-promptsize');
	 		   var reportId= $('#cascadePrompt').attr('data-reportID');
	 		   cascadepromptID=[];
			   cascadepromptVal=[];
			   cascadepromptStatus=[];
			   cascadepromptScript=[];
			   cascadepromptSortOrder=[];
			   cascadepromptPlaceOrder=[];
			   var promptOrder = parseInt("0");
			   
			   if($('.popupTreeArea').length>0){
				   var treePromptId	= $(".popupTreeArea > div:last-child").attr('id');  
			       var treeNode = $("#"+treePromptId).fancytree("getActiveNode");
			       if(stringHasValue(treeNode)){
				       cascadepromptID.push(treePromptId);
				       cascadepromptVal.push(treeNode.data.field1);
				       cascadepromptStatus.push(treeNode.data.promptcascade);
				       cascadepromptScript.push(treeNode.data.promptscript);
				       cascadepromptSortOrder.push(treeNode.data.promptsortorder);
			  		   cascadepromptPlaceOrder.push(treeNode.data.promptorder);
				       promptsLength =promptsLength-1;
			       }else{
			    	  cascadepromptID.push("");
				       cascadepromptVal.push("");
				       cascadepromptStatus.push("");
				       cascadepromptScript.push("");
				       cascadepromptSortOrder.push("");
			  		   cascadepromptPlaceOrder.push("");
			       }
			   }
			   var noOfprompts = $("#rept_bottom_right .reptPromtRow").length;
			   
			   pIDs=[];
			   pIDCls=[];
				   $(".reptPromtRow select").each(function(i){ //get prompt positions
				  		var dataAttr = $(this).attr("id");
				  			cascadepromptID.push(dataAttr);
				 		var dataAttrVal = $(this).val();
				 			cascadepromptVal.push(dataAttrVal);
				 		var dataAttrOrder = $(this).attr("data-promptsortorder");
				 			cascadepromptSortOrder.push(dataAttrOrder);
				 		var dataAttrStat = $(this).attr("data-promptcascade");
				  			cascadepromptStatus.push(dataAttrStat);
				  			if($('.popupTreeArea').length>0){
							  	promptOrder =parseInt(i)+2;
				  			}else{
							  	promptOrder =parseInt(i)+1;
				  			}
				  			cascadepromptPlaceOrder.push(promptOrder);
					 	var dataAttrScr = $(this).attr("data-promptscript");
						    cascadepromptScript.push(dataAttrScr);
						    if(dataAttrStat ==true || dataAttrStat =="true"){
						    	pIDs.push(dataAttr);
						    	pIDCls.push($(this).attr("class"));
						    }
					});
				   if(ajx_req1){
					  	ajx_req1.abort();
				   	}
				    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req2= $.ajax({ 
						url: 'CascadePromptData.html',
			 		 	type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
			 		 	async:false,
			 		 	data: { currentPosition:currentPosition, currentId:currentId, promptsLength: promptsLength, reportId:reportId,cascadepromptPlaceOrder:cascadepromptPlaceOrder, cascadepromptSortOrder:cascadepromptSortOrder, cascadepromptScript: cascadepromptScript, cascadepromptStatus: cascadepromptStatus, cascadepromptID: cascadepromptID ,cascadepromptVal:cascadepromptVal},
			 		 	beforeSend:function(){
				 		 	showProgressBar();
				 		},complete:function(){
					 		hideProgressBar();
					 	},success: function(output1, status, xhr) {
				  			if(output1!="" && output1!="0" && output1.trim()!=""){
				  				var el = document.createElement( 'div' );
				  					el.innerHTML = output1;
				  				var datalength=	$(el).find("div").length;
				  				for(var h=0;h<datalength;h++){
				  					var divId=$(el).find("div:eq("+h+")").attr('id');
				  					var cls=$('#'+divId).attr('class');
				  					var prId= divId;	
						  			var prCls=cls;
							  		$("#"+divId+"").empty();		 
					  			 	$("#"+divId+"").append($(el).find("div#"+divId+"").html());
					  			 	$("#"+divId+">option:eq(0)").attr('selected', true);
					  			 	$("#"+divId+"").removeAttr("disabled");
					  			 	$("#"+divId+"").trigger("liszt:updated");
				  				}
					  		 }
				 		},error: function (response, status, xhr) {
					    		$.msgBox({
									title:msgTitle,
								    content:"Report Prompts - Procedure Issue.",
								    type:"error",
								    afterClose: function() { hideProgressBar(); }
								});
				 		}
			 		}); 
				   return;
	 		}    
	  	 /* Cascade Prompt -  End*/ 	
}
function fnOkClick(){
	//alert("cancel 1");
	//document.getElementById('hidtxtReporttypeXBRL').value ="";
	data= {};
	reportData={};  
	debugger;
	for (loopcount=0;loopcount<prompts.length;loopcount++){
		var loopCountTemp = parseInt(loopcount)+1;
		if("TREE"==prompts[loopcount].promptType){
			var node = $("#"+prompts[loopcount].promptId).fancytree("getActiveNode");
			var promptString = $("#"+prompts[loopcount].promptId).data('promptstring');
			var promptPosition = $("#"+prompts[loopcount].promptId).data('promptposition');
			if(node != null ||node!= ""){
				reportData["promptId"+loopCountTemp+""]= node.data.promptid;
				reportData["promptType"+loopCountTemp+""]= prompts[loopcount].promptType;
				reportData["promptString"+loopCountTemp+""]= promptString;
				reportData["promptPosition"+loopCountTemp+""]= promptPosition;
				reportData['promptId'+loopCountTemp+'.selectedValue1.field1']=node.data.field1;
				reportData['promptId'+loopCountTemp+'.selectedValue1.field2']=node.title;
			}
		}else if("COMBO" == prompts[loopcount].promptType){
			value = $("."+prompts[loopcount].promptId+"_"+loopcount).val();
			var promptString = $("."+prompts[loopcount].promptId+"_"+loopcount).data('promptstring');
			var promptPosition = $("."+prompts[loopcount].promptId+"_"+loopcount).data('promptposition');
			if(value!= null ||value != "" || value != "-1" ){
				reportData["promptId"+loopCountTemp+""]= prompts[loopcount].promptId;
				reportData["promptType"+loopCountTemp+""]= prompts[loopcount].promptType;
				reportData["promptString"+loopCountTemp+""]= promptString;
				reportData["promptPosition"+loopCountTemp+""]= promptPosition;
				reportData['promptId'+loopCountTemp+'.selectedValue1.field1']= value;
				reportData['promptId'+loopCountTemp+'.selectedValue1.field2']=$("."+prompts[loopcount].promptId+"_"+loopcount+" option:selected").text();
			 }
		}else if("RANGE" == prompts[loopcount].promptType){
			textBoxFrom = $(".textBoxFrom"+prompts[loopcount].promptId+"_"+loopcount).val();
			textBoxTo = $(".textBoxTo"+prompts[loopcount].promptId+"_"+loopcount).val();
			
			var promptString = $(".textBoxFrom"+prompts[loopcount].promptId+"_"+loopcount).data('promptstring');
			var promptPosition = $(".textBoxFrom"+prompts[loopcount].promptId+"_"+loopcount).data('promptposition');
			
			reportData["promptId"+loopCountTemp+""]= prompts[loopcount].promptId;
			reportData["promptType"+loopCountTemp+""]= prompts[loopcount].promptType;
			reportData["promptString"+loopCountTemp+""]= promptString;
			reportData["promptPosition"+loopCountTemp+""]= promptPosition;
			if(textBoxFrom != null ||textBoxFrom != ""){
				reportData['promptId'+loopCountTemp+'.selectedValue1.field1']= textBoxFrom;
				reportData['promptId'+loopCountTemp+'.selectedValue1.field2']=textBoxFrom;	
			}
			if(textBoxTo != null ||textBoxTo != ""){
				reportData['promptId'+loopCountTemp+'.selectedValue2.field1']= textBoxTo;
				reportData['promptId'+loopCountTemp+'.selectedValue2.field2']=textBoxTo;
			}
		}else if("TEXT" ==prompts[loopcount].promptType){
			reportData["promptType"+loopCountTemp+""]= prompts[loopcount].promptType;

			textBoxValue = $("."+prompts[loopcount].promptId+"_"+loopcount).val();
			var promptString = $("."+prompts[loopcount].promptId+"_"+loopcount).data('promptstring');
			var promptPosition = $("."+prompts[loopcount].promptId+"_"+loopcount).data('promptposition');
			
			if(textBoxValue != null ||textBoxValue != ""){
				reportData["promptId"+loopCountTemp+""]= prompts[loopcount].promptId;
				reportData["promptString"+loopCountTemp+""]= promptString;
				reportData["promptPosition"+loopCountTemp+""]= promptPosition;
				reportData['promptId'+loopCountTemp+'.selectedValue1.field1']= textBoxValue;
				reportData['promptId'+loopCountTemp+'.selectedValue1.field2']=textBoxValue;
			}
		}else if("LABEL"){
			reportData["promptType"+loopCountTemp+""]= prompts[loopcount].promptType;
			
			textBoxValue = $("."+prompts[loopcount].promptId+"_"+loopcount).val();
			var promptString = $("."+prompts[loopcount].promptId+"_"+loopcount).data('promptstring');
			var promptPosition = $("."+prompts[loopcount].promptId+"_"+loopcount).data('promptposition');
			
			if(textBoxValue != null ||textBoxValue != ""){
				reportData["promptId"+loopCountTemp+""]= prompts[loopcount].promptId;
				reportData["promptString"+loopCountTemp+""]= promptString;
				reportData["promptPosition"+loopCountTemp+""]= promptPosition;
				reportData['promptId'+loopCountTemp+'.selectedValue1.field1']= textBoxValue;
				reportData['promptId'+loopCountTemp+'.selectedValue1.field2']=textBoxValue;
			}
		}else if("HIDDEN"){
			reportData["promptType"+loopCountTemp+""]= prompts[loopcount].promptType;
			
			textBoxValue = $("."+prompts[loopcount].promptId+"_"+loopcount).val();
			var promptString = $("."+prompts[loopcount].promptId+"_"+loopcount).data('promptstring');
			var promptPosition = $("."+prompts[loopcount].promptId+"_"+loopcount).data('promptposition');
			
			if(textBoxValue != null ||textBoxValue != ""){
				reportData["promptId"+loopCountTemp+""]= prompts[loopcount].promptId;
				reportData["promptString"+loopCountTemp+""]= promptString;
				reportData["promptPosition"+loopCountTemp+""]= promptPosition;
				reportData['promptId'+loopCountTemp+'.selectedValue1.field1']= textBoxValue;
				reportData['promptId'+loopCountTemp+'.selectedValue1.field2']=textBoxValue;
			}
		}else if("CALENDAR"){
			reportData["promptType"+loopCountTemp+""]= prompts[loopcount].promptType;
			
			textBoxValue = $("."+prompts[loopcount].promptId+"_"+loopcount).val();
			var promptString = $("."+prompts[loopcount].promptId+"_"+loopcount).data('promptstring');
			var promptPosition = $("."+prompts[loopcount].promptId+"_"+loopcount).data('promptposition');
			
			if(textBoxValue != null ||textBoxValue != ""){
				reportData["promptId"+loopCountTemp+""]= prompts[loopcount].promptId;
				reportData["promptString"+loopCountTemp+""]= promptString;
				reportData["promptPosition"+loopCountTemp+""]= promptPosition;
				reportData['promptId'+loopCountTemp+'.selectedValue1.field1']= textBoxValue;
				reportData['promptId'+loopCountTemp+'.selectedValue1.field2']=textBoxValue;
			}
		}else if("MAGNIFIER"){
			reportData["promptType"+loopCountTemp+""]= prompts[loopcount].promptType;
			
			textBoxValue = $("."+prompts[loopcount].promptId+"_"+loopcount).val();
			var promptString = $("."+prompts[loopcount].promptId+"_"+loopcount).data('promptstring');
			var promptPosition = $("."+prompts[loopcount].promptId+"_"+loopcount).data('promptposition');
			
			if(textBoxValue != null ||textBoxValue != ""){
				reportData["promptId"+loopCountTemp+""]= prompts[loopcount].promptId;
				reportData["promptString"+loopCountTemp+""]= promptString;
				reportData["promptPosition"+loopCountTemp+""]= promptPosition;
				reportData['promptId'+loopCountTemp+'.selectedValue1.field1']= textBoxValue;
				reportData['promptId'+loopCountTemp+'.selectedValue1.field2']=textBoxValue;
			}
		}
	}
	reportData['htxtoffset'] =prompts.length;
	data['reportData']=reportData;
	data.reportData['scalingFactor']= $('#scalingFactor').val();
	document.getElementById('hiddtxtSfactor').value=$('#scalingFactor').val();
	handleDataChange("PROMPTDATA", data);
}
function regularReportPromptAlignment(reportID){
	
	var noOfprompts = $("#rept_bottom_right .reptPromtRow").length;
	var promptsCount = noOfprompts + 1;
	var promptDetailsLength = $(".reptTableHeader"+reportID+" .promptDetails").length;
	var promptHldTblWidth = $(".reptTableHeader"+reportID).width();
	var individualCellWidth = promptHldTblWidth/3;
	$(".reptTableHeader"+reportID+" td div").width(individualCellWidth);
	
	//get the html values of each prompt
	gridCellContent=[];
	$(".reptTableHeader"+reportID+" .promptDetails").each(function(){
		gridCellContent.push($(this).html());		
	});
	var promptLength =  promptDetailsLength; //[1, 2, 3, 4, 5, 6]; //prompt values
		promptPos=[];
	  $(".reptPromtRow select").each(function(){ //get prompt positions
	  	var dataAttr = parseInt($(this).attr("data-promptposition"));
	  	/*if(dataAttr !="NAN" || dataAttr !=""){
	  		promptPos.push(dataAttr);
	  	}*/
	  	if(isNaN(dataAttr)==false) {
  			promptPos.push(dataAttr);
	  	}
	  });
  	var promptFromLeft = parseInt($("#rept_bottom_left").find("div[data-promptposition]").attr("data-promptposition"));
  	if(isNaN(promptFromLeft)==false){
  		promptPos.unshift(promptFromLeft);
  	}
	var promptLengthLength = promptLength.length;
	var promptPosLength = promptPos.length;
	//find maximum number in prompt position
	if(promptPos.length>0){
		var maxInPosition = promptPos.reduce(function(a, b) {
		    return Math.max(a, b);
		});
		var hiddenGridCell = (maxInPosition - promptLength);
		if(promptLength ==promptPosLength){
			if(maxInPosition>promptLength){
				for(i=0; i<hiddenGridCell; i++){
					$(".reptTableHeader"+reportID+" .promptDetails:last-child").before("<div class='promptDetails'></div>");
				}
				$(".reptTableHeader"+reportID+" .promptDetails").html('');
				for(i=0; i<promptPos.length; i++){
					$(".reptTableHeader"+reportID+" .promptDetails").eq(promptPos[i]-1).html(gridCellContent[i]);
				}
			}else{
				$(".reptTableHeader"+reportID+" .promptDetails").html('');
				for(i=0; i<promptPos.length; i++){
					$(".reptTableHeader"+reportID+" .promptDetails").eq(promptPos[i]-1).html(gridCellContent[i]);
				}
			}
		}
	}	
	var lblmaxWdt=0
	var contmaxWdt=0;
	$(".lbl").each(function(){
		var thisWdt1=Math.ceil($(this).outerWidth(true)+2);
		if(lblmaxWdt<thisWdt1){
			lblmaxWdt=thisWdt1;
		}
	});				
	$(".cont").each(function(){
		var thisWdt=Math.ceil($(this).outerWidth(true)+2);
		if(contmaxWdt<thisWdt){
			contmaxWdt=thisWdt;
		}
	});
	var gridCellWd = contmaxWdt + lblmaxWdt + 10;
	$(".reptTableHeader"+reportID+" .promptDetails").width(gridCellWd);
	if(promptDetailsLength<3){
		$(".reptTableHeader"+reportID).width($(".reptTableHeader"+reportID+" .promptDetails").outerWidth()*promptDetailsLength+12);
	}
	else{
		$(".reptTableHeader"+reportID).width(328*3+12);
		$(".reptTableHeader"+reportID+" .promptDetails").width(326);
	}
	row1val = [];
	row2val = [];
	row3val = [];
	lblWidth = [];
	for(i=0; i<$(".promptRowR .promptDetails").length; i++){
		if(i<3){
			$(".promptRowR .promptDetails").eq(i).addClass("promptrow1");
		}else if(i>2 && i<6){
			$(".promptRowR .promptDetails").eq(i).addClass("promptrow2");
		}
		else if(i>5){
			$(".promptRowR .promptDetails").eq(i).addClass("promptrow3");
		}
	}
	$(".promptRowR .promptrow1").each(function(){
		row1val.push($(this).height());
	});
	$(".promptRowR .promptrow2").each(function(){
		row2val.push($(this).height());
	});
	$(".promptRowR .promptrow3").each(function(){
		row3val.push($(this).height());
	});
	$(".promptRowR .promptDetails .lbl").each(function(){
		lblWidth.push($(this).width());
	});
	var row1MaxHgt = Math.max.apply(Math, row1val);
	var row2MaxHgt = Math.max.apply(Math, row2val);
	var row3MaxHgt = Math.max.apply(Math, row3val);
	var lblMaxWdt = Math.max.apply(Math, lblWidth);	
	var rTypeContWd = $(".promptRowR .promptDetails").width()-$(".lbl").width()-19;
	$(".promptRowR .promptrow1").outerHeight(row1MaxHgt);
	$(".promptRowR .promptrow2").outerHeight(row2MaxHgt);
	$(".promptRowR .promptrow3").outerHeight(row3MaxHgt);
	$(".promptRowR .cont").css("width", rTypeContWd);
	$(".promptRowR .lbl").width(lblMaxWdt+1);
}
function listReportPromptAlignment(reportID){
	row1val = [];
	row2val = [];
	row3val = [];
	lblmaxWdt1=0;
	var noOfprompts = $("#rept_bottom_right .reptPromtRow").length;
	var promptsCount = noOfprompts + 1;
	var promptDetailsLength = $(".reptTableHeader"+reportID+" .promptDetails").length;
	var promptHldTblWidth = $(".reptTableHeader"+reportID).width();
	var individualCellWidth = promptHldTblWidth/3;
	$(".reptTableHeader"+reportID+" td div").width(individualCellWidth);
	
	//get the html values of each prompt
	gridCellContent=[];
	$(".reptTableHeader"+reportID+" .promptDetails").each(function(){
		gridCellContent.push($(this).html());		
	});
	
	var promptLength =  promptDetailsLength; //[1, 2, 3, 4, 5, 6]; //prompt values
		promptPos=[];
	  $(".reptPromtRow select").each(function(){ //get prompt positions
	  	var dataAttr = parseInt($(this).attr("data-promptposition"));
  		if(isNaN(dataAttr)==false) {
  			promptPos.push(dataAttr);
	  	}
	  });
	  
  	var promptFromLeft = parseInt($("#rept_bottom_left").find("div[data-promptposition]").attr("data-promptposition"));
  	if(isNaN(promptFromLeft)==false) {
  		promptPos.unshift(promptFromLeft);
  	}
	var promptLengthLength = promptLength.length;
	var promptPosLength = promptPos.length;
	
	//find maximum number in prompt position
	if(promptPos.length>0){
		var maxInPosition = promptPos.reduce(function(a, b) {
		    return Math.max(a, b);
		});
		
		var hiddenGridCell = (maxInPosition - promptLength);
		if(promptLength ==promptPosLength){
			if(maxInPosition>promptLength){
				for(i=0; i<hiddenGridCell; i++){
					$(".reptTableHeader"+reportID+" .promptDetails:last-child").before("<div class='promptDetails'></div>");
				}
				$(".reptTableHeader"+reportID+" .promptDetails").html('');
				for(i=0; i<promptPos.length; i++){
					$(".reptTableHeader"+reportID+" .promptDetails").eq(promptPos[i]-1).html(gridCellContent[i]);
				}
			}else{
				$(".reptTableHeader"+reportID+" .promptDetails").html('');
				for(i=0; i<promptPos.length; i++){
					$(".reptTableHeader"+reportID+" .promptDetails").eq(promptPos[i]-1).html(gridCellContent[i]);
				}
			}
		}
	}	
	//set equal weight for all the span elements in grid cell
	var lblmaxWdt=0
	var contmaxWdt=0;
	$(".lbl").each(function(){
		var thisWdt1=Math.ceil($(this).outerWidth(true)+2);
		if(lblmaxWdt<thisWdt1){
			lblmaxWdt=thisWdt1;
		}
	});				
	$(".cont").each(function(){
		var thisWdt=Math.ceil($(this).outerWidth(true)+2);
		if(contmaxWdt<thisWdt){
			contmaxWdt=thisWdt;
		}
	});
	var gridCellWd = contmaxWdt + lblmaxWdt;
	$(".reptTableHeader"+reportID+" .promptDetails").width(gridCellWd);
	if(promptDetailsLength<3){
		$(".reptTableHeader"+reportID).width($(".reptTableHeader"+reportID+" .promptDetails").outerWidth()*promptDetailsLength+12);
		individualCellWidth = promptHldTblWidth/promptDetailsLength;
	}
	else{
		$(".reptTableHeader"+reportID).css("width", ($(".reptTableHeader"+reportID+" .promptDetails").outerWidth()*3+12));
	}
	
	for(i=0; i<$(".promptRowL .promptDetails").length; i++){
		if(i<3){
			$(".promptRowL .promptDetails").eq(i).addClass("promptrow1");
		}else if(i>2 && i<6){
			$(".promptRowL .promptDetails").eq(i).addClass("promptrow2");
		}else if(i>5){
			$(".promptRowL .promptDetails").eq(i).addClass("promptrow3");
		}
	}
	$(".promptRowL .promptrow1").each(function(){
		row1val.push($(this).height());
	});
	$(".promptRowL .promptrow2").each(function(){
		row2val.push($(this).height());
	});
	$(".promptRowL .promptrow3").each(function(){
		row3val.push($(this).height());
	});	
	$(".promptRowL .lbl").each(function(){
		var thisWdt1=$(this).width();
		if(lblmaxWdt1<thisWdt1){
			lblmaxWdt1=thisWdt1;
		}				
	});	
	
	var row1MaxHgt = Math.max.apply(Math, row1val);
	var row2MaxHgt = Math.max.apply(Math, row2val);
	var row3MaxHgt = Math.max.apply(Math, row3val); 
	var lTypeContWd = $(".reptTableHeader"+reportID+" .promptDetails").width()-$(".lbl").width()-19;
	$(".reptTableHeader"+reportID+" .promptrow1").outerHeight(row1MaxHgt);
	$(".reptTableHeader"+reportID+" .promptrow2").outerHeight(row2MaxHgt);
	$(".reptTableHeader"+reportID+" .promptrow3").outerHeight(row3MaxHgt);	
	$(".promptRowL .cont").css("width", lTypeContWd);
	$(".promptRowL .lbl").width((lblmaxWdt1+1));
	if(promptDetailsLength>2){
		$(".reptTableHeader"+reportID).css("width", ($(".reptTableHeader"+reportID+" .promptDetails").outerWidth()*3+12));
	}
}



</script>
<style>
.dropdown{
 margin-left:-70px !important;
margin-top:15px !important;
}
.alignright{
margin-top:-10px !important;
}
.dropbtn{
width:25px !important;
}
	.grid-panel-title{
		padding: 2px 2px 2px 6px !important;
		background-color: #FFF !important;
		border:none !important;
	}
	#lightcontentReportGenPop .reportContentArea th, .reportContentArea th{
		padding: 0px !important;
		font-size:11px !important;
	}
	#grid-stack-error{
	    display: flex;
	    align-content: center;
	    justify-content: center;
	}
	#grid-stack-item-error{
		left: auto;
	}
	#frmVrdReportDesign .grid-stack-item-content{
		border:0;
	}
	.grid-stack-item, .grid-stack .grid-stack-item:hover{
		background-color: transparent;
		transform: scale(1);
	}
	.grid-stack-item-content{
		background-color: #fff;
	}
	.reportContentArea{
		overflow: auto;
	}
	.ui-state-disabled, .ui-widget-content .ui-state-disabled, .ui-widget-header .ui-state-disabled {
	    opacity: 1;
	}
	#runtimePopUpOverlay{
		display: none;
		position: fixed;
		top: 0;
		right: 0;
		left: 0;
		bottom: 0;
		margin: 0 auto;
		height: 100%;
		width: 100%;
		background-color: #000;
		opacity: 0.4;
		z-index: 341;
		
	}
	#runtimePopup{
		display: none;
	    /* height: 159px; */
    	max-height: 37%;
		width: 30%; 
		position: fixed;
		top: 0;
		right: 0;
		left: 0;
		bottom: 0;
		margin: auto;
		overflow: auto;
		border: 3px solid #005a89;
		background-color: #fff;
		z-index: 342;
	}
	div#runtimePopupBody {
	    padding: 10px;
	    padding-bottom: 0;
	    /* height: 64%; */
	    max-height:250px;
	    position: absolute;
	    width: 100%;
	}
	#runtimePopupFoot{
		text-align: center;
	    position: absolute;
	    width: 100%;
	    bottom: 0;
	    padding: 5px 0;
	    background: #D4EEF9;
	}
	div#runtimePopupFoot a {
	    display: inline-block;
	    margin-left: 25px;
	}
	.runtimePromptHold{
		padding:5px;
	}
	.runtimePromptHold span{
		display:inline-block;
		width: 50%;
	}
	
	.getRuntimePromptValue{
		display:block;
		width:100%;
	}
	
	.realTimePromptValTitle{
		color: #fff;
	}
	.promptDetails{
		border: 0;
	}
	.promptDetails .lbl{
		max-width:45% !important;
		width:45% !important;
		text-align: right;
	}
	.promptDetails .cont{
		font-weight: bold;
	}
	
	/* Added by  Prakash Start */
	
.clear:after, .clear:before{
	display:table;
	clear:both;
	content:"";
}
 h6, .h6 {
    font-size: 12px;
}
h1, h2, h3, h4, h5, h6, .h1, .h2, .h3, .h4, .h5, .h6 {
    font-family: inherit;
    font-weight: 700;
    line-height: 1.1;
    color: inherit;
}
.mb0 {
    margin-bottom: 0 !important;
}
.queryTit, .queryTit1 {
    background-color: #F7F7F7;
    padding: 8px 15px 7px;
    margin-top: 0;
    border: 1px solid #c4c4c4;
}
.slidingDivreview .queryTit, .slidingDivreview .queryTit1 {
    background: url(images/patterns/3.png) repeat;
}
.tabcontent, .tabContentTable {
    display: none;
    padding: 6px 12px;
    border: 1px solid #ccc;
    border-top: none;
}
.tabContentTable table{
	border-collapse: collapse;
    border-spacing: 0;
    width: 100%;
    text-align: center;
    max-width: 100%;
    background-color: transparent;
    font-size: 12px;
    border: none !important;
    border-color: transparent !important;
}
	.treeSearchTable{
		width:auto !important;
	}
#lightcontentMagreview{
   background-color: #FFFFFF;
    display: none;
}
#reportGenerationDiv #lightcontentMagreview {
    	top: 13% !important;
}
#lightcontentMagreview {
    border: 3px solid #34549A;
    border-top: none;
}
.classFixed {
    position: fixed !important;
    top: 20% !important;
}
.mb0 {
    margin-bottom: 0 !important;
}
.sidebar-widget {
    position: relative;
    display: block;
    width: 100%;
}
.midCol {
    padding-right: 10px !important;
    padding-left: 5px !important;
    width: 30px;
    min-height: 30px;
}
#midColRt {
    top: 50%;
    position: absolute;
}
.Column {
    display: inline-block;
    float: left;
}
.midCol1, .midCol2 {
    padding-left: 10px;
}
.midCol1 {
    max-width: 285px;
}
.midCol1 #query1 {
    overflow: auto;
}
#promptTbl tr td, #query2 table tr td {
    border: 1px solid #DFE8F6 !important;
    text-align: left;
    padding:5px;
}
#promptTbl{
	width:100%;
	corder:none !important;
	border-collapse:collapse;
}
#query2 table tr td {
    width: 90%;
}
#query2 table tr td:last-child {
    text-align: center;
}
.confirmTable {
    width: 100%;
    background-color: #D4EEF9;
    margin-top: 10px;
}	
.white_overlaycontentselect{
    background-color: #FFFFFF;
    border-top:none;
    display: none;
    left: 25%;
    position: absolute;
    top: 5%;
    z-index:888;
    border:2px solid #34549A;
}
.black_overlaycontentselect {
    display: none;
    height: 100%;
    left: 0;
    top: 0;
    width: 100%;
}
#errorHeaderTable{
	color:#000 !important;
}
#lightcontentReportGenPop .reportContentArea th#errorHeader, #errorHeader th{
	border-right:1px solid #aaa !important;
	white-space:nowrap !important;
	font-weight:bold !important;
	background-color:#004e78 !important;
}
img#refresh{
cursor: pointer;
}
.promptPopupWindow{
	width:85%;
}
.width50Percnt{
	width:50% !important;
}
.width100Percnt{
	width:100% !important;
}
.left25Percnt{
	left:25% !important;
}

#rept_bottom_left{
	width:52%;
	background-color:#fff;
	height:380px;
	float:left;
}
#rept_bottom_right{
	width:47%;
	height:380px;
	background-color:#fff;
	float:right;
}
/****************/

.x-panel-body p {
	margin:10px;
	font-size:12px;
}
.custom-combobox {
	position: relative;
	display: inline-block;
}
.custom-combobox-toggle {
	position: absolute;
	top: 0;
	bottom: 0;
	margin-left: -1px;
	padding: 0;
	/* support: IE7 */
	*height: 1.7em;
	*top: 0.1em;
	width: 20px;
}
.custom-combobox-input {
	margin: 0;
	padding: 0.3em;
}
.custom-combobox-input :disabled{
	margin: 0;
	padding: 0.3em;
	opacity:0.7;
}
.ui-autocomplete {
	position: absolute;
	top: 0;
	left: 0;
	cursor: default;
}
.ui-front {
	z-index: 100;
}
.ui-menu {
	list-style: none;
	padding: 0;
	margin: 0;
	display: block;
	outline: none;
}
.ui-widget {
	font-family: Arial;
	font-size: 1.1em;
}
.ui-widget-content {
	min-width:250px;
	width:auto;
	border: 1px solid #50B1FE;
	background:#fff;
	color: #222222;
	z-index: 9998;
	white-space:nowrap;
}

input[disabled].custom-combobox-input  {
	width:250px;
	border: 1px solid #50B1FE;
	background:#eee;
	color: #222222;
	z-index: 9998;
}
input[type="text"].custom-combobox-input :focus{
	width:250px;
	border: 1px solid #50B1FE;
	box-shadow: 0 0 5px #aaa;
	background:#eee;
	color: #222222;
	z-index: 9998;
}
.ui-corner-all,
.ui-corner-top,
.ui-corn
er-left,
.ui-corner-tl {
	border-top-left-radius: 4px;
}
.ui-corner-all,
.ui-corner-top,
.ui-corner-right,
.ui-corner-tr {
	border-top-right-radius: 4px;
}
.ui-corner-all,
.ui-corner-bottom,
.ui-corner-left,
.ui-corner-bl {
	border-bottom-left-radius: 4px;
}
.ui-corner-all,
.ui-corner-bottom,
.ui-corner-right,
.ui-corner-br {
	border-bottom-right-radius: 4px;
}
.ui-helper-hidden-accessible
{
	display:none;
}
.ui-state-focus,
.ui-widget-content .ui-state-focus,
.ui-widget-header .ui-state-focus {
	border: 1px solid #50B1FE;
	background: #fff;
	font-weight: normal;
	color: #212121;
}
.ui-icon-triangle-1-s { 
	background: url('images/arrow_bottom.png') no-repeat center; 
}
.ui-button-text-icon-primary .ui-button-icon-primary,
.ui-button-text-icons .ui-button-icon-primary,
.ui-button-icons-only .ui-button-icon-primary {
	left: .5em;
}
.ui-state-default {
	border: 1px solid #50B1FE !important;
	background: url('images/arrow_bottom.png') no-repeat center;
	font-weight: normal;
	color: #555555;
}
.reportContentArea .ui-state-default {
	background-image: none;
}
.ui-menu .ui-menu-item {
	width:260px;
	position: relative;
	margin: 0;
	padding: 3px 1em 3px .4em;
	cursor: pointer;
	min-height: 0; /* support: IE7 */
	/* support: IE10, see #8844 */
	list-style-image: url("data:image/gif;base64,R0lGODlhAQABAIAAAAAAAP///yH5BAEAAAAALAAAAAABAAEAAAIBRAA7");
}
.ui-menu .ui-menu-divider {
	margin: 5px 0;
	height: 0;
	font-size: 0;
	line-height: 0;
	border-width: 1px 0 0 0;
}
.ui-menu .ui-state-focus,
.ui-menu .ui-state-active {
	margin: -1px;
	width:100%;
}

/* icon support */
.ui-menu-icons {
	position: relative;
}
.ui-menu-icons .ui-menu-item {
	padding-left: 2em;
}

.ui-autocomplete {
    max-height: 100px;
    overflow-y: auto;
    /* prevent horizontal scrollbar */
    overflow-x: hidden;
}
  /* IE 6 doesn't support max-height
   * we use height instead, but this forces the menu to always be this tall
   */
* html .ui-autocomplete {
    height: 200px;
}
.exportButtonsHbox{
padding: 5px;
margin-top:5px;
vertical-align:center;
background-color:#ffffff;
height:30px;
border:1px solid #999;
}
#img1 {
	float:left;
	height:100%;
	margin-right: 5px;
	/* margin-top:8px; */
}
#img2 {
	float:right;
	/*margin-right: 20px;
	height:100%;*/
	margin: 5px;
	height:30px;
	
}
.dataTables_scrollHeadInner{
	background:linear-gradient(#639EBD, #004E78) repeat scroll 0% 0% transparent;
	filter: progid:DXImageTransform.Microsoft.Gradient(startColorstr='#639EBD', endColorstr='#004E78');
	color:#ffffff;
}
/*alternate rows of table*/
table.dataTable tbody tr {
    background-color: #D8E4F4;
}
thead th {
    text-align: center;
}
/*borders of table*/
table.dataTable.cell-border tbody th, table.dataTable.cell-border tbody td {
    border-right: 1px solid #3D5C71 !important;
    border-top: 1px solid #3D5C71 !important;
}
table.dataTable thead th,table.dataTable thead td {
    padding: 3px 2px;
    border-right: 1px solid #3D5C71;
    border-top: 1px solid #3D5C71;
    border-bottom: 1px solid #3D5C71;
    background:linear-gradient(#639EBD, #004E78) repeat scroll 0% 0% transparent;
	filter: progid:DXImageTransform.Microsoft.Gradient(startColorstr='#639EBD', endColorstr='#004E78');
	color:#fff;
}
.dataTables_wrapper.no-footer .dataTables_scrollBody {
    border-bottom: 0px;
}
table.dataTable tbody td {
    padding: 3px 2px !important;
}
table#reptTableHeader tbody tr td{
	padding: 0px 3px;
}
table.DTFC_Cloned thead, table.DTFC_Cloned tfoot {
    background:linear-gradient(#639EBD, #004E78) repeat scroll 0% 0% transparent;
	filter: progid:DXImageTransform.Microsoft.Gradient(startColorstr='#639EBD', endColorstr='#004E78');
    color: #fff;
}
table.dataTable.no-footer {
    border-bottom: 1px solid #3D5C71;
}
/* Alternating Row for Fixed Column*/

/*  SECTIONS  */
.section {
	clear: both;
	padding: 0px;
	margin: 0 10px;
}

/*  COLUMN SETUP  */
.col {
	display: block;
	float:left;
	margin: 10px 0 10px 0;
}
.col:first-child { margin-left: 0; }


/*  GROUPING  */
.group:before,
.group:after {
	content:"";
	display:table;
}
.group:after {
	clear:both;
}
.group {
    zoom:1; /* For IE 6/7 */
}
                                               
					
/*  GRID OF THREE  */
.span_3_of_3 {
	width: 100%;
}
.span_2_of_3 {
	width: 66.33%;
}
.span_1_of_3 {
	width: 32.66%;
}

.grid-stack .grid-stack-item:hover{
    transform: scale(1);
}

/*  GO FULL WIDTH AT LESS THAN 480 PIXELS */

@media only screen and (max-width: 480px) {
	.col { 
		margin: 1% 0 1% 0%;
	}
}

@media only screen and (max-width: 480px) {
	.span_3_of_3 {
		width: 100%; 
	}
	.span_2_of_3 {
		width: 100%; 
	}
	.span_1_of_3 {
		width: 100%;
	}
}
.left{
	text-align:left;
	width:20%;
}
.right{
	text-align:right;
	width:20%;
}
.center{
	text-align:center;
	width:58%;
}
.x-window-body{
	width:auto !important;
	height:auto !important;
}
#fusioncharts-tooltip-element{
    z-index: 999999 !important;
}
.gridAnchor{
	text-decoration: none !important;
}
.whiteSpace{
	white-space: pre !important;
}
#reptTableOuter{
	border:1px solid #3D5C71;
	margin:0px auto !important;
}
table.dataTable.cell-border tbody tr th:first-child, table.dataTable.cell-border tbody tr td:first-child {
    border-left: 1px solid #3D5C71;
}
#partfooter > .x-panel-bwrap > .x-panel-body{
	background-color:#d4eef9; 
}
.dashboardTable table{
	width:auto !important;
	margin:auto !important;
	border: 1px solid #ccc !important;
}
.dataTables_scrollBody > table {
border-bottom:1px solid #3D5C71 !important;
}
.white_overlaycontentFTPPop {
    background-color: #FFFFFF;
    border-top: none;
    display: none;
    left: 25%;
    position: absolute;
    top: 5%;
    z-index: 888;
    border: 2px solid #34549A;
}
#lightcontentFTP {
    display: none;
    height: max-content;
    width:373px;
}
#lightcontentReportGenPop .grid-panel-title{
	width:87% !important;
} 
#leftdock{
 position: relative;
 height: 100%;
 width: 27%;
 border: 2px solid #23a0cd;
 z-index: 999;
 padding: 0px;
 background: #fff;
 box-shadow: 1px 0px 19px #5d5a5a;
 -webkit-box-shadow: 1px 0px 19px #5d5a5a;
 -moz-box-shadow: 1px 0px 19px #5d5a5a;
 transition: 0.3s ease-in-out;
 -webkit-transition: 0.3s ease-in-out;
 -moz-transition: 0.3s ease-in-out;
 border-top:0px !important;
 left:-28%;
}
#leftPane {
  width: 1%;
  position: absolute;
  top: 40%;
  display:none;
  z-index:1002;
}
.gridPropHead{
  color:#000 !important;
}
#lightcontentReportGenPop{
	height:90% !important;
}
.dataTables_scrollHeadInner{
padding-left:0px !important;
}


</style>
<div id="lightcontentselect" class="white_overlaycontentselect">
	<div class="slidingDivselect" style="display: block;background-color:#FFF;width:900px;border-color: #34549A">
	</div>
</div>
<div id="fadecontentselect" class="black_overlaycontentselect"></div>
