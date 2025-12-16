<%@page import="com.vision.vb.AdfSchedulesDetailsVb"%>
<%@page import="com.vision.util.CommonUtils"%>
<%@include file="taglib_includes.jsp" %>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
 <%@page import="com.vision.util.Constants"%>
<%@page import="com.vision.util.ValidationUtil"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<script type="text/javascript" src="js/StringUtils.js"></script>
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
  	AdfSchedulesDetailsVb vObjMain = null;
	List<AdfSchedulesDetailsVb> acqList = null;
	ArrayList<Object> acqListData = new ArrayList<Object>();
  	HttpSession httpses = request.getSession();
  	ExceptionCode exceptionCode = null;
	String defCountry="";
	String defLeBook="";
  	String strDEFAULTCTRYLEBOOK   = "";
	if("Clear".equalsIgnoreCase(actionType)){
		vObjMain = new AdfSchedulesDetailsVb();
	}
	if(httpses.getAttribute("DEFAULT_CTRY_LEBOOK") != null){
		  strDEFAULTCTRYLEBOOK =(String)session.getAttribute("DEFAULT_CTRY_LEBOOK");
		  defCountry=strDEFAULTCTRYLEBOOK.split("\\-")[0];
		  defLeBook=strDEFAULTCTRYLEBOOK.split("\\-")[1];
	}
	if (request.getAttribute("QueryResults") != null) {
		exceptionCode = (ExceptionCode)request.getAttribute("QueryResults");
		vObjMain = (AdfSchedulesDetailsVb)exceptionCode.getOtherInfo();
		acqList = (List<AdfSchedulesDetailsVb>)exceptionCode.getRequest();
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
	$( "#lightcontentreviewAlert" ).draggable({
   	    containment: "body",
   	    cursor: "move",
   	    handle:".wowwindow-controlbar"
	});

	function lightclosereviewAlert(){
		document.getElementById('lightcontentreviewAlert').style.display='none';
		document.getElementById('fadecontentreviewAlert').style.display='none';
		document.getElementById('lightcontentreviewAlert').innerHTML='';
		$('#lightcontentSelection > #commonOverlay').remove();
	}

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
	
	$(window).resize( function () {
		tablePop2.fnAdjustColumnSizing(false);
		var t = setTimeout(function () { tablePop2.fnAdjustColumnSizing(false);}, 100);
     });
    
	 function navPageAudit(d){
		var index = parseInt(document.getElementById("txtAlertAuditPopInternalStatus").value);
		if(index == 0)
			index = index + 1;
		index +=d;
		refreshDataProviderAudit(index);	
	 }
	
	 function refreshDataProviderAudit(start){
		document.getElementById("txtAlertAuditPopCurrentPage").value = start;
		document.getElementById("txtAlertAuditPopInternalStatus").value = start;

	    if(ajx_req1){
		  	ajx_req1.abort();
	   	}

		var queryString = '';
		var template='';
		var country='';
		var leBook='';
		var date =$('#labelDataPop1 > span').html();
		var businessDate='';
		var feedDate='';
		var loopCnt='';
		var internalStatus='';
		var currentPage='';

		if(document.getElementById('alertRowCnt')){
		   loopCnt=document.getElementById('alertRowCnt').value;
		}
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
		var internalStatus = document.getElementById("txtAlertAuditPopInternalStatus").value;
		var currentPage=document.getElementById('txtAlertAuditPopCurrentPage').value;
		
	 	queryString=queryString+'&country='+country;
	 	queryString=queryString+'&leBook='+leBook;
		queryString=queryString+'&templateName='+template;
		queryString=queryString+'&businessDate='+businessDate;
		queryString=queryString+'&feedDate='+feedDate;
		queryString=queryString+'&internalStatus='+internalStatus;
    	queryString=queryString+'&currentPage='+currentPage;
		
    	fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url:'adfSchedulesAudit.html?'+queryString,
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
 	function displayDetailsAudit(obj,objDetails){
	    $('#lightcontentreviewAlert').append('<div id="commonOverlay"></div>');
	 	document.getElementById('lightcontentXBRL').style.display='block';
	    document.getElementById('fadecontentXBRL').style.display='block';   
	    $('#lightcontentXBRL > .slidingDivSelection > div').html("<br>"+$('#'+obj).html());
	    $('#lightcontentXBRL > .slidingDivSelection > div').append("<br><hr id='hrcol'><h1 style='font-weight:bold;font-size:12px;'>Details</h1><hr id='hrcol'><br>"+$('#'+objDetails).html());
		return false;
	}
 	function lightcloseXBRL(){
 	    $('#lightcontentreviewAlert > #commonOverlay').remove();
 	 	document.getElementById('lightcontentXBRL').style.display='none';
 	    document.getElementById('fadecontentXBRL').style.display='none';     
 	    $('#lightcontentXBRL > .slidingDivSelection > div').html('');
 		return false;
 	}
	</script>
	<div class="wowwindow-controlbar">
		<div class="x-tool x-tool-toggle x-tool-collapse-west" title="<message:message code="clickToClose"/>" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;"  onClick="lightclosereviewAlert();" ></div>
		<span class="wowwindow-title"><message:message code="adfSchedulesDetails" /> <message:message code="audit" /></span>
	</div>
	<form  action="post" name="frmAdfSchedulesConsoleAudit" id="frmAdfSchedulesConsoleAudit">
		<input type="hidden" name="htxtoffset" id="htxtAlertAuditoffset" value="<%=acqList.size()%>"/>
		<input type="hidden" name="currentPage" id="txtAlertAuditPopCurrentPage" value="<%=vObjMain.getCurrentPage()%>"/>
		<input type="hidden" name="internalStatus" id="txtAlertAuditPopInternalStatus" value="<%=vObjMain.getInternalStatus()%>"/>
		<input type="hidden" name="alertRowCnt" id="alertRowCnt" value=""/>
		
		<div class="slidingDivAlert" style="display: block;padding:10px !important;width:auto !important;">
			<table class="display" id="gridtableID">
				<thead>
					<tr>
		      			<th class="ui-state-default" nowrap style="border-bottom:0px !important;"><message:message code="sequenceId"/></th>
						<th class="ui-state-default" nowrap style="border-bottom:0px !important;"><message:message code="description"/></th>
						<th class="ui-state-default" nowrap style="border-bottom:0px !important;"><message:message code="dateStamp"/></th>
		            </tr>
				</thead>
				<tbody>
					<% if(popAuditRecCount >0){
						popAuditRecCount = 1;
					  for (PopAuditCtr = 0; PopAuditCtr < acqList.size(); PopAuditCtr++) {
					 %>
						<tr <%if(PopAuditCtr%2 ==0){%> class="row1" <%}else{%> class="row2"<%}%>>
							<td nowrap style="text-align:center;"><%=acqList.get(PopAuditCtr).getAuditTrailSequenceId()%></td>
							<td nowrap><%=acqList.get(PopAuditCtr).getDateTimeStamp()%></td>
							<td>
							<a href="#" onClick='displayDetailsAudit("PopAudit<%=PopAuditCtr%>", "PopAuditTxt<%=PopAuditCtr%>")'>
					              <%=acqList.get(PopAuditCtr).getAuditDescription()%>
					            </a>
					            <label style="display:none;" id="PopAudit<%=PopAuditCtr%>"><%=acqList.get(PopAuditCtr).getAuditDescription()%></label>
					            <label style="display:none;" id="PopAuditTxt<%=PopAuditCtr%>"><%=acqList.get(PopAuditCtr).getAuditDescriptionDetail()%></label>
					        </td>
						</tr>	
				 	<%}}else{
				 	%>
					 	<tr class="row2" style="height: 22px !important">
							<td width="100%" colspan=3 align=center style="color: red; text-align: center;"><message:message code="sorryNoRecordsFound" /></td>
						</tr>
				 	<%}%>	
						
						<%if(popAuditRecCount<20){ 
						  for(; PopAuditCtr<20; PopAuditCtr++){%>
 								<tr <%if(PopAuditCtr%2 ==0){%> class="row1" <%}else{%> class="row2"<%}%>>
								 <%for(int h=0;h<3;h++){ %><td>&nbsp;</td><%}%>	 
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
<style type="text/css">
.slidingDivAlert .ui-state-default{
	color: #FFF !important;
    font-weight: bold !important;
    background: linear-gradient(rgba(99, 158, 189, 1), #004E78) repeat scroll 0% 0% transparent !important;
}
.slidingDivAlert #gridtableID > tbody > tr > td:nth-child(2) {
    text-align: left !important;
    color: #000;
    height: 20px;
    padding: 0 3px;
}
.slidingDivAlert .dataTables_scrollBody > table{
	border-bottom:0px !important;
}

</style>
<!-- For XBRL Report Format Type -->
<div id="lightcontentXBRL"  class="white_overlaycontentreviewselection" style="z-index: 99999; display: none; width: 70%; left: 15%; top: 15%; height:300px; border: 4px solid rgb(18, 93, 132); ">
	<div class="wowwindow-controlbar">
		<div class="close" style="cursor:pointer;margin-top:5px;" onClick="lightcloseXBRL();"></div>	
		<div class="wowwindow-title"><message:message code="alert"/>&nbsp;<message:message code="audit"/>&nbsp;<message:message code="description"/></div>
	</div>
	<div class="slidingDivSelection x-window-body" style="display:block; background-color:none !important; width:100%; border:none !important; padding-bottom:0px !important;">
	<div id="contentDiv" style="height: 260px;overflow: auto;">
	</div>
	</div>
</div>
<div id="fadecontentXBRL" class="black_overlaycontentselection"></div>
<!-- End XBRL Report Format Type -->
<%}%>
