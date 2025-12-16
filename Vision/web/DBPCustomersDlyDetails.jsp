<%@page import="com.vision.vb.AccountsVb"%>
<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@include file="taglib_includes.jsp" %>
<%@include file="MagnifierFunction.jsp"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
 <%@page import="com.vision.util.Constants"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.wb.MenuWb"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.vb.DBPCustomersDlyVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<%	/* JSP Variables Initialisation */
	String strCategory        = "";
  	String actionType         = "Clear";
  	String strResult          = "";
  	String strSeverity        = "S";
  	int Ctr                   = 0;
  	int Ctr2                  = 0;
  	int pageSize = 20;
  	HttpSession httpses       = request.getSession();
  	ArrayList<DBPCustomersDlyVb> dbpCustomersDlyList     = null;
  	String strMakerName       = "";
	String strVerifierName    = "";
	NumSubTabVb vObjNumTab   = null;
	DBPCustomersDlyVb dbpCustomersDlyVb = null;
	ExceptionCode exceptionCode = null;
	ArrayList statusArrayC = null;
	ArrayList visionSbuAC = null;
	ArrayList cbOrgCodeAC = null;
	ArrayList cbEcoActCodeAC = null;
	ArrayList customerIdTypeAC = null;
	ArrayList customerSexAC = null;
	ArrayList creditClassificationAC = null;
	ArrayList externalRiskRatingAC = null;
	ArrayList obligorRiskRatingAC = null;
	ArrayList relatedPartyAC = null;
	ArrayList salesAcquisitionChannelAC = null;
	ArrayList customerTiringAC = null;
	ArrayList customerIndicatorAC = null;
	ArrayList commCityAC = null;
	ArrayList commStateAC = null;		
	ArrayList<AlphaSubTabVb> dbpStatusAC = null;
	AlphaSubTabVb vObjAlphaTab = null;
	int queryPopupLength = -1;
	if(httpses.getAttribute("DetailsExceptionCode")!=null){
		exceptionCode = (ExceptionCode)httpses.getAttribute("DetailsExceptionCode");
		dbpCustomersDlyVb = (DBPCustomersDlyVb)exceptionCode.getOtherInfo();
		actionType = exceptionCode.getActionType();
		List list = (ArrayList)exceptionCode.getRequest();
		List list1 = (ArrayList)exceptionCode.getResponse();
		if(list1 != null && list1.size()>0)
			dbpCustomersDlyVb = (DBPCustomersDlyVb)list1.get(0);
		else
			dbpCustomersDlyVb = new DBPCustomersDlyVb();
		if (list != null && list.size()>0){
			statusArrayC = (ArrayList) list.get(0);
			visionSbuAC = (ArrayList) list.get(1);
			cbOrgCodeAC = (ArrayList) list.get(2);
			cbEcoActCodeAC = (ArrayList) list.get(3);
			customerIdTypeAC = (ArrayList) list.get(4);
			customerSexAC = (ArrayList) list.get(5);
			creditClassificationAC = (ArrayList) list.get(6);
			externalRiskRatingAC = (ArrayList) list.get(7);
			obligorRiskRatingAC = (ArrayList) list.get(8);
			relatedPartyAC = (ArrayList) list.get(9);
			customerTiringAC = (ArrayList) list.get(10);
			salesAcquisitionChannelAC = (ArrayList) list.get(11);
			customerIndicatorAC = (ArrayList) list.get(12);
			commCityAC = (ArrayList) list.get(13);
			commStateAC = (ArrayList) list.get(14);
			dbpStatusAC = (ArrayList) list.get(15);
			ExceptionCode expCode = (ExceptionCode) list.get(16);
			dbpCustomersDlyList =  (ArrayList)expCode.getResponse();
		}		
	}
	if(request.getAttribute("ExceptionCode")!=null){
		exceptionCode = (ExceptionCode)request.getAttribute("ExceptionCode");
		strResult = exceptionCode.getErrorMsg();
		strResult = strResult.replace("'", "");
		strResult = strResult.replace('"', ' ');
		strResult = strResult.replaceAll("  ", "");
		strResult = strResult.trim();
		if(exceptionCode.getErrorCode() == 1){
			strSeverity = "S";
		}else{
			strSeverity = "F";
			if(strResult.indexOf("]; ORA-")>0)
				strResult = strResult.substring(0, strResult.indexOf("]; ORA-"));
		}
		dbpCustomersDlyVb = (DBPCustomersDlyVb)exceptionCode.getOtherInfo();
		actionType = exceptionCode.getActionType();
		dbpCustomersDlyList = (ArrayList)exceptionCode.getResponse();
	}	
%>
<script src="js/jquery-ui.js"></script>
<script>
$( "#lightcontentSelection" ).draggable({ handle: ".wowwindow-controlbar" });
screenVerificationReqd = '<%=dbpCustomersDlyVb.isVerificationRequired()%>';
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
    var td5 = document.createElement('td');
    var td6 = document.createElement('td');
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
    td5.align='center';
    td6.align='center';
    td1.innerHTML="<input class=checkbox type=checkbox name='chkDetails" + intIndex + "' id='chkDetails" + intIndex + "' />";
    
    td2.innerHTML= "<input class='x-form-text x-form-field' type='text' name='txtErrorCode"+ intIndex + "' id='txtErrorCode"+ intIndex + "' value='' style='width:95%' readonly='readonly'/>";

    td3.innerHTML= "<input class='x-form-text x-form-field' type='text' name='txtErrorDescription"+ intIndex + "' id='txtErrorDescription"+ intIndex + "' value='' style='width:95%' readonly='readonly'/>";
    
    td4.innerHTML= "<input class='x-form-text x-form-field' type='text' name='txtOriginalValueDetails"+ intIndex + "' id='txtOriginalValueDetails"+ intIndex + "' value='' style='width:95%; text-transform: uppercase;' size=100 maxlength=10 readonly='readonly'/>";
    
    strInnerHtml = "<select class='chosen-select' style='width:98%' name='lstDbpCustomersStatus"+ intIndex + "'  id='lstDbpCustomersStatus"+ intIndex + "' onChange=\"fnChangedRecordDeatils('"+ intIndex +"',this);\" size=1 disabled='true'>";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code='select' /></option>";
    <% for (int intidx = 0; intidx < dbpStatusAC.size(); intidx++){%>
    	<%AlphaSubTabVb alphaSubTabVb = (AlphaSubTabVb) dbpStatusAC.get(intidx);%>
	    	strInnerHtml = strInnerHtml + "<option value = '<%=alphaSubTabVb.getAlphaSubTab()%>' ><%=alphaSubTabVb.getDescription()%></option>";
     <%}%>
    strInnerHtml = strInnerHtml + " </select>";
    td5.innerHTML= strInnerHtml;

    td6.innerHTML= "<input class='x-form-text x-form-field' type='text' name='txtCorrectValueDetails"+ intIndex + "' id='txtCorrectValueDetails"+ intIndex + "' value='' style='width:95%; text-transform: uppercase' size=100 maxlength=20 onkeyup='return fnEnterAlphaNumber(event, this);' onkeypress='return fnEnterAlphaNumber(event, this);' onBlur='fnEnterAlphaNumber(event, this);fnChangedRecordDeatils("+ intIndex +");'>";
    
    e1.appendChild(td1);
	e1.appendChild(td2);
	e1.appendChild(td3);
	e1.appendChild(td4);
	e1.appendChild(td5);
	e1.appendChild(td6);
	tableObj.getElementsByTagName('tbody')[0].appendChild(e1);
 }
function fnClose(){
	document.getElementById('lightcontentSelection').style.display='none';
	document.getElementById('fadecontentreview').style.display='none';
	$('#commonOverlay').remove();
}
function highlightOn(i){
	var varErrorCode = document.getElementById('txtErrorCode'+i).value;
	if(varErrorCode=='003-DOM'){   //CB_Domicile    
		document.getElementById('txtCbDomicile').className = "highlightOnHover";
	}else{
		document.getElementById('txtCbDomicile').className = " x-form-text x-form-field";
	}
	if(varErrorCode=='003-NAT'){//CB_Nationality
		document.getElementById('txtCbNationality').className = "highlightOnHover";
	}else{
		document.getElementById('txtCbNationality').className = " x-form-text x-form-field";
	}
	if(varErrorCode=='003-RES'){//CB_Residence
		document.getElementById('txtCbResidence').className = "highlightOnHover";
	}else{
		document.getElementById('txtCbResidence').className = " x-form-text x-form-field";
	}
	if(varErrorCode=='005-CCL'){//Credit_Classification
		hilightComboClass("lstCreditClassification");
	}else{
		unHilightComboClass("lstCreditClassification");
	}
	if(varErrorCode=='005-CIT'){//Customer_ID_Type
		hilightComboClass("lstCustomerIdType");
	}else{
		unHilightComboClass("lstCustomerIdType");
	}
	if(varErrorCode=='005-CTR'){//Customer_Tiering
		hilightComboClass("lstCustomerTiering");
	}else{
		unHilightComboClass("lstCustomerTiering");
	}
	if(varErrorCode=='005-EAC'){//CB_Economic_Act_Code
		hilightComboClass("lstCbEconomicActCode");
	}else{
		unHilightComboClass("lstCbEconomicActCode");
	}
	if(varErrorCode=='005-ERR'){//External_Risk_Rating
		hilightComboClass("lstExternalRiskRating");
	}else{
		unHilightComboClass("lstExternalRiskRating");
	}
	if(varErrorCode=='005-ORC'){//CB_Org_Code
		hilightComboClass("lstCbOrgCode");
	}else{
		unHilightComboClass("lstCbOrgCode");
	}
	if(varErrorCode=='005-ORR'){//Obligor_Risk_Rating
		hilightComboClass("lstObligorRiskRating");
	}else{
		unHilightComboClass("lstObligorRiskRating");
	}
	if(varErrorCode=='005-RPT'){//Related_Party
		hilightComboClass("lstRelatedParty");
	}else{
		unHilightComboClass("lstRelatedParty");
	}
	if(varErrorCode=='005-SAC'){//Sales_Acquisition_Channel
		hilightComboClass("lstSalesAcquisitionChannel");
	}else{
		unHilightComboClass("lstSalesAcquisitionChannel");
	}
	if(varErrorCode=='074-PAR'){//Parent_CID
		document.getElementById('txtParentCid').className = "highlightOnHover";
	}else{
		document.getElementById('txtParentCid').className = " x-form-text x-form-field";
	}
	if(varErrorCode=='074-PRIM'){//Primary_CID
		document.getElementById('txtPrimaryCid').className = "highlightOnHover";
	}else{
		document.getElementById('txtPrimaryCid').className = " x-form-text x-form-field";
	}
	if(varErrorCode=='074-ULT'){//Ultimate_Parent
		document.getElementById('txtUltimateParent').className = "highlightOnHover";
	}else{
		document.getElementById('txtUltimateParent').className = " x-form-text x-form-field";
	}
	if(varErrorCode=='223'){//Account_Officer
		document.getElementById('txtAccountOfficer').className = "highlightOnHover";
	}else{
		document.getElementById('txtAccountOfficer').className = " x-form-text x-form-field";
	}
	if(varErrorCode=='005-MSU'){//Account_Officer
		hilightComboClass("lstVisionSbu");
	}else{
		unHilightComboClass("lstVisionSbu");
	}
	if(varErrorCode=='249-ATT1'){//Customer_Attribute_1
		document.getElementById('txtCustomerAttribute1').className = "highlightOnHover";
	}else{
		document.getElementById('txtCustomerAttribute1').className = " x-form-text x-form-field";
	}
	if(varErrorCode=='249-ATT2'){//Customer_Attribute_2
		document.getElementById('txtCustomerAttribute2').className = "highlightOnHover";
	}else{
		document.getElementById('txtCustomerAttribute2').className = " x-form-text x-form-field";
	}
	if(varErrorCode=='249-ATT3'){//Customer_Attribute_3
		document.getElementById('txtCustomerAttribute3').className = "highlightOnHover";
	}else{
		document.getElementById('txtCustomerAttribute3').className = " x-form-text x-form-field";
	}
	if(varErrorCode=='249-GLOB'){//Global_Customer_ID
		document.getElementById('txtGlobalCustomerId').className = "highlightOnHover";
	}else{
		document.getElementById('txtGlobalCustomerId').className = " x-form-text x-form-field";
	}
	if(varErrorCode=='249-H1'){//Customer_Hierarchy_1
		document.getElementById('txtCustomerHierarchy1').className = "highlightOnHover";
	}else{
		document.getElementById('txtCustomerHierarchy1').className = " x-form-text x-form-field";
	}
	if(varErrorCode=='249-H2'){//Customer_Hierarchy_2
		document.getElementById('txtCustomerHierarchy2').className = "highlightOnHover";
	}else{
		document.getElementById('txtCustomerHierarchy2').className = " x-form-text x-form-field";
	}
	if(varErrorCode=='249-H3'){//Customer_Hierarchy_3
		document.getElementById('txtCustomerHierarchy3').className = "highlightOnHover";
	}else{
		document.getElementById('txtCustomerHierarchy3').className = " x-form-text x-form-field";
	}
	if(varErrorCode=='250'){   //naics codes
		document.getElementById('txtNaicsCode').className = "highlightOnHover";
	}else{
		document.getElementById('txtNaicsCode').className = " x-form-text x-form-field";
	}
	if(varErrorCode=='628'){ //vision ouc
		document.getElementById('txtVisionOuc').className = "highlightOnHover";
	}else{
		document.getElementById('txtVisionOuc').className = " x-form-text x-form-field";
	}	
}
function fnValidateDet(operation){
	var flag = false;
	var intCount = document.frmDBPCustomersDlyDetails.htxtoffsetDetails.value;
	for (intidx=0 ; intidx < intCount ; intidx++){
		if(document.getElementById("chkDetails"+intidx).checked){
			flag = true;
			if(!stringHasValue(document.getElementById('txtCorrectValueDetails'+intidx).value)){
				showAlert("<message:message code='correctValue' javaScriptEscape='true' />", "<message:message code='alertPleaseEnterCorrectValue' javaScriptEscape='true' />", 'error', 'txtCorrectValueDetails'+intidx);
				return false;
			}			
		}
	}
	if(flag == false){
		showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertatleastonerow' javaScriptEscape='true' />", 'error', '');		
		return false;
	}
	return true;
}
function fnValidateSelection(){
	if(fnValidateDet('Modify')){
		fnSubmitForm();
	}
	
}
function fnSubmitForm(){
	document.getElementById('lightcontentSelection').style.display='block';
	//document.getElementById('fadecontentSelection').style.display='block';		
	 if(ajx_req1){
		  	ajx_req1.abort();
	   	}
	 	disableColumns();
	  var mydata = $("form#frmDBPCustomersDlyDetails").serialize();
	  var act = "modifyDBPCustomersDly.html";
		 $('.slidingDiv1').html('<img class="ajax-loader" src="images/loading.png"/>');
		 fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({
	            type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	            url: act,
	            data: mydata,
	            success: function(response, textStatus, xhr) {
	               $('#lightcontentSelection').html(response);
	            },
	            error: function(xhr, textStatus, errorThrown) {
	    	 		$('#lightcontentSelection').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound" javaScriptEscape="true" /></p>');
	            }
	        });
}
function disableColumns(){
	var count = document.getElementById("htxtoffsetDetails").value;
	for(var intidx = 0; intidx<count; intidx++){
        document.getElementById("lstDbpCustomersStatus"+intidx).disabled=false
	}
}
function fnCheckAllDeails(){
	var count = document.getElementById("htxtoffsetDetails").value;
	var varChecked = false;
	if(document.getElementById("chkAllDetails").checked == true) varChecked = true;
	for(var intidx = 0; intidx<count; intidx++){
        document.getElementById("chkDetails"+intidx).checked=varChecked;
	}
}
</script>
<div class="wowwindow-controlbar">
	<div class="close" style="cursor:pointer;margin-top:5px;" onClick="fnClose();"></div>
	<div class="wowwindow-title"><message:message code="dbpCustomersDlyDetails" /></div>
 </div>
 <div class="slidingDivSelection" style="display: block;width: 100%;height: 650px;position: 5px;overflow: auto;border-color: #34549A;border:none !important;">
<form method="POST" name="frmDBPCustomersDlyDetails" id="frmDBPCustomersDlyDetails" width="100%">
<input type= "hidden" name="htxtoffsetDetails" id="htxtoffsetDetails" value="<%=(dbpCustomersDlyList != null && dbpCustomersDlyList.size()<=0) ? 1: dbpCustomersDlyList.size()%>">
	<input type="hidden" name="txtSelectedErrorCode" id="txtSelectedErrorCode" value=""/>
   <input type="hidden" name="txtChildRecodCount" id="txtChildRecodCount" value="<%=(dbpCustomersDlyList!=null && dbpCustomersDlyList.size()>0?dbpCustomersDlyList.size():1)%>"/>
   
    <table class="display" id="gridtableDetailsID" style="width: 98%; margin-left: 10px; margin-right: 10px;">
           <thead>
               <tr>
            <th  style="width: 5%" class="ui-state-default" nowrap><input class=checkbox type="checkbox" name="chkAllDetails" id="chkAllDetails" onClick="javascript:fnCheckAllDeails()"/></th>
			<th  style="width: 15%" class="ui-state-default" nowrap><message:message code="errorCodes"/>&nbsp;<span style="color:red;">*</span></th>
			<th  style="width: 35%" class="ui-state-default" nowrap><message:message code="description"/></th>
			<th  style="width: 15%" class="ui-state-default" nowrap><message:message code="originalValue"/></th>
			<th  style="width: 15%" class="ui-state-default" nowrap><message:message code="status"/></th>
			<th  style="width: 15%" class="ui-state-default" nowrap><message:message code="correctValue"/></th>
               </tr>
           </thead>
		<tbody></tbody>
	</table>
<script>
<%if (actionType.equalsIgnoreCase("Clear") == false && dbpCustomersDlyList.size() > 0 ){%>
	<%int intidx = 0;
	for(DBPCustomersDlyVb dbpCustomersDlyTempVb : dbpCustomersDlyList){%>
		addControls1(<%=intidx%>, true);
         document.getElementById("txtErrorCode"+<%=intidx%>).value="<%=dbpCustomersDlyTempVb.getErrorCode()%>";
         document.getElementById("txtErrorDescription"+<%=intidx%>).value="<%=dbpCustomersDlyTempVb.getErrorDescription()%>";
         document.getElementById("lstDbpCustomersStatus"+<%=intidx%>).value="<%=dbpCustomersDlyTempVb.getDbpStatus()%>";
         document.getElementById("txtOriginalValueDetails"+<%=intidx%>).value="<%=dbpCustomersDlyTempVb.getOriginalvalue()%>";
         document.getElementById("txtCorrectValueDetails"+<%=intidx%>).value="<%=dbpCustomersDlyTempVb.getCorrectvalue()%>";
         <%if(dbpCustomersDlyTempVb.isChecked()){%>
	      	document.getElementById("chkDetails"+<%=intidx%>).checked=true;
	      	highlightOn(<%=intidx%>);
	 		document.getElementById('txtSelectedErrorCode').value = document.getElementById('txtErrorCode'+<%=intidx%>).value;
	 		var count = document.getElementById("txtChildRecodCount").value;
	 		/* for(var idx = 0; idx<count;idx++){
	 			document.getElementById('tr'+idx).className = "highlightOnOut";
	 			if(idx % 2==0)
	 				document.getElementById('tr'+idx).className  = 'row1';
	 		    else
	 		    	document.getElementById('tr'+idx).className  = 'row2';			
	 		} */
<%}%>
	<%intidx++;
	}
}else {%>
	createControls1(1);
<%}%>
</script>
<table border="0"  id="tableID"  width="99%;!important;" cellpadding="0" cellspacing="1" style="padding-bottom:10px !important;">
	<tr>
	<td id="tdID" nowrap><message:message code="status" /></td>
		<td id="tdID">
				<select disabled="true" name="customerStatus" id="lstCustomerStatus" style="width:258px;"class='chosen-select'>
				<option  value="-1"><message:message code="select" /></option>
				<% for (Ctr = 0; Ctr < statusArrayC.size(); Ctr++){
					vObjNumTab = (NumSubTabVb) statusArrayC.get(Ctr);
					if (dbpCustomersDlyVb.getCustomerStatus()== vObjNumTab.getNumSubTab()){%>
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
			<input type="text" style="width: 250px;text-transform: uppercase" autocomplete="off" size="25" 
			onblur="fnEnterOnlyAlpha(event, this);" onkeyup="return fnEnterOnlyAlpha(event,this);" onkeypress="return fnEnterOnlyAlpha(event,this);" 
			maxlength="2" value="<%=dbpCustomersDlyVb.getCountry()%>" id="txtCountry" name="country" class=" x-form-text x-form-field" readonly="readonly">
		</td>
		<td nowrap id="tdID"><message:message code="leBook" />&nbsp;<span style="color:red;">*</span></td>
		 <td id="tdID">
			<input type="text" style="width: 250px;text-transform: uppercase" autocomplete="off" size="25" 
			onblur="blockNonNumbers(this, event, false, false);" onKeypress="return blockNonNumbers(this, event, false, false);"
			maxlength="2" value="<%=dbpCustomersDlyVb.getLeBook()%>" id="txtLeBook" name="leBook" class=" x-form-text x-form-field" readonly="readonly">
		</td>
	</tr>
	<tr>
		<td nowrap id="tdID"><message:message code="customerId" />&nbsp;<span style="color:red;">*</span></td>
		 <td id="tdID">
			<input type="text" style="width: 250px;text-transform: uppercase" autocomplete="off" 
			size="25" onblur="fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
			maxlength="14" value="<%=dbpCustomersDlyVb.getCustomerId()%>" id="txtCustomerId" name="customerId" class=" x-form-text x-form-field" readonly="readonly">
		</td>
		<td nowrap id="tdID"><message:message code="customerName" /></td>
		 <td id="tdID">
			<input type="text" style="width: 250px" autocomplete="off" 
			size="25" maxlength="80" value="<%=dbpCustomersDlyVb.getCustomerName()%>" id="txtCustomerName" name="customerName" class=" x-form-text x-form-field" readonly="readonly">
		</td>
	</tr>
	<tr>
		<td nowrap id="tdID"><message:message code="customerAccronym" /></td>
		 <td id="tdID">
			<input type="text" style="width: 250px" autocomplete="off" 
			size="25" maxlength="25" value="<%=dbpCustomersDlyVb.getCustomerAcronym()%>" id="txtCustomerAcronym" name="customerAcronym" class=" x-form-text x-form-field" readonly="readonly">
		</td>
		<td nowrap id="tdID"><message:message code="openDate" /></td>
		  <td id="tdID">
			<input class=" x-form-text x-form-field" type="text"  autocomplete="off" style="width: 250px;" value="<%=dbpCustomersDlyVb.getCustomerOpenDate()%>"
			 name="customerOpenDate" id="txtCustomerOpenDate" maxlength=10 readonly="readonly">
		</td>
	</tr>
	<tr>	
		<td nowrap id="tdID"><message:message code="visionOUC" /></td>
		 <td id="tdID">
			<input type="text" style="width: 250px;text-transform: uppercase" autocomplete="off" size="25" 
			onblur="fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
			maxlength="20" value="<%=dbpCustomersDlyVb.getVisionOuc()%>" id="txtVisionOuc" name="visionOuc" class=" x-form-text x-form-field" readonly="readonly">
		</td>
		<td nowrap id="tdID"><message:message code="visionSBU" /></td>
		<td id="tdID">
			<select disabled="true" name="visionSbu" id="lstVisionSbu" style="width:258px;" class='chosen-select'>
			<option value="-1"><message:message code="select" /></option>
			<% for (Ctr = 0; Ctr < visionSbuAC.size(); Ctr++){
				vObjAlphaTab = (AlphaSubTabVb) visionSbuAC.get(Ctr);
				if (dbpCustomersDlyVb.getVisionSbu().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
					<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}else{%>
					<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}}%>
			</select>
		</td>
	</tr>
	 <tr>
		<td nowrap id="tdID"><message:message code="accountOfficer" /></td>
		 <td id="tdID">
			<input type="text" style="width: 250px;text-transform: uppercase" autocomplete="off" 
			size="25" onblur="fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
			maxlength="15" value="<%=dbpCustomersDlyVb.getAccountOfficer()%>" id="txtAccountOfficer" name="accountOfficer" class=" x-form-text x-form-field" readonly="readonly">
		</td>
	</tr>
	<tr>
		<td colspan="6" id="tdID"><hr id="hrcol"></td>
	</tr>
	<tr>
	<td nowrap id="tdID"><message:message code="customerIdType"/></td>
		<td id="tdID">
			<select disabled="true" name="customerIdType" id="lstCustomerIdType" style="width:258px;" class='chosen-select'>
			<option value="-1"><message:message code="select" /></option>
			<% for (Ctr = 0; Ctr < customerIdTypeAC.size(); Ctr++){
				vObjAlphaTab = (AlphaSubTabVb) customerIdTypeAC.get(Ctr);
				if (dbpCustomersDlyVb.getCustomerIdType().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
					<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}else{%>
					<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}}%>
			</select>
		</td>
		<td nowrap id="tdID"><message:message code="idDetails" /></td>
		 <td id="tdID">
			<input type="text" style="width: 250px" autocomplete="off" 
			size="25" maxlength="20" value="<%=dbpCustomersDlyVb.getIdDetails()%>" id="txtIdDetails" name="idDetails" class=" x-form-text x-form-field" readonly="readonly">
		</td>
	</tr>
	<tr>
	<td nowrap id="tdID"><message:message code="customerSex"/></td>
		<td id="tdID">
			<select disabled="true" name="customerSex" id="lstCustomerSex" style="width:258px;"class='chosen-select'>
			<option value="-1"><message:message code="select" /></option>
			<% for (Ctr = 0; Ctr < customerSexAC.size(); Ctr++){
				vObjAlphaTab = (AlphaSubTabVb) customerSexAC.get(Ctr);
				if (dbpCustomersDlyVb.getCustomerSex().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
					<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}else{%>
					<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}}%>
			</select>
	</td>
	<td nowrap id="tdID"><message:message code="naicsCode" /></td>
		 <td id="tdID">
			<input type="text" style="width: 250px; text-align:right;" autocomplete="off" 
			size="25" onblur="blockNonNumbers(this, event, false, false);" onKeypress="return blockNonNumbers(this, event, false, false);"
			maxlength="6" value="<%=dbpCustomersDlyVb.getNaicsCode()%>" id="txtNaicsCode" name="naicsCode" class=" x-form-text x-form-field" readonly="readonly">
	</td>
	</tr>
	<tr>
	<td nowrap id="tdID"><message:message code="cbOrgCode"/></td>
		<td id="tdID">
			<select disabled="true" name="cbOrgCode" id="lstCbOrgCode" style="width:258px;" class='chosen-select'>
			<option value="-1"><message:message code="select" /></option>
			<% for (Ctr = 0; Ctr < cbOrgCodeAC.size(); Ctr++){
				vObjAlphaTab = (AlphaSubTabVb) cbOrgCodeAC.get(Ctr);
				if (dbpCustomersDlyVb.getCbOrgCode().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
					<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}else{%>
					<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}}%>
			</select>
	</td>
	<td nowrap id="tdID"><message:message code="cbEconomicActCode"/></td>
		<td id="tdID">
			<select disabled="true" name="cbEconomicActCode" id="lstCbEconomicActCode" style="width:258px;" class='chosen-select'>
			<option value="-1"><message:message code="select" /></option>
			<% for (Ctr = 0; Ctr < cbEcoActCodeAC.size(); Ctr++){
				vObjAlphaTab = (AlphaSubTabVb) cbEcoActCodeAC.get(Ctr);
				if (dbpCustomersDlyVb.getCbEconomicActCode().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
					<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}else{%>
					<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}}%>
			</select>
	</td>
	</tr>
	<tr>
		<td nowrap id="tdID"><message:message code="cbDomicile" /></td>
		 <td id="tdID">
			<input type="text" style="width: 250px;text-transform: uppercase" autocomplete="off" 
			size="25" onblur="fnEnterOnlyAlpha(event, this);" onkeyup="return fnEnterOnlyAlpha(event,this);" onkeypress="return fnEnterOnlyAlpha(event,this);" 
			maxlength="2" value="<%=dbpCustomersDlyVb.getCbDomicile()%>" id="txtCbDomicile" name="cbDomicile" class=" x-form-text x-form-field" readonly="readonly">
		</td>
		<td nowrap id="tdID"><message:message code="cbNationality" /></td>
		 <td id="tdID">
			<input type="text" style="width: 250px;text-transform: uppercase" autocomplete="off" 
			size="25" onblur="fnEnterOnlyAlpha(event, this);" onkeyup="return fnEnterOnlyAlpha(event,this);" onkeypress="return fnEnterOnlyAlpha(event,this);" 
			maxlength="2" value="<%=dbpCustomersDlyVb.getCbNationality()%>" id="txtCbNationality" name="cbNationality" class=" x-form-text x-form-field" readonly="readonly">
		</td>
	</tr>
	<tr>
		<td nowrap id="tdID"><message:message code="cbResidence" /></td>
		 <td id="tdID">
			<input type="text" style="width: 250px;text-transform: uppercase" autocomplete="off" 
			size="25" onblur="fnEnterOnlyAlpha(event, this);" onkeyup="return fnEnterOnlyAlpha(event,this);" onkeypress="return fnEnterOnlyAlpha(event,this);" 
			maxlength="2" value="<%=dbpCustomersDlyVb.getCbResidence()%>" id="txtCbResidence" name="cbResidence" class=" x-form-text x-form-field" readonly="readonly">
		</td>
	</tr>
	<tr>
		<td colspan="6" id="tdID"><hr id="hrcol"></td>
	</tr>
	<tr>
		<td id="tdID" nowrap><message:message code="majorPartyIndicator"/></td>
			<td id="tdID"> 
		       	<input type="radio" onClick="checkBoxDisableNo(this);" onChange="checkBoxDisableNo(this)" name="cbMajorPartyIndicator" id="txtCbMajorPartyIndicator_yes" <%if("y".equalsIgnoreCase(dbpCustomersDlyVb.getCbMajorPartyIndicator())){ %>checked="checked" value="Y"<%}%>>
		        <label for="txtCbMajorPartyIndicator_yes"><span></span><message:message code="yes"/></label>
		       	<input type="radio" onClick="checkBoxDisableYes(this);" onChange="checkBoxDisableYes(this)" name="cbMajorPartyIndicator" id="txtCbMajorPartyIndicator_no" <%if(!"y".equalsIgnoreCase(dbpCustomersDlyVb.getCbMajorPartyIndicator())){ %>checked="checked" value="N"<%}%>>
		        <label for="txtCbMajorPartyIndicator_no"><span></span><message:message code="no"/></label>
		</td>
		<td nowrap id="tdID"><message:message code="relatedParty"/></td>
		<td id="tdID">
			<select disabled="true" name="relatedParty" id="lstRelatedParty" style="width:258px;" class='chosen-select'>
			<option  value="-1"><message:message code="select" /></option>
			<% for (Ctr = 0; Ctr < relatedPartyAC.size(); Ctr++){
				vObjAlphaTab = (AlphaSubTabVb) relatedPartyAC.get(Ctr);
				if (dbpCustomersDlyVb.getRelatedParty().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
					<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}else{%>
					<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}}%>
			</select>
	</td>
	</tr>
	<tr>
	<td nowrap id="tdID"><message:message code="customerIndicator"/></td>
		<td id="tdID">
			<select disabled="true" name="customerIndicator" id="lstCustomerIndicator" style="width:258px;" class='chosen-select'>
			<option value="-1"><message:message code="select" /></option>
			<% for (Ctr = 0; Ctr < customerIndicatorAC.size(); Ctr++){
				vObjAlphaTab = (AlphaSubTabVb) customerIndicatorAC.get(Ctr);
				if (dbpCustomersDlyVb.getCustomerIndicator().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
					<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}else{%>
					<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}}%>
			</select>
	</td>
	<td nowrap id="tdID"><message:message code="noOfAccounts" /></td>
		 <td id="tdID">
			<input type="text" style="width: 250px;text-align: right;" autocomplete="off" 
			onblur="blockNonNumbers(this, event, false, false);" onkeypress="return blockNonNumbers(this, event, false, false);"
			size="25" maxlength="4" value="<%=dbpCustomersDlyVb.getNumOfAccounts()%>" id="txtNumOfAccounts" name="numOfAccounts" class=" x-form-text x-form-field" readonly="readonly">
		</td>
	</tr>
	<tr>
	<td nowrap id="tdID"><message:message code="globalCustomerId" /></td>
		 <td id="tdID">
			<input type="text" style="width: 250px;text-transform: uppercase" autocomplete="off" 
			onblur="fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);"
			size="25" maxlength="18" value="<%=dbpCustomersDlyVb.getGlobalCustomerId()%>" id="txtGlobalCustomerId" name="globalCustomerId" class=" x-form-text x-form-field" readonly="readonly">
		</td>
		<td nowrap id="tdID"><message:message code="primaryCid" /></td>
		 <td id="tdID">
			<input type="text" style="width: 250px;text-transform: uppercase" autocomplete="off" 
			size="25" onblur="fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
			maxlength="14" value="<%=dbpCustomersDlyVb.getPrimaryCid()%>" id="txtPrimaryCid" name="primaryCid" class=" x-form-text x-form-field" readonly="readonly">
		</td>
	</tr>
	<tr>
		<td nowrap id="tdID"><message:message code="parentCid" /></td>
		 <td id="tdID">
			<input type="text" style="width: 250px;text-transform: uppercase" autocomplete="off" 
			size="25" onblur="fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
			maxlength="14" value="<%=dbpCustomersDlyVb.getParentCid()%>" id="txtParentCid" name="parentCid" class=" x-form-text x-form-field" readonly="readonly">
		</td>
		<td nowrap id="tdID"><message:message code="ultimateParent" /></td>
		 <td id="tdID">
			<input type="text" style="width: 250px;text-transform: uppercase" autocomplete="off" 
			size="25" onblur="fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
			maxlength="14" value="<%=dbpCustomersDlyVb.getUltimateParent()%>" id="txtUltimateParent" name="ultimateParent" class=" x-form-text x-form-field" readonly="readonly">
		</td>
	</tr>
	<tr>
		<td nowrap id="tdID"><message:message code="customerHierarchy1" /></td>
		 <td id="tdID">
			<input type="text" style="width: 250px;text-transform: uppercase" autocomplete="off" 
			size="25" onblur="fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
			maxlength="11" value="<%=dbpCustomersDlyVb.getCustomerHierarchy1()%>" id="txtCustomerHierarchy1" name="customerHierarchy1" class=" x-form-text x-form-field" readonly="readonly">
		</td>
		<td nowrap id="tdID"><message:message code="customerHierarchy2" /></td>
		 <td id="tdID">
			<input type="text" style="width: 250px;text-transform: uppercase" autocomplete="off" 
			size="25" onblur="fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
			maxlength="11" value="<%=dbpCustomersDlyVb.getCustomerHierarchy2()%>" id="txtCustomerHierarchy2" name="customerHierarchy2" class=" x-form-text x-form-field" readonly="readonly">
		</td>
	</tr>
	<tr>
		<td nowrap id="tdID"><message:message code="customerHierarchy3" /></td>
		 <td id="tdID">
			<input type="text" style="width: 250px;text-transform: uppercase" autocomplete="off" 
			size="25" onblur="fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
			maxlength="11" value="<%=dbpCustomersDlyVb.getCustomerHierarchy3()%>" id="txtCustomerHierarchy3" name="customerHierarchy3" class=" x-form-text x-form-field" readonly="readonly">
		</td>
		<td nowrap id="tdID"><message:message code="customerAttribute1" /></td>
		 <td id="tdID">
			<input type="text" style="width: 250px;text-transform: uppercase" autocomplete="off" 
			size="25" onblur="fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
			maxlength="11" value="<%=dbpCustomersDlyVb.getCustomerAttribute1()%>" id="txtCustomerAttribute1" name="customerAttribute1" class=" x-form-text x-form-field" readonly="readonly">
		</td>
	</tr>
	<tr>
		<td nowrap id="tdID"><message:message code="customerAttribute2" /></td>
		 <td id="tdID">
			<input type="text" style="width: 250px;text-transform: uppercase" autocomplete="off" 
			size="25" onblur="fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
			maxlength="11" value="<%=dbpCustomersDlyVb.getCustomerAttribute2()%>" id="txtCustomerAttribute2" name="customerAttribute2" class=" x-form-text x-form-field" readonly="readonly">
		</td>
		<td nowrap id="tdID"><message:message code="customerAttribute3" /></td>
		 <td id="tdID">
			<input type="text" style="width: 250px;text-transform: uppercase" autocomplete="off" 
			size="25" onblur="fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);" 
			maxlength="11" value="<%=dbpCustomersDlyVb.getCustomerAttribute3()%>" id="txtCustomerAttribute3" name="customerAttribute3" class=" x-form-text x-form-field" readonly="readonly">
		</td>
	</tr>
	<tr>
	<tr>
		<td nowrap id="tdID"><message:message code="creditClassification"/></td>
		<td id="tdID">
			<select disabled="true" name="creditClassification" id="lstCreditClassification" style="width:258px;"class='chosen-select'>
			<option value="-1"><message:message code="select" /></option>
			<% for (Ctr = 0; Ctr < creditClassificationAC.size(); Ctr++){
				vObjAlphaTab = (AlphaSubTabVb) creditClassificationAC.get(Ctr);
				if (dbpCustomersDlyVb.getCreditClassification().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
					<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}else{%>
					<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}}%>
			</select>
		</td>
		<td nowrap id="tdID"><message:message code="externalRiskRating"/></td>
		<td id="tdID">
			<select disabled="true" name="externalRiskRating" id="lstExternalRiskRating" style="width:258px;" class='chosen-select'>
			<option  value="-1"><message:message code="select" /></option>
			<% for (Ctr = 0; Ctr < externalRiskRatingAC.size(); Ctr++){
				vObjAlphaTab = (AlphaSubTabVb) externalRiskRatingAC.get(Ctr);
				if (dbpCustomersDlyVb.getExternalRiskRating().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
					<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}else{%>
					<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}}%>
			</select>
		</td>
	</tr>
	<tr>
		<td nowrap id="tdID"><message:message code="obligorRiskRating"/></td>
		<td id="tdID">
			<select disabled="true" name="obligorRiskRating" id="lstObligorRiskRating" style="width:258px;"class='chosen-select'>
			<option value="-1"><message:message code="select" /></option>
			<% for (Ctr = 0; Ctr < obligorRiskRatingAC.size(); Ctr++){
				vObjAlphaTab = (AlphaSubTabVb) obligorRiskRatingAC.get(Ctr);
				if (dbpCustomersDlyVb.getObligorRiskRating().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
					<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}else{%>
					<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}}%>
			</select>
		</td>
		<td nowrap id="tdID"><message:message code="customerTiering"/></td>
		<td id="tdID">
			<select disabled="true" name="customerTiering" id="lstCustomerTiering" style="width:258px;" class='chosen-select'>
			<option  value="-1"><message:message code="select" /></option>
			<% for (Ctr = 0; Ctr < customerTiringAC.size(); Ctr++){
				vObjAlphaTab = (AlphaSubTabVb) customerTiringAC.get(Ctr);
				if (dbpCustomersDlyVb.getCustomerTiering().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
					<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}else{%>
					<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}}%>
			</select>
		</td>
	</tr>
	<tr>
		<td nowrap id="tdID"><message:message code="crossSaleReferralId" /></td>
		 <td id="tdID">
			<input type="text" style="width: 250px" autocomplete="off" 
			size="25" maxlength="20" value="<%=dbpCustomersDlyVb.getCrosssaleReferId()%>" id="txtCrossSaleReferralId" name="crosssaleReferId" class=" x-form-text x-form-field" readonly="readonly">
		</td>
		<td nowrap id="tdID"><message:message code="salesAcquisitionChannel"/></td>
		<td id="tdID">
			<select disabled="true" name="salesAcquisitionChannel" id="lstSalesAcquisitionChannel" style="width:258px;" class='chosen-select'>
			<option  value="-1"><message:message code="select" /></option>
			<% for (Ctr = 0; Ctr < salesAcquisitionChannelAC.size(); Ctr++){
				vObjAlphaTab = (AlphaSubTabVb) salesAcquisitionChannelAC.get(Ctr);
				if (dbpCustomersDlyVb.getSalesAcquisitionChannel().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
					<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}else{%>
					<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}}%>
			</select>
		</td>
	</tr>
	<tr>
		<td nowrap id="tdID"><message:message code="marketingCampaign" /></td>
		 <td id="tdID">
			<input type="text" style="width: 250px" autocomplete="off" 
			size="25" maxlength="20" value="<%=dbpCustomersDlyVb.getMarketingCampaign()%>" id="txtMarketingCampaign" name="marketingCampaign" class=" x-form-text x-form-field" readonly="readonly">
		</td>
	</tr>
	<tr>
		<td colspan="6" id="tdID"><hr id="hrcol"></td>
	</tr>
	<tr>
		<td nowrap id="tdID"><message:message code="commAddress1" /></td>
		 <td id="tdID">
			<input type="text" style="width: 250px" autocomplete="off" 
			size="25" maxlength="45" value="<%=dbpCustomersDlyVb.getCommAddress1()%>" id="txtCommAddress1" name="commAddress1" class=" x-form-text x-form-field" readonly="readonly">
		</td>
		<td nowrap id="tdID"><message:message code="commAddress2" /></td>
		 <td id="tdID">
			<input type="text" style="width: 250px" autocomplete="off" 
			size="25" maxlength="45" value="<%=dbpCustomersDlyVb.getCommAddress2()%>" id="txtCommAddress2" name="commAddress2" class=" x-form-text x-form-field" readonly="readonly">
		</td>
	</tr>
	<tr>
		<td nowrap id="tdID"><message:message code="commCity"/></td>
		<td id="tdID">
			<select disabled="true" name="commCity" id="lstCommCity" style="width:258px;" class='chosen-select'>
			<option value="-1"><message:message code="select" /></option>
			<% for (Ctr = 0; Ctr < commCityAC.size(); Ctr++){
				vObjAlphaTab = (AlphaSubTabVb) commCityAC.get(Ctr);
				if (dbpCustomersDlyVb.getCommCity().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
					<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}else{%>
					<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}}%>
			</select>
		</td>
		<td nowrap id="tdID"><message:message code="commState"/></td>
		<td id="tdID">
			<select disabled="true" name="commState" id="lstCommState" style="width:258px;" class='chosen-select'>
			<option value="-1"><message:message code="select" /></option>
			<% for (Ctr = 0; Ctr < commStateAC.size(); Ctr++){
				vObjAlphaTab = (AlphaSubTabVb) commStateAC.get(Ctr);
				if (dbpCustomersDlyVb.getCommState().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
					<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}else{%>
					<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}}%>
			</select>
		</td>
	</tr>
	<tr>
		<td nowrap id="tdID"><message:message code="commPinCode" /></td>
		 <td id="tdID">
			<input type="text" style="width: 250px" autocomplete="off"
			size="25" maxlength="6" value="<%=dbpCustomersDlyVb.getCommPinCode()%>" id="txtCommPinCode" name="commPinCode" class=" x-form-text x-form-field" readonly="readonly">
		</td>
		<td nowrap id="tdID"><message:message code="phoneNumber" /></td>
		 <td id="tdID">
			<input type="text" style="width: 250px;text-transform: uppercase;" autocomplete="off" 
			size="25" maxlength="15" value="<%=dbpCustomersDlyVb.getPhoneNumber()%>" id="txtPhoneNumber" name="phoneNumber" class=" x-form-text x-form-field" readonly="readonly">
		</td>
	</tr>
</table>
<% if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length() > 0){
	if("F".equalsIgnoreCase(strSeverity)){%>
		<script>
			actionType = '<%=dbpCustomersDlyVb.getPreviousActionType()%>';
			showAlert("<message:message code='error' javaScriptEscape='true' />", "<%=strResult%>", "error", '');
		</script>	
<%}else if("S".equalsIgnoreCase(strSeverity)){%>
		<script>
			showAlert("<message:message code='success' javaScriptEscape='true' />", "<%=strResult%>", '', '');
		</script>
<%}}%>
</form>
</div>
<%if(("S".equalsIgnoreCase(strSeverity) && !"Modify".equalsIgnoreCase(actionType)) || ("F".equalsIgnoreCase(strSeverity))){%>
	<div style="background-color:#e3f1f8;">
		<table border="0" width="200" align="center">
		  <tr>
		    <td id="tdApproverec" width="70">
		      <div align="center" id="imgSave" >
		      	<a href="#" style="width: 35px" class="button save" id="buttonSave" title="<message:message code="save" />" onclick="fnValidateSelection()"><message:message code="save" /></a>
		      </div>
		    </td>
		    <td style="width:10%"></td>
		    <td width="70" id="tdRejectrec" > 
		      <div align="center" id="imgClose" >
		       <a href="#" style="width: 35px" class="button reject" title="<message:message code="close" />" onclick="fnClose()"><message:message code="close" /></a>
		      </div>
		    </td>
		</tr>
		</table>
	</div>
	<%}else{ %>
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
	<%} %>
