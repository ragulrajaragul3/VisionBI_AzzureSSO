<%@page import="com.vision.vb.AllocationLinesVb"%>
<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%	/* JSP Variables Initialisation */
	AllocationLinesVb voBLinesVb = null;
	AllocationLinesVb vObjLinePend = null;
%>
<script>
window.history.forward(-1);
var validateChilds=false;
function disableKeyFieldsLines(i){
	document.getElementById("txtLineSequence"+i).disabled = true;
	document.getElementById("lstRecordIndicatorLine"+i).disabled = true; 
	$('#lstRecordIndicatorLine'+i).trigger("liszt:updated");
}
function fnChangedRecordLine(intRecordno){
	document.getElementById("chkLine"+intRecordno).checked = true;
}
function fnSlectAllLine(chkAllLine){
	var intCount = document.frmAllocationControls.htxtAllocationLines.value;
	if(document.getElementById("chkAllLines").checked == true){
	 	for (intidx=0 ; intidx < intCount ; intidx++){
	 		document.getElementById("chkLine"+intidx).checked = true;
	 		}
 	}else{
	 	for (intidx=0 ; intidx < intCount ; intidx++){
	 		document.getElementById("chkLine"+intidx).checked = false;
	 		}
 	}	
 }
function createControlsLine(intVal){
    for(intIndex = 0; intIndex < intVal; intIndex++){
        if(intIndex==0){
        	addControlsLine(intIndex,false,true);
        }else{
        	 var cls="row2";
             if(intIndex%2 ==0){
                 cls="row1";
             }
			$('#gridTableLine > tbody').append('<tr id="'+intIndex+'" class="'+cls+'"><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="left">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td></tr>');
        }
    }
} 
function addControlsLine(intIndex,aEnable,enableAddRow){
	var strInnerHtml = "";
    var tableObj = document.getElementById("gridTableLine");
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
    td1.innerHTML= " <input class=checkbox type=checkbox name='chkLine" + intIndex + "' id='chkLine" + intIndex + "'>";   
    //Line Sequence
    strInnerHtml = " <input class=' x-form-text x-form-field' type=text name='txtLineSequence" + intIndex + "' id='txtLineSequence" + intIndex + "' onKeyPress='return blockNonNumbers(this, event, false, false)' style='text-align: right;width:94%' maxlength=6 size=11  onBlur='fnChangedRecordLine("+ intIndex +");' >";
    strInnerHtml = strInnerHtml + '<input type="hidden" name="htxtnewflagLine'+ intIndex + '" value="true">';
    td2.innerHTML= strInnerHtml;
    //Attribtue Level
    strInnerHtml = " <select class='chosen-select' style='width:100%' name='lstMrlAttributeLevel" + intIndex + "' id='lstMrlAttributeLevel" + intIndex + "'  onChange=fnChangedRecordLine("+ intIndex +"); size=1 >";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code='select' javaScriptEscape='true'/></option>";
    <% for (AlphaSubTabVb alphaSubTabVb : mrlAttributeLevelAC){%>
		strInnerHtml = strInnerHtml + "<option value = '<%=alphaSubTabVb.getAlphaSubTab()%>' ><%=alphaSubTabVb.getDescription()%></option>";
	<%}%>
	strInnerHtml = strInnerHtml + " </select>";
    td3.innerHTML= strInnerHtml;

    strInnerHtml = " <input class=' x-form-text x-form-field' type=text name='txtMrlAttribute" + intIndex + "' id='txtMrlAttribute" + intIndex + "' onkeyup='return fnEnterAlphaNumber(event, this);' onkeypress='return fnEnterAlphaNumber(event, this);' style='text-transform: uppercase;width:80%'  maxlength=7 size=17  onBlur='fnEnterAlphaNumber(event, this);fnChangedRecordLine("+ intIndex +");' >";
    strInnerHtml = strInnerHtml+"&nbsp;<img src='images/nav_screen_23.png' class='magimg' id='magnifUser"+intIndex+"' onClick='fnShowPopupMrlAttribute(" + intIndex + ")' width='17' height='16' style='cursor:pointer;' >"; 
    td4.innerHTML = strInnerHtml;    

    strInnerHtml = " <select class='chosen-select' style='width:100%' name='lstOperand"+ intIndex + "'  id='lstOperand"+ intIndex + "' onChange=\"fnChangedRecordLine('"+ intIndex +"',this);\" size=1>";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code='select' javaScriptEscape='true'/></option>";
    strInnerHtml = strInnerHtml + " <option value='+'>+</option>";
    strInnerHtml = strInnerHtml + " <option value='-'>-</option>";
	strInnerHtml = strInnerHtml + " </select>";
	td5.innerHTML = strInnerHtml;

    strInnerHtml = " <select class='chosen-select' style='width:100%' name='lstBalType"+ intIndex + "'  id='lstBalType"+ intIndex + "' onChange=\"fnChangedRecordLine('"+ intIndex +"',this);\" size=1>";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code='select' javaScriptEscape='true'/></option>";
    <% for (NumSubTabVb frNumTab : balTypeAC){%>
   		strInnerHtml = strInnerHtml + "<option value = '<%=frNumTab.getNumSubTab()%>' ><%=frNumTab.getDescription()%></option>";
	<%}%>    
	strInnerHtml = strInnerHtml + " </select>";
	td6.innerHTML = strInnerHtml;

    strInnerHtml = " <select class='chosen-select' style='width:100%' name='lstAllocationLineStatus"+ intIndex + "'  id='lstAllocationLineStatus"+ intIndex + "' onChange=\"fnChangedRecordLine('"+ intIndex +"',this);\" size=1>";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code='select' javaScriptEscape='true'/></option>";
    <% for (NumSubTabVb frNumTab : statusAC){%>
   		strInnerHtml = strInnerHtml + "<option value = '<%=frNumTab.getNumSubTab()%>' ><%=frNumTab.getDescription()%></option>";
	<%}%>
	strInnerHtml = strInnerHtml + " <input type='hidden' name='htxtLineDatabasestatus" + intIndex + "' id='htxtLineDatabasestatus" + intIndex + "' value='0' >";
	strInnerHtml = strInnerHtml + '<input type="hidden" name="htxtLineNewflag' + intIndex + '" id="htxtLineNewflag' + intIndex + '" value="true">';
	strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtLineRecordflag" + intIndex + "' id = 'htxtLineRecordflag" + intIndex + "'> ";
   	strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtLineStatus" + intIndex + "' id = 'htxtLineStatus" + intIndex + "' value=-1> ";
   	strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtLineMaker" + intIndex + "' id = 'htxtLineMaker" + intIndex + "'> ";
   	strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtLineTotalRows" + intIndex + "' id = 'htxtLineTotalRows" + intIndex + "' value=0> ";
   	strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtLineCurrentPage" + intIndex + "' id = 'htxtLineCurrentPage" + intIndex + "' value=1> ";
   	strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtLineVerifier" + intIndex + "' id = 'htxtLineVerifier" + intIndex + "'> ";    
   	strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtLineDateCreated" + intIndex + "' id = 'htxtLineDateCreated" + intIndex + "'> ";
   	strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtLineDateLastModified" + intIndex + "' id = 'htxtLineDateLastModified" + intIndex + "'> ";
	strInnerHtml = strInnerHtml + " </select>";
    td7.innerHTML= strInnerHtml;
     //Record Indicator 
    strInnerHtml = " <select class='chosen-select' style='width:100%' name='lstLineRecordIndicator"+ intIndex + "' id='lstLineRecordIndicator"+ intIndex + "' onChange=\"fnChangedRecordLine('"+ intIndex +"',this);\" size=1>";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code='select' javaScriptEscape='true'/></option>";
     <% for (NumSubTabVb frNumTab : recordIAC){%>
	   	strInnerHtml = strInnerHtml + "<option value = '<%=frNumTab.getNumSubTab()%>' ><%=frNumTab.getDescription()%></option>";
  	<%}%>
    strInnerHtml = strInnerHtml + " </select>";
	td8.innerHTML= strInnerHtml;
    //Maker
    td9.innerHTML=  "<label type=text style='text-align:center;width: 80px;color:#000;' name='txtLineMaker" + intIndex + "' id='txtLineMaker" + intIndex + "'/>";
    //Verifier
    td10.innerHTML=   " <label type=text style='text-align:center;width: 80px;color:#000;' name='txtLineVerifier" + intIndex + "' id='txtLineVerifier" + intIndex + "' />";
   	if(aEnable == true || aEnable == "true")
    	td11.innerHTML= "<a href='#' style='cursor:hand;color:#4D6096;' class=' x-form-text x-form-field' onclick='javascript:fnViewApprovedLine("+intIndex+");' > <message:message code='view' /> </a>";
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
		if($('#gridTableLine > tbody > tr#'+intIndex+'').length > 0){
			$('#gridTableLine > tbody > tr#'+intIndex+'').html(td1);
			$('#gridTableLine > tbody > tr#'+intIndex+'').append(td2);
			$('#gridTableLine > tbody > tr#'+intIndex+'').append(td3);
			$('#gridTableLine > tbody > tr#'+intIndex+'').append(td4);
			$('#gridTableLine > tbody > tr#'+intIndex+'').append(td5);
			$('#gridTableLine > tbody > tr#'+intIndex+'').append(td6);
			$('#gridTableLine > tbody > tr#'+intIndex+'').append(td7);
			$('#gridTableLine > tbody > tr#'+intIndex+'').append(td8);
			$('#gridTableLine > tbody > tr#'+intIndex+'').append(td9);
			$('#gridTableLine > tbody > tr#'+intIndex+'').append(td10);
			$('#gridTableLine > tbody > tr#'+intIndex+'').append(td11);
		}else{
			tableObj.getElementsByTagName('tbody')[0].appendChild(e1);
		}
	}
 }
function fnExtraRecAdderLines(Obj){
    elename = '';
	var intidx = 0
	var check = 0;
	var intCount = document.frmAllocationControls.htxtAllocationLines.value;
	for (intidx=intCount-1 ; intidx < intCount ; intidx++){
		check = 0;
		if(!fnDoValidateLine(intidx)){return false;};
	}
	intidx = intidx + 1;
    addControlsLine(intidx-1,false,true);
	document.frmAllocationControls.htxtAllocationLines.value = intidx ;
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
}

function fnDoValidateLine(intidx){
	tabs.setActiveTab(3);
	if(!stringHasValue(document.getElementById('txtLineSequence'+ intidx).value)){
		showAlert("<message:message code='sequence' javaScriptEscape='true' />", "<message:message code='alertMRLSequence' javaScriptEscape='true' />", 'error', 'txtLineSequence'+ intidx);		
		return false;
	}
	if(document.getElementById('lstMrlAttributeLevel'+ intidx).value == '-1'){
		showAlert("<message:message code='mrlAttributeLevel' javaScriptEscape='true' />", "<message:message code='alertMrlAttributeLevel' javaScriptEscape='true' />", 'error', 'lstMrlAttributeLevel'+ intidx);		
		return false;
	}
	if(!stringHasValue(document.getElementById('txtMrlAttribute'+ intidx).value)){
		showAlert("<message:message code='mrlAttribute' javaScriptEscape='true' />", "<message:message code='alertPleaseMRLAttribute' javaScriptEscape='true' />", 'error', 'txtMrlAttribute'+ intidx);		
		return false;
	}
	if(document.getElementById('lstOperand'+ intidx).value == '-1'){
		showAlert("<message:message code='operand' javaScriptEscape='true' />", "<message:message code='alertOperand' javaScriptEscape='true' />", 'error', 'lstOperand'+ intidx);		
		return false;
	}
	if(document.getElementById('lstBalType'+ intidx).value == '-1'){
		showAlert("<message:message code='balType' javaScriptEscape='true' />", "<message:message code='alertBalType' javaScriptEscape='true' />", 'error', 'lstBalType'+ intidx);		
		return false;
	}	
    if(document.getElementById('lstAllocationLineStatus'+ intidx).value == -1){
    	document.getElementById('lstAllocationLineStatus'+ intidx).value = 0;
    	$('#lstAllocationLineStatus'+intidx).trigger("liszt:updated");
    }
	return true;
}
function changeAddImageLine(index){
	/* var Obj =  document.getElementById('imgAddCtrlLine'+index);
	if(Obj.style) { Obj.style.cursor = "";}
	Obj.src='images/minus.gif';
	Obj.disabled=true; */
}
function fnShowPopupMrlAttribute(indx){
	var lineLevel = document.getElementById("lstMrlAttributeLevel"+indx);
	if(lineLevel.value == "-1"){
		showAlert("<message:message code='mrlAttributeLevel' javaScriptEscape='true' />", "<message:message code='alertMrlAttributeLevel' javaScriptEscape='true' />", 'error', 'lstMrlAttributeLevel'+indx);
		return;
	}
	if(lineLevel.value != "0")
		pop1 = fnMrlAttribute("txtMrlAttribute"+indx, '',lineLevel.value,'<message:message code="mrlAttribute"/>');
	else
		pop1 = fnMrl("txtMrlAttribute"+indx, '','<message:message code="mrlAttribute"/>', 0);
}
function navPageLine(d){
	var index = parseInt(document.getElementById("txtLineInternalStatus").value);
	if(index == 0)
		index = index + 1;
	index +=d;
	refreshDataProviderLine(index);	
}
function refreshDataProviderLine(start){
	disableKeyFields(false);
	showProgressBar();
	//document.getElementById("isPagination").value = "true";
	document.getElementById("txtLineCurrentPage").value = start;
	document.getElementById("txtLineInternalStatus").value = start;
	fnSubmitForm("allocationLinessPgnQuery.html","frmAllocationControls");
}
</script>
<table class="display" id="gridTableLine" style="width: 100%; !important;">
	<thead>
	<tr>
		<th class="ui-state-default" nowrap><input class=checkbox type="checkbox" name="chkAllLines" id="chkAllLines" onClick="javascript:fnSlectAllLine('chkAllLines')"/></th>
		<th style="width:10%" class="ui-state-default" nowrap><message:message code="sequence"/>&nbsp;<font color="#FF0000">*</font></th>
        <th style="width:15%" class="ui-state-default" nowrap><message:message code="attributeLevel" /></th>
        <th style="width:12%" class="ui-state-default" nowrap><message:message code="mrlAttribute" /></th>
        <th style="width:12%" class="ui-state-default" nowrap><message:message code="operand" /></th>
        <th style="width:12%" class="ui-state-default" nowrap><message:message code="balType" /></th>
        <th style="width:9%" class="ui-state-default" nowrap><message:message code="status" /></th>
        <th style="width:10%" class="ui-state-default" nowrap><message:message code="recordIndicator" /></th>
        <th class="ui-state-default" nowrap><message:message code="maker" /></th>
        <th class="ui-state-default" nowrap><message:message code="verifier" /></th>
        <th class="ui-state-default" nowrap><message:message code="review" /></th>
     </tr>
	</thead>
	<tbody></tbody>
</table>
<script type="text/javascript" >
<%if (actionType.equalsIgnoreCase("Clear") == false && allocationMrl.size() > 0 ){%>
	document.frmAllocationControls.htxtAllocationLines.value = <%=allocationMrl.size()%>
	<%int intidx = 0;
	for(AllocationLinesVb allocationLinesTempVb : allocationMrl){
		if(intidx >0){ %> 
			<%-- changeAddImageLine('<%=intidx-1%>');  --%>
		<%}%>
		<%if(allocationLinesTempVb.getRecordIndicator() == 1){
			if("S".equalsIgnoreCase(strSeverity) && !"QueryResults".equalsIgnoreCase(actionType)){%>
				addControlsLine(<%=intidx%>,false,false);
			<%}else{%>
				addControlsLine(<%=intidx%>,true,true);
			<%}%>
		<%}else{%>
			addControlsLine(<%=intidx%>,false,true);
		<%}
		  if(allocationLinesTempVb.isChecked()){ %>
        	document.getElementById("chkLine" + <%=intidx%>).checked = true;
         <%}%>
			document.getElementById("txtLineSequence"+<%=intidx%>).value = "<%=allocationLinesTempVb.getLineSequence() %>";			
			document.getElementById("lstMrlAttributeLevel"+<%=intidx%>).value = "<%=allocationLinesTempVb.getMrlAttributeLevel()%>";
			document.getElementById("txtMrlAttribute"+<%=intidx%>).value = "<%=allocationLinesTempVb.getMrlAttribute()%>";
			document.getElementById("lstOperand"+<%=intidx%>).value = "<%=allocationLinesTempVb.getOperand()%>";
			document.getElementById("lstBalType"+<%=intidx%>).value = "<%=allocationLinesTempVb.getBalType()%>";
			document.getElementById("lstAllocationLineStatus"+<%=intidx%>).value = "<%=allocationLinesTempVb.getAllocationMrlStatus()%>";
			document.getElementById("htxtLineDatabasestatus"+<%=intidx%>).value = "<%=allocationLinesTempVb.getAllocationMrlStatus()%>";
			document.getElementById("htxtLineNewflag" + <%=intidx%>).value="<%=allocationLinesTempVb.isNewRecord()%>";
            document.getElementById("lstLineRecordIndicator" + <%=intidx%>).value = "<%=allocationLinesTempVb.getRecordIndicator()%>";
     		document.getElementById("htxtLineDateLastModified"+<%=intidx%>).value = "<%=allocationLinesTempVb.getDateLastModified()%>";
     		document.getElementById("txtLineMaker" + <%=intidx%>).innerHTML = "<%=allocationLinesTempVb.getMaker()!=0?""+allocationLinesTempVb.getMaker():""%>";
     		document.getElementById("txtLineVerifier" + <%=intidx%>).innerHTML = "<%=allocationLinesTempVb.getVerifier()!=0?""+allocationLinesTempVb.getVerifier():""%>";
     		document.getElementById("htxtLineDateCreated"+<%=intidx%>).value = "<%=allocationLinesTempVb.getDateCreation()%>";
			document.getElementById("htxtLineMaker" + <%=intidx%>).value =  "<%=allocationLinesTempVb.getMaker()!=0?""+allocationLinesTempVb.getMaker():""%>";
			document.getElementById("htxtLineTotalRows" + <%=intidx%>).value =  "<%=allocationLinesVb.getTotalRows()%>";
			document.getElementById("htxtLineCurrentPage" + <%=intidx%>).value =  "<%=allocationLinesVb.getCurrentPage()%>";
			document.getElementById("htxtLineVerifier" + <%=intidx%>).value = "<%=allocationLinesTempVb.getVerifier()!=0?""+allocationLinesTempVb.getVerifier():""%>";		
	<%intidx++;
	}
	if(intLinesRecCount < 20){
		for(intLinesRecCount=intLinesRecCount+1;intLinesRecCount<21;intLinesRecCount++){
		%>
		$('#gridTableLine > tbody').append('<tr id="<%=intLinesRecCount-1%>" <%if(intLinesRecCount%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td></tr>');
	<%}}
	}else {%>
	createControlsLine(20, addProfile);
	<%}%>

hideProgressBar();
</script>
<div width="100%" id="divMakerVerifier">
	<div id="addRowGrid">
		<a href="#" title="<message:message code="addRow"/>" onclick="javascript:fnExtraRecAdderLines(this);" class="msgButton" style="text-decoration:none;margin:0px !important;border-radius:0px !important;"><message:message code="addRow"/></a>
	</div>
<%if (intLinesRecCount >= 1  && !"Add".equalsIgnoreCase(actionType)){%>
 	<hr id="hrcol">
 	<table style="font-family:Arial;font-weight:bold;font-size:12px;" border="0" width="100%" cellspacing=0 >
   	<tr>
    	<td width="90%" style="visibility: visible;color:#000;" >&nbsp;&nbsp;
     	<message:message code="displayingRecords" /> <%=linePgnDisplayMsg%> <message:message code="to" /> <%=linePgnDisplayMsgTot%> <message:message code="of" /> <%=lineRowsCount%>
     	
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
    	<%}if (intLinesRecCount > intDisplaySize)
    		intLinesRecCount = intDisplaySize ;%>
   </tr>
 </table>
<%}%>
</div>
<style type="text/css">
	#gridTableLine > tbody > tr > td > .chosen-container-single .chosen-single div b{
  		display:none;
	}
  </style>