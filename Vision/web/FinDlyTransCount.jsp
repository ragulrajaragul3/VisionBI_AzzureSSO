<%@page import="com.vision.util.CommonUtils"%>
<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@include file="taglib_includes.jsp" %>
<%@include file="MagnifierFunction.jsp"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
 <%@page import="com.vision.util.Constants"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.wb.MenuWb"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.vb.FinDlyTransCountVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@include file="StringUtils.jsp"%>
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
  	ArrayList<FinDlyTransCountVb> finDlyTransCountList     = null;
  	String strMakerName       = "";
	String strVerifierName    = "";
	NumSubTabVb vObjNumTab   = null;
	FinDlyTransCountVb vObjMain = null;
	ExceptionCode exceptionCode = null;
	ArrayList<AlphaSubTabVb> arrListChannel = null;
	ArrayList<NumSubTabVb> arrListSourceId = null;
	int queryPopupLength = -1;
	if(session.getAttribute("QueryPopupResult")!=null){
		String listResult =(String) session.getAttribute("QueryPopupResult");
		queryPopupLength = Integer.parseInt(listResult);
	}
	if(httpses.getAttribute("pageLoadValues") != null){
		List list = (ArrayList)httpses.getAttribute("pageLoadValues");	
		if (list != null && list.size()>0){
			arrListSourceId = (ArrayList) list.get(0);
			arrListChannel = (ArrayList) list.get(1);
		}
	}
	if("Clear".equalsIgnoreCase(actionType)){
		finDlyTransCountList = new ArrayList();
		vObjMain = new FinDlyTransCountVb();
		finDlyTransCountList.add(vObjMain);
	}
	if(request.getAttribute("QueryResults") != null){
		List queryList = (ArrayList)request.getAttribute("QueryResults");
		actionType = (String)queryList.get(0);
		exceptionCode = (ExceptionCode)queryList.get(1);
		vObjMain = (FinDlyTransCountVb)exceptionCode.getOtherInfo();
		if(exceptionCode.getErrorCode() == 1){
			strSeverity = "S";
			finDlyTransCountList = (ArrayList)exceptionCode.getResponse(); 
		}else{
			strSeverity = "F";
			strResult = exceptionCode.getErrorMsg(); 
		}
		intRecCount = finDlyTransCountList.size();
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
		vObjMain = (FinDlyTransCountVb)exceptionCode.getOtherInfo();
		actionType = exceptionCode.getActionType();
		finDlyTransCountList = (ArrayList)exceptionCode.getResponse();
		intRecCount = finDlyTransCountList.size();
	}
	String strLastMove     = "";
	int intDisplaySize     = Constants.PAGE_DISPLAY_SIZE;
	int intPreviousCount   = 0;
	int intNextCount       = 0;
	long totalRows = vObjMain.getTotalRows();
	int index = (vObjMain.getInternalStatus()==0 ? 1: vObjMain.getInternalStatus());
	ResourceBundle rsb = CommonUtils.getResourceManger();
 	String displayMessage = (((index-1) * pageSize) +1)+"    "+ CommonUtils.getErrorMsg("to ",rsb) +"    "+ ((index * pageSize) > vObjMain.getTotalRows() ? vObjMain.getTotalRows() : (index * pageSize)) +"    "+ CommonUtils.getErrorMsg("of ",rsb) +"    "+ vObjMain.getTotalRows();
%>
<script type="text/javascript" src="js/jquery.dataTables.js"></script>
<script>
actionSeverity = '<%=strSeverity%>';
screenVerificationReqd = '<%=vObjMain.isVerificationRequired()%>';
actionType = '<%=actionType%>';
isReadOnlyScreen = true;
var intInitIndex = <%if(finDlyTransCountList.size()<=0){%>0<%}else{%><%=finDlyTransCountList.size() > intDisplaySize ? intDisplaySize : finDlyTransCountList.size()-1 %><%}%>;
window.history.forward(-1);
function disableKeyFields(booleanValue){
	document.frmFinDlyTransCount.txtCountry.disabled = booleanValue;
	document.frmFinDlyTransCount.txtLeBook.disabled = booleanValue;
	document.frmFinDlyTransCount.txtCustomerId.disabled = booleanValue;
	document.frmFinDlyTransCount.txtContractId.disabled = booleanValue;

	for( i=0;i <= intInitIndex; i++){
		document.getElementById("txtChannel"+i).disabled = booleanValue;
		document.getElementById("txtBusinessDate"+i).disabled = booleanValue;
		document.getElementById("txtTransactionCode"+i).disabled = booleanValue;
		document.getElementById("txtSourceId"+i).disabled = booleanValue;
		document.getElementById("txtCurrency"+i).disabled = booleanValue;
		document.getElementById("txtTransCountDr"+i).disabled = booleanValue;
		document.getElementById("txtTransCountCr"+i).disabled = booleanValue;
		document.getElementById("txtTransFailure"+i).disabled = booleanValue;
		document.getElementById("txtTransVolumeDr"+i).disabled = booleanValue;
		document.getElementById("txtTransVolumeCr"+i).disabled = booleanValue;
		document.getElementById("txtProcessOuc"+i).disabled = booleanValue;
		document.getElementById("txtOfficeAccount"+i).disabled = booleanValue;
		document.getElementById("txtVisionGl"+i).disabled = booleanValue;
		document.getElementById("txtGlEnrichId"+i).disabled = booleanValue;
		document.getElementById("txtValueDate"+i).disabled = booleanValue;
		$("#imgVisionGl"+i).removeAttr('onclick');
		$("#imgVisionGl"+i).css('cursor','default');
		$("#imgVisionGl"+i).css('display','none');
		$("#imgGlEnrichId"+i).removeAttr('onclick');
		$("#imgGlEnrichId"+i).css('cursor','default');
		$("#imgGlEnrichId"+i).css('display','none');
		$("#imgTransactionCode"+i).removeAttr('onclick');
		$("#imgTransactionCode"+i).css('cursor','default');
		$("#imgTransactionCode"+i).css('display','none');
		$("#imgCurrency"+i).removeAttr('onclick');
		$("#imgCurrency"+i).css('cursor','default');
		$("#imgCurrency"+i).css('display','none');
		$("#imgProcessOuc"+i).removeAttr('onclick');
		$("#imgProcessOuc"+i).css('cursor','default');
		$("#imgProcessOuc"+i).css('display','none');
	}
	
	if(booleanValue){
		$("#imgCustomerId").removeAttr('onclick');
		$("#imgCustomerId").css('cursor','default');
		$("#imgContractId").removeAttr('onclick');
		$("#imgContractId").css('cursor','default');
		$("#imgCountry").removeAttr('onclick');
		$("#imgCountry").css('cursor','default');
		$("#imgLeBook").removeAttr('onclick');
		$("#imgLeBook").css('cursor','default');
	}
}
function fnUpdateRestrication(){
	if(updateRestriction == "Y"){
		if(stringHasValue(updateRestCountry)){
			document.frmLeBookVariables.txtCountry.value = updateRestCountry;
			document.frmLeBookVariables.txtCountry.disabled = true;
			document.frmLeBookVariables.imgCountry.disabled = true;
			document.getElementById("imgCountry").style.cursor="";
		}
		if(stringHasValue(updateRestLeBook)){
			document.frmLeBookVariables.txtLeBook.value = updateRestLeBook;
			document.frmLeBookVariables.txtLeBook.disabled = true;
			document.frmLeBookVariables.imgLeBook.disabled = true;
			document.getElementById("imgLeBook").style.cursor="";
		}		
		if(stringHasValue(updateRestOucAttribute)){
			for( i=0;i <= intInitIndex; i++){
				document.getElementById("txtProcessOuc"+i).value = updateRestOucAttribute;
				document.getElementById("txtProcessOuc"+i).disabled = true;
				document.getElementById("imgProcessOuc"+i).disabled = true;
				document.getElementById("imgProcessOuc"+i).style.cursor="";
			}
		}		
	}
}
function fnSubmitPP(){
	var output=document.getElementById('lightcontent').innerHTML;
	sessionStorage.setItem("popup",output);
	disableKeyFields(false);
	document.frmFinDlyTransCount.txtMainPageTotalRows.value = 0;
	document.frmFinDlyTransCount.txtMainPageInternalStatus.value = 0;
	fnSubmitForm("queryFinDlyTransCount.html","frmFinDlyTransCount");
}
function fnCopy(){
	document.getElementById('idPreviousActionType').value = 'Copy';
	setDynaProfile(dynamicRowsSize, 'Copy',screenVerificationReqd,currentMaker, pAdd, pModify, pDelete, pInquiry, pVerification);
	disableKeyFields(false);
	fnUpdateRestrication();
	$("#divMakerVerifier > table").css('display','none');
 	$("#divMakerVerifier > hr").css('display','none');
}
var ajx_req1;
function fnQuery(){
	document.getElementById('lightcontentreview').style.display='none';
	document.getElementById('fadecontentreview').style.display='none';
	<%if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length()>0){%>
		sessionStorage.removeItem("popup");
		disableKeyFields(false);
		enableFormItems(false);
		document.frmFinDlyTransCount.txtChannel.value = document.getElementById('txtChannel0').value;
		document.frmFinDlyTransCount.txtBusinessDate.value = document.getElementById('txtBusinessDate0').value;
		document.frmFinDlyTransCount.txtTransactionCode.value = document.getElementById('txtTransactionCode0').value;
		document.frmFinDlyTransCount.txtSourceId.value = document.getElementById('txtSourceId0').value;
		document.frmFinDlyTransCount.txtCurrency.value = document.getElementById('txtCurrency0').value;
		document.frmFinDlyTransCount.txtTransCountDr.value = document.getElementById('txtTransCountDr0').value;
		document.frmFinDlyTransCount.txtTransCountCr.value = document.getElementById('txtTransCountCr0').value;
		document.frmFinDlyTransCount.txtTransFailure.value = document.getElementById('txtTransFailure0').value;
		document.frmFinDlyTransCount.txtTransVolumeDr.value = document.getElementById('txtTransVolumeDr0').value;
		document.frmFinDlyTransCount.txtTransVolumeCr.value = document.getElementById('txtTransVolumeCr0').value;
		document.frmFinDlyTransCount.txtProcessOuc.value = document.getElementById('txtProcessOuc0').value;
		document.frmFinDlyTransCount.txtOfficeAccount.value = document.getElementById('txtOfficeAccount0').value;
		document.frmFinDlyTransCount.txtVisionGl.value = document.getElementById('txtVisionGl0').value;
		document.frmFinDlyTransCount.txtGlEnrichId.value = document.getElementById('txtGlEnrichId0').value;
		document.frmFinDlyTransCount.txtValueDate.value = document.getElementById('txtValueDate0').value;
			$("#txtCsrfPreventionSalt").prop("disabled",false);
		fnSubmitForm("queryFinDlyTransCount.html","frmFinDlyTransCount");	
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
		var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
		queryString=queryString+'channel='+document.getElementById('txtChannel0').value;
		queryString=queryString+'&businessDate='+document.getElementById('txtBusinessDate0').value;
		queryString=queryString+'&transactionCode='+document.getElementById('txtTransactionCode0').value;
		queryString=queryString+'&sourceId='+document.getElementById('txtSourceId0').value;
		queryString=queryString+'&currency='+document.getElementById('txtCurrency0').value;
		queryString=queryString+'&transCountDr='+document.getElementById('txtTransCountDr0').value;
		queryString=queryString+'&transCountCr='+document.getElementById('txtTransCountCr0').value;
		queryString=queryString+'&transFailure='+document.getElementById('txtTransFailure0').value;
		queryString=queryString+'&transVolumeDr='+document.getElementById('txtTransVolumeDr0').value;
		queryString=queryString+'&transVolumeCr='+document.getElementById('txtTransVolumeCr0').value;
		queryString=queryString+'&processOuc='+document.getElementById('txtProcessOuc0').value;
		queryString=queryString+'&officeAccount='+document.getElementById('txtOfficeAccount0').value;
		queryString=queryString+'&visionGl='+document.getElementById('txtVisionGl0').value;
		queryString=queryString+'&glEnrichId='+document.getElementById('txtGlEnrichId0').value;
		queryString=queryString+'&valueDate='+document.getElementById('txtValueDate0').value;
		queryString=queryString+'&country='+document.getElementById('txtCountry').value;
		queryString=queryString+'&leBook='+document.getElementById('txtLeBook').value;
		queryString=queryString+'&contractId='+document.getElementById('txtContractId').value;
		queryString=queryString+'&customerId='+document.getElementById('txtCustomerId').value;
		queryString=queryString+'&csrfPreventionSalt='+saltToken;
		/* queryString = $("#frmTenorBuckets").serialize(); */
		document.getElementById('lightcontent').style.display='block';
		document.getElementById('fadecontent').style.display='block';		
	    if(ajx_req1){
		  	ajx_req1.abort();
	   	}
		 /*$('.slidingDiv').html('<img class="ajax-loader" src="images/loading.png"/>');*/
	     fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'queryPopupFinDlyTransCount.html?'+queryString,
		 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		 	  beforeSend: function (){
		 	  		document.getElementById('lightcontent').style.display='none';
					document.getElementById('fadecontent').style.display='none';	
           			 showProgressBar();
        	  }, complete: function (){
		          	hideProgressBar();
		        	document.getElementById('lightcontent').style.display='block';
					document.getElementById('fadecontent').style.display='block';		
       	  	  },success: function(output) {
			 	 if(output!="" && output!="0"){
				 	 sessionStorage.setItem("popup",output);
				 	 $('#lightcontent').html(output);
			      }else{
			 		  $('#lightcontent').html('<p style="padding:5px;color:red;">No Records Found.</p>');
			      }
	 			}
		  });
}
function fnClear(){
$("#txtCsrfPreventionSalt").prop("disabled",false);
	fnSubmitForm("clearFinDlyTransCount.html","frmFinDlyTransCount");
}
function createControls(intVal){
    for(intIndex = 0; intIndex < intVal; intIndex++){
       
        if(intIndex==0){
        	 addControls(intIndex);
        }else{
        	 var cls="row2";
             if(intIndex%2 ==0){
                 cls="row1";
             }
			$('#gridtableID > tbody').append('<tr id="'+intIndex+'" class="'+cls+'"><td align="center">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td></tr>');
        }
    }
}

function addControls(intIndex){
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
    var td11 = document.createElement('td');
    var td12 = document.createElement('td');
    var td13 = document.createElement('td');
    var td14 = document.createElement('td');
    var td15 = document.createElement('td');
    if(intIndex % 2==0)
		e1.className  = 'row1';
    else
    	e1.className  = 'row2';
    td1.align='left';
    td2.align='left';
    td3.align='left';
    td4.align='left';
    td5.align='left';
    td6.align='left';
    td7.align='left';
    td8.align='left';
    td9.align='left';
    td10.align='left';
    td11.align='left';
    td12.align='left';
    td13.align='left';
    td14.align='left';
    td15.align='left';
    
    td1.innerHTML= "<input class='x-form-text x-form-field' type='text' name='txtOfficeAccount"+ intIndex + "' id='txtOfficeAccount"+ intIndex + "' value='' style='width:95%;text-transform:uppercase;'  maxlength=20 onKeyup='return fnEnterAlphaNumber(event,this);' onkeypress='return fnEnterAlphaNumber(event,this);' onBlur='fnEnterOnlyAlpha(event, this);'>";
    
    strInnerHtml = strInnerHtml+"<input class='x-form-text x-form-field' type='text' name='txtVisionGl"+ intIndex + "' id='txtVisionGl"+ intIndex + "' value='' style='width:75%;text-transform:uppercase;'  maxlength=12 onkeyup='return fnEnterAlphaNumber(event, this);' onkeypress='return fnEnterAlphaNumber(event, this);' onBlur='fnEnterAlphaNumber(event, this);'>";
    strInnerHtml = strInnerHtml +"&nbsp;<img src='images/nav_screen_23.png' class='magimg' id='imgVisionGl"+intIndex+"' onClick=\"fnGlCodes('txtVisionGl"+ intIndex + "', '', 'txtCountry', 'txtLeBook', '<message:message code='visionGL'/>')\" style='cursor:pointer;' >";
    td2.innerHTML= strInnerHtml;
    
    strInnerHtml = "<input class='x-form-text x-form-field' type='text' name='txtGlEnrichId"+ intIndex + "' id='txtGlEnrichId"+ intIndex + "' value='' style='width:65%;text-transform:uppercase;' maxlength=4 onkeyup='return fnEnterAlphaNumber(event, this);' onkeypress='return fnEnterAlphaNumber(event, this);' onBlur='fnEnterAlphaNumber(event, this);'>";
    strInnerHtml = strInnerHtml +"&nbsp;<img src='images/nav_screen_23.png' class='magimg' id='imgGlEnrichId"+intIndex+"' onClick=\"fnGlEnrichId('txtGlEnrichId"+ intIndex + "', '', '<message:message code='glEnrichId'/>')\" style='cursor:pointer;' >";
    td3.innerHTML= strInnerHtml;
    
    strInnerHtml = " <select class='chosen-select'  style='width:100%' name='txtChannel"+ intIndex + "' id='txtChannel"+ intIndex + "' size=1>";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code="select" /></option>";
    <% for (int intidx = 0; intidx < arrListChannel.size(); intidx++){%>
    	<%AlphaSubTabVb alphaSubTabVb = (AlphaSubTabVb) arrListChannel.get(intidx);%>
	    	strInnerHtml = strInnerHtml + "<option value = '<%=alphaSubTabVb.getAlphaSubTab()%>' ><%=alphaSubTabVb.getDescription()%></option>";
     <%}%>
    strInnerHtml = strInnerHtml + " </select>";
	td4.innerHTML= strInnerHtml;

	td5.innerHTML= " <input class='businessDate' type='text' readonly='readonly' name='txtBusinessDate"+ intIndex + "' id='txtBusinessDate"+ intIndex + "' value='' style='width:95%'  maxlength=25>";

	td6.innerHTML= " <input class='valueDate' type='text' readonly='readonly' name='txtValueDate"+ intIndex + "' id='txtValueDate"+ intIndex + "' value='' style='width:95%' maxlength=25>";

    strInnerHtml = "<input class='x-form-text x-form-field' type='text' name='txtTransactionCode"+ intIndex + "' id='txtTransactionCode"+ intIndex + "' value='' style='width:75%;text-transform:uppercase;' maxlength=10 onkeyup='return fnEnterAlphaNumber(event, this);' onkeypress='return fnEnterAlphaNumber(event, this);' onBlur='fnEnterAlphaNumber(event, this);'>";
    strInnerHtml = strInnerHtml +"&nbsp;<img src='images/nav_screen_23.png' class='magimg' id='imgTransactionCode"+intIndex+"' onClick=\"fnTransCode('txtTransactionCode"+ intIndex + "', '', 'txtCountry', 'txtLeBook', '', '<message:message code='TransactionCode'/>')\" style='cursor:pointer;' >";
    td7.innerHTML= strInnerHtml;
    	
    strInnerHtml = " <select class='chosen-select'  style='width:100%' name='txtSourceId"+ intIndex + "' id='txtSourceId"+ intIndex + "' >";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code="select" /></option>";
    <% for (int intidx = 0; intidx < arrListSourceId.size(); intidx++){%>
    	<%NumSubTabVb frNumTab = (NumSubTabVb) arrListSourceId.get(intidx);%>
	    	strInnerHtml = strInnerHtml + "<option value = '<%=frNumTab.getNumSubTab()%>' ><%=frNumTab.getDescription()%></option>";
     <%}%>
    strInnerHtml = strInnerHtml + " </select>";
	td8.innerHTML= strInnerHtml;

	strInnerHtml = "<input class='x-form-text x-form-field' type='text' name='txtProcessOuc"+ intIndex + "' id='txtProcessOuc"+ intIndex + "' value='' style='width:75%;text-transform:uppercase;' maxlength=20 onkeyup='return fnEnterAlphaNumber(event, this);' onkeypress='return fnEnterAlphaNumber(event, this);' onBlur='fnEnterAlphaNumber(event, this);'>";
    strInnerHtml = strInnerHtml +"&nbsp;<img src='images/nav_screen_23.png' class='magimg' id='imgProcessOuc"+intIndex+"' onClick=\"fnVisionOuc('txtProcessOuc"+ intIndex + "', '', 'txtCountry', 'txtLeBook', '<message:message code='ProcessOuc'/>')\" style='cursor:pointer;' >";
    td9.innerHTML= strInnerHtml;

    strInnerHtml = "<input class='x-form-text x-form-field' type='text' name='txtCurrency"+ intIndex + "' id='txtCurrency"+ intIndex + "' value='' style='width:55%;text-transform:uppercase;' maxlength=3 onKeyup='return fnEnterOnlyAlpha(event,this);' onkeypress='return fnEnterOnlyAlpha(event,this);' onBlur='fnEnterOnlyAlpha(event, this);'>";
    strInnerHtml = strInnerHtml +"&nbsp;<img src='images/nav_screen_23.png' class='magimg' id='imgCurrency"+intIndex+"' onClick=\"fnCurrency('txtCurrency"+ intIndex + "', '', '<message:message code='currency'/>')\" style='cursor:pointer;' >";
    td10.innerHTML= strInnerHtml;    
    
    td11.innerHTML=  " <input class=' x-form-text x-form-field' type='text' name='txtTransVolumeCr"+ intIndex + "' id='txtTransVolumeCr"+ intIndex + "' value='' style='text-align:right;width:95.5%'  maxlength=24 onKeyPress='return blockNonNumbers(this, event, true, true);' onBlur='extractNumber(this,18,5,true);fnAddComma(this, 5);' onKeyUp='extractNumber(this,18,5,true);'>";
    
	td12.innerHTML=  " <input class=' x-form-text x-form-field' type='text' name='txtTransVolumeDr"+ intIndex + "' id='txtTransVolumeDr"+ intIndex + "' value='' style='text-align:right;width:95%'  maxlength=24 onKeyPress='return blockNonNumbers(this, event, true, true);' onBlur='extractNumber(this,18,5,true);fnAddComma(this, 5);' onKeyUp='extractNumber(this,18,5,true);'>";

	td13.innerHTML=  " <input class=' x-form-text x-form-field' type='text' name='txtTransCountCr"+ intIndex + "' id='txtTransCountCr"+ intIndex + "' value='' style='text-align:right;width:80%' maxlength=8 onkeypress='return blockNonNumbers(this, event, false, false);' onBlur='fnOnlyInt(event, this)'>";

	td14.innerHTML=  " <input class=' x-form-text x-form-field' type='text' name='txtTransCountDr"+ intIndex + "' id='txtTransCountDr"+ intIndex + "' value='' style='text-align:right;width:80%'  maxlength=8 onkeypress='return blockNonNumbers(this, event, false, false);' onBlur='fnOnlyInt(event, this)'>";

	td15.innerHTML=  " <input class=' x-form-text x-form-field' type='text' name='txtTransFailure"+ intIndex + "' id='txtTransFailure"+ intIndex + "' value='' style='text-align:right;width:88%'  maxlength=8 onkeypress='return blockNonNumbers(this, event, false, false);' onBlur='fnOnlyInt(event, this)'>";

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
	e1.appendChild(td11);
	e1.appendChild(td12);
	e1.appendChild(td13);
	e1.appendChild(td14);
	e1.appendChild(td15);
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
			$('#gridtableID > tbody > tr#'+intIndex+'').append(td11);
			$('#gridtableID > tbody > tr#'+intIndex+'').append(td12);
			$('#gridtableID > tbody > tr#'+intIndex+'').append(td13);
			$('#gridtableID > tbody > tr#'+intIndex+'').append(td14);
			$('#gridtableID > tbody > tr#'+intIndex+'').append(td15);
		}else{
			tableObj.getElementsByTagName('tbody')[0].appendChild(e1);
		}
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
	fnSubmitForm("queryFinDlyTransCount.html","frmFinDlyTransCount");
}
function enableFormItems(booleanValue){
	var limit = document.frmFinDlyTransCount.elements.length;
	for (i=0;i<limit;i++) {
		document.frmFinDlyTransCount.elements[i].disabled = booleanValue;
	}
}
function fnContractIdLocal(txtCustomerId, txtContractId, title){
	var query = "SELECT CUSTOMER_ID, ACCOUNT_NO, ACCOUNT_NAME AS DESCRIPTION FROM ACCOUNTS WHERE ACCOUNT_STATUS =0 ";
	var customerId = document.getElementById("txtCustomerId").value;
	var contractId = document.getElementById("txtContractId").value;
	var country = document.getElementById("txtCountry").value;
	var leBook = document.getElementById("txtLeBook").value;
	if(stringHasValue(leBook)){
		query =  query+" AND LE_BOOK = ___"+leBook+"--- ";
	} 
	if(stringHasValue(country)){
		query =  query+" AND COUNTRY = ___"+country+"--- "; 
	}	
	if(stringHasValue(customerId)){
		query =  query+" AND CUSTOMER_ID LIKE ___"+customerId+"---! ";
	}
	if(stringHasValue(contractId)){
		query =  query+" AND ACCOUNT_NO LIKE ___"+contractId+"---! ";
	}
	query = query + " ORDER BY ACCOUNT_NO";
	fnQueryString(txtCustomerId, txtContractId , '', "<message:message code='customerId'/>", "<message:message code='accountName'/>","<message:message code='accountNo'/>", title, query, 3,"ACCOUNT_NAME");		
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
		"sScrollX": "99%",
	    "sScrollXInner": "150%",
        "columns": [
                  { width: "8%" },
                  { width: "6%" },
                  { width: "3%" },
                  { width: "10%"},
                  { width: "5%" },
                  { width: "5%" },
                  { width: "6%" },
                  { width: "10%"},
                  { width: "6%" },
                  { width: "3%" },
                  { width: "8%" },
                  { width: "8%" },
                  { width: "7%" },
                  { width: "7%" },
                  { width: "7%" }
              ]
	     });
		if($('.dataTables_scrollBody').length>0){
	    	$('.dataTables_scrollBody').css('max-height',maxDataH + "px");
	    }
		$(window).resize( function () {
			table.fnAdjustColumnSizing(false);
			var t = setTimeout(function () { table.fnAdjustColumnSizing(false);}, 100);
        });
});

</script>
<form method="POST" name="frmFinDlyTransCount" id="frmFinDlyTransCount">
	<input type="hidden" name="MainPageInternalStatus" id="txtMainPageInternalStatus" value="<%=vObjMain.getInternalStatus() %>"/>
	<input type="hidden" name="MainPageCurrentPage" id="txtMainPageCurrentPage" value="<%=vObjMain.getCurrentPage() %>"/>
	<input type="hidden" name="MainPageTotalRows" id="txtMainPageTotalRows" value="<%=vObjMain.getTotalRows() %>"/>
	<input type="hidden" name="txtRecodCount" value="<%=intRecCount%>"/>
	<input type="hidden" name="isPagination" id="isPagination" value="false"/>
	<input type= "hidden" name="htxtoffset" value="<%=finDlyTransCountList.size()%>">
	<input type="hidden" name="channel" id="txtChannel" value="<%=vObjMain.getChannel()%>"/>
	<input type="hidden" name="businessDate" id="txtBusinessDate" value="<%=vObjMain.getBusinessDate()%>"/>
	<input type="hidden" name="transactionCode" id="txtTransactionCode" value="<%=vObjMain.getTransactionCode()%>"/>
	<input type="hidden" name="sourceId" id="txtSourceId" value="<%=vObjMain.getSourceId()%>"/>
	<input type="hidden" name="currency" id="txtCurrency" value="<%=vObjMain.getCurrency()%>"/>
	<input type="hidden" name="transCountDr" id="txtTransCountDr" value="<%=vObjMain.getTransCountDr()%>"/>
	<input type="hidden" name="transCountCr" id="txtTransCountCr" value="<%=vObjMain.getTransCountCr()%>"/>
	<input type="hidden" name="transFailure" id="txtTransFailure" value="<%=vObjMain.getTransFailure()%>"/>
	<input type="hidden" name="transVolumeDr" id="txtTransVolumeDr" value="<%=vObjMain.getTransVolumeDr()%>"/>
	<input type="hidden" name="transVolumeCr" id="txtTransVolumeCr" value="<%=vObjMain.getTransVolumeCr()%>"/>
	<input type="hidden" name="processOuc" id="txtProcessOuc" value="<%=vObjMain.getProcessOuc()%>"/>
	<input type="hidden" name="officeAccount" id="txtOfficeAccount" value="<%=vObjMain.getOfficeAccount()%>"/>
	<input type="hidden" name="visionGl" id="txtVisionGl" value="<%=vObjMain.getVisionGl()%>"/>
	<input type="hidden" name="glEnrichId" id="txtGlEnrichId" value="<%=vObjMain.getGlEnrichId()%>"/>
	<input type="hidden" name="valueDate" id="txtValueDate" value="<%=vObjMain.getValueDate()%>"/>
	<input type="hidden" name="csrfPreventionSalt" id="txtCsrfPreventionSalt" value="<c:out value='${csrfPreventionSalt}'/>"/>
	
	<input type="hidden" id="idPreviousActionType" name="previousActionType"/>	
	<table width="100%" cellspacing="0" cellpadding="0" border="0" id="tableID">
		<tr>
			<td><message:message code="country" />&nbsp;<span style="color:red;">*</span></td>
			<td> 
				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="country" style="width: 200px; text-transform: uppercase" 
				maxlength="2" id="txtCountry" value="<%=vObjMain.getCountry()%>" onkeyup="return fnEnterOnlyAlpha(event,this);" onkeypress="return fnEnterOnlyAlpha(event,this);" 
				onBlur="fnEnterOnlyAlpha(event, this);">
				<img src="images/nav_screen_23.png" class='magimg' style="cursor: pointer;" id='imgCountry' onclick="fnCountryLeBook('txtCountry', 'txtLeBook', '', '<message:message code='countryLEBook' />')"/>
			</td>
			<td><message:message code="leBook" />&nbsp;<span style="color:red;">*</span></td>
			<td>
				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="leBook" style="width: 200px;"
				maxlength="2" id="txtLeBook" value="<%=vObjMain.getLeBook()%>" onkeypress="return blockNonNumbers(this, event, false, false);" onKeyUp="blockNonNumbers(this, event, false, false);">
				<img src="images/nav_screen_23.png" class='magimg' style="cursor: pointer;" id='imgLeBook' onclick="fnCountryLeBook('txtCountry', 'txtLeBook', '', '<message:message code='countryLEBook' />')"/>
			</td>
		</tr>
		<tr>
			<td id="tdID"><message:message code="customerId" />&nbsp;<span style="color:red;">*</span></td>
			<td id="tdID">
				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="customerId" style="width: 200px;text-align: left;text-transform:uppercase;"
				maxlength="14" id="txtCustomerId" value="<%=vObjMain.getCustomerId()%>" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
				onBlur="fnEnterAlphaNumber(event, this);">
				<img src="images/nav_screen_23.png" class='magimg' id='imgCustomerId' onclick="fnContractIdLocal('txtCustomerId', 'txtContractId', '<message:message code='customerId' />')"/>
			</td>
			<td id="tdID"><message:message code="ContractId" />&nbsp;<span style="color:red;">*</span></td>
			<td id="tdID">
				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="contractId" style="width: 200px;text-align: left;text-transform:uppercase;"
				maxlength="20" id="txtContractId" value="<%=vObjMain.getContractId()%>" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
				onBlur="fnEnterAlphaNumber(event, this);">
				<img src="images/nav_screen_23.png" class='magimg' id='imgContractId' onclick="fnContractIdLocal('txtCustomerId', 'txtContractId', '<message:message code='ContractId' />')"/>
			</td>			
		</tr>	
	</table>
	   <table class="display" id="gridtableID">
            <thead>
                <tr>
				<th style="width:8%" class="ui-state-default" nowrap="nowrap"><message:message code="officeAccount"/>&nbsp;<font color="#FF0000">*</font></th>
				<th style="width:6%" class="ui-state-default" nowrap><message:message code="visionGL"/>&nbsp;<font color="#FF0000">*</font></th>
				<th style="width:3%" class="ui-state-default" nowrap="nowrap"><message:message code="glEnrichId"/>&nbsp;<font color="#FF0000">*</font></th>
				<th style="width:10%" class="ui-state-default" nowrap><message:message code="channel"/>&nbsp;<font color="#FF0000">*</font></th>
				<th style="width:5%" class="ui-state-default" nowrap="nowrap" style="white-space: nowrap;"><message:message code="businessDate"/>&nbsp;<font color="#FF0000">*</font></th>
				<th style="width:5%" class="ui-state-default" nowrap style="white-space: nowrap;"><message:message code="valueDate"/>&nbsp;<font color="#FF0000">*</font></th>
				<th style="width:6%" class="ui-state-default" nowrap><message:message code="TransactionCode"/>&nbsp;<font color="#FF0000">*</font></th>
		        <th style="width:10%" class="ui-state-default" nowrap><message:message code="sourceId" /></th>
		        <th style="width:6%" class="ui-state-default" nowrap><message:message code="ProcessOuc" />&nbsp;<font color="#FF0000">*</font></th>
		        <th style="width:3%" class="ui-state-default" nowrap><message:message code="currency" /></th>
		        <th style="width:8%" class="ui-state-default" nowrap><message:message code="transValumeCr" /></th>
		        <th style="width:8%" class="ui-state-default" nowrap><message:message code="transValumeDr" /></th>  
		        <th style="width:7%" class="ui-state-default" nowrap><message:message code="cr.Count" /></th>
		        <th style="width:7%" class="ui-state-default" nowrap><message:message code="dr.Count" /></th>
		        <th style="width:7%" class="ui-state-default" nowrap><message:message code="transFailure" /></th>
                </tr>
            </thead>
			<tbody></tbody>
		</table>
<script>
<%if (actionType.equalsIgnoreCase("Clear") == false && finDlyTransCountList.size() > 0 ){%>
	document.frmFinDlyTransCount.htxtoffset.value = <%=finDlyTransCountList.size()%>
	<%int intidx = 0;
	for(FinDlyTransCountVb finDlyTransCountVb : finDlyTransCountList){%>
		addControls(<%=intidx%>);
         document.getElementById("txtChannel"+<%=intidx%>).value="<%=finDlyTransCountVb.getChannel()%>";
         document.getElementById("txtBusinessDate"+<%=intidx%>).value="<%=finDlyTransCountVb.getBusinessDate()%>";
         document.getElementById("txtTransactionCode"+<%=intidx%>).value="<%=finDlyTransCountVb.getTransactionCode()%>";
         document.getElementById("txtSourceId"+<%=intidx%>).value="<%=finDlyTransCountVb.getSourceId()%>";
         document.getElementById("txtCurrency"+<%=intidx%>).value="<%=finDlyTransCountVb.getCurrency()%>";
         document.getElementById("txtTransCountDr"+<%=intidx%>).value="<%=finDlyTransCountVb.getTransCountDr()%>";
         document.getElementById("txtTransCountCr"+<%=intidx%>).value="<%=finDlyTransCountVb.getTransCountCr()%>";
         document.getElementById("txtTransFailure"+<%=intidx%>).value="<%=finDlyTransCountVb.getTransFailure()%>";
         document.getElementById("txtTransVolumeDr"+<%=intidx%>).value="<%=finDlyTransCountVb.getTransVolumeDr()%>";
         document.getElementById("txtTransVolumeCr"+<%=intidx%>).value="<%=finDlyTransCountVb.getTransVolumeCr()%>";
         document.getElementById("txtProcessOuc"+<%=intidx%>).value="<%=finDlyTransCountVb.getProcessOuc()%>";
         document.getElementById("txtOfficeAccount"+<%=intidx%>).value="<%=finDlyTransCountVb.getOfficeAccount()%>";
         document.getElementById("txtVisionGl"+<%=intidx%>).value="<%=finDlyTransCountVb.getVisionGl()%>";
         document.getElementById("txtGlEnrichId"+<%=intidx%>).value="<%=finDlyTransCountVb.getGlEnrichId()%>";
         document.getElementById("txtValueDate"+<%=intidx%>).value="<%=finDlyTransCountVb.getValueDate()%>";
	<%intidx++;
	}
	if(intRecCount < 20){
		for(intRecCount=intRecCount+1;intRecCount<21;intRecCount++){
		%>
		$('#gridtableID > tbody').append('<tr id="<%=intRecCount-1%>" <%if(intRecCount%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>><td align="center">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td></tr>');
	<%}}
}else {%>
	createControls(20);
<%}%>
document.getElementById('idPreviousActionType').value = actionType;
fnUpdateRestrication();
$(function() {
	var intCount = document.frmFinDlyTransCount.htxtoffset.value;
	for (intidx=0 ; intidx < intCount ; intidx++){
		$('.businessDate').datepick();
		$('.valueDate').datepick();
		table.fnAdjustColumnSizing(false);
		var t = setTimeout(function () { table.fnAdjustColumnSizing(false);}, 100);
	}		
});
</script>
<div width="100%" id="divMakerVerifier">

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
<% if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length() > 0){
	if("F".equalsIgnoreCase(strSeverity)){%>
		<script>
			actionType = '<%=vObjMain.getPreviousActionType()%>';
			showAlert("<message:message code='error' javaScriptEscape='true' />", "<%=strResult%>", 'error', '');
		</script>	
<%}else if("S".equalsIgnoreCase(strSeverity)){%>
		<script>
			document.frmFinDlyTransCount.txtMainPageTotalRows.value = 0;
			showAlert("<message:message code='success' javaScriptEscape='true' />", "<%=strResult%>", '', '');
			document.getElementById("divMakerVerifier").style.display='none';
		</script>
<%}}
if(vObjMain.getTotalRows() > 0 && "S".equalsIgnoreCase(strSeverity)){ %>
<script language="JavaScript">
	disableKeyFields(true);
</script>
<%}%>
</form>
	<div id="lightcontentreview" class="white_overlaycontentreview">
		<div class="wowwindow-controlbar">
			<div onclick="lightclosereview();" title="<message:message code="clickToClose"/>" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
			<span class="wowwindow-title"><message:message code="finDlyTransCount" />&nbsp;&nbsp; <message:message code='review' /></span>
		</div>
		<div class="slidingDivreview" style="display: block;background-color:#000;height:500px;width:560px;">
		</div>
	</div>
	<div id="fadecontentreview" class="black_overlaycontentreview"></div>
<div id="lightcontent" class="white_overlaycontent">
	<div class="wowwindow-controlbar">
		<div onclick="lightclose();" title="<message:message code="clickToClose"/>" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
		<div class="minimize" title="<message:message code="clickToMinimize"/>" style="margin-top:5px;cursor:pointer;" id="show_hide"></div>
		<span class="wowwindow-title"><message:message code="finDlyTransCount" />&nbsp;&nbsp; <message:message code="query" /></span>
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