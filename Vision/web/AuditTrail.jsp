<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@include file="taglib_includes.jsp" %>
<%@include file="MagnifierFunction.jsp"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
 <%@page import="com.vision.util.Constants"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.wb.MenuWb"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.vb.AuditTrailDataVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<script type="text/javascript" src="js/StringUtils.js"></script>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%	/* JSP Variables Initialisation */
	int intRecCount        = 0;
	String strCategory        = "";
  	String actionType         = "Clear";
  	String strResult          = "";
  	String strSeverity        = "";
  	int Ctr                   = 0;
  	int Ctr2                  = 0;
  	int pageSize = 50;
  	HttpSession httpses       = request.getSession();
  	ArrayList<AuditTrailDataVb> auditTrailDataList     = null;
  	String strMakerName       = "";
	String strVerifierName    = "";
	NumSubTabVb vObjNumTab   = null;
	AuditTrailDataVb vObjMain = null;
	ExceptionCode exceptionCode = null;
	ArrayList<NumSubTabVb> arrListCcyRatesMonthlyStatus = null;
	ArrayList<NumSubTabVb> arrayListBalType = null;
	ArrayList<NumSubTabVb> arrListRecordIndicator = null;
	int queryPopupLength = -1;
	if(session.getAttribute("QueryPopupResult")!=null){
		String listResult =(String) session.getAttribute("QueryPopupResult");
		queryPopupLength = Integer.parseInt(listResult);
	}
	if("Clear".equalsIgnoreCase(actionType)){
		auditTrailDataList = new ArrayList();
		vObjMain = new AuditTrailDataVb();
		auditTrailDataList.add(vObjMain);
	}
	if(request.getAttribute("QueryResults") != null){
		List queryList = (ArrayList)request.getAttribute("QueryResults");
		actionType = (String)queryList.get(0);
		exceptionCode = (ExceptionCode)queryList.get(1);
		vObjMain = (AuditTrailDataVb)exceptionCode.getOtherInfo();
		if(exceptionCode.getErrorCode() == 1){
			strSeverity = "S";
			auditTrailDataList = (ArrayList)exceptionCode.getResponse(); 
		}else{
			strSeverity = "F";
			strResult = exceptionCode.getErrorMsg(); 
		}
		intRecCount = auditTrailDataList.size();
	}
	String strLastMove     = "";
	int intDisplaySize     = Constants.PAGE_DISPLAY_SIZE;
	int intPreviousCount   = 0;
	int intNextCount       = 0;
	long totalRows = vObjMain.getTotalRows();
	int index = (vObjMain.getInternalStatus()==0 ? 1: vObjMain.getInternalStatus());
	int displayMessage = (((index - 1) * pageSize) + 1);
	long dispMsgTot = ((index * pageSize) > vObjMain.getTotalRows() ? vObjMain.getTotalRows() : (index * pageSize));
	long rowsCount = vObjMain.getTotalRows();
%>
<script type="text/javascript" src="js/jquery.dataTables.js"></script>
<script>
screenVerificationReqd = '<%=vObjMain.isVerificationRequired()%>';
actionType = '<%=actionType%>';
isReadOnlyScreen = true;
var intInitIndex = <%if(auditTrailDataList.size()<=0){%>0<%}else{%><%=auditTrailDataList.size() > intDisplaySize ? intDisplaySize : auditTrailDataList.size()-1 %><%}%>;
window.history.forward(-1);
function fnClear(){
	fnSubmitForm("clearAuditTrailData.html","frmAuditTrailData");
}
function fnChangedRecord(intRecordno) {
	document.getElementById("chk"+intRecordno).checked = true;
}
function createControls(intVal, profileAdd){
	for(intIndex = 0; intIndex < intVal; intIndex++){
        if(intIndex==0){
        	 addControls(intIndex,false,profileAdd);
        }else{
        	 var cls="row2";
             if(intIndex%2 ==0){
                 cls="row1";
             }
			$('#gridtableID > tbody').append('<tr id="'+intIndex+'" class="'+cls+'"><td align="center">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td></tr>');
        }
    }
}

var ajx_req1;
function fnReviewView(intIndex){
	var tableName = document.getElementById('txtTableName'+intIndex).innerHTML;	
	var childTableName = document.getElementById('txtChildTableName'+intIndex).innerHTML;
	var reference = document.getElementById('txtReference'+intIndex).value;
	var subReference = document.getElementById('txtSubReference'+intIndex).value;
	var dataCreation = document.getElementById('txtDateCreation'+intIndex).innerHTML;
	var auditMode = document.getElementById('lstAuditMode'+intIndex).value;
	var opetation = '';
	if(auditMode == "SAS")
		opetation = "add";
	else if(auditMode == "SMS")
		opetation = "modify"; 		
	else if(auditMode == "SDS")
		opetation = "delete";
	var queryString='';
	var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
	queryString=queryString+'referenceNo='+reference;
	queryString=queryString+'&subReferenceNo='+subReference;
	queryString=queryString+'&tableName='+tableName;
	queryString=queryString+'&childTableName='+childTableName;
	queryString=queryString+'&auditMode='+auditMode;
	queryString=queryString+'&dateCreation='+dataCreation;
	queryString=queryString+'&makerName='+opetation;
	queryString=queryString+'&verifierName='+tableName;
	queryString=queryString+'&csrfPreventionSalt='+saltToken;
    if(ajx_req1){
	  	ajx_req1.abort();
   	}
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'reviewAuditTrailData.html?'+queryString,
		 	 type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		 	 beforeSend: function (){
		 		document.getElementById('lightcontentreview').style.display='none';
		 	 	document.getElementById('fadecontentreview').style.display='none';	
        		 showProgressBar();
     	     }, complete: function (){
	          	hideProgressBar();
	          	if($('#errorSeverityReview').val() == 'F'){
			    	  document.getElementById('lightcontentreview').style.display='none';
			          document.getElementById('fadecontentreview').style.display='none';
			          $('#commonOverlay').remove();
			          showAlert("<message:message code='error' javaScriptEscape='true' />", ""+$('#errorMsgReview').val()+"", 'error', '');
				}else{
		          	document.getElementById('lightcontentreview').style.display='block';
		         	document.getElementById('fadecontentreview').style.display='block';
		         	$('body').append('<div id="commonOverlay"></div>');
				}
	         	$('.display1').dataTable( {
			 		"scrollY":"450px",
			 		"scrollCollapse": true,
			 		"paging": false,
			 		"searching": false,
			 		"info": false,
			 		"ordering": false,
			 		"destroy": false
			 	 });
    	    },
		 	  success: function(output) {
			 	 if(output!="" && output!="0"){
				 	 $('#lightcontentreview').html(output);
			      }else{
			 		 $('#lightcontentreview').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/></p>');
			      }
	 			}
		  });

}
 
function addControls(intIndex){
    var strInnerHtml = "";
	var tableObj = document.getElementById("gridtableID");
	var e1 = document.createElement('tr');
    var td1 = document.createElement('td');
    var td2 = document.createElement('td');
    var td3 = document.createElement('td');
    var td4 = document.createElement('td');
    var td5 = document.createElement('td');
    var td6 = document.createElement('td');
    if(intIndex % 2==0)
		e1.className  = 'row1';
    else
    	e1.className  = 'row2';
    td1.align='center';
    td2.align='left';
    td3.align='left';
    td4.align='left';
    td5.align='left';
    td6.align='left';

    strInnerHtml= "<label type=text style='padding-left:10px;text-align:left;width: 50px;color:#000;cursor: pointer;' onClick='javascript:fnReviewView("+intIndex+");fnRevDrag();' name='txtSNo" + intIndex + "' id='txtSNo" + intIndex + "'></label>";
    strInnerHtml = strInnerHtml + "<input type = hidden name = 'txtReference" + intIndex + "' id = 'txtReference" + intIndex + "'> ";
    strInnerHtml = strInnerHtml + "<input type = hidden name = 'txtSubReference" + intIndex + "' id = 'txtSubReference" + intIndex + "'> ";
    strInnerHtml = strInnerHtml + "<input type = hidden name = 'lstAuditMode" + intIndex + "' id = 'lstAuditMode" + intIndex + "'> ";
    td1.innerHTML= strInnerHtml;

    td2.innerHTML= "<label type=text style='padding-left:10px;text-align:left;width: 200px;color:#000; cursor: pointer;' onClick='javascript:fnReviewView("+intIndex+");fnRevDrag();' name='txtTableName" + intIndex + "' id='txtTableName" + intIndex + "'></label>";
    td3.innerHTML= "<label type=text style='padding-left:10px;text-align:left;width: 200px;color:#000; cursor: pointer;' onClick='javascript:fnReviewView("+intIndex+");fnRevDrag();' name='txtChildTableName" + intIndex + "' id='txtChildTableName" + intIndex + "'></label>";
    td4.innerHTML= "<label type=text style='padding-left:10px;text-align:left;width: 50px;color:#000; cursor: pointer;' onClick='javascript:fnReviewView("+intIndex+");fnRevDrag();' name='txtAuditMode" + intIndex + "' id='txtAuditMode" + intIndex + "'></label>";
    td5.innerHTML= "<label type=text style='padding-left:10px;text-align:left;width: 100px;color:#000; cursor: pointer;' onClick='javascript:fnReviewView("+intIndex+");fnRevDrag();' name='txtDateCreation" + intIndex + "' id='txtDateCreation" + intIndex + "'></label>";
    td6.innerHTML= "<label type=text style='padding-left:10px;text-align:left;width: 50px;color:#000; cursor: pointer;' onClick='javascript:fnReviewView("+intIndex+");fnRevDrag();' name='txtMaker" + intIndex + "' id='txtMaker" + intIndex + "'></label>";
    e1.appendChild(td1);
	e1.appendChild(td2);
	e1.appendChild(td3);
	e1.appendChild(td4);
	e1.appendChild(td5);
	e1.appendChild(td6);

	if(intIndex==0){
		tableObj.getElementsByTagName('tbody')[0].appendChild(e1);
	}else{
		if($('#gridtableID > tbody > tr#'+intIndex+'').length > 0){
			$('#gridtableID > tbody > tr#'+intIndex+'').html(td1);
			$('#gridtableID > tbody > tr#'+intIndex+'').append(td2);
			$('#gridtableID > tbody > tr#'+intIndex+'').append(td3);
			$('#gridtableID > tbody > tr#'+intIndex+'').append(td4);
			$('#gridtableID > tbody > tr#'+intIndex+'').append(td5);
			$('#gridtableID > tbody > tr#'+intIndex+'').append(td6);
		}else{
			tableObj.getElementsByTagName('tbody')[0].appendChild(e1);
		}
	}
 }
function navPage(d){
	var index = parseInt(document.getElementById("txtMainPageInternalStatus").value);
	if(index == 0)
		index = index + 1;
	index +=d;
	refreshDataProvider1(index);	
}
function refreshDataProvider1(start){
	document.getElementById("isPagination").value = "true";
	document.getElementById("txtMainPageCurrentPage").value = start;
	document.getElementById("txtMainPageInternalStatus").value = start;
	fnSubmitForm("queryAuditTrailData.html","frmAuditTrailData");
}

function fnQuery(){
	fnSubmitPP();
}
function fnSubmitPP(){
	fnSubmitForm("queryAuditTrailData.html","frmAuditTrailData");
}
function disableKeyFields(val){}
$(document).ready(function(){
	if(actionType!='Clear'){
		
	var cenH=$('#center').parent().height();
	var mvH=0;
	var pagH=0;
	var disTabH=0;
	var tabH=0;
	var actH=0;
	
	if($('#tableID').length>0){
		tabH=$('#tableID').height()+35;
	}
	if($('#divMakerVerifierInner').length>0){
		mvH=$('#divMakerVerifierInner').height();
	}
	if($('#divMakerVerifier')){
		pagH=$('#divMakerVerifier').height();
	}
	if($('.display > thead > tr').length>0){
		disTabH=$('.display > thead > tr').height();
	}
	
	var dataH=cenH - (tabH + pagH + mvH + disTabH); 
	var maxH=(dataH/cenH)*100;
	var maxDataH=(maxH/100)*cenH;
	table=$('.display').dataTable( {
		"scrollY":""+dataH+"px",
		"scrollCollapse": true,
		"paging": false,
		"searching": false,
		"info": false,
		"ordering": false,
		"destroy": false,
		"bAutoWidth": false,
        "columns": [
                  { width: "6%" },
                  { width: "27%" },
                  { width: "27%" },
                  { width: "10%" },
                  { width: "20%" },
                  { width: "11%" }
              ]
	     });
	if($('.dataTables_scrollBody').length>0){
    	$('.dataTables_scrollBody').css('max-height',maxDataH + "px");
    }
	table.fnAdjustColumnSizing(false);
	var t = setTimeout(function () { table.fnAdjustColumnSizing(false);}, 100);

		$(window).resize( function () {
			table.fnAdjustColumnSizing(false);
			var t = setTimeout(function () { table.fnAdjustColumnSizing(false);}, 100);
        });
	}
		if(actionType=='Clear'){
			sessionStorage.setItem("popup",'');
			document.getElementById('gridtableID').style.display="none";
			
		}
		if(actionType == 'QueryResults' && $('#txtRecodCount').val() <= 1){
			$('.display').css('display','none');
		}
});

</script>
<form method="POST" name="frmAuditTrailData" id="frmAuditTrailData">
	<input type="hidden" name="MainPageInternalStatus" id="txtMainPageInternalStatus" value="<%=vObjMain.getInternalStatus() %>"/>
	<input type="hidden" name="MainPageCurrentPage" id="txtMainPageCurrentPage" value="<%=vObjMain.getCurrentPage() %>"/>
	<input type="hidden" name="MainPageTotalRows" id="txtMainPageTotalRows" value="<%=vObjMain.getTotalRows() %>"/>
	<input type="hidden" id="txtRecodCount" name="txtRecodCount" value="<%=intRecCount%>"/>
	<input type="hidden" name="isPagination" id="isPagination" value="false"/>
	<input type= "hidden" name="htxtoffset" value="<%=auditTrailDataList.size()%>">
	<input type="hidden" id="idPreviousActionType" name="previousActionType"/>	
	<table width="100%" cellspacing="0" cellpadding="0" border="0" id="tableID" style="margin-bottom:10px;">
	<input type="hidden" name="csrfPreventionSalt" id="txtCsrfPreventionSalt" value="<c:out value='${csrfPreventionSalt}'/>"/>	
		<tr>
			<td><message:message code="tableName" />&nbsp;<span style="color:red;">*</span></td>
			<td>
				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="tableName" style="width: 240px;text-align: left;text-transform: uppercase"
				maxlength="40" id="txtTableName" value="<%=vObjMain.getTableName()%>" onkeypress="return fnEnterAlphaNumberSpecialChars(event, this,'_');" 
				onBlur="fnEnterAlphaNumberSpecialChars(event, this,'_');">
				<img src="images/nav_screen_23.png" class='magimg' id='imgMrlAttribute' onclick="fnTableName('txtTableName', '','<message:message code='tableName' />')"/>				
			</td>
			<td><message:message code="childTableName" /></td>
			<td>
				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="childTableName" style="width: 240px;text-align: left;text-transform: uppercase"
				maxlength="40" id="txtChildTableName" value="<%=vObjMain.getChildTableName()%>" onkeypress="return fnEnterAlphaNumberSpecialChars(event, this,'_');" 
				onBlur="fnEnterAlphaNumberSpecialChars(event, this,'_'); ">
				<img src="images/nav_screen_23.png" class='magimg' id='imgMrlAttribute' onclick="fnTableName('txtChildTableName', '', '<message:message code='tableName' />')"/>
			</td>
		</tr>
		<tr>
			<td id="tdID"><message:message code="fromDate" /></td>
			<td id="tdID">
				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" style="width: 240px;background-color: white" value="<%=vObjMain.getFromDate()%>"
				 name="fromDate" readonly="readonly" id="txtFromDate" maxlength=10 />
			</td>
			<td id="tdID"><message:message code="toDate" /></td>
			<td id="tdID">
				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" style="width: 240px;background-color: white" value="<%=vObjMain.getToDate()%>"
				 name="toDate" readonly="readonly" id="txtToDate" maxlength=10 />
			</td>
		</tr>	
		<tr>		
			<td id="tdID"><message:message code="auditMode" /></td>
			<td id="tdID">
			  <select style="width:247px;" id="lstGenericOfficeAccount" name="auditMode" class='chosen-select'>
				<option value="-1" ><message:message code="select" /></option>
				<option <% if("SAS".equalsIgnoreCase(vObjMain.getAuditMode())){%> selected<% }%> value="SAS"><message:message code="add"/></option>
	         	<option <% if("SMS".equalsIgnoreCase(vObjMain.getAuditMode())){ %> selected <% }%> value="SMS"><message:message code="modify"/></option>
	         	<option <% if("SDS".equalsIgnoreCase(vObjMain.getAuditMode())){ %> selected <% }%> value="SDS"><message:message code="delete"/></option>
				</select>
			</td>
			<td id="tdID"><message:message code="user" /></td>
			<td id="tdID">
				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="maker" style="width: 240px;text-align: left;"
				onkeypress="return blockNonNumbers(this, event, false, false);" onKeyUp="blockNonNumbers(this, event, false, false);"
				maxlength="6" id="txtUserId" value="<%=vObjMain.getMaker() == 0? "" : vObjMain.getMaker()%>">
				<img src="images/nav_screen_23.png" class='magimg' id='imgMrlAttribute' onclick="fnUserId('txtUserId', '','<message:message code='user' />')"/>
			</td>
		</tr>
	</table>

	   <table  class="display" id="gridtableID">
           <thead>
                <tr>
					<th style="width:6%" class="ui-state-default" nowrap><message:message code="siNo"/></th>
			        <th style="width:27%" class="ui-state-default" nowrap><message:message code="tableName" /></th>
			        <th style="width:27%" class="ui-state-default" nowrap><message:message code="childTableName" /></th>
			        <th style="width:10%" class="ui-state-default" nowrap><message:message code="auditMode" /></th>  
			        <th style="width:20%" class="ui-state-default" nowrap><message:message code="dateCreation" /></th>
			        <th style="width:11%" class="ui-state-default" nowrap><message:message code="maker" /></th>
	             </tr>
            </thead>
			<tbody></tbody>
		</table>
		
<script>
<%if (actionType.equalsIgnoreCase("Clear") == false && auditTrailDataList.size() > 0 ){%>
	document.frmAuditTrailData.htxtoffset.value = <%=auditTrailDataList.size()%>
	<%int intidx = 0;
	for(AuditTrailDataVb auditTrailDataVb : auditTrailDataList){%>
			addControls(<%=intidx%>);
         	document.getElementById("txtSNo" + <%=intidx%>).innerHTML = "<%=auditTrailDataVb.getSerialNo()%>";
         	document.getElementById("txtTableName" + <%=intidx%>).innerHTML = "<%=auditTrailDataVb.getTableName()%>";
         	document.getElementById("txtSubReference" + <%=intidx%>).value = "<%=auditTrailDataVb.getSubReferenceNo()%>";
         	document.getElementById("txtReference" + <%=intidx%>).value = "<%=auditTrailDataVb.getReferenceNo()%>";
         	document.getElementById("txtChildTableName" + <%=intidx%>).innerHTML = "<%=auditTrailDataVb.getChildTableName()%>";
         	<% String auditMod = ""; 
         	if("SAS".equalsIgnoreCase(auditTrailDataVb.getAuditMode()))
         		auditMod = "Add";
         	else if("SMS".equalsIgnoreCase(auditTrailDataVb.getAuditMode()))
         		auditMod = "Modify";
         	else 
         		auditMod = "Delete"; %>
         	document.getElementById("txtAuditMode" + <%=intidx%>).innerHTML = "<%=auditMod%>";
         	document.getElementById("lstAuditMode" + <%=intidx%>).value = "<%=auditTrailDataVb.getAuditMode()%>";
         	document.getElementById("txtDateCreation" + <%=intidx%>).innerHTML = "<%=auditTrailDataVb.getDateCreation()%>";
         	document.getElementById("txtMaker" + <%=intidx%>).innerHTML = "<%=auditTrailDataVb.getMaker()!=0?""+auditTrailDataVb.getMaker():""%>";
	<%intidx++;
	}
	if(intRecCount < 50){
		for(intRecCount=intRecCount+1;intRecCount<50;intRecCount++){
		%>
		$('#gridtableID > tbody').append('<tr id="<%=intRecCount-1%>" <%if(intRecCount%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>><td align="center">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td></tr>');
	<%}}
}else {%>
	createControls(50, addProfile);
<%}%>


$(function() {
	$('#txtFromDate').datepick();
	$('#txtToDate').datepick();
});
document.getElementById('idPreviousActionType').value = actionType;
</script>


<div width="100%" id="divMakerVerifier">
<%if (intRecCount >= 1 && !"F".equalsIgnoreCase(strSeverity)){%>
<script>
 	document.getElementById('gridtableID').style.visibility= "visible";
</script>
<hr style=" BOTTOM: 3em; color: #87A4CC !important; "/>
<table style="font-family:Arial;font-weight:bold;font-size:12px;" border="0" width="100%" cellspacing=0 >
   	<tr>
    	<td width="90%" style="visibility: visible;color:#000;" >&nbsp;&nbsp;
     	<message:message code="displayingRecords" /> <%=displayMessage%> <message:message code="to" /> <%=dispMsgTot%> <message:message code="of" /> <%=rowsCount%>
    	</td>
    	<%if(index > 1){%>
    		<td width="100" class="rgt" style="visibility:visible; cursor: pointer;" >
    		<img id = "imgprevious" onclick="navPage(-1)" src="images/prev_on.gif" title="<message:message code="clickToMovePrevious" />" style="cursor:hand;">
    		</td>
    	<%}else{%>
    		<td width="100" class="rgt" style="visibility:visible;" >
    		<img id = "imgprevious" onclick="" src="images/prev_off.gif" title="" >
    		</td>
    	<%}if ((index * pageSize) < totalRows){%>
    		<td width="100" class="left" style="visibility:visible; cursor: pointer;" >
    		<img id = "imgprevious" onclick="navPage(1);" src="images/next_on.gif" title="<message:message code="clickToMoveNext" />" style="cursor:hand;">
    		</td>
    	<%}else{%>
    		<td width="100" class="left" style="visibility:visible;" >
    		<img id = "imgprevious" onclick="" src="images/next_off.gif" title="" >
    		</td>
    	<%}if (intRecCount > intDisplaySize)
		intRecCount = intDisplaySize ;%>
   </tr>
 </table>
<%}%>
</div>
<% if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length() > 0){
	if("F".equalsIgnoreCase(strSeverity)){%>
		<script>
			actionType = '<%=vObjMain.getPreviousActionType()%>';
			showAlert("<message:message code='error' javaScriptEscape='true' />", "<%=strResult%>", 'error', '');
			document.getElementById('gridtableID').style.display="none";
		</script>	
<%}else if("S".equalsIgnoreCase(strSeverity)){%>
		<script>
			document.frmAuditTrailData.txtMainPageTotalRows.value = 0;
			showAlert("<message:message code='success' javaScriptEscape='true' />", "<%=strResult%>", 'error', '');
			enableFormItems(true);
			document.getElementById("divMakerVerifier").style.display='none';
		</script>
<%}}%>
</form>

	
<div id="lightcontentreview" class="white_overlaycontentreview">
	<div class="wowwindow-controlbar">
		<div onclick="lightclosereview();" title="<message:message code="clickToClose"/>"
			style="cursor: pointer; background-position: 0px 0px !important; margin-top: 5px;"
			class="x-tool x-tool-toggle x-tool-collapse-west"></div>
		<span class="wowwindow-title"></span>
	</div>
	<div class="slidingDivreview"
		style="display: block; background-color: #000; width: 560px; border-bottom-width: 3px !important;">
	</div>
</div>
<div id="fadecontentreview" class="black_overlaycontentreview"></div>
	
<div id="lightcontent" class="white_overlaycontent">
	<div class="wowwindow-controlbar">
		<div onclick="lightclose();" title="<message:message code="clickToClose"/>" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
		<div id="show_hide" title="<message:message code="clickToMinimize"/>" style="margin-top:5px;cursor:pointer;" class="x-tool x-tool-toggle "></div>
		<span class="wowwindow-title"><message:message code="mrlTolerance" />&nbsp;&nbsp; <message:message code="query" /></span>
	</div>
	<div class="slidingDiv" style="display: block;background-color:#000;height:500px;width:560px;">
	</div>
</div>
<div id="fadecontent" class="black_overlaycontent"></div>
<%if (queryPopupLength>2) { %>
<script>
if( sessionStorage.getItem("popup")!=''){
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
<style>
.black_overlaycontentreview{
    background-color: #000000;
    display: none;
    height: 100%;
    left: 0;
    opacity: 0.2;
    position: absolute;
    top: 0;
    width: 100%;
}

</style>
<script type="text/javascript">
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
</script>