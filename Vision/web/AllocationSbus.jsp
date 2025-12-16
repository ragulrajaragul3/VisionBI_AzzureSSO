<%@page import="com.vision.vb.AllocationSbusVb"%>
<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.vb.AllocationSbusVb"%>
<%	/* JSP Variables Initialisation */
	AllocationSbusVb voBSbusVb = null;
	AllocationSbusVb vObjSbuPend = null;
%>
<script>
window.history.forward(-1);
var validateChilds=false;
function disableKeyFieldsSbus(i){
	document.getElementById("txtSbuSequence"+i).disabled = true;
	document.getElementById("lstRecordIndicatorSbu"+i).disabled = true;
	$('#lstRecordIndicatorSbu'+i).trigger("liszt:updated"); 
}
function fnChangedRecordSbu(intRecordno){
	document.getElementById("chkSbu"+intRecordno).checked = true;
}
function fnSlectAllSbu(chkAllSbu){
	var intCount = document.frmAllocationControls.htxtAllocationSbus.value;
	if(document.getElementById("chkAllSbu").checked == true){
	 	for (intidx=0 ; intidx < intCount ; intidx++){
	 		document.getElementById("chkSbu"+intidx).checked = true;
	 		}
 	}else{
	 	for (intidx=0 ; intidx < intCount ; intidx++){
	 		document.getElementById("chkSbu"+intidx).checked = false;
	 		}
 	}	
 }

function createControlsSbu(intVal){
    for(intIndex = 0; intIndex < intVal; intIndex++){
        if(intIndex==0){
        	addControlsSbu(intIndex,false,true);
        }else{
        	 var cls="row2";
             if(intIndex%2 ==0){
                 cls="row1";
             }
			$('#gridTableSbu > tbody').append('<tr id="'+intIndex+'" class="'+cls+'"><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td></tr>');
        }
    }
} 
function addControlsSbu(intIndex,aEnable,enableAddRow){
	var strInnerHtml = "";
    var tableObj = document.getElementById("gridTableSbu");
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
    if(intIndex % 2==0)
		e1.className  = 'row1';
    else
    	e1.className  = 'row2';    
   	 td1.align = 'center';
   	 td2.align = 'left';
   	 td3.align = 'left';
   	 td4.align = 'left';
   	 td5.align = 'left';
   	 td6.align = 'center';
   	 td7.align = 'center';
   	 td8.align = 'center';
   	 td9.align = 'center';

   	 td1.innerHTML= " <input class=checkbox type=checkbox name='chkSbu" + intIndex + "' id='chkSbu" + intIndex + "'>";   

    strInnerHtml = " <input class=' x-form-text x-form-field' type=text name='txtSbuSequence" + intIndex + "' id='txtSbuSequence" + intIndex + "' onkeypress='return blockNonNumbers(this, event, false, false);' style='text-align: right;width:96%' maxlength=6 size=11  onBlur='fnChangedRecordSbu("+ intIndex +");' >";
    strInnerHtml = strInnerHtml + '<input type="hidden" name="htxtnewflagSbu'+ intIndex + '" value="true">';
    td2.innerHTML= strInnerHtml;

    strInnerHtml = " <select class='chosen-select' style='width:100%' name='lstVisionSbu" + intIndex + "' id='lstVisionSbu" + intIndex + "'  onChange=fnChangedRecordSbu("+ intIndex +"); size=1 >";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code='select' javaScriptEscape='true'/></option>";
    <% for (AlphaSubTabVb alphaSubTabVb : visionSbuAC){%>
		strInnerHtml = strInnerHtml + "<option value = '<%=alphaSubTabVb.getAlphaSubTab()%>' ><%=alphaSubTabVb.getDescription()%></option>";
	<%}%>
	strInnerHtml = strInnerHtml + " </select>";
    td3.innerHTML= strInnerHtml;

    strInnerHtml = " <select class='chosen-select' style='width:100%' name='lstAllocationSbuStatus"+ intIndex + "'  id='lstAllocationSbuStatus"+ intIndex + "' onChange=\"fnChangedRecordSbu('"+ intIndex +"',this);\" size=1>";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code='select' javaScriptEscape='true'/></option>";
    <% for (NumSubTabVb frNumTab : statusAC){%>
   		strInnerHtml = strInnerHtml + "<option value = '<%=frNumTab.getNumSubTab()%>' ><%=frNumTab.getDescription()%></option>";
	<%}%>
	strInnerHtml = strInnerHtml + " </select>";
	strInnerHtml = strInnerHtml + " <input type='hidden' name='htxtSbuDatabasestatus" + intIndex + "' id='htxtSbuDatabasestatus" + intIndex + "' value='0' >";
	strInnerHtml = strInnerHtml + '<input type="hidden" name="htxtSbuNewflag' + intIndex + '" id="htxtSbuNewflag' + intIndex + '" value="true">';
 	strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtSbuRecordflag" + intIndex + "' id = 'htxtSbuRecordflag" + intIndex + "'> ";
   	strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtSbuStatus" + intIndex + "' id = 'htxtSbuStatus" + intIndex + "' value=-1> ";
   	strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtSbuMaker" + intIndex + "' id = 'htxtSbuMaker" + intIndex + "'> ";
   	strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtSbuTotalRows" + intIndex + "' id = 'htxtSbuTotalRows" + intIndex + "' value=0> ";
   	strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtSbuCurrentPage" + intIndex + "' id = 'htxtSbuCurrentPage" + intIndex + "' value=1> ";
   	strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtSbuVerifier" + intIndex + "' id = 'htxtSbuVerifier" + intIndex + "'> ";    
   	strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtSbuDateCreated" + intIndex + "' id = 'htxtSbuDateCreated" + intIndex + "'> ";
   	strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtSbuDateLastModified" + intIndex + "' id = 'htxtSbuDateLastModified" + intIndex + "'> ";
    td4.innerHTML= strInnerHtml;
     //Record Indicator 
    strInnerHtml = " <select class='chosen-select' style='width:100%' name='lstSbuRecordIndicator"+ intIndex + "' id='lstSbuRecordIndicator"+ intIndex + "' onChange=\"fnChangedRecordSbu('"+ intIndex +"',this);\" size=1>";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code='select' javaScriptEscape='true'/></option>";
     <% for (NumSubTabVb frNumTab : recordIAC){%>
	   	strInnerHtml = strInnerHtml + "<option value = '<%=frNumTab.getNumSubTab()%>' ><%=frNumTab.getDescription()%></option>";
  	<%}%>
    strInnerHtml = strInnerHtml + " </select>";
	td5.innerHTML= strInnerHtml;
    //Maker
    td6.innerHTML=  "<label type=text style='text-align:center;width: 80px;color:#000;' name='txtSbuMaker" + intIndex + "' id='txtSbuMaker" + intIndex + "'/>";
    //Verifier
    td7.innerHTML=   " <label type=text style='text-align:center;width: 80px;color:#000;' name='txtSbuVerifier" + intIndex + "' id='txtSbuVerifier" + intIndex + "' />";
   	if(aEnable == true || aEnable == "true")
    	td8.innerHTML= "<a href='#' style='cursor:hand;color:#4D6096;' class=' x-form-text x-form-field' onclick='javascript:fnViewApprovedSbu("+intIndex+");' > <message:message code='view' /> </a>";
   	else
    	td8.innerHTML= "<a style='color: gray;' > <message:message code='view' /> </a>";
   
    e1.appendChild(td1);
	e1.appendChild(td2);
	e1.appendChild(td3);
	e1.appendChild(td4);
	e1.appendChild(td5);
	e1.appendChild(td6);
	e1.appendChild(td7);
	e1.appendChild(td8);
	if(intIndex==0){
		tableObj.getElementsByTagName('tbody')[0].appendChild(e1);
	}else{
		if($('#gridTableSbu > tbody > tr#'+intIndex+'').length > 0){
			$('#gridTableSbu > tbody > tr#'+intIndex+'').html(td1);
			$('#gridTableSbu > tbody > tr#'+intIndex+'').append(td2);
			$('#gridTableSbu > tbody > tr#'+intIndex+'').append(td3);
			$('#gridTableSbu > tbody > tr#'+intIndex+'').append(td4);
			$('#gridTableSbu > tbody > tr#'+intIndex+'').append(td5);
			$('#gridTableSbu > tbody > tr#'+intIndex+'').append(td6);
			$('#gridTableSbu > tbody > tr#'+intIndex+'').append(td7);
			$('#gridTableSbu > tbody > tr#'+intIndex+'').append(td8);
		}else{
			tableObj.getElementsByTagName('tbody')[0].appendChild(e1);
		}
	}
 }
 
function fnExtraRecAdderSbus(Obj){
    elename = '';
	var intidx = 0
	var check = 0;
	var intCount = document.frmAllocationControls.htxtAllocationSbus.value;
	for (intidx=intCount-1 ; intidx < intCount ; intidx++){
		check = 0;
		if(!fnDoValidateSbu(intidx)){return false;};
	}
	intidx = intidx + 1;
    addControlsSbu(intidx-1,false,true);
	document.frmAllocationControls.htxtAllocationSbus.value = intidx ;
	elename = "htxtSbuRecordflag" + (intidx-1);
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

function fnDoValidateSbu(intidx){
	tabs.setActiveTab(1);
	if(!stringHasValue(document.getElementById('txtSbuSequence'+ intidx).value)){
		showAlert("<message:message code='sequence' javaScriptEscape='true' />", "<message:message code='alertSBUSequence' javaScriptEscape='true' />", 'error', 'txtSbuSequence'+ intidx);		
		return false;
	}
	if(document.getElementById('lstVisionSbu'+ intidx).value == '-1'){
		showAlert("<message:message code='visionSBU' javaScriptEscape='true' />", "<message:message code='alertVisionSBU' javaScriptEscape='true' />", 'error', 'lstVisionSbu'+ intidx);		
		return false;
	}
    if(document.getElementById('lstAllocationSbuStatus'+ intidx).value == -1){
    	document.getElementById('lstAllocationSbuStatus'+ intidx).value = 0;
    	$('#lstAllocationSbuStatus'+intidx).trigger("liszt:updated");
    }
	return true;
}
function changeAddImageSbu(index){
	/* var Obj =  document.getElementById('imgAddCtrlSbu'+index);
	if(Obj.style) { Obj.style.cursor = "";}
	Obj.src='images/minus.gif';
	Obj.disabled=true; */
}
function navPageSbu(d){
	var index = parseInt(document.getElementById("txtSbuInternalStatus").value);
	if(index == 0)
		index = index + 1;
	index +=d;
	refreshDataProviderSbu(index);	
}
function refreshDataProviderSbu(start){
	disableKeyFields(false);
	showProgressBar();
	//document.getElementById("isPagination").value = "true";
	document.getElementById("txtSbuCurrentPage").value = start;
	document.getElementById("txtSbuInternalStatus").value = start;
	fnSubmitForm("allocationSbusPgnQuery.html","frmAllocationControls");
}
</script>
<table class="display" id="gridTableSbu" style="width: 100%; !important;">
	<thead>
	<tr>
		<th class="ui-state-default" nowrap><input class=checkbox type="checkbox" name="chkAllSbu" id="chkAllSbu" onClick="javascript:fnSlectAllSbu('chkAllSbu')"/></th>
		<th style="width:14%" class="ui-state-default" nowrap><message:message code="sequence"/>&nbsp;<font color="#FF0000">*</font></th>
        <th style="width:22%" class="ui-state-default" nowrap><message:message code="visionSBU" /></th>
        <th style="width:14%" class="ui-state-default" nowrap><message:message code="status" /></th>
        <th style="width:14%" class="ui-state-default" nowrap><message:message code="recordIndicator" /></th>
        <th class="ui-state-default" nowrap><message:message code="maker" /></th>
        <th class="ui-state-default" nowrap><message:message code="verifier" /></th>
        <th class="ui-state-default" nowrap><message:message code="review" /></th>
     </tr>
	</thead>
	<tbody></tbody>
</table>
<script type="text/javascript" >
<%if (actionType.equalsIgnoreCase("Clear") == false && allocationSbus.size() > 0 ){%>
	document.frmAllocationControls.htxtAllocationSbus.value = <%=allocationSbus.size()%>
	<%int intidx = 0;
	for(AllocationSbusVb allocationSbusTempVb : allocationSbus){
		if(intidx >0){ %> 
			<%-- changeAddImageSbu('<%=intidx-1%>');  --%>
		<%}%>
		<%if(allocationSbusTempVb.getRecordIndicator() == 1){
			if("S".equalsIgnoreCase(strSeverity) && !"QueryResults".equalsIgnoreCase(actionType)){%>
				addControlsSbu(<%=intidx%>,false,false);
			<%}else{%>
				addControlsSbu(<%=intidx%>,true,true);
			<%}%>
		<%}else{%>
			addControlsSbu(<%=intidx%>,false,true);
		<%}
		  if(allocationSbusTempVb.isChecked()){ %>
        	document.getElementById("chkSbu" + <%=intidx%>).checked = true;
         <%}%>
			document.getElementById("txtSbuSequence"+<%=intidx%>).value = "<%=allocationSbusTempVb.getSbuSequence() %>";			
			document.getElementById("lstVisionSbu"+<%=intidx%>).value = "<%=allocationSbusTempVb.getVisionSbu()%>";
			document.getElementById("lstAllocationSbuStatus"+<%=intidx%>).value = "<%=allocationSbusTempVb.getAllocationSbuStatus()%>";
			document.getElementById("htxtSbuDatabasestatus"+<%=intidx%>).value = "<%=allocationSbusTempVb.getAllocationSbuStatus()%>";
			document.getElementById("htxtSbuNewflag" + <%=intidx%>).value="<%=allocationSbusTempVb.isNewRecord()%>";
            document.getElementById("lstSbuRecordIndicator" + <%=intidx%>).value = "<%=allocationSbusTempVb.getRecordIndicator()%>";
     		document.getElementById("htxtSbuDateLastModified"+<%=intidx%>).value = "<%=allocationSbusTempVb.getDateLastModified()%>";
     		document.getElementById("txtSbuMaker" + <%=intidx%>).innerHTML = "<%=allocationSbusTempVb.getMaker()!=0?""+allocationSbusTempVb.getMaker():""%>";
     		document.getElementById("txtSbuVerifier" + <%=intidx%>).innerHTML = "<%=allocationSbusTempVb.getVerifier()!=0?""+allocationSbusTempVb.getVerifier():""%>";
     		document.getElementById("htxtSbuDateCreated"+<%=intidx%>).value = "<%=allocationSbusTempVb.getDateCreation()%>";
			document.getElementById("htxtSbuMaker" + <%=intidx%>).value =  "<%=allocationSbusTempVb.getMaker()!=0?""+allocationSbusTempVb.getMaker():""%>";
			document.getElementById("htxtSbuVerifier" + <%=intidx%>).value = "<%=allocationSbusTempVb.getVerifier()!=0?""+allocationSbusTempVb.getVerifier():""%>";
			document.getElementById("htxtSbuTotalRows" + <%=intidx%>).value =  "<%=allocationSbusVb.getTotalRows()%>";
			document.getElementById("htxtSbuCurrentPage" + <%=intidx%>).value =  "<%=allocationSbusVb.getCurrentPage()%>";		
	<%intidx++;
	}
if(intSbuRecCount < 20){
	for(intSbuRecCount=intSbuRecCount+1;intSbuRecCount<21;intSbuRecCount++){
	%>
	$('#gridTableSbu > tbody').append('<tr id="<%=intSbuRecCount-1%>" <%if(intSbuRecCount%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>><td align="center">&nbsp;</td><td align="left">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td></tr>');
<%}}
}else {%>
createControlsSbu(20, addProfile);
<%}%>
</script>
<div width="100%" id="divMakerVerifier">
	<div id="addRowGrid">
		<a href="#" title="Add Row" onclick="javascript:fnExtraRecAdderSbus(this);" class="msgButton" style="text-decoration:none;margin:0px !important;border-radius:0px !important;"><message:message code="addRow"/></a>
	</div>
<%if (allocationSbusVb.getTotalRows() >= 1  && !"Add".equalsIgnoreCase(actionType)){%>
 	<hr id="hrcol">
 	<table style="font-family:Arial;font-weight:bold;font-size:12px;" border="0" width="100%" cellspacing=0 >
   	<tr>
    	<td width="90%" style="visibility: visible;color:#000;" >&nbsp;&nbsp;
     	<message:message code="displayingRecords" /> <%=sbuPgnDisplayMsg%> <message:message code="to" /> <%=sbuPgnDisplayMsgTot%> <message:message code="of" /> <%=sbuRowsCount%>
    	</td>
    	<%if(sbuIndex > 1){%>
    		<td width="100" class="rgt" style="visibility:visible; cursor: pointer;" >
    		<img id = "imgprevious" onclick="navPageSbu(-1)" src="images/prev_on.gif" title="<message:message code="clickToMovePrevious" />" style="cursor:hand;">
    		</td>
    	<%}else{%>
    		<td width="100" class="rgt" style="visibility:visible;" >
    		<img id = "imgprevious" onclick="" src="images/prev_off.gif" title="" >
    		</td>
    	<%}if ((sbuIndex * pageSize) < sbuTotalRows){%>
    		<td width="100" class="left" style="visibility:visible; cursor: pointer;" >
    		<img id = "imgprevious" onclick="navPageSbu(1);" src="images/next_on.gif" title="<message:message code="clickToMoveNext" />" style="cursor:hand;">
    		</td>
    	<%}else{%>
    		<td width="100" class="left" style="visibility:visible;" >
    		<img id = "imgprevious" onclick="" src="images/next_off.gif" title="" >
    		</td>
    	<%}if (intSbuRecCount > intDisplaySize)
    		intSbuRecCount = intDisplaySize ;%>
   </tr>
 </table>
<%}%>
</div>
<style type="text/css">
	#gridTableSbu > tbody > tr > td > .chosen-container-single .chosen-single div b{
  		display:none;
	}
  </style>