<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.vb.AllocationVarKeyOucsVb"%>
<%	/* JSP Variables Initialisation */
AllocationVarKeyOucsVb voBOucsVb = null;
AllocationVarKeyOucsVb vObjOucPend = null;
%>
<script>
window.history.forward(-1);
var validateChilds=false;
function fnChangedRecordVarOuc(intRecordno){
	document.getElementById("chkVarOuc"+intRecordno).checked = true;
}
function fnSlectAllVarOuc(chkAllOuc){
	var intCount = document.frmAllocationVariableKeys.htxtAllocationVarOucs.value;
	if(document.getElementById("chkAllVarOuc").checked == true){
	 	for (intidx=0 ; intidx < intCount ; intidx++){
	 		document.getElementById("chkVarOuc"+intidx).checked = true;
	 		}
 	}else{
	 	for (intidx=0 ; intidx < intCount ; intidx++){
	 		document.getElementById("chkVarOuc"+intidx).checked = false;
	 		}
 	}	
 }
function createControlsVarOuc(intVal){
    for(intIndex = 0; intIndex < intVal; intIndex++){
        if(intIndex==0){
        	addControlsVarOuc(intIndex,false,true);
        }else{
        	 var cls="row2";
             if(intIndex%2 ==0){
                 cls="row1";
             }
			$('#gridTableVarOuc > tbody').append('<tr id="'+intIndex+'" class="'+cls+'"><td align="center">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td></tr>');
        }
    }
}
function addControlsVarOuc(intIndex,aEnable,enableAddRow){
	var strInnerHtml = "";
    var tableObj = document.getElementById("gridTableVarOuc");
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
    td1.innerHTML= " <input class=checkbox type=checkbox name='chkVarOuc" + intIndex + "' id='chkVarOuc" + intIndex + "'>";   
    //Ouc Sequence
    strInnerHtml = " <input class=' x-form-text x-form-field' type=text name='txtVarOucSequence" + intIndex + "' id='txtVarOucSequence" + intIndex + "' onKeyPress='return blockNonNumbers(this, event, false, false)' style='color:#000 !important;text-align: right;width:94%' maxlength=6 size=11  onBlur='fnChangedRecordVarOuc("+ intIndex +");' >";
    strInnerHtml = strInnerHtml + '<input type="hidden" name="htxtnewflagOuc'+ intIndex + '" value="true">';
    td2.innerHTML= strInnerHtml;
    //Attribtue Level
    strInnerHtml = " <select class='chosen-select' style='width:100%' name='lstVarOucAttributeLevel" + intIndex + "' id='lstVarOucAttributeLevel" + intIndex + "'  onChange=fnChangedRecordVarOuc("+ intIndex +"); size=1 >";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code='select' javaScriptEscape='true'/></option>";
    <% for (AlphaSubTabVb alphaSubTabVb : oucAttributeLevelAC){%>
		strInnerHtml = strInnerHtml + "<option value = '<%=alphaSubTabVb.getAlphaSubTab()%>' ><%=alphaSubTabVb.getDescription()%></option>";
	<%}%>
	strInnerHtml = strInnerHtml + " </select>";
    td3.innerHTML= strInnerHtml;

    strInnerHtml = " <input class=' x-form-text x-form-field' type=text name='txtVarStartOuc" + intIndex + "' id='txtVarStartOuc" + intIndex + "' onkeyup='return fnEnterAlphaNumber(event, this);' onkeypress='return fnEnterAlphaNumber(event, this);' style='text-transform: uppercase;width:80%'  maxlength=10 size=17  onBlur='fnEnterAlphaNumber(event, this);fnChangedRecordVarOuc("+ intIndex +");' >";
    strInnerHtml = strInnerHtml+"&nbsp;<img src='images/nav_screen_23.png' class='magimg' id='magnifUser"+intIndex+"' onClick='fnShowPopupVarOUCStart(" + intIndex + ")' width='17' height='16' style='cursor:hand;' >"; 
    td4.innerHTML = strInnerHtml;    

     strInnerHtml = " <input class=' x-form-text x-form-field' type=text name='txtVarEndOuc" + intIndex + "' id='txtVarEndOuc" + intIndex + "' onkeyup='return fnEnterAlphaNumber(event, this);' onkeypress='return fnEnterAlphaNumber(event, this);' style='text-transform: uppercase;width:80%' maxlength=10 size=17  onBlur='fnEnterAlphaNumber(event, this);fnChangedRecordVarOuc("+ intIndex +");' >";
    strInnerHtml = strInnerHtml+"&nbsp;<img src='images/nav_screen_23.png' id='magnifUser"+intIndex+"' class='magimg' onClick='fnShowPopupVarOUCEnd(" + intIndex + ")' width='17' height='16' style='cursor:hand;' >";
    td5.innerHTML = strInnerHtml;
    //Product Attribute Status
    strInnerHtml = "<select class='chosen-select' style='width:100%' name='lstAllocationVarOucStatus"+ intIndex + "'  id='lstAllocationVarOucStatus"+ intIndex + "' onChange=\"fnChangedRecordVarOuc('"+ intIndex +"',this);\" size=1>";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code='select' javaScriptEscape='true'/></option>";
    <% for (NumSubTabVb frNumTab : statusAC){%>
   		strInnerHtml = strInnerHtml + "<option value = '<%=frNumTab.getNumSubTab()%>' ><%=frNumTab.getDescription()%></option>";
	<%}%>
    strInnerHtml = strInnerHtml + " </select>";
	strInnerHtml = strInnerHtml + " <input type='hidden' name='htxtVarOucDatabasestatus" + intIndex + "' id='htxtVarOucDatabasestatus" + intIndex + "' value='0' >";
	strInnerHtml = strInnerHtml + '<input type="hidden" name="htxtVarOucNewflag' + intIndex + '" id="htxtVarOucNewflag' + intIndex + '" value="true">';
    td6.innerHTML= strInnerHtml;
     //Record Indicator 
    strInnerHtml = "<select class='chosen-select' style='width:100%' name='lstVarOucRecordIndicator"+ intIndex + "' id='lstVarOucRecordIndicator"+ intIndex + "' onChange=\"fnChangedRecordVarOuc('"+ intIndex +"',this);\" size=1>";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code='select' javaScriptEscape='true'/></option>";
     <% for (NumSubTabVb frNumTab : recordIAC){%>
	   	strInnerHtml = strInnerHtml + "<option value = '<%=frNumTab.getNumSubTab()%>' ><%=frNumTab.getDescription()%></option>";
  	<%}%>
    strInnerHtml = strInnerHtml + " </select>";
	strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtVarOucRecordflag" + intIndex + "' id = 'htxtVarOucRecordflag" + intIndex + "'> ";
   	strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtVarOucStatus" + intIndex + "' id = 'htxtVarOucStatus" + intIndex + "' value=-1> ";
   	strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtVarOucMaker" + intIndex + "' id = 'htxtVarOucMaker" + intIndex + "'> ";
   	strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtVarOucVerifier" + intIndex + "' id = 'htxtVarOucVerifier" + intIndex + "'> ";    
   	strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtVarOucDateCreated" + intIndex + "' id = 'htxtVarOucDateCreated" + intIndex + "'> ";
   	strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtVarOucDateLastModified" + intIndex + "' id = 'htxtVarOucDateLastModified" + intIndex + "'> ";
	td7.innerHTML= strInnerHtml;
    //Maker
    td8.innerHTML=  "<label type=text style='text-align:center;width: 80px;color:#000;' name='txtVarOucMaker" + intIndex + "' id='txtVarOucMaker" + intIndex + "'/>";
    //Verifier
    td9.innerHTML=   " <label type=text style='text-align:center;width: 80px;color:#000;' name='txtVarOucVerifier" + intIndex + "' id='txtVarOucVerifier" + intIndex + "' />";
   	if(aEnable == true || aEnable == "true")
    	td10.innerHTML= "<a href='#'  style='cursor:hand;color:#4D6096;' class=' x-form-text x-form-field' onclick='javascript:fnViewApprovedVarOuc("+intIndex+");' > <message:message code='view' /> </a>";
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
		if($('#gridTableVarOuc > tbody > tr#'+intIndex+'').length > 0){
			$('#gridTableVarOuc > tbody > tr#'+intIndex+'').html(td1);
			$('#gridTableVarOuc > tbody > tr#'+intIndex+'').append(td2);
			$('#gridTableVarOuc > tbody > tr#'+intIndex+'').append(td3);
			$('#gridTableVarOuc > tbody > tr#'+intIndex+'').append(td4);
			$('#gridTableVarOuc > tbody > tr#'+intIndex+'').append(td5);
			$('#gridTableVarOuc > tbody > tr#'+intIndex+'').append(td6);
			$('#gridTableVarOuc > tbody > tr#'+intIndex+'').append(td7);
			$('#gridTableVarOuc > tbody > tr#'+intIndex+'').append(td8);
			$('#gridTableVarOuc > tbody > tr#'+intIndex+'').append(td9);
			$('#gridTableVarOuc > tbody > tr#'+intIndex+'').append(td10);
		}else{
			tableObj.getElementsByTagName('tbody')[0].appendChild(e1);
		}
	}
 }
function fnExtraRecAdderVarOucs(Obj){
    elename = '';
	var intidx = 0
	var check = 0;
	var intCount = document.frmAllocationVariableKeys.htxtAllocationVarOucs.value;
	for (intidx=intCount-1 ; intidx < intCount ; intidx++){
		check = 0;
		if(!fnDoValidateVarOuc(intidx)){return false;};
	}
    intidx = intidx + 1;
    addControlsVarOuc(intidx-1,false,true);
	document.frmAllocationVariableKeys.htxtAllocationVarOucs.value = intidx ;
	elename = "htxtVarOucRecordflag" + (intidx-1);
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
function fnDoValidateVarOuc(intidx){
	varKeyTabs.setActiveTab(0);
	if(!stringHasValue(document.getElementById('txtVarOucSequence'+ intidx).value)){
		showAlert("<message:message code='sequence' javaScriptEscape='true' />", "<message:message code='alertOUCSequence' javaScriptEscape='true' />", 'error', 'txtVarOucSequence'+ intidx);		
		return false;
	}
	if(document.getElementById('lstVarOucAttributeLevel'+ intidx).value == '-1'){
		showAlert("<message:message code='oucAttributeLevel' javaScriptEscape='true' />", "<message:message code='alertOucAttributeLevel' javaScriptEscape='true' />", 'error', 'lstVarOucAttributeLevel'+ intidx);		
		return false;
	}
	if(!stringHasValue(document.getElementById('txtVarStartOuc'+ intidx).value)){
		showAlert("<message:message code='startOUC' javaScriptEscape='true' />", "<message:message code='alertStartOUC' javaScriptEscape='true' />", 'error', 'txtVarStartOuc'+ intidx);		
		return false;
	}
	if(!stringHasValue(document.getElementById('txtVarEndOuc'+ intidx).value)){
		showAlert("<message:message code='endOUC' javaScriptEscape='true' />", "<message:message code='alertEndOUC' javaScriptEscape='true' />", 'error', 'txtVarEndOuc'+ intidx);		
		return false;
	}
    if(document.getElementById('lstAllocationVarOucStatus'+ intidx).value == -1){
    	document.getElementById('lstAllocationVarOucStatus'+ intidx).value = 0;
    }
	return true;
}
function changeAddImageVarOuc(index){
/* 	var Obj =  document.getElementById('imgAddCtrlVarOuc'+index);
	if(Obj.style) { Obj.style.cursor = "";}
	Obj.src='images/minus.gif';
	Obj.disabled=true; */
}
function fnShowPopupVarOUCStart(indx){
	var oucLevel = document.getElementById("lstVarOucAttributeLevel"+indx);
	if(oucLevel.value == "-1"){
		showAlert("<message:message code='oucAttributeLevel' javaScriptEscape='true' />", "<message:message code='alertOucAttributeLevel' javaScriptEscape='true' />", 'error', 'lstVarOucAttributeLevel'+indx);
		return;
	}
    $('#lightcontentreview').css('z-index','1010');
	$('#lightcontentreview').css('left','30%');
	$('#lightcontentreview').css('top','10%');   	
	if(oucLevel.value != "0")
		pop1 = fnOucAttribute("txtVarStartOuc"+indx, '',oucLevel.value,'<message:message code="startOUC"/>');
	else
		pop1 = fnVisionVarOucLocal("txtVarStartOuc"+indx, '<message:message code="startOUC"/>');
}
function fnShowPopupVarOUCEnd(indx){
	var oucLevel = document.getElementById("lstVarOucAttributeLevel"+indx);
	if(oucLevel.value == "-1"){
		showAlert("<message:message code='oucAttributeLevel' javaScriptEscape='true' />", "<message:message code='alertOucAttributeLevel' javaScriptEscape='true' />", 'error', 'lstVarOucAttributeLevel'+indx);
		return;
	}
    $('#lightcontentreview').css('z-index','1010');
	$('#lightcontentreview').css('left','30%');
	$('#lightcontentreview').css('top','10%');
	if(oucLevel.value != "0")
		pop1 = fnOucAttribute("txtVarEndOuc"+indx, '',oucLevel.value,'<message:message code="endOUC"/>');
	else
		pop1 = fnVisionVarOucLocal("txtVarEndOuc"+indx, '<message:message code="endOUC"/>');
}
function navPageVarOuc(d){
	var index = parseInt(document.getElementById("txtVarOucInternalStatus").value);
	if(index == 0)
		index = index + 1;
	index +=d;
	refreshDataProviderVarOuc(index);	
}
function refreshDataProviderVarOuc(start){
	disableKeyFieldsVarKeys(false);
    if(ajx_req1){
	  	ajx_req1.abort();
   	}
	document.getElementById("txtVarOucCurrentPage").value = start;
	document.getElementById("txtVarOucInternalStatus").value = start;
     var queryString = $("form#frmAllocationVariableKeys").serialize();
     
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'allocationVarOucsPgnQuery.html?',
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
			 		 activeGrid(1);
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
function fnVisionVarOucLocal(txtVisionOuc, title){
	var query = "SELECT VISION_OUC, OUC_DESCRIPTION FROM OUC_CODES WHERE OUC_STATUS = 0";
	var visionOuc = document.getElementById(txtVisionOuc).value;		
	if(stringHasValue(visionOuc)){
		query =  query+" AND VISION_OUC LIKE ___"+visionOuc+"---! ";
	}
	query = query + " ORDER BY VISION_OUC";
	fnQueryString(txtVisionOuc, '', '', "<message:message code='visionOUC'/>", "<message:message code='description'/>", '', title, query, 0);
}
</script>
<table class="display" id="gridTableVarOuc" style="width: 100%; !important;">
	<thead>
	<tr>
		<th style="width:3%" class="ui-state-default" nowrap><input class=checkbox type="checkbox" name="chkAllVarOuc" id="chkAllVarOuc" onClick="javascript:fnSlectAllVarOuc('chkAllVarOuc')"/></th>
		<th style="width:7%" class="ui-state-default" nowrap><message:message code="sequence"/>&nbsp;<font color="#FF0000">*</font></th>
        <th style="width:15%" class="ui-state-default" nowrap><message:message code="attributeLevel" /></th>
        <th style="width:15%" class="ui-state-default" nowrap><message:message code="startOUC" /></th>
        <th style="width:15%" class="ui-state-default" nowrap><message:message code="endOUC" /></th>
        <th style="width:10%" class="ui-state-default" nowrap><message:message code="status" /></th>
        <th style="width:15%" class="ui-state-default" nowrap><message:message code="recordIndicator" /></th>
        <th style="width:6%" class="ui-state-default" nowrap><message:message code="maker" /></th>
        <th style="width:6%" class="ui-state-default" nowrap><message:message code="verifier" /></th>
        <th style="width:8%" class="ui-state-default" nowrap><message:message code="review" /></th>
     </tr>
	</thead>
	<tbody></tbody>
</table>
<script type="text/javascript" >
<%if (actionType.equalsIgnoreCase("Clear") == false && allocationVarOucs.size() > 0 ){%>
	document.frmAllocationVariableKeys.htxtAllocationVarOucs.value = <%=allocationVarOucs.size()%>
	<%int intidx = 0;
	for(AllocationVarKeyOucsVb allocationOucsTempVb : allocationVarOucs){
		if(intidx >0){ %> 
			<%-- changeAddImageVarOuc('<%=intidx-1%>');  --%>
		<%}%>
		<%if(allocationOucsTempVb.getRecordIndicator() == 1){
			if("S".equalsIgnoreCase(strSeverity) && !"QueryResults".equalsIgnoreCase(actionType)){%>
				addControlsVarOuc(<%=intidx%>,false,false);
			<%}else{%>
				addControlsVarOuc(<%=intidx%>,true,true);
			<%}%>
		<%}else{%>
			addControlsVarOuc(<%=intidx%>,false,true);
		<%}
		  if(allocationOucsTempVb.isChecked()){ %>
        	document.getElementById("chkVarOuc" + <%=intidx%>).checked = true;
         <%}%>
			document.getElementById("txtVarOucSequence"+<%=intidx%>).value = "<%=allocationOucsTempVb.getVkOucSequence() %>";			
			document.getElementById("lstVarOucAttributeLevel"+<%=intidx%>).value = "<%=allocationOucsTempVb.getOucAttributeLevel()%>";
			document.getElementById("txtVarStartOuc"+<%=intidx%>).value = "<%=allocationOucsTempVb.getStartVkOuc()%>";
			document.getElementById("txtVarEndOuc"+<%=intidx%>).value = "<%=allocationOucsTempVb.getEndVkOuc()%>";
			document.getElementById("lstAllocationVarOucStatus"+<%=intidx%>).value = "<%=allocationOucsTempVb.getVkOucStatus()%>";
			document.getElementById("htxtVarOucDatabasestatus"+<%=intidx%>).value = "<%=allocationOucsTempVb.getVkOucStatus()%>";
			document.getElementById("htxtVarOucNewflag" + <%=intidx%>).value="<%=allocationOucsTempVb.isNewRecord()%>";
            document.getElementById("lstVarOucRecordIndicator" + <%=intidx%>).value = "<%=allocationOucsTempVb.getRecordIndicator()%>";
     		document.getElementById("htxtVarOucDateLastModified"+<%=intidx%>).value = "<%=allocationOucsTempVb.getDateLastModified()%>";
     		document.getElementById("txtVarOucMaker" + <%=intidx%>).innerHTML = "<%=allocationOucsTempVb.getMaker()!=0?""+allocationOucsTempVb.getMaker():""%>";
     		document.getElementById("txtVarOucVerifier" + <%=intidx%>).innerHTML = "<%=allocationOucsTempVb.getVerifier()!=0?""+allocationOucsTempVb.getVerifier():""%>";
     		document.getElementById("htxtVarOucDateCreated"+<%=intidx%>).value = "<%=allocationOucsTempVb.getDateCreation()%>";
			document.getElementById("htxtVarOucMaker" + <%=intidx%>).value =  "<%=allocationOucsTempVb.getMaker()!=0?""+allocationOucsTempVb.getMaker():""%>";
			document.getElementById("htxtVarOucVerifier" + <%=intidx%>).value = "<%=allocationOucsTempVb.getVerifier()!=0?""+allocationOucsTempVb.getVerifier():""%>";		
	<%intidx++;
	}
	if(intVarOucRecCount < 20){
		for(intVarOucRecCount=intVarOucRecCount+1;intVarOucRecCount<21;intVarOucRecCount++){
		%>
		$('#gridTableVarOuc > tbody').append('<tr id="<%=intVarOucRecCount-1%>" <%if(intVarOucRecCount%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>><td align="center">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td></tr>');
	<%}}
}else {%>
createControlsVarOuc(20, addProfile);
<%}%>

</script>
<div width="100%" id="divMakerVerifier">
	<div id="addRowGrid">
		<a href="#" title="Add Row" onclick="javascript:fnExtraRecAdderVarOucs(this);" class="msgButton" style="text-decoration:none;margin:0px !important;border-radius:0px !important;"><message:message code="addRow"/></a>
	</div>
<%if (intVarOucRecCount >= 1  && "S".equalsIgnoreCase(strSeverity) && "QueryResults".equalsIgnoreCase(actionType)){%>
 	<hr id="hrcol">
 	<table style="font-family:Arial;font-weight:bold;font-size:12px;" border="0" width="100%" cellspacing=0 >
   	<tr>
    	<td width="90%" style="visibility: visible;color:#000;" >&nbsp;&nbsp;
     	<message:message code="displayingRecords" /> <%=varOucPgnDisplayMsg%>
    	</td>
    	<%if(oucIndex > 1){%>
    		<td width="100" class="rgt" style="visibility:visible; cursor: pointer;" >
    		<img id = "imgprevious" onclick="navPageVarOuc(-1)" src="images/prev_on.gif" title="<message:message code="clickToMovePrevious" />" style="cursor:hand;">
    		</td>
    	<%}else{%>
    		<td width="100" class="rgt" style="visibility:visible;" >
    		<img id = "imgprevious" onclick="" src="images/prev_off.gif" title="" >
    		</td>
    	<%}if ((oucIndex * pageSize) < oucTotalRows){%>
    		<td width="100" class="left" style="visibility:visible; cursor: pointer;" >
    		<img id = "imgprevious" onclick="navPageVarOuc(1);" src="images/next_on.gif" title="<message:message code="clickToMoveNext" />" style="cursor:hand;">
    		</td>
    	<%}else{%>
    		<td width="100" class="left" style="visibility:visible;" >
    		<img id = "imgprevious" onclick="" src="images/next_off.gif" title="" >
    		</td>
    	<%}if (intVarOucRecCount > intDisplaySize)
    		intVarOucRecCount = intDisplaySize ;%>
   </tr>
 </table>
<%}%>
</div>
<style type="text/css">
	#gridTableVarOuc > tbody > tr > td > .chosen-container-single .chosen-single div b{
  		display:none;
	}
  </style>