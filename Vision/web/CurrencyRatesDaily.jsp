<%@page import="com.crystaldecisions.reports.common.StringUtil"%>
<%@page import="com.vision.vb.FinDlyTransCountVb"%>
<%@page import="com.vision.util.ValidationUtil"%>
<%@include file="taglib_includes.jsp" %>
<%@include file="MagnifierFunction.jsp"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@page import="com.vision.wb.CurrencyRatesDailyWb"%>
<%@page import="com.vision.wb.VisionVariablesWb"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.vb.CurrencyRatesDailyVb"%>
<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@include file="StringUtils.jsp"%>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<link href="css/jquery.dataTables.css" rel="stylesheet"></link>
<script src="js/jquery.dataTables.js"></script>
<%	/* JSP Variables Initialisation */
  	String actionType = "Clear";
  	String strMakerName       = "";
  	String strResult = "";
  	String strSeverity = "S";	
  	int Ctr =0;
  	int intRecCount        = 0;
  	int intDisplaySize     = 20;
	String strVerifierName    = "";
	ArrayList<CurrencyRatesDailyVb> arrListMain  = null;
	ExceptionCode exceptionCode = null;
	CurrencyRatesDailyVb currencyRatesDailyVb = null;
	NumSubTabVb vObjNumTab   = null;
	AlphaSubTabVb vObjAlphaTab = null;	
	HttpSession httpses = request.getSession();
	String currentYearMonth = "";
	Date dt = new Date();
	int queryPopupLength = -1;
	if(request.getAttribute("queryPopupList") != null){
		arrListMain = (ArrayList)request.getAttribute("queryPopupList");
		intRecCount = arrListMain.size();
		currencyRatesDailyVb = (CurrencyRatesDailyVb)arrListMain.get(0);
 	}
	if(session.getAttribute("QueryPopupResult")!=null){
		String listResult =(String) session.getAttribute("QueryPopupResult");
		queryPopupLength = Integer.parseInt(listResult);
	}
	if(httpses.getAttribute("pageLoadValues") != null){
		List list = (ArrayList)httpses.getAttribute("pageLoadValues");
		if (list != null && list.size()>0){
			
		}		
	}
	if("Clear".equalsIgnoreCase(actionType)){
		currencyRatesDailyVb = new CurrencyRatesDailyVb();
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
		currencyRatesDailyVb = (CurrencyRatesDailyVb)exceptionCode.getOtherInfo();
		actionType = exceptionCode.getActionType();
	}
	if(request.getAttribute("QueryResults") != null){
		List queryList = (ArrayList)request.getAttribute("QueryResults");
		actionType = (String)queryList.get(0);
		exceptionCode = (ExceptionCode)queryList.get(1);
		currencyRatesDailyVb = (CurrencyRatesDailyVb)exceptionCode.getOtherInfo();
		arrListMain = (ArrayList)exceptionCode.getResponse();
		if(arrListMain!= null){
			intRecCount = arrListMain.size();
		}
	}
	String popup  ="";
	%>
<script type="text/javascript" src="js/jquery.dataTables.js"></script>
<script>
var dbStatus = '<%=currencyRatesDailyVb.getDbStatus()%>';
screenVerificationReqd = '<%=currencyRatesDailyVb.isVerificationRequired()%>';
actionType = '<%=actionType%>';
actionSeverity = 'S';
recordMaker = '<%=currencyRatesDailyVb.getMaker()%>';
recordIndicator = '<%=currencyRatesDailyVb.getRecordIndicator()%>';
actionSeverity = '<%=strSeverity%>';
isReadOnlyScreen = true; 
function fnUpdateRestrication(){
	if(updateRestriction == "Y"){
		if(stringHasValue(updateRestCountry)){
			document.frmCurrencyRatesDaily.txtCountry.value = updateRestCountry;
			document.frmCurrencyRatesDaily.txtCountry.disabled = true;
			$("#imgCountry").removeAttr('onclick');
			$("#imgCountry").css('cursor','default');
		}
		if(stringHasValue(updateRestLeBook)){
			document.frmCurrencyRatesDaily.txtLeBook.value = updateRestLeBook;
			document.frmCurrencyRatesDaily.txtLeBook.disabled = true;
			$("#imgLeBook").removeAttr('onclick');
			$("#imgLeBook").css('cursor','default');
		}
	}
}		
function disableKeyFields(disableValue){
	document.frmCurrencyRatesDaily.txtCountry.disabled = disableValue;
	document.frmCurrencyRatesDaily.txtLeBook.disabled = disableValue;	
	document.frmCurrencyRatesDaily.txtYearMonth.disabled = disableValue;
	document.frmCurrencyRatesDaily.txtCurrency.disabled = disableValue;
	document.frmCurrencyRatesDaily.tddate.disabled = disableValue;
	document.frmCurrencyRatesDaily.tdCurrency.disabled = disableValue;
	if(disableValue == true){
		$("#imgCountry").removeAttr('onclick');
		$("#imgCountry").css('cursor','default');
		$("#imgLeBook").removeAttr('onclick');
		$("#imgLeBook").css('cursor','default');
	}
}
function fnClear(){
$("#txtCsrfPreventionSalt").prop("disabled",false);
	fnSubmitForm("clearCurrencyRatesDaily.html","frmCurrencyRatesDaily");
}
var ajx_req1;
function fnQuery(){
	disableKeyFields(false);
  if(fnValidate()){
	  if(((document.getElementById('tdCurrency').value) =='N')||((document.getElementById('tddate').value) =='Y')){
		fnSubmitForm("queryPopupCurrencyRatesDailyByCurrency.html","frmCurrencyRatesDaily");
		
	  }
	else if(((document.getElementById('tdCurrency').value) =='Y') ||((document.getElementById('tddate').value) =='N')){
	    fnSubmitForm("queryCurrencyRatesDailyByDate.html","frmCurrencyRatesDaily");
	  }
   }
}
function fnValidate(){
	$('#txtCountry').val($('#txtCountry').val().toUpperCase());
	$('#tdCurrency').val($('#tdCurrency').val().toUpperCase());
	if(!stringHasValue(document.getElementById('txtCountry').value)){
		showAlert("<message:message code='country' javaScriptEscape='true' />", "<message:message code='alertCountry' javaScriptEscape='true' />", "error", 'txtCountry');
		return false;
	}
	if(!stringHasValue(document.getElementById('txtLeBook').value)){
		$.msgBox({
			title:"<message:message code='leBook' javaScriptEscape='true' />",
		    content:"<message:message code='alertlebook' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { document.getElementById('txtLeBook').focus(); }
		});
		return false;
	}
     if(((document.getElementById('tdCurrency').value) =='N')||((document.getElementById('tddate').value) =='Y')){
	  if(!stringHasValue(document.getElementById('txtCurrency').value)){
			$.msgBox({
				title:"<message:message code='currency' javaScriptEscape='true' />",
			    content:"<message:message code='alertCurrency' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { document.getElementById('txtCurrency').focus(); }
			});
			return false;
		}
	
	}
    if(document.getElementById('tdCurrency').value =='N' && !stringHasValue($('#txtYearMonth').val())){
    	 showAlert("<message:message code='yearMonth' javaScriptEscape='true' />", "<message:message code='alertValidYearMonth' javaScriptEscape='true' />", "error", 'txtYearMonth');
    	 return false;
  	}
    var tempYear = document.getElementById('txtYearMonth').value;
	var tempYearValidate = tempYear.substring(0,4);
	var tempMonthValidate = tempYear.substring(4,6);
	if(stringHasValue(tempYear)){
		if(document.getElementById('txtYearMonth').value.length<6){
			showAlert("<message:message code='yearMonth' javaScriptEscape='true' />", "<message:message code='alertLength' javaScriptEscape='true' />", "error", 'txtYearMonth');
			return false;
		}
		if(tempYearValidate < 1900 && tempYearValidate >2100){
			showAlert("<message:message code='yearMonth' javaScriptEscape='true' />", "<message:message code='alertPleaseEnterValidYea,YearMustBeWithin' javaScriptEscape='true' />", "error", 'txtYearMonth');
			return false;
		}
		if(parseInt(tempMonthValidate) > 12 || parseInt(tempMonthValidate) < 1 ){
			showAlert("<message:message code='yearMonth' javaScriptEscape='true' />", "<message:message code='alertMonthRange' javaScriptEscape='true' />", "error", 'txtYearMonth');
			return false;
		}
	}	
	if(((document.getElementById('tdCurrency').value) =='Y') ||((document.getElementById('tddate').value) =='N')){
		if(!stringHasValue(document.getElementById('txtdate').value)){
			$.msgBox({
				title:"<message:message code='date' javaScriptEscape='true' />",
			    content:"<message:message code='alertdate' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { document.getElementById('txtdate').focus(); }
			});
			return false;
	   }
	 
		var dt=new Date();
		var currentYear= dt.getFullYear();
		var currentMonth= dt.getMonth()+1;
		var intday;
		var currentYearMonth=document.getElementById('txtdate').value;
	    var val=currentYearMonth.split("-");
	    var mnth = val[1];
	    var yr = val[2];
	    currentYearMonth=yr+mnth;
	    document.getElementById('txtYearMonth').value=currentYearMonth;
	    if (currentMonth<=9)
	    	//document.getElementById('txtYearMonth').value = dt.getFullYear()+"0"+currentMonth  ;
	       document.getElementById('currencyDate').value = document.getElementById('txtYearMonth').value ;
	} 	
	 if(!stringHasValue(document.getElementById('txtYearMonth').value)){
		document.getElementById('txtYearMonth').value= document.getElementById('txtdate').value;
	}
	if(currentYearMonth!=parseInt(document.getElementById('txtYearMonth').value))
		 document.getElementById('intDay').value = 31;

	return true;
}

function checkBoxDisableYes(chkObj){
	var name = chkObj.id;
	document.getElementById(name).value="";
	document.getElementById(name).value="Y";
	document.getElementById("tddate").value="N";
}
function fnClearCheckBox(chkObj){
   document.getElementById(chkObj).value="";
   document.getElementById(chkObj).value="Y";
}
function checkBoxDisableNo(chkObj){
	   var name = chkObj.id;
	   document.getElementById(name).value="";
	   document.getElementById(name).value="Y";
	   document.getElementById("tdCurrency").value="N";
}
function hidedate(event){
	document.getElementById('txtdate').style.visibility='hidden';
	
}
function useDate(event){
	document.getElementById('txtdate').style.visibility='visible';
}
 function GetYearMonth(event)
   {
	var dt = new Date();
	var currentYear= dt.getFullYear();
	var currentMonth= dt.getMonth()+1;
	if(currentMonth<10){
	  document.getElementById('txtYearMonth').value = dt.getFullYear()+"0"+currentMonth  ;
	  }
	else{
		document.getElementById('txtYearMonth').value = dt.getFullYear()+""+currentMonth  ;
	}
	
	}
function fnSubmitVT(){
	fnSubmitForm("queryPopupCurrencyRatesDailyByCurrency.html","frmCurrencyRatesDaily");
}
 $(document).ready(function() {
	if(actionType=='Clear'){
	 $("#tddate").prop("checked", true);
	 	var dt = new Date();
		var currentYear= dt.getFullYear();
		var currentMonth= dt.getMonth()+1;
		if(currentMonth<10){
		  document.getElementById('txtYearMonth').value = dt.getFullYear()+"0"+currentMonth  ;
		  currentYearMonth=currentYear+currentMonth;
		}else{
			document.getElementById('txtYearMonth').value = dt.getFullYear()+""+currentMonth  ;
			currentYearMonth=currentYear+currentMonth;
		}
		
		window.onload =function GetYearMonth(event)
		{
		 	var dt = new Date();
			var currentYear= dt.getFullYear();
			var currentMonth= dt.getMonth()+1;
			if(currentMonth<10){
			  document.getElementById('txtYearMonth').value = dt.getFullYear()+"0"+currentMonth  ;
			  currentYearMonth=currentYear+currentMonth;
			}else{
				document.getElementById('txtYearMonth').value = dt.getFullYear()+""+currentMonth  ;
				currentYearMonth=currentYear+currentMonth;
			}
		}
	}
	
		var cenH=$('#center').parent().height();

		if($('#tableID').length>0){
			tabH=$('#tableID').height()+80;
		}
		if($('#divMakerVerifierInner').length>0){
			mvH=$('#divMakerVerifierInner').height();
		}
		if($('#divMakerVerifier')){
			pagH=$('#divMakerVerifier').height();
		}
		var dataH=cenH - (tabH+pagH);
	if($('#demoCurrency').length){
		  var table= $('#demoCurrency').dataTable( {
 				"scrollY":""+dataH+"px",
 			        "scrollX": false,
 			        "paging":   false,
 			        "ordering": false,
 			        "info":     false,
 			        "searchable": false,
 			        "destroy":true
 			    } );
 			  	$('.dataTables_filter').css('display','none');
 	   }
 	   if($('#demoRates').length){
 		  var table= $('#demoRates').dataTable( {
 				"scrollY":""+dataH+"px",
 			        "scrollX": false,
 			        "paging":   false,
 			        "ordering": false,
 			        "info":     false,
 			        "searchable": false,
 			        "destroy":true
 			    } );
 			  	$('.dataTables_filter').css('display','none');
 	   }
 }); 
</script>

<form  action="post" name="frmCurrencyRatesDaily" id="frmCurrencyRatesDaily">
<input type="hidden" id="popup" name="popup"/>
<input type="hidden" id="idPreviousActionType" name="previousActionType"/>
<input type="hidden" id="intDay" name="intDay"/>
<input type="hidden" id="currencyDate" name="currencyDate"/>
<input type="hidden" name="txtRecodCount" value="<%=intRecCount%>"/>
<input type="hidden" id="txtActionType" value="<%=actionType%>"/>
	<input type="hidden" name="csrfPreventionSalt" id="txtCsrfPreventionSalt" value="<c:out value='${csrfPreventionSalt}'/>"/>
<table border="0"  id="tableID"  width="70%" cellpadding="0" cellspacing="1" style="padding-bottom: 20px">
  <tbody>
		<tr>
			<td nowrap style="width: 18%"><message:message code="country" />&nbsp;<span style="color:red;">*</span></td>
			<td style="width:28%">
				<input type="text" style="width: 150px;text-transform: uppercase" autocomplete="off" size="25" 
				onblur="fnEnterOnlyAlpha(event, this);" onkeyup="return fnEnterOnlyAlpha(event,this);" onkeypress="return fnEnterOnlyAlpha(event,this);"
				maxlength="2" value="<%=currencyRatesDailyVb.getCountry()%>" id="txtCountry" name="country" class=" x-form-text x-form-field">
				<img src="resources/themes/images/nav_screen_23.png" id="imgCountry" class="magimg" onclick="fnCountryLeBook('txtCountry', 'txtLeBook', '', '<message:message code='countryLEBook' />')" />
	        </td>
			<td nowrap style="width: 8%"><message:message code="leBook"/>&nbsp;<span style="color:red;">*</span></td>
			<td>
				<input type="text" style="width: 150px;text-transform: uppercase" autocomplete="off" size="25" 
				onkeypress="return blockNonNumbers(this, event, false, false);" onKeyUp="blockNonNumbers(this, event, false, false);" 
				maxlength="2" value="<%=currencyRatesDailyVb.getLeBook()%>" id="txtLeBook" name="leBook" class=" x-form-text x-form-field">
				<img src="resources/themes/images/nav_screen_23.png" id="imgLeBook" class="magimg" onclick="fnCountryLeBook('txtCountry', 'txtLeBook', '', '<message:message code='countryLEBook' />')" />
			</td>
		</tr>
		<tr>
			<td nowrap id="tdID"><message:message code="yearmonth" />&nbsp;<span style="color:red;">*</span></td>
			<td id="tdID">
				<input type="text" style="width: 150px; text-align: right; text-transform: uppercase" autocomplete="off" size="25" 
				 onkeypress="return blockNonNumbers(this, event, false, false);" onKeyUp="blockNonNumbers(this, event, false, false);" 
				 maxlength="6" value="<%= currencyRatesDailyVb.getYearMonth()%>" id="txtYearMonth" name="yearMonth" class=" x-form-text x-form-field">
	    	</td>
		    <td nowrap id="tdID" style="width: 8%"><message:message code="currency" />&nbsp;<span style="color:red;">*</span></td>
			<td id="tdID">
				<input type="text"  style="width:150px;text-transform: uppercase" onblur="fnEnterOnlyAlpha(event, this);" onkeyup="return fnEnterOnlyAlpha(event,this);" onkeypress="return fnEnterOnlyAlpha(event,this);"
				autocomplete="off" maxlength="3" size="25" class=" x-form-text x-form-field" value="<%=currencyRatesDailyVb.getCurrency()%>" id="txtCurrency" name="currency"/>
				<img src="resources/themes/images/nav_screen_23.png" class="magimg" onclick="fnCurrency('txtCurrency','','<message:message code='currency' />')"/>
			</td>
		</tr>
  
	    <tr> 
	         <td nowrap id="tdID"><message:message code="queryby" /></td>
			 <td id="tdID" style="padding-left: 2px">
			    <input type="radio" onClick="checkBoxDisableNo(this); hidedate()" onChange="checkBoxDisableNo(this)" style="visibility:hidden;width: 350px" name="queryby" id="tddate" checked="checked"  value="Y"/>
		        <label for="tddate"><span></span><message:message code="currency" /></label>
			    <input type="radio" onClick="checkBoxDisableYes(this); useDate()" onChange="checkBoxDisableYes(this)" style=" visibility:visible" name="queryby" id="tdCurrency"  value="N"/>
		        <label for="tdCurrency"><span></span><message:message code="date" /></label>
			 </td>
			 <td id="tdID">
			   <input type="text" readonly="readonly" style="width:150px ; visibility:hidden;background-color:white" autocomplete="off" maxlength="3" size="25"   
			   class=" x-form-text x-form-field"  id="txtdate" name="ccyRatesDate"/>
			 </td>
	   </tr>
    </tbody>
</table>
  <% if( (intRecCount >=1) || ("Clear".equalsIgnoreCase(actionType)) ){%>
  <%if("QueryResults".equalsIgnoreCase(actionType) && (ValidationUtil.isValid(currencyRatesDailyVb.getCurrency())) && !ValidationUtil.isValid(currencyRatesDailyVb.getCcyRatesDate())){ %>
	    <table class="gridView" id="demoCurrency"  style='cursor:hand !important;width:100% !important;margin: auto; text-align: center;'  width='30%' >
	    	            <thead>
	                <tr>
		                <th class="ui-state-default"id="tdDate" style="border-right:1px"nowrap><message:message code="date"/></th>
						<th class="ui-state-default"nowrap><message:message code="rate"/></th>
		            </tr>
	            </thead>
		        <tbody>
			        <%for(CurrencyRatesDailyVb dailyVb : arrListMain){ %>
			        	<tr <%if((arrListMain.size())%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>>
				    	    <td id="t" nowrap="nowrap" align="center";><%=dailyVb.getCcyRatesDate() %></td>
				    		<td id="t" nowrap="nowrap" align="center";><%=dailyVb.getRateStartMonth()%></td>	    		
				    	</tr> 
			        <%}%>
			   </tbody> 
	   </table> 
	
	<script type="text/javaScript">
		hidedate();
		document.getElementById("tddate").value="Y";
		document.getElementById("tddate").checked="checked";
		</script>
	 <%}else if("QueryResults".equalsIgnoreCase(actionType) && ValidationUtil.isValid(currencyRatesDailyVb.getCcyRatesDate())){%>
	
	    <table class="gridView" id="demoRates"  style='cursor:hand !important;width:100% !important;margin: auto; text-align: center;'  width='30%' >
	            <thead>
	                <tr>
						<th class="ui-state-default" id="tdCurrecny" nowrap><message:message code="currency" /></th>
						<th class="ui-state-default" nowrap><message:message code="rate"/></th>
		            </tr>
	           </thead>
			    <tbody>
			       <%for(CurrencyRatesDailyVb dailyVb : arrListMain){ %>
		        	<tr <%if((arrListMain.size())%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>>
		    			<td id="t" align="center"><%=dailyVb.getCurrency()%></td>
			    		<td id="t" align="center"><%=dailyVb.getRateStartMonth() %></td>	    		
			    	</tr>
			       <%}%>
				</tbody>
	</table>
	<script language="JavaScript">
		useDate();
		document.getElementById("tdCurrency").value="Y";
		document.getElementById("tdCurrency").checked="checked";
		document.getElementById('txtdate').value="<%=currencyRatesDailyVb.getCcyRatesDate()%>";
	</script>
	  <%}%>
	<%}else{%>
	    <script>
		$.msgBox({
		    title:"<message:message code='success' javaScriptEscape='true'/>",
		    content:"<message:message code='sorryNoRecordsFound' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() {}
		});
		</script>
    <%}%>
<%if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length() > 0){
		if("F".equalsIgnoreCase(strSeverity)){%>
			<script>
				actionType = '<%=currencyRatesDailyVb.getPreviousActionType()%>';
				showAlert("<message:message code='error' javaScriptEscape='true' />", "<%=strResult%>", "error", '');			
			</script>	
	   <%}else if("S".equalsIgnoreCase(strSeverity)){%>
			<script>
				$.msgBox({
				    title:"<message:message code='success' javaScriptEscape='true'/>",
				    content:"<%=strResult%>"
				});
				var limit = document.frmCurrencyRatesDaily.elements.length;
				for (i=0;i<limit;i++) {
					document.frmCurrencyRatesDaily.elements[i].disabled = true;
				}
			</script>
<%}}%>
<%if(!"Clear".equalsIgnoreCase(actionType) && ("S".equalsIgnoreCase(strSeverity))){%>
	<script language="JavaScript">
		disableKeyFields(true);
	</script>
<%}%>
	<script type="text/javascript">
	$(function () {
          $('#txtdate').datepick({
              dateFormat:"dd-mm-yyyy",
              onClose: function (dateText, inst) {
	             if(document.getElementById('txtdate').value!=''){
			        document.getElementById('txtYearMonth').value=document.getElementById('txtdate').value;
			        var mval=document.getElementById('txtYearMonth').value
			        var val=mval.split("-");
			        var mnth = val[1];
			        var yr = val[2];
			        document.getElementById('txtYearMonth').value=yr+mnth;
			     }else{
			    	var dt = new Date();
					var currentYear= dt.getFullYear();
					var currentMonth= dt.getMonth()+1;
					if(currentMonth<10){
					  document.getElementById('txtYearMonth').value = dt.getFullYear()+"0"+currentMonth  ;
					  currentYearMonth=currentYear+currentMonth;
					}
			     }
             }
            });
      });
	 document.getElementById('idPreviousActionType').value = actionType;
</script>
<div id="lightcontentreview" class="white_overlaycontentreview">
		<div class="wowwindow-controlbar">
			<div onclick="lightclosereview();" title="<message:message code="clickToClose"/>" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
			<span class="wowwindow-title"><message:message code="review" /></span>
		</div>
		<div class="slidingDivreview" style="display: block;background-color:#000;height:500px;width:560px;">
		</div>
	</div>
	<div id="fadecontentreview" class="black_overlaycontentreview"></div>
	
	
<div id="lightcontent" class="white_overlaycontent">
	<div class="wowwindow-controlbar">
		<div onclick="lightclose();" title="<message:message code="clickToClose"/>" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
		<div id="show_hide" title="<message:message code="clickToMinimize"/>" style="margin-top:5px;cursor:pointer;" class="x-tool x-tool-toggle "></div>
		<span class="wowwindow-title"><message:message code="query" /></span>
	</div>
	<div class="slidingDiv" style="display: block;background-color:#000;height:500px;width:560px;">
	</div>
</div>
<div id="fadecontent" class="black_overlaycontent"></div>
<%if (queryPopupLength>2) { %>
<script>
	if(sessionStorage.getItem("popup")!=''){
		document.getElementById('lightcontent').style.display='block';
		document.getElementById('fadecontent').style.display='block';
		$("#lightcontent").html(sessionStorage.getItem("popup"));
		$(".slidingDiv").slideToggle();
	    $(this).toggleClass("expanded");
	    if(screen.height<=768){
	    	$('.white_overlaycontent').toggleClass("expand1");
	    }else{
	    	$('.white_overlaycontent').toggleClass("expand");
	    }
	}
	</script>
	<%}%>
	</form>

<style type="text/css">
#demoCurrency_wrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner > table > thead > tr > th.ui-state-default, .ui-widget-content .ui-state-default, .ui-widget-header .ui-state-default{
	background-image: linear-gradient(rgba(99, 158, 189, 1), #004e78) !important;
}

#demoCurrency_wrapper > .dataTables_scroll > .dataTables_scrollBody{
	border-left:1px solid rgb(36,64,98) !important;
	border-bottom:1px solid rgb(36,64,98) !important;
}
#demoCurrency_wrapper > .dataTables_scroll > .dataTables_scrollHead{
 	background-color:rgb(36,64,98) !important;
}
#demoCurrency_wrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner{
 	background-color:rgb(36,64,98) !important;
 	width:100% !important;
}
#demoCurrency_wrapper{
 	width:50% !important;
}
#demoRates_wrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner > table > thead > tr > th.ui-state-default, .ui-widget-content .ui-state-default, .ui-widget-header .ui-state-default{
	background-color:rgb(36,64,98) !important;
	background-image: none !important;
}

#demoRates_wrapper > .dataTables_scroll > .dataTables_scrollBody{
	border-left:1px solid rgb(36,64,98) !important;
	border-bottom:1px solid rgb(36,64,98) !important;
}
#demoRates_wrapper > .dataTables_scroll > .dataTables_scrollHead{
 	background-color:rgb(36,64,98) !important;
}
#demoRates_wrapper > .dataTables_scroll > .dataTables_scrollHead > .dataTables_scrollHeadInner{
 	background-color:rgb(36,64,98) !important;
 	width:100% !important;
}
#demoRates_wrapper{
 	width:50% !important;
}
.dataTables_scrollBody{
	overflow-y:auto !important;
	overflow-x:hidden !important;
}

/*
 * Table styles
 */
table.gridView {
  width: 100% !important;
  margin: 0 auto;
  clear: both;
  border-collapse: separate;
  border-spacing: 0;
  /*
   * Header and footer styles
   */
  /*
   * Body styles
   */
}
table.gridView thead th,
table.gridView tfoot th {
  font-weight: bold;
}
table.gridView thead th,
table.gridView thead td {
 /* padding: 10px 18px;
  border-bottom: 1px solid #111111;*/
}
table.gridView thead th:active,
table.gridView thead td:active {
  outline: none;
}
table.gridView tfoot th,
table.gridView tfoot td {
  padding: 4px 18px 6px 18px;
  border-top: 1px solid #111111;
}
table.gridView thead .sorting_asc,
table.gridView thead .sorting_desc,
table.gridView thead .sorting {
  cursor: pointer;
  *cursor: hand;
}
table.gridView thead .sorting {
 /* background: url("../images/sort_both.png") no-repeat center right;*/
}
table.gridView thead .sorting_asc {
  /* background: url("../images/sort_asc.png") no-repeat center right;*/
}
table.gridView thead .sorting_desc {
  /* background: url("../images/sort_desc.png") no-repeat center right;*/
}
table.gridView thead .sorting_asc_disabled {
  /* background: url("../images/sort_asc_disabled.png") no-repeat center right;*/
}
table.gridView thead .sorting_desc_disabled {
  /* background: url("../images/sort_desc_disabled.png") no-repeat center right;*/
}
table.gridView tbody tr {
  background-color: white;
}
table.gridView tbody tr.selected {
  background-color: #b0bed9;
}
table.gridView tbody th,
table.gridView tbody td {
  padding: 4px 10px;
}
table.gridView th.center,
table.gridView td.center,
table.gridView td.gridViews_empty {
  text-align: center;
}
table.gridView th.right,
table.gridView td.right {
  text-align: right;
}
table.gridView.row-border tbody th, table.gridView.row-border tbody td, table.gridView.display tbody th, table.gridView.display tbody td {
  border-top: 1px solid #dddddd;
}
table.gridView.row-border tbody tr:first-child th,
table.gridView.row-border tbody tr:first-child td, table.gridView.display tbody tr:first-child th,
table.gridView.display tbody tr:first-child td {
  border-top: none;
}
table.gridView.cell-border tbody th, table.gridView.cell-border tbody td {
  border-top: 1px solid #dddddd;
  border-right: 1px solid #dddddd;
}
table.gridView.cell-border tbody tr th:first-child,
table.gridView.cell-border tbody tr td:first-child {
  border-left: 1px solid #dddddd;
}
table.gridView.cell-border tbody tr:first-child th,
table.gridView.cell-border tbody tr:first-child td {
  border-top: none;
}
table.gridView.stripe tbody tr.odd, table.gridView.display tbody tr.odd {
  background-color: #f9f9f9;
}
table.gridView.stripe tbody tr.odd.selected, table.gridView.display tbody tr.odd.selected {
  background-color: #abb9d3;
}
table.gridView.hover tbody tr:hover,
table.gridView.hover tbody tr.odd:hover,
table.gridView.hover tbody tr.even:hover, table.gridView.display tbody tr:hover,
table.gridView.display tbody tr.odd:hover,
table.gridView.display tbody tr.even:hover {
  background-color: whitesmoke;
}
table.gridView.hover tbody tr:hover.selected,
table.gridView.hover tbody tr.odd:hover.selected,
table.gridView.hover tbody tr.even:hover.selected, table.gridView.display tbody tr:hover.selected,
table.gridView.display tbody tr.odd:hover.selected,
table.gridView.display tbody tr.even:hover.selected {
  background-color: #a9b7d1;
}
table.gridView.order-column tbody tr > .sorting_1,
table.gridView.order-column tbody tr > .sorting_2,
table.gridView.order-column tbody tr > .sorting_3, table.gridView.display tbody tr > .sorting_1,
table.gridView.display tbody tr > .sorting_2,
table.gridView.display tbody tr > .sorting_3 {
  background-color: #f9f9f9;
}
table.gridView.order-column tbody tr.selected > .sorting_1,
table.gridView.order-column tbody tr.selected > .sorting_2,
table.gridView.order-column tbody tr.selected > .sorting_3, table.gridView.display tbody tr.selected > .sorting_1,
table.gridView.display tbody tr.selected > .sorting_2,
table.gridView.display tbody tr.selected > .sorting_3 {
  background-color: #acbad4;
}
table.gridView.display tbody tr.odd > .sorting_1, table.gridView.order-column.stripe tbody tr.odd > .sorting_1 {
  background-color: #f1f1f1;
}
table.gridView.display tbody tr.odd > .sorting_2, table.gridView.order-column.stripe tbody tr.odd > .sorting_2 {
  background-color: #f3f3f3;
}
table.gridView.display tbody tr.odd > .sorting_3, table.gridView.order-column.stripe tbody tr.odd > .sorting_3 {
  background-color: whitesmoke;
}
table.gridView.display tbody tr.odd.selected > .sorting_1, table.gridView.order-column.stripe tbody tr.odd.selected > .sorting_1 {
  background-color: #a6b3cd;
}
table.gridView.display tbody tr.odd.selected > .sorting_2, table.gridView.order-column.stripe tbody tr.odd.selected > .sorting_2 {
  background-color: #a7b5ce;
}
table.gridView.display tbody tr.odd.selected > .sorting_3, table.gridView.order-column.stripe tbody tr.odd.selected > .sorting_3 {
  background-color: #a9b6d0;
}
table.gridView.display tbody tr.even > .sorting_1, table.gridView.order-column.stripe tbody tr.even > .sorting_1 {
  background-color: #f9f9f9;
}
table.gridView.display tbody tr.even > .sorting_2, table.gridView.order-column.stripe tbody tr.even > .sorting_2 {
  background-color: #fbfbfb;
}
table.gridView.display tbody tr.even > .sorting_3, table.gridView.order-column.stripe tbody tr.even > .sorting_3 {
  background-color: #fdfdfd;
}
table.gridView.display tbody tr.even.selected > .sorting_1, table.gridView.order-column.stripe tbody tr.even.selected > .sorting_1 {
  background-color: #acbad4;
}
table.gridView.display tbody tr.even.selected > .sorting_2, table.gridView.order-column.stripe tbody tr.even.selected > .sorting_2 {
  background-color: #adbbd6;
}
table.gridView.display tbody tr.even.selected > .sorting_3, table.gridView.order-column.stripe tbody tr.even.selected > .sorting_3 {
  background-color: #afbdd8;
}
table.gridView.display tbody tr:hover > .sorting_1,
table.gridView.display tbody tr.odd:hover > .sorting_1,
table.gridView.display tbody tr.even:hover > .sorting_1, table.gridView.order-column.hover tbody tr:hover > .sorting_1,
table.gridView.order-column.hover tbody tr.odd:hover > .sorting_1,
table.gridView.order-column.hover tbody tr.even:hover > .sorting_1 {
  background-color: #eaeaea;
}
table.gridView.display tbody tr:hover > .sorting_2,
table.gridView.display tbody tr.odd:hover > .sorting_2,
table.gridView.display tbody tr.even:hover > .sorting_2, table.gridView.order-column.hover tbody tr:hover > .sorting_2,
table.gridView.order-column.hover tbody tr.odd:hover > .sorting_2,
table.gridView.order-column.hover tbody tr.even:hover > .sorting_2 {
  background-color: #ebebeb;
}
table.gridView.display tbody tr:hover > .sorting_3,
table.gridView.display tbody tr.odd:hover > .sorting_3,
table.gridView.display tbody tr.even:hover > .sorting_3, table.gridView.order-column.hover tbody tr:hover > .sorting_3,
table.gridView.order-column.hover tbody tr.odd:hover > .sorting_3,
table.gridView.order-column.hover tbody tr.even:hover > .sorting_3 {
  background-color: #eeeeee;
}
table.gridView.display tbody tr:hover.selected > .sorting_1,
table.gridView.display tbody tr.odd:hover.selected > .sorting_1,
table.gridView.display tbody tr.even:hover.selected > .sorting_1, table.gridView.order-column.hover tbody tr:hover.selected > .sorting_1,
table.gridView.order-column.hover tbody tr.odd:hover.selected > .sorting_1,
table.gridView.order-column.hover tbody tr.even:hover.selected > .sorting_1 {
  background-color: #a1aec7;
}
table.gridView.display tbody tr:hover.selected > .sorting_2,
table.gridView.display tbody tr.odd:hover.selected > .sorting_2,
table.gridView.display tbody tr.even:hover.selected > .sorting_2, table.gridView.order-column.hover tbody tr:hover.selected > .sorting_2,
table.gridView.order-column.hover tbody tr.odd:hover.selected > .sorting_2,
table.gridView.order-column.hover tbody tr.even:hover.selected > .sorting_2 {
  background-color: #a2afc8;
}
table.gridView.display tbody tr:hover.selected > .sorting_3,
table.gridView.display tbody tr.odd:hover.selected > .sorting_3,
table.gridView.display tbody tr.even:hover.selected > .sorting_3, table.gridView.order-column.hover tbody tr:hover.selected > .sorting_3,
table.gridView.order-column.hover tbody tr.odd:hover.selected > .sorting_3,
table.gridView.order-column.hover tbody tr.even:hover.selected > .sorting_3 {
  background-color: #a4b2cb;
}
table.gridView.no-footer {
  /*border-bottom: 1px solid #111111;*/
}

table.gridView,
table.gridView th,
table.gridView td {
  -webkit-box-sizing: content-box;
  -moz-box-sizing: content-box;
  box-sizing: content-box;
 /* border: 1px solid #CCC;*/
}

/*
 * Control feature layout
 */
.gridViews_wrapper {
  position: relative;
  clear: both;
  *zoom: 1;
  zoom: 1;
}
.gridViews_wrapper .gridViews_length {
  float: left;
}
.gridViews_wrapper .gridViews_filter {
  float: right;
  text-align: right;
}
.gridViews_wrapper .gridViews_filter input {
  margin-left: 0.5em;
}
.gridViews_wrapper .gridViews_info {
  clear: both;
  float: left;
  padding-top: 0.755em;
}
.gridViews_wrapper .gridViews_paginate {
  float: right;
  text-align: right;
  padding-top: 0.25em;
}
.gridViews_wrapper .gridViews_paginate .paginate_button {
  box-sizing: border-box;
  display: inline-block;
  min-width: 1.5em;
  padding: 0.5em 1em;
  margin-left: 2px;
  text-align: center;
  text-decoration: none !important;
  cursor: pointer;
  *cursor: hand;
  color: #333333 !important;
  border: 1px solid transparent;
}
.gridViews_wrapper .gridViews_paginate .paginate_button.current, .gridViews_wrapper .gridViews_paginate .paginate_button.current:hover {
  color: #333333 !important;
  border: 1px solid #cacaca;
  background-color: white;
  background: -webkit-gradient(linear, left top, left bottom, color-stop(0%, white), color-stop(100%, gainsboro));
  /* Chrome,Safari4+ */
  background: -webkit-linear-gradient(top, white 0%, gainsboro 100%);
  /* Chrome10+,Safari5.1+ */
  background: -moz-linear-gradient(top, white 0%, gainsboro 100%);
  /* FF3.6+ */
  background: -ms-linear-gradient(top, white 0%, gainsboro 100%);
  /* IE10+ */
  background: -o-linear-gradient(top, white 0%, gainsboro 100%);
  /* Opera 11.10+ */
  background: linear-gradient(to bottom, white 0%, gainsboro 100%);
  /* W3C */
}
.gridViews_wrapper .gridViews_paginate .paginate_button.disabled, .gridViews_wrapper .gridViews_paginate .paginate_button.disabled:hover, .gridViews_wrapper .gridViews_paginate .paginate_button.disabled:active {
  cursor: default;
  color: #666 !important;
  border: 1px solid transparent;
  background: transparent;
  box-shadow: none;
}
.gridViews_wrapper .gridViews_paginate .paginate_button:hover {
  color: white !important;
  border: 1px solid #111111;
  background-color: #585858;
  background: -webkit-gradient(linear, left top, left bottom, color-stop(0%, #585858), color-stop(100%, #111111));
  /* Chrome,Safari4+ */
  background: -webkit-linear-gradient(top, #585858 0%, #111111 100%);
  /* Chrome10+,Safari5.1+ */
  background: -moz-linear-gradient(top, #585858 0%, #111111 100%);
  /* FF3.6+ */
  background: -ms-linear-gradient(top, #585858 0%, #111111 100%);
  /* IE10+ */
  background: -o-linear-gradient(top, #585858 0%, #111111 100%);
  /* Opera 11.10+ */
  background: linear-gradient(to bottom, #585858 0%, #111111 100%);
  /* W3C */
}
.gridViews_wrapper .gridViews_paginate .paginate_button:active {
  outline: none;
  background-color: #2b2b2b;
  background: -webkit-gradient(linear, left top, left bottom, color-stop(0%, #2b2b2b), color-stop(100%, #0c0c0c));
  /* Chrome,Safari4+ */
  background: -webkit-linear-gradient(top, #2b2b2b 0%, #0c0c0c 100%);
  /* Chrome10+,Safari5.1+ */
  background: -moz-linear-gradient(top, #2b2b2b 0%, #0c0c0c 100%);
  /* FF3.6+ */
  background: -ms-linear-gradient(top, #2b2b2b 0%, #0c0c0c 100%);
  /* IE10+ */
  background: -o-linear-gradient(top, #2b2b2b 0%, #0c0c0c 100%);
  /* Opera 11.10+ */
  background: linear-gradient(to bottom, #2b2b2b 0%, #0c0c0c 100%);
  /* W3C */
  box-shadow: inset 0 0 3px #111;
}
.gridViews_wrapper .gridViews_processing {
  position: absolute;
  top: 50%;
  left: 50%;
  width: 100%;
  height: 40px;
  margin-left: -50%;
  margin-top: -25px;
  padding-top: 20px;
  text-align: center;
  font-size: 1.2em;
  background-color: white;
  background: -webkit-gradient(linear, left top, right top, color-stop(0%, rgba(255, 255, 255, 0)), color-stop(25%, rgba(255, 255, 255, 0.9)), color-stop(75%, rgba(255, 255, 255, 0.9)), color-stop(100%, rgba(255, 255, 255, 0)));
  /* Chrome,Safari4+ */
  background: -webkit-linear-gradient(left, rgba(255, 255, 255, 0) 0%, rgba(255, 255, 255, 0.9) 25%, rgba(255, 255, 255, 0.9) 75%, rgba(255, 255, 255, 0) 100%);
  /* Chrome10+,Safari5.1+ */
  background: -moz-linear-gradient(left, rgba(255, 255, 255, 0) 0%, rgba(255, 255, 255, 0.9) 25%, rgba(255, 255, 255, 0.9) 75%, rgba(255, 255, 255, 0) 100%);
  /* FF3.6+ */
  background: -ms-linear-gradient(left, rgba(255, 255, 255, 0) 0%, rgba(255, 255, 255, 0.9) 25%, rgba(255, 255, 255, 0.9) 75%, rgba(255, 255, 255, 0) 100%);
  /* IE10+ */
  background: -o-linear-gradient(left, rgba(255, 255, 255, 0) 0%, rgba(255, 255, 255, 0.9) 25%, rgba(255, 255, 255, 0.9) 75%, rgba(255, 255, 255, 0) 100%);
  /* Opera 11.10+ */
  background: linear-gradient(to right, rgba(255, 255, 255, 0) 0%, rgba(255, 255, 255, 0.9) 25%, rgba(255, 255, 255, 0.9) 75%, rgba(255, 255, 255, 0) 100%);
  /* W3C */
}
.gridViews_wrapper .gridViews_length,
.gridViews_wrapper .gridViews_filter,
.gridViews_wrapper .gridViews_info,
.gridViews_wrapper .gridViews_processing,
.gridViews_wrapper .gridViews_paginate {
  color: #333333;
}
.gridViews_wrapper .gridViews_scroll {
  clear: both;
}
.gridViews_wrapper .gridViews_scroll div.gridViews_scrollBody {
  *margin-top: -1px;
  -webkit-overflow-scrolling: touch;
}
.gridViews_wrapper .gridViews_scroll div.gridViews_scrollBody th > div.gridViews_sizing,
.gridViews_wrapper .gridViews_scroll div.gridViews_scrollBody td > div.gridViews_sizing {
  height: 0;
  overflow: hidden;
  margin: 0 !important;
  padding: 0 !important;
}
.gridViews_wrapper.no-footer .gridViews_scrollBody {
  border-bottom: 1px solid #111111;
}
.gridViews_wrapper.no-footer div.gridViews_scrollHead table,
.gridViews_wrapper.no-footer div.gridViews_scrollBody table {
  border-bottom: none;
}
.gridViews_wrapper:after {
  visibility: hidden;
  display: block;
  content: "";
  clear: both;
  height: 0;
}

@media screen and (max-width: 767px) {
  .gridViews_wrapper .gridViews_info,
  .gridViews_wrapper .gridViews_paginate {
    float: none;
    text-align: center;
  }
  .gridViews_wrapper .gridViews_paginate {
    margin-top: 0.5em;
  }
}
@media screen and (max-width: 640px) {
  .gridViews_wrapper .gridViews_length,
  .gridViews_wrapper .gridViews_filter {
    float: none;
    text-align: center;
  }
  .gridViews_wrapper .gridViews_filter {
    margin-top: 0.5em;
  }
}
.gridView td#t{
 border:1px solid #CCC;
}

div.dataTables_wrapper {
    width: auto;
    margin: 0 auto;
    border-right: 1px solid #000080;
}

div#dddd {
   	display:table-cell;
    vertical-align:middle;
    cursor:auto;
}

.dataTables_scrollBody { 
	  width: auto !important;
}
.dataTables_scrollHeadInner {
	 background-color: #ECE9D8;
}

div.dataTablePanels_wrapper {
    width: auto;
    margin: 0 auto;
}
.dataTablePanels_scrollBody { 
	border: 1px solid #CCC !important;
	  width: auto;
}
.dataTablePanels_scrollHeadInner {
	 background-color: #ECE9D8;
}
table.dataTable tbody th, table.dataTable tbody td{
	padding:0px !important;
}
.even {
    background-color: #e3f1f8 !important;
}
#gridtableID2_wrapper > .dataTables_scroll > .dataTables_scrollBody{
	border-bottom:0px !important;
}
</style>