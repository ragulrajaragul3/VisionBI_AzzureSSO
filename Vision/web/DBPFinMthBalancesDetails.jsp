<%@page import="com.vision.vb.AccountsVb"%>
<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@include file="taglib_includes.jsp" %>
<%@include file="MagnifierFunction.jsp"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
 <%@page import="com.vision.util.Constants"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.wb.MenuWb"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.vb.DBPFinMthBalancesVb"%>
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
  	ArrayList<DBPFinMthBalancesVb> dbpFinMthBalancesList     = null;
  	String strMakerName       = "";
	String strVerifierName    = "";
	NumSubTabVb vObjNumTab   = null;
	DBPFinMthBalancesVb dbpFinMthBalancesVb = null;
	ExceptionCode exceptionCode = null;
	ArrayList accrualStatusAC= null;
	ArrayList sourceIdAC= null;
	ArrayList recordTypeAC= null;
	ArrayList visionSbuAC= null;
	ArrayList<AlphaSubTabVb> dbpStatusAC = null;
	AlphaSubTabVb vObjAlphaTab = null;
	int queryPopupLength = -1;
	if(httpses.getAttribute("DetailsExceptionCode")!=null){
		exceptionCode = (ExceptionCode)httpses.getAttribute("DetailsExceptionCode");
		dbpFinMthBalancesVb = (DBPFinMthBalancesVb)exceptionCode.getOtherInfo();
		actionType = exceptionCode.getActionType();
		List list = (ArrayList)exceptionCode.getRequest();
		List list1 = (ArrayList)exceptionCode.getResponse();
		if(list1 != null && list1.size()>0)
			dbpFinMthBalancesVb = (DBPFinMthBalancesVb)list1.get(0);
		else
			dbpFinMthBalancesVb = new DBPFinMthBalancesVb();
		if (list != null && list.size()>0){
			visionSbuAC = (ArrayList) list.get(0);
			accrualStatusAC = (ArrayList) list.get(1);
			sourceIdAC = (ArrayList) list.get(2);
			recordTypeAC = (ArrayList) list.get(3);
			dbpStatusAC = (ArrayList) list.get(4);
			ExceptionCode expCode = (ExceptionCode) list.get(5);
			dbpFinMthBalancesList =  (ArrayList)expCode.getResponse();
		}		
	}
%>
<script src="js/jquery-ui.js"></script>
<script>
$( "#lightcontentSelection" ).draggable({ handle: ".wowwindow-controlbar" });
screenVerificationReqd = '<%=dbpFinMthBalancesVb.isVerificationRequired()%>';
actionType = '<%=actionType%>';
window.history.forward(-1);
var ajx_req1;
function createControls1(intVal){
    for(intIndex = 0; intIndex < intVal; intIndex++){
           addControls1(intIndex);
    }
}
function fnChangedRecordDeatils(intRecordno) {
	document.getElementById("chkDetails"+intRecordno).checked = true;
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
    td3.innerHTML= "<input class='x-form-text x-form-field' type='text' name='txtOriginalValueDetails"+ intIndex + "' id='txtOriginalValueDetails"+ intIndex + "' value='' style='width:95%; text-transform: uppercase;' size=100 maxlength=10 readonly='readonly'/>";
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
	if(errorCode=='074'){ 
		document.getElementById('txtCustomerId').className="highlightOnHover";
	}else{
		document.getElementById('txtCustomerId').className=" x-form-text x-form-field";
	}
	if(errorCode=='658'){
		document.getElementById('txtCustomerIdMgt').className="highlightOnHover";
	}else{
		document.getElementById('txtCustomerIdMgt').className=" x-form-text x-form-field";
	}
	if(errorCode=='252'){
		document.getElementById('txtGLEnrichId').className="highlightOnHover";
	}else{
		document.getElementById('txtGLEnrichId').className=" x-form-text x-form-field";
	}
	if(errorCode=='257-ACC'){
		document.getElementById('txtContractId').className="highlightOnHover";
	}else{
		document.getElementById('txtContractId').className=" x-form-text x-form-field";
	}
	if(errorCode=='005-MSU'){
		hilightComboClass("lstVisionSbu");
	}else{
		unHilightComboClass("lstVisionSbu");
	}
	if(errorCode=='170-BSGL'){
		document.getElementById('txtBsGl').className="highlightOnHover";
	}else{
		document.getElementById('txtBsGl').className=" x-form-text x-form-field";
	}
	if(errorCode=='170-PLGL'){
		document.getElementById('txtPlGl').className="highlightOnHover";
	}else{
		document.getElementById('txtPlGl').className=" x-form-text x-form-field";
	}
	if(errorCode=='617'){
		document.getElementById('txtVisionOuc').className="highlightOnHover";
	}else{
		document.getElementById('txtVisionOuc').className=" x-form-text x-form-field";
	}
	if(errorCode=='032-'){
		document.getElementById('txtMisCurrency').className="highlightOnHover";
	}else{
		document.getElementById('txtMisCurrency').className=" x-form-text x-form-field";
	}
	if(errorCode=='617-OOU'){
		document.getElementById('txtOriginalOuc').className="highlightOnHover";
	}else{
		document.getElementById('txtOriginalOuc').className=" x-form-text x-form-field";
	}
	if(errorCode=='155'){
		document.getElementById('txtPoolCode').className="highlightOnHover";
	}else{
		document.getElementById('txtPoolCode').className=" x-form-text x-form-field";
	}
	if(errorCode=='008-SID'){
		hilightComboClass("lstSourceId");
	}else{
		unHilightComboClass("lstSourceId");
	}
	if(errorCode=='008-RCT'){
		hilightComboClass("lstRecordType");
	}else{
		unHilightComboClass("lstRecordType");
	}
	if(errorCode=='253'){
		document.getElementById('txtCreditLine').className="highlightOnHover";
	}else{
		document.getElementById('txtCreditLine').className=" x-form-text x-form-field";
	}
	if(errorCode=='223'){
		document.getElementById('txtAccountOfficer').className="highlightOnHover";
	}else{
		document.getElementById('txtAccountOfficer').className=" x-form-text x-form-field";
	}
}
</script>
<div class="wowwindow-controlbar">
	<div class="close" style="cursor:pointer;margin-top:5px;" onClick="fnClose();"></div>
	<div class="wowwindow-title" ><message:message code="dbpFinMthBalancesDetails" /></div>
 </div>
 <div class="slidingDivSelection" style="display: block;width: 100%;height: 650px;position: 5px;overflow: auto;border-color: #34549A;border:none !important;">
<form method="POST" name="frmDBPFinMthBalancesDetails" id="frmDBPFinMthBalancesDetails" width="100%">
	<input type="hidden" name="txtSelectedErrorCode" id="txtSelectedErrorCode" value=""/>
	<input type="hidden" name="txtChildRecodCount" id="txtChildRecodCount" value="<%=(dbpFinMthBalancesList!=null && dbpFinMthBalancesList.size()>0?dbpFinMthBalancesList.size():1)%>"/>
   
    <table class="display" id="gridtableDetailsID" style="width: 98%; margin-left: 10px; margin-right: 10px;">
           <thead>
               <tr>
			<th style="width: 15%" class="ui-state-default" nowrap><message:message code="errorCodes"/>&nbsp;<span style="color:red;">*</span></th>
			<th style="width: 40%" class="ui-state-default" nowrap><message:message code="description"/></th>
			<th style="width: 20%" class="ui-state-default" nowrap><message:message code="originalValue"/></th>
			<th style="width: 20%" class="ui-state-default" nowrap><message:message code="status"/></th>
               </tr>
           </thead>
		<tbody></tbody>
	</table>
<script>
<%
 if(actionType.equalsIgnoreCase("Clear") == false && (dbpFinMthBalancesList !=null && dbpFinMthBalancesList.size() > 0 )){%>
	<%int intidx = 0;
	for(DBPFinMthBalancesVb dbpAccountsTempVb : dbpFinMthBalancesList){%>
		addControls1(<%=intidx%>, true);
         document.getElementById("txtErrorCode"+<%=intidx%>).value="<%=dbpAccountsTempVb.getErrorCode()%>";
         document.getElementById("txtErrorDescription"+<%=intidx%>).value="<%=dbpAccountsTempVb.getErrorDescription()%>";
         document.getElementById("lstDbpGlMappingsStatus"+<%=intidx%>).value="<%=dbpAccountsTempVb.getDbpStatus()%>";
         document.getElementById("txtOriginalValueDetails"+<%=intidx%>).value="<%=dbpAccountsTempVb.getOriginalvalue()%>";
	<%intidx++;
	}
}else {%>
	createControls1(1);
<%}%>
</script>
<table border="0"  id="tableID"  width="100%" cellpadding="0" cellspacing="1">
	<tr>
		<td nowrap><message:message code="country" />&nbsp;<span style="color:red;">*</span></td>
		 <td>
			<input readonly="readonly" type="text" style="width: 192px;text-transform: uppercase;color: black;" autocomplete="off" size="25" 
			maxlength="2" value="<%=dbpFinMthBalancesVb.getCountry()%>" id="txtCountry" name="country" class=" x-form-text x-form-field">
		</td>
		<td nowrap><message:message code="leBook" />&nbsp;<span style="color:red;">*</span></td>
		 <td>
			<input readonly="readonly" type="text" style="width: 375px;text-transform: uppercase" autocomplete="off" size="25" 
			maxlength="2" value="<%=dbpFinMthBalancesVb.getLeBook()%>" id="txtLeBook" name="leBook" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>
		<td nowrap id="tdID"><message:message code="yearMonth" />&nbsp;<span style="color:red;">*</span></td>
			<td id="tdID"><input readonly="readonly" type="text" style="width: 192px;text-align: right;"
			autocomplete="off" size="25" maxlength="6"
			value="<%=dbpFinMthBalancesVb.getYearMonth()%>" id="txtYearMonth"
			name="yearMonth" class=" x-form-text x-form-field">
		</td>
		<td nowrap id="tdID"><message:message code="sequenceFm" />&nbsp;<span style="color:red;">*</span></td>
			<td id="tdID"><input readonly="readonly" type="text" style="width: 375px;text-align: right;"
			autocomplete="off" size="25" maxlength="12"
			value="<%=dbpFinMthBalancesVb.getSequenceFm()%>" id="txtSequenceFm"
			name="sequenceFm" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>
		<td nowrap id="tdCustomerId" style="padding-top: 10Px;"></font><message:message code="customerId" /></td>
		<td id="tdID">
			<input readonly="readonly" type="text" style="width: 192px;text-transform: uppercase;" 
			autocomplete="off" maxlength="14" size="20" class=" x-form-text x-form-field" value="<%=dbpFinMthBalancesVb.getCustomerId()%>" id="txtCustomerId" name="CustomerId">
		</td>
		<td nowrap id="tdCustomerId" style="padding-top: 10Px;"></font><message:message code="customerIdMgt" /></td>
		<td id="tdID">
			<input readonly="readonly" type="text" style="width: 375px;text-transform: uppercase;" 
			autocomplete="off" maxlength="14" size="20" class=" x-form-text x-form-field" value="<%=dbpFinMthBalancesVb.getCustomerIdMgt()%>" id="txtCustomerIdMgt" name="CustomerIdMgt">
		</td>
	</tr>
	<tr>
		<td nowrap id="tdContractId"  style="padding-top: 10Px;"><message:message code="officeAccount" /></td>
		<td id="tdID">
			<input readonly="readonly" type="text" style="width: 192px;text-transform: uppercase;" autocomplete="off" size="25" 
			maxlength="20" value="<%=dbpFinMthBalancesVb.getOfficeAccount()%>" id="txtOfficeAccount" name="OfficeAccount" class=" x-form-text x-form-field">
		</td>
		<td nowrap id="tdContractId"  style="padding-top: 10Px;"><message:message code="ContractId" /></td>
		 <td id="tdID">
			<input readonly="readonly" type="text" style="width: 375px;text-transform: uppercase;" autocomplete="off" size="25"
			 maxlength="20" value="<%=dbpFinMthBalancesVb.getContractId()%>" id="txtContractId" name="ContractId" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>
		<td nowrap id="tdBsGl" style="padding-top: 10Px;"><message:message code="bsGL" /></td>
		 <td id="tdID">
			<input readonly="readonly" type="text" style="width: 192px;" 
			autocomplete="off" maxlength="12" size="20" class=" x-form-text x-form-field" value="<%=dbpFinMthBalancesVb.getBsGl()%>" id="txtBsGl" name="bsGl">
		</td>
		<td nowrap id="tdID"><message:message code="description" /></td>
		 <td id="tdID">
			<input type="text" style="width: 375px;" autocomplete="off" size="25" 
			maxlength="45" readonly="readonly" value="<%=dbpFinMthBalancesVb.getBsGlDes()%>" id="txtBsGlDes" name="bsGlDes" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>
		<td nowrap id="tdPlGl" style="padding-top: 10Px;"><message:message code="plGL" /></td>
		 <td id="tdID">
			<input readonly="readonly" type="text" style="width: 192px;" 
			autocomplete="off" maxlength="12" size="20" class=" x-form-text x-form-field" value="<%=dbpFinMthBalancesVb.getPlGl()%>" id="txtPlGl" name="plGl">
		</td>
		<td nowrap id="tdID"><message:message code="description" /></td>
		 <td id="tdID">
			<input type="text" style="width: 375px;" autocomplete="off" size="25" 
			maxlength="45" readonly="readonly" value="<%=dbpFinMthBalancesVb.getPlGlDes()%>" id="txtPlGlDes" name="plGlDes" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>
		<td nowrap id="tdGlEnrichId" style="padding-top: 10Px;"><message:message code="glEnrichId" /></td>
		 <td id="tdID">
			<input readonly="readonly" type="text" style="width: 192px;text-transform: uppercase;" autocomplete="off" size="20" 
			class=" x-form-text x-form-field" value="<%=dbpFinMthBalancesVb.getGlEnrichId()%>" name="glEnrichId" id="txtGLEnrichId">
		</td>
		<td nowrap id="tdPoolCode" style="padding-top: 10Px;"><message:message code="poolCode" /></td>
		 <td id="tdID">
			<input readonly="readonly" type="text" maxlength="6" style="width: 375px;text-transform: uppercase;" autocomplete="off" size="20" 
			class=" x-form-text x-form-field" value="<%=dbpFinMthBalancesVb.getPoolCode()%>" name="poolCode" id="txtPoolCode">
		</td>
	</tr>
	<tr>
	<td nowrap id="tdCurrency" style="padding-top: 10Px;"><message:message code="currency" /></td>
		 <td id="tdID">
			<input readonly="readonly" type="text" maxlength="3" style="width: 192px;text-transform: uppercase;" autocomplete="off" size="20" 
			class=" x-form-text x-form-field" value="<%=dbpFinMthBalancesVb.getCurrency()%>" name="currency" id="txtCurrency">
	</td>
	<td nowrap id="tdMisCurrency" style="padding-top: 10Px;"><message:message code="misCurrencyMIS" /></td>
		 <td id="tdID">
			<input readonly="readonly" type="text" maxlength="3" style="width: 375px;text-transform: uppercase;" autocomplete="off" size="20" 
			class=" x-form-text x-form-field" value="<%=dbpFinMthBalancesVb.getMisCurrency()%>" name="misCurrency" id="txtMisCurrency">
	</td>
	</tr>
	<tr>
		<td id="tdRecordType" style="padding-top: 10Px;" nowrap><message:message code="recordType" /></td>
		<td id="tdID">
				<select disabled="true" class='chosen-select'  name="recordType" id="lstRecordType" style="width:200px;">
				<option name="recordType" value="-1"><message:message code="select" /></option>
				<% for (Ctr = 0; Ctr < recordTypeAC.size(); Ctr++){
					vObjNumTab = (NumSubTabVb) recordTypeAC.get(Ctr);
					if (dbpFinMthBalancesVb.getRecordType()== vObjNumTab.getNumSubTab()){%>
						<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
					<%}else{%>
						<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
					<%}}%>
				</select>
		</td>
		<td id="tdSourceId" style="padding-top: 10Px;" nowrap><message:message code="sourceId" /></td>
		<td id="tdID">
				<select disabled="true" class='chosen-select'  name="sourceId" id="lstSourceId" style="width:383px;">
				<option name="sourceId" value="-1"><message:message code="select" /></option>
				<% for (Ctr = 0; Ctr < sourceIdAC.size(); Ctr++){
					vObjNumTab = (NumSubTabVb) sourceIdAC.get(Ctr);
					if (dbpFinMthBalancesVb.getSourceId()== vObjNumTab.getNumSubTab()){%>
						<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
					<%}else{%>
						<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
					<%}}%>
				</select>
		</td>
	</tr>
	<tr>
		<td nowrap id="tdVisionOuc" style="padding-top: 10Px;"><message:message code="visionOUC" /></td>
		<td id="tdID">
			<input readonly="readonly" type="text" style="width: 192px;text-transform: uppercase" autocomplete="off" size="25" 
			maxlength="20" value="<%=dbpFinMthBalancesVb.getVisionOuc()%>" id="txtVisionOuc" name="visionOuc" class=" x-form-text x-form-field">
		</td>
		<td nowrap id="tdOriginalOuc" style="padding-top: 10Px;"><message:message code="originalOUC" /></td>
		<td id="tdID">
			<input readonly="readonly" type="text" style="width: 375px;text-transform: uppercase" autocomplete="off" size="25" 
			maxlength="10" value="<%=dbpFinMthBalancesVb.getOriginalOuc()%>" id="txtOriginalOuc" name="originalOuc" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>
	<td nowrap id="tdVisionSbu" style="padding-top: 10Px;"><message:message code="visionSBU" /></td>
		<td id="tdID">
			<select disabled="true" class='chosen-select'  name="visionSbu" id="lstVisionSbu" style="width:200px;">
			<option name="visionSbu" value="-1"><message:message code="select" /></option>
			<% for (Ctr = 0; Ctr < visionSbuAC.size(); Ctr++){
				vObjAlphaTab = (AlphaSubTabVb) visionSbuAC.get(Ctr);
				if (dbpFinMthBalancesVb.getVisionSbu().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
					<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}else{%>
					<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}}%>
			</select>
		</td>
		<td nowrap id="tdCostCenter" style="padding-top: 10Px;"><message:message code="costCenter" /></td>
		<td id="tdID">
			<input readonly="readonly" type="text" style="width: 375px;text-transform: uppercase" autocomplete="off" size="25" 
			maxlength="10" value="<%=dbpFinMthBalancesVb.getCostCenter()%>" id="txtCostCenter" name="costCenter" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>
		<td nowrap id="tdAccountOfficer" style="padding-top: 10Px;"><message:message code="accountOfficer" /></td>
		 <td id="tdID">
			<input type="text" style="width: 192px;text-transform: uppercase;" 
			autocomplete="off" maxlength="15" size="20" class=" x-form-text x-form-field" value="<%=dbpFinMthBalancesVb.getAccountOfficer()%>" id="txtAccountOfficer" name="accountOfficer" readonly="readonly">
		</td>
		<td nowrap id="tdID"><message:message code="description" /></td>
		 <td id="tdID">
			<input type="text" style="width: 375px;" autocomplete="off" size="25" 
			maxlength="45" readonly="readonly" value="<%=dbpFinMthBalancesVb.getAccountOfficerName()%>" id="txtAccountOfficerName" name="accountOfficerName" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>
	<td nowrap id="tdAccrualStatus" style="padding-top: 10Px;"><message:message code="accrualStatus" /></td>
		<td id="tdID">
		  <select disabled="disabled" class='chosen-select'  name="accrualStatus" id="lstAccrualStatus" style="width:200px;">
			<option name="accrualStatus" value="-1"><message:message code="select" /></option>
			<% for (Ctr = 0; Ctr < accrualStatusAC.size(); Ctr++){
				vObjNumTab = (NumSubTabVb) accrualStatusAC.get(Ctr);
				if (dbpFinMthBalancesVb.getAccrualStatus()==(vObjNumTab.getNumSubTab())){%>
					<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
				<%}else{%>
					<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
				<%}}%>
			</select>
		</td>
		<td nowrap id="tdCreditLine" style="padding-top: 10Px;"><message:message code="creditLine"/></td>
		<td id="tdID">
			<input type="text" style="width: 375px;text-transform: uppercase" autocomplete="off" size="25" 
			maxlength="10" value="<%=dbpFinMthBalancesVb.getCreditLine()%>" id="txtCreditLine" name="creditLine" class=" x-form-text x-form-field" readonly="readonly">
		</td>
	</tr>
	<tr>
		<td nowrap id="tdFinancialAttribute1" style="padding-top: 10Px;"><message:message code="attribute1"/></td>
		<td id="tdID">
			<input type="text" readonly="readonly" style="width: 192px;text-transform: uppercase" autocomplete="off" size="25" 
			maxlength="12" value="<%=dbpFinMthBalancesVb.getFinancialAttribute1()%>" id="txtFinancialAttribute1" name="financialAttribute1" class=" x-form-text x-form-field">
		</td>
		<td nowrap id="tdFinancialAttribute2" style="padding-top: 10Px;"><message:message code="attribute2"/></td>
		<td id="tdID">
			<input type="text" readonly="readonly" style="width: 375px;text-transform: uppercase" autocomplete="off" size="25" 
			maxlength="12" value="<%=dbpFinMthBalancesVb.getFinancialAttribute2()%>" id="txtFinancialAttribute2" name="financialAttribute2" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>
		<td nowrap id="tdFinancialAttribute3" style="padding-top: 10Px;"><message:message code="attribute3"/></td>
		<td id="tdID">
			<input type="text" readonly="readonly" style="width: 192px;text-transform: uppercase" autocomplete="off" size="25" 
			maxlength="12" value="<%=dbpFinMthBalancesVb.getFinancialAttribute3()%>" id="txtFinancialAttribute3" name="financialAttribute3" class=" x-form-text x-form-field">
		</td>
	</tr>
	</table>
	<table border="0"  id="tableID"  width="100%" cellpadding="0" cellspacing="1">
	<tr>
		<td colspan="4" id="tdID"><hr id="hrcol"></td>
	</tr>
	<tr>
		<td colspan="4" id="tdID"><label style="font-size:13px;padding-bottom: 8px;color: #29ABE1 !important"><message:message code="balances"/></label></td>
	</tr>
	</table>
	<table width="70%" cellspacing="1" cellpadding="0" border="0" id="tableID" style="border-spacing:38px 0px; padding-left:0px;">
	<tr class="txt" >
     <td class="txt">&nbsp;</td>
        <td class="centerheading" width="20%" height="23px"><b><message:message code="dr" /></b></td>
        <td class="centerheading" width="20%" height="23px"><b><message:message code="cr" /></b></td>
  	</tr>
  	<tr>
  		<td nowrap id="td1" style="padding-top: 10Px;"><message:message code="EOPBalanceFCY"/></td>
		<td id="tdID">
			<input type="text" style="width: 250px;text-align: right;" autocomplete="off" size="25" 
			maxlength="24" readonly="readonly" value="<%=dbpFinMthBalancesVb.getEopBalanceFcy()%>" id="txtEopBalanceFcyDr"  class=" x-form-text x-form-field">
		</td>
		<td id="tdID">
			<input type="text" style="width: 250px;text-align: right;" autocomplete="off" size="25" 
			maxlength="24" readonly="readonly" value="<%=dbpFinMthBalancesVb.getEopBalanceFcy()%>" id="txtEopBalanceFcyCr"  class=" x-form-text x-form-field">
		</td>
  	</tr>
  	<tr>
  		<td nowrap id="td1" style="padding-top: 10Px;"><message:message code="EOPBalanceLCY"/></td>
		<td id="tdID">
			<input type="text" style="width: 250px;text-align: right;" autocomplete="off" size="25" 
			maxlength="24" readonly="readonly" value="<%=dbpFinMthBalancesVb.getEopBalanceLcy()%>" id="txtEopBalanceLcyDr" class=" x-form-text x-form-field">
		</td>
		<td id="tdID">
			<input type="text" style="width: 250px;text-align: right;" autocomplete="off" size="25" 
			maxlength="24" readonly="readonly" value="<%=dbpFinMthBalancesVb.getEopBalanceLcy()%>" id="txtEopBalanceLcyCr" class=" x-form-text x-form-field">
		</td>
  	</tr>
  	<tr>
  		<td nowrap id="td1" style="padding-top: 10Px;"><message:message code="Profit&LossLCY"/></td>
		<td id="tdID">
			<input type="text" style="width: 250px;text-align: right;" autocomplete="off" size="25" 
			maxlength="24" readonly="readonly" value="<%=dbpFinMthBalancesVb.getProfitLossLcy()%>" id="txtProfitLossLcyDr" class=" x-form-text x-form-field">
		</td>
		<td id="tdID">
			<input type="text" style="width: 250px;text-align: right;" autocomplete="off" size="25" 
			maxlength="24" readonly="readonly" value="<%=dbpFinMthBalancesVb.getProfitLossLcy()%>" id="txtProfitLossLcyCr" class=" x-form-text x-form-field">
		</td>
  	</tr>
  	<tr>
  		<td nowrap id="td1" style="padding-top: 10Px;"><message:message code="AvgBalanceLCY"/></td>
		<td id="tdID">
			<input type="text" style="width: 250px;text-align: right;" autocomplete="off" size="25" 
			maxlength="24" readonly="readonly" value="<%=dbpFinMthBalancesVb.getAvgBalanceDrLcy()%>" id="txtAvgBalanceDrLcy" class=" x-form-text x-form-field">
		</td>
		<td id="tdID">
			<input type="text" style="width: 250px;text-align: right;" autocomplete="off" size="25" 
			maxlength="24" readonly="readonly" value="<%=dbpFinMthBalancesVb.getAvgBalanceCrLcy()%>" id="txtAvgBalanceCrLcy" class=" x-form-text x-form-field">
		</td>
  	</tr>
  	<tr>
  		<td nowrap id="td1" style="padding-top: 10Px;"><message:message code="FloatingPoolLCY"/></td>
		<td id="tdID">
			<input type="text" style="width: 250px;text-align: right;" autocomplete="off" size="25" 
			maxlength="24" readonly="readonly" value="<%=dbpFinMthBalancesVb.getFloatingPoolDrLcy()%>" id="txtFloatingPoolDrLcy" class=" x-form-text x-form-field">
		</td>
		<td id="tdID">
			<input type="text" style="width: 250px;text-align: right;" autocomplete="off" size="25" 
			maxlength="24" readonly="readonly" value="<%=dbpFinMthBalancesVb.getFloatingPoolCrLcy()%>" id="txtFloatingPoolCrLcy" class=" x-form-text x-form-field">
		</td>
  	</tr>
  	<tr>
  		<td nowrap id="td1" style="padding-top: 10Px;"><message:message code="CorrespondingPoolLCY"/></td>
		<td id="tdID">
			<input type="text" style="width: 250px;text-align: right;" autocomplete="off" size="25" 
			maxlength="24" readonly="readonly" value="<%=dbpFinMthBalancesVb.getCorresPoolDrLcy()%>" id="txtCorresPoolDrLcy" class=" x-form-text x-form-field">
		</td>
		<td id="tdID">
			<input type="text" style="width: 250px;text-align: right;" autocomplete="off" size="25" 
			maxlength="24" readonly="readonly" value="<%=dbpFinMthBalancesVb.getCorresPoolCrLcy()%>" id="txtCorresPoolCrLcy" class=" x-form-text x-form-field">
		</td>
  	</tr>
  	<tr>
  		<td nowrap id="td1" style="padding-top: 10Px;"><message:message code="ReserveAssetCostLCY"/></td>
		<td id="tdID">
			<input type="text" style="width: 250px;text-align: right;" autocomplete="off" size="25" 
			maxlength="24" readonly="readonly" value="<%=dbpFinMthBalancesVb.getReserveAssetCostLcy()%>" id="txtReserveAssetCostLcyDr" class=" x-form-text x-form-field">
		</td>
		<td id="tdID">
			<input type="text" style="width: 250px;text-align: right;" autocomplete="off" size="25" 
			maxlength="24" readonly="readonly" value="<%=dbpFinMthBalancesVb.getReserveAssetCostLcy()%>" id="txtReserveAssetCostLcyCr" class=" x-form-text x-form-field">
		</td>
  	</tr>
  	<tr>
  		<td nowrap id="td1" style="padding-top: 10Px;"><message:message code="MGTTaxLCY"/></td>
		<td id="tdID">
			<input type="text" style="width: 250px;text-align: right;" autocomplete="off" size="25" 
			maxlength="24" readonly="readonly" value="<%=dbpFinMthBalancesVb.getMgtTaxLcy()%>" id="txtMgtTaxLcyDr" class=" x-form-text x-form-field">
		</td>
		<td id="tdID">
			<input type="text" style="width: 250px;text-align: right;" autocomplete="off" size="25" 
			maxlength="24" readonly="readonly" value="<%=dbpFinMthBalancesVb.getMgtTaxLcy()%>" id="txtMgtTaxLcyCr" class=" x-form-text x-form-field">
		</td>
  	</tr>
  	</table>
  	<table border="0"  id="tableID"  width="100%" cellpadding="0" cellspacing="1">
	  	<tr>
			<td colspan="15" id="tdID"><hr id="hrcol"></td>
		</tr>
		<tr>
			<td colspan="4" id="tdID"><label style="font-size:13px;padding-bottom: 8px;color: #29ABE1 !important"><message:message code="mappings"/></label></td>
		</tr>
	</table>
	<table width="79%" cellspacing="1" cellpadding="0" border="0" id="tableID" style="border-spacing:38px 0px; padding-left:0px;">
	<tr>
		<td nowrap id="tdID"><message:message code="frlLineBS" /></td>
		 <td id="tdID">
			<input type="text" style="width: 250px;" autocomplete="off" 
			size="25" readonly="readonly" maxlength="8" value="<%=dbpFinMthBalancesVb.getFrlLineBs()%>" id="txtFrlLineBs" name="frlLineBs" class=" x-form-text x-form-field">
		</td>
		<td id="tdID">
			<input type="text" style="width: 400px;" autocomplete="off" size="25" 
			value="<%=dbpFinMthBalancesVb.getFrlLineBsDesc()%>" readonly="readonly" id="txtFrlLineBsDesc" name="frlLineBsDesc" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>
		<td nowrap id="tdID"><message:message code="frlLinePL" /></td>
		 <td id="tdID">
			<input type="text" style="width: 250px;" autocomplete="off" 
			size="25" maxlength="8" readonly="readonly" value="<%=dbpFinMthBalancesVb.getFrlLinePl()%>" id="txtFrlLinePl" name="frlLinePl" class=" x-form-text x-form-field">
		</td>
		<td id="tdID">
			<input type="text" style="width: 400px;" autocomplete="off" size="25" 
			value="<%=dbpFinMthBalancesVb.getFrlLinePlDesc()%>" readonly="readonly" id="txtFrlLinePlDesc" name="frlLinePlDesc" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>
		<td nowrap id="tdID"><message:message code="mrlLine" /></td>
		 <td id="tdID">
			<input type="text" style="width: 250px;" autocomplete="off" 
			size="25" maxlength="8" readonly="readonly" value="<%=dbpFinMthBalancesVb.getMrlLine()%>" id="txtMrlLine" name="mrlLine" class=" x-form-text x-form-field">
		</td>
		<td id="tdID">
			<input type="text" style="width: 400px;" autocomplete="off" size="25" readonly="readonly" 
			value="<%=dbpFinMthBalancesVb.getMrlLineDesc()%>" id="txtMrlLineDesc" name="mrlLineDesc" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>
		<td nowrap id="tdID"><message:message code="product" /></td>
		 <td id="tdID">
			<input type="text" style="width: 250px;" autocomplete="off"  readonly="readonly"
			size="25" maxlength="8" value="<%=dbpFinMthBalancesVb.getProduct()%>" id="txtProduct" name="product" class=" x-form-text x-form-field">
		</td>
		<td id="tdID">
			<input type="text" style="width: 400px;" autocomplete="off" size="25" readonly="readonly" 
			value="<%=dbpFinMthBalancesVb.getProductDesc()%>" id="txtProductDesc" name="productDesc" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>
		<td nowrap id="tdID"><message:message code="gLProduct" /></td>
		 <td id="tdID">
			<input type="text" style="width: 250px;" autocomplete="off" readonly="readonly" 
			size="25" maxlength="8" value="<%=dbpFinMthBalancesVb.getGlProduct()%>" id="txtGlProduct" name="glProduct" class=" x-form-text x-form-field">
		</td>
		<td id="tdID">
			<input type="text" style="width: 400px;" autocomplete="off" size="25" readonly="readonly" 
			value="<%=dbpFinMthBalancesVb.getGlProductDesc()%>" id="txtGlProductDesc" name="glProductDesc" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>
		<td nowrap id="tdID"><message:message code="oucproduct" /></td>
		 <td id="tdID">
			<input type="text" style="width: 250px;" autocomplete="off" readonly="readonly" 
			size="25" maxlength="8" value="<%=dbpFinMthBalancesVb.getOucProduct()%>" id="txtOucProduct" name="oucProduct" class=" x-form-text x-form-field">
		</td>
		<td id="tdID">
			<input type="text" style="width: 400px;" autocomplete="off" size="25" readonly="readonly" 
			value="<%=dbpFinMthBalancesVb.getOucProductDesc()%>" id="txtOucProductDesc" name="oucProductDesc" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>
		<td nowrap id="tdID"><message:message code="oucOverride" /></td>
		 <td id="tdID">
			<input type="text" style="width: 250px;" autocomplete="off" readonly="readonly" 
			size="25" maxlength="10" value="<%=dbpFinMthBalancesVb.getOucOverride()%>" id="txtOucOverride" name="oucOverride" class=" x-form-text x-form-field">
		</td>
		<td id="tdID">
			<input type="text" style="width: 400px;" autocomplete="off" size="25" readonly="readonly" 
			value="<%=dbpFinMthBalancesVb.getOucOverrideDesc()%>" id="txtOucOverrideDesc" name="oucOverrideDesc" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr height="20px">
	</tr>
	<tr>
		<td nowrap id="tdID"><message:message code="tenorApplicationCode" /></td>
		 <td id="tdID">
			<input type="text" style="width: 250px;" autocomplete="off" readonly="readonly" 
			size="25" maxlength="10" value="<%=dbpFinMthBalancesVb.getTenorApplicationCode()%>" id="txtTenorApplicationCode" name="tenorApplicationCode" class=" x-form-text x-form-field">
		</td>
		<td id="tdID">
			<input type="text" style="width: 400px;" autocomplete="off" size="25" readonly="readonly" 
			value="<%=dbpFinMthBalancesVb.getTenorApplicationCodeDesc()%>" id="txtTenorApplicationCodeDesc" name="tenorApplicationCodeDesc" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>
		<td nowrap id="tdID"><message:message code="tenorCodeStart" /></td>
		 <td id="tdID">
			<input type="text" style="width: 250px;" autocomplete="off" readonly="readonly" 
			size="25" maxlength="10" value="<%=dbpFinMthBalancesVb.getTenorCodeStart()%>" id="txtTenorCodeStart" name="tenorCodeStart" class=" x-form-text x-form-field">
		</td>
		<td id="tdID">
			<input type="text" style="width: 400px;" autocomplete="off" size="25" readonly="readonly"
			value="<%=dbpFinMthBalancesVb.getTenorCodeStartDesc()%>" id="txtTenorCodeStartDesc" name="tenorCodeStartDesc" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>
		<td nowrap id="tdID"><message:message code="tenorCodeRem" /></td>
		 <td id="tdID">
			<input type="text" style="width: 250px;" autocomplete="off" readonly="readonly" 
			size="25" maxlength="10" value="<%=dbpFinMthBalancesVb.getTenorCodeRem()%>" id="txtTenorCodeRem" name="tenorCodeRem" class=" x-form-text x-form-field">
		</td>
		<td id="tdID">
			<input type="text" style="width: 400px;" autocomplete="off" size="25" readonly="readonly" 
			value="<%=dbpFinMthBalancesVb.getTenorCodeRemDesc()%>" id="txtTenorCodeRemDesc" name="tenorCodeRemDesc" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr height="20px">
	</tr>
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
<style> 
   .centerheading {
   background-color:#CCC; 
   text-align: center;
   
    }    
</style>