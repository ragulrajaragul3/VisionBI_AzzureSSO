<%@page import="com.vision.util.CommonUtils"%>
<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.wb.TransactionCodesWb"%>
<%@page import="com.vision.vb.TransactionCodesVb"%>
<%@page import="com.vision.vb.VisionUsersVb"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<%@taglib uri="http://www.springframework.org/tags" prefix="message"%>
<script src="js/jquery-ui.js"></script>
<%/* JSP Variables Initialisation */
  	String strResult       = "";
  	ArrayList arrListMain  = null;
  	ArrayList queryResult  = null;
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
	TransactionCodesVb vObjMain = null;
	ArrayList<NumSubTabVb> arrListSource = null;
	ArrayList<AlphaSubTabVb> arrListChannel = null;
	ExceptionCode exceptionCode = null;
	HttpSession httpses       = request.getSession();
	if(session.getAttribute("userDetails")!=null)
		visionUsersVb = (VisionUsersVb)session.getAttribute("userDetails");
	
	if(httpses.getAttribute("pageLoadValues") != null){
		List list = (ArrayList)httpses.getAttribute("pageLoadValues");	
		if (list != null && list.size()>0){
			arrListSource = (ArrayList) list.get(2);
			arrListChannel = (ArrayList) list.get(3);
		}
	}	
 	if(request.getAttribute("queryPopupList") != null){
		arrListMain = (ArrayList)request.getAttribute("queryPopupList");
        
		intRecCount = arrListMain.size();
		vObjMain = (TransactionCodesVb)arrListMain.get(0);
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
		vObjMain = (TransactionCodesVb)arrListMain.get(0);		
		System.out.println("exceptionCode.getErrorMsg() : "+exceptionCode.getErrorMsg());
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
		$('#lightcontent').css('width','856px');
        $('#lightcontent').css('display','block');
        $('#lightcontent').css('cursor','move');
        $('#lightcontent').css('border','3px solid #34549A');
        $('#lightcontent').css('z-index','1002');
        var w=$('#center').parent().width();
		var aw=(w-859)/2;
		$('.white_overlaycontent').css('left',aw);
		$('.white_overlaycontent').css('right',aw);
		$('#lightcontent').css('width','856px');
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
  		act="builkTransactionCodesApproval.html";
  	  else
  	   act="builkTransactionCodesReject.html";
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
	top.opener.document.frmTransactionCode.htxtshowpopup.value = "false";
}
function displayDetails(varTransactionCode,varSourceId,varTransactionChannel, varCountry, varLeBook, varStat,highid){
	sessionStorage.setItem("CheckOperation",'NO');
	if(highid!='0'){
		$("table.display1 > tbody > tr").removeAttr('style');
		$("table.display1 > tbody > tr td a").css('color','#000');
	
	   	$("table.display1 > tbody > tr#"+highid+"").css('background-color','#29abe1');
	   	$("table.display1 > tbody > tr#"+highid+" a").css('color','#000');
	}
	document.frmTransactionCode.txtTransactionCode.disabled = false;
	document.frmTransactionCode.txtTransactionCode.value = varTransactionCode;
	document.frmTransactionCode.lstSourceId.disabled = false;
	document.frmTransactionCode.lstSourceId.value = varSourceId;
	document.frmTransactionCode.lstTransactionChannel.disabled = false;
	document.frmTransactionCode.lstTransactionChannel.value =varTransactionChannel;
	document.frmTransactionCode.txtCountry.disabled = false;
	document.frmTransactionCode.txtCountry.value = varCountry;
	document.frmTransactionCode.txtLeBook.disabled = false;
	document.frmTransactionCode.txtLeBook.value = varLeBook;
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
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'queryPopupTransactionCodes.html?'+queryString,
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

<!-- Query Based on main page fields -->
<input type="hidden" name="country" value="<%=vObjMain.getCountry()%>"/>
<input type="hidden" name="leBook" value="<%=vObjMain.getLeBook()%>"/>
<input type="hidden" name="sourceId" value="<%=vObjMain.getSourceId()%>"/>
<input type="hidden" name="transactionCode" value="<%=vObjMain.getTransactionCode()%>"/>
<input type="hidden" name="currency" value="<%=vObjMain.getCurrency()%>"/>
<input type="hidden" name="transCodeDescription" value="<%=vObjMain.getTransCodeDescription()%>"/>
<input type="hidden" name="transactionCodeGroup" value="<%=vObjMain.getTransactionCodeGroup()%>"/>
<input type="hidden" name="transactionCodeGroupDesc" value="<%=vObjMain.getTransactionCodeGroupDesc()%>"/>
<input type="hidden" name="transactionChannel" value="<%=vObjMain.getTransactionChannel()%>"/>
<input type="hidden" name="includeCount" value="<%=vObjMain.getIncludeCount()%>"/>
<input type="hidden" name="fixedUnitCost" value="<%=vObjMain.getFixedUnitCost()%>"/>
<input type="hidden" name="dynamicUnitCost" value="<%=vObjMain.getDynamicUnitCost()%>"/>
<input type="hidden" name="cost1" value="<%=vObjMain. getCost1()%>"/>
<input type="hidden" name="cost2" value="<%=vObjMain.getCost2()%>"/>
<input type="hidden" name="tcAttribute1" value="<%=vObjMain.getTcAttribute1()%>"/>
<input type="hidden" name="tcAttribute2" value="<%=vObjMain.getTcAttribute2()%>"/>
<input type="hidden" name="tcAttribute3" value="<%=vObjMain.getTcAttribute3()%>"/>
<input type="hidden" name="groupFixedUnitCost" value="<%=vObjMain.getGroupFixedUnitCost()%>"/>
<input type="hidden" name="groupDynamicUnitCost" value="<%=vObjMain.getGroupDynamicUnitCost()%>"/>
<input type="hidden" name="groupCost1" value="<%=vObjMain.getGroupCost1()%>"/>
<input type="hidden" name="groupCost2" value="<%=vObjMain.getGroupCost2()%>"/>
<input type="hidden" name="transCodeStatus" value="<%=vObjMain.getTransCodeStatus()%>"/>   
<input type="hidden" name="csrfPreventionSalt" id="txtCsrfPreventionSalt" value="<c:out value='${csrfPreventionSalt}'/>"/>       
<input type="hidden" name="recordIndicator" value="<%=vObjMain.getRecordIndicator()%>"/>

<div class="wowwindow-controlbar">
	<div class="close" title="<message:message code="clickToClose"/>" style="cursor:pointer;margin-top:5px;" onClick="lightclose();"></div>
	<div class="minimize" title="<message:message code="clickToMinimize"/>" style="margin-top:5px;cursor:pointer;" id="show_hide"></div>
	<div class="wowwindow-title"><message:message code="TransactionCodeQuery" /></div>
 </div>
	<div class="slidingDiv" style="display: block;border:none !important;width:100%">
	
		 <table class="display1" id="gridtableID" style="width:100%table-layout: fixed; overflow: hidden;">
		 <colgroup>
	        <col width="25px">
	        <col width="55px">
	        <col width="55px">
	        <col width="100px">
	        <col width="166px">
	        <col width="166px">
	        <col width="166px">
	        <col width="100px">
   		 </colgroup>
   		 
            <thead>
                <tr>
				<th class="ui-state-default" nowrap><input class=checkbox type="checkbox" name="chkAll" id="chkAll" onClick="javascript:fnSelectall('chkAll')"/></th>
				<th class="ui-state-default" nowrap><message:message code="country" /></th>
				<th class="ui-state-default" nowrap><message:message code="leBook" /></th>
				<th class="ui-state-default" nowrap><message:message code='transCode'/></th>
		        <th class="ui-state-default" nowrap><message:message code="description" /></th>
		        <th class="ui-state-default" nowrap><message:message code="sourceId" /></th>
		        <th class="ui-state-default" nowrap><message:message code="transactionChannel"/></th>
		        <th class="ui-state-default" nowrap><message:message code="indicator" /></th>
		      </tr>
            </thead>
	        <tbody>
	        
	    <%if ((intRecCount == 2) && ("".equalsIgnoreCase(strSeverity)) && index==1){%>
			<%vObjMain = (TransactionCodesVb) arrListMain.get(1);%>
			<script>
				sessionStorage.setItem("popup",'');
				
				displayDetails('<%=vObjMain.getTransactionCode()%>','<%=vObjMain.getSourceId()%>','<%=vObjMain.getTransactionChannel()%>', '<%=vObjMain.getCountry()%>', '<%=vObjMain.getLeBook()%>',0,0);
			</script>	
			<%} else if (intRecCount > 1){
				for(Ctr=1; Ctr < arrListMain.size(); Ctr++){
					
					/*if (intDisplaySize != 0){
						// If the total record is > display range, then remove the Last record from the array List
						if (Ctr == intDisplaySize){
							break;
						}
					}*/%>
<!-- 					All the Key to be Added Here -->
		<tr id='<%=Ctr %>n' <%if(Ctr%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>>
				<%vObjMain = (TransactionCodesVb) arrListMain.get(Ctr);%>
		<td align="center" id="ch">
			<input onClick="fnEachselectall('<%=Ctr %>n')" class="checkbox" type="checkbox" name="chk<%=Ctr%>" id="chk<%=Ctr%>" <%if (vObjMain.getRecordIndicator() == 0) {%> disabled="true" <%}%>>
		</td>
		<td id="t">
			<a id="aID" title="<%=((vObjMain.getCountry().length()>=23)?vObjMain.getCountry():"")%>" href="javascript:displayDetails('<%=vObjMain.getTransactionCode()%>','<%=vObjMain.getSourceId()%>','<%=vObjMain.getTransactionChannel()%>', '<%=vObjMain.getCountry()%>', '<%=vObjMain.getLeBook()%>', '<%=vObjMain.getRecordIndicator()%>','<%=Ctr %>n');"><%=((vObjMain.getCountry().length()>23)?vObjMain.getCountry().substring(0, 23)+"..":vObjMain.getCountry())%></a>
		</td>
		<td id="t">
			<a id="aID" title="<%=((vObjMain.getLeBook().length()>=23)?vObjMain.getLeBook():"")%>" href="javascript:displayDetails('<%=vObjMain.getTransactionCode()%>','<%=vObjMain.getSourceId()%>','<%=vObjMain.getTransactionChannel()%>', '<%=vObjMain.getCountry()%>', '<%=vObjMain.getLeBook()%>', '<%=vObjMain.getRecordIndicator()%>','<%=Ctr %>n');"><%=((vObjMain.getLeBook().length()>23)?vObjMain.getLeBook().substring(0, 23)+"..":vObjMain.getLeBook())%></a>
		</td>
		<td id="t">
			<a id="aID" title="<%=((vObjMain.getTransactionCode().length()>=10)?vObjMain.getTransactionCode():"")%>" href="javascript:displayDetails('<%=vObjMain.getTransactionCode()%>','<%=vObjMain.getSourceId()%>','<%=vObjMain.getTransactionChannel()%>', '<%=vObjMain.getCountry()%>', '<%=vObjMain.getLeBook()%>', '<%=vObjMain.getRecordIndicator()%>','<%=Ctr %>n');"><%=((vObjMain.getTransactionCode().length()>10)?vObjMain.getTransactionCodeGroup().substring(0, 10)+"..":vObjMain.getTransactionCode())%></a>
		</td>
		<td id="t" nowrap>
			<a id="aID" title="<%=((vObjMain.getTransCodeDescription().length()>=23)?vObjMain.getTransCodeDescription():"")%>" href="javascript:displayDetails('<%=vObjMain.getTransactionCode()%>','<%=vObjMain.getSourceId()%>','<%=vObjMain.getTransactionChannel()%>',  '<%=vObjMain.getCountry()%>', '<%=vObjMain.getLeBook()%>', '<%=vObjMain.getRecordIndicator()%>','<%=Ctr %>n');"><%=((vObjMain.getTransCodeDescription().length()>23)?vObjMain.getTransCodeDescription().substring(0, 23)+"..":vObjMain.getTransCodeDescription())%></a>
		</td>
		<td id="t">
			<a id="aID" title="<%=((vObjMain.getSourceId().length()>=23)?vObjMain.getSourceId():"")%>" href="javascript:displayDetails('<%=vObjMain.getTransactionCode()%>','<%=vObjMain.getSourceId()%>','<%=vObjMain.getTransactionChannel()%>',  '<%=vObjMain.getCountry()%>', '<%=vObjMain.getLeBook()%>', '<%=vObjMain.getRecordIndicator()%>','<%=Ctr %>n');">
		<% for (NumSubTabVb numSubTabVb: arrListSource){
			if (Integer.parseInt(vObjMain.getSourceId()) == numSubTabVb.getNumSubTab()){%>
				<%=numSubTabVb.getDescription().trim().length()>23?numSubTabVb.getDescription().substring(0, 23)+"..":numSubTabVb.getDescription()%>
			<%}}%>			
			</a>
		</td>
		<td id="t">
			<a id="aID" title="<%=((vObjMain.getTransactionChannel().length()>=23)?vObjMain.getTransactionChannel():"")%>" href="javascript:displayDetails('<%=vObjMain.getTransactionCode()%>','<%=vObjMain.getSourceId()%>','<%=vObjMain.getTransactionChannel()%>',  '<%=vObjMain.getCountry()%>', '<%=vObjMain.getLeBook()%>', '<%=vObjMain.getRecordIndicator()%>','<%=Ctr %>n');">
			<% for (AlphaSubTabVb numSubTabVb: arrListChannel){
				if (vObjMain.getTransactionChannel().equalsIgnoreCase(numSubTabVb.getAlphaSubTab())){
					%>
					<%=numSubTabVb.getDescription().trim().length()>23?numSubTabVb.getDescription().substring(0, 23)+"..":numSubTabVb.getDescription()%>
				<%}}%>
			</a>
		</td>
		<td id="t">
			<%if (vObjMain.getRecordIndicator() == 0){%>
			<a  id="aID" href="javascript:displayDetails('<%=vObjMain.getTransactionCode()%>','<%=vObjMain.getSourceId()%>','<%=vObjMain.getTransactionChannel()%>', '<%=vObjMain.getCountry()%>', '<%=vObjMain.getLeBook()%>', '<%=vObjMain.getRecordIndicator()%>','<%=Ctr %>n');">Approved</a>
			<%}else if (vObjMain.getRecordIndicator() == 2){intApproveEnabling = 1;%>
			<a id="aID" href="javascript:displayDetails('<%=vObjMain.getTransactionCode()%>','<%=vObjMain.getSourceId()%>','<%=vObjMain.getTransactionChannel()%>', '<%=vObjMain.getCountry()%>', '<%=vObjMain.getLeBook()%>', '<%=vObjMain.getRecordIndicator()%>','<%=Ctr %>n');">Add Pending</a>
			<script> document.getElementById("chk" + "<%=Ctr%>").disabled = false </script>
			<%}else if (vObjMain.getRecordIndicator() == 1 ){intApproveEnabling = 1;%>
			<a id="aID" href="javascript:displayDetails('<%=vObjMain.getTransactionCode()%>','<%=vObjMain.getSourceId()%>','<%=vObjMain.getTransactionChannel()%>', '<%=vObjMain.getCountry()%>', '<%=vObjMain.getLeBook()%>', '<%=vObjMain.getRecordIndicator()%>','<%=Ctr %>n');">Modify Pending</a>
			<script> document.getElementById("chk" + "<%=Ctr%>").disabled = false </script>
			<%}else if (vObjMain.getRecordIndicator() == 3 ){intApproveEnabling = 1;%>
			<a id="aID" href="javascript:displayDetails('<%=vObjMain.getTransactionCode()%>','<%=vObjMain.getSourceId()%>','<%=vObjMain.getTransactionChannel()%>', '<%=vObjMain.getCountry()%>', '<%=vObjMain.getLeBook()%>', '<%=vObjMain.getRecordIndicator()%>','<%=Ctr %>n');">Delete Pending</a>
			<script> document.getElementById("chk" + "<%=Ctr%>").disabled = false </script>
			<%}%>
			<input type="hidden" name="txtTransactionCode<%=Ctr%>" value="<%=vObjMain.getTransactionCode()%>">
			<input type="hidden" name="lstSourceId<%=Ctr%>" value="<%=vObjMain.getSourceId()%>">
			<input type="hidden" name="lstTransactionChannel<%=Ctr%>" value="<%=vObjMain.getTransactionChannel()%>">
			<input type="hidden" name="txtCountry<%=Ctr%>" value="<%=vObjMain.getCountry()%>">
			<input type="hidden" name="txtLeBook<%=Ctr%>" value="<%=vObjMain.getLeBook()%>">
			<input type="hidden" name="htxtRecordIndicator<%=Ctr%>" value="<%=vObjMain.getRecordIndicator()%>">
			<input type="hidden" name="htxtmaker<%=Ctr%>" id="htxtmaker<%=Ctr%>" value="<%=vObjMain.getMaker()%>">		
		</td>
		<%}%>
		</tr>
		<%}else{
			Ctr = Ctr+2;
		%>
		<tr style="height: 22px !important">
			<td width="100%" colspan=8 align=center style="color:red;text-align:center;"><message:message code="sorryNoRecordsFound" /></td>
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
