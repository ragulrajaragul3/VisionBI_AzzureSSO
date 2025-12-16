<%@page import="com.vision.util.ValidationUtil"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.wb.ContractsWb"%>
<%@page import="com.vision.vb.ContractLegsVb"%>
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
	NumSubTabVb vObjNumTab = null;
	ArrayList fixedFloatingAC = null;
 	ArrayList repringtinFrequencyAC = null;
 	ArrayList legTypeAC = null;
 	ArrayList interestBasisAC = null;
 	ArrayList billingCycleAC = null;	
 	String ContractSequenceNumber= "";
 	ContractLegsVb contractLegsVb = new ContractLegsVb();
 	if (request.getAttribute("contractLegsResult") != null){
		List list = (ArrayList)request.getAttribute("contractLegsResult");
		if (list != null && list.size()>0){
			fixedFloatingAC = (ArrayList) list.get(0);
			repringtinFrequencyAC = (ArrayList) list.get(1);
			legTypeAC = (ArrayList) list.get(2);
			interestBasisAC = (ArrayList) list.get(3);
			billingCycleAC = (ArrayList) list.get(4); 
			ArrayList contractLegsTemp = (ArrayList)list.get(5);
			if(contractLegsTemp != null && contractLegsTemp.size() > 0) {
				contractLegsVb = (ContractLegsVb) contractLegsTemp.get(0);
			}
		}
	}
%>
<script>
function fnAppValidToSubmit(){
	var intCount =document.frmContractLegs.elements.length;
	for(var intLoop = 0; intLoop < intCount; intLoop++){
		if (document.frmContractLegs.elements[intLoop].checked == true &&
			document.frmContractLegs.elements[intLoop].disabled == false){
			return true;
			}
	}
	return false;
}
function fnCloseReport(){
	document.getElementById('dialog1').style.display='none';
	$('#commonOverlay').remove();
	
}
$( "#dialog1" ).draggable({ handle: ".wowwindow-controlbar" });
</script>
<div class="wowwindow-controlbar" draggable="false">
	<div class="close" style="cursor:pointer;margin-top:5px;" draggable="false" onClick="fnCloseReport();"></div>
	<div class="wowwindow-title"><message:message code="contractLegs" /></div>
</div> 
	<div style="height: 100%;overflow: auto; padding-bottom: 10px; border-bottom: 1px solid #ccc;">

<FORM NAME="frmContractLegs" METHOD="POST" id="frmContractLegs">
<div class="slidingDivdialog1" style="display: block;width: 100%; height: 385px;">
<table id="tableID" width="100%">
	<tbody>
	<tr>
		<td nowrap id="tdID"><message:message code="contractSequenceNo" />&nbsp;<span style="color:red;">*</span></td>
		 <td id="tdID">
			<input type="text" style="width: 180px;background-color: 	#D9D9DC;text-align: right" autocomplete="off" size="25"  readonly="readonly"
			maxlength="6"  value="<%=contractLegsVb.getContractSequenceNumber()%>"  id="txtContractSequenceNo" disable="disable"  name="contractSequenceNo" class=" x-form-text x-form-field">
		</td>
	</tr>     
	<tr>
		<td nowrap id="tdID"><message:message code="legIndicator" />&nbsp;<span style="color:red;">*</span></td>
		 <td id="tdID">
			<input type="text" style="width: 180px;text-align: right;" autocomplete="off" size="25"  readonly="readonly"
			maxlength="6"  value="<%=contractLegsVb.getLegIndicator()%>"  id="txtLegIndicator" disable="disable"  name="legIndicator" class=" x-form-text x-form-field">
		</td>
		<td nowrap id="tdID"><message:message code="legType" /></td>
		<td nowrap id="tdID">
	       <select class='chosen-select'  name="legType" id="lstLegType" style="width:188px;" disabled="disabled">
	       <option name="legType" value="-1"><message:message code="select" /></option>
	     	  <% for (int Ctr = 0; Ctr < legTypeAC.size(); Ctr++){
	    	   vObjAlphaTab = (AlphaSubTabVb) legTypeAC.get(Ctr);
				
				if (contractLegsVb.getLegType().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
				<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}else{%>
				<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}}%>  
				</select>
		</td>
		
	</tr> 
	<tr>
		<td nowrap id="tdID"><message:message code="nominalValueFcy" /></td>
	 <td id="tdID">
			<input type="text" style="width:180px;text-align: right;" autocomplete="off" size="25"  readonly="readonly"
			maxlength="6"  value="<%=contractLegsVb.getNominalValueFcy()%>"  id="txtNominalValueFcy" disable="disable"  name="normalValueFcy" class=" x-form-text x-form-field">
		</td>
		<td nowrap id="tdID"><message:message code="nominalValueLcy" /></td>
		 <td id="tdID">
			<input type="text" style="width:180px;text-align: right;" autocomplete="off" size="25"  readonly="readonly"
			maxlength="6"  value="<%=contractLegsVb.getNominalValueLcy()%>"  id="txtNormalValueLcy" disable="disable"  name="normalValueLcy" class=" x-form-text x-form-field">
		</td>
	</tr>   
	<tr>
		<td nowrap id="tdID"><message:message code="currency" /></td>
		 <td id="tdID">
			<input type="text" style="width: 180px" autocomplete="off" size="25"  readonly="readonly"
			maxlength="6"  value="<%=contractLegsVb.getCurrency()%>"  id="txtCurrency" disable="disable"  name="currency" class=" x-form-text x-form-field">
		</td>
		
		<td nowrap id="tdID"><message:message code="ccyOtherLeg" /></td>
		 <td id="tdID">
			<input type="text" style="width: 180px;" autocomplete="off" size="25" readonly="readonly"
			onblur="fnEnterOnlyAlpha(event, this);" onkeypress="return fnEnterOnlyAlpha(event,this);"
			maxlength="2" value="<%=contractLegsVb.getCcyOtherLeg()!=null?contractLegsVb.getCcyOtherLeg():""%>" id="txtCcyOtherLeg" disable="disable"  name="ccyOtherLeg" class=" x-form-text x-form-field">
		</td>
	</tr>     
	<tr>
		<td nowrap id="tdID"><message:message code="legMaturityDate" /></td>
		 <td id="tdID">
			<input type="text" style="width: 180px" autocomplete="off" size="25"  readonly="readonly"
			maxlength="6"  value="<%=contractLegsVb.getLegMaturityDate()%>"  id="txtLegMaturityDate" disable="disable"  name="legMaturityDate" class=" x-form-text x-form-field">
		</td>
		<td nowrap id="tdID"><message:message code="nextRepricingDate" /></td>
		 <td id="tdID">
			<input type="text" style="width: 180px" autocomplete="off" size="25"  readonly="readonly"
			maxlength="6"  value="<%=contractLegsVb.getNextRepricingDate()%>"  id="txtNextRepricingDate" disable="disable"  name="nextRepricingDate" class=" x-form-text x-form-field">
		</td>
	</tr>
	
	<tr>
	<td nowrap id="tdID"><message:message code="billingCycle" /></td>
		<td nowrap id="tdID">
	       <select class='chosen-select'  name="billingCycle" id="lstBillingCycle" style="width:188px;" disabled="disabled">
	       <option name="billingCycle" value="-1"><message:message code="select" /></option>
	      <% for (int Ctr = 0; Ctr < billingCycleAC.size(); Ctr++){
	    	   vObjNumTab = (NumSubTabVb) billingCycleAC.get(Ctr);
				
				if (contractLegsVb.getIntPaymentFrequency() == vObjNumTab.getNumSubTab() ){%>
				<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
				<%}else{%>
				<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
				<%}}%>  
				</select>
		</td>
		<td nowrap id="tdID"><message:message code="repricingFrequency" /></td>
		<td nowrap id="tdID">
	       <select class='chosen-select'  name="repricingFrequency" id="lstRepricingFrequency" style="width:188px;" disabled="disabled">
	       <option name="repricingFrequency" value="-1"><message:message code="select" /></option>
	      <% for (int Ctr = 0; Ctr < repringtinFrequencyAC.size(); Ctr++){
	    	   vObjAlphaTab = (AlphaSubTabVb) repringtinFrequencyAC.get(Ctr);
				
				if (contractLegsVb.getRepricingFrequency().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
				<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}else{%>
				<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}}%>  
				</select>
		</td>
	</tr>
	
	<tr>
	<td nowrap id="tdID"><message:message code="fixedFloatingInd" /></td>
		<td nowrap id="tdID">
	       <select class='chosen-select'  name="fixedFloatingInd" id="lstfixedFloatingInd" style="width:188px;" disabled="disabled">
	       <option name="fixedFloatingInd" value="-1"><message:message code="select" /></option>
	      <% for (int Ctr = 0; Ctr < fixedFloatingAC.size(); Ctr++){
	    	   vObjAlphaTab = (AlphaSubTabVb) fixedFloatingAC.get(Ctr);
				
				if (contractLegsVb.getFixedFloatingInd().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
				<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}else{%>
				<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}}%>  
				</select>
		</td>
		<td nowrap id="tdID"><message:message code="interestBasis" /></td>
		<td nowrap id="tdID">
	       <select class='chosen-select'  name="interestBasis" id="lstinterestBasis" style="width:188px;" disabled="disabled">
	       <option name="interestBasis" value="-1"><message:message code="select" /></option>
				<% for (int Ctr = 0; Ctr < interestBasisAC.size(); Ctr++){
				vObjNumTab = (NumSubTabVb) interestBasisAC.get(Ctr);
				if (contractLegsVb.getInterestBasis()== vObjNumTab.getNumSubTab()){%>
				<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
				<%}else{%>
				<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
				<%}}%>
				
				</select>
		</td>
	</tr>
<tr>
		<td nowrap id="tdID"><message:message code="legInterestRate" /></td>
		 <td id="tdID">
			<input type="text" style="width: 180px; text-align:right" autocomplete="off" size="25"  readonly="readonly"
			maxlength="6"  value="<%=contractLegsVb.getLegInterestRate()%>"  id="txtLegInterestRate" disable="disable"  name="legInterestRate" class=" x-form-text x-form-field">
		</td>
		<td nowrap id="tdID"><message:message code="couponRate" /></td>
		 <td id="tdID">
			<input type="text" style="width: 180px; text-align:right" autocomplete="off" size="25"  readonly="readonly"
			maxlength="6"  value="<%=contractLegsVb.getCouponRate()%>"  id="txtCouponRate" disable="disable"  name="couponRate" class=" x-form-text x-form-field">
		</td>
	</tr>	
	<tr>
		<td nowrap id="tdID"><message:message code="spotRateCcyBoughtSold" /></td>
		 <td id="tdID">
			<input type="text" style="width: 180px; text-align:right" autocomplete="off" size="25"  readonly="readonly"
			maxlength="6"  value="<%=contractLegsVb.getSpotRateCcyBoughtSold()%>"  id="txtSpotRateCcyBoughtSold" disable="disable"  name="spotRateCcyBoughtSold" class=" x-form-text x-form-field">
		</td>
	</tr>	
	</tbody>
	</table>
	</div>
	</FORM>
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
