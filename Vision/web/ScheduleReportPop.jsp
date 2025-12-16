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
	String promptValue1 = "";
	String promptValue2 = "";
	String promptValue3 = "";
	String promptValue4 = "";
	String promptValue5 = "";
	String promptValue6 = "";
	String promptValue1Desc ="";
	String promptValue2Desc = "";
	String promptValue3Desc = "";
	String promptValue4Desc = "";
	String promptValue5Desc = "";
	String promptValue6Desc = "";
	String  scallingFactorVal = "";
	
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
 if(ValidationUtil.isValid(scheduleReportVb.getEmailTo())){
	 EmailToVar = scheduleReportVb.getEmailTo();
 }else{
	 EmailToVar = visionUsersVb.getUserEmailId();
}
 if(scheduleReportVb.getScallingFactor() != "" || scheduleReportVb.getScallingFactor() != null)
 {	
	scallingFactorVal = scheduleReportVb.getScallingFactor();
 } 
 if(scheduleReportVb.getPromptValue1() == "" || scheduleReportVb.getPromptValue1() == null)
 {	
	 promptValue1 = "";
 }else{
	 promptValue1 = scheduleReportVb.getPromptValue1();  
 } 
 if(scheduleReportVb.getPromptValue2() == "" || scheduleReportVb.getPromptValue2() == null)
 {	
	 promptValue2 = "";
 }else{
	 promptValue2 = scheduleReportVb.getPromptValue2();  
 }   
 if(scheduleReportVb.getPromptValue3() == "" || scheduleReportVb.getPromptValue3() == null)
 {	
	 promptValue3 = "";
 }else{
	 promptValue3 = scheduleReportVb.getPromptValue3();  
 }   
 
if(scheduleReportVb.getPromptValue4() == "" || scheduleReportVb.getPromptValue4() == null)
{	
	 promptValue4 = "";
}else{
	 promptValue4 = scheduleReportVb.getPromptValue4();  
}    
if(scheduleReportVb.getPromptValue5() == "" || scheduleReportVb.getPromptValue5() == null)
{	
	 promptValue5 = "";
}else{
	 promptValue5 = scheduleReportVb.getPromptValue5();  
}
if(scheduleReportVb.getPromptValue6() == "" || scheduleReportVb.getPromptValue6() == null)
{	
	 promptValue6 = "";
}else{
	 promptValue6 = scheduleReportVb.getPromptValue5();  
}
if(scheduleReportVb.getPromptValue1Desc() != "" || scheduleReportVb.getPromptValue1Desc() != null)
{	
	 promptValue1Desc = scheduleReportVb.getPromptValue1Desc();
}
 if(scheduleReportVb.getPromptValue2Desc() != "" || scheduleReportVb.getPromptValue2Desc() != null)
 {	
	 promptValue2Desc = scheduleReportVb.getPromptValue2Desc();
 } 
 if(scheduleReportVb.getPromptValue3Desc() != "" || scheduleReportVb.getPromptValue3Desc() != null)
 {	
	 promptValue3Desc = scheduleReportVb.getPromptValue3Desc(); 
 }
   
 if(scheduleReportVb.getPromptValue4Desc() != "" || scheduleReportVb.getPromptValue4Desc() != null)
 {	
	 promptValue4Desc = scheduleReportVb.getPromptValue4Desc(); 
 }
    
 if(scheduleReportVb.getPromptValue5Desc() != "" || scheduleReportVb.getPromptValue5Desc() != null)
 {	
	 promptValue5Desc = scheduleReportVb.getPromptValue5Desc(); 
 }
 if(scheduleReportVb.getPromptValue6Desc() != "" || scheduleReportVb.getPromptValue6Desc() != null)
 {	
	 promptValue6Desc = scheduleReportVb.getPromptValue6Desc(); 
 }
  
%>
<script>
	$('#txtemailTo').val('<%=EmailToVar%>');
	$('#txtScheduleType').val('<%=ScheduleType%>');	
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
var scheduleTyp= '<%=scheduleReportVb.getScheduleType()%>';
var formatTyp= '<%=scheduleReportVb.getFormatType()%>';
var varEmptyReportFlag= '<%=scheduleReportVb.getBlankReportFlag()%>';
var ScheduleSts= '<%=scheduleReportVb.getScheduleStatus()%>';
var scallingFactorVal= '<%=scallingFactorVal%>';
var reportSuiteBurstFlag = document.getElementById('hiddtxtburstFlag').value; 
var reportScheduleBurstFlag = '<%=scheduleReportVb.getBurstFlag()%>';
var scheduleOption ='<%=scheduleReportVb.getScheduleOption()%>';

var ScheduleStartDate= '<%=scheduleReportVb.getScheduleStartDate()%>';  
ScheduleStartDate = ScheduleStartDate.substring(0,16); 
document.getElementById('txtscheduleStartDate').value = ScheduleStartDate;

var ScheduleEndDate= '<%=EndDateVar%>';  
 ScheduleEndDate = ScheduleEndDate.substring(0,16);
 document.getElementById('txtendDate').value = ScheduleEndDate;

var EmailCcVar= '<%=EmailCcVar%>'; 
	EmailCcVar=EmailCcVar.replace(/\s/g, ''); 
$('#txtemailCC').append(EmailCcVar); 

var promptValue1Val = '<%=promptValue1%>';
var promptValue2Val = '<%=promptValue2%>';
var promptValue3Val = '<%=promptValue3%>';
var promptValue4Val = '<%=promptValue4%>';
var promptValue5Val = '<%=promptValue5%>';
var promptValue6Val = '<%=promptValue6%>';

var promptValue1DescVal = '<%=promptValue1Desc%>';
var promptValue2DescVal = '<%=promptValue2Desc%>';
var promptValue3DescVal = '<%=promptValue3Desc%>';
var promptValue4DescVal = '<%=promptValue4Desc%>';
var promptValue5DescVal = '<%=promptValue5Desc%>';
var promptValue6DescVal = '<%=promptValue6Desc%>';

$(document).ready(function() {
		
	defaultDate(); // For default Date display

	$('input[readonly]#txtscheduleStartDate ').css('background','none');
	$('input[readonly]#txtendDate ').css('background','none'); 

	if(<%=rsCount%>>0){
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
    if(frmType=="D"){
        $('#lblCSV').css('display','none');
        $('#lblExcel').css('display','none');
        $('#lblPDF').css('display','inline-block');
    }else if(frmType=="L"){
        $('#lblCSV').css('display','inline-block');
        $('#lblExcel').css('display','inline-block');
        $('#lblPDF').css('display','none');
    }else{  
        $('#lblCSV').css('display','inline-block');
        $('#lblExcel').css('display','inline-block');
        $('#lblPDF').css('display','inline-block');
    }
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
    if(varEmptyReportFlag == 'Y'){
    	$('#chkEmptyReportFlag').prop('checked', true);
    }else{
    	$('#chkEmptyReportFlag').prop('checked', false);
    }
 	 document.getElementById('txtformatType').value = formatTyp;
 	document.getElementById('txtformatType').value = formatTyp;
	if(scheduleOption =="E"){
		$('#lstScheduleOption').val("E");
		$('#lstScheduleOption').trigger("liszt:updated");
		$('#FTPCredntial').css('display','none');
		$('#imgFTPConnectivityDetails').css('display','none');
		$('#popImgFTPConnectivityDetails').css('display','none');
		$('#txtemailTo').prop('disabled', false);
		$('#txtemailCC').prop('disabled', false);
	 }
	if(scheduleOption =="F"){
		$('#lstScheduleOption').val("F");
		$('#lstScheduleOption').trigger("liszt:updated");
		$('#imgFTPConnectivityDetails').css('display','inline-block');
		$('#popImgFTPConnectivityDetails').css('display','inline-block');
		$('#txtemailTo').prop('disabled', true);
		$('#txtemailCC').prop('disabled', true);
		$('#FTPCredntial').css('display','Block');
	}
     
    setTimeout(function(){
    	formatTypArrayList=[];
    	 formatTyp ="";
    },300);

	if (stringHasValue(reportSuiteBurstFlag) && reportSuiteBurstFlag == "Y" && <%=burstCnt%> > 0){
		$('#chkburstOption').removeAttr("disabled");
		$('#txtBurstId').removeAttr("disabled");
		$('#txtemailTo').attr("disabled", true);
		//$('#txtemailTo').css("display", 'none');
		//$('.msgEmailId').css("display", 'none');
		$('.magimgbusrt').css('display','inline-block');
	}else{
		$('#chkburstOption').attr("disabled", true);
		$('#txtBurstId').attr("disabled", true);
		$('.magimgbusrt').css('display','none');
	}
	if(stringHasValue(reportScheduleBurstFlag) && reportScheduleBurstFlag == "Y"){
		$('#chkburstOption').prop('checked', true);
		$('#txtBurstId').removeAttr("disabled");
		$('#txtemailTo').attr("disabled", true);
	}else{
		$('#chkburstOption').prop('checked', false);
		$('#txtBurstId').attr("disabled", true);
		$('#txtBurstId').val("");
		$('.magimgbusrt').css('display','none');
		$('#txtemailTo').removeAttr("disabled");
	}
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
function fnEmptyReportFlagClick(obj){
	ChkList ='';
	commaval = '';
     if ($('#tableID > tbody > tr > td.clsEmptyReportFlagTD input[type="checkbox"]:checked').length > 0) {
    	 $('#tableID > tbody > tr > td.clsEmptyReportFlagTD input[type="checkbox"]:checked').each(function (i, selected) {
             ChkList = ChkList + commaval + ($(this).val());
         });
    	 document.getElementById('txtReportEmptyFlag').value = ChkList;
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
	var tree = $("#tree").fancytree("getTree");
      activeNode = tree.getActiveNode();
      	 if (activeNode.hasChildren() == false)
		  {
		    if(activeNode.data.promptid1 != null && $.trim(activeNode.data.promptid1) != '')
		      {	
		    	//var NewRecord = document.getElementById('htxtnewflag').value;
		        var scheduleStartDate = '';
				var scheduleEndDate = '';	
				var formatType = '';
				var emailTo = '';
				var emailCc ='';
				var scheduleType ='';
				var scheduleStatus ='';
				var burstFlag ='';
				var burstId ='';
				var blankReportFlag ='';
				var ScheduleSequence ='';
			    var newFlag='';
			    var ftpVarName ='';
				var ScheduleOption='';
				var promptValue1 = promptValue1Val;
				var promptValue2 = promptValue2Val;
				var promptValue3 = promptValue3Val;
				var promptValue4 = promptValue4Val;
				var promptValue5 = promptValue5Val;
				var promptValue6 = promptValue6Val;
				
				var promptValue1Desc = promptValue1DescVal;
				var promptValue2Desc = promptValue2DescVal;
				var promptValue3Desc = promptValue3DescVal;
				var promptValue4Desc = promptValue4DescVal;
				var promptValue5Desc = promptValue5DescVal;
				var promptValue6Desc = promptValue6DescVal;
				
				var scallingFactor = scallingFactorVal;
				if(promptValue1Val.length > 0 && promptValue1DescVal.length > 0 ){
					document.getElementById('hiddtxtpromptValue1').value=promptValue1Val;
					document.getElementById('hiddtxtpromptValue1Desc').value=promptValue1DescVal;
				}				 
				
				if(promptValue2Val.length > 0 && promptValue2DescVal.length > 0 ){
					document.getElementById('hiddtxtpromptValue2').value=promptValue2Val;
					document.getElementById('hiddtxtpromptValue2Desc').value=promptValue2DescVal;
				}				 
				if(promptValue3Val.length > 0 && promptValue3DescVal.length > 0 ){
					document.getElementById('hiddtxtpromptValue3').value=promptValue3Val;
					document.getElementById('hiddtxtpromptValue3Desc').value=promptValue3DescVal;
				}				 
				if(promptValue4Val.length > 0 && promptValue4DescVal.length > 0 ){
					document.getElementById('hiddtxtpromptValue4').value=promptValue4Val;
					document.getElementById('hiddtxtpromptValue4Desc').value=promptValue4DescVal;
				}				 
				if(promptValue5Val.length > 0 && promptValue5DescVal.length > 0 ){
					document.getElementById('hiddtxtpromptValue5').value=promptValue5Val;
					document.getElementById('hiddtxtpromptValue5Desc').value=promptValue5DescVal;
				}
				if(promptValue6Val.length > 0 && promptValue6DescVal.length > 0 ){
					document.getElementById('hiddtxtpromptValue6').value=promptValue6Val;
					document.getElementById('hiddtxtpromptValue6Desc').value=promptValue6DescVal;
				}
				if(scallingFactorVal.length > 0){
					document.getElementById('hiddtxtScalingfactor').value=scallingFactorVal;
				}				 
				if(document.getElementById('txtscheduleStartDate')){
					scheduleStartDate=document.getElementById('txtscheduleStartDate').value;
					document.getElementById('hiddtxtscheduleStartDate').value=scheduleStartDate;
				}
				if(document.getElementById('txtendDate')){
					scheduleEndDate=document.getElementById('txtendDate').value;
					document.getElementById('hiddtxtendDate').value=scheduleEndDate;
				}
			
				if(document.getElementById('txtformatType')){
					formatType=document.getElementById('txtformatType').value;
					document.getElementById('hiddtxtformatType').value=formatType;
				}
				if(document.getElementById('txtBurstId')){
				burstId=document.getElementById('txtBurstId').value;
					document.getElementById('hiddtxtburstId').value=burstId;
				}
				if(document.getElementById('txtSequenceNo')){
					ScheduleSequence=document.getElementById('txtSequenceNo').value;
					document.getElementById('hiddtxtscheduleSequenceNo').value=ScheduleSequence;
				}
				if(document.getElementById('txtReportEmptyFlag')){
					blankReportFlag =document.getElementById('txtReportEmptyFlag').value;
					document.getElementById('hiddtxtReportEmptyFlag').value=blankReportFlag;
				}
				if(document.getElementById('txtemailTo')){
					emailTo=document.getElementById('txtemailTo').value;
					document.getElementById('hiddtxtemailTo').value=emailTo;
				}
				if(document.getElementById('txtemailCC')){
					emailCc=document.getElementById('txtemailCC').value;
					document.getElementById('hiddtxtemailCC').value=emailCc;
				}
				if(document.getElementById('txtScheduleType')){
					scheduleType=document.getElementById('txtScheduleType').value;
					document.getElementById('hiddtxtScheduleType').value=scheduleType;
				}
				if($('#txtScheduleStatus').prop('checked')==true){
					scheduleStatus="E";
					document.getElementById('hiddtxtScheduleStatus').value=scheduleStatus;
				}else{
					scheduleStatus="D";
					document.getElementById('hiddtxtScheduleStatus').value=scheduleStatus;
				}
				if($('#chkburstOption').prop('checked')==true){
					burstFlag="Y";
					document.getElementById('hiddtxtburstFlag').value=burstFlag;
				}else{
					burstFlag="";
					document.getElementById('hiddtxtburstFlag').value=burstFlag;
				}
				if($('#radioNewBurst').attr('checked')){
					newFlag="Y";
					document.getElementById('hiddtxtscheduleSequenceNo').value=ScheduleSequence;
					document.getElementById('hiddtxtscheduleSequenceNo').value="";
					document.getElementById('hidtxtNewRadioflag').value=newFlag;
				}else{
					newFlag="N";
					document.getElementById('hidtxtNewRadioflag').value=newFlag;
				}
				if(document.getElementById('lstScheduleOption')){
					ScheduleOption=document.getElementById('lstScheduleOption').value;
					document.getElementById('hiddtxtScheduleOption').value=ScheduleOption;
				}
				if(document.getElementById('txtFTPDetail')){
				   ftpVarName =document.getElementById('txtFTPDetail').value;
				   document.getElementById('hiddtxtFTPDetail').value =ftpVarName;
				}
				
				var queryString='';
				queryString=queryString+'scheduleStartDate='+scheduleStartDate;
				queryString=queryString+'&scheduleEndDate='+scheduleEndDate;
				queryString=queryString+'&formatType='+formatType;
				queryString=queryString+'&emailTo='+emailTo;
				queryString=queryString+'&emailCc='+emailCc;
				queryString=queryString+'&scheduleType='+scheduleType;
				queryString=queryString+'&scheduleStatus='+scheduleStatus; 
				queryString=queryString+'&burstFlag='+burstFlag;
				queryString=queryString+'&scheduleSequenceNo='+ScheduleSequence;
				queryString=queryString+'&burstId='+burstId; 
				queryString=queryString+'&scallingFactor='+scallingFactor; 
				queryString=queryString+'&newChkFlag='+newFlag;
				queryString=queryString+'&blankReportFlag='+blankReportFlag;
				queryString = queryString+'&scheduleOption='+ ScheduleOption;
				if(ScheduleOption =="F")
		        queryString = queryString+'&ftpVarName='+ ftpVarName;
		        
				var PromptID1Label=activeNode.data.promptlabel1;
				var PromptID2Label=activeNode.data.promptlabel2;
				var PromptID3Label=activeNode.data.promptlabel3;
				var PromptID4Label=activeNode.data.promptlabel4;
				var PromptID5Label=activeNode.data.promptlabel5;
				var PromptID6Label=activeNode.data.promptlabel6;
		        queryString = queryString+'&reportId='+ activeNode.data.reportid +'&promptId1='+activeNode.data.promptid1+'&promptId2='+(activeNode.data.promptid2 == null ? '' : activeNode.data.promptid2)+ '&promptId3='+(activeNode.data.promptid3 == null ? '' : activeNode.data.promptid3)+ '&promptId4='+(activeNode.data.promptid4 == null ? '' : activeNode.data.promptid4)+'&promptId5='+(activeNode.data.promptid5 == null ? '' : activeNode.data.promptid5)+'&promptId6=' +(activeNode.data.promptid6 == null ? '' : activeNode.data.promptid6);
		        queryString  = queryString+'&promptLabel1=' +PromptID1Label+'&promptLabel2=' +PromptID2Label+'&promptLabel3=' +PromptID3Label+'&promptLabel4=' +PromptID4Label+'&promptLabel5=' +PromptID5Label+'&promptLabel6=' +PromptID6Label;
		        if(ajx_req1){
				  	ajx_req1.abort();
			   	}
			    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1=  $.ajax({
					     	url: "ReportSchedulePrompts.html?" + queryString,
			                type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
			                async: false,
			                cache: false,
						    beforeSend: function (){
						     		showProgressBar();							     			
					    	 },complete: function (){
					   			   	 var Winwidth = $(window).width();
					   				 if(Winwidth > 1280){
					   					 $('#rept_popup > #promptForm > #rept_bottom > #rept_bottom_right > .reptPromtRow > .rptPromtLabel').css({"width":"auto","min-width":"28%","max-width":"40%"});
					   				  }
					   				if ($('#scalingFactor_chosen').length > 0)
						           	  {	
						           		$('#scalingFactorTable').css('width', '200px');
						           		$('#scalingFactor_chosen').css('width', '100px');
						           		if (GetIEVersion() > 0){
						           			if(Winwidth == 1366){
						           				$('#rept_top').css('height', '26px');
								           		$('#scalingFactorTable').css('width', '180px');
							   				  }	
							        	 }
						           	  }
						           	 

					   				 //document.getElementById('htxtnewflagPrompt').value = NewRecord;
									// For Select Box values GetfromDB
									var promptValue1Val = document.getElementById('hiddtxtpromptValue1').value;	
			                        var promptValue2Val = document.getElementById('hiddtxtpromptValue2').value;
			                        var promptValue3Val = document.getElementById('hiddtxtpromptValue3').value;
			                        var promptValue4Val = document.getElementById('hiddtxtpromptValue4').value;
			                        var promptValue5Val = document.getElementById('hiddtxtpromptValue5').value;
			                        var promptValue6Val = document.getElementById('hiddtxtpromptValue6').value;
			
									var promptValue2DescValXt =document.getElementById('hiddtxtpromptValue1Desc').value;
					      			var promptValue2DescValXt =document.getElementById('hiddtxtpromptValue2Desc').value;
					      			var promptValue3DescValXt =document.getElementById('hiddtxtpromptValue3Desc').value;
					      			var promptValue4DescValXt =document.getElementById('hiddtxtpromptValue4Desc').value;
					      			var promptValue5DescValXt =document.getElementById('hiddtxtpromptValue5Desc').value;
					      			var promptValue6DescValXt =document.getElementById('hiddtxtpromptValue6Desc').value;
					      			var PromptCountVal = document.getElementById('hiddtxtPromptCount').value;

						   				if(document.getElementById('htxtPromptType').value =="TREE"){
						   	           		var fancytreeID = $('.popupTreeArea > div:eq(1)').attr('id');
						   	                 var fancytreeSelID = document.getElementById('hiddtxtpromptValue1').value; 
						   	                   $("#"+fancytreeID+"").fancytree("getRootNode").visit(function(node){
						   	                     var Obj=node.data;
						   							var PromptID=$(Obj).attr('field1');
						   					        if(PromptID==fancytreeSelID){
						   						       node.toggleExpanded();
						   						       node.setActive();
						   						       node.setSelected(true);
						   					        }
						   	             	 }); 
						   				}else{
						   					if(promptValue1Val !="" && promptValue1Val !=null){
						   		           		$('#'+promptValue1Val+' option[value="'+promptValue1Val+'"]').prop('selected', true);
						   			           	 }

							   		} 
						   									      			
					      			if(PromptCountVal !="" && PromptCountVal >= 1 && PromptCountVal !=null)
						      			{
							      			 if(promptValue2Val !="" && activeNode.data.promptid2 !="" && activeNode.data.promptid2 !=null)
								      		 {  
								      			 var Prmt2=document.getElementById('input_'+activeNode.data.promptid2+'').value;
								      				 Prmt2=promptValue2DescValXt;   				      			 
								      			 $('#'+activeNode.data.promptid2+' option[value="'+promptValue2Val+'"]').prop('selected', true);
									      	 } 
							      			 if(promptValue3Val !="" && activeNode.data.promptid3 !="" && activeNode.data.promptid3 !=null)
								      		 {
							      				var Prmt3;
								      			 if($('#input_'+activeNode.data.promptid3+'') > 0){
								      				Prmt3=document.getElementById('input_'+activeNode.data.promptid3+'').value;
								      				Prmt3=promptValue3DescValXt;
									      		 }else if($('#textBoxFrom'+activeNode.data.promptid3+'') > 0){
									      			Prmt3 = document.getElementById('textBoxFrom'+activeNode.data.promptid3+'').value;
									      			Prmt3=promptValue3DescValXt;
									      		 } 
									      			$('#'+activeNode.data.promptid3+' option[value="'+promptValue3Val+'"]').prop('selected', true);
								      			
								      		 } 
							      			 if(promptValue4Val !="" && activeNode.data.promptid4 !="" && activeNode.data.promptid4 !=null)
								      		 { 
								      			 var Prmt4;
								      			if($('#input_'+activeNode.data.promptid4+'') > 0){
								      				Prmt4=document.getElementById('input_'+activeNode.data.promptid4+'').value;
								      				Prmt4=promptValue4DescValXt; 
									      		 }else if($('input#textBoxTo'+activeNode.data.promptid4+'') > 0){
									      			Prmt4 = document.getElementById('textBoxTo'+activeNode.data.promptid4+'').value;
									      			Prmt4 = promptValue4DescValXt; 
									      		 }  

								      			 $('#'+activeNode.data.promptid4+' option[value="'+promptValue4Val+'"]').prop('selected', true);
								      		 } 
							      			 if(promptValue5Val !="" && activeNode.data.promptid5 !="" && activeNode.data.promptid5 !=null)
								      		 { 
								      			 var Prmt5=document.getElementById('input_'+activeNode.data.promptid5+'').value;
								      				 Prmt5=promptValue5DescValXt; 				      			 
								      			 $('#'+activeNode.data.promptid5+' option[value="'+promptValue5Val+'"]').prop('selected', true);
								      		 }

						      			}
							      	winPrompt = new Ext.Window({
							      		    constrain:true,
							                closeAction: 'hide',
							                title: activeNode.title,
							                contentEl: "rept_popup",
							                resizable: false,
							                cls :'promptPopupWindow',
							                bodyStyle:'padding:10px;',
							                height:675,
							                layout: 'fit',
							                plain: true,
							                modal: true,
							                hideMode:"offsets",
							                listeners:{
								            	hide:function(){winPrompt.destroy();}
											}
				          		  });
					          		   //scaling factor show/hide
							            if (activeNode.data.reporttype == 'L'){		            	 
							                $("#scalingFactorTable").css('display', 'none');
							            }else{		           		
							                $("#scalingFactorTable").css('display', 'block'); 
							            }

		            				   //show popup
							            winPrompt.show(this);
							            $('#cancel').on('click', function (){
											document.getElementById('hiddtxtscheduleStartDate').value = ""; 
											document.getElementById('hiddtxtendDate').value = ""; 
											document.getElementById('hiddtxtformatType').value = "";
											document.getElementById('hiddtxtReportEmptyFlag').value = "";
											document.getElementById('hiddtxtemailTo').value = "";  
											document.getElementById('hiddtxtemailCC').value = ""; 
											document.getElementById('hiddtxtScheduleType').value = "";
											document.getElementById('hiddtxtburstFlag').value = "";
											document.getElementById('hiddtxtburstId').value = "";
											document.getElementById('hiddtxtscheduleSequenceNo').value = "";
											document.getElementById('hiddtxtFTPDetail').value="";
											document.getElementById('hiddtxtScheduleOption').value="";

											document.getElementById('hiddtxtpromptValue1').value = "";
											document.getElementById('hiddtxtpromptValue2').value = "";
									        document.getElementById('hiddtxtpromptValue3').value = "";
									        document.getElementById('hiddtxtpromptValue4').value = "";
									        document.getElementById('hiddtxtpromptValue5').value = "";
									        document.getElementById('hiddtxtpromptValue6').value = "";										
									        document.getElementById('hiddtxtpromptValue1Desc').value = "";
											document.getElementById('hiddtxtpromptValue2Desc').value = "";
									        document.getElementById('hiddtxtpromptValue3Desc').value = "";
									        document.getElementById('hiddtxtpromptValue4Desc').value = "";
									        document.getElementById('hiddtxtpromptValue5Desc').value = "";
									        document.getElementById('hiddtxtpromptValue6Desc').value = "";
									        document.getElementById('hiddtxtScalingfactor').value = "1";
							            	winPrompt.hide(this);
							            	winPrompt.destroy();
							            });
							               var REPPROMCONID=$('#rept_popup').parent().attr('id');
								     	   $('#'+REPPROMCONID+'').css('background-color','red');
								     	   $('.promptPopupWindow').css('position','absolute');
								           $('.promptPopupWindow').css('z-index','9993');
								           $('.promptPopupWindow').css('text-align','center');
								           $('.promptPopupWindow').css('top','17%');
								           if($('#rept_popup > #promptForm > #rept_bottom > #rept_bottom_right').length > 0 
					   						        && $('#rept_popup > #promptForm > #rept_bottom > #rept_bottom_left').length > 0 
					   						        && document.getElementById('rept_bottom_left').style.display != 'none'
					   						        && document.getElementById('rept_bottom_right').style.display != 'none'
					   					            )
					   			           {
					   				           $('.promptPopupWindow').css('left','10%');
					   				           $('.promptPopupWindow').css('min-width','50%');
					   				       }else if(($('#rept_popup > #promptForm > #rept_bottom > #rept_bottom_right').length > 0 
					   						        && $('#rept_popup > #promptForm > #rept_bottom > #rept_bottom_left').length > 0) 
					   						        && (document.getElementById('rept_bottom_left').style.display == 'none'
					   						        || document.getElementById('rept_bottom_right').style.display == 'none')
					   					            )
					   			           {
					   				    	   $(".promptPopupWindow").addClass("width50Percnt");
					   				    	   $('#rept_bottom_left').addClass("width100Percnt");
					   				    	   $('#rept_bottom_right').addClass("width100Percnt");
					   				    	   $(".promptPopupWindow").addClass("left25Percnt");
					   				       }else if(($('#rept_popup > #promptForm > #rept_bottom > #rept_bottom_right').length > 0 
					   						        && $('#rept_popup > #promptForm > #rept_bottom > #rept_bottom_left').length > 0) 
					   						        && (document.getElementById('rept_bottom_left').style.display != 'none'
					   						        || document.getElementById('rept_bottom_right').style.display == 'none')
					   					            )
					   			           {
					   				    	   $(".promptPopupWindow").addClass("width50Percnt");
					   				    	   $('#rept_bottom_left').addClass("width100Percnt");
					   				    	   $(".promptPopupWindow").addClass("left25Percnt");
					   				       }else if(($('#rept_popup > #promptForm > #rept_bottom > #rept_bottom_right').length > 0 
					   						        && $('#rept_popup > #promptForm > #rept_bottom > #rept_bottom_left').length > 0) 
					   						        && (document.getElementById('rept_bottom_left').style.display == 'none'
					   						        || document.getElementById('rept_bottom_right').style.display != 'none')
					   					            )
					   			           {
					   				    	   $(".promptPopupWindow").addClass("width50Percnt");
					   				    	   $('#rept_bottom_right').addClass("width100Percnt");
					   				    	   $(".promptPopupWindow").addClass("left25Percnt");
					   				       }else if($('#rept_popup > #promptForm > #rept_bottom > #rept_bottom_right').length > 0){
					   					       $(".promptPopupWindow").addClass("width50Percnt");
					   				    	   $('#rept_bottom_right').addClass("width100Percnt");
					   				    	   $(".promptPopupWindow").addClass("left25Percnt");
					   				       }else if($('#rept_popup > #promptForm > #rept_bottom > #rept_bottom_left').length > 0){
					   				    	   $(".promptPopupWindow").addClass("width50Percnt");
					   				    	   $('#rept_bottom_left').addClass("width100Percnt");
					   				    	   $(".promptPopupWindow").addClass("left25Percnt");
					   					   }else{
					   						   $(".promptPopupWindow").addClass("width50Percnt");
					   				    	   $(".promptPopupWindow").addClass("left25Percnt");
					   						   }
								           if ($(window).height() < 960){
						                		 $('.promptPopupWindow').css('top','20%');
							                	 }
								     	   $('#'+REPPROMCONID+'').css('height','auto');	
								     	  if ($('.x-window-body').length > 0){
								     		 $('.x-window-body').css('height','auto');	
							                	 }
								     	 setTimeout(function(){
							           			if($('div.msgBox').length > 0){
							           			 	 document.getElementById('dialog_overlay').style.display = 'block';
											    	 $('.promptPopupWindow').css('z-index','100');
											    	 $('input.msgButton').on('click',function(){
											    		 $('.promptPopupWindow').css('z-index','9993');
											    		 document.getElementById('dialog').style.display = 'none';
														 document.getElementById('dialog_overlay').style.display = 'none';
											    	 });
											    }
							            }, 200);
								     	 hideProgressBar();   
								     	lightScheduleClose(); // close old popup	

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
	 		}else{
	 			//handleDataChangesche("SCHEDULEPROMPTDATA", activeNode.data);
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
				var promptValue2 = promptValue2Val;
				var promptValue3 = promptValue3Val;
				var promptValue4 = promptValue4Val;
				var promptValue5 = promptValue5Val;
				
				var promptValue2Desc = promptValue2DescVal;
				var promptValue3Desc = promptValue3DescVal;
				var promptValue4Desc = promptValue4DescVal;
				var promptValue5Desc = promptValue5DescVal;
				
				var scallingFactor = scallingFactorVal;
				
				if(promptValue2Val.length > 0 && promptValue2DescVal.length > 0 ){
					document.getElementById('hiddtxtpromptValue2').value=promptValue2Val;
					document.getElementById('hiddtxtpromptValue2Desc').value=promptValue2DescVal;
				}				 
				if(promptValue3Val.length > 0 && promptValue3DescVal.length > 0 ){
					document.getElementById('hiddtxtpromptValue3').value=promptValue3Val;
					document.getElementById('hiddtxtpromptValue3Desc').value=promptValue3DescVal;
				}				 
				if(promptValue4Val.length > 0 && promptValue4DescVal.length > 0 ){
					document.getElementById('hiddtxtpromptValue4').value=promptValue4Val;
					document.getElementById('hiddtxtpromptValue4Desc').value=promptValue4DescVal;
				}				 
				if(promptValue5Val.length > 0 && promptValue5DescVal.length > 0 ){
					document.getElementById('hiddtxtpromptValue5').value=promptValue5Val;
					document.getElementById('hiddtxtpromptValue5Desc').value=promptValue5DescVal;
				}
				if(scallingFactorVal.length > 0){
					document.getElementById('hiddtxtScalingfactor').value=scallingFactorVal;
				}				 
				if(document.getElementById('txtscheduleStartDate')){
					scheduleStartDate=document.getElementById('txtscheduleStartDate').value;
					document.getElementById('hiddtxtscheduleStartDate').value=scheduleStartDate;
				}
				if(document.getElementById('txtendDate')){
					scheduleEndDate=document.getElementById('txtendDate').value;
					document.getElementById('hiddtxtendDate').value=scheduleEndDate;
				}
				if(document.getElementById('txtBurstId')){
					burstId=document.getElementById('txtBurstId').value;
					document.getElementById('hiddtxtburstId').value=burstId;
				}
				if(document.getElementById('txtBurstId')){
					burstId=document.getElementById('txtBurstId').value;
					document.getElementById('hiddtxtburstId').value=burstId;
				}
				if(document.getElementById('txtSequenceNo')){
					ScheduleSequence=document.getElementById('txtSequenceNo').value;
					document.getElementById('hiddtxtscheduleSequenceNo').value=ScheduleSequence;
				}
				if(document.getElementById('txtformatType')){
					formatType=document.getElementById('txtformatType').value;
					document.getElementById('hiddtxtformatType').value=formatType;
				}
				if(document.getElementById('txtReportEmptyFlag')){
					blankReportFlag =document.getElementById('txtReportEmptyFlag').value;
					document.getElementById('hiddtxtReportEmptyFlag').value=blankReportFlag;
				}
				if(document.getElementById('txtemailTo')){
					emailTo=document.getElementById('txtemailTo').value;
					document.getElementById('hiddtxtemailTo').value=emailTo;
				}
				if(document.getElementById('txtemailCC')){
					emailCc=document.getElementById('txtemailCC').value;
					document.getElementById('hiddtxtemailCC').value=emailCc;
				}
				if(document.getElementById('txtScheduleType')){
					scheduleType=document.getElementById('txtScheduleType').value;
					document.getElementById('hiddtxtScheduleType').value=scheduleType;
				}
				if($('#txtScheduleStatus').prop('checked')==true){
					scheduleStatus="E";
					document.getElementById('hiddtxtScheduleStatus').value=scheduleStatus;
				}else{
					scheduleStatus="D";
					document.getElementById('hiddtxtScheduleStatus').value=scheduleStatus;
				}		
				if($('#chkburstOption').prop('checked')==true){
					burstFlag="Y";
					document.getElementById('hiddtxtburstFlag').value=burstFlag;
				}else{
					burstFlag="";
					document.getElementById('hiddtxtburstFlag').value=burstFlag;
				}
				if($('#radioNewBurst').attr('checked')){
					newFlag="Y";
					document.getElementById('hidtxtNewRadioflag').value=newFlag;
				}else{
					newFlag="";
					document.getElementById('hidtxtNewRadioflag').value=newFlag;
				}
				if(document.getElementById('lstScheduleOption')){
					ScheduleOption=document.getElementById('lstScheduleOption').value;
					document.getElementById('hiddtxtScheduleOption').value=ScheduleOption;
				}
				if(document.getElementById('txtFTPDetail')){
				   ftpVarName =document.getElementById('txtFTPDetail').value;
				   document.getElementById('hiddtxtFTPDetail').value =ftpVarName;
				}
				
				var queryString='';
				queryString=queryString+'scheduleStartDate='+scheduleStartDate;
				queryString=queryString+'&scheduleEndDate='+scheduleEndDate;
				queryString=queryString+'&formatType='+formatType;
				queryString=queryString+'&emailTo='+emailTo;
				queryString=queryString+'&emailCc='+emailCc;
				queryString=queryString+'&scheduleType='+scheduleType;
				queryString=queryString+'&scheduleStatus='+scheduleStatus; 
				queryString=queryString+'&burstFlag='+burstFlag;
				queryString=queryString+'&burstId='+burstId;
				queryString=queryString+'&newFlag='+newFlag;
				queryString=queryString+'&scheduleSequenceNo='+ScheduleSequence; 
				queryString=queryString+'&scallingFactor='+scallingFactor; 
		        queryString = queryString+'&reportId='+ activeNode.data.reportid;
		        queryString = queryString+'&newRecord='+ NewRecord;
		        queryString = queryString+'&blankReportFlag='+ blankReportFlag;
		        queryString = queryString+'&scheduleOption='+ ScheduleOption;
		        if(ScheduleOption =="F")
		        queryString = queryString+'&ftpVarName='+ ftpVarName;
		        if(ajx_req1){
				  	ajx_req1.abort();
			   	}
			    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1=$.ajax({
					     	url: "SchduleReportSuccessPopup.html?" + queryString,
			                type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
			                async: false,
			                cache: false,
						    beforeSend: function (){
						     		showProgressBar();							     			
					    	 },complete: function (){
					      			 hideProgressBar();
						      			var promptValue2DescValXt =document.getElementById('hiddtxtpromptValue2Desc').value;
						      			var promptValue3DescValXt =document.getElementById('hiddtxtpromptValue3Desc').value;
						      			var promptValue4DescValXt =document.getElementById('hiddtxtpromptValue4Desc').value;
						      			var promptValue5DescValXt =document.getElementById('hiddtxtpromptValue5Desc').value;
						      			var promptValue6DescValXt =document.getElementById('hiddtxtpromptValue6Desc').value;
						      			var PromptCountVal = document.getElementById('hiddtxtPromptCount').value;
						      			
					          		   //scaling factor show/hide
							            if (activeNode.data.reporttype == 'L'){		            	 
							                $("#scalingFactorTable").css('display', 'none');
							            }else{		           		
							                $("#scalingFactorTable").css('display', 'block'); 
							            }
							            $('#cancel').on('click', function (){
											document.getElementById('hiddtxtscheduleStartDate').value = ""; 
											document.getElementById('hiddtxtendDate').value = ""; 
											document.getElementById('hiddtxtformatType').value = "";
											document.getElementById('hiddtxtReportEmptyFlag').value = "";
											document.getElementById('hiddtxtemailTo').value = "";  
											document.getElementById('hiddtxtemailCC').value = ""; 
											document.getElementById('hiddtxtScheduleType').value = "";
											document.getElementById('hiddtxtburstFlag').value = "";
											document.getElementById('hiddtxtburstId').value="";
											document.getElementById('hidtxtNewRadioflag').value="";
											document.getElementById('hiddtxtFTPDetail').value="";
											document.getElementById('hiddtxtScheduleOption').value="";
											
											document.getElementById('hiddtxtpromptValue2').value = "";
									        document.getElementById('hiddtxtpromptValue3').value = "";
									        document.getElementById('hiddtxtpromptValue4').value = "";
									        document.getElementById('hiddtxtpromptValue5').value = "";										
											document.getElementById('hiddtxtpromptValue2Desc').value = "";
									        document.getElementById('hiddtxtpromptValue3Desc').value = "";
									        document.getElementById('hiddtxtpromptValue4Desc').value = "";
									        document.getElementById('hiddtxtpromptValue5Desc').value = "";
									        document.getElementById('hiddtxtScalingfactor').value = "1";
									        
							            });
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

		    }// end if
		    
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
function fnBurstId(txtBurstId, txtBurstIdDesc, title) {	
	var reportId = document.getElementById('txtReportId').value;
	var query = "SELECT DISTINCT concat(BURST_ID,'-',BURSTID_DESCRIPTION) AS BURST_ID,(Select concat(REPORT_ID,'-', REPORT_DESCRIPTION) from report_Suite where Report_id='"+reportId+"') DESCRIPTION FROM RS_BURST_ID WHERE RSB_STATUS = 0"
	if (stringHasValue(reportId) && <%=burstCnt%> >0) {
		query = query + " AND REPORT_ID LIKE ___" + reportId + "---! ";
	}
	query = query + " ORDER BY BURST_ID";
	fnQueryString(txtBurstId, '', txtBurstIdDesc,
			"<message:message code='burstId'/>",
			"<message:message code='description'/>",'', title, query, 2,
			'REPORT_ID');
}
function disableKeyFields(v){}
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
	queryString = $("#frmScheduleReport").serialize();	
   	
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'ScheduleReportSequenceList.html?'+queryString,
		 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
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
			if(document.getElementById('chkburstOption').checked && !stringHasValue(document.getElementById('txtBurstId').value)){
				$.msgBox({
				    title:"<message:message code='burstId' javaScriptEscape='true' />",
				    content:"<message:message code='alertPleaseEnterValuefor' javaScriptEscape='true' /><message:message code='burstId' javaScriptEscape='true' />",
				    type:"error",
				    afterClose: function() {document.getElementById('txtBurstId').focus();}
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
$(".burst").change(function () {
	if ($("#radioNewBurst").attr("checked")) {
		$("#radioNewBurst").val("Y");
		$(".firstTbody tr:eq(1)").attr('class','SeqPopReport');
		$(".msgEmailId").css('display','inline-block'); 
		$("#txtemailTo").css('display','inline-block');
		$('#txtBurstId').removeAttr("disabled");
		 if (document.getElementById('chkburstOption').checked == true && $("#radioNewBurst").val() =="Y" ){
			 $('#txtBurstId').attr("disabled",false);
		      $("#txtemailTo").attr("disabled",true);
		 }else{
			 $('#txtBurstId').attr("disabled",true);
			 $("#txtemailTo").attr("disabled",false);
			 }
	}else {
	        	$("#radioNewBurst").val("N");
	    		$(".firstTbody tr:eq(1)").removeAttr('class');
	    		document.getElementById('txtSequenceNo').value ="-1";
	    		$('#txtSequenceNo').chosen().trigger("liszt:updated");
	    		 if (document.getElementById('chkburstOption').checked ==false ){
	    			 $('#txtBurstId').attr("disabled",true);
	    		      $("#txtemailTo").attr("disabled",false);
	    		 }
	        }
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
function burstCheck(){
  if (document.getElementById('radioNewBurst').value =="Y" && document.getElementById('chkburstOption').checked) 
  {  
	  $('#txtBurstId').attr("disabled",false);
	  $('#txtemailTo').attr("disabled",true);
	  $('.magimgbusrt').css("display","inline-block");
    }else{
		  if(document.getElementById('radioNewBurst').value =="N" && document.getElementById('chkburstOption').checked ==false){
		  $('#txtBurstId').attr("disabled",true);
		  $('.magimgbusrt').css("display","none");
		  $('#txtemailTo').attr("disabled",false);

		 }else if(document.getElementById('radioNewBurst').value =="on" && document.getElementById('chkburstOption').checked ==false){
				  $('#txtBurstId').attr("disabled",true);
				  $('#txtemailTo').attr("disabled",false);
				  $('.magimgbusrt').css("display","none");
				  $('#txtBurstId').val("");
				  
		 }else if(document.getElementById('radioNewBurst').value =="on" && document.getElementById('chkburstOption').checked ==true){
					  $('#txtBurstId').attr("disabled",false);
					  $('#txtemailTo').attr("disabled",true);
					  $('.magimgbusrt').css("display","inline-block");
					  }
			  if(document.getElementById('radioNewBurst').value =="Y"){
			  $('#txtemailTo').removeAttr("disabled");
			  $('#txtBurstId').attr("disabled",true);
			  $('.magimgbusrt').css("display","none");
			  
				  }else if(document.getElementById('radioNewBurst').value =="N" && document.getElementById('chkburstOption').checked){
						  $('#txtBurstId').removeAttr("disabled");
						  $('#txtemailTo').attr("disabled",true);
				        }else if(document.getElementById('radioNewBurst').value =="N" && document.getElementById('chkburstOption').checked ==false){
							$('#txtBurstId').attr("disabled",true);
							  $('#txtemailTo').removeAttr("disabled");
							  $('.magimgbusrt').css("display","none");
						}
				  }
 }
function validateEmailCC(field) {
	    var regex = /^[a-zA-Z0-9._-]+@[a-zA-Z0-9.-]+\.[a-zA-Z]{2,5}$/;
	    return (regex.test(field)) ? true : false;
}
function fnRevDragPopUp(){
	var w=$('#center').parent().width();
	var aw=(w-450)/2;
	$('.white_overlaycontentFTP').css('left',aw);
	$('.white_overlaycontentFTP').css('right',aw);
	$('.white_overlaycontentFTP').css('top','');
	$('.white_overlaycontentFTP').removeClass("top");
}
function fnScheduleOption(Obj){
	 var schedulevalue  =Obj.value;
	 if(schedulevalue =="F"){
		 $('#FTPCredntial').css('display','Block');
		 $('#imgFTPConnectivityDetails').css('display','inline-block');
		 $('#popImgFTPConnectivityDetails').css('display','inline-block');
		 $('#txtemailTo').prop('disabled', true);
		 $('#txtemailCC').prop('disabled', true);
	 }else{
		 $('#FTPCredntial').css('display','None');
		 $('#imgFTPConnectivityDetails').css('display','none');
		 $('#popImgFTPConnectivityDetails').css('display','none');
		 $('#txtemailTo').prop('disabled', false);
		 $('#txtemailCC').prop('disabled', false);
	 }
}
function fnFTPConnectivityDetailsPop(){
	var queryString='';
		queryString = $("#frmSelfBIScheduleReport").serialize();
		queryString=queryString+'&ftpVarName='+$('#txtFTPDetail').val();
		
	if(ajx_req1){
	   ajx_req1.abort();
	}
	fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'FTPCredentialDetailPopup.html',
		type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		cache: false,
		data: queryString,
		beforeSend: function (){
 	  		document.getElementById('lightcontentFTP').style.display='none';
			document.getElementById('fadecontentFTP').style.display='none';	
			showProgressBar();
		},complete: function (){
			hideProgressBar();
			document.getElementById('lightcontentFTP').style.display='block';
			document.getElementById('fadecontentFTP').style.display='block';
			var ftpDetail =document.getElementById('txtFTPDetail').value;
			if(stringHasValue(ftpDetail)){
			document.getElementById('txtFTPVarName').value =document.getElementById('txtFTPDetail').value;
			$('#txtFTPVarName').prop('readonly',true);
			}else{
			 $('#txtFTPVarName').prop('readonly',false);
			}
			$('body').append('<div id="commonFTPOverlay"></div>');
		},success: function(output) {
			if(output!="" && output!="0"){
				$('#lightcontentFTP').html(output);
	               $("#lightcontentFTP" ).draggable({
				        containment: "body",
				        cursor: "move",
				        handle:".wowwindow-controlbar"
					});
			}else{
				$('#fadecontentFTP').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/></p>');
				 $("#lightcontentFTP" ).draggable({
				        containment: "body",
				        cursor: "move",
				        handle:".wowwindow-controlbar"
					});
			}
		}
	});
}
function fnFTPHashVariables(target1,Desc,title){
	var valTarget1 = document.getElementById(target1).value;
	    	var query = "select VARIABLE_NAME from VISION_DYNAMIC_HASH_VAR WHERE VARIABLE_TYPE=2 AND SCRIPT_TYPE='FTPSCRIPT' AND VARIABLE_STATUS = 0 "
				if(stringHasValue(valTarget1)){
					query =  query+" AND VARIABLE_NAME LIKE ___"+valTarget1+"---! ";
				}
				query = query + " ORDER BY VARIABLE_NAME";
				fnQueryString(target1, '', '', "<message:message code='variable'/> <message:message code='name'/>", '', '', title, query, 1,"VARIABLE_NAME");
}
</script>
 
 
<div class="wowwindow-controlbar">
	<div class="close" style="cursor:pointer;margin-top:5px;" onClick="lightScheduleClose();"></div>	
	<div class="wowwindow-title"><%=scheduleReportVb.getReportId()%>  </div>
</div>
<div class="slidingDivSelection" style="display: block; background-color: #fff; height: auto; width: 100%; border:none !important;padding-bottom:0px !important;">

<form name="frmScheduleReport" method="POST" id="frmScheduleReport">
 <div style="margin:0px 5px 10px 5px; width:96.5%; margin:0px auto; border:1px solid #ccc; padding:5px 5px 50px 5px;">
 	 <input type="hidden" id="hiddVisonUserId" name="hiddVisonUserId" value=""  autocomplete="off">
 	 <input type="hidden" id="txtformatType" name="hiddtxtformatType" value=""  autocomplete="off">
 	 <input type="hidden" id="hiddtxtpromptValue1" name="hiddtxtpromptValue1" value=""  autocomplete="off">
 	 <input type="hidden" id="hiddtxtpromptValue1Desc" name="hiddtxtpromptValue1Desc" value=""  autocomplete="off">
 	 <input type="hidden" id="txtReportEmptyFlag" name="hiddtxtReportEmptyFlag" value=""  autocomplete="off">
 	 <input type="hidden" id="txtReportId" name="hiddtxtReportId" value="<%=scheduleReportVb.getReportId()%>"  autocomplete="off"> 
 	 <input type="hidden" id="txtReportId" name="reportId" value="<%=scheduleReportVb.getReportId()%>"  autocomplete="off">
 	 <input type="hidden" id="txtUserId" name="userId" value="<%=scheduleReportVb.getUserId()%>"  autocomplete="off">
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
	<td colspan="2" id="tdID"><select class='chosen-select' name="scheduleSequenceNo" id="txtSequenceNo" onchange="fnSequenceListQuery('txtSequenceNo');" size=5 style="width: 150px;" >
					<option selected='selected' value="-1"><message:message code="select" /></option>
			         <% for(ScheduleReportVb scheduleReportListVb: rsSequenceList){
						if (scheduleReportListVb.getScheduleSequenceNo().equalsIgnoreCase(scheduleReportVb.getScheduleSequenceNo())){%>
						<option Selected value = "<%=scheduleReportListVb.getScheduleSequenceNo()%>" ><%=scheduleReportListVb.getScheduleSequenceNo()%></option>
					<%}else{%>
						<option value = "<%=scheduleReportListVb.getScheduleSequenceNo()%>" >  <%=scheduleReportListVb.getScheduleSequenceNo()%></option>
					<%}}%>
		</select>
		 </td>	
  </tr>		 
		<tr>
			<td id="tdID" nowrap><message:message code="scheduleStatus" />&nbsp;<span style="color:red;">*</span></td>
			 <td  colspan="2" id="tdID" >
				<input checked type="checkbox" name="checkbox" name="scheduleStatus" id="txtScheduleStatus" style="margin-left: 4px;"> 
				<input  type="hidden" name="newRecord" id="htxtnewflag" value=""> 
			</td>
		</tr>
		<tr>
			<td nowrap id="tdID"><message:message code="scheduleType" />&nbsp;<span style="color:red;">*</span></td>
			 <td colspan="2" id="tdID">
				<select class='chosen-select' name="scheduleType" id="txtScheduleType" style="width:180px;">
				<option value="-1"><message:message code="select" /></option>
				<option <% if("A".equalsIgnoreCase(scheduleReportVb.getScheduleType())){%> <% }%> value="A"><message:message code="ADHOC" /></option>
				<option <% if("H".equalsIgnoreCase(scheduleReportVb.getScheduleType())){%> <% }%> value="H"><message:message code="hourly" /></option>
				<option <% if("D".equalsIgnoreCase(scheduleReportVb.getScheduleType())){%> <% }%> value="D"><message:message code="daily" /></option>
				<option <% if("W".equalsIgnoreCase(scheduleReportVb.getScheduleType())){%> <% }%> value="W"><message:message code="weekly" /></option>
				<option <% if("M".equalsIgnoreCase(scheduleReportVb.getScheduleType())){%> <% }%> value="M"><message:message code="monthly" /></option>
				</select>
			</td>
		</tr>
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
			<td nowrap id="tdID"> <message:message code="emptyReportFlag" /> &nbsp;<span style="color:red;">*</span></td>
			<td colspan="2" id="tdID" class="clsEmptyReportFlagTD">	
				<label for="emptyReportFlag" id="lblEmptyReportFlag" style="margin-right:10px;">
					<input type="checkbox" name="checkbox" name="EmptyReportFlag" id="chkEmptyReportFlag" onClick="fnEmptyReportFlagClick(this);" onChange="fnEmptyReportFlagClick(this)" value="Y" style="margin-right:5px;">
				</label>
				<label for="PDF" id="lblPDF" style="margin-left:28px;">
					<input type="checkbox" name="checkbox" name="burstOption" id="chkburstOption" onclick="burstCheck()"; value="" style="margin-right: 5px;"><label for="chkburstOption" style="margin-right:80px;"><message:message code="burstflag" /></label></>
				</label> 	
			 <label for="txtburstId" id="labeltxtburstId"><message:message code="burstId" /></label>
				<input class=" x-form-text x-form-field" type="text" autocomplete="off" name="burstId" style="width: 192px;text-transform:UpperCase;margin-left: 1%;"
				maxlength="12" id="txtBurstId" value="<%=ValidationUtil.isValid(scheduleReportVb.getBurstId())? scheduleReportVb.getBurstId():""%>" onkeypress="return fnEnterAlphaNumber(event, this);"
				onkeyup="return fnEnterAlphaNumber(event, this);" onblur="fnEnterAlphaNumber(event, this);"> <img
				src="images/nav_screen_23.png" class='magimgbusrt' id='imgReport' onclick="fnBurstId('txtBurstId','','<message:message code='burstId' />')" /> 
			</td>
		</tr>
		<tr>
						<%-- <td nowrap id="tdID">Schedule Option</td>
						<td id="tdID"><select name="scheduleOption"
							id="lstScheduleOption" style="width: 180px;"
							class='chosen-select' onChange="fnScheduleOption(this)">
								<option value="-1"><message:message code="select" /></option>
								<option value="E">E-Mail</option>
								<option value="F">Folder</option>
						</select></td> --%>
						<td nowrap id="FTPCredntial"><label
							style="font-size: 11px !important;">FTP Credential</label> <input
							class="x-form-text x-form-field" type="text" name="ftpVarName"
							id="txtFTPDetail" class="txt"
							value="<%=ValidationUtil.isValid(scheduleReportVb.getFtpVarName())
					? scheduleReportVb.getFtpVarName()
					: ""%>"
							style="border-radius: 4px !important;width:180px;text-transform: uppercase;"/>
							<img src="images/nav_screen_23.png"
							id="imgFTPConnectivityDetails" class="magimg"
							onclick="fnFTPHashVariables('txtFTPDetail','','FTP Variables');fnRevDragPopUp()">
							<img src="images/Macro_Variable.png"
							id="popImgFTPConnectivityDetails" class="magMacrovariable"
							style="cursor: pointer;"
							onclick="fnFTPConnectivityDetailsPop();fnRevDragPopUp()"></td>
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
				<textarea name="emailCC" id="txtemailCC" rows="4" cols="86" onblur="EmailccValid()"></textarea>
				<div style="width:96.8%; height:20px; display:none;" id="hiddenEmailcc" name="hiddenEmailcc"></div>			
				<div style="margin-top:10px">Note : Use ; to add multiple Email Ids.  </div>   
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
						       <a href="#" class="button next" title="Next" onclick="nextClickHandler();">Next</a> 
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
 <div id="lightcontentreview" class="white_overlaycontentreview" style="z-index: 27 !important;">
		<div class="wowwindow-controlbar">
			<div onclick="lightclosereview();" title="<message:message code="clickToClose"/>" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
			<span class="wowwindow-title"><message:message code="burstId" />&nbsp;&nbsp; <message:message code='review' /></span>
		</div>
		<div class="slidingDivreview" style="display: block;background-color:#000;height:500px;width:560px;">
		</div>
	</div>
	<div id="fadecontentreview" class="black_overlaycontentreview"></div>
	<div id="lightcontent" class="white_overlaycontent">
	<div class="wowwindow-controlbar">
		<div onclick="lightScheduleClose();" title="<message:message code="clickToClose"/>" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
		<div id="show_hide" title="<message:message code="clickToMinimize"/>" style="margin-top:5px;cursor:pointer;" class="x-tool x-tool-toggle "></div>
		<span class="wowwindow-title"><message:message code="burstId" />&nbsp;&nbsp; <message:message code="query" /></span>
	</div>
	<div class="slidingDiv" style="display: block;background-color:#000;height:500px;width:560px;">
	</div>
</div>
<div id="fadecontent" class="black_overlaycontent"></div>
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