<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.vb.AllocationKeysVb"%>
<script>
window.history.forward(-1);
var validateChilds=false;
function fnChangedRecordKeys(intRecordno){
	document.getElementById("chkKeys"+intRecordno).checked = true;
}
function fnSlectAllVarKeys(chkAllOuc){
	var intCount = document.frmAllocationKeys.htxtAllocationKeys.value;
	if(document.getElementById("chkAllKeys").checked == true){
	 	for (intidx=0 ; intidx < intCount ; intidx++){
	 		document.getElementById("chkKeys"+intidx).checked = true;
	 		}
 	}else{
	 	for (intidx=0 ; intidx < intCount ; intidx++){
	 		document.getElementById("chkKeys"+intidx).checked = false;
	 		}
 	}	
 }
function createControlsKeys(intVal){
    for(intIndex = 0; intIndex < intVal; intIndex++){
        if(intIndex==0){
        	addControlsKeys(intIndex,false,true);
        }else{
        	 var cls="row2";
             if(intIndex%2 ==0){
                 cls="row1";
             }
			$('#gridTableKeys > tbody').append('<tr id="'+intIndex+'" class="'+cls+'"><td align="center">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td></tr>');
        }
    }
}
function addControlsKeys(intIndex,aEnable,enableAddRow){
	var strInnerHtml = "";
    var tableObj = document.getElementById("gridTableKeys");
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
    td1.innerHTML= " <input class=checkbox type=checkbox name='chkKeys" + intIndex + "' id='chkKeys" + intIndex + "'>";   
    //Ouc Sequence
    strInnerHtml = " <input class=' x-form-text x-form-field' type=text name='txtKeySequence" + intIndex + "' id='txtKeySequence" + intIndex + "' onkeypress='return blockNonNumbers(this, event, false, false);' style='text-align: right;width:93%;' maxlength=6 size=11  onBlur='fnChangedRecordKeys("+ intIndex +");' >";
    strInnerHtml = strInnerHtml + '<input type="hidden" name="htxtnewflagOuc'+ intIndex + '" value="true">';
    td2.innerHTML= strInnerHtml;

    td3.innerHTML=  " <input class=' x-form-text x-form-field' type='text' name='txtApporationValue"+ intIndex + "' id='txtApporationValue"+ intIndex + "' value='' style='text-align:right;width:93%' size=20 maxlength=13 onKeyPress='return blockNonNumbers(this, event, true, true);' onBlur='extractNumber(this,7,5,true);fnAddComma(this, 5);fnChangedRecordKeys("+ intIndex +");' onKeyUp='extractNumber(this,7,5,true);'>";

    strInnerHtml = " <input class=' x-form-text x-form-field' type=text name='txtReceiveOuc" + intIndex + "' id='txtReceiveOuc" + intIndex + "' onkeyup='return fnEnterAlphaNumber(event, this);' onkeypress='return fnEnterAlphaNumber(event, this);' style='text-transform: uppercase;width:79%'  maxlength=10 size=17  onBlur='fnEnterAlphaNumber(event, this);fnChangedRecordKeys("+ intIndex +");' >";
    strInnerHtml = strInnerHtml+"&nbsp;<img src='images/nav_screen_23.png' class='magimg' id='magnifUser"+intIndex+"' onClick='fnShowPopupReceiveOuc(" + intIndex + ")' width='17' height='16' style='cursor:hand;' >"; 
    td4.innerHTML = strInnerHtml;

    strInnerHtml = "<select class='chosen-select' style='width:100%' name='lstReceiveSbu" + intIndex + "' id='lstReceiveSbu" + intIndex + "'  onChange=fnChangedRecordKeys("+ intIndex +"); size=1 >";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code='select' javaScriptEscape='true'/></option>";
    <% for (AlphaSubTabVb alphaSubTabVb : visionSbuAC){%>
		strInnerHtml = strInnerHtml + "<option value = '<%=alphaSubTabVb.getAlphaSubTab()%>' ><%=alphaSubTabVb.getDescription()%></option>";
	<%}%>
	strInnerHtml = strInnerHtml + " </select>";
    td5.innerHTML= strInnerHtml;

     strInnerHtml = " <input class=' x-form-text x-form-field' type=text name='txtReceiveProduct" + intIndex + "' id='txtReceiveProduct" + intIndex + "' onkeyup='return fnEnterAlphaNumber(event, this);' onkeypress='return fnEnterAlphaNumber(event, this);' style='text-transform: uppercase;width:79%' maxlength=8 size=17  onBlur='fnEnterAlphaNumber(event, this);fnChangedRecordKeys("+ intIndex +");' >";
    strInnerHtml = strInnerHtml+"&nbsp;<img src='images/nav_screen_23.png' id='magnifUser"+intIndex+"' class='magimg' onClick='fnShowPopupReceiveProduct(" + intIndex + ")' width='17' height='16' style='cursor:hand;' >";
    td6.innerHTML = strInnerHtml;

    strInnerHtml = "<select class='chosen-select' style='width:100%' name='lstAllocationKeyStatus"+ intIndex + "'  id='lstAllocationKeyStatus"+ intIndex + "' onChange=\"fnChangedRecordKeys('"+ intIndex +"',this);\" size=1>";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code='select' javaScriptEscape='true'/></option>";
    <% for (NumSubTabVb frNumTab : statusAC){%>
   		strInnerHtml = strInnerHtml + "<option value = '<%=frNumTab.getNumSubTab()%>' ><%=frNumTab.getDescription()%></option>";
	<%}%>
	strInnerHtml = strInnerHtml + " </select>";
	strInnerHtml = strInnerHtml + " <input type='hidden' name='htxtKeyDatabasestatus" + intIndex + "' id='htxtKeyDatabasestatus" + intIndex + "' value='0' >";
	strInnerHtml = strInnerHtml + '<input type="hidden" name="htxtKeyNewflag' + intIndex + '" id="htxtKeyNewflag' + intIndex + '" value="true">';
  	strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtKeyRecordflag" + intIndex + "' id = 'htxtKeyRecordflag" + intIndex + "'> ";
   	strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtKeyStatus" + intIndex + "' id = 'htxtKeyStatus" + intIndex + "' value=-1> ";
   	strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtKeyMaker" + intIndex + "' id = 'htxtKeyMaker" + intIndex + "'> ";
   	strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtKeyVerifier" + intIndex + "' id = 'htxtKeyVerifier" + intIndex + "'> ";    
   	strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtKeyDateCreated" + intIndex + "' id = 'htxtKeyDateCreated" + intIndex + "'> ";
   	strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtKeyDateLastModified" + intIndex + "' id = 'htxtKeyDateLastModified" + intIndex + "'> ";
    td7.innerHTML= strInnerHtml;
 
    strInnerHtml = "<select class='chosen-select' style='width:100%' name='lstKeyRecordIndicator"+ intIndex + "' id='lstKeyRecordIndicator"+ intIndex + "' onChange=\"fnChangedRecordKeys('"+ intIndex +"',this);\" size=1>";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code='select' javaScriptEscape='true'/></option>";
     <% for (NumSubTabVb frNumTab : recordIAC){%>
	   	strInnerHtml = strInnerHtml + "<option value = '<%=frNumTab.getNumSubTab()%>' ><%=frNumTab.getDescription()%></option>";
  	<%}%>
    strInnerHtml = strInnerHtml + " </select>";
	td8.innerHTML= strInnerHtml;
    //Maker
    td9.innerHTML=  "<label type=text style='text-align:center;width: 80px;color:#000;' name='txtKeyMaker" + intIndex + "' id='txtKeyMaker" + intIndex + "'/>";
    //Verifier
    td10.innerHTML=   " <label type=text style='text-align:center;width: 80px;color:#000;' name='txtKeyVerifier" + intIndex + "' id='txtKeyVerifier" + intIndex + "' />";
   	if(aEnable == true || aEnable == "true")
    	td11.innerHTML= "<a href='#' style='cursor:hand;color:#4D6096;'  class=' x-form-text x-form-field' onclick='javascript:fnViewApprovedKeys("+intIndex+");' > <message:message code='view' /> </a>";
   	else
    	td11.innerHTML= "<a style='color: gray;' > <message:message code='view' /> </a>";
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
		if($('#gridTableKeys > tbody > tr#'+intIndex+'').length > 0){
			$('#gridTableKeys > tbody > tr#'+intIndex+'').html(td1);
			$('#gridTableKeys > tbody > tr#'+intIndex+'').append(td2);
			$('#gridTableKeys > tbody > tr#'+intIndex+'').append(td3);
			$('#gridTableKeys > tbody > tr#'+intIndex+'').append(td4);
			$('#gridTableKeys > tbody > tr#'+intIndex+'').append(td5);
			$('#gridTableKeys > tbody > tr#'+intIndex+'').append(td6);
			$('#gridTableKeys > tbody > tr#'+intIndex+'').append(td7);
			$('#gridTableKeys > tbody > tr#'+intIndex+'').append(td8);
			$('#gridTableKeys > tbody > tr#'+intIndex+'').append(td9);
			$('#gridTableKeys > tbody > tr#'+intIndex+'').append(td10);
			$('#gridTableKeys > tbody > tr#'+intIndex+'').append(td11);
		}else{
			tableObj.getElementsByTagName('tbody')[0].appendChild(e1);
		}
	}
	
 }
function fnExtraRecAdderKeys(Obj){
    elename = '';
	var intidx = 0
	var check = 0;
	var intCount = document.frmAllocationKeys.htxtAllocationKeys.value;
	for (intidx=intCount-1 ; intidx < intCount ; intidx++){
		check = 0;
		if(!fnDoValidateKeys(intidx)){return false;};
	}
	 intidx = intidx + 1;
     addControlsKeys(intidx-1,false,true);
	 document.frmAllocationKeys.htxtAllocationKeys.value = intidx ;
  	 elename = "htxtKeyRecordflag" + (intidx-1);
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
function fnDoValidateKeys(intidx){
	KeysTabs.setActiveTab(0);
	if(!stringHasValue(document.getElementById('txtKeySequence'+ intidx).value)){
		showAlert("<message:message code='keySequence' javaScriptEscape='true' />", "<message:message code='alertKeySequence' javaScriptEscape='true' />", 'error', 'txtKeySequence'+ intidx);		
		return false;
	}
	if(!stringHasValue(document.getElementById('txtApporationValue'+ intidx).value)){
		showAlert("<message:message code='apportionValue' javaScriptEscape='true' />", "<message:message code='alertApportionValue' javaScriptEscape='true' />", 'error', 'txtApporationValue'+ intidx);		
		return false;
	}
	if(!stringHasValue(document.getElementById('txtReceiveOuc'+ intidx).value)){
		showAlert("<message:message code='receiveOuc' javaScriptEscape='true' />", "<message:message code='alertReceiveOUC' javaScriptEscape='true' />", 'error', 'txtReceiveOuc'+ intidx);		
		return false;
	}
	if(document.getElementById('lstReceiveSbu'+ intidx).value == '-1'){
		document.getElementById('lstReceiveSbu'+ intidx).value = "NA";
		$('#lstReceiveSbu'+intidx).trigger("liszt:updated");
	}
	if(!stringHasValue(document.getElementById('txtReceiveProduct'+ intidx).value)){
		showAlert("<message:message code='receiveProduct' javaScriptEscape='true' />", "<message:message code='alertReceiveProduct' javaScriptEscape='true' />", 'error', 'txtReceiveProduct'+ intidx);		
		return false;
	}
    if(document.getElementById('lstAllocationKeyStatus'+ intidx).value == -1){
    	document.getElementById('lstAllocationKeyStatus'+ intidx).value = 0;
    	$('#lstAllocationKeyStatus'+intidx).trigger("liszt:updated");
    }
	return true;
}
function changeAddImageKeys(index){
	/* var Obj =  document.getElementById('imgAddCtrlKeys'+index);
	if(Obj.style) { Obj.style.cursor = "";}
	Obj.src='images/minus.gif';
	Obj.disabled=true; */
}
function fnShowPopupReceiveOuc(indx){
    $('#lightcontentreview').css('z-index','1010');
	$('#lightcontentreview').css('left','30%');
	$('#lightcontentreview').css('top','10%');   	
	fnVisionOucLocal("txtReceiveOuc"+indx, '<message:message code="receiveOuc"/>');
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
function fnShowPopupReceiveProduct(indx){
    $('#lightcontentreview').css('z-index','1010');
	$('#lightcontentreview').css('left','30%');
	$('#lightcontentreview').css('top','10%');
	fnProducts("txtReceiveProduct"+indx, '','<message:message code="receiveProduct"/>', '0');
}
function navPageKeys(d){
	var index = parseInt(document.getElementById("txtKeysInternalStatus").value);
	if(index == 0)
		index = index + 1;
	index +=d;
	refreshDataProviderKeys(index);	
}
function refreshDataProviderKeys(start){
	disableKeyFieldsKeys(false);
	showProgressBar();
    if(ajx_req1){
	  	ajx_req1.abort();
   	}
	document.getElementById("txtKeysCurrentPage").value = start;
	document.getElementById("txtKeysInternalStatus").value = start;
    var queryString = $("form#frmAllocationKeys").serialize();
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'allocationKeysPgnQuery.html?',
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
</script>
<table class="display" id="gridTableKeys" style="width: 100%; !important;">
	<thead>
	<tr>
		<th style="width:3%" class="ui-state-default" nowrap><input class=checkbox type="checkbox" name="chkAllKeys" id="chkAllKeys" onClick="javascript:fnSlectAllVarKeys('chkAllKeys')"/></th>
		<th style="width:8%" class="ui-state-default" nowrap><message:message code="keySequence"/>&nbsp;<font color="#FF0000">*</font></th>
        <th style="width:12%" class="ui-state-default" nowrap><message:message code="apportionValue" /></th>
        <th style="width:12%" class="ui-state-default" nowrap><message:message code="receiveOuc" /></th>
        <th style="width:12%" class="ui-state-default" nowrap><message:message code="receiveSbu" /></th>
        <th style="width:12%" class="ui-state-default" nowrap><message:message code="receiveProduct" /></th>
        <th style="width:8%" class="ui-state-default" nowrap><message:message code="status" /></th>
        <th style="width:12%" class="ui-state-default" nowrap><message:message code="recordIndicator" /></th>
        <th style="width:4%" class="ui-state-default" nowrap><message:message code="maker" /></th>
        <th style="width:4%" class="ui-state-default" nowrap><message:message code="verifier" /></th>
        <th style="width:6%" class="ui-state-default" nowrap><message:message code="review" /></th>
        
     </tr>
	</thead>
	<tbody></tbody>
</table>
<script type="text/javascript" >
<%if (actionType.equalsIgnoreCase("Clear") == false && allocationKeys.size() > 0 ){%>
	document.frmAllocationKeys.htxtAllocationKeys.value = <%=allocationKeys.size()%>
	<%int intidx = 0;
	for(AllocationKeysVb allocationOucsTempVb : allocationKeys){
		if(intidx >0){ %> 
<%-- 			changeAddImageKeys('<%=intidx-1%>'); 
 --%>		<%}%>
		<%if(allocationOucsTempVb.getRecordIndicator() == 1){
			if("S".equalsIgnoreCase(strSeverity) && !"QueryResults".equalsIgnoreCase(actionType)){%>
				addControlsKeys(<%=intidx%>,false,false);
			<%}else{%>
				addControlsKeys(<%=intidx%>,true,true);
			<%}%>
		<%}else{%>
			addControlsKeys(<%=intidx%>,false,true);
		<%}
		  if(allocationOucsTempVb.isChecked()){ %>
        	document.getElementById("chkKeys" + <%=intidx%>).checked = true;
         <%}%>
			document.getElementById("txtKeySequence"+<%=intidx%>).value = "<%=allocationOucsTempVb.getKeySequence() %>";
			document.getElementById("txtApporationValue"+<%=intidx%>).value = "<%=allocationOucsTempVb.getApportionValue() %>";			
			document.getElementById("lstReceiveSbu"+<%=intidx%>).value = "<%=allocationOucsTempVb.getVisionSbu()%>";
			document.getElementById("txtReceiveOuc"+<%=intidx%>).value = "<%=allocationOucsTempVb.getReceiveOuc()%>";
			document.getElementById("txtReceiveProduct"+<%=intidx%>).value = "<%=allocationOucsTempVb.getReceiveProduct()%>";
			document.getElementById("lstAllocationKeyStatus"+<%=intidx%>).value = "<%=allocationOucsTempVb.getAllocationKeysStatus()%>";
			document.getElementById("htxtKeyDatabasestatus"+<%=intidx%>).value = "<%=allocationOucsTempVb.getAllocationKeysStatus()%>";
			document.getElementById("htxtKeyNewflag" + <%=intidx%>).value="<%=allocationOucsTempVb.isNewRecord()%>";
            document.getElementById("lstKeyRecordIndicator" + <%=intidx%>).value = "<%=allocationOucsTempVb.getRecordIndicator()%>";
     		document.getElementById("htxtKeyDateLastModified"+<%=intidx%>).value = "<%=allocationOucsTempVb.getDateLastModified()%>";
     		document.getElementById("txtKeyMaker" + <%=intidx%>).innerHTML = "<%=allocationOucsTempVb.getMaker()!=0?""+allocationOucsTempVb.getMaker():""%>";
     		document.getElementById("txtKeyVerifier" + <%=intidx%>).innerHTML = "<%=allocationOucsTempVb.getVerifier()!=0?""+allocationOucsTempVb.getVerifier():""%>";
     		document.getElementById("htxtKeyDateCreated"+<%=intidx%>).value = "<%=allocationOucsTempVb.getDateCreation()%>";
			document.getElementById("htxtKeyMaker" + <%=intidx%>).value =  "<%=allocationOucsTempVb.getMaker()!=0?""+allocationOucsTempVb.getMaker():""%>";
			document.getElementById("htxtKeyVerifier" + <%=intidx%>).value = "<%=allocationOucsTempVb.getVerifier()!=0?""+allocationOucsTempVb.getVerifier():""%>";		
	<%intidx++;
	}
	if(intKeysRecCount < 20){
		for(intKeysRecCount=intKeysRecCount+1;intKeysRecCount<21;intKeysRecCount++){
		%>
		$('#gridTableKeys > tbody').append('<tr id="<%=intKeysRecCount-1%>" <%if(intKeysRecCount%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>><td align="center">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td></tr>');
	<%}}
}else {%>
createControlsKeys(20, addProfile);
<%}%>
</script>
<div width="100%" id="divMakerVerifier">
	<div id="addRowGrid">
		<a href="#" title="Add Row" onclick="javascript:fnExtraRecAdderKeys(this);" class="msgButton" style="text-decoration:none;margin:0px !important;border-radius:0px !important;"><message:message code="addRow"/></a>
	</div>
<%if (intKeysRecCount >= 1  && "S".equalsIgnoreCase(strSeverity) && "QueryResults".equalsIgnoreCase(actionType)){%>
 	<hr id="hrcol">
 	<table style="font-family:Arial;font-weight:bold;font-size:12px;" border="0" width="100%" cellspacing=0 >
   	<tr>
    	<td width="90%" style="visibility: visible;color:#000;" >&nbsp;&nbsp;
     	<message:message code="displayingRecords" /> <%=keysPgnDisplayMsg%> <message:message code="to" /> <%=keysPgnDisplayMsgTot%> <message:message code="of" /> <%=keysRowsCount%>
    	</td>
    	<%if(keyIndex > 1){%>
    		<td width="100" class="rgt" style="visibility:visible; cursor: pointer;" >
    		<img id = "imgprevious" onclick="navPageKeys(-1)" src="images/prev_on.gif" title="<message:message code="clickToMovePrevious" />" style="cursor:hand;">
    		</td>
    	<%}else{%>
    		<td width="100" class="rgt" style="visibility:visible;" >
    		<img id = "imgprevious" onclick="" src="images/prev_off.gif" title="" >
    		</td>
    	<%}if ((keyIndex * pageSize) < keyTotalRows){%>
    		<td width="100" class="left" style="visibility:visible; cursor: pointer;" >
    		<img id = "imgprevious" onclick="navPageKeys(1);" src="images/next_on.gif" title="<message:message code="clickToMoveNext" />" style="cursor:hand;">
    		</td>
    	<%}else{%>
    		<td width="100" class="left" style="visibility:visible;" >
    		<img id = "imgprevious" onclick="" src="images/next_off.gif" title="" >
    		</td>
    	<%}if (intKeysRecCount > intDisplaySize)
    		intKeysRecCount = intDisplaySize ;%>
   </tr>
 </table>
<%}%>
</div>
<style type="text/css">
	#gridTableKeys > tbody > tr > td > .chosen-container-single .chosen-single div b{
  		display:none;
	}
  </style>