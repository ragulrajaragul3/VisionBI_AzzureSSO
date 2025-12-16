<%@page import="com.vision.vb.MagnifierResultVb"%>
<%@page import="com.vision.vb.VisionUsersVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<%@taglib uri="http://www.springframework.org/tags" prefix="message"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<!-- <script src="js/jquery-ui.js"></script> -->
<%/* JSP Variables Initialisation */
	String strResult       = "";
	ArrayList arrListMain  = null;
  	String strSeverity = "";
	int intRecCount        = 0;
	int Ctr                = 0;
	int pageSize = 20;
	int intDisplaySize     = 20;
	MagnifierResultVb magnifierResultVb = new MagnifierResultVb(); 
	ExceptionCode exceptionCode = null;
	VisionUsersVb visionUsersVb = null;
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
		if(exceptionCode.getOtherInfo()!=null){
			magnifierResultVb = (MagnifierResultVb)exceptionCode.getOtherInfo();
			arrListMain = (ArrayList)exceptionCode.getResponse();
			intRecCount = arrListMain.size();
		}
	}
	long totalRows = magnifierResultVb.getTotalRows();
	int index = (magnifierResultVb.getInternalStatus()==0 ? 1: magnifierResultVb.getInternalStatus());
	String displayMessage = (((index-1) * pageSize) +1)   + " to " + ((index * pageSize) > magnifierResultVb.getTotalRows() ? magnifierResultVb.getTotalRows() : (index * pageSize)) + " of " + magnifierResultVb.getTotalRows();
%>
<script>
function navPageMag(d){
	var index = parseInt(document.getElementById("txtMagnifierInternalStatus").value);
	if(index == 0)
		index = index + 1;
	index +=d;
	refreshDataProvider2(index);	
}
var input = document.getElementById("txtSearch");
input.addEventListener("keypress", function(event) {
  if (event.keyCode === 13) {
   event.preventDefault();
//   document.getElementById("searchButton").click();
	 searchQueriesInBoth(1);
  }
});
var ajx_req1;
function refreshDataProvider2(start){
	document.getElementById("txtMagnifierCurrentPage").value = start;
	document.getElementById("txtMagnifierInternalStatus").value = start;
	document.getElementById('lightcontentreview').style.display='block';
	document.getElementById('fadecontentreview').style.display='block';
	var mydata = $("form#frm_winpopup").serialize();
		
    if(ajx_req1){
	  	ajx_req1.abort();
   	}     		
    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({
        type: "POST",
 headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
        url: 'usercatalog.html',
        data: mydata,
 	    beforeSend: function (){
 	    	document.getElementById('lightcontentreview').style.display='none';
			document.getElementById('fadecontentreview').style.display='none';	
     		showProgressBar();
     		$('#dialog').css('z-index','1006');
     		$('#dialog').css('left','35%');
  	 	},complete: function (){
	        hideProgressBar();
	        document.getElementById('lightcontentreview').style.display='block';
			document.getElementById('fadecontentreview').style.display='block';		
 	  	},success: function(response, textStatus, xhr) {
           $('#lightcontentreview').html(response);
        },
        error: function(xhr, textStatus, errorThrown) {
	 		$('#lightcontentreview').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound" javaScriptEscape="true" /></p>');
        }
    });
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

$( "#lightcontentreview" ).draggable({
   	    containment: "body",
   	    cursor: "move",
   	    handle:".wowwindow-controlbar"
});

$('table.display > tbody > tr td#ch input[type="checkbox"]:checked').each(function(i, selected) {
	 $('#buttonUpdatePostings').removeAttr('disabled');
	 $('#buttonUpdatePostings').css('color', '#FFF');
	 $('#buttonUpdatePostings').css('opacity', '');
	  rep[i]=$(this).attr('id');
});

function fnPopSelectall(ctrlName){
	$('.slidingDiv1 > table.display1 > tbody > tr td#ch input[type="checkbox"]').each(function() {
		if($(this).prop("checked")== true){
			$(this).removeAttr("checked");
		}else{
			$(this).prop("checked","checked");
		}
 	});
	$(".slidingDiv1 > table.display1 > tbody > tr").removeAttr('style');
	$(".slidingDiv1 > table.display1 > tbody > tr td a").css('color','#000');
    $('.slidingDiv1 > table.display1 > tbody > tr td#ch input[type="checkbox"]:checked').each(function() {
		var highid=$(this).closest('tr').attr('id');
	   	$(".slidingDiv1 > table.display1 > tbody > tr#"+highid+"").css('background-color','#29abe1');
	   	$(".slidingDiv1 > table.display1 > tbody > tr#"+highid+" a").css('color','#000');
    });
}

function fnBulkOkay(){

	var count = $(".slidingDiv1 > #gridtableID > tbody > tr > td#ch > input[type='checkbox']:checked").length;
	if(count<1){
		showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code="pleaseselectatleastoneusertosharereport"/>", "error", '');			
	   return false;
	}
	var queryString='';
	var loadcatalogueId=document.getElementById('loadcatalogueId').value;
	var reportId=document.getElementById('reportId').value;
	var queryType=$('#tcatalog'+reportId+'').attr('data-querytype');
	var reportQuery=$('#tcatalog'+reportId+'').attr('data-reportquery');
	var reportDesc=$('#tcatalog'+reportId+'').html();
	
	var mydata = $('input[name!=internalStatus]', "form#frm_winpopup").serialize();     
	if(document.getElementById('numberOfRepFields'+reportId+'')){
		var countRepFields=document.getElementById('numberOfRepFields'+reportId+'').value;
	}else{
		var countRepFields="0";
	}
	var reptmpColName =new Array();
	var reptmpreportId =new Array();
	var reptmpCatalogId =new Array();
	var reptmpuserId =new Array();
	var reptmpSortType =new Array();
	var reptmpDisplayFlag =new Array();
	var reptmpGroupBy =new Array();
	var reptmpColDisplayType =new Array();
	var reptmptableId =new Array();
	var reptmpcolId =new Array();
	var reptmpalias =new Array();
	var reptmpvalue1 =new Array();
	var reptmpvalue2 =new Array();
	var reptmpoperator =new Array();
	var reptmpconoperator =new Array();
	var reptmpagfun =new Array();
	var reptmpcolType =new Array();
	var reptmpforType =new Array();
	var reptmpjoinCnd =new Array();
	
	for(var i = 0; i < countRepFields; i++) {
		var Reptmp =new Object();
		reptmpColName[i] = document.getElementById('data-repf-colName'+i+reportId+'').value;
		reptmpreportId[i] = document.getElementById('data-repf-reportId'+i+reportId+'').value;
		reptmpCatalogId[i] = document.getElementById('data-repf-catId'+i+reportId+'').value;
		reptmpuserId[i] = document.getElementById('data-repf-userId'+i+reportId+'').value;
		reptmpSortType[i] = document.getElementById('data-repf-SortType'+i+reportId+'').value;
		reptmpDisplayFlag[i] = document.getElementById('data-repf-DisplayFlag'+i+reportId+'').value;
		reptmpGroupBy[i] = document.getElementById('data-repf-GroupBy'+i+reportId+'').value;
		reptmpColDisplayType[i] = document.getElementById('data-repf-ColDisplayType'+i+reportId+'').value;
		reptmptableId[i] = document.getElementById('data-repf-tableId'+i+reportId+'').value;
		reptmpcolId[i] = document.getElementById('data-repf-colId'+i+reportId+'').value;
		reptmpalias[i] = document.getElementById('data-repf-alias'+i+reportId+'').value;
		reptmpvalue1[i] = document.getElementById('data-repf-value1'+i+reportId+'').value;
		reptmpvalue2[i] = document.getElementById('data-repf-value2'+i+reportId+'').value;
		reptmpoperator[i] = document.getElementById('data-repf-operator'+i+reportId+'').value;
		reptmpconoperator[i] = document.getElementById('data-repf-conoperator'+i+reportId+'').value;
		reptmpagfun[i] = document.getElementById('data-repf-agfun'+i+reportId+'').value;
		reptmpcolType[i] = document.getElementById('data-repf-colType'+i+reportId+'').value;
		reptmpforType[i] = document.getElementById('data-repf-forType'+i+reportId+'').value;
		reptmpjoinCnd[i] = document.getElementById('data-repf-joinCnd'+i+reportId+'').value;
	}
	var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
	queryString=queryString+'&countRepFields='+countRepFields;
	queryString=queryString+'&queryType='+queryType;
	queryString=queryString+'&queryString='+escape(reportQuery);
	queryString=queryString+'&reportDescription='+reportDesc;
	queryString=queryString+'&catalogueId='+loadcatalogueId;
	queryString=queryString+'&userId='+userId;
	queryString=queryString+'&reportId='+reportId;
	queryString=queryString+'&'+mydata;
	queryString=queryString+'&csrfPreventionSalt='+saltToken;

	if(ajx_req1){
	  	ajx_req1.abort();
   	}
    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU"); ajx_req1 = $.ajax({
        type: "POST",
        headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		url: 'sharecatalog.html?'+queryString,
        data:{reptmpcolType:reptmpcolType,reptmpforType:reptmpforType,reptmpjoinCnd:reptmpjoinCnd,reptmpColName:reptmpColName,reptmpreportId:reptmpreportId,reptmpCatalogId:reptmpCatalogId,reptmpuserId:reptmpuserId,reptmpSortType:reptmpSortType,reptmpDisplayFlag:reptmpDisplayFlag,reptmpGroupBy:reptmpGroupBy,reptmpColDisplayType:reptmpColDisplayType,reptmptableId:reptmptableId,reptmpcolId:reptmpcolId,reptmpalias:reptmpalias,reptmpvalue1:reptmpvalue1,reptmpvalue2:reptmpvalue2,reptmpoperator:reptmpoperator,reptmpconoperator:reptmpconoperator,reptmpagfun:reptmpagfun},
        success: function (data) {
            var el = document.createElement( 'div' );
            el.innerHTML = data.trim();
            var out1 = $(el).find('#shareSuccessResult').html();
            var out2 = $(el).find('#shareErrorResult').html();
                   if(stringHasValue(out2)){
               			showAlert("<message:message code='error' javaScriptEscape='true' />", out2, "error", '');			
                   }else if(stringHasValue(out1)){
                    $.msgBox({
                       title:"Success",
                       content:out1
                   });
                   } 
        },
        error: function (xhr, status) {
	 		$('#lightcontentreview').html('<p style="padding:5px;color:red;">Network Error</p>');
        },
        complete: function (xhr, status) {
        	document.getElementById('dialog').style.display='none';
		    document.getElementById('dialog_overlay').style.display='none';
        }
        });
}
function fnBulkCancel(){
	document.getElementById('lightcontentreview').style.display='none';
	document.getElementById('fadecontentreview').style.display='none';
	$('body > #commonOverlay').remove();
}
function fnEachselectalluser(highid){
	 $(".slidingDiv1 > table.display1 > tbody > tr").removeAttr('style');
	 $(".slidingDiv1 > table.display1 > tbody > tr td a").css('color','#000');

	 $('.slidingDiv1 > table.display1 > tbody > tr td#ch input[type="checkbox"]:checked').each(function() {
			var highid=$(this).closest('tr').attr('id');
		   	$(".slidingDiv1 > table.display1 > tbody > tr#"+highid+"").css('background-color','#29abe1');
		   	$(".slidingDiv1 > table.display1 > tbody > tr#"+highid+" a").css('color','#000');
	 });
}

/*******************Search Userin Popup*****************************/
userId='<%=visionUsersVb.getVisionId()%>';
var ajx_req2;
function searchQueriesInBoth(clearValue){
	
    if(ajx_req2){
    	ajx_req2.abort();
   	}
    var queryString = ''; var appendQuery='';var query1="";
    var userInput=document.getElementById("txtSearch").value;
    if(userInput=="" && clearValue==1){
   		$.msgBox({
   		    title:"Search User",
   		    content:"Please enter the value in SearchBox ",
   		    type:"error",
   		    afterClose: function() { document.getElementById('txtSearch').focus(); }
   		});
   		return;
    }
    if (!isNaN(userInput)) {
    	appendQuery=" VISION_ID LIKE '%"+userInput+"%' AND VISION_ID !="+userId+"";
    }else{
    	appendQuery=" UPPER(USER_NAME) LIKE '%"+userInput+"%' AND VISION_ID !="+userId+"";
    }
    
    if(clearValue==0){
		query1="select VISION_ID, USER_NAME FROM VISION_USERS WHERE VISION_ID !="+userId+" ORDER BY VISION_ID";
	}else{
   	   query1 = "select VISION_ID, USER_NAME FROM VISION_USERS WHERE "+appendQuery+" ORDER BY VISION_ID";
	}
	var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
	//queryString=queryString+'&query='+escape(query1);
	queryString=queryString+'&numberOfCols=2';
	queryString=queryString+'&csrfPreventionSalt='+saltToken;
	fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU"); 
	ajx_req2 = $.ajax({
	type: 'post',
	 headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
       url: 'usercatalog.html',       
       async: true,
       data: {query:query1,queryString:queryString},
       beforeSend: function (){
       	document.getElementById('dialog').style.display='block';
       	document.getElementById('dialog_overlay').style.display='block';
       	$('#dialog').html('<img class="ajax-loader1" src="images/ajax-loader.gif"/>');
       },
       complete: function (output){
       	document.getElementById('dialog').style.display='none';
		    document.getElementById('dialog_overlay').style.display='none';
       	$('body').append('<div id="commonOverlay"></div>');
       	var queryValue=document.getElementById('query').value;
       	var queryValue1=extractText(queryValue,"%");
	 	 $('#txtSearch').val(queryValue1);
       },
       success: function (output){
    		var queryValue=document.getElementById('query').value;
           	var queryValue1=extractText(queryValue,"%");
    	 	 $('#txtSearch').val(queryValue1);
			document.getElementById('dialog1Pop1').style.display='none';
 			document.getElementById('lightcontentreview').style.display='block';
 			document.getElementById('lightcontentreview').style.display='block';		
              if (output != "" && output != "0"){
			 	 $('#lightcontentreview').html(output);
	            }else{
			 	  $('#lightcontentreview').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/></p>');
	            }
        }
       });
	
}

function extractText(str,delimiter){
	  if (str && delimiter){
	    var firstIndex = str.indexOf(delimiter)+1;
	    var lastIndex = str.lastIndexOf(delimiter);
	    str = str.substring(firstIndex,lastIndex);
	  }
	  return str;
	}
</script>

<FORM NAME="frm_winpopup"  id="frm_winpopup" METHOD="POST">
<!-- Pagination Perpose -->
<input type="hidden" name="currentPage" id="txtMagnifierCurrentPage" value="<%=magnifierResultVb.getCurrentPage() %>"/>
<input type="hidden" name="totalRows" value="<%=magnifierResultVb.getTotalRows() %>"/>
<input type="hidden" name="internalStatus" id="txtMagnifierInternalStatus" value="<%=magnifierResultVb.getInternalStatus() %>"/>
<input type="hidden" name="txtRecodCount" id="txtRecodCount" value="<%=intRecCount%>"/>
<input type="hidden" name="query" id="query" value="<%=magnifierResultVb.getQuery()%>"/>
<input type="hidden" name="numberOfCols" value="<%=magnifierResultVb.getNumberOfCols()%>"/>
<input type="hidden" name="makerName" value="<%=magnifierResultVb.getMakerName()%>"/>
<input type="hidden" name="csrfPreventionSalt" id="txtCsrfPreventionSalt" value="<c:out value='${csrfPreventionSalt}'/>"/>

<%
if(strResult.trim().length() > 0){
	if("F".equalsIgnoreCase(strSeverity)){%>
	<div id="shareErrorResult"><%=strResult%></div>
<%}else if("S".equalsIgnoreCase(strSeverity)){%>
	<div id="shareSuccessResult"><%=strResult%></div>
<%}}%>	

<div class="wowwindow-controlbar">
	<div class="close" title="<message:message code="close"/>" style="cursor:pointer;margin-top:5px;margin-bottom:5px;" onClick="lightclosereview();" ></div>
		<span class="wowwindow-title"><%=magnifierResultVb.getMakerName()%></span>
	</div>
	
	<div class="slidingDiv1" style="display: block;">
	
	<div id="searchDiv" style="margin-left :12px;">
		<span class="deleteicon">
		<input class=" x-form-text x-form-field" type="text" autocomplete="off" name="search"  style="width: 275px;text-transform: uppercase;margin-bottom:8px;" id="txtSearch" value="" >
		<span onclick="searchQueriesInBoth(0);input.value = ''; input.focus();">x</span>  </span>
		<!-- <input type="text" name="searchCatalogUser" id="searchCatalogUser" maxlength="100" value="" placeholder="Search User" style="font-size:12px!important;width:50% !important;margin-bottom:8px;" /> -->
		<img src="./images/search.png" onclick="searchQueriesInBoth(1);" class="x-form-text x-form-field"  style="margin: 1px 1px 8px 3px;border:none !important;" id="searchButton" title="search by user"/>
	</div>
	 <table class="display1" id="gridtableID"  style="width:560px;table-layout: fixed; overflow: hidden;">
		<colgroup>
			     <col width="30px">
				 <col width="70px">
	        	 <col width="460px">
   		 </colgroup>
           <thead>
             	<th class="ui-state-default" style="padding:0.4em !important;" nowrap><input class=checkbox type="checkbox" name="chkAll" id="chkAll" onClick="javascript:fnPopSelectall('chkAll')"/></th>
              	<th class="ui-state-default" style="padding:0.4em !important;" nowrap><message:message code="visionId"/></th>
				<th class="ui-state-default" style="padding:0.4em !important;" nowrap><message:message code="userName"/></th>
           </thead>
	        <tbody>
	<% if (intRecCount > 1){
		  for(Ctr=1; Ctr < arrListMain.size(); Ctr++){
	%>
	   <tr id='<%=Ctr %>n' <%if(Ctr%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>>
		    <%MagnifierResultVb tempVobject = (MagnifierResultVb) arrListMain.get(Ctr); %>
		    	<td align="center" id="ch">
					<input onClick="fnEachselectalluser('<%=Ctr %>n')" class="checkbox" type="checkbox" name="chk<%=Ctr%>" id="chk<%=Ctr%>">
				</td>
				<td id="t" nowrap="nowrap">&nbsp;<a href="#" style="text-decoration: none;color:#000;"><%=tempVobject.getColumnOne() %></a></td>
				<td id="t" nowrap="nowrap">&nbsp;<a href="#" style="text-decoration: none;color:#000;"><%=tempVobject.getColumnThree().replace("'","\\'")%></a></td>
				<input type="hidden" name="txtUserId<%=Ctr%>" id="txtUserId<%=Ctr%>" value="<%=tempVobject.getColumnOne() %>"/>
				<input type="hidden" name="txtUserName<%=Ctr%>" id="txtUserName<%=Ctr%>" value="<%=tempVobject.getColumnThree() %>"/>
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
<table border="0" align="center">
  <tr>
    <td style="padding-left: 50px;">
      	<a href="#" style="width: 35px !important;" class="button approve" title="<message:message code="ok" />" onclick="fnBulkOkay()"><message:message code="ok" /></a>
    </td>
    <td style="padding-left: 25px;padding-right: 30px;"> 
       <a href="#" style="width: 35px !important;" class="button reject" title="<message:message code="close" />" onclick="fnBulkCancel();"><message:message code="close" /></a>
    </td>
  </tr>
</table>
<%}%>
</div>
</FORM>
<%
if(strResult.trim().length() > 0){
	if("F".equalsIgnoreCase(strSeverity)){%>
		<script>
			$.msgBox({
				title:"<message:message code='error' javaScriptEscape='true' />",
			    content:"<%=strResult%>",
			    type:"error"
			});
		</script>	
<%}else if("S".equalsIgnoreCase(strSeverity)){%>
		<script>
			$.msgBox({
			    title:"<message:message code='success' javaScriptEscape='true' />",
			    content:"<%=strResult%>"
			});
		</script>
<%}}%>		

<style>
#searchDiv span.deleteicon {
                position: relative;
                display: inline-flex;
                align-items: center;
            }
           #searchDiv span.deleteicon span {
                position: absolute;
                display: block;
                right: 3px;
                width: 15px;
                height: 15px;
                border-radius: 50%;
                color: #fff;
                background-color: #CACACA;
                font: 13px monospace;
                text-align: center;
                line-height: 1em;
                cursor: pointer;
                margin-top:-7px;
            }
           #searchDiv span.deleteicon input {
                padding-right: 18px;
                box-sizing: border-box;
            }
</style>
