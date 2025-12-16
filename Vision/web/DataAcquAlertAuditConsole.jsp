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
	int PopAuditCtr=0;	
	int popAuditRecCount= 0;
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
	if (request.getAttribute("DataAcquAlertAuditConsole") != null) {
		exceptionCode = (ExceptionCode)request.getAttribute("DataAcquAlertAuditConsole");
		vObjMain = (DataAcquConsoleVb)exceptionCode.getOtherInfo();
		acqList = (List<DataAcquConsoleVb>)exceptionCode.getRequest();
		if(exceptionCode.getErrorCode() == 1){
			strSeverity = "S";
			popAuditRecCount =acqList.size();
		}else{
			strSeverity = "F";
			strResult = exceptionCode.getErrorMsg(); 
		}
	}
	if(popAuditRecCount>0){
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
	
	function navPageAudit(d){
		var index = parseInt(document.getElementById("txtAlertAuditInternalStatus").value);
		if(index == 0)
			index = index + 1;
		index +=d;
		refreshDataProviderAudit(index);	
	}
	
	function refreshDataProviderAudit(start){
		document.getElementById("txtAlertAuditCurrentPage").value = start;
		document.getElementById("txtAlertAuditInternalStatus").value = start;
		
	    if(ajx_req1){
		  	ajx_req1.abort();
	   	}
	   	var queryString = '';
	   	var categoryType='';
		var leBook='';
		var action='drillDownAuditConsole.html';
       	var date =$('#labelDataPop1 > span').html();
		var alertType='audit';
		var template='';
		var loopCnt='';
		var internalStatus='';
		var currentPage='';

		if(document.getElementById('alertRowCnt')){
	   	  loopCnt=document.getElementById('alertRowCnt').value;
	    }
		if(document.getElementById('categoryType')){
	   	   categoryType=document.getElementById('categoryType').value;
	   	}
		if(document.getElementById('txtTemplateName'+loopCnt)){
		   template=document.getElementById('txtTemplateName'+loopCnt).value;
		}
		if(document.getElementById('txtLeBook'+loopCnt)){
		   leBook=document.getElementById('txtLeBook'+loopCnt).value;
		}
		if(document.getElementById('txtCountry'+loopCnt)){
		   country=document.getElementById('txtCountry'+loopCnt).value;
		}
   		leBook = defaultCountry+"-"+leBook;
   		internalStatus = document.getElementById("txtAlertAuditInternalStatus").value;
   		currentPage=document.getElementById('txtAlertAuditCurrentPage').value;
   		
   		var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
	 	queryString=queryString+'categoryType='+categoryType; //pass loopcnt and get the template name in controller
     	queryString=queryString+'&leBook='+leBook; //pass loopcnt and get the template name in controller
		queryString=queryString+'&loopCnt='+loopCnt; //pass loopcnt and get the template name in controller
		queryString=queryString+'&template='+template;
		queryString=queryString+'&alertType='+alertType;
    	queryString=queryString+'&businessDate1='+date;
    	queryString=queryString+'&internalStatus='+internalStatus;
    	queryString=queryString+'&currentPage='+currentPage;
    	queryString=queryString+'&csrfPreventionSalt='+saltToken;
		
		
	   fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url:action+'?'+queryString,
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
		<span class="wowwindow-title"><message:message code="alertAuditForBusinessDate" /></span>
		</div>
	<form  action="post" name="frmDataAcquConsoleAuditAlert" id="frmDataAcquConsoleAuditAlert">
		<input type="hidden" name="htxtoffset" id="htxtAlertAuditoffset" value="<%=acqList.size()%>"/>
		<input type="hidden" name="currentPage" id="txtAlertAuditCurrentPage" value="<%=vObjMain.getCurrentPage()%>"/>
		<input type="hidden" name="internalStatus" id="txtAlertAuditInternalStatus" value="<%=vObjMain.getInternalStatus()%>"/>
		<input type="hidden" name="alertRowCnt" id="alertRowCnt" value=""/>
	
		<div class="slidingDivAlert" style="display: block;padding:10px !important;width:auto !important;">
			<table class="display" id="gridtableID">
				<thead>
					<tr>
						<th class="ui-state-default" nowrap style="border-bottom:0px !important;"><message:message code="sequenceId"/></th>
		      			<th class="ui-state-default" nowrap style="border-bottom:0px !important;"><message:message code="dateStamp"/></th>
						<th class="ui-state-default" nowrap style="border-bottom:0px !important;"><message:message code="description"/></th>
						<th class="ui-state-default" nowrap style="border-bottom:0px !important;"><message:message code="tranType"/></th>
						<th class="ui-state-default" nowrap style="border-bottom:0px !important;"><message:message code="alert"/> <message:message code="tranType"/></th>
						<th class="ui-state-default" nowrap style="border-bottom:0px !important;"><message:message code="status"/></th>
		            </tr>
				</thead>
				<tbody>
					<% popAuditRecCount = 1;
					  for (PopAuditCtr = 0; PopAuditCtr < acqList.size(); PopAuditCtr++) {
					 %>
						<tr <%if(PopAuditCtr%2 ==0){%> class="row1" <%}else{%> class="row2"<%}%>>
							<td><%=acqList.get(PopAuditCtr).getSequenceID()%></td>
							<td><%=acqList.get(PopAuditCtr).getDateStamp()%></td>
							<td>
								<a href="#" onClick='displayDetailsAuditDesc("PopAudit<%=PopAuditCtr%>","PopAuditDetailsTxt<%=PopAuditCtr%>")'>
					              <%=((acqList.get(PopAuditCtr).getDescription().length() > 23) ? acqList.get(PopAuditCtr).getDescription().substring(0, 23) + "..": acqList.get(PopAuditCtr).getDescription())%>
					            </a>
					            <input type="hidden" name="" id="PopAudit<%=PopAuditCtr%>" value="<%=acqList.get(PopAuditCtr).getDescription()%>"/>
					            <input type="hidden" name="" id="PopAuditDetailsTxt<%=PopAuditCtr%>" value="<%=acqList.get(PopAuditCtr).getDataColumn1()%>"/>
							</td>
							<td>
								<a href="#" onClick='displayDetailsAudit("PopAuditTxt<%=PopAuditCtr%>")'>
					              <%=((acqList.get(PopAuditCtr).getMessageText().length() > 23) ? acqList.get(PopAuditCtr).getMessageText().substring(0, 23) + "..": acqList.get(PopAuditCtr).getMessageText())%>
					            </a>
					            <input type="hidden" name="" id="PopAuditTxt<%=PopAuditCtr%>" value="<%=acqList.get(PopAuditCtr).getMessageText()%>"/>
					            
							</td>
							<td style="text-align: left !important;"><%=acqList.get(PopAuditCtr).getStatus()%></td>
							<td style="text-align: left !important;"><%=acqList.get(PopAuditCtr).getAuditStatus()%></td>
						</tr>
						<%}%>	
						
						<%if(popAuditRecCount<20){ 
						  for(; PopAuditCtr<20; PopAuditCtr++){%>
 								<tr <%if(PopAuditCtr%2 ==0){%> class="row1" <%}else{%> class="row2"<%}%>>
								 <%for(int h=0;h<6;h++){ %><td>&nbsp;</td><%}%>	 
							</tr>
						<%}}%>
				</tbody>
			</table>
<%if (popAuditRecCount >= 1  && "S".equalsIgnoreCase(strSeverity)){%>
 	<hr id="hrcol">
 	<table style="font-family:Arial;font-weight:bold;" border="0" width="100%" cellspacing=0 >
   	<tr>
    	<td width="90%" style="visibility: visible;color:#000;" >&nbsp;&nbsp;
     	<message:message code="displayingRecords" /> <%=displayMessage%>
    	</td>
    	<%if(index > 1){%>
    		<td width="100" class="rgt" style="visibility:visible; cursor: pointer;" >
    		<img id = "imgprevious" onclick="navPageAudit(-1)" src="images/prev_on.gif" title="<message:message code="clickToMovePrevious" />" style="cursor:hand;">
    		</td>
    	<%}else{%>
    		<td width="100" class="rgt" style="visibility:visible;" >
    		<img id = "imgprevious" onclick="" src="images/prev_off.gif" title="" >
    		</td>
    	<%}if ((index * pageSize) < totalRows){%>
    		<td width="100" class="left" style="visibility:visible; cursor: pointer;" >
    		<img id = "imgprevious" onclick="navPageAudit(1);" src="images/next_on.gif" title="<message:message code="clickToMoveNext" />" style="cursor:hand;">
    		</td>
    	<%}else{%>
    		<td width="100" class="left" style="visibility:visible;" >
    		<img id = "imgprevious" onclick="" src="images/next_off.gif" title="" >
    		</td>
    	<%}if (popAuditRecCount > intDisplaySize)
		popAuditRecCount = intDisplaySize ;%>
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
function displayDetailsAuditDesc(obj,objDetails){
    $('#lightcontentreviewDataAcq').append('<div id="commonOverlay"></div>');
 	document.getElementById('lightcontentXBRL').style.display='block';
    document.getElementById('fadecontentXBRL').style.display='block';   
    $('#lightcontentXBRL > .slidingDivSelection > div').html("<br>"+$('#'+obj).val());
    $('#lightcontentXBRL > .slidingDivSelection > div').append("<br><hr id='hrcol'><h1 style='font-weight:bold;font-size:12px;'>Details</h1><hr id='hrcol'><br>"+$('#'+objDetails).val());
	return false;
}
function displayDetailsAudit(obj){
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
<div id="lightcontentXBRL"  class="white_overlaycontentreviewselection" style="z-index: 99999; display: none; width: 70%; left: 15%; top: 15%; height:300px; border: 4px solid rgb(18, 93, 132); ">
	<div class="wowwindow-controlbar">
		<div class="close" style="cursor:pointer;margin-top:5px;" onClick="lightcloseXBRL();"></div>	
		<div class="wowwindow-title"><message:message code="alert"/>&nbsp;<message:message code="audit"/>&nbsp;<message:message code="description"/></div>
	</div>
	<div class="slidingDivSelection x-window-body" style="display:block; background-color:none !important; width:100%; border:none !important; padding-bottom:0px !important;">
	<div>
		
	 	</div>
	</div>
</div>
<div id="fadecontentXBRL" class="black_overlaycontentselection"></div>
<!-- End XBRL Report Format Type -->
<%}%>
