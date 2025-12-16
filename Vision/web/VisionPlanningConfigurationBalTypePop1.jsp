<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@include file="taglib_includes.jsp" %>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
 <%@page import="com.vision.util.Constants"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.wb.MenuWb"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@page import="com.vision.vb.VisionPlanningConfigurationVb"%>
<%@page import="com.vision.vb.PlanningLinesVb"%>
<%@page import="com.vision.vb.PlanningOucVb"%>
<%@page import="com.vision.vb.PlanningTabsVb"%>
<%@page import="com.vision.vb.BudgetForecastVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<%	/* JSP Variables Initialisation */
	int intRecCount        = 0; 
	String actionType = "Clear";
  	int Ctr =0;
  	int vpRecordCount = 0;
	String pageData=""; 
  	HttpSession httpses = request.getSession();
  	ArrayList<PlanningTabsVb> planningTabsAC = null;
	String strVerifierName    = "";
	ExceptionCode exceptionCode = null;
	VisionPlanningConfigurationVb visionPlanningConfigurationVb = null;
	NumSubTabVb vObjNumTab   = null;
	AlphaSubTabVb vObjAlphaTab = null;
	PlanningTabsVb planningTabsVb = null;
	int selectedTemplate = 0;
	PlanningLinesVb selectPlanningLineVb = null;
	PlanningOucVb tmpPlanningOucVb = null;
	PlanningTabsVb planningTabTempVb = null;
	BudgetForecastVb tempBFVb = null;
	ArrayList budgetForecastAC = null;
	ArrayList<NumSubTabVb> templateArrayC = null;
	ArrayList statusAC = null;
	ArrayList recordAC = null;
	ArrayList<NumSubTabVb> balTypeArrayC = null;
	ArrayList<AlphaSubTabVb> balType = null;
	ArrayList oucTypeArrayC = null;
	ArrayList mrlAttrLevelArrayC = null;
	int intBalPopRecCount =0;
	int intPopDisplaySize= 11;
	int queryPopupLength = -1;
	if(session.getAttribute("QueryPopupResult")!=null){
		String listResult =(String) session.getAttribute("QueryPopupResult");
		queryPopupLength = Integer.parseInt(listResult);
	}
	if (request.getAttribute("PlanningTabRequest") != null){
		planningTabsVb = (PlanningTabsVb) request.getAttribute("PlanningTabRequest");
		selectedTemplate = planningTabsVb.getTemplate(); 
	}	
	if(httpses.getAttribute("pageLoadValues") != null ){
		List list = (ArrayList)httpses.getAttribute("pageLoadValues");
		if (list != null && list.size()>0){
	     	balTypeArrayC = (ArrayList) list.get(7);
	     	balType = (ArrayList) list.get(14);
			intBalPopRecCount = balTypeArrayC.size();
			pageData = (String) list.get(15);
		}
	}
	StringTokenizer tokSequenceOucType = new StringTokenizer(planningTabsVb.getOucType(), ",");
	int currentTokenIdx1 = 1;
	while (tokSequenceOucType.hasMoreTokens()){
		String strToken = tokSequenceOucType.nextToken();
		for(NumSubTabVb numSubTabVb :balTypeArrayC){
			if(numSubTabVb.getNumSubTab() == Integer.parseInt(strToken)) numSubTabVb.setChecked(true);
		}
		currentTokenIdx1++;
	}	
%>	
<script>		
var count2 = $(".slidingDivreviewpopup > #gridtableID > #oucType > tr > td#ch > input[type='checkbox']:checked").length;	
var balPopRecCount=<%=intBalPopRecCount%>;
</script>

<div class="wowwindow-controlbar">
	<div onclick="lightclosereviewbalpopup(count2);" title="<message:message code="clickToClose"/>" style="cursor:pointer;background-position:0px 0px !important;margin-top:5px;" class="x-tool x-tool-toggle x-tool-collapse-west"></div>
		<span class="wowwindow-title"><message:message code="balanceTypes" /></span>
	</div>
	<input type="hidden" name="popballevel" id="popballevel" value=""/>
  <div class="slidingDivreviewpopup" style="display: block;width :375px;border-color: #34549A;border-width: 3px;border-bottom-width: 3px;padding-bottom: 0px !important;">
		 <table class="display1" id="gridtableID" style="width:95%;table-layout: fixed; overflow: hidden;">
			 <colgroup>
		        <col width="6px">
		        <col width="30px">
		        <col width="45px">
	   		 </colgroup>
            <thead>
                <tr>
				<th class="ui-state-default" nowrap></th>
				<th class="ui-state-default" nowrap><message:message code="balanceTypes" /></th>
				<th class="ui-state-default" nowrap><message:message code="description" /></th>
			  </tr>
            </thead>
	        <tbody  id="balTypes">
					<% 
					for (Ctr = 0; Ctr < balTypeArrayC.size(); Ctr++){
						vObjNumTab = (NumSubTabVb) balTypeArrayC.get(Ctr);
					%>
			      	<tr id='<%=Ctr %>k' <%if(Ctr%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>>
						<td align="center" id="ch">
							<input onClick="fnEachselectallPop('<%=Ctr %>k')" class="checkbox" type="checkbox" name="balTypechk<%=Ctr%>" id="balTypechk<%=Ctr%>">
						</td>
						<td id="t"><%=vObjNumTab.getNumSubTab()%></td>
						<td id="t"><%=vObjNumTab.getDescription().trim()%></td>
					</tr>
					<%}%>
<%if("1".equalsIgnoreCase(pageData)){
		for (Ctr = 0; Ctr < balType.size(); Ctr++){
			vObjAlphaTab = (AlphaSubTabVb) balType.get(Ctr);
	%>
		<tr id='<%=Ctr %>n' <%if(Ctr%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>>
		<td align="center" id="ch">
			<input onClick="fnEachselectallPop('<%=Ctr %>n')" class="checkbox" type="checkbox" name="balTypechk<%=Ctr%>" id="balTypechk<%=Ctr%>">
		</td>
		<td id="t"><%=vObjAlphaTab.getAlphaSubTab()%></td>
		<td id="t"><%=vObjAlphaTab.getDescription().trim()%></td>
	</tr>
	<%} %>
<%} %>
<%if(intBalPopRecCount<intPopDisplaySize){
	if("1".equalsIgnoreCase(pageData)){
		intPopDisplaySize = 8;
	}
 for(Ctr = intBalPopRecCount; Ctr<=intPopDisplaySize; Ctr++){
 %>
 	<%if("1".equalsIgnoreCase(pageData)){ %>
 	<tr <%if(Ctr%2 ==0){%> class="row1" <%}else{%> class="row2"<%}%> id='bal<%=Ctr %>n'>
    <%}
    else{ %>
    <tr <%if(Ctr%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%> id='bal<%=Ctr %>n'>
    <%} %>
    <td id="t">&nbsp;</td>
    <td id="t">&nbsp;</td>
    <td id="t">&nbsp;</td>
  </tr>
  <%
  }
}%>
	</tbody>
</table>

<table id="btnOnlyClose" border="0" align="center" width="100%">
  <tr>
    <td >
       <a href="#" style="width: 35px !important;" class="button approve" title="<message:message code="ok" />" onclick="fnBalClose(count2)"><message:message code="ok" /></a>
    </td>
  </tr>
</table>
	</div>
	
<script>

function fnEachselectallPop(highid){
	var level=document.getElementById('popballevel').value;
	if( (stringHasValue(document.getElementById('txtTemplate'+level+'').value)) && (document.getElementById('txtTemplate'+level+'').value=="1")){
		
	}else{	
		 $("table.display1 > tbody > tr").removeAttr('style');
		 $("table.display1 > tbody > tr td a").css('color','#000');
	
		 $('table.display1 > tbody > tr td#ch input[type="checkbox"]').each(function() {
			$(this).prop('checked',false);
		 });
		 $('table.display1 > tbody > tr').each(function() {
				$(this).removeAttr('background-color');
		 });
		 $('table.display1 > tbody > tr > td').each(function() {
				$(this).removeAttr('style');
		 });
		 $("table.display1 > tbody > tr#"+highid+" > td#ch input[type='checkbox']").prop('checked',true);
			
	}
	var balVal="";
	 
	for(var intidx= 0; intidx<balPopRecCount; intidx++ ){
		if(document.getElementById("balTypechk"+intidx).checked){
			balVal=balVal+$('.slidingDivreviewpopup > #gridtableID > #balTypes > tr#'+intidx+'k > td:eq(1)').text()+",";
		}
	}
	if($('table.display1 > tbody > tr#0n > td#ch > input[type="checkbox"]').prop('checked')==true){
		balVal=balVal+"NA-I"+",";
		//$("table.display1 > tbody#balTypes > tr#On").css('background-color','#4D6096');
	}else{
		$("table.display1 > tbody#balTypes > tr#On").removeAttr('style');
	}
	if($('table.display1 > tbody > tr#1n > td#ch > input[type="checkbox"]').prop('checked')==true){
		balVal=balVal+"NA-P"+",";
		//$("table.display1 > tbody#balTypes > tr#1n").css('background-color','#4D6096');
	}else{
		$("table.display1 > tbody#balTypes > tr#1n").removeAttr('style');
	}
	if($('table.display1 > tbody > tr#2n > td#ch > input[type="checkbox"]').prop('checked')==true){
		balVal=balVal+"NA-S"+",";
		//$("table.display1 > tbody#balTypes > tr#2n").css('background-color','#4D6096');
	}else{
		$("table.display1 > tbody#balTypes > tr#2n").removeAttr('style');
	}
	balVal=balVal.substring(0,balVal.length-1);

	var isIntRateSelected=$('table.display1 > tbody > tr#0n > td#ch > input[type="checkbox"]').prop('checked');
	var isPoolRateSelected=$('table.display1 > tbody > tr#1n > td#ch > input[type="checkbox"]').prop('checked');
	var isSpreadSelected=$('table.display1 > tbody > tr#2n > td#ch > input[type="checkbox"]').prop('checked');
	var isPoolSelected=true;
	if(balVal.indexOf(4)=="-1"){
		isPoolSelected=false;
	}
	if($("table.display1 > tbody#balTypes > tr#"+highid+" > td#ch > input[type='checkbox']").prop('checked')==false){
		$("table.display1 > tbody#balTypes > tr#"+highid+"").removeAttr('style');
	}else{
		//$("table.display1 > tbody#balTypes > tr#"+highid+"").css('background-color','#4D6096');
	}
}

function lightclosereviewbalpopup(level){
	var count = $(".slidingDivreviewpopup > #gridtableID > #balTypes > tr > td#ch > input[type='checkbox']:checked").length;
	document.getElementById('lightcontentreviewpopup').style.display='none';
	document.getElementById('fadecontentreviewpopup').style.display='none';
	if(stringHasValue(document.getElementById('htxtSelectedBalTypes'+level+'').value)){
		$('#txtBalTypes'+level+'').prop('checked',true);
	}else{
		$('#txtBalTypes'+level+'').prop('checked',false);
	}
	$('#commonOverlay').remove();
}

function isInterestRateSelect(level){
	var isAvgselect = true;
	var isPnlselect = true;

	var level=document.getElementById('popballevel').value;
	var balVal=document.getElementById('htxtSelectedBalTypes'+level+'').value;

	if(balVal.indexOf(2)=="-1"){
		isAvgselect=false;
	}
	if(balVal.indexOf(3)=="-1"){
		isPnlselect=false;
	}
	 if(isPnlselect && isAvgselect)return true;
		return false;
}

function isPoolRateSelect(level){
	var isAvgselect = true;
	var isPoolselect = true;
	var balVal=document.getElementById('htxtSelectedBalTypes'+level+'').value;
	if(balVal.indexOf(2)=="-1"){
		isAvgselect=false;
	}
	if(balVal.indexOf(4)=="-1"){
		isPoolselect=false;
	}
	if(isPoolselect && isAvgselect)return true;
	return false;
}

function isSpreadSelect(level){
	var isAvgselect = true;
	var isPnlselect = true;
	var isPoolselect = true;
	var balVal=document.getElementById('htxtSelectedBalTypes'+level+'').value;
	if(balVal.indexOf(2)=="-1"){
		isAvgselect=false;
	}
	if(balVal.indexOf(3)=="-1"){
		isPnlselect=false;
	}
	if(balVal.indexOf(4)=="-1"){
		isPoolselect=false;
	}

	if(isPoolselect && isAvgselect && isPnlselect)return true;
	return false;
}

function fnBalClose(level){
	var balVal="";
	for(var intidx= 0; intidx<balPopRecCount; intidx++ ){
		if(document.getElementById("balTypechk"+intidx).checked){
			balVal=balVal+$('.slidingDivreviewpopup > #gridtableID > #balTypes > tr#'+intidx+'k > td:eq(1)').text()+",";
		}
	}
	if($('table.display1 > tbody > tr#0n > td#ch > input[type="checkbox"]').prop('checked')==true){
		balVal=balVal+"NA-I"+",";
		document.getElementById('htxtIntRateFlag'+level+'').value="Y";
	}else{
		document.getElementById('htxtIntRateFlag'+level+'').value="N";
	}
	if($('table.display1 > tbody > tr#1n > td#ch > input[type="checkbox"]').prop('checked')==true){
		balVal=balVal+"NA-P"+",";
		document.getElementById('htxtPoolRateFlag'+level+'').value="Y";
	}else{
		document.getElementById('htxtPoolRateFlag'+level+'').value="N";
	}
	if($('table.display1 > tbody > tr#2n > td#ch > input[type="checkbox"]').prop('checked')==true){
		balVal=balVal+"NA-S"+",";
		document.getElementById('htxtSpreadFlag'+level+'').value="Y";
	}else{
		document.getElementById('htxtSpreadFlag'+level+'').value="N";
	}

	balVal=balVal.substring(0,balVal.length-1);
	
	var count = $(".slidingDivreviewpopup > #gridtableID > #balTypes > tr > td#ch > input[type='checkbox']:checked").length;
	if( (stringHasValue(document.getElementById('txtTemplate'+level+'').value)) && (document.getElementById('txtTemplate'+level+'').value=="1") && count<2){
		showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertTwoBalanceType' javaScriptEscape='true' />", 'error', '');
		return false;
	}
	
	document.getElementById('htxtSelectedBalTypes'+level+'').value=balVal;
		document.getElementById('htxtBalTypes'+level+'').value=balVal;
	
	if(stringHasValue(document.getElementById('htxtSelectedBalTypes'+level+'').value)){
	
		$('#txtBalTypes'+level+'').prop('checked',true);
	}
	

	if( (stringHasValue(document.getElementById('txtTemplate'+level+'').value)) && (document.getElementById('txtTemplate'+level+'').value!="1") && count<1){
		showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertPleaseselectatleastonebalanceTypes' javaScriptEscape='true' />", 'error', '');
		return false;
	}
	

	var isIntRateSelected=$('table.display1 > tbody > tr#0n > td#ch > input[type="checkbox"]').prop('checked');
	var isPoolRateSelected=$('table.display1 > tbody > tr#1n > td#ch > input[type="checkbox"]').prop('checked');
	var isSpreadSelected=$('table.display1 > tbody > tr#2n > td#ch > input[type="checkbox"]').prop('checked');
	var isPoolSelected=true;

	if(balVal.indexOf(4)=="-1"){
		isPoolSelected=false;
	}
	if(document.getElementById('txtTemplate'+level+'').value=="1" && isIntRateSelected && !isInterestRateSelect(level)){
	     showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertPleaseselectProfit&LossandAveragebaltypeswhenInterestectRatehasbeenselected' javaScriptEscape='true' />", "error", '');
			return false;
	}
	
	if(document.getElementById('txtTemplate'+level+'').value=="1" && isPoolSelected && !isPoolRateSelected){
	    showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertPleaseselectPoolRateandAveragebaltypeswhenPoolhasbeenselected' javaScriptEscape='true' />", "error", '');
			return false;
							
	}
	if(document.getElementById('txtTemplate'+level+'').value=="1" && isPoolRateSelected && !isPoolRateSelect(level)){
	      showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertPleaseselectPoolandAveragebaltypeswhenPoolRatehasbeenselected' javaScriptEscape='true' />", "error", '');
			return false;
		
	}
	if(document.getElementById('txtTemplate'+level+'').value=="1" && isSpreadSelected && !isSpreadSelect(level)){
	    showAlert("<message:message code='error' javaScriptEscape='true' />", "<message:message code='alertPleaseselectProfit&Loss,PoolandAveragebaltypeswhenSpreadhasbeenselected' javaScriptEscape='true' />", "error", '');
			return false;
	}
	document.getElementById('lightcontentreviewpopup').style.display='none';
	document.getElementById('fadecontentreviewpopup').style.display='none'; 
	$('#commonOverlay').remove();
}
</script>