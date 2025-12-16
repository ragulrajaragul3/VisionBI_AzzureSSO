<%@page import="com.vision.util.CommonUtils"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.wb.DataAcquisitionsForPreviousBusinessDateWb"%>
<%@page import="com.vision.vb.DataAcquisitionsForPreviousBusinessDateVb"%>
<%@page import="com.vision.vb.VisionUsersVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<%@taglib uri="http://www.springframework.org/tags" prefix="message"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<script src="js/jquery-ui.js"></script>
<%/* JSP Variables Initialisation */
  	String strResult       = "";
  	ArrayList arrListMain  = null;
  	long intMaker           = 0;
  	int intApproveEnabling = 0;
  	int intRecCount        = 0;
  	int Ctr                = 0;
  	String strSeverity = "";
  	int pageSize = 20;
  	VisionUsersVb visionUsersVb = new VisionUsersVb();
  	String strArrFlag[]    = null;
	String strLastMove     = "NEXT";
	int intDisplaySize     = 20;
	int intPreviousCount   = 0;
	int intNextCount       = 0;
	NumSubTabVb vObjNumTab = null;
	AlphaSubTabVb vObjAlphaTab = null;
	ArrayList arrListErrorStatus = null;
	ArrayList arrListRecordIndicator = null;
	ArrayList templateNameArray = null;
	ArrayList acquisitionStatusArray = null;
	ArrayList typeOfProcessArray = null;
	ArrayList processfrequencyArray = null;
	ArrayList connectivityTypeArray = null;
	ArrayList databaseTypeArray = null;
	ArrayList sourceScriptTypeArray = null;
	ArrayList targetScriptTypeArray = null;
	ArrayList readinessScriptTypeArray = null;
	DataAcquisitionsForPreviousBusinessDateVb vObjMain = null;
	ExceptionCode exceptionCode = null;
	HttpSession httpses = request.getSession();
	if(session.getAttribute("userDetails")!=null)
		visionUsersVb = (VisionUsersVb)session.getAttribute("userDetails");
 	if(request.getAttribute("queryPopupList") != null){
		arrListMain = (ArrayList)request.getAttribute("queryPopupList");
		intRecCount = arrListMain.size();
		vObjMain = (DataAcquisitionsForPreviousBusinessDateVb)arrListMain.get(0);
 	}
 	if (httpses.getAttribute("pageLoadValues") != null) {
		List list = (ArrayList) httpses.getAttribute("pageLoadValues");
		if (list != null && list.size() > 0) {
			arrListErrorStatus = (ArrayList) list.get(0);
			arrListRecordIndicator = (ArrayList) list.get(1);
			/* templateNameArray=(ArrayList) list.get(2); */
			acquisitionStatusArray=(ArrayList) list.get(2);
			typeOfProcessArray=(ArrayList) list.get(3);
			databaseTypeArray=(ArrayList) list.get(4);
			sourceScriptTypeArray=(ArrayList) list.get(5);
			targetScriptTypeArray=(ArrayList) list.get(6);
			readinessScriptTypeArray=(ArrayList) list.get(7);
			connectivityTypeArray=(ArrayList) list.get(8);
			processfrequencyArray=(ArrayList) list.get(9);
		}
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
		arrListMain = (ArrayList)exceptionCode.getOtherInfo();
		intRecCount = arrListMain.size();
		vObjMain = (DataAcquisitionsForPreviousBusinessDateVb)arrListMain.get(0);		
	}
 	long totalRows = vObjMain.getTotalRows();
 	intMaker = visionUsersVb.getVisionId();
 	int index = (vObjMain.getInternalStatus()==0 ? 1: vObjMain.getInternalStatus());
 	ResourceBundle rsb = CommonUtils.getResourceManger();
 	String displayMessage = (((index-1) * pageSize) +1)+"    "+ CommonUtils.getErrorMsg("to ",rsb) +"    "+ ((index * pageSize) > vObjMain.getTotalRows() ? vObjMain.getTotalRows() : (index * pageSize)) +"    "+ CommonUtils.getErrorMsg("of ",rsb) +"    "+ vObjMain.getTotalRows();
%>
<script>
$(function(){ // DOM READY shorthand

	$('#show_hide').click(function( e ){
        e.preventDefault();
       	if(document.getElementById('lightcontentreview')){
        	document.getElementById('lightcontentreview').style.display='none';
        	document.getElementById('fadecontentreview').style.display='none';
        }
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
    });
});

$( "#lightcontent" ).draggable({
   	    containment: "body",
   	    cursor: "move",
   	    handle:".wowwindow-controlbar"
});

function fnBulkApprove(){
   	var intCount = document.frm_winpopup.elements.length;
  	var ctrlname = '';
  	var intSelCount = 0;
	document.frm_winpopup.chkAll.checked = false;
  	for(var intLoop = 0; intLoop < intCount; intLoop++){
  		ctrlname = document.frm_winpopup.elements[intLoop].name;
  		if (ctrlname.substr(0,3) == "chk" && document.frm_winpopup.elements[intLoop].checked == true){
  			ctrlname = document.frm_winpopup.elements[intLoop].name.substr(3);
			ctrlname = 'htxtmaker' + ctrlname;
			if (document.getElementById(ctrlname).value == "<%=intMaker%>"){
				$.msgBox({
				    title:"<message:message code='bulkApprove' javaScriptEscape='true' />",
				    content:"<message:message code='alertMakercannotapprove' javaScriptEscape='true' />",
				    type:"error"
				});				
				return;
			}
			intSelCount++;
  	 	}
  	}
  	if (intSelCount == 0){
  	 	$.msgBox({
		    title:"<message:message code='bulkApprove' javaScriptEscape='true' />",
		    content:"<message:message code='alertNoEntriesHaveBeenSelectedForApproval' javaScriptEscape='true' />",
		    type:"error"
		});
  	 	return;
  	}
	fnSubmit("Bulk Approve");
}
function fnBulkReject(){
 	document.frm_winpopup.chkAll.checked = false;
 	
 	if (fnAppValidToSubmit() == false){
  	 	$.msgBox({
		    title:"<message:message code='bulkReject' javaScriptEscape='true' />",
		    content:"<message:message code='alertNoEntriesHaveBeenSelectedForRejection' javaScriptEscape='true' />",
		    type:"error"
		});
  		return;
	}
	fnSubmit("Bulk Reject");
}
function fnAppValidToSubmit(){
	var intCount =document.frm_winpopup.elements.length;
	for(var intLoop = 0; intLoop < intCount; intLoop++){
		if (document.frm_winpopup.elements[intLoop].checked == true &&
			document.frm_winpopup.elements[intLoop].disabled == false){
			return true;
			}
	}
	return false;
}
function fnSubmit(strcategoryvalue){
	 showProgressBar();
	 $( ".display1 tr" ).each(function() {
 	    if( ($(this).css("background-color") == "rgb(41, 171, 225)") || ($(this).css("background-color") == "#29abe1")) {
			sessionStorage.setItem("CheckOperation",'Yes');
 	    }
 	 }); 	
	document.getElementById('lightcontent').style.display='block';
	document.getElementById('fadecontent').style.display='block';		
	if(ajx_req1){
	  	ajx_req1.abort();
   	}
    var mydata = $("form#frm_winpopup").serialize();
    var act;
    if (strcategoryvalue == "Bulk Approve")
  		act="builkDataAcquisitionsForPreviousBusinessDateApproval.html";
 	  else
 	   act="builkDataAcquisitionsForPreviousBusinessDateReject.html";
		
		 fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ 
	            type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	            url: act,
	            data: mydata,
	            beforeSend: function (){
           		    showProgressBar();
        	  	},complete: function (){
		          	hideProgressBar();
		        	document.getElementById('lightcontent').style.display='block';
					document.getElementById('fadecontent').style.display='block';		
       	  		},success: function(response, textStatus, xhr) {
	               $('#lightcontent').html(response);
	            },
	            error: function(xhr, textStatus, errorThrown) {
	    	 		$('#lightcontent').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound" javaScriptEscape="true" /></p>');
	            }
	        });
}

function fnClose(){
	top.opener.document.frmDataAcquisitionsForPreviousBusinessDate.htxtshowpopup.value = "false";
}
function displayDetails(varCountry,varLeBook,varProcessFrequency,varTemplateName,varBusinessName,varStat,highid){
	sessionStorage.setItem("CheckOperation",'NO');
	if(highid!='0'){
		$("table.display1 > tbody > tr").removeAttr('style');
		$("table.display1 > tbody > tr td a").css('color','#000');
	
	   	$("table.display1 > tbody > tr#"+highid+"").css('background-color','#29abe1');
	   	$("table.display1 > tbody > tr#"+highid+" a").css('color','#000');
	}
	document.frmDataAcquisitionsForPreviousBusinessDate.txtCountry.disabled = false;
	document.frmDataAcquisitionsForPreviousBusinessDate.txtCountry.value = varCountry;
	document.frmDataAcquisitionsForPreviousBusinessDate.txtLeBook.disabled = false;
	document.frmDataAcquisitionsForPreviousBusinessDate.txtLeBook.value = varLeBook;
	document.frmDataAcquisitionsForPreviousBusinessDate.lstProcessFrequency.disabled = false;
	document.frmDataAcquisitionsForPreviousBusinessDate.lstProcessFrequency.value = varProcessFrequency;
	document.frmDataAcquisitionsForPreviousBusinessDate.txtTemplateName.disabled = false;
	document.frmDataAcquisitionsForPreviousBusinessDate.txtTemplateName.value = varTemplateName;
	document.frmDataAcquisitionsForPreviousBusinessDate.txtBusinessDate.disabled = false;
	document.frmDataAcquisitionsForPreviousBusinessDate.txtBusinessDate.value = varBusinessName;
	 
	fnSubmitVT();
	
}
function navPage(d){
	var index = parseInt(document.getElementById("txtInternalStatus").value);
	if(index == 0)
		index = index + 1;
	index +=d;
	refreshDataProvider(index);	
}
function refreshDataProvider(start){
	document.getElementById("txtCurrentPage").value = start;
	document.getElementById("txtInternalStatus").value = start;
	document.getElementById('lightcontent').style.display='block';
	document.getElementById('fadecontent').style.display='block';
	
    if(ajx_req1){
	  	ajx_req1.abort();
   	}
   	var queryString = '';
   	document.getElementById("txtInternalStatus").value = start;  
	queryString = $("#frm_winpopup").serialize();
   	queryString=queryString+'&totalRows='+document.getElementById("txtTotalRows").value;	
   	
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'queryPopupDataAcquisitionsForPreviousBusinessDate.html?'+queryString,
		 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	          beforeSend: function (){
           		    showProgressBar();
        	  },complete: function (){
		          	hideProgressBar();
		        	document.getElementById('lightcontent').style.display='block';
					document.getElementById('fadecontent').style.display='block';		
       	  	  },success: function(output) {
			 	 if(output!=""){
				 	$('#lightcontent').html(output);
				 	sessionStorage.setItem("popup",output);
			      }else{
			 		$('#lightcontent').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound" javaScriptEscape="true" /></p>');
			      }
	 			}
		  });
}

</script>

<FORM NAME="frm_winpopup" METHOD="POST" id="frm_winpopup">
<!-- Pagination Perpose -->
<input type="hidden" name="currentPage" id="txtCurrentPage" value="<%=vObjMain.getCurrentPage()%>"/>
<input type="hidden" name="totalRows" id="txtTotalRows" value="<%=vObjMain.getTotalRows()%>"/>
<input type="hidden" name="internalStatus" id="txtInternalStatus" value="<%=vObjMain.getInternalStatus()%>"/>
<input type="hidden" name="txtRecodCount" value="<%=intRecCount%>"/>
<input type="hidden" name="csrfPreventionSalt" id="txtCsrfPreventionSalt" value="<c:out value='${csrfPreventionSalt}'/>"/>

<!-- Query Based on main page fields -->
<input type="hidden" name="businessDate" value="<%=vObjMain.getBusinessDate()%>"/>
<input type="hidden" name="templateName" value="<%=vObjMain.getTemplateName()%>"/>
<input type="hidden" name="recordIndicator" value="<%=vObjMain.getRecordIndicator()%>"/>
<input type="hidden" name="acquControlstatus" value="<%=vObjMain.getAcquControlstatus()%>"/>
<input type="hidden" name="country" value="<%=vObjMain.getCountry()%>"/>
<input type="hidden" name="leBook" value="<%=vObjMain.getLeBook()%>"/>

<input type="hidden" name="acquisitionStatus" value="<%=vObjMain.getAcquisitionStatus()%>"/>

<input type="hidden" name="typeOfProcess" value="<%=vObjMain.getTypeOfProcess()%>"/>
<input type="hidden" name="processFrequency" value="<%=vObjMain.getProcessFrequency()%>"/>
<input type="hidden" name="integrityScriptName" value="<%=vObjMain.getIntegrityScriptName()%>"/>
<input type="hidden" name="connectivityType" value="<%=vObjMain.getConnectivityType()%>"/>
<input type="hidden" name="connectivityDetails" value="<%=vObjMain.getConnectivityDetails()%>"/>
<input type="hidden" name="databaseType" value="<%=vObjMain.getDatabaseType()%>"/>
<input type="hidden" name="databaseConnectivityType" value="<%=vObjMain.getDatabaseConnectivityType()%>"/>
<input type="hidden" name="serverFolderDetails" value="<%=vObjMain.getServerFolderDetails()%>"/>
<input type="hidden" name="sourceScriptType" value="<%=vObjMain.getSourceScriptType()%>"/>
<input type="hidden" name="sourceServerScript" value="<%=vObjMain.getSourceServerScript()%>"/>
<input type="hidden" name="targetServerScript" value="<%=vObjMain.getTargetServerScript()%>"/>
<input type="hidden" name="acquisitionReadinessScript" value="<%=vObjMain.getAcquisitionReadinessScript()%>"/>
<input type="hidden" name="processStartTime" value="<%=vObjMain.getProcessStartTime()%>"/>
<input type="hidden" name="processEndTime" value="<%=vObjMain.getProcessEndTime()%>"/>
<input type="hidden" name="processSequence" value="<%=vObjMain.getProcessSequence()%>"/>
<input type="hidden" name="accessPermission" value="<%=vObjMain.getAccessPermission()%>"/>
<input type="hidden" name="eodFlag" value="<%=vObjMain.getEodFlag()%>"/>
<input type="hidden" name="recordCount" value="<%=vObjMain.getRecordCount()%>"/>

<input type="hidden" name="timeSlotL1" value="<%=vObjMain.getTimeSlotL1()%>"/>
<input type="hidden" name="timeSlotL2" value="<%=vObjMain.getTimeSlotL2()%>"/>
<input type="hidden" name="timeSlotL3" value="<%=vObjMain.getTimeSlotL3()%>"/>
<input type="hidden" name="alertMobNoL1" value="<%=vObjMain.getAlertMobNoL1()%>"/>
<input type="hidden" name="alertMobNoL2" value="<%=vObjMain.getAlertMobNoL2()%>"/>
<input type="hidden" name="alertMobNoL3" value="<%=vObjMain.getAlertMobNoL3()%>"/>
<input type="hidden" name="alertEmailIDL1" value="<%=vObjMain.getAlertEmailIDL1()%>"/>
<input type="hidden" name="alertEmailIDL2" value="<%=vObjMain.getAlertEmailIDL2()%>"/>
<input type="hidden" name="alertEmailIDL3" value="<%=vObjMain.getAlertEmailIDL3()%>"/>
<input type="hidden" name="autoAuthorizationTime" value="<%=vObjMain.getAutoAuthorizationTime()%>"/>
<input type="hidden" name="emailIdCompletion" value="<%=vObjMain.getEmailIdCompletion()%>"/>
<input type="hidden" name="emailIdFailed" value="<%=vObjMain.getEmailIdFailed()%>"/>

<div class="wowwindow-controlbar">
	<div class="close" title="<message:message code="clickToClose"/>" style="cursor:pointer;margin-top:5px;" onClick="lightclose();"></div>
	<div class="minimize"  title="<message:message code="clickToMinimize"/>"  style="margin-top:5px;cursor:pointer;" id="show_hide"></div>
	<div class="wowwindow-title"><message:message code="dataAcquistionPBDQuery" /></div>
 </div>
	<div class="slidingDiv" style="display: block;">
	  <table class="display1" id="gridtableID">
		 <colgroup>
	        <col width="30px">
	        <col width="100px">
	        <col width="150px">
	        <col width="180px">
	       <col width="100px">
   		 </colgroup>
            <thead>
                <tr>
					<th class="ui-state-default" nowrap><input class=checkbox type="checkbox" name="chkAll" id="chkAll" onClick="javascript:fnSelectall('chkAll')"/></th>
					<th class="ui-state-default" nowrap><message:message code="stakeHolder"/></th>
					<th class="ui-state-default" nowrap><message:message code="processFrequency"/></th>
					<th class="ui-state-default" nowrap><message:message code="templateName"/></th>
					<th class="ui-state-default" nowrap><message:message code="indicator"/></th>
                </tr>
            </thead>
	        <tbody>
	        <%if ((intRecCount  == 2) && ("".equalsIgnoreCase(strSeverity)) && index==1){
				vObjMain = (DataAcquisitionsForPreviousBusinessDateVb) arrListMain.get(1);%>
			<script>
				sessionStorage.setItem("popup",'');
				displayDetails('<%=vObjMain.getCountry()%>','<%=vObjMain.getLeBook()%>','<%=vObjMain.getProcessFrequency()%>','<%=vObjMain.getTemplateName()%>','<%=vObjMain.getBusinessDate()%>',0,0);
			</script>	
			<%} else if (intRecCount > 1){
				for(Ctr=1; Ctr < arrListMain.size(); Ctr++){
			%>
			
		<tr id='<%=Ctr %>n' <%if(Ctr%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>>
				<%vObjMain = (DataAcquisitionsForPreviousBusinessDateVb) arrListMain.get(Ctr);%>
		<td align="center" id="ch">
			<input onClick="fnEachselectall('<%=Ctr %>n')" class="checkbox" type="checkbox" name="chk<%=Ctr%>" id="chk<%=Ctr%>" <%if (vObjMain.getRecordIndicator() == 0) {%> disabled="true" <%}%>>
		</td>
		<td id="t">
			<a id="aID" href="javascript:displayDetails('<%=vObjMain.getCountry()%>','<%=vObjMain.getLeBook()%>', '<%=vObjMain.getProcessFrequency()%>','<%=vObjMain.getTemplateName()%>','<%=vObjMain.getBusinessDate()%>','<%=vObjMain.getRecordIndicator()%>','<%=Ctr %>n');">
			<%=vObjMain.getLeBook()%></a>
		</td>
		<td id="t">
			<%if ( "DLY".equalsIgnoreCase(vObjMain.getProcessFrequency())){%>
			<a  id="aID" href="javascript:displayDetails('<%=vObjMain.getCountry()%>','<%=vObjMain.getLeBook()%>', '<%=vObjMain.getProcessFrequency()%>','<%=vObjMain.getTemplateName()%>','<%=vObjMain.getBusinessDate()%>','<%=vObjMain.getRecordIndicator()%>','<%=Ctr %>n');">Daily</a>
			<%}else if ("MTH".equalsIgnoreCase(vObjMain.getProcessFrequency())){%>
			<a id="aID" href="javascript:displayDetails('<%=vObjMain.getCountry()%>','<%=vObjMain.getLeBook()%>', '<%=vObjMain.getProcessFrequency()%>','<%=vObjMain.getTemplateName()%>' ,'<%=vObjMain.getBusinessDate()%>','<%=vObjMain.getRecordIndicator()%>','<%=Ctr %>n');">Monthly</a>
			<%}else if ("WK".equalsIgnoreCase(vObjMain.getProcessFrequency())){%>
			<a id="aID" href="javascript:displayDetails('<%=vObjMain.getCountry()%>','<%=vObjMain.getLeBook()%>', '<%=vObjMain.getProcessFrequency()%>','<%=vObjMain.getTemplateName()%>','<%=vObjMain.getBusinessDate()%>','<%=vObjMain.getRecordIndicator()%>','<%=Ctr %>n');">Weekly</a>
			<%}%></td>
		<td id="t">
			<a id="aID" href="javascript:displayDetails('<%=vObjMain.getCountry()%>','<%=vObjMain.getLeBook()%>', '<%=vObjMain.getProcessFrequency()%>','<%=vObjMain.getTemplateName()%>','<%=vObjMain.getBusinessDate()%>','<%=vObjMain.getRecordIndicator()%>','<%=Ctr %>n');">
			<%=vObjMain.getTemplateName()%></a>
		</td>	
		<td id="t">
			<%if (vObjMain.getRecordIndicator() == 0){%>
			<a  id="aID" href="javascript:displayDetails('<%=vObjMain.getCountry()%>','<%=vObjMain.getLeBook()%>', '<%=vObjMain.getProcessFrequency()%>','<%=vObjMain.getTemplateName()%>','<%=vObjMain.getBusinessDate()%>','<%=vObjMain.getRecordIndicator()%>','<%=Ctr %>n');">Approved</a>
			<%}else if (vObjMain.getRecordIndicator() == 2){intApproveEnabling = 1;%>
			<a id="aID" href="javascript:displayDetails('<%=vObjMain.getCountry()%>','<%=vObjMain.getLeBook()%>', '<%=vObjMain.getProcessFrequency()%>','<%=vObjMain.getBusinessDate()%>','<%=vObjMain.getTemplateName()%>' ,'<%=vObjMain.getRecordIndicator()%>','<%=Ctr %>n');">Add Pending</a>
			<script> document.getElementById("chk" + "<%=Ctr%>").disabled = false </script>
			<%}else if (vObjMain.getRecordIndicator() == 1 ){intApproveEnabling = 1;%>
			<a id="aID" href="javascript:displayDetails('<%=vObjMain.getCountry()%>','<%=vObjMain.getLeBook()%>', '<%=vObjMain.getProcessFrequency()%>','<%=vObjMain.getBusinessDate()%>','<%=vObjMain.getTemplateName()%>' ,'<%=vObjMain.getRecordIndicator()%>','<%=Ctr %>n');">Modify Pending</a>
			<script> document.getElementById("chk" + "<%=Ctr%>").disabled = false </script>
			<%}else if (vObjMain.getRecordIndicator() == 3 ){intApproveEnabling = 1;%>
			<a id="aID" href="javascript:displayDetails('<%=vObjMain.getCountry()%>','<%=vObjMain.getLeBook()%>', '<%=vObjMain.getProcessFrequency()%>','<%=vObjMain.getBusinessDate()%>','<%=vObjMain.getTemplateName()%>' ,'<%=vObjMain.getRecordIndicator()%>','<%=Ctr %>n');">Delete Pending</a>
			<script> document.getElementById("chk" + "<%=Ctr%>").disabled = false </script>
			<%}%>
			<input type="hidden" name="txtCountry<%=Ctr%>" value="<%=vObjMain.getCountry()%>">
			<input type="hidden" name="txtLeBook<%=Ctr%>" value="<%=vObjMain.getLeBook()%>">
			<input type="hidden" name="lstProcessFrequency<%=Ctr%>" value="<%=vObjMain.getProcessFrequency()%>">
			<input type="hidden" name="txtTemplateName<%=Ctr%>" value="<%=vObjMain.getTemplateName()%>">
			<input type="hidden" name="txtBusinessDate<%=Ctr%>" value="<%=vObjMain.getBusinessDate()%>">
			<input type="hidden" name="htxtRecordIndicator<%=Ctr%>" value="<%=vObjMain.getRecordIndicator()%>">
			<input type="hidden" name="htxtmaker<%=Ctr%>" id="htxtmaker<%=Ctr%>" value="<%=vObjMain.getMaker()%>">		
		</td>
		<%}%>
		</tr>
		<%}else{
			Ctr = Ctr+2;
		%>
		<tr style="height: 22px !important">
			<td width="100%" colspan=4 align=center style="color:red;text-align:center;"><message:message code="sorryNoRecordsFound" /></td>
		</tr>
	<%}%>

	<!-- For Grid -->
	<%if(intRecCount<21){
	  //Ctr = Ctr+2;
	  for(; Ctr<=intDisplaySize; Ctr++){%>
	  	<tr <%if(Ctr%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>>
	  	<td id="ch">&nbsp;</td>
	    <td id="t">&nbsp;</td>
	    <td id="t">&nbsp;</td>
	    <td id="t">&nbsp;</td>
	    <td id="t">&nbsp;</td>
	   </tr>
	 <%}
	  } %>
 </tbody>
</table>

 <% if (intRecCount > 1){%>
	<hr style="color:#2A3672;">
 	<table border="0" width="100%" cellspacing=0 style="font-family:Arial;font-weight:bold;font-size:12px;">
   	<tr class="row1">
    	<td width="90%" style="padding-left:10px;visibility: visible;color:#000;" >
     	<message:message code="displayingRecords" /> <%=displayMessage%>
    	</td>
    	<%if(index > 1){%>
    		<td width="100" class="rgt" style="visibility:visible;cursor: pointer;" >
    		<img id = "imgprevious" onclick="navPage(-1)" src="images/prev_on.gif" title="<message:message code="clickToMovePrevious" />" style="cursor:hand;">
    		</td>
    	<%}else{%>
    		<td width="100" class="rgt" style="visibility:visible;" >
    		<img id = "imgprevious" onclick="" src="images/prev_off.gif" title="" >
    		</td>
    	<%}if ((index * pageSize) < totalRows){%>
    		<td width="100" class="left" style="visibility:visible; cursor: pointer;" >
    		<img id = "imgprevious" onclick="navPage(1);" src="images/next_on.gif" 
    		title="<message:message code="clickToMoveNext" />" style="cursor:hand;">
    		</td>
    	<%}else{%>
    		<td width="100" class="left" style="visibility:visible;" >
    		<img id = "imgprevious" onclick="" src="images/next_off.gif" title="" >
    		</td>
    	<%}if (intRecCount > intDisplaySize)
		intRecCount = intDisplaySize ;%>
   </tr>
 </table>
<%}
 if(strResult.trim().length() > 0){
	if("F".equalsIgnoreCase(strSeverity)){%>
		<script>
		if(sessionStorage.getItem("CheckOperation")=='Yes'){
			$.msgBox({
				title:"<message:message code='error' javaScriptEscape='true' />",
			    content:"<%=strResult%>",
			    type:"error"
			});
		}
		</script>	
<%}else if("S".equalsIgnoreCase(strSeverity)){%>
		<script>
		if(sessionStorage.getItem("CheckOperation")=='Yes'){
			$.msgBox({
			    title:"<message:message code='success' javaScriptEscape='true' />",
			    content:"<%=strResult%>"
			});
		}
					
		</script>
<%}}%>
<%if (intApproveEnabling == 1){%>
<%@include file="buttonsbulk.jsp"%>
<%}else if (intRecCount > 0){%>
 	<script>
  		document.frm_winpopup.chkAll.disabled = true;
 	</script>
<%}%>
</div>
</FORM>