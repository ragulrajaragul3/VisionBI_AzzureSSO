<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@include file="taglib_includes.jsp" %>
<%@include file="MagnifierFunction.jsp"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
 <%@page import="com.vision.util.Constants"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.wb.MenuWb"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.vb.RsAccessVb"%>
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
  	int pageSize = 20;
  	HttpSession httpses       = request.getSession();
  	ArrayList<RsAccessVb> rsAccessList     = null;
  	String strMakerName       = "";
	String strVerifierName    = "";
	NumSubTabVb vObjNumTab   = null;
	RsAccessVb vObjMain = null;
	ExceptionCode exceptionCode = null;
	ArrayList<NumSubTabVb> arrListRsAccessStatus = null;
	ArrayList<AlphaSubTabVb> arrListUserGroup = null;
	ArrayList<AlphaSubTabVb> arrListCategory = null;
	ArrayList<RsAccessVb> arrListSubCategory = null;
	ArrayList<AlphaSubTabVb> arrListReportId = null;
	ArrayList<AlphaSubTabVb> arrListUserProfile = null;
	ArrayList<NumSubTabVb> arrListRecordIndicator = null;
	int queryPopupLength = -1;
	if(session.getAttribute("QueryPopupResult")!=null){
		String listResult =(String) session.getAttribute("QueryPopupResult");
		queryPopupLength = Integer.parseInt(listResult);
	}	
	if(httpses.getAttribute("pageLoadValues") != null){
		List list = (ArrayList)httpses.getAttribute("pageLoadValues");	
		if (list != null && list.size()>0){
			arrListRsAccessStatus = (ArrayList) list.get(0);
			arrListRecordIndicator = (ArrayList) list.get(1);
			arrListCategory = (ArrayList) list.get(2);
			arrListSubCategory = (ArrayList) list.get(3);
			arrListUserGroup  = (ArrayList) list.get(4);
			arrListUserProfile = (ArrayList) list.get(5);
		}
	}
	if("Clear".equalsIgnoreCase(actionType)){
		rsAccessList = new ArrayList();
		vObjMain = new RsAccessVb();
		rsAccessList.add(vObjMain);
	}
	if(request.getAttribute("QueryResults") != null){
		List queryList = (ArrayList)request.getAttribute("QueryResults");
		actionType = (String)queryList.get(0);
		exceptionCode = (ExceptionCode)queryList.get(1);
		vObjMain = (RsAccessVb)exceptionCode.getOtherInfo();
		if(exceptionCode.getErrorCode() == 1){
			strSeverity = "S";
			rsAccessList = (ArrayList)exceptionCode.getResponse(); 
		}else{
			strSeverity = "F";
			strResult = exceptionCode.getErrorMsg(); 
		}
		intRecCount = rsAccessList.size();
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
		vObjMain = (RsAccessVb)exceptionCode.getOtherInfo();
		actionType = exceptionCode.getActionType();
		rsAccessList = (ArrayList)exceptionCode.getResponse();
		intRecCount = rsAccessList.size();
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
actionSeverity = '<%=strSeverity%>';
screenVerificationReqd = '<%=vObjMain.isVerificationRequired()%>';
actionType = '<%=actionType%>';
dynamicRowsSize = '<%=rsAccessList.size()%>';
var intInitIndex = <%if(rsAccessList.size()<=0){%>0<%}else{%><%=rsAccessList.size() > intDisplaySize ? intDisplaySize : rsAccessList.size()-1 %><%}%>;
window.history.forward(-1);
function disableKeyFields(booleanValue){	
	document.frmRsAccess.lstUserProfile.disabled = booleanValue;
	$('#lstUserProfile').trigger("liszt:updated");
	document.frmRsAccess.lstUserGroup.disabled = booleanValue;
	$('#lstUserGroup').trigger("liszt:updated");
	for( i=0;i <= intInitIndex; i++){
		if($('#htxtnewflag'+i).val()!="true"){
			document.getElementById("lstReportCategory"+i).disabled = booleanValue;
			$('#lstReportCategory'+i).trigger("liszt:updated");
			document.getElementById("lstSubCategory"+i).disabled = booleanValue;
			$('#lstSubCategory'+i).trigger("liszt:updated");
			document.getElementById("lstReportId"+i).disabled = booleanValue;
			$('#lstReportId'+i).trigger("liszt:updated");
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
	document.frmRsAccess.txtMainPageTotalRows.value = 0;
	document.frmRsAccess.txtMainPageInternalStatus.value = 0;
	fnSubmitForm("queryRsAccess.html","frmRsAccess");
}
function fnCopy(){
	document.getElementById('idPreviousActionType').value = 'Copy';
	setDynaProfile(dynamicRowsSize, 'Copy',screenVerificationReqd,currentMaker, pAdd, pModify, pDelete, pInquiry, pVerification);
	disableKeyFields(false);
	$("#divMakerVerifier > table").css('display','none');
 	$("#divMakerVerifier > hr").css('display','none');
	var intCount = document.frmRsAccess.htxtoffset.value;
	for (intidx=0 ; intidx < intCount ; intidx++){
		document.getElementById("txtMaker" +intidx).innerHTML = "";
		document.getElementById("txtVerifier" +intidx).innerHTML = "";
	}
}
var ajx_req1;
function fnQuery(){
		$("#txtCsrfPreventionSalt").prop("disabled",false);
	<%if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length()>0){%>
		sessionStorage.removeItem("popup");
		disableKeyFields(false);
		enableFormItems(false);
		document.frmRsAccess.lstReportCategory.value = document.getElementById('lstReportCategory0').value;
		document.frmRsAccess.lstSubCategory.value = document.getElementById('lstSubCategory0').value;
		document.frmRsAccess.lstReportId.value = document.getElementById('lstReportId0').value;
		document.frmRsAccess.lstRsAccessStatus.value = document.getElementById('lstRsAccessStatus0').value;
		document.frmRsAccess.lstRecordIndicator.value = document.getElementById('lstRecordIndicator0').value;
		fnSubmitForm("queryRsAccess.html","frmRsAccess");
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
	document.frmRsAccess.lstReportCategory.value = document.getElementById('lstReportCategory0').value;
	document.frmRsAccess.lstSubCategory.value = document.getElementById('lstSubCategory0').value;
	document.frmRsAccess.lstReportId.value = document.getElementById('lstReportId0').value;
	document.frmRsAccess.lstRsAccessStatus.value = document.getElementById('lstRsAccessStatus0').value;
	document.frmRsAccess.lstRecordIndicator.value = document.getElementById('lstRecordIndicator0').value;
	queryString = $("#frmRsAccess").serialize();
    if(ajx_req1){
	  	ajx_req1.abort();
   	}
    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'queryPopupRsAccess.html?'+queryString,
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
	var userProfile = document.getElementById('lstUserProfile').value;
	var userGroup = document.getElementById('lstUserGroup').value;
	var reportCategory = document.getElementById('lstReportCategory'+intIndex).value;
	var subCategory = document.getElementById('lstSubCategory'+intIndex).value;
	var reportId = document.getElementById('lstReportId'+intIndex).value;
		var saltToken = "<c:out value='${csrfPreventionSalt}'/>"
	if(reportId == 'NA') reportId = '';
	var queryString='';
	queryString=queryString+'userProfile='+userProfile;
	queryString=queryString+'&userGroup='+userGroup;
	queryString=queryString+'&reportCategory='+reportCategory;
	queryString=queryString+'&subCategory='+subCategory;
	queryString=queryString+'&reportId='+reportId;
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
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'reviewRsAccess.html?'+queryString,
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
	fnSubmitForm("clearRsAccess.html","frmRsAccess");
}
function fnValidate(operation){
	if (document.getElementById("lstUserGroup").value == '-1'){
		showAlert("<message:message code='userGroup' javaScriptEscape='true' />", "<message:message code='alertUserGroup' javaScriptEscape='true' />", 'error', 'lstUserGroup');		
		return false;
	}
	if (document.getElementById("lstUserProfile").value == '-1'){
		showAlert("<message:message code='userProfile' javaScriptEscape='true' />", "<message:message code='alertUserProfile' javaScriptEscape='true' />", 'error', 'lstUserProfile');
		return false;
	}
	var flag = false;
	var intCount = document.frmRsAccess.htxtoffset.value;
	for (intidx=0 ; intidx < intCount ; intidx++){
		if(document.getElementById("chk"+intidx).checked){
			flag = true;
			if(!fnDoValidate(intidx)){return false;};
			if(!fnValidateDynamicScreens(operation, pVerification,  currentMaker, 'lstRsAccessStatus'+ intidx, "lstRecordIndicator"+ intidx, "htxtdatabasestatus"+ intidx, "txtMaker"+ intidx)){return false;};
		}
	}
	if(flag == false){
		showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertatleastonerow' javaScriptEscape='true' />", 'error', '');
		return false;
	}
	return true;
}
function fnDoValidate(intidx){
    if (document.getElementById('lstReportCategory'+ intidx).value == '-1'){
    	showAlert("<message:message code='reportCategory' javaScriptEscape='true' />", "<message:message code='alertReportCategory' javaScriptEscape='true' />", 'error', "lstReportCategory"+ intidx);
		return false;
    }
    if (document.getElementById('lstSubCategory'+ intidx).value == '-1'){
    	document.getElementById('lstSubCategory'+ intidx).value = 'NA';
    }
    if (document.getElementById('lstReportId'+ intidx).value != 'NA' && document.getElementById('lstSubCategory'+ intidx).value == 'NA'){
    	showAlert("<message:message code='reportId' javaScriptEscape='true' />", "<message:message code='alertReportIdShouldBewhereSubCategoryisNotApplicable' javaScriptEscape='true' />", 'error', "lstReportId"+ intidx);        
		return false;
    }
    if (document.getElementById('lstRsAccessStatus'+ intidx).value == -1){
    	document.getElementById('lstRsAccessStatus'+ intidx).value = 0;
    	$('#lstRsAccessStatus').trigger("liszt:updated");
    }
	return true;
}

function fnAdd(){
	if(fnValidate('Add')){
		fnSubmitForm("addRsAccess.html","frmRsAccess");
	}
}
function fnModify(){
	if(fnValidate('Modify')){
		fnSubmitForm("modifyRsAccess.html","frmRsAccess");
	}
}
function fnDelete(){
	if(fnValidate('Delete')){
		fnSubmitForm("deleteRsAccess.html","frmRsAccess");
	}
}
function fnReject(){
	if(fnValidate('Reject')){
		fnSubmitForm("rejectRsAccess.html","frmRsAccess");
	}
}
function fnApprove(){
	if(fnValidate('Approve')){
		fnSubmitForm("approveRsAccess.html","frmRsAccess");
	}
}
function fnChangedRecord(intRecordno) {
	document.getElementById("chk"+intRecordno).checked = true;
	table.fnAdjustColumnSizing(false);
	var t = setTimeout(function () { table.fnAdjustColumnSizing(false);}, 100);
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
             $('#gridtableID > tbody').append('<tr id="'+intIndex+'" class="'+cls+'"><td align="center">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td></tr>');
         }
    }
}
function fnGetSubCategory(idx){
	var queryString = '';
		var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
	var category = document.getElementById('lstReportCategory'+idx).value;
	queryString=queryString+'reportCategory='+category;
		queryString=queryString+'&csrfPreventionSalt='+saltToken;
		  fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'getSubCategory.html?'+queryString,
	 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	 	  success: function(output) {
		 	 if(output!="" && output!="0"){
			 	 $('#lstSubCategory'+idx).html(output);
			 	 $('#lstSubCategory'+idx).trigger("liszt:updated");
		      }else{
		 		  $('#chkObj').html('<option value="NA">Not Applicable</option>');
		      }
			}
	  });
	fnGetReportId(idx);
}
function fnGetReportId(idx){
	var queryString = '';
		var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
	var category = document.getElementById('lstReportCategory'+idx).value;
	var subCategory = document.getElementById('lstSubCategory'+idx).value;
	queryString=queryString+'reportCategory='+category;
	queryString=queryString+'&subCategory='+subCategory;
		queryString=queryString+'&csrfPreventionSalt='+saltToken;
		  fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'getReportId.html?'+queryString,
	 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	 	  success: function(output) {
		 	 if(output!="" && output!="0"){
			 	 $('#lstReportId'+idx).html(output);
			 	 $('#lstReportId'+idx).trigger("liszt:updated");
			 	table.fnAdjustColumnSizing(false);
				var t = setTimeout(function () { table.fnAdjustColumnSizing(false);}, 100);
	      
		      }else{
		 		  $('#chkObj').html('<option value="NA">Not Applicable</option>');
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

    strInnerHtml = " <select class='chosen-select' style='width:100%' name='lstReportCategory"+ intIndex + "'  id='lstReportCategory"+ intIndex + "' onChange=\"fnChangedRecord('"+ intIndex +"',this);fnGetSubCategory('"+ intIndex +"');\" size=1>";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code="select" /></option>";
    <% if(arrListCategory != null) for (int intidx = 0; intidx < arrListCategory.size(); intidx++){%>
    	<%AlphaSubTabVb frNumTab = (AlphaSubTabVb) arrListCategory.get(intidx);%>
	    	strInnerHtml = strInnerHtml + "<option value = '<%=frNumTab.getAlphaSubTab()%>' ><%=frNumTab.getDescription()%></option>";
     <%}%>
    strInnerHtml = strInnerHtml + " </select>";
    td2.innerHTML= strInnerHtml;
    
    strInnerHtml = " <select class='chosen-select' style='width:100%' name='lstSubCategory"+ intIndex + "'  id='lstSubCategory"+ intIndex + "' onChange=\"fnChangedRecord('"+ intIndex +"',this);fnGetReportId('"+ intIndex +"');\" size=1>";
    strInnerHtml = strInnerHtml + " <option value='NA'>Not Applicable</option>";
     <% if(!actionType.equalsIgnoreCase("Clear")) for (int intidx = 0; intidx < arrListSubCategory.size(); intidx++){%>
    	<%RsAccessVb rsAccessVb = (RsAccessVb) arrListSubCategory.get(intidx);%>
	    	strInnerHtml = strInnerHtml + "<option value = '<%=rsAccessVb.getSubCategory()%>' ><%=rsAccessVb.getSubCategoryDesc()%></option>";
     <%}%>
    strInnerHtml = strInnerHtml + " </select>";
    td3.innerHTML= strInnerHtml;

    strInnerHtml = " <select class='chosen-select' style='width:100%' name='lstReportId"+ intIndex + "'  id='lstReportId"+ intIndex + "' onChange=\"fnChangedRecord('"+ intIndex +"',this);\" size=1>";
    strInnerHtml = strInnerHtml + " <option value='NA'>Not Applicable</option>";
     <% if(!actionType.equalsIgnoreCase("Clear")) for (int intidx = 0; intidx < arrListSubCategory.size(); intidx++){%>
    	<%RsAccessVb rsAccessVb = (RsAccessVb) arrListSubCategory.get(intidx);%>
	    	strInnerHtml = strInnerHtml + "<option value = '<%=rsAccessVb.getReportId()%>' ><%=rsAccessVb.getReportIdDesc()%></option>";
     <%}%>
    strInnerHtml = strInnerHtml + " </select>";
    td4.innerHTML= strInnerHtml;
    
    strInnerHtml = " <select class='chosen-select' style='width:100%' name='lstRsAccessStatus"+ intIndex + "'  id='lstRsAccessStatus"+ intIndex + "' onChange=\"fnChangedRecord('"+ intIndex +"',this);\" size=1>";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code="select" /></option>";
    <% for (int intidx = 0; intidx < arrListRsAccessStatus.size(); intidx++){%>
    	<%NumSubTabVb frNumTab = (NumSubTabVb) arrListRsAccessStatus.get(intidx);%>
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
    td5.innerHTML= strInnerHtml;
    
    strInnerHtml = " <select class='chosen-select'  style='width:100%' name='lstRecordIndicator"+ intIndex + "' id='lstRecordIndicator"+ intIndex + "' onChange=\"fnChangedRecord('"+ intIndex +"',this);\" size=1>";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code="select" /></option>";
    <% for (int intidx = 0; intidx < arrListRecordIndicator.size(); intidx++){%>
    	<%NumSubTabVb frNumTab = (NumSubTabVb) arrListRecordIndicator.get(intidx);%>
	    	strInnerHtml = strInnerHtml + "<option value = '<%=frNumTab.getNumSubTab()%>' ><%=frNumTab.getDescription()%></option>";
     <%}%>
    strInnerHtml = strInnerHtml + " </select>";
	td6.innerHTML= strInnerHtml;
	    //Maker
    td7.innerHTML= "<label type=text style='text-align:center;width: 50px;color:#000;' name='txtMaker" + intIndex + "' id='txtMaker" + intIndex + "'/>";
    //Verifier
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
	var intCount = document.frmRsAccess.htxtoffset.value;
	for (intidx=intCount-1 ; intidx < intCount ; intidx++){
		check = 0;
		if(!fnDoValidate(intidx)){return false;};
	}
	intidx = intidx + 1;
	addControls(intidx-1,false,true);
	document.frmRsAccess.htxtoffset.value = intidx;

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
	fnSubmitForm("queryRsAccess.html","frmRsAccess");
}
function enableFormItems(booleanValue){
	var limit = document.frmRsAccess.elements.length;
	for (i=0;i<limit;i++) {
		document.frmRsAccess.elements[i].disabled = booleanValue;
	}
	var intCount = document.frmRsAccess.htxtoffset.value;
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
                  { width: "20%" },
                  { width: "10%" },
                  { width: "15%" },
                  { width: "7%" },
                  { width: "7%" },
                  { width: "17%" }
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
<form method="POST" name="frmRsAccess" id="frmRsAccess">
	<input type="hidden" name="MainPageInternalStatus" id="txtMainPageInternalStatus" value="<%=vObjMain.getInternalStatus() %>"/>
	<input type="hidden" name="MainPageCurrentPage" id="txtMainPageCurrentPage" value="<%=vObjMain.getCurrentPage() %>"/>
	<input type="hidden" name="MainPageTotalRows" id="txtMainPageTotalRows" value="<%=vObjMain.getTotalRows() %>"/>
	<input type="hidden" name="txtRecodCount" value="<%=intRecCount%>"/>
	<input type="hidden" name="isPagination" id="isPagination" value="false"/>
	<input type= "hidden" name="htxtoffset" value="<%=rsAccessList.size()%>">
	<input type="hidden" name="reportCategory" id="lstReportCategory" value="<%=vObjMain.getReportCategory()%>"/>
	<input type="hidden" name="subCategory" id="lstSubCategory" value="<%=vObjMain.getSubCategory()%>"/>
	<input type="hidden" name="reportId" id="lstReportId" value="<%=vObjMain.getReportId()%>"/>
	<input type="hidden" name="raStatus" id="lstRsAccessStatus" value="<%=vObjMain.getRaStatus()%>"/>
	<input type="hidden" name="recordIndicator" id="lstRecordIndicator" value="<%=vObjMain.getRecordIndicator()%>"/>
	<input type="hidden" id="idPreviousActionType" name="previousActionType"/>	
		<input type="hidden" name="csrfPreventionSalt" id="txtCsrfPreventionSalt" value="<c:out value='${csrfPreventionSalt}'/>"/>
	<table width="100%" cellspacing="0" cellpadding="0" border="0" id="tableID">
		<tr>
			<td style="width:90px;"><message:message code="userGroup" />&nbsp;<span style="color:red;">*</span></td>
			<td>
			  <select class='chosen-select' name="userGroup" id="lstUserGroup" size=1 style="width:200px;">
					<option selected='selected' value="-1"><message:message code="select" /></option>
					<% for (AlphaSubTabVb alphaSubTabVb: arrListUserGroup){
					if (vObjMain.getUserGroup().equals(alphaSubTabVb.getAlphaSubTab())){%>
					<option Selected value = "<%=alphaSubTabVb.getAlphaSubTab()%>" >  <%=alphaSubTabVb.getDescription().trim()%></option>
					<%}else{%>
					<option value = "<%=alphaSubTabVb.getAlphaSubTab()%>" >  <%=alphaSubTabVb.getDescription().trim()%></option>
					<%}}%>
				</select>
			</td>
			</tr>
			<tr>
				<td id="tdID"><message:message code="userProfile" />&nbsp;<span style="color:red;">*</span></td>
				<td id="tdID">
					<select class='chosen-select'   name="userProfile" id="lstUserProfile" size=1 style="width:200px;">
					<option selected='selected' value="-1"><message:message code="select" /></option>
					<% for (AlphaSubTabVb alphaSubTabVb: arrListUserProfile){
					if (vObjMain.getUserProfile().equals(alphaSubTabVb.getAlphaSubTab())){%>
						<option Selected value = "<%=alphaSubTabVb.getAlphaSubTab()%>" >  <%=alphaSubTabVb.getDescription().trim()%></option>
					<%}else{%>
						<option value = "<%=alphaSubTabVb.getAlphaSubTab()%>" >  <%=alphaSubTabVb.getDescription().trim()%></option>
					<%}}%>
					</select>
				</td>
			</tr>
		</table>
	   <table class="display" id="gridtableID">
            <thead>
                <tr>
               	<th class="ui-state-default" nowrap><input class=checkbox type="checkbox" name="chkAll" id="chkAll" onClick="javascript:fnCheckAll('chkAll')"/></th>
				<th style="width:15%" class="ui-state-default" nowrap><message:message code="reportCategory"/>&nbsp;<font color="#FF0000">*</font></th>
		        <th style="width:15%" class="ui-state-default" nowrap><message:message code="reportSubCategory" />&nbsp;<font color="#FF0000">*</font></th>
		        <th style="width:20%" class="ui-state-default" nowrap><message:message code="reportId" /><font color="#FF0000">*</font></th>
		        <th style="width:10%" class="ui-state-default" nowrap><message:message code="status" /></th>  
		        <th style="width:15%" class="ui-state-default" nowrap><message:message code="recordIndicator" /></th>
		        <th style="width:7%" class="ui-state-default" nowrap><message:message code="maker" /></th>
		        <th style="width:7%" class="ui-state-default" nowrap><message:message code="verifier" /></th>
		        <th style="width:18%" class="ui-state-default" nowrap><message:message code="review" /></th>
                </tr>
            </thead>
			<tbody></tbody>
		</table>
<script>
<%if (actionType.equalsIgnoreCase("Clear") == false && rsAccessList.size() > 0 ){%>
	document.frmRsAccess.htxtoffset.value = <%=rsAccessList.size()%>
	<%int intidx = 0;
	for(RsAccessVb rsAccessVb : rsAccessList){
		if(intidx >0){ %> 
			<%-- changeAddImage('<%=intidx-1%>'); --%> 
		<%}%>
		<%if(rsAccessVb.getRecordIndicator() == 1){
			if("S".equalsIgnoreCase(strSeverity) && !"QueryResults".equalsIgnoreCase(actionType)){%>
				addControls(<%=intidx%>,false,false);
			<%}else{%>
				addControls(<%=intidx%>,true,true);
			<%}%>
		<%}else{%>
			addControls(<%=intidx%>,false,true);
		<%}
			if (rsAccessVb.isChecked()){ %>
        	document.getElementById("chk" + <%=intidx%>).checked = true;
         <%}%>
			document.getElementById("lstReportCategory"+<%=intidx%>).value = "<%=rsAccessVb.getReportCategory() %>";			
			document.getElementById("lstSubCategory"+<%=intidx%>).value = "<%=rsAccessVb.getSubCategory()%>";
			<%if(rsAccessVb.getReportId() == ""){
				rsAccessVb.setReportId("NA");
			}%>
			document.getElementById("lstReportId"+<%=intidx%>).value = "<%=rsAccessVb.getReportId()%>";
			document.getElementById("lstRsAccessStatus"+<%=intidx%>).value = "<%=rsAccessVb.getRaStatus()%>";
			document.getElementById("htxtdatabasestatus"+<%=intidx%>).value = "<%=rsAccessVb.getRaStatus()%>";
			document.getElementById("htxtnewflag" + <%=intidx%>).value="<%=rsAccessVb.isNewRecord()%>";
            document.getElementById("lstRecordIndicator" + <%=intidx%>).value = "<%=rsAccessVb.getRecordIndicator()%>";
     		document.getElementById("htxtdatabaserecodindicator" + <%=intidx%>).value="<%=rsAccessVb.getRecordIndicator()%>";
     		document.getElementById("htxtDateLastModified"+<%=intidx%>).value = "<%=rsAccessVb.getDateLastModified()%>";
     		document.getElementById("txtMaker" + <%=intidx%>).innerHTML = "<%=rsAccessVb.getMaker()!=0?""+rsAccessVb.getMaker():""%>";
     		document.getElementById("txtVerifier" + <%=intidx%>).innerHTML = "<%=rsAccessVb.getVerifier()!=0?""+rsAccessVb.getVerifier():""%>";
     		document.getElementById("htxtDateCreated"+<%=intidx%>).value = "<%=rsAccessVb.getDateCreation()%>";
			document.getElementById("htxtMaker" + <%=intidx%>).value =  "<%=rsAccessVb.getMaker()!=0?""+rsAccessVb.getMaker():""%>";
			document.getElementById("htxtVerifier" + <%=intidx%>).value = "<%=rsAccessVb.getVerifier()!=0?""+rsAccessVb.getVerifier():""%>";		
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
<% if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length() > 0){
	if("F".equalsIgnoreCase(strSeverity)){%>
		<script>
			actionType = '<%=vObjMain.getPreviousActionType()%>';
			showAlert("<message:message code='error' javaScriptEscape='true' />", "<%=strResult%>", 'error', '');
		</script>	
<%}else if("S".equalsIgnoreCase(strSeverity)){%>
		<script>
			document.frmRsAccess.txtMainPageTotalRows.value = 0;
			showAlert("<message:message code='success' javaScriptEscape='true' />", "<%=strResult%>", '', '');
			enableFormItems(true);
			document.getElementById("divMakerVerifier").style.display='none';
		</script>
<%}}
if(vObjMain.getTotalRows() > 0 && "S".equalsIgnoreCase(strSeverity)){ %>
<script language="JavaScript">
	disableKeyFields(true);
</script>
<%}%>
<script language="JavaScript">
document.getElementById('idPreviousActionType').value = actionType;
</script>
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
		<span class="wowwindow-title"><message:message code="reportSuiteAccess" />&nbsp;<message:message code="query" /></span>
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