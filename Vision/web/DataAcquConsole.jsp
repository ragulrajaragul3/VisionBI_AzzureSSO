<%@page import="com.vision.vb.DataAcquConsoleVb"%>
<%@page import="com.vision.util.ValidationUtil"%>
<%@include file="taglib_includes.jsp" %>
<%@page import="com.vision.util.Constants"%>
<%@page import="org.apache.commons.lang.StringUtils"%>
<%@page import="com.vision.util.CommonUtils"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@include file="StringUtils.jsp"%>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<%	
	String actionType = "Clear";
	DataAcquConsoleVb vObjMain = null;
	List<DataAcquConsoleVb> acqList = null;
	ArrayList<Object> acqListData = new ArrayList<Object>();
  	HttpSession httpses = request.getSession();
  	ExceptionCode exceptionCode = null;
  	int intRecCount=0;
	if("Clear".equalsIgnoreCase(actionType)){
		vObjMain = new DataAcquConsoleVb();
	}
	if (request.getAttribute("dataAcqPageLoadValues") != null) {
		exceptionCode = (ExceptionCode)request.getAttribute("dataAcqPageLoadValues");
		vObjMain = (DataAcquConsoleVb)exceptionCode.getOtherInfo();
		acqList = (List<DataAcquConsoleVb>)exceptionCode.getRequest();
	}
	if(acqList!=null){
		intRecCount = acqList.size();
	}
%>
<%if(exceptionCode.getErrorCode() !=1){
  	String strResult = "";
  	strResult = exceptionCode.getErrorMsg();
	strResult = strResult.replace("'", "");
	strResult = strResult.replace('"', ' ');
	strResult = strResult.replaceAll("  ", "");
	strResult = strResult.trim();
	if(strResult.indexOf(" ORA-")>0)
		strResult = strResult.substring(0, strResult.indexOf(" ORA-"));
%>
<script>
	isNoOpsProfile = true;
	$('#lightcontentreview').css('background','none');
	$('.white_overlaycontentreview').css('background','none');
	var getErrorMsg ='<%=strResult%>'; 
	$.msgBox({
		title:"<message:message code='error' javaScriptEscape='true' />", 
		    content:getErrorMsg,
		    type:"error"
		});
</script>
<%}%>
<%if(acqList != null){%>
 <script type="text/javascript" src="js/jquery.dataTables.js"></script>
<script>
	isNoOpsProfile = true;
$(document).ready(function(){
	var cenH=$('#center').parent().height();
	var Ch=(cenH*85)/100;
	
	/*  $('.display').DataTable( {
        "scrollY":""+Ch+"px",
		"scrollCollapse": true,
		"paging": false,
		"info": false,
		"destroy": false,
		"bAutoWidth": false,
		"order": [[ 3, "desc" ]],
        "columns": [
                  { width: "3%" },
                  { width: "17%" },
                  { width: "8%" },
                  { width: "8%" },
                  { width: "8%" },
                  { width: "8%" },
                  { width: "8%" },
                  { width: "8%" },
                  { width: "8%" },
                  { width: "8%" },
                  { width: "8%" },
                  { width: "8%" }
               ]
	   }); */
    
   
	table=$('.display').dataTable( {
		"scrollY":""+Ch+"px",
		"scrollCollapse": true,
		"paging": false,
		"searching": false,
		"info": false,
		"ordering": false,
		"destroy": false,
		"bAutoWidth": false,
        "columns": [
                  { width: "3%" },
                  { width: "10%" },
                  { width: "7%" },
                  { width: "17%" },
                  { width: "8%" },
                  { width: "8%" },
                  { width: "8%" },
                  { width: "8%" },
                  { width: "8%" },
                  { width: "8%" },
                  { width: "8%" },
                  { width: "8%" },
                  { width: "8%" },
                  { width: "8%" }
               ]
	     });
		$(window).resize( function () {
			table.fnAdjustColumnSizing(false);
			var t = setTimeout(function () { table.fnAdjustColumnSizing(false);}, 100);
        });
});

function arr_diff(a1, a2)
{
  var a=[], diff=[];
  for(var i=0;i<a1.length;i++)
    a[a1[i]]=a1[i];
  for(var i=0;i<a2.length;i++)
    if(a[a2[i]]) delete a[a2[i]];
    else a[a2[i]]=a2[i];
  for(var k in a)
   diff.push(a[k]);
  return diff;
}
 /*
function test(){
   fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'DataAcquConsole.htm',
 	 type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
 	 beforeSend: function (){
	 	 	 },complete: function (){
         },success: function(output) {
		 	 if(output!="" && output!="0"){
		 	 	var el = document.createElement( 'div' );
	            el.innerHTML = output;
	            var trLength=$(el).find('#frmDataAcquConsole > table > tbody > tr').length;
	            var tdLength=$(el).find('#frmDataAcquConsole > table > tbody > tr:eq(0) > td').length;
	       	    var length =$('#frmDataAcquConsole > #gridtableID_wrapper > .dataTables_scroll > .dataTables_scrollBody').length;
	       	    alert("trLength : "+trLength+"tdLength : "+tdLength+"length : "+length);
	       	    var newall = [];
				var oldall = [];
	       	   			  $('#gridtableID > tbody > tr').each(function(i){
				    			oldall[i]=$(this).attr('id');
				    			console.log("Old : "+oldall[i]);
				    	 });
				    	 var difference = [];
	       	        if(length >0){
				    	 $(el).find('#frmDataAcquConsole > table > tbody > tr').each(function(i){
				    		var rId=$(this).attr('id');
				    			newall[i]=rId;
				    			console.log("New : "+newall[i]);
				    			
				    		var rIdExists=$('#frmDataAcquConsole > #gridtableID_wrapper > .dataTables_scroll > .dataTables_scrollBody > table > tbody > tr#'+rId+'').length;
				    		alert(rIdExists);
				    		if(rIdExists > 0){
				    			for(var colId=0; colId<= tdLength; colId++){
				    			alert(rId+"_"+colId);
				         			var newVal=$(el).find('#frmDataAcquConsole > table > tbody > tr#'+rId+' > td#'+rId+"_"+colId+'').html();
				         							    		console.log("newVal:"+newVal);
				         			
				         			var existingVal=$('#frmDataAcquConsole > #gridtableID_wrapper > .dataTables_scroll > .dataTables_scrollBody > table > tbody > tr#'+rId+' > td#'+rId+"_"+colId+'').html();
				         			console.log(existingVal);
				         			if(newVal!=existingVal){
				         				$('#frmDataAcquConsole > #gridtableID_wrapper > .dataTables_scroll > .dataTables_scrollBody > table > tbody > tr#'+rId+' > td#'+rId+"_"+colId+'').css('color','deeppink');
				         				$('#frmDataAcquConsole > #gridtableID_wrapper > .dataTables_scroll > .dataTables_scrollBody > table > tbody > tr#'+rId+' > td#'+rId+"_"+colId+'').css('font-wight','bold');
				         				$('#frmDataAcquConsole > #gridtableID_wrapper > .dataTables_scroll > .dataTables_scrollBody > table > tbody > tr#'+rId+' > td#'+rId+"_"+colId+'').html(newVal);
				         			}
			         			}
		         			}else{
				    			var out=$(el).find('#frmDataAcquConsole > table > tbody > tr#'+rId+'').html();
				    			$('#frmDataAcquConsole > #gridtableID_wrapper > .dataTables_scroll > .dataTables_scrollBody > table > tbody').append("<tr id="+rId+">"+out+"</tr>");
				    			table.fnAdjustColumnSizing(false);
								var t = setTimeout(function () { table.fnAdjustColumnSizing(false);}, 100);
				    		}
				    	 });
				    	 jQuery.grep(oldall, function(el) {
						     if (jQuery.inArray(el,newall) == -1) difference.push(el);
						});

						 if(stringHasValue(difference)){
							for(k=0; k < difference.length; k++){
								$('#frmDataAcquConsole > #gridtableID_wrapper > .dataTables_scroll > .dataTables_scrollBody > table > tbody > tr#'+difference[k]+'').remove();
							}
						 }
				    	 $("#frmDataAcquConsole > #gridtableID > tbody > tr:odd" ).attr( "class", "row2");
						 $("#frmDataAcquConsole > #gridtableID > tbody > tr:even" ).attr( "class", "row1");
						 $('#frmDataAcquConsole > #gridtableID > tbody > tr').each(function(i){
							$(this).find('td:eq(0)').html(i+1);
							$(this).find('td:eq(0)').css('color','#000');
						 });
		      		 }
				}
		}
  	});
}*/
/*
setInterval(function(){
  fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'DataAcquConsole.htm',
 	 type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
 	 beforeSend: function (){
	 	 	 },complete: function (){
         },success: function(output) {
		 	 if(output!="" && output!="0"){
		 	 	var el = document.createElement( 'div' );
	            el.innerHTML = output;
	            var trLength=$(el).find('#frmDataAcquConsole > table > tbody > tr').length;
	            var tdLength=$(el).find('#frmDataAcquConsole > table > tbody > tr:eq(0) > td').length;
	       	    var length =$('#frmDataAcquConsole > #gridtableID_wrapper > .dataTables_scroll > .dataTables_scrollBody').length;
	       	    var newall = [];
				var oldall = [];
	       	   			  $('#gridtableID > tbody > tr').each(function(i){
				    			oldall[i]=$(this).attr('id');
				    	 });
				    	 var difference = [];
	       	        if(length >0){
				    	 $(el).find('#frmDataAcquConsole > table > tbody > tr').each(function(i){
				    		var rId=$(this).attr('id');
				    			newall[i]=rId;
				    			
				    		var rIdExists=$('#frmDataAcquConsole > #gridtableID_wrapper > .dataTables_scroll > .dataTables_scrollBody > table > tbody > tr#'+rId+'').length;
				    	
				    		if(rIdExists > 0){
				    			for(var colId=0; colId<= tdLength; colId++){
				    				if(colId =="4" || colId =="5" || colId =="6" || colId =="7" || colId =="8" || colId =="9" || colId =="10" || colId =="11" || colId =="12" || colId =="13"){
					         			var newVal=$(el).find('#frmDataAcquConsole > table > tbody > tr#'+rId+' > td#'+rId+"_"+i+"_"+colId+'').html();
					         			var existingVal=$('#frmDataAcquConsole > #gridtableID_wrapper > .dataTables_scroll > .dataTables_scrollBody > table > tbody > tr#'+rId+' > td#'+rId+"_"+i+"_"+colId+'').html();
					         			if(newVal!=existingVal){
					         				$('#frmDataAcquConsole > #gridtableID_wrapper > .dataTables_scroll > .dataTables_scrollBody > table > tbody > tr#'+rId+' > td#'+rId+"_"+i+"_"+colId+'').css('color','deeppink');
					         				$('#frmDataAcquConsole > #gridtableID_wrapper > .dataTables_scroll > .dataTables_scrollBody > table > tbody > tr#'+rId+' > td#'+rId+"_"+i+"_"+colId+'').css('font-wight','bold');
					         				$('#frmDataAcquConsole > #gridtableID_wrapper > .dataTables_scroll > .dataTables_scrollBody > table > tbody > tr#'+rId+' > td#'+rId+"_"+i+"_"+colId+'').html(newVal);
					         			}
					         		}
			         			}
		         			}else{
				    			var out=$(el).find('#frmDataAcquConsole > table > tbody > tr#'+rId+'').html();
				    			$('#frmDataAcquConsole > #gridtableID_wrapper > .dataTables_scroll > .dataTables_scrollBody > table > tbody').append("<tr id="+rId+">"+out+"</tr>");
				    			table.fnAdjustColumnSizing(false);
								var t = setTimeout(function () { table.fnAdjustColumnSizing(false);}, 100);
				    		}
				    	 });
				    	 jQuery.grep(oldall, function(el) {
						     if (jQuery.inArray(el,newall) == -1) difference.push(el);
						});

						 if(stringHasValue(difference)){
							for(k=0; k < difference.length; k++){
								$('#frmDataAcquConsole > #gridtableID_wrapper > .dataTables_scroll > .dataTables_scrollBody > table > tbody > tr#'+difference[k]+'').remove();
							}
						 }
				    	 $("#frmDataAcquConsole > #gridtableID > tbody > tr:odd" ).attr( "class", "row2");
						 $("#frmDataAcquConsole > #gridtableID > tbody > tr:even" ).attr( "class", "row1");
						 $('#frmDataAcquConsole > #gridtableID > tbody > tr').each(function(i){
							$(this).find('td:eq(0)').html(i+1);
							$(this).find('td:eq(0)').css('color','#000');
						 });
		      		 }
				}
		}
  	});
},1000);*/

//pads left
String.prototype.lpad = function(padString, length) {
	var str = this;
    while (str.length < length)
        str = padString + str;
    return str;
}
 
//pads right
String.prototype.rpad = function(padString, length) {
	var str = this;
    while (str.length < length)
        str = str + padString;
    return str;
}

function removeOverlay(){
	$('body > #commonOverlay').remove();
}
function getChartData(CurTxt,objId,YTP,INP,FAIL,COMP,TOT){

	$('body').append('<div id="commonOverlay" style="z-index:1 !important;"></div>');
	document.getElementById('lightcontent').style.display='block';
	document.getElementById('fadecontent').style.display='block';	
	var w=$('#center').parent().width();
		var aw=(w-386)/2;
		$('.white_overlaycontent').css('left',aw);
		$('.white_overlaycontent').css('right',aw);
		$('.white_overlaycontent').css('top','');
		$('.white_overlaycontent').removeClass("top");
  	    $('#lightcontent .slidingDiv').css("height","300px");
  	    
	var catalogDesc=$('.Reports'+objId).html();
	$('#lightcontent > .wowwindow-controlbar > .wowwindow-title').html(CurTxt+" - "+catalogDesc);
		var pref="";
			FusionCharts.setCurrentRenderer('javascript');
	 		if  ( FusionCharts( "myChartIdConsoleChart" ) )  FusionCharts( "myChartIdConsoleChart" ).dispose();
	 		var myChartIdConsoleChart = new FusionCharts( "FusionCharts/Pie3D.swf",  "myChartIdConsoleChart", "100%", "100%", "0", "0" );
	 		var pref="";
	 		pref="<chart theme='fint' numberprefix='' showLegend='1' legendPosition='BOTTOM' showLabels='0'>"+
    				"<set label='Yet To Proces' value='"+YTP+"'/> "+
    				"<set label='In Progress' value='"+INP+"' />"+
   					"<set label='Failed' value='"+FAIL+"' />"+
  					"<set label='Completed' value='"+COMP+"' />"+
 					"<set label='Total' value='"+TOT+"' />"+
				"</chart>";
	 		myChartIdConsoleChart.setXMLData(pref);
	 		myChartIdConsoleChart.render(slidingDiv);
}

</script>
<div id="lbltime"></div>
<form  action="post" name="frmDataAcquConsole" id="frmDataAcquConsole">
	<input type="hidden" name="reportId" id="reportId" value="ACQ_CON_V1" onClick="check();"/>
	<input type="hidden" name="csrfPreventionSalt" id="txtCsrfPreventionSalt" value="<c:out value='${csrfPreventionSalt}'/>"/>
	
	<table class="display" id="gridtableID">
		<thead>
			<tr>
				<th class="ui-state-default" nowrap rowspan="2" style="border-bottom:0px !important;"><message:message code="SNO"/></th>
				<th class="ui-state-default" nowrap rowspan="2" style="border-bottom:0px !important;"><message:message code="businessDate"/></th>
				<th class="ui-state-default" nowrap rowspan="2" style="border-bottom:0px !important;"><message:message code="frequency"/></th>
      			<th class="ui-state-default" nowrap rowspan="2" style="border-bottom:0px !important;"><message:message code="businessCategory"/></th>
      			<th class="ui-state-default" nowrap colspan="5"><message:message code="aDF"/></th>
      			<th class="ui-state-default" nowrap colspan="5"><message:message code="excelUpload"/></th>
            </tr>
            <tr>
				<th class="ui-state-default" nowrap data-id="Yet To Process" id="YET_TO_PROCESS"><message:message code="yetToProcess"/></th>
      			<th class="ui-state-default" nowrap data-id="In Progress" id="IN_PROGRESS"><message:message code="inProgress"/></th>
      			<th class="ui-state-default" nowrap data-id="Failed" id="FAILED"><message:message code="failed"/></th>
      			<th class="ui-state-default" nowrap data-id="Completed" id="COMPLETED"><message:message code="complete"/></th>
      			<th class="ui-state-default" nowrap><message:message code="total"/></th>
      			<th class="ui-state-default" nowrap data-id="Yet To Process" id="YET_TO_PROCESS"><message:message code="yetToProcess"/></th>
      			<th class="ui-state-default" nowrap data-id="In Progress" id="IN_PROGRESS"><message:message code="inProgress"/></th>
      			<th class="ui-state-default" nowrap data-id="Failed" id="FAILED"><message:message code="failed"/></th>
      			<th class="ui-state-default" nowrap data-id="Completed" id="COMPLETED"><message:message code="complete"/></th>
      			<th class="ui-state-default" nowrap><message:message code="total"/></th>
            </tr>
		</thead>
		<tbody>
			<%int aDFUpload=0;
				for (int i = 0; i < acqList.size(); i++) {
					aDFUpload++;
				%>
				<tr id='<%=acqList.get(i).getCategoryType()%>'>
					<td style="text-align:center;"><%=aDFUpload%></td>
					<td style="text-align:center;"><%=acqList.get(i).getBusinessDate1()%></td>
					<td style="text-align:left;"><%=acqList.get(i).getFrequency()%></td>
					<td id="buc<%=i%>" class="Reports<%=i%>" style="text-align:left;color:blue;cursor:pointer;" onClick="drillDownCategoryType('<%=acqList.get(i).getCategoryType()%>','<%=i%>',this,'<%=acqList.get(i).getBusinessDate1()%>','<%=acqList.get(i).getFrequencyProcess()%>','<%=acqList.get(i).getFrequency()%>')"><%=acqList.get(i).getCategoryDesc()%></td>
					<td  id='<%=acqList.get(i).getCategoryType()%>_<%=i%>_4' <%if(acqList.get(i).getDataColumn1()!=null && !"".equalsIgnoreCase(acqList.get(i).getDataColumn1()) && !"0".equalsIgnoreCase(acqList.get(i).getDataColumn1())){%> onClick="drillDownDataWise('<%=acqList.get(i).getCategoryType()%>','<%=i%>',this,'<%=acqList.get(i).getBusinessDate1()%>','<%=acqList.get(i).getFrequencyProcess()%>','<%=acqList.get(i).getFrequency()%>','ADF','YTP')"  style="text-align:right !important;color:#29ABE1;font-weight:bold;cursor:pointer;" <%}else{%> style="text-align:right !important;" <%}%>><%=acqList.get(i).getDataColumn1()%></td>
					<td  id='<%=acqList.get(i).getCategoryType()%>_<%=i%>_5' <%if(acqList.get(i).getDataColumn2()!=null && !"".equalsIgnoreCase(acqList.get(i).getDataColumn2()) && !"0".equalsIgnoreCase(acqList.get(i).getDataColumn2())){%> onClick="drillDownDataWise('<%=acqList.get(i).getCategoryType()%>','<%=i%>',this,'<%=acqList.get(i).getBusinessDate1()%>','<%=acqList.get(i).getFrequencyProcess()%>','<%=acqList.get(i).getFrequency()%>','ADF','UPLIP')" style="text-align:right !important;color:#FF7C22;font-weight:bold;cursor:pointer;" <%}else{%> style="text-align:right !important;" <%}%>><%=acqList.get(i).getDataColumn2()%></td>
					<td  id='<%=acqList.get(i).getCategoryType()%>_<%=i%>_6' <%if(acqList.get(i).getDataColumn3()!=null && !"".equalsIgnoreCase(acqList.get(i).getDataColumn3()) && !"0".equalsIgnoreCase(acqList.get(i).getDataColumn3())){%> onClick="drillDownDataWise('<%=acqList.get(i).getCategoryType()%>','<%=i%>',this,'<%=acqList.get(i).getBusinessDate1()%>','<%=acqList.get(i).getFrequencyProcess()%>','<%=acqList.get(i).getFrequency()%>','ADF','UPLERR')" style="text-align:right !important;color:#8C0400;font-weight:bold;cursor:pointer;" <%}else{%> style="text-align:right !important;" <%}%>><%=acqList.get(i).getDataColumn3()%></td>
					<td  id='<%=acqList.get(i).getCategoryType()%>_<%=i%>_7' <%if(acqList.get(i).getDataColumn4()!=null && !"".equalsIgnoreCase(acqList.get(i).getDataColumn4()) && !"0".equalsIgnoreCase(acqList.get(i).getDataColumn4())){%> onClick="drillDownDataWise('<%=acqList.get(i).getCategoryType()%>','<%=i%>',this,'<%=acqList.get(i).getBusinessDate1()%>','<%=acqList.get(i).getFrequencyProcess()%>','<%=acqList.get(i).getFrequency()%>','ADF','COMP')" style="text-align:right !important;color:#20BF00;font-weight:bold;cursor:pointer;" <%}else{%> style="text-align:right !important;" <%}%>><%=acqList.get(i).getDataColumn4()%></td>
					<td  id='<%=acqList.get(i).getCategoryType()%>_<%=i%>_8' <%if(acqList.get(i).getDataColumn5()!=null && !"".equalsIgnoreCase(acqList.get(i).getDataColumn5()) && !"0".equalsIgnoreCase(acqList.get(i).getDataColumn5())){%> style="text-align:right !important;color:deeppink;font-weight:bold;" <%}else{%> style="text-align:right !important;" <%}%>><%=acqList.get(i).getDataColumn5()%> <%if(acqList.get(i).getDataColumn5()!=null && !"".equalsIgnoreCase(acqList.get(i).getDataColumn5()) && !"0".equalsIgnoreCase(acqList.get(i).getDataColumn5())){%> <img src="images/Reports.png" width="12" height="12" style="cursor:pointer;" onClick="getChartData('ADF','<%=i%>','<%=acqList.get(i).getDataColumn1()%>','<%=acqList.get(i).getDataColumn2()%>','<%=acqList.get(i).getDataColumn3()%>','<%=acqList.get(i).getDataColumn4()%>','<%=acqList.get(i).getDataColumn5()%>');"/> <%}%></td>
					<td  id='<%=acqList.get(i).getCategoryType()%>_<%=i%>_9' <%if(acqList.get(i).getDataColumn6()!=null && !"".equalsIgnoreCase(acqList.get(i).getDataColumn6()) && !"0".equalsIgnoreCase(acqList.get(i).getDataColumn6())){%> onClick="drillDownDataWise('<%=acqList.get(i).getCategoryType()%>','<%=i%>',this,'<%=acqList.get(i).getBusinessDate1()%>','<%=acqList.get(i).getFrequencyProcess()%>','<%=acqList.get(i).getFrequency()%>','XLS','YTP')" style="text-align:right !important;color:#29ABE1;font-weight:bold;cursor:pointer;" <%}else{%> style="text-align:right !important;" <%}%>><%=acqList.get(i).getDataColumn6()%></td>
					<td  id='<%=acqList.get(i).getCategoryType()%>_<%=i%>_10' <%if(acqList.get(i).getDataColumn7()!=null && !"".equalsIgnoreCase(acqList.get(i).getDataColumn7()) && !"0".equalsIgnoreCase(acqList.get(i).getDataColumn7())){%> onClick="drillDownDataWise('<%=acqList.get(i).getCategoryType()%>','<%=i%>',this,'<%=acqList.get(i).getBusinessDate1()%>','<%=acqList.get(i).getFrequencyProcess()%>','<%=acqList.get(i).getFrequency()%>','XLS','UPLIP')" style="text-align:right !important;color:#FF7C22;font-weight:bold;cursor:pointer;" <%}else{%> style="text-align:right !important;" <%}%>><%=acqList.get(i).getDataColumn7()%></td>
					<td  id='<%=acqList.get(i).getCategoryType()%>_<%=i%>_11'<%if(acqList.get(i).getDataColumn8()!=null && !"".equalsIgnoreCase(acqList.get(i).getDataColumn8()) && !"0".equalsIgnoreCase(acqList.get(i).getDataColumn8())){%>  onClick="drillDownDataWise('<%=acqList.get(i).getCategoryType()%>','<%=i%>',this,'<%=acqList.get(i).getBusinessDate1()%>','<%=acqList.get(i).getFrequencyProcess()%>','<%=acqList.get(i).getFrequency()%>','XLS','UPLERR')"  style="text-align:right !important;color:#8C0400;font-weight:bold;cursor:pointer;" <%}else{%> style="text-align:right !important;" <%}%>><%=acqList.get(i).getDataColumn8()%></td>
					<td  id='<%=acqList.get(i).getCategoryType()%>_<%=i%>_12'  <%if(acqList.get(i).getDataColumn9()!=null && !"".equalsIgnoreCase(acqList.get(i).getDataColumn9()) && !"0".equalsIgnoreCase(acqList.get(i).getDataColumn9())){%> onClick="drillDownDataWise('<%=acqList.get(i).getCategoryType()%>','<%=i%>',this,'<%=acqList.get(i).getBusinessDate1()%>','<%=acqList.get(i).getFrequencyProcess()%>','<%=acqList.get(i).getFrequency()%>','XLS','COMP')" style="text-align:right !important;color:#20BF00;font-weight:bold;cursor:pointer;" <%}else{%> style="text-align:right !important;" <%}%>><%=acqList.get(i).getDataColumn9()%></td>
					<td id='<%=acqList.get(i).getCategoryType()%>_<%=i%>_13' <%if(acqList.get(i).getDataColumn10()!=null && !"".equalsIgnoreCase(acqList.get(i).getDataColumn10()) && !"0".equalsIgnoreCase(acqList.get(i).getDataColumn10())){%> style="text-align:right !important;color:deeppink;font-weight:bold;" <%}else{%> style="text-align:right !important;" <%}%>><%=acqList.get(i).getDataColumn10()%> <%if(acqList.get(i).getDataColumn10()!=null && !"".equalsIgnoreCase(acqList.get(i).getDataColumn10()) && !"0".equalsIgnoreCase(acqList.get(i).getDataColumn10())){%><img src="images/Reports.png" width="12" height="12" style="cursor:pointer;" onClick="getChartData('Excel Upload','<%=i%>','<%=acqList.get(i).getDataColumn6()%>','<%=acqList.get(i).getDataColumn7()%>','<%=acqList.get(i).getDataColumn8()%>','<%=acqList.get(i).getDataColumn9()%>','<%=acqList.get(i).getDataColumn10()%>');"/><%}%></td>
				</tr>
				<%}%>	
		</tbody>
	</table>		
</form>

<script>
    var tablePop1=null;
    var tablePopData=null;
    var getErrorMsg =null;
	function drillDownCategoryType(categoryType, loopCnt, obj, date,frequency,freqProcess){
		if(ajx_req1){
 	  		ajx_req1.abort();
    	}
		var queryString='';
			var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
			queryString=queryString+'categoryType='+categoryType;
			queryString=queryString+'&frequency='+frequency;
			queryString=queryString+'&businessDate1='+date;
			queryString=queryString+'&reportId=ACQCON001';
			queryString=queryString+'&csrfPreventionSalt='+saltToken;
	
 	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'drillDownCategoryType.html?'+queryString,
 		 	 type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
 		 	 beforeSend: function (){
	 	  		document.getElementById('lightcontentreview').style.display='none';
				document.getElementById('fadecontentreview').style.display='none';	
				showProgressBar();
   	 	 	 },complete: function (){
	          	hideProgressBar();
	          	if(stringHasValue(getErrorMsg)){
	          		getErrorMsg=null;
	          		return false;
	          	}
	        	document.getElementById('lightcontentreview').style.display='block';
				document.getElementById('fadecontentreview').style.display='block';
				     
				document.getElementById('categoryType').value=categoryType;
				$('#labelDataPop1 > span').html(date);
				$('#labelDataPop2 > span').html(freqProcess);
				$('#labelDataPop3 > span').html($('#buc'+loopCnt).text());
		
				/*Setting Datatable Height*/				
				var lightcontentreviewH=$('#lightcontentreview').height();
				var barHeight=$('#lightcontentreview > .wowwindow-controlbar').height();
				$('.slidingDiv1').css('height',lightcontentreviewH-barHeight-10);
				var slidingDiv1H=$('.slidingDiv1').height();
				var slidingDiv1TableH=(slidingDiv1H*80)/100-20;
				
				tablePop1=$('.slidingDiv1 > .display').dataTable( {
					"scrollY":""+slidingDiv1TableH+"px",
			 		"scrollCollapse": true,
			 		"paging": false,
			 		"searching": false,
			 		"info": false,
			 		"ordering": false,
			 		"bAutoWidth": false,
      				"columns": [
	                  { width: "3%" },
	                  { width: "17%"},
	                  { width: "8%" },
	                  { width: "8%" },
	                  { width: "8%" },
	                  { width: "8%" },
	                  { width: "8%" },
	                  { width: "8%" },
	                  { width: "8%" },
	                  { width: "8%" },
	                  { width: "8%" },
	                  { width: "8%" }
               		]
			 	});
			 	$('body').append('<div id="commonOverlay"></div>');
  	         },success: function(output) {
 			 	 if(output!="" && output!="0"){
 				 	 $('#lightcontentreview').html(output);
 			      }else{
 			 		 $('#lightcontentreview').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/></p>');
 			      }
 	 			}
 		  });
	}
	
	
	function drillDownDataWise(categoryType, loopCnt, obj, date,frequency,freqProcess,acqProcess,acqStatus){
	
		var queryString='';
			var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
			queryString=queryString+'categoryType='+categoryType;
			queryString=queryString+'&frequency='+frequency;
			queryString=queryString+'&businessDate1='+date;
			queryString=queryString+'&logicFlag=B';
			queryString=queryString+'&acqProcessType='+acqProcess;
			queryString=queryString+'&acquisitionStatus='+acqStatus;
			queryString=queryString+'&reportId=ACQCON001';
			queryString=queryString+'&csrfPreventionSalt='+saltToken;
	
			if(ajx_req1){
	 	  		ajx_req1.abort();
	    	}
	
 	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'drillDownAcquistionData.html?'+queryString,
 		 	 type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
 		 	 beforeSend: function (){
	 	  		document.getElementById('lightcontentreviewDataAcq').style.display='none';
				document.getElementById('fadecontentreviewDataAcq').style.display='none';	
				showProgressBar();
   	 	 	 },complete: function (){
	          	hideProgressBar();
	          	if(stringHasValue(getErrorMsg)){
	          		getErrorMsg=null;
	          		return false;
	          	}
	        	document.getElementById('lightcontentreviewDataAcq').style.display='block';
				document.getElementById('fadecontentreviewDataAcq').style.display='block';	
				
				$('#frmDataAcquConsoleStakeHolder > #categoryType').val(categoryType);	
				$('#frmDataAcquConsoleStakeHolder > #txtStakeHolderFrequency').val(frequency);	
				$('#frmDataAcquConsoleStakeHolder > #txtStakeHolderBusinessDate').val(date);	
				$('#frmDataAcquConsoleStakeHolder > #txtStakeHolderProcessType').val(acqProcess);	
				$('#frmDataAcquConsoleStakeHolder > #txtStakeHolderProcessStatus').val(acqStatus);	

				if(document.getElementById('categoryType')){
					document.getElementById('categoryType').value=categoryType;
				}
				
				 $('#labelDataPop1 > span').html(date);
				 $('#labelDataPop2 > span').html(freqProcess);
				 $('#labelDataPop3 > span').html($('#buc'+loopCnt).text());
				 $('#labelDataPop4 > span').html(acqProcess);
		
				 var cType=$('#buc'+loopCnt).text();
				 $('#lightcontentreviewDataAcq > .wowwindow-controlbar > .wowwindow-title').append(" - "+cType+" - "+freqProcess+" - "+acqProcess+" <message:message code='details' />");
				
				/*Setting Datatable Height*/				
				var lightcontentreviewH=$('#lightcontentreviewDataAcq').height();
				var barHeight=$('#lightcontentreviewDataAcq > .wowwindow-controlbar').height();
				$('.slidingDivDataAcq').css('height',lightcontentreviewH-25-10);
				var slidingDiv1H=$('.slidingDivDataAcq').height();
				var slidingDiv1TableH=(slidingDiv1H*80)/100-20;
				
				tablePopData=$('.slidingDivDataAcq > .display').dataTable( {
               		"scrollY":""+slidingDiv1TableH+"px",
			 		"scrollCollapse": true,
			 		"paging": false,
			 		"searching": false,
			 		"info": false,
			 		"ordering": false,
			 		"destroy": false
			 	});
			 	$('body').append('<div id="commonOverlay"></div>');
  	         },success: function(output) {
 			 	 if(output!="" && output!="0"){
 				 	 $('#lightcontentreviewDataAcq').html(output);
 			      }else{
 			 		 $('#lightcontentreviewDataAcq').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/></p>');
 			      }
 	 			}
 		  });
	
	}
</script>

<style type="text/css">
.slidingDivAlert{
    background-color: #FFF;
}
#lightcontentreviewAlert {
	top: -2% !important;
}
#gridtableID > tbody > tr > td:nth-child(1) {
  	text-align:center !important;
 }
  #gridtableID > tbody > tr > td:nth-child(7),#gridtableID > tbody > tr > td:nth-child(12) {
  	/*color:deeppink;*/
 }
 #gridtableID > tbody > tr > td{
  	color:#000;
  	height: 20px;
    padding: 0 3px;
 }
 .display th{
 	border: 1px solid #DFE8F6 !important;
 }
 .labelData{
   font-size:12px;
   padding-left:10px;
   padding-bottom:8px;
   font-weight:bold;
   color: #000 !important;
 }
 .labelData > span{
  color:blue;
 }
 .white_overlaycontent{
 	width:386px !important;
 	min-width:386px !important;
 }
.slidingDiv{
 	width:380px !important;
 }
</style>

<div id="lightcontent" class="white_overlaycontent" style="z-index:999 !important;">
	<div class="wowwindow-controlbar">
		<div onclick="lightclose();removeOverlay();" title="<message:message code="clickToClose"/>"style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
		<span class="wowwindow-title"><message:message code="glMerge"/></span>
	</div>
	<div class="slidingDiv"  id="slidingDiv" style="display: block;">
	</div>
</div>
<div id="fadecontent" class="black_overlaycontent"></div>

<div id="lightcontentreview" class="white_overlaycontentreview">
		<div class="wowwindow-controlbar">
			<div onclick="lightclosereview();" title="<message:message code="clickToClose"/>" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
			<span class="wowwindow-title"><message:message code="dataAcquisitionsBusinessCategoryWise" /></span>
		</div>
		<div class="slidingDivreview" style="display: block;background-color:#000;height:500px;width:560px;">
		</div>
	</div>
	<div id="fadecontentreview" class="black_overlaycontentreview"></div>
	
<div id="lightcontentreviewDataAcq" class="white_overlaycontentreviewDataAcq">
		<div class="wowwindow-controlbar">
			<div onclick="lightclosereviewDataAcq();" title="<message:message code="clickToClose"/>" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
			<span class="wowwindow-title"><message:message code="dataAcquisitionsStakeHodlerWise" /></span>
		</div>
		<div class="slidingDivreviewDataAcq" style="display: block;background-color:#000;height:500px;width:560px;">
		</div>
	</div>
	<div id="fadecontentreviewDataAcq" class="black_overlaycontentreviewDataAcq"></div>	
	
<div id="lightcontentreviewAlert" class="white_overlaycontentreviewAlert">
		<div class="wowwindow-controlbar">
			<div onclick="lightclosereviewAlert();" title="<message:message code="clickToClose"/>" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
			<span class="wowwindow-title"><message:message code="alertSmsForBusinessDate" /></span>
		</div>
		<div class="slidingDivreviewAlert" style="display: block;background-color:#000;height:500px;width:560px;">
		</div>
	</div>
	<div id="fadecontentreviewAlert" class="black_overlaycontentreviewAlert"></div>		
	
<div id="lightcontentreviewTemplate" class="white_overlaycontentreviewTemplate">
		<div class="wowwindow-controlbar">
			<div onclick="lightclosereviewTemplate();" title="<message:message code="clickToClose"/>" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
			<span class="wowwindow-title"><message:message code="dataAcquistion" /></span>
		</div>
		<div class="slidingDivreviewTemplate" style="display: block;background-color:#000;height:500px;width:560px;">
		</div>
	</div>
	<div id="fadecontentreviewTemplate" class="black_overlaycontentreviewTemplate"></div>		
<%}%>	