<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.vb.AllocationKeyChangesVb"%>
<script>
window.history.forward(-1);
var validateChilds=false;
function fnChangedRecordKeysChng(intRecordno){
	document.getElementById("chkKeysChng"+intRecordno).checked = true;
}
function fnSlectAllVarKeysChng(chkAllOuc){
	var intCount = document.frmAllocationKeys.htxtAllocationKeysChng.value;
	if(document.getElementById("chkAllKeysChng").checked == true){
	 	for (intidx=0 ; intidx < intCount ; intidx++){
	 		document.getElementById("chkKeysChng"+intidx).checked = true;
	 		}
 	}else{
	 	for (intidx=0 ; intidx < intCount ; intidx++){
	 		document.getElementById("chkKeysChng"+intidx).checked = false;
	 		}
 	}	
 }
function createControlsKeysChng(intVal){
    for(intIndex = 0; intIndex < intVal; intIndex++){
        if(intIndex==0){
        	addControlsKeysChng(intIndex,false,true);
        }else{
        	 var cls="row2";
             if(intIndex%2 ==0){
                 cls="row1";
             }
			$('#gridTableKeysChng > tbody').append('<tr id="'+intIndex+'" class="'+cls+'"><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td></tr>');
        }
    }
} 
function addControlsKeysChng(intIndex,aEnable,enableAddRow){
	var strInnerHtml = "";
    var tableObj = document.getElementById("gridTableKeysChng");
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
    td1.innerHTML= "<input class=checkbox type=checkbox name='chkKeysChng" + intIndex + "' id='chkKeysChng" + intIndex + "'>";   
    //Ouc Sequence
    strInnerHtml = "<input class=' x-form-text x-form-field' type=text name='txtKeyChngSequence" + intIndex + "' id='txtKeyChngSequence" + intIndex + "' onkeypress='return blockNonNumbers(this, event, false, false);' style='text-align: right;width:93%;' maxlength=6 size=11  onBlur='fnChangedRecordKeysChng("+ intIndex +");' >";
    strInnerHtml = strInnerHtml + '<input type="hidden" name="htxtnewflagOuc'+ intIndex + '" value="true">';
    td2.innerHTML= strInnerHtml;

    td3.innerHTML= "<input class=' x-form-text x-form-field' type='text' name='txtChngApporationValue"+ intIndex + "' id='txtChngApporationValue"+ intIndex + "' value='' style='text-align:right;width:93%' size=20 maxlength=13 onKeyPress='return blockNonNumbers(this, event, true, true);' onBlur='extractNumber(this,7,5,true);fnAddComma(this, 5);fnChangedRecordKeysChng("+ intIndex +");' onKeyUp='extractNumber(this,7,5,true);'>";

    strInnerHtml = "<input class=' x-form-text x-form-field' type=text name='txtChngReceiveOuc" + intIndex + "' id='txtChngReceiveOuc" + intIndex + "' onkeyup='return fnEnterAlphaNumber(event, this);' onkeypress='return fnEnterAlphaNumber(event, this);' style='text-transform: uppercase;width:79%'  maxlength=10 size=17  onBlur='fnEnterAlphaNumber(event, this);fnChangedRecordKeysChng("+ intIndex +");' >";
    strInnerHtml = strInnerHtml+"&nbsp;<img src='images/nav_screen_23.png' class='magimg' id='magnifUser"+intIndex+"' onClick='fnShowPopupChngReceiveOuc(" + intIndex + ")' width='17' height='16' style='cursor:pointer;' >"; 
    td4.innerHTML = strInnerHtml;

    strInnerHtml = "<select class='chosen-select' style='width:100%' name='lstChngReceiveSbu" + intIndex + "' id='lstChngReceiveSbu" + intIndex + "'  onChange=fnChangedRecordKeysChng("+ intIndex +"); size=1 >";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code='select' javaScriptEscape='true'/></option>";
    <% for (AlphaSubTabVb alphaSubTabVb : visionSbuAC){%>
		strInnerHtml = strInnerHtml + "<option value = '<%=alphaSubTabVb.getAlphaSubTab()%>' ><%=alphaSubTabVb.getDescription()%></option>";
	<%}%>
	strInnerHtml = strInnerHtml + " </select>";
    td5.innerHTML= strInnerHtml;

     strInnerHtml = "<input class=' x-form-text x-form-field' type=text name='txtChngReceiveProduct" + intIndex + "' id='txtChngReceiveProduct" + intIndex + "' onkeyup='return fnEnterAlphaNumber(event, this);' onkeypress='return fnEnterAlphaNumber(event, this);' style='text-transform: uppercase;width:79%' maxlength=8 size=17  onBlur='fnEnterAlphaNumber(event, this);fnChangedRecordKeysChng("+ intIndex +");' >";
    strInnerHtml = strInnerHtml+"&nbsp;<img src='images/nav_screen_23.png' id='magnifUser"+intIndex+"' class='magimg' onClick='fnShowPopupChngReceiveProduct(" + intIndex + ")' width='17' height='16' style='cursor:pointer;' >";
    td6.innerHTML = strInnerHtml;

    strInnerHtml = "<select class='chosen-select' style='width:100%' name='lstAllocationKeyChngStatus"+ intIndex + "'  id='lstAllocationKeyChngStatus"+ intIndex + "' onChange=\"fnChangedRecordKeysChng('"+ intIndex +"',this);\" size=1>";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code='select' javaScriptEscape='true'/></option>";
    <% for (NumSubTabVb frNumTab : statusAC){%>
   		strInnerHtml = strInnerHtml + "<option value = '<%=frNumTab.getNumSubTab()%>' ><%=frNumTab.getDescription()%></option>";
	<%}%>
	strInnerHtml = strInnerHtml + " </select>";
	strInnerHtml = strInnerHtml + " <input type='hidden' name='htxtKeyChngDatabasestatus" + intIndex + "' id='htxtKeyChngDatabasestatus" + intIndex + "' value='0' >";
	strInnerHtml = strInnerHtml + '<input type="hidden" name="htxtKeyChngNewflag' + intIndex + '" id="htxtKeyChngNewflag' + intIndex + '" value="true">';
 	strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtKeyChngRecordflag" + intIndex + "' id = 'htxtKeyChngRecordflag" + intIndex + "'> ";
   	strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtKeyChngStatus" + intIndex + "' id = 'htxtKeyChngStatus" + intIndex + "' value=-1> ";
   	strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtKeyChngMaker" + intIndex + "' id = 'htxtKeyChngMaker" + intIndex + "'> ";
   	strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtKeyChngVerifier" + intIndex + "' id = 'htxtKeyChngVerifier" + intIndex + "'> ";    
   	strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtKeyChngDateCreated" + intIndex + "' id = 'htxtKeyChngDateCreated" + intIndex + "'> ";
   	strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtKeyChngDateLastModified" + intIndex + "' id = 'htxtKeyChngDateLastModified" + intIndex + "'> ";
    td7.innerHTML= strInnerHtml;
 
    strInnerHtml = "<select class='chosen-select' style='width:100%' name='lstKeyChngRecordIndicator"+ intIndex + "' id='lstKeyChngRecordIndicator"+ intIndex + "' onChange=\"fnChangedRecordKeysChng('"+ intIndex +"',this);\" size=1>";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code='select' javaScriptEscape='true'/></option>";
     <% for (NumSubTabVb frNumTab : recordIAC){%>
	   	strInnerHtml = strInnerHtml + "<option value = '<%=frNumTab.getNumSubTab()%>' ><%=frNumTab.getDescription()%></option>";
  	<%}%>
    strInnerHtml = strInnerHtml + " </select>";
  	td8.innerHTML= strInnerHtml;
    //Maker
    td9.innerHTML=  "<label type=text style='text-align:center;width: 80px;color:#000;' name='txtKeyChngMaker" + intIndex + "' id='txtKeyChngMaker" + intIndex + "'/>";
    //Verifier
    td10.innerHTML=   " <label type=text style='text-align:center;width: 80px;color:#000;' name='txtKeyChngVerifier" + intIndex + "' id='txtKeyChngVerifier" + intIndex + "' />";
   	if(aEnable == true || aEnable == "true")
    	td11.innerHTML= "<a href='#' class=' x-form-text x-form-field' style='cursor:hand;color:#4D6096;'  onclick='javascript:fnViewApprovedKeysChng("+intIndex+");' > <message:message code='view' /></a>";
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
		if($('#gridTableKeysChng > tbody > tr#'+intIndex+'').length > 0){
			$('#gridTableKeysChng > tbody > tr#'+intIndex+'').html(td1);
			$('#gridTableKeysChng > tbody > tr#'+intIndex+'').append(td2);
			$('#gridTableKeysChng > tbody > tr#'+intIndex+'').append(td3);
			$('#gridTableKeysChng > tbody > tr#'+intIndex+'').append(td4);
			$('#gridTableKeysChng > tbody > tr#'+intIndex+'').append(td5);
			$('#gridTableKeysChng > tbody > tr#'+intIndex+'').append(td6);
			$('#gridTableKeysChng > tbody > tr#'+intIndex+'').append(td7);
			$('#gridTableKeysChng > tbody > tr#'+intIndex+'').append(td8);
			$('#gridTableKeysChng > tbody > tr#'+intIndex+'').append(td9);
			$('#gridTableKeysChng > tbody > tr#'+intIndex+'').append(td10);
			$('#gridTableKeysChng > tbody > tr#'+intIndex+'').append(td11);
		}else{
			tableObj.getElementsByTagName('tbody')[0].appendChild(e1);
		}
	}
}
function fnExtraRecAdderKeysChng(Obj){
    elename = '';
	var intidx = 0
	var check = 0;
	var intCount = document.frmAllocationKeys.htxtAllocationKeysChng.value;
	for (intidx=intCount-1 ; intidx < intCount ; intidx++){
		check = 0;
		if(!fnDoValidateKeysChng(intidx)){return false;};
	}
	intidx = intidx + 1;
    addControlsKeysChng(intidx-1,false,true);
	document.frmAllocationKeys.htxtAllocationKeysChng.value = intidx ;
	elename = "htxtKeyChngRecordflag" + (intidx-1);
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
function fnDoValidateKeysChng(intidx){
	KeysTabs.setActiveTab(1);
	if(!stringHasValue(document.getElementById('txtKeyChngSequence'+ intidx).value)){
		showAlert("<message:message code='keySequence' javaScriptEscape='true' />", "<message:message code='alertKeySequence' javaScriptEscape='true' />", 'error', 'txtKeyChngSequence'+ intidx);		
		return false;
	}
	if(!stringHasValue(document.getElementById('txtChngApporationValue'+ intidx).value)){
		showAlert("<message:message code='apportionValue' javaScriptEscape='true' />", "<message:message code='alertApportionValue' javaScriptEscape='true' />", 'error', 'txtChngApporationValue'+ intidx);		
		return false;
	}
	if(!stringHasValue(document.getElementById('txtChngReceiveOuc'+ intidx).value)){
		showAlert("<message:message code='receiveOuc' javaScriptEscape='true' />", "<message:message code='alertReceiveOUC' javaScriptEscape='true' />", 'error', 'txtChngReceiveOuc'+ intidx);		
		return false;
	}
	if(document.getElementById('lstChngReceiveSbu'+ intidx).value == '-1'){
		document.getElementById('lstChngReceiveSbu'+ intidx).value = "NA";
		$('#lstChngReceiveSbu'+intidx).trigger("liszt:updated");
	}
	if(!stringHasValue(document.getElementById('txtChngReceiveProduct'+ intidx).value)){
		showAlert("<message:message code='receiveProduct' javaScriptEscape='true' />", "<message:message code='alertReceiveProduct' javaScriptEscape='true' />", 'error', 'txtChngReceiveProduct'+ intidx);		
		return false;
	}
    if(document.getElementById('lstAllocationKeyChngStatus'+ intidx).value == -1){
    	document.getElementById('lstAllocationKeyChngStatus'+ intidx).value = 0;
    	$('#lstAllocationKeyChngStatus'+intidx).trigger("liszt:updated");
    }
	return true;
}
function changeAddImageKeysChng(index){
	/* var Obj =  document.getElementById('imgAddCtrlKeysChng'+index);
	if(Obj.style) { Obj.style.cursor = "";}
	Obj.src='images/minus.gif';
	Obj.disabled=true; */
}
function fnShowPopupChngReceiveOuc(indx){
    $('#lightcontentreview').css('z-index','1010');
	$('#lightcontentreview').css('left','30%');
	$('#lightcontentreview').css('top','10%');   	
	fnVisionOucLocal1("txtChngReceiveOuc"+indx, '<message:message code="receiveOuc"/>');
}
function fnVisionOucLocal1(txtVisionOuc, title){
	var query = "SELECT VISION_OUC, OUC_DESCRIPTION FROM OUC_CODES WHERE OUC_STATUS = 0";
	var visionOuc = document.getElementById(txtVisionOuc).value;		
	if(stringHasValue(visionOuc)){
		query =  query+" AND VISION_OUC LIKE ___"+visionOuc+"---! ";
	}
	query = query + " ORDER BY VISION_OUC";
	fnQueryString(txtVisionOuc, '', '', "<message:message code='visionOUC'/>", "<message:message code='description'/>", '', title, query, 0);
}
function fnShowPopupChngReceiveProduct(indx){
    $('#lightcontentreview').css('z-index','1010');
	$('#lightcontentreview').css('left','30%');
	$('#lightcontentreview').css('top','10%');
	fnProducts("txtChngReceiveProduct"+indx, '','<message:message code="receiveProduct"/>', '0');
}
function navPageKeysChng(d){
	var index = parseInt(document.getElementById("txtKeysChngInternalStatus").value);
	if(index == 0)
		index = index + 1;
	index +=d;
	refreshDataProviderKeysChng(index);	
}
function refreshDataProviderKeysChng(start){
	disableKeyFieldsKeys(false);
	document.getElementById("txtKeysChngCurrentPage").value = start;
	document.getElementById("txtKeysChngInternalStatus").value = start;
	var queryString = $("form#frmAllocationKeys").serialize();
	
    if(ajx_req1){
	  	ajx_req1.abort();
   	}
		fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'allocationKeysChngPgnQuery.html?',
		type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		data: queryString,
		beforeSend: function (){
			document.getElementById('lightcontentSelection').style.display='none';
			document.getElementById('fadecontentSelection').style.display='none';
		    showProgressBar();
        },complete: function (){
		   	hideProgressBar();
		   	document.getElementById('lightcontentSelection').style.display='block';
		   	document.getElementById('fadecontentSelection').style.display='block';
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
        },success: function(output) {
			if(output!=""){
				$('#lightcontentSelection').html(output);
			}else{
				$('#lightcontentSelection').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound" javaScriptEscape="true" /></p>');
			}
		}
	});
}
function fnChangeDataSourceMonth(){
	if(document.getElementById('lstKeyDataSource').value == "-1"){
		showAlert("<message:message code='dataSource' javaScriptEscape='true' />", "<message:message code='alertPleaseEelectValueForDataSource' javaScriptEscape='true' />", 'error', 'lstKeyDataSource');
		return false;
	}
	if(document.getElementById('lstKeysChngStartMonth').value == "-1"){
		showAlert("<message:message code='startMonth' javaScriptEscape='true' />", "<message:message code='alertStartMonth' javaScriptEscape='true' />", 'error', 'lstKeysChngStartMonth');
		return false;
	}
	disableKeyFieldsKeys(false);
	document.getElementById("txtKeysChngCurrentPage").value = 0;
	document.getElementById("txtKeysChngInternalStatus").value = 0;
	var queryString = $("form#frmAllocationKeys").serialize();
	
    if(ajx_req1){
	  	ajx_req1.abort();
   	}
	fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'allocationKeysChange.html',
		type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		 async:false,
		data: queryString,
		beforeSend: function (){
		    showProgressBar();
        },complete: function (){
		   	hideProgressBar();
		   	document.getElementById('lightcontentSelection').style.display='block';
		   	document.getElementById('fadecontentSelection').style.display='block';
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
			KeysTabs.setActiveTab(1);
        },success: function(output) {
			if(output!=""){
				$('#lightcontentSelection').html(output);
			}else{
				$('#lightcontentSelection').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound" javaScriptEscape="true" /></p>');
			}
		}
	});		
}
</script>
<table class="display" id="gridTableKeysChng" style="width: 100%; !important;">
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
<%if (actionType.equalsIgnoreCase("Clear") == false && allocationKeysChng.size() > 0 ){%>
	document.frmAllocationKeys.htxtAllocationKeysChng.value = <%=allocationKeysChng.size()%>
	<%int intidx = 0;
	for(AllocationKeyChangesVb allocationKeyChangesTempVb : allocationKeysChng){
		if(intidx >0){ %> 
<%-- 			changeAddImageKeysChng('<%=intidx-1%>'); 
 --%>		<%}%>
		<%if(allocationKeyChangesTempVb.getRecordIndicator() == 1){
			if("S".equalsIgnoreCase(strSeverity) && !"QueryResults".equalsIgnoreCase(actionType)){%>
				addControlsKeysChng(<%=intidx%>,false,false);
			<%}else{%>
				addControlsKeysChng(<%=intidx%>,true,true);
			<%}%>
		<%}else{%>
			addControlsKeysChng(<%=intidx%>,false,true);
		<%}
		  if(allocationKeyChangesTempVb.isChecked()){ %>
        	document.getElementById("chkKeysChng" + <%=intidx%>).checked = true;
         <%}%>
			document.getElementById("txtKeyChngSequence"+<%=intidx%>).value = "<%=allocationKeyChangesTempVb.getKeySequence() %>";
			document.getElementById("txtChngApporationValue"+<%=intidx%>).value = "<%=allocationKeyChangesTempVb.getApportionValue() %>";			
			document.getElementById("lstChngReceiveSbu"+<%=intidx%>).value = "<%=allocationKeyChangesTempVb.getVisionSbu()%>";
			document.getElementById("txtChngReceiveOuc"+<%=intidx%>).value = "<%=allocationKeyChangesTempVb.getReceiveOuc()%>";
			document.getElementById("txtChngReceiveProduct"+<%=intidx%>).value = "<%=allocationKeyChangesTempVb.getReceiveProduct()%>";
			document.getElementById("lstAllocationKeyChngStatus"+<%=intidx%>).value = "<%=allocationKeyChangesTempVb.getKeyChangesStatus()%>";
			document.getElementById("htxtKeyChngDatabasestatus"+<%=intidx%>).value = "<%=allocationKeyChangesTempVb.getKeyChangesStatus()%>";
			document.getElementById("htxtKeyChngNewflag" + <%=intidx%>).value="<%=allocationKeyChangesTempVb.isNewRecord()%>";
            document.getElementById("lstKeyChngRecordIndicator" + <%=intidx%>).value = "<%=allocationKeyChangesTempVb.getRecordIndicator()%>";
     		document.getElementById("htxtKeyChngDateLastModified"+<%=intidx%>).value = "<%=allocationKeyChangesTempVb.getDateLastModified()%>";
     		document.getElementById("txtKeyChngMaker" + <%=intidx%>).innerHTML = "<%=allocationKeyChangesTempVb.getMaker()!=0?""+allocationKeyChangesTempVb.getMaker():""%>";
     		document.getElementById("txtKeyChngVerifier" + <%=intidx%>).innerHTML = "<%=allocationKeyChangesTempVb.getVerifier()!=0?""+allocationKeyChangesTempVb.getVerifier():""%>";
     		document.getElementById("htxtKeyChngDateCreated"+<%=intidx%>).value = "<%=allocationKeyChangesTempVb.getDateCreation()%>";
			document.getElementById("htxtKeyChngMaker" + <%=intidx%>).value =  "<%=allocationKeyChangesTempVb.getMaker()!=0?""+allocationKeyChangesTempVb.getMaker():""%>";
			document.getElementById("htxtKeyChngVerifier" + <%=intidx%>).value = "<%=allocationKeyChangesTempVb.getVerifier()!=0?""+allocationKeyChangesTempVb.getVerifier():""%>";		
	<%intidx++;
	}
if(intKeysChngRecCount < 20){
	for(intKeysChngRecCount=intKeysChngRecCount+1;intKeysChngRecCount<21;intKeysChngRecCount++){
	%>
	$('#gridTableKeysChng > tbody').append('<tr id="<%=intKeysChngRecCount-1%>" <%if(intKeysChngRecCount%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>><td align="center">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td></tr>');
<%}}
}else {%>
createControlsKeysChng(20, addProfile);
<%}%>

</script>
<div width="100%" id="divMakerVerifier">
	<div id="addRowGrid">
		<a href="#" title="Add Row" onclick="javascript:fnExtraRecAdderKeysChng(this);" class="msgButton" style="text-decoration:none;margin:0px !important;border-radius:0px !important;"><message:message code="addRow"/></a>
	</div>
<%if (intKeysChngRecCount >= 1  && "S".equalsIgnoreCase(strSeverity) && "QueryResults".equalsIgnoreCase(actionType)){%>
 	<hr id="hrcol">
 	<table style="font-family:Arial;font-weight:bold;font-size:12px;" border="0" width="100%" cellspacing=0 >
   	<tr>
    	<td width="90%" style="visibility: visible;color:#000;" >&nbsp;&nbsp;
     	<message:message code="displayingRecords" /> <%=keysChngPgnDisplayMsg%> <message:message code="to" /> <%=keysChngPgnDisplayMsgTot%> <message:message code="of" /> <%=keysChngRowsCount%>
    	</td>
    	<%if(keyChangesIndex > 1){%>
    		<td width="100" class="rgt" style="visibility:visible; cursor: pointer;" >
    		<img id = "imgprevious" onclick="navPageKeysChng(-1)" src="images/prev_on.gif" title="<message:message code="clickToMovePrevious" />" style="cursor:hand;">
    		</td>
    	<%}else{%>
    		<td width="100" class="rgt" style="visibility:visible;" >
    		<img id = "imgprevious" onclick="" src="images/prev_off.gif" title="" >
    		</td>
    	<%}if ((keyChangesIndex * pageSize) < keyChangesTotalRows){%>
    		<td width="100" class="left" style="visibility:visible; cursor: pointer;" >
    		<img id = "imgprevious" onclick="navPageKeysChng(1);" src="images/next_on.gif" title="<message:message code="clickToMoveNext" />" style="cursor:hand;">
    		</td>
    	<%}else{%>
    		<td width="100" class="left" style="visibility:visible;" >
    		<img id = "imgprevious" onclick="" src="images/next_off.gif" title="" >
    		</td>
    	<%}if (intKeysChngRecCount > intDisplaySize)
    		intKeysChngRecCount = intDisplaySize ;%>
   </tr>
 </table>
<%}%>
</div>
<style type="text/css">
	#gridTableKeysChng > tbody > tr > td > .chosen-container-single .chosen-single div b{
  		display:none;
	}
  </style>