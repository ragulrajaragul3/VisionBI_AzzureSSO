<%@page import="com.vision.vb.AccountsVb"%>
<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@include file="taglib_includes.jsp" %>
<%@include file="MagnifierFunction.jsp"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
 <%@page import="com.vision.util.Constants"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.wb.MenuWb"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.vb.DBPCustomerEnrichMappingsVb"%>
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
  	ArrayList<DBPCustomerEnrichMappingsVb> dbpCustomerEnrichMappingsList     = null;
  	String strMakerName       = "";
	String strVerifierName    = "";
	NumSubTabVb vObjNumTab   = null;
	DBPCustomerEnrichMappingsVb dbpCustomerEnrichMappingsVb = null;
	ExceptionCode exceptionCode = null;
	ArrayList statusArrayC = null;
	ArrayList sourceIdArrayC = null;
	ArrayList visionSbuArrayC = null;
	ArrayList recordTypeArrayC = null;
	ArrayList<AlphaSubTabVb> dbpStatusAC = null;
	AlphaSubTabVb vObjAlphaTab = null;
	int queryPopupLength = -1;
	if(httpses.getAttribute("DetailsExceptionCode")!=null){
		exceptionCode = (ExceptionCode)httpses.getAttribute("DetailsExceptionCode");
		dbpCustomerEnrichMappingsVb = (DBPCustomerEnrichMappingsVb)exceptionCode.getOtherInfo();
		actionType = exceptionCode.getActionType();
		List list = (ArrayList)exceptionCode.getRequest();
		List list1 = (ArrayList)exceptionCode.getResponse();
		if(list1 != null && list1.size()>0)
			dbpCustomerEnrichMappingsVb = (DBPCustomerEnrichMappingsVb)list1.get(0);
		else
			dbpCustomerEnrichMappingsVb = new DBPCustomerEnrichMappingsVb();
		if (list != null && list.size()>0){
			statusArrayC = (ArrayList) list.get(0);
			recordTypeArrayC = (ArrayList) list.get(1);
			visionSbuArrayC  = (ArrayList) list.get(2);
			sourceIdArrayC = (ArrayList) list.get(3);
			dbpStatusAC = (ArrayList) list.get(4);
			ExceptionCode expCode = (ExceptionCode) list.get(5);
			dbpCustomerEnrichMappingsList =  (ArrayList)expCode.getResponse();
		}		
	}
%>
<script src="js/jquery-ui.js"></script>
<script>
$( "#lightcontentSelection" ).draggable({ handle: ".wowwindow-controlbar" });
screenVerificationReqd = '<%=dbpCustomerEnrichMappingsVb.isVerificationRequired()%>';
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
	/* if(errorCode=='008-HCT'){
		hilightComboClass("lstHeadcountType");
	}else{
		unHilightComboClass("lstHeadcountType");
	}
	if(errorCode=='254'){
		document.getElementById('txtJobCode').className = "highlightOnHover";
	}else{
		document.getElementById('txtJobCode').className = " x-form-text x-form-field";
	}
	if(errorCode=='005-PGR'){
		hilightComboClass("lstPositionGrade");
	}else{
		unHilightComboClass("lstPositionGrade");
	}
	if(errorCode=='617'){
		document.getElementById('txtVisionOuc').className = "highlightOnHover";;
	}else{
		document.getElementById('txtVisionOuc').className = " x-form-text x-form-field";
	} */	

	if(errorCode =='008-SID'){
		hilightComboClass("lstSourceId");
	}else{
		unHilightComboClass("lstSourceId");
	}
	if(errorCode =='170-BSGL'){//
		document.getElementById('txtBsGl').className="highlightOnHover";
	}else{
		document.getElementById('txtBsGl').className=" x-form-text x-form-field";
	}
	if(errorCode =='170-PLGL'){//
		document.getElementById('txtPlGl').className="highlightOnHover";
	}else{
		document.getElementById('txtPlGl').className=" x-form-text x-form-field";
	}
	if(errorCode =='252'){//
		document.getElementById('txtGlEnrichId').className="highlightOnHover";
	}else{
		document.getElementById('txtGlEnrichId').className=" x-form-text x-form-field";
	}
	if(errorCode =='074-CUS'){//
		document.getElementById('txtCustomerId').className="highlightOnHover";
	}else{
		document.getElementById('txtCustomerId').className=" x-form-text x-form-field";
	}
	if(errorCode =='257-ACC'){//
		document.getElementById('txtContractId').className="highlightOnHover";
	}else{
		document.getElementById('txtContractId').className=" x-form-text x-form-field";
	}
	if(errorCode =='617'){//
		document.getElementById('txtVisionOuc').className="highlightOnHover";
	}else{
		document.getElementById('txtVisionOuc').className=" x-form-text x-form-field";
	}
	if(errorCode =='005-MSU'){//
		hilightComboClass("lstVisionSbu");
	}else{
		unHilightComboClass("lstVisionSbu");
	}
	if(errorCode =='222'){//
		document.getElementById('txtAccountOfficer').className="highlightOnHover";
	}else{
		document.getElementById('txtAccountOfficer').className=" x-form-text x-form-field";
	}
	if(errorCode =='008-RCT'){//
		hilightComboClass("lstRecordType");
	}else{
		unHilightComboClass("lstRecordType");
	}
	if(errorCode =='155'){//
		document.getElementById('txtPoolCode').className="highlightOnHover";
	}else{
		document.getElementById('txtPoolCode').className=" x-form-text x-form-field";
	}	
}
</script>
<div class="wowwindow-controlbar">
	<div class="close" style="cursor:pointer;margin-top:5px;" onClick="fnClose();"></div>
	<div class="wowwindow-title"><message:message code="dbpCustomerEnrichMappingsDetails" /></div>
 </div>
<div class="slidingDivSelection" style="display: block;width: 100%;height: 650px;position: 5px;overflow: auto;border-color: #34549A;border:none !important;">
<form method="POST" name="frmDBPAccountsDetails" id="frmDBPAccountsDetails" width="100%">
	<input type="hidden" name="txtSelectedErrorCode" id="txtSelectedErrorCode" value=""/>
	<input type="hidden" name="txtChildRecodCount" id="txtChildRecodCount" value="<%=(dbpCustomerEnrichMappingsList!=null && dbpCustomerEnrichMappingsList.size()>0?dbpCustomerEnrichMappingsList.size():1)%>"/>
   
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
 if(actionType.equalsIgnoreCase("Clear") == false && (dbpCustomerEnrichMappingsList !=null && dbpCustomerEnrichMappingsList.size() > 0 )){%>
	<%int intidx = 0;
	for(DBPCustomerEnrichMappingsVb dbpAccountsTempVb : dbpCustomerEnrichMappingsList){%>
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
<table border="0"  id="tableID"  width="100%" cellpadding="0" cellspacing="1">
<tbody>
	<tr>
		<td id="tdID" nowrap><message:message code="status" /></td>
		<td id="tdID">
				<select disabled="true" name="customerEmStatus" id="lstcidRemapStatus" style="width:189px;" class='chosen-select'>
				<option  value="-1"><message:message code="select"/></option>
				<% for (Ctr = 0; Ctr < statusArrayC.size(); Ctr++){
					vObjNumTab = (NumSubTabVb) statusArrayC.get(Ctr);
					if (dbpCustomerEnrichMappingsVb.getCustomerEmStatus()== vObjNumTab.getNumSubTab()){%>
						<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
					<%}else{%>
						<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
					<%}}%>
				</select>
		</td>
	</tr>
	<tr>
		<td nowrap id="tdID"><message:message code="country" />&nbsp;<span style="color:red;">*</span></td>
		 <td id="tdID">
			<input type="text" style="width: 180px;text-transform: uppercase" autocomplete="off" size="25" 
		    maxlength="2" value="<%=dbpCustomerEnrichMappingsVb.getCountry()%>" id="txtCountry" name="country" class=" x-form-text x-form-field"  readonly="readonly">
		</td>
		<td nowrap id="tdID"><message:message code="leBook" />&nbsp;<span style="color:red;">*</span></td>
		 <td id="tdID">
			<input type="text" style="width:375px;text-transform: uppercase" autocomplete="off" size="25" 
			maxlength="2" value="<%=dbpCustomerEnrichMappingsVb.getLeBook()%>" id="txtLeBook" name="leBook" class=" x-form-text x-form-field"  readonly="readonly">
		</td>
	</tr>
	<tr>
		<td nowrap id="tdID"><message:message code="sourceId" />&nbsp;<span style="color:red;">*</span></td>
		<td id="tdID">
				<select disabled="true" name="sourceId" id="lstSourceId" style="width:189px;" class='chosen-select'>
				<option value="-1"><message:message code="select"/></option>
				<% for (Ctr = 0; Ctr < sourceIdArrayC.size(); Ctr++){
					vObjNumTab = (NumSubTabVb) sourceIdArrayC.get(Ctr);
					if (dbpCustomerEnrichMappingsVb.getSourceId()== vObjNumTab.getNumSubTab()){%>
						<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" > <%=vObjNumTab.getDescription().trim()%></option>
					<%}else{%>
						<option value = "<%=vObjNumTab.getNumSubTab()%>" ><%=vObjNumTab.getDescription().trim()%></option>
					<%}}%>
				</select>
		</td>
		<td nowrap id="tdID"><message:message code="ContractId" /></td>
		 <td id="tdID">
			<input type="text" style="width: 375px;text-transform: uppercase;" autocomplete="off" size="25" 
			value="<%=dbpCustomerEnrichMappingsVb.getContractId()%>"
			id="txtContractId" onkeypress="return fnEnterAlphaNumber(event,this);" maxlength="20" name="contractId" class=" x-form-text x-form-field" readonly="readonly"/>
		</td>
	</tr>
	<tr>	
		<td nowrap id="tdID"><message:message code="DealType" />&nbsp;<span style="color:red;">*</span></td>
		 <td id="tdID">
			<input type="text" style="width: 180px;text-transform: uppercase" autocomplete="off" size="25" 
			  maxlength="20" value="<%=dbpCustomerEnrichMappingsVb.getDealType()%>"
			 id="txtDealType" name="dealType" class=" x-form-text x-form-field" readonly="readonly"/>
		</td>
		<td nowrap id="tdID"><message:message code="DealSubType" />&nbsp;<span style="color:red;">*</span></td>
		 <td id="tdID">
			<input type="text" style="width:375px;text-transform: uppercase;" autocomplete="off" size="25" 
			  maxlength="40"  id="txtDealSubType" value="<%=dbpCustomerEnrichMappingsVb.getDealSubType()%>"
			 name="dealSubType" class=" x-form-text x-form-field" readonly="readonly"/>
		
		</td>
	</tr>
	<tr>	
		<td nowrap id="tdID"><message:message code="bsGl"/>&nbsp;<span style="color:red;">*</span></td>
		 <td id="tdID">
			<input type="text" style="width: 180px;text-transform: uppercase" autocomplete="off" onblur="fnClearBsGl();"
			size="25" maxlength="12" value="<%=dbpCustomerEnrichMappingsVb.getBsGl()%>" id="txtBsGl" name="bsGl" class=" x-form-text x-form-field" readonly="readonly"/>
		</td>
		<td nowrap id="tdID"><message:message code="description" /></td>
				  <td id="tdID">
					<input type="text" maxlength="45" size="80" value="<%=dbpCustomerEnrichMappingsVb.getBsGlDesc()!=null?dbpCustomerEnrichMappingsVb.getBsGlDesc():""%>" 
					id="txtBsGlDesc" name="bsGlDesc" style="width:  375px;"
					autocomplete="off" class=" x-form-text x-form-field" readonly="readonly"/>
				</td>
	   </tr>
	   <tr>	
		<td nowrap id="tdID"><message:message code="plGL"/>&nbsp;<span style="color:red;">*</span></td>
		 <td id="tdID">
			<input type="text" style="width: 180px;text-transform: uppercase" autocomplete="off" onblur="fnClearPsGl();"
			size="25" maxlength="12" value="<%=dbpCustomerEnrichMappingsVb.getPlGl()%>" id="txtPlGl" name="plGl" class="x-form-text x-form-field" readonly="readonly"/>
		</td>
		<td nowrap id="tdID"><message:message code="description" /></td>
				  <td id="tdID">
					<input type="text" maxlength="45" size="80" value="<%=dbpCustomerEnrichMappingsVb.getPlGlDesc()%>" 
					id="txtPlGlDesc" name="plGlDesc" style="width: 375px;"
					autocomplete="off" class=" x-form-text x-form-field" readonly="readonly"/>
				</td>
	   </tr>
	   <tr>	
		<td nowrap id="tdID"><message:message code="glEnrichId"/>&nbsp;<span style="color:red;">*</span></td>
		 <td id="tdID">
			<input type="text" style="width: 180px;text-transform: uppercase" autocomplete="off" 
			size="25" maxlength="4" value="<%=dbpCustomerEnrichMappingsVb.getGlEnrichId()%>" id="txtGlEnrichId" name="glEnrichId" class=" x-form-text x-form-field" readonly="readonly"/>
		</td>
		<td nowrap id="tdID"><message:message code="description" /></td>
				  <td id="tdID">
					<input type="text" maxlength="45" size="80" value="<%=dbpCustomerEnrichMappingsVb.getGlEnrichIdDesc()%>" 
					id="txtGLEnrichIdDesc" name="glEnrichIdDesc" style="width:375px;"
					autocomplete="off" class=" x-form-text x-form-field" readonly="readonly"/>
				</td>
	    </tr>  
	  <tr>	
		<td nowrap id="tdID"><message:message code="poolCode"/></td>
		 <td id="tdID">
			<input type="text" style="width: 180px;text-transform: uppercase" autocomplete="off" 
			size="25" maxlength="6" value="<%=dbpCustomerEnrichMappingsVb.getPoolCode()%>" id="txtPoolCode" name="poolCode" class=" x-form-text x-form-field" readonly="readonly"/>
		</td>
		<td nowrap id="tdID"><message:message code="description" /></td>
				  <td id="tdID">
					<input type="text" maxlength="45" size="25" value="<%=dbpCustomerEnrichMappingsVb.getPoolCodeDesc()%>" 
					id="txtPoolCodeDesc" name="poolCodeDesc" style="width: 375px; "
					autocomplete="off" class=" x-form-text x-form-field" readonly="readonly"/>
				</td>
	      </tr>
	   <tr>	
		<td nowrap id="tdID"><message:message code="CustomerId"/></td>
		 <td id="tdID">
			<input type="text" style="width: 180px;text-transform: uppercase" autocomplete="off" 
			size="25" maxlength="14" value="<%=dbpCustomerEnrichMappingsVb.getCustomerId()%>" id="txtCustomerId" name="customerId" class=" x-form-text x-form-field" readonly="readonly"/>
		</td>
		<td nowrap id="tdID"><message:message code="name" /></td>
				  <td id="tdID">
					<input type="text" maxlength="45" size="80" value="<%=dbpCustomerEnrichMappingsVb.getCustomerName()%>" 
					id="txtCustomerName" name="customerName" style="width:  375px;" readonly="readonly" autocomplete="off" class=" x-form-text x-form-field" readonly="readonly"/>
				</td>
	      </tr>
	    <tr>	
		<td nowrap id="tdID"><message:message code="visionOUC"/></td>
		 <td id="tdID">
			<input type="text" style="width: 180px;text-transform: uppercase" autocomplete="off" 
			size="25" maxlength="20" value="<%=dbpCustomerEnrichMappingsVb.getVisionOuc()%>" id="txtVisionOuc" name="visionOuc" class=" x-form-text x-form-field" readonly="readonly"/>
		</td>
		<td nowrap id="tdID"><message:message code="description" /></td>
				  <td id="tdID">
					<input type="text" maxlength="45" size="25" value="<%=dbpCustomerEnrichMappingsVb.getVisionOucDesc()%>" 
					id="txtVisionOucDesc" name="visionOucDesc" style="width:  375px; "
					autocomplete="off" class=" x-form-text x-form-field" readonly="readonly"/>
				</td>
	      </tr>
	       <tr>	
	    <td nowrap id="tdID"><message:message code="visionSBU"/></td>
		<td id="tdID">
				<select disabled="true" name="visionSbu" id="lstvisionSbu" style="width:189px;" class='chosen-select'>
			<option value="-1"><message:message code="select"/></option>
			<% for (Ctr = 0; Ctr < visionSbuArrayC.size(); Ctr++){
				vObjAlphaTab = (AlphaSubTabVb) visionSbuArrayC.get(Ctr);
				if (dbpCustomerEnrichMappingsVb.getVisionSbu().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
					<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" > <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}else{%>
					<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}}%>
			</select>
		</td>
		<td id="tdID" nowrap><message:message code="recordType" /></td>
		<td id="tdID">
				<select disabled="true" name="recordType" id="lstRecordType" style="width:384px;" class='chosen-select'>
				<option  value="-1"><message:message code="select"/></option>
				<% for (Ctr = 0; Ctr < recordTypeArrayC .size(); Ctr++){
					vObjNumTab = (NumSubTabVb) recordTypeArrayC .get(Ctr);
				if (dbpCustomerEnrichMappingsVb.getRecordType()== vObjNumTab.getNumSubTab()){%>
						<option Selected value = "<%=vObjNumTab.getNumSubTab()%>"><%=vObjNumTab.getDescription().trim()%></option>
					<%}else{%>
						<option value = "<%=vObjNumTab.getNumSubTab()%>" ><%=vObjNumTab.getDescription().trim()%></option>
					<%}}%>
				</select>
		</td>
	</tr>
	<tr>
	<td nowrap id="tdID"><message:message code="accountOfficer"/></td>
		 <td id="tdID">
			<input type="text" style="width: 180px;text-transform: uppercase" autocomplete="off" onblur="fnClearAccountOfficer()"
			size="25" maxlength="15" value="<%=dbpCustomerEnrichMappingsVb.getAccountOfficer()%>" id="txtAccountOfficer" name="accountOfficer" class=" x-form-text x-form-field" readonly="readonly"/>
		</td>
		<td nowrap id="tdID"><message:message code="name" /></td>
				  <td id="tdID">
					<input type="text" maxlength="45" size="25" value="<%=dbpCustomerEnrichMappingsVb.getAoName()%>" 
					id="txtAccountOfficerName" name="aoName" style="width:  375px;"
					autocomplete="off" class=" x-form-text x-form-field" readonly="readonly"/>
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
