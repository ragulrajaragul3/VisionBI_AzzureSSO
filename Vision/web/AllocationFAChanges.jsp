<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%@page import="com.vision.vb.AllocationFAChangeVb"%>
<script>
window.history.forward(-1);
var validateChilds=false;
function fnChangedRecordFixedAmtChng(intRecordno){
	document.getElementById("chkFixedAmtChng"+intRecordno).checked = true;
}
function fnSlectAllFixedAmtChng(chkAllOuc){
	var intCount = document.frmAllocationFixedAmt.htxtAllocationFixedAmtChng.value;
	if(document.getElementById("chkAllFixedAmtChng").checked == true){
	 	for (intidx=0 ; intidx < intCount ; intidx++){
	 		document.getElementById("chkFixedAmtChng"+intidx).checked = true;
	 		}
 	}else{
	 	for (intidx=0 ; intidx < intCount ; intidx++){
	 		document.getElementById("chkFixedAmtChng"+intidx).checked = false;
	 		}
 	}	
 }
function createControlsFixedAmtChng(intVal){
    for(intIndex = 0; intIndex < intVal; intIndex++){
        if(intIndex==0){
        	addControlsFixedAmtChng(intIndex,false,true);
        }else{
        	 var cls="row2";
             if(intIndex%2 ==0){
                 cls="row1";
             }
			$('#gridTableFixedAmtChng > tbody').append('<tr id="'+intIndex+'" class="'+cls+'"><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td></tr>');
        }
    }
} 
function addControlsFixedAmtChng(intIndex,aEnable,enableAddRow){
	var strInnerHtml = "";
    var tableObj = document.getElementById("gridTableFixedAmtChng");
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
    td1.innerHTML="<input class=checkbox type=checkbox name='chkFixedAmtChng" + intIndex + "' id='chkFixedAmtChng" + intIndex + "'>";   
    //Ouc Sequence
    strInnerHtml ="<input class=' x-form-text x-form-field' type=text name='txtFixedAmtChngSequence" + intIndex + "' id='txtFixedAmtChngSequence" + intIndex + "' onkeypress='return blockNonNumbers(this, event, false, false);' style='text-align: right;width:91%' maxlength=6 size=5  onBlur='fnChangedRecordFixedAmtChng("+ intIndex +");' >";
    strInnerHtml = strInnerHtml + '<input type="hidden" name="htxtnewflagOuc'+ intIndex + '" value="true">';
    td2.innerHTML= strInnerHtml;

    td3.innerHTML="<input class=' x-form-text x-form-field' type='text' name='txtChngApporationValue"+ intIndex + "' id='txtChngApporationValue"+ intIndex + "' value='' style='text-align:right;' size=30 maxlength=16 onKeyPress='return blockNonNumbers(this, event, true, true);' onBlur='extractNumber(this,13,2,true);fnAddComma(this, 2);fnChangedRecordKeys("+ intIndex +");' onKeyUp='extractNumber(this,13,2,true);'>";    

    strInnerHtml ="<input class=' x-form-text x-form-field' type=text name='txtChngReceiveOuc" + intIndex + "' id='txtChngReceiveOuc" + intIndex + "' onkeyup='return fnEnterAlphaNumber(event, this);' onkeypress='return fnEnterAlphaNumber(event, this);' style='text-transform: uppercase;width:76%'  maxlength=10 size=10  onBlur='fnEnterAlphaNumber(event, this);fnChangedRecordFixedAmtChng("+ intIndex +");' >";
    strInnerHtml = strInnerHtml+"&nbsp;<img src='images/nav_screen_23.png' class='magimg' id='magnifUser"+intIndex+"' onClick='fnShowPopupChngReceiveOuc(" + intIndex + ")' width='17' height='16' style='cursor:hand;' >"; 
    td4.innerHTML= strInnerHtml;

    strInnerHtml ="<select class='chosen-select' style='width:100%' name='lstChngReceiveSbu" + intIndex + "' id='lstChngReceiveSbu" + intIndex + "'  onChange=fnChangedRecordFixedAmtChng("+ intIndex +"); size=1 >";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code='select' javaScriptEscape='true'/></option>";
    <% for (AlphaSubTabVb alphaSubTabVb : visionSbuAC){%>
		strInnerHtml = strInnerHtml + "<option value = '<%=alphaSubTabVb.getAlphaSubTab()%>' ><%=alphaSubTabVb.getDescription()%></option>";
	<%}%>
	strInnerHtml = strInnerHtml + " </select>";
    td5.innerHTML= strInnerHtml;

     strInnerHtml = "<input class=' x-form-text x-form-field' type=text name='txtChngReceiveProduct" + intIndex + "' id='txtChngReceiveProduct" + intIndex + "' onkeyup='return fnEnterAlphaNumber(event, this);' onkeypress='return fnEnterAlphaNumber(event, this);' style='text-transform: uppercase;width:76%' maxlength=8 size=8  onBlur='fnEnterAlphaNumber(event, this);fnChangedRecordFixedAmtChng("+ intIndex +");' >";
    strInnerHtml  = strInnerHtml+"&nbsp;<img src='images/nav_screen_23.png' id='magnifUser"+intIndex+"' class='magimg' onClick='fnShowPopupChngReceiveProduct(" + intIndex + ")' width='17' height='16' style='cursor:hand;' >";
    td6.innerHTML = strInnerHtml;

    strInnerHtml = "<input class=' x-form-text x-form-field' type=text name='txtFAChngCurrency" + intIndex + "' id='txtFAChngCurrency" + intIndex + "' onKeyup='return fnEnterOnlyAlpha(event,this);' onkeypress='return fnEnterOnlyAlpha(event,this);' style='text-transform: uppercase;width:67%' maxlength=3 size=5  onBlur='fnEnterOnlyAlpha(event, this);fnChangedRecordKeys("+ intIndex +");' >";
    strInnerHtml = strInnerHtml+"&nbsp;<img src='images/nav_screen_23.png' id='magnifUser"+intIndex+"' class='magimg' onClick='fnShowPopupFAChngCurrency(" + intIndex + ")' width='17' height='16' style='cursor:hand;' >";
    td7.innerHTML= strInnerHtml;
        
    strInnerHtml = "<select class='chosen-select' style='width:100%' name='lstAllocationFixedAmtChngStatus"+ intIndex + "'  id='lstAllocationFixedAmtChngStatus"+ intIndex + "' onChange=\"fnChangedRecordFixedAmtChng('"+ intIndex +"',this);\" size=1>";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code='select' javaScriptEscape='true'/></option>";
    <% for (NumSubTabVb frNumTab : statusAC){%>
   		strInnerHtml = strInnerHtml + "<option value = '<%=frNumTab.getNumSubTab()%>' ><%=frNumTab.getDescription()%></option>";
	<%}%>
	strInnerHtml = strInnerHtml + " </select>";
	strInnerHtml = strInnerHtml + " <input type='hidden' name='htxtFixedAmtChngDatabasestatus" + intIndex + "' id='htxtFixedAmtChngDatabasestatus" + intIndex + "' value='0' >";
	strInnerHtml = strInnerHtml + '<input type="hidden" name="htxtFixedAmtChngNewflag' + intIndex + '" id="htxtFixedAmtChngNewflag' + intIndex + '" value="true">';
   	strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtFixedAmtChngRecordflag" + intIndex + "' id = 'htxtFixedAmtChngRecordflag" + intIndex + "'> ";
   	strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtFixedAmtChngStatus" + intIndex + "' id = 'htxtFixedAmtChngStatus" + intIndex + "' value=-1> ";
   	strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtFixedAmtChngMaker" + intIndex + "' id = 'htxtFixedAmtChngMaker" + intIndex + "'> ";
   	strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtFixedAmtChngVerifier" + intIndex + "' id = 'htxtFixedAmtChngVerifier" + intIndex + "'> ";    
   	strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtFixedAmtChngDateCreated" + intIndex + "' id = 'htxtFixedAmtChngDateCreated" + intIndex + "'> ";
   	strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtFixedAmtChngDateLastModified" + intIndex + "' id = 'htxtFixedAmtChngDateLastModified" + intIndex + "'> ";
    td8.innerHTML= strInnerHtml;
 
    strInnerHtml = " <select class='chosen-select' style='width:100%' name='lstFixedAmtChngRecordIndicator"+ intIndex + "' id='lstFixedAmtChngRecordIndicator"+ intIndex + "' onChange=\"fnChangedRecordFixedAmtChng('"+ intIndex +"',this);\" size=1>";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code='select' javaScriptEscape='true'/></option>";
     <% for (NumSubTabVb frNumTab : recordIAC){%>
	   	strInnerHtml = strInnerHtml + "<option value = '<%=frNumTab.getNumSubTab()%>' ><%=frNumTab.getDescription()%></option>";
  	<%}%>
    strInnerHtml = strInnerHtml + " </select>";
	td9.innerHTML= strInnerHtml;
    //Maker
    td10.innerHTML=  "<label type=text style='text-align:center;width: 80px;color:#000;' name='txtFixedAmtChngMaker" + intIndex + "' id='txtFixedAmtChngMaker" + intIndex + "'/>";
    //Verifier
    td11.innerHTML=   " <label type=text style='text-align:center;width: 80px;color:#000;' name='txtFixedAmtChngVerifier" + intIndex + "' id='txtFixedAmtChngVerifier" + intIndex + "' />";
   	if(aEnable == true || aEnable == "true")
    	td12.innerHTML= "<a href='#' class=' x-form-text x-form-field' style='cursor:hand;color:#4D6096;' onclick='javascript:fnViewApprovedFixedAmtChng("+intIndex+");' > <message:message code='view' /> </a>";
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
		if($('#gridTableFixedAmtChng > tbody > tr#'+intIndex+'').length > 0){
			$('#gridTableFixedAmtChng > tbody > tr#'+intIndex+'').html(td1);
			$('#gridTableFixedAmtChng > tbody > tr#'+intIndex+'').append(td2);
			$('#gridTableFixedAmtChng > tbody > tr#'+intIndex+'').append(td3);
			$('#gridTableFixedAmtChng > tbody > tr#'+intIndex+'').append(td4);
			$('#gridTableFixedAmtChng > tbody > tr#'+intIndex+'').append(td5);
			$('#gridTableFixedAmtChng > tbody > tr#'+intIndex+'').append(td6);
			$('#gridTableFixedAmtChng > tbody > tr#'+intIndex+'').append(td7);
			$('#gridTableFixedAmtChng > tbody > tr#'+intIndex+'').append(td8);
			$('#gridTableFixedAmtChng > tbody > tr#'+intIndex+'').append(td9);
			$('#gridTableFixedAmtChng > tbody > tr#'+intIndex+'').append(td10);
			$('#gridTableFixedAmtChng > tbody > tr#'+intIndex+'').append(td11);
			$('#gridTableFixedAmtChng > tbody > tr#'+intIndex+'').append(td12);
		}else{
			tableObj.getElementsByTagName('tbody')[0].appendChild(e1);
		}
	}
 }
function fnExtraRecAdderFixedAmtChng(Obj){
    elename = '';
	var intidx = 0
	var check = 0;
	var intCount = document.frmAllocationFixedAmt.htxtAllocationFixedAmtChng.value;
	for (intidx=intCount-1 ; intidx < intCount ; intidx++){
		check = 0;
		if(!fnDoValidateFixedAmtChng(intidx)){return false;};
	}
	intidx = intidx + 1;
    addControlsFixedAmtChng(intidx-1,false,true);
	document.frmAllocationFixedAmt.htxtAllocationFixedAmtChng.value = intidx ;
	elename = "htxtFixedAmtChngRecordflag" + (intidx-1);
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

function fnDoValidateFixedAmtChng(intidx){
	FixedAmtTabs.setActiveTab(1);
	if(!stringHasValue(document.getElementById('txtFixedAmtChngSequence'+ intidx).value)){
		showAlert("<message:message code='faSequence' javaScriptEscape='true' />", "<message:message code='alertFAChangeSequence' javaScriptEscape='true' />", 'error', 'txtFixedAmtChngSequence'+ intidx);		
		return false;
	}
	if(!stringHasValue(document.getElementById('txtChngApporationValue'+ intidx).value)){
		showAlert("<message:message code='fixedAmount' javaScriptEscape='true' />", "<message:message code='alertFixedAmount' javaScriptEscape='true' />", 'error', 'txtChngApporationValue'+ intidx);		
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
	$('#txtFAChngCurrency'+ intidx).val($('#txtFAChngCurrency'+ intidx).val().toUpperCase());
	if(!stringHasValue(document.getElementById('txtFAChngCurrency'+ intidx).value)){
		showAlert("<message:message code='faCurrency' javaScriptEscape='true' />", "<message:message code='alertFACurrency' javaScriptEscape='true' />", 'error', 'txtFAChngCurrency'+ intidx);		
		return false;
	}
    if(document.getElementById('lstAllocationFixedAmtChngStatus'+ intidx).value == -1){
    	document.getElementById('lstAllocationFixedAmtChngStatus'+ intidx).value = 0;
    	$('#lstAllocationFixedAmtChngStatus'+intidx).trigger("liszt:updated");
    }
	return true;
}
function changeAddImageFixedAmtChng(index){
	/* var Obj =  document.getElementById('imgAddCtrlFixedAmtChng'+index);
	if(Obj.style) { Obj.style.cursor = "";}
	Obj.src='images/minus.gif';
	Obj.disabled=true; */
}
function fnShowPopupFAChngCurrency(indx){
    $('#lightcontentreview').css('z-index','1010');
	$('#lightcontentreview').css('left','40%');
	$('#lightcontentreview').css('top','10%');
	fnCurrency("txtFAChngCurrency"+indx, '','<message:message code="faCurrency"/>', '0');
}
function fnShowPopupChngReceiveOuc(indx){
    $('#lightcontentreview').css('z-index','1010');
	$('#lightcontentreview').css('left','40%');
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
	$('#lightcontentreview').css('left','40%');
	$('#lightcontentreview').css('top','10%');
	fnProducts("txtChngReceiveProduct"+indx, '','<message:message code="receiveProduct"/>', '0');
}
function navPageFixedAmtChng(d){
	var index = parseInt(document.getElementById("txtFixedAmtChngInternalStatus").value);
	if(index == 0)
		index = index + 1;
	index +=d;
	refreshDataProviderFixedAmtChng(index);	
}
function refreshDataProviderFixedAmtChng(start){
	disableKeyFieldsFixedAmt(false);
    if(ajx_req1){
	  	ajx_req1.abort();
   	}
	document.getElementById("txtFixedAmtChngCurrentPage").value = start;
	document.getElementById("txtFixedAmtChngInternalStatus").value = start;
	var queryString = $("form#frmAllocationFixedAmt").serialize();

	fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'allocationFixedAmtChngPgnQuery.html?',
		type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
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
	if(document.getElementById('lstFixedAmtChngDataSource').value == "-1"){
		showAlert("<message:message code='dataSource' javaScriptEscape='true' />", "<message:message code='alertPleaseEelectValueForDataSource' javaScriptEscape='true' />", 'error', 'lstFixedAmtChngDataSource');
		return false;
	}
	if(document.getElementById('lstFixedAmtChngStartMonth').value == "-1"){
		showAlert("<message:message code='startMonth' javaScriptEscape='true' />", "<message:message code='alertStartMonth' javaScriptEscape='true' />", 'error', 'lstFixedAmtChngStartMonth');
		return false;
	}
	disableKeyFieldsFixedAmt(false);
	document.getElementById("txtFixedAmtChngCurrentPage").value = 0;
	document.getElementById("txtFixedAmtChngInternalStatus").value = 0;
	var queryString = $("form#frmAllocationFixedAmt").serialize();
	
	if(ajx_req1){
	  	ajx_req1.abort();
   	}
		fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'allocationFixedAmtChange.html',
		type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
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
			FixedAmtTabs.setActiveTab(1);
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
<table class="display" id="gridTableFixedAmtChng" style="width: 100%; !important;">
	<thead>
	<tr>
		<th style="width:2%" class="ui-state-default" nowrap><input class=checkbox type="checkbox" name="chkAllFixedAmtChng" id="chkAllFixedAmtChng" onClick="javascript:fnSlectAllFixedAmtChng('chkAllFixedAmtChng')"/></th>
		<th style="width:6%" class="ui-state-default" nowrap><message:message code="faSequence"/>&nbsp;<font color="#FF0000">*</font></th>
        <th style="width:7%" class="ui-state-default" nowrap><message:message code="fixedAmount" /></th>
        <th style="width:12%" class="ui-state-default" nowrap><message:message code="receiveOuc" /></th>
        <th style="width:15%" class="ui-state-default" nowrap><message:message code="receiveSbu" /></th>
        <th style="width:12%" class="ui-state-default" nowrap><message:message code="receiveProduct" /></th>
        <th style="width:10%"class="ui-state-default" nowrap><message:message code="faCurrency" /></th>
        <th style="width:9%" class="ui-state-default" nowrap><message:message code="status" /></th>
        <th style="width:12%" class="ui-state-default" nowrap><message:message code="recordIndicator" /></th>
        <th style="width:5%" class="ui-state-default" nowrap><message:message code="maker" /></th>
        <th style="width:5%"class="ui-state-default" nowrap><message:message code="verifier" /></th>
        <th  style="width:5%" class="ui-state-default" nowrap><message:message code="review" /></th>
     </tr>
	</thead>
	<tbody></tbody>
</table>
<script type="text/javascript" >
<%if (actionType.equalsIgnoreCase("Clear") == false && allocationFAChanges.size() > 0 ){%>
	document.frmAllocationFixedAmt.htxtAllocationFixedAmtChng.value = <%=allocationFAChanges.size()%>
	<%int intidx = 0;
	for(AllocationFAChangeVb allocationFixedAmtChangesTempVb : allocationFAChanges){
		if(intidx >0){ %> 
			<%-- changeAddImageFixedAmtChng('<%=intidx-1%>');  --%>
		<%}%>
		<%if(allocationFixedAmtChangesTempVb.getRecordIndicator() == 1){
			if("S".equalsIgnoreCase(strSeverity) && !"QueryResults".equalsIgnoreCase(actionType)){%>
				addControlsFixedAmtChng(<%=intidx%>,false,false);
			<%}else{%>
				addControlsFixedAmtChng(<%=intidx%>,true,true);
			<%}%>
		<%}else{%>
			addControlsFixedAmtChng(<%=intidx%>,false,true);
		<%}
		  if(allocationFixedAmtChangesTempVb.isChecked()){ %>
        	document.getElementById("chkFixedAmtChng" + <%=intidx%>).checked = true;
         <%}%>
			document.getElementById("txtFixedAmtChngSequence"+<%=intidx%>).value = "<%=allocationFixedAmtChangesTempVb.getFaSequence()%>";
			document.getElementById("txtChngApporationValue"+<%=intidx%>).value = "<%=allocationFixedAmtChangesTempVb.getFixedAmount() %>";
			document.getElementById("lstChngReceiveSbu"+<%=intidx%>).value = "<%=allocationFixedAmtChangesTempVb.getVisionSbu()%>";
			document.getElementById("txtChngReceiveOuc"+<%=intidx%>).value = "<%=allocationFixedAmtChangesTempVb.getReceiveOuc()%>";
			document.getElementById("txtChngReceiveProduct"+<%=intidx%>).value = "<%=allocationFixedAmtChangesTempVb.getReceiveProduct()%>";
			document.getElementById("txtFAChngCurrency"+<%=intidx%>).value = "<%=allocationFixedAmtChangesTempVb.getFaCurrency()%>";
			document.getElementById("lstAllocationFixedAmtChngStatus"+<%=intidx%>).value = "<%=allocationFixedAmtChangesTempVb.getFaChangeStatus()%>";
			document.getElementById("htxtFixedAmtChngDatabasestatus"+<%=intidx%>).value = "<%=allocationFixedAmtChangesTempVb.getFaChangeStatus()%>";
			document.getElementById("htxtFixedAmtChngNewflag" + <%=intidx%>).value="<%=allocationFixedAmtChangesTempVb.isNewRecord()%>";
            document.getElementById("lstFixedAmtChngRecordIndicator" + <%=intidx%>).value = "<%=allocationFixedAmtChangesTempVb.getRecordIndicator()%>";
     		document.getElementById("htxtFixedAmtChngDateLastModified"+<%=intidx%>).value = "<%=allocationFixedAmtChangesTempVb.getDateLastModified()%>";
     		document.getElementById("txtFixedAmtChngMaker" + <%=intidx%>).innerHTML = "<%=allocationFixedAmtChangesTempVb.getMaker()!=0?""+allocationFixedAmtChangesTempVb.getMaker():""%>";
     		document.getElementById("txtFixedAmtChngVerifier" + <%=intidx%>).innerHTML = "<%=allocationFixedAmtChangesTempVb.getVerifier()!=0?""+allocationFixedAmtChangesTempVb.getVerifier():""%>";
     		document.getElementById("htxtFixedAmtChngDateCreated"+<%=intidx%>).value = "<%=allocationFixedAmtChangesTempVb.getDateCreation()%>";
			document.getElementById("htxtFixedAmtChngMaker" + <%=intidx%>).value =  "<%=allocationFixedAmtChangesTempVb.getMaker()!=0?""+allocationFixedAmtChangesTempVb.getMaker():""%>";
			document.getElementById("htxtFixedAmtChngVerifier" + <%=intidx%>).value = "<%=allocationFixedAmtChangesTempVb.getVerifier()!=0?""+allocationFixedAmtChangesTempVb.getVerifier():""%>";		
	<%intidx++;
	}
if(intFixedAmtChngRecCount < 20){
	for(intFixedAmtChngRecCount=intFixedAmtChngRecCount+1;intFixedAmtChngRecCount<21;intFixedAmtChngRecCount++){
	%>
	$('#gridTableFixedAmtChng > tbody').append('<tr id="<%=intFixedAmtChngRecCount-1%>" <%if(intFixedAmtChngRecCount%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>><td align="center">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td></tr>');
<%}}
}else {%>
createControlsFixedAmtChng(20, addProfile);
<%}%>
</script>
<div width="100%" id="divMakerVerifier">
	<div id="addRowGrid">
		<a href="#" title="Add Row" onclick="javascript:fnExtraRecAdderFixedAmtChng(this);" class="msgButton" style="text-decoration:none;margin:0px !important;border-radius:0px !important;"><message:message code="addRow"/></a>
	</div>
<%if (intFixedAmtChngRecCount >= 1  && "S".equalsIgnoreCase(strSeverity) && actionType == "QueryResults"){%>
 	<hr id="hrcol">
 	<table style="font-family:Arial;font-weight:bold;font-size:12px;" border="0" width="100%" cellspacing=0 >
   	<tr>
    	<td width="90%" style="visibility: visible;color:#000;" >&nbsp;&nbsp;
     	<message:message code="displayingRecords" /> <%=fixedAmtChngPgnDisplayMsg%> <message:message code="to" /> <%=fixedAmtChngPgnDisplayMsgTot%> <message:message code="of" /> <%=fixedAmtChngRowsCount%>
    	</td>
    	<%if(fixedAmtChangesIndex > 1){%>
    		<td width="100" class="rgt" style="visibility:visible; cursor: pointer;" >
    		<img id = "imgprevious" onclick="navPageFixedAmtChng(-1)" src="images/prev_on.gif" title="<message:message code="clickToMovePrevious" />" style="cursor:hand;">
    		</td>
    	<%}else{%>
    		<td width="100" class="rgt" style="visibility:visible;" >
    		<img id = "imgprevious" onclick="" src="images/prev_off.gif" title="" >
    		</td>
    	<%}if ((fixedAmtChangesIndex * pageSize) < fixedAmtChangesTotalRows){%>
    		<td width="100" class="left" style="visibility:visible; cursor: pointer;" >
    		<img id = "imgprevious" onclick="navPageFixedAmtChng(1);" src="images/next_on.gif" title="<message:message code="clickToMoveNext" />" style="cursor:hand;">
    		</td>
    	<%}else{%>
    		<td width="100" class="left" style="visibility:visible;" >
    		<img id = "imgprevious" onclick="" src="images/next_off.gif" title="" >
    		</td>
    	<%}if (intFixedAmtChngRecCount > intDisplaySize)
    		intFixedAmtChngRecCount = intDisplaySize ;%>
   </tr>
 </table>
<%}%>
</div>
<style type="text/css">
	#gridTableFixedAmtChng > tbody > tr > td > .chosen-container-single .chosen-single div b{
  		display:none;
	}
  </style>