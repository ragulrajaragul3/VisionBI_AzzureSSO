<%@page import="com.vision.vb.AccountsVb"%>
<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@include file="taglib_includes.jsp" %>
<%@include file="MagnifierFunction.jsp"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
 <%@page import="com.vision.util.Constants"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.wb.MenuWb"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.vb.DBPHeadCountVb"%>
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
  	ArrayList<DBPHeadCountVb> dbpHeadCountList     = null;
  	String strMakerName       = "";
	String strVerifierName    = "";
	NumSubTabVb vObjNumTab   = null;
	DBPHeadCountVb dbpHeadCountVb = null;
	ExceptionCode exceptionCode = null;
	ArrayList statusArrayC = null;
	ArrayList headCountTypeAC = null;
	ArrayList dataSourceAC = null;
	ArrayList positionGradeAC = null;
	ArrayList<AlphaSubTabVb> dbpStatusAC = null;
	AlphaSubTabVb vObjAlphaTab = null;
	int queryPopupLength = -1;
	if(httpses.getAttribute("DetailsExceptionCode")!=null){
		exceptionCode = (ExceptionCode)httpses.getAttribute("DetailsExceptionCode");
		dbpHeadCountVb = (DBPHeadCountVb)exceptionCode.getOtherInfo();
		actionType = exceptionCode.getActionType();
		List list = (ArrayList)exceptionCode.getRequest();
		List list1 = (ArrayList)exceptionCode.getResponse();
		if(list1 != null && list1.size()>0)
			dbpHeadCountVb = (DBPHeadCountVb)list1.get(0);
		else
			dbpHeadCountVb = new DBPHeadCountVb();
		if (list != null && list.size()>0){
			statusArrayC = (ArrayList) list.get(0);
			headCountTypeAC = (ArrayList) list.get(1);
			positionGradeAC = (ArrayList) list.get(2);
			dbpStatusAC = (ArrayList) list.get(3);
			dataSourceAC = (ArrayList) list.get(4);
			ExceptionCode expCode = (ExceptionCode) list.get(5);
			dbpHeadCountList =  (ArrayList)expCode.getResponse();
		}		
	}
%>
<script src="js/jquery-ui.js"></script>
<script>
$( "#lightcontentSelection" ).draggable({ handle: ".wowwindow-controlbar" });
screenVerificationReqd = '<%=dbpHeadCountVb.isVerificationRequired()%>';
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
    td3.innerHTML= "<input class='x-form-text x-form-field' type='text' name='txtOriginalValueDetails"+ intIndex + "' id='txtOriginalValueDetails"+ intIndex + "' value='' style='width:95%; text-transform: uppercase;' size=100 maxlength=10 onblur='fnEnterAlphaNumber(event, this);' onkeypress='fnEnterAlphaNumber(event, this);' readonly='readonly'/>";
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
	if(errorCode=='008-HCT'){
		hilightComboClass("lstHeadcountType");
	}else{
		unHilightComboClass("lstHeadcountType");
	}
	if(errorCode=='254'){
		document.getElementById('txtJobCode').className = "highlightOnHover";;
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
	}	
}
</script>
<div class="wowwindow-controlbar">
	<div class="close" style="cursor:pointer;margin-top:5px;" onClick="fnClose();"></div>
	<div class="wowwindow-title"><message:message code="dbpHeadCountDetails" /></div>
 </div>
 <div class="slidingDivSelection" style="display: block;width: 100%;height: 650px;position: 5px;overflow: auto;border-color: #34549A;border:none !important;">
<form method="POST" name="frmDBPAccountsDetails" id="frmDBPAccountsDetails" width="100%">
	<input type="hidden" name="txtSelectedErrorCode" id="txtSelectedErrorCode" value=""/>
	<input type="hidden" name="txtChildRecodCount" id="txtChildRecodCount" value="<%=(dbpHeadCountList!=null && dbpHeadCountList.size()>0?dbpHeadCountList.size():1)%>"/>
   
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
 if(actionType.equalsIgnoreCase("Clear") == false && (dbpHeadCountList !=null && dbpHeadCountList.size() > 0 )){%>
	<%int intidx = 0;
	for(DBPHeadCountVb dbpAccountsTempVb : dbpHeadCountList){%>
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
				<select disabled="true" name="headcountStatus" id="lstHeadcountStatus" style="width:188px;" class='chosen-select'>
				<option name="headcountStatus" value="-1"><message:message code="select" /></option>
				<% for (Ctr = 0; Ctr < statusArrayC.size(); Ctr++){
					vObjNumTab = (NumSubTabVb) statusArrayC.get(Ctr);
					if (dbpHeadCountVb.getHeadcountStatus()== vObjNumTab.getNumSubTab()){%>
						<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
					<%}else{%>
						<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
					<%}}%>
				</select>
		</td>
		<td nowrap id="tdID"><message:message code="sequence" />&nbsp;<span style="color:red;">*</span></td>
		 <td id="tdID">
		 	<input readonly="readonly" type="text" style="width: 375px;text-align: right;" autocomplete="off" size="25" 
			maxlength="4" value="<%=dbpHeadCountVb.getSequenceHc()%>" id="txtSequenceHc" name="sequenceHc" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>
		<td nowrap id="tdID"><message:message code="country" />&nbsp;<span style="color:red;">*</span></td>
		 <td id="tdID">
			<input readonly="readonly" type="text" style="width: 180px;text-transform: uppercase" autocomplete="off" size="25" 
			maxlength="2" value="<%=dbpHeadCountVb.getCountry()%>" id="txtCountry" name="country" class=" x-form-text x-form-field">
		</td>
		<td nowrap id="tdID"><message:message code="leBook" />&nbsp;<span style="color:red;">*</span></td>
		 <td id="tdID">
			<input readonly="readonly" type="text" style="width: 375px;text-transform: uppercase" autocomplete="off" size="25" 
			maxlength="2" value="<%=dbpHeadCountVb.getLeBook()%>" id="txtLeBook" name="leBook" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>
	<td nowrap id="tdID"><message:message code="dataSource"/>&nbsp;<span style="color:red;">*</span></td>
		<td id="tdID">
		  <div id='tes'>
			<select disabled="true" name="dataSource" id="lstDataSource" style="width:188px;" class='chosen-select'>
			<option value="-1"><message:message code="select" /></option>
			<% for (Ctr = 0; Ctr < dataSourceAC.size(); Ctr++){
				vObjAlphaTab = (AlphaSubTabVb) dataSourceAC.get(Ctr);
				if (dbpHeadCountVb.getDataSource().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
					<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}else{%>
					<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}}%>
			</select>
		   </div>
		</td>
		<td nowrap id="tdID"><message:message code="year" />&nbsp;<span style="color:red;">*</span></td>
		 <td id="tdID">
			<input readonly="readonly" type="text" style="width: 375px;text-align: right;" autocomplete="off" size="25" 
			maxlength="4" value="<%=dbpHeadCountVb.getYear()%>" id="txtYear" name="year" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>
		<td id="tdID" nowrap><message:message code="headCountType" /></td>
		<td id="tdID">
				<select disabled="true" name="headcountType" id="lstHeadcountType" style="width:188px;" class='chosen-select'>
				<option value="-1"><message:message code="select" /></option>
				<% for (Ctr = 0; Ctr < headCountTypeAC.size(); Ctr++){
					vObjNumTab = (NumSubTabVb) headCountTypeAC.get(Ctr);
					if (dbpHeadCountVb.getHeadcountType()== vObjNumTab.getNumSubTab()){%>
						<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
					<%}else{%>
						<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
					<%}}%>
				</select>
		</td>
		<td nowrap id="tdID"><message:message code="jobCode" /></td>
		 <td id="tdID">
			<input readonly="readonly" type="text" style="width: 375px;text-transform: uppercase" autocomplete="off" size="25" 
			maxlength="10" value="<%=dbpHeadCountVb.getJobCode()%>" id="txtJobCode" name="jobCode" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>
		<td nowrap id="tdID"><message:message code="positionGrade"/></td>
		<td id="tdID">
			<select disabled="true" name="positionGrade" id="lstPositionGrade" style="width:188px;" class='chosen-select'>
			<option value="-1"><message:message code="select" /></option>
			<% for (Ctr = 0; Ctr < positionGradeAC.size(); Ctr++){
				vObjAlphaTab = (AlphaSubTabVb) positionGradeAC.get(Ctr);
				if (dbpHeadCountVb.getPositionGrade().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
					<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}else{%>
					<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}}%>
			</select>
		</td>
		<td nowrap id="tdID"><message:message code="nationality" /></td>
		 <td id="tdID">
			<input readonly="readonly" type="text" style="width: 375px;text-transform: uppercase" autocomplete="off" size="25" 
			maxlength="2" value="<%=dbpHeadCountVb.getNationality()%>" id="txtNationality" name="nationality" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>	
		<td nowrap id="tdID"><message:message code="visionOUC" /></td>
		<td id="tdID">
			<input readonly="readonly" class=" x-form-text x-form-field" type="text"  autocomplete="off" name="visionOuc" style="width: 180px;text-transform: uppercase;" 
			maxlength="20" id="txtVisionOuc" value="<%=dbpHeadCountVb.getVisionOuc()%>">
		</td>
		<td nowrap id="tdID"><message:message code="description" /></td>
		 <td id="tdID">
			<input type="text" style="width: 375px;" autocomplete="off" size="25"  
			maxlength="45" value="<%=dbpHeadCountVb.getVisionOucDesc()%>" readonly="readonly" id="txtVisionOucDesc" name="visionOucDesc" class=" x-form-text x-form-field">
		</td>
	</tr>
</table>
	<tr>
		<td colspan="12" id="tdID"><hr id="hrcol"></td>
	</tr>
    <tr>
		<td colspan="4" id="tdID"><h1 style="font-size:12px;padding-left: 5px;padding-bottom: 8px;color: #29ABE1 !important"><message:message code="balances"/></h1></td>
	</tr>
	<table border="0"  id="tableID"  width="100%" cellpadding="0" cellspacing="1">
	<tr>
            <td nowrap id="tdID1" style="padding-left: 10px;"><message:message code="jan"/></td>
               	<td id="" style=" padding-left:10px;">
				<input readonly="readonly" type="text" style="width: 100px;text-align:right;text-transform: uppercase" autocomplete="off" size="25" 
				maxlength="9" value="<%=dbpHeadCountVb.getCount01()%>" id="txtCount01" name="count01" class=" x-form-text x-form-field">
			</td>
			<td nowrap id="tdID1" style="padding-left: 10px;"><message:message code="feb"/></td>
               	<td id="" style=" padding-left:10px;">
				<input readonly="readonly" type="text" style="width: 100px;text-align:right;text-transform: uppercase" autocomplete="off" size="25" 
				maxlength="9" value="<%=dbpHeadCountVb.getCount02()%>" id="txtCount02" name="count02" class=" x-form-text x-form-field">
			</td>
			<td nowrap id="tdID1" style="padding-left: 10px;"><message:message code="mar" /></td>
            <td id="" style=" padding-left:10px;">
				<input readonly="readonly" type="text" style="width: 100px;text-align:right;text-transform: uppercase" autocomplete="off" size="25" 
				maxlength="9" value="<%=dbpHeadCountVb.getCount03()%>" id="txtCount03" name="count03" class=" x-form-text x-form-field">
			</td>
			<td nowrap id="tdID1"><message:message code="apr" /></td>
                <td id="" style=" padding-left:10px;">
				<input readonly="readonly" type="text" style="width: 100px;text-align:right;text-transform: uppercase" autocomplete="off" size="25" 
				maxlength="9" value="<%=dbpHeadCountVb.getCount04()%>" id="txtCount04" name="count04" class=" x-form-text x-form-field">
			</td>
            <td nowrap id="tdID1"><message:message code="may" /></td>
               	<td id="" style=" padding-left:10px;">
				<input readonly="readonly" type="text" style="width: 100px;text-align:right;text-transform: uppercase" autocomplete="off" size="25" 
				maxlength="9" value="<%=dbpHeadCountVb.getCount05()%>" id="txtCount05" name="count05" class=" x-form-text x-form-field">
			</td>
            <td nowrap id="tdID1"><message:message code="jun" /></td>
             	<td id="" style=" padding-left:10px;">
				<input readonly="readonly" type="text" style="width: 100px;text-align:right;text-transform: uppercase" autocomplete="off" size="25" 
				maxlength="9" value="<%=dbpHeadCountVb.getCount06()%>" id="txtCount06" name="count06" class=" x-form-text x-form-field">
			</td>
            </tr>
              <tr>
              <td nowrap id="tdID1" style="padding-left: 10px;"><message:message code="jul" /></td>
              <td id="" style=" padding-left:10px;padding-top: 10px;">
				<input readonly="readonly" type="text" style="width: 100px;text-align:right;text-transform: uppercase" autocomplete="off" 
				size="25" maxlength="9" value="<%=dbpHeadCountVb.getCount07()%>" id="txtCount07" name="count07" class=" x-form-text x-form-field">
			</td>
            <td nowrap id="tdID1" style="padding-left: 10px;"><message:message code="aug" /></td>
             <td id="" style=" padding-left:10px;padding-top: 10px;">
				<input readonly="readonly" type="text" style="width: 100px;text-align:right;text-transform: uppercase" autocomplete="off" 
				size="25" maxlength="9" value="<%=dbpHeadCountVb.getCount08()%>" id="txtCount08" name="count08" class=" x-form-text x-form-field">
			</td>
            <td nowrap id="tdID1" style="padding-left: 10px"><message:message code="sep" /></td>
            <td id="" style=" padding-left:10px;padding-top: 10px;">
				<input readonly="readonly" type="text" style="width: 100px;text-align:right;text-transform: uppercase" autocomplete="off" 
				size="25" maxlength="9" value="<%=dbpHeadCountVb.getCount09()%>" id="txtCount09" name="count09" class=" x-form-text x-form-field">
			</td>
            <td nowrap id="tdID1"><message:message code="oct" /></td>
            <td id="" style=" padding-left:10px;padding-top: 10px;">
				<input readonly="readonly" type="text" style="width: 100px;text-align:right;text-transform: uppercase" autocomplete="off" 
				size="25" maxlength="9" value="<%=dbpHeadCountVb.getCount10()%>" id="txtCount10" name="count10" class=" x-form-text x-form-field">
			</td>
           <td nowrap id="tdID1"><message:message code="nov" /></td>
           <td id="" style=" padding-left:10px;padding-top: 10px;">
				<input readonly="readonly" type="text" style="width: 100px;text-align:right;text-transform: uppercase" autocomplete="off" 
				size="25" maxlength="9" value="<%=dbpHeadCountVb.getCount11()%>" id="txtCount11" name="count11" class=" x-form-text x-form-field">
			</td>
            <td nowrap id="tdID1"><message:message code="dec" /></td>
            <td id="" style=" padding-left:10px;padding-top: 10px;">
				<input readonly="readonly" type="text" style="width: 100px;text-align:right;text-transform: uppercase" autocomplete="off" 
				size="25" maxlength="9" value="<%=dbpHeadCountVb.getCount12()%>" id="txtCount12" name="count12" class=" x-form-text x-form-field">
			</td>
    </tr>
    </table>
	<tr>
		<td colspan="12" id="tdID"><hr id="hrcol"></td>
	</tr>
	<tr>
		<td colspan="4" id="tdID"><h1 style="font-size:12px;padding-left: 5px;color: #29ABE1 !important"><message:message code="mappings"/></h1></td>
	</tr>
	
	<tr>
	<table width="100%" cellspacing="1" cellpadding="0" border="0" id="tableID">
		<td nowrap id="tdID" style="width: 13%"><message:message code="mrlLine" /></td>
		 <td id="tdID" style="width:26%">
			<input type="text" style="width: 180px;" autocomplete="off" size="25" 
			maxlength="15" value="<%=dbpHeadCountVb.getMrlLine()!=null?dbpHeadCountVb.getMrlLine():""%>" readonly="readonly" id="txtMrlLine" name="mrlLine" class=" x-form-text x-form-field">
		</td>
		<td nowrap id="tdID"><message:message code="description" /></td>
		 <td id="tdID">
			<input type="text" style="width: 375px;" autocomplete="off" size="25" 
			maxlength="45" value="<%=dbpHeadCountVb.getMrlLineDesc()!=null?dbpHeadCountVb.getMrlLineDesc():""%>" readonly="readonly" id="txtMrlLineDesc" name="mrlLineDesc" class=" x-form-text x-form-field">
		</td>
	</tr>
	<tr>
		<td nowrap id="tdID" style="width: 13%"><message:message code="frlLine" /></td>
		 <td id="tdID" style="width:26%">
			<input type="text" style="width: 180px;" autocomplete="off" size="25" 
			maxlength="15" value="<%=dbpHeadCountVb.getFrlLine()!=null?dbpHeadCountVb.getFrlLine():""%>"  id="txtFrlLine" readonly="readonly" name="frlLine" class=" x-form-text x-form-field">
		</td>
		<td nowrap id="tdID"><message:message code="description" /></td>
		 <td id="tdID">
			<input type="text" style="width: 375px;;" autocomplete="off" size="25" 
			maxlength="45" value="<%=dbpHeadCountVb.getFrlLineDesc()!=null?dbpHeadCountVb.getFrlLineDesc():""%>" readonly="readonly" id="txtFrlLineDesc" name="frlLineDesc" class=" x-form-text x-form-field">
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
