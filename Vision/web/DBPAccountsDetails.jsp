<%@page import="com.vision.vb.AccountsVb"%>
<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@include file="taglib_includes.jsp" %>
<%@include file="MagnifierFunction.jsp"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
 <%@page import="com.vision.util.Constants"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.wb.MenuWb"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.vb.DBPAccountsVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<script src="js/jquery-ui.js"></script>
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
  	ArrayList<DBPAccountsVb> dbpAccountsList     = null;
  	String strMakerName       = "";
	String strVerifierName    = "";
	NumSubTabVb vObjNumTab   = null;
	DBPAccountsVb dbpAccountsVb = null;
	ExceptionCode exceptionCode = null;
	ArrayList statusArrayC = null;
	ArrayList visionSbuArrayC = null;
	ArrayList interestBasisArrayC = null;
	ArrayList salesAquasitionChannelArrayC = null;
	ArrayList customeTiringArrayC = null;
	ArrayList accrualStatusArrayC = null;
	ArrayList accrualFlagArrayC = null;
	ArrayList accountTypeArrayC = null;
	ArrayList accountIndArrayC = null;
	ArrayList accountAttr1ArrayC = null;
	ArrayList accountAttr2ArrayC = null;
	ArrayList accountAttr3ArrayC = null;
	ArrayList freezeStatusArrayC = null;
	ArrayList sectorCodeArrayC = null;
	ArrayList subSectorCodeArrayC = null;
	ArrayList schemeCodeArrayC = null;
	ArrayList cbOrgCode1ArrayC = null;
	ArrayList cbOrgCode2ArrayC = null;
	ArrayList cbOrgCode3ArrayC = null;		
	ArrayList<AlphaSubTabVb> dbpStatusAC = null;
	AlphaSubTabVb vObjAlphaTab = null;
	DBPAccountsVb accountsVb = null;
	int queryPopupLength = -1;
	if(httpses.getAttribute("DetailsExceptionCode")!=null){
		exceptionCode = (ExceptionCode)httpses.getAttribute("DetailsExceptionCode");
		dbpAccountsVb = (DBPAccountsVb)exceptionCode.getOtherInfo();
		actionType = exceptionCode.getActionType();
		List list = (ArrayList)exceptionCode.getRequest();
		List list1 = (ArrayList)exceptionCode.getResponse();
		if(list1 != null && list1.size()>0)
			accountsVb = (DBPAccountsVb)list1.get(0);
		else
			accountsVb = new DBPAccountsVb();
		if (list != null && list.size()>0){
			statusArrayC = (ArrayList) list.get(0);
			visionSbuArrayC = (ArrayList) list.get(1);
			interestBasisArrayC = (ArrayList) list.get(2);
			salesAquasitionChannelArrayC = (ArrayList) list.get(3);
			customeTiringArrayC = (ArrayList) list.get(4);
			accrualStatusArrayC = (ArrayList) list.get(5);
			accountTypeArrayC = (ArrayList) list.get(6);
			accountIndArrayC = (ArrayList) list.get(7);
			accountAttr1ArrayC = (ArrayList) list.get(8);
			accountAttr2ArrayC = (ArrayList) list.get(9);
			accountAttr3ArrayC = (ArrayList) list.get(10);
			freezeStatusArrayC = (ArrayList) list.get(11);
			sectorCodeArrayC = (ArrayList) list.get(12);
			subSectorCodeArrayC = (ArrayList) list.get(13);
			schemeCodeArrayC = (ArrayList) list.get(14);
			cbOrgCode1ArrayC = (ArrayList) list.get(15);
			cbOrgCode2ArrayC = (ArrayList) list.get(16);
			cbOrgCode3ArrayC = (ArrayList) list.get(17);
			dbpStatusAC = (ArrayList) list.get(18);
			ExceptionCode expCode = (ExceptionCode) list.get(19);
			dbpAccountsList =  (ArrayList)expCode.getResponse();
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
		dbpAccountsVb = (DBPAccountsVb)exceptionCode.getOtherInfo();
		actionType = exceptionCode.getActionType();
		dbpAccountsList = (ArrayList)exceptionCode.getResponse();
	}	
%>
<script>
screenVerificationReqd = '<%=dbpAccountsVb.isVerificationRequired()%>';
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
    td2.align='left';
    td3.align='left';
    td4.align='center';
    td5.align='center';
    td6.align='center';
    td1.innerHTML="<input class=checkbox type=checkbox name='chkDetails" + intIndex + "' id='chkDetails" + intIndex + "' />";
    
    td2.innerHTML= "<input class='x-form-text x-form-field' type='text' name='txtErrorCode"+ intIndex + "' id='txtErrorCode"+ intIndex + "' value='' style='width:95%' readonly='readonly'/>";

    td3.innerHTML= "<input class='x-form-text x-form-field' type='text' name='txtErrorDescription"+ intIndex + "' id='txtErrorDescription"+ intIndex + "' value='' style='width:95%' readonly='readonly'/>";

    td4.innerHTML= "<input class='x-form-text x-form-field' type='text' name='txtOriginalValueDetails"+ intIndex + "' id='txtOriginalValueDetails"+ intIndex + "' value='' style='width:95%; text-transform: uppercase;' size=100 maxlength=10 readonly='readonly'/>";
    
    strInnerHtml = "<select class='chosen-select' style='width:98%' name='lstDbpAccountStatus"+ intIndex + "'  id='lstDbpAccountStatus"+ intIndex + "' onChange=\"fnChangedRecordDeatils('"+ intIndex +"',this);\" size=1 disabled='true'>";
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
$( "#lightcontentSelection" ).draggable({ handle: ".wowwindow-controlbar" });
function highlightOn(i){
	var clickColumn = document.getElementById('txtErrorCode'+i).value;
	if(clickColumn == "074")
		document.getElementById('txtCustomerId').className ="highlightOnHover";
	else
		document.getElementById('txtCustomerId').className =" x-form-text x-form-field";
	if(clickColumn == "032")
		document.getElementById('txtCurrency').className ="highlightOnHover";
	else
		document.getElementById('txtCurrency').className =" x-form-text x-form-field";

	if(clickColumn == "170")
		document.getElementById('txtVisionGl').className ="highlightOnHover";
	else
		document.getElementById('txtVisionGl').className =" x-form-text x-form-field";

	if(clickColumn == "222")
		document.getElementById('txtAccountOfficer').className ="highlightOnHover";
	else
		document.getElementById('txtAccountOfficer').className =" x-form-text x-form-field";

	if(errorCode=='008-IBD'){
		hilightComboClass("lstInterestBasisDr");
	}else{
		unHilightComboClass("lstInterestBasisDr");
	}
	if(errorCode=='008-IBC'){
		hilightComboClass("lstInterestBasisCr");
	}else{
		unHilightComboClass("lstInterestBasisCr");
	}
	if(clickColumn == "155")
		document.getElementById('txtPoolCode').className ="highlightOnHover";
	else
		document.getElementById('txtPoolCode').className =" x-form-text x-form-field";
	if(clickColumn == "253")
		document.getElementById('txtCreditLine').className ="highlightOnHover";
	else
		document.getElementById('txtCreditLine').className =" x-form-text x-form-field";

	if(errorCode=='008-SAC'){
		hilightComboClass("lstSalesAcquisitionChannel");
	}else{
		unHilightComboClass("lstSalesAcquisitionChannel");
	}
	if(clickColumn == "617")
		document.getElementById('txtVisionOuc').className ="highlightOnHover";
	else
		document.getElementById('txtVisionOuc').className =" x-form-text x-form-field";

	if(errorCode=='008-ACT'){
		hilightComboClass("lstAccountType");
	}else{
		unHilightComboClass("lstAccountType");
	}
	if(errorCode=='008-CUT'){
		hilightComboClass("lstCustomerTiering");
	}else{
		unHilightComboClass("lstCustomerTiering");
	}
	if(errorCode=='008-AA1'){
		hilightComboClass("lstAccountAttribute1");
	}else{
		unHilightComboClass("lstAccountAttribute1");
	}
	
	if(errorCode=='008-AA2'){
		hilightComboClass("lstAccountAttribute2");
	}else{
		unHilightComboClass("lstAccountAttribute2");
	}

	if(errorCode=='008-AA3'){
		hilightComboClass("lstAccountAttribute3");
	}else{
		unHilightComboClass("lstAccountAttribute3");
	}
/* 	if(clickColumn == "005_SCH")
		document.getElementById('lstSchemeCode').className ="highlightOnHover";
	else
		document.getElementById('lstSchemeCode').className =" x-form-text x-form-field";
	if(clickColumn == "005_CBOC1")
		document.getElementById('lstCbOrgCode1').className ="highlightOnHover";
	else
		document.getElementById('lstCbOrgCode1').className =" x-form-text x-form-field";
	if(clickColumn == "005_CBOC2")
		document.getElementById('lstCbOrgCode2').className ="highlightOnHover";
	else
		document.getElementById('lstCbOrgCode2').className =" x-form-text x-form-field";
	if(clickColumn == "005_CBOC3")
		document.getElementById('lstCbOrgCode3').className ="highlightOnHover";
	else
		document.getElementById('lstCbOrgCode3').className =" x-form-text x-form-field"; */
	if(clickColumn == "252")
		document.getElementById('txtGlEnrichId').className ="highlightOnHover";
	else
		document.getElementById('txtGlEnrichId').className =" x-form-text x-form-field";

	if(errorCode=='005-MSU'){
		hilightComboClass("lstVisionSbu");
	}else{
		unHilightComboClass("lstVisionSbu");
	}

	
	if(clickColumn == "384")
		document.getElementById('txtOucStartPosition').className ="highlightOnHover";
	else
		document.getElementById('txtOucStartPosition').className =" x-form-text x-form-field";
/* 	if(clickColumn == "005_SECC")
		document.getElementById('lstSectorCode').className ="highlightOnHover";
	else
		document.getElementById('lstSectorCode').className =" x-form-text x-form-field";
	if(clickColumn == "005_SSECC")
		document.getElementById('lstSubSectorCode').className ="highlightOnHover";
	else
		document.getElementById('lstSubSectorCode').className =" x-form-text x-form-field";
	if(clickColumn == "617_COUC")
		document.getElementById('txtCustomerOuc').className ="highlightOnHover";
	else
		document.getElementById('txtCustomerOuc').className =" x-form-text x-form-field"; */
}
function fnValidateDet(operation){
	var flag = false;
	var intCount = document.frmDBPAccountsDetails.htxtoffsetDeatils.value;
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
	  var mydata = $("form#frmDBPAccountsDetails").serialize();
	  var act = "modifyDBPAccounts.html";
		 fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({
	            type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	            url: act,
	            data: mydata,
	            beforeSend: function (){
           		    showProgressBar();
        	  	},complete: function (){
        	  		$('#lightcontentSelection').css('width','95%');
					$('#lightcontentSelection').css('margin','auto');
					$('#lightcontentSelection').css('left','3%');
					var cenH=$('#center').parent().height();
					var tabH=120;
					var dataH=cenH - (tabH);
					$('.slidingDivSelection').css('height',dataH+"px");
					$('.slidingDiv1 > .display1').dataTable( {
				 		"scrollY":dataH+"px",
				 		"scrollCollapse": true,
				 		"paging": false,
				 		"searching": false,
				 		"info": false,
				 		"ordering": false,
				 		"destroy": false
				 	});
				 	var config = {
			          '.chosen-select'           : {},
			          '.chosen-select-deselect'  : {allow_single_deselect:true},
			          '.chosen-select-no-single' : {disable_search_threshold:10},
			          '.chosen-select-no-results': {no_results_text:'Oops, nothing found!'},
			          '.chosen-select-width'     : {width:"95%"}
					}
				    for (var selector in config) {
						$(selector).chosen(config[selector]);
				    }
		          	hideProgressBar();
       	  	  	},
	            success: function(response, textStatus, xhr) {
	               $('#lightcontentSelection').html(response);
	            },
	            error: function(xhr, textStatus, errorThrown) {
	    	 		$('#lightcontentSelection').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound" javaScriptEscape="true" /></p>');
	            }
	        });
}
function disableColumns(){
	var count = document.getElementById("htxtoffsetDeatils").value;
	for(var intidx = 0; intidx<count; intidx++){
        document.getElementById("lstDbpAccountStatus"+intidx).disabled=false
	}
}
function fnCheckAllDeails(){
	var count = document.getElementById("htxtoffsetDeatils").value;
	var varChecked = false;
	if(document.getElementById("chkAllDetails").checked == true) varChecked = true;
	for(var intidx = 0; intidx<count; intidx++){
        document.getElementById("chkDetails"+intidx).checked=varChecked;
	}
}
</script>
<div class="wowwindow-controlbar">
	<div class="close" style="cursor:pointer;margin-top:5px;" onClick="fnClose();"></div>
	<div class="wowwindow-title"><message:message code="dbpAccountDetails" /></div>
 </div>
 <div class="slidingDivSelection" style="display: block;width: 100%;height: 650px;position: 5px;overflow: auto;border-color: #34549A;border:none !important;">
<form method="POST" name="frmDBPAccountsDetails" id="frmDBPAccountsDetails" width="100%">
<input type= "hidden" name="htxtoffsetDeatils" id="htxtoffsetDeatils" value="<%=(dbpAccountsList != null && dbpAccountsList.size()<=0) ? 1: dbpAccountsList.size()%>">
	<input type="hidden" name="txtSelectedErrorCode" id="txtSelectedErrorCode" value=""/>
   <input type="hidden" name="txtChildRecodCount" id="txtChildRecodCount" value="<%=(dbpAccountsList!=null && dbpAccountsList.size()>0?dbpAccountsList.size():1)%>"/>
   
    <table class="display" id="gridtableDetailsID" style="width: 98%; margin-left: 10px; margin-right: 10px;">
           <thead>
               <tr>
            <th  style="width: 5%" class="ui-state-default" nowrap><input class=checkbox type="checkbox" name="chkAllDetails" id="chkAllDetails" onClick="javascript:fnCheckAllDeails()"/></th>
			<th  style="width: 10%" class="ui-state-default" nowrap><message:message code="errorCodes"/>&nbsp;<span style="color:red;">*</span></td></th>
			<th  style="width: 40%" class="ui-state-default" nowrap><message:message code="description"/></th>
			<th  style="width: 15%" class="ui-state-default" nowrap><message:message code="originalValue"/></th>
			<th  style="width: 15%" class="ui-state-default" nowrap><message:message code="status"/></th>
			<th  style="width: 15%" class="ui-state-default" nowrap><message:message code="correctValue"/></th>
               </tr>
           </thead>
		<tbody></tbody>
	</table>
<script>
<%if (actionType.equalsIgnoreCase("Clear") == false && dbpAccountsList.size() > 0 ){%>
	<%int intidx = 0;
	for(DBPAccountsVb dbpAccountsTempVb : dbpAccountsList){%>
		addControls1(<%=intidx%>, true);
         document.getElementById("txtErrorCode"+<%=intidx%>).value="<%=dbpAccountsTempVb.getErrorCode()%>";
         document.getElementById("txtErrorDescription"+<%=intidx%>).value="<%=dbpAccountsTempVb.getErrorDescription()%>";
         document.getElementById("lstDbpAccountStatus"+<%=intidx%>).value="<%=dbpAccountsTempVb.getDbpStatus()%>";
         document.getElementById("txtOriginalValueDetails"+<%=intidx%>).value="<%=dbpAccountsTempVb.getOriginalvalue()%>";
         document.getElementById("txtCorrectValueDetails"+<%=intidx%>).value="<%=dbpAccountsTempVb.getCorrectvalue()%>";
         <%if(dbpAccountsTempVb.isChecked()){%>
         	document.getElementById("chkDetails"+<%=intidx%>).checked=true;
         	highlightOn(<%=intidx%>);
    		document.getElementById('txtSelectedErrorCode').value = document.getElementById('txtErrorCode'+<%=intidx%>).value;
    		var count = document.getElementById("txtChildRecodCount").value;
    		for(var idx = 0; idx<count;idx++){
    			document.getElementById('tr'+idx).className = "highlightOnOut";
    			if(idx % 2==0)
    				document.getElementById('tr'+idx).className  = 'row1';
    		    else
    		    	document.getElementById('tr'+idx).className  = 'row2';			
    		}
         <%}%>
	<%intidx++;
	}
}else {%>
	createControls1(1);
<%}%>
</script>
<table border="0"  id="tableID"  width="99%;!important;" cellpadding="0" cellspacing="1">
	<tr>
		<td colspan="6" id="tdID"><hr id="hrcol"></td>
	</tr>
	<tr>
		<td id="tdID" nowrap><message:message code="status" /></td>
		<td id="tdID">
				<select disabled="true" class="chosen-select"  name="accountStatus" id="lstAccountStatus" style="width:258px;">
				<option name="accountStatus" value="-1"><message:message code="select" /></option>
				<% for (Ctr = 0; Ctr < statusArrayC.size(); Ctr++){
					vObjNumTab = (NumSubTabVb) statusArrayC.get(Ctr);
					if (accountsVb.getAccountStatus()== vObjNumTab.getNumSubTab()){%>
						<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
					<%}else{%>
						<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
					<%}}%>
				</select>
		</td>
		<tr>
		<td id="tdID"><message:message code="statusDate" /></td>
		  <td id="tdID">
			<input class=" x-form-text x-form-field" type="text"  autocomplete="off" style="width: 250px;" value="<%=accountsVb.getAccountStatusDate()%>"
			 name="accountStatusDate" id="txtAccountStatusDate" maxlength=10 readonly="readonly">
		</td>
	    <td id="tdID"><message:message code="openDate" /></td>
		  <td id="tdID">
			<input class=" x-form-text x-form-field" type="text"  autocomplete="off" style="width: 250px;" value="<%=accountsVb.getAccountOpenDate()%>"
			 name="accountOpenDate" id="txtAccountOpenDate" maxlength=10  readonly="readonly">
		</td>
	</tr>
	<tr>
		<td id="tdID"><message:message code="country" />&nbsp;<span style="color:red;">*</span></td>
		 <td id="tdID">
			<input type="text" style="width: 250px;text-transform: uppercase" autocomplete="off" size="25" 
			maxlength="2" value="<%=accountsVb.getCountry()%>" id="txtCountry" name="country" class=" x-form-text x-form-field"  readonly="readonly">
		</td>
		<td id="tdID"><message:message code="leBook" />&nbsp;<span style="color:red;">*</span></td>
		 <td id="tdID">
			<input type="text" style="width: 250px;text-transform: uppercase" autocomplete="off" size="25" 
			maxlength="2" value="<%=accountsVb.getLeBook()%>" id="txtLeBook" name="leBook" class=" x-form-text x-form-field"  readonly="readonly">
		</td>
	</tr>
	<tr>
		<td id="tdID"><message:message code="accountNo" />&nbsp;<span style="color:red;">*</span></td>
		 <td id="tdID">
			<input type="text" style="width: 250px;text-transform: uppercase" autocomplete="off" 
			maxlength="20" value="<%=accountsVb.getAccountNo()%>" id="txtAccountNo" name="accountNo" class=" x-form-text x-form-field" readonly="readonly">
		</td>
		<td id="tdID"><message:message code="name" /></td>
		 <td id="tdID">
			<input type="text" style="width: 250px;" autocomplete="off" size="25" 
			maxlength="45" value="<%=accountsVb.getAccountName()%>" id="txtAccountName" name="accountName" class=" x-form-text x-form-field" readonly="readonly">
		</td>
	</tr>
	<tr>
		<td id="tdID"><message:message code="accountType" /></td>
		 <td id="tdID">
				<select disabled="true" class="chosen-select"  name="accountType" id="lstAccountType" style="width:258px;">
				<option name="accountType" value="-1"><message:message code="select" /></option>
				<% for (Ctr = 0; Ctr < accountTypeArrayC.size(); Ctr++){
					vObjAlphaTab = (AlphaSubTabVb) accountTypeArrayC.get(Ctr);
					if (accountsVb.getAccountType().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
						<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
					<%}else{%>
						<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
					<%}}%>
				</select>
		</td>
		<td id="tdID"><message:message code="accountIndicator" /></td>
		 <td id="tdID">
				<select disabled="true" class="chosen-select"  name="accountIndicator" id="lstAccountIndicator" style="width:258px;">
				<option name="accountIndicator" value="-1"><message:message code="select" /></option>
				<% for (Ctr = 0; Ctr < accountIndArrayC.size(); Ctr++){
					vObjAlphaTab = (AlphaSubTabVb) accountIndArrayC.get(Ctr);
					if (accountsVb.getAccountIndicator().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
						<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
					<%}else{%>
						<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
					<%}}%>
				</select>
		</td>
	</tr>
	<tr>
		<td id="tdID"><message:message code="freezeStatus" /></td>
		 <td id="tdID">
			<select disabled="true" class="chosen-select"  name="freezeStatus" id="lstFreezeStatus" style="width:258px;">
			<option name="freezeStatus" value="-1"><message:message code="select" /></option>
			<% for (Ctr = 0; Ctr < freezeStatusArrayC.size(); Ctr++){
				vObjAlphaTab = (AlphaSubTabVb) freezeStatusArrayC.get(Ctr);
				if (accountsVb.getFreezeStatus().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
					<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}else{%>
					<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}}%>
			</select>
		</td>
	</tr>
	<tr>
		<td id="tdID"><message:message code="accountOfficer" /></td>
		 <td id="tdID">
			<input type="text" style="width: 250px;" 
			autocomplete="off" maxlength="15" size="20" class=" x-form-text x-form-field" value="<%=accountsVb.getAccountOfficer()%>" id="txtAccountOfficer" name="accountOfficer" readonly="readonly">
		</td>
		<td id="tdID"><message:message code="name" /></td>
		 <td id="tdID">
			<input type="text" style="width: 250px;text-transform: uppercase;" autocomplete="off" size="25" 
			maxlength="45" value="<%=accountsVb.getAccountOfficerName()%>" id="txtAccountOfficerName" name="accountOfficerName" class=" x-form-text x-form-field" readonly="readonly">
		</td>
	</tr>
	<tr>	
		<td id="tdID"><message:message code="customerId" /></td>
		<td id="tdID">
			<input type="text" maxlength="14" style="width: 250px;" 
			autocomplete="off" size="20" class=" x-form-text x-form-field" value="<%=accountsVb.getCustomerId()%>" name="customerId" id="txtCustomerId" readonly="readonly">
		</td>
		<td id="tdID"><message:message code="name" /></td>
		 <td id="tdID">
			<input type="text" style="width: 250px;text-transform: uppercase" autocomplete="off" size="25" 
			maxlength="80" value="<%=accountsVb.getCustomerName()%>" id="txtCustomerName" name="customerName" class=" x-form-text x-form-field" readonly="readonly">
		</td>
	</tr>
	<tr>	
		<td id="tdID"><message:message code="visionOUC" /></td>
		 <td id="tdID">
			<input type="text" style="width: 250px;text-transform: uppercase" autocomplete="off" size="25" 
			maxlength="10" value="<%=accountsVb.getVisionOuc()%>" id="txtVisionOuc" name="visionOuc" class=" x-form-text x-form-field" readonly="readonly">
		</td>
		<td id="tdID"><message:message code="visionSBU" /></td>
		<td id="tdID">
			<select disabled="true" class="chosen-select"  name="visionSbu" id="lstVisionSbu" style="width:258px;">
			<option name="visionSbu" value="-1"><message:message code="select" /></option>
			<% for (Ctr = 0; Ctr < visionSbuArrayC.size(); Ctr++){
				vObjAlphaTab = (AlphaSubTabVb) visionSbuArrayC.get(Ctr);
				if (accountsVb.getVisionSbu().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
					<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}else{%>
					<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}}%>
			</select>
		</td>
	</tr>
	<tr>
	<td id="tdID"><message:message code="visionGL" /></td>
		<td id="tdID">
			<input type="text" onkeypress="fnEnterAlphaNumber(event, this);" maxlength="12" style="width: 250px;" 
			autocomplete="off" size="20" class=" x-form-text x-form-field" value="<%=accountsVb.getVisionGl()%>" name="visionGlDr" id="txtVisionGl" readonly="readonly">
		</td>
	</tr>
	<tr>	
		<td id="tdID"><message:message code="glEnrichId" /></td>
		 <td id="tdID">
			<input type="text" onkeypress="fnEnterAlphaNumber(event, this);" maxlength="4" style="width: 250px;" autocomplete="off" size="20" 
			class=" x-form-text x-form-field" value="<%=accountsVb.getGlEnrichId()%>" name="glEnrichId" id="txtGlEnrichId" readonly="readonly">
		</td>
		<td id="tdID"><message:message code="currency" /></td>
		<td id="tdID">
			<input type="text" onkeypress="fnEnterAlphaNumber(event, this);" maxlength="10" style="width: 250px;" autocomplete="off" size="20" 
			class=" x-form-text x-form-field" value="<%=accountsVb.getCurrency()%>" name="currency" id="txtCurrency" readonly="readonly">
		</td>
	<tr>
		<td id="tdID"><message:message code="poolCode" /></td>
		 <td id="tdID">
			<input type="text" style="width: 250px;text-transform: uppercase" autocomplete="off" size="25" 
			maxlength="45" value="<%=accountsVb.getPoolCode()%>" id="txtPoolCode" name="poolCode" class=" x-form-text x-form-field" readonly="readonly">
		</td>
		<td id="tdID"><message:message code="genericOfficeAccount" /></td>
		<td id="tdID">
			  <select disabled="true" class="chosen-select" style="width:258px;" id="lstGenericOfficeAccount" name="genericOfficeAccount">
				<option value="-1" name="genericOfficeAccount"><message:message code="select" /></option>
				<option <% if("Y".equalsIgnoreCase(accountsVb.getGenericOfficeAccount())){%> selected<% }%> value="Y">Yes</option>
	         	<option <% if("N".equalsIgnoreCase(accountsVb.getGenericOfficeAccount())){ %> selected <% }%> value="N">No</option>
			</select>
		</td>
	</tr>
	<tr>	
		<td id="tdID"><message:message code="oucstartPosition"/></td>
		 <td id="tdID">
			<input type="text" style="width: 250px;text-transform: uppercase" autocomplete="off" size="25" 
			maxlength="2" value="<%=accountsVb.getOucStartPosition()%>" id="txtOucStartPosition" name="oucStartPosition" class=" x-form-text x-form-field" readonly="readonly">
		</td>
		<td id="tdID"><message:message code="oucNumOfChar"/></td>
		 <td id="tdID">
			<input type="text" style="width: 250px;text-transform: uppercase" autocomplete="off" size="25" 
			maxlength="2" value="<%=accountsVb.getOucNumOfChar()%>" id="txtOucNumOfChar" name="oucNumOfChar" class=" x-form-text x-form-field" readonly="readonly">
		</td>	
	</tr>
	<tr>
		<td colspan="6" id="tdID"><hr id="hrcol"></td>
	</tr>	
	<tr>
		<td colspan="4" id="tdID"><h1 style="font-size:12px"><message:message code="interestbasis"/></h1></td>
	</tr>	
	<tr>	
		<td id="tdID"><message:message code="debit"/></td>
		<td id="tdID">
				<select disabled="true" class="chosen-select"  name="interestBasisDr" id="lstInterestBasisDr" style="width:258px;">
				<option name="interestBasisDr" value="-1"><message:message code="select" /></option>
				<% for (Ctr = 0; Ctr < interestBasisArrayC.size(); Ctr++){
					vObjNumTab = (NumSubTabVb) interestBasisArrayC.get(Ctr);
					if (accountsVb.getInterestBasisDr() !=0 && accountsVb.getInterestBasisDr()== vObjNumTab.getNumSubTab()){%>
						<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
					<%}else{%>
						<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
					<%}}%>
				</select>
		</td>
		<td id="tdID"><message:message code="credit"/></td>
		<td id="tdID">
				<select disabled="true" class="chosen-select"  name="interestBasisCr" id="lstInterestBasisCr" style="width:258px;">
				<option name="interestBasisCr" value="-1"><message:message code="select" /></option>
				<% for (Ctr = 0; Ctr < interestBasisArrayC.size(); Ctr++){
					vObjNumTab = (NumSubTabVb) interestBasisArrayC.get(Ctr);
					if (accountsVb.getInterestBasisCr()== vObjNumTab.getNumSubTab()){%>
						<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
					<%}else{%>
						<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
					<%}}%>
				</select>
		</td>
	</tr>
	<tr>
		<td colspan="4" id="tdID"><h1 style="font-size:12px"><message:message code="interestRate"/></h1></td>
	</tr>	
	<tr>	
		<td id="tdID"><message:message code="debit"/></td>
		<td id="tdID">
			  <input type="text" style="width: 250px;text-align:right;uppercase" autocomplete="off" size="25" 
			  maxlength="12" value="<%=accountsVb.getInterestBasisDr()%>" id="txtInterestRateDr" name="interestRateDr" class=" x-form-text x-form-field" readonly="readonly">
		</td>
		<td id="tdID"><message:message code="credit"/></td>
		<td id="tdID">
			  <input type="text" style="width: 250px;text-align:right;text-transform: uppercase" autocomplete="off" size="25" 
			  maxlength="12" value="<%=accountsVb.getInterestBasisCr()%>" id="txtInterestRateCr" name="interestRateCr" class=" x-form-text x-form-field" readonly="readonly">
		</td>
	</tr>
	<tr>
		<td colspan="6" id="tdID"><hr id="hrcol"></td>
	</tr>
	<tr>
		<td colspan="4" id="tdID"><h1 style="font-size:12px"><message:message code="accrual"/></h1></td>
	</tr>	
	<tr>	
		<td id="tdID"><message:message code="status"/></td>
		<td id="tdID">
				<select disabled="true" class="chosen-select"  name="accrualStatus" id="lstAccrualStatus" style="width:258px;">
				<option name="accrualStatus" value="-1"><message:message code="select" /></option>
				<% for (Ctr = 0; Ctr < accrualStatusArrayC.size(); Ctr++){
					vObjNumTab = (NumSubTabVb) accrualStatusArrayC.get(Ctr);
					if (accountsVb.getAccrualStatus()== vObjNumTab.getNumSubTab()){%>
						<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
					<%}else{%>
						<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
					<%}}%>
				</select>
		</td>
		<td id="tdID"><message:message code="flag"/></td>
		<td id="tdID">
				<select disabled="true" class="chosen-select"  name="accountAccrualFlag" id="lstAccountAccrualFlag" style="width:258px;">
					<option name="accountAccrualFlag" value="-1"><message:message code="select" /></option>
					<option <% if("O".equalsIgnoreCase(accountsVb.getAccountAccrualFlag())){%> selected<% }%> value="O">Open</option>
		         	<option <% if("C".equalsIgnoreCase(accountsVb.getAccountAccrualFlag())){ %> selected <% }%> value="C">Copy</option>
				</select>
		</td>
	</tr>
	<tr>	
		<td id="tdID"><message:message code="statusDate"/></td>
		<td id="tdID">
			<input class=" x-form-text x-form-field" type="text"  autocomplete="off" style="width: 250px;" value="<%=accountsVb.getAccrualStatusDate()%>"
			 name="accrualStatusDate" id="txtAccrualStatusDate" maxlength=10 readonly="readonly">
		</td>
		<td id="tdID"><message:message code="limitDate"/></td>
		<td id="tdID">
			<input class=" x-form-text x-form-field" type="text"  autocomplete="off" style="width: 250px;" value="<%=accountsVb.getAccountAccrualLimitDate()%>"
			 name="accountAccrualLimitDate" id="txtAccountAccrualLimitDate" maxlength=10 readonly="readonly">
		</td>
	</tr>
	<tr>
		<td colspan="6" id="tdID"><hr id="hrcol"></td>
	</tr>
	<tr>	
		<td id="tdID"><message:message code="creditLine"/></td>
		<td id="tdID">
			<input type="text" style="width: 250px;text-transform: uppercase" autocomplete="off" size="25" 
			maxlength="10" value="<%=accountsVb.getCreditLine()%>" id="txtCreditLine" name="creditLine" class=" x-form-text x-form-field" readonly="readonly">
		</td>
		<td id="tdID"><message:message code="internalACID"/></td>
		<td id="tdID">
			<input class=" x-form-text x-form-field" type="text"  autocomplete="off" style="width: 250px;" value="<%=accountsVb.getInternalAcid()%>"
			 name="internalAcid" id="txtInternalAcid" maxlength=10 readonly="readonly"/>			
		</td>
	</tr>
	<tr>	
		<td id="tdID"><message:message code="marketingCompaign"/></td>
		<td id="tdID">
			<input type="text" style="width: 250px;text-transform: uppercase" autocomplete="off" size="25" 
			maxlength="20" value="<%=accountsVb.getMarketingCampaign()%>" id="txtMarketingCampaign" name="marketingCampaign" class=" x-form-text x-form-field" readonly="readonly">
		</td>
		<td id="tdID"><message:message code="salesAcquisitionChannel"/></td>
		<td id="tdID">
			<select disabled="true" class="chosen-select"  name="salesAcquisitionChannel" id="lstSalesAcquisitionChannel" style="width:258px;">
			<option name="salesAcquisitionChannel" value="-1"><message:message code="select" /></option>
			<% for (Ctr = 0; Ctr < salesAquasitionChannelArrayC.size(); Ctr++){
				vObjAlphaTab = (AlphaSubTabVb) salesAquasitionChannelArrayC.get(Ctr);
				if (accountsVb.getVisionSbu().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
					<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}else{%>
					<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}}%>
			</select>
		</td>
	</tr>
	<tr>	
		<td id="tdID"><message:message code="crossSaleReferId"/></td>
		<td id="tdID">
			<input type="text" style="width: 250px;text-transform: uppercase" autocomplete="off" size="25" 
			maxlength="20" value="<%=accountsVb.getCrosssaleReferId()%>" id="txtCrosssaleReferId" name="crosssaleReferId" class=" x-form-text x-form-field" readonly="readonly">
		</td>
		<td id="tdID"><message:message code="customerTiering"/></td>
		<td id="tdID">
			<select disabled="true" class="chosen-select"  name="customerTiering" id="lstCustomerTiering" style="width:258px;">
			<option name="customerTiering" value="-1"><message:message code="select" /></option>
			<% for (Ctr = 0; Ctr < customeTiringArrayC.size(); Ctr++){
				vObjAlphaTab = (AlphaSubTabVb) customeTiringArrayC.get(Ctr);
				if (accountsVb.getCustomerTiering().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
					<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}else{%>
					<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}}%>
			</select>
		</td>
	</tr>
	<tr>
		<td colspan="6" id="tdID"><hr id="hrcol"></td>
	</tr>
	<tr>	
		<td id="tdID"><message:message code="attribute1"/></td>
		<td id="tdID">
			<select disabled="true" class="chosen-select"  name="accountAttribute1" id="lstAccountAttribute1" style="width:258px;">
			<option name="accountAttribute1" value="-1"><message:message code="select" /></option>
			<% for (Ctr = 0; Ctr < accountAttr1ArrayC.size(); Ctr++){
				vObjAlphaTab = (AlphaSubTabVb) accountAttr1ArrayC.get(Ctr);
				if (accountsVb.getAccountAttribute1().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
					<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}else{%>
					<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}}%>
			</select>
		</td>
		<td id="tdID"><message:message code="attribute2"/></td>
		<td id="tdID">
			<select disabled="true" class="chosen-select"  name="accountAttribute2" id="lstAccountAttribute2" style="width:258px;">
			<option name="accountAttribute2" value="-1"><message:message code="select" /></option>
			<% for (Ctr = 0; Ctr < accountAttr2ArrayC.size(); Ctr++){
				vObjAlphaTab = (AlphaSubTabVb) accountAttr2ArrayC.get(Ctr);
				if (accountsVb.getAccountAttribute2().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
					<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}else{%>
					<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}}%>
			</select>
		</td>
	</tr>
	<tr>	
		<td id="tdID"><message:message code="attribute3"/></td>
		<td id="tdID">
			<select disabled="true" class="chosen-select"  name="accountAttribute3" id="lstAccountAttribute3" style="width:258px;">
			<option name="accountAttribute3" value="-1"><message:message code="select" /></option>
			<% for (Ctr = 0; Ctr < accountAttr3ArrayC.size(); Ctr++){
				vObjAlphaTab = (AlphaSubTabVb) accountAttr3ArrayC.get(Ctr);
				if (accountsVb.getAccountAttribute3().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
					<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}else{%>
					<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}}%>
			</select>
		</td>
	</tr>
	<tr><td id="tdID"/></tr>
	<tr><td id="tdID"/></tr>
</table>
<% if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length() > 0){
	if("F".equalsIgnoreCase(strSeverity)){%>
		<script>
			actionType = '<%=dbpAccountsVb.getPreviousActionType()%>';
			showAlert("<message:message code='error' javaScriptEscape='true' />", "<%=strResult%>", "error", '');
		</script>	
<%}else if("S".equalsIgnoreCase(strSeverity)){%>
		<script>
			showAlert("<message:message code='success' javaScriptEscape='true' />", "<%=strResult%>", '', '');
		</script>
<%}}%>
</form>
</div>
<%if(("S".equalsIgnoreCase(strSeverity) && !"Modify".equalsIgnoreCase(actionType)) || ("F".equalsIgnoreCase(strSeverity) && "Modify".equalsIgnoreCase(actionType))){%>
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
