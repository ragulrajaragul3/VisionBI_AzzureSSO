<%@page import="com.vision.vb.AccountsVb"%>
<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@include file="taglib_includes.jsp" %>
<%@include file="MagnifierFunction.jsp"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
 <%@page import="com.vision.util.Constants"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.wb.MenuWb"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.vb.DBPGlMappingsVb"%>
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
  	ArrayList<DBPGlMappingsVb> dbpGlMappingsList     = null;
  	String strMakerName       = "";
	String strVerifierName    = "";
	NumSubTabVb vObjNumTab   = null;
	DBPGlMappingsVb dbpGlMappingsVb = null;
	ExceptionCode exceptionCode = null;
	ArrayList statusArrayC = null;
	ArrayList<AlphaSubTabVb> dbpStatusAC = null;
	AlphaSubTabVb vObjAlphaTab = null;
	int queryPopupLength = -1;
	if(httpses.getAttribute("DetailsExceptionCode")!=null){
		exceptionCode = (ExceptionCode)httpses.getAttribute("DetailsExceptionCode");
		dbpGlMappingsVb = (DBPGlMappingsVb)exceptionCode.getOtherInfo();
		actionType = exceptionCode.getActionType();
		List list = (ArrayList)exceptionCode.getRequest();
		List list1 = (ArrayList)exceptionCode.getResponse();
		if(list1 != null && list1.size()>0)
			dbpGlMappingsVb = (DBPGlMappingsVb)list1.get(0);
		else
			dbpGlMappingsVb = new DBPGlMappingsVb();
		if (list != null && list.size()>0){
			statusArrayC = (ArrayList) list.get(0);
			dbpStatusAC = (ArrayList) list.get(1);
			ExceptionCode expCode = (ExceptionCode) list.get(2);
			dbpGlMappingsList =  (ArrayList)expCode.getResponse();
		}		
	}
%>
<script src="js/jquery-ui.js"></script>
<script>
$( "#lightcontentSelection" ).draggable({ handle: ".wowwindow-controlbar" });
screenVerificationReqd = '<%=dbpGlMappingsVb.isVerificationRequired()%>';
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
	if(errorCode =='275' || errorCode =='170-PLGL'){
		document.getElementById('txtPlGl').className = "highlightOnHover";
	}else{
		document.getElementById('txtPlGl').className = " x-form-text x-form-field";
	}
	if(errorCode =='278'){
		document.getElementById('txtProductDr').className = "highlightOnHover";
	}else{
		document.getElementById('txtProductDr').className = " x-form-text x-form-field";
	}
	if(errorCode =='279'){
		document.getElementById('txtProductCr').className = "highlightOnHover";
	}else{
		document.getElementById('txtProductCr').className = " x-form-text x-form-field";
	}
	if(errorCode =='281' || errorCode =='280'){
		document.getElementById('txtMrlLineDr').className = "highlightOnHover";
	}else{
		document.getElementById('txtMrlLineDr').className = " x-form-text x-form-field";
	}
	if(errorCode =='283' || errorCode =='282'){
		document.getElementById('txtMrlLineCr').className = "highlightOnHover";
	}else{
		document.getElementById('txtMrlLineCr').className = " x-form-text x-form-field";
	}
	if(errorCode =='284' || errorCode =='504-BCR'){
		document.getElementById('txtFrlLineBsCr').className = "highlightOnHover";
	}else{
		document.getElementById('txtFrlLineBsCr').className = " x-form-text x-form-field";
	}
	if(errorCode =='284-BDR' || errorCode =='504-BDR'){
		document.getElementById('txtFrlLineBsDr').className = "highlightOnHover";
	}else{
		document.getElementById('txtFrlLineBsDr').className = " x-form-text x-form-field";
	}
	if(errorCode =='285-PCR' || errorCode =='504-PLD' || errorCode =='285'){
		document.getElementById('txtFrlLinePlDr').className = "highlightOnHover";
	}else{
		document.getElementById('txtFrlLinePlDr').className = " x-form-text x-form-field";
	}
	if(errorCode =='504-PLC'){
		document.getElementById('txtFrlLinePlCr').className = "highlightOnHover";
	}else{
		document.getElementById('txtFrlLinePlCr').className = " x-form-text x-form-field";
	}
	if(errorCode =='286-OCR' || errorCode =='286-ODR' || errorCode =='172'){
		document.getElementById('txtOucOverride').className = "highlightOnHover";
	}else{
		document.getElementById('txtOucOverride').className = " x-form-text x-form-field";
	}
	if(errorCode =='170-BSGL'){
		document.getElementById('txtBsGl').className = "highlightOnHover";
	}else{
		document.getElementById('txtBsGl').className = " x-form-text x-form-field";
	}
	if(errorCode =='252'){
		document.getElementById('txtGLEnrichId').className = "highlightOnHover";
	}else{
		document.getElementById('txtGLEnrichId').className = " x-form-text x-form-field";
	}
}
</script>
<div class="wowwindow-controlbar">
	<div class="close" style="cursor:pointer;margin-top:5px;" onClick="fnClose();"></div>
	<div class="wowwindow-title" ><message:message code="dbpGlMappingDetails" /></div>
 </div>
 <div class="slidingDivSelection" style="display: block;width: 100%;height: 650px;position: 5px;overflow: auto;border-color: #34549A;border:none !important;">
<form method="POST" name="frmDBPAccountsDetails" id="frmDBPAccountsDetails" width="100%">
	<input type="hidden" name="txtSelectedErrorCode" id="txtSelectedErrorCode" value=""/>
	<input type="hidden" name="txtChildRecodCount" id="txtChildRecodCount" value="<%=(dbpGlMappingsList!=null && dbpGlMappingsList.size()>0?dbpGlMappingsList.size():1)%>"/>
   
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
 if(actionType.equalsIgnoreCase("Clear") == false && (dbpGlMappingsList !=null && dbpGlMappingsList.size() > 0 )){%>
	<%int intidx = 0;
	for(DBPGlMappingsVb dbpAccountsTempVb : dbpGlMappingsList){%>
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
<table border="0"  id="tableID"  width="100%" cellpadding="0" cellspacing="1" style="padding-bottom:10px !important;">
	<tr>
		<td id="tdID" nowrap><message:message code="status" /></td>
		<td id="tdID">
			<div id='tes'>
				<select class="chosen-select" name="glMapStatus" id="lstGlMapStatus" style="width:189px;" disabled="true">
				<option name="glMapStatus" value="-1"><message:message code="select" /></option>
				<% for (Ctr = 0; Ctr < statusArrayC.size(); Ctr++){
					vObjNumTab = (NumSubTabVb) statusArrayC.get(Ctr);
					if (dbpGlMappingsVb.getDbStatus()== vObjNumTab.getNumSubTab()){%>
						<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
					<%}else{%>
						<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
					<%}}%>
				</select>
			</div>
		</td>
	</tr>
	<tr>
		<td nowrap="" id="tdID"><message:message code="country" />&nbsp;<span style="color:red;">*</span></td>
		 <td id="tdID">
			<input type="text" style="width: 180px;text-transform: uppercase" autocomplete="off" size="25" 
			maxlength="2" value="<%=dbpGlMappingsVb.getCountry()%>" id="txtDetailsCountry" name="country" class=" x-form-text x-form-field" readonly="readonly">
		</td>
		<td nowrap="" id="tdID"><message:message code="leBook" />&nbsp;<span style="color:red;">*</span></td>
		 <td id="tdID">
			<input type="text" style="width: 375px;text-transform: uppercase" autocomplete="off" size="25" 
			maxlength="2" value="<%=dbpGlMappingsVb.getLeBook()%>" id="txtDetailsLeBook" name="leBook" class=" x-form-text x-form-field" readonly="readonly">
		</td>
	</tr>
	<tr>
		<td nowrap="" id="tdID"><message:message code="bsGL" />&nbsp;<span style="color:red;">*</span></td>
		 <td id="tdID">
			<input type="text" style="width: 180px;text-transform: uppercase" 
			autocomplete="off" maxlength="12" size="20" class=" x-form-text x-form-field" value="<%=dbpGlMappingsVb.getBsGl()%>" id="txtBsGl" name="bsGl" readonly="readonly">
		</td>
		<td nowrap="" id="tdID"><message:message code="description" /></td>
		 <td id="tdID">
			<input type="text"  style="width: 375px;" autocomplete="off" size="25" 
			maxlength="45" readonly="readonly" value="<%=dbpGlMappingsVb.getBsGlDesc()%>" id="txtBsGlDesc" name="bsGlDesc" class=" x-form-text x-form-field" readonly="readonly">
		</td>
	</tr>
	<tr>
		<td nowrap="" id="tdID"><message:message code="plGL" />&nbsp;<span style="color:red;">*</span></td>
		 <td id="tdID">
			<input type="text" style="width: 180px;text-transform: uppercase" 
			autocomplete="off" maxlength="12" size="20" class=" x-form-text x-form-field" value="<%=dbpGlMappingsVb.getPlGl()%>" id="txtPlGl" name="plGl" readonly="readonly">
		</td>
		<td nowrap="" id="tdID"><message:message code="description" /></td>
		 <td id="tdID">
			<input type="text"  style="width: 375px;" autocomplete="off" size="25" 
			maxlength="45" readonly="readonly" value="<%=dbpGlMappingsVb.getPlGlDesc()%>" id="txtPlGlDesc" name="plGlDesc" class=" x-form-text x-form-field" readonly="readonly">
		</td>
	</tr>
	<tr>
	<td nowrap="" id="tdID"><message:message code="glEnrichId" />&nbsp;<span style="color:red;">*</span></td>
		 <td id="tdID">
			<input type="text" style="width: 180px;text-transform: uppercase" autocomplete="off" size="20" 
			class=" x-form-text x-form-field" value="<%=dbpGlMappingsVb.getGlEnrichId()%>" name="glEnrichId" id="txtGLEnrichId" readonly="readonly">
	</td>
	<td nowrap="" id="tdID"><message:message code="description" /></td>
		 <td id="tdID">
			<input type="text"  style="width: 375px;" autocomplete="off" size="25" 
			maxlength="45" readonly="readonly" value="<%=dbpGlMappingsVb.getGlEnrichIdDesc()%>" id="txtGLEnrichIdDesc" name="glEnrichIdDesc" class=" x-form-text x-form-field" readonly="readonly">
	</td>
	</tr>
	<tr>
		<td colspan="6" id="tdID"><div id="hrcol"></div></td>
	</tr>
	<tr>
  <td colspan="4" id="tdID"><label style="font-size:12px;padding-bottom: 8px;color: #29ABE1 !important"><message:message code="frl"/></label></td>
 </tr>
	
	<tr>
		<td nowrap="" id="tdID"><message:message code="lineBSDebit" /></td>
		 <td id="tdID">
			<input type="text" style="width: 180px;text-transform: uppercase" 
			autocomplete="off" maxlength="8" size="20" class=" x-form-text x-form-field" value="<%=dbpGlMappingsVb.getFrlLineBsDr()%>" id="txtFrlLineBsDr" name="frlLineBsDr" readonly="readonly">
		</td>
		<td nowrap="" id="tdID"><message:message code="description" /></td>
		 <td id="tdID">
			<input type="text"  style="width: 375px;" autocomplete="off" size="25" 
			maxlength="45" readonly="readonly" value="<%=dbpGlMappingsVb.getFrlLineBsDrDes()%>" id="txtFrlLineBsDrDes" name="frlLineBsDrDes" class=" x-form-text x-form-field" readonly="readonly">
		</td>
	</tr>
	<tr>
		<td nowrap="" id="tdID"><message:message code="lineBSCredit" /></td>
		 <td id="tdID">
			<input type="text" style="width: 180px;text-transform: uppercase" 
			autocomplete="off" maxlength="8" size="20" class=" x-form-text x-form-field" value="<%=dbpGlMappingsVb.getFrlLineBsCr()%>" id="txtFrlLineBsCr" name="frlLineBsCr" readonly="readonly">
		</td>
		<td nowrap="" id="tdID"><message:message code="description" /></td>
		 <td id="tdID">
			<input type="text"  style="width: 375px;" autocomplete="off" size="25" 
			maxlength="45" readonly="readonly" value="<%=dbpGlMappingsVb.getFrlLineBsCrDesc()%>" id="txtFrlLineBsCrDesc" name="frlLineBsCrDesc" class=" x-form-text x-form-field" readonly="readonly">
		</td>
	</tr>
	<tr>
		<td nowrap="" id="tdID"><message:message code="linePLDebit" /></td>
		 <td id="tdID">
			<input type="text" style="width: 180px;text-transform: uppercase" 
			autocomplete="off" maxlength="8" size="20" class=" x-form-text x-form-field" value="<%=dbpGlMappingsVb.getFrlLinePlDr()%>" id="txtFrlLinePlDr" name="frlLinePlDr" readonly="readonly">
		</td>
		<td nowrap="" id="tdID"><message:message code="description" /></td>
		 <td id="tdID">
			<input type="text"  style="width: 375px;" autocomplete="off" size="25" 
			maxlength="45" readonly="readonly" value="<%=dbpGlMappingsVb.getFrlLinePlDrDesc()%>" id="txtFrlLinePlDrDesc" name="frlLinePlDrDesc" class=" x-form-text x-form-field" readonly="readonly">
		</td>
	</tr>
	<tr>
		<td nowrap="" id="tdID"><message:message code="linePLCredit" /></td>
		 <td id="tdID">
			<input type="text" style="width: 180px;text-transform: uppercase" 
			autocomplete="off" maxlength="8" size="20" class=" x-form-text x-form-field" value="<%=dbpGlMappingsVb.getFrlLinePlCr()%>" id="txtFrlLinePlCr" name="frlLinePlCr" readonly="readonly">
		</td>
		<td nowrap="" id="tdID"><message:message code="description" /></td>
		 <td id="tdID">
			<input type="text"  style="width: 375px;" autocomplete="off" size="25" 
			maxlength="45" readonly="readonly" value="<%=dbpGlMappingsVb.getFrlLinePlCrDesc()%>" id="txtFrlLinePlCrDesc" name="frlLinePlCrDesc" class=" x-form-text x-form-field" readonly="readonly">
		</td>
	</tr>
	<tr>
		<td colspan="6" id="tdID"><div id="hrcol"></div></td>
	</tr>
	<tr>
  <td colspan="4" id="tdID"><label style="font-size:12px;padding-bottom: 8px;color: #29ABE1 !important"><message:message code="mrl"/></label></td>
 </tr>
 
	<tr>
		<td nowrap="" id="tdID"><message:message code="lineDebit" /></td>
		 <td id="tdID">
			<input type="text" style="width: 180px;text-transform: uppercase" 
			autocomplete="off" maxlength="7" size="20" class=" x-form-text x-form-field" value="<%=dbpGlMappingsVb.getMrlLineDr()%>" id="txtMrlLineDr" name="mrlLineDr" readonly="readonly">
		</td>
		<td nowrap="" id="tdID"><message:message code="description" /></td>
		 <td id="tdID">
			<input type="text"  style="width: 375px;" autocomplete="off" size="25" 
			maxlength="45" readonly="readonly" value="<%=dbpGlMappingsVb.getMrlLineDrDesc()%>" id="txtMrlLineDrDesc" name="mrlLineDrDesc" class=" x-form-text x-form-field" readonly="readonly">
		</td>
	</tr>
	<tr>
		<td nowrap="" id="tdID"><message:message code="lineCredit" /></td>
		 <td id="tdID">
			<input type="text" style="width: 180px;text-transform: uppercase" 
			autocomplete="off" maxlength="7" size="20" class=" x-form-text x-form-field" value="<%=dbpGlMappingsVb.getMrlLineCr()%>" id="txtMrlLineCr" name="mrlLineCr" readonly="readonly">
		</td>
		<td nowrap="" id="tdID"><message:message code="description" /></td>
		 <td id="tdID">
			<input type="text"  style="width: 375px;" autocomplete="off" size="25" 
			maxlength="45" readonly="readonly" value="<%=dbpGlMappingsVb.getMrlLineCrDesc()%>" id="txtMrlLineCrDesc" name="mrlLineCrDesc" class=" x-form-text x-form-field" readonly="readonly">
		</td>
	</tr>
	<tr>
		<td colspan="6" id="tdID"><div id="hrcol"></div></td>
	</tr>
	<tr>
  <td colspan="4" id="tdID"><label style="font-size:12px;padding-bottom: 8px;color: #29ABE1 !important"><message:message code="product"/></label></td>
 </tr>
 	
	<tr>	
		<td nowrap="" id="tdID"><message:message code="debit"/></td>
		<td id="tdID">
			  <input type="text" style="width: 180px;text-transform: uppercase" autocomplete="off" size="25" 
			  maxlength="8" value="<%=dbpGlMappingsVb.getProductDr()%>" id="txtProductDr" name="productDr" class=" x-form-text x-form-field" readonly="readonly">
		</td>
		<td nowrap="" id="tdID"><message:message code="description" /></td>
		 <td id="tdID">
			<input type="text"  style="width: 375px;" autocomplete="off" size="25" 
			maxlength="45" readonly="readonly" value="<%=dbpGlMappingsVb.getProductDrDesc()%>" id="txtProductDrDesc" name="productDrDesc" class=" x-form-text x-form-field" readonly="readonly">
		</td>
	</tr>
	<tr>
		<td nowrap="" id="tdID"><message:message code="credit"/></td>
		<td id="tdID">
			  <input type="text" style="width: 180px;text-transform: uppercase" autocomplete="off" size="25" 
			  maxlength="8" value="<%=dbpGlMappingsVb.getProductCr()%>" id="txtProductCr" name="productCr" class=" x-form-text x-form-field" readonly="readonly">
		</td>
		<td nowrap="" id="tdID"><message:message code="description" /></td>
		 <td id="tdID">
			<input type="text"  style="width: 375px;" autocomplete="off" size="25" 
			maxlength="45" readonly="readonly" value="<%=dbpGlMappingsVb.getProductCrDesc()%>" id="txtProductCrDesc" name="productCrDesc" class=" x-form-text x-form-field" readonly="readonly">
		</td>
	</tr>
	<tr>
		<td colspan="6" id="tdID"><div id="hrcol"></div></td>
	</tr>
	<tr>
	<td nowrap="" id="tdID"><message:message code="oucOverride" /></td>
		 <td id="tdID">
			<input type="text" style="width: 180px;text-transform: uppercase" autocomplete="off" size="25" 
			maxlength="10" value="<%=dbpGlMappingsVb.getOucOverride()%>" id="txtOucOverride" name="oucOverride" class=" x-form-text x-form-field" readonly="readonly">
	</td>
	<td nowrap="" id="tdID"><message:message code="description" /></td>
		 <td id="tdID">
			<input type="text"  style="width: 375px;" autocomplete="off" size="25" 
			maxlength="45" readonly="readonly" value="<%=dbpGlMappingsVb.getOucOverrideDesc()%>" id="txtOucOverrideDesc" name="oucOverrideDesc" class=" x-form-text x-form-field" readonly="readonly">
	</td>
	</tr>
	<tr>
	<td nowrap="" id="tdID"><message:message code="taxAllowable" /></td>
		 <td id="tdID">
			<input type="text" style="width: 180px;text-align:right;text-transform: uppercase" autocomplete="off" 
			size="25" maxlength="6" value="<%=dbpGlMappingsVb.getTaxAllowable()%>" id="txtTaxAllowable" name="taxAllowable" class=" x-form-text x-form-field" readonly="readonly">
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