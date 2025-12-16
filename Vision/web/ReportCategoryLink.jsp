<%@page import="com.vision.vb.ReportCatLinkVb"%>
<%@page import="com.vision.vb.InteractiveDashboardResultVb"%>
<%@page import="com.vision.vb.InteractiveDashboardsVb"%>
<%@include file="taglib_includes.jsp"%> 
<%@page import="java.math.BigDecimal"%>
<%@page import="com.vision.vb.ReportsWriterVb"%>
<%@page import="com.vision.util.ValidationUtil"%>
<%@page import="com.vision.util.Constants"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<%	/* JSP Variables Initialisation */
	int ctr =0;
	int RecCount=0;
	StringBuffer htmlDataLegal = new StringBuffer();
	HttpSession httpses = request.getSession();
	ExceptionCode exceptionCode = new ExceptionCode();
	ArrayList reportCategorylst = new ArrayList();
	String accountNo = "";
	String headerDesc = "";
	ArrayList reportCategoryPublish =null;
	ReportsWriterVb vObjMain = new ReportsWriterVb();
	if(request.getAttribute("loadValueReportCategory") != null){
		exceptionCode = (ExceptionCode)request.getAttribute("loadValueReportCategory");
		vObjMain = (ReportsWriterVb)exceptionCode.getOtherInfo();	
		List list = (ArrayList)exceptionCode.getResponse();
		if (list != null && list.size() > 0) {
			reportCategorylst = (ArrayList) list.get(0);
			reportCategoryPublish = (ArrayList) list.get(1);
		}
	}
%> 
<%!
private StringBuffer constructReportSuiteTree(List<ReportsWriterVb> vObjects , StringBuffer htmlDataLegal,ReportsWriterVb reportsWriterVb){
	htmlDataLegal.append("<ul>");
	for (ReportsWriterVb dataObject : vObjects){
		if (dataObject.getChildren() != null && dataObject.getChildren().size() > 0){
			htmlDataLegal.append("<li class='folder' data-cFolder='false' data-catid='"+dataObject.getSubCategory()+"'>").append(dataObject.getSubCategoryDesc());
	    	constructReportSuiteTree(dataObject.getChildren(),htmlDataLegal,reportsWriterVb);
	    }else{
	    	htmlDataLegal.append("<li data-cFolder='false' data-catid='"+dataObject.getSubCategory()+"'>").append(dataObject.getSubCategoryDesc());
	    }
    	htmlDataLegal.append("</li>");
	}
	htmlDataLegal.append("</ul>");
	return htmlDataLegal;
}
%>
<script src="js/jquery.fancytree-all.js"></script>
<script src="js/jquery-ui.js"></script>
<link href="css/ui.fancytree.css" rel="stylesheet"></link> 
<script>
$( "#lightcontentreview" ).draggable({
  	    containment: "body",
  	    cursor: "move",
  	    handle:".wowwindow-controlbar"
});
	
function lightclosereviewApply(){
	document.getElementById('lightcontentreview').style.display='none';
	document.getElementById('fadecontentreview').style.display='none';
	sessionStorage.setItem("popup",'');
	$('body > #commonOverlay').remove();
	if ($('#lightcontentreviewLevel > #uniqueOverlay')) {
		$('#lightcontentreviewLevel > #uniqueOverlay').remove();
	}
	if ($('#lightcontentReviewLabel > #uniqueOverlay')) {
		$('#lightcontentReviewLabel > #uniqueOverlay').remove();
	}
	if ($('#lightcontentSelection > #uniqueOverlay')) {
		$('#lightcontentSelection > #uniqueOverlay').remove();
	}
	if ($('#dialog1Pop > #commonOverlay')) {
		$('#dialog1Pop > #commonOverlay').remove();
	}
	if ($('#dialog1 > #commonOverlay')) {
		$('#dialog1 > #commonOverlay').remove();
	}
	if ($('#dialog1Pop > #uniqueOverlay')) {
		$('#dialog1Pop > #uniqueOverlay').remove();
	}
	if ($('#dialog2 > #uniqueOverlay')) {
		$('#dialog2 > #uniqueOverlay').remove();
	}
}
</script>
	<div class="wowwindow-controlbar">
		<div class="x-tool x-tool-toggle x-tool-collapse-west" title="<message:message code="clickToClose"/>" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;"  onClick="lightclosereviewApply();" ></div>
		<div onclick="applyCategory();" id="show_hide" title="Apply folder" style="margin-top: 5px;margin-right: 2px;cursor:pointer;width: 16px;height: 16px;background: url(images/rsz_prompt_tick.png);background-position: 0px !important;" class="x-tool x-tool-toggle "></div>
		<span class="wowwindow-title">Report Category Link</span>
	</div>
	<div class="slidingDiv1" style="display: block;padding-top:0px !important;padding-bottom:0px !important;width:auto !important;height: 500px;">
		<div style="background: aliceblue;padding: 5px;">
			<div style="float: left;width: 10%;">
				<img style="padding-right:5px;white-space:nowrap;"><input type="image" id="expand" src="images/ExpandAllIcon.png" title="Expand All">
	   			<img style="padding-right:5px;white-space:nowrap;"><input type="image" id="collapse" src="images/CollapseAllIcon.png" title="Collapse All">
			</div>
			<div style="/* float: left; */width: 50%;">
				<img src="images/add_btn_icon.png" id="imgAddFolder" class="magimg" onclick="addFolder()"><a style="margin: 8px;font-size: 10px;color: blue;">Add Folder</a>
				<img src="images/reject.png" id="imgDeleteFolder" class="magimg" onclick="removeFolder()"><a style="margin: 8px;font-size: 10px;color: blue;">Remove Folder</a>
			</div>
		</div>
		<div id="folderTree" style="overflow: auto;float: left;width: 100%;height: 475px;background: repeating-linear-gradient(#EEEEEE,#EEEEEE 20px,#FFFFFF 20px,#FFFFFF 40px);">
		 	<%if(reportCategorylst != null && reportCategorylst.size() > 0) {%>
				<%=constructReportSuiteTree(reportCategorylst, htmlDataLegal,vObjMain)%>
			<%}%>
		</div>
		<input id="selectedCat" name="selectedCat" type="hidden" value="<%=vObjMain.getReportCatLink()%>" />
		<input id="deleteFolder" type="hidden" value=""/>
		<input id="subFolder" type="hidden" value="" />
		
		<select name="selreportCatLink" id="lstSelreportCatLink" style="display:none;">
			<%
				for (int Ctr = 0; Ctr < reportCategoryPublish.size(); Ctr++) {
					vObjMain = (ReportsWriterVb) reportCategoryPublish.get(Ctr);
			%>
			<option value="<%=vObjMain.getReportCatLink()%>"><%=vObjMain.getReportCatLink().trim()%></option>
			<%}%>
		</select>
	</div>
	
<style type="text/css">
span.fancytree-selected {
  background-color: #f7f7f7;
  border-color: #dedede;
  color: blue !important;
}
.widget-head h3 {
    color: #29ABE1 !important;
    padding: 2px 7px;
    font-size: 16px;
    float:left;
}
.headerOpenCase{
	background: #008EE4 !important;
    color: white;
    height: 20px;
    font-family: Calibri;
}
.textFont{
	font-family: Calibri;
}
.labelTxt{
	font-weight: bold;
}
</style>
<script type="text/javascript">
var array;
function removeFolder(){
	var node = $("#folderTree").fancytree("getActiveNode");
	if(node.data.cFolder == true){
		if(node.hasChildren()){
			showAlert("<message:message code='error' javaScriptEscape='true' />", "Remove Sub-Folders before deleting Parent Folder", "error", '');
			return false;
		}
		var delFolder = $('#deleteFolder').val();
		delFolder = delFolder+"["+node.data.catid;
		$('#deleteFolder').val(delFolder);
		$('#selectedCat').val('');
		node.remove();
	}else{
		showAlert("<message:message code='error' javaScriptEscape='true' />", "Cannot delete this Folder", "error", '');
		return false;
	}
}
function addFolder(){
	var newFolder = "";
	var folderName = "";
	var foldersCreated = "";
	var nodeActive = $("#folderTree").fancytree("getActiveNode");
	
	if(stringHasValue(nodeActive)){
		var reportCategory = myFunction();
 		var parentCategory = $('#selectedCat').val();
	 	$.msgBox({
		    title:"<message:message code='confirm' javaScriptEscape='true' />",
		    content:"Enter folder name :<input id='folderName' value='' />",
		    type: "confirm",
		    buttons: [{ value: "ok" },{ value: "cancel" }],
		    success: function (result) {
		        if (result == "ok") {
		        	folderName = $('#folderName').val();
		        	var childNode = nodeActive.addChildren({
		        	    title: folderName,
		        	    "catid": reportCategory,
		        	    "data.cat": reportCategory,
		        	    "cFolder":true,
		        	    folder: true
		            });
		        	newFolder = reportCategory+"-"+folderName+"-"+parentCategory;
		        	foldersCreated = $('#subFolder').val();
		        	foldersCreated = foldersCreated+"["+newFolder;
		        	$('#subFolder').val(foldersCreated);
		        	sessionStorage.setItem("MODIFIED","YES");
		        }else{
		        	return false;
		        }
		    }
		});
	}else{
		var rootNode = $("#folderTree").fancytree("getRootNode");
		var reportCategory = myFunction();
 		var parentCategory = reportCategory;
	 	$.msgBox({
		    title:"<message:message code='confirm' javaScriptEscape='true' />",
		    content:"Enter folder name :<input id='folderName' value='' />",
		    type: "confirm",
		    buttons: [{ value: "ok" },{ value: "cancel" }],
		    success: function (result) {
		        if (result == "ok") {
		        	folderName = $('#folderName').val();
		        	var childNode = rootNode.addChildren({
		        	    title: folderName,
		        	    "catid": reportCategory,
		        	    "data.cat": reportCategory,
		        	    "cFolder":true,
		        	    folder: true
		            });
		        	newFolder = reportCategory+"-"+folderName+"-"+parentCategory;
		        	foldersCreated = $('#subFolder').val();
		        	foldersCreated = foldersCreated+"["+newFolder;
		        	$('#subFolder').val(foldersCreated);
		        	sessionStorage.setItem("MODIFIED","YES");
		        }else{
		        	return false;
		        }
		    }
		});
	}
}
function myFunction() {
	var rNum = "P00";
	rNum = rNum+Math.floor((Math.random() * 100) + 1);
	rNum = rNum+Math.floor((Math.random() * 100) + 1);
	return rNum;
}

$("#expand").on('click', function (e){
	var tree = $("#folderTree").fancytree("getTree");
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
	var tree = $("#folderTree").fancytree("getTree");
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
</script>
