<%@page import="com.vision.vb.AccountsVb"%>
<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@include file="taglib_includes.jsp" %>
<%@include file="MagnifierFunction.jsp"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
 <%@page import="com.vision.util.Constants"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.wb.MenuWb"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.vb.DBPContractsExtrasVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<%	/* JSP Variables Initialisation */
	String strCategory        = "";
  	String actionType         = "Clear";
  	String strResult          = "";
  	String strSeverity        = "";
  	int Ctr                   = 0;
  	int Ctr2                  = 0;
  	int pageSize = 20;
  	HttpSession httpses       = request.getSession();
  	ArrayList<DBPContractsExtrasVb> dbpContractsExtrasList     = null;
  	String strMakerName       = "";
	String strVerifierName    = "";
	NumSubTabVb vObjNumTab   = null;
	DBPContractsExtrasVb dbpContractsExtrasVb = null;
	ExceptionCode exceptionCode = null;
 	ArrayList optionTypeAC = null;
 	ArrayList putCallIndAC = null;
 	ArrayList hedgeTrainingAC = null;
 	ArrayList portFolioTypeAC = null;
 	ArrayList tradeProductStatusAC = null;
 	ArrayList borrowerCategoryCodeAC = null;
 	ArrayList purposeOffAdvanceAC = null;
 	ArrayList typeOfAdvaneAC = null;
 	ArrayList natureOfAdvanceAC = null;
 	ArrayList guaranteeCoverCodeAC = null;
 	ArrayList performanceClassAC = null;
 	ArrayList contractAttribute1AC = null;
 	ArrayList contractAttribute2AC = null;
 	ArrayList contractAttribute3AC = null;
	ArrayList<AlphaSubTabVb> dbpStatusAC = null;
	AlphaSubTabVb vObjAlphaTab = null;
	int queryPopupLength = -1;
	if(httpses.getAttribute("DetailsExceptionCode")!=null){
		exceptionCode = (ExceptionCode)httpses.getAttribute("DetailsExceptionCode");
		dbpContractsExtrasVb = (DBPContractsExtrasVb)exceptionCode.getOtherInfo();
		actionType = exceptionCode.getActionType();
		List list = (ArrayList)exceptionCode.getRequest();
		List list1 = (ArrayList)exceptionCode.getResponse();
		if(list1 != null && list1.size()>0)
			dbpContractsExtrasVb = (DBPContractsExtrasVb)list1.get(0);
		else
			dbpContractsExtrasVb = new DBPContractsExtrasVb();
		if (list != null && list.size()>0){
			optionTypeAC = (ArrayList) list.get(0);
			putCallIndAC = (ArrayList) list.get(1);
			hedgeTrainingAC = (ArrayList) list.get(2);
			portFolioTypeAC = (ArrayList) list.get(3);
			tradeProductStatusAC = (ArrayList) list.get(4); 
			borrowerCategoryCodeAC = (ArrayList) list.get(5);
			purposeOffAdvanceAC = (ArrayList) list.get(6);
			typeOfAdvaneAC = (ArrayList) list.get(7);
			natureOfAdvanceAC = (ArrayList) list.get(8);
			guaranteeCoverCodeAC = (ArrayList) list.get(9);
			performanceClassAC = (ArrayList) list.get(10);
			contractAttribute1AC = (ArrayList) list.get(11);
			contractAttribute2AC = (ArrayList) list.get(12);
			contractAttribute3AC = (ArrayList) list.get(13);
			dbpStatusAC = (ArrayList) list.get(14);
			ExceptionCode expCode = (ExceptionCode) list.get(15);
			dbpContractsExtrasList =  (ArrayList)expCode.getResponse();
		}		
	}
%>
<script src="js/jquery-ui.js"></script>
<script>
$( "#lightcontentSelection" ).draggable({ handle: ".wowwindow-controlbar" });
screenVerificationReqd = '<%=dbpContractsExtrasVb.isVerificationRequired()%>';
actionType = '<%=actionType%>';
window.history.forward(-1);
var ajx_req1;
function createControls1(intVal){
    for(intIndex = 0; intIndex < intVal; intIndex++){
           addControls1(intIndex);
    }
}
function addControls1(intIndex, enableA){
    var strInnerHtml = "";
	var tableObj = document.getElementById("gridtableDetailsID");
	var e1 = document.createElement('tr');
    var td1 = document.createElement('td');
    var td2 = document.createElement('td');
    var td3 = document.createElement('td');
    var td4 = document.createElement('td');
    e1.id ="tr"+intIndex;
    if(intIndex % 2==0)
		e1.className  = 'row1';
    else
    	e1.className  = 'row2';

    e1.onclick=function(){
		highlightOn(intIndex);
		document.getElementById('txtSelectedErrorCode').value = document.getElementById('txtErrorCode'+intIndex).value;
		var count = document.getElementById("txtChildRecodCount").value;
		for(var idx = 0; idx<count;idx++){
			document.getElementById('tr'+idx).className = "highlightOnOut";
			if(idx % 2==0)
				document.getElementById('tr'+idx).className  = 'row1';
		    else
		    	document.getElementById('tr'+idx).className  = 'row2';			
		}
		this.className = "highlightOnHover";		
	}
		
    td1.align='center';
    td2.align='center';
    td3.align='center';
    td4.align='center';
    td1.innerHTML= "<input class='x-form-text x-form-field' type='text' name='txtErrorCode"+ intIndex + "' id='txtErrorCode"+ intIndex + "' style='width:95%' readonly='readonly'/>";
    td2.innerHTML= "<input class='x-form-text x-form-field' type='text' name='txtErrorDescription"+ intIndex + "' id='txtErrorDescription"+ intIndex + "' style='width:95%' readonly='readonly'/>";
    td3.innerHTML= "<input class='x-form-text x-form-field' type='text' name='txtOriginalValueDetails"+ intIndex + "' id='txtOriginalValueDetails"+ intIndex + "' style='width:95%; text-transform: uppercase;' maxlength=10 readonly='readonly'/>";
    strInnerHtml = "<select class='chosen-select' style='width:100%' name='lstDbpGlMappingsStatus"+ intIndex + "'  id='lstDbpGlMappingsStatus"+ intIndex + "' onChange=\"fnChangedRecordDeatils('"+ intIndex +"',this);\" size=1 disabled='true'>";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code='select' /></option>";
    <% for (int intidx = 0; intidx < dbpStatusAC.size(); intidx++){%>
    	<%AlphaSubTabVb alphaSubTabVb = (AlphaSubTabVb) dbpStatusAC.get(intidx);%>
	    	strInnerHtml = strInnerHtml + "<option value = '<%=alphaSubTabVb.getAlphaSubTab()%>' ><%=alphaSubTabVb.getDescription()%></option>";
     <%}%>
    strInnerHtml = strInnerHtml + " </select>";
    td4.innerHTML= strInnerHtml;

    e1.appendChild(td1);
	e1.appendChild(td2);
	e1.appendChild(td3);
	e1.appendChild(td4);
	tableObj.getElementsByTagName('tbody')[0].appendChild(e1);
 }
function fnClose(){
	document.getElementById('lightcontentSelection').style.display='none';
	document.getElementById('fadecontentreview').style.display='none';
	$('#commonOverlay').remove();
}
function highlightOn(i){
	var errorCode = document.getElementById('txtErrorCode'+i).value;
	if(errorCode=='005-OPT'){
		hilightComboClass("lstOptionType");
	}else{
		unHilightComboClass("lstOptionType");
	}	
	if(errorCode=='005-PCI'){
		hilightComboClass("lstPutCallInd");
	}else{
		unHilightComboClass("lstPutCallInd");
	}	
	if(errorCode=='005-HTI'){
		hilightComboClass("lstHedgeTradingInd");
	}else{
		unHilightComboClass("lstHedgeTradingInd");
	}
	if(errorCode=='005-PFT'){
		hilightComboClass("lstPortfolioType");
	}else{
		unHilightComboClass("lstPortfolioType");
	}	
	if(errorCode=='005-CA1'){
		hilightComboClass("lstContractAttribute1");
	}else{
		unHilightComboClass("lstContractAttribute1");
	}
	if(errorCode=='005-CA2'){
		hilightComboClass("lstContractAttribute2");
	}else{
		unHilightComboClass("lstContractAttribute2");
	}
	if(errorCode=='005-CA3'){
		hilightComboClass("lstContractAttribute3");
	}else{
		unHilightComboClass("lstContractAttribute3");
	}
	if(errorCode=='074-AGN'){//
		document.getElementById('txtAgent').className = "highlightOnHover";
	}else{
		document.getElementById('txtAgent').className = " x-form-text x-form-field";
	}
	if(errorCode=='074-GCB'){//
		document.getElementById('txtGuarantorCustomerId').className = "highlightOnHover";  		
	}else{
		document.getElementById('txtGuarantorCustomerId').className = " x-form-text x-form-field";
	}
	if(errorCode=='074-BEN'){//
		document.getElementById('txtBeneficiary').className = "highlightOnHover";  		
	}else{
		document.getElementById('txtBeneficiary').className = " x-form-text x-form-field";
	}
	if(errorCode=='032-COM'){//
		document.getElementById('txtCommisssonCcy').className = "highlightOnHover";
	}else{
		document.getElementById('txtCommisssonCcy').className = " x-form-text x-form-field";
	}
	if(errorCode=='256-CAN'){//
		document.getElementById('txtCurrentAccountNo').className = "highlightOnHover";  		
	}else{
		document.getElementById('txtCurrentAccountNo').className = " x-form-text x-form-field";
	}
	if(errorCode=='253'){//
		document.getElementById('txtCreditLine').className = "highlightOnHover";
	}else{
		document.getElementById('txtCreditLine').className = " x-form-text x-form-field";
	}
	if(errorCode=='253-GLN'){//
		document.getElementById('txtGuarantorCreditLine').className = "highlightOnHover";  		
	}else{
		document.getElementById('txtGuarantorCreditLine').className = " x-form-text x-form-field";
	}
}
</script>
<div class="wowwindow-controlbar">
	<div class="close" style="cursor:pointer;margin-top:5px;" onClick="fnClose();"></div>
	<div class="wowwindow-title"><message:message code="dbpContractExtrasDetails" /></div>
 </div>
 <div class="slidingDivSelection" style="display: block;width: 100%;height: 650px;position: 5px;overflow: auto;border-color: #34549A;border:none !important;">
<form method="POST" name="frmDBPAccountsDetails" id="frmDBPAccountsDetails" width="100%">
	<input type="hidden" name="txtSelectedErrorCode" id="txtSelectedErrorCode" value=""/>
	<input type="hidden" name="txtChildRecodCount" id="txtChildRecodCount" value="<%=(dbpContractsExtrasList!=null && dbpContractsExtrasList.size()>0?dbpContractsExtrasList.size():1)%>"/>
   
    <table class="display" id="gridtableDetailsID" style="width: 98%; margin-left: 10px; margin-right: 10px;">
           <thead>
               <tr>
			<th style="width: 15%" class="ui-state-default" nowrap><message:message code="errorCodes"/>&nbsp;<span style="color:red;">*</span></th>
			<th style="width: 35%" class="ui-state-default" nowrap><message:message code="description"/></th>
			<th style="width: 20%" class="ui-state-default" nowrap><message:message code="originalValue"/></th>
			<th style="width: 20%" class="ui-state-default" nowrap><message:message code="status"/></th>
               </tr>
           </thead>
		<tbody></tbody>
	</table>
<script>
<%
 if(actionType.equalsIgnoreCase("Clear") == false && (dbpContractsExtrasList !=null && dbpContractsExtrasList.size() > 0 )){%>
	<%int intidx = 0;
	for(DBPContractsExtrasVb dbpAccountsTempVb : dbpContractsExtrasList){%>
		addControls1(<%=intidx%>, true);
         document.getElementById("txtErrorCode"+<%=intidx%>).value="<%=dbpAccountsTempVb.getErrorCode()%>";
         document.getElementById("txtErrorDescription"+<%=intidx%>).value="<%=dbpAccountsTempVb.getErrorDescription()%>";
         document.getElementById("lstDbpGlMappingsStatus"+<%=intidx%>).value="<%=dbpAccountsTempVb.getDbpStatus()%>";
         document.getElementById("txtOriginalValueDetails"+<%=intidx%>).value="<%=dbpAccountsTempVb.getOriginalValue()%>";
	<%intidx++;
	}
}else {%>
	createControls1(1);
<%}%>
</script>
<table id="tableID" width="100%">
	<tbody>
	<tr>
		<td nowrap id="tdID"><message:message code="contractSequenceNo" />&nbsp;<span style="color:red;">*</span></td>
		 <td id="tdID">
			<input type="text" style="width: 180px;background-color: #D9D9DC;text-align:right" autocomplete="off" size="25"  readonly="readonly"
			maxlength="6"  value="<%=dbpContractsExtrasVb.getContractSeqNumber()%>"  id="txtContractSequenceNumber" name="contractSequenceNumber" class=" x-form-text x-form-field">
		</td>
	</tr>     
	<tr>
		<td nowrap id="tdID"><message:message code="noofUnits"/></td>
		 <td id="tdID">
			<input type="text" style="width: 180px" autocomplete="off" size="25"  readonly="readonly"
			maxlength="6"  value=""  id="txtNumberOfUnits" name="numberOfUnits" class=" x-form-text x-form-field">
		</td>
		
		<td nowrap id="tdID"><message:message code="strikePrice" /></td>
		 <td id="tdID">
			<input type="text" style="width: 250px;text-transform: uppercase;" autocomplete="off" size="25" readonly="readonly"
			maxlength="2" value="" id="txtStrikePrice" name="strikePrice" class=" x-form-text x-form-field">
		</td>
	</tr> 
	<tr>
		<td nowrap id="tdID"><message:message code="vega" /></td>
		<td id="tdID">
			<input type="text" style="width: 180px;text-transform: uppercase;" autocomplete="off" size="25" readonly="readonly"
			maxlength="2" value="" id="txtVega" name="vega" class=" x-form-text x-form-field">
		</td>
		<td nowrap id="tdID"><message:message code="gamma" /></td>
		<td id="tdID">
			<input type="text" style="width: 250px;text-transform: uppercase;" autocomplete="off" size="25" readonly="readonly"
			maxlength="2" value="" id="txtGamma" name="gamma" class=" x-form-text x-form-field">
		</td>
	</tr>   
	<tr>
		<%-- <td nowrap id="tdID"><message:message code="delta" /></td> --%>
		<td nowrap id="tdID"><message:message code="delta" /></td>
		 <td id="tdID">
			<input type="text" style="width: 180px" autocomplete="off" size="25"  readonly="readonly"
			maxlength="6"  value=""  id="txtDelta" name="delta" class=" x-form-text x-form-field">
		</td>
		
		<td nowrap id="tdID"><message:message code="optionType" /></td>
		<td nowrap id="tdID">
	       <select class='chosen-select'  name="optionType" id="lstOptionType" style="width:260px;" disabled="disabled">
	       <option name="optionType" value="-1"><message:message code="select" /></option>
	     <% for (Ctr = 0; Ctr < optionTypeAC.size(); Ctr++){
	    	   vObjAlphaTab = (AlphaSubTabVb) optionTypeAC.get(Ctr);
				
				if (dbpContractsExtrasVb.getOptionType().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
				<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}else{%>
				<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}}%>
				</select>
		</td>
	</tr>     
	<tr>
		<td nowrap id="tdID"><message:message code="putCallInd" /></td>
		 <td nowrap id="tdID">
	       <select class='chosen-select'  name="putCallInd" id="lstPutCallInd" style="width:188px;" disabled="disabled">
	       <option name="putCallInd" value="-1"><message:message code="select" /></option>
	      <% for (Ctr = 0; Ctr < putCallIndAC.size(); Ctr++){
	    	   vObjAlphaTab = (AlphaSubTabVb) putCallIndAC.get(Ctr);
				
				if (dbpContractsExtrasVb.getPutCallInd().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
				<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}else{%>
				<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}}%>
				</select>
		</td>
		<td nowrap id="tdID"><message:message code="hedgeTradeInd" /></td>
		<td nowrap id="tdID">
	       <select class='chosen-select'  name="hedgeTradingInd" id="lstHedgeTradingInd" style="width:260px;" disabled="disabled">
	       <option name="hedgeTradingInd" value="-1"><message:message code="select" /></option>
	        <% for (Ctr = 0; Ctr < hedgeTrainingAC.size(); Ctr++){
	    	   vObjAlphaTab = (AlphaSubTabVb) hedgeTrainingAC.get(Ctr);
				
				if (dbpContractsExtrasVb.getHedgeTradingInd().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
				<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}else{%>
				<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}}%>
				</select>
		</td>
	</tr>
	
	<tr>
	<td nowrap id="tdID"><message:message code="volatilityIndexBasket" /></td>
		<td id="tdID">
			<input type="text" style="width: 180px;text-transform: uppercase;" autocomplete="off" size="25" readonly="readonly"
			maxlength="2" value="" id="txtVolatilityIndexBasket" name="volatilityIndexBasket" class=" x-form-text x-form-field">
		</td>
		
		<td nowrap id="tdID"><message:message code="undlyVolIndexBasket" /></td>
		 <td id="tdID">
			<input type="text" style="width: 250px" autocomplete="off" size="25"  readonly="readonly"
			maxlength="6"  value=""  id="txtUndlyVolIndexBasket" name="undlyVolIndexBasket" class=" x-form-text x-form-field">
		</td>
	</tr>
	
	<tr>
		<td nowrap id="tdID"><message:message code="underlying" /></td>
		<td id="tdID">
			<input type="text" style="width: 180px;text-transform: uppercase;" autocomplete="off" size="25" readonly="readonly"
			maxlength="2" value="" id="txtUnderlying" name="underlying" class=" x-form-text x-form-field">
		</td>
		<td nowrap id="tdID"><message:message code="optionDescription" /></td>
		 <td id="tdID">
			<input type="text" style="width: 250px" autocomplete="off" size="25"  readonly="readonly"
			maxlength="6"  value=""  id="txtOptionDescription" name="optionDescription" class=" x-form-text x-form-field">
		</td>
	</tr>
<tr>
		<td nowrap id="tdID"><message:message code="optionExerciseDate" /></td>
		<td id="tdID">
			<input type="text" style="width: 180px;text-transform: uppercase;" autocomplete="off" size="25" readonly="readonly"
			maxlength="2" value="" id="txtOptionExerciseDate" name="optionExerciseDate" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>
		<td colspan="4" id="tdID"><div id="hrcol"></div></td>
	</tr>
	
	
	<tr>
		<td nowrap id="tdID"><message:message code="portfolioType" /></td>
		 <td nowrap id="tdID">
	       <select class='chosen-select'  name="portfolioType" id="lstPortfolioType" style="width:188px;" disabled="disabled">
	       <option name="portfolioType" value="-1"><message:message code="select" /></option>
	      <% for (Ctr = 0; Ctr < portFolioTypeAC.size(); Ctr++){
	    	   vObjAlphaTab = (AlphaSubTabVb) portFolioTypeAC.get(Ctr);
				
				if (dbpContractsExtrasVb.getPortfolioType().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
				<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}else{%>
				<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}}%>
				</select>
		</td>
		
		<td nowrap id="tdID"><message:message code="underlyingMaturityDate"/></td>
		 <td id="tdID">
			<input type="text" style="width: 250px" autocomplete="off" size="25"  readonly="readonly"
			maxlength="6"  value=""  id="txtUnderlyingMaturityDate" name="underlyingMaturityDate" class=" x-form-text x-form-field">
		</td>
	</tr>     
	<tr>
		<td nowrap id="tdID"><message:message code="underlyingStartDate" /></td>
		 <td id="tdID">
			<input type="text" style="width: 180px;text-transform: uppercase;" autocomplete="off" size="25" readonly="readonly"
			maxlength="2" value="" id="txtUnderlyingStartDate" name="underlyingStartDate" class=" x-form-text x-form-field">
		</td>
		<td nowrap id="tdID"><message:message code="yield" /></td>
		<td id="tdID">
			<input type="text" style="width: 250px;text-transform: uppercase;" autocomplete="off" size="25" readonly="readonly"
			maxlength="2" value="" id="txtYield" name="yield" class=" x-form-text x-form-field">
		</td>
	</tr> 
	<tr>
		<td nowrap id="tdID"><message:message code="hedgeP&L" /></td>
		<td id="tdID">
			<input type="text" style="width: 180px;text-transform: uppercase;" autocomplete="off" size="25" readonly="readonly"
			maxlength="2" value="" id="txtHedgePAndL" name="hedgePAndL" class=" x-form-text x-form-field">
		</td>
		<td nowrap id="tdID"><message:message code="agent" /></td>
		 <td id="tdID">
			<input type="text" style="width: 250px" autocomplete="off" size="25"  readonly="readonly"
			maxlength="6"  value=""  id="txtAgent" name="agent" class=" x-form-text x-form-field">
		</td>
	</tr>   
	<tr>
		<td nowrap id="tdID"><message:message code="commissionCcy" /></td>
		<td id="tdID">
			<input type="text" style="width: 180px" autocomplete="off" size="25"  readonly="readonly"
			maxlength="6"  value=""  id="txtCommisssonCcy" name="commisssonCcy" class=" x-form-text x-form-field">
		</td>
		<td nowrap id="tdID"><message:message code="commissionPercentage" /></td>
		 <td id="tdID">
			<input type="text" style="width: 250px" autocomplete="off" size="25"  readonly="readonly"
			maxlength="6"  value=""  id="txtCommissionPercentage" name="commissionPercentage" class=" x-form-text x-form-field">
		</td>
	</tr>     
	<tr>
		
		<td nowrap id="tdID"><message:message code="beneficiary" /></td>
		<td id="tdID">
			<input type="text" style="width: 180px" autocomplete="off" size="25"  readonly="readonly"
			maxlength="6"  value=""  id="txtBeneficiary" name="beneficiary" class=" x-form-text x-form-field">
		</td>
	</tr>
	
	<tr>
	<td nowrap id="tdID"><message:message code="lcyEquivInception" /></td>
		<td id="tdID">
			<input type="text" style="width: 180px;text-transform: uppercase;" autocomplete="off" size="25" readonly="readonly"
			maxlength="2" value="" id="txtLcyEquivInception" name="lcyEquivInception" class=" x-form-text x-form-field">
		</td>
		
		<td nowrap id="tdID"><message:message code="exchangeRate" /></td>
		 <td id="tdID">
			<input type="text" style="width: 250px" autocomplete="off" size="25"  readonly="readonly"
			maxlength="6"  value=""  id="txtExchangeRate" name="exchangeRate" class=" x-form-text x-form-field">
		</td>
	</tr>
	
	<tr>
		<td nowrap id="tdID"><message:message code="futuresMarketPrice" /></td>
		<td id="tdID">
			<input type="text" style="width: 180px;text-transform: uppercase;" autocomplete="off" size="25" readonly="readonly"
			maxlength="2" value="" id="txtFuturesMarketPrice" name="futuresMarketPrice" class=" x-form-text x-form-field">
		</td>
		<td nowrap id="tdID"><message:message code="futuresCostPrice" /></td>
		 <td id="tdID">
			<input type="text" style="width: 250px" autocomplete="off" size="25"  readonly="readonly"
			maxlength="6"  value=""  id="txtFuturesCostPrice" name="futuresCostPrice" class=" x-form-text x-form-field">
		</td>
	</tr>
<tr>
		<td nowrap id="tdID"><message:message code="futVarMargin" /></td>
		<td id="tdID">
			<input type="text" style="width: 180px;text-transform: uppercase;" autocomplete="off" size="25" readonly="readonly"
			maxlength="2" value="" id="txtFutVarMargin" name="futVarMargin" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>
		<td colspan="4" id="tdID"><div id="hrcol"></div></td>
	</tr>	
	<tr>
		<td nowrap id="tdID"><message:message code="tradeRefNo"/></td>
		 <td id="tdID">
			<input type="text" style="width: 180px" autocomplete="off" size="25"  readonly="readonly"
			maxlength="6"  value=""  id="txtTradeRefNo" name="tradeRefNo" class=" x-form-text x-form-field">
		</td>
		<td nowrap id="tdID"><message:message code="tradeProductStatus" /></td>
		 <td nowrap id="tdID">
	       <select class='chosen-select'  name="tradeProductStatus" id="lstTradeProductStatus" style="width:260px;" disabled="disabled">
	       <option name="tradeProductStatus" value="-1"><message:message code="select" /></option>
	      <% for (Ctr = 0; Ctr < tradeProductStatusAC.size(); Ctr++){
	    	   vObjAlphaTab = (AlphaSubTabVb) tradeProductStatusAC.get(Ctr);
				
				if (dbpContractsExtrasVb.getTradeProductStatus().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
				<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}else{%>
				<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}}%>
				</select>
		</td>
	</tr>     
	<tr>
		<td nowrap id="tdID"><message:message code="traderId" /></td>
		 <td id="tdID">
			<input type="text" style="width: 180px;text-transform: uppercase;" autocomplete="off" size="25" readonly="readonly"
			maxlength="2" value="<%=dbpContractsExtrasVb.getTraderId()!=null?dbpContractsExtrasVb.getTraderId():""%>" id="txtTraderId" name="traderId" class=" x-form-text x-form-field">
		</td>
		<td nowrap id="tdID"><message:message code="purpose" /></td>
		<td id="tdID">
			<input type="text" style="width: 250px;text-transform: uppercase;" autocomplete="off" size="25" readonly="readonly"
			maxlength="2" value="<%=dbpContractsExtrasVb.getPurpose()!=null?dbpContractsExtrasVb.getPurpose():""%>" id="txtPurpose" name="purpose" class=" x-form-text x-form-field">
		</td>
	</tr> 
	<tr>
		<td nowrap id="tdID"><message:message code="cashCollateralPercentage" /></td>
		<td id="tdID">
			<input type="text" style="width: 180px;text-transform: uppercase;" autocomplete="off" size="25" readonly="readonly"
			maxlength="2" value="<%=dbpContractsExtrasVb.getCashCollateralPercentage()!=null?dbpContractsExtrasVb.getCashCollateralPercentage():""%>" id="txtCashCollateralPercentage" name="cashCollateralPercentage" class=" x-form-text x-form-field">
		</td>
		<td nowrap id="tdID"><message:message code="currentAccountNo" /></td>
		 <td id="tdID">
			<input type="text" style="width: 250px" autocomplete="off" size="25"  readonly="readonly"
			maxlength="6"  value="<%=dbpContractsExtrasVb.getCurrentAccountNo()!=null?dbpContractsExtrasVb.getCurrentAccountNo():""%>"  id="txtCurrentAccountNo" name="currentAccountNo" class=" x-form-text x-form-field">
		</td>
	</tr>   
	<tr>
		<td nowrap id="tdID"><message:message code="extensionDate" /></td>
		<td id="tdID">
			<input type="text" style="width: 180px" autocomplete="off" size="25"  readonly="readonly"
			maxlength="6"  value=""  id="txtExtensionDate" name="extensionDate" class=" x-form-text x-form-field">
		</td>
		<td nowrap id="tdID"><message:message code="lastNegotiationDate" /></td>
		 <td id="tdID">
			<input type="text" style="width: 250px" autocomplete="off" size="25"  readonly="readonly"
			maxlength="6"  value=""  id="txtLastNegotiationDate" name="lastNegotiationDate" class=" x-form-text x-form-field">
		</td>
	</tr>     
	<tr>
		
		<td nowrap id="tdID"><message:message code="creditLine" /></td>
		<td id="tdID">
			<input type="text" style="width: 180px" autocomplete="off" size="25"  readonly="readonly"
			maxlength="6"  value=""  id="txtCreditLine" name="creditLine" class=" x-form-text x-form-field">
		</td>
		<td nowrap id="tdID"><message:message code="guarantorCreditLine" /></td>
		<td id="tdID">
			<input type="text" style="width: 250px;text-transform: uppercase;" autocomplete="off" size="25" readonly="readonly"
			maxlength="2" value="" id="txtGuarantorCreditLine" name="guarantorCreditLine" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>
		<td nowrap id="tdID"><message:message code="guarantorCustometId" /></td>
		<td id="tdID">
			<input type="text" style="width: 180px;text-transform: uppercase;" autocomplete="off" size="25" readonly="readonly"
			maxlength="2" value="" id="txtGuarantorCustomerId" name="guarantorCustomerId" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>
		<td colspan="4" id="tdID"><div id="hrcol"></div></td>
	</tr>	

<tr>
		<td nowrap id="tdID"><message:message code="borrowCategoryCode"/></td>
			 <td nowrap id="tdID">
	       <select class='chosen-select'  name="borrowerCategoryCode" id="lstBorrowerCategoryCode" style="width:188px;" disabled="disabled">
	       <option name="borrowerCategoryCode" value="-1"><message:message code="select" /></option>
	      <% for (Ctr = 0; Ctr < borrowerCategoryCodeAC.size(); Ctr++){
	    	   vObjAlphaTab = (AlphaSubTabVb) borrowerCategoryCodeAC.get(Ctr);
				
				if (dbpContractsExtrasVb.getBorrowerCategoryCode().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
				<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}else{%>
				<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}}%>
				</select>
		</td>
		<td nowrap id="tdID"><message:message code="purposeOfAdvance" /></td>
		 <td nowrap id="tdID">
	       <select class='chosen-select'  name="purposeOfAdvance" id="lstPurposeOfAdvance" style="width:260px;" disabled="disabled">
	       <option name="purposeOfAdvance" value="-1"><message:message code="select" /></option>
	      <% for (Ctr = 0; Ctr < purposeOffAdvanceAC.size(); Ctr++){
	    	   vObjAlphaTab = (AlphaSubTabVb) purposeOffAdvanceAC.get(Ctr);
				
				if (dbpContractsExtrasVb.getPurposeOfAdvance().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
				<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}else{%>
				<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}}%>
				</select>
		</td>
	</tr>     
	<tr>
		<td nowrap id="tdID"><message:message code="typeOfAdvance" /></td>
			 <td nowrap id="tdID">
	       <select class='chosen-select'  name="typeOfAdvance" id="lstTypeOfAdvance" style="width:188px;" disabled="disabled">
	       <option name="typeOfAdvance" value="-1"><message:message code="select" /></option>
	      <% for (Ctr = 0; Ctr < typeOfAdvaneAC.size(); Ctr++){
	    	   vObjAlphaTab = (AlphaSubTabVb) typeOfAdvaneAC.get(Ctr);
				
				if (dbpContractsExtrasVb.getTypeOfAdvance().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
				<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}else{%>
				<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}}%>
				</select>
		</td>
		<td nowrap id="tdID"><message:message code="natureOfAdvance" /></td>
			 <td nowrap id="tdID">
	       <select class='chosen-select'  name="natureOfAdvance" id="lstNatureOfAdvance" style="width:260px;" disabled="disabled">
	       <option name="natureOfAdvance" value="-1"><message:message code="select" /></option>
	      <% for (Ctr = 0; Ctr < natureOfAdvanceAC.size(); Ctr++){
	    	   vObjAlphaTab = (AlphaSubTabVb) natureOfAdvanceAC.get(Ctr);
				
				if (dbpContractsExtrasVb.getNatureOfAdvance().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
				<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}else{%>
				<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}}%>
				</select>
		</td>
	</tr> 
	<tr>
		<td nowrap id="tdID"><message:message code="guaranteeCoverCode" /></td>
		 <td nowrap id="tdID">
	       <select class='chosen-select'  name="guaranteeCoverCode" id="lstGuaranteeCoverCode" style="width:188px;" disabled="disabled">
	       <option name="guaranteeCoverCode" value="-1"><message:message code="select" /></option>
	     <% for (Ctr = 0; Ctr < guaranteeCoverCodeAC.size(); Ctr++){
	    	   vObjAlphaTab = (AlphaSubTabVb) guaranteeCoverCodeAC.get(Ctr);
				
				if (dbpContractsExtrasVb.getGuaranteeCoverCode().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
				<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}else{%>
				<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}}%>
				</select>
		</td>
		<td nowrap id="tdID"><message:message code="performanceClass" /></td>
			 <td nowrap id="tdID">
	       <select class='chosen-select'  name="performanceClass" id="lstPerformanceClass" style="width:260px;" disabled="disabled">
	       <option name="performanceClass" value="-1"><message:message code="select" /></option>
	      <% for (Ctr = 0; Ctr < performanceClassAC.size(); Ctr++){
	    	   vObjAlphaTab = (AlphaSubTabVb) performanceClassAC.get(Ctr);
				
				if (dbpContractsExtrasVb.getPerformanceClass().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
				<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}else{%>
				<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}}%>
				</select>
		</td>
	</tr>   
	<tr>
		<td colspan="4" id="tdID"><div id="hrcol"></div></td>
	</tr>	

<tr>
		<td nowrap id="tdID"><message:message code="contractAttribute1" /></td>
			 <td nowrap id="tdID">
	       <select class='chosen-select'  name="contractAttribute1" id="lstContractAttribute1" style="width:188px;" disabled="disabled">
	       <option name="contractAttribute1" value="-1"><message:message code="select" /></option>
	      <% for (Ctr = 0; Ctr < contractAttribute1AC.size(); Ctr++){
	    	   vObjAlphaTab = (AlphaSubTabVb) contractAttribute1AC.get(Ctr);
				
				if (dbpContractsExtrasVb.getContractAttribute1().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
				<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}else{%>
				<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}}%>
				</select>
		</td>
		<td nowrap id="tdID"><message:message code="contractAttribute2" /></td>
			 <td nowrap id="tdID">
	       <select class='chosen-select'  name="contractAttribute2" id="lstContractAttribute2" style="width:260px;" disabled="disabled">
	       <option name="contractAttribute2" value="-1"><message:message code="select" /></option>
	      <% for (Ctr = 0; Ctr < contractAttribute2AC.size(); Ctr++){
	    	   vObjAlphaTab = (AlphaSubTabVb) contractAttribute2AC.get(Ctr);
				
				if (dbpContractsExtrasVb.getContractAttribute2().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
				<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}else{%>
				<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}}%>
				</select>
		</td>
	</tr> 
	<tr>
		<td nowrap id="tdID"><message:message code="contractAttribute3" /></td>
		 <td nowrap id="tdID">
	       <select class='chosen-select'  name="contractAttribute3" id="lstContractAttribute3" style="width:188px;" disabled="disabled">
	       <option name="contractAttribute3" value="-1"><message:message code="select" /></option>
	      <% for (Ctr = 0; Ctr < contractAttribute3AC.size(); Ctr++){
	    	   vObjAlphaTab = (AlphaSubTabVb) contractAttribute3AC.get(Ctr);
				
				if (dbpContractsExtrasVb.getContractAttribute3().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
				<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}else{%>
				<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}}%>
				</select>
		</td>
		</tr>
	</tbody>
	</table>
</form>
</div>
<div style="background-color:#e3f1f8;">
	<table border="0" width="200" align="center">
	  <tr>
	    <td width="70" id="tdRejectrec" > 
	      <div align="center" id="imgClose" >
	       <a href="#" style="width: 35px" class="button reject" title="<message:message code="close" />" onclick="fnClose()"><message:message code="close" /></a>
	      </div>
	    </td>
	</tr>
	</table>
</div>