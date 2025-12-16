<%@page import="com.vision.vb.AllocationVarKeySbusVb"%>
<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.vb.AllocationVarKeySbusVb"%>
<%	/* JSP Variables Initialisation */
	AllocationVarKeySbusVb voBSbusVb = null;
	AllocationVarKeySbusVb vObjSbuPend = null;
%>
<script>
window.history.forward(-1);
var validateChilds=false;
function fnChangedRecordVarSbu(intRecordno){
	document.getElementById("chkVarSbu"+intRecordno).checked = true;
}
function fnSlectAllVarSbu(chkAllSbu){
	var intCount = document.frmAllocationVariableKeys.htxtAllocationVarSbus.value;
	if(document.getElementById("chkVarSbuAll").checked == true){
	 	for (intidx=0 ; intidx < intCount ; intidx++){
	 		document.getElementById("chkVarSbu"+intidx).checked = true;
	 		}
 	}else{
	 	for (intidx=0 ; intidx < intCount ; intidx++){
	 		document.getElementById("chkVarSbu"+intidx).checked = false;
	 		}
 	}	
 }
function createControlsVarSbu(intVal){
    for(intIndex = 0; intIndex < intVal; intIndex++){
	    if(intIndex==0){
	    	addControlsVarSbu(intIndex,false,true);
	    }else{
	    	 var cls="row2";
	         if(intIndex%2 ==0){
	             cls="row1";
	         }
			$('#gridTableVarSbu > tbody').append('<tr id="'+intIndex+'" class="'+cls+'"><td align="left">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td></tr>');
	    }
	}
}
function addControlsVarSbu(intIndex,aEnable,enableAddRow){
	var strInnerHtml = "";
    var tableObj = document.getElementById("gridTableVarSbu");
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

   	 td1.innerHTML= " <input class=checkbox type=checkbox name='chkVarSbu" + intIndex + "' id='chkVarSbu" + intIndex + "'>";   

    strInnerHtml = " <input class=' x-form-text x-form-field' type=text name='txtVarSbuSequence" + intIndex + "' id='txtVarSbuSequence" + intIndex + "' onkeypress='return blockNonNumbers(this, event, false, false);' style='color:#000 !important;text-align: right;width:95%;margin-bottom:0px' maxlength=6 size=11  onBlur='fnChangedRecordVarSbu("+ intIndex +");' >";
    strInnerHtml = strInnerHtml + '<input type="hidden" name="htxtnewflagSbu'+ intIndex + '" value="true">';
    td2.innerHTML= strInnerHtml;

    strInnerHtml = "<select class='chosen-select' style='width:100%' name='lstVarVisionSbu" + intIndex + "' id='lstVarVisionSbu" + intIndex + "'  onChange=fnChangedRecordVarSbu("+ intIndex +"); size=1 >";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code='select' javaScriptEscape='true'/></option>";
    <% for (AlphaSubTabVb alphaSubTabVb : visionSbuAC){%>
		strInnerHtml = strInnerHtml + "<option value = '<%=alphaSubTabVb.getAlphaSubTab()%>' ><%=alphaSubTabVb.getDescription()%></option>";
	<%}%>
	strInnerHtml = strInnerHtml + " </select>";
    td3.innerHTML= strInnerHtml;

    strInnerHtml = "<select class='chosen-select' style='width:100%' name='lstAllocationVarSbuStatus"+ intIndex + "'  id='lstAllocationVarSbuStatus"+ intIndex + "' onChange=\"fnChangedRecordVarSbu('"+ intIndex +"',this);\" size=1>";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code='select' javaScriptEscape='true'/></option>";
    <% for (NumSubTabVb frNumTab : statusAC){%>
   		strInnerHtml = strInnerHtml + "<option value = '<%=frNumTab.getNumSubTab()%>' ><%=frNumTab.getDescription()%></option>";
	<%}%>
	strInnerHtml = strInnerHtml + " </select>";
	strInnerHtml = strInnerHtml + " <input type='hidden' name='htxtVarSbuDatabasestatus" + intIndex + "' id='htxtVarSbuDatabasestatus" + intIndex + "' value='0' >";
	strInnerHtml = strInnerHtml + '<input type="hidden" name="htxtVarSbuNewflag' + intIndex + '" id="htxtVarSbuNewflag' + intIndex + '" value="true">';
    td4.innerHTML= strInnerHtml;
     //Record Indicator 
    strInnerHtml = "<select class='chosen-select' style='width:100%' name='lstVarSbuRecordIndicator"+ intIndex + "' id='lstVarSbuRecordIndicator"+ intIndex + "' onChange=\"fnChangedRecordVarSbu('"+ intIndex +"',this);\" size=1>";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code='select' javaScriptEscape='true'/></option>";
     <% for (NumSubTabVb frNumTab : recordIAC){%>
	   	strInnerHtml = strInnerHtml + "<option value = '<%=frNumTab.getNumSubTab()%>' ><%=frNumTab.getDescription()%></option>";
  	<%}%>
    strInnerHtml = strInnerHtml + " </select>";
    strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtSbuRecordflag" + intIndex + "' id = 'htxtSbuRecordflag" + intIndex + "'> ";
   	strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtSbuStatus" + intIndex + "' id = 'htxtSbuStatus" + intIndex + "' value=-1> ";
   	strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtVarSbuMaker" + intIndex + "' id = 'htxtVarSbuMaker" + intIndex + "'> ";
   	strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtVarSbuVerifier" + intIndex + "' id = 'htxtVarSbuVerifier" + intIndex + "'> ";    
   	strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtVarSbuDateCreated" + intIndex + "' id = 'htxtVarSbuDateCreated" + intIndex + "'> ";
   	strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtVarSbuDateLastModified" + intIndex + "' id = 'htxtVarSbuDateLastModified" + intIndex + "'> ";
	td5.innerHTML= strInnerHtml;
    //Maker
    td6.innerHTML=  "<label type=text style='text-align:center;width: 80px;color:#000;' name='txtVarSbuMaker" + intIndex + "' id='txtVarSbuMaker" + intIndex + "'/>";
    //Verifier
    td7.innerHTML=   " <label type=text style='text-align:center;width: 80px;color:#000;' name='txtVarSbuVerifier" + intIndex + "' id='txtVarSbuVerifier" + intIndex + "' />";
   	if(aEnable == true || aEnable == "true")
    	td8.innerHTML= "<a href='#'  style='cursor:hand;color:#4D6096;' class=' x-form-text x-form-field' onclick='javascript:fnViewApprovedVarSbu("+intIndex+");' > <message:message code='view' /> </a>";
   	else
    	td8.innerHTML= "<a style='color: gray;'> <message:message code='view' /> </a>";
    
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
		if($('#gridTableVarSbu > tbody > tr#'+intIndex+'').length > 0){
			$('#gridTableVarSbu > tbody > tr#'+intIndex+'').html(td1);
			$('#gridTableVarSbu > tbody > tr#'+intIndex+'').append(td2);
			$('#gridTableVarSbu > tbody > tr#'+intIndex+'').append(td3);
			$('#gridTableVarSbu > tbody > tr#'+intIndex+'').append(td4);
			$('#gridTableVarSbu > tbody > tr#'+intIndex+'').append(td5);
			$('#gridTableVarSbu > tbody > tr#'+intIndex+'').append(td6);
			$('#gridTableVarSbu > tbody > tr#'+intIndex+'').append(td7);
			$('#gridTableVarSbu > tbody > tr#'+intIndex+'').append(td8);
		}else{
			tableObj.getElementsByTagName('tbody')[0].appendChild(e1);
		}
	}
 }
function fnExtraRecAdderSbus(Obj){
    elename = '';
	var intidx = 0
	var check = 0;
	var intCount = document.frmAllocationVariableKeys.htxtAllocationVarSbus.value;
	for (intidx=intCount-1 ; intidx < intCount ; intidx++){
		check = 0;
		if(!fnDoValidateVarSbu(intidx)){return false;};
	}
	intidx = intidx + 1;
    addControlsVarSbu(intidx-1,false,true);
	document.frmAllocationVariableKeys.htxtAllocationVarSbus.value = intidx ;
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
			buildScheduleDetailsDataT.fnAdjustColumnSizing(false);
			var t = setTimeout(function () { buildScheduleDetailsDataT.fnAdjustColumnSizing(false);}, 100);
}
function fnDoValidateVarSbu(intidx){
	varKeyTabs.setActiveTab(1);
	if(!stringHasValue(document.getElementById('txtVarSbuSequence'+ intidx).value)){
		showAlert("<message:message code='sequence' javaScriptEscape='true' />", "<message:message code='alertSBUSequence' javaScriptEscape='true' />", 'error', 'txtVarSbuSequence'+ intidx);		
		return false;
	}
	if(document.getElementById('lstVarVisionSbu'+ intidx).value == '-1'){
		showAlert("<message:message code='visionSBU' javaScriptEscape='true' />", "<message:message code='alertVisionSBU' javaScriptEscape='true' />", 'error', 'lstVarVisionSbu'+ intidx);		
		return false;
	}
    if(document.getElementById('lstAllocationVarSbuStatus'+ intidx).value == -1){
    	document.getElementById('lstAllocationVarSbuStatus'+ intidx).value = 0;
    }
	return true;
}
function changeAddImageVarSbu(index){
	/* var Obj =  document.getElementById('imgAddCtrlVarSbu'+index);
	if(Obj.style) { Obj.style.cursor = "";}
	Obj.src='images/minus.gif';
	Obj.disabled=true; */
}
function navPageSbu(d){
	var index = parseInt(document.getElementById("txtVarSbuInternalStatus").value);
	if(index == 0)
		index = index + 1;
	index +=d;
	refreshDataProviderVarSbu(index);	
}
function refreshDataProviderVarSbu(start){
	disableKeyFieldsVarKeys(false);
	showProgressBar();
    if(ajx_req1){
	  	ajx_req1.abort();
   	}
	document.getElementById("txtVarSbuCurrentPage").value = start;
	document.getElementById("txtVarSbuInternalStatus").value = start;
    var queryString = $("form#frmAllocationVariableKeys").serialize();
    
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'allocationVarSbusPgnQuery.html?',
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
<table class="display" id="gridTableVarSbu" style="width: 100%; !important;">
	<thead>
	<tr>
	<th style="width:7%" class="ui-state-default" nowrap><input class=checkbox type="checkbox" name="chkVarSbuAll" id="chkVarSbuAll" onClick="javascript:fnSlectAllVarSbu('chkVarSbuAll')"/></th>
		<th style="width:12%" class="ui-state-default" nowrap><message:message code="sequence"/>&nbsp;<font color="#FF0000">*</font></th>
        <th style="width:23%" class="ui-state-default" nowrap><message:message code="visionSBU" /></th>
        <th style="width:12%" class="ui-state-default" nowrap><message:message code="status" /></th>
        <th style="width:15%" class="ui-state-default" nowrap><message:message code="recordIndicator" /></th>
        <th style="width:8%" class="ui-state-default" nowrap><message:message code="maker" /></th>
        <th style="width:8%" class="ui-state-default" nowrap><message:message code="verifier" /></th>
        <th style="width:15%" class="ui-state-default" nowrap><message:message code="review" /></th>
     </tr>
	</thead>
	<tbody></tbody>
</table>
<script type="text/javascript" >
<%if (actionType.equalsIgnoreCase("Clear") == false && allocationVarSbus.size() > 0 ){%>
	document.frmAllocationVariableKeys.htxtAllocationVarSbus.value = <%=allocationVarSbus.size()%>
	<%int intidx = 0;
	for(AllocationVarKeySbusVb allocationSbusTempVb : allocationVarSbus){
		if(intidx >0){ %> 
			changeAddImageVarSbu('<%=intidx-1%>'); 
		<%}%>
		<%if(allocationSbusTempVb.getRecordIndicator() == 1){
			if("S".equalsIgnoreCase(strSeverity) && !"QueryResults".equalsIgnoreCase(actionType)){%>
				addControlsVarSbu(<%=intidx%>,false,false);
			<%}else{%>
				addControlsVarSbu(<%=intidx%>,true,true);
			<%}%>
		<%}else{%>
			addControlsVarSbu(<%=intidx%>,false,true);
		<%}
		  if(allocationSbusTempVb.isChecked()){ %>
        	document.getElementById("chkVarSbu" + <%=intidx%>).checked = true;
         <%}%>
			document.getElementById("txtVarSbuSequence"+<%=intidx%>).value = "<%=allocationSbusTempVb.getVkSbuSequence() %>";			
			document.getElementById("lstVarVisionSbu"+<%=intidx%>).value = "<%=allocationSbusTempVb.getVisionSbu()%>";
			document.getElementById("lstAllocationVarSbuStatus"+<%=intidx%>).value = "<%=allocationSbusTempVb.getVkSbuStatus()%>";
			document.getElementById("htxtVarSbuDatabasestatus"+<%=intidx%>).value = "<%=allocationSbusTempVb.getVkSbuStatus()%>";
			document.getElementById("htxtVarSbuNewflag" + <%=intidx%>).value="<%=allocationSbusTempVb.isNewRecord()%>";
            document.getElementById("lstVarSbuRecordIndicator" + <%=intidx%>).value = "<%=allocationSbusTempVb.getRecordIndicator()%>";
     		document.getElementById("htxtVarSbuDateLastModified"+<%=intidx%>).value = "<%=allocationSbusTempVb.getDateLastModified()%>";
     		document.getElementById("txtVarSbuMaker" + <%=intidx%>).innerHTML = "<%=allocationSbusTempVb.getMaker()!=0?""+allocationSbusTempVb.getMaker():""%>";
     		document.getElementById("txtVarSbuVerifier" + <%=intidx%>).innerHTML = "<%=allocationSbusTempVb.getVerifier()!=0?""+allocationSbusTempVb.getVerifier():""%>";
     		document.getElementById("htxtVarSbuDateCreated"+<%=intidx%>).value = "<%=allocationSbusTempVb.getDateCreation()%>";
			document.getElementById("htxtVarSbuMaker" + <%=intidx%>).value =  "<%=allocationSbusTempVb.getMaker()!=0?""+allocationSbusTempVb.getMaker():""%>";
			document.getElementById("htxtVarSbuVerifier" + <%=intidx%>).value = "<%=allocationSbusTempVb.getVerifier()!=0?""+allocationSbusTempVb.getVerifier():""%>";		
	<%intidx++;
	}
	if(intVarSbuRecCount < 20){
		for(intVarSbuRecCount=intVarSbuRecCount+1;intVarSbuRecCount<21;intVarSbuRecCount++){
		%>
		$('#gridTableVarSbu > tbody').append('<tr id="<%=intVarSbuRecCount-1%>" <%if(intVarSbuRecCount%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>><td align="center">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td></tr>');
	<%}}
	}else {%>
	createControlsVarSbu(20, addProfile);
	<%}%>
	
</script>
<div width="100%" id="divMakerVerifier">
	<div id="addRowGrid">
		<a href="#" title="Add Row" onclick="javascript:fnExtraRecAdderSbus(this);" class="msgButton" style="text-decoration:none;margin:0px !important;border-radius:0px !important;"><message:message code="addRow"/></a>
	</div>
<%if (intVarSbuRecCount >= 1  && "S".equalsIgnoreCase(strSeverity) && "QueryResults".equalsIgnoreCase(actionType)){%>
 	<hr id="hrcol">
 	<table style="font-family:Arial;font-weight:bold;font-size:12px;" border="0" width="100%" cellspacing=0 >
   	<tr>
    	<td width="90%" style="visibility: visible;color:#000;" >&nbsp;&nbsp;
     	<message:message code="displayingRecords" /> <%=varSbuPgnDisplayMsg%>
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
    	<%}if (intVarSbuRecCount > intDisplaySize)
    		intVarSbuRecCount = intDisplaySize ;%>
   </tr>
 </table>
<%}%>
</div>
<style type="text/css">
	#gridTableVarSbu > tbody > tr > td > .chosen-container-single .chosen-single div b{
  		display:none;
	}
  </style>