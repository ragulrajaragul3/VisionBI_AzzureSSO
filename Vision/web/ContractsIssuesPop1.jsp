<%@page import="com.vision.util.ValidationUtil"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.wb.ContractsWb"%>
<%@page import="com.vision.vb.ContractIssuesVb"%>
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
	NumSubTabVb vObjNumTab   = null;
 	ArrayList couponFrequencyAC = null;
 	ArrayList issueTypeAC = null;
 	ArrayList issueCategoryAC = null;
 	ArrayList quotedUnquotedAC = null;
 	ArrayList issuePortfolioAC = null;
 	ArrayList issueGovtNonGovtAC = null;
 	ArrayList issueMarketTypeAC = null;
 	ArrayList couponIndexAC = null;
 	ArrayList issueAttribute1AC = null;
 	ArrayList issueAttribute2AC = null;
 	ArrayList interestBasisAC = null;
 	ArrayList contractIssuesAC = null;
 	String IssueId= "";
 	ContractIssuesVb contractIssuesVb = new ContractIssuesVb();
 	if (request.getAttribute("contractIssueResult") != null){
		List list = (ArrayList)request.getAttribute("contractIssueResult");
		if (list != null && list.size()>0){
			couponFrequencyAC = (ArrayList) list.get(0);
			issueTypeAC = (ArrayList) list.get(1);
			issueCategoryAC = (ArrayList) list.get(2);
			quotedUnquotedAC = (ArrayList) list.get(3);
			issuePortfolioAC = (ArrayList) list.get(4); 
			issueGovtNonGovtAC = (ArrayList) list.get(5);
			issueMarketTypeAC = (ArrayList) list.get(6);
			couponIndexAC = (ArrayList) list.get(7);
			issueAttribute1AC = (ArrayList) list.get(8);
			issueAttribute2AC = (ArrayList) list.get(9);
			interestBasisAC = (ArrayList) list.get(10);
			ArrayList contractIssuesTemp = (ArrayList)list.get(11);
			if(contractIssuesTemp != null && contractIssuesTemp.size() > 0) {
				contractIssuesVb = (ContractIssuesVb) contractIssuesTemp.get(0);
			}
		}
	}
 	if (request.getAttribute("exceptionIssueId") != null){
 		ExceptionCode excepCode = (ExceptionCode)request.getAttribute("exceptionIssueId");
 	 	IssueId = (String) excepCode.getRequest(); 		
 	}
%>
<script>
function fnAppValidToSubmit(){
	var intCount =document.frmContractIssues.elements.length;
	for(var intLoop = 0; intLoop < intCount; intLoop++){
		if (document.frmContractIssues.elements[intLoop].checked == true &&
			document.frmContractIssues.elements[intLoop].disabled == false){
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
	<div class="wowwindow-title"><message:message code="contractIssues" /></div>
</div> 
	<div style="height: 100%;overflow: auto; padding-bottom: 10px; border-bottom: 1px solid #ccc;">
<FORM NAME="frmContractIssues" METHOD="POST" id="frmContractIssues">
<div class="slidingDivdialog1" style="display: block;width: 100%; height: 490px;">
<table id="tableID" width="100%">
	<tbody>
	<tr>
		<td nowrap id="tdID"><message:message code="issueId" />&nbsp;<span style="color:red;">*</span></td>
		 <td id="tdID">
			<input type="text" style="width: 180px;background-color: 	#D9D9DC;" autocomplete="off" size="25"  readonly="readonly"
			maxlength="6"  value="<%=IssueId%>"  id="txtIssueId" disable="disable"  name="issueId" class=" x-form-text x-form-field">
		</td>
		
		<td nowrap id="tdID"><message:message code="issueCcy" /></td>
		 <td id="tdID">
			<input type="text" style="width: 180px;text-transform: uppercase;" autocomplete="off" size="25" readonly="readonly"
			onblur="fnEnterOnlyAlpha(event, this);" onkeypress="return fnEnterOnlyAlpha(event,this);"
			maxlength="2" value="<%=contractIssuesVb.getIssueCcy()%>" id="txtIssueCcy" disable="disable"  name="issueCcy" class=" x-form-text x-form-field">
		</td>
	</tr>     
	<tr>
		<td nowrap id="tdID"><message:message code="issueshortName" /></td>
		 <td id="tdID">
			<input type="text" style="width: 180px" autocomplete="off" size="25"  readonly="readonly"
			maxlength="6"  value="<%=contractIssuesVb.getIssueShortName()%>"  id="txtIssueShortName" disable="disable"  name="issueShortName" class=" x-form-text x-form-field">
		</td>
		
		<td nowrap id="tdID"><message:message code="issueName" /></td>
		 <td id="tdID">
			<input type="text" style="width: 180px;text-transform: uppercase;" autocomplete="off" size="25" readonly="readonly"
			onblur="fnEnterOnlyAlpha(event, this);" onkeypress="return fnEnterOnlyAlpha(event,this);"
			maxlength="2" value="<%=contractIssuesVb.getIssueName()%>" id="txtIssueName" disable="disable"  name="issueName" class=" x-form-text x-form-field">
		</td>
	</tr> 
	<tr>
		<td nowrap id="tdID"><message:message code="issueType" /></td>
		<td nowrap id="tdID">
	       <select class='chosen-select'  name="issueType" id="lstIssueType" style="width:188px;" disabled="disabled">
	       <option name="issueType" value="-1"><message:message code="select" /></option>
	     	  <% for (int Ctr = 0; Ctr < issueTypeAC.size(); Ctr++){
	    	   vObjAlphaTab = (AlphaSubTabVb) issueTypeAC.get(Ctr);
				
				if (contractIssuesVb.getIssueType().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
				<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}else{%>
				<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}}%>  
				</select>
		</td>
		<td nowrap id="tdID"><message:message code="issueCategory" /></td>
		<td nowrap id="tdID">
	       <select class='chosen-select' name="issueCategory" id="lstIssueCategory" style="width:188px;" disabled="disabled">
	       <option name="issueCategory" value="-1"><message:message code="select" /></option>
	       <% for (int Ctr = 0; Ctr < issueCategoryAC.size(); Ctr++){
	    	   vObjAlphaTab = (AlphaSubTabVb) issueCategoryAC.get(Ctr);
				
				if (contractIssuesVb.getIssueCategory().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
				<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}else{%>
				<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}}%>  
				</select>
		</td>
	</tr>   
	<tr>
		<td nowrap id="tdID"><message:message code="issueDate" /></td>
		 <td id="tdID">
			<input type="text" style="width: 180px" autocomplete="off" size="25"  readonly="readonly"
			maxlength="6"  value="<%=contractIssuesVb.getIssueDate()%>"  id="txtIssueDate" disable="disable"  name="issueDate" class=" x-form-text x-form-field">
		</td>
		
		<td nowrap id="tdID"><message:message code="issueMaturityDate" /></td>
		 <td id="tdID">
			<input type="text" style="width: 180px;text-transform: uppercase;" autocomplete="off" size="25" readonly="readonly"
			onblur="fnEnterOnlyAlpha(event, this);" onkeypress="return fnEnterOnlyAlpha(event,this);"
			maxlength="2" value="<%=contractIssuesVb.getIssueMaturityDate()%>" id="txtIssueMaturityDate" disable="disable"  name="issueMaturityDate" class=" x-form-text x-form-field">
		</td>
	</tr>     
	<tr>
		<td nowrap id="tdID"><message:message code="issueCode" /></td>
		 <td id="tdID">
			<input type="text" style="width: 180px" autocomplete="off" size="25"  readonly="readonly"
			maxlength="6"  value="<%=contractIssuesVb.getIssuerCode()%>"  id="txtIssuerCode" disable="disable"  name="issuerCode" class=" x-form-text x-form-field">
		</td>
		<td nowrap id="tdID"><message:message code="quotedUnquoted1" /></td>
		<td nowrap id="tdID">
	       <select  class='chosen-select'  name="quotedUnquoted" id="lstquotedUnquotedContracts" style="width:188px;" disabled="disabled">
	       <option name="quotedUnquoted" value="-1"><message:message code="select" /></option>
	       <% for (int Ctr = 0; Ctr < quotedUnquotedAC.size(); Ctr++){
	    	   vObjAlphaTab = (AlphaSubTabVb) quotedUnquotedAC.get(Ctr);
				
				if (contractIssuesVb.getQuotedUnquoted().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
				<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}else{%>
				<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}}%>  
				</select>
		</td>
	</tr>
	
	<tr>
	<td nowrap id="tdID"><message:message code="couponIndex" /></td>
		<td nowrap id="tdID">
	       <select class='chosen-select'  name="couponIndex" id="lstCouponIndex" style="width:188px;" disabled="disabled">
	       <option name="couponIndex" value="-1"><message:message code="select" /></option>
	      <% for (int Ctr = 0; Ctr < couponIndexAC.size(); Ctr++){
	    	   vObjAlphaTab = (AlphaSubTabVb) couponIndexAC.get(Ctr);
				
				if (contractIssuesVb.getCouponIndex().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
				<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}else{%>
				<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}}%>  
				</select>
		</td>
	</tr>
	
	<tr>
		<td nowrap id="tdID"><message:message code="couponRate" /></td>
		 <td id="tdID">
			<input type="text" style="width: 180px; text-align: right" autocomplete="off" size="25"  readonly="readonly"
			maxlength="6"  value="<%=contractIssuesVb.getCouponRate()%>"  id="txtCouponRate" disable="disable"  name="couponRate" class=" x-form-text x-form-field">
		</td>
		<td nowrap id="tdID"><message:message code="couponFrequency" /></td>
		<td nowrap id="tdID">
	       <select  class='chosen-select'  name="couponFrequency" id="lstCouponFrequency" style="width:188px;" disabled="disabled">
	       <option name="couponFrequency" value="-1"><message:message code="select" /></option>
	       <% for (int Ctr = 0; Ctr < couponFrequencyAC.size(); Ctr++){
	    	   vObjAlphaTab = (AlphaSubTabVb) couponFrequencyAC.get(Ctr);
				
				if (contractIssuesVb.getCouponFrequency().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
				<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}else{%>
				<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}}%>  
				</select>
		</td>
	</tr>
<tr>
		<td nowrap id="tdID"><message:message code="nextCouponDate" /></td>
		 <td id="tdID">
			<input type="text" style="width: 180px" autocomplete="off" size="25"  readonly="readonly"
			maxlength="6"  value="<%=contractIssuesVb.getNextCouponDate()%>"  id="txtNextCouponDate" disable="disable"  name="nextCouponDate" class=" x-form-text x-form-field">
		</td>
		<td nowrap id="tdID"><message:message code="lastCouponDate" /></td>
		<td nowrap id="tdID">
					<input type="text" style="width: 180px" autocomplete="off" size="25"  readonly="readonly"
					maxlength="6"  value="<%=contractIssuesVb.getLastCouponDate()%>"  id="txtNextCouponDate" disable="disable" name="nextCouponDate" class=" x-form-text x-form-field">
		</td>
	</tr>	

<tr>
<td nowrap id="tdID"><message:message code="issuePortfolioType" /></td>
		<td nowrap id="tdID">
	       <select class='chosen-select' name="issuePortfolioType" id="lstIssuePortfolioType" style="width:188px;" disabled="disabled">
	       <option name="issuePortfolioType" value="-1"><message:message code="select" /></option>
	     <% for (int Ctr = 0; Ctr < issuePortfolioAC.size(); Ctr++){
	    	   vObjAlphaTab = (AlphaSubTabVb) issuePortfolioAC.get(Ctr);
				
				if (contractIssuesVb.getIssuePortfolioType().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
				<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}else{%>
				<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}}%>  
				</select>
		</td>
		
		<td nowrap id="tdID"><message:message code="IssueGovtNongov" /></td>
		<td nowrap id="tdID">
	       <select class='chosen-select' name="issueGovtNongov" id="lstIssueGovtNongov" style="width:188px;" disabled="disabled">
	       <option name="issueGovtNongov" value="-1"><message:message code="select" /></option>
	     <% for (int Ctr = 0; Ctr < issueGovtNonGovtAC.size(); Ctr++){
	    	   vObjAlphaTab = (AlphaSubTabVb) issueGovtNonGovtAC.get(Ctr);
				
				if (contractIssuesVb.getIssueGovtNongov().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
				<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}else{%>
				<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}}%>  
				</select>
		</td>
	</tr>	
<tr>
		<td nowrap id="tdID"><message:message code="issueMarketType" /></td>
		<td nowrap id="tdID">
	       <select class='chosen-select'  name="issueMarketType" id="lstIssueMarketType" style="width:188px;" disabled="disabled">
	       <option name="issueMarketType" value="-1"><message:message code="select" /></option>
	      <% for (int Ctr = 0; Ctr < issueMarketTypeAC.size(); Ctr++){
	    	   vObjAlphaTab = (AlphaSubTabVb) issueMarketTypeAC.get(Ctr);
				
				if (contractIssuesVb.getIssueMarketType().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
				<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}else{%>
				<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}}%>  
				</select>
		</td>
		
				<td nowrap id="tdID"><message:message code="guarantor" /></td>
		 <td id="tdID">
			<input type="text" style="width: 180px" autocomplete="off" size="25"  readonly="readonly"
			maxlength="6"  value="<%=contractIssuesVb.getGuarantor()%>"  id="txtGuarantor" disable="disable"  name="guarantor" class=" x-form-text x-form-field">
		</td>
	</tr>	
<tr>
<td nowrap id="tdID"><message:message code="accrualBasis" /></td>
		<td nowrap id="tdID">
	       <select class='chosen-select' name=accrualBasis id="lstAccrualBasis" style="width:188px;" disabled="disabled">
	       <option name="accrualBasis" value="-1"><message:message code="select" /></option>
	       <% for (int Ctr = 0; Ctr < interestBasisAC.size(); Ctr++){
	    	   vObjNumTab = (NumSubTabVb) interestBasisAC.get(Ctr);			
				if (contractIssuesVb.getAccrualBasis()== (vObjNumTab.getNumSubTab())){%>
				<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
				<%}else{%>
				<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
				<%}}%>  
				</select>
		</td>
			<td nowrap id="tdID"><message:message code="yieldBasis" /></td>
		 <td id="tdID">
			<input type="text" style="width: 180px; text-align: right" autocomplete="off" size="25"  readonly="readonly"
			maxlength="6"  value="<%=contractIssuesVb.getYieldBasis()%>"  id="txtYieldBasis" disable="disable"  name="yieldBasis" class=" x-form-text x-form-field">
		</td>
	</tr>	

<tr>
<td nowrap id="tdID"><message:message code="issueAttribute1" /></td>
		<td nowrap id="tdID">
	       <select class='chosen-select' name="issueAttribute1" id="lstIssueAttribute1" style="width:188px;" disabled="disabled">
	       <option name="issueAttribute1" value="-1"><message:message code="select" /></option>
	     <% for (int Ctr = 0; Ctr < issueAttribute1AC.size(); Ctr++){
	    	   vObjAlphaTab = (AlphaSubTabVb) issueAttribute1AC.get(Ctr);
				
				if (contractIssuesVb.getIssueAttribute1().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
				<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}else{%>
				<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}}%>  
				</select>
		</td>
		
		<td nowrap id="tdID"><message:message code="issueAttribute2" /></td>
		<td nowrap id="tdID">
	       <select class='chosen-select' name="issueAttribute2" id="lstIssueAttribute2" style="width:188px;" disabled="disabled">
	       <option name="issueAttribute2" value="-1"><message:message code="select" /></option>
	      <% for (int Ctr = 0; Ctr < issueAttribute2AC.size(); Ctr++){
	    	   vObjAlphaTab = (AlphaSubTabVb) issueAttribute2AC.get(Ctr);
				
				if (contractIssuesVb.getIssueAttribute2().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
				<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}else{%>
				<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}}%>  
				</select>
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
