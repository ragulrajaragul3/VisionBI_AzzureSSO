<%@taglib uri="http://www.springframework.org/tags" prefix="message"%>
<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@page import="com.vision.vb.VisionUsersVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@page import="com.vision.vb.ProfileData"%>
<script src="js/jquery-ui.js"></script>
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
	String strSeverity = "";
	int Ctr                = 0;
	int pageSize = 20;
	String strArrFlag[]    = null;
	String strLastMove     = "NEXT";
	int intDisplaySize     = 20;
	int intPreviousCount   = 0;
	int intNextCount       = 0;
	AlphaSubTabVb vObjAlphaTab;
	ProfileData vObjMain = null;
	ArrayList arrListUserGroup = null;
	ArrayList arrListUserProfile = null;
	VisionUsersVb visionUsersVb = new VisionUsersVb();
	ExceptionCode exceptionCode = null;
	if(request.getAttribute("queryPopupList") != null){
		queryResult = (ArrayList)request.getAttribute("queryPopupList");
		arrListUserGroup = (ArrayList)queryResult.get(0);
		arrListUserProfile = (ArrayList)queryResult.get(1);
		arrListMain = (ArrayList)queryResult.get(2);
		intRecCount = arrListMain.size();
		vObjMain = (ProfileData)arrListMain.get(0);
	}
	if(session.getAttribute("userDetails")!=null)
		visionUsersVb = (VisionUsersVb)session.getAttribute("userDetails");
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
		strResult = exceptionCode.getErrorMsg();
		intRecCount = arrListMain.size();
		vObjMain = (ProfileData)arrListMain.get(0);		
	}
	long totalRows = vObjMain.getTotalRows();
 	intMaker = visionUsersVb.getVisionId();
 	int index = (vObjMain.getCurrentPage()==0 ? 1: vObjMain.getCurrentPage());
 	int displayMessage = (((index - 1) * pageSize) + 1);
	long dispMsgTot = ((index * pageSize) > vObjMain.getTotalRows() ? vObjMain.getTotalRows() : (index * pageSize));
	long rowsCount = vObjMain.getTotalRows();
%>
<script>
function displayDetails(varUserGroup, varUserProfile,highid){
	if(highid!='0'){
		$("table.display1 > tbody > tr").removeAttr('style');
		$("table.display1 > tbody > tr td a").css('color','#000');
	
	   	$("table.display1 > tbody > tr#"+highid+"").css('background-color','#29abe1');
	   	$("table.display1 > tbody > tr#"+highid+" a").css('color','#000');
	}
	document.frmProfilePrivileges.lstUserGroup.disabled = false;
	document.frmProfilePrivileges.lstUserGroup.value = varUserGroup;
	document.frmProfilePrivileges.lstUserProfile.disabled = false;
	document.frmProfilePrivileges.lstUserProfile.value = varUserProfile;
	if(document.getElementById('recordIndicator')){
		document.frmProfilePrivileges.lstRecordIndicator0.value = document.getElementById('recordIndicator').value;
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

function navPage(d){
	var index = parseInt(document.getElementById("txtCurrentPage").value);
	if(index == 0)
		index = index + 1;
	index +=d;
	refreshDataProvider(index);	
}
function refreshDataProvider(start){
	document.getElementById("txtCurrentPage").value = start;
	document.getElementById("txtInternalStatus").value = start;
    if(ajx_req1){
	  	ajx_req1.abort();
   	}
   	var queryString = '';
   	document.getElementById("txtInternalStatus").value = start;  
	queryString = $("#frm_winpopup").serialize();
   	queryString=queryString+'&totalRows='+document.getElementById("txtTotalRows").value;

   	document.getElementById('lightcontent').style.display='block';
	document.getElementById('fadecontent').style.display='block';
	
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'queryPopupProfilePrivileges.html?'+queryString,
		 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		 	  beforeSend: function (){
	  		 		showProgressBar();
			  }, complete: function (){
		          	hideProgressBar();
		        	document.getElementById('lightcontent').style.display='block';
					document.getElementById('fadecontent').style.display='block';		
			  },
			 	  success: function(output) {
			 	 if(output!=""){
				 	$('#lightcontent').html(output);
				 	sessionStorage.setItem("popup",output);
			      }else{
			 		$('#lightcontent').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/></p>');
			      }
	 			}
		  });
		  
}
</script>

<FORM NAME="frm_winpopup" id="frm_winpopup" METHOD="POST">
<!-- Pagination Perpose -->
<input type="hidden" name="currentPage" id="txtCurrentPage" value="<%=vObjMain.getCurrentPage() %>"/>
<input type="hidden" name="totalRows" id="txtTotalRows" value="<%=vObjMain.getTotalRows() %>"/>
<input type="hidden" name="internalStatus" id="txtInternalStatus" value="<%=vObjMain.getInternalStatus() %>"/>
<input type="hidden" name="txtRecodCount" value="<%=intRecCount%>"/>
<input type="hidden" name="csrfPreventionSalt" id="txtCsrfPreventionSalt" value="<c:out value='${csrfPreventionSalt}'/>"/>
<!-- Query Based on main page fields -->
<input type="hidden" name="userGroup" value="<%=vObjMain.getUserGroup() %>"/>
<input type="hidden" name="userProfile" value="<%=vObjMain.getUserProfile() %>"/>
<input type="hidden" name="menuGroup" value="<%=vObjMain.getMenuGroup() %>"/>
<input type="hidden" name="profileStatus" value="<%=vObjMain.getProfileStatus() %>"/>
<input type="hidden" name="recordIndicator" id="recordIndicator" value="<%=vObjMain.getRecordIndicator() %>"/>

<div class="wowwindow-controlbar">
	<div class="close" title="<message:message code="clickToClose"/>" style="cursor:pointer;margin-top:5px;" onClick="lightclose();"></div>
	<div class="minimize" title="<message:message code="clickToMinimize"/>" style="margin-top:5px;cursor:pointer;" id="show_hide"></div>
	<div class="wowwindow-title"><message:message code='profileSetupQuery'/></div>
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

<%if ((intRecCount  == 2) && ("".equalsIgnoreCase(strSeverity)) && vObjMain.getCurrentPage() == 1){%>
	<%vObjMain = (ProfileData) arrListMain.get(1); %>
	<script>
		sessionStorage.setItem("popup",'');
		displayDetails('<%=vObjMain.getUserGroup()%>','<%=vObjMain.getUserProfile()%>',0);
	</script>   
<%}else if (intRecCount > 1){
	for(Ctr=1; Ctr < arrListMain.size(); Ctr++){
		%>
	<tr id='<%=Ctr %>n' <%if(Ctr%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>>
		
        <%vObjMain = (ProfileData) arrListMain.get(Ctr); %>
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
