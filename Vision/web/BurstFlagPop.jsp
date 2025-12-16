<%@page import="com.vision.util.CommonUtils"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.wb.BurstFlagWb"%>
<%@page import="com.vision.vb.BurstFlagVb"%>
<%@page import="com.vision.vb.VisionUsersVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<%@taglib uri="http://www.springframework.org/tags" prefix="message"%>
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
	BurstFlagVb vObjMain = null;
	ExceptionCode exceptionCode = null;
	if(session.getAttribute("userDetails")!=null)
		visionUsersVb = (VisionUsersVb)session.getAttribute("userDetails");
 	if(request.getAttribute("queryPopupList") != null){
		arrListMain = (ArrayList)request.getAttribute("queryPopupList");
		intRecCount = arrListMain.size();
		vObjMain = (BurstFlagVb)arrListMain.get(0);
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
		vObjMain = (BurstFlagVb)arrListMain.get(0);		
		System.out.println("exceptionCode.getErrorMsg() : "+exceptionCode.getErrorMsg());
	}
 	long totalRows = vObjMain.getTotalRows();
 	intMaker = visionUsersVb.getVisionId();
 	int index = (vObjMain.getInternalStatus()==0 ? 1: vObjMain.getInternalStatus());
 	ResourceBundle rsb = CommonUtils.getResourceManger();
 	String displayMessage = (((index-1) * pageSize) +1)+"    "+ CommonUtils.getErrorMsg("to ",rsb) +"    "+ ((index * pageSize) > vObjMain.getTotalRows() ? vObjMain.getTotalRows() : (index * pageSize)) +"    "+ CommonUtils.getErrorMsg("of ",rsb) +"    "+ vObjMain.getTotalRows();
%>
<script>
function displayDetails(varReport, varReportDescription,varUserId,varBurstDesc,highid){	
	if(highid!='0'){
		$("table.display1 > tbody > tr").removeAttr('style');
		$("table.display1 > tbody > tr td a").css('color','#000');
	
	   	$("table.display1 > tbody > tr#"+highid+"").css('background-color','#29abe1');
	   	$("table.display1 > tbody > tr#"+highid+" a").css('color','#000');
	}
   
   document.frmBurstFlag.txtReportId.disabled = false;
   document.frmBurstFlag.txtReportId.value = varReport;
   document.frmBurstFlag.txtBurstId.disabled = false;
   document.frmBurstFlag.txtBurstId.value = varUserId;
   document.frmBurstFlag.txtReportDescrption.disabled = false;
   document.frmBurstFlag.txtReportDescrption.value = varReportDescription;
   document.frmBurstFlag.txtBurstIdDesc.disabled = false;
   document.frmBurstFlag.txtBurstIdDesc.value = varBurstDesc;
   document.frmBurstFlag.txtSeqNo.value = '<%=vObjMain.getSerialNo()%>';
   document.frmBurstFlag.hiddtxtpromptValueOne.value = '<%=vObjMain.getPromptvalue1()%>';           
   document.frmBurstFlag.hiddtxtpromptValueTwo.value = '<%=vObjMain.getPromptvalue2()%>';
   document.frmBurstFlag.hiddtxtpromptValueThree.value ='<%=vObjMain.getPromptvalue3()%>';     
   document.frmBurstFlag.hiddtxtpromptValueFour.value ='<%=vObjMain.getPromptvalue4()%>';                
   document.frmBurstFlag.hiddtxtpromptValueFive.value ='<%=vObjMain.getPromptvalue5()%>';           
   document.frmBurstFlag.hiddtxtpromptValueSix.value  ='<%=vObjMain.getPromptvalue6()%>';
   document.frmBurstFlag.hiddtxtpromptValueOneDesc.value  ='<%=vObjMain.getPromptdesc1()%>';
   document.frmBurstFlag.hiddtxtpromptValueTwoDesc.value  ='<%=vObjMain.getPromptdesc2()%>';
   document.frmBurstFlag.hiddtxtpromptValueThreeDesc.value  ='<%=vObjMain.getPromptdesc3()%>';
   document.frmBurstFlag.hiddtxtpromptValueFourDesc.value  ='<%=vObjMain.getPromptdesc4()%>';
   document.frmBurstFlag.hiddtxtpromptValueFiveDesc.value  ='<%=vObjMain.getPromptdesc5()%>';
   document.frmBurstFlag.hiddtxtpromptValueSixDesc.value  ='<%=vObjMain.getPromptdesc6()%>';
   document.frmBurstFlag.txthidEmailTo.value  ='<%=vObjMain.getEmailto()%>';
   document.frmBurstFlag.txtEmailstatus.value  ='<%=vObjMain.getEmailstatus()%>';
   document.frmBurstFlag.txthidEmailSub.value  ='<%=vObjMain.getEmailsubject()%>';
   document.frmBurstFlag.txthidEmailBody.value  ='<%=vObjMain.getEmailbody()%>';
   document.frmBurstFlag.lstBurstStatus.value  ='<%=vObjMain.getRsbStatus()%>';
   document.frmBurstFlag.lstRecordIndicator.value  ='<%=vObjMain.getRecordIndicator()%>';
             
	fnSubmitPP();
}

$(function(){ // DOM READY shorthand
	$('#show_hide').click(function( e ){
        e.preventDefault();
       	if(document.getElementById('lightcontentreview')){
        	document.getElementById('lightcontentreview').style.display='none';
        	document.getElementById('fadecontentreview').style.display='none';
        }
    	$('.slidingDiv').slideToggle();
        $(this).toggleClass("expanded");
        if(screen.height<=768){
        	$('.white_overlaycontent').toggleClass("expand1");
        }else{
        	$('.white_overlaycontent').toggleClass("expand");
        }
        $('#lightcontentQuery').removeAttr('style');
         var c=$('#lightcontentQuery').attr('class');
	     if(c=='white_overlaycontent ui-draggable expand' || c=='white_overlaycontent ui-draggable expand1' || c=='white_overlaycontent expand' || c=='white_overlaycontent expand1'){
	 		$('#lightcontentQuery').css('border','none');
	     }else{
		     /* $('#lightcontentQuery').css('border','3px solid #34549A');  */
	     }
		$('#lightcontentQuery').css('width','585px');
        $('#lightcontentQuery').css('display','block');
        $('#lightcontentQuery').css('cursor','move');
        $('#lightcontentQuery').css('z-index','1002');
        var w=$('#center').parent().width();
		var aw=(w-600)/2;
		$('.white_overlaycontent').css('left',aw);
		$('.white_overlaycontent').css('right',aw);
		$('#lightcontentQuery').css('width','585px');
		
    });
});

$( "#lightcontentQuery" ).draggable({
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
	document.getElementById('lightcontentQuery').style.display='block';
	document.getElementById('fadecontentQuery').style.display='block';
	
    if(ajx_req1){
	  	ajx_req1.abort();
   	}
   	var queryString = '';
   	queryString=queryString+'currentPage='+start;
   	queryString=queryString+'&totalRows='+document.getElementById("txtPopTotalRows").value;
   	queryString=queryString+'&internalStatus='+start;
   	queryString = $("#frm_winpopup").serialize();
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'burstFlagPopup.html?'+queryString,
		 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		 	  beforeSend: function (){
         		 showProgressBar();
      	      },complete: function (){
		          	hideProgressBar();
		        	document.getElementById('lightcontentQuery').style.display='block';
					document.getElementById('fadecontentQuery').style.display='block';		
     	  	  },success: function(output) {
			 	 if(output!=""){
				 	$('#lightcontentQuery').html(output);
				 	sessionStorage.setItem("popup",output);
			      }else{
			 		$('#lightcontentQuery').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound" javaScriptEscape="true" /></p>');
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

<!-- Query Based on main page fields -->
<input type="hidden" name="reportId" id="txtReportId" value="<%=vObjMain.getReportId()%>"/>
<input type="hidden" name="userId" id="txtuserId" value="<%=vObjMain.getBurstId()%>"/>
<input type="hidden" name="serialNo" id="txtSeqNo" value="<%=vObjMain.getSerialNo()%>"/>
<input type="hidden" name="txtReportDescrption" id="txtReportDescrption" value="<%=vObjMain.getDescription()%>"/>
<input type="hidden" name="burstIdDesc" id="txtBurstIdDesc" value="<%=vObjMain.getBurstIdDesc()%>"/>
<input type="hidden" name="promptvalue1" value="<%=vObjMain.getPromptvalue1()%>"/>
<input type="hidden" name="promptvalue2" value="<%=vObjMain.getPromptvalue2()%>"/>
<input type="hidden" name="promptvalue3" value="<%=vObjMain.getPromptvalue3()%>"/>
<input type="hidden" name="promptvalue4" value="<%=vObjMain.getPromptvalue4()%>"/>
<input type="hidden" name="promptvalue5" value="<%=vObjMain.getPromptvalue5()%>"/>
<input type="hidden" name="promptvalue6" value="<%=vObjMain.getPromptvalue6()%>"/>
<input type="hidden" name="promptdesc1" value="<%=vObjMain.getPromptdesc1()%>"/>
<input type="hidden" name="promptdesc2" value="<%=vObjMain.getPromptdesc2()%>"/>
<input type="hidden" name="promptdesc3" value="<%=vObjMain.getPromptdesc3()%>"/>
<input type="hidden" name="promptdesc4" value="<%=vObjMain.getPromptdesc4()%>"/>
<input type="hidden" name="promptdesc5" value="<%=vObjMain.getPromptdesc5()%>"/>
<input type="hidden" name="promptdesc6" value="<%=vObjMain.getPromptdesc6()%>"/>
<input type="hidden" name="emailto" value="<%=vObjMain.getEmailto()%>"/>
<input type="hidden" name="emailstatus" value="<%=vObjMain.getEmailstatus()%>"/>
<input type="hidden" name="emailsubject" value="<%=vObjMain.getEmailsubject()%>"/>
<input type="hidden" name="emailbody" value="<%=vObjMain.getEmailbody()%>"/>
<input type="hidden" name="rsbstatusNt" value="<%=vObjMain.getRsbstatusNt()%>"/>
<input type="hidden" name="rsbStatus" value="<%=vObjMain.getRsbStatus()%>"/>
<input type="hidden" name="recordIndicator" value="<%=vObjMain.getRecordIndicator()%>"/>

<div class="wowwindow-controlbar">
	<div class="close" title="<message:message code="clickToClose"/>" style="cursor:pointer;margin-top:5px;" onClick="lightcloseQuery();"></div>
	<div class="minimize" title="<message:message code="clickToMinimize"/>" style="margin-top:5px; cursor:pointer;" id="show_hide"></div>
	<div class="wowwindow-title"><message:message code="rsbQuery" /></div>
 </div>
	<div class="slidingDiv" style="display: block;">
	 <table class="display1" id="gridtableID">
		<colgroup>
	        <col width="120px">
	        <col width="200px">
	        <col width="80px">
	        <col width="150px">
   		 </colgroup>
           <thead>
                <tr>
				<th class="ui-state-default1" nowrap><message:message code="reportId" /></th>
				<th class="ui-state-default1" nowrap><message:message code="description" /></th> 
				<th class="ui-state-default1" nowrap><message:message code="burstId" /></th>
				<th class="ui-state-default1" nowrap><message:message code="BurstIdDesc" /></th>
                </tr>
            </thead>
	        <tbody>
	       <%if ((intRecCount == 2) && ("".equalsIgnoreCase(strSeverity)) && index==1){%>
			<%vObjMain = (BurstFlagVb) arrListMain.get(1);%>
			<script>
				sessionStorage.setItem("popup",'');
				
				displayDetails('<%=vObjMain.getReportId()%>','<%=vObjMain.getDescription()%>','<%=vObjMain.getBurstId()%>','<%=vObjMain.getBurstIdDesc()%>', 0);
			</script>	
			<%} else if (intRecCount > 1){
				for(Ctr=1; Ctr < arrListMain.size(); Ctr++){
			%>
		<!-- All the Key to be Added Here -->
		<tr id='<%=Ctr %>n' <%if(Ctr%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>>
				<%vObjMain = (BurstFlagVb) arrListMain.get(Ctr);%>
		<td id="t">
			<a href="javascript:displayDetails('<%=vObjMain.getReportId()%>','<%=vObjMain.getDescription()%>', '<%=vObjMain.getBurstId()%>','<%=vObjMain.getBurstIdDesc()%>', '<%=Ctr %>n');" style="text-decoration: none;color:#000;">
			<%=vObjMain.getReportId()%></a>
		</td>
		<td id="t">
			<a id="aID" title="<%=((vObjMain.getDescription().length() >= 25) ? vObjMain.getDescription() : "")%>"
			href="javascript:displayDetails('<%=vObjMain.getReportId()%>', '<%=vObjMain.getDescription()%>','<%=vObjMain.getBurstId()%>', '<%=vObjMain.getBurstIdDesc()%>', '<%=Ctr%>n');"><%=((vObjMain.getDescription().length() > 25) ? vObjMain
			.getDescription().substring(0, 25) + ".."
			: vObjMain.getDescription())%></a>
		</td>
		  <td id="t" nowrap="nowrap" >&nbsp;
			<a href="javascript:displayDetails('<%=vObjMain.getReportId()%>','<%=vObjMain.getDescription()%>', '<%=vObjMain.getBurstId()%>','<%=vObjMain.getBurstIdDesc()%>','<%=Ctr %>n');" style="text-decoration: none;color:#000;">
			<%=vObjMain.getBurstId().toUpperCase()%></a>
		</td>
		<td id="t">
			<a id="aID" title="<%=((vObjMain.getBurstIdDesc().length() >= 22) ? vObjMain.getBurstIdDesc() : "")%>"
			href="javascript:displayDetails('<%=vObjMain.getReportId()%>', '<%=vObjMain.getDescription()%>','<%=vObjMain.getBurstId()%>', '<%=vObjMain.getBurstIdDesc()%>', '<%=Ctr%>n');"><%=((vObjMain.getBurstIdDesc().length() > 22) ? vObjMain
			.getBurstIdDesc().substring(0, 22) + ".."
			: vObjMain.getBurstIdDesc())%></a>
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
