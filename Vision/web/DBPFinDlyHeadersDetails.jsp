<%@page import="com.vision.vb.AccountsVb"%>
<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@include file="taglib_includes.jsp" %>
<%@include file="MagnifierFunction.jsp"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
 <%@page import="com.vision.util.Constants"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.wb.MenuWb"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.vb.DBPFinDlyHeadersVb"%>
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
  	ArrayList<DBPFinDlyHeadersVb> dbpFinDlyHeadersList1     = null;
  	String strMakerName       = "";
	String strVerifierName    = "";
	NumSubTabVb vObjNumTab   = null;
	DBPFinDlyHeadersVb dbpFinDlyHeadersVb = null;
	ExceptionCode exceptionCode = null;
	ArrayList accrualStatusArrayC = null;
	ArrayList sourceidArrayC = null;
	ArrayList recordtypeArrayC = null;
	ArrayList subArrayC = null;
	ArrayList<AlphaSubTabVb> dbpStatusAC = null;
	AlphaSubTabVb vObjAlphaTab = null;
	int queryPopupLength = -1;
	if(httpses.getAttribute("DetailsExceptionCode")!=null){
		exceptionCode = (ExceptionCode)httpses.getAttribute("DetailsExceptionCode");
		dbpFinDlyHeadersVb = (DBPFinDlyHeadersVb)exceptionCode.getOtherInfo();
		actionType = exceptionCode.getActionType();
		List list = (ArrayList)exceptionCode.getRequest();
		List list1 = (ArrayList)exceptionCode.getResponse();
		if(list1 != null && list1.size()>0)
			dbpFinDlyHeadersVb = (DBPFinDlyHeadersVb)list1.get(0);
		else
			dbpFinDlyHeadersVb = new DBPFinDlyHeadersVb();
		if (list != null && list.size()>0){
			accrualStatusArrayC = (ArrayList) list.get(0);
			sourceidArrayC= (ArrayList) list.get(1);
			recordtypeArrayC= (ArrayList) list.get(2);
			subArrayC= (ArrayList) list.get(3);
			dbpStatusAC = (ArrayList) list.get(4);
			ExceptionCode expCode = (ExceptionCode) list.get(5);
			dbpFinDlyHeadersList1 =  (ArrayList)expCode.getResponse();
		}		
	}
%>
<script src="js/jquery-ui.js"></script>
<script>
$( "#lightcontentSelection" ).draggable({ handle: ".wowwindow-controlbar" });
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
    td1.innerHTML= "<input class='x-form-text x-form-field' type='text' name='txtErrorCode"+ intIndex + "' id='txtErrorCode"+ intIndex + "' value='' style='width:96%;' size=24 maxlength=10 readonly='readonly' maxlength=10 />";

    td2.innerHTML= "<input class='x-form-text x-form-field' type='text' name='txtErrorDescription"+ intIndex + "' id='txtErrorDescription"+ intIndex + "' value='' style='width:98% ;' maxlength=100 size=65 readonly='readonly'/>";

    td3.innerHTML= "<input class='x-form-text x-form-field' type='text' name='txtOriginalValueDetails"+ intIndex + "' id='txtOriginalValueDetails"+ intIndex + "' value='' style='width:96%; text-transform: uppercase;'  maxlength=10 onblur='fnEnterAlphaNumber(event, this);' onkeypress='fnEnterAlphaNumber(event, this);' readonly='readonly'/>";
    
    strInnerHtml = "<select class='chosen-select' style='width:97%'  name='lstDbpFinDlyHeadersStatus"+ intIndex + "'  id='lstDbpFinDlyHeadersStatus"+ intIndex + "' size=1 disabled='true'>";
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
function highlightOn(i,className){
	var clickColumn = document.getElementById('txtErrorCode'+i).value;
	if(clickColumn == "628"){
		document.getElementById('txtVisionOuc').className ="highlightOnHover";
	}else{
		document.getElementById('txtVisionOuc').className =" x-form-text x-form-field";
	}
	if(clickColumn == "074-CUS"){
		document.getElementById('txtCustomerId').className ="highlightOnHover";
	}else{
		document.getElementById('txtCustomerId').className =" x-form-text x-form-field";
	}
	if(clickColumn == "252"){
		document.getElementById('txtGLEnrichId').className ="highlightOnHover";
	}else{
		document.getElementById('txtGLEnrichId').className =" x-form-text x-form-field";
	}
	if(clickColumn == "257-ACC"){
		document.getElementById('txtContractId').className ="highlightOnHover";
	}else{
		document.getElementById('txtContractId').className =" x-form-text x-form-field";
	}
	if(clickColumn == "170-BSGL"){
		document.getElementById('txtBsGl').className ="highlightOnHover";
	}else{
		document.getElementById('txtBsGl').className =" x-form-text x-form-field";
	}
	if(clickColumn == "170-PLGL"){
		document.getElementById('txtPlGl').className ="highlightOnHover";
	}else{
		document.getElementById('txtPlGl').className =" x-form-text x-form-field";
	}
	if(clickColumn == "032-MIS"){
		document.getElementById('txtMisCurrency').className ="highlightOnHover";
	}else{
		document.getElementById('txtMisCurrency').className =" x-form-text x-form-field";
	}
	if(clickColumn == "155"){
		document.getElementById('txtPoolCode').className ="highlightOnHover";
	}else{
		document.getElementById('txtPoolCode').className =" x-form-text x-form-field";
	}
	if(clickColumn == "008-SID"){
		hilightComboClass("lstSourceId");
	}else{
		unHilightComboClass("lstSourceId");
	}
	if(clickColumn == "005-MSU"){
		hilightComboClass("lstVisionSbu");
	}else{
		unHilightComboClass("lstVisionSbu");
	}
	if(clickColumn == "005-RCT" || clickColumn == "008-RCT"){
		hilightComboClass("lstRecordType");
	}else{
		unHilightComboClass("lstRecordType");
	}
	if(clickColumn == "223" || clickColumn == "671"){
		document.getElementById('txtAccountOfficer').className ="highlightOnHover";
	}else{
		document.getElementById('txtAccountOfficer').className =" x-form-text x-form-field";
	}
	if(clickColumn == "617-OOU"){
		document.getElementById('txtOriginalOuc').className ="highlightOnHover";
	}else{
		document.getElementById('txtOriginalOuc').className =" x-form-text x-form-field";
	}
}
</script>
<div class="wowwindow-controlbar">
	<div class="close" style="cursor:pointer;margin-top:5px;" onClick="fnClose();"></div>
	<div class="wowwindow-title" ><message:message code="dbpFinDlyHeadersDetails" /></div>
 </div>
 <div class="slidingDivSelection" style="display: block;width: 100%;height: 650px;position: 5px;overflow: auto;border-color: #34549A;border:none !important;">
<form method="POST" name="frmDBPAccountsDetails" id="frmDBPAccountsDetails" width="100%">
	<input type="hidden" name="txtSelectedErrorCode" id="txtSelectedErrorCode" value=""/>
	<input type="hidden" name="txtChildRecodCount" id="txtChildRecodCount" value="<%=(dbpFinDlyHeadersList1!=null && dbpFinDlyHeadersList1.size()>0?dbpFinDlyHeadersList1.size():1)%>"/>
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
 if(actionType.equalsIgnoreCase("Clear") == false && (dbpFinDlyHeadersList1 !=null && dbpFinDlyHeadersList1.size() > 0 )){%>
	<%int intidx = 0;
	for(DBPFinDlyHeadersVb dbpFinDlyHeadersTempVb:dbpFinDlyHeadersList1 ){%>
		addControls1(<%=intidx%>, true);
        document.getElementById("txtErrorCode"+<%=intidx%>).value="<%=dbpFinDlyHeadersTempVb.getErrorCode()%>";
        document.getElementById("txtErrorDescription"+<%=intidx%>).value="<%=dbpFinDlyHeadersTempVb.getErrorDescription()%>";
        document.getElementById("txtOriginalValueDetails"+<%=intidx%>).value="";
        document.getElementById("lstDbpFinDlyHeadersStatus"+<%=intidx%>).value="<%=dbpFinDlyHeadersTempVb.getDbpStatus()%>";
	<%intidx++;
	}
}else {%>
	createControls1(1);
<%}%>
</script>
<table border="0"  id="tableID"  width="100% !important;" cellpadding="0" cellspacing="1">
	<tr>
		<td id="tdID"><message:message code="country" />&nbsp;<span style="color:red;">*</span></td>
		 <td id="tdID">
			<input type="text" style="width: 250px;text-transform: uppercase" autocomplete="off" size="25" 
			maxlength="2" value="<%=dbpFinDlyHeadersVb .getCountry()%>" id="txtCountry" name="country" class=" x-form-text x-form-field"  readonly="readonly">
		</td>
		<td id="tdID"><message:message code="leBook" />&nbsp;<span style="color:red;">*</span></td>
		 <td id="tdID">
			<input type="text" style="width: 250px;text-transform: uppercase" autocomplete="off" size="25" 
			maxlength="2" value="<%=dbpFinDlyHeadersVb .getLeBook()%>" id="txtLeBook" name="leBook" class=" x-form-text x-form-field"  readonly="readonly">
		</td>
	</tr>
	<tr>
		<td id="tdID"><message:message code="yearmonth" />&nbsp;<span style="color:red;">*</span></td>
		 <td id="tdID">
			<input type="text" style="width: 250px;text-align:right;text-transform: uppercase" autocomplete="off" size="25"
			maxlength="6" value="<%=dbpFinDlyHeadersVb.getYearMonth()%>" id="txtYearMonth" name="yearMonth" class=" x-form-text x-form-field" readonly="readonly">
		</td>
		<td id="tdID"><message:message code="sequenceFd" />&nbsp;<span style="color:red;">*</span></td>
		 <td id="tdID">
			<input type="text" style="width: 250px;text-align:right;" autocomplete="off" size="25" 
			maxlength="12" value="<%=dbpFinDlyHeadersVb.getSequenceFd()%>" id="txtSequenceFd" name="sequenceFd" class=" x-form-text x-form-field" readonly="readonly">
		</td>
	</tr>
	<tr>
		<td id="tdID"><message:message code="customerId" /></td>
		<td id="tdID">
			<input type="text" maxlength="14" style="width: 250px;" 
			autocomplete="off" size="24" class=" x-form-text x-form-field" value="<%=dbpFinDlyHeadersVb.getCustomerId()%>" name="customerId" id="txtCustomerId" readonly="readonly">
		</td>
		<td id="tdID"><message:message code="contractId" /></td>
		 <td id="tdID">
			<input type="text" style="width: 250px;text-transform: uppercase;" autocomplete="off" size="25" 
			maxlength="20" value="<%=dbpFinDlyHeadersVb.getContractId()%>" id="txtContractId" name="contractId" class=" x-form-text x-form-field" readonly="readonly">
		</td>
	</tr>
	<tr>	
		<td id="tdID"><message:message code="officeAccount" /></td>
		<td id="tdID">
			<input type="text" style="width: 250px;" 
			autocomplete="off" size="24" class=" x-form-text x-form-field" value="<%=dbpFinDlyHeadersVb.getOfficeAccount()%>" name="officeAccount" id="txtOfficeAccount" readonly="readonly">
		</td>
	</tr>
	<tr>	
		<td id="tdID"><message:message code="bsGl" /></td>
		 <td id="tdID">
			<input type="text" style="width: 250px;text-transform: uppercase" autocomplete="off" size="25" 
			maxlength="12" value="<%=dbpFinDlyHeadersVb.getBsGl()%>" id="txtBsGl" name="bsGl" class=" x-form-text x-form-field" readonly="readonly">
		</td>
		<td id="tdID"><message:message code="description"/></td>
		<td id="tdID">
			<input type="text" style="width: 250px;" autocomplete="off" size="25" 
			maxlength="45" value="<%=dbpFinDlyHeadersVb.getBsGlDes()%>" id="txtBsGlDes" name="bsGlDes" class=" x-form-text x-form-field" readonly="readonly">
		</td>
	</tr>
	<tr>	
		<td id="tdID"><message:message code="plGL" /></td>
		 <td id="tdID">
			<input type="text" style="width: 250px;text-transform: uppercase" autocomplete="off" size="25" 
			maxlength="12" value="<%=dbpFinDlyHeadersVb.getPlGl()%>" id="txtPlGl" name="plGl" class=" x-form-text x-form-field" readonly="readonly">
		</td>
		<td id="tdID"><message:message code="description"/></td>
		<td id="tdID">
			<input type="text" style="width: 250px;" autocomplete="off" size="25" 
			maxlength="45" value="<%=dbpFinDlyHeadersVb.getPlGlDes()%>" id="txtPlGlDes" name="plGlDes" class=" x-form-text x-form-field" readonly="readonly">
		</td>
	</tr>
	<tr>	
		<td id="tdID"><message:message code="glEnrichId" /></td>
		 <td id="tdID">
			<input type="text" onkeypress="fnEnterAlphaNumber(event, this);" maxlength="4" style="width: 250px;" autocomplete="off" size="20"
			class=" x-form-text x-form-field" value="<%=dbpFinDlyHeadersVb.getGlEnrichId()%>" name="glEnrichId" id="txtGLEnrichId" readonly="readonly">
		</td>
		<td id="tdID"><message:message code="poolCode" /></td>
		 <td id="tdID">
			<input type="text" style="width: 250px;text-transform: uppercase" autocomplete="off" size="25" 
			maxlength="6" value="<%=dbpFinDlyHeadersVb.getPoolCode()%>" id="txtPoolCode" name="poolCode" class=" x-form-text x-form-field" readonly="readonly">
		</td>
	<tr>
	<td id="tdID"><message:message code="currency" /></td>
		<td id="tdID">
			<input type="text" maxlength="3" style="width: 250px;" autocomplete="off" size="20" 
			class=" x-form-text x-form-field" value="<%=dbpFinDlyHeadersVb.getCurrency()%>" name="currency" id="txtCurrency" readonly="readonly">
		</td>
		
		<td id="tdID"><message:message code="misCcy" /></td>
		<td id="tdID">
			<input type="text" maxlength="3" style="width: 250px;" autocomplete="off" size="20" 
			class=" x-form-text x-form-field" value="<%=dbpFinDlyHeadersVb.getMisCurrency()%>" name="misCurrency" id="txtMisCurrency" readonly="readonly">
		</td>
	</tr>
	<tr>	
		<td id="tdID"><message:message code="recordType"/></td>
		<td id="tdID">
			<div id='tdID'>
				<select class='chosen-select' name="recordType" id="lstRecordType" style="width:258px;" disabled="disabled">
				<option name="recordType" value="-1"><message:message code="select" /></option>
				<% for (Ctr = 0; Ctr < recordtypeArrayC.size(); Ctr++){
					vObjNumTab = (NumSubTabVb) recordtypeArrayC.get(Ctr);
					if (dbpFinDlyHeadersVb .getRecordType() !=0 && dbpFinDlyHeadersVb.getRecordType()== vObjNumTab.getNumSubTab()){%>
						<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
					<%}else{%>
						<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
					<%}}%>
				</select>
			</div>
		</td>
		<td id="tdID"><message:message code="sourceId"/></td>
		<td id="tdID">
			<div id='tdID'>
				<select class='chosen-select' name="sourceId" id="lstSourceId" style="width:258px;" disabled="disabled">
				<option name="sourceId" value="-1"><message:message code="select" /></option>
				<% for (Ctr = 0; Ctr < sourceidArrayC.size(); Ctr++){
					vObjNumTab = (NumSubTabVb) sourceidArrayC.get(Ctr);
					if (dbpFinDlyHeadersVb .getSourceId()== vObjNumTab.getNumSubTab()){%>
						<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
					<%}else{%>
						<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
					<%}}%>
				</select>
			</div>
		</td>
	</tr>
	<tr>	
		<td id="tdID"><message:message code="visionOUC"/></td>
		<td id="tdID">
			  <input type="text" style="width: 250px;" autocomplete="off" size="25" 
			  onblur="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
			  maxlength="20" value="<%=dbpFinDlyHeadersVb.getVisionOuc()%>" id="txtVisionOuc" name="visionOuc" class=" x-form-text x-form-field" readonly="readonly">
		</td>
		<td id="tdID"><message:message code="originalOUC"/></td>
		<td id="tdID">
			  <input type="text" style="width: 250px;" autocomplete="off" size="25" 
			  onblur="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
			  maxlength="10" value="<%=dbpFinDlyHeadersVb.getOriginalOuc()%>" id="txtOriginalOuc" name="originalOuc" class=" x-form-text x-form-field" readonly="readonly">
		</td>
	</tr>
	<td nowrap="" id="tdID"><message:message code="visionSBU" /></td>
		<td id="tdID">
		  <div id='tdID'>
			<select class='chosen-select' name="visionSbu" id="lstVisionSbu" style="width:258px;" disabled="disabled">
			<option  value="-1"><message:message code="select" /></option>
			<% for (Ctr = 0; Ctr < subArrayC.size(); Ctr++){
				vObjAlphaTab = (AlphaSubTabVb) subArrayC.get(Ctr);
				if (dbpFinDlyHeadersVb.getVisionSbu().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
					<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}else{%>
					<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}}%>
			</select>
		</div>
		</td>
		<td id="tdID"><message:message code="costCenter"/></td>
		<td id="tdID">
			<input class=" x-form-text x-form-field" type="text"  autocomplete="off" style="width: 250px;" value="<%=dbpFinDlyHeadersVb.getCostCenter()%>"
			 name="costCenter" id="txtCostCenter" maxlength=10 readonly="readonly">
		</td>
		</tr>
	<tr>	
		<td id="tdID"><message:message code="accountOfficer"/></td>
		<td id="tdID">
			<input type="text" style="width: 250px;text-transform: uppercase" autocomplete="off" size="25" 
			maxlength="15" value="<%=dbpFinDlyHeadersVb.getAccountOfficer()%>" id="txtAccountOfficer" name="accountOfficer" class=" x-form-text x-form-field" readonly="readonly">
		</td>
		<td id="tdID"><message:message code="name"/></td>
		<td id="tdID">
			<input class=" x-form-text x-form-field" type="text"  autocomplete="off" style="width: 250px;" value="<%=dbpFinDlyHeadersVb .getAccountOfficerName()%>"
			 name="accountOfficerName" id="txtAccountOfficerName" maxlength=45 readonly="readonly"/>			
		</td>
	</tr>
	<tr>
	<td nowrap="" id="tdID"><message:message code="accrualStatus"/></td>
		<td id="tdID">
			<div id='tdID'>
				<select class='chosen-select' name="accrualStatus" id="lstAccrualStatus" style="width:258px;" disabled="disabled">
				<option name="accrualStatus" value="-1"><message:message code="select" /></option>
				<% for (Ctr = 0; Ctr < accrualStatusArrayC.size(); Ctr++){
					vObjNumTab = (NumSubTabVb) accrualStatusArrayC.get(Ctr);
					if (dbpFinDlyHeadersVb.getAccrualStatus()== vObjNumTab.getNumSubTab()){%>
						<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
					<%}else{%>
						<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
					<%}}%>
				</select>
			</div>
		</td>	
		<td id="tdID"><message:message code="creditLine"/></td>
		<td id="tdID">
			<input type="text" style="width: 250px;text-transform: uppercase" autocomplete="off" size="25" 
			maxlength="11" value="<%=dbpFinDlyHeadersVb.getCreditLine()%>" id="txtCreditLine" name="creditLine" class=" x-form-text x-form-field" readonly="readonly">
		</td>
	</tr>
	<tr>	
		<td nowrap="" id="tdID"><message:message code="attribute1"/></td>
		<td id="tdID">
			<input type="text" style="width: 250px;text-transform: uppercase" autocomplete="off" size="25" 
			maxlength="12" value="<%=dbpFinDlyHeadersVb.getFinancialAttribute1()%>" id="txtFinancialAttribute1" name="financialAttribute1" class=" x-form-text x-form-field" readonly="readonly">
		</td>
		<td nowrap="" id="tdID"><message:message code="attribute2"/></td>
		<td id="tdID">
			<input type="text" style="width: 250px;text-transform: uppercase" autocomplete="off" size="25" 
			maxlength="12" value="<%=dbpFinDlyHeadersVb.getFinancialAttribute2()%>" id="txtFinancialAttribute2" name="financialAttribute2" class=" x-form-text x-form-field" readonly="readonly">
		</td>
	</tr>
	<tr>	
		<td nowrap="" id="tdID"><message:message code="attribute3"/></td>
		<td id="tdID">
			<input type="text" style="width: 250px;text-transform: uppercase" autocomplete="off" size="25" 
			maxlength="12" value="<%=dbpFinDlyHeadersVb.getFinancialAttribute3()%>" id="txtFinancialAttribute3" name="financialAttribute3" class=" x-form-text x-form-field" readonly="readonly">
		</td>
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