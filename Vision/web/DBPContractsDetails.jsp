<%@page import="com.vision.vb.AccountsVb"%>
<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@include file="taglib_includes.jsp" %>
<%@include file="MagnifierFunction.jsp"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
 <%@page import="com.vision.util.Constants"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.wb.MenuWb"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.vb.DBPContractsVb"%>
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
  	ArrayList<DBPContractsVb> dbpContractsList     = null;
  	String strMakerName       = "";
	String strVerifierName    = "";
	NumSubTabVb vObjNumTab   = null;
	DBPContractsVb dbpContractsVb = null;
	ExceptionCode exceptionCode = null;
	ArrayList statusAC = null;
	ArrayList contractStatusAC = null;
	ArrayList recordIAC = null;
	ArrayList sourceIdAC = null;
	ArrayList visionSbuAC = null;
	ArrayList accrualStatusAC = null;
	ArrayList recordTypeAC = null;
	ArrayList<AlphaSubTabVb> dbpStatusAC = null;
	AlphaSubTabVb vObjAlphaTab = null;
	int queryPopupLength = -1;
	if(httpses.getAttribute("DetailsExceptionCode")!=null){
		exceptionCode = (ExceptionCode)httpses.getAttribute("DetailsExceptionCode");
		dbpContractsVb = (DBPContractsVb)exceptionCode.getOtherInfo();
		actionType = exceptionCode.getActionType();
		List list = (ArrayList)exceptionCode.getRequest();
		List list1 = (ArrayList)exceptionCode.getResponse();
		if(list1 != null && list1.size()>0)
			dbpContractsVb = (DBPContractsVb)list1.get(0);
		else
			dbpContractsVb = new DBPContractsVb();
		if (list != null && list.size()>0){
			statusAC = (ArrayList) list.get(0);
			recordTypeAC = (ArrayList) list.get(2);
			sourceIdAC = (ArrayList) list.get(3);
			accrualStatusAC = (ArrayList) list.get(4);
			contractStatusAC = (ArrayList) list.get(4);
			visionSbuAC = (ArrayList) list.get(5);
			dbpStatusAC = (ArrayList) list.get(6);
			ExceptionCode expCode = (ExceptionCode) list.get(7);
			dbpContractsList =  (ArrayList)expCode.getResponse();
		}		
	}
%>
<script src="js/jquery-ui.js"></script>
<script>
$( "#lightcontentSelection" ).draggable({ handle: ".wowwindow-controlbar" });
screenVerificationReqd = '<%=dbpContractsVb.isVerificationRequired()%>';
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
	if(errorCode=='032-'){   //mis_currency  
		document.getElementById('txtMisCurrency').className = "highlightOnHover";
	}else{
		document.getElementById('txtMisCurrency').className = " x-form-text x-form-field";
	}
	if(errorCode=='252'){   //gl_enrich    
		document.getElementById('txtGLEnrichId').className = "highlightOnHover";
	}else{
		document.getElementById('txtGLEnrichId').className = " x-form-text x-form-field";
	}
	if(errorCode=='074'){   //gl_enrich    
		document.getElementById('txtCustomerId').className = "highlightOnHover";
	}else{
		document.getElementById('txtCustomerId').className = " x-form-text x-form-field";
	}
	if(errorCode=='259'){   //gl_enrich    
		document.getElementById('txtIssueId').className = "highlightOnHover";
	}else{
		document.getElementById('txtIssueId').className = " x-form-text x-form-field";
	}
	if(errorCode=='170-PGL'){   //gl_enrich    
		document.getElementById('txtPrincipalGl').className = "highlightOnHover";
	}else{
		document.getElementById('txtPrincipalGl').className = " x-form-text x-form-field";
	}
	if(errorCode=='155'){   //gl_enrich    
		document.getElementById('txtPoolCode').className = "highlightOnHover";
	}else{
		document.getElementById('txtPoolCode').className = " x-form-text x-form-field";
	}
	if(errorCode=='223'){   //gl_enrich    
		document.getElementById('txtAccountOfficer').className = "highlightOnHover";
	}else{
		document.getElementById('txtAccountOfficer').className = " x-form-text x-form-field";
	}
	if(errorCode=='005-MSU'){
		hilightComboClass("lstVisionSbu");
	}else{
		unHilightComboClass("lstVisionSbu");
	}	
}
</script>
<div class="wowwindow-controlbar">
	<div class="close" style="cursor:pointer;margin-top:5px;" onClick="fnClose();"></div>
	<div class="wowwindow-title"><message:message code="dbpContractsDetails" /></div>
 </div>
<div class="slidingDivSelection" style="display: block;width: 100%;height: 650px;position: 5px;overflow: auto;border-color: #34549A;border:none !important;">
<form method="POST" name="frmDBPAccountsDetails" id="frmDBPAccountsDetails" width="100%">
	<input type="hidden" name="txtSelectedErrorCode" id="txtSelectedErrorCode" value=""/>
	<input type="hidden" name="txtChildRecodCount" id="txtChildRecodCount" value="<%=(dbpContractsList!=null && dbpContractsList.size()>0?dbpContractsList.size():1)%>"/>
   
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
 if(actionType.equalsIgnoreCase("Clear") == false && (dbpContractsList !=null && dbpContractsList.size() > 0 )){%>
	<%int intidx = 0;
	for(DBPContractsVb dbpAccountsTempVb : dbpContractsList){%>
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
<tbody>
	<tr>
		<td id="tdID" nowrap><message:message code="status" /></td>
		<td id="tdID">
			<select disabled="true" class="chosen-select"  name="status" id="lstStatus" style="width:270px;">
			<option name="status" value="-1"><message:message code="select" /></option>
			<% for (Ctr = 0; Ctr < statusAC.size(); Ctr++){
				vObjNumTab = (NumSubTabVb) statusAC.get(Ctr);
				if (dbpContractsVb.getStatus()== vObjNumTab.getNumSubTab()){%>
					<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
				<%}else{%>
					<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
				<%}}%>
			</select>
		</td>
		<td id="tdID" nowrap><message:message code="contractStatus" /></td>
		<td id="tdID">
			<select disabled="true" class="chosen-select"  name="contractStatus" id="lstContractStatus" style="width:391px;">
			<option name="contractStatus" value="-1"><message:message code="select" /></option>
			<% for (Ctr = 0; Ctr < contractStatusAC.size(); Ctr++){
				vObjNumTab = (NumSubTabVb) contractStatusAC.get(Ctr);
				if (dbpContractsVb.getContractStatus()== vObjNumTab.getNumSubTab()){%>
					<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
				<%}else{%>
					<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
				<%}}%>
			</select>
		</td>
	</tr>
	<tr>
		<td nowrap="" id="tdID"><message:message code="country" /></td>
		 <td id="tdID">
			<input type="text" style="width: 262px;text-transform: uppercase" autocomplete="off" size="25" readonly="readonly" 
			maxlength="2" value="<%=dbpContractsVb.getCountry()%>" id="txtCountry" name="country" class=" x-form-text x-form-field">
		</td>
		<td nowrap="" id="tdID"><message:message code="leBook" /></td>
		 <td id="tdID">
			<input type="text" style="width: 383px;text-transform: uppercase" autocomplete="off" size="25" readonly="readonly" 
			maxlength="2" value="<%=dbpContractsVb.getLeBook()%>" id="txtLeBook" name="leBook" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>
	<td nowrap="" id="tdID"><message:message code="contractSequenceNo" />&nbsp;<span style="color:red;">*</span></td>
		 <td id="tdID">
			<input type="text" style="width: 262px;text-align: right;" 
			autocomplete="off"  size="25" readonly="readonly"
			maxlength="12" value="<%=dbpContractsVb.getContractSequenceNumber()%>" id="txtContractSequenceNo" name="contractSequenceNumber" class=" x-form-text x-form-field">
		</td>
			
			<td nowrap="" id="tdContractId"><message:message code="contractId" /></td>
				<td id="tdID">
					<input type="text" readonly="readonly" 
					style="width: 383px;text-transform: uppercase" autocomplete="off" size="25" 
					maxlength="20" value="<%=dbpContractsVb.getContractId()%>" id="txtContractId" name="contractId" class=" x-form-text x-form-field">
				</td>
	</tr>
	<tr>
		<td nowrap="" id="tdID"><message:message code="customerId" /></td>
		<td id="tdID">
			<input type="text" style="width: 262px;text-transform: uppercase" readonly="readonly" 
             maxlength="14" autocomplete="off" size="20" class=" x-form-text x-form-field" value="<%=dbpContractsVb.getCustomerId()%>" name="customerId" id="txtCustomerId">
		</td>
		<td nowrap="" id="tdID"><message:message code="name" /></td>
		 <td id="tdID">
			<input type="text" style="width: 383px;text-transform: uppercase" autocomplete="off" size="25" readonly="readonly" 
			maxlength="80" value="<%=dbpContractsVb.getCustomerName()%>" id="txtCustomerName" name="customerIdDesc" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>	
		<td id="tdID" nowrap><message:message code="recordType" /></td>
		<td id="tdID">
			<select disabled="true" class="chosen-select"  name="recordType" id="lstRecordType" style="width:270px;">
			<option name="recordType" value="-1"><message:message code="select"/></option>
			<% for (Ctr = 0; Ctr < recordTypeAC .size(); Ctr++){
				vObjNumTab = (NumSubTabVb) recordTypeAC .get(Ctr);
			if (dbpContractsVb.getRecordType()== vObjNumTab.getNumSubTab()){%>
					<option Selected value = "<%=vObjNumTab.getNumSubTab()%>"><%=vObjNumTab.getDescription().trim()%></option>
				<%}else{%>
					<option value = "<%=vObjNumTab.getNumSubTab()%>" ><%=vObjNumTab.getDescription().trim()%></option>
				<%}}%>
			</select>
		</td>
		<td nowrap="" id="tdID"><message:message code="sourceId" /></td>
		<td id="tdID">
			<select disabled="true" class="chosen-select"  name="sourceId" id="lstSourceId" style="width:391px;">
			<option name="sourceId" value="-1"><message:message code="select"/></option>
			<% for (Ctr = 0; Ctr < sourceIdAC.size(); Ctr++){
				vObjNumTab = (NumSubTabVb) sourceIdAC.get(Ctr);
				if (dbpContractsVb.getSourceId()== vObjNumTab.getNumSubTab()){%>
					<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" > <%=vObjNumTab.getDescription().trim()%></option>
				<%}else{%>
					<option value = "<%=vObjNumTab.getNumSubTab()%>" ><%=vObjNumTab.getDescription().trim()%></option>
				<%}}%>
			</select>
		</td>
	</tr>
	<tr>	
	<td nowrap="" id="tdID"><message:message code="principalGL" /></td>
		 <td id="tdID">
			<input type="text" style="width: 262px;text-transform: uppercase" autocomplete="off" size="25" readonly="readonly" 
			maxlength="12" value="<%=dbpContractsVb.getPrincipalGl()%>" id="txtPrincipalGl" name="principalGl" class=" x-form-text x-form-field">
		</td>
	<td id="tdID"><message:message code="description" /></td>
		 <td id="tdID">
			<input type="text" maxlength="45" style="width: 383px;" autocomplete="off" size="20" 
			class=" x-form-text x-form-field" value="<%=dbpContractsVb.getPrincipalGlDesc()%>" name="principalGlDesc" id="txtPrincipalGlDesc" readonly="readonly">
		</td>
	</tr>
	<tr>	
	<td id="tdID"><message:message code="glEnrichId" /></td>
			 <td id="tdID">
			<input type="text"  readonly="readonly"   
			maxlength="4" style="width: 262px; text-transform: uppercase" autocomplete="off" size="20" 
			class=" x-form-text x-form-field" value="<%=dbpContractsVb.getGlEnrichId()%>" name="glEnrichId" id="txtGLEnrichId">
		</td>
			<td nowrap="" id="tdID"><message:message code="poolCode" /></td>
		 <td id="tdID">
			<input type="text" style="width: 383px;text-transform: uppercase" autocomplete="off" size="25" readonly="readonly" 
			maxlength="6" value="<%=dbpContractsVb.getPoolCode()%>" id="txtPoolCode" name="poolCode" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>
	<td nowrap id="tdID"><message:message code="misCurrencyMIS" /></td>
	<td id="tdID">
		<input type="text" readonly="readonly" maxlength="3"
			style="width: 262px;text-transform: uppercase" autocomplete="off" size="20" class=" x-form-text x-form-field" value="<%=dbpContractsVb.getMisCurrency()%>" 
			name="misCurrency" id="txtMisCurrency">
			</td>
		<td nowrap="" id="tdID"><message:message code="visionSBU" /></td>
		<td id="tdID">
			<select disabled="true" class="chosen-select"  name="visionSbu" id="lstVisionSbu" style="width:391px;">
			<option name="visionSbu" value="-1"><message:message code="select" /></option>
			<% for (Ctr = 0; Ctr < visionSbuAC.size(); Ctr++){
				vObjAlphaTab = (AlphaSubTabVb) visionSbuAC.get(Ctr);
				if (dbpContractsVb.getVisionSbu().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
					<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}else{%>
					<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}}%>
			</select>
		</td>
	</tr>
<tr>	
		<td nowrap="" id="tdID"><message:message code="visionOUC" /></td>
		<td id="tdID">
			<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="visionOuc" style="width: 262px;text-transform: uppercase"" 
			maxlength="10" id="txtVisionOUC" value="<%=dbpContractsVb.getVisionOuc()%>"  readonly="readonly">
		</td>
		<td nowrap="" id="tdID"><message:message code="description" /></td>
		 <td id="tdID">
			<input type="text" style="width: 383px;" autocomplete="off" size="25"  
			maxlength="45"  value="<%=dbpContractsVb.getVisionOucDesc()%>" readonly="readonly" id="txtVisionOUCDesc" name="visionOUCDesc" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>
		<td nowrap="" id="tdID"><message:message code="accountOfficer" /></td>
		 <td id="tdID">
			<input type="text" readonly="readonly" style="width: 262px;text-transform: uppercase" 
			autocomplete="off" maxlength="15" size="20" class=" x-form-text x-form-field" value="<%=dbpContractsVb.getAccountOfficer()%>" id="txtAccountOfficer" name="accountOfficer">
		</td>
		<td nowrap="" id="tdID"><message:message code="description" /></td>
		 <td id="tdID">
			<input type="text" style="width: 383px;text-transform: uppercase;" autocomplete="off" size="25" readonly="readonly" 
			maxlength="45" value="<%=dbpContractsVb.getAccountOfficerDesc()%>" readonly="readonly" id="txtAccountOfficerName" name="accountOfficerDesc" class=" x-form-text x-form-field">
		</td>
	</tr>
	 	<tr>	
		<td nowrap="" id="tdID"><message:message code="dealType" /></td>
		 <td id="tdID">
			<input type="text" style="width: 262px;text-transform: uppercase" autocomplete="off" size="25" readonly="readonly" 
			maxlength="20" value="<%=dbpContractsVb.getDealType()%>"
			 id="txtDealType" name="dealType" class=" x-form-text x-form-field"/>
		</td>
		<td nowrap="" id="tdID"><message:message code="subDealType" /></td>
		 <td id="tdID">
			<input type="text" style="width:383px;text-transform: uppercase;" autocomplete="off" size="25" readonly="readonly" 
			maxlength="40"  id="txtDealSubType" value="<%=dbpContractsVb.getDealSubType()%>"
			 name="DealSubType" class=" x-form-text x-form-field"/>
		</td>
	</tr>
		<tr>
			<td nowrap="" id="tdID"><message:message code="issueId" /></td>
			 <td id="tdID">
				<input type="text" style="width: 262px;text-transform: uppercase;" autocomplete="off" 
				size="25" readonly="readonly" 
				maxlength="15" value="<%=dbpContractsVb.getIssueId()!=null?dbpContractsVb.getIssueId():""%>" id="txtIssueId" name="issueId" class=" x-form-text x-form-field">
			</td>	
		<td nowrap="" id="tdID"><message:message code="startDate" /></td>
		  <td id="tdID">
			<input class=" x-form-text x-form-field" type="text"  autocomplete="off" style="width: 383px;" value="<%=dbpContractsVb.getStartDate()%>" 
			 name="startDate" id="txtStartDate" readonly="readonly" maxlength=10>
		</td>
		</tr>
		<tr>
		<td nowrap="" id="tdID"><message:message code="maturityDate" /></td>
		  <td id="tdID">
			<input class=" x-form-text x-form-field" type="text"  autocomplete="off" style="width:262px;" value="<%=dbpContractsVb.getMaturityDate()%>"
			 name="maturityDate" id="txtMaturityDate" readonly="readonly" maxlength=10>
		</td>
		<td nowrap="" id="tdID"><message:message code="daysRemainingMat" /></td>
				<td id="tdID"><input type="text" style="width: 383px;text-align: right;"
					autocomplete="off" size="25" maxlength="5" readonly="readonly"
					value="<%=dbpContractsVb.getDaysRemainingMat()%>" id="txtDaysStartMatEnd"
				    name="daysRemainingMat" class=" x-form-text x-form-field">
			</td>
		</tr>
	<tr>
			<td nowrap="" id="tdID"><message:message code="daysStartMat" /></td>
				<td id="tdID"><input type="text" style="width:262px;text-align: right;"
					autocomplete="off" size="25" maxlength="5" readonly="readonly"
					value="<%=dbpContractsVb.getDaysStartMat()%>" id="txtDaysStartMatStart"
				    name="daysStartMat" class=" x-form-text x-form-field">
			</td>
	<td nowrap id="tdID"><message:message code="interestRate" /></td>
		 <td id="tdID">
			<input type="text" style="width: 383px;text-align: right;" autocomplete="off" size="25" readonly="readonly"
			maxlength="7" value="<%=dbpContractsVb.getInterestRate()!=null?dbpContractsVb.getInterestRate():""%>" id="txtInterestRate" name="interestRate" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>	
		<td nowrap id="tdID"><message:message code="costOfFundsRate" /></td>
		 <td id="tdID">
			<input type="text" style="width:262px;text-align: right;" autocomplete="off" size="25" readonly="readonly"
			maxlength="7" value="<%=dbpContractsVb.getCostOfFundsRate()!=null?dbpContractsVb.getCostOfFundsRate():""%>" id="txtCostOfFundsRate" name="costOfFundsRate" class=" x-form-text x-form-field">
		</td>
			
	    <td nowrap="" id="tdID"><message:message code="accrualStatus"/></td>
		<td id="tdID">
			<select disabled="true" class="chosen-select"  name="accrualStatus" id="lstAccrualStatus" style="width:391px;">
			<option name="accrualStatus" value="-1"><message:message code="select" /></option>
			<% for (Ctr = 0; Ctr < accrualStatusAC.size(); Ctr++){
				vObjNumTab = (NumSubTabVb) accrualStatusAC.get(Ctr);
				if (dbpContractsVb.getAccrualStatus()== vObjNumTab.getNumSubTab()){%>
					<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
				<%}else{%>
					<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
				<%}}%>
			</select>
		</td>
	</tr>
<tr>	
		<td nowrap="" id="tdID"><message:message code="settlementDate" /></td>
		  <td id="tdID">
			<input class=" x-form-text x-form-field" type="text" readonly="readonly"  autocomplete="off" style="width:262px;" value="<%=dbpContractsVb.getSettlementDate()%>"
			 name="settlementDate" id="txtSettlementDate" maxlength=10>
		</td>
		<td nowrap id="tdID"><message:message code="principalAmount" /></td>
		 <td id="tdID">
			<input type="text" style="width: 383px;text-align: right;" autocomplete="off" size="25"
			readonly="readonly" 
			maxlength="23" value="<%=dbpContractsVb.getPrincipalAmt()!=null?dbpContractsVb.getPrincipalAmt():""%>" id="txtPrincipalAmt" name="principalAmt" class=" x-form-text x-form-field">
		</td>
<!-- 		onkeypress="return blockNonNumbers(this, event, true, false);"  -->
<!-- 				onBlur="extractNumber(this,2,2,true);fnAddComma(this, 2);" onKeyUp="extractNumber(this,2,2,true);"> -->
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