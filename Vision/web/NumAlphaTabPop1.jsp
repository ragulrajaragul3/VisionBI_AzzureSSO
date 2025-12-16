<%@taglib uri="http://www.springframework.org/tags" prefix="message"%>
<%@page import="com.vision.vb.TabVb"%>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<script src="js/jquery-ui.js"></script>
<%/* JSP Variables Initialisation */
	int totalrec      = 0;
	String strCategory = "";
	String strSubType = "";
	String strval     = "";
	String stropt     = "";
	int intRecCount   = 0;
	int intNav        = 0;
	int pageSize = 20;
	String strATNT = "";
	String strLastMove	= "";
	int intDisplaySize       = 20;
	int intPreviousCount       = 0;
	int intNextCount       = 0;
	ArrayList arrListMain  = null;
	int Ctr = 0;
	HttpSession httpses       = request.getSession();
	TabVb vObjMainNum = null;
	if(request.getAttribute("queryPopupList") != null){
		arrListMain = (ArrayList)request.getAttribute("queryPopupList");
		vObjMainNum  = (TabVb)arrListMain.get(0);
		intRecCount = arrListMain.size();
	}
  	strATNT = vObjMainNum.getRequestType();
  	long totalRows = vObjMainNum.getTotalRows();
	int index = (vObjMainNum.getInternalStatus()==0 ? 1: vObjMainNum.getInternalStatus());
	int displayMessage = (((index - 1) * pageSize) + 1);
	long dispMsgTot = ((index * pageSize) > vObjMainNum.getTotalRows() ? vObjMainNum.getTotalRows() : (index * pageSize));
	long rowsCount = vObjMainNum.getTotalRows();
%>
<script>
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

function displayDetails(strid, desc){
	$("table.display1 > tbody > tr").removeAttr('style');
	$("table.display1 > tbody > tr td a").css('color','#000');
    document.frmNumTabProc.txtNumTab.value   = strid;
    document.frmNumTabProc.txtNumDesc.value = desc;
    document.frmNumTabProc.txtNumTab.readOnly = true;
    document.getElementById("lstRecordIndicator").value = document.getElementById("lstRecordIndicator").value;
    fnSubmitAtNt();
}
function navPage(d){
	var index = parseInt(document.getElementById("txtPopupPageInternalStatus").value);
	if(index == 0)
		index = index + 1;
	index +=d;
	refreshDataProvider(index);	
}
var ajx_req1;
function refreshDataProvider(start){
	document.getElementById("txtPoupPageCurrentPage").value = start;
	document.getElementById("txtPopupPageInternalStatus").value = start;
	document.getElementById('lightcontent').style.display='block';
	document.getElementById('fadecontent').style.display='block';
	 if(ajx_req1){
	  	ajx_req1.abort();
   	}
   	var queryString = '';
   	var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
   	queryString=queryString+'currentPage='+start;
   	queryString=queryString+'&totalRows='+document.getElementById("txtPopupPageTotalRows").value;
   	queryString=queryString+'&requestType='+document.getElementById("txtRequestType").value;
   	queryString=queryString+'&internalStatus='+start;
   	queryString=queryString+'&csrfPreventionSalt='+saltToken;
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'queryPopupAlphaNumTab.html?'+queryString,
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
<form name="frm_winpopup" id="frm_winpopup"  method="POST">
	<input type = "hidden" name = "htxtNextCount" value="<%=intNextCount%>"> <!-- For Pagination added on 06 Mar 2005 -->
	<input type = "hidden" name = "htxttype" value="<%=strATNT%>">
	<input type="hidden" name="PopupPageInternalStatus" id="txtPopupPageInternalStatus" value="<%=vObjMainNum.getInternalStatus() %>"/>
	<input type="hidden" name="PopupPageCurrentPage" id="txtPoupPageCurrentPage" value="<%=vObjMainNum.getCurrentPage() %>"/>
	<input type="hidden" name="PopupPageTotalRows" id="txtPopupPageTotalRows" value="<%=vObjMainNum.getTotalRows() %>"/>	
	<input type="hidden" name="txtRecodCount" value="<%=intRecCount%>"/>
	<input type="hidden" id="txtRequestType" value="<%=vObjMainNum.getRequestType() %>"/>
	<input type="hidden" name="tabDescription" id="txtTabDescription" value="<%=vObjMainNum.getTabDescription() %>"/>
	<input type="hidden" name="tab" id="txtTab" value="<%=vObjMainNum.getTab() %>"/>
	<input type="hidden" name="csrfPreventionSalt" id="txtCsrfPreventionSalt" value="<c:out value='${csrfPreventionSalt}'/>"/>
<div class="wowwindow-controlbar">
	<div class="close" title="<message:message code="clickToClose"/>" style="cursor:pointer;margin-top:5px;" onClick="lightclose();"></div>
	<div class="minimize" title="<message:message code="clickToMinimize"/>" style="margin-top:5px;cursor:pointer;" id="show_hide"></div>
	<div class="wowwindow-title"><message:message code="alphaNumTab" />&nbsp;<message:message code='query'/></div>
 </div>

	<div class="slidingDiv" style="display: block;">
	 <table class="display1" id="gridtableID"  style="width:560px;table-layout: fixed; overflow: hidden;">
		<colgroup>
	        <col width="100px">
	        <col width="460px">
   		 </colgroup>
           <thead>
           <% if ("numTab".equalsIgnoreCase(strATNT) == true) {%>
	           <th class="ui-state-default" nowrap><message:message code="numTab" /></th>
	       <% }else{%>
	           <th class="ui-state-default" nowrap><message:message code="alphaTab" /></th>
	       <% }%>
	       		<th class="ui-state-default" nowrap><message:message code="description" /></th>
           </thead>
	        <tbody>
	<%if (intRecCount == 2 && index == 1){
	 	 TabVb vObjMain = (TabVb) arrListMain.get(1);%>
			<script>
				sessionStorage.setItem("popup",'');
				displayDetails('<%=vObjMain.getTab()%>','<%=vObjMain.getTabDescription()%>');
			</script>
			<%} if (intRecCount > 1) {
		int intCount =0;
		for(Ctr=1; Ctr < arrListMain.size(); Ctr++){%>
        <% if ("numTab".equalsIgnoreCase(strATNT) == true) {
          TabVb dObjNum = (TabVb) arrListMain.get(Ctr); %>
          <tr id='<%=dObjNum.getTab()%>n' <%if(Ctr%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%> >
          <td id="t" nowrap  align="left">
          	<a id="tes" style="text-decoration: none;color:#000;" href="javascript:displayDetails('<%=dObjNum.getTab()%>','<%=dObjNum.getTabDescription()%>');"><%=dObjNum.getTab()%></a>
          	</td>
          <td id="t" nowrap align="left">&nbsp;&nbsp;
          	<a style="text-decoration: none;color:#000;" href="javascript:displayDetails('<%=dObjNum.getTab()%>','<%=dObjNum.getTabDescription()%>');"><%=dObjNum.getTabDescription()%></a>
          <input type = "hidden" name = "txtNumTab<%=intCount%>" value="<%=dObjNum.getTab()%>">
          <input type = "hidden" name = "txtNumDesc<%=intCount%>" value="<%=dObjNum.getTabDescription()%>">
          <input type = "hidden" name = "htxtmkr<%=intCount%>" value="<%=dObjNum.getMaker()%>">
		</td>
         <% } else  {
        	 TabVb dObjAlpha = (TabVb) arrListMain.get(Ctr); %>
		  <tr id='<%=dObjAlpha.getTab()%>n' <%if(Ctr%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%> >        	 
          <td  id="t" nowrap  align="left">
          	<a  id="tes" style="text-decoration: none;color:#000;" href="javascript:displayDetails('<%=dObjAlpha.getTab()%>','<%=dObjAlpha.getTabDescription()%>');"><%=dObjAlpha.getTab()%></a></td>
           <td  id="t" nowrap  align="left">&nbsp;&nbsp;<a style="text-decoration: none;color:#000;" href="javascript:displayDetails('<%=dObjAlpha.getTab()%>','<%=dObjAlpha.getTabDescription()%>');"><%=dObjAlpha.getTabDescription()%></a>
	           <input type = "hidden" name = "txtNumTab<%=intCount%>" value="<%=dObjAlpha.getTab()%>">
	           <input type = "hidden" name = "txtNumDesc<%=intCount%>" value="<%=dObjAlpha.getTabDescription()%>">
	           <input type = "hidden" name = "htxtmkr<%=intCount%>" value="<%=dObjAlpha.getMaker()%>">
           </td>
	<%}%>
        </tr>
<%intCount++; }%>
<% } else{   %>
  <tr class="heading1" height='20'>
 	 <td width="100%" colspan=2 align=center style="color:red;text-align:center;"><message:message code="sorryNoRecordsFound" /></td>
  </tr>
<%}%>
<%if(intRecCount<21){
  int extraRecords = intDisplaySize - intRecCount;
  for(int loopcnt4 = 0; loopcnt4<=extraRecords; loopcnt4++){%>
  	<tr <%if(loopcnt4%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>>
  	<td id="t">&nbsp;</td>
    <td id="t">&nbsp;</td>
   </tr>
 <%}
  } %>
</tbody>
</table>
<%if (intRecCount > 1){%>
<hr style="color:#2A3672;">
 	<table border="0" width="100%" cellspacing=0 style="font-family:Arial;font-weight:bold;font-size:12px;margin-bottom:10px;">
   	<tr  class="row1">
	<td width="90%" style="padding-left:10px;visibility: visible;color:#000;">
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