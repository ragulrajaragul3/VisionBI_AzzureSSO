<%@page import="com.vision.vb.AccountsVb"%>
<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@include file="taglib_includes.jsp" %>
<%@include file="MagnifierFunction.jsp"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
 <%@page import="com.vision.util.Constants"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.wb.MenuWb"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.vb.DBPContractIssuesVb"%>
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
  	ArrayList<DBPContractIssuesVb> dbpContractIssuesList     = null;
  	String strMakerName       = "";
	String strVerifierName    = "";
	NumSubTabVb vObjNumTab   = null;
	DBPContractIssuesVb dbpContractIssuesVb = null;
	ExceptionCode exceptionCode = null;
 	ArrayList couponFrequencyAC = null;
 	ArrayList issueTypeAC = null;
 	ArrayList issueCategoryAC = null;
 	ArrayList quotedUnquotedAC = null;
 	ArrayList issuePortfolioAC = null;
 	ArrayList issueGovtNonGovtAC = null;
 	ArrayList issueMarketTypeAC = null;
 	ArrayList couponIndexAC = null;
 	ArrayList issueAttribute1AC = null;
 	ArrayList issueAttribute2AC = null;
 	ArrayList interestBasisAC = null;
 	ArrayList contractIssuesAC = null;
	ArrayList<AlphaSubTabVb> dbpStatusAC = null;
	AlphaSubTabVb vObjAlphaTab = null;
	int queryPopupLength = -1;
	if(httpses.getAttribute("DetailsExceptionCode")!=null){
		exceptionCode = (ExceptionCode)httpses.getAttribute("DetailsExceptionCode");
		dbpContractIssuesVb = (DBPContractIssuesVb)exceptionCode.getOtherInfo();
		actionType = exceptionCode.getActionType();
		List list = (ArrayList)exceptionCode.getRequest();
		List list1 = (ArrayList)exceptionCode.getResponse();
		if(list1 != null && list1.size()>0)
			dbpContractIssuesVb = (DBPContractIssuesVb)list1.get(0);
		else
			dbpContractIssuesVb = new DBPContractIssuesVb();
		if (list != null && list.size()>0){
			couponFrequencyAC = (ArrayList) list.get(0);
			issueTypeAC = (ArrayList) list.get(1);
			issueCategoryAC = (ArrayList) list.get(2);
			quotedUnquotedAC = (ArrayList) list.get(3);
			issuePortfolioAC = (ArrayList) list.get(4); 
			issueGovtNonGovtAC = (ArrayList) list.get(5);
			issueMarketTypeAC = (ArrayList) list.get(6);
			couponIndexAC = (ArrayList) list.get(7);
			issueAttribute1AC = (ArrayList) list.get(8);
			issueAttribute2AC = (ArrayList) list.get(9);
			interestBasisAC = (ArrayList) list.get(10);
			dbpStatusAC = (ArrayList) list.get(11);
			ExceptionCode expCode = (ExceptionCode) list.get(12);
			dbpContractIssuesList =  (ArrayList)expCode.getResponse();
		}		
	}
%>
<script src="js/jquery-ui.js"></script>
<script>
$( "#lightcontentSelection" ).draggable({ handle: ".wowwindow-controlbar" });
screenVerificationReqd = '<%=dbpContractIssuesVb.isVerificationRequired()%>';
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
	if(errorCode=='005-CFR'){
		hilightComboClass("lstCouponFrequency");		
	}else{
		unHilightComboClass("lstCouponFrequency");
	}
	if(errorCode=='005-ISS'){
		hilightComboClass("lstIssueType");
	}else{
		unHilightComboClass("lstIssueType");
	}
	if(errorCode=='005-ISC'){
		hilightComboClass("lstIssueCategory");		
	}else{
		unHilightComboClass("lstIssueCategory");
	}
	if(errorCode=='005-QUQ'){
		hilightComboClass("lstQuotedUnquoted");
	}else{
		unHilightComboClass("lstQuotedUnquoted");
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
	if(errorCode=='005-CIN'){
		hilightComboClass("lstCouponIndex");
	}else{
		unHilightComboClass("lstCouponIndex");
	}
	if(errorCode=='008-ACB'){
		hilightComboClass("lstAccrualBasis");
	}else{
		unHilightComboClass("lstAccrualBasis");
	}
	if(errorCode=='008-YLB'){
		document.getElementById('txtYieldBasis').className = "highlightOnHover";
	}else{
		document.getElementById('txtYieldBasis').className = " x-form-text x-form-field";
	}
	if(errorCode=='005-IA1'){//
		hilightComboClass("lstIssueAttribute1");
	}else{
		unHilightComboClass("lstIssueAttribute1");
	}
	if(errorCode=='005-IA2'){
		hilightComboClass("lstIssueAttribute2");
	}else{
		unHilightComboClass("lstIssueAttribute2");
	}
	if(errorCode=='032-ISS'){
		document.getElementById('txtIssueCcy').className = "highlightOnHover";
	}else{
		document.getElementById('txtIssueCcy').className = " x-form-text x-form-field";
	}
}
</script>
<div class="wowwindow-controlbar">
	<div class="close" style="cursor:pointer;margin-top:5px;" onClick="fnClose();"></div>
	<div class="wowwindow-title"><message:message code="dbpContractIssuesDetails" /></div>
 </div>
 <div class="slidingDivSelection" style="display: block;width: 100%;height: 650px;position: 5px;overflow: auto;border-color: #34549A;border:none !important;">
<form method="POST" name="frmDBPAccountsDetails" id="frmDBPAccountsDetails" width="100%">
	<input type="hidden" name="txtSelectedErrorCode" id="txtSelectedErrorCode" value=""/>
	<input type="hidden" name="txtChildRecodCount" id="txtChildRecodCount" value="<%=(dbpContractIssuesList!=null && dbpContractIssuesList.size()>0?dbpContractIssuesList.size():1)%>"/>
   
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
 if(actionType.equalsIgnoreCase("Clear") == false && (dbpContractIssuesList !=null && dbpContractIssuesList.size() > 0 )){%>
	<%int intidx = 0;
	for(DBPContractIssuesVb dbpAccountsTempVb : dbpContractIssuesList){%>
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
	<tbody>
	<tr>
		<td nowrap id="tdID"><message:message code="issueId" />&nbsp;<span style="color:red;">*</span></td>
		 <td id="tdID">
			<input type="text" style="width: 180px;background-color: 	#D9D9DC;text-align: left" autocomplete="off" size="25"  readonly="readonly"
			maxlength="6"  value="<%=dbpContractIssuesVb.getIssueId()%>"  id="txtIssueId" name="issueId" class=" x-form-text x-form-field">
		</td>
		
		<td nowrap id="tdID"><message:message code="issueCcy" />&nbsp;<span style="color:red;">*</span></td>
		 <td id="tdID">
			<input type="text" style="width: 180px;text-transform: uppercase;" autocomplete="off" size="25" readonly="readonly"
			maxlength="2" value="<%=dbpContractIssuesVb.getIssueCcy()%>" id="txtIssueCcy"   name="issueCcy" class=" x-form-text x-form-field">
		</td>
	</tr>     
	<tr>
		<td nowrap id="tdID"><message:message code="issueshortName" /></td>
		 <td id="tdID">
			<input type="text" style="width: 180px" autocomplete="off" size="25"  readonly="readonly"
			maxlength="6"  value="<%=dbpContractIssuesVb.getIssueShortName()%>"  id="txtIssueShortName"  name="issueShortName" class=" x-form-text x-form-field">
		</td>
		
		<td nowrap id="tdID"><message:message code="issueName" /></td>
		 <td id="tdID">
			<input type="text" style="width: 180px;text-transform: uppercase;" autocomplete="off" size="25" readonly="readonly"
			maxlength="2" value="<%=dbpContractIssuesVb.getIssueName()%>" id="txtIssueName"  name="issueName" class=" x-form-text x-form-field">
		</td>
	</tr> 
	<tr>
		<td nowrap id="tdID"><message:message code="issueType" /></td>
		<td nowrap id="tdID">
	       <select disabled="true" class='chosen-select' name="issueType" id="lstIssueType" style="width:188px;" >
	       		<option  name="issueType" value="-1"><message:message code="select" /></option>
	     	  <% for (Ctr = 0; Ctr < issueTypeAC.size(); Ctr++){
	    	   vObjAlphaTab = (AlphaSubTabVb) issueTypeAC.get(Ctr);
				
				if (dbpContractIssuesVb.getIssueType().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
				<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}else{%>
				<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}}%>  
			</select>
		</td>
		<td nowrap id="tdID"><message:message code="issueCategory" /></td>
		<td nowrap id="tdID">
	       <select class='chosen-select'  disabled="disabled"  name="issueCategory" id="lstIssueCategory" style="width:188px;" >
	       <option name="issueCategory" value="-1"><message:message code="select" /></option>
	       <% for (Ctr = 0; Ctr < issueCategoryAC.size(); Ctr++){
	    	   vObjAlphaTab = (AlphaSubTabVb) issueCategoryAC.get(Ctr);
				
				if (dbpContractIssuesVb.getIssueCategory().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
				<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}else{%>
				<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}}%>  
				</select>
		</td>
	</tr>   
	<tr>
		<td nowrap id="tdID"><message:message code="issueDate" /></td>
		 <td id="tdID">
			<input type="text" style="width: 180px" autocomplete="off" size="25"  readonly="readonly"
			maxlength="6"  value="<%=dbpContractIssuesVb.getIssueDate()%>"  id="txtIssueDate" name="issueDate" class=" x-form-text x-form-field">
		</td>
		
		<td nowrap id="tdID"><message:message code="issueMaturityDate" /></td>
		 <td id="tdID">
			<input type="text" style="width: 180px;text-transform: uppercase;" autocomplete="off" size="25" readonly="readonly"
			maxlength="2" value="<%=dbpContractIssuesVb.getIssueMaturityDate()%>" id="txtIssueMaturityDate" name="issueMaturityDate" class=" x-form-text x-form-field">
		</td>
	</tr>     
	<tr>
		<td nowrap id="tdID"><message:message code="issueCode" /></td>
		 <td id="tdID">
			<input type="text" style="width: 180px" autocomplete="off" size="25"  readonly="readonly"
			maxlength="6"  value="<%=dbpContractIssuesVb.getIssuerCode()%>"  id="txtIssuerCode" name="issuerCode" class=" x-form-text x-form-field">
		</td>
		<td nowrap id="tdID"><message:message code="quotedUnquoted1" /></td>
		<td nowrap id="tdID">
	       <select class='chosen-select'  disabled="disabled" name="quotedUnquoted" id="lstQuotedUnquoted" style="width:188px;" >
	       <option name="quotedUnquoted" value="-1"><message:message code="select" /></option>
	       <% for (Ctr = 0; Ctr < quotedUnquotedAC.size(); Ctr++){
	    	   vObjAlphaTab = (AlphaSubTabVb) quotedUnquotedAC.get(Ctr);
				
				if (dbpContractIssuesVb.getQuotedUnquoted().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
				<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}else{%>
				<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}}%>  
				</select>
		</td>
	</tr>
	
	<tr>
	<td nowrap id="tdID"><message:message code="couponIndex" /></td>
		<td nowrap id="tdID">
	       <select class='chosen-select'  disabled="disabled" name="couponIndex" id="lstCouponIndex" style="width:188px;" >
	       <option  name="couponIndex" value="-1"><message:message code="select" /></option>
	      <% for (Ctr = 0; Ctr < couponIndexAC.size(); Ctr++){
	    	   vObjAlphaTab = (AlphaSubTabVb) couponIndexAC.get(Ctr);
				
				if (dbpContractIssuesVb.getCouponIndex().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
				<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}else{%>
				<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}}%>  
				</select>
		</td>
	</tr>
	
	<tr>
		<td nowrap id="tdID"><message:message code="couponRate" /></td>
		 <td id="tdID">
			<input type="text" style="width: 180px; text-align: right" autocomplete="off" size="25"  readonly="readonly"
			maxlength="6"  value="<%=dbpContractIssuesVb.getCouponRate()%>"  id="txtCouponRate" name="couponRate" class=" x-form-text x-form-field">
		</td>
		<td nowrap id="tdID"><message:message code="couponFrequency" /></td>
		<td nowrap id="tdID">
	       <select class='chosen-select'  disabled="disabled" name="couponFrequency" id="lstCouponFrequency" style="width:188px;" >
	       <option  name="couponFrequency" value="-1"><message:message code="select" /></option>
	       <% for (Ctr = 0; Ctr < couponFrequencyAC.size(); Ctr++){
	    	   vObjAlphaTab = (AlphaSubTabVb) couponFrequencyAC.get(Ctr);
				
				if (dbpContractIssuesVb.getCouponFrequency().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
				<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}else{%>
				<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}}%>  
				</select>
		</td>
	</tr>
<tr>
		<td nowrap id="tdID"><message:message code="nextCouponDate" /></td>
		 <td id="tdID">
			<input type="text" style="width: 180px" autocomplete="off" size="25"  readonly="readonly"
			maxlength="6"  value="<%=dbpContractIssuesVb.getNextCouponDate()%>"  id="txtNextCouponDate"  name="nextCouponDate" class=" x-form-text x-form-field">
		</td>
		<td nowrap id="tdID"><message:message code="lastCouponDate" /></td>
		<td nowrap id="tdID">
					<input type="text" style="width: 180px" autocomplete="off" size="25"  readonly="readonly"
					maxlength="6"  value="<%=dbpContractIssuesVb.getLastCouponDate()%>"  id="txtNextCouponDate" name="nextCouponDate" class=" x-form-text x-form-field">
		</td>
	</tr>	

<tr>
<td nowrap id="tdID"><message:message code="issuePortfolioType" /></td>
		<td nowrap id="tdID">
	       <select class='chosen-select'  disabled="disabled" name="issuePortfolioType" id="lstIssuePortfolioType" style="width:188px;" >
	       <option  name="issuePortfolioType" value="-1"><message:message code="select" /></option>
	     <% for (Ctr = 0; Ctr < issuePortfolioAC.size(); Ctr++){
	    	   vObjAlphaTab = (AlphaSubTabVb) issuePortfolioAC.get(Ctr);
				
				if (dbpContractIssuesVb.getIssuePortfolioType().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
				<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}else{%>
				<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}}%>  
				</select>
		</td>
		
		<td nowrap id="tdID"><message:message code="IssueGovtNongov" /></td>
		<td nowrap id="tdID">
	       <select class='chosen-select'  disabled="disabled" name="issueGovtNongov" id="lstIssueGovtNongov" style="width:188px;" >
	       <option name="issueGovtNongov" value="-1"><message:message code="select" /></option>
	     <% for (Ctr = 0; Ctr < issueGovtNonGovtAC.size(); Ctr++){
	    	   vObjAlphaTab = (AlphaSubTabVb) issueGovtNonGovtAC.get(Ctr);
				if (dbpContractIssuesVb.getIssueGovtNongov().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
				<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}else{%>
				<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}}%>  
				</select>
		</td>
	</tr>	
<tr>
		<td nowrap id="tdID"><message:message code="issueMarketType" /></td>
		<td nowrap id="tdID">
	       <select class='chosen-select'  disabled="disabled" name="issueMarketType" id="lstIssueMarketType" style="width:188px;" >
	       <option  name="issueMarketType" value="-1"><message:message code="select" /></option>
	      <% for (Ctr = 0; Ctr < issueTypeAC.size(); Ctr++){
	    	   vObjAlphaTab = (AlphaSubTabVb) issueTypeAC.get(Ctr);
				
				if (dbpContractIssuesVb.getIssueMarketType().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
				<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}else{%>
				<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}}%>  
				</select>
		</td>
		
				<td nowrap id="tdID"><message:message code="guarantor" /></td>
		 <td id="tdID">
			<input type="text" style="width: 180px" autocomplete="off" size="25"  readonly="readonly"
			maxlength="6"  value="<%=dbpContractIssuesVb.getGuarantor()%>"  id="txtGuarantor"  name="guarantor" class=" x-form-text x-form-field">
		</td>
	</tr>	

<tr>
<td nowrap id="tdID"><message:message code="accrualBasis" /></td>
		<td nowrap id="tdID">
	       <select class='chosen-select'  disabled="disabled" name=accrualBasis id="lstAccrualBasis" style="width:188px;" >
	       <option name="accrualBasis" value="-1"><message:message code="select" /></option>
	      <% for (Ctr = 0; Ctr < interestBasisAC.size(); Ctr++){
	    	   vObjNumTab = (NumSubTabVb)interestBasisAC.get(Ctr);
				if (dbpContractIssuesVb.getAccrualBasis() == vObjNumTab.getNumSubTab()){%>
				<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
				<%}else{%>
				<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}}%> 
				</select>
		</td>
		
				<td nowrap id="tdID"><message:message code="yieldBasis" /></td>
		 <td id="tdID">
			<input type="text" style="width: 180px; text-align: right" autocomplete="off" size="25"  readonly="readonly"
			maxlength="6"  value="<%=dbpContractIssuesVb.getYieldBasis()%>"  id="txtYieldBasis" disabled="disabled" name="yieldBasis" class=" x-form-text x-form-field">
		</td>
	</tr>	

<tr>
<td nowrap id="tdID"><message:message code="issueAttribute1" /></td>
		<td nowrap id="tdID">
	       <select class='chosen-select'  disabled="disabled"name="issueAttribute1" id="lstIssueAttribute1" style="width:188px;" >
	       <option name="issueAttribute1" value="-1"><message:message code="select" /></option>
	     <% for (Ctr = 0; Ctr < issueAttribute1AC.size(); Ctr++){
	    	   vObjAlphaTab = (AlphaSubTabVb) issueAttribute1AC.get(Ctr);
				
				if (dbpContractIssuesVb.getIssueAttribute1().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
				<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}else{%>
				<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}}%>  
				</select>
		</td>
		
		<td nowrap id="tdID"><message:message code="issueAttribute2" /></td>
		<td nowrap id="tdID">
	       <select class='chosen-select' disabled="disabled" name="issueAttribute2" id="lstIssueAttribute2" style="width:188px;" >
	       <option name="issueAttribute2" value="-1"><message:message code="select" /></option>
	      <% for (Ctr = 0; Ctr < issueAttribute2AC.size(); Ctr++){
	    	   vObjAlphaTab = (AlphaSubTabVb) issueAttribute2AC.get(Ctr);
				
				if (dbpContractIssuesVb.getIssueAttribute2().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
				<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}else{%>
				<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}}%>  
				</select>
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