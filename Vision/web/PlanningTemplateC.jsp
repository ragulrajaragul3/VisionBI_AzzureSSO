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
function fnValidateTempC(columnName,value,Id,trId){
	
	var pattern = /[0-9]/;
	var idx = value.search(pattern);

	if(stringHasValue(value) && value.indexOf('%')>=0 
			&& (value.indexOf('<')<=0 && value.indexOf('>')<=0)){
		$('#mrlTempCTemplate'+trId+'').find('td > input#'+columnName+Id+trId+'').val('');
		if  (columnName!="TemplateCMonthMrl"){
			document.getElementById('ses'+columnName+Id+'').value="";
		}
		$.msgBox({
			title:"<message:message code='error' javaScriptEscape='true' />",
		    content:"Please enter a valid number",
		    type:"error",
		    afterClose: function() { $('#mrlTempCTemplate'+trId+'').find('td > input#'+columnName+Id+trId+'').focus(); }
		});
	}
	if(stringHasValue(value) && idx<0){
		$('#mrlTempCTemplate'+trId+'').find('td > input#'+columnName+Id+trId+'').value="";
		if (columnName!="TemplateCMonthMrl"){
			document.getElementById('ses'+columnName+Id+trId+'').value="";
		}
		$.msgBox({
			title:"<message:message code='error' javaScriptEscape='true' />",
		    content:"Please enter a valid number",
		    type:"error",
		    afterClose: function() { $('#mrlTempCTemplate'+trId+'').find('td > input#'+columnName+Id+trId+'').focus(); }
		});
		return false;
	}
	if(value.indexOf("<>")>0 || value.indexOf("<.")>0 || value.indexOf("><")>0){
		$('#mrlTempCTemplate'+trId+'').find('td > input#'+columnName+Id+trId+'').value="";
		if(columnName!="TemplateCMonthMrl"){
			document.getElementById('ses'+columnName+Id+trId+'').value="";
		}
		$.msgBox({
			title:"<message:message code='error' javaScriptEscape='true' />",
		    content:"Please enter a valid number",
		    type:"error",
		    afterClose: function() { $('#mrlTempCTemplate'+trId+'').find('td > input#'+columnName+Id+trId+'').focus(); }
		});
		return false;
	}
	if(value.indexOf("-")>0){
		$('#mrlTempCTemplate'+trId+'').find('td > input#'+columnName+Id+trId+'').value="";
		if(columnName!="TemplateCMonthMrl"){
			document.getElementById('ses'+columnName+Id+trId+'').value="";
		}
		$.msgBox({
			title:"<message:message code='error' javaScriptEscape='true' />",
		    content:"Please enter a valid number",
		    type:"error",
		    afterClose: function() { $('#mrlTempCTemplate'+trId+'').find('td > input#'+columnName+Id+trId+'').focus(); }
		});
		return false;
	}
	if(value.indexOf("--")>=0){
		$('#mrlTempCTemplate'+trId+'').find('td > input#'+columnName+Id+trId+'').value="";
		if(columnName!="TemplateCMonthMrl"){
			document.getElementById('ses'+columnName+Id+trId+'').value="";
		}
		$.msgBox({
			title:"<message:message code='error' javaScriptEscape='true' />",
		    content:"Repeated (-) is not allowed",
		    type:"error",
		    afterClose: function() { $('#mrlTempCTemplate'+trId+'').find('td > input#'+columnName+Id+trId+'').focus(); }
		});
		return false;
	}
	if(value.indexOf("%%")>=0){
		$('#mrlTempCTemplate'+trId+'').find('td > input#'+columnName+Id+trId+'').value="";
		if(columnName!="TemplateCMonthMrl"){
			document.getElementById('ses'+columnName+Id+trId+'').value="";
		}
		$.msgBox({
			title:"<message:message code='error' javaScriptEscape='true' />",
		    content:"Repeated (%) is not allowed",
		    type:"error",
		    afterClose: function() { $('#mrlTempCTemplate'+trId+'').find('td > input#'+columnName+Id+trId+'').focus(); }
		});
		return false;
	}
	if(value.indexOf(">>")>=0){
		$('#mrlTempCTemplate'+trId+'').find('td > input#'+columnName+Id+trId+'').value="";
		if(columnName!="TemplateCMonthMrl"){
			document.getElementById('ses'+columnName+Id+trId+'').value="";
		}
		$.msgBox({
			title:"<message:message code='error' javaScriptEscape='true' />",
		    content:"Repeated (>) is not allowed",
		    type:"error",
		    afterClose: function() { $('#mrlTempCTemplate'+trId+'').find('td > input#'+columnName+Id+trId+'').focus(); }
		});
		return false;
	}
	if(value.indexOf("<<")>=0){
		$('#mrlTempCTemplate'+trId+'').find('td > input#'+columnName+Id+trId+'').value="";
		if(columnName!="TemplateCMonthMrl"){
			document.getElementById('ses'+columnName+Id+trId+'').value="";
		}
		$.msgBox({
			title:"<message:message code='error' javaScriptEscape='true' />",
		    content:"Repeated (<) is not allowed",
		    type:"error",
		    afterClose: function() { $('#mrlTempCTemplate'+trId+'').find('td > input#'+columnName+Id+trId+'').focus(); }
		});
		return false;
	}
	if(value.indexOf("..")>=0){
		$('#mrlTempCTemplate'+trId+'').find('td > input#'+columnName+Id+trId+'').value="";
		if(columnName!="TemplateCMonthMrl"){
			document.getElementById('ses'+columnName+Id+trId+'').value="";
		}
		$.msgBox({
			title:"<message:message code='error' javaScriptEscape='true' />",
		    content:"Repeated (.) is not allowed",
		    type:"error",
		    afterClose: function() { $('#mrlTempCTemplate'+trId+'').find('td > input#'+columnName+Id+trId+'').focus(); }
		});
		return false;
	}
	return true;
}

function fnValidateTempCYTD(columnName,value,Id){
	
	var pattern = /[0-9]/;
	var idx = value.search(pattern);

	if(stringHasValue(value) && value.indexOf('%')>=0 
			&& (value.indexOf('<')<=0 && value.indexOf('>')<=0)){
		 $('#mrlTempCTemplate'+trId+'').find('td > input#'+columnName+Id+'').value="";
		if  (columnName!="TemplateCMonthYtd"){
			document.getElementById('ses'+columnName+Id+'').value="";
		}
		$.msgBox({
			title:"<message:message code='error' javaScriptEscape='true' />",
		    content:"Please enter a valid number",
		    type:"error",
		    afterClose: function() {  $('#mrlTempCTemplate'+trId+'').find('td > input#'+columnName+Id+'').focus(); }
		});
	}
	
	if(stringHasValue(value) && idx<0){
		 $('#mrlTempCTemplate'+trId+'').find('td > input#'+columnName+Id+'').value="";
		if  (columnName!="TemplateCMonthYtd"){
			document.getElementById('ses'+columnName+Id+'').value="";
		}
		$.msgBox({
			title:"<message:message code='error' javaScriptEscape='true' />",
		    content:"Please enter a valid number",
		    type:"error",
		    afterClose: function() {  $('#mrlTempCTemplate'+trId+'').find('td > input#'+columnName+Id+'').focus(); }
		});
		return false;
	}
	if(value.indexOf("<>")>0 || value.indexOf("<.")>0 || value.indexOf("><")>0){
		 $('#mrlTempCTemplate'+trId+'').find('td > input#'+columnName+Id+'').value="";
		if(columnName!="TemplateCMonthYtd"){
			document.getElementById('ses'+columnName+Id+'').value="";
		}
		$.msgBox({
			title:"<message:message code='error' javaScriptEscape='true' />",
		    content:"Please enter a valid number",
		    type:"error",
		    afterClose: function() {  $('#mrlTempCTemplate'+trId+'').find('td > input#'+columnName+Id+'').focus(); }
		});
		return false;
	}
	if(value.indexOf("-")>0){
		 $('#mrlTempCTemplate'+trId+'').find('td > input#'+columnName+Id+'').value="";
		if(columnName!="TemplateCMonthYtd"){
			document.getElementById('ses'+columnName+Id+'').value="";
		}
		$.msgBox({
			title:"<message:message code='error' javaScriptEscape='true' />",
		    content:"Please enter a valid number",
		    type:"error",
		    afterClose: function() {  $('#mrlTempCTemplate'+trId+'').find('td > input#'+columnName+Id+'').focus(); }
		});
		return false;
	}
	if(value.indexOf("--")>=0){
		 $('#mrlTempCTemplate'+trId+'').find('td > input#'+columnName+Id+'').value="";
		if(columnName!="TemplateCMonthYtd"){
			document.getElementById('ses'+columnName+Id+'').value="";
		}
		$.msgBox({
			title:"<message:message code='error' javaScriptEscape='true' />",
		    content:"Repeated (-) is not allowed",
		    type:"error",
		    afterClose: function() {  $('#mrlTempCTemplate'+trId+'').find('td > input#'+columnName+Id+'').focus(); }
		});
		return false;
	}
	if(value.indexOf("%%")>=0){
		 $('#mrlTempCTemplate'+trId+'').find('td > input#'+columnName+Id+'').value="";
		if(columnName!="TemplateCMonthYtd"){
			document.getElementById('ses'+columnName+Id+'').value="";
		}
		$.msgBox({
			title:"<message:message code='error' javaScriptEscape='true' />",
		    content:"Repeated (%) is not allowed",
		    type:"error",
		    afterClose: function() {  $('#mrlTempCTemplate'+trId+'').find('td > input#'+columnName+Id+'').focus(); }
		});
		return false;
	}
	if(value.indexOf(">>")>=0){
		 $('#mrlTempCTemplate'+trId+'').find('td > input#'+columnName+Id+'').value="";
		if(columnName!="TemplateCMonthYtd"){
			document.getElementById('ses'+columnName+Id+'').value="";
		}
		$.msgBox({
			title:"<message:message code='error' javaScriptEscape='true' />",
		    content:"Repeated (>) is not allowed",
		    type:"error",
		    afterClose: function() { $('#mrlTempCTemplate'+trId+'').find('td > input#'+columnName+Id+'').focus(); }
		});
		return false;
	}
	if(value.indexOf("<<")>=0){
		 $('#mrlTempCTemplate'+trId+'').find('td > input#'+columnName+Id+'').value="";
		if(columnName!="TemplateCMonthMrl"){
			document.getElementById('ses'+columnName+Id+'').value="";
		}
		$.msgBox({
			title:"<message:message code='error' javaScriptEscape='true' />",
		    content:"Repeated (<) is not allowed",
		    type:"error",
		    afterClose: function() {  $('#mrlTempCTemplate'+trId+'').find('td > input#'+columnName+Id+'').focus(); }
		});
		return false;
	}
	if(value.indexOf("..")>=0){
		 $('#mrlTempCTemplate'+trId+'').find('td > input#'+columnName+Id+'').value="";
		if(columnName!="TemplateCMonthYtd"){
			document.getElementById('ses'+columnName+Id+'').value="";
		}
		$.msgBox({
			title:"<message:message code='error' javaScriptEscape='true' />",
		    content:"Repeated (.) is not allowed",
		    type:"error",
		    afterClose: function() {  $('#mrlTempCTemplate'+trId+'').find('td > input#'+columnName+Id+'').focus(); }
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

function validateTempCDecimalInValue1(value,maxbefore,maxafter,useNegative, range, 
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

function fnTempCommon(strTab,value,size,Id,Obj,trId,rowDef,arrayTempCRowLength){
	fnSumOfTempCAllCalcFormala(strTab,value,size,Id,Obj,trId,rowDef,arrayTempCRowLength);
	fnSumOfTempCAllMRLTotal(value,size,Id,Obj,trId,rowDef,arrayTempCRowLength);
	fnSumOfTempCYTDTotal(trId,size);
}

function Template3(columnName,strTab,size,Id,Obj,trId,rowDef,arrayTempCRowLength){
	var value=Obj.value;
	if(!validateTempCDecimalInValue1(value,16,2,true,'0.00 - 9,999,999,999,999,999.99',false,Obj)){
		return false;
	}
	 if(!fnValidateTempC(columnName,value,Id,trId)){
		$('#mrlTempCTemplate'+trId+'').find('td > input#TemplateCMonth'+Id+trId+'').val('');
		$('#mrlTempCTemplate'+trId+'').find('td > input#sesTemplateCMonth'+Id+trId+'').val('');
		fnTempCommon(strTab,value,size,Id,Obj,trId,rowDef,arrayTempCRowLength);
		return false;
	}
	if(value.indexOf('>')>=0 && value.indexOf('%')>=0 && value.indexOf('-')>=0 && rowDef!="MRL" && rowDef!="YTD" && rowDef!="YTDCal"){
		value = value.replace(">","");
		value = value.replace("%","");
		value = value.replace("-","");
		cellValueTempCAscByPercent(value,size,Id,Obj,trId,rowDef,arrayTempCRowLength,"-");
		fnTempCommon(strTab,value,size,Id,Obj,trId,rowDef,arrayTempCRowLength);
		return false;
	}else if(value.indexOf('>')>=0 && value.indexOf('%')>=0 && rowDef!="MRL" && rowDef!="YTD" && rowDef!="YTDCal"){
		value = value.replace(">","");
		value = value.replace("%","");
		cellValueTempCAscByPercent(value,size,Id,Obj,trId,rowDef,arrayTempCRowLength,"+");
		fnTempCommon(strTab,value,size,Id,Obj,trId,rowDef,arrayTempCRowLength);
		return false;
	}else if(value.indexOf('<')>=0 && value.indexOf('%')>=0 && value.indexOf('-')>=0 && rowDef!="MRL" && rowDef!="YTD" && rowDef!="YTDCal"){
		value = value.replace("<","");
		value = value.replace("%","");
		value = value.replace("-","");
		cellValueTempCDescByPercent(value,size,Id,Obj,trId,rowDef,arrayTempCRowLength,"-");
		fnTempCommon(strTab,value,size,Id,Obj,trId,rowDef,arrayTempCRowLength);
		return false;
	}else if(value.indexOf('<')>=0 && value.indexOf('%')>=0 && rowDef!="MRL" && rowDef!="YTD" && rowDef!="YTDCal"){
		value = value.replace("<","");
		value = value.replace("%","");
		cellValueTempCDescByPercent(value,size,Id,Obj,trId,rowDef,arrayTempCRowLength,"+");
		fnTempCommon(strTab,value,size,Id,Obj,trId,rowDef,arrayTempCRowLength);
		return false;
	}else if(value.indexOf('>')>=0 && rowDef!="MRL" && rowDef!="YTD" && rowDef!="YTDCal"){
		value = value.replace(">","");
		copycellValueTempCAsc(value,size,Id,Obj,trId,rowDef,arrayTempCRowLength);
		fnTempCommon(strTab,value,size,Id,Obj,trId,rowDef,arrayTempCRowLength);
		return false;
	}else if(value.indexOf('<')>=0 && rowDef!="MRL" && rowDef!="YTD" && rowDef!="YTDCal"){
		value = value.replace("<","");
		copycellValueTempCDesc(value,size,Id,Obj,trId,rowDef,arrayTempCRowLength);
		fnTempCommon(strTab,value,size,Id,Obj,trId,rowDef,arrayTempCRowLength);
		return false;
	}else if(value=='' && rowDef!="MRL" && rowDef!="YTD" && rowDef!="YTDCal"){
		$('#mrlTempCTemplate'+trId+'').find('td > input#TemplateCMonth'+Id+trId+'').val('');
		$('#mrlTempCTemplate'+trId+'').find('td > input#sesTemplateCMonth'+Id+trId+'').val('');
		fnTempCommon(strTab,value,size,Id,Obj,trId,rowDef,arrayTempCRowLength);
		return false;
	}else if(stringHasValue(value) && rowDef!="MRL" && rowDef!="YTD" && rowDef!="YTDCal"){
		if(value===undefined || value==''){
			var sesM=$('#mrlTempCTemplate'+trId+'').find('td > input#sesTemplateCMonth'+Id+trId+'').val();
			if(stringHasValue(sesM)){
				if(sesM=="0.00"){
					$('#mrlTempCTemplate'+trId+'').find('td > input#TemplateCMonth'+Id+trId+'').val('');
				}else{
					$('#mrlTempCTemplate'+trId+'').find('td > input#TemplateCMonth'+Id+trId+'').val(sesM);
				}
			}
			return false;
		}	
		if(fnValidateTempC('Month',value,Id,trId)){
		 	 var valueCh1=value.toString();
 			     valueCh1=valueCh1.replace(/\./g,'');
 			     valueCh1=replaceingComma(valueCh1);
	 			if(stringHasValue(value) && value.indexOf('0')=="0"){
					if(value=="0.00" || value=="0"){
						$('#mrlTempCTemplate'+trId+'').find('td > input#TemplateCMonth'+Id+trId+'').val('');
					}else{
						$('#mrlTempCTemplate'+trId+'').find('td > input#TemplateCMonth'+Id+trId+'').val('');
					} 
					value=replaceingComma(value);
					$('#mrlTempCTemplate'+trId+'').find('td > input#TemplateCMonth'+Id+trId+'').val('');
					$('#mrlTempCTemplate'+trId+'').find('td > input#sesTemplateCMonth'+Id+trId+'').val('');
					fnTempCommon(strTab,value,size,Id,Obj,trId,rowDef,arrayTempCRowLength);
					return false;
				}
			if((fnAddComma1(value,2)!="0.00" && fnAddComma1(value,2)!="0") && (isNaN(valueCh1)==false)){
				value=replaceingComma(value);
				$('#mrlTempCTemplate'+trId+'').find('td > input#TemplateCMonth'+Id+trId+'').val(fnAddComma1(value,2));
				$('#mrlTempCTemplate'+trId+'').find('td > input#sesTemplateCMonth'+Id+trId+'').val(fnAddComma1(value,2));
			}else{
				$('#mrlTempCTemplate'+trId+'').find('td > input#TemplateCMonth'+Id+trId+'').val('');
				$('#mrlTempCTemplate'+trId+'').find('td > input#sesTemplateCMonth'+Id+trId+'').val('');
			}
			fnTempCommon(strTab,value,size,Id,Obj,trId,rowDef,arrayTempCRowLength);
			return false;
		}
	}else if(!stringHasValue(value) && rowDef!="MRL" && rowDef!="YTD" && rowDef!="YTDCal"){
		if(fnValidateTempC('Month',value,Id,trId)){
			$('#mrlTempCTemplate'+trId+'').find('td > input#TemplateCMonth'+Id+trId+'').val('');
			$('#mrlTempCTemplate'+trId+'').find('td > input#sesTemplateCMonth'+Id+trId+'').val('');
			fnTempCommon(strTab,value,size,Id,Obj,trId,rowDef,arrayTempCRowLength);
			return false;
		}
	}else if(rowDef=="MRL"){

		if(!fnValidateTempC('TemplateCMonthMrl',value,Id,trId)){
			var sesM=document.getElementById('sesTemplateCMonthMrl'+Id+trId+'').value;
			if(fnAddComma1(Number(sesM).toFixed(2),2)=="0.00"){
				document.getElementById('TemplateCMonthMrl'+Id+trId+'').value="";
			}else{
				document.getElementById('TemplateCMonthMrl'+Id+trId+'').value=fnAddComma1(Number(sesM).toFixed(2),2);
			}
			return false;
		}
		
		if((value.indexOf("-")>0 || value.indexOf("%")>=0 || value.indexOf(">")>=0 || value.indexOf("<")>=0)){
				document.getElementById('TemplateCMonthMrl'+Id+trId+'').value="";
				$.msgBox({
					title:"<message:message code='error' javaScriptEscape='true' />",
				    content:"Special character is not allowed",
				    type:"error"
				});
				var sesM=document.getElementById('sesTemplateCMonthMrl'+Id+trId+'').value;
				if(fnAddComma1(Number(sesM).toFixed(2),2)=="0.00"){
					document.getElementById('TemplateCMonthMrl'+Id+trId+'').value="";
				}else{
					document.getElementById('TemplateCMonthMrl'+Id+trId+'').value=fnAddComma1(Number(sesM).toFixed(2),2);
				}
				return false;
		}
		if((value==0) || (value===undefined) || (value=="") || (!stringHasValue(value))){
			if(value=="0"){
				   var tdIdx=$(Obj).parent('td').index();
				   $(""+strTab+" > #gridtableID_wrapper > .dataTables_scroll > .dataTables_scrollBody > #gridtableID > tbody > tr").each(function() {
				    	$(this).find("td:eq("+tdIdx+") >input").val('');
           		   });
           		   fnSumOfTempCMRL(strTab,value,size,Id,Obj,trId,rowDef,arrayTempCRowLength);
				   fnSumOfTempCAllCalcFormala(strTab,value,size,Id,Obj,trId,rowDef,arrayTempCRowLength);
				   fnSumOfTempCYTDTotal(trId,size); 
				  return false;
			}
				var sesM=document.getElementById('sesTemplateCMonthMrl'+Id+trId+'').value;
				if(fnAddComma1(Number(sesM).toFixed(2),2)=="0.00"){
					document.getElementById('TemplateCMonthMrl'+Id+trId+'').value="";
				}else{
					document.getElementById('TemplateCMonthMrl'+Id+trId+'').value=fnAddComma1(Number(sesM).toFixed(2),2);
				}
				return false;
		}
		fnSumOfTempCMRL(strTab,value,size,Id,Obj,trId,rowDef,arrayTempCRowLength);
		fnSumOfTempCAllCalcFormala(strTab,value,size,Id,Obj,trId,rowDef,arrayTempCRowLength);
		fnSumOfTempCYTDTotal(trId,size); 
		return false;
	}else if(rowDef=="YTD"){
		if(!fnValidateTempCYTD('TemplateCMonthYtd',value,Id)){
			var sesM=document.getElementById('sesTemplateCMonthYtd'+Id+'').value;
			if(fnAddComma1(Number(sesM).toFixed(2),2)=="0.00"){
				document.getElementById('TemplateCMonthYtd'+Id+'').value="";
			}else{
				document.getElementById('TemplateCMonthYtd'+Id+'').value=fnAddComma1(Number(sesM).toFixed(2),2);
			}
			return false;
		}
		if((value.indexOf("-")>0 || value.indexOf("%")>=0 || value.indexOf(">")>=0 || value.indexOf("<")>=0)){
			document.getElementById('TemplateCMonthYtd'+Id+'').value="";
			$.msgBox({
				title:"<message:message code='error' javaScriptEscape='true' />",
			    content:"Special character is not allowed",
			    type:"error"
			});
			var sesM=document.getElementById('sesTemplateCMonthYtd'+Id+'').value;
				if(fnAddComma1(Number(sesM).toFixed(2),2)=="0.00"){
					document.getElementById('TemplateCMonthYtd'+Id+'').value="";
				}else{
					document.getElementById('TemplateCMonthYtd'+Id+'').value=fnAddComma1(Number(sesM).toFixed(2),2);
				}
			return false;
		}
		if((value==0) || (value===undefined) || (value=="") || (!stringHasValue(value))){
			if(value=="0"){
				Id=Id+parseInt(1);
				 $(""+strTab+" > #gridtableID_wrapper > .dataTables_scroll > .dataTables_scrollBody > #gridtableID > tbody > tr:nth-child("+Id+") > td").find(':input').each(function() {
		              $(this).val('');
           		  });
					fnSumOfTempCAllCalcFormala(strTab,value,size,Id,Obj,trId,rowDef,arrayTempCRowLength);
					fnSumOfTempCYTDTotal(trId,size);
					fnSumOfTempCAllMRLTotal(value,size,Id,Obj,trId,rowDef,arrayTempCRowLength);
					return false;
			}		  
				var sesM=document.getElementById('sesTemplateCMonthYtd'+Id+'').value;
				if(fnAddComma1(Number(sesM).toFixed(2),2)=="0.00"){
					document.getElementById('TemplateCMonthYtd'+Id+'').value="";
				}else{
					document.getElementById('TemplateCMonthYtd'+Id+'').value=fnAddComma1(Number(sesM).toFixed(2),2);
				}
				return false;
		}
		fnSumOfTempCYTD(value,size,Id,Obj,trId,rowDef,arrayTempCRowLength);
		fnSumOfTempCAllCalcFormala(strTab,value,size,Id,Obj,trId,rowDef,arrayTempCRowLength);
		fnSumOfTempCYTDTotal(trId,size);
	 	fnSumOfTempCAllMRLTotal(value,size,Id,Obj,trId,rowDef,arrayTempCRowLength);  
		return false;
	}else if(rowDef=="YTDCal"){
		
		if(!fnValidateTempCYTD('TemplateCMonthYtd',value,Id)){
			var sesM=document.getElementById('sesTemplateCMonthYtd'+Id+'').value;
			if(fnAddComma1(Number(sesM).toFixed(2),2)=="0.00"){
				document.getElementById('TemplateCMonthYtd'+Id+'').value="";
			}else{
				document.getElementById('TemplateCMonthYtd'+Id+'').value=fnAddComma1(Number(sesM).toFixed(2),2);
			}
			return false;
		}
		if((value.indexOf("-")>0 || value.indexOf("%")>=0 || value.indexOf(">")>=0 || value.indexOf("<")>=0)){
			document.getElementById('TemplateCMonthYtd'+Id+'').value="";
			$.msgBox({
				title:"<message:message code='error' javaScriptEscape='true' />",
			    content:"Special character is not allowed",
			    type:"error"
			});
			var sesM=document.getElementById('sesTemplateCMonthYtd'+Id+'').value;
				if(fnAddComma1(Number(sesM).toFixed(2),2)=="0.00"){
					document.getElementById('TemplateCMonthYtd'+Id+'').value="";
				}else{
					document.getElementById('TemplateCMonthYtd'+Id+'').value=fnAddComma1(Number(sesM).toFixed(2),2);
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
				var sesM=document.getElementById('sesTemplateCMonthYtd'+Id+'').value;
				if(fnAddComma1(Number(sesM).toFixed(2),2)=="0.00"){
					document.getElementById('TemplateCMonthYtd'+Id+'').value="";
				}else{
					document.getElementById('TemplateCMonthYtd'+Id+'').value=fnAddComma1(Number(sesM).toFixed(2),2);
				}
				return false;
		}
		fnSumOfTempCYTDCal(strTab,value,size,Id,Obj,trId,rowDef,arrayTempCRowLength);
		fnSumOfTempCAllCalcFormala(strTab,value,size,Id,Obj,trId,rowDef,arrayTempCRowLength);
		fnSumOfTempCYTDCalcTotal(trId,size);
		fnSumOfTempCAllMRLTotal(value,size,Id,Obj,trId,rowDef,arrayTempCRowLength); 
	}
}	

function copycellValueTempCAsc(value,size,Id,Obj,trId,rowDef,arrayTempCRowLength){
	for (var i=Id; i<size;i++){
		value = value.replace(">","");
		 var valueCh1=value.toString();
		   valueCh1=fnAddComma1(valueCh1,2);
		   valueCh1=valueCh1.replace(/\,./g,'');
		 if((fnAddComma1(value,2)!="0.00" && fnAddComma1(value,2)!="0") && (isNaN(valueCh1)==false) && (stringHasValue(value))){
			 $('#mrlTempCTemplate'+trId+'').find('td > input#TemplateCMonth'+i+trId+'').val(fnAddComma1(Number(value).toFixed(2),2));
			 $('#mrlTempCTemplate'+trId+'').find('td > input#sesTemplateCMonth'+i+trId+'').val(value);
		 }else{
			 $('#mrlTempCTemplate'+trId+'').find('td > input#TemplateCMonth'+i+trId+'').val('');
			 $('#mrlTempCTemplate'+trId+'').find('td > input#sesTemplateCMonth'+i+trId+'').val('');
		 }
	}
}
function copycellValueTempCDesc(value,size,Id,Obj,trId,rowDef,arrayTempCRowLength){
	 for (var i = Id+1; --i>=0;){
		 value = value.replace("<","");
		 var valueCh1=value.toString();
		   valueCh1=fnAddComma1(valueCh1,2);
		   valueCh1=valueCh1.replace(/\,./g,'');
		  if((fnAddComma1(value,2)!="0.00" && fnAddComma1(value,2)!="0") && (isNaN(valueCh1)==false) && (stringHasValue(value))){
			 $('#mrlTempCTemplate'+trId+'').find('td > input#TemplateCMonth'+i+trId+'').val(fnAddComma1(Number(value).toFixed(2),2));
			 $('#mrlTempCTemplate'+trId+'').find('td > input#sesTemplateCMonth'+i+trId+'').val(value);
		 }else{
			 $('#mrlTempCTemplate'+trId+'').find('td > input#TemplateCMonth'+i+trId+'').val('');
			 $('#mrlTempCTemplate'+trId+'').find('td > input#sesTemplateCMonth'+i+trId+'').val('');
		 } 
	}
}
function cellValueTempCAscByPercent(value,size,Id,Obj,trId,rowDef,arrayTempCRowLength,operation){
	var value1 = 0.00;
	 for(var i=Id;i<size;i++){
	 	 var calVal = 0.00;
	 	 var val= $('#mrlTempCTemplate'+trId+'').find('td > input#TemplateCMonth'+i+trId+'').val();
		 if ((val==0) || (val===undefined) || (val=="") || (!stringHasValue(val))){
		 }else{
			 var sesVal = $('#mrlTempCTemplate'+trId+'').find('td > input#sesTemplateCMonth'+i+trId+'').val();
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
					$('#mrlTempCTemplate'+trId+'').find('td > input#TemplateCMonth'+i+trId+'').val(fnAddComma1(Number(calVal).toFixed(2),2));
					$('#mrlTempCTemplate'+trId+'').find('td > input#sesTemplateCMonth'+i+trId+'').val(calVal);
				}else{
					$('#mrlTempCTemplate'+trId+'').find('td > input#TemplateCMonth'+i+trId+'').val('');
					$('#mrlTempCTemplate'+trId+'').find('td > input#sesTemplateCMonth'+i+trId+'').val('');
				}
		 }
 	 }
}
function cellValueTempCDescByPercent(value,size,Id,Obj,trId,rowDef,arrayTempCRowLength,operation){
	var value1 = 0.00;
	  for (var i = Id+1; --i>=0;){
		var calVal = 0.00;
	 	var val= $('#mrlTempCTemplate'+trId+'').find('td > input#TemplateCMonth'+i+trId+'').val();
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
				$('#mrlTempCTemplate'+trId+'').find('td > input#TemplateCMonth'+i+trId+'').val(fnAddComma1(Number(calVal).toFixed(2),2));
				$('#mrlTempCTemplate'+trId+'').find('td > input#sesTemplateCMonth'+i+trId+'').val(calVal);
			}else{
				$('#mrlTempCTemplate'+trId+'').find('td > input#TemplateCMonth'+i+trId+'').val('');
				$('#mrlTempCTemplate'+trId+'').find('td > input#sesTemplateCMonth'+i+trId+'').val('');
			}
		}
	}
}
function fnSumOfTempCAllCalcFormala(strTab,value,size,Id,Obj,trId,rowDef,arrayTempCRowLength){
	 for(var L=0;L<arrayMonthLength;L++){
		var tot=0;
		 for(var i=0;i<=arrayTempCRowLength;i++){
		     var productRowId=$("#mrlTempCTemplate"+i+"").attr('data-rownum');
		     var datacalctype=$("#mrlTempCTemplate"+i+" > td").attr('data-calctype');
		   	 var datacalcformula=$("#mrlTempCTemplate"+i+" > td").attr('data-calcformala');
   	     	 if(datacalctype=="C" && stringHasValue(datacalcformula)){
 					var arry = datacalcformula.split(",");
		 	   	var tot=0;
		 		var col=0;
  					 for(var k=0;k<arry.length;k++){
				 	 var v=arry[k].trim();
				 	 	 col=v-1;
						 var Inval=$('#mrlTempCTemplate'+col+'').find('td > input#sesTemplateCMonth'+L+col+'').val();
						 if(stringHasValue(Inval) && Inval!="0"){
				  			 Inval=Inval.replace(/\,/g,''); 
				  			 Inval =parseFloat(Inval);
						  		if(Inval!="" && Inval!="undefined" && !isNaN(Inval)){
						  			 tot += Inval;
						  			 
						  		} 
					     }
  				    }
   					if(tot!="0"){
   						$('#mrlTempCTemplate'+i+'').find('td > input#TemplateCMonth'+L+productRowId+'').val(fnAddComma1(tot.toFixed(2),2));
   						$('#mrlTempCTemplate'+i+'').find('td > input#sesTemplateCMonth'+L+productRowId+'').val(tot);
			   		}else{
			   			$('#mrlTempCTemplate'+i+'').find('td > input#TemplateCMonth'+L+productRowId+'').val('');
			   			$('#mrlTempCTemplate'+i+'').find('td > input#sesTemplateCMonth'+L+productRowId+'').val('');
	   			 	 }  
	  		 }
  		 }
	  }
}
function fnSumOfTempCYTDTotal(Id,size){
	  /* Calculating Row Wise Total YTD*/	 
	  var rowSize = size+parseInt(1);
	  for(var j=0;j<arrayTempCRowLength ;j++){
		  var tot = 0;
		  for(var i=0;i<visionPlanDataACSize;i++){
		  	 if($('#mrlTempCTemplate'+j+'').find('td > input#TemplateCMonth'+i+j+'').length>0){
				 var Inval=$('#mrlTempCTemplate'+j+'').find('td > input#sesTemplateCMonth'+i+j+'').val();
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
		   		 document.getElementById('TemplateCMonthYtd'+j+'').value=fnAddComma1(tot.toFixed(2),2);
		 		 document.getElementById('sesTemplateCMonthYtd'+j+'').value=tot;
			 }else{
			   	 document.getElementById('TemplateCMonthYtd'+j+'').value="";
			 	 document.getElementById('sesTemplateCMonthYtd'+j+'').value="";
		 	 }
	  }
	 /* Calculating MRL Total YTD*/	 
	  var tot = 0;
	  var rowSize = size+parseInt(1);
	  for(var i=0;i<arrayTempCRowLength ;i++){
		  if($('#mrlTempCTemplate'+i+'').find('td > input#TemplateCMonthYtd'+i+'').length>0){
		  	if($('#mrlTempCTemplate'+i+'').find('td > input#TemplateCMonthYtd'+i+'').attr('data-calctype')=="L"){
				 var Inval=document.getElementById('sesTemplateCMonthYtd'+i+'').value;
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
 		 document.getElementById('TemplateCMonthYtd'+arrayTempCRowLength+'').value=fnAddComma1(tot.toFixed(2),2);
		 document.getElementById('sesTemplateCMonthYtd'+arrayTempCRowLength+'').value=tot;
	  }else{
	   	 document.getElementById('TemplateCMonthYtd'+arrayTempCRowLength+'').value="";
	 	 document.getElementById('sesTemplateCMonthYtd'+arrayTempCRowLength+'').value="";
	  } 
}
function fnSumOfTempCAllMRLTotal(value,size,Id,Obj,trId,rowDef,arrayTempCRowLength){
  var rowSize = size+parseInt(2);
  for(var i=0;i<size;i++){
    var tot=0;
		for(var j=0;j<=arrayTempCRowLength;j++){
		    if($('#mrlTempCTemplate'+j+'').find('td > input#TemplateCMonth'+i+j+'').length>0){
				if($('#mrlTempCTemplate'+j+'').find('td > input#TemplateCMonth'+i+j+'').attr('data-calctype')=="L"){
				  var Inval=$('#mrlTempCTemplate'+j+'').find('td > input#sesTemplateCMonth'+i+j+'').val();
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
	   		 document.getElementById('TemplateCMonthMrl'+i+arrayTempCRowLength+'').value=fnAddComma1(tot.toFixed(2),2);
	 		 document.getElementById('sesTemplateCMonthMrl'+i+arrayTempCRowLength+'').value=tot;
		 }else{
		   	 document.getElementById('TemplateCMonthMrl'+i+arrayTempCRowLength+'').value="";
		 	 document.getElementById('sesTemplateCMonthMrl'+i+arrayTempCRowLength+'').value="";
	 	 }
  }
}

function fnSumOfTempCMRL(strTab,value,size,Id,Obj,trId,rowDef,arrayTempCRowLength,operation){
	var cnt="0";
	if((value.indexOf("-")>0 || value.indexOf("%")>=0 || value.indexOf(">")>=0 || value.indexOf("<")>=0)){
		document.getElementById('TemplateCMonthMrl'+Id+trId+'').value="";
		$.msgBox({
			title:"<message:message code='error' javaScriptEscape='true' />",
		    content:"Special character is not allowed",
		    type:"error"
		});
		document.getElementById('TemplateCMonthMrl'+Id+trId+'').value=document.getElementById('sesTemplateCMonthMrl'+Id+trId+'').value;
		return false;
	}
	for (var i=0; i<size;i++){
	  	var val=$('#mrlTempCTemplate'+i+'').find('td > input#TemplateCMonth'+Id+i+'').val();
		if ((val==0) || (val===undefined) || (val=="") || (!stringHasValue(val))){
		}else{
			cnt="1";
		}
	}
	if(cnt>="1" && !stringHasValue(value)){
		document.getElementById('TemplateCMonthMrl'+Id+size+'').value=document.getElementById('sesTemplateCMonthMrl'+Id+size+'').value;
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
				var existiongValue=$('#mrlTempCTemplate'+i+'').find('td > input#sesTemplateCMonth'+Id+i+'').val();
					existiongValue=existiongValue.replace(/\,/g,''); 
				var oldTotal=document.getElementById('sesTemplateCMonthMrl'+Id+size+'').value;
					oldTotal=oldTotal.replace(/\,/g,''); 
				var newTotal=document.getElementById('TemplateCMonthMrl'+Id+size+'').value;
					newTotal=newTotal.replace(/\,/g,''); 
					
				if(stringHasValue(existiongValue) && stringHasValue(oldTotal) && stringHasValue(newTotal)){					
					var calcValue = (existiongValue/oldTotal)*newTotal;
						calcValue=calcValue.toString();
					  	var val=$('#mrlTempCTemplate'+i+'').find('td > input#TemplateCMonth'+Id+i+'').val();
					if ((val==0) || (val===undefined) || (val=="") || (!stringHasValue(val))){
					}else{
						  var valueCh1=calcValue.toString();
						   valueCh1=fnAddComma1(valueCh1,2);
						   valueCh1=valueCh1.replace(/\,./g,'');
						 if((fnAddComma1(calcValue,2)!="0.00" && fnAddComma1(calcValue,2)!="0") && (isNaN(valueCh1)==false)){
							 $('#mrlTempCTemplate'+i+'').find('td > input#TemplateCMonth'+Id+i+'').val(fnAddComma1(Number(calcValue).toFixed(2),2));
							 $('#mrlTempCTemplate'+i+'').find('td > input#sesTemplateCMonth'+Id+i+'').val(calcValue);
						 }else{
							 $('#mrlTempCTemplate'+i+'').find('td > input#TemplateCMonth'+Id+i+'').val('');
							 $('#mrlTempCTemplate'+i+'').find('td > input#sesTemplateCMonth'+Id+i+'').val('');
						 }
					}
					var valueCh1=value.toString();
					   valueCh1=fnAddComma1(valueCh1,2);
					   valueCh1=valueCh1.replace(/\,./g,'');
					   if((fnAddComma1(value.toString(),2)!="0.00" && fnAddComma1(value.toString(),2)!="0") && (isNaN(valueCh1)==false)){
						document.getElementById('TemplateCMonthMrl'+Id+size+'').value=fnAddComma1(Number(value).toFixed(2),2);
					 }else{
						document.getElementById('TemplateCMonthMrl'+Id+size+'').value="";
					 }
				}
			}else{
					var valueCh1=value1.toString();
					   valueCh1=fnAddComma1(valueCh1,2);
					   valueCh1=valueCh1.replace(/\,./g,'');
					 if((fnAddComma1(value1.toString(),2)!="0.00" && fnAddComma1(value1.toString(),2)!="0") && (isNaN(valueCh1)==false)){
						 $('#mrlTempCTemplate'+i+'').find('td > input#TemplateCMonth'+Id+i+'').val(fnAddComma1(value1.toFixed(2),2));
						 $('#mrlTempCTemplate'+i+'').find('td > input#sesTemplateCMonth'+Id+i+'').val(value1);
					 }else{
						 $('#mrlTempCTemplate'+i+'').find('td > input#TemplateCMonth'+Id+i+'').val('');
						 $('#mrlTempCTemplate'+i+'').find('td > input#sesTemplateCMonth'+Id+i+'').val('');
					 }
					   var valueCh1=value.toString();
					   valueCh1=fnAddComma1(valueCh1,2);
					   valueCh1=valueCh1.replace(/\,./g,'');
					 if((fnAddComma1(value.toString(),2)!="0.00" && fnAddComma1(value.toString(),2)!="0") && (isNaN(valueCh1)==false)){
						document.getElementById('TemplateCMonthMrl'+Id+size+'').value=fnAddComma1(Number(value).toFixed(2),2);
					 }else{
						document.getElementById('TemplateCMonthMrl'+Id+size+'').value="";
					 }
				}	
			}
			document.getElementById('sesTemplateCMonthMrl'+Id+size+'').value=value;
			
		/*Related YTD Value*/	
		  var rowSize = size+parseInt(2);
		  for(var i=0;i<size;i++){
		    var tot=0;
				for(var j=0;j<=arrayTempCRowLength;j++){
					if($('#mrlTempCTemplate'+i+'').find('td > input#TemplateCMonth'+j+i+'').length>0){
						  var Inval=$('#mrlTempCTemplate'+i+'').find('td > input#sesTemplateCMonth'+j+i+'').val();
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
			   		 document.getElementById('TemplateCMonthYtd'+i+'').value=fnAddComma1(tot.toFixed(2),2);
			 		 document.getElementById('sesTemplateCMonthYtd'+i+'').value=tot;
				 }else{
				   	 document.getElementById('TemplateCMonthYtd'+i+'').value="";
				 	 document.getElementById('sesTemplateCMonthYtd'+i+'').value="";
			 	 }
		  } 
}

function fnSumOfTempCYTDCalcTotal(Id,size){
	  /* Calculating Row Wise Total YTD*/	 
	  var rowSize = size+parseInt(1);
	  for(var j=0;j<arrayTempCRowLength ;j++){
		  var tot = 0;
		  for(var i=0;i<visionPlanDataACSize;i++){
			 if($('#mrlTempCTemplate'+j+'').find('td > input#TemplateCMonth'+i+j+'').length>0){
				var Inval=$('#mrlTempCTemplate'+j+'').find('td > input#sesTemplateCMonth'+i+j+'').val();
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
	   		 document.getElementById('TemplateCMonthYtd'+j+'').value=fnAddComma1(tot.toFixed(2),2);
	 		 document.getElementById('sesTemplateCMonthYtd'+j+'').value=tot;
		 }else{
		   	 document.getElementById('TemplateCMonthYtd'+j+'').value="";
		 	 document.getElementById('sesTemplateCMonthYtd'+j+'').value="";
	 	 }
	  }
}

function fnSumOfTempCYTD(value,size,Id,Obj,trId,rowDef,arrayTempCRowLength){
	var cnt="0";
	if((value.indexOf("-")>0 || value.indexOf("%")>=0 || value.indexOf(">")>=0 || value.indexOf("<")>=0)){
		document.getElementById('TemplateCMonthYtd'+Id+'').value="";
		$.msgBox({
			title:"<message:message code='error' javaScriptEscape='true' />",
		    content:"Special character is not allowed",
		    type:"error"
		});
		document.getElementById('TemplateCMonthYtd'+Id+'').value=document.getElementById('sesTemplateCMonthYtd'+Id+'').value;
		return false;
	}
	for (var i=0; i<size;i++){
		if (($('#mrlTempCTemplate'+trId+'').find('td > input#TemplateCMonth'+i+Id+'').val()==0) || ($('#mrlTempCTemplate'+trId+'').find('td > input#TemplateCMonth'+i+Id+'').val()===undefined) || ($('#mrlTempCTemplate'+trId+'').find('td > input#TemplateCMonth'+i+Id+'').val()=="") || (!stringHasValue($('#mrlTempCTemplate'+trId+'').find('td > input#TemplateCMonth'+i+Id+'').val()))){
		}else{
			cnt="1";
		}
	}
	if(cnt>="1" && !stringHasValue(value)){
		document.getElementById('TemplateCMonthYtd'+Id+'').value=document.getElementById('sesTemplateCMonthYtd'+Id+'').value;
		return false;
	}
	    value=value.replace(/\,/g,''); 
    	  var sizeExistsVal=size;
		var value1 = (value/sizeExistsVal);
		for (var i=0; i<size;i++){
			if(cnt=="1"){
				var existiongValue=$('#mrlTempCTemplate'+trId+'').find('td > input#sesTemplateCMonth'+i+Id+'').val();
					existiongValue=existiongValue.replace(/\,/g,''); 
				var oldTotal=document.getElementById('sesTemplateCMonthYtd'+Id+'').value;
					oldTotal=oldTotal.replace(/\,/g,''); 
				var newTotal=document.getElementById('TemplateCMonthYtd'+Id+'').value;
					newTotal=newTotal.replace(/\,/g,''); 
			if(stringHasValue(existiongValue) && stringHasValue(oldTotal) && stringHasValue(newTotal)){					
					var calcValue = (existiongValue/oldTotal)*newTotal;
						calcValue=calcValue.toString();
					if (($('#mrlTempCTemplate'+trId+'').find('td > input#TemplateCMonth'+i+Id+'').val()==0) || ($('#mrlTempCTemplate'+trId+'').find('td > input#TemplateCMonth'+i+Id+'').val()===undefined) || ($('#mrlTempCTemplate'+trId+'').find('td > input#TemplateCMonth'+i+Id+'').val()=="") || (!stringHasValue($('#mrlTempCTemplate'+trId+'').find('td > input#TemplateCMonth'+i+Id+'').val()))){
					}else{
						  var valueCh1=calcValue.toString();
						   valueCh1=fnAddComma1(valueCh1,2);
						   valueCh1=valueCh1.replace(/\,./g,'');
						 if((fnAddComma1(calcValue,2)!="0.00" && fnAddComma1(calcValue,2)!="0") && (isNaN(valueCh1)==false)){
							$('#mrlTempCTemplate'+trId+'').find('td > input#TemplateCMonth'+i+Id+'').val(fnAddComma1(Number(calcValue).toFixed(2),2));
							$('#mrlTempCTemplate'+trId+'').find('td > input#sesTemplateCMonth'+i+Id+'').val(calcValue);
						 }else{
							$('#mrlTempCTemplate'+trId+'').find('td > input#TemplateCMonth'+i+Id+'').val('');
							$('#mrlTempCTemplate'+trId+'').find('td > input#sesTemplateCMonth'+i+Id+'').val('');
						 }
					}
					var valueCh1=value.toString();
					   valueCh1=fnAddComma1(valueCh1,2);
					   valueCh1=valueCh1.replace(/\,./g,'');
					   if((fnAddComma1(value.toString(),2)!="0.00" && fnAddComma1(value.toString(),2)!="0") && (isNaN(valueCh1)==false)){
							document.getElementById('TemplateCMonthYtd'+Id+'').value=fnAddComma1(Number(value).toFixed(2),2);
					   }else{
							document.getElementById('TemplateCMonthYtd'+Id+'').value="";
					  }
				}
			}else{
					var valueCh1=value1.toString();
					   valueCh1=fnAddComma1(valueCh1,2);
					   valueCh1=valueCh1.replace(/\,./g,'');
					 if((fnAddComma1(value1.toString(),2)!="0.00" && fnAddComma1(value1.toString(),2)!="0") && (isNaN(valueCh1)==false)){
						$('#mrlTempCTemplate'+trId+'').find('td > input#TemplateCMonth'+i+Id+'').val(fnAddComma1(value1.toFixed(2),2));
						$('#mrlTempCTemplate'+trId+'').find('td > input#sesTemplateCMonth'+i+Id+'').val(value1);
					 }else{
						$('#mrlTempCTemplate'+trId+'').find('td > input#TemplateCMonth'+i+Id+'').val('');
						$('#mrlTempCTemplate'+trId+'').find('td > input#sesTemplateCMonth'+i+Id+'').val('');
					 }
					   var valueCh1=value.toString();
					   valueCh1=fnAddComma1(valueCh1,2);
					   valueCh1=valueCh1.replace(/\,./g,'');
					 if((fnAddComma1(value.toString(),2)!="0.00" && fnAddComma1(value.toString(),2)!="0") && (isNaN(valueCh1)==false)){
						document.getElementById('TemplateCMonthYtd'+Id+'').value=fnAddComma1(Number(value).toFixed(2),2);
					 }else{
						document.getElementById('TemplateCMonthYtd'+Id+'').value="";
					 }
				}	
			}
			document.getElementById('sesTemplateCMonthYtd'+Id+'').value=value;
}

function fnSumOfTempCYTDCal(strTab,value,size,Id,Obj,trId,rowDef,arrayTempCRowLength,operation){
	 var cnt="0";
	if((value.indexOf("-")>0 || value.indexOf("%")>=0 || value.indexOf(">")>=0 || value.indexOf("<")>=0)){
		document.getElementById('TemplateCMonthYtd'+Id+'').value="";
		$.msgBox({
			title:"<message:message code='error' javaScriptEscape='true' />",
		    content:"Special character is not allowed",
		    type:"error"
		});
		document.getElementById('TemplateCMonthYtd'+Id+'').value=document.getElementById('sesTemplateCMonthYtd'+Id+'').value;
		return false;
	}
	
	for (var i=0; i<arrayTempCRowLength;i++){
		if ((document.getElementById('TemplateCMonthYtd'+i+'').value==0) || (document.getElementById('TemplateCMonthYtd'+i+'').value===undefined) || (document.getElementById('TemplateCMonthYtd'+i+'').value=="") || (!stringHasValue(document.getElementById('TemplateCMonthYtd'+i+'').value))){
		}else{
			cnt="1";
		}
	}
	if(cnt>="1" && !stringHasValue(value)){
		document.getElementById('TemplateCMonthYtd'+Id+'').value=document.getElementById('sesTemplateCMonthYtd'+Id+'').value;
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
		var exactVal=arrayTempCRowLength-sizeExistsVal;
		var value1 = (value/exactVal);
		
		for (var i=0; i<arrayTempCRowLength ;i++){
			if(cnt=="1"){
				var existiongValue=document.getElementById('sesTemplateCMonthYtd'+i+'').value;
					existiongValue=existiongValue.replace(/\,/g,''); 
				var oldTotal=document.getElementById('sesTemplateCMonthYtd'+Id+'').value;
					oldTotal=oldTotal.replace(/\,/g,''); 
				var newTotal=document.getElementById('TemplateCMonthYtd'+Id+'').value;
					newTotal=newTotal.replace(/\,/g,''); 
				if(stringHasValue(existiongValue) && stringHasValue(oldTotal) && stringHasValue(newTotal)){					
					var calcValue = (existiongValue/oldTotal)*newTotal;
						calcValue=calcValue.toString();
					if ((document.getElementById('TemplateCMonthYtd'+i+'').value==0) || (document.getElementById('TemplateCMonthYtd'+i+'').value===undefined) || (document.getElementById('TemplateCMonthYtd'+i+'').value=="") || (!stringHasValue(document.getElementById('TemplateCMonthYtd'+i+'').value))){
					}else{
						  var valueCh1=calcValue.toString();
						   valueCh1=fnAddComma1(valueCh1,2);
						   valueCh1=valueCh1.replace(/\,./g,'');
						 if((fnAddComma1(calcValue,2)!="0.00" && fnAddComma1(calcValue,2)!="0") && (isNaN(valueCh1)==false)){
							document.getElementById('TemplateCMonthYtd'+i+'').value=fnAddComma1(Number(calcValue).toFixed(2),2);
							fnSumOfTempCYTD(fnAddComma1(Number(calcValue).toFixed(2),2),size,i,Obj,i,'YTD',arrayTempCRowLength);
							document.getElementById('sesTemplateCMonthYtd'+i+'').value=calcValue;
							document.getElementById('TemplateCMonthYtd'+i+'').value=fnAddComma1(Number(calcValue).toFixed(2),2);
						 }else{
							document.getElementById('TemplateCMonthYtd'+i+'').value="";
							document.getElementById('sesTemplateCMonthYtd'+i+'').value="";
						 }
					}
					var valueCh1=value.toString();
					   valueCh1=fnAddComma1(valueCh1,2);
					   valueCh1=valueCh1.replace(/\,./g,'');
					   if((fnAddComma1(value.toString(),2)!="0.00" && fnAddComma1(value.toString(),2)!="0") && (isNaN(valueCh1)==false)){
						document.getElementById('TemplateCMonthYtd'+Id+'').value=fnAddComma1(Number(value).toFixed(2),2);
					 }else{
						document.getElementById('TemplateCMonthYtd'+Id+'').value="";
					 }
				}
			}else{
					var value1=value/exactVal;
					var valueCh1=value1.toString();
					   valueCh1=fnAddComma1(valueCh1,2);
					   valueCh1=valueCh1.replace(/\,./g,'');
					 if((fnAddComma1(value1.toString(),2)!="0.00" && fnAddComma1(value1.toString(),2)!="0") && (isNaN(valueCh1)==false)){
						document.getElementById('TemplateCMonthYtd'+i+'').value=fnAddComma1(value1.toFixed(2),2);
						fnSumOfTempCYTD(fnAddComma1(value1.toFixed(2),2),size,i,Obj,i,'YTD',arrayTempCRowLength);
						document.getElementById('sesTemplateCMonthYtd'+i+'').value=value1;
					 }else{
						document.getElementById('TemplateCMonthYtd'+i+'').value="";
						document.getElementById('sesTemplateCMonthYtd'+i+'').value="";
					 }
					   var valueCh1=value.toString();
					   valueCh1=fnAddComma1(valueCh1,2);
					   valueCh1=valueCh1.replace(/\,./g,'');
					 if((fnAddComma1(value.toString(),2)!="0.00" && fnAddComma1(value.toString(),2)!="0") && (isNaN(valueCh1)==false)){
						document.getElementById('TemplateCMonthYtd'+Id+'').value=fnAddComma1(Number(value).toFixed(2),2);
					 }else{
						document.getElementById('TemplateCMonthYtd'+Id+'').value="";
					 }
				}	
			}
			document.getElementById('sesTemplateCMonthYtd'+Id+'').value=value;
}

function addTempCMrlColums(mrlSize,strTab,def){

	 /*Calculating Calc Type Using calc formala*/
		 for(var L=0;L<arrayMonthLength;L++){
			var tot=0;
			 for(var i=0;i<=arrayTempCRowLength;i++){
			     var productRowId=$("#mrlTempCTemplate"+i+"").attr('data-rownum');
			     var datacalctype=$("#mrlTempCTemplate"+i+" > td").attr('data-calctype');
			   	 var datacalcformula=$("#mrlTempCTemplate"+i+" > td").attr('data-calcformala');
	   	     	 if(datacalctype=="C" && stringHasValue(datacalcformula)){
	 					var arry = datacalcformula.split(",");
			 	   	var tot=0;
			 		var col=0;
	  					 for(var k=0;k<arry.length;k++){
					 	 var v=arry[k].trim();
					 	 	 col=v-1;
							 var Inval=$('#mrlTempCTemplate'+col+'').find('td > input#sesTemplateCMonth'+L+col+'').val();
							 if(stringHasValue(Inval) && Inval!="0"){
					  			 Inval=Inval.replace(/\,/g,''); 
					  			 Inval =parseFloat(Inval);
							  		if(Inval!="" && Inval!="undefined" && !isNaN(Inval)){
							  			 tot += Inval;
							  			 
							  		} 
						     }
	  				    }
	   					if(tot!="0"){
	   						$('#mrlTempCTemplate'+i+'').find('td > input#TemplateCMonth'+L+productRowId+'').val(fnAddComma1(tot.toFixed(2),2));
	   						$('#mrlTempCTemplate'+i+'').find('td > input#sesTemplateCMonth'+L+productRowId+'').val(tot);
				   		}else{
				   			$('#mrlTempCTemplate'+i+'').find('td > input#TemplateCMonth'+L+productRowId+'').val('');
				   			$('#mrlTempCTemplate'+i+'').find('td > input#sesTemplateCMonth'+L+productRowId+'').val('');
		   			 	 }  
		  		 }
	  		 }
		  }
	    
	     for(var i=0;i<visionPlanDataACSize;i++){
			 for(var L=0;L<arrayTempCRowLength;L++){
				 if($('#mrlTempCTemplate'+L+'').find('td > input#TemplateCMonth'+i+L+'').length>0){
					 var val=$('#mrlTempCTemplate'+L+'').find('td > input#TemplateCMonth'+i+L+'').val();
					if(stringHasValue(val)){
						val=replaceingComma(val);
						$('#mrlTempCTemplate'+L+'').find('td > input#TemplateCMonth'+i+L+'').val(fnAddComma1(val,2));
					}
				 }
			 }
			  if(document.getElementById('TemplateCMonthYtd'+i+'')){
				 var val=document.getElementById('TemplateCMonthYtd'+i+'').value;
				 val=replaceingComma(val);
		   	 	document.getElementById('TemplateCMonthYtd'+i+'').value=fnAddComma1(val,2);
		   	 	document.getElementById('sesTemplateCMonthYtd'+i+'').value=val;
			 } 
	    }

	    for(var i=0;i<visionPlanDataACSize;i++){
	      var tot=0;
	  		for(var j=0;j<=arrayTempCRowLength ;j++){
				 if($('#mrlTempCTemplate'+j+'').find('td > input#TemplateCMonth'+i+j+'').length>0){
	  				if($('#mrlTempCTemplate'+j+'').find('td > input#TemplateCMonth'+i+j+'').attr('data-calctype')=="L"){
	  				  var Inval=$('#mrlTempCTemplate'+j+'').find('td > input#sesTemplateCMonth'+i+j+'').val();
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
	  	   		 document.getElementById('TemplateCMonthMrl'+i+arrayTempCRowLength+'').value=fnAddComma1(tot,2);;
	  	 		 document.getElementById('sesTemplateCMonthMrl'+i+arrayTempCRowLength+'').value=tot;
	  		 }else{
	  		   	 document.getElementById('TemplateCMonthMrl'+i+arrayTempCRowLength+'').value="";
	  		 	 document.getElementById('sesTemplateCMonthMrl'+i+arrayTempCRowLength+'').value="";
	  	 	 } 
	    }
		 fnSumOfTempCYTDTotal(0,arrayTempCRowLength);

	   	var tot=0;
			 for(var L=0;L<arrayTempCRowLength;L++){
				 var datacalctype=$("#TemplateCMonthYtd"+L+"").attr('data-calctype');
			   	 var datacalcformula=$("#TemplateCMonthYtd"+L+"").attr('data-calcformala');
		   		 	if(datacalctype=="C" && stringHasValue(datacalcformula)){
		   				var arry = datacalcformula.split(",");
  					 for(var k=0;k<arry.length;k++){
					 	 var v=arry[k].trim();
					 	 var col=v-1;
						 var Inval=document.getElementById('sesTemplateCMonthYtd'+col+'').value;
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
  		  				     document.getElementById('TemplateCMonthYtd'+L+'').value=fnAddComma1(tot);
  		  				     document.getElementById('sesTemplateCMonthYtd'+L+'').value=tot;
  		  				     
  		  				 }else{
  		  			 	 	 var calcId=i-1;
  		  				   	 document.getElementById('TemplateCMonthYtd'+L+'').value="";
  		  				 	 document.getElementById('sesTemplateCMonthYtd'+L+'').value="";
  		  			 	 }
		  		 }
 	  }
}
/*******************************************************************************************************************************************/
</script>