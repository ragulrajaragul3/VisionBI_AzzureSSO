\function isValidNumber(inValue){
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
		if($('#mrlTemplate'+currentTabId+trId+'').find('td > input#'+columnName+currentTabId+Id+trId+'').length>0){
			$('#mrlTemplate'+currentTabId+trId+'').find('td > input#'+columnName+currentTabId+Id+trId+'').val('');
		}
		if(columnName=="MonthYtd"){
			document.getElementById('ses'+columnName+currentTabId+Id+'').value="";
			$.msgBox({
				title:"Error",
			    content:"Please enter a valid number",
			    type:"error",
			    afterClose: function() { document.getElementById(''+columnName+currentTabId+Id+'').focus(); }
			});
		}else if(columnName!="MonthMrl"){
			document.getElementById('ses'+columnName+currentTabId+Id+trId+'').value="";
			$.msgBox({
				title:"Error",
			    content:"Please enter a valid number",
			    type:"error",
			    afterClose: function() { $('#mrlTemplate'+currentTabId+trId+'').find('td > input#'+columnName+currentTabId+Id+trId+'').focus(); }
			});
		}
		return false;
	}
	if(stringHasValue(value) && idx<0){
		if($('#mrlTemplate'+currentTabId+trId+'').find('td > input#'+columnName+currentTabId+Id+trId+'').length>0){
			$('#mrlTemplate'+currentTabId+trId+'').find('td > input#'+columnName+currentTabId+Id+trId+'').val('');
		}
		if(columnName=="MonthYtd"){
			document.getElementById('ses'+columnName+currentTabId+Id+'').value="";
			$.msgBox({
				title:"Error",
			    content:"Please enter a valid number",
			    type:"error",
			    afterClose: function() { document.getElementById(''+columnName+currentTabId+Id+'').focus(); }
			});
		}else if(columnName!="MonthMrl"){
			document.getElementById('ses'+columnName+currentTabId+Id+trId+'').value="";
			$.msgBox({
				title:"Error",
			    content:"Please enter a valid number",
			    type:"error",
			    afterClose: function() { $('#mrlTemplate'+currentTabId+trId+'').find('td > input#'+columnName+currentTabId+Id+trId+'').focus(); }
			});
		}
		return false;
	}
	if(value.indexOf("<>")>0 || value.indexOf("<.")>0 || value.indexOf("><")>0){
		if($('#mrlTemplate'+currentTabId+trId+'').find('td > input#'+columnName+currentTabId+Id+trId+'').length>0){
			$('#mrlTemplate'+currentTabId+trId+'').find('td > input#'+columnName+currentTabId+Id+trId+'').val('');
		}
		if(columnName=="MonthYtd"){
			document.getElementById('ses'+columnName+currentTabId+Id+'').value="";
			$.msgBox({
				title:"Error",
			    content:"Please enter a valid number",
			    type:"error",
			    afterClose: function() { document.getElementById(''+columnName+currentTabId+Id+'').focus(); }
			});
		}else if(columnName!="MonthMrl"){
			document.getElementById('ses'+columnName+currentTabId+Id+trId+'').value="";
			$.msgBox({
				title:"Error",
			    content:"Please enter a valid number",
			    type:"error",
			    afterClose: function() { $('#mrlTemplate'+currentTabId+trId+'').find('td > input#'+columnName+currentTabId+Id+trId+'').focus(); }
			});
		}
		return false;
	}
	if(value.indexOf("-")>0){
		if($('#mrlTemplate'+currentTabId+trId+'').find('td > input#'+columnName+currentTabId+Id+trId+'').length>0){
			$('#mrlTemplate'+currentTabId+trId+'').find('td > input#'+columnName+currentTabId+Id+trId+'').val('');
		}
		if(columnName=="MonthYtd"){
			document.getElementById('ses'+columnName+currentTabId+Id+'').value="";
			$.msgBox({
				title:"Error",
			    content:"Please enter a valid number",
			    type:"error",
			    afterClose: function() { document.getElementById(''+columnName+currentTabId+Id+'').focus(); }
			});
		}else if(columnName!="MonthMrl"){
			document.getElementById('ses'+columnName+currentTabId+Id+trId+'').value="";
			$.msgBox({
				title:"Error",
			    content:"Please enter a valid number",
			    type:"error",
			    afterClose: function() { $('#mrlTemplate'+currentTabId+trId+'').find('td > input#'+columnName+currentTabId+Id+trId+'').focus(); }
			});
		}
		return false;
	}
	if(value.indexOf("--")>=0){
		if($('#mrlTemplate'+currentTabId+trId+'').find('td > input#'+columnName+currentTabId+Id+trId+'').length>0){
			$('#mrlTemplate'+currentTabId+trId+'').find('td > input#'+columnName+currentTabId+Id+trId+'').val('');
		}
		if(columnName=="MonthYtd"){
			document.getElementById('ses'+columnName+currentTabId+Id+'').value="";
			$.msgBox({
				title:"Error",
			    content:"Repeated (-) is not allowed",
			    type:"error",
			    afterClose: function() { document.getElementById(''+columnName+currentTabId+Id+'').focus(); }
			});
		}else if(columnName!="MonthMrl"){
			document.getElementById('ses'+columnName+currentTabId+Id+trId+'').value="";
			$.msgBox({
				title:"Error",
			    content:"Repeated (-) is not allowed",
			    type:"error",
			    afterClose: function() { $('#mrlTemplate'+currentTabId+trId+'').find('td > input#'+columnName+currentTabId+Id+trId+'').focus(); }
			});
		}
		return false;
	}
	if(value.indexOf("%%")>=0){
		if($('#mrlTemplate'+currentTabId+trId+'').find('td > input#'+columnName+currentTabId+Id+trId+'').length>0){
			$('#mrlTemplate'+currentTabId+trId+'').find('td > input#'+columnName+currentTabId+Id+trId+'').val('');
		}
		if(columnName=="MonthYtd"){
			document.getElementById('ses'+columnName+currentTabId+Id+'').value="";
			$.msgBox({
				title:"Error",
			    content:"Repeated (%) is not allowed",
			    type:"error",
			    afterClose: function() { document.getElementById(''+columnName+currentTabId+Id+'').focus(); }
			});
		}else if(columnName!="MonthMrl"){
			document.getElementById('ses'+columnName+currentTabId+Id+trId+'').value="";
			$.msgBox({
				title:"Error",
			    content:"Repeated (%) is not allowed",
			    type:"error",
			    afterClose: function() { $('#mrlTemplate'+currentTabId+trId+'').find('td > input#'+columnName+currentTabId+Id+trId+'').focus(); }
			});
		}
		return false;
	}
	if(value.indexOf(">>")>=0){
		if($('#mrlTemplate'+currentTabId+trId+'').find('td > input#'+columnName+currentTabId+Id+trId+'').length>0){
			$('#mrlTemplate'+currentTabId+trId+'').find('td > input#'+columnName+currentTabId+Id+trId+'').val('');
		}
		if(columnName=="MonthYtd"){
			document.getElementById('ses'+columnName+currentTabId+Id+'').value="";
			$.msgBox({
				title:"Error",
			    content:"Repeated (>) is not allowed",
			    type:"error",
			    afterClose: function() { document.getElementById(''+columnName+currentTabId+Id+'').focus(); }
			});
		}else if(columnName!="MonthMrl"){
			document.getElementById('ses'+columnName+currentTabId+Id+trId+'').value="";
			$.msgBox({
				title:"Error",
			    content:"Repeated (>) is not allowed",
			    type:"error",
			    afterClose: function() { $('#mrlTemplate'+currentTabId+trId+'').find('td > input#'+columnName+currentTabId+Id+trId+'').focus(); }
			});
		}
		return false;
	}
	if(value.indexOf("<<")>=0){
		if($('#mrlTemplate'+currentTabId+trId+'').find('td > input#'+columnName+currentTabId+Id+trId+'').length>0){
			$('#mrlTemplate'+currentTabId+trId+'').find('td > input#'+columnName+currentTabId+Id+trId+'').val('');
		}
		if(columnName=="MonthYtd"){
			document.getElementById('ses'+columnName+currentTabId+Id+'').value="";
			$.msgBox({
				title:"Error",
			    content:"Repeated (<) is not allowed",
			    type:"error",
			    afterClose: function() { document.getElementById(''+columnName+currentTabId+Id+'').focus(); }
			});
		}else if(columnName!="MonthMrl"){
			document.getElementById('ses'+columnName+currentTabId+Id+trId+'').value="";
			$.msgBox({
				title:"Error",
			    content:"Repeated (<) is not allowed",
			    type:"error",
			    afterClose: function() { $('#mrlTemplate'+currentTabId+trId+'').find('td > input#'+columnName+currentTabId+Id+trId+'').focus(); }
			});
		}
		return false;
	}
	if(value.indexOf("..")>=0){
		if($('#mrlTemplate'+currentTabId+trId+'').find('td > input#'+columnName+currentTabId+Id+trId+'').length>0){
			$('#mrlTemplate'+currentTabId+trId+'').find('td > input#'+columnName+currentTabId+Id+trId+'').val('');
		}
		if(columnName=="MonthYtd"){
			document.getElementById('ses'+columnName+currentTabId+Id+'').value="";
			$.msgBox({
				title:"Error",
			    content:"Repeated (.) is not allowed",
			    type:"error",
			    afterClose: function() { document.getElementById(''+columnName+currentTabId+Id+'').focus(); }
			});
		}else if(columnName!="MonthMrl"){
			document.getElementById('ses'+columnName+currentTabId+Id+trId+'').value="";
			$.msgBox({
				title:"Error",
			    content:"Repeated (.) is not allowed",
			    type:"error",
			    afterClose: function() { $('#mrlTemplate'+currentTabId+trId+'').find('td > input#'+columnName+currentTabId+Id+trId+'').focus(); }
			});
		}
		return false;
	}
	return true;
}

function fnValidateTempBYTD(columnName,value,Id){
	
	var pattern = /[0-9]/;
	var idx = value.search(pattern);

	if(stringHasValue(value) && value.indexOf('%')>=0 
			&& (value.indexOf('<')<=0 && value.indexOf('>')<=0)){
		 $('#mrlTemplate'+currentTabId+trId+'').find('td > input#'+columnName+currentTabId+Id+'').value="";
		if  (columnName!="MonthYtd"){
			document.getElementById('ses'+columnName+currentTabId+Id+'').value="";
		}
		$.msgBox({
			title:"Error",
		    content:"Please enter a valid number",
		    type:"error",
		    afterClose: function() {  $('#mrlTemplate'+currentTabId+trId+'').find('td > input#'+columnName+currentTabId+Id+'').focus(); }
		});
	}
	
	if(stringHasValue(value) && idx<0){
		 $('#mrlTemplate'+currentTabId+trId+'').find('td > input#'+columnName+currentTabId+Id+'').value="";
		if  (columnName!="MonthYtd"){
			document.getElementById('ses'+columnName+currentTabId+Id+'').value="";
		}
		$.msgBox({
			title:"Error",
		    content:"Please enter a valid number",
		    type:"error",
		    afterClose: function() {  $('#mrlTemplate'+currentTabId+trId+'').find('td > input#'+columnName+currentTabId+Id+'').focus(); }
		});
		return false;
	}
	if(value.indexOf("<>")>0 || value.indexOf("<.")>0 || value.indexOf("><")>0){
		 $('#mrlTemplate'+currentTabId+trId+'').find('td > input#'+columnName+currentTabId+Id+'').value="";
		if(columnName!="MonthYtd"){
			document.getElementById('ses'+columnName+currentTabId+Id+'').value="";
		}
		$.msgBox({
			title:"Error",
		    content:"Please enter a valid number",
		    type:"error",
		    afterClose: function() {  $('#mrlTemplate'+currentTabId+trId+'').find('td > input#'+columnName+currentTabId+Id+'').focus(); }
		});
		return false;
	}
	if(value.indexOf("-")>0){
		 $('#mrlTemplate'+currentTabId+trId+'').find('td > input#'+columnName+currentTabId+Id+'').value="";
		if(columnName!="MonthYtd"){
			document.getElementById('ses'+columnName+currentTabId+Id+'').value="";
		}
		$.msgBox({
			title:"Error",
		    content:"Please enter a valid number",
		    type:"error",
		    afterClose: function() {  $('#mrlTemplate'+currentTabId+trId+'').find('td > input#'+columnName+currentTabId+Id+'').focus(); }
		});
		return false;
	}
	if(value.indexOf("--")>=0){
		 $('#mrlTemplate'+currentTabId+trId+'').find('td > input#'+columnName+currentTabId+Id+'').value="";
		if(columnName!="MonthYtd"){
			document.getElementById('ses'+columnName+currentTabId+Id+'').value="";
		}
		$.msgBox({
			title:"Error",
		    content:"Repeated (-) is not allowed",
		    type:"error",
		    afterClose: function() {  $('#mrlTemplate'+currentTabId+trId+'').find('td > input#'+columnName+currentTabId+Id+'').focus(); }
		});
		return false;
	}
	if(value.indexOf("%%")>=0){
		 $('#mrlTemplate'+currentTabId+trId+'').find('td > input#'+columnName+currentTabId+Id+'').value="";
		if(columnName!="MonthYtd"){
			document.getElementById('ses'+columnName+currentTabId+Id+'').value="";
		}
		$.msgBox({
			title:"Error",
		    content:"Repeated (%) is not allowed",
		    type:"error",
		    afterClose: function() {  $('#mrlTemplate'+currentTabId+trId+'').find('td > input#'+columnName+currentTabId+Id+'').focus(); }
		});
		return false;
	}
	if(value.indexOf(">>")>=0){
		 $('#mrlTemplate'+currentTabId+trId+'').find('td > input#'+columnName+currentTabId+Id+'').value="";
		if(columnName!="MonthYtd"){
			document.getElementById('ses'+columnName+currentTabId+Id+'').value="";
		}
		$.msgBox({
			title:"Error",
		    content:"Repeated (>) is not allowed",
		    type:"error",
		    afterClose: function() { $('#mrlTemplate'+currentTabId+trId+'').find('td > input#'+columnName+currentTabId+Id+'').focus(); }
		});
		return false;
	}
	if(value.indexOf("<<")>=0){
		 $('#mrlTemplate'+currentTabId+trId+'').find('td > input#'+columnName+currentTabId+Id+'').value="";
		if(columnName!="MonthMrl"){
			document.getElementById('ses'+columnName+currentTabId+Id+'').value="";
		}
		$.msgBox({
			title:"Error",
		    content:"Repeated (<) is not allowed",
		    type:"error",
		    afterClose: function() {  $('#mrlTemplate'+currentTabId+trId+'').find('td > input#'+columnName+currentTabId+Id+'').focus(); }
		});
		return false;
	}
	if(value.indexOf("..")>=0){
		 $('#mrlTemplate'+currentTabId+trId+'').find('td > input#'+columnName+currentTabId+Id+'').value="";
		if(columnName!="MonthYtd"){
			document.getElementById('ses'+columnName+currentTabId+Id+'').value="";
		}
		$.msgBox({
			title:"Error",
		    content:"Repeated (.) is not allowed",
		    type:"error",
		    afterClose: function() {  $('#mrlTemplate'+currentTabId+trId+'').find('td > input#'+columnName+currentTabId+Id+'').focus(); }
		});
		return false;
	}
	if(value.indexOf('%')>=0 
			&& (value.indexOf('<')<=0 && value.indexOf('>')<=0)){
		 $('#mrlTemplate'+currentTabId+trId+'').find('td > input#'+columnName+currentTabId+Id+'').value="";
		if(columnName!="MonthYtd"){
			document.getElementById('ses'+columnName+currentTabId+Id+'').value="";
		}
		$.msgBox({
			title:"Error",
		    content:"Repeated (.) is not allowed",
		    type:"error",
		    afterClose: function() {  $('#mrlTemplate'+currentTabId+trId+'').find('td > input#'+columnName+currentTabId+Id+'').focus(); }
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
		    title:"Error",
		    content:"Please enter value",
		    type:"error",
		    afterClose: function() {document.getElementById(id).focus();}
		});
			var sesM=document.getElementById('ses'+id+'').value;
			if(isNaN(sesM)==false && parseFloat(fnAddComma1(Number(sesM).toFixed(2),2))==0){
				document.getElementById(id).value="";
			}else{
				document.getElementById(id).value=fnAddComma1(Number(sesM).toFixed(2),2);
			}
			return false;
 	}else if(!stringHasValue(text)){return true;}
 	if(!useNegative && text.indexOf('-')>=0){
 	   $.msgBox({
		    title:"Error",
		    content:"Only positive values are allowed",
		    type:"error",
		    afterClose: function() {document.getElementById(id).focus();}
		});
	 	    var sesM=document.getElementById('ses'+id+'').value;
			if(isNaN(sesM)==false && parseFloat(fnAddComma1(Number(sesM).toFixed(2),2))==0){
				document.getElementById(id).value="";
			}else{
				document.getElementById(id).value=fnAddComma1(Number(sesM).toFixed(2),2);
			}
			return false;
 	}else if(text.indexOf('-')>=0 && text.lastIndexOf('-',text.indexOf('-'))>text.indexOf('-')){
		$.msgBox({
		    title:"Error",
		    content:"Please enter a valid number.",
		    type:"error",
		    afterClose: function() {document.getElementById(id).focus();}
		});
 			var sesM=document.getElementById('ses'+id+'').value;
			if(isNaN(sesM)==false && parseFloat(fnAddComma1(Number(sesM).toFixed(2),2))==0){
				document.getElementById(id).value="";
			}else{
				document.getElementById(id).value=fnAddComma1(Number(sesM).toFixed(2),2);
			}
			return false;
 	}
 	if(text.indexOf('.')>=0 && text.lastIndexOf('.',text.indexOf('.'))>text.indexOf('.')){
		$.msgBox({
		    title:"Error",
		    content:"Please enter a valid number.",
		    type:"error",
		    afterClose: function() {document.getElementById(id).focus();}
		});
			var sesM=document.getElementById('ses'+id+'').value;
			if(isNaN(sesM)==false && parseFloat(fnAddComma1(Number(sesM).toFixed(2),2))==0){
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
    	 var sesM=document.getElementById('ses'+id+'').value;
	 	if(isNaN(sesM)==false && parseFloat(fnAddComma1(Number(sesM).toFixed(2),2))==0){
			document.getElementById(id).value="";
		}else{
			document.getElementById(id).value=fnAddComma1(Number(sesM).toFixed(2),2);
		}
   		if(stringHasValue(range)){
   			$.msgBox({
			    title:"Error",
			    content:"Please enter valid number, should be between "+range,
			    type:"error",
			    afterClose: function() {document.getElementById(id).focus();}
			});
	    	var sesM=document.getElementById('ses'+id+'').value;
		 	if(isNaN(sesM)==false && parseFloat(fnAddComma1(Number(sesM).toFixed(2),2))==0){
				document.getElementById(id).value="";
			}else{
				document.getElementById(id).value=fnAddComma1(Number(sesM).toFixed(2),2);
			}
		}else{
			$.msgBox({
			    title:"Error",
			    content:"Please enter valid number, should be between 0-99,999,999,999.99",
			    type:"error",
			    afterClose: function() {document.getElementById(id).focus();}
			});
			var sesM=document.getElementById('ses'+id+'').value;
		 	if(isNaN(sesM)==false && parseFloat(fnAddComma1(Number(sesM).toFixed(2),2))==0){
				document.getElementById(id).value="";
			}else{
				document.getElementById(id).value=fnAddComma1(Number(sesM).toFixed(2),2);
			}
		}
		return false;
    }
}

function fnCommon(strTab,value,size,Id,Obj,trId,rowDef,numberOfRows){
	fnSumOfAllCalcFormala(strTab,value,size,Id,Obj,trId,rowDef,numberOfRows);
	fnSumOfAllMRLTotal(value,size,Id,Obj,trId,rowDef,numberOfRows);
	fnSumOfYTDTotal(trId,size);
}
var currentTabId;
var numberOfRows;

function Template2(TabId,columnName,strTab,size,Id,Obj,trId,rowDef,rows){
	currentTabId=TabId;
	numberOfRows=rows;
	var value=Obj.value;
	
	if(rowDef=="MRL"){
		var sesM=document.getElementById('sesMonthMrl'+currentTabId+Id+trId+'').value;
		var value=replaceingComma(document.getElementById('MonthMrl'+currentTabId+Id+trId+'').value);
		if((value.indexOf("-")>0 || value.indexOf("%")>=0 || value.indexOf(">")>=0 || value.indexOf("<")>=0)){
			document.getElementById('MonthMrl'+currentTabId+Id+trId+'').value="";
			$.msgBox({
				title:"Error",
			    content:"Special character is not allowed",
			    type:"error"
			});
			if(Number(sesM)!=0){
				document.getElementById('MonthMrl'+currentTabId+Id+trId+'').value=fnAddComma1(Number(sesM).toFixed(2),2);
			}
			return false;
	   }
	}
	if(rowDef=="YTDCal"){
		var sesM=document.getElementById('sesMonthYtd'+currentTabId+Id+'').value;
		var value=replaceingComma(document.getElementById('MonthYtd'+currentTabId+Id+'').value);
		if((value.indexOf("-")>0 || value.indexOf("%")>=0 || value.indexOf(">")>=0 || value.indexOf("<")>=0)){
			document.getElementById('MonthYtd'+currentTabId+Id+'').value="";
			$.msgBox({
				title:"Error",
			    content:"Special character is not allowed",
			    type:"error"
			});
			if(Number(sesM)!=0){
				document.getElementById('MonthYtd'+currentTabId+Id+'').value=fnAddComma1(Number(sesM).toFixed(2),2);
			}
			return false;
	   }
	}
	 if(!fnValidateTempB(columnName,value,Id,trId)){
		$('#mrlTemplate'+currentTabId+trId+'').find('td > input#Month'+currentTabId+Id+trId+'').val('');
		$('#mrlTemplate'+currentTabId+trId+'').find('td > input#sesMonth'+currentTabId+Id+trId+'').val('');
		fnCommon(strTab,value,size,Id,Obj,trId,rowDef,numberOfRows);
		return false;
	}
	if(!validateDecimalInValue1(value,16,2,true,'0.00 - 9,999,999,999,999,999.99',false,Obj)){
		$('#mrlTemplate'+currentTabId+trId+'').find('td > input#Month'+currentTabId+Id+trId+'').val('');
		$('#mrlTemplate'+currentTabId+trId+'').find('td > input#sesMonth'+currentTabId+Id+trId+'').val('');
		fnCommon(strTab,value,size,Id,Obj,trId,rowDef,numberOfRows);
		return false;
	}
	if(value.indexOf('>')>=0 && value.indexOf('%')>=0 && value.indexOf('-')>=0 && rowDef!="MRL" && rowDef!="YTD" && rowDef!="YTDCal"){
		value = value.replace(">","");
		value = value.replace("%","");
		value = value.replace("-","");
		cellValueAscByPercent(value,size,Id,Obj,trId,rowDef,numberOfRows,"-");
		fnCommon(strTab,value,size,Id,Obj,trId,rowDef,numberOfRows);
		return false;
	}else if(value.indexOf('>')>=0 && value.indexOf('%')>=0 && rowDef!="MRL" && rowDef!="YTD" && rowDef!="YTDCal"){
		value = value.replace(">","");
		value = value.replace("%","");
		cellValueAscByPercent(value,size,Id,Obj,trId,rowDef,numberOfRows,"+");
		fnCommon(strTab,value,size,Id,Obj,trId,rowDef,numberOfRows);
		return false;
	}else if(value.indexOf('<')>=0 && value.indexOf('%')>=0 && value.indexOf('-')>=0 && rowDef!="MRL" && rowDef!="YTD" && rowDef!="YTDCal"){
		value = value.replace("<","");
		value = value.replace("%","");
		value = value.replace("-","");
		cellValueDescByPercent(value,size,Id,Obj,trId,rowDef,numberOfRows,"-");
		fnCommon(strTab,value,size,Id,Obj,trId,rowDef,numberOfRows);
		return false;
	}else if(value.indexOf('<')>=0 && value.indexOf('%')>=0 && rowDef!="MRL" && rowDef!="YTD" && rowDef!="YTDCal"){
		value = value.replace("<","");
		value = value.replace("%","");
		cellValueDescByPercent(value,size,Id,Obj,trId,rowDef,numberOfRows,"+");
		fnCommon(strTab,value,size,Id,Obj,trId,rowDef,numberOfRows);
		return false;
	}else if(value.indexOf('>')>=0 && rowDef!="MRL" && rowDef!="YTD" && rowDef!="YTDCal"){
		value = value.replace(">","");
		copyCellValueAsc(value,size,Id,Obj,trId,rowDef,numberOfRows);
		fnCommon(strTab,value,size,Id,Obj,trId,rowDef,numberOfRows);
		return false;
	}else if(value.indexOf('<')>=0 && rowDef!="MRL" && rowDef!="YTD" && rowDef!="YTDCal"){
		value = value.replace("<","");
		copyCellValueDesc(value,size,Id,Obj,trId,rowDef,numberOfRows);
		fnCommon(strTab,value,size,Id,Obj,trId,rowDef,numberOfRows);
		return false;
	}else if(value=='' && rowDef!="MRL" && rowDef!="YTD" && rowDef!="YTDCal"){
		$('#mrlTemplate'+currentTabId+trId+'').find('td > input#Month'+currentTabId+Id+trId+'').val('');
		$('#mrlTemplate'+currentTabId+trId+'').find('td > input#sesMonth'+currentTabId+Id+trId+'').val('');
		fnCommon(strTab,value,size,Id,Obj,trId,rowDef,numberOfRows);
		return false;
	}else if(stringHasValue(value) && rowDef!="MRL" && rowDef!="YTD" && rowDef!="YTDCal"){
		var sesM=document.getElementById('sesMonth'+currentTabId+Id+trId+'').value;
		var valuesesM=sesM.toString();
    		valuesesM=replaceingComma(valuesesM);
		var checkVal=fnAddComma1(valuesesM,2);
		if(checkVal==value){
			return false;
		}
		if(value===undefined || value==''){
			var sesM=$('#mrlTemplate'+currentTabId+trId+'').find('td > input#sesMonth'+currentTabId+Id+trId+'').val();
			if(stringHasValue(sesM)){
				if(sesM=="0.00"){
					$('#mrlTemplate'+currentTabId+trId+'').find('td > input#Month'+currentTabId+Id+trId+'').val('');
				}else{
					$('#mrlTemplate'+currentTabId+trId+'').find('td > input#Month'+currentTabId+Id+trId+'').val(sesM);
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
						$('#mrlTemplate'+currentTabId+trId+'').find('td > input#Month'+currentTabId+Id+trId+'').val('');
					}else{
						$('#mrlTemplate'+currentTabId+trId+'').find('td > input#Month'+currentTabId+Id+trId+'').val('');
					} 
					value=replaceingComma(value);
					$('#mrlTemplate'+currentTabId+trId+'').find('td > input#Month'+currentTabId+Id+trId+'').val('');
					$('#mrlTemplate'+currentTabId+trId+'').find('td > input#sesMonth'+currentTabId+Id+trId+'').val('');
					fnCommon(strTab,value,size,Id,Obj,trId,rowDef,numberOfRows);
					return false;
				}
			if((fnAddComma1(value,2)!="0.00" && fnAddComma1(value,2)!="0") && (isNaN(valueCh1)==false)){
				value=replaceingComma(value);
				$('#mrlTemplate'+currentTabId+trId+'').find('td > input#Month'+currentTabId+Id+trId+'').val(fnAddComma1(value,2));
				$('#mrlTemplate'+currentTabId+trId+'').find('td > input#sesMonth'+currentTabId+Id+trId+'').val(fnAddComma1(value,2));
			}else{
				$('#mrlTemplate'+currentTabId+trId+'').find('td > input#Month'+currentTabId+Id+trId+'').val('');
				$('#mrlTemplate'+currentTabId+trId+'').find('td > input#sesMonth'+currentTabId+Id+trId+'').val('');
			}
			fnCommon(strTab,value,size,Id,Obj,trId,rowDef,numberOfRows);
			return false;
		}
	}else if(!stringHasValue(value) && rowDef!="MRL" && rowDef!="YTD" && rowDef!="YTDCal"){
		if(fnValidateTempB('Month',value,Id,trId)){
			$('#mrlTemplate'+currentTabId+trId+'').find('td > input#Month'+currentTabId+Id+trId+'').val('');
			$('#mrlTemplate'+currentTabId+trId+'').find('td > input#sesMonth'+currentTabId+Id+trId+'').val('');
			fnCommon(strTab,value,size,Id,Obj,trId,rowDef,numberOfRows);
			return false;
		}
	}else if(rowDef=="MRL"){
		var sesM=document.getElementById('sesMonthMrl'+currentTabId+Id+trId+'').value;
		var valuesesM=sesM.toString();
			valuesesM=replaceingComma(valuesesM);
		var checkVal=fnAddComma1(valuesesM,2);
		if(checkVal==value){
			return false;
		}
		
		var sesM=document.getElementById('sesMonthMrl'+currentTabId+Id+trId+'').value;
		if(!fnValidateTempB('MonthMrl',value,Id,trId)){
			var sesM=document.getElementById('sesMonthMrl'+currentTabId+Id+trId+'').value;
			if(fnAddComma1(Number(sesM).toFixed(2),2)=="0.00"){
				document.getElementById('MonthMrl'+currentTabId+Id+trId+'').value="";
			}else{
				document.getElementById('MonthMrl'+currentTabId+Id+trId+'').value=fnAddComma1(Number(sesM).toFixed(2),2);
			}
			return false;
		}
		if((value.indexOf("-")>0 || value.indexOf("%")>=0 || value.indexOf(">")>=0 || value.indexOf("<")>=0)){
				document.getElementById('MonthMrl'+currentTabId+Id+trId+'').value="";
				$.msgBox({
					title:"Error",
				    content:"Special character is not allowed",
				    type:"error"
				});
				var sesM=document.getElementById('sesMonthMrl'+currentTabId+Id+trId+'').value;
				if(fnAddComma1(Number(sesM).toFixed(2),2)=="0.00"){
					document.getElementById('MonthMrl'+currentTabId+Id+trId+'').value="";
				}else{
					document.getElementById('MonthMrl'+currentTabId+Id+trId+'').value=fnAddComma1(Number(sesM).toFixed(2),2);
				}
				return false;
		}
		if((value==0) || (value===undefined) || (value=="") || (!stringHasValue(value))){
			if(value=="0"){
				   var tdIdx=$(Obj).parent('td').index();
				   $(""+strTab+" >  #gridtableID_wrapper > .DTFC_ScrollWrapper > .dataTables_scroll > .dataTables_scrollBody > #gridtableID > tbody > tr").each(function() {
				    	$(this).find("td:eq("+tdIdx+") >input").val('');
           		   });
           		   fnSumOfMRL(strTab,value,size,Id,Obj,trId,rowDef,numberOfRows);
				   fnSumOfAllCalcFormala(strTab,value,size,Id,Obj,trId,rowDef,numberOfRows);
				   fnSumOfYTDTotal(trId,size); 
				  return false;
			}
				var sesM=document.getElementById('sesMonthMrl'+currentTabId+Id+trId+'').value;
				if(fnAddComma1(Number(sesM).toFixed(2),2)=="0.00"){
					document.getElementById('MonthMrl'+currentTabId+Id+trId+'').value="";
				}else{
					document.getElementById('MonthMrl'+currentTabId+Id+trId+'').value=fnAddComma1(Number(sesM).toFixed(2),2);
				}
				return false;
		}
		fnSumOfMRL(strTab,value,size,Id,Obj,trId,rowDef,numberOfRows);
		fnSumOfAllCalcFormala(strTab,value,size,Id,Obj,trId,rowDef,numberOfRows);
		fnSumOfYTDTotal(trId,size);
		return false;
	}else if(rowDef=="YTD"){
		var sesM=document.getElementById('sesMonthYtd'+currentTabId+Id+'').value;
		var valuesesM=sesM.toString();
			valuesesM=replaceingComma(valuesesM);
		var checkVal=fnAddComma1(valuesesM,2);
		if(checkVal==value){
			return false;
		}
		if(!fnValidateTempBYTD('MonthYtd',value,Id)){
			var sesM=document.getElementById('sesMonthYtd'+currentTabId+Id+'').value;
			if(fnAddComma1(Number(sesM).toFixed(2),2)=="0.00"){
				document.getElementById('MonthYtd'+currentTabId+Id+'').value="";
			}else{
				document.getElementById('MonthYtd'+currentTabId+Id+'').value=fnAddComma1(Number(sesM).toFixed(2),2);
			}
			return false;
		}
		if((value.indexOf("-")>0 || value.indexOf("%")>=0 || value.indexOf(">")>=0 || value.indexOf("<")>=0)){
			document.getElementById('MonthYtd'+currentTabId+Id+'').value="";
			$.msgBox({
				title:"Error",
			    content:"Special character is not allowed",
			    type:"error"
			});
			var sesM=document.getElementById('sesMonthYtd'+currentTabId+Id+'').value;
				if(fnAddComma1(Number(sesM).toFixed(2),2)=="0.00"){
					document.getElementById('MonthYtd'+currentTabId+Id+'').value="";
				}else{
					document.getElementById('MonthYtd'+currentTabId+Id+'').value=fnAddComma1(Number(sesM).toFixed(2),2);
				}
			return false;
		}
		if((value==0) || (value===undefined) || (value=="") || (!stringHasValue(value))){
			if(value=="0"){
				Id=Id+parseInt(1);
				 $(""+strTab+" >  #gridtableID_wrapper > .DTFC_ScrollWrapper > .dataTables_scroll > .dataTables_scrollBody > #gridtableID > tbody > tr:nth-child("+Id+") > td").find(':input').each(function() {
		              $(this).val('');
           		  });
					fnSumOfAllCalcFormala(strTab,value,size,Id,Obj,trId,rowDef,numberOfRows);
					fnSumOfYTDTotal(trId,size);
					fnSumOfAllMRLTotal(value,size,Id,Obj,trId,rowDef,numberOfRows);
					return false;
			}		  
				var sesM=document.getElementById('sesMonthYtd'+currentTabId+Id+'').value;
				if(fnAddComma1(Number(sesM).toFixed(2),2)=="0.00"){
					document.getElementById('MonthYtd'+currentTabId+Id+'').value="";
				}else{
					document.getElementById('MonthYtd'+currentTabId+Id+'').value=fnAddComma1(Number(sesM).toFixed(2),2);
				}
				return false;
		}
		fnSumOfYTD(value,size,Id,Obj,trId,rowDef,numberOfRows);
		fnSumOfAllCalcFormala(strTab,value,size,Id,Obj,trId,rowDef,numberOfRows);
		 fnSumOfYTDTotal(trId,size); 
	 	fnSumOfAllMRLTotal(value,size,Id,Obj,trId,rowDef,numberOfRows);  
		return false;
	}else if(rowDef=="YTDCal"){
		var sesM=document.getElementById('sesMonthYtd'+currentTabId+Id+'').value;
		var valuesesM=sesM.toString();
			valuesesM=replaceingComma(valuesesM);
		var checkVal=fnAddComma1(valuesesM,2);
		if(checkVal==value){
			return false;
		}
		if(!fnValidateTempBYTD('MonthYtd',value,Id)){
			var sesM=document.getElementById('sesMonthYtd'+currentTabId+Id+'').value;
			if(fnAddComma1(Number(sesM).toFixed(2),2)=="0.00"){
				document.getElementById('MonthYtd'+currentTabId+Id+'').value="";
			}else{
				document.getElementById('MonthYtd'+currentTabId+Id+'').value=fnAddComma1(Number(sesM).toFixed(2),2);
			}
			return false;
		}
		if((value.indexOf("-")>0 || value.indexOf("%")>=0 || value.indexOf(">")>=0 || value.indexOf("<")>=0)){
			document.getElementById('MonthYtd'+currentTabId+Id+'').value="";
			$.msgBox({
				title:"Error",
			    content:"Special character is not allowed",
			    type:"error"
			});
			var sesM=document.getElementById('sesMonthYtd'+currentTabId+Id+'').value;
				if(fnAddComma1(Number(sesM).toFixed(2),2)=="0.00"){
					document.getElementById('MonthYtd'+currentTabId+Id+'').value="";
				}else{
					document.getElementById('MonthYtd'+currentTabId+Id+'').value=fnAddComma1(Number(sesM).toFixed(2),2);
				}
			return false;
		}
		if((value==0) || (value===undefined) || (value=="") || (!stringHasValue(value))){
			if(value=="0"){
				 $(""+strTab+" >  #gridtableID_wrapper > .DTFC_ScrollWrapper > .dataTables_scroll > .dataTables_scrollBody > #gridtableID > tbody > tr > td").find(':input').each(function() {
		               $(this).val('');
           		  });
				  return false;
			}
				var sesM=document.getElementById('sesMonthYtd'+currentTabId+Id+'').value;
				if(fnAddComma1(Number(sesM).toFixed(2),2)=="0.00"){
					document.getElementById('MonthYtd'+currentTabId+Id+'').value="";
				}else{
					document.getElementById('MonthYtd'+currentTabId+Id+'').value=fnAddComma1(Number(sesM).toFixed(2),2);
				}
				return false;
		}
		fnSumOfYTDCal(strTab,value,size,Id,Obj,trId,rowDef,numberOfRows);
		fnSumOfAllCalcFormala(strTab,value,size,Id,Obj,trId,rowDef,numberOfRows);
		fnSumOfYTDCalcTotal(trId,size);
		fnSumOfAllMRLTotal(value,size,Id,Obj,trId,rowDef,numberOfRows); 
	}
}	

function copyCellValueAsc(value,size,Id,Obj,trId,rowDef,numberOfRows){
	for (var i=Id; i<size;i++){
		value = value.replace(">","");
		 var valueCh1=value.toString();
		   valueCh1=fnAddComma1(valueCh1,2);
		   valueCh1=valueCh1.replace(/\,./g,'');
		 if((fnAddComma1(value,2)!="0.00" && fnAddComma1(value,2)!="0") && (isNaN(valueCh1)==false) && (stringHasValue(value))){
			 $('#mrlTemplate'+currentTabId+trId+'').find('td > input#Month'+currentTabId+i+trId+'').val(fnAddComma1(Number(value).toFixed(2),2));
			 $('#mrlTemplate'+currentTabId+trId+'').find('td > input#sesMonth'+currentTabId+i+trId+'').val(value);
		 }else{
			 $('#mrlTemplate'+currentTabId+trId+'').find('td > input#Month'+currentTabId+i+trId+'').val('');
			 $('#mrlTemplate'+currentTabId+trId+'').find('td > input#sesMonth'+currentTabId+i+trId+'').val('');
		 }
	}
}
function copyCellValueDesc(value,size,Id,Obj,trId,rowDef,numberOfRows){
	 for (var i = Id+1; --i>=0;){
		 value = value.replace("<","");
		 var valueCh1=value.toString();
		   valueCh1=fnAddComma1(valueCh1,2);
		   valueCh1=valueCh1.replace(/\,./g,'');
		  if((fnAddComma1(value,2)!="0.00" && fnAddComma1(value,2)!="0") && (isNaN(valueCh1)==false) && (stringHasValue(value))){
			 $('#mrlTemplate'+currentTabId+trId+'').find('td > input#Month'+currentTabId+i+trId+'').val(fnAddComma1(Number(value).toFixed(2),2));
			 $('#mrlTemplate'+currentTabId+trId+'').find('td > input#sesMonth'+currentTabId+i+trId+'').val(value);
		 }else{
			 $('#mrlTemplate'+currentTabId+trId+'').find('td > input#Month'+currentTabId+i+trId+'').val('');
			 $('#mrlTemplate'+currentTabId+trId+'').find('td > input#sesMonth'+currentTabId+i+trId+'').val('');
		 } 
	}
}
function cellValueAscByPercent(value,size,Id,Obj,trId,rowDef,numberOfRows,operation){
	var value1 = 0.00;
	 for(var i=Id;i<size;i++){
	 	 var calVal = 0.00;
	 	 var val= $('#mrlTemplate'+currentTabId+trId+'').find('td > input#Month'+currentTabId+i+trId+'').val();
		 if ((val==0) || (val===undefined) || (val=="") || (!stringHasValue(val))){
		 }else{
			 var sesVal = $('#mrlTemplate'+currentTabId+trId+'').find('td > input#sesMonth'+currentTabId+i+trId+'').val();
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
					$('#mrlTemplate'+currentTabId+trId+'').find('td > input#Month'+currentTabId+i+trId+'').val(fnAddComma1(Number(calVal).toFixed(2),2));
					$('#mrlTemplate'+currentTabId+trId+'').find('td > input#sesMonth'+currentTabId+i+trId+'').val(calVal);
				}else{
					$('#mrlTemplate'+currentTabId+trId+'').find('td > input#Month'+currentTabId+i+trId+'').val('');
					$('#mrlTemplate'+currentTabId+trId+'').find('td > input#sesMonth'+currentTabId+i+trId+'').val('');
				}
		 }
 	 }
}
function cellValueDescByPercent(value,size,Id,Obj,trId,rowDef,numberOfRows,operation){
	var value1 = 0.00;
	  for (var i = Id+1; --i>=0;){
		var calVal = 0.00;
	 	var val= $('#mrlTemplate'+currentTabId+trId+'').find('td > input#Month'+currentTabId+i+trId+'').val();
		if ((val==0) || (val===undefined) || (val=="") || (!stringHasValue(val))){
		}else{
			var sesVal = document.getElementById('sesMonth'+currentTabId+i+trId+'').value;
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
				document.getElementById('Month'+currentTabId+i+trId+'').value=fnAddComma1(Number(calVal).toFixed(2),2);
				document.getElementById('sesMonth'+currentTabId+i+trId+'').value=calVal;
			}else{
				document.getElementById('Month'+currentTabId+i+trId+'').value="";
				document.getElementById('sesMonth'+currentTabId+i+trId+'').value="";
			}
		}
	}
}

function fnSumOfAllCalcFormala(strTab,value,size,Id,Obj,trId,rowDef,numberOfRows){
	  var rowSize = size+parseInt(1);
	  for(var i=0;i<rowSize;i++){
		   var datacalctype=$(""+strTab+" >  #gridtableID_wrapper > .DTFC_ScrollWrapper > .dataTables_scroll > .dataTables_scrollBody > #gridtableID > tbody > tr:nth-child("+i+") > td").attr('data-calctype');
	   	   var datacalcformula=$(""+strTab+" >  #gridtableID_wrapper > .DTFC_ScrollWrapper > .dataTables_scroll > .dataTables_scrollBody > #gridtableID > tbody > tr:nth-child("+i+") > td").attr('data-calcformala');
	   	   var datarownum=$(""+strTab+" >  #gridtableID_wrapper > .DTFC_ScrollWrapper > .dataTables_scroll > .dataTables_scrollBody > #gridtableID > tbody > tr:nth-child("+i+")").attr('data-rownum');
	   		 if(datacalctype=="C" && stringHasValue(datacalcformula)){
	   				var arry = datacalcformula.split(",");
	   				 for(var L=0;L<size;L++){
	   				 	   	var tot=0;
		   					 for(var k=0;k<arry.length;k++){
							 	 var v=arry[k].trim();
							 	 var col=v-1;
 							 	 var t=L+1;
								 var Inval1=document.getElementById('sesMonth'+currentTabId+L+col+'').value;
								 var id=$('#mrlTemplate'+currentTabId+col+' > td:eq('+t+') > input').attr('id');
								 var Inval=$('#mrlTemplate'+currentTabId+col+' > td:eq('+t+') > input#ses'+id+'').val();
									 if(stringHasValue(Inval) && Inval!="0"){
							  			 Inval=Inval.replace(/\,/g,''); 
							  			 Inval =parseFloat(Inval);
									  		if(Inval!="" && Inval!="undefined" && !isNaN(Inval)){
									  			 tot += Inval;
									  		} 
								  	 }
			  				    }
				  		 if(tot!="0"){
					  		 var calcId=i-1;
					  	   	 $('#mrlTemplate'+currentTabId+datarownum+' > td:eq('+t+') > input#Month'+currentTabId+L+calcId+'').val(fnAddComma1(tot.toFixed(2),2));
					  	   	 $('#mrlTemplate'+currentTabId+datarownum+' > td:eq('+t+') > input#sesMonth'+currentTabId+L+calcId+'').val(tot);	  
						 }else{
					 	 	 var calcId=i-1;
					  	   	 $('#mrlTemplate'+currentTabId+datarownum+' > td:eq('+t+') > input#Month'+currentTabId+L+calcId+'').val('');
					  	   	 $('#mrlTemplate'+currentTabId+datarownum+' > td:eq('+t+') > input#sesMonth'+currentTabId+L+calcId+'').val('');	  
					 	 } 
			  		 }
	   		 }
	    }
}
function fnSumOfYTDTotal(Id,size){

	 /* Calculating Row Wise Total YTD*/	
	  var rowSize = size+parseInt(1);
	  for(var j=0;j<numberOfRows;j++){
		  var tot = 0;
		  for(var i=0;i<visionPlanDataACSize;i++){
		  	 if($('#mrlTemplate'+currentTabId+j+'').find('td > input#Month'+currentTabId+i+j+'').length>0){
				 var Inval=$('#mrlTemplate'+currentTabId+j+'').find('td > input#sesMonth'+currentTabId+i+j+'').val();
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
		   		 document.getElementById('MonthYtd'+currentTabId+j+'').value=fnAddComma1(tot.toFixed(2),2);
		 		 document.getElementById('sesMonthYtd'+currentTabId+j+'').value=tot;
			 }else{
			   	 document.getElementById('MonthYtd'+currentTabId+j+'').value="";
			 	 document.getElementById('sesMonthYtd'+currentTabId+j+'').value="";
		 	 }
	  }
	  
	 /* Calculating MRL Total YTD*/	 
	  var tot = 0;
	  var rowSize = size+parseInt(1);
	  for(var i=0;i<numberOfRows;i++){
		  if($('#mrlTemplate'+currentTabId+i+'').find('td > input#MonthYtd'+currentTabId+i+'').length>0){
		  	if($('#mrlTemplate'+currentTabId+i+'').find('td > input#MonthYtd'+currentTabId+i+'').attr('data-calctype')=="L"){
				 var Inval=document.getElementById('sesMonthYtd'+currentTabId+i+'').value;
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
 		 document.getElementById('MonthYtd'+currentTabId+numberOfRows+'').value=fnAddComma1(tot.toFixed(2),2);
		 document.getElementById('sesMonthYtd'+currentTabId+numberOfRows+'').value=tot;
	  }else{
	   	 document.getElementById('MonthYtd'+currentTabId+numberOfRows+'').value="";
	 	 document.getElementById('sesMonthYtd'+currentTabId+numberOfRows+'').value="";
	  }
}

function fnSumOfAllMRLTotal(value,size,Id,Obj,trId,rowDef,numberOfRows){
  var rowSize = size+parseInt(2);
  for(var i=0;i<size;i++){
    var tot=0;
		for(var j=0;j<=numberOfRows;j++){
		    if($('#mrlTemplate'+currentTabId+j+'').find('td > input#Month'+currentTabId+i+j+'').length>0){
				if($('#mrlTemplate'+currentTabId+j+'').find('td > input#Month'+currentTabId+i+j+'').attr('data-calctype')=="L"){
				  var Inval=$('#mrlTemplate'+currentTabId+j+'').find('td > input#sesMonth'+currentTabId+i+j+'').val();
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
	   		 document.getElementById('MonthMrl'+currentTabId+i+numberOfRows+'').value=fnAddComma1(tot.toFixed(2),2);
	 		 document.getElementById('sesMonthMrl'+currentTabId+i+numberOfRows+'').value=tot;
		 }else{
		   	 document.getElementById('MonthMrl'+currentTabId+i+numberOfRows+'').value="";
		 	 document.getElementById('sesMonthMrl'+currentTabId+i+numberOfRows+'').value="";
	 	 }
  }
}

function fnSumOfMRL(strTab,value,size,Id,Obj,trId,rowDef,numberOfRows,operation){
	var cnt="0";
	if((value.indexOf("-")>0 || value.indexOf("%")>=0 || value.indexOf(">")>=0 || value.indexOf("<")>=0)){
		document.getElementById('MonthMrl'+currentTabId+Id+trId+'').value="";
		$.msgBox({
			title:"Error",
		    content:"Special character is not allowed",
		    type:"error"
		});
		document.getElementById('MonthMrl'+currentTabId+Id+trId+'').value=document.getElementById('sesMonthMrl'+currentTabId+Id+trId+'').value;
		return false;
	}
	for (var i=0; i<size;i++){
	  	var val=$('#mrlTemplate'+currentTabId+i+'').find('td > input#Month'+currentTabId+Id+i+'').val();
		if ((val==0) || (val===undefined) || (val=="") || (!stringHasValue(val))){
		}else{
			cnt="1";
		}
	}
	if(cnt>="1" && !stringHasValue(value)){
		document.getElementById('MonthMrl'+currentTabId+Id+size+'').value=document.getElementById('sesMonthMrl'+currentTabId+Id+size+'').value;
		return false;
	}
	    value=value.replace(/\,/g,''); 
    	  var sizeExistsVal=0;
			  $(""+strTab+" >  #gridtableID_wrapper > .DTFC_ScrollWrapper > .dataTables_scroll > .dataTables_scrollBody > #gridtableID > tbody > tr > td:nth-child(1)")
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
				var existiongValue=$('#mrlTemplate'+currentTabId+i+'').find('td > input#sesMonth'+currentTabId+Id+i+'').val();
					existiongValue=existiongValue.replace(/\,/g,''); 
				var oldTotal=document.getElementById('sesMonthMrl'+currentTabId+Id+size+'').value;
					oldTotal=oldTotal.replace(/\,/g,''); 
				var newTotal=document.getElementById('MonthMrl'+currentTabId+Id+size+'').value;
					newTotal=newTotal.replace(/\,/g,''); 
					
				if(stringHasValue(existiongValue) && stringHasValue(oldTotal) && stringHasValue(newTotal)){					
					var calcValue = (existiongValue/oldTotal)*newTotal;
						calcValue=calcValue.toString();
					  	var val=$('#mrlTemplate'+currentTabId+i+'').find('td > input#Month'+currentTabId+Id+i+'').val();
					if ((val==0) || (val===undefined) || (val=="") || (!stringHasValue(val))){
					}else{
						  var valueCh1=calcValue.toString();
						   valueCh1=fnAddComma1(valueCh1,2);
						   valueCh1=valueCh1.replace(/\,./g,'');
						 if((fnAddComma1(calcValue,2)!="0.00" && fnAddComma1(calcValue,2)!="0") && (isNaN(valueCh1)==false)){
							 $('#mrlTemplate'+currentTabId+i+'').find('td > input#Month'+currentTabId+Id+i+'').val(fnAddComma1(Number(calcValue).toFixed(2),2));
							 $('#mrlTemplate'+currentTabId+i+'').find('td > input#sesMonth'+currentTabId+Id+i+'').val(calcValue);
						 }else{
							 $('#mrlTemplate'+currentTabId+i+'').find('td > input#Month'+currentTabId+Id+i+'').val('');
							 $('#mrlTemplate'+currentTabId+i+'').find('td > input#sesMonth'+currentTabId+Id+i+'').val('');
						 }
					}
					var valueCh1=value.toString();
					   valueCh1=fnAddComma1(valueCh1,2);
					   valueCh1=valueCh1.replace(/\,./g,'');
					   if((fnAddComma1(value.toString(),2)!="0.00" && fnAddComma1(value.toString(),2)!="0") && (isNaN(valueCh1)==false)){
						document.getElementById('MonthMrl'+currentTabId+Id+size+'').value=fnAddComma1(Number(value).toFixed(2),2);
					 }else{
						document.getElementById('MonthMrl'+currentTabId+Id+size+'').value="";
					 }
				}
			}else{
					var valueCh1=value1.toString();
					   valueCh1=fnAddComma1(valueCh1,2);
					   valueCh1=valueCh1.replace(/\,./g,'');
					 if((fnAddComma1(value1.toString(),2)!="0.00" && fnAddComma1(value1.toString(),2)!="0") && (isNaN(valueCh1)==false)){
						 $('#mrlTemplate'+currentTabId+i+'').find('td > input#Month'+currentTabId+Id+i+'').val(fnAddComma1(value1.toFixed(2),2));
						 $('#mrlTemplate'+currentTabId+i+'').find('td > input#sesMonth'+currentTabId+Id+i+'').val(value1);
					 }else{
						 $('#mrlTemplate'+currentTabId+i+'').find('td > input#Month'+currentTabId+Id+i+'').val('');
						 $('#mrlTemplate'+currentTabId+i+'').find('td > input#sesMonth'+currentTabId+Id+i+'').val('');
					 }
					 
					   var valueCh1=value.toString();
					   valueCh1=fnAddComma1(valueCh1,2);
					   valueCh1=valueCh1.replace(/\,./g,'');
					 if((fnAddComma1(value.toString(),2)!="0.00" && fnAddComma1(value.toString(),2)!="0") && (isNaN(valueCh1)==false)){
						document.getElementById('MonthMrl'+currentTabId+Id+size+'').value=fnAddComma1(Number(value).toFixed(2),2);
					 }else{
						document.getElementById('MonthMrl'+currentTabId+Id+size+'').value="";
					 }
				}	
			}
			document.getElementById('sesMonthMrl'+currentTabId+Id+size+'').value=value;

		/*Related YTD Value*/	
		  var rowSize = size+parseInt(2);
		  for(var i=0;i<size;i++){
		    var tot=0;
				for(var j=0;j<=numberOfRows;j++){
					if($('#mrlTemplate'+currentTabId+i+'').find('td > input#Month'+currentTabId+j+i+'').length>0){
						  var Inval=$('#mrlTemplate'+currentTabId+i+'').find('td > input#sesMonth'+currentTabId+j+i+'').val();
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
			   		 document.getElementById('MonthYtd'+currentTabId+i+'').value=fnAddComma1(tot.toFixed(2),2);
			 		 document.getElementById('sesMonthYtd'+currentTabId+i+'').value=tot;
				 }else{
				   	 document.getElementById('MonthYtd'+currentTabId+i+'').value="";
				 	 document.getElementById('sesMonthYtd'+currentTabId+i+'').value="";
			 	 }
		  } 
}

function fnSumOfYTDCalcTotal(Id,size){
	  /* Calculating Row Wise Total YTD*/	 
	  var rowSize = size+parseInt(1);
	  for(var j=0;j<numberOfRows ;j++){
		  var tot = 0;
		  for(var i=0;i<visionPlanDataACSize;i++){
			 if($('#mrlTemplate'+currentTabId+j+'').find('td > input#Month'+currentTabId+i+j+'').length>0){
				var Inval=$('#mrlTemplate'+currentTabId+j+'').find('td > input#sesMonth'+currentTabId+i+j+'').val();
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
	   		 document.getElementById('MonthYtd'+currentTabId+j+'').value=fnAddComma1(tot.toFixed(2),2);
	 		 document.getElementById('sesMonthYtd'+currentTabId+j+'').value=tot;
		 }else{
		   	 document.getElementById('MonthYtd'+currentTabId+j+'').value="";
		 	 document.getElementById('sesMonthYtd'+currentTabId+j+'').value="";
	 	 }
	  }
}

function fnSumOfYTD(value,size,Id,Obj,trId,rowDef,numberOfRows){
	var cnt="0";
	if((value.indexOf("-")>0 || value.indexOf("%")>=0 || value.indexOf(">")>=0 || value.indexOf("<")>=0)){
		document.getElementById('MonthYtd'+currentTabId+Id+'').value="";
		$.msgBox({
			title:"Error",
		    content:"Special character is not allowed",
		    type:"error"
		});
		document.getElementById('MonthYtd'+currentTabId+Id+'').value=document.getElementById('sesMonthYtd'+currentTabId+Id+'').value;
		return false;
	}
	for (var i=0; i<size;i++){
		if (($('#mrlTemplate'+currentTabId+trId+'').find('td > input#Month'+currentTabId+i+Id+'').val()==0) || ($('#mrlTemplate'+currentTabId+trId+'').find('td > input#Month'+currentTabId+i+Id+'').val()===undefined) || ($('#mrlTemplate'+currentTabId+trId+'').find('td > input#Month'+currentTabId+i+Id+'').val()=="") || (!stringHasValue($('#mrlTemplate'+currentTabId+trId+'').find('td > input#Month'+currentTabId+i+Id+'').val()))){
		}else{
			cnt="1";
		}
	}
	if(cnt>="1" && !stringHasValue(value)){
		document.getElementById('MonthYtd'+currentTabId+Id+'').value=document.getElementById('sesMonthYtd'+currentTabId+Id+'').value;
		return false;
	}
	    value=value.replace(/\,/g,''); 
    	  var sizeExistsVal=size;
		var value1 = (value/sizeExistsVal);
		for (var i=0; i<size;i++){
			if(cnt=="1"){
				var existiongValue=$('#mrlTemplate'+currentTabId+trId+'').find('td > input#sesMonth'+currentTabId+i+Id+'').val();
					existiongValue=existiongValue.replace(/\,/g,''); 
				var oldTotal=document.getElementById('sesMonthYtd'+currentTabId+Id+'').value;
					oldTotal=oldTotal.replace(/\,/g,''); 
				var newTotal=document.getElementById('MonthYtd'+currentTabId+Id+'').value;
					newTotal=newTotal.replace(/\,/g,''); 
			if(stringHasValue(existiongValue) && stringHasValue(oldTotal) && stringHasValue(newTotal)){					
					var calcValue = (existiongValue/oldTotal)*newTotal;
						calcValue=calcValue.toString();
					if (($('#mrlTemplate'+currentTabId+trId+'').find('td > input#Month'+currentTabId+i+Id+'').val()==0) || ($('#mrlTemplate'+currentTabId+trId+'').find('td > input#Month'+currentTabId+i+Id+'').val()===undefined) || ($('#mrlTemplate'+currentTabId+trId+'').find('td > input#Month'+currentTabId+i+Id+'').val()=="") || (!stringHasValue($('#mrlTemplate'+currentTabId+trId+'').find('td > input#Month'+currentTabId+i+Id+'').val()))){
					}else{
						  var valueCh1=calcValue.toString();
						   valueCh1=fnAddComma1(valueCh1,2);
						   valueCh1=valueCh1.replace(/\,./g,'');
						 if((fnAddComma1(calcValue,2)!="0.00" && fnAddComma1(calcValue,2)!="0") && (isNaN(valueCh1)==false)){
							$('#mrlTemplate'+currentTabId+trId+'').find('td > input#Month'+currentTabId+i+Id+'').val(fnAddComma1(Number(calcValue).toFixed(2),2));
							$('#mrlTemplate'+currentTabId+trId+'').find('td > input#sesMonth'+currentTabId+i+Id+'').val(calcValue);
						 }else{
							$('#mrlTemplate'+currentTabId+trId+'').find('td > input#Month'+currentTabId+i+Id+'').val('');
							$('#mrlTemplate'+currentTabId+trId+'').find('td > input#sesMonth'+currentTabId+i+Id+'').val('');
						 }
					}
					var valueCh1=value.toString();
					   valueCh1=fnAddComma1(valueCh1,2);
					   valueCh1=valueCh1.replace(/\,./g,'');
					   if((fnAddComma1(value.toString(),2)!="0.00" && fnAddComma1(value.toString(),2)!="0") && (isNaN(valueCh1)==false)){
							document.getElementById('MonthYtd'+currentTabId+Id+'').value=fnAddComma1(Number(value).toFixed(2),2);
					   }else{
							document.getElementById('MonthYtd'+currentTabId+Id+'').value="";
					  }
				}
			}else{
					var valueCh1=value1.toString();
					   valueCh1=fnAddComma1(valueCh1,2);
					   valueCh1=valueCh1.replace(/\,./g,'');
					 if((fnAddComma1(value1.toString(),2)!="0.00" && fnAddComma1(value1.toString(),2)!="0") && (isNaN(valueCh1)==false)){
						$('#mrlTemplate'+currentTabId+trId+'').find('td > input#Month'+currentTabId+i+Id+'').val(fnAddComma1(value1.toFixed(2),2));
						$('#mrlTemplate'+currentTabId+trId+'').find('td > input#sesMonth'+currentTabId+i+Id+'').val(value1);
					 }else{
						$('#mrlTemplate'+currentTabId+trId+'').find('td > input#Month'+currentTabId+i+Id+'').val('');
						$('#mrlTemplate'+currentTabId+trId+'').find('td > input#sesMonth'+currentTabId+i+Id+'').val('');
					 }
					   var valueCh1=value.toString();
					   valueCh1=fnAddComma1(valueCh1,2);
					   valueCh1=valueCh1.replace(/\,./g,'');
					 if((fnAddComma1(value.toString(),2)!="0.00" && fnAddComma1(value.toString(),2)!="0") && (isNaN(valueCh1)==false)){
						document.getElementById('MonthYtd'+currentTabId+Id+'').value=fnAddComma1(Number(value).toFixed(2),2);
					 }else{
						document.getElementById('MonthYtd'+currentTabId+Id+'').value="";
					 }
				}	
			}
			document.getElementById('sesMonthYtd'+currentTabId+Id+'').value=value;
}

function fnSumOfYTDCal(strTab,value,size,Id,Obj,trId,rowDef,numberOfRows,operation){
	 var cnt="0";
	if((value.indexOf("-")>0 || value.indexOf("%")>=0 || value.indexOf(">")>=0 || value.indexOf("<")>=0)){
		document.getElementById('MonthYtd'+currentTabId+Id+'').value="";
		$.msgBox({
			title:"Error",
		    content:"Special character is not allowed",
		    type:"error"
		});
		document.getElementById('MonthYtd'+currentTabId+Id+'').value=document.getElementById('sesMonthYtd'+currentTabId+Id+'').value;
		return false;
	}
	
	for (var i=0; i<numberOfRows;i++){
		if ((document.getElementById('MonthYtd'+currentTabId+i+'').value==0) || (document.getElementById('MonthYtd'+currentTabId+i+'').value===undefined) || (document.getElementById('MonthYtd'+currentTabId+i+'').value=="") || (!stringHasValue(document.getElementById('MonthYtd'+currentTabId+i+'').value))){
		}else{
			cnt="1";
		}
	}
	if(cnt>="1" && !stringHasValue(value)){
		document.getElementById('MonthYtd'+currentTabId+Id+'').value=document.getElementById('sesMonthYtd'+currentTabId+Id+'').value;
		return false;
	}
	    value=value.replace(/\,/g,''); 
    	  var sizeExistsVal=0;
			  $(""+strTab+" >  #gridtableID_wrapper > .DTFC_ScrollWrapper > .dataTables_scroll > .dataTables_scrollBody > #gridtableID > tbody > tr > td:nth-child(1)")
			  .each(function(i) {
					  var datacalctype=$(this).attr('data-calctype');
					  if(datacalctype=="C"){
					  		var InVal=1;
						  sizeExistsVal += InVal;
					 }
			  });
		//sizeExistsVal=size-sizeExistsVal;
		//var value1 = (value/sizeExistsVal);
		var exactVal=numberOfRows-sizeExistsVal;
		var value1 = (value/exactVal);
		
		for (var i=0; i<numberOfRows ;i++){
			if(cnt=="1"){
				var existiongValue=document.getElementById('sesMonthYtd'+currentTabId+i+'').value;
					existiongValue=existiongValue.replace(/\,/g,''); 
				var oldTotal=document.getElementById('sesMonthYtd'+currentTabId+Id+'').value;
					oldTotal=oldTotal.replace(/\,/g,''); 
				var newTotal=document.getElementById('MonthYtd'+currentTabId+Id+'').value;
					newTotal=newTotal.replace(/\,/g,''); 
				if(stringHasValue(existiongValue) && stringHasValue(oldTotal) && stringHasValue(newTotal)){					
					var calcValue = (existiongValue/oldTotal)*newTotal;
						calcValue=calcValue.toString();
					if ((document.getElementById('MonthYtd'+currentTabId+i+'').value==0) || (document.getElementById('MonthYtd'+currentTabId+i+'').value===undefined) || (document.getElementById('MonthYtd'+currentTabId+i+'').value=="") || (!stringHasValue(document.getElementById('MonthYtd'+currentTabId+i+'').value))){
					}else{
						  var valueCh1=calcValue.toString();
						   valueCh1=fnAddComma1(valueCh1,2);
						   valueCh1=valueCh1.replace(/\,./g,'');
						 if((fnAddComma1(calcValue,2)!="0.00" && fnAddComma1(calcValue,2)!="0") && (isNaN(valueCh1)==false)){
							document.getElementById('MonthYtd'+currentTabId+i+'').value=fnAddComma1(Number(calcValue).toFixed(2),2);
							fnSumOfYTD(fnAddComma1(Number(calcValue).toFixed(2),2),size,i,Obj,i,'YTD',numberOfRows);
							document.getElementById('sesMonthYtd'+currentTabId+i+'').value=calcValue;
							document.getElementById('MonthYtd'+currentTabId+i+'').value=fnAddComma1(Number(calcValue).toFixed(2),2);
						 }else{
							document.getElementById('MonthYtd'+currentTabId+i+'').value="";
							document.getElementById('sesMonthYtd'+currentTabId+i+'').value="";
						 }
					}
					var valueCh1=value.toString();
					   valueCh1=fnAddComma1(valueCh1,2);
					   valueCh1=valueCh1.replace(/\,./g,'');
					   if((fnAddComma1(value.toString(),2)!="0.00" && fnAddComma1(value.toString(),2)!="0") && (isNaN(valueCh1)==false)){
						document.getElementById('MonthYtd'+currentTabId+Id+'').value=fnAddComma1(Number(value).toFixed(2),2);
					 }else{
						document.getElementById('MonthYtd'+currentTabId+Id+'').value="";
					 }
				}
			}else{
					var value1=value/exactVal;
					var valueCh1=value1.toString();
					   valueCh1=fnAddComma1(valueCh1,2);
					   valueCh1=valueCh1.replace(/\,./g,'');
					 if((fnAddComma1(value1.toString(),2)!="0.00" && fnAddComma1(value1.toString(),2)!="0") && (isNaN(valueCh1)==false)){
						document.getElementById('MonthYtd'+currentTabId+i+'').value=fnAddComma1(value1.toFixed(2),2);
						fnSumOfYTD(fnAddComma1(value1.toFixed(2),2),size,i,Obj,i,'YTD',numberOfRows);
						document.getElementById('sesMonthYtd'+currentTabId+i+'').value=value1;
					 }else{
						document.getElementById('MonthYtd'+currentTabId+i+'').value="";
						document.getElementById('sesMonthYtd'+currentTabId+i+'').value="";
					 }
					   var valueCh1=value.toString();
					   valueCh1=fnAddComma1(valueCh1,2);
					   valueCh1=valueCh1.replace(/\,./g,'');
					 if((fnAddComma1(value.toString(),2)!="0.00" && fnAddComma1(value.toString(),2)!="0") && (isNaN(valueCh1)==false)){
						document.getElementById('MonthYtd'+currentTabId+Id+'').value=fnAddComma1(Number(value).toFixed(2),2);
					 }else{
						document.getElementById('MonthYtd'+currentTabId+Id+'').value="";
					 }
				}	
			}
			document.getElementById('sesMonthYtd'+currentTabId+Id+'').value=value;
}

function addMrlColums(TabId,mrlSize,strTab,def){
	currentTabId=TabId;
	numberOfRows=mrlSize;
	
	 /*Calculating Calc Type Using calc formala*/
		 for(var L=0;L<visionPlanDataACSize;L++){
			var tot=0;
			 for(var i=0;i<=mrlSize;i++){
			     var productRowId=$("#mrlTemplate"+currentTabId+i+"").attr('data-rownum');
			     var datacalctype=$("#mrlTemplate"+currentTabId+i+" > td").attr('data-calctype');
			   	 var datacalcformula=$("#mrlTemplate"+currentTabId+i+" > td").attr('data-calcformala');
	   	     	 if(datacalctype=="C" && stringHasValue(datacalcformula)){
	 					var arry = datacalcformula.split(",");
			 	   	var tot=0;
			 		var col=0;
	  					 for(var k=0;k<arry.length;k++){
					 	 var v=arry[k].trim();
					 	 	 col=v-1;
							 var Inval=$('#mrlTemplate'+currentTabId+col+'').find('td > input#sesMonth'+currentTabId+L+col+'').val();
							 if(stringHasValue(Inval) && Inval!="0"){
					  			 Inval=Inval.replace(/\,/g,''); 
					  			 Inval =parseFloat(Inval);
							  		if(Inval!="" && Inval!="undefined" && !isNaN(Inval)){
							  			 tot += Inval;
							  			 
							  		} 
						     }
	  				    }
	   					if(tot!="0"){
	   						$('#mrlTemplate'+currentTabId+i+'').find('td > input#Month'+currentTabId+L+productRowId+'').val(fnAddComma1(tot.toFixed(2),2));
	   						$('#mrlTemplate'+currentTabId+i+'').find('td > input#sesMonth'+currentTabId+L+productRowId+'').val(tot);
				   		}else{
				   			$('#mrlTemplate'+currentTabId+i+'').find('td > input#Month'+currentTabId+L+productRowId+'').val('');
				   			$('#mrlTemplate'+currentTabId+i+'').find('td > input#sesMonth'+currentTabId+L+productRowId+'').val('');
		   			 	 }  
		  		 }
	  		 }
		  }
	     for(var i=0;i<visionPlanDataACSize;i++){
			 for(var L=0;L<mrlSize;L++){
				 if($('#mrlTemplate'+currentTabId+L+'').find('td > input#Month'+currentTabId+i+L+'').length>0){
					 var val=$('#mrlTemplate'+currentTabId+L+'').find('td > input#Month'+currentTabId+i+L+'').val();
					if(stringHasValue(val)){
						val=replaceingComma(val);
						$('#mrlTemplate'+currentTabId+L+'').find('td > input#Month'+currentTabId+i+L+'').val(fnAddComma1(val,2));
					}
				 }
			 }
			  if(document.getElementById('MonthYtd'+currentTabId+i+'')){
				 var val=document.getElementById('MonthYtd'+currentTabId+i+'').value;
				 val=replaceingComma(val);
		   	 	document.getElementById('MonthYtd'+currentTabId+i+'').value=fnAddComma1(val,2);
		   	 	document.getElementById('sesMonthYtd'+currentTabId+i+'').value=val;
			 } 
	    }
	     
	    for(var i=0;i<visionPlanDataACSize;i++){
	      var tot=0;
	  		for(var j=0;j<=mrlSize ;j++){
				 if($('#mrlTemplate'+currentTabId+j+'').find('td > input#Month'+currentTabId+i+j+'').length>0){
	  				if($('#mrlTemplate'+currentTabId+j+'').find('td > input#Month'+currentTabId+i+j+'').attr('data-calctype')=="L"){
	  				  var Inval=$('#mrlTemplate'+currentTabId+j+'').find('td > input#sesMonth'+currentTabId+i+j+'').val();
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
	  	   		 document.getElementById('MonthMrl'+currentTabId+i+mrlSize+'').value=fnAddComma1(tot,2);;
	  	 		 document.getElementById('sesMonthMrl'+currentTabId+i+mrlSize+'').value=tot;
	  		 }else{
	  		   	 document.getElementById('MonthMrl'+currentTabId+i+mrlSize+'').value="";
	  		 	 document.getElementById('sesMonthMrl'+currentTabId+i+mrlSize+'').value="";
	  	 	 } 
	    }
		    
		 fnSumOfYTDTotal(0,mrlSize);

		   	var tot=0;
			 for(var L=0;L<mrlSize;L++){
				 var datacalctype=$("#MonthYtd"+currentTabId+L+"").attr('data-calctype');
			   	 var datacalcformula=$("#MonthYtd"+currentTabId+L+"").attr('data-calcformala');
		   		 	if(datacalctype=="C" && stringHasValue(datacalcformula)){
		   				var arry = datacalcformula.split(",");
		   				var tot=0;
  					 for(var k=0;k<arry.length;k++){
					 	 var v=arry[k].trim();
					 	 var col=v-1;
						 var Inval=document.getElementById('sesMonthYtd'+currentTabId+col+'').value;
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
  		  				     document.getElementById('MonthYtd'+currentTabId+L+'').value=fnAddComma1(tot);
  		  				     document.getElementById('sesMonthYtd'+currentTabId+L+'').value=tot;
  		  				 }else{
  		  			 	 	 var calcId=i-1;
  		  				   	 document.getElementById('MonthYtd'+currentTabId+L+'').value="";
  		  				 	 document.getElementById('sesMonthYtd'+currentTabId+L+'').value="";
  		  			 	 }
		  		 }
 	 		 }
}