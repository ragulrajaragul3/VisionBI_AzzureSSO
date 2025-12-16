<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.wb.FinAdjOffsetsWb"%>
<%@page import="com.vision.vb.FinAdjOffsetsVb"%>
<%@page import="com.vision.vb.VisionUsersVb"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<script src="js/jquery-ui.js"></script>
<%@taglib uri="http://www.springframework.org/tags" prefix="message"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%/* JSP Variables Initialisation */
  	String strResult       = "";
	ArrayList arrListMain  = null;
	ArrayList queryResult  = null;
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
	FinAdjOffsetsVb vObjMain = null;
	ArrayList<NumSubTabVb> arrListOffsetType = null;
	ExceptionCode exceptionCode = null;
	if(session.getAttribute("userDetails")!=null)
		visionUsersVb = (VisionUsersVb)session.getAttribute("userDetails");
 	
	if(request.getAttribute("queryPopupList") != null){
 		queryResult = (ArrayList)request.getAttribute("queryPopupList");
		arrListOffsetType = (ArrayList)queryResult.get(0);
		arrListMain = (ArrayList)queryResult.get(1);
		intRecCount = arrListMain.size();
		vObjMain = (FinAdjOffsetsVb)arrListMain.get(0);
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
		vObjMain = (FinAdjOffsetsVb)arrListMain.get(0);		
		System.out.println("exceptionCode.getErrorMsg() : "+exceptionCode.getErrorMsg());
	}
 	long totalRows = vObjMain.getTotalRows();
 	intMaker = visionUsersVb.getVisionId();
 	int index = (vObjMain.getInternalStatus()==0 ? 1: vObjMain.getInternalStatus());
 	int displayMessage = (((index - 1) * pageSize) + 1);
	long dispMsgTot = ((index * pageSize) > vObjMain.getTotalRows() ? vObjMain.getTotalRows() : (index * pageSize));
	long rowsCount = vObjMain.getTotalRows();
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

function fnClose(){
	top.opener.document.frmFinAdjOffsets.htxtshowpopup.value = "false";
}
function displayDetails(varAdjReference, varCountry, varLeBook, varOffsetType, varStat,highid){
	sessionStorage.setItem("CheckOperation",'NO');
	if(highid!='0'){
		$("table.display1 > tbody > tr").removeAttr('style');
		$("table.display1 > tbody > tr td a").css('color','#000');
	
	   	$("table.display1 > tbody > tr#"+highid+"").css('background-color','#29abe1');
	   	$("table.display1 > tbody > tr#"+highid+" a").css('color','#000');
	}
 	document.frmFinAdjOffsets.txtAdjReference.disabled = false;
	document.frmFinAdjOffsets.txtAdjReference.value = varAdjReference;
	document.frmFinAdjOffsets.txtCountry.disabled = false;
	document.frmFinAdjOffsets.txtCountry.value = varCountry;
	document.frmFinAdjOffsets.txtLeBook.disabled = false;
	document.frmFinAdjOffsets.txtLeBook.value = varLeBook;
	document.frmFinAdjOffsets.lstOffsetType.disabled = false;
	document.frmFinAdjOffsets.lstOffsetType.value = varOffsetType;
	fnSubmitVT();
	
}
function navPage(d){
	var index = parseInt(document.getElementById("txtInternalStatus").value);
	if(index == 0)
		index = index + 1;
	index +=d;
	refreshDataProvider(index);	
}
function refreshDataProvider(start){
	document.getElementById("txtCurrentPage").value = start;
	document.getElementById("txtInternalStatus").value = start;
	document.getElementById('lightcontent').style.display='block';
	document.getElementById('fadecontent').style.display='block';
	
    if(ajx_req1){
	  	ajx_req1.abort();
   	}
    var queryString = '';
   	document.getElementById("txtInternalStatus").value = start;  
	queryString = $("#frm_winpopup").serialize();
   	queryString=queryString+'&totalRows='+document.getElementById("txtTotalRows").value;
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'queryPopupFinAdjOffsets.html?'+queryString,
		 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		 	   beforeSend: function (){
         		 showProgressBar();
      	  	},complete: function (){
		          	hideProgressBar();
		        	document.getElementById('lightcontent').style.display='block';
					document.getElementById('fadecontent').style.display='block';		
     		},
		 	  success: function(output) {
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
<input type="hidden" name="currentPage" id="txtCurrentPage" value="<%=vObjMain.getCurrentPage()%>"/>
<input type="hidden" name="totalRows" id="txtTotalRows" value="<%=vObjMain.getTotalRows()%>"/>
<input type="hidden" name="internalStatus" id="txtInternalStatus" value="<%=vObjMain.getInternalStatus()%>"/>
<input type="hidden" name="txtRecodCount" value="<%=intRecCount%>"/>
<input type="hidden" name="csrfPreventionSalt" id="txtCsrfPreventionSalt" value="<c:out value='${csrfPreventionSalt}'/>"/>
<!-- Query Based on main page fields -->
<input type="hidden" name="country" value="<%=vObjMain.getCountry()%>"/>
<input type="hidden" name="leBook" value="<%=vObjMain.getLeBook()%>"/>
<input type="hidden" name="offsetType" value="<%=vObjMain.getOffsetType()%>"/>
<input type="hidden" name="adjReference" value="<%=vObjMain.getAdjReference()%>"/>
<input type="hidden" name="faReasonCode" value="<%=vObjMain.getFaReasonCode()%>"/>
<input type="hidden" name="supplement" value="<%=vObjMain.getSupplement()%>"/>
<input type="hidden" name="originatingOuc" value="<%=vObjMain.getOriginatingOuc()%>"/>
<input type="hidden" name="currencyOffset" value="<%=vObjMain.getCurrencyOffset()%>"/>
<input type="hidden" name="fdFactor" value="<%=vObjMain.getFdFactor()%>"/>
<input type="hidden" name="glEnrichId" value="<%=vObjMain.getGlEnrichId()%>"/>
<input type="hidden" name="plGlStart" value="<%=vObjMain.getPlGlStart()%>"/>
<input type="hidden" name="plGlStartDesc" value="<%=vObjMain.getPlGlStartDesc()%>"/>
<input type="hidden" name="plGlEnd" value="<%=vObjMain.getPlGlEnd()%>"/>
<input type="hidden" name="plGlEndDesc" value="<%=vObjMain.getPlGlEndDesc()%>"/>
<input type="hidden" name="bsGlStart" value="<%=vObjMain.getBsGlStart()%>"/>
<input type="hidden" name="bsGlStartDesc" value="<%=vObjMain.getBsGlStartDesc()%>"/>
<input type="hidden" name="bsGlEnd" value="<%=vObjMain.getBsGlEnd()%>"/>
<input type="hidden" name="bsGlEndDesc" value="<%=vObjMain.getBsGlEndDesc()%>"/>
<input type="hidden" name="mrlAttributeLevel" value="<%=vObjMain.getMrlAttributeLevel()%>"/>
<input type="hidden" name="mrlAttributeStart" value="<%=vObjMain.getMrlAttributeStart()%>"/>
<input type="hidden" name="mrlAttributeEnd" value="<%=vObjMain.getMrlAttributeEnd()%>"/>
<input type="hidden" name="mrlBalType" value="<%=vObjMain.getMrlBalType()%>"/>
<input type="hidden" name="frlAttributeLevel" value="<%=vObjMain.getFrlAttributeLevel()%>"/>
<input type="hidden" name="frlAttributeStart" value="<%=vObjMain.getFrlAttributeStart()%>"/>
<input type="hidden" name="frlAttributeEnd" value="<%=vObjMain.getFrlAttributeEnd()%>"/>
<input type="hidden" name="frlBalType" value="<%=vObjMain.getFrlBalType()%>"/>
<input type="hidden" name="misCcy" value="<%=vObjMain.getMisCcy()%>"/>
<input type="hidden" name="postedStatus" value="<%=vObjMain.getPostedStatus()%>"/>
<input type="hidden" name="finAdjOffsetStatus" value="<%=vObjMain.getFinAdjOffsetStatus()%>"/>
<input type="hidden" name="recordIndicator" value="<%=vObjMain.getRecordIndicator()%>"/>

<div class="wowwindow-controlbar">
	<div class="close" title="<message:message code="clickToClose"/>" style="cursor:pointer;margin-top:5px;" onClick="lightclose();"></div>
	<div class="minimize"  title="<message:message code="clickToMinimize"/>"  style="margin-top:5px;cursor:pointer;" id="show_hide"></div>
	<div class="wowwindow-title"><message:message code="finAdjOffsetQuery" /></div>
 </div>
	<div class="slidingDiv" style="display: block;">
	
		 <table class="display1" id="gridtableID" style="width:560px;table-layout: fixed; overflow: hidden;">
		 <colgroup>
	       <col width="55px">
	       <col width="55px">
	       <col width="160px">
	       <col width="85px">
	       <col width="90px">
	       </colgroup>
   		 
            <thead>
                <tr>
				<th class="ui-state-default" nowrap><message:message code="country" /></th>
				<th class="ui-state-default" nowrap><message:message code="leBook" /></th>
				<th class="ui-state-default" nowrap><message:message code="offsetType" /></th>
		        <th class="ui-state-default" nowrap><message:message code="adjReference" /></th>
		        <th class="ui-state-default" nowrap><message:message code="indicator" /></th>
		      
                </tr>
            </thead>
	        <tbody>
	        
	        <%if ((intRecCount  == 2) && ("".equalsIgnoreCase(strSeverity)) && index==1){%>
			<%vObjMain = (FinAdjOffsetsVb) arrListMain.get(1);%>
			<script>
				sessionStorage.setItem("popup",'');
				
				displayDetails('<%=vObjMain.getAdjReference()%>', '<%=vObjMain.getCountry()%>', '<%=vObjMain.getLeBook()%>','<%=vObjMain.getOffsetType()%>',0,0);
			</script>	
			<%} else if (intRecCount > 1){
				for(Ctr=1; Ctr < arrListMain.size(); Ctr++){
					
					/*if (intDisplaySize != 0){
						// If the total record is > display range, then remove the Last record from the array List
						if (Ctr == intDisplaySize){
							break;
						}
					}*/%>
		<tr id='<%=Ctr %>n' <%if(Ctr%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>>
				<%vObjMain = (FinAdjOffsetsVb) arrListMain.get(Ctr);%>
		<td id="t">
			<a id="aID" title="<%=((vObjMain.getCountry().length()>=23)?vObjMain.getCountry():"")%>" href="javascript:displayDetails('<%=vObjMain.getAdjReference()%>', '<%=vObjMain.getCountry()%>', '<%=vObjMain.getLeBook()%>','<%=vObjMain.getOffsetType()%>', '<%=vObjMain.getRecordIndicator()%>','<%=Ctr %>n');"><%=((vObjMain.getCountry().length()>23)?vObjMain.getCountry().substring(0, 23)+"..":vObjMain.getCountry())%></a>
		</td>
		<td id="t">
			<a id="aID" title="<%=((vObjMain.getLeBook().length()>=23)?vObjMain.getLeBook():"")%>" href="javascript:displayDetails('<%=vObjMain.getAdjReference()%>', '<%=vObjMain.getCountry()%>', '<%=vObjMain.getLeBook()%>','<%=vObjMain.getOffsetType()%>', '<%=vObjMain.getRecordIndicator()%>','<%=Ctr %>n');"><%=((vObjMain.getLeBook().length()>23)?vObjMain.getLeBook().substring(0, 23)+"..":vObjMain.getLeBook())%></a>
		</td>
		<td id="t" nowrap="nowrap">&nbsp;<a href="javascript:displayDetails('<%=vObjMain.getAdjReference()%>', '<%=vObjMain.getCountry()%>', '<%=vObjMain.getLeBook()%>','<%=vObjMain.getOffsetType()%>', '<%=vObjMain.getRecordIndicator()%>','<%=Ctr %>n');" style="text-decoration: none;color:#000;">
			<%for (NumSubTabVb numSubTabVb: arrListOffsetType){
				if (vObjMain.getOffsetType() == numSubTabVb.getNumSubTab()){
				%><%=numSubTabVb.getDescription().trim()%>
				<%}}%>
			</a>
		</td>
		<td id="t">
			<a id="aID" title="<%=((vObjMain.getAdjReference().length()>=23)?vObjMain.getAdjReference():"")%>" href="javascript:displayDetails('<%=vObjMain.getAdjReference()%>', '<%=vObjMain.getCountry()%>', '<%=vObjMain.getLeBook()%>','<%=vObjMain.getOffsetType()%>', '<%=vObjMain.getRecordIndicator()%>','<%=Ctr %>n');"><%=((vObjMain.getAdjReference().length()>23)?vObjMain.getAdjReference().substring(0, 23)+"..":vObjMain.getAdjReference())%></a>
		</td>		
		<td id="t">
			<%if (vObjMain.getRecordIndicator() == 0){%>
			<a  id="aID" href="javascript:displayDetails('<%=vObjMain.getAdjReference()%>', '<%=vObjMain.getCountry()%>', '<%=vObjMain.getLeBook()%>','<%=vObjMain.getOffsetType()%>', '<%=vObjMain.getRecordIndicator()%>','<%=Ctr %>n');">Authorised</a>
			<%}else if (vObjMain.getRecordIndicator() == 2){%>
			<a id="aID" href="javascript:displayDetails('<%=vObjMain.getAdjReference()%>', '<%=vObjMain.getCountry()%>', '<%=vObjMain.getLeBook()%>','<%=vObjMain.getOffsetType()%>', '<%=vObjMain.getRecordIndicator()%>','<%=Ctr %>n');">InActive Pending</a>
			<%}else if (vObjMain.getRecordIndicator() == 1 ){%>
			<a id="aID" href="javascript:displayDetails('<%=vObjMain.getAdjReference()%>', '<%=vObjMain.getCountry()%>', '<%=vObjMain.getLeBook()%>','<%=vObjMain.getOffsetType()%>', '<%=vObjMain.getRecordIndicator()%>','<%=Ctr %>n');">Active Pending</a>
			<%}else if (vObjMain.getRecordIndicator() == 3 ){%>
			<a id="aID" href="javascript:displayDetails('<%=vObjMain.getAdjReference()%>', '<%=vObjMain.getCountry()%>', '<%=vObjMain.getLeBook()%>','<%=vObjMain.getOffsetType()%>', '<%=vObjMain.getRecordIndicator()%>','<%=Ctr %>n');">Delete Pending</a>
			<%}else if (vObjMain.getRecordIndicator() == 4 ){%>
			<a id="aID" href="javascript:displayDetails('<%=vObjMain.getAdjReference()%>', '<%=vObjMain.getCountry()%>', '<%=vObjMain.getLeBook()%>','<%=vObjMain.getOffsetType()%>', '<%=vObjMain.getRecordIndicator()%>','<%=Ctr %>n');">Pending</a>
			<%}%>
			<input type="hidden" name="txtAdjReference<%=Ctr%>" value="<%=vObjMain.getAdjReference()%>">
			<input type="hidden" name="txtCountry<%=Ctr%>" value="<%=vObjMain.getCountry()%>">
			<input type="hidden" name="txtLeBook<%=Ctr%>" value="<%=vObjMain.getLeBook()%>">
			<input type="hidden" name="lstOffsetType<%=Ctr%>" value="<%=vObjMain.getOffsetType()%>">
			<input type="hidden" name="htxtRecordIndicator<%=Ctr%>" value="<%=vObjMain.getRecordIndicator()%>">
			<input type="hidden" name="htxtmaker<%=Ctr%>" id="htxtmaker<%=Ctr%>" value="<%=vObjMain.getMaker()%>">		
		</td>
		<%}%>
		</tr>
		<%}else{
			Ctr = Ctr+2;
		%>
		<tr style="height: 22px !important">
			<td width="100%" colspan=5 align=center style="color:red;text-align:center;"><message:message code="sorryNoRecordsFound" /></td>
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
     	<message:message code="displayingRecords" /> <%=displayMessage%> <message:message code="to" /> <%=dispMsgTot%> <message:message code="of" /> <%=rowsCount%>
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
<%}
 if(strResult.trim().length() > 0){
	if("F".equalsIgnoreCase(strSeverity)){%>
		<script>
		if(sessionStorage.getItem("CheckOperation")=='Yes'){
			$.msgBox({
				title:"<message:message code='error' javaScriptEscape='true' />",
			    content:"<%=strResult%>",
			    type:"error"
			});
		}
		</script>	
<%}else if("S".equalsIgnoreCase(strSeverity)){%>
		<script>
		if(sessionStorage.getItem("CheckOperation")=='Yes'){
			$.msgBox({
			    title:"<message:message code='success' javaScriptEscape='true' />",
			    content:"<%=strResult%>"
			});
		}
					
		</script>
<%}}%>
</div>
</FORM>
