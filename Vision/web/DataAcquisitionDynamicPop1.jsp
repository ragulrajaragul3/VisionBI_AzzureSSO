<%@page import="com.vision.util.CommonUtils"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.wb.DataAcquisitionDynamicWb"%>
<%@page import="com.vision.vb.DataAcquisitionDynamicVb"%>
<%@page import="com.vision.vb.VisionUsersVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<%@taglib uri="http://www.springframework.org/tags" prefix="message"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<script src="js/jquery-ui.js"></script>
<%/* JSP Variables Initialisation */
  	String strResult       = "";
  	ArrayList arrListMain  = null;
  	long intMaker           = 0;
  	int intApproveEnabling = 0;
  	int intRecCount        = 0;
  	int Ctr                = 0;
  	String strSeverity = "";
  	int pageSize = 20;
  	VisionUsersVb visionUsersVb = new VisionUsersVb();
  	String strArrFlag[]    = null;
	String strLastMove     = "NEXT";
	int intDisplaySize     = 20;
	int intPreviousCount   = 0;
	int intNextCount       = 0;
	DataAcquisitionDynamicVb vObjMain = null;
	ExceptionCode exceptionCode = null;
	if(session.getAttribute("userDetails")!=null)
		visionUsersVb = (VisionUsersVb)session.getAttribute("userDetails");
 	if(request.getAttribute("queryPopupList") != null){
		arrListMain = (ArrayList)request.getAttribute("queryPopupList");
		intRecCount = arrListMain.size();
		vObjMain = (DataAcquisitionDynamicVb)arrListMain.get(0);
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
		arrListMain = (ArrayList)exceptionCode.getOtherInfo();
		intRecCount = arrListMain.size();
		vObjMain = (DataAcquisitionDynamicVb)arrListMain.get(0);		
	}
 	long totalRows = vObjMain.getTotalRows();
 	intMaker = visionUsersVb.getVisionId();
 	int index = (vObjMain.getInternalStatus()==0 ? 1: vObjMain.getInternalStatus());
 	ResourceBundle rsb = CommonUtils.getResourceManger();
 	String displayMessage = (((index-1) * pageSize) +1)+"    "+ CommonUtils.getErrorMsg("to ",rsb) +"    "+ ((index * pageSize) > vObjMain.getTotalRows() ? vObjMain.getTotalRows() : (index * pageSize)) +"    "+ CommonUtils.getErrorMsg("of ",rsb) +"    "+ vObjMain.getTotalRows();
%>
<script>
function displayDetails(varcountry,varleBook,highid){	
	if(highid!='0'){
		$("table.display1 > tbody > tr").removeAttr('style');
		$("table.display1 > tbody > tr td a").css('color','#000');
	
	   	$("table.display1 > tbody > tr#"+highid+"").css('background-color','#29abe1');
	   	$("table.display1 > tbody > tr#"+highid+" a").css('color','#000');
	}
   document.frmDataAcq.txtCountry.disabled = false;
   document.frmDataAcq.txtCountry.value = varcountry;
   document.frmDataAcq.txtLeBook.disabled = false;
   document.frmDataAcq.txtLeBook.value = varleBook;
   document.frmDataAcq.txtTemplateName.value = '<%=vObjMain.getTemplateName()%>';
   document.frmDataAcq.txtTemplateDesc.value = '<%=vObjMain.getTemplateDesc()%>';           
   document.frmDataAcq.txtSubAdfNumber.value = '<%=vObjMain.getSubAdfNumber()%>';
   document.frmDataAcq.lstTemplateControlStatus.value ='<%=vObjMain.getTemplateControlStatus()%>';     
   document.frmDataAcq.txtFilePattern.value ='<%=vObjMain.getFilePattern()%>';                
   document.frmDataAcq.txtExcelFilePattern.value ='<%=vObjMain.getExcelFilePattern()%>';           
   document.frmDataAcq.txtExcelTemplateId.value  ='<%=vObjMain.getExcelTemplateId()%>';        
   document.frmDataAcq.lstConnectivityType.value ='<%=vObjMain.getConnectivityType()%>';          
   document.frmDataAcq.txtConnectivityDetails.value='<%=vObjMain.getConnectivityDetails()%>';       
   document.frmDataAcq.lstDatabaseType.value ='<%=vObjMain.getConnectivityDetails()%>';       
   document.frmDataAcq.txtDatabaseConnectivityDetails.value ='<%=vObjMain.getDatabaseConnectivityDetails()%>';
   document.frmDataAcq.lstAcquisitionProcessType.value ='<%=vObjMain.getAcquisitionProcessType()%>';     
   document.frmDataAcq.txtServerFolderDetails.value = '<%=vObjMain.getServerFolderDetails()%>';      
   document.frmDataAcq.txtAdfstartDay.value ='<%=vObjMain.getAdfStartDay()%>';               
   document.frmDataAcq.txtAdfStartTime.value ='<%=vObjMain.getAdfStartTime()%>';               
   document.frmDataAcq.txtAdfEndday.value  = '<%=vObjMain.getAdfEndDay()%>';               
   document.frmDataAcq.txtAdfEndTime.value = '<%=vObjMain.getAdfEndTime()%>';               
   document.frmDataAcq.lstSourceScriptType.value ='<%=vObjMain.getSourceScriptType()%>';           
   document.frmDataAcq.txtSourceServerScript.value='<%=vObjMain.getSourceServerScript()%>';         
   document.frmDataAcq.lstTargetScriptType.value ='<%=vObjMain.getTargetScriptType()%>';          
   document.frmDataAcq.txtTargetServerScript.value ='<%=vObjMain.getTargetServerScript()%>';         
   document.frmDataAcq.lstreadinessScriptType.value ='<%=vObjMain.getReadinessScriptType()%>';        
   document.frmDataAcq.txtAcquisitionReadinessScripts.value ='<%=vObjMain.getAcquisitionReadinessScripts()%>';
   document.frmDataAcq.lstPreactivityScriptType.value ='<%=vObjMain.getPreactivityScriptType()%>';       
   document.frmDataAcq.txtPreactivityScripts.value ='<%=vObjMain.getPreactivityScripts()%>';        
   document.frmDataAcq.txtIntegrityScriptName.value ='<%=vObjMain.getIntegrityScriptName()%>';        
   document.frmDataAcq.lstFrequencyProcess.value ='<%=vObjMain.getFrequencyProcess()%>';          
   document.frmDataAcq.txtProcessSequence.value  ='<%=vObjMain.getProcessSequence()%>';          
   document.frmDataAcq.txtDateLastExtraction.value ='<%=vObjMain.getDateLastExtraction()%>';         
   document.frmDataAcq.lstIntegrityScriptType.value ='<%=vObjMain.getIntegrityScriptType()%>';       
   document.frmDataAcq.lstDataAcqStatus.value ='<%=vObjMain.getDataAcqStatus()%>';             
   document.frmDataAcq.lstRecordIndicator.value ='<%=vObjMain.getRecordIndicator()%>'; 
   document.frmDataAcq.chkmandatoryFlag.value ='<%=vObjMain.getMandatoryFlag()%>';            

	fnSubmitPP();
}

$(function(){ // DOM READY shorthand

	$('#show_hide').click(function( e ){
        e.preventDefault();
       	if(document.getElementById('lightcontentreview')){
        	document.getElementById('lightcontentreview').style.display='none';
        	document.getElementById('fadecontentreview').style.display='none';
        }
    	$(".slidingDiv").slideToggle();
        $(this).toggleClass("expanded");
        if(screen.height<=768){
        	$('.white_overlaycontent').toggleClass("expand1");
        }else{
        	$('.white_overlaycontent').toggleClass("expand");
        }
        $('#lightcontent').removeAttr('style');
         var c=$('#lightcontent').attr('class');
	     if(c=='white_overlaycontent ui-draggable expand' || c=='white_overlaycontent ui-draggable expand1' || c=='white_overlaycontent expand' || c=='white_overlaycontent expand1'){
	 		$('#lightcontent').css('border','none');
	     }else{
		    /* $('#lightcontent').css('border','3px solid #34549A'); */
	     }
		$('#lightcontent').css('width','585px');
        $('#lightcontent').css('display','block');
        $('#lightcontent').css('cursor','move');
        $('#lightcontent').css('z-index','1002');
        var w=$('#center').parent().width();
		var aw=(w-600)/2;
		$('.white_overlaycontent').css('left',aw);
		$('.white_overlaycontent').css('right',aw);
		$('#lightcontent').css('width','585px');
		
    });
});

$( "#lightcontent" ).draggable({
   	    containment: "body",
   	    cursor: "move",
   	    handle:".wowwindow-controlbar"
});
function navPage(d){
	var index = parseInt(document.getElementById("txtPopInternalStatus").value);
	if(index == 0)
		index = index + 1;
	index +=d;
	refreshDataProvider(index);	
}
function refreshDataProvider(start){
	document.getElementById("txtPopCurrentPage").value = start;
	document.getElementById("txtPopInternalStatus").value = start;
	document.getElementById('lightcontent').style.display='block';
	document.getElementById('fadecontent').style.display='block';
	
    if(ajx_req1){
	  	ajx_req1.abort();
   	}
   	var queryString = '';
   	queryString=queryString+'currentPage='+start;
   	queryString=queryString+'&totalRows='+document.getElementById("txtPopTotalRows").value;
   	queryString=queryString+'&internalStatus='+start;
   	queryString = $("#frm_winpopup").serialize();
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'queryPopupDataAcquisitionDynamic.html?'+queryString,
		 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		 	  beforeSend: function (){
         		 showProgressBar();
      	      },complete: function (){
		          	hideProgressBar();
		        	document.getElementById('lightcontent').style.display='block';
					document.getElementById('fadecontent').style.display='block';		
     	  	  },success: function(output) {
			 	 if(output!=""){
				 	$('#lightcontent').html(output);
				 	sessionStorage.setItem("popup",output);
			      }else{
			 		$('#lightcontent').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound" javaScriptEscape="true" /></p>');
			      }
	 			}
		  });
}

</script>

<FORM NAME="frm_winpopup" METHOD="POST" id="frm_winpopup">
<!-- Pagination Perpose -->
<input type="hidden" name="currentPage" id="txtPopCurrentPage" value="<%=vObjMain.getCurrentPage()%>"/>
<input type="hidden" name="totalRows" id="txtPopTotalRows" value="<%=vObjMain.getTotalRows()%>"/>
<input type="hidden" name="internalStatus" id="txtPopInternalStatus" value="<%=vObjMain.getInternalStatus()%>"/>
<input type="hidden" name="txtRecodCount" value="<%=intRecCount%>"/>
<input type="hidden" name="csrfPreventionSalt" id="txtCsrfPreventionSalt" value="<c:out value='${csrfPreventionSalt}'/>"/>

<!-- Query Based on main page fields -->
<input type="hidden" name="country" id="txtCountry" value="<%=vObjMain.getCountry()%>"/>
<input type="hidden" name="leBook" id="txtLeBook" value="<%=vObjMain.getLeBook()%>"/>
<input type="hidden" name="templateName" id="txtTemplateName" value="<%=vObjMain.getTemplateName()%>"/>
<input type="hidden" name="templateDesc" value="<%=vObjMain.getTemplateDesc()%>"/>
<input type="hidden" name="feedStgName" value="<%=vObjMain.getFeedStgName()%>"/>
<input type="hidden" name="filePattern" value="<%=vObjMain.getFilePattern()%>"/>
<input type="hidden" name="excelFilePattern" value="<%=vObjMain.getExcelFilePattern()%>"/>
<input type="hidden" name="excelTemplateId" value="<%=vObjMain.getExcelTemplateId()%>"/>
<input type="hidden" name="acquisitionProcessTypeAt" value="<%=vObjMain.getAcquisitionProcessTypeAt()%>"/>
<input type="hidden" name="acquisitionProcessType" value="<%=vObjMain.getAcquisitionProcessType()%>"/>
<input type="hidden" name="connectivityTypeAt" value="<%=vObjMain.getConnectivityTypeAt()%>"/>
<input type="hidden" name="connectivityType" value="<%=vObjMain.getConnectivityType()%>"/>
<input type="hidden" name="connectivityDetails" value="<%=vObjMain.getConnectivityDetails()%>"/>
<input type="hidden" name="databaseTypeAt" value="<%=vObjMain.getDatabaseTypeAt()%>"/>
<input type="hidden" name="databaseType" value="<%=vObjMain.getDatabaseType()%>"/>
<input type="hidden" name="databaseConnectivityDetails" value="<%=vObjMain.getDatabaseConnectivityDetails()%>"/>
<input type="hidden" name="serverFolderDetails" value="<%=vObjMain.getServerFolderDetails()%>"/>
<input type="hidden" name="sourceScriptTypeAt" value="<%=vObjMain.getSourceScriptTypeAt()%>"/>
<input type="hidden" name="sourceScriptType" value="<%=vObjMain.getSourceScriptType()%>"/>
<input type="hidden" name="sourceServerScript" value="<%=vObjMain.getSourceServerScript()%>"/>
<input type="hidden" name="targetScriptTypeAt" value="<%=vObjMain.getTargetScriptTypeAt()%>"/>
<input type="hidden" name="targetScriptType" value="<%=vObjMain.getTargetScriptType()%>"/>
<input type="hidden" name="targetServerScript" value="<%=vObjMain.getTargetServerScript()%>"/>
<input type="hidden" name="readinessScriptTypeAt" value="<%=vObjMain.getReadinessScriptTypeAt()%>"/>
<input type="hidden" name="readinessScriptType" value="<%=vObjMain.getReadinessScriptType()%>"/>
<input type="hidden" name="acquisitionReadinessScripts" value="<%=vObjMain.getAcquisitionReadinessScripts()%>"/>
<input type="hidden" name="preactivityScriptTypeAt" value="<%=vObjMain.getPreactivityScriptTypeAt()%>"/>
<input type="hidden" name="preactivityScriptType" value="<%=vObjMain.getPreactivityScriptType()%>"/>
<input type="hidden" name="preactivityScripts" value="<%=vObjMain.getPreactivityScripts()%>"/>
<input type="hidden" name="integrityScriptName" value="<%=vObjMain.getIntegrityScriptName()%>"/>
<input type="hidden" name="frequencyProcessAt" value="<%=vObjMain.getFrequencyProcessAt()%>"/>
<input type="hidden" name="frequencyProcess" value="<%=vObjMain.getFrequencyProcess()%>"/>
<input type="hidden" name="processSequence" value="<%=vObjMain.getProcessSequence()%>"/>
<input type="hidden" name="adfstartDay" value="<%=vObjMain.getAdfStartDay()%>"/>
<input type="hidden" name="adfStartTime" value="<%=vObjMain.getAdfStartTime()%>"/>
<input type="hidden" name="adfEndday" value="<%=vObjMain.getAdfEndDay()%>"/>
<input type="hidden" name="adfEndTime" value="<%=vObjMain.getAdfEndTime()%>"/>
<input type="hidden" name="accessPermission" value="<%=vObjMain.getAccessPermission()%>"/>
<input type="hidden" name="dateLastExtraction" value="<%=vObjMain.getDateLastExtraction()%>"/>
<input type="hidden" name="debugMode" value="<%=vObjMain.getDebugMode()%>"/>
<input type="hidden" name="dataAcqStatusNt" value="<%=vObjMain.getDataAcqStatusNt()%>"/>
<input type="hidden" name="dataAcqStatus" value="<%=vObjMain.getDataAcqStatus()%>"/>
<input type="hidden" name="mandatoryFlag" value="<%=vObjMain.getMandatoryFlag()%>"/>
<input type="hidden" name="recordIndicator" value="<%=vObjMain.getRecordIndicator()%>"/>
<input type="hidden" name="templateControlStatusAt" value="<%=vObjMain.getTemplateControlStatusAt()%>"/>
<input type="hidden" name="templateControlStatus" value="<%=vObjMain.getTemplateControlStatus()%>"/>
<input type="hidden" name="subAdfNumber" value="<%=vObjMain.getSubAdfNumber()%>"/>

<div class="wowwindow-controlbar">
	<div class="close" title="<message:message code="clickToClose"/>" style="cursor:pointer;margin-top:5px;" onClick="lightclose();"></div>
	<div class="minimize" title="<message:message code="clickToMinimize"/>" style="margin-top:5px; cursor:pointer;" id="show_hide"></div>
	<div class="wowwindow-title"><message:message code="dataAcqQuery" /></div>
 </div>
	<div class="slidingDiv" style="display: block;width:580px">
	 <table class="display1" id="gridtableID">
	 <colgroup>
	        <col width="200px">
	        <col width="380px">
   		 </colgroup>
            <thead>
                <tr>
				<th class="ui-state-default" nowrap><message:message code="country" /></th>
				<th class="ui-state-default" nowrap><message:message code="leBook" /></th>
                </tr>
            </thead>
	        <tbody>
	       <%if ((intRecCount == 2) && ("".equalsIgnoreCase(strSeverity)) && index==1){%>
			<%vObjMain = (DataAcquisitionDynamicVb) arrListMain.get(1);%>
			<script>
				sessionStorage.setItem("popup",'');
				
				displayDetails('<%=vObjMain.getCountry()%>','<%=vObjMain.getLeBook()%>',0);
			</script>	
			<%} else if (intRecCount > 1){
				for(Ctr=1; Ctr < arrListMain.size(); Ctr++){
			%>
		<!-- All the Key to be Added Here -->
		<tr id='<%=Ctr %>n' <%if(Ctr%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>>
				<%vObjMain = (DataAcquisitionDynamicVb) arrListMain.get(Ctr);%>
		<td id="t">
			<a id="aID" title="<%=((vObjMain.getCountry().length()>=45)?vObjMain.getCountry():"")%>" href="javascript:displayDetails('<%=vObjMain.getCountry()%>','<%=vObjMain.getLeBook()%>','<%=Ctr %>n');"><%=((vObjMain.getCountry()))%></a>
		</td>		
		<td id="t">
			<a id="aID" title="<%=((vObjMain.getLeBook().length()>=45)?vObjMain.getLeBook():"")%>" href="javascript:displayDetails('<%=vObjMain.getCountry()%>','<%=vObjMain.getLeBook()%>','<%=Ctr %>n');"><%=((vObjMain.getLeBook().length()>45)?vObjMain.getLeBook().substring(0, 45)+"..":vObjMain.getLeBook())%></a>
		</td>
		<%}%>
		</tr>
		<%}else{
			Ctr = Ctr+2;
		%>
		<tr style="height: 22px !important">
			<td width="100%" colspan=4 align=center style="color:red;text-align:center;"><message:message code="sorryNoRecordsFound" /></td>
		</tr>
	<%}%>
<!-- For Grid -->
<%if(intRecCount<21){
  //Ctr = Ctr+2;
  for(; Ctr<=intDisplaySize; Ctr++){%>
  	<tr <%if(Ctr%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>>
    <td id="t">&nbsp;</td>
    <td id="t">&nbsp;</td>
   </tr>
 <%}
  } %>		 
	</tbody>
	</table>
 <% if (intRecCount > 1){%>
	<hr style="color:#2A3672;">
 	<table border="0" width="100%" cellspacing=0 style="font-family:Arial;font-weight:bold;font-size:12px;">
   	<tr class="row1">
    	<td width="90%" style="padding-left:10px;visibility: visible;color:#000;" >
     	<message:message code="displayingRecords" /> <%=displayMessage%>
    	</td>
    	<%if(index > 1){%>
    		<td width="100" class="rgt" style="visibility:visible;cursor: pointer;" >
    		<img id = "imgprevious" onclick="navPage(-1)" src="images/prev_on.gif" title="<message:message code="clickToMovePrevious" />" style="cursor:hand;">
    		</td>
    	<%}else{%>
    		<td width="100" class="rgt" style="visibility:visible;" >
    		<img id = "imgprevious" onclick="" src="images/prev_off.gif" title="" >
    		</td>
    	<%}if ((index * pageSize) < totalRows){%>
    		<td width="100" class="left" style="visibility:visible; cursor: pointer;" >
    		<img id = "imgprevious" onclick="navPage(1);" src="images/next_on.gif" 
    		title="<message:message code="clickToMoveNext" />" style="cursor:hand;">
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
</FORM>
