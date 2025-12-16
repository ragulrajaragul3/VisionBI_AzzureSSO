<%@page import="com.vision.vb.AssetTypeVb"%>
<%@page import="org.dom4j.Document"%>
<%@page import="com.vision.util.ValidationUtil"%>
<%@include file="taglib_includes.jsp" %>
<%@include file="MagnifierFunction.jsp"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@page import="com.vision.wb.VisionVariablesWb"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.vb.AssetTypeVb"%>
<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@include file="StringUtils.jsp"%>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<%	/* JSP Variables Initialisation */
  	String actionType = "Clear";
	String strMakerName       = "";
  	String strResult = "";
  	String strSeverity = "S";
  	int Ctr =0;
	String strVerifierName    = "";
	ExceptionCode exceptionCode = null;
	AssetTypeVb assetTypeVb = null;
	NumSubTabVb vObjNumTab   = null;
	AlphaSubTabVb vObjAlphaTab = null;
	ArrayList statusArrayC = null;
	ArrayList recordIArrayC = null;
	ArrayList TypeAC = null;
	ArrayList categoryAC = null;
	ArrayList subCategoryAC = null;
	HttpSession httpses = request.getSession();
	int queryPopupLength = -1;
	if(session.getAttribute("QueryPopupResult")!=null){
		String listResult =(String) session.getAttribute("QueryPopupResult");
		queryPopupLength = Integer.parseInt(listResult);
	}
	if(httpses.getAttribute("pageLoadValues") != null){
		List list = (ArrayList)httpses.getAttribute("pageLoadValues");
		if (list != null && list.size()>0){
			statusArrayC = (ArrayList) list.get(0);
			recordIArrayC = (ArrayList) list.get(1);
			categoryAC = (ArrayList) list.get(2);
		}		
	}
	if("Clear".equalsIgnoreCase(actionType)){
		assetTypeVb = new AssetTypeVb();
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
			if(strResult.indexOf("PreparedStatementCallback; bad SQL grammar")>0)
				strResult = strResult.substring(0, strResult.indexOf("PreparedStatementCallback; bad SQL grammar")+1)+strResult.substring(strResult.indexOf("SQLServerException:")+2, strResult.length());
		}
		assetTypeVb = (AssetTypeVb)exceptionCode.getOtherInfo();
		actionType = exceptionCode.getActionType();
	}
	if(request.getAttribute("QueryResults") != null){
		List queryList = (ArrayList)request.getAttribute("QueryResults");
		actionType = (String)queryList.get(0);
		exceptionCode = (ExceptionCode)queryList.get(1);
		assetTypeVb = (AssetTypeVb)exceptionCode.getOtherInfo();
		if(exceptionCode.getErrorCode()==16){
			strSeverity = "F";
			strResult = exceptionCode.getErrorMsg();
		}
	}
	String popup  ="";
	%>
<script type="text/javascript" src="js/jquery.dataTables.js"></script>
<script>
var dbStatus = '<%=assetTypeVb.getDbStatus()%>';
screenVerificationReqd = '<%=assetTypeVb.isVerificationRequired()%>';
actionType = '<%=actionType%>';
actionSeverity = 'S';
recordMaker = '<%=assetTypeVb.getMaker()%>';
recordIndicator = '<%=assetTypeVb.getRecordIndicator()%>';
actionSeverity = '<%=strSeverity%>';
function fnUpdateRestrication(){
}
function disableKeyFields(disableValue){
	document.frmAssetType.txtAssetType.disabled = disableValue;
	document.frmAssetType.txtGlEnrichId.disabled = disableValue;	
	if(disableValue == true){
		$("#imgGlEnrichId").removeAttr('onclick');
		$("#imgGlEnrichId").css('cursor','default');
	}
	if(disableValue == false){
		$("#imgGlEnrichId").css('cursor','pointer');
		$("#imgGlEnrichId").attr( "onclick", "fnGlEnrichId('txtGlEnrichId','txtGlEnrichIdDesc','<message:message code='glEnrichId' />')");
	}	
	document.frmAssetType.lstRecordIndicator.disabled = disableValue;
	$('#lstRecordIndicator').trigger("liszt:updated");
}
function fnClear(){
	$("#txtCsrfPreventionSalt").prop("disabled",false);
	fnSubmitForm("clearAssetType.html","frmAssetType");
}
function fnCopy(){
	document.getElementById('idPreviousActionType').value = 'Copy';
	if(document.getElementById("divMakerVerifier1")){
		document.getElementById("divMakerVerifier1").style.display='none';
	}
	fnSetProfile('<%=assetTypeVb.getRecordIndicator() == -1 ? 0 : assetTypeVb.getRecordIndicator()%>','Copy','<%=assetTypeVb.isVerificationRequired()%>','<%=assetTypeVb.getMaker()%>',currentMaker, pAdd, pModify, pDelete, pInquiry, pVerification, actionSeverity);	
	disableKeyFields(false);
	fnUpdateRestrication();
}
var ajx_req1;
function fnQuery(){
	document.getElementById('lightcontentreview').style.display='none';
	document.getElementById('fadecontentreview').style.display='none';
	<%if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length()>0){%>
		sessionStorage.removeItem("popup");
		disableKeyFields(false);
		$("#txtCsrfPreventionSalt").prop("disabled",false);
		fnSubmitForm("queryAssetType.html","frmAssetType");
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
		queryString = $("#frmAssetType").serialize();
	    if(ajx_req1){
		  	ajx_req1.abort();
	   	}
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'queryPopupAssetType.html?'+queryString,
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
			 		  $('#lightcontent').html('<p style="padding:5px;color:red;">No Records Found.</p>');
			      }
	 			}
		  });
}

function fnReview(){
	isReviewWindowOpen=true;
	var assetType = '';
	var glEnrichId = '';	
	if(document.getElementById('txtAssetType')){
		assetType=document.getElementById('txtAssetType').value;
	}
	if(document.getElementById('txtGlEnrichId')){
		glEnrichId=document.getElementById('txtGlEnrichId').value;
	}
	var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
	var queryString='';
	queryString=queryString+'assettype='+assetType;
	queryString=queryString+'&glEnrichId='+glEnrichId;
	queryString=queryString+'&csrfPreventionSalt='+saltToken;
	
	if(document.getElementById('lightcontent')){
        var c=$('#lightcontent').attr('class');
     if(c!='white_overlaycontent ui-draggable expand' && c!='white_overlaycontent ui-draggable expand1' && c!='white_overlaycontent expand' && c!='white_overlaycontent expand1'){
        	$(".slidingDiv").slideToggle();
            $(this).toggleClass("expanded");
            if(screen.height<=768){
            	$('.white_overlaycontent').toggleClass("expand1");
            }else{
            	$('.white_overlaycontent').toggleClass("expand");
            }
    	}
    }
 	
     if(ajx_req1){
 	  	ajx_req1.abort();
    	}
 	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'reviewAssetType.html?'+queryString,
 		 	 type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
 		 	  beforeSend: function (){
		 	  		document.getElementById('lightcontentreview').style.display='none';
					document.getElementById('fadecontentreview').style.display='none';	
         		    showProgressBar();
      	 	  },complete: function (){
		          	hideProgressBar();
		        	document.getElementById('lightcontentreview').style.display='block';
					document.getElementById('fadecontentreview').style.display='block';
					$('.slidingDiv1 > .display1').dataTable( {
				 		"scrollY":"450px",
				 		"scrollCollapse": true,
				 		"paging": false,
				 		"searching": false,
				 		"info": false,
				 		"ordering": false,
				 		"destroy": false
				 	     });		
     	      },
 		 	  success: function(output) {
 			 	 if(output!="" && output!="0"){
 				 	 $('#lightcontentreview').html(output);
 			      }else{
 			 		 $('#lightcontentreview').html('<p style="padding:5px;color:red;">No Records Found.</p>');
 			      }
 	 			}
 		  });
}
function fnValidate(){
	if(!stringHasValue(document.getElementById('txtAssetType').value)){
		showAlert("<message:message code='assetType' javaScriptEscape='true' />", "<message:message code='alertPleaseentervalueforAssetType' javaScriptEscape='true' />", "error", 'txtAssetType');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtDescription').value)){
		showAlert("<message:message code='description' javaScriptEscape='true' />", "<message:message code='alertDescription' javaScriptEscape='true' />", "error", 'txtDescription');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtGlEnrichId').value)){
		showAlert("<message:message code='glEnrichId' javaScriptEscape='true' />", "<message:message code='alertGlEnrichId' javaScriptEscape='true' />", "error", 'txtGlEnrichId');
		return false;
	}
	if(document.getElementById('lstAssetCategory').value =='-1'){
		showAlert("<message:message code='assetCategory' javaScriptEscape='true' /> LCY", "<message:message code='alertPleaseentervalueforAssetCategory' javaScriptEscape='true' /> LCY", "error", 'lstAssetCategory');
		return false;
	}
	if(document.getElementById('lstAssetCategoryFcy').value =='-1'){
		showAlert("<message:message code='assetCategory' javaScriptEscape='true' /> FCY", "<message:message code='alertPleaseentervalueforAssetCategory' javaScriptEscape='true' /> FCY", "error", 'lstAssetCategoryFcy');
		return false;
	}
	if(document.getElementById('lstAssetStatus').value =='-1'){
		document.getElementById('lstAssetStatus').value = '0';
		$('#lstAssetStatus').trigger("liszt:updated");
	}
	return true;
}
function fnAdd(){
	if(fnValidate()){
		if(document.getElementById('lstAssetStatus').value != 0){
			$.msgBox({
			    title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertAdditionofonlyactiverecordisallowed' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstAssetStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstAssetStatus').focus(); }
			});
			return;
		}
		fnSubmitForm("addAssetType.html","frmAssetType");
	}
}
function fnModify(){
	if(fnValidate()){
		if(dbStatus == 9 && document.getElementById('lstAssetStatus').value == 9){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertCannotmodifyadeletedrecord' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstAssetStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstAssetStatus').focus(); }
			});			
			return false;
		}
		if(document.getElementById('lstRecordIndicator').value == 3){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertDeletePendingrecordscannotbemodified' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstAssetStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstAssetStatus').focus(); }
			});
			return false;
		}
		if(document.getElementById('lstAssetStatus').value == 9){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertDeleteStatuscannotbesetthroughModifyoption' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstAssetStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstAssetStatus').focus(); }
			});
			return false;
		}
		if ((!(dbStatus == 0)) && (!(document.getElementById('lstAssetStatus').value == 0))){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertModifyallowedonlyforActiveRecord' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstAssetStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstAssetStatus').focus(); }
			});
			return false;
		}
		if(document.getElementById('lstRecordIndicator').selectedItem && document.getElementById('lstRecordIndicator').value == 2 
				&& document.getElementById('lstAssetStatus').selectedItem && (document.getElementById('lstAssetStatus').value == 1 
						|| document.getElementById('lstAssetStatus').value == 9 || document.getElementById('lstAssetStatus').value == 2)){
			document.getElementById('lstAssetStatus').focus();
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertOnlyactiverecordisallowedforAddPending' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstAssetStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstAssetStatus').focus(); }
			});
			return false;
		}
		if(document.getElementById('lstRecordIndicator').value == 2 && document.getElementById('lstAssetStatus').value !=0){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertOnlyactiverecordisallowedforAddPending' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstAssetStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstAssetStatus').focus(); }
			});
			return false;
		}
		if(document.getElementById('lstRecordIndicator').selectedItem && document.getElementById('lstRecordIndicator').value == -1 
				&& document.getElementById('lstAssetStatus').value != 0){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertAdditionofonlyactiverecordisallowed' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstAssetStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstAssetStatus').focus(); }
			});
			return false;
		}
		fnSubmitForm("modifyAssetType.html","frmAssetType");
	}
}
function fnDelete(){
	if(fnValidate()){
		if (dbStatus == 9){
			$.msgBox({
			    title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertRecordhasalreadybeendeleted' javaScriptEscape='true' />",
			    type:"error"
			});			
			return false;
		}
		fnSubmitForm("deleteAssetType.html","frmAssetType");
	}
}
function fnApprove(){
	if(fnValidate()){
		fnSubmitForm("approveAssetType.html","frmAssetType");
	}
}
function fnReject(){
	if(fnValidate()){
		fnSubmitForm("rejectAssetType.html","frmAssetType");
	}
}
function fnSubmitVT(){
	sessionStorage.removeItem("popup");
	var output=document.getElementById('lightcontent').innerHTML;
	sessionStorage.setItem("popup",output);
	fnSubmitForm("queryAssetType.html","frmAssetType");
}
function fnClearGlEnrichId(){
	if(!stringHasValue(document.getElementById('txtGlEnrichId').value)){
		document.getElementById('txtGlEnrichIdDesc').value = "";	
	}
}
$(document).ready(function() {

	var cenH=$('#center').parent().height();
	var mvH=65;

	<% if("Clear".equalsIgnoreCase(actionType)){%>
		var dataH=cenH - 10+"px";
	<%}else{%>
		var dataH=cenH - mvH+"px";
		
	<%}%>
	$('#mainDiv').css('height',dataH);
});
</script>
<div id="mainDiv">
<form  action="post" name="frmAssetType" id="frmAssetType">
<input type="hidden" id="popup" name="popup"/>
<input type="hidden" id="idPreviousActionType" name="previousActionType"/>
<input type="hidden" name="dateCreation" value="<%=assetTypeVb.getDateCreation()%>"/>
<input type="hidden" name="dateLastModified" value="<%=assetTypeVb.getDateLastModified()%>"/>
<input type="hidden" name="maker" value="<%=assetTypeVb.getMaker()%>"/>
<input type="hidden" name="verifier" value="<%=assetTypeVb.getVerifier()%>"/>
<input type="hidden" name="csrfPreventionSalt" id="txtCsrfPreventionSalt" value="<c:out value='${csrfPreventionSalt}'/>"/>
<table border="0"  id="tableID"  width="100%" cellpadding="0" cellspacing="1">
<tbody>
	<tr>
		<td style="white-space:nowrap;"><message:message code="recordIndicator" /></td>
		<td style="white-space:nowrap;">
	       <select class='chosen-select' name="recordIndicator" id="lstRecordIndicator" style="width:248px;">
	       <option  value="-1"><message:message code="select" /></option>
	       <% for (Ctr = 0; Ctr < recordIArrayC.size(); Ctr++){
				vObjNumTab = (NumSubTabVb) recordIArrayC.get(Ctr);
				if (assetTypeVb.getRecordIndicator()== vObjNumTab.getNumSubTab()){%>
				<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
				<%}else{%>
				<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
				<%}}%>
				</select>
		</td>
		<td style="white-space:nowrap;"><message:message code="status" /></td>
		<td style="white-space:nowrap;">
				<select class='chosen-select' name="assetStatus" id="lstAssetStatus" style="width:300px;">
				<option value="-1"><message:message code="select" /></option>
				<% for (Ctr = 0; Ctr < statusArrayC.size(); Ctr++){
					vObjNumTab = (NumSubTabVb) statusArrayC.get(Ctr);
					if (assetTypeVb.getAssetStatus()== vObjNumTab.getNumSubTab()){%>
						<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
					<%}else{%>
						<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
					<%}}%>
				</select>
		</td>
	</tr>
	<tr>
		<td id="tdID" style="white-space:nowrap;"><message:message code="assetType" />&nbsp;<span style="color:red;">*</span></td>
		 <td id="tdID" style="white-space:nowrap;">
			<input type="text" style="width: 240px;text-transform: uppercase" autocomplete="off" size="25" 
			onblur="fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event,this);" onkeypress="return fnEnterAlphaNumber(event,this);" 
			maxlength="20" value="<%=assetTypeVb.getAssettype().trim()%>" id="txtAssetType" name="assettype" class=" x-form-text x-form-field">
		</td>
		<td id="tdID" style="white-space:nowrap;"><message:message code="description" /></td>
		 <td id="tdID" style="white-space:nowrap;">
			<input type="text" style="width: 293px;" autocomplete="off" size="25"  
			maxlength="45" value="<%=assetTypeVb.getDescription()%>" id="txtDescription" name="description" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>
	<td nowrap id="tdID"><message:message code="glEnrichId" />&nbsp;<span style="color:red;">*</span></td>
		 <td id="tdID">
			<input type="text" onblur=" fnEnterAlphaNumber(event, this);fnClearGlEnrichId()" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" maxlength="4" style="width: 240px;text-transform: uppercase" autocomplete="off" size="20" 
			class=" x-form-text x-form-field" value="<%=assetTypeVb.getGlEnrichId()%>" name="glEnrichId" id="txtGlEnrichId">
			<img src="resources/themes/images/nav_screen_23.png" id="imgGlEnrichId" class="magimg" onclick="fnGlEnrichId('txtGlEnrichId','txtGlEnrichIdDesc','<message:message code='glEnrichId' />')"/>
	</td>
	<td nowrap id="tdID"><message:message code="description" /></td>
		 <td id="tdID">
			<input type="text"  style="width: 293px;" autocomplete="off" size="25" 
			maxlength="45" readonly="readonly" value="<%=assetTypeVb.getGlEnrichIdDescription()!=null?assetTypeVb.getGlEnrichIdDescription():""%>" id="txtGlEnrichIdDesc" name="glEnrichIdDescription" class=" x-form-text x-form-field">
	</td>
	</tr>
	<tr>
	<td id="tdID" style="white-space:nowrap;"><message:message code="assetCategory" /> LCY</td>
		 <td id="tdID" style="white-space:nowrap;">
				<select class='chosen-select' name="assetCategory" id="lstAssetCategory" style="width:248px;">
				<option value="-1"><message:message code="select" /></option>
				<% for (Ctr = 0; Ctr < categoryAC.size(); Ctr++){
					vObjAlphaTab = (AlphaSubTabVb) categoryAC.get(Ctr);
					if (assetTypeVb.getAssetCategory().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
						<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
					<%}else{%>
						<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
					<%}}%>
				</select>
		</td>
		<td id="tdID" style="white-space:nowrap;"><message:message code="assetCategory" /> FCY</td>
		 <td id="tdID" style="white-space:nowrap;">
				<select class='chosen-select' name="assetCategoryFcy" id="lstAssetCategoryFcy" style="width:300px;">
				<option value="-1"><message:message code="select" /></option>
				<% for (Ctr = 0; Ctr < categoryAC.size(); Ctr++){
					vObjAlphaTab = (AlphaSubTabVb) categoryAC.get(Ctr);
					if (assetTypeVb.getAssetCategoryFcy().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
						<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
					<%}else{%>
						<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
					<%}}%>
				</select>
		</td>
	</tr>
</table>	
	<% if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length() > 0){
		if("F".equalsIgnoreCase(strSeverity)){%>
			<script>
			actionType = '<%=ValidationUtil.isValid(assetTypeVb.getPreviousActionType())? assetTypeVb.getPreviousActionType() : actionType%>';
			<%if(exceptionCode.getErrorCode()==16){%>
				actionType = 'Delete';
			<%}%>
			showAlert("<message:message code='error' javaScriptEscape='true' />", "<%=strResult%>", "error", '');			
			</script>
	<%}else if("S".equalsIgnoreCase(strSeverity)){%>
			<script>
				$.msgBox({
				    title:"<message:message code='success' javaScriptEscape='true'/>",
				    content:"<%=strResult%>"
				});
				var limit = document.frmAssetType.elements.length;
				for (i=0;i<limit;i++) {
					document.frmAssetType.elements[i].disabled = true;
				}
			</script>
	<%}}%>
	<%if(("S".equalsIgnoreCase(strSeverity) && actionType!="Clear") || ("F".equalsIgnoreCase(strSeverity) && actionType!="Clear" && actionType!="Add")){ %>
	<script type="text/javascript">
		disableKeyFields(true);
	</script>
	<% }%>
	<script type="text/javascript">
	$(function() {
		$('#txtDateLastBackup').datepick();
	});
	fnUpdateRestrication();
	document.getElementById('idPreviousActionType').value = actionType;
</script>
</form>
</div> 
<%if (actionType.equals("Clear") != true && (strSeverity == "S" || strSeverity == "")) {%>
 		<div width="100%" id="divMakerVerifier1">
		<div id="divMakerVerifierInner">
				<table border="0"  cellpadding="0" cellspacing="0"  id="makerTable1" width="98%">
					<tr style="background-color: #C9D8EB;">
						<td nowrap width="43.3%" style="padding-left:10px;padding-top:3px;padding-bottom:3px;">
							<b><message:message code="maker"/>&nbsp;&nbsp;&nbsp;:&nbsp;&nbsp;</b>
							<% if (assetTypeVb.getMaker() != 0){%> <%=assetTypeVb.getMaker()%> 
							<input type="hidden" name="htxtmainverifier" value="<%=assetTypeVb.getMaker()%>"/><%}%>					
						</td>
						<td nowrap width="33.3%" style="padding-top:3px;padding-bottom:3px;">
							<b><message:message code="name"/>&nbsp;:&nbsp;&nbsp;</b>
							<% if (assetTypeVb.getMaker() != 0){%> <%=assetTypeVb.getMakerName()%> <%}%>
							<input type="hidden" name="makerName" value="<%=assetTypeVb.getMakerName()%>"/>
						</td>
						<td nowrap style="float: right;padding-top:3px;padding-bottom:3px; padding-right: 10px;">
							<div style="width:190px;text-align: left;">
								<b><message:message code="dateCreated"/>&nbsp;&nbsp;:&nbsp;&nbsp;</b>
								<%=assetTypeVb.getDateCreation()%>
								<input type="hidden" name="dateCreation" value="<%=assetTypeVb.getDateCreation()%>"/>
							</div>
						</td>
					</tr>
			</table>
			<table border="0"  cellpadding="0" cellspacing="0"  id="makerTable1" width="98%">
					<tr style="background-color: #C9D8EB;">
					<td nowrap width="43.3%" style="padding-left:10px;padding-top:3px;padding-bottom:3px;">
						<b><message:message code="verifier" />&nbsp;:&nbsp;&nbsp;</b>
						<%if (assetTypeVb.getVerifier() != 0){%> <%=assetTypeVb.getVerifier()%> 
						<input type="hidden" name="htxtmainverifier" value="<%=assetTypeVb.getVerifier()%>"/><%}%>					
					</td>
					<td nowrap width="33.3%" style="padding-top:3px;padding-bottom:3px;">
						<b><message:message code="name" />&nbsp;:&nbsp;&nbsp;</b>
						<% if (assetTypeVb.getVerifier() != 0){%> <%=assetTypeVb.getVerifierName()%> <%}%>
						<input type="hidden" name="verifierName" value="<%=assetTypeVb.getVerifierName()%>"/>
					</td>
					<td nowrap style="float: right;padding-top:3px;padding-bottom:3px; padding-right: 10px;">
						<div style="width:190px;text-align: left;">
							<b><message:message code="dateModified" />&nbsp;:&nbsp;&nbsp;</b>
							<%=assetTypeVb.getDateLastModified()%>
							<input type="hidden" name="dateLastModified" value="<%=assetTypeVb.getDateLastModified()%>"/>
						</div>
					</td>
					</tr>
			</table>
		</div>
  </div>
	<%}%>

<div id="lightcontentreview" class="white_overlaycontentreview">
		<div class="wowwindow-controlbar">
			<div onclick="lightclosereview();" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
			<span class="wowwindow-title"><message:message code="review" /></span>
		</div>
		<div class="slidingDivreview" style="display: block;background-color:#000;height:500px;width:560px;">
		</div>
	</div>
	<div id="fadecontentreview" class="black_overlaycontentreview"></div>
	
	
<div id="lightcontent" class="white_overlaycontent">
	<div class="wowwindow-controlbar">
		<div onclick="lightclose();" title="<message:message code="clickToClose"/>"  style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
		<div id="show_hide" title="<message:message code="clickToMinimize"/>" style="margin-top:5px;cursor:pointer;" class="x-tool x-tool-toggle "></div>
		<span class="wowwindow-title"><message:message code="assetType" /> <message:message code="query" /></span>
	</div>
	<div class="slidingDiv" style="display: block;background-color:#000;height:500px;width:560px;">
	</div>
</div>
<div id="fadecontent" class="black_overlaycontent"></div>
<%if(queryPopupLength >2){%>
	<script>
	if(sessionStorage.getItem("popup")!=''){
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
  </script>