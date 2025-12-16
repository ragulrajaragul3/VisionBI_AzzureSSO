<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.vb.AllocationUnitCostChangesVb"%>
<script>
window.history.forward(-1);
var validateChilds=false;
function fnChangedRecordUcChng(intRecordno){
	document.getElementById("chkUCChng"+intRecordno).checked = true;
}
function fnSlectAllUCChng(chkAllOuc){
	var intCount = document.frmAllocationUnitCost.htxtAllocationUcChng.value;
	if(document.getElementById("chkAllUCChng").checked == true){
	 	for (intidx=0 ; intidx < intCount ; intidx++){
	 		document.getElementById("chkUCChng"+intidx).checked = true;
	 		}
 	}else{
	 	for (intidx=0 ; intidx < intCount ; intidx++){
	 		document.getElementById("chkUCChng"+intidx).checked = false;
	 		}
 	}	
 }
function createControlsUcChng(intVal){
    for(intIndex = 0; intIndex < intVal; intIndex++){
        if(intIndex==0){
        	addControlsUcChng(intIndex,false,true);
        }else{
        	 var cls="row2";
             if(intIndex%2 ==0){
                 cls="row1";
             }
			$('#gridTableUCChng > tbody').append('<tr id="'+intIndex+'" class="'+cls+'"><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="left">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td></tr>');
        }
    }
}  

function addControlsUcChng(intIndex,aEnable,enableAddRow){
	var strInnerHtml = "";
    var tableObj = document.getElementById("gridTableUCChng");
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
	td8.align = 'center';
	td9.align = 'center';
	td10.align = 'center';
	td11.align = 'center';
    //checkbox.
    td1.innerHTML= "<input class=checkbox type=checkbox name='chkUCChng" + intIndex + "' id='chkUCChng" + intIndex + "'>";   

    strInnerHtml = "<select class='chosen-select' style='width:100%' name='lstUcChngDataSource" + intIndex + "' id='lstUcChngDataSource" + intIndex + "'  onChange=fnChangedRecordUcChng("+ intIndex +"); size=1 >";
    strInnerHtml =  strInnerHtml + " <option value='-1'><message:message code='select' javaScriptEscape='true'/></option>";
    <% for (AlphaSubTabVb alphaSubTabVb : dateSourceAC){%>
		strInnerHtml = strInnerHtml + "<option value = '<%=alphaSubTabVb.getAlphaSubTab()%>' ><%=alphaSubTabVb.getDescription()%></option>";
	<%}%>
	strInnerHtml = strInnerHtml + " </select>";
    td2.innerHTML= strInnerHtml;
        
    strInnerHtml = "<select class='chosen-select' style='width:100%' name='lstStartMonth" + intIndex + "' id='lstStartMonth" + intIndex + "'  onChange=fnChangedRecordUcChng("+ intIndex +"); size=1 >";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code='select' javaScriptEscape='true'/></option>";
    <% for (AlphaSubTabVb alphaSubTabVb : monthAC){%>
		strInnerHtml = strInnerHtml + "<option value = '<%=alphaSubTabVb.getAlphaSubTab()%>' ><%=alphaSubTabVb.getDescription()%></option>";
	<%}%>
	strInnerHtml = strInnerHtml + " </select>";
    td3.innerHTML= strInnerHtml;
    
    td4.innerHTML= "<input class=' x-form-text x-form-field' type='text' name='txtUcChngCharge"+ intIndex + "' id='txtUcChngCharge"+ intIndex + "' value='' style='text-align:right;width:95%' size=30 maxlength=24 onKeyPress='return blockNonNumbers(this, event, true, true);' onBlur='extractNumber(this,18,5,true);fnAddComma(this, 5);fnChangedRecordUcChng("+ intIndex +");' onKeyUp='extractNumber(this,18,5,true);'>";    

    strInnerHtml = "<input class=' x-form-text x-form-field' type=text name='txtUcChngCurrency" + intIndex + "' id='txtUcChngCurrency" + intIndex + "' onKeyup='return fnEnterOnlyAlpha(event,this);' onkeypress='return fnEnterOnlyAlpha(event,this);' style='text-transform: uppercase;width:70%' maxlength=3 size=5  onBlur='fnEnterOnlyAlpha(event, this);fnChangedRecordUcChng("+ intIndex +");' >";
    strInnerHtml = strInnerHtml+"&nbsp;<img src='images/nav_screen_23.png' id='magnifUser"+intIndex+"' class='magimg' onClick='fnShowPopupFAChngCurrency(" + intIndex + ")' width='17' height='16' style='cursor:hand;' >";
    td5.innerHTML = strInnerHtml;
        
    strInnerHtml = "<select class='chosen-select' style='width:100%' name='lstAllocationUcChngStatus"+ intIndex + "'  id='lstAllocationUcChngStatus"+ intIndex + "' onChange=\"fnChangedRecordUcChng('"+ intIndex +"',this);\" size=1>";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code='select' javaScriptEscape='true'/></option>";
    <% for (NumSubTabVb frNumTab : statusAC){%>
   		strInnerHtml = strInnerHtml + "<option value = '<%=frNumTab.getNumSubTab()%>' ><%=frNumTab.getDescription()%></option>";
	<%}%>
	strInnerHtml = strInnerHtml + " </select>";
	strInnerHtml = strInnerHtml + "<input type='hidden' name='htxtUcChngDatabasestatus" + intIndex + "' id='htxtUcChngDatabasestatus" + intIndex + "' value='0' >";
	strInnerHtml = strInnerHtml + '<input type="hidden" name="htxtUcChngNewflag' + intIndex + '" id="htxtUcChngNewflag' + intIndex + '" value="true">';
  	strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtUcChngRecordflag" + intIndex + "' id = 'htxtUcChngRecordflag" + intIndex + "'> ";
   	strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtUcChngStatus" + intIndex + "' id = 'htxtUcChngStatus" + intIndex + "' value=-1> ";
   	strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtUcChngMaker" + intIndex + "' id = 'htxtUcChngMaker" + intIndex + "'> ";
   	strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtUcChngVerifier" + intIndex + "' id = 'htxtUcChngVerifier" + intIndex + "'> ";    
   	strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtUcChngDateCreated" + intIndex + "' id = 'htxtUcChngDateCreated" + intIndex + "'> ";
   	strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtUcChngDateLastModified" + intIndex + "' id = 'htxtUcChngDateLastModified" + intIndex + "'> ";
    td6.innerHTML= strInnerHtml;
 
    strInnerHtml = "<select class='chosen-select' style='width:100%' name='lstUcChngRecordIndicator"+ intIndex + "' id='lstUcChngRecordIndicator"+ intIndex + "' onChange=\"fnChangedRecordUcChng('"+ intIndex +"',this);\" size=1>";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code='select' javaScriptEscape='true'/></option>";
     <% for (NumSubTabVb frNumTab : recordIAC){%>
	   	strInnerHtml = strInnerHtml + "<option value = '<%=frNumTab.getNumSubTab()%>' ><%=frNumTab.getDescription()%></option>";
  	<%}%>
    strInnerHtml = strInnerHtml + " </select>";
	td7.innerHTML= strInnerHtml;
    //Maker
    td8.innerHTML=  "<label type=text style='text-align:center;width: 80px;color:#000;' name='txtUcChngMaker" + intIndex + "' id='txtUcChngMaker" + intIndex + "'/>";
    //Verifier
    td9.innerHTML=   " <label type=text style='text-align:center;width: 80px;color:#000;' name='txtUcChngVerifier" + intIndex + "' id='txtUcChngVerifier" + intIndex + "' />";
   	if(aEnable == true || aEnable == "true")
    	td10.innerHTML= "<a href='#' style='cursor:hand;color:#4D6096;' class=' x-form-text x-form-field' onclick='javascript:fnViewApprovedFixedAmtChng("+intIndex+");' > <message:message code='view' /> </a>";
   	else
    	td10.innerHTML= "<a style='color: gray;'> <message:message code='view' /> </a>";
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
	if(intIndex==0){
		tableObj.getElementsByTagName('tbody')[0].appendChild(e1);
	}else{
		if($('#gridTableUCChng > tbody > tr#'+intIndex+'').length > 0){
			$('#gridTableUCChng > tbody > tr#'+intIndex+'').html(td1);
			$('#gridTableUCChng > tbody > tr#'+intIndex+'').append(td2);
			$('#gridTableUCChng > tbody > tr#'+intIndex+'').append(td3);
			$('#gridTableUCChng > tbody > tr#'+intIndex+'').append(td4);
			$('#gridTableUCChng > tbody > tr#'+intIndex+'').append(td5);
			$('#gridTableUCChng > tbody > tr#'+intIndex+'').append(td6);
			$('#gridTableUCChng > tbody > tr#'+intIndex+'').append(td7);
			$('#gridTableUCChng > tbody > tr#'+intIndex+'').append(td8);
			$('#gridTableUCChng > tbody > tr#'+intIndex+'').append(td9);
			$('#gridTableUCChng > tbody > tr#'+intIndex+'').append(td10);
		}else{
			tableObj.getElementsByTagName('tbody')[0].appendChild(e1);
		}
	}
 }
function fnExtraRecAdderUcChng(Obj){
    elename = '';
	var intidx = 0
	var check = 0;
	var intCount = document.frmAllocationUnitCost.htxtAllocationUcChng.value;
	for (intidx=intCount-1 ; intidx < intCount ; intidx++){
		check = 0;
		if(!fnDoValidateUcChng(intidx)){return false;};
	}
	intidx = intidx + 1;
    addControlsUcChng(intidx-1,false,true);
	document.frmAllocationUnitCost.htxtAllocationUcChng.value = intidx ;
	elename = "htxtUcChngRecordflag" + (intidx-1);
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

function fnDoValidateUcChng(intidx){
	UnitCostTabs.setActiveTab(1);
	if(document.getElementById('lstUcChngDataSource'+ intidx).value == "-1"){
		showAlert("<message:message code='dataSource' javaScriptEscape='true' />", "<message:message code='alertPleaseEelectValueForDataSource' javaScriptEscape='true' />", 'error', 'lstUcChngDataSource'+ intidx);		
		return false;
	}
	if(document.getElementById('lstStartMonth'+ intidx).value == "-1"){	
		showAlert("<message:message code='startMonth' javaScriptEscape='true' />", "<message:message code='alertFAChangeSequence' javaScriptEscape='true' />", 'error', 'lstStartMonth'+ intidx);		
		return false;
	}
	if(!stringHasValue(document.getElementById('txtUcChngCharge'+ intidx).value)){
		showAlert("<message:message code='ucCharge' javaScriptEscape='true' />", "<message:message code='alertUCCharge' javaScriptEscape='true' />", 'error', 'txtUcChngCharge'+ intidx);		
		return false;
	}
	if(!stringHasValue(document.getElementById('txtUcChngCurrency'+ intidx).value)){
		showAlert("<message:message code='ucCurrency' javaScriptEscape='true' />", "<message:message code='alertUCCurrency' javaScriptEscape='true' />", 'error', 'txtUcChngCurrency'+ intidx);		
		return false;
	}
    if(document.getElementById('lstAllocationUcChngStatus'+ intidx).value == -1){
    	document.getElementById('lstAllocationUcChngStatus'+ intidx).value = 0;
    	$('#lstAllocationUcChngStatus'+intidx).trigger("liszt:updated");
    }
	return true;
}
function changeAddImageUcChng(index){
	/* var Obj =  document.getElementById('imgAddCtrlUcChng'+index);
	if(Obj.style) { Obj.style.cursor = "";}
	Obj.src='images/minus.gif';
	Obj.disabled=true; */
}
function fnShowPopupFAChngCurrency(indx){
    $('#lightcontentreview').css('z-index','1010');
	$('#lightcontentreview').css('left','40%');
	$('#lightcontentreview').css('top','10%');
	fnCurrency("txtUcChngCurrency"+indx, '','<message:message code="faCurrency"/>', '0');
}
function navPageUcChng(d){
	var index = parseInt(document.getElementById("txtUcChngInternalStatus").value);
	if(index == 0)
		index = index + 1;
	index +=d;
	refreshDataProviderUcChng(index);	
}
function refreshDataProviderUcChng(start){
	disableKeyFieldsUc(false);
    if(ajx_req1){
	  	ajx_req1.abort();
   	}
	document.getElementById("txtUcChngCurrentPage").value = start;
	document.getElementById("txtUcChngInternalStatus").value = start;
	var queryString = $("form#frmAllocationUnitCost").serialize();
	fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'allocationUcChngPgnQuery.html?',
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
				 activeGrid(2);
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
<table class="display" id="gridTableUCChng" style="width: 100%; !important;">
	<thead>
	<tr>
		<th style="width:3%" class="ui-state-default" nowrap><input class=checkbox type="checkbox" name="chkAllUCChng" id="chkAllUCChng" onClick="javascript:fnSlectAllUCChng('chkAllUCChng')"/></th>
		<th style="width:12%" class="ui-state-default" nowrap><message:message code="dataSource"/>&nbsp;<font color="#FF0000">*</font></th>
        <th style="width:12%" class="ui-state-default" nowrap><message:message code="startMonth" />&nbsp;<font color="#FF0000">*</font></th>
        <th style="width:15%" class="ui-state-default" nowrap><message:message code="ucCharge" /></th>
        <th style="width:12%" class="ui-state-default" nowrap><message:message code="ucCurrency" /></th>
        <th style="width:10%" class="ui-state-default" nowrap><message:message code="status" /></th>
        <th style="width:14%" class="ui-state-default" nowrap><message:message code="recordIndicator" /></th>
        <th style="width:6%" class="ui-state-default" nowrap><message:message code="maker" /></th>
        <th style="width:6%" class="ui-state-default" nowrap><message:message code="verifier" /></th>
        <th style="width:8%" class="ui-state-default" nowrap><message:message code="review" /></th>
     </tr>
	</thead>
	<tbody></tbody>
</table>
<script type="text/javascript" >
<%if (actionType.equalsIgnoreCase("Clear") == false && allocationUcChanges.size() > 0 ){%>
	document.frmAllocationUnitCost.htxtAllocationUcChng.value = <%=allocationUcChanges.size()%>
	<%int intidx = 0;
	for(AllocationUnitCostChangesVb allocationUnitCostChangesTempVb : allocationUcChanges){
		if(intidx >0){ %> 
			<%-- changeAddImageUcChng('<%=intidx-1%>');  --%>
		<%}%>
		<%if(allocationUnitCostChangesTempVb.getRecordIndicator() == 1){
			if("S".equalsIgnoreCase(strSeverity) && !"QueryResults".equalsIgnoreCase(actionType)){%>
				addControlsUcChng(<%=intidx%>,false,false);
			<%}else{%>
				addControlsUcChng(<%=intidx%>,true,true);
			<%}%>
		<%}else{%>
			addControlsUcChng(<%=intidx%>,false,true);
		<%}
		  if(allocationUnitCostChangesTempVb.isChecked()){ %>
        	document.getElementById("chkUCChng" + <%=intidx%>).checked = true;
         <%}%>
         	document.getElementById("lstUcChngDataSource"+<%=intidx%>).value = "<%=allocationUnitCostChangesTempVb.getDataSource()%>";
			document.getElementById("lstStartMonth"+<%=intidx%>).value = "<%=allocationUnitCostChangesTempVb.getStartMonth()%>";
			document.getElementById("txtUcChngCharge"+<%=intidx%>).value = "<%=allocationUnitCostChangesTempVb.getUcCharge() %>";
			document.getElementById("txtUcChngCurrency"+<%=intidx%>).value = "<%=allocationUnitCostChangesTempVb.getUcChangeCurrency()%>";
			document.getElementById("lstAllocationUcChngStatus"+<%=intidx%>).value = "<%=allocationUnitCostChangesTempVb.getUcChangesStatus()%>";
			document.getElementById("htxtUcChngDatabasestatus"+<%=intidx%>).value = "<%=allocationUnitCostChangesTempVb.getUcChangesStatus()%>";
			document.getElementById("htxtUcChngNewflag" + <%=intidx%>).value="<%=allocationUnitCostChangesTempVb.isNewRecord()%>";
            document.getElementById("lstUcChngRecordIndicator" + <%=intidx%>).value = "<%=allocationUnitCostChangesTempVb.getRecordIndicator()%>";
     		document.getElementById("htxtUcChngDateLastModified"+<%=intidx%>).value = "<%=allocationUnitCostChangesTempVb.getDateLastModified()%>";
     		document.getElementById("txtUcChngMaker" + <%=intidx%>).innerHTML = "<%=allocationUnitCostChangesTempVb.getMaker()!=0?""+allocationUnitCostChangesTempVb.getMaker():""%>";
     		document.getElementById("txtUcChngVerifier" + <%=intidx%>).innerHTML = "<%=allocationUnitCostChangesTempVb.getVerifier()!=0?""+allocationUnitCostChangesTempVb.getVerifier():""%>";
     		document.getElementById("htxtUcChngDateCreated"+<%=intidx%>).value = "<%=allocationUnitCostChangesTempVb.getDateCreation()%>";
			document.getElementById("htxtUcChngMaker" + <%=intidx%>).value =  "<%=allocationUnitCostChangesTempVb.getMaker()!=0?""+allocationUnitCostChangesTempVb.getMaker():""%>";
			document.getElementById("htxtUcChngVerifier" + <%=intidx%>).value = "<%=allocationUnitCostChangesTempVb.getVerifier()!=0?""+allocationUnitCostChangesTempVb.getVerifier():""%>";		
	<%intidx++;
		}
	if(intUcChngRecCount < 20){
		for(intUcChngRecCount=intUcChngRecCount+1;intUcChngRecCount<21;intUcChngRecCount++){
		%>
		$('#gridTableFixedAmt > tbody').append('<tr id="<%=intUcChngRecCount-1%>" <%if(intUcChngRecCount%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>><td align="center">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td></tr>');
	<%}}
	}else {%>
		createControlsUcChng(20, addProfile);
	<%}%>

</script>
<div width="100%" id="divMakerVerifier">
	<div id="addRowGrid">
		<a href="#" title="<message:message code="addRow"/>" onclick="javascript:fnExtraRecAdderUcChng(this);" class="msgButton" style="text-decoration:none;margin:0px !important;border-radius:0px !important;"><message:message code="addRow"/></a>
	</div>
<%if (intUcChngRecCount >= 1  && "S".equalsIgnoreCase(strSeverity) && "QueryResults".equalsIgnoreCase(actionType)){%>
 	<hr id="hrcol">
 	<table style="font-family:Arial;font-weight:bold;font-size:12px;" border="0" width="100%" cellspacing=0 >
   	<tr>
    	<td width="90%" style="visibility: visible;color:#000;" >&nbsp;&nbsp;
     	<message:message code="displayingRecords" /> <%=ucChngPgnDisplayMsg%> <message:message code="to" /> <%=ucChngPgnDisplayMsgTot%> <message:message code="of" /> <%=ucChngRowsCount%>
    	</td>
    	<%if(ucChangesIndex > 1){%>
    		<td width="100" class="rgt" style="visibility:visible; cursor: pointer;" >
    		<img id = "imgprevious" onclick="navPageUcChng(-1)" src="images/prev_on.gif" title="<message:message code="clickToMovePrevious" />" style="cursor:hand;">
    		</td>
    	<%}else{%>
    		<td width="100" class="rgt" style="visibility:visible;" >
    		<img id = "imgprevious" onclick="" src="images/prev_off.gif" title="" >
    		</td>
    	<%}if ((ucChangesIndex * pageSize) < ucChangesTotalRows){%>
    		<td width="100" class="left" style="visibility:visible; cursor: pointer;" >
    		<img id = "imgprevious" onclick="navPageUcChng(1);" src="images/next_on.gif" title="<message:message code="clickToMoveNext" />" style="cursor:hand;">
    		</td>
    	<%}else{%>
    		<td width="100" class="left" style="visibility:visible;" >
    		<img id = "imgprevious" onclick="" src="images/next_off.gif" title="" >
    		</td>
    	<%}if (intUcChngRecCount > intDisplaySize)
    		intUcChngRecCount = intDisplaySize ;%>
   </tr>
 </table>
<%}%>
</div>
<style type="text/css">
	#gridTableUCChng > tbody > tr > td > .chosen-container-single .chosen-single div b{
  		display:none;
	}
  </style>