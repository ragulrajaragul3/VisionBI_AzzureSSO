<%@page import="com.vision.util.CommonUtils"%>
<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@include file="taglib_includes.jsp" %>
<%@include file="MagnifierFunction.jsp"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
 <%@page import="com.vision.util.Constants"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.wb.MenuWb"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.vb.MgtRemapsVb"%>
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
  	ArrayList<MgtRemapsVb> mergeTableList     = null;
  	String strMakerName       = "";
	String strVerifierName    = "";
	NumSubTabVb vObjNumTab   = null;
	MgtRemapsVb vObjMain = null;
	ExceptionCode exceptionCode = null;
	ArrayList<NumSubTabVb> arrListCcyRatesMonthlyStatus = null;
	ArrayList<NumSubTabVb> arrListRecordIndicator = null;
	int queryPopupLength = -1;
	if(session.getAttribute("QueryPopupResult")!=null){
		String listResult =(String) session.getAttribute("QueryPopupResult");
		queryPopupLength = Integer.parseInt(listResult);
	}	
	if(httpses.getAttribute("pageLoadValues") != null){
		List list = (ArrayList)httpses.getAttribute("pageLoadValues");	
		if (list != null && list.size()>0){
			arrListCcyRatesMonthlyStatus = (ArrayList) list.get(0);
			arrListRecordIndicator = (ArrayList) list.get(1);
		}
	}
	if("Clear".equalsIgnoreCase(actionType)){
		mergeTableList = new ArrayList();
		vObjMain = new MgtRemapsVb();
		mergeTableList.add(vObjMain);
	}
	if(request.getAttribute("QueryResults") != null){
		List queryList = (ArrayList)request.getAttribute("QueryResults");
		actionType = (String)queryList.get(0);
		exceptionCode = (ExceptionCode)queryList.get(1);
		vObjMain = (MgtRemapsVb)exceptionCode.getOtherInfo();
		if(exceptionCode.getErrorCode() == 1){
			strSeverity = "S";
			mergeTableList = (ArrayList)exceptionCode.getResponse(); 
		}else{
			strSeverity = "F";
			strResult = exceptionCode.getErrorMsg(); 
		}
		intRecCount = mergeTableList.size();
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
		vObjMain = (MgtRemapsVb)exceptionCode.getOtherInfo();
		actionType = exceptionCode.getActionType();
		mergeTableList = (ArrayList)exceptionCode.getResponse();
		intRecCount = mergeTableList.size();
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
screenVerificationReqd = '<%=vObjMain.isVerificationRequired()%>';
actionType = '<%=actionType%>';
dynamicRowsSize = '<%=mergeTableList.size()%>';
var intInitIndex = <%if(mergeTableList.size()<=0){%>0<%}else{%><%=mergeTableList.size() > intDisplaySize ? intDisplaySize : mergeTableList.size()-1 %><%}%>;
window.history.forward(-1);
function disableKeyFields(booleanValue){	
	document.frmMgtRemaps.txtYear.disabled = booleanValue;
	for( i=0;i <= intInitIndex; i++){
		if($('#htxtnewflag'+i).val()!="true"){
		document.getElementById("txtOldMgtReference"+i).disabled = booleanValue;
		document.getElementById("txtNewMgtReference"+i).disabled = booleanValue;
		document.getElementById("lstRecordIndicator"+i).disabled = booleanValue;
		$('#lstRecordIndicator'+ i).trigger("liszt:updated");
		document.getElementById("lstPostedFlag"+i).disabled = booleanValue;
		$('#lstPostedFlag'+ i).trigger("liszt:updated");
		if(booleanValue){
			$("#imgOldSeq"+i).removeAttr('onclick');
			$("#imgOldSeq"+i).css('cursor','default');
			$("#imgOldSeq"+i).css('display','none');
		}else if(!booleanValue){
			$("#imgOldSeq"+i).attr("onclick","fnOldMgtReference('txtOldMgtReference"+ i + "', '','txtYear', '<message:message code='mgtReference'/>')");
			$("#imgOldSeq"+i).css('cursor','pointer');
			$("#imgOldSeq"+i).css('display','inline-block');
		}	
	}
	}
}
function fnSubmitPP(){
	var output=document.getElementById('lightcontent').innerHTML;
	sessionStorage.setItem("popup",output);
	disableKeyFields(false);
	enableFormItems(false);
	document.frmMgtRemaps.txtMainPageTotalRows.value = 0;
	document.frmMgtRemaps.txtMainPageInternalStatus.value = 0;
	fnSubmitForm("queryMgtRemaps.html","frmMgtRemaps");
}
function fnCopy(){
	document.getElementById('idPreviousActionType').value = 'Copy';
	setDynaProfile(dynamicRowsSize, 'Copy',screenVerificationReqd,currentMaker, pAdd, pModify, pDelete, pInquiry, pVerification);
	disableKeyFields(false);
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
		document.frmMgtRemaps.txtOldMgtReference.value = document.getElementById('txtOldMgtReference0').value;
		document.frmMgtRemaps.txtNewMgtReference.value = document.getElementById('txtNewMgtReference0').value;
		document.frmMgtRemaps.lstPostedFlag.value = document.getElementById('lstPostedFlag0').value;
		document.frmMgtRemaps.txtPostedDate.value = document.getElementById('txtPostedDate0').value;
		document.frmMgtRemaps.lstRecordIndicator.value = document.getElementById('lstRecordIndicator0').value;
		$("#txtCsrfPreventionSalt").prop("disabled",false);
		fnSubmitForm("queryMgtRemaps.html","frmMgtRemaps");	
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
		document.frmMgtRemaps.txtOldMgtReference.value = document.getElementById('txtOldMgtReference0').value;
		document.frmMgtRemaps.txtNewMgtReference.value = document.getElementById('txtNewMgtReference0').value;
		document.frmMgtRemaps.lstPostedFlag.value = document.getElementById('lstPostedFlag0').value;
		document.frmMgtRemaps.txtPostedDate.value = document.getElementById('txtPostedDate0').value;
		document.frmMgtRemaps.lstRecordIndicator.value = document.getElementById('lstRecordIndicator0').value;
		queryString = $("#frmMgtRemaps").serialize();
	    if(ajx_req1){
		  	ajx_req1.abort();
	   	}
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'queryPopupMgtRemaps.html?'+queryString,
		 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		 	 beforeSend: function (){
				 document.getElementById('lightcontent').style.display='none';
				document.getElementById('fadecontent').style.display='none';
            		 showProgressBar();
         	  }, complete: function (){
		          	hideProgressBar();
		        	document.getElementById('lightcontent').style.display='block';
					document.getElementById('fadecontent').style.display='block';		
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
				 	 sessionStorage.setItem("popup",output);
				 	 $('#lightcontent').html(output);
			      }else{
			 		  $('#lightcontent').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/></p>');
			      }
	 			}
		  });
}
function fnReviewView(intIndex){
	var year = document.getElementById('txtYear').value;
	var oldSeq = document.getElementById('txtOldMgtReference'+intIndex).value;
	var newSeq = document.getElementById('txtNewMgtReference'+intIndex).value;
	var saltToken = "<c:out value='${csrfPreventionSalt}'/>";	
	var queryString='';
	queryString=queryString+'OldMgtReference='+oldSeq;
	queryString=queryString+'&NewMgtReference='+newSeq;
	queryString=queryString+'&year='+year;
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
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'reviewMgtRemaps.html?'+queryString,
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
	fnSubmitForm("clearMgtRemaps.html","frmMgtRemaps");
}
function fnValidate(operation){
	if(!stringHasValue(document.getElementById('txtYear').value)){
		showAlert("<message:message code='year' javaScriptEscape='true' />", "<message:message code='alertPleaseEnterValueForYear' javaScriptEscape='true' />", 'error', 'txtYear');		
		return false;
	}
	if ((parseInt(document.getElementById('txtYear').value))<=1900 || parseInt(document.getElementById('txtYear').value)>=2100){
		showAlert("<message:message code='year' javaScriptEscape='true' />", "<message:message code='alertPleaseEnterValidYea,YearMustBeWithin' javaScriptEscape='true' />", 'error', 'txtYear');		
		return false;
	}
	var flag = false;
	var intCount = document.frmMgtRemaps.htxtoffset.value;
	for (intidx=0 ; intidx < intCount ; intidx++){
		if(document.getElementById("chk"+intidx).checked){
			flag = true;
			if(!fnDoValidate(intidx)){return false;};
			if(!fnValidateDynamicScreensLocal(operation, pVerification,  currentMaker, "lstRecordIndicator"+ intidx, "txtMaker"+ intidx)){return false;};
		}
	}
	if(flag == false){
		showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertatleastonerow' javaScriptEscape='true' />", 'error', '');
		return false;
	}
	return true;
}
function fnDoValidate(intidx){
    if (!stringHasValue(document.getElementById('txtOldMgtReference'+ intidx).value)){
    	showAlert("<message:message code='oldReference' javaScriptEscape='true' />", "<message:message code='alertOldReference' javaScriptEscape='true' />", 'error', "txtOldMgtReference"+ intidx);
		return false;
    }
    if (!stringHasValue(document.getElementById('txtNewMgtReference'+ intidx).value)){
    	showAlert("<message:message code='newReference' javaScriptEscape='true' />", "<message:message code='alertNewReference' javaScriptEscape='true' />", 'error', "txtNewMgtReference"+ intidx);        
		return false;
    }
    if (document.getElementById('lstPostedFlag'+ intidx).value == -1){
    	document.getElementById('lstPostedFlag'+ intidx).value = 'N';
    	$('#lstPostedFlag'+ intidx).trigger("liszt:updated");
    }
	return true;
}
function fnValidateDynamicScreensLocal(operation, verificationRequired, currentMaker,lstRecordIndicator,txtMaker){
	var recordInd = document.getElementById(lstRecordIndicator).value;
	var maker =  document.getElementById(txtMaker).innerHTML;
	if(operation == 'Modify'){
		if(recordInd == 3){
			$.msgBox({
			    title:"<message:message code='recordIndicator' javaScriptEscape='true' />",
			    content:"<message:message code='alertDeletePendingrecordscannotbemodified' javaScriptEscape='true' />",
			    type:"error"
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
	}else if(operation == 'Delete'){
		if(recordInd != 0){
			$.msgBox({
				title:"<message:message code='status' javaScriptEscape='true' />",
			    content:"<message:message code='alertOnlyApprovedRecordsCanBeDeleted' javaScriptEscape='true' />",
			    type:"error"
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
	}
return true;
}
function fnAdd(){
	if(fnValidate('Add')){
		fnSubmitForm("addMgtRemaps.html","frmMgtRemaps");
	}
}
function fnModify(){
	if(fnValidate('Modify')){
		fnSubmitForm("modifyMgtRemaps.html","frmMgtRemaps");
	}
}
function fnDelete(){
	if(fnValidate('Delete')){
		fnSubmitForm("deleteMgtRemaps.html","frmMgtRemaps");
	}
}
function fnReject(){
	if(fnValidate('Reject')){
		fnSubmitForm("rejectMgtRemaps.html","frmMgtRemaps");
	}
}
function fnApprove(){
	if(fnValidate('Approve')){
		fnSubmitForm("approveMgtRemaps.html","frmMgtRemaps");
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
			$('#gridtableID > tbody').append('<tr id="'+intIndex+'" class="'+cls+'"><td align="center">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td></tr>');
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
    td7.align='center';
    td8.align='center';
    td9.align='center';
    
    td1.innerHTML="<input class=checkbox type=checkbox name='chk" + intIndex + "' id='chk" + intIndex + "' >";     
    strInnerHtml = strInnerHtml +"<input class='x-form-text x-form-field' type='text' name='txtOldMgtReference"+ intIndex + "' id='txtOldMgtReference"+ intIndex + "' value='' style='width:80%;text-transform:uppercase;' size=80 maxlength=8 onkeypress='return fnEnterAlphaNumber(event, this);' onkeyup='return fnEnterAlphaNumber(event, this);' onBlur='fnChangedRecord("+ intIndex +");'>";
    strInnerHtml = strInnerHtml +"&nbsp;<img src='images/nav_screen_23.png' class='magimg' id='imgOldSeq"+intIndex+"' onClick=\"fnOldMgtReference('txtOldMgtReference"+ intIndex + "', '','txtYear', '<message:message code='mgtReference'/>')\" style='cursor:pointer;' >";
    td2.innerHTML= strInnerHtml;

	td3.innerHTML=  " <input class=' x-form-text x-form-field' type='text' name='txtNewMgtReference"+ intIndex + "' id='txtNewMgtReference"+ intIndex + "' value='' style='width:96.7%;text-transform:uppercase;' size=70 maxlength=8 onkeypress='return fnEnterAlphaNumber(event, this);' onkeyup='return fnEnterAlphaNumber(event, this);' onBlur='fnChangedRecord("+ intIndex +");'>";

    strInnerHtml = " <select class='chosen-select' style='width:100%' name='lstPostedFlag"+ intIndex + "'  id='lstPostedFlag"+ intIndex + "' onChange=\"fnChangedRecord('"+ intIndex +"',this);\" size=1>";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code='select'/></option>";
    strInnerHtml = strInnerHtml + " <option value='Y'><message:message code='yes'/></option>";
    strInnerHtml = strInnerHtml + " <option value='N'><message:message code='no'/></option>";
    strInnerHtml = strInnerHtml + " </select>";
    td4.innerHTML= strInnerHtml;
    	
	td5.innerHTML= " <input class='postedDate' readonly='readonly' type='text' name='txtPostedDate"+ intIndex + "' id='txtPostedDate"+ intIndex + "' value='' style='width:95.5%;margin-top:-1px' size=42 maxlength=25 onBlur='fnChangedRecord("+ intIndex +");'>";

    strInnerHtml = " <select class='chosen-select'  style='width:100%' name='lstRecordIndicator"+ intIndex + "' id='lstRecordIndicator"+ intIndex + "' onChange=\"fnChangedRecord('"+ intIndex +"',this);\" size=1>";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code='select'/></option>";
    <% for (int intidx = 0; intidx < arrListRecordIndicator.size(); intidx++){%>
    	<%NumSubTabVb frNumTab = (NumSubTabVb) arrListRecordIndicator.get(intidx);%>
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
    td7.innerHTML= "<label type=text style='text-align:center;width: 50px;color:#000;' name='txtMaker" + intIndex + "' id='txtMaker" + intIndex + "'/>";
    td8.innerHTML= "<label type=text style='text-align:center;width: 50px;color:#000;' name='txtVerifier" + intIndex + "' id='txtVerifier" + intIndex + "' />";
	if(enableA == true || enableA =="true"){
		td9.innerHTML="<a onClick='javascript:fnReviewView("+intIndex+");fnRevDrag();' style='cursor:hand;color:#4D6096;' href='#' name='Review"+intIndex+"'><message:message code='view' /></a>"; 
	}else{
    	td9.innerHTML="<a style='color: gray;'><message:message code='view' /></a>";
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
	var intCount = document.frmMgtRemaps.htxtoffset.value;
	for (intidx=intCount-1 ; intidx < intCount ; intidx++){
		check = 0;
		if(!fnDoValidate(intidx)){return false;};
	}
	intidx = intidx + 1;
	addControls(intidx-1,false,true);
	document.frmMgtRemaps.htxtoffset.value = intidx;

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
	 $(function() {
		var intCount = document.frmMgtRemaps.htxtoffset.value;
		for (intidx=0 ; intidx < intCount ; intidx++){
			$('.postedDate').datepick();
		}		
	}); 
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
	fnSubmitForm("queryMgtRemaps.html","frmMgtRemaps");
}
function enableFormItems(booleanValue){
	var limit = document.frmMgtRemaps.elements.length;
	for (i=0;i<limit;i++) {
		document.frmMgtRemaps.elements[i].disabled = booleanValue;
	}
	var intCount = document.frmMgtRemaps.htxtoffset.value;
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
                  { width: "15%" },
                  { width: "15%" },
                  { width: "12%" },
                  { width: "12%" },
                  { width: "15%" },
                  { width: "8%" },
                  { width: "8%" },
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
<form method="POST" name="frmMgtRemaps" id="frmMgtRemaps">
	<input type="hidden" name="MainPageInternalStatus" id="txtMainPageInternalStatus" value="<%=vObjMain.getInternalStatus() %>"/>
	<input type="hidden" name="MainPageCurrentPage" id="txtMainPageCurrentPage" value="<%=vObjMain.getCurrentPage() %>"/>
	<input type="hidden" name="MainPageTotalRows" id="txtMainPageTotalRows" value="<%=vObjMain.getTotalRows() %>"/>
	<input type="hidden" name="txtRecodCount" value="<%=intRecCount%>"/>
	<input type="hidden" name="isPagination" id="isPagination" value="false"/>
	<input type= "hidden" name="htxtoffset" value="<%=mergeTableList.size()%>">
	<input type="hidden" name="oldMgtReference" id="txtOldMgtReference" value="<%=vObjMain.getOldMgtReference()%>"/>
	<input type="hidden" name="newMgtReference" id="txtNewMgtReference" value="<%=vObjMain.getNewMgtReference()%>"/>
	<input type="hidden" name="postedFlag" id="lstPostedFlag" value="<%=vObjMain.getPostedFlag()%>"/>
	<input type="hidden" name="postedDate" id="txtPostedDate" value="<%=vObjMain.getPostedDate()%>"/>
	<input type="hidden" name="recordIndicator" id="lstRecordIndicator" value="<%=vObjMain.getRecordIndicator()%>"/>
	<input type="hidden" id="idPreviousActionType" name="previousActionType"/>	
	<input type="hidden" name="csrfPreventionSalt" id="txtCsrfPreventionSalt" value="<c:out value='${csrfPreventionSalt}'/>"/>
	
	<table width="25%" cellspacing="0" cellpadding="0" border="0" id="tableID">
		<tr>
			<td><message:message code="year" />&nbsp;<span style="color:red;">*</span></td>
			<td>
				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="year" style="width: 100px;text-align: right;"
				maxlength="4" id="txtYear" value="<%=vObjMain.getYear()%>" onkeypress="return blockNonNumbers(this, event, false, false);" onBlur="fnOnlyInt(event, this);">
			</td>
		</tr>
	 </table>
	 <table class="display" id="gridtableID">
            <thead>
                <tr>
	              	<th class="ui-state-default" nowrap><input class=checkbox type="checkbox" name="chkAll" id="chkAll" onClick="javascript:fnCheckAll('chkAll')"/></th>
					<th style="width: 15%" class="ui-state-default" nowrap><message:message code="oldMgtReference"/>&nbsp;<font color="#FF0000">*</font></th>
			        <th style="width: 15%" class="ui-state-default" nowrap><message:message code="newMgtReference" />&nbsp;<font color="#FF0000">*</font></th>
			        <th style="width: 12%" class="ui-state-default" nowrap><message:message code="postedFlag" /></th>
			        <th style="width: 12%" class="ui-state-default" nowrap><message:message code="postedDate" /></th>
			        <th style="width: 15%" class="ui-state-default" nowrap><message:message code="recordIndicator" /></th>
			        <th style="width: 8%" class="ui-state-default" nowrap><message:message code="maker" /></th>
			        <th style="width: 8%" class="ui-state-default" nowrap><message:message code="verifier" /></th>
			        <th style="width: 8%" class="ui-state-default" nowrap><message:message code="review" /></th>
	             </tr>
            </thead>
			<tbody></tbody>
		</table>
<script>
<%if (actionType.equalsIgnoreCase("Clear") == false && mergeTableList.size() > 0 ){%>
	document.frmMgtRemaps.htxtoffset.value = <%=mergeTableList.size()%>
	<%int intidx = 0;
	for(MgtRemapsVb mgtRemapsVb : mergeTableList){
		if(intidx >0){ %> 
			<%-- changeAddImage('<%=intidx-1%>'); --%> 
		<%}%>
		<%if(mgtRemapsVb.getRecordIndicator() == 1){
			if("S".equalsIgnoreCase(strSeverity) && !"QueryResults".equalsIgnoreCase(actionType)){%>
				addControls(<%=intidx%>,false,false);
			<%}else{%>
				addControls(<%=intidx%>,true,true);
			<%}%>
		<%}else{%>
			addControls(<%=intidx%>,false,true);
		<%}
			if (mgtRemapsVb.isChecked()){ %>
        	document.getElementById("chk" + <%=intidx%>).checked = true;
         <%}%>
			document.getElementById("txtOldMgtReference"+<%=intidx%>).value = "<%=mgtRemapsVb.getOldMgtReference() %>";			
			document.getElementById("txtNewMgtReference"+<%=intidx%>).value = "<%=mgtRemapsVb.getNewMgtReference()%>";
			document.getElementById("lstPostedFlag"+<%=intidx%>).value = "<%=mgtRemapsVb.getPostedFlag()%>";
			document.getElementById("txtPostedDate"+<%=intidx%>).value = "<%=mgtRemapsVb.getPostedDate()%>";
			document.getElementById("htxtnewflag" + <%=intidx%>).value="<%=mgtRemapsVb.isNewRecord()%>";
            document.getElementById("lstRecordIndicator" + <%=intidx%>).value = "<%=mgtRemapsVb.getRecordIndicator()%>";
     		document.getElementById("htxtdatabaserecodindicator" + <%=intidx%>).value="<%=mgtRemapsVb.getRecordIndicator()%>";
     		document.getElementById("htxtDateLastModified"+<%=intidx%>).value = "<%=mgtRemapsVb.getDateLastModified()%>";
     		document.getElementById("txtMaker" + <%=intidx%>).innerHTML = "<%=mgtRemapsVb.getMaker()!=0?""+mgtRemapsVb.getMaker():""%>";
     		document.getElementById("txtVerifier" + <%=intidx%>).innerHTML = "<%=mgtRemapsVb.getVerifier()!=0?""+mgtRemapsVb.getVerifier():""%>";
     		document.getElementById("htxtDateCreated"+<%=intidx%>).value = "<%=mgtRemapsVb.getDateCreation()%>";
			document.getElementById("htxtMaker" + <%=intidx%>).value =  "<%=mgtRemapsVb.getMaker()!=0?""+mgtRemapsVb.getMaker():""%>";
			document.getElementById("htxtVerifier" + <%=intidx%>).value = "<%=mgtRemapsVb.getVerifier()!=0?""+mgtRemapsVb.getVerifier():""%>";		
	<%intidx++;
	}
	if(intRecCount < 20){
		for(intRecCount=intRecCount+1;intRecCount<21;intRecCount++){
		%>
		$('#gridtableID > tbody').append('<tr id="<%=intRecCount-1%>" <%if(intRecCount%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>><td align="center">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td></tr>');
	<%}}
}else {%>
	createControls(20, addProfile);
<%}%>
$(function() {
	var intCount = document.frmMgtRemaps.htxtoffset.value;
	for (intidx=0 ; intidx < intCount ; intidx++){
		$('.postedDate').datepick();
	}		
});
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
			document.frmMgtRemaps.txtMainPageTotalRows.value = 0;
			showAlert("<message:message code='success' javaScriptEscape='true' />", "<%=strResult%>", '', '');
			enableFormItems(true);
			document.getElementById("divMakerVerifier").style.display='none';
		</script>
<%}}
if((vObjMain.getTotalRows() > 0 && "S".equalsIgnoreCase(strSeverity)) || ("F".equalsIgnoreCase(strSeverity) && actionType!="Clear" && actionType!="Add")){ %>
<script type="text/javascript">
	disableKeyFields(true);
</script>
<%}%>
<script type="text/javascript">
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
		<div class="minimize" title="<message:message code="clickToMinimize"/>" style="margin-top:5px;cursor:pointer;" id="show_hide"></div>
		<span class="wowwindow-title"><message:message code="mgtRemapsQuery" /></span>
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