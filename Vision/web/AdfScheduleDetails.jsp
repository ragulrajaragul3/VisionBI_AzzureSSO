<%@page import="com.vision.util.ValidationUtil"%>
<%@page import="com.vision.util.CommonUtils"%>
<%@page import="com.vision.vb.AdfSchedulesVb"%>
<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@include file="taglib_includes.jsp" %>
<%@include file="MagnifierFunction.jsp"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@page import="com.vision.util.Constants"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.vb.AdfSchedulesDetailsVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<script src="js/jquery-ui.js"></script>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<%	/* JSP Variables Initialisation */

	int PopCtr=0;	
	int popRecCount= 0;
	int intDisplaySize     = 20;
	int intPreviousCount   = 0;
	int intNextCount       = 0;
	long totalRows =0;
	int index =0;
	String displayMessage = "";
	String strCategory        = "";
  	String actionType         = "Clear";
  	String strResult          = "";
  	String strSeverity        = "";
  	int Ctr                   = 0;
  	int Ctr2                  = 0;
  	int pageSize = 20;
	int seq=0;
	AdfSchedulesVb vObjMain = null;
  	HttpSession httpses       = request.getSession();
	ExceptionCode exceptionCode = null;
	String strDEFAULTCTRYLEBOOK   = "";
	String defCountry="";
	ArrayList<AlphaSubTabVb> statusAC = null;
	String strMainDuration = "";
	ArrayList<AdfSchedulesDetailsVb> buildScheduleDetailsAC = null;
	AdfSchedulesVb adfSchedulesVb = null;
	ArrayList recurringFrequencyArrayC = null;
	ArrayList recurringFrequencyAC = new ArrayList();
	String refreshSecond = "5";
	ArrayList buildModuleAC = null;
	int queryPopupLength = -1;
	if(httpses.getAttribute("pageLoadValues") != null){
		List list = (ArrayList)httpses.getAttribute("pageLoadValues");	
		if (list != null && list.size()>0){
			statusAC  = (ArrayList) list.get(0);
			recurringFrequencyArrayC = (ArrayList) list.get(1);
			for(int x=0; x < recurringFrequencyArrayC.size(); x++){
				if(x == 0){
					recurringFrequencyAC.add(x, recurringFrequencyArrayC.get(1));
				}else if(x == 1){
					recurringFrequencyAC.add(x, recurringFrequencyArrayC.get(0));
				}else{
					recurringFrequencyAC.add(x, recurringFrequencyArrayC.get(x));
				}
			}
			buildModuleAC = (ArrayList) list.get(3);
		}
	}
	if(httpses.getAttribute("pageLoadValuesForStatus") != null){
		List list = (ArrayList)httpses.getAttribute("pageLoadValuesForStatus");
		if (list != null && list.size()>0){
			buildModuleAC = (ArrayList) list.get(0);
		}
	}
	if(httpses.getAttribute("DEFAULT_CTRY_LEBOOK") != null){
		  strDEFAULTCTRYLEBOOK =(String)session.getAttribute("DEFAULT_CTRY_LEBOOK");
		  defCountry=strDEFAULTCTRYLEBOOK.split("\\-")[0];
	}
	if(request.getAttribute("childPageLoadValues") != null){
		exceptionCode = (ExceptionCode)request.getAttribute("childPageLoadValues");
		if(exceptionCode.getErrorCode()!=1){
			if(exceptionCode.getErrorCode() == 36)
				strResult = exceptionCode.getErrorMsg();
			else
				strResult = exceptionCode.getErrorMsg();
		}
		adfSchedulesVb = (AdfSchedulesVb)exceptionCode.getOtherInfo();
		buildScheduleDetailsAC = (ArrayList)adfSchedulesVb.getAdfSchedulesDetailsList();
		refreshSecond = (String)exceptionCode.getResponse();
	}
	if(adfSchedulesVb.getDuration() != null && !"null".equalsIgnoreCase(adfSchedulesVb.getDuration()) && !"".equalsIgnoreCase(adfSchedulesVb.getDuration())){
// 	if(ValidationUtil.isValid(adfSchedulesVb.getDuration())){
		if(Integer.parseInt(adfSchedulesVb.getDuration().trim()) < 0){
			strMainDuration = "0";				
		}
		else{
			strMainDuration = adfSchedulesVb.getDuration().trim(); 
		}
	}else{
		strMainDuration = "0";				
	}
	String strMins = strMainDuration;
	int calc1 = (24*60);
	int iDays = Integer.parseInt(strMins)/calc1;
	int iHours = (Integer.parseInt(strMins)%(calc1))/60; 
	int iMins = ((Integer.parseInt(strMins)%(calc1))%60)%60;
	if(iMins >0){
		if(iHours >0){
			if(iDays >0){
				strMainDuration = iDays+" Days, "+iHours+" Hours and "+iMins;
			}else{
				strMainDuration = iHours+" Hours and "+iMins;
			}
		}else{
			strMainDuration = iMins+"";
		}
	}else{
		strMainDuration = "0";
	}
	if(popRecCount>0){
		// vObjMain.setTotalRows(popRecCount);
		 totalRows = vObjMain.getTotalRows();
		 index = (vObjMain.getInternalStatus()==0 ? 1: vObjMain.getInternalStatus());
		 ResourceBundle rsb = CommonUtils.getResourceManger();
		 seq=((index-1) * pageSize);
	 	 displayMessage = (((index-1) * pageSize) +1)+"    "+ CommonUtils.getErrorMsg("to ",rsb) +"    "+ ((index * pageSize) > vObjMain.getTotalRows() ? vObjMain.getTotalRows() : (index * pageSize)) +"    "+ CommonUtils.getErrorMsg("of ",rsb) +"    "+ vObjMain.getTotalRows();
		}
	
%>
<script>
<%! 
private String getSubTabDescription(ArrayList<AlphaSubTabVb> statusAC, String value){
	for (AlphaSubTabVb alphaSubTabVb : statusAC){
		if(value.equalsIgnoreCase(alphaSubTabVb.getAlphaSubTab())) return alphaSubTabVb.getDescription().trim();
	}
	return "Invalid";
}
%>
actionType = '<%=actionType%>';
var refreshSeconds =  <%=Integer.parseInt(refreshSecond)%>;
window.history.forward(-1);
var ajx_req1;
function fnClose(){
	document.getElementById('lightcontentSelection').style.display='none';
	document.getElementById('fadecontentSelection').style.display='none';
	buildScheduleDetailsDataT=null;
	$('.slidingDivSelection').html('');
	$('#commonOverlay').remove();
	fnClearForDetails();
}
function doRefreshPage(){
 if($("#frmAdfScheduleDetails").length>0  && $('#txtAutoRefresh').val() == 'Y'){
 	  
   var fl = new Boolean(false);
   if($('.slidingDivreviewAlert').length>0 && !stringHasValue($('.slidingDivreviewAlert').html().trim())){
  	 fl=true;
   }else if(!stringHasValue($('#lightcontentreviewAlert').html().trim())){
      fl=true;
      
   }
	if(document.getElementById("isMetadata").value!="Y" && fl==true){

		var mydata = $("#frmAdfScheduleDetails").serialize();
		showProgressBar();
		fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({
			type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
			url: "AdfScheduleDetails.html?",
			data: mydata,
			complete: function (){
	          	hideProgressBar();
	          	if($('body > #commonOverlay').length>0){
	          	}else{
	          	 	$('body').append('<div id="commonOverlay"></div>');
	         	}
				$('#lightcontentSelection').css('width','95%');
	        	$('#lightcontentSelection').css('left','2%');	
				var cenH=$('#center').parent().height();
				var tabH=220;
				var dataH=cenH - (tabH)-50;
				buildScheduleDetailsDataT= $('#frmAdfScheduleDetails > #detailsGridtableID').dataTable( {
					    "scrollY":""+dataH+"px",
				 		"scrollCollapse": true,
				 		"paging": false,
				 		"searching": false,
				 		"info": false,
				 		"ordering": false,
				 		"destroy": false,
						"bAutoWidth": false,
				        "columns": [
				                  { width: "35%" },
				                  { width: "20%" },
				                  { width: "5%" },
				                  { width: "10%" },
				                  { width: "10%" },
				                  { width: "10%" },
				                  { width: "5%" },
				                  { width: "5%" }
				              ]
					     });
	  		 },
			success: function(response, textStatus, xhr) {
				$('#lightcontentSelection').html(response);
	         },
	         error: function(xhr, textStatus, errorThrown) {
	 	 		$('#lightcontentSelection').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound" javaScriptEscape="true" /></p>');
	         }
	     });	
	}else{
		setTimeout("doRefreshPage()",parseInt(10*500));
	}
 }
}
function metadataOnMouseOver(obj){
	document.getElementById("isMetadata").value = "Y";
}
function metadataOnMouseOut(obj){
	document.getElementById("isMetadata").value = "N";
}
$( "#lightcontentSelection" ).draggable({ handle: ".wowwindow-controlbar" });
function addDeatilsControls(intIndex){
    var strInnerHtml = "";
	var tableObj1 = document.getElementById("detailsGridtableID");
	var e1 = document.createElement('tr');
    var td1 = document.createElement('td');
    var td2 = document.createElement('td');
    var td3 = document.createElement('td');
    var td4 = document.createElement('td');
    var td5 = document.createElement('td');
    var td6 = document.createElement('td');
    var td7 = document.createElement('td');
    var td8 = document.createElement('td');
    
    if(intIndex % 2==0)
		e1.className  = 'row1';
    else
    	e1.className  = 'row2';
    td1.align='left';
    td2.align='left';
    td3.align='left';
    td4.align='left';
    td5.align='left';
    td6.align='center';
    td7.align='center';
    td8.align='center';
	
    td1.innerHTML= "<label nowrap type=text style='color:#000;padding-left:4px' name='txtTemplate" + intIndex + "' id='txtTemplate" + intIndex + "'></label>";
    td2.innerHTML= "<label nowrap type=text style='color:#000;padding-left:4px' name='txtAcquisitionStatus" + intIndex + "' id='txtAcquisitionStatus" + intIndex + "'></label>";
    td3.innerHTML= "<label nowrap type=text style='color:#000;padding-left:4px' name='txtRecordCount" + intIndex + "' id='txtRecordCount" + intIndex + "'></label>";
    td4.innerHTML= "<label nowrap type=text style='color:#000;padding-left:4px' name='txtNextProcessTime" + intIndex + "' id='txtNextProcessTime" + intIndex + "'></label>";
    td5.innerHTML= "<label nowrap type=text style='color:#000;padding-left:4px' name='txtDateLastExtraction" + intIndex + "' id='txtDateLastExtraction" + intIndex + "'></label>";
    td6.innerHTML= "<label nowrap type=text style='color:#000;' name='txtDuration" + intIndex + "' id='txtDuration" + intIndex + "'></label>";
    td7.innerHTML= "<img title='Metadata' src='images/logdetails.gif' class='magimg' onmouseover=\"metadataOnMouseOver(this);\" onmouseout=\"metadataOnMouseOut(this);\" id='txtMetadata"+intIndex+"' style='cursor:default; height:15px;' >";
    td8.innerHTML= "<img src='images/subforVerification.png' style='cursor:pointer;' id='imgAuditFlag" + intIndex + "' onclick=\"getAuditData('"+ intIndex +"');\">";
    
    e1.appendChild(td1);
	e1.appendChild(td2);
	e1.appendChild(td3);
	e1.appendChild(td4);
	e1.appendChild(td5);
	e1.appendChild(td6);
	e1.appendChild(td7);
	e1.appendChild(td8);
	
	tableObj1.getElementsByTagName('tbody')[0].appendChild(e1);
 }

var tablePop2;
function getAuditData(loopCnt){
    if(ajx_req1){
	  	ajx_req1.abort();
   	}
   	var queryString = '';
	var template='';
	var country='';
	var leBook='';
	var businessDate='';
	var feedDate='';
	var saltToken = "<c:out value='${csrfPreventionSalt}'/>";

	if(document.getElementById('txtTemplate'+loopCnt)){
	   template=document.getElementById('txtTemplate'+loopCnt).innerHTML;
	   var getTempData = template.split(" - ");
	   template =getTempData[0];
	}
	if(document.getElementById('auditBusinessDate')){
		businessDate=document.getElementById('auditBusinessDate').innerHTML;
	}
	if(document.getElementById('auditFeedDate')){
		feedDate=document.getElementById('auditFeedDate').innerHTML;
	}
	if(document.getElementById('auditCtryLeBook')){
		leBook = document.getElementById('auditCtryLeBook').innerHTML;
	}
	if(document.getElementById('auditCountry')){
		country = document.getElementById('auditCountry').innerHTML;
	}
 	queryString=queryString+'&country='+country;
 	queryString=queryString+'&leBook='+leBook;
	queryString=queryString+'&templateName='+template;
	queryString=queryString+'&businessDate='+businessDate;
	queryString=queryString+'&feedDate='+feedDate;
	queryString=queryString+'&csrfPreventionSalt='+saltToken;
	
   	fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url:'adfSchedulesAudit.html?'+queryString,
    	 type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	 	 beforeSend: function (){
		    showProgressBar();
	 	 },complete: function (){ 
          	hideProgressBar();
          	 $('#lightcontentSelection').append('<div id="commonOverlay"></div>');
        	document.getElementById('lightcontentreviewAlert').style.display='block';
			document.getElementById('fadecontentreviewAlert').style.display='block';
			
			if(document.getElementById('alertRowCnt')){
			   	   document.getElementById('alertRowCnt').value=loopCnt;
			 }
			$('.slidingDivAlert > .display').dataTable( {
		 		"scrollY":"450px",
		 		"scrollCollapse": true,
		 		"paging": false,
		 		"searching": false,
		 		"info": false,
		 		"ordering": false,
		 		"destroy": false
		 	});
	      },success: function(output) {
			 	 if(output!="" && output!="0"){
				 	 $('#lightcontentreviewAlert').html(output);
			      }else{
			 		 $('#lightcontentreviewAlert').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/></p>');
			      }
 			}
	  }); 
}
function fnStartStopRefresh(){
	 if($('#txtAutoRefresh').val() == 'Y'){
		 $('#txtAutoRefresh').val('N');
		 $('#imgRefStart').css('display','none');
		 $('#imgRefStop').css('display','block');
	 }else{
		 $('#txtAutoRefresh').val('Y');
		 $('#imgRefStart').css('display','block');
		 $('#imgRefStop').css('display','none');
		 setTimeout("doRefreshPage()",parseInt(1000*refreshSeconds));
	 }
}
</script>
<div class="wowwindow-controlbar">
	<div class="close" title="<message:message code="clickToClose"/>" style="cursor:pointer;margin-top:5px;" onClick="fnClose();"></div>
	<div class="wowwindow-title"><th class="ui-state-default" nowrap><message:message code="adfSchedulesDetails"/></th></div>
 </div>
<div class="slidingDivSelection" style="display: block;width: 100% !important;border:none !important;height: 100%;position: 5px;overflow: auto;border-color: #34549A;border-width: 3px;border-bottom-width: 3px;padding-top:0px !important;">
<form method="POST" name="frmAdfScheduleDetails" id="frmAdfScheduleDetails" width="100%">
	<input type="hidden" name="adfNumber" id="adfNumber" value="<%=adfSchedulesVb.getAdfNumber()%>"/>
	<input type="hidden" name="build" id="build" value="<%=adfSchedulesVb.getMajorBuild()%>"/>
	<input type="hidden" name="currentPage" id="txtAlertAuditCurrentPage" value="<%=adfSchedulesVb.getCurrentPage()%>"/>
	<input type="hidden" name="internalStatus" id="txtAlertAuditInternalStatus" value="<%=adfSchedulesVb.getInternalStatus()%>"/>
	<input type="hidden" name="csrfPreventionSalt" id="txtCsrfPreventionSalt" value="<c:out value='${csrfPreventionSalt}'/>"/>
	<input type="hidden" name="autoRefresh" id="txtAutoRefresh" value="Y"/>
	<input type="hidden" name="isMetadata" id="isMetadata"/>
	<table width="100%" id="tableID">
		<tr>
			<td nowrap><message:message code="adfNumber" /></td>
			<td><label style="color: #29abe1;"><%=adfSchedulesVb.getAdfNumber() != null ? adfSchedulesVb.getAdfNumber() : ""%></label></td>
			<td nowrap><message:message code="maker" /></td>
			<td><label style="color: #29abe1;"><%=adfSchedulesVb.getMakerId() != 0 ? adfSchedulesVb.getMakerId() : ""%></label></td>
			<td nowrap style="width: 6%;">Auto Refresh</td>
			<td nowrap>
			<img src="images/subforApproval.png" title="click to Stop Auto-Refresh" style="display: block;" id="imgRefStart" class="magimg" onclick="fnStartStopRefresh();" />
			<img src="images/inComplete.gif" title="click to Start Auto-Refresh" style="display: none;" id="imgRefStop" class="magimg" onclick="fnStartStopRefresh();" />
			</td>
		</tr>
		<tr>
			<td nowrap id="tdID"><message:message code="adfName" /></td>
			<td id="tdID"><label style="color: #29abe1;"><%=adfSchedulesVb.getMajorBuild() != null ? adfSchedulesVb.getMajorBuild() : ""%></label></td>
			<td nowrap id="tdID"><message:message code="submitterId" /></td>
			<td id="tdID"><label style="color: #29abe1;"><%=adfSchedulesVb.getSubmitterId() != 0 ? adfSchedulesVb.getSubmitterId() : ""%></label></td>
		</tr>
		<tr>
			<td nowrap id="tdID"><message:message code="adfType" /></td>
			<td id="tdID"><label style="color: #29abe1;"><%=adfSchedulesVb.getAdfType() != null ? adfSchedulesVb.getAdfType() : ""%></label></td>
			<td nowrap id="tdID"><message:message code="startDateandTime" /></td>
			<td id="tdID"><label style="color: #29abe1;"><%=adfSchedulesVb.getStartTime() != null ? adfSchedulesVb.getStartTime() : ""%></label></td>
		</tr>
		<tr>
			<td nowrap id="tdID"><message:message code="country" /></td>
			<td id="tdID"><label  id="auditCountry" style="color: #29abe1;"><%=adfSchedulesVb.getCountry() != null ? adfSchedulesVb.getCountry() : ""%></label></td>
			<td nowrap id="tdID"><message:message code="endDateandTime" /></td>
			<td id="tdID"><label style="color: #29abe1;"><%=adfSchedulesVb.getEndTime() != null ? adfSchedulesVb.getEndTime() : ""%></label></td>
		</tr>
		<tr>
			<td nowrap id="tdID"><message:message code="leBook" /></td>
<%-- 			<td id="tdID"><label  id="auditCtryLeBook" style="color: #29abe1;"><%=adfSchedulesVb.getLeBook() != null ? adfSchedulesVb.getLeBook().substring(5, 7) : ""%></label></td> --%>
			<td id="tdID"><label  id="auditCtryLeBook" style="color: #29abe1;"><%=adfSchedulesVb.getLeBook() != null ? adfSchedulesVb.getLeBook() : ""%></label></td>
			<td nowrap id="tdID"><message:message code="status" /></td>
			<td id="tdID"><label style="color: #29abe1;"><%=getSubTabDescription(statusAC, adfSchedulesVb.getAdfScheduleStatus())%></label></td>
		</tr>
		<tr>
			<td nowrap id="tdID"><message:message code="businessDate" /></td>
			<td id="tdID"><label id="auditBusinessDate" style="color: #29abe1;"><%=adfSchedulesVb.getBusinessDate() != null ? adfSchedulesVb.getBusinessDate() : ""%></label></td>
			<td nowrap id="tdID"><message:message code="eodFlag" /></td>
			<td id="tdID"><label style="color: #29abe1;"><%=adfSchedulesVb.getEodModifyFlag() != null ? adfSchedulesVb.getEodModifyFlag() : ""%></label></td>	
		</tr>
		<tr>
			<td nowrap id="tdID"><message:message code="feedDate" /></td>
			<td id="tdID"><label id="auditFeedDate" style="color: #29abe1;"><%=adfSchedulesVb.getFeedDate() != null ? adfSchedulesVb.getFeedDate() : ""%></label></td>
		</tr>
	</table>
	
		
	   <table class="display" id="detailsGridtableID">
            <thead>
                <tr>
		        <th class="ui-state-default" nowrap><message:message code="template" /></th>
		        <th class="ui-state-default" nowrap><message:message code="status" /></th> 
		        <th class="ui-state-default" nowrap><message:message code="recordCount" /></th>
		        <th class="ui-state-default" nowrap><message:message code="nextProcessTime" /></th>  
		        <th class="ui-state-default" nowrap><message:message code="dateLastExtraction" /></th>
		        <th class="ui-state-default" nowrap><message:message code="duration" /></th>
		        <th class="ui-state-default" nowrap><message:message code="alertMetadata" /></th>
		        <th class="ui-state-default" nowrap><message:message code="audit" /></th>
                </tr>
            </thead>
            <tbody></tbody>
		</table>
		<script>
		<%int intidx=0; 
		if(buildScheduleDetailsAC != null && buildScheduleDetailsAC.size() > 0){
			for(AdfSchedulesDetailsVb adfSchedulesDetailsVb: buildScheduleDetailsAC){
				StringBuffer strMainDuration1 = new StringBuffer();
				String strMins1 = adfSchedulesDetailsVb.getDuration();
	int calc11 = (24*60);
	int iMins2 = (Integer.parseInt(strMins1)/(calc11))%60;
	int iHours2 = ((Integer.parseInt(strMins1)/calc11)/60)%24; 
	int iDays2 = ((Integer.parseInt(strMins1)/(calc11))/60)/24;
				if(iDays2 >0){
					strMainDuration1.append(iDays2 +" Days");
				}
				if(iHours2 >0){
					if(iDays2 >0)
						strMainDuration1.append(",");
					strMainDuration1.append(" "+iHours2+" Hours");
				}
				if(iMins2 >0){
					if(iHours2 >0)
						strMainDuration1.append(" and ");
					strMainDuration1.append(" "+iMins2+" minutes");
				}
				if(!ValidationUtil.isValid(strMainDuration1.toString())){
					strMainDuration1.append(" 0 minutes");
				}
			%>
				addDeatilsControls(<%=intidx%>);
				document.getElementById("txtTemplate" + <%=intidx%>).innerHTML = "<%=adfSchedulesDetailsVb.getGeneralDescription() != null ? adfSchedulesDetailsVb.getGeneralDescription() : ""%>";
				document.getElementById("txtAcquisitionStatus"+<%=intidx%>).innerHTML = "<%=getSubTabDescription(buildModuleAC, adfSchedulesDetailsVb.getAcquisitionStatus())%>";
				document.getElementById("txtRecordCount"+<%=intidx%>).innerHTML = "<%=adfSchedulesDetailsVb.getRecordsFetchedCount()%>";
				document.getElementById("txtNextProcessTime"+<%=intidx%>).innerHTML = "<%=adfSchedulesDetailsVb.getNextProcessTime() != null ? adfSchedulesDetailsVb.getNextProcessTime() : ""%>";
	         	document.getElementById("txtDateLastExtraction" + <%=intidx%>).innerHTML = "<%=adfSchedulesDetailsVb.getDateLastExtraction() != null ? adfSchedulesDetailsVb.getDateLastExtraction() : ""%>";
	         	<%-- document.getElementById("txtDuration" + <%=intidx%>).innerHTML = "<%=adfSchedulesDetailsVb.getDuration() != null ? adfSchedulesDetailsVb.getDuration()+"&nbsp;Minutes" : ""%>"; --%>
	         	document.getElementById("txtDuration" + <%=intidx%>).innerHTML = "<%=strMainDuration1.toString()%>";
	         	document.getElementById("txtDuration" + <%=intidx%>).title = "Sample\nText";
				$("#txtMetadata" + <%=intidx%>).attr('title','<%=adfSchedulesDetailsVb.getAdfMetadata()%>');
				var tit =$("#txtMetadata" + <%=intidx%>).attr('title');
				var find = '\\|\\|';
				var re = new RegExp(find, 'g');
				tit = tit.replace(re, '\n');
				$("#txtMetadata" + <%=intidx%>).attr('title',tit);
	            <% intidx++;
			}
			
		}
		for(intidx=buildScheduleDetailsAC.size()+1;intidx<21;intidx++){
			%>
			$('#detailsGridtableID > tbody').append('<tr id="<%=intidx-1%>" <%if(intidx%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>><td align="center">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td></tr>');
		<%}%>
		</script>
</form>
<% if(ValidationUtil.isValid(strResult) && "S".equalsIgnoreCase(strSeverity)){%>
	<script type="text/javascript">
		showAlert("<message:message code='success' javaScriptEscape='true' />", "<%=strResult%>", '', '');
	</script>
<%}else if(ValidationUtil.isValid(strResult) && "F".equalsIgnoreCase(strSeverity)){%>
	<script type="text/javascript">
		showAlert("<message:message code='failed' javaScriptEscape='true' />", "<%=strResult%>", 'error', '');
	</script>
<%}%>
</div>
<script>
if(document.getElementById('lightcontentSelection').style.display == 'block'){
	if(document.getElementById('frmAdfScheduleDetails')){
 		setTimeout("doRefreshPage()",parseInt(10*500));
	}
}
hideProgressBar();
</script>
