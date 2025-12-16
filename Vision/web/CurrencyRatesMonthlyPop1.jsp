<%@page import="com.vision.vb.CurrencyRatesMonthlyVb"%>
<%@taglib uri="http://www.springframework.org/tags" prefix="message"%>
<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@page import="com.vision.vb.CurrencyRatesMonthlyVb"%>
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
	ArrayList<AlphaSubTabVb> arrListDataSource = null;
	int intDisplaySize     = 20;
	int intPreviousCount   = 0;
	int intNextCount       = 0;
	NumSubTabVb vObjNumTab;
	CurrencyRatesMonthlyVb vObjMain = null;
	ExceptionCode exceptionCode = null;
	if(request.getAttribute("queryPopupList") != null){
		queryResult = (ArrayList)request.getAttribute("queryPopupList");
		arrListDataSource = (ArrayList)queryResult.get(0);
		arrListMain = (ArrayList)queryResult.get(1);
		intRecCount = arrListMain.size();
		vObjMain = (CurrencyRatesMonthlyVb)arrListMain.get(0);
	}
	if(request.getAttribute("ExceptionCode")!=null){
		exceptionCode = (ExceptionCode)request.getAttribute("ExceptionCode");
		arrListMain = (ArrayList)exceptionCode.getOtherInfo();
		strResult = exceptionCode.getErrorMsg();
		intRecCount = arrListMain.size();
		vObjMain = (CurrencyRatesMonthlyVb)arrListMain.get(0);		
	}
	long totalRows = vObjMain.getTotalRows();
	intMaker = vObjMain.getMaker();
	int index = (vObjMain.getInternalStatus()==0 ? 1: vObjMain.getInternalStatus());
	int displayMessage = (((index - 1) * pageSize) + 1);
	long dispMsgTot = ((index * pageSize) > vObjMain.getTotalRows() ? vObjMain.getTotalRows() : (index * pageSize));
	long rowsCount = vObjMain.getTotalRows();
%>
<script>
function displayDetails(varDataSource, varCountry, varLeBook, varYear, varMonth, highid){	
	if(highid!='0'){
		$("table.display1 > tbody > tr").removeAttr('style');
		$("table.display1 > tbody > tr td a").css('color','#000');
	
	   	$("table.display1 > tbody > tr#"+highid+"").css('background-color','#29abe1');
	   	$("table.display1 > tbody > tr#"+highid+" a").css('color','#000');
	}
	document.frmCurrencyRatesMonthly.lstDataSource.readonly;
	document.frmCurrencyRatesMonthly.lstDataSource.value = varDataSource;
	document.frmCurrencyRatesMonthly.txtCountry.readonly;
	document.frmCurrencyRatesMonthly.txtCountry.value = varCountry;
	document.frmCurrencyRatesMonthly.txtLeBook.readonly;
	document.frmCurrencyRatesMonthly.txtLeBook.value = varLeBook;
	document.frmCurrencyRatesMonthly.txtYear.readonly;
	document.frmCurrencyRatesMonthly.txtYear.value = varYear;
	document.frmCurrencyRatesMonthly.txtMonth.readonly;
	document.frmCurrencyRatesMonthly.txtMonth.value = varMonth;
	document.frmCurrencyRatesMonthly.txtCurrency.value = '<%=vObjMain.getCurrency()%>';
	document.frmCurrencyRatesMonthly.txtWashRate.value = '<%=vObjMain.getWashRate()%>';
	document.frmCurrencyRatesMonthly.lstCurrencyRatesMthStatus.value = '<%=vObjMain.getCcyRateStatus()%>';
	document.frmCurrencyRatesMonthly.lstRecordIndicator.value = '<%=vObjMain.getRecordIndicator()%>';
	fnSubmitPP();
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
   	queryString=queryString+'country='+document.getElementById("txtPopUpCountry").value;
   	queryString=queryString+'&leBook='+document.getElementById("txtPopUpLeBook").value;
   	queryString=queryString+'&dataSource='+document.getElementById("lstPopUpDataSource").value;
   	queryString=queryString+'&year='+document.getElementById("txtPopUpYear").value;
   	queryString=queryString+'&month='+document.getElementById("txtPopUpMonth").value;   	
   	queryString=queryString+'&currentPage='+start;
   	queryString=queryString+'&totalRows='+document.getElementById("txtPopUpTotalrows").value;
   	queryString=queryString+'&internalStatus='+start;
   	
	 /*$('.slidingDiv1').html('<img class="ajax-loader" src="images/loading.png"/>');*/
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'queryPopupCurrencyRatesMonthly.html?'+queryString,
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

<FORM NAME="frm_winpopup" id="frm_winpopup" METHOD="POST">
<!-- Pagination Perpose -->
<input type="hidden" name="currentPage" id="txtCurrentPopPage" value="<%=vObjMain.getCurrentPage() %>"/>
<input type="hidden" name="totalRows" id="txtPopUpTotalrows" value="<%=vObjMain.getTotalRows() %>"/>
<input type="hidden" name="internalStatus" id="txtPopUpInternalStatus" value="<%=vObjMain.getInternalStatus() %>"/>
<input type="hidden" name="dataSource" id="lstPopUpDataSource" value="<%=vObjMain.getDataSource() %>"/>
<input type="hidden" name="country" id="txtPopUpCountry" value="<%=vObjMain.getCountry() %>"/>
<input type="hidden" name="leBook" id="txtPopUpLeBook" value="<%=vObjMain.getLeBook() %>"/>
<input type="hidden" name="year" id="txtPopUpYear" value="<%=vObjMain.getYear() %>"/>
<input type="hidden" name="month" id="txtPopUpMonth" value="<%=vObjMain.getMonth() %>"/>
<input type="hidden" name="txtRecodCount" value="<%=intRecCount%>"/>
<input type="hidden" name="csrfPreventionSalt" id="txtCsrfPreventionSalt" value="<c:out value='${csrfPreventionSalt}'/>"/>

<div class="wowwindow-controlbar">
	<div class="close" title="<message:message code="clickToClose"/>" style="cursor:pointer;margin-top:5px;" onClick="lightclose();"></div>
	<div class="minimize" title="<message:message code="clickToMinimize"/>" style="margin-top:5px;cursor:pointer;" id="show_hide"></div>
	<div class="wowwindow-title"><message:message code="currencyRatesMonthly" />&nbsp;<message:message code="query" /></div>
 </div>
 
 <div class="slidingDiv" style="display: block;">
	 <table class="display1" id="gridtableID"  style="width:560px;table-layout: fixed; overflow: hidden;">
		<colgroup>
	        <col width="140px">
	        <col width="100px">
	        <col width="100px">
	        <col width="100px">
	        <col width="100px">
   		 </colgroup>
           <thead>
           	   <th class="ui-state-default" nowrap><message:message code="dataSource" /></th>
	           <th class="ui-state-default" nowrap><message:message code="country" /></th>
	           <th class="ui-state-default" nowrap><message:message code="leBook" /></th>
	           <th class="ui-state-default" nowrap><message:message code="year" /></th>
	           <th class="ui-state-default" nowrap><message:message code="month" /></th>
           </thead>
	        <tbody>
<%if ((intRecCount  == 2) && index==1){%>
	<%vObjMain = (CurrencyRatesMonthlyVb) arrListMain.get(1); %>
	<script>
		sessionStorage.setItem("popup",'');
		displayDetails('<%=vObjMain.getDataSource()%>','<%=vObjMain.getCountry()%>','<%=vObjMain.getLeBook()%>', '<%=vObjMain.getYear()%>', '<%=vObjMain.getMonth()%>',0);
	</script>   
<%}else if (intRecCount > 1){
	for(Ctr=1; Ctr < arrListMain.size(); Ctr++){
		if (intDisplaySize != 0){
			if (Ctr > intDisplaySize){
				break;
			}
		}%>
	<tr id='<%=Ctr %>n' <%if(Ctr%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>>
        <%vObjMain = (CurrencyRatesMonthlyVb) arrListMain.get(Ctr); %>
		<td id="t" nowrap="nowrap" >&nbsp;
			<a href="javascript:displayDetails('<%=vObjMain.getDataSource()%>','<%=vObjMain.getCountry()%>','<%=vObjMain.getLeBook()%>', '<%=vObjMain.getYear()%>', '<%=vObjMain.getMonth()%>','<%=Ctr %>n');" style="text-decoration: none;color:#000;">
			<% for (AlphaSubTabVb alphaSubTab: arrListDataSource){
				if (vObjMain.getDataSource().equalsIgnoreCase(alphaSubTab.getAlphaSubTab())){
					%><%=alphaSubTab.getDescription().trim()%>
				<%}}%></a>
		</td>
		<td id="t" nowrap="nowrap" >&nbsp;
			<a href="javascript:displayDetails('<%=vObjMain.getDataSource()%>','<%=vObjMain.getCountry()%>','<%=vObjMain.getLeBook()%>', '<%=vObjMain.getYear()%>', '<%=vObjMain.getMonth()%>','<%=Ctr %>n');" style="text-decoration: none;color:#000;">
			<%=vObjMain.getCountry()%></a>
		</td>
		<td id="t" nowrap="nowrap" >&nbsp;
			<a href="javascript:displayDetails('<%=vObjMain.getDataSource()%>','<%=vObjMain.getCountry()%>','<%=vObjMain.getLeBook()%>', '<%=vObjMain.getYear()%>', '<%=vObjMain.getMonth()%>','<%=Ctr %>n');" style="text-decoration: none;color:#000;">
			<%=vObjMain.getLeBook()%></a>
		</td>
		<td style="text-align: right;padding-right: 5px;" id="t" nowrap="nowrap" >&nbsp;
			<a href="javascript:displayDetails('<%=vObjMain.getDataSource()%>','<%=vObjMain.getCountry()%>','<%=vObjMain.getLeBook()%>', '<%=vObjMain.getYear()%>', '<%=vObjMain.getMonth()%>','<%=Ctr %>n');" style="text-decoration: none;color:#000;">
			<%=vObjMain.getYear()%></a>
		</td>
		<td id="t" style="text-align: right;padding-right: 5px;" nowrap="nowrap" >&nbsp;
			<a href="javascript:displayDetails('<%=vObjMain.getDataSource()%>','<%=vObjMain.getCountry()%>','<%=vObjMain.getLeBook()%>', '<%=vObjMain.getYear()%>', '<%=vObjMain.getMonth()%>','<%=Ctr %>n');" style="text-decoration: none;color:#000;">
			<%=vObjMain.getMonth()%></a>
		</td>
	<%}%>
	</tr>
		<%}else{
			Ctr = Ctr+2;
		%>
		<tr style="height: 22px !important">
			<td width="100%" colspan=5 align=center style="color:red;text-align:center;"><message:message code="sorryNoRecordsFound" /></td>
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
     	<message:message code="displayingRecords" /> <%=displayMessage%> <message:message code="to" /> <%=dispMsgTot%> <message:message code="of" /> <%=rowsCount%>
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