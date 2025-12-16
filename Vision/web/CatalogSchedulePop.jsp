<%@page import="com.vision.util.ValidationUtil"%>
<%@page import="com.crystaldecisions.sdk.occa.report.definition.IObjectFormat"%>
<%@page import="com.vision.util.CommonUtils"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<%@taglib uri="http://www.springframework.org/tags" prefix="message"%>
<%@page import="com.vision.vb.VisionUsersVb"%>
<%@page import="com.vision.vb.ScheduleReportVb"%>
<%@page import="com.vision.vb.ReportsWriterVb"%>
<%@include file="MagnifierFunction.jsp"%>
<script type="text/javascript" src="js/StringUtils.js"></script>
 
<% VisionUsersVb visionUsersVb = null;
	if(session.getAttribute("userDetails")!=null)
		visionUsersVb = (VisionUsersVb)session.getAttribute("userDetails");
  	String actionType = "Clear";
  	List<Object[]> prompArryLst = new ArrayList<Object[]>();
	Object[] hashVariable = null;
	Object[] hashDisplayVar = null;
	Object[] hashValue = null;
	ExceptionCode exceptionCode = null;
	ScheduleReportVb scheduleReportVb = null;
	ArrayList<ScheduleReportVb> rsSequenceList = null;
	String strResult = "";
  	String strSeverity = "S";
  	int burstCnt =0;
  	int rsCount = 0; 
  	HttpSession httpses = request.getSession();
	if(request.getAttribute("ScheduleReportException")!=null){
		exceptionCode = (ExceptionCode)request.getAttribute("ScheduleReportException");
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
		scheduleReportVb = (ScheduleReportVb)exceptionCode.getOtherInfo();
		actionType = exceptionCode.getActionType();
		if(ValidationUtil.isValid(exceptionCode.getRequest())){
			rsSequenceList = (ArrayList)exceptionCode.getRequest();
		}
	}
	if (request.getAttribute("SelfBIPromptScript") != null) {
		prompArryLst = (ArrayList) request.getAttribute("SelfBIPromptScript");
		if (prompArryLst != null && prompArryLst.size() > 0) {
			hashVariable = prompArryLst.get(0);
			hashDisplayVar = prompArryLst.get(1);
			hashValue = prompArryLst.get(2);
		}
	}
	if(httpses.getAttribute("ScheduleReportBurstFlagException")!=null){
		List list = (ArrayList) httpses.getAttribute("ScheduleReportBurstFlagException");
		if (list != null && list.size()>0){
			burstCnt=(Integer)list.get(0);
			rsCount=(Integer)list.get(1);
	  }
	}
	
 // for emaiTO 
    String ScheduleType ="";
 	String EmailToVar = "";
	String EmailCcVar = ""; 
	String EndDateVar = "";
	String  scallingFactorVal = "";
	String catlogQuery = ""; 
 // for emaiTO
if(!ValidationUtil.isValid(scheduleReportVb.getScheduleType())){
	ScheduleType =	"";
}else{ 
	ScheduleType =	scheduleReportVb.getScheduleType();
}
 if(scheduleReportVb.getScheduleEndDate() == "" || scheduleReportVb.getScheduleEndDate() == null)
 {	
	 EndDateVar = "";
 }else{
	 EndDateVar = scheduleReportVb.getScheduleEndDate();  
 }
 if(scheduleReportVb.getEmailCc() == "" || scheduleReportVb.getEmailCc() == null)
 {	
	 EmailCcVar = "";
 }else{
	 EmailCcVar = scheduleReportVb.getEmailCc();  
 }
 
 if(ValidationUtil.isValid(scheduleReportVb.getCatalogQuery())){
	 catlogQuery = scheduleReportVb.getCatalogQuery();
 }
 System.out.println(catlogQuery);
 if(ValidationUtil.isValid(scheduleReportVb.getEmailTo())){
	 EmailToVar = scheduleReportVb.getEmailTo();
 }else{
	 EmailToVar = visionUsersVb.getUserEmailId();
}
 if(scheduleReportVb.getScallingFactor() != "" || scheduleReportVb.getScallingFactor() != null)
 {	
	scallingFactorVal = scheduleReportVb.getScallingFactor();
 } 
%>
<script>
	$('#txtemailTo').val('<%=EmailToVar%>');
	$('#txtReportDescription').val('<%=scheduleReportVb.getReportDescription().trim()%>');
	$('#txtScheduleType').val('<%=ScheduleType%>');
	$('#txtscheduleMethod').val('<%=scheduleReportVb.getScheduleMethod()%>');
	$('#txtscheduleMethod').trigger("liszt:updated");
	
</script>

<style type="text/css">
.promptPopupWindow{
	width:80%;
}
.width50Percnt{
	width:50% !important;
}
.width100Percnt{
	width:100% !important;
}
.left25Percnt{
	left:25% !important;
}

#rept_bottom_left{
	width:52%;
	background-color:#fff;
	height:390px;
	float:left;
}
#rept_bottom_right{
	width:47%;
	height:390px;
	background-color:#fff;
	float:right;
}
input[type="radio"] {
	display: contents !important;
}

/****************/
</style>
<script>
var dbStatus = '<%=scheduleReportVb.getDbStatus()%>';
screenVerificationReqd = '<%=scheduleReportVb.isVerificationRequired()%>';
actionType = '<%=actionType%>';
actionSeverity = 'S';
recordMaker = '<%=scheduleReportVb.getMaker()%>';
recordIndicator = '<%=scheduleReportVb.getRecordIndicator()%>';
actionSeverity = '<%=strSeverity%>';
var email= '<%=visionUsersVb.getUserEmailId()%>';
var userId='<%=visionUsersVb.getVisionId()%>';
var scheduleTyp= '<%=scheduleReportVb.getScheduleType()%>';
var formatTyp= '<%=scheduleReportVb.getFormatType()%>';
var varEmptyReportFlag= '<%=scheduleReportVb.getBlankReportFlag()%>';
var ScheduleSts= '<%=scheduleReportVb.getScheduleStatus()%>';
var scallingFactorVal= '<%=scallingFactorVal%>';
var scheduleOption ='<%=scheduleReportVb.getScheduleOption()%>';
var sequence ='<%=scheduleReportVb.getScheduleSequenceNo()%>';
var ScheduleStartDate= '<%=scheduleReportVb.getScheduleStartDate()%>';  
ScheduleStartDate = ScheduleStartDate.substring(0,16); 
document.getElementById('txtscheduleStartDate').value = ScheduleStartDate;

var ScheduleEndDate= '<%=EndDateVar%>';  
 ScheduleEndDate = ScheduleEndDate.substring(0,16);
 document.getElementById('txtendDate').value = ScheduleEndDate;

var EmailCcVar= '<%=EmailCcVar%>'; 
	EmailCcVar=EmailCcVar.replace(/\s/g, ''); 
$('#txtemailCC').append(EmailCcVar); 

var catlogQuery= "<%=catlogQuery.replaceAll("\n", " ")%>";
catlogQuery=catlogQuery.replace(/\s/g, ' ');
$('#txtScheduleQuery').append(catlogQuery);
var reportCount = "<%=rsCount%>";
$(document).ready(function() {
		
	defaultDate(); // For default Date display

	$('input[readonly]#txtscheduleStartDate ').css('background','none');
	$('input[readonly]#txtendDate ').css('background','none'); 
	if((reportCount>0 && sequence!="-1")){
		$('input:radio[name=Burst]:nth(1)').attr('checked',true);
	}else{
		$('input:radio[name=Burst]:nth(0)').attr('checked',true);
		$('input:radio[name=Burst]:nth(1)').attr('disabled', true);
		$(".firstTbody tr:eq(1)").attr('class','SeqPopReport');
		
		}

	if(ScheduleSts=="D"){
		$('input#txtScheduleStatus').prop('checked', false);
	}else{
		$('input#txtScheduleStatus').prop('checked', true);
	} 
	if(scheduleTyp=="H"){
		$('#txtScheduleType option[value="H"]').prop('selected', true);
		$('#txtScheduleType').trigger("liszt:updated");
	}else if(scheduleTyp=="D"){
		$('#txtScheduleType option[value="D"]').prop('selected', true);
		$('#txtScheduleType').trigger("liszt:updated");
	}else if(scheduleTyp=="W"){
		$('#txtScheduleType option[value="W"]').prop('selected', true);
		$('#txtScheduleType').trigger("liszt:updated");
	}else if(scheduleTyp=="M"){
		$('#txtScheduleType option[value="M"]').prop('selected', true);
		$('#txtScheduleType').trigger("liszt:updated");
	}else if(scheduleTyp=="A"){
		$('#txtScheduleType option[value="A"]').prop('selected', true);
		$('#txtScheduleType').trigger("liszt:updated");
	}

    var frmType=document.getElementById('hiddenGetReportType').value;
    $('#lblCSV').css('display','inline-block');
    $('#lblExcel').css('display','inline-block');
    $('#lblPDF').css('display','none');
    var formatTypArrayList = formatTyp.split('-');
    for(i = 0; i < formatTypArrayList.length; i++){
    	   if(formatTypArrayList[i]=="C"){
    		    $('#chkCSV').prop('checked', true);
    		}else if(formatTypArrayList[i]=="E"){
    			$('#chkExcel').prop('checked', true);
    		}else if(formatTypArrayList[i]=="P"){
    			$('#chkPDF').prop('checked', true);
    		}
    }
    document.getElementById('txtformatType').value = formatTyp;
 	document.getElementById('txtformatType').value = formatTyp;
	if(scheduleOption =="E"){
		$('#lstScheduleOption').val("E");
		$('#lstScheduleOption').trigger("liszt:updated");
		$('#txtemailTo').prop('disabled', false);
		$('#txtemailCC').prop('disabled', false);
	 }
    setTimeout(function(){
    	formatTypArrayList=[];
    	 formatTyp ="";
    },300);

	// for date
	$('#txtendDate').datepick({
	dateFormat:"dd-mm-yyyy",
	 onSelect: function( dateText, instance ) {
		var str = document.getElementById("testValidateEndDate").value;
		var res = str.substring(2,4);
		var r=str.charAt(2) ;
		if(str .length >=2 && r!=":"){
			var res1 = str.substring(0, 2);
			document.getElementById("testValidateEndDate").value=res1 +":" +res;
		}else{
			document.getElementById("testValidateEndDate").value=str;
		}
		if(str.length<4){
			document.getElementById("testValidateEndDate").value="00:00";
		}
		sessionStorage.setItem("testValidateEndDate","");
		sessionStorage.setItem("testValidateEndDate",document.getElementById("testValidateEndDate").value);		
		var timRegX = /^(\d{1,2}):(\d{2})?$/;
		var t=document.getElementById("testValidateEndDate").value;		
		var timArr = t.match(timRegX);
		if (timArr == null) {
			$.msgBox({
				title:"Error",
				content:"Time is not in a valid format.",
				type:"Error",
				afterClose: function() {
					var dat = document.getElementById('txtendDate').value;
					document.getElementById('txtendDate').value=dat.substring(0,10)+" "+"00:00";
					sessionStorage.setItem("testValidateEndDate","00:00");
				 }			
			});	
		}
		hour = timArr[1];
		minute = timArr[2];

		if (hour < 0  || hour > 23) {
			$.msgBox({
				title:"Error",
				content:"Hour must be between 1 and 12. (or 0 and 23 for military time)",
				type:"Error",
				afterClose: function() {
					var dat=document.getElementById('txtendDate').value;
					document.getElementById('txtendDate').value=dat.substring(0,10)+" "+"00:00";
					sessionStorage.setItem("testValidateEndDate","00:00");
			   }
			});	
		}
		if (minute<0 || minute > 59) {
			$.msgBox({
				title:"Error",
				content:"Minute must be between 0 and 59.",
				type:"Error",
				afterClose: function() {
					var dat=document.getElementById('txtendDate').value;
					document.getElementById('txtendDate').value=dat.substring(0,10)+" "+"00:00";    			       
					sessionStorage.setItem("testValidateEndDate","00:00");
				}
			});		
		}	
	},
	onClose: function (dateText, inst) {		
		var date=document.getElementById('txtendDate').value;
				 document.getElementById('txtendDate').value="";
				 document.getElementById('txtendDate').value =date.substring(0,10)+" "+sessionStorage.getItem("testValidateEndDate");
		}
	});
	sessionStorage.setItem("testValidateEndDate","");
	// for date END

	// for date
	
	$('#txtscheduleStartDate').datepick({
	dateFormat:"dd-mm-yyyy",
	 onSelect: function( dateText, instance ) {
		var str = document.getElementById("timeValidate").value;
		var res = str.substring(2,4);
		var r=str.charAt(2) ;
		if(str .length >=2 && r!=":"){
			var res1 = str.substring(0, 2);
			document.getElementById("timeValidate").value=res1 +":" +res;
		}else{
			document.getElementById("timeValidate").value=str;
		}
		if(str.length<4){
			document.getElementById("timeValidate").value="00:00";
		}
		sessionStorage.setItem("timeValidate","");
		sessionStorage.setItem("timeValidate",document.getElementById("timeValidate").value);		
		var timRegX = /^(\d{1,2}):(\d{2})?$/;
		var t=document.getElementById("timeValidate").value;		
		var timArr = t.match(timRegX);
		if (timArr == null) {
			$.msgBox({
				title:"Error",
				content:"Time is not in a valid format.",
				type:"Error",
				afterClose: function() {
					var dat=document.getElementById('txtscheduleStartDate').value;
					document.getElementById('txtscheduleStartDate').value=dat.substring(0,10)+" "+"00:00";
					sessionStorage.setItem("timeValidate","00:00");
				 }			
			});	
		}
		hour = timArr[1];
		minute = timArr[2];

		if (hour < 0  || hour > 23) {
			$.msgBox({
				title:"Error",
				content:"Hour must be between 1 and 12. (or 0 and 23 for military time)",
				type:"Error",
				afterClose: function() {
					var dat=document.getElementById('txtscheduleStartDate').value;
					document.getElementById('txtscheduleStartDate').value=dat.substring(0,10)+" "+"00:00";
					sessionStorage.setItem("timeValidate","00:00");
			   }
			});	
		}
		if (minute<0 || minute > 59) {
			$.msgBox({
				title:"Error",
				content:"Minute must be between 0 and 59.",
				type:"Error",
				afterClose: function() {
					var dat=document.getElementById('txtscheduleStartDate').value;
					document.getElementById('txtscheduleStartDate').value=dat.substring(0,10)+" "+"00:00";    			       
					sessionStorage.setItem("timeValidate","00:00");
				}
			});		
		}	
	},
	onClose: function (dateText, inst) {
		
		var date=document.getElementById('txtscheduleStartDate').value;
				document.getElementById('txtscheduleStartDate').value="";
				document.getElementById('txtscheduleStartDate').value =date.substring(0,10)+" "+sessionStorage.getItem("timeValidate");
		}
  });
sessionStorage.setItem("timeValidate","");
	// for date END
	
}); // End Ready
var ChkList = '';
var commaval = '';
var i;
function fnFormatTypeClick(obj){
	ChkList ='';
	commaval = '';
     if ($('#tableID > tbody > tr > td.clsFormatTypeTD input[type="checkbox"]:checked').length > 0) {
    	 $('#tableID > tbody > tr > td.clsFormatTypeTD input[type="checkbox"]:checked').each(function (i, selected) {
             ChkList = ChkList + commaval + ($(this).val());
             commaval = '-';
         });
         
       	
    	 document.getElementById('txtformatType').value = ChkList; 
     }
}
function blockTimeNonNumbers(obj, e, allowColon){
	var key;
	var isCtrl = false;
	var keychar;
	var reg;
	if(window.event) {
		key = e.keyCode;
		isCtrl = window.event.ctrlKey
	}
	else if(e.which) {
		key = e.which;
		isCtrl = e.ctrlKey;
	}
	if (isNaN(key)) return true;
	keychar = String.fromCharCode(key);
	// check for backspace or delete, or if Ctrl was pressed
	if (key == 8 ){
		return true;
	}
	reg = /\d/;
	var isFirstN = allowColon ? keychar == ':' && obj.value.indexOf(':') == -1 : false;
	
	return isFirstN || reg.test(keychar);
}
function testValidate(){
	var val=sessionStorage.getItem("timeValidate");
	if ( $('#timeval').length){
		$('#timeval').remove();
	}
	var defaultSetval = document.getElementById('txtscheduleStartDate').value;
	if(defaultSetval.length >=16){
		defaultSetval = defaultSetval.slice(-5);
	}else{
		defaultSetval = "00:00";
		}
		 	
	$('<div id="timeval" style="float: right; padding: 5px;">Time(HH:MM) <input type="text" maxlength="5" style="width:50px" onkeyup="return blockTimeNonNumbers(this, event, true);check(this);" onkeypress="return blockTimeNonNumbers(this, event, true);" onblur="check(this);" id="timeValidate" value="'+defaultSetval+'"></div>').insertBefore( $( ".datepick-ctrl" ) );
}

function testValidateEndDate(){
	var val=sessionStorage.getItem("testValidateEndDate");
	if ( $('#timevalEndDate').length){
		$('#timevalEndDate').remove();
	}
	$('<div id="timevalEndDate" style="float: right; padding: 5px;">Time(HH:MM) <input type="text" maxlength="5" style="width:50px" onkeyup="return blockTimeNonNumbers(this, event, true);checkEndDate(this);" onkeypress="return blockTimeNonNumbers(this, event, true);" onblur="checkEndDate(this);" id="testValidateEndDate"  value="00:00"></div>').insertBefore( $( ".datepick-ctrl" ) );
}

function checkEndDate(e){
	var str = e.value;
	var res = str.substring(2,4);
	var r=str.charAt(2) ;
	if(str .length >=2 && r!=":"){
		var res1 = str.substring(0, 2);
		sessionStorage.setItem("testValidateEndDate",res1 +":" +res);
	}else{
		sessionStorage.setItem("testValidateEndDate",str);
	}
	if(str.length<4){
		sessionStorage.setItem("testValidateEndDate","00:00");
	}
	var timRegX = /^(\d{1,2}):(\d{2})?$/;
	var t=sessionStorage.getItem("testValidateEndDate");
		var timArr = t.match(timRegX);
		if (timArr == null) {
			$.msgBox({
				title:"Error",
				content:"Time is not in a valid format.",
				type:"Error",
				afterClose: function() {
					var dat=document.getElementById('txtendDate').value;
					document.getElementById('txtendDate').value=dat.substring(0,10)+" "+"00:00";
					sessionStorage.setItem("testValidateEndDate","00:00");					
				 }
			
			});
			return false;	
		}
	hour = timArr[1];
	minute = timArr[2];
	if (hour < 0  || hour > 23) {
		$.msgBox({
			title:"Error",
			content:"Hour must be between 1 and 12. (or 0 and 23 for military time)",
			type:"Error",
			afterClose: function() {
				var dat=document.getElementById('txtendDate').value;
				document.getElementById('txtendDate').value=dat.substring(0,10)+" "+"00:00";
				sessionStorage.setItem("testValidateEndDate","00:00");
		   }
		});	
		return false;
	}
	if (minute<0 || minute > 59) {
		$.msgBox({
			title:"Error",
			content:"Minute must be between 0 and 59.",
			type:"Error",
			afterClose: function() {
				var dat=document.getElementById('txtendDate').value;
				document.getElementById('txtendDate').value=dat.substring(0,10)+" "+"00:00";    			       
				sessionStorage.setItem("testValidateEndDate","00:00");
			}
		});	
		return false;
	}	

	var date=document.getElementById('txtendDate').value;
			 document.getElementById('txtendDate').value="";
			 document.getElementById('txtendDate').value =date.substring(0,10)+" "+sessionStorage.getItem("testValidateEndDate");

} // checkEndDate(e)


function check(e){
	var str = e.value;
	var res = str.substring(2,4);
	var r=str.charAt(2) ;
	if(str .length >=2 && r!=":"){
		var res1 = str.substring(0, 2);
		sessionStorage.setItem("timeValidate",res1 +":" +res);
	}else{
		sessionStorage.setItem("timeValidate",str);
	}
	if(str.length<4){
		sessionStorage.setItem("timeValidate","00:00");
	}
	var timRegX = /^(\d{1,2}):(\d{2})?$/;
	var t=sessionStorage.getItem("timeValidate");
		var timArr = t.match(timRegX);
		if (timArr == null) {
			$.msgBox({
				title:"Error",
				content:"Time is not in a valid format.",
				type:"Error",
				afterClose: function() {
					var dat=document.getElementById('txtscheduleStartDate').value;
					document.getElementById('txtscheduleStartDate').value=dat.substring(0,10)+" "+"00:00";
					sessionStorage.setItem("timeValidate","00:00");
				 }
			
			});
			return false;	
		}
	hour = timArr[1];
	minute = timArr[2];
	if (hour < 0  || hour > 23) {
		$.msgBox({
			title:"Error",
			content:"Hour must be between 1 and 12. (or 0 and 23 for military time)",
			type:"Error",
			afterClose: function() {
				var dat=document.getElementById('txtscheduleStartDate').value;
				document.getElementById('txtscheduleStartDate').value=dat.substring(0,10)+" "+"00:00";
				sessionStorage.setItem("timeValidate","00:00");
		   }
		});	
		return false;
	}
	if (minute<0 || minute > 59) {
		$.msgBox({
			title:"Error",
			content:"Minute must be between 0 and 59.",
			type:"Error",
			afterClose: function() {
				var dat=document.getElementById('txtscheduleStartDate').value;
				document.getElementById('txtscheduleStartDate').value=dat.substring(0,10)+" "+"00:00";    			       
				sessionStorage.setItem("timeValidate","00:00");
			}
		});	
		return false;
	}	

	var date=document.getElementById('txtscheduleStartDate').value;
			 document.getElementById('txtscheduleStartDate').value="";
			 document.getElementById('txtscheduleStartDate').value =date.substring(0,10)+" "+sessionStorage.getItem("timeValidate");
			
} // check(e)

function defaultDate(){
	  var now     = new Date(); 
	  var year    = now.getFullYear();
	  var month   = now.getMonth()+1; 
	  var day     = now.getDate();
	  var hour    = now.getHours();
	  var minute  = now.getMinutes();
	  var second  = now.getSeconds(); 
	  if(month.toString().length == 1) {
	      var month = '0'+month;
	  }
	  if(day.toString().length == 1) {
	      var day = '0'+day;
	  }   
	  if(hour.toString().length == 1) {
	      var hour = '0'+hour;
	  }
	  if(minute.toString().length == 1) {
	      var minute = '0'+minute;
	  }
	  if(second.toString().length == 1) {
	      var second = '0'+second;
	  }   
	  //var dateTime = day+'-'+month+'-'+year+' '+hour+':'+minute+':'+second;
	  var dateTime = day+'-'+month+'-'+year+' '+hour+':'+minute;

	  if(document.getElementById('txtscheduleStartDate').value == "" || document.getElementById('txtscheduleStartDate').value == null ) {
		  document.getElementById('txtscheduleStartDate').value = dateTime ;
	  } 
	   return dateTime;
}

$(function () {
	  //$('#txtscheduleStartDate').datepick();
 $("#txtendDate").prop('disabled',true);
//shh	
      $("#txtemailTo").blur(function(){
    if($('#lstScheduleOption').val()!="F"){	  
      var sEmail = $('#txtemailTo').val();
	         if(document.getElementById('txtemailTo').value == "" ){
						$.msgBox({
							title:"<message:message code='error' javaScriptEscape='true' />",
						    content:"<message:message code='alertPleaseEnterValuefor' javaScriptEscape='true' /> <message:message code='emailTo' javaScriptEscape='true' />",
						    type:"error",
						    afterClose: function() {  
						   	   //document.getElementById('txtemailTo').focus(); 
						   	   }
						});
						return false;
			 }else if (!validateEmail(sEmail)) {
		            $.msgBox({
						title:"<message:message code='error' javaScriptEscape='true' />",
					    content:"<message:message code='pleaseEnterValidE-MailId(s)' javaScriptEscape='true' />",
					    type:"error",
					    afterClose: function() { 
					   	   //document.getElementById('txtemailTo').focus(); 
					   	   }
					});
					 return false;           
		        }
    		}
		   return true; 
		}); 
				 
	 function validateEmail(sEmail) {
		    var filter = /^([\w-\.]+)@((\[[0-9]{1,3}\.[0-9]{1,3}\.[0-9]{1,3}\.)|(([\w-]+\.)+))([a-zA-Z]{2,4}|[0-9]{1,3})(\]?)$/;
		    if (filter.test(sEmail)) {
		        return true;
		    }
		    else {
		        return false;
		    }
		} 
		
		$('#txtemailTo').bind('keypress', function (event) {
		    var regex = new RegExp("^[a-zA-Z0-9\b\@.\_]+$");
		    var key = String.fromCharCode(!event.charCode ? event.which : event.charCode);
		    if (!regex.test(key)) {
		       event.preventDefault();
		       return false;
		    } 
		});			
		$('#txtemailCC').bind('keypress', function (event) {
		    var regex = new RegExp("^[a-zA-Z0-9\b\;@.\_\-]+$");
		    var key = String.fromCharCode(!event.charCode ? event.which : event.charCode);
		    if (!regex.test(key)) {
		       event.preventDefault();
		       return false;
		    }
		});	

if(document.getElementById('txtendDate').value != ""){
    $("#txtendDate").css("background","none");
    $("#txtendDate").prop('disabled',false); 
    document.getElementById("noEndDateRadio").checked = false;
    document.getElementById("EndDateRadio").checked = true; 
}else{
    $("#txtendDate").css("background","#eee");  
    $("#txtendDate").prop('disabled',true); 
    document.getElementById("noEndDateRadio").checked = true;
    document.getElementById("EndDateRadio").checked = false;	
} 

$('#divSatrtdateHid').append(document.getElementById('txtscheduleStartDate').value);
$('#divStrLessDateCompare').append(document.getElementById('txtscheduleStartDate').value);

if(document.getElementById('txtendDate').value != ""){
$('#divEnddateHid').append(document.getElementById('txtendDate').value);
}
//----------------		
});  // document.ready

var txtstrDate = document.getElementById('txtscheduleStartDate').value;
var txtstrDatehid = $('#divSatrtdateHid').text();

$("#txtscheduleStartDate").click(function(){	
	if(txtstrDate == txtstrDatehid){
		document.getElementById('txtsStartDatehid').value = "1";
	 }	 
	if(txtstrDate.substring(0, 10) == txtstrDatehid.substring(0, 10)){
		document.getElementById('txtsStartDatehid').value = "1";
	 }             
}); 
 
var txtEndDate = document.getElementById('txtendDate').value;
var txtEndDatehid = $('#divEnddateHid').text();

$("#txtendDate").click(function(){
	if(document.getElementById('txtendDate').value != ""){
			if(txtEndDate == txtEndDatehid){
				document.getElementById('txtsEndDatehid').value = "1";
			 }	 
			if(txtEndDate.substring(0, 10) == txtEndDatehid.substring(0, 10)){
				document.getElementById('txtsEndDatehid').value = "1";
			 } 		 
		}             
});  
 
//----------------

 $("#noEndDateRadio").click(function(){
        $("#txtendDate").prop('disabled',true); 
        $("#txtendDate").css("background","#eee");        
        document.getElementById('txtendDate').value = "";      
        document.getElementById('txtsEndDatehid').value = "";
        $('#divEnddateHid').text("");           
   });
 $("#EndDateRadio").click(function(){
        $("#txtendDate").prop('disabled',false);
        $("#txtendDate").css("background","none");
        //$('#txtendDate').datepick();
        	// for date
	$('#txtendDate').datepick({
	dateFormat:"dd-mm-yyyy",
	 onSelect: function( dateText, instance ) {
		var str = document.getElementById("testValidateEndDate").value;
		var res = str.substring(2,4);
		var r=str.charAt(2) ;
		if(str .length >=2 && r!=":"){
			var res1 = str.substring(0, 2);
			document.getElementById("testValidateEndDate").value=res1 +":" +res;
		}else{
			document.getElementById("testValidateEndDate").value=str;
		}
		if(str.length<4){
			document.getElementById("testValidateEndDate").value="00:00";
		}
		sessionStorage.setItem("testValidateEndDate","");
		sessionStorage.setItem("testValidateEndDate",document.getElementById("testValidateEndDate").value);		
		var timRegX = /^(\d{1,2}):(\d{2})?$/;
		var t=document.getElementById("testValidateEndDate").value;		
		var timArr = t.match(timRegX);
		if (timArr == null) {
			$.msgBox({
				title:"Error",
				content:"Time is not in a valid format.",
				type:"Error",
				afterClose: function() {
					var dat=document.getElementById('txtendDate').value;
					document.getElementById('txtendDate').value=dat.substring(0,10)+" "+"00:00";
					sessionStorage.setItem("testValidateEndDate","00:00");
				 }			
			});	
		}
		hour = timArr[1];
		minute = timArr[2];

		if (hour < 0  || hour > 23) {
			$.msgBox({
				title:"Error",
				content:"Hour must be between 1 and 12. (or 0 and 23 for military time)",
				type:"Error",
				afterClose: function() {
					var dat=document.getElementById('txtendDate').value;
					document.getElementById('txtendDate').value=dat.substring(0,10)+" "+"00:00";
					sessionStorage.setItem("testValidateEndDate","00:00");
			   }
			});	
		}
		if (minute<0 || minute > 59) {
			$.msgBox({
				title:"Error",
				content:"Minute must be between 0 and 59.",
				type:"Error",
				afterClose: function() {
					var dat=document.getElementById('txtendDate').value;
					document.getElementById('txtendDate').value=dat.substring(0,10)+" "+"00:00";    			       
					sessionStorage.setItem("testValidateEndDate","00:00");
				}
			});		
		}	
	},
	onClose: function (dateText, inst) {		
		var date=document.getElementById('txtendDate').value;
				 document.getElementById('txtendDate').value="";
				 document.getElementById('txtendDate').value =date.substring(0,10)+" "+sessionStorage.getItem("testValidateEndDate");
		}
	});
	sessionStorage.setItem("testValidateEndDate","");
	// for date END        
   });
 
//---------------

function GetIEVersion() {
	  var sAgent = window.navigator.userAgent;
	  var Idx = sAgent.indexOf("MSIE");
	  // If IE, return version number.
	  if (Idx > 0) 
	    return parseInt(sAgent.substring(Idx+ 5, sAgent.indexOf(".", Idx)));
	  // If IE 11 then look for Updated user agent string.
	  else if (!!navigator.userAgent.match(/Trident\/7\./)) 
	    return 11;
	  else
	    return 0; //It is not IE
  }
  
function nextClickHandler() {
	if(!fnValidate()){	 
		return;		
	} 
		        var NewRecord = document.getElementById('htxtnewflag').value;	
		        var scheduleStartDate = '';
				var scheduleEndDate = '';	
				var formatType = '';
				var emailTo = '';
				var emailCc ='';
				var scheduleType ='';
				var scheduleStatus ='';
				var burstFlag ='';
				var blankReportFlag = '';
				var ScheduleSequence ='';
				var newFlag='';
				var ftpVarName ='';
				var ScheduleOption='';
				if(document.getElementById('txtscheduleStartDate')){
					scheduleStartDate=document.getElementById('txtscheduleStartDate').value;
				}
				if(document.getElementById('txtendDate')){
					scheduleEndDate=document.getElementById('txtendDate').value;
				}
				if(document.getElementById('txtSequenceNo')){
					ScheduleSequence=document.getElementById('txtSequenceNo').value;
				}
				if(document.getElementById('txtformatType')){
					formatType=document.getElementById('txtformatType').value;
				}
				if(document.getElementById('txtemailTo')){
					emailTo=document.getElementById('txtemailTo').value;
				}
				if(document.getElementById('txtemailCC')){
					emailCc=document.getElementById('txtemailCC').value;
				}
				if(document.getElementById('txtScheduleType')){
					scheduleType=document.getElementById('txtScheduleType').value;
				}
				if($('#txtScheduleStatus').prop('checked')==true){
					scheduleStatus="E";
				}else{
					scheduleStatus="D";
				}
				var scheduleMethod= "";
				if(document.getElementById('txtscheduleMethod')){
					scheduleMethod=document.getElementById('txtscheduleMethod').value;
				}
				if($('#radioNewBurst').attr('checked')){
					newFlag="Y";
				}else{
					newFlag="";
				}
				if(document.getElementById('lstScheduleOption')){
					ScheduleOption=document.getElementById('lstScheduleOption').value;
				}
				var scheduleQuery = "";
				if(document.getElementById('txtScheduleQuery')){
					scheduleQuery=document.getElementById('txtScheduleQuery').value;
				}
				var reportDes = '';
				if(document.getElementById('txtReportDescription')){
					reportDes=document.getElementById('txtReportDescription').value;
				}
				var reportId = document.getElementById('txtReportId').value;
				var catalogId = document.getElementById('txtCatalogId').value;
				var queryString='';
				queryString=queryString+'scheduleStartDate='+scheduleStartDate;
				queryString=queryString+'&scheduleEndDate='+scheduleEndDate;
				queryString=queryString+'&formatType='+formatType;
				queryString=queryString+'&reportDescription='+reportDes;
				queryString=queryString+'&reportId='+reportId;
				queryString=queryString+'&emailTo='+emailTo;
				queryString=queryString+'&emailCc='+emailCc;
				queryString=queryString+'&scheduleType='+scheduleType;
				queryString=queryString+'&scheduleStatus='+scheduleStatus; 
				queryString=queryString+'&newFlag='+newFlag;
				queryString=queryString+'&scheduleSequenceNo='+ScheduleSequence; 
				queryString=queryString+'&scheduleMethod='+scheduleMethod;
				queryString=queryString+'&userId='+userId;
				queryString=queryString+'&catalogId='+catalogId;
				queryString=queryString+'&scallingFactor=1'; 
		        queryString = queryString+'&newRecord='+ NewRecord;
		        queryString = queryString+'&scheduleOption='+ ScheduleOption;
		        queryString=queryString+'&catalogQuery='+escape(scheduleQuery);
		        if(ajx_req1){
		    	  	ajx_req1.abort();
		       	}
		        fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU"); ajx_req1 =$.ajax({
				     	url: "CatalogSchduleReportSuccessPopup.html?",
		                type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		                async: false,
		                cache: false,
		                data: queryString,
					    beforeSend: function (){
					     		showProgressBar();							     			
				    	 },complete: function (){
				      			 hideProgressBar();
				          		   //scaling factor show/hide
						            lightScheduleClose(); // close old popup	  
						            $.msgBox({
									    title:"<message:message code='success' javaScriptEscape='true'/>",
									    content:"<message:message code='report-Scheduled-Successful' javaScriptEscape='true'/>",
									    afterClose: function() { 
									    	 if($('div#commonOverlay').length > 0){
													$('div#commonOverlay').css('display','none');
							            			 }					
							       			    if($('#fadecontentSelection').length > 0){
							           				$('#fadecontentSelection').css('display','none');
							            		 }
									   	   }
									  });    // report-Scheduled-Successful
								  
	
				     },success: function (output){ 				     	 
		                    if (output != "" && output != "0")
		                    {	 
		                    	$('#popupDivs').append("<div id='rept_popup' class='x-hidden'></div>");
		                        $('#rept_popup').html(output);
		                    }else{
		                    	$('#popupDivs').append("<div id='rept_popup' class='x-hidden'></div>");
		                        $('#rept_popup').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound" javaScriptEscape="true" /></p>');
		                    }
					}
				 });  
}
  
function EmailccValid(){
 if($('#lstScheduleOption').val() !="F"){
          if(document.getElementById('txtemailCC').value != "" || document.getElementById('txtemailCC').value != null )
              {
        	  var sEmail1 = $('#txtemailCC').val();
          	  var checkEmailCC = sEmail1.replace(/^[\;]+|[\;]+$/g, ""); 
    	        var seperator = ';';
    	      	var result = checkEmailCC.split(seperator);  	      	   	      	     	
    	          for (var i = 0; i < result.length; i++) {  	        	  	            	            
    	  	          if (result[i] != '') {	  	  	  	  		
  	  	  	  	   $('#hiddenEmailcc').append(result[i]+";");     	  	  	  	  	  	          
    	            	   if(!validateEmailCC(result[i])){ 	   	  	        	
    	            	        $.msgBox({ 
    	  	            	         title:"<message:message code='error' javaScriptEscape='true' />",
  								 content:"<message:message code='pleaseEnterValidE-MailId(s)' javaScriptEscape='true' />",
    	           					 type:"error", 
    	           					 afterClose:   function() { 
    	  	           					  document.getElementById('txtemailCC').value = "";
    	  	           					  $('#hiddenEmailcc').text("");
    	  	           				  	  document.getElementById('txtemailCC').focus(); 
    	  	           				  }
    	           				 });
    	            	    return false;
    	            	  } 	            	
    	         document.getElementById('txtemailCC').value = $('#hiddenEmailcc').text().replace(/^[\;]+|[\;]+$/g, "");      	        	  	             	  	            	  
    	              }
    	         }
    	        $('#hiddenEmailcc').text("");      
           }
 		} 
		   return true; 
 }  
function disableKeyFields(v){}
$(".burst").change(function () {
	if ($("#radioNewBurst").attr("checked")) {
		$("#radioNewBurst").val("Y");
		$(".firstTbody tr:eq(1)").attr('class','SeqPopReport');
		$(".msgEmailId").css('display','inline-block'); 
		$("#txtemailTo").css('display','inline-block');
		document.getElementById('txtSequenceNo').value ="-1";
		$('#txtSequenceNo').chosen().trigger("liszt:updated");
		 if (document.getElementById('chkburstOption').checked == true && $("#radioNewBurst").val() =="Y" ){
		      $("#txtemailTo").attr("disabled",true);
		 }else{
			 $("#txtemailTo").attr("disabled",false);
			 }
	}else {
	        	$("#radioNewBurst").val("N");
	    		$(".firstTbody tr:eq(1)").removeAttr('class');
	    		document.getElementById('txtSequenceNo').value ="-1";
	    		$('#txtSequenceNo').chosen().trigger("liszt:updated");
	    		 if (document.getElementById('chkburstOption').checked ==false ){
	    		      $("#txtemailTo").attr("disabled",false);
	    		 }
	        }
});
function fnSequenceListQuery(txtSequenceNo){
	if ($('#txtSequenceNo').val() == -1) { 
		$('input:radio[name=Burst]:nth(0)').attr('checked',true);
		$(".firstTbody tr:eq(1)").attr('class','SeqPopReport');
		return false;
	}
    if(ajx_req1){
	  	ajx_req1.abort();
   	}
   	var queryString = ''; 
	//queryString = $("#frmScheduleReport").serialize();
	var ScheduleSequence ='';
	if(document.getElementById(txtSequenceNo)){
		ScheduleSequence=document.getElementById(txtSequenceNo).value;
	}
	var reportId = document.getElementById('txtReportId').value;
	var catalogId = document.getElementById('txtCatalogId').value;
	queryString=queryString+'&reportId='+reportId;
	queryString=queryString+'&catalogId='+catalogId;
	queryString=queryString+'&scheduleSequenceNo='+ScheduleSequence; 
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'CatEmailSchedulePopup.html?'+queryString,
		 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	          beforeSend: function (){
           		    showProgressBar();
        	  },complete: function (){
		          	hideProgressBar();
		        	document.getElementById('lightcontentSelection').style.display='block';
					document.getElementById('fadecontentSelection').style.display='block';
					$('#chkCSV').prop('checked', false);
	    		    $('#chkExcel').prop('checked', false);
	    		    $('#chkPDF').prop('checked', false);
					var formatTypArrayList = formatTyp.split('-');	 
				    for(i = 0; i < formatTypArrayList.length; i++){
				    	   if(formatTypArrayList[i]=="C"){
				    		   $('#chkCSV').prop('checked', true);
				    		}else if(formatTypArrayList[i]=="E"){
				    			$('#chkExcel').prop('checked', true);
				    		}else if(formatTypArrayList[i]=="P"){
				    			$('#chkPDF').prop('checked', true);
				    		}
				    }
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
       	  	  },success: function(output) {
			 	 if(output!=""){
				 	$('#lightcontentSelection').html(output);
				 	sessionStorage.setItem("popup",output);
			      }else{
			 		$('#lightcontentSelection').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound" javaScriptEscape="true" /></p>');
			      }
	 			}
		  });
}

function fnValidate(){
	var sEmail = $('#txtemailTo').val();
	var StrtDate =  document.getElementById('txtscheduleStartDate').value;
	var EndDate =  document.getElementById('txtendDate').value;

	var forLabel = $('input:radio:checked').attr("id");
		 if($("label[for='" + forLabel + "']").text() =='Old'){
			if($('#txtSequenceNo').val() == -1){
		    $.msgBox({
			    title:"<message:message code='error' javaScriptEscape='true'/>",
			    content:"<message:message code='pleaseSelectValueForSequnceNumber' javaScriptEscape='true' />",
			    type:"error",
			    afterClose: function() { 
			    	$('#txtSequenceNo').chosen().trigger("liszt:activate");
		            document.getElementById('txtSequenceNo'+ intidx).focus(); 
			   	   }
			   });
			  return false;
			  }
		    } 
		 	if(!stringHasValue(document.getElementById('txtReportDescription').value)){
				$.msgBox({
				    title:"<message:message code='description' javaScriptEscape='true' />",
				    content:"Please enter value for Report Description",
				    type:"error",
				    afterClose: function() {document.getElementById('txtReportDescription').focus();}
				});
				return false;
			}
			if(document.getElementById('txtScheduleType').value == "-1" ){
					$.msgBox({
						title:"<message:message code='error' javaScriptEscape='true' />",
				    	content:"<message:message code='pleaseSelectValueForScheduleType' javaScriptEscape='true' />",
					    type:"error",
					    afterClose: function() { 
					 	   $('#txtScheduleType').chosen().trigger("liszt:activate");
					   	   document.getElementById('txtScheduleType').focus(); }
					});
					return false;
			}else if($('#EndDateRadio').is(':checked')) {
					if(document.getElementById('txtendDate').value == "" ){
							$.msgBox({
								title:"<message:message code='error' javaScriptEscape='true' />",
							    content:"<message:message code='pleaseEnterValueForScheduleEndDate' javaScriptEscape='true' />",
							    type:"error",
							    afterClose: function() {  
							   	   document.getElementById('txtendDate').focus(); }
							});
							return false;
						}
					if(document.getElementById('txtendDate').value != "" ){
						var t1 = StrtDate.substr(11,5);
						var t2 = EndDate.substr(11,5); 
						var Sdd,Smm,Syy,Edd,Emm,Eyy;
						Syy= StrtDate.substr(6,4);
						Smm= StrtDate.substr(3,2);
						Sdd= StrtDate.substr(0,2);
						Eyy= EndDate.substr(6,4);
						Emm= EndDate.substr(3,2);
						Edd= EndDate.substr(0,2);
						if(Syy > Eyy){
							showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='endDateshouldbegreaterthanStartDate' javaScriptEscape='true' />", "error", 'txtendDate');
							return false;
						}else if(Syy == Eyy && Smm > Emm){
							showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='endDateshouldbegreaterthanStartDate' javaScriptEscape='true' />", "error", 'txtendDate');
							return false;
						}else if(Smm > Emm && Sdd > Edd){
							showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='endDateshouldbegreaterthanStartDate' javaScriptEscape='true' />", "error", 'txtendDate');
							return false;
						}else if(Smm == Emm && Sdd > Edd){
							showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='endDateshouldbegreaterthanStartDate' javaScriptEscape='true' />", "error", 'txtendDate');
							return false;
						}else if(Syy == Eyy && Smm == Emm && Sdd == Edd && t1 > t2){
							showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='endDateshouldbegreaterthanStartDate' javaScriptEscape='true' />", "error", 'txtendDate');
							return false;
						}else if(Syy == Eyy && Smm == Emm && Sdd == Edd && t1 == t2){
							showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='endDateshouldbegreaterthanStartDate' javaScriptEscape='true' />", "error", 'txtendDate');
							return false;
						}
					 }
				 }
			if(document.getElementById('txtscheduleMethod').value == "-1"){
				$.msgBox({
				    title:"<message:message code='scheduleMethod' javaScriptEscape='true' />",
				    content:"<message:message code='alertPleaseEnterValueFor' javaScriptEscape='true' /> <message:message code='scheduleMethod' javaScriptEscape='true' />",
				    type:"error",
				    afterClose: function() {document.getElementById('txtscheduleMethod').focus();}
				});
				return false;
			}			
			 if ($('#tableID > tbody > tr > td.clsFormatTypeTD input[type="checkbox"]:checked').length <= 0) {
					$.msgBox({
						title:"<message:message code='error' javaScriptEscape='true' />",
					     content:"<message:message code='pleaseSelectValueForFormatType' javaScriptEscape='true' />",
					    type:"error",
					    afterClose: function() { 
					 	   //$('#txtformatType').chosen().trigger("liszt:activate");
					   	   //document.getElementById('txtformatType').focus();
					   	    }
					});
					return false;
				}else if(document.getElementById('txtemailTo').value == "" && $('#lstScheduleOption').val()!="F" ){
							$.msgBox({
								title:"<message:message code='error' javaScriptEscape='true' />",
							    content:"<message:message code='pleaseEnterValueForEmailId' javaScriptEscape='true' />",
							    type:"error",
							    afterClose: function() {  
							   	   document.getElementById('txtemailTo').focus(); }
							});
							return false;
				 }else if (!validateEmail(sEmail) && $('#lstScheduleOption').val()!="F") {
		            $.msgBox({
						title:"<message:message code='error' javaScriptEscape='true' />",
					    content:"<message:message code='pleaseEnterValidE-MailId(s)' javaScriptEscape='true' />",
					    type:"error",
					    afterClose: function() { 
					   	   document.getElementById('txtemailTo').focus(); }
					});
					 return false;           
		        }
		    if(document.getElementById('txtemailCC').value != "" && $('#lstScheduleOption').val()!="F"){
		        	var sEmail1 = $('#txtemailCC').val();
		        	var checkEmailCC = sEmail1.replace(/^[\;]+|[\;]+$/g, ""); 
		  	        var seperator = ';';
		  	      	var result = checkEmailCC.split(seperator);  	      	   	      	     	
		  	          for (var i = 0; i < result.length; i++) {  	        	  	            	            
		  	  	          if (result[i] != '') {	  	  	  	  		
			  	  	  	   $('#hiddenEmailcc').append(result[i]+";");     	  	  	  	  	  	          
		  	            	   if(!validateEmailCC(result[i])){ 	   	  	        	
		  	            	        $.msgBox({ 
		  	  	            	         title:"<message:message code='error' javaScriptEscape='true' />",
										 content:"<message:message code='pleaseEnterValidE-MailId(s)' javaScriptEscape='true' />",
		  	           					 type:"error", 
		  	           					 afterClose:   function() { 
		  	  	           					  document.getElementById('txtemailCC').value = "";
		  	  	           					  $('#hiddenEmailcc').text("");
		  	  	           				  	  document.getElementById('txtemailCC').focus(); 
		  	  	           				  }
		  	           				 });
		  	            	    return false;
		  	            	  } 	            	
		  	         document.getElementById('txtemailCC').value = $('#hiddenEmailcc').text().replace(/^[\;]+|[\;]+$/g, "");      	        	  	             	  	            	  
		  	              }
		  	         }
		  	        $('#hiddenEmailcc').text("");    	                      	        				 
				 }
		 
		var txtstrDateVal = document.getElementById('txtscheduleStartDate').value;
		var txtstrDatehidval = $('#divStrLessDateCompare').text(); 
		
		if(document.getElementById('htxtnewflag')){
			newRecord=document.getElementById('htxtnewflag').value;
			if(newRecord == "true"){
				if(txtstrDateVal != txtstrDatehidval){
					if(txtstrDateVal < txtstrDatehidval){
						  $.msgBox({ 
				     	         title:"<message:message code='error' javaScriptEscape='true' />",
								 content:"<message:message code='pleaseentervalidStartDate' javaScriptEscape='true' />",
									 type:"error", 
									 afterClose:   function() { 
				    				  	  document.getElementById('txtscheduleStartDate').focus(); 
				    				  }
								 });
					    return false;
					 }
				 }
		
			} //End if
		}
 
	return true;
}  // End fnValidate

function validateEmail(sEmail) {
    var filter = /^([\w-\.]+)@((\[[0-9]{1,3}\.[0-9]{1,3}\.[0-9]{1,3}\.)|(([\w-]+\.)+))([a-zA-Z]{2,4}|[0-9]{1,3})(\]?)$/;
    if (filter.test(sEmail)) {
        return true;
    }
    else {
        return false;
    }
}
function validateEmailCC(field) {
	    var regex = /^[a-zA-Z0-9._-]+@[a-zA-Z0-9.-]+\.[a-zA-Z]{2,5}$/;
	    return (regex.test(field)) ? true : false;
}
</script>
 
 
<div class="wowwindow-controlbar">
	<div class="close" style="cursor:pointer;margin-top:5px;" onClick="lightScheduleClose();"></div>	
	<div class="wowwindow-title">E-Mail Schedule </div>
</div>
<div class="slidingDivSelection" style="display: block; background-color: #fff; height: auto; width: 100%; border:none !important;padding-bottom:0px !important;">

<form name="frmScheduleReport" method="POST" id="frmScheduleReport">
 <div style="margin:0px 5px 10px 5px; width:96.5%; margin:0px auto; border:1px solid #ccc; padding:5px 5px 5px 5px;">
 	 <input type="hidden" id="hiddVisonUserId" name="hiddVisonUserId" value=""  autocomplete="off">
 	 <input type="hidden" id="txtformatType" name="hiddtxtformatType" value=""  autocomplete="off">
 	 <input type="hidden" id="hiddtxtpromptValue1" name="hiddtxtpromptValue1" value=""  autocomplete="off">
 	 <input type="hidden" id="hiddtxtpromptValue1Desc" name="hiddtxtpromptValue1Desc" value=""  autocomplete="off">
 	 <input type="hidden" id="txtReportEmptyFlag" name="hiddtxtReportEmptyFlag" value=""  autocomplete="off">
 	 <input type="hidden" id="txtReportId" name="hiddtxtReportId" value="<%=scheduleReportVb.getReportId()%>"  autocomplete="off"> 
 	 <input type="hidden" id="txtReportId" name="reportId" value="<%=scheduleReportVb.getReportId()%>"  autocomplete="off">
 	 <input type="hidden" id="txtUserId" name="userId" value="<%=visionUsersVb.getVisionId()%>"  autocomplete="off">
 	 <input type="hidden" id="txtCatalogId" name="catalogId" value="<%=scheduleReportVb.getCatalogId()%>"  autocomplete="off">
 	 <input type="hidden" id="hidtxtNewRadioflag" name="newChkFlag" value=""  autocomplete="off"> 
	<table width="100%" id="tableID">
		<tbody class="firstTbody">
  <tr class ="first">
  <td><message:message code="rsSchedule" />&nbsp;</td>
	<td colspan="2">
		<input type="radio" class ="burst" name="Burst" id="radioNewBurst" ><label for="radioNewBurst"><span></span>New</label>
		<input type="radio" class ="burst" name="Burst" id="radioOldBurst"><label for="radioOldBurst"><span></span>Old</label>
	</td>
   </tr>
   <tr>
	<td nowrap id="tdID" ><message:message code="sequenceNo" />&nbsp;<span style="color:red;">*</span></td> 
	<td colspan="2" id="tdID">
		<select class='chosen-select' name="scheduleSequenceNo" id="txtSequenceNo" onchange="fnSequenceListQuery('txtSequenceNo');" size=5 style="width: 150px;" >
			<option selected='selected' value="-1"><message:message code="select" /></option>
		        <% for(ScheduleReportVb scheduleReportListVb: rsSequenceList){
				if (scheduleReportListVb.getScheduleSequenceNo().equalsIgnoreCase(scheduleReportVb.getScheduleSequenceNo())){%>
				<option Selected value = "<%=scheduleReportListVb.getScheduleSequenceNo()%>" ><%=scheduleReportListVb.getReportDescription()%></option>
			<%}else{%>
				<option value = "<%=scheduleReportListVb.getScheduleSequenceNo()%>" >  <%=scheduleReportListVb.getReportDescription()%></option>
			<%}}%>
		</select>
	</td>	
  </tr>	
   <tr>
<%-- 	<td nowrap id="tdID" class ="msgEmailId"><message:message code="reportId" />&nbsp;<span style="color:red;">*</span></td>
	<td colspan="2" id="tdID">	
	   <input  type="text" style="width:96.8%; height:20px" autocomplete="off" id="txtReportId" name="reportId" class="x-form-text x-form-field" value=""> 
	</td> --%>
	<td nowrap id="tdID" class ="msgEmailId"><message:message code="description" />&nbsp;<span style="color:red;">*</span></td>
	<td colspan="2" id="tdID">	
	   <input  type="text" style="width:96.8%; height:20px" autocomplete="off" id="txtReportDescription" name="reportDescription" class="x-form-text x-form-field" value=""> 
	</td>
   </tr>
   <%-- <tr>
   <td id="tdID"><message:message code="reportId" />&nbsp;<span style="color:red;">*</span></td>
			<td colspan="2" id="tdID"> 
		       	<div style="width:40%; float:left; line-height:23px;">
		       	<input  type="text" style="width:180px; height:20px" autocomplete="off" id="txtReportId" name="reportId" class="x-form-text x-form-field" value=""> 
		        </div>
		        <div style="width:60%; float:right;">
		        <label ><span></span><message:message code="description" /></label>  
				<input  type="text" style="width:250px; height:20px" autocomplete="off" id="txtReportDescription" name="reportDescription" class="x-form-text x-form-field" value="">		        			
		        </div> 
			</td> 
		</tr> --%>
   
		 <tr>
			<td id="tdID" nowrap><message:message code="scheduleStatus" />&nbsp;<span style="color:red;">*</span></td>
			 <td  colspan="2" id="tdID" >
				<input checked type="checkbox" name="checkbox" name="scheduleStatus" id="txtScheduleStatus" style="margin-left: 4px;"> 
				<input  type="hidden" name="newRecord" id="htxtnewflag" value=""> 
			</td>
		</tr>
		<tr>
			<td nowrap id="tdID"><message:message code="scheduleType" />&nbsp;<span style="color:red;">*</span></td>
			 <td id="tdID">
				<select class='chosen-select' name="scheduleType" id="txtScheduleType" style="width:118px;">
				<option value="-1"><message:message code="select" /></option>
				<option <% if("A".equalsIgnoreCase(scheduleReportVb.getScheduleType())){%> <% }%> value="A"><message:message code="ADHOC" /></option>
				<option <% if("H".equalsIgnoreCase(scheduleReportVb.getScheduleType())){%> <% }%> value="H"><message:message code="hourly" /></option>
				<option <% if("D".equalsIgnoreCase(scheduleReportVb.getScheduleType())){%> <% }%> value="D"><message:message code="daily" /></option>
				<option <% if("W".equalsIgnoreCase(scheduleReportVb.getScheduleType())){%> <% }%> value="W"><message:message code="weekly" /></option>
				<option <% if("M".equalsIgnoreCase(scheduleReportVb.getScheduleType())){%> <% }%> value="M"><message:message code="monthly" /></option>
				</select>
			</td>
			<td nowrap id="tdID"><message:message code="scheduleMethod" />&nbsp;<span style="color:red;">*</span>
				<select class='chosen-select' name="scheduleMethod" id="txtscheduleMethod" style="width:118px;">
		      	  	 <option value="-1"><message:message code="select" /></option>
		      	  	 <option <% if("E".equalsIgnoreCase(scheduleReportVb.getScheduleMethod())){%> selected="selected" <% }%> value="E"><message:message code="e-mail" /></option>
		      	  	 <option <% if("S".equalsIgnoreCase(scheduleReportVb.getScheduleMethod())){%> selected="selected" <% }%> value="S"><message:message code="save" /></option>
				</select>
				</td>
		</tr>
		<%-- <tr>	
			<td id="tdID" nowrap><message:message code="scheduleStatus" />&nbsp;<span style="color:red;">*</span></td>
			<td colspan="2" id="tdID"> 
		       	<div style="width:20%; float:left; line-height:23px; text-align: center; vertical-align: middle;">
		       	<input checked type="checkbox" name="checkbox" name="scheduleStatus" id="txtScheduleStatus" style="margin-left: 4px;"> 
				<input  type="hidden" name="newRecord" id="htxtnewflag" value=""> 
		       	</div>
		        <div style="width:80%; float:right;">
		        <message:message code="scheduleType" />&nbsp;<span style="color:red;">*</span>  
		        <select class='chosen-select' name="scheduleType" id="txtScheduleType" style="width:180px;">
				<option value="-1"><message:message code="select" /></option>
				<option <% if("A".equalsIgnoreCase(scheduleReportVb.getScheduleType())){%> <% }%> value="A"><message:message code="ADHOC" /></option>
				<option <% if("H".equalsIgnoreCase(scheduleReportVb.getScheduleType())){%> <% }%> value="H"><message:message code="hourly" /></option>
				<option <% if("D".equalsIgnoreCase(scheduleReportVb.getScheduleType())){%> <% }%> value="D"><message:message code="daily" /></option>
				<option <% if("W".equalsIgnoreCase(scheduleReportVb.getScheduleType())){%> <% }%> value="W"><message:message code="weekly" /></option>
				<option <% if("M".equalsIgnoreCase(scheduleReportVb.getScheduleType())){%> <% }%> value="M"><message:message code="monthly" /></option>
				</select>
			       <div style="width:96.8%; height:20px; display:none;" id="divEnddateHid" name="divEnddateHid"></div>
		        </div> 
			</td> 
		</tr> --%>
		<tr>
			<td nowrap id="tdID"><message:message code="scheduleStartDate" />&nbsp;<span style="color:red;">*</span></td>
			 <td colspan="2" id="tdID">				
			 <input readonly maxlength="16" class="x-form-text x-form-field" type="text"  autocomplete="off" id="txtscheduleStartDate" value="" onclick="testValidate()" name="txtscheduleStartDate" style="width:180px; height:20px;">		
			  <input  id="txtsStartDatehid" name="txtsStartDatehid" value="" type="hidden"  autocomplete="off">  
			  <div style="width:96.8%; height:20px; display:none;" id="divSatrtdateHid" name="divSatrtdateHid"></div>  
			  <div style="width:96.8%; height:20px; display:none;" id="divStrLessDateCompare" name="divStrLessDateCompare"></div>			
			</td>
		</tr>	
		<tr>	
		<td id="tdID"><message:message code="scheduleEndDate" /></td>
			<td colspan="2" id="tdID"> 
		       	<div style="width:40%; float:left; line-height:23px;"><input type="radio" name="txtendDateRadio" id="noEndDateRadio" checked="checked" >
		        <label for="noEndDateRadio"><span></span><message:message code="noEndDate" /></label> </div>
		        <div style="width:60%; float:right;"><input type="radio" name="txtendDateRadio" id="EndDateRadio" >
		        <label for="EndDateRadio"><span></span><message:message code="endDate" /></label>  
		        <input readonly maxlength="16" class="x-form-text x-form-field" type="text" autocomplete="off" id="txtendDate"  value="" onclick="testValidateEndDate()" style="width:180px; height:20px;" name="txtendDate" >			
			    <input id="txtsEndDatehid" name="txtsEndDatehid" type="hidden" value="" autocomplete="off">  
			    <div style="width:96.8%; height:20px; display:none;" id="divEnddateHid" name="divEnddateHid"></div>	
		        </div> 
			</td> 
		</tr>	
		<tr>
			<td nowrap id="tdID"> <message:message code="formatType" /> &nbsp;<span style="color:red;">*</span></td>
			<td colspan="2" id="tdID" class="clsFormatTypeTD">	
				<label for="CSV" id="lblCSV" style="margin-right:10px;">
					<input type="checkbox" name="checkbox" name="CSV" id="chkCSV" onClick="fnFormatTypeClick(this);" onChange="fnFormatTypeClick(this)" value="C" style="margin-right:5px;">
					<message:message code="csv" />
				</label> 
				<label for="Excel" id="lblExcel" style="margin-right:10px;">
					<input type="checkbox" name="checkbox" name="Excel" id="chkExcel" onClick="fnFormatTypeClick(this);" onChange="fnFormatTypeClick(this)" value="E" style="margin-right:5px;">
					<message:message code="excel" />
				</label> 
				<label for="PDF" id="lblPDF">
					<input type="checkbox" name="checkbox" name="PDF" id="chkPDF" onClick="fnFormatTypeClick(this);" onChange="fnFormatTypeClick(this)" value="P" style="margin-right:5px;">
					<message:message code="pdf" />
				</label>  
			</td>   
		</tr>
		<tr>
			<td nowrap id="tdID" class ="msgEmailId"><message:message code="emailTo" />&nbsp;<span style="color:red;">*</span></td>
			<td colspan="2" id="tdID">	
			   <input  type="text" style="width:96.8%; height:20px" autocomplete="off" id="txtemailTo" name="emailTo" class="x-form-text x-form-field" value=""> 
			</td>
		</tr>			
		<tr>
			<td nowrap id="tdID"><message:message code="emailCC" /> &nbsp; </td>
			<td colspan="2" id="tdID"> 
				<textarea name="emailCC" id="txtemailCC" rows="4" style="height: 40px" cols="86" onblur="EmailccValid()"></textarea>
				<div style="width:96.8%; height:20px; display:none;" id="hiddenEmailcc" name="hiddenEmailcc"></div>			
				<div style="margin-top:10px">Note : Use ; to add multiple Email Ids.  </div>   
			</td>
		</tr>
		<tr>
			<td nowrap id="tdID"><message:message code="query" /> &nbsp; </td>
			<td colspan="2" id="tdID"> 
				<textarea name="query" id="txtScheduleQuery" rows="4" cols="86" style="height: 110px" ></textarea>
			</td>
		</tr>	
		</tbody>
	 </table>
	</div> 
		<div style="margin:10px 5px 10px 5px; border:1px solid #ccc; padding:5px;">	
				<table id="btnTable" border="0" align="center" style="width: 25%; margin-left: 35%;">
				 	<tr>
				    	 <td style="width:10%"></td>
					     <td width="70" id="tdRejectrec" > 
						      <div align="center" id="imgNext" >
						       <a href="#" class="button next" title="Next" onclick="nextClickHandler();">Save</a> 
						      </div>
					    </td>
					    <td style="width:20%"></td>
						<td width="70" id="tdRejectrec" > 
						    <div align="center" id="imgClose" >
		      				  <a href="#" class="button reject" title="<message:message code="close" />" onclick="lightScheduleClose()"><message:message code="close" /></a>
		     				 </div>
				   		 </td>
				    </tr>
			 </table>
		</div>
		
			
 <% if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length() > 0){
		if("F".equalsIgnoreCase(strSeverity)){%>
			<script>
			actionType = '<%=actionType%>';
			document.getElementById('htxtnewflag').value="true";
			</script>	
		<%}else if("S".equalsIgnoreCase(strSeverity)){%>
			<script>	
			document.getElementById('htxtnewflag').value="false";
			</script>
<%}}%> 	
		
		
</form>
</div>
 <script type="text/javascript">

 $( "#lightcontentSelection" ).draggable({ handle: ".wowwindow-controlbar" });
 $( "#lightcontentSelection" ).attr('style','z-index: 99 !important');  
$( "textarea" ).css({ "border":"1px solid #29abe1", "width":"98%" });
 function lightScheduleClose(){ 
	 $('body > #commonOverlay').remove();
	 if($('#commonFTPOverlay').length)
	 	$('body > #commonFTPOverlay').remove();
		document.getElementById('lightcontentSelection').style.display='none';
	 	document.getElementById('fadecontentSelection').style.display='none';
	 	$('.slidingDivSelection').html('');
	 	$('body > #commonOverlay').remove();
	} 
</script>
<style>
/*    table.dataTable tbody tr {
    background-color: #D8E4F4 !important;
} */ 
tbody.firstTbody td{
	text-align:left;
}
.odd {
background-color: #E3F1F8 !important
}
.even{
background-color: white !important
}
.ui-state-default{
border :1px solid !important
}
.white_overlaycontentreviewselection {
    background-color: rgb(255, 255, 255);
    left: 24%;
    position: absolute;
    top: 5%;
    z-index: 99;
    display: none;
    border-top: medium none;
}
#lightcontentSelection{
    border: 4px solid rgb(18, 93, 132);
    top: 5%;
    display: block;
    width: 62% !important;
    left: 24%;
}
.SeqPopReport{
  display:none;
}
.magimgbusrt{
    margin-bottom: -4px;
}
#labeltxtburstId{
  margin-left: 66px;
}
#imgReport{
cursor:pointer;
}
#commonOverlay {
	opacity: 0.2 !important;
}
#commonFTPOverlay {
    background-color: #000;
    opacity: 0.3;
    position: absolute;
    top: 0;
    left: 0;
    width: 100%;
    height: 100%;
    z-index: 111;
}
</style>