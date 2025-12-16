<%@page import="com.vision.vb.AccountsVb"%>
<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@include file="taglib_includes.jsp" %>
<%@include file="MagnifierFunction.jsp"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
 <%@page import="com.vision.util.Constants"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.wb.MenuWb"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.vb.DBPMergeTableVb"%>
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
  	ArrayList<DBPMergeTableVb> dbpMergeTableList     = null;
  	String strMakerName       = "";
	String strVerifierName    = "";
	NumSubTabVb vObjNumTab   = null;
	DBPMergeTableVb dbpMergeTableVb = null;
	ExceptionCode exceptionCode = null;
	ArrayList statusArrayC = null;
	ArrayList<NumSubTabVb> accrualStatusArrayC = null;
	ArrayList<AlphaSubTabVb> drCrMappingArrayC = null;
	ArrayList<AlphaSubTabVb> dbpStatusAC = null;
	AlphaSubTabVb vObjAlphaTab = null;
	int queryPopupLength = -1;
	if(httpses.getAttribute("DetailsExceptionCode")!=null){
		exceptionCode = (ExceptionCode)httpses.getAttribute("DetailsExceptionCode");
		dbpMergeTableVb = (DBPMergeTableVb)exceptionCode.getOtherInfo();
		actionType = exceptionCode.getActionType();
		List list = (ArrayList)exceptionCode.getRequest();
		List list1 = (ArrayList)exceptionCode.getResponse();
		if(list1 != null && list1.size()>0)
			dbpMergeTableVb = (DBPMergeTableVb)list1.get(0);
		else
			dbpMergeTableVb = new DBPMergeTableVb();
		if (list != null && list.size()>0){
			statusArrayC = (ArrayList) list.get(0);
			drCrMappingArrayC  = (ArrayList) list.get(1);
			accrualStatusArrayC = (ArrayList) list.get(2);
			dbpStatusAC = (ArrayList) list.get(3);
			ExceptionCode expCode = (ExceptionCode) list.get(4);
			dbpMergeTableList =  (ArrayList)expCode.getResponse();
		}		
	}
%>
<script src="js/jquery-ui.js"></script>
<script>
$( "#lightcontentSelection" ).draggable({ handle: ".wowwindow-controlbar" });
screenVerificationReqd = '<%=dbpMergeTableVb.isVerificationRequired()%>';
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
	var errorCode = document.getElementById('txtErrorCode'+i).value;
	if(errorCode=='170-PLS'){//bs_gl 
		document.getElementById('txtPlGlStart').className = "highlightOnHover";
	}else{
		document.getElementById('txtPlGlStart').className = " x-form-text x-form-field";
	}
	if(errorCode=='170-PLE'){//Accrual_Status
		document.getElementById('txtPlGlEnd').className = "highlightOnHover";
	}else{
		document.getElementById('txtPlGlEnd').className = " x-form-text x-form-field";
	}
	if(errorCode=='170-BSGL'||errorCode=='288'){//Accrual_Status
		document.getElementById('txtBsGl').className = "highlightOnHover";
	}else{
		document.getElementById('txtBsGl').className = " x-form-text x-form-field";
	}
	if(errorCode=='287'||errorCode=='292'||errorCode=='291'){//Accrual_Status
		document.getElementById('txtPlGlStart').className = "highlightOnHover";
		document.getElementById('txtPlGlEnd').className = "highlightOnHover";
	}else{
		document.getElementById('txtPlGlStart').className = " x-form-text x-form-field";
		document.getElementById('txtPlGlEnd').className = " x-form-text x-form-field";
	}
	if(errorCode=='289'){//Accrual_Status
		document.getElementById('txtPlGlStart').className = "highlightOnHover";
		document.getElementById('txtPlGlEnd').className = "highlightOnHover";
	}else{
		document.getElementById('txtPlGlStart').className = " x-form-text x-form-field";
		document.getElementById('txtPlGlEnd').className = " x-form-text x-form-field";
	}
	if(errorCode=='290'){//Accrual_Status
		document.getElementById('txtPlGlStart').className = "highlightOnHover";
		document.getElementById('txtPlGlEnd').className = "highlightOnHover";
	}else{
		document.getElementById('txtPlGlStart').className = " x-form-text x-form-field";
		document.getElementById('txtPlGlEnd').className = " x-form-text x-form-field";
	}
	if(errorCode=='005-ACS'){
		hilightComboClass("lstAccrualStatus");
	}else{
		unHilightComboClass("lstAccrualStatus");
	}	
}
</script>
<div class="wowwindow-controlbar">
	<div class="close" style="cursor:pointer;margin-top:5px;" onClick="fnClose();"></div>
	<div class="wowwindow-title"><message:message code="dbpMergeTableDetails" /></div>
 </div>
<div class="slidingDivSelection" style="display: block;width: 100%;height: 650px;position: 5px;overflow: auto;border-color: #34549A;border:none !important;">
<form method="POST" name="frmDBPAccountsDetails" id="frmDBPAccountsDetails" width="100%">
	<input type="hidden" name="txtSelectedErrorCode" id="txtSelectedErrorCode" value=""/>
	<input type="hidden" name="txtChildRecodCount" id="txtChildRecodCount" value="<%=(dbpMergeTableList!=null && dbpMergeTableList.size()>0?dbpMergeTableList.size():1)%>"/>
   
   	 <table class="display" id="gridtableDetailsID" style="width: 98%; margin-left: 10px; margin-right: 10px;">
           <thead>
               <tr>
				<th style="width: 15%" class="ui-state-default" nowrap><message:message code="errorCodes"/>&nbsp;<span style="color:red;">*</span></th>
				<th style="width: 35%" class="ui-state-default" nowrap><message:message code="description"/></th>
				<th style="width: 15%" class="ui-state-default" nowrap><message:message code="originalValue"/></th>
				<th style="width: 20%" class="ui-state-default" nowrap><message:message code="status"/></th>
               </tr>
           </thead>
		<tbody></tbody>
	</table>
<script>
<%
 if(actionType.equalsIgnoreCase("Clear") == false && (dbpMergeTableList !=null && dbpMergeTableList.size() > 0 )){%>
	<%int intidx = 0;
	for(DBPMergeTableVb dbpAccountsTempVb : dbpMergeTableList){%>
		addControls1(<%=intidx%>, true);
         document.getElementById("txtErrorCode"+<%=intidx%>).value="<%=dbpAccountsTempVb.getErrorCode()%>";
         document.getElementById("txtErrorDescription"+<%=intidx%>).value="<%=dbpAccountsTempVb.getErrorDescription()%>";
         document.getElementById("lstDbpMergeTableStatus"+<%=intidx%>).value="<%=dbpAccountsTempVb.getDbpStatus()%>";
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
			<select class='chosen-select' name="glMapStatus" id="lstGlMapStatus" style="width:383px;">
			<option name="glMapStatus" value="-1"><message:message code="select" /></option>
			<% for (Ctr = 0; Ctr < statusArrayC.size(); Ctr++){
				vObjNumTab = (NumSubTabVb) statusArrayC.get(Ctr);
				if (dbpMergeTableVb.getDbStatus()== vObjNumTab.getNumSubTab()){%>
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
			<input type="text" style="width: 375px;text-transform: uppercase" autocomplete="off" size="25" readonly='readonly'
			maxlength="2" value="<%=dbpMergeTableVb.getCountry()%>" id="txtCountry" name="country" class=" x-form-text x-form-field">
		</td>
		<td nowrap="" id="tdID"><message:message code="leBook" />&nbsp;<span style="color:red;">*</span></td>
		 <td id="tdID">
			<input type="text" style="width: 375px;text-transform: uppercase" autocomplete="off" size="25" readonly='readonly'
			maxlength="2" value="<%=dbpMergeTableVb.getLeBook()%>" id="txtLeBook" name="leBook" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>
		<td nowrap="" id="tdID"><message:message code="BsGl"/></td>
		<td id="tdID">
			  <input type="text" style="width: 375px;text-transform: uppercase" autocomplete="off" size="25" readonly='readonly'
			  maxlength="8" value="<%=dbpMergeTableVb.getBsGl()%>" id="txtBsGl" name="productDr" class=" x-form-text x-form-field">
		</td>
		<td nowrap="" id="tdID"><message:message code="description" /></td>
		 <td id="tdID">
			<input type="text"  style="width: 375px;" autocomplete="off" size="25" readonly='readonly'
			maxlength="45" readonly="readonly" value="<%=dbpMergeTableVb.getBsGLDesc()%>" id="txtBsGlDesc" name="productDrDesc" class=" x-form-text x-form-field">
		</td>
	</tr>	
	<tr>
		<td nowrap="" id="tdID"><message:message code="sequence" />&nbsp;<span style="color:red;">*</span></td>
		 <td id="tdID">
			<input type="text" style="width: 375px;text-transform: uppercase" readonly='readonly'
			autocomplete="off" maxlength="12" size="20" class=" x-form-text x-form-field" value="<%=dbpMergeTableVb.getSequenceMt()%>" id="txtPlGl" name="plGl">
		</td>
	</tr>
	
	<tr>
		<td nowrap="" id="tdID"><message:message code="drCrMapping" />&nbsp;<span style="color:red;">*</span></td>
		 <td id="tdID">
			<select class='chosen-select' name="glMapStatus" id="lstDrCrMapping" style="width:383px;" disabled="true">
				<option name="glMapStatus" value="-1"><message:message code="select" /></option>
				<% for (Ctr = 0; Ctr < drCrMappingArrayC.size(); Ctr++){
					AlphaSubTabVb alphaSubTabVb = (AlphaSubTabVb) drCrMappingArrayC.get(Ctr);
					if (dbpMergeTableVb.getDrCrMapping().equalsIgnoreCase(alphaSubTabVb.getAlphaSubTab())){%>
						<option Selected value = "<%=alphaSubTabVb.getAlphaSubTab()%>" >  <%=alphaSubTabVb.getDescription().trim()%></option>
					<%}else{%>
						<option value = "<%=alphaSubTabVb.getAlphaSubTab()%>" >  <%=alphaSubTabVb.getDescription().trim()%></option>
				<%}}%>
			</select>
		</td>
		<td nowrap="" id="tdID"><message:message code="accrualStatus" /></td>
		 <td id="tdID">
			<select class='chosen-select' name="glMapStatus" id="lstAccrualStatus" style="width:383px;" disabled="true">
			<option name="glMapStatus" value="-1"><message:message code="select" /></option>
			<% for (Ctr = 0; Ctr < accrualStatusArrayC.size(); Ctr++){
				vObjNumTab = (NumSubTabVb) accrualStatusArrayC.get(Ctr);
				if (dbpMergeTableVb.getAccrualStatus() == vObjNumTab.getNumSubTab()){%>
					<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" ><%=vObjNumTab.getDescription().trim()%></option>
				<%}else{%>
					<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
				<%}}%>
			</select>
		</td>
	</tr>
	<tr>
	<td nowrap="" id="tdID"><message:message code="plGlStart" />&nbsp;<span style="color:red;">*</span></td>
		 <td id="tdID">
			<input type="text" maxlength="4" style="width: 375px;text-transform: uppercase" autocomplete="off" size="20" readonly='readonly'
			class=" x-form-text x-form-field" value="<%=dbpMergeTableVb.getPlGlStart()%>" name="glEnrichId" id="txtPlGlStart">
	</td>
	<td nowrap="" id="tdID"><message:message code="description" /></td>
		 <td id="tdID">
			<input type="text"  style="width: 375px;" autocomplete="off" size="25" readonly='readonly'
			maxlength="45" readonly="readonly" value="<%=dbpMergeTableVb.getPlGlStartDesc()%>" id="txtPlGlStartDesc" name="glEnrichIdDesc" class=" x-form-text x-form-field">
	</td>
	</tr>
	<tr>
	<td nowrap="" id="tdID"><message:message code="plGlEnd" />&nbsp;<span style="color:red;">*</span></td>
		 <td id="tdID">
			<input type="text" maxlength="4" style="width: 375px;text-transform: uppercase" autocomplete="off" size="20" readonly='readonly'
			class=" x-form-text x-form-field" value="<%=dbpMergeTableVb.getPlGlEnd()%>" name="glEnrichId" id="txtPlGlEnd">
	</td>
	<td nowrap="" id="tdID"><message:message code="description" /></td>
		 <td id="tdID">
			<input type="text"  style="width: 375px;" autocomplete="off" size="25" readonly='readonly'
			maxlength="45" readonly="readonly" value="<%=dbpMergeTableVb.getPlGlEndDesc()%>" id="txtPlGlEndDesc" name="glEnrichIdDesc" class=" x-form-text x-form-field">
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