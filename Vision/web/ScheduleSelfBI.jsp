<%@page import="com.vision.util.Constants"%>
<%@page import="com.vision.authentication.SessionContextHolder"%>
<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@page import="com.vision.vb.VcReportGenerationVb"%>
<%@page import="com.vision.util.ValidationUtil"%>
<%@page	import="com.crystaldecisions.sdk.occa.report.definition.IObjectFormat"%>
<%@page import="com.vision.util.CommonUtils"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<%@taglib uri="http://www.springframework.org/tags" prefix="message"%>
<%@page import="com.vision.vb.VisionUsersVb"%> 
<%@page import="com.vision.vb.VcReportGenerationVb"%>
<%@page import="com.vision.vb.ReportsWriterVb"%>
<%@include file="MagnifierFunction.jsp"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<script type="text/javascript" src="js/wickedpicker.js"></script>
<link rel="stylesheet" href="css/wickedpicker.css">
<link href="css/jquery.cleditor.css" rel="stylesheet" type="text/css" />
<script src="js/jquery.cleditor.min.js" type="text/javascript"></script>
<script src="js/jquery.cleditor.js" type="text/javascript"></script>
<script type="text/javascript" src="js/StringUtils.js"></script>
<%
	VisionUsersVb visionUsersVb = SessionContextHolder.getContext();
	String actionType = "Clear";
	ExceptionCode exceptionCode = null;
	VcReportGenerationVb vcReportGenerationVb = new VcReportGenerationVb();
	ArrayList<VcReportGenerationVb> rsSequenceList = null;
	ArrayList<VcReportGenerationVb> sequencedListLst = new ArrayList<VcReportGenerationVb>();
	ArrayList<VcReportGenerationVb> scheduledList = new ArrayList<VcReportGenerationVb>();
	ArrayList<AlphaSubTabVb> conTypeArrayC = null;
	ArrayList<AlphaSubTabVb> dbTypeArrayC = null;
	List<Object[]> prompArryLst = new ArrayList<Object[]>();
	Object[] hashVariable = null;
	String recordType = "New";
	Object[] hashDisplayVar = null;
	Object[] hashValue = null;
	String strResult = "";
	String strSeverity = "S";
	int burstCnt = 0;
	int rsCount = 0;

	AlphaSubTabVb vObjAlphaTab = new AlphaSubTabVb();
	HttpSession httpses = request.getSession();
	ArrayList arrListReadinessScriptType = null;
	ArrayList arrListRssNextScheduleType = null;
	ArrayList arrListRssStatus = null;
	NumSubTabVb vObjNumTab   = null;
	ArrayList<AlphaSubTabVb> arrListXlExportType = new ArrayList<AlphaSubTabVb>(); 
	ArrayList<AlphaSubTabVb> reportControl1AC = new ArrayList<AlphaSubTabVb>();
	ArrayList<AlphaSubTabVb> reportControl2AC = new ArrayList<AlphaSubTabVb>();
	ArrayList<AlphaSubTabVb> rssFrequencyAC = new ArrayList<AlphaSubTabVb>();
	ArrayList<AlphaSubTabVb> arrListTimeZone = new ArrayList<AlphaSubTabVb>();
	ArrayList<NumSubTabVb> arrListStatus = new ArrayList<NumSubTabVb>();
	String defaultCountry = "";
	List<VcReportGenerationVb> scheduledReportsLst = (List<VcReportGenerationVb>) request.getAttribute("Scheduledlist");
	if (httpses.getAttribute("pageLoadValues") != null) {
		List list = (ArrayList) httpses.getAttribute("pageLoadValues");
		if (list != null && list.size() > 0) {
			arrListXlExportType = (ArrayList) list.get(5);
			reportControl1AC = (ArrayList) list.get(1);
			reportControl2AC = (ArrayList) list.get(2);
			arrListReadinessScriptType = (ArrayList) list.get(3);
			arrListRssNextScheduleType = (ArrayList) list.get(4);
			arrListRssStatus = (ArrayList) list.get(6);
			rssFrequencyAC = (ArrayList) list.get(7);
			arrListTimeZone = (ArrayList) list.get(8);
			arrListStatus = (ArrayList) list.get(9);
			defaultCountry = (String)list.get(10);
			conTypeArrayC = (ArrayList) list.get(11);
			dbTypeArrayC = (ArrayList) list.get(12);
		}
	}
	if (request.getAttribute("ScheduleReportException") != null) {
		exceptionCode = (ExceptionCode)request.getAttribute("ScheduleReportException");
		vcReportGenerationVb = (VcReportGenerationVb) exceptionCode.getOtherInfo();
		sequencedListLst = (ArrayList) exceptionCode.getResponse();
		actionType = exceptionCode.getActionType();
		strResult = exceptionCode.getErrorMsg();
		strResult = strResult.replace("'", "");
		strResult = strResult.replace('"', ' ');
		strResult = strResult.replaceAll("  ", "");
		strResult = strResult.trim();
		if(exceptionCode.getErrorCode() == Constants.SUCCESSFUL_OPERATION){
			strSeverity = "S";
		}else{
			strSeverity = "F";
			if(strResult.indexOf("]; ORA-")>0)
				strResult = strResult.substring(0, strResult.indexOf("]; ORA-"));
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
	if("Y".equalsIgnoreCase(vcReportGenerationVb.getNewFlag())){
		recordType = "New";
		vcReportGenerationVb.setVisionId(visionUsersVb.getVisionId());
		vcReportGenerationVb.setMakerName(visionUsersVb.getUserName());
	}else{
		recordType = "Old";
	}
	// for emaiTO 
	String ScheduleType = "";
	String EmailToVar = "";
	String EmailCcVar = "";
	String EmailBccVar = "";
	String EmailFccVar = "";
	String EndDateVar = "";
	String promptValue1 = "";
	String promptValue2 = "";
	String promptValue3 = "";
	String promptValue4 = "";
	String promptValue5 = "";
	String promptValue6 = "";
	String promptValue1Desc = "";
	String promptValue2Desc = "";
	String promptValue3Desc = "";
	String promptValue4Desc = "";
	String promptValue5Desc = "";
	String promptValue6Desc = "";
	String scallingFactorVal = "";

	// for emaiTO
	if (!ValidationUtil.isValid(vcReportGenerationVb.getRssFrequency())) {
		ScheduleType = "";
	} else {
		ScheduleType = vcReportGenerationVb.getRssFrequency();
	}
	if (vcReportGenerationVb.getScheduleEndDate() == "" || vcReportGenerationVb.getScheduleEndDate() == null) {
		EndDateVar = "";
	} else {
		EndDateVar = vcReportGenerationVb.getScheduleEndDate();
	}
	if (vcReportGenerationVb.getEmailCc() == "" || vcReportGenerationVb.getEmailCc() == null) {
		EmailCcVar = "";
	} else {
		EmailCcVar = vcReportGenerationVb.getEmailCc();
	}
	if (ValidationUtil.isValid(vcReportGenerationVb.getEmailBcc())) {
		EmailBccVar = "";
	} else {
		EmailBccVar = vcReportGenerationVb.getEmailBcc();
	}
	if (ValidationUtil.isValid(vcReportGenerationVb.getEmailFcc())) {
		EmailFccVar = "";
	} else {
		EmailFccVar = vcReportGenerationVb.getEmailFcc();
	}
	if (ValidationUtil.isValid(vcReportGenerationVb.getEmailTo())) {
		EmailToVar = vcReportGenerationVb.getEmailTo();
	} else {
		EmailToVar = visionUsersVb.getUserEmailId();
	}
	if (vcReportGenerationVb.getScallingFactor() != "" || vcReportGenerationVb.getScallingFactor() != null) {
		scallingFactorVal = vcReportGenerationVb.getScallingFactor();
	}
	if (vcReportGenerationVb.getPromptValue1() == "" || vcReportGenerationVb.getPromptValue1() == null) {
		promptValue1 = "";
	} else {
		promptValue1 = vcReportGenerationVb.getPromptValue1();
	}
	if (vcReportGenerationVb.getPromptValue2() == "" || vcReportGenerationVb.getPromptValue2() == null) {
		promptValue2 = "";
	} else {
		promptValue2 = vcReportGenerationVb.getPromptValue2();
	}
	if (vcReportGenerationVb.getPromptValue3() == "" || vcReportGenerationVb.getPromptValue3() == null) {
		promptValue3 = "";
	} else {
		promptValue3 = vcReportGenerationVb.getPromptValue3();
	}

	if (vcReportGenerationVb.getPromptValue4() == "" || vcReportGenerationVb.getPromptValue4() == null) {
		promptValue4 = "";
	} else {
		promptValue4 = vcReportGenerationVb.getPromptValue4();
	}
	if (vcReportGenerationVb.getPromptValue5() == "" || vcReportGenerationVb.getPromptValue5() == null) {
		promptValue5 = "";
	} else {
		promptValue5 = vcReportGenerationVb.getPromptValue5();
	}
	if (vcReportGenerationVb.getPromptValue6() == "" || vcReportGenerationVb.getPromptValue6() == null) {
		promptValue6 = "";
	} else {
		promptValue6 = vcReportGenerationVb.getPromptValue5();
	}
	if (vcReportGenerationVb.getPromptValue1Desc() != ""
			|| vcReportGenerationVb.getPromptValue1Desc() != null) {
		promptValue1Desc = vcReportGenerationVb.getPromptValue1Desc();
	}
	if (vcReportGenerationVb.getPromptValue2Desc() != ""
			|| vcReportGenerationVb.getPromptValue2Desc() != null) {
		promptValue2Desc = vcReportGenerationVb.getPromptValue2Desc();
	}
	if (vcReportGenerationVb.getPromptValue3Desc() != ""
			|| vcReportGenerationVb.getPromptValue3Desc() != null) {
		promptValue3Desc = vcReportGenerationVb.getPromptValue3Desc();
	}

	if (vcReportGenerationVb.getPromptValue4Desc() != ""
			|| vcReportGenerationVb.getPromptValue4Desc() != null) {
		promptValue4Desc = vcReportGenerationVb.getPromptValue4Desc();
	}

	if (vcReportGenerationVb.getPromptValue5Desc() != ""
			|| vcReportGenerationVb.getPromptValue5Desc() != null) {
		promptValue5Desc = vcReportGenerationVb.getPromptValue5Desc();
	}
	if (vcReportGenerationVb.getPromptValue6Desc() != ""
			|| vcReportGenerationVb.getPromptValue6Desc() != null) {
		promptValue6Desc = vcReportGenerationVb.getPromptValue6Desc();
	}
	
	Boolean changeUser = false;
	if(visionUsersVb.getUserGroupProfile().contains("SUPERADMIN-SUPERADMIN")){
		changeUser = true;
	}
	
%>
<script>
var dbStatus = '<%=vcReportGenerationVb.getDbStatus()%>';
screenVerificationReqd = '<%=vcReportGenerationVb.isVerificationRequired()%>';
actionType = '<%=actionType%>';
recordMaker = '<%=vcReportGenerationVb.getMaker()%>';
recordIndicator = '<%=vcReportGenerationVb.getRecordIndicator()%>';
actionSeverity = '<%=strSeverity%>';
var email= '<%=visionUsersVb.getUserEmailId()%>';
var scheduleTyp= '<%=vcReportGenerationVb.getRssFrequency()%>';
var formatTyp= '<%=vcReportGenerationVb.getFormatType()%>';
var varEmptyReportFlag= '<%=vcReportGenerationVb.getBlankReportFlag()%>';
var ScheduleSts= '<%=vcReportGenerationVb.getScheduleStatus()%>';
var scallingFactorVal= '<%=scallingFactorVal%>';
var reportScheduleBurstFlag = '<%=vcReportGenerationVb.getBurstFlag()%>';
var scheduleOption ='<%=vcReportGenerationVb.getScheduleOption()%>';
var ScheduleStartDate= '<%=vcReportGenerationVb.getScheduleStartDate()%>';
var nextScheduleDate = '<%=vcReportGenerationVb.getNextScheduleDate()%>';
var prevScheduleDate = '<%=vcReportGenerationVb.getPrevScheduleDate()%>';
var ScheduleEndDate= '<%=EndDateVar%>';
if (stringHasValue(ScheduleStartDate)){
	ScheduleStartDate = ScheduleStartDate.substring(0,16); 
	document.getElementById('txtscheduleStartDate').value = ScheduleStartDate;
}
if (stringHasValue(nextScheduleDate)){
	nextScheduleDate = nextScheduleDate.substring(0,16);
	document.getElementById('txtNextScheduleDate').value = nextScheduleDate;
}
if (stringHasValue(prevScheduleDate)){
	prevScheduleDate = prevScheduleDate.substring(0,16);
	document.getElementById('txtPrevScheduleDate').value = prevScheduleDate;
}
  
if (stringHasValue(ScheduleEndDate)){
	ScheduleEndDate = ScheduleEndDate.substring(0,16);
	document.getElementById('txtendDate').value = ScheduleEndDate;
}
$(".viewData").click(function () {
    // Set the effect type
    var effect = 'slide';
    // Set the options for the effect type chosen
    var options = { direction: 'left'};
    // Set the duration (default: 400 milliseconds)
    var duration = 500;
    $(this).find('img').toggle();
    $('#leftDiv').toggle(effect, options, duration);
    if($('#leftDiv').css('display')!='none'){
    	stable.fnAdjustColumnSizing(false);
		var t = setTimeout(function () { stable.fnAdjustColumnSizing(false);}, 100);
	}
});

var EmailCcVar= '<%=EmailCcVar%>'; 
	EmailCcVar=EmailCcVar.replace(/\s/g, ''); 
$('#txtemailCC').append(EmailCcVar); 

var EmailBccVar= '<%=EmailBccVar%>'; 
EmailBccVar=EmailBccVar.replace(/\s/g, ''); 
$('#txtEmailBcc').append(EmailBccVar);

var EmailFccVar= '<%=EmailFccVar%>'; 
EmailFccVar=EmailFccVar.replace(/\s/g, ''); 
$('#txtEmailFcc').append(EmailFccVar);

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

function lightcloseSelfBI(operation){
	if((operation == 'Query') || (actionType == 'Modify' && actionSeverity == 'S')){
		$('body > #commonOverlay').remove();
	 	if($('#commonFTPOverlay').length)
	 		$('body > #commonFTPOverlay').remove();
		document.getElementById('lightcontentSelection').style.display='none';
	 	document.getElementById('fadecontentSelection').style.display='none';
	 	//document.getElementById('lightcontentQueryPropmtPop').style.display='none';
	 	$('.slidingDivSelection').html('');
	 	$('body > #commonOverlay').remove();	
	}else{
		//document.getElementById('lightcontentQueryPropmtPop').style.display='none';
	}
}
function fnAdjustDivSize(){
	var slideDheight = $('.slidingDivSelection').height();
	$('#rightDiv').css('height',(slideDheight - 10)+"px");
	$('#leftDiv').css('height',(slideDheight - 10)+"px");
	var leftDivH = $('#leftDiv').height(); 
	stable=$('#leftDiv > .display').dataTable( {
 		"scrollY": (leftDivH-55)+"px",
	 		"scrollCollapse": true,
	 		"paging": false,
	 		"searching": false,
	 		"info": false,
	 		"ordering": false,
	 		"destroy": false
	});
	stable.fnAdjustColumnSizing(false);
	var t = setTimeout(function () { stable.fnAdjustColumnSizing(false);}, 100);
}
$(document).ready(function() {
	 setTimeout(function(){fnAdjustDivSize();},100);
	var defaultCountry = '<%=defaultCountry%>';
	if(actionType == "Clear"){
		$('#lstTimeZoneCountryCode').val(defaultCountry);
		$('#lstTimeZoneCountryCode').trigger("liszt:updated");
	}
	
	var changeUser = <%=changeUser%>;
	if(changeUser == false){
		$('#txtVisionId').attr('readonly','readonly');
		$('#imgVisionId').css('display','none');
	}else{
		$('#txtVisionId').removeAttr('readonly');
		$('#imgVisionId').css('display','inline-block');
	}		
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
    $('#chkExcel').prop('checked', false);
    $('#chkHtml').prop('checked', false);
    $('#chkPdf').prop('checked', false);
    if(frmType=="D"){
        $('#lblCSV').css('display','none');
        $('#lblExcel').css('display','none');
        $('#lblHtml').css('display','none');
        $('#lblPDF').css('display','inline-block');
    }else if(frmType=="L"){
        $('#lblCSV').css('display','inline-block');
        $('#lblExcel').css('display','inline-block');
        $('#lblHtml').css('display','inline-block');
        $('#lblPDF').css('display','none');
    }else{  
        $('#lblCSV').css('display','inline-block');
        $('#lblExcel').css('display','inline-block');
        $('#lblHtml').css('display','inline-block');
        $('#lblPDF').css('display','inline-block');
    }
    var formatTypArrayList = formatTyp.split('-');
    for(i = 0; i < formatTypArrayList.length; i++){
   	   if(formatTypArrayList[i]=="C"){
   		    $('#chkCSV').prop('checked', true);
   		}else if(formatTypArrayList[i]=="E"){
   			$('#chkExcel').prop('checked', true);
   		}else if(formatTypArrayList[i]=="P"){
   			$('#chkPdf').prop('checked', true);
   		}else if(formatTypArrayList[i]=="H"){
   			$('#chkHtml').prop('checked', true);
   		}
    }
    document.getElementById('txtformatType').value = formatTyp;
 	
    setTimeout(function(){
    	formatTypArrayList=[];
    	 formatTyp ="";
    },300);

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
	
	$('#txtNextScheduleDate').datepick({
		dateFormat:"dd-mm-yyyy",
		 onSelect: function( dateText, instance ) {
			var str = document.getElementById("nextTimeValidate").value;
			var res = str.substring(2,4);
			var r=str.charAt(2) ;
			if(str .length >=2 && r!=":"){
				var res1 = str.substring(0, 2);
				document.getElementById("nextTimeValidate").value=res1 +":" +res;
			}else{
				document.getElementById("nextTimeValidate").value=str;
			}
			if(str.length<4){
				document.getElementById("nextTimeValidate").value="00:00";
			}
			sessionStorage.setItem("nextTimeValidate","");
			sessionStorage.setItem("nextTimeValidate",document.getElementById("nextTimeValidate").value);		
			var timRegX = /^(\d{1,2}):(\d{2})?$/;
			var t=document.getElementById("nextTimeValidate").value;		
			var timArr = t.match(timRegX);
			if (timArr == null) {
				$.msgBox({
					title:"Error",
					content:"Time is not in a valid format.",
					type:"Error",
					afterClose: function() {
						var dat = document.getElementById('txtNextScheduleDate').value;
						document.getElementById('txtNextScheduleDate').value=dat.substring(0,10)+" "+"00:00";
						sessionStorage.setItem("nextTimeValidate","00:00");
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
						var dat=document.getElementById('txtNextScheduleDate').value;
						document.getElementById('txtNextScheduleDate').value=dat.substring(0,10)+" "+"00:00";
						sessionStorage.setItem("nextTimeValidate","00:00");
				   }
				});	
			}
			if (minute<0 || minute > 59) {
				$.msgBox({
					title:"Error",
					content:"Minute must be between 0 and 59.",
					type:"Error",
					afterClose: function() {
						var dat=document.getElementById('txtNextScheduleDate').value;
						document.getElementById('txtNextScheduleDate').value=dat.substring(0,10)+" "+"00:00";    			       
						sessionStorage.setItem("nextTimeValidate","00:00");
					}
				});		
			}	
		},
		onClose: function (dateText, inst) {		
			var date=document.getElementById('txtNextScheduleDate').value;
					 document.getElementById('txtNextScheduleDate').value="";
					 document.getElementById('txtNextScheduleDate').value =date.substring(0,10)+" "+sessionStorage.getItem("nextTimeValidate");
			}
		});
		sessionStorage.setItem("nextTimeValidate","");
		
		$('#txtPrevScheduleDate').datepick({
			dateFormat:"dd-mm-yyyy",
			 onSelect: function( dateText, instance ) {
				var str = document.getElementById("prevTimeValidate").value;
				var res = str.substring(2,4);
				var r=str.charAt(2) ;
				if(str .length >=2 && r!=":"){
					var res1 = str.substring(0, 2);
					document.getElementById("prevTimeValidate").value=res1 +":" +res;
				}else{
					document.getElementById("prevTimeValidate").value=str;
				}
				if(str.length<4){
					document.getElementById("prevTimeValidate").value="00:00";
				}
				sessionStorage.setItem("prevTimeValidate","");
				sessionStorage.setItem("prevTimeValidate",document.getElementById("prevTimeValidate").value);		
				var timRegX = /^(\d{1,2}):(\d{2})?$/;
				var t=document.getElementById("prevTimeValidate").value;		
				var timArr = t.match(timRegX);
				if (timArr == null) {
					$.msgBox({
						title:"Error",
						content:"Time is not in a valid format.",
						type:"Error",
						afterClose: function() {
							var dat = document.getElementById('txtPrevScheduleDate').value;
							document.getElementById('txtPrevScheduleDate').value=dat.substring(0,10)+" "+"00:00";
							sessionStorage.setItem("prevTimeValidate","00:00");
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
							var dat=document.getElementById('txtPrevScheduleDate').value;
							document.getElementById('txtPrevScheduleDate').value=dat.substring(0,10)+" "+"00:00";
							sessionStorage.setItem("prevTimeValidate","00:00");
					   }
					});	
				}
				if (minute<0 || minute > 59) {
					$.msgBox({
						title:"Error",
						content:"Minute must be between 0 and 59.",
						type:"Error",
						afterClose: function() {
							var dat=document.getElementById('txtPrevScheduleDate').value;
							document.getElementById('txtPrevScheduleDate').value=dat.substring(0,10)+" "+"00:00";    			       
							sessionStorage.setItem("prevTimeValidate","00:00");
						}
					});		
				}	
			},
			onClose: function (dateText, inst) {		
				var date=document.getElementById('txtPrevScheduleDate').value;
						 document.getElementById('txtPrevScheduleDate').value="";
						 document.getElementById('txtPrevScheduleDate').value =date.substring(0,10)+" "+sessionStorage.getItem("prevTimeValidate");
				}
			});
			sessionStorage.setItem("prevTimeValidate","");
	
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
	},onClose: function (dateText, inst) {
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
     $('.exportAsDiv').css("display","block");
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
     if($('#chkEmptyReportFlag').prop('checked') == true){
			$('#chkEmptyReportFlag').val('Y');
		}
		else{
			$('#chkEmptyReportFlag').val('N');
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
function schStartDate(){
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
function fnPrevScheduleDate(){
	var val=sessionStorage.getItem("prevTimeValidate");
	if ( $('#prevTimeval').length){
		$('#prevTimeval').remove();
	}
	var defaultSetval = document.getElementById('txtPrevScheduleDate').value;
	if(defaultSetval.length >=16){
		defaultSetval = defaultSetval.slice(-5);
	}else{
		defaultSetval = "00:00";
		}
		 	
	$('<div id="prevTimeval" style="float: right; padding: 5px;">Time(HH:MM) <input type="text" maxlength="5" style="width:50px" onkeyup="return blockTimeNonNumbers(this, event, true);check(this);" onkeypress="return blockTimeNonNumbers(this, event, true);" onblur="checkPrevSchDate(this);" id="prevTimeValidate" value="'+defaultSetval+'"></div>').insertBefore( $( ".datepick-ctrl" ) );
}
function fnNextScheduleDate(){
	var val=sessionStorage.getItem("nextTimeValidate");
	if ( $('#nextTimeval').length){
		$('#nextTimeval').remove();
	}
	var defaultSetval = document.getElementById('txtNextScheduleDate').value;
	if(defaultSetval.length >=16){
		defaultSetval = defaultSetval.slice(-5);
	}else{
		defaultSetval = "00:00";
		}
	$('<div id="nextTimeval" style="float: right; padding: 5px;">Time(HH:MM) <input type="text" maxlength="5" style="width:50px" onkeyup="return blockTimeNonNumbers(this, event, true);check(this);" onkeypress="return blockTimeNonNumbers(this, event, true);" onblur="checkNextSchDate(this);" id="nextTimeValidate" value="'+defaultSetval+'"></div>').insertBefore( $( ".datepick-ctrl" ) );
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
function checkNextSchDate(e){
	var str = e.value;
	var res = str.substring(2,4);
	var r=str.charAt(2) ;
	if(str .length >=2 && r!=":"){
		var res1 = str.substring(0, 2);
		sessionStorage.setItem("nextTimeValidate",res1 +":" +res);
	}else{
		sessionStorage.setItem("nextTimeValidate",str);
	}
	if(str.length<4){
		sessionStorage.setItem("nextTimeValidate","00:00");
	}
	var timRegX = /^(\d{1,2}):(\d{2})?$/;
	var t=sessionStorage.getItem("nextTimeValidate");
		var timArr = t.match(timRegX);
		if (timArr == null) {
			$.msgBox({
				title:"Error",
				content:"Time is not in a valid format.",
				type:"Error",
				afterClose: function() {
					var dat=document.getElementById('txtNextScheduleDate').value;
					document.getElementById('txtNextScheduleDate').value=dat.substring(0,10)+" "+"00:00";
					sessionStorage.setItem("nextTimeValidate","00:00");					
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
				var dat=document.getElementById('txtNextScheduleDate').value;
				document.getElementById('txtNextScheduleDate').value=dat.substring(0,10)+" "+"00:00";
				sessionStorage.setItem("nextTimeValidate","00:00");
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
				var dat=document.getElementById('txtNextScheduleDate').value;
				document.getElementById('txtNextScheduleDate').value=dat.substring(0,10)+" "+"00:00";    			       
				sessionStorage.setItem("nextTimeValidate","00:00");
			}
		});	
		return false;
	}	

	var date=document.getElementById('txtNextScheduleDate').value;
			 document.getElementById('txtNextScheduleDate').value="";
			 document.getElementById('txtNextScheduleDate').value =date.substring(0,10)+" "+sessionStorage.getItem("nextTimeValidate");

}
function checkPrevSchDate(e){
	var str = e.value;
	var res = str.substring(2,4);
	var r=str.charAt(2) ;
	if(str .length >=2 && r!=":"){
		var res1 = str.substring(0, 2);
		sessionStorage.setItem("prevTimeValidate",res1 +":" +res);
	}else{
		sessionStorage.setItem("prevTimeValidate",str);
	}
	if(str.length<4){
		sessionStorage.setItem("prevTimeValidate","00:00");
	}
	var timRegX = /^(\d{1,2}):(\d{2})?$/;
	var t=sessionStorage.getItem("prevTimeValidate");
		var timArr = t.match(timRegX);
		if (timArr == null) {
			$.msgBox({
				title:"Error",
				content:"Time is not in a valid format.",
				type:"Error",
				afterClose: function() {
					var dat=document.getElementById('txtPrevScheduleDate').value;
					document.getElementById('txtPrevScheduleDate').value=dat.substring(0,10)+" "+"00:00";
					sessionStorage.setItem("prevTimeValidate","00:00");					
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
				var dat=document.getElementById('txtPrevScheduleDate').value;
				document.getElementById('txtPrevScheduleDate').value=dat.substring(0,10)+" "+"00:00";
				sessionStorage.setItem("prevTimeValidate","00:00");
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
				var dat=document.getElementById('txtPrevScheduleDate').value;
				document.getElementById('txtPrevScheduleDate').value=dat.substring(0,10)+" "+"00:00";    			       
				sessionStorage.setItem("prevTimeValidate","00:00");
			}
		});	
		return false;
	}	

	var date=document.getElementById('txtPrevScheduleDate').value;
			 document.getElementById('txtPrevScheduleDate').value="";
			 document.getElementById('txtPrevScheduleDate').value =date.substring(0,10)+" "+sessionStorage.getItem("prevTimeValidate");

}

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
	  if(document.getElementById('txtscheduleStartDate')){
	  if(document.getElementById('txtscheduleStartDate').value == "" || document.getElementById('txtscheduleStartDate').value == null ) {
		  document.getElementById('txtscheduleStartDate').value = dateTime ;
	  } 
	  }
	   return dateTime;
}

$(function () {

	$("#txtemailTo").blur(function(){
		if($('#lstScheduleOption').val() !="F"){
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
		 return true;
		} 
		
		$('#txtemailTo').bind('keypress', function (event) {
			var regex = new RegExp("^[a-zA-Z0-9\b\;@.\_\-]+$");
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
		$('#txtEmailBcc').bind('keypress', function (event) {
		    var regex = new RegExp("^[a-zA-Z0-9\b\;@.\_\-]+$");
		    var key = String.fromCharCode(!event.charCode ? event.which : event.charCode);
		    if (!regex.test(key)) {
		       event.preventDefault();
		       return false;
		    }
		});
		$('#txtEmailFcc').bind('keypress', function (event) {
		    var regex = new RegExp("^[a-zA-Z0-9\b\;@.\_\-]+$");
		    var key = String.fromCharCode(!event.charCode ? event.which : event.charCode);
		    if (!regex.test(key)) {
		       event.preventDefault();
		       return false;
		    }
		});
/* 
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
}  */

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
if(document.getElementById('txtendDate')){
	var txtEndDate = document.getElementById('txtendDate').value;
	var txtEndDatehid = $('#divEnddateHid').text();
}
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
	$('#burstScriptsHid').val($('#txtPreactDetPop').val());
	$('#readinessScriptsHid').val($('#txtReadDetPop').val());
	$('#intervalDuration').val("");
	$('#daysOfWeek').val("");
	$('#monthOfYear').val("");
	$('#txtMonthEnd').val("");
	if($('#txtScheduleType').val() == 'INTERVAL'){
		var intervalHours = $('#txtIntHour').val();
		var intervalMinutes = $('#txtIntMin').val();
		var intervalSeconds = $('#txtIntDays').val();
		var intervalDuration = $('#txtIntHour').val()+":"+$('#txtIntMin').val()+":"+$('#txtIntDays').val();
		$('#intervalDuration').val(intervalDuration);
	}else if($('#txtScheduleType').val() == 'DLY'){
		var daysOfWeek ="";
		var checked = "N";
		for(var ctr = 0;ctr < 7;ctr++){
			checked = "N";
			if($('#txtDaily'+ctr).prop('checked') == true){
				checked = "Y";
			}
			if(ctr == 0){
				daysOfWeek = checked;
			}else{
				daysOfWeek=daysOfWeek+""+checked;
			}
		}
		$('#daysOfWeek').val(daysOfWeek);
	}else if($('#txtScheduleType').val() == 'MTH'){
		var monthOfYear ="";
		var checked = "N";
		for(var ctr = 0;ctr < 12;ctr++){
			checked = "N";
			if($('#txtMonthly'+ctr).prop('checked') == true){
				checked = "Y";
			}
			if(ctr == 0){
				monthOfYear = checked;
			}else{
				monthOfYear=monthOfYear+""+checked;
			}
		}
		$('#monthOfYear').val(monthOfYear);
		if($('#txtMonthEndCheck').prop('checked') == true){
			$('#txtMonthEnd').val("Y");
		}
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
				var emailBcc ='';
				var emailFcc ='';
				var scheduleType ='';
				var scheduleStatus ='';
				var burstFlag ='';
				var burstId ='';
				var blankReportFlag ='';
				var ScheduleSequence ="";
			    var newFlag=""; 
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
				var attachFileName = '';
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
				if(document.getElementById('txtEmailBcc')){
					emailBcc=document.getElementById('txtEmailBcc').value;
				//	document.getElementById('hiddtxtemailBCC').value=emailBcc;
				}
				if(document.getElementById('txtEmailFcc')){
					emailFcc=document.getElementById('txtEmailFcc').value;
				//	document.getElementById('hiddtxtemailFCC').value=emailFcc;
				}
				if(document.getElementById('txtScheduleType')){
					scheduleType=document.getElementById('txtScheduleType').value;
					document.getElementById('hiddtxtScheduleType').value=scheduleType;
				}
				if(document.getElementById('txtattachFileName')){
					attachFileName=document.getElementById('txtattachFileName').value;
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
					burstFlag="N";
					document.getElementById('hiddtxtburstFlag').value=burstFlag;
				}
				if(document.getElementById('lstScheduleOption')){
					ScheduleOption=document.getElementById('lstScheduleOption').value;
					document.getElementById('hiddtxtScheduleOption').value=ScheduleOption;
				}
				if(document.getElementById('txtFTPDetail')){
				   ftpVarName =document.getElementById('txtFTPDetail').value;
				   document.getElementById('hiddtxtFTPDetail').value =ftpVarName;
				}
				if(document.getElementById('daysOfWeek')){
					document.getElementById('hiddDaysOfWeek').value = document.getElementById('daysOfWeek').value;
				}
				/* binding values for  ReadinessScriptType and ReadinessScript */
				if(document.getElementById('lstReadinessScriptType')){
					document.getElementById('hiddReadinessScriptType').value = document.getElementById('lstReadinessScriptType').value;
				}
				
				if(document.getElementById('txtReadDetPop')){
					document.getElementById('hiddReadinessScript').value = document.getElementById('txtReadDetPop').value;
				}
				
				/* binding values for  ReadinessScriptType and ReadinessScript */

				if(document.getElementById('lstpriority')){
					document.getElementById('hiddPriority').value = document.getElementById('lstpriority').value;
				}
				if(document.getElementById('lstTimeZoneCountryCode')){
					document.getElementById('hiddTimeZoneCountryCode').value = document.getElementById('lstTimeZoneCountryCode').value;
				}
				/* binding values for  BurstScriptType and BurstScript */
				
				if(document.getElementById('lstBurstScriptType')){
					document.getElementById('hiddBurstScriptType').value = document.getElementById('lstBurstScriptType').value;
				}
				
				if(document.getElementById('txtPreactDetPop')){
					document.getElementById('hiddBurstScript').value = document.getElementById('txtPreactDetPop').value;
				}
				/* binding values for  ReadinessScriptType and ReadinessScript */
				
				if($('#chkFtp').prop('checked') == true){
					$('#txtFtpFileFlag').attr('value', 'Y')
				}else{
					$('#txtFtpFileFlag').attr('value', 'N')
				}
				if($('#chkEmail').prop('checked') == true){
					$('#txtEmailFileFlag').attr('value', 'Y')
				}else{
					$('#txtEmailFileFlag').attr('value', 'N')
				}
				if(document.getElementById('txtFtpFileFlag')){
					document.getElementById('hiddTxtFtpFileFlag').value = document.getElementById('txtFtpFileFlag').value;
				}
				if(document.getElementById('txtEmailFileFlag')){
					document.getElementById('hiddTxtEmailFileFlag').value = document.getElementById('txtEmailFileFlag').value;
				}
				if(document.getElementById('lstExportType')){
					document.getElementById('hiddExportType').value = document.getElementById('lstExportType').value;
				}
				if(document.getElementById('txtScheduleGroup')){
					document.getElementById('hiddScheduleGroup').value = document.getElementById('txtScheduleGroup').value;
				}
				if(document.getElementById('txtScheduleSubGroup')){
					document.getElementById('hiddScheduleSubGroup').value = document.getElementById('txtScheduleSubGroup').value;
				}
				if(document.getElementById('txtemailToStatus')){
					document.getElementById('hiddemailToStatus').value = document.getElementById('txtemailToStatus').value;
				}
				if(document.getElementById('txtemailCCStatus')){
					document.getElementById('hiddemailCcStatus').value = document.getElementById('txtemailCCStatus').value;
				}
				if(document.getElementById('txtemailBccStatus')){
					document.getElementById('hiddemailBccStatus').value = document.getElementById('txtemailBccStatus').value;
				}
				if(document.getElementById('txtemailFccStatus')){
					document.getElementById('hiddemailFccStatus').value = document.getElementById('txtemailFccStatus').value;
				}
				if(document.getElementById('txtFTPDetail')){
					document.getElementById('hiddFtpConnectivityDetails').value = document.getElementById('txtFTPDetail').value;
				}
				if(document.getElementById('chkEmptyReportFlag')){
					document.getElementById('hiddSchBlankReportFlag').value = document.getElementById('chkEmptyReportFlag').value;
				}
				if(document.getElementById('txtEmailSubject')){
					document.getElementById('hiddEmailSubject').value = document.getElementById('txtEmailSubject').value;
				}
				if(document.getElementById('editor1')){
					document.getElementById('hiddEmailHeader').value = document.getElementById('editor1').value;
				}
				if(document.getElementById('editor2')){
					document.getElementById('hiddEmailFooter').value = document.getElementById('editor2').value;
				}
				if(document.getElementById('txtPromptHashVar')){
					document.getElementById('hiddTxtPromptHashVar').value = document.getElementById('txtPromptHashVar').value;
				}
				if(document.getElementById('txtIntDays')){
					document.getElementById('hiddTxtIntDays').value = document.getElementById('txtIntDays').value;
				}
				if(document.getElementById('txtIntHour')){
					document.getElementById('hiddTxtIntHour').value = document.getElementById('txtIntHour').value;
				}
				if(document.getElementById('txtIntMin')){
					document.getElementById('hiddTxtIntMin').value = document.getElementById('txtIntMin').value;
				}
				if(document.getElementById('txtIntervalStartTime')){
					document.getElementById('hiddIntervalStartTime').value = document.getElementById('txtIntervalStartTime').value;
				}
				if(document.getElementById('txtIntervalEndTime')){
					document.getElementById('hiddIntervalEndTime').value = document.getElementById('txtIntervalEndTime').value;
				}
				if(document.getElementById('txtNewFlag')){
					document.getElementById('hidtxtNewRadioflag').value = document.getElementById('txtNewFlag').value;
				}
				console.log("hidtxtNewRadioflag : "+document.getElementById('hidtxtNewRadioflag').value);
				console.log("txtNewFlag : "+document.getElementById('txtNewFlag').value);
				console.log("chkExcel : " + document.getElementById('chkExcel').value);
				console.log("txtExcel : " + document.getElementById('txtExcel').value);
				console.log("txtHtml : " + document.getElementById('txtHtml').value);
				console.log("txtPdf : " + document.getElementById('txtPdf').value);

				var PromptID1Label=activeNode.data.promptlabel1;
				var PromptID2Label=activeNode.data.promptlabel2;
				var PromptID3Label=activeNode.data.promptlabel3;
				var PromptID4Label=activeNode.data.promptlabel4;
				var PromptID5Label=activeNode.data.promptlabel5;
				var PromptID6Label=activeNode.data.promptlabel6;
				
				var queryString = $("form#frmSelfBIScheduleReport").serialize();
				var urlCall = "";
				if(activeNode.data.reporttype == "V"){
					urlCall = "selfBIReportSchedulePrompts";	
				}else{
					urlCall = "ReportSchedulePrompts";
				}
				
		        queryString = queryString+'&promptId1='+activeNode.data.promptid1+'&promptId2='+(activeNode.data.promptid2 == null ? '' : activeNode.data.promptid2)+ '&promptId3='+(activeNode.data.promptid3 == null ? '' : activeNode.data.promptid3)+ '&promptId4='+(activeNode.data.promptid4 == null ? '' : activeNode.data.promptid4)+'&promptId5='+(activeNode.data.promptid5 == null ? '' : activeNode.data.promptid5)+'&promptId6=' +(activeNode.data.promptid6 == null ? '' : activeNode.data.promptid6);
		        queryString  = queryString+'&promptLabel1=' +PromptID1Label+'&promptLabel2=' +PromptID2Label+'&promptLabel3=' +PromptID3Label+'&promptLabel4=' +PromptID4Label+'&promptLabel5=' +PromptID5Label+'&promptLabel6=' +PromptID6Label
		        if(ajx_req1){
				  	ajx_req1.abort();
			   	}
			    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({
					     	url: urlCall+".html?",
					     	data:queryString,		
			                type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
			                async: false,
			                cache: false,
						    beforeSend: function (){
						     	showProgressBar();							     			
					    	 },complete: function (){
					    		 debugger;
				   			   	 var Winwidth = $(window).width();
				   				 if(Winwidth > 1280){
				   					 $('#rept_popup > #promptForm > #rept_bottom > #rept_bottom_right > .reptPromtRow > .rptPromtLabel').css({"width":"auto","min-width":"28%","max-width":"40%"});
				   				  }
				   				 if ($('#scalingFactor_chosen').length > 0){	
					           		$('#scalingFactorTable').css('width', '200px');
					           		$('#scalingFactor_chosen').css('width', '150px');
					           		if (GetIEVersion() > 0){
					           			if(Winwidth == 1366){
					           				$('#rept_top').css('height', '26px');
							           		$('#scalingFactorTable').css('width', '200px');
						   				  }	
						        	 }
					           	  }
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
								     	lightcloseSelfBI('Modify'); // close old popup	

					     },success: function (output){
					    	 debugger;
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
	 			var NewRecord = document.getElementById('txtNewFlag').value;	
		        var scheduleStartDate = '';
				var scheduleEndDate = '';	
				var formatType = '';
				var emailTo = '';
				//var emailCc ='';
				var scheduleType ='';
				var scheduleStatus ='';
				var burstFlag ='';
				var blankReportFlag = '';
				var ScheduleSequence ='';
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
					/* formatType =$('#chkExcel').val(); */
					document.getElementById('hiddtxtformatType').value=formatType;
				}
				if(document.getElementById('txtemailTo')){
					emailTo=document.getElementById('txtemailTo').value;
					document.getElementById('hiddtxtemailTo').value=emailTo;
				}
				if(document.getElementById('txtemailCC')){
					emailCc=document.getElementById('txtemailCC').value;
					document.getElementById('hiddtxtemailCC').value=emailCc;
				}
				if(document.getElementById('txtEmailBcc')){
					emailBcc=document.getElementById('txtEmailBcc').value;
				//	document.getElementById('hiddtxtemailBCC').value=emailBcc;
				}
				if(document.getElementById('txtEmailFcc')){
					emailFcc=document.getElementById('txtEmailFcc').value;
				//	document.getElementById('hiddtxtemailFCC').value=emailFcc;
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
					burstFlag="N";
					document.getElementById('hiddtxtburstFlag').value=burstFlag;
				}
				if(document.getElementById('lstScheduleOption')){
					ScheduleOption=document.getElementById('lstScheduleOption').value;
					document.getElementById('hiddtxtScheduleOption').value=ScheduleOption;
				}
				if(document.getElementById('txtFTPDetail')){
				   ftpVarName =document.getElementById('txtFTPDetail').value;
				   document.getElementById('hiddtxtFTPDetail').value =ftpVarName;
				}
				if($('#chkEmail').prop('checked') == true){
					$('#txtEmailFileFlag').val('Y');
				}else{
					$('#txtEmailFileFlag').val('N');
				}
				if($('#chkFtp').prop('checked') == true){
					$('#txtFtpFileFlag').val('Y');
					$('#txtFtpFileFlag').attr('value', 'Y')
				}else{
					$('#txtFtpFileFlag').val('N');
					$('#txtFtpFileFlag').attr('value', 'N')
				}
				if($('#chkExcel').prop('checked') == true){
					$('#txtExcel').val('Y');
					$('#txtExcel').attr('value', 'Y')
				}else{
					$('#txtExcel').val('N');				
					$('#txtExcel').attr('value', 'Y')
				}
				if($('#chkHtml').prop('checked') == true){
					$('#txtHtml').val('Y');
				}else{
					$('#txtHtml').val('N');
				}
				if($('#chkPdf').prop('checked') == true){
					$('#txtPdf').val('Y');
				}else{
					$('#txtPdf').val('N');
				}
				var queryString=$("form#frmSelfBIScheduleReport:eq(0)").serialize();
				if(ScheduleOption =="F")
		        	queryString = queryString+'&ftpVarName='+ ftpVarName;
				 if(ajx_req1){
					  	ajx_req1.abort();
				   	}
				    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({
					     	url: "selfBIReportSchedulePrompts.html?",
					     	data:queryString,
			                type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
			                cache: false,
						    beforeSend: function (){
						    	$('#lightcontentQueryPropmtPop').css('display','none');
						     	showProgressBar();							     			
					    	 },complete: function (){
					    		 if($('#htxtErrorCode').val() != 404){
					    			$('#lightcontentQueryPropmtPop .slidingDivQueryPromptPop').css('height','auto');
					    	 		$('#lightcontentQueryPropmtPop #rept_bottom').css('height','400px');
					    	 		$('#lightcontentQueryPropmtPop').css('display','block');
					    	 		$( "#lightcontentQueryPropmtPop" ).draggable({
				    	 		   	    containment: "body",
				    	 		   	    cursor: "move",
				    	 		   	    handle:".wowwindow-controlbar"
					    	 		});
					    		 }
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
					            <%if (hashValue != null) {%>
				      			var hashScriptArryValue =<%=CommonUtils.toJavascriptArray(hashValue)%>;
					             if($('#htxtErrorCode').val() !=404){ 
						             $('#lightcontentQueryPropmtPop #rept_bottom_right .reptPromtRow').each(function(i){
						            	 $(this).find('#bx1').children(0).val(hashScriptArryValue[i]);
						             });
					             }
					             <%}%>
					            $('#cancel').on('click', function (){
									document.getElementById('hiddtxtscheduleStartDate').value = ""; 
									document.getElementById('hiddtxtendDate').value = ""; 
									document.getElementById('hiddtxtformatType').value = "";
									document.getElementById('hiddtxtReportEmptyFlag').value = "";
									document.getElementById('hiddtxtemailTo').value = "";  
									document.getElementById('hiddtxtScheduleType').value = "";
									document.getElementById('hiddtxtburstFlag').value = "";
									document.getElementById('hiddtxtburstId').value="";
								//	document.getElementById('hidtxtNewRadioflag').value="";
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
							        $('#txtPromptHashVar').val('');
					            });
							    lightcloseSelfBI('Modify');
							    if($('#htxtErrorCode').val() == 1){
							    	$('#lightcontentQueryPropmtPop').css('display','block');
							    }else{
							    	$('#lightcontentQueryPropmtPop').css('display','none');
							    }
					     },success: function (output){
					    	 if (output != "" && output != "0"){
					    		 $('#lightcontentQueryPropmtPop').html(output);
		                    	var el = document.createElement('div');
		                        el.innerHTML = output;
		                        var strSeverity = $(el).find('#strSeverity').val();
		                        var strResult = $(el).find('#strResult').val();
		                        var actionType = $(el).find('#actionType').val();
		                        if(actionType=="Modify" && stringHasValue(strResult)){
		                        	if(strSeverity=="F"){
		                    			showAlert("<message:message code='error' javaScriptEscape='true' />", strResult, "error", '');			
		                        	}else if(strSeverity=="S"){
		                        		alert("Scheduled");
	                    				showAlert("<message:message code='success' javaScriptEscape='true' />", "Report Scheduled Successfully", "success", '');
	                    				document.getElementById('lightcontentSelection').style.display='none';
	                    			 	document.getElementById('fadecontentSelection').style.display='none';
	                    			 	document.getElementById('lightcontentQueryPropmtPop').style.display='none';
	                    			 	$('.slidingDivSelection').html('');
	                    			 	$('body > #commonOverlay').remove();
		                        	}
		                        }
		                    }else{
		                    	$('#lightcontentQueryPropmtPop').html(output);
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
	var query = "SELECT DISTINCT BURST_ID||'-'||BURSTID_DESCRIPTION AS BURST_ID,(Select REPORT_ID ||'-'|| REPORT_DESCRIPTION from report_Suite where Report_id='"+reportId+"') DESCRIPTION FROM RS_BURST_ID WHERE RSB_STATUS = 0"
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
function fnValidate(){
	if(!stringHasValue($('#txtVisionId').val())){
		showAlert("<message:message code='visionId' javaScriptEscape='true' />", "<message:message code='alertVisionId' javaScriptEscape='true' />", "error", 'txtVisionId');
		return false;
	}
	if($('#lstTimeZoneCountryCode').val() == "-1"){
		showAlert("<message:message code='timeZone' javaScriptEscape='true' />", "<message:message code='alertPleaseSelectValuefor' javaScriptEscape='true' /> <message:message code='timeZone' javaScriptEscape='true' />", "error", 'txtCountry');
		return false;
	}
	if($('#txtScheduleGroup').val() == "-1"){
		showAlert("<message:message code='scheduleGroup' javaScriptEscape='true' />", "<message:message code='alertPleaseSelectValuefor' javaScriptEscape='true' /> <message:message code='scheduleGroup' javaScriptEscape='true' />", "error", 'txtScheduleGroup');
		return false;
	}
	if($('#txtScheduleSubGroup').val() == "-1"){
		showAlert("<message:message code='schedulesubGroup' javaScriptEscape='true' />", "<message:message code='alertPleaseSelectValuefor' javaScriptEscape='true' /> <message:message code='schedulesubGroup' javaScriptEscape='true' />", "error", 'txtScheduleSubGroup');
		return false;
	}
	if($('#txtScheduleType').val() == "-1"){
		showAlert("<message:message code='frequency' javaScriptEscape='true' />", "<message:message code='alertPleaseSelectValuefor' javaScriptEscape='true' /> <message:message code='frequency' javaScriptEscape='true' />", "error", 'txtScheduleType');
		return false;
	}
	var formatFlag = false;
	if($('#chkExcel').prop('checked') == true || $('#chkHtml').prop('checked') == true || $('#chkPdf').prop('checked') == true){
		formatFlag = true;
	}
	if(!formatFlag){
		showAlert("<message:message code='formatType' javaScriptEscape='true' />", "Please select atleast one Format Type", "error", '');
		return false;
	}
	if(!stringHasValue($('#txtscheduleStartDate').val())){
		showAlert("<message:message code='startDate' javaScriptEscape='true' />", "<message:message code='alertPleaseEnterValuefor' javaScriptEscape='true' /> <message:message code='startDate' javaScriptEscape='true' />", "error", 'txtscheduleStartDate');
		return false;
	}
	var StrtDate =  document.getElementById('txtscheduleStartDate').value;
	var EndDate =  document.getElementById('txtendDate').value;
	var nextScheduleDate = document.getElementById('txtNextScheduleDate').value;
	if($('#txtScheduleType').val() == "ADHOC" && !stringHasValue($('#txtendDate').val())){
		showAlert("<message:message code='scheduleStartDate' javaScriptEscape='true' />", "<message:message code='alertPleaseEnterValuefor' javaScriptEscape='true' /> <message:message code='scheduleEndDate' javaScriptEscape='true' />", "error", '');
		return false;
	}
	if($('#txtScheduleType').val() == "ADHOC" && stringHasValue($('#txtendDate').val())){
		var t1 = StrtDate.substr(11,5);
		var t2 = EndDate.substr(11,5); 
		var Sdd,Smm,Syy,Edd,Emm,Eyy;
		Syy= StrtDate.substr(6,4);
		Smm= StrtDate.substr(3,2);
		Sdd= StrtDate.substr(0,2);
		Eyy= EndDate.substr(6,4);
		Emm= EndDate.substr(3,2);
		Edd= EndDate.substr(0,2);
		if(Syy != Eyy){
			showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='endDateshouldbegreaterthanStartDate' javaScriptEscape='true' />", "error", '');
			return false;
		}else if(Syy == Eyy && Smm != Emm){
			showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='endDateshouldbegreaterthanStartDate' javaScriptEscape='true' />", "error", '');
			return false;
		}else if(Smm != Emm && Sdd != Edd){
			showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='endDateshouldbegreaterthanStartDate' javaScriptEscape='true' />", "error", '');
			return false;
		}else if(Smm == Emm && Sdd != Edd){
			showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='endDateshouldbegreaterthanStartDate' javaScriptEscape='true' />", "error", '');
			return false;
		}else if(Syy == Eyy && Smm == Emm && Sdd == Edd && t1 != t2){
			showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='endDateshouldbegreaterthanStartDate' javaScriptEscape='true' />", "error", '');
			return false;
		}
	}
	if(document.getElementById('txtendDate').value != "" && $('#txtScheduleType').val() != "ADHOC"){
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
			showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='endDateshouldbegreaterthanStartDate' javaScriptEscape='true' />", "error", '');
			return false;
		}else if(Syy == Eyy && Smm > Emm){
			showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='endDateshouldbegreaterthanStartDate' javaScriptEscape='true' />", "error", '');
			return false;
		}else if(Smm > Emm && Sdd > Edd){
			showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='endDateshouldbegreaterthanStartDate' javaScriptEscape='true' />", "error", '');
			return false;
		}else if(Smm == Emm && Sdd > Edd){
			showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='endDateshouldbegreaterthanStartDate' javaScriptEscape='true' />", "error", '');
			return false;
		}else if(Syy == Eyy && Smm == Emm && Sdd == Edd && t1 > t2){
			showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='endDateshouldbegreaterthanStartDate' javaScriptEscape='true' />", "error", '');
			return false;
		}else if(Syy == Eyy && Smm == Emm && Sdd == Edd && t1 == t2){
			showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='endDateshouldbegreaterthanStartDate' javaScriptEscape='true' />", "error", '');
			return false;
		}
	 }
	/* if(stringHasValue(document.getElementById('txtNextScheduleDate').value)){
		var t1 = nextScheduleDate.substr(11,5);
		var t2 = StrtDate.substr(11,5); 
		var Sdd,Smm,Syy,Edd,Emm,Eyy;
		Syy= StrtDate.substr(6,4);
		Smm= StrtDate.substr(3,2);
		Sdd= StrtDate.substr(0,2);
		Eyy= nextScheduleDate.substr(6,4);
		Emm= nextScheduleDate.substr(3,2);
		Edd= nextScheduleDate.substr(0,2);
		if(Syy > Eyy){
			showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertNextDateShouldbeGreaterthanStartDate' javaScriptEscape='true' />", "error", 'txtNextScheduleDate');
			return false;
		}else if(Syy == Eyy && Smm > Emm){
			showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertNextDateShouldbeGreaterthanStartDate' javaScriptEscape='true' />", "error", 'txtNextScheduleDate');
			return false;
		}else if(Smm > Emm && Sdd > Edd){
			showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertNextDateShouldbeGreaterthanStartDate' javaScriptEscape='true' />", "error", 'txtNextScheduleDate');
			return false;
		}else if(Smm == Emm && Sdd > Edd){
			showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertNextDateShouldbeGreaterthanStartDate' javaScriptEscape='true' />", "error", 'txtNextScheduleDate');
			return false;
		}else if(Syy == Eyy && Smm == Emm && Sdd == Edd && t1 > t2){
			showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertNextDateShouldbeGreaterthanStartDate' javaScriptEscape='true' />", "error", 'txtNextScheduleDate');
			return false;
		}else if(Syy == Eyy && Smm == Emm && Sdd == Edd && t1 == t2){
			showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertNextDateShouldbeGreaterthanStartDate' javaScriptEscape='true' />", "error", 'txtNextScheduleDate');
			return false;
		}
	 } */
	if(!stringHasValue($('#txtemailTo').val())){
		showAlert("<message:message code='emailTo' javaScriptEscape='true' />", "<message:message code='alertPleaseEnterValuefor' javaScriptEscape='true' /> <message:message code='emailTo' javaScriptEscape='true' />", "error", 'txtemailToArea');
		return false;
	}
	var emaikllFtpFlag = false;
	if($('#chkEmail').prop('checked') == false && $('#chkFtp').prop('checked') == false){
		$('#chkEmail').prop('checked',true);
	}
	if($('#chkFtp').prop('checked') == true && !stringHasValue($('#txtFTPDetail').val())){
		showAlert("<message:message code='ftpCredential' javaScriptEscape='true' />", "<message:message code='alertPleaseEnterValuefor' javaScriptEscape='true' /> <message:message code='ftpCredential' javaScriptEscape='true' />", "error", 'txtFTPDetail');
		return false;
	}
	if(document.getElementById('chkburstOption').checked && !stringHasValue(document.getElementById('txtBurstId').value)){
		showAlert("<message:message code='burstId' javaScriptEscape='true' />", "<message:message code='alertPleaseEnterValuefor' javaScriptEscape='true' /> <message:message code='burstId' javaScriptEscape='true' />", "error", 'txtBurstId');
		return false;
	 }	
	if($('#txtScheduleType').val() == 'INTERVAL'){
		if(!stringHasValue($('#txtIntHour').val()) && !stringHasValue($('#txtIntMin').val()) && !stringHasValue($('#txtIntDays').val())){
			showAlert("Interval", "<message:message code='alertPleaseEnterValuefor' javaScriptEscape='true' /> Hours:Minutes:Seconds", "error", 'txtIntHour');
			return false;
		}
		if(!stringHasValue($('#txtIntHour').val())){
			$('#txtIntHour').val(0);
		}
		if(!stringHasValue($('#txtIntMin').val())){
			$('#txtIntMin').val(0);
		}
		if(!stringHasValue($('#txtIntDays').val())){
			$('#txtIntDays').val(0);
		}
	}else if($('#txtScheduleType').val() == 'DLY'){
		var dailyFlag = false;
		for(var ctr=0;ctr < 7;ctr++){
			if($('#txtDaily'+ctr).prop('checked') == true){
				dailyFlag=true;
				break;
			}
		}
		if(!dailyFlag){
 			showAlert("Interval", "Please select atleast One Week day to Schedule Daily", "error", 'txtScheduleType');
			return false;
 		}
	}else if($('#txtScheduleType').val() == 'MTH'){
		var monthlyFlag = false;
		for(var ctr=0;ctr < 7;ctr++){
			if($('#txtMonthly'+ctr).prop('checked') == true){
				monthlyFlag=true;
				break;
			}
		}
		if(!monthlyFlag){
 			showAlert("Monthly", "Please select atleast One Month to Schedule Monthly", "error", 'txtScheduleType');
			return false;
 		}
	}
	if(document.getElementById('rsScheduleStatus').value =='-1'){
		document.getElementById('rsScheduleStatus').value = '0';
		$('#rsScheduleStatus').trigger("liszt:updated");
	}
	/* if(stringHasValue($('#txtemailTo').val())){
	 	if(!validateEmail($('#txtemailTo').val())){
	 		return false;
	 	}
	}
	if(stringHasValue($('#txtemailCc').val())){
	 	if(!validateEmail($('#txtemailCc').val())){
	 		return false;
	 	}
 	}
	if(stringHasValue($('#txtemailBcc').val())){
	 	if(!validateEmail($('#txtemailBcc').val())){
	 		return false;
	 	}
 	}
	if(stringHasValue($('#txtemailFcc').val())){
	 	if(!validateEmail($('#txtemailFcc').val())){
	 		return false;
	 	}
	} */
	if($('#lstBurstScriptType').val() != "NONE" && !stringHasValue($('#txtPreactDetPop').val())){
		showAlert("Burst Script", "<message:message code='alertPleaseEnterValuefor' javaScriptEscape='true' /> Burst Script", "error", 'txtPreactDetPop');
		return false;
	}
	if($('#lstReadinessScriptType').val() != "NONE" && !stringHasValue($('#txtReadDetPop').val())){
		showAlert("Readiness Script", "<message:message code='alertPleaseEnterValuefor' javaScriptEscape='true' /> Readiness Script", "error", 'txtReadDetPop');
		return false;
	}
	return true;
}
function validateEmail(sEmail) {
	var regex = /^[a-zA-Z0-9._-]+@[a-zA-Z0-9.-]+\.[a-zA-Z]{2,5}$/;
    return (regex.test(sEmail)) ? true : false;
}

function validateEmailCC(field) {
	    var regex = /^[a-zA-Z0-9._-]+@[a-zA-Z0-9.-]+\.[a-zA-Z]{2,5}$/;
	    return (regex.test(field)) ? true : false;
}
function fnCopySchedule(){
	$('.recordType').html("New");
	$('.recordType').css("color","green");
	$('#sequencelbl').html('');
	$('#btnTableEx').css('display','none');
	$('#btnTable').css('display','block');
	$('#txtNewFlag').val('Y');
	$('#sequenceTxt').html('');
}
function fnChangeScheduleType(){
	$('#intervalOpt').css('display','none');
	$('#dailyOpt').css('display','none');
	$('#monthlyOpt').css('display','none');
	$('.monthEndDiv').css('display','none');
	if($('#txtScheduleType').val() == 'INTERVAL'){
		$('#intervalOpt').css('display','block');
	}else if($('#txtScheduleType').val() == 'DLY'){
		$('#dailyOpt').css('display','block');
	}else if($('#txtScheduleType').val() == 'MTH'){
		$('#monthlyOpt').css('display','block');
		$('.monthEndDiv').css('display','inline-block');
	}
}
function lightclosereviewMapping(){
 	$('body > #commonOverlay').remove();
 	if($('#commonFTPOverlay').length)
 		$('body > #commonFTPOverlay').remove();
	document.getElementById('lightcontentFTP').style.display='none';
 	document.getElementById('fadecontentFTP').style.display='none';
 	$('body > #commonOverlay').remove();
}
function fnFTPConnectivityDetailsPop(){
	var queryString='';
	var connectivityType = "VPNDIRECTFTP";
	var connectivityDetail = $('#txtFTPDetail').val();
	var type ='F';
	queryString = $("#frmSelfBIScheduleReport").serialize();
	queryString=queryString+'&conDet='+$('#txtFTPDetail').val();
	queryString=queryString+'&ConType='+connectivityType;
	queryString=queryString+'&connectivityOption='+type;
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
			$('#lightcontentFTP').css('top','1% !important');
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
			$('#lightcontentSelection').append('<div id="commonOverlay"></div>');
		},success: function(output) {
			if(output!="" && output!="0"){
				$('#lightcontentFTP').html(output);
			}else{
				$('#fadecontentFTP').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/></p>');
				
			}
		}
	});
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
		 $('#txtFTPDetail').removeAttr('disabled');
		 /* $('#imgFTPConnectivityDetails').show();
		 $('#popImgFTPConnectivityDetails').show(); */
		 $('#txtemailTo').prop('disabled', true);
		 $('#txtemailCC').prop('disabled', true);
	 }else{
		 $('#txtFTPDetail').attr('disabled','disabled');
		 /* $('#imgFTPConnectivityDetails').hide();
		 $('#popImgFTPConnectivityDetails').hide(); */
		 $('#txtemailTo').prop('disabled', false);
		 $('#txtemailCC').prop('disabled', false);
	 }
	}
</script>
<!-- <script>
	var options = {
            width: 500,
             height: 100,
            controls: "bold italic underline strikethrough subscript superscript | font size " +
                    "style | color highlight removeformat | bullets numbering | outdent " +
                    "indent | alignleft center alignright justify "
        };
 
    var editor1 = $("#editor1").cleditor(options)[0];
    var EmailBodyValue = document.getElementById('editor1').value;
    EmailBodyValue =EmailBodyValue.replace(/'/g, '');
	if(stringHasValue(EmailBodyValue)){
		$('#editor1').text(EmailBodyValue);
		$('iframe1').contents().find('body').html(EmailBodyValue);       
	}else{
		$('#editor1').text('');
   		$('iframe1').contents().find('body').html('');       
	} 
	var frameDesc =  editor1.$frame[0].contentWindow.document;
	$(frameDesc).bind('keydown', function(event){
    editor1.updateTextArea();
	    var text = editor1.$area.val();
	    if(text.length > 4000 &&
	        event.which != 8 && // back
	        event.which != 46 && // canc
	        event.which != 35 && // home
	        event.which != 36 && //end
	        event.which != 37 && // left
	        event.which != 38 && // up
	        event.which != 39 && // right
	        event.which != 40 && //down
	        event.which != 16 && // shift
	        event.which != 20 && // caps lock
	        event.which != 91 && // os special
	        event.which != 17 && // ctrl
	        event.which != 18  // alt
	        ) {
     editor1.$area.val(text.substr(0,4000));
     return false;
	    }else{
	 editor1.updateTextArea();
	  return true;
	    } 
});
</script>  -->
<script>
if(document.getElementById('editor1')){
	var options = {
            width: 500,
             height: 80,
            controls: "bold italic underline strikethrough subscript superscript | font size " +
                    "style | color highlight removeformat | bullets numbering | outdent " +
                    "indent | alignleft center alignright justify "
        };
 
    var editor1 = $("#editor1").cleditor(options)[0];
    var EmailBodyValue = document.getElementById('editor1').value;
    EmailBodyValue =EmailBodyValue.replace(/'/g, '');
	if(stringHasValue(EmailBodyValue)){
		$('#editor1').text(EmailBodyValue);
		$('iframe1').contents().find('body').html(EmailBodyValue);       
	}else{
		$('#editor1').text('');
   		$('iframe1').contents().find('body').html('');       
	} 
	var frameDesc =  editor1.$frame[0].contentWindow.document;
	$(frameDesc).bind('keydown', function(event){
    	editor1.updateTextArea();
	    var text = editor1.$area.val();
	    if(text.length > 4000 &&
	        event.which != 8 && // back
	        event.which != 46 && // canc
	        event.which != 35 && // home
	        event.which != 36 && //end
	        event.which != 37 && // left
	        event.which != 38 && // up
	        event.which != 39 && // right
	        event.which != 40 && //down
	        event.which != 16 && // shift
	        event.which != 20 && // caps lock
	        event.which != 91 && // os special
	        event.which != 17 && // ctrl
	        event.which != 18  // alt
	        ) {
     		editor1.$area.val(text.substr(0,4000));
    		 return false;
	    }else{
			 editor1.updateTextArea();
	 		 return true;
	    } 
	});
 }
</script>  
<script>
if(document.getElementById('editor2')){
	var options = {
            width: 500,
             height: 80,
            controls: "bold italic underline strikethrough subscript superscript | font size " +
                    "style | color highlight removeformat | bullets numbering | outdent " +
                    "indent | alignleft center alignright justify "
        };
 
    var editor2 = $("#editor2").cleditor(options)[0];
    var EmailBodyValue = document.getElementById('editor2').value;
    EmailBodyValue =EmailBodyValue.replace(/'/g, '');
	if(stringHasValue(EmailBodyValue)){
		$('#editor2').text(EmailBodyValue);
		$('iframe2').contents().find('body').html(EmailBodyValue);       
	}else{
		$('#editor2').text('');
   		$('iframe2').contents().find('body').html('');       
	} 
	var frameDesc =  editor2.$frame[0].contentWindow.document;
	$(frameDesc).bind('keydown', function(event){
		editor2.updateTextArea();
	    var text = editor2.$area.val();
	    if(text.length > 4000 &&
	        event.which != 8 && // back
	        event.which != 46 && // canc
	        event.which != 35 && // home
	        event.which != 36 && //end
	        event.which != 37 && // left
	        event.which != 38 && // up
	        event.which != 39 && // right
	        event.which != 40 && //down
	        event.which != 16 && // shift
	        event.which != 20 && // caps lock
	        event.which != 91 && // os special
	        event.which != 17 && // ctrl
	        event.which != 18  // alt
	        ) {
	    	editor2.$area.val(text.substr(0,4000));
     return false;
	    }else{
	    	editor2.updateTextArea();
	  return true;
	    } 
	}); 
}
$( "#lightcontentSelection" ).draggable({
	    containment: "body",
	    cursor: "move",
	    handle:".wowwindow-controlbar"
});
function fnMultiSelectEmails(type){
	var emailSelected = "";
	var emailSelectedStatus = "";

	if(type == 'TO'){
		emailSelected = $('#txtemailTo').val();
		emailSelectedStatus = $('#txtemailToStatus').val();
	}else if(type == 'CC'){
		emailSelected = $('#txtemailCC').val();
		emailSelectedStatus = $('#txtemailCCStatus').val();
	}else if(type == 'BCC'){
		emailSelected = $('#txtEmailBcc').val();
		emailSelectedStatus = $('#txtemailBccStatus').val();
	}else if(type == 'FCC'){
		emailSelected = $('#txtEmailFcc').val();
		emailSelectedStatus = $('#txtemailFccStatus').val();
	}
	var contentString=$('#txtStatus > select').html();
	var contentSelect = "<select class='chosen-select' name='status' id='lstStatus' size=1 style='width: 100%;'>";
		contentSelect = contentSelect + contentString;
		contentSelect = contentSelect + "</select>";
	var queryString='';
	queryString=queryString+'emailSelected='+emailSelected;
	fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'multiSelectEmails.html?'+queryString,
		type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		beforeSend: function (){
			if($('#leftDiv').css('display')!='none'){
				$(".viewData").trigger('click');
			}
			$('#lightcontentSelection').append('<div id="commonOverlay" style="z-index:23 !important;"></div>');
			document.getElementById('lightcontentselect').style.display='none';
	   		document.getElementById('fadecontentselect').style.display='none';
	        showProgressBar();
         },complete: function (){
        	 	$('#txtEmailType').val(type);
            	hideProgressBar();
               	document.getElementById('lightcontentselect').style.display='block';
       		 	$('#lightcontentselect').css('border','4px solid #125D84');
	     	 	$('#lightcontentselect').css('top','0%');
	     	 	$('#lightcontentselect').css('left','15%');
	     	  	var cenH=$('#center').parent().height();
	     	 	var dataH=cenH - 50;
		     	$('.slidingDivselect').css('height',dataH+"px");
        		
       			$('#lightcontentselect').css('border','3px solid #34549A');
       			$('.slidingDivselect').css('width','100%');
       			var width = $('.slidingDivselect').width();
       			var w1=(width/2) - 10;
       			var w2= 60;
        			
        		$('.slidingDivselect #Column:nth-child(1)').css('width',(w1-100)+'px');
       			$('.slidingDivselect #Column:nth-child(2)').css('width',w2+'px');
       			$('.slidingDivselect #Column:nth-child(3)').css('width',(w1+90)+'px');
       		 	var divH = $('.slidingDivselect').height() - 75;
       			$('.slidingDivselect > #Column:eq(0) > .display1').dataTable( {
       		 		"scrollY":divH+"px",
       		 		"scrollCollapse": true,
       		 		"paging": false,
       		 		"searching": false,
       		 		"info": false,
       		 		"ordering": false,
       		 		"destroy": false,
       		 		"bAutoWidth": false,
       		        "columns": [
       		                  { width: "100%" }
       		              ]
     			 }); 
     			 $('.slidingDivselect > #Column:eq(2) > .display1').dataTable({
      		 		"scrollY":divH+"px",
      		 		"scrollCollapse": true,
      		 		"paging": false,
      		 		"searching": false,
      		 		"info": false,
      		 		"ordering": false,
      		 		"destroy": false,
      		 		"bAutoWidth": false,
      		        "columns": [
      		                  { width: "60%" },
             				  { width: "40%" }
      		              ]
     			});
        				
       			if($('.dataTables_scrollBody').length>0){
       				$('.slidingDivselect > #Column:eq(0) > #gridtableID_wrapper .dataTables_scroll .dataTables_scrollBody').css('height',divH+"px");
       		    	$('.slidingDivselect > #Column:eq(0) > #gridtableID_wrapper .dataTables_scroll .dataTables_scrollBody').css('max-height',divH+"px");
       		
       		    	$('.slidingDivselect > #Column:last > #gridtableID_wrapper .dataTables_scroll .dataTables_scrollBody').css('height',divH+"px");
       		    	$('.slidingDivselect > #Column:last > #gridtableID_wrapper .dataTables_scroll .dataTables_scrollBody').css('max-height',divH+"px");
       		    	
       		    }
       			var excludeMenuNameListV = emailSelected.split(";");
       			var excludeMenuNameListVStatus = emailSelectedStatus.split(";");

       			for(var sam=0;sam <excludeMenuNameListV.length;sam++){
       				if(stringHasValue(excludeMenuNameListV[sam]) && excludeMenuNameListV[sam]!="&#xA"){
        				$('#test').append("<tr data-name='' id='remove"+sam+"'><td style='text-align:left;' id='t'><a id='aID' style='cursor:default !important;' title='"+excludeMenuNameListV[sam]+"' href='#'>"+excludeMenuNameListV[sam]+"</a></td> <td id='checkStatus"+sam+"'>"+contentSelect+"</td></tr>");
        				$('#checkStatus'+sam+' > select').val(excludeMenuNameListVStatus[sam]);
        				$('#checkStatus'+sam+' > select').trigger("liszt:updated");
   	   				}
       			}
       		    $('tbody#test > tr').each(function(i) {
       			    $(this).attr('onClick',"fnRemoveSelect('remove"+i+"')");
       		    }); 
       		    $( "tbody#test > tr:odd" ).attr( "class", "odd");
       			$( "tbody#test > tr:even" ).attr( "class", "even");
       			
       		 },success: function(output) {
	       	 	 if(output!="" && output!="0"){ 
	       		 	 $('#lightcontentselect').html(output);
	       		 	 if(stringHasValue(popUpSelectedDesc)){
	       				//document.getElementById('txtemailTo').value=popUpSelectedDesc;
	       		 	 }
	       	      }else{
	       	 		  $('#lightcontentselect').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/></p>');
	       	      }
       		}
	 });
}
function fnScheduleNow(){
	var queryString='';
	queryString = $("form#frmSelfBIScheduleReport").serialize();
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'scheduleNowEmailOption.html?'+queryString,
		  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	 	  beforeSend: function (){
	 		 document.getElementById('lightcontentselect').style.display='none';
		   		document.getElementById('fadecontentselect').style.display='none';	
        		    showProgressBar();
     	 	  },complete: function (){
	          	hideProgressBar();
	          	document.getElementById('lightcontentselect').style.display='block';
		   		document.getElementById('fadecontentselect').style.display='block';
		   		$('#lightcontentselect').css('height','auto');
		   		$('#lightcontentselect').css('width','auto');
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
function fnHashVariables(target1,Desc,title){
	var valTarget1 = document.getElementById(target1).value;
	    if(title =="Connectivity Details"){            
	    	var query = "select VARIABLE_NAME from VISION_DYNAMIC_HASH_VAR WHERE VARIABLE_TYPE=2 AND VARIABLE_STATUS = 0 "
				var tileType = 'VPNDIRECTFTP';
				query =  query+" AND VARIABLE_SCRIPT LIKE ___"+tileType+"---! ";
					                                                                
				if(stringHasValue(valTarget1)){
					query =  query+" AND VARIABLE_NAME LIKE ___"+valTarget1+"---! ";
				}
				query = query + " ORDER BY VARIABLE_NAME";
				fnQueryString(target1, '', '', "<message:message code='variable'/> <message:message code='name'/>", '', '', title, query, 1,"VARIABLE_NAME");
	    }else if(title =="Connectivity Details Readiness"){            
	    	var query = "select VARIABLE_NAME from VISION_DYNAMIC_HASH_VAR WHERE VARIABLE_TYPE=2 AND VARIABLE_STATUS = 0 "
				var tileType = 'VPN';
				query =  query+" AND VARIABLE_SCRIPT LIKE ___"+tileType+"---! ";
					                                                                
				if(stringHasValue(valTarget1)){
					query =  query+" AND VARIABLE_NAME LIKE ___"+valTarget1+"---! ";
				}
				query = query + " ORDER BY VARIABLE_NAME";
				fnQueryString(target1, '', '', "<message:message code='variable'/> <message:message code='name'/>", '', '', title, query, 1,"VARIABLE_NAME");
	    }else if(title =="Database Connectivity Details"){
	    	var query = "select VARIABLE_NAME from VISION_DYNAMIC_HASH_VAR WHERE VARIABLE_TYPE=2 AND SCRIPT_TYPE='MACROVAR' AND VARIABLE_STATUS = 0 "
	    		if(stringHasValue(title)){
	    			var tileType1 = '{DATABASE_TYPE';
			    	query =  query+" AND VARIABLE_SCRIPT LIKE '"+tileType1+"---! ";
	    		}		                                                                
	    		if(stringHasValue(valTarget1)){
	    			query =  query+" AND VARIABLE_NAME LIKE ___"+valTarget1+"---! ";
	    		}
	    		query = query + " ORDER BY VARIABLE_NAME";
	    		fnQueryString(target1, '', '', "<message:message code='variable'/> <message:message code='name'/>", '', '', title, query, 1,"VARIABLE_NAME");	
	    }else{
	    	var query = "select VARIABLE_NAME from VISION_DYNAMIC_HASH_VAR WHERE VARIABLE_TYPE=2  AND VARIABLE_STATUS = 0 "
	    		if(stringHasValue(title)){
		        	var	tileType2 ='{CONNECTIVITY_TYPE';
		        	var	tileType3 =	'{DATABASE_TYPE';
		        	query =  query+" AND VARIABLE_SCRIPT NOT LIKE '"+tileType2+"---! ";
		        	query =  query+" AND VARIABLE_SCRIPT NOT LIKE '"+tileType3+"---! ";
	        	}
	        	if(stringHasValue(valTarget1)){
	    			query =  query+" AND VARIABLE_NAME LIKE ___"+valTarget1+"---! ";
	        	}
	        	query = query + " ORDER BY VARIABLE_NAME";	
	        	fnQueryString(target1, '', '', "<message:message code='variable'/> <message:message code='name'/>", '', '', title, query, 1,"VARIABLE_NAME");		   
       }
 }
function fnDbConnectivityDetailsPop(lstdataTypePop,txtDataDetPop){
	var txtDatabaseConnectivityDetails=document.getElementById('txtDataDetPop').value;
	var lstDbConnectivityType=document.getElementById('lstdataTypePop').value;
	var terminal = document.getElementById(lstdataTypePop);
    var selectedText = terminal.options[terminal.selectedIndex].text;
	var queryString='';
		queryString = $("#frmDataAcq").serialize();
		queryString=queryString+'&DbConDet='+txtDatabaseConnectivityDetails;
		queryString=queryString+'&DbConType='+lstDbConnectivityType;
		queryString=queryString+'&SelectedText='+selectedText;
		
	if(document.getElementById('lightcontent')){
        var c=$('#lightcontent').attr('class');
	    if(c!='white_overlaycontent ui-draggable expand' && c!='white_overlaycontent ui-draggable expand1' && c!='white_overlaycontent expand' && c!='white_overlaycontent expand1'){
			$(".slidingDiv").slideToggle();
			$(this).toggleClass("expanded");
			if(screen.height<=768){
				$('.white_overlaycontent').toggleClass("expand1");
			}else{
				$('.white_overlaycontent').toggleClass("expand");
			}
	    }
	}
	if(ajx_req1){
	   ajx_req1.abort();
	}
	fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'dbConnectivityDetailsPopDynamic.html',
		type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		cache: false,
		data: queryString,
		beforeSend: function (){
 	  		document.getElementById('lightcontentreviewMapping').style.display='none';
			document.getElementById('fadecontentreviewMapping').style.display='none';	
			showProgressBar();
		},complete: function (){
			hideProgressBar();
			document.getElementById('lightcontentreviewMapping').style.display='block';
			document.getElementById('fadecontentreviewMapping').style.display='block';
			
			if(document.getElementById('txtPopDbConnectivityType')){
				/*Check URL is inserted in DB*/
				if(document.getElementById('htxtpopDburl')){
					if(stringHasValue(document.getElementById('htxtpopDburl').value)){
						document.getElementById('txtpopDburl').value=document.getElementById('htxtpopDburl').value;
					}
				}else{
					/*URL not der means form URL based on Input text*/
					if(document.getElementById('txtPopDbConnectivityType').value == "ORACLE"){
						fnGenerateOralceConnectionURL();
					}else if(document.getElementById('txtPopDbConnectivityType').value == "MYSQL"){
						fnGenerateMySqlConnectionURL();
					}else if(document.getElementById('txtPopDbConnectivityType').value == "MSSQL"){
						fnGenerateMsSqlConnectionURL();
					}else if(document.getElementById('txtPopDbConnectivityType').value == "POSTGRESQL"){
						fnGeneratePostgreSqlConnectionURL();
					}else if(document.getElementById('txtPopDbConnectivityType').value == "SYBASE"){
						fnGenerateSybaseConnectionURL();
					}
				}
			}
			
		},success: function(output) {
			if(output!="" && output!="0"){
				$('#lightcontentreviewMapping').html(output);
	               $("#lightcontentreviewMapping" ).draggable({
				        containment: "body",
				        cursor: "move",
				        handle:".wowwindow-controlbar"
					});
			}else{
				$('#fadecontentreviewMapping').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/></p>');
				 $("#lightcontentreviewMapping" ).draggable({
				        containment: "body",
				        cursor: "move",
				        handle:".wowwindow-controlbar"
					});
			}
		}
	});
}
 function fnTimePick(obj,SlNo){
	 	var time =obj.value;
		var arr = time.split(':');
			if(stringHasValue(arr[0])&&stringHasValue(arr[1])){
				var options = {
						now: arr[0]+':'+arr[1],
						twentyFour: true,  //Display 24 hour format, defaults to false
						upArrow: 'wickedpicker__controls__control-up',  //The up arrow class selector to use, for custom CSS
						downArrow: 'wickedpicker__controls__control-down', //The down arrow class selector to use, for custom CSS
						close: 'wickedpicker__close', //The close class selector to use, for custom CSS
						hoverState: 'hover-state', //The hover state class to use, for custom CSS
						title: 'Timepicker' //The Wickedpicker's title
				    };
				$('#'+obj.id).wickedpicker(options,SlNo);
			}else{
				var today = new Date();
				var options = {
					now: today.getHours()+':'+today.getMinutes(),
			        twentyFour: true,  //Display 24 hour format, defaults to false
			        upArrow: 'wickedpicker__controls__control-up',  //The up arrow class selector to use, for custom CSS
			        downArrow: 'wickedpicker__controls__control-down', //The down arrow class selector to use, for custom CSS
			        close: 'wickedpicker__close', //The close class selector to use, for custom CSS
			        hoverState: 'hover-state', //The hover state class to use, for custom CSS
			        title: 'Timepicker' //The Wickedpicker's title
			    };
				$('#'+obj.id).wickedpicker(options,SlNo);
			}
	}
 	function enableScriptMagBr(){
 		if($('#lstBurstScriptType').val() == "MACROVAR"){
 			$('#imgBurstScrImg').css('display','inline-block');
 			$('#popImgBurstScriptDetails').css('display','inline-block');
 		}else{
 			$('#imgBurstScrImg').css('display','none');
 			$('#popImgBurstScriptDetails').css('display','none');
 		}
 	}
 	function enableScriptMagRe(){
 		if($('#lstReadinessScriptType').val() == "MACROVAR"){
 			$('#imgRedScrImg').css('display','inline-block');
 			$('#popImgReadScriptDetails').css('display','inline-block');
 		}else{
 			$('#imgRedScrImg').css('display','none');
 			$('#popImgReadScriptDetails').css('display','none');
 		}
 	}
 	function fnDataScriptPopup(txtparams,messagecode){
 		var txtParamDet=document.getElementById(txtparams).value;  
 		var txtParamMes="";
 		if(messagecode =="Preactivity Script")
 			txtParamMes="preactivityScripts";
 		else if(messagecode =="Acquisition Readiness Script")
 			txtParamMes="acquisitionReadinessScripts";
 		else if(messagecode =="Source Server Script")
 			txtParamMes="sourceServerScript";
 		else if(messagecode =="Target Server Script")
 			txtParamMes="targetServerScript";
 		else if(messagecode =="Integrity Script Name")
 			txtParamMes="integrityScriptName";
 		
 		var queryString='';
 			//queryString = $("#frmDataAcq").serialize();
 			queryString=queryString+'ScriptDet='+txtParamDet;
 			queryString=queryString+'&ScriptMes='+txtParamMes;
 			
 		if(document.getElementById('lightcontent')){
 	        var c=$('#lightcontent').attr('class');
 		    if(c!='white_overlaycontent ui-draggable expand' && c!='white_overlaycontent ui-draggable expand1' && c!='white_overlaycontent expand' && c!='white_overlaycontent expand1'){
 				$(".slidingDiv").slideToggle();
 				$(this).toggleClass("expanded");
 				if(screen.height<=768){
 					$('.white_overlaycontent').toggleClass("expand1");
 				}else{
 					$('.white_overlaycontent').toggleClass("expand");
 				}
 		    }
 		}
 		if(ajx_req1){
 			ajx_req1.abort();
 		}
 		fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'scriptsDetailsPopDynamic.html',
 			type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
 			data: queryString,
 			beforeSend: function (){
 	 	  		document.getElementById('lightcontentreviewMapping').style.display='none';
 				document.getElementById('fadecontentreviewMapping').style.display='none';	
 				showProgressBar();
 			},complete: function (){
 				hideProgressBar();
 				document.getElementById('lightcontentreviewMapping').style.display='block';
 				document.getElementById('fadecontentreviewMapping').style.display='block';
 				$('#lightcontentreviewMapping').css('left','35%');
 			},success: function(output) {
 				if(output!="" && output!="0"){
 					$('#lightcontentreviewMapping').html(output);
 				}else{
 					$('#fadecontentreviewMapping').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/></p>');
 				}
 			}
 		});
 	}
</script>
<div class="wowwindow-controlbar">
	<div class="close" style="cursor: pointer; margin-top: 5px;"
		onClick="lightcloseSelfBI('Query');"></div>
	<div class="wowwindow-title"><%=vcReportGenerationVb.getReportId()%>
	</div>
</div>
<div class="slidingDivSelection" style="display: block; background-color: #fff; height:450px; width: 100%; border: none !important; padding-bottom: 0px !important;padding-top: 0px !important;">

	<form name="frmSelfBIScheduleReport" method="POST" id="frmSelfBIScheduleReport">
		<input type="hidden" id="actionType" name="actionType" value="<%=actionType%>" autocomplete="off">
		<input type="hidden" id="strSeverity" name="strSeverity" value="<%=strSeverity%>" autocomplete="off">
		<input type="hidden" id="strResult" name="strResult" value="<%=strResult%>" autocomplete="off">
		<input type="hidden" id="hiddVisonUserId" name="hiddVisonUserId"value="" autocomplete="off">
		<input type="hidden" id="txtformatType" name="hiddtxtformatType" value=""autocomplete="off">
		<input type="hidden" id="hiddtxtpromptValue1" name="hiddtxtpromptValue1" value="" autocomplete="off">
		<input type="hidden" id="hiddtxtpromptValue1Desc" name="hiddtxtpromptValue1Desc" value="" autocomplete="off">
		<input type="hidden" id="txtReportEmptyFlag" name="schBlankReportFlag" value="<%=ValidationUtil.isValid(vcReportGenerationVb.getSchBlankReportFlag())?vcReportGenerationVb.getSchBlankReportFlag():""%>" autocomplete="off">
		<input type="hidden" id="txtReportId" name="hiddtxtReportId" value="<%=vcReportGenerationVb.getReportId()%>" autocomplete="off">
		<input type="hidden" id="txtReportId" name="reportId" value="<%=vcReportGenerationVb.getReportId()%>" autocomplete="off">
		<input type="hidden" id="txtReportType" name="reportType" value="<%=vcReportGenerationVb.getReportType()%>" autocomplete="off">
		<input type="hidden" id="txtPromptHashVar" name="promptHashVar" value="<%=vcReportGenerationVb.getPromptHashVar()%>" autocomplete="off">
		<input type="hidden" id="txtUserId" name="userId" value="<%=vcReportGenerationVb.getUserId()%>" autocomplete="off">
		<input type="hidden" id="txtNewFlag" name="newFlag" value="<%=ValidationUtil.isValid(vcReportGenerationVb.getNewFlag())?vcReportGenerationVb.getNewFlag():""%>">
		<input type="hidden" id="hidtxtNewRadioflag" name="newChkFlag" value="" autocomplete="off">
		<!-- <input type="hidden" id="ConType" name="ConType" value="VPNDIRECTFTP" autocomplete="off"> -->
		<input type="hidden" id="hidtxtSequenceNo" name="scheduleSequenceNo" value="<%=ValidationUtil.isValid(vcReportGenerationVb.getScheduleSequenceNo())?vcReportGenerationVb.getScheduleSequenceNo():""%>" autocomplete="off">
		<input type= "hidden" name="connectivityType" id="lstConnectivityType" value='<%=ValidationUtil.isValid(vcReportGenerationVb.getConnectivityType())?vcReportGenerationVb.getConnectivityType():""%>'>
		<input type= "hidden" name="connectivityDetails" id="txtConnectivityDetails" value='<%=ValidationUtil.isValid(vcReportGenerationVb.getConnectivityDetails())?vcReportGenerationVb.getConnectivityDetails():""%>'>
		<input type= "hidden" name="readinessScripts" id="readinessScriptsHid" value='<%=ValidationUtil.isValid(vcReportGenerationVb.getReadinessScripts())?vcReportGenerationVb.getReadinessScripts():""%>'>
		<input type= "hidden" name="burstScripts" id="burstScriptsHid" value='<%=ValidationUtil.isValid(vcReportGenerationVb.getBurstScripts())?vcReportGenerationVb.getBurstScripts():""%>'>
		<input type= "hidden" name="databaseType" id="lstDatabaseType" value="<%=ValidationUtil.isValid(vcReportGenerationVb.getDatabaseType())?vcReportGenerationVb.getDatabaseType():""%>">
		<input type= "hidden" name="databaseConnectivityDetails" id="txtDatabaseConnectivityDetails" value="<%=ValidationUtil.isValid(vcReportGenerationVb.getDatabaseConnectivityDetails())?vcReportGenerationVb.getDatabaseConnectivityDetails():""%>">
		
		<input type="hidden" id="txtsourceDetPop" value="" >
		<input type="hidden" id="txttargetDetPop" value="" >
		<input type="hidden" id="txtintegrityDetPop" value="" >
		<input type="hidden" id="hiddDaysOfWeek"  name = "hiddDaysOfWeek" value="">
		<input type="hidden" id="hiddPriority"  name = "hiddPriority" value="" >
		<input type="hidden" id="hiddTimeZoneCountryCode"  name = "hiddTimeZoneCountryCode" value="" >
		
		<input type="hidden" id="hiddReadinessScriptType"  name = "hiddReadinessScriptType"  value="">
		<input type="hidden" id="hiddReadinessScript"  name = "hiddReadinessScript" value="" >
		<input type="hidden" id="hiddBurstScriptType"  name = "hiddBurstScriptType" value="" >
		<input type="hidden" id="hiddBurstScript"  name = "hiddBurstScript" value="" >
		
		<input type="hidden" id="hiddTxtFtpFileFlag"  name = "hiddTxtFtpFileFlag" value="" >
		<input type="hidden" id="hiddTxtEmailFileFlag"  name = "hiddTxtEmailFileFlag" value="" >
		<input type="hidden" id="hiddExportType"  name = "hiddExportType" value="" >
		<input type="hidden" id="hiddScheduleGroup"  name = "hiddScheduleGroup" value="" >
		<input type="hidden" id="hiddScheduleSubGroup"  name = "hiddScheduleSubGroup" value="" >
		<input type="hidden" id="hiddemailToStatus"  name = "hiddemailToStatus" value="" >
		<input type="hidden" id="hiddemailCcStatus"  name = "hiddemailCcStatus" value="" >
		<input type="hidden" id="hiddemailBccStatus"  name = "hiddemailBccStatus" value="" >
		<input type="hidden" id="hiddemailFccStatus"  name = "hiddemailFccStatus" value="" >
	    <input type="hidden" id="hiddEmailSubject"  name = "hiddEmailSubject" value="" >
	    <input type="hidden" id="hiddEmailHeader"  name = "hiddEmailHeader" value="" >
	    <input type="hidden" id="hiddEmailFooter"  name = "hiddEmailFooter" value="" >
	    <input type="hidden" id="hiddTxtPromptHashVar"  name = "hiddTxtPromptHashVar" value="" >
		<input type="hidden" id="hiddFtpConnectivityDetails"  name = "hiddFtpConnectivityDetails" value="" >
		<input type="hidden" id="hiddSchBlankReportFlag"  name = "hiddSchBlankReportFlag" value="" >
		
		<input type="hidden" id="hiddTxtIntDays"  name = "hiddTxtIntDays" value="" >
		<input type="hidden" id="hiddTxtIntHour"  name = "hiddTxtIntHour" value="" >
		<input type="hidden" id="hiddTxtIntMin"  name = "hiddTxtIntMin" value="" >
		<input type="hidden" id="hiddIntervalStartTime"  name = "hiddIntervalStartTime" value="" >
		<input type="hidden" id="hiddIntervalEndTime"  name = "hiddIntervalEndTime" value="" >
		
		<!-- <div id="topdiv"> -->
		<div id="leftDiv" style='display:none;'>
			<table class="display" id="gridtableID" style="width:100%;">
				<thead>
					<tr>
						<th class="ths" style="background: linear-gradient(#006599, #004E78) repeat scroll 0% 0% transparent !important" nowrap><message:message code="visionId"/></th>
						<th class="ths" style="background: linear-gradient(#006599, #004E78) repeat scroll 0% 0% transparent !important" nowrap><message:message code="userName"/></th>
						<th class="ths" style="background: linear-gradient(#006599, #004E78) repeat scroll 0% 0% transparent !important" nowrap><message:message code="frequency"/></th>
					</tr>
				</thead>
				<tbody>
					<%int CtrOld = 0;
					if(sequencedListLst!=null && sequencedListLst.size()>0){
						for(VcReportGenerationVb vObjMain:sequencedListLst){
						%>
						<tr style="cursor:pointer;" onclick="fnSequenceListQuery('<%=vObjMain.getScheduleSequenceNo()%>','<%=vObjMain.getVisionId()%>','<%=vObjMain.getMakerName()%>','<%=vObjMain.getReportId()%>')" id='<%=CtrOld %>n' <%if(CtrOld%2 ==0){%>  <%}else{%> <%}%>>
							<td id="t" style="padding:0px !important;">
								<%if(vObjMain.getRsScheduleStatus() ==0){%>
								<img src="images/subforApproval.png" id="imgActive" class="magimg">
								<%}else if(vObjMain.getRsScheduleStatus() ==1){%>  
								<img src="images/inProgress.png" id="imgDisable" class="magimg">
								<%}else if(vObjMain.getRsScheduleStatus() ==9){%>
								<img src="images/inComplete.gif" id="imgDelete" class="magimg">
								<%}%> 
								<a style="font-size: 9px;" title="<%=vObjMain.getReportId()%> - <%=vObjMain.getMakerName()%>" id="aID"><%=vObjMain.getVisionId()%></a>
							</td>
							<td id="t" style="padding:0px !important;">
								<a style="font-size: 9px;" id="aID" title="<%=vObjMain.getMakerName()%>"><%=(vObjMain.getMakerName()!=null?vObjMain.getMakerName():"")%></a>
							</td>
							<td id="t" style="padding:0px !important;">
								<a style="font-size: 9px;" id="aID"><%=vObjMain.getRssFrequencyDesc()%>(<%=vObjMain.getScheduleSequenceNo()%>)</a>
							</td>
						</tr>
					<%CtrOld++;}%>
					<%}%>
					<%if(sequencedListLst == null || sequencedListLst.size() < 20){
						for(; CtrOld<25; CtrOld++){%>
					  	<tr <%if(CtrOld%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>>
					  	<td id="t" style="padding:0px !important;">&nbsp;</td>
					  	<td id="t" style="padding:0px !important;">&nbsp;</td>
					  	<td id="t" style="padding:0px !important;">&nbsp;</td>
					   </tr>
					 <%}
					  } %>
				</tbody>
			
			</table>
			<div>
				<div style="display: inline-block;" ><img src="images/subforApproval.png" id="imgActive" class="magimg"> - Enabled</div>
				<div style="display: inline-block;"><img src="images/inProgress.png" id="imgActive" class="magimg"> - Disabled</div>
				<div style="display: inline-block;"><img src="images/inComplete.gif" id="imgActive" class="magimg"> - Delete</div>
			</div>
		</div>
		<div id="rightDiv">
		<div style="width:100%;padding-left:10px;">
			<table border="0"  id="tableID"  width="100%" cellpadding="0" cellspacing="1" style="text-align: left;">
			<tbody>
				<tr>
					<td>
					 <a class="viewData"><img src="images/more_dis.png" style="height: 16px;width: 15px;"/><img src="images/more.png" style="display:none;height: 16px;width: 15px;"/></a>
					</td>
				</tr>
				<tr>
					<td id="tdIDS"nowrap><message:message code="rsSchedule" /></td>
					<td id="tdIDS">
						<label <%if("New".equalsIgnoreCase(recordType)){%> style="color:green;" <%}else{%> style="color:orange;" <%}%> class="recordType"><%=recordType%></label>
						<%if(!"New".equalsIgnoreCase(recordType)){%>
							<label class="seqClass" id="sequenceTxt" style="margin-left:35px;">Sequence</label><label style="margin-left:20px;color:blue;" id="sequencelbl" class="seqClass"><%=vcReportGenerationVb.getScheduleSequenceNo()%></label>
						<%}%>					
					</td>
					<td  id="tdIDS" nowrap ><message:message code="scheduleStatus" /></td>
					<td id="tdIDS">
						<select  name=rsScheduleStatus id="rsScheduleStatus" style="width:200px;" class='chosen-select'>
						<option name="rsScheduleStatus" value="-1"><message:message code="select" /></option>
							<% for (int Ctr = 0; Ctr < arrListRssStatus.size(); Ctr++){
							vObjNumTab = (NumSubTabVb) arrListRssStatus.get(Ctr);
							if (vcReportGenerationVb.getRsScheduleStatus()== vObjNumTab.getNumSubTab()){%>
						<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
							<%}else{%>
						<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
							<%}}%>
						</select>	
					</td>
				</tr>
				<tr>
					<td nowrap id="tdIDS"  ><message:message code="visionId" /></td>
				 	<td id="tdIDS" style="width:30%;" >
						<input type="text" style="width: 200px;text-transform: uppercase" autocomplete="off" 
					 	value="<%=ValidationUtil.isValid(vcReportGenerationVb.getVisionId())?vcReportGenerationVb.getVisionId():""%>" id="txtVisionId" name="visionId" class=" x-form-text x-form-field">
					 	<img style="display: none;" src="resources/themes/images/nav_screen_23.png" onclick="fnUsers('txtVisionId', 'txtUserName', 'Vision ID')" id="imgVisionId" class="magimg">
					</td> 
					<td nowrap id="tdIDS" ><message:message code="userName"/></td>
				 	<td id="tdIDS" >
						<input type="text" style="width: 200px;" readonly="readonly" autocomplete="off" 
					 	 id="txtUserName" value="<%=ValidationUtil.isValid(vcReportGenerationVb.getMakerName())?vcReportGenerationVb.getMakerName():""%>" name="makerName" class=" x-form-text x-form-field">
					</td> 	
				</tr>
				<tr>
					<td id="tdIDS" style="white-space:nowrap;"><message:message code="priority" /></td>
					<td id="tdIDS" style="white-space:nowrap;">
						<select class='chosen-select' name="priority" id="lstpriority" style="width:200px;">
			              	<option  <%if((vcReportGenerationVb.getPriority()==1)){ %> selected <%} %> >1</option>
					        <option  <%if((vcReportGenerationVb.getPriority()==3)){ %> selected <%} %>>3</option>				
						    <option <%if((vcReportGenerationVb.getPriority()==5)){ %> selected <%} %>>5</option>
						    <option <%if((vcReportGenerationVb.getPriority()==7)){ %> selected <%} %>>7</option>
						    <option <%if((vcReportGenerationVb.getPriority()==9)){ %> selected <%} %>>10</option>
					  	</select>
					</td>
					<td nowrap id="tdIDS">Time Zone</td>
					<td  id="tdIDS">
						<select class='chosen-select' name="timeZoneCountryCode" id="lstTimeZoneCountryCode" style="width: 200px;">
						<option value="-1"><message:message code="select" /></option>
							<% if(arrListTimeZone != null){%>
								<%for (AlphaSubTabVb timeZone : arrListTimeZone) {%>
								<%if (ValidationUtil.isValid(vcReportGenerationVb.getTimeZoneCountryCode()) && vcReportGenerationVb.getTimeZoneCountryCode().equalsIgnoreCase(timeZone.getAlphaSubTab())) {%>
    							<option Selected value="<%=timeZone.getAlphaSubTab()%>"><%=timeZone.getDescription()%></option>
								<%}else{%>
									<option value="<%=timeZone.getAlphaSubTab()%>"><%=timeZone.getDescription()%></option>
								<%}%>
								<%}%>
								<%}%>
						</select>						
					</td>
				</tr>
				<tr>	
					<td nowrap id="tdIDS"><message:message code="formatType" /></td>
					<td  id="tdIDS">
						<div class="format-selector">
							  <input type="checkbox" class="weekday" title="Excel" id="chkExcel" onClick="fnFormatTypeClick(this);" onChange="fnFormatTypeClick(this)"/>
							  <label for="chkExcel">Excel</label>
							  <input type="checkbox" class="weekday" title="Html" id="chkHtml"	onClick="fnFormatTypeClick(this);" onChange="fnFormatTypeClick(this)"/>
							  <label for="chkHtml">Html</label>
							  <input type="checkbox" class="weekday" title="Pdf" id="chkPdf"	onClick="fnFormatTypeClick(this);" onChange="fnFormatTypeClick(this)"/>
							  <label for="chkPdf">PDF</label>
							<input type="hidden" value="<%=ValidationUtil.isValid(vcReportGenerationVb.getAttachXlFlag())?vcReportGenerationVb.getAttachXlFlag():"N"%>" name="attachXlFlag" id="txtExcel"/>
							<input type="hidden" value="<%=ValidationUtil.isValid(vcReportGenerationVb.getAttachHtmlFlag())?vcReportGenerationVb.getAttachHtmlFlag():"N"%>" name="attachHtmlFlag" id="txtHtml"/>
							<input type="hidden" value="<%=ValidationUtil.isValid(vcReportGenerationVb.getAttachPdfFlag())?vcReportGenerationVb.getAttachPdfFlag():"N"%>" name="attachPdfFlag" id="txtPdf"/>
						</div>
					</td>
				</tr>
				<tr>
					<td nowrap id="tdIDS"><message:message code="scheduleGroup" /></td>
					<td id="tdIDS">
						<select  class='chosen-select' name="scheduleGroup" id="txtScheduleGroup" style="width: 200px;">
						<%-- <option value="-1"><message:message code="select" /></option> --%>
							<%for (AlphaSubTabVb alphaSubTabVb : reportControl1AC) {
								if (vcReportGenerationVb.getScheduleGroup().equalsIgnoreCase(alphaSubTabVb.getAlphaSubTab())) {%>
									<option Selected value="<%=alphaSubTabVb.getAlphaSubTab()%>"><%=alphaSubTabVb.getDescription()%></option>
								<%}else{%>
									<option value="<%=alphaSubTabVb.getAlphaSubTab()%>"><%=alphaSubTabVb.getDescription()%></option>
								<%}
						}%>
						</select>						
					</td>
					<td nowrap id="tdIDS"><message:message code="schedulesubGroup"/></td>
					<td id="tdIDS">
						<select  class='chosen-select' name="scheduleSubGroup" id="txtScheduleSubGroup" style="width: 200px;">
						<%-- <option value="-1"><message:message code="select" /></option> --%>
							<%for (AlphaSubTabVb alphaSubTabVb : reportControl2AC) {
								if (vcReportGenerationVb.getScheduleSubGroup().equalsIgnoreCase(alphaSubTabVb.getAlphaSubTab())) {%>
									<option Selected value="<%=alphaSubTabVb.getAlphaSubTab()%>"><%=alphaSubTabVb.getDescription()%></option>
								<%}else{%>
									<option value="<%=alphaSubTabVb.getAlphaSubTab()%>"><%=alphaSubTabVb.getDescription()%></option>
								<%}
						}%>
						</select>						
					</td>
				</tr>
				<tr>
					<td nowrap id="tdIDS"><message:message code="frequency"/></td> 
					<td  id="tdIDS">
						<select onchange="fnChangeScheduleType()" class='chosen-select' name="rssFrequency" id="txtScheduleType" style="width: 200px;">
						<option value="-1"><message:message code="select" /></option>
							<%for (AlphaSubTabVb alphaSubTabVb : rssFrequencyAC) {
								if (vcReportGenerationVb.getRssFrequency().equalsIgnoreCase(alphaSubTabVb.getAlphaSubTab())) {%>
									<option Selected value="<%=alphaSubTabVb.getAlphaSubTab()%>"><%=alphaSubTabVb.getDescription()%></option>
								<%}else{%>
									<option value="<%=alphaSubTabVb.getAlphaSubTab()%>"><%=alphaSubTabVb.getDescription()%></option>
								<%}
						}%>
						</select>						
					</td>
					<td colspan="3" id="tdIDS" >
						<input type="hidden" id="intervalDuration" name="intervalDuration" value="<%=vcReportGenerationVb.getIntervalDuration()%>"/> 
						<input type="hidden" id="daysOfWeek" name="daysOfWeek" value="<%=vcReportGenerationVb.getDaysOfWeek()%>"/>
						<input type="hidden" id="monthOfYear" name="monthOfYear" value="<%=vcReportGenerationVb.getMonthOfYear()%>"/>
						<div id="intervalOpt" style="display: none;">
							<input type="text" style="width: 40px;text-align: right;" autocomplete="off" size="25" 
							maxlength="5" onmouseover="fnTimePick(this,0)" value="<%=ValidationUtil.isValid(vcReportGenerationVb.getIntervalStartTime())?vcReportGenerationVb.getIntervalStartTime():""%>" id="txtIntervalStartTime" name="intervalStartTime" class=" x-form-text x-form-field"> Start Time
							<input type="text" style="width: 40px;text-align: right;" autocomplete="off" size="25" 
							maxlength="2" value="<%=ValidationUtil.isValid(vcReportGenerationVb.getIntervalXDays())?vcReportGenerationVb.getIntervalXDays():""%>" id="txtIntDays" name="intervalXDays" class=" x-form-text x-form-field"> Days
							<input type="text" style="width: 40px;text-align: right;" autocomplete="off" size="25" 
							maxlength="2" value="<%=ValidationUtil.isValid(vcReportGenerationVb.getIntervalXHours())?vcReportGenerationVb.getIntervalXHours():""%>" id="txtIntHour" name="intervalXHours" class=" x-form-text x-form-field"> Hrs
							<input type="text" style="width: 40px;text-align: right;" autocomplete="off" size="25" 
							maxlength="2" value="<%=ValidationUtil.isValid(vcReportGenerationVb.getIntervalXMins())?vcReportGenerationVb.getIntervalXMins():""%>" id="txtIntMin" name="intervalXMins" class=" x-form-text x-form-field"> Mins
							<input type="text" style="width: 40px;text-align: right;" autocomplete="off" size="25" 
							maxlength="5" onmouseover="fnTimePick(this,0)" value="<%=ValidationUtil.isValid(vcReportGenerationVb.getIntervalEndTime())?vcReportGenerationVb.getIntervalEndTime():""%>" id="txtIntervalEndTime" name="intervalEndTime" class=" x-form-text x-form-field"> End Time
						</div>
						<div class="weekDays-selector" id="dailyOpt" style="display: none;">
							  <input type="checkbox" class="weekday" name="dailyMon"  id="txtDaily0"/>
							  <label for="txtDaily0">M</label>
							  <input type="checkbox" class="weekday" name="dailyTue" id="txtDaily1"/>
							  <label for="txtDaily1">T</label>
							  <input type="checkbox" class="weekday" name="dailyWed" id="txtDaily2"/>
							  <label for="txtDaily2">W</label>
							  <input type="checkbox" class="weekday" name="dailyThurs" id="txtDaily3"/>
							  <label for="txtDaily3">T</label>
							  <input type="checkbox" class="weekday" name="dailyFri" id="txtDaily4"/>
							  <label for="txtDaily4">F</label>
							  <input type="checkbox" class="weekday" name="dailySat" id="txtDaily5"/>
							  <label for="txtDaily5">S</label>
							  <input type="checkbox" class="weekday" name="dailySun" id="txtDaily6"/>
							  <label for="txtDaily6">S</label>
						 </div>
						<div class="month-selector" id="monthlyOpt" style="display: none;">
							  <input type="checkbox" class="weekday" name="dailyJan" id="txtMonthly0"/>
							  <label for="txtMonthly0">Jan</label>
							  <input type="checkbox" class="weekday" name="dailyFeb" id="txtMonthly1"/>
							  <label for="txtMonthly1">Feb</label>
							  <input type="checkbox" class="weekday" name="dailyMar" id="txtMonthly2"/>
							  <label for="txtMonthly2">Mar</label>
							  <input type="checkbox" class="weekday" name="dailyApr" id="txtMonthly3"/>
							  <label for="txtMonthly3">Apr</label>
							  <input type="checkbox" class="weekday" name="dailyMay" id="txtMonthly4"/>
							  <label for="txtMonthly4">May</label>
							  <input type="checkbox" class="weekday" name="dailyJun" id="txtMonthly5"/>
							  <label for="txtMonthly5">Jun</label>
							  <input type="checkbox" class="weekday" name="dailyJul" id="txtMonthly6"/>
							  <label for="txtMonthly6">Jul</label>
							  <input type="checkbox" class="weekday" name="dailyAug" id="txtMonthly7"/>
							  <label for="txtMonthly7">Aug</label>
							  <input type="checkbox" class="weekday" name="dailySep" id="txtMonthly8"/>
							  <label for="txtMonthly8">Sep</label>
							  <input type="checkbox" class="weekday" name="dailyOct" id="txtMonthly9"/>
							  <label for="txtMonthly9">Oct</label>
							  <input type="checkbox" class="weekday" name="dailyNov" id="txtMonthly10"/>
							  <label for="txtMonthly10">Nov</label>
							  <input type="checkbox" class="weekday" name="dailyDec" id="txtMonthly11"/>
							  <label for="txtMonthly11">Dec</label>
						</div>
					</td>
				</tr>
				<tr>
					<td nowrap id="tdIDS"><message:message code="scheduleStartDate" />&nbsp;<span style="color: red;">*</span></td>
					<td id="tdIDS" style="width: 25%">
						<input readonly maxlength="16" onclick="schStartDate();" class="x-form-text x-form-field" type="text" autocomplete="off"
							id="txtscheduleStartDate" value="<%=ValidationUtil.isValid(vcReportGenerationVb.getScheduleStartDate())?vcReportGenerationVb.getScheduleStartDate():""%>" name="scheduleStartDate" style="width: 200px; height: 20px;">
						<input id="txtsStartDatehid" name="txtsStartDatehid" value="" type="hidden" autocomplete="off">
						<div style="width: 96.8%; height: 20px; display: none;" id="divSatrtdateHid" name="divSatrtdateHid"></div>
						<div style="width: 96.8%; height: 20px; display: none;" id="divStrLessDateCompare" name="divStrLessDateCompare"></div>
					</td>
				</tr>
				<tr>
					<td id="tdIDS">Next Schedule Date</td>
					<td id="tdIDS" style="width: 25%"><input maxlength="16" type='text'
						class=" x-form-text x-form-field"  autocomplete="off"
						style="width: 200px; height: 20px;" onclick="fnNextScheduleDate()" id="txtNextScheduleDate" name="nextScheduleDate"
						value="<%=ValidationUtil.isValid(vcReportGenerationVb.getNextScheduleDate())?vcReportGenerationVb.getNextScheduleDate():""%>"/>
					</td>
					<td id="tdIDS"><message:message code="scheduleEndDate" /></td>
					<td id="tdIDS">
						<input maxlength="16" class="x-form-text x-form-field" type="text" autocomplete="off"
						id="txtendDate" onclick="testValidateEndDate()" value="<%=ValidationUtil.isValid(vcReportGenerationVb.getScheduleEndDate())?vcReportGenerationVb.getScheduleEndDate():""%>" style="width: 200px; height: 20px;" name="scheduleEndDate">
						<input id="txtsStartDatehid" name="txtsEndDatehid" value="" type="hidden" autocomplete="off">
						<div style="width: 96.8%; height: 20px; display: none;" id="divEnddateHid" name="divEnddateHid"></div>
					</td>
				</tr>
				<tr>
					<td style="width: 19.5%" nowrap id="tdIDS" class="msgEmailId"><message:message code="emailTo" /></td>
					<td id="tdIDS">
					<input type="hidden" id="txtemailToStatus" name="emailToStatus" value='<%=ValidationUtil.isValid(vcReportGenerationVb.getEmailToStatus())?vcReportGenerationVb.getEmailToStatus():""%>'/>
					<input class="x-form-text x-form-field" type="hidden" autocomplete="off"
							id="txtemailTo" value="<%=ValidationUtil.isValid(vcReportGenerationVb.getEmailTo())?vcReportGenerationVb.getEmailTo():""%>" style="width: 200px; height: 20px;" name="emailTo"> 
						<textarea title="<%=ValidationUtil.isValid(vcReportGenerationVb.getEmailTo())?vcReportGenerationVb.getEmailTo().replaceAll(";", ";&#xA;"):""%>" 
							readonly="readonly" name="emailToArea" class="txt" maxlength="2000"  onclick="fnMultiSelectEmails('TO')"
							style="width: 200px; height: 50px; border: 1px solid #29abe1; font-color: black; overflow: auto; border-width: 1px;font-size: 8px !important;"
							id="txtemailToArea" cols="85" rows="12"> <%=ValidationUtil.isValid(vcReportGenerationVb.getEmailTo())?vcReportGenerationVb.getEmailTo().replaceAll(";", ";&#xA;"):""%></textarea>
					</td>
					<td nowrap id="tdIDS"><message:message code="emailCC" />&nbsp;</td>
					<td  id="tdIDS">
					<input type="hidden" id="txtemailCCStatus" name=emailCcStatus value='<%=ValidationUtil.isValid(vcReportGenerationVb.getEmailCcStatus())?vcReportGenerationVb.getEmailCcStatus():""%>'/>
					<input class="x-form-text x-form-field" type="hidden" autocomplete="off"
							id="txtemailCC" value="<%=ValidationUtil.isValid(vcReportGenerationVb.getEmailCc())?vcReportGenerationVb.getEmailCc():""%>" style="width: 200px; height: 20px;" name="emailCc"> 
						<textarea title="<%=ValidationUtil.isValid(vcReportGenerationVb.getEmailCc())?vcReportGenerationVb.getEmailCc().replaceAll(";", ";&#xA;"):""%>" 
							readonly="readonly" name="emailCcArea" class="txt" maxlength="2000"  onclick="fnMultiSelectEmails('CC')"
							style="width: 200px; height: 50px; border: 1px solid #29abe1; font-color: black; overflow: auto; border-width: 1px;font-size: 8px !important;"
							id="txtemailCCArea" cols="85" rows="12"> <%=ValidationUtil.isValid(vcReportGenerationVb.getEmailCc())?vcReportGenerationVb.getEmailCc().replaceAll(";", ";&#xA;"):""%></textarea>
					</td>
				</tr>
				<tr>
					<td colspan="4" id="tdIDS"><div id="hrcol"></div></td>
				</tr>
				<tr>
				<td>	<u><a class="hover" style="color:blue;margin-left: 2px;" href="" onclick="fnShowHideAdv()" id="linkMonthly">Advanced Properties</a></u></td>
				</tr>
				<!-- </tbody>
			</table> 
			</div>	
			<u><a class="hover" style="color:blue;margin-left: 2px;" href="" onclick="fnShowHideAdv()" id="linkMonthly">Advanced Properties</a></u>
			<div id="advanceDiv"  style="margin-left:20px;height: 120px;overflow: auto;"> 
			<table border="0"  id="tableID"  width="100%" cellpadding="0" cellspacing="1" style="text-align: left;">
				<tbody>-->
				<tr class="advPrp">
					<td nowrap id="tdIDS">Schedule Option</td>
					<td id="tdIDS">
						<div class="format-selector2">
							<input type="checkbox" class="weekday" title="Excel" name="checkbox" id="chkEmail" value="<%=(vcReportGenerationVb.getEmailFileFlag()!=null ? vcReportGenerationVb.getEmailFileFlag():"E")%>"/>
							<label for="chkEmail">Email</label>
							<input type="checkbox" class="weekday" title="Html" name="checkbox" id="chkFtp"	value=" <%=ValidationUtil.isValid(vcReportGenerationVb.getFtpFileFlag()==null)?vcReportGenerationVb.getFtpFileFlag():"N"%>"/>
							<label for="chkFtp">FTP</label>
						
						<%-- <label for="Excel" id="lblEmail" style="margin-right: 10px;">
							<input type="checkbox" checked="checked" name="checkbox" id="chkEmail"
								value="<%=(vcReportGenerationVb.getEmailFileFlag()!=null ? vcReportGenerationVb.getEmailFileFlag():"E")%>">
								<span style='position: relative;top: -2px;left: 5px;'><message:message code="email" /></span>							
						</label>
						<label for="Html" id="lblFolder" style="margin-right: 10px;">
						<input type="checkbox" checked="checked" name="checkbox"  id="chkFtp"
								value=" <%=ValidationUtil.isValid(vcReportGenerationVb.getFtpFileFlag()==null)?vcReportGenerationVb.getFtpFileFlag():"N"%>">
								<span style='position: relative;top: -2px;left: 5px;'>FTP</span>
								 
						</label> --%>
						</div>
						<input type="hidden" value="<%=vcReportGenerationVb.getFtpFileFlag()%>" name="ftpFileFlag" id="txtFtpFileFlag"/>
						<input type="hidden" value="<%=vcReportGenerationVb.getEmailFileFlag()%>" name="emailFileFlag" id="txtEmailFileFlag"/>
					</td>
					<td nowrap  id="tdIDS">FTP Credential</td>
					<td id="tdIDS">
						<input class="x-form-text x-form-field" type="text" name="ftpConnectivityDetails"
							id="txtFTPDetail" class="txt" value="<%=ValidationUtil.isValid(vcReportGenerationVb.getFtpConnectivityDetails())?vcReportGenerationVb.getFtpConnectivityDetails():""%>"
							style="border-radius: 4px !important; width: 200px; text-transform: uppercase;" />
							<img src="images/nav_screen_23.png" id="imgFTPConnectivityDetails" class="magimg" onclick="fnHashVariables('txtFTPDetail','','Connectivity Details');fnRevDragPopUp()">
							<img src="images/Macro_Variable.png" id="popImgFTPConnectivityDetails" class="magMacrovariable" style="cursor: pointer;" onclick="fnFTPConnectivityDetailsPop();fnRevDragPopUp()">
					</td>
				</tr>
				<tr class="advPrp">
					<td nowrap id="tdIDS">Email BCC</td>
					<td  id="tdIDS">
					<input type="hidden" id="txtemailBccStatus" name="emailBccStatus" value='<%=ValidationUtil.isValid(vcReportGenerationVb.getEmailBccStatus())?vcReportGenerationVb.getEmailBccStatus():""%>'/>
					<input readonly="readonly" type="hidden" class="x-form-text x-form-field" type="text" autocomplete="off"
						id="txtEmailBcc" value="<%=ValidationUtil.isValid(vcReportGenerationVb.getEmailBcc())?vcReportGenerationVb.getEmailBcc():""%>" style="width: 200px; height: 20px;" name="emailBcc">
					<textarea title="<%=ValidationUtil.isValid(vcReportGenerationVb.getEmailBcc())?vcReportGenerationVb.getEmailBcc().replaceAll(";", ";&#xA;"):""%>"  
							readonly="readonly" name="emailBccArea" class="txt" maxlength="2000"  onclick="fnMultiSelectEmails('BCC')"
							style="width: 200px; height: 50px; border: 1px solid #29abe1; font-color: black; overflow: auto; border-width: 1px;font-size: 8px !important;"
							id="txtEmailBccArea" cols="85" rows="12" > <%=ValidationUtil.isValid(vcReportGenerationVb.getEmailBcc())?vcReportGenerationVb.getEmailBcc().replaceAll(";", ";&#xA;"):""%></textarea>
					</td>
					<td nowrap id="tdIDS">Email FCC</td>
					<td  id="tdIDS">
					<input type="hidden" id="txtemailFccStatus" name="emailFccStatus" value='<%=ValidationUtil.isValid(vcReportGenerationVb.getEmailFccStatus())?vcReportGenerationVb.getEmailFccStatus():""%>'/>
					<input readonly="readonly" type="hidden" class="x-form-text x-form-field" type="text" autocomplete="off"
						id="txtEmailFcc" onclick="fnMultiSelectEmails('FCC')"  value="<%=ValidationUtil.isValid(vcReportGenerationVb.getEmailFcc())?vcReportGenerationVb.getEmailFcc():""%>" style="width: 200px; height: 20px;" name="emailFcc">
					<textarea title="<%=ValidationUtil.isValid(vcReportGenerationVb.getEmailFcc())?vcReportGenerationVb.getEmailFcc().replaceAll(";", ";&#xA;"):""%>"  
							readonly="readonly" name="emailFccArea" class="txt" maxlength="2000"  onclick="fnMultiSelectEmails('FCC')"
							style="width: 200px; height: 50px; border: 1px solid #29abe1; font-color: black; overflow: auto; border-width: 1px;font-size: 8px !important;"
							id="txtEmailFccArea" cols="85" rows="12"> <%=ValidationUtil.isValid(vcReportGenerationVb.getEmailFcc())?vcReportGenerationVb.getEmailFcc().replaceAll(";", ";&#xA;"):""%></textarea>
					</td>
				</tr>
				<tr class="advPrp">
					<td nowrap id="tdIDS"><message:message code="blankReportFlag" />&nbsp;<span style="color: red;">*</span></td>
					<td  id="tdIDS" class="clsEmptyReportFlagTD">
						<label for="emptyReportFlag" id="lblEmptyReportFlag" style="margin-right: 10px;">
						<input type="checkbox" name="checkbox" name="schBlankReportFlag" id="chkEmptyReportFlag"
							onClick="fnEmptyReportFlagClick(this);" onChange="fnEmptyReportFlagClick(this)" value="<%=ValidationUtil.isValid(vcReportGenerationVb.getSchBlankReportFlag())?vcReportGenerationVb.getSchBlankReportFlag():"N"%>"
							style="margin-right: 5px;">
						</label>
						 <%-- <input type="hidden" value="<%=vcReportGenerationVb.getSchBlankReportFlag()%>" name="schBlankReportFlag" id="txtReportEmptyFlag"/> --%>
					</td>
					<td nowrap id="tdIDS"><message:message code="exportType" /></td>
					<td id="tdIDS">
						<select class='chosen-select'
							name=xlExportType id="lstExportType" style="width: 200px;">
							<%for (AlphaSubTabVb alphaSubTabVb : arrListXlExportType) {
								if (vcReportGenerationVb.getXlExportType().equalsIgnoreCase(alphaSubTabVb.getAlphaSubTab())) {%>
									<option Selected value="<%=alphaSubTabVb.getAlphaSubTab()%>"><%=alphaSubTabVb.getDescription()%></option>
								<%}else{%>
									<option value="<%=alphaSubTabVb.getAlphaSubTab()%>"><%=alphaSubTabVb.getDescription()%></option>
								<%}
							}%>
						</select>
					</td>
				</tr>
				<tr class="advPrp">
					<td nowrap id="tdIDS">Previous Schedule Date</td>
					<td id="tdIDS" nowrap><input readonly maxlength="16" type='text'
						class=" x-form-text x-form-field" type="text" 
						style="width: 200px;" onclick="fnPrevScheduleDate()" id="txtPrevScheduleDate" name="prevScheduleDate"
						value="<%=ValidationUtil.isValid(vcReportGenerationVb.getPrevScheduleDate())?vcReportGenerationVb.getPrevScheduleDate():""%>"/>
					</td>
					<td nowrap id="tdIDS">Next Schedule Type</td>
					<td id="tdIDS" >
						<select class='chosen-select' name="rssNextScheduleType" id="lstRssNextScheduleType" style="width:200px;">
							<option value="-1"><message:message code="select" /></option>
							 <% for (int Ctr = 0; Ctr < arrListRssNextScheduleType.size(); Ctr++){
								 vObjAlphaTab = (AlphaSubTabVb) arrListRssNextScheduleType.get(Ctr);
							if (vObjAlphaTab.getAlphaSubTab().equalsIgnoreCase(vcReportGenerationVb.getRssNextSchType())){%>
								<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription()%></option>
							<%}else{%>
								<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription()%></option>
							<%}}%>
						</select>
					</td>
				</tr>
				<tr class="advPrp">
					<td nowrap id="tdIDS">
						<label for="chkburstOption" style=""><message:message code="burstflag"/></label>
					</td>
					<td nowrap id="tdIDS">	
						<label for="PDF" id="lblPDF">
							<input type="checkbox" name="checkbox" name="burstOption" id="chkburstOption" value="<%=vcReportGenerationVb.getBurstFlag()%>" style="">
						</label>
						<%-- <input type="hidden" value="<%=vcReportGenerationVb.getBurstFlag()%>" name="burstFlag" id="hiddenBurstFlag"/> --%>
					</td> 
					<td nowrap id="tdIDS"><message:message code="burstId" />
					<td nowrap id="tdIDS">
						<input class=" x-form-text x-form-field" type="text" autocomplete="off" name="burstId"
							style="width: 200px; text-transform: UpperCase;" maxlength="12" id="txtBurstId"
							value="<%=ValidationUtil.isValid(vcReportGenerationVb.getBurstId())?vcReportGenerationVb.getBurstId():""%>"
							onkeypress="return fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);"
							onblur="fnEnterAlphaNumber(event, this);">
						<img src="images/nav_screen_23.png" class='magimgbusrt' id='imgReport' onclick="fnBurstId('txtBurstId','','<message:message code='burstId' />')" />
					</td>
				</tr>
				<tr class="advPrp">
				<td nowrap id="tdIDS">Burst Scripts Type</td>
				<td id="tdIDS" >
					<select onchange="enableScriptMagBr()" class='chosen-select' name="burstScriptsType" id="lstBurstScriptType" style="width:200px;">
						<option value="-1"><message:message code="select" /></option>
						 <% for (int Ctr = 0; Ctr < arrListReadinessScriptType.size(); Ctr++){
							 vObjAlphaTab = (AlphaSubTabVb) arrListReadinessScriptType.get(Ctr);
					if (vObjAlphaTab.getAlphaSubTab().equalsIgnoreCase(vcReportGenerationVb.getBurstScriptsType())){%>
						<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription()%></option>
					<%}else{%>
						<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription()%></option>
					<%}}%>
						</select>
						<img style="display: none;" src="images/nav_screen_23.png" id="imgBurstScrImg" class="magimg" onclick="fnHashVariables('txtPreactDetPop','','Burst Script');fnRevDragPopUp()">
						<img src="images/Macro_Variable.png" id="popImgBurstScriptDetails" class="magMacrovariable" style="cursor:pointer;display: none;"
                 			onclick="fnDataScriptPopup('txtPreactDetPop','Preactivity Script');fnRevDragPopUp();"/>
						</td>
				</tr>
				<tr class="advPrp">
					<td id="tdIDS" style="white-space:nowrap;">Burst Scripts</td>
					<td colspan="5" id="tdIDS" >
					<textarea 
					style="width: 80%; height:80px;border: 1px solid #29abe1; font-color: black; overflow: auto; border-width: 1px;"
					class=" x-form-text x-form-field" type="text"  autocomplete="off" name="burstScriptsArea"
					 id="txtPreactDetPop"><%=(ValidationUtil.isValid(vcReportGenerationVb.getBurstScripts()))? vcReportGenerationVb.getBurstScripts() : ""%></textarea>
				</td>
				</tr>
			<tr class="advPrp">
			<td nowrap id="tdIDS">Readiness Script Type</td>
			<td id="tdIDS" >
					<select onchange="enableScriptMagRe()" class='chosen-select' name="readinessScriptsType" id="lstReadinessScriptType" style="width:200px;">
					<option value="-1"><message:message code="select" /></option>
					 <% for (int Ctr = 0; Ctr < arrListReadinessScriptType.size(); Ctr++){
						 vObjAlphaTab = (AlphaSubTabVb) arrListReadinessScriptType.get(Ctr);
				if (vObjAlphaTab.getAlphaSubTab().equalsIgnoreCase(vcReportGenerationVb.getReadinessScriptsType())){%>
					<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription()%></option>
				<%}else{%>
					<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription()%></option>
				<%}}%>
					</select>
					<img style="display: none;" src="images/nav_screen_23.png" id="imgRedScrImg" class="magimg" onclick="fnHashVariables('txtReadDetPop','','Readiness Script');fnRevDragPopUp()">
					<img src="images/Macro_Variable.png" id="popImgReadScriptDetails" class="magMacrovariable" style="cursor:pointer;display: none;"
                 		onclick="fnDataScriptPopup('txtReadDetPop','<message:message code='acquisitionReadinessScripts'/>');fnRevDragPopUp();"/>
				</td>
				<td id="tdIDS" style="white-space:nowrap;"><message:message code="connectivitydetails" /></td>
				<td id="tdIDS">
					<img src="images/logdetails.gif" class='magimg' id='imgConnectivity' onclick="fnConnectPopUp('lstConnectivityType','txtConnectivityDetails','lstDatabaseType','txtDatabaseConnectivityDetails');" />
				</td>
			</tr>
			<tr class="advPrp">
			<td id="tdIDS" style="white-space:nowrap;">Readiness Scripts</td>
			<td colspan="5" id="tdIDS" >
				<textarea class=" x-form-text x-form-field" type="text"  autocomplete="off" name="readinessScriptsArea" 
				style="width: 80%; height:80px;border: 1px solid #29abe1; font-color: black; overflow: auto; border-width: 1px;"
				 id="txtReadDetPop"><%=vcReportGenerationVb.getReadinessScripts()!=null ? vcReportGenerationVb.getReadinessScripts():""%></textarea> 
			</td>
			</tr>
			<tr class="advPrp">
				<td nowrap id="tdIDS">Iteration Mins</td>
				<td  id="tdIDS">
					<input  class="x-form-text x-form-field" type="text" autocomplete="off"
						id="txtSchIterationMins" value="<%=ValidationUtil.isValid(vcReportGenerationVb.getSchIterationMins())?vcReportGenerationVb.getSchIterationMins():"0"%>" style="width: 200px; height: 20px;" name="schIterationMins">
				</td>
				<td nowrap id="tdIDS">Iteration Count</td>
				<td  id="tdIDS">
					<input  class="x-form-text x-form-field" type="text" autocomplete="off"
						id="txtSchMaxIterationCounts" value="<%=ValidationUtil.isValid(vcReportGenerationVb.getSchMaxIterationCounts())?vcReportGenerationVb.getSchMaxIterationCounts():"0"%>" style="width: 200px; height: 20px;" name="schMaxIterationCounts">
				</td>
			</tr>
			<tr class="advPrp">
				<td id="tdIDS" nowrap>Attach File Name</td>
				<td id="tdIDS">
					<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="attachFileName" style="width: 200px;"
					 id="txtattachFileName" value="<%=ValidationUtil.isValid(vcReportGenerationVb.getAttachFileName())?vcReportGenerationVb.getAttachFileName():""%>" > 
				</td>
				<td id="tdIDS" nowrap><message:message code="emailsubject"/></td>
				<td id="tdIDS">
					<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="emailSubject" style="width: 200px;"
					 id="txtEmailSubject" value="<%=ValidationUtil.isValid(vcReportGenerationVb.getEmailSubject())?vcReportGenerationVb.getEmailSubject():""%>" > 
				</td>
			</tr>	
			<tr class="advPrp">
				<td id="tdIDS" nowrap>Email Header</td>
				<td colspan="3" id="tdID">
					<textarea readonly="readonly" class="txt" name="emailHeader" id="editor1"  rows="60" cols="40">
					<%=vcReportGenerationVb.getEmailHeader() != null ? vcReportGenerationVb.getEmailHeader() : ""%></textarea>
				</td>	
			</tr>
			<tr class="advPrp">
				<td id="tdIDS" nowrap>Email Footer</td>
				<td colspan="3" id="tdIDS">
					<textarea readonly="readonly" name="emailFooter" id="editor2" rows="60" cols="40">
					<%=vcReportGenerationVb.getEmailFooter() != null ? vcReportGenerationVb.getEmailFooter() : ""%></textarea>
				</td>
			</tr>
		</tbody>
	</table>
	</div>
	</div>
	<!-- </div> -->
	<%
		if (!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length() > 0) {
			if ("F".equalsIgnoreCase(strSeverity)) {
	%>
	<script>
		actionType = '<%=actionType%>';
	</script>
	<%
		} else if ("S".equalsIgnoreCase(strSeverity)) {
	%>
	<%
		}
		}
	%>
</form>
</div>
<div style="margin: 10px 0px 0px 0px;background:#d4eef9; ">
	<table id="btnTable" border="0" align="center" style="width: 25%; margin-left: 35%;display: none;" >
		<tr>
			<td style="width: 10%"></td>
			<td width="70" id="tdRejectrec">
				<div align="center" id="imgNext">
					<a href="#" class="button next" title="Next"
						onclick="nextClickHandler();">Next</a>
				</div>
			</td>
			<td style="width: 20%"></td>
			<td width="70" id="tdRejectrec">
				<div align="center" id="imgClose">
					<a href="#" class="button reject"
						title="<message:message code="close" />"
						onclick="lightcloseSelfBI('Query')"><message:message code="close" /></a>
				</div>
			</td>
		</tr>
	</table>
	<table id="btnTableEx" border="0" align="center" style="width: 45%; margin-left: 22%;display: none;">
		<tr>
			<td style="width: 20%"></td>
			<td width="70" id="tdRejectrec">
				<div align="center" id="imgClose">
					<a style="width: 125px;" href="#" class="button approve" title="Schedule Now" onclick="fnScheduleNow()">Schedule Now</a>
				</div>
			</td>
			<td style="width: 5%"></td>
			<td width="70" id="tdRejectrec">
				<div align="center" id="imgNext">
					<a href="#" class="button next" title="Next" onclick="nextClickHandler();">Next</a>
				</div>
			</td>
			<td style="width: 5%"></td>
			<td width="70" id="tdRejectrec">
				<div align="center" id="imgCopy">
					<a href="#" class="button copy" title="Copy" onclick="fnCopySchedule()"><message:message code="copy" /></a>
				</div>
			</td>
			<td style="width: 5%"></td>
			<td width="70" id="tdRejectrec">
				<div align="center" id="imgClose">
					<a href="#" class="button reject" title="<message:message code="close" />" onclick="lightcloseSelfBI('Query')"><message:message code="close" /></a>
				</div>
			</td>
		</tr>
	</table>
</div>
<div id="lightcontent" class="white_overlaycontent">
	<div class="wowwindow-controlbar">
		<div onclick="lightcloseSelfBI();"
			title="<message:message code="clickToClose"/>"
			style="cursor: pointer; background-position: 0px 0px !important; margin-top: 5px;"
			class="x-tool x-tool-toggle x-tool-collapse-west"></div>
		<div id="show_hide" title="<message:message code="clickToMinimize"/>"
			style="margin-top: 5px; cursor: pointer;"
			class="x-tool x-tool-toggle "></div>
		<span class="wowwindow-title"><message:message code="burstId" />&nbsp;&nbsp;
			<message:message code="query" /></span>
	</div>
	<div class="slidingDiv"
		style="display: block; background-color: #000; height: 500px; width: 560px;">
	</div>
</div>
<div id="fadecontent" class="black_overlaycontent"></div>
<script type="text/javascript">

 $( "#lightcontentSelection" ).draggable({ handle: ".wowwindow-controlbar" });
 $( "#lightcontentSelection" ).attr('style','z-index: 99 !important');  
 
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
    $('#txtScheduleType').trigger("liszt:updated");
var stable;
$(document).ready(function() {
	$('#advanceDiv').css('display','none');
	fnChangeScheduleType();
	if($('#txtNewFlag').val() == "Y" || $('#txtNewFlag').val() == true){
		$('#chkEmail').prop('checked',true);
		$('#chkExcel').prop('checked',true);
		//$('#lstExportType').val("S");
		$('#lstExportType').attr('value', 'S');
		$('#lstExportType').trigger("liszt:updated");
		for(var ctr=0;ctr < 5;ctr++){
			$('#txtDaily'+ctr).prop('checked', true); 
		}
		for(var ctr=0;ctr <=12;ctr++){
			$('#txtMonthly'+ctr).prop('checked', true);
		}
		$('#lstBurstScriptType').val('NONE');
		$('#lstBurstScriptType').trigger("liszt:updated");
		$('#lstReadinessScriptType').val('NONE');
		$('#lstReadinessScriptType').trigger("liszt:updated");
		if($('#txtScheduleType').val() == 'DLY'){
			for(var ctr=0;ctr < 5;ctr++){
				$('#txtDaily'+ctr).prop('checked', true); 
			}
		}
		$('#chkFtp').prop('checked', false);
		$('#chkHtml').prop('checked', false);
		$('#chkPdf').prop('checked', false);
		document.getElementById('lstRssNextScheduleType').value = "NEAREST";
		$('#chkburstOption').prop('checked', false);
	}else{
		fncheckFormatType();
		fnCheckScheduleType();
		if($('#txtReportEmptyFlag').val() == 'Y'){
			$('#chkEmptyReportFlag').prop('checked',true);		
		}
	}
	if(actionType == "Clear"){
		$('#btnTable').css('display','block');
		$('#btnTableEx').css('display','none');
	}else if(actionType == "Query"){
		$('#btnTable').css('display','none');
		$('#btnTableEx').css('display','block');
	}else{
		$('#btnTable').css('display','block');
		$('#btnTableEx').css('display','none');
	}
	$(".weekday").click(function(){
		if($('#chkExcel').is(':checked')){
			$('#txtExcel').attr('value', 'Y');
		}
		else{
			$('#txtExcel').attr('value', 'N');
		}
		if($('#chkHtml').is(':checked')){
			$('#txtHtml').attr('value', 'Y');
		}
		else{
			$('#txtHtml').attr('value', 'N');
		}
		if($('#chkPdf').is(':checked')){
			$('#txtPdf').attr('value', 'Y');
		}
		else{
			$('#txtPdf').attr('value', 'N');
		}
	});
});

 function fncheckFormatType(){
	$('#chkHtml').prop('checked', false);
	$('#chkExcel').prop('checked', false);
	$('#chkPdf').prop('checked', false);

	if($('#txtHtml').val() == 'Y'){
		$('#chkHtml').prop('checked', true);
	}
	if($('#txtExcel').val() == 'Y'){
		$('#chkExcel').prop('checked', true);
	}
	if($('#txtPdf').val() == 'Y'){
		$('#chkPdf').prop('checked', true);
	}
	if($('#txtEmailFileFlag').val() == 'Y'){
		$('#chkEmail').prop('checked', true);
	}
	if($('#txtFtpFileFlag').val() == 'Y'){
		$('#chkFtp').prop('checked', true);
	}
	
 }
 function fnShowHideAdv(){
	 if($('.advPrp').css('display') == "none"){
		 $('.advPrp').css('display','table-row');	 
	 }else{
		 $('.advPrp').css('display','none');
	} 
 }
 function fnCheckScheduleType(){
	 if($('#txtScheduleType').val() == 'DLY'){
		 var daysOfWeek = $('#daysOfWeek').val();
		 var indvDaysOfWeek = daysOfWeek.split("");
		 $.each(indvDaysOfWeek,function(index,value){
			if(value == "Y"){
				$('#txtDaily'+index).prop('checked',true);		 
			}
		 });
	 }else if($('#txtScheduleType').val() == 'MTH'){
		 var monthOfYear = $('#monthOfYear').val();
		 var indvMonthOfYear = monthOfYear.split("");
		 $.each(indvMonthOfYear,function(index,value){
			if(value == "Y"){
				$('#txtMonthly'+index).prop('checked',true);		 
			}
		 });
		 if($('#txtMonthEnd').val() == 'Y'){
			$('#txtMonthEndCheck').prop('checked',true);
		 }
	 }
 }
 </script>
<style>
/*    table.dataTable tbody tr {
    background-color: #D8E4F4 !important;
} */
.wickedpicker{
	z-index: 999 !important;
}
#lightcontentConnect{
    z-index: 25 !important;
	background-color: #FFFFFF;
    border-top:none;
    display: none;
    left:0; 
    position: absolute;
    right: 0;
    top: 0;
    width:40%;
    margin:auto;
}
.white_overlaycontentreviewMapping {
    background-color: #FFFFFF;
    border-top: none;
    display: none;
    z-index: 1002;
    left: 0;
    max-width: 700px;
    min-width: 33%;
    position: absolute;
    right: 0;
    top: 5%;
    width: 350px;
}
#lightcontentScripts{
	min-width: 40%;
}
/* .slidingDivreviewMapping {
    border: 3px solid #34549A;
    border-top: none;
    padding-top: 10px;
} */
tbody.firstTbody td{
	text-align:left;
}
/* .odd {
	background-color: #E3F1F8 !important
}

.even {
	background-color: white !important
} */

.ui-state-default {
	border: 1px solid !important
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


.magMacrovariable{
    width: 15px !important;
    height: 15px !important;
}

</style>
 <script type="text/javascript">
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
    $('#txtScheduleType').trigger("liszt:updated");
</script>
<script>
function fnSequenceListQuery(seqNo,visionId,userName,reportId){
	if(ajx_req1){
	  	ajx_req1.abort();
   	}
	var queryString = '';
   	queryString = queryString+'sequenceNo='+ seqNo;
   	queryString = queryString+'&visionId='+ visionId;
   	queryString = queryString+'&reportId='+ reportId;
   	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'SelfBIScheduleReportSequenceList.html?'+queryString,
		 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	          beforeSend: function (){
           		    showProgressBar();
        	  },complete: function (){
		          	hideProgressBar();
		        	document.getElementById('lightcontentSelection').style.display='block';
					document.getElementById('fadecontentSelection').style.display='block';
					 $('#lightcontentSelection').css('border','4px solid #125D84');
			     	 $('#lightcontentSelection').css('top','0%');
			     	 var cenH=$('#center').parent().height();
			     	 var dataH=cenH - 50;
    			     $('.slidingDivSelection').css('height',dataH+"px");
					/* var formatTypArrayList = formatTyp.split('-');	 
				    for(i = 0; i < formatTypArrayList.length; i++){
				    	   if(formatTypArrayList[i]=="C"){
				    		   $('#chkCSV').prop('checked', true);
				    		}else if(formatTypArrayList[i]=="E"){
				    			$('#chkExcel').prop('checked', true);
				    		}else if(formatTypArrayList[i]=="P"){
				    			$('#chkPdf').prop('checked', true);
				    		}else if(formatTypArrayList[i]=="H"){
				    			$('#chkHtml').prop('checked', true);
				    		}
				    } */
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
function fnMacroChange(fieldID,tarField1,tarField2,tarField3,tarField4){
	if(document.getElementById(fieldID).value=="MACROVAR"){
		document.getElementById(tarField1).style.display = "inline-block";
		if(document.getElementById(tarField2))
			document.getElementById(tarField2).style.display = "inline-block";
		document.getElementById(tarField3).value='';
		if(document.getElementById(tarField4))
			document.getElementById(tarField4).value='';
	}else{
		document.getElementById(tarField1).style.display = "none";
		if(document.getElementById(tarField2))
			document.getElementById(tarField2).style.display = "inline-block";
		document.getElementById(tarField3).value='';
		if(document.getElementById(tarField4))
			document.getElementById(tarField4).value='';
	}
}
function fnDbConnectivityDetailsPop(lstdataTypePop,txtDataDetPop){
	var txtDatabaseConnectivityDetails=document.getElementById('txtDataDetPop').value;
	var lstDbConnectivityType='ORACLE';
	var terminal = document.getElementById(lstdataTypePop);
    var selectedText = "";
	var queryString='';
		queryString = $("#frmSelfBIScheduleReport").serialize();
		queryString=queryString+'&DbConDet='+txtDatabaseConnectivityDetails;
		queryString=queryString+'&DbConType='+lstDbConnectivityType;
		queryString=queryString+'&SelectedText='+selectedText;

	if(ajx_req1){
	   ajx_req1.abort();
	}
	fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'dbConnectivityDetailsPopupSchedule.html',
		type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		cache: false,
		data: queryString,
		beforeSend: function (){
 	  		document.getElementById('lightcontentreviewMapping').style.display='none';
			document.getElementById('fadecontentreviewMapping').style.display='none';	
			showProgressBar();
		},complete: function (){
			hideProgressBar();
			document.getElementById('lightcontentreviewMapping').style.display='block';
			document.getElementById('fadecontentreviewMapping').style.display='block';
			
			if(document.getElementById('txtPopDbConnectivityType')){
				/*Check URL is inserted in DB*/
				if(document.getElementById('htxtpopDburl')){
					if(stringHasValue(document.getElementById('htxtpopDburl').value)){
						document.getElementById('txtpopDburl').value=document.getElementById('htxtpopDburl').value;
					}
				}else{
					/*URL not der means form URL based on Input text*/
					if(document.getElementById('txtPopDbConnectivityType').value == "ORACLE"){
						fnGenerateOralceConnectionURL();
					}else if(document.getElementById('txtPopDbConnectivityType').value == "MYSQL"){
						fnGenerateMySqlConnectionURL();
					}else if(document.getElementById('txtPopDbConnectivityType').value == "MSSQL"){
						fnGenerateMsSqlConnectionURL();
					}else if(document.getElementById('txtPopDbConnectivityType').value == "POSTGRESQL"){
						fnGeneratePostgreSqlConnectionURL();
					}else if(document.getElementById('txtPopDbConnectivityType').value == "SYBASE"){
						fnGenerateSybaseConnectionURL();
					}
				}
			}
			
		},success: function(output) {
			if(output!="" && output!="0"){
				$('#lightcontentreviewMapping').html(output);
	               $("#lightcontentreviewMapping" ).draggable({
				        containment: "body",
				        cursor: "move",
				        handle:".wowwindow-controlbar"
					});
			}else{
				$('#fadecontentreviewMapping').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/></p>');
				 $("#lightcontentreviewMapping" ).draggable({
				        containment: "body",
				        cursor: "move",
				        handle:".wowwindow-controlbar"
					});
			}
		}
	});
}
function fnConnectPopUp(connType,connDet,dataType,dataDet){
	if($('#lstReadinessScriptType').val() =="NONE"){
		showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertPleaseSelectValuefor' javaScriptEscape='true' /> Readiness Script Type", "error", '');
		return  false;
	}

    var connTypeValue= document.getElementById(connType).value;
 	/* if(stringHasValue(connTypeValue)){
 		document.getElementById('lstConnectivityPop').value = connTypeValue;
 		$('#lstConnectivityPop').trigger("liszt:updated");	
 	}else{
 		document.getElementById('lstConnectivityPop').value ="-1";
 		$('#lstConnectivityPop').trigger("liszt:updated");
 	} */
	var connvalue=document.getElementById(connDet).value;
   	if(stringHasValue(connvalue)){
   		document.getElementById('txtConnectDetPop').value = connvalue;
   	}else{
   		document.getElementById('txtConnectDetPop').value = "";
   	}
   	if($('#lstReadinessScriptType').val() == 'UNIXSCRIPT'){
		$('#lstConnectivityPop').removeAttr('disabled');
		$('#lstConnectivityPop').trigger("liszt:updated");
		if(document.getElementById('lstConnectivityPop').value=="MACROVAR"){
	   		document.getElementById('imgConnectivityDetails').style.display = "inline-block";
	   		document.getElementById('popImgConnectivityDetails').style.display = "inline-block";    
	   	}else if(document.getElementById('lstConnectivityPop').value!="-1"){
	   	    document.getElementById('imgConnectivityDetails').style.display = "none";
	   	    document.getElementById('popImgConnectivityDetails').style.display = "inline-block";
	   	}
	}else{
		$('#lstConnectivityPop').attr('disabled','disabled');
		$('#lstConnectivityPop').trigger("liszt:updated");
		document.getElementById('imgConnectivityDetails').style.display = "none";
   		document.getElementById('popImgConnectivityDetails').style.display = "none";
	}
    var dataTypevalue=document.getElementById(dataType).value;
   	var dataDetvalue=document.getElementById(dataDet).value;
   	if(stringHasValue(dataDetvalue)){
   		document.getElementById('txtDataDetPop').value = dataDetvalue;
   	}else{
   	     document.getElementById('txtDataDetPop').value = "";
   	}
   	if(document.getElementById('lstdataTypePop').value=="MACROVAR"){
   		document.getElementById('imgDatabaseConnectivityDetails').style.display = "inline-block";
   		document.getElementById('popImgDatabaseConnectivityDetails').style.display = "inline-block";
   	}else if(document.getElementById('lstdataTypePop').value!="-1"){
   		document.getElementById('imgDatabaseConnectivityDetails').style.display = "none";
   		document.getElementById('popImgDatabaseConnectivityDetails').style.display = "inline-block";
   	}     
 	$('.savePopUp').attr('onClick',  "fnContSavePopUp('"+connType+"','"+connDet+"','"+dataType+"','"+dataDet+"')");
 	$('.closePopUp').attr('onClick', "fnContClosePopUp('"+connType+"','"+connDet+"','"+dataType+"','"+dataDet+"')");
 	$('#lightcontentConnect').append('<div id="commonOverlay"></div>');
 	document.getElementById('lightcontentConnect').style.display='block';
 	var h=$('#center').parent().height();
 	var Ch=(h*95)/100;
 	$('#lightcontentConnectMainDiv').css('height',Ch-50);
 	$('#lightcontentConnect > #commonOverlay').remove();
 	$("#lightcontentConnect" ).draggable({
	      containment: "body",
	      cursor: "move",
	      handle:".wowwindow-controlbar"
 	});
 	$('lightcontentSelection').append('<div id="commonOverlay" style="z-index:22 !important;"></div>');
 	return false;
}
function fnContClosePopUp(connType,connDet,dataType,dataDet,chkaccess,serverDet,startDay,starttime,endDay,endtime,index){
	/* document.getElementById('lstConnectivityPop').value="-1";
	$('#lstConnectivityPop').trigger("liszt:updated"); */
	document.getElementById('txtConnectDetPop').innerHTML="";
	document.getElementById('txtConnectDetPop').value="";
	/* document.getElementById('lstdataTypePop').value="-1";
	$('#lstdataTypePop').trigger("liszt:updated"); */
	document.getElementById('txtDataDetPop').value="";
	$('#lightcontentConnect > #commonOverlay').remove();
	document.getElementById('lightcontentConnect').style.display='none';
	$('body > #commonOverlay').remove();
	return false;
}
function fnContSavePopUp(connType,connDet,dataType,dataDet){
	 var connTypeValue = document.getElementById('lstConnectivityPop').value;
	 /* if(document.getElementById('lstConnectivityPop').value !='-1'){
	     document.getElementById(connType).value = connTypeValue;
	 }else if(document.getElementById('lstConnectivityPop').value ='-1'){
	  document.getElementById(connType).value ='-1';
	 } */	  
	 var connvalue = document.getElementById('txtConnectDetPop').value;
	 if(stringHasValue(connvalue)){
	 	document.getElementById(connDet).value = connvalue;
	 }else{
	    document.getElementById(connDet).value = "";
	 }
	 var dataTypevalue = document.getElementById('lstdataTypePop').value;
	 /* if(document.getElementById('lstdataTypePop').value !='-1'){
	    document.getElementById(dataType).value = dataTypevalue;    
	 }else if(document.getElementById('lstdataTypePop').value ='-1'){
	  document.getElementById(dataType).value ='-1';
	 } */
	 var dataDetvalue = document.getElementById('txtDataDetPop').value;
	 if(stringHasValue(dataDetvalue)){
	    document.getElementById(dataDet).value = dataDetvalue; 
	 }else{
	    document.getElementById(dataDet).value = "";
	 }
     document.getElementById('lightcontentConnect').style.display='none';
	 $('#lightcontentConnect > #commonOverlay').remove();
	 $('body > #commonOverlay').remove();
	 return false;
}
function fnConnectivityDetailsPop(txtConnectDetPop, lstConnectivityPop,type){
	 var txtConnectivityDetails=document.getElementById('txtConnectDetPop').value;
     var lstConnectivityType=document.getElementById('lstConnectivityPop').value;
     var terminal = document.getElementById(lstConnectivityPop);
     var selectedText = "MACROVAR";
     var queryString='';
		 queryString = $("#frmSelfBIScheduleReport").serialize();
		 queryString=queryString+'&conDet='+txtConnectivityDetails;
		 queryString=queryString+'&ConType='+lstConnectivityType;
		 queryString=queryString+'&SelectedText='+selectedText;
		 queryString=queryString+'&connectivityOption='+type;
		 
		 
		if(ajx_req1){
			ajx_req1.abort();
		}
		fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'FTPCredentialDetailPopup.html',
			type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
			data: queryString,
			beforeSend: function (){
				document.getElementById('lightcontentFTP').style.display='none';
				document.getElementById('fadecontentFTP').style.display='none';	
				showProgressBar();
			},complete: function (){
				hideProgressBar();
				document.getElementById('lightcontentFTP').style.display='block';
				document.getElementById('fadecontentFTP').style.display='block';
			},success: function(output) {
				if(output!="" && output!="0"){
					$('#lightcontentFTP').html(output);
						$("#lightcontentFTP" ).draggable({
						        containment: "body",
						        cursor: "move",
						        handle:".wowwindow-controlbar"
							});
				}else{
					$('#lightcontentFTP').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/></p>');
					   $("#lightcontentFTP" ).draggable({
						        containment: "body",
						        cursor: "move",
						        handle:".wowwindow-controlbar"
					});
				}
			}
		});
}
</script>
<div id="txtStatus" style="display:none;">
 	<select style="width: 150px;">
		<% for (int Ctr = 0; Ctr < arrListStatus.size(); Ctr++){
			vObjNumTab = (NumSubTabVb) arrListStatus.get(Ctr);
			if (vcReportGenerationVb.getStatus()== vObjNumTab.getNumSubTab()){%>
				<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
			<%}else{%>
				<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
			<%}}%>
	</select>
</div>

<div id="lightcontentSelect" class="white_overlaycontentreviewselection ui-draggable" style="z-index: 99 !important; display: none; border: 4px solid rgb(18, 93, 132); left: 95.625px; top: -105px;"><div id="commonOverlay" style="z-index:22 !important;"></div>
</div>
<style type="text/css">
#tdIDS{
	padding: 10px 0px 0px 0px !important;
}
.promptPopupWindow {
	width: 80%;
}
.width50Percnt {
	width: 50% !important;
}
.width100Percnt {
	width: 100% !important;
}
.left25Percnt {
	left: 25% !important;
}
#rept_bottom_left {
	width: 52%;
	background-color: #fff;
	height: 390px;
	float: left;
}
#rept_bottom_right {
	width: 47%;
	height: 390px;
	background-color: #fff;
	float: right;
}
input[type="radio"] {
	display: contents !important;
}
.borderHalfSize {
	display: none !important;
}
.weekDays-selector input {
  display: none !important;
}
.weekDays-selector input[type=checkbox] + label {
  display: inline-block;
  border-radius: 6px;
  background: #dddddd;
  height: 20px;
  width: 25px;
  margin-right: 3px;
  line-height: 20px;
  text-align: center;
  cursor: pointer;
}
.weekDays-selector input[type=checkbox]:checked + label {
  background: #2AD705;
  color: #ffffff;
}
.month-selector input {
  display: none !important;
}
.month-selector input[type=checkbox] + label {
  display: inline-block;
  border-radius: 6px;
  background: #dddddd;
  height: 20px;
  width: 25px;
  margin-right: 3px;
  line-height: 20px;
  text-align: center;
  cursor: pointer;
}
.month-selector input[type=checkbox]:checked + label {
  background: #2AD705;
  color: #ffffff;
}
.format-selector input {
  display: none !important;
}
.format-selector2 input {
  display: none !important;
}
.format-selector input[type=checkbox] + label {
  display: inline-block;
  border-radius: 6px;
  background: #dddddd;
  height: 20px;
  width: 42px;
  margin-right: 3px;
  line-height: 20px;
  text-align: center;
  cursor: pointer;
}
.format-selector input[type=checkbox]:checked + label {
  background: #2AD705;
  color: #ffffff;
}
.format-selector2 input[type=checkbox] + label {
  display: inline-block;
  border-radius: 6px;
  background: #dddddd;
  height: 20px;
  width: 42px;
  margin-right: 3px;
  line-height: 20px;
  text-align: center;
  cursor: pointer;
}
.format-selector2 input[type=checkbox]:checked + label {
  background: #29ABE1;
  color: #ffffff;
}
tbody.firstTbody td{
	text-align:left;
}
/* .odd {
	background-color: #E3F1F8 !important
}

.even {
	background-color: white !important
} */

.ui-state-default {
	border: 1px solid !important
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

#lightcontentSelection {
	border: 4px solid rgb(18, 93, 132);
	top: -10%;
	display: block;
	width: 85% !important;
	left: 7.5% !important;
}
.SeqPopReport {
	display: none;
}
.magimgbusrt {
	margin-bottom: -4px;
}

#labeltxtburstId {
	margin-left: 66px;
}

#imgReport {
	cursor: pointer;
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
.dailyOptions,.monthlyOptions{
	float: left;
	margin-left: 35px;
}
.dailyOptionsInd,.monthlyOptionsInd{
	margin-left: 4px;
}
.timeEntry-control {
	display: inline-block;
	background: url(images/article.gif) 0px 0px no-repeat !important;
	width: 20px;
	height: 20px;
	position: relative;
	top: 10px;
	left: 10px;.
}
iframe{
	border: 1px solid #29abe1 !important;
	border-radius: 4px;
}
.cleditorMain{
	height: auto !important;
	width:80% !important; 
}
.cleditorMain iframe{
	width:100% !important;
}
#leftDiv{
	width: 28%;
	float: left;
	border: 1px solid #ccc;
	overflow:auto;
	margin-top:10px;
}
#rightDiv{
	margin-top: 2px;
	overflow:auto;
}
#topdiv{
	margin: 0px 5px 10px 5px;
}
.headerCol{
	background: linear-gradient(rgba(99, 158, 189, 1), #004E78) repeat scroll 0% 0% transparent;
	filter: progid:DXImageTransform.Microsoft.Gradient(startColorstr='#006599', endColorstr='#004e78');
	background-repeat: repeat-x !important;
	padding:0.4em;
}
.advPrp{
	display:none;	
}
.ths{
    background-color: #29ABE1 !important;
    border-color: #29ABE1 !important;
    border-right: 1px solid #CCC !important;
    background: #29ABE1 !important;
}
div#leftDiv table td {
    border: 1px solid #CCC !important;
    text-align:left !important;
}
.dataTables_scrollHeadInner{
	background-color: white !important;
	background: white !important;
}
table.display td, table.display th{
    border: 1px solid #CCC !important;
}
.even {
    background-color: #FFF !important;
}
/* .odd {
    background-color: #d4eef9 !important;
} */
#lightcontentselect{
    left: 10%;
    border: 3px solid rgb(52, 84, 154);
    width: 75%;
}
#lightcontentFTP{
    left: 35%;
    border: 3px solid rgb(52, 84, 154);
    width: 425px !important;
    position:absolute;
}
.black_overlaycontentFTP{
   height: 100%;
    left: 0;
    top: 0;
    width: 100%;
}
</style>
<div id="lightcontentreviewMapping" class="white_overlaycontentreviewMapping">
	<div class="wowwindow-controlbar">
		<div onclick="lightclosereviewMapping();" title="<message:message code="clickToClose"/>" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
		<div id="show_hide" title="<message:message code="clickToMinimize"/>" style="margin-top:5px;cursor:pointer;" class="x-tool x-tool-toggle "></div>
		<span class="wowwindow-title"><message:message code="query" /></span>
	</div>
	<div class="slidingDivreviewMapping" style="display: block;background-color:#000;height:500px;">
	</div>
</div>
<div id="fadecontentreviewMapping" class="black_overlaycontentreviewMapping"></div>
<div id="lightcontentConnect" class="" style="display: none;top: 5%;border: 3px solid #005a89;border-top: none;">
 <div class="wowwindow-controlbar">
   <div onclick="fnContClosePopUp();" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
   <div class="wowwindow-title"><message:message code="connectivitydetails"/></div>
  </div>
    <div id="lightcontentConnectMainDiv" style="height:350px; overflow: auto;">
	  <table border="0" width="100%" cellspacing=0 id="tableID" style="text-align: left;">
		   <tr>
		        <td><label style="font-size:11px !important;"><message:message code="serverType"/>&nbsp;</label>
		    		<select disabled="disabled" name="lstConnectivityPop" id="lstConnectivityPop" style="width: 200px;vertical-align:middle;" class='chosen-select' onchange="fnMacroChange('lstConnectivityPop','imgConnectivityDetails','popImgConnectivityDetails','txtConnectDetPop','');">
						<%-- <option value="-1"><message:message code="select" /></option> --%>
						<%for (int Ctr = 0; Ctr < conTypeArrayC.size(); Ctr++) {
				  		    vObjAlphaTab = (AlphaSubTabVb) conTypeArrayC.get(Ctr);%>
			    		<option selected="selected" value="<%=vObjAlphaTab.getAlphaSubTab()%>"><%=vObjAlphaTab.getDescription().trim()%></option>
						<%}%>
					</select>
					 <img src="images/nav_screen_23.png" id="imgConnectivityDetails" class="magimg" style="display: none;"
						onclick="fnHashVariables('txtConnectDetPop','','<message:message code='connectivitydetails' /> Readiness')"/>
						<img src="images/Macro_Variable.png" id="popImgConnectivityDetails" class="magMacrovariable" style="cursor:pointer;display: none;"
						onclick="fnConnectivityDetailsPop('txtConnectDetPop', 'lstConnectivityPop','S');fnRevDragPopUp();"/>
		 	   </td>
		    </tr>   
		<tr>
		  <td colspan="1">
		    <label style="padding-top:10px;display:inherit;font-size:11px !important;"><message:message code="serverdetail"/>&nbsp;
			</label>
		    <textarea name="txtConnectDetPop"  id="txtConnectDetPop" class="txt" readonly="readonly"  style="border-radius: 4px !important;margin-top: 5px;border: 1px solid #29abe1;overflow: auto;width:80%;text-transform:uppercase;" rows="10"></textarea>
		     <img src="images/nav_screen_23.png" id="imgConnectivityDetails" class="magimg" style="display: none;"
				onclick="fnHashVariables('txtConnectDetPop','','<message:message code='connectivitydetails' />')"/>
				<img src="images/Macro_Variable.png" id="popImgConnectivityDetails" class="magMacrovariable" style="cursor:pointer;display: none;"
				onclick="fnConnectivityDetailsPop('txtConnectDetPop', 'lstConnectivityPop','S');fnRevDragPopUp();"/>
		    
		   </td>
		 </tr>
		 <tr><td colspan="1" id="tdID"><hr id="hrcol"></td></tr>
		    <tr>
		      <td style="padding-top:10px;">
		      	<label style="font-size:11px !important;"><message:message code="databaseType"/>&nbsp;</label>
		      	  <select name="lstdataTypePop" id="lstdataTypePop" style="width: 200px;vertical-align:middle;" class='chosen-select' onchange="fnMacroChange('lstdataTypePop','imgDatabaseConnectivityDetails','popImgDatabaseConnectivityDetails','txtDataDetPop','');">
		      	  <%-- <option value="-1"><message:message code="select" /></option> --%>
					<%for (int Ctr = 0;Ctr < dbTypeArrayC.size(); Ctr++) {
						vObjAlphaTab = (AlphaSubTabVb) dbTypeArrayC.get(Ctr);%>
							<option selected="selected" value="<%=vObjAlphaTab.getAlphaSubTab()%>"><%=vObjAlphaTab.getDescription().trim()%></option>
					<%}%>
				</select>
				 <img src="images/nav_screen_23.png" id="imgDatabaseConnectivityDetails" class="magimg" style="display: none;"
				onclick="fnHashVariables('txtDataDetPop','','<message:message code='databaseConnectivityDetails' />')"/>                                                                
			  <img src="images/Macro_Variable.png" id="popImgDatabaseConnectivityDetails" class="magMacrovariable" style="cursor:pointer;display: none;"
				onclick="fnDbConnectivityDetailsPop('lstdataTypePop','txtDataDetPop');fnRevDragPopUp();"/>
		   
		    </td>
		   </tr>
		  <tr>
		    <td>
		      <label style="padding-top:10px;display:inherit;font-size:11px !important;"><message:message code="databaseConnectivityDetails"/>
		         </label>
		      <textarea name="txtDataDetPop"  id="txtDataDetPop" class="txt" readonly="readonly"  style="border-radius: 4px !important;margin-top: 5px;border: 1px solid #29abe1;overflow: auto;width:80%;text-transform:uppercase;" rows="10"></textarea>
   		    </td>
		 </tr> 
	 </table>
	  </div> 
	   <div id="btnSaveClose"  style="background-color: #D4EEF9 !important;margin-top: 18px;">
		  <table border="0" align="center" style="background-color: #D4EEF9 !important;margin-left: 25%;width: 50%;">
			    <tr>
			      <td id="tdApproverec" width="70">
			        <div align="center" id="imgSave1">
			  	   		<a href="#" style="width: 60px" class="button save savePopUp" onclick="fnConnectPopUp()" id="buttonSave" title="<message:message code="save"/>"><message:message code="save" /></a>
			        </div>
			        </td>
			        <td id="tdApproverec" width="70">
				        <div align="center" id="imgSave1">
				      		 <a href="#" style="width: 60px" class="button reject closePopUp" onclick="fnContClosePopUp()" id="buttonSaveClose" title="<message:message code="close"/>"><message:message code="close" /></a>
				        </div>
			      </td>  
			  </tr>
		  </table>
	 </div>
</div>