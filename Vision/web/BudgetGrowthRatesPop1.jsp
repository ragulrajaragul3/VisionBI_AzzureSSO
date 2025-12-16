<%@page import="com.vision.util.CommonUtils"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.wb.BudgetGrowthRatesWb"%>
<%@page import="com.vision.vb.BudgetGrowthRatesVb"%>
<%@page import="com.vision.vb.VisionUsersVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@ page errorPage="error.jsp" session="true"
	import="com.*, java.util.*, java.text.*"%>
<%@taglib uri="http://www.springframework.org/tags" prefix="message"%>
<script src="js/jquery-ui.js"></script>
<%
	/* JSP Variables Initialisation */
	String strResult = "";
	ArrayList arrListMain = null;
	long intMaker = 0;
	int intApproveEnabling = 0;
	int intRecCount = 0;
	int Ctr = 0;
	String strSeverity = "";
	int pageSize = 20;
	VisionUsersVb visionUsersVb = new VisionUsersVb();
	String strArrFlag[] = null;
	String strLastMove = "NEXT";
	int intDisplaySize = 20;
	int intPreviousCount = 0;
	int intNextCount = 0;
	BudgetGrowthRatesVb budgetGrowthRatesVb = null;
	ExceptionCode exceptionCode = null;
	if (session.getAttribute("userDetails") != null)
		visionUsersVb = (VisionUsersVb) session
				.getAttribute("userDetails");
	if (request.getAttribute("queryPopupList") != null) {
		arrListMain = (ArrayList) request
				.getAttribute("queryPopupList");
		intRecCount = arrListMain.size();
		budgetGrowthRatesVb = (BudgetGrowthRatesVb) arrListMain.get(0);
	}
	if (request.getAttribute("ExceptionCode") != null) {
		exceptionCode = (ExceptionCode) request
				.getAttribute("ExceptionCode");
		strResult = exceptionCode.getErrorMsg();
		strResult = strResult.replace("'", "");
		strResult = strResult.replace('"', ' ');
		strResult = strResult.replaceAll("  ", "");
		strResult = strResult.trim();
		if (exceptionCode.getErrorCode() == 1) {
			strSeverity = "S";
		} else {
			strSeverity = "F";
			if (strResult.indexOf("]; ORA-") > 0)
				strResult = strResult.substring(0,
						strResult.indexOf("]; ORA-"));
		}
		arrListMain = (ArrayList) exceptionCode.getOtherInfo();
		intRecCount = arrListMain.size();
		budgetGrowthRatesVb = (BudgetGrowthRatesVb) arrListMain.get(0);
		System.out.println("exceptionCode.getErrorMsg() : "
				+ exceptionCode.getErrorMsg());
	}
	long totalRows = budgetGrowthRatesVb.getTotalRows();
	intMaker = visionUsersVb.getVisionId();
	int index = (budgetGrowthRatesVb.getInternalStatus() == 0 ? 1 : budgetGrowthRatesVb
			.getInternalStatus());
	ResourceBundle rsb = CommonUtils.getResourceManger();
	String displayMessage = (((index - 1) * pageSize) + 1)
			+ "    "
			+ CommonUtils.getErrorMsg("to ", rsb)
			+ "    "
			+ ((index * pageSize) > budgetGrowthRatesVb.getTotalRows() ? budgetGrowthRatesVb
					.getTotalRows() : (index * pageSize)) + "    "
			+ CommonUtils.getErrorMsg("of ", rsb) + "    "
			+ budgetGrowthRatesVb.getTotalRows();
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
  		act="builkBudgetGrowthRatesApproval.html";
  	  else
  	   act="builkBudgetGrowthRatesReject.html";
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
	top.opener.document.frmBudgetGrowthRates.htxtshowpopup.value = "false";
}

function displayDetails(varYear, varDataSource, varCountry, varLeBook, varBaltype, varMgtline, varVisionOuc,varStat, highid){
	sessionStorage.setItem("CheckOperation",'NO');
	if(highid!='0'){
		$("table.display1 > tbody > tr").removeAttr('style');
		$("table.display1 > tbody > tr td a").css('color','#000');
	
	   	$("table.display1 > tbody > tr#"+highid+"").css('background-color','#29abe1');
	   	$("table.display1 > tbody > tr#"+highid+" a").css('color','#000');
	}
	document.frmBudgetGrowthRates.txtYear.disabled = false;
	document.frmBudgetGrowthRates.txtYear.value = varYear;
	document.frmBudgetGrowthRates.lstDataSource.disabled = false;
	document.frmBudgetGrowthRates.lstDataSource.value = varDataSource;
	document.frmBudgetGrowthRates.txtCountry.disabled = false;
	document.frmBudgetGrowthRates.txtCountry.value = varCountry;
	document.frmBudgetGrowthRates.txtLeBook.disabled = false;
	document.frmBudgetGrowthRates.txtLeBook.value = varLeBook;
	document.frmBudgetGrowthRates.txtBaltype.disabled = false;
	document.frmBudgetGrowthRates.txtBaltype.value = varBaltype;
	document.frmBudgetGrowthRates.txtMgtline.disabled = false;
	document.frmBudgetGrowthRates.txtMgtline.value = varMgtline;
	document.frmBudgetGrowthRates.txtVisionOuc.disabled = false;
	document.frmBudgetGrowthRates.txtVisionOuc.value = varVisionOuc; 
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
   	queryString=queryString+'currentPage='+start;
   	queryString=queryString+'&totalRows='+document.getElementById("txtTotalRows").value;
   	queryString=queryString+'&internalStatus='+start;
   	
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'queryPopupBudgetGrowthRates.html?'+queryString,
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
	<input type="hidden" name="currentPage" id="txtCurrentPage"
		value="<%=budgetGrowthRatesVb.getCurrentPage()%>" /> <input type="hidden"
		name="totalRows" id="txtTotalRows"
		value="<%=budgetGrowthRatesVb.getTotalRows()%>" /> <input type="hidden"
		name="internalStatus" id="txtInternalStatus"
		value="<%=budgetGrowthRatesVb.getInternalStatus()%>" /> <input type="hidden"
		name="txtRecodCount" value="<%=intRecCount%>" />
	<!-- Query Based on main page fields -->
<input type="hidden" name="dataSource" id="lstDataSource" value="<%=budgetGrowthRatesVb.getDataSource()%>"/>
<input type="hidden" name="recordIndicator" id="lstRecordIndicator" value="<%=budgetGrowthRatesVb.getRecordIndicator()%>"/>
<input type="hidden" name="status" id="lstStatus" value="<%=budgetGrowthRatesVb.getBudgetRateStatus()%>"/>
<input type="hidden" name="year" id="txtYear" value="<%=budgetGrowthRatesVb.getYear()%>"/>
<input type="hidden" name="country" id="txtCountry" value="<%=budgetGrowthRatesVb.getCountry()%>"/>
<input type="hidden" name="leBook" id="imgLeBook" value="<%=budgetGrowthRatesVb.getLeBook()%>"/>
<input type="hidden" name="balType" id="txtBaltype" value="<%=budgetGrowthRatesVb.getBalType()%>"/>
<input type="hidden" name="mgtLine" id="txtMgtline" value="<%=budgetGrowthRatesVb.getMgtLine()%>"/>
<input type="hidden" name="mrlLine" id ="txtMrlLine" value="<%=budgetGrowthRatesVb.getMrlLine()%>" />
<input type="hidden" name="visionOuc" id="txtVisionOuc" value="<%=budgetGrowthRatesVb.getVisionOuc()%>"/>
<input type="hidden" name="visionSbu" id="lstVisionSBU" value="<%=budgetGrowthRatesVb.getVisionSbu()%>"/>
<input type="hidden" name="accountOfficer" id="txtAccountOfficer" value="<%=budgetGrowthRatesVb.getAccountOfficer()%>"/>
<input type="hidden" name="product" id="txtProduct" value="<%=budgetGrowthRatesVb.getProduct()%>"/>
<input type="hidden" name="pydecbal" id="txtPYDecBal" value="<%=budgetGrowthRatesVb.getPyDecBal()%>"/>
<input type="hidden" name="visionOucDesc" id="txtVisionOUCDescription" value="<%=budgetGrowthRatesVb.getVisionOucDesc()%>"/>
<input type="hidden" name="accountOfficerDesc" value="<%=budgetGrowthRatesVb.getAccountOfficerDesc()%>"/>
<input type="hidden" name="mrlLineDesc" id="txtMgtLineDesc" value="<%=budgetGrowthRatesVb.getMrlLineDesc()%>"/>
<input type="hidden" name="currency" id="txtCurrency" value="<%=budgetGrowthRatesVb.getCurrency()%>"/>
<input type="hidden" name="productDesc" id="txtProductDesc" value="<%=budgetGrowthRatesVb.getProductDesc()%>"/>
<input type="hidden" name="name" id="txtAccountOfficerName" value="<%=budgetGrowthRatesVb.getName()%>"/>
<input type="hidden" name="pillars3" value="<%=budgetGrowthRatesVb.getpillars3()%>"/>
<input type="hidden" name="growthRate01" value="<%=budgetGrowthRatesVb.getGrowthRate01()%>"/>
<input type="hidden" name="growthRate02" value="<%=budgetGrowthRatesVb.getGrowthRate02()%>"/>
<input type="hidden" name="growthRate03" value="<%=budgetGrowthRatesVb.getGrowthRate03()%>"/>
<input type="hidden" name="growthRate04" value="<%=budgetGrowthRatesVb.getGrowthRate04()%>"/>
<input type="hidden" name="growthRate05" value="<%=budgetGrowthRatesVb.getGrowthRate05()%>"/>
<input type="hidden" name="growthRate06" value="<%=budgetGrowthRatesVb.getGrowthRate06()%>"/>
<input type="hidden" name="growthRate07" value="<%=budgetGrowthRatesVb.getGrowthRate07()%>"/>
<input type="hidden" name="growthRate08" value="<%=budgetGrowthRatesVb.getGrowthRate08()%>"/>
<input type="hidden" name="growthRate09" value="<%=budgetGrowthRatesVb.getGrowthRate09()%>"/>
<input type="hidden" name="growthRate10" value="<%=budgetGrowthRatesVb.getGrowthRate10()%>"/>
<input type="hidden" name="growthRate11" value="<%=budgetGrowthRatesVb.getGrowthRate11()%>"/>
<input type="hidden" name="growthRate12" value="<%=budgetGrowthRatesVb.getGrowthRate12()%>"/>
<input type="hidden" name="profitRate01" value="<%=budgetGrowthRatesVb.getProfitRate01()%>"/>
<input type="hidden" name="profitRate02" value="<%=budgetGrowthRatesVb.getProfitRate02()%>"/>
<input type="hidden" name="profitRate03" value="<%=budgetGrowthRatesVb.getProfitRate03()%>"/>
<input type="hidden" name="profitRate04" value="<%=budgetGrowthRatesVb.getProfitRate04()%>"/>
<input type="hidden" name="profitRate05" value="<%=budgetGrowthRatesVb.getProfitRate05()%>"/>
<input type="hidden" name="profitRate06" value="<%=budgetGrowthRatesVb.getProfitRate06()%>"/>
<input type="hidden" name="profitRate07" value="<%=budgetGrowthRatesVb.getProfitRate07()%>"/>
<input type="hidden" name="profitRate08" value="<%=budgetGrowthRatesVb.getProfitRate08()%>"/>
<input type="hidden" name="profitRate09" value="<%=budgetGrowthRatesVb.getProfitRate09()%>"/>
<input type="hidden" name="profitRate10" value="<%=budgetGrowthRatesVb.getProfitRate10()%>"/>
<input type="hidden" name="profitRate11" value="<%=budgetGrowthRatesVb.getProfitRate11()%>"/>
<input type="hidden" name="profitRate12" value="<%=budgetGrowthRatesVb.getProfitRate12()%>"/>
<input type="hidden" name="fixedAmount01" value="<%=budgetGrowthRatesVb.getFixedAmount01()%>"/>
<input type="hidden" name="fixedAmount02" value="<%=budgetGrowthRatesVb.getFixedAmount02()%>"/>
<input type="hidden" name="fixedAmount03" value="<%=budgetGrowthRatesVb.getFixedAmount03()%>"/>
<input type="hidden" name="fixedAmount04" value="<%=budgetGrowthRatesVb.getFixedAmount04()%>"/>
<input type="hidden" name="fixedAmount05" value="<%=budgetGrowthRatesVb.getFixedAmount05()%>"/>
<input type="hidden" name="fixedAmount06" value="<%=budgetGrowthRatesVb.getFixedAmount06()%>"/>
<input type="hidden" name="fixedAmount07" value="<%=budgetGrowthRatesVb.getFixedAmount07()%>"/>
<input type="hidden" name="fixedAmount08" value="<%=budgetGrowthRatesVb.getFixedAmount08()%>"/>
<input type="hidden" name="fixedAmount09" value="<%=budgetGrowthRatesVb.getFixedAmount09()%>"/>
<input type="hidden" name="fixedAmount10" value="<%=budgetGrowthRatesVb.getFixedAmount10()%>"/>
<input type="hidden" name="fixedAmount11" value="<%=budgetGrowthRatesVb.getFixedAmount11()%>"/>
<input type="hidden" name="fixedAmount12" value="<%=budgetGrowthRatesVb.getFixedAmount12()%>"/>

<div class="wowwindow-controlbar">
	<div class="close" title="<message:message code="clickToClose"/>"
		style="cursor: pointer; margin-top: 5px;" onClick="lightclose();"></div>
	<div class="minimize"
		title="<message:message code="clickToMinimize"/>"
		style="margin-top: 5px; cursor: pointer;" id="show_hide"></div>
	<div class="wowwindow-title">
		<message:message code="budgetGrowthRatesQuery" />
	</div>
</div>
<div class="slidingDiv" style="display: block;">

	<table class="display1" id="gridtableID">
		<thead>
			<tr>
				<th class="ui-state-default" nowrap>
					<input class=checkbox type="checkbox" name="chkAll" id="chkAll" onClick="javascript:fnSelectall('chkAll')"/></th>
				<th class="ui-state-default" nowrap>
					<message:message code="year"/></th>
		        <th class="ui-state-default" nowrap>
					<message:message code="dataSource"/></th>
				<th class="ui-state-default" nowrap>
					<message:message code="country"/></th>
		        <th class="ui-state-default" nowrap>
					<message:message code="leBook"/></th>				
		        <th class="ui-state-default" nowrap>
					<message:message code="balType"/></th>
		        <th class="ui-state-default" nowrap>
					<message:message code="mgtLine"/></th>
		        <th class="ui-state-default" nowrap>
					<message:message code="visionOUC"/></th>
		      	<th class="ui-state-default" nowrap>
					<message:message code="indicator"/></th>

			</tr>
		</thead>
		<tbody>

				<%
					if ((intRecCount == 2) && ("".equalsIgnoreCase(strSeverity))
							&& index == 1) {
				%>
				<%
					budgetGrowthRatesVb = (BudgetGrowthRatesVb) arrListMain.get(1);
				%>
			<script>
				sessionStorage.setItem("popup",'');
				displayDetails('<%=budgetGrowthRatesVb.getYear()%>','<%=budgetGrowthRatesVb.getDataSource()%>','<%=budgetGrowthRatesVb.getCountry()%>','<%=budgetGrowthRatesVb.getLeBook()%>','<%=budgetGrowthRatesVb.getBalType()%>','<%=budgetGrowthRatesVb.getMgtLine()%>','<%=budgetGrowthRatesVb.getVisionOuc()%>','<%=budgetGrowthRatesVb.getRecordIndicator()%>',0,0);
			</script>
				<%
					} else if (intRecCount > 1) {
						for (Ctr = 1; Ctr < arrListMain.size(); Ctr++) {

							/*if (intDisplaySize != 0){
								// If the total record is > display range, then remove the Last record from the array List
								if (Ctr == intDisplaySize){
									break;
								}
							}*/
				%>
				<!-- All the Key to be Added Here -->
				<tr id='<%=Ctr %>n' <%if(Ctr%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>>
				<%budgetGrowthRatesVb = (BudgetGrowthRatesVb) arrListMain.get(Ctr);%>
		<td align="center" id="ch">
			<input onClick="fnEachselectall('<%=Ctr %>n')" class="checkbox" type="checkbox" name="chk<%=Ctr%>" id="chk<%=Ctr%>" <%if (budgetGrowthRatesVb.getRecordIndicator() == 0) {%> disabled="true" <%}%>>
		</td>
		<td>
			<a id="aID" title="<%=((budgetGrowthRatesVb.getYear().length()>=23)?budgetGrowthRatesVb.getYear():"")%>" href="javascript:displayDetails('<%=budgetGrowthRatesVb.getYear()%>','<%=budgetGrowthRatesVb.getDataSource()%>','<%=budgetGrowthRatesVb.getCountry()%>','<%=budgetGrowthRatesVb.getLeBook()%>','<%=budgetGrowthRatesVb.getBalType()%>','<%=budgetGrowthRatesVb.getMgtLine()%>','<%=budgetGrowthRatesVb.getVisionOuc()%>','<%=budgetGrowthRatesVb.getRecordIndicator()%>','<%=Ctr %>n');">
			<%=((budgetGrowthRatesVb.getYear().length()>23)?budgetGrowthRatesVb.getYear().substring(0, 23)+"..":budgetGrowthRatesVb.getYear())%></a>
		</td>
		<td>
			<a id="aID" title="<%=((budgetGrowthRatesVb.getDataSource().length()>=23)?budgetGrowthRatesVb.getDataSource():"")%>" href="javascript:displayDetails('<%=budgetGrowthRatesVb.getYear()%>','<%=budgetGrowthRatesVb.getDataSource()%>','<%=budgetGrowthRatesVb.getCountry()%>','<%=budgetGrowthRatesVb.getLeBook()%>','<%=budgetGrowthRatesVb.getBalType()%>','<%=budgetGrowthRatesVb.getMgtLine()%>','<%=budgetGrowthRatesVb.getVisionOuc()%>','<%=budgetGrowthRatesVb.getRecordIndicator()%>','<%=Ctr %>n');">
			<%=((budgetGrowthRatesVb.getDataSource().length()>23)?budgetGrowthRatesVb.getDataSource().substring(0, 23)+"..":budgetGrowthRatesVb.getDataSource())%></a>
		</td>
		<td id="t">
			<a id="aID" title="<%=((budgetGrowthRatesVb.getCountry().length()>=23)?budgetGrowthRatesVb.getCountry():"")%>" href="javascript:displayDetails('<%=budgetGrowthRatesVb.getYear()%>','<%=budgetGrowthRatesVb.getDataSource()%>','<%=budgetGrowthRatesVb.getCountry()%>','<%=budgetGrowthRatesVb.getLeBook()%>','<%=budgetGrowthRatesVb.getBalType()%>','<%=budgetGrowthRatesVb.getMgtLine()%>','<%=budgetGrowthRatesVb.getVisionOuc()%>','<%=budgetGrowthRatesVb.getRecordIndicator()%>','<%=Ctr %>n');">
			<%=((budgetGrowthRatesVb.getCountry().length()>23)?budgetGrowthRatesVb.getCountry().substring(0, 23)+"..":budgetGrowthRatesVb.getCountry())%></a>
		</td>
		<td>
			<a id="aID" title="<%=((budgetGrowthRatesVb.getLeBook().length()>=23)?budgetGrowthRatesVb.getLeBook():"")%>" href="javascript:displayDetails('<%=budgetGrowthRatesVb.getYear()%>','<%=budgetGrowthRatesVb.getDataSource()%>','<%=budgetGrowthRatesVb.getCountry()%>','<%=budgetGrowthRatesVb.getLeBook()%>','<%=budgetGrowthRatesVb.getBalType()%>','<%=budgetGrowthRatesVb.getMgtLine()%>','<%=budgetGrowthRatesVb.getVisionOuc()%>','<%=budgetGrowthRatesVb.getRecordIndicator()%>','<%=Ctr %>n');">
			<%=((budgetGrowthRatesVb.getLeBook().length()>23)?budgetGrowthRatesVb.getLeBook().substring(0, 23)+"..":budgetGrowthRatesVb.getLeBook())%></a>
		</td>
		<td>
			<a id="aID" title="<%=(budgetGrowthRatesVb.getBalType())%>" href="javascript:displayDetails(('<%=budgetGrowthRatesVb.getYear()%>','<%=budgetGrowthRatesVb.getDataSource()%>','<%=budgetGrowthRatesVb.getCountry()%>','<%=budgetGrowthRatesVb.getLeBook()%>','<%=budgetGrowthRatesVb.getBalType()%>','<%=budgetGrowthRatesVb.getMgtLine()%>','<%=budgetGrowthRatesVb.getVisionOuc()%>','<%=budgetGrowthRatesVb.getRecordIndicator()%>','<%=Ctr %>n');">
			<%=(budgetGrowthRatesVb.getBalType())%></a>
		</td>
		<td>
			<a id="aID" title="<%=((budgetGrowthRatesVb.getMgtLine().length()>=23)?budgetGrowthRatesVb.getMgtLine():"")%>" href="javascript:displayDetails('<%=budgetGrowthRatesVb.getYear()%>','<%=budgetGrowthRatesVb.getDataSource()%>','<%=budgetGrowthRatesVb.getCountry()%>','<%=budgetGrowthRatesVb.getLeBook()%>','<%=budgetGrowthRatesVb.getBalType()%>','<%=budgetGrowthRatesVb.getMgtLine()%>','<%=budgetGrowthRatesVb.getVisionOuc()%>','<%=budgetGrowthRatesVb.getRecordIndicator()%>','<%=Ctr %>n');">
			<%=((budgetGrowthRatesVb.getMgtLine().length()>23)?budgetGrowthRatesVb.getMgtLine().substring(0, 23)+"..":budgetGrowthRatesVb.getMgtLine())%></a>
		</td>
		<td>
			<a id="aID" title="<%=((budgetGrowthRatesVb.getVisionOuc().length()>=23)?budgetGrowthRatesVb.getVisionOuc():"")%>" href="javascript:displayDetails('<%=budgetGrowthRatesVb.getYear()%>','<%=budgetGrowthRatesVb.getDataSource()%>','<%=budgetGrowthRatesVb.getCountry()%>','<%=budgetGrowthRatesVb.getLeBook()%>','<%=budgetGrowthRatesVb.getBalType()%>','<%=budgetGrowthRatesVb.getMgtLine()%>','<%=budgetGrowthRatesVb.getVisionOuc()%>','<%=budgetGrowthRatesVb.getRecordIndicator()%>','<%=Ctr %>n');">
			<%=((budgetGrowthRatesVb.getVisionOuc().length()>23)?budgetGrowthRatesVb.getVisionOuc().substring(0, 23)+"..":budgetGrowthRatesVb.getVisionOuc())%></a>
		</td>		
		<td id="t">
			<%if (budgetGrowthRatesVb.getRecordIndicator() == 0){%>
			<a  id="aID" href="javascript:displayDetails('<%=budgetGrowthRatesVb.getYear()%>','<%=budgetGrowthRatesVb.getDataSource()%>','<%=budgetGrowthRatesVb.getCountry()%>','<%=budgetGrowthRatesVb.getLeBook()%>','<%=budgetGrowthRatesVb.getBalType()%>','<%=budgetGrowthRatesVb.getMgtLine()%>','<%=budgetGrowthRatesVb.getVisionOuc()%>','<%=budgetGrowthRatesVb.getRecordIndicator()%>','<%=Ctr %>n');">Approved</a>
			<%}else if (budgetGrowthRatesVb.getRecordIndicator() == 2){intApproveEnabling = 1;%>
			<a id="aID" href="javascript:displayDetails('<%=budgetGrowthRatesVb.getYear()%>','<%=budgetGrowthRatesVb.getDataSource()%>','<%=budgetGrowthRatesVb.getCountry()%>','<%=budgetGrowthRatesVb.getLeBook()%>','<%=budgetGrowthRatesVb.getBalType()%>','<%=budgetGrowthRatesVb.getMgtLine()%>','<%=budgetGrowthRatesVb.getVisionOuc()%>','<%=budgetGrowthRatesVb.getRecordIndicator()%>','<%=Ctr %>n');">Add Pending</a>
			<script> document.getElementById("chk" + "<%=Ctr%>").disabled = false </script>
			<%}else if (budgetGrowthRatesVb.getRecordIndicator() == 1 ){intApproveEnabling = 1;%>
			<a id="aID" href="javascript:displayDetails('<%=budgetGrowthRatesVb.getYear()%>','<%=budgetGrowthRatesVb.getDataSource()%>','<%=budgetGrowthRatesVb.getCountry()%>','<%=budgetGrowthRatesVb.getLeBook()%>','<%=budgetGrowthRatesVb.getBalType()%>','<%=budgetGrowthRatesVb.getMgtLine()%>','<%=budgetGrowthRatesVb.getVisionOuc()%>','<%=budgetGrowthRatesVb.getRecordIndicator()%>','<%=Ctr %>n');">Modify Pending</a>
			<script> document.getElementById("chk" + "<%=Ctr%>").disabled = false </script>
			<%}else if (budgetGrowthRatesVb.getRecordIndicator() == 3 ){intApproveEnabling = 1;%>
			<a id="aID" href="javascript:displayDetails('<%=budgetGrowthRatesVb.getYear()%>','<%=budgetGrowthRatesVb.getDataSource()%>','<%=budgetGrowthRatesVb.getCountry()%>','<%=budgetGrowthRatesVb.getLeBook()%>','<%=budgetGrowthRatesVb.getBalType()%>','<%=budgetGrowthRatesVb.getMgtLine()%>','<%=budgetGrowthRatesVb.getVisionOuc()%>','<%=budgetGrowthRatesVb.getRecordIndicator()%>','<%=Ctr %>n');">Delete Pending</a>
			<script> document.getElementById("chk" + "<%=Ctr%>").disabled = false </script>
			<%}%>
			<input type="hidden" name="txtYear<%=Ctr%>" value="<%=budgetGrowthRatesVb.getYear()%>"/>
			<input type="hidden" name="lstDataSource<%=Ctr%>" value="<%=budgetGrowthRatesVb.getDataSource()%>"/>
			<input type="hidden" name="txtCountry<%=Ctr%>" value="<%=budgetGrowthRatesVb.getCountry()%>">
			<input type="hidden" name="txtLeBook<%=Ctr%>" value="<%=budgetGrowthRatesVb.getLeBook()%>">
			<input type="hidden" name="txtBaltype<%=Ctr%>" value="<%=budgetGrowthRatesVb.getBalType()%>"/>
			<input type="hidden" name="txtMgtline<%=Ctr%>" value="<%=budgetGrowthRatesVb.getMgtLine()%>"/>
			<input type="hidden" name="txtVisionOuc<%=Ctr%>" value="<%=budgetGrowthRatesVb.getVisionOuc()%>"/>
			<input type="hidden" name="htxtRecordIndicator<%=Ctr%>" value="<%=budgetGrowthRatesVb.getRecordIndicator()%>">
			<input type="hidden" name="txtMrlLine<%=Ctr%>" value="<%=budgetGrowthRatesVb.getMrlLine()%>"/>
			<input type="hidden" name="htxtmaker<%=Ctr%>" id="htxtmaker<%=Ctr%>" value="<%=budgetGrowthRatesVb.getMaker()%>">		
		</td>
					<%
						}
					%>
				</tr>
				<%
					} else {
						Ctr = Ctr + 2;
				%>
				<tr style="height: 22px !important">
					<td width="100%" colspan=9 align=center
						style="color: red; text-align: center;"><message:message
							code="sorryNoRecordsFound" /></td>
				</tr>
				<%
					}
				%>

				<!-- For Grid -->
				<%
					if (intRecCount < 21) {
						//Ctr = Ctr+2;
						for (; Ctr <= intDisplaySize; Ctr++) {
				%>
				<tr <%if (Ctr % 2 == 0) {%> class="row2" <%} else {%> class="row1" <%}%>>
					<td id="ch">&nbsp;</td>
					<td id="t">&nbsp;</td>
					<td id="t">&nbsp;</td>
					<td id="t">&nbsp;</td>
					<td id="t">&nbsp;</td>
					<td id="t">&nbsp;</td>
					<td id="t">&nbsp;</td>
					<td id="t">&nbsp;</td>
					<td id="t">&nbsp;</td>
				</tr>
				<%
					}
					}
				%>


			</tbody>
		</table>




		<%
			if (intRecCount > 1) {
		%>
		<hr style="color: #2A3672;">
		<table border="0" width="100%" cellspacing=0
			style="font-family: Arial; font-weight: bold; font-size: 12px;">
			<tr class="row1">
				<td width="90%"
					style="padding-left: 10px; visibility: visible; color: #000;">
					<message:message code="displayingRecords" /> <%=displayMessage%>
				</td>
				<%
					if (index > 1) {
				%>
				<td width="100" class="rgt"
					style="visibility: visible; cursor: pointer;"><img
					id="imgprevious" onclick="navPage(-1)" src="images/prev_on.gif"
					title="<message:message code="clickToMovePrevious" />"
					style="cursor: hand;"></td>
				<%
					} else {
				%>
				<td width="100" class="rgt" style="visibility: visible;"><img
					id="imgprevious" onclick="" src="images/prev_off.gif" title="">
				</td>
				<%
					}
						if ((index * pageSize) < totalRows) {
				%>
				<td width="100" class="left"
					style="visibility: visible; cursor: pointer;"><img
					id="imgprevious" onclick="navPage(1);" src="images/next_on.gif"
					title="<message:message code="clickToMoveNext" />"
					style="cursor: hand;"></td>
				<%
					} else {
				%>
				<td width="100" class="left" style="visibility: visible;"><img
					id="imgprevious" onclick="" src="images/next_off.gif" title="">
				</td>
				<%
					}
						if (intRecCount > intDisplaySize)
							intRecCount = intDisplaySize;
				%>
			</tr>
		</table>
		<%
			}
			if (strResult.trim().length() > 0) {
				if ("F".equalsIgnoreCase(strSeverity)) {
		%>
		<script>
		if(sessionStorage.getItem("CheckOperation")=='Yes'){
			$.msgBox({
				title:"<message:message code='error' javaScriptEscape='true' />",
			    content:"<%=strResult%>",
			    type:"error"
			});
		}
		</script>
		<%
			} else if ("S".equalsIgnoreCase(strSeverity)) {
		%>
		<script>
		if(sessionStorage.getItem("CheckOperation")=='Yes'){
			$.msgBox({
			    title:"<message:message code='success' javaScriptEscape='true' />",
			    content:"<%=strResult%>"
						});
			}
		</script>
		<%
			}
			}
		%>
		<%
			if (intApproveEnabling == 1) {
		%>
			<style>
			.slidingDiv{
				padding-bottom:0px !important;
			}
			</style>
		<%@include file="buttonsbulk.jsp"%>
		<%
			} else if (intRecCount > 0) {
		%>
		<script>
			document.frm_winpopup.chkAll.disabled = true;
		</script>
		<%
			}
		%>
	</div>
</FORM>
