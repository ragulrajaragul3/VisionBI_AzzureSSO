<%@page import="com.vision.vb.FrlMemoMappingsNewVb"%>
<%@taglib uri="http://www.springframework.org/tags" prefix="message"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@page import="com.vision.vb.FrlMemoMappingsNewVb"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<script src="js/jquery-ui.js"></script>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<%/* JSP Variables Initialisation */
	String strResult       = "";
	ArrayList arrListMain  = null;
	ArrayList queryResult  = null;
	long intMaker           = 0;
	int intApproveEnabling = 0;
	int intRecCount        = 0;
	int Ctr                = 0;
	int pageSize = 20;
	String strArrFlag[]    = null;
	String strLastMove     = "NEXT";
	ArrayList<NumSubTabVb> arrListBalType = null;
	int intDisplaySize     = 20;
	int intPreviousCount   = 0;
	int intNextCount       = 0;
	NumSubTabVb vObjNumTab;
	FrlMemoMappingsNewVb vObjMain = null;
	ExceptionCode exceptionCode = null;
	if(request.getAttribute("queryPopupList") != null){
		queryResult = (ArrayList)request.getAttribute("queryPopupList");
		arrListBalType = (ArrayList)queryResult.get(0);
		arrListMain = (ArrayList)queryResult.get(1);
		intRecCount = arrListMain.size();
		vObjMain = (FrlMemoMappingsNewVb)arrListMain.get(0);
	}
	if(request.getAttribute("ExceptionCode")!=null){
		exceptionCode = (ExceptionCode)request.getAttribute("ExceptionCode");
		arrListMain = (ArrayList)exceptionCode.getOtherInfo();
		strResult = exceptionCode.getErrorMsg();
		intRecCount = arrListMain.size();
		vObjMain = (FrlMemoMappingsNewVb)arrListMain.get(0);		
	}
	long totalRows = vObjMain.getTotalRows();
	intMaker = vObjMain.getMaker();
	int index = (vObjMain.getInternalStatus()==0 ? 1: vObjMain.getInternalStatus());
	int displayMessage = (((index - 1) * pageSize) + 1);
	long dispMsgTot = ((index * pageSize) > vObjMain.getTotalRows() ? vObjMain.getTotalRows() : (index * pageSize));
	long rowsCount = vObjMain.getTotalRows();
%>
<script>
function displayDetails(varFrlLine, varBalType, varMappingSequence, varFrlDesc, highid){	
	if(highid!='0'){
		$("table.display1 > tbody > tr").removeAttr('style');
		$("table.display1 > tbody > tr td a").css('color','#000');
	
	   	$("table.display1 > tbody > tr#"+highid+"").css('background-color','#29abe1');
	   	$("table.display1 > tbody > tr#"+highid+" a").css('color','#000');
	}
	document.frmFrlMemoMappingsNew.lstBalType.readonly;
	document.frmFrlMemoMappingsNew.lstBalType.value = varBalType;
	document.frmFrlMemoMappingsNew.txtFrlLine.readonly;
	document.frmFrlMemoMappingsNew.txtFrlLine.value = varFrlLine;
	document.frmFrlMemoMappingsNew.txtFrlLineDesc.value = varFrlDesc;
	document.frmFrlMemoMappingsNew.txtMappingSequence.readonly;
	document.frmFrlMemoMappingsNew.txtMappingSequence.value = varMappingSequence;
	document.frmFrlMemoMappingsNew.txtFilterSequence.value = '<%=vObjMain.getFilterSequence()%>';
	document.frmFrlMemoMappingsNew.lstFilterTable.value = '<%=vObjMain.getFilterTable()%>';
	document.frmFrlMemoMappingsNew.txtFilterColumn.value = '<%=vObjMain.getFilterColumn()%>';
	document.frmFrlMemoMappingsNew.lstConditionOperation.value = '<%=vObjMain.getConditionOperation()%>';
	document.frmFrlMemoMappingsNew.txtConditionValue1.value = '<%=vObjMain.getConditionValue1()%>';
	document.frmFrlMemoMappingsNew.txtConditionValue2.value = '<%=vObjMain.getConditionValue2()%>';
	document.frmFrlMemoMappingsNew.lstFrlMemoMapStatus.value = '<%=vObjMain.getFrlMemoMapStatus()%>';
	document.frmFrlMemoMappingsNew.lstRecordIndicator.value = '<%=vObjMain.getRecordIndicator()%>';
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
        $('#lightcontent').css('display','block');
        $('#lightcontent').css('width','685px');
        $('#lightcontent').css('cursor','move');
        $('#lightcontent').css('z-index','1002');
        var w=$('#center').parent().width();
		var aw=(w-586)/2;
		$('.white_overlaycontent').css('left',aw);
		$('.white_overlaycontent').css('right',aw);
    });
});

$( "#lightcontent" ).draggable({
   	    containment: "body",
   	    cursor: "move",
   	    handle:".wowwindow-controlbar"
});
function navPagePop1(d){
	var index = parseInt(document.getElementById("txtPopUpInternalStatus").value);
	if(index == 0)
		index = index + 1;
	index +=d;
	refreshDataProvider(index);	
}
function refreshDataProvider(start){
	document.getElementById("txtCurrentPopPage").value = start;
	document.getElementById("txtPopUpInternalStatus").value = start;
	document.getElementById('lightcontent').style.display='block';
	document.getElementById('fadecontent').style.display='block';
    if(ajx_req1){
	  	ajx_req1.abort();
   	}
   	var queryString = '';
   	queryString=queryString+'frlLine='+document.getElementById("txtPopUpFrlLine").value;
   	queryString=queryString+'&mappingSequence='+document.getElementById("txtPopUpMappingSequence").value;
   	queryString=queryString+'&filterSequence='+document.getElementById("txtPopUpFilterSequence").value;
   	queryString=queryString+'&filterTable='+document.getElementById("txtPopUpFilterTable").value;
   	queryString=queryString+'&filterColumn='+document.getElementById("txtPopUpFilterColumn").value;
   	queryString=queryString+'&conditionOperation='+document.getElementById("txtPopUpConditionOperation").value;
   	queryString=queryString+'&conditionValue1='+document.getElementById("txtPopUpConditionValue1").value;
   	queryString=queryString+'&conditionValue2='+document.getElementById("txtPopUpConditionValue1").value;
   	queryString=queryString+'&balType='+document.getElementById("lstPopUpBalType").value;
   	queryString=queryString+'&currentPage='+start;
   	queryString=queryString+'&totalRows='+document.getElementById("txtPopUpTotalrows").value;
   	queryString=queryString+'&internalStatus='+start;
   	
	 /*$('.slidingDiv1').html('<img class="ajax-loader" src="images/loading.png"/>');*/
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'queryPopupFrlMemoMappingsNew.html?'+queryString,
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

<FORM NAME="frm_winpopup" id="frm_winpopup" METHOD="POST">
<!-- Pagination Perpose -->
<input type="hidden" name="currentPage" id="txtCurrentPopPage" value="<%=vObjMain.getCurrentPage() %>"/>
<input type="hidden" name="totalRows" id="txtPopUpTotalrows" value="<%=vObjMain.getTotalRows() %>"/>
<input type="hidden" name="internalStatus" id="txtPopUpInternalStatus" value="<%=vObjMain.getInternalStatus() %>"/>
<input type="hidden" name="balType" id="lstPopUpBalType" value="<%=vObjMain.getBalType() %>"/>
<input type="hidden" name="frlLine" id="txtPopUpFrlLine" value="<%=vObjMain.getFrlLine() %>"/>
<input type="hidden" name="mappingSequence" id="txtPopUpMappingSequence" value="<%=vObjMain.getMappingSequence() %>"/>
<input type="hidden" name="filterSequence" id="txtPopUpFilterSequence" value="<%=vObjMain.getFilterSequence() %>"/>
<input type="hidden" name="filterTable" id="txtPopUpFilterTable" value="<%=vObjMain.getFilterTable() %>"/>
<input type="hidden" name="filterColumn" id="txtPopUpFilterColumn" value="<%=vObjMain.getFilterColumn() %>"/>
<input type="hidden" name="conditionOperation" id="txtPopUpConditionOperation" value="<%=vObjMain.getConditionOperation() %>"/>
<input type="hidden" name="conditionValue1" id="txtPopUpConditionValue1" value="<%=vObjMain.getConditionValue1() %>"/>
<input type="hidden" name="conditionValue2" id="txtPopUpConditionValue2" value="<%=vObjMain.getConditionValue2() %>"/>
<input type="hidden" name="txtRecodCount" value="<%=intRecCount%>"/>

<div class="wowwindow-controlbar">
	<div class="close" title="<message:message code="clickToClose"/>" style="cursor:pointer;margin-top:5px;" onClick="lightclose();"></div>
	<div class="minimize" title="<message:message code="clickToMinimize"/>" style="margin-top:5px;cursor:pointer;" id="show_hide"></div>
	<div class="wowwindow-title"><message:message code="frlMemoMappingsQuery" /></div>
 </div>
 
 <div class="slidingDiv" style="display: block;">
	 <table class="display1" id="gridtableID"  >
			       <colgroup>
	        <col width="180px">
	        <col width="350px">
	        <col width="50px">
	       
   		 </colgroup>
           <thead>
           	   <th class="ui-state-default" nowrap><message:message code="frlLine" /></th>
	           <th class="ui-state-default" nowrap><message:message code="description" /></th>
	           <th class="ui-state-default" nowrap><message:message code="balType" /></th>
	           <%--<th class="ui-state-default" nowrap><message:message code="mappingSequence" /></th> --%>
           </thead>
	        <tbody>
<%if ((intRecCount  == 2) && index==1){%>
	<%vObjMain = (FrlMemoMappingsNewVb) arrListMain.get(1); %>
	<script>
		sessionStorage.setItem("popup",'');
		displayDetails('<%=vObjMain.getFrlLine()%>','<%=vObjMain.getBalType()%>','<%=vObjMain.getMappingSequence()%>','<%=vObjMain.getFrlLineDesc()%>',0);
	</script>   
<%}else if (intRecCount > 1){
	for(Ctr=1; Ctr < arrListMain.size(); Ctr++){
		if (intDisplaySize != 0){
			if (Ctr > intDisplaySize){
				break;
			}
		}%>
	<tr id='<%=Ctr %>n' <%if(Ctr%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>>
        <%vObjMain = (FrlMemoMappingsNewVb) arrListMain.get(Ctr); %>
		<td style="" id="t" nowrap="nowrap" >&nbsp;
			<a href="javascript:displayDetails('<%=vObjMain.getFrlLine()%>','<%=vObjMain.getBalType()%>','<%=vObjMain.getMappingSequence()%>','<%=vObjMain.getFrlLineDesc()%>','<%=Ctr %>n');" style="text-decoration: none;color:#000;">
			<%=vObjMain.getFrlLine()%></a>
		</td>
		<td style="" id="t" nowrap="nowrap" >&nbsp;
			<a href="javascript:displayDetails('<%=vObjMain.getFrlLine()%>','<%=vObjMain.getBalType()%>','<%=vObjMain.getMappingSequence()%>','<%=vObjMain.getFrlLineDesc()%>','<%=Ctr %>n');" style="text-decoration: none;color:#000;">
			<%=vObjMain.getFrlLineDesc()%></a>
		</td>
		<td id="t" nowrap="nowrap" >&nbsp;
			<a href="javascript:displayDetails('<%=vObjMain.getFrlLine()%>','<%=vObjMain.getBalType()%>','<%=vObjMain.getMappingSequence()%>','<%=vObjMain.getFrlLineDesc()%>','<%=Ctr %>n');" style="text-decoration: none;color:#000;">
			<% for (NumSubTabVb numSubTab: arrListBalType){
				if (vObjMain.getBalType() == numSubTab.getNumSubTab()){
					%><%=numSubTab.getDescription().trim()%>
				<%}}%></a>
		</td>
<%-- 		<td id="t" nowrap="nowrap" >&nbsp;
			<a href="javascript:displayDetails('<%=vObjMain.getFrlLine()%>','<%=vObjMain.getBalType()%>','<%=vObjMain.getMappingSequence()%>','<%=vObjMain.getFrlLineDesc()%>','<%=Ctr %>n');" style="text-decoration: none;color:#000;">
			<%=vObjMain.getMappingSequence()%></a>
		</td> --%>
	<%}%>
	</tr>
		<%}else{
			Ctr = Ctr+2;
		%>
		<tr style="height: 22px !important">
			<td width="100%" colspan=3 align=center style="color:red;text-align:center;"><message:message code="sorryNoRecordsFound" /></td>
		</tr>
	<%}%>
	
	
<%if(intRecCount<21){
  for(; Ctr<=intDisplaySize; Ctr++){%>
  	<tr <%if(Ctr%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>>
    <td id="t">&nbsp;</td>
    <td id="t">&nbsp;</td>
    <td id="t">&nbsp;</td>
    <!-- <td id="t">&nbsp;</td> -->
   </tr>
 <%}
  } %>
</tbody>
</table>

<%if (intRecCount > 1){%>
<hr style="color:#2A3672;">
 	<table border="0" width="100%" cellspacing=0 style="background:#ffffff;font-family:Arial;font-weight:bold;font-size:12px;">
   	<tr  class="row1">
    	<td width="90%" style="padding-left:10px;visibility: visible;color:#000;" >
     	<message:message code="displayingRecords" /> <%=displayMessage%> <message:message code="to" /> <%=dispMsgTot%> <message:message code="of" /> <%=rowsCount%>
    	</td>
    	<%if(index > 1){%>
    		<td width="100" style="visibility:visible; cursor: pointer;" >
    		<img id = "imgprevious" onclick="navPagePop1(-1)" src="images/prev_on.gif" title="<message:message code="clickToMovePrevious" />" style="cursor:hand;">
    		</td>
    	<%}else{%>
    		<td width="100" style="visibility:visible;" >
    		<img id = "imgprevious" onclick="" src="images/prev_off.gif" title="" >
    		</td>
    	<%}if ((index * pageSize) < totalRows){%>
    		<td width="100" class="left" style="visibility:visible; cursor: pointer;" >
    		<img id = "imgprevious" onclick="navPagePop1(1);" src="images/next_on.gif" title="<message:message code="clickToMoveNext" />" style="cursor:hand;">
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