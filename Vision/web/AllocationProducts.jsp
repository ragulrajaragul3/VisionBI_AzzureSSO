<%@page import="com.vision.vb.AllocationProdcutsVb"%>
<%@page import="com.vision.vb.AlphaSubTabVb"%>
<%@page import="com.vision.vb.NumSubTabVb"%>
<%	/* JSP Variables Initialisation */
AllocationProdcutsVb voBProductsVb = null;
AllocationProdcutsVb vObjProductPend = null;
%>
<script>
window.history.forward(-1);
var validateChilds=false;
function disableKeyFieldsProducts(i){
	document.getElementById("txtProductSequence"+i).disabled = true;
	document.getElementById("lstRecordIndicatorProduct"+i).disabled = true;
	$('#lstRecordIndicatorProduct'+i).trigger("liszt:updated"); 
}
function fnChangedRecordProduct(intRecordno){
	document.getElementById("chkProduct"+intRecordno).checked = true;
}
function fnSlectAllProduct(chkAllProduct){
	var intCount = document.frmAllocationControls.htxtAllocationProducts.value;
	if(document.getElementById("chkAllProduct").checked == true){
	 	for (intidx=0 ; intidx < intCount ; intidx++){
	 		document.getElementById("chkProduct"+intidx).checked = true;
	 		}
 	}else{
	 	for (intidx=0 ; intidx < intCount ; intidx++){
	 		document.getElementById("chkProduct"+intidx).checked = false;
	 		}
 	}	
 }
function createControlsProduct(intVal){
    for(intIndex = 0; intIndex < intVal; intIndex++){
        if(intIndex==0){
        	addControlsProduct(intIndex,false,true);
        }else{
        	 var cls="row2";
             if(intIndex%2 ==0){
                 cls="row1";
             }
			$('#gridTableProduct > tbody').append('<tr id="'+intIndex+'" class="'+cls+'"><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="left">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td></tr>');
        }
    }
}  
function addControlsProduct(intIndex,aEnable,enableAddRow){
	var strInnerHtml = "";
    var tableObj = document.getElementById("gridTableProduct");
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
    td1.innerHTML= " <input class=checkbox type=checkbox name='chkProduct" + intIndex + "' id='chkProduct" + intIndex + "'>";   
    //Product Sequence
    strInnerHtml = " <input class=' x-form-text x-form-field' type=text name='txtProductSequence" + intIndex + "' id='txtProductSequence" + intIndex + "' onkeypress='return blockNonNumbers(this, event, false, false)' style='text-align: right;width:95%' maxlength=6 size=11  onBlur='fnChangedRecordProduct("+ intIndex +");' >";
    strInnerHtml = strInnerHtml + '<input type="hidden" name="htxtnewflagProduct'+ intIndex + '" value="true">';
    td2.innerHTML= strInnerHtml;
    //Attribtue Level
    strInnerHtml = " <select  class='chosen-select' style='width:100%' name='lstProductAttributeLevel" + intIndex + "' id='lstProductAttributeLevel" + intIndex + "'  onChange=fnChangedRecordProduct("+ intIndex +"); size=1 >";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code='select' javaScriptEscape='true'/></option>";
    <% for (AlphaSubTabVb alphaSubTabVb : productAttributeLevelAC){%>
		strInnerHtml = strInnerHtml + "<option value = '<%=alphaSubTabVb.getAlphaSubTab()%>' ><%=alphaSubTabVb.getDescription()%></option>";
	<%}%>
	strInnerHtml = strInnerHtml + " </select>";
    td3.innerHTML= strInnerHtml;

    strInnerHtml = " <input class=' x-form-text x-form-field' type=text name='txtStartProduct" + intIndex + "' id='txtStartProduct" + intIndex + "' onkeyup='return fnEnterAlphaNumber(event, this);' onkeypress='return fnEnterAlphaNumber(event, this);' style='text-transform: uppercase;width:80%'  maxlength=8 size=17  onBlur='fnEnterAlphaNumber(event, this);fnChangedRecordProduct("+ intIndex +");' >";
    strInnerHtml = strInnerHtml+"&nbsp;<img src='images/nav_screen_23.png' class='magimg' id='magnifUser"+intIndex+"' onClick='fnShowPopupProductStart(" + intIndex + ")' width='17' height='16' style='cursor:hand;' >"; 
    td4.innerHTML = strInnerHtml;    

     strInnerHtml = " <input class=' x-form-text x-form-field' type=text name='txtEndProduct" + intIndex + "' id='txtEndProduct" + intIndex + "' onkeyup='return fnEnterAlphaNumber(event, this);' onkeypress='return fnEnterAlphaNumber(event, this);' style='text-transform: uppercase;width:80%' maxlength=8 size=17  onBlur='fnEnterAlphaNumber(event, this);fnChangedRecordProduct("+ intIndex +");' >";
    strInnerHtml = strInnerHtml+"&nbsp;<img src='images/nav_screen_23.png' id='magnifUser"+intIndex+"' class='magimg' onClick='fnShowPopupProductEnd(" + intIndex + ")' width='17' height='16' style='cursor:hand;' >";
    td5.innerHTML = strInnerHtml;
    //Product Attribute Status
    strInnerHtml = " <select  class='chosen-select' style='width:100%' name='lstAllocationProductStatus"+ intIndex + "'  id='lstAllocationProductStatus"+ intIndex + "' onChange=\"fnChangedRecordProduct('"+ intIndex +"',this);\" size=1>";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code='select' javaScriptEscape='true'/></option>";
    <% for (NumSubTabVb frNumTab : statusAC){%>
   		strInnerHtml = strInnerHtml + "<option value = '<%=frNumTab.getNumSubTab()%>' ><%=frNumTab.getDescription()%></option>";
	<%}%>
	strInnerHtml = strInnerHtml + " </select>";
	strInnerHtml = strInnerHtml + " <input type='hidden' name='htxtProductDatabasestatus" + intIndex + "' id='htxtProductDatabasestatus" + intIndex + "' value='0' >";
	strInnerHtml = strInnerHtml + '<input type="hidden" name="htxtProductNewflag' + intIndex + '" id="htxtProductNewflag' + intIndex + '" value="true">';
 	strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtProductRecordflag" + intIndex + "' id = 'htxtProductRecordflag" + intIndex + "'> ";
   	strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtProductStatus" + intIndex + "' id = 'htxtProductStatus" + intIndex + "' value=-1> ";
   	strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtProductMaker" + intIndex + "' id = 'htxtProductMaker" + intIndex + "'> ";
   	strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtProductVerifier" + intIndex + "' id = 'htxtProductVerifier" + intIndex + "'> ";
   	strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtProductTotalRows" + intIndex + "' id = 'htxtProductTotalRows" + intIndex + "' value=0> ";
   	strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtProductCurrentPage" + intIndex + "' id = 'htxtProductCurrentPage" + intIndex + "' value=1> ";    
   	strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtProductDateCreated" + intIndex + "' id = 'htxtProductDateCreated" + intIndex + "'> ";
   	strInnerHtml = strInnerHtml + " <input type = hidden name = 'htxtProductDateLastModified" + intIndex + "' id = 'htxtProductDateLastModified" + intIndex + "'> ";
    td6.innerHTML= strInnerHtml;
     //Record Indicator 
    strInnerHtml = " <select  class='chosen-select' style='width:100%' name='lstProductRecordIndicator"+ intIndex + "' id='lstProductRecordIndicator"+ intIndex + "' onChange=\"fnChangedRecordProduct('"+ intIndex +"',this);\" size=1>";
    strInnerHtml = strInnerHtml + " <option value='-1'><message:message code='select' javaScriptEscape='true'/></option>";
     <% for (NumSubTabVb frNumTab : recordIAC){%>
	   	strInnerHtml = strInnerHtml + "<option value = '<%=frNumTab.getNumSubTab()%>' ><%=frNumTab.getDescription()%></option>";
  	<%}%>
    strInnerHtml = strInnerHtml + " </select>";
	td7.innerHTML= strInnerHtml;
    //Maker
    td8.innerHTML=  "<label type=text style='text-align:center;width: 80px;color:#000;' name='txtProductMaker" + intIndex + "' id='txtProductMaker" + intIndex + "'/>";
    //Verifier
    td9.innerHTML=   " <label type=text style='text-align:center;width: 80px;color:#000;' name='txtProductVerifier" + intIndex + "' id='txtProductVerifier" + intIndex + "' />";
   	if(aEnable == true || aEnable == "true")
    	td10.innerHTML= "<a href='#' style='cursor:hand;color:#4D6096;' class=' x-form-text x-form-field' onclick='javascript:fnViewApprovedProduct("+intIndex+");' > <message:message code='view' /> </a>";
   	else
    	td10.innerHTML= "<a style='color: gray;' > <message:message code='view' /> </a>";
 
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
		if($('#gridTableProduct > tbody > tr#'+intIndex+'').length > 0){
			$('#gridTableProduct > tbody > tr#'+intIndex+'').html(td1);
			$('#gridTableProduct > tbody > tr#'+intIndex+'').append(td2);
			$('#gridTableProduct > tbody > tr#'+intIndex+'').append(td3);
			$('#gridTableProduct > tbody > tr#'+intIndex+'').append(td4);
			$('#gridTableProduct > tbody > tr#'+intIndex+'').append(td5);
			$('#gridTableProduct > tbody > tr#'+intIndex+'').append(td6);
			$('#gridTableProduct > tbody > tr#'+intIndex+'').append(td7);
			$('#gridTableProduct > tbody > tr#'+intIndex+'').append(td8);
			$('#gridTableProduct > tbody > tr#'+intIndex+'').append(td9);
			$('#gridTableProduct > tbody > tr#'+intIndex+'').append(td10);
		}else{
			tableObj.getElementsByTagName('tbody')[0].appendChild(e1);
		}
	}
 }
function fnExtraRecAdderProducts(Obj){
    elename = '';
	var intidx = 0
	var check = 0;
	var intCount = document.frmAllocationControls.htxtAllocationProducts.value;
	for (intidx=intCount-1 ; intidx < intCount ; intidx++){
		check = 0;
		if(!fnDoValidateProduct(intidx)){return false;};
	}
	intidx = intidx + 1;
    addControlsProduct(intidx-1,false,true);
	document.frmAllocationControls.htxtAllocationProducts.value = intidx ;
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
}

function fnDoValidateProduct(intidx){
	tabs.setActiveTab(2);
	if(!stringHasValue(document.getElementById('txtProductSequence'+ intidx).value)){
		showAlert("<message:message code='sequence' javaScriptEscape='true' />", "<message:message code='alertProductSequence' javaScriptEscape='true' />", 'error', 'txtProductSequence'+ intidx);		
		return false;
	}
	if(document.getElementById('lstProductAttributeLevel'+ intidx).value == '-1'){
		showAlert("<message:message code='productAttributeLevel' javaScriptEscape='true' />", "<message:message code='alertProductAttributeLevel' javaScriptEscape='true' />", 'error', 'lstProductAttributeLevel'+ intidx);		
		return false;
	}
	if(!stringHasValue(document.getElementById('txtStartProduct'+ intidx).value)){
		showAlert("<message:message code='startProduct' javaScriptEscape='true' />", "<message:message code='alertStartProduct' javaScriptEscape='true' />", 'error', 'txtStartProduct'+ intidx);		
		return false;
	}
	if(!stringHasValue(document.getElementById('txtEndProduct'+ intidx).value)){
		showAlert("<message:message code='endProduct' javaScriptEscape='true' />", "<message:message code='alertEndProduct' javaScriptEscape='true' />", 'error', 'txtEndProduct'+ intidx);		
		return false;
	}
    if(document.getElementById('lstAllocationProductStatus'+ intidx).value == -1){
    	document.getElementById('lstAllocationProductStatus'+ intidx).value = 0;
    	$('#lstAllocationProductStatus'+ intidx).trigger("liszt:updated");
    }
	return true;
}
function changeAddImageProduct(index){
	/* var Obj =  document.getElementById('imgAddCtrlProduct'+index);
	if(Obj.style) { Obj.style.cursor = "";}
	Obj.src='images/minus.gif';
	Obj.disabled=true; */
}
function fnShowPopupProductStart(indx){
	var productLevel = document.getElementById("lstProductAttributeLevel"+indx);
	if(productLevel.value == "-1"){
		showAlert("<message:message code='productAttributeLevel' javaScriptEscape='true' />", "<message:message code='alertProductAttributeLevel' javaScriptEscape='true' />", 'error', 'lstProductAttributeLevel'+indx);
		return;
	}
	if(productLevel.value != "0")
		pop1 = fnProductAttribute("txtStartProduct"+indx, '',productLevel.value,'<message:message code="startProduct"/>');
	else
		pop1 = fnProducts("txtStartProduct"+indx, '','<message:message code="startProduct"/>',0);
}
function fnShowPopupProductEnd(indx){
	var productLevel = document.getElementById("lstProductAttributeLevel"+indx);
	if(productLevel.value == "-1"){
		showAlert("<message:message code='productAttributeLevel' javaScriptEscape='true' />", "<message:message code='alertProductAttributeLevel' javaScriptEscape='true' />", 'error', 'lstProductAttributeLevel'+indx);
		return;
	}
	if(productLevel.value != "0")
		pop1 = fnProductAttribute("txtEndProduct"+indx, '',productLevel.value,'<message:message code="endProduct"/>');
	else
		pop1 = fnProducts("txtEndProduct"+indx, '','<message:message code="endProduct"/>',0);
}
function navPageProduct(d){
	var index = parseInt(document.getElementById("txtProductInternalStatus").value);
	if(index == 0)
		index = index + 1;
	index +=d;
	refreshDataProviderProduct(index);	
}
function refreshDataProviderProduct(start){
	disableKeyFields(false);
	showProgressBar();
	//document.getElementById("isPagination").value = "true";
	document.getElementById("txtProductCurrentPage").value = start;
	document.getElementById("txtProductInternalStatus").value = start;
	fnSubmitForm("allocationProductsPgnQuery.html","frmAllocationControls");
}
</script>
<table class="display" id="gridTableProduct" style="width: 100%; !important;">
	<thead>
	<tr>
		<th class="ui-state-default" nowrap><input class=checkbox type="checkbox" name="chkAllProduct" id="chkAllProduct" onClick="javascript:fnSlectAllProduct('chkAllProduct')"/></th>
		<th style="width: 12%" class="ui-state-default" nowrap><message:message code="sequence"/>&nbsp;<font color="#FF0000">*</font></th>
        <th style="width: 15%" class="ui-state-default" nowrap><message:message code="attributeLevel" /></th>
        <th style="width: 14%" class="ui-state-default" nowrap><message:message code="startProduct" /></th>
        <th style="width: 14%" class="ui-state-default" nowrap><message:message code="endProduct" /></th>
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
<%if (actionType.equalsIgnoreCase("Clear") == false && allocationProducts.size() > 0 ){%>
	document.frmAllocationControls.htxtAllocationProducts.value = <%=allocationProducts.size()%>
	<%int intidx = 0;
	for(AllocationProdcutsVb allocationProductsTempVb : allocationProducts){
		if(intidx >0){ %> 
			changeAddImageProduct('<%=intidx-1%>'); 
		<%}%>
		<%if(allocationProductsTempVb.getRecordIndicator() == 1){
			if("S".equalsIgnoreCase(strSeverity) && !"QueryResults".equalsIgnoreCase(actionType)){%>
				addControlsProduct(<%=intidx%>,false,false);
			<%}else{%>
				addControlsProduct(<%=intidx%>,true,true);
			<%}%>
		<%}else{%>
			addControlsProduct(<%=intidx%>,false,true);
		<%}
		  if(allocationProductsTempVb.isChecked()){ %>
        	document.getElementById("chkProduct" + <%=intidx%>).checked = true;
         <%}%>
			document.getElementById("txtProductSequence"+<%=intidx%>).value = "<%=allocationProductsTempVb.getProductSequence() %>";			
			document.getElementById("lstProductAttributeLevel"+<%=intidx%>).value = "<%=allocationProductsTempVb.getProductAttributeLevel()%>";
			document.getElementById("txtStartProduct"+<%=intidx%>).value = "<%=allocationProductsTempVb.getStartProduct()%>";
			document.getElementById("txtEndProduct"+<%=intidx%>).value = "<%=allocationProductsTempVb.getEndProduct()%>";
			document.getElementById("lstAllocationProductStatus"+<%=intidx%>).value = "<%=allocationProductsTempVb.getAllocationProductStatus()%>";
			document.getElementById("htxtProductDatabasestatus"+<%=intidx%>).value = "<%=allocationProductsTempVb.getAllocationProductStatus()%>";
			document.getElementById("htxtProductNewflag" + <%=intidx%>).value="<%=allocationProductsTempVb.isNewRecord()%>";
            document.getElementById("lstProductRecordIndicator" + <%=intidx%>).value = "<%=allocationProductsTempVb.getRecordIndicator()%>";
     		document.getElementById("htxtProductDateLastModified"+<%=intidx%>).value = "<%=allocationProductsTempVb.getDateLastModified()%>";
     		document.getElementById("txtProductMaker" + <%=intidx%>).innerHTML = "<%=allocationProductsTempVb.getMaker()!=0?""+allocationProductsTempVb.getMaker():""%>";
     		document.getElementById("txtProductVerifier" + <%=intidx%>).innerHTML = "<%=allocationProductsTempVb.getVerifier()!=0?""+allocationProductsTempVb.getVerifier():""%>";
     		document.getElementById("htxtProductDateCreated"+<%=intidx%>).value = "<%=allocationProductsTempVb.getDateCreation()%>";
			document.getElementById("htxtProductMaker" + <%=intidx%>).value =  "<%=allocationProductsTempVb.getMaker()!=0?""+allocationProductsTempVb.getMaker():""%>";
			document.getElementById("htxtProductVerifier" + <%=intidx%>).value = "<%=allocationProductsTempVb.getVerifier()!=0?""+allocationProductsTempVb.getVerifier():""%>";
			document.getElementById("htxtProductTotalRows" + <%=intidx%>).value =  "<%=allocationProdcutsVb.getTotalRows()%>";
			document.getElementById("htxtProductCurrentPage" + <%=intidx%>).value =  "<%=allocationProdcutsVb.getCurrentPage()%>";		
	<%intidx++;
	}
	if(intProductRecCount < 20){
		for(intProductRecCount=intProductRecCount+1;intProductRecCount<21;intProductRecCount++){
		%>
		$('#gridTableProduct > tbody').append('<tr id="<%=intProductRecCount-1%>" <%if(intProductRecCount%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>><td align="center">&nbsp;</td><td align="left">&nbsp;</td><td align="left">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td><td align="center">&nbsp;</td></tr>');
	<%}}
	}else {%>
	createControlsProduct(20, addProfile);
	<%}%>

</script>
<div width="100%" id="divMakerVerifier">
	<div id="addRowGrid">
		<a href="#" title="<message:message code="addRow"/>" onclick="javascript:fnExtraRecAdderProducts(this);" class="msgButton" style="text-decoration:none;margin:0px !important;border-radius:0px !important;"><message:message code="addRow"/></a>
	</div>
<%if (allocationProdcutsVb.getTotalRows() >= 1  && !"Add".equalsIgnoreCase(actionType)){%>
 	<hr id="hrcol">
 	<table style="font-family:Arial;font-weight:bold;font-size:12px;" border="0" width="100%" cellspacing=0 >
   	<tr>
    	<td width="90%" style="visibility: visible;color:#000;" >&nbsp;&nbsp;
     	<message:message code="displayingRecords" /> <%=productPgnDisplayMsg%> <message:message code="to" /> <%=productPgnDisplayMsgTot%> <message:message code="of" /> <%=productRowsCount%>
    	</td>
    	<%if(productIndex > 1){%>
    		<td width="100" class="rgt" style="visibility:visible; cursor: pointer;" >
    		<img id = "imgprevious" onclick="navPageProduct(-1)" src="images/prev_on.gif" title="<message:message code="clickToMovePrevious" />" style="cursor:hand;">
    		</td>
    	<%}else{%>
    		<td width="100" class="rgt" style="visibility:visible;" >
    		<img id = "imgprevious" onclick="" src="images/prev_off.gif" title="" >
    		</td>
    	<%}if ((productIndex * pageSize) < productTotalRows){%>
    		<td width="100" class="left" style="visibility:visible; cursor: pointer;" >
    		<img id = "imgprevious" onclick="navPageProduct(1);" src="images/next_on.gif" title="<message:message code="clickToMoveNext" />" style="cursor:hand;">
    		</td>
    	<%}else{%>
    		<td width="100" class="left" style="visibility:visible;" >
    		<img id = "imgprevious" onclick="" src="images/next_off.gif" title="" >
    		</td>
    	<%}if (intProductRecCount > intDisplaySize)
    		intProductRecCount = intDisplaySize ;%>
   </tr>
 </table>
<%}%>
</div>
<style type="text/css">
	#gridTableProduct > tbody > tr > td > .chosen-container-single .chosen-single div b{
  		display:none;
	}
  </style>