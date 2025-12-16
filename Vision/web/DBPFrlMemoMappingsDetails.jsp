<%@page import="com.vision.util.ValidationUtil"%>
<%@page import="com.vision.vb.AccountsVb"%>
<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@include file="taglib_includes.jsp" %>
<%@include file="MagnifierFunction.jsp"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
 <%@page import="com.vision.util.Constants"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.wb.MenuWb"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.vb.DBPFrlMemoMappingsVb"%>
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
  	ArrayList<DBPFrlMemoMappingsVb> dbpMergeTableList     = null;
  	String strMakerName       = "";
	String strVerifierName    = "";
	NumSubTabVb vObjNumTab   = null;
	DBPFrlMemoMappingsVb dbpFrlMemoMappingsVb = null;
	ExceptionCode exceptionCode = null;
	ArrayList statusArrayC = null;
	ArrayList recordIArrayC = null;
	ArrayList balTypeAC= null;
	ArrayList sourceBalTypeAC= null;
	ArrayList cbOrgCodeAC= null;
	ArrayList cbEconomicActAC= null;
	ArrayList sourceIdAC= null;
	ArrayList issueCategoryAC= null;
	ArrayList issueTypeAC= null;
	ArrayList issuePortfolioTypeAC= null;
	ArrayList quotedUnquotedAC= null;
	ArrayList issueGovtNonGovtAC= null;
	ArrayList issueMarketTypeAC= null;
	ArrayList fixedFolatingIndAC= null;
	ArrayList optionTypeAC= null;
	ArrayList putCalIndiAC= null;
	ArrayList hedgeTradingAC= null;
	ArrayList portfolioTypeAC= null;
	ArrayList contractAttribute1AC= null;
	ArrayList contractAttribute2AC= null;
	ArrayList contractAttribute3AC= null;
	ArrayList productAttributeLevelsAC= null;
	ArrayList currencyOperandAC= null;
	ArrayList domicleOperandAC= null;
	ArrayList nationalityOperandAC= null;
	ArrayList residencyOperandAC= null;
	ArrayList cbOrgCode1AC= null;
	ArrayList cbOrgCode2AC= null;
	ArrayList cbOrgCode3AC= null;
	ArrayList<AlphaSubTabVb> dbpStatusAC = null;
	AlphaSubTabVb vObjAlphaTab = null;
	int queryPopupLength = -1;
	if(httpses.getAttribute("DetailsExceptionCode")!=null){
		exceptionCode = (ExceptionCode)httpses.getAttribute("DetailsExceptionCode");
		dbpFrlMemoMappingsVb = (DBPFrlMemoMappingsVb)exceptionCode.getOtherInfo();
		actionType = exceptionCode.getActionType();
		List list = (ArrayList)exceptionCode.getRequest();
		List list1 = (ArrayList)exceptionCode.getResponse();
		if(list1 != null && list1.size()>0)
			dbpFrlMemoMappingsVb = (DBPFrlMemoMappingsVb)list1.get(0);
		else
			dbpFrlMemoMappingsVb = new DBPFrlMemoMappingsVb();
		if (list != null && list.size()>0){
			statusArrayC = (ArrayList) list.get(0);
			recordIArrayC = (ArrayList) list.get(1);
			balTypeAC= (ArrayList) list.get(2);
			sourceBalTypeAC = (ArrayList) list.get(3);
			cbOrgCodeAC = (ArrayList) list.get(4);
			cbEconomicActAC = (ArrayList) list.get(5);
			sourceIdAC = (ArrayList) list.get(6);
			issueCategoryAC = (ArrayList) list.get(7);
			issueTypeAC = (ArrayList) list.get(8);
			issuePortfolioTypeAC = (ArrayList) list.get(9);
			quotedUnquotedAC = (ArrayList) list.get(10);
			issueGovtNonGovtAC = (ArrayList) list.get(11);
			issueMarketTypeAC = (ArrayList) list.get(12);
			fixedFolatingIndAC = (ArrayList) list.get(13);
			optionTypeAC = (ArrayList) list.get(14);
			putCalIndiAC = (ArrayList) list.get(15);
			hedgeTradingAC = (ArrayList) list.get(16);
			portfolioTypeAC = (ArrayList) list.get(17);
			contractAttribute1AC = (ArrayList) list.get(18);
			contractAttribute2AC = (ArrayList) list.get(19);
			contractAttribute3AC = (ArrayList) list.get(20);
			currencyOperandAC = (ArrayList) list.get(21);
			domicleOperandAC = (ArrayList) list.get(22);
			nationalityOperandAC = (ArrayList) list.get(23);
			residencyOperandAC = (ArrayList) list.get(24);
			productAttributeLevelsAC = (ArrayList) list.get(25);
			cbOrgCode1AC = (ArrayList) list.get(26);
			cbOrgCode2AC = (ArrayList) list.get(27);
			cbOrgCode3AC = (ArrayList) list.get(28);
			dbpStatusAC = (ArrayList) list.get(29);
			ExceptionCode expCode = (ExceptionCode) list.get(30);
			dbpMergeTableList =  (ArrayList)expCode.getResponse();
		}		
	}
%>
<script src="js/jquery-ui.js"></script>
<script>
$( "#lightcontentSelection" ).draggable({ handle: ".wowwindow-controlbar" });
screenVerificationReqd = '<%=dbpFrlMemoMappingsVb.isVerificationRequired()%>';
hideProgressBar();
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
    td1.innerHTML= "<input readonly='readonly' class='x-form-text x-form-field' type='text' name='txtErrorCode"+ intIndex + "' id='txtErrorCode"+ intIndex + "' style='width:100px' readonly='readonly'/>";
    td2.innerHTML= "<input readonly='readonly' class='x-form-text x-form-field' type='text' name='txtErrorDescription"+ intIndex + "' id='txtErrorDescription"+ intIndex + "' style='width:500px' readonly='readonly'/>";
    td3.innerHTML= "<input readonly='readonly' class='x-form-text x-form-field' type='text' name='txtOriginalValueDetails"+ intIndex + "' id='txtOriginalValueDetails"+ intIndex + "' style='width:250px; text-transform: uppercase;' maxlength=10/>";
    strInnerHtml = "<select class='chosen-select' style='width:100%' name='lstDbpMergeTableStatus"+ intIndex + "'  id='lstDbpMergeTableStatus"+ intIndex + "' size=1 disabled='true'>";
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
	var cls="";
	var tempCls ="";
	var errorCode = document.getElementById('txtErrorCode'+i).value;
	if(errorCode =="002"){
		document.getElementById('txtDetailsCountry').className="highlightOnHover";
		document.getElementById('txtDetailsLeBook').className="highlightOnHover";
	}else{
		document.getElementById('txtDetailsCountry').className=" x-form-text x-form-field";
		document.getElementById('txtDetailsLeBook').className=" x-form-text x-form-field";
	}
	if(errorCode =="504"){
		document.getElementById('txtFrlLine').className="highlightOnHover";
	}else{
		document.getElementById('txtFrlLine').className=" x-form-text x-form-field";
	}
	if(errorCode=='505' || errorCode =="504"){
		document.getElementById('txtFrlLine').className="highlightOnHover";
		if(errorCode=='505'){
			hilightComboClass("lstBalType");
		}else{
			unHilightComboClass("lstBalType");
		}
	}else{
		document.getElementById('txtFrlLine').className=" x-form-text x-form-field";
		unHilightComboClass("lstBalType");
	}	
	if(errorCode =="504-STA"){
		document.getElementById('txtFrlLineStart').className="highlightOnHover";
	}else{
		document.getElementById('txtFrlLineStart').className=" x-form-text x-form-field";
	}
	if(errorCode =="504-END"){
		document.getElementById('txtFrlLineEnd').className="highlightOnHover";
	}else{
		document.getElementById('txtFrlLineEnd').className=" x-form-text x-form-field";
	}
	if(errorCode=='008-SBT'){
		hilightComboClass("lstSourceBalType");
	}else{
		unHilightComboClass("lstSourceBalType");
	}	
	if(errorCode =="403"){
		document.getElementById('txtMrlLine').className="highlightOnHover";
	}else{
		document.getElementById('txtMrlLine').className=" x-form-text x-form-field";
	}
	if(errorCode =='706' || errorCode =='703'){
		hilightComboClass("lstProductAttributeLevel");
		if(errorCode =='706'){
			document.getElementById('txtProductAttribute').className="highlightOnHover";
		}else{
			document.getElementById('txtProductAttribute').className=" x-form-text x-form-field";
		}
	}else{
		unHilightComboClass("lstProductAttributeLevel");
		document.getElementById('txtProductAttribute').className=" x-form-text x-form-field";
	}
	if(errorCode =="170-BSGL"){
		document.getElementById('txtBsGl').className="highlightOnHover";
	}else{
		document.getElementById('txtBsGl').className=" x-form-text x-form-field";
	}
	if(errorCode =="170-PLGL"){
		document.getElementById('txtPlGl').className="highlightOnHover";
	}else{
		document.getElementById('txtPlGl').className=" x-form-text x-form-field";
	}
	if(errorCode =="252"){
		document.getElementById('txtGlEnrichId').className="highlightOnHover";
	}else{
		document.getElementById('txtGlEnrichId').className=" x-form-text x-form-field";
	}
	if(errorCode =="032"){
		document.getElementById('txtCurrency').className="highlightOnHover";
	}else{
		document.getElementById('txtCurrency').className=" x-form-text x-form-field";
	}
	if(errorCode=='005-ORC'){
		hilightComboClass("lstCbOrgCode");
	}else{
		unHilightComboClass("lstCbOrgCode");
	}	
	if(errorCode=='005-EAC'){
		hilightComboClass("lstCbEconomicActCode");
	}else{
		unHilightComboClass("lstCbEconomicActCode");
	}	
	if(errorCode =="003-DOM"){
		document.getElementById('txtCbDomicile').className="highlightOnHover";
	}else{
		document.getElementById('txtCbDomicile').className=" x-form-text x-form-field";
	}
	if(errorCode =="003-NAT"){
		document.getElementById('txtCbNationality').className="highlightOnHover";
	}else{
		document.getElementById('txtCbNationality').className=" x-form-text x-form-field";
	}
	if(errorCode =="250"){
		document.getElementById('txtNaicsCode').className="highlightOnHover";
	}else{
		document.getElementById('txtNaicsCode').className=" x-form-text x-form-field";
	}
	if(errorCode=='005-SID'){
		hilightComboClass("lstSourceId");
	}else{
		unHilightComboClass("lstSourceId");
	}	
	if(errorCode=='005-ISC'){
		hilightComboClass("lstIssueCategory");
	}else{
		unHilightComboClass("lstIssueCategory");
	}	
	if(errorCode=='005-ISS'){
		hilightComboClass("lstIssueType");
	}else{
		unHilightComboClass("lstIssueType");
	}	
	if(errorCode=='005-IPT'){
		hilightComboClass("lstIssuePortfolioType");
	}else{
		unHilightComboClass("lstIssuePortfolioType");
	}
	if(errorCode=='005-IGN'){
		hilightComboClass("lstIssueGovtNongov");
	}else{
		unHilightComboClass("lstIssueGovtNongov");
	}	
	if(errorCode=='005-IMT'){
		hilightComboClass("lstIssueMarketType");
	}else{
		unHilightComboClass("lstIssueMarketType");
	}	
	if(errorCode=='005-FFI'){
		hilightComboClass("lstFixedFloatingInd");
	}else{
		unHilightComboClass("lstFixedFloatingInd");
	}	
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
	if(errorCode =="003-RES"){
		document.getElementById('txtCbResidence').className="highlightOnHover";
	}else{
		document.getElementById('txtCbResidence').className=" x-form-text x-form-field";
	}
	if(errorCode=='005-QUQ'){
		hilightComboClass("lstQuotedUnquoted");
	}else{
		unHilightComboClass("lstQuotedUnquoted");
	}
}
</script>
<div class="wowwindow-controlbar">
	<div class="close" style="cursor:pointer;margin-top:5px;" onClick="fnClose();"></div>
	<div class="wowwindow-title" ><message:message code="dbpFrlMemoMappingsDetails" /></div>
 </div>
 <div class="slidingDivSelection" style="display: block;width: 100%;height: 650px;position: 5px;overflow: auto;border-color: #34549A;border:none !important;">
<form method="POST" name="frmDBPAccountsDetails" id="frmDBPAccountsDetails" width="100%">
		<input type="hidden" name="txtChildRecodCount" id="txtChildRecodCount" value="<%=(dbpMergeTableList!=null && dbpMergeTableList.size()>0?dbpMergeTableList.size():1)%>"/>
		<input type="hidden" name="txtSelectedErrorCode" id="txtSelectedErrorCode" value=""/>
	   <table class="display" id="gridtableDetailsID" style="width: 98%; margin-left: 10px; margin-right: 10px;">
            <thead>
                <tr>
				<th style="width: 10%" class="ui-state-default" nowrap><message:message code="errorCodes"/>&nbsp;<span style="color:red;">*</span></th>
				<th style="width: 35%" class="ui-state-default" nowrap><message:message code="description"/></th>
				<th style="width: 25%" class="ui-state-default" nowrap><message:message code="originalValue"/></th>
				<th style="width: 15%" style="width: 5%" class="ui-state-default" nowrap><message:message code="status"/></th>
                </tr>
            </thead>
			<tbody></tbody>
		</table>
<script>
<%
 if(actionType.equalsIgnoreCase("Clear") == false && (dbpMergeTableList !=null && dbpMergeTableList.size() > 0 )){%>
	<%int intidx = 0;
	for(DBPFrlMemoMappingsVb dbpAccountsTempVb : dbpMergeTableList){%>
		addControls1(<%=intidx%>, true);
         document.getElementById("txtErrorCode"+<%=intidx%>).value="<%=dbpAccountsTempVb.getErrorCode()%>";
         document.getElementById("txtErrorDescription"+<%=intidx%>).value="<%=dbpAccountsTempVb.getErrorDescription()%>";
         document.getElementById("lstDbpMergeTableStatus"+<%=intidx%>).value="<%=dbpAccountsTempVb.getDbpStatus()%>";
         document.getElementById("txtOriginalValueDetails"+<%=intidx%>).value="<%=dbpAccountsTempVb.getOriginalValue()%>";
	<%intidx++;
	}
}else {%>
	createControls1(1);
<%}%>
</script>

<table border="0"  id="tableID"  width="100%" cellpadding="0" cellspacing="1">
<tbody>
	<tr>
		<td id="tdID" nowrap style="padding-left:10px "><message:message code="status" /></td>
		<td id="tdID">
				<select class="chosen-select" disabled="true"  name="frlMemoMapStatus" id="lstFrlMemoMapStatus" style="width:280px;">
				<option name="frlMemoMapStatus" value="-1"><message:message code="select" /></option>
				<% for (Ctr = 0; Ctr < statusArrayC.size(); Ctr++){
					vObjNumTab = (NumSubTabVb) statusArrayC.get(Ctr);
					if (dbpFrlMemoMappingsVb.getFrlMemoMapStatus()== vObjNumTab.getNumSubTab()){%>
						<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
					<%}else{%>
						<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
					<%}}%>
				</select>
		</td>
	</tr>
	<tr>
		<td nowrap="nowrap" id="tdID" style="padding-left:10px "><message:message code="frlLine" />&nbsp;<span style="color:red;">*</span></td>
		 <td id="tdID">
			<input readonly='readonly' type="text"  style="width: 272px;text-transform: uppercase;" 
			autocomplete="off" maxlength="8" size="20" class=" x-form-text x-form-field" value="<%=dbpFrlMemoMappingsVb.getFrlLine()%>" id="txtFrlLine" name="frlLine">
		</td>
		<td nowrap="nowrap" id="tdID"><message:message code="description" /></td>
		 <td id="tdID">
			<input readonly='readonly' type="text" style="width: 250px;" autocomplete="off" size="25" 
			maxlength="45" value="<%=dbpFrlMemoMappingsVb.getFrlLineDesc()%>" id="txtFrlLineDesc" name="frlLineDesc" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>
		<td nowrap="nowrap" id="tdID" style="padding-left:10px "><message:message code="mappingSequence" />&nbsp;<span style="color:red;">*</span></td>
		 <td id="tdID">
			<input readonly='readonly' type="text" style="width: 272px;text-align:right" autocomplete="off" size="25" 
			maxlength="4"  value="<%=dbpFrlMemoMappingsVb.getMappingSequence()%>" id="txtMappingSequence" name="mappingSequence" class=" x-form-text x-form-field">
		</td>
		<td id="tdID" nowrap="nowrap"><message:message code="balType" />&nbsp;<span style="color:red;">*</span></td>
		<td id="tdID">
				<select class="chosen-select" disabled="true"  name="balType" id="lstBalType" style="width:258px;">
				<option name="balType" value="-1"><message:message code="select" /></option>
				<% for (Ctr = 0; Ctr < balTypeAC.size(); Ctr++){
					vObjNumTab = (NumSubTabVb) balTypeAC.get(Ctr);
					if (dbpFrlMemoMappingsVb.getBalType()== vObjNumTab.getNumSubTab()){%>
						<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
					<%}else{%>
						<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
					<%}}%>
				</select>
		</td>
	</tr>
	<tr>
		<td colspan="6" id="tdID"><hr id="hrcol"></td>
	</tr>	
	<tr>
		<td colspan="4" id="tdID"><label style="font-size:12px;color: #29ABE1 !important"><message:message code="financials"/></label></td>
	</tr>
	<tr>
		<td nowrap="nowrap" id="tdID" style="padding-left:10px "><message:message code="country" /></td>
		 <td id="tdID">
			<input readonly='readonly' type="text" style="width: 272px;text-transform: uppercase" autocomplete="off" size="25" 
			maxlength="2" value="<%=dbpFrlMemoMappingsVb.getCountry()%>" id="txtDetailsCountry" name="country" class=" x-form-text x-form-field">

		</td>
		<td nowrap="nowrap" id="tdID"><message:message code="leBook" /></td>
		 <td id="tdID">
			<input readonly='readonly' type="text" style="width: 250px;text-transform: uppercase" autocomplete="off" size="25" 
			maxlength="2" value="<%=dbpFrlMemoMappingsVb.getLeBook()%>" id="txtDetailsLeBook" name="leBook" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>
	<td id="tdID" nowrap="nowrap" style="padding-left:10px "><message:message code="sourceBalType" /></td>
		<td id="tdID">
				<select class="chosen-select" disabled="true"  name="sourceBalType" id="lstSourceBalType" style="width:280px;">
				<option name="sourceBalType" value="-1"><message:message code="select" /></option>
				<% for (Ctr = 0; Ctr < sourceBalTypeAC.size(); Ctr++){
					vObjNumTab = (NumSubTabVb) sourceBalTypeAC.get(Ctr);
				if(ValidationUtil.isValid(dbpFrlMemoMappingsVb.getSourceBalType())){%>
					<option <%if ((Integer.parseInt(dbpFrlMemoMappingsVb.getSourceBalType()))==vObjNumTab.getNumSubTab()){%>Selected <%}%> value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
				<%}else{%>
					<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
				<%}}%>
				</select>
		</td>
	</tr>
	<tr>
		<td nowrap="nowrap" id="tdID" style="padding-left:10px "><message:message code="frlLineStart" /></td>
		 <td id="tdID">
			<input readonly='readonly' type="text"  style="width: 272px;text-transform: uppercase;" 
			autocomplete="off" maxlength="8" size="20" class=" x-form-text x-form-field" value="<%=dbpFrlMemoMappingsVb.getFrlLineStart()%>" id="txtFrlLineStart" name="frlLineStart">
		</td>
		<td nowrap="nowrap" id="tdID"><message:message code="description" /></td>
		 <td id="tdID">
			<input readonly='readonly' type="text" style="width: 250px;" autocomplete="off" size="25" 
			maxlength="45" value="<%=dbpFrlMemoMappingsVb.getFrlLineStartDesc()%>" id="txtFrlLineStartDesc" name="frlLineStartDesc" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>
		<td nowrap="nowrap" id="tdID" style="padding-left:10px "><message:message code="frlLineEnd" /></td>
		 <td id="tdID">
			<input readonly='readonly' type="text" style="width: 272px;text-transform: uppercase;" 
			autocomplete="off" maxlength="8" size="20" class=" x-form-text x-form-field" value="<%=dbpFrlMemoMappingsVb.getFrlLineEnd()%>" id="txtFrlLineEnd" name="frlLineEnd">
		</td>
		<td nowrap="nowrap" id="tdID"><message:message code="description" /></td>
		 <td id="tdID">
			<input readonly='readonly' type="text" style="width: 250px;" autocomplete="off" size="25" 
			maxlength="45" value="<%=dbpFrlMemoMappingsVb.getFrlLineEndDesc()%>" id="txtFrlLineEndDesc" name="frlLineEndDesc" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>
		<td nowrap="nowrap" id="tdID" style="padding-left:10px "><message:message code="mrlLine" /></td>
		 <td id="tdID">
			<input readonly='readonly' type="text" style="width: 272px;text-transform: uppercase;" 
			autocomplete="off" maxlength="7" size="20" class=" x-form-text x-form-field" value="<%=dbpFrlMemoMappingsVb.getMrlLine()%>" id="txtMrlLine" name="mrlLine">
		</td>
		<td nowrap="nowrap" id="tdID"><message:message code="description" /></td>
		 <td id="tdID">
			<input readonly='readonly' type="text" style="width: 250px;" autocomplete="off" size="25" 
			maxlength="45" value="<%=dbpFrlMemoMappingsVb.getMrlLineDesc()%>" id="txtMrlLineDesc" name="mrlLineDesc" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>
		<td nowrap="nowrap" id="tdID" style="padding-left:10px "><message:message code="bsGL" /></td>
		 <td id="tdID">
			<input readonly='readonly' type="text" style="width: 272px;text-transform: uppercase;" 
			autocomplete="off" maxlength="12" size="20" class=" x-form-text x-form-field" value="<%=dbpFrlMemoMappingsVb.getBsGl()%>" id="txtBsGl" name="bsGl">
		</td>
		<td nowrap="nowrap" id="tdID"><message:message code="description" /></td>
		 <td id="tdID">
			<input readonly='readonly' type="text" style="width: 250px;" autocomplete="off" size="25" 
			maxlength="45" value="<%=dbpFrlMemoMappingsVb.getBsGlDesc()%>" id="txtBsGlDesc" name="bsGlDesc" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>
		<td nowrap="nowrap" id="tdID" style="padding-left:10px "><message:message code="plGL" /></td>
		 <td id="tdID">
			<input readonly='readonly' type="text" style="width: 272px;text-transform: uppercase;	" 
			autocomplete="off" maxlength="12" size="20" class=" x-form-text x-form-field" value="<%=dbpFrlMemoMappingsVb.getPlGl()%>" id="txtPlGl" name="plGl">
		</td>
		<td nowrap="nowrap" id="tdID"><message:message code="description" /></td>
		 <td id="tdID">
			<input readonly='readonly' type="text" style="width: 250px;" autocomplete="off" size="25" 
			maxlength="45" value="<%=dbpFrlMemoMappingsVb.getPlGlDesc()%>" id="txtPlGlDesc" name="plGlDesc" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>
		<td nowrap="nowrap" id="tdID" style="padding-left:10px "><message:message code="glEnrichId" /></td>
			 <td id="tdID">
				<input readonly='readonly' type="text" maxlength="4" style="width: 272px;text-transform: uppercase;" autocomplete="off" size="20" 
				class=" x-form-text x-form-field" value="<%=dbpFrlMemoMappingsVb.getGlEnrichId()%>" name="glEnrichId" id="txtGlEnrichId">
		</td>
		<td nowrap="nowrap" id="tdID" ><message:message code="description" /></td>
			 <td id="tdID">
				<input readonly='readonly' type="text" style="width: 250px;" autocomplete="off" size="25" 
				maxlength="45" value="<%=dbpFrlMemoMappingsVb.getGlEnrichIdDesc()%>" id="txtGLEnrichIdDesc" name="glEnrichIdDesc" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>
		<td nowrap="nowrap" id="tdI" style="padding-left:10px "><message:message code="officeAccountStart" /></td>
		<td id="tdID">
				<input readonly='readonly' type="text" style="width: 272px;text-transform: uppercase;" autocomplete="off" size="25" 
				maxlength="20" value="<%=dbpFrlMemoMappingsVb.getOfficeAccountStart()%>" id="txtOfficeAccountStart" name="officeAccountStart" class=" x-form-text x-form-field">
		</td>
		<td nowrap="nowrap" id="tdID"><message:message code="description" /></td>
			 <td id="tdID">
				<input readonly='readonly' type="text" style="width: 250px;" autocomplete="off" size="25" 
				maxlength="45" value="<%=dbpFrlMemoMappingsVb.getOfficeAccountStartDesc()%>" id="txtOfficeAccountStartDesc" name="officeAccountStartDesc" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>	
		<td nowrap="nowrap" id="tdCustomerId" style="padding-left:10px "><message:message code="officeAccountEnd" /></td>
		<td id="tdID">
			<input readonly='readonly' type="text" style="width: 272px;text-transform: uppercase;" 
			autocomplete="off" maxlength="20" size="20" class=" x-form-text x-form-field" value="<%=dbpFrlMemoMappingsVb.getOfficeAccountEnd()%>" id="txtOfficeAccountEnd" name="officeAccountEnd">
		</td>
		<td nowrap="nowrap" id="tdID"><message:message code="description" /></td>
			 <td id="tdID">
				<input readonly='readonly' type="text" style="width: 250px;" autocomplete="off" size="25" 
				maxlength="45" value="<%=dbpFrlMemoMappingsVb.getOfficeAccountEndDesc()%>" id="txtOfficeAccountEndDesc" name="officeAccountEndDesc" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>
		<td id="tdSourceId" style="padding-left:10px " nowrap><message:message code="productAttributeLevel" /></td>
		<td id="tdID">
				<select class="chosen-select" disabled="true"  name="productAttributeLevel" id="lstProductAttributeLevel" style="width:280px;">
				<option name="productAttributeLevel" value=""><message:message code="select" /></option>
				<% for (Ctr = 0; Ctr < productAttributeLevelsAC.size(); Ctr++){
					vObjAlphaTab = (AlphaSubTabVb) productAttributeLevelsAC.get(Ctr);
					if (dbpFrlMemoMappingsVb.getProductAttributeLevel().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
					<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
					<%}else{%>
					<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
					<%}}%>
				</select>
			</td>
			<td nowrap="nowrap" id="tdID"><message:message code="productAttribute" /></td>
				<td id="tdID"><input readonly='readonly' class=" x-form-text x-form-field"
					type="text" autocomplete="off" name="productAttribute"
					style="width: 250px;text-transform: uppercase;" maxlength="8" id="txtProductAttribute"
					value="<%=dbpFrlMemoMappingsVb.getProductAttribute()%>"> 
			</td>
		</tr>
		<tr>
			<td id="tdId" style="padding-left:10px " nowrap><message:message code="currencyOperand" /></td>
			<td id="tdID">
				<select class="chosen-select" disabled="true"  name="currencyOperand" id="lstCurrencyOperand" style="width:280px;">
				<option name="currencyOperand" value=""><message:message code="select" /></option>
				<% for (Ctr = 0; Ctr < currencyOperandAC.size(); Ctr++){
					vObjAlphaTab = (AlphaSubTabVb) currencyOperandAC.get(Ctr);
					if (dbpFrlMemoMappingsVb.getCurrencyOperand().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
					<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
					<%}else{%>
					<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
					<%}}%>
				</select>
			</td>
			<td nowrap="nowrap" id="tdCustomerId" style="padding-top: 10Px;"><message:message code="currency" /></td>
				<td id="tdID">
					<input readonly='readonly' type="text" style="width: 250px;text-transform: uppercase;" 
					autocomplete="off" maxlength="3" size="20" class=" x-form-text x-form-field" value="<%=dbpFrlMemoMappingsVb.getCurrency()%>" id="txtCurrency" name="currency">
				</td>
		</tr>
		<tr>
			<td nowrap="nowrap" id="tdFinancialAttribute1" style="padding-left:10px "><message:message code="financialAttribute1"/></td>
			<td id="tdID">
				<input readonly='readonly' type="text" style="width: 272px;text-transform: uppercase" autocomplete="off" size="25" 
				maxlength="12" value="<%=dbpFrlMemoMappingsVb.getFinancialAttribute1()%>" id="txtFinancialAttribute1" name="financialAttribute1" class=" x-form-text x-form-field">
			</td>
			<td nowrap="nowrap" id="tdFinancialAttribute2" style="padding-top: 10Px;"><message:message code="financialAttribute2"/></td>
			<td id="tdID">
				<input readonly='readonly' type="text" style="width: 250px;text-transform: uppercase" autocomplete="off" size="25" 
				maxlength="12" value="<%=dbpFrlMemoMappingsVb.getFinancialAttribute2()%>" id="txtFinancialAttribute2" name="financialAttribute2" class=" x-form-text x-form-field">
			</td>
		</tr>
		<tr>
			<td nowrap="nowrap" id="tdFinancialAttribute3" style="padding-left:10px "><message:message code="financialAttribute3"/></td>
			<td id="tdID">
				<input readonly='readonly' type="text" style="width: 272px;text-transform: uppercase" autocomplete="off" size="25" 
				maxlength="12" value="<%=dbpFrlMemoMappingsVb.getFinancialAttribute3()%>" id="txtFinancialAttribute3" name="financialAttribute3" class=" x-form-text x-form-field">
			</td>
		</tr>
		<tr>
			<td colspan="6" id="tdID"><hr id="hrcol"></td>
		</tr>	
		<tr>
			<td colspan="4" id="tdID"><label style="font-size:12px;color: #29ABE1 !important"><message:message code="customers"/></label></td>
		</tr>
		<tr>
			<td nowrap="nowrap" id="tdID" style="padding-left:10px "><message:message code="cbOrgCode"/></td>
			<td id="tdID">
			<select class="chosen-select" disabled="true"  name="cbOrgCode" id="lstCbOrgCode" style="width:280px;">
			<option name="cbOrgCode" value="-1"><message:message code="select" /></option>
			<% for (Ctr = 0; Ctr < cbOrgCodeAC.size(); Ctr++){
				vObjAlphaTab = (AlphaSubTabVb) cbOrgCodeAC.get(Ctr);
				if (dbpFrlMemoMappingsVb.getCbOrgCode().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
					<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}else{%>
					<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}}%>
			</select>
		</td>
		<td nowrap="nowrap" id="tdID"><message:message code="cbEconomicActCode"/></td>
		<td id="tdID">
			<select class="chosen-select" disabled="true"  name="cbEconomicActCode" id="lstCbEconomicActCode" style="width:258px;">
			<option name="cbEconomicActCode" value="-1"><message:message code="select" /></option>
			<% for (Ctr = 0; Ctr < cbEconomicActAC.size(); Ctr++){
				vObjAlphaTab = (AlphaSubTabVb) cbEconomicActAC.get(Ctr);
				if (dbpFrlMemoMappingsVb.getCbEconomicActCode().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
					<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}else{%>
					<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}}%>
			</select>
		</td>
		</tr>
		<tr>
			<td id="tdId" style="padding-left:10px " nowrap><message:message code="domicileOperand" /></td>
			<td id="tdID">
				<select class="chosen-select" disabled="true"  name="domicileOperand" id="lstDomicileOperand" style="width: 280px;">
				<option name="domicileOperand" value=""><message:message code="select" /></option>
				<% for (Ctr = 0; Ctr < domicleOperandAC.size(); Ctr++){
					vObjAlphaTab = (AlphaSubTabVb) domicleOperandAC.get(Ctr);
					if (dbpFrlMemoMappingsVb.getDomicileOperand().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
					<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
					<%}else{%>
					<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
					<%}}%>
				</select>
			</td>
			<td nowrap="nowrap" id="tdID"><message:message code="cbDomicile" /></td>
		 <td id="tdID">
			<input readonly='readonly' type="text" style="width: 250px;text-transform: uppercase;" autocomplete="off" size="25"  
			maxlength="2" value="<%=dbpFrlMemoMappingsVb.getCbDomicile()%>" id="txtCbDomicile" name="cbDomicile" class=" x-form-text x-form-field">
		</td>
		</tr>
		<tr>
			<td id="tdId" style="padding-left:10px " nowrap><message:message code="nationalityOperand" /></td>
			<td id="tdID">
				<select class="chosen-select" disabled="true"  name="nationalityOperand" id="lstNationalityOperand" style="width:280px;">
				<option name="nationalityOperand" value=""><message:message code="select" /></option>
				<% for (Ctr = 0; Ctr < nationalityOperandAC.size(); Ctr++){
					vObjAlphaTab = (AlphaSubTabVb) nationalityOperandAC.get(Ctr);
					if (dbpFrlMemoMappingsVb.getNationalityOperand().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
					<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
					<%}else{%>
					<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
					<%}}%>
				</select>
			</td>
			<td nowrap="nowrap" id="tdID"><message:message code="cbNationality" /></td>
		 <td id="tdID">
			<input readonly='readonly' type="text" style="width: 250px;text-transform: uppercase;" autocomplete="off" size="25" 
			maxlength="2" value="<%=dbpFrlMemoMappingsVb.getCbNationality()%>" id="txtCbNationality" name="cbNationality" class=" x-form-text x-form-field">
		</td>
		</tr>
		<tr>
			<td id="tdId" style="padding-left:10px " nowrap><message:message code="residenceOperand" /></td>
			<td id="tdID">
				<select class="chosen-select" disabled="true"  name="residenceOperand" id="lstResidenceOperand" style="width:280px;">
				<option name="residenceOperand" value=""><message:message code="select" /></option>
				<% for (Ctr = 0; Ctr < residencyOperandAC.size(); Ctr++){
					vObjAlphaTab = (AlphaSubTabVb) residencyOperandAC.get(Ctr);
					if (dbpFrlMemoMappingsVb.getResidenceOperand().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
					<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
					<%}else{%>
					<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
					<%}}%>
				</select>
			</td>
			<td nowrap="nowrap" id="tdID"><message:message code="cbResidence" /></td>
			 <td id="tdID">
				<input readonly='readonly' type="text" style="width: 250px;text-transform: uppercase;" autocomplete="off" size="25" 
				maxlength="2" value="<%=dbpFrlMemoMappingsVb.getCbResidence()%>" id="txtCbResidence" name="cbResidence" class=" x-form-text x-form-field">
			</td>
		</tr>
		<tr>
			<td nowrap="nowrap" id="tdID" style="padding-left:10px "><message:message code="naicsCode" /></td>
			 <td id="tdID">
				<input readonly='readonly' type="text" style="width: 272px" autocomplete="off" size="25" 
				maxlength="6" value="<%=dbpFrlMemoMappingsVb.getNaicsCode()%>" id="txtNaicsCode" name="naicsCode" class=" x-form-text x-form-field">
			</td>
		</tr>
		<tr>
			<td colspan="6" id="tdID"><hr id="hrcol"></td>
		</tr>	
		<tr>
			<td colspan="4" id="tdID"><label style="font-size:12px;color: #29ABE1 !important"><message:message code="contracts"/></label></td>
		</tr>
		<tr>
			<td nowrap="nowrap" id="tdID" style="padding-left:10px "><message:message code="cbOrgCOde1"/></td>
			<td id="tdID">
			<select class="chosen-select" disabled="true"  name="cbOrgCode1" id="lstCbOrgCode1" style="width:280px;">
			<option name="cbOrgCode1" value="-1"><message:message code="select" /></option>
			<% for (Ctr = 0; Ctr < cbOrgCode1AC.size(); Ctr++){
				vObjAlphaTab = (AlphaSubTabVb) cbOrgCode1AC.get(Ctr);
				if (dbpFrlMemoMappingsVb.getCbOrgCode1().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
				<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}else{%>
				<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}}%>
			</select>
		</td>
			<td nowrap="nowrap" id="tdID"><message:message code="cbOrgCOde2"/></td>
			<td id="tdID">
				<select class="chosen-select" disabled="true"  name="cbOrgCode2" id="lstCbOrgCode2" style="width:258px;">
				<option name="cbOrgCode2" value="-1"><message:message code="select" /></option>
				<% for (Ctr = 0; Ctr < cbOrgCode2AC.size(); Ctr++){
					vObjAlphaTab = (AlphaSubTabVb) cbOrgCode2AC.get(Ctr);
					if (dbpFrlMemoMappingsVb.getCbOrgCode2().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
					<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
					<%}else{%>
					<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
					<%}}%>
				</select>
			</td>
		</tr>
		<tr>
		<td nowrap="nowrap" id="tdID" style="padding-left:10px "><message:message code="cbOrgCOde3"/></td>
		<td id="tdID">
			<select class="chosen-select" disabled="true"  name="cbOrgCode3" id="lstCbOrgCode3" style="width:280px;">
			<option name="cbOrgCode3" value="-1"><message:message code="select" /></option>
			<% for (Ctr = 0; Ctr < cbOrgCode3AC.size(); Ctr++){
				vObjAlphaTab = (AlphaSubTabVb) cbOrgCode3AC.get(Ctr);
				if (dbpFrlMemoMappingsVb.getCbOrgCode3().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
				<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}else{%>
				<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}}%>
			</select>
		</td>
	</tr>
	<tr>
			<td nowrap="nowrap" id="tdID" style="padding-left:10px "><message:message code="daysRemainingMatStart" /></td>
				<td id="tdID"><input readonly='readonly' type="text" style="width: 272px;text-align: right;"
					autocomplete="off" size="25" maxlength="6"
					value="<%=dbpFrlMemoMappingsVb.getDaysRemainingMatStart()%>" id="txtDaysRemainingMatStart"
				    name="daysRemainingMatStart" class=" x-form-text x-form-field">
			</td>
			<td nowrap="nowrap" id="tdID"><message:message code="daysRemainingMatEnd" /></td>
				<td id="tdID"><input readonly='readonly' type="text" style="width: 250px;text-align: right;"
					autocomplete="off" size="25" maxlength="6"
					value="<%=dbpFrlMemoMappingsVb.getDaysRemainingMatEnd()%>" id="txtDaysRemainingMatEnd"
				    name="daysRemainingMatEnd" class=" x-form-text x-form-field">
			</td>
		</tr>
		<tr>
			<td nowrap="nowrap" id="tdID" style="padding-left:10px "><message:message code="daysStartMatStart" /></td>
				<td id="tdID"><input readonly='readonly' type="text" style="width: 272px;text-align: right;"
					autocomplete="off" size="25" maxlength="6"
					value="<%=dbpFrlMemoMappingsVb.getDaysStartMatStart()%>" id="txtDaysStartMatStart"
				    name="daysStartMatStart" class=" x-form-text x-form-field">
			</td>
			<td nowrap="nowrap" id="tdID"><message:message code="daysStartMatEnd" /></td>
				<td id="tdID"><input readonly='readonly' type="text" style="width: 250px;text-align: right;"
					autocomplete="off" size="25" maxlength="6"
					value="<%=dbpFrlMemoMappingsVb.getDaysStartMatEnd()%>" id="txtDaysStartMatEnd"
				    name="daysStartMatEnd" class=" x-form-text x-form-field">
			</td>
		</tr>
		<tr>
		<td id="tdSourceId" style="padding-left:10px " nowrap><message:message code="sourceId" /></td>
			<td id="tdID">
				<select class="chosen-select" disabled="true"  name="sourceId" id="lstSourceId" style="width:280px;">
				<option name="sourceId" value=""><message:message code="select" /></option>
				<%
					for (Ctr = 0; Ctr < sourceIdAC.size(); Ctr++){
							vObjNumTab = (NumSubTabVb) sourceIdAC.get(Ctr);
							if(ValidationUtil.isValid(dbpFrlMemoMappingsVb.getSourceId())){
							if (dbpFrlMemoMappingsVb.getSourceId() == vObjNumTab.getNumSubTab()) {
				%>
					<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
				<%}}else{%>
					<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
				<%}}%>
				</select>
			</td>
		</tr>
		<tr>
			<td nowrap="nowrap" id="tdID" style="padding-left:10px "><message:message code="dealType" /></td>
			 <td id="tdID">
				<input readonly='readonly' type="text" style="width: 272px;text-transform: uppercase;" autocomplete="off" size="25" 
				maxlength="20" value="<%=dbpFrlMemoMappingsVb.getDealType()%>" id="txtDealType" name="dealType" class=" x-form-text x-form-field">
			</td>
			<td nowrap="nowrap" id="tdID"><message:message code="DealSubType" /></td>
			 <td id="tdID">
				<input readonly='readonly' type="text" style="width: 250px;text-transform: uppercase;" autocomplete="off" size="25" 
				maxlength="40" value="<%=dbpFrlMemoMappingsVb.getDealSubType()%>" id="txtDealSubType" name="dealSubType" class=" x-form-text x-form-field">
			</td>
		</tr>
		<tr>
			<td nowrap="nowrap" id="tdID" style="padding-left:10px "><message:message code="issueCategory"/></td>
			<td id="tdID">
				<select class="chosen-select" disabled="true" name="issueCategory" id="lstIssueCategory" style="width:280px;">
				<option name="issueCategory" value=""><message:message code="select" /></option>
				<% for (Ctr = 0; Ctr < issueCategoryAC.size(); Ctr++){
					vObjAlphaTab = (AlphaSubTabVb) issueCategoryAC.get(Ctr);
					if (dbpFrlMemoMappingsVb.getIssueCategory().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
					<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
					<%}else{%>
					<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
					<%}}%>
				</select>
			</td>
			<td nowrap="nowrap" id="tdID"><message:message code="issueType"/></td>
			<td id="tdID">
				<select class="chosen-select" disabled="true"  name="issueType" id="lstIssueType" style="width:258px;">
				<option name="issueType" value=""><message:message code="select" /></option>
				<% for (Ctr = 0; Ctr < issueTypeAC.size(); Ctr++){
					vObjAlphaTab = (AlphaSubTabVb) issueTypeAC.get(Ctr);
					if (dbpFrlMemoMappingsVb.getIssueType().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
					<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
					<%}else{%>
					<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
					<%}}%>
				</select>
			</td>
		</tr>
		<tr>
		<td nowrap="nowrap" id="tdID" style="padding-left:10px "><message:message code="issuePortfolioType"/></td>
			<td id="tdID">
				<select class="chosen-select" disabled="true"  name="issuePortfolioType" id="lstIssuePortfolioType" style="width:280px;">
				<option name="issuePortfolioType" value=""><message:message code="select" /></option>
				<% for (Ctr = 0; Ctr < issuePortfolioTypeAC.size(); Ctr++){
					vObjAlphaTab = (AlphaSubTabVb) issuePortfolioTypeAC.get(Ctr);
					if (dbpFrlMemoMappingsVb.getIssuePortfolioType().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
					<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
					<%}else{%>
					<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
					<%}}%>
				</select>
			</td>
			<td nowrap="nowrap" id="tdID"><message:message code="quotedUnquoted1"/></td>
			<td id="tdID">
				<select class="chosen-select" disabled="true"  name="quotedUnquoted" id="lstQuotedUnquoted" style="width:258px;">
				<option name="quotedUnquoted" value=""><message:message code="select" /></option>
				<% for (Ctr = 0; Ctr < quotedUnquotedAC.size(); Ctr++){
					vObjAlphaTab = (AlphaSubTabVb) quotedUnquotedAC.get(Ctr);
					if (dbpFrlMemoMappingsVb.getQuotedUnquoted().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
					<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
					<%}else{%>
					<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
					<%}}%>
				</select>
			</td>
		</tr>
		<tr>
		<td nowrap="nowrap" id="tdID" style="padding-left:10px "><message:message code="IssueGovtNongov"/></td>
			<td id="tdID">
				<select class="chosen-select" disabled="true"  name="issueGovtNongov" id="lstIssueGovtNongov" style="width:280px;">
				<option name="issueGovtNongov" value=""><message:message code="select" /></option>
				<% for (Ctr = 0; Ctr < issueGovtNonGovtAC.size(); Ctr++){
					vObjAlphaTab = (AlphaSubTabVb) issueGovtNonGovtAC.get(Ctr);
					if (dbpFrlMemoMappingsVb.getIssueGovtNongov().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
					<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
					<%}else{%>
					<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
					<%}}%>
				</select>
			</td>
			<td nowrap="nowrap" id="tdID"><message:message code="issueMarketType"/></td>
			<td id="tdID">
				<select class="chosen-select" disabled="true"  name="issueMarketType" id="lstIssueMarketType" style="width:258px;">
				<option name="issueMarketType" value=""><message:message code="select" /></option>
				<% for (Ctr = 0; Ctr < issueMarketTypeAC.size(); Ctr++){
					vObjAlphaTab = (AlphaSubTabVb) issueMarketTypeAC.get(Ctr);
					if (dbpFrlMemoMappingsVb.getIssueMarketType().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
					<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
					<%}else{%>
					<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
					<%}}%>
				</select>
			</td>
		</tr>
		<tr>
		<td nowrap="nowrap" id="tdID" style="padding-left:10px "><message:message code="fixedFloatingInd"/></td>
			<td id="tdID">
				<select class="chosen-select" disabled="true"  name="fixedFloatingInd" id="lstFixedFloatingInd" style="width:280px;">
				<option name="fixedFloatingInd" value=""><message:message code="select" /></option>
				<% for (Ctr = 0; Ctr < fixedFolatingIndAC.size(); Ctr++){
					vObjAlphaTab = (AlphaSubTabVb) fixedFolatingIndAC.get(Ctr);
					if (dbpFrlMemoMappingsVb.getFixedFloatingInd().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
					<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
					<%}else{%>
					<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
					<%}}%>
				</select>
			</td>
		<td nowrap="nowrap" id="tdID"><message:message code="optionType"/></td>
			<td id="tdID">
				<select class="chosen-select" disabled="true"  name="optionType" id="lstOptionType" style="width:258px;">
				<option name="optionType" value=""><message:message code="select" /></option>
				<% for (Ctr = 0; Ctr < optionTypeAC.size(); Ctr++){
					vObjAlphaTab = (AlphaSubTabVb) optionTypeAC.get(Ctr);
					if (dbpFrlMemoMappingsVb.getOptionType().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
					<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
					<%}else{%>
					<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
					<%}}%>
				</select>
			</td>
		</tr>
		<tr>
		<td nowrap="nowrap" id="tdID" style="padding-left:10px "><message:message code="putCallInd"/></td>
			<td id="tdID">
				<select class="chosen-select" disabled="true"  name="putCallInd" id="lstPutCallInd" style="width:280px;">
				<option name="putCallInd" value=""><message:message code="select" /></option>
				<% for (Ctr = 0; Ctr < putCalIndiAC.size(); Ctr++){
					vObjAlphaTab = (AlphaSubTabVb) putCalIndiAC.get(Ctr);
					if (dbpFrlMemoMappingsVb.getPutCallInd().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
					<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
					<%}else{%>
					<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
					<%}}%>
				</select>
			</td>
			<td nowrap="nowrap" id="tdID"><message:message code="hedgeTradeInd"/></td>
			<td id="tdID">
				<select class="chosen-select" disabled="true"  name="hedgeTradingInd" id="lstHedgeTradingInd" style="width:258px;">
				<option name="hedgeTradingInd" value=""><message:message code="select" /></option>
				<% for (Ctr = 0; Ctr < hedgeTradingAC.size(); Ctr++){
					vObjAlphaTab = (AlphaSubTabVb) hedgeTradingAC.get(Ctr);
					if (dbpFrlMemoMappingsVb.getHedgeTradingInd().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
					<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
					<%}else{%>
					<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
					<%}}%>
				</select>
			</td>
		</tr>
		<tr>
			<td nowrap="nowrap" id="tdID" style="padding-left:10px "><message:message code="portfolioType"/></td>
			<td id="tdID">
				<select class="chosen-select" disabled="true"  name="portfolioType" id="lstPortfolioType" style="width:280px;">
				<option name="portfolioType" value=""><message:message code="select" /></option>
				<% for (Ctr = 0; Ctr < portfolioTypeAC.size(); Ctr++){
					vObjAlphaTab = (AlphaSubTabVb) portfolioTypeAC.get(Ctr);
					if (dbpFrlMemoMappingsVb.getPortfolioType().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
					<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
					<%}else{%>
					<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
					<%}}%>
				</select>
			</td>
		</tr>
		<tr>
			<td nowrap="nowrap" id="tdID" style="padding-left:10px "><message:message code="contractAttribute1"/></td>
			<td id="tdID">
				<select class="chosen-select" disabled="true"  name="contractAttribute1" id="lstContractAttribute1" style="width:280px;">
				<option name="contractAttribute1" value=""><message:message code="select" /></option>
				<% for (Ctr = 0; Ctr < contractAttribute1AC.size(); Ctr++){
					vObjAlphaTab = (AlphaSubTabVb) contractAttribute1AC.get(Ctr);
					if (dbpFrlMemoMappingsVb.getContractAttribute1().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
					<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
					<%}else{%>
					<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
					<%}}%>
				</select>
			</td>
			<td nowrap="nowrap" id="tdID"><message:message code="contractAttribute2"/></td>
			<td id="tdID">
				<select class="chosen-select" disabled="true"  name="contractAttribute2" id="lstContractAttribute2" style="width:258px;">
				<option name="contractAttribute2" value=""><message:message code="select" /></option>
				<% for (Ctr = 0; Ctr < contractAttribute2AC.size(); Ctr++){
					vObjAlphaTab = (AlphaSubTabVb) contractAttribute2AC.get(Ctr);
					if (dbpFrlMemoMappingsVb.getContractAttribute2().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
					<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
					<%}else{%>
					<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
					<%}}%>
				</select>
			</td>
		</tr>
		<tr>
			<td nowrap="nowrap" id="tdID" style="padding-left:10px "><message:message code="contractAttribute3"/></td>
			<td id="tdID">
				<select class="chosen-select" disabled="true"  name="contractAttribute3" id="lstContractAttribute3" style="width:280px;">
				<option name="contractAttribute3" value=""><message:message code="select" /></option>
				<% for (Ctr = 0; Ctr < contractAttribute3AC.size(); Ctr++){
					vObjAlphaTab = (AlphaSubTabVb) contractAttribute2AC.get(Ctr);
					if (dbpFrlMemoMappingsVb.getContractAttribute3().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
					<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
					<%}else{%>
					<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
					<%}}%>
				</select>
			</td>
		</tr>
		<tr>
		<td nowrap="nowrap" id="tdID"></td>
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
