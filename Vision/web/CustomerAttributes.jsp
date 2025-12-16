<%@page import="com.vision.util.CommonUtils"%>
<%@page import="com.vision.vb.CustomerAttributeLevelsVb"%>
<%@page import="com.vision.vb.CustomerAttributesVb"%>
<%@page import="com.vision.vb.CustomerAttributesVb"%>
<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@include file="taglib_includes.jsp" %>
<%@include file="MagnifierFunction.jsp"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@page import="com.vision.util.Constants"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.wb.MenuWb"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.vb.CustomerAttributeLevelsVb"%>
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
  	ArrayList<CustomerAttributesVb> customerAttributesAC     = null;
  	String strMakerName       = "";
	String strVerifierName    = "";
	NumSubTabVb vObjNumTab   = null;
	CustomerAttributeLevelsVb customerAttributeLevelsVb = null;
	CustomerAttributesVb selectCustomerAttrVb = new CustomerAttributesVb();
	ExceptionCode exceptionCode = null;
	ArrayList<NumSubTabVb> statusAC = null;
	ArrayList<AlphaSubTabVb> customerAttrLevelAc = null;
	ArrayList<NumSubTabVb> recordIndicatorAC = null;
	ArrayList<NumSubTabVb> attributeTypeAC = null;
	int queryPopupLength = -1;
	if(session.getAttribute("QueryPopupResult")!=null){
		String listResult =(String) session.getAttribute("QueryPopupResult");
		queryPopupLength = Integer.parseInt(listResult);
	}
	if(httpses.getAttribute("ChildObject") != null){
		selectCustomerAttrVb = (CustomerAttributesVb)httpses.getAttribute("ChildObject");
	}
	if(httpses.getAttribute("pageLoadValues") != null){
		List list = (ArrayList)httpses.getAttribute("pageLoadValues");	
		if (list != null && list.size()>0){
			statusAC = (ArrayList) list.get(0);
			recordIndicatorAC = (ArrayList) list.get(1);
			attributeTypeAC = (ArrayList) list.get(2);
			customerAttrLevelAc = (ArrayList) list.get(3);
		}
	}
	if("Clear".equalsIgnoreCase(actionType)){
		customerAttributeLevelsVb = new CustomerAttributeLevelsVb();
		customerAttributesAC = new ArrayList();
		CustomerAttributesVb custAttrVb = new CustomerAttributesVb();
		customerAttributesAC.add(custAttrVb);
		customerAttributeLevelsVb.setCustomerAttributesList(customerAttributesAC);
	}
	if(request.getAttribute("QueryResults") != null){
		List queryList = (ArrayList)request.getAttribute("QueryResults");
		actionType = (String)queryList.get(0);
		exceptionCode = (ExceptionCode)queryList.get(1);
		customerAttributeLevelsVb = (CustomerAttributeLevelsVb)exceptionCode.getOtherInfo();
		if(exceptionCode.getErrorCode() == 1){
			strSeverity = "S";
			customerAttributesAC = (ArrayList)exceptionCode.getResponse();
		}else{
			strSeverity = "F";
			strResult = exceptionCode.getErrorMsg(); 
		}
		intRecCount = customerAttributesAC.size();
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
		customerAttributeLevelsVb = (CustomerAttributeLevelsVb)exceptionCode.getOtherInfo();
		actionType = exceptionCode.getActionType();
		customerAttributesAC = (ArrayList)exceptionCode.getResponse();
		if(customerAttributesAC != null){
			intRecCount = customerAttributesAC.size();
		}
		
	}
	String strLastMove     = "";
	int intDisplaySize     = Constants.PAGE_DISPLAY_SIZE;
	int intPreviousCount   = 0;
	int intNextCount       = 0;
	long totalRows = customerAttributeLevelsVb.getTotalRows();
	int index = (customerAttributeLevelsVb.getCurrentPage()==0 ? 1: customerAttributeLevelsVb.getCurrentPage());
	ResourceBundle rsb = CommonUtils.getResourceManger();
 	String displayMessage = (((index-1) * pageSize) +1)+"    "+ CommonUtils.getErrorMsg("to ",rsb) +"    "+ ((index * pageSize) > customerAttributeLevelsVb.getTotalRows() ? customerAttributeLevelsVb.getTotalRows() : (index * pageSize)) +"    "+ CommonUtils.getErrorMsg("of ",rsb) +"    "+ customerAttributeLevelsVb.getTotalRows();
%>
<script type="text/javascript" src="js/jquery.dataTables.js"></script>

<script>
var dbStatus = '<%=customerAttributeLevelsVb.getDbStatus()%>';
screenVerificationReqd = '<%=customerAttributeLevelsVb.isVerificationRequired()%>';
actionType = '<%=actionType%>';
pAdd = 'N';
actionSeverity = '<%=strSeverity%>';

<%if(customerAttributesAC != null){%>
	dynamicRowsSize = '<%=customerAttributesAC.size()%>';
	<%if(customerAttributesAC.size() == 0){%>
		dynamicRowsSize = 1;
<%}%>
var intInitIndex = <%if(customerAttributesAC.size()<=0){%>0<%}else{%><%=customerAttributesAC.size() > intDisplaySize ? intDisplaySize : customerAttributesAC.size()-1 %><%}%>;
<%}else{%>
	var intInitIndex=0;
	<%if(customerAttributesAC == null){%>
		dynamicRowsSize = 1;
	<%}%>
<%}%>
mainMaker = '<%=customerAttributeLevelsVb.getMaker()%>';
isSpecialScreen = true;
window.history.forward(-1);
function disableKeyFields(booleanValue){
	document.frmCustomerAttributes.lstCustomerAttributeLevel.disabled = booleanValue;
	$('#lstCustomerAttributeLevel').trigger("liszt:updated");
	document.frmCustomerAttributes.lstRecordIndicator.disabled = booleanValue;
	$('#lstRecordIndicator').trigger("liszt:updated");
	for( i=0;i <= intInitIndex; i++){
		if($('#htxtnewflag'+i).val()!="true"){
			document.getElementById("txtCustomerAttribute"+i).disabled = booleanValue;
			if(booleanValue==true){
				$("#txtCustomerAttribute"+i).css('border','none');
				$("#txtCustomerAttribute"+i).css('background','none');
				
			}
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
	document.frmCustomerAttributes.txtMainPageTotalRows.value = 0;
	document.frmCustomerAttributes.txtMainPageInternalStatus.value = 0;
	document.frmCustomerAttributes.txtMainPageCurrentPage.value = 0;
	fnSubmitForm("queryCustomerAttributeLevels.html","frmCustomerAttributes");
}
function fnCopy(){
	document.getElementById('idPreviousActionType').value = 'Copy';
	setDynaProfile(dynamicRowsSize, 'Copy',screenVerificationReqd,currentMaker, pAdd, pModify, pDelete, pInquiry, pVerification);
	disableKeyFields(false);
	if(document.getElementById("divMakerVerifier1")){
		document.getElementById("divMakerVerifier1").style.display='none';
	}
	$("#divMakerVerifier > table").css('display','none');
 	$("#divMakerVerifier > hr").css('display','none');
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
	document.getElementById("txtCustomerAttribute").value = document.getElementById("txtCustomerAttribute0").value;
	document.getElementById("txtCustomerAttrDescription").value = document.getElementById("txtCustomerAttrDescription0").value;
	document.getElementById("lstCustomerAttrStatus").value = document.getElementById("lstCustomerAttributeStatus0").value;
	document.getElementById("lstAttrRecordIndicator").value = document.getElementById("lstRecordIndicator0").value;
	queryString = $("#frmCustomerAttributes").serialize();
    if(ajx_req1){
	  	ajx_req1.abort();
   	}
    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'queryPopupCustomerAttributeLevels.html?'+queryString,
	 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	 	  beforeSend: function (){
         		 showProgressBar();
         		 document.getElementById('lightcontent').style.display='none';
				 document.getElementById('fadecontent').style.display='none';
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
function fnQuery(){
	<%if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length()>0){%>
		sessionStorage.removeItem("popup");
		disableKeyFields(false);
		enableFormItems(false);
		document.getElementById("txtCustomerAttribute").value = document.getElementById("txtCustomerAttribute0").value;
			document.getElementById("txtCustomerAttrDescription").value = document.getElementById("txtCustomerAttrDescription0").value;
		document.getElementById("lstCustomerAttrStatus").value = document.getElementById("lstCustomerAttributeStatus0").value;
		document.getElementById("lstAttrRecordIndicator").value = document.getElementById("lstRecordIndicator0").value;
			$("#txtCsrfPreventionSalt").prop("disabled",false);
		fnSubmitForm("queryCustomerAttributeLevels.html","frmCustomerAttributes");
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
	var customerAttributeLevel = document.getElementById('lstCustomerAttributeLevel').value;
	var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
	var queryString='';
	queryString=queryString+'customerAttributeLevel='+customerAttributeLevel;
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
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'reviewCustomerAttributeLevels.html?'+queryString,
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
function fnReviewView(intIndex){
	var customerAttributeLevel = document.getElementById('lstCustomerAttributeLevel').value;
	var customerAttribute = document.getElementById('txtCustomerAttribute'+intIndex).value;
	var queryString='';
	queryString=queryString+'&customerAttributeLevel='+customerAttributeLevel;
	queryString=queryString+'&customerAttribute='+customerAttribute;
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
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'reviewCustomerAttributes.html?'+queryString,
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
function fnClear(){
   $("#txtCsrfPreventionSalt").prop("disabled",false);
	fnSubmitForm("clearCustomerAttributeLevels.html","frmCustomerAttributes");
}
var array;
function fnValidate(operation){
	if(!stringHasValue(document.getElementById('lstCustomerAttributeLevel').value)){
		showAlert("<message:message code='CustomerAttributeLevel' javaScriptEscape='true' />", "<message:message code='alertCustomerAttributeLevel' javaScriptEscape='true' />", 'error', 'lstCustomerAttributeLevel');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtCustomerAttributeLevelDesc').value)){
		showAlert("<message:message code='description' javaScriptEscape='true' />", "<message:message code='alertCustomerAttributeLevelDescription' javaScriptEscape='true' />", 'error', 'txtCustomerAttributeLevelDesc');		
		return false;
	}

	if(document.getElementById('lstCustomerAttLevelStatus').value == '-1'){
		document.getElementById('lstCustomerAttLevelStatus').value = 0;
		$('#lstCustomerAttLevelStatus'+i).trigger("liszt:updated");
	} 
	 
    array= new Array(); 
	var flag = false;
	var pendingRecordCount = 0;
	var intCount = document.frmCustomerAttributes.htxtoffset.value;
	for (intidx=0 ; intidx < intCount ; intidx++){
		if(document.getElementById("chk"+intidx).checked){
			flag = true;
			if(!fnDoValidate(intidx)){return false;};
			if(!fnValidateDynamicScreens(operation, pVerification,  currentMaker, 'lstCustomerAttributeStatus'+ intidx, "lstRecordIndicator"+ intidx, "htxtdatabasestatus"+ intidx, "txtMaker"+ intidx)){return false;};
		}
		if(document.getElementById("lstRecordIndicator" + intidx).value != 0)
			pendingRecordCount++;
		array.push(document.getElementById("txtCustomerAttribute" + intidx).value);
	}
	for(var i=0;i<array.length;i++){
		for(var j=i+1;j<array.length;j++){
			if(array[i]==array[j]){
				showAlert("<message:message code='customerAttribute' javaScriptEscape='true' />", "<message:message code='alertCustomerAttributeIsAlreadyPresent' javaScriptEscape='true' />", 'error', '');
				return false;
			}
		}
	}
	if(!flag &&  operation == 'Delete'){
        showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertYouCannotDeleteCusromerAttributeLevelPleaseSelectOneCustomerAttribute' javaScriptEscape='true' /> ", 'error', '');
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
			showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertPendingCustomerAttributerecords' javaScriptEscape='true' /> "+content, 'error', '');
			return false;
		}
		if(!flag && document.getElementById("lstRecordIndicator").value != 0 && document.getElementById("lstRecordIndicator").value != 3 && pendingRecordCount>0){
			$.msgBox({
			    title:"<message:message code='confirm' javaScriptEscape='true' />",
			    content:"<message:message code='alertDoyouwantto' javaScriptEscape='true' /> "+content+"<message:message code='confirmCustomerAttributeLevelsAllCustomerAttributesRecords' javaScriptEscape='true' />"+"\n"+"<message:message code='alertClickYesProceed' javaScriptEscape='true' />",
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
	if(!stringHasValue(document.getElementById('txtCustomerAttribute'+ intidx).value)){
		showAlert("<message:message code='customerAttribute' javaScriptEscape='true' />", "<message:message code='alertCustomerAttribute' javaScriptEscape='true' />", 'error', 'txtCustomerAttribute'+ intidx);		
		return false;
	}
	
	if(!stringHasValue(document.getElementById('txtCustomerAttrDescription'+ intidx).value)){
		showAlert("<message:message code='description' javaScriptEscape='true' />", "<message:message code='alertDescription' javaScriptEscape='true' />", 'error', 'txtCustomerAttrDescription'+ intidx);
		return false;
	}
	
    if (document.getElementById('lstCustomerAttributeStatus'+ intidx).value == -1){
    	document.getElementById('lstCustomerAttributeStatus'+ intidx).value = 0;
    	$('#lstCustomerAttributeStatus'+ intidx).trigger("liszt:updated");
    }
	return true;
}

function fnAdd(){
	if(fnValidate('Add')){
		 if(document.getElementById('lstCustomerAttLevelStatus').value != 0){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertAdditionofonlyactiverecordisallowed' javaScriptEscape='true' />", 'error', 'lstCustomerAttLevelStatus');
			return;
		}	
		fnSubmitForm("addCustomerAttributeLevels.html","frmCustomerAttributes");
	}
}
function fnModify(){
	if(fnValidate('Modify')){
		if(dbStatus == 9 && document.getElementById('lstCustomerAttLevelStatus').value == 9){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertCannotmodifyadeletedrecord' javaScriptEscape='true' />", 'error', 'lstCustomerAttLevelStatus');			
			return false;
		}
		if(document.getElementById('lstRecordIndicator').value == 3){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertDeletePendingrecordscannotbemodified' javaScriptEscape='true' />", 'error', 'lstCustomerAttLevelStatus');			
			return false;
		}
		if(document.getElementById('lstCustomerAttLevelStatus').value == 9){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertDeleteStatuscannotbesetthroughModifyoption' javaScriptEscape='true' />", 'error', 'lstCustomerAttLevelStatus');
			return false;
		}
		if ((!(dbStatus == 0)) && (!(document.getElementById('lstCustomerAttLevelStatus').value == 0))){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertModifyallowedonlyforActiveRecord' javaScriptEscape='true' />", 'error', 'lstCustomerAttLevelStatus');			
			return false;
		}
		if(document.getElementById('lstRecordIndicator').value == 2 && (document.getElementById('lstCustomerAttLevelStatus').value == 1 
						|| document.getElementById('lstCustomerAttLevelStatus').value == 9 || document.getElementById('lstCustomerAttLevelStatus').value == 2)){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertOnlyactiverecordisallowedforAddPending' javaScriptEscape='true' />", 'error', 'lstCustomerAttLevelStatus');			
			return false;
		}
		if(document.getElementById('lstRecordIndicator').value == 2 && document.getElementById('lstCustomerAttLevelStatus').value !=0){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertOnlyactiverecordisallowedforAddPending' javaScriptEscape='true' />", 'error', 'lstCustomerAttLevelStatus');			
			return false;
		}
		if(document.getElementById('lstRecordIndicator').value == -1 && document.getElementById('lstCustomerAttLevelStatus').value != 0){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertAdditionofonlyactiverecordisallowed' javaScriptEscape='true' />", 'error', 'lstCustomerAttLevelStatus');			
			return false;
		}		
		fnSubmitForm("modifyCustomerAttributeLevels.html","frmCustomerAttributes");
	}
}
function fnDelete(){
	if(fnValidate('Delete')){
		if (dbStatus == 9){
			showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertRecordhasalreadybeendeleted' javaScriptEscape='true' />", 'error', 'lstCustomerAttLevelStatus');			
			return false;
		}
		fnSubmitForm("deleteCustomerAttributeLevels.html","frmCustomerAttributes");
	}
}
function fnReject(){
	if(fnValidate('Reject')){
		fnSubmitForm("rejectCustomerAttributeLevels.html","frmCustomerAttributes");
	}
}
function fnConfirmRejAppr(operation){
	var action ="";
	if(operation == 'Reject')
		fnSubmitForm("rejectCustomerAttributeLevels.html","frmCustomerAttributes");
	else if(operation == 'Approve')
		fnSubmitForm("approveCustomerAttributeLevels.html","frmCustomerAttributes");
	else
		fnSubmitForm("deleteCustomerAttributeLevels.html","frmCustomerAttributes");
}
function fnApprove(){
	if(fnValidate('Approve')){
		document.frmCustomerAttributes.action="approveCustomerAttributeLevels.html";
		fnSubmitForm("approveCustomerAttributeLevels.html","frmCustomerAttributes");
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
			$('#gridtableID > tbody').append('<tr id="'+intIndex+'" class="'+cls+'"><td align="center">&nbsp;</td><td align="left">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td></tr>');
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
   
    
    if(intIndex % 2==0)
		e1.className  = 'row1';
    else
    	e1.className  = 'row2';
    td1.align='center';
    td2.align='left';
    td3.align='left';
    td4.align='center';
    td5.align='center';
    td6.align='center';
    td7.align='center';
    td8.align='center';
    td1.innerHTML="<input class=checkbox type=checkbox name='chk" + intIndex + "' id='chk" + intIndex + "'>";

	td2.innerHTML = "<input class='x-form-text x-form-field' type='text' name='txtCustomerAttribute"+ intIndex + "' id='txtCustomerAttribute"+ intIndex + "' value='' style='width:95%;text-transform:uppercase;' size=100 maxlength=7 onkeyup='return fnEnterAlphaNumber(event, this);' onkeypress='return fnEnterAlphaNumber(event, this);' onBlur='fnEnterAlphaNumber(event, this);fnChangedRecord("+ intIndex +");'>"
	
	td3.innerHTML = "<input class='x-form-text x-form-field' type='text' name='txtCustomerAttrDescription"+ intIndex + "' id='txtCustomerAttrDescription"+ intIndex + "' value='' style='width:97%' size=300 maxlength=45 onBlur='fnChangedRecord("+ intIndex +");'>"
	
    strInnerHtml = " <select  class='chosen-select' style='width:100%' name='lstCustomerAttributeStatus"+ intIndex + "'  id='lstCustomerAttributeStatus"+ intIndex + "' onChange=\"fnChangedRecord('"+ intIndex +"',this);\" size=1>";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code='select'/></option>";
    <% for (int intidx = 0; intidx < statusAC.size(); intidx++){%>
    	<%NumSubTabVb frNumTab = (NumSubTabVb) statusAC.get(intidx);%>
	    	strInnerHtml = strInnerHtml + "<option value = '<%=frNumTab.getNumSubTab()%>' ><%=frNumTab.getDescription()%></option>";
     <%}%>
    strInnerHtml = strInnerHtml + " </select>";
    strInnerHtml = strInnerHtml + '<input type="hidden" name="htxtnewflag' + intIndex + '" id="htxtnewflag' + intIndex + '" value="true">';
    strInnerHtml = strInnerHtml + " <input type='hidden' name='htxtdatabasestatus" + intIndex + "' id='htxtdatabasestatus" + intIndex + "' value='0' >";
    strInnerHtml = strInnerHtml + " <input type='hidden' name='htxtdatabaserecodindicator" + intIndex + "' id='htxtdatabaserecodindicator" + intIndex + "' value='-1' >";
	strInnerHtml = strInnerHtml + " <input type='hidden' name='htxtaddflag" + intIndex + "' id='htxtaddflag" + intIndex + "' value='-1' >";
	strInnerHtml = strInnerHtml + " <input type ='hidden' name = 'htxtrecordflag" + intIndex + "' id = 'htxtrecordflag" + intIndex + "'> ";
    strInnerHtml = strInnerHtml + " <input type ='hidden' name = 'htxtstatus" + intIndex + "' id = 'htxtstatus" + intIndex + "' value=-1> ";
    strInnerHtml = strInnerHtml + " <input type ='hidden' name = 'htxtMaker" + intIndex + "' id = 'htxtMaker" + intIndex + "'> ";
    strInnerHtml = strInnerHtml + " <input type ='hidden' name = 'htxtVerifier" + intIndex + "' id = 'htxtVerifier" + intIndex + "'> ";    
    strInnerHtml = strInnerHtml + " <input type ='hidden' name = 'htxtDateCreated" + intIndex + "' id = 'htxtDateCreated" + intIndex + "'> ";
    strInnerHtml = strInnerHtml + " <input type ='hidden' name = 'htxtDateLastModified" + intIndex + "' id = 'htxtDateLastModified" + intIndex + "'> ";
       
    td4.innerHTML= strInnerHtml;
    
    strInnerHtml = "<select  class='chosen-select' style='width:100%' name='lstRecordIndicator"+ intIndex + "' id='lstRecordIndicator"+ intIndex + "' onChange=\"fnChangedRecord('"+ intIndex +"',this);\" size=1>";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code='select'/></option>";
    <% for (int intidx = 0; intidx < recordIndicatorAC.size(); intidx++){%>
    	<%NumSubTabVb frNumTab = (NumSubTabVb) recordIndicatorAC.get(intidx);%>
	    	strInnerHtml = strInnerHtml + "<option value = '<%=frNumTab.getNumSubTab()%>' ><%=frNumTab.getDescription()%></option>";
     <%}%>
    strInnerHtml = strInnerHtml + " </select>";
	td5.innerHTML= strInnerHtml;
	    //Maker
    td6.innerHTML= "<label type=text style='text-align:center;width: 100px;color:#000;' name='txtMaker" + intIndex + "' id='txtMaker" + intIndex + "'/>";
    //Verifier
      
    td7.innerHTML= "<label type=text style='text-align:center;width: 100px;color:#000;' name='txtVerifier" + intIndex + "' id='txtVerifier" + intIndex + "' />";
	if(enableA == true || enableA =="true"){
		td8.innerHTML=" <a  onClick='javascript:fnReviewView("+intIndex+");fnRevDrag();' style='cursor:hand;color:#4D6096;' href='#' name='Review"+intIndex+"'><message:message code='view' /></a>"; 
	}else{
    	td8.innerHTML= " <a  style='color: gray;'><message:message code='view' /></a>";
    }
    e1.appendChild(td1);
	e1.appendChild(td2);
	e1.appendChild(td3);
	e1.appendChild(td4);
	e1.appendChild(td5);
	e1.appendChild(td6);
	e1.appendChild(td7);
	e1.appendChild(td8);
	
	/* e1.appendChild(td11); */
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
		}else{
			tableObj.getElementsByTagName('tbody')[0].appendChild(e1);
		}
	}
 }

function fnExtraRecAdder(Obj){
    elename = '';
	var intidx = 0
	var check = 0;
	var intCount = document.frmCustomerAttributes.htxtoffset.value;
	for (intidx=intCount-1 ; intidx < intCount ; intidx++){
		check = 0;
		if(!fnDoValidate(intidx)){return false;};
	}
	intidx = intidx + 1;
	addControls(intidx-1,false,true);
	document.frmCustomerAttributes.htxtoffset.value = intidx;
	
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
function changeAddImage(index){
	var Obj =  document.getElementById('imgAddCtrl'+index);
	if(Obj.style) { Obj.style.cursor = "";}
	Obj.src='images/minus.gif';
	Obj.disabled=true;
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
	fnSubmitForm("queryCustomerAttributeLevels.html","frmCustomerAttributes");
}
function enableFormItems(booleanValue){
	var limit = document.frmCustomerAttributes.elements.length;
	for (i=0;i<limit;i++) {
		document.frmCustomerAttributes.elements[i].disabled = booleanValue;
	}
	var intCount = document.frmCustomerAttributes.htxtoffset.value;
}
$(document).ready(function(){
	var cenH=$('#center').parent().height();
	
	var mvH=0;
	var pagH=0;
	var disTabH=0;
	var tabH=0;
	var actH=0;
	
	if($('#tableID').length>0){
		tabH=$('#tableID').height();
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
	
	var dataH=cenH - (tabH + pagH + mvH + disTabH + 30); 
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
		"sScrollX": "99%",
		"sScrollXInner": "100%",
		"bAutoWidth": false,
        "columns": [
                  { width: "3%" },
                  { width: "18%" },
                  { width: "30%" },
                  { width: "10%" },
                  { width: "13%" },
                  { width: "10%" },
                  { width: "10%" },
                  { width: "10%" },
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
<form method="POST" name="frmCustomerAttributes" id="frmCustomerAttributes">
	<input type="hidden" name="MainPageInternalStatus" id="txtMainPageInternalStatus" value="<%=customerAttributeLevelsVb.getInternalStatus() %>"/>
	<input type="hidden" name="MainPageCurrentPage" id="txtMainPageCurrentPage" value="<%=customerAttributeLevelsVb.getCurrentPage() %>"/>
	<input type="hidden" name="MainPageTotalRows" id="txtMainPageTotalRows" value="<%=customerAttributeLevelsVb.getTotalRows() %>"/>
	<input type="hidden" name="txtRecodCount" value="<%=intRecCount%>"/>
	<input type="hidden" name="isPagination" id="isPagination" value="false"/>
	<input type= "hidden" name="htxtoffset" id="htxtoffset" value="<%=intRecCount == 0 ? 1: intRecCount%>">
	<input type="hidden" name="customerAttribute" id="txtCustomerAttribute" value="<%= selectCustomerAttrVb.getCustomerAttribute()%>"/>
	<input type="hidden" name="customerAttrDesc" id="txtCustomerAttrShortDesc" value="<%= selectCustomerAttrVb.getCustomerAttrShortDesc()%>"/>
	<input type="hidden" name="customerAttrDescription" id="txtCustomerAttrDescription" value="<%= selectCustomerAttrVb.getCustomerAttrDescription()%>"/>
	<input type="hidden" name="customerAttrType" id="lstCustomerAttrType" value="<%= selectCustomerAttrVb.getCustomerAttrType()%>"/>
	<input type="hidden" name="customerAttrStatus" id="lstCustomerAttrStatus" value="<%= selectCustomerAttrVb.getCustomerAttrStatus()%>"/>
	<input type="hidden" name="attrRecordIndicator" id="lstAttrRecordIndicator" value="<%= selectCustomerAttrVb.getRecordIndicator()%>"/>
	<input type="hidden" name="maker" id="htxmainmaker" value="<%=customerAttributeLevelsVb.getMaker()%>"/>
	<input type="hidden" name="verifier" id="htxmainverifier" value="<%=customerAttributeLevelsVb.getVerifier()%>"/>
	<input type="hidden" name="dateLastModified" id="htxLastModified" value="<%=customerAttributeLevelsVb.getDateLastModified()%>"/>
	<input type="hidden" name="dateCreation" id="htxCreation" value="<%=customerAttributeLevelsVb.getDateCreation()%>"/>
	<input type="hidden" name="csrfPreventionSalt" id="txtCsrfPreventionSalt" value="<c:out value='${csrfPreventionSalt}'/>"/>
	
	<input type="hidden" id="idPreviousActionType" name="previousActionType"/>	
	<table width="80%" cellspacing="0" cellpadding="0" border="0" id="tableID">
		<tr>
		<td nowrap><message:message code="recordIndicator" /></td>
		<td>
	       <select  name="recordIndicator" id="lstRecordIndicator" style="width:200px;" class='chosen-select'>
	       <option selected value="-1"><message:message code='select'/></option>
				<% for (Ctr = 0; Ctr < recordIndicatorAC.size(); Ctr++){
				vObjNumTab = (NumSubTabVb) recordIndicatorAC.get(Ctr);
				if (customerAttributeLevelsVb.getRecordIndicator()== vObjNumTab.getNumSubTab()){%>
				<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
				<%}else{%>
				<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
				<%}}%>
				</select>
		</td>
		<td nowrap><message:message code="status"/></td>
		<td>
				<select  name="customerAttLevelStatus" id="lstCustomerAttLevelStatus" style="width:383px;"   class='chosen-select'>
				<option name="customerAttLevelStatus" value="-1"><message:message code='select'/></option>
				<% for (NumSubTabVb numSubTabVb : statusAC){
				if (customerAttributeLevelsVb.getCustomerAttLevelStatus()== numSubTabVb.getNumSubTab()){%>
				<option Selected value = "<%=numSubTabVb.getNumSubTab()%>" >  <%=numSubTabVb.getDescription().trim()%></option>
				<%}else{%>
				<option value = "<%=numSubTabVb.getNumSubTab()%>" >  <%=numSubTabVb.getDescription().trim()%></option>
				<%}}%>
				</select>
		</td>
	</tr>
		<tr>
			<td id="tdID"><message:message code="CustomerAttributeLevel" />&nbsp;<span style="color:red;">*</span></td>
			<td id="tdID">
				<select  name="customerAttributeLevel" id="lstCustomerAttributeLevel" style="width:200px;"  class='chosen-select'>
				<option name="customerAttributeLevel" value="-1"><message:message code='select'/></option>
				<% for (AlphaSubTabVb alphaSubTabVb : customerAttrLevelAc){
					if (customerAttributeLevelsVb.getCustomerAttributeLevel().equalsIgnoreCase(alphaSubTabVb.getAlphaSubTab())){%>
						<option Selected value = "<%=alphaSubTabVb.getAlphaSubTab()%>" >  <%=alphaSubTabVb.getDescription().trim()%></option>
					<%}else{%>
						<option value = "<%=alphaSubTabVb.getAlphaSubTab()%>" >  <%=alphaSubTabVb.getDescription().trim()%></option>
					<%}}%>
				</select>
			</td>
			<td id="tdID"><message:message code="description" /></td>
			<td id="tdID">
				<input class=" x-form-text x-form-field" type="text" maxlength="45" autocomplete="off" name="customerAttributeLevelDesc" style="width: 375px;"
				id="txtCustomerAttributeLevelDesc" value="<%=customerAttributeLevelsVb.getCustomerAttributeLevelDesc()%>">
			</td>			
		</tr>	
	</table>
	   <table class="display" id="gridtableID">
            <thead>
                <tr>
				<th class="ui-state-default" nowrap><input class=checkbox type="checkbox" name="chkAll" id="chkAll" onClick="javascript:fnCheckAll('chkAll')"/></th>
				<th style="width: 18%" class="ui-state-default" nowrap><message:message code="customerAttribute"/>&nbsp;<font color="#FF0000">*</font></th>
		        <th style="width: 30%" class="ui-state-default" nowrap><message:message code="attributeName" /></th>
		        <th style="width: 10%" class="ui-state-default" nowrap><message:message code="status" /></th>  
		        <th style="width: 13%" class="ui-state-default" nowrap><message:message code="recordIndicator" /></th>
		        <th style="width: 10%" class="ui-state-default" nowrap><message:message code="maker" /></th>
		        <th style="width: 10%" class="ui-state-default" nowrap><message:message code="verifier" /></th>
		        <th style="width: 10%" class="ui-state-default" nowrap><message:message code="review" /></th>
                </tr>
            </thead>
			<tbody></tbody>
		</table>
<script>
<%if(customerAttributesAC != null && actionType.equalsIgnoreCase("Clear")==false){%>
<%if (actionType.equalsIgnoreCase("Clear") == false && customerAttributesAC.size() > 0 ){%>
	document.frmCustomerAttributes.htxtoffset.value = <%=customerAttributesAC.size()%>
	<%int intidx = 0;
	for(CustomerAttributesVb custmAttributesVb : customerAttributesAC){
		if(intidx >0){ %> 
<%-- 			changeAddImage('<%=intidx-1%>'); --%> 
		<%}%>
		<%if(custmAttributesVb.getRecordIndicator() == 1){
			if("S".equalsIgnoreCase(strSeverity) && !"QueryResults".equalsIgnoreCase(actionType)){%>
				addControls(<%=intidx%>,false,false);
			<%}else{%>
				addControls(<%=intidx%>,true,true);
			<%}%>
		<%}else{%>
			addControls(<%=intidx%>,false,true);
		<%}
			if (custmAttributesVb.isChecked()){ %>
        	document.getElementById("chk" + <%=intidx%>).checked = true;
         <%}%>
			document.getElementById("txtCustomerAttribute"+<%=intidx%>).value = "<%=custmAttributesVb.getCustomerAttribute() %>";
			document.getElementById("txtCustomerAttrDescription"+<%=intidx%>).value = "<%=custmAttributesVb.getCustomerAttrDescription()%>";
			document.getElementById("lstCustomerAttributeStatus"+<%=intidx%>).value = "<%=custmAttributesVb.getCustomerAttrStatus()%>";
			document.getElementById("htxtdatabasestatus"+<%=intidx%>).value = "<%=custmAttributesVb.getCustomerAttrStatus()%>";
			document.getElementById("htxtnewflag" + <%=intidx%>).value="<%=custmAttributesVb.isNewRecord()%>";
            document.getElementById("lstRecordIndicator" + <%=intidx%>).value = "<%=custmAttributesVb.getRecordIndicator()%>";
     		document.getElementById("htxtdatabaserecodindicator" + <%=intidx%>).value="<%=custmAttributesVb.getRecordIndicator()%>";
     		document.getElementById("htxtDateLastModified"+<%=intidx%>).value = "<%=custmAttributesVb.getDateLastModified()%>";
     		document.getElementById("txtMaker" + <%=intidx%>).innerHTML = "<%=custmAttributesVb.getMaker()!=0?""+custmAttributesVb.getMaker():""%>";
     		document.getElementById("txtVerifier" + <%=intidx%>).innerHTML = "<%=custmAttributesVb.getVerifier()!=0?""+custmAttributesVb.getVerifier():""%>";
     		document.getElementById("htxtDateCreated"+<%=intidx%>).value = "<%=custmAttributesVb.getDateCreation()%>";
			document.getElementById("htxtMaker" + <%=intidx%>).value =  "<%=custmAttributesVb.getMaker()!=0?""+custmAttributesVb.getMaker():""%>";
			document.getElementById("htxtVerifier" + <%=intidx%>).value = "<%=custmAttributesVb.getVerifier()!=0?""+custmAttributesVb.getVerifier():""%>";
	<%intidx++;
	}
	if(intRecCount < 20){
		for(intRecCount=intRecCount+1;intRecCount<21;intRecCount++){
		%>
		$('#gridtableID > tbody').append('<tr id="<%=intRecCount-1%>" <%if(intRecCount%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>><td align="center">&nbsp;</td><td align="left">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td></tr>');
	<%}}
}}else {%>
		createControls(20, addProfile);
<%}%>
</script>
<div width="100%" id="divMakerVerifier">

	<div id="addRowGridFrl">
		<a href="#" title="Add Row" onclick="javascript:fnExtraRecAdder(this);" class="msgButton" style="text-decoration:none;margin:0px !important;border-radius:0px !important;"><message:message code="addRow"/></a>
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

<%if (actionType.equals("Clear") != true && (strSeverity == "S" || strSeverity == "")) {%>
		<div id="divMakerVerifier1">
 		<div id="divMakerVerifierInner">
	  		<table border="0"  cellpadding="0" cellspacing="0"  id="makerTable1" width="98%">
					<tr style="background-color: #C9D8EB;">
						<td nowrap width="43.3%" style="padding-left:10px;padding-top:3px;padding-bottom:3px;">
							<b><message:message code="maker"/>&nbsp;&nbsp;&nbsp;:&nbsp;&nbsp;</b>
							<% if (customerAttributeLevelsVb.getMaker() != 0){%> <%=customerAttributeLevelsVb.getMaker()%> 
							<input type="hidden" name="htxtmainMaker" value="<%=customerAttributeLevelsVb.getMaker()%>"/><%}%>					
						</td>
						<td nowrap width="33.3%" style="padding-top:3px;padding-bottom:3px;">
							<b><message:message code="name"/>&nbsp;:&nbsp;&nbsp;</b>
							<% if (customerAttributeLevelsVb.getMaker() != 0){%> <%=customerAttributeLevelsVb.getMakerName()%> <%}%>
							<input type="hidden" name="makerName" value="<%=customerAttributeLevelsVb.getMakerName()%>"/>
						</td>
						<td nowrap style="float: right;padding-top:3px;padding-bottom:3px; padding-right: 10px;">
							<div style="width:190px;text-align: left;">
								<b><message:message code="dateCreated"/>&nbsp;&nbsp;:&nbsp;&nbsp;</b>
								<%=customerAttributeLevelsVb.getDateCreation()%>
								<input type="hidden" name="dateCreation" value="<%=customerAttributeLevelsVb.getDateCreation()%>"/>
							</div>
						</td>
					</tr>
			</table>
			<table border="0"  cellpadding="0" cellspacing="0"  id="makerTable1" width="98%">
					<tr style="background-color: #C9D8EB;">
					<td nowrap width="43.3%" style="padding-left:10px;padding-top:3px;padding-bottom:3px;">
						<b><message:message code="verifier" />&nbsp;:&nbsp;&nbsp;</b>
						<%if (customerAttributeLevelsVb.getVerifier() != 0){%> <%=customerAttributeLevelsVb.getVerifier()%> 
						<input type="hidden" name="htxtmainverifier" value="<%=customerAttributeLevelsVb.getVerifier()%>"/><%}%>					
					</td>
					<td nowrap width="33.3%" style="padding-top:3px;padding-bottom:3px;">
						<b><message:message code="name" />&nbsp;:&nbsp;&nbsp;</b>
						<% if (customerAttributeLevelsVb.getVerifier() != 0){%> <%=customerAttributeLevelsVb.getVerifierName()%> <%}%>
						<input type="hidden" name="verifierName" value="<%=customerAttributeLevelsVb.getVerifierName()%>"/>
					</td>
					<td nowrap style="float: right;padding-top:3px;padding-bottom:3px; padding-right: 10px;">
						<div style="width:190px;text-align: left;">
							<b><message:message code="dateModified" />&nbsp;:&nbsp;&nbsp;</b>
							<%=customerAttributeLevelsVb.getDateLastModified()%>
							<input type="hidden" name="dateLastModified" value="<%=customerAttributeLevelsVb.getDateLastModified()%>"/>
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
			actionType = '<%=customerAttributeLevelsVb.getPreviousActionType()%>';
			showAlert("<message:message code='error' javaScriptEscape='true' />", "<%=strResult%>", 'error', '');
		</script>	
<%}else if("S".equalsIgnoreCase(strSeverity)){%>
		<script>
			document.frmCustomerAttributes.txtMainPageTotalRows.value = 0;
			showAlert("<message:message code='success' javaScriptEscape='true' />", "<%=strResult%>", '', '');
			enableFormItems(true);
			document.getElementById("divMakerVerifier").style.display='none';
		</script>
<%}}
if(customerAttributeLevelsVb.getTotalRows() > 0 && "S".equalsIgnoreCase(strSeverity)){ %>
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
			<span class="wowwindow-title"><message:message code='review'/></span>
		</div>
		<div class="slidingDivreview" style="display: block;background-color:#000;height:500px;width:560px;">
		</div>
	</div>
	<div id="fadecontentreview" class="black_overlaycontentreview"></div>
<div id="lightcontent" class="white_overlaycontent">
	<div class="wowwindow-controlbar">
		<div onclick="lightclose();" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
		<div id="show_hide" style="margin-top:5px;cursor:pointer;" class="x-tool x-tool-toggle "></div>
		<span class="wowwindow-title"><message:message code="customerAttributes" />&nbsp;&nbsp; <message:message code="query" /></span>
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