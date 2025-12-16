<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@include file="taglib_includes.jsp" %>
<%@include file="MagnifierFunction.jsp"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
 <%@page import="com.vision.util.Constants"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.wb.MenuWb"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.vb.VisionLockingVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<script type="text/javascript" src="js/StringUtils.js"></script>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<%	/* JSP Variables Initialisation */
	int intRecCount        = 0;
	String strCategory        = "";
  	String actionType         = "Clear";
  	String strResult          = "";
  	String strSeverity        = "";
  	int Ctr                   = 0;
  	int Ctr2                  = 0;
  	int pageSize = 50;
  	HttpSession httpses       = request.getSession();
  	ArrayList<VisionLockingVb> leBookVariablesList     = null;
  	String strMakerName       = "";
	String strVerifierName    = "";
	NumSubTabVb vObjNumTab   = null;
	VisionLockingVb vObjMain = null;
	ExceptionCode exceptionCode = null;
	int queryPopupLength = -1;
	if(session.getAttribute("QueryPopupResult")!=null){
		String listResult =(String) session.getAttribute("QueryPopupResult");
		queryPopupLength = Integer.parseInt(listResult);
	}	
	if("Clear".equalsIgnoreCase(actionType)){
		leBookVariablesList = new ArrayList();
		vObjMain = new VisionLockingVb();
		leBookVariablesList.add(vObjMain);
	}
	if(request.getAttribute("QueryResults") != null){
		List queryList = (ArrayList)request.getAttribute("QueryResults");
		actionType = (String)queryList.get(0);
		exceptionCode = (ExceptionCode)queryList.get(1);
		vObjMain = (VisionLockingVb)exceptionCode.getOtherInfo();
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
		vObjMain = (VisionLockingVb)exceptionCode.getOtherInfo();
		actionType = exceptionCode.getActionType();
		leBookVariablesList = (ArrayList)exceptionCode.getResponse();
		intRecCount = leBookVariablesList.size();
	}
	String strLastMove     = "";
	int intDisplaySize     = 50;
	int intPreviousCount   = 0;
	int intNextCount       = 0;
	long totalRows = vObjMain.getTotalRows();
	int index = (vObjMain.getInternalStatus()==0 ? 1: vObjMain.getInternalStatus());
	int displayMessage = (((index - 1) * pageSize) + 1);
	long dispMsgTot = ((index * pageSize) > vObjMain.getTotalRows() ? vObjMain.getTotalRows() : (index * pageSize));
	long rowsCount = vObjMain.getTotalRows();
%>
<script type="text/javascript" src="js/jquery.dataTables.js"></script>
<script>
actionSeverity = '<%=strSeverity%>';
screenVerificationReqd = false;
actionType = '<%=actionType%>';
pAdd = 'N';
pVerify = 'N';
pDelete = 'N';
var ajx_req1;
dynamicRowsSize = '<%=leBookVariablesList.size()%>';
var intInitIndex = <%if(leBookVariablesList.size()<=0){%>0<%}else{%><%=leBookVariablesList.size() > intDisplaySize ? intDisplaySize : leBookVariablesList.size()-1 %><%}%>;
window.history.forward(-1);
function fnUpdateRestrication(){
	if(updateRestriction == "Y"){
		if(stringHasValue(updateRestCountry)){
			document.frmVisionLocking.txtCountry.value = updateRestCountry;
			document.frmVisionLocking.txtCountry.disabled = true;
			document.frmVisionLocking.imgCountry.disabled = true;
			document.getElementById("imgCountry").style.cursor="";
		}
		if(stringHasValue(updateRestLeBook)){
			document.frmVisionLocking.txtLeBook.value = updateRestLeBook;
			document.frmVisionLocking.txtLeBook.disabled = true;
			document.frmVisionLocking.imgLeBook.disabled = true;
			document.getElementById("imgLeBook").style.cursor="";
		}
	}
}
function disableKeyFields(booleanValue){
	for( i=0;i <= intInitIndex; i++){
		document.getElementById("txtCountry"+i).disabled = booleanValue;
		document.getElementById("txtLeBook"+i).disabled = booleanValue;
		$("#imgCountry"+i).removeAttr('onclick');
		$("#imgCountry"+i).css('cursor','default');
		$("#imgCountry"+i).css('display','none');	
		$("#imgLeBook"+i).removeAttr('onclick');
		$("#imgLeBook"+i).css('cursor','default');
		$("#imgLeBook"+i).css('display','none');
		document.getElementById("txtBuildModule"+i).disabled = booleanValue;
		$("#imgBuildModule"+i).removeAttr('onclick');
		$("#imgBuildModule"+i).css('cursor','default');
		$("#imgBuildModule"+i).css('display','none');
		document.getElementById("txtTableName"+i).disabled = booleanValue;
		$("#imgTableName"+i).removeAttr('onclick');
		$("#imgTableName"+i).css('cursor','default');	
		$("#imgTableName"+i).css('display','none');		
		document.getElementById("txtServiceName"+i).disabled = booleanValue;
		$("#imgServiceName"+i).removeAttr('onclick');
		$("#imgServiceName"+i).css('cursor','default');
		$("#imgServiceName"+i).css('display','none');
	}
}

function fnSubmitPP(){
	var output=document.getElementById('lightcontent').innerHTML;
	sessionStorage.setItem("popup",output);
	disableKeyFields(false);
	enableFormItems(false);
	document.frmVisionLocking.txtCountry.value = document.getElementById('txtCountry0').value;
	document.frmVisionLocking.txtBuildModule.value = document.getElementById('txtBuildModule0').value;
	document.frmVisionLocking.txtLeBook.value = document.getElementById('txtLeBook0').value;
	document.frmVisionLocking.txtTableName.value = document.getElementById('txtTableName0').value;
	document.frmVisionLocking.txtServiceName.value = document.getElementById('txtServiceName0').value;
	document.frmVisionLocking.lstLockStatus.value = document.getElementById('lstLockStatus0').value;	
	fnSubmitForm("queryVisionLocking.html","frmVisionLocking");
}

function fnQuery(){
	fnSubmitPP();
}
function fnClear(){
	fnSubmitForm("clearVisionLocking.html","frmVisionLocking");
}
function fnValidate(operation){
	var flag = false;
	var intCount = document.frmVisionLocking.htxtoffset.value;
	for (intidx=0 ; intidx < intCount ; intidx++){
		if(document.getElementById("chk"+intidx).checked){
			flag = true;
			if(!fnDoValidate(intidx)){return false;};
		}
	}
	if(flag == false){
		showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertatleastonerow' javaScriptEscape='true' />", 'error', '');		
		return false;
	}
	return true;
}
function fnDoValidate(intidx){
	if (document.getElementById('lstLockStatus'+ intidx).value == -1){
    	showAlert("<message:message code='lockStatus' javaScriptEscape='true' />", "<message:message code='alertLockStatus' javaScriptEscape='true' />", 'error', 'lstLockStatus'+ intidx);
    	return false;
    }    
	return true;
}
function fnModify(){
	if(fnValidate('Modify')){
		fnSubmitForm("modifyVisionLocking.html","frmVisionLocking");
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
function fnCountryLeBookLocal(txtCountry, txtLeBook, txtDescription, title){
	var query = "SELECT COUNTRY, LE_BOOK, LEB_DESCRIPTION FROM LE_BOOK WHERE LEB_STATUS = 0";
	var country = document.getElementById(txtCountry).value;
	var leBook = document.getElementById(txtLeBook).value;
	if(stringHasValue(leBook)){
		query =  query+" AND LE_BOOK LIKE ___"+leBook+"---! ";
	}
	if(country != null && stringHasValue(country)){
		query =  query+" AND COUNTRY LIKE ___"+country+"---! ";
	}
	query = query + " ORDER BY COUNTRY, LE_BOOK";
	width1 = 100;
	width3 = 360;
	fnQueryString(txtCountry, txtLeBook, txtDescription, "<message:message code='country'/>", "<message:message code='description'/>", "<message:message code='leBook'/>", title, query, 3);
}
function fnProgramLocal(txtBuild, txtBuildDescription, title){
	var build = document.getElementById(txtBuild).value;
	var query = "SELECT PROGRAM, PROGRAM_DESCRIPTION FROM PROGRAMS WHERE PROGRAM_STATUS = 0";
	if(stringHasValue(build)){
		query =  query+" AND PROGRAM LIKE ___"+build+"---! ";
	}
	query = query + " ORDER BY PROGRAM";
	width1 = 150;
	width3 = 310;
	fnQueryString(txtBuild, txtBuildDescription, '', "<message:message code='program'/>", "<message:message code='description'/>", '', title, query, 0);
}
function fnMenuLocal(txtMenuProgram, txtMenuProgramName,title){
	var menuProgram = document.getElementById(txtMenuProgram).value;
	var query = "SELECT MENU_PROGRAM, MENU_NAME FROM VISION_MENU WHERE MENU_STATUS = 0";
	if(stringHasValue(menuProgram)){
		query =  query+" AND MENU_PROGRAM LIKE ___"+menuProgram+"---!";
	}
	query = query + " ORDER BY MENU_PROGRAM";
	width1 = 150;
	width3 = 310;
	fnQueryStringLocal(txtMenuProgram, txtMenuProgramName, '', "<message:message code='menuProgram'/>", "<message:message code='menuName'/>", '', title, query, 0);
}
function fnQueryStringLocal(targetField1, targetField2, targetField3, header1, header3, header2, title, query, numberOfCol){
	queryString = '';
	queryString=queryString+'header1='+header1;
	if(stringHasValue(header2)){
		queryString=queryString+'&header2='+header2;
	}
	queryString=queryString+'&header3='+header3;
	if(parseInt(numberOfCol)>0){
		queryString=queryString+'&numberOfCols='+numberOfCol;
	}
	queryString=queryString+'&targetField1='+targetField1;
	queryString=queryString+'&targetFieldDesc='+targetField3;
	if(stringHasValue(targetField2)){
		queryString=queryString+'&targetField2='+targetField2;
	}
	queryString=queryString+'&makerName='+title;
	if(width1 != '')
		queryString=queryString+'&coumnOneWidth='+width1;

	if(width2 != '')
		queryString=queryString+'&coumnTowWidth='+width2;

	if(width3 != '')
		queryString=queryString+'&coumnThreeWidth='+width3;	

	queryString=queryString+'&query='+query;
	fnMagnifierContentLocal();
}
function fnMagnifierContentLocal(){
	var c=$('#lightcontent').attr('class');
	if(c=='white_overlaycontent ui-draggable'){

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
	if(ajx_req1){
		ajx_req1.abort();
	}
    	fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'MagnifierWindowLocalForm.html',
		type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		data: queryString,
        beforeSend: function (){
        	document.getElementById('lightcontentreview').style.display='none';
        	document.getElementById('fadecontentreview').style.display='none';
   		    showProgressBar();
	  	},complete: function (){
          	hideProgressBar();
          	 $('.slidingDiv1 > .display1').dataTable( {
 		 		"scrollY":"450px",
 		 		"scrollCollapse": false,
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
		 		$('#lightcontentreview').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/>.</p>');
	    	}
		}
	  });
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
    strInnerHtml = strInnerHtml +"<input class='x-form-text x-form-field' type='text' name='txtCountry"+ intIndex + "' id='txtCountry"+ intIndex + "' value='' style='width:62%;text-transform: uppercase' size=80 maxlength=2 onKeyup='return fnEnterOnlyAlpha(event,this);' onkeypress='return fnEnterOnlyAlpha(event,this);' onBlur='fnEnterOnlyAlpha(event, this);fnChangedRecord("+ intIndex +");'>";
    strInnerHtml = strInnerHtml +"&nbsp;<img src='images/nav_screen_23.png' class='magimg' id='imgCountry"+intIndex+"' onClick=\"fnCountryLeBookLocal('txtCountry"+ intIndex + "', 'txtLeBook"+ intIndex + "', '', '<message:message code='countryLEBook'/>')\" style='cursor:pointer;' >";
    td2.innerHTML= strInnerHtml;
    
    strInnerHtml = "<input class='x-form-text x-form-field' type='text' name='txtLeBook"+ intIndex + "' id='txtLeBook"+ intIndex + "' value='' style='width:62%' size=80 maxlength=2 onkeypress='return blockNonNumbers(this, event, false, false);' onBlur='fnEnterAlphaNumber(event, this);fnChangedRecord("+ intIndex +");'>";
    strInnerHtml = strInnerHtml +"&nbsp;<img src='images/nav_screen_23.png' class='magimg' id='imgLeBook"+intIndex+"' onClick=\"fnCountryLeBookLocal('txtCountry"+ intIndex + "', 'txtLeBook"+ intIndex + "', '', '<message:message code='countryLEBook'/>')\" style='cursor:pointer;' >";
    td3.innerHTML= strInnerHtml;

    strInnerHtml = "<input class='x-form-text x-form-field' type='text' name='txtBuildModule"+ intIndex + "' id='txtBuildModule"+ intIndex + "' value='' style='width:86%;text-transform: uppercase;' size=150 maxlength=20 onkeyup='return fnEnterAlphaNumber(event, this);' onkeypress='return fnEnterAlphaNumber(event, this);' onBlur='fnEnterAlphaNumber(event, this);fnChangedRecord("+ intIndex +");'>";
    strInnerHtml = strInnerHtml +"&nbsp;<img src='images/nav_screen_23.png' class='magimg' id='imgBuildModule"+intIndex+"' onClick=\"fnProgramLocal('txtBuildModule"+ intIndex + "', '', '<message:message code='buildModule'/>')\" style='cursor:pointer;' >";
    td4.innerHTML= strInnerHtml;

    strInnerHtml = "<input class='x-form-text x-form-field' type='text' name='txtServiceName"+ intIndex + "' id='txtServiceName"+ intIndex + "' value='' style='width:87%' size=200 maxlength=30 onBlur='fnChangedRecord("+ intIndex +");'>";
    strInnerHtml = strInnerHtml +"&nbsp;<img src='images/nav_screen_23.png' class='magimg' id='imgServiceName"+intIndex+"' onClick=\"fnMenuLocal('txtServiceName"+ intIndex + "', '', '<message:message code='serviceName'/>')\" style='cursor:pointer;' >";
    td5.innerHTML= strInnerHtml;

    strInnerHtml = "<input class='x-form-text x-form-field' type='text' name='txtTableName"+ intIndex + "' id='txtTableName"+ intIndex + "' value='' style='width:87%;text-transform: uppercase;' size=200 maxlength=30 onkeypress='return isValidTableName(event,this)' onBlur='isValidTableName(event,this);fnChangedRecord("+ intIndex +");'>";
    strInnerHtml = strInnerHtml +"&nbsp;<img src='images/nav_screen_23.png' class='magimg' id='imgTableName"+intIndex+"' onClick=\"fnTableName('txtTableName"+ intIndex + "', '', '<message:message code='tableName'/>')\" style='cursor:pointer;' >";
    td6.innerHTML= strInnerHtml;
    
    strInnerHtml = " <select class='chosen-select' style='width:100%' name='lstLockStatus"+ intIndex + "'  id='lstLockStatus"+ intIndex + "' onChange=\"fnChangedRecord('"+ intIndex +"',this);\" size=1>";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code='select' /></option>";
    strInnerHtml = strInnerHtml + " <option value='Y'><message:message code='yes' /></option>";
    strInnerHtml = strInnerHtml + " <option value='N'><message:message code='no' /></option>";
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
function isValidTableName(e,vfield){
	var key;
	var keychar;
	if (window.event)
		key = window.event.keyCode;
	else if (e)
		key = e.which;
	else
		return true;
	keychar = String.fromCharCode(key);
	keychar = keychar.toUpperCase();
	if ((key==null) || (key==0) || (key==8) || 
		(key==9) || (key==27) )
		return true;
	else if ((("ABCDEFGHIJKLMNOPQRSTUVWXYZ_").indexOf(keychar) > -1))
		return true;
	else
		return false;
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
	fnSubmitForm("queryVisionLocking.html","frmVisionLocking");
}

function enableFormItems(booleanValue){
	var limit = document.frmVisionLocking.elements.length;
	for (i=0;i<limit;i++) {
		document.frmVisionLocking.elements[i].disabled = booleanValue;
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
	
	var dataH=cenH - (tabH + pagH + mvH + disTabH+20); 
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
                  { width: "10%" },
                  { width: "20%" },
                  { width: "20%" },
                  { width: "20%" },
                  { width: "15%" }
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
<form method="POST" name="frmVisionLocking" id="frmVisionLocking">
	<input type="hidden" name="currentPage" id="txtCurrentPage" value="<%=vObjMain.getCurrentPage() %>"/>
	<input type="hidden" name="totalRows" id="txtTotalRows" value="<%=vObjMain.getTotalRows() %>"/>
	<input type="hidden" name="internalStatus" id="txtInternalStatus" value="<%=vObjMain.getInternalStatus() %>"/>
	<input type="hidden" name="txtRecodCount" value="<%=intRecCount%>"/>
	<input type="hidden" name="isPagination" id="isPagination" value="false"/>
	<input type= "hidden" name="htxtoffset" value="<%=leBookVariablesList.size()%>">
	<input type="hidden" name="country" id="txtCountry" value="<%=vObjMain.getCountry()%>"/>
	<input type="hidden" name="buildModule" id="txtBuildModule" value="<%=vObjMain.getBuildModule()%>"/>
	<input type="hidden" name="leBook" id="txtLeBook" value="<%=vObjMain.getLeBook()%>"/>
	<input type="hidden" name="tableName" id="txtTableName" value="<%=vObjMain.getTableName()%>"/>
	<input type="hidden" name="serviceName" id="txtServiceName" value="<%=vObjMain.getServiceName()%>"/>
	<input type="hidden" name="lockStatus" id="lstLockStatus" value="<%=vObjMain.getLockStatus()%>"/>
	<input type="hidden" id="idPreviousActionType" name="previousActionType"/>	
	   <table class="display" id="gridtableID">
            <thead>
                <tr>
                  	<th class="ui-state-default" nowrap><input class=checkbox type="checkbox" name="chkAll" id="chkAll" onClick="javascript:fnCheckAll('chkAll')"/></th>
					<th style="width:10%" class="ui-state-default" nowrap><message:message code="country"/>&nbsp;<font color="#FF0000">*</font></th>
			        <th style="width:10%" class="ui-state-default" nowrap><message:message code="leBook" />&nbsp;<font color="#FF0000">*</font></th>
			        <th style="width:20%" class="ui-state-default" nowrap><message:message code="buildModule" />&nbsp;<font color="#FF0000">*</font></th>
			        <th style="width:20%" class="ui-state-default" nowrap><message:message code="serviceName" />&nbsp;<font color="#FF0000">*</font></th>
			        <th style="width:20%" class="ui-state-default" nowrap><message:message code="tableName" />&nbsp;<font color="#FF0000">*</font></th>
			        <th style="width:15%" class="ui-state-default" nowrap><message:message code="lockStatus" /></th>  
	                </tr>
            </thead>
			<tbody></tbody>
		</table>
<script>
<%if (actionType.equalsIgnoreCase("Clear") == false && leBookVariablesList.size() > 0 ){
	int intidx = 0;
	for(VisionLockingVb buildControlsVb : leBookVariablesList){%>
			addControls(<%=intidx%>,false,false);
			document.getElementById("txtCountry"+<%=intidx%>).value = "<%=buildControlsVb.getCountry() %>";
			document.getElementById("txtBuildModule"+<%=intidx%>).value = "<%=buildControlsVb.getBuildModule() %>";
			document.getElementById("txtLeBook"+<%=intidx%>).value = "<%=buildControlsVb.getLeBook() %>";
			document.getElementById("txtServiceName"+<%=intidx%>).value = "<%=buildControlsVb.getServiceName() %>";
			document.getElementById("txtTableName"+<%=intidx%>).value = "<%=buildControlsVb.getTableName() %>";
			document.getElementById("lstLockStatus"+<%=intidx%>).value = "<%=buildControlsVb.getLockStatus()%>";
			document.getElementById("htxtdatabasestatus"+<%=intidx%>).value = "<%=buildControlsVb.getLockStatus()%>";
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
</script>
<div width="100%" id="divMakerVerifier">
	
<%if (intRecCount >= 1  && "S".equalsIgnoreCase(strSeverity)){%>
 	<hr id="hrcol">
 	<table style="font-family:Arial;font-weight:bold;" border="0" width="100%" cellspacing=0 >
   	<tr>
    	<td width="90%" style="visibility: visible;color:#000;" >&nbsp;&nbsp;
     	<message:message code="displayingRecords" /> <%=displayMessage%> <message:message code="to" /> <%=dispMsgTot%> <message:message code="of" /> <%=rowsCount%>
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
			document.frmVisionLocking.txtTotalRows.value = 0;
			showAlert("<message:message code='success' javaScriptEscape='true' />", "<%=strResult%>", '', '');
			enableFormItems(true);
			document.getElementById("divMakerVerifier").style.display='none';
		</script>
<%}}
if(vObjMain.getTotalRows() > 0 && "S".equalsIgnoreCase(strSeverity)){ %>
<script type="text/javascript">
	disableKeyFields(true);
</script>
<%}%>
<script type="text/javascript">
	document.getElementById('idPreviousActionType').value = actionType;
</script>
<script type="text/javascript">
	fnUpdateRestrication();    
</script>
	<div id="lightcontentreview" class="white_overlaycontentreview">
		<div class="wowwindow-controlbar">
			<div onclick="lightclosereview();" title="<message:message code="clickToClose"/>" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
			<span class="wowwindow-title"><message:message code="tableLocking" />&nbsp;&nbsp; <message:message code='review' /></span>
		</div>
		<div class="slidingDivreview" style="display: block;background-color:#000;height:500px;width:560px;">
		</div>
	</div>
	<div id="fadecontentreview" class="black_overlaycontentreview"></div>
<div id="lightcontent" class="white_overlaycontent">
	<div class="wowwindow-controlbar">
		<div onclick="lightclose();" title="<message:message code="clickToClose"/>" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
		<div id="show_hide" title="<message:message code="clickToMinimize"/>" style="margin-top:5px;cursor:pointer;" class="x-tool x-tool-toggle "></div>
		<span class="wowwindow-title"><message:message code="tableLocking" />&nbsp;&nbsp; <message:message code="query" /></span>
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