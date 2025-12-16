<%@page import="com.vision.util.CommonUtils"%>
<%@page import="com.vision.util.ValidationUtil"%>
<%@include file="taglib_includes.jsp" %>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
 <%@page import="com.vision.util.Constants"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.wb.MenuWb"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.vb.MenuVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@include file="StringUtils.jsp"%>
<%@include file="MagnifierFunction.jsp"%>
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
  	ArrayList arrListAlphaNum = null;
  	ArrayList arrListMain     = null;
  	String strMakerName       = "";
	String strVerifierName    = "";
	NumSubTabVb vObjNumTab   = null;
	MenuVb vObjMain = null;
	ExceptionCode exceptionCode = null;
	ArrayList arrListMenuGroup = null;
	ArrayList arrListMenuStatus = null;
	ArrayList arrListRecordIndicator = null;
	ArrayList arrListRecMode = null;
	int queryPopupLength = -1;
	if(session.getAttribute("QueryPopupResult")!=null){
		String listResult =(String) session.getAttribute("QueryPopupResult");
		queryPopupLength = Integer.parseInt(listResult);
	}	
	if(httpses.getAttribute("pageLoadValues") != null){
		List list = (ArrayList)httpses.getAttribute("pageLoadValues");	
		if (list != null && list.size()>0){
			arrListMenuStatus = (ArrayList) list.get(0);
			arrListRecordIndicator = (ArrayList) list.get(1);
			arrListMenuGroup = (ArrayList) list.get(2);
		}
	}
	if("Clear".equalsIgnoreCase(actionType)){
		arrListMain = new ArrayList();
		vObjMain = new MenuVb();
		arrListMain.add(vObjMain);
	}
	if(request.getAttribute("QueryResults") != null){
		List queryList = (ArrayList)request.getAttribute("QueryResults");
		actionType = (String)queryList.get(0);
		exceptionCode = (ExceptionCode)queryList.get(1);
		vObjMain = (MenuVb)exceptionCode.getOtherInfo();
		if(exceptionCode.getErrorCode() == 1){
			arrListMain = (ArrayList)exceptionCode.getResponse();
			strSeverity = "S"; 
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
		vObjMain = (MenuVb)exceptionCode.getOtherInfo();
		actionType = exceptionCode.getActionType();
		arrListMain = (ArrayList)exceptionCode.getResponse();
		intRecCount = arrListMain.size();
	}
	String strLastMove     = "";
	int intDisplaySize     = Constants.PAGE_DISPLAY_SIZE;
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
screenVerificationReqd = '<%=vObjMain.isVerificationRequired()%>';
actionType = '<%=actionType%>';
dynamicRowsSize = '<%=arrListMain.size()%>';
var intInitIndex = <%if(arrListMain.size()<=0){%>0<%}else{%><%=arrListMain.size() > intDisplaySize ? intDisplaySize : arrListMain.size()-1 %><%}%>;
window.history.forward(-1);
function disableKeyFields(booleanValue){	
	document.frmVisionMenu.lstMenuGroup.disabled = booleanValue;
	$('#lstMenuGroup').trigger("liszt:updated");
	for( i=0;i <= intInitIndex; i++){
		document.getElementById("txtMenuProgram"+i).disabled = booleanValue;
		document.getElementById("lstRecordIndicator"+i).disabled = booleanValue;
		$('#lstRecordIndicator'+i).trigger("liszt:updated");
	}
}
function fnSubmitPP(){
	var output=document.getElementById('lightcontent').innerHTML;
	sessionStorage.setItem("popup",output);
	disableKeyFields(false);
	document.getElementById("txtInternalStatus").value = 0;
	fnSubmitForm("queryVisionMenu.html","frmVisionMenu");
}
function fnCopy(){
	document.getElementById('idPreviousActionType').value = 'Copy';
	setDynaProfile(dynamicRowsSize, 'Copy',screenVerificationReqd,currentMaker, pAdd, pModify, pDelete, pInquiry, pVerification);
	disableKeyFields(false);
	$("#divMakerVerifier > table").css('display','none');
 	$("#divMakerVerifier > hr").css('display','none');
}
var ajx_req1;
function enableFormItems(booleanValue){
	var limit = document.frmVisionMenu.elements.length;
	for (i=0;i<limit;i++) {
		document.frmVisionMenu.elements[i].disabled = booleanValue;
	}
	var intCount = document.frmVisionMenu.htxtoffset.value;
}
function fnQuery(){
	$("#txtCsrfPreventionSalt").prop("disabled",false);
	<%if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length()>0){%>
		sessionStorage.removeItem("popup");
		disableKeyFields(false);
		enableFormItems(false);
		var menuGroup = '';
		if(document.getElementById('lstMenuGroup')){
			menuGroup=document.getElementById('lstMenuGroup').value;
		}
		var queryString=''; 
		queryString=queryString+'&menuGroup='+menuGroup;
		document.getElementById("txtMenuSequence").value = document.getElementById("txtMenuSequence0").value;
		document.getElementById("txtParentSequence").value = document.getElementById("txtParentSequence0").value;
		document.getElementById("txtMenuName").value = document.getElementById("txtMenuName0").value;
		document.getElementById("txtMenuProgram").value = document.getElementById("txtMenuProgram0").value;
		document.getElementById("lstSeparator").value = document.getElementById("lstSeparator0").value;
		document.getElementById("lstMenuStatus").value = document.getElementById("lstMenuStatus0").value;
		document.getElementById("lstRecordIndicator").value = document.getElementById("lstRecordIndicator0").value;
		fnSubmitForm("queryVisionMenu.html","frmVisionMenu");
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
	var menuGroup = '';
	if(document.getElementById('lstMenuGroup')){
		menuGroup=document.getElementById('lstMenuGroup').value;
	}
	document.getElementById("txtMenuSequence").value = document.getElementById("txtMenuSequence0").value;
	document.getElementById("txtParentSequence").value = document.getElementById("txtParentSequence0").value;
	document.getElementById("txtMenuName").value = document.getElementById("txtMenuName0").value;
	document.getElementById("txtMenuProgram").value = document.getElementById("txtMenuProgram0").value;
	document.getElementById("lstSeparator").value = document.getElementById("lstSeparator0").value;
	document.getElementById("lstMenuStatus").value = document.getElementById("lstMenuStatus0").value;
	document.getElementById("lstRecordIndicator").value = document.getElementById("lstRecordIndicator0").value;
	/* queryString=queryString+'&menuGroup='+menuGroup; */
	queryString = $("#frmVisionMenu").serialize();
	document.getElementById('lightcontent').style.display='block';
	document.getElementById('fadecontent').style.display='block';
    if(ajx_req1){
	  	ajx_req1.abort();
   	}
    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'queryPopupVisionMenu.html?'+queryString,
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
	var menuProgram = '';
	var menuGroup = '';
	var saltToken = "<c:out value='${csrfPreventionSalt}'/>"
	if(document.getElementById('txtMenuProgram'+intIndex)){
		menuProgram=document.getElementById('txtMenuProgram'+intIndex).value;
	}
	if(document.getElementById('htxtMenuGroup')){
		menuGroup=document.getElementById('htxtMenuGroup').value;
	}
	var queryString='';
	var queryString='';
	queryString=queryString+'menuProgram='+menuProgram;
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
	 	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'reviewVisionMenu.html?'+queryString,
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
	fnSubmitForm("clearVisionMenu.html","frmVisionMenu");
}
function fnValidate(operation){
	if(document.getElementById("lstMenuGroup").value == '-1'){
		$.msgBox({
		    title:"<message:message code='menuGroup' javaScriptEscape='true' />",
		    content:"<message:message code='alertMenuGroup' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { 
		    $('#lstMenuGroup').chosen().trigger("liszt:activate");
		    document.frmVisionMenu.lstMenuGroup.focus(); }
		});
	   return false;
	}	
	var flag = false;
	var pendingRecordCount = 0;
	array = new Array();
	var intCount = document.frmVisionMenu.htxtoffset.value;
	for (intidx=0 ; intidx < intCount ; intidx++){
		if(document.getElementById("chk"+intidx).checked){
			flag = true;
			if(!fnDoValidate(intidx)){return false;};
			if(!fnValidateDynamicScreens(operation, pVerification,  currentMaker, 'lstMenuStatus'+ intidx, "lstRecordIndicator"+ intidx, "htxtdatabasestatus"+ intidx, "txtMaker"+ intidx)){return false;};
		}
		if(document.getElementById("lstRecordIndicator" + intidx).value != 0)
			pendingRecordCount++;
		array.push(document.getElementById("txtMenuProgram" + intidx).value);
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
				showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='duplicatekeyinsertionattempted' javaScriptEscape='true' />", 'error', '');
				return false;
			}
		}
	}
	return true;
}
function fnDoValidate(intidx){
    if ((document.getElementById("txtMenuSequence" + intidx).value == null || document.getElementById("txtMenuSequence" + intidx).value == "")){
		$.msgBox({
		    title:"<message:message code='menuSequence' javaScriptEscape='true' />",
		    content:"<message:message code='alertMenuSequence' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById("txtMenuSequence"+ intidx).focus(); }
		});		
		return false;
    }
    if ((document.getElementById("txtParentSequence" + intidx).value == null || document.getElementById("txtParentSequence" + intidx).value == "")){
		$.msgBox({
		    title:"<message:message code='parentSequence' javaScriptEscape='true' />",
		    content:"<message:message code='alertParentSequence' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById("txtParentSequence"+ intidx).focus(); }
		});		
		return false;
    }
    if ((document.getElementById("txtMenuName" + intidx).value == null || document.getElementById("txtMenuName" + intidx).value == "")){
		$.msgBox({
		    title:"<message:message code='menuName' javaScriptEscape='true' />",
		    content:"<message:message code='alertMenuName' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById("txtMenuName"+ intidx).focus(); }
		});
		return false;
    }
   	if ((document.getElementById("txtMenuProgram" + intidx).value == null || document.getElementById("txtMenuProgram" + intidx).value == "")){
		$.msgBox({
		    title:"<message:message code='menuProgram' javaScriptEscape='true' />",
		    content:"<message:message code='alertMenuProgram' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById("txtMenuProgram"+ intidx).focus(); }
		});
		return false;
    }
   	if ((document.getElementById("lstSeparator" + intidx).value == null || document.getElementById("lstSeparator" + intidx).value == "-1")){
		document.getElementById("lstSeparator"+ intidx).value = 'N';
		$('#lstSeparator'+ intidx).trigger("liszt:updated");
    }
	if(document.getElementById("lstMenuStatus" + intidx).value == "-1"){
		document.getElementById("lstMenuStatus" + intidx).value = "0";
		$('#lstMenuStatus'+ intidx).trigger("liszt:updated");
	}
	return true;
}
/* function fnValidateDynamicScreens(intidx, operation, verificationRequired, currentMaker){
	var status = document.getElementById("lstMenuStatus"+ intidx).value;
	var recordInd = document.getElementById("lstRecordIndicator"+ intidx).value;
	var dbStatus = document.getElementById("htxtdatabasestatus"+ intidx).value;
	var maker =  document.getElementById("txtMaker"+ intidx).innerHTML;
	if(operation == 'Add'){
		if (status != '0'){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertAdditionofonlyactiverecordisallowed' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { document.getElementById("lstMenuStatus"+ intidx).focus(); }
			});			
			return false;
		}
	}else if(operation == 'Modify'){
		if(dbStatus == 9 && status == 9){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertCannotmodifyadeletedrecord' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { document.getElementById("lstMenuStatus"+ intidx).focus(); }
			});
			return false;
		}
		if(recordInd == 3){
			$.msgBox({
			    title:"<message:message code='recordIndicator' javaScriptEscape='true' />",
			    content:"<message:message code='alertDeletePendingrecordscannotbemodified' javaScriptEscape='true' />",
			    type:"error"
			});
			return false;
		}
		if(status == 9 && (recordInd == 0 || recordInd != -1)){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertDeleteStatuscannotbesetthroughModifyoption' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { document.getElementById("lstMenuStatus"+ intidx).focus(); }
			});
			return false;
		}
		if ((!(dbStatus == 0)) && (!(status == 0))){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertModifyallowedonlyforActiveRecord' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { document.getElementById("lstMenuStatus"+ intidx).focus(); }
			});
			return false;
		}
		if(recordInd == 2 && (status == 1 || status == 9 || status == 2) && verificationRequired){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertOnlyactiverecordisallowedforAddPending' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { document.getElementById("lstMenuStatus"+ intidx).focus(); }
			});			
			return false;
		}
		if(recordInd == -1 && status != 0){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertAdditionofonlyactiverecordisallowed' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { document.getElementById("lstMenuStatus"+ intidx).focus(); }
			});
			return false;
		}
	}else if(operation == 'Approve'){
		if(maker == currentMaker){
			$.msgBox({
			    title:"<message:message code='approve' javaScriptEscape='true' />",
			    content:"<message:message code='alertMakercannotapprove' javaScriptEscape='true' />",
			    type:"error"
			});			
			return false;
		}
		if(recordInd == 0){
			$.msgBox({
			    title:"<message:message code='approve' javaScriptEscape='true' />",
			    content:"<message:message code='alertOnlypendingrecordscanbeApproved' javaScriptEscape='true' />",
			    type:"error"
			});
			return false;
		}
		if(recordInd == 2 && (status == 1 || status == 9 || status == 2)&& verificationRequired){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertOnlyactiverecordisallowedforAddPending' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { document.getElementById("lstMenuStatus"+ intidx).focus(); }
			});
			return false;
		}
	}else if(operation == 'Delete'){
		if(dbStatus == 9){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertRecordhasalreadybeendeleted' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { document.getElementById("lstMenuStatus"+ intidx).focus(); }
			});			
			return false;
		}
		if(recordInd != 0){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertOnlyApprovedRecordsCanBeDeleted' javaScriptEscape='true' />",
			    type:"error"
			});			
			return false;
		}
		if ((!(dbStatus == 0)) && (!(status == 0))){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertDeleteallowedonlyforActiveRecord' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { document.getElementById("lstMenuStatus"+ intidx).focus(); }
			});			
			return false;
		}
	}else if(operation == 'Reject'){
		if(recordInd == 0){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertOnlypendingrecordscanbeRejected' javaScriptEscape='true' />",
			    type:"error"
			});			
			return false;
		}
		if ((!(dbStatus == 0)) && (!(status == 0))){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertRejectallowedonlyforActiveRecord' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { document.getElementById("lstMenuStatus"+ intidx).focus(); }
			});
			return false;
		}
	}
return true;
} */
function fnAdd(){
	if(fnValidate('Add')){
		fnSubmitForm("addVisionMenu.html","frmVisionMenu");
	}
}
function fnModify(){
	if(fnValidate('Modify')){
		fnSubmitForm("modifyVisionMenu.html","frmVisionMenu");
	}
}
function fnDelete(){
	if(fnValidate('Delete')){
		fnSubmitForm("deleteVisionMenu.html","frmVisionMenu");
	}
}
function fnReject(){
	if(fnValidate('Reject')){
		fnSubmitForm("rejectVisionMenu.html","frmVisionMenu");
	}
}
function fnApprove(){
	if(fnValidate('Approve')){
		fnSubmitForm("approveVisionMenu.html","frmVisionMenu");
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
			$('#gridtableID > tbody').append('<tr id="'+intIndex+'" class="'+cls+'"><td align="center">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td></tr>');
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
    var td11 = document.createElement('td');
    
    if(intIndex % 2==0)
		e1.className  = 'row1';
    else
    	e1.className  = 'row2';
	
    td1.align='center';
    td2.align='left';
    td3.align='left';
    td4.align='center';
    td5.align='left';
    td6.align='left';
    td7.align='left';
    td8.align='left';
    td9.align='center';
    td10.align='center';
    td11.align='center';
    
    //checkbox.
    td1.innerHTML="<input class=checkbox type=checkbox name='chk" + intIndex + "' id='chk" + intIndex + "' >";     
    //Menu Sequence.
    td2.innerHTML=  " <input class=' x-form-text x-form-field' type='text' name='txtMenuSequence"+ intIndex + "' id='txtMenuSequence"+ intIndex + "' value='' style='text-align:right;width:88%' size=2 maxlength=2 onkeypress='return blockNonNumbers(this, event, false, false);' onBlur='fnIntDec(event, this);fnChangedRecord("+ intIndex +");' >";

    td3.innerHTML=  " <input class=' x-form-text x-form-field' type='text' name='txtParentSequence"+ intIndex + "' id='txtParentSequence"+ intIndex + "' value='' style='text-align:right;width:92%' size=2 maxlength=2 onkeypress='return blockNonNumbers(this, event, false, false);' onBlur='fnIntDec(event, this);fnChangedRecord("+ intIndex +");' >";
    //Menu Name
    td4.innerHTML= " <input class=' x-form-text x-form-field' type='text' name='txtMenuName"+ intIndex + "' id='txtMenuName"+ intIndex + "' value='' style='width:96.7%' size=42 maxlength=25 onBlur='fnChangedRecord("+ intIndex +");'>";
    //Menu Program
    td5.innerHTML= "<input class=' x-form-text x-form-field'   type='text' name='txtMenuProgram"+ intIndex + "' id='txtMenuProgram"+ intIndex + "' value='' style='width:96.4%' size=52 maxlength=30 onkeypress='return fnEnterAlphaNumberMenu(event, this);' onBlur='fnEnterAlphaNumberMenu(event, this);onChange=fnChangedRecord("+ intIndex +");'>";
	// Separator
    strInnerHtml = "<select class='chosen-select'  style='width:100%' name='lstSeparator"+ intIndex + "'  id='lstSeparator"+ intIndex + "' onChange=\"fnChangedRecord('"+ intIndex +"',this);\" size=1>";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code="select" /></option>";
    strInnerHtml = strInnerHtml + " <option value='Y'><message:message code='yes' javaScriptEscape='true' /></option>";
    strInnerHtml = strInnerHtml + " <option value='N'><message:message code='no' javaScriptEscape='true' /></option>";
    td6.innerHTML= strInnerHtml + " </select>";
   //Status
    strInnerHtml = "<select class='chosen-select' style='width:100%'  name='lstMenuStatus"+ intIndex + "'  id='lstMenuStatus"+ intIndex + "' onChange=\"fnChangedRecord('"+ intIndex +"',this);\" size=1>";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code="select" /></option>";
    <% for (int intidx = 0; intidx < arrListMenuStatus.size(); intidx++){%>
    	<%NumSubTabVb frNumTab = (NumSubTabVb) arrListMenuStatus.get(intidx);%>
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
    td7.innerHTML= strInnerHtml;
    strInnerHtml = "<select class='chosen-select' style='width:100%'  name='lstRecordIndicator"+ intIndex + "' id='lstRecordIndicator"+ intIndex + "' onChange=\"fnChangedRecord('"+ intIndex +"',this);\" size=1>";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code="select" /></option>";
    <% for (int intidx = 0; intidx < arrListRecordIndicator.size(); intidx++){%>
    	<%NumSubTabVb frNumTab = (NumSubTabVb) arrListRecordIndicator.get(intidx);%>
	    	strInnerHtml = strInnerHtml + "<option value = '<%=frNumTab.getNumSubTab()%>' ><%=frNumTab.getDescription()%></option>";
     <%}%>
    strInnerHtml = strInnerHtml + " </select>";
	td8.innerHTML= strInnerHtml;
	    //Maker
    td9.innerHTML= "<label type=text style='text-align:center;width: 50px;color:#000;' name='txtMaker" + intIndex + "' id='txtMaker" + intIndex + "'/>";
    //Verifier
    td10.innerHTML= "<label type=text style='text-align:center;width: 50px;color:#000;' name='txtVerifier" + intIndex + "' id='txtVerifier" + intIndex + "' />";
	if(enableA == true || enableA =="true"){
		td11.innerHTML=" <a  onClick='javascript:fnReviewView("+intIndex+");fnRevDrag();' style='cursor:hand;color:#4D6096;' href='#' name='Review"+intIndex+"'><message:message code='view' /></a>"; 
	}else{
    	td11.innerHTML= " <a  style='color: gray;'><message:message code='view' /></a>";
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
	e1.appendChild(td11);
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
		}else{
			tableObj.getElementsByTagName('tbody')[0].appendChild(e1);
		}
	}
 }

function fnExtraRecAdder(Obj){
    elename = '';
	var intidx = 0
	var check = 0;
	var intCount = document.frmVisionMenu.htxtoffset.value;
	for (intidx=intCount-1 ; intidx < intCount ; intidx++){
		check = 0;
		if ((document.getElementById("txtMenuSequence" + intidx).value == null || document.getElementById("txtMenuSequence" + intidx).value == "")){
	    	$.msgBox({
			    title:"<message:message code='menuSequence' javaScriptEscape='true' />",
			    content:"<message:message code='alertMenuSequence' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { document.getElementById("txtMenuSequence"+ intidx).focus(); }
			});
			return false;
	    }
	    if ((document.getElementById("txtParentSequence" + intidx).value == null || document.getElementById("txtParentSequence" + intidx).value == "")){
			$.msgBox({
			    title:"<message:message code='parentSequence' javaScriptEscape='true' />",
			    content:"<message:message code='alertParentSequence' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { document.getElementById("txtParentSequence"+ intidx).focus(); }
			});
			return false;
	    }
	    if ((document.getElementById("txtMenuName" + intidx).value == null || document.getElementById("txtMenuName" + intidx).value == "")){
			$.msgBox({
			    title:"<message:message code='menuName' javaScriptEscape='true' />",
			    content:"<message:message code='alertMenuName' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { document.getElementById("txtMenuName"+ intidx).focus(); }
			});
			return false;
	    }
	   	if ((document.getElementById("txtMenuProgram" + intidx).value == null || document.getElementById("txtMenuProgram" + intidx).value == "")){
			$.msgBox({
			    title:"<message:message code='menuProgram' javaScriptEscape='true' />",
			    content:"<message:message code='alertMenuProgram' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { document.getElementById("txtMenuProgram"+ intidx).focus(); }
			});			
			return false;
	    }
	   	if ((document.getElementById("lstSeparator" + intidx).value == null || document.getElementById("lstSeparator" + intidx).value == "-1")){
			document.getElementById("lstSeparator"+ intidx).value = 'N';
			$('#lstSeparator').trigger("liszt:updated");
	    }
	}
	intidx = intidx + 1;
	addControls(intidx-1,false,true);
	document.frmVisionMenu.htxtoffset.value = intidx;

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
	fnSubmitForm("queryVisionMenu.html","frmVisionMenu");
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
                    { width: "6%" },
                    { width: "9%" },
                    { width: "20%" },
                    { width: "20%" },
                    { width: "8%" },
                    { width: "8%" },
                    { width: "10%" },
                    { width: "6%" },
                    { width: "6%" },
                    { width: "8%" }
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

	<form method="POST" name="frmVisionMenu" id="frmVisionMenu">
	<input type="hidden" name="currentPage" id="txtCurrentPage" value="<%=vObjMain.getCurrentPage() %>"/>
	<input type="hidden" name="totalRows1" value="<%=vObjMain.getTotalRows() %>"/>
	<input type="hidden" name="internalStatus" id="txtInternalStatus" value="<%=vObjMain.getInternalStatus() %>"/>
	<input type="hidden" name="txtRecodCount" value="<%=intRecCount%>"/>
	<input type="hidden" name="isPagination" id="isPagination" value="false"/>
	<input type="hidden" id="htxtMenuGroup" value="<%=vObjMain.getMenuGroup()%>">
	<input type= "hidden" name="htxtoffset" value="<%=arrListMain.size()%>">
	<input type="hidden" name="screenTitle" id="screenTitle" value="123"/>
	<input type="hidden" name="menuSequence" id="txtMenuSequence" />
	<input type="hidden" name="parentSequence" id="txtParentSequence"/>
	<input type="hidden" name="menuName" id="txtMenuName"/>
	<input type="hidden" name="menuProgram" id="txtMenuProgram"/>
	<input type="hidden" name="separator" id="lstSeparator"/>
	<input type="hidden" name="menuStatus" id="lstMenuStatus"/>
	<input type="hidden" name="recordIndicator" id="lstRecordIndicator"/>
	<input type="hidden" id="idPreviousActionType" name="previousActionType"/>
	<input type="hidden" name="csrfPreventionSalt" id="txtCsrfPreventionSalt" value="<c:out value='${csrfPreventionSalt}'/>"/>
	
	  
	  <% if (vObjMain != null){%>
	  	<input type = "hidden" name = "htxtDateLastModified" value ="<%=vObjMain.getDateLastModified()%>">
	  <%}else{%>
	  	<input type = "hidden" name = "htxtDateLastModified" >
	  <%}%>
	  <% if (vObjMain != null){%>
	  <input type = "hidden" name = "htxtDateCreated" value ="<%=vObjMain.getDateCreation()%>">
	  <%}else{%>
	  <input type = "hidden" name = "htxtDateCreated">
	  <%}%>
	<table width="100%" style="padding-bottom: 0px;" cellspacing="0" cellpadding="0" border="0" id="tableID">
		<tr>
			<td style="width:120px;"><message:message code="menuGroup"/>&nbsp;<span style="color:red;">*</span></td>
			<td>
			  <select class='chosen-select' name="menuGroup" id="lstMenuGroup" size=1 style="width:150px;">
					<option name="menuGroup" value="-1"><message:message code="select" /></option>
			         <% for (Ctr = 0; Ctr < arrListMenuGroup.size(); Ctr++){
						vObjNumTab = (NumSubTabVb) arrListMenuGroup.get(Ctr);
						if (vObjMain.getMenuGroup()== vObjNumTab.getNumSubTab()){%>
						<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" ><%=vObjNumTab.getDescription().trim()%></option>
					<%}else{%>
						<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
					<%}}%>
				</select>
			</td>
			</tr>
		</table>
		
	   <table class="display" id="gridtableID">
            <thead>
                <tr>
				<th class="ui-state-default" nowrap><input class=checkbox type="checkbox" name="chkAll" id="chkAll" onClick="javascript:fnCheckAll('chkAll')"/></th>
				<th style="width:5%" class="ui-state-default" nowrap><message:message code="sequence"/></th>
		        <th style="width:9%" class="ui-state-default" nowrap><message:message code="parentSequence" /></th>
		        <th style="width:20%" class="ui-state-default" nowrap><message:message code="menuName" /></th>
		        <th style="width:20%" class="ui-state-default" nowrap><message:message code="menuProgram" />&nbsp;<font color="#FF0000">*</font></th>
		        <th style="width:8%" class="ui-state-default" nowrap><message:message code="separator" /></th>
		        <th style="width:8%" class="ui-state-default" nowrap><message:message code="status" /></th>  
		        <th style="width:10%" class="ui-state-default" nowrap><message:message code="recordIndicator" /></th>
		        <th style="width:6%" class="ui-state-default" nowrap><message:message code="maker" /></th>
		        <th style="width:6%" class="ui-state-default" nowrap><message:message code="verifier" /></th>
		        <th style="width:8%" class="ui-state-default" nowrap><message:message code="review" /></th>
                </tr>
            </thead>
			<tbody></tbody>
		</table>
<script>
<%if (actionType.equalsIgnoreCase("Clear") == false && arrListMain.size() > 0 ){%>
	document.frmVisionMenu.htxtoffset.value = <%=arrListMain.size()%>;
	<% int RecCount = arrListMain.size() >intDisplaySize ? intDisplaySize: arrListMain.size(); for (int intidx = 0; intidx < RecCount; intidx++){
		MenuVb frLvOffset = (MenuVb) arrListMain.get(intidx);%>
		<% if(intidx >0){ %> 
		<%-- changeAddImage('<%=intidx-1%>'); --%> 
		<%}%>
		<%if(frLvOffset.getRecordIndicator() == 1){
			if("S".equalsIgnoreCase(strSeverity) && !"QueryResults".equalsIgnoreCase(actionType)){%>
				addControls(<%=intidx%>,false,false);
			<%}else{%>
				addControls(<%=intidx%>,true,true);
			<%}%>
		<%}else{%>
			addControls(<%=intidx%>,false,true);
		<%}%>
        <%if (frLvOffset.isChecked()){ %>
        	document.getElementById("chk" + <%=intidx%>).checked = true;
         <%}%>
              <%if (frLvOffset.getMenuName().trim().indexOf("'") >= 0 ){%>
              		document.getElementById("txtMenuName" + <%=intidx%>).value = "<%=frLvOffset.getMenuName().trim()%>";
              <%}else if (frLvOffset.getMenuName().trim().indexOf("\"") >= 0) {%>
			document.getElementById("txtMenuName"+<%=intidx%>).value = "<%=frLvOffset.getMenuName()%>";              
              <%}else{%>
              		document.getElementById("txtMenuName"+<%=intidx%>).value = "<%=frLvOffset.getMenuName()%>";
              <%}%>
		document.getElementById("txtMenuProgram"+<%=intidx%>).value = "<%=frLvOffset.getMenuProgram() %>";
		<%String strMenuSequence=""; if(frLvOffset.getMenuSequence() <=0){strMenuSequence="";}else{strMenuSequence =String.valueOf(frLvOffset.getMenuSequence());}%>
		document.getElementById("txtMenuSequence"+<%=intidx%>).value = "<%=strMenuSequence%>";
		<%String strMenuSequence1=""; if(frLvOffset.getParentSequence() <=0){strMenuSequence1="";}else{strMenuSequence1 =String.valueOf(frLvOffset.getParentSequence());}%>		
		document.getElementById("txtParentSequence"+<%=intidx%>).value = "<%=strMenuSequence1%>";
		document.getElementById("lstSeparator"+<%=intidx%>).value = "<%=frLvOffset.getSeparator() %>";
		<%if(frLvOffset.getMenuStatus()!=-1){%>
			document.getElementById("lstMenuStatus"+<%=intidx%>).value = "<%=frLvOffset.getMenuStatus()%>";
		<%}if (frLvOffset.getRecordIndicator()!=-1){%>
			 document.getElementById("htxtnewflag" + <%=intidx%>).value="<%=frLvOffset.isNewRecord()%>";
             document.getElementById("lstRecordIndicator" + <%=intidx%>).value = "<%=frLvOffset.getRecordIndicator()%>";
		<%}%>
		document.getElementById("htxtdatabasestatus" + <%=intidx%>).value="<%=frLvOffset.getMenuStatus()%>";
		document.getElementById("htxtdatabaserecodindicator" + <%=intidx%>).value="<%=frLvOffset.getRecordIndicator()%>";
		document.getElementById("htxtDateLastModified"+<%=intidx%>).value = "<%=frLvOffset.getDateLastModified()%>";
		<% if (frLvOffset.getMaker() != 0){%>
		document.getElementById("txtMaker" + <%=intidx%>).innerHTML = "<%=frLvOffset.getMaker()%>";	<%}%>
		<% if (frLvOffset.getVerifier() != 0){%>
			document.getElementById("txtVerifier" + <%=intidx%>).innerHTML = "<%=frLvOffset.getVerifier()%>";<%}%>
		<% if (frLvOffset.getMenuName().trim().length() > 0){%>
			document.getElementById("htxtstatus" + <%=intidx%>).value = "0";
		<%}else{%>
			document.getElementById("htxtstatus" + <%=intidx%>).value = "-1";
		<%}%>
		document.getElementById("htxtDateCreated"+<%=intidx%>).value = "<%=frLvOffset.getDateCreation()%>";
        <%if ((strResult != null) && (strResult.length() > 0) && "M".equalsIgnoreCase(strSeverity) && "query".equalsIgnoreCase(actionType)){ %>
        	document.getElementById("htxtaddflag" + <%=intidx%>).value="-1";
        <%}else{%>
        	document.getElementById("htxtaddflag" + <%=intidx%>).value="0";
		<%}%>
        document.getElementById("htxtMaker" + <%=intidx%>).value =  "<%=frLvOffset.getMaker()!=0?""+frLvOffset.getMaker():""%>";
        document.getElementById("htxtVerifier" + <%=intidx%>).value = "<%=frLvOffset.getVerifier()!=0?""+frLvOffset.getVerifier():""%>";		
	<%}
	if(intRecCount < 20){
		for(intRecCount=intRecCount+1;intRecCount<21;intRecCount++){
		%>
		$('#gridtableID > tbody').append('<tr id="<%=intRecCount-1%>" <%if(intRecCount%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>><td align="center">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td></tr>');
	<%}}
}else {%>
createControls(20, addProfile);
<%}%>
</script>

<% if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length() > 0){
	if("F".equalsIgnoreCase(strSeverity)){%>
		<script>
		actionType = '<%=ValidationUtil.isValid(vObjMain.getPreviousActionType())? vObjMain.getPreviousActionType() : actionType%>';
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
			var limit = document.frmVisionMenu.elements.length;
			for (i=0;i<limit;i++) {
				document.frmVisionMenu.elements[i].disabled = true;
			}
			var intCount = document.frmVisionMenu.htxtoffset.value;
			for (intidx=0 ; intidx < intCount ; intidx++){			
				/* changeAddImage(intidx); */
			}
			document.getElementById("divMakerVerifier").style.display='none';
		</script>
<%}}

if(!"Clear".equalsIgnoreCase(actionType) && ("S".equalsIgnoreCase(strSeverity))){%>
<script language="JavaScript">
	disableKeyFields(true);
</script>
<%}%>
<script type="text/javascript">
	document.getElementById('idPreviousActionType').value = actionType;
</script>
<div width="100%" id="divMakerVerifier">

	<div id="addRowGrid">
		<a href="#" title="Add Row" onclick="javascript:fnExtraRecAdder(this);" class="msgButton" style="text-decoration:none;margin:0px !important;border-radius:0px !important;"><message:message code="addRow"/></a>
	</div>
	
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
		<span class="wowwindow-title"><message:message code='menuMaintanceQuery' /></span>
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