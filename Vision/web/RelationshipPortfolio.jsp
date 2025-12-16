<%@page import="com.vision.vb.ReportStgVb"%>
<%@page import="com.vision.vb.RelationshipPortfolioVb"%>
<%@page import="com.vision.vb.AccountOfficersVb"%>
<%@page import="com.vision.util.ValidationUtil"%>
<%@include file="taglib_includes.jsp" %>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<script type="text/javascript" src="js/StringUtils.js"></script>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<%	/* JSP Variables Initialisation */
  	String actionType = "Clear";
	ArrayList<AlphaSubTabVb> branchManagers = null;
	ArrayList<AccountOfficersVb> accountOfficerAC = null;
	ArrayList<RelationshipPortfolioVb> customersAC = null;
	ArrayList<ReportStgVb> accountDetailsAC = null;
	String stackColum3dAC = null;
	ArrayList columnHeadersAC = null;
	ArrayList<ReportStgVb> tranActivityAC = null;
	String pie3dAC = null;
	ArrayList<RelationshipPortfolioVb> otherDetailsAC = null;
	RelationshipPortfolioVb relationshipPortfolioVb = new RelationshipPortfolioVb();
	ExceptionCode exceptionCode = null;
	String currentYear = "";
	String currentMonth = "";
	HttpSession httpses = request.getSession();
	 if(httpses.getAttribute("pageLoadValues") != null){
		List list = (ArrayList)httpses.getAttribute("pageLoadValues");
		if (list != null && list.size()>0){
			accountOfficerAC = (ArrayList) list.get(0);
			currentYear = (String) list.get(1);
			currentMonth = (String) list.get(2);
			if(accountOfficerAC.get(0).getAccountOfficer()!=""){
				AccountOfficersVb accountOfficersVb = new AccountOfficersVb();
				accountOfficersVb.setAccountOfficer("");
				accountOfficersVb.setAoName("");
				accountOfficersVb.setAoAttribute2("");
				accountOfficerAC.add(0, accountOfficersVb);
			}
			branchManagers = (ArrayList) list.get(3);
			customersAC = (ArrayList) list.get(4);
			accountDetailsAC = (ArrayList) list.get(5);
			stackColum3dAC = (String) list.get(6);
			columnHeadersAC = (ArrayList) list.get(7);
			tranActivityAC = (ArrayList) list.get(8);
			pie3dAC = (String) list.get(9);
			otherDetailsAC = (ArrayList) list.get(10);			
		}		
	}
	if(request.getAttribute("ExceptionCode") != null){
		List list = (ArrayList)request.getAttribute("ExceptionCode");
		if (list != null && list.size()>0){
			relationshipPortfolioVb = (RelationshipPortfolioVb)list.get(0);
			
			List list1 = (ArrayList)list.get(1);
			
			customersAC = (ArrayList) list1.get(0);
			accountDetailsAC = (ArrayList) list1.get(1);
			stackColum3dAC = (String) list1.get(2);
			columnHeadersAC = (ArrayList) list1.get(3);
			tranActivityAC = (ArrayList) list1.get(4);
			pie3dAC = (String) list1.get(5);
			otherDetailsAC = (ArrayList) list1.get(6);
		}
	}
	if(request.getAttribute("CustomerIdExceptionCode") != null){
		List list = (ArrayList)request.getAttribute("CustomerIdExceptionCode");
		if (list != null && list.size()>0){
			relationshipPortfolioVb = (RelationshipPortfolioVb)list.get(0);
			
			List list1 = (ArrayList)list.get(1);
			
			accountDetailsAC = (ArrayList) list1.get(0);
			stackColum3dAC = (String) list1.get(1);
			columnHeadersAC = (ArrayList) list1.get(2);
			tranActivityAC = (ArrayList) list1.get(3);
			pie3dAC = (String) list1.get(4);
			otherDetailsAC = (ArrayList) list1.get(5);
		}
	}
	String pie3dDataForProduct ="";
	if(request.getAttribute("PieCharExceptionCode") != null){
		pie3dDataForProduct = (String)request.getAttribute("PieCharExceptionCode");
	}
	ArrayList<AccountOfficersVb> accountOfficerACTemp = new ArrayList();
	String alphaSubTab = relationshipPortfolioVb.getDivisionalHead();
	AlphaSubTabVb alphaSubTabVb1  = branchManagers.get(0);
	if("-1".equalsIgnoreCase(alphaSubTab))
		alphaSubTab = alphaSubTabVb1.getAlphaSubTab();
	for(AccountOfficersVb accountOffVb: accountOfficerAC){
		if("".equalsIgnoreCase(accountOffVb.getAoAttribute2()) || accountOffVb.getAoAttribute2().indexOf(alphaSubTab)>-1){
			accountOfficerACTemp.add(accountOffVb);
		}
	}
	accountOfficerAC = accountOfficerACTemp;
	%>
<script type="text/javascript" src="FusionCharts/FusionCharts.js"></script>
<script>
isNoOpsProfile = true;
$(document).ready(function() {
	var tabs = new Ext.TabPanel({
        renderTo: 'tabs1',
        width:'100%',
        tabWidth: "500",
        height:"330",
        autoWidth:true,
        activeTab: 0,
        margin:'0 0 0 0',
        items:[
            {contentEl:'accountDetails', title: 'Account Details',id:'tab1'},
            {contentEl:'opportunityDetails', title: 'Opportunity Details',id:'tab2'},
        ]
    });
});
function addControlsAccountDetails(intIndex, formatType){
    var strInnerHtml = "";
	var tableObj = document.getElementById("gridtableAccountDetails");
	var e1 = document.createElement('tr');
    var td1 = document.createElement('td');
    var td2 = document.createElement('td');
    var td3 = document.createElement('td');
    var td4 = document.createElement('td');
    var td5 = document.createElement('td');
    e1.id = "tr"+intIndex;
    if(intIndex % 2==0)
		e1.className  = 'row1';
    else
    	e1.className  = 'row2';
	
    td1.align='left';
    td2.align='left';
    td3.align='center';
    td4.align='right';
    td5.align='right';

    td1.innerHTML= "<label type=text style='width: 50px;color:#000;' name='txtProductName" + intIndex + "' id='txtProductName" + intIndex + "'/>";
    td2.innerHTML= "<label type=text style='width: 50px;color:#000;' name='txtAccountName" + intIndex + "' id='txtAccountName" + intIndex + "'/>";
    td3.innerHTML= "<label type=text style='width: 50px;color:#000;' name='txtCurrency" + intIndex + "' id='txtCurrency" + intIndex + "'/>";
    td4.innerHTML= "<label type=text style='width: 50px;color:#000;' name='txtEop" + intIndex + "' id='txtEop" + intIndex + "'/>";
    td5.innerHTML= "<label type=text style='width: 50px;color:#000;' name='txtPnl" + intIndex + "' id='txtPnl" + intIndex + "'/>";
	if(formatType == "Y"){
		td1.style.fontWeight =  "Bold";
		td2.style.fontWeight =  "Bold";
		td3.style.fontWeight =  "Bold";
		td4.style.fontWeight =  "Bold";
		td5.style.fontWeight =  "Bold";
	}
	    
    e1.appendChild(td1);
	e1.appendChild(td2);
	e1.appendChild(td3);
	e1.appendChild(td4);
	e1.appendChild(td5);
	tableObj.getElementsByTagName('tbody')[0].appendChild(e1);
 }
function addControlsOpportunityDetails(intIndex){
    var strInnerHtml = "";
	var tableObj = document.getElementById("gridtableOpportunityDetails");
	var e1 = document.createElement('tr');
    var td1 = document.createElement('td');
    var td2 = document.createElement('td');
    var td3 = document.createElement('td');
    var td4 = document.createElement('td');
    var td5 = document.createElement('td');
    if(intIndex % 2==0)
		e1.className  = 'row1';
    else
    	e1.className  = 'row2';
	
    td1.align='left';
    td2.align='left';
    td3.align='left';
    td4.align='right';
    td5.align='right';

    td1.innerHTML= "<label type=text style='width: 50px;color:#000;' name='txtProductName1" + intIndex + "' id='txtProductName1" + intIndex + "'/>";
    td2.innerHTML= "<label type=text style='width: 50px;color:#000;' name='txtDealDate" + intIndex + "' id='txtDealDate" + intIndex + "'/>";
    td3.innerHTML= "<label type=text style='width: 50px;color:#000;' name='txtCurrency1" + intIndex + "' id='txtCurrency1" + intIndex + "'/>";
    td4.innerHTML= "<label type=text style='width: 50px;color:#000;' name='txtPnl1" + intIndex + "' id='txtPnl1" + intIndex + "'/>";
    td5.innerHTML= "<label type=text style='width: 50px;color:#000;' name='txtEop1" + intIndex + "' id='txtEop1" + intIndex + "'/>";
    e1.appendChild(td1);
	e1.appendChild(td2);
	e1.appendChild(td3);
	e1.appendChild(td4);
	e1.appendChild(td5);
	tableObj.getElementsByTagName('tbody')[0].appendChild(e1);
}
function addControlsTransactionActivity(intIndex){
    var strInnerHtml = "";
	var tableObj = document.getElementById("gridtableTransactionActivity");
	var e1 = document.createElement('tr');
    var td1 = document.createElement('td');
    var td2 = document.createElement('td');
    var td3 = document.createElement('td');
    var td4 = document.createElement('td');
    if(intIndex % 2==0)
		e1.className  = 'row1';
    else
    	e1.className  = 'row2';
	
    td1.align='left';
    td2.align='center';
    td3.align='center';
    td4.align='right';

    td1.innerHTML= "<label type=text style='width: 50px;color:#000;' name='txtAccountNumber" + intIndex + "' id='txtAccountNumber" + intIndex + "'/>";
    td2.innerHTML= "<label type=text style='width: 50px;color:#000;' name='txtDate" + intIndex + "' id='txtDate" + intIndex + "'/>";
    td3.innerHTML= "<label type=text style='width: 50px;color:#000;' name='txtCurrency2" + intIndex + "' id='txtCurrency2" + intIndex + "'/>";
    td4.innerHTML= "<label type=text style='width: 50px;color:#000;' name='txtAmount" + intIndex + "' id='txtAmount" + intIndex + "'/>";
    e1.appendChild(td1);
	e1.appendChild(td2);
	e1.appendChild(td3);
	e1.appendChild(td4);
	tableObj.getElementsByTagName('tbody')[0].appendChild(e1);
 }
var ajx_req1;
function fnClickOnCharts(chartValue){
	showProgressBar();
	var productLevel= chartValue.substring(0,chartValue.indexOf(","));
	var selectedYear = chartValue.substring(chartValue.indexOf("-")+1,chartValue.length);
	var month = chartValue.substring(chartValue.indexOf(",")+1,chartValue.indexOf("-"));
	var selectedMonth = "";
	if(month == "Jan")
		selectedMonth = "01";
	else if(month=="Feb")
		selectedMonth = "02";
	else if(month=="Mar")
		selectedMonth = "03";
	else if(month=="Apr")
		selectedMonth = "04";
	else if(month=="May")
		selectedMonth = "05";
	else if(month=="Jun")
		selectedMonth = "06";
	else if(month=="Jul")
		selectedMonth = "07";
	else if(month=="Aug")
		selectedMonth = "08";
	else if(month=="Sep")
		selectedMonth = "09";
	else if(month=="Oct")
		selectedMonth = "10";	
	else if(month=="Nov")
		selectedMonth = "11";	
	else if(month=="Dec")
		selectedMonth = "12";	
	document.getElementById("selectYear").value = selectedYear;
	document.getElementById("selectMonth").value = selectedMonth;
	document.getElementById("SeletedProduct").value = productLevel;
	var queryString = $("#frmRelationshipPortfolio").serialize();
	if(ajx_req1){
 	  	ajx_req1.abort();
    }
	fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'changeProductRSPortifolio.html?'+queryString,
	type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	async:false,
  	success: function(output) {
  		hideProgressBar();
		if(output!="" && output!="0"){
         	var el = document.createElement( 'div' );
            el.innerHTML = output;
            var out = $(el).find('#pieCharResult').html();
			pieChart.setXMLData(out);
			pieChart.render("divPieChart");
     	}
	}
	});	
}
function fnSelectMonth(clickMonth){
	for(var month=1; month<=12; month++){
		if(month<10) month = "0"+month;
		if(month == clickMonth){
			$('#td'+month).css('background-color','#339933');
		}else{
			//$('#td'+month).css('background-color','url("")');
			$('#td'+month).css('background-color','#0099FF');
		}
	}
	document.getElementById("selectMonth").value = clickMonth;
	document.getElementById("AccountOfficer").value = "Y";
	fnSubmitMonthForm("changeDivisionalHeadRSPortifolio.html","frmRelationshipPortfolio");	
}

function fnSubmitMonthForm(action, formId){
	disableKeyFields(false);
	var queryString='';
	queryString = $("#"+formId).serialize();
	if(ajx_req1){
		ajx_req1.abort();
	}
    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: action,
	 	 type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	 	 data:queryString,
	 	 beforeSend: function (){
		     showProgressBar();
	 	 },complete: function (){
	 		if($('#gridtableID_wrapper').length>0){
 	 			if(table){
 	 				if(table.length>0){
 	 					table.fnAdjustColumnSizing(false);
 	 					var t = setTimeout(function () { table.fnAdjustColumnSizing(false);}, 100);
 	 				}
 	 			}
 	 			if(buildScheduleDetailsDataT){
 	 				if(buildScheduleDetailsDataT.length>0){
 	 					buildScheduleDetailsDataT.fnAdjustColumnSizing(false);
 	 					var t = setTimeout(function () { buildScheduleDetailsDataT.fnAdjustColumnSizing(false);}, 100);
 	 				}
 	 			}
 	 		}
	 		if(!Ext.getCmp('west-panel').collapsed){
	 			Ext.getCmp('west-panel').toggleCollapse();
	 		}
	 		var w=$('#center').parent().width();
			var actW=w-40;
			var aw=(actW)/2;
			if(document.getElementById('divPieChart')){	
				$('#divPieChart').css('width',aw);
				loadCreatPi3d();
		 	}
		 	if(document.getElementById('divStackColumnChart')){	
				$('#divStackColumnChart').css('width',aw);
				loadCreatStackColumn3d();
		 	}
      		hideProgressBar();
		 },success: function(output) {
		 	 if(output!="" && output!="0"){
			 	 var el = document.createElement( 'div' );
	             el.innerHTML = output;
	             var out1 = $(el).find('#center').html();
	             var out2 = $(el).find('#footer').html();
	             var out3 = $(el).find('#getScript').html();
	   	      	 $('#getScript').html(out3);
	             document.getElementById('partfooter').style.display='block';
	   	      	 $('#center').html(out1);
	   	    	 testScript(); 
	   	      	 document.getElementById('north').style.display='block';
	   	      	 document.getElementById('partitle').style.display='block';
		      }
			} 
	  });
}
function fnSelectCurrentYear(clickedYear){
	$('#tdYear'+clickedYear).css('background-color','#339933');
	//$('#tdYear'+(parseInt(clickedYear)-1)).css('background-color','url("")');
	$('#tdYear'+(parseInt(clickedYear)-1)).css('background-color','#0099FF');
	document.getElementById("selectYear").value = clickedYear;	

	document.getElementById("AccountOfficer").value = "Y";
	fnSubmitMonthForm("changeDivisionalHeadRSPortifolio.html","frmRelationshipPortfolio");
}
function fnSelectPreviousYear(clickedYear){
	$('#tdYear'+clickedYear).css('background-color','#339933');
	//$('#tdYear'+(parseInt(clickedYear)+1)).css('background-color','url("")');
	$('#tdYear'+(parseInt(clickedYear)+1)).css('background-color','#0099FF');

	document.getElementById("selectYear").value = clickedYear;
	document.getElementById("AccountOfficer").value = "Y";
	fnSubmitMonthForm("changeDivisionalHeadRSPortifolio.html","frmRelationshipPortfolio");
}
function changeDivisionalHead(){
	document.getElementById("AccountOfficer").value = "N";
	document.getElementById("lstAccountOfficer").value = "";
	fnSubmitMonthForm("changeDivisionalHeadRSPortifolio.html","frmRelationshipPortfolio");
}
function changeRelationShipManager(){
	document.getElementById("AccountOfficer").value = "Y";
	fnSubmitMonthForm("changeDivisionalHeadRSPortifolio.html","frmRelationshipPortfolio");
}
function changeCustomer(){
	var customerName = $('#lstCutomerId option:selected').text();
	document.getElementById("customerName").value = customerName;
	fnSubmitMonthForm("changeCustomerRSPortifolio.html","frmRelationshipPortfolio");
}
</script>
<form  name="frmRelationshipPortfolio" id="frmRelationshipPortfolio">
<input type="hidden" id="popup" name="popup"/>
<input type="hidden" id="selectYear" name="selectYear" value="<%=ValidationUtil.isValid(relationshipPortfolioVb.getSelectYear())?relationshipPortfolioVb.getSelectYear():currentYear%>"/>
<input type="hidden" id="selectMonth" name="selectMonth" value="<%=ValidationUtil.isValid(relationshipPortfolioVb.getSelectMonth())?relationshipPortfolioVb.getSelectMonth():currentMonth%>"/>
<input type="hidden" id="SeletedProduct" name="SeletedProduct"/>
<input type="hidden" id="customerName" name="customerName"/>
<input type="hidden" id="AccountOfficer" name="AccountOfficer" value="N"/>
<input type="hidden" id="pie3dData" name="pie3dData" value="<%=pie3dAC%>"/>

<div id="pieCharResult" style="display: none;"><%=pie3dDataForProduct%></div>
<table border="0"  id="tableID"  width="100%" cellpadding="0" cellspacing="1">
	<tr>
		<td nowrap  width="10%"><img src="resources/themes/images/vision.png"></td>
		<td nowrap  width="10%" style="padding-left: 10px; padding-right: 10px;"><label style="font-size: 24px; font-weight: bold; color: #8DAACB; "><message:message code="customer"/> 360&ordm;</label></td>
		<td nowrap  width="5%" style="padding-left: 80px; padding-right: 10px;"><message:message code="divisionalHead"/></td>
		<td  width="35%">
	       <select class='chosen-select' name="divisionalHead" id="lstDivisionalHead" onchange="changeDivisionalHead()" style="width:200px;">
				<%if(branchManagers !=null && branchManagers.size()>0){ for (AlphaSubTabVb alphaSubTabVb: branchManagers){
					if (alphaSubTabVb.getAlphaSubTab().equalsIgnoreCase(relationshipPortfolioVb.getDivisionalHead())){%>
					<option Selected value = "<%=alphaSubTabVb.getAlphaSubTab()%>" >  <%=alphaSubTabVb.getDescription().trim()%></option>
				<%}else{%>
					<option value = "<%=alphaSubTabVb.getAlphaSubTab()%>" >  <%=alphaSubTabVb.getDescription().trim()%></option>
				<%}}}%>
				</select>
		</td>
		<td id="tdID" nowrap  width="5%" style="padding-left: 10px; padding-right: 10px;"><message:message code="relationshipManager"/></td>
		<td id="tdID"  width="35%">
				<select class='chosen-select' name="relationShipManager" id="lstAccountOfficer" onchange="changeRelationShipManager()" style="width:200px;">
				<% if(accountOfficerAC!=null && accountOfficerAC.size()>0){ for (AccountOfficersVb accountOfficersVb : accountOfficerAC){
				if (accountOfficersVb.getAccountOfficer().equalsIgnoreCase(relationshipPortfolioVb.getRelationShipManager())){%>
					<option Selected value = "<%=accountOfficersVb.getAccountOfficer()%>" >  <%=accountOfficersVb.getAoName().trim()%></option>
				<%}else{%>
					<option value = "<%=accountOfficersVb.getAccountOfficer()%>" >  <%=accountOfficersVb.getAoName().trim()%></option>
				<%}}}%>
				</select>
		</td>
	</tr>
</table>
<table border="0"  id="tableID"  width="100%" cellpadding="0" cellspacing="1">
	<tr>
		<td nowrap  width="5%" style="padding-left: 10px; padding-right: 10px;"><message:message code="customerId"/></td>
		<td  width="15%">
	       <select class='chosen-select' name="cutomerId" id="lstCutomerId" onchange="changeCustomer()" style="width:200px;">
				<% if(customersAC!=null && customersAC.size()>0){for (RelationshipPortfolioVb rsPortfolioVb: customersAC){
					if (rsPortfolioVb.getCutomerId().equalsIgnoreCase(relationshipPortfolioVb.getCutomerId())){%>
					<option Selected value = "<%=rsPortfolioVb.getCutomerId()%>" >  <%=rsPortfolioVb.getCustomerName().trim()%></option>
				<%}else{%>
					<option value = "<%=rsPortfolioVb.getCutomerId()%>" >  <%=rsPortfolioVb.getCustomerName().trim()%></option>
				<%}}}%>
				</select>
		</td>
		<td width="80%">
			<div style="padding: 10px 20px; background: #dddddd; width: 95%; border-radius: 25px;">
			<table width="100%">
				<tr>
					<td id="tdYear<%=Integer.parseInt(currentYear)-1%>" onclick="fnSelectPreviousYear('<%=Integer.parseInt(currentYear)-1 %>')" height="100%" style="text-align: center; border-radius: 5px; width: 70px; vertical-align:middle; height: 30px; background-color: #0099FF; cursor: pointer;"><label style="cursor: pointer;"><%=Integer.parseInt(currentYear)-1 %></label></td>
					<td id="tdYear<%=currentYear%>" height="100%" onclick="fnSelectCurrentYear('<%=currentYear%>')" style="text-align: center; border-radius: 5px; width: 70px; vertical-align:middle; height: 30px; background-color: #0099FF; cursor: pointer;"><label style="cursor: pointer;"><%=currentYear %></label></td>
					<td width="70px"/>
					<td width="70px"/>
					<td id="td01" onclick="fnSelectMonth('01')" height="100%" style="text-align: center; border-radius: 5px; width: 50px; vertical-align:middle; height: 30px; background-color: #0099FF; cursor: pointer;">
						<label style="cursor: pointer;"><message:message code="jan"/></label>
					</td>
					<td id="td02" onclick="fnSelectMonth('02')" height="100%" style="text-align: center; border-radius: 5px; width: 50px; vertical-align:middle; height: 30px; background-color: #0099FF; cursor: pointer;">
						<label style="cursor: pointer;"><message:message code="feb"/></label>
					</td>
					<td id="td03" onclick="fnSelectMonth('03')" height="100%" style="text-align: center; border-radius: 5px; width: 50px; vertical-align:middle; height: 30px; background-color: #0099FF; cursor: pointer;">
						<label style="cursor: pointer;"><message:message code="mar"/></label>
					</td>
					<td id="td04" onclick="fnSelectMonth('04')" height="100%" style="text-align: center; border-radius: 5px; width: 50px; vertical-align:middle; height: 30px; background-color: #0099FF; cursor: pointer;">
						<label style="cursor: pointer;"><message:message code="apr"/></label>
					</td>
					<td id="td05" onclick="fnSelectMonth('05')" height="100%" style="text-align: center; border-radius: 5px; width: 50px; vertical-align:middle; height: 30px; background-color: #0099FF; cursor: pointer;">
						<label style="cursor: pointer;"><message:message code="may"/></label>
					</td>
					<td id="td06" onclick="fnSelectMonth('06')" height="100%" style="text-align: center; border-radius: 5px; width: 50px; vertical-align:middle; height: 30px; background-color: #0099FF; cursor: pointer;">
						<label style="cursor: pointer;"><message:message code="jun"/></label>
					</td>
					<td id="td07" onclick="fnSelectMonth('07')" height="100%" style="text-align: center; border-radius: 5px; width: 50px; vertical-align:middle; height: 30px; background-color: #0099FF; cursor: pointer;">
						<label style="cursor: pointer;"><message:message code="jul"/></label>
					</td>
					<td id="td08" onclick="fnSelectMonth('08')" height="100%" style="text-align: center; border-radius: 5px; width: 50px; vertical-align:middle; height: 30px; background-color: #0099FF; cursor: pointer;">
						<label style="cursor: pointer;"><message:message code="aug"/></label>
					</td>
					<td id="td09" onclick="fnSelectMonth('09')" height="100%" style="text-align: center; border-radius: 5px; width: 50px; vertical-align:middle; height: 30px; background-color: #0099FF; cursor: pointer;">
						<label style="cursor: pointer;"><message:message code="sep"/></label>
					</td>
					<td id="td10" onclick="fnSelectMonth('10')" height="100%" style="text-align: center; border-radius: 5px; width: 50px; vertical-align:middle; height: 30px; background-color: #0099FF; cursor: pointer;">
						<label style="cursor: pointer;"><message:message code="oct"/></label>
					</td>
					<td id="td11" onclick="fnSelectMonth('11')" height="100%" style="text-align: center; border-radius: 5px; width: 50px; vertical-align:middle; height: 30px; background-color: #0099FF; cursor: pointer;">
						<label style="cursor: pointer;"><message:message code="nov"/></label>
					</td>
					<td id="td12" onclick="fnSelectMonth('12')" height="100%" style="text-align: center; border-radius: 5px; width: 50px; vertical-align:middle; height: 30px; background-color: #0099FF; cursor: pointer;">
						<label style="cursor: pointer;"><message:message code="dec"/></label>
					</td>
				</tr>
			</table>
			</div>
		</td>
	</tr>
</table>
<table style="width: 100%; padding-left: 10px; padding-right: 5px; padding-bottom: 5px; padding-top: 10px;">
	<tr style="width: 100%">
	<td style="width: 50%">
	<div id="tabs1" style="width: 785px !important; padding-right: 5px;">
		<div id="accountDetails" style="width: 100% !important; overflow: auto; height: 330px !important; color: red;" class="x-hide-display">
			<table class="display" id="gridtableAccountDetails" style="width: 100%;">
	            <thead>
	                <tr>
					<th style="width: 180px" class="ui-state-default" nowrap><message:message code="productName"/></th>
			        <th style="width: 100px" class="ui-state-default" nowrap><message:message code="accountNumber"/></th>
			        <th style="width: 50px" class="ui-state-default" nowrap><message:message code="currency"/></th>
			        <th style="width: 100px" class="ui-state-default" nowrap><message:message code="eop"/></th>
			        <th style="width: 100px" class="ui-state-default" nowrap>P&amp;L</th>  
	                </tr>
	            </thead>
				<tbody></tbody>
			</table>
			<script type="text/javascript">
				<%int idx =0 ;
					if(accountDetailsAC!=null && accountDetailsAC.size()>0){
					for(ReportStgVb reportStgVb: accountDetailsAC){%>
						<%if("S".equalsIgnoreCase(reportStgVb.getFormatType()) || "G".equalsIgnoreCase(reportStgVb.getFormatType())){%>
							addControlsAccountDetails('<%=idx%>', "Y");
						<%}else{%>
							addControlsAccountDetails('<%=idx%>', "N");
						<%}%>
						document.getElementById("txtProductName" + <%=idx%>).innerHTML = "<%=reportStgVb.getCaptionColumn2() !=null ? reportStgVb.getCaptionColumn2() : ""%>";
						document.getElementById("txtAccountName" + <%=idx%>).innerHTML = "<%=reportStgVb.getCaptionColumn3() !=null ? reportStgVb.getCaptionColumn3() : ""%>";
						document.getElementById("txtCurrency" + <%=idx%>).innerHTML = "<%=reportStgVb.getCaptionColumn4() !=null ? reportStgVb.getCaptionColumn4() : ""%>";
						document.getElementById("txtEop" + <%=idx%>).innerHTML = "<%=reportStgVb.getDataColumn1()%>";
						document.getElementById("txtPnl" + <%=idx%>).innerHTML = "<%=reportStgVb.getDataColumn2()%>";
						
				<%idx++;}}%>
			</script>
		</div>
		<div id="opportunityDetails" style="width: 100% !important; overflow: auto; height: 330px !important;" class="x-hide-display">
			<table class="display" id="gridtableOpportunityDetails" style="width: 100%;">
	            <thead>
	                <tr>
					<th style="width: 180px" class="ui-state-default" nowrap><message:message code="productName"/></th>
			        <th style="width: 80px" class="ui-state-default" nowrap><message:message code="dealDate"/></th>
			        <th style="width: 100px" class="ui-state-default" nowrap><message:message code="average"/></th>
			        <th style="width: 80px" class="ui-state-default" nowrap>P&amp;L</th>
			        <th style="width: 100px" class="ui-state-default" nowrap><message:message code="probability"/>(%)</th>  
	                </tr>
	            </thead>
				<tbody></tbody>
			</table>
			<script type="text/javascript">
				<%int index =0 ;
					if(otherDetailsAC!=null && otherDetailsAC.size()>0){
					for(RelationshipPortfolioVb rsPVb: otherDetailsAC){%>
						addControlsOpportunityDetails('<%=index%>');
						document.getElementById("txtProductName1" + <%=index%>).innerHTML = "<%=rsPVb.getProductDesc() !=null ? rsPVb.getProductDesc() : ""%>";
						document.getElementById("txtDealDate" + <%=index%>).innerHTML = "<%=rsPVb.getDealDate() !=null ? rsPVb.getDealDate() : ""%>";
						document.getElementById("txtCurrency1" + <%=index%>).innerHTML = "<%=rsPVb.getCurrency() !=null ? rsPVb.getCurrency() : ""%>";
						document.getElementById("txtPnl1" + <%=index%>).innerHTML = "<%=rsPVb.getPnl()%>";
						document.getElementById("txtEop1" + <%=index%>).innerHTML = "<%=rsPVb.getEop()%>";
						
				<%index++;}}else{
					for(int idx1 =1; idx1<14;idx1++){%>
					$('#gridtableOpportunityDetails > tbody').append('<tr id="<%=idx1%>" <%if(idx1%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>><td align="center">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td></tr>');
				<%}}%>
			</script>
		</div>
	</div>
	</td>
	<td style="width: 50%">
	<div style="height: 360px !important;  text-align: center; border: 1px solid #3399FF; overflow: auto; padding-left: 10px;">
		<div style="height: 30px; text-align: center; vertical-align: bottom; padding-top: 15px; font-weight: bold;">
			<message:message code="transactionActivity"/>
		</div>
		<table class="display" id="gridtableTransactionActivity" style="width: 98%;">
	            <thead>
	                <tr>
					<th style="width: 100px" class="ui-state-default" nowrap><message:message code="accountNumber"/></th>
			        <th style="width: 75px" class="ui-state-default" nowrap><message:message code="date"/></th>
			        <th style="width: 60px" class="ui-state-default" nowrap><message:message code="currency"/></th>
			        <th style="width: 100px" class="ui-state-default" nowrap><message:message code="amount"/></th>  
	                </tr>
	            </thead>
				<tbody></tbody>
		</table>
			<script type="text/javascript">
				<%int indx =0 ;
					if(tranActivityAC!=null && tranActivityAC.size()>0){
					for(ReportStgVb reportStgVb: tranActivityAC){%>
						addControlsTransactionActivity('<%=indx%>');
						document.getElementById("txtAccountNumber" + <%=indx%>).innerHTML = "<%=reportStgVb.getCaptionColumn1() !=null ? reportStgVb.getCaptionColumn1() : ""%>";
						document.getElementById("txtDate" + <%=indx%>).innerHTML = "<%=reportStgVb.getCaptionColumn2() !=null ? reportStgVb.getCaptionColumn2() : ""%>";
						document.getElementById("txtCurrency2" + <%=indx%>).innerHTML = "<%=reportStgVb.getCaptionColumn3() !=null ? reportStgVb.getCaptionColumn3() : ""%>";
						document.getElementById("txtAmount" + <%=indx%>).innerHTML = "<%=reportStgVb.getDataColumn1() !=null ? reportStgVb.getDataColumn1() : ""%>";
						
				<%indx++;}}%>
			</script>
		</div>
	</td>
	</tr>
</table>
<!-- <div style="width: 100%;"> -->
<div style="width: 100%;">
			<div id="divStackColumnChart" style="height: 300px !important; background-color:red;float:left;margin-left: 10px;margin-bottom: 10px; text-align: center;">
			</div>
			<div id="divPieChart" style="height: 300px !important; background-color:blue; float:left;margin-left: 10px;text-align: center;margin-bottom: 10px;">
			</div>
</div>

<!-- 
<table style="width: 100%; padding-left: 10px; padding-right: 5px; padding-bottom: 5px; padding-top: 10px;">
	<tr style="width: 100%;">
		<td style="width: 50%; text-align:center;">
			<div id="divStackColumnChart" style="height: 300px !important; width: 100%; text-align: center;">
			</div>
		</td>
		<td style="width: 50%; text-align: center;">
			<div id="divPieChart" style="height: 300px !important; width: 100%; text-align: center;">
			dsdfsdf
			</div>
		</td>
	</tr>
</table> -->
<!-- </div>
 --></form>
<script>


 
var selectedYear = "<%=ValidationUtil.isValid(relationshipPortfolioVb.getSelectYear())?relationshipPortfolioVb.getSelectYear():currentYear%>";
var selectedMonth = "<%=ValidationUtil.isValid(relationshipPortfolioVb.getSelectMonth())?relationshipPortfolioVb.getSelectMonth():currentMonth%>";
$('#td'+selectedMonth).css('background-color','#339933');
$('#tdYear'+selectedYear).css('background-color','#339933');
function disableKeyFields(value1){}
function loadCreatPi3d(){
	var w=$('#center').parent().width();
	var actW=w-40;
	var aw=(actW)/2;
	$('#divPieChart').css('width',aw);
	  var pi3dData = document.getElementById("pie3dData").value;
	 FusionCharts.setCurrentRenderer('javascript');
	 if( FusionCharts( "pieChart" ) )  FusionCharts( "pieChart" ).dispose();
	 var pieChart = new FusionCharts("FusionCharts/Pie3D.swf", "pieChart", aw+"px", "300px", "0","0");
	 pieChart.setXMLData(pi3dData);	
	 pieChart.render("divPieChart"); 
}
//loadCreatPi3d();
var stackColumndData = "<%=stackColum3dAC%>";
function loadCreatStackColumn3d(){
 	
	var w=$('#center').parent().width();
	var actW=w-40;
	var aw=(actW)/2;
	$('#divStackColumnChart').css('width',aw);
	 FusionCharts.setCurrentRenderer('javascript');
	if( FusionCharts( "stackColumnChart" ) )  FusionCharts( "stackColumnChart" ).dispose();
	var stackColumnChart = new FusionCharts("FusionCharts/StackedColumn3D.swf", "stackColumnChart", aw+"px", "300px", "0","0");
	stackColumnChart.setXMLData(stackColumndData);	
	stackColumnChart.render("divStackColumnChart");  
}
//loadCreatStackColumn3d();


hideProgressBar();


</script>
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
  <style type="text/css">
  #tab1 > .x-panel-bwrap > .x-panel-body{
  	height:330px !important;
  } 
  #tab2 > .x-panel-bwrap > .x-panel-body{
  	height:330px !important;
  }
  </style>