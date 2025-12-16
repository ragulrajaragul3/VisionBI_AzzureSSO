<%@page import="com.vision.util.CommonUtils"%>
<%@page import="com.vision.vb.ProductAttributeLevelsVb"%>
<%@page import="com.vision.vb.ProductAttributesVb"%>
<%@page import="com.vision.vb.ProductAttributesVb"%>
<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@include file="taglib_includes.jsp" %>
<%@include file="MagnifierFunction.jsp"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
 <%@page import="com.vision.util.Constants"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.wb.MenuWb"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.vb.ProductAttributeLevelsVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@include file="StringUtils.jsp"%>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<%	/* JSP Variables Initialisation */
	int intRecCount        = 0;
	String strCategory        = "";
  	String actionType         = "Clear";
  	String strResult          = "";
  	String strSeverity        = "S";
  	int Ctr                   = 0;
  	int Ctr2                  = 0;
  	int pageSize = 20;
  	HttpSession httpses       = request.getSession();
  	ArrayList<ProductAttributesVb> productAttributesAC     = null;
  	String strMakerName       = "";
	String strVerifierName    = "";
	NumSubTabVb vObjNumTab   = null;
	ProductAttributeLevelsVb productAttributeLevelsVb = null;
	ProductAttributesVb selectProductAttrVb = new ProductAttributesVb();
	ExceptionCode exceptionCode = null;
	ArrayList<NumSubTabVb> statusAC = null;
	ArrayList<AlphaSubTabVb> productAttrLevelAc = null;
	ArrayList<NumSubTabVb> recordIndicatorAC = null;
	ArrayList<NumSubTabVb> attributeTypeAC = null;
	int queryPopupLength = -1;
	if(session.getAttribute("QueryPopupResult")!=null){
		String listResult =(String) session.getAttribute("QueryPopupResult");
		queryPopupLength = Integer.parseInt(listResult);
	}
	if(httpses.getAttribute("ChildObject") != null){
		selectProductAttrVb = (ProductAttributesVb)httpses.getAttribute("ChildObject");
	}
	if(httpses.getAttribute("pageLoadValues") != null){
		List list = (ArrayList)httpses.getAttribute("pageLoadValues");	
		if (list != null && list.size()>0){
			statusAC = (ArrayList) list.get(0);
			recordIndicatorAC = (ArrayList) list.get(1);
			attributeTypeAC = (ArrayList) list.get(2);
			productAttrLevelAc = (ArrayList) list.get(3);
		}
	}
	if("Clear".equalsIgnoreCase(actionType)){
		productAttributeLevelsVb = new ProductAttributeLevelsVb();
		productAttributesAC = new ArrayList();
		ProductAttributesVb productAttrVb = new ProductAttributesVb();
		productAttributesAC.add(productAttrVb);
		productAttributeLevelsVb.setProductAttributesList(productAttributesAC);
	}
	if(request.getAttribute("QueryResults") != null){
		List queryList = (ArrayList)request.getAttribute("QueryResults");
		actionType = (String)queryList.get(0);
		exceptionCode = (ExceptionCode)queryList.get(1);
		productAttributeLevelsVb = (ProductAttributeLevelsVb)exceptionCode.getOtherInfo();
		if(exceptionCode.getErrorCode() == 1){
			strSeverity = "S";
			productAttributesAC = (ArrayList)exceptionCode.getResponse();
		}else{
			strSeverity = "F";
			strResult = exceptionCode.getErrorMsg(); 
		}
		intRecCount = productAttributesAC.size();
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
		productAttributeLevelsVb = (ProductAttributeLevelsVb)exceptionCode.getOtherInfo();
		actionType = exceptionCode.getActionType();
		productAttributesAC = (ArrayList)exceptionCode.getResponse();
		if(productAttributesAC != null){
			intRecCount = productAttributesAC.size();
		}
	}
	String strLastMove     = "";
	int intDisplaySize     = Constants.PAGE_DISPLAY_SIZE;
	int intPreviousCount   = 0;
	int intNextCount       = 0;
	long totalRows = productAttributeLevelsVb.getTotalRows();
	int index = (productAttributeLevelsVb.getCurrentPage()==0 ? 1: productAttributeLevelsVb.getCurrentPage());
	ResourceBundle rsb = CommonUtils.getResourceManger();
 	String displayMessage = (((index-1) * pageSize) +1)+"    "+ CommonUtils.getErrorMsg("to ",rsb) +"    "+ ((index * pageSize) > productAttributeLevelsVb.getTotalRows() ? productAttributeLevelsVb.getTotalRows() : (index * pageSize)) +"    "+ CommonUtils.getErrorMsg("of ",rsb) +"    "+ productAttributeLevelsVb.getTotalRows();
%>
<script type="text/javascript" src="js/jquery.dataTables.js"></script>
<script>
actionSeverity = '<%=strSeverity%>';
var dbStatus = '<%=productAttributeLevelsVb.getDbStatus()%>';
screenVerificationReqd = '<%=productAttributeLevelsVb.isVerificationRequired()%>';
actionType = '<%=actionType%>';
pAdd = 'N';
<%if(productAttributesAC != null){%>
	dynamicRowsSize = '<%=productAttributesAC.size()%>';
	<%if(productAttributesAC.size() == 0){%>
		dynamicRowsSize = 1;
<%}%>
var intInitIndex = <%if(productAttributesAC.size()<=0){%>0<%}else{%><%=productAttributesAC.size() > intDisplaySize ? intDisplaySize : productAttributesAC.size()-1 %><%}%>;
<%}else{%>
	var intInitIndex=0;
	<%if(productAttributesAC == null){%>
		dynamicRowsSize = 1;
	<%}%>
<%}%>
mainMaker = '<%=productAttributeLevelsVb.getMaker()%>';
isSpecialScreen = true;
window.history.forward(-1);
function disableKeyFields(booleanValue){
	document.frmProductAttributeLevels.lstProductAttributeLevel.disabled = booleanValue;
	$('#lstProductAttributeLevel').trigger("liszt:updated");
	document.frmProductAttributeLevels.lstRecordIndicator.disabled = booleanValue;
	$('#lstRecordIndicator').trigger("liszt:updated");
	for( i=0;i <= intInitIndex; i++){
		if($('#htxtnewflag'+i).val()!="true"){
			document.getElementById("txtProductAttribute"+i).disabled = booleanValue;
			document.getElementById("lstRecordIndicator"+i).disabled = booleanValue;
			$('#lstRecordIndicator'+i).trigger("liszt:updated");
		}
	}
}
function fnSubmitPP(){
	var output=document.getElementById('lightcontent').innerHTML;
	sessionStorage.setItem("popup",output);
	disableKeyFields(false);
	enableFormItems(false);
	document.frmProductAttributeLevels.txtMainPageTotalRows.value = 0;
	document.frmProductAttributeLevels.txtMainPageInternalStatus.value = 0;
	document.frmProductAttributeLevels.txtMainPageCurrentPage.value = 0;
	fnSubmitForm("queryProductAttributeLevels.html","frmProductAttributeLevels");
}
function fnCopy(){
	document.getElementById('idPreviousActionType').value = 'Copy';
	setDynaProfile(dynamicRowsSize, 'Copy',screenVerificationReqd,currentMaker, pAdd, pModify, pDelete, pInquiry, pVerification);
	disableKeyFields(false);
	if(document.getElementById("divMakerVerifier1")){
		document.getElementById("divMakerVerifier1").style.display='none';
	}
}
var ajx_req1;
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
	document.getElementById("txtProductAttribute").value = document.getElementById("txtProductAttribute0").value;
	document.getElementById("txtProductAttrShortDesc").value = document.getElementById("txtProductAttrShortDesc0").value;
	document.getElementById("txtProductAttrDescription").value = document.getElementById("txtProductAttrDescription0").value;
	document.getElementById("lstProductAttrType").value = document.getElementById("lstProductAttrType0").value;
	document.getElementById("lstProductAttrStatus").value = document.getElementById("lstProductAttributeStatus0").value;
	document.getElementById("lstAttrRecordIndicator").value = document.getElementById("lstRecordIndicator0").value;
	queryString = $("#frmProductAttributeLevels").serialize();
    if(ajx_req1){
	  	ajx_req1.abort();
   	}
    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'queryPopupProductAttributeLevels.html?'+queryString,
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
function fnQuery(){
	<%if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length()>0){%>
		sessionStorage.removeItem("popup");
		disableKeyFields(false);
		enableFormItems(false);
		document.getElementById("txtProductAttribute").value = document.getElementById("txtProductAttribute0").value;
		document.getElementById("txtProductAttrShortDesc").value = document.getElementById("txtProductAttrShortDesc0").value;
		document.getElementById("txtProductAttrDescription").value = document.getElementById("txtProductAttrDescription0").value;
		document.getElementById("lstProductAttrType").value = document.getElementById("lstProductAttrType0").value;
		document.getElementById("lstProductAttrStatus").value = document.getElementById("lstProductAttributeStatus0").value;
		document.getElementById("lstAttrRecordIndicator").value = document.getElementById("lstRecordIndicator0").value;
			$("#txtCsrfPreventionSalt").prop("disabled",false);
		fnSubmitForm("queryProductAttributeLevels.html","frmProductAttributeLevels");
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
function fnReview(){
	var productAttributeLevel = document.getElementById('lstProductAttributeLevel').value;
	var queryString='';
	var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
	queryString=queryString+'productAttributeLevel='+productAttributeLevel;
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
    document.getElementById('lightcontentreview').style.display='block';
 	document.getElementById('fadecontentreview').style.display='block';
    if(ajx_req1){
	  	ajx_req1.abort();
   	}
 	$('.slidingDivreview').html('<img class="ajax-loader" src="images/loading.png"/>');
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'reviewProductAttributeLevels.html?'+queryString,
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
function fnReviewView(intIndex){
	var productAttributeLevel = document.getElementById('lstProductAttributeLevel').value;
	var productAttribute = document.getElementById('txtProductAttribute'+intIndex).value;
	var queryString='';
	var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
	queryString=queryString+'productAttributeLevel='+productAttributeLevel;
	queryString=queryString+'&productAttribute='+productAttribute;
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
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'reviewProductAttributes.html?'+queryString,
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
function fnClear(){
$("#txtCsrfPreventionSalt").prop("disabled",false);
	fnSubmitForm("clearProductAttributeLevels.html","frmProductAttributeLevels");
}
var array;
function fnValidate(operation){
	if(!stringHasValue(document.getElementById('lstProductAttributeLevel').value)){
		showAlert("<message:message code='productAttributeLevel' javaScriptEscape='true' />", "<message:message code='alertProductAttributeLevel' javaScriptEscape='true' />", 'error', 'lstProductAttributeLevel');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtProductAttributeLevelDesc').value)){
		showAlert("<message:message code='description' javaScriptEscape='true' />", "<message:message code='alertProductAttributeLevelDescription' javaScriptEscape='true' />", 'error', 'txtProductAttributeLevelDesc');		
		return false;
	}
	if(document.getElementById('lstProductAttLevelStatus').value == '-1'){
		document.getElementById('lstProductAttLevelStatus').value = 0;
		$('#lstProductAttLevelStatus').trigger("liszt:updated");
	}
	array= new Array();
	var flag = false;
	var pendingRecordCount = 0;
	var intCount = document.frmProductAttributeLevels.htxtoffset.value;
	for (intidx=0 ; intidx < intCount ; intidx++){
		if(document.getElementById("chk"+intidx).checked){
			flag = true;
			if(!fnDoValidate(intidx)){return false;};
			if(!fnValidateDynamicScreens(operation, pVerification,  currentMaker, 'lstProductAttributeStatus'+ intidx, "lstRecordIndicator"+ intidx, "htxtdatabasestatus"+ intidx, "txtMaker"+ intidx)){return false;};
		}
		if(document.getElementById("lstRecordIndicator" + intidx).value != 0)
			pendingRecordCount++;
		array.push(document.getElementById("txtProductAttribute" + intidx).value);
	}
	for(var i=0;i<array.length;i++){
		for(var j=i+1;j<array.length;j++){
			if(array[i]==array[j]){
				showAlert("<message:message code='productAttr' javaScriptEscape='true' />", "<message:message code='alertProductAttributeIsAlreadyPresent' javaScriptEscape='true' />", 'error', '');
				return false;
			}
		}
	}
	if(!flag &&  operation == 'Delete'){
        showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertYouCannotDeleteProductAttributeLevelPleaseSelectOneProductAttribute' javaScriptEscape='true' /> ", 'error', '');
        return false;
	}	
	if(operation == 'Reject' || operation == 'Approve' || operation == 'Delete'){
		var content = '';
		if(operation == 'Reject'){
			content = "<message:message code='reject' javaScriptEscape='true' /> ";
		}else if(operation == 'Approve'){
			content = "<message:message code='approve' javaScriptEscape='true' /> ";
		}else{
			content = "<message:message code='delete' javaScriptEscape='true' /> ";
		}		
		if(!flag && document.getElementById("lstRecordIndicator").value == 0 && (operation == 'Reject' || operation == 'Approve')){
			showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertPendingProductAttributerecords' javaScriptEscape='true' /> "+content, 'error', '');
			return false;
		}
		if(!flag && document.getElementById("lstRecordIndicator").value != 0 && document.getElementById("lstRecordIndicator").value != 3 && pendingRecordCount>0){
			$.msgBox({
			    title:"<message:message code='confirm' javaScriptEscape='true' />",
			    content:"<message:message code='alertDoyouwantto' javaScriptEscape='true' /> "+content+"<message:message code='confirmProductAttributeLevelsAllProductAttributesRecords' javaScriptEscape='true' />"+"\n"+"<message:message code='alertClickYesProceed' javaScriptEscape='true' />",
			    type: "confirm",
			    buttons: [{ value: "<message:message code='yes' javaScriptEscape='true' />" }, { value: "<message:message code='no' javaScriptEscape='true' />" }],
			    success: function (result) {
			        if (result == "<message:message code='yes' javaScriptEscape='true' />") {
			        	fnConfirmRejAppr(operation);
			        }
			    }
			});
			return;
		}
	}
	return true;
}
function fnDoValidate(intidx){
	if(!stringHasValue(document.getElementById('txtProductAttribute'+ intidx).value)){
		showAlert("<message:message code='productAttr' javaScriptEscape='true' />", "<message:message code='alertProductAttribute' javaScriptEscape='true' />", 'error', 'txtProductAttribute'+ intidx);		
		return false;
	}
	if(!stringHasValue(document.getElementById('txtProductAttrShortDesc'+ intidx).value)){
		showAlert("<message:message code='shortDescription' javaScriptEscape='true' />", "<message:message code='alertShortDescription' javaScriptEscape='true' />", 'error', 'txtProductAttrShortDesc'+ intidx);
		return false;
	}
	if(!stringHasValue(document.getElementById('txtProductAttrDescription'+ intidx).value)){
		showAlert("<message:message code='description' javaScriptEscape='true' />", "<message:message code='alertDescription' javaScriptEscape='true' />", 'error', 'txtProductAttrDescription'+ intidx);
		return false;
	}
	
	if(document.getElementById('lstProductAttrType'+ intidx).value == '-1'){
		showAlert("<message:message code='attributeType' javaScriptEscape='true' />", "<message:message code='alertProductAttributeType' javaScriptEscape='true' />", 'error', 'lstProductAttrType'+ intidx);		
		return false;
	}    
    if (document.getElementById('lstProductAttributeStatus'+ intidx).value == -1){
    	document.getElementById('lstProductAttributeStatus'+ intidx).value = 0;
    	$('#lstProductAttributeStatus'+ intidx).trigger("liszt:updated");
    }
    document.getElementById('txtProductAttribute'+ intidx).value = (document.getElementById('txtProductAttribute'+ intidx).value).toUpperCase();
    return true;
}

function fnAdd(){
	if(fnValidate('Add')){
		if(document.getElementById('lstProductAttLevelStatus').value != 0){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertAdditionofonlyactiverecordisallowed' javaScriptEscape='true' />", 'error', 'lstProductAttLevelStatus');
			return;
		}		
		fnSubmitForm("addProductAttributeLevels.html","frmProductAttributeLevels");
	}
}
function fnModify(){
	if(fnValidate('Modify')){
		if(dbStatus == 9 && document.getElementById('lstProductAttLevelStatus').value == 9){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertCannotmodifyadeletedrecord' javaScriptEscape='true' />", 'error', 'lstProductAttLevelStatus');			
			return false;
		}
		if(document.getElementById('lstRecordIndicator').value == 3){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertDeletePendingrecordscannotbemodified' javaScriptEscape='true' />", 'error', 'lstProductAttLevelStatus');			
			return false;
		}
		if(document.getElementById('lstProductAttLevelStatus').value == 9){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertDeleteStatuscannotbesetthroughModifyoption' javaScriptEscape='true' />", 'error', 'lstProductAttLevelStatus');
			return false;
		}
		if ((!(dbStatus == 0)) && (!(document.getElementById('lstProductAttLevelStatus').value == 0))){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertModifyallowedonlyforActiveRecord' javaScriptEscape='true' />", 'error', 'lstProductAttLevelStatus');			
			return false;
		}
		if(document.getElementById('lstRecordIndicator').value == 2 && (document.getElementById('lstProductAttLevelStatus').value == 1 
						|| document.getElementById('lstProductAttLevelStatus').value == 9 || document.getElementById('lstProductAttLevelStatus').value == 2)){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertOnlyactiverecordisallowedforAddPending' javaScriptEscape='true' />", 'error', 'lstProductAttLevelStatus');			
			return false;
		}
		if(document.getElementById('lstRecordIndicator').value == 2 && document.getElementById('lstProductAttLevelStatus').value !=0){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertOnlyactiverecordisallowedforAddPending' javaScriptEscape='true' />", 'error', 'lstProductAttLevelStatus');			
			return false;
		}
		if(document.getElementById('lstRecordIndicator').value == -1 && document.getElementById('lstProductAttLevelStatus').value != 0){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertAdditionofonlyactiverecordisallowed' javaScriptEscape='true' />", 'error', 'lstProductAttLevelStatus');			
			return false;
		}		
		fnSubmitForm("modifyProductAttributeLevels.html","frmProductAttributeLevels");
	}
}
function fnDelete(){
	if(fnValidate('Delete')){
		if (dbStatus == 9){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertRecordhasalreadybeendeleted' javaScriptEscape='true' />", 'error', 'lstProductAttLevelStatus');			
			return false;
		}
		fnSubmitForm("deleteProductAttributeLevels.html","frmProductAttributeLevels");
	}
}
function fnReject(){
	if(fnValidate('Reject')){
		fnSubmitForm("rejectProductAttributeLevels.html","frmProductAttributeLevels");
	}
}
function fnConfirmRejAppr(operation){
	if(operation == 'Reject')
		fnSubmitForm("rejectProductAttributeLevels.html","frmProductAttributeLevels");
	else if(operation == 'Approve')
		fnSubmitForm("approveProductAttributeLevels.html","frmProductAttributeLevels");
	else
		fnSubmitForm("deleteProductAttributeLevels.html","frmProductAttributeLevels");
}
function fnApprove(){
	if(fnValidate('Approve')){
		fnSubmitForm("approveProductAttributeLevels.html","frmProductAttributeLevels");
	}
}
function fnChangedRecord(intRecordno) {
	document.getElementById("chk"+intRecordno).checked = true;
}
function positionCheck(pos){
	if((pos == 0) || (pos == 1) || (pos == 2) || (pos == 3) || (pos == 4) || (pos == 5) || (pos == 6) || (pos == 7) || (pos == 8) || (pos == 9)){
		return false;
	}
	return true;	
}
function createControls(intVal, profileAdd){
    for(intIndex = 0; intIndex < intVal; intIndex++){
       
        if(intIndex==0){
        	 addControls(intIndex,false,profileAdd);
        }else{
        	 var cls="row2";
             if(intIndex%2 ==0){
                 cls="row1";
             }
			$('#gridtableID > tbody').append('<tr id="'+intIndex+'" class="'+cls+'"><td align="center">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td></tr>');
        }
    }
}
function addControls(intIndex,enableA,enableAdd){
    var strInnerHtml = "";
	var tableObj = document.getElementById("gridtableID");
	var e1 = document.createElement('tr');
    var td1 = document.createElement('td');
    var td2 = document.createElement('td');
    var td3 = document.createElement('td');
    var td4 = document.createElement('td');
    var td5 = document.createElement('td');
    var td6 = document.createElement('td');
    var td7 = document.createElement('td');
    var td8 = document.createElement('td');
    var td9 = document.createElement('td');
    var td10 = document.createElement('td');
    
    
    if(intIndex % 2==0)
		e1.className  = 'row1';
    else
    	e1.className  = 'row2';
    td1.align='center';
    td2.align='left';
    td3.align='left';
    td4.align='left';
    td5.align='left';
    td6.align='left';
    td7.align='left';
    td8.align='center';
    td9.align='center';
    td10.align='center';
    
    
    td1.innerHTML="<input class=checkbox type=checkbox name='chk" + intIndex + "' id='chk" + intIndex + "' >";

	td2.innerHTML = "<input class='x-form-text x-form-field' type='text' name='txtProductAttribute"+ intIndex + "' id='txtProductAttribute"+ intIndex + "' value='' style='width:93.5%;text-transform :uppercase;' size=100 maxlength=8 onkeyup='return fnEnterAlphaNumber(event, this);' onkeypress='return fnEnterAlphaNumber(event, this);' onBlur='fnEnterAlphaNumber(event, this);fnChangedRecord("+ intIndex +");'>"
	
	td3.innerHTML = "<input class='x-form-text x-form-field' type='text' name='txtProductAttrShortDesc"+ intIndex + "' id='txtProductAttrShortDesc"+ intIndex + "' value='' style='width:94.5%' size=180 maxlength=20 onBlur='fnChangedRecord("+ intIndex +");'>"

	td4.innerHTML = "<input class='x-form-text x-form-field' type='text' name='txtProductAttrDescription"+ intIndex + "' id='txtProductAttrDescription"+ intIndex + "' value='' style='width:94.5%' size=300 maxlength=45 onBlur='fnChangedRecord("+ intIndex +");'>"

    strInnerHtml = " <select   class='chosen-select'  style='width:100%' name='lstProductAttrType"+ intIndex + "' id='lstProductAttrType"+ intIndex + "' onChange=\"fnChangedRecord('"+ intIndex +"',this);\" size=1>";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code="select" /></option>";
    <% for (NumSubTabVb frNumTab : attributeTypeAC){%>
	   	strInnerHtml = strInnerHtml + "<option value = '<%=frNumTab.getNumSubTab()%>' ><%=frNumTab.getDescription()%></option>";
     <%}%>
    strInnerHtml = strInnerHtml + " </select>";
	td5.innerHTML= strInnerHtml;	
	
    strInnerHtml = " <select   class='chosen-select' style='width:100%' name='lstProductAttributeStatus"+ intIndex + "'  id='lstProductAttributeStatus"+ intIndex + "' onChange=\"fnChangedRecord('"+ intIndex +"',this);\" size=1>";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code="select" /></option>";
    <% for (int intidx = 0; intidx < statusAC.size(); intidx++){%>
    	<%NumSubTabVb frNumTab = (NumSubTabVb) statusAC.get(intidx);%>
	    	strInnerHtml = strInnerHtml + "<option value = '<%=frNumTab.getNumSubTab()%>' ><%=frNumTab.getDescription()%></option>";
     <%}%>
    strInnerHtml = strInnerHtml + " </select>";
    strInnerHtml = strInnerHtml + '<input type="hidden" name="htxtnewflag' + intIndex + '" id="htxtnewflag' + intIndex + '" value="true">';
    strInnerHtml = strInnerHtml + " <input type='hidden' name='htxtdatabasestatus" + intIndex + "' id='htxtdatabasestatus" + intIndex + "' value='0' >";
    strInnerHtml = strInnerHtml + " <input type='hidden' name='htxtdatabaserecodindicator" + intIndex + "' id='htxtdatabaserecodindicator" + intIndex + "' value='-1' >";
	strInnerHtml = strInnerHtml + " <input type='hidden' name='htxtaddflag" + intIndex + "' id='htxtaddflag" + intIndex + "' value='-1' >";    
    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtrecordflag" + intIndex + "' id = 'htxtrecordflag" + intIndex + "'> ";
    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtstatus" + intIndex + "' id = 'htxtstatus" + intIndex + "' value=-1> ";
    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtMaker" + intIndex + "' id = 'htxtMaker" + intIndex + "'> ";
    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtVerifier" + intIndex + "' id = 'htxtVerifier" + intIndex + "'> ";    
    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtDateCreated" + intIndex + "' id = 'htxtDateCreated" + intIndex + "'> ";
    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtDateLastModified" + intIndex + "' id = 'htxtDateLastModified" + intIndex + "'> ";
    td6.innerHTML= strInnerHtml;
    
    strInnerHtml = " <select   class='chosen-select'  style='width:100%' name='lstRecordIndicator"+ intIndex + "' id='lstRecordIndicator"+ intIndex + "' onChange=\"fnChangedRecord('"+ intIndex +"',this);\" size=1>";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code="select" /></option>";
    <% for (int intidx = 0; intidx < recordIndicatorAC.size(); intidx++){%>
    	<%NumSubTabVb frNumTab = (NumSubTabVb) recordIndicatorAC.get(intidx);%>
	    	strInnerHtml = strInnerHtml + "<option value = '<%=frNumTab.getNumSubTab()%>' ><%=frNumTab.getDescription()%></option>";
     <%}%>
    strInnerHtml = strInnerHtml + " </select>";
	td7.innerHTML= strInnerHtml;
	    //Maker
    td8.innerHTML= "<label type=text style='text-align:center;width: 80px;color:#000;' name='txtMaker" + intIndex + "' id='txtMaker" + intIndex + "'/>";
    //Verifier
    td9.innerHTML= "<label type=text style='text-align:center;width: 80px;color:#000;' name='txtVerifier" + intIndex + "' id='txtVerifier" + intIndex + "' />";
	if(enableA == true || enableA =="true"){
		td10.innerHTML=" <a  onClick='javascript:fnReviewView("+intIndex+");fnRevDrag();' style='cursor:hand;color:#4D6096;' href='#' name='Review"+intIndex+"'><message:message code='view' /></a>"; 
	}else{
    	td10.innerHTML= " <a  style='color: gray;'><message:message code='view' /></a>";
    }
    e1.appendChild(td1);
	e1.appendChild(td2);
	e1.appendChild(td3);
	e1.appendChild(td4);
	e1.appendChild(td5);
	e1.appendChild(td6);
	e1.appendChild(td7);
	e1.appendChild(td8);
	e1.appendChild(td9);
	e1.appendChild(td10);
	if(intIndex==0){
		tableObj.getElementsByTagName('tbody')[0].appendChild(e1);
	}else{
		if($('#gridtableID > tbody > tr#'+intIndex+'').length > 0){
			$('#gridtableID > tbody > tr#'+intIndex+'').html(td1);
			$('#gridtableID > tbody > tr#'+intIndex+'').append(td2);
			$('#gridtableID > tbody > tr#'+intIndex+'').append(td3);
			$('#gridtableID > tbody > tr#'+intIndex+'').append(td4);
			$('#gridtableID > tbody > tr#'+intIndex+'').append(td5);
			$('#gridtableID > tbody > tr#'+intIndex+'').append(td6);
			$('#gridtableID > tbody > tr#'+intIndex+'').append(td7);
			$('#gridtableID > tbody > tr#'+intIndex+'').append(td8);
			$('#gridtableID > tbody > tr#'+intIndex+'').append(td9);
			$('#gridtableID > tbody > tr#'+intIndex+'').append(td10);
		}else{
			tableObj.getElementsByTagName('tbody')[0].appendChild(e1);
		}
	}
 }

function fnExtraRecAdder(Obj){
    elename = '';
	var intidx = 0
	var check = 0;
	var intCount = document.frmProductAttributeLevels.htxtoffset.value;
	for (intidx=intCount-1 ; intidx < intCount ; intidx++){
		check = 0;
		if(!fnDoValidate(intidx)){return false;};
	}
	intidx = intidx + 1;
	addControls(intidx-1,false,true);
	document.frmProductAttributeLevels.htxtoffset.value = intidx;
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
    table.fnAdjustColumnSizing(false);
	var t = setTimeout(function () { table.fnAdjustColumnSizing(false);}, 100);
  }
function fnCheckAll(chkAllName){
	var eles =document.getElementsByTagName('input');
	var flag=false;
	for(var i=0;i<eles.length;i++){
		if(eles[i].type != 'checkbox' || eles[i].name.substr(0,3) !='chk' || eles[i].name == 'chkAll'){
			continue;
		}
		eles[i].checked=document.getElementById(chkAllName).checked;
	} 	
}  
function navPage(d){
	var index = parseInt(document.getElementById("txtMainPageCurrentPage").value);
	if(index == 0)
		index = index + 1;
	index +=d;
	refreshDataProvider1(index);	
}
function refreshDataProvider1(start){
	disableKeyFields(false);
	document.getElementById("isPagination").value = "true";
	document.getElementById("txtMainPageCurrentPage").value = start;
	document.getElementById("txtMainPageInternalStatus").value = start;
	fnSubmitForm("queryProductAttributeLevels.html","frmProductAttributeLevels");
}
function enableFormItems(booleanValue){
	var limit = document.frmProductAttributeLevels.elements.length;
	for (i=0;i<limit;i++) {
		document.frmProductAttributeLevels.elements[i].disabled = booleanValue;
	}
	var intCount = document.frmProductAttributeLevels.htxtoffset.value;
}
$(document).ready(function(){
	var cenH=$('#center').parent().height();
	
	var mvH=0;
	var pagH=0;
	var disTabH=0;
	var tabH=0;
	var actH=0;
	
	if($('#tableID').length>0){
		tabH=$('#tableID').height()+22;
	}
	if($('#divMakerVerifierInner').length>0){
		mvH=$('#divMakerVerifierInner').height();
	}
	if($('#divMakerVerifier')){
		pagH=$('#divMakerVerifier').height();
	}
	if($('.display > thead > tr').length>0){
		disTabH=$('.display > thead > tr').height();
	}
	
	var dataH=cenH - (tabH + pagH + mvH + disTabH); 
	var maxH=(dataH/cenH)*100;
	var maxDataH=(maxH/100)*cenH;
	table=$('.display').dataTable( {
		"scrollY":""+dataH+"px",
		"scrollCollapse": true,
		"paging": false,
		"searching": false,
		"info": false,
		"ordering": false,
		"destroy": false,
		"bAutoWidth": false,
        "columns": [
                  { width: "3%" },
                  { width: "10%" },
                  { width: "12%" },
                  { width: "22%" },
                  { width: "12%" },
                  { width: "10%" },
                  { width: "10%" },
                  { width: "7%" },
                  { width: "7%" },
                  { width: "7%" },
              ]
	     });
	    if($('.dataTables_scrollBody').length>0){
	    	$('.dataTables_scrollBody').css('max-height',maxDataH + "px");
	    }
		$(window).resize( function () {
			table.fnAdjustColumnSizing(false);
			var t = setTimeout(function () { table.fnAdjustColumnSizing(false);}, 100);
        });
        /* if(pAdd == "N"){
			if(document.getElementById('addRowGridFrl')){
				document.getElementById('addRowGridFrl').style.display = 'none';
			}
		} */
});
</script>
<form method="POST" name="frmProductAttributeLevels" id="frmProductAttributeLevels">
	<input type="hidden" name="MainPageInternalStatus" id="txtMainPageInternalStatus" value="<%=productAttributeLevelsVb.getInternalStatus() %>"/>
	<input type="hidden" name="MainPageCurrentPage" id="txtMainPageCurrentPage" value="<%=productAttributeLevelsVb.getCurrentPage() %>"/>
	<input type="hidden" name="MainPageTotalRows" id="txtMainPageTotalRows" value="<%=productAttributeLevelsVb.getTotalRows() %>"/>
	<input type="hidden" name="txtRecodCount" value="<%=intRecCount%>"/>
	<input type="hidden" name="isPagination" id="isPagination" value="false"/>
	<input type= "hidden" name="htxtoffset" value="<%=intRecCount == 0 ? 1: intRecCount%>">
	<input type="hidden" name="productAttribute" id="txtProductAttribute" value="<%= selectProductAttrVb.getProductAttribute()%>"/>
	<input type="hidden" name="productAttrShortDesc" id="txtProductAttrShortDesc" value="<%= selectProductAttrVb.getProductAttrShortDesc()%>"/>
	<input type="hidden" name="productAttrDescription" id="txtProductAttrDescription" value="<%= selectProductAttrVb.getProductAttrDescription()%>"/>
	<input type="hidden" name="productAttrType" id="lstProductAttrType" value="<%= selectProductAttrVb.getProductAttrType()%>"/>
	<input type="hidden" name="productAttrStatus" id="lstProductAttrStatus" value="<%= selectProductAttrVb.getProductAttrStatus()%>"/>
	<input type="hidden" name="attrRecordIndicator" id="lstAttrRecordIndicator" value="<%= selectProductAttrVb.getRecordIndicator()%>"/>
	<input type="hidden" name="dateCreation" value="<%=productAttributeLevelsVb.getDateCreation()%>"/>
	<input type="hidden" name="dateLastModified" value="<%=productAttributeLevelsVb.getDateLastModified()%>"/>
	<input type="hidden" name="maker" value="<%=productAttributeLevelsVb.getMaker()%>"/>
	<input type="hidden" name="verifier" value="<%=productAttributeLevelsVb.getVerifier()%>"/>
	<input type="hidden" name="csrfPreventionSalt" id="txtCsrfPreventionSalt" value="<c:out value='${csrfPreventionSalt}'/>"/>
	<%-- <input type="hidden" id="txtPendingRecordsCount" value="<%= productAttributeLevelsVb.getPendingRecordsCount()%>"/>
	<input type="hidden" id="txtOffsetRecordsCount" value="<%= productAttributeLevelsVb.getOffsetRecordsCount()%>"/> --%>
	<input type="hidden" id="idPreviousActionType" name="previousActionType"/>	
	<table width="100%" cellspacing="0" cellpadding="0" border="0" id="tableID">
		<tr>
		<td nowrap><message:message code="recordIndicator" /></td>
		<td >
	       <select class='chosen-select'  name="recordIndicator" id="lstRecordIndicator" style="width:185px;">
	       <option selected value="-1"><message:message code="select" /></option>
				<% for (Ctr = 0; Ctr < recordIndicatorAC.size(); Ctr++){
				vObjNumTab = (NumSubTabVb) recordIndicatorAC.get(Ctr);
				if (productAttributeLevelsVb.getRecordIndicator()== vObjNumTab.getNumSubTab()){%>
				<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
				<%}else{%>
				<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
				<%}}%>
				</select>
		</td>
		<td nowrap><message:message code="status" /></td>
		<td>
				<select class='chosen-select'  name="productAttLevelStatus" id="lstProductAttLevelStatus" style="width:383px;">
				<option value="-1"><message:message code="select" /></option>
				<% for (NumSubTabVb numSubTabVb : statusAC){
				if (productAttributeLevelsVb.getProductAttLevelStatus()== numSubTabVb.getNumSubTab()){%>
				<option Selected value = "<%=numSubTabVb.getNumSubTab()%>" >  <%=numSubTabVb.getDescription().trim()%></option>
				<%}else{%>
				<option value = "<%=numSubTabVb.getNumSubTab()%>" >  <%=numSubTabVb.getDescription().trim()%></option>
				<%}}%>
				</select>
		</td>
	</tr>
		<tr>
			<td id="tdID"><message:message code="productAttributeLevel" />&nbsp;<font color="#FF0000">*</font>&nbsp;</td>
			<td id="tdID">
				<select class='chosen-select'  name="productAttributeLevel" id="lstProductAttributeLevel" style="width:185px;">
				<option  value="-1"><message:message code="select" /></option>
				<% for (AlphaSubTabVb alphaSubTabVb : productAttrLevelAc){
					if (productAttributeLevelsVb.getProductAttributeLevel().equalsIgnoreCase(alphaSubTabVb.getAlphaSubTab())){%>
						<option Selected value = "<%=alphaSubTabVb.getAlphaSubTab()%>" >  <%=alphaSubTabVb.getDescription().trim()%></option>
					<%}else{%>
						<option value = "<%=alphaSubTabVb.getAlphaSubTab()%>" >  <%=alphaSubTabVb.getDescription().trim()%></option>
					<%}}%>
				</select>
			</td>
			<td id="tdID"><message:message code="description" /></td>
			<td id="tdID">
				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="productAttributeLevelDesc" style="width: 375px;"
				id="txtProductAttributeLevelDesc" maxlength="45" value="<%=productAttributeLevelsVb.getProductAttributeLevelDesc()%>">
			</td>			
		</tr>	
	</table>
	<div  style="width: 100%;!important; height:100%px;" >
	   <table class="display" id="gridtableID" style="width: 100%; !important;margin-top:0px !important;margin-bottom:0px !important;">
            <thead>
                <tr>
				<th class="ui-state-default" nowrap><input class=checkbox type="checkbox" name="chkAll" id="chkAll" onClick="javascript:fnCheckAll('chkAll')"/></th>
				<th style="width: 10%" class="ui-state-default" nowrap><message:message code="productAttr"/>&nbsp;<font color="#FF0000">*</font></th>
		        <th style="width: 12%" class="ui-state-default" nowrap><message:message code="shortDescription" /></th>
		        <th style="width: 22%" class="ui-state-default" nowrap><message:message code="description" /></th>
		        <th style="width: 12%" class="ui-state-default" nowrap><message:message code="attributeType" /></th>
		        <th style="width: 10%" class="ui-state-default" nowrap><message:message code="status" /></th>  
		        <th style="width: 10%" class="ui-state-default" nowrap><message:message code="recordIndicator" /></th>
		        <th style="width: 7%" class="ui-state-default" nowrap><message:message code="maker" /></th>
		        <th style="width: 7%" class="ui-state-default" nowrap><message:message code="verifier" /></th>
		        <th style="width: 7%" class="ui-state-default" nowrap><message:message code="review" /></th>
                </tr>
            </thead>
			<tbody></tbody>
		</table>
	</div>
<script>
<%if(productAttributesAC != null && actionType.equalsIgnoreCase("Clear")==false){%>
<%if (actionType.equalsIgnoreCase("Clear") == false && productAttributesAC.size() > 0 ){%>
	document.frmProductAttributeLevels.htxtoffset.value = <%=productAttributesAC.size()%>
	<%int intidx = 0;
	for(ProductAttributesVb productAttributesVb : productAttributesAC){
		if(intidx >0){ %> 
			<%-- changeAddImage('<%=intidx-1%>'); --%> 
		<%}%>
		<%if(productAttributesVb.getRecordIndicator() == 1){
			if("S".equalsIgnoreCase(strSeverity) && !"QueryResults".equalsIgnoreCase(actionType)){%>
				addControls(<%=intidx%>,false,false);
			<%}else{%>
				addControls(<%=intidx%>,true,true);
			<%}%>
		<%}else{%>
			addControls(<%=intidx%>,false,true);
		<%}
			if (productAttributesVb.isChecked()){ %>
        	document.getElementById("chk" + <%=intidx%>).checked = true;
         <%}%>
			document.getElementById("txtProductAttribute"+<%=intidx%>).value = "<%=productAttributesVb.getProductAttribute() %>";			
			document.getElementById("txtProductAttrShortDesc"+<%=intidx%>).value = "<%=productAttributesVb.getProductAttrShortDesc()%>";
			document.getElementById("txtProductAttrDescription"+<%=intidx%>).value = "<%=productAttributesVb.getProductAttrDescription()%>";
			document.getElementById("lstProductAttrType"+<%=intidx%>).value = "<%=productAttributesVb.getProductAttrType()%>";
			document.getElementById("lstProductAttributeStatus"+<%=intidx%>).value = "<%=productAttributesVb.getProductAttrStatus()%>";
			document.getElementById("htxtdatabasestatus"+<%=intidx%>).value = "<%=productAttributesVb.getProductAttrStatus()%>";
			document.getElementById("htxtnewflag" + <%=intidx%>).value="<%=productAttributesVb.isNewRecord()%>";
            document.getElementById("lstRecordIndicator" + <%=intidx%>).value = "<%=productAttributesVb.getRecordIndicator()%>";
     		document.getElementById("htxtdatabaserecodindicator" + <%=intidx%>).value="<%=productAttributesVb.getRecordIndicator()%>";
     		document.getElementById("htxtDateLastModified"+<%=intidx%>).value = "<%=productAttributesVb.getDateLastModified()%>";
     		document.getElementById("txtMaker" + <%=intidx%>).innerHTML = "<%=productAttributesVb.getMaker()!=0?""+productAttributesVb.getMaker():""%>";
     		document.getElementById("txtVerifier" + <%=intidx%>).innerHTML = "<%=productAttributesVb.getVerifier()!=0?""+productAttributesVb.getVerifier():""%>";
     		document.getElementById("htxtDateCreated"+<%=intidx%>).value = "<%=productAttributesVb.getDateCreation()%>";
			document.getElementById("htxtMaker" + <%=intidx%>).value =  "<%=productAttributesVb.getMaker()!=0?""+productAttributesVb.getMaker():""%>";
			document.getElementById("htxtVerifier" + <%=intidx%>).value = "<%=productAttributesVb.getVerifier()!=0?""+productAttributesVb.getVerifier():""%>";		
	<%intidx++;
	}
	if(intRecCount < 20){
		for(intRecCount=intRecCount+1;intRecCount<21;intRecCount++){
		%>
		$('#gridtableID > tbody').append('<tr id="<%=intRecCount-1%>" <%if(intRecCount%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>><td align="center">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td></tr>');
	<%}}
}}else {%>
	createControls(20, addProfile);
<%}%>
document.getElementById('idPreviousActionType').value = actionType;
</script>
<div width="100%" id="divMakerVerifier">

	<div id="addRowGridFrl">
		<a href="#" title="Add Row" onclick="javascript:fnExtraRecAdder(this);" class="msgButton" style="text-decoration:none;margin:0px !important;border-radius:0px !important;">Add Row</a>
	</div>
	
<%if (intRecCount >= 1  && "S".equalsIgnoreCase(strSeverity)){%>
 	<hr id="hrcol">
 	<table style="font-family:Arial;font-weight:bold;" border="0" width="100%" cellspacing=0 >
   	<tr>
    	<td width="90%" style="visibility: visible;color:#000;" >&nbsp;&nbsp;
     	<message:message code="displayingRecords" /> <%=displayMessage%>
    	</td>
    	<%if(index > 1){%>
    		<td width="100" class="rgt" style="visibility:visible; cursor: pointer;" >
    		<img id = "imgprevious" onclick="navPage(-1)" src="images/prev_on.gif" title="<message:message code="clickToMovePrevious" />" style="cursor:hand;">
    		</td>
    	<%}else{%>
    		<td width="100" class="rgt" style="visibility:visible;" >
    		<img id = "imgprevious" onclick="" src="images/prev_off.gif" title="" >
    		</td>
    	<%}if ((index * pageSize) < totalRows){%>
    		<td width="100" class="left" style="visibility:visible; cursor: pointer;" >
    		<img id = "imgprevious" onclick="navPage(1);" src="images/next_on.gif" title="<message:message code="clickToMoveNext" />" style="cursor:hand;">
    		</td>
    	<%}else{%>
    		<td width="100" class="left" style="visibility:visible;" >
    		<img id = "imgprevious" onclick="" src="images/next_off.gif" title="" >
    		</td>
    	<%}if (intRecCount > intDisplaySize)
		intRecCount = intDisplaySize ;%>
   </tr>
 </table>
<%}%>
</div>
</form>

<%if (!"Clear".equalsIgnoreCase(actionType)){%>
		<div id="divMakerVerifier1">
 		<div id="divMakerVerifierInner">
	  		<table border="0"  cellpadding="0" cellspacing="0"  id="makerTable1" width="98%">
					<tr style="background-color: #C9D8EB;">
						<td nowrap width="43.3%" style="padding-left:10px;padding-top:3px;padding-bottom:3px;">
							<b><message:message code="maker"/>&nbsp;&nbsp;&nbsp;:&nbsp;&nbsp;</b>
							<% if (productAttributeLevelsVb.getMaker() != 0){%> <%=productAttributeLevelsVb.getMaker()%> 
							<input type="hidden" name="htxtmainverifier" value="<%=productAttributeLevelsVb.getMaker()%>"/><%}%>					
						</td>
						<td nowrap width="33.3%" style="padding-top:3px;padding-bottom:3px;">
							<b><message:message code="name"/>&nbsp;:&nbsp;&nbsp;</b>
							<% if (productAttributeLevelsVb.getMaker() != 0){%> <%=productAttributeLevelsVb.getMakerName()%> <%}%>
							<input type="hidden" name="makerName" value="<%=productAttributeLevelsVb.getMakerName()%>"/>
						</td>
						<td nowrap style="float: right;padding-top:3px;padding-bottom:3px; padding-right: 10px;">
							<div style="width:190px;text-align: left;">
								<b><message:message code="dateCreated"/>&nbsp;&nbsp;:&nbsp;&nbsp;</b>
								<%=productAttributeLevelsVb.getDateCreation()%>
								<input type="hidden" name="dateCreation" value="<%=productAttributeLevelsVb.getDateCreation()%>"/>
							</div>
						</td>
					</tr>
			</table>
			<table border="0"  cellpadding="0" cellspacing="0"  id="makerTable1" width="98%">
					<tr style="background-color: #C9D8EB;">
					<td nowrap width="43.3%" style="padding-left:10px;padding-top:3px;padding-bottom:3px;">
						<b><message:message code="verifier" />&nbsp;:&nbsp;&nbsp;</b>
						<%if (productAttributeLevelsVb.getVerifier() != 0){%> <%=productAttributeLevelsVb.getVerifier()%> 
						<input type="hidden" name="htxtmainverifier" value="<%=productAttributeLevelsVb.getVerifier()%>"/><%}%>					
					</td>
					<td nowrap width="33.3%" style="padding-top:3px;padding-bottom:3px;">
						<b><message:message code="name" />&nbsp;:&nbsp;&nbsp;</b>
						<% if (productAttributeLevelsVb.getVerifier() != 0){%> <%=productAttributeLevelsVb.getVerifierName()%> <%}%>
						<input type="hidden" name="verifierName" value="<%=productAttributeLevelsVb.getVerifierName()%>"/>
					</td>
					<td nowrap style="float: right;padding-top:3px;padding-bottom:3px; padding-right: 10px;">
						<div style="width:190px;text-align: left;">
							<b><message:message code="dateModified" />&nbsp;:&nbsp;&nbsp;</b>
							<%=productAttributeLevelsVb.getDateLastModified()%>
							<input type="hidden" name="dateLastModified" value="<%=productAttributeLevelsVb.getDateLastModified()%>"/>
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
			actionType = '<%=productAttributeLevelsVb.getPreviousActionType()%>';
			showAlert("<message:message code='error' javaScriptEscape='true' />", "<%=strResult%>", 'error', '');
		</script>	
<%}else if("S".equalsIgnoreCase(strSeverity)){%>
		<script>
			document.frmProductAttributeLevels.txtMainPageTotalRows.value = 0;
			showAlert("<message:message code='success' javaScriptEscape='true' />", "<%=strResult%>", '', '');
			enableFormItems(true);
			document.getElementById("divMakerVerifier").style.display='none';
		</script>
<%}}
if(productAttributeLevelsVb.getTotalRows() > 0 && "S".equalsIgnoreCase(strSeverity)){ %>
<script language="JavaScript">
	disableKeyFields(true);
</script>
<%}%>
</form>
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
		<div id="show_hide" style="margin-top:5px;cursor:pointer;" class="x-tool x-tool-toggle "></div>
		<span class="wowwindow-title"><message:message code="productAttributes" />&nbsp;<message:message code="query" /></span>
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
  </script>
<style>
  #addRowGridFrl{
	 border-top: 1px solid #005a89;
	 text-align:right;
	 padding-top:5px;
	 padding-bottom:5px;
	 height:auto;
}
 </style>