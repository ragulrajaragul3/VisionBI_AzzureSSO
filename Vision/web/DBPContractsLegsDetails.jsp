<%@page import="com.vision.vb.AccountsVb"%>
<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@include file="taglib_includes.jsp" %>
<%@include file="MagnifierFunction.jsp"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
 <%@page import="com.vision.util.Constants"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.wb.MenuWb"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.vb.DBPContractsLegsVb"%>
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
  	ArrayList<DBPContractsLegsVb> dbpContractsLegsList     = null;
  	String strMakerName       = "";
	String strVerifierName    = "";
	NumSubTabVb vObjNumTab   = null;
	DBPContractsLegsVb dbpContractsLegsVb = null;
	ExceptionCode exceptionCode = null;
	ArrayList fixedFloatingAC = null;
 	ArrayList repringtinFrequencyAC = null;
 	ArrayList legTypeAC = null;
 	ArrayList interestBasisAC = null;
 	ArrayList<NumSubTabVb> billingCycleAC = null;
	ArrayList<AlphaSubTabVb> dbpStatusAC = null;
	AlphaSubTabVb vObjAlphaTab = null;
	int queryPopupLength = -1;
	if(httpses.getAttribute("DetailsExceptionCode")!=null){
		exceptionCode = (ExceptionCode)httpses.getAttribute("DetailsExceptionCode");
		dbpContractsLegsVb = (DBPContractsLegsVb)exceptionCode.getOtherInfo();
		actionType = exceptionCode.getActionType();
		List list = (ArrayList)exceptionCode.getRequest();
		List list1 = (ArrayList)exceptionCode.getResponse();
		if(list1 != null && list1.size()>0)
			dbpContractsLegsVb = (DBPContractsLegsVb)list1.get(0);
		else
			dbpContractsLegsVb = new DBPContractsLegsVb();
		if (list != null && list.size()>0){
			interestBasisAC = (ArrayList) list.get(0);
			billingCycleAC = (ArrayList) list.get(1);
			fixedFloatingAC = (ArrayList) list.get(2);
			repringtinFrequencyAC = (ArrayList) list.get(3);
			legTypeAC = (ArrayList) list.get(4);
			dbpStatusAC = (ArrayList) list.get(5);
			ExceptionCode expCode = (ExceptionCode) list.get(6);
			dbpContractsLegsList =  (ArrayList)expCode.getResponse();
		}		
	}
%>
<script src="js/jquery-ui.js"></script>
<script>
$( "#lightcontentSelection" ).draggable({ handle: ".wowwindow-controlbar" });
screenVerificationReqd = '<%=dbpContractsLegsVb.isVerificationRequired()%>';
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
    strInnerHtml = "<select class='chosen-select' style='width:100%' name='lstDbpGlMappingsStatus"+ intIndex + "'  id='lstDbpGlMappingsStatus"+ intIndex + "' size=1 disabled='true'>";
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
	if(errorCode=='005-FFI'){   //Head Count Type
		hilightComboClass("lstfixedFloatingInd");
	}else{
		unHilightComboClass("lstfixedFloatingInd");
	}
	if(errorCode=='008-INB'){//
		hilightComboClass("lstInterestBasis");  		
	}else{
		unHilightComboClass("lstInterestBasis");  
	}
	if(errorCode=='005-RPF'){//
		hilightComboClass("lstRepricingFrequency");
	}else{
		unHilightComboClass("lstRepricingFrequency");
	}
	if(errorCode=='008-IPF'){//
		hilightComboClass("lstBillingCycle");
	}else{
		unHilightComboClass("lstBillingCycle");
	}
	if(errorCode=='005-LTY'){//
		hilightComboClass("lstLegType");
	}else{
		unHilightComboClass("lstLegType");
	}
	if(errorCode=='032'){//
		document.getElementById('txtCurrency').className ="highlightOnHover";  		
	}else{
		document.getElementById('txtCurrency').className =" x-form-text x-form-field";
	}
	if(errorCode=='032-COL'){//
		document.getElementById('txtCcyOtherLeg').className ="highlightOnHover";  		
	}else{
		document.getElementById('txtCcyOtherLeg').className =" x-form-text x-form-field";
	}
}
</script>
<div class="wowwindow-controlbar">
	<div class="close" style="cursor:pointer;margin-top:5px;" onClick="fnClose();"></div>
	<div class="wowwindow-title"><message:message code="dbpContractsLegsDetails" /></div>
 </div>
 <div class="slidingDivSelection" style="display: block;width: 100%;height: 650px;position: 5px;overflow: auto;border-color: #34549A;border:none !important;">
<form method="POST" name="frmDBPAccountsDetails" id="frmDBPAccountsDetails" width="100%">
	<input type="hidden" name="txtSelectedErrorCode" id="txtSelectedErrorCode" value=""/>
	<input type="hidden" name="txtChildRecodCount" id="txtChildRecodCount" value="<%=(dbpContractsLegsList!=null && dbpContractsLegsList.size()>0?dbpContractsLegsList.size():1)%>"/>
   
    <table class="display" id="gridtableDetailsID" style="width: 98%; margin-left: 10px; margin-right: 10px;">
           <thead>
               <tr>
			<th style="width: 15%" class="ui-state-default" nowrap><message:message code="errorCodes"/>&nbsp;<span style="color:red;">*</span></th>
			<th style="width: 45%" class="ui-state-default" nowrap><message:message code="description"/></th>
			<th style="width: 15%" class="ui-state-default" nowrap><message:message code="originalValue"/></th>
			<th style="width: 20%" class="ui-state-default" nowrap><message:message code="status"/></th>
               </tr>
           </thead>
		<tbody></tbody>
	</table>
<script>
<%
 if(actionType.equalsIgnoreCase("Clear") == false && (dbpContractsLegsList !=null && dbpContractsLegsList.size() > 0 )){%>
	<%int intidx = 0;
	for(DBPContractsLegsVb dbpAccountsTempVb : dbpContractsLegsList){%>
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
	<tr>
		<td nowrap id="tdID"><message:message code="contractSequenceNo" />&nbsp;<span style="color:red;">*</span></td>
		 <td id="tdID">
			<input type="text" style="width: 180px;background-color: 	#D9D9DC;text-align: right" autocomplete="off" size="25"  readonly="readonly"
			maxlength="6"  value="<%=dbpContractsLegsVb.getContractSeqNumber()%>"  id="txtContractSequenceNo" disable="disable"  name="contractSequenceNo" class=" x-form-text x-form-field">
		</td>
	</tr>     
	<tr>
		<td nowrap id="tdID"><message:message code="legIndicator" />&nbsp;<span style="color:red;">*</span></td>
		 <td id="tdID">
			<input type="text" style="width: 180px; text-align: right;" autocomplete="off" size="25"  readonly="readonly"
			maxlength="6"  value="<%=dbpContractsLegsVb.getLegIndicator()%>"  id="txtLegIndicator" disable="disable"  name="legIndicator" class=" x-form-text x-form-field">
		</td>
		<td nowrap id="tdID"><message:message code="legType" /></td>
		<td nowrap id="tdID">
	       <select class='chosen-select' disabled="true"  name="legType" id="lstLegType" style="width:188px;">
	       <option   name="legType" value="-1"><message:message code="select" /></option>
	     	  <% for (Ctr = 0; Ctr < legTypeAC.size(); Ctr++){
	    	   vObjAlphaTab = (AlphaSubTabVb) legTypeAC.get(Ctr);
				
				if (dbpContractsLegsVb.getLegType().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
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
			maxlength="6"  value="<%=dbpContractsLegsVb.getNominalValueFcy()%>"  id="txtNominalValueFcy" disable="disable"  name="normalValueFcy" class=" x-form-text x-form-field">
		</td>
		<td nowrap id="tdID"><message:message code="nominalValueLcy" /></td>
		 <td id="tdID">
			<input type="text" style="width:180px;text-align: right;" autocomplete="off" size="25"  readonly="readonly"
			maxlength="6"  value="<%=dbpContractsLegsVb.getNominalValueLcy()%>"  id="txtNormalValueLcy" disable="disable"  name="normalValueLcy" class=" x-form-text x-form-field">
		</td>
	</tr>   
	<tr>
		<td nowrap id="tdID"><message:message code="currency" /></td>
		 <td id="tdID">
			<input type="text" style="width: 180px" autocomplete="off" size="25"  readonly="readonly"
			maxlength="6"  value="<%=dbpContractsLegsVb.getCurrency()%>"  id="txtCurrency" disable="disable"  name="currency" class=" x-form-text x-form-field">
		</td>
		
		<td nowrap id="tdID"><message:message code="ccyOtherLeg" /></td>
		 <td id="tdID">
			<input type="text" style="width: 180px;" autocomplete="off" size="25" readonly="readonly"
			onblur="fnEnterOnlyAlpha(event, this);" onkeypress="return fnEnterOnlyAlpha(event,this);"
			maxlength="2" value="<%=dbpContractsLegsVb.getCcyOtherLeg()%>" id="txtCcyOtherLeg" disable="disable"  name="ccyOtherLeg" class=" x-form-text x-form-field">
		</td>
	</tr>     
	<tr>
		<td nowrap id="tdID"><message:message code="legMaturityDate" /></td>
		 <td id="tdID">
			<input type="text" style="width: 180px" autocomplete="off" size="25"  readonly="readonly"
			maxlength="6"  value="<%=dbpContractsLegsVb.getLegMaturityDate()%>"  id="txtLegMaturityDate" disable="disable"  name="legMaturityDate" class=" x-form-text x-form-field">
		</td>
		<td nowrap id="tdID"><message:message code="nextRepricingDate" /></td>
		 <td id="tdID">
			<input type="text" style="width: 180px" autocomplete="off" size="25"  readonly="readonly"
			maxlength="6"  value="<%=dbpContractsLegsVb.getNextRepricingDate()%>"  id="txtNextRepricingDate" disable="disable"  name="nextRepricingDate" class=" x-form-text x-form-field">
		</td>
	</tr>
	
	<tr>
	<td nowrap id="tdID"><message:message code="billingCycle" /></td>
		<td nowrap id="tdID">
	       <select class='chosen-select' disable="disable"  name="billingCycle" id="lstBillingCycle" style="width:188px;" disabled="disabled">
	       <option   name="billingCycle" value="-1"><message:message code="select" /></option>
	       <% for (NumSubTabVb  numSubTabVb : billingCycleAC){
				if (dbpContractsLegsVb.getIntPaymentFrequency() == numSubTabVb.getNumSubTab()){%>
				<option Selected value = "<%=numSubTabVb.getNumSubTab()%>" >  <%=numSubTabVb.getDescription().trim()%></option>
				<%}else{%>
				<option value = "<%=numSubTabVb.getNumSubTab()%>" >  <%=numSubTabVb.getDescription().trim()%></option>
				<%}}%> 
				</select>
		</td>
		<td nowrap id="tdID"><message:message code="repricingFrequency" /></td>
		<td nowrap id="tdID">
	       <select class='chosen-select' disable="disable"  name="repricingFrequency" id="lstRepricingFrequency" style="width:188px;" disabled="disabled">
	       <option   name="repricingFrequency" value="-1"><message:message code="select" /></option>
	      <% for (Ctr = 0; Ctr < repringtinFrequencyAC.size(); Ctr++){
	    	   vObjAlphaTab = (AlphaSubTabVb) repringtinFrequencyAC.get(Ctr);
				if (dbpContractsLegsVb.getRepricingFrequency().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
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
	       <select class='chosen-select' disable="disable"  name="fixedFloatingInd" id="lstfixedFloatingInd" style="width:188px;" disabled="disabled">
	       <option   name="fixedFloatingInd" value="-1"><message:message code="select" /></option>
	      <% for (Ctr = 0; Ctr < fixedFloatingAC.size(); Ctr++){
	    	   vObjAlphaTab = (AlphaSubTabVb) fixedFloatingAC.get(Ctr);
				
				if (dbpContractsLegsVb.getFixedFloatingInd().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
				<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}else{%>
				<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}}%>  
				</select>
		</td>
		<td nowrap id="tdID"><message:message code="interestBasis" /></td>
		<td nowrap id="tdID">
	       <select class='chosen-select' disable="disable"  name="interestBasis" id="lstInterestBasis" style="width:188px;" disabled="disabled">
	       <option   name="interestBasis" value="-1"><message:message code="select" /></option>
				<% for (Ctr = 0; Ctr < interestBasisAC.size(); Ctr++){
				vObjNumTab = (NumSubTabVb) interestBasisAC.get(Ctr);
				if (dbpContractsLegsVb.getInterestBasis()== vObjNumTab.getNumSubTab()){%>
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
			maxlength="6"  value="<%=dbpContractsLegsVb.getLegInterestRate()%>"  id="txtLegInterestRate" disable="disable"  name="legInterestRate" class=" x-form-text x-form-field">
		</td>
		<td nowrap id="tdID"><message:message code="couponRate" /></td>
		 <td id="tdID">
			<input type="text" style="width: 180px; text-align:right" autocomplete="off" size="25"  readonly="readonly"
			maxlength="6"  value="<%=dbpContractsLegsVb.getCouponRate()%>"  id="txtCouponRate" disable="disable"  name="couponRate" class=" x-form-text x-form-field">
		</td>
	</tr>	
	<tr>
		<td nowrap id="tdID"><message:message code="spotRateCcyBoughtSold" /></td>
		 <td id="tdID">
			<input type="text" style="width: 180px; text-align:right" autocomplete="off" size="25"  readonly="readonly"
			maxlength="6"  value="<%=dbpContractsLegsVb.getSpotRateCcyBoughtSold()%>"  id="txtSpotRateCcyBoughtSold" disable="disable"  name="spotRateCcyBoughtSold" class=" x-form-text x-form-field">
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
