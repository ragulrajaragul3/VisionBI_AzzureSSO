<%@page import="com.vision.vb.AccountsVb"%>
<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@include file="taglib_includes.jsp" %>
<%@include file="MagnifierFunction.jsp"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
 <%@page import="com.vision.util.Constants"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.wb.MenuWb"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.vb.DBPFinDlyTransCountVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<script src="js/jquery-ui.js"></script>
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
  	ArrayList<DBPFinDlyTransCountVb> dbpFinDlyTransCountList1     = null;
  	String strMakerName       = "";
	String strVerifierName    = "";
	NumSubTabVb vObjNumTab   = null;
	AlphaSubTabVb alphaSubTabVb=null;
	DBPFinDlyTransCountVb dbpFinDlyTransCountVb = null;
	ExceptionCode exceptionCode = null;
	ArrayList accrualStatusArrayC = null;
	ArrayList sourceidArrayC = null;
	ArrayList chennelArrayC = null;
	
	ArrayList<AlphaSubTabVb> dbpStatusAC = null;
	AlphaSubTabVb vObjAlphaTab = null;
	int queryPopupLength = -1;
	if(httpses.getAttribute("DetailsExceptionCode")!=null){
		exceptionCode = (ExceptionCode)httpses.getAttribute("DetailsExceptionCode");
		dbpFinDlyTransCountVb = (DBPFinDlyTransCountVb)exceptionCode.getOtherInfo();
		actionType = exceptionCode.getActionType();
		List list = (ArrayList)exceptionCode.getRequest();
		List list1 = (ArrayList)exceptionCode.getResponse();
		if(list1 != null && list1.size()>0)
			dbpFinDlyTransCountVb = (DBPFinDlyTransCountVb)list1.get(0);
		else
			dbpFinDlyTransCountVb = new DBPFinDlyTransCountVb();
		if (list != null && list.size()>0){
			sourceidArrayC= (ArrayList) list.get(0);
			dbpStatusAC = (ArrayList) list.get(1);
			chennelArrayC= (ArrayList) list.get(2);
			ExceptionCode expCode = (ExceptionCode) list.get(3);
			dbpFinDlyTransCountList1 =  (ArrayList)expCode.getResponse();
		}		
	}	
%>
<script>
$( "#lightcontentSelection" ).draggable({ handle: ".wowwindow-controlbar" });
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
    td1.innerHTML= "<input class='x-form-text x-form-field' type='text' name='txtErrorCode"+ intIndex + "' id='txtErrorCode"+ intIndex + "' value='' style='width:96%;'  maxlength=10 readonly='readonly'maxlength=10 onkeypress='return fnEnterAlphaNumber(event, this);' onBlur='fnEnterAlphaNumber(event, this);'/>";

    td2.innerHTML= "<input class='x-form-text x-form-field' type='text' name='txtErrorDescription"+ intIndex + "' id='txtErrorDescription"+ intIndex + "' value='' style='width:99% ;' maxlength=100 size=65 readonly='readonly'/>";

    td3.innerHTML= "<input class='x-form-text x-form-field' type='text' name='txtOriginalValueDetails"+ intIndex + "' id='txtOriginalValueDetails"+ intIndex + "' value='' style='width:98%; text-transform: uppercase;'  maxlength=10 onblur='fnEnterAlphaNumber(event, this);' onkeypress='fnEnterAlphaNumber(event, this);' readonly='readonly'/>";
    
    strInnerHtml = "<select class='chosen-select' style='width:99%'  name='lstDbpFinDlyTransCountStatus"+ intIndex + "'  id='lstDbpFinDlyTransCountStatus"+ intIndex + "' size=1 disabled='true'>";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code='select' /></option>";
    <% for (int intidx = 0; intidx <dbpStatusAC.size(); intidx++){%>
    	<% alphaSubTabVb = (AlphaSubTabVb) dbpStatusAC.get(intidx);%>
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
	if(clickColumn == "628")
		document.getElementById('txtVisionOuc').className =className;
	if(clickColumn == "074-CUS")
		document.getElementById('txtCustomerId').className =className;
	if(clickColumn == "252")
		document.getElementById('txtGlEnrichId').className =className;
	if(clickColumn == "257-ACC")
		document.getElementById('txtContractId').className =className;
	if(clickColumn == "170-BSGL")
		document.getElementById('txtBsGl').className =className;
	if(clickColumn == "170-PLGL")
		document.getElementById('txtPlGl').className =className;
	if(clickColumn == "032-MIS")
		document.getElementById('txtMisCurrency').className =className;
	if(clickColumn == "155")
		document.getElementById('txtPoolCode').className =className;
	if(clickColumn == "008-SID")
		document.getElementById('lstSourceId').className =className;
	if(clickColumn == "005-MSU")
		document.getElementById('lstVisionSbu').className =className;
	if(clickColumn == "005-RCT")
		document.getElementById('lstRecordType').className =className;
	if(clickColumn == "223")
		document.getElementById('txtAccountOfficer').className =className;
	if(clickColumn == "617-OOU")
		document.getElementById('txtOriginalOuc').className =className;
	if(clickColumn == "671")
		document.getElementById('txtOfficeAccount').className =className;
	if(clickColumn == "008-RCT")
		document.getElementById('lstRecordType').className =className;
}
</script>
<div class="wowwindow-controlbar">
	<div class="close" style="cursor:pointer;margin-top:5px;" onClick="fnClose();"></div>
	<div class="wowwindow-title" ><message:message code="dbpFinDlyTransCountDetails" /></div>
 </div>
 <div class="slidingDivSelection" style="display: block;width: 100%;height: 650px;position: 5px;overflow: auto;border-color: #34549A;border:none !important;">
<form method="POST" name="frmDBPAccountsDetails" id="frmDBPAccountsDetails" width="100%">
	<input type="hidden" name="txtSelectedErrorCode" id="txtSelectedErrorCode" value=""/>
	<input type="hidden" name="txtChildRecodCount" id="txtChildRecodCount" value="<%=(dbpFinDlyTransCountList1!=null && dbpFinDlyTransCountList1.size()>0?dbpFinDlyTransCountList1.size():1)%>"/>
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
if (actionType.equalsIgnoreCase("Clear") == false &&  dbpFinDlyTransCountList1.size() > 0 ){%>
	<%int intidx = 0;
	for(DBPFinDlyTransCountVb dbpFinDlyTransCountVb1:dbpFinDlyTransCountList1 ){%>
		 addControls1(<%=intidx%>, true);
         document.getElementById("txtErrorCode"+<%=intidx%>).value="<%=dbpFinDlyTransCountVb1.getErrorCode()%>";
         document.getElementById("txtErrorDescription"+<%=intidx%>).value="<%=dbpFinDlyTransCountVb1.getErrorDescription()%>";
         document.getElementById("txtOriginalValueDetails"+<%=intidx%>).value="";
         document.getElementById("lstDbpFinDlyTransCountStatus"+<%=intidx%>).value="<%=dbpFinDlyTransCountVb1.getDbpStatus()%>";
	<%intidx++;
	}
}else {%>
	createControls1(1);
<%}%>
</script>
<table border="0"  id="tableID"  width="99%; !important;" cellpadding="0" cellspacing="1">
	<tr>
		<td id="tdID"><message:message code="country" />&nbsp;<span style="color:red;">*</span></td>
		 <td id="tdID">
			<input type="text" style="width: 250px;text-transform: uppercase" autocomplete="off" size="25" 
			onblur="fnEnterOnlyAlpha(event, this);" onkeypress="fnEnterOnlyAlpha(event, this);" 
			maxlength="2" value="<%=dbpFinDlyTransCountVb.getCountry()%>" id="txtCountry" name="country" class=" x-form-text x-form-field"  readonly="readonly">
		</td>
		<td id="tdID"><message:message code="leBook" />&nbsp;<span style="color:red;">*</span></td>
		 <td id="tdID">
			<input type="text" style="width: 250px;text-transform: uppercase" autocomplete="off" size="25" 
			onkeypress="return blockNonNumbers(this, event, false, false);" onKeyUp="blockNonNumbers(this, event, false, false);"
			maxlength="2" value="<%=dbpFinDlyTransCountVb.getLeBook()%>" id="txtLeBook" name="leBook" class=" x-form-text x-form-field"  readonly="readonly">
		</td>
	</tr>
	<tr>
		<td id="tdID"><message:message code="customerId" /></td>
		<td id="tdID">
			<input type="text" maxlength="14" style="width: 250px;" 
			onblur="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
			autocomplete="off" size="24" class=" x-form-text x-form-field" value="<%=dbpFinDlyTransCountVb.getCustomerId()%>" name="customerId" id="txtCustomerId" readonly="readonly">
		</td>
		<td id="tdID"><message:message code="contractId" /></td>
		 <td id="tdID">
			<input type="text" style="width: 250px;text-transform: uppercase;" autocomplete="off" size="25" 
			onblur="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
			maxlength="20" value="<%=dbpFinDlyTransCountVb.getContractId()%>" id="txtContractId()" name="contractId" class=" x-form-text x-form-field" readonly="readonly">
		</td>
	</tr>
	<tr>	
		<td id="tdID"><message:message code="officeAccount" /></td>
		<td id="tdID">
			<input type="text" onblur="fnEnterAlphaNumber(event, this);" onkeypress="fnEnterAlphaNumber(event, this);" maxlength="20" style="width: 250px;" 
			autocomplete="off" size="24" class=" x-form-text x-form-field" value="<%=dbpFinDlyTransCountVb.getOfficeAccount()%>" name="officeAccount" id="txtOfficeAccount" readonly="readonly">
		</td>
		<td id="tdID"><message:message code="visionGl" /></td>
		 <td id="tdID">
			<input type="text" onkeypress="fnEnterAlphaNumber(event, this);" maxlength="4" style="width: 250px;" autocomplete="off" size="20"
			onblur="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);"  
			class=" x-form-text x-form-field" value="<%=dbpFinDlyTransCountVb.getVisionGl()%>" name="visionGl" id="txtVisionGl" readonly="readonly">
		</td>
	</tr>
	<tr>
	<tr>	
		<td id="tdID"><message:message code="glEnrichId" /></td>
		 <td id="tdID">
			<input type="text" onkeypress="fnEnterAlphaNumber(event, this);" maxlength="4" style="width: 250px;" autocomplete="off" size="20"
			onblur="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);"  
			class=" x-form-text x-form-field" value="<%=dbpFinDlyTransCountVb.getGlEnrichId()%>" name="glEnrichId" id="txtGLEnrichId" readonly="readonly">
		</td>
		<td id="tdID"><message:message code="channel"/></td>
		<td id="tdID">
			<div id='tdID'>
				<select class="chosen-select" name="channel" id="lstChannel" style="width:258px;" disabled="disabled">
				<option name="channel" value="-1"><message:message code="select" /></option>
				<% for (Ctr = 0; Ctr < chennelArrayC.size(); Ctr++){
					alphaSubTabVb = (AlphaSubTabVb) chennelArrayC.get(Ctr);
					if (dbpFinDlyTransCountVb.getChannel().equalsIgnoreCase(alphaSubTabVb.getAlphaSubTab())){%>
						<option Selected  value = "<%=alphaSubTabVb.getAlphaSubTab()%>" >  <%=alphaSubTabVb.getDescription().trim()%></option>
					<%}else{%>
						<option value = "<%=alphaSubTabVb.getAlphaSubTab()%>" >  <%=alphaSubTabVb.getDescription().trim()%></option>
					<%}}%>
					
				</select>
			</div>
		</td>
		
		</tr>
	<tr>	
		<td id="tdID"><message:message code="businessDate"/></td>
		<td id="tdID">
			  <input type="text" style="width: 250px;" autocomplete="off" size="25" 
			  onblur="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
			  maxlength="10" value="<%=dbpFinDlyTransCountVb.getBusinessDate()%>" id="txtBusinessDate" name="businessDate" class=" x-form-text x-form-field" readonly="readonly">
		</td>
		<td id="tdID"><message:message code="valueDate"/></td>
		<td id="tdID">
			  <input type="text" style="width: 250px;" autocomplete="off" size="25" 
			  onblur="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
			  maxlength="10" value="<%=dbpFinDlyTransCountVb.getValueDate()%>" id="txtValueDate" name="valueDate" class=" x-form-text x-form-field" readonly="readonly">
		</td>
	</tr>
	<tr>
		<td id="tdID"><message:message code="processOuc" /></td>
		<td id="tdID">
			<input type="text" maxlength="14" style="width: 250px;" 
			onblur="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
			autocomplete="off" size="24" class=" x-form-text x-form-field" value="<%=dbpFinDlyTransCountVb.getProcessOuc()%>" name="processOuc" id="txtProcessOuc" readonly="readonly">
		</td>
		<td id="tdID"><message:message code="TransactionCode" /></td>
		 <td id="tdID">
			<input type="text" style="width: 250px;text-transform: uppercase;" autocomplete="off" size="25" 
			onblur="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
			maxlength="20" value="<%=dbpFinDlyTransCountVb.getTransactionCode()%>" id="txtTransactionCode" name="transactionCode" class=" x-form-text x-form-field" readonly="readonly">
		</td>
	</tr>
	
	<tr>
	<td id="tdID"><message:message code="currency" /></td>
		<td id="tdID">
			<input type="text" onblur="fnEnterOnlyAlpha(event, this);" onkeypress="fnEnterOnlyAlpha(event, this);" 
			 maxlength="3" style="width: 250px;" autocomplete="off" size="20" 
			class=" x-form-text x-form-field" value="<%=dbpFinDlyTransCountVb.getCurrency()%>" name="currency" id="txtCurrency" readonly="readonly">
		</td>
		
		<td id="tdID"><message:message code="sourceId"/></td>
		<td id="tdID">
			<div id='tdID'>
				<select class="chosen-select" name="sourceId" id="lstSourceId" style="width:258px;" disabled="disabled">
				<option name="sourceId" value="-1"><message:message code="select" /></option>
				<% for (Ctr = 0; Ctr < sourceidArrayC.size(); Ctr++){
					vObjNumTab = (NumSubTabVb) sourceidArrayC.get(Ctr);
					if (dbpFinDlyTransCountVb.getSourceId()== vObjNumTab.getNumSubTab()){%>
						<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
					<%}else{%>
						<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
					<%}}%>
				</select>
			</div>
		</td>
	</tr>
	<tr>
		<td id="tdID"><message:message code="transVolumeDr" /></td>
		<td id="tdID">
			<input type="text" maxlength="14" style="width: 250px; text-align:right;" 
			onblur="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
			autocomplete="off" size="24" class=" x-form-text x-form-field" value="<%=dbpFinDlyTransCountVb.getTransVolumeDr()%>" name="transVolumeDr" id="txtTransVolumeDr" readonly="readonly">
		</td>
		<td id="tdID"><message:message code="transVolumeCr" /></td>
		 <td id="tdID">
			<input type="text" style="width: 250px;text-transform: uppercase; text-align:right;" autocomplete="off" size="25" 
			onblur="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
			maxlength="20" value="<%=dbpFinDlyTransCountVb.getTransVolumeCr()%>" id="txtTransVolumeCr" name="transVolumeCr" class=" x-form-text x-form-field" readonly="readonly">
		</td>
	</tr>
	<tr>
		<td id="tdID"><message:message code="transCountCr" /></td>
			 <td id="tdID">
				<input type="text" style="width: 250px;text-transform: uppercase; text-align:right;" autocomplete="off" size="25" 
				onblur="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
				maxlength="20" value="<%=dbpFinDlyTransCountVb.getTransCountCr()%>" id="txtTransVolumeCr" name="transCountCr" class=" x-form-text x-form-field" readonly="readonly">
		</td>
		<td id="tdID"><message:message code="transCountDr" /></td>
		<td id="tdID">
			<input type="text" maxlength="14" style="width: 250px; text-align:right;" 
			onblur="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
			autocomplete="off" size="24" class=" x-form-text x-form-field" value="<%=dbpFinDlyTransCountVb.getTransCountDr()%>" name="transCountDr" id="txtTransCountDr" readonly="readonly">
		</td>
		
	</tr>
	
	<tr>
		<td id="tdID"><message:message code="transFailure" /></td>
		<td id="tdID">
			<input type="text" maxlength="14" style="width: 250px; text-align:right;" 
			onblur="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
			autocomplete="off" size="24" class=" x-form-text x-form-field" value="<%=dbpFinDlyTransCountVb.getTransFailure()%>" name="transFailure" id="txtTransFailure" readonly="readonly">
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