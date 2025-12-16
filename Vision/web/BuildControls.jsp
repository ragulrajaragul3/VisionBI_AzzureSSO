<%@page import="com.vision.util.CommonUtils"%>
<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@include file="taglib_includes.jsp" %>
<%@include file="MagnifierFunction.jsp"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
 <%@page import="com.vision.util.Constants"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.wb.MenuWb"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.vb.BuildControlsVb"%>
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
  	ArrayList<BuildControlsVb> leBookVariablesList     = null;
  	String strMakerName       = "";
	String strVerifierName    = "";
	NumSubTabVb vObjNumTab   = null;
	BuildControlsVb vObjMain = null;
	ExceptionCode exceptionCode = null;
	ArrayList<AlphaSubTabVb> arrListMenuStatus = null;
	ArrayList<AlphaSubTabVb> arrListRunIt = null;
	int queryPopupLength = -1;
	if(session.getAttribute("QueryPopupResult")!=null){
		String listResult =(String) session.getAttribute("QueryPopupResult");
		queryPopupLength = Integer.parseInt(listResult);
	}	
	if(httpses.getAttribute("pageLoadValues") != null){
		List list = (ArrayList)httpses.getAttribute("pageLoadValues");	
		if (list != null && list.size()>0){
			arrListMenuStatus = (ArrayList) list.get(0);
			arrListRunIt = (ArrayList) list.get(1);
		}
	}
	if("Clear".equalsIgnoreCase(actionType)){
		leBookVariablesList = new ArrayList();
		vObjMain = new BuildControlsVb();
		leBookVariablesList.add(vObjMain);
	}
	if(request.getAttribute("QueryResults") != null){
		List queryList = (ArrayList)request.getAttribute("QueryResults");
		actionType = (String)queryList.get(0);
		exceptionCode = (ExceptionCode)queryList.get(1);
		vObjMain = (BuildControlsVb)exceptionCode.getOtherInfo();
		if(exceptionCode.getErrorCode() == 1){
			strSeverity = "S";
			leBookVariablesList = (ArrayList)exceptionCode.getResponse(); 
		}else{
			strSeverity = "F";
			strResult = exceptionCode.getErrorMsg(); 
		}
		intRecCount = leBookVariablesList.size();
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
		vObjMain = (BuildControlsVb)exceptionCode.getOtherInfo();
		actionType = exceptionCode.getActionType();
		leBookVariablesList = (ArrayList)exceptionCode.getResponse();
		intRecCount = leBookVariablesList.size();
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
screenVerificationReqd = false;
actionType = '<%=actionType%>';
pAdd = 'N';
pVerify = 'N';
pDelete = 'N';
dynamicRowsSize = '<%=leBookVariablesList.size()%>';
var intInitIndex = <%if(leBookVariablesList.size()<=0){%>0<%}else{%><%=leBookVariablesList.size() > intDisplaySize ? intDisplaySize : leBookVariablesList.size()-1 %><%}%>;
window.history.forward(-1);
function fnUpdateRestrication(){
	if(updateRestriction == "Y"){
		if(stringHasValue(updateRestCountry)){
			document.frmBuildControls.txtCountry.value = updateRestCountry;
			document.frmBuildControls.txtCountry.disabled = true;
			document.frmBuildControls.imgCountry.disabled = true;
			document.getElementById("imgCountry").style.cursor="";
		}
		if(stringHasValue(updateRestLeBook)){
			document.frmBuildControls.txtLeBook.value = updateRestLeBook;
			document.frmBuildControls.txtLeBook.disabled = true;
			document.frmBuildControls.imgLeBook.disabled = true;
			document.getElementById("imgLeBook").style.cursor="";
		}
	}
}
function disableKeyFields(booleanValue){
	document.frmBuildControls.txtCountry.disabled = booleanValue;
	document.frmBuildControls.txtLeBook.disabled = booleanValue;
	$("#imgCountry").removeAttr('onclick');
	$("#imgCountry").css('cursor','default');	
	$("#imgLeBook").removeAttr('onclick');
	$("#imgLeBook").css('cursor','default');
	for(i=0;i <= intInitIndex; i++){
		document.getElementById("txtBuild"+i).disabled = booleanValue;
		$("#imgBuild"+i).removeAttr('onclick');
		$("#imgBuild"+i).css('cursor','default');
		$("#imgBuild"+i).css('display','none');
		document.getElementById("txtBuildModule"+i).disabled = booleanValue;
		document.getElementById("txtSubBuildNumber"+i).disabled = booleanValue;
		document.getElementById("txtBuildSequence"+i).disabled = booleanValue;
	}
}
function fnSubmitPP(){
	var output=document.getElementById('lightcontent').innerHTML;
	sessionStorage.setItem("popup",output);
	disableKeyFields(false);
	enableFormItems(false);
	document.frmBuildControls.txtTotalRows.value = 0;
	document.frmBuildControls.txtInternalStatus.value = 0;
	fnSubmitForm("queryBuildControls.html","frmBuildControls");
}
var ajx_req1;
function fnQuery(){
	$("#txtCsrfPreventionSalt").prop("disabled",false);
	<%if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length()>0){%>
		sessionStorage.removeItem("popup");
		disableKeyFields(false);
		enableFormItems(false);
		document.frmBuildControls.txtBuild.value = document.getElementById('txtBuild0').value;
		document.frmBuildControls.txtBuildModule.value = document.getElementById('txtBuildModule0').value;
		document.frmBuildControls.txtSubBuildNumber.value = document.getElementById('txtSubBuildNumber0').value;
		document.frmBuildControls.txtBuildSequence.value = document.getElementById('txtBuildSequence0').value;
		document.frmBuildControls.lstRunIt.value = document.getElementById('lstRunIt0').value;
		document.frmBuildControls.lstBuildControlStatus.value = document.getElementById('lstBuildControlStatus0').value;
		fnSubmitForm("queryBuildControls.html","frmBuildControls");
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
	document.frmBuildControls.txtBuild.value = document.getElementById('txtBuild0').value;
	document.frmBuildControls.txtBuildModule.value = document.getElementById('txtBuildModule0').value;
	document.frmBuildControls.txtSubBuildNumber.value = document.getElementById('txtSubBuildNumber0').value;
	document.frmBuildControls.txtBuildSequence.value = document.getElementById('txtBuildSequence0').value;
	document.frmBuildControls.lstRunIt.value = document.getElementById('lstRunIt0').value;
	document.frmBuildControls.lstBuildControlStatus.value = document.getElementById('lstBuildControlStatus0').value;
	queryString = $("#frmBuildControls").serialize();
    if(ajx_req1){
	  	ajx_req1.abort();
   	}
    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'queryPopupBuildControls.html?'+queryString,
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
	fnSubmitForm("clearBuildControls.html","frmBuildControls");
}
function fnValidate(operation){
	if(!stringHasValue(document.getElementById('txtCountry').value)){
		showAlert("<message:message code='country' javaScriptEscape='true' />", "<message:message code='alertPleaseEnterValueForCountry' javaScriptEscape='true' />", 'error', 'txtCountry');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtLeBook').value)){
		showAlert("<message:message code='leBook' javaScriptEscape='true' />", "<message:message code='alertPleaseEnterValueForLEBook' javaScriptEscape='true' />", 'error', 'txtCountry');		
		return false;
	}
	var flag = false;
	var intCount = document.frmBuildControls.htxtoffset.value;
	for (intidx=0 ; intidx < intCount ; intidx++){
		if(document.getElementById("chk"+intidx).checked){
			flag = true;
			if(!fnDoValidate(intidx)){return false;};
			//if(!fnValidateDynamicScreens(operation, pVerification,  currentMaker, 'lstBuildControlStatus'+ intidx, "lstRecordIndicator"+ intidx, "htxtdatabasestatus"+ intidx, "txtMaker"+ intidx)){return false;};
		}
	}
	if(flag == false){
		showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertatleastonerow' javaScriptEscape='true' />", 'error', '');		
		return false;
	}
	return true;
}
function fnDoValidate(intidx){
	if (document.getElementById('lstRunIt'+ intidx).value == -1){
    	showAlert("<message:message code='runIt' javaScriptEscape='true' />", "<message:message code='alertRunIt' javaScriptEscape='true' />", 'error', 'lstRunIt'+ intidx);
    	return false;
    }
	if (document.getElementById('lstBuildControlStatus'+ intidx).value == -1){
    	showAlert("<message:message code='status' javaScriptEscape='true' />", "<message:message code='alertStatus' javaScriptEscape='true' />", 'error', 'lstBuildControlStatus'+ intidx);
    	return false;
    }    
	return true;
}
function fnModify(){
	if(fnValidate('Modify')){
		fnSubmitForm("modifyBuildControls.html","frmBuildControls");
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
			$('#gridtableID > tbody').append('<tr id="'+intIndex+'" class="'+cls+'"><td align="center">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td></tr>');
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
    td1.innerHTML="<input class=checkbox type=checkbox name='chk" + intIndex + "' id='chk" + intIndex + "' >";     
    strInnerHtml = strInnerHtml +"<input class='x-form-text x-form-field' type='text' name='txtBuild"+ intIndex + "' id='txtBuild"+ intIndex + "' value='' style='width:80%;text-transform: uppercase' size=150 maxlength=20 onkeyup='return fnEnterAlphaNumber(event, this);' onkeypress='return fnEnterAlphaNumber(event, this);' onBlur='fnEnterAlphaNumber(event, this);fnChangedRecord("+ intIndex +");'>";
    strInnerHtml = strInnerHtml +"&nbsp;<img src='images/nav_screen_23.png' class='magimg' id='imgBuild"+intIndex+"' onClick=\"fnProgram('txtBuild"+ intIndex + "', '', '<message:message code='program'/>')\" style='cursor:pointer;display:none;' >";
    td2.innerHTML= strInnerHtml;
    
    td3.innerHTML= " <input class='x-form-text x-form-	field' type='text' name='txtBuildModule"+ intIndex + "' id='txtBuildModule"+ intIndex + "' value='' style='width:96.6%;text-transform: uppercase' size=150 maxlength=20 onkeyup='return fnEnterAlphaNumber(event, this);' onkeypress='return fnEnterAlphaNumber(event, this);' onBlur='fnEnterAlphaNumber(event, this);fnChangedRecord("+ intIndex +");'>";

    td4.innerHTML= " <input class='x-form-text x-form-field' type='text' name='txtSubBuildNumber"+ intIndex + "' id='txtSubBuildNumber"+ intIndex + "' value='' style='width:91%; text-align:right;' size=80 maxlength=6 onkeypress='return blockNonNumbers(this, event, false, false);' onBlur='fnOnlyInt(event, this);fnChangedRecord("+ intIndex +");'>";

    td5.innerHTML= " <input class='x-form-text x-form-field' type='text' name='txtBuildSequence"+ intIndex + "' id='txtBuildSequence"+ intIndex + "' value='' style='width:92%; text-align:right;' size=120 maxlength=12 onkeypress='return blockNonNumbers(this, event, false, false);' onBlur='fnOnlyInt(event, this);fnChangedRecord("+ intIndex +");'>";

    strInnerHtml = "<select class='chosen-select' style='width:100%' name='lstRunIt"+ intIndex + "'  id='lstRunIt"+ intIndex + "' onChange=\"fnChangedRecord('"+ intIndex +"',this);\" size=1>";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code="select" /></option>";
    <% for (int intidx = 0; intidx < arrListRunIt.size(); intidx++){%>
    	<%AlphaSubTabVb alphaSubTabVb = (AlphaSubTabVb) arrListRunIt.get(intidx);%>
	    	strInnerHtml = strInnerHtml + "<option value = '<%=alphaSubTabVb.getAlphaSubTab()%>' ><%=alphaSubTabVb.getDescription()%></option>";
     <%}%>
    strInnerHtml = strInnerHtml + " </select>";
    td6.innerHTML= strInnerHtml;
    
    strInnerHtml = "<select  class='chosen-select' style='width:100%' name='lstBuildControlStatus"+ intIndex + "'  id='lstBuildControlStatus"+ intIndex + "' onChange=\"fnChangedRecord('"+ intIndex +"',this);\" size=1>";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code="select" /></option>";
    <% for (int intidx = 0; intidx < arrListMenuStatus.size(); intidx++){%>
    	<%AlphaSubTabVb alphaSubTabVb = (AlphaSubTabVb) arrListMenuStatus.get(intidx);%>
	    	strInnerHtml = strInnerHtml + "<option value = '<%=alphaSubTabVb.getAlphaSubTab()%>' ><%=alphaSubTabVb.getDescription()%></option>";
     <%}%>
    strInnerHtml = strInnerHtml + " </select>";
    strInnerHtml = strInnerHtml + " <input type='hidden' name='htxtdatabasestatus" + intIndex + "' id='htxtdatabasestatus" + intIndex + "' value='0' >";
    strInnerHtml = strInnerHtml + " <input type='hidden' name='htxtdatabaserecodindicator" + intIndex + "' id='htxtdatabaserecodindicator" + intIndex + "' value='-1' >";
    strInnerHtml = strInnerHtml + " <input type='hidden' name='htxtDateLastModified" + intIndex + "' id='htxtDateLastModified" + intIndex + "' value='' >";
    strInnerHtml = strInnerHtml + " <input type='hidden' name='htxtDateCreated" + intIndex + "' id='htxtDateCreated" + intIndex + "' value='' >";
	strInnerHtml = strInnerHtml + " <input type='hidden' name='htxtaddflag" + intIndex + "' id='htxtaddflag" + intIndex + "' value='-1' >";    
    td7.innerHTML= strInnerHtml;
    e1.appendChild(td1);
	e1.appendChild(td2);
	e1.appendChild(td3);
	e1.appendChild(td4);
	e1.appendChild(td5);
	e1.appendChild(td6);
	e1.appendChild(td7);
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
		}else{
			tableObj.getElementsByTagName('tbody')[0].appendChild(e1);
		}
	}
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
	var index = parseInt(document.getElementById("txtInternalStatus").value);
	if(index == 0)
		index = index + 1;
	index +=d;
	refreshDataProvider1(index);	
}
function refreshDataProvider1(start){
	disableKeyFields(false);
	document.getElementById("isPagination").value = "true";
	document.getElementById("txtCurrentPage").value = start;
	document.getElementById("txtInternalStatus").value = start;
	fnSubmitForm("queryBuildControls.html","frmBuildControls");
}
function enableFormItems(booleanValue){
	var limit = document.frmBuildControls.elements.length;
	for (i=0;i<limit;i++) {
		document.frmBuildControls.elements[i].disabled = booleanValue;
	}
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
                  { width: "4%" },
                  { width: "20%" },
                  { width: "20%" },
                  { width: "10%" },
                  { width: "10%" },
                  { width: "12%" },
                  { width: "25%" }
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
<form method="POST" name="frmBuildControls" id="frmBuildControls">
	<input type="hidden" name="currentPage" id="txtCurrentPage" value="<%=vObjMain.getCurrentPage() %>"/>
	<input type="hidden" name="totalRows" id="txtTotalRows" value="<%=vObjMain.getTotalRows() %>"/>
	<input type="hidden" name="internalStatus" id="txtInternalStatus" value="<%=vObjMain.getInternalStatus() %>"/>
	<input type="hidden" name="txtRecodCount" value="<%=intRecCount%>"/>
	<input type="hidden" name="isPagination" id="isPagination" value="false"/>
	<input type= "hidden" name="htxtoffset" value="<%=leBookVariablesList.size()%>">
	<input type="hidden" name="build" id="txtBuild" value="<%=vObjMain.getBuild()%>"/>
	<input type="hidden" name="buildModule" id="txtBuildModule" value="<%=vObjMain.getBuildModule()%>"/>
	<input type="hidden" name="subBuildNumber" id="txtSubBuildNumber" value="<%=vObjMain.getSubBuildNumber()%>"/>
	<input type="hidden" name="bcSequence" id="txtBuildSequence" value="<%=vObjMain.getBcSequence()%>"/>
	<input type="hidden" name="runIt" id="lstRunIt" value="<%=vObjMain.getRunIt()%>"/>
	<input type="hidden" name="buildControlsStatus" id="lstBuildControlStatus" value="<%=vObjMain.getBuildControlsStatus()%>"/>
	
	<input type="hidden" id="idPreviousActionType" name="previousActionType"/>	
	<input type="hidden" name="csrfPreventionSalt" id="txtCsrfPreventionSalt" value="<c:out value='${csrfPreventionSalt}'/>"/>
	<table width="50%" cellspacing="0" cellpadding="0" border="0" id="tableID">
		<tr>
			<td><message:message code="country" />&nbsp;<font color="#FF0000">*</font></td>
			<td> 
				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="country" style="width: 50px; text-transform: uppercase" 
				maxlength="2" id="txtCountry" value="<%=vObjMain.getCountry()%>" onkeyup="return fnEnterOnlyAlpha(event,this);" onkeypress="return fnEnterOnlyAlpha(event,this);" 
				onBlur="fnEnterOnlyAlpha(event, this);">
				<img src="images/nav_screen_23.png" class='magimg' id='imgCountry' onclick="fnCountryLeBook('txtCountry', 'txtLeBook', '', '<message:message code='countryLEBook' />')"/>
			</td>
			<td><message:message code="leBook" />&nbsp;<font color="#FF0000">*</font></td>
			<td>
				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="leBook" style="width: 50px;"
				maxlength="2" id="txtLeBook" value="<%=vObjMain.getLeBook()%>" onkeypress="return blockNonNumbers(this, event, false, false);" onKeyUp="blockNonNumbers(this, event, false, false);">
				<img src="images/nav_screen_23.png" class='magimg' id='imgLeBook' onclick="fnCountryLeBook('txtCountry', 'txtLeBook', '', '<message:message code='countryLEBook' />')"/>
			</td>
		</tr>
	</table>
	   <table class="display" id="gridtableID">
            <thead>
                <tr>
               		<th class="ui-state-default" nowrap><input class=checkbox type="checkbox" name="chkAll" id="chkAll" onClick="javascript:fnCheckAll('chkAll')"/></th>
					<th style="width:20%" class="ui-state-default" nowrap><message:message code="build"/>&nbsp;<font color="#FF0000">*</font></th>
			        <th style="width:20%" class="ui-state-default" nowrap><message:message code="buildModule" /></th>
			        <th style="width:10%" class="ui-state-default" nowrap><message:message code="subBuildNo" />&nbsp;<font color="#FF0000">*</font></th>
			        <th style="width:10%" class="ui-state-default" nowrap><message:message code="sequence" />&nbsp;<font color="#FF0000">*</font></th>
			        <th style="width:12%" class="ui-state-default" nowrap><message:message code="runIt" /></th>
			        <th style="width:25%" class="ui-state-default" nowrap><message:message code="status" /></th>  
	                </tr>
            </thead>
			<tbody></tbody>
		</table>
<script>
<%if (actionType.equalsIgnoreCase("Clear") == false && leBookVariablesList.size() > 0 ){
	int intidx = 0;
	for(BuildControlsVb buildControlsVb : leBookVariablesList){%>
			addControls(<%=intidx%>,false,false);
			document.getElementById("txtBuild"+<%=intidx%>).value = "<%=buildControlsVb.getBuild() %>";
			document.getElementById("txtBuildModule"+<%=intidx%>).value = "<%=buildControlsVb.getBuildModule() %>";
			document.getElementById("txtSubBuildNumber"+<%=intidx%>).value = "<%=buildControlsVb.getSubBuildNumber() %>";
			document.getElementById("lstRunIt"+<%=intidx%>).value = "<%=buildControlsVb.getRunIt() %>";
			document.getElementById("txtBuildSequence"+<%=intidx%>).value = "<%=buildControlsVb.getBcSequence() %>";
			document.getElementById("lstBuildControlStatus"+<%=intidx%>).value = "<%=buildControlsVb.getBuildControlsStatus()%>";
			document.getElementById("htxtdatabasestatus"+<%=intidx%>).value = "<%=buildControlsVb.getBuildControlsStatus()%>";
     		document.getElementById("htxtdatabaserecodindicator" + <%=intidx%>).value="<%=buildControlsVb.getRecordIndicator()%>";
     		document.getElementById("htxtDateLastModified"+<%=intidx%>).value = "<%=buildControlsVb.getDateLastModified()%>";
     		document.getElementById("htxtDateCreated"+<%=intidx%>).value = "<%=buildControlsVb.getDateCreation()%>";
	<%intidx++;
	}
	if(intRecCount < 20){
		for(intRecCount=intRecCount+1;intRecCount<21;intRecCount++){
		%>
		$('#gridtableID > tbody').append('<tr id="<%=intRecCount-1%>" <%if(intRecCount%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>><td align="center">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td></tr>');
	<%}}
}else {%>
	createControls(20, addProfile);
<%}%>
document.getElementById('idPreviousActionType').value = actionType;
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


<% if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length() > 0){
	if("F".equalsIgnoreCase(strSeverity)){%>
		<script>
			actionType = '<%=vObjMain.getPreviousActionType()%>';
			showAlert("<message:message code='error' javaScriptEscape='true' />", "<%=strResult%>", 'error', '');
		</script>	
<%}else if("S".equalsIgnoreCase(strSeverity)){%>
		<script>
			document.frmBuildControls.txtTotalRows.value = 0;
			showAlert("<message:message code='success' javaScriptEscape='true' />", "<%=strResult%>", '', '');
			enableFormItems(true);
			document.getElementById("divMakerVerifier").style.display='none';
		</script>
<%}}
if(vObjMain.getTotalRows() > 0 && "S".equalsIgnoreCase(strSeverity)){ %>
<script type="text/javascript">
	disableKeyFields(true);
</script>
<%} 

if(vObjMain.getTotalRows() == 12){%>
<script type="text/javascript">
var listSize = document.frmBuildControls.htxtoffset.value;
for (intidx=0 ; intidx < listSize; intidx++){
	/* changeAddImage(intidx); */
}
</script>		
<%}%>
<script type="text/javascript">
	$(function() {
		var intCount = document.frmBuildControls.htxtoffset.value;
		for (intidx=0 ; intidx < intCount ; intidx++){
			$('.businessDate').datepick();
		}		
    });
fnUpdateRestrication();    
</script>
	<div id="lightcontentreview" class="white_overlaycontentreview">
		<div class="wowwindow-controlbar">
			<div onclick="lightclosereview();" title="<message:message code="clickToClose"/>" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
			<span class="wowwindow-title"><message:message code="leBookVariables" />&nbsp;&nbsp; <message:message code='review' /></span>
		</div>
		<div class="slidingDivreview" style="display: block;background-color:#000;height:500px;width:560px;">
		</div>
	</div>
	<div id="fadecontentreview" class="black_overlaycontentreview"></div>
<div id="lightcontent" class="white_overlaycontent">
	<div class="wowwindow-controlbar">
		<div onclick="lightclose();" title="<message:message code="clickToClose"/>" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
		<div class="minimize" title="<message:message code="clickToMinimize"/>" style="margin-top:5px;cursor:pointer;" id="show_hide"></div>
		<span class="wowwindow-title"><message:message code="leBookVariables" />&nbsp;&nbsp; <message:message code="query" /></span>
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
  </div>
</form>