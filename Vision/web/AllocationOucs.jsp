<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.vb.AllocationOucsVb"%>
<%	/* JSP Variables Initialisation */
	AllocationOucsVb voBOucsVb = null;
	AllocationOucsVb vObjOucPend = null;
%>
<script>
window.history.forward(-1);
var validateChilds=false;
function disableKeyFieldsOucs(i){
	document.getElementById("txtOucSequence"+i).disabled = true;
	document.getElementById("lstRecordIndicatorOuc"+i).disabled = true;
	$('#lstRecordIndicatorOuc'+i).trigger("liszt:updated"); 
}
function fnChangedRecordOuc(intRecordno){
	document.getElementById("chkOuc"+intRecordno).checked = true;
}
function fnSlectAllOuc(chkAllOuc){
	var intCount = document.frmAllocationControls.htxtAllocationOucs.value;
	if(document.getElementById("chkAllOuc").checked == true){
	 	for (intidx=0 ; intidx < intCount ; intidx++){
	 		document.getElementById("chkOuc"+intidx).checked = true;
	 		}
 	}else{
	 	for (intidx=0 ; intidx < intCount ; intidx++){
	 		document.getElementById("chkOuc"+intidx).checked = false;
	 		}
 	}	
 }
function createControlsOuc(intVal){
    for(intIndex = 0; intIndex < intVal; intIndex++){
        if(intIndex==0){
        	addControlsOuc(intIndex,false,true);
        }else{
        	 var cls="row2";
             if(intIndex%2 ==0){
                 cls="row1";
             }
			$('#gridTableOuc > tbody').append('<tr id="'+intIndex+'" class="'+cls+'"><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="left">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td></tr>');
        }
    }
} 
function addControlsOuc(intIndex,aEnable,enableAddRow){
	var strInnerHtml = "";
    var tableObj = document.getElementById("gridTableOuc");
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
    td1.innerHTML= " <input class=checkbox type=checkbox name='chkOuc" + intIndex + "' id='chkOuc" + intIndex + "'>";   
    //Ouc Sequence
    strInnerHtml = " <input class=' x-form-text x-form-field' type=text name='txtOucSequence" + intIndex + "' id='txtOucSequence" + intIndex + "' onKeyPress='return blockNonNumbers(this, event, false, false)' style='text-align: right;width:95%' maxlength=6 size=11  onBlur='fnChangedRecordOuc("+ intIndex +");' >";
    strInnerHtml = strInnerHtml + '<input type="hidden" id="htxtnewflagOuc'+ intIndex + '" name="htxtnewflagOuc'+ intIndex + '" value="true">';
    td2.innerHTML= strInnerHtml;
    //Attribtue Level
    strInnerHtml = "<select class='chosen-select' style='width:100%' name='lstOucAttributeLevel" + intIndex + "' id='lstOucAttributeLevel" + intIndex + "'  onChange=fnChangedRecordOuc("+ intIndex +"); size=1 >";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code='select' javaScriptEscape='true'/></option>";
    <% for (AlphaSubTabVb alphaSubTabVb : oucAttributeLevelAC){%>
		strInnerHtml = strInnerHtml + "<option value = '<%=alphaSubTabVb.getAlphaSubTab()%>' ><%=alphaSubTabVb.getDescription()%></option>";
	<%}%>
	strInnerHtml = strInnerHtml + " </select>";
    td3.innerHTML= strInnerHtml;

    strInnerHtml = " <input class=' x-form-text x-form-field' type=text name='txtStartOuc" + intIndex + "' id='txtStartOuc" + intIndex + "' onkeyup='return fnEnterAlphaNumber(event, this);' onkeypress='return fnEnterAlphaNumber(event, this);' style='text-transform: uppercase;width:80%'  maxlength=10 size=17  onBlur='fnEnterAlphaNumber(event, this);fnChangedRecordOuc("+ intIndex +");' >";
    strInnerHtml = strInnerHtml+"&nbsp;<img src='images/nav_screen_23.png' class='magimg' id='magnifUser"+intIndex+"' onClick='fnShowPopupOUCStart(" + intIndex + ")' width='17' height='16' style='cursor:hand;' >"; 
    td4.innerHTML = strInnerHtml;    

     strInnerHtml = " <input class=' x-form-text x-form-field' type=text name='txtEndOuc" + intIndex + "' id='txtEndOuc" + intIndex + "' onkeyup='return fnEnterAlphaNumber(event, this);' onkeypress='return fnEnterAlphaNumber(event, this);' style='text-transform: uppercase;width:80%' maxlength=10 size=17  onBlur='fnEnterAlphaNumber(event, this);fnChangedRecordOuc("+ intIndex +");' >";
    strInnerHtml = strInnerHtml+"&nbsp;<img src='images/nav_screen_23.png' id='magnifUser"+intIndex+"' class='magimg' onClick='fnShowPopupOUCEnd(" + intIndex + ")' width='17' height='16' style='cursor:hand;' >";
    td5.innerHTML = strInnerHtml;
    //Product Attribute Status
    strInnerHtml = " <select class='chosen-select' style='width:100%' name='lstAllocationOucStatus"+ intIndex + "'  id='lstAllocationOucStatus"+ intIndex + "' onChange=\"fnChangedRecordOuc('"+ intIndex +"',this);\" size=1>";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code='select' javaScriptEscape='true'/></option>";
    <% for (NumSubTabVb frNumTab : statusAC){%>
   		strInnerHtml = strInnerHtml + "<option value = '<%=frNumTab.getNumSubTab()%>' ><%=frNumTab.getDescription()%></option>";
	<%}%>
	strInnerHtml = strInnerHtml + " </select>";
	strInnerHtml = strInnerHtml + " <input type='hidden' name='htxtOucDatabasestatus" + intIndex + "' id='htxtOucDatabasestatus" + intIndex + "' value='0' >";
	strInnerHtml = strInnerHtml + '<input type="hidden" name="htxtOucNewflag' + intIndex + '" id="htxtOucNewflag' + intIndex + '" value="true">';
 	strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtOucRecordflag" + intIndex + "' id = 'htxtOucRecordflag" + intIndex + "'> ";
   	strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtOucStatus" + intIndex + "' id = 'htxtOucStatus" + intIndex + "' value=-1> ";
   	strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtOucMaker" + intIndex + "' id = 'htxtOucMaker" + intIndex + "'> ";
   	strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtOucTotalRows" + intIndex + "' id = 'htxtOucTotalRows" + intIndex + "' value=0> ";
   	strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtOucCurrentPage" + intIndex + "' id = 'htxtOucCurrentPage" + intIndex + "' value=1> ";
   	strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtOucVerifier" + intIndex + "' id = 'htxtOucVerifier" + intIndex + "'> ";    
   	strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtOucDateCreated" + intIndex + "' id = 'htxtOucDateCreated" + intIndex + "'> ";
   	strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtOucDateLastModified" + intIndex + "' id = 'htxtOucDateLastModified" + intIndex + "'> ";
    td6.innerHTML= strInnerHtml;
     //Record Indicator 
    strInnerHtml = " <select class='chosen-select' style='width:100%' name='lstOucRecordIndicator"+ intIndex + "' id='lstOucRecordIndicator"+ intIndex + "' onChange=\"fnChangedRecordOuc('"+ intIndex +"',this);\" size=1>";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code='select' javaScriptEscape='true'/></option>";
     <% for (NumSubTabVb frNumTab : recordIAC){%>
	   	strInnerHtml = strInnerHtml + "<option value = '<%=frNumTab.getNumSubTab()%>' ><%=frNumTab.getDescription()%></option>";
  	<%}%>
    strInnerHtml = strInnerHtml + " </select>";
	td7.innerHTML= strInnerHtml;
    //Maker
    td8.innerHTML=  "<label type=text style='text-align:center;width: 80px;color:#000;' name='txtOucMaker" + intIndex + "' id='txtOucMaker" + intIndex + "'/>";
    //Verifier
    td9.innerHTML=   " <label type=text style='text-align:center;width: 80px;color:#000;' name='txtOucVerifier" + intIndex + "' id='txtOucVerifier" + intIndex + "' />";
   	if(aEnable == true || aEnable == "true")
    	td10.innerHTML= "<a href='#' style='cursor:hand;color:#4D6096;' class=' x-form-text x-form-field' onclick='javascript:fnViewApprovedOuc("+intIndex+");' > <message:message code='view' /> </a>";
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
		if($('#gridTableOuc > tbody > tr#'+intIndex+'').length > 0){
			$('#gridTableOuc > tbody > tr#'+intIndex+'').html(td1);
			$('#gridTableOuc > tbody > tr#'+intIndex+'').append(td2);
			$('#gridTableOuc > tbody > tr#'+intIndex+'').append(td3);
			$('#gridTableOuc > tbody > tr#'+intIndex+'').append(td4);
			$('#gridTableOuc > tbody > tr#'+intIndex+'').append(td5);
			$('#gridTableOuc > tbody > tr#'+intIndex+'').append(td6);
			$('#gridTableOuc > tbody > tr#'+intIndex+'').append(td7);
			$('#gridTableOuc > tbody > tr#'+intIndex+'').append(td8);
			$('#gridTableOuc > tbody > tr#'+intIndex+'').append(td9);
			$('#gridTableOuc > tbody > tr#'+intIndex+'').append(td10);
		}else{
			tableObj.getElementsByTagName('tbody')[0].appendChild(e1);
		}
	}
 }
function fnExtraRecAdderOucs(Obj){
    elename = '';
	var intidx = 0
	var check = 0;
	var intCount = document.frmAllocationControls.htxtAllocationOucs.value;
	for (intidx=intCount-1 ; intidx < intCount ; intidx++){
		check = 0;
		if(!fnDoValidateOuc(intidx)){return false;};
	}
	intidx = intidx + 1;
    addControlsOuc(intidx-1,false,true);
	document.frmAllocationControls.htxtAllocationOucs.value = intidx ;
	elename = "htxtOucRecordflag" + (intidx-1);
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

function fnDoValidateOuc(intidx){
	tabs.setActiveTab(0);
	if(!stringHasValue(document.getElementById('txtOucSequence'+ intidx).value)){
		showAlert("<message:message code='sequence' javaScriptEscape='true' />", "<message:message code='alertOUCSequence' javaScriptEscape='true' />", 'error', 'txtOucSequence'+ intidx);		
		return false;
	}
	if(document.getElementById('lstOucAttributeLevel'+ intidx).value == '-1'){
		showAlert("<message:message code='oucAttributeLevel' javaScriptEscape='true' />", "<message:message code='alertOucAttributeLevel' javaScriptEscape='true' />", 'error', 'lstOucAttributeLevel'+ intidx);		
		return false;
	}
	if(!stringHasValue(document.getElementById('txtStartOuc'+ intidx).value)){
		showAlert("<message:message code='startOUC' javaScriptEscape='true' />", "<message:message code='alertStartOUC' javaScriptEscape='true' />", 'error', 'txtStartOuc'+ intidx);		
		return false;
	}
	if(!stringHasValue(document.getElementById('txtEndOuc'+ intidx).value)){
		showAlert("<message:message code='endOUC' javaScriptEscape='true' />", "<message:message code='alertEndOUC' javaScriptEscape='true' />", 'error', 'txtEndOuc'+ intidx);		
		return false;
	}
    if(document.getElementById('lstAllocationOucStatus'+ intidx).value == -1){
    	document.getElementById('lstAllocationOucStatus'+ intidx).value = 0;
    	$('#lstAllocationOucStatus'+intidx).trigger("liszt:updated");
    }
	return true;
}
function changeAddImageOuc(index){
	/* var Obj =  document.getElementById('imgAddCtrlOuc'+index);
	if(Obj.style) { Obj.style.cursor = "";}
	Obj.src='images/minus.gif';
	Obj.disabled=true; */
}
function fnShowPopupOUCStart(indx){
	var oucLevel = document.getElementById("lstOucAttributeLevel"+indx);
	if(oucLevel.value == "-1"){
		showAlert("<message:message code='oucAttributeLevel' javaScriptEscape='true' />", "<message:message code='alertOucAttributeLevel' javaScriptEscape='true' />", 'error', 'lstOucAttributeLevel'+indx);
		return;
	}
	if(oucLevel.value != "0")
		pop1 = fnOucAttribute("txtStartOuc"+indx, '',oucLevel.value,'<message:message code="startOUC"/>');
	else
		pop1 = fnVisionOucLocal("txtStartOuc"+indx, '<message:message code="startOUC"/>');
}
function fnShowPopupOUCEnd(indx){
	var oucLevel = document.getElementById("lstOucAttributeLevel"+indx);
	if(oucLevel.value == "-1"){
		showAlert("<message:message code='oucAttributeLevel' javaScriptEscape='true' />", "<message:message code='alertOucAttributeLevel' javaScriptEscape='true' />", 'error', 'lstOucAttributeLevel'+indx);
		return;
	}
	if(oucLevel.value != "0")
		pop1 = fnOucAttribute("txtEndOuc"+indx, '',oucLevel.value,'<message:message code="endOUC"/>');
	else
		pop1 = fnVisionOucLocal("txtEndOuc"+indx, '<message:message code="endOUC"/>');
}
function navPageOuc(d){
	var index = parseInt(document.getElementById("txtOucInternalStatus").value);
	if(index == 0)
		index = index + 1;
	index +=d;
	refreshDataProviderOuc(index);	
}
function refreshDataProviderOuc(start){
	disableKeyFields(false);
	showProgressBar();
	//document.getElementById("isPagination").value = "true";
	document.getElementById("txtOucCurrentPage").value = start;
	document.getElementById("txtOucInternalStatus").value = start;
	fnSubmitForm("allocationOucsPgnQuery.html","frmAllocationControls");
}
function fnVisionOucLocal(txtVisionOuc, title){
	var query = "SELECT VISION_OUC, OUC_DESCRIPTION FROM OUC_CODES WHERE OUC_STATUS = 0";
	var visionOuc = document.getElementById(txtVisionOuc).value;		
	if(stringHasValue(visionOuc)){
		query =  query+" AND VISION_OUC LIKE ___"+visionOuc+"---! ";
	}
	query = query + " ORDER BY VISION_OUC";
	fnQueryString(txtVisionOuc, '', '', "<message:message code='visionOUC'/>", "<message:message code='description'/>", '', title, query, 0);
}
</script>
<table class="display" id="gridTableOuc" style="width: 100%; !important;">
	<thead>
	<tr>
		<th class="ui-state-default" nowrap><input class=checkbox type="checkbox" name="chkAllOuc" id="chkAllOuc" onClick="javascript:fnSlectAllOuc('chkAllOuc')"/></th>
		<th style="width: 12%" class="ui-state-default" nowrap><message:message code="sequence"/>&nbsp;<font color="#FF0000">*</font></th>
        <th style="width: 15%" class="ui-state-default" nowrap><message:message code="attributeLevel" /></th>
        <th style="width: 14%" class="ui-state-default" nowrap><message:message code="startOUC" /></th>
        <th style="width: 14%" class="ui-state-default" nowrap><message:message code="endOUC" /></th>
        <th style="width: 10%" class="ui-state-default" nowrap><message:message code="status" /></th>
        <th style="width: 10%" class="ui-state-default" nowrap><message:message code="recordIndicator" /></th>
        <th class="ui-state-default" nowrap><message:message code="maker" /></th>
        <th class="ui-state-default" nowrap><message:message code="verifier" /></th>
        <th class="ui-state-default" nowrap><message:message code="review" /></th>
     </tr>
	</thead>
	<tbody></tbody>
</table>
<script type="text/javascript" >
<%if (actionType.equalsIgnoreCase("Clear") == false && allocationOucs.size() > 0 ){%>
	document.frmAllocationControls.htxtAllocationOucs.value = <%=allocationOucs.size()%>
	<%int intidx = 0;
	for(AllocationOucsVb allocationOucsTempVb : allocationOucs){
		if(intidx >0){ %> 
			<%-- changeAddImageOuc('<%=intidx-1%>');  --%>
		<%}%>
		<%if(allocationOucsTempVb.getRecordIndicator() == 1){
			if("S".equalsIgnoreCase(strSeverity) && !"QueryResults".equalsIgnoreCase(actionType)){%>
				addControlsOuc(<%=intidx%>,false,false);
			<%}else{%>
				addControlsOuc(<%=intidx%>,true,true);
			<%}%>
		<%}else{%>
			addControlsOuc(<%=intidx%>,false,true);
		<%}
		  if(allocationOucsTempVb.isChecked()){ %>
        	document.getElementById("chkOuc" + <%=intidx%>).checked = true;
         <%}%>
			document.getElementById("txtOucSequence"+<%=intidx%>).value = "<%=allocationOucsTempVb.getOucSequence() %>";			
			document.getElementById("lstOucAttributeLevel"+<%=intidx%>).value = "<%=allocationOucsTempVb.getOucAttributeLevel()%>";
			document.getElementById("txtStartOuc"+<%=intidx%>).value = "<%=allocationOucsTempVb.getStartOuc()%>";
			document.getElementById("txtEndOuc"+<%=intidx%>).value = "<%=allocationOucsTempVb.getEndOuc()%>";
			document.getElementById("lstAllocationOucStatus"+<%=intidx%>).value = "<%=allocationOucsTempVb.getAllocationOucStatus()%>";
			document.getElementById("htxtOucDatabasestatus"+<%=intidx%>).value = "<%=allocationOucsTempVb.getAllocationOucStatus()%>";
			document.getElementById("htxtOucNewflag" + <%=intidx%>).value="<%=allocationOucsTempVb.isNewRecord()%>";
            document.getElementById("lstOucRecordIndicator" + <%=intidx%>).value = "<%=allocationOucsTempVb.getRecordIndicator()%>";
     		document.getElementById("htxtOucDateLastModified"+<%=intidx%>).value = "<%=allocationOucsTempVb.getDateLastModified()%>";
     		document.getElementById("txtOucMaker" + <%=intidx%>).innerHTML = "<%=allocationOucsTempVb.getMaker()!=0?""+allocationOucsTempVb.getMaker():""%>";
     		document.getElementById("txtOucVerifier" + <%=intidx%>).innerHTML = "<%=allocationOucsTempVb.getVerifier()!=0?""+allocationOucsTempVb.getVerifier():""%>";
     		document.getElementById("htxtOucDateCreated"+<%=intidx%>).value = "<%=allocationOucsTempVb.getDateCreation()%>";
			document.getElementById("htxtOucMaker" + <%=intidx%>).value =  "<%=allocationOucsTempVb.getMaker()!=0?""+allocationOucsTempVb.getMaker():""%>";
			document.getElementById("htxtOucVerifier" + <%=intidx%>).value = "<%=allocationOucsTempVb.getVerifier()!=0?""+allocationOucsTempVb.getVerifier():""%>";
			document.getElementById("htxtOucTotalRows" + <%=intidx%>).value =  "<%=allocationOucsVb.getTotalRows()%>";
			document.getElementById("htxtOucCurrentPage" + <%=intidx%>).value =  "<%=allocationOucsVb.getCurrentPage()%>";		
	<%intidx++;
	}
	if(intOucRecCount < 20){
		for(intOucRecCount=intOucRecCount+1;intOucRecCount<21;intOucRecCount++){
		%>
		$('#gridTableOuc > tbody').append('<tr id="<%=intOucRecCount-1%>" <%if(intOucRecCount%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>><td align="left">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td></tr>');
	<%}}
	}else {%>
	createControlsOuc(20, addProfile);
	<%}%>

</script>
<div width="100%" id="divMakerVerifier">
	<div id="addRowGrid">
		<a href="#" title="Add Row" onclick="javascript:fnExtraRecAdderOucs(this);" class="msgButton" style="text-decoration:none;margin:0px !important;border-radius:0px !important;"><message:message code="addRow"/></a>
	</div>
<%if (allocationOucsVb.getTotalRows() >= 1  && !"Add".equalsIgnoreCase(actionType)){%>
 	<hr id="hrcol">
 	<table style="font-family:Arial;font-weight:bold;font-size:12px;" border="0" width="100%" cellspacing=0 >
   	<tr>
    	<td width="90%" style="visibility: visible;color:#000;" >&nbsp;&nbsp;
     	<message:message code="displayingRecords" /> <%=oucPgnDisplayMsg%> <message:message code="to" /> <%=oucPgnDisplayMsgTot%> <message:message code="of" /> <%=oucRowsCount%>
    	</td>
    	<%if(oucIndex > 1){%>
    		<td width="100" class="rgt" style="visibility:visible; cursor: pointer;" >
    		<img id = "imgprevious" onclick="navPageOuc(-1)" src="images/prev_on.gif" title="<message:message code="clickToMovePrevious" />" style="cursor:hand;">
    		</td>
    	<%}else{%>
    		<td width="100" class="rgt" style="visibility:visible;" >
    		<img id = "imgprevious" onclick="" src="images/prev_off.gif" title="" >
    		</td>
    	<%}if ((oucIndex * pageSize) < oucTotalRows){%>
    		<td width="100" class="left" style="visibility:visible; cursor: pointer;" >
    		<img id = "imgprevious" onclick="navPageOuc(1);" src="images/next_on.gif" title="<message:message code="clickToMoveNext" />" style="cursor:hand;">
    		</td>
    	<%}else{%>
    		<td width="100" class="left" style="visibility:visible;" >
    		<img id = "imgprevious" onclick="" src="images/next_off.gif" title="" >
    		</td>
    	<%}if (intOucRecCount > intDisplaySize)
    		intOucRecCount = intDisplaySize ;%>
   </tr>
 </table>
<%}%>
</div>
<style type="text/css">
	#gridTableOuc > tbody > tr > td > .chosen-container-single .chosen-single div b{
  		display:none;
	}
  </style>