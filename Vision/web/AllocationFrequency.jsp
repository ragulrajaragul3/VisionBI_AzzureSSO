<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@include file="taglib_includes.jsp" %>
<%@include file="MagnifierFunction.jsp"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
 <%@page import="com.vision.util.Constants"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.wb.MenuWb"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.vb.AllocationFrequencyVb"%>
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
  	ArrayList<AllocationFrequencyVb> allocationFrequencyList     = null;
  	String strMakerName       = "";
	String strVerifierName    = "";
	NumSubTabVb vObjNumTab   = null;
	AllocationFrequencyVb vObjMain = null;
	ExceptionCode exceptionCode = null;
	ArrayList<NumSubTabVb> arrListAllocationFreqStatus = null;
	ArrayList<AlphaSubTabVb> arrListDataSource = null;
	ArrayList<AlphaSubTabVb> arrListAllocationFreq = null;
	ArrayList<NumSubTabVb> arrListRecordIndicator = null;
	ArrayList<NumSubTabVb> arrListMonth = new ArrayList();
	int queryPopupLength = -1;
	if(session.getAttribute("QueryPopupResult")!=null){
		String listResult =(String) session.getAttribute("QueryPopupResult");
		queryPopupLength = Integer.parseInt(listResult);
	}	
	if(httpses.getAttribute("pageLoadValues") != null){
		List list = (ArrayList)httpses.getAttribute("pageLoadValues");	
		if (list != null && list.size()>0){
			arrListAllocationFreqStatus = (ArrayList) list.get(0);
			arrListRecordIndicator = (ArrayList) list.get(1);
			arrListAllocationFreq  = (ArrayList) list.get(2);
			arrListDataSource  = (ArrayList) list.get(3);
		}
	}
	for(int i=1; i<=12; i++){
		NumSubTabVb numSubTabVb = new NumSubTabVb();
		numSubTabVb.setNumSubTab(i);
		if(i == 1)numSubTabVb.setDescription(i+" - Jan"); 
		if(i == 2)numSubTabVb.setDescription(i+" - Feb");
		if(i == 3)numSubTabVb.setDescription(i+" - Mar");
		if(i == 4)numSubTabVb.setDescription(i+" - April");
		if(i == 5)numSubTabVb.setDescription(i+" - May");
		if(i == 6)numSubTabVb.setDescription(i+" - June");
		if(i == 7)numSubTabVb.setDescription(i+" - July");
		if(i == 8)numSubTabVb.setDescription(i+" - Aug");
		if(i == 9)numSubTabVb.setDescription(i+" - Sept");
		if(i == 10)numSubTabVb.setDescription(i+" - Oct");
		if(i == 11)numSubTabVb.setDescription(i+" - Nov");
		if(i == 12)numSubTabVb.setDescription(i+" - Dec");
		arrListMonth.add(numSubTabVb);
	}
	if("Clear".equalsIgnoreCase(actionType)){
		allocationFrequencyList = new ArrayList();
		vObjMain = new AllocationFrequencyVb();
		allocationFrequencyList.add(vObjMain);
	}
	if(request.getAttribute("QueryResults") != null){
		List queryList = (ArrayList)request.getAttribute("QueryResults");
		actionType = (String)queryList.get(0);
		exceptionCode = (ExceptionCode)queryList.get(1);
		vObjMain = (AllocationFrequencyVb)exceptionCode.getOtherInfo();
		if(exceptionCode.getErrorCode() == 1){
			strSeverity = "S";
			allocationFrequencyList = (ArrayList)exceptionCode.getResponse(); 
		}else{
			strSeverity = "F";
			strResult = exceptionCode.getErrorMsg(); 
		}
		intRecCount = allocationFrequencyList.size();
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
		vObjMain = (AllocationFrequencyVb)exceptionCode.getOtherInfo();
		actionType = exceptionCode.getActionType();
		allocationFrequencyList = (ArrayList)exceptionCode.getResponse();
		intRecCount = allocationFrequencyList.size();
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
dynamicRowsSize = '<%=allocationFrequencyList.size()%>';
var intInitIndex = <%if(allocationFrequencyList.size()<=0){%>0<%}else{%><%=allocationFrequencyList.size() > intDisplaySize ? intDisplaySize : allocationFrequencyList.size()-1 %><%}%>;
window.history.forward(-1);

function disableKeyFields(booleanValue){
	for( i=0;i <= intInitIndex; i++){
		if($('#htxtnewflag'+i).val()!="true"){
			document.getElementById("lstAllocationFrequency"+i).disabled = booleanValue;
			$('#lstAllocationFrequency'+ i).trigger("liszt:updated");
			document.getElementById("lstDataSource"+i).disabled = booleanValue;
			$('#lstDataSource'+ i).trigger("liszt:updated");
			document.getElementById("lstReportingMonth"+i).disabled = booleanValue;
			$('#lstReportingMonth'+ i).trigger("liszt:updated");
			document.getElementById("lstRecordIndicator"+i).disabled = booleanValue;
			$('#lstRecordIndicator'+ i).trigger("liszt:updated");
		}
	}
}
function fnSubmitPP(){
	var output=document.getElementById('lightcontent').innerHTML;
	sessionStorage.setItem("popup",output);
	disableKeyFields(false);
	enableFormItems(false);
	document.frmAllocationFrequency.txtMainPageTotalRows.value = 0;
	document.frmAllocationFrequency.txtMainPageInternalStatus.value = 0;
	fnSubmitForm("queryAllocationFrequency.html","frmAllocationFrequency");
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
<%if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length()>0){%>
		sessionStorage.removeItem("popup");
		disableKeyFields(false);
		enableFormItems(false);
		document.frmAllocationFrequency.lstAllocationFrequency.value = document.getElementById('lstAllocationFrequency0').value;
		document.frmAllocationFrequency.lstReportingMonth.value = document.getElementById('lstReportingMonth0').value;
		document.frmAllocationFrequency.lstStartMonth.value = document.getElementById('lstStartMonth0').value;
		document.frmAllocationFrequency.lstEndMonth.value = document.getElementById('lstEndMonth0').value;
		document.frmAllocationFrequency.lstBalanceSign.value = document.getElementById('lstBalanceSign0').value;
		document.frmAllocationFrequency.lstDataSource.value = document.getElementById('lstDataSource0').value;
		document.frmAllocationFrequency.lstAllocationFrequencyStatus.value = document.getElementById('lstAllocationFrequencyStatus0').value;
		document.frmAllocationFrequency.lstRecordIndicator.value = document.getElementById('lstRecordIndicator0').value;
		$("#txtCsrfPreventionSalt").prop("disabled",false);
		fnSubmitForm("queryAllocationFrequency.html","frmAllocationFrequency");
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
	document.frmAllocationFrequency.lstAllocationFrequency.value = document.getElementById('lstAllocationFrequency0').value;
	document.frmAllocationFrequency.lstReportingMonth.value = document.getElementById('lstReportingMonth0').value;
	document.frmAllocationFrequency.lstStartMonth.value = document.getElementById('lstStartMonth0').value;
	document.frmAllocationFrequency.lstEndMonth.value = document.getElementById('lstEndMonth0').value;
	document.frmAllocationFrequency.lstBalanceSign.value = document.getElementById('lstBalanceSign0').value;
	document.frmAllocationFrequency.lstDataSource.value = document.getElementById('lstDataSource0').value;
	document.frmAllocationFrequency.lstAllocationFrequencyStatus.value = document.getElementById('lstAllocationFrequencyStatus0').value;
	document.frmAllocationFrequency.lstRecordIndicator.value = document.getElementById('lstRecordIndicator0').value;
	queryString = $("#frmAllocationFrequency").serialize();
    if(ajx_req1){
	  	ajx_req1.abort();
   	}
    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'queryPopupAllocationFrequency.html?'+queryString,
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
	var allocationFrequency = document.getElementById('lstAllocationFrequency'+intIndex).value;
	var reportMonth = document.getElementById('lstReportingMonth'+intIndex).value;
	var dataSource = document.getElementById('lstDataSource'+intIndex).value;	
	var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
	var queryString='';
	queryString=queryString+'allocationFrequency='+allocationFrequency;
	queryString=queryString+'&dataSource='+dataSource;
	queryString=queryString+'&reportingMonth='+reportMonth;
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
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'reviewAllocationFrequency.html?'+queryString,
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
	fnSubmitForm("clearAllocationFrequency.html","frmAllocationFrequency");
}
function fnValidate(operation){
	var flag = false;
	var intCount = document.frmAllocationFrequency.htxtoffset.value;
	for (intidx=0 ; intidx < intCount ; intidx++){
		if(document.getElementById("chk"+intidx).checked){
			flag = true;
			if(!fnDoValidate(intidx)){return false;};
			if(!fnValidateDynamicScreens(operation, pVerification,  currentMaker, 'lstAllocationFrequencyStatus'+ intidx, "lstRecordIndicator"+ intidx, "htxtdatabasestatus"+ intidx, "txtMaker"+ intidx)){return false;};
		}
	}
	if(flag == false){
		showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertatleastonerow' javaScriptEscape='true' />", 'error', '');
		return false;
	}
	return true;
}
function fnDoValidate(intidx){
    if (document.getElementById('lstAllocationFrequency'+ intidx).value  == '-1'){
    	showAlert("<message:message code='allocationFrequency' javaScriptEscape='true' />", "<message:message code='alertAllocationFrequency' javaScriptEscape='true' />", 'error', "lstAllocationFrequency"+ intidx);
		return false;
    }
	if(document.getElementById('lstReportingMonth'+ intidx).value == '-1'){
		showAlert("<message:message code='reportingMonth' javaScriptEscape='true' />", "<message:message code='alertReportingMonth' javaScriptEscape='true' />", 'error', 'lstReportingMonth'+ intidx);		
		return false;
	}
	if(document.getElementById('lstDataSource'+ intidx).value == '-1'){
		showAlert("<message:message code='dataSource' javaScriptEscape='true' />", "<message:message code='alertPleaseEelectValueForDataSource' javaScriptEscape='true' />", 'error', 'lstDataSource'+ intidx);		
		return false;
	}
	if(document.getElementById('lstStartMonth'+ intidx).value == '-1'){
		showAlert("<message:message code='startMonth' javaScriptEscape='true' />", "<message:message code='alertStartMonth' javaScriptEscape='true' />", 'error', 'lstStartMonth'+ intidx);		
		return false;
	}
	if(document.getElementById('lstEndMonth'+ intidx).value == '-1'){
		showAlert("<message:message code='endMonth' javaScriptEscape='true' />", "<message:message code='alertEndMonth' javaScriptEscape='true' />", 'error', 'lstEndMonth'+ intidx);		
		return false;
	}
	if(parseInt(document.getElementById('lstEndMonth'+ intidx).value) < parseInt(document.getElementById('lstStartMonth'+ intidx).value)){
		showAlert("<message:message code='endMonth' javaScriptEscape='true' />", "<message:message code='alertEndMonthShouldNotBeLessThenStartMonth' javaScriptEscape='true' />", 'error', 'lstEndMonth'+ intidx);		
		return false;
	}	
	if(document.getElementById('lstBalanceSign'+ intidx).value == '0'){
		showAlert("<message:message code='balanceSign' javaScriptEscape='true' />", "<message:message code='alertBalSign' javaScriptEscape='true' />", 'error', 'lstBalanceSign'+ intidx);		
		return false;
	}
    if (document.getElementById('lstAllocationFrequencyStatus'+ intidx).value == -1){
    	document.getElementById('lstAllocationFrequencyStatus'+ intidx).value = 0;
    	$('#lstAllocationFrequencyStatus'+ intidx).trigger("liszt:updated");
    }
	return true;
}

function fnAdd(){
	if(fnValidate('Add')){
		fnSubmitForm("addAllocationFrequency.html","frmAllocationFrequency");
	}
}
function fnModify(){
	if(fnValidate('Modify')){
		fnSubmitForm("modifyAllocationFrequency.html","frmAllocationFrequency");
	}
}
function fnDelete(){
	if(fnValidate('Delete')){
		fnSubmitForm("deleteAllocationFrequency.html","frmAllocationFrequency");
	}
}
function fnReject(){
	if(fnValidate('Reject')){
		fnSubmitForm("rejectAllocationFrequency.html","frmAllocationFrequency");
	}
}
function fnApprove(){
	if(fnValidate('Approve')){
		fnSubmitForm("approveAllocationFrequency.html","frmAllocationFrequency");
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
			$('#gridtableID > tbody').append('<tr id="'+intIndex+'" class="'+cls+'"><td align="center">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td></tr>');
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
    var td12 = document.createElement('td');
    
    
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
    td10.align='center';
    td11.align='center';
    td12.align='center';
    
    td1.innerHTML="<input class=checkbox type=checkbox name='chk" + intIndex + "' id='chk" + intIndex + "' >";
    strInnerHtml = "<select class='chosen-select' style='width:100%' name='lstAllocationFrequency"+ intIndex + "'  id='lstAllocationFrequency"+ intIndex + "' onChange=\"fnChangedRecord('"+ intIndex +"',this);\" size=1>";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code='select'/></option>";
    <% for (int intidx = 0; intidx < arrListAllocationFreq.size(); intidx++){%>
    	<%AlphaSubTabVb alphaSubTabVb = (AlphaSubTabVb) arrListAllocationFreq.get(intidx);%>
	    	strInnerHtml = strInnerHtml + "<option value = '<%=alphaSubTabVb.getAlphaSubTab()%>' ><%=alphaSubTabVb.getDescription()%></option>";
     <%}%>
    strInnerHtml = strInnerHtml + " </select>";
    td2.innerHTML= strInnerHtml;

    strInnerHtml = "<select class='chosen-select' style='width:100%' name='lstReportingMonth"+ intIndex + "'  id='lstReportingMonth"+ intIndex + "' onChange=\"fnChangedRecord('"+ intIndex +"',this);\" size=1>";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code='select'/></option>";
    <% for (int intidx = 0; intidx < arrListMonth.size(); intidx++){%>
    	<%NumSubTabVb frNumTab = (NumSubTabVb) arrListMonth.get(intidx);%>
	    	strInnerHtml = strInnerHtml + "<option value = '<%=frNumTab.getNumSubTab()%>' ><%=frNumTab.getDescription()%></option>";
     <%}%>
    strInnerHtml = strInnerHtml + " </select>";
    td3.innerHTML= strInnerHtml;
        
    strInnerHtml = "<select class='chosen-select' style='width:100%' name='lstDataSource"+ intIndex + "'  id='lstDataSource"+ intIndex + "' onChange=\"fnChangedRecord('"+ intIndex +"',this);\" size=1>";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code='select'/></option>";
    <% for (int intidx = 0; intidx < arrListDataSource.size(); intidx++){%>
    	<%AlphaSubTabVb alphaSubTabVb = (AlphaSubTabVb) arrListDataSource.get(intidx);%>
	    	strInnerHtml = strInnerHtml + "<option value = '<%=alphaSubTabVb.getAlphaSubTab()%>' ><%=alphaSubTabVb.getDescription()%></option>";
     <%}%>
    strInnerHtml = strInnerHtml + " </select>";
    td4.innerHTML= strInnerHtml;

    strInnerHtml = "<select class='chosen-select' style='width:100%' name='lstStartMonth"+ intIndex + "'  id='lstStartMonth"+ intIndex + "' onChange=\"fnChangedRecord('"+ intIndex +"',this);\" size=1>";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code='select'/></option>";
    <% for (int intidx = 0; intidx < arrListMonth.size(); intidx++){%>
    	<%NumSubTabVb frNumTab = (NumSubTabVb) arrListMonth.get(intidx);%>
	    	strInnerHtml = strInnerHtml + "<option value = '<%=frNumTab.getNumSubTab()%>' ><%=frNumTab.getDescription()%></option>";
     <%}%>
    strInnerHtml = strInnerHtml + " </select>";
    td5.innerHTML= strInnerHtml;

    strInnerHtml = "<select class='chosen-select' style='width:100%' name='lstEndMonth"+ intIndex + "'  id='lstEndMonth"+ intIndex + "' onChange=\"fnChangedRecord('"+ intIndex +"',this);\" size=1>";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code='select'/></option>";
    <% for (int intidx = 0; intidx < arrListMonth.size(); intidx++){%>
    	<%NumSubTabVb frNumTab = (NumSubTabVb) arrListMonth.get(intidx);%>
	    	strInnerHtml = strInnerHtml + "<option value = '<%=frNumTab.getNumSubTab()%>' ><%=frNumTab.getDescription()%></option>";
     <%}%>
    strInnerHtml = strInnerHtml + " </select>";
    td6.innerHTML= strInnerHtml;

    strInnerHtml = "<select class='chosen-select' style='width:100%' name='lstBalanceSign"+ intIndex + "'  id='lstBalanceSign"+ intIndex + "' onChange=\"fnChangedRecord('"+ intIndex +"',this);\" size=1>";
    strInnerHtml = strInnerHtml + " <option value='0'><message:message code='select'/></option>";
    strInnerHtml = strInnerHtml + " <option value='1'>1</option>";
    strInnerHtml = strInnerHtml + " <option value='-1'>-1</option>";
    strInnerHtml = strInnerHtml + " </select>";
    td7.innerHTML= strInnerHtml;
        
    strInnerHtml = "<select class='chosen-select' style='width:100%' name='lstAllocationFrequencyStatus"+ intIndex + "'  id='lstAllocationFrequencyStatus"+ intIndex + "' onChange=\"fnChangedRecord('"+ intIndex +"',this);\" size=1>";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code='select'/></option>";
    <% for (int intidx = 0; intidx < arrListAllocationFreqStatus.size(); intidx++){%>
    	<%NumSubTabVb frNumTab = (NumSubTabVb) arrListAllocationFreqStatus.get(intidx);%>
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
    td8.innerHTML= strInnerHtml;
    
    strInnerHtml = "<select class='chosen-select'  style='width:100%' name='lstRecordIndicator"+ intIndex + "' id='lstRecordIndicator"+ intIndex + "' onChange=\"fnChangedRecord('"+ intIndex +"',this);\" size=1>";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code='select'/></option>";
    <% for (int intidx = 0; intidx < arrListRecordIndicator.size(); intidx++){%>
    	<%NumSubTabVb frNumTab = (NumSubTabVb) arrListRecordIndicator.get(intidx);%>
	    	strInnerHtml = strInnerHtml + "<option value = '<%=frNumTab.getNumSubTab()%>' ><%=frNumTab.getDescription()%></option>";
     <%}%>
    strInnerHtml = strInnerHtml + " </select>";
	td9.innerHTML= strInnerHtml;
	    //Maker
    td10.innerHTML= "<label type=text style='text-align:center;width: 50px;color:#000;' name='txtMaker" + intIndex + "' id='txtMaker" + intIndex + "'/>";
    //Verifier
    td11.innerHTML= "<label type=text style='text-align:center;width: 50px;color:#000;' name='txtVerifier" + intIndex + "' id='txtVerifier" + intIndex + "' />";
	if(enableA == true || enableA =="true"){
		td12.innerHTML="<a onClick='javascript:fnReviewView("+intIndex+");fnRevDrag();' style='cursor:hand;color:#4D6096;' href='#' name='Review"+intIndex+"'><message:message code='view' /></a>"; 
	}else{
    	td12.innerHTML="<a style='color: gray;'><message:message code='view' /></a>";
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
	e1.appendChild(td12);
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
		}else{
			tableObj.getElementsByTagName('tbody')[0].appendChild(e1);
		}
	}
 }

function fnExtraRecAdder(Obj){
    elename = '';
	var intidx = 0
	var check = 0;
	var intCount = document.frmAllocationFrequency.htxtoffset.value;
	for (intidx=intCount-1 ; intidx < intCount ; intidx++){
		check = 0;
		if(!fnDoValidate(intidx)){return false;};
	}
	intidx = intidx + 1;
	addControls(intidx-1,false,true);
	document.frmAllocationFrequency.htxtoffset.value = intidx;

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
	fnSubmitForm("queryAllocationFrequency.html","frmAllocationFrequency");
}

function enableFormItems(booleanValue){
	var limit = document.frmAllocationFrequency.elements.length;
	for (i=0;i<limit;i++) {
		document.frmAllocationFrequency.elements[i].disabled = booleanValue;
	}
	var intCount = document.frmAllocationFrequency.htxtoffset.value;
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
                  { width: "2%" },
                  { width: "10%" },
                  { width: "10%" },
                  { width: "10%" },
                  { width: "10%" },
                  { width: "10%" },
                  { width: "10%" },
                  { width: "10%" },
                  { width: "10%" },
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
<form method="POST" name="frmAllocationFrequency" id="frmAllocationFrequency">
	<input type="hidden" name="MainPageInternalStatus" id="txtMainPageInternalStatus" value="<%=vObjMain.getInternalStatus() %>"/>
	<input type="hidden" name="MainPageCurrentPage" id="txtMainPageCurrentPage" value="<%=vObjMain.getCurrentPage() %>"/>
	<input type="hidden" name="MainPageTotalRows" id="txtMainPageTotalRows" value="<%=vObjMain.getTotalRows() %>"/>
	<input type="hidden" name="txtRecodCount" value="<%=intRecCount%>"/>
	<input type="hidden" name="isPagination" id="isPagination" value="false"/>
	<input type= "hidden" name="htxtoffset" value="<%=allocationFrequencyList.size()%>">
	<input type="hidden" name="allocationFrequency" id="lstAllocationFrequency" value="<%=vObjMain.getAllocationFrequency()%>"/>
	<input type="hidden" name="dataSource" id="lstDataSource" value="<%=vObjMain.getDataSource()%>"/>
	<input type="hidden" name="allocationFreqStatus" id="lstAllocationFrequencyStatus" value="<%=vObjMain.getAllocationFreqStatus()%>"/>
	<input type="hidden" name="reportingMonth" id="lstReportingMonth" value="<%=vObjMain.getReportingMonth()%>"/>
	<input type="hidden" name="startMonth" id="lstStartMonth" value="<%=vObjMain.getStartMonth()%>"/>
	<input type="hidden" name="balanceSign" id="lstBalanceSign" value="<%=vObjMain.getBalanceSign()%>"/>
	<input type="hidden" name="endMonth" id="lstEndMonth" value="<%=vObjMain.getEndMonth()%>"/>
	<input type="hidden" name="recordIndicator" id="lstRecordIndicator" value="<%=vObjMain.getRecordIndicator()%>"/>
	<input type="hidden" id="idPreviousActionType" name="previousActionType"/>	
	<input type="hidden" name="csrfPreventionSalt" id="txtCsrfPreventionSalt" value="<c:out value='${csrfPreventionSalt}'/>"/>
   
   <table class="display" id="gridtableID">
		<thead>
			<tr>
				<th style="width:2%" class="ui-state-default" nowrap><input class=checkbox type="checkbox" name="chkAll" id="chkAll" onClick="javascript:fnCheckAll('chkAll')"/></th>
				<th style="width:10%" class="ui-state-default" nowrap><message:message code="allocationFrequency"/>&nbsp;<font color="#FF0000">*</font></th>
				<th style="width:10%" class="ui-state-default" nowrap><message:message code="reportingMonth"/>&nbsp;<font color="#FF0000">*</font></th>
				<th style="width:10%" class="ui-state-default" nowrap><message:message code="dataSource"/>&nbsp;<font color="#FF0000">*</font></th>
				<th style="width:10%" class="ui-state-default" nowrap><message:message code="startMonth" /></th>
				<th style="width:10%" class="ui-state-default" nowrap><message:message code="endMonth" /></th>
				<th style="width:10%" class="ui-state-default" nowrap><message:message code="balanceSign" /></th>
				<th style="width:10%" class="ui-state-default" nowrap><message:message code="status" /></th>  
				<th style="width:10%" class="ui-state-default" nowrap><message:message code="recordIndicator" /></th>
				<th style="width:7%" class="ui-state-default" nowrap><message:message code="maker" /></th>
				<th style="width:7%" class="ui-state-default" nowrap><message:message code="verifier" /></th>
				<th style="width:7%" class="ui-state-default" nowrap><message:message code="review" /></th>
				
			</tr>
		</thead>
		<tbody></tbody>
	</table>
<script>
<%if (actionType.equalsIgnoreCase("Clear") == false && allocationFrequencyList.size() > 0 ){%>
	document.frmAllocationFrequency.htxtoffset.value = <%=allocationFrequencyList.size()%>
	<%int intidx = 0;
	for(AllocationFrequencyVb allocationFrequencyVb : allocationFrequencyList){
		if(intidx >0){ %> 
			<%-- changeAddImage('<%=intidx-1%>'); --%> 
		<%}%>
		<%if(allocationFrequencyVb.getRecordIndicator() == 1){
			if("S".equalsIgnoreCase(strSeverity) && !"QueryResults".equalsIgnoreCase(actionType)){%>
				addControls(<%=intidx%>,false,false);
			<%}else{%>
				addControls(<%=intidx%>,true,true);
			<%}%>
		<%}else{%>
			addControls(<%=intidx%>,false,true);
		<%}
			if (allocationFrequencyVb.isChecked()){ %>
        	document.getElementById("chk" + <%=intidx%>).checked = true;
         <%}%>
			document.getElementById("lstAllocationFrequency"+<%=intidx%>).value = "<%=allocationFrequencyVb.getAllocationFrequency() %>";			
			document.getElementById("lstDataSource"+<%=intidx%>).value = "<%=allocationFrequencyVb.getDataSource()%>";
			document.getElementById("lstReportingMonth"+<%=intidx%>).value = "<%=allocationFrequencyVb.getReportingMonth()%>";
			document.getElementById("lstStartMonth"+<%=intidx%>).value = "<%=allocationFrequencyVb.getStartMonth()%>";
			document.getElementById("lstBalanceSign"+<%=intidx%>).value = "<%=allocationFrequencyVb.getBalanceSign()%>";
			document.getElementById("lstEndMonth"+<%=intidx%>).value = "<%=allocationFrequencyVb.getEndMonth()%>";
			document.getElementById("lstAllocationFrequencyStatus"+<%=intidx%>).value = "<%=allocationFrequencyVb.getAllocationFreqStatus()%>";
			document.getElementById("htxtdatabasestatus"+<%=intidx%>).value = "<%=allocationFrequencyVb.getAllocationFreqStatus()%>";
			document.getElementById("htxtnewflag" + <%=intidx%>).value="<%=allocationFrequencyVb.isNewRecord()%>";
            document.getElementById("lstRecordIndicator" + <%=intidx%>).value = "<%=allocationFrequencyVb.getRecordIndicator()%>";
     		document.getElementById("htxtdatabaserecodindicator" + <%=intidx%>).value="<%=allocationFrequencyVb.getRecordIndicator()%>";
     		document.getElementById("htxtDateLastModified"+<%=intidx%>).value = "<%=allocationFrequencyVb.getDateLastModified()%>";
     		document.getElementById("txtMaker" + <%=intidx%>).innerHTML = "<%=allocationFrequencyVb.getMaker()!=0?""+allocationFrequencyVb.getMaker():""%>";
     		document.getElementById("txtVerifier" + <%=intidx%>).innerHTML = "<%=allocationFrequencyVb.getVerifier()!=0?""+allocationFrequencyVb.getVerifier():""%>";
     		document.getElementById("htxtDateCreated"+<%=intidx%>).value = "<%=allocationFrequencyVb.getDateCreation()%>";
			document.getElementById("htxtMaker" + <%=intidx%>).value =  "<%=allocationFrequencyVb.getMaker()!=0?""+allocationFrequencyVb.getMaker():""%>";
			document.getElementById("htxtVerifier" + <%=intidx%>).value = "<%=allocationFrequencyVb.getVerifier()!=0?""+allocationFrequencyVb.getVerifier():""%>";		
	<%intidx++;
	}
	if(intRecCount < 20){
		for(intRecCount=intRecCount+1;intRecCount<21;intRecCount++){
		%>
		$('#gridtableID > tbody').append('<tr id="<%=intRecCount-1%>" <%if(intRecCount%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>><td align="center">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td></tr>');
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
			document.frmAllocationFrequency.txtMainPageTotalRows.value = 0;
			showAlert("<message:message code='success' javaScriptEscape='true' />", "<%=strResult%>", '', '');
			enableFormItems(true);
			document.getElementById("divMakerVerifier").style.display='none';
		</script>
<%}}
if((vObjMain.getTotalRows() > 0 && "S".equalsIgnoreCase(strSeverity)) || ("F".equalsIgnoreCase(strSeverity) && actionType!="Clear" && actionType!="Add")){ %>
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
			<span class="wowwindow-title"><message:message code="allocationFrequency" />&nbsp;&nbsp; <message:message code='review' /></span>
		</div>
		<div class="slidingDivreview" style="display: block;background-color:#000;height:500px;width:560px;">
		</div>
	</div>
	<div id="fadecontentreview" class="black_overlaycontentreview"></div>
<div id="lightcontent" class="white_overlaycontent">
	<div class="wowwindow-controlbar">
		<div onclick="lightclose();" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
		<div class="minimize" title="<message:message code="clickToMinimize"/>" style="margin-top:5px;cursor:pointer;" id="show_hide"></div>
		<span class="wowwindow-title"><message:message code="allocationFrequency" />&nbsp;&nbsp; <message:message code="query" /></span>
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