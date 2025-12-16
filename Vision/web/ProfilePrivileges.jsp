<%@page import="com.vision.util.CommonUtils"%>
<%@ page language="java" pageEncoding="utf-8" contentType="text/html;charset=utf-8" %>
<%@include file="taglib_includes.jsp" %>
<%@page import="com.vision.util.Constants"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.wb.ProfilePrivilegesWb"%>
<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.vb.ProfileData"%>
<%@include file="StringUtils.jsp"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<%@include file="MagnifierFunction.jsp"%>
<%	
	/* JSP Variables Initialisation */
	String strCategory        = "";
  	String actionType         = "Clear";
  	String strResult          = "";
  	String strSeverity        = "";
  	String strOpenedPopup     = "false";
  	String strProfile[]       = null;
  	String strProfileSetting  = "";
  	String strArrFlag[] = null;
  	int intRecCount           = 0;
  	int intMaker              = 0;
  	int pageSize = 20;
  	int Ctr                   = 0;
  	int Ctr2                  = 0;
  	int recMode               = -1;
  	HttpSession httpses       = request.getSession();
  	ArrayList arrListAlphaNum = null;
  	ArrayList arrListMain     = null;
  	String strMakerName       = "";
	String strVerifierName    = "";
	NumSubTabVb vObjNumTab   = null;
	AlphaSubTabVb vObjAlphaTab = null;
	ProfileData vObjMain = null;
	ExceptionCode exceptionCode = null;
	ArrayList arrListUserGroup = null;
	ArrayList arrListUserProfile = null;
	ArrayList arrListMenuGroup = null;
	ArrayList arrListProfileStatus = null;
	ArrayList arrListRecordIndicator = null;
	ArrayList arrListRecMode = null;
	//ProfilePrivilegesWb profilePrivilegesWb = (ProfilePrivilegesWb)SpringBeanFinder.lookUp("profilePrivilegesWb");
	int queryPopupLength = -1;
	if(session.getAttribute("QueryPopupResult")!=null){
		String listResult =(String) session.getAttribute("QueryPopupResult");
		queryPopupLength = Integer.parseInt(listResult);
	}	
	if(httpses.getAttribute("pageLoadValues") != null){
		List list = (ArrayList)httpses.getAttribute("pageLoadValues");
		if (list != null && list.size()>0){
			arrListProfileStatus = (ArrayList) list.get(0);
			arrListRecordIndicator = (ArrayList) list.get(1);
			arrListMenuGroup = (ArrayList) list.get(2);
			arrListUserGroup = (ArrayList) list.get(3);
			arrListUserProfile = (ArrayList) list.get(4);
		}		
	}
	if("Clear".equalsIgnoreCase(actionType)){
		arrListMain = new ArrayList();
		vObjMain = new ProfileData();
		arrListMain.add(vObjMain);
	}
	if(request.getAttribute("QueryResults") != null){
		List queryList = (ArrayList)request.getAttribute("QueryResults");
		actionType = (String)queryList.get(0);
		exceptionCode = (ExceptionCode)queryList.get(1);
		vObjMain = (ProfileData)exceptionCode.getOtherInfo();
		if(exceptionCode.getErrorCode() == 1){
			arrListMain = (ArrayList)exceptionCode.getResponse(); 
		}else{
			strSeverity = "F";
			strResult = exceptionCode.getErrorMsg(); 
		}
		intRecCount = arrListMain.size();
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
		vObjMain = (ProfileData)exceptionCode.getOtherInfo();
		actionType = exceptionCode.getActionType();
		arrListMain = (ArrayList)exceptionCode.getResponse();
		intRecCount = arrListMain.size();
	}	
	String strLastMove     = "";
	int intDisplaySize     = Constants.PAGE_DISPLAY_SIZE;
	int intPreviousCount   = 0;
	int intNextCount       = 0;
	long totalRows = vObjMain.getTotalRows();
	int index = (vObjMain.getCurrentPage()==0 ? 1: vObjMain.getCurrentPage());
	ResourceBundle rsb = CommonUtils.getResourceManger();
 	String displayMessage = (((index-1) * pageSize) +1)+"    "+ CommonUtils.getErrorMsg("to ",rsb) +"    "+ ((index * pageSize) > vObjMain.getTotalRows() ? vObjMain.getTotalRows() : (index * pageSize)) +"    "+ CommonUtils.getErrorMsg("of ",rsb) +"    "+ vObjMain.getTotalRows();
%>
<script type="text/javascript" src="js/jquery.dataTables.js"></script>
<script>
screenVerificationReqd = '<%=vObjMain.isVerificationRequired()%>';
actionType = '<%=actionType%>';
dynamicRowsSize = '<%=arrListMain.size()%>';
var windows = [];
var intInitIndex = <%if(arrListMain.size()<=0){%>0<%}else{%><%=arrListMain.size() > intDisplaySize ? intDisplaySize : arrListMain.size()-1 %><%}%>;
window.history.forward(-1);
function disableKeyFields(disableValue){
	document.frmProfilePrivileges.lstUserProfile.disabled = disableValue;
	$('#lstUserProfile').trigger("liszt:updated");
	document.frmProfilePrivileges.lstUserGroup.disabled = disableValue;
	$('#lstUserGroup').trigger("liszt:updated");
	for( i=0;i <= intInitIndex; i++){
		document.getElementById("lstMenuGroup"+i).disabled = disableValue;
		$('#lstMenuGroup'+i).trigger("liszt:updated");
		document.getElementById("lstRecordIndicator"+i).disabled = disableValue;
		$('#lstRecordIndicator'+i).trigger("liszt:updated");
	}
}
function fnSubmitPP(){
	var output=document.getElementById('lightcontent').innerHTML;
	sessionStorage.setItem("popup",output);
	disableKeyFields(false);
	fnSubmitForm("queryProfilePrivileges.html","frmProfilePrivileges");
}
function fnCopy(){
	document.getElementById('idPreviousActionType').value = 'Copy';
	setDynaProfile(dynamicRowsSize, 'Copy',screenVerificationReqd,currentMaker, pAdd, pModify, pDelete, pInquiry, pVerification);
	disableKeyFields(false);
	var intCount = document.frmProfilePrivileges.htxtoffset.value;
	for (intidx=0 ; intidx < intCount ; intidx++){
		document.getElementById("txtMaker" +intidx).innerHTML = "";
		document.getElementById("txtVerifier" +intidx).innerHTML = "";
	}
	$("#divMakerVerifier > table").css('display','none');
 	$("#divMakerVerifier > hr").css('display','none');
}
var ajx_req1;
function fnQuery(){
	$("#txtCsrfPreventionSalt").prop("disabled",false);
	<%if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length()>0){%>
		sessionStorage.removeItem("popup");
		disableKeyFields(false);
		enableFormItems(false);
		document.getElementById("lstMenuGroup").value = document.getElementById("lstMenuGroup0").value;
		document.getElementById("lstProfileStatus").value = document.getElementById("lstProfileStatus0").value;
		document.getElementById("lstRecordIndicator").value = document.getElementById("lstRecordIndicator0").value;
		fnSubmitForm("queryProfilePrivileges.html","frmProfilePrivileges");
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
	document.getElementById("lstMenuGroup").value = document.getElementById("lstMenuGroup0").value;
	document.getElementById("lstProfileStatus").value = document.getElementById("lstProfileStatus0").value;
	document.getElementById("lstRecordIndicator").value = document.getElementById("lstRecordIndicator0").value;
	queryString = $("#frmProfilePrivileges").serialize();
    if(ajx_req1){
	  	ajx_req1.abort();
   	}
    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'queryPopupProfilePrivileges.html?'+queryString,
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
function fnReviewView(intIndex){
	var userGroup = '';
	var userProfile = '';
	var menuGroup = '';
	if(document.getElementById('htxtUserGroup')){
		userGroup=document.getElementById('htxtUserGroup').value;
	}
	if(document.getElementById('htxtUserProfile')){
		userProfile=document.getElementById('htxtUserProfile').value;
	}	
	if(document.getElementById('htxtMenuGroup'+intIndex)){
		menuGroup=document.getElementById('htxtMenuGroup'+intIndex).value;
	}
	var queryString='';
	var queryString='';
	var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
	queryString=queryString+'userGroup='+userGroup;
	queryString=queryString+'&userProfile='+userProfile;
	queryString=queryString+'&menuGroup='+menuGroup;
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
	 	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'reviewProfilePrivileges.html?'+queryString,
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
function enableFormItems(booleanValue){
	var limit = document.frmProfilePrivileges.elements.length;
	for (i=0;i<limit;i++) {
		document.frmProfilePrivileges.elements[i].disabled = booleanValue;
	}
	var intCount = document.frmProfilePrivileges.htxtoffset.value;

}
function fnClear(){
	$("#txtCsrfPreventionSalt").prop("disabled",false);
	fnSubmitForm("clearProfilePrivileges.html","frmProfilePrivileges");
}
function fnValidate(operation){
	if (document.getElementById("lstUserGroup").value == '-1'){
		$.msgBox({
		    title:"<message:message code='userGroup' javaScriptEscape='true' />",
		    content:"<message:message code='alertUserGroup' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { 
		    	$('#lstUserGroup').chosen().trigger("liszt:activate");
			    document.frmProfilePrivileges.lstUserGroup.focus(); }
		});
		return false;
	}
	if (document.getElementById("lstUserProfile").value == '-1'){
		$.msgBox({
		    title:"<message:message code='userProfile' javaScriptEscape='true' />",
		    content:"<message:message code='alertUserProfile' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { 
		    	$('#lstUserProfile').chosen().trigger("liszt:activate");
			    document.frmProfilePrivileges.lstUserProfile.focus(); }
		});
		return false;
	}
	var flag = false;
	var pendingRecordCount = 0;
	array = new Array();
	var intCount = document.frmProfilePrivileges.htxtoffset.value;
	for (intidx=0 ; intidx < intCount ; intidx++){
		if(document.getElementById("chk"+intidx).checked){
			flag = true;
			if(!fnDoValidate(intidx)){return false;};
			if(!fnValidateDynamicScreens(operation, pVerification,  currentMaker, 'lstProfileStatus'+ intidx, "lstRecordIndicator"+ intidx, "htxtdatabasestatus"+ intidx, "txtMaker"+ intidx)){return false;};
		}
		if(document.getElementById("lstRecordIndicator" + intidx).value != 0)
			pendingRecordCount++;
		array.push(document.getElementById("lstMenuGroup" + intidx).value);
	}
	//if(flag == false && Operations.ADD_ROW != operation){
	if(flag == false){
		$.msgBox({
		    title:"<message:message code='error' javaScriptEscape='true' />",
		    content:"<message:message code='alertatleastonerow' javaScriptEscape='true' />", 
		    type:"error"
		});		
		return false;
	}
	for(var i=0;i<array.length;i++){
		for(var j=i+1;j<array.length;j++){
			if(array[i]==array[j]){
				showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertMenuGroupAlreadyPresent' javaScriptEscape='true' />", 'error', '');
				return false;
			}
		}
	}
	return true;
}
function fnDoValidate(intidx){
	if (document.getElementById("lstMenuGroup"+ intidx).value == '-1'){
		$.msgBox({
		    title:"<message:message code='menuGroup' javaScriptEscape='true' />",
		    content:"<message:message code='alertMenuGroup' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { 
		    	$('#lstMenuGroup'+ intidx).chosen().trigger("liszt:activate");
			    document.getElementById("lstMenuGroup"+ intidx).focus(); }
		});
		return false;
	}
	if(!stringHasValue(document.getElementById('htxtMenuIcon'+intidx).value)){
		showAlert("<message:message code='menuIcon' javaScriptEscape='true' />", "<message:message code='alertMenuIcon' javaScriptEscape='true' />", "error", '');
		return false;
	}	
	if (document.getElementById("lstProfileStatus"+ intidx).value == '-1'){
		document.getElementById("lstProfileStatus"+ intidx).value = 0;
		$('#lstProfileStatus'+ intidx).trigger("liszt:updated");
	}
	return true;
}

function fnAdd(){
	if(fnValidate('Add')){
		fnSubmitForm("addProfilePrivileges.html","frmProfilePrivileges");
	}
}
function fnModify(){
	if(fnValidate('Modify')){
		fnSubmitForm("modifyProfilePrivileges.html","frmProfilePrivileges");
	}
}
function fnDelete(){
	if(fnValidate('Delete')){
		fnSubmitForm("deleteProfilePrivileges.html","frmProfilePrivileges");
	}
}
function fnReject(){
	if(fnValidate('Reject')){
		fnSubmitForm("rejectProfilePrivileges.html","frmProfilePrivileges");
	}
}
function fnApprove(){
	if(fnValidate('Approve')){
		fnSubmitForm("approveProfilePrivileges.html","frmProfilePrivileges");
	}
}
function fnChangedRecord(intRecordno,check) {
	document.getElementById("chk"+intRecordno).checked = true;
	if(check.type=='checkbox'&& check.checked){
		document.getElementById("chk"+intRecordno).checked = true;
	}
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
				$('#gridtableID > tbody').append('<tr id="'+intIndex+'" class="'+cls+'"><td align="center">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td></tr>');
	        }
	    }
}
function fnSaveImagePop(row,IconName){
	$('#htxtMenuIcon'+row).val(""+IconName+"");
}
function addControls(intIndex,aEnable,enableAdd){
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
    if(intIndex % 2==0)
		e1.className  = 'row1';
    else
    	e1.className  = 'row2';
	
    td1.align='center';
    td2.align='center';
    td3.align='center';
    td4.align='center';
    td5.align='center';
    td6.align='center';
    td7.align='center';
    td8.align='center';
    td9.align='center';
    td10.align='left';
    td11.align='center';
    td12.align='center';
    td13.align='center';
    td14.align='center';
    //checkbox.
     td1.innerHTML= "<input class=checkbox type=checkbox name='chk" + intIndex + "' id='chk" + intIndex + "' onChange='fnUncheckAll(this,\"chkAll\");' onClick='fnUncheckAll(this,\"chkAll\");'>";
     td1.align="center";
    //Menu Group.
    strInnerHtml = "<select class='chosen-select' style='width:100%' name='lstMenuGroup"+ intIndex + "' id='lstMenuGroup"+ intIndex + "' onChange=\"fnChangedRecord('"+ intIndex +"',this);\" size=1 >";
    strInnerHtml = strInnerHtml + " <option  selected='selected' value='-1'><message:message code="select" /></option>";
    <% for (Ctr = 0; Ctr < arrListMenuGroup.size(); Ctr++){
	vObjNumTab = (NumSubTabVb) arrListMenuGroup.get(Ctr);
	if (vObjMain.getMenuGroupNt()== vObjNumTab.getNumSubTab()){%>
	strInnerHtml = strInnerHtml + "<option  value ='<%=vObjNumTab.getNumSubTab()%>' ><%=vObjNumTab.getDescription().trim()%></option>";
		<%}else{%>
	strInnerHtml = strInnerHtml + "<option value = '<%=vObjNumTab.getNumSubTab()%>' ><%=vObjNumTab.getDescription().trim()%></option>";
	<%}}%>
	strInnerHtml = strInnerHtml + '<input type="hidden" name="htxtMenuGroup' + intIndex + '" id="htxtMenuGroup' + intIndex + '">';
	td2.innerHTML= strInnerHtml;
	td3.innerHTML= "<img src='images/splash_user_icon.png' title='click to choose Menu Icon' class='magimg' id='ImgMenuIcon"+intIndex+"' onClick=\"fnMenuIcons('"+ intIndex + "');fnChangedRecord('"+ intIndex +"',this);\" style='cursor:pointer;' >";
	 
	td4.innerHTML=  "<input class='txt' class=checkbox type=checkbox name='txtPAdd" + intIndex + "' id='txtPAdd" + intIndex + "' onClick=\"fnChangedRecord('"+ intIndex +"',this);\">";
	td5.innerHTML=  "<input class='txt' class=checkbox type=checkbox name='txtPModify" + intIndex + "' id='txtPModify" + intIndex + "' onClick=\"fnChangedRecord('"+ intIndex +"',this);\">";
	td6.innerHTML=  "<input class='txt' class=checkbox type=checkbox name='txtPDelete" + intIndex + "' id='txtPDelete" + intIndex + "' onClick=\"fnChangedRecord('"+ intIndex +"',this);\">";
	td7.innerHTML= "<input class='txt' class=checkbox type=checkbox name='txtPInquiry" + intIndex + "' id='txtPInquiry" + intIndex + "' onClick=\"fnChangedRecord('"+ intIndex +"',this);\">";
	td8.innerHTML=  "<input class='txt' class=checkbox type=checkbox name='txtPVerification" + intIndex + "' id='txtPVerification" + intIndex + "' onClick=\"fnChangedRecord('"+ intIndex +"',this);\">";
	td9.innerHTML=  "<input class='txt' class=checkbox type=checkbox name='txtPExcelUpload" + intIndex + "' id='txtPExcelUpload" + intIndex + "' onClick=\"fnChangedRecord('"+ intIndex +"',this);\">";
    //Status
    strInnerHtml = "<select class='chosen-select' style='width:100%'  name='lstProfileStatus"+ intIndex + "' id='lstProfileStatus"+ intIndex + "' onChange=\"fnChangedRecord('"+ intIndex +"',this);\" size=1>";
    strInnerHtml = strInnerHtml + " <option selected='selected' value='-1'><message:message code="select" /></option>";
    <% for (int intidx = 0; intidx < arrListProfileStatus.size(); intidx++){%>
    	<%NumSubTabVb frNumTab = (NumSubTabVb) arrListProfileStatus.get(intidx);%>
	    	strInnerHtml = strInnerHtml + "<option value = '<%=frNumTab.getNumSubTab()%>' ><%=frNumTab.getDescription()%></option>";
     <%}%>
    strInnerHtml = strInnerHtml + " </select>";
    strInnerHtml = strInnerHtml + '<input type="hidden" name="htxtnewflag' + intIndex + '" id="htxtnewflag' + intIndex + '" value="true">';
    strInnerHtml = strInnerHtml + " <input type='hidden' name='htxtdatabasestatus" + intIndex + "' id='htxtdatabasestatus" + intIndex + "' value='0' >";
    strInnerHtml = strInnerHtml + " <input type='hidden' name='htxtdatabaserecordindicator" + intIndex + "' id='htxtdatabaserecordindicator" + intIndex + "' value='-1' >";
    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtstatus" + intIndex + "' id = 'htxtstatus" + intIndex + "' value=-1> ";
    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtMaker" + intIndex + "' id = 'htxtMaker" + intIndex + "'> ";
    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtMenuIcon" + intIndex + "' id = 'htxtMenuIcon" + intIndex + "'> ";
    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtVerifier" + intIndex + "' id = 'htxtVerifier" + intIndex + "'> ";
    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtDateCreated" + intIndex + "' id = 'htxtDateCreated" + intIndex + "'> ";
    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtDateLastModified" + intIndex + "' id = 'htxtDateLastModified" + intIndex + "'> ";
    td10.innerHTML = strInnerHtml;
	strInnerHtml = "<select class='chosen-select' style='width:98.8%'  name='lstRecordIndicator"+intIndex+"' id='lstRecordIndicator"+intIndex+"' size='1' >";
	strInnerHtml = strInnerHtml + "<option selected='selected' value='-1'><message:message code="select" /></option> ";
	<%for (Ctr = 0; Ctr < arrListRecordIndicator.size(); Ctr++){ %>
	<%vObjNumTab = (NumSubTabVb) arrListRecordIndicator.get(Ctr);%>
	strInnerHtml = strInnerHtml + "<option  value='<%=vObjNumTab.getNumSubTab()%>' ><%=vObjNumTab.getDescription().trim()%></option>";
	<%}%>
	strInnerHtml = strInnerHtml + "</select>";
	td11.innerHTML = strInnerHtml;
	if(aEnable && "<%=vObjMain.isVerificationRequired()%>" == "true"){
		td14.innerHTML =  "<a  onclick='javascript:fnReviewView("+intIndex+");fnRevDrag();' id = 'review"+ intIndex + "' style='cursor:hand;color:#4D6096;' href='#' name='Review"+intIndex+"'><message:message code='view' /></a>";
	}else{
		td14.innerHTML ="<a   disabled='true' style='color: gray;'><message:message code='view' /></a>";
	}
	//Maker
    td12.innerHTML=  " <label type=text style='text-align:center;width: 50px;color:#000;' name='txtMaker" + intIndex + "' id='txtMaker" + intIndex + "'/>";
    //Verifier
    td13.innerHTML=   " <label type=text style='text-align:center;width: 50px;color:#000;' name='txtVerifier" + intIndex + "' id='txtVerifier" + intIndex + "' />";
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
		}else{
			tableObj.getElementsByTagName('tbody')[0].appendChild(e1);
		}
	}
}
function fnExtraRecAdder(Obj){
	if(document.frmProfilePrivileges.htxtoffset.value == 7){
		showAlert("<message:message code='error' javaScriptEscape='true' />", "You can not add Menu Groups more than 7 ", 'error', '');
		return;
	}
    elename = '';
    
    var intCount = document.frmProfilePrivileges.htxtoffset.value;
	for (intidx=intCount-1 ; intidx < intCount ; intidx++){
		check = 0;
		
		if (document.getElementById("lstMenuGroup"+ intidx).value == '-1'){
			$.msgBox({
				title:"<message:message code='menuGroup' javaScriptEscape='true' />",
			    content:"<message:message code='alertMenuGroup' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { document.getElementById("lstMenuGroup"+ intidx).focus(); }
			});
			return false;
		}
	}
 	for (intidx=intCount-1 ; intidx < intCount ; intidx++){
		if (document.getElementById("lstMenuGroup" + intidx).value == "-1" ){
			$.msgBox({
				title:"<message:message code='menuGroup' javaScriptEscape='true' />",
			    content:"<message:message code='alertMenuGroup' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { document.getElementById("lstMenuGroup"+ intidx).focus(); }
			});
			return false;
		}
	}
 	intidx = intidx + 1;
	addControls(intidx-1,false,true);
	document.frmProfilePrivileges.htxtoffset.value = intidx;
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
function fnUncheckAll(obj,chkAllName){
	if(!obj.checked){
		document.getElementById(chkAllName).checked=false;
	}else{
		var eles =document.getElementsByTagName('input');
		var flag=false;
		for(var i=0;i<eles.length;i++){
			if(eles[i].type != 'checkbox' || eles[i].name.substr(0,3) !='chk' || eles[i].name == 'chkAll'){
				continue;
			}
			if(!eles[i].checked){
				flag=true;
				break;
			}
		}
		if(!flag){
			document.getElementById(chkAllName).checked=true;
			fnCheckAll(chkAllName);
		} 	
	}
}
function fnMenuIcons(i){
	if (document.getElementById("lstUserGroup").value == '-1'){
		$.msgBox({
		    title:"<message:message code='userGroup' javaScriptEscape='true' />",
		    content:"<message:message code='alertUserGroup' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { 
		    	$('#lstUserGroup').chosen().trigger("liszt:activate");
			    document.frmProfilePrivileges.lstUserGroup.focus(); }
		});
		return false;
	}
	if (document.getElementById("lstUserProfile").value == '-1'){
		$.msgBox({
		    title:"<message:message code='userProfile' javaScriptEscape='true' />",
		    content:"<message:message code='alertUserProfile' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { 
		    	$('#lstUserProfile').chosen().trigger("liszt:activate");
			    document.frmProfilePrivileges.lstUserProfile.focus(); }
		});
		return false;
	}
	if (document.getElementById("lstMenuGroup"+ i).value == '-1'){
		$.msgBox({
		    title:"<message:message code='menuGroup' javaScriptEscape='true' />",
		    content:"<message:message code='alertMenuGroup' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { 
		    	$('#lstMenuGroup'+ i).chosen().trigger("liszt:activate");
			    document.getElementById("lstMenuGroup"+ i).focus(); }
		});
		return false;
	}

    var queryString='';
    var menuIconName = document.getElementById('htxtMenuIcon'+i).value;
	queryString = $("#frmProfilePrivileges").serialize();
	queryString=queryString+'&rowNo='+i;
	queryString=queryString+'&menuIconName='+menuIconName;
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
    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'menuIconProfilePrivileges.html?'+queryString,
	 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	 	   beforeSend: function (){
		 	   document.getElementById('lightcontentSelection').style.display='none';
		 	   document.getElementById('fadecontentSelection').style.display='none';
           	   showProgressBar();
           }, complete: function (){
	          	hideProgressBar();
	          	$('#lightcontentSelection').css('width','45%');
	        	document.getElementById('lightcontentSelection').style.display='block';
				document.getElementById('fadecontentSelection').style.display='block';
				$('body').append('<div id="uniqueOverlay"></div>');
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
        	},
	 	     success: function(output) {
		 	 if(output!="" && output!="0"){
			 	 $('#lightcontentSelection').html(output);
		      }
		     }
	  });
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
	fnSubmitForm("queryProfilePrivileges.html","frmProfilePrivileges");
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
                  { width: "13%" },
                  { width: "6%" },
                  { width: "6%" },
                  { width: "6%" },
                  { width: "6%" },
                  { width: "6%" },
                  { width: "6%" },
                  { width: "8%" },
                  { width: "10%" },
                  { width: "10%" },
                  { width: "10%" },
                  { width: "10%" },
                  { width: "10%" }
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

<form  method="post" name="frmProfilePrivileges" id="frmProfilePrivileges">
  <input type="hidden" id="htxtUserGroup" value="<%=vObjMain.getUserGroup()%>">
  <input type="hidden" id="htxtUserProfile" value="<%=vObjMain.getUserProfile()%>">
  <input type= "hidden" name="htxtoffset" value="<%=arrListMain.size()%>">
  <input type="hidden" name="totalRows" value="<%=vObjMain.getTotalRows() %>"/>
  <input type="hidden" name="internalStatus" id="txtInternalStatus" value="<%=vObjMain.getInternalStatus() %>"/>
  <input type="hidden" name="txtRecodCount" value="<%=intRecCount%>"/>
  <input type="hidden" name="isPagination" id="isPagination" value="false"/>
  <input type="hidden" name="menuGroup" id="lstMenuGroup" value=""/>
  <input type="hidden" name="profileStatus" id="lstProfileStatus" value=""/>
  <input type="hidden" name="recordIndicator" id="lstRecordIndicator" value=""/>
  <input type="hidden" id="idPreviousActionType" name="previousActionType"/>
  <input type="hidden" name="csrfPreventionSalt" id="txtCsrfPreventionSalt" value="<c:out value='${csrfPreventionSalt}'/>"/>
  <% if (vObjMain != null){%>
  <input type = "hidden" name = "htxtDateLastModified" value ="<%=vObjMain.getDateLastModified()%>">
  <%}else{%>
  <input type = "hidden" name = "htxtDateLastModified" >
  <%}if (vObjMain != null){%>
  <input type = "hidden" name = "htxtDateCreated" value ="<%=vObjMain.getDateCreation()%>">
  <%}else{%>
  <input type = "hidden" name = "htxtDateCreated">
  <%}%>
  
  	<table width="100%" cellspacing="0" cellpadding="0" border="0" id="tableID" >
		<tr>
			<td style="width:90px;"><message:message code="userGroup" />&nbsp;<span style="color:red;">*</span></td>
			<td>
			  <select class='chosen-select' name="userGroup" id="lstUserGroup" size=1 style="width:200px;">
					<option selected='selected' value="-1"><message:message code="select" /></option>
					<% for (Ctr = 0; Ctr < arrListUserGroup.size(); Ctr++){
					vObjAlphaTab = (AlphaSubTabVb) arrListUserGroup.get(Ctr);
					if (vObjMain.getUserGroup().equals(vObjAlphaTab.getAlphaSubTab())){%>
					<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
					<%}else{%>
					<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
					<%}}%>
				</select>
			</td>
			</tr>
			<tr>
				<td id="tdID"><message:message code="userProfile" />&nbsp;<span style="color:red;">*</span></td>
				<td id="tdID">
					<select class='chosen-select'   name="userProfile" id="lstUserProfile" size=1 style="width:200px;">
					<option selected='selected' value="-1"><message:message code="select" /></option>
					<% for (Ctr = 0; Ctr < arrListUserProfile.size(); Ctr++){
					vObjAlphaTab = (AlphaSubTabVb) arrListUserProfile.get(Ctr);
					if (vObjMain.getUserProfile().equals(vObjAlphaTab.getAlphaSubTab())){%>
					<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
					<%}else{%>
					<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
					<%}}%>
					</select>
				</td>
			</tr>
		</table>
		

	 <table class="display" id="gridtableID">
            <thead>
                <tr>
				<th class="ui-state-default" nowrap><input class=checkbox type="checkbox" name="chkAll" id="chkAll" onClick="javascript:fnCheckAll('chkAll')"/></th>
				<th style="width: 13%" class="ui-state-default" nowrap><message:message code="menuGroup" />&nbsp;<span style="color:red;">*</span></th>
				<th style="width: 6%" class="ui-state-default" nowrap><message:message code="menuIcon" /></th>
				<th style="width: 6%" class="ui-state-default" nowrap><message:message code="add" /></th>
				<th style="width: 6%" class="ui-state-default" nowrap><message:message code="modify" /></th>
				<th style="width: 6%" class="ui-state-default" nowrap><message:message code="delete" /></th>
				<th style="width: 6%" class="ui-state-default" nowrap><message:message code="query" /></th>
				<th style="width: 6%" class="ui-state-default" nowrap><message:message code="verify" /></th>
				<th style="width: 8%" class="ui-state-default" nowrap><message:message code="exl-Upload" /></th>
				<th style="width: 10%" class="ui-state-default" nowrap><message:message code="status" /></th>
				<th style="width: 10%" class="ui-state-default" nowrap><message:message code="recordIndicator" /></th>
				<th style="width: 10%" class="ui-state-default" nowrap><message:message code="maker" /></th>
				<th style="width: 10%" class="ui-state-default" nowrap><message:message code="verifier" /></th>
				<th style="width: 10%" class="ui-state-default" nowrap><message:message code="review" /></th>
                </tr>
            </thead>
	        <tbody>
			</tbody>
	</table>
<script>
<%if ("Clear".equalsIgnoreCase(actionType) == false && arrListMain.size() > 0 ){%>
	document.frmProfilePrivileges.htxtoffset.value = <%=arrListMain.size()%>;
	<% int RecCount = arrListMain.size() >intDisplaySize ? intDisplaySize: arrListMain.size();  
		for (int intidx = 0; intidx < RecCount; intidx++){
		ProfileData profileDateVb = (ProfileData) arrListMain.get(intidx);%>
		<% if(intidx >0){ %> 
		<%-- changeAddImage('<%=intidx-1%>'); --%> 
		<%}%>
		<%if(profileDateVb.getRecordIndicator() == 1){
			if("S".equalsIgnoreCase(strSeverity) && !"QueryResults".equalsIgnoreCase(actionType)){%>
				addControls(<%=intidx%>,false,false);
			<%}else{%>
			addControls(<%=intidx%>,true,true);
			<%}%>
		<%}else{%>
			addControls(<%=intidx%>,false,true);
		<%}if (profileDateVb.isChecked()){ %>
           		document.getElementById("chk" + <%=intidx%>).checked = true;
        <%}%>
        document.getElementById("lstMenuGroup" + <%=intidx%>).value = "<%=profileDateVb.getMenuGroup()%>";
        document.getElementById("htxtMenuIcon" + <%=intidx%>).value = "<%=profileDateVb.getMenuIcon()%>";
        document.getElementById("lstProfileStatus" + <%=intidx%>).value = "<%=profileDateVb.getProfileStatus()%>";
	    document.getElementById("htxtdatabasestatus" + <%=intidx%>).value="<%=profileDateVb.getProfileStatus()%>";
	    document.getElementById("htxtdatabaserecordindicator" + <%=intidx%>).value="<%=profileDateVb.getRecordIndicator()%>";
	    document.getElementById("htxtMenuGroup" + <%=intidx%>).value="<%=profileDateVb.getMenuGroup()%>";
		<%if (profileDateVb.getProfileAdd() != null && "Y".equalsIgnoreCase(profileDateVb.getProfileAdd())){%>
			document.getElementById("txtPAdd" + <%=intidx%>).checked = true;
		<%}if (profileDateVb.getProfileModify() != null && "Y".equalsIgnoreCase(profileDateVb.getProfileModify())){%>
			document.getElementById("txtPModify" + <%=intidx%>).checked = true;
		<%}if (profileDateVb.getProfileDelete() != null && "Y".equalsIgnoreCase(profileDateVb.getProfileDelete())){%>
			document.getElementById("txtPDelete" + <%=intidx%>).checked = true;
		<%}if (profileDateVb.getProfileVerification() != null && "Y".equalsIgnoreCase(profileDateVb.getProfileVerification())){%>
			document.getElementById("txtPVerification" + <%=intidx%>).checked = true;
		<%}if (profileDateVb.getProfileInquiry() != null && "Y".equalsIgnoreCase(profileDateVb.getProfileInquiry())){%>
			document.getElementById("txtPInquiry" + <%=intidx%>).checked = true;
		<%}if (profileDateVb.getProfileUpload() != null && "Y".equalsIgnoreCase(profileDateVb.getProfileUpload())){%>
			document.getElementById("txtPExcelUpload" + <%=intidx%>).checked = true;
		<%}if (actionType.equals("Clear") != true && actionType.length() != 0 && profileDateVb.getRecordIndicator()!=-1){%>
			  document.getElementById("htxtnewflag" + <%=intidx%>).value="<%=profileDateVb.isNewRecord()%>";
              document.getElementById("lstRecordIndicator" + <%=intidx%>).value = "<%=profileDateVb.getRecordIndicator()%>";
		<%}%>
        document.getElementById("txtMaker" + <%=intidx%>).innerHTML =  "<%=profileDateVb.getMaker()!=0?""+profileDateVb.getMaker():""%>";
        document.getElementById("txtVerifier" + <%=intidx%>).innerHTML = "<%=profileDateVb.getVerifier()!=0?""+profileDateVb.getVerifier():""%>";
		document.getElementById("htxtDateCreated"+<%=intidx%>).value = "<%=profileDateVb.getDateCreation()%>";
		document.getElementById("htxtDateLastModified"+<%=intidx%>).value = "<%=profileDateVb.getDateLastModified()%>";
        document.getElementById("htxtMaker" + <%=intidx%>).value =  "<%=profileDateVb.getMaker()!=0?""+profileDateVb.getMaker():""%>";
        document.getElementById("htxtVerifier" + <%=intidx%>).value = "<%=profileDateVb.getVerifier()!=0?""+profileDateVb.getVerifier():""%>";
	<%}
		if(intRecCount < 20){
			for(intRecCount=intRecCount+1;intRecCount<21;intRecCount++){
			%>
			$('#gridtableID > tbody').append('<tr id="<%=intRecCount-1%>" <%if(intRecCount%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>><td align="center">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td></tr>');
		<%}}
} else {%>
createControls(20, addProfile);
<%}%>
</script>
<div width="100%" id="divMakerVerifier">
	<%if(arrListMain.size()<8){ %>
	<div id="addRowGrid">
		<a href="#" title="Add Row" onclick="javascript:fnExtraRecAdder(this);" class="msgButton" style="text-decoration:none;margin:0px !important;border-radius:0px !important;"><message:message code="addRow"/></a>
	</div>
	<%}	
 	if (intRecCount >= 1  && !"F".equalsIgnoreCase(strSeverity)){%>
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
			var limit = document.frmProfilePrivileges.elements.length;
			for (i=0;i<limit;i++) {
				document.frmProfilePrivileges.elements[i].disabled = true;
			}
			var intCount = document.frmProfilePrivileges.htxtoffset.value;
			for (intidx=0 ; intidx < intCount ; intidx++){			
				/* changeAddImage(intidx); */
			}
			document.getElementById("divMakerVerifier").style.display='none';
		</script>
<%}}

if(vObjMain.getTotalRows() > 0 && ("S".equalsIgnoreCase(strSeverity) || "".equalsIgnoreCase(strSeverity))){ %>
<script type="text/javascript">
		disableKeyFields(true);
	</script>
	<%}%>
<script type="text/javascript">
document.getElementById('idPreviousActionType').value = actionType;
</script>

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
		<div class="minimize" title="<message:message code="clickToMinimize"/>" style="margin-top:5px;cursor:pointer;" id="show_hide"></div>
		<span class="wowwindow-title"><message:message code='profileSetupQuery'/></span>
	</div>
	<div class="slidingDiv" style="display: block;background-color:#000;height:500px;width:560px;">
	</div>
</div>
<div id="fadecontent" class="black_overlaycontent"></div>
<div id="lightcontentSelection" class="white_overlaycontentreviewselection" style="border:3px solid #34549A !important;left: 25%;top:10%;width:45%;margin:auto !important;">
	<div class="wowwindow-controlbar">
		<div onclick="lightDailogPopClose();" title="<message:message code="clickToClose"/>"
			style="cursor: pointer; background-position: 0px 0px !important; margin-top: 5px;"
			class="x-tool x-tool-toggle x-tool-collapse-west"></div>
		<span class="wowwindow-title"></span>
	</div>
	<div class="slidingDivSelection"
		style="display: block; background-color: #000; height: 500px;">
	</div>
</div>
<div id="fadecontentSelection" class="black_overlaycontentselection"></div>
<%if(queryPopupLength >2){ %>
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
#lightcontentSelection{
   background-color: #FFFFFF;
    display: none;
    height: auto;
    position: absolute;
    top: 0%;
    z-index: 25;
    left:25%;
}
.black_overlaycontentselection{
    background-color: #000000;
    display: none;
    height: 100%;
    left: 0;
    opacity: 0.2;
    position: absolute;
    top: 0;
    width: 100%;
}
</style>