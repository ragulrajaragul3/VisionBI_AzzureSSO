<%@include file="taglib_includes.jsp" %>
<%@include file="MagnifierFunction.jsp"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@page import="com.vision.util.Constants"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.vb.RsAccessNewVb"%>
<%@page import="com.vision.vb.ReportsWriterVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@include file="StringUtils.jsp"%>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<%
	/* JSP Variables Initialisation */
	int intRecCount        = 0;
  	String actionType         = "Clear";
  	String strResult          = "";
  	String strSeverity        = "";
  	HttpSession httpses       = request.getSession();
  	ArrayList<ReportsWriterVb> rsAccessList  = new ArrayList<ReportsWriterVb>();
	RsAccessNewVb vObjMain = null;
	ExceptionCode exceptionCode = null;
	ArrayList reportsArrayC = new ArrayList();
	StringBuffer htmlDataLegal = new StringBuffer();
	StringBuffer htmlDataSelected = new StringBuffer();
	ArrayList<NumSubTabVb> arrListRsAccessStatus = null;
	ArrayList<AlphaSubTabVb> arrListUserGroup = null;
	ArrayList<AlphaSubTabVb> arrListCategory = null;
	ArrayList<AlphaSubTabVb> arrListUserProfile = null;
	ArrayList<NumSubTabVb> arrListRecordIndicator = null;
  	ArrayList<RsAccessNewVb> rsAccessNewList = null;
  	int Ctr = 0;
	NumSubTabVb vObjNumTab   = null;
	AlphaSubTabVb vObjAlphaTab = null;
	int queryPopupLength = -1;
	if(session.getAttribute("QueryPopupResult")!=null){
		String listResult = (String) session.getAttribute("QueryPopupResult");
		queryPopupLength = Integer.parseInt(listResult);
	}	
	if(httpses.getAttribute("pageLoadValues") != null){
		List list = (ArrayList)httpses.getAttribute("pageLoadValues");	
		if (list != null && list.size()>0){
			arrListRsAccessStatus = (ArrayList) list.get(0);
			arrListRecordIndicator = (ArrayList) list.get(1);
			arrListCategory = (ArrayList) list.get(2); 
			arrListUserGroup  = (ArrayList) list.get(3);
			arrListUserProfile = (ArrayList) list.get(4);
		}
	}
	if("Clear".equalsIgnoreCase(actionType)){
		vObjMain = new RsAccessNewVb();
	}
	if(request.getAttribute("QueryResults") != null){
		List queryList = (ArrayList)request.getAttribute("QueryResults");
		actionType = (String)queryList.get(0);
		exceptionCode = (ExceptionCode)queryList.get(1);
		vObjMain = (RsAccessNewVb)exceptionCode.getOtherInfo();
		rsAccessNewList = (ArrayList)exceptionCode.getRequest();
		String rsId="";
		String rsType="";
		for(int k=0;k<rsAccessNewList.size(); k++){
			if(k==0){
				rsId= rsAccessNewList.get(k).getRsId();
				rsType=rsAccessNewList.get(k).getRsType();
			}else{
				rsId = rsId+","+rsAccessNewList.get(k).getRsId();
				rsType = rsType+","+rsAccessNewList.get(k).getRsType();
			}
		}
		vObjMain.setRsId(rsId);
		vObjMain.setRsType(rsType);
		if(exceptionCode.getErrorCode() == 1){
			strSeverity = "S";
			rsAccessList = (ArrayList)exceptionCode.getResponse(); 
			
		}else{
			strSeverity = "F";
			strResult = exceptionCode.getErrorMsg(); 
		}
		if(rsAccessList!=null)
		intRecCount = rsAccessList.size();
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
		vObjMain = (RsAccessNewVb)exceptionCode.getOtherInfo();
		actionType = exceptionCode.getActionType();
		rsAccessList = (ArrayList)exceptionCode.getResponse();
		String rsId = rsAccessList.get(0).getSubCategory();
		String rsType = rsAccessList.get(0).getSubCategoryDesc();
		if(rsAccessList!=null)
			intRecCount = rsAccessList.size();
	}
	if(session.getAttribute("UserGroupProfilePageLoadValues") != null){
		 List list = (ArrayList)session.getAttribute("UserGroupProfilePageLoadValues");
			 if (list != null && list.size()>0){
			  reportsArrayC = (ArrayList) list;
		}
	}
%>
<link href="css/ui.fancytree.css" rel="stylesheet"></link> 
<script src="js/jquery-ui.js"></script>
<script src="js/jquery.fancytree-all.js"></script>
<%!
String userGroup="";
private StringBuffer constructReportSuiteTree(List<ReportsWriterVb> vObjects , StringBuffer htmlDataLegal){
	try{
		htmlDataLegal.append("<ul>");
		for (ReportsWriterVb dataObject : vObjects){
			if(dataObject == null)
				continue;
			String folderType = dataObject.getCaption2();
			userGroup = dataObject.getReportCategory();
			if ("Folder".equalsIgnoreCase(folderType)){
				htmlDataLegal.append("<li class='folder' id='selectedParent"+dataObject.getSubCategory()+"' data-rsid='"+dataObject.getSubCategory()+"' data-rstype='CATEGORY' "+"'>").append(dataObject.getSubCategoryDesc()); 
		    	if(dataObject.getChildren()!=null && dataObject.getChildren().size()>0){
		    		constructReportSuiteTree(dataObject.getChildren(),htmlDataLegal);
		    	}
		    }
			else{
		    	htmlDataLegal.append("<li  id='selected"+dataObject.getSubCategory()+"' data-rsid='"+dataObject.getSubCategory()+"' data-rstype='REPORT' "+"'>").append(dataObject.getSubCategoryDesc());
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
private StringBuffer constructTreeDataSelected(List<ReportsWriterVb> vObjects, StringBuffer htmlDataSelected){
	htmlDataSelected.append("<ul>");
	for (int Ctr = 0; Ctr < vObjects.size(); Ctr++){
		ReportsWriterVb dataObject = (ReportsWriterVb) vObjects.get(Ctr);
		String folderType = dataObject.getCaption2();
			userGroup = dataObject.getReportCategory();
			if ("Folder".equalsIgnoreCase(folderType)){
				htmlDataSelected.append("<li class='folder' id='selectedParent"+dataObject.getSubCategory()+"' data-rsid='"+dataObject.getSubCategory()+"' data-rstype='CATEGORY' "+"'>").append(dataObject.getSubCategoryDesc());
				if (dataObject.getChildren() != null && dataObject.getChildren().size() > 0){
					constructTreeDataSelected(dataObject.getChildren(),htmlDataSelected);
				}
		    }else{
		    	htmlDataSelected.append("<li  id='selected"+dataObject.getSubCategory()+"' data-rsid='"+dataObject.getSubCategory()+"' data-rstype='REPORT'  "+"'>").append(dataObject.getSubCategoryDesc());
		    	
		    }
		    htmlDataSelected.append("</li>");
	}
	htmlDataSelected.append("</ul>");
	return htmlDataSelected;
}
%>
<script>
var dbStatus = '<%=vObjMain.getDbStatus()%>';
var reportCategoryDataCheck = true;
if(<%=reportsArrayC.isEmpty()%> && <%=reportsArrayC.size() <= 0%>){
	reportCategoryDataCheck = false;
}
<%-- recordIndicator = '<%=vObjMain.getRecordIndicator()%>'; --%>
actionSeverity = '<%=strSeverity%>';
screenVerificationReqd = '<%=vObjMain.isVerificationRequired()%>';
actionType = '<%=actionType%>';
window.history.forward(-1);
function disableKeyFields(booleanValue){	
	document.frmRsAccessNew.lstUserGroup.disabled = booleanValue;
	$('#lstUserGroup').trigger("liszt:updated");
	document.frmRsAccessNew.lstUserProfile.disabled = booleanValue;
	$('#lstUserProfile').trigger("liszt:updated");
}
function fnSubmitPP(){
	var output=document.getElementById('lightcontent').innerHTML;
	sessionStorage.setItem("popup",output);
	disableKeyFields(false);
	enableFormItems(false);
	fnSubmitFormLocal("queryRsAccessNew.html");
}
function fnCopy(){
 	document.getElementById('idPreviousActionType').value = 'Copy';
	disableKeyFields(false);
	var intCount = document.frmRsAccessNew.htxtoffset.value; 
	fnSetProfile('<%=vObjMain.getRecordIndicator() == -1 ? 0 : vObjMain.getRecordIndicator()%>','Copy','<%=vObjMain.isVerificationRequired()%>','<%=vObjMain.getMaker()%>',currentMaker, pAdd, pModify, pDelete, pInquiry, pVerification);
}
var ajx_req1;
function fnQuery(){
	$("#txtCsrfPreventionSalt").prop("disabled",false);
	<%if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length()>0){%>
		sessionStorage.removeItem("popup");
		disableKeyFields(false);
		enableFormItems(false);
		document.frmRsAccessNew.lstRsId.value = document.getElementById('lstRsId').value; 
		document.frmRsAccessNew.lstRsType.value = document.getElementById('lstRsType').value; 
		document.frmRsAccessNew.lstRsAccessStatus.value = document.getElementById('lstRsAccessStatus').value;
		document.frmRsAccessNew.lstRecordIndicator.value = document.getElementById('lstRecordIndicator').value; 
		fnSubmitFormLocal("queryRsAccessNew.html"); 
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
	document.frmRsAccessNew.lstRsId.value = document.getElementById('lstRsId').value; 
	document.frmRsAccessNew.lstRsType.value = document.getElementById('lstRsType').value; 
	document.frmRsAccessNew.lstRsAccessStatus.value = document.getElementById('lstRsAccessStatus').value;
	document.frmRsAccessNew.lstRecordIndicator.value = document.getElementById('lstRecordIndicator').value; 
	queryString = $("#frmRsAccessNew").serialize();
    if(ajx_req1){
	  	ajx_req1.abort();
   	}
    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'queryPopupRsAccessNew.html?'+queryString,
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
function fnClear(){
	$("#txtCsrfPreventionSalt").prop("disabled",false);
	fnSubmitForm("clearRsAccessNew.html","frmRsAccessNew");
}
function fnValidate(operation){
	if(document.getElementById("lstUserGroup")){
		if (document.getElementById("lstUserGroup").value == '-1'){
			showAlert("<message:message code='userGroup' javaScriptEscape='true' />", "<message:message code='alertUserGroup' javaScriptEscape='true' />", 'error', 'lstUserGroup');		
			return false;
		}
	}
	if(document.getElementById("lstUserProfile")){
		if (document.getElementById("lstUserProfile").value == '-1'){
			showAlert("<message:message code='userProfile' javaScriptEscape='true' />", "<message:message code='alertUserProfile' javaScriptEscape='true' />", 'error', 'lstUserProfile');
			return false;
		}
	}
	if(document.getElementById('lstRsAccessStatus').value =='-1'){
		document.getElementById('lstRsAccessStatus').value = '0';
	}
	return true;
}
function fnAdd(){
	if(fnValidate('Add')){
		 if ($('#selecteduserGroupProfileList > ul').length==0){
			showAlert("<message:message code='RSAccess' javaScriptEscape='true' />", "<message:message code='alertReportCategory' javaScriptEscape='true' />", 'error', '');
			return false;
		} 
		fnSubmitFormLocal("addRsAccessNew.html");
	}
}
function fnModify(){
	if(fnValidate('Modify')){
		fnSubmitFormLocal("modifyRsAccessNew.html");
	}
}
function fnDelete(){
	if(fnValidate('Delete')){
		fnSubmitFormLocal("deleteRsAccessNew.html");
	}
} 
function fnSubmitFormLocal(action){
	disableKeyFields(false);
	document.frmRsAccessNew.lstRsId.value = $('#lstRsId').val();
	document.frmRsAccessNew.lstRsType.value = $('#lstRsType').val();
	var queryString = $("#frmRsAccessNew").serialize();
    if(ajx_req1){
	  	ajx_req1.abort();
   	}
    if(ajx_req1){
	  	ajx_req1.abort();
   	}
    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({
      url: action,
      data:queryString,
      type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
      beforeSend: function (){
		     showProgressBar();
	 	 },complete: function (){
		  if(actionSeverity !='F'){
			      if(reportCategoryDataCheck ==true){
					 var reportType = $('#lstRsId').val();
					  	if(!stringHasValue(reportType)){
					  		$("#selecteduserGroupProfileList").fancytree("destroy");
				 	   		$('#selecteduserGroupProfileList').html('');
				 	   	} 
					var selectedUserProfileData = $('#selecteduserGroupProfileList > ul').html();
					
				setTimeout(function(){
			    		var reportType = $('#lstRsId').val();
			    		if(stringHasValue(reportType)){
			 		   		var len = reportType.length;
			 		  		var reportTypeArr=reportType.split(","); 
					 		for (var i = 0; i < len; i++){
					 			 $("#userGroupProfileList").fancytree("getRootNode").visit(function(node1){
					 				if(stringHasValue(reportTypeArr[i])){
						 		  	  	if(node1.data.rsid==reportTypeArr[i]){
						 				  	node1.setSelected(true);
						 			  	 }
					 		  	  	}
					 			 });
					 		}
			    		}
				 	  $('#selecteduserGroupProfileList').html('');
				 	  if(actionType == "Delete"){
				 		 $('#imgQuery').css('display','none');
				 	  }else{
				 		 UserGroupProfileAdd();
				 	  }
				 		$("#userGroupProfileList").fancytree("getTree").visit(function(node){
				 	      node.toggleExpanded();
				 	    });
				 		
					},1000); 
					
			  	}
	 	}else{
	 		$('#lstRsType').val('');
	 	}
   		hideProgressBar();
		 },success: function(output) {
		 	 if(output!="" && output!="0"){
			 	 var el = document.createElement( 'div' );
	             el.innerHTML = output;
	             var out1 = $(el).find('#center').html();
	             var out2 = $(el).find('#footer').html();
	             var out3 = $(el).find('#getScript').html();
	   	      	 $('#getScript').html(out3);
	             document.getElementById('partfooter').style.display='block';
	   	      	 $('#center').html(out1);
	   	    	 testScript(); 
	   	      	 document.getElementById('north').style.display='block';
	   	      	 document.getElementById('partitle').style.display='block';
		      }
			}
	  });
}
function enableFormItems(booleanValue){
	var limit = document.frmRsAccessNew.elements.length;
	for (i=0;i<limit;i++) {
		document.frmRsAccessNew.elements[i].disabled = booleanValue;
	}
	var intCount = document.frmRsAccessNew.htxtoffset.value;
}
$(document).ready(function(){
  $("#userGroupProfileList").fancytree({
	    checkbox: true,
	    selectMode: 3
	});
	setTimeout(function(){fnAdjustSize();},100);
});
function fnAdjustSize(){
	var cenH=$('#center').parent().height();
	var disTabH=0;
	if($('#frmRsAccessNew #tableID').length>0){
		tabH=$('#tableID').height();
	}
	disTabH = cenH - tabH - 50; 
	$('#rept_bottom').css('height',disTabH+'px');	
}
</script>
<style type="text/css">
.pt10{
	padding-top: 10px;
}
.fl{
	float: left;
}
.wd41{
	width:41%;
}
.clear:after, .clear:before{
	display: block;
	clear: both;
	content: "";
}
.display1 thead tr th {
    border-right: 1px solid #FFF !important;
}
.toggleContentBtn{
	text-align: right;
}
.getAdBtn{
    display: inline-block;
    padding: 6px 15px;
}
.userActivityTable{
	padding-top: 0 !important;
}
.popupTreeArea{
	position:relative;
	z-index: 1;
}
.expandCollapseArea {
	position:absolute;
	right:0px;
}
.ui-autocomplete {
	width:276px !important;
}
#scalingFactorTable{
	margin-top:1px;
}
#rept_bottom_left{
	width:52% !important;
	background-color:#fff;
	height:100%;
	float:left;
}
#rept_bottom_right{
	width:47%;
	height:100%;
	background-color:#fff;
	float:right;
}
.promptPopupWindow {
    width: 80%;
}
ul.fancytree-container {
  font-family: arial;
  font-size: 10pt;
  white-space: nowrap;
  padding: 2px 0px 0px 0px;
  margin: 0;
  background-color: transparent;
  overflow: auto;
  min-height: 0%;
  position: relative;
  background: repeating-linear-gradient(#EEEEEE,#EEEEEE 20px,white 20px,white 40px);
}
.indicatorTable{
	width: 100% !important;
}
.indicatorTable tr td:nth-child(odd), .userActivityTable tr td:nth-child(odd), .usersDetailsTable tr td:nth-child(odd){
	font-weight:bold;
}
.indicatorTable td, .userActivityTable td, .usersDetailsTable td{
	padding-right: 15px;
}
.usersDetailsTable, .userActivityTable, .indicatorTable{
	padding-left: 20px;
}
.displayUserActivity{
    padding-right: 16px;
    text-align: right;
    padding: 2px 16px 3px 0;
}
#tree,.treearea{
	height:360px;
	overflow:auto;
}
.AoTree{
	background: repeating-linear-gradient(#EEEEEE,#EEEEEE 20px,#FFFFFF 20px,#FFFFFF 40px);
    border: 1px solid #29ABE1;
    padding: 0px;
    overflow: auto;
    margin: 10px;
}
#tableID{
	padding: 10px 10px 15px 10px;
}
</style>
<form method="POST" name="frmRsAccessNew" id="frmRsAccessNew">
	<input type="hidden" name="txtRecodCount" value="<%=intRecCount%>"/>
	<input type="hidden" name="htxtoffset" value="<%=(rsAccessList!=null)?rsAccessList.size():0%>">
	<input type="hidden" name="rsId" id="lstRsId" value="<%=vObjMain.getRsId()%>"/>
	<input type="hidden" name="rsType" id="lstRsType" value="<%=vObjMain.getRsType()%>"/>
	<input type="hidden" name="raStatus" id="lstRsAccessStatus" value="<%=vObjMain.getRaStatus()%>"/>
	<input type="hidden" name="recordIndicator" id="lstRecordIndicator" value="<%=vObjMain.getRecordIndicator()%>"/>
	<input type="hidden" name="previousActionType" id="idPreviousActionType" />	
	<input type="hidden" name="csrfPreventionSalt" id="txtCsrfPreventionSalt" value="<c:out value='${csrfPreventionSalt}'/>"/>
	
	<table width="100%" cellspacing="0" cellpadding="0" border="0" id="tableID" class='qwerty'>
		<tr>
			<td style="width:90px;"><message:message code="userGroup" />&nbsp;<span style="color:red;">*</span></td>
			<td>
			  <select class='chosen-select' name="userGroup" id="lstUserGroup" size=1 style="width:300px;">
					<option selected='selected' value="-1"><message:message code="select" /></option>
					<% for (AlphaSubTabVb alphaSubTabVb: arrListUserGroup){
						if (vObjMain.getUserGroup().equals(alphaSubTabVb.getAlphaSubTab())){%>
							<option Selected value = "<%=alphaSubTabVb.getAlphaSubTab()%>" >  <%=alphaSubTabVb.getDescription().trim()%></option>
						<%}else{%>
							<option value = "<%=alphaSubTabVb.getAlphaSubTab()%>" >  <%=alphaSubTabVb.getDescription().trim()%></option>
					<%}}%>
				</select>
			</td>
			<%-- <td ><message:message code="recordIndicator" /></td>
				<td >
					<select name="recordIndicator" id="lstRecordIndicator" style="width:300px;" class='chosen-select'>
						<option selected value="-1"><message:message code="select" /></option>
						<% for (Ctr = 0; Ctr < arrListRecordIndicator.size(); Ctr++){
						vObjNumTab = (NumSubTabVb) arrListRecordIndicator.get(Ctr);
						if (vObjMain.getRecordIndicator()== vObjNumTab.getNumSubTab()){%>
						<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
						<%}else{%>
						<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
						<%}}%>
					</select>		
				</td> --%>
			</tr>
			<tr>
				<td id="tdID"><message:message code="userProfile" />&nbsp;<span style="color:red;">*</span></td>
				<td id="tdID">
					<select onchange="fnQuery();" class='chosen-select' name="userProfile" id="lstUserProfile" size=1 style="width:300px;">
					<option selected='selected' value="-1"><message:message code="select" /></option>
					<% for (AlphaSubTabVb alphaSubTabVb: arrListUserProfile){
					if (vObjMain.getUserProfile().equals(alphaSubTabVb.getAlphaSubTab())){%>
						<option Selected value = "<%=alphaSubTabVb.getAlphaSubTab()%>" >  <%=alphaSubTabVb.getDescription().trim()%></option>
					<%}else{%>
						<option value = "<%=alphaSubTabVb.getAlphaSubTab()%>" >  <%=alphaSubTabVb.getDescription().trim()%></option>
					<%}}%>
					</select>
				</td>
				<%-- <td id="tdID"><message:message code="status" /></td>
					<td id="tdID">
						<select  name="raStatus" id="lstRsAccessStatus" style="width:300px;" class='chosen-select'>
						<option  value="-1"><message:message code="select" /></option>
						<% for (Ctr = 0; Ctr < arrListRsAccessStatus.size(); Ctr++){
							vObjNumTab = (NumSubTabVb) arrListRsAccessStatus.get(Ctr);
							if (vObjMain.getRaStatus()== vObjNumTab.getNumSubTab()){%>
								<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
							<%}else{%>
								<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
							<%}}%>
						</select>
					</td> --%>
			</tr>
		</table>

  <div id="treePanel" class="left2"  style="border: 1px solid #CCC;">
	<div id="rept_bottom">
		<div id="rept_bottom_left" style="height: 100%;">
			  <div id="popup_tree_header">
				  <div id="treePromptDesc">Reports & Category</div>
			  </div>
			  <div class="popupTreeArea" style="height: 90%">
				  <div class="expandCollapseArea">
				  <span><input type="image" id="expandPromptTree" src="images/ExpandAllIcon.png" title="<message:message code='expandAll' />"/></span>
				  <span><input type="image" id="collapsePromptTree" src="images/CollapseAllIcon.png" title="<message:message code='collapseAll' />"/></span>
				  </div>
				   <div id="userGroupProfileList" data-promptstring="">
			 		<%if(reportsArrayC != null && reportsArrayC.size() > 0) {%>
						<%=constructReportSuiteTree(reportsArrayC, htmlDataLegal)%>
					<%}%>
		 		 </div> 
			 </div>
<script>
 $(document).ready(function(){
	 $("#userGroupProfileList").fancytree({
		  checkbox: true,
		  selectMode: 3
	 });
	
 });
 var treePrompt = $("#userGroupProfileList").fancytree("getTree");
 $("#expandPromptTree").on('click', function (e) {
     e.preventDefault();
     treePrompt.visit(function (node) {
         node.setExpanded(true);
     });
	    setTimeout(function(){
	    	DestroyTreeColorFun();
	    },100); 			    
	    setTimeout(function(){
		    treeColorFun();
	    },200);
 });
 $("#collapsePromptTree").on('click', function (e) {
     e.preventDefault();
     treePrompt.visit(function (node) {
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
 		</div>
		<div id="seperator" class="borderHalfSize" style="border:none !important;"><img src="images/col_right.png" onclick="UserGroupProfileAdd()" style="margin-left: -10px;top: 45%;position: absolute;"></div>
		<div id="rept_bottom_right">
			  <div id="popup_tree_header">
				  <div id="treePromptDesc">Selected Reports & Category</div>
			  </div>
		  	<div class="popupTreeArea" style="height: 90%">
		    	<div id="selecteduserGroupProfileList" style="display:none;" data-promptstring=""></div>
				<script type="text/javascript">
				<%if(reportsArrayC != null && reportsArrayC.size() > 0) {%>
				  sessionStorage.setItem("selectedUserProfileData","<%=constructTreeDataSelected(reportsArrayC,htmlDataSelected)%>"); 
				  <%}%>
				  </script> 
		  </div>
		</div>
</div> 
</div> 
</form>	 
<% if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length() > 0){
	if("F".equalsIgnoreCase(strSeverity)){%>
		<script>
			actionType = '<%=vObjMain.getPreviousActionType()%>';
			showAlert("<message:message code='error' javaScriptEscape='true' />", "<%=strResult%>", 'error', '');
		</script>	
<%}else if("S".equalsIgnoreCase(strSeverity)){%>
		<script>
			showAlert("<message:message code='success' javaScriptEscape='true' />", "<%=strResult%>", '', '');
			enableFormItems(true);
		</script>
<%}}
if(vObjMain.getTotalRows() > 0 && "S".equalsIgnoreCase(strSeverity)){ %>
<script language="JavaScript">
	disableKeyFields(true);
</script>
<%}%>
<script language="JavaScript">
document.getElementById('idPreviousActionType').value = actionType;
</script>
	<div id="lightcontentreview" class="white_overlaycontentreview">
		<div class="wowwindow-controlbar">
			<div onclick="lightclosereview();" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
			<span class="wowwindow-title"><message:message code='review' /></span>
		</div>
		<div class="slidingDivreview" style="display: block;background-color:#000;height:500px;width:560px;">
		</div>
	</div>
	<div id="fadecontentreview" class="black_overlaycontentreview"></div>
<div id="lightcontent" class="white_overlaycontent">
	<div class="wowwindow-controlbar">
		<div onclick="lightclose();" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
		<div class="minimize" title="<message:message code="clickToMinimize"/>" style="margin-top:5px;cursor:pointer;" id="show_hide"></div>
		<span class="wowwindow-title"><message:message code="reportSuiteAccess" />&nbsp;<message:message code="query" /></span>
	</div>
	<div class="slidingDiv" style="display: block;background-color:#000;height:500px;width:560px;">
	</div>
</div>
<div id="fadecontent" class="black_overlaycontent"></div>
<%if (queryPopupLength>2) { %>
<script>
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
</script>
<%}%>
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
     
 function UserGroupProfileAdd(){
		showProgressBar();
		  if(document.getElementById("selecteduserGroupProfileList")){	
			 if(stringHasValue($('#selecteduserGroupProfileList').html().trim())){
				$("#selecteduserGroupProfileList").fancytree("destroy");
				$("#selecteduserGroupProfileList").html('');
			} 
		} 
		$('#lstRsId').val('');
		$('#lstRsType').val(''); 
		$("#selecteduserGroupProfileList").html(''); 
		
		var data=sessionStorage.getItem("selectedUserProfileData");
		$('#rept_bottom_right #selecteduserGroupProfileList').html(data);
		    
		var rsIdArr = [];
		var rsIdArrType = [];
		var rsIdFolderArr = [];
		var rsIdFolderArrType = [];
		var exactData= [];
		var exactDataType= [];
		
		$("#userGroupProfileList").fancytree("getRootNode").visit(function(node1){
	  		if(node1.selected == false && node1.partsel == false){
			   var rsId = node1.data.rsid;
			   var rsType = node1.data.rstype;
			   if(stringHasValue(rsId)){
				   if(document.getElementById('selectedParent'+rsId)){  
					   $('#selecteduserGroupProfileList #selectedParent'+rsId).remove(); 
				   }
			    }
				 if(document.getElementById('selected'+rsId)){
					  $('#selecteduserGroupProfileList #selected'+rsId).remove();
				 }	 
	  		}
	  		if(node1.selected==true && node1.partsel==true){
	  			var rsId = node1.data.rsid;
	  			var rsType = node1.data.rstype;
	  			
	  			if(stringHasValue(rsId)){
		  			if(node1.parent.selected == false && node1.isFolder() == true){
		  				rsIdFolderArr.push(rsId);
		  				rsIdFolderArrType.push(rsType);
					}
	  			}
				if(node1.isFolder() == false && node1.parent.selected == false ){
	   				rsIdArr.push(rsId);
	   				rsIdArrType.push(rsType);
				} 
	  		}
		});

		if(rsIdFolderArr.length>0 && rsIdArr.length>0){
			 exactData = rsIdFolderArr.concat(rsIdArr);
			 exactDataType = rsIdFolderArrType.concat(rsIdArrType);
		}else{
	 		if(rsIdArr.length>0){
			 exactData.push(rsIdArr);
			 exactDataType.push(rsIdArrType);
			 console.log(rsIdArr);
			}
	 		if(rsIdFolderArr.length>0){
			 exactData.push(rsIdFolderArr);
			 exactDataType.push(rsIdFolderArrType);
			 console.log(rsIdFolderArr);
	 		}
	 	}
		
		$('#lstRsId').val(exactData);
		$('#lstRsType').val(exactDataType);
 	
		 setTimeout(function(){
	  		hideProgressBar();
		  		$('#selecteduserGroupProfileList').fancytree({});
		  		$('#selecteduserGroupProfileList').css('display','block');
		     	$("#selecteduserGroupProfileList").fancytree("getTree").visit(function(node){
		 	        node.toggleExpanded();
	 	   		});
		 },1000); 
	var selectedUserProfileData=$('#selecteduserGroupProfileList > ul').html();	 
}
</script>
