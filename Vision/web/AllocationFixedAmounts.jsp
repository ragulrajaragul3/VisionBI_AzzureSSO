<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.vb.AllocationFixedAmountsVb"%>
<script>
window.history.forward(-1);
var validateChilds=false;
function fnChangedRecordKeys(intRecordno){
	document.getElementById("chkFixedAmt"+intRecordno).checked = true;
}
function fnSlectAllFixedAmt(chkAllOuc){
	var intCount = document.frmAllocationFixedAmt.htxtAllocationFixedAmt.value;
	if(document.getElementById("chkAllFixedAmt").checked == true){
	 	for (intidx=0 ; intidx < intCount ; intidx++){
	 		document.getElementById("chkFixedAmt"+intidx).checked = true;
	 		}
 	}else{
	 	for (intidx=0 ; intidx < intCount ; intidx++){
	 		document.getElementById("chkFixedAmt"+intidx).checked = false;
	 		}
 	}	
 }
function createControlsFixedAmt(intVal){
    for(intIndex = 0; intIndex < intVal; intIndex++){
        if(intIndex==0){
        	addControlsFixedAmt(intIndex,false,true);
        }else{
        	 var cls="row2";
             if(intIndex%2 ==0){
                 cls="row1";
             }
			$('#gridTableFixedAmt > tbody').append('<tr id="'+intIndex+'" class="'+cls+'"><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td></tr>');
        }
    }
} 
function addControlsFixedAmt(intIndex,aEnable,enableAddRow){
	var strInnerHtml = "";
    var tableObj = document.getElementById("gridTableFixedAmt");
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
    var td13 = document.createElement('td');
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
	td9.align = 'left';
	td10.align = 'center';
	td11.align = 'center';
   	td12.align = 'center';
   	td13.align = 'center';
    //checkbox.
    td1.innerHTML="<input class=checkbox type=checkbox name='chkFixedAmt" + intIndex + "' id='chkFixedAmt" + intIndex + "'>";   
    //Ouc Sequence
    strInnerHtml ="<input class=' x-form-text x-form-field' type=text name='txtFixedAmtSequence" + intIndex + "' id='txtFixedAmtSequence" + intIndex + "' onkeypress='return blockNonNumbers(this, event, false, false);' style='text-align: right;width:91%' maxlength=6 size=5  onBlur='fnChangedRecordKeys("+ intIndex +");' >";
    strInnerHtml = strInnerHtml + '<input type="hidden" name="htxtnewflagOuc'+ intIndex + '" value="true">';
    td2.innerHTML= strInnerHtml;

    td3.innerHTML="<input class=' x-form-text x-form-field' type='text' name='txtFixedAmount"+ intIndex + "' id='txtFixedAmount"+ intIndex + "' value='' style='text-align:right;' size=30 maxlength=16 onKeyPress='return blockNonNumbers(this, event, true, true);' onBlur='extractNumber(this,13,2,true);fnAddComma(this, 2);fnChangedRecordKeys("+ intIndex +");' onKeyUp='extractNumber(this,13,2,true);'>";

    strInnerHtml ="<input class=' x-form-text x-form-field' type=text name='txtReceiveOuc" + intIndex + "' id='txtReceiveOuc" + intIndex + "' onkeyup='return fnEnterAlphaNumber(event, this);' onkeypress='return fnEnterAlphaNumber(event, this);' style='text-transform: uppercase;width:76%'  maxlength=10 size=10  onBlur='fnEnterAlphaNumber(event, this);fnChangedRecordKeys("+ intIndex +");' >";
    strInnerHtml = strInnerHtml+"&nbsp;<img src='images/nav_screen_23.png' class='magimg' id='magnifUser"+intIndex+"' onClick='fnShowPopupReceiveOuc(" + intIndex + ")' width='17' height='16' style='cursor:hand;' >"; 
    td4.innerHTML= strInnerHtml;

    strInnerHtml ="<select class='chosen-select' style='width:100%' name='lstReceiveSbu" + intIndex + "' id='lstReceiveSbu" + intIndex + "'  onChange=fnChangedRecordKeys("+ intIndex +"); size=1 >";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code='select' javaScriptEscape='true'/></option>";
    <% for (AlphaSubTabVb alphaSubTabVb : visionSbuAC){%>
		strInnerHtml = strInnerHtml + "<option value = '<%=alphaSubTabVb.getAlphaSubTab()%>' ><%=alphaSubTabVb.getDescription()%></option>";
	<%}%>
	strInnerHtml = strInnerHtml + " </select>";
    td5.innerHTML= strInnerHtml;

     strInnerHtml = " <input class=' x-form-text x-form-field' type=text name='txtReceiveProduct" + intIndex + "' id='txtReceiveProduct" + intIndex + "' onkeyup='return fnEnterAlphaNumber(event, this);' onkeypress='return fnEnterAlphaNumber(event, this);' style='text-transform: uppercase;width:76%' maxlength=8 size=8  onBlur='fnEnterAlphaNumber(event, this);fnChangedRecordKeys("+ intIndex +");' >";
    strInnerHtml = strInnerHtml+"&nbsp;<img src='images/nav_screen_23.png' id='magnifUser"+intIndex+"' class='magimg' onClick='fnShowPopupReceiveProduct(" + intIndex + ")' width='17' height='16' style='cursor:hand;' >";
    td6.innerHTML = strInnerHtml;

    strInnerHtml = " <input class=' x-form-text x-form-field' type=text name='txtFACurrency" + intIndex + "' id='txtFACurrency" + intIndex + "' onKeyup='return fnEnterOnlyAlpha(event,this);' onkeypress='return fnEnterOnlyAlpha(event,this);' style='text-transform: uppercase;width:67%' maxlength=3 size=5  onBlur='fnEnterOnlyAlpha(event, this);fnChangedRecordKeys("+ intIndex +");' >";
    strInnerHtml = strInnerHtml+"&nbsp;<img src='images/nav_screen_23.png' id='magnifUser"+intIndex+"' class='magimg' onClick='fnShowPopupFACurrency(" + intIndex + ")' width='17' height='16' style='cursor:hand;' >";
    td7.innerHTML = strInnerHtml;

    strInnerHtml = " <select class='chosen-select' style='width:100%' name='lstAllocationFixedAmtStatus"+ intIndex + "'  id='lstAllocationFixedAmtStatus"+ intIndex + "' onChange=\"fnChangedRecordKeys('"+ intIndex +"',this);\" size=1>";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code='select' javaScriptEscape='true'/></option>";
    <% for (NumSubTabVb frNumTab : statusAC){%>
   		strInnerHtml = strInnerHtml + "<option value = '<%=frNumTab.getNumSubTab()%>' ><%=frNumTab.getDescription()%></option>";
	<%}%>
	strInnerHtml = strInnerHtml + " </select>";
	strInnerHtml = strInnerHtml + " <input type='hidden' name='htxtFixedAmtDatabasestatus" + intIndex + "' id='htxtFixedAmtDatabasestatus" + intIndex + "' value='0' >";
	strInnerHtml = strInnerHtml + '<input type="hidden" name="htxtFixedAmtNewflag' + intIndex + '" id="htxtFixedAmtNewflag' + intIndex + '" value="true">';
 	strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtFixedAmtRecordflag" + intIndex + "' id = 'htxtFixedAmtRecordflag" + intIndex + "'> ";
   	strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtFixedAmtStatus" + intIndex + "' id = 'htxtFixedAmtStatus" + intIndex + "' value=-1> ";
   	strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtFixedAmtMaker" + intIndex + "' id = 'htxtFixedAmtMaker" + intIndex + "'> ";
   	strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtFixedAmtVerifier" + intIndex + "' id = 'htxtFixedAmtVerifier" + intIndex + "'> ";    
   	strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtFixedAmtDateCreated" + intIndex + "' id = 'htxtFixedAmtDateCreated" + intIndex + "'> ";
   	strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtFixedAmtDateLastModified" + intIndex + "' id = 'htxtFixedAmtDateLastModified" + intIndex + "'> ";
    td8.innerHTML= strInnerHtml;
 
    strInnerHtml = "<select class='chosen-select' style='width:100%' name='lstFixedAmtRecordIndicator"+ intIndex + "' id='lstFixedAmtRecordIndicator"+ intIndex + "' onChange=\"fnChangedRecordKeys('"+ intIndex +"',this);\" size=1>";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code='select' javaScriptEscape='true'/></option>";
     <% for (NumSubTabVb frNumTab : recordIAC){%>
	   	strInnerHtml = strInnerHtml + "<option value = '<%=frNumTab.getNumSubTab()%>' ><%=frNumTab.getDescription()%></option>";
  	<%}%>
    strInnerHtml = strInnerHtml + " </select>";
	td9.innerHTML= strInnerHtml;
    td10.innerHTML="<label type=text style='text-align:center;width: 80px;color:#000;' name='txtFixedAmtMaker" + intIndex + "' id='txtFixedAmtMaker" + intIndex + "'/>";
    td11.innerHTML="<label type=text style='text-align:center;width: 80px;color:#000;' name='txtFixedAmtVerifier" + intIndex + "' id='txtFixedAmtVerifier" + intIndex + "' />";
   	if(aEnable == true || aEnable == "true")
    	td12.innerHTML= "<a href='#' class=' x-form-text x-form-field' style='cursor:hand;color:#4D6096;' onclick='javascript:fnViewApprovedFixedAmt("+intIndex+");' > <message:message code='view' /> </a>";
   	else
    	td12.innerHTML= "<a style='color: gray;'> <message:message code='view' /> </a>";
    	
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
	e1.appendChild(td12);
	if(intIndex==0){
		tableObj.getElementsByTagName('tbody')[0].appendChild(e1);
	}else{
		if($('#gridTableFixedAmt > tbody > tr#'+intIndex+'').length > 0){
			$('#gridTableFixedAmt > tbody > tr#'+intIndex+'').html(td1);
			$('#gridTableFixedAmt > tbody > tr#'+intIndex+'').append(td2);
			$('#gridTableFixedAmt > tbody > tr#'+intIndex+'').append(td3);
			$('#gridTableFixedAmt > tbody > tr#'+intIndex+'').append(td4);
			$('#gridTableFixedAmt > tbody > tr#'+intIndex+'').append(td5);
			$('#gridTableFixedAmt > tbody > tr#'+intIndex+'').append(td6);
			$('#gridTableFixedAmt > tbody > tr#'+intIndex+'').append(td7);
			$('#gridTableFixedAmt > tbody > tr#'+intIndex+'').append(td8);
			$('#gridTableFixedAmt > tbody > tr#'+intIndex+'').append(td9);
			$('#gridTableFixedAmt > tbody > tr#'+intIndex+'').append(td10);
			$('#gridTableFixedAmt > tbody > tr#'+intIndex+'').append(td11);
			$('#gridTableFixedAmt > tbody > tr#'+intIndex+'').append(td12);
		}else{
			tableObj.getElementsByTagName('tbody')[0].appendChild(e1);
		}
	}
 }
function fnExtraRecAdderFixeAmt(Obj){
    elename = '';
	var intidx = 0
	var check = 0;
	var intCount = document.frmAllocationFixedAmt.htxtAllocationFixedAmt.value;
	for (intidx=intCount-1 ; intidx < intCount ; intidx++){
		check = 0;
		if(!fnDoValidateFixedAmt(intidx)){return false;};
	}
	intidx = intidx + 1;
    addControlsFixedAmt(intidx-1,false,true);
	document.frmAllocationFixedAmt.htxtAllocationFixedAmt.value = intidx ;
	elename = "htxtFixedAmtRecordflag" + (intidx-1);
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

function fnDoValidateFixedAmt(intidx){
	FixedAmtTabs.setActiveTab(0);
	if(!stringHasValue(document.getElementById('txtFixedAmtSequence'+ intidx).value)){
		showAlert("<message:message code='faSequence' javaScriptEscape='true' />", "<message:message code='alertFASequence' javaScriptEscape='true' />", 'error', 'txtFixedAmtSequence'+ intidx);		
		return false;
	}
	if(!stringHasValue(document.getElementById('txtFixedAmount'+ intidx).value)){
		showAlert("<message:message code='fixedAmount' javaScriptEscape='true' />", "<message:message code='alertFixedAmount' javaScriptEscape='true' />", 'error', 'txtFixedAmount'+ intidx);		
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
	$('#txtFACurrency'+ intidx).val($('#txtFACurrency'+ intidx).val().toUpperCase());
	if(!stringHasValue(document.getElementById('txtFACurrency'+ intidx).value)){
		showAlert("<message:message code='faCurrency' javaScriptEscape='true' />", "<message:message code='alertFACurrency' javaScriptEscape='true' />", 'error', 'txtFACurrency'+ intidx);		
		return false;
	}
    if(document.getElementById('lstAllocationFixedAmtStatus'+ intidx).value == -1){
    	document.getElementById('lstAllocationFixedAmtStatus'+ intidx).value = 0;
    	$('#lstAllocationFixedAmtStatus'+intidx).trigger("liszt:updated");
    }
	return true;
}
function changeAddImageFixedAmt(index){
	/* var Obj =  document.getElementById('imgAddCtrlFixedAmt'+index);
	if(Obj.style) { Obj.style.cursor = "";}
	Obj.src='images/minus.gif';
	Obj.disabled=true; */
}
function fnShowPopupReceiveOuc(indx){
    $('#lightcontentreview').css('z-index','1010');
	$('#lightcontentreview').css('left','40%');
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
	$('#lightcontentreview').css('left','40%');
	$('#lightcontentreview').css('top','10%');
	fnProducts("txtReceiveProduct"+indx, '','<message:message code="receiveProduct"/>', '0');
}
function fnShowPopupFACurrency(indx){
    $('#lightcontentreview').css('z-index','1010');
	$('#lightcontentreview').css('left','40%');
	$('#lightcontentreview').css('top','10%');
	fnCurrency("txtFACurrency"+indx, '','<message:message code="faCurrency"/>', '0');
}
function navPageFixedAmt(d){
	var index = parseInt(document.getElementById("txtFixedAmtInternalStatus").value);
	if(index == 0)
		index = index + 1;
	index +=d;
	refreshDataProviderFixedAmt(index);	
}
function refreshDataProviderFixedAmt(start){
	disableKeyFieldsFixedAmt(false);
	  if(ajx_req1){
	  	ajx_req1.abort();
   	}
	document.getElementById("txtFixedAmtCurrentPage").value = start;
	document.getElementById("txtFixedAmtInternalStatus").value = start;
	 var queryString = $("form#frmAllocationFixedAmt").serialize();
	 
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'allocationFixedAmtPgnQuery.html?',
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
<table class="display" id="gridTableFixedAmt" style="width: 100%; !important;">
	<thead>
	<tr>
	  	              
		<th style="width:2%" class="ui-state-default" nowrap><input class=checkbox type="checkbox" name="chkAllFixedAmt" id="chkAllFixedAmt" onClick="javascript:fnSlectAllFixedAmt('chkAllFixedAmt')"/></th>
		<th style="width:6%" class="ui-state-default" nowrap><message:message code="faSequence"/>&nbsp;<font color="#FF0000">*</font></th>
        <th style="width:8%" class="ui-state-default" nowrap><message:message code="fixedAmount" /></th>
        <th style="width:12%" class="ui-state-default" nowrap><message:message code="receiveOuc" /></th>
        <th style="width:15%" class="ui-state-default" nowrap><message:message code="receiveSbu" /></th>
        <th style="width:12%" class="ui-state-default" nowrap><message:message code="receiveProduct" /></th>
        <th style="width:10%"class="ui-state-default" nowrap><message:message code="faCurrency" /></th>
        <th style="width:9%" class="ui-state-default" nowrap><message:message code="status" /></th>
        <th style="width:11%" class="ui-state-default" nowrap><message:message code="recordIndicator" /></th>
        <th style="width:4%" class="ui-state-default" nowrap><message:message code="maker" /></th>
        <th style="width:4%"class="ui-state-default" nowrap><message:message code="verifier" /></th>
        <th  style="width:5%" class="ui-state-default" nowrap><message:message code="review" /></th>
     </tr>
	</thead>
	<tbody></tbody>
</table>
<script type="text/javascript" >
<%if (actionType.equalsIgnoreCase("Clear") == false && allocationFixedAmounts.size() > 0 ){%>
	document.frmAllocationFixedAmt.htxtAllocationFixedAmt.value = <%=allocationFixedAmounts.size()%>
	<%int intidx = 0;
	for(AllocationFixedAmountsVb allocationOucsTempVb : allocationFixedAmounts){
		if(intidx >0){ %> 
<%-- 			changeAddImageFixedAmt('<%=intidx-1%>'); 
 --%>		<%}%>
		<%if(allocationOucsTempVb.getRecordIndicator() == 1){
			if("S".equalsIgnoreCase(strSeverity) && !"QueryResults".equalsIgnoreCase(actionType)){%>
				addControlsFixedAmt(<%=intidx%>,false,false);
			<%}else{%>
				addControlsFixedAmt(<%=intidx%>,true,true);
			<%}%>
		<%}else{%>
			addControlsFixedAmt(<%=intidx%>,false,true);
		<%}
		  if(allocationOucsTempVb.isChecked()){ %>
        	document.getElementById("chkFixedAmt" + <%=intidx%>).checked = true;
         <%}%>
			document.getElementById("txtFixedAmtSequence"+<%=intidx%>).value = "<%=allocationOucsTempVb.getFaSequence() %>";
			document.getElementById("txtFixedAmount"+<%=intidx%>).value = "<%=allocationOucsTempVb.getFixedAmount() %>";			
			document.getElementById("lstReceiveSbu"+<%=intidx%>).value = "<%=allocationOucsTempVb.getVisionSbu()%>";
			document.getElementById("txtReceiveOuc"+<%=intidx%>).value = "<%=allocationOucsTempVb.getReceiveOuc()%>";
			document.getElementById("txtReceiveProduct"+<%=intidx%>).value = "<%=allocationOucsTempVb.getReceiveProduct()%>";
			document.getElementById("txtFACurrency"+<%=intidx%>).value = "<%=allocationOucsTempVb.getFaCurrency()%>";
			document.getElementById("lstAllocationFixedAmtStatus"+<%=intidx%>).value = "<%=allocationOucsTempVb.getFixedAmountStatus()%>";
			document.getElementById("htxtFixedAmtDatabasestatus"+<%=intidx%>).value = "<%=allocationOucsTempVb.getFixedAmountStatus()%>";
			document.getElementById("htxtFixedAmtNewflag" + <%=intidx%>).value="<%=allocationOucsTempVb.isNewRecord()%>";
            document.getElementById("lstFixedAmtRecordIndicator" + <%=intidx%>).value = "<%=allocationOucsTempVb.getRecordIndicator()%>";
     		document.getElementById("htxtFixedAmtDateLastModified"+<%=intidx%>).value = "<%=allocationOucsTempVb.getDateLastModified()%>";
     		document.getElementById("txtFixedAmtMaker" + <%=intidx%>).innerHTML = "<%=allocationOucsTempVb.getMaker()!=0?""+allocationOucsTempVb.getMaker():""%>";
     		document.getElementById("txtFixedAmtVerifier" + <%=intidx%>).innerHTML = "<%=allocationOucsTempVb.getVerifier()!=0?""+allocationOucsTempVb.getVerifier():""%>";
     		document.getElementById("htxtFixedAmtDateCreated"+<%=intidx%>).value = "<%=allocationOucsTempVb.getDateCreation()%>";
			document.getElementById("htxtFixedAmtMaker" + <%=intidx%>).value =  "<%=allocationOucsTempVb.getMaker()!=0?""+allocationOucsTempVb.getMaker():""%>";
			document.getElementById("htxtFixedAmtVerifier" + <%=intidx%>).value = "<%=allocationOucsTempVb.getVerifier()!=0?""+allocationOucsTempVb.getVerifier():""%>";		
	<%intidx++;
	}
	if(intFixedAmtRecCount < 20){
		for(intFixedAmtRecCount=intFixedAmtRecCount+1;intFixedAmtRecCount<21;intFixedAmtRecCount++){
		%>
		$('#gridTableFixedAmt > tbody').append('<tr id="<%=intFixedAmtRecCount-1%>" <%if(intFixedAmtRecCount%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>><td align="center">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td></tr>');
	<%}}
	}else {%>
	createControlsFixedAmt(20, addProfile);
	<%}%>
</script>
<div width="100%" id="divMakerVerifier">
	<div id="addRowGrid">
		<a href="#" title="Add Row" onclick="javascript:fnExtraRecAdderFixeAmt(this);" class="msgButton" style="text-decoration:none;margin:0px !important;border-radius:0px !important;"><message:message code="addRow"/></a>
	</div>
<%if (intFixedAmtRecCount >= 1  && "S".equalsIgnoreCase(strSeverity) && actionType == "QueryResults"){%>
 	<hr id="hrcol">
 	<table style="font-family:Arial;font-weight:bold;font-size:12px;" border="0" width="100%" cellspacing=0 >
   	<tr>
    	<td width="90%" style="visibility: visible;color:#000;" >&nbsp;&nbsp;
     	<message:message code="displayingRecords" /> <%=fixeAmtPgnDisplayMsg%> <message:message code="to" /> <%=fixeAmtPgnDisplayMsgTot%> <message:message code="of" /> <%=fixeAmtRowsCount%>
    	</td>
    	<%if(fixedAmtIndex > 1){%>
    		<td width="100" class="rgt" style="visibility:visible; cursor: pointer;" >
    		<img id = "imgprevious" onclick="navPageFixedAmt(-1)" src="images/prev_on.gif" title="<message:message code="clickToMovePrevious" />" style="cursor:hand;">
    		</td>
    	<%}else{%>
    		<td width="100" class="rgt" style="visibility:visible;" >
    		<img id = "imgprevious" onclick="" src="images/prev_off.gif" title="" >
    		</td>
    	<%}if ((fixedAmtIndex * pageSize) < fixedAmtTotalRows){%>
    		<td width="100" class="left" style="visibility:visible; cursor: pointer;" >
    		<img id = "imgprevious" onclick="navPageFixedAmt(1);" src="images/next_on.gif" title="<message:message code="clickToMoveNext" />" style="cursor:hand;">
    		</td>
    	<%}else{%>
    		<td width="100" class="left" style="visibility:visible;" >
    		<img id = "imgprevious" onclick="" src="images/next_off.gif" title="" >
    		</td>
    	<%}if (intFixedAmtRecCount > intDisplaySize)
    		intFixedAmtRecCount = intDisplaySize ;%>
   </tr>
 </table>
<%}%>
</div>
<style type="text/css">
	#gridTableFixedAmt > tbody > tr > td > .chosen-container-single .chosen-single div b{
  		display:none;
	}
  </style>