<%@page import="com.vision.util.ValidationUtil"%>
<%@page import="com.vision.util.CommonUtils"%>
<%@page import="com.vision.vb.KriDefinitionsDetVb"%>
<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@include file="taglib_includes.jsp" %>
<%@include file="MagnifierFunction.jsp"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
 <%@page import="com.vision.util.Constants"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.wb.MenuWb"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.vb.KriDefinitionsVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<%	/* JSP Variables Initialisation */
	int intRecCount        = 0;
	String strCategory        = "";
  	String actionType         = "Clear";
  	String strResult          = "";
  	String strSeverity        = "";
  	int Ctr                   = 0;
  	int Ctr2                  = 0;
  	int pageSize = 20;
  	HttpSession httpses       = request.getSession();
  	ArrayList<KriDefinitionsDetVb> kriDefinitionsDetList  = null;
  	String strMakerName       = "";
	String strVerifierName    = "";
	NumSubTabVb vObjNumTab   = null;
	KriDefinitionsVb kriDefinitionsVb = null;
	ExceptionCode exceptionCode = null;
	ArrayList<NumSubTabVb> groupIdAC = null;
	ArrayList<NumSubTabVb> regionIdAC = null;
	ArrayList<NumSubTabVb> countryIdAC = null;
	ArrayList<NumSubTabVb> legalEntityIdAC = null;
	ArrayList<NumSubTabVb> regBuildIdAC = null;
	ArrayList<NumSubTabVb> bslIdAC = null;
	ArrayList<NumSubTabVb> baIdAC = null;
	ArrayList<NumSubTabVb> lossCatIdAC = null;
	ArrayList<NumSubTabVb> lossSubCatIdAC = null;
	ArrayList<NumSubTabVb> kriVariableIdAC = null;
	ArrayList<NumSubTabVb> statusAC = null;
	ArrayList<NumSubTabVb> recordIAC = null;
	int queryPopupLength = -1;
	if(session.getAttribute("QueryPopupResult")!=null){
		String listResult =(String) session.getAttribute("QueryPopupResult");
		queryPopupLength = Integer.parseInt(listResult);
	}	
	if(httpses.getAttribute("pageLoadValues") != null){
		List list = (ArrayList)httpses.getAttribute("pageLoadValues");	
		if (list != null && list.size()>0){
			groupIdAC = (ArrayList) list.get(0);
			regionIdAC = (ArrayList) list.get(1);
			countryIdAC = (ArrayList) list.get(2);
			legalEntityIdAC = (ArrayList) list.get(3);
			lossCatIdAC = (ArrayList) list.get(4);
			lossSubCatIdAC = (ArrayList) list.get(5);
			regBuildIdAC = (ArrayList) list.get(6);
			baIdAC = (ArrayList) list.get(7);
			bslIdAC = (ArrayList) list.get(8);
			kriVariableIdAC = (ArrayList) list.get(9);
			statusAC = (ArrayList) list.get(10);
			recordIAC = (ArrayList) list.get(11);
		}
	}
	if("Clear".equalsIgnoreCase(actionType)){
		kriDefinitionsDetList = new ArrayList();
		kriDefinitionsVb = new KriDefinitionsVb();
		KriDefinitionsDetVb kriDefinitionsDetVb = new KriDefinitionsDetVb();
		kriDefinitionsDetList.add(kriDefinitionsDetVb);
	}
	if(request.getAttribute("QueryResults") != null){
		List queryList = (ArrayList)request.getAttribute("QueryResults");
		actionType = (String)queryList.get(0);
		exceptionCode = (ExceptionCode)queryList.get(1);
		kriDefinitionsVb = (KriDefinitionsVb)exceptionCode.getOtherInfo();
		if(exceptionCode.getErrorCode() == 1){
			strSeverity = "S";
			kriDefinitionsDetList = (ArrayList)exceptionCode.getResponse(); 
		}else{
			strSeverity = "F";
			strResult = exceptionCode.getErrorMsg(); 
		}
		if(kriDefinitionsDetList != null){
			intRecCount = kriDefinitionsDetList.size();
		}
	}
	if(httpses.getAttribute("subCatgKri") != null && actionType == "QueryResults"){
		lossSubCatIdAC = (ArrayList)httpses.getAttribute("subCatgKri");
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
		kriDefinitionsVb = (KriDefinitionsVb)exceptionCode.getOtherInfo();
		actionType = exceptionCode.getActionType();
		kriDefinitionsDetList = (ArrayList)exceptionCode.getResponse();
		if(kriDefinitionsDetList != null){
		intRecCount = kriDefinitionsDetList.size();}
	}
	String strLastMove     = "";
	int intDisplaySize     = Constants.PAGE_DISPLAY_SIZE;
	int intPreviousCount   = 0;
	int intNextCount       = 0;
	long totalRows = kriDefinitionsVb.getTotalRows();
	int index = (kriDefinitionsVb.getInternalStatus()==0 ? 1: kriDefinitionsVb.getInternalStatus());
	ResourceBundle rsb = CommonUtils.getResourceManger();
 	String displayMessage = (((index-1) * pageSize) +1)+"    "+ CommonUtils.getErrorMsg("to ",rsb) +"    "+ ((index * pageSize) > kriDefinitionsVb.getTotalRows() ? kriDefinitionsVb.getTotalRows() : (index * pageSize)) +"    "+ CommonUtils.getErrorMsg("of ",rsb) +"    "+ kriDefinitionsVb.getTotalRows();
%>

<script type="text/javascript" src="js/jquery.dataTables.js"></script>
<script>
/* pDelete = 'N'; */
var dbStatus = '<%=kriDefinitionsVb.getDbStatus()%>';
screenVerificationReqd = true;
actionType = '<%=actionType%>';
//isSpecialScreen = true;
//dynamicRowsSize = '<%=intRecCount == 0 ? 1: intRecCount%>';
mainMaker = "<%=kriDefinitionsVb.getMaker()%>";
var intInitIndex = <%if(kriDefinitionsDetList.size()<=0){%>0<%}else{%><%=kriDefinitionsDetList.size() > intDisplaySize ? intDisplaySize : kriDefinitionsDetList.size()-1%><%}%>;
window.history.forward(-1);
function disableKeyFields(booleanValue){
	document.getElementById("lstRecordIndicator").disabled = booleanValue;
	$('#lstRecordIndicator').trigger("liszt:updated");
	for( i=0;i <= intInitIndex; i++){
		document.getElementById("lstRecordIndicator"+i).disabled = booleanValue;
		$('#lstRecordIndicator'+ i).trigger("liszt:updated");
	}
}
function fnSubmitPP(){
	var output=document.getElementById('lightcontent').innerHTML;
	sessionStorage.setItem("popup",output);
	disableKeyFields(false);
	enableFormItems(false);
	/* document.frmKriDefinitions.txtMainPageTotalRows.value = 0;
	document.frmKriDefinitions.txtMainPageInternalStatus.value = 0;
	document.frmKriDefinitions.action="queryKriDefinitions.html";
	document.frmKriDefinitions.method="POST";
	document.frmKriDefinitions.submit();
	showProgressBar(); */

	var queryString='';
	queryString = $("#frmKriDefinitions").serialize();

 if(ajx_req1){
	  	ajx_req1.abort();
 }
    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: "queryKriDefinitions.html",
	 	 type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	 	 data:queryString,
	 	 beforeSend: function (){
		     showProgressBar();
	 	 },complete: function (){
	 		$('#partfooter > .x-panel-bwrap > .x-panel-body').css('height','50px');
 		 	var cenH=$('#west-panel > .x-panel-bwrap >.x-panel-body').height();
 		 	//$('#center').parent().height(cenH);
 		 	Ext.getCmp('west-panel').collapsed = false;
 		 	Ext.getCmp('west-panel').toggleCollapse();
 	 		if($('#gridtableID_wrapper').length>0){
 	 			if(table){
 	 				if(table.length>0){
 	 					table.fnAdjustColumnSizing(false);
 	 					var t = setTimeout(function () { table.fnAdjustColumnSizing(false);}, 100);
 	 				}
 	 			}
 	 			if(buildScheduleDetailsDataT){
 	 				if(buildScheduleDetailsDataT.length>0){
 	 					buildScheduleDetailsDataT.fnAdjustColumnSizing(false);
 	 					var t = setTimeout(function () { buildScheduleDetailsDataT.fnAdjustColumnSizing(false);}, 100);
 	 				}
 	 			}
 	 		}
 	 		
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
 	 		
 	 		var dataH=cenH - (tabH + pagH + mvH + disTabH);
 	 		if($('.dataTables_scrollBody').length>0){
 	 	    	$('.dataTables_scrollBody').css('max-height',dataH + "px");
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
function fnCopy(){
	document.getElementById('idPreviousActionType').value = 'Copy';
	setDynaProfile(dynamicRowsSize, 'Copy',screenVerificationReqd,currentMaker, pAdd, pModify, pDelete, pInquiry, pVerification);
	disableKeyFields(false);
}
var ajx_req1;
function fnQuery(){
	document.getElementById('lightcontentreview').style.display='none';
	document.getElementById('fadecontentreview').style.display='none';
	<%if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length()>0){%>
		sessionStorage.removeItem("popup");
		disableKeyFields(false);
		enableFormItems(false);
		fnSubmitForm("queryKriDefinitions.html");	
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
		queryString = $("#frmKriDefinitions").serialize();
	    if(ajx_req1){
		  	ajx_req1.abort();
	   	}
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'queryPopupKriDefinitions.html?'+queryString,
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
function fnClear(){
	fnSubmitForm("clearKriDefinitions.html");
}
var array;
function fnValidate(operation){
	if(!stringHasValue(document.getElementById('txtTitle').value)){
		showAlert("<message:message code='title' javaScriptEscape='true' />", "<message:message code='alertTitle' javaScriptEscape='true' />", "error", 'txtTitle');		
		return false;
	}
	if(!stringHasValue(document.getElementById('txtFormula').value)){
		showAlert("<message:message code='formula' javaScriptEscape='true' />", "<message:message code='alertFormula' javaScriptEscape='true' />", "error", 'txtFormula');
		return false;
	}
	if(document.getElementById('lstGroupId').value == '-1'){
		showAlert("<message:message code='group' javaScriptEscape='true' />", "<message:message code='alertGroupId' javaScriptEscape='true' />", "error", 'lstGroupId');
		return false;
	}
	if(document.getElementById('lstRegionId').value == '-1'){
		showAlert("<message:message code='region' javaScriptEscape='true' />", "<message:message code='alertRegionId' javaScriptEscape='true' />", "error", 'lstRegionId');
		return false;
	}
	if(document.getElementById('lstCountryId').value == '-1'){
		showAlert("<message:message code='country' javaScriptEscape='true' />", "<message:message code='alertCountryId' javaScriptEscape='true' />", "error", 'lstCountryId');
		return false;
	}
	if(document.getElementById('lstLegalEntityId').value == '-1'){
		showAlert("<message:message code='legalEntity' javaScriptEscape='true' />", "<message:message code='alertLegalEntityId' javaScriptEscape='true' />", "error", 'lstLegalEntityId');
		return false;
	}
	if(document.getElementById('lstRegblId').value == '-1'){
		showAlert("<message:message code='regulaerBusinessLine' javaScriptEscape='true' />", "<message:message code='alertRegbl' javaScriptEscape='true' />", "error", 'lstRegblId');
		return false;
	}
	if(document.getElementById('lstBslId').value == '-1'){
		showAlert("<message:message code='businessSubLine' javaScriptEscape='true' />", "<message:message code='alertBsl' javaScriptEscape='true' />", "error", 'lstBslId');
		return false;
	}
	if(document.getElementById('lstBaId').value == '-1'){
		showAlert("<message:message code='businessActivity' javaScriptEscape='true' />", "<message:message code='alertBaId' javaScriptEscape='true' />", "error", 'lstBaId');
		return false;
	}
	if(document.getElementById('lstLossCatgId').value == '-1'){
		showAlert("<message:message code='lossCategory' javaScriptEscape='true' />", "<message:message code='alertLossCatgId' javaScriptEscape='true' />", "error", 'lstLossCatgId');
		return false;
	}
	if(document.getElementById('lstLossSubCatgId').value == '-1'){
		showAlert("<message:message code='lossSubCategory' javaScriptEscape='true' />", "<message:message code='alertLossSubcatgId' javaScriptEscape='true' />", "error", 'lstLossSubCatgId');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtAcceptableRiskMin').value)){
		showAlert("<message:message code='acceptableRiskMin' javaScriptEscape='true' />", "<message:message code='alertAcceptableRiskMin' javaScriptEscape='true' />", "error", 'txtAcceptableRiskMin');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtAcceptableRiskMax').value)){
		showAlert("<message:message code='acceptableRiskMax' javaScriptEscape='true' />", "<message:message code='alertAcceptableRiskMax' javaScriptEscape='true' />", "error", 'txtAcceptableRiskMax');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtLowRiskMin').value)){
		showAlert("<message:message code='lowRiskMin' javaScriptEscape='true' />", "<message:message code='alertLowRiskMin' javaScriptEscape='true' />", "error", 'txtLowRiskMin');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtLowRiskMax').value)){
		showAlert("<message:message code='lowRiskMax' javaScriptEscape='true' />", "<message:message code='alertLowRiskMax' javaScriptEscape='true' />", "error", 'txtLowRiskMax');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtMediumRiskMin').value)){
		showAlert("<message:message code='mediumRiskMin' javaScriptEscape='true' />", "<message:message code='alertMediumRiskMin' javaScriptEscape='true' />", "error", 'txtMediumRiskMin');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtMediumRiskMax').value)){
		showAlert("<message:message code='mediumRiskMax' javaScriptEscape='true' />", "<message:message code='alertMediumRiskMax' javaScriptEscape='true' />", "error", 'txtMediumRiskMax');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtHighRiskMin').value)){
		showAlert("<message:message code='highRiskMin' javaScriptEscape='true' />", "<message:message code='alertHighRiskMin' javaScriptEscape='true' />", "error", 'txtHighRiskMin');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtHighRiskMax').value)){
		showAlert("<message:message code='highRiskMax' javaScriptEscape='true' />", "<message:message code='alertHighRiskMax' javaScriptEscape='true' />", "error", 'txtHighRiskMax');
		return false;
	}
	if(document.getElementById('lstStatus').value =='-1'){
		document.getElementById('lstStatus').value = '0';
		$('#lstStatus').trigger("liszt:updated");
	}
	var flag = false;
	var intCount = document.frmKriDefinitions.htxtoffset.value;
	for (intidx=0 ; intidx < intCount ; intidx++){
		if(document.getElementById("chk"+intidx).checked){
			flag = true;
			if(!fnDoValidate(intidx)){return false;};
			if(!fnValidateDynamicScreens(operation, pVerification,  currentMaker, 'lstStatus'+ intidx, "lstRecordIndicator"+ intidx, "htxtdatabasestatus"+ intidx, "txtMaker"+ intidx)){return false;};
		}
	}	
	/* if((operation == 'Add' || operation == 'Modify' || operation == 'Delete') && flag == false){
		$.msgBox({
			title:"<message:message code='error' javaScriptEscape='true' />",
		    content:"<message:message code='alertatleastonerow' javaScriptEscape='true' />",
		    type:"error"
		});
		return false;
	} */
	if(operation == 'Delete'){
		if(!flag && document.getElementById('lstRecordIndicator').value == 0 && document.getElementById("txtOffsetRecordsCount").value > 0){
			$.msgBox({
			    title:"<message:message code='confirm' javaScriptEscape='true' />",
			    content:"<message:message code='alertDoyouwantto' javaScriptEscape='true' /> "+"<message:message code='delete' javaScriptEscape='true' /> "+"<message:message code='alertConfirmKRIDefintionDetails' javaScriptEscape='true' />"+"\n"+"<message:message code='alertClickYesProceed' javaScriptEscape='true' />",
			    type: "confirm",
			    buttons: [{ value: "<message:message code='yes' javaScriptEscape='true' />" }, { value: "<message:message code='no' javaScriptEscape='true' />" }],
			    success: function (result) {
			        if (result == "<message:message code='yes' javaScriptEscape='true' />") {
			        	/* document.frmKriDefinitions.action="deleteKriDefinitions.html"; */
			    		fnSubmitForm("deleteKriDefinitions.html");
			        }
			    }
			});
			return;
		}
	}
	return true;
}
function fnDoValidate(intidx){
    if(!stringHasValue(document.getElementById('txtRecordDate'+ intidx).value)){
		showAlert("<message:message code='recordDate' javaScriptEscape='true' />", "<message:message code='alertRecordDate' javaScriptEscape='true' />", "error", 'txtRecordDate'+ intidx);		
		return false;
    }
    if(!stringHasValue(document.getElementById('txtAmount'+ intidx).value)){
		showAlert("<message:message code='amount' javaScriptEscape='true' />", "<message:message code='alertAmount' javaScriptEscape='true' />", "error", 'txtAmount'+ intidx);		
		return false;
    }
/*     if(!stringHasValue(document.getElementById('txtBenchMark'+ intidx).value)){
		showAlert("<message:message code='benchMark' javaScriptEscape='true' />", "<message:message code='alertBenchMark' javaScriptEscape='true' />", "error", 'txtBenchMark'+ intidx);		
		return false;
    } */
    if(document.getElementById('lstVariable'+ intidx).value  == '-1'){
		showAlert("<message:message code='variable' javaScriptEscape='true' />", "<message:message code='alertVariable' javaScriptEscape='true' />", "error", 'lstVariable'+ intidx);		
		return false;
    }
    if(document.getElementById('lstStatus'+intidx).value =='-1'){
		document.getElementById('lstStatus'+intidx).value = '0';
		$('#lstStatus'+intidx).trigger("liszt:updated");
	}
	return true;
}
function fnSubmitForm(action){
	var queryString='';
	queryString = $("#frmKriDefinitions").serialize();

 if(ajx_req1){
	  	ajx_req1.abort();
 }
    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: action,
	 	 type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	 	 data:queryString,
	 	 beforeSend: function (){
		     showProgressBar();
	 	 },complete: function (){
	 		$('#partfooter > .x-panel-bwrap > .x-panel-body').css('height','50px');
 		 	var cenH=$('#west-panel > .x-panel-bwrap >.x-panel-body').height();
 		 	//$('#center').parent().height(cenH);
 		 	Ext.getCmp('west-panel').collapsed = false;
 		 	Ext.getCmp('west-panel').toggleCollapse();
 	 		if($('#gridtableID_wrapper').length>0){
 	 			if(table){
 	 				if(table.length>0){
 	 					table.fnAdjustColumnSizing(false);
 	 					var t = setTimeout(function () { table.fnAdjustColumnSizing(false);}, 100);
 	 				}
 	 			}
 	 			if(buildScheduleDetailsDataT){
 	 				if(buildScheduleDetailsDataT.length>0){
 	 					buildScheduleDetailsDataT.fnAdjustColumnSizing(false);
 	 					var t = setTimeout(function () { buildScheduleDetailsDataT.fnAdjustColumnSizing(false);}, 100);
 	 				}
 	 			}
 	 		}
 	 		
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
 	 		
 	 		var dataH=cenH - (tabH + pagH + mvH + disTabH);
 	 		if($('.dataTables_scrollBody').length>0){
 	 	    	$('.dataTables_scrollBody').css('max-height',dataH + "px");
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
function fnAdd(){
	if(fnValidate('Add')){
		if(document.getElementById('lstStatus').value != 0){
			$.msgBox({
			    title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertAdditionofonlyactiverecordisallowed' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    $('#lstStatus').chosen().trigger("liszt:activate");
			    document.getElementById('lstStatus').focus(); }
			});
			return;
		}
		/* document.frmKriDefinitions.action="addKriDefinitions.html"; */
		fnSubmitForm("addKriDefinitions.html");
	}
}
function fnModify(){
	if(fnValidate('Modify')){
		/* document.frmKriDefinitions.action="modifyKriDefinitions.html"; */
		fnSubmitForm("modifyKriDefinitions.html");
	}
}
function fnDelete(){
	if(fnValidate('Delete')){
		/* document.frmKriDefinitions.action="deleteKriDefinitions.html"; */
		fnSubmitForm("deleteKriDefinitions.html");
	}
}
function fnChangedRecord(intRecordno) {
	document.getElementById("chk"+intRecordno).checked = true;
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
			$('#gridtableID > tbody').append('<tr id="'+intIndex+'" class="'+cls+'"><td align="center">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td></tr>');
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
    td1.innerHTML="<input class=checkbox type=checkbox name='chk" + intIndex + "' id='chk" + intIndex + "' >";     

    td2.innerHTML= "<input class=' x-form-text x-form-field' readonly='readonly' maxlength=10 type=text style='text-align:left;width: 95%;color:#000;' onChange=\"fnChangedRecord('"+ intIndex +"',this);\" name='txtRecordDate" + intIndex + "' id='txtRecordDate" + intIndex + "' />";
    
    td3.innerHTML="<input class=' x-form-text x-form-field' type='text' name='txtAmount"+ intIndex + "' id='txtAmount"+ intIndex + "' value='' onChange=\"fnChangedRecord('"+ intIndex +"',this);\" style='text-align:right;width:96%' size=30 maxlength=25 onKeyPress='return blockNonNumbers(this, event, true, true);' onBlur='extractNumber(this,18,6,true);fnAddComma(this, 6);fnChangedRecord("+ intIndex +");' onKeyUp='extractNumber(this,18,6,true);'>";

    td4.innerHTML="<input class=' x-form-text x-form-field' type='text' name='txtBenchMark"+ intIndex + "' id='txtBenchMark"+ intIndex + "' value='' onChange=\"fnChangedRecord('"+ intIndex +"',this);\" style='text-align:right;width:96%' size=30 maxlength=25 onKeyPress='return blockNonNumbers(this, event, true, true);' onBlur='extractNumber(this,18,6,true);fnAddComma(this, 6);fnChangedRecord("+ intIndex +");' onKeyUp='extractNumber(this,18,6,true);'>";

    strInnerHtml = "<select class='chosen-select'  style='width:100%' name='lstVariable"+ intIndex + "' id='lstVariable"+ intIndex + "' onChange=\"fnChangedRecord('"+ intIndex +"',this);\" size=1>";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code='select'/></option>";
    <% for (int intidx = 0; intidx < kriVariableIdAC.size(); intidx++){%>
    	<%NumSubTabVb frNumTab = (NumSubTabVb) kriVariableIdAC.get(intidx);%>
	    	strInnerHtml = strInnerHtml + "<option value = '<%=frNumTab.getNumSubTab()%>' ><%=frNumTab.getDescription()%></option>";
     <%}%>
    strInnerHtml = strInnerHtml + '<input type="hidden" name="htxtnewflag' + intIndex + '" id="htxtnewflag' + intIndex + '" value="true">';
    strInnerHtml = strInnerHtml + "<input type = hidden name = 'htxtrecordflag" + intIndex + "' id = 'htxtrecordflag" + intIndex + "'> ";
    strInnerHtml = strInnerHtml + '<input type="hidden" name="txtDetId' + intIndex + '" id="txtDetId' + intIndex + '">';
    strInnerHtml = strInnerHtml + " </select>";
	td5.innerHTML= strInnerHtml;

	strInnerHtml = "<select class='chosen-select' style='width:100%' name='lstStatus"+ intIndex + "'  id='lstStatus"+ intIndex + "' onChange=\"fnChangedRecord('"+ intIndex +"',this);\" size=1>";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code='select' /></option>";
    <% for (int intidx = 0; intidx < statusAC.size(); intidx++){%>
    	<%NumSubTabVb frNumTab = (NumSubTabVb) statusAC.get(intidx);%>
	    	strInnerHtml = strInnerHtml + "<option value = '<%=frNumTab.getNumSubTab()%>' ><%=frNumTab.getDescription()%></option>";
     <%}%>
    strInnerHtml = strInnerHtml + " </select>";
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

    strInnerHtml = "<select value='0' class='chosen-select' style='width:100%' name='lstRecordIndicator"+ intIndex + "' id='lstRecordIndicator"+ intIndex + "' onChange=\"fnChangedRecord('"+ intIndex +"',this);\" size=1>";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code='select' /></option>";
    <% for (int intidx = 0; intidx < recordIAC.size(); intidx++){%>
    	<%NumSubTabVb frNumTab = (NumSubTabVb) recordIAC.get(intidx);%>
	    	strInnerHtml = strInnerHtml + "<option value = '<%=frNumTab.getNumSubTab()%>' ><%=frNumTab.getDescription()%></option>";
     <%}%>
    strInnerHtml = strInnerHtml + " </select>";
	td7.innerHTML= strInnerHtml;
	    //Maker
    td8.innerHTML= "<label type=text style='text-align:center;width: 50px;color:#000;' name='txtMaker" + intIndex + "' id='txtMaker" + intIndex + "'/>";
    //Verifier
    td9.innerHTML= "<label type=text style='text-align:center;width: 50px;color:#000;' name='txtVerifier" + intIndex + "' id='txtVerifier" + intIndex + "' />";


	
    e1.appendChild(td1);
	e1.appendChild(td2);
	e1.appendChild(td3);
	e1.appendChild(td4);
	e1.appendChild(td5);
	e1.appendChild(td6);
	e1.appendChild(td7);
	e1.appendChild(td8);
	e1.appendChild(td9);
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
		}else{
			tableObj.getElementsByTagName('tbody')[0].appendChild(e1);
		}
	}
}
function fnExtraRecAdder(Obj){
    elename = '';
	var intidx = 0
	var check = 0;
	var intCount = document.frmKriDefinitions.htxtoffset.value;
	for (intidx=intCount-1 ; intidx < intCount ; intidx++){
		check = 0;
		if(!fnDoValidate(intidx)){return false;};
	}
	intidx = intidx + 1;
	addControls(intidx-1,false,true);
	//$('#txtRecordDate'+(intidx-1)).datepick();
	

		$('#txtRecordDate'+(intidx-1)).datepick( { onSelect: function(dateObj, instance) {
				var selDate=document.getElementById('txtRecordDate'+(intidx-1)).value;
				var selD=selDate.split("-");
				var lastDate = new Date(selD[2], selD[1], 0);
				var date = lastDate.format("d-m-yy");
				var selD1=date.split("-");
					document.getElementById('txtRecordDate'+(intidx-1)).value=selD1[0]+"-"+selD1[1]+"-"+selD[2];
			 } });
		 
		 

	
	elename = "htxtrecordflag" + (intidx-1);
	document.frmKriDefinitions.htxtoffset.value = intidx;
	document.getElementById(elename).value = '0';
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
	var index = parseInt(document.getElementById("txtMainPageInternalStatus").value);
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
	fnSubmitForm("queryKriDefinitions.html");
}
function enableFormItems(booleanValue){
	var limit = document.frmKriDefinitions.elements.length;
	for (i=0;i<limit;i++) {
		document.frmKriDefinitions.elements[i].disabled = booleanValue;
	}
}
function fnValidateCategory(){
	if(document.getElementById('lstLossCatgId').value == -1){
		showAlert("<message:message code='lossCategory' javaScriptEscape='true' />", "<message:message code='alertLossCatgId' javaScriptEscape='true' />", "error", 'lstLossCatgId');
		document.getElementById('lstLossSubCatgId').value = -1;
		$('#lstLossSubCatgId').trigger("liszt:updated");
		return false;
	}
	return true;	
}
function fnGetSubCategory(){
	var queryString = '';
	var category = document.getElementById('lstLossCatgId').value;
	queryString=queryString+'lossCatgId='+category;
		  fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'getLossSubCategory.html?'+queryString,
	 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	 	  success: function(output) {
		 	 if(output!="" && output!="0"){
			 	 $('#lstLossSubCatgId').html(output);
			 	 $('#lstLossSubCatgId').trigger("liszt:updated");
		      } /* else{
		 		  $('#chkObj').html('<option value="NA">Not Applicable</option>');
		      }  */
			}
	});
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
		pagH=$('#divMakerVerifier').height()+20;
	}
	if($('.display > thead > tr').length>0){
		disTabH=$('.display > thead > tr').height();
	}
	var dataH=cenH - (tabH + pagH + mvH + disTabH + 20); 
	var maxH=(dataH/cenH)*100;
	var maxDataH=(maxH/100)*cenH;
	table=$('.display').dataTable( {
		"scrollY":"auto",
		"paging": false,
		"searching": false,
		"info": false,
		"ordering": false,
		"destroy": false,
		"sScrollX": "99%",
		"sScrollXInner": "130%",
        "columns": [
                  { width: "3%" },
                  { width: "7%" },
                  { width: "15%" },
                  { width: "15%" },
                  { width: "45%" },
                  { width: "8%" },
                  { width: "9%" },
                  { width: "8%" },
                  { width: "10%" }
              ]
	     });
		if($('.dataTables_scrollBody').length>0){
	    	//$('.dataTables_scrollBody').css('max-height','400px');
	    }
		$(window).resize( function () {
			table.fnAdjustColumnSizing(false);
			var t = setTimeout(function () { table.fnAdjustColumnSizing(false);}, 100);
        });
});
</script>
<form method="POST" name="frmKriDefinitions" id="frmKriDefinitions">
	<input type="hidden" name="MainPageInternalStatus" id="txtMainPageInternalStatus" value="<%=kriDefinitionsVb.getInternalStatus() %>"/>
	<input type="hidden" name="MainPageCurrentPage" id="txtMainPageCurrentPage" value="<%=kriDefinitionsVb.getCurrentPage() %>"/>
	<input type="hidden" name="MainPageTotalRows" id="txtMainPageTotalRows" value="<%=kriDefinitionsVb.getTotalRows() %>"/>
	<input type="hidden" name="txtRecodCount" value="<%=intRecCount%>"/>
	<input type="hidden" name="isPagination" id="isPagination" value="false"/>
	<input type="hidden" name="htxtoffset" value="<%=intRecCount == 0 ? 1: intRecCount%>">
	<input type="hidden" id="txtActionType" value="<%= actionType%>"/>
	<input type="hidden" id="idPreviousActionType" name="previousActionType"/>
	<input type="hidden" id="txtKriDefId" name="Id" value="<%=kriDefinitionsVb.getId()%>"/>
	<input type="hidden" name="dateCreation" value="<%=kriDefinitionsVb.getDateCreation()%>"/>
<input type="hidden" name="dateLastModified" value="<%=kriDefinitionsVb.getDateLastModified()%>"/>
<input type="hidden" name="maker" value="<%=kriDefinitionsVb.getMaker()%>"/>
<input type="hidden" name="verifier" value="<%=kriDefinitionsVb.getVerifier()%>"/>
	<table width="100%" cellspacing="0" cellpadding="0" border="0" id="tableID">
	<tr>
		<tr>
		<td nowrap><message:message code="recordIndicator" /></td>
		<td>
	       <select  name="recordIndicator" id="lstRecordIndicator" style="width:383px;" class='chosen-select'>
	       <option value="-1"><message:message code="select" /></option>
	       <% for (Ctr = 0; Ctr < recordIAC.size(); Ctr++){
				vObjNumTab = (NumSubTabVb) recordIAC.get(Ctr);
				if (kriDefinitionsVb.getRecordIndicator()== vObjNumTab.getNumSubTab()){%>
				<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
				<%}else{%>
				<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
				<%}}%>
				</select>
			
		</td>
		<td  nowrap><message:message code="status" /></td>
		<td >
				<select  name="kridefinitionStatus" id="lstStatus" style="width:383px;" class='chosen-select'>
				<option value="-1"><message:message code="select" /></option>
				<% for (Ctr = 0; Ctr < statusAC.size(); Ctr++){
					vObjNumTab = (NumSubTabVb) statusAC.get(Ctr);
					if (kriDefinitionsVb.getKridefinitionStatus()== vObjNumTab.getNumSubTab()){%>
						<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
					<%}else{%>
						<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
					<%}}%>
				</select>
		</td>
	</tr>
	<tr>
		<td nowrap id="tdID"><message:message code="title" /></td>
		 <td id="tdID">
			<input type="text" style="width: 376px;text-transform: uppercase" autocomplete="off" size="25" 
			onkeypress="return blockNonNumbers(this, event, false, false);" onKeyUp="blockNonNumbers(this, event, false, false);" 
			maxlength="100" value="<%=kriDefinitionsVb.getTitle()%>" id="txtTitle" name="title" class=" x-form-text x-form-field">
		</td>
	</tr>
		<tr>
		<td nowrap id="tdID"><message:message code="formula" /></td>
		<td colspan="3" nowrap id="tdID">
		 	<input type="text" style="width: 376px;" autocomplete="off" size="25" 
			maxlength="200" value="<%=kriDefinitionsVb.getFormula()%>" id="txtFormula" name="formula" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>
		<td nowrap id="tdID"><message:message code="group" /></td>
		<td id="tdID">
	       <select class='chosen-select'  name="groupId" id="lstGroupId" style="width:383px;">
	       <option value="-1"><message:message code="select" /></option>
	       <% for (Ctr = 0; Ctr < groupIdAC.size(); Ctr++){
				vObjNumTab = (NumSubTabVb) groupIdAC.get(Ctr);
				if (Integer.parseInt(kriDefinitionsVb.getGroupId())== vObjNumTab.getNumSubTab()){%>
				<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
				<%}else{%>
				<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
				<%}}%>
				</select>
		</td>
		<td id="tdID" nowrap><message:message code="region" /></td>
		<td id="tdID">
			<select class='chosen-select'  name="regionId" id="lstRegionId" style="width:383px;">
			<option value="-1"><message:message code="select" /></option>
			<% for (Ctr = 0; Ctr < regionIdAC.size(); Ctr++){
				vObjNumTab = (NumSubTabVb) regionIdAC.get(Ctr);
				if (Integer.parseInt(kriDefinitionsVb.getRegionId())== vObjNumTab.getNumSubTab()){%>
					<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
				<%}else{%>
					<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
				<%}}%>
			</select>
		</td>
	</tr>
	<tr>
		<td nowrap id="tdID"><message:message code="country" /></td>
		<td id="tdID">
	       <select class='chosen-select'  name="countryId" id="lstCountryId" style="width:383px;">
	       <option value="-1"><message:message code="select" /></option>
	       <% for (Ctr = 0; Ctr < countryIdAC.size(); Ctr++){
				vObjNumTab = (NumSubTabVb) countryIdAC.get(Ctr);
				if (Integer.parseInt(kriDefinitionsVb.getCountryId())== vObjNumTab.getNumSubTab()){%>
				<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
				<%}else{%>
				<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
				<%}}%>
				</select>
		</td>
		<td id="tdID" nowrap><message:message code="legalEntity" /></td>
		<td id="tdID">
			<select class='chosen-select'  name="legalEntityId" id="lstLegalEntityId" style="width:383px;">
			<option value="-1"><message:message code="select" /></option>
			<% for (Ctr = 0; Ctr < legalEntityIdAC.size(); Ctr++){
				vObjNumTab = (NumSubTabVb) legalEntityIdAC.get(Ctr);
				if (Integer.parseInt(kriDefinitionsVb.getLegalEntityId())== vObjNumTab.getNumSubTab()){%>
					<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
				<%}else{%>
					<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
				<%}}%>
			</select>
		</td>
	</tr>	
	<tr>
		<td nowrap id="tdID"><message:message code="regulaerBusinessLine" /></td>
		<td id="tdID">
	       <select class='chosen-select'  name="regblId" id="lstRegblId" style="width:383px;">
	       <option value="-1"><message:message code="select" /></option>
	       <% for (Ctr = 0; Ctr < regBuildIdAC.size(); Ctr++){
				vObjNumTab = (NumSubTabVb) regBuildIdAC.get(Ctr);
				if (Integer.parseInt(kriDefinitionsVb.getRegblId())== vObjNumTab.getNumSubTab()){%>
				<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
				<%}else{%>
				<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
				<%}}%>
				</select>
		</td>
		<td id="tdID" nowrap><message:message code="businessSubLine" /></td>
		<td id="tdID">
			<select class='chosen-select'  name="bslId" id="lstBslId" style="width:383px;">
			<option value="-1"><message:message code="select" /></option>
			<% for (Ctr = 0; Ctr < bslIdAC.size(); Ctr++){
				vObjNumTab = (NumSubTabVb) bslIdAC.get(Ctr);
				if (Integer.parseInt(kriDefinitionsVb.getBslId())== vObjNumTab.getNumSubTab()){%>
					<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
				<%}else{%>
					<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
				<%}}%>
			</select>
		</td>
	</tr>
	<tr>
		<td nowrap id="tdID"><message:message code="businessActivity" /></td>
		<td id="tdID">
	       <select class='chosen-select'  name="baId" id="lstBaId" style="width:383px;">
	       <option value="-1"><message:message code="select" /></option>
	       <% for (Ctr = 0; Ctr < baIdAC.size(); Ctr++){
				vObjNumTab = (NumSubTabVb) baIdAC.get(Ctr);
				if (Integer.parseInt(kriDefinitionsVb.getBaId())== vObjNumTab.getNumSubTab()){%>
				<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
				<%}else{%>
				<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
				<%}}%>
				</select>
		</td>
	</tr>
	<tr>		
		<td id="tdID" nowrap><message:message code="lossCategory" /></td>
		<td id="tdID">
			<select class='chosen-select' onchange="fnGetSubCategory();"  name="lossCatgId" id="lstLossCatgId" style="width:383px;">
			<option value="-1"><message:message code="select" /></option>
			<%for (Ctr = 0; Ctr < lossCatIdAC.size(); Ctr++){
				vObjNumTab = (NumSubTabVb) lossCatIdAC.get(Ctr);
				if (Integer.parseInt(kriDefinitionsVb.getLossCatgId())== vObjNumTab.getNumSubTab()){%>
					<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
				<%}else{%>
					<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
				<%}}%>
			</select>
		</td>
		<td nowrap id="tdID"><message:message code="lossSubCategory" /></td>
		<td id="tdID">
	       <select onchange="fnValidateCategory();" class='chosen-select'  name="lossSubcatgId" id="lstLossSubCatgId" style="width:383px;">
	       <option value="-1"><message:message code="select" /></option>
	       <%/* if(!actionType.equalsIgnoreCase("Clear")){ */ 
	      	 for (Ctr = 0; Ctr < lossSubCatIdAC.size(); Ctr++){
				vObjNumTab = (NumSubTabVb) lossSubCatIdAC.get(Ctr);
				if (Integer.parseInt(kriDefinitionsVb.getLossSubcatgId())== vObjNumTab.getNumSubTab()){%>
				<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
				<%}else{%>
				<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
			<%}}/* } */%>
				</select>
		</td>
	</tr>
	<tr>
		<td nowrap id="tdID"><message:message code="acceptableRiskMin" /></td>
		<td nowrap id="tdID">
			<input type="text" style="width: 376px;text-align: right;" autocomplete="off" 
			size="25"  onfocus="replaceingComma(event);"onKeyPress="return blockNonNumbers(this, event, true, false);" onBlur="extractNumber(this,18,6,false);fnAddComma(this, 6);" onKeyUp="extractNumber(this,18,6,false); blockNonNumbers(this, event, false, false);addZeroDecimal(this)" 
			maxlength="25" value="<%=kriDefinitionsVb.getAcceptableRiskMin()%>" id="txtAcceptableRiskMin" name="acceptableRiskMin" class=" x-form-text x-form-field">
		</td>
		<td nowrap id="tdID"><message:message code="acceptableRiskMax" /></td>
		<td nowrap id="tdID">
			<input type="text" style="width: 376px;text-align: right;" autocomplete="off" 
			size="25"  onfocus="replaceingComma(event);"onKeyPress="return blockNonNumbers(this, event, true, false);" onBlur="extractNumber(this,18,6,false);fnAddComma(this, 6);" onKeyUp="extractNumber(this,18,6,false); blockNonNumbers(this, event, false, false);addZeroDecimal(this)" 
			maxlength="25" value="<%=kriDefinitionsVb.getAcceptableRiskMax()%>" id="txtAcceptableRiskMax" name="acceptableRiskMax" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>
		<td nowrap id="tdID"><message:message code="lowRiskMin" /></td>
		<td nowrap id="tdID">
			<input type="text" style="width: 376px;text-align: right;" autocomplete="off" 
			size="25"  onfocus="replaceingComma(event);"onKeyPress="return blockNonNumbers(this, event, true, false);" onBlur="extractNumber(this,18,6,false);fnAddComma(this, 6);" onKeyUp="extractNumber(this,18,6,false); blockNonNumbers(this, event, false, false);addZeroDecimal(this)" 
			maxlength="25" value="<%=kriDefinitionsVb.getLowRiskMin()%>" id="txtLowRiskMin" name="lowRiskMin" class=" x-form-text x-form-field">
		</td>
		<td nowrap id="tdID"><message:message code="lowRiskMax" /></td>
		<td nowrap id="tdID">
			<input type="text" style="width: 376px;text-align: right;" autocomplete="off" 
			size="25"  onfocus="replaceingComma(event);"onKeyPress="return blockNonNumbers(this, event, true, false);" onBlur="extractNumber(this,18,6,false);fnAddComma(this, 6);" onKeyUp="extractNumber(this,18,6,false); blockNonNumbers(this, event, false, false);addZeroDecimal(this)" 
			maxlength="25" value="<%=kriDefinitionsVb.getLowRiskMax()%>" id="txtLowRiskMax" name="lowRiskMax" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>
		<td nowrap id="tdID"><message:message code="mediumRiskMin" /></td>
		<td nowrap id="tdID">
			<input type="text" style="width: 376px;text-align: right;" autocomplete="off" 
			size="25"  onfocus="replaceingComma(event);"onKeyPress="return blockNonNumbers(this, event, true, false);" onBlur="extractNumber(this,18,6,false);fnAddComma(this, 6);" onKeyUp="extractNumber(this,18,6,false); blockNonNumbers(this, event, false, false);addZeroDecimal(this)" 
			maxlength="25" value="<%=kriDefinitionsVb.getMediumRiskMin()%>" id="txtMediumRiskMin" name="mediumRiskMin" class=" x-form-text x-form-field">
		</td>
		<td nowrap id="tdID"><message:message code="mediumRiskMax" /></td>
		<td nowrap id="tdID">
			<input type="text" style="width: 376px;text-align: right;" autocomplete="off" 
			size="25"  onfocus="replaceingComma(event);"onKeyPress="return blockNonNumbers(this, event, true, false);" onBlur="extractNumber(this,18,6,false);fnAddComma(this, 6);" onKeyUp="extractNumber(this,18,6,false); blockNonNumbers(this, event, false, false);addZeroDecimal(this)" 
			maxlength="25" value="<%=kriDefinitionsVb.getMediumRiskMax()%>" id="txtMediumRiskMax" name="mediumRiskMax" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>
		<td nowrap id="tdID"><message:message code="highRiskMin" /></td>
		<td nowrap id="tdID">
			<input type="text" style="width: 376px;text-align: right;" autocomplete="off" 
			size="25"  onfocus="replaceingComma(event);"onKeyPress="return blockNonNumbers(this, event, true, false);" onBlur="extractNumber(this,18,6,false);fnAddComma(this, 6);" onKeyUp="extractNumber(this,18,6,false); blockNonNumbers(this, event, false, false);addZeroDecimal(this)" 
			maxlength="25" value="<%=kriDefinitionsVb.getHighRiskMin()%>" id="txtHighRiskMin" name="highRiskMin" class=" x-form-text x-form-field">
		</td>
		<td nowrap id="tdID"><message:message code="highRiskMax" /></td>
		<td nowrap id="tdID">
			<input type="text" style="width: 376px;text-align: right;" autocomplete="off" 
			size="25"  onfocus="replaceingComma(event);"onKeyPress="return blockNonNumbers(this, event, true, false);" onBlur="extractNumber(this,18,6,false);fnAddComma(this, 6);" onKeyUp="extractNumber(this,18,6,false); blockNonNumbers(this, event, false, false);addZeroDecimal(this)" 
			maxlength="25" value="<%=kriDefinitionsVb.getHighRiskMax()%>" id="txtHighRiskMax" name="highRiskMax" class=" x-form-text x-form-field">
		</td>
	</tr>
	</table>
 <!-- <div id="gridCalculation"> -->
   <table class="display" id="gridtableID">
            <thead>
                  <tr>
					<th class="ui-state-default" nowrap><input class=checkbox type="checkbox" name="chkAll" id="chkAll" onClick="javascript:fnCheckAll('chkAll')"/></th>
			        <th style="width:7%" class="ui-state-default" nowrap><message:message code="recordDate" /></th>
			        <th style="width:15%" class="ui-state-default" nowrap><message:message code="amount" /></th>
			        <th style="width:15%" class="ui-state-default" nowrap><message:message code="benchMark" /></th>
			        <th style="width:45%" class="ui-state-default" ><message:message code="variable" /></th>
			        <th style="width: 8%" class="ui-state-default" nowrap><message:message code="status" /></th>  
		        	<th style="width: 9%" class="ui-state-default" nowrap><message:message code="recordIndicator" /></th>
		        	<th style="width: 8%" class="ui-state-default" nowrap><message:message code="maker" /></th>
		        	<th style="width: 10%" class="ui-state-default" nowrap><message:message code="verifier" /></th>
	            </tr>
            </thead>
			<tbody></tbody>
		</table>
<script>
<%if (actionType.equalsIgnoreCase("Clear") == false && kriDefinitionsDetList.size() > 0 ){%>
	document.frmKriDefinitions.htxtoffset.value = <%=kriDefinitionsDetList.size()%>
<%int intidx = 0;
for(KriDefinitionsDetVb kriDefinitionsDetVb : kriDefinitionsDetList){
	if(intidx >0){ %> 
		<%-- changeAddImage('<%=intidx-1%>'); --%> 
	<%}%>
	<%if(kriDefinitionsDetVb.getRecordIndicator() == 1){
		if("S".equalsIgnoreCase(strSeverity) && !"QueryResults".equalsIgnoreCase(actionType)){%>
			addControls(<%=intidx%>,false,false);
		<%}else{%>
			addControls(<%=intidx%>,true,true);
		<%}%>
	<%}else{%>
		addControls(<%=intidx%>,false,true);
	<%}
		if (kriDefinitionsDetVb.isChecked()){ %>
    	document.getElementById("chk" + <%=intidx%>).checked = true;
     <%}%>
		document.getElementById("txtDetId"+<%=intidx%>).value = "<%=kriDefinitionsDetVb.getId()%>";
		document.getElementById("txtRecordDate"+<%=intidx%>).value = "<%=kriDefinitionsDetVb.getRecordDate() %>";
		document.getElementById("txtAmount"+<%=intidx%>).value = "<%=kriDefinitionsDetVb.getAmount()%>";
		document.getElementById("txtBenchMark"+<%=intidx%>).value = "<%=kriDefinitionsDetVb.getBenchMark()%>";
		document.getElementById("lstVariable"+<%=intidx%>).value = "<%=kriDefinitionsDetVb.getVariableId()%>";
		document.getElementById("htxtnewflag" + <%=intidx%>).value="<%=kriDefinitionsDetVb.isNewRecord()%>";
		document.getElementById("lstStatus" + <%=intidx%>).value = "<%=kriDefinitionsDetVb.getKridetailStatus()%>";
		document.getElementById("htxtdatabasestatus"+<%=intidx%>).value = "<%=kriDefinitionsDetVb.getKridetailStatus()%>";
		document.getElementById("lstRecordIndicator" + <%=intidx%>).value = 0;
 		document.getElementById("htxtdatabaserecodindicator" + <%=intidx%>).value="<%=kriDefinitionsDetVb.getRecordIndicator()%>";
 		document.getElementById("htxtDateLastModified"+<%=intidx%>).value = "<%=kriDefinitionsDetVb.getDateLastModified()%>";
 		document.getElementById("txtMaker" + <%=intidx%>).innerHTML = "<%=kriDefinitionsDetVb.getMaker()!=0?""+kriDefinitionsDetVb.getMaker():""%>";
 		document.getElementById("txtVerifier" + <%=intidx%>).innerHTML = "<%=kriDefinitionsDetVb.getVerifier()!=0?""+kriDefinitionsDetVb.getVerifier():""%>";
 		document.getElementById("htxtDateCreated"+<%=intidx%>).value = "<%=kriDefinitionsDetVb.getDateCreation()%>";
		document.getElementById("htxtMaker" + <%=intidx%>).value =  "<%=kriDefinitionsDetVb.getMaker()!=0?""+kriDefinitionsDetVb.getMaker():""%>";
		document.getElementById("htxtVerifier" + <%=intidx%>).value = "<%=kriDefinitionsDetVb.getVerifier()!=0?""+kriDefinitionsDetVb.getVerifier():""%>";
<%intidx++;
}
if(intRecCount < 20){
	for(intRecCount=intRecCount+1;intRecCount<21;intRecCount++){
	%>
	$('#gridtableID > tbody').append('<tr id="<%=intRecCount-1%>" <%if(intRecCount%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>><td align="center">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td></tr>');
<%}}
}else {%>
createControls(20, addProfile);
<%}%>
</script>
<!-- </div> -->
<div width="100%" id="divMakerVerifier">
	<div id="addRowGrid">
		<a href="#" title="Add Row" onclick="javascript:fnExtraRecAdder(this);" class="msgButton" style="text-decoration:none;margin:0px !important;border-radius:0px !important;"><message:message code="addRow"/></a>
	</div>
<%if(kriDefinitionsDetList==null){
	intRecCount = 0;
}%>	
<%if (intRecCount > 0 && "S".equalsIgnoreCase(strSeverity)){%>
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
							<% if (kriDefinitionsVb.getMaker() != 0){%> <%=kriDefinitionsVb.getMaker()%> 
							<input type="hidden" name="htxtmainverifier" value="<%=kriDefinitionsVb.getMaker()%>"/><%}%>					
						</td>
						<td nowrap width="33.3%" style="padding-top:3px;padding-bottom:3px;">
							<b><message:message code="name"/>&nbsp;:&nbsp;&nbsp;</b>
							<% if (kriDefinitionsVb.getMaker() != 0){%> <%=kriDefinitionsVb.getMakerName()%> <%}%>
							<input type="hidden" name="makerName" value="<%=kriDefinitionsVb.getMakerName()%>"/>
						</td>
						<td nowrap style="float: right;padding-top:3px;padding-bottom:3px; padding-right: 10px;">
							<div style="width:190px;text-align: left;">
								<b><message:message code="dateCreated"/>&nbsp;&nbsp;:&nbsp;&nbsp;</b>
								<%=kriDefinitionsVb.getDateCreation()%>
								<input type="hidden" name="dateCreation" value="<%=kriDefinitionsVb.getDateCreation()%>"/>
							</div>
						</td>
					</tr>
			</table>
			<table border="0"  cellpadding="0" cellspacing="0"  id="makerTable1" width="98%">
					<tr style="background-color: #C9D8EB;">
					<td nowrap width="43.3%" style="padding-left:10px;padding-top:3px;padding-bottom:3px;">
						<b><message:message code="verifier" />&nbsp;:&nbsp;&nbsp;</b>
						<%if (kriDefinitionsVb.getVerifier() != 0){%> <%=kriDefinitionsVb.getVerifier()%> 
						<input type="hidden" name="htxtmainverifier" value="<%=kriDefinitionsVb.getVerifier()%>"/><%}%>					
					</td>
					<td nowrap width="33.3%" style="padding-top:3px;padding-bottom:3px;">
						<b><message:message code="name" />&nbsp;:&nbsp;&nbsp;</b>
						<% if (kriDefinitionsVb.getVerifier() != 0){%> <%=kriDefinitionsVb.getVerifierName()%> <%}%>
						<input type="hidden" name="verifierName" value="<%=kriDefinitionsVb.getVerifierName()%>"/>
					</td>
					<td nowrap style="float: right;padding-top:3px;padding-bottom:3px; padding-right: 10px;">
						<div style="width:190px;text-align: left;">
							<b><message:message code="dateModified" />&nbsp;:&nbsp;&nbsp;</b>
							<%=kriDefinitionsVb.getDateLastModified()%>
							<input type="hidden" name="dateLastModified" value="<%=kriDefinitionsVb.getDateLastModified()%>"/>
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
			actionType = '<%=ValidationUtil.isValid(kriDefinitionsVb.getPreviousActionType())? kriDefinitionsVb.getPreviousActionType() : actionType%>';
			$.msgBox({
				title:"<message:message code='error' javaScriptEscape='true' />",
			    content:"<%=strResult%>",
			    type:"error"
			});
		</script>	
<%}else if("S".equalsIgnoreCase(strSeverity)){%>
		<script>
			$.msgBox({
			    title:"<message:message code='success' javaScriptEscape='true' />",
			    content:"<%=strResult%>"
			});
			enableFormItems(true);
			document.getElementById("divMakerVerifier").style.display='none';
		</script>
<%}}
if(kriDefinitionsVb.getTotalRows() > 0 && "S".equalsIgnoreCase(strSeverity)){ %>
<script language="JavaScript">
	disableKeyFields(true);
</script>
<%}%>
<script type="text/javaScript">
	document.getElementById('idPreviousActionType').value = actionType;
</script>	
<div id="lightcontentreview" class="white_overlaycontentreview">
		<div class="wowwindow-controlbar">
			<div onclick="lightclosereview();" title="<message:message code="clickToClose"/>" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
			<span class="wowwindow-title"><message:message code='review' /></span>
		</div>
		<div class="slidingDivreview" style="display: block;background-color:#000;height:500px;width:560px;">
		</div>
	</div>
	<div id="fadecontentreview" class="black_overlaycontentreview"></div>
<div id="lightcontent" class="white_overlaycontent">
	<div class="wowwindow-controlbar">
		<div onclick="lightclose();" title="<message:message code="clickToClose"/>" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
		<div id="show_hide" title="<message:message code="clickToMinimize"/>" style="margin-top:5px;cursor:pointer;" class="x-tool x-tool-toggle "></div>
		<span class="wowwindow-title"><message:message code="kriDefintion" /></span>
	</div>
	<div class="slidingDiv" style="display: block;background-color:#000;height:500px;width:560px;">
	</div>
</div>
<div id="fadecontent" class="black_overlaycontent"></div>
<script src="js/date.format.js" type="text/javascript"></script>

<script>
<%if (queryPopupLength>2) { %>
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
<%}%>
$(function() {
	var intCount = document.frmKriDefinitions.htxtoffset.value;
	for (intidx=0 ; intidx < intCount ; intidx++){
		var id = intidx;
 		$('#txtRecordDate'+id).datepick({ onSelect: function(dateObj, instance) {
 	 		var dateId =$(this).attr('id') 
			var selDate=document.getElementById(dateId).value;
			var selD=selDate.split("-");
			var lastDate = new Date(selD[2], selD[1], 0);
			var date = lastDate.format("d-m-yy");
			var selD1=date.split("-");
			document.getElementById(dateId).value=selD1[0]+"-"+selD1[1]+"-"+selD[2];
		 } });
	}
});
</script>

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
  <style type="text/css">
    .even {
    	background-color: #fff !important;
	}
	.odd {
	    background-color: #e3f1f8 !important;
	}
  </style>