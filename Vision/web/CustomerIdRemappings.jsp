<%@page import="com.vision.util.ValidationUtil"%>
<%@include file="taglib_includes.jsp" %>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@page import="com.vision.wb.CustomerIdRemappingsWb"%>
<%@page import="com.vision.wb.VisionVariablesWb"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.vb.CustomerIdRemappingsVb"%>
<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@include file="MagnifierFunction.jsp"%>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<%@include file="StringUtils.jsp"%>
<%	/* JSP Variables Initialisation */
  	String actionType = "Clear";
  	String strMakerName       = "";
  	String strResult = "";
  	String strSeverity = "S";
  	int Ctr =0;
	String strVerifierName    = "";
	ExceptionCode exceptionCode = null;
	CustomerIdRemappingsVb customerIdRemappingsVb = null;
	NumSubTabVb vObjNumTab = null;
	AlphaSubTabVb vObjAlphaTab = null;
	ArrayList recordIArrayC = null;
	ArrayList visionsub = null;
	ArrayList newVisionSbu = null;
	ArrayList cidRemapStatus = null;
	HttpSession httpses = request.getSession();
	int queryPopupLength = -1;
	if(session.getAttribute("QueryPopupResult")!=null){
		String listResult =(String) session.getAttribute("QueryPopupResult");
		queryPopupLength = Integer.parseInt(listResult);
	}
	if(httpses.getAttribute("pageLoadValues") != null){
		List list = (ArrayList)httpses.getAttribute("pageLoadValues");
		if (list != null && list.size()>0){
			cidRemapStatus = (ArrayList) list.get(0);
			recordIArrayC = (ArrayList) list.get(1);
			newVisionSbu = (ArrayList) list.get(3);
			visionsub = (ArrayList) list.get(2);
		
		}		
	}
	if("Clear".equalsIgnoreCase(actionType)){
		customerIdRemappingsVb = new CustomerIdRemappingsVb();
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
		customerIdRemappingsVb = (CustomerIdRemappingsVb)exceptionCode.getOtherInfo();
		actionType = exceptionCode.getActionType();
	}
	if(request.getAttribute("QueryResults") != null){
		List queryList = (ArrayList)request.getAttribute("QueryResults");
		actionType = (String)queryList.get(0);
		exceptionCode = (ExceptionCode)queryList.get(1);
		customerIdRemappingsVb = (CustomerIdRemappingsVb)exceptionCode.getOtherInfo();
		if(exceptionCode.getErrorCode()==16){
			strSeverity = "F";
			strResult = exceptionCode.getErrorMsg();
		}
	}
	String popup  ="";
	%>
<script type="text/javascript" src="js/jquery.dataTables.js"></script>
<script>
var dbStatus = '<%=customerIdRemappingsVb.getDbStatus()%>';
screenVerificationReqd = '<%=customerIdRemappingsVb.isVerificationRequired()%>';
actionType = '<%=actionType%>';
actionSeverity = 'S';
recordMaker = '<%=customerIdRemappingsVb.getMaker()%>';
recordIndicator = '<%=customerIdRemappingsVb.getRecordIndicator()%>';
actionSeverity = '<%=strSeverity%>';
function fnUpdateRestrication(){
if(updateRestriction == "Y"){
	if(stringHasValue(updateRestCountry)){
		document.frmCustomerIdRemappings.txtCountry.value = updateRestCountry;
		document.frmCustomerIdRemappings.txtCountry.disabled = true;
		document.getElementById("imgCountry").style.cursor="";
	}
	if(stringHasValue(updateRestLeBook)){
		document.frmCustomerIdRemappings.txtLeBook.value = updateRestLeBook;
		document.frmCustomerIdRemappings.txtLeBook.disabled = true;
		document.getElementById("imgLeBook").style.cursor="";
	}
	if(stringHasValue(updateRestAccountOfficer)){
		document.frmCustomerIdRemappings.txtAccountOfficer.value = updateRestAccountOfficer;
		document.frmCustomerIdRemappings.txtAccountOfficer.disabled = true;
		document.frmCustomerIdRemappings.txtNewAccountOfficer.value = updateRestAccountOfficer;
		document.frmCustomerIdRemappings.txtNewAccountOfficer.disabled = true;
		$("#imgTxtAccountOfficer").removeAttr('onclick');
		$("#imgTxtAccountOfficer").css('cursor','default');
	}
	if(stringHasValue(updateRestOucAttribute)){
		document.frmCustomerIdRemappings.txtVisionOUC.value = updateRestOucAttribute;
		document.frmCustomerIdRemappings.txtVisionOUC.disabled = true;
		document.frmCustomerIdRemappings.txtNewVisionOuc.value = updateRestOucAttribute;
		document.frmCustomerIdRemappings.txtNewVisionOuc.disabled = true;
		$("#imgtxtVisionOuc").removeAttr('onclick');
		$("#imgtxtVisionOuc").css('cursor','default');
	}
	if(stringHasValue(updateRestVisionSbu)){
		document.frmCustomerIdRemappings.lstVisionSbu.value  = updateRestVisionSbu;
		document.frmCustomerIdRemappings.lstVisionSbu.disabled = true;
		document.frmCustomerIdRemappings.lstnewVisionSbu.value  = updateRestVisionSbu;
		document.frmCustomerIdRemappings.lstnewVisionSbu.disabled = true;
	}		
}
}
function disableKeyFields(disableValue){
	document.frmCustomerIdRemappings.txtCountry.disabled = disableValue;
	document.frmCustomerIdRemappings.txtLeBook.disabled = disableValue;	
	if(disableValue == true){
		$("#imgCountry").removeAttr('onclick');
		$("#imgCountry").css('cursor','default');
		$("#imgLeBook").removeAttr('onclick');
		$("#imgLeBook").css('cursor','default');
	}
	if(disableValue == false){
		$("#imgCountry").css('cursor','pointer');
		$("#imgCountry").attr( "onclick", "fnCountryLeBook('txtCountry', 'txtLeBook', '', '<message:message code='countryLEBook' />')");
		$("#imgLeBook").css('cursor','pointer');
		$("#imgLeBook").attr( "onclick", "fnCountryLeBook('txtCountry', 'txtLeBook', '', '<message:message code='countryLEBook' />')");
	}
	document.frmCustomerIdRemappings.txtCidRemapSequence.disabled = disableValue;
	document.frmCustomerIdRemappings.txtCustomerId.disabled = disableValue;
	document.frmCustomerIdRemappings.lstRecordIndicator.disabled = disableValue;
	$('#lstRecordIndicator').trigger("liszt:updated");
}
function fnClear(){
   $("#txtCsrfPreventionSalt").prop("disabled",false);
	fnSubmitForm("clearCustomerIdRemappings.html","frmCustomerIdRemappings");
}
function fnCopy(){
	document.getElementById('idPreviousActionType').value = 'Copy';
	if(document.getElementById("divMakerVerifier1")){
		document.getElementById("divMakerVerifier1").style.display='none';
	}
	fnSetProfile('<%=customerIdRemappingsVb.getRecordIndicator() == -1 ? 0 : customerIdRemappingsVb.getRecordIndicator()%>','Copy','<%=customerIdRemappingsVb.isVerificationRequired()%>','<%=customerIdRemappingsVb.getMaker()%>',currentMaker, pAdd, pModify, pDelete, pInquiry, pVerification, actionSeverity);	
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
		fnSubmitForm("queryCustomerIdRemappings.html","frmCustomerIdRemappings");	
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
		 var saltToken = "<c:out value='${csrfPreventionSalt}'/>"
	


		queryString = $("#frmCustomerIdRemappings").serialize();
			queryString=queryString+'&csrfPreventionSalt='+saltToken;
	    if(ajx_req1){
		  	ajx_req1.abort();
	   	}
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'queryPopupCustomerIdRemappings.html?'+queryString,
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
	var country = '';
	var leBook = '';	
	var cidRemapSequence = '';
	var customerId = '';
	if(document.getElementById('txtCustomerId')){
		customerId=document.getElementById('txtCustomerId').value;
	}
	if(document.getElementById('txtCidRemapSequence')){
		cidRemapSequence=document.getElementById('txtCidRemapSequence').value;
	}
	if(document.getElementById('txtCountry')){
		country=document.getElementById('txtCountry').value;
	}
	if(document.getElementById('txtLeBook')){
		leBook=document.getElementById('txtLeBook').value;
	}	
	var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
	var queryString='';
	queryString=queryString+'&customerId='+customerId;
	queryString=queryString+'&cidRemapSequence='+cidRemapSequence;
	queryString=queryString+'&country='+country;
	queryString=queryString+'&leBook='+leBook;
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
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'reviewCustomerIdRemappings.html?'+queryString,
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
function fnValidate(){
	if(!stringHasValue(document.getElementById('txtCountry').value)){
		$.msgBox({
			title:"<message:message code='country' javaScriptEscape='true' />",
		    content:"<message:message code='alertCountry' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('txtCountry').focus(); }
		});
		return false;
	}
	if(!stringHasValue(document.getElementById('txtLeBook').value)){
		$.msgBox({
			title:"<message:message code='leBook' javaScriptEscape='true' />",
		    content:"<message:message code='alertCountry' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('txtLeBook').focus(); }
		});
		return false;
	}
	if(!stringHasValue(document.getElementById('txtCustomerId').value)){
		$.msgBox({
			title:"<message:message code='customerId' javaScriptEscape='true' />",
		    content:"<message:message code='alertcustomerId' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('txtCustomerId').focus(); }
		});
		return false;
	}
	
	if(!stringHasValue(document.getElementById('txtCidRemapSequence').value)){
		$.msgBox({
			title:"<message:message code='CidRemapSequence' javaScriptEscape='true' />",
		    content:"<message:message code='alertCidRemapSequence' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('txtCidRemapSequence').focus(); }
		});
		return false;
	}
	
	if(document.getElementById('lstPostedFlag').value =='-1'){
		document.getElementById('lstPostedFlag').value = 'N';
	}

	if(!stringHasValue(document.getElementById('txtNewCustomerId').value)&& (document.getElementById('lstnewVisionSbu').value =='-1')
			&&(!stringHasValue(document.getElementById('txtNewVisionOuc').value)) && (!stringHasValue(document.getElementById('txtNewAccountOfficer').value))){
				$.msgBox({
					title:"<message:message code='error' javaScriptEscape='true' />",
				    content:"<message:message code='alerterror' javaScriptEscape='true' />",
				    type:"error",
				});
				return false;
			}

	if(!stringHasValue(document.getElementById('txtNewCustomerId').value) || (document.getElementById('lstnewVisionSbu').value =='-1')
	||(!stringHasValue(document.getElementById('txtNewVisionOuc').value)) || (!stringHasValue(document.getElementById('txtNewAccountOfficer').value))){

		if((!stringHasValue(document.getElementById('txtNewCustomerId').value) &&(document.getElementById('lstnewVisionSbu').value =='-1')
				&&(!stringHasValue(document.getElementById('txtNewVisionOuc').value)) && (!stringHasValue(document.getElementById('txtNewAccountOfficer').value)))==(!stringHasValue(document.getElementById('txtNewVisionOuc').value))){
		if ((!stringHasValue(document.getElementById('txtVisionOUC').value) )|| (!stringHasValue(document.getElementById('txtNewVisionOuc').value))){
				$.msgBox({
				    title:"<message:message code='visionOuc' javaScriptEscape='true' />",
				    content:"<message:message code='alertvisionOuc' javaScriptEscape='true' />",
				    type:"error",
				    afterClose: function() { document.getElementById('txtVisionOUC').focus(); }
				});
				return false;
			}
		
			if ((!stringHasValue(document.getElementById('txtVisionOUC').value) ) || (!stringHasValue(document.getElementById('txtNewVisionOuc').value))){
				$.msgBox({
				    title:"<message:message code='newVisionOuc' javaScriptEscape='true' />",
				    content:"<message:message code='alertnewVisionOuc' javaScriptEscape='true' />",
				    type:"error",
				    afterClose: function() { document.getElementById('txtNewVisionOuc').focus(); }
				});
				return false;
			}
		}
		

		else if((!stringHasValue(document.getElementById('txtNewCustomerId').value) && (document.getElementById('lstnewVisionSbu').value =='-1')
				&&(!stringHasValue(document.getElementById('txtNewVisionOuc').value)) && (!stringHasValue(document.getElementById('txtNewAccountOfficer').value)))==(document.getElementById('lstnewVisionSbu').value=='-1')){
			 if ( (document.getElementById('lstvisionSbu').value =='-1') && (document.getElementById('lstnewVisionSbu').value !='-1')){
					$.msgBox({
					    title:"<message:message code='visionSBU' javaScriptEscape='true' />",
					    content:"<message:message code='alertvisionSbu' javaScriptEscape='true' />",
					    type:"error",
					    afterClose: function() { document.getElementById('lstvisionSbu').focus(); }
					});
					return false;
				}
		
		 if  ((document.getElementById('lstvisionSbu').value !='-1') && (document.getElementById('lstnewVisionSbu').value =='-1')){
				$.msgBox({
				    title:"<message:message code='visionSBU' javaScriptEscape='true' />",
				    content:"<message:message code='alertvisionSbu' javaScriptEscape='true' />",
				    type:"error",
				    afterClose: function() { 
				    $('#lstvisionSbu').chosen().trigger("liszt:activate");
				    document.getElementById('lstnewVisionSbu').focus(); }
				});
				return false;
			}
		}
		
		else if((!stringHasValue(document.getElementById('txtNewCustomerId').value) && (document.getElementById('lstnewVisionSbu').value =='-1')
					&&(!stringHasValue(document.getElementById('txtNewVisionOuc').value)) && (!stringHasValue(document.getElementById('txtNewAccountOfficer').value)))==(!stringHasValue(document.getElementById('txtNewAccountOfficer').value))){
		 if( (!stringHasValue(document.getElementById('txtAccountOfficer').value)) || (!stringHasValue(document.getElementById('txtNewAccountOfficer').value ))){
				$.msgBox({
				    title:"<message:message code='accountOfficer' javaScriptEscape='true' />",
				    content:"<message:message code='alertaccountOfficer' javaScriptEscape='true' />",
				    type:"error",
				    afterClose: function() { document.getElementById('txtAccountOfficer').focus(); }
				});
				return false;
			}
			
		 if( (!stringHasValue(document.getElementById('txtAccountOfficer').value )) || (!stringHasValue(document.getElementById('txtNewAccountOfficer').value ))){
				$.msgBox({
				    title:"<message:message code='newAccountOfficer' javaScriptEscape='true' />",
				    content:"<message:message code='alertnewAccountOfficer' javaScriptEscape='true' />",
				    type:"error",
				    afterClose: function() { document.getElementById('txtNewAccountOfficer').focus(); }
				});
				return false;
			}	
		}	
				
		else if((!stringHasValue(document.getElementById('txtNewCustomerId').value) && (document.getElementById('lstnewVisionSbu').value =='-1')
				&&(!stringHasValue(document.getElementById('txtNewVisionOuc').value)) && (!stringHasValue(document.getElementById('txtNewAccountOfficer').value)))==(!stringHasValue(document.getElementById('txtNewCustomerId').value))){
	 if( (!stringHasValue(document.getElementById('txtCustomerId').value)) || (!stringHasValue(document.getElementById('txtNewCustomerId').value ))){
			$.msgBox({
			    title:"<message:message code='CustomerId' javaScriptEscape='true' />",
			    content:"<message:message code='alertcustomerId' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { document.getElementById('txtCustomerId').focus(); }
			});
			return false;
		}
		
	 if( (!stringHasValue(document.getElementById('txtCustomerId').value )) || (!stringHasValue(document.getElementById('txtNewCustomerId').value ))){
			$.msgBox({
			    title:"<message:message code='newCustomerId' javaScriptEscape='true' />",
			    content:"<message:message code='alertnewCustomerId' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { document.getElementById('txtNewCustomerId').focus(); }
			});
			return false;
		}	
	}	
			
	if (!stringHasValue(document.getElementById('txteffectiveDate').value)){
		$.msgBox({
		    title:"<message:message code='effectiveDate' javaScriptEscape='true' />",
		    content:"<message:message code='alerteffectiveDate' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('txteffectiveDate').focus(); }
		});
		return false;
	}
	}
	else {
     		}
	if(document.getElementById('lstcidRemapStatus').value =='-1'){
		document.getElementById('lstcidRemapStatus').value = '0';
	}
	return true;
}
function fnAdd(){
	if(fnValidate()){
		if(document.getElementById('lstcidRemapStatus').value != 0){
			$.msgBox({
			    title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertAdditionofonlyactiverecordisallowed' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstcidRemapStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstcidRemapStatus').focus(); }
			});
			return;
		}
		fnSubmitForm("addCustomerIdRemappings.html","frmCustomerIdRemappings");
	}
}
function fnModify(){
	if(fnValidate()){
		if(dbStatus == 9 && document.getElementById('lstcidRemapStatus').value == 9){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertCannotmodifyadeletedrecord' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstcidRemapStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstcidRemapStatus').focus(); }
			});			
			return false;
		}
		if(document.getElementById('lstRecordIndicator').value == 3){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertDeletePendingrecordscannotbemodified' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstcidRemapStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstcidRemapStatus').focus(); }
			});
			return false;
		}
		if(document.getElementById('lstcidRemapStatus').value == 9){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertDeleteStatuscannotbesetthroughModifyoption' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstcidRemapStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstcidRemapStatus').focus(); }
			});
			return false;
		}
		if ((!(dbStatus == 0)) && (!(document.getElementById('lstcidRemapStatus').value == 0))){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertModifyallowedonlyforActiveRecord' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstcidRemapStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstcidRemapStatus').focus(); }
			});
			return false;
		}
		if(document.getElementById('lstRecordIndicator').selectedItem && document.getElementById('lstRecordIndicator').value == 2 
				&& document.getElementById('lstcidRemapStatus').selectedItem && (document.getElementById('lstcidRemapStatus').value == 1 
						|| document.getElementById('lstcidRemapStatus').value == 9 || document.getElementById('lstcidRemapStatus').value == 2)){
			document.getElementById('lstcidRemapStatus').focus();
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertOnlyactiverecordisallowedforAddPending' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstcidRemapStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstcidRemapStatus').focus(); }
			});
			return false;
		}
		if(document.getElementById('lstRecordIndicator').value == 2 && document.getElementById('lstcidRemapStatus').value !=0){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertOnlyactiverecordisallowedforAddPending' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstcidRemapStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstcidRemapStatus').focus(); }
			});
			return false;
		}
		if(document.getElementById('lstRecordIndicator').selectedItem && document.getElementById('lstRecordIndicator').value == -1 
				&& document.getElementById('lstcidRemapStatus').value != 0){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertAdditionofonlyactiverecordisallowed' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstcidRemapStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstcidRemapStatus').focus(); }
			});
			return false;
		}
		fnSubmitForm("modifyCustomerIdRemappings.html","frmCustomerIdRemappings");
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
		fnSubmitForm("deleteCustomerIdRemappings.html","frmCustomerIdRemappings");
	}
}
function fnApprove(){
	if(fnValidate()){
		fnSubmitForm("approveCustomerIdRemappings.html","frmCustomerIdRemappings");
	}
}
function fnReject(){
	if(fnValidate()){
		fnSubmitForm("rejectCustomerIdRemappings.html","frmCustomerIdRemappings");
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
	fnSubmitForm("queryCustomerIdRemappings.html","frmCustomerIdRemappings");
}
function fnClearCustomerId(){
	if(!stringHasValue(document.getElementById('txtCustomerId').value)){
       document.getElementById('txtCustomerIdDesc').value="";
		}
}
function fnClearNewCustomerName(){
	if(!stringHasValue(document.getElementById('txtNewCustomerId').value)){
        document.getElementById('txtNewCustomerName').value="";
		}
}
function fnClearVisionOuc(){
	if(!stringHasValue(document.getElementById('txtVisionOUC').value)){
        document.getElementById('txtVisionOUCDesc').value="";    
		}
}
function fnClearNewVisionOuc(){
	if(!stringHasValue(document.getElementById('txtNewVisionOuc').value)){
        document.getElementById('txtNewVisionOucDesc').value="";    
		}
}
function fnClearNewAccountOfficer(){
	if(!stringHasValue(document.getElementById('txtNewAccountOfficer').value)){
        document.getElementById('txtNewAOName').value="";    
		}
}
function fnClearAccountOfficer(){
	if(!stringHasValue(document.getElementById('txtAccountOfficer').value)){
        document.getElementById('txtAccountOfficerName').value="";    
		}
}
$(document).ready(function() {

	var cenH=$('#center').parent().height();
	var mvH=0;
	if($('#divMakerVerifierInner').length>0){
		mvH=$('#divMakerVerifierInner').height();
	}
	var dataH=cenH - mvH+"px";
	$('#mainDiv').css('height',dataH);
});
</script>
<div id="mainDiv">
<form  action="post" name="frmCustomerIdRemappings" id="frmCustomerIdRemappings">
<input type="hidden" id="popup" name="popup"/>
<input type="hidden" id="idPreviousActionType" name="previousActionType"/>
<input type="hidden" name="dateCreation" value="<%=customerIdRemappingsVb.getDateCreation()%>"/>
<input type="hidden" name="dateLastModified" value="<%=customerIdRemappingsVb.getDateLastModified()%>"/>
<input type="hidden" name="maker" value="<%=customerIdRemappingsVb.getMaker()%>"/>
<input type="hidden" name="verifier" value="<%=customerIdRemappingsVb.getVerifier()%>"/>
<input type="hidden" name="csrfPreventionSalt" id="txtCsrfPreventionSalt" value="<c:out value='${csrfPreventionSalt}'/>"/>

<table border="0"  id="tableID"  width="100%" cellpadding="0" cellspacing="1">
<tbody>
	<tr>
		<td nowrap><message:message code="recordIndicator" /></td>
		<td >
	       <select  name="recordIndicator" id="lstRecordIndicator" style="width:189px;" class='chosen-select'>
	       <option value="-1"><message:message code="select"/></option>
	       <% for (Ctr = 0; Ctr < recordIArrayC.size(); Ctr++){
				vObjNumTab = (NumSubTabVb) recordIArrayC.get(Ctr);
				if (customerIdRemappingsVb.getRecordIndicator()== vObjNumTab.getNumSubTab()){%>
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
				<select  name="cidRemapStatus" id="lstcidRemapStatus" style="width:189px;"  class='chosen-select'>
				<option value="-1"><message:message code="select"/></option>
				<% for (Ctr = 0; Ctr < cidRemapStatus.size(); Ctr++){
					vObjNumTab = (NumSubTabVb) cidRemapStatus.get(Ctr);
					if (customerIdRemappingsVb.getCidRemapStatus()== vObjNumTab.getNumSubTab()){%>
						<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
					<%}else{%>
						<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
					<%}}%>
				</select>
		</td>
		<td id="tdID" nowrap><message:message code="postedflag" /></td>
		<td id="tdID">
				<select  name="postedFlag" id="lstPostedFlag" style="width:384px;" class='chosen-select'>
					<option  value="-1"><message:message code="select"/></option>
					<option <% if("Y".equalsIgnoreCase(customerIdRemappingsVb.getPostedFlag())){%> selected<% }%> value="Y">Yes</option>
		         	<option <% if("N".equalsIgnoreCase(customerIdRemappingsVb.getPostedFlag())){ %> selected <% }%> value="N">No</option>
				</select> 
		</td>
	</tr>
	<tr>
		<td nowrap id="tdID"><message:message code="country" />&nbsp;<span style="color:red;">*</span></td>
		 <td id="tdID">
			<input type="text" style="width: 180px;text-transform: uppercase" autocomplete="off" size="25" 
			onblur="fnEnterOnlyAlpha(event, this);" onkeyup="return fnEnterOnlyAlpha(event,this);" onkeypress="return fnEnterOnlyAlpha(event,this);"
			maxlength="2" value="<%=customerIdRemappingsVb.getCountry()%>" 
			id="txtCountry" name="country" class="x-form-text x-form-field"/>
			<img src="resources/themes/images/nav_screen_23.png" class="magimg" onclick="fnCountryLeBook('txtCountry', 'txtLeBook', '', '<message:message code='countryLEBook' />')" /> 

		</td>
		<td nowrap id="tdID"><message:message code="leBook" />&nbsp;<span style="color:red;">*</span></td>
		 <td id="tdID">
			<input type="text" style="width:375px;text-transform: uppercase" autocomplete="off" size="25" 
			onkeypress="return blockNonNumbers(this, event, false, false);" onKeyUp="blockNonNumbers(this, event, false, false);"
			maxlength="2" value="<%=customerIdRemappingsVb.getLeBook()%>" id="txtLeBook" name="leBook" class=" x-form-text x-form-field"/>
			<img src="resources/themes/images/nav_screen_23.png" class="magimg" onclick="fnCountryLeBook('txtCountry', 'txtLeBook', '', '<message:message code='countryLEBook' />')" />
		</td>
	</tr>
	<tr>
		<td nowrap id="tdID"><message:message code="customerId" />&nbsp;<span style="color:red;">*</span></td>
		 <td id="tdID">
			<input type="text" style="width:180px;text-transform: uppercase" autocomplete="off" 
			size="25" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);"  onBlur="fnEnterAlphaNumber(event, this);fnClearCustomerId()"
			maxlength="14" value="<%=customerIdRemappingsVb.getCustomerId()%>" id="txtCustomerId" name="customerId" class=" x-form-text x-form-field"/>
		<img src="resources/themes/images/nav_screen_23.png" class="magimg"  onclick="fnCustomersLocal('txtCustomerId','txtCustomerIdDesc', 'txtCountry', 'txtLeBook','<message:message code='customerId'/>')" />
		</td>
		<td nowrap id="tdID"><message:message code="name" /></td>
		 <td id="tdID">
			<input type="text" style="width: 375px;" autocomplete="off" size="25" readonly="readonly"
			value="<%=customerIdRemappingsVb.getCustomerName()%>"
			id="txtCustomerIdDesc" maxlength="45" name="customerName" class="x-form-text x-form-field"/>
		</td>
	</tr>
	<tr>
		<td nowrap id="tdID"><message:message code="CidRemapSequence" />&nbsp;<span style="color:red;">*</span></td>
		 <td id="tdID">
			<input type="text" onkeypress="return blockNonNumbers(this, event, false, false);" onKeyUp="blockNonNumbers(this, event, false, false);" 
			style="width: 180px; text-align:right"
			autocomplete="off" maxlength="3" size="20" class="x-form-text x-form-field" 
			value="<%=customerIdRemappingsVb.getCidRemapSequence()%>" id="txtCidRemapSequence" name="cidRemapSequence"/>
		</td>
	</tr>
	<tr>	
		<td nowrap id="tdID"><message:message code="newCustomerId" /></td>
		 <td id="tdID">
			<input type="text" style="width: 180px;text-transform: uppercase" autocomplete="off" size="25" 
			onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);"  onBlur="fnEnterAlphaNumber(event, this);fnClearNewCustomerName()"
			maxlength="14" value="<%=customerIdRemappingsVb.getNewCustomerId()%>" id="txtNewCustomerId" name="newCustomerId" class=" x-form-text x-form-field"/>
			<img src="resources/themes/images/nav_screen_23.png" class="magimg" onclick="fnCustomers('txtNewCustomerId', 'txtNewCustomerName', 'txtCountry', 'txtLeBook','<message:message code='newCustomerId'/>')"/>
		</td>
		<td nowrap id="tdID"><message:message code="name" /></td>
		 <td id="tdID">
			<input type="text" style="width: 375px;text-transform: uppercase;" autocomplete="off" size="25"  
			maxlength="45"  id="txtNewCustomerName" value="<%=customerIdRemappingsVb.getNewCustomerName()%>"
			 readonly="readonly"name="newCustomerName" class=" x-form-text x-form-field"/>
		</td>
	</tr>
	<tr>	
		<td nowrap id="tdID"><message:message code="visionOUC" /></td>
		<td id="tdID">
			<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="visionOuc" style="width: 180px;text-transform: uppercase" 
			maxlength="20" id="txtVisionOUC" value="<%=customerIdRemappingsVb.getVisionOuc()%>" 
			onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);"  onBlur="fnEnterAlphaNumber(event, this);fnClearVisionOuc()">
			<img src="images/nav_screen_23.png" id="imgtxtVisionOuc" class="magimg" onclick="fnVisionOuc('txtVisionOUC','txtVisionOUCDesc','txtCountry','txtLeBook', '<message:message code='visionOUC'/>')"/>
		</td>
		<td nowrap id="tdID"><message:message code="description" /></td>
		 <td id="tdID">
			<input type="text" style="width: 375px;" autocomplete="off" size="25"  
			maxlength="45"  value="<%=customerIdRemappingsVb.getVisionOucDesc()%>" readonly="readonly" id="txtVisionOUCDesc" name="VisionOucDesc" class=" x-form-text x-form-field">
		</td>
	</tr>
	   <tr>	
		<td nowrap id="tdID"><message:message code="newVisionOuc"/></td>
		 <td id="tdID">
			<input type="text" style="width: 180px;text-transform: uppercase" autocomplete="off" 
			size="25" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);"  onBlur="fnEnterAlphaNumber(event, this);fnClearNewVisionOuc()"
			maxlength="20" value="<%=customerIdRemappingsVb.getNewVisionOuc()%>" id="txtNewVisionOuc" name="newVisionOuc" class=" x-form-text x-form-field"/>
		<img src="resources/themes/images/nav_screen_23.png" class="magimg" onclick="fnVisionOuc('txtNewVisionOuc', 'txtNewVisionOucDesc', 'txtCountry', 'txtLeBook','<message:message code='newVisionOuc'/>')"/>
		</td>
		<td nowrap id="tdID"><message:message code="description" /></td>
				  <td id="tdID">
					<input type="text" maxlength="45" size="80" value="<%=customerIdRemappingsVb.getNewVisionOucDesc()%>" 
					id="txtNewVisionOucDesc" name="newVisionOucDesc" style="width: 375px;"
					autocomplete="off" class=" x-form-text x-form-field" readonly="readonly"/>
				</td>
	   </tr>
	   <tr>	
		<td nowrap id="tdID"><message:message code="visionSBU"/></td>
		<td id="tdID">
				<select  name="visionSbu" id="lstvisionSbu" style="width:189px;" class='chosen-select'>
			<option  value="-1"><message:message code="select"/></option>
			<% for (Ctr = 0; Ctr < visionsub.size(); Ctr++){
				vObjAlphaTab = (AlphaSubTabVb) visionsub.get(Ctr);
				if (customerIdRemappingsVb.getVisionSbu().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
					<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}else{%>
					<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}}%>
			</select>
		</td>
		<td nowrap id="tdID"><message:message code="newVisionSbu" /></td>		
		<td id="tdID">
				<select  name="newVisionSbu" id="lstnewVisionSbu" style="width:384px;" class='chosen-select'>
	              <option selected value="-1"><message:message code="select"/></option>
				<% for (Ctr = 0; Ctr < newVisionSbu.size(); Ctr++){
				vObjAlphaTab = (AlphaSubTabVb) newVisionSbu.get(Ctr);
				if (customerIdRemappingsVb.getNewVisionSbu().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
				<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
			<%}else{%>
				<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
			<%}}%>
				</select>
		</td>
	   </tr>
	   <tr>	
		<td nowrap id="tdID"><message:message code="accountOfficer"/></td>
		 <td id="tdID">
			<input type="text" style="width: 180px;text-transform: uppercase" autocomplete="off" 
			size="25"onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);"  onBlur="fnEnterAlphaNumber(event, this);fnClearAccountOfficer()"
			maxlength="15" value="<%=customerIdRemappingsVb.getAccountOfficer()%>" id="txtAccountOfficer" name="accountOfficer" class=" x-form-text x-form-field"/>
		<img src="resources/themes/images/nav_screen_23.png" class="magimg" onclick="fnAccountOfficer('txtAccountOfficer', 'txtAccountOfficerName', 'txtCountry','txtLeBook','<message:message code='accountOfficer'/>')"/>
		</td>
		<td nowrap id="tdID"><message:message code="Aoname" /></td>
				  <td id="tdID">
					<input type="text" maxlength="45" size="80" value="<%=customerIdRemappingsVb.getAoName()%>" 
					id="txtAccountOfficerName" name="aoName" style="width: 375px;"
					autocomplete="off" class=" x-form-text x-form-field" readonly="readonly"/>
				</td>
	    </tr>
	  <tr>	
		<td nowrap id="tdID"><message:message code="newAccountOfficer"/></td>
		 <td id="tdID">
			<input type="text" style="width: 180px;text-transform: uppercase" autocomplete="off" 
			size="25" 
			onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);"  onBlur="fnEnterAlphaNumber(event, this);fnClearNewAccountOfficer()"
			maxlength="15" value="<%=customerIdRemappingsVb.getNewAccountOfficer()%>" id="txtNewAccountOfficer" name="newAccountOfficer" class=" x-form-text x-form-field"/>
		<img src="resources/themes/images/nav_screen_23.png" class="magimg" onclick="fnAccountOfficer('txtNewAccountOfficer', 'txtNewAOName', 'txtCountry', 'txtLeBook','<message:message code='newAccountOfficer'/>')" />
		</td>
		<td nowrap id="tdID"><message:message code="Newaoname" /></td>
				  <td id="tdID">
					<input type="text" maxlength="45" size="80" value="<%=customerIdRemappingsVb.getNewAoName()%>" 
					id="txtNewAOName" name="newAoName" style="width: 375px;"
					autocomplete="off" class=" x-form-text x-form-field" readonly="readonly"/>
				</td>
	      </tr>
	    <tr>	
	<td nowrap id="tdID"><message:message code="effectiveDate"/></td>
		<td id="tdID">
			<input class=" x-form-text x-form-field" type="text"  autocomplete="off" style="width: 180px;" value="<%=customerIdRemappingsVb.getEffectiveDate()%>"
			 name="effectiveDate" id="txteffectiveDate" maxlength=10/>
		</td>
		<td nowrap id="tdID"><message:message code="postdate"/></td>
		<td id="tdID">
			<input class=" x-form-text x-form-field" type="text"  autocomplete="off" style="width: 375px;" value="<%=customerIdRemappingsVb.getPostedDate()%>"
			 name="postedDate" id="txtpostedDate" maxlength=10/>
		</td>
	</tr>
</table>
	<% if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length() > 0){
		if("F".equalsIgnoreCase(strSeverity)){%>
			<script>
			actionType = '<%=customerIdRemappingsVb.getPreviousActionType()%>';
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
				var limit = document.frmCustomerIdRemappings.elements.length;
				for (i=0;i<limit;i++) {
					document.frmCustomerIdRemappings.elements[i].disabled = true;
				}
			</script>
	<%}}%>
	<% if(!"Clear".equalsIgnoreCase(actionType) && !"Add".equalsIgnoreCase(actionType)){%>
	<script type="text/javascript">
		disableKeyFields(true);
	</script>
	<% }%>
	<script type="text/javascript">
	$(function() {
		$('#txtDateLastBackup').datepick();
		$('#txteffectiveDate').datepick();
		$('#txtpostedDate').datepick();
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
							<% if (customerIdRemappingsVb.getMaker() != 0){%> <%=customerIdRemappingsVb.getMaker()%> 
							<input type="hidden" name="htxtmainverifier" value="<%=customerIdRemappingsVb.getMaker()%>"/><%}%>					
						</td>
						<td nowrap width="33.3%" style="padding-top:3px;padding-bottom:3px;">
							<b><message:message code="name"/>&nbsp;:&nbsp;&nbsp;</b>
							<% if (customerIdRemappingsVb.getMaker() != 0){%> <%=customerIdRemappingsVb.getMakerName()%> <%}%>
							<input type="hidden" name="makerName" value="<%=customerIdRemappingsVb.getMakerName()%>"/>
						</td>
						<td nowrap style="float: right;padding-top:3px;padding-bottom:3px; padding-right: 10px;">
							<div style="width:190px;text-align: left;">
								<b><message:message code="dateCreated"/>&nbsp;&nbsp;:&nbsp;&nbsp;</b>
								<%=customerIdRemappingsVb.getDateCreation()%>
								<input type="hidden" name="dateCreation" value="<%=customerIdRemappingsVb.getDateCreation()%>"/>
							</div>
						</td>
					</tr>
			</table>
			<table border="0"  cellpadding="0" cellspacing="0"  id="makerTable1" width="98%">
					<tr style="background-color: #C9D8EB;">
					<td nowrap width="43.3%" style="padding-left:10px;padding-top:3px;padding-bottom:3px;">
						<b><message:message code="verifier" />&nbsp;:&nbsp;&nbsp;</b>
						<%if (customerIdRemappingsVb.getVerifier() != 0){%> <%=customerIdRemappingsVb.getVerifier()%> 
						<input type="hidden" name="htxtmainverifier" value="<%=customerIdRemappingsVb.getVerifier()%>"/><%}%>					
					</td>
					<td nowrap width="33.3%" style="padding-top:3px;padding-bottom:3px;">
						<b><message:message code="name" />&nbsp;:&nbsp;&nbsp;</b>
						<% if (customerIdRemappingsVb.getVerifier() != 0){%> <%=customerIdRemappingsVb.getVerifierName()%> <%}%>
						<input type="hidden" name="verifierName" value="<%=customerIdRemappingsVb.getVerifierName()%>"/>
					</td>
					<td nowrap style="float: right;padding-top:3px;padding-bottom:3px; padding-right: 10px;">
						<div style="width:190px;text-align: left;">
							<b><message:message code="dateModified" />&nbsp;:&nbsp;&nbsp;</b>
							<%=customerIdRemappingsVb.getDateLastModified()%>
							<input type="hidden" name="dateLastModified" value="<%=customerIdRemappingsVb.getDateLastModified()%>"/>
						</div>
					</td>
					</tr>
			</table>
		</div>
  </div>
<%}%>

<div id="lightcontentreview" class="white_overlaycontentreview">
		<div class="wowwindow-controlbar">
			<div onclick="lightclosereview();" title="<message:message code="clickToClose"/>" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
			<span class="wowwindow-title"><message:message code="customerIdRemappingsReview" /></span>
		</div>
		<div class="slidingDivreview" style="display: block;background-color:#000;height:500px;width:560px;">
		</div>
	</div>
	<div id="fadecontentreview" class="black_overlaycontentreview"></div>
	
	
<div id="lightcontent" class="white_overlaycontent">
	<div class="wowwindow-controlbar">
		<div onclick="lightclose();" title="<message:message code="clickToClose"/>" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
		<div id="show_hide" title="<message:message code="clickToMinimize"/>" style="margin-top:5px;cursor:pointer;" class="x-tool x-tool-toggle "></div>
		<span class="wowwindow-title"><message:message code="customerIdRemappingsQuery" /></span>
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