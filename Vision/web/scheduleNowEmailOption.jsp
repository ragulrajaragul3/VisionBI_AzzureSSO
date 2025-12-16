<%@page import="com.vision.util.ValidationUtil"%>
<%@page import="com.vision.vb.VcReportGenerationVb"%>
<%@page import="com.vision.util.CommonUtils"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.wb.AccountOfficersWb"%>
<%@page import="com.vision.vb.AccountOfficersVb"%>
<%@page import="com.vision.vb.VisionUsersVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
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
  	String strArrFlag[]    = null;
	String strLastMove     = "NEXT";
	int intDisplaySize     = 20;
	int intPreviousCount   = 0;
	int intNextCount       = 0;
	String actionType = "Clear";
	ExceptionCode exceptionCode = null;
	VcReportGenerationVb vObjMain = new VcReportGenerationVb();
	String[] emailTo = null;
	String[] emailCc = null;
	String[] emailBcc = null;
	if(request.getAttribute("ExceptionCode")!=null){
		exceptionCode = (ExceptionCode)request.getAttribute("ExceptionCode");
		vObjMain = (VcReportGenerationVb)exceptionCode.getRequest();
		emailTo = vObjMain.getEmailTo().split(";");
		emailCc = vObjMain.getEmailCc().split(";");
		emailBcc = vObjMain.getEmailCc().split(";");
		actionType = exceptionCode.getActionType();
	}
	if(request.getAttribute("ExceptionCodeInsert")!=null){
		exceptionCode = (ExceptionCode)request.getAttribute("ExceptionCodeInsert");
		strSeverity = exceptionCode.getErrorSevr();
		strResult = exceptionCode.getErrorMsg();
		actionType = exceptionCode.getActionType();
		vObjMain = (VcReportGenerationVb)exceptionCode.getOtherInfo();
	}
%>
<script>
$( "#lightcontentselect" ).draggable({
   	    containment: "body",
   	    cursor: "move",
   	    handle:".wowwindow-controlbar"
});
function createControls(intVal, profileAdd){
    for(intIndex = 0; intIndex < intVal; intIndex++){
        if(intIndex==0){
        	 addControls(intIndex,false,profileAdd);
        }else{
        	 var cls="row2";
             if(intIndex%2 ==0){
                 cls="row1";
             }
 			$('#gridtableID2 > tbody').append('<tr id="'+intIndex+'" class="'+cls+'"><td align="center">&nbsp;</td></tr>');
        }
    }
}
function addControls(intIndex,enableA,enableAdd,value){
    var strInnerHtml = "";
	var tableObj = document.getElementById("gridtableID2");
	var e1 = document.createElement('tr');
    var td1 = document.createElement('td');
    if(intIndex % 2==0)
		e1.className  = 'row1';
    else
    	e1.className  = 'row2';
    td1.align='center';
    td1.innerHTML= "<input class='x-form-text x-form-field' type='text' name='txtEmailsTo"+ intIndex + "' id='txtEmailsTo"+ intIndex + "' value='"+value+"' style='width:86%;text-align: right' size=80 onBlur='fnChangedRecord("+ intIndex +");'>";
    
    e1.appendChild(td1);
    if(intIndex==0){
		tableObj.getElementsByTagName('tbody')[0].appendChild(e1);
	}else{
		if($('#gridtableID2 > tbody > tr#'+intIndex+'').length > 0){
			$('#gridtableID2 > tbody > tr#'+intIndex+'').html(td1);
		}else{
			tableObj.getElementsByTagName('tbody')[0].appendChild(e1);
	}
 }
}
function fnExtraRecAdder(Obj){
    /* elename = ''; */
	var intidx = 0
	var check = 0;
	var intCount = document.formEmailDetail.emailToCnt.value;
	  intidx = intCount+1;
	  addControls(intidx-1,false,true,"");
	  document.formEmailDetail.emailToCnt.value = intidx ;
	  /* elename = "htxtrecordflag" + (intidx-1);
	  document.getElementById(elename).value = '0'; */
		
	  var config = {
  	      '.chosen-select'           : {},
  	      '.chosen-select-deselect'  : {allow_single_deselect:true},
  	      '.chosen-select-no-single' : {disable_search_threshold:10},
  	      '.chosen-select-no-results': {no_results_text:'Oops, nothing found!'},
  	      '.chosen-select-width'     : {width:"95%"}
  	    }
  	    for (var selector in config) {
  	      $(selector).chosen(config[selector]);
  	    }
	    /* table.fnAdjustColumnSizing(false);
		var t = setTimeout(function () { table.fnAdjustColumnSizing(false);}, 100); */
}
function fnSubmit(strcategoryvalue){
	 showProgressBar();
	 $( ".display1 tr" ).each(function() {
 	    if( ($(this).css("background-color") == "rgb(41, 171, 225)") || ($(this).css("background-color") == "#29abe1")) {
			sessionStorage.setItem("CheckOperation",'Yes');
 	    }
 	 }); 	
	document.getElementById('lightcontent').style.display='block';
	document.getElementById('fadecontent').style.display='block';		
	if(ajx_req1){
	  	ajx_req1.abort();
   	}
    var mydata = $("form#formEmailDetail").serialize();
    var act;
    if (strcategoryvalue == "Bulk Approve")
  		act="builkAccountsOfficersApproval.html";
 	  else
 	   act="builkAccountsOfficersReject.html";
		
		 fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ 
	            type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	            url: act,
	            data: mydata,
	            beforeSend: function (){
           		    showProgressBar();
        	  	},complete: function (){
		          	hideProgressBar();
		        	document.getElementById('lightcontent').style.display='block';
					document.getElementById('fadecontent').style.display='block';		
       	  		},success: function(response, textStatus, xhr) {
	               $('#lightcontent').html(response);
	            },
	            error: function(xhr, textStatus, errorThrown) {
	    	 		$('#lightcontent').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound" javaScriptEscape="true" /></p>');
	            }
	        });
}
function paramMagCloseEmail(){
	$('#lightcontentselect').css('display','none');
	$('#fadecontentselect').css('display','none');
}
function scheduleNow(){
	var queryString='';
	var emailToAreaTxt = $('#txtEmailToArea').val();
	var emailCcAreaTxt = $('#txtEmailCcArea').val();
	var emailBccAreaTxt = $('#txtEmailBccArea').val();
	queryString=queryString+'emailToAreaTxt='+emailToAreaTxt;
	queryString=queryString+'&emailCcAreaTxt='+emailCcAreaTxt;
	queryString=queryString+'&emailBccAreaTxt='+emailBccAreaTxt;
	fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'scheduleNow.html?'+queryString,
	  	type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
 	  	beforeSend: function (){
       		showProgressBar();
    	},complete: function (){
	        hideProgressBar();
	        document.getElementById('lightcontentselect').style.display='none';
		   	document.getElementById('fadecontentselect').style.display='none';
		   	document.getElementById('lightcontentSelection').style.display='none';
		 	document.getElementById('fadecontentSelection').style.display='none';
		 	$('.slidingDivSelection').html('');
		 	$('body > #commonOverlay').remove();
   	    },
	 	success: function(output) {
		 	 if(output!="" && output!="0"){
			 	 $('#lightcontentselect').html(output);
		      }else{
		 		 $('#lightcontentselect').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/></p>');
		      }
 		}
	  });
}
</script>

<FORM NAME="formEmailDetail" METHOD="POST" id="formEmailDetail">
<!-- Pagination Perpose -->

<input type="hidden" name="csrfPreventionSalt" id="txtCsrfPreventionSalt" value="<c:out value='${csrfPreventionSalt}'/>"/>
<input type="hidden" name="recordIndicator" value="<%=vObjMain.getRecordIndicator()%>"/>
<%-- <input type="hidden" name="emailToCnt" id="emailToCnt" value="<%=emailTo.length%>"/> --%>

<div class="wowwindow-controlbar">
	<div class="close" title="<message:message code="clickToClose"/>" style="cursor:pointer;margin-top:5px;" onClick="paramMagCloseEmail();"></div>
	<div class="minimize"  title="<message:message code="clickToMinimize"/>"  style="margin-top:5px;cursor:pointer;" id="show_hide"></div>
	<div class="wowwindow-title">Confirm the Email's below and Click Ok to schedule now</div>
 </div>
	<div class="slidingDivselect" style="display: block;width:669px;">
		 <table class="display1" id="gridtableID" style="width:650px;table-layout: fixed; overflow: hidden;">
		    <tr>
		    	<td id="tdID" style="color:black;width: 15%;" nowrap><message:message code="emailTo"/></td>
		    	<td>
			    	<textarea name="emailToAreaTxt" class="txt" maxlength="2000"  
							style="width: 100%; height: 70px; border: 1px solid #29abe1; font-color: black; overflow: auto; border-width: 1px;"
							id="txtEmailToArea" cols="85" rows="12"> <%=ValidationUtil.isValid(vObjMain.getEmailTo())?vObjMain.getEmailTo():""%></textarea>
			    </td>
		    </tr>
		    <tr>
		    	<td id="tdID" style="color:black;width: 15%;" nowrap><message:message code="emailCC"/></td>
			    <td>
			    	<input type="hidden" id="txtEmailTo" value="<%=ValidationUtil.isValid(vObjMain.getEmailTo())?vObjMain.getEmailTo():""%>" />
			    	<textarea name="emailCcAreaTxt" onblur="fnEmailNew('TO')" class="txt" maxlength="2000"  
							style="width: 100%; height: 70px; border: 1px solid #29abe1; font-color: black; overflow: auto; border-width: 1px;"
							id="txtEmailCcArea" cols="85" rows="12"> <%=ValidationUtil.isValid(vObjMain.getEmailCc())?vObjMain.getEmailCc():""%></textarea>
			    </td>
		    </tr>
		     <tr>
		    	<td id="tdID" style="color:black;width: 15%;" nowrap>Email Bcc</td>
			    <td>
			    	<textarea name="emailBccAreaTxt" class="txt" maxlength="2000"  
							style="width: 100%; height: 70px; border: 1px solid #29abe1; font-color: black; overflow: auto; border-width: 1px;"
							id="txtEmailBccArea" cols="85" rows="12"> <%=ValidationUtil.isValid(vObjMain.getEmailBcc())?vObjMain.getEmailBcc():""%></textarea>
			    </td>
		    </tr>
		  </table>
		  <%--   <thead>
                <tr>
					<th class="headerCol" nowrap>Email To</th>
                </tr>
            </thead>
	       <tbody></tbody>
		</table>
		<script>
			<%if (emailTo.length > 0 ){%>
				document.formEmailDetail.emailToCnt.value = <%=emailTo.length%>
				<%int intidx = 0;
				for(int ctr = 0;ctr < emailTo.length;ctr++){
					String emailToStr = emailTo[ctr];
					%>
						addControls(<%=intidx%>,false,true,"<%=emailToStr%>");
						document.getElementById("txtEmailsTo"+<%=intidx%>).value = "<%=emailToStr%>";			
					<%intidx++;
				}
				intRecCount  = emailTo.length;
				if(intRecCount < 10){
					for(intRecCount=intRecCount+1;intRecCount<10;intRecCount++){
					%>
					$('#gridtableID2 > tbody').append('<tr id="<%=intRecCount-1%>" <%if(intRecCount%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>><td align="center">&nbsp;</td></tr>');
				<%}}
			}else {%>
				createControls(10, addProfile);
			<%}%>
		</script>
		<div width="100%" id="divMakerVerifier">
			<div id="addRowGrid">
				<a href="#" title="Add Row" onclick="javascript:fnExtraRecAdder(this);" class="msgButton" style="text-decoration:none;margin:0px !important;border-radius:0px !important;"><message:message code="addRow"/></a>
			</div>
		</div> --%>
	</div>
	<div id="scheduleNowButton">
		<table id="btnTableEx" border="0" align="center" style="width: 40%; margin-left: 35%;margin-left:25%;">
			<tr>
				<td style="width: 20%"></td>
				<td width="70" id="tdRejectrec">
					<div align="center" id="imgClose">
						<a style="width: 65px;" href="#" class="button approve"
							title="Schedule Now"
							onclick="scheduleNow()">Ok</a>
					</div>
				</td>
				<td style="width: 20%"></td>
				<td width="70" id="tdRejectrec">
					<div align="center" id="imgClose">
						<a style="width: 65px;" href="#" class="button reject"
							title="<message:message code="close" />"
							onclick="paramMagCloseEmail()"><message:message code="close" /></a>
					</div>
				</td>
			</tr>
		</table>
	</div>
</FORM>
<style>
	.headerCol{
		background: linear-gradient(rgba(99, 158, 189, 1), #004E78) repeat scroll 0% 0% transparent;
		filter: progid:DXImageTransform.Microsoft.Gradient(startColorstr='#006599', endColorstr='#004e78');
		background-repeat: repeat-x !important;
		padding:0.4em;
	}
</style>
<% if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length() > 0){
	if("F".equalsIgnoreCase(strSeverity)){%>
		<script>
			showAlert("<message:message code='error' javaScriptEscape='true' />", "<%=strResult%>", "error", '');			
		</script>	
<%}else if("S".equalsIgnoreCase(strSeverity)){%>
		<script>
			showAlert("<message:message code='success' javaScriptEscape='true' />", "<%=strResult%>", "success", '');
		</script>
<%}}%>
<script>
</script>
