<%@page import="com.vision.vb.FinAdjDetailsVb"%>
<%@page import="com.vision.util.ValidationUtil"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.wb.FinAdjHeadersWb"%>
<%@page import="com.vision.vb.FinAdjHeadersVb"%>
<%@page import="com.vision.vb.FinAdjPostingsVb"%>
<%@page import="com.vision.vb.FinMthBalancesVb"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.wb.FinAdjHeadersWb"%>
<%@page import="com.vision.vb.FinAdjHeadersVb"%>
<%@page import="com.vision.vb.FinAdjPostingsVb"%>
<%@page import="com.vision.vb.FinMthBalancesVb"%>
<%@page import="com.vision.vb.FinMthMappingsVb"%>
<%@page import="com.vision.vb.VisionUsersVb"%>
<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.vb.CommonVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<%@taglib uri="http://www.springframework.org/tags" prefix="message"%>
<script src="js/jquery-ui.js"></script>
<%/* JSP Variables Initialisation */
	String actionType = "Clear";
  	String strResult       = "";
  	ArrayList arrListMain  = null;
  	long intMaker           = 0;
  	int intApproveEnabling = 0;
  	int intRecCount        = 0;
  	int Ctr                = 0;
  	int currentPageTmp = 0;
  	String strSeverity = "";
  	int pageSize = 1;
  	int detailStatus = 0;
  	VisionUsersVb visionUsersVb = new VisionUsersVb();
  	String strArrFlag[]    = null;
	String strLastMove     = "NEXT";
	int intDisplaySize     = 1;
	int intPreviousCount   = 0;
	int intNextCount       = 0;
	FinAdjHeadersVb finAdjHeadersVb = null;
	FinAdjPostingsVb finAdjPostingsVb = null;
	FinAdjDetailsVb finAdjDetailsVb = new FinAdjDetailsVb();
	FinMthBalancesVb finMthBalancesVb = new FinMthBalancesVb();
	FinMthMappingsVb finMthMappingsVb = new FinMthMappingsVb();
	ArrayList<AlphaSubTabVb> finDlyAC = new ArrayList();
	ArrayList<AlphaSubTabVb> revFlagAC = new ArrayList();
	ArrayList<AlphaSubTabVb> calcPoolAC = new ArrayList();
	ArrayList days= null;
	ArrayList finAdjHeadersStatus= null;
	ArrayList finAdjSource= null;
	ArrayList finAdjReason = null;
	ArrayList finAdjDatatype= null;
	ArrayList<NumSubTabVb> finAdjHeadersStatus1 = null;
	ArrayList visionSbuArrayC= null;
	ArrayList accrualStatusArrayC= null;
	ArrayList sourceIdArrayC= null;
	ArrayList recordTypeArrayC= null;
	HttpSession httpses = request.getSession();
	NumSubTabVb vObjNumTab   = null;
	AlphaSubTabVb vObjAlphaTab = null;
	ExceptionCode exceptionCode = null;
	if(session.getAttribute("userDetails")!=null)
		visionUsersVb = (VisionUsersVb)session.getAttribute("userDetails");
 	if(request.getAttribute("queryPopupList") != null){
		arrListMain = (ArrayList)request.getAttribute("queryPopupList");
		intRecCount = arrListMain.size();
		//finAdjPostingsVb = (FinAdjHeadersVb)arrListMain.get(0);
 	}
 	if(httpses.getAttribute("pageLoadValues") != null){
		List list = (ArrayList)httpses.getAttribute("pageLoadValues");
		if (list != null && list.size()>0){
			finAdjSource = (ArrayList) list.get(1);
			finAdjReason = (ArrayList) list.get(2);
			finAdjDatatype = (ArrayList) list.get(3);
			visionSbuArrayC = (ArrayList) list.get(5);
			accrualStatusArrayC = (ArrayList) list.get(6);
			sourceIdArrayC = (ArrayList) list.get(7);
			recordTypeArrayC = (ArrayList) list.get(8);
		}		
	}
 	AlphaSubTabVb alphaSubTabVb = new AlphaSubTabVb();
	alphaSubTabVb.setDescription("Yes");
	alphaSubTabVb.setAlphaSubTab("Y");
	revFlagAC.add(alphaSubTabVb);
	alphaSubTabVb = new AlphaSubTabVb();
	alphaSubTabVb.setDescription("No");
	alphaSubTabVb.setAlphaSubTab("N");
	revFlagAC.add(alphaSubTabVb);
	AlphaSubTabVb alphaSubTabVb1 = new AlphaSubTabVb();
	alphaSubTabVb1.setDescription("Corresponding Pool");
	alphaSubTabVb1.setAlphaSubTab("C");
	calcPoolAC.add(alphaSubTabVb1);
	alphaSubTabVb1 = new AlphaSubTabVb();
	alphaSubTabVb1.setDescription("Floating Pool");
	alphaSubTabVb1.setAlphaSubTab("F");
	calcPoolAC.add(alphaSubTabVb1);
	alphaSubTabVb1 = new AlphaSubTabVb();
	alphaSubTabVb1.setDescription("No Pool");
	alphaSubTabVb1.setAlphaSubTab("N");
	calcPoolAC.add(alphaSubTabVb1);
	if(request.getAttribute("ExceptionCode")!=null){
		exceptionCode = (ExceptionCode)request.getAttribute("ExceptionCode");
		strResult = exceptionCode.getErrorMsg();
		strResult = strResult.replace("'", "");
		strResult = strResult.replace('"', ' ');
		strResult = strResult.replaceAll("  ", "");
		strResult = strResult.trim();		
		finAdjPostingsVb = (FinAdjPostingsVb)exceptionCode.getOtherInfo();
		currentPageTmp = (Integer)exceptionCode.getRequest();
		finMthBalancesVb = (FinMthBalancesVb)finAdjPostingsVb.getFinMthBalances();
		finAdjDetailsVb = (FinAdjDetailsVb)exceptionCode.getResponse();
		if(finMthBalancesVb == null){
			finMthBalancesVb = new FinMthBalancesVb();
		}
		finMthMappingsVb = (FinMthMappingsVb)finAdjPostingsVb.getFinMthMappings();
		if(finMthMappingsVb == null){
			finMthMappingsVb = new FinMthMappingsVb();
		}
		if(exceptionCode.getErrorCode() == 1){
			strSeverity = "S";
		}else{
			strSeverity = "F";
			if(strResult.indexOf("]; ORA-")>0)
				strResult = strResult.substring(0, strResult.indexOf("]; ORA-"));
		}
		actionType = exceptionCode.getActionType();
	}
 	long totalRows = finAdjPostingsVb.getTotalRows();
 	intMaker = visionUsersVb.getVisionId();
 	int index = (finAdjPostingsVb.getInternalStatus()==0 ? 1: finAdjPostingsVb.getInternalStatus());
 	String displayMessage = currentPageTmp  + " of " + finAdjPostingsVb.getTotalRows();
%>

<script>
$( "#lightcontentSelection" ).draggable({
   	    containment: "body",
   	    cursor: "move",
   	    handle:".wowwindow-controlbar"
});

function fnAppValidToSubmit(){
	var intCount =document.frm_winpopup.elements.length;
	for(var intLoop = 0; intLoop < intCount; intLoop++){
		if (document.frm_winpopup.elements[intLoop].checked == true &&
			document.frm_winpopup.elements[intLoop].disabled == false){
			return true;
			}
	}
	return false;
}
function displayDetails(varCountry, varLeBook, varYearMonth, varAdjSource, varAdjReference, highid){
	sessionStorage.setItem("CheckOperation",'NO');
	if(highid!='0'){
		$("table.display1 > tbody > tr").removeAttr('style');
		$("table.display1 > tbody > tr td a").css('color','#000');
	
	   	$("table.display1 > tbody > tr#"+highid+"").css('background-color','#29abe1');
	   	$("table.display1 > tbody > tr#"+highid+" a").css('color','#000');
	}
  	document.frmFinAdjHeaders.txtLeBook.value = varLeBook;
	document.frmFinAdjHeaders.txtYearMonth.value = varYearMonth;
	document.frmFinAdjHeaders.lstAdjSource.value = varAdjSource;
	document.frmFinAdjHeaders.txtAdjReference.value = varAdjReference;
	document.frmFinAdjHeaders.country.value = varCountry;
	sessionStorage.removeItem("popup");
	var output=document.getElementById('lightcontent').innerHTML;
	sessionStorage.setItem("popup",output);
	fnSubmitForm("queryfinAdjHeaders.html","frmFinAdjHeaders");
}
function navPage1(d){
	var index = parseInt(document.getElementById("txtInternalStatus1").value);
	var index1 = parseInt(document.getElementById("txtCurrentPageView").value);
	if(index == 0)
		index = index + 1;
	index +=d;
	index1 = index1 + d;
	refreshDataProvider(index,index1);	
}
function refreshDataProvider(start,curPage){
		document.getElementById('txtCurrentPageView').value = curPage;
		document.getElementById("txtInternalStatus1").value = start;
		var country = document.getElementById('txtCountry').value;
		var leBook = document.getElementById('txtLeBook').value;
		var supplement = document.getElementById('txtSupplement').value;
		var adjReference = document.getElementById('txtAdjReference').value;
		var adjSource = document.getElementById('lstAdjSource').value;
		var yearMonth = document.getElementById('txtYearMonth').value;
		var adjId = document.getElementById('txtAdjId').value;
		var finAdjDetailStatus = document.getElementById('txtFinAdjDetailStatus').value;
		var queryString='';
		queryString=queryString+'country='+country;
		queryString=queryString+'&leBook='+leBook;
		queryString=queryString+'&yearMonth='+yearMonth;
		queryString=queryString+'&adjReference='+adjReference;
		queryString=queryString+'&adjSource='+adjSource;
		queryString=queryString+'&adjId='+adjId;
		queryString=queryString+'&finAdjDetailsStatus='+finAdjDetailStatus;
		queryString=queryString+'&supplement='+supplement;
		queryString=queryString+'&currentPage='+curPage;
		if(ajx_req1){
	  	ajx_req1.abort();
   	}
   	queryString=queryString+'&totalRows='+document.getElementById("txtTotalRows1").value;	 
    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'queryViewfinAdjHeaders.html?'+queryString,
	 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	 	  beforeSend: function (){
         		 showProgressBar();
      	  }, complete: function (){
		          	hideProgressBar();
		        	document.getElementById('lightcontentSelection').style.display='block';
					document.getElementById('fadecontentSelection').style.display='block';	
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
     	  },
	 	   success: function(output) {
		 	 if(output!="" && output!="0"){
		 		$('#lightcontentSelection').html(output);
		      }else{
		 		  $('#lightcontentSelection').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/></p>');
		      }
 			}
	  }); 
}
function fnClose(){
	$('#commonOverlay').remove();
	document.getElementById('lightcontentSelection').style.display='none';
	document.getElementById('fadecontentSelection').style.display='none';
}
$(document).ready(function() {
	if(actionType=='Clear'){
		sessionStorage.setItem("popup",'');
		sessionStorage.setItem("popupSelection",'');
	}
	var cen=$('#center').parent().height();
	var divCen=cen-(155)+"px";
	$('#innerDiv').css('height',divCen);
});
</script>

<div class="wowwindow-controlbar">
	<div class="close" title="<message:message code="clickToClose"/>" style="cursor:pointer;margin-top:5px;" onClick="fnClose();"></div>
	<div class="wowwindow-title"><th class="ui-state-default" nowrap><message:message code="finAdjHeadersView"/></th></div>
 </div>
<div class="slidingDivSelection" style="display: block;height: 500px;width: 100% !important;border:none !important;height: 100%;position: 5px;overflow: auto;padding-top:0px !important;">
	<div id="innerDiv" style="height: 470px;overflow: auto;">
		<FORM NAME="frm_winpopup" METHOD="POST" id="frm_winpopup">
				<!-- Pagination Purpose -->
				<input type="hidden" name="currentPage" id="txtCurrentPageView" value="<%=currentPageTmp%>"/>
				<input type="hidden" name="totalRows" id="txtTotalRows1" value="<%=finAdjPostingsVb.getTotalRows()%>"/>
				<input type="hidden" name="internalStatus" id="txtInternalStatus1" value="<%=finAdjPostingsVb.getInternalStatus()%>"/>
				<input type="hidden" name="txtRecodCount" value="<%=intRecCount%>"/>

				<!-- Query Based on main page fields -->
				<input type="hidden" name="country" value="<%=finAdjPostingsVb.getCountry()%>"/>
				<input type="hidden" name="leBook" value="<%=finAdjPostingsVb.getLeBook()%>"/>
				<input type="hidden" name="yearMonth" value="<%=finAdjPostingsVb.getYearMonth()%>"/>
				<input type="hidden" name="adjSource" value="<%=finAdjPostingsVb.getAdjSource()%>"/>
				<input type="hidden" name="finAdjDetailsStatus" id="txtFinAdjDetailStatus" value="<%=finAdjDetailsVb.getFinAdjDetailsStatus()%>"/>
				<%-- <input type="hidden" name="customerId" value="<%=finAdjPostingsVb.getAdjReference()%>"/> --%>

	
	<div style="height:620px">
	<% if (totalRows > 1){%>
	<table border="0" id="tableID" width="100%" cellspacing=0 style="font-family:Arial;font-weight:bold;font-size:12px;">
   	<tr class="row1">
    	<td width="90%" style="visibility: visible;color:#000;" >
     	<message:message code="displayingRecords" /> <%=displayMessage%>
    	</td>
    	<%if(currentPageTmp > 1){%>
    		<td width="100" class="rgt" style="visibility:visible;cursor: pointer;" >
    		<img id = "imgprevious" onclick="navPage1(-1)" src="images/prev_on.gif" title="<message:message code="clickToMovePrevious" />" style="cursor:hand;">
    		</td>
    	<%}else{%>
    		<td width="100" class="rgt" style="visibility:visible;" >
    		<img id = "imgprevious" onclick="" src="images/prev_off.gif" title="" >
    		</td>
    	<%}if ((currentPageTmp) < totalRows){%>
    		<td width="100" class="left" style="visibility:visible; cursor: pointer;" >
    		<img id = "imgprevious" onclick="navPage1(1);" src="images/next_on.gif" 
    		title="<message:message code="clickToMoveNext" />" style="cursor:hand;">
    		</td>
    	<%}else{%>
    		<td width="100" class="left" style="visibility:visible;" >
    		<img id = "imgprevious" onclick="" src="images/next_off.gif" title="" >
    		</td>
    	<%}if (totalRows > intDisplaySize)
    		totalRows = intDisplaySize ;%>
   </tr>
   <tr>
			<td colspan="6" id="tdID"><div id="hrcol"></div></td>
	</tr>
 </table>
<%}%>
<table id="tableID" width="100%">
		    		 
	<tbody>
	<tr>
	
		<td nowrap id="tdID"><message:message code="yearMonth" />&nbsp;<span style="color:red;">*</span></td>
		 <td id="tdID">
			<input type="text" style="width: 180px;text-align:right" autocomplete="off" size="25"  disabled="disabled"
			maxlength="6"  value="<%=finAdjPostingsVb.getYearMonth()%>"  id="txtYearMonth" name="yearMonth" class=" x-form-text x-form-field">
		</td>
		
		<td nowrap id="tdID"><message:message code="country" />&nbsp;<span style="color:red;">*</span></td>
		 <td id="tdID">
			<input type="text" style="width: 300px;text-transform: uppercase;" autocomplete="off" size="25" disabled="disabled"
			onblur="fnEnterOnlyAlpha(event, this);" onkeyup="return fnEnterOnlyAlpha(event,this);" onkeypress="return fnEnterOnlyAlpha(event,this);"
			maxlength="2" value="<%=finAdjPostingsVb.getCountry()%>" id="txtCountry" name="country" class=" x-form-text x-form-field">
		</td>
		
		<td nowrap id="tdID"><message:message code="leBook" />&nbsp;<span style="color:red;">*</span></td>
		 <td id="tdID">
			<input type="text" style="width: 180px;text-transform: uppercase" autocomplete="off" size="25" disabled="disabled"
			onkeypress="return blockNonNumbers(this, event, false, false);" onKeyUp="blockNonNumbers(this, event, false, false);"
			maxlength="2" value="<%=finAdjPostingsVb.getLeBook()%>" id="txtLeBook" name="leBook" class=" x-form-text x-form-field">
		</td>
	</tr>     
	
	<tr>
		<td nowrap id="tdID"><message:message code="adjustmentSource" />&nbsp;<span style="color:red;">*</span></td>
		<td nowrap id="tdID">
	       <select class='chosen-select' name="adjSource" id="lstAdjSourceView" style="width:188px;"  disabled="true" >
	       <option value="-1"><message:message code="select" /></option>
	       <% for (Ctr = 0; Ctr < finAdjSource.size(); Ctr++){
	    	   vObjAlphaTab = (AlphaSubTabVb) finAdjSource.get(Ctr);
				
				if (finAdjPostingsVb.getAdjSource().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
				<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}else{%>
				<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}}%>
				</select>
		</td>
	</tr>   
	        
	<tr>
	
		<td nowrap id="tdID"><message:message code="adjustmentReference" />&nbsp;<span style="color:red;">*</span></td>
		 <td id="tdID">
			<input type="text" style="width: 180px" autocomplete="off" size="25"  disabled="disabled"
			maxlength="6"  value="<%=finAdjPostingsVb.getAdjReference()%>"  id="txtAdjReference" name="adjReference" class=" x-form-text x-form-field">
		</td>
		
		<td nowrap id="tdID"><message:message code="adjustmentId" />&nbsp;<span style="color:red;">*</span></td>
		 <td id="tdID">
			<input type="text" style="width: 300px;text-transform: uppercase;text-align: right" autocomplete="off" size="25" disabled="disabled"
			onblur="fnEnterOnlyAlpha(event, this);" onkeyup="return fnEnterOnlyAlpha(event,this);" onkeypress="return fnEnterOnlyAlpha(event,this);"
			maxlength="2" value="<%=finAdjPostingsVb.getAdjId()%>" id="txtAdjId" name="adjId" class=" x-form-text x-form-field">
		</td>
		
		<td nowrap id="tdID"><message:message code="supplement" /></td>
		 <td id="tdID">
			<input type="text" style="width: 180px;" autocomplete="off" size="25" disabled="disabled"
			onkeypress="return blockNonNumbers(this, event, false, false);" onKeyUp="blockNonNumbers(this, event, false, false);"
			maxlength="2" value="<%=finAdjPostingsVb.getSupplement()%>" id="txtSupplement" name="supplement" class=" x-form-text x-form-field">
		</td>
	</tr>     
	
	<tr>
		<td colspan="6" id="tdID"><div id="hrcol"></div></td>
	</tr>
	
	<tr>
		<td nowrap id="tdID" style="font-weight: bold;color: #29abe1 !important;"><message:message code="postings" /></td>
	<tr>
	
	<tr>
		<td nowrap id="tdID"><message:message code="sequenceFA" />&nbsp;<span style="color:red;">*</span></td>
		 <td id="tdID">
			<input type="text" style="width: 180px;text-align: right" autocomplete="off" size="25"  disabled="disabled"
			maxlength="6"  value="<%=finAdjPostingsVb.getSequenceFa()%>"  id="txtSequenceFa" name="sequenceFa" class=" x-form-text x-form-field">
		</td>
		
		<td nowrap id="tdID"><message:message code="sequenceFM" /></td>
		 <td id="tdID">
			<input type="text" style="width: 300px;text-transform: uppercase;text-align: right" autocomplete="off" size="25" disabled="disabled"
			onblur="fnEnterOnlyAlpha(event, this);" onkeyup="return fnEnterOnlyAlpha(event,this);" onkeypress="return fnEnterOnlyAlpha(event,this);"
			maxlength="2" value="<%=finAdjPostingsVb.getSequenceFm()!=null?finAdjPostingsVb.getSequenceFm():""%>" id="txtSequenceFm" name="sequenceFm" class=" x-form-text x-form-field">
		</td>
		
		<td nowrap id="tdID"><message:message code="reversal" /></td>
		<td id="tdID">
			<select disabled=true class="chosen-select"  name="reversalFlag" id="lstReversalFlagView" style="width:188px;">
		
	       <option value="-1"><message:message code="select" /></option>
	       <% for (Ctr = 0; Ctr < revFlagAC.size(); Ctr++){
				vObjAlphaTab = (AlphaSubTabVb) revFlagAC.get(Ctr);
				if (finAdjPostingsVb.getReversalPosting().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
				<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}else{%>
				<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}}%>
				</select>
		</td>
		
	</tr>     
	 	
	<tr>
	
		<td nowrap id="tdID"><message:message code="ContractId" /></td>
		 <td id="tdID">
			<input type="text" style="width: 180px" autocomplete="off" size="25"  disabled="disabled"
			maxlength="6"  value="<%=finAdjPostingsVb.getContractId()!=null?finAdjPostingsVb.getContractId():""%>"  id="txtContractId" name="contractId" class=" x-form-text x-form-field">
		</td>
		
		<td nowrap id="tdID"><message:message code="officeAccount" /></td>
		 <td id="tdID">
			<input type="text" style="width: 300px;text-transform: uppercase;" autocomplete="off" size="25" disabled="disabled"
			onblur="fnEnterOnlyAlpha(event, this);" onkeyup="return fnEnterOnlyAlpha(event,this);" onkeypress="return fnEnterOnlyAlpha(event,this);"
			maxlength="2" value="<%=finAdjPostingsVb.getOfficeAccount()!=null?finAdjPostingsVb.getOfficeAccount():""%>" id="txtOfficeAccount" name="officeAccount" class=" x-form-text x-form-field">
		</td>
	</tr>
	
	<tr>
	
		<td nowrap id="tdID"><message:message code="CustomerId" /></td>
		 <td id="tdID">
			<input type="text" style="width: 180px" autocomplete="off" size="25"  disabled="disabled"
			maxlength="6"  value="<%=finAdjPostingsVb.getCustomerId()!=null?finAdjPostingsVb.getCustomerId():""%>"  id="txtCustomerId" name="customerId" class=" x-form-text x-form-field">
		</td>
		
		<td nowrap id="tdID"><message:message code="description" /></td>
		 <td id="tdID">
			<input type="text" style="width: 300px;text-transform: uppercase;" autocomplete="off" size="25" disabled="disabled"
			onblur="fnEnterOnlyAlpha(event, this);" onkeyup="return fnEnterOnlyAlpha(event,this);" onkeypress="return fnEnterOnlyAlpha(event,this);"
			maxlength="2" value="<%=finAdjPostingsVb.getCustomerName()!=null?finAdjPostingsVb.getCustomerName():""%>" id="txtCustomerName" name="customerName" class=" x-form-text x-form-field">
		</td>
	</tr>
	
	<tr>
	
		<td nowrap id="tdID"><message:message code="customerIdMgt" /></td>
		 <td id="tdID">
			<input type="text" style="width: 180px" autocomplete="off" size="25"  disabled="disabled"
			maxlength="6"  value="<%=finAdjPostingsVb.getCustomerIdMgt()!=null?finAdjPostingsVb.getCustomerIdMgt():""%>"  id="txtCustomerIdMgt" name="customerIdMgt" class=" x-form-text x-form-field">
		</td>
		
		<td nowrap id="tdID"><message:message code="description" /></td>
		 <td id="tdID">
			<input type="text" style="width: 300px;text-transform: uppercase;" autocomplete="off" size="25" disabled="disabled"
			onblur="fnEnterOnlyAlpha(event, this);" onkeyup="return fnEnterOnlyAlpha(event,this);" onkeypress="return fnEnterOnlyAlpha(event,this);"
			maxlength="2" value="<%=finAdjPostingsVb.getCustomerNameMgt()!=null?finAdjPostingsVb.getCustomerNameMgt():""%>" id="txtCustomerNameMgt" name="customerNameMgt" class=" x-form-text x-form-field">
		</td>
	</tr>
	
	<tr>
	
		<td nowrap id="tdID"><message:message code="bsGL" /></td>
		 <td id="tdID">
			<input type="text" style="width: 180px" autocomplete="off" size="25"  disabled="disabled"
			maxlength="6"  value="<%=finAdjPostingsVb.getBsGl()!=null?finAdjPostingsVb.getBsGl():""%>"  id="txtBsGl" name="bsGl" class=" x-form-text x-form-field">
		</td>
		
		<td nowrap id="tdID"><message:message code="description" /></td>
		 <td id="tdID">
			<input type="text" style="width: 300px;text-transform: uppercase;" autocomplete="off" size="25" disabled="disabled"
			onblur="fnEnterOnlyAlpha(event, this);" onkeyup="return fnEnterOnlyAlpha(event,this);" onkeypress="return fnEnterOnlyAlpha(event,this);"
			maxlength="2" value="<%=finAdjPostingsVb.getBsGlDesc()!=null?finAdjPostingsVb.getBsGlDesc():""%>" id="txtBsGlDesc" name="bsGlDesc" class=" x-form-text x-form-field">
		</td>
		
		<td nowrap id="tdID"><message:message code="poolCode" /></td>
		 <td id="tdID">
			<input type="text" style="width: 180px;text-transform: uppercase" autocomplete="off" size="25" disabled="disabled"
			onkeypress="return blockNonNumbers(this, event, false, false);" onKeyUp="blockNonNumbers(this, event, false, false);"
			maxlength="2" value="<%=finAdjPostingsVb.getPoolCode()!=null?finAdjPostingsVb.getPoolCode():""%>" id="txtPoolCode" name="poolCode" class=" x-form-text x-form-field">
		</td>
	</tr>     
	
	<tr>
	
		<td nowrap id="tdID"><message:message code="plGL" /></td>
		 <td id="tdID">
			<input type="text" style="width: 180px" autocomplete="off" size="25"  disabled="disabled"
			maxlength="6"  value="<%=finAdjPostingsVb.getPlGl()!=null?finAdjPostingsVb.getPlGl():""%>"  id="txtPlGl" name="plGl" class=" x-form-text x-form-field">
		</td>
		
		<td nowrap id="tdID"><message:message code="description" /></td>
		 <td id="tdID">
			<input type="text" style="width: 300px;text-transform: uppercase;" autocomplete="off" size="25" disabled="disabled"
			onblur="fnEnterOnlyAlpha(event, this);" onkeyup="return fnEnterOnlyAlpha(event,this);" onkeypress="return fnEnterOnlyAlpha(event,this);"
			maxlength="2" value="<%=finAdjPostingsVb.getPlGlDesc()!=null?finAdjPostingsVb.getPlGlDesc():""%>" id="txtPlGlDesc" name="plGlDesc" class=" x-form-text x-form-field">
		</td>
	</tr>
	
	<tr>
	
		<td nowrap id="tdID"><message:message code="glEnrichId" /></td>
		 <td id="tdID">
			<input type="text" style="width: 180px" autocomplete="off" size="25"  disabled="disabled"
			maxlength="6"  value="<%=finAdjPostingsVb.getGlEnrichId()!=null?finAdjPostingsVb.getGlEnrichId():""%>"  id="txtGlEnrichId" name="glEnrichId" class=" x-form-text x-form-field">
		</td>
		
		<td nowrap id="tdID"><message:message code="description" /></td>
		 <td id="tdID">
			<input type="text" style="width: 300px;text-transform: uppercase;" autocomplete="off" size="25" disabled="disabled"
			onblur="fnEnterOnlyAlpha(event, this);" onkeyup="return fnEnterOnlyAlpha(event,this);" onkeypress="return fnEnterOnlyAlpha(event,this);"
			maxlength="2" value="<%=finAdjPostingsVb.getGlEnrichIdDesc()!=null?finAdjPostingsVb.getGlEnrichIdDesc():""%>" id="txtGlEnrichIdDesc" name="glEnrichIdDesc" class=" x-form-text x-form-field">
		</td>
		
		<td nowrap id="tdID"><message:message code="originalOUC" /></td>
		 <td id="tdID">
			<input type="text" style="width: 180px;text-transform: uppercase" autocomplete="off" size="25" disabled="disabled"
			onkeypress="return blockNonNumbers(this, event, false, false);" onKeyUp="blockNonNumbers(this, event, false, false);"
			maxlength="2" value="<%=finAdjPostingsVb.getOriginalOuc()!=null?finAdjPostingsVb.getOriginalOuc():""%>" id="txtOriginalOuc" name="originalOuc" class=" x-form-text x-form-field">
		</td>
	</tr>     
	
	<tr>
	
		<td nowrap id="tdID"><message:message code="visionOuc" /></td>
		 <td id="tdID">
			<input type="text" style="width: 180px" autocomplete="off" size="25"  disabled="disabled"
			maxlength="6"  value="<%=finAdjPostingsVb.getVisionOuc()!=null?finAdjPostingsVb.getVisionOuc():""%>"  id="txtVisionOuc" name="visionOuc" class=" x-form-text x-form-field">
		</td>
		
		<td nowrap id="tdID"><message:message code="description" /></td>
		 <td id="tdID">
			<input type="text" style="width: 300px;text-transform: uppercase;" autocomplete="off" size="25" disabled="disabled"
			onblur="fnEnterOnlyAlpha(event, this);" onkeyup="return fnEnterOnlyAlpha(event,this);" onkeypress="return fnEnterOnlyAlpha(event,this);"
			maxlength="2" value="<%=finAdjPostingsVb.getVisionOucDesc()!=null?finAdjPostingsVb.getVisionOucDesc():""%>" id="txtVisionOucDesc" name="visionOucDesc" class=" x-form-text x-form-field">
		</td>
		
		<td nowrap id="tdID"><message:message code="visionSBU" /></td>
		<td id="tdID">
	       <select class='chosen-select'  name="visionSbu" id="lstVisionSbu" style="width:188px;" disabled="true">
	       <option value="-1"><message:message code="select"/></option>
	      <% for (Ctr = 0; Ctr < visionSbuArrayC.size(); Ctr++){
				vObjAlphaTab = (AlphaSubTabVb) visionSbuArrayC.get(Ctr);
				if(ValidationUtil.isValid(finAdjPostingsVb.getVisionSbu())){
				if (finAdjPostingsVb.getVisionSbu().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
				<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}}else{%>
				<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
			<%}}%>
				</select>
		</td>
	</tr>     
	
	
	
	<tr>
	
		<td nowrap id="tdID"><message:message code="accountOfficer" /></td>
		 <td id="tdID">
			<input type="text" style="width: 180px" autocomplete="off" size="25"  disabled="disabled"
			maxlength="6"  value="<%=finAdjPostingsVb.getAccountOfficer()!=null?finAdjPostingsVb.getAccountOfficer():""%>"  id="txtAccountOfficer" name="accountOfficer" class=" x-form-text x-form-field">
		</td>
		
		<td nowrap id="tdID"><message:message code="description" /></td>
		 <td id="tdID">
			<input type="text" style="width: 300px;text-transform: uppercase;" autocomplete="off" size="25" disabled="disabled"
			onblur="fnEnterOnlyAlpha(event, this);" onkeyup="return fnEnterOnlyAlpha(event,this);" onkeypress="return fnEnterOnlyAlpha(event,this);"
			maxlength="2" value="<%=finAdjPostingsVb.getAccountOfficerName()!=null?finAdjPostingsVb.getAccountOfficerName():""%>" id="txtAccountOfficerName" name="accountOfficerName" class=" x-form-text x-form-field">
		</td>
		
		<td nowrap id="tdID"><message:message code="costCenter" /></td>
		 <td id="tdID">
			<input type="text" style="width: 180px;text-transform: uppercase" autocomplete="off" size="25" disabled="disabled"
			onkeypress="return blockNonNumbers(this, event, false, false);" onKeyUp="blockNonNumbers(this, event, false, false);"
			maxlength="2" value="<%=finAdjPostingsVb.getCostCenter()!=null?finAdjPostingsVb.getCostCenter():""%>" id="txtCostCenter" name="costCenter" class=" x-form-text x-form-field">
		</td>
	</tr>     
	
	<tr>
	
		<td nowrap id="tdID"><message:message code="currency" /></td>
		 <td id="tdID">
			<input type="text" style="width: 180px" autocomplete="off" size="25"  disabled="disabled"
			maxlength="6"  value="<%=finAdjPostingsVb.getCurrency()!=null?finAdjPostingsVb.getCurrency():""%>"  id="txtCurrency" name="currency" class=" x-form-text x-form-field">
		</td>
		
		<td nowrap id="tdID"><message:message code="misCurrencyMIS" /></td>
		 <td id="tdID">
			<input type="text" style="width: 300px;text-transform: uppercase;" autocomplete="off" size="25" disabled="disabled"
			onblur="fnEnterOnlyAlpha(event, this);" onkeyup="return fnEnterOnlyAlpha(event,this);" onkeypress="return fnEnterOnlyAlpha(event,this);"
			maxlength="2" value="<%=finAdjPostingsVb.getMisCurrency()!=null?finAdjPostingsVb.getMisCurrency():""%>" id="txtMisCurrency" name="misCurrency" class=" x-form-text x-form-field">
		</td>
		
		<td nowrap id="tdID"><message:message code="accrualStatus" /></td>
		<td id="tdID">
	       <select class='chosen-select' name="accrualStatus" id="lstAccrualStatus" style="width:188px;" disabled="true">
	       <option value="-1"><message:message code="select"/></option>
	    <% for (Ctr = 0; Ctr < accrualStatusArrayC.size(); Ctr++){
				vObjNumTab = (NumSubTabVb) accrualStatusArrayC.get(Ctr);
				if(ValidationUtil.isValid(finAdjPostingsVb.getAccrualStatus())){
				if (Integer.parseInt(finAdjPostingsVb.getAccrualStatus()) == vObjNumTab.getNumSubTab()){%>
				<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
				<%}}else{%>
				<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
				<%}}%>
				</select>
		</td>
	</tr>     
	
	
	<tr>
	
		<td nowrap id="tdID"><message:message code="creditLine" /></td>
		 <td id="tdID">
			<input type="text" style="width: 180px" autocomplete="off" size="25"  disabled="disabled"
			maxlength="6"  value="<%=finAdjPostingsVb.getCreditLine()!=null?finAdjPostingsVb.getCreditLine():""%>"  id="txtCreditLine" name="creditLine" class=" x-form-text x-form-field">
		</td>
		
		<td nowrap id="tdID"><message:message code="sourceId" /></td>
		<td id="tdID">
	       <select class='chosen-select' name="sourceId" id="lstSourceId" style="width:308px;" disabled="true">
	       <option value="-1"><message:message code="select"/></option>
	      <% for (Ctr = 0; Ctr < sourceIdArrayC.size(); Ctr++){
				vObjNumTab = (NumSubTabVb) sourceIdArrayC.get(Ctr);
				if(ValidationUtil.isValid(finAdjPostingsVb.getSourceId())){
				if (Integer.parseInt(finAdjPostingsVb.getSourceId()) == vObjNumTab.getNumSubTab()){%>
				<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
				<%}}else{%>
				<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
				<%}}%>
				</select>
		</td>
		
		<td nowrap id="tdID"><message:message code="recordType" /></td>
		<td id="tdID">
	       <select class='chosen-select' name="recordType" id="lstRecordType" style="width:188px;" disabled="true">
	       <option value="-1"><message:message code="select"/></option>
	       <% for (Ctr = 0; Ctr < recordTypeArrayC.size(); Ctr++){
				vObjNumTab = (NumSubTabVb) recordTypeArrayC.get(Ctr);
				if(ValidationUtil.isValid(finAdjPostingsVb.getRecordType())){
				if (Integer.parseInt(finAdjPostingsVb.getRecordType()) == vObjNumTab.getNumSubTab()){%>
				<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
				<%}}else{%>
				<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
				<%}}%>
				</select>
		</td>
	</tr>    
	
	<tr>
	
		<td nowrap id="tdID"><message:message code="finAttr1" /></td>
		 <td id="tdID">
			<input type="text" style="width: 180px" autocomplete="off" size="25"  disabled="disabled"
			maxlength="6"  value="<%=finAdjPostingsVb.getFinancialAttribute1()!=null?finAdjPostingsVb.getFinancialAttribute1():""%>"  id="txtFinancialAttribute1" name="financialAttribute1" class=" x-form-text x-form-field">
		</td>
		
		<td nowrap id="tdID"><message:message code="finAttr2" /></td>
		 <td id="tdID">
			<input type="text" style="width: 300px;text-transform: uppercase;" autocomplete="off" size="25" disabled="disabled"
			onblur="fnEnterOnlyAlpha(event, this);" onkeyup="return fnEnterOnlyAlpha(event,this);" onkeypress="return fnEnterOnlyAlpha(event,this);"
			maxlength="2" value="<%=finAdjPostingsVb.getFinancialAttribute2()!=null?finAdjPostingsVb.getFinancialAttribute2():""%>" id="txtFinancialAttribute2" name="financialAttribute2" class=" x-form-text x-form-field">
		</td>
		
		<td nowrap id="tdID"><message:message code="finAttr3" /></td>
		 <td id="tdID">
			<input type="text" style="width: 180px;text-transform: uppercase" autocomplete="off" size="25" disabled="disabled"
			onkeypress="return blockNonNumbers(this, event, false, false);" onKeyUp="blockNonNumbers(this, event, false, false);"
			maxlength="2" value="<%=finAdjPostingsVb.getFinancialAttribute3()!=null?finAdjPostingsVb.getFinancialAttribute3():""%>" id="txtFinancialAttribute3" name="financialAttribute3" class=" x-form-text x-form-field">
		</td>
	</tr>
	
	<tr>
			<td colspan="6" id="tdID"><div id="hrcol"></div></td>
	</tr>      
	
	<tr>
	
		<td nowrap id="tdID"><message:message code="valueDate" /></td>
		 <td id="tdID">
			<input type="text" style="width: 180px;background-color: #D1D1E0 !important;" autocomplete="off" size="25"  disabled="disabled"
			maxlength="6"  value="<%=finAdjPostingsVb.getValueDate()!=null?finAdjPostingsVb.getValueDate():""%>"  id="txtValueDate" name="valueDate" class=" x-form-text x-form-field">
		</td>
		
		<td nowrap id="tdID"><message:message code="associatedGL" /></td>
		 <td id="tdID">
			<input type="text" style="width: 300px;text-transform: uppercase;" autocomplete="off" size="25" disabled="disabled"
			onblur="fnEnterOnlyAlpha(event, this);" onkeyup="return fnEnterOnlyAlpha(event,this);" onkeypress="return fnEnterOnlyAlpha(event,this);"
			maxlength="2" value="<%=finAdjPostingsVb.getAssociatedGl()!=null?finAdjPostingsVb.getAssociatedGl():""%>" id="txtAssociatedGl" name="associatedGl" class=" x-form-text x-form-field">
		</td>
		
		<td nowrap id="tdID"><message:message code="interestRate" /></td>
		 <td id="tdID">
			<input type="text" style="width: 180px;text-transform: uppercase;text-align: right" autocomplete="off" size="25" disabled="disabled"
			onkeypress="return blockNonNumbers(this, event, false, false);" onKeyUp="blockNonNumbers(this, event, false, false);"
			maxlength="2" value="<%=finAdjPostingsVb.getInterestRate()!=null?finAdjPostingsVb.getInterestRate():""%>" id="txtInterestRate" name="interestRate" class=" x-form-text x-form-field">
		</td>
	</tr>     
	
	<tr>
	
		<td nowrap id="tdID"><message:message code="calcPool" /></td>
		<td id="tdID">
	       <select class='chosen-select' name="status" id="lstStatusView" style="width:188px;" disabled="true">
	       <option value="-1"><message:message code="select"/></option>
	      <% for (Ctr = 0; Ctr < calcPoolAC.size(); Ctr++){
				vObjAlphaTab = (AlphaSubTabVb) calcPoolAC.get(Ctr);
				if(ValidationUtil.isValid(finAdjPostingsVb.getCalcPool())){
				if (finAdjPostingsVb.getCalcPool().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
				<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
				<%}}else{%>
				<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
			<%}}%>
				</select>
		</td>
		
		<td nowrap id="tdID"><message:message code="calcPoolRate" /></td>
		 <td id="tdID">
			<input type="text" style="width: 300px;text-transform: uppercase;" autocomplete="off" size="25" disabled="disabled"
			onblur="fnEnterOnlyAlpha(event, this);" onkeyup="return fnEnterOnlyAlpha(event,this);" onkeypress="return fnEnterOnlyAlpha(event,this);"
			maxlength="2" value="<%=finAdjPostingsVb.getCalcPoolRate()!=null?finAdjPostingsVb.getCalcPoolRate():""%>" id="txtCalcPoolRate" name="calcPoolRate" class=" x-form-text x-form-field">
		</td>

	</tr>     
	
	<tr>
			<td colspan="6" id="tdID"><div id="hrcol"></div></td>
	</tr>   
	
	<tr>
	
	<tr>
		<td nowrap id="tdID" style="font-weight: bold;color: #29abe1 !important;"><message:message code="adjustmentAmountsinLCY" /></td>
		<%if(exceptionCode.getErrorCode() == 1){
			if(finAdjDetailsVb.getFinAdjDetailsStatus() == 40){%>
			<td nowrap id="tdID" style="font-weight: bold; color: blue; text-align: left;"><message:message code="authorisedAndPosted" /></td>
			<%}else{%>
				<td nowrap id="tdID" style="font-weight: bold; color: blue; text-align: left;"><message:message code="unauthorised"/></td>
		<%}}%>
	<tr>
	
		<td nowrap id="tdID"><message:message code="eopBalance" /></td>
		 <td id="tdID">
			<input type="text" style="width: 180px;text-align:right" autocomplete="off" size="25"  disabled="disabled"
			maxlength="6"  value="<%=finAdjPostingsVb.getEopBalanceLcy()%>"  id="txtEopBalanceLcy" name="eopBalanceLcy" class=" x-form-text x-form-field">
		</td>
		
		<td nowrap id="tdID"><message:message code="profit/loss" /></td>
		 <td id="tdID">
			<input type="text" style="width: 300px;text-transform: uppercase;text-align:right" autocomplete="off" size="25" disabled="disabled"
			onblur="fnEnterOnlyAlpha(event, this);" onkeyup="return fnEnterOnlyAlpha(event,this);" onkeypress="return fnEnterOnlyAlpha(event,this);"
			maxlength="2" value="<%=finAdjPostingsVb.getProfitLossLcy()%>" id="txtProfitLossLcy" name="profitLossLcy" class=" x-form-text x-form-field">
		</td>
		
		<td nowrap id="tdID"><message:message code="rac" /></td>
		 <td id="tdID">
			<input type="text" style="width: 180px;text-transform: uppercase;text-align:right" autocomplete="off" size="25" disabled="disabled"
			onkeypress="return blockNonNumbers(this, event, false, false);" onKeyUp="blockNonNumbers(this, event, false, false);"
			maxlength="2" value="<%=finAdjPostingsVb.getReserveAssetCostLcy()%>" id="txtReserveAssetCostLcy" name="reserveAssetCostLcy" class=" x-form-text x-form-field">
		</td>
	</tr>     
	
	<tr>
	
		<td nowrap id="tdID"><message:message code="avgDr" /></td>
		 <td id="tdID">
			<input type="text" style="width: 180px;text-align:right" autocomplete="off" size="25"  disabled="disabled"
			maxlength="6"  value="<%=finAdjPostingsVb.getAvgBalanceDrLcy()%>"  id="txtAvgBalanceDrLcy" name="avgBalanceDrLcy" class=" x-form-text x-form-field">
		</td>
		
		<td nowrap id="tdID"><message:message code="floatingPoolDr" /></td>
		 <td id="tdID">
			<input type="text" style="width: 300px;text-align:right" autocomplete="off" size="25" disabled="disabled"
			onblur="fnEnterOnlyAlpha(event, this);" onkeyup="return fnEnterOnlyAlpha(event,this);" onkeypress="return fnEnterOnlyAlpha(event,this);"
			maxlength="2" value="<%=finAdjPostingsVb.getFloatingPoolCrLcy()%>" id="txtFloatingPoolCrLcy" name="floatingPoolCrLcy" class=" x-form-text x-form-field">
		</td>
		
		<td nowrap id="tdID"><message:message code="corresPoolDr" /></td>
		 <td id="tdID">
			<input type="text" style="width: 180px;text-align:right" autocomplete="off" size="25" disabled="disabled"
			onkeypress="return blockNonNumbers(this, event, false, false);" onKeyUp="blockNonNumbers(this, event, false, false);"
			maxlength="2" value="<%=finAdjPostingsVb.getCorresPoolDrLcy()%>" id="txtCorresPoolDrLcy" name="corresPoolDrLcy" class=" x-form-text x-form-field">
		</td>
	</tr>     
	
	<tr>
	
		<td nowrap id="tdID"><message:message code="avgCr" /></td>
		 <td id="tdID">
			<input type="text" style="width: 180px;text-align:right" autocomplete="off" size="25"  disabled="disabled"
			maxlength="6"  value="<%=finAdjPostingsVb.getAvgBalanceCrLcy()%>"  id="txtAvgBalanceCrLcy" name="avgBalanceCrLcy" class=" x-form-text x-form-field">
		</td>
		
		<td nowrap id="tdID"><message:message code="floatingPoolCr" /></td>
		 <td id="tdID">
			<input type="text" style="width: 300px;text-align:right" autocomplete="off" size="25" disabled="disabled"
			onblur="fnEnterOnlyAlpha(event, this);" onkeyup="return fnEnterOnlyAlpha(event,this);" onkeypress="return fnEnterOnlyAlpha(event,this);"
			maxlength="2" value="<%=finAdjPostingsVb.getFloatingPoolCrLcy()%>" id="txtFloatingPoolCrLcy" name="floatingPoolCrLcy" class=" x-form-text x-form-field">
		</td>
		
		<td nowrap id="tdID"><message:message code="corresPoolCr" /></td>
		 <td id="tdID">
			<input type="text" style="width: 180px;text-align:right" autocomplete="off" size="25" disabled="disabled"
			onkeypress="return blockNonNumbers(this, event, false, false);" onKeyUp="blockNonNumbers(this, event, false, false);"
			maxlength="2" value="<%=finAdjPostingsVb.getCorresPoolCrLcy()%>" id="txtCorresPoolCrLcy" name="corresPoolCrLcy" class=" x-form-text x-form-field">
		</td>
	</tr>     
	
	<tr>
		<td nowrap id="tdID" style="font-weight: bold;color: #29abe1 !important;"><message:message code="originalAmountsinLCY" /></td>
	<tr>
	
	<tr>
	
		<td nowrap id="tdID"><message:message code="eopBalance" /></td>
		 <td id="tdID">
			<input type="text" style="width: 180px;text-align:right" autocomplete="off" size="25"  disabled="disabled"
			maxlength="6"  value="<%=finMthBalancesVb.getEopBalanceLcy()%>"  id="txtEopBalanceLcy" name="eopBalanceLcy" class=" x-form-text x-form-field">
		</td>
		
		<td nowrap id="tdID"><message:message code="profit/loss" /></td>
		 <td id="tdID">
			<input type="text" style="width: 300px;text-align:right" autocomplete="off" size="25" disabled="disabled"
			onblur="fnEnterOnlyAlpha(event, this);" onkeyup="return fnEnterOnlyAlpha(event,this);" onkeypress="return fnEnterOnlyAlpha(event,this);"
			maxlength="2" value="<%=finMthBalancesVb.getProfitLossLcy()%>" id="txtProfitLossLcy" name="profitLossLcy" class=" x-form-text x-form-field">
		</td>
		
		<td nowrap id="tdID"><message:message code="rac" /></td>
		 <td id="tdID">
			<input type="text" style="width: 180px;text-align:right" autocomplete="off" size="25" disabled="disabled"
			onkeypress="return blockNonNumbers(this, event, false, false);" onKeyUp="blockNonNumbers(this, event, false, false);"
			maxlength="2" value="<%=finMthBalancesVb.getReserveAssetCostLcy()%>" id="txtReserveAssetCostLcy" name="reserveAssetCostLcy" class=" x-form-text x-form-field">
		</td>
	</tr>     
	
	<tr>
	
		<td nowrap id="tdID"><message:message code="avgDr" /></td>
		 <td id="tdID">
			<input type="text" style="width: 180px;text-align:right" autocomplete="off" size="25"  disabled="disabled"
			maxlength="6"  value="<%=finMthBalancesVb.getAvgBalanceDrLcy()%>"  id="txtAvgBalanceDrLcy" name="avgBalanceDrLcy" class=" x-form-text x-form-field">
		</td>
		
		<td nowrap id="tdID"><message:message code="floatingPoolDr" /></td>
		 <td id="tdID">
			<input type="text" style="width: 300px;text-align:right" autocomplete="off" size="25" disabled="disabled"
			onblur="fnEnterOnlyAlpha(event, this);" onkeyup="return fnEnterOnlyAlpha(event,this);" onkeypress="return fnEnterOnlyAlpha(event,this);"
			maxlength="2" value="<%=finMthBalancesVb.getFloatingPoolDrLcy()%>" id="txtFloatingPoolDrLcy" name="floatingPoolDrLcy" class=" x-form-text x-form-field">
		</td>
		
		<td nowrap id="tdID"><message:message code="corresPoolDr" /></td>
		 <td id="tdID">
			<input type="text" style="width: 180px;text-align:right" autocomplete="off" size="25" disabled="disabled"
			onkeypress="return blockNonNumbers(this, event, false, false);" onKeyUp="blockNonNumbers(this, event, false, false);"
			maxlength="2" value="<%=finMthBalancesVb.getCorresPoolDrLcy()%>" id="txtCorresPoolDrLcy" name="corresPoolDrLcy" class=" x-form-text x-form-field">
		</td>
	</tr>     
	
	<tr>
	
		<td nowrap id="tdID"><message:message code="avgCr" /></td>
		 <td id="tdID">
			<input type="text" style="width: 180px;text-align:right" autocomplete="off" size="25"  disabled="disabled"
			maxlength="6"  value="<%=finMthBalancesVb.getAvgBalanceCrLcy()%>"  id="txtAvgBalanceCrLcy" name="avgBalanceCrLcy" class=" x-form-text x-form-field">
		</td>
		
		<td nowrap id="tdID"><message:message code="floatingPoolCr" /></td>
		 <td id="tdID">
			<input type="text" style="width: 300px;text-align:right" autocomplete="off" size="25" disabled="disabled"
			onblur="fnEnterOnlyAlpha(event, this);" onkeyup="return fnEnterOnlyAlpha(event,this);" onkeypress="return fnEnterOnlyAlpha(event,this);"
			maxlength="2" value="<%=finMthBalancesVb.getFloatingPoolCrLcy()%>" id="txtFloatingPoolCrLcy" name="floatingPoolCrLcy" class=" x-form-text x-form-field">
		</td>
		
		<td nowrap id="tdID"><message:message code="corresPoolCr" /></td>
		 <td id="tdID">
			<input type="text" style="width: 180px;text-align:right" autocomplete="off" size="25" disabled="disabled"
			onkeypress="return blockNonNumbers(this, event, false, false);" onKeyUp="blockNonNumbers(this, event, false, false);"
			maxlength="2" value="<%=finMthBalancesVb.getCorresPoolCrLcy()%>" id="txtCorresPoolCrLcy" name="corresPoolCrLcy" class=" x-form-text x-form-field">
		</td>
	</tr>     
	
	<tr>
			<td colspan="6" id="tdID"><div id="hrcol"></div></td>
	</tr>   
	
	</tbody>
	</table>
	
	<table id="tableID" width="65%">
		    		 
	<tbody>
	
	<tr>
		<td nowrap id="tdID" style="font-weight: bold;color: #29abe1 !important;"><message:message code="mappings" /></td>
	<tr>
	
	<tr>
	<td id="tdID"></td>
		<td id="tdID">
			<input type="text" style="width: 180px;" autocomplete="off" size="25"  disabled="disabled"
			maxlength="6"  value="<message:message code="frlLineBS"/>"  id="" name="" class=" x-form-text x-form-field">
		</td>
		
		 <td id="tdID">
			<input type="text" style="width: 180px;" autocomplete="off" size="25" disabled="disabled"
			onblur="fnEnterOnlyAlpha(event, this);" onkeyup="return fnEnterOnlyAlpha(event,this);" onkeypress="return fnEnterOnlyAlpha(event,this);"
			maxlength="2" value="<%=finMthMappingsVb.getFrlLineBs()!=null?finMthMappingsVb.getFrlLineBs():""%>" id="txtFrlLineBs" name="frlLineBs" class=" x-form-text x-form-field">
		</td>
		
		 <td id="tdID">
			<input type="text" style="width: 242px;" autocomplete="off" size="25" disabled="disabled"
			onkeypress="return blockNonNumbers(this, event, false, false);" onKeyUp="blockNonNumbers(this, event, false, false);"
			maxlength="2" value="<%=finMthMappingsVb.getFrlLineBsDesc()!=null?finMthMappingsVb.getFrlLineBsDesc():""%>" id="txtFrlLineBsDesc" name="frlLineBsDesc" class=" x-form-text x-form-field">
		</td>
	</tr>     
	
	<tr>
	<td id="tdID"></td>
		 <td id="tdID">
			<input type="text" style="width: 180px;" autocomplete="off" size="25"  disabled="disabled"
			maxlength="6" value="<message:message code="frlLinePL"/>"  id="txtYearMonth" name="yearMonth" class=" x-form-text x-form-field">
		</td>
		
		 <td id="tdID">
			<input type="text" style="width: 180px;" autocomplete="off" size="25" disabled="disabled"
			onblur="fnEnterOnlyAlpha(event, this);" onkeyup="return fnEnterOnlyAlpha(event,this);" onkeypress="return fnEnterOnlyAlpha(event,this);"
			maxlength="2" value="<%=finMthMappingsVb.getFrlLinePl()!=null?finMthMappingsVb.getFrlLinePl():""%>" id="txtFrlLinePl" name="frlLinePl" class=" x-form-text x-form-field">
		</td>
		
		 <td id="tdID">
			<input type="text" style="width: 242px;" autocomplete="off" size="25" disabled="disabled"
			onkeypress="return blockNonNumbers(this, event, false, false);" onKeyUp="blockNonNumbers(this, event, false, false);"
			maxlength="2" value="<%=finMthMappingsVb.getFrlLinePlDesc()!=null?finMthMappingsVb.getFrlLinePlDesc():""%>" id="txtFrlLinePlDesc" name="frlLinePlDesc" class=" x-form-text x-form-field">
		</td>
	</tr>     
	
	<tr>
	<td id="tdID"></td>
		 <td id="tdID">
			<input type="text" style="width: 180px;" autocomplete="off" size="25"  disabled="disabled"
			maxlength="6" value="<message:message code="mrlLine"/>"   id="" name="" class=" x-form-text x-form-field">
		</td>
		
		 <td id="tdID">
			<input type="text" style="width: 180px;" autocomplete="off" size="25" disabled="disabled"
			onblur="fnEnterOnlyAlpha(event, this);" onkeyup="return fnEnterOnlyAlpha(event,this);" onkeypress="return fnEnterOnlyAlpha(event,this);"
			maxlength="2" value="<%=finMthMappingsVb.getMrlLine()!=null?finMthMappingsVb.getMrlLine():""%>" id="txtMrlLine" name="mrlLine" class=" x-form-text x-form-field">
		</td>
		
		 <td id="tdID">
			<input type="text" style="width: 242px;" autocomplete="off" size="25" disabled="disabled"
			onkeypress="return blockNonNumbers(this, event, false, false);" onKeyUp="blockNonNumbers(this, event, false, false);"
			maxlength="2" value="<%=finMthMappingsVb.getMrlLineDesc()!=null?finMthMappingsVb.getMrlLineDesc():""%>" id="txtMrlLineDesc" name="mrlLineDesc" class=" x-form-text x-form-field">
		</td>
	</tr>     
	
	<tr>
	<td id="tdID"></td>
		 <td id="tdID">
			<input type="text" style="width: 180px;" autocomplete="off" size="25"  disabled="disabled"
			maxlength="6" value="<message:message code="product"/>"  id="" name="" class=" x-form-text x-form-field">
		</td>
		
		 <td id="tdID">
			<input type="text" style="width: 180px;" autocomplete="off" size="25" disabled="disabled"
			onblur="fnEnterOnlyAlpha(event, this);" onkeyup="return fnEnterOnlyAlpha(event,this);" onkeypress="return fnEnterOnlyAlpha(event,this);"
			maxlength="2" value="<%=finMthMappingsVb.getProduct()!=null?finMthMappingsVb.getProduct():""%>" id="txtProduct" name="product" class=" x-form-text x-form-field">
		</td>
		
		 <td id="tdID">
			<input type="text" style="width: 242px;" autocomplete="off" size="25" disabled="disabled"
			onkeypress="return blockNonNumbers(this, event, false, false);" onKeyUp="blockNonNumbers(this, event, false, false);"
			maxlength="2" value="<%=finMthMappingsVb.getProductDesc()!=null?finMthMappingsVb.getProductDesc():""%>" id="txtProductDesc" name="productDesc" class=" x-form-text x-form-field">
		</td>
	</tr>     
	
	<tr>
	<td id="tdID"></td>
		 <td id="tdID">
			<input type="text" style="width: 180px;" autocomplete="off" size="25"  disabled="disabled"
			maxlength="6" value="<message:message code="gLProduct"/>" id="" name="" class=" x-form-text x-form-field">
		</td>
		
		 <td id="tdID">
			<input type="text" style="width: 180px;" autocomplete="off" size="25" disabled="disabled"
			onblur="fnEnterOnlyAlpha(event, this);" onkeyup="return fnEnterOnlyAlpha(event,this);" onkeypress="return fnEnterOnlyAlpha(event,this);"
			maxlength="2" value="<%=finMthMappingsVb.getGlProduct()!=null?finMthMappingsVb.getGlProduct():""%>" id="txtGlProduct" name="glProduct" class=" x-form-text x-form-field">
		</td>
		
		 <td id="tdID">
			<input type="text" style="width: 242px;" autocomplete="off" size="25" disabled="disabled"
			onkeypress="return blockNonNumbers(this, event, false, false);" onKeyUp="blockNonNumbers(this, event, false, false);"
			maxlength="2" value="<%=finMthMappingsVb.getGlProductDesc()!=null?finMthMappingsVb.getGlProductDesc():""%>" id="txtGlProductDesc" name="glProductDesc" class=" x-form-text x-form-field">
		</td>
	</tr>     
	
	<tr>
	<td id="tdID"></td>
		 <td id="tdID">
			<input type="text" style="width: 180px;" autocomplete="off" size="25"  disabled="disabled"
			maxlength="6" value="<message:message code="oucproduct"/>"  id="" name="" class=" x-form-text x-form-field">
		</td>
		
		 <td id="tdID">
			<input type="text" style="width: 180px;" autocomplete="off" size="25" disabled="disabled"
			onblur="fnEnterOnlyAlpha(event, this);" onkeyup="return fnEnterOnlyAlpha(event,this);" onkeypress="return fnEnterOnlyAlpha(event,this);"
			maxlength="2" value="<%=finMthMappingsVb.getOucProduct()!=null?finMthMappingsVb.getOucProduct():""%>" id="txtOucProduct" name="oucProduct" class=" x-form-text x-form-field">
		</td>
		
		 <td id="tdID">
			<input type="text" style="width: 242px;" autocomplete="off" size="25" disabled="disabled"
			onkeypress="return blockNonNumbers(this, event, false, false);" onKeyUp="blockNonNumbers(this, event, false, false);"
			maxlength="2" value="<%=finMthMappingsVb.getOucProductDesc()!=null?finMthMappingsVb.getOucProductDesc():""%>" id="txtOucProductDesc" name="oucProductDesc" class=" x-form-text x-form-field">
		</td>
	</tr>     
	
	<tr>
	<td id="tdID"></td>
		 <td id="tdID">
			<input type="text" style="width: 180px;" autocomplete="off" size="25"  disabled="disabled"
			maxlength="6" value="<message:message code="oucOverride"/>"   id="" name="" class=" x-form-text x-form-field">
		</td>
		
		 <td id="tdID">
			<input type="text" style="width: 180px;" autocomplete="off" size="25" disabled="disabled"
			onblur="fnEnterOnlyAlpha(event, this);" onkeyup="return fnEnterOnlyAlpha(event,this);" onkeypress="return fnEnterOnlyAlpha(event,this);"
			maxlength="2" value="<%=finMthMappingsVb.getOucOverride()!=null?finMthMappingsVb.getOucOverride():""%>" id="txtOucOverride" name="oucOverride" class=" x-form-text x-form-field">
		</td>
		
		 <td id="tdID">
			<input type="text" style="width: 242px;" autocomplete="off" size="25" disabled="disabled"
			onkeypress="return blockNonNumbers(this, event, false, false);" onKeyUp="blockNonNumbers(this, event, false, false);"
			maxlength="2" value="<%=finMthMappingsVb.getOucOverrideDesc()!=null?finMthMappingsVb.getOucOverrideDesc():""%>" id="txtOucOverrideDesc" name="oucOverrideDesc" class=" x-form-text x-form-field">
		</td>
	</tr>
	</tbody>
	</table>
	<%if("W".equalsIgnoreCase(strSeverity) || "F".equalsIgnoreCase(strSeverity)){%>
		<script>
			showAlert("<message:message code='error' javaScriptEscape='true' />", "<%=strResult%>", "error", '');			
		</script>	
	<%}%>
	<% if (finAdjPostingsVb.getTotalRows() > 1){%>
	<table border="0" id="tableID" width="100%" cellspacing=0 style="font-family:Arial;font-weight:bold;font-size:12px;">
   	<tr>
			<td colspan="6" id="tdID"><div id="hrcol"></div></td>
   </tr>
   	<tr class="row1">
    	<td width="90%" style="visibility: visible;color:#000;" >
     	<message:message code="displayingRecords" /> <%=displayMessage%>
    	</td>
    	<%if(currentPageTmp > 1){%>
    		<td width="100" class="rgt" style="visibility:visible;cursor: pointer;" >
    		<img id = "imgprevious" onclick="navPage1(-1)" src="images/prev_on.gif" title="<message:message code="clickToMovePrevious" />" style="cursor:hand;">
    		</td>
    	<%}else{%>
    		<td width="100" class="rgt" style="visibility:visible;" >
    		<img id = "imgprevious" onclick="" src="images/prev_off.gif" title="" >
    		</td>
    	<%}if ((currentPageTmp) < finAdjPostingsVb.getTotalRows()){%>
    		<td width="100" class="left" style="visibility:visible; cursor: pointer;" >
    		<img id = "imgprevious" onclick="navPage1(1);" src="images/next_on.gif" 
    		title="<message:message code="clickToMoveNext" />" style="cursor:hand;">
    		</td>
    	<%}else{%>
    		<td width="100" class="left" style="visibility:visible;" >
    		<img id = "imgprevious" onclick="" src="images/next_off.gif" title="" >
    		</td>
    	<%}%>
   </tr>
 </table>
<%}%>	
</div>
	</form>
	</div>
	</div>
<div style="background-color: #D4EEF9 !important">
<%if (actionType.equals("Clear") != true && (strSeverity == "S" || strSeverity == "")) {%>
	<div width="100%" id="divMakerVerifier1"  style="position:relative !important;background-color:#FFF !important;">
		<div id="divMakerVerifierInner">
				<table border="0"  cellpadding="0" cellspacing="0"  id="makerTable1" width="98%">
					<tr style="background-color: #C9D8EB;">
						<td nowrap width="43.3%" style="padding-left:10px;padding-top:3px;padding-bottom:3px;">
							<b><message:message code="maker"/>&nbsp;&nbsp;&nbsp;:&nbsp;&nbsp;</b>
							<% if (finAdjPostingsVb.getMaker() != 0){%> <%=finAdjPostingsVb.getMaker()%> 
							<input type="hidden" name="htxtmainverifier" value="<%=finAdjPostingsVb.getMaker()%>"/><%}%>					
						</td>
						<td nowrap width="33.3%" style="padding-top:3px;padding-bottom:3px;">
							<b><message:message code="name"/>&nbsp;:&nbsp;&nbsp;</b>
							<% if (finAdjPostingsVb.getMaker() != 0){%> <%=finAdjPostingsVb.getMakerName()%> <%}%>
							<input type="hidden" name="makerName" value="<%=finAdjPostingsVb.getMakerName()%>"/>
						</td>
						<td nowrap style="float: right;padding-top:3px;padding-bottom:3px; padding-right: 10px;">
							<div style="width:190px;text-align: left;">
								<b><message:message code="dateCreated"/>&nbsp;&nbsp;:&nbsp;&nbsp;</b>
								<%=finAdjPostingsVb.getDateCreation()%>
								<input type="hidden" name="dateCreation" value="<%=finAdjPostingsVb.getDateCreation()%>"/>
							</div>
						</td>
					</tr>
			</table>
			<table border="0"  cellpadding="0" cellspacing="0"  id="makerTable1" width="98%">
					<tr style="background-color: #C9D8EB;">
					<td nowrap width="43.3%" style="padding-left:10px;padding-top:3px;padding-bottom:3px;">
						<b><message:message code="verifier" />&nbsp;:&nbsp;&nbsp;</b>
						<%if (finAdjPostingsVb.getVerifier() != 0){%> <%=finAdjPostingsVb.getVerifier()%> 
						<input type="hidden" name="htxtmainverifier" value="<%=finAdjPostingsVb.getVerifier()%>"/><%}%>					
					</td>
					<td nowrap width="33.3%" style="padding-top:3px;padding-bottom:3px;">
						<b><message:message code="name" />&nbsp;:&nbsp;&nbsp;</b>
						<% if (finAdjPostingsVb.getVerifier() != 0){%> <%=finAdjPostingsVb.getVerifierName()%> <%}%>
						<input type="hidden" name="verifierName" value="<%=finAdjPostingsVb.getVerifierName()%>"/>
					</td>
					<td nowrap style="float: right;padding-top:3px;padding-bottom:3px; padding-right: 10px;">
						<div style="width:190px;text-align: left;">
							<b><message:message code="dateModified" />&nbsp;:&nbsp;&nbsp;</b>
							<%=finAdjPostingsVb.getDateLastModified()%>
							<input type="hidden" name="dateLastModified" value="<%=finAdjPostingsVb.getDateLastModified()%>"/>
						</div>
					</td>
					</tr>
			</table>
		</div>
  </div>
<%}%>
<table id="btnOnlyClose" border="0" width="200" align="center">
  <tr>
    <td style="width:10%"></td>
    <td width="70" id="tdRejectrec" > 
      <div align="center" id="imgClose" >
       <a href="#" style="width: 30px" class="button reject" title="<message:message code="clickToClose"/>" onclick="fnClose()" ><message:message code="close" /></a>
      </div>
    </td>
</tr>
</table>	
</div>
	
<style type="text/css">
#content{
 	height: 95%;
    overflow: auto;
    position: absolute;
    width: 100%;
    z-index: 25;
}
</style>			              