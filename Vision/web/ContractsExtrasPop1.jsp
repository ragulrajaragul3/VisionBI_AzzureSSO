<%@page import="com.vision.vb.ContractExtrasVb"%>
<%@page import="com.vision.util.ValidationUtil"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.wb.ContractsWb"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.vb.VisionUsersVb"%>
<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.vb.CommonVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<script src="js/jquery-ui.js"></script>
<%@taglib uri="http://www.springframework.org/tags" prefix="message"%>
<%/* JSP Variables Initialisation */
//	ArrayList issueType = null;
	HttpSession httpses = request.getSession();
	AlphaSubTabVb vObjAlphaTab = null;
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
 	
 	String ContractSequenceNumber= "";
 	ContractExtrasVb contractExtrasVb = new ContractExtrasVb();
 	if (request.getAttribute("contractExtrasResult") != null){
		List list = (ArrayList)request.getAttribute("contractExtrasResult");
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
			ArrayList contractExtrasTemp = (ArrayList)list.get(14);
			if(contractExtrasTemp != null && contractExtrasTemp.size() > 0) {
			contractExtrasVb = (ContractExtrasVb) contractExtrasTemp.get(0);
			}
		}
	}
 	if (request.getAttribute("exceptionSequenceNumber") != null){
 		ExceptionCode excepCode = (ExceptionCode)request.getAttribute("exceptionSequenceNumber");
 	 	ContractSequenceNumber = (String) excepCode.getRequest(); 		
 	}
%> 
<script>
function fnAppValidToSubmit(){
	var intCount =document.frmContractExtras.elements.length;
	for(var intLoop = 0; intLoop < intCount; intLoop++){
		if (document.frmContractExtras.elements[intLoop].checked == true &&
			document.frmContractExtras.elements[intLoop].disabled == false){
			return true;
			}
	}
	return false;
}
function fnCloseReport(){
	document.getElementById('dialog1').style.display='none';
	$('#commonOverlay').remove();
	
}
$(document).ready(function() {
	var cen=$('#center').parent().height();
	var divCen=cen-(50)+"px";
	$('#innerDiv').css('height',divCen);
});
$( "#dialog1" ).draggable({ handle: ".wowwindow-controlbar" });
</script>
<div class="wowwindow-controlbar" draggable="false">
	<div class="close" style="cursor:pointer;margin-top:5px;" draggable="false" onClick="fnCloseReport();"></div>
	<div class="wowwindow-title"><message:message code="contractExtras" /></div>
</div> 
<div class="slidingDivdialog1" style="display: block;width: 100%;">
<div id="innerDiv" style="overflow: auto;">
	<FORM NAME="frmContractExtras" METHOD="POST" id="frmContractExtras">
	<table id="tableID" width="100%" style="padding-bottom:5px;">
	<tbody>
	<tr>
		<td nowrap ><message:message code="contractSequenceNo" />&nbsp;<span style="color:red;">*</span></td>
		 <td>
			<input type="text" style="width: 180px;background-color: #D9D9DC;text-align:right" autocomplete="off" size="25"  readonly="readonly"
			maxlength="6"  value="<%=ContractSequenceNumber%>"  id="txtContractSequenceNumber" name="contractSequenceNumber" class=" x-form-text x-form-field">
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
			onblur="fnEnterOnlyAlpha(event, this);" onkeypress="return fnEnterOnlyAlpha(event,this);"
			maxlength="2" value="" id="txtStrikePrice" name="strikePrice" class=" x-form-text x-form-field">
		</td>
	</tr> 
	<tr>
		<td nowrap id="tdID"><message:message code="vega" /></td>
		<td id="tdID">
			<input type="text" style="width: 180px;text-transform: uppercase;" autocomplete="off" size="25" readonly="readonly"
			onblur="fnEnterOnlyAlpha(event, this);" onkeypress="return fnEnterOnlyAlpha(event,this);"
			maxlength="2" value="" id="txtVega" name="vega" class=" x-form-text x-form-field">
		</td>
		<td nowrap id="tdID"><message:message code="gamma" /></td>
		<td id="tdID">
			<input type="text" style="width: 250px;text-transform: uppercase;" autocomplete="off" size="25" readonly="readonly"
			onblur="fnEnterOnlyAlpha(event, this);" onkeypress="return fnEnterOnlyAlpha(event,this);"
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
	       <select class='chosen-select' name="optionType" id="lstOptionType" style="width:260px;" disabled="disabled">
	       <option name="optionType" value="-1"><message:message code="select" /></option>
	     <% for (int Ctr = 0; Ctr < optionTypeAC.size(); Ctr++){
	    	   vObjAlphaTab = (AlphaSubTabVb) optionTypeAC.get(Ctr);
				
				if (contractExtrasVb.getOptionType().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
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
	      <% for (int Ctr = 0; Ctr < putCallIndAC.size(); Ctr++){
	    	   vObjAlphaTab = (AlphaSubTabVb) putCallIndAC.get(Ctr);
				
				if (contractExtrasVb.getPutCallInd().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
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
	        <% for (int Ctr = 0; Ctr < hedgeTrainingAC.size(); Ctr++){
	    	   vObjAlphaTab = (AlphaSubTabVb) hedgeTrainingAC.get(Ctr);
				
				if (contractExtrasVb.getHedgeTradingInd().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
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
			onblur="fnEnterOnlyAlpha(event, this);" onkeypress="return fnEnterOnlyAlpha(event,this);"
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
			onblur="fnEnterOnlyAlpha(event, this);" onkeypress="return fnEnterOnlyAlpha(event,this);"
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
			onblur="fnEnterOnlyAlpha(event, this);" onkeypress="return fnEnterOnlyAlpha(event,this);"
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
	      <% for (int Ctr = 0; Ctr < portFolioTypeAC.size(); Ctr++){
	    	   vObjAlphaTab = (AlphaSubTabVb) portFolioTypeAC.get(Ctr);
				
				if (contractExtrasVb.getPortfolioType().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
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
			onblur="fnEnterOnlyAlpha(event, this);" onkeypress="return fnEnterOnlyAlpha(event,this);"
			maxlength="2" value="" id="txtUnderlyingStartDate" name="underlyingStartDate" class=" x-form-text x-form-field">
		</td>
		<td nowrap id="tdID"><message:message code="yield" /></td>
		<td id="tdID">
			<input type="text" style="width: 250px;text-transform: uppercase;" autocomplete="off" size="25" readonly="readonly"
			onblur="fnEnterOnlyAlpha(event, this);" onkeypress="return fnEnterOnlyAlpha(event,this);"
			maxlength="2" value="" id="txtYield" name="yield" class=" x-form-text x-form-field">
		</td>
	</tr> 
	<tr>
		<td nowrap id="tdID"><message:message code="hedgeP&L" /></td>
		<td id="tdID">
			<input type="text" style="width: 180px;text-transform: uppercase;" autocomplete="off" size="25" readonly="readonly"
			onblur="fnEnterOnlyAlpha(event, this);" onkeypress="return fnEnterOnlyAlpha(event,this);"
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
			onblur="fnEnterOnlyAlpha(event, this);" onkeypress="return fnEnterOnlyAlpha(event,this);"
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
			onblur="fnEnterOnlyAlpha(event, this);" onkeypress="return fnEnterOnlyAlpha(event,this);"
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
			onblur="fnEnterOnlyAlpha(event, this);" onkeypress="return fnEnterOnlyAlpha(event,this);"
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
	      <% for (int Ctr = 0; Ctr < tradeProductStatusAC.size(); Ctr++){
	    	   vObjAlphaTab = (AlphaSubTabVb) tradeProductStatusAC.get(Ctr);
				
				if (contractExtrasVb.getTradeProductStatus().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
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
			onblur="fnEnterOnlyAlpha(event, this);" onkeypress="return fnEnterOnlyAlpha(event,this);"
			maxlength="2" value="" id="txtTraderId" name="traderId" class=" x-form-text x-form-field">
		</td>
		<td nowrap id="tdID"><message:message code="purpose" /></td>
		<td id="tdID">
			<input type="text" style="width: 250px;text-transform: uppercase;" autocomplete="off" size="25" readonly="readonly"
			onblur="fnEnterOnlyAlpha(event, this);" onkeypress="return fnEnterOnlyAlpha(event,this);"
			maxlength="2" value="" id="txtPurpose" name="purpose" class=" x-form-text x-form-field">
		</td>
	</tr> 
	<tr>
		<td nowrap id="tdID"><message:message code="cashCollateralPercentage" /></td>
		<td id="tdID">
			<input type="text" style="width: 180px;text-transform: uppercase;" autocomplete="off" size="25" readonly="readonly"
			onblur="fnEnterOnlyAlpha(event, this);" onkeypress="return fnEnterOnlyAlpha(event,this);"
			maxlength="2" value="" id="txtCashCollateralPercentage" name="cashCollateralPercentage" class=" x-form-text x-form-field">
		</td>
		<td nowrap id="tdID"><message:message code="currentAccountNo" /></td>
		 <td id="tdID">
			<input type="text" style="width: 250px" autocomplete="off" size="25"  readonly="readonly"
			maxlength="6"  value= "<%=contractExtrasVb.getCurrentAccountNo()%>"  id="txtCurrentAccountNo" name="currentAccountNo" class=" x-form-text x-form-field">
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
			onblur="fnEnterOnlyAlpha(event, this);" onkeypress="return fnEnterOnlyAlpha(event,this);"
			maxlength="2" value="" id="txtGuarantorCreditLine" name="guarantorCreditLine" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>
		<td nowrap id="tdID"><message:message code="guarantorCustometId" /></td>
		<td id="tdID">
			<input type="text" style="width: 180px;text-transform: uppercase;" autocomplete="off" size="25" readonly="readonly"
			onblur="fnEnterOnlyAlpha(event, this);" onkeypress="return fnEnterOnlyAlpha(event,this);"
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
	      <% for (int Ctr = 0; Ctr < borrowerCategoryCodeAC.size(); Ctr++){
	    	   vObjAlphaTab = (AlphaSubTabVb) borrowerCategoryCodeAC.get(Ctr);
				
				if (contractExtrasVb.getBorrowerCategoryCode().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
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
	      <% for (int Ctr = 0; Ctr < purposeOffAdvanceAC.size(); Ctr++){
	    	   vObjAlphaTab = (AlphaSubTabVb) purposeOffAdvanceAC.get(Ctr);
				
				if (contractExtrasVb.getPurposeOfAdvance().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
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
	      <% for (int Ctr = 0; Ctr < typeOfAdvaneAC.size(); Ctr++){
	    	   vObjAlphaTab = (AlphaSubTabVb) typeOfAdvaneAC.get(Ctr);
				
				if (contractExtrasVb.getTypeOfAdvance().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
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
	      <% for (int Ctr = 0; Ctr < natureOfAdvanceAC.size(); Ctr++){
	    	   vObjAlphaTab = (AlphaSubTabVb) natureOfAdvanceAC.get(Ctr);
				
				if (contractExtrasVb.getNatureOfAdvance().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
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
	     <% for (int Ctr = 0; Ctr < guaranteeCoverCodeAC.size(); Ctr++){
	    	   vObjAlphaTab = (AlphaSubTabVb) guaranteeCoverCodeAC.get(Ctr);
				
				if (contractExtrasVb.getGuaranteeCoverCode().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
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
	      <% for (int Ctr = 0; Ctr < performanceClassAC.size(); Ctr++){
	    	   vObjAlphaTab = (AlphaSubTabVb) performanceClassAC.get(Ctr);
				
				if (contractExtrasVb.getPerformanceClass().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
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
	      <% for (int Ctr = 0; Ctr < contractAttribute1AC.size(); Ctr++){
	    	   vObjAlphaTab = (AlphaSubTabVb) contractAttribute1AC.get(Ctr);
				
				if (contractExtrasVb.getContractAttribute1().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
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
	      <% for (int Ctr = 0; Ctr < contractAttribute2AC.size(); Ctr++){
	    	   vObjAlphaTab = (AlphaSubTabVb) contractAttribute2AC.get(Ctr);
				
				if (contractExtrasVb.getContractAttribute2().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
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
	      <% for (int Ctr = 0; Ctr < contractAttribute3AC.size(); Ctr++){
	    	   vObjAlphaTab = (AlphaSubTabVb) contractAttribute3AC.get(Ctr);
				
				if (contractExtrasVb.getContractAttribute3().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
				<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}else{%>
				<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}}%>
				</select>
		</td>
		</tr>
	</tbody>
	</table>
</FORM>	
</div>
</div>
<div style="background-color: #D4EEF9 !important">
<table id="btnOnlyClose" border="0" width="200" align="center">
   <tr>
    <td style="width:10%"></td>
    <td width="70" id="tdRejectrec" > 
      <div align="center" id="imgClose" >
       <a href="#" style="width: 30px" class="button reject" onclick="fnCloseReport()" title="<message:message code="close" />"><message:message code="close" /></a>
      </div>
    </td>
</tr>
</table>	
</div>
<style type="text/css">
#content{
 	height: 550px;
 	width: 900px;
    overflow: auto; 
    position: relative;
    z-index: 25;
     border-image: none;
    border-right: 6px solid #828eb4;
    border-style: none solid solid;
    border-width: medium 6px 6px;
    padding-bottom: 10px;
    padding-top: 10px;
}
</style>

