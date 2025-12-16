<%@page import="org.apache.poi.hssf.record.chart.ChartFRTInfoRecord"%>
<%@page import="org.springframework.scheduling.SchedulingTaskExecutor"%>
<%@page import="com.vision.util.ValidationUtil"%>
<%@include file="taglib_includes.jsp" %>
<%@include file="MagnifierFunction.jsp"%>
<%@page import="com.vision.util.CommonUtils"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@page import="com.vision.wb.ProductBusinessRemapsWb"%>
<%@page import="com.vision.vb.ScheduleReportVb"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.vb.VcReportGenerationVb"%>
<%@page import="com.vision.vb.ScheduleControlsVb"%>
<%@page import="com.vision.vb.VisionUsersVb"%>
<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@include file="StringUtils.jsp"%>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<%	/* JSP Variables Initialisation */
  	String actionType = "Clear";
  	String strMakerName       = "";
  	String strResult = "";
  	String strSeverity = "S";
  	int Ctr =0;
  	int pageSize = 20;
	String strVerifierName    = "";
	int intRecCount           = 0;
	ExceptionCode exceptionCode = null;
	ScheduleControlsVb scheduleControlsVb = new ScheduleControlsVb();
	VcReportGenerationVb vcReportGenerationVb = new VcReportGenerationVb();
	ArrayList<VcReportGenerationVb> scheduleControlList     = null;
	ArrayList arrListRssStatus = null;
	NumSubTabVb vObjNumTab   = null;
	ArrayList<AlphaSubTabVb> nodeAC = new ArrayList<AlphaSubTabVb>();
	AlphaSubTabVb vObjAlphaTab = null;
	ArrayList<AlphaSubTabVb> arrListXlExportType = new ArrayList<AlphaSubTabVb>();
	ArrayList<AlphaSubTabVb> reportControl1AC = new ArrayList<AlphaSubTabVb>();
	ArrayList<AlphaSubTabVb> reportControl2AC = new ArrayList<AlphaSubTabVb>();
	ArrayList<AlphaSubTabVb> rssFrequencyAC = new ArrayList<AlphaSubTabVb>();
	ArrayList<AlphaSubTabVb> arrListTimeZone = new ArrayList<AlphaSubTabVb>();
	ArrayList<AlphaSubTabVb> arrListProcessStatus = new ArrayList<AlphaSubTabVb>();
	ArrayList<NumSubTabVb> arrListStatus = new ArrayList<NumSubTabVb>();
	ArrayList<NumSubTabVb> arrListRsStatus = new ArrayList<NumSubTabVb>();
	ArrayList arrListReadinessScriptType = null;
	ArrayList arrListRssNextScheduleType = null;
	String defaultCountry = "";
	ArrayList<AlphaSubTabVb> conTypeArrayC = null;
	ArrayList<AlphaSubTabVb> dbTypeArrayC = null;
	ArrayList arrListEmailType = null;
	HttpSession httpses = request.getSession();
	String chartEnableDisableStr = "";
	String chartProcessStatusStr = "";
	String chartReportFrequencyStr = "";
	VisionUsersVb visionUsersVb = new VisionUsersVb();
	int queryPopupLength = -1;
	String cronStatus= "";
	String cronName = "";
	if(session.getAttribute("userDetails")!=null)
		visionUsersVb = (VisionUsersVb)session.getAttribute("userDetails");
	if (session.getAttribute("QueryPopupResult") != null) {
		String listResult = (String) session
				.getAttribute("QueryPopupResult");
		queryPopupLength = Integer.parseInt(listResult);
	}
	if (httpses.getAttribute("pageLoadValues") != null) {
		List list = (ArrayList) httpses.getAttribute("pageLoadValues");
		if (list != null && list.size() > 0) {
			reportControl1AC = (ArrayList) list.get(0);
			reportControl2AC = (ArrayList) list.get(1);
			arrListReadinessScriptType = (ArrayList) list.get(2);
			arrListRssNextScheduleType = (ArrayList) list.get(3);
			arrListXlExportType = (ArrayList) list.get(4);
			arrListRssStatus = (ArrayList) list.get(5);
			rssFrequencyAC = (ArrayList) list.get(6);
			arrListTimeZone = (ArrayList) list.get(7);
			arrListStatus = (ArrayList) list.get(8);
			defaultCountry = (String)list.get(9);
			conTypeArrayC = (ArrayList) list.get(10);
			dbTypeArrayC = (ArrayList) list.get(11);
			arrListEmailType = (ArrayList) list.get(12);
			arrListProcessStatus = (ArrayList) list.get(13);
			arrListRsStatus= (ArrayList) list.get(14);
			scheduleControlsVb.setFromDate((String)list.get(15));
			scheduleControlsVb.setToDate((String)list.get(15));
			nodeAC = (ArrayList<AlphaSubTabVb>)list.get(16);
			exceptionCode = (ExceptionCode)list.get(17);
			scheduleControlList = (ArrayList<VcReportGenerationVb>)exceptionCode.getResponse();
			scheduleControlsVb = (ScheduleControlsVb)exceptionCode.getRequest();
			cronStatus = scheduleControlsVb.getCronStatus();
			cronName = scheduleControlsVb.getCronName();
			ArrayList chartStrlst = (ArrayList)exceptionCode.getOtherInfo();
			if(chartStrlst != null && chartStrlst.size() > 0){
				chartEnableDisableStr = (String)chartStrlst.get(0);	
				chartProcessStatusStr = (String)chartStrlst.get(1);
				chartReportFrequencyStr = (String)chartStrlst.get(2);
			}
			 	
		}
	}
	if(request.getAttribute("QueryResults")!=null){
		exceptionCode = (ExceptionCode)request.getAttribute("QueryResults");
		scheduleControlList = (ArrayList<VcReportGenerationVb>)exceptionCode.getResponse();
		scheduleControlsVb = (ScheduleControlsVb)exceptionCode.getRequest();
		ArrayList chartStrlst = (ArrayList)exceptionCode.getOtherInfo();
		if(chartStrlst != null && chartStrlst.size() > 0){
			chartEnableDisableStr = (String)chartStrlst.get(0);	
			chartProcessStatusStr = (String)chartStrlst.get(1);
			chartReportFrequencyStr = (String)chartStrlst.get(2);
		}
	}
	if(request.getAttribute("ExceptionCodeResult")!=null){
		ExceptionCode exceptionCode2 = (ExceptionCode)request.getAttribute("ExceptionCodeResult");
		exceptionCode = (ExceptionCode)exceptionCode2.getResponse();
		actionType = exceptionCode2.getActionType();
		scheduleControlList = (ArrayList<VcReportGenerationVb>)exceptionCode.getResponse();
		scheduleControlsVb = (ScheduleControlsVb)exceptionCode.getRequest();
		ArrayList chartStrlst = (ArrayList)exceptionCode.getOtherInfo();
		if(chartStrlst != null && chartStrlst.size() > 0){
			chartEnableDisableStr = (String)chartStrlst.get(0);	
			chartProcessStatusStr = (String)chartStrlst.get(1);
			chartReportFrequencyStr = (String)chartStrlst.get(2);
		}
		strResult = exceptionCode2.getErrorMsg();
		strResult = strResult.replace("'", "");
		strResult = strResult.replace('"', ' ');
		strResult = strResult.replaceAll("  ", "");
		strResult = strResult.trim();
		if(exceptionCode2.getErrorCode() == 1){
			strSeverity = "S";
		}else{
			strSeverity = "F";
			if(strResult.indexOf("]; ORA-")>0)
				strResult = strResult.substring(0, strResult.indexOf("]; ORA-"));
		}
	}
	if(scheduleControlList != null){
		intRecCount = scheduleControlList.size();
	}
	
	String popup  ="";
	int intDisplaySize     = 20;
	String strLastMove     = "";
	pageSize = intRecCount;
	int intPreviousCount   = 0;
	int intNextCount       = 0;
	long totalRows = vcReportGenerationVb.getTotalRows();
	int index = (vcReportGenerationVb.getInternalStatus()==0 ? 1: vcReportGenerationVb.getInternalStatus());
	ResourceBundle rsb = CommonUtils.getResourceManger();
	String displayMessage = (((index-1) * pageSize) +1)+"    "+ CommonUtils.getErrorMsg("to ",rsb) +"    "+ ((index * pageSize) > vcReportGenerationVb.getTotalRows() ? vcReportGenerationVb.getTotalRows() : (index * pageSize)) +"    "+ CommonUtils.getErrorMsg("of ",rsb) +"    "+ vcReportGenerationVb.getTotalRows();
	%>
<script type="text/javascript" src="js/jquery.dataTables.js"></script>
<script>
function closethisPop(){
	document.getElementById('lightcontentselect').style.display='none';
	document.getElementById('fadecontentselect').style.display='none';
	$('body > #commonOverlay').remove();
}
<%-- var dbStatus = '<%=vcReportGenerationVb.getDbStatus()%>'; --%>
isReadOnlyScreen = true;
screenVerificationReqd = '<%=vcReportGenerationVb.isVerificationRequired()%>';
actionType = '<%=actionType%>';
actionSeverity = 'S';
recordMaker = '<%=vcReportGenerationVb.getMaker()%>';
recordIndicator = '<%=vcReportGenerationVb.getRecordIndicator()%>';
actionSeverity = '<%=strSeverity%>';

function fnOpenDetails(idx){
	var processControl = "N";
	if($('#txtProcessControl').prop('checked') == true || $('#txtProcessControl').prop('checked') == "true"){
		processControl = "Y";
	}
	var queryString='';
	queryString = queryString+"&reportId="+$('#txtReportId'+idx).html();
	queryString = queryString+"&scheduleSequenceNo="+$('#txtSequenceNo'+idx).html();
	queryString = queryString+"&visionId="+$('#txtVisionId'+idx).val();
	queryString = queryString+"&processControl="+processControl;
	
	document.getElementById('lightcontentSelection').style.left='0.2%';
	fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'ScheduleControlsAction.html?'+queryString,
	 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	 	   beforeSend: function (){
		 	   document.getElementById('lightcontentSelection').style.display='none';
		 	   document.getElementById('fadecontentSelection').style.display='none';
           	   showProgressBar();
           }, complete: function (){
	          	hideProgressBar();
	          	$('#lightcontentSelection').css('width','90%');
	          	$('#lightcontentSelection').css('top','-10%');
	          	$('#lightcontentSelection').css('left','4%');
	          	$('#lightcontentSelection').css('border-top','none');
	          	
	        	document.getElementById('lightcontentSelection').style.display='block';
				document.getElementById('fadecontentSelection').style.display='block';
				$('body').append('<div id="commonOverlay"></div>');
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
        	},
	 	     success: function(output) {
		 	 if(output!="" && output!="0"){
			 	 $('#lightcontentSelection').html(output);
		      }
		     }
	  });
}
function disableKeyFields(booleanValue){

}
function dowloadScheduleTemplate(idx,type,node){
	var fileName = $('#txtReportDescription'+idx).html()+'_'+$('#txtSequenceNo'+idx).html()+'_'+$('#hidVersionNo'+idx).val()+type;
	var queryString = "";
	queryString = queryString+'FileName='+fileName; 
	queryString = queryString+'&Node='+node;
    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU"); 
	$.ajax({
	    url: "downloadScheduleTemplate.html",
	    type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	    cache: false,
	    beforeSend: function (){
    		 showProgressBar();
	 	}, complete: function (){
          	hideProgressBar();
		},
    	data:queryString,
    	success: function (data, textStatus ){
	        fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU"); 
    		var myWindow =window.open("ExportXlsServlet?fileType="+type+"&fileName="+fileName+"","_blank","height=200,location=no,menubar=no,resizable=no,scrollbars=no,status=no,titlebar=no");
    	},error: function (XMLHttpRequest, textStatus, errorThrown) {
	       	$.msgBox({
				title:"<message:message code='error' javaScriptEscape='true' />",
			    content:"<message:message code='alertUnabletoperformtherequestedoperationpleasetryagainlater' javaScriptEscape='true' />",
			    type:"error"
			});
    	}
	});
}
function fnSetValue(){
	$('#txtScheduleConsoleType').val("PC");
	if($('#txtSchedule').prop('checked') == true){
		$('#txtScheduleConsoleType').val("RC");	
	}
	$('#txtConsoleType').val("RS");
	if($('#txtRsSchedule').prop('checked') == true){
		$('#txtConsoleType').val("RS");	
	}else if($('#txtRealTime').prop('checked') == true){
		$('#txtConsoleType').val("RT");
	}else if($('#txtAlert').prop('checked') == true){
		$('#txtConsoleType').val("AL");	
	}
	$('#txtProcessStatus').val("ALL");
	if($('#txtProcessStatusAll').prop('checked') == true){
		$('#txtProcessStatus').val("ALL");	
	}else if($('#txtProcessStatusUP').prop('checked') == true){
		$('#txtProcessStatus').val("UP");	
	}else if($('#txtProcessStatusIN').prop('checked') == true){
		$('#txtProcessStatus').val("IN");	
	}else if($('#txtProcessStatusPEND').prop('checked') == true){
		$('#txtProcessStatus').val("PEND");	
	}	
}
function fnQuery(){
	fnSetValue();
	fnSubmitForm("queryScheduleControls.html","frmScheduleControls");
}
function fnEnableDisableEmails(){
	var emailSelected = "";
	var emailSelectedStatus = "";
	emailSelected = $('#txtEmailID').val();
	var type =$('#lstEmailType').val();
	var contentString=$('#txtStatus > select').html();
	var contentSelect = "<select class='chosen-select' name='status' id='lstStatus' size=1 style='width: 100%;'>";
		contentSelect = contentSelect + contentString;
		contentSelect = contentSelect + "</select>";
	var queryString='';
	queryString=queryString+'emailSelected='+emailSelected;
	queryString=queryString+'&type='+type;
	fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'scheduleControlEmails.html?'+queryString,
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
	     	 	$('#lightcontentselect').css('left','20%');
	     	  	var cenH=$('#center').parent().height();
	     	 	var dataH=cenH - 50;
		     	$('.slidingDivselect').css('height',dataH+"px");
        		
       			$('#lightcontentselect').css('border','3px solid #34549A');
       			$('.slidingDivselect').css('width','100%');
       			var width = $('.slidingDivselect').width();
       			var w1=(width/2) - 10;
       			var w2= 60;
        			
        		$('.slidingDivselect #Column:nth-child(1)').css('width',(w1-40)+'px');
       			$('.slidingDivselect #Column:nth-child(2)').css('width',w2+'px');
       			$('.slidingDivselect #Column:nth-child(3)').css('width',(w1)+'px');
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
      		                  { width: "100%"}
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
	       	      }else{
	       	 		  $('#lightcontentselect').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/></p>');
	       	      }
       		}
	 });
}
function fnValidateControl(control){
	var skipFlag = true;
	if(control == 10){
		if(!stringHasValue($('#txtVisionId').val()) && 
				$('#lstScheduleGroup').val() == "-1" &&
				$('#lstSchedulesubGroup').val() == "-1" && 
				$('#lstScheduleFrequency').val() == "-1" &&
				$('#lstNodeFilter').val() == "-1" )
		{
			skipFlag = false;
			var recCnt = $('#txtRecCount').val();
			for (var intidx=0 ; intidx < recCnt ; intidx++){
				if(document.getElementById("chk"+intidx).checked){
					skipFlag = true;
				}
			}	
		}
		if(!skipFlag){
			showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='atleastOneSkipCriteriaShouldBeSelected' javaScriptEscape='true' />", 'error', '');
			return false;
		}
	}else if(control == 0 || control == 1 || control == 9){
		var recCnt = document.frmScheduleControls.htxtoffset.value;
		for (var intidx=0 ; intidx < recCnt ; intidx++){
			if(document.getElementById("chk"+intidx).checked){
				skipFlag = true;
			}
		}	
		if(!skipFlag){
			showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertatleastonerow' javaScriptEscape='true' />", 'error', '');
			return false;
		}
	}
	return true;
}
function fnEnableDisableSchedule(statusClickVal){
	if(!fnValidateControl(statusClickVal)){
		return;
	}
	fnSetValue();
	$('#txtEnableDisableStatus').val(statusClickVal);
	if(statusClickVal == 10){
	    var contentString ="\n Effective From : <input class=' x-form-text x-form-field' type='date' autocomplete='off' "+ 
	    	" style='width: 100px;' value='' id='txtTmpSkipFrom' type='date' maxlength='10'> ";
	    	contentString = contentString + "\t To : <input class=' x-form-text x-form-field' type='date' autocomplete='off' "+ 
	    	" style='width: 100px;' value='' id='txtTmpSkipTo' maxlength='10'> ";
	    $.msgBox({
		    title:"<message:message code='confirm' javaScriptEscape='true' />",
			content:contentString,
		    type: "confirm",
		    buttons: [{ value: "<message:message code='yes' javaScriptEscape='true' />" }, { value: "<message:message code='no' javaScriptEscape='true' />" }],
		    success: function (result) {
		        if (result == "<message:message code='yes' javaScriptEscape='true' />") {
		        	if(!stringHasValue($('#txtTmpSkipFrom').val()) || !stringHasValue($('#txtTmpSkipTo').val())){
			    		return;
			    	}
			    	$('#txtSkipFrom').val($('#txtTmpSkipFrom').val());
			    	$('#txtSkipTo').val($('#txtTmpSkipTo').val());
		        	fnSubmitForm("enableDisableScheduleControls.html","frmScheduleControls");
		        }else{}
		    }
		});
		return;	
	}else{
		fnSubmitForm("enableDisableScheduleControls.html","frmScheduleControls");	
	}
}
function fnSelectallLocal(ctrlName){
	 var intCount =document.frmScheduleControls.elements.length;
	 for(var intLoop = 0; intLoop < intCount; intLoop++){
	  if (document.frmScheduleControls.elements[intLoop].disabled == false)
	   document.frmScheduleControls.elements[intLoop].checked = document.getElementById(ctrlName).checked;
	 }
		 $("table.display > tbody > tr").removeAttr('style');
		 $("table.display > tbody > tr td a").css('color','#000');
	
    $('table.display > tbody > tr td#ch input[type="checkbox"]:checked').each(function() {
			var highid=$(this).closest('tr').attr('id');
    });
}
function fnClear(){
	$("#txtCsrfPreventionSalt").prop("disabled",false);
	fnSubmitForm("clearScheduleControls.html","frmScheduleControls");
}
function navPage(d){
	var index = parseInt(document.getElementById("txtMainPageInternalStatus").value);
	if(index == 0)
		index = index + 1;
	index +=d;
	refreshDataProvider1(index);	
}
function refreshDataProvider1(start){
	disableKeyFields(false);
	document.getElementById("isPagination").value = "true";
	document.getElementById("txtMainPageCurrentPage").value = start;
	document.getElementById("txtMainPageInternalStatus").value = start;
	fnSubmitForm("queryScheduleControls.html","frmScheduleControls");
}
var table;
$(document).ready(function(){
	setTimeout(function () { fnAdjustSize();}, 100);
	$(window).resize( function () {
		table.fnAdjustColumnSizing(false);
		var t = setTimeout(function () { table.fnAdjustColumnSizing(false);}, 100);
    });
	var cenH=$('#center').parent().height();
    $('#leftPanel').css('height',(cenH-2)+'px');
    $('#rightPanel').css('height',(cenH-2)+'px');
    
    var leftPanelH = $('#leftPanel').height()/3 - 10; 
    $('#chartReportDiv1').css('height',leftPanelH+'px');
    $('#chartReportDiv2').css('height',leftPanelH+'px');
    $('#chartReportDiv3').css('height',leftPanelH+'px');
    if($('#txtProcessControl').prop('checked') == true || $('#txtProcessControl').prop('checked') == "true"){
		$('.enableDisableDiv').css('display','none');
		$('#lstProcessStatus').removeAttr('disabled','disabled');
		$('#lstProcessStatus').trigger("liszt:updated");
	}else{
		$('.enableDisableDiv').css('display','');
		$('#lstProcessStatus').attr('disabled','disabled');
		$('#lstProcessStatus').trigger("liszt:updated");
	}
});

function fnAdjustSize(){
	var cenH=$('#center').parent().height();
	var tabH = $('#tableID').height() + 75;
	var dataH=cenH - tabH 
	table=$('.display').dataTable( {
		"scrollY":""+dataH+"px",
		"scrollCollapse": true,
		"paging": false,
		"searching": false,
		"info": false,
		"ordering": false,
		"destroy": false,
		"bAutoWidth": false,
		"sScrollX": "99%",
		"sScrollXInner": "100%",
        "columns": [
                  { width: "2%" },
                  { width: "3%" },
                  { width: "6%" },
                  { width: "20%" },
                  { width: "6%" },
                  { width: "6%" },
                  { width: "7%" },
                  { width: "4%" },
                  { width: "4%" }
              ]
	     });
		if($('.dataTables_scrollBody').length>0){
	    	$('.dataTables_scrollBody').css('max-height',dataH + "px");
	    }
		table.fnAdjustColumnSizing(false);
		var t = setTimeout(function () { table.fnAdjustColumnSizing(false);}, 100);
}
function checkBoxDisableYes(chkObj,updateField){
	var name = chkObj.id;
	document.getElementById(name).value="";
	document.getElementById(name).value="N";
	document.getElementById(updateField).value="N";
	if($('#txtProcessControl').prop('checked') == true || $('#txtProcessControl').prop('checked') == "true"){
		$('.enableDisableDiv').css('display','none');
		$('#lstProcessStatus').removeAttr('disabled','disabled');
		$('#lstProcessStatus').trigger("liszt:updated");
	}else{
		$('.enableDisableDiv').css('display','');
		$('#lstProcessStatus').attr('disabled','disabled');
		$('#lstProcessStatus').trigger("liszt:updated");
	}
}
function fnClearCheckBox(chkObj){
   document.getElementById(chkObj).value="";
   document.getElementById(chkObj).value="Y";
}
function checkBoxDisableNo(chkObj,updateField){
   var name = chkObj.id;
   document.getElementById(name).value="";
   document.getElementById(name).value="Y";
   document.getElementById(updateField).value="Y";
	if($('#txtProcessControl').prop('checked') == true || $('#txtProcessControl').prop('checked') == "true"){
		$('.enableDisableDiv').css('display','none');
		$('#lstProcessStatus').removeAttr('disabled','disabled');
		$('#lstProcessStatus').trigger("liszt:updated");
	}else{
		$('.enableDisableDiv').css('display','');
		$('#lstProcessStatus').attr('disabled','disabled');
		$('#lstProcessStatus').trigger("liszt:updated");
	}
}

function fnReportIDLocalMag(txtReportId, txtReportDesc, title){
	var query = "SELECT Distinct t1.Report_ID,(Select report_description from Report_suite where Report_Id =t1.Report_ID) Report_Description from RS_Schedule t1 ";
	var country = document.getElementById(txtCountry).value;
	var leBook = document.getElementById(txtLeBook).value;
	var accountOfficer = document.getElementById(txtAccountOfficer).value;
	if(stringHasValue(leBook)){
		query =  query+" AND t1.Report_Id LIKE ___"+leBook+"---! ";
	}
	query = query + " ORDER BY t1.Report_ID ";
	fnQueryString(txtReportId, '', txtReportDesc, "<message:message code='reportId'/>", "<message:message code='description'/>", '', title, query, 2,"Report_Description");	
}

	$(function() {
		$('#txtScheduleStartDate').datepick();
		$('#txtScheduleEndDate').datepick();
		/* $('#txtSkipFrom').datepick(); */
		/* $('#txtSkipTo').datepick(); */
		
    });
	document.getElementById('idPreviousActionType').value = actionType;
	
function fnViewScheduleControls(){
	var queryString="";
	fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'rsScheduleControlsView.html?'+queryString,
		type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		beforeSend: function (){
			document.getElementById('lightcontentselect').style.display='none';
	   		document.getElementById('fadecontentselect').style.display='none';
	        showProgressBar();
         },complete: function (){
            	hideProgressBar();
               	document.getElementById('lightcontentselect').style.display='block';
               	document.getElementById('fadecontentselect').style.display='block';
               	$('body').append('<div id="commonOverlay"></div>');
       		 	$('#lightcontentselect').css('border','4px solid #125D84');
	     	 	$('#lightcontentselect').css('top','0%');
	     	 	$('#lightcontentselect').css('left','10%');
	     	  	var cenH=$('#center').parent().height();
	     	 	var dataH=cenH - 50;
	     	 	 
		     	$('.slidingDivselect').css('height',dataH+"px");
       			$('#lightcontentselect').css('border','3px solid #34549A');
       			$('.slidingDivselect').css('width','100%');
       	},success: function(output) {
       	 	 if(output!="" && output!="0"){ 
       		 	 $('#lightcontentselect').html(output);
       	     }else{
       	 		 $('#lightcontentselect').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/></p>');
       	     }
       	}
	});
}	
	
</script>
<form  action="post" name="frmScheduleControls" id="frmScheduleControls">
<input type="hidden" id="popup" name="popup"/>
<input type="hidden" id="idPreviousActionType" name="previousActionType"/>
<input type="hidden" name="MainPageInternalStatus" id="txtMainPageInternalStatus" value="<%=vcReportGenerationVb.getInternalStatus() %>"/>
<input type="hidden" name="MainPageCurrentPage" id="txtMainPageCurrentPage" value="<%=vcReportGenerationVb.getCurrentPage() %>"/>
<input type="hidden" name="MainPageTotalRows" id="txtMainPageTotalRows" value="<%=vcReportGenerationVb.getTotalRows() %>"/>
<input type="hidden" name="txtRecodCount" value="<%=intRecCount%>"/>
<input type="hidden" name="scheduleConsoleType" id="txtScheduleConsoleType" value="<%=scheduleControlsVb.getScheduleConsoleType()%>"/>
<input type="hidden" name="consoleType" id="txtConsoleType" value="<%=scheduleControlsVb.getConsoleType()%>"/>
<input type="hidden" name="txtRecodCount" id="txtRecCount" value="<%=intRecCount%>"/>
<input type="hidden" name="skipFrom" id="txtSkipFrom" value="<%=scheduleControlsVb.getSkipFrom()%>"/>
<input type="hidden" name="skipTo" id="txtSkipTo" value="<%=scheduleControlsVb.getSkipTo()%>"/>
<input type="hidden" name="txtEnableDisableStatus" id="txtEnableDisableStatus" value=""/>
<input type="hidden" name="isPagination" id="isPagination" value="false"/>
<input type="hidden" name="htxtoffset" id="htxtoffset" value="<%=intRecCount == 0 ? 1: intRecCount%>">
<input type="hidden" name="csrfPreventionSalt" id="txtCsrfPreventionSalt" value="<c:out value='${csrfPreventionSalt}'/>"/>
<div id="leftPanel">
	<div id="chartReportDiv1">
		 <div id="chartTop1Heading">RS Schedule Status</div> 
			<div id="chartDiv1" class="GaugeChart"></div>
	</div>
	<div id="chartReportDiv2" style="border-top: 1px solid #CCC;margin-top: 8px;">
		 <div id="chartTop1Heading">RS Frequency</div> 
			<div id="chartDiv2" class="GaugeChart"></div>
	</div>
	<div id="chartReportDiv3" style="border-top: 1px solid #CCC;margin-top: 8px;">
		 <div id="chartTop1Heading">RS Process Status</div> 
			<div id="chartDiv3" style="height:98% !important" class="GaugeChart"></div>
	</div>
</div>
<div id="rightPanel">
	<table border="0"  id="tableID"  width="100%" cellpadding="0" cellspacing="1">
		<tbody>
			<tr>
				<td>RS Schedule Controls</td>
				<td><u><a style="color:blue;cursor: pointer;" onclick="fnViewScheduleControls()">View</a></u></td>
				<td style="display:none;"> 
			       	<input type="radio" onClick="checkBoxDisableNo(this,'txtRsSchedule');" onChange="checkBoxDisableNo(this,'txtRsSchedule')" name="consoleType1" id="txtRsSchedule" <%if("RS".equalsIgnoreCase(scheduleControlsVb.getConsoleType())){ %>checked="checked" value="RS"<%}%>>
			        <label for="txtRsSchedule"><span></span>RS</label>
			       	<input type="radio" onClick="checkBoxDisableYes(this,'txtRsSchedule');" onChange="checkBoxDisableYes(this,'txtRsSchedule')" name="consoleType1" id="txtRealTime" <%if("RT".equalsIgnoreCase(scheduleControlsVb.getConsoleType())){ %>checked="checked" value="RT"<%}%>>
			       	<label for="txtRealTime"><span></span>RT</label>
			       	<input type="radio" onClick="checkBoxDisableYes(this,'txtRsSchedule');" onChange="checkBoxDisableYes(this,'txtRsSchedule')" name="consoleType1" id="txtAlert" <%if("AL".equalsIgnoreCase(scheduleControlsVb.getConsoleType())){ %>checked="checked" value="AL"<%}%>>
			       	<label for="txtAlert"><span></span>Alert</label>
				</td>
				<td>Console Option</td>
				<td> 
			       	<input type="radio" onClick="checkBoxDisableNo(this,'txtProcessControl');" onChange="checkBoxDisableNo(this,'txtProcessControl')" name="enableWidgets" id="txtProcessControl" <%if("PC".equalsIgnoreCase(scheduleControlsVb.getScheduleConsoleType())){ %>checked="checked" value="PC"<%}%>>
	        		<label for="txtProcessControl"><span></span>Process Control</label>
	       			<input type="radio" onClick="checkBoxDisableYes(this,'txtSchedule');" onChange="checkBoxDisableYes(this,'txtProcessControl')" name="enableWidgets" id="txtSchedule" <%if("RC".equalsIgnoreCase(scheduleControlsVb.getScheduleConsoleType())){ %>checked="checked" value="RC"<%}%>>
	       			<label for="txtSchedule"><span></span>RS Schedule</label>
				</td>
				<td nowrap >Scheduler Engine</td>
				<td>
					 <%if(cronStatus.length()>0){ %>
					<%if(cronStatus.contains(",")){
						String cronStatusArr[]=cronStatus.split(",");
						String cronNameArr[]=cronName.split(",");
						for(int i=0;i<cronStatusArr.length;i++){%>
							<div id="customerDetLabel" style="display: inline-block;margin-right: 5px;" class="nodeName<%=cronNameArr[i]%>"><%=cronNameArr[i]%>
								<%if(cronStatusArr[i].indexOf("STOPPED") >-1){ %>
									<img class="nodeStatus <%=cronNameArr[i]%>" src="images/inComplete.gif"  style="display: block;" id="buildCron" class="magimg"  />
								<%}else if(cronStatusArr[i].indexOf("STOPPING") >-1){%>
									<img class="nodeStatus <%=cronNameArr[i]%>" src="images/terminate_btn_icon.png"  style="display: block;" id="buildCron" class="magimg"  /> 
								<%}else if(cronStatusArr[i].indexOf("RUNNING") >-1){%>
									<img class="nodeStatus <%=cronNameArr[i]%>" src="images/subforApproval.png"  style="display: block;" id="buildCron" class="magimg"  /> 								
								<%}else if(cronStatusArr[i].indexOf("NOT RESPONDING") >-1){%>
									<img class="nodeStatus <%=cronNameArr[i]%>" src="images/notStarted.png"  style="display: block;" id="buildCron" class="magimg"  />
								<%}%>
							</div>
						<%}}else{%>
							<div id="customerDetLabel" style="display: inline-block;margin-right: 5px;" class="nodeName<%=cronName%>"><%=cronName%>
								<%if(cronStatus.indexOf("STOPPED") >-1){%>
									<img class="nodeStatus <%=cronName%>" src="images/inComplete.gif"  style="display: block;" id="buildCron" class="magimg"  />
								<%}else if(cronStatus.indexOf("STOPPING") >-1){%>
									<img class="nodeStatus <%=cronName%>" src="images/terminate_btn_icon.png"  style="display: block;" id="buildCron" class="magimg"  />
								<%}else if(cronStatus.indexOf("RUNNING") >-1){%>
								    <img class="nodeStatus <%=cronName%>" src="images/subforApproval.png"  style="display: block;" id="buildCron" class="magimg"  />
								<%}else if(cronStatus.indexOf("NOT RESPONDING") >-1){%>
									<img class="nodeStatus <%=cronName%>" src="images/notStarted.png"  style="display: block;" id="buildCron" class="magimg"  />
								<%}%>
							</div>
						<%}%>
					<%}%>
				</td>
			</tr>
			<tr>
				<td id="tdID" nowrap ><message:message code="scheduleStatus" /></td>
				<td id="tdID">
					<select  name="rsStatus" id="txtRsStatus" style="width:200px;" class='chosen-select'>
					<option name="rsStatus" value="-1"><message:message code="select" /></option>
						<% for (Ctr = 0; Ctr < arrListRssStatus.size(); Ctr++){
						vObjNumTab = (NumSubTabVb) arrListRssStatus.get(Ctr);
						if (scheduleControlsVb.getRsStatus() == vObjNumTab.getNumSubTab()){%>
					<option Selected value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
						<%}else{%>
					<option value = "<%=vObjNumTab.getNumSubTab()%>" >  <%=vObjNumTab.getDescription().trim()%></option>
						<%}}%>
					</select>	
				</td>
				<td id="tdID" nowrap><message:message code="visionId" /></td>
			 	<td  id="tdID">
					<input type="text" style="width: 192px;text-transform: uppercase" autocomplete="off" 
				 	value="<%=ValidationUtil.isValid(scheduleControlsVb.getVisionId())?scheduleControlsVb.getVisionId():""%>" id="txtVisionId" name="visionId" class=" x-form-text x-form-field">
				 	<img src="resources/themes/images/nav_screen_23.png" onclick="fnUsers('txtVisionId', 'txtUserName', 'Vision ID')" id="imgVisionId" class="magimg">
				</td> 
				<td id="tdID" nowrap ><message:message code="userName"/></td>
			 	<td id="tdID">
					<input type="text" style="width: 192px;" readonly="readonly" autocomplete="off" 
				 	 id="txtUserName" value="<%=ValidationUtil.isValid(scheduleControlsVb.getUserName())?scheduleControlsVb.getUserName():""%>" name="userName" class=" x-form-text x-form-field">
				</td> 	
			</tr>
			<tr>
				<td nowrap id="tdID" ><message:message code="processStatus" /></td>
					 <td id="tdID" >
					 <select class='chosen-select' name="processStatus" disabled="disabled" id="lstProcessStatus" style="width:200px;">
						<option  value="-1">All</option>
						<% for (Ctr = 0; Ctr < arrListProcessStatus.size(); Ctr++){
							vObjAlphaTab = (AlphaSubTabVb) arrListProcessStatus.get(Ctr);
							if (scheduleControlsVb.getProcessStatus().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
								<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
							<%}else{%>
								<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
						<%}}%>
					</select>
				</td>
				<td  id="tdID" nowrap><message:message code="scheduleGroup" /></td>
				<td  id="tdID">
					<select class='chosen-select' name="scheduleGroup" id="lstScheduleGroup" style="width: 200px;">
						<option value="-1"><message:message code="select" /></option>
						<%for (AlphaSubTabVb alphaSubTabVb : reportControl1AC) {
							if (scheduleControlsVb.getScheduleGroup().equalsIgnoreCase(alphaSubTabVb.getAlphaSubTab())) {%>
								<option Selected value="<%=alphaSubTabVb.getAlphaSubTab()%>"><%=alphaSubTabVb.getDescription()%></option>
							<%}else{%>
								<option value="<%=alphaSubTabVb.getAlphaSubTab()%>"><%=alphaSubTabVb.getDescription()%></option>
							<%}
						}%>
					</select>
				</td>
				<td nowrap id="tdID"><message:message code="schedulesubGroup"/></td>
				<td  id="tdID">
					<select class='chosen-select' name="schedulesubGroup" id="lstSchedulesubGroup" style="width: 200px;">
						<option value="-1"><message:message code="select" /></option>
						<%for (AlphaSubTabVb alphaSubTabVb : reportControl1AC) {
							if (scheduleControlsVb.getSchedulesubGroup().equalsIgnoreCase(alphaSubTabVb.getAlphaSubTab())) {%>
								<option Selected value="<%=alphaSubTabVb.getAlphaSubTab()%>"><%=alphaSubTabVb.getDescription()%></option>
							<%}else{%>
								<option value="<%=alphaSubTabVb.getAlphaSubTab()%>"><%=alphaSubTabVb.getDescription()%></option>
							<%}
						}%>
					</select>
				</td>
			</tr>
			<tr>
				<td nowrap id="tdID" ><message:message code="reportId" /></td>
			 	<td id="tdID" >
					<input type="text" style="width: 192px;text-transform: uppercase" autocomplete="off" 
					 value="<%=ValidationUtil.isValid(scheduleControlsVb.getReportId())?scheduleControlsVb.getReportId():""%>" id="txtReportId" name="txtReportId" class=" x-form-text x-form-field">
					 <img src="resources/themes/images/nav_screen_23.png" onclick="fnReportIDLocalMag('txtReportId', 'txtReportDescription', 'Report ID')" id="imgReportId" class="magimg">
				</td>
				<td nowrap id="tdID" ><message:message code="reportDescription" /></td>
				<td id="tdID" >
					<input type="text" style="width: 192px;text-transform: uppercase" autocomplete="off" 
					 value="<%=ValidationUtil.isValid(scheduleControlsVb.getReportDescription())?scheduleControlsVb.getReportDescription():""%>" id="txtReportDescription" name="txtReportDescription" class=" x-form-text x-form-field">
				</td>
			 	<td id="tdID" nowrap ><message:message code="node"/></td>
				<td id="tdID">
					<select  name="node" id="lstNodeFilter" style="width:200px;" class='chosen-select'>
					<option value="-1"><message:message code="select" /></option>
					<% for (AlphaSubTabVb vObject : nodeAC){
						if (scheduleControlsVb.getNode().equalsIgnoreCase(vObject.getAlphaSubTab())){%>
							<option Selected value = "<%=vObject.getAlphaSubTab()%>" >  <%=vObject.getDescription().trim()%></option>
						<%}else{%>
							<option value = "<%=vObject.getAlphaSubTab()%>" >  <%=vObject.getDescription().trim()%></option>
						<%}}%>
					</select>
				</td>
			</tr>
			<tr>
				<td nowrap id="tdID" ><message:message code="scheduleFrequency" /></td>
		 		<td id="tdID">
			 		<select class='chosen-select' name="scheduleFrequency" id="lstScheduleFrequency" style="width:200px;">
						<option  value="-1"><message:message code="select" /></option>
						<%for (AlphaSubTabVb alphaSubTabVb : rssFrequencyAC) {
							if (scheduleControlsVb.getScheduleFrequency().equalsIgnoreCase(alphaSubTabVb.getAlphaSubTab())) {%>
								<option Selected value="<%=alphaSubTabVb.getAlphaSubTab()%>"><%=alphaSubTabVb.getDescription()%></option>
							<%}else{%>
								<option value="<%=alphaSubTabVb.getAlphaSubTab()%>"><%=alphaSubTabVb.getDescription()%></option>
							<%}
						}%>
					</select>
				</td>
				<td nowrap id="tdID" ><message:message code="fromDate"/></td>
				<td id="tdID" >
					<input class=" x-form-text x-form-field" type="text"  autocomplete="off" style="width: 192px;" 
					value="<%=ValidationUtil.isValid(scheduleControlsVb.getFromDate())?scheduleControlsVb.getFromDate():""%>" name="fromDate" id="txtFromDate" maxlength=10>
				</td>
				<td nowrap id="tdID" ><message:message code="toDate"/></td>
				<td id="tdID" >
					<input class=" x-form-text x-form-field" type="text"  autocomplete="off" style="width: 192px;" 
					value="<%=ValidationUtil.isValid(scheduleControlsVb.getToDate())?scheduleControlsVb.getToDate():""%>" name="toDate" id="txtToDate" maxlength=10>
				</td>
			</tr>
			<tr>
				<td nowrap id="tdID" ><message:message code="emailType" /></td>
				 <td id="tdID" >
				 <select class='chosen-select' name="emailType" id="lstEmailType" style="width:200px;">
					<option  value="ALL">All</option>
						<% for (Ctr = 0; Ctr < arrListEmailType.size(); Ctr++){
							vObjAlphaTab = (AlphaSubTabVb) arrListEmailType.get(Ctr);
							if (scheduleControlsVb.getEmailType().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
								<option Selected value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
							<%}else{%>
								<option value = "<%=vObjAlphaTab.getAlphaSubTab()%>" >  <%=vObjAlphaTab.getDescription().trim()%></option>
						<%}}%>
					</select>
				</td>
				<td nowrap id="tdID" ><message:message code="emailID" /></td>
			 	<td id="tdID" >
					<input type="text" style="width: 192px;text-transform: uppercase" autocomplete="off" 
					 value="<%=scheduleControlsVb.getEmailId()%>" id="txtEmailID" name="emailId"  class=" x-form-text x-form-field">
					 <img src="images/add-feed.gif" onclick="fnEnableDisableEmails()" id="imgEmail" class="magimg">
				</td>
				<td id="tdID" class="enableDisableDiv" colspan="2" style="display:none;">
				<!-- <td id="tdID" colspan="2"> -->
					<input type="button" class="msgButtonNew" onclick="fnEnableDisableSchedule(0)" value="Enable" name="Enable" style="width: 20%;">
					<input type="button" class="msgButtonNew" onclick="fnEnableDisableSchedule(1)" value="Disable" name="Disable" style="width: 20%;">
					<input type="button" class="msgButtonNew" onclick="fnEnableDisableSchedule(9)" value="Delete" name="Delete" style="width: 20%;">
					<input type="button" class="msgButtonNew" onclick="fnEnableDisableSchedule(10)" value="Skip" name="Skip" style="width: 20%;">
				</td>
				
			</tr>	
		</tbody>
	</table>
	<!-- <div id="divPartC" style="float: left;width:25%">
			
	</div> -->
<div>
	<table class="display" id="gridtableID" >
		<thead>
			<tr>
				<th style="width: 2%"class="ui-state-default" nowrap><input class=checkbox type="checkbox" name="chkAll" id="chkAll" onClick="javascript:fnSelectallLocal('chkAll')"/></th>
				<th nowrap style="width: 3%" class="ui-state-default" nowrap><message:message code="seq" /></th>
		        <th nowrap style="width: 6%" class="ui-state-default" nowrap><message:message code="reportId" /></th>
		        <th nowrap style="width: 20%" class="ui-state-default" nowrap><message:message code="reportDescription" /></th>
		        <th nowrap style="width: 6%" class="ui-state-default" nowrap><message:message code="frequency" /></th>
		        <th nowrap style="width: 6%" class="ui-state-default" nowrap><message:message code="duration"/></th>
		        <th nowrap style="width: 7%" class="ui-state-default" nowrap><message:message code="status" /></th>
		        <th nowrap style="width: 4%" class="ui-state-default" nowrap><message:message code="downloads" /></th>
				<th nowrap style="width: 4%" class="ui-state-default" nowrap><message:message code="details" /></th>
          	</tr>
		</thead>
		<tbody>
			<% if (intRecCount > 0){
				for(Ctr =0;Ctr < scheduleControlList.size();Ctr++){
					VcReportGenerationVb vObjMain = (VcReportGenerationVb)scheduleControlList.get(Ctr);
				%>
				<tr id='<%=Ctr %>n' <%if(Ctr%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>>
					<td align="center" id="ch">
						<input onClick="fnEachselectall'<%=Ctr %>n')" class="checkbox" type="checkbox" name="chk<%=Ctr%>" id="chk<%=Ctr%>">
					</td>	
					<td id="t">
						<a style="padding-left:4px" id="txtSequenceNo<%=Ctr%>"><%=(vObjMain.getScheduleSequenceNo())%></a>
						<input type="hidden" name="txtSequenceNo<%=Ctr%>" value="<%=(vObjMain.getScheduleSequenceNo())%>"/>
						<input type="hidden" id="hidVersionNo<%=Ctr%>" value="<%=vObjMain.getVersionNo()%>"/>
					</td>
					<td id="t">
						<a style="padding-left:4px" id="txtReportId<%=Ctr%>"><%=(vObjMain.getReportId())%></a>
						<input type="hidden" name="txtReportId<%=Ctr%>" value="<%=(vObjMain.getReportId())%>"/>
					</td>
					<td id="t">
						<a style="padding-left:4px" id="txtReportDescription<%=Ctr%>"><%=(vObjMain.getReportDescription())%></a>
					</td>
					<td id="t">
						<a style="padding-left:4px" id="txtFrequency<%=Ctr%>"><%=vObjMain.getRssFrequency()%></a>
					</td>
					<td id="t">
						<a style="padding-left:4px" id="txtDuration<%=Ctr%>"><%=ValidationUtil.isValid(vObjMain.getIntervalStartTime())?vObjMain.getIntervalStartTime():""%></a>
					</td>
					<td id="t">
						<a style="padding-left:4px" id="txtScheduleStatus<%=Ctr%>"><%=vObjMain.getScheduleStatus()%></a>
					</td>
					<td id="t" style="text-align: center;">
						<%if("PC".equalsIgnoreCase(scheduleControlsVb.getScheduleConsoleType()) && "Completed".equalsIgnoreCase(vObjMain.getScheduleStatus())){%>
							<img src='images/drp_dwn_arw.png' class='magimg' id='imgHtmlDwn"+intIndex+"' title="HTML Download" onclick="dowloadScheduleTemplate('<%=Ctr%>','.html','<%=vObjMain.getRemoteAddress()%>')" style='height:15px;cursor:default;margin-left: 15px;cursor: pointer;'>
							<img src='images/excel_icon.gif' class='magimg' id='imgExcelDwn"+intIndex+"' title="EXCEL Download" onclick="dowloadScheduleTemplate('<%=Ctr%>','.xlsx','<%=vObjMain.getRemoteAddress()%>')" style='height:15px;cursor:default;margin-left: 15px;cursor: pointer;'>
						<%}else{%>
							<img src='images/drp_dwn_arw.png' class='magimg' id='imgHtmlDwn"+intIndex+"' title="HTML Download" style='height:15px;cursor:default;margin-left: 15px;opacity:0.5;'>
							<img src='images/excel_icon.gif' class='magimg' id='imgExcelDwn"+intIndex+"' title="EXCEL Download" style='height:15px;cursor:default;margin-left: 15px;opacity:0.5;'>
						<%}%>
						
					</td>
					<td id="t" style="text-align: center;">
						<%-- <%if("RC".equalsIgnoreCase(scheduleControlsVb.getScheduleConsoleType())){%> --%>
							<a style="padding-left:4px;color: blue;cursor: pointer;" onclick="fnOpenDetails(<%=Ctr%>)" id="txtDetails">Details</a>
						<%-- <%}else{%>
							<a style="padding-left:4px;color: #CCC;" id="txtDetails">Details</a>
						<%}%> --%>
						<input type="hidden" value='<%=vObjMain.getVisionId()%>' id="txtVisionId<%=Ctr%>" name="txtVisionId<%=Ctr%>"/>
					</td>
				</tr>	
			<%}}%>
		<!-- For Grid -->
			<%if(intRecCount<21){
				for(; Ctr<intDisplaySize; Ctr++){%>
			  	<tr <%if(Ctr%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>>
				  	<td id="t">&nbsp;</td>
				  	<td id="t">&nbsp;</td>
				  	<td id="t">&nbsp;</td>
				    <td id="t">&nbsp;</td>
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
	</div>
</div>
<%-- <div>
<%if (intRecCount >= 1  && "S".equalsIgnoreCase(strSeverity)){%>
 	<hr id="hrcol">
 	<table style="font-family:Arial;font-weight:bold;" border="0" width="100%" cellspacing=0 >
   	<tr>
    	<td width="90%" style="visibility: visible;color:#000;" >&nbsp;&nbsp;
     	<message:message code="displayingRecords" /> <%=displayMessage%>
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
</div> --%>
</form>

	<% if(!"Clear".equalsIgnoreCase(actionType) && strResult.trim().length() > 0){
		if("F".equalsIgnoreCase(strSeverity)){%>
			<script>
			actionType = '<%=vcReportGenerationVb.getPreviousActionType()%>';
			<%if(exceptionCode.getErrorCode()==16){%>
			actionType = 'Delete';
		    <%}%>
			$.msgBox({
					title:"<message:message code='error' javaScriptEscape='true' />",
				    content:"<%=strResult%>",
				    type:"error"
				});
			</script>	
	<%}else if("S".equalsIgnoreCase(strSeverity)){%>
			<script>
				$.msgBox({
				    title:"<message:message code='success' javaScriptEscape='true'/>",
				    content:"<%=strResult%>"
				});
				var limit = document.frmScheduleControls.elements.length;
				for (i=0;i<limit;i++) {
					document.frmScheduleControls.elements[i].disabled = true;
				}
			</script>
	<%}}%>
	<% if(!"Clear".equalsIgnoreCase(actionType) && ("S".equalsIgnoreCase(strSeverity))){%>
	<script language="JavaScript">
		disableKeyFields(true);
	</script>
	<%}%>
	<%if(vcReportGenerationVb.getTotalRows() > 0 && "S".equalsIgnoreCase(strSeverity)){ %>
<script language="JavaScript">
	disableKeyFields(true);
</script>
<%}%>
<div id="lightcontentreview" class="white_overlaycontentreview"
	style="z-index: 27 !important;">
	<div class="wowwindow-controlbar">
		<div onclick="lightclosereview();"
			title="<message:message code="clickToClose"/>"
			style="cursor: pointer; background-position: 0px 0px !important; margin-top: 5px;"
			class="x-tool x-tool-toggle x-tool-collapse-west"></div>
		<span class="wowwindow-title"><message:message code="burstId" />&nbsp;&nbsp;
			<message:message code='review' /></span>
	</div>
	<div class="slidingDivreview"
		style="display: block; background-color: #000; height: 500px; width: 560px;">
	</div>
</div>
<div id="fadecontentreview" class="black_overlaycontentreview"></div>
	<div id="fadecontentSelection" class="black_overlaycontentselection"></div>
<div id="lightcontentFTP" class="white_overlaycontentFTPPop" style="display: none">
	<div class="wowwindow-controlbar">
		<div onclick="lightcloseFTPMapping();" title="<message:message code="clickToClose"/>" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
		<div id="show_hide" title="<message:message code="clickToMinimize"/>" style="margin-top:5px;cursor:pointer;" class="x-tool x-tool-toggle "></div>
		<span class="wowwindow-title">FTP Credential</span>
	</div>
	<div class="slidingDiv" style="padding:0px !important;background-color:#000;height:500px;">
	</div>
</div>
<div id="fadecontentFTP" class="black_overlaycontentFTP"></div>	
<div id="lightcontent" class="white_overlaycontent">
	<div class="wowwindow-controlbar">
		<div onclick="lightclose();" title="<message:message code="clickToClose"/>"  style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
		<div id="show_hide" title="<message:message code="clickToMinimize"/>" style="margin-top:5px;cursor:pointer;" class="x-tool x-tool-toggle "></div>
		<span class="wowwindow-title"><message:message code="partialGlTranslationQuery" /></span>
	</div>
	<div class="slidingDiv" style="display: block;background-color:#000;height:500px;width:560px;">
	</div>
</div>
<div id="lightcontentSelection" class="white_overlaycontentreviewselection" style="border:3px solid #34549A !important;left: 0.2%;top:3%;width:90%;margin:auto !important;">
	<div class="wowwindow-controlbar">
		<div onclick="lightDailogPopClose();" title="<message:message code="clickToClose"/>"
			style="cursor: pointer; background-position: 0px 0px !important; margin-top: 5px;"
			class="x-tool x-tool-toggle x-tool-collapse-west"></div>
		<span class="wowwindow-title"></span>
	</div>
	<div class="slidingDivSelection"
		style="display: block; background-color: #000; height: 500px;">
	</div>
</div>
<div id="fadecontent" class="black_overlaycontent"></div>
<div id="lightcontentQueryPropmtPop" class="white_overlaycontentQuery" style="display: none;" >
	<div class="wowwindow-controlbarQuery">
	<div class="del"><a href="#" onclick="lightcloseQueryPromptPop(this);" title="Close Panel">X</a></div>
		<span class="wowwindow-titleQuery">Report Prompts</span>
	</div>
	<div class="slidingDivQueryPromptPop" style="display: block;background-color:#D4EEF9;">
	</div>
</div>
<div id="lightcontentselect" class="white_overlaycontentselect" style="display:none;z-index: 99">
	<div class="slidingDivselect" style="display: block;background-color:#FFF;width:900px;border-color: #34549A">
	</div>
</div>
<div id="fadecontentselect" class="black_overlaycontentselect" style="display:none;"></div>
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
    $(function() {
		$('#txtFromDate').datepick();
		$('#txtToDate').datepick();
	});
    function loadChart1(){
    	var chart1Data = "<%=chartEnableDisableStr%>";
    	if(stringHasValue(chart1Data)){
    	   FusionCharts.setCurrentRenderer('javascript');
    	   if( FusionCharts( "HLinearGauge" ) )  FusionCharts( "HLinearGauge" ).dispose();
    		 var HLinearGauge = new FusionCharts("FusionCharts/MSColumn3D.swf", "HLinearGauge", "100%", "97%", "0","0");
    		 HLinearGauge.setXMLData(chart1Data);	
    		 HLinearGauge.render("chartDiv1");
    	}else{
    	 	 $('#chartDiv1').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/></p>');
    	 } 
    }
    function loadChart2(){
    	var chart1Data = "<%=chartProcessStatusStr%>";
    	if(stringHasValue(chart1Data)){
    	   FusionCharts.setCurrentRenderer('javascript');
    	   if( FusionCharts( "HLinearGauge1" ) )  FusionCharts( "HLinearGauge1" ).dispose();
    		 var HLinearGauge1 = new FusionCharts("FusionCharts/MSColumn3D.swf", "HLinearGauge1", "100%", "97%", "0","0");
    		 HLinearGauge1.setXMLData(chart1Data);	
    		 HLinearGauge1.render("chartDiv3");
    	}else{
    	 	 $('#chartDiv3').html('<p style="padding:5px;color:#CCC;"><message:message code="sorryNoRecordsFound"/></p>');
    	 } 
    }
    function loadChart3(){
    	var chart1Data = "<%=chartReportFrequencyStr%>";
    	if(stringHasValue(chart1Data)){
    	   FusionCharts.setCurrentRenderer('javascript');
    	   if( FusionCharts( "HLinearGauge2" ) )  FusionCharts( "HLinearGauge2" ).dispose();
    		 var HLinearGauge2 = new FusionCharts("FusionCharts/MSColumn3D.swf", "HLinearGauge2", "100%", "97%", "0","0");
    		 HLinearGauge2.setXMLData(chart1Data);	
    		 HLinearGauge2.render("chartDiv2");
    	}else{
    	 	 $('#chartDiv2').html('<p style="padding:5px;color:#CCC;"><message:message code="sorryNoRecordsFound"/></p>');
    	 } 
    }
    loadChart1();
    loadChart2();
    loadChart3();
</script>
<% if("Modify".equalsIgnoreCase(actionType) && strResult.trim().length() > 0){
	if("F".equalsIgnoreCase(strSeverity)){%>
		<script>
		actionType = '<%=exceptionCode.getActionType()%>';
		<%if(exceptionCode.getErrorCode()==16){%>
			actionType = 'Delete';
		<%}%>
		showAlert("<message:message code='error' javaScriptEscape='true' />", "<%=strResult%>", "error", '');			
		</script>	
	<%}else if("S".equalsIgnoreCase(strSeverity)){%>
		<script>
			showAlert("<message:message code='success' javaScriptEscape='true' />", "<%=strResult%>", "success", '');
			var limit = document.frmScheduleControls.elements.length;
			for (i=0;i<limit;i++) {
				document.frmScheduleControls.elements[i].disabled = true;
			}
		</script>
<%}}%>
<style>
	.white_overlaycontentFTPPop {
	    background-color: #FFFFFF;
	    border-top: none;
	    display: none;
	    left: 25%;
	    position: absolute;
	    top: 5%;
	    z-index: 888;
	    border: 2px solid #34549A;
	}
	#lightcontentFTP {
	    display: none;
	    height: max-content;
	    width:373px;
	}
	#lightcontentSelection{
	   background-color: #FFFFFF;
	    display: none;
	    height: auto;
	    position: absolute;
	    top: 0%;
	    z-index: 25 !important;
	    left:0.2%;
	}
	.msgButtonNew{
		text-align: center;
		cursor: pointer;
		font-family: Calibri;
		background-color: #1a73e8;
		border: none;
	    border-radius: 3px;
	    color: #ffffff !important;
	    cursor: pointer;
	    font-size: 11px;
	    font-weight: bold;
	    margin: 2px;
	    height: 20px
	}
	#leftPanel{
		float: left;width: 18%;border:1px solid #CCC;
	}
	#rightPanel{
		float: right;width:81.5%;border:1px solid #CCC;overflow: auto;
	}
	#chartReportDiv1,#chartReportDiv2,#chartReportDiv3{
		width: 99%;
		border-left: 0px !important;
		margin-top: 5px;
		margin-bottom: 5px;
		text-align: center;
	}
	.GaugeChart{
	    width: 100%;
	    height: 100%;
	    text-align: center;
	    vertical-align: middle;
	    margin: 0 auto;
	}
	#chartTop1Heading{
		font-weight: bold;
	}
	#lightcontentselect{
	    left: 10%;
	    border: 3px solid rgb(52, 84, 154);
	    width: 80%;
	}
	.white_overlaycontentselect{
    background-color: #FFFFFF;
    border-top:none;
    display: none;
    left: 25%;
    position: absolute;
    top: 5%;
    z-index:888;
    border:2px solid #34549A;
	}
	.black_overlaycontentselect {
	    display: none;
	    height: 100%;
	    left: 0;
	    top: 0;
	    width: 100%;
	}
</style>

