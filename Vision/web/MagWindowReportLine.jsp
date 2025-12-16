<%@page import="com.vision.vb.MagnifierResultVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<%@taglib uri="http://www.springframework.org/tags" prefix="message"%>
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
	MagnifierResultVb magnifierResultVb = new MagnifierResultVb(); 
	ArrayList arrListMenuGroup = null;
	ExceptionCode exceptionCode = null;
	if(request.getAttribute("ExceptionCode")!=null){
		exceptionCode = (ExceptionCode)request.getAttribute("ExceptionCode");
		magnifierResultVb = (MagnifierResultVb)exceptionCode.getOtherInfo();
		arrListMain = (ArrayList)exceptionCode.getResponse();
		intRecCount = arrListMain.size();
	}
	long totalRows = magnifierResultVb.getTotalRows();
	int index = (magnifierResultVb.getInternalStatus()==0 ? 1: magnifierResultVb.getInternalStatus());
	String displayMessage = (((index-1) * pageSize) +1)   + " to " + ((index * pageSize) > magnifierResultVb.getTotalRows() ? magnifierResultVb.getTotalRows() : (index * pageSize)) + " of " + magnifierResultVb.getTotalRows();

%>
<script>
if(document.getElementById('lightcontent')){
    var c=$('#lightcontent').attr('class');
    if( (c=='white_overlaycontent ui-draggable expand1') && (c=='white_overlaycontent expand1')){
        c='white_overlaycontent ui-draggable expand';
    }
    if( (c!='white_overlaycontent ui-draggable expand') && (c!='white_overlaycontent expand')){
    	$(".slidingDiv").slideToggle();
        $(this).toggleClass("expanded");
        if(screen.height<=768){
        	$('.white_overlaycontent').toggleClass("expand1");
        }else{
        	$('.white_overlaycontent').toggleClass("expand");
        }
	}
} 
$( "#lightcontentreview" ).draggable({
	    containment: "body",
	    cursor: "move",
	    handle:".wowwindow-controlbar"
});
if($('#commonOverlay').length=="0"){
	$('body').append('<div id="commonOverlay"></div>');
}

if(document.getElementById('txtRecodCount').value>2){
	document.getElementById('lightcontentreview').style.display='block';
	document.getElementById('fadecontentreview').style.display='block';
}else{
	document.getElementById('lightcontentreview').style.display='block';
	document.getElementById('fadecontentreview').style.display='block';
}

var targetField1 = "<%=magnifierResultVb.getTargetField1()%>";
var targetField2 = "<%=magnifierResultVb.getTargetField2()%>";
var targetFieldDesc = "<%=magnifierResultVb.getTargetFieldDesc()%>";
var targetField3 = "<%=magnifierResultVb.getTargetField3()%>";
<%if(magnifierResultVb.getColumnNine()!=null){%>
var targetField4 = "<%=magnifierResultVb.getTargetField4()%>";
<%}%>

function displayDetailsMagPop(value1, value2, value3, value4,value5, highid){

	
	if(targetField1 != ""){
		   document.getElementById(targetField1).value = value1;
	}
	if(targetField2 != ""){
		document.getElementById(targetField2).value = value2;
	}
	if(targetFieldDesc != ""){
		 document.getElementById(targetFieldDesc).value = value4;
	}
	if(targetField3 != ""){
		 document.getElementById(targetField3).value = value3;
	}
	if(targetField4 != ""){
		 document.getElementById(targetField4).value = value5;
	}
	fnReportingLine();
	document.getElementById('lightcontentreview').style.display='none';
	document.getElementById('fadecontentreview').style.display='none';
	$('#commonOverlay').remove();
}
function fnCloseReportingLine(){
	document.getElementById('lightcontentreview').style.display='none';
	document.getElementById('fadecontentreview').style.display='none';
	$('#commonOverlay').remove();
}
function navPageMag(d){
	var index = parseInt(document.getElementById("txtMagnifierInternalStatus").value);
	if(index == 0)
		index = index + 1;
	index +=d;
	refreshDataProvider2(index);	
}
var ajx_req1;
function refreshDataProvider2(start){
	document.getElementById("txtMagnifierCurrentPage").value = start;
	document.getElementById("txtMagnifierInternalStatus").value = start;
	document.getElementById('lightcontentreview').style.display='block';
	document.getElementById('fadecontentreview').style.display='block';
	var mydata = $("form#mag_winpopup").serialize();
		
    if(ajx_req1){
	  	ajx_req1.abort();
   	}
    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({
        type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
        url: 'MagWindowReportLine.html',
        data: mydata,
        beforeSend: function (){
           		 showProgressBar();
         },complete: function (){
	          	hideProgressBar();
	          	 $('.slidingDiv1 > .display1').dataTable( {
		 		 		"scrollY":"450px",
		 		 		"scrollCollapse": true,
		 		 		"paging": false,
		 		 		"searching": false,
		 		 		"info": false,
		 		 		"ordering": false,
		 		 		"destroy": false
		 		 	});
	        	document.getElementById('lightcontentreview').style.display='block';
				document.getElementById('fadecontentreview').style.display='block';		
        	  },
        success: function(response, textStatus, xhr) {
           $('#lightcontentreview').html(response);
        },
        error: function(xhr, textStatus, errorThrown) {
	 		$('#lightcontentreview').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound" javaScriptEscape="true" /></p>');
        }
    });
}
</script>

<FORM NAME="mag_winpopup"  id="mag_winpopup" METHOD="POST">
<!-- Pagination Perpose -->
<input type="hidden" name="currentPage" id="txtMagnifierCurrentPage" value="<%=magnifierResultVb.getCurrentPage() %>"/>
<input type="hidden" name="totalRows" value="<%=magnifierResultVb.getTotalRows() %>"/>
<input type="hidden" name="internalStatus" id="txtMagnifierInternalStatus" value="<%=magnifierResultVb.getInternalStatus() %>"/>
<input type="hidden" name="txtRecodCount" id="txtRecodCount" value="<%=intRecCount%>"/>
<input type="hidden" name="query" value="<%=magnifierResultVb.getQuery()%>"/>
<input type="hidden" name="header1" value="<%=magnifierResultVb.getHeader1()%>"/>
<input type="hidden" name="header2" value="<%=magnifierResultVb.getHeader2()%>"/>
<input type="hidden" name="header3" value="<%=magnifierResultVb.getHeader3()%>"/>
<input type="hidden" name="header4" value="<%=magnifierResultVb.getHeader4()%>"/>
<input type="hidden" name="targetField1" id="targetField1" value="<%=magnifierResultVb.getTargetField1()%>"/>
<input type="hidden" name="targetField2" id="targetField2" value="<%=magnifierResultVb.getTargetField2()%>"/>
<input type="hidden" name="targetFieldDesc" id="targetFieldDesc" value="<%=magnifierResultVb.getTargetFieldDesc()%>"/>
<input type="hidden" name="targetField3" id="targetField3" value="<%=magnifierResultVb.getTargetField3()%>"/>
<input type="hidden" name="targetField4" id="targetField4" value="<%=magnifierResultVb.getTargetField4()%>"/>
<input type="hidden" name="numberOfCols" value="<%=magnifierResultVb.getNumberOfCols()%>"/>
<input type="hidden" name="makerName" value="<%=magnifierResultVb.getMakerName()%>"/>

<div class="wowwindow-controlbar">
	<div class="close" style="cursor:pointer;margin-top:5px;"  onClick="fnCloseReportingLine();" ></div>
		<span class="wowwindow-title"><%=magnifierResultVb.getMakerName()%></span>
	</div>
	
	<div class="slidingDiv1" style="display: block;padding-top:0px !important;">

		<table class="display1" id="gridtableID2"
			style="margin-left:0px !important;margin-right:0px !important;width: 100%">
		<%-- <colgroup>
			<% if(!"".equalsIgnoreCase(magnifierResultVb.getHeader1())){%>
				<col width="<%=magnifierResultVb.getCoumnOneWidth() %>px">
			<%} if(!"".equalsIgnoreCase(magnifierResultVb.getHeader2())){ %>
	        	<col width="<%=magnifierResultVb.getCoumnTowWidth() %>px">
	        <%} if(!"".equalsIgnoreCase(magnifierResultVb.getHeader3())){ %>
	        	<col width="<%=magnifierResultVb.getCoumnFourWidth() %>px">
	        <%} if(!"".equalsIgnoreCase(magnifierResultVb.getHeader4())){ %>
	        	<col width="<%=magnifierResultVb.getCoumnThreeWidth() %>px">
	        <%}%>	        
   		 </colgroup> --%>
           <thead>
              	<% if(!"".equalsIgnoreCase(magnifierResultVb.getHeader1())){%>
				<th class="ui-state-default"nowrap="nowrap"><%=magnifierResultVb.getHeader1() %></th>
				<%} if(!"".equalsIgnoreCase(magnifierResultVb.getHeader2())){ %>
		        	<th class="ui-state-default"nowrap="nowrap"><%=magnifierResultVb.getHeader2() %></th>
		        <%} if(!"".equalsIgnoreCase(magnifierResultVb.getHeader3())){ %>
		        	<th class="ui-state-default"nowrap="nowrap"><%=magnifierResultVb.getHeader3() %></th>
		        <%} if(!"".equalsIgnoreCase(magnifierResultVb.getHeader4())){ %>
		        	<th class="ui-state-default"nowrap="nowrap"><%=magnifierResultVb.getHeader4() %></th>
		        <%} %>
	        
           </thead>
	        <tbody>

<%if (intRecCount == 2 && index==1) {%>
	<%magnifierResultVb = (MagnifierResultVb) arrListMain.get(1); %>
	<script>
		displayDetailsMagPop('<%=magnifierResultVb.getColumnSeven() %>', '<%=magnifierResultVb.getColumnEight() %>','<%=magnifierResultVb.getColumnFive() %>' ,'<%=magnifierResultVb.getColumnSix() %>','<%=magnifierResultVb.getColumnNine() %>',0);
	</script>   
<%}else if (intRecCount > 1){
	for(Ctr=1; Ctr < arrListMain.size(); Ctr++){
	%>
	   <tr id='<%=Ctr %>n' <%if(Ctr%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>>
	    <%MagnifierResultVb tempVobject = (MagnifierResultVb) arrListMain.get(Ctr); 
        if(!"".equalsIgnoreCase(magnifierResultVb.getHeader1())){%>
			<td id="t" nowrap="nowrap" >&nbsp;<a href="javascript:displayDetailsMagPop('<%=tempVobject.getColumnSeven() %>', '<%=tempVobject.getColumnEight() %>','<%=tempVobject.getColumnFive() %>','<%=tempVobject.getColumnSix() %>','<%=tempVobject.getColumnNine() %>','<%=Ctr %>n');" style="text-decoration: none;color:#000;"><%=tempVobject.getColumnNine() %></a></td>
		<%} if(!"".equalsIgnoreCase(magnifierResultVb.getHeader2())){%>
			<td id="t" nowrap="nowrap"  >&nbsp;<a href="javascript:displayDetailsMagPop('<%=tempVobject.getColumnSeven() %>', '<%=tempVobject.getColumnEight() %>','<%=tempVobject.getColumnFive() %>','<%=tempVobject.getColumnSix() %>','<%=tempVobject.getColumnNine() %>','<%=Ctr %>n');" style="text-decoration: none;color:#000;"><%=tempVobject.getColumnTen() %></a></td>
		<%} if(!"".equalsIgnoreCase(magnifierResultVb.getHeader4())){%>
			<td id="t" nowrap="nowrap"  >&nbsp;<a href="javascript:displayDetailsMagPop('<%=tempVobject.getColumnSeven() %>', '<%=tempVobject.getColumnEight() %>','<%=tempVobject.getColumnFive() %>','<%=tempVobject.getColumnSix() %>','<%=tempVobject.getColumnNine() %>','<%=Ctr %>n');" style="text-decoration: none;color:#000;"><%=tempVobject.getColumnFive() %></a></td>
		<%} if(!"".equalsIgnoreCase(magnifierResultVb.getHeader3())){%>
			<td id="t" nowrap="nowrap"  >&nbsp;<a href="javascript:displayDetailsMagPop('<%=tempVobject.getColumnSeven() %>', '<%=tempVobject.getColumnEight() %>','<%=tempVobject.getColumnFive() %>','<%=tempVobject.getColumnSix() %>','<%=tempVobject.getColumnNine() %>','<%=Ctr %>n');" style="text-decoration: none;color:#000;"><%=tempVobject.getColumnSix() %></a></td>
		<%}%>	
	<%}%>
	</tr>
		<%}else{
			Ctr = Ctr+2;
		%>
		<tr style="height: 22px !important">
		 <td width="100%" <%if(magnifierResultVb.getNumberOfCols()>2){%> colspan=2 <%}else{%> colspan=2<%}%> align=center style="color:red;text-align:center;"><message:message code="sorryNoRecordsFound" /></td>
		</tr>
	<%}%>
	
	
<%if(intRecCount<21){
  //Ctr = Ctr+2;
  for(; Ctr<=intDisplaySize; Ctr++){%>
  	<tr <%if(Ctr%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>>
		<%if(!"".equalsIgnoreCase(magnifierResultVb.getHeader1())){%>
			<td id="t">&nbsp;</td>
		<%} if(!"".equalsIgnoreCase(magnifierResultVb.getHeader2())){%>
			<td id="t">&nbsp;</td>
		<%} if(!"".equalsIgnoreCase(magnifierResultVb.getHeader4())){%>
			<td id="t">&nbsp;</td>
		<%} if(!"".equalsIgnoreCase(magnifierResultVb.getHeader3())){%>
			<td id="t">&nbsp;</td>
		<%}%>	    
	</tr>
 <%}
  } %>
  
</tbody>
</table>

<%if (intRecCount > 1){%>
<hr style="color:#2A3672;">
 	<table border="0" width="100%" cellspacing=0 style="background:#ffffff;font-family:Arial;font-weight:bold;font-size:12px;">
   	<tr  class="row1">
    	<td width="90%" style="padding-left:10px;visibility: visible" >
     	Displaying records <%=displayMessage%>
    	</td>
    	<%if(index > 1){%>
    		<td width="100" style="visibility:visible; cursor: pointer;" >
    		<img id = "imgprevious" onclick="navPageMag(-1)" src="images/prev_on.gif" title="Click to Move Previous " style="cursor:hand;">
    		</td>
    	<%}else{%>
    		<td width="100" style="visibility:visible;" >
    		<img id = "imgprevious" onclick="" src="images/prev_off.gif" title="" >
    		</td>
    	<%}if ((index * pageSize) < totalRows){%>
    		<td width="100" class="left" style="visibility:visible; cursor: pointer;" >
    		<img id = "imgprevious" onclick="navPageMag(1);" src="images/next_on.gif" title="Click to Move Next " style="cursor:hand;">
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
