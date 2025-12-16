<%@page import="com.vision.vb.AccountsProductVb"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.wb.AccountsProductWb"%>
<%@page import="com.vision.vb.AccountsProductVb"%>
<%@page import="com.vision.vb.VisionUsersVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<script src="js/jquery-ui.js"></script>
<%@taglib uri="http://www.springframework.org/tags" prefix="message"%>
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
	AccountsProductVb vObjMain = null;
	ExceptionCode exceptionCode = null;
	if(session.getAttribute("userDetails")!=null)
		visionUsersVb = (VisionUsersVb)session.getAttribute("userDetails");
 	if(request.getAttribute("queryPopupList") != null){
		arrListMain = (ArrayList)request.getAttribute("queryPopupList");
		intRecCount = arrListMain.size();
		vObjMain = (AccountsProductVb)arrListMain.get(0);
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
		vObjMain = (AccountsProductVb)arrListMain.get(0);		
		System.out.println("exceptionCode.getErrorMsg() : "+exceptionCode.getErrorMsg());
	}
 	long totalRows = vObjMain.getTotalRows();
 	intMaker = visionUsersVb.getVisionId();
 	int index = (vObjMain.getInternalStatus()==0 ? 1: vObjMain.getInternalStatus());
 	int displayMessage = (((index - 1) * pageSize) + 1);
	long dispMsgTot = ((index * pageSize) > vObjMain.getTotalRows() ? vObjMain.getTotalRows() : (index * pageSize));
	long rowsCount = vObjMain.getTotalRows();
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
/*
function fnSubmit(strcategoryvalue){
	if (strcategoryvalue == "Bulk Approve")
		document.frm_winpopup.action="builkAccountsProductApproval.html";
	else
		document.frm_winpopup.action="builkAccountsProductReject.html";
		document.frm_winpopup.submit();
}
*/
function fnSubmit(strcategoryvalue){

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
  		act="builkAccountsProductApproval.html";
  	  else
  	   act="builkAccountsProductReject.html";
		 $('.slidingDiv1').html('<img class="ajax-loader" src="images/loading.png"/>');
			
		 fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({
			 type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	            url: act,
	            data: mydata,
	       beforeSend: function (){
  			 showProgressBar();
	  		}, complete: function (){
	          	hideProgressBar();
	        	document.getElementById('lightcontent').style.display='block';
				document.getElementById('fadecontent').style.display='block';		
	  		},
	            success: function(response, textStatus, xhr) {
	               $('#lightcontent').html(response);
	            },
	            error: function(xhr, textStatus, errorThrown) {
	    	 		$('#lightcontent').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound" javaScriptEscape="true" /></p>');
	            }
	        });
}

function fnClose(){
	top.opener.document.frmAccountsProduct.htxtshowpopup.value = "false";
}
function displayDetails(varCountry, varLeBook, varProductCode, varCurrency, varStat,highid){

	sessionStorage.setItem("CheckOperation",'NO');
	if(highid!='0'){
		$("table.display1 > tbody > tr").removeAttr('style');
		$("table.display1 > tbody > tr td a").css('color','#000');
	
	   	$("table.display1 > tbody > tr#"+highid+"").css('background-color','#29abe1');
	   	$("table.display1 > tbody > tr#"+highid+" a").css('color','#000');
	}
	document.frmAccountsProduct.txtCountry.disabled = false;
	document.frmAccountsProduct.txtCountry.value = varCountry;

	document.frmAccountsProduct.txtLeBook.disabled = false;
	document.frmAccountsProduct.txtLeBook.value = varLeBook;
	
	document.frmAccountsProduct.txtProductCode.disabled = false;
	document.frmAccountsProduct.txtProductCode.value = varProductCode;

	document.frmAccountsProduct.txtCurrency.disabled = false;
	document.frmAccountsProduct.txtCurrency.value = varCurrency;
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
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'queryPopupAccountsProduct.html?'+queryString,
		 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		 	     beforeSend: function (){
  			 showProgressBar();
	  		}, complete: function (){
	          	hideProgressBar();
	        	document.getElementById('lightcontent').style.display='block';
				document.getElementById('fadecontent').style.display='block';		
	  		},
		 	  success: function(output) {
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
<input type="hidden" name="recordIndicator" value="<%=vObjMain.getRecordIndicator()%>"/>
<input type="hidden" name="country" value="<%=vObjMain.getCountry()%>"/>
<input type="hidden" name="leBook" value="<%=vObjMain.getLeBook()%>"/>
<input type="hidden" name="productCode" value="<%=vObjMain.getProductCode()%>"/>
<input type="hidden" name="currency" value="<%=vObjMain.getCurrency()%>"/>
<input type="hidden" name="accountsProductStatus" value="<%=vObjMain.getAccountsProductStatus()%>"/>
<input type="hidden" name="interestBasis" value="<%=vObjMain.getInterestBasis()%>"/>
<input type="hidden" name="interestType" value="<%=vObjMain.getInterestType()%>"/>
<input type="hidden" name="interestRateChargeId" value="<%=vObjMain.getInterestRateChargeId()%>"/>
<input type="hidden" name="taxInterestRate" value="<%=vObjMain.getTaxInterestRate()%>"/>
<input type="hidden" name="balType" value="<%=vObjMain.getBalType()%>"/>
<input type="hidden" name="minStartDate" value="<%=vObjMain.getMinStartDate()%>"/>
<input type="hidden" name="maxEndDate" value="<%=vObjMain.getMaxEndDate()%>"/>
<input type="hidden" name="averageBalances" value="<%=vObjMain.getAverageBalances()%>"/>
<input type="hidden" name="averageBalancesFee" value="<%=vObjMain.getAverageBalancesFee()%>"/>
<input type="hidden" name="accountsService" value="<%=vObjMain.getAccountsService()%>"/>
<input type="hidden" name="accountsServiceFee" value="<%=vObjMain.getAccountsServiceFee()%>"/>
<input type="hidden" name="freeCheckBookPeriod" value="<%=vObjMain.getFreeCheckBookPeriod()%>"/>
<input type="hidden" name="freeCheckBookLeaves" value="<%=vObjMain.getFreeCheckBookLeaves()%>"/>
<input type="hidden" name="issuePrimaryCard" value="<%=vObjMain.getIssuePrimaryCard()%>"/>
<input type="hidden" name="issueJoinCard" value="<%=vObjMain.getIssueJoinCard()%>"/>
<input type="hidden" name="issueMyDesignCard" value="<%=vObjMain.getIssueMyDesignCard()%>"/>
<input type="hidden" name="issueChipPinEnableCard" value="<%=vObjMain.getIssueChipPinEnableCard()%>"/>
<input type="hidden" name="cardAnuualPrimaryCard" value="<%=vObjMain.getCardAnuualPrimaryCard()%>"/>
<input type="hidden" name="cardAnnualJoinCard" value="<%=vObjMain.getCardAnnualJoinCard()%>"/>
<input type="hidden" name="accountCloserCharge" value="<%=vObjMain.getAccountCloserCharge()%>"/>
<input type="hidden" name="otpIssue" value="<%=vObjMain.getOtpIssue()%>"/>
<input type="hidden" name="ourBankAtm" value="<%=vObjMain.getOurBankAtm()%>"/>
<input type="hidden" name="otherBankAtm" value="<%=vObjMain.getOtherBankAtm()%>"/>
<input type="hidden" name="cashWithdrawalCountry" value="<%=vObjMain.getCashWithdrawalCountry()%>"/>
<input type="hidden" name="cashWithdrawalIntnl" value="<%=vObjMain.getCashWithdrawalIntnl()%>"/>
<input type="hidden" name="balanceEnquiryCountry" value="<%=vObjMain.getBalanceEnquiryCountry()%>"/>
<input type="hidden" name="balanceEnquiryIntnl" value="<%=vObjMain.getBalanceEnquiryIntnl()%>"/>
<input type="hidden" name="ccmIntnlDebitCardTrans" value="<%=vObjMain.getCcmIntnlDebitCardTrans()%>"/>
<input type="hidden" name="outwardCheque" value="<%=vObjMain.getOutwardCheque()%>"/>
<input type="hidden" name="inwardCheque" value="<%=vObjMain.getInwardCheque()%>"/>
<input type="hidden" name="ecsDebit" value="<%=vObjMain.getEcsDebit()%>"/>
<input type="hidden" name="noOfTransaction" value="<%=vObjMain.getNoOfTransaction()%>"/>
<input type="hidden" name="transactionAmount" value="<%=vObjMain.getTransactionAmount()%>"/>
<input type="hidden" name="feesOnCashTransaction" value="<%=vObjMain.getFeesOnCashTransaction()%>"/>
<input type="hidden" name="maxAMount" value="<%=vObjMain.getMaxAMount()%>"/>
<input type="hidden" name="chequeCollections" value="<%=vObjMain.getChequeCollections()%>"/>
<input type="hidden" name="rtgsFundTransfers" value="<%=vObjMain.getRtgsFundTransfers()%>"/>
<input type="hidden" name="neftFundTransfers" value="<%=vObjMain.getNeftFundTransfers()%>"/>
<input type="hidden" name="replacePrimaryCard" value="<%=vObjMain.getReplacePrimaryCard()%>"/>
<input type="hidden" name="replaceJoinCard" value="<%=vObjMain.getReplaceJoinCard()%>"/>
<input type="hidden" name="replaceMyDesignCard" value="<%=vObjMain.getReplaceMyDesignCard()%>"/> 
<input type="hidden" name="replaceChipPinEnableCard" value="<%=vObjMain.getReplaceChipPinEnableCard()%>"/>
<input type="hidden" name="replaceOTPDevice" value="<%=vObjMain.getReplaceOTPDevice()%>"/> 
<input type="hidden" name="duplicatePin" value="<%=vObjMain.getDuplicatePin()%>"/>
<input type="hidden" name="duplicatePassbook" value="<%=vObjMain.getDuplicatePassbook()%>"/>
<input type="hidden" name="duplicateStatement" value="<%=vObjMain.getDuplicateStatement()%>"/>
<input type="hidden" name="stopPaymentCheque" value="<%=vObjMain.getStopPaymentCheque()%>"/>
<input type="hidden" name="stopPaymentEcs" value="<%=vObjMain.getStopPaymentEcs()%>"/>
<input type="hidden" name="ddCancelation" value="<%=vObjMain.getDdCancelation()%>"/>
<input type="hidden" name="ddRevalidatin" value="<%=vObjMain.getDdRevalidatin()%>"/> 
<input type="hidden" name="ddDuplicate" value="<%=vObjMain.getDdDuplicate()%>"/> 
<input type="hidden" name="ddIssuance" value="<%=vObjMain.getDdIssuance()%>"/>
<input type="hidden" name="additonalChqBookLeaves" value="<%=vObjMain.getAdditonalChqBookLeaves()%>"/>
<input type="hidden" name="additonalChequeBook" value="<%=vObjMain.getAdditonalChequeBook()%>"/> 
<input type="hidden" name="valueAddedSMSAlert" value="<%=vObjMain.getValueAddedSMSAlert()%>"/>
<input type="hidden" name="valueAddedSMSAlertFee" value="<%=vObjMain.getValueAddedSMSAlertFee()%>"/>
<input type="hidden" name="balanceCerificate" value="<%=vObjMain.getBalanceCerificate()%>"/>
<input type="hidden" name="addressConfirmation" value="<%=vObjMain.getAddressConfirmation()%>"/> 
<input type="hidden" name="singatureVerifications" value="<%=vObjMain.getSingatureVerifications()%>"/>
<input type="hidden" name="photoAttestation" value="<%=vObjMain.getPhotoAttestation()%>"/> 

<div class="wowwindow-controlbar">    
<div class="close" title="<message:message code="clickToClose"/>" style="cursor:pointer;margin-top:5px;" onClick="lightclose();"></div>
	<div class="minimize" title="<message:message code="clickToMinimize"/>" style="margin-top:5px;cursor:pointer;" id="show_hide"></div>
	<div class="wowwindow-title"><message:message code='accountsProduct' />&nbsp;<message:message code='query' /></div>
 </div>
	<div class="slidingDiv" style="display: block;">
	
		 <table class="display1" id="gridtableID" style="width:560px;table-layout: fixed; overflow: hidden;">
		 <colgroup>
	        <col width="30px">
	        <col width="100px">
	        <col width="100px">
	       	<col width="100px">
	       	<col width="100px">
	       	<col width="100px">
   		 </colgroup>
   		 
            <thead>
                <tr>
				<th class="ui-state-default" nowrap><input class=checkbox type="checkbox" name="chkAll" id="chkAll" onClick="javascript:fnSelectall('chkAll')"/></th>
				<th class="ui-state-default" nowrap><message:message code="country" /></th>
		        <th class="ui-state-default" nowrap><message:message code="leBook" /></th>
		        <th class="ui-state-default" nowrap><message:message code="productCode" /></th>
		        <th class="ui-state-default" nowrap><message:message code="currency" /></th>
		        <th class="ui-state-default" nowrap><message:message code="recordIndicator" /></th>
		      
                </tr>
            </thead>
	        <tbody>
	        
	        <%if (intRecCount == 2 && ("".equalsIgnoreCase(strSeverity)) && index==1){%>
			<%vObjMain = (AccountsProductVb) arrListMain.get(1);%>
			<script>
				sessionStorage.setItem("popup",'');
				
				displayDetails('<%=vObjMain.getCountry()%>','<%=vObjMain.getLeBook()%>','<%=vObjMain.getProductCode()%>','<%=vObjMain.getCurrency()%>',0,0);
			</script>	
			<%} else if (intRecCount > 1){
				for(Ctr=1; Ctr < arrListMain.size(); Ctr++){
			%>
		<tr id='<%=Ctr %>n' <%if(Ctr%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>>
				<%vObjMain = (AccountsProductVb) arrListMain.get(Ctr);%>
		<td align="center" id="ch">
			<input onClick="fnEachselectall('<%=Ctr %>n')" class="checkbox" type="checkbox" name="chk<%=Ctr%>" id="chk<%=Ctr%>" <%if (vObjMain.getRecordIndicator() == 0) {%> disabled="true" <%}%>>
		</td>
		<td id="t">
			<a id="aID" href="javascript:displayDetails('<%=vObjMain.getCountry()%>','<%=vObjMain.getLeBook()%>','<%=vObjMain.getProductCode()%>','<%=vObjMain.getCurrency()%>', '<%=vObjMain.getRecordIndicator()%>','<%=Ctr %>n');"><%=vObjMain.getCountry()%></a>
		</td>
		<td id="t">
			<a id="aID" href="javascript:displayDetails('<%=vObjMain.getCountry()%>','<%=vObjMain.getLeBook()%>','<%=vObjMain.getProductCode()%>','<%=vObjMain.getCurrency()%>', '<%=vObjMain.getRecordIndicator()%>','<%=Ctr %>n');"><%=vObjMain.getLeBook()%></a>
		</td>
		<td id="t">
			<a id="aID" href="javascript:displayDetails('<%=vObjMain.getCountry()%>','<%=vObjMain.getLeBook()%>','<%=vObjMain.getProductCode()%>','<%=vObjMain.getCurrency()%>', '<%=vObjMain.getRecordIndicator()%>','<%=Ctr %>n');"><%=vObjMain.getProductCode()%></a>
		</td>
		<td id="t">
			<a id="aID" href="javascript:displayDetails('<%=vObjMain.getCountry()%>','<%=vObjMain.getLeBook()%>','<%=vObjMain.getProductCode()%>','<%=vObjMain.getCurrency()%>', '<%=vObjMain.getRecordIndicator()%>','<%=Ctr %>n');"><%=vObjMain.getCurrency()%></a>
		</td>
		<td id="t">
			<%if (vObjMain.getRecordIndicator() == 0){%>
			<a  id="aID" href="javascript:javascript:displayDetails('<%=vObjMain.getCountry()%>','<%=vObjMain.getLeBook()%>','<%=vObjMain.getProductCode()%>','<%=vObjMain.getCurrency()%>' '<%=vObjMain.getRecordIndicator()%>','<%=Ctr %>n');">Approved</a>
			<%}else if (vObjMain.getRecordIndicator() == 2){intApproveEnabling = 1;%>
			<a id="aID" href="javascript:javascript:displayDetails('<%=vObjMain.getCountry()%>','<%=vObjMain.getLeBook()%>','<%=vObjMain.getProductCode()%>','<%=vObjMain.getCurrency()%>' '<%=vObjMain.getRecordIndicator()%>','<%=Ctr %>n');">Add Pending</a>
			<script> document.getElementById("chk" + "<%=Ctr%>").disabled = false </script>
			<%}else if (vObjMain.getRecordIndicator() == 1 ){intApproveEnabling = 1;%>
			<a id="aID" href="javascript:javascript:displayDetails('<%=vObjMain.getCountry()%>','<%=vObjMain.getLeBook()%>','<%=vObjMain.getProductCode()%>','<%=vObjMain.getCurrency()%>' '<%=vObjMain.getRecordIndicator()%>','<%=Ctr %>n');">Modify Pending</a>
			<script> document.getElementById("chk" + "<%=Ctr%>").disabled = false </script>
			<%}else if (vObjMain.getRecordIndicator() == 3 ){intApproveEnabling = 1;%>
			<a id="aID" href="javascript:javascript:displayDetails('<%=vObjMain.getCountry()%>','<%=vObjMain.getLeBook()%>','<%=vObjMain.getProductCode()%>','<%=vObjMain.getCurrency()%>' '<%=vObjMain.getRecordIndicator()%>','<%=Ctr %>n');">Delete Pending</a>
			<script> document.getElementById("chk" + "<%=Ctr%>").disabled = false </script>
			<%}%>
			<input type="hidden" name="txtCountry<%=Ctr%>" value="<%=vObjMain.getCountry()%>">
			<input type="hidden" name="txtLeBook<%=Ctr%>" value="<%=vObjMain.getLeBook()%>">
			<input type="hidden" name="txtProductCode<%=Ctr%>" value="<%=vObjMain.getProductCode()%>">
			<input type="hidden" name="txtCurrency<%=Ctr%>" value="<%=vObjMain.getCurrency()%>">
			<input type="hidden" name="htxtRecordIndicator<%=Ctr%>" value="<%=vObjMain.getRecordIndicator()%>">
			<input type="hidden" name="htxtmaker<%=Ctr%>" id="htxtmaker<%=Ctr%>" value="<%=vObjMain.getMaker()%>">		
		</td>
		<%}%>
		</tr>
		<%}else{
			Ctr = Ctr+2;
		%>
		<tr style="height: 22px !important">
			<td width="100%" colspan=6 align=center style="color:red;text-align:center;"><message:message code="sorryNoRecordsFound" /></td>
		</tr>
	<%}%>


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
     	<message:message code="displayingRecords" /> <%=displayMessage%> <message:message code="to" /> <%=dispMsgTot%> <message:message code="of" /> <%=rowsCount%>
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


