<%@page import="com.vision.vb.AllocationVariableKeysVb"%>
<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%	/* JSP Variables Initialisation */
	AllocationVariableKeysVb voBLinesVb = null;
	AllocationVariableKeysVb vObjLinePend = null;
%>
<script>
window.history.forward(-1);
var validateChilds=false;
function fnChangedRecordVarLine(intRecordno){
	document.getElementById("chkVarLine"+intRecordno).checked = true;
}
function fnSlectAllVarLine(chkAllLine){
	var intCount = document.frmAllocationVariableKeys.htxtAllocationVarLines.value;
	if(document.getElementById("chkAllVarLines").checked == true){
	 	for (intidx=0 ; intidx < intCount ; intidx++){
	 		document.getElementById("chkVarLine"+intidx).checked = true;
	 		}
 	}else{
	 	for (intidx=0 ; intidx < intCount ; intidx++){
	 		document.getElementById("chkVarLine"+intidx).checked = false;
	 		}
 	}	
 }
function createControlsVarLine(intVal){
    for(intIndex = 0; intIndex < intVal; intIndex++){
        if(intIndex==0){
        	addControlsVarLine(intIndex,false,true);
        }else{
        	 var cls="row2";
             if(intIndex%2 ==0){
                 cls="row1";
             }
			$('#gridTableVarLine > tbody').append('<tr id="'+intIndex+'" class="'+cls+'"><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td></tr>');
        }
    }
}
function addControlsVarLine(intIndex,aEnable,enableAddRow){
	var strInnerHtml = "";
    var tableObj = document.getElementById("gridTableVarLine");
	var e1 = document.createElement('tr');
    var td1 = document.createElement('td');
    var td2 = document.createElement('td');
    var td3 = document.createElement('td');
    var td4 = document.createElement('td');
    var td5 = document.createElement('td');
    var td6 = document.createElement('td');
    var td7 = document.createElement('td');
    var td8 = document.createElement('td');
    var td9 = document.createElement('td');
    var td10 = document.createElement('td');
    var td11 = document.createElement('td');
    var td12 = document.createElement('td');
    if(intIndex % 2==0)
		e1.className  = 'row1';
    else
    	e1.className  = 'row2';    
   	 td1.align = 'center';
   	 td2.align = 'left';
   	 td3.align = 'left';
   	 td4.align = 'left';
   	 td5.align = 'left';
   	 td6.align = 'left';
   	 td7.align = 'left';
   	 td8.align = 'left';
   	 td9.align = 'center';
   	 td10.align = 'center';
   	 td11.align = 'center';
   	 td12.align = 'center';
    //checkbox.
    td1.innerHTML= " <input class=checkbox type=checkbox name='chkVarLine" + intIndex + "' id='chkVarLine" + intIndex + "'>";   
    //Line Sequence
    strInnerHtml = " <input class=' x-form-text x-form-field' type=text name='txtVarLineSequence" + intIndex + "' id='txtVarLineSequence" + intIndex + "' onKeyPress='return blockNonNumbers(this, event, false, false)' style='color:#000 !important;text-align: right;width:93%' maxlength=6 size=11  onBlur='fnChangedRecordVarLine("+ intIndex +");' >";
    strInnerHtml = strInnerHtml + '<input type="hidden" name="htxtnewflagLine'+ intIndex + '" value="true">';
    td2.innerHTML= strInnerHtml;
    //Attribtue Level
    strInnerHtml = "<select class='chosen-select' style='width:100%' name='lstVarMrlAttributeLevel" + intIndex + "' id='lstVarMrlAttributeLevel" + intIndex + "'  onChange=fnChangedRecordVarLine("+ intIndex +"); size=1 >";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code='select' javaScriptEscape='true'/></option>";
    <% for (AlphaSubTabVb alphaSubTabVb : mrlAttributeLevelAC){%>
		strInnerHtml = strInnerHtml + "<option value = '<%=alphaSubTabVb.getAlphaSubTab()%>' ><%=alphaSubTabVb.getDescription()%></option>";
	<%}%>
	strInnerHtml = strInnerHtml + " </select>";
    td3.innerHTML= strInnerHtml;

    strInnerHtml = " <input class=' x-form-text x-form-field' type=text name='txtVarMrlAttribute" + intIndex + "' id='txtVarMrlAttribute" + intIndex + "' onkeyup='return fnEnterAlphaNumber(event, this);' onkeypress='return fnEnterAlphaNumber(event, this);' style='text-transform: uppercase;width:76%'  maxlength=10 size=17  onBlur='fnEnterAlphaNumber(event, this);fnChangedRecordVarLine("+ intIndex +");' >";
    strInnerHtml = strInnerHtml+"&nbsp;<img src='images/nav_screen_23.png' class='magimg' id='magnifUser"+intIndex+"' onClick='fnShowPopupVarMrlAttribute(" + intIndex + ")' width='17' height='16' style='cursor:hand;' >"; 
    td4.innerHTML = strInnerHtml;    

    strInnerHtml = " <select class='chosen-select' style='width:100%' name='lstVarOperand"+ intIndex + "'  id='lstVarOperand"+ intIndex + "' onChange=\"fnChangedRecordVarLine('"+ intIndex +"',this);\" size=1>";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code='select' javaScriptEscape='true'/></option>";
    strInnerHtml = strInnerHtml + " <option value='+'>+</option>";
    strInnerHtml = strInnerHtml + " <option value='-'>-</option>";
	strInnerHtml = strInnerHtml + " </select>";
	td5.innerHTML = strInnerHtml;

    strInnerHtml = "<select class='chosen-select' style='width:100%' name='lstVarBalType"+ intIndex + "'  id='lstVarBalType"+ intIndex + "' onChange=\"fnChangedRecordVarLine('"+ intIndex +"',this);\" size=1>";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code='select' javaScriptEscape='true'/></option>";
    <% for (NumSubTabVb frNumTab : varKeysBalTypeAC){%>
   		strInnerHtml = strInnerHtml + "<option value = '<%=frNumTab.getNumSubTab()%>' ><%=frNumTab.getDescription()%></option>";
	<%}%>    
	strInnerHtml = strInnerHtml + " </select>";
	td6.innerHTML = strInnerHtml;

    strInnerHtml = "<select class='chosen-select' style='width:100%' name='lstAllocationVarLineStatus"+ intIndex + "'  id='lstAllocationVarLineStatus"+ intIndex + "' onChange=\"fnChangedRecordVarLine('"+ intIndex +"',this);\" size=1>";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code='select' javaScriptEscape='true'/></option>";
    <% for (NumSubTabVb frNumTab : statusAC){%>
   		strInnerHtml = strInnerHtml + "<option value = '<%=frNumTab.getNumSubTab()%>' ><%=frNumTab.getDescription()%></option>";
	<%}%>
	strInnerHtml = strInnerHtml + " </select>";
	strInnerHtml = strInnerHtml + " <input type='hidden' name='htxtVarLineDatabasestatus" + intIndex + "' id='htxtVarLineDatabasestatus" + intIndex + "' value='0' >";
	strInnerHtml = strInnerHtml + '<input type="hidden" name="htxtVarLineNewflag' + intIndex + '" id="htxtVarLineNewflag' + intIndex + '" value="true">';
    td7.innerHTML= strInnerHtml;
     //Record Indicator 
    strInnerHtml = "<select class='chosen-select' style='width:100%' name='lstVarLineRecordIndicator"+ intIndex + "' id='lstVarLineRecordIndicator"+ intIndex + "' onChange=\"fnChangedRecordVarLine('"+ intIndex +"',this);\" size=1>";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code='select' javaScriptEscape='true'/></option>";
     <% for (NumSubTabVb frNumTab : recordIAC){%>
	   	strInnerHtml = strInnerHtml + "<option value = '<%=frNumTab.getNumSubTab()%>' ><%=frNumTab.getDescription()%></option>";
  	<%}%>
    strInnerHtml = strInnerHtml + " </select>";
 	strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtLineRecordflag" + intIndex + "' id = 'htxtLineRecordflag" + intIndex + "'> ";
   	strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtLineStatus" + intIndex + "' id = 'htxtLineStatus" + intIndex + "' value=-1> ";
   	strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtVarLineMaker" + intIndex + "' id = 'htxtVarLineMaker" + intIndex + "'> ";
   	strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtVarLineVerifier" + intIndex + "' id = 'htxtVarLineVerifier" + intIndex + "'> ";    
   	strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtVarLineDateCreated" + intIndex + "' id = 'htxtVarLineDateCreated" + intIndex + "'> ";
   	strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtVarLineDateLastModified" + intIndex + "' id = 'htxtVarLineDateLastModified" + intIndex + "'> ";
	td8.innerHTML= strInnerHtml;
    //Maker
    td9.innerHTML=  "<label type=text style='text-align:center;width: 80px;color:#000;' name='txtVarLineMaker" + intIndex + "' id='txtVarLineMaker" + intIndex + "'/>";
    //Verifier
    td10.innerHTML= "<label type=text style='text-align:center;width: 80px;color:#000;' name='txtVarLineVerifier" + intIndex + "' id='txtVarLineVerifier" + intIndex + "' />";
   	if(aEnable == true || aEnable == "true")
    	td11.innerHTML= "<a href='#' class=' x-form-text x-form-field' style='cursor:hand;color:#4D6096;' onclick='javascript:fnViewApprovedVarLine("+intIndex+");' > <message:message code='view' /> </a>";
   	else
    	td11.innerHTML= "<a style='color: gray;'> <message:message code='view' /> </a>";
    e1.appendChild(td1);
	e1.appendChild(td2);
	e1.appendChild(td3);
	e1.appendChild(td4);
	e1.appendChild(td5);
	e1.appendChild(td6);
	e1.appendChild(td7);
	e1.appendChild(td8);
	e1.appendChild(td9);
	e1.appendChild(td10);
	e1.appendChild(td11);
	if(intIndex==0){
		tableObj.getElementsByTagName('tbody')[0].appendChild(e1);
	}else{
		if($('#gridTableVarLine > tbody > tr#'+intIndex+'').length > 0){
			$('#gridTableVarLine > tbody > tr#'+intIndex+'').html(td1);
			$('#gridTableVarLine > tbody > tr#'+intIndex+'').append(td2);
			$('#gridTableVarLine > tbody > tr#'+intIndex+'').append(td3);
			$('#gridTableVarLine > tbody > tr#'+intIndex+'').append(td4);
			$('#gridTableVarLine > tbody > tr#'+intIndex+'').append(td5);
			$('#gridTableVarLine > tbody > tr#'+intIndex+'').append(td6);
			$('#gridTableVarLine > tbody > tr#'+intIndex+'').append(td7);
			$('#gridTableVarLine > tbody > tr#'+intIndex+'').append(td8);
			$('#gridTableVarLine > tbody > tr#'+intIndex+'').append(td9);
			$('#gridTableVarLine > tbody > tr#'+intIndex+'').append(td10);
			$('#gridTableVarLine > tbody > tr#'+intIndex+'').append(td11);
		}else{
			tableObj.getElementsByTagName('tbody')[0].appendChild(e1);
		}
	}
 }
function fnExtraRecAdderVarLines(Obj){
    elename = '';
	var intidx = 0
	var check = 0;
	var intCount = document.frmAllocationVariableKeys.htxtAllocationVarLines.value;
	for (intidx=intCount-1 ; intidx < intCount ; intidx++){
		check = 0;
		if(!fnDoValidateVarLine(intidx)){return false;};
	}
	intidx = intidx + 1;
    addControlsVarLine(intidx-1,false,true);
	document.frmAllocationVariableKeys.htxtAllocationVarLines.value = intidx ;
	elename = "htxtLineRecordflag" + (intidx-1);
	document.getElementById(elename).value = '0';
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
		buildScheduleDetailsDataT.fnAdjustColumnSizing(false);
		var t = setTimeout(function () { buildScheduleDetailsDataT.fnAdjustColumnSizing(false);}, 100);
}
function fnDoValidateVarLine(intidx){
	varKeyTabs.setActiveTab(3);
	if(!stringHasValue(document.getElementById('txtVarLineSequence'+ intidx).value)){
		showAlert("<message:message code='sequence' javaScriptEscape='true' />", "<message:message code='alertMRLSequence' javaScriptEscape='true' />", 'error', 'txtVarLineSequence'+ intidx);		
		return false;
	}
	if(document.getElementById('lstVarMrlAttributeLevel'+ intidx).value == '-1'){
		showAlert("<message:message code='mrlAttributeLevel' javaScriptEscape='true' />", "<message:message code='alertMrlAttributeLevel' javaScriptEscape='true' />", 'error', 'lstVarMrlAttributeLevel'+ intidx);		
		return false;
	}
	if(!stringHasValue(document.getElementById('txtVarMrlAttribute'+ intidx).value)){
		showAlert("<message:message code='mrlAttribute' javaScriptEscape='true' />", "<message:message code='alertPleaseMRLAttribute' javaScriptEscape='true' />", 'error', 'txtVarMrlAttribute'+ intidx);		
		return false;
	}
	if(document.getElementById('lstVarOperand'+ intidx).value == '-1'){
		showAlert("<message:message code='operand' javaScriptEscape='true' />", "<message:message code='alertOperand' javaScriptEscape='true' />", 'error', 'lstVarOperand'+ intidx);		
		return false;
	}
	if(document.getElementById('lstVarBalType'+ intidx).value == '-1'){
		showAlert("<message:message code='balType' javaScriptEscape='true' />", "<message:message code='alertBalType' javaScriptEscape='true' />", 'error', 'lstVarBalType'+ intidx);		
		return false;
	}	
    if(document.getElementById('lstAllocationVarLineStatus'+ intidx).value == -1){
    	document.getElementById('lstAllocationVarLineStatus'+ intidx).value = 0;
    }
	return true;
}
function changeAddImageVarLine(index){
	/* var Obj =  document.getElementById('imgAddCtrlVarLine'+index);
	if(Obj.style) { Obj.style.cursor = "";}
	Obj.src='images/minus.gif';
	Obj.disabled=true; */
}
function fnShowPopupVarMrlAttribute(indx){
	var lineLevel = document.getElementById("lstVarMrlAttributeLevel"+indx);
	if(lineLevel.value == "-1"){
		showAlert("<message:message code='mrlAttributeLevel' javaScriptEscape='true' />", "<message:message code='alertMrlAttributeLevel' javaScriptEscape='true' />", 'error', 'lstVarMrlAttributeLevel'+indx);
		return;
	}
	$('#lightcontentreview').css('z-index','1010');
	$('#lightcontentreview').css('left','30%');
	$('#lightcontentreview').css('top','10%');
	if(lineLevel.value != "0")
		pop1 = fnMrlAttribute("txtVarMrlAttribute"+indx, '',lineLevel.value,'<message:message code="mrlAttribute"/>');
	else
		pop1 = fnMrl("txtVarMrlAttribute"+indx, '','<message:message code="mrlAttribute"/>', 0);
}
function navPageLine(d){
	var index = parseInt(document.getElementById("txtVarLineInternalStatus").value);
	if(index == 0)
		index = index + 1;
	index +=d;
	refreshDataProviderVarLine(index);	
}
function refreshDataProviderVarLine(start){
	disableKeyFieldsVarKeys(false);
    if(ajx_req1){
	  	ajx_req1.abort();
   	}
	document.getElementById("txtVarLineCurrentPage").value = start;
	document.getElementById("txtVarLineInternalStatus").value = start;
    var queryString = $("form#frmAllocationVariableKeys").serialize();
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'allocationVarLinessPgnQuery.html?',
		 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		 	 data: queryString,
		 	 beforeSend: function (){
   		        showProgressBar();
	 	 	 },complete: function (){
		        hideProgressBar();
		        document.getElementById('lightcontentSelection').style.display='block';
		        document.getElementById('fadecontentSelection').style.display='block';
	 	 	 },success: function(output) {
			 	 if(output!=""){
				 	$('#lightcontentSelection').html(output);
				 	 activeGrid(4);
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
			      }else{
			 		$('#lightcontentSelection').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound" javaScriptEscape="true" /></p>');
			      }
	 			}
		  });
}
</script>
<table class="display" id="gridTableVarLine" style="width: 100%; !important;">
	<thead>
	<tr>
		<th style="width:3%" class="ui-state-default" nowrap><input class=checkbox type="checkbox" name="chkAllVarLines" id="chkAllVarLines" onClick="javascript:fnSlectAllVarLine('chkAllVarLines')"/></th>
		<th style="width:8%" class="ui-state-default" nowrap><message:message code="sequence"/>&nbsp;<font color="#FF0000">*</font></th>
        <th style="width:15%" class="ui-state-default" nowrap><message:message code="attributeLevel" /></th>
        <th style="width:12%" class="ui-state-default" nowrap><message:message code="mrlAttribute" /></th>
        <th style="width:10%" class="ui-state-default" nowrap><message:message code="operand" /></th>
        <th style="width:12%" class="ui-state-default" nowrap><message:message code="balType" /></th>
        <th style="width:8%" class="ui-state-default" nowrap><message:message code="status" /></th>
        <th style="width:12%" class="ui-state-default" nowrap><message:message code="recordIndicator" /></th>
        <th style="width:6%" class="ui-state-default" nowrap><message:message code="maker" /></th>
        <th style="width:6%" class="ui-state-default" nowrap><message:message code="verifier" /></th>
        <th style="width:8%"class="ui-state-default" nowrap><message:message code="review" /></th>
     </tr>
	</thead>
	<tbody></tbody>
</table>
<script type="text/javascript" >
<%if (actionType.equalsIgnoreCase("Clear") == false && allocationVarMrl.size() > 0 ){%>
	document.frmAllocationVariableKeys.htxtAllocationVarLines.value = <%=allocationVarMrl.size()%>
	<%int intidx = 0;
	for(AllocationVariableKeysVb allocationLinesTempVb : allocationVarMrl){
		if(intidx >0){ %> 
<%-- 			changeAddImageVarLine('<%=intidx-1%>'); 
 --%>		<%}%>
		<%if(allocationLinesTempVb.getRecordIndicator() == 1){
			if("S".equalsIgnoreCase(strSeverity) && !"QueryResults".equalsIgnoreCase(actionType)){%>
				addControlsVarLine(<%=intidx%>,false,false);
			<%}else{%>
				addControlsVarLine(<%=intidx%>,true,true);
			<%}%>
		<%}else{%>
			addControlsVarLine(<%=intidx%>,false,true);
		<%}
		  if(allocationLinesTempVb.isChecked()){ %>
        	document.getElementById("chkVarLine" + <%=intidx%>).checked = true;
         <%}%>
			document.getElementById("txtVarLineSequence"+<%=intidx%>).value = "<%=allocationLinesTempVb.getVkSequence() %>";			
			document.getElementById("lstVarMrlAttributeLevel"+<%=intidx%>).value = "<%=allocationLinesTempVb.getMrlAttributeLevel()%>";
			document.getElementById("txtVarMrlAttribute"+<%=intidx%>).value = "<%=allocationLinesTempVb.getMrlAttribute()%>";
			document.getElementById("lstVarOperand"+<%=intidx%>).value = "<%=allocationLinesTempVb.getVkOperand()%>";
			document.getElementById("lstVarBalType"+<%=intidx%>).value = "<%=allocationLinesTempVb.getVkBalType()%>";
			document.getElementById("lstAllocationVarLineStatus"+<%=intidx%>).value = "<%=allocationLinesTempVb.getAllocVkStatus()%>";
			document.getElementById("htxtVarLineDatabasestatus"+<%=intidx%>).value = "<%=allocationLinesTempVb.getAllocVkStatus()%>";
			document.getElementById("htxtVarLineNewflag" + <%=intidx%>).value="<%=allocationLinesTempVb.isNewRecord()%>";
            document.getElementById("lstVarLineRecordIndicator" + <%=intidx%>).value = "<%=allocationLinesTempVb.getRecordIndicator()%>";
     		document.getElementById("htxtVarLineDateLastModified"+<%=intidx%>).value = "<%=allocationLinesTempVb.getDateLastModified()%>";
     		document.getElementById("txtVarLineMaker" + <%=intidx%>).innerHTML = "<%=allocationLinesTempVb.getMaker()!=0?""+allocationLinesTempVb.getMaker():""%>";
     		document.getElementById("txtVarLineVerifier" + <%=intidx%>).innerHTML = "<%=allocationLinesTempVb.getVerifier()!=0?""+allocationLinesTempVb.getVerifier():""%>";
     		document.getElementById("htxtVarLineDateCreated"+<%=intidx%>).value = "<%=allocationLinesTempVb.getDateCreation()%>";
			document.getElementById("htxtVarLineMaker" + <%=intidx%>).value =  "<%=allocationLinesTempVb.getMaker()!=0?""+allocationLinesTempVb.getMaker():""%>";
			document.getElementById("htxtVarLineVerifier" + <%=intidx%>).value = "<%=allocationLinesTempVb.getVerifier()!=0?""+allocationLinesTempVb.getVerifier():""%>";		
	<%intidx++;
	}
	if(intVarLinesRecCount < 20){
		for(intVarLinesRecCount=intVarLinesRecCount+1;intVarLinesRecCount<21;intVarLinesRecCount++){
		%>
		$('#gridTableVarLine > tbody').append('<tr id="<%=intVarLinesRecCount-1%>" <%if(intVarLinesRecCount%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td></tr>');
	<%}}
	}else {%>
	createControlsVarLine(20, addProfile);
	<%}%>

hideProgressBar();
</script>
<div width="100%" id="divMakerVerifier">
	<div id="addRowGrid">
		<a href="#" title="Add Row" onclick="javascript:fnExtraRecAdderVarLines(this);" class="msgButton" style="text-decoration:none;margin:0px !important;border-radius:0px !important;"><message:message code="addRow"/></a>
	</div>
<%if (intVarLinesRecCount >= 1  && "S".equalsIgnoreCase(strSeverity) && "QueryResults".equalsIgnoreCase(actionType)){%>
 	<hr id="hrcol">
 	<table style="font-family:Arial;font-weight:bold;font-size:12px;" border="0" width="100%" cellspacing=0 >
   	<tr>
    	<td width="90%" style="visibility: visible;color:#000;" >&nbsp;&nbsp;
     	<message:message code="displayingRecords" /> <%=varLinePgnDisplayMsg%>
    	</td>
    	<%if(lineIndex > 1){%>
    		<td width="100" class="rgt" style="visibility:visible; cursor: pointer;" >
    		<img id = "imgprevious" onclick="navPageLine(-1)" src="images/prev_on.gif" title="<message:message code="clickToMovePrevious" />" style="cursor:hand;">
    		</td>
    	<%}else{%>
    		<td width="100" class="rgt" style="visibility:visible;" >
    		<img id = "imgprevious" onclick="" src="images/prev_off.gif" title="" >
    		</td>
    	<%}if ((lineIndex * pageSize) < lineTotalRows){%>
    		<td width="100" class="left" style="visibility:visible; cursor: pointer;" >
    		<img id = "imgprevious" onclick="navPageLine(1);" src="images/next_on.gif" title="<message:message code="clickToMoveNext" />" style="cursor:hand;">
    		</td>
    	<%}else{%>
    		<td width="100" class="left" style="visibility:visible;" >
    		<img id = "imgprevious" onclick="" src="images/next_off.gif" title="" >
    		</td>
    	<%}if (intVarLinesRecCount > intDisplaySize)
    		intVarLinesRecCount = intDisplaySize ;%>
   </tr>
 </table>
<%}%>
</div>
<style type="text/css">
	#gridTableVarLine > tbody > tr > td > .chosen-container-single .chosen-single div b{
  		display:none;
	}
  </style>