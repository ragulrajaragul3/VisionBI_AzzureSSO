<%@page import="com.vision.util.CommonUtils"%>
<%@page import="com.vision.vb.FinMthBalancesVb"%>
<%@taglib uri="http://www.springframework.org/tags" prefix="message"%>
<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@page import="com.vision.vb.FinMthBalancesVb"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<script src="js/jquery-ui.js"></script>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<%/* JSP Variables Initialisation */
	String strResult       = "";
	ArrayList arrListMain  = null;
	ArrayList queryResult  = null;
	long intMaker           = 0;
	int intApproveEnabling = 0;
	int intRecCount        = 0;
	int Ctr                = 0;
	int pageSize = 20;
	String strArrFlag[]    = null;
	String strLastMove     = "NEXT";
	int intDisplaySize     = 20;
	int intPreviousCount   = 0;
	int intNextCount       = 0;
	NumSubTabVb vObjNumTab;
	FinMthBalancesVb vObjMain = null;
	ExceptionCode exceptionCode = null;
	if(request.getAttribute("queryPopupList") != null){
		arrListMain = (ArrayList)request.getAttribute("queryPopupList");
		intRecCount = arrListMain.size();
		vObjMain = (FinMthBalancesVb)arrListMain.get(0);
 	}
	if(request.getAttribute("ExceptionCode")!=null){
		exceptionCode = (ExceptionCode)request.getAttribute("ExceptionCode");
		arrListMain = (ArrayList)exceptionCode.getOtherInfo();
		strResult = exceptionCode.getErrorMsg();
		intRecCount = arrListMain.size();
		vObjMain = (FinMthBalancesVb)arrListMain.get(0);		
	}
	long totalRows = vObjMain.getTotalRows();
	intMaker = vObjMain.getMaker();
	int index = (vObjMain.getInternalStatus()==0 ? 1: vObjMain.getInternalStatus());
	ResourceBundle rsb = CommonUtils.getResourceManger();
 	String displayMessage = (((index-1) * pageSize) +1)+"    "+ CommonUtils.getErrorMsg("to ",rsb) +"    "+ ((index * pageSize) > vObjMain.getTotalRows() ? vObjMain.getTotalRows() : (index * pageSize)) +"    "+ CommonUtils.getErrorMsg("of ",rsb) +"    "+ vObjMain.getTotalRows();
%>
<script>
function displayDetails(varCountry, varLeBook, varYearMonth,varSeqFm, highid){	
	if(highid!='0'){
		$("table.display1 > tbody > tr").removeAttr('style');
		$("table.display1 > tbody > tr td a").css('color','#000');
	
	   	$("table.display1 > tbody > tr#"+highid+"").css('background-color','#29abe1');
	   	$("table.display1 > tbody > tr#"+highid+" a").css('color','#000');
	}
	document.frmFinMthBalances.txtCountry.readonly;
	document.frmFinMthBalances.txtCountry.value = varCountry;
	document.frmFinMthBalances.txtLeBook.readonly;
	document.frmFinMthBalances.txtLeBook.value = varLeBook;
	document.frmFinMthBalances.txtYearMonth.readonly;
	document.frmFinMthBalances.txtYearMonth.value = varYearMonth;
	document.frmFinMthBalances.txtSequenceFm.readonly;
	document.frmFinMthBalances.txtSequenceFm.value = varSeqFm;
	fnSubmitVT();
}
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

function navPagePop1(d){
	var index = parseInt(document.getElementById("txtPopUpInternalStatus").value);
	if(index == 0)
		index = index + 1;
	index +=d;
	refreshDataProvider(index);	
}
function refreshDataProvider(start){
	document.getElementById("txtCurrentPopPage").value = start;
	document.getElementById("txtPopUpInternalStatus").value = start;
	document.getElementById('lightcontent').style.display='block';
	document.getElementById('fadecontent').style.display='block';
    if(ajx_req1){
	  	ajx_req1.abort();
   	}
   	var queryString = '';
   	document.getElementById("txtPopUpInternalStatus").value = start;  
	queryString = $("#frm_winpopup").serialize();
   	queryString=queryString+'&totalRows='+document.getElementById("txtPopUpTotalrows").value;
	 /*$('.slidingDiv1').html('<img class="ajax-loader" src="images/loading.png"/>');*/
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'queryPopupFinMthBalances.html?'+queryString,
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
			      }else{
			 		$('#lightcontent').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound" javaScriptEscape="true" /></p>');
			      }
	 			}
		  });
}

</script>

<FORM NAME="frm_winpopup" id="frm_winpopup" METHOD="POST">
<!-- Pagination Perpose -->
<input type="hidden" name="currentPage" id="txtCurrentPopPage" value="<%=vObjMain.getCurrentPage() %>"/>
<input type="hidden" name="totalRows" id="txtPopUpTotalrows" value="<%=vObjMain.getTotalRows() %>"/>
<input type="hidden" name="internalStatus" id="txtPopUpInternalStatus" value="<%=vObjMain.getInternalStatus() %>"/>
<input type="hidden" name="country" value="<%=vObjMain.getCountry() %>"/>
<input type="hidden" name="leBook" value="<%=vObjMain.getLeBook() %>"/>
<input type="hidden" name="yearMonth" value="<%=vObjMain.getYearMonth() %>"/>
<input type="hidden" name="sequenceFm" value="<%=vObjMain.getSequenceFm() %>"/>
<input type="hidden" name="customerId" value="<%=vObjMain.getCustomerId() %>"/>
<input type="hidden" name="contractId" value="<%=vObjMain.getContractId() %>"/>
<input type="hidden" name="recordType" value="<%=vObjMain.getRecordType() %>"/>
<input type="hidden" name="glEnrichId" value="<%=vObjMain.getGlEnrichId() %>"/>
<input type="hidden" name="customerIdMgt" value="<%=vObjMain.getCustomerIdMgt() %>"/>
<input type="hidden" name="officeAccount" value="<%=vObjMain.getOfficeAccount() %>"/>
<input type="hidden" name="bsGl" value="<%=vObjMain.getBsGl() %>"/>
<input type="hidden" name="plGl" value="<%=vObjMain.getPlGl() %>"/>
<input type="hidden" name="visionOuc" value="<%=vObjMain.getVisionOuc() %>"/>
<input type="hidden" name="visionSbu" value="<%=vObjMain.getVisionSbu() %>"/>
<input type="hidden" name="accountOfficer" value="<%=vObjMain.getAccountOfficer() %>"/>
<input type="hidden" name="costCenter" value="<%=vObjMain.getCostCenter() %>"/>
<input type="hidden" name="currency" value="<%=vObjMain.getCurrency() %>"/>
<input type="hidden" name="misCurrency" value="<%=vObjMain.getMisCurrency() %>"/>
<input type="hidden" name="accrualStatus" value="<%=vObjMain.getAccrualStatus() %>"/>
<input type="hidden" name="creditLine" value="<%=vObjMain.getCreditLine() %>"/>
<input type="hidden" name="poolCode" value="<%=vObjMain.getPoolCode() %>"/>
<input type="hidden" name="sourceId" value="<%=vObjMain.getSourceId() %>"/>
<input type="hidden" name="originalOuc" value="<%=vObjMain.getOriginalOuc() %>"/>
<input type="hidden" name="financialAttribute1" value="<%=vObjMain.getFinancialAttribute1() %>"/>
<input type="hidden" name="financialAttribute2" value="<%=vObjMain.getFinancialAttribute2() %>"/>
<input type="hidden" name="financialAttribute3" value="<%=vObjMain.getFinancialAttribute3() %>"/>
<input type="hidden" name="csrfPreventionSalt" id="txtCsrfPreventionSalt" value="<c:out value='${csrfPreventionSalt}'/>"/>

<input type="hidden" name="txtRecodCount" value="<%=intRecCount%>"/>
<div class="wowwindow-controlbar">
	<div class="close" title="<message:message code="clickToClose"/>" style="cursor:pointer;margin-top:5px;" onClick="lightclose();"></div>
	<div class="minimize" title="<message:message code="clickToMinimize"/>" style="margin-top:5px;cursor:pointer;" id="show_hide"></div>
	<div class="wowwindow-title"><th class="ui-state-default" nowrap><message:message code="finMthBalQuery" /></div>
 </div>
 
 <div class="slidingDiv" style="display: block;">
	 <table class="display1" id="gridtableID"  style="width:560px;table-layout: fixed; overflow: hidden;">
		<colgroup>
	        <col width="55px">
	        <col width="55px">
	        <col width="70px">
	        <col width="85px">
	        <col width="90px">
	        <col width="120px">
	        <col width="90px">
   		 </colgroup>
           <thead>
           	   <th class="ui-state-default" nowrap><message:message code="country" /></th>
           	   <th class="ui-state-default" nowrap><message:message code="leBook" /></th>
           	   <th class="ui-state-default" nowrap><message:message code="yearMonth" /></th>
           	   <th class="ui-state-default" nowrap><message:message code="sequenceFm" /></th>
           	   <th class="ui-state-default" nowrap><message:message code="customerId" /></th>
           	   <th class="ui-state-default" nowrap><message:message code="ContractId" /></th>
           	   <th class="ui-state-default" nowrap><message:message code="visionOUC" /></th>
           </thead>
	        <tbody>
<%if (intRecCount == 2 && vObjMain.getCurrentPage() == 1){%>
	<%vObjMain = (FinMthBalancesVb) arrListMain.get(1); %>
	<script>
		sessionStorage.setItem("popup",'');
		displayDetails('<%=vObjMain.getCountry()%>', '<%=vObjMain.getLeBook()%>', '<%=vObjMain.getYearMonth()%>','<%=vObjMain.getSequenceFm()%>',0);
	</script>   
<%}else if (intRecCount > 1){
	for(Ctr=1; Ctr < arrListMain.size(); Ctr++){
		if (intDisplaySize != 0){
			if (Ctr == intDisplaySize){
				break;
			}
		}%>
	<tr id='<%=Ctr %>n' <%if(Ctr%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>>
        <%vObjMain = (FinMthBalancesVb) arrListMain.get(Ctr); %>
		<td id="t" nowrap="nowrap" >
			<a href="javascript:displayDetails('<%=vObjMain.getCountry()%>', '<%=vObjMain.getLeBook()%>', '<%=vObjMain.getYearMonth()%>','<%=vObjMain.getSequenceFm()%>','<%=Ctr %>n');" style="text-decoration: none;color:#000;">
			<%=vObjMain.getCountry()%></a>
		</td>
		<td id="t" nowrap="nowrap" >
			<a href="javascript:displayDetails('<%=vObjMain.getCountry()%>', '<%=vObjMain.getLeBook()%>', '<%=vObjMain.getYearMonth()%>','<%=vObjMain.getSequenceFm()%>','<%=Ctr %>n');" style="text-decoration: none;color:#000;">
			<%=vObjMain.getLeBook()%></a>
		</td>
		<td id="t" nowrap="nowrap" >
			<a href="javascript:displayDetails('<%=vObjMain.getCountry()%>', '<%=vObjMain.getLeBook()%>', '<%=vObjMain.getYearMonth()%>','<%=vObjMain.getSequenceFm()%>','<%=Ctr %>n');" style="text-decoration: none;color:#000;">
			<%=vObjMain.getYearMonth()%></a>
		</td>		
		<td id="t" nowrap="nowrap" >
			<a href="javascript:displayDetails('<%=vObjMain.getCountry()%>', '<%=vObjMain.getLeBook()%>', '<%=vObjMain.getYearMonth()%>','<%=vObjMain.getSequenceFm()%>','<%=Ctr %>n');" style="text-decoration: none;color:#000;">
			<%=vObjMain.getSequenceFm()%></a>
		</td>
		<td id="t" nowrap="nowrap" >
			<a href="javascript:displayDetails('<%=vObjMain.getCountry()%>', '<%=vObjMain.getLeBook()%>', '<%=vObjMain.getYearMonth()%>','<%=vObjMain.getSequenceFm()%>','<%=Ctr %>n');" style="text-decoration: none;color:#000;">
			<%=vObjMain.getCustomerId()%></a>
		</td>
		<td id="t" nowrap="nowrap" >
			<a href="javascript:displayDetails('<%=vObjMain.getCountry()%>', '<%=vObjMain.getLeBook()%>', '<%=vObjMain.getYearMonth()%>','<%=vObjMain.getSequenceFm()%>','<%=Ctr %>n');" style="text-decoration: none;color:#000;">
			<%=vObjMain.getContractId()%></a>
		</td>
		<td id="t" nowrap="nowrap" >
			<a href="javascript:displayDetails('<%=vObjMain.getCountry()%>', '<%=vObjMain.getLeBook()%>', '<%=vObjMain.getYearMonth()%>','<%=vObjMain.getSequenceFm()%>','<%=Ctr %>n');" style="text-decoration: none;color:#000;">
			<%=vObjMain.getVisionOuc()%></a>
		</td>		
	<%}%>
	</tr>
		<%}else{
			Ctr = Ctr+2;
		%>
		<tr style="height: 22px !important">
			<td width="100%" colspan=7 align=center style="color:red;text-align:center;"><message:message code="sorryNoRecordsFound" /></td>
		</tr>
	<%}%>
	
	
<%if(intRecCount<21){
  for(; Ctr<=intDisplaySize; Ctr++){%>
  	<tr <%if(Ctr%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>>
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

<%if (intRecCount > 1){%>
<hr style="color:#2A3672;">
 	<table border="0" width="100%" cellspacing=0 style="background:#ffffff;font-family:Arial;font-weight:bold;font-size:12px;">
   	<tr  class="row1">
    	<td width="90%" style="padding-left:10px;visibility: visible;color:#000;" >
     	<message:message code="displayingRecords" /> <%=displayMessage%>
    	</td>
    	<%if(index > 1){%>
    		<td width="100" style="visibility:visible; cursor: pointer;" >
    		<img id = "imgprevious" onclick="navPagePop1(-1)" src="images/prev_on.gif" title="<message:message code="clickToMovePrevious" />" style="cursor:hand;">
    		</td>
    	<%}else{%>
    		<td width="100" style="visibility:visible;" >
    		<img id = "imgprevious" onclick="" src="images/prev_off.gif" title="" >
    		</td>
    	<%}if ((index * pageSize) < totalRows){%>
    		<td width="100" class="left" style="visibility:visible; cursor: pointer;" >
    		<img id = "imgprevious" onclick="navPagePop1(1);" src="images/next_on.gif" title="<message:message code="clickToMoveNext" />" style="cursor:hand;">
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
</FORM>