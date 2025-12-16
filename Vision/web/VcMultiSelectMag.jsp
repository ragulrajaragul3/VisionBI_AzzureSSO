<%@page import="com.vision.util.ValidationUtil"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
 <%@page import="com.vision.util.Constants"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.vb.MagnifierResultVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@taglib uri="http://www.springframework.org/tags" prefix="message"%>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<%	/* JSP Variables Initialisation */
	int intRecCount        = 0; 
	String actionType = "Clear"; 
  	int Ctr =0;
  	int pageSize = 20;
  	HttpSession httpses = request.getSession();
	String strVerifierName    = "";
	ExceptionCode exceptionCode = null;
	MagnifierResultVb vObjMagTab   = null;
	int queryPopupLength = -1;
	ArrayList arrListMain  = null;
	int intDisplaySize     = 20;
	String popUpSelectedDesc="";
	String currMagnifier ="";
	MagnifierResultVb magnifierResultVb = new MagnifierResultVb(); 
	if(request.getAttribute("ExceptionCode")!=null){
		exceptionCode = (ExceptionCode)request.getAttribute("ExceptionCode");
		magnifierResultVb = (MagnifierResultVb)exceptionCode.getOtherInfo();
		arrListMain = (ArrayList)exceptionCode.getResponse();
		intRecCount = arrListMain.size();
		currMagnifier =exceptionCode.getActionType();
	}
	long totalRows = magnifierResultVb.getTotalRows();
	int index = (magnifierResultVb.getInternalStatus()==0 ? 1: magnifierResultVb.getInternalStatus());
	String displayMessage = (((index-1) * pageSize) +1)   + " to " + ((index * pageSize) > magnifierResultVb.getTotalRows() ? magnifierResultVb.getTotalRows() : (index * pageSize)) + " of " + magnifierResultVb.getTotalRows();
%>
<style type="text/css">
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
.vcRow1{
background-color: #e3f1f8;
height: 22px;
}
.vcRow2{
background-color: #fff;
height: 22px;
}
.selectedTR{
background-color:#29abe1;
} 
</style>
<Script>
<%-- var popUpSelectedDesc="<%=popUpSelectedDesc%>"; --%>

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
function fnVcExistingMagQuery(){
	var dataVal= document.getElementById('existingSearch').value;
	
	refreshDataProvider2(dataVal,"search");
}

/* $('#existingSearch').keyup(function(){
	refreshDataProvider2($(this).val(),"search");
	//searchTableExisting($(this).val());
	
}); */
 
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
	document.getElementById('lightcontentvalidreview').style.display='none';
	document.getElementById('fadecontentvalidreview').style.display='none';
	$('body > #commonOverlay').remove();
}

function fnSelect(obj){
	var dataname=$('tbody > tr#'+obj).attr('data-name');
	if(dataname == "selected"){
		$('tbody > tr#'+obj).removeAttr('style');
		$('tbody > tr#'+obj).attr('data-name','');
	}else{
	 if(document.getElementById('txtColumnSix').value =="MULTIPLE"){
	    $('tbody > tr#'+obj).css('background-color','#29abe1');
		$('tbody > tr#'+obj).attr('data-name','selected');
	  }else{
	    $("#confirmtest tr").removeClass("selectedTR")
	    $("#confirmtest tr").attr('data-name','')
	    $('#'+obj).addClass("selectedTR"); 
		$('tbody#confirmtest > tr#'+obj).attr('data-name','selected');
	  }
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
  var validationRulID = new Array();
  $('tbody#test > tr').each(function(){
	  validationRulID.push($(this).find('td').html());
 });
  $('.display1 > tbody > tr').each(function() {
	var dataname=$(this).attr('data-name');
	var id=$(this).attr('id');
	var exists=$(this).find('td').html();
	  var tmpCheck = validationRulID.indexOf(exists);
		if(tmpCheck == '-1'){
			if(dataname == "selected" || dataname == "selectedTR"){
				$('#test').append("<tr>"+$(this).html()+"</tr>");
				$('#test').find('tr').removeAttr('onClick');
				$('#test').find('tr').attr('data-name','');
				if(document.getElementById('txtColumnSix').value =="SINGLE"){
				   $('#test').find('tr').prev().remove();
				}
			}
		}
 });
  $('tbody#test > tr').each(function(i) {
	  $(this).attr('id','remove'+i);
	  $(this).attr('onClick',"fnRemoveSelect('remove"+i+"')");
  });
  $( "tbody#test > tr:odd" ).attr( "class", "vcRow1");
  $( "tbody#test > tr:even" ).attr( "class", "vcRow2");
	
	/* selectedTable.fnAdjustColumnSizing(false);
	var t = setTimeout(function () { selectedTable.fnAdjustColumnSizing(false);}, 100); */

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
function fnValidationRuleIDOkay(){
	var validationRulID = new Array();
	$('tbody#test > tr').each(function(){
		validationRulID.push($(this).find('td').html());
	});
	var validationRulIDDesc = "";
	var dynIndex = "";

	 if(document.getElementById('trID')){
		 dynIndex=document.getElementById('trID').value;
	 }
	/* for criteria1 textBox value */
	if(document.getElementById('txtCurrMag').value =="First"){
		$('#gridtableID1 > tbody > tr.'+dynIndex+' > td > #criteria1').val(validationRulID);
		//$('#gridtableID1 > tbody > tr.'+dynIndex+' > td > #criteria1Desc').val(validationRulIDDesc);
	 }
	
	
	/* for criteria2 textBox Value */
	if(document.getElementById('txtCurrMag').value =="Second"){
		$('#gridtableID1 > tbody > tr.'+dynIndex+' > td > #criteria2').val(validationRulID);
		//$('#gridtableID1 > tbody > tr.'+dynIndex+' > td > #criteria2Desc').val(validationRulIDDesc)
	}
	/* for Criteria hidden Script */
  	if(document.getElementById('txtCurrMag').value =="First" || document.getElementById('txtCurrMag').value =="Second"){
		var hashScript =document.getElementById('txtColumnSeven').value;
	  $('#gridtableID1 > tbody > tr.'+dynIndex+' > td > #criteria1HiddenScript').val(hashScript);
   }
	paramMagClose();
}
function navPageMag(d) {
	var index = parseInt(document
			.getElementById("txtMagnifierInternalStatus").value);
	if (index == 0)
		index = index + 1;
	index += d;
	
	refreshDataProvider2(index, "Nsearch");
}
var ajx_req1;
var ajx_req3;
function refreshDataProvider2(start, search) {
	
	var testCheck=search;
	var strSeverityMag = "";
	var header1 = "ID";
	var header2 = "";
	var header3 = "Description";
	var numberOfCol = "2";
	var des = "Description";
	var useColumnVal = "";
	var trID = document.getElementById('trID').value;
	var txtColumnSix = document.getElementById('txtColumnSix').value;

	var queryString = '';
		queryString = queryString + '&header1=' + header1;
	if (stringHasValue(header2)) {
		queryString = queryString + '&header2=' + header2;
	}
	queryString = queryString + '&header3=' + header3;
	if (parseInt(numberOfCol) > 0) {
		queryString = queryString + '&numberOfCols=' + numberOfCol;
	}
	queryString = queryString + '&columnSix=MULTIPLE';
	if (des != '')
	queryString = queryString + '&description=' + des;
	
	
	var queryData =$('#txtMagnifierQuery').val();

	var query =$('#txtMagnifierQuery').val();
	queryString = queryString + '&txtMagArg=2';
	var curMag =document.getElementById('txtCurrMag').value;

	if(testCheck =="Nsearch"){
		var dataVal= document.getElementById('existingSearch').value;
		if(!stringHasValue(dataVal)){
			var  trIDHash=   $('#trIDHash').val();
			query = $('.resize > table > tbody > tr:eq('+trIDHash+') > td').attr('data-magqueryid');
		}else{
			query = query.substring(0, query.indexOf("ORDER BY"));
			if(!stringHasValue(query)){
				 query =$('#txtMagnifierQuery').val();
			}
			query ="SELECT ID, DESCRIPTION FROM ("+query+")T WHERE UPPER(ID) LIKE ___"+dataVal+"---! OR  UPPER(DESCRIPTION) LIKE ___"+dataVal+"---!";
		}
		queryString = queryString + '&curMag=' + curMag;
		queryString = queryString + '&txtMagnifierCurrentPage=' + start;
		queryString = queryString + '&txtMagnifierInternalStatus=' + start;
	}else if(testCheck =="search"){
		if(!stringHasValue(start)){
			var  trIDHash=   $('#trIDHash').val();
			query = $('.resize > table > tbody > tr:eq('+trIDHash+') > td').attr('data-magqueryid');
		}else{
			query = query.substring(0, query.indexOf("ORDER BY"));
			if(!stringHasValue(query)){
				 query =$('#txtMagnifierQuery').val();
			}
			query ="SELECT ID, DESCRIPTION FROM ("+query+")T WHERE UPPER(ID) LIKE ___"+start+"---! OR  UPPER(DESCRIPTION) LIKE ___"+start+"---!";
		}
		queryString = queryString + '&curMag=' + curMag;
	}else{
		queryString = queryString + '&curMag=' + curMag;
		queryString = queryString + '&txtMagnifierCurrentPage=' + start;
		queryString = queryString + '&txtMagnifierInternalStatus=' + start;
	}
	queryString = queryString + '&query=' + query;

	var mydata = $("form#mag_winpopup").serialize();

	if (ajx_req3) {
		ajx_req3.abort();
	}
	var data =$('.slidingDiv1 #Column:nth-child(3)').html();
	var dataVal= document.getElementById('existingSearch').value;

	ajx_req3 = $
			.ajax({
	        type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
				url : 'queryPopupVcMagnifier.html',
				data : queryString,
				beforeSend : function() {
					showProgressBar();
				},
				complete : function() {
					if(testCheck =="Nsearch"){
						$('#existingSearch').val(dataVal);
					}else if(testCheck =="search"){
						$('#existingSearch').val(start);
					}else{
						$('#existingSearch').val("");

					}
					document.getElementById('txtColumnSix').value=txtColumnSix;
					$('.slidingDiv1 #Column:nth-child(3)').html(data);
					$('#txtMagnifierQuery').val(queryData);
					hideProgressBar();
					document.getElementById('trID').value = trID;
					var w = $('#center').parent().width();
					var aw = (w - 845) / 2;
					if ($('#hTxtHashArrayCount').length)
						$('#lightcontentvalidreview').css('width', '40%');
					else
						$('#lightcontentvalidreview').css('width', '90%');

					$('#lightcontentvalidreview').css('max-width', '90%');

					$('#lightcontentvalidreview').css('margin', '0 auto');
					$('#lightcontentvalidreview').css('left', '');
					$('#lightcontentvalidreview').css('right', '');
					$('#lightcontentvalidreview').css('border',
							'3px solid #34549A');
					$('.slidingDiv1').css('width', '100%');

					var width = $('.slidingDiv1').width();
					var w1 = (width / 2) - 10;
					var w2 = 30;

					$('.slidingDiv1 #Column:nth-child(1)').css('width',
							(w1 - 10) + 'px');
					$('.slidingDiv1 #Column:nth-child(2)').css('width',
							w2 + 'px');
					$('.slidingDiv1 #Column:nth-child(3)').css('width',
							(w1 - 10) + 'px');

					$('.slidingDiv1 > #Column > .display1').dataTable({
						"scrollY" : "450px",
						"scrollCollapse" : true,
						"paging" : false,
						"searching" : false,
						"info" : false,
						"ordering" : false,
						"destroy" : false,
						"bAutoWidth" : false,
						"columns" : [ {
							width : "25%"
						}, {
							width : "75%"
						} ]
					});
					selectedTable = $(
							'.slidingDiv1 > #Column:last > .display1')
							.dataTable({
								"scrollY" : "450px",
								"scrollCollapse" : true,
								"paging" : false,
								"searching" : false,
								"info" : false,
								"ordering" : false,
								"destroy" : false,
								"bAutoWidth" : false,
								"columns" : [ {
									width : "25%"
								}, {
									width : "75%"
								} ]
							});

					
					if ($('.dataTables_scrollBody').length > 0) {
						$('.slidingDiv1 > #Column:nth-child(1) > #gridtableIDMag_wrapper .dataTables_scroll .dataTables_scrollBody')
						.css('height', "450px");
						$('.slidingDiv1 > #Column:nth-child(1) > #gridtableIDMag_wrapper .dataTables_scroll .dataTables_scrollBody')
							.css('ma-height', "450px");
						
						$('.slidingDiv1 > #Column:nth-child(3) > #gridtableIDMag_wrapper .dataTables_scroll .dataTables_scrollBody')
								.css('height', "450px");
						$('.slidingDiv1 > #Column:nth-child(3) > #gridtableIDMag_wrapper .dataTables_scroll .dataTables_scrollBody')
							.css('max-height', "450px");
						
						$('.slidingDiv1 > #Column:nth-child(1) > #gridtableID_wrapper .dataTables_scroll .dataTables_scrollBody')
							.css('height', "450px");
						$('.slidingDiv1 > #Column:nth-child(1) > #gridtableID_wrapper .dataTables_scroll .dataTables_scrollBody')
							.css('max-height', "450px");
						
						$('.slidingDiv1 > #Column:nth-child(3) > #gridtableID_wrapper .dataTables_scroll .dataTables_scrollBody')
							.css('height', "450px");
						$('.slidingDiv1 > #Column:nth-child(3) > #gridtableID_wrapper .dataTables_scroll .dataTables_scrollBody')
							.css('max-height', "450px");
					}
					$('tbody#test > tr').each(
							function(i) {
								$(this)
										.attr(
												'onClick',
												"fnRemoveSelect('remove"
														+ i + "')");
							});
					$("tbody#confirmtest > tr:odd").attr("class", "vcRow1");
					$("tbody#confirmtest > tr:even")
							.attr("class", "vcRow2");

					$(
							'.slidingDiv1 > #Column:last  .dataTables_scroll .dataTables_scrollBody')
							.css('background', 'transparent');

					$("tbody#test > tr:odd").attr("class", "vcRow1");
					$("tbody#test > tr:even").attr("class", "vcRow2");
					$('body')
							.append(
									'<div id="commonOverlay" style="z-index:22 !important;"></div>');

				},
				success : function(response, textStatus, xhr) {
					if (response != "" && response != "0") {
						var el = document.createElement('div');
						el.innerHTML = response;
						/* Based on action Severity Flag output response is placed inside the div */
						$('#lightcontentvalidreview').html(response);
					} else {
						/*if output response id failure or output response is empty */
						$('#lightcontentvalidreview')
								.html(
										'<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/></p>');
					}
				},
				error : function(xhr, textStatus, errorThrown){
					$('#confirmtest').html(
						'<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound" javaScriptEscape="true" /></p>');
				}
			});
}

</Script>
<FORM NAME="frm_magpopup" METHOD="POST" id="frm_magpopup">
	<input type="hidden" name="txtCurrMag" id="txtCurrMag" value="<%=currMagnifier%>"/>
	<input type="hidden" name="dynIndex" id="dynIndex" value=""/>
	<input type="hidden"  id="trIDHash" value="" />
	<input type="hidden" name="columnSix" id="txtColumnSix" value=<%=magnifierResultVb.getColumnSix()%> />
	<input type="hidden" name="columnSeven" id="txtColumnSeven" value='<%=magnifierResultVb.getColumnSeven()%>' />	
	<input type="hidden" name="currentPage" id="txtMagnifierCurrentPage" value="<%=magnifierResultVb.getCurrentPage()%>" /> 
	<input type="hidden" name="totalRows" value="<%=magnifierResultVb.getTotalRows()%>" /> 
	<input type="hidden" name="internalStatus" id="txtMagnifierInternalStatus" value="<%=magnifierResultVb.getInternalStatus()%>" /> 
	<input type="hidden" name="txtRecodCount" id="txtRecodCount" value="<%=intRecCount%>" /> 
	<input type="hidden" name="query" id="query" value="<%=magnifierResultVb.getQuery()%>" /> 
	<input type="hidden" name="header1" value="<%=magnifierResultVb.getHeader1()%>" /> 
	<input type="hidden" name="header2" value="<%=magnifierResultVb.getHeader2()%>" /> 
	<input type="hidden" name="header3" value="<%=magnifierResultVb.getHeader3()%>" /> 
	<input type="hidden" name="targetField1" id="targetField1" value="<%=magnifierResultVb.getTargetField1()%>" /> 
	<input type="hidden" name="targetField2" id="targetField2" value="<%=magnifierResultVb.getTargetField2()%>" /> 
	<input type="hidden" name="targetFieldDesc" id="targetFieldDesc" value="<%=magnifierResultVb.getTargetFieldDesc()%>" /> 
	<input type="hidden" name="numberOfCols" value="<%=magnifierResultVb.getNumberOfCols()%>" /> 
	<input type="hidden" name="makerName" value="<%=magnifierResultVb.getMakerName()%>" /> 
	<input type="hidden" name="coumnOneWidth" value="<%=magnifierResultVb.getCoumnOneWidth()%>" />
	<input type="hidden" name="coumnTowWidth" value="<%=magnifierResultVb.getCoumnTowWidth()%>" /> 
	<input type="hidden" name="coumnThreeWidth" value="<%=magnifierResultVb.getCoumnThreeWidth()%>" />
	<input	type="hidden" id="txtErrorMsg" value="<%=exceptionCode.getErrorMsg()%>" />
		<input type="hidden" name="" id="txtMagnifierQuery" value="" /> 
	
	
	<div class="wowwindow-controlbar">
		<div class="close" title="<message:message code="clickToClose"/>"  onClick="paramMagClose();" style="cursor: pointer; margin-top: 5px;"></div>
		<div class="wowwindow-title">Catalog Magnifier</div>
	</div>
	<div class="slidingDiv1" style="display: block;padding-top:0px !important;border:none !important;padding-bottom:0px !important;">
		<div id="Column" style="margin-right:10px !important;">
			<label style="margin-top:5px;margin-bottom:5px; margin-left: 2%;">Search : <input style="width:275px;margin-top:5px;margin-bottom:5px;" type="text" id="existingSearch" class=" x-form-text x-form-field" ></input>
			<img src="images/nav_screen_23.png" id="vcExistingMagnifier" class="magimg" style="display: inline-block;" onclick="fnVcExistingMagQuery()">
			</label>
			 <table class="display1" id="gridtableIDMag" style="border:1px solid #DFE8F6 !important;margin-left:0px !important;margin-right:10px !important;">
		   	    <colgroup>
				        <col width="70px">
				        <col width="300px">
				 </colgroup>
				 	<thead>
						<tr>
							<th class="ui-state-default" Style ="height:20px" nowrap><%=magnifierResultVb.getHeader1().replaceAll("_"," ")%></th>
							<th class="ui-state-default" Style ="height:20px" nowrap><%=magnifierResultVb.getHeader3().replaceAll("_"," ")%></th>
						</tr>
					</thead>
					<tbody id="confirmtest">
				    <%if (intRecCount > 1) {
				    	for (Ctr = 0; Ctr < arrListMain.size(); Ctr++){
						vObjMagTab = (MagnifierResultVb) arrListMain.get(Ctr);
					%>
					<%if(vObjMagTab.getColumnOne()!=""){ %> 
				     	<tr id='dynamic<%=Ctr%>' <%if(Ctr%2 ==0){%> class="vcRow2" <%}else{%> class="vcRow1"<%}%> data-name="" onClick="fnSelect('dynamic<%=Ctr%>');">
							<td id="t" style="color:#000;" class="balchk<%=Ctr%>"><%=vObjMagTab.getColumnOne()%></td>
							<td id="t"><a id="aID" style="cursor:default !important;" title="<%=vObjMagTab.getColumnThree()%>" href="#"><%=((vObjMagTab.getColumnThree().length()>80)?vObjMagTab.getColumnThree().substring(0, 80)+"..":vObjMagTab.getColumnThree())%></a>
						</tr>
					<%}%>		
				<%}%>
				    <%}else{%>
				   <tr style="height: 22px !important">
							<td width="130% !important" <%if (magnifierResultVb.getNumberOfCols() > 1) {%>
								colspan=2 <%} else {%> colspan=2<%}%> align=center
								style="color: red; text-align: center;"><message:message
									code="sorryNoRecordsFound" /></td>
						</tr>
				<%}%>
				</tbody>
			</table>
		


		<%
			if (intRecCount > 1) {
		%>
		<hr style="color: #2A3672;">
		<table border="0" width="100%" cellspacing=0
			style="font-family: Arial; font-weight: bold; font-size: 12px;">
			<tr class="row1">
				<td width="90%"
					style="padding-left: 10px; visibility: visible; color: #000;">
					<message:message code="displayingRecords" /> <%=displayMessage%>
				</td>
				<%
					if (index > 1) {
				%>
				<td 
				width="100" class="rgt"
					style="visibility: visible; cursor: pointer;"><img
					id="imgprevious" onclick="navPageMag(-1)" src="images/prev_on.gif"
					title="<message:message code="clickToMovePrevious" />"
					style="cursor: hand;"></td>
				<%
					} else {
				%>
				<td width="100" class="rgt" style="visibility: visible;"><img
					id="imgprevious" onclick="" src="images/prev_off.gif" title="">
				</td>
				<%
					}
						if ((index * pageSize) < totalRows) {
				%>
				<td width="100" class="left"
					style="visibility: visible; cursor: pointer;"><img
					id="imgprevious" onclick="navPageMag(1);" src="images/next_on.gif"
					title="<message:message code="clickToMoveNext" />"
					style="cursor: hand;"></td>
				<%
					} else {
				%>
				<td width="100" class="left" style="visibility: visible;"><img
					id="imgprevious" onclick="" src="images/next_off.gif" title="">
				</td>
				<%
					}
						if (intRecCount > intDisplaySize)
							intRecCount = intDisplaySize;
				%>
			</tr>
		</table>
		<%}%>
	
		
	
		</div> 
		<div id="Column" style="padding-right: 10px !important;padding-left: 5px !important;">
			<img src="images/col_right.png"  onClick="fnConfirmSelected()"  style="top: 45%;position: absolute;left: 48.3% !important;"/>
			<img src="images/col_left.png" onClick="fnDeleteSelected()" style="top: 60%;position: absolute;left: 48.3% !important"/>
		</div>
		<div id="Column">
			<label style="margin-top:5px;margin-bottom:5px; margin-left: 2%;">Search : <input style="width:275px;margin-top:5px;margin-bottom:5px;" type="text" id="selectedSearch" class=" x-form-text x-form-field" ></input></label>
			 <table class="display1" id="gridtableID" style="border:1px solid #DFE8F6 !important;margin-left:0px !important;margin-right:0px !important;">
		   	    <colgroup>
				        <col width="70px">
				        <col width="300px">
				 </colgroup>
				 	<thead>
						<tr>
							<th class="ui-state-default" Style ="height:20px" nowrap><%=magnifierResultVb.getHeader1().replaceAll("_"," ")%></th>
							<th class="ui-state-default" Style ="height:20px" nowrap><%=magnifierResultVb.getHeader3().replaceAll("_"," ")%></th>
						</tr>
					</thead>
					<tbody id="test">	
				</tbody>
			</table>
		</div>
		<table border="0" width="350" align="center" style="width:100%;background-color:#DFE8F6;">
			  <tr>
			    <td id="tdApproverec" width="70">
			      <div align="center" id="imgApproverec1" >
			      	<a href="#" style="width: 90px !important;" class="button large approve" title="<message:message code="confirm" />" onclick="fnValidationRuleIDOkay()"><message:message code="confirm" /></a>
			      </div>
			    </td>
			  </tr>
		</table>
</div>
</FORM>
<script>
if(document.getElementById('trID')){
	 dynIndex=document.getElementById('trID').value;
    $('#trIDHash').val(dynIndex);
 }
</script>