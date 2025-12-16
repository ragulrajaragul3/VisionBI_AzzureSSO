<%@page import="com.vision.vb.AccountsVb"%>
<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@include file="taglib_includes.jsp" %>
<%@include file="MagnifierFunction.jsp"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
 <%@page import="com.vision.util.Constants"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.wb.MenuWb"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.vb.DBPTransactionCodeMappingsVb"%>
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
  	ArrayList<DBPTransactionCodeMappingsVb> dbpTransactionCodeMappingsList     = null;
  	String strMakerName       = "";
	String strVerifierName    = "";
	NumSubTabVb vObjNumTab   = null;
	DBPTransactionCodeMappingsVb dbpTransactionCodeMappingsVb = null;
	ExceptionCode exceptionCode = null;
	ArrayList statusArrayC = null;
	ArrayList<AlphaSubTabVb> dbpStatusAC = null;
	AlphaSubTabVb vObjAlphaTab = null;
	int queryPopupLength = -1;
	if(httpses.getAttribute("DetailsExceptionCode")!=null){
		exceptionCode = (ExceptionCode)httpses.getAttribute("DetailsExceptionCode");
		dbpTransactionCodeMappingsVb = (DBPTransactionCodeMappingsVb)exceptionCode.getOtherInfo();
		actionType = exceptionCode.getActionType();
		List list = (ArrayList)exceptionCode.getRequest();
		List list1 = (ArrayList)exceptionCode.getResponse();
		if(list1 != null && list1.size()>0)
			dbpTransactionCodeMappingsVb = (DBPTransactionCodeMappingsVb)list1.get(0);
		else
			dbpTransactionCodeMappingsVb = new DBPTransactionCodeMappingsVb();
		if (list != null && list.size()>0){
			statusArrayC = (ArrayList) list.get(0);
			dbpStatusAC = (ArrayList) list.get(1);
			ExceptionCode expCode = (ExceptionCode) list.get(2);
			dbpTransactionCodeMappingsList =  (ArrayList)expCode.getResponse();
		}		
	}
%>
<script src="js/jquery-ui.js"></script>
<script>
$( "#lightcontentSelection" ).draggable({ handle: ".wowwindow-controlbar" });
screenVerificationReqd = '<%=dbpTransactionCodeMappingsVb.isVerificationRequired()%>';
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
	$('.slidingDivSelection').html('');
	$('#commonOverlay').remove();
}
function highlightOn(i){
	var errorCode = document.getElementById('txtErrorCode'+i).value;
	if(errorCode=='002'){
		document.getElementById('txtDetailsCountry').className="highlightOnHover";
		document.getElementById('txtDetailsLeBook').className="highlightOnHover";
	}else{
		document.getElementById('txtDetailsCountry').className=" x-form-text x-form-field";
		document.getElementById('txtDetailsLeBook').className=" x-form-text x-form-field";
	}
	if(errorCode=='352'){
		document.getElementById('txtTransactionCodeGroup').className="highlightOnHover";
	}else{
		document.getElementById('txtTransactionCodeGroup').className=" x-form-text x-form-field";
	}
	if(errorCode=='252'){
		document.getElementById('txtGlEnrichId').className="highlightOnHover";
	}else{
		document.getElementById('txtGlEnrichId').className=" x-form-text x-form-field";
	}
	if(errorCode=='280'){
		document.getElementById('txtMrlLineDr').className="highlightOnHover";
	}else{
		document.getElementById('txtMrlLineDr').className=" x-form-text x-form-field";
	}
	if(errorCode=='282'){
		document.getElementById('txtMrlLineCr').className="highlightOnHover";
	}else{
		document.getElementById('txtMrlLineCr').className=" x-form-text x-form-field";
	}
	if(errorCode=='718'){
		document.getElementById('txtProduct').className="highlightOnHover";
	}else{
		document.getElementById('txtProduct').className=" x-form-text x-form-field";
	}
	if(errorCode=='617-POU'){
		document.getElementById('txtProcessOuc').className="highlightOnHover";
	}else{
		document.getElementById('txtProcessOuc').className=" x-form-text x-form-field";
	}
	if(errorCode=='617-OVR'){
		document.getElementById('txtOucOverride').className="highlightOnHover";
	}else{
		document.getElementById('txtOucOverride').className=" x-form-text x-form-field";
	}
}
</script>
<div class="wowwindow-controlbar">
	<div class="close" style="cursor:pointer;margin-top:5px;" onClick="fnClose();"></div>
	<div class="wowwindow-title"><message:message code="dbpTransactionCodeMappingsDetails" /></div>
 </div>
 <div class="slidingDivSelection" style="display: block;width: 100%;height: 650px;position: 5px;overflow: auto;border-color: #34549A;border:none !important;">
<form method="POST" name="frmDBPTransactionCodeMappings" id="frmDBPTransactionCodeMappings" width="100%">
	<input type="hidden" name="txtSelectedErrorCode" id="txtSelectedErrorCode" value=""/>
	<input type="hidden" name="txtChildRecodCount" id="txtChildRecodCount" value="<%=(dbpTransactionCodeMappingsList!=null && dbpTransactionCodeMappingsList.size()>0?dbpTransactionCodeMappingsList.size():1)%>"/>
    <table class="display" id="gridtableDetailsID" style="width: 98%; margin-left: 10px; margin-right: 10px;">
           <thead>
               <tr>
				<th style="width: 15%" class="ui-state-default" nowrap><message:message code="errorCodes"/>&nbsp;<span style="color:red;">*</th>
				<th style="width: 35%" class="ui-state-default" nowrap><message:message code="description"/></th>
				<th style="width: 15%" class="ui-state-default" nowrap><message:message code="originalValue"/></th>
				<th style="width: 20%" class="ui-state-default" nowrap><message:message code="status"/></th>
               </tr>
           </thead>
		<tbody></tbody>
	</table>
<script>
<%
 if(actionType.equalsIgnoreCase("Clear") == false && (dbpTransactionCodeMappingsList !=null && dbpTransactionCodeMappingsList.size() > 0 )){%>
	<%int intidx = 0;
	for(DBPTransactionCodeMappingsVb dbpAccountsTempVb : dbpTransactionCodeMappingsList){%>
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
	<tr>
		<td id="tdID" nowrap><message:message code="status" /></td>
		<td id="tdID">
			<select class='chosen-select' disabled="true"  name="transCodeMappingsStatus" id="lstTransactionCodeMappingStatus" style="width:189px;">
			<option name="transCodeMappingsStatus" value ="-1" ><message:message code="select"/></option>
			<% for (Ctr = 0; Ctr < statusArrayC.size(); Ctr++){
				vObjNumTab = (NumSubTabVb) statusArrayC.get(Ctr);
				if (dbpTransactionCodeMappingsVb .getTransCodeMappingsStatus()== vObjNumTab.getNumSubTab()){%>
					<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
				<%}else{%>
					<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
				<%}}%>
			</select>
		</td>
	</tr>
	<tr>
		<td nowrap="" id="tdID"><message:message code="country" />&nbsp;<span style="color:red;">*</span></td>
		 <td id="tdID">
			<input readonly="readonly" type="text" style="width: 180px;text-transform: uppercase" autocomplete="off" size="25" 
			maxlength="2" value="<%=dbpTransactionCodeMappingsVb .getCountry()%>" id="txtDetailsCountry" name="country" class=" x-form-text x-form-field"/>
		</td>
		<td nowrap="" id="tdID"><message:message code="leBook" />&nbsp;<span style="color:red;">*</span></td>
		 <td id="tdID">
			<input readonly="readonly" type="text" style="width:375px;" autocomplete="off" size="25" 
			maxlength="2" value="<%=dbpTransactionCodeMappingsVb.getLeBook()%>" id="txtDetailsLeBook" name="leBook" class=" x-form-text x-form-field"/>
		</td>
	</tr>
	<tr>
		<td nowrap="" id="tdID"><message:message code="transactionCodeGroup" />&nbsp;<span style="color:red;">*</span></td>
		 <td id="tdID">
			<input readonly="readonly" type="text" style="width: 180px;text-transform: uppercase" autocomplete="off" size="25"  
			maxlength="10" value="<%=dbpTransactionCodeMappingsVb .getTransactionCodeGroup()%>" id="txtTransactionCodeGroup" name="transactionCodeGroup" class=" x-form-text x-form-field"/>
		</td>
		<td nowrap="" id="tdID"><message:message code="transactionCodeGroupDesc" /></td>
		 <td id="tdID">
			<input type="text" style="width: 375px;" autocomplete="off" size="25"  readonly="readonly"
			maxlength="45" value="<%=dbpTransactionCodeMappingsVb.getTransactionCodeGroupDesc()%>" id="txtTransactionCodeGroupDesc" name="transactionCodeGroupDesc" class=" x-form-text x-form-field"/>
		</td>
	</tr>
	<tr>
		<td nowrap="" id="tdID"><message:message code="glEnrichId" />&nbsp;<span style="color:red;">*</span></td>
		 <td id="tdID">
			<input readonly="readonly" type="text" style="width: 180px;text-transform: uppercase" autocomplete="off" size="25" 
			maxlength="4" value="<%=dbpTransactionCodeMappingsVb .getGlEnrichId()%>" id="txtGlEnrichId" name="glEnrichId" class=" x-form-text x-form-field"/>
		</td>
		<td nowrap="" id="tdID"><message:message code="glEnrichIdDesc" /></td>
		 <td id="tdID">
			<input type="text" style="width: 375px;" autocomplete="off" size="25" readonly="readonly"
			maxlength="45" value="<%=dbpTransactionCodeMappingsVb.getGlEnrichIdDesc()%>" id="txtGLEnrichIdDesc" name="glEnrichIdDesc" class=" x-form-text x-form-field"/>
		</td>
	</tr>
	<tr>
		<td nowrap="" id="tdID"><message:message code="TaxAllowable" /></td>
		 <td id="tdID">
			<input readonly="readonly" type="text" style="width: 180px; text-align: right; text-transform: uppercase" autocomplete="off" size="25" 
			maxlength="6" value="<%=dbpTransactionCodeMappingsVb .getTaxAllowable()%>" id="txtTaxAllowable" name="taxAllowable" class=" x-form-text x-form-field"/>
		</td>
	 </tr>
	 <tr>
		<td nowrap="" id="tdID"><message:message code="MrlLineDr" /></td>
		 <td id="tdID">
			<input readonly="readonly" type="text" style="width: 180px;text-transform: uppercase" autocomplete="off" size="25" 
			maxlength="7" value="<%=dbpTransactionCodeMappingsVb .getMrlLineDr()%>" id="txtMrlLineDr" name="mrlLineDr" class=" x-form-text x-form-field"/>
		</td>
		<td nowrap="" id="tdID"><message:message code="MrlLineDrDesc" /></td>
		 <td id="tdID">
			<input type="text" style="width: 375px;" autocomplete="off" size="25" readonly="readonly"
			maxlength="45" value="<%=dbpTransactionCodeMappingsVb.getMrlLineDrDesc()%>" id="txtMrlLineDrDesc" name="mrlLineDrDesc" class=" x-form-text x-form-field"/>
		</td>
	</tr>
	<tr>
		<td nowrap="" id="tdID"><message:message code="MrlLineCr" /></td>
		 <td id="tdID">
			<input readonly="readonly" type="text" style="width: 180px;text-transform: uppercase" autocomplete="off" size="25" 
			maxlength="7" value="<%=dbpTransactionCodeMappingsVb.getMrlLineCr()%>" id="txtMrlLineCr" name="mrlLineCr" class=" x-form-text x-form-field"/>
		</td>
		<td nowrap="" id="tdID"><message:message code="MrlLineCrDesc" /></td>
		 <td id="tdID">
			<input type="text" style="width: 375px;" autocomplete="off" size="25" readonly="readonly"
			maxlength="45" value="<%=dbpTransactionCodeMappingsVb.getMrlLineCrDesc()%>" id="txtMrlLineCrDesc" name="mrlLineCrDesc" class=" x-form-text x-form-field"/>
		</td>
	</tr>
	<tr>
		<td nowrap="" id="tdID"><message:message code="product" /></td>
		 <td id="tdID">
			<input readonly="readonly" type="text" style="width: 180px;text-transform: uppercase" autocomplete="off" size="25" 
			maxlength="8" value="<%=dbpTransactionCodeMappingsVb .getProduct()%>" id="txtProduct" name="product" class=" x-form-text x-form-field"/>
		</td>
		<td nowrap="" id="tdID"><message:message code="ProductDesc" /></td>
		 <td id="tdID">
			<input type="text" style="width: 375px;" autocomplete="off" size="25" readonly="readonly"
			maxlength="45" value="<%=dbpTransactionCodeMappingsVb.getProductDesc()%>" id="txtProductDesc" name="productDesc" class=" x-form-text x-form-field"/>
		</td>
	</tr>
	<tr>
		<td nowrap="" id="tdID"><message:message code="ProcessOuc" /></td>
		 <td id="tdID">
			<input readonly="readonly" type="text" style="width: 180px;text-transform: uppercase" autocomplete="off" size="25" 
			maxlength="10" value="<%=dbpTransactionCodeMappingsVb .getProcessOuc()%>" id="txtProcessOuc" name="processOuc" class=" x-form-text x-form-field"/>
		</td>
		<td nowrap="" id="tdID"><message:message code="ProcessOucDesc" /></td>
		 <td id="tdID">
			<input type="text" style="width: 375px;" autocomplete="off" size="25" readonly="readonly"
			maxlength="40" value="<%=dbpTransactionCodeMappingsVb.getProcessOucDesc()%>" id="txtProcessOucDesc" name="processOucDesc" class=" x-form-text x-form-field"/>
		</td>
	</tr>
	  
		  <tr>
		<td nowrap="" id="tdID"><message:message code="OucOverride" /></td>
		 <td id="tdID">
			<input readonly="readonly" type="text" style="width: 180px;text-transform: uppercase" autocomplete="off" size="25" 
			maxlength="10" value="<%=dbpTransactionCodeMappingsVb .getOucOverride()%>" id="txtOucOverride" name="oucOverride" class=" x-form-text x-form-field"/>
		</td>
		<td nowrap="" id="tdID"><message:message code="OucOverrideDesc" /></td>
		 <td id="tdID">
			<input type="text" style="width: 375px;" autocomplete="off" size="25" readonly="readonly"
			maxlength="40" value="<%=dbpTransactionCodeMappingsVb.getOucOverrideDesc()%>" id="txtOucOverrideDesc" name="oucOverrideDesc" class=" x-form-text x-form-field"/>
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
