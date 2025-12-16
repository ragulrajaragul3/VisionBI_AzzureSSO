<%@taglib uri="http://www.springframework.org/tags" prefix="message"%>
<script>
function isValidNumber(inValue){
	return !(inValue == null || inValue == "" || isNaN(Number(replaceingComma(inValue))));
}

function replaceingComma(entry){
	var out = ","; // replace this
	var add = ""; // with this
	var temp1 = "" + entry; // temporary holder
	var pos = 0;
	while (temp1.indexOf(out)>-1){
		pos= temp1.indexOf(out);
		temp1 = "" + (temp1.substring(0, pos) + add +
		temp1.substring((pos + out.length), temp1.length));
	}
	return temp1;
}

function fnValidateTempB(columnName,value,Id,trId){
	
	var pattern = /[0-9]/;
	var idx = value.search(pattern);

	if(stringHasValue(value) && value.indexOf('%')>=0 
			&& (value.indexOf('<')<=0 && value.indexOf('>')<=0)){
		$('#mrlTemplate'+trId+'').find('td > input#'+columnName+Id+trId+'').val('');
		if  (columnName!="MonthMrl"){
			document.getElementById('ses'+columnName+Id+'').value="";
		}
		$.msgBox({
			title:"<message:message code='error' javaScriptEscape='true' />",
		    content:"Please enter a valid number",
		    type:"error",
		    afterClose: function() { $('#mrlTemplate'+trId+'').find('td > input#'+columnName+Id+trId+'').focus(); }
		});
	}
	if(stringHasValue(value) && idx<0){
		$('#mrlTemplate'+trId+'').find('td > input#'+columnName+Id+trId+'').value="";
		if (columnName!="MonthMrl"){
			document.getElementById('ses'+columnName+Id+trId+'').value="";
		}
		$.msgBox({
			title:"<message:message code='error' javaScriptEscape='true' />",
		    content:"Please enter a valid number",
		    type:"error",
		    afterClose: function() { $('#mrlTemplate'+trId+'').find('td > input#'+columnName+Id+trId+'').focus(); }
		});
		return false;
	}
	if(value.indexOf("<>")>0 || value.indexOf("<.")>0 || value.indexOf("><")>0){
		$('#mrlTemplate'+trId+'').find('td > input#'+columnName+Id+trId+'').value="";
		if(columnName!="MonthMrl"){
			document.getElementById('ses'+columnName+Id+trId+'').value="";
		}
		$.msgBox({
			title:"<message:message code='error' javaScriptEscape='true' />",
		    content:"Please enter a valid number",
		    type:"error",
		    afterClose: function() { $('#mrlTemplate'+trId+'').find('td > input#'+columnName+Id+trId+'').focus(); }
		});
		return false;
	}
	if(value.indexOf("-")>0){
		$('#mrlTemplate'+trId+'').find('td > input#'+columnName+Id+trId+'').value="";
		if(columnName!="MonthMrl"){
			document.getElementById('ses'+columnName+Id+trId+'').value="";
		}
		$.msgBox({
			title:"<message:message code='error' javaScriptEscape='true' />",
		    content:"Please enter a valid number",
		    type:"error",
		    afterClose: function() { $('#mrlTemplate'+trId+'').find('td > input#'+columnName+Id+trId+'').focus(); }
		});
		return false;
	}
	if(value.indexOf("--")>=0){
		$('#mrlTemplate'+trId+'').find('td > input#'+columnName+Id+trId+'').value="";
		if(columnName!="MonthMrl"){
			document.getElementById('ses'+columnName+Id+trId+'').value="";
		}
		$.msgBox({
			title:"<message:message code='error' javaScriptEscape='true' />",
		    content:"Repeated (-) is not allowed",
		    type:"error",
		    afterClose: function() { $('#mrlTemplate'+trId+'').find('td > input#'+columnName+Id+trId+'').focus(); }
		});
		return false;
	}
	if(value.indexOf("%%")>=0){
		$('#mrlTemplate'+trId+'').find('td > input#'+columnName+Id+trId+'').value="";
		if(columnName!="MonthMrl"){
			document.getElementById('ses'+columnName+Id+trId+'').value="";
		}
		$.msgBox({
			title:"<message:message code='error' javaScriptEscape='true' />",
		    content:"Repeated (%) is not allowed",
		    type:"error",
		    afterClose: function() { $('#mrlTemplate'+trId+'').find('td > input#'+columnName+Id+trId+'').focus(); }
		});
		return false;
	}
	if(value.indexOf(">>")>=0){
		$('#mrlTemplate'+trId+'').find('td > input#'+columnName+Id+trId+'').value="";
		if(columnName!="MonthMrl"){
			document.getElementById('ses'+columnName+Id+trId+'').value="";
		}
		$.msgBox({
			title:"<message:message code='error' javaScriptEscape='true' />",
		    content:"Repeated (>) is not allowed",
		    type:"error",
		    afterClose: function() { $('#mrlTemplate'+trId+'').find('td > input#'+columnName+Id+trId+'').focus(); }
		});
		return false;
	}
	if(value.indexOf("<<")>=0){
		$('#mrlTemplate'+trId+'').find('td > input#'+columnName+Id+trId+'').value="";
		if(columnName!="MonthMrl"){
			document.getElementById('ses'+columnName+Id+trId+'').value="";
		}
		$.msgBox({
			title:"<message:message code='error' javaScriptEscape='true' />",
		    content:"Repeated (<) is not allowed",
		    type:"error",
		    afterClose: function() { $('#mrlTemplate'+trId+'').find('td > input#'+columnName+Id+trId+'').focus(); }
		});
		return false;
	}
	if(value.indexOf("..")>=0){
		$('#mrlTemplate'+trId+'').find('td > input#'+columnName+Id+trId+'').value="";
		if(columnName!="MonthMrl"){
			document.getElementById('ses'+columnName+Id+trId+'').value="";
		}
		$.msgBox({
			title:"<message:message code='error' javaScriptEscape='true' />",
		    content:"Repeated (.) is not allowed",
		    type:"error",
		    afterClose: function() { $('#mrlTemplate'+trId+'').find('td > input#'+columnName+Id+trId+'').focus(); }
		});
		return false;
	}
	return true;
}

function fnValidateTempBYTD(columnName,value,Id){
	
	var pattern = /[0-9]/;
	var idx = value.search(pattern);

	if(stringHasValue(value) && value.indexOf('%')>=0 
			&& (value.indexOf('<')<=0 && value.indexOf('>')<=0)){
		 $('#mrlTemplate'+trId+'').find('td > input#'+columnName+Id+'').value="";
		if  (columnName!="MonthYtd"){
			document.getElementById('ses'+columnName+Id+'').value="";
		}
		$.msgBox({
			title:"<message:message code='error' javaScriptEscape='true' />",
		    content:"Please enter a valid number",
		    type:"error",
		    afterClose: function() {  $('#mrlTemplate'+trId+'').find('td > input#'+columnName+Id+'').focus(); }
		});
	}
	
	if(stringHasValue(value) && idx<0){
		 $('#mrlTemplate'+trId+'').find('td > input#'+columnName+Id+'').value="";
		if  (columnName!="MonthYtd"){
			document.getElementById('ses'+columnName+Id+'').value="";
		}
		$.msgBox({
			title:"<message:message code='error' javaScriptEscape='true' />",
		    content:"Please enter a valid number",
		    type:"error",
		    afterClose: function() {  $('#mrlTemplate'+trId+'').find('td > input#'+columnName+Id+'').focus(); }
		});
		return false;
	}
	if(value.indexOf("<>")>0 || value.indexOf("<.")>0 || value.indexOf("><")>0){
		 $('#mrlTemplate'+trId+'').find('td > input#'+columnName+Id+'').value="";
		if(columnName!="MonthYtd"){
			document.getElementById('ses'+columnName+Id+'').value="";
		}
		$.msgBox({
			title:"<message:message code='error' javaScriptEscape='true' />",
		    content:"Please enter a valid number",
		    type:"error",
		    afterClose: function() {  $('#mrlTemplate'+trId+'').find('td > input#'+columnName+Id+'').focus(); }
		});
		return false;
	}
	if(value.indexOf("-")>0){
		 $('#mrlTemplate'+trId+'').find('td > input#'+columnName+Id+'').value="";
		if(columnName!="MonthYtd"){
			document.getElementById('ses'+columnName+Id+'').value="";
		}
		$.msgBox({
			title:"<message:message code='error' javaScriptEscape='true' />",
		    content:"Please enter a valid number",
		    type:"error",
		    afterClose: function() {  $('#mrlTemplate'+trId+'').find('td > input#'+columnName+Id+'').focus(); }
		});
		return false;
	}
	if(value.indexOf("--")>=0){
		 $('#mrlTemplate'+trId+'').find('td > input#'+columnName+Id+'').value="";
		if(columnName!="MonthYtd"){
			document.getElementById('ses'+columnName+Id+'').value="";
		}
		$.msgBox({
			title:"<message:message code='error' javaScriptEscape='true' />",
		    content:"Repeated (-) is not allowed",
		    type:"error",
		    afterClose: function() {  $('#mrlTemplate'+trId+'').find('td > input#'+columnName+Id+'').focus(); }
		});
		return false;
	}
	if(value.indexOf("%%")>=0){
		 $('#mrlTemplate'+trId+'').find('td > input#'+columnName+Id+'').value="";
		if(columnName!="MonthYtd"){
			document.getElementById('ses'+columnName+Id+'').value="";
		}
		$.msgBox({
			title:"<message:message code='error' javaScriptEscape='true' />",
		    content:"Repeated (%) is not allowed",
		    type:"error",
		    afterClose: function() {  $('#mrlTemplate'+trId+'').find('td > input#'+columnName+Id+'').focus(); }
		});
		return false;
	}
	if(value.indexOf(">>")>=0){
		 $('#mrlTemplate'+trId+'').find('td > input#'+columnName+Id+'').value="";
		if(columnName!="MonthYtd"){
			document.getElementById('ses'+columnName+Id+'').value="";
		}
		$.msgBox({
			title:"<message:message code='error' javaScriptEscape='true' />",
		    content:"Repeated (>) is not allowed",
		    type:"error",
		    afterClose: function() { $('#mrlTemplate'+trId+'').find('td > input#'+columnName+Id+'').focus(); }
		});
		return false;
	}
	if(value.indexOf("<<")>=0){
		 $('#mrlTemplate'+trId+'').find('td > input#'+columnName+Id+'').value="";
		if(columnName!="MonthMrl"){
			document.getElementById('ses'+columnName+Id+'').value="";
		}
		$.msgBox({
			title:"<message:message code='error' javaScriptEscape='true' />",
		    content:"Repeated (<) is not allowed",
		    type:"error",
		    afterClose: function() {  $('#mrlTemplate'+trId+'').find('td > input#'+columnName+Id+'').focus(); }
		});
		return false;
	}
	if(value.indexOf("..")>=0){
		 $('#mrlTemplate'+trId+'').find('td > input#'+columnName+Id+'').value="";
		if(columnName!="MonthYtd"){
			document.getElementById('ses'+columnName+Id+'').value="";
		}
		$.msgBox({
			title:"<message:message code='error' javaScriptEscape='true' />",
		    content:"Repeated (.) is not allowed",
		    type:"error",
		    afterClose: function() {  $('#mrlTemplate'+trId+'').find('td > input#'+columnName+Id+'').focus(); }
		});
		return false;
	}
	return true;
}

function fnAddComma1(varObj, maxafter){
	var maxafter = 2;
	var strAmount = varObj;
	if(strAmount == "null"){
		strAmount='';
	}
	if(!stringHasValue(strAmount)){return varObj;}
	if (strAmount.length > 0 &&  strAmount.indexOf(".") < 0 ){
		strAmount  = strAmount + "." + addZeros1(maxafter);
		varObj = strAmount;
	}
	if (strAmount.length > 0 &&  strAmount.indexOf(".") >= 0 && strAmount.substring(strAmount.indexOf(".")+1,strAmount.length).length <5){
		strAmount = strAmount.substring(0,strAmount.indexOf(".")) + strAmount.substring(strAmount.indexOf("."),strAmount.length) 
			+ addZeros1(maxafter - strAmount.substring(strAmount.indexOf(".")+1,strAmount.length).length);
		varObj = strAmount;
	}
	varObj = Number(varObj).toFixed(2);
	return commaSplitMinus1(varObj);
}

function addZeros1(maxafter){
	var maxafter = 2;
	var ret = "";
    for(var loopCount2 = 0; loopCount2 < maxafter; loopCount2++) {
        ret = "0" + ret;
    }
    return ret;
}

function commaSplitMinus1(srcNumber){
	if ((srcNumber == "") || (srcNumber.length == 0)){
		return srcNumber;
	}
	var srcNumber1= replaceingComma(srcNumber);
	var txtNumber = '' + srcNumber1;
	var rxSplit = new RegExp('([0-9])([0-9][0-9][0-9][,.])');

	var arrNumber = txtNumber.split('.');
	arrNumber[0] += '.';
	do{
		arrNumber[0] = arrNumber[0].replace(rxSplit, '$1,$2');
	}while (rxSplit.test(arrNumber[0]));
	if (arrNumber.length > 1){
		srcNumber=arrNumber.join('');
	}else{
		srcNumber=arrNumber[0].split('.')[0];
	}
		return srcNumber;
}
function setPrecision(number){
	var precision = 2;
	precision = Math.pow(10, precision);
	return (Math.round(number * precision)/precision);
}
function allownumber(e,vfield){
	var key;
	var keychar;
	if (window.event)
		key = window.event.keyCode;
	else if (e)
		key = e.which;
	else
		return true;
	keychar = String.fromCharCode(key);
	keychar = keychar.toUpperCase();

	if ((key==null) || (key==0) || (key==8) || 
		(key==9) || (key==27) )
		return true;
	else if ((("0123456789.><-%").indexOf(keychar) > -1))
		return true;
	else
		return false;
}

function validateDecimalInValue1(value,maxbefore,maxafter,useNegative, range, 
	isFieldMadate, event){
 	var text =value;
 	if(text.indexOf(">")>0 || text.indexOf("<")>0){
 		text = text.replace('>','');
		text = text.replace('<','');
 	}
 	var id=$(event).attr('id');
 	var isValid = true;
 	if(isFieldMadate && !stringHasValue(text)){
 		$.msgBox({
		    title:"<message:message code='error' javaScriptEscape='true'/>",
		    content:"Please enter value.",
		    type:"error",
		    afterClose: function() {document.getElementById(id).focus();}
		});
			var sesM=document.getElementById('ses'+id+'').value;
				if(fnAddComma1(Number(sesM).toFixed(2),2)=="0.00"){
					document.getElementById(id).value="";
				}else{
					document.getElementById(id).value=fnAddComma1(Number(sesM).toFixed(2),2);
				}
				return false;
 	}else if(!stringHasValue(text)){return true;}
 	if(!useNegative && text.indexOf('-')>=0){
	 	   $.msgBox({
			    title:"<message:message code='error' javaScriptEscape='true'/>",
			    content:"Only positive values are allowed.",
			    type:"error",
			    afterClose: function() {document.getElementById(id).focus();}
			});
			var sesM=document.getElementById('ses'+id+'').value;
				if(fnAddComma1(Number(sesM).toFixed(2),2)=="0.00"){
					document.getElementById(id).value="";
				}else{
					document.getElementById(id).value=fnAddComma1(Number(sesM).toFixed(2),2);
				}
				return false;
 	}else if(text.indexOf('-')>=0 && text.lastIndexOf('-',text.indexOf('-'))>text.indexOf('-')){
 			$.msgBox({
			    title:"<message:message code='error' javaScriptEscape='true'/>",
			    content:"Please enter a valid number.",
			    type:"error",
			    afterClose: function() {document.getElementById(id).focus();}
			});
			var sesM=document.getElementById('ses'+id+'').value;
				if(fnAddComma1(Number(sesM).toFixed(2),2)=="0.00"){
					document.getElementById(id).value="";
				}else{
					document.getElementById(id).value=fnAddComma1(Number(sesM).toFixed(2),2);
				}
				return false;
 	}
 	if(text.indexOf('.')>=0 && text.lastIndexOf('.',text.indexOf('.'))>text.indexOf('.')){
 			$.msgBox({
			    title:"<message:message code='error' javaScriptEscape='true'/>",
			    content:"Please enter a valid number.",
			    type:"error",
			    afterClose: function() {document.getElementById(id).focus();}
			});
			var sesM=document.getElementById('ses'+id+'').value;
				if(fnAddComma1(Number(sesM).toFixed(2),2)=="0.00"){
					document.getElementById(id).value="";
				}else{
					document.getElementById(id).value=fnAddComma1(Number(sesM).toFixed(2),2);
				}
				return false;
 	}
 	if(text.indexOf('.')>=0 && text.substring(0,text.indexOf('.')).length > maxbefore){
 		isValid = false;
 	}
 	if(text.indexOf('.')>=0 && text.substring(text.indexOf('.')+1,text.length).length > maxafter){
 		isValid = false;
 	}
 	if(text.indexOf('.')<0 && text.length > maxbefore){
 		isValid = false;
 	}
    if (isValid) {
		return true;
    } else {
   		 document.getElementById(id).value="";
    	 //if(event){event.preventDefault();}
    	var sesM=document.getElementById('ses'+id+'').value;
			document.getElementById(id).value=fnAddComma1(Number(sesM).toFixed(2),2);
   		if(stringHasValue(range)){
   			$.msgBox({
			    title:"<message:message code='error' javaScriptEscape='true'/>",
			    content:"Please enter valid number, should be between "+range,
			    type:"error",
			    afterClose: function() {document.getElementById(id).focus();}
			});
			var sesM=document.getElementById('ses'+id+'').value;
				if(fnAddComma1(Number(sesM).toFixed(2),2)=="0.00"){
					document.getElementById(id).value="";
				}else{
					document.getElementById(id).value=fnAddComma1(Number(sesM).toFixed(2),2);
				}
		}else{
			$.msgBox({
			    title:"<message:message code='error' javaScriptEscape='true'/>",
			    content:"Please enter valid number, should be between 0-99,999,999,999.99",
			    type:"error",
			    afterClose: function() {document.getElementById(id).focus();}
			});
			var sesM=document.getElementById('ses'+id+'').value;
				if(fnAddComma1(Number(sesM).toFixed(2),2)=="0.00"){
					document.getElementById(id).value="";
				}else{
					document.getElementById(id).value=fnAddComma1(Number(sesM).toFixed(2),2);
				}
		}
		return false;
    }
}

function fnCommon(strTab,value,size,Id,Obj,trId,rowDef,arrayRowLength){
	fnSumOfAllCalcFormala(strTab,value,size,Id,Obj,trId,rowDef,arrayRowLength);
	fnSumOfAllMRLTotal(value,size,Id,Obj,trId,rowDef,arrayRowLength);
	fnSumOfYTDTotal(trId,size);
}

function Template2(columnName,strTab,size,Id,Obj,trId,rowDef,arrayRowLength){
	var value=Obj.value;
	if(!validateDecimalInValue1(value,16,2,true,'0.00 - 9,999,999,999,999,999.99',false,Obj)){
		return false;
	}
	 if(!fnValidateTempB(columnName,value,Id,trId)){
		$('#mrlTemplate'+trId+'').find('td > input#Month'+Id+trId+'').val('');
		$('#mrlTemplate'+trId+'').find('td > input#sesMonth'+Id+trId+'').val('');
		fnCommon(strTab,value,size,Id,Obj,trId,rowDef,arrayRowLength);
		return false;
	}
	if(value.indexOf('>')>=0 && value.indexOf('%')>=0 && value.indexOf('-')>=0 && rowDef!="MRL" && rowDef!="YTD" && rowDef!="YTDCal"){
		value = value.replace(">","");
		value = value.replace("%","");
		value = value.replace("-","");
		cellValueAscByPercent(value,size,Id,Obj,trId,rowDef,arrayRowLength,"-");
		fnCommon(strTab,value,size,Id,Obj,trId,rowDef,arrayRowLength);
		return false;
	}else if(value.indexOf('>')>=0 && value.indexOf('%')>=0 && rowDef!="MRL" && rowDef!="YTD" && rowDef!="YTDCal"){
		value = value.replace(">","");
		value = value.replace("%","");
		cellValueAscByPercent(value,size,Id,Obj,trId,rowDef,arrayRowLength,"+");
		fnCommon(strTab,value,size,Id,Obj,trId,rowDef,arrayRowLength);
		return false;
	}else if(value.indexOf('<')>=0 && value.indexOf('%')>=0 && value.indexOf('-')>=0 && rowDef!="MRL" && rowDef!="YTD" && rowDef!="YTDCal"){
		value = value.replace("<","");
		value = value.replace("%","");
		value = value.replace("-","");
		cellValueDescByPercent(value,size,Id,Obj,trId,rowDef,arrayRowLength,"-");
		fnCommon(strTab,value,size,Id,Obj,trId,rowDef,arrayRowLength);
		return false;
	}else if(value.indexOf('<')>=0 && value.indexOf('%')>=0 && rowDef!="MRL" && rowDef!="YTD" && rowDef!="YTDCal"){
		value = value.replace("<","");
		value = value.replace("%","");
		cellValueDescByPercent(value,size,Id,Obj,trId,rowDef,arrayRowLength,"+");
		fnCommon(strTab,value,size,Id,Obj,trId,rowDef,arrayRowLength);
		return false;
	}else if(value.indexOf('>')>=0 && rowDef!="MRL" && rowDef!="YTD" && rowDef!="YTDCal"){
		value = value.replace(">","");
		copyCellValueAsc(value,size,Id,Obj,trId,rowDef,arrayRowLength);
		fnCommon(strTab,value,size,Id,Obj,trId,rowDef,arrayRowLength);
		return false;
	}else if(value.indexOf('<')>=0 && rowDef!="MRL" && rowDef!="YTD" && rowDef!="YTDCal"){
		value = value.replace("<","");
		copyCellValueDesc(value,size,Id,Obj,trId,rowDef,arrayRowLength);
		fnCommon(strTab,value,size,Id,Obj,trId,rowDef,arrayRowLength);
		return false;
	}else if(value=='' && rowDef!="MRL" && rowDef!="YTD" && rowDef!="YTDCal"){
		$('#mrlTemplate'+trId+'').find('td > input#Month'+Id+trId+'').val('');
		$('#mrlTemplate'+trId+'').find('td > input#sesMonth'+Id+trId+'').val('');
		fnCommon(strTab,value,size,Id,Obj,trId,rowDef,arrayRowLength);
		return false;
	}else if(stringHasValue(value) && rowDef!="MRL" && rowDef!="YTD" && rowDef!="YTDCal"){
		if(value===undefined || value==''){
			var sesM=$('#mrlTemplate'+trId+'').find('td > input#sesMonth'+Id+trId+'').val();
			if(stringHasValue(sesM)){
				if(sesM=="0.00"){
					$('#mrlTemplate'+trId+'').find('td > input#Month'+Id+trId+'').val('');
				}else{
					$('#mrlTemplate'+trId+'').find('td > input#Month'+Id+trId+'').val(sesM);
				}
			}
			return false;
		}	
		if(fnValidateTempB('Month',value,Id,trId)){
		 	 var valueCh1=value.toString();
 			     valueCh1=valueCh1.replace(/\./g,'');
 			     valueCh1=replaceingComma(valueCh1);
	 			if(stringHasValue(value) && value.indexOf('0')=="0"){
					if(value=="0.00" || value=="0"){
						$('#mrlTemplate'+trId+'').find('td > input#Month'+Id+trId+'').val('');
					}else{
						$('#mrlTemplate'+trId+'').find('td > input#Month'+Id+trId+'').val('');
					} 
					value=replaceingComma(value);
					$('#mrlTemplate'+trId+'').find('td > input#Month'+Id+trId+'').val('');
					$('#mrlTemplate'+trId+'').find('td > input#sesMonth'+Id+trId+'').val('');
					fnCommon(strTab,value,size,Id,Obj,trId,rowDef,arrayRowLength);
					return false;
				}
			if((fnAddComma1(value,2)!="0.00" && fnAddComma1(value,2)!="0") && (isNaN(valueCh1)==false)){
				value=replaceingComma(value);
				$('#mrlTemplate'+trId+'').find('td > input#Month'+Id+trId+'').val(fnAddComma1(value,2));
				$('#mrlTemplate'+trId+'').find('td > input#sesMonth'+Id+trId+'').val(fnAddComma1(value,2));
			}else{
				$('#mrlTemplate'+trId+'').find('td > input#Month'+Id+trId+'').val('');
				$('#mrlTemplate'+trId+'').find('td > input#sesMonth'+Id+trId+'').val('');
			}
			fnCommon(strTab,value,size,Id,Obj,trId,rowDef,arrayRowLength);
			return false;
		}
	}else if(!stringHasValue(value) && rowDef!="MRL" && rowDef!="YTD" && rowDef!="YTDCal"){
		if(fnValidateTempB('Month',value,Id,trId)){
			$('#mrlTemplate'+trId+'').find('td > input#Month'+Id+trId+'').val('');
			$('#mrlTemplate'+trId+'').find('td > input#sesMonth'+Id+trId+'').val('');
			fnCommon(strTab,value,size,Id,Obj,trId,rowDef,arrayRowLength);
			return false;
		}
	}else if(rowDef=="MRL"){

		if(!fnValidateTempB('MonthMrl',value,Id,trId)){
			var sesM=document.getElementById('sesMonthMrl'+Id+trId+'').value;
			if(fnAddComma1(Number(sesM).toFixed(2),2)=="0.00"){
				document.getElementById('MonthMrl'+Id+trId+'').value="";
			}else{
				document.getElementById('MonthMrl'+Id+trId+'').value=fnAddComma1(Number(sesM).toFixed(2),2);
			}
			return false;
		}
		
		if((value.indexOf("-")>0 || value.indexOf("%")>=0 || value.indexOf(">")>=0 || value.indexOf("<")>=0)){
				document.getElementById('MonthMrl'+Id+trId+'').value="";
				$.msgBox({
					title:"<message:message code='error' javaScriptEscape='true' />",
				    content:"Special character is not allowed",
				    type:"error"
				});
				var sesM=document.getElementById('sesMonthMrl'+Id+trId+'').value;
				if(fnAddComma1(Number(sesM).toFixed(2),2)=="0.00"){
					document.getElementById('MonthMrl'+Id+trId+'').value="";
				}else{
					document.getElementById('MonthMrl'+Id+trId+'').value=fnAddComma1(Number(sesM).toFixed(2),2);
				}
				return false;
		}
		if((value==0) || (value===undefined) || (value=="") || (!stringHasValue(value))){
			if(value=="0"){
				   var tdIdx=$(Obj).parent('td').index();
				   $(""+strTab+" > #gridtableID_wrapper > .dataTables_scroll > .dataTables_scrollBody > #gridtableID > tbody > tr").each(function() {
				    	$(this).find("td:eq("+tdIdx+") >input").val('');
           		   });
           		   fnSumOfMRL(strTab,value,size,Id,Obj,trId,rowDef,arrayRowLength);
				   fnSumOfAllCalcFormala(strTab,value,size,Id,Obj,trId,rowDef,arrayRowLength);
				   fnSumOfYTDTotal(trId,size); 
				  return false;
			}
				var sesM=document.getElementById('sesMonthMrl'+Id+trId+'').value;
				if(fnAddComma1(Number(sesM).toFixed(2),2)=="0.00"){
					document.getElementById('MonthMrl'+Id+trId+'').value="";
				}else{
					document.getElementById('MonthMrl'+Id+trId+'').value=fnAddComma1(Number(sesM).toFixed(2),2);
				}
				return false;
		}
		fnSumOfMRL(strTab,value,size,Id,Obj,trId,rowDef,arrayRowLength);
		fnSumOfAllCalcFormala(strTab,value,size,Id,Obj,trId,rowDef,arrayRowLength);
		fnSumOfYTDTotal(trId,size); 
		return false;
	}else if(rowDef=="YTD"){
		if(!fnValidateTempBYTD('MonthYtd',value,Id)){
			var sesM=document.getElementById('sesMonthYtd'+Id+'').value;
			if(fnAddComma1(Number(sesM).toFixed(2),2)=="0.00"){
				document.getElementById('MonthYtd'+Id+'').value="";
			}else{
				document.getElementById('MonthYtd'+Id+'').value=fnAddComma1(Number(sesM).toFixed(2),2);
			}
			return false;
		}
		if((value.indexOf("-")>0 || value.indexOf("%")>=0 || value.indexOf(">")>=0 || value.indexOf("<")>=0)){
			document.getElementById('MonthYtd'+Id+'').value="";
			$.msgBox({
				title:"<message:message code='error' javaScriptEscape='true' />",
			    content:"Special character is not allowed",
			    type:"error"
			});
			var sesM=document.getElementById('sesMonthYtd'+Id+'').value;
				if(fnAddComma1(Number(sesM).toFixed(2),2)=="0.00"){
					document.getElementById('MonthYtd'+Id+'').value="";
				}else{
					document.getElementById('MonthYtd'+Id+'').value=fnAddComma1(Number(sesM).toFixed(2),2);
				}
			return false;
		}
		if((value==0) || (value===undefined) || (value=="") || (!stringHasValue(value))){
			if(value=="0"){
				Id=Id+parseInt(1);
				 $(""+strTab+" > #gridtableID_wrapper > .dataTables_scroll > .dataTables_scrollBody > #gridtableID > tbody > tr:nth-child("+Id+") > td").find(':input').each(function() {
		              $(this).val('');
           		  });
					fnSumOfAllCalcFormala(strTab,value,size,Id,Obj,trId,rowDef,arrayRowLength);
					fnSumOfYTDTotal(trId,size);
					fnSumOfAllMRLTotal(value,size,Id,Obj,trId,rowDef,arrayRowLength);
					return false;
			}		  
				var sesM=document.getElementById('sesMonthYtd'+Id+'').value;
				if(fnAddComma1(Number(sesM).toFixed(2),2)=="0.00"){
					document.getElementById('MonthYtd'+Id+'').value="";
				}else{
					document.getElementById('MonthYtd'+Id+'').value=fnAddComma1(Number(sesM).toFixed(2),2);
				}
				return false;
		}
		fnSumOfYTD(value,size,Id,Obj,trId,rowDef,arrayRowLength);
		fnSumOfAllCalcFormala(strTab,value,size,Id,Obj,trId,rowDef,arrayRowLength);
		fnSumOfYTDTotal(trId,size);
	 	fnSumOfAllMRLTotal(value,size,Id,Obj,trId,rowDef,arrayRowLength);  
		return false;
	}else if(rowDef=="YTDCal"){
		
		if(!fnValidateTempBYTD('MonthYtd',value,Id)){
			var sesM=document.getElementById('sesMonthYtd'+Id+'').value;
			if(fnAddComma1(Number(sesM).toFixed(2),2)=="0.00"){
				document.getElementById('MonthYtd'+Id+'').value="";
			}else{
				document.getElementById('MonthYtd'+Id+'').value=fnAddComma1(Number(sesM).toFixed(2),2);
			}
			return false;
		}
		if((value.indexOf("-")>0 || value.indexOf("%")>=0 || value.indexOf(">")>=0 || value.indexOf("<")>=0)){
			document.getElementById('MonthYtd'+Id+'').value="";
			$.msgBox({
				title:"<message:message code='error' javaScriptEscape='true' />",
			    content:"Special character is not allowed",
			    type:"error"
			});
			var sesM=document.getElementById('sesMonthYtd'+Id+'').value;
				if(fnAddComma1(Number(sesM).toFixed(2),2)=="0.00"){
					document.getElementById('MonthYtd'+Id+'').value="";
				}else{
					document.getElementById('MonthYtd'+Id+'').value=fnAddComma1(Number(sesM).toFixed(2),2);
				}
			return false;
		}
		if((value==0) || (value===undefined) || (value=="") || (!stringHasValue(value))){
			if(value=="0"){
				 $(""+strTab+" > #gridtableID_wrapper > .dataTables_scroll > .dataTables_scrollBody > #gridtableID > tbody > tr > td").find(':input').each(function() {
		               $(this).val('');
           		  });
				  return false;
			}
				var sesM=document.getElementById('sesMonthYtd'+Id+'').value;
				if(fnAddComma1(Number(sesM).toFixed(2),2)=="0.00"){
					document.getElementById('MonthYtd'+Id+'').value="";
				}else{
					document.getElementById('MonthYtd'+Id+'').value=fnAddComma1(Number(sesM).toFixed(2),2);
				}
				return false;
		}
		fnSumOfYTDCal(strTab,value,size,Id,Obj,trId,rowDef,arrayRowLength);
		fnSumOfAllCalcFormala(strTab,value,size,Id,Obj,trId,rowDef,arrayRowLength);
		fnSumOfYTDCalcTotal(trId,size);
		fnSumOfAllMRLTotal(value,size,Id,Obj,trId,rowDef,arrayRowLength); 
	}
}	

function copyCellValueAsc(value,size,Id,Obj,trId,rowDef,arrayRowLength){
	for (var i=Id; i<size;i++){
		value = value.replace(">","");
		 var valueCh1=value.toString();
		   valueCh1=fnAddComma1(valueCh1,2);
		   valueCh1=valueCh1.replace(/\,./g,'');
		 if((fnAddComma1(value,2)!="0.00" && fnAddComma1(value,2)!="0") && (isNaN(valueCh1)==false) && (stringHasValue(value))){
			 $('#mrlTemplate'+trId+'').find('td > input#Month'+i+trId+'').val(fnAddComma1(Number(value).toFixed(2),2));
			 $('#mrlTemplate'+trId+'').find('td > input#sesMonth'+i+trId+'').val(value);
		 }else{
			 $('#mrlTemplate'+trId+'').find('td > input#Month'+i+trId+'').val('');
			 $('#mrlTemplate'+trId+'').find('td > input#sesMonth'+i+trId+'').val('');
		 }
	}
}
function copyCellValueDesc(value,size,Id,Obj,trId,rowDef,arrayRowLength){
	 for (var i = Id+1; --i>=0;){
		 value = value.replace("<","");
		 var valueCh1=value.toString();
		   valueCh1=fnAddComma1(valueCh1,2);
		   valueCh1=valueCh1.replace(/\,./g,'');
		  if((fnAddComma1(value,2)!="0.00" && fnAddComma1(value,2)!="0") && (isNaN(valueCh1)==false) && (stringHasValue(value))){
			 $('#mrlTemplate'+trId+'').find('td > input#Month'+i+trId+'').val(fnAddComma1(Number(value).toFixed(2),2));
			 $('#mrlTemplate'+trId+'').find('td > input#sesMonth'+i+trId+'').val(value);
		 }else{
			 $('#mrlTemplate'+trId+'').find('td > input#Month'+i+trId+'').val('');
			 $('#mrlTemplate'+trId+'').find('td > input#sesMonth'+i+trId+'').val('');
		 } 
	}
}
function cellValueAscByPercent(value,size,Id,Obj,trId,rowDef,arrayRowLength,operation){
	var value1 = 0.00;
	 for(var i=Id;i<size;i++){
	 	 var calVal = 0.00;
	 	 var val= $('#mrlTemplate'+trId+'').find('td > input#Month'+i+trId+'').val();
		 if ((val==0) || (val===undefined) || (val=="") || (!stringHasValue(val))){
		 }else{
			 var sesVal = $('#mrlTemplate'+trId+'').find('td > input#sesMonth'+i+trId+'').val();
				value1 = (Number(sesVal)*Number(value))/100;
				if(operation == "+")
					calVal=  Number(sesVal) + value1;
				else
					calVal=  Number(sesVal) - value1;
					calVal = setPrecision(calVal);
				 var valueCh1=calVal.toString();
				   valueCh1=fnAddComma1(valueCh1,2);
				   valueCh1=valueCh1.replace(/\,./g,'');
				if((fnAddComma1(calVal.toString(),2)!="0.00" && fnAddComma1(calVal.toString(),2)!="0") && (isNaN(valueCh1)==false) && (stringHasValue(value))){
					$('#mrlTemplate'+trId+'').find('td > input#Month'+i+trId+'').val(fnAddComma1(Number(calVal).toFixed(2),2));
					$('#mrlTemplate'+trId+'').find('td > input#sesMonth'+i+trId+'').val(calVal);
				}else{
					$('#mrlTemplate'+trId+'').find('td > input#Month'+i+trId+'').val('');
					$('#mrlTemplate'+trId+'').find('td > input#sesMonth'+i+trId+'').val('');
				}
		 }
 	 }
}
function cellValueDescByPercent(value,size,Id,Obj,trId,rowDef,arrayRowLength,operation){
	var value1 = 0.00;
	  for (var i = Id+1; --i>=0;){
		var calVal = 0.00;
	 	var val= $('#mrlTemplate'+trId+'').find('td > input#Month'+i+trId+'').val();
		if ((val==0) || (val===undefined) || (val=="") || (!stringHasValue(val))){
		}else{
			var sesVal = document.getElementById('sesMonth'+i+trId+'').value;
			value1 = (Number(sesVal)*Number(value))/100;
			if(operation == "+")
				calVal=  Number(sesVal) + value1;
			else
				calVal=  Number(sesVal) - value1;
				calVal = setPrecision(calVal);
			 var valueCh1=calVal.toString();
			   valueCh1=fnAddComma1(valueCh1,2);
			   valueCh1=valueCh1.replace(/\,./g,'');
			if((fnAddComma1(calVal.toString(),2)!="0.00" && fnAddComma1(calVal.toString(),2)!="0") && (isNaN(valueCh1)==false) && (stringHasValue(value))){
				$('#mrlTemplate'+trId+'').find('td > input#Month'+i+trId+'').val(fnAddComma1(Number(calVal).toFixed(2),2));
				$('#mrlTemplate'+trId+'').find('td > input#sesMonth'+i+trId+'').val(calVal);
			}else{
				$('#mrlTemplate'+trId+'').find('td > input#Month'+i+trId+'').val('');
				$('#mrlTemplate'+trId+'').find('td > input#sesMonth'+i+trId+'').val('');
			}
		}
	}
}
function fnSumOfAllCalcFormala(strTab,value,size,Id,Obj,trId,rowDef,arrayRowLength){
	 for(var L=0;L<arrayMonthLength;L++){
		var tot=0;
		 for(var i=0;i<=arrayRowLength;i++){
		     var productRowId=$("#mrlTemplate"+i+"").attr('data-rownum');
		     var datacalctype=$("#mrlTemplate"+i+" > td").attr('data-calctype');
		   	 var datacalcformula=$("#mrlTemplate"+i+" > td").attr('data-calcformala');
   	     	 if(datacalctype=="C" && stringHasValue(datacalcformula)){
 					var arry = datacalcformula.split(",");
		 	   	var tot=0;
		 		var col=0;
  					 for(var k=0;k<arry.length;k++){
				 	 var v=arry[k].trim();
				 	 	 col=v-1;
						 var Inval=$('#mrlTemplate'+col+'').find('td > input#sesMonth'+L+col+'').val();
						 if(stringHasValue(Inval) && Inval!="0"){
				  			 Inval=Inval.replace(/\,/g,''); 
				  			 Inval =parseFloat(Inval);
						  		if(Inval!="" && Inval!="undefined" && !isNaN(Inval)){
						  			 tot += Inval;
						  			 
						  		} 
					     }
  				    }
   					if(tot!="0"){
   						$('#mrlTemplate'+i+'').find('td > input#Month'+L+productRowId+'').val(fnAddComma1(tot.toFixed(2),2));
   						$('#mrlTemplate'+i+'').find('td > input#sesMonth'+L+productRowId+'').val(tot);
			   		}else{
			   			$('#mrlTemplate'+i+'').find('td > input#Month'+L+productRowId+'').val('');
			   			$('#mrlTemplate'+i+'').find('td > input#sesMonth'+L+productRowId+'').val('');
	   			 	 }  
	  		 }
  		 }
	  }
}
function fnSumOfYTDTotal(Id,size){
	  /* Calculating Row Wise Total YTD*/	 
	  var rowSize = size+parseInt(1);
	  for(var j=0;j<arrayRowLength ;j++){
		  var tot = 0;
		  for(var i=0;i<visionPlanDataACSize;i++){
		  	 if($('#mrlTemplate'+j+'').find('td > input#Month'+i+j+'').length>0){
				 var Inval=$('#mrlTemplate'+j+'').find('td > input#sesMonth'+i+j+'').val();
				 if(stringHasValue(Inval) && Inval!="0"){
		  			 Inval=Inval.replace(/\,/g,''); 
		  			 Inval =parseFloat(Inval);
				  		if(Inval!="" && Inval!="undefined" && !isNaN(Inval)){
				  			tot += Inval;
				  		} 
			  		}
			  	}	
		  }
			 if(tot!="0"){
		   		 document.getElementById('MonthYtd'+j+'').value=fnAddComma1(tot.toFixed(2),2);
		 		 document.getElementById('sesMonthYtd'+j+'').value=tot;
			 }else{
			   	 document.getElementById('MonthYtd'+j+'').value="";
			 	 document.getElementById('sesMonthYtd'+j+'').value="";
		 	 }
	  }
	 /* Calculating MRL Total YTD*/	 
	  var tot = 0;
	  var rowSize = size+parseInt(1);
	  for(var i=0;i<arrayRowLength ;i++){
		  if($('#mrlTemplate'+i+'').find('td > input#MonthYtd'+i+'').length>0){
		  	if($('#mrlTemplate'+i+'').find('td > input#MonthYtd'+i+'').attr('data-calctype')=="L"){
				 var Inval=document.getElementById('sesMonthYtd'+i+'').value;
				 if(stringHasValue(Inval) && Inval!="0"){
		 			 Inval=Inval.replace(/\,/g,''); 
		 			 Inval =parseFloat(Inval);
			  		if(Inval!="" && Inval!="undefined" && !isNaN(Inval)){
			  			tot += Inval;
			  		} 
		  		}
		  	}
		}
	  }
	  if(tot!="0"){
 		 document.getElementById('MonthYtd'+arrayRowLength+'').value=fnAddComma1(tot.toFixed(2),2);
		 document.getElementById('sesMonthYtd'+arrayRowLength+'').value=tot;
	  }else{
	   	 document.getElementById('MonthYtd'+arrayRowLength+'').value="";
	 	 document.getElementById('sesMonthYtd'+arrayRowLength+'').value="";
	  } 
}
function fnSumOfAllMRLTotal(value,size,Id,Obj,trId,rowDef,arrayRowLength){
  var rowSize = size+parseInt(2);
  for(var i=0;i<size;i++){
    var tot=0;
		for(var j=0;j<=arrayRowLength;j++){
		    if($('#mrlTemplate'+j+'').find('td > input#Month'+i+j+'').length>0){
				if($('#mrlTemplate'+j+'').find('td > input#Month'+i+j+'').attr('data-calctype')=="L"){
				  var Inval=$('#mrlTemplate'+j+'').find('td > input#sesMonth'+i+j+'').val();
				  if(stringHasValue(Inval) && Inval!="0"){
		  			 Inval=Inval.replace(/\,/g,''); 
		  			 Inval =parseFloat(Inval);
				  		if(Inval!="" && Inval!="undefined" && !isNaN(Inval)){
				  			tot += Inval;
				  		}
			  		}
	  	     }
	  	   } 
		}
		 if(tot!="0"){
	   		 document.getElementById('MonthMrl'+i+arrayRowLength+'').value=fnAddComma1(tot.toFixed(2),2);
	 		 document.getElementById('sesMonthMrl'+i+arrayRowLength+'').value=tot;
		 }else{
		   	 document.getElementById('MonthMrl'+i+arrayRowLength+'').value="";
		 	 document.getElementById('sesMonthMrl'+i+arrayRowLength+'').value="";
	 	 }
  }
}

function fnSumOfMRL(strTab,value,size,Id,Obj,trId,rowDef,arrayRowLength,operation){
	var cnt="0";
	if((value.indexOf("-")>0 || value.indexOf("%")>=0 || value.indexOf(">")>=0 || value.indexOf("<")>=0)){
		document.getElementById('MonthMrl'+Id+trId+'').value="";
		$.msgBox({
			title:"<message:message code='error' javaScriptEscape='true' />",
		    content:"Special character is not allowed",
		    type:"error"
		});
		document.getElementById('MonthMrl'+Id+trId+'').value=document.getElementById('sesMonthMrl'+Id+trId+'').value;
		return false;
	}
	for (var i=0; i<size;i++){
	  	var val=$('#mrlTemplate'+i+'').find('td > input#Month'+Id+i+'').val();
		if ((val==0) || (val===undefined) || (val=="") || (!stringHasValue(val))){
		}else{
			cnt="1";
		}
	}
	if(cnt>="1" && !stringHasValue(value)){
		document.getElementById('MonthMrl'+Id+size+'').value=document.getElementById('sesMonthMrl'+Id+size+'').value;
		return false;
	}
	    value=value.replace(/\,/g,''); 
    	  var sizeExistsVal=0;
			  $(""+strTab+" > #gridtableID_wrapper > .dataTables_scroll > .dataTables_scrollBody > #gridtableID > tbody > tr > td:nth-child(1)")
			  .each(function(i) {
					  var datacalctype=$(this).attr('data-calctype');
					  if(datacalctype=="C"){
					  		var InVal=1;
						  sizeExistsVal += InVal;
					 }
			  });
		sizeExistsVal=size-sizeExistsVal;
		var value1 = (value/sizeExistsVal);
		for (var i=0; i<size;i++){
			if(cnt=="1"){
				var existiongValue=$('#mrlTemplate'+i+'').find('td > input#sesMonth'+Id+i+'').val();
					existiongValue=existiongValue.replace(/\,/g,''); 
				var oldTotal=document.getElementById('sesMonthMrl'+Id+size+'').value;
					oldTotal=oldTotal.replace(/\,/g,''); 
				var newTotal=document.getElementById('MonthMrl'+Id+size+'').value;
					newTotal=newTotal.replace(/\,/g,''); 
					
				if(stringHasValue(existiongValue) && stringHasValue(oldTotal) && stringHasValue(newTotal)){					
					var calcValue = (existiongValue/oldTotal)*newTotal;
						calcValue=calcValue.toString();
					  	var val=$('#mrlTemplate'+i+'').find('td > input#Month'+Id+i+'').val();
					if ((val==0) || (val===undefined) || (val=="") || (!stringHasValue(val))){
					}else{
						  var valueCh1=calcValue.toString();
						   valueCh1=fnAddComma1(valueCh1,2);
						   valueCh1=valueCh1.replace(/\,./g,'');
						 if((fnAddComma1(calcValue,2)!="0.00" && fnAddComma1(calcValue,2)!="0") && (isNaN(valueCh1)==false)){
							 $('#mrlTemplate'+i+'').find('td > input#Month'+Id+i+'').val(fnAddComma1(Number(calcValue).toFixed(2),2));
							 $('#mrlTemplate'+i+'').find('td > input#sesMonth'+Id+i+'').val(calcValue);
						 }else{
							 $('#mrlTemplate'+i+'').find('td > input#Month'+Id+i+'').val('');
							 $('#mrlTemplate'+i+'').find('td > input#sesMonth'+Id+i+'').val('');
						 }
					}
					var valueCh1=value.toString();
					   valueCh1=fnAddComma1(valueCh1,2);
					   valueCh1=valueCh1.replace(/\,./g,'');
					   if((fnAddComma1(value.toString(),2)!="0.00" && fnAddComma1(value.toString(),2)!="0") && (isNaN(valueCh1)==false)){
						document.getElementById('MonthMrl'+Id+size+'').value=fnAddComma1(Number(value).toFixed(2),2);
					 }else{
						document.getElementById('MonthMrl'+Id+size+'').value="";
					 }
				}
			}else{
					var valueCh1=value1.toString();
					   valueCh1=fnAddComma1(valueCh1,2);
					   valueCh1=valueCh1.replace(/\,./g,'');
					 if((fnAddComma1(value1.toString(),2)!="0.00" && fnAddComma1(value1.toString(),2)!="0") && (isNaN(valueCh1)==false)){
						 $('#mrlTemplate'+i+'').find('td > input#Month'+Id+i+'').val(fnAddComma1(value1.toFixed(2),2));
						 $('#mrlTemplate'+i+'').find('td > input#sesMonth'+Id+i+'').val(value1);
					 }else{
						 $('#mrlTemplate'+i+'').find('td > input#Month'+Id+i+'').val('');
						 $('#mrlTemplate'+i+'').find('td > input#sesMonth'+Id+i+'').val('');
					 }
					   var valueCh1=value.toString();
					   valueCh1=fnAddComma1(valueCh1,2);
					   valueCh1=valueCh1.replace(/\,./g,'');
					 if((fnAddComma1(value.toString(),2)!="0.00" && fnAddComma1(value.toString(),2)!="0") && (isNaN(valueCh1)==false)){
						document.getElementById('MonthMrl'+Id+size+'').value=fnAddComma1(Number(value).toFixed(2),2);
					 }else{
						document.getElementById('MonthMrl'+Id+size+'').value="";
					 }
				}	
			}
			document.getElementById('sesMonthMrl'+Id+size+'').value=value;
			
		/*Related YTD Value*/	
		  var rowSize = size+parseInt(2);
		  for(var i=0;i<size;i++){
		    var tot=0;
				for(var j=0;j<=arrayRowLength;j++){
					if($('#mrlTemplate'+i+'').find('td > input#Month'+j+i+'').length>0){
						  var Inval=$('#mrlTemplate'+i+'').find('td > input#sesMonth'+j+i+'').val();
						  if(stringHasValue(Inval) && Inval!="0"){
				  			 Inval=Inval.replace(/\,/g,''); 
				  			 Inval =parseFloat(Inval);
						  		if(Inval!="" && Inval!="undefined" && !isNaN(Inval)){
						  			tot += Inval;
						  		}
					  		}
			  	   } 
				}
				 if(tot!="0"){
			   		 document.getElementById('MonthYtd'+i+'').value=fnAddComma1(tot.toFixed(2),2);
			 		 document.getElementById('sesMonthYtd'+i+'').value=tot;
				 }else{
				   	 document.getElementById('MonthYtd'+i+'').value="";
				 	 document.getElementById('sesMonthYtd'+i+'').value="";
			 	 }
		  } 
}

function fnSumOfYTDCalcTotal(Id,size){
	  /* Calculating Row Wise Total YTD*/	 
	  var rowSize = size+parseInt(1);
	  for(var j=0;j<arrayRowLength ;j++){
		  var tot = 0;
		  for(var i=0;i<visionPlanDataACSize;i++){
			 if($('#mrlTemplate'+j+'').find('td > input#Month'+i+j+'').length>0){
				var Inval=$('#mrlTemplate'+j+'').find('td > input#sesMonth'+i+j+'').val();
				 if(stringHasValue(Inval) && Inval!="0"){
		  			 Inval=Inval.replace(/\,/g,''); 
		  			 Inval =parseFloat(Inval);
				  		if(Inval!="" && Inval!="undefined" && !isNaN(Inval)){
				  			tot += Inval;
				  		} 
			  		}
			  	}	
		  }
		 if(tot!="0"){
	   		 document.getElementById('MonthYtd'+j+'').value=fnAddComma1(tot.toFixed(2),2);
	 		 document.getElementById('sesMonthYtd'+j+'').value=tot;
		 }else{
		   	 document.getElementById('MonthYtd'+j+'').value="";
		 	 document.getElementById('sesMonthYtd'+j+'').value="";
	 	 }
	  }
}

function fnSumOfYTD(value,size,Id,Obj,trId,rowDef,arrayRowLength){
	var cnt="0";
	if((value.indexOf("-")>0 || value.indexOf("%")>=0 || value.indexOf(">")>=0 || value.indexOf("<")>=0)){
		document.getElementById('MonthYtd'+Id+'').value="";
		$.msgBox({
			title:"<message:message code='error' javaScriptEscape='true' />",
		    content:"Special character is not allowed",
		    type:"error"
		});
		document.getElementById('MonthYtd'+Id+'').value=document.getElementById('sesMonthYtd'+Id+'').value;
		return false;
	}
	for (var i=0; i<size;i++){
		if (($('#mrlTemplate'+trId+'').find('td > input#Month'+i+Id+'').val()==0) || ($('#mrlTemplate'+trId+'').find('td > input#Month'+i+Id+'').val()===undefined) || ($('#mrlTemplate'+trId+'').find('td > input#Month'+i+Id+'').val()=="") || (!stringHasValue($('#mrlTemplate'+trId+'').find('td > input#Month'+i+Id+'').val()))){
		}else{
			cnt="1";
		}
	}
	if(cnt>="1" && !stringHasValue(value)){
		document.getElementById('MonthYtd'+Id+'').value=document.getElementById('sesMonthYtd'+Id+'').value;
		return false;
	}
	    value=value.replace(/\,/g,''); 
    	  var sizeExistsVal=size;
		var value1 = (value/sizeExistsVal);
		for (var i=0; i<size;i++){
			if(cnt=="1"){
				var existiongValue=$('#mrlTemplate'+trId+'').find('td > input#sesMonth'+i+Id+'').val();
					existiongValue=existiongValue.replace(/\,/g,''); 
				var oldTotal=document.getElementById('sesMonthYtd'+Id+'').value;
					oldTotal=oldTotal.replace(/\,/g,''); 
				var newTotal=document.getElementById('MonthYtd'+Id+'').value;
					newTotal=newTotal.replace(/\,/g,''); 
			if(stringHasValue(existiongValue) && stringHasValue(oldTotal) && stringHasValue(newTotal)){					
					var calcValue = (existiongValue/oldTotal)*newTotal;
						calcValue=calcValue.toString();
					if (($('#mrlTemplate'+trId+'').find('td > input#Month'+i+Id+'').val()==0) || ($('#mrlTemplate'+trId+'').find('td > input#Month'+i+Id+'').val()===undefined) || ($('#mrlTemplate'+trId+'').find('td > input#Month'+i+Id+'').val()=="") || (!stringHasValue($('#mrlTemplate'+trId+'').find('td > input#Month'+i+Id+'').val()))){
					}else{
						  var valueCh1=calcValue.toString();
						   valueCh1=fnAddComma1(valueCh1,2);
						   valueCh1=valueCh1.replace(/\,./g,'');
						 if((fnAddComma1(calcValue,2)!="0.00" && fnAddComma1(calcValue,2)!="0") && (isNaN(valueCh1)==false)){
							$('#mrlTemplate'+trId+'').find('td > input#Month'+i+Id+'').val(fnAddComma1(Number(calcValue).toFixed(2),2));
							$('#mrlTemplate'+trId+'').find('td > input#sesMonth'+i+Id+'').val(calcValue);
						 }else{
							$('#mrlTemplate'+trId+'').find('td > input#Month'+i+Id+'').val('');
							$('#mrlTemplate'+trId+'').find('td > input#sesMonth'+i+Id+'').val('');
						 }
					}
					var valueCh1=value.toString();
					   valueCh1=fnAddComma1(valueCh1,2);
					   valueCh1=valueCh1.replace(/\,./g,'');
					   if((fnAddComma1(value.toString(),2)!="0.00" && fnAddComma1(value.toString(),2)!="0") && (isNaN(valueCh1)==false)){
							document.getElementById('MonthYtd'+Id+'').value=fnAddComma1(Number(value).toFixed(2),2);
					   }else{
							document.getElementById('MonthYtd'+Id+'').value="";
					  }
				}
			}else{
					var valueCh1=value1.toString();
					   valueCh1=fnAddComma1(valueCh1,2);
					   valueCh1=valueCh1.replace(/\,./g,'');
					 if((fnAddComma1(value1.toString(),2)!="0.00" && fnAddComma1(value1.toString(),2)!="0") && (isNaN(valueCh1)==false)){
						$('#mrlTemplate'+trId+'').find('td > input#Month'+i+Id+'').val(fnAddComma1(value1.toFixed(2),2));
						$('#mrlTemplate'+trId+'').find('td > input#sesMonth'+i+Id+'').val(value1);
					 }else{
						$('#mrlTemplate'+trId+'').find('td > input#Month'+i+Id+'').val('');
						$('#mrlTemplate'+trId+'').find('td > input#sesMonth'+i+Id+'').val('');
					 }
					   var valueCh1=value.toString();
					   valueCh1=fnAddComma1(valueCh1,2);
					   valueCh1=valueCh1.replace(/\,./g,'');
					 if((fnAddComma1(value.toString(),2)!="0.00" && fnAddComma1(value.toString(),2)!="0") && (isNaN(valueCh1)==false)){
						document.getElementById('MonthYtd'+Id+'').value=fnAddComma1(Number(value).toFixed(2),2);
					 }else{
						document.getElementById('MonthYtd'+Id+'').value="";
					 }
				}	
			}
			document.getElementById('sesMonthYtd'+Id+'').value=value;
}

function fnSumOfYTDCal(strTab,value,size,Id,Obj,trId,rowDef,arrayRowLength,operation){
	 var cnt="0";
	if((value.indexOf("-")>0 || value.indexOf("%")>=0 || value.indexOf(">")>=0 || value.indexOf("<")>=0)){
		document.getElementById('MonthYtd'+Id+'').value="";
		$.msgBox({
			title:"<message:message code='error' javaScriptEscape='true' />",
		    content:"Special character is not allowed",
		    type:"error"
		});
		document.getElementById('MonthYtd'+Id+'').value=document.getElementById('sesMonthYtd'+Id+'').value;
		return false;
	}
	
	for (var i=0; i<arrayRowLength;i++){
		if ((document.getElementById('MonthYtd'+i+'').value==0) || (document.getElementById('MonthYtd'+i+'').value===undefined) || (document.getElementById('MonthYtd'+i+'').value=="") || (!stringHasValue(document.getElementById('MonthYtd'+i+'').value))){
		}else{
			cnt="1";
		}
	}
	if(cnt>="1" && !stringHasValue(value)){
		document.getElementById('MonthYtd'+Id+'').value=document.getElementById('sesMonthYtd'+Id+'').value;
		return false;
	}
	    value=value.replace(/\,/g,''); 
    	  var sizeExistsVal=0;
			  $(""+strTab+" > #gridtableID_wrapper > .dataTables_scroll > .dataTables_scrollBody > #gridtableID > tbody > tr > td:nth-child(1)")
			  .each(function(i) {
					  var datacalctype=$(this).attr('data-calctype');
					  if(datacalctype=="C"){
					  		var InVal=1;
						  sizeExistsVal += InVal;
					 }
			  });
		//sizeExistsVal=size-sizeExistsVal;
		//var value1 = (value/sizeExistsVal);
		var exactVal=arrayRowLength-sizeExistsVal;
		var value1 = (value/exactVal);
		
		for (var i=0; i<arrayRowLength ;i++){
			if(cnt=="1"){
				var existiongValue=document.getElementById('sesMonthYtd'+i+'').value;
					existiongValue=existiongValue.replace(/\,/g,''); 
				var oldTotal=document.getElementById('sesMonthYtd'+Id+'').value;
					oldTotal=oldTotal.replace(/\,/g,''); 
				var newTotal=document.getElementById('MonthYtd'+Id+'').value;
					newTotal=newTotal.replace(/\,/g,''); 
				if(stringHasValue(existiongValue) && stringHasValue(oldTotal) && stringHasValue(newTotal)){					
					var calcValue = (existiongValue/oldTotal)*newTotal;
						calcValue=calcValue.toString();
					if ((document.getElementById('MonthYtd'+i+'').value==0) || (document.getElementById('MonthYtd'+i+'').value===undefined) || (document.getElementById('MonthYtd'+i+'').value=="") || (!stringHasValue(document.getElementById('MonthYtd'+i+'').value))){
					}else{
						  var valueCh1=calcValue.toString();
						   valueCh1=fnAddComma1(valueCh1,2);
						   valueCh1=valueCh1.replace(/\,./g,'');
						 if((fnAddComma1(calcValue,2)!="0.00" && fnAddComma1(calcValue,2)!="0") && (isNaN(valueCh1)==false)){
							document.getElementById('MonthYtd'+i+'').value=fnAddComma1(Number(calcValue).toFixed(2),2);
							fnSumOfYTD(fnAddComma1(Number(calcValue).toFixed(2),2),size,i,Obj,i,'YTD',arrayRowLength);
							document.getElementById('sesMonthYtd'+i+'').value=calcValue;
							document.getElementById('MonthYtd'+i+'').value=fnAddComma1(Number(calcValue).toFixed(2),2);
						 }else{
							document.getElementById('MonthYtd'+i+'').value="";
							document.getElementById('sesMonthYtd'+i+'').value="";
						 }
					}
					var valueCh1=value.toString();
					   valueCh1=fnAddComma1(valueCh1,2);
					   valueCh1=valueCh1.replace(/\,./g,'');
					   if((fnAddComma1(value.toString(),2)!="0.00" && fnAddComma1(value.toString(),2)!="0") && (isNaN(valueCh1)==false)){
						document.getElementById('MonthYtd'+Id+'').value=fnAddComma1(Number(value).toFixed(2),2);
					 }else{
						document.getElementById('MonthYtd'+Id+'').value="";
					 }
				}
			}else{
					var value1=value/exactVal;
					var valueCh1=value1.toString();
					   valueCh1=fnAddComma1(valueCh1,2);
					   valueCh1=valueCh1.replace(/\,./g,'');
					 if((fnAddComma1(value1.toString(),2)!="0.00" && fnAddComma1(value1.toString(),2)!="0") && (isNaN(valueCh1)==false)){
						document.getElementById('MonthYtd'+i+'').value=fnAddComma1(value1.toFixed(2),2);
						fnSumOfYTD(fnAddComma1(value1.toFixed(2),2),size,i,Obj,i,'YTD',arrayRowLength);
						document.getElementById('sesMonthYtd'+i+'').value=value1;
					 }else{
						document.getElementById('MonthYtd'+i+'').value="";
						document.getElementById('sesMonthYtd'+i+'').value="";
					 }
					   var valueCh1=value.toString();
					   valueCh1=fnAddComma1(valueCh1,2);
					   valueCh1=valueCh1.replace(/\,./g,'');
					 if((fnAddComma1(value.toString(),2)!="0.00" && fnAddComma1(value.toString(),2)!="0") && (isNaN(valueCh1)==false)){
						document.getElementById('MonthYtd'+Id+'').value=fnAddComma1(Number(value).toFixed(2),2);
					 }else{
						document.getElementById('MonthYtd'+Id+'').value="";
					 }
				}	
			}
			document.getElementById('sesMonthYtd'+Id+'').value=value;
}

function addMrlColums(mrlSize,strTab,def){

	 /*Calculating Calc Type Using calc formala*/
		 for(var L=0;L<arrayMonthLength;L++){
			var tot=0;
			 for(var i=0;i<=arrayRowLength;i++){
			     var productRowId=$("#mrlTemplate"+i+"").attr('data-rownum');
			     var datacalctype=$("#mrlTemplate"+i+" > td").attr('data-calctype');
			   	 var datacalcformula=$("#mrlTemplate"+i+" > td").attr('data-calcformala');
	   	     	 if(datacalctype=="C" && stringHasValue(datacalcformula)){
	 					var arry = datacalcformula.split(",");
			 	   	var tot=0;
			 		var col=0;
	  					 for(var k=0;k<arry.length;k++){
					 	 var v=arry[k].trim();
					 	 	 col=v-1;
							 var Inval=$('#mrlTemplate'+col+'').find('td > input#sesMonth'+L+col+'').val();
							 if(stringHasValue(Inval) && Inval!="0"){
					  			 Inval=Inval.replace(/\,/g,''); 
					  			 Inval =parseFloat(Inval);
							  		if(Inval!="" && Inval!="undefined" && !isNaN(Inval)){
							  			 tot += Inval;
							  			 
							  		} 
						     }
	  				    }
	   					if(tot!="0"){
	   						$('#mrlTemplate'+i+'').find('td > input#Month'+L+productRowId+'').val(fnAddComma1(tot.toFixed(2),2));
	   						$('#mrlTemplate'+i+'').find('td > input#sesMonth'+L+productRowId+'').val(tot);
				   		}else{
				   			$('#mrlTemplate'+i+'').find('td > input#Month'+L+productRowId+'').val('');
				   			$('#mrlTemplate'+i+'').find('td > input#sesMonth'+L+productRowId+'').val('');
		   			 	 }  
		  		 }
	  		 }
		  }

	
	     for(var i=0;i<visionPlanDataACSize;i++){
			 for(var L=0;L<arrayRowLength;L++){
				 if($('#mrlTemplate'+L+'').find('td > input#Month'+i+L+'').length>0){
					 var val=$('#mrlTemplate'+L+'').find('td > input#Month'+i+L+'').val();
					if(stringHasValue(val)){
						val=replaceingComma(val);
						$('#mrlTemplate'+L+'').find('td > input#Month'+i+L+'').val(fnAddComma1(val,2));
					}
				 }
			 }
			  if(document.getElementById('MonthYtd'+i+'')){
				 var val=document.getElementById('MonthYtd'+i+'').value;
				 val=replaceingComma(val);
		   	 	document.getElementById('MonthYtd'+i+'').value=fnAddComma1(val,2);
		   	 	document.getElementById('sesMonthYtd'+i+'').value=val;
			 } 
	    }

	    for(var i=0;i<visionPlanDataACSize;i++){
	      var tot=0;
	  		for(var j=0;j<=arrayRowLength ;j++){
				 if($('#mrlTemplate'+j+'').find('td > input#Month'+i+j+'').length>0){
	  				if($('#mrlTemplate'+j+'').find('td > input#Month'+i+j+'').attr('data-calctype')=="L"){
	  				  var Inval=$('#mrlTemplate'+j+'').find('td > input#sesMonth'+i+j+'').val();
	  				  if(stringHasValue(Inval) && Inval!="0"){
	  		  			 Inval=Inval.replace(/\,/g,''); 
	  		  			 Inval =parseFloat(Inval);
	  				  		if(Inval!="" && Inval!="undefined" && !isNaN(Inval)){
	  				  			tot += Inval;
	  				  		}
	  			  		}
	  	  	     }
	  	  	   } 
	  		}
	  		 if(tot!="0"){
		  		 tot=replaceingComma(tot);
	  	   		 document.getElementById('MonthMrl'+i+arrayRowLength+'').value=fnAddComma1(tot,2);;
	  	 		 document.getElementById('sesMonthMrl'+i+arrayRowLength+'').value=tot;
	  		 }else{
	  		   	 document.getElementById('MonthMrl'+i+arrayRowLength+'').value="";
	  		 	 document.getElementById('sesMonthMrl'+i+arrayRowLength+'').value="";
	  	 	 } 
	    }
		 fnSumOfYTDTotal(0,arrayRowLength);

	   	var tot=0;
			 for(var L=0;L<arrayRowLength;L++){
				 var datacalctype=$("#MonthYtd"+L+"").attr('data-calctype');
			   	 var datacalcformula=$("#MonthYtd"+L+"").attr('data-calcformala');
		   		 	if(datacalctype=="C" && stringHasValue(datacalcformula)){
		   				var arry = datacalcformula.split(",");
  					 for(var k=0;k<arry.length;k++){
					 	 var v=arry[k].trim();
					 	 var col=v-1;
						 var Inval=document.getElementById('sesMonthYtd'+col+'').value;
							 if(stringHasValue(Inval) && Inval!="0"){
					  			 Inval=Inval.replace(/\,/g,''); 
				  				 Inval =parseFloat(Inval);
						  		if(Inval!="" && Inval!="undefined" && !isNaN(Inval)){
						  			 tot += Inval;
						  		} 
					  		 }
			  		  }
  						 if(tot!="0"){
  							 tot=replaceingComma(tot);
  		  				     document.getElementById('MonthYtd'+L+'').value=fnAddComma1(tot);
  		  				     document.getElementById('sesMonthYtd'+L+'').value=tot;
  		  				     
  		  				 }else{
  		  			 	 	 var calcId=i-1;
  		  				   	 document.getElementById('MonthYtd'+L+'').value="";
  		  				 	 document.getElementById('sesMonthYtd'+L+'').value="";
  		  			 	 }
		  		 }
 	  }
}
/*******************************************************************************************************************************************/
</script>