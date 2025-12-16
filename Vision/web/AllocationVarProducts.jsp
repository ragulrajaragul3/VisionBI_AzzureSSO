<%@page import="com.vision.vb.AllocationVarKeyProductVb"%>
<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%	/* JSP Variables Initialisation */
AllocationVarKeyProductVb voBProductsVb = null;
AllocationVarKeyProductVb vObjProductPend = null;
%>
<script>
window.history.forward(-1);
var validateChilds=false;
function fnChangedRecordVarProduct(intRecordno){
	document.getElementById("chkVarProduct"+intRecordno).checked = true;
}
function fnSlectAllVarProduct(chkAllProduct){
	var intCount = document.frmAllocationVariableKeys.htxtAllocationVarProducts.value;
	if(document.getElementById("chkAllVarProducts").checked == true){
	 	for (intidx=0 ; intidx < intCount ; intidx++){
	 		document.getElementById("chkVarProduct"+intidx).checked = true;
	 		}
 	}else{
	 	for (intidx=0 ; intidx < intCount ; intidx++){
	 		document.getElementById("chkVarProduct"+intidx).checked = false;
	 		}
 	}	
 }
function createControlsVarProduct(intVal){
	for(intIndex = 0; intIndex < intVal; intIndex++){
	    if(intIndex==0){
	    	addControlsVarProduct(intIndex,false,true);
	    }else{
	    	 var cls="row2";
	         if(intIndex%2 ==0){
	             cls="row1";
	         }
			$('#gridTableVarProduct > tbody').append('<tr id="'+intIndex+'" class="'+cls+'"><td align="center">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td></tr>');
	    }
	}
}

function addControlsVarProduct(intIndex,aEnable,enableAddRow){
	var strInnerHtml = "";
    var tableObj = document.getElementById("gridTableVarProduct");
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
    td1.innerHTML= " <input class=checkbox type=checkbox name='chkVarProduct" + intIndex + "' id='chkVarProduct" + intIndex + "'>";   
    //Product Sequence
    strInnerHtml = " <input class=' x-form-text x-form-field' type=text name='txtVarProductSequence" + intIndex + "' id='txtVarProductSequence" + intIndex + "' onkeypress='return blockNonNumbers(this, event, false, false)' style='color:#000 !important;text-align: right;width:92%' maxlength=6 size=11  onBlur='fnChangedRecordVarProduct("+ intIndex +");' >";
    strInnerHtml = strInnerHtml + '<input type="hidden" name="htxtnewflagProduct'+ intIndex + '" value="true">';
    td2.innerHTML= strInnerHtml;
    //Attribtue Level
    strInnerHtml = "<select class='chosen-select' style='width:100%' name='lstVarProductAttributeLevel" + intIndex + "' id='lstVarProductAttributeLevel" + intIndex + "'  onChange=fnChangedRecordVarProduct("+ intIndex +"); size=1 >";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code='select' javaScriptEscape='true'/></option>";
    <% for (AlphaSubTabVb alphaSubTabVb : productAttributeLevelAC){%>
		strInnerHtml = strInnerHtml + "<option value = '<%=alphaSubTabVb.getAlphaSubTab()%>' ><%=alphaSubTabVb.getDescription()%></option>";
	<%}%>
	strInnerHtml = strInnerHtml + " </select>";
    td3.innerHTML= strInnerHtml;

    strInnerHtml = " <input class=' x-form-text x-form-field' type=text name='txtVarStartProduct" + intIndex + "' id='txtVarStartProduct" + intIndex + "' onkeyup='return fnEnterAlphaNumber(event, this);' onkeypress='return fnEnterAlphaNumber(event, this);' style='text-transform: uppercase;width:80%'  maxlength=10 size=17  onBlur='fnEnterAlphaNumber(event, this);fnChangedRecordVarProduct("+ intIndex +");' >";
    strInnerHtml = strInnerHtml+"&nbsp;<img src='images/nav_screen_23.png' class='magimg' id='magnifUser"+intIndex+"' onClick='fnShowPopupVarProductStart(" + intIndex + ")' width='17' height='16' style='cursor:hand;' >"; 
    td4.innerHTML = strInnerHtml;    

     strInnerHtml = " <input class=' x-form-text x-form-field' type=text name='txtVarEndProduct" + intIndex + "' id='txtVarEndProduct" + intIndex + "' onkeyup='return fnEnterAlphaNumber(event, this);' onkeypress='return fnEnterAlphaNumber(event, this);' style='text-transform: uppercase;width:80%' maxlength=10 size=17  onBlur='fnEnterAlphaNumber(event, this);fnChangedRecordVarProduct("+ intIndex +");' >";
    strInnerHtml = strInnerHtml+"&nbsp;<img src='images/nav_screen_23.png' id='magnifUser"+intIndex+"' class='magimg' onClick='fnShowPopupVarProductEnd(" + intIndex + ")' width='17' height='16' style='cursor:hand;' >";
    td5.innerHTML = strInnerHtml;
    //Product Attribute Status
    strInnerHtml = "<select class='chosen-select' style='width:100%' name='lstVarAllocationProductStatus"+ intIndex + "'  id='lstVarAllocationProductStatus"+ intIndex + "' onChange=\"fnChangedRecordVarProduct('"+ intIndex +"',this);\" size=1>";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code='select' javaScriptEscape='true'/></option>";
    <% for (NumSubTabVb frNumTab : statusAC){%>
   		strInnerHtml = strInnerHtml + "<option value = '<%=frNumTab.getNumSubTab()%>' ><%=frNumTab.getDescription()%></option>";
	<%}%>
    strInnerHtml = strInnerHtml + " </select>";
	strInnerHtml = strInnerHtml + " <input type='hidden' name='htxtVarProductDatabasestatus" + intIndex + "' id='htxtVarProductDatabasestatus" + intIndex + "' value='0' >";
	strInnerHtml = strInnerHtml + '<input type="hidden" name="htxtVarProductNewflag' + intIndex + '" id="htxtVarProductNewflag' + intIndex + '" value="true">';
    td6.innerHTML= strInnerHtml;
     //Record Indicator 
    strInnerHtml = "<select class='chosen-select' style='width:100%' name='lstVarProductRecordIndicator"+ intIndex + "' id='lstVarProductRecordIndicator"+ intIndex + "' onChange=\"fnChangedRecordVarProduct('"+ intIndex +"',this);\" size=1>";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code='select' javaScriptEscape='true'/></option>";
     <% for (NumSubTabVb frNumTab : recordIAC){%>
	   	strInnerHtml = strInnerHtml + "<option value = '<%=frNumTab.getNumSubTab()%>' ><%=frNumTab.getDescription()%></option>";
  	<%}%>
    strInnerHtml = strInnerHtml + " </select>";
   	strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtProductRecordflag" + intIndex + "' id = 'htxtProductRecordflag" + intIndex + "'> ";
   	strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtProductStatus" + intIndex + "' id = 'htxtProductStatus" + intIndex + "' value=-1> ";
   	strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtVarProductMaker" + intIndex + "' id = 'htxtVarProductMaker" + intIndex + "'> ";
   	strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtVarProductVerifier" + intIndex + "' id = 'htxtVarProductVerifier" + intIndex + "'> ";    
   	strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtVarProductDateCreated" + intIndex + "' id = 'htxtVarProductDateCreated" + intIndex + "'> ";
   	strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtVarProductDateLastModified" + intIndex + "' id = 'htxtVarProductDateLastModified" + intIndex + "'> ";
	td7.innerHTML= strInnerHtml;
    //Maker
    td8.innerHTML=  "<label type=text style='text-align:center;width: 80px;color:#000;' name='txtVarProductMaker" + intIndex + "' id='txtVarProductMaker" + intIndex + "'/>";
    //Verifier
    td9.innerHTML=   " <label type=text style='text-align:center;width: 80px;color:#000;' name='txtVarProductVerifier" + intIndex + "' id='txtVarProductVerifier" + intIndex + "' />";
   	if(aEnable == true || aEnable == "true")
    	td10.innerHTML= "<a href='#'  style='cursor:hand;color:#4D6096;' class=' x-form-text x-form-field' onclick='javascript:fnViewApprovedVarProduct("+intIndex+");' > <message:message code='view' /> </a>";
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
		if($('#gridTableVarProduct > tbody > tr#'+intIndex+'').length > 0){
			$('#gridTableVarProduct > tbody > tr#'+intIndex+'').html(td1);
			$('#gridTableVarProduct > tbody > tr#'+intIndex+'').append(td2);
			$('#gridTableVarProduct > tbody > tr#'+intIndex+'').append(td3);
			$('#gridTableVarProduct > tbody > tr#'+intIndex+'').append(td4);
			$('#gridTableVarProduct > tbody > tr#'+intIndex+'').append(td5);
			$('#gridTableVarProduct > tbody > tr#'+intIndex+'').append(td6);
			$('#gridTableVarProduct > tbody > tr#'+intIndex+'').append(td7);
			$('#gridTableVarProduct > tbody > tr#'+intIndex+'').append(td8);
			$('#gridTableVarProduct > tbody > tr#'+intIndex+'').append(td9);
			$('#gridTableVarProduct > tbody > tr#'+intIndex+'').append(td10);
		}else{
			tableObj.getElementsByTagName('tbody')[0].appendChild(e1);
		}
	}
 }
function fnExtraRecAdderVarProducts(Obj){
    elename = '';
	var intidx = 0
	var check = 0;
	var intCount = document.frmAllocationVariableKeys.htxtAllocationVarProducts.value;
	for (intidx=intCount-1 ; intidx < intCount ; intidx++){
		check = 0;
		if(!fnDoValidateVarProduct(intidx)){return false;};
	}
	  intidx = intidx + 1;
      addControlsVarProduct(intidx-1,false,true);
	  document.frmAllocationVariableKeys.htxtAllocationVarProducts.value = intidx ;
	  elename = "htxtProductRecordflag" + (intidx-1);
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
function fnDoValidateVarProduct(intidx){
	varKeyTabs.setActiveTab(2);
	if(!stringHasValue(document.getElementById('txtVarProductSequence'+ intidx).value)){
		showAlert("<message:message code='sequence' javaScriptEscape='true' />", "<message:message code='alertProductSequence' javaScriptEscape='true' />", 'error', 'txtVarProductSequence'+ intidx);		
		return false;
	}
	if(document.getElementById('lstVarProductAttributeLevel'+ intidx).value == '-1'){
		showAlert("<message:message code='productAttributeLevel' javaScriptEscape='true' />", "<message:message code='alertProductAttributeLevel' javaScriptEscape='true' />", 'error', 'lstVarProductAttributeLevel'+ intidx);		
		return false;
	}
	if(!stringHasValue(document.getElementById('txtVarStartProduct'+ intidx).value)){
		showAlert("<message:message code='startProduct' javaScriptEscape='true' />", "<message:message code='alertStartProduct' javaScriptEscape='true' />", 'error', 'txtVarStartProduct'+ intidx);		
		return false;
	}
	if(!stringHasValue(document.getElementById('txtVarEndProduct'+ intidx).value)){
		showAlert("<message:message code='endProduct' javaScriptEscape='true' />", "<message:message code='alertEndProduct' javaScriptEscape='true' />", 'error', 'txtVarEndProduct'+ intidx);		
		return false;
	}
    if(document.getElementById('lstVarAllocationProductStatus'+ intidx).value == -1){
    	document.getElementById('lstVarAllocationProductStatus'+ intidx).value = 0;
    }
	return true;
}
function changeAddImageVarProduct(index){
	/* var Obj =  document.getElementById('imgAddCtrlVarProduct'+index);
	if(Obj.style) { Obj.style.cursor = "";}
	Obj.src='images/minus.gif';
	Obj.disabled=true; */
}
function fnShowPopupVarProductStart(indx){
	var productLevel = document.getElementById("lstVarProductAttributeLevel"+indx);
	if(productLevel.value == "-1"){
		showAlert("<message:message code='productAttributeLevel' javaScriptEscape='true' />", "<message:message code='alertProductAttributeLevel' javaScriptEscape='true' />", 'error', 'lstVarProductAttributeLevel'+indx);
		return;
	}
    $('#lightcontentreview').css('z-index','1010');
	$('#lightcontentreview').css('left','30%');
	$('#lightcontentreview').css('top','10%');
	if(productLevel.value != "0")
		pop1 = fnProductAttribute("txtVarStartProduct"+indx, '',productLevel.value,'<message:message code="startProduct"/>');
	else
		pop1 = fnProducts("txtVarStartProduct"+indx, '','<message:message code="startProduct"/>',0);
}
function fnShowPopupVarProductEnd(indx){
	var productLevel = document.getElementById("lstVarProductAttributeLevel"+indx);
	if(productLevel.value == "-1"){
		showAlert("<message:message code='productAttributeLevel' javaScriptEscape='true' />", "<message:message code='alertProductAttributeLevel' javaScriptEscape='true' />", 'error', 'lstVarProductAttributeLevel'+indx);
		return;
	}
    $('#lightcontentreview').css('z-index','1010');
	$('#lightcontentreview').css('left','30%');
	$('#lightcontentreview').css('top','10%');
	if(productLevel.value != "0")
		pop1 = fnProductAttribute("txtVarEndProduct"+indx, '',productLevel.value,'<message:message code="endProduct"/>');
	else
		pop1 = fnProducts("txtVarEndProduct"+indx, '','<message:message code="endProduct"/>',0);
}
function navPageVarProduct(d){
	var index = parseInt(document.getElementById("txtVarProductInternalStatus").value);
	if(index == 0)
		index = index + 1;
	index +=d;
	refreshDataProviderVarProduct(index);	
}
function refreshDataProviderVarProduct(start){
	disableKeyFieldsVarKeys(false);
    if(ajx_req1){
	  	ajx_req1.abort();
   	}
	document.getElementById("txtVarProductCurrentPage").value = start;
	document.getElementById("txtVarProductInternalStatus").value = start;
    var queryString = $("form#frmAllocationVariableKeys").serialize();
    
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'allocationVarProductsPgnQuery.html?',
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
				 	activeGrid(3);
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
<table class="display" id="gridTableVarProduct" style="width: 100%; !important;">
	<thead>
	<tr>
		<th style="width: 3%" class="ui-state-default" nowrap><input class=checkbox type="checkbox" name="chkAllVarProducts" id="chkAllVarProducts" onClick="javascript:fnSlectAllVarProduct('chkAllVarProducts')"/></th>
		<th style="width: 9%" class="ui-state-default" nowrap><message:message code="sequence"/>&nbsp;<font color="#FF0000">*</font></th>
        <th style="width: 15%" class="ui-state-default" nowrap><message:message code="attributeLevel" /></th>
        <th style="width: 14%" class="ui-state-default" nowrap><message:message code="startProduct" /></th>
        <th style="width: 14%" class="ui-state-default" nowrap><message:message code="endProduct" /></th>
        <th style="width: 10%" class="ui-state-default" nowrap><message:message code="status" /></th>
        <th style="width: 15%" class="ui-state-default" nowrap><message:message code="recordIndicator" /></th>
        <th style="width: 6%" class="ui-state-default" nowrap><message:message code="maker" /></th>
        <th style="width: 6%" class="ui-state-default" nowrap><message:message code="verifier" /></th>
        <th style="width: 8%" class="ui-state-default" nowrap><message:message code="review" /></th>
     </tr>
	</thead>
	<tbody></tbody>
</table>
<script type="text/javascript" >
<%if (actionType.equalsIgnoreCase("Clear") == false && allocationVarProducts.size() > 0 ){%>
	document.frmAllocationVariableKeys.htxtAllocationVarProducts.value = <%=allocationVarProducts.size()%>
	<%int intidx = 0;
	for(AllocationVarKeyProductVb allocationProductsTempVb : allocationVarProducts){
		if(intidx >0){ %> 
			<%-- changeAddImageVarProduct('<%=intidx-1%>');  --%>
		<%}%>
		<%if(allocationProductsTempVb.getRecordIndicator() == 1){
			if("S".equalsIgnoreCase(strSeverity) && !"QueryResults".equalsIgnoreCase(actionType)){%>
				addControlsVarProduct(<%=intidx%>,false,false);
			<%}else{%>
				addControlsVarProduct(<%=intidx%>,true,true);
			<%}%>
		<%}else{%>
			addControlsVarProduct(<%=intidx%>,false,true);
		<%}
		  if(allocationProductsTempVb.isChecked()){ %>
        	document.getElementById("chkVarProduct" + <%=intidx%>).checked = true;
         <%}%>
			document.getElementById("txtVarProductSequence"+<%=intidx%>).value = "<%=allocationProductsTempVb.getVkProductSequence() %>";			
			document.getElementById("lstVarProductAttributeLevel"+<%=intidx%>).value = "<%=allocationProductsTempVb.getProductAttributeLevel()%>";
			document.getElementById("txtVarStartProduct"+<%=intidx%>).value = "<%=allocationProductsTempVb.getStartVkProduct()%>";
			document.getElementById("txtVarEndProduct"+<%=intidx%>).value = "<%=allocationProductsTempVb.getEndVkProduct()%>";
			document.getElementById("lstVarAllocationProductStatus"+<%=intidx%>).value = "<%=allocationProductsTempVb.getVkProductStatus()%>";
			document.getElementById("htxtVarProductDatabasestatus"+<%=intidx%>).value = "<%=allocationProductsTempVb.getVkProductStatus()%>";
			document.getElementById("htxtVarProductNewflag" + <%=intidx%>).value="<%=allocationProductsTempVb.isNewRecord()%>";
            document.getElementById("lstVarProductRecordIndicator" + <%=intidx%>).value = "<%=allocationProductsTempVb.getRecordIndicator()%>";
     		document.getElementById("htxtVarProductDateLastModified"+<%=intidx%>).value = "<%=allocationProductsTempVb.getDateLastModified()%>";
     		document.getElementById("txtVarProductMaker" + <%=intidx%>).innerHTML = "<%=allocationProductsTempVb.getMaker()!=0?""+allocationProductsTempVb.getMaker():""%>";
     		document.getElementById("txtVarProductVerifier" + <%=intidx%>).innerHTML = "<%=allocationProductsTempVb.getVerifier()!=0?""+allocationProductsTempVb.getVerifier():""%>";
     		document.getElementById("htxtVarProductDateCreated"+<%=intidx%>).value = "<%=allocationProductsTempVb.getDateCreation()%>";
			document.getElementById("htxtVarProductMaker" + <%=intidx%>).value =  "<%=allocationProductsTempVb.getMaker()!=0?""+allocationProductsTempVb.getMaker():""%>";
			document.getElementById("htxtVarProductVerifier" + <%=intidx%>).value = "<%=allocationProductsTempVb.getVerifier()!=0?""+allocationProductsTempVb.getVerifier():""%>";		
	<%intidx++;
	}
	if(intVarProductRecCount < 20){
		for(intVarProductRecCount=intVarProductRecCount+1;intVarProductRecCount<21;intVarProductRecCount++){
		%>
		$('#gridTableVarProduct > tbody').append('<tr id="<%=intVarProductRecCount-1%>" <%if(intVarProductRecCount%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>><td align="center">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td></tr>');
	<%}}
	}else {%>
	createControlsVarProduct(20, addProfile);
	<%}%>

</script>
<div width="100%" id="divMakerVerifier">
	<div id="addRowGrid">
		<a href="#" title="Add Row" onclick="javascript:fnExtraRecAdderVarProducts(this);" class="msgButton" style="text-decoration:none;margin:0px !important;border-radius:0px !important;"><message:message code="addRow"/></a>
	</div>
<%if (intVarProductRecCount >= 1  && "S".equalsIgnoreCase(strSeverity) && "QueryResults".equalsIgnoreCase(actionType)){%>
 	<hr id="hrcol">
 	<table style="font-family:Arial;font-weight:bold;font-size:12px;" border="0" width="100%" cellspacing=0 >
   	<tr>
    	<td width="90%" style="visibility: visible;color:#000;" >&nbsp;&nbsp;
     	<message:message code="displayingRecords" /> <%=varProductPgnDisplayMsg%>
    	</td>
    	<%if(productIndex > 1){%>
    		<td width="100" class="rgt" style="visibility:visible; cursor: pointer;" >
    		<img id = "imgprevious" onclick="navPageVarProduct(-1)" src="images/prev_on.gif" title="<message:message code="clickToMovePrevious" />" style="cursor:hand;">
    		</td>
    	<%}else{%>
    		<td width="100" class="rgt" style="visibility:visible;" >
    		<img id = "imgprevious" onclick="" src="images/prev_off.gif" title="" >
    		</td>
    	<%}if ((productIndex * pageSize) < productTotalRows){%>
    		<td width="100" class="left" style="visibility:visible; cursor: pointer;" >
    		<img id = "imgprevious" onclick="navPageVarProduct(1);" src="images/next_on.gif" title="<message:message code="clickToMoveNext" />" style="cursor:hand;">
    		</td>
    	<%}else{%>
    		<td width="100" class="left" style="visibility:visible;" >
    		<img id = "imgprevious" onclick="" src="images/next_off.gif" title="" >
    		</td>
    	<%}if (intVarProductRecCount > intDisplaySize)
    		intVarProductRecCount = intDisplaySize ;%>
   </tr>
 </table>
<%}%>
</div>
<style type="text/css">
	#gridTableVarProduct > tbody > tr > td > .chosen-container-single .chosen-single div b{
  		display:none;
	}
  </style>