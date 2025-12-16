<%@page import="com.vision.util.ValidationUtil"%>
<%@include file="taglib_includes.jsp" %>
<%@include file="MagnifierFunction.jsp"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@page import="com.vision.vb.ProductCodesVb"%>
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
	ProductCodesVb vObjMain = null;
	NumSubTabVb vObjNumTab   = null;
	ArrayList arrListTableStatus = null;
	ArrayList arrListRecordIndicator = null;
	ExceptionCode exceptionCode = null;
	HttpSession httpses = request.getSession();
	int queryPopupLength = -1;
	if(session.getAttribute("QueryPopupResult")!=null){
		String listResult =(String) session.getAttribute("QueryPopupResult");
		queryPopupLength = Integer.parseInt(listResult);
	}
	if(httpses.getAttribute("pageLoadValues") != null){
		List list = (ArrayList)httpses.getAttribute("pageLoadValues");
		if (list != null && list.size()>0){
			arrListTableStatus = (ArrayList) list.get(0);
			arrListRecordIndicator = (ArrayList) list.get(1);
		}		
	}
	if("Clear".equalsIgnoreCase(actionType)){
		vObjMain = new ProductCodesVb();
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
		vObjMain = (ProductCodesVb)exceptionCode.getOtherInfo();
		actionType = exceptionCode.getActionType();
	}
	if(request.getAttribute("QueryResults") != null){
		List queryList = (ArrayList)request.getAttribute("QueryResults");
		actionType = (String)queryList.get(0);
		exceptionCode = (ExceptionCode)queryList.get(1);
		vObjMain = (ProductCodesVb)exceptionCode.getOtherInfo();
		if(exceptionCode.getErrorCode()==16){
			strSeverity = "F";
			strResult = exceptionCode.getErrorMsg();
		}
	}
	String popup  ="";
	%>
<script type="text/javascript" src="js/jquery.dataTables.js"></script>
<script>
var dbStatus = '<%=vObjMain.getDbStatus()%>';
screenVerificationReqd = '<%=vObjMain.isVerificationRequired()%>';
actionType = '<%=actionType%>';
recordMaker = '<%=vObjMain.getMaker()%>';
recordIndicator = '<%=vObjMain.getRecordIndicator()%>';
actionSeverity = '<%=strSeverity%>';
function disableKeyFields(disableValue){
	document.frmProductCodes.txtProduct.disabled = disableValue;
	document.frmProductCodes.lstRecordIndicator.disabled = disableValue;
	$('#lstRecordIndicator').trigger("liszt:updated");
}
function fnClear(){
$("#txtCsrfPreventionSalt").prop("disabled",false);
	fnSubmitForm("clearProductCodes.html","frmProductCodes");
}
function fnCopy(){
	document.getElementById('idPreviousActionType').value = 'Copy';
	if(document.getElementById("divMakerVerifier1")){
		document.getElementById("divMakerVerifier1").style.display='none';
	}
	fnSetProfile('<%=vObjMain.getRecordIndicator() == -1 ? 0 : vObjMain.getRecordIndicator()%>','Copy','<%=vObjMain.isVerificationRequired()%>','<%=vObjMain.getMaker()%>',currentMaker, pAdd, pModify, pDelete, pInquiry, pVerification, actionSeverity);	
	disableKeyFields(false);
}
var ajx_req1;
function fnQuery(){
	var txtproductCodesTemp = $('#txtProduct').val();
	var txtproductCodesTemp1 = txtproductCodesTemp.toUpperCase();
	$('#txtProduct').val(txtproductCodesTemp1);
	document.getElementById('lightcontentreview').style.display='none';
	document.getElementById('fadecontentreview').style.display='none';
	document.getElementById('lightcontentreviewLevel').style.display='none';
	document.getElementById('fadecontentreviewLevel').style.display='none';
	document.getElementById('lightcontentSelection').style.display='none';
	document.getElementById('fadecontentSelection').style.display='none';
	<%if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length()>0){%>
		sessionStorage.removeItem("popup");
		disableKeyFields(false);
		$("#txtCsrfPreventionSalt").prop("disabled",false);
		fnSubmitForm("queryProductCodes.html","frmProductCodes");	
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
		var txtproductCodesTemp = $('#txtProduct').val();
		var txtproductCodesTemp1 = txtproductCodesTemp.toUpperCase();
		queryString = $("#frmProductCodes").serialize();
		document.getElementById('lightcontent').style.display='block';
		document.getElementById('fadecontent').style.display='block';		
	    if(ajx_req1){
		  	ajx_req1.abort();
	   	}
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'queryPopupProductCodes.html?'+queryString,
		 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		 	  beforeSend: function (){
		 	  		document.getElementById('lightcontent').style.display='none';
					document.getElementById('fadecontent').style.display='none';	
	         	    showProgressBar();
	      	  },complete: function (){
			       	hideProgressBar();
			       	document.getElementById('lightcontent').style.display='block';
					document.getElementById('fadecontent').style.display='block';		
	      	  },success: function(output) {
			 	 if(output!="" && output!="0"){
				 	 sessionStorage.setItem("popup",output);
				 	 $('#lightcontent').html(output);
			      }else{
			 		  $('#lightcontent').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/></p>');
			      }
	 			}
		  });
}
function fnReview(){
	isReviewWindowOpen=true;
	var product = '';
	if(document.getElementById('txtProduct')){
		product=document.getElementById('txtProduct').value;
	}
	var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
	var queryString='';
	queryString=queryString+'product='+product;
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
 	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'reviewProductCodes.html?'+queryString,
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
 			 		 $('#lightcontentreview').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/></p>');
 			      }
 	 			}
 		  });
}

function fnValidate()  {
	if(!stringHasValue(document.getElementById('txtProduct').value)){
		showAlert("<message:message code='product' javaScriptEscape='true' />", "<message:message code='alertProduct' javaScriptEscape='true' />", "error", 'txtProduct');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtProductShortDesc').value)){
		showAlert("<message:message code='productShortDesc' javaScriptEscape='true' />", "<message:message code='alertProductShortDesc' javaScriptEscape='true' />", "error", 'txtProductShortDesc');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtProductDescription').value)){
		showAlert("<message:message code='productDesc' javaScriptEscape='true' />", "<message:message code='alertProductDesc' javaScriptEscape='true' />", "error", 'txtProductDescription');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtProductSuperGroup').value)){
		showAlert("<message:message code='productSuperGroup' javaScriptEscape='true' />", "<message:message code='alertProductSuperGroup' javaScriptEscape='true' />", "error", 'txtProductSuperGroup');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtProductLevel1').value)){
		showAlert("<message:message code='productLevel01' javaScriptEscape='true' />", "<message:message code='alertProductLevel1' javaScriptEscape='true' />", "error", 'txtProductLevel1');
		return false;
	}
	if(document.getElementById('productStatus').value =='-1'){
		document.getElementById('productStatus').value = '0';
		$('#productStatus').trigger("liszt:updated");
	}
	return true;
}
function fnAdd(){
	 if(fnValidate()){
		if(document.getElementById('productStatus').value != 0){
			$.msgBox({
			    title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertAdditionofonlyactiverecordisallowed' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#productStatus').chosen().trigger("liszt:activate");
			    document.getElementById('productStatus').focus(); }
			});
			return;
		} 
		fnSubmitForm("addProductCodes.html","frmProductCodes");
	}
}
function fnModify(){
	if(fnValidate()){
		if(dbStatus == 9 && document.getElementById('productStatus').value == 9){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertCannotmodifyadeletedrecord' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#productStatus').chosen().trigger("liszt:activate");
			    document.getElementById('productStatus').focus(); }
			});			
			return false;
		}
		if(document.getElementById('lstRecordIndicator').value == 3){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertDeletePendingrecordscannotbemodified' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#productStatus').chosen().trigger("liszt:activate");
			    document.getElementById('productStatus').focus(); }
			});
			return false;
		}
		if(document.getElementById('productStatus').value == 9){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertDeleteStatuscannotbesetthroughModifyoption' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#productStatus').chosen().trigger("liszt:activate");
			    document.getElementById('productStatus').focus(); }
			});
			return false;
		}
		if ((!(dbStatus == 0)) && (!(document.getElementById('productStatus').value == 0))){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertModifyallowedonlyforActiveRecord' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#productStatus').chosen().trigger("liszt:activate");
			    document.getElementById('productStatus').focus(); }
			});
			return false;
		}
		if(document.getElementById('lstRecordIndicator').selectedItem && document.getElementById('lstRecordIndicator').value == 2 
				&& document.getElementById('productStatus').selectedItem && (document.getElementById('productStatus').value == 1 
						|| document.getElementById('productStatus').value == 9 || document.getElementById('productStatus').value == 2)){
			document.getElementById('productStatus').focus();
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertOnlyactiverecordisallowedforAddPending' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#productStatus').chosen().trigger("liszt:activate");
			    document.getElementById('productStatus').focus(); }
			});
			return false;
		}
		if(document.getElementById('lstRecordIndicator').selectedItem && document.getElementById('lstRecordIndicator').value == -1 
				&& document.getElementById('productStatus').value != 0){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertAdditionofonlyactiverecordisallowed' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#productStatus').chosen().trigger("liszt:activate");
			    document.getElementById('productStatus').focus(); }
			});
			return false;
		}
		fnSubmitForm("modifyProductCodes.html","frmProductCodes");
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
		fnSubmitForm("deleteProductCodes.html","frmProductCodes");
	}
}
function fnApprove(){
	if(fnValidate()){
		fnSubmitForm("approveProductCodes.html","frmProductCodes");
	}
}
function fnReject(){
	if(fnValidate()){
		fnSubmitForm("rejectProductCodes.html","frmProductCodes");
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
function fnClearProductSuperGroup(){
	if(!stringHasValue(document.getElementById('txtProductSuperGroup').value)){
		document.getElementById('txtProductSuperGroupDesc').value = ''; 
	}
}
function fnClearPromptIds(level){
	if(!stringHasValue(document.getElementById('txtProductAttribute'+level+'').value)){
		document.getElementById('txtProductAttribute'+level+'Desc').value = ''; 
	}
}
function fnClearPromptLevelIds(){
	if(!stringHasValue(document.getElementById('txtProductLevel1').value)){
		document.getElementById('txtProductLevel2').value = ''; 
		document.getElementById('txtProductLevel3').value = ''; 
		document.getElementById('txtProductLevel4').value = ''; 
		document.getElementById('txtProductLevel5').value = ''; 
		document.getElementById('txtProductLevel1Desc').value = ''; 
		document.getElementById('txtProductLevel2Desc').value = ''; 
		document.getElementById('txtProductLevel3Desc').value = ''; 
		document.getElementById('txtProductLevel4Desc').value = ''; 
		document.getElementById('txtProductLevel5Desc').value = ''; 
	}
}
function fnSubmitVT(){
	sessionStorage.removeItem("popup");
	var output=document.getElementById('lightcontent').innerHTML;
	sessionStorage.setItem("popup",output);
	fnSubmitForm("queryProductCodes.html","frmProductCodes");
}
$(document).ready(function() {
	var cenH=$('#center').parent().height();
	var mvH=65;

	<% if("Clear".equalsIgnoreCase(actionType)){%>
		var dataH=cenH +"px";
	<%}else{%>
		var dataH=cenH - mvH+"px";
		
	<%}%>
	$('#mainDiv').css('height',dataH);
	var tabs = new Ext.TabPanel({
        renderTo: 'tabs1',
        width:'100%',
        activeTab: 0,
        margin:'10 0 0 10',
        frame:true,
        defaults:{autoHeight: true},
        items:[
            {contentEl:'productLevel', title: 'Product Levels',id:'tab1'},
            {contentEl:'productAttribute', title: 'Product Attributes',id:'tab2'},
        ]
    });
	
});

function fnProductLevels(txtProductLevel01, level,title){
	if($('#commonOverlay')){
		$('#commonOverlay').remove();
	}
	if($('#uniqueOverlay')){
		$('#uniqueOverlay').remove();
	}
	var strProdLevel1 = document.getElementById('txtProductLevel1').value;
	var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
	var query="";
	var queryString ="";
	if(level == 1){
		query = "SELECT L1.product_level_01, pa.Product_Attr_Description as level1Desc, L1.product_level_02,(SELECT PRODUCT_ATTR_DESCRIPTION FROM PRODUCT_ATTRIBUTES_PEND TPend WHERE  TPend.PRODUCT_ATTRIBUTE=L1.PRODUCT_LEVEL_02 UNION SELECT PRODUCT_ATTR_DESCRIPTION FROM PRODUCT_ATTRIBUTES TAppr WHERE  PRODUCT_ATTRIBUTE=L1.PRODUCT_LEVEL_02 AND NOT EXISTS (SELECT * FROM PRODUCT_ATTRIBUTES_PEND TPend WHERE  TPend.PRODUCT_ATTRIBUTE=TAppr.PRODUCT_ATTRIBUTE)) as level2Desc, l2.product_level_03,(SELECT PRODUCT_ATTR_DESCRIPTION FROM PRODUCT_ATTRIBUTES_PEND TPend WHERE  TPend.PRODUCT_ATTRIBUTE=L2.PRODUCT_LEVEL_03 UNION SELECT PRODUCT_ATTR_DESCRIPTION FROM PRODUCT_ATTRIBUTES TAppr WHERE  PRODUCT_ATTRIBUTE=L2.PRODUCT_LEVEL_03 AND NOT EXISTS (SELECT * FROM PRODUCT_ATTRIBUTES_PEND TPend WHERE  TPend.PRODUCT_ATTRIBUTE=TAppr.PRODUCT_ATTRIBUTE)) as level3Desc, l3.product_level_04,(SELECT PRODUCT_ATTR_DESCRIPTION FROM PRODUCT_ATTRIBUTES_PEND TPend WHERE  TPend.PRODUCT_ATTRIBUTE=L3.PRODUCT_LEVEL_04 UNION SELECT PRODUCT_ATTR_DESCRIPTION FROM PRODUCT_ATTRIBUTES TAppr WHERE  PRODUCT_ATTRIBUTE=L3.PRODUCT_LEVEL_04 AND NOT EXISTS (SELECT * FROM PRODUCT_ATTRIBUTES_PEND TPend WHERE  TPend.PRODUCT_ATTRIBUTE=TAppr.PRODUCT_ATTRIBUTE)) as level4Desc, l4.product_level_05,(SELECT PRODUCT_ATTR_DESCRIPTION FROM PRODUCT_ATTRIBUTES_PEND TPend WHERE  TPend.PRODUCT_ATTRIBUTE=L4.PRODUCT_LEVEL_05 UNION SELECT PRODUCT_ATTR_DESCRIPTION FROM PRODUCT_ATTRIBUTES TAppr WHERE  PRODUCT_ATTRIBUTE=L4.PRODUCT_LEVEL_05 AND NOT EXISTS (SELECT * FROM PRODUCT_ATTRIBUTES_PEND TPend WHERE TPend.PRODUCT_ATTRIBUTE=TAppr.PRODUCT_ATTRIBUTE)) as level5Desc ,Product_attr_Description FROM (SELECT * FROM PRODUCT_LEVEL_01_PEND UNION SELECT * FROM PRODUCT_LEVEL_01 T1 WHERE NOT EXISTS (SELECT 'x' FROM PRODUCT_LEVEL_01_PEND WHERE PRODUCT_LEVEL_01 = T1.PRODUCT_LEVEL_01)) L1 JOIN (SELECT * FROM PRODUCT_LEVEL_02_PEND UNION SELECT * FROM PRODUCT_LEVEL_02 T1 WHERE NOT EXISTS (SELECT 'x' FROM PRODUCT_LEVEL_02_PEND WHERE PRODUCT_LEVEL_02 = T1.PRODUCT_LEVEL_02)) L2 ON L1.PRODUCT_LEVEL_02 =  L2.PRODUCT_LEVEL_02 JOIN (SELECT * FROM PRODUCT_LEVEL_03_PEND UNION SELECT * FROM PRODUCT_LEVEL_03 T1 WHERE NOT EXISTS (SELECT 'x' FROM PRODUCT_LEVEL_03_PEND WHERE PRODUCT_LEVEL_03 = T1.PRODUCT_LEVEL_03)) L3 ON L2.PRODUCT_LEVEL_03 =  L3.PRODUCT_LEVEL_03 JOIN (SELECT * FROM PRODUCT_LEVEL_04_PEND UNION SELECT * FROM PRODUCT_LEVEL_04 T1 WHERE NOT EXISTS (SELECT 'x' FROM PRODUCT_LEVEL_04_PEND WHERE PRODUCT_LEVEL_04 = T1.PRODUCT_LEVEL_04)) L4 ON L3.PRODUCT_LEVEL_04 =  L4.PRODUCT_LEVEL_04 JOIN (SELECT * FROM PRODUCT_ATTRIBUTES_PEND UNION SELECT * FROM PRODUCT_ATTRIBUTES TAppr WHERE  NOT EXISTS (SELECT 'X' FROM PRODUCT_ATTRIBUTES_PEND TPend WHERE  TPend.PRODUCT_ATTRIBUTE=TAppr.PRODUCT_ATTRIBUTE)) PA on PRODUCT_ATTRIBUTE=L1.PRODUCT_LEVEL_01";
	}
	if(stringHasValue(strProdLevel1) && level==1){
		query =  query+" And PRODUCT_ATTRIBUTE LIKE ___"+strProdLevel1+"---! "  ;
	}
	if(level == 1){
		query = query + " ORDER BY PRODUCT_LEVEL_01";
		queryString=queryString+'&header1=Level 1';
		queryString=queryString+'&header3=Description';
		queryString=queryString+'&numberOfCols=10';
	}				
	queryString=queryString+'&targetField1=txtProductLevel1';
	queryString=queryString+'&targetField2=txtProductLevel1Desc';
	queryString=queryString+'&targetField3=txtProductLevel2';
	queryString=queryString+'&targetField4=txtProductLevel2Desc';
	queryString=queryString+'&targetField5=txtProductLevel3';
	queryString=queryString+'&targetField6=txtProductLevel3Desc';
	queryString=queryString+'&targetField7=txtProductLevel4';
	queryString=queryString+'&targetField8=txtProductLevel4Desc';
	queryString=queryString+'&targetField9=txtProductLevel5';
	queryString=queryString+'&targetField10=txtProductLevel5Desc';
	queryString=queryString+'&makerName=Product Levels';
	queryString=queryString+'&csrfPreventionSalt='+saltToken;
	queryString=queryString+'&query='+query;
	document.getElementById('lightcontentreview').style.display='block';
	document.getElementById('fadecontentreview').style.display='block';
	     if(ajx_req1){
	 	  	ajx_req1.abort();
	    	}
	 	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'MagnifierWindowLevels.htm?'+queryString,
	 		 	 type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	 		beforeSend: function (){
		 	   document.getElementById('lightcontentreview').style.display='none';
			   document.getElementById('fadecontentreview').style.display='none';
			   document.getElementById('lightcontentreviewLevel').style.display='none';
			   document.getElementById('fadecontentreviewLevel').style.display='none';
           	   showProgressBar();
        	   $('body').append('<div id="commonOverlay"></div>');
            },complete: function (){
	          	hideProgressBar();
	          	$('.slidingDiv1 > .display1').dataTable( {
	 		 		"scrollY":"450px",
	 		 		"scrollCollapse": true,
	 		 		"paging": false,
	 		 		"searching": false,
	 		 		"info": false,
	 		 		"ordering": false,
	 		 		"destroy": false
	 		 	     });	
	        },success: function(output) {
	 			 	 if(output!="" && output!="0"){
	 				 	 $('#lightcontentreview').html(output);
	 			      }else{
	 			 		 $('#lightcontentreview').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/></p>');
	 			      }
	 	 			}
	 		  });
}

function fnProductAttributesAdd(level){
	var queryString='';
	var attributeVal = '';
	var saltToken = "<c:out value='${csrfPreventionSalt}'/>"
	 if(level == 1 || level == 2 || level == 3 || level == 4 || level == 5 ){
		 attributeVal = document.getElementById('txtProductLevel'+level).value;
	 }else if(level == 6 || level == 7 || level == 8 || level == 9 || level == 10 || level == 11 || level == 12 || level == 13 || level == 14 || level == 15){
         level1 = level-5;
		 attributeVal = document.getElementById('txtProductAttribute'+level1).value;
	 }else{
		 attributeVal = document.getElementById('txtProductSuperGroup').value;
	}
	 queryString=queryString+'productAttribute='+attributeVal;
	 queryString=queryString+'&productAttributeLevel='+level;
	 queryString=queryString+'&csrfPreventionSalt='+saltToken
	
	    if(ajx_req1){
	    ajx_req1.abort();
	   }
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'productAttributesAddMod.html?'+queryString,
	    type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
 	    beforeSend: function (){
	 	     document.getElementById('lightcontentreviewLevel').style.display='none';
	 	   	 document.getElementById('fadecontentreviewLevel').style.display='none';
	 	   	 document.getElementById('fadecontentreview').style.display='none';
	 	   	 document.getElementById('lightcontentreview').style.display='none';
	         document.getElementById('lightcontentSelection').style.display='none';
 	         document.getElementById('fadecontentSelection').style.display='none';
      	     showProgressBar();
   	 	},complete: function (){
	          	hideProgressBar();
	          	document.getElementById('lightcontentSelection').style.display='block';
	 	        document.getElementById('fadecontentSelection').style.display='block';
	 	       	var w=$('#center').parent().width();
				var aw=(w-510)/2;
				$('#lightcontentSelection').css('width','515px');
				$('.white_overlaycontentreviewselection').css('left',aw);
				$('.white_overlaycontentreviewselection').css('right',aw);
				$('.white_overlaycontentreviewselection').css('top','');
				$('.white_overlaycontentreviewselection').removeClass("top");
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
	        }
	    }
	 });
	}

function fnProductCodeLinkLevel(level){
	var queryString='';
	var attributeVal = '';
	var nextlevel=parseInt(level)+1;
	var productCurrentLevel = document.getElementById('txtProductLevel'+level+'').value;
	var productCurrentLevelDesc = document.getElementById('txtProductLevel'+level+'Desc').value;
	var productNextLevel = document.getElementById('txtProductLevel'+nextlevel+'').value;
	var productNextLevelDesc = document.getElementById('txtProductLevel'+nextlevel+'Desc').value;
	var saltToken = "<c:out value='${csrfPreventionSalt}'/>"
	queryString=queryString+'level='+level;
	queryString=queryString+'&productCurrentLevel='+productCurrentLevel;
	queryString=queryString+'&productCurrentLevelDesc='+productCurrentLevelDesc;
	queryString=queryString+'&productNextLevel='+productNextLevel;
	queryString=queryString+'&productNextLevelDesc='+productNextLevelDesc;
	queryString=queryString+'&csrfPreventionSalt='+saltToken

	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'productLevelAddMod.html?'+queryString,
	    type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	    async:false,
	    beforeSend: function (){
	 	  	document.getElementById('lightcontent').style.display='none';
			document.getElementById('fadecontent').style.display='none';	
			document.getElementById('lightcontentSelection').style.display='none';
			document.getElementById('fadecontentreview').style.display='none';
			document.getElementById('lightcontentreview').style.display='none';
			document.getElementById('lightcontentreviewLevel').style.display='none';
			document.getElementById('fadecontentreviewLevel').style.display='none';
       	    showProgressBar();
    	},complete: function (){
          	hideProgressBar();
        	document.getElementById('lightcontentreviewLevel').style.display='block';
			document.getElementById('fadecontentreviewLevel').style.display='block';
 	        $('#lightcontentreviewLevel').css('width','570px');
			$('body').append('<div id="commonOverlay"></div>');
    	}, success: function(output) {
       		  if(output!="" && output!="0"){
  			  	$('.slidingDivreviewLevel').html(output);
  			  }
	    }
	 });
}
function fnBlock(){
    $('body').append('<div id="uniqueOverlay"></div>'); 
}
</script>
<div id="mainDiv">
<form  action="post" name="frmProductCodes" id="frmProductCodes">
<input type="hidden" id="popup" name="popup"/>
<input type="hidden" id="idPreviousActionType" name="previousActionType"/>
<input type="hidden" name="dateCreation" value="<%=vObjMain.getDateCreation()%>"/>
<input type="hidden" name="dateLastModified" value="<%=vObjMain.getDateLastModified()%>"/>
<input type="hidden" name="maker" value="<%=vObjMain.getMaker()%>"/>
<input type="hidden" name="verifier" value="<%=vObjMain.getVerifier()%>"/>
<input type="hidden" name="csrfPreventionSalt" id="txtCsrfPreventionSalt" value="<c:out value='${csrfPreventionSalt}'/>"/>
<table border="0"  id="tableID"  width="100%" cellpadding="0" cellspacing="1">
	<tr>
		<td nowrap><message:message code="recordIndicator" /></td>
		<td >
	       <select class='chosen-select'  name="recordIndicator" id="lstRecordIndicator" style="width:383px;">
	       <option selected value="-1"><message:message code="select" /></option>
				<% for (Ctr = 0; Ctr < arrListRecordIndicator.size(); Ctr++){
				vObjNumTab = (NumSubTabVb) arrListRecordIndicator.get(Ctr);
				if (vObjMain.getRecordIndicator()== vObjNumTab.getNumSubTab()){%>
				<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
				<%}else{%>
				<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
				<%}}%>
				</select>
		</td>
	</tr>
	<tr>
		<td id="tdID" nowrap><message:message code="status" /></td>
		<td id="tdID" nowrap>
				<select class='chosen-select'  name="productStatus" id="productStatus" style="width:383px;">
				<option value="-1"><message:message code="select" /></option>
				<% for (Ctr = 0; Ctr < arrListTableStatus.size(); Ctr++){
				vObjNumTab = (NumSubTabVb) arrListTableStatus.get(Ctr);
				if (vObjMain.getProductStatus()== vObjNumTab.getNumSubTab()){%>
				<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
				<%}else{%>
				<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
				<%}}%>
				</select>
		</td>
	</tr>
	<tr>
		<td id="tdID" nowrap><message:message code="product" />&nbsp;<span style="color:red;">*</span></td>
		<td id="tdID" nowrap>
			<input class=" x-form-text x-form-field" 
			name="product" id="txtProduct" value="<%=vObjMain.getProduct()%>" 
			maxlength=8 onKeyPress="return fnEnterAlphaNumber(event, this);" 
			onBlur="return fnEnterAlphaNumber(event, this);"
			type="text" size="25" autocomplete="off" style="width: 375px;text-transform: uppercase" >
			</td>
	</tr>
	<tr>
		<td id="tdID" nowrap><message:message code="productShortDesc" /></td>
		<td id="tdID" nowrap>
			<input class=" x-form-text x-form-field" 
			name="productShortDesc" id="txtProductShortDesc" value="<%=vObjMain.getProductShortDesc()%>" 
			maxlength=20 type="text" size="25" autocomplete="off" style="width: 375px" >
			</td>
		</tr>
		
	<tr>
		<td id="tdID" nowrap><message:message code="productDesc" /></td>
		<td id="tdID" nowrap>
			<input class=" x-form-text x-form-field" 
			name="productDescription" id="txtProductDescription" value="<%=vObjMain.getProductDescription()%>" 
			maxlength=45 type="text" size="25" autocomplete="off" style="width: 375px" >
			</td>
	</tr>
	
	<tr>
		<td nowrap id="tdID"><message:message code="productSuperGroup" /></td>
		 <td id="tdID" nowrap>
			<input type="text" style="width: 375px;text-transform: uppercase" autocomplete="off" 
			onblur="fnEnterAlphaNumber(event, this);fnClearProductSuperGroup();" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
			maxlength="8" value="<%=vObjMain.getProductSuperGroup()%>" id="txtProductSuperGroup" name="productSuperGroup" class=" x-form-text x-form-field">
			<img src="resources/themes/images/nav_screen_23.png" id='imgPromptId1' class="magimg" onclick="fnProductAttribute('txtProductSuperGroup','txtProductSuperGroupDesc','16','<message:message code='productAttributes' />')"/>
		</td>
		<td nowrap id="tdID"><message:message code="description" /></td>             
		 <td id="tdID" nowrap>
			<input type="text" style="width: 375px;" autocomplete="off" size="25" 
			maxlength="45" value="<%=vObjMain.getProductSuperGroupDesc()%>" readonly="readonly" id="txtProductSuperGroupDesc" name="productSuperGroupDesc" class=" x-form-text x-form-field">
			<img src="images/plusminus2.gif" id='imgPromptId1' class="magimg" onclick="fnProductAttributesAdd(16)"/>
		</td>
	</tr>
</table>

<div id="tabs1" style="margin:10px;">

	<div id="productLevel" class="x-hide-display">
		<table width="60%" border="0" cellspacing="0" cellpadding="0" id="tableID" padding-bottom="10px">	
		<tbody>
		<tr>
			<td id="tdID" nowrap><message:message code="productLevel01" /></td>
			<td id="tdID" nowrap>
			<input type="text" style="width: 100px;text-transform: uppercase" autocomplete="off" 
			onblur="fnEnterAlphaNumber(event, this);fnClearPromptLevelIds()" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
			maxlength="8" value="<%=vObjMain.getProductLevel01()%>" id="txtProductLevel1" name="productLevel01" class=" x-form-text x-form-field">
			<img src="resources/themes/images/nav_screen_23.png" id='imgPromptId1' class="magimg" onclick="fnProductLevels('txtProductLevel1','1','<message:message code='productLevels'/>')"/>
			</td>
			
			<td id="tdID" nowrap>
			<input class=" x-form-text x-form-field" 
			name="productLevel1Desc" id="txtProductLevel1Desc" value="<%=vObjMain.getProductLevel1Desc()%>" 
			maxlength=45 type="text" size="25" autocomplete="off" style="width: 375px"  readonly="readonly" >
			<img src="images/plusminus2.gif" id='imgPromptId1' class="magimg" onclick="fnProductAttributesAdd(1)"/>
			<img src="images/linklevels2.gif" id='imgPromptId1' class="magimg" onclick="fnBlock();fnProductCodeLinkLevel(1)"/>
			</td>
		</tr>
		
		<tr>
			<td id="tdID" nowrap><message:message code="productLevel02" /></td>
			<td id="tdID" nowrap>
			<input class=" x-form-text x-form-field" 
			name="productLevel02" id="txtProductLevel2" value="<%=vObjMain.getProductLevel02()%>" 
			maxlength=8 type="text" size="25" autocomplete="off" style="width: 100px"  readonly="readonly" >
			</td>
			
			<td id="tdID" nowrap>
			<input class=" x-form-text x-form-field" 
			name="productLevel2Desc" id="txtProductLevel2Desc" value="<%=vObjMain.getProductLevel2Desc()%>" 
			maxlength=45 type="text" size="25" autocomplete="off" style="width: 375px"  readonly="readonly" >
			<img src="images/plusminus2.gif" id='imgPromptId1' class="magimg" onclick="fnProductAttributesAdd(2)"/>
			<img src="images/linklevels2.gif" id='imgPromptId1' class="magimg" onclick="fnBlock();fnProductCodeLinkLevel(2)"/>
			</td>
		</tr>
		
		<tr>
			<td id="tdID" nowrap><message:message code="productLevel03" /></td>
			<td id="tdID" nowrap>
			<input class=" x-form-text x-form-field" 
			name="productLevel03" id="txtProductLevel3" value="<%=vObjMain.getProductLevel03()%>" 
			maxlength=8 type="text" size="25" autocomplete="off" style="width: 100px"  readonly="readonly" >
			</td>
			
			<td id="tdID" nowrap>
			<input class=" x-form-text x-form-field" 
			name="productLevel3Desc" id="txtProductLevel3Desc" value="<%=vObjMain.getProductLevel3Desc()%>" 
			maxlength=45 type="text" size="25" autocomplete="off" style="width: 375px"  readonly="readonly" >
			<img src="images/plusminus2.gif" id='imgPromptId1' class="magimg" onclick="fnProductAttributesAdd(3)"/>
			<img src="images/linklevels2.gif" id='imgPromptId1' class="magimg" onclick="fnBlock();fnProductCodeLinkLevel(3)"/>
			</td>
		</tr>
		
		<tr>
			<td id="tdID" nowrap><message:message code="productLevel04" /></td>
			<td id="tdID" nowrap>
			<input class=" x-form-text x-form-field" 
			name="productLevel04" id="txtProductLevel4" value="<%=vObjMain.getProductLevel04()%>" 
			maxlength=8 type="text" size="25" autocomplete="off" style="width: 100px"  readonly="readonly" >
			</td>
			
			<td id="tdID" nowrap>
			<input class=" x-form-text x-form-field" 
			name="productLevel4Desc" id="txtProductLevel4Desc" value="<%=vObjMain.getProductLevel4Desc()%>" 
			maxlength=45 type="text" size="25" autocomplete="off" style="width: 375px"  readonly="readonly" >
			<img src="images/plusminus2.gif" id='imgPromptId1' class="magimg" onclick="fnProductAttributesAdd(4)"/>
			<img src="images/linklevels2.gif" id='imgPromptId1' class="magimg" onclick="fnBlock();fnProductCodeLinkLevel(4)"/>
			</td>
		</tr>
		
		<tr>
			<td id="tdID" nowrap><message:message code="productLevel05" /></td>
			<td id="tdID" nowrap>
			<input class=" x-form-text x-form-field" 
			name="productLevel05" id="txtProductLevel5" value="<%=vObjMain.getProductLevel05()%>" 
			maxlength=8 type="text" size="25" autocomplete="off" style="width: 100px"  readonly="readonly" >
			</td>
			
			<td id="tdID" nowrap>
			<input class=" x-form-text x-form-field" 
			name="productLevel5Desc" id="txtProductLevel5Desc" value="<%=vObjMain.getProductLevel5Desc()%>" 
			maxlength=45 type="text" size="25" autocomplete="off" style="width: 375px"  readonly="readonly" >
			<img src="images/plusminus2.gif" id='imgPromptId1' class="magimg" onclick="fnProductAttributesAdd(5)"/>
			</td>
		</tr>
		<tr style="height: 10px">
		</tr>		
		</tbody>	
		</table>
	</div>
	
	<div id="productAttribute" class="x-hide-display">
		<table width="100%" border="0" cellspacing="0" cellpadding="0" id="tableID" padding-bottom="10px !important">	
		<tbody>
		<tr>
			<td id="tdID" nowrap><message:message code="attribute1" /></td>
			<td id="tdID" nowrap>
			<input type="text" style="width: 100px;text-transform: uppercase" autocomplete="off" 
			onblur="fnEnterAlphaNumber(event, this);fnClearPromptIds(1)" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
			maxlength="8" value="<%=vObjMain.getProductAttribute01()%>" id="txtProductAttribute1" name="productAttribute01" class=" x-form-text x-form-field">
			<img src="resources/themes/images/nav_screen_23.png" id='imgPromptId1' class="magimg" onclick="fnProductAttributePending('txtProductAttribute1','txtProductAttribute1Desc','6','<message:message code='productAttribute1' />')"/>
			</td>
			
			<td id="tdID" nowrap>
			<input class=" x-form-text x-form-field" 
			name="productAttributeDesc1" id="txtProductAttribute1Desc" value="<%=vObjMain.getProductAttributeDesc1()!=null?vObjMain.getProductAttributeDesc1():""%>" 
			maxlength=45 type="text" size="25" autocomplete="off" style="width: 285px"  readonly="readonly" >
			<img src="images/plusminus2.gif" id='imgPromptId1' class="magimg" onclick="fnProductAttributesAdd(6)"/>
			</td>
			
			<td id="tdID" nowrap><message:message code="attribute2" /></td>
			<td id="tdID" nowrap>
			<input type="text" style="width: 100px;text-transform: uppercase" autocomplete="off" 
			onblur="fnEnterAlphaNumber(event, this);fnClearPromptIds(2)" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
			maxlength="8" value="<%=vObjMain.getProductAttribute02()%>" id="txtProductAttribute2" name="productAttribute02" class=" x-form-text x-form-field">
			<img src="resources/themes/images/nav_screen_23.png" id='imgPromptId1' class="magimg" onclick="fnProductAttributePending('txtProductAttribute2','txtProductAttribute2Desc','7','<message:message code='productAttribute2' />')"/>
			</td>
			
			<td id="tdID" nowrap>
			<input class=" x-form-text x-form-field" 
			name="productAttributeDesc2" id="txtProductAttribute2Desc" value="<%=vObjMain.getProductAttributeDesc2()!=null?vObjMain.getProductAttributeDesc2():""%>" 
			maxlength=45 type="text" size="25" autocomplete="off" style="width: 285px"  readonly="readonly" >
			<img src="images/plusminus2.gif" id='imgPromptId1' class="magimg" onclick="fnProductAttributesAdd(7)"/>
			</td>
			
			
		</tr>
		
		<tr>
			
			<td id="tdID" nowrap><message:message code="attribute3" /></td>
			<td id="tdID" nowrap>
			<input type="text" style="width: 100px;text-transform: uppercase" autocomplete="off" 
			onblur="fnEnterAlphaNumber(event, this);fnClearPromptIds(3)" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
			maxlength="8" value="<%=vObjMain.getProductAttribute03()%>" id="txtProductAttribute3" name="productAttribute03" class=" x-form-text x-form-field">
			<img src="resources/themes/images/nav_screen_23.png" id='imgPromptId1' class="magimg" onclick="fnProductAttributePending('txtProductAttribute3','txtProductAttribute3Desc','8','<message:message code='productAttribute3' />')"/>
			</td>
			
			<td id="tdID" nowrap>
			<input class=" x-form-text x-form-field" 
			name="productAttributeDesc3" id="txtProductAttribute3Desc" value="<%=vObjMain.getProductAttributeDesc3()!=null?vObjMain.getProductAttributeDesc3():""%>" 
			maxlength=45 type="text" size="25" autocomplete="off" style="width: 285px"  readonly="readonly" >
			<img src="images/plusminus2.gif" id='imgPromptId1' class="magimg" onclick="fnProductAttributesAdd(8)"/>
			</td>
			
			<td id="tdID" nowrap><message:message code="attribute4" /></td>
			<td id="tdID" nowrap>
			<input type="text" style="width: 100px;text-transform: uppercase" autocomplete="off" 
			onblur="fnEnterAlphaNumber(event, this);fnClearPromptIds(4)" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
			maxlength="8" value="<%=vObjMain.getProductAttribute04()%>" id="txtProductAttribute4" name="productAttribute04" class=" x-form-text x-form-field">
			<img src="resources/themes/images/nav_screen_23.png" id='imgPromptId1' class="magimg" onclick="fnProductAttributePending('txtProductAttribute4','txtProductAttribute4Desc','9','<message:message code='productAttribute4' />')"/>
			</td>
			
			<td id="tdID" nowrap>
			<input class=" x-form-text x-form-field" 
			name="productAttributeDesc4" id="txtProductAttribute4Desc" value="<%=vObjMain.getProductAttributeDesc4()!=null?vObjMain.getProductAttributeDesc4():""%>" 
			maxlength=45 type="text" size="25" autocomplete="off" style="width: 285px"  readonly="readonly" >
			<img src="images/plusminus2.gif" id='imgPromptId1' class="magimg" onclick="fnProductAttributesAdd(9)"/>
			</td>
			
			
		</tr>
		
		<tr>
			
			<td id="tdID" nowrap><message:message code="attribute5" /></td>
			<td id="tdID" nowrap>
			<input type="text" style="width: 100px;text-transform: uppercase" autocomplete="off" 
			onblur="fnEnterAlphaNumber(event, this);fnClearPromptIds(5)" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
			maxlength="8" value="<%=vObjMain.getProductAttribute05()%>" id="txtProductAttribute5" name="productAttribute05" class=" x-form-text x-form-field">
			<img src="resources/themes/images/nav_screen_23.png" id='imgPromptId1' class="magimg" onclick="fnProductAttributePending('txtProductAttribute5','txtProductAttribute5Desc','10','<message:message code='productAttribute5' />')"/>
			</td>
			
			<td id="tdID" nowrap>
			<input class=" x-form-text x-form-field" 
			name="productAttributeDesc5" id="txtProductAttribute5Desc" value="<%=vObjMain.getProductAttributeDesc5()!=null?vObjMain.getProductAttributeDesc5():""%>" 
			maxlength=45 type="text" size="25" autocomplete="off" style="width: 285px"  readonly="readonly" >
			<img src="images/plusminus2.gif" id='imgPromptId1' class="magimg" onclick="fnProductAttributesAdd(10)"/>
			</td>
			
			
			<td id="tdID" nowrap><message:message code="attribute6" /></td>
			<td id="tdID" nowrap>
			<input type="text" style="width: 100px;text-transform: uppercase" autocomplete="off" 
			onblur="fnEnterAlphaNumber(event, this);fnClearPromptIds(6)" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
			maxlength="8" value="<%=vObjMain.getProductAttribute06()%>" id="txtProductAttribute6" name="productAttribute06" class=" x-form-text x-form-field">
			<img src="resources/themes/images/nav_screen_23.png" id='imgPromptId1' class="magimg" onclick="fnProductAttributePending('txtProductAttribute6','txtProductAttribute6Desc','11','<message:message code='productAttribute6' />')"/>
			</td>
			
			<td id="tdID" nowrap>
			<input class=" x-form-text x-form-field" 
			name="productAttributeDesc6" id="txtProductAttribute6Desc" value="<%=vObjMain.getProductAttributeDesc6()!=null?vObjMain.getProductAttributeDesc6():""%>" 
			maxlength=45 type="text" size="25" autocomplete="off" style="width: 285px"  readonly="readonly" >
			<img src="images/plusminus2.gif" id='imgPromptId1' class="magimg" onclick="fnProductAttributesAdd(11)"/>
			</td>
			
		</tr>
		
		<tr>
		
			<td id="tdID" nowrap><message:message code="attribute7" /></td>
			<td id="tdID" nowrap>
			<input type="text" style="width: 100px;text-transform: uppercase" autocomplete="off" 
			onblur="fnEnterAlphaNumber(event, this);fnClearPromptIds(7)" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
			maxlength="8" value="<%=vObjMain.getProductAttribute07()%>" id="txtProductAttribute7" name="productAttribute07" class=" x-form-text x-form-field">
			<img src="resources/themes/images/nav_screen_23.png" id='imgPromptId1' class="magimg" onclick="fnProductAttributePending('txtProductAttribute7','txtProductAttribute7Desc','12','<message:message code='productAttribute7' />')"/>
			</td>
			
			<td id="tdID" nowrap>
			<input class=" x-form-text x-form-field" 
			name="productAttributeDesc7" id="txtProductAttribute7Desc" value="<%=vObjMain.getProductAttributeDesc7()!=null?vObjMain.getProductAttributeDesc7():""%>" 
			maxlength=45 type="text" size="25" autocomplete="off" style="width: 285px"  readonly="readonly" >
			<img src="images/plusminus2.gif" id='imgPromptId1' class="magimg" onclick="fnProductAttributesAdd(12)"/>
			</td>
			
			
			<td id="tdID" nowrap><message:message code="attribute8" /></td>
			<td id="tdID" nowrap>
			<input type="text" style="width: 100px;text-transform: uppercase" autocomplete="off" 
			onblur="fnEnterAlphaNumber(event, this);fnClearPromptIds(8)" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
			maxlength="8" value="<%=vObjMain.getProductAttribute08()%>" id="txtProductAttribute8" name="productAttribute08" class=" x-form-text x-form-field">
			<img src="resources/themes/images/nav_screen_23.png" id='imgPromptId1' class="magimg" onclick="fnProductAttributePending('txtProductAttribute8','txtProductAttribute8Desc','13','<message:message code='productAttribute8' />')"/>
			</td>
			
			<td id="tdID" nowrap>
			<input class=" x-form-text x-form-field" 
			name="productAttributeDesc8" id="txtProductAttribute8Desc" value="<%=vObjMain.getProductAttributeDesc8()!=null?vObjMain.getProductAttributeDesc8():""%>" 
			maxlength=45 type="text" size="25" autocomplete="off" style="width: 285px"  readonly="readonly" >
			<img src="images/plusminus2.gif" id='imgPromptId1' class="magimg" onclick="fnProductAttributesAdd(13)"/>
			</td>
			
			
		</tr>
		
		<tr>
		
			<td id="tdID" nowrap><message:message code="attribute9" /></td>
			<td id="tdID" nowrap>
			<input type="text" style="width: 100px;text-transform: uppercase" autocomplete="off" 
			onblur="fnEnterAlphaNumber(event, this);fnClearPromptIds(9)" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
			maxlength="8" value="<%=vObjMain.getProductAttribute09()%>" id="txtProductAttribute9" name="productAttribute09" class=" x-form-text x-form-field">
			<img src="resources/themes/images/nav_screen_23.png" id='imgPromptId1' class="magimg" onclick="fnProductAttributePending('txtProductAttribute9','txtProductAttribute9Desc','14','<message:message code='productAttribute9' />')"/>
			</td>
			
			<td id="tdID" nowrap>
			<input class=" x-form-text x-form-field" 
			name="productAttributeDesc9" id="txtProductAttribute9Desc" value="<%=vObjMain.getProductAttributeDesc9()!=null?vObjMain.getProductAttributeDesc9():""%>" 
			maxlength=45 type="text" size="25" autocomplete="off" style="width: 285px"  readonly="readonly" >
			<img src="images/plusminus2.gif" id='imgPromptId1' class="magimg" onclick="fnProductAttributesAdd(14)"/>
			</td>
			
			
			<td id="tdID" nowrap><message:message code="attribute10" /></td>
			<td id="tdID" nowrap>
			<input type="text" style="width: 100px;text-transform: uppercase" autocomplete="off" 
			onblur="fnEnterAlphaNumber(event, this);fnClearPromptIds(10)" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
			maxlength="8" value="<%=vObjMain.getProductAttribute10()%>" id="txtProductAttribute10" name="productAttribute10" class=" x-form-text x-form-field">
			<img src="resources/themes/images/nav_screen_23.png" id='imgPromptId1' class="magimg" onclick="fnProductAttributePending('txtProductAttribute10','txtProductAttribute10Desc','15','<message:message code='productAttribute10' />')"/>
			</td>
			
			<td id="tdID" nowrap>
			<input class=" x-form-text x-form-field" 
			name="productAttributeDesc10" id="txtProductAttribute10Desc" value="<%=vObjMain.getProductAttributeDesc10()!=null?vObjMain.getProductAttributeDesc10():""%>" 
			maxlength=45 type="text" size="25" autocomplete="off" style="width: 285px"  readonly="readonly" >
			<img src="images/plusminus2.gif" id='imgPromptId1' class="magimg" onclick="fnProductAttributesAdd(15)"/>
			</td>
		</tr>
		<tr style="height: 10px">
		</tr>
		</tbody>	
		</table>
	</div>
	
</div>
</form>
</div>
  
<%if (actionType.equals("Clear") != true && (strSeverity == "S" || strSeverity == "")) {%>
 		<div width="100%" id="divMakerVerifier1">
		<div id="divMakerVerifierInner">
				<table border="0"  cellpadding="0" cellspacing="0"  id="makerTable1" width="98%">
					<tr style="background-color: #C9D8EB;">
						<td nowrap width="43.3%" style="padding-left:10px;padding-top:3px;padding-bottom:3px;">
							<b><message:message code="maker"/>&nbsp;&nbsp;&nbsp;:&nbsp;&nbsp;</b>
							<% if (vObjMain.getMaker() != 0){%> <%=vObjMain.getMaker()%> 
							<input type="hidden" name="htxtmainverifier" value="<%=vObjMain.getMaker()%>"/><%}%>					
						</td>
						<td nowrap width="33.3%" style="padding-top:3px;padding-bottom:3px;">
							<b><message:message code="name"/>&nbsp;:&nbsp;&nbsp;</b>
							<% if (vObjMain.getMaker() != 0){%> <%=vObjMain.getMakerName()%> <%}%>
							<input type="hidden" name="makerName" value="<%=vObjMain.getMakerName()%>"/>
						</td>
						<td nowrap style="float: right;padding-top:3px;padding-bottom:3px; padding-right: 10px;">
							<div style="width:190px;text-align: left;">
								<b><message:message code="dateCreated"/>&nbsp;&nbsp;:&nbsp;&nbsp;</b>
								<%=vObjMain.getDateCreation()%>
								<input type="hidden" name="dateCreation" value="<%=vObjMain.getDateCreation()%>"/>
							</div>
						</td>
					</tr>
			</table>
			<table border="0"  cellpadding="0" cellspacing="0"  id="makerTable1" width="98%">
					<tr style="background-color: #C9D8EB;">
					<td nowrap width="43.3%" style="padding-left:10px;padding-top:3px;padding-bottom:3px;">
						<b><message:message code="verifier" />&nbsp;:&nbsp;&nbsp;</b>
						<%if (vObjMain.getVerifier() != 0){%> <%=vObjMain.getVerifier()%> 
						<input type="hidden" name="htxtmainverifier" value="<%=vObjMain.getVerifier()%>"/><%}%>					
					</td>
					<td nowrap width="33.3%" style="padding-top:3px;padding-bottom:3px;">
						<b><message:message code="name" />&nbsp;:&nbsp;&nbsp;</b>
						<% if (vObjMain.getVerifier() != 0){%> <%=vObjMain.getVerifierName()%> <%}%>
						<input type="hidden" name="verifierName" value="<%=vObjMain.getVerifierName()%>"/>
					</td>
					<td nowrap style="float: right;padding-top:3px;padding-bottom:3px; padding-right: 10px;">
						<div style="width:190px;text-align: left;">
							<b><message:message code="dateModified" />&nbsp;:&nbsp;&nbsp;</b>
							<%=vObjMain.getDateLastModified()%>
							<input type="hidden" name="dateLastModified" value="<%=vObjMain.getDateLastModified()%>"/>
						</div>
					</td>
					</tr>
			</table>
		</div>
  </div>
	<%}%>
<% if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length() > 0){
		if("F".equalsIgnoreCase(strSeverity)){%>
			<script>
				actionType = '<%=vObjMain.getPreviousActionType()%>'; 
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
				var limit = document.frmProductCodes.elements.length;
				for (i=0;i<limit;i++) {
					document.frmProductCodes.elements[i].disabled = true;
				}
			</script>
	<%}}%>
	<% if(!"Clear".equalsIgnoreCase(actionType) && "S".equalsIgnoreCase(strSeverity)){%>
		<script language="JavaScript">
			disableKeyFields(true);
		</script>
	<%}%>
<script type="text/javascript">
	$(function() {
		$('#txtDateLastBackup').datepick();
    });
	document.getElementById('idPreviousActionType').value = actionType;

	function lightclosereviewLevel(){
		document.getElementById('lightcontentreviewLevel').style.display='none';
		document.getElementById('fadecontentreviewLevel').style.display='none';
		$('#commonOverlay').remove();
		$('#uniqueOverlay').remove();
	}
</script>

<div id="lightcontentreviewLevel" class="white_overlaycontentreviewLevel" style="border:3px solid #34549A !important;">
		<div class="wowwindow-controlbar">
			<div onclick="lightclosereviewLevel();" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
			<span class="wowwindow-title"><message:message code="productCodesLinkLevel" /></span>
		</div>
		<div class="slidingDivreviewLevel" style="width: 100%;overflow: none;border:none !important;">
		</div>
	</div>
	<div id="fadecontentreviewLevel" class="black_overlaycontentreviewLevel"></div>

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
		<div onclick="lightclose();" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
		<div id="show_hide" style="margin-top:5px;cursor:pointer;" class="x-tool x-tool-toggle "></div>
		<span class="wowwindow-title"><message:message code="productCodesQuery" /></span>
	</div>
	<div class="slidingDiv" style="display: block;background-color:#000;height:500px;width:560px;">
	</div>
</div>
<div id="fadecontent" class="black_overlaycontent"></div>

<div id="lightcontentSelection" class="white_overlaycontentreviewselection" style="left: 6%;border:3px solid #34549A !important;">
	<div class="wowwindow-controlbar">
		<div onclick="lightclosereview();" title="<message:message code="clickToClose"/>" 
			style="cursor: pointer; background-position: 0px 0px !important; margin-top: 5px;"
			class="x-tool x-tool-toggle x-tool-collapse-west"></div>
		<span class="wowwindow-title"><message:message code="productAttributeAddModify" /></span>
	</div>
	<div class="slidingDivSelection"
		style="display: block; background-color: #000; height: 500px; width: 560px; border-bottom-width: 3px !important;padding-bottom:0px !important;">
	</div>
</div>
<div id="fadecontentSelection" class="black_overlaycontentselection"></div>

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
<style type="text/css">

ul.x-tab-strip-top{
	background-image:none !important;
	background-color:#FFFFFF !important;
}
.x-tab-panel-header{
	border:none !important;
}
.white_overlaycontentreviewLevel {
    background-color: #FFFFFF;
    border-top: medium none;
    display: none;
    left: 35%;
    position: absolute;
    top: 20%;
}
#lightcontentreviewLevel{
   background-color: #FFFFFF;
    display: none;
    height: auto;
    position: absolute;
    top: 15%;
    z-index: 25;
    left:20%;
}
.black_overlaycontentreviewLevel {
    background-color: #000000;
    display: none;
    height: 100%;
    left: 0;
    opacity: 0.2;
    position: absolute;
    top: 0;
    width: 100%;
}
.slidingDivreviewLevel{
	border: 3px solid #34549A;
	border-top:none;
	width:580px;
}
ul.x-tab-strip-top{
	background-image:none !important;
	background-color:#FFFFFF !important;
	border-bottom:0px solid #8db2e3;
}
</style>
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