<%@page import="com.vision.vb.AdfControlsVb"%>
<%@page import="com.vision.util.ValidationUtil"%>
<%@page import="com.vision.vb.AdfSchedulesVb"%>
<%@page import="com.vision.vb.AdfSchedulesDetailsVb"%>
<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@page import="com.vision.util.Constants"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@include file="taglib_includes.jsp" %>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<script type="text/javascript" src="js/jquery.dataTables.js"></script>
<%	
	/* JSP Variables Initialisation */
	String strCategory        = "";
  	String actionType         = "QueryResults";
  	String strResult          = "";
  	String strSeverity        = "S";
  	int Ctr                   = 0;
  	int Ctr2                  = 0;
  	boolean isModifyRecord = false;
  	String strDEFAULTCTRYLEBOOK   = "";
	String defCountry="";
	AlphaSubTabVb vObjAlphaTab = null;
	AlphaSubTabVb vObjAlphaTabCheck = null;
  	boolean isScreenFirstLoadFirst = false;
  	String strDebugMode = "";
  	String strFullBuildMode = "";
  	String opration = "Add";
  	int pageSize = 20;
  	String VisionBusinessFeedDate="";
  	HttpSession httpses       = request.getSession();
	ExceptionCode exceptionCode = null;
	AdfSchedulesVb adfSchedulesVb = new AdfSchedulesVb();
	ArrayList<AdfSchedulesDetailsVb> majorBuildAC = null;
	ArrayList<AdfControlsVb> buildControlsAC = new ArrayList();
	ArrayList recurringFrequencyArrayC = null;
	ArrayList recurringFrequencyAC = new ArrayList();
	ArrayList controlStatusArray = null;
	ArrayList PartialStatusArray = null;
	ArrayList adfProcessTypeArray = null;
	int queryPopupLength = -1;
	int buildsLength = 0;
	int buildsLengthForSelectAll = 0;
	String modifyNode = "";
	String VisionBusinessDate = "";
	String LastBusinessDate = "";
	int dateVBD=0; 
	int monthVBD=0; 
	int yearVBD=0;
	boolean dateControl = false;
	if(httpses.getAttribute("pageLoadValues") != null){
		List list = (ArrayList)httpses.getAttribute("pageLoadValues");	
		if (list != null && list.size()>0){
			recurringFrequencyArrayC = (ArrayList) list.get(1);
			for(int x=0; x < recurringFrequencyArrayC.size(); x++){
				if(x == 0){
					recurringFrequencyAC.add(x, recurringFrequencyArrayC.get(1));
				}else if(x == 1){
					recurringFrequencyAC.add(x, recurringFrequencyArrayC.get(0));
				}else{
					recurringFrequencyAC.add(x, recurringFrequencyArrayC.get(x));
				}
			}
		}
	}
	if(httpses.getAttribute("pageLoadValuesForStatus") != null){
		List list = (ArrayList)httpses.getAttribute("pageLoadValuesForStatus");
		if (list != null && list.size()>0){
			controlStatusArray = (ArrayList) list.get(0);
			PartialStatusArray = (ArrayList) list.get(1);
			adfProcessTypeArray =(ArrayList) list.get(2);
		}
	}
	if(httpses.getAttribute("DEFAULT_CTRY_LEBOOK") != null){
		  strDEFAULTCTRYLEBOOK =(String)session.getAttribute("DEFAULT_CTRY_LEBOOK");
		  defCountry=strDEFAULTCTRYLEBOOK.split("\\-")[0];
	}
	if(request.getAttribute("ScheduleAddPageLoadValues") != null){
		exceptionCode = (ExceptionCode)request.getAttribute("ScheduleAddPageLoadValues");
		if(exceptionCode.getErrorCode()!=1){
			strSeverity = "F";
			strResult = exceptionCode.getErrorMsg();
		}else{
			adfSchedulesVb = (AdfSchedulesVb)exceptionCode.getOtherInfo();
			majorBuildAC = (ArrayList)exceptionCode.getResponse();
		}
	}
	if(request.getAttribute("SessionCronNode") != null){
		modifyNode=(String) request.getAttribute("SessionCronNode");
	}
	if(request.getAttribute("childPageLoadValues") != null){
		exceptionCode = (ExceptionCode)request.getAttribute("childPageLoadValues");
		if(exceptionCode.getErrorCode()!=1){
			strSeverity = "F";
			strResult = exceptionCode.getErrorMsg();
		}else{
			isModifyRecord = true;
			adfSchedulesVb = (AdfSchedulesVb)exceptionCode.getOtherInfo();
			buildControlsAC = (ArrayList)exceptionCode.getRequest();
			buildsLengthForSelectAll = buildControlsAC.size();
			if(buildControlsAC==null || buildControlsAC.size()==0)
				isScreenFirstLoadFirst = true;
		}
	}
	if(request.getAttribute("ExceptionCode") != null){
		exceptionCode = (ExceptionCode)request.getAttribute("ExceptionCode");
		if(exceptionCode.getErrorCode()!=1){
			strSeverity = "F";
			strResult = exceptionCode.getErrorMsg().replaceAll("\n", "");
		}else{
			strSeverity = "S";
			actionType = exceptionCode.getActionType();
			strResult = exceptionCode.getErrorMsg();
			isModifyRecord = true;
			adfSchedulesVb = (AdfSchedulesVb)exceptionCode.getOtherInfo();
			buildControlsAC = (ArrayList)exceptionCode.getRequest();
		}
	}	
	if(ValidationUtil.isValid((String)httpses.getAttribute("VisionBusinessDate"))){
		VisionBusinessDate=(String) httpses.getAttribute("VisionBusinessDate");
		dateControl = true;
	}
	if(ValidationUtil.isValid((String)httpses.getAttribute("VisionBusinessFeedDate"))){
		VisionBusinessFeedDate=(String) httpses.getAttribute("VisionBusinessFeedDate");
		VisionBusinessFeedDate= VisionBusinessFeedDate.substring(0,10);
	}
	if(exceptionCode.getRequest() !=null){
		buildsLength = buildControlsAC.size();
		if(ValidationUtil.isValid(adfSchedulesVb.getScreenName())){
			opration = adfSchedulesVb.getScreenName();
		}
	}else{
		if(ValidationUtil.isValid(adfSchedulesVb.getScreenName())){
			opration = adfSchedulesVb.getScreenName();
		}
	}
%>
<script>
<%! 
private String getSubTabDescription(ArrayList<AlphaSubTabVb> statusAC, String value){
	for (AlphaSubTabVb alphaSubTabVb : statusAC){
		if(value.equalsIgnoreCase(alphaSubTabVb.getAlphaSubTab())) return alphaSubTabVb.getDescription().trim();
	}
	return "In Valid";
}
%>
var buildControlSize = '<%=buildControlsAC.size()%>';
actionType = '<%=actionType%>';
var isModifyRecord = "<%=isModifyRecord%>";
var isScreenFirstLoadFirst = "<%=isScreenFirstLoadFirst%>";
window.history.forward(-1);

var ajx_req1;
function fnClose(){
	document.getElementById('lightcontentSelection').style.display='none';
	document.getElementById('fadecontentSelection').style.display='none';
	$('#frmAdfSchedulesAdd').trigger("reset");
	$('#commonOverlay').remove();
	$('#uniqueOverlay').remove();
}
function fnBlock(){
	var len=$('#lightcontentSelection > #uniqueOverlay').length;
	if(len > 0){
	}else{
    	$('#lightcontentSelection').append('<div id="uniqueOverlay"></div>');
	} 
}
function fnUpdateRestrication1(){
	if(updateRestriction == "Y"){
		if(stringHasValue(updateRestCountry)){
			document.frmAdfSchedulesAdd.txtAddCountry.value = updateRestCountry;
			document.frmAdfSchedulesAdd.txtAddCountry.disabled = true;
			$("#imgCountry").removeAttr('onclick');
			$("#imgCountry").css('cursor','default');
		}
		if(stringHasValue(updateRestLeBook)){
			document.frmAdfSchedulesAdd.txtAddLeBook.value = updateRestLeBook;
			document.frmAdfSchedulesAdd.txtAddLeBook.disabled = true;
			$("#imgLeBook").removeAttr('onclick');
			$("#imgLeBook").css('cursor','default');
		}
	}
}
var buildTblContent;
function fnChangeMajorBuild(){
	if(!stringHasValue(document.getElementById('txtAddCountry').value)){
		$.msgBox({
			title:"<message:message code='country' javaScriptEscape='true' />",
		    content:"<message:message code='alertPleaseEnterValuefor' javaScriptEscape='true' /> <message:message code='country' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() {
			    document.getElementById('txtAddCountry').focus();
			}
		});			
		return false;
	}
	if(document.getElementById('txtAddCountry').value == "ZZ" || document.getElementById('txtAddCountry').value == "zz" ){
		$.msgBox({
			title:"<message:message code='country' javaScriptEscape='true' />",
		    content:"Please enter particular country value",
		    type:"error",
		    afterClose: function() {
			    document.getElementById('txtAddCountry').focus();
			}
		});			
		return false;
	}
	if(!stringHasValue(document.getElementById('txtAddLeBook').value)){
		$.msgBox({
			title:"<message:message code='leBook' javaScriptEscape='true' />",
			content:"<message:message code='alertPleaseEnterValuefor' javaScriptEscape='true' /> <message:message code='leBook' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { 
			    document.getElementById('txtAddLeBook').focus();
			}
		});			
		return false;
	}
	if(document.getElementById('txtAddLeBook').value == "99"){
		$.msgBox({
			title:"<message:message code='leBook' javaScriptEscape='true' />",
		    content:"Please enter particular stakeholder value",
		    type:"error",
		    afterClose: function() {
			    document.getElementById('txtAddLeBook').focus();
			}
		});			
		return false;
	}
	if(document.getElementById('lstadfProcessType').value == -1){
		document.getElementById('lstMajorBuild').value = "-1";
		$('#lstMajorBuild').chosen().trigger("liszt:updated");		
		showAlert("<message:message code='majorBuild' javaScriptEscape='true' />", "<message:message code='alertSelectAcquisitionProcessType' javaScriptEscape='true' />", "error", 'lstadfProcessType');
		return false;
	}
	if(document.getElementById('lstMajorBuild').value == -1){
		$.msgBox({
			title:"<message:message code='majorBuild' javaScriptEscape='true' />",
		    content:"<message:message code='alertSelectMajorBuild' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() { 
			    $('#lstMajorBuild').chosen().trigger("liszt:activate");
			    document.getElementById('lstMajorBuild').focus();
			    buildTblContent.dataTable().fnClearTable();
			}
		});			
		return false;
	}
    if(ajx_req1){
	  	ajx_req1.abort();
   	}
    document.getElementById("lstMajorBuild").disabled = false;
	var queryString = $("form#frmAdfSchedulesAdd").serialize();
	fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'majorAdfChange.html',
		type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
        async: false,
		data: queryString,
		beforeSend: function (){
			showProgressBar();
	 	},complete: function (){
			showProgressBar();
    		document.getElementById('lightcontentSelection').style.display='block';
			document.getElementById('fadecontentSelection').style.display='block';
			 	 var maxDataH=$('#scheduleTable').height()-30;
				 $('#frmAdfSchedulesAdd > div > #gridtableID').dataTable( {
					"scrollY":""+maxDataH+"px",
			 		"scrollCollapse": true,
			 		"paging": false,
			 		"searching": false,
			 		"info": false,
			 		"ordering": false,
			 		"destroy": false,
					"bAutoWidth": false,
			        "columns": [
			                    { width: "40%" },
				                { width: "10%" }, 
				                { width: "10%" },
				                { width: "25%" },
				                { width: "20%" }
			              ]
				     });
					if($('#frmAdfSchedulesAdd > div > #gridtableID_wrapper > .dataTables_scroll > .dataTables_scrollBody').length>0){
				    	$('#frmAdfSchedulesAdd > div > #gridtableID_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('height',maxDataH + "px");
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
		 		    $('#frmAdfSchedulesAdd > div > #gridtableID_wrapper > .dataTables_scroll > .dataTables_scrollBody > #gridtableID > tbody > tr').each(function(i){
			 	     	 if($(this).attr('id')=='toggle-more'){
			 				 $(this).hide();
			 	    	 }
		 		  }); 
	 		 	  $('#clickTrigger').on('click',function(){
	 		 		  if(toggled == false){
	 			    	   $('#clickTrigger').attr('src', 'images/arrow_bottom.png');
	 		 	    	   toggled = true;
	 		 	       }else{
	 		 	    	   $('#clickTrigger').attr('src', 'images/arrow_right.png');
	 		 	    	   toggled = false;
	 		 	       } 
	 		    	   $(this).closest('tr').nextUntil('tr:not(#toggle-more)').animate({ opacity: "toggle" });
	 		      	   return false;
	 		     });
	 		 	if(!stringHasValue(document.getElementById("txtAddCountry").value)){
	 				document.getElementById("txtAddCountry").value ="ZZ";
	 			}
	 			if(!stringHasValue(document.getElementById("txtAddLeBook").value)){
	 			}
		 		hideProgressBar();
	    },
		success: function(output) {
			if(output!=""){
				var el = document.createElement( 'div' );
	           		el.innerHTML = output;
	            var out1 = $(el).find('#scheduleTable').html();
					$('#scheduleTable').html(out1);
				var count = $(el).find('#txtBuildControls').val();
					$('#txtBuildControls').val(count);
					$('.dateLastExtraction').datepick();			
				var valVisionBusinessDay = $(el).find('#txtVisionBusinessDay').val();
					$('#txtVisionBusinessDay').val(valVisionBusinessDay);
				var valLastBusinessDate = $(el).find('#txtLastBusinessDate').val();
					$('#txtLastBusinessDate').val(valLastBusinessDate);
				var valDateControl = $(el).find('#txtDateControl').val();
					$('#txtDateControl').val(valDateControl);
				var VisionBusinessFeedDate = $(el).find('#txtVisionBusinessFeedDate').val();
				var MbuildOperation = "<%=opration%>";
					if(MbuildOperation!="Modify" && MbuildOperation!="MODIFY"){
						$('#txtBusinessDate').val(VisionBusinessFeedDate);
						$('#txtFeedDate').val(VisionBusinessFeedDate);	
					}
					$('#txtVisionBusinessFeedDate').val(VisionBusinessFeedDate);
					 
				if(document.getElementById("txtDateControl").value == "true"){
					var VBDdate = document.getElementById("txtVisionBusinessDay").value;
					var VBDdateArr = document.getElementById("txtVisionBusinessDay").value.split("-");
					$('#txtBusinessDate').remove();
					$('.clsBusinessDate').html('<input maxlength="19" class="x-form-text x-form-field" type="text" readonly="readonly" onpaste="return false;" autocomplete="on" id="txtBusinessDate" value="<%=adfSchedulesVb.getBusinessDate()%>"  name="businessDate" style="width: 292px;">');
					$('#txtFeedDate').remove();
					$('.clsFeedDate').html('<input maxlength="19" class="x-form-text x-form-field" type="text" readonly="readonly" onpaste="return false;" autocomplete="off" id="txtFeedDate" value="<%=adfSchedulesVb.getFeedDate()%>"  onblur="fnAlertFeedDate();" name="feedDate" style="width: 292px;">');
					var MbuildOperation = "<%=opration%>";
						if(MbuildOperation == "Add"){
							$("#txtBusinessDate").datepick({maxDate: new Date(VBDdateArr[2], VBDdateArr[1], VBDdateArr[0] )});
							$("#txtFeedDate").datepick({
								maxDate: new Date(VBDdateArr[2], VBDdateArr[1]-1, VBDdateArr[0]),
							    onSelect: function(dateText) {
							    	fnAlertFeedDate();
								}
							});
						}
				}else{
				}
				if(stringHasValue(VisionBusinessFeedDate) && MbuildOperation!="Modify" && MbuildOperation!="MODIFY"){
					var VBDdateArr1 = VisionBusinessFeedDate.split("-");
						$('#txtFeedDate').remove();
						$('.clsFeedDate').html('<input maxlength="19" class="x-form-text x-form-field" type="text" readonly="readonly" onpaste="return false;" autocomplete="off" id="txtFeedDate" value="<%=adfSchedulesVb.getFeedDate()%>"  onblur="fnAlertFeedDate();" name="feedDate" style="width: 292px;">');
						$('#txtFeedDate').val(VBDdateArr1[2]+"-"+VBDdateArr1[1]+"-"+VBDdateArr1[0]);
						$("#txtFeedDate").datepick({
							maxDate: new Date(VBDdateArr[2], VBDdateArr[1]-1, VBDdateArr[0]),
					   		onSelect: function(dateText) {
					    		fnAlertFeedDate();
							}
						});
					$('#txtBusinessDate').remove();
					$('.clsBusinessDate').html('<input maxlength="19" class="x-form-text x-form-field" type="text" readonly="readonly" onpaste="return false;" autocomplete="on" id="txtBusinessDate" value="<%=adfSchedulesVb.getBusinessDate()%>"  name="businessDate" style="width: 292px;">');
					$('#txtBusinessDate').val(VBDdateArr1[2]+"-"+VBDdateArr1[1]+"-"+VBDdateArr1[0]);
					$("#txtBusinessDate").datepick({maxDate: new Date(VBDdateArr[2], VBDdateArr[1]-1, VBDdateArr[0] )});
					$('#txtVisionBusinessFeedDate').val(VBDdateArr1[2]+"-"+VBDdateArr1[1]+"-"+VBDdateArr1[0]);
				 }
			}else{
				$('#lightcontentSelection').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound" javaScriptEscape="true" /></p>');
			}
			showProgressBar();
		}
	});		
}
function fnSelectall(obj,ctrlName,mode){
	var i=0;
	if(obj.checked){
		if(mode=="Debug"){
			$('#frmAdfSchedulesAdd > div > #gridtableID_wrapper > .dataTables_scroll > .dataTables_scrollBody > #gridtableID > tbody > tr').each(function(i){
				document.getElementById('Debug'+i).checked=true;
				document.getElementById('Debug'+i).value="Y";
				document.getElementById('htxtDebug'+i).value="Y";
			});
		}else if(mode=="Run"){
			$('#frmAdfSchedulesAdd > div > #gridtableID_wrapper > .dataTables_scroll > .dataTables_scrollBody > #gridtableID > tbody > tr').each(function(i){
				document.getElementById('Run'+i).checked=true;
				document.getElementById('Run'+i).value="Y";
				document.getElementById('htxtRun'+i).value="Y";
			});
		}
	}else{
		if(mode=="Debug"){
			$('#frmAdfSchedulesAdd > div > #gridtableID_wrapper > .dataTables_scroll > .dataTables_scrollBody > #gridtableID > tbody > tr').each(function(i){
				document.getElementById('Debug'+i).checked=false;
				document.getElementById('Debug'+i).value="N";
				document.getElementById('htxtDebug'+i).value="N";
			});
		}else if(mode=="Run"){
			$('#frmAdfSchedulesAdd > div > #gridtableID_wrapper > .dataTables_scroll > .dataTables_scrollBody > #gridtableID > tbody > tr').each(function(i){
				document.getElementById('Run'+i).checked=false;
				document.getElementById('Run'+i).value="N";
				document.getElementById('htxtRun'+i).value="N";
			});
		}
	}
}
function fnSelectCheck(obj,hidden){
	var id=obj.id;
	var check="htxt";
	if(obj.checked){
		document.getElementById(obj.id).value="Y";
		document.getElementById(check+id).value="Y";
	}else{
		document.getElementById(obj.id).value="N";
		document.getElementById(check+id).value="N";
	}
}
function chkOnLoad(){
	var flag = true;
	var flag1 = false;
	var intCount =document.forms[0].elements.length;
	for(var intLoop = 0; intLoop < intCount; intLoop++){
		if (document.forms[0].elements[intLoop].disabled == false && document.forms[0].elements[intLoop].name == "Run"){
			flag1 =true;
			if(document.forms[0].elements[intLoop].checked == false){ flag =false; break;}
		}
	}
	if(flag && flag1)
		document.getElementById("chkAll2").checked = true;
	flag = true;
	flag1 = false;
	for(var intLoop = 0; intLoop < intCount; intLoop++){
		if (document.forms[0].elements[intLoop].disabled == false && document.forms[0].elements[intLoop].name == "Debug"){
			flag1 =true;
			if(document.forms[0].elements[intLoop].checked == false){ flag =false; break;}
		}
	}
	if(flag && flag1)
		document.getElementById("chkAll4").checked=true;
}
function checkChilds(obj, h){

	if(obj.checked){
		if(h=="Debug"){
			var idx = obj.value.substring(obj.value.indexOf('#')+1, obj.value.lenght);
			document.getElementById('chkboxDebugHidden'+idx).value = "Y";
		}
		if(h=="Run"){
			var idx = obj.value.substring(obj.value.indexOf('#')+1, obj.value.lenght);
			document.getElementById('chkboxHidden'+idx).value = "Y";
			var trIndex=$(obj).closest('tr').index();
			$('#frmAdfSchedulesAdd > div > #gridtableID_wrapper > .dataTables_scroll > .dataTables_scrollBody > #gridtableID > tbody > tr:eq('+trIndex+')').each(function(i){
				if($(this).find('td:eq(0) > b > font')[0] === undefined){
				}else{
					$(this).find('td:eq(0) > b > font').css('color','blue');
				}
				if($(this).find('td:eq(0) > font')[0] === undefined){
				}else{
					$(this).find('td:eq(0) > font').css('color','blue');
				}
				if($(this).find('td:eq(0) > font')[0] === undefined){
				}else{
					$(this).find('td:eq(0) > font')[0].innerHTML;
					var len =$(this).find('td:eq(0) > img').length;
					if(len>=1){
					}else{
						$(this).find('td:eq(0)').html('<b>'+$(this).find('td:eq(0)').html()+'<b>');
					}
				}
				if($(this).find('td:eq(4) > font')[0] === undefined){
				}else{
					var getText=$(this).find('td:eq(4) > font')[0].innerHTML;
					$(this).find('td:eq(4)').html('<b><font color="blue">'+getText+'</font></b>');
				}
			});
		}
	}else{
		if(h=="Debug"){
			if(document.getElementById("chkAll4").checked){
				document.getElementById("chkAll4").checked=false;
			}
			var idx = obj.value.substring(obj.value.indexOf('#')+1, obj.value.lenght);
			document.getElementById('chkboxDebugHidden'+idx).value = "N";
		}
		if(h=="Run"){
			if(document.getElementById("chkAll2").checked){
				document.getElementById("chkAll2").checked=false;
			}
			var idx = obj.value.substring(obj.value.indexOf('#')+1, obj.value.lenght);
			document.getElementById('chkboxHidden'+idx).value = "N";
			
			var trIndex=$(obj).closest('tr').index();
			$('#frmAdfSchedulesAdd > div > #gridtableID_wrapper > .dataTables_scroll > .dataTables_scrollBody > #gridtableID > tbody > tr:eq('+trIndex+')').each(function(i){
				if($(this).find('td:eq(0) > font')[0] === undefined){
				}else{
					$(this).find('td:eq(0) > font').css('color','black');
				}
				if($(this).find('td:eq(0) > b > font')[0] === undefined){
				}else{
					$(this).find('td:eq(0) > b > font').css('color','black');
				}
				if($(this).find('td:eq(0) > b')[0] === undefined){
				}else{
					$(this).find('td:eq(0) > b')[0].innerHTML;
					var len =$(this).find('td:eq(0) > img').length;
					if(len>=1){
					}else{
						$(this).find('td:eq(0)').html($(this).find('td:eq(0) > b')[0].innerHTML);
					}
				}
				if($(this).find('td:eq(4) > b > font')[0] === undefined){
				}else{
					var getText=$(this).find('td:eq(4) > b > font')[0].innerHTML;
					$(this).find('td:eq(4)').html('<font color="black">'+getText+'</font>');
				}
			});
		}
		
	}
 	var boxes1=$('#scheduleTable > #gridtableID_wrapper > .dataTables_scroll > .dataTables_scrollBody > #gridtableID > tbody > tr > td > input[type=checkbox]').length;
 	var arr=new Array();
 	$('#scheduleTable > #gridtableID_wrapper > .dataTables_scroll > .dataTables_scrollBody > #gridtableID > tbody > tr > td > input[type=checkbox]').each(function(i){
 		if($(this).attr('name').indexOf(h)>=0){
 			arr=$(this).attr('id').split('#');
 			if($(obj).val().indexOf(arr[1])>=0){
 	 			var ids=$('.'+arr[1]).attr('id');
 	 			if(ids=="clickTrigger"){
 					$(this).attr('checked',obj.checked);
 					checkTreeChilds($(this), h);
 	 			}
			}
 		}
	});  
}

function checkTreeChilds(obj, h){
	if($(obj).attr('checked')){
		if(h=="Debug"){
			var idx = $(obj).val().substring($(obj).val().indexOf('#')+1, $(obj).val().length);
			document.getElementById('chkboxDebugHidden'+idx).value = "Y";
		}
		if(h=="Run"){
			var idx = $(obj).val().substring($(obj).val().indexOf('#')+1, $(obj).val().length);
			document.getElementById('chkboxHidden'+idx).value = "Y";
			var trIndex=$(obj).closest('tr').index();
			$('#frmAdfSchedulesAdd > div > #gridtableID_wrapper > .dataTables_scroll > .dataTables_scrollBody > #gridtableID > tbody > tr:eq('+trIndex+')').each(function(i){
				if($(this).find('td:eq(0) > b > font')[0] === undefined){
				}else{
					$(this).find('td:eq(0) > b > font').css('color','blue');
				}
				if($(this).find('td:eq(0) > font')[0] === undefined){
				}else{
					$(this).find('td:eq(0) > font').css('color','blue');
				}
				if($(this).find('td:eq(0) > font')[0] === undefined){
				}else{
					$(this).find('td:eq(0) > font')[0].innerHTML;
					var len =$(this).find('td:eq(0) > img').length;
					if(len>=1){
					}else{
						$(this).find('td:eq(0)').html('<b>'+$(this).find('td:eq(0)').html()+'<b>');
					}
				}
				if($(this).find('td:eq(4) > font')[0] === undefined){
				}else{
					var getText=$(this).find('td:eq(4) > font')[0].innerHTML;
					$(this).find('td:eq(4)').html('<b><font color="blue">'+getText+'</font></b>');
				}
			});
		}
	}else{
		if(h=="Debug"){
			if(document.getElementById("chkAll4").checked){
				document.getElementById("chkAll4").checked=false;
			}
			var idx = $(obj).val().substring($(obj).val().indexOf('#')+1, $(obj).val().length);
			document.getElementById('chkboxDebugHidden'+idx).value = "N";
		}
		if(h=="Run"){
			if(document.getElementById("chkAll2").checked){
				document.getElementById("chkAll2").checked=false;
			}
			var idx = $(obj).val().substring($(obj).val().indexOf('#')+1, $(obj).val().length);
			document.getElementById('chkboxHidden'+idx).value = "N";
			
			var trIndex=$(obj).closest('tr').index();
			$('#frmAdfSchedulesAdd > div > #gridtableID_wrapper > .dataTables_scroll > .dataTables_scrollBody > #gridtableID > tbody > tr:eq('+trIndex+')').each(function(i){
				if($(this).find('td:eq(0) > font')[0] === undefined){
				}else{
					$(this).find('td:eq(0) > font').css('color','black');
				}
				if($(this).find('td:eq(0) > b > font')[0] === undefined){
				}else{
					$(this).find('td:eq(0) > b > font').css('color','black');
				}

				if($(this).find('td:eq(0) > b')[0] === undefined){
				}else{
					$(this).find('td:eq(0) > b')[0].innerHTML;
					var len =$(this).find('td:eq(0) > img').length;
					if(len>=1){
					}else{
						$(this).find('td:eq(0)').html($(this).find('td:eq(0) > b')[0].innerHTML);
					}
				}
				if($(this).find('td:eq(4) > b > font')[0] === undefined){
				}else{
					var getText=$(this).find('td:eq(4) > b > font')[0].innerHTML;
					$(this).find('td:eq(4)').html('<font color="black">'+getText+'</font>');
				}
			});
		}
		
	}
 	var boxes1=$('#scheduleTable > #gridtableID_wrapper > .dataTables_scroll > .dataTables_scrollBody > #gridtableID > tbody > tr > td > input[type=checkbox]').length;
 	var arr=new Array();
 	$('#scheduleTable > #gridtableID_wrapper > .dataTables_scroll > .dataTables_scrollBody > #gridtableID > tbody > tr > td > input[type=checkbox]').each(function(i){
 		if($(this).attr('name').indexOf(h)>=0){
 			arr=$(this).attr('id').split('#');
 			if($(obj).val().indexOf(arr[1])>=0){
 	 			var ids=$('.'+arr[1]).attr('id');
 	 			if(ids=="clickTrigger"){
 					$(this).attr('checked',obj.checked);
					checkChilds($(this), h);
 	 			}
			}
 		}
	});  
}
function fnShowPopupChngCountryLeBook(){
    $('#lightcontentreview').css('z-index','1010');
	$('#lightcontentreview').css('left','40%');
	$('#lightcontentreview').css('top','10%');   	
	fnCountryLeBookADF("txtAddCountry", "txtAddLeBook", "", "<message:message code='countryLEBook' />");
}
function enableFormItemsAdfAddModify(booleanValue){
	var limit = document.frmAdfSchedulesAdd.elements.length;
	for (i=0;i<limit;i++) {
		document.frmAdfSchedulesAdd.elements[i].disabled = booleanValue;
	}
}
function atLeastOneBuildSelected(){
	for(i=0; i<document.frmAdfSchedulesAdd.elements.length; i++){
		if(document.frmAdfSchedulesAdd.elements[i].type=="checkbox" && document.frmAdfSchedulesAdd.elements[i].name.indexOf("Run")>=0 && document.frmAdfSchedulesAdd.elements[i].checked){
			return true;
		}
	}
	return false;
}
function checkStatus(){
	var count=$('#txtBuildControls').val();
	for(i=0; i<count; i++){
		var chkOperation = "<%=opration%>";
		if(chkOperation == "Modify"){
		if(document.getElementById('Run'+i).checked && document.getElementById('htxtAcquisitionStatus'+i).value == -1){
			return false;
		}
	  }	
	}
	return true;
}
function fnSave(operation){
	document.getElementById("htxtOperationFroPopUp").value =operation;
	if(document.getElementById("lstMajorBuild").value == "ACQMTHFEED"){
		if(!stringHasValue(document.getElementById("txtBusinessDate").value)){
			showAlert("<message:message code='businessDate' javaScriptEscape='true' />", "<message:message code='alertPleaseSelectValuefor' javaScriptEscape='true' /> <message:message code='businessDate' javaScriptEscape='true' />", 'error', 'txtBusinessDate');
			return;
		}
		if(stringHasValue(document.getElementById("txtBusinessDate").value)){
			var VBDdateArr = document.getElementById("txtBusinessDate").value.split("-");
			var d = new Date(VBDdateArr[2], VBDdateArr[1], 0);
			if(VBDdateArr[0]!=d.getDate()){
				showAlert("<message:message code='businessDate' javaScriptEscape='true' />", "<message:message code='alertForMonthlyBuildTheBusinessDayMustBeTheLastDayOfTheSelectedMonth' javaScriptEscape='true' />", 'error', 'txtBusinessDate');
				return;
			}
		}
	}
	if(!stringHasValue(document.getElementById("txtAddCountry").value)){
		document.getElementById("txtAddCountry").value ="ZZ";
	}
	if(!stringHasValue(document.getElementById("txtAddCountry").value)){
		document.getElementById("txtAddCountry").value ="ZZ";
	}
	if(!stringHasValue(document.getElementById("txtAddLeBook").value)){
		document.getElementById("txtAddLeBook").value ="99";
	}
	if(!stringHasValue(document.getElementById("txtScheduledDateAdd").value)){
		showAlert("<message:message code='scheduleDataAndTime' javaScriptEscape='true' />", "<message:message code='alertScheduledDateTime' javaScriptEscape='true' />", 'error', '');
		return;
	}
	if(!stringHasValue(document.getElementById("lstMajorBuild").value) 
			|| document.getElementById("lstMajorBuild").value == -1
				|| document.getElementById("lstMajorBuild").value == " "
					|| document.getElementById("lstMajorBuild").value == null){
		showAlert("<message:message code='majorBuild' javaScriptEscape='true' />", "<message:message code='alertSelectMajorBuild' javaScriptEscape='true' />", 'error', 'lstMajorBuild');
		return;
	}
	if(document.getElementById("lstadfProcessType").value == -1){
		showAlert("<message:message code='acquisitionProcessType' javaScriptEscape='true' />", "<message:message code='alertSelectAcquisitionProcessType' javaScriptEscape='true' />", 'error', 'lstadfProcessType');
		return;
	}
	if(document.getElementById('lstNode').value == -1){
		showAlert("<message:message code='node' javaScriptEscape='true' />", "<message:message code='alertPleaseSelectValuefor' javaScriptEscape='true' /> <message:message code='node' javaScriptEscape='true' />", 'error', 'lstNode');
		return;
	}
	if(!stringHasValue(document.getElementById("txtBusinessDate").value)){
		showAlert("<message:message code='businessDate' javaScriptEscape='true' />", "<message:message code='alertPleaseSelectValuefor' javaScriptEscape='true' /> <message:message code='businessDate' javaScriptEscape='true' />", 'error', 'txtBusinessDate');
		return;
	}
	if(!stringHasValue(document.getElementById("txtFeedDate").value)){
		showAlert("<message:message code='feedDate' javaScriptEscape='true' />", "<message:message code='alertPleaseSelectValuefor' javaScriptEscape='true' /> <message:message code='feedDate' javaScriptEscape='true' />", 'error', 'txtFeedDate');
		return;
	}
	if(!atLeastOneBuildSelected()){
		showAlert("<message:message code='build' javaScriptEscape='true' />", "<message:message code='alertSelectAtleastOneBuild' javaScriptEscape='true' />", 'error', '');
		return;
	}
	if(!checkStatus()){
		showAlert("<message:message code='status' javaScriptEscape='true' />", "Invalid Status", 'error', '');
		return;
	}
	$('#lstadfProcessType').prop('disabled', false).trigger("liszt:updated");
	$('#lstFrequencyProcessAdd').prop('disabled', false).trigger("liszt:updated");
	$('#lstMajorBuild').prop('disabled', false).trigger("liszt:updated");
	
	enableFormItemsAdfAddModify(false);
	showProgressBar();
	var mydata = $("#frmAdfSchedulesAdd").serialize();
	fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({
		url: "adfSchedulesAddMod.html",
		data: mydata,
		type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		success: function(output) {
			if(output!="" && output!="0"){
			 	 $('#lightcontentSelection').html(output);
		    }
			var maxDataH=$('#scheduleTable').height() + 150;
			var maxScroll =maxDataH - 15;
			 $('#frmAdfSchedulesAdd > div > #gridtableID').dataTable( {
				"scrollY":""+maxScroll+"px",
		 		"scrollCollapse": true,
		 		"searching": false,
		 		"paging": false,
		 		"info": false,
		 		"ordering": false,
		 		"destroy": false,
				"bAutoWidth": false,
		        "columns": [
		                    { width: "40%" },
			                { width: "10%" }, 
			                { width: "10%" },
			                { width: "25%" },
			                { width: "20%" }
		              ]
			     });
			 $('#scheduleTable').css('min-height',maxDataH + "px");
			 $('#scheduleTable').css('max-height',maxDataH + "px");
				
			if($('#txtSeverityAdd').val() !='F'){
				fnClose();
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
			hideProgressBar();
         },
         error: function(xhr, textStatus, errorThrown) {
 	 		$('#lightcontentSelection').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound" javaScriptEscape="true" /></p>');
         }
     });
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
function testValidate(fieldId){
	var val=sessionStorage.getItem("timeValidate");
	if ( $('#timeval').length){
		$('#timeval').remove();
	}
	$('<div id="timeval" style="float: right; padding: 5px;">Time(HH:MM) <input type="text" maxlength="5" style="width:50px" onkeyup="return blockTimeNonNumbers(this, event, true);check(this,fieldId);" onkeypress="return blockTimeNonNumbers(this, event, true);" onblur="check(this,fieldId);" id="timeValidate" value="'+val+'"></div>').insertBefore( $( ".datepick-ctrl" ) );
}
function datePicker(){
	var dateControl = document.getElementById("txtDateControl").value;
	if(dateControl == "true"){
		var VBDdate = document.getElementById("txtVisionBusinessDay").value;
		var VBDdateArr = document.getElementById("txtVisionBusinessDay").value.split("-");
		$("#txtBusinessDate").datepick({maxDate: new Date(VBDdateArr[2], VBDdateArr[1]-1, VBDdateArr[0] )});
		$("#txtFeedDate").datepick({
        	maxDate: new Date(VBDdateArr[2], VBDdateArr[1]-1, VBDdateArr[0]),
           	onSelect: function(dateText) {
            	fnAlertFeedDate();
            }
         });
	}else{
		$("#txtBusinessDate").datepick();
		$("#txtFeedDate").datepick({
           onSelect: function(dateText) {
            fnAlertFeedDate();
           }
        });
	}
}
$(function () {
	var dateControl = document.getElementById("txtDateControl").value;
	if(dateControl == "true"){
		var VBDdate = document.getElementById("txtVisionBusinessDay").value;
		var VBDdateArr = document.getElementById("txtVisionBusinessDay").value.split("-");
		$("#txtBusinessDate").datepick({maxDate: new Date(VBDdateArr[2], VBDdateArr[1]-1, VBDdateArr[0] )});
		$("#txtFeedDate").datepick({
        	maxDate: new Date(VBDdateArr[2], VBDdateArr[1]-1, VBDdateArr[0]),
            onSelect: function(dateText) {
            	fnAlertFeedDate();
           }
         });
	}else{
		$("#txtBusinessDate").datepick();
		$("#txtFeedDate").datepick({
           onSelect: function(dateText) {
	            fnAlertFeedDate();
           }
         });
	}
var operation ="<%=opration%>";
if(operation =="Add"){
  $('#txtScheduledDateAdd').datepick({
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
					var dat=document.getElementById('txtScheduledDateAdd').value;
					document.getElementById('txtScheduledDateAdd').value=dat.substring(0,10)+" "+"00:00";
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
					var dat=document.getElementById('txtScheduledDateAdd').value;
					document.getElementById('txtScheduledDateAdd').value=dat.substring(0,10)+" "+"00:00";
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
					var dat=document.getElementById('txtScheduledDateAdd').value;
					document.getElementById('txtScheduledDateAdd').value=dat.substring(0,10)+" "+"00:00";    			       
					sessionStorage.setItem("timeValidate","00:00");
				}
			});	
		
		}
	
	},
	onClose: function (dateText, inst) {
		
		var date=document.getElementById('txtScheduledDateAdd').value;
				document.getElementById('txtScheduledDateAdd').value="";
				document.getElementById('txtScheduledDateAdd').value =date.substring(0,10)+" "+sessionStorage.getItem("timeValidate");
		}
  });
} 
 sessionStorage.setItem("timeValidate",""); 
}); 

function check(e,fieldId){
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
			var dat=document.getElementById(fieldId).value;
			document.getElementById(fieldId).value=dat.substring(0,10)+" "+"00:00";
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
			var dat=document.getElementById(fieldId).value;
			document.getElementById(fieldId).value=dat.substring(0,10)+" "+"00:00";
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
			var dat=document.getElementById(fieldId).value;
			document.getElementById(fieldId).value=dat.substring(0,10)+" "+"00:00";    			       
			sessionStorage.setItem("timeValidate","00:00");
		}
	});	
	return false;
}

var date=document.getElementById(fieldId).value;
	document.getElementById(fieldId).value="";
	document.getElementById(fieldId).value =date.substring(0,10)+" "+sessionStorage.getItem("timeValidate");
}
function fnAlertFeedDate(){
	var feedDate=document.getElementById('txtFeedDate').value;
	var visionFeedDate=document.getElementById('txtVisionBusinessFeedDate').value;
	var cnt =document.getElementById('txtVisionBusinessFeedDateChangeCount').value;
	var MbuildOperation = "<%=opration%>";
	if( (feedDate != visionFeedDate) && (cnt!=1) && MbuildOperation!="Modify" && MbuildOperation!="MODIFY"){
		$.msgBox({
		    title:"<message:message code='confirm' javaScriptEscape='true' />",
		    content:"Do you want to change the Feed Date ?",
		    type: "confirm",
		    buttons: [{ value: "<message:message code='yes' javaScriptEscape='true' />" }, { value: "<message:message code='no' javaScriptEscape='true' />" }],
		    success: function (result) {
		        if (result == "<message:message code='yes' javaScriptEscape='true' />") {
		        	document.getElementById('txtVisionBusinessFeedDateChangeCount').value="1";
		        }else{
		        	document.getElementById('txtFeedDate').value=visionFeedDate;
		        } 
		    }
		});	
	}
}

var toggled = false;
$( "#txtAddCountry" ).change(function() {
	fnGetAcquisitionProcessType();
});
$( "#txtAddLeBook" ).change(function() {
	fnGetAcquisitionProcessType();
});

function fnGetAcquisitionProcessType(){
	var queryString = '';
	var country = document.getElementById('txtAddCountry').value;
	var leBook = '';
	leBook = document.getElementById('txtAddLeBook').value;
	if(stringHasValue(updateRestLeBook)){
		leBook = updateRestLeBook;
	}
	var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
	queryString=queryString+'&country='+country;
	queryString=queryString+'&leBook='+leBook;
	queryString=queryString+'&csrfPreventionSalt='+saltToken;
	if(leBook!='' && country!=''){
		fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'getAcquisitionProcessType.html?'+queryString,
			type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
			async:false,
			success: function(output) {
				if(output!="" && output!="0"){
					$('#lstadfProcessType').html(output);
					document.getElementById('lstadfProcessType').value = document.getElementById('htxtAcquisitionProcessType').value;
					$('#lstadfProcessType').trigger("liszt:updated");
					$('#lstadfProcessType').chosen().trigger("liszt:activate");
					fnGetFrequencyProcess();
				}else{
					$('#lstadfProcessType').html('<option value="-1"><message:message code="select" /></option>');
				}
			}
		});
	}else{
		$('#lstadfProcessType').html('<option value="-1"><message:message code="select" /></option>');
		$('#lstadfProcessType').trigger("liszt:updated");
		$('#lstFrequencyProcessAdd').html('<option value="-1"><message:message code="select" /></option>');
		$('#lstFrequencyProcessAdd').trigger("liszt:updated");
		$('#lstMajorBuild').html('<option value="-1"><message:message code="select" /></option>');
		$('#lstMajorBuild').trigger("liszt:updated");			
	}
}

function fnGetFrequencyProcess(){
	var queryString = '';
	var country = document.getElementById('txtAddCountry').value;
	var leBook = '';
	leBook = document.getElementById('txtAddLeBook').value;
	if(stringHasValue(updateRestLeBook)){
		leBook = updateRestLeBook;
	}
	var adfProcessType = '';
	var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
	adfProcessType = document.getElementById('lstadfProcessType').value;
	queryString=queryString+'&country='+country;
	queryString=queryString+'&leBook='+leBook;
	queryString=queryString+'&acquisitionProcessType='+adfProcessType;
	queryString=queryString+'&requestType=FREQUENCYPROCESS';
	queryString=queryString+'&csrfPreventionSalt='+saltToken;
	if(leBook!=''){
		fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'getAcquisitionProcessType.html?'+queryString,
		 	type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
			async:false,
		 	success: function(output) {
				if(output!="" && output!="0"){
					$('#lstFrequencyProcessAdd').html(output);
				 	document.getElementById('lstFrequencyProcessAdd').value = document.getElementById('htxtFrequencyProcess').value;
				 	$('#lstFrequencyProcessAdd').trigger("liszt:updated");
				 	$('#lstFrequencyProcessAdd').chosen().trigger("liszt:activate");
				 	fnGetMajorBuild();
				}else{
					$('#lstFrequencyProcessAdd').html('<option value="-1"><message:message code="select" /></option>');
				}
			}
		});
	}else{
		$('#lstFrequencyProcessAdd').html('<option value="-1"><message:message code="select" /></option>');
		$('#lstFrequencyProcessAdd').trigger("liszt:updated");
		$('#lstMajorBuild').html('<option value="-1"><message:message code="select" /></option>');
		$('#lstMajorBuild').trigger("liszt:updated");
	}
}

function fnGetMajorBuild(){
	var queryString = '';
	var country = document.getElementById('txtAddCountry').value;
	var leBook = '';
	leBook = document.getElementById('txtAddLeBook').value;
	if(stringHasValue(updateRestLeBook)){
		leBook = updateRestLeBook;
	}
	var adfProcessType = '';
	var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
	adfProcessType = document.getElementById('lstadfProcessType').value;
	frequencyProcess = document.getElementById('lstFrequencyProcessAdd').value;
	queryString=queryString+'&country='+country;
	queryString=queryString+'&leBook='+leBook;
	queryString=queryString+'&acquisitionProcessType='+adfProcessType;
	queryString=queryString+'&frequencyProcess='+frequencyProcess;
	queryString=queryString+'&requestType=MAJOR';
	queryString=queryString+'&csrfPreventionSalt='+saltToken;
	if(leBook!=''){
		fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'getAcquisitionProcessType.html?'+queryString,
		 	type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
			async:false,
		 	success: function(output) {
				if(output!="" && output!="0"){
					$('#lstMajorBuild').html(output);
				 	document.getElementById('lstMajorBuild').value = document.getElementById('htxtMajorBuild').value;
				 	$('#lstMajorBuild').trigger("liszt:updated");
				 	$('#lstMajorBuild').chosen().trigger("liszt:activate");
				}else{
					$('#lstMajorBuild').html('<option value="-1"><message:message code="select" /></option>');
				}
			}
		});
	}else{
		$('#lstMajorBuild').html('<option value="-1"><message:message code="select" /></option>');
		$('#lstMajorBuild').trigger("liszt:updated");
	}
}

$(document).ready(function() {
    $('#frmAdfSchedulesAdd > div > #gridtableID_wrapper > .dataTables_scroll > .dataTables_scrollBody > #gridtableID > tbody > tr').each(function(i){
     	 if($(this).attr('id')=='toggle-more'){
			 $(this).hide();
    	 }
	});
 	$('#clickTrigger').on('click',function(){
 		  if(toggled == false){
	    	   $('#clickTrigger').attr('src', 'images/arrow_bottom.png');
 	    	   toggled = true;
 	       }else{
 	    	   $('#clickTrigger').attr('src', 'images/arrow_right.png');
 	    	   toggled = false;
 	       } 
       $(this).closest('tr').nextUntil('tr:not(#toggle-more)').animate({ opacity: "toggle" });
       return false;
    });
    var cenH=$('#center').parent().height();
	var tabH=$('#frmAdfSchedulesAdd > #tableID').height();
	var dataH=cenH - (tabH+300);
	var maxH=(dataH/cenH)*100;
	var minDataH=(maxH/100)*cenH;
	$('#scheduleTable').css('min-height',minDataH + "px");
	$('#scheduleTable').css('max-height',minDataH + "px");
	fnGetAcquisitionProcessType();
});

</script>
<div class="wowwindow-controlbar" >
	<div class="close" title="<message:message code="clickToClose"/>" style="cursor:pointer;margin-top:5px;" onClick="fnClose();"></div>
	<div class="wowwindow-title">
		<th class="ui-state-default" nowrap>
			<%if("Modify".equalsIgnoreCase(opration)){%>
				<message:message code="modifyAdfSchedules"/>
			<%}else{%>
				<message:message code="addAdfSchedules"/>
			<%}%>
		</th>
	</div>
 </div>
 <div class="slidingDivSelection" style="display: block;width: 100% !important;border:none !important;height: 100%;position: 5px;overflow: auto;border-color: #34549A;border-width: 3px;border-bottom-width: 3px;padding-top:0px !important;">
 
  <form method="POST" name="frmAdfSchedulesAdd" id="frmAdfSchedulesAdd" width="100%">
	<input type="hidden" name="screenName" id="txtOperation" value="<%=adfSchedulesVb.getScreenName()%>">
	<input type="hidden" name="buildNumber" id="txtBuildNumberChild" value="<%=adfSchedulesVb.getBuildNumber()%>">
	<input type="hidden" name="submitterId" id="txtBuildNumberChild" value="<%=adfSchedulesVb.getSubmitterId()%>">
	<input type="hidden" name="buildScheduleStatus" id="txtBuildNumberChild" value="<%=adfSchedulesVb.getBuildScheduleStatus()%>">
	<input type="hidden" name="supportContact" id="txtBuildNumberChild" value="<%=adfSchedulesVb.getSupportContact()%>">
	<input type="hidden" name="notify" id="txtBuildNumberChild" value="<%=adfSchedulesVb.getNotify()%>">
	<input type="hidden" name="parallelProcsCount" id="txtBuildNumberChild" value="<%=adfSchedulesVb.getParallelProcsCount()%>">
	<input type="hidden" name="startTime" id="txtBuildNumberChild" value="<%=adfSchedulesVb.getStartTime()%>">
	<input type="hidden" name="endTime" id="txtBuildNumberChild" value="<%=adfSchedulesVb.getEndTime()%>">
	<input type="hidden" name="duration" id="txtBuildNumberChild" value="<%=adfSchedulesVb.getDuration()%>">
	<input type="hidden" name="txtBuildControls" id="txtBuildControls" value="<%=buildsLength%>">
	<input type="hidden" id="txtSeverityAdd" value="<%=strSeverity%>">
	<input type="hidden" name="operationFroPopUp" id="htxtOperationFroPopUp" value="<%=adfSchedulesVb.getOperationFroPopUp()%>">
	<input type="hidden" name="adfNumber" id="txtAdfNumberChild" value="<%=adfSchedulesVb.getAdfNumber()%>">
	<input type="hidden" name="visionBusinessDay" id="txtVisionBusinessDay" value="<%=VisionBusinessDate%>">
	<input type="hidden" name="lastBusinessDate" id="txtLastBusinessDate" value="<%=LastBusinessDate%>">
	<input type="hidden" name="dateControl" id="txtDateControl" value="<%=dateControl%>">
	<input type="hidden" name="visionBusinessFeedDate" id="txtVisionBusinessFeedDate" value="<%=VisionBusinessFeedDate%>">
	<input type="hidden" name="visionBusinessFeedDateChangeCount" id="txtVisionBusinessFeedDateChangeCount" value="">
	<input type="hidden" name="htxtAcquisitionProcessType" id="htxtAcquisitionProcessType" value="<%=adfSchedulesVb.getAcquisitionProcessType()%>">
	<input type="hidden" name="htxtFrequencyProcess" id="htxtFrequencyProcess" value="<%=adfSchedulesVb.getFrequencyProcess()%>">
	<input type="hidden" name="htxtMajorBuild" id="htxtMajorBuild" value="<%=adfSchedulesVb.getMajorBuild()%>">
	<input type="hidden" name="cronName" id="lstNode" value="<%=adfSchedulesVb.getCronName()%>">
	<input type="hidden" name="csrfPreventionSalt" id="txtCsrfPreventionSalt" value="<c:out value='${csrfPreventionSalt}'/>"/>
	
	<table width="100%" id="tableID" style="padding:10px 10px 10px 10px !important;">
		<%if("Modify".equalsIgnoreCase(opration)){%>
		<tr>
			<td nowrap><message:message code="adfNumber" /></td>
			<td>
				<label style="color: blue;" ><%=adfSchedulesVb.getAdfNumber() %></label>
			 </td>
		</tr>
		<%}%>
		<tr>
			<td nowrap><message:message code="scheduleDataAndTime" /></td>
			<td>
				<input maxlength="19" class="x-form-text x-form-field" type="text" readonly="readonly" autocomplete="off" id="txtScheduledDateAdd" value="<%=adfSchedulesVb.getScheduledDate()%>" onclick="testValidate('txtScheduledDateAdd')" name="scheduledDate" style="width: 292px;">
			 </td>
			<td nowrap><message:message code="submitterId" /></td>
			<td><label style="color: blue;"><%=adfSchedulesVb.getSubmitterId() != 0 ? adfSchedulesVb.getSubmitterId() : ""%></label></td>
		</tr>
		<tr>
			<td id="tdID"><message:message code="country" />&nbsp;<span style="color:red;">*</span></td>
			<td id="tdID"> 
				<input class=" x-form-text x-form-field" type="text"  autocomplete="off"  readonly="readonly" name="country" style="width: 292px; text-transform: uppercase"
				maxlength="2" id="txtAddCountry" value="<%=adfSchedulesVb.getCountry()%>"  
				onkeyup="return fnEnterOnlyAlpha(event,this);" onkeypress="return fnEnterOnlyAlpha(event,this);" onBlur="fnEnterOnlyAlpha(event, this);">
				<img src="images/nav_screen_23.png" class='magimg' id='imgCountry' onclick="fnBlock();fnShowPopupChngCountryLeBook()"/>
			</td>
			<td id="tdID"><message:message code="leBook" />&nbsp;<span style="color:red;">*</span></td>
			<td id="tdID">
				<input class=" x-form-text x-form-field" type="text"   readonly="readonly" autocomplete="off" name="leBook" style="width: 292px;"
				maxlength="3" id="txtAddLeBook" value="<%=adfSchedulesVb.getLeBook()%>" 
				onblur="fnEnterAlphaNumber(event, this);" onkeyup="return fnEnterAlphaNumber(event, this);" onkeypress="return fnEnterAlphaNumber(event, this);">
				<img src="images/nav_screen_23.png" class='magimg' id='imgLeBook' onclick="fnBlock();fnShowPopupChngCountryLeBook()"/>
			</td>
		</tr>		
		<tr>
			<td id="tdID"><message:message code="acquisitionProcessType" />&nbsp;<span style="color:red;">*</span></td>
			<td id="tdID">
				<select class='chosen-select' name="acquisitionProcessType" id="lstadfProcessType" size=1 onchange="fnGetFrequencyProcess()" readonly="readonly"  style="width: 300px;" >
					<option selected='selected' value="-1"><message:message code="select" /></option>
				</select>
			</td>
			<td id="tdID"><message:message code="frequencyprocess" />&nbsp;<span style="color:red;">*</span></td>
			<td id="tdID">
				<select class='chosen-select' name="frequencyProcess" id="lstFrequencyProcessAdd" size=1 onchange="fnGetMajorBuild()" style="width: 300px;" >
					<option selected='selected' value="-1"><message:message code="select" /></option>
				</select>
			</td>
		</tr>
		<tr>
			<td id="tdID"><message:message code="majorBuild" />&nbsp;<span style="color:red;">*</span></td>
			<td id="tdID">
				<select class='chosen-select' name="majorBuild" id="lstMajorBuild" size=1 onchange="fnChangeMajorBuild()" style="width: 300px;" >
					<option selected='selected' value="-1"><message:message code="select" /></option>
				</select>
			</td>
			<td nowrap id="tdID"><message:message code="businessDate" /></td>
			<td nowrap id="tdID" class="clsBusinessDate">
				<input maxlength="19" class="x-form-text x-form-field" type="text" readonly="readonly" onpaste="return false;" autocomplete="off" id="txtBusinessDate" value="<%=adfSchedulesVb.getBusinessDate()%>"  name="businessDate" style="width: 292px;">
			</td>
		</tr>
		<tr>
			<td nowrap  id="tdID"><message:message code="feedDate" /></td>
			<td nowrap id="tdID" class="clsFeedDate">
				<input maxlength="19" class="x-form-text x-form-field" type="text"  readonly="readonly" onpaste="return false;" autocomplete="off" id="txtFeedDate" value="<%=adfSchedulesVb.getFeedDate()%>"  onblur="fnAlertFeedDate();" name="feedDate" style="width: 292px;">
			</td>
			<td nowrap id="tdID"><message:message code="node" /></td>
			<%if(!"Modify".equalsIgnoreCase(opration)){ %> 
				<td id="tdID">
					<%if(adfSchedulesVb.getCronStatus().length()>0 && adfSchedulesVb.getCronStatus().contains(",")){
						String cronStatusArr[]=adfSchedulesVb.getCronStatus().split(",");
						String cronNameArr[]=adfSchedulesVb.getCronName().split(",");%>
						<select class='chosen-select' name="node" id="lstNode" size=1 style="width: 300px;">
							<option value="-1"><message:message code="select" /> </option>
							<%for(int i=0;i<cronNameArr.length;i++){%>
								<option value = "<%=cronNameArr[i].substring(cronNameArr[i].length()-2)%>" > <%=cronNameArr[i]%> </option>
							<%}%>
						</select>
					<%}else{%>
						<input readonly="readonly" class="x-form-text x-form-field" type="text" readonly="readonly" autocomplete="off" id="lstNode" value="<%=adfSchedulesVb.getCronName()%>" name="node" style="width: 292px;">			
					<%}%>
				</td>
			<%}else{%>
				<td id="tdID">
					<input readonly="readonly" class="x-form-text x-form-field" type="text"  readonly="readonly" autocomplete="off" id="lstNode" value="<%=modifyNode%>" name="node" style="width: 292px;">
				</td>
			<%}%>
		</tr> 
	</table>
	
	<div id="scheduleTable">
	<%if(buildControlsAC!=null && buildControlsAC.size()>0){%>
	<table class="display" id="gridtableID">
		<thead> 
			<tr>
			<%if(!"Modify".equalsIgnoreCase(opration)){ %> 
				<th width="40%" class="ui-state-default" id='tdBuildName' nowrap style="padding:0px !important;"><message:message code="templateName" /></th>
				<th width="10%" class="ui-state-default" id='tdRun'       nowrap style="padding:0px !important;"><message:message code="run" /><br/><input type="checkbox" name="chkAll2" id="chkAll2" onClick="javascript:fnSelectall(this,'chkAll2','Run')">&nbsp;</th>
				<th width="10%" class="ui-state-default" id='tdDebug'     nowrap style="padding:0px !important;"><message:message code="debug" /><br/><input type="checkbox" name="chkAll4" id="chkAll4" onClick="javascript:fnSelectall(this,'chkAll4','Debug')"></th>
				<th width="25%" class="ui-state-default" id='tdLastBuild' nowrap style="padding:0px !important;"><message:message code="dateLastExtraction" /></th>
			<%}else{ %>
				<th width="20%" class="ui-state-default" id='tdBuildName' nowrap style="padding:0px !important;"><message:message code="templateName" /></th>
				<th width="10%" class="ui-state-default" id='tdRun'		  nowrap style="padding:0px !important;"><message:message code="run" /><br/><input type="checkbox" name="chkAll2" id="chkAll2" onClick="javascript:fnSelectall(this,'chkAll2','Run')">&nbsp;</th>
				<th width="10%" class="ui-state-default" id='tdDebug'     nowrap style="padding:0px !important;"><message:message code="debug" /><br/><input type="checkbox" name="chkAll4" id="chkAll4" onClick="javascript:fnSelectall(this,'chkAll4','Debug')"></th>
				<th width="25%" class="ui-state-default" id='tdLastBuild' nowrap style="padding:0px !important;"><message:message code="dateLastExtraction" /></th>
				<th width="20%" class="ui-state-default" id='tdStatus'    nowrap style="padding:0px !important;"><message:message code="status" /></th>
			<%} %>
			</tr>
		</thead>
		<tbody>
			<%if(buildControlsAC!=null && buildControlsAC.size()>0){
			int Ctr1=0;
			for (AdfControlsVb adfControlsVb :  buildControlsAC){
				if("Add".equalsIgnoreCase(opration)){adfControlsVb.setDebug(strDebugMode);}%>
				<tr>
				<td align="center">
					<input type="hidden" name="htxtCountry<%=Ctr1%>" id="htxtCountry<%=Ctr1%>" value="<%=adfControlsVb.getCountry() %>">
					<input type="hidden" name="htxtLeBook<%=Ctr1%>" id="htxtLeBook<%=Ctr1%>" value="<%=adfControlsVb.getLeBook() %>">
					<input type="hidden" name="htxtBusinessDate<%=Ctr1%>" id="htxtBusinessDate<%=Ctr1%>" value="<%=adfControlsVb.getBusinessDate() %>">
					<input type="hidden" name="htxtTemplateName<%=Ctr1%>" id="htxtTemplateid<%=Ctr1%>" value="<%=adfControlsVb.getTemplateName() %>">
					<input type="hidden" name="htxtFilePattern<%=Ctr1%>" id="htxtFilePattern<%=Ctr1%>" value="<%=adfControlsVb.getFilePattern() %>">
					<input type="hidden" name="htxtExcelFilePattern<%=Ctr1%>" id="htxtExcelFilePattern<%=Ctr1%>" value="<%=adfControlsVb.getExcelFilePattern() %>">
					<input type="hidden" name="htxtExcelTemplateId<%=Ctr1%>" id="htxtExcelTemplateId<%=Ctr1%>" value="<%=adfControlsVb.getExcelTemplateId() %>">
					<input type="hidden" name="htxtNextProcessTime<%=Ctr1%>" id="htxtNextProcessTime<%=Ctr1%>" value="<%=adfControlsVb.getNextProcessTime() %>">
					<input type="hidden" name="htxtAcquisitionProcessType<%=Ctr1%>" id="htxtAcquisitionProcessType<%=Ctr1%>" value="<%=adfControlsVb.getAcquisitionProcessType() %>">
					<input type="hidden" name="htxtConnectivityType<%=Ctr1%>" id="htxtConnectivityType<%=Ctr1%>" value="<%=adfControlsVb.getConnectivityType() %>">
					<input type="hidden" name="htxtConnectivityDetails<%=Ctr1%>" id="htxtConnectivityDetails<%=Ctr1%>" value="<%=adfControlsVb.getConnectivityDetails() %>">
					<input type="hidden" name="htxtDatabaseType<%=Ctr1%>" id="htxtDatabaseType<%=Ctr1%>" value="<%=adfControlsVb.getDatabaseType() %>">
					<input type="hidden" name="htxtDatabaseConnectivityDetails<%=Ctr1%>" id="htxtDatabaseConnectivityDetails<%=Ctr1%>" value="<%=adfControlsVb.getDatabaseConnectivityDetails() %>">
					<input type="hidden" name="htxtServerFolderDetails<%=Ctr1%>" id="htxtServerFolderDetails<%=Ctr1%>" value="<%=ValidationUtil.isValid(adfControlsVb.getServerFolderDetails())? adfControlsVb.getServerFolderDetails() :"" %>">
					<input type="hidden" name="htxtSourceScriptType<%=Ctr1%>" id="htxtSourceScriptType<%=Ctr1%>" value="<%=ValidationUtil.isValid(adfControlsVb.getSourceScriptType())? adfControlsVb.getSourceScriptType() :"" %>">
					<input type="hidden" name="htxtSourceServerScripts<%=Ctr1%>" id="htxtSourceServerScripts<%=Ctr1%>" value="<%=ValidationUtil.isValid(adfControlsVb.getSourceServerScripts())? adfControlsVb.getSourceServerScripts() :"" %>">
					<input type="hidden" name="htxtTargetScriptType<%=Ctr1%>" id="htxtTargetScriptType<%=Ctr1%>" value="<%=ValidationUtil.isValid(adfControlsVb.getTargetScriptType())? adfControlsVb.getTargetScriptType() :"" %>">
					<input type="hidden" name="htxtTargetServerScripts<%=Ctr1%>" id="htxtTargetServerScripts<%=Ctr1%>" value="<%=ValidationUtil.isValid(adfControlsVb.getTargetServerScripts())? adfControlsVb.getTargetServerScripts() :"" %>">
					<input type="hidden" name="htxtReadinessScriptsType<%=Ctr1%>" id="htxtReadinessScriptsType<%=Ctr1%>" value="<%=ValidationUtil.isValid(adfControlsVb.getReadinessScriptsType())? adfControlsVb.getReadinessScriptsType() :"" %>">
					<input type="hidden" name="htxtAcquisitionReadinessScripts<%=Ctr1%>" id="htxtAcquisitionReadinessScripts<%=Ctr1%>" value="<%=ValidationUtil.isValid(adfControlsVb.getAcquisitionReadinessScripts())? adfControlsVb.getAcquisitionReadinessScripts() :"" %>">
					<input type="hidden" name="htxtPreactivityScriptType<%=Ctr1%>" id="htxtPreactivityScriptType<%=Ctr1%>" value="<%=ValidationUtil.isValid(adfControlsVb.getPreactivityScriptType())? adfControlsVb.getPreactivityScriptType() :"" %>">
					<input type="hidden" name="htxtPreactivityScripts<%=Ctr1%>" id="htxtPreactivityScripts<%=Ctr1%>" value="<%=ValidationUtil.isValid(adfControlsVb.getPreactivityScripts())? adfControlsVb.getPreactivityScripts() :"" %>">
					<input type="hidden" name="htxtFrequencyProcess<%=Ctr1%>" id="htxtFrequencyProcess<%=Ctr1%>" value="<%=adfControlsVb.getFrequencyProcess() %>">
					<input type="hidden" name="htxtStartTime<%=Ctr1%>" id="htxtStartTime<%=Ctr1%>" value="<%=adfControlsVb.getStartTime() %>">
					<input type="hidden" name="htxtEndTime<%=Ctr1%>" id="htxtEndTime<%=Ctr1%>" value="<%=adfControlsVb.getEndTime() %>">
					<input type="hidden" name="htxtSubAdfNumber<%=Ctr1%>" id="htxtSubAdfNumber<%=Ctr1%>" value="<%=adfControlsVb.getSubAdfNumber() %>">
					<input type="hidden" name="htxtProcessSequence<%=Ctr1%>" id="htxtProcessSequence<%=Ctr1%>" value="<%=adfControlsVb.getProcessSequence() %>">
					<input type="hidden" name="htxtAccessPermission<%=Ctr1%>" id="htxtAccessPermission<%=Ctr1%>" value="<%=adfControlsVb.getAccessPermission() %>">
					<input type="hidden" name="htxtAcquisitionReadinessFlag<%=Ctr1%>" id="htxtAcquisitionReadinessFlag<%=Ctr1%>" value="<%=adfControlsVb.getAcquisitionReadinessFlag() %>">
					<input type="hidden" name="htxtRecordsFetchedCount<%=Ctr1%>" id="htxtRecordsFetchedCount<%=Ctr1%>" value="<%=adfControlsVb.getRecordsFetchedCount() %>">
					<input type="hidden" name="htxtDateLastExtraction<%=Ctr1%>" id="htxtDateLastExtraction<%=Ctr1%>" value="<%=ValidationUtil.isValid(adfControlsVb.getDateLastExtraction())?adfControlsVb.getDateLastExtraction():""%>">
					<input type="hidden" name="htxtDebugMode<%=Ctr1%>" id="htxtDebugMode<%=Ctr1%>" value="<%=adfControlsVb.getDebugMode() %>">
					<input type="hidden" name="htxtIntegrityScriptType<%=Ctr1%>" id="htxtIntegrityScriptType<%=Ctr1%>" value="<%=ValidationUtil.isValid(adfControlsVb.getIntegrityScriptType())? adfControlsVb.getIntegrityScriptType() :"" %>">
					<input type="hidden" name="htxtIntegrityScriptName<%=Ctr1%>" id="htxtIntegrityScriptid<%=Ctr1%>" value="<%=ValidationUtil.isValid(adfControlsVb.getIntegrityScriptName())? adfControlsVb.getIntegrityScriptName() :"" %>">
					<input type="hidden" name="htxtAlert1Timeslot<%=Ctr1%>" id="htxtAlert1Timeslot<%=Ctr1%>" value="<%=adfControlsVb.getAlert1Timeslot() %>">
					<input type="hidden" name="htxtAlert1EmailIds<%=Ctr1%>" id="htxtAlert1EmailIds<%=Ctr1%>" value="<%=adfControlsVb.getAlert1EmailIds() %>">
					<input type="hidden" name="htxtAlert1MobileNo<%=Ctr1%>" id="htxtAlert1MobileNo<%=Ctr1%>" value="<%=adfControlsVb.getAlert1MobileNo() %>">
					<input type="hidden" name="htxtAlert2Timeslot<%=Ctr1%>" id="htxtAlert2Timeslot<%=Ctr1%>" value="<%=adfControlsVb.getAlert2Timeslot() %>">
					<input type="hidden" name="htxtAlert2EmailIds<%=Ctr1%>" id="htxtAlert2EmailIds<%=Ctr1%>" value="<%=adfControlsVb.getAlert2EmailIds() %>">
					<input type="hidden" name="htxtAlert2MobileNo<%=Ctr1%>" id="htxtAlert2MobileNo<%=Ctr1%>" value="<%=adfControlsVb.getAlert2MobileNo() %>">
					<input type="hidden" name="htxtAlert3Timeslot<%=Ctr1%>" id="htxtAlert3Timeslot<%=Ctr1%>" value="<%=adfControlsVb.getAlert3Timeslot() %>">
					<input type="hidden" name="htxtAlert3EmailIds<%=Ctr1%>" id="htxtAlert3EmailIds<%=Ctr1%>" value="<%=adfControlsVb.getAlert3EmailIds() %>">
					<input type="hidden" name="htxtAlert3MobileNo<%=Ctr1%>" id="htxtAlert3MobileNo<%=Ctr1%>" value="<%=adfControlsVb.getAlert3MobileNo() %>">
					<input type="hidden" name="htxtAdfSuccessfulEmailIds<%=Ctr1%>" id="htxtAdfSuccessfulEmailIds<%=Ctr1%>" value="<%=adfControlsVb.getAdfSuccessfulEmailIds() %>">
					<input type="hidden" name="htxtAdfFailedEmailIds<%=Ctr1%>" id="htxtAdfFailedEmailIds<%=Ctr1%>" value="<%=adfControlsVb.getAdfFailedEmailIds() %>">
					<input type="hidden" name="htxtAutoauthTime<%=Ctr1%>" id="htxtAutoauthTime<%=Ctr1%>" value="<%=adfControlsVb.getAutoauthTime() %>">
					<input type="hidden" name="htxtAcquProcesscontrolStatus<%=Ctr1%>" id="htxtAcquProcesscontrolStatus<%=Ctr1%>" value="<%=adfControlsVb.getAcquProcesscontrolStatus() %>">
					<input type="hidden" name="htxtMajorBuild<%=Ctr1%>" id="htxtMajorBuild<%=Ctr1%>" value="<%=adfControlsVb.getMajorBuild() %>">
					<input type="hidden" name="htxtFrequencyProcess<%=Ctr1%>" id="htxtFrequencyProcess<%=Ctr1%>" value="<%=adfControlsVb.getFrequencyProcess() %>">
					<input type="hidden" name="htxtRunItAt<%=Ctr1%>" id="htxtRunItAt<%=Ctr1%>" value="<%=adfControlsVb.getRunItAt() %>">
					<input type="hidden" name="htxtRunIt<%=Ctr1%>" id="htxtRunIt<%=Ctr1%>" value="<%=adfControlsVb.getRunIt() %>">
					<input type="hidden" name="htxtLastBuildDate<%=Ctr1%>" id="htxtLastBuildDate<%=Ctr1%>" value="<%=adfControlsVb.getLastBuildDate() %>">
					<input type="hidden" name="htxtCbEmailIds<%=Ctr1%>" id="htxtCbEmailIds<%=Ctr1%>" value="<%=ValidationUtil.isValid(adfControlsVb.getCbEmailIds())?adfControlsVb.getCbEmailIds() : "" %>">
					<% if("Y".equalsIgnoreCase(adfControlsVb.getRunIt()) || "YES".equalsIgnoreCase(adfControlsVb.getRunIt())){%>
						<input type="hidden" name="htxtRun<%=Ctr1%>" id="htxtRun<%=Ctr1%>" value="Y">
					<%}else{%>
						<input type="hidden" name="htxtRun<%=Ctr1%>" id="htxtRun<%=Ctr1%>" value="N">
					<%}%>

					<%if("Y".equalsIgnoreCase(strDebugMode) || "Y".equalsIgnoreCase(adfControlsVb.getDebugMode()) || "YES".equalsIgnoreCase(adfControlsVb.getDebugMode())){%>
						<input type="hidden" name="htxtDebug<%=Ctr1%>" id="htxtDebug<%=Ctr1%>" value="Y">
					<%}else{%>
						<input type="hidden" name="htxtDebug<%=Ctr1%>" id="htxtDebug<%=Ctr1%>" value="N">
					<%}%>
					<input class="x-form-text x-form-field"  style="width:300px;padding-left:20px;" type="text" value="<%=adfControlsVb.getTemplateName()%>" 
					name="<%=adfControlsVb.getTemplateName()%><%=Ctr1%>" readonly="readonly" id="<%=adfControlsVb.getTemplateName()%>#<%=Ctr1%>" >
				</td>
				
				<% if("Y".equalsIgnoreCase(adfControlsVb.getRunIt()) || "YES".equalsIgnoreCase(adfControlsVb.getRunIt())){%>
					<td align="center">
						<input class="checkbox" CHECKED type="checkbox" value="Y" 
						name="Run<%=Ctr1%>" id="Run<%=Ctr1%>" onClick="javascript:fnSelectCheck(this,'htxtRun')" >
					</td>
				<%}else{%>
					<td align="center">
						<input class="checkbox" type="checkbox" value="N" 
						name="Run<%=Ctr1%>" id="Run<%=Ctr1%>" onClick="javascript:fnSelectCheck(this,'htxtRun')" >
					</td>
				<%}
				
				if("Y".equalsIgnoreCase(strDebugMode) || "YES".equalsIgnoreCase(adfControlsVb.getDebugMode())){%>
					<td align="center">
						<input class="checkbox" CHECKED type="checkbox" value="Y"
						name="Debug<%=Ctr1%>" id="Debug<%=Ctr1%>" onClick="javascript:fnSelectCheck(this,'htxtDebug')">
					</td>
				<%}else{%>
					<td align="center">
						<input class="checkbox" type="checkbox"  value="N" 
						name="Debug<%=Ctr1%>"  id="Debug<%=Ctr1%>" onClick="javascript:fnSelectCheck(this,'htxtDebug')">
					</td>
				<%}%>
				
				<td align="center">
				<% String strLastBuildDt = "";
					if(adfControlsVb.getDateLastExtraction()!=null && adfControlsVb.getDateLastExtraction().length()>0){
						strLastBuildDt = adfControlsVb.getDateLastExtraction();
						if(strLastBuildDt.lastIndexOf(":")!=-1)
							strLastBuildDt = strLastBuildDt.substring(0, strLastBuildDt.lastIndexOf(":"));
					}
					strLastBuildDt= strLastBuildDt.replaceAll("/","-");%>
				
				<input class="x-form-text x-form-field dateLastExtraction" type="text"  value="<%=ValidationUtil.isValid(adfControlsVb.getDateLastExtraction())?adfControlsVb.getDateLastExtraction():""%>" 
					name="txtDateLastExtraction<%=Ctr1%>"  id="txtDateLastExtraction<%=Ctr1%>" >
				
				<%if("Modify".equalsIgnoreCase(opration)){%>
					<td align="center">
						<select name="htxtAcquisitionStatus<%=Ctr1%>" id="htxtAcquisitionStatus<%=Ctr1%>" style="width: 249px;">
							<%for (int i = 0; i < controlStatusArray.size(); i++) {
								vObjAlphaTab = (AlphaSubTabVb) controlStatusArray.get(i);
								if(adfControlsVb.getAcquisitionStatus().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){
									boolean print = true;									
									for(int j = 0; j < PartialStatusArray.size(); j++){
										vObjAlphaTabCheck = (AlphaSubTabVb) PartialStatusArray.get(j);
										if(adfControlsVb.getAcquisitionStatus().equalsIgnoreCase(vObjAlphaTabCheck.getAlphaSubTab()) && print){
											print = false; 
										}
									}
									if(print){%>
									<option selected value="<%=vObjAlphaTab.getAlphaSubTab()%>"><%=vObjAlphaTab.getDescription().trim()%></option>
									<%}else{%>
									<option value="<%=vObjAlphaTab.getAlphaSubTab()%>"><%=vObjAlphaTab.getDescription().trim()%></option>
									<%}
								}
							}%> 
							<%for (int i = 0; i < PartialStatusArray.size(); i++) {
								vObjAlphaTab = (AlphaSubTabVb) PartialStatusArray.get(i);
								if(adfControlsVb.getAcquisitionStatus().equalsIgnoreCase(vObjAlphaTab.getAlphaSubTab())){%>
									<option selected value="<%=vObjAlphaTab.getAlphaSubTab()%>"><%=vObjAlphaTab.getDescription().trim()%></option>
								<%}else{%>
									<option value="<%=vObjAlphaTab.getAlphaSubTab()%>"><%=vObjAlphaTab.getDescription().trim()%></option>
							<%}}%>
						</select>
					</td>
				<%}%>
			</tr>
			<%Ctr1++;}}%>
		</tbody>
	</table>
	<%}else if(buildControlsAC==null || buildControlsAC.size()==0){%>
	<script type="text/javascript">
		if(isScreenFirstLoadFirst == true || isScreenFirstLoadFirst == "true"){
			showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='sorryNoRecordsFound' javaScriptEscape='true' />", 'error', '');
		}
	</script>
	<table class="display" id="gridtableID">
	<thead> 
		<tr>
			<%if("Modify".equalsIgnoreCase(opration)){%>
				<th class="ui-state-default" width="20%" nowrap><message:message code="templateName" /></th>
				<th class="ui-state-default" width="10%" nowrap><message:message code="run" /></th>
				<th class="ui-state-default" width="10%" nowrap><message:message code="debug" /></th>
				<th class="ui-state-default" width="25%" nowrap><message:message code="dateLastExtraction" /></th>
				<th class="ui-state-default" width="20%" nowrap><message:message code="status" /></th>
			<%}else{%>
				<th class="ui-state-default" width="40%" nowrap><message:message code="templateName" /></th>
				<th class="ui-state-default" width="10%" nowrap><message:message code="run" /></th>
				<th class="ui-state-default" width="10%" nowrap><message:message code="debug" /></th>
				<th class="ui-state-default" width="25%" nowrap><message:message code="dateLastExtraction" /></th>
			<%}%>
		</tr>
	</thead>
	<tbody></tbody>
	</table><%}%>
	</div>
<% if(ValidationUtil.isValid(strResult) && "S".equalsIgnoreCase(strSeverity)){%>
	<script type="text/javascript">
		showAlert("<message:message code='success' javaScriptEscape='true' />", "<%=strResult%>", '', '');
		enableFormItemsAdfAddModify(true);
	</script>
<%}else if(ValidationUtil.isValid(strResult) && "F".equalsIgnoreCase(strSeverity)){%>
	<script type="text/javascript">
		showAlert("<message:message code='failed' javaScriptEscape='true' />","<%=strResult%>", 'error', '');
	</script>
<%}%>
<script>
$(function() {
	var currentOperation = "<%=opration%>";
	if(currentOperation == "Modify"){
		setTimeout(function(){
			$('#txtBusinessDate').attr("readonly", true);
			$('#txtFeedDate').attr("readonly", true);
		},500);
		$('.imgmagimg').css("display", "none");
		$('.imgmagimg').css("display", "none");
		setTimeout(function(){
			$('#lstadfProcessType').prop('disabled', true).trigger("liszt:updated");
			$('#lstFrequencyProcessAdd').prop('disabled', true).trigger("liszt:updated");
			$('#lstMajorBuild').prop('disabled', true).trigger("liszt:updated");
		},500);
	}
	if(currentOperation == "Add"){
		$('#txtScheduledDateAdd').datepick();
		$('#txtScheduledDateAdd').attr("disabled", true);
		$('#txtAddCountry').attr("readonly", false);
		$('#txtAddLeBook').attr("readonly", false);
		setTimeout(function(){
			$('#txtBusinessDate').attr("readonly", true);
			$('#txtFeedDate').attr("readonly", true);
		},500);
		$('.slidingDivSelection .magimg').css("display", "inline-block");
		
		setTimeout(function(){
			$('#lstadfProcessType').prop('disabled', false).trigger("liszt:updated");
			$('#lstFrequencyProcessAdd').prop('disabled', false).trigger("liszt:updated");
			$('#lstMajorBuild').prop('disabled', false).trigger("liszt:updated");
		},500);
	}
});

hideProgressBar();
var currentOperation = "<%=opration%>";
if(currentOperation == "Modify"){
	document.getElementById("lstMajorBuild").disabled = true;
	if(isModifyRecord == false || isModifyRecord == "false")
		fnChangeMajorBuild();
}
fnUpdateRestrication1();
$( "#lightcontentSelection" ).draggable({ handle: ".wowwindow-controlbar" });
</script>
</form>
</div>
<%if("QueryResults".equalsIgnoreCase(actionType)){%>
	<div style="background-color:#e3f1f8;">
		<table id="btnSaveClose" border="0" width="140" align="center">
		  <tr>
		    <td id="tdApproverec" width="70">
		      <div align="center" id="imgSave" style="margin-right: 20px;">
				<%if("Add".equalsIgnoreCase(opration)){%>      	
		      		<a href="#" class="button add" id="buttonSave" title="<message:message code="add" />" onclick="fnSave('Add')"><message:message code="add" /></a>
		      	<%}else if("Modify".equalsIgnoreCase(opration)){%>
		      		<a href="#" class="button modify" id="buttonSave" title="<message:message code="modify" />" onclick="fnSave('Modify')"><message:message code="modify" /></a>
		      	<%}%>
		      </div>
		    </td>
		    <td>&nbsp;</td>
		    <td style="padding-left: 40%;"></td>
		    <td width="70" id="tdRejectrec" > 
		      <div align="center" id="imgClose" >
		       <a href="#" class="button reject" title="<message:message code="close" />" onclick="fnClose()"><message:message code="close" /></a>
		      </div>
		    </td>
		</tr>
		</table>
	</div>
<%}else{%>
	<div style="background-color:#e3f1f8;">
		<table id="btnOnlyClose" border="0" width="100" align="center">
		  <tr>
		    <td width="70" id="tdRejectrec" > 
		      <div align="center" id="imgClose" style="width: 80px !important;">
		       <a href="#" class="button reject" title="<message:message code="close" />" onclick="fnClose()"><message:message code="close" /></a>
		      </div>
		    </td>
		  </tr>
		</table>
	</div>
<%}%>

<style type="text/css">

#frmAdfSchedules > #gridtableID_wrapper{
 margin-top:10px !important;
}
.slidingDivSelection{
	overflow:hidden !important;
}
#toggle-more > td:first > b > font{
	margin-left:20px;
}
#frmAdfSchedulesAdd > div > #gridtableID_wrapper > .dataTables_scroll > .dataTables_scrollBody > #gridtableID > tbody > tr:hover{
	background-color: rgb(108, 197, 234);
}
#frmAdfSchedulesAdd > div > #gridtableID_wrapper > .dataTables_scroll > .dataTables_scrollBody{
   background: repeating-linear-gradient(#E3F1F8,#E3F1F8 24px,white 24px,white 48px);
}
#scheduleTable{
	background: repeating-linear-gradient(#E3F1F8,#E3F1F8 24px,white 24px,white 48px);
}
#frmAdfSchedulesAdd > div > #gridtableID_wrapper > .dataTables_scroll > .dataTables_scrollBody > #gridtableID > tbody > tr > td{
	height:20px;
}
#frmAdfSchedulesAdd > div > #gridtableID_wrapper > .dataTables_scroll > .dataTables_scrollBody > #gridtableID{
	border:none !important;
}
#gridtableID_wrapper{
	margin-top:0px !important;
}
</style>