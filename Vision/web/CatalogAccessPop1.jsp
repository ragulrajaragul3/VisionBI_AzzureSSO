<%@taglib uri="http://www.springframework.org/tags" prefix="message"%>
<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@page import="com.vision.vb.CatalogAccessVb"%>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<script src="js/jquery-ui.js"></script>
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
	int intDisplaySize     = 20;
	int intPreviousCount   = 0;
	int intNextCount       = 0;
	AlphaSubTabVb vObjAlphaTab;
	CatalogAccessVb vObjMain = null;
	ArrayList arrListUserGroup = null;
	ArrayList arrListUserProfile = null;
	ExceptionCode exceptionCode = null;
	if(request.getAttribute("queryPopupList") != null){
		queryResult = (ArrayList)request.getAttribute("queryPopupList");
		arrListUserGroup = (ArrayList)queryResult.get(0);
		arrListUserProfile = (ArrayList)queryResult.get(1);
		arrListMain = (ArrayList)queryResult.get(2);
		intRecCount = arrListMain.size();
		vObjMain = (CatalogAccessVb)arrListMain.get(0);
	}
	if(request.getAttribute("ExceptionCode")!=null){
		exceptionCode = (ExceptionCode)request.getAttribute("ExceptionCode");
		arrListMain = (ArrayList)exceptionCode.getOtherInfo();
		strResult = exceptionCode.getErrorMsg();
		intRecCount = arrListMain.size();
		vObjMain = (CatalogAccessVb)arrListMain.get(0);		
	}
	long totalRows = vObjMain.getTotalRows();
	intMaker = vObjMain.getMaker();
	int index = (vObjMain.getInternalStatus()==0 ? 1: vObjMain.getInternalStatus());
	int displayMessage = (((index - 1) * pageSize) + 1);
	long dispMsgTot = ((index * pageSize) > vObjMain.getTotalRows() ? vObjMain.getTotalRows() : (index * pageSize));
	long rowsCount = vObjMain.getTotalRows();
%>
<script>
function displayDetails(varUserGroup, varUserProfile,highid){
	if(highid!='0'){
		$("table.display1 > tbody > tr").removeAttr('style');
		$("table.display1 > tbody > tr td a").css('color','#000');
	
	   	$("table.display1 > tbody > tr#"+highid+"").css('background-color','##29abe1');
	   	$("table.display1 > tbody > tr#"+highid+" a").css('color','#000');
	}
	document.frmCatalogAccess.lstUserGroup.disabled = false;
	document.frmCatalogAccess.lstUserGroup.value = varUserGroup;
	document.frmCatalogAccess.lstUserProfile.disabled = false;
	document.frmCatalogAccess.lstUserProfile.value = varUserProfile;
	if(document.getElementById('recordIndicator')){
		document.frmCatalogAccess.lstRecordIndicator0.value = document.getElementById('recordIndicator').value;
	}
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

</script>

<FORM NAME="frm_winpopup" id="frm_winpopup" METHOD="POST">
<!-- Pagination Perpose -->
<input type="hidden" name="currentPage" id="txtCurrentPage" value="<%=vObjMain.getCurrentPage() %>"/>
<input type="hidden" name="totalRows" value="<%=vObjMain.getTotalRows() %>"/>
<input type="hidden" name="internalStatus" id="txtInternalStatus" value="<%=vObjMain.getInternalStatus() %>"/>
<input type="hidden" name="txtRecodCount" value="<%=intRecCount%>"/>
<input type="hidden" name="csrfPreventionSalt" id="txtCsrfPreventionSalt" value="<c:out value='${csrfPreventionSalt}'/>"/>
<!-- Query Based on main page fields -->
<input type="hidden" name="userGroup" value="<%=vObjMain.getUserGroup() %>"/>
<input type="hidden" name="userProfile" value="<%=vObjMain.getUserProfile() %>"/>
<input type="hidden" name="recordIndicator" id="recordIndicator" value="<%=vObjMain.getRecordIndicator() %>"/>
<input type="hidden" name="catalogType" id="lstCatalogType" value="<%=vObjMain.getCatalogType() %>"/>
<input type="hidden" name="catalogStatus" id="lstCatalogStatus" value="<%=vObjMain.getCatalogStatus() %>"/>



<div class="wowwindow-controlbar">
	<div class="close" title="<message:message code="clickToClose"/>" style="cursor:pointer;margin-top:5px;" onClick="lightclose();"></div>
	<div class="minimize" title="<message:message code="clickToMinimize"/>" style="margin-top:5px;cursor:pointer;" id="show_hide"></div>
	<div class="wowwindow-title"><message:message code="catalogAccess" />&nbsp;<message:message code="query" /></div>
 </div>
 	
	<div class="slidingDiv" style="display: block;">
	
	 <table class="display1" id="gridtableID"  style="width:560px;table-layout: fixed; overflow: hidden;">
		<colgroup>
	        <col width="280px">
	        <col width="280px">
   		 </colgroup>
           <thead>
	           <th class="ui-state-default" nowrap><message:message code="userGroup" /></th>
	           <th class="ui-state-default" nowrap><message:message code="userProfile" /></th>
           </thead>
	        <tbody>

<%if (intRecCount == 2){%>
	<%vObjMain = (CatalogAccessVb) arrListMain.get(1); %>
	<script>
		sessionStorage.setItem("popup",'');
		displayDetails('<%=vObjMain.getUserGroup()%>','<%=vObjMain.getUserProfile()%>',0);
	</script>   
<%}else if (intRecCount > 1){
	for(Ctr=1; Ctr < arrListMain.size(); Ctr++){
		%>
	<tr id='<%=Ctr %>n' <%if(Ctr%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>>
		
        <%vObjMain = (CatalogAccessVb) arrListMain.get(Ctr); %>
	<td id="t" nowrap="nowrap">&nbsp;<a id="tes" style="text-decoration: none;color:#000;" href="javascript:displayDetails('<%=vObjMain.getUserGroup()%>', '<%=vObjMain.getUserProfile()%>','<%=Ctr %>n');">
		<% for (int x = 0; x < arrListUserGroup.size(); x++){vObjAlphaTab = (AlphaSubTabVb) arrListUserGroup.get(x);if (vObjMain.getUserGroup().equals(vObjAlphaTab.getAlphaSubTab())){%><%=vObjAlphaTab.getDescription().trim()%><%}}%>
		</a>
		<input type="hidden" name="lstUserGroup<%=Ctr%>" value="<%=vObjMain.getUserGroup()%>">
	</td>
	<td id="t" nowrap="nowrap">&nbsp;<a id="tes" style="text-decoration: none;color:#000;" href="javascript:displayDetails('<%=vObjMain.getUserGroup()%>', '<%=vObjMain.getUserProfile()%>','<%=Ctr %>n');">
	<% for (int x = 0; x < arrListUserProfile.size(); x++){vObjAlphaTab = (AlphaSubTabVb) arrListUserProfile.get(x);if (vObjMain.getUserProfile().equals(vObjAlphaTab.getAlphaSubTab())){%><%=vObjAlphaTab.getDescription().trim()%><%}}%>
	</a>
		<input type="hidden" name="lstUserProfile<%=Ctr%>" value="<%=vObjMain.getUserProfile()%>">
		<input type="hidden" name="htxtstatus<%=Ctr%>" value="<%=vObjMain.getRecordIndicator()%>">
		<input type="hidden" name="htxtmaker<%=Ctr%>" value="<%=vObjMain.getMaker()%>">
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
	
	<%if(intRecCount<21){
	for(; Ctr<=intDisplaySize; Ctr++){%>
  	<tr <%if(Ctr%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>>
  	<td id="t">&nbsp;</td>
    <td id="t">&nbsp;</td>
  
   </tr>
 <%}
  } %>
</tbody>
</table>
<%if (intRecCount > 1){%>
<hr style="color:#2A3672;"> 	
 	<table border="0" width="100%" cellspacing=0 style="font-family:Arial;font-weight:bold;font-size:12px;">
   	<tr  class="row1">
    	<td width="90%" style="visibility: visible;padding-left:10px;" >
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
</FORM>
