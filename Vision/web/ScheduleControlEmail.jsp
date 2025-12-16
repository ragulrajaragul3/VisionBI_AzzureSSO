<%@page import="com.vision.vb.VisionUsersNewVb"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
 <%@page import="com.vision.util.Constants"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.vb.MagnifierResultVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@include file="StringUtils.jsp"%>
<%@taglib uri="http://www.springframework.org/tags" prefix="message"%>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<%	/* JSP Variables Initialisation */
	String strResult       = "";	
	String strSeverity = "";
	int intRecCount        = 0; 
	String actionType = "Clear"; 
  	int Ctr =0;
  	int pageSize = 20;
  	HttpSession httpses = request.getSession();
	String strVerifierName    = "";
	ExceptionCode exceptionCode = null;
	VisionUsersNewVb vObjMagTab   = null;
	int queryPopupLength = -1;
	ArrayList arrListMain  = null;
	int intDisplaySize     = 20;
	String popUpSelectedDesc="";
	VisionUsersNewVb magnifierResultVb = new VisionUsersNewVb(); 
	if(request.getAttribute("ExceptionCode")!=null){
		exceptionCode = (ExceptionCode)request.getAttribute("ExceptionCode");
		magnifierResultVb = (VisionUsersNewVb)exceptionCode.getOtherInfo();
		arrListMain = (ArrayList)exceptionCode.getResponse();
		if(arrListMain != null)
			intRecCount = arrListMain.size();
		popUpSelectedDesc=(String)exceptionCode.getRequest();
		actionType = exceptionCode.getActionType();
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
	}
%>
<Script>
var popUpSelectedDesc="<%=popUpSelectedDesc%>";
var actionType = '<%=actionType%>';
var emailType ="";
$('#selectedSearch').keyup(function(){
	searchTable($(this).val());
});

function searchTable(inputVal){
	var table = $('tbody#test');
	table.find('tr').each(function(index, row)
	{
		var allCells = $(row).find('td');
		if(allCells.length> 0)
		{
			var found = false;
			allCells.each(function(index, td)
			{
				var regExp = new RegExp(inputVal, 'i');
				if(regExp.test($(td).text()))
				{
					found = true;
					return false;
				}
			});
			if(found == true)$(row).show();else $(row).hide();
		}
	});
}

$('#existingSearch').keyup(function(){
	searchTableExisting($(this).val());
});
 
function searchTableExisting(inputVal){
	var table = $('tbody#confirmtest');
	table.find('tr').each(function(index, row)
	{
		var allCells = $(row).find('td');
		if(allCells.length> 0)
		{
			var found = false;
			allCells.each(function(index, td)
			{
				var regExp = new RegExp(inputVal, 'i');
				if(regExp.test($(td).text()))
				{
					found = true;
					return false;
				}
			});
			if(found == true)$(row).show();else $(row).hide();
		}
	});
}	

$( "#lightcontentvalidreview" ).draggable({
   	    containment: "body",
   	    cursor: "move",
   	    handle:".wowwindow-controlbar"
});
function paramMagClose(){
	$('#lightcontentSelection > #commonOverlay').remove();
	document.getElementById('lightcontentselect').style.display='none';
	document.getElementById('fadecontentselect').style.display='none';
}
function fnSelect(obj){
	var dataname=$('tbody#confirmtest > tr#'+obj).attr('data-name');
	if(dataname == "selected"){
		$('tbody#confirmtest > tr#'+obj).removeAttr('style');
		$('tbody#confirmtest > tr#'+obj).attr('data-name','');
	}else{
		$('#'+obj).attr('style','background-color:#29abe1 !important');
		$('tbody#confirmtest > tr#'+obj).attr('data-name','selected');
	}
}
function fnRemoveSelect(obj){
	var dataname=$('tbody#test > tr#'+obj).attr('data-name');
	if(dataname == "removeselected"){
		$('tbody#test > tr#'+obj).removeAttr('style');
		$('tbody#test > tr#'+obj).attr('data-name','');
	}else{
		$('tbody#test > tr#'+obj).css('background-color','#29abe1');
		$('tbody#test > tr#'+obj).attr('data-name','removeselected');
	}
}
function fnConfirmSelected(){
  var excludeMenuProgramList = new Array();
  $('tbody#test > tr').each(function(){
	  excludeMenuProgramList.push($(this).find('td').html());
 });
  	
  $('.display1 > tbody > tr').each(function() {
	var dataname=$(this).attr('data-name');
	var id=$(this).attr('id');
	var exists=$(this).find('td').html();
	  var tmpCheck = excludeMenuProgramList.indexOf(exists);
		if(tmpCheck == '-1'){
			if(dataname == "selected"){
				$('#test').append("<tr style='height: 21px;'>"+$(this).html()+"</tr>");
				$('#test').find('tr').removeAttr('onClick');
				$('#test').find('tr').attr('data-name','');
			}
		}
 });
  
  $('tbody#test > tr').each(function(i) {
	  $(this).attr('id','remove'+i);
	  $(this).attr('onClick',"fnRemoveSelect('remove"+i+"')");
  });
  
  $( "tbody#test > tr:odd" ).attr( "class", "odd");
  $( "tbody#test > tr:even" ).attr( "class", "even");
  
   $('.display1 > tbody > tr').each(function() {
		var dataname=$(this).attr('data-name');
		if(dataname == "selected"){
			$(this).attr('data-name','');
			$(this).removeAttr('style');
		}
	 });	
}
function fnDeleteSelected(obj){
	$('tbody#test > tr').each(function() {
		if($(this).attr('data-name')=="removeselected"){
			$(this).remove();
		}
	 });
}
function modifyStatus(status){
	var emailIdList = "";
	var emailIdOrg = "";
	var emailType = $('#lstEmailType').val();
	$('tbody#test > tr').each(function(){
		emailIdOrg= emailIdOrg+";"+$(this).find('td:eq(0) > a').attr("title");
	});
	document.getElementById('lightcontentselect').style.display='block';
	document.getElementById('fadecontentselect').style.display='block';
	if(ajx_req1){
	  	ajx_req1.abort();
   	}
	var queryString='';
	queryString=queryString+'emailIdList='+emailIdOrg;
	queryString=queryString+'&emailStatus='+status;
	queryString=queryString+'&emailType='+emailType;
	 fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ 
          type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
          url: "scheduleControlEmailUpdate.html?",
          data: queryString,
          beforeSend: function (){
        		showProgressBar();
     	  	},complete: function (){
         		hideProgressBar();
       			document.getElementById('lightcontentselect').style.display='none';
				document.getElementById('fadecontentselect').style.display='none';		
    	  	},success: function(response, textStatus, xhr) {
             $('#lightcontentselect').html(response);
          },
          error: function(xhr, textStatus, errorThrown) {
  	 		$('#lightcontentselect').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound" javaScriptEscape="true" /></p>');
          }
		});
}
function fnControlEmail(status){
	var statusStr ="";
	if(status == 0)
		statusStr = "Enable"
	if(status == 1)
		statusStr = "Disable"
	if(status == 9)
		statusStr = "Delete"
	
	var contentStr ="Do you want set the "+statusStr+" the Schedule for the Email Id(s) ?"; 
	$.msgBox({
	    title:"<message:message code='confirm' javaScriptEscape='true' />",
	    content:contentStr,
	    type: "confirm",
	    buttons: [{ value: "<message:message code='yes' javaScriptEscape='true' />" }, { value: "<message:message code='no' javaScriptEscape='true' />" }],
	    success: function (result) {
	        if (result == "<message:message code='yes' javaScriptEscape='true' />") {
	        	modifyStatus(status);
	        }else{
	        }
	    }
	});
}
function fnChangeCol(obj){
	$(obj).css('background-color','#29abe1');
}
$( "#lightcontentselect" ).draggable({
	    containment: "body",
	    cursor: "move",
	    handle:".wowwindow-controlbar"
});
$('#externalMails').bind('keypress', function (event) {
	var regex = new RegExp("^[a-zA-Z0-9\b\;@.\_\-]+$");
    var key = String.fromCharCode(!event.charCode ? event.which : event.charCode);
    if (!regex.test(key)) {
       event.preventDefault();
       $.msgBox({
			title:"<message:message code='error' javaScriptEscape='true' />",
		    content:"<message:message code='pleaseEnterValidE-MailId(s)' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { 
		   	   //document.getElementById('txtemailTo').focus(); 
		   	   }
		});
    } 
});
function externalIdAdd(){
	if(!stringHasValue($('#externalMails').val())){
		showAlert("<message:message code='emailID' javaScriptEscape='true' />", "<message:message code='pleaseEnterValueForEmailId' javaScriptEscape='true' />", "error", 'externalMails');
		return false;
	}
	var extMailList = new Array();
	var extEmails = $('#externalMails').val();
	$('tbody#test > tr').each(function(){
		extMailList.push($(this).find('td a').html());
	});
	if(extMailList.indexOf(extEmails) == "-1"){
		var extMailList = new Array();
		extMailList = extEmails.split("\n");
		var rowCnt = $('tbody#test > tr').length;
		$.each( extMailList, function( key, value ) {
			$('#test').append("<tr data-name='' id='remove"+rowCnt+"' class='row1'><td style='text-align:left;' id='t'><a id='aID' style='cursor:default !important;font-size:10px;' title='"+value+"' href='#'>"+value+"</a></td></tr>");
			$("#remove"+rowCnt).attr("onclick","fnRemoveSelect('remove"+rowCnt+"')");
			rowCnt = rowCnt+1;
		});
		$('#externalMails').val("");
	}else{
		showAlert("<message:message code='emailID' javaScriptEscape='true' />", "Mail Id is already added", "error", 'externalMails');
		return false;
	}
}
</Script>
<FORM NAME="frm_magpopup" METHOD="POST" id="frm_magpopup" >
	<input type="hidden" id="txtEmailType" name="emailType" value="" autocomplete="off">
	<input type="hidden" name="dynIndex" id="dynIndex" value=""/>
	<input type="hidden" name="csrfPreventionSalt" id="txtCsrfPreventionSalt" value="<c:out value='${csrfPreventionSalt}'/>"/>
	<div class="wowwindow-controlbar">
		<div class="close" title="<message:message code="clickToClose"/>"  onClick="paramMagClose();" style="cursor: pointer; margin-top: 5px;"></div>
		<div class="wowwindow-title"> RS Schedule E-Mail </div>
	</div>
	<div class="slidingDivselect" style="width: 900px !important;display: block;padding-top:0px !important;border:none !important;padding-bottom:0px !important;">
		<div id="Column" style="width: 45%;">
			<label style="margin-top:5px;margin-bottom:5px; margin-left: 2%;">Search : <input style="width:250px;margin-top:5px;margin-bottom:5px;" type="text" id="existingSearch" class=" x-form-text x-form-field" ></input></label>
			 <table class="display1" id="gridtableID" style=" border:1px solid #DFE8F6 !important;margin-left:0px !important;margin-right:10px !important;">
		   	    	<thead>
						<tr>
							<%-- <th class="headerCol" nowrap><message:message code="visionId" /></th> --%>
							<th class="headerCol" nowrap><message:message code="userMailId" /></th>
						</tr>
					</thead>
					<tbody id="confirmtest">
				    <%if (intRecCount > 1) {
				    	for (Ctr = 0; Ctr < arrListMain.size(); Ctr++){
						vObjMagTab = (VisionUsersNewVb) arrListMain.get(Ctr);
					%>
				     	<tr id='dynamic<%=Ctr%>' <%if(Ctr%2 ==0){%> class="evenRow" <%}else{%> class="oddRow"<%}%> data-name="" onClick="fnSelect('dynamic<%=Ctr%>');">
							<%-- <td id="t" style="color:#000;" class="balchk<%=Ctr%>"><%=vObjMagTab.getVisionId()%></td> --%>
							<td id="t" style="text-align: left;"><a id="aID" style="cursor:default !important;font-size:10px;" title="<%=vObjMagTab.getUserEmailId()%>" href="#"><%=((vObjMagTab.getUserEmailId().length()>80)?vObjMagTab.getUserEmailId().substring(0, 80)+"..":vObjMagTab.getUserEmailId())%></a>
						</tr>
							
				<%}%>
				    <%}else{%>
				   <tr style="height: 22px !important">
							<td colspan=2 align=center style="color: red; text-align: center;"><message:message code="sorryNoRecordsFound" /></td>
					</tr>
				<%}%>
				</tbody>
			</table>
		</div> 
		<div id="Column" style="padding-right: 10px !important;padding-left: 5px !important;width: 4%;">
			<img src="images/col_right.png"  onClick="fnConfirmSelected()"  style="top: 45%;position: absolute;"/>
			<img src="images/col_left.png" onClick="fnDeleteSelected()" style="top: 60%;position: absolute;"/>
		</div>
		<div id="Column" style="width: 44%;">
				<label style="margin-top:5px;margin-bottom:5px; margin-left: 2%;">Email IDs : <input style="width:200px;margin-top:5px;margin-bottom:5px;" type="text" id="externalMails" class=" x-form-text x-form-field" ></input>
				</label>
				<img src="images/add_btn_icon.png" id="imgCountry" class="magimg" onclick="externalIdAdd()" />
			 <table class="display1" id="gridtableID" style="border:1px solid #DFE8F6 !important;margin-left:0px !important;margin-right:0px !important;">
	   	     	<thead>
					<tr>
						<th class="headerCol" nowrap><message:message code="userMailId" /></th>
					</tr>
				</thead>
				<tbody id="test">
				</tbody>
			</table>
		</div>
</div>
<div style="background-color:#DFE8F6 !important;">
	<table border="0" align="center" style="width:40%;">
		  <tr>
		    <td id="tdApproverec" width="70">
		      <div align="center" id="imgApproverec1" >
		      	<a href="#" style="width: 40px !important;" class="button approve" title="Enable" onclick="fnControlEmail(0)">Enable</a>
		      </div>
		    </td>
		    <td id="tdApproverec" width="70">
		      <div align="center" id="imgApproverec1" >
		      	<a href="#" style="width: 40px !important;" class="button reject" title="Disable" onclick="fnControlEmail(1)">Disable</a>
		      </div>
		    </td>
		    <td id="tdApproverec" width="70">
		      <div align="center" id="imgApproverec1" >
		      	<a href="#" style="width: 40px !important;" class="button delete" title="Delete" onclick="fnControlEmail(9)">Delete</a>
		      </div>
		    </td>
		  </tr>
	</table>
</div>
 <%if("Modify".equalsIgnoreCase(actionType)){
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
<%}}}%>
</FORM>
<style>
.headerCol{
	background: linear-gradient(rgba(99, 158, 189, 1), #004E78) repeat scroll 0% 0% transparent;
	filter: progid:DXImageTransform.Microsoft.Gradient(startColorstr='#006599', endColorstr='#004e78');
	background-repeat: repeat-x !important;
	padding:0.4em;
}
.oddRow{
  background-color:white;  
  background-position: bottom;
  background-repeat:repeat-x;color: #000000; 
  font-family:Arial;
  font-size: 12px !important; 
  height: 22px;
}
.evenRow{
  background-color:#e3f1f8;  
  background-position: bottom;
  background-repeat:repeat-x;color: #000000; 
  font-family:Arial;
  font-size: 12px !important; 
  height: 22px;
}
#Column{
   display: table-cell;
}
#lightcontentreview{
	border-top:0px !important;
	top:-5% !important; 
}
#Column > div{
	border:1px solid #DFE8F6 !important;
}
#Column > div#gridtableID_wrapper{
	margin-top:0px !important;
}
#Column > div:last{
	background:repeating-linear-gradient(#DFE8F6,#DFE8F6 22px,white 22px,white 44px);
}
#Column label{
	font-size:11px;
	font-weight:bold;
	color:blue;
}
#lightcontentselect{
	width:65% !important;
}
</style>