<%@page import="com.vision.vb.DBPCustomersDlyVb"%>
<%@page import="com.vision.vb.AccountsVb"%>
<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@include file="taglib_includes.jsp" %>
<%@include file="MagnifierFunction.jsp"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
 <%@page import="com.vision.util.Constants"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.wb.MenuWb"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.vb.DBPCurrencyRatesDlyVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<script src="js/jquery.dataTables.js"></script>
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
  	ArrayList<DBPCurrencyRatesDlyVb> dbpCurrencyRatesDlyErrors     = null;
  	ArrayList<DBPCurrencyRatesDlyVb> dbpCurrencyRatesDly     = null;
  	String strMakerName       = "";
	String strVerifierName    = "";
	NumSubTabVb vObjNumTab   = null;
	DBPCurrencyRatesDlyVb dbpCurrencyRatesDlyVb = null;
	ExceptionCode exceptionCode = null;
	ArrayList<AlphaSubTabVb> dbpStatusAC = null;
	AlphaSubTabVb vObjAlphaTab = null;
	int queryPopupLength = -1;
	if(httpses.getAttribute("DetailsExceptionCode")!=null){
		exceptionCode = (ExceptionCode)httpses.getAttribute("DetailsExceptionCode");
		dbpCurrencyRatesDlyVb = (DBPCurrencyRatesDlyVb)exceptionCode.getOtherInfo();
		actionType = exceptionCode.getActionType();
		List list = (ArrayList)exceptionCode.getRequest();
		List list1 = (ArrayList)exceptionCode.getResponse();
		if (list != null && list.size()>0){
			dbpStatusAC = (ArrayList) list.get(0);
			ExceptionCode exceptionCode1 =(ExceptionCode) list.get(1); 
			dbpCurrencyRatesDlyErrors = (ArrayList) exceptionCode1.getResponse(); 
			dbpCurrencyRatesDly =  (ArrayList)exceptionCode.getResponse();
		}		
	}
%>
<script>
$( "#lightcontentSelection" ).draggable({ handle: ".wowwindow-controlbar" });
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
    td1.innerHTML= "<input class='x-form-text x-form-field' type='text' name='txtErrorCode"+ intIndex + "' id='txtErrorCode"+ intIndex + "' value='' style='width:96%;' size=24 maxlength=10 readonly='readonly'maxlength=10 onkeypress='return fnEnterAlphaNumber(event, this);' onBlur='fnEnterAlphaNumber(event, this);'/>";

    td2.innerHTML= "<input class='x-form-text x-form-field' type='text' name='txtErrorDescription"+ intIndex + "' id='txtErrorDescription"+ intIndex + "' value='' style='width:98% ;' maxlength=100 size=65 readonly='readonly'/>";

    td3.innerHTML= "<input class='x-form-text x-form-field' type='text' name='txtOriginalValueDetails"+ intIndex + "' id='txtOriginalValueDetails"+ intIndex + "' value='' style='width:96%; text-transform: uppercase;' readonly='readonly'  maxlength=10 onblur='fnEnterAlphaNumber(event, this);' onkeypress='fnEnterAlphaNumber(event, this);'/>";
    
    strInnerHtml = "<select class='chosen-select' style='width:97%'  name='lstDbpCurrencyRatesDlyStatus"+ intIndex + "'  id='lstDbpCurrencyRatesDlyStatus"+ intIndex + "' size=1 disabled='true'>";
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
	var clickColumn = document.getElementById('txtErrorCode'+i).value;
	if(clickColumn == "032"){
		document.getElementById('txtCurrency').className ="highlightOnHover";
	}else{
		document.getElementById('txtCurrency').className =" x-form-text x-form-field";
	}
}
</script>
<style type="text/css">
.gridView td#t{
 border:1px solid #CCC;
}
</style>

<div class="wowwindow-controlbar">
	<div class="close" style="cursor:pointer;margin-top:5px;" onClick="fnClose();"></div>
	<div class="wowwindow-title"><message:message code="dbpCurrencyRatesDlyDetails" /></div>
 </div>
 <div class="slidingDivSelection" style="display: block;width: 100%;height: 650px;position: 5px;overflow: auto;border-color: #34549A;border:none !important;">
<form method="POST" name="frmDBPAccountsDetails" id="frmDBPAccountsDetails" width="100%">
	<input type="hidden" name="txtSelectedErrorCode" id="txtSelectedErrorCode" value=""/>
	<input type="hidden" name="txtChildRecodCount" id="txtChildRecodCount" value="<%=(dbpCurrencyRatesDlyErrors!=null && dbpCurrencyRatesDlyErrors.size()>0?dbpCurrencyRatesDlyErrors.size():1)%>"/>
    <table class="display" id="gridtableDetailsID" style="width: 98%; margin-left: 10px; margin-right: 10px;">
           <thead>
               <tr>
			<th style="width: 15%" class="ui-state-default" nowrap><message:message code="errorCodes"/>&nbsp;<font color="#FF0000">*</font></th>
			<th style="width: 35%" class="ui-state-default" nowrap><message:message code="description"/></th>
			<th style="width: 20%" class="ui-state-default" nowrap><message:message code="originalValue"/></th>
			<th style="width: 20%" class="ui-state-default" nowrap><message:message code="status"/></th>
               </tr>
           </thead>
		<tbody></tbody>
	</table>
<script>
<%
 if(actionType.equalsIgnoreCase("Clear") == false && (dbpCurrencyRatesDlyErrors !=null && dbpCurrencyRatesDlyErrors.size() > 0 )){%>
	<%int intidx = 0;
	for(DBPCurrencyRatesDlyVb dbpCurrencyRatesDlytempVb:dbpCurrencyRatesDlyErrors ){%>
		addControls1(<%=intidx%>, true);
         document.getElementById("txtErrorCode"+<%=intidx%>).value="<%=dbpCurrencyRatesDlytempVb.getErrorCode()%>";
         document.getElementById("txtErrorDescription"+<%=intidx%>).value="<%=dbpCurrencyRatesDlytempVb.getErrorDescription()%>";
         document.getElementById("lstDbpCurrencyRatesDlyStatus"+<%=intidx%>).value="<%=dbpCurrencyRatesDlytempVb.getDbpStatus()%>";
         document.getElementById("txtOriginalValueDetails"+<%=intidx%>).value="<%=dbpCurrencyRatesDlytempVb.getOriginalvalue()%>";
	<%intidx++;
	}
}else {%>
	createControls1(1);
<%}%>
</script>
<table border="0"  id="tableID"  width="100% !important;" cellpadding="0" cellspacing="1" overflow: auto;>
	
	<tr>
			<td id="tdID"><message:message code="country" />&nbsp;<font color="#FF0000">*</font></td>
			<td id="tdID"> 
				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="country" style="width: 250px; text-transform: uppercase" 
				maxlength="2" id="txtCountry" value="<%=dbpCurrencyRatesDlyVb.getCountry()%>" readonly="readonly"onkeypress="fnEnterOnlyAlpha(event, this);" 
				onBlur="fnEnterOnlyAlpha(event, this);">
				</td>
			<td id="tdID"><message:message code="leBook" />&nbsp;<font color="#FF0000">*</font></td>
			<td id="tdID">
				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="leBook" style="width: 250px;"
				maxlength="2" id="txtLeBook" value="<%=dbpCurrencyRatesDlyVb.getLeBook()%>"readonly="readonly" onkeypress="fnEnterOnlyAlpha(event, this);" 
				onBlur="fnEnterOnlyAlpha(event, this);">
				</td>
		</tr>
		<tr>
		<td id="tdID"><message:message code="currency" />&nbsp;<span style="color:red;">*</span></td>
		<td id="tdID">
			<input type="text" onkeypress="fnEnterAlphaNumber(event, this);" maxlength="3" style="width: 250px;" autocomplete="off" size="20"
			class=" x-form-text x-form-field" value="<%=dbpCurrencyRatesDlyVb.getCurrency()%>" name="currency" id="txtCurrency" readonly="readonly">
		</td>
		<td id="tdID"><message:message code="yearmonth" />&nbsp;<span style="color:red;">*</span></td>
		 <td id="tdID">
			<input type="text" style="width: 250px;text-align:right;text-transform: uppercase" autocomplete="off" 
			size="25" onkeypress="return blockNonNumbers(this, event, false, false);" onKeyUp="blockNonNumbers(this, event, false, false);"
			maxlength="6" value="<%=dbpCurrencyRatesDlyVb.getYearMonth()%>" id="txtYearMonth" name="yearMonth" class=" x-form-text x-form-field" readonly="readonly">
		</td>
		<tr>
		<td colspan="12" id="tdID"><hr id="hrcol"></td>
	</tr>
</table>
<table class="gridView" id="demoCurrency"  style='cursor:hand !important;width:45%!important;height: 30!important;margin: auto; text-align: center;'  width='30%' >
	      	    	    <thead>
	                <tr>
		                <th class="ui-state-default" id="tdDate" style="border-right:1px"nowrap><message:message code="date"/></th>
						<th class="ui-state-default"nowrap><message:message code="rate"/></th>
		            </tr>
	            </thead>
		        <tbody>
			        <%for(DBPCurrencyRatesDlyVb dailyVb : dbpCurrencyRatesDly){ %>
			        	<tr <%if((dbpCurrencyRatesDly.size())%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>>
				    	    <td id="t" nowrap="nowrap" align="center";><%=dailyVb.getCcyRatesDate() %></td>
				    		<td id="t" nowrap="nowrap" align="center";><%=dailyVb.getRateStartMonth()%></td>	    		
				    	</tr> 
			        <%}%>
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