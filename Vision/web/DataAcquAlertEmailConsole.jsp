<%@page import="com.vision.vb.DataAcquConsoleVb"%>
<%@page import="com.vision.util.CommonUtils"%>
<%@include file="taglib_includes.jsp" %>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
 <%@page import="com.vision.util.Constants"%>
<%@page import="com.vision.util.ValidationUtil"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<!-- <script type="text/javascript" src="js/StringUtils.js"></script> -->
<%@include file="StringUtils.jsp" %>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<%	
	int PopEmailCtr=0;	
	int popEmailRecCount= 0;
	String actionType = "Clear";
	int pageSize = 20;
	int intDisplaySize     = 20;
	int intPreviousCount   = 0;
	int intNextCount       = 0;
	long totalRows =0;
	int index =0;
	String displayMessage = "";
	String strResult          = "";
  	String strSeverity        = "";
	DataAcquConsoleVb vObjMain = null;
	List<DataAcquConsoleVb> acqList = null;
	ArrayList<Object> acqListData = new ArrayList<Object>();
  	HttpSession httpses = request.getSession();
  	ExceptionCode exceptionCode = null;
  	String defCountry="";
	String defLeBook="";
  	String strDEFAULTCTRYLEBOOK   = "";
	if("Clear".equalsIgnoreCase(actionType)){
		vObjMain = new DataAcquConsoleVb();
	}
	if(httpses.getAttribute("DEFAULT_CTRY_LEBOOK") != null){
		  strDEFAULTCTRYLEBOOK =(String)session.getAttribute("DEFAULT_CTRY_LEBOOK");
		  defCountry=strDEFAULTCTRYLEBOOK.split("\\-")[0];
		  defLeBook=strDEFAULTCTRYLEBOOK.split("\\-")[1];
	}
	if (request.getAttribute("DataAcquAlertEmailConsole") != null) {
		exceptionCode = (ExceptionCode)request.getAttribute("DataAcquAlertEmailConsole");
		vObjMain = (DataAcquConsoleVb)exceptionCode.getOtherInfo();
		acqList = (List<DataAcquConsoleVb>)exceptionCode.getRequest();
		if(exceptionCode.getErrorCode() == 1){
			strSeverity = "S";
			popEmailRecCount =acqList.size();
		}else{
			strSeverity = "F";
			strResult = exceptionCode.getErrorMsg(); 
		}
	}
	if(popEmailRecCount>0){
	 totalRows = vObjMain.getTotalRows();
	 index = (vObjMain.getInternalStatus()==0 ? 1: vObjMain.getInternalStatus());
	 ResourceBundle rsb = CommonUtils.getResourceManger();
 	 displayMessage = (((index-1) * pageSize) +1)+"    "+ CommonUtils.getErrorMsg("to ",rsb) +"    "+ ((index * pageSize) > vObjMain.getTotalRows() ? vObjMain.getTotalRows() : (index * pageSize)) +"    "+ CommonUtils.getErrorMsg("of ",rsb) +"    "+ vObjMain.getTotalRows();
	}
%>
<%if(exceptionCode.getErrorCode() !=1){
  	strResult = exceptionCode.getErrorMsg();
	strResult = strResult.replace("'", "");
	strResult = strResult.replace('"', ' ');
	strResult = strResult.replaceAll("  ", "");
	strResult = strResult.trim();
	if(strResult.indexOf(" ORA-")>0)
		strResult = strResult.substring(0, strResult.indexOf(" ORA-"));
%>
<script>
	var getErrorAlertMsg ='<%=strResult%>'; 
	$.msgBox({
		title:"<message:message code='error' javaScriptEscape='true' />", 
		    content:getErrorAlertMsg,
		    type:"error",
		    afterClose: function() { 
		    	document.getElementById('lightcontentreviewAlert').style.display='none';
				document.getElementById('fadecontentreviewAlert').style.display='none';	
				$('#lightcontentreviewDataAcq > #commonOverlay').remove();
		    }
		});
</script>
<%}%>

<%if(acqList != null){%>
	<script>
	var w=$('#center').parent().width();
	var Cw=(w*56)/100;
	var Lw= (w*22)/100;
	$('.white_overlaycontentreviewAlert').css('left',Lw);
	$('.white_overlaycontentreviewAlert').css('width',Cw);
	$('.white_overlaycontentreviewAlert').css('max-width',Cw);
	$('.white_overlaycontentreviewAlert').css('top','');
	$('.white_overlaycontentreviewAlert').removeClass("top");
	var h=$('#center').parent().height();
	var Ch=(h*80)/100;
	//$('.slidingDivAlert').css('height',Ch);
	
	function navPageEmail(d){
		var index = parseInt(document.getElementById("txtAlertEmailInternalStatus").value);
		if(index == 0)
			index = index + 1;
		index +=d;
		refreshDataProviderEmail(index);	
	}
	
	function refreshDataProviderEmail(start){
		document.getElementById("txtAlertEmailCurrentPage").value = start;
		document.getElementById("txtAlertEmailInternalStatus").value = start;
		
	    if(ajx_req1){
		  	ajx_req1.abort();
	   	}
	   	var queryString = '';
	   	var categoryType='';
		var leBook='';
		var action='drillDownEmailConsole.html';
		var alertType='email';
		var template='';
		var loopCnt='';

		if(document.getElementById('categoryType')){
	   	   categoryType=document.getElementById('categoryType').value;
	   	}
	    if(document.getElementById('alertRowCnt')){
   	 	  loopCnt=document.getElementById('alertRowCnt').value;
     	}
	 	if(document.getElementById('txtLeBook'+loopCnt)){
		  leBook=document.getElementById('txtLeBook'+loopCnt).value;
		}
		var defaultCountry= "<%=defCountry%>"
	   		leBook = defaultCountry+"-"+leBook;
		
     	if(document.getElementById('txtTemplateName'+loopCnt)){
   	 	  template=document.getElementById('txtTemplateName'+loopCnt).value;
     	}
       	var date =$('#labelDataPop1 > span').html();
	 	queryString=queryString+'categoryType='+categoryType; //pass loopcnt and get the template name in controller
     	queryString=queryString+'&leBook='+leBook; //pass loopcnt and get the template name in controller
		queryString=queryString+'&loopCnt='+loopCnt; //pass loopcnt and get the template name in controller
		queryString=queryString+'&template'+loopCnt+'='+template;
		queryString=queryString+'&alertType='+alertType;
    	queryString=queryString+'&businessDate1='+date;
    	
		
		var queryString1 = $("#frmDataAcquConsoleEmailAlert").serialize();
		
	   fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url:action+'?'+queryString,
	       	 data:queryString1,
	    	 type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		 	 beforeSend: function (){
    		    showProgressBar();
  	 	 	 },complete: function (){
	          	hideProgressBar();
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
	
	</script>
	<div class="wowwindow-controlbar">
		<div class="x-tool x-tool-toggle x-tool-collapse-west" title="<message:message code="clickToClose"/>" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;"  onClick="lightclosereviewAlert();" ></div>
		<span class="wowwindow-title"><message:message code="alertEmailForBusinessDate" /></span>
		</div>
	<form  action="post" name="frmDataAcquConsoleEmailAlert" id="frmDataAcquConsoleEmailAlert">
		<input type="hidden" name="htxtoffset" id="htxtAlertEmailoffset" value="<%=acqList.size()%>"/>
		<input type="hidden" name="currentPage" id="txtAlertEmailCurrentPage" value="<%=vObjMain.getCurrentPage()%>"/>
		<input type="hidden" name="internalStatus" id="txtAlertEmailInternalStatus" value="<%=vObjMain.getInternalStatus()%>"/>
		<input type="hidden" name="alertRowCnt" id="alertRowCnt" value=""/>
		<input type="hidden" name="csrfPreventionSalt" id="txtCsrfPreventionSalt" value="<c:out value='${csrfPreventionSalt}'/>"/>
		
		<div class="slidingDivAlert" style="display: block;padding:10px !important;width:auto !important;">
			<table class="display" id="gridtableID">
				<thead>
					<tr>
						<th class="ui-state-default" nowrap style="border-bottom:0px !important;"><message:message code="sequenceId"/></th>
		      			<th class="ui-state-default" nowrap style="border-bottom:0px !important;"><message:message code="dateStamp"/></th>
						<th class="ui-state-default" nowrap style="border-bottom:0px !important;"><message:message code="emailID"/></th>
						<th class="ui-state-default" nowrap style="border-bottom:0px !important;"><message:message code="messageText"/></th>
						<th class="ui-state-default" nowrap style="border-bottom:0px !important;"><message:message code="status"/></th>
		            </tr>
				</thead>
				<tbody>
					<% popEmailRecCount = acqList.size();
					  for (PopEmailCtr = 0; PopEmailCtr < acqList.size(); PopEmailCtr++) {
					 %>
						<tr <%if(PopEmailCtr%2 ==0){%> class="row1" <%}else{%> class="row2"<%}%>>
							<td><%=acqList.get(PopEmailCtr).getSequenceID()%></td>
							<td><%=acqList.get(PopEmailCtr).getDateStamp()%></td>
							<td>
								<a href="#" onClick='displayDetailsEmail("PopEmailID<%=PopEmailCtr%>")'>
					              <%=((acqList.get(PopEmailCtr).getEmailID().length() > 23) ? acqList.get(PopEmailCtr).getEmailID().substring(0, 23) + "..": acqList.get(PopEmailCtr).getEmailID())%>
					            </a>
					            <input type="hidden" name="" id="PopEmailID<%=PopEmailCtr%>" value="<%=acqList.get(PopEmailCtr).getEmailID()%>"/>
							</td>
							<td>
								<a href="#" onClick='displayDetailsEmail("PopEmail<%=PopEmailCtr%>")'>
					              <%=((acqList.get(PopEmailCtr).getMessageText().length() > 23) ? acqList.get(PopEmailCtr).getMessageText().substring(0, 23) + "..": acqList.get(PopEmailCtr).getMessageText())%>
					            </a>
					            <input type="hidden" name="" id="PopEmail<%=PopEmailCtr%>" value="<%=acqList.get(PopEmailCtr).getMessageText()%>"/>
							</td>
							<td><%=acqList.get(PopEmailCtr).getEmailStatus()%></td>
						</tr>
						<%}%>	
						
						<%if(popEmailRecCount<20){ 
						  for(; PopEmailCtr<20; PopEmailCtr++){%>
 								<tr <%if(PopEmailCtr%2 ==0){%> class="row1" <%}else{%> class="row2"<%}%>>
								 <%for(int h=0;h<5;h++){ %><td>&nbsp;</td><%}%>	 
							</tr>
						<%}}%>
				</tbody>
			</table>
<%if (popEmailRecCount >= 1  && "S".equalsIgnoreCase(strSeverity)){%>
 	<hr id="hrcol">
 	<table style="font-family:Arial;font-weight:bold;" border="0" width="100%" cellspacing=0 >
   	<tr>
    	<td width="90%" style="visibility: visible;color:#000;" >&nbsp;&nbsp;
     	<message:message code="displayingRecords" /> <%=displayMessage%>
    	</td>
    	<%if(index > 1){%>
    		<td width="100" class="rgt" style="visibility:visible; cursor: pointer;" >
    		<img id = "imgprevious" onclick="navPageEmail(-1)" src="images/prev_on.gif" title="<message:message code="clickToMovePrevious" />" style="cursor:hand;">
    		</td>
    	<%}else{%>
    		<td width="100" class="rgt" style="visibility:visible;" >
    		<img id = "imgprevious" onclick="" src="images/prev_off.gif" title="" >
    		</td>
    	<%}if ((index * pageSize) < totalRows){%>
    		<td width="100" class="left" style="visibility:visible; cursor: pointer;" >
    		<img id = "imgprevious" onclick="navPageEmail(1);" src="images/next_on.gif" title="<message:message code="clickToMoveNext" />" style="cursor:hand;">
    		</td>
    	<%}else{%>
    		<td width="100" class="left" style="visibility:visible;" >
    		<img id = "imgprevious" onclick="" src="images/next_off.gif" title="" >
    		</td>
    	<%}if (popEmailRecCount > intDisplaySize)
		popEmailRecCount = intDisplaySize ;%>
   </tr>
 </table>
<%}%>
		</div>		
	</form>
</div>
<style type="text/css">
#gridtableID > tbody > tr > td:nth-child(2){
  	text-align:left !important;
  	color:#000;
  	height: 20px;
    padding: 0 3px;
 }
 #gridtableID > tbody > tr > td{
  	text-align:right;
  	color:#000;
  	height: 20px;
    padding: 0 3px;
 }
 .display th{
 	border: 1px solid #DFE8F6 !important;
 }
 .slidingDivAlert > #gridtableID_wrapper{
	 margin-top:0px !important;
 }
 #lightcontentXBRL > .slidingDivSelection > div{
	margin: 0px 10px;
    background: #fff;
    border: 1px solid #999;
    font-family: Arial !important;
    word-break: break-word;
    padding: 2px;
    min-height:250px;
    height:250px;
    overflow:auto;
}
</style>
<script>
function lightclosereviewAlert(){
	document.getElementById('lightcontentreviewAlert').style.display='none';
	document.getElementById('fadecontentreviewAlert').style.display='none';
	document.getElementById('lightcontentreviewAlert').innerHTML='';
	$('#lightcontentreviewDataAcq > #commonOverlay').remove();
	sessionStorage.setItem("popup",'');
}

function displayDetailsEmail(obj){
    $('#lightcontentreviewDataAcq').append('<div id="commonOverlay"></div>');
 	document.getElementById('lightcontentXBRL').style.display='block';
    document.getElementById('fadecontentXBRL').style.display='block';     
    $('#lightcontentXBRL > .slidingDivSelection > div').html($('#'+obj).val());
	return false;
}
function lightcloseXBRL(){
    $('#lightcontentreviewDataAcq > #commonOverlay').remove();
 	document.getElementById('lightcontentXBRL').style.display='none';
    document.getElementById('fadecontentXBRL').style.display='none';     
    $('#lightcontentXBRL > .slidingDivSelection > div').html('');
	return false;
}
</script>
<!-- For XBRL Report Format Type -->
<div id="lightcontentXBRL"  class="white_overlaycontentreviewselection" style="z-index: 99999; display: none; width: 70%; left: 15%; top: 15%; height: 300px; border: 4px solid rgb(18, 93, 132); ">
	<div class="wowwindow-controlbar">
		<div class="close" style="cursor:pointer;margin-top:5px;" onClick="lightcloseXBRL();"></div>	
		<div class="wowwindow-title"><message:message code="alert"/>&nbsp;<message:message code="email"/></div>
	</div>
	<div class="slidingDivSelection x-window-body" style="display:block; background-color:none !important; width:100%; border:none !important; padding-bottom:0px !important;">
	<div>
	 	</div>
	</div>
</div>
<div id="fadecontentXBRL" class="black_overlaycontentselection"></div>
<!-- End XBRL Report Format Type -->
<%}%>