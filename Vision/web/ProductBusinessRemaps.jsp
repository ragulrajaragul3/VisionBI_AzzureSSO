<%@page import="com.vision.util.ValidationUtil"%>
<%@include file="taglib_includes.jsp" %>
<%@include file="MagnifierFunction.jsp"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@page import="com.vision.wb.ProductBusinessRemapsWb"%>
<%@page import="com.vision.wb.VisionVariablesWb"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.vb.ProductBusinessRemapsVb"%>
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
	ProductBusinessRemapsVb productBusinessRemapsVb = null;
	NumSubTabVb vObjNumTab   = null;
	AlphaSubTabVb vObjAlphaTab = null;
	ArrayList statusArrayC = null;
	ArrayList recordIArrayC = null;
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
		}		
	}
	if("Clear".equalsIgnoreCase(actionType)){
		productBusinessRemapsVb = new ProductBusinessRemapsVb();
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
		productBusinessRemapsVb = (ProductBusinessRemapsVb)exceptionCode.getOtherInfo();
		actionType = exceptionCode.getActionType();
	}
	if(request.getAttribute("QueryResults") != null){
		List queryList = (ArrayList)request.getAttribute("QueryResults");
		actionType = (String)queryList.get(0);
		exceptionCode = (ExceptionCode)queryList.get(1);
		productBusinessRemapsVb = (ProductBusinessRemapsVb)exceptionCode.getOtherInfo();
		if(exceptionCode.getErrorCode()==16){
			strSeverity = "F";
			strResult = exceptionCode.getErrorMsg();
		}
	}
	String popup  ="";
	%>
<script type="text/javascript" src="js/jquery.dataTables.js"></script>
<script>
var dbStatus = '<%=productBusinessRemapsVb.getDbStatus()%>';
screenVerificationReqd = '<%=productBusinessRemapsVb.isVerificationRequired()%>';
actionType = '<%=actionType%>';
actionSeverity = 'S';
recordMaker = '<%=productBusinessRemapsVb.getMaker()%>';
recordIndicator = '<%=productBusinessRemapsVb.getRecordIndicator()%>';
actionSeverity = '<%=strSeverity%>';
function fnUpdateRestrication(){
	if(stringHasValue(updateRestOucAttribute)){
		document.frmProductBusinessRemaps.txtGlProduct.value = updateRestOucAttribute;
		document.frmProductBusinessRemaps.txtGlProduct.disabled = true;
		document.frmProductBusinessRemaps.txtBusinessGroup.value = updateRestOucAttribute;
		document.frmProductBusinessRemaps.txtBusinessGroup.disabled = true;
		$("#imgtxtGlProduct").removeAttr('onclick');
		$("#imgtxtGlProduct").css('cursor','default');
		$("#imgtxtBusinessGroup").removeAttr('onclick');
		$("#imgtxtBusinessGroup").css('cursor','default');
	}
}
function disableKeyFields(disableValue){
document.frmProductBusinessRemaps.txtGlProduct.disabled = disableValue;
document.frmProductBusinessRemaps.txtBusinessGroup.disabled = disableValue;
if(disableValue == true){
	$("#imgtxtGlProduct").removeAttr('onclick');
	$("#imgtxtGlProduct").css('cursor','default');
	$("#imgtxtBusinessGroup").removeAttr('onclick');
	$("#imgtxtBusinessGroup").css('cursor','default');
}
if(disableValue == false){
	$("#imgtxtGlProduct").css('cursor','pointer');
	$("#imgtxtGlProduct").attr( "onclick", "fnProducts('txtGlProduct', 'txtGlProductDesc', '<message:message code='GlProduct' />','0')");
	$("#imgtxtBusinessGroup").css('cursor','pointer');
	$("#imgtxtBusinessGroup").attr( "onclick", "fnOucAttribute('txtBusinessGroup','txtBusinessGroupDesc','13','<message:message code='BusinessGroup' />') ");
    
}
document.frmProductBusinessRemaps.lstRecordIndicator.disabled = disableValue;
$('#lstRecordIndicator').trigger("liszt:updated");
}
function fnClear(){
$("#txtCsrfPreventionSalt").prop("disabled",false);
	fnSubmitForm("clearProductBusinessRemaps.html","frmProductBusinessRemaps");
}
function fnCopy(){
	document.getElementById('idPreviousActionType').value = 'Copy';
	if(document.getElementById("divMakerVerifier1")){
		document.getElementById("divMakerVerifier1").style.display='none';
	}
	fnSetProfile('<%=productBusinessRemapsVb.getRecordIndicator() == -1 ? 0 : productBusinessRemapsVb.getRecordIndicator()%>','Copy','<%=productBusinessRemapsVb.isVerificationRequired()%>','<%=productBusinessRemapsVb.getMaker()%>',currentMaker, pAdd, pModify, pDelete, pInquiry, pVerification, actionSeverity);	
	disableKeyFields(false);
}
var ajx_req1;
function fnQuery(){
	document.getElementById('lightcontentreview').style.display='none';
	document.getElementById('fadecontentreview').style.display='none';
	<%if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length()>0){%>
		sessionStorage.removeItem("popup");
		disableKeyFields(false);
			$("#txtCsrfPreventionSalt").prop("disabled",false);
		fnSubmitForm("queryProductBusinessRemaps.html","frmProductBusinessRemaps");	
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
		queryString = $("#frmProductBusinessRemaps").serialize();
	    if(ajx_req1){
		  	ajx_req1.abort();
	   	}
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'queryPopupProductBusinessRemaps.html?'+queryString,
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
	var glProduct = '';
	var businessGroup = '';	
	if(document.getElementById('txtGlProduct')){
		glProduct=document.getElementById('txtGlProduct').value;
	}
	if(document.getElementById('txtBusinessGroup')){
		businessGroup=document.getElementById('txtBusinessGroup').value;
	}	
	var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
	var queryString='';
	queryString=queryString+'glProduct='+glProduct;
	queryString=queryString+'&businessGroup='+businessGroup;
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
 	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'reviewProductBusinessRemaps.html?'+queryString,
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
	if(!stringHasValue(document.getElementById('txtGlProduct').value)){
		$.msgBox({
			title:"<message:message code='GlProduct' javaScriptEscape='true' />",
		    content:"<message:message code='alertGlProduct' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('txtGlProduct').focus(); }
		});
		return false;
	}
	if(!stringHasValue(document.getElementById('txtBusinessGroup').value)){
		$.msgBox({
			title:"<message:message code='BusinessGroup' javaScriptEscape='true' />",
		    content:"<message:message code='alertBusinessGroup' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('txtBusinessGroup').focus(); }
		});
		return false;
	}
	if(!stringHasValue(document.getElementById('txtProduct').value)){
		$.msgBox({
			title:"<message:message code='product' javaScriptEscape='true' />",
		    content:"<message:message code='alertProduct' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('txtProduct').focus(); }
		});
		return false;
	}
	if(document.getElementById('lstProdBusmapStatus').value =='-1'){
		document.getElementById('lstProdBusmapStatus').value = '0';
		$('#lstProdBusmapStatus').trigger("liszt:updated");
	}
	return true;
}
function fnAdd(){
	if(fnValidate()){
		if(document.getElementById('lstProdBusmapStatus').value != 0){
			$.msgBox({
			    title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertAdditionofonlyactiverecordisallowed' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstProdBusmapStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstProdBusmapStatus').focus(); }
			});
			return;
		}
		fnSubmitForm("addProductBusinessRemaps.html","frmProductBusinessRemaps");
	}
}
function fnModify(){
	if(fnValidate()){
		if(dbStatus == 9 && document.getElementById('lstProdBusmapStatus').value == 9){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertCannotmodifyadeletedrecord' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstProdBusmapStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstProdBusmapStatus').focus(); }
			});			
			return false;
		}
		if(document.getElementById('lstRecordIndicator').value == 3){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertDeletePendingrecordscannotbemodified' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstProdBusmapStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstProdBusmapStatus').focus(); }
			});
			return false;
		}
		if(document.getElementById('lstProdBusmapStatus').value == 9){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertDeleteStatuscannotbesetthroughModifyoption' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstProdBusmapStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstProdBusmapStatus').focus(); }
			});
			return false;
		}
		if ((!(dbStatus == 0)) && (!(document.getElementById('lstProdBusmapStatus').value == 0))){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertModifyallowedonlyforActiveRecord' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstProdBusmapStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstProdBusmapStatus').focus(); }
			});
			return false;
		}
		if(document.getElementById('lstRecordIndicator').selectedItem && document.getElementById('lstRecordIndicator').value == 2 
				&& document.getElementById('lstProdBusmapStatus').selectedItem && (document.getElementById('lstProdBusmapStatus').value == 1 
						|| document.getElementById('lstProdBusmapStatus').value == 9 || document.getElementById('lstProdBusmapStatus').value == 2)){
			document.getElementById('lstProdBusmapStatus').focus();
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertOnlyactiverecordisallowedforAddPending' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstProdBusmapStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstProdBusmapStatus').focus(); }
			});
			return false;
		}
		if(document.getElementById('lstRecordIndicator').value == 2 && document.getElementById('lstProdBusmapStatus').value !=0){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertOnlyactiverecordisallowedforAddPending' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstProdBusmapStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstProdBusmapStatus').focus(); }
			});
			return false;
		}
		if(document.getElementById('lstRecordIndicator').selectedItem && document.getElementById('lstRecordIndicator').value == -1 
				&& document.getElementById('lstProdBusmapStatus').value != 0){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertAdditionofonlyactiverecordisallowed' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstProdBusmapStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstProdBusmapStatus').focus(); }
			});
			return false;
		}
		fnSubmitForm("modifyProductBusinessRemaps.html","frmProductBusinessRemaps");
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
		fnSubmitForm("deleteProductBusinessRemaps.html","frmProductBusinessRemaps");
	}
}
function fnApprove(){
	if(fnValidate()){
		fnSubmitForm("approveProductBusinessRemaps.html","frmProductBusinessRemaps");
	}
}
function fnReject(){
	if(fnValidate()){
		fnSubmitForm("rejectProductBusinessRemaps.html","frmProductBusinessRemaps");
	}
}
function checkBoxDisableYes(chkObj){
	var name = chkObj.id;
	document.getElementById(name).value="";
	document.getElementById(name).value="N";
}
function fnClearCheckBox(chkObj){
   document.getElementById(chkObj).value="";
   document.getElementById(chkObj).value="Y";
}
function checkBoxDisableNo(chkObj){
	   var name = chkObj.id;
	   document.getElementById(name).value="";
	   document.getElementById(name).value="Y";
}
function fnSubmitVT(){
	sessionStorage.removeItem("popup");
	var output=document.getElementById('lightcontent').innerHTML;
	sessionStorage.setItem("popup",output);
	fnSubmitForm("queryProductBusinessRemaps.html","frmProductBusinessRemaps");
}
function fnGlProduct(){
	if(!stringHasValue(document.getElementById('txtGlProduct').value)){
		document.getElementById('txtGlProductDesc').value = "";	
	}
}
function fnBusinessGroup(){
	if(!stringHasValue(document.getElementById('txtBusinessGroup').value)){
		document.getElementById('txtBusinessGroupDesc').value = "";	
	}
}
function fnProduct(){
	if(!stringHasValue(document.getElementById('txtProduct').value)){
		document.getElementById('txtProductDesc').value = "";	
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
<form  action="post" name="frmProductBusinessRemaps" id="frmProductBusinessRemaps">
<input type="hidden" id="popup" name="popup"/>
<input type="hidden" id="idPreviousActionType" name="previousActionType"/>
<input type="hidden" name="dateCreation" value="<%=productBusinessRemapsVb.getDateCreation()%>"/>
<input type="hidden" name="dateLastModified" value="<%=productBusinessRemapsVb.getDateLastModified()%>"/>
<input type="hidden" name="maker" value="<%=productBusinessRemapsVb.getMaker()%>"/>
<input type="hidden" name="verifier" value="<%=productBusinessRemapsVb.getVerifier()%>"/>
<input type="hidden" name="csrfPreventionSalt" id="txtCsrfPreventionSalt" value="<c:out value='${csrfPreventionSalt}'/>"/>
<table border="0"  id="tableID"  width="100%" cellpadding="0" cellspacing="1">
<tbody>
	<tr>
		<td nowrap><message:message code="recordIndicator" /></td>
		<td >
	       <select class='chosen-select' name="recordIndicator" id="lstRecordIndicator" style="width:189px;">
	       <option name="recordIndicator" value="-1"><message:message code="select"/></option>
	       <% for (Ctr = 0; Ctr < recordIArrayC.size(); Ctr++){
				vObjNumTab = (NumSubTabVb) recordIArrayC.get(Ctr);
				if (productBusinessRemapsVb.getRecordIndicator()== vObjNumTab.getNumSubTab()){%>
				<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
				<%}else{%>
				<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
				<%}}%>
				</select>
		</td>
	</tr>
	<tr>
		<td id="tdID" nowrap><message:message code="status" /></td>
		<td id="tdID">
				<select class='chosen-select' name="prodBusmapStatus" id="lstProdBusmapStatus" style="width:189px;">
				<option name="prodBusmapStatus" value="-1"><message:message code="select"/></option>
				<% for (Ctr = 0; Ctr < statusArrayC.size(); Ctr++){
					vObjNumTab = (NumSubTabVb) statusArrayC.get(Ctr);
					if (productBusinessRemapsVb.getProdBusmapStatus()== vObjNumTab.getNumSubTab()){%>
						<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
					<%}else{%>
						<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
					<%}}%>
				</select>
		</td>
	</tr>
	<tr>
		<td nowrap="" id="tdID"><message:message code="GlProduct" />&nbsp;<span style="color:red;">*</span></td>
		 <td id="tdID">
			<input type="text" style="width: 180px;text-transform: uppercase" autocomplete="off" size="25" 
			onblur="fnEnterAlphaNumber(event, this);fnGlProduct()" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
			maxlength="8" value="<%=productBusinessRemapsVb.getGlProduct()%>" id="txtGlProduct" name="glProduct" class=" x-form-text x-form-field"/>
			<img src="resources/themes/images/nav_screen_23.png" id="imgtxtGlProduct" class="magimg" onclick="fnProducts('txtGlProduct', 'txtGlProductDesc', '<message:message code='GlProduct' />','0')" />

		</td>
		<td nowrap="" id="tdID"><message:message code="glCodeDesc" /></td>
		 <td id="tdID">
			<input type="text" style="width: 375px;" autocomplete="off" size="25" readonly="readonly"
			maxlength="45" value="<%=productBusinessRemapsVb.getGlCodeDesc()%>" id="txtGlProductDesc" name="glCodeDesc" class=" x-form-text x-form-field"/>
		</td>
	</tr>
	<tr>
		<td nowrap="" id="tdID"><message:message code="BusinessGroup" />&nbsp;<span style="color:red;">*</span></td>
		 <td id="tdID">
			<input type="text" style="width: 180px;text-transform: uppercase;" autocomplete="off" size="25" 
			onblur="fnEnterAlphaNumber(event, this);fnBusinessGroup()" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
			maxlength="10" value="<%=productBusinessRemapsVb.getBusinessGroup()%>" id="txtBusinessGroup" name="businessGroup" class=" x-form-text x-form-field"/>
			<img src="resources/themes/images/nav_screen_23.png" id="imgtxtBusinessGroup" class="magimg" onclick="fnOucAttribute('txtBusinessGroup','txtBusinessGroupDesc','13','<message:message code='BusinessGroup' />')" />

		</td>
		<td nowrap="" id="tdID"><message:message code="BusinessGroupDesc" /></td>
		 <td id="tdID">
			<input type="text" style="width: 375px;" autocomplete="off" size="25" readonly="readonly"
			maxlength="45" value="<%=productBusinessRemapsVb.getBusinessGroupDesc()%>" id="txtBusinessGroupDesc" name="businessGroupDesc" class=" x-form-text x-form-field"/>
		</td>
	</tr>
	<tr>
		<td nowrap="" id="tdID"><message:message code="product" /></td>
		 <td id="tdID">
			<input type="text" style="width: 180px;text-transform: uppercase" autocomplete="off" size="25" 
			onblur="fnEnterAlphaNumber(event, this);fnProduct()" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
			maxlength="10" value="<%=productBusinessRemapsVb.getProduct()%>" id="txtProduct" name="product" class=" x-form-text x-form-field"/>
			<img src="resources/themes/images/nav_screen_23.png" class="magimg" onclick="fnProducts('txtProduct', 'txtProductDesc','<message:message code='product' />','0')" />

		</td>
		<td nowrap="" id="tdID"><message:message code="productDesc" /></td>
		 <td id="tdID">
			<input type="text" style="width: 375px;" autocomplete="off" size="25" readonly="readonly"
			maxlength="45" value="<%=productBusinessRemapsVb.getProductDesc()!=null?productBusinessRemapsVb.getProductDesc():""%>" id="txtProductDesc" name="productDesc" class=" x-form-text x-form-field"/>
		</td>
	</tr>
	</tbody>
</table>
	<% if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length() > 0){
		if("F".equalsIgnoreCase(strSeverity)){%>
			<script>
			actionType = '<%=productBusinessRemapsVb.getPreviousActionType()%>';
			<%if(exceptionCode.getErrorCode()==16){%>
			actionType = 'Delete';
		    <%}%>
			$.msgBox({
					title:"<message:message code='error' javaScriptEscape='true' />",
				    content:"<%=strResult%>",
				    type:"error"
				});
			</script>	
	<%}else if("S".equalsIgnoreCase(strSeverity)){%>
			<script>
				$.msgBox({
				    title:"<message:message code='success' javaScriptEscape='true'/>",
				    content:"<%=strResult%>"
				});
				var limit = document.frmProductBusinessRemaps.elements.length;
				for (i=0;i<limit;i++) {
					document.frmProductBusinessRemaps.elements[i].disabled = true;
				}
			</script>
	<%}}%>
	<% if(!"Clear".equalsIgnoreCase(actionType) && ("S".equalsIgnoreCase(strSeverity))){%>
	<script language="JavaScript">
		disableKeyFields(true);
	</script>
	<% }%>
	<script type="text/javascript">
	$(function() {
		$('#txtDateLastBackup').datepick();
	});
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
							<% if (productBusinessRemapsVb.getMaker() != 0){%> <%=productBusinessRemapsVb.getMaker()%> 
							<input type="hidden" name="htxtmainverifier" value="<%=productBusinessRemapsVb.getMaker()%>"/><%}%>					
						</td>
						<td nowrap width="33.3%" style="padding-top:3px;padding-bottom:3px;">
							<b><message:message code="name"/>&nbsp;:&nbsp;&nbsp;</b>
							<% if (productBusinessRemapsVb.getMaker() != 0){%> <%=productBusinessRemapsVb.getMakerName()%> <%}%>
							<input type="hidden" name="makerName" value="<%=productBusinessRemapsVb.getMakerName()%>"/>
						</td>
						<td nowrap style="float: right;padding-top:3px;padding-bottom:3px; padding-right: 10px;">
							<div style="width:190px;text-align: left;">
								<b><message:message code="dateCreated"/>&nbsp;&nbsp;:&nbsp;&nbsp;</b>
								<%=productBusinessRemapsVb.getDateCreation()%>
								<input type="hidden" name="dateCreation" value="<%=productBusinessRemapsVb.getDateCreation()%>"/>
							</div>
						</td>
					</tr>
			</table>
			<table border="0"  cellpadding="0" cellspacing="0"  id="makerTable1" width="98%">
					<tr style="background-color: #C9D8EB;">
					<td nowrap width="43.3%" style="padding-left:10px;padding-top:3px;padding-bottom:3px;">
						<b><message:message code="verifier" />&nbsp;:&nbsp;&nbsp;</b>
						<%if (productBusinessRemapsVb.getVerifier() != 0){%> <%=productBusinessRemapsVb.getVerifier()%> 
						<input type="hidden" name="htxtmainverifier" value="<%=productBusinessRemapsVb.getVerifier()%>"/><%}%>					
					</td>
					<td nowrap width="33.3%" style="padding-top:3px;padding-bottom:3px;">
						<b><message:message code="name" />&nbsp;:&nbsp;&nbsp;</b>
						<% if (productBusinessRemapsVb.getVerifier() != 0){%> <%=productBusinessRemapsVb.getVerifierName()%> <%}%>
						<input type="hidden" name="verifierName" value="<%=productBusinessRemapsVb.getVerifierName()%>"/>
					</td>
					<td nowrap style="float: right;padding-top:3px;padding-bottom:3px; padding-right: 10px;">
						<div style="width:190px;text-align: left;">
							<b><message:message code="dateModified" />&nbsp;:&nbsp;&nbsp;</b>
							<%=productBusinessRemapsVb.getDateLastModified()%>
							<input type="hidden" name="dateLastModified" value="<%=productBusinessRemapsVb.getDateLastModified()%>"/>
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
		<span class="wowwindow-title"><message:message code="partialGlTranslationQuery" /></span>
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