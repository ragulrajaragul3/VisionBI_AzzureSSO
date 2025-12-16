<%@page import="com.vision.vb.BuildControlsVb"%>
<%@page import="com.vision.vb.ProgramsVb"%>
<%@page import="java.lang.reflect.Array"%>
<%@page import="com.vision.util.ValidationUtil"%>
<%@page import="com.vision.vb.BuildSchedulesVb"%>
<%@page import="com.vision.vb.AccountsVb"%>
<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@include file="taglib_includes.jsp" %>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
 <%@page import="com.vision.util.Constants"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.wb.MenuWb"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.vb.BuildSchedulesDetailsVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<%@include file="StringUtils.jsp"%>
<%	/* JSP Variables Initialisation */
	String strCategory        = "";
  	String actionType         = "QueryResults";
  	String strResult          = "";
  	String strSeverity        = "S";
  	int Ctr                   = 0;
  	int Ctr2                  = 0;
  	boolean isModifyRecord = false;
  	boolean isScreenFirstLoadFirst = false;
  	String strDebugMode = "";
  	String strFullBuildMode = "";
  	String opration = "Add";
  	int pageSize = 20;
  	HttpSession httpses       = request.getSession();
	ExceptionCode exceptionCode = null;
	BuildSchedulesVb buildSchedulesVb = null;
	ArrayList<ProgramsVb> majorBuildAC = null;
	ArrayList<BuildControlsVb> buildControlsAC = new ArrayList();
	ArrayList recurringFrequencyArrayC = null;
	ArrayList recurringFrequencyAC = new ArrayList();
	int queryPopupLength = -1;
	int buildsLength = 0;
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
	if(httpses.getAttribute("ScheduleAddPageLoadValues") != null){
		exceptionCode = (ExceptionCode)httpses.getAttribute("ScheduleAddPageLoadValues");
		if(exceptionCode.getErrorCode()!=1){
			strSeverity = "F";
			strResult = exceptionCode.getErrorMsg();
		}else{
			buildSchedulesVb = (BuildSchedulesVb)exceptionCode.getOtherInfo();
			majorBuildAC = (ArrayList)exceptionCode.getResponse();
		}
	}
	if(request.getAttribute("childPageLoadValues") != null){
		exceptionCode = (ExceptionCode)request.getAttribute("childPageLoadValues");
		if(exceptionCode.getErrorCode()!=1){
			strSeverity = "F";
			strResult = exceptionCode.getErrorMsg();
		}else{
			isModifyRecord = true;
			buildSchedulesVb = (BuildSchedulesVb)exceptionCode.getOtherInfo();
			buildControlsAC = (ArrayList)exceptionCode.getRequest();
			if(buildControlsAC==null || buildControlsAC.size()==0)
				isScreenFirstLoadFirst = true;
		}
	}
	if(request.getAttribute("ExceptionCode") != null){
		exceptionCode = (ExceptionCode)request.getAttribute("ExceptionCode");
		if(exceptionCode.getErrorCode()!=1){
			strSeverity = "F";
			strResult = exceptionCode.getErrorMsg();
		}else{
			strSeverity = "S";
			actionType = exceptionCode.getActionType();
			strResult = exceptionCode.getErrorMsg();
			isModifyRecord = true;
			buildSchedulesVb = (BuildSchedulesVb)exceptionCode.getOtherInfo();
			buildControlsAC = (ArrayList)exceptionCode.getRequest();
		}
	}	
	buildsLength = buildControlsAC.size();
	opration = buildSchedulesVb.getScreenName();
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
actionType = '<%=actionType%>';
var isModifyRecord = "<%=isModifyRecord%>";
var isScreenFirstLoadFirst = "<%=isScreenFirstLoadFirst%>";
window.history.forward(-1);
var ajx_req1;
function fnClose(){
	document.getElementById('lightcontentSelection').style.display='none';
	document.getElementById('fadecontentSelection').style.display='none';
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
			document.frmBuildSchedulesAdd.txtAddCountry.value = updateRestCountry;
			document.frmBuildSchedulesAdd.txtAddCountry.disabled = true;
			$("#imgCountry").removeAttr('onclick');
			$("#imgCountry").css('cursor','default');
		}
		if(stringHasValue(updateRestLeBook)){
			document.frmBuildSchedulesAdd.txtAddLeBook.value = updateRestLeBook;
			document.frmBuildSchedulesAdd.txtAddLeBook.disabled = true;
			$("#imgLeBook").removeAttr('onclick');
			$("#imgLeBook").css('cursor','default');
		}
	}
}
var buildTblContent;
function fnChangeMajorBuild(){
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
	var queryString = $("form#frmBuildSchedulesAdd").serialize();
	fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'majorBuildChange.html',
		type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
        async: false,
		data: queryString,
		beforeSend: function (){
			/*document.getElementById('lightcontentSelection').style.display='none';
			document.getElementById('fadecontentSelection').style.display='none';*/
			showProgressBar();
	 	},complete: function (){
			showProgressBar();
    		document.getElementById('lightcontentSelection').style.display='block';
			document.getElementById('fadecontentSelection').style.display='block';
			 	 var maxDataH=$('#scheduleTable').height()-30;
			$('#frmBuildSchedulesAdd > div > #gridtableID').dataTable( {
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
				                { width: "15%" },
				                { width: "25%" }
			              ]
				     });

					if($('#frmBuildSchedulesAdd > div > #gridtableID_wrapper > .dataTables_scroll > .dataTables_scrollBody').length>0){
				    	$('#frmBuildSchedulesAdd > div > #gridtableID_wrapper > .dataTables_scroll > .dataTables_scrollBody').css('height',maxDataH + "px");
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
		 		  $('#frmBuildSchedulesAdd > div > #gridtableID_wrapper > .dataTables_scroll > .dataTables_scrollBody > #gridtableID > tbody > tr').each(function(i){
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
	 				document.getElementById("txtAddLeBook").value ="99";
	 			}
		 		hideProgressBar();
			    //setTimeout(function(){hideProgressBar();},5000);
	    },
		success: function(output) {
			if(output!=""){
				var el = document.createElement( 'div' );
	             el.innerHTML = output;
	             var out1 = $(el).find('#scheduleTable').html();
				 $('#scheduleTable').html(out1);
				 var count = $(el).find('#txtBuildControls').val();
				 $('#txtBuildControls').val(count);
				 
			}else{
				$('#lightcontentSelection').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound" javaScriptEscape="true" /></p>');
			}
			showProgressBar();
		}
	});		
}
function fnSelectall(obj,ctrlName,mode){
	$('#frmBuildSchedulesAdd > div > #gridtableID_wrapper > .dataTables_scroll > .dataTables_scrollBody > #gridtableID > tbody > tr').each(function(i){
		if(obj.checked){
			if(mode=="Debug"){
				$(this).find('td:eq(2) > input').prop('checked',true);
				document.getElementById('chkboxDebugHidden'+i).value = "Y";
			}
			if(mode=="FullBuild"){
				$(this).find('td:eq(3) > input').prop('checked',true);
				document.getElementById('chkboxFullBuildHidden'+i).value = "Y";
			}
			if(mode=="Run"){
				$(this).find('td:eq(1) > input').prop('checked',true);
				document.getElementById('chkboxHidden'+i).value = "Y";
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
			}
		}else{
			if(mode=="FullBuild"){
				$(this).find('td:eq(3) > input').prop('checked',false);
				document.getElementById('chkboxFullBuildHidden'+i).value = "N";
			}
			if(mode=="Debug"){
				$(this).find('td:eq(2) > input').prop('checked',false);
				document.getElementById('chkboxDebugHidden'+i).value = "N";
			}
			
			if(mode=="Run"){
				$(this).find('td:eq(1) > input').prop('checked',false);
				document.getElementById('chkboxHidden'+i).value = "N";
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
			 	
			}
		}
 	}); 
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
		if(h=="FullBuild"){
			var idx = obj.value.substring(obj.value.indexOf('#')+1, obj.value.lenght);
			document.getElementById('chkboxFullBuildHidden'+idx).value = "Y";
		}
		if(h=="Run"){
			var idx = obj.value.substring(obj.value.indexOf('#')+1, obj.value.lenght);
			document.getElementById('chkboxHidden'+idx).value = "Y";
			var trIndex=$(obj).closest('tr').index();
			$('#frmBuildSchedulesAdd > div > #gridtableID_wrapper > .dataTables_scroll > .dataTables_scrollBody > #gridtableID > tbody > tr:eq('+trIndex+')').each(function(i){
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
		if(h=="FullBuild"){
			if(document.getElementById("chkAll3").checked){
				document.getElementById("chkAll3").checked=false;
			}
			var idx = obj.value.substring(obj.value.indexOf('#')+1, obj.value.lenght);
			document.getElementById('chkboxFullBuildHidden'+idx).value = "N";
		}
		
		if(h=="Run"){
			if(document.getElementById("chkAll2").checked){
				document.getElementById("chkAll2").checked=false;
			}
			var idx = obj.value.substring(obj.value.indexOf('#')+1, obj.value.lenght);
			document.getElementById('chkboxHidden'+idx).value = "N";
			
			var trIndex=$(obj).closest('tr').index();
			$('#frmBuildSchedulesAdd > div > #gridtableID_wrapper > .dataTables_scroll > .dataTables_scrollBody > #gridtableID > tbody > tr:eq('+trIndex+')').each(function(i){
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
		if(h=="FullBuild"){
			var idx = $(obj).val().substring($(obj).val().indexOf('#')+1, $(obj).val().length);
			document.getElementById('chkboxFullBuildHidden'+idx).value = "Y";
		}
		if(h=="Run"){
			var idx = $(obj).val().substring($(obj).val().indexOf('#')+1, $(obj).val().length);
			document.getElementById('chkboxHidden'+idx).value = "Y";
			var trIndex=$(obj).closest('tr').index();
			$('#frmBuildSchedulesAdd > div > #gridtableID_wrapper > .dataTables_scroll > .dataTables_scrollBody > #gridtableID > tbody > tr:eq('+trIndex+')').each(function(i){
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
		if(h=="FullBuild"){
			if(document.getElementById("chkAll3").checked){
				document.getElementById("chkAll3").checked=false;
			}
			var idx = $(obj).val().substring($(obj).val().indexOf('#')+1, $(obj).val().length);
			document.getElementById('chkboxFullBuildHidden'+idx).value = "N";
		}
		
		if(h=="Run"){
			if(document.getElementById("chkAll2").checked){
				document.getElementById("chkAll2").checked=false;
			}
			var idx = $(obj).val().substring($(obj).val().indexOf('#')+1, $(obj).val().length);
			document.getElementById('chkboxHidden'+idx).value = "N";
			
			var trIndex=$(obj).closest('tr').index();
			$('#frmBuildSchedulesAdd > div > #gridtableID_wrapper > .dataTables_scroll > .dataTables_scrollBody > #gridtableID > tbody > tr:eq('+trIndex+')').each(function(i){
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
	fnCountryLeBook("txtAddCountry", "txtAddLeBook", "", "<message:message code='countryLEBook' />");
}
function enableFormItemsFixedAmt(booleanValue){
	var limit = document.frmBuildSchedulesAdd.elements.length;
	for (i=0;i<limit;i++) {
		document.frmBuildSchedulesAdd.elements[i].disabled = booleanValue;
	}
}
function atLeastOneBuildSelected(){
	for(i=0; i<document.frmBuildSchedulesAdd.elements.length; i++){
		if(document.frmBuildSchedulesAdd.elements[i].type=="checkbox" && document.frmBuildSchedulesAdd.elements[i].name.indexOf("Run")>=0 && document.frmBuildSchedulesAdd.elements[i].checked){
			return true;
		}
	}
	return false;
}
function fnSave(){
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
	if(document.getElementById("lstMajorBuild").value <0){
		showAlert("<message:message code='majorBuild' javaScriptEscape='true' />", "<message:message code='alertSelectMajorBuild' javaScriptEscape='true' />", 'error', 'lstMajorBuild');
		return;
	}
	if(!stringHasValue(document.getElementById("lstAddRecurringFrequency").value)){
		document.getElementById("lstAddRecurringFrequency").value ="N";
	}
	if(!atLeastOneBuildSelected()){
		showAlert("<message:message code='build' javaScriptEscape='true' />", "<message:message code='alertSelectAtleastOneBuild' javaScriptEscape='true' />", 'error', '');
		return;
	}
	enableFormItemsFixedAmt(false);
	showProgressBar();
	var mydata = $("#frmBuildSchedulesAdd").serialize();
	fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({
		url: "buildSchedulesAddMod.html",
		data: mydata,
		type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		success: function(output) {
			if(output!="" && output!="0"){
			 	 $('#lightcontentSelection').html(output);
		    }
			if($('#txtSeverityAdd').val() !='F'){
				fnQuery();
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
function testValidate(){
	var val=sessionStorage.getItem("timeValidate");
	if ( $('#timeval').length){
		$('#timeval').remove();
	}
	$('<div id="timeval" style="float: right; padding: 5px;">Time(HH:MM) <input type="text" maxlength="5" style="width:50px" onkeyup="return blockTimeNonNumbers(this, event, true);check(this);" onkeypress="return blockTimeNonNumbers(this, event, true);" onblur="check(this);" id="timeValidate" value="'+val+'"></div>').insertBefore( $( ".datepick-ctrl" ) );
}
$(function () {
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
sessionStorage.setItem("timeValidate","");
});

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
			var dat=document.getElementById('txtScheduledDateAdd').value;
			document.getElementById('txtScheduledDateAdd').value=dat.substring(0,10)+" "+"00:00";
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
			var dat=document.getElementById('txtScheduledDateAdd').value;
			document.getElementById('txtScheduledDateAdd').value=dat.substring(0,10)+" "+"00:00";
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
			var dat=document.getElementById('txtScheduledDateAdd').value;
			document.getElementById('txtScheduledDateAdd').value=dat.substring(0,10)+" "+"00:00";    			       
			sessionStorage.setItem("timeValidate","00:00");
		}
	});	
	return false;
}

var date=document.getElementById('txtScheduledDateAdd').value;
		document.getElementById('txtScheduledDateAdd').value="";
		document.getElementById('txtScheduledDateAdd').value =date.substring(0,10)+" "+sessionStorage.getItem("timeValidate");
}
var toggled = false;
 $(document).ready(function() {
	    $('#frmBuildSchedulesAdd > div > #gridtableID_wrapper > .dataTables_scroll > .dataTables_scrollBody > #gridtableID > tbody > tr').each(function(i){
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
		var tabH=$('#frmBuildSchedulesAdd > #tableID').height();
		var dataH=cenH - (tabH+300);
		var maxH=(dataH/cenH)*100;
		var minDataH=(maxH/100)*cenH;
		
		$('#scheduleTable').css('min-height',minDataH + "px");
		$('#scheduleTable').css('max-height',minDataH + "px");
		 
 
 });

</script>
<div class="wowwindow-controlbar" >
	<div class="close" title="<message:message code="clickToClose"/>" style="cursor:pointer;margin-top:5px;" onClick="fnClose();"></div>
	<div class="wowwindow-title"><th class="ui-state-default" nowrap><message:message code="addBuildSchedules"/></th></div>
 </div>
 <div class="slidingDivSelection" style="display: block;width: 100% !important;border:none !important;height: 100%;position: 5px;overflow: auto;border-color: #34549A;border-width: 3px;border-bottom-width: 3px;padding-top:0px !important;">
  <form method="POST" name="frmBuildSchedulesAdd" id="frmBuildSchedulesAdd" width="100%">
	<input type="hidden" name="screenName" id="txtOperation" value="<%=buildSchedulesVb.getScreenName()%>">
	<input type="hidden" name="buildNumber" id="txtBuildNumberChild" value="<%=buildSchedulesVb.getBuildNumber()%>">
	<input type="hidden" name="submitterId" id="txtBuildNumberChild" value="<%=buildSchedulesVb.getSubmitterId()%>">
	<input type="hidden" name="buildScheduleStatus" id="txtBuildNumberChild" value="<%=buildSchedulesVb.getBuildScheduleStatus()%>">
	<input type="hidden" name="supportContact" id="txtBuildNumberChild" value="<%=buildSchedulesVb.getSupportContact()%>">
	<input type="hidden" name="notify" id="txtBuildNumberChild" value="<%=buildSchedulesVb.getNotify()%>">
	<input type="hidden" name="parallelProcsCount" id="txtBuildNumberChild" value="<%=buildSchedulesVb.getParallelProcsCount()%>">
	<input type="hidden" name="startTime" id="txtBuildNumberChild" value="<%=buildSchedulesVb.getStartTime()%>">
	<input type="hidden" name="endTime" id="txtBuildNumberChild" value="<%=buildSchedulesVb.getEndTime()%>">
	<input type="hidden" name="duration" id="txtBuildNumberChild" value="<%=buildSchedulesVb.getDuration()%>">
	<input type="hidden" name="txtBuildControls" id="txtBuildControls" value="<%=buildsLength%>">
	<input type="hidden" id="txtSeverityAdd" value="<%=strSeverity%>">
	<input type="hidden" name="csrfPreventionSalt" id="txtCsrfPreventionSalt" value="<c:out value='${csrfPreventionSalt}'/>"/>
	
	<table width="100%" id="tableID" style="padding-bottom:10px">
		<%if("Modify".equalsIgnoreCase(opration)){%>
		<tr>
			<td nowrap><message:message code="buildNo" /></td>
			<td>
				<label style="color: blue;"><%=buildSchedulesVb.getBuildNumber() %></label>
			 </td>
		</tr>
		<%}%>
		<tr>
			<td nowrap><message:message code="scheduleDataAndTime" /></td>
			<td>
				<input maxlength="19" class="x-form-text x-form-field" type="text"  autocomplete="off" id="txtScheduledDateAdd" value="<%=buildSchedulesVb.getScheduledDate()%>" onclick="testValidate()" name="scheduledDate" style="width: 292px;">
			 </td>
			<td nowrap><message:message code="submitterId" /></td>
			<td><label style="color: blue;"><%=buildSchedulesVb.getSubmitterId() != 0 ? buildSchedulesVb.getSubmitterId() : ""%></label></td>
		</tr>
		<tr>
			<td id="tdID"><message:message code="country" />&nbsp;<span style="color:red;">*</span></td>
			<td id="tdID"> 
				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="country" style="width: 292px; text-transform: uppercase" 
				maxlength="2" id="txtAddCountry" value="<%=buildSchedulesVb.getCountry()%>" onkeyup="return fnEnterOnlyAlpha(event,this);" onkeypress="return fnEnterOnlyAlpha(event,this);" 
				onBlur="fnEnterOnlyAlpha(event, this);">
				<img src="images/nav_screen_23.png" class='magimg' id='imgCountry' onclick="fnBlock();fnShowPopupChngCountryLeBook()"/>
			</td>
			<td id="tdID"><message:message code="leBook" />&nbsp;<span style="color:red;">*</span></td>
			<td id="tdID">
				<input class=" x-form-text x-form-field" type="text"  autocomplete="off" name="leBook" style="width: 292px;"
				maxlength="2" id="txtAddLeBook" value="<%=buildSchedulesVb.getLeBook()%>" onkeypress="return blockNonNumbers(this, event, false, false);" 
				onBlur="fnEnterAlphaNumber(event, this);">
				<img src="images/nav_screen_23.png" class='magimg' id='imgLeBook' onclick="fnBlock();fnShowPopupChngCountryLeBook()"/>
			</td>
		</tr>		
		<tr>
			<td nowrap id="tdID"><message:message code="recurringFrequency" /></td>
			<td id="tdID">
				<select class='chosen-select' name="recurringFrequency" id="lstAddRecurringFrequency" size=1 style="width: 300px;">
			         <% for(int index = 0; index< recurringFrequencyAC.size(); index++){
			        	 AlphaSubTabVb alphaSubTabVb = (AlphaSubTabVb)recurringFrequencyAC.get(index);
						if (buildSchedulesVb.getRecurringFrequency().equalsIgnoreCase(alphaSubTabVb.getAlphaSubTab())){%>
						<option Selected value = "<%=alphaSubTabVb.getAlphaSubTab()%>" ><%=alphaSubTabVb.getDescription().trim()%></option>
					<%}else{%>
						<option value = "<%=alphaSubTabVb.getAlphaSubTab()%>" >  <%=alphaSubTabVb.getDescription().trim()%></option>
					<%}}%>
				</select>			
			</td>
			<td id="tdID"><message:message code="majorBuild" />&nbsp;<span style="color:red;">*</span></td>
			<td id="tdID">
				<select class='chosen-select' name="build" id="lstMajorBuild" size=1 onchange="fnChangeMajorBuild()" style="width: 300px;" >
					<option selected='selected' value="-1"><message:message code="select" /></option>
			         <% for(ProgramsVb programsVb: majorBuildAC){
						if (buildSchedulesVb.getBuild().equalsIgnoreCase(programsVb.getProgram())){%>
						<option Selected value = "<%=programsVb.getProgram()%>" ><%=programsVb.getProgramDescription().trim()%></option>
					<%}else{%>
						<option value = "<%=programsVb.getProgram()%>" >  <%=programsVb.getProgramDescription().trim()%></option>
					<%}}%>
				</select>
			</td>			
		</tr>
	</table>
	<div id="scheduleTable">
<%if(buildControlsAC!=null && buildControlsAC.size()>0){%>
	   <table class="display" id="gridtableID">
			<thead> 
			<tr>
				<th width="40%" class="ui-state-default" id='tdBuildName' nowrap height="20"><message:message code="build" /></th>
				<th width="10%" class="ui-state-default" id='tdRun' height="20"><message:message code="run" /><br/><input type="checkbox" name="chkAll2" id="chkAll2" onClick="javascript:fnSelectall(this,'chkAll2','Run')">&nbsp;</th>
				<th width="10%" class="ui-state-default" id='tdDebug' height="20"><message:message code="debug" /><br/><input type="checkbox" name="chkAll4" id="chkAll4" onClick="javascript:fnSelectall(this,'chkAll4','Debug')"></th>
				<th width="15%" class="ui-state-default" id='tdFullBuild' height="20"><message:message code="fullBuild" /><br/><input type="checkbox" name="chkAll3" id="chkAll3" onClick="javascript:fnSelectall(this,'chkAll3','FullBuild')"></th>
				<th width="25%" class="ui-state-default" id='tdLastBuild' nowrap height="20"><message:message code="lastBuild" /></th>
			</tr>
		</thead>
		<tbody>
	<%if(buildControlsAC!=null && buildControlsAC.size()>0){
	int Ctr1=0;
	for (BuildControlsVb buildControlsVb :  buildControlsAC){
		if("Add".equalsIgnoreCase(opration)){buildControlsVb.setDebug(strDebugMode);}%>
	<tr  <%if(buildControlsVb.getBuildLevel() ==1){%>   <%}else{%>  id="toggle-more" <%}%> >
	<% String buildModule=buildControlsVb.getProgramDescription() ==null || buildControlsVb.getProgramDescription().isEmpty() ? buildControlsVb.getBuildModule():buildControlsVb.getProgramDescription() ;
	String buildModuleFrmt = "";
	if("YES".equalsIgnoreCase(buildControlsVb.getRunIt()) || "Y".equalsIgnoreCase(buildControlsVb.getRunIt()))
		 if(buildControlsVb.getBuildLevel() ==1){
			buildModuleFrmt="<b><font color='blue'>&nbsp;&nbsp;"+buildModule+"</font></b>";
		 }else{
			buildModuleFrmt="<b><font color='blue' style='margin-left:20px;'>&nbsp;&nbsp;"+buildModule+"</font></b>";
		 }
	else
		 if(buildControlsVb.getBuildLevel() ==1){
			buildModuleFrmt="<font color='black'>&nbsp;&nbsp;"+buildModule+"</font>";
		 }else{
			buildModuleFrmt="<font color='black' style='margin-left:20px;'>&nbsp;&nbsp;"+buildModule+"</font>";
		 }
	if(buildControlsVb.getBuildLevel() == 1){%>
		<td nowrap id="<%=buildControlsVb.getBuildModule()%>#<%=Ctr1%>">
		 <%if("MAJORBLD".equalsIgnoreCase(buildControlsVb.getProgramType())){%>
			 <img id="clickTrigger" class="<%=buildControlsVb.getBuildModule()%>" src="images/arrow_right.png"/>
		 <%}%>
		<%=buildModuleFrmt%></td>
	<% }else if(buildControlsVb.getBuildLevel() == 2){%>
		<td nowrap id="<%=buildControlsVb.getBuildModule()%>#<%=Ctr1%>">
		 <%if("MAJORBLD".equalsIgnoreCase(buildControlsVb.getProgramType())){%>
			 <img id="clickTrigger" class="<%=buildControlsVb.getBuildModule()%>" src="images/arrow_right.png"/>
		 <%}%>
		<%=buildModuleFrmt%></td>
	<% }else if(buildControlsVb.getBuildLevel() == 3){%>
		<td nowrap id="<%=buildControlsVb.getBuildModule()%>#<%=Ctr1%>" >
		 <%if("MAJORBLD".equalsIgnoreCase(buildControlsVb.getProgramType())){%>
			 <img id="clickTrigger" class="<%=buildControlsVb.getBuildModule()%>" src="images/arrow_right.png"/>
		 <%}%>
		<%=buildModuleFrmt%></td>
	<%}%>
	<input type="hidden" name="<%=buildControlsVb.getBuildModule()%>#<%=Ctr1+"DESC"%>" id="<%=buildControlsVb.getBuildModule()%>#<%=Ctr1+"DESC"%>" value="<%=buildModule%>">
	<input type="hidden" name="txtSubBuildNumber<%=Ctr1%>" value="<%=buildControlsVb.getSubBuildNumber()%>">
	<input type="hidden" name="txtBuild<%=Ctr1%>" value="<%=buildControlsVb.getBuildModule()%>">
	<input type="hidden" name="txtAssociatedBuild<%=Ctr1%>" value="<%=buildControlsVb.getBuild()%>">
	<input type="hidden" name="txtCountry<%=Ctr1%>" value="<%=buildControlsVb.getCountry()%>">
	<input type="hidden" name="txtLeBook<%=Ctr1%>" value="<%=buildControlsVb.getLeBook()%>">
	<input type="hidden" name="txtBCSequence<%=Ctr1%>" value="<%=buildControlsVb.getBcSequence()%>">
	<input type="hidden" name="txtSubmitterId<%=Ctr1%>" value="<%=buildControlsVb.getMaker()%>">
	<input type="hidden" name="txtLevel<%=Ctr1%>" value="<%=buildControlsVb.getBuildLevel()%>">
	<input type="hidden" name="txtMakerId<%=Ctr1%>" value="<%=buildControlsVb.getMaker()%>">
	<input type="hidden" name="txtVerifierId<%=Ctr1%>" value="<%=buildControlsVb.getMaker()%>">
	<input type="hidden" name="txtProgramType<%=Ctr1%>" value="<%=buildControlsVb.getProgramType()%>">
	<input type="hidden" name="txtModuleStatusAt<%=Ctr1%>" value="211">
	<input type="hidden" name="txtModuleStatus<%=Ctr1%>" value="P">
	<input type="hidden" name="txtExpandFlag<%=Ctr1%>" value="<%=buildControlsVb.getExpandFlag()%>">
	<input type="hidden" name="chkboxHidden<%=Ctr1%>" id="chkboxHidden<%=Ctr1%>" value="<%=buildControlsVb.getRunIt()%>">
	<input type="hidden" name="chkboxDebugHidden<%=Ctr1%>" id="chkboxDebugHidden<%=Ctr1%>" <%if("".equalsIgnoreCase(buildControlsVb.getDebug())){ %> value="N" <%}else{%> value="<%=buildControlsVb.getDebug()%>" <%}%>>
	<input type="hidden" name="chkboxFullBuildHidden<%=Ctr1%>" id="chkboxFullBuildHidden<%=Ctr1%>"  <%if("".equalsIgnoreCase(buildControlsVb.getFullBuild())){ %> value="N" <%}else{%> value="<%=buildControlsVb.getFullBuild()%>" <%}%>>
	
	<% if("Y".equalsIgnoreCase(buildControlsVb.getRunIt()) || "YES".equalsIgnoreCase(buildControlsVb.getRunIt())){%>
		<td align="center">
			<input class="checkbox" CHECKED type="checkbox" value="<%=buildControlsVb.getBuildModule()%>#<%=Ctr1%>" 
			id="<%=buildControlsVb.getBuildModule()%>#<%=buildControlsVb.getBuild()%>#<%=Ctr1%>" name="Run<%=Ctr1%>" id="Run" 
			onClick="checkChilds(this,'Run');">
		</td>
	<%}else{%>
		<td align="center">
			<input class="checkbox" type="checkbox" value="<%=buildControlsVb.getBuildModule()%>#<%=Ctr1%>" 
			id="<%=buildControlsVb.getBuildModule()%>#<%=buildControlsVb.getBuild()%>#<%=Ctr1%>" name="Run<%=Ctr1%>" id="Run" 
			onClick="checkChilds(this,'Run');">
		</td>
	<%}
	if("Y".equalsIgnoreCase(strDebugMode) || "YES".equalsIgnoreCase(buildControlsVb.getDebug())){%>
		<td align="center">
			<input class="checkbox" CHECKED type="checkbox" value="<%=buildControlsVb.getBuildModule()%>#<%=Ctr1%>" 
			id="<%=buildControlsVb.getBuildModule()%>#<%=buildControlsVb.getBuild()%>#<%=Ctr1%>" name="Debug<%=Ctr1%>" id="Debug" 
			onClick="checkChilds(this,'Debug');">
		</td>
	<%}else{%>
		<td align="center">
		<input class="checkbox" type="checkbox"  value="<%=buildControlsVb.getBuildModule()%>#<%=Ctr1%>" 
			id="<%=buildControlsVb.getBuildModule()%>#<%=buildControlsVb.getBuild()%>#<%=Ctr1%>" name="Debug<%=Ctr1%>"  id="Debug<%=Ctr1%>" 
			onClick="checkChilds(this,'Debug');">
		</td>
	<%}
	if("Y".equalsIgnoreCase(strFullBuildMode) || "YES".equalsIgnoreCase(buildControlsVb.getFullBuild())){%>
		<td align="center">
			<input class="checkbox" CHECKED type="checkbox"  value="<%=buildControlsVb.getBuildModule()%>#<%=Ctr1%>" 
			id="<%=buildControlsVb.getBuildModule()%>#<%=buildControlsVb.getBuild()%>#<%=Ctr1%>" name="FullBuild<%=Ctr1%>" id="FullBuild<%=Ctr1%>" 
			onClick="checkChilds(this,'FullBuild');">
		</td>
	<%}else{%>
		<td align="center">
			<input class="checkbox" type="checkbox"  value="<%=buildControlsVb.getBuildModule()%>#<%=Ctr1%>" 
			id="<%=buildControlsVb.getBuildModule()%>#<%=buildControlsVb.getBuild()%>#<%=Ctr1%>" name="FullBuild"  id="FullBuild" 
			onClick="checkChilds(this,'FullBuild');">
	</td>
	<%}%>	
	<td align="center">
	<% String strLastBuildDt = "";
		if(buildControlsVb.getLastBuildDate()!=null && buildControlsVb.getLastBuildDate().length()>0){
			strLastBuildDt = buildControlsVb.getLastBuildDate();
			strLastBuildDt = strLastBuildDt.substring(0, strLastBuildDt.lastIndexOf(":"));
		}
		strLastBuildDt= strLastBuildDt.replaceAll("/","-");%>
		<%if("YES".equalsIgnoreCase(buildControlsVb.getRunIt()) || "Y".equalsIgnoreCase(buildControlsVb.getRunIt())){%>
			<b><font color='blue'><%=strLastBuildDt%>&nbsp;</font></b></td>
		<%}else{%>	
			<font color='black'><%=strLastBuildDt%>&nbsp;</font></td>
		<%}%>	
	</tr><%Ctr1++;}}%>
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
			<th class="ui-state-default" width="40%" nowrap height="20"><message:message code="build" /></th>
			<th class="ui-state-default" width="10%" nowrap height="20"><message:message code="run" /></th>
			<th class="ui-state-default" width="10%" nowrap height="20"><message:message code="debug" /></th>
			<th class="ui-state-default" width="15%" nowrap height="20"><message:message code="fullBuild" /></th>
			<th class="ui-state-default" width="25%" nowrap height="20"><message:message code="lastBuild" /></th>
		</tr>
	</thead>
	<tbody></tbody>
	</table><%}%>
	</div>
<% if(ValidationUtil.isValid(strResult) && "S".equalsIgnoreCase(strSeverity)){%>
	<script type="text/javascript">
		showAlert("<message:message code='success' javaScriptEscape='true' />", "<%=strResult%>", '', '');
		enableFormItemsFixedAmt(true);
	</script>
<%}else if(ValidationUtil.isValid(strResult) && "F".equalsIgnoreCase(strSeverity)){%>
	<script type="text/javascript">
		showAlert("<message:message code='failed' javaScriptEscape='true' />", "<%=strResult%>", 'error', '');
	</script>
<%}%>
<script>
$(function() {
	$('#txtScheduledDateAdd').datepick();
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
<table id="btnSaveClose" border="0" width="200" align="center">
  <tr>
    <td id="tdApproverec" width="70">
      <div align="center" id="imgSave" >
		<%if("Add".equalsIgnoreCase(opration)){%>      	
      		<a href="#" class="button add" id="buttonSave" title="<message:message code="add" />" onclick="fnSave()"><message:message code="add" /></a>
      	<%}else{%>
      		<a href="#" class="button modify" id="buttonSave" title="<message:message code="modify" />" onclick="fnSave()"><message:message code="modify" /></a>
      	<%}%>
      </div>
    </td>
    <td style="width:10%"></td>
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
<%}%>
</div>
<style type="text/css">
.slidingDivSelection{
	overflow:hidden !important;
}
#toggle-more > td:first > b > font{
	margin-left:20px;
}
#frmBuildSchedulesAdd > div > #gridtableID_wrapper > .dataTables_scroll > .dataTables_scrollBody > #gridtableID > tbody > tr:hover{
	background-color: rgb(108, 197, 234);
}
#frmBuildSchedulesAdd > div > #gridtableID_wrapper > .dataTables_scroll > .dataTables_scrollBody{
   background: repeating-linear-gradient(#E3F1F8,#E3F1F8 24px,white 24px,white 48px);
}
#scheduleTable{
	background: repeating-linear-gradient(#E3F1F8,#E3F1F8 24px,white 24px,white 48px);
}
#frmBuildSchedulesAdd > div > #gridtableID_wrapper > .dataTables_scroll > .dataTables_scrollBody > #gridtableID > tbody > tr > td{
	height:24px;
}
#frmBuildSchedulesAdd > div > #gridtableID_wrapper > .dataTables_scroll > .dataTables_scrollBody > #gridtableID{
	border:none !important;
}
.odd{
	background:none;
}
.even{
	background:none;
}
#gridtableID_wrapper{
	margin-top:0px !important;
}
</style>